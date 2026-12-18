# Decoder machinery — phân tích semantics

Phân tích từ thân Java của `a.Qa` (đối chiếu `a.BY`, `a.X6`, `a.iI`), đã đối
chiếu với JVM oracle (`decoded.tsv`, pool dump runtime, k-cache).
Model Python chạy được: `decoder_model.py` (verify 74/74 int, 33/33 string,
102/102 member descriptor).

## 1. Kiến trúc tổng thể

Obfuscator sinh **mỗi class một bản sao** machinery gọi decrypt (116 classes
có đủ bộ `a(int,long)String` + `b(int,long)int` (hoặc biến thể) +
bootstrap member). Mỗi bản sao có: salt field riêng, pool riêng, hằng số trộn
riêng, S-box riêng. Ba subsystem độc lập, khớp 1-1 với ba dạng invokedynamic
trong bytecode:

| Subsystem | Indy dạng | Trả về | Pool | Thuật toán |
|---|---|---|---|---|
| String | (int,long) | String | String[] (ISO-8859-1 bytes) | DES/CBC/PKCS5 |
| Int | (int,long) | int | long[] | DES/CBC/NoPadding |
| Member | (long,long) captured | handle tới member thật | Object[] j[] + String[] k[] | XOR + descriptor base36 |

Bootstrap của mỗi subsystem tạo MutableCallSite; lần gọi đầu tính giá trị thật
rồi **rewire callsite** sang một stub hằng số có kiểm tra tham số
(`a(idx, salt, value, idx, salt)` — khớp cặp mới trả value, lệch thì ném
IllegalArgumentException). Từ đó mọi lần gọi sau là tra thẳng hằng số — đây là
lý do việc replay bằng JVM trong Stage2Agent chỉ cần gọi handle một lần.

## 2. String subsystem — `a(int idx, long salt)`

```
seed = idx ^ (int)(salt & 32767) ^ C_str          // Qa: 26962, BY: 7221, X6: 1272
key  = 8 byte big-endian của salt ; IV = 8 byte 0
pt   = DES/CBC/PKCS5 decrypt( pool[seed].getBytes(ISO-8859-1) )
text = modified-UTF8 decode(pt)                   // helper a(byte[]): 1/2/3-byte form
```

- Cache: `ConcurrentMap<UUID(seed, salt), String>`; Cipher/SecretKeyFactory
  theo thread (map theo threadId) vì Cipher không thread-safe.
- Pool nằm trong field String[] của chính class sở hữu (tên field khác nhau
  theo clone: Qa `c`, BY `b`, X6 runtime `b`), được native `Loader.initClass`
  điền lúc `<clinit>`.

## 3. Int subsystem — `b(int idx, long salt)`

```
seed = idx ^ (int)(salt & 32767) ^ C_int          // Qa: 18360 (BY không có subsystem này)
ct   = pool_long[seed] dạng 8 byte big-endian
pt   = DES/CBC/NoPadding decrypt(ct, key = salt BE, IV = 0)
val  = int32 big-endian của pt[4..8]              // nửa sau block, nửa đầu bỏ qua
```

Dùng cho: độ dài chuỗi, ký tự đơn trong buffer-fill, index của buffer-fill
— mọi thứ Stage2Agent đã giải dạng int codepoint.

## 4. Member subsystem — `a(long v0, long v2)` + bootstrap `c(...)`

Đây là phần giải invokedynamic dạng member-access (`x.<"z">(..., K0, K1)` 2 long
captured cuối danh sách tham số):

```
x    = v0 ^ ((v2 << 48) | v2)                     // 16 bit thấp của v2 nhân bản lên đỉnh
idx  = x >>> 46                                   // 18 bit đầu
sw   = SBOX[(x >>> 42) & 63]                      // hoán vị 0..63 riêng từng clone (default -> 41)
key[i] = ((x >>> 7*(5-i)) & 127) - sw  (mod 128)  // i = 0..5
pt   = XOR j[idx] với key lặp lại, dừng tại key byte đầu tiên == 0
```

`j[]` là Object[] khởi tạo trong thân Java (method `a()` tĩnh ở Qa: 213 chuỗi
mã hoá + một số `Class` dựng sẵn như `boolean.class`); bản đã giải lưu ở `k[]`.
Nội dung pt là **descriptor tự mô tả**, ngăn cách bằng ký tự `\x08`:

- Class: tên internal → `Class.forName(k[idx], false, loader)`, thay j[idx] bằng Class.
- Field: `base36(vòng-owner) \x08 tênField \x08 base36(vòng-type)` — vòng = một
  long đã scramble, giải đệ quy bằng chính resolver Class với v2 = 0. Tìm field
  bằng cách leo superclass + interfaces; cache `SimpleImmutableEntry(Field, owner)`.
- Method: `base36(owner) \x08 tên \x08 base36(param1) ... \x08 base36(returnType)`.

Bootstrap `a(Lookup, MutableCallSite, String name, MethodType, long, long)`
chọn loại member theo **ký tự đầu của indy name**: `z` getter, `Þ`(222) setter,
`c` static getter, `M` static setter, `U` virtual, `Í`(205) static, còn lại
special (invokeSpecial tới owner). Handle tạo ra bị `dropArguments` bỏ 2 long
captured cuối để khớp chữ ký call site gốc; handler `c(...)` sau đó rewire
callsite sang handle đã cố định (explicitCastArguments).

## 5. Hai họ clone

| Họ | Ví dụ | a/b ở đâu | Hệ quả |
|---|---|---|---|
| Pure-Java | Qa, BY, iI, X6 (116 lớp có machinery) | thân Java đọc được như trên | Model Python áp dụng trực tiếp (đã verify) |
| Native (J2CC) | x6, eu (a/b khai báo `native`, không có thân Java) | trong `native-core.dll` | Kiến trúc bootstrap/gọi giống hệt, nhưng hằng số + pool nằm trong native code — chỉ replay qua JVM (Stage2Agent) hoặc reverse DLL |

Lưu ý layout runtime: J2CC viết lại layout class lúc chạy (tên field runtime
khác tên trong bytecode, vd `a.X6` runtime có `a:long, b:String[], c:Map...`
không khớp thứ tự bytecode). Pool lấy từ dump runtime (`pools.tsv`) mới là
nguồn chuẩn để đối chiếu offline.

## 6. Vì sao 7,4% còn lại là trần của phương pháp tĩnh

Các row chưa giải nằm chủ yếu ngay trong các class machinery (Qa 188, iI 254,
BY 56...): call nội bộ của chúng nằm trong helper `a(int,long)` / `b(long,long)`
mà **param thay đổi từng lần gọi** (mỗi caller truyền salt riêng — capture ghi
nhận Qa.a(IJ) có 114 giá trị salt khác nhau). Một call site như vậy không có
plaintext tĩnh: giá trị đúng phụ thuộc invocation. Muốn xử lý phải mô hình hoá
lần gọi cụ thể (data-flow từ caller), không phải decode từng row độc lập.

Trường hợp biên còn lại: `a.BY` — `<clinit>` của nó throw khi bị force-init từ
agent thread lúc startup sớm (`NoClassDefFoundError: Could not initialize class
a.BY` trong pool dump), và game cũng không hề gọi BY trong cửa sổ quan sát
(params capture rỗng) — pool của BY không lấy được ở trạng thái hiện tại.

## 7. Đối chiếu kiểm chứng

| Test | Nguồn vector | Kết quả |
|---|---|---|
| Int model (Qa, C=18360, pool f runtime) | 74 row int của Qa trong decoded.tsv | 74/74 |
| String model (X6, C=1272, pool b runtime) | 33 row String của X6 | 33/33 (`hotkey-menu`, ...) |
| Member model (Qa c(JJ), pool j từ source) | 102 cặp param bắt tại runtime, so với k-cache runtime | 102/102 khớp tuyệt đối |
| Seed formula | toàn bộ row của 2 test trên | mọi seed đều rơi trong pool — xác nhận `(salt & 32767) ^ C` |

## 8. Ý nghĩa thực tế

- Mọi literal dạng (int,long) và member-access trong client đều quy về 3 công
  thức trên; muốn đổi chuỗi trong bản vá thì sửa pool (hoặc tham số gọi) chứ
  không cần đụng thuật toán.
- Với họ pure-Java, có thể giải/gen literal hoàn toàn offline bằng
  `decoder_model.py` nếu có pool runtime — không cần chạy client.
- Với họ native, đường chính xác là replay qua JVM như Stage2Agent đang làm;
  reverse hằng số trong DLL là việc riêng (Ghidra/RE), không chặn tiến độ hiện tại.
