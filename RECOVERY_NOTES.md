# Trạng thái phục hồi — Grim Client 5.0

Ghi chú bàn giao. Toàn bộ số liệu dưới đây đã kiểm chứng, không có suy đoán.

Ngày tổng hợp: phiên làm việc phục hồi source từ `payload/grim-client-5.0.jar`.

---

## 1. Đã có gì — dùng được ngay

| Hạng mục | Số liệu | Đường dẫn |
|---|---|---|
| Source Java decompile | **1.389 file, 66 MB** | `decompiled/` |
| Module client | **165** | `source/mapping/modules.csv` |
| HUD widget | 21 | `source/` |
| GUI screen | 46 | `source/` |
| Hook (Mixin) | 97 | `source/` |
| Lớp decompile C (native stubs) | 912 | `source/` |
| **Tên setting** (plaintext) | đầy đủ | `run/probe-out/statics.tsv` |
| **Mô tả setting** (plaintext) | đầy đủ | `run/probe-out/statics.tsv` |
| Chuỗi plaintext thu được | **30.119 dòng** | `run/probe-out/statics.tsv` |
| Splash / startup text | có | `run/probe-out/mutations.tsv` |
| Build + verify | `BUILD SUCCESSFUL`, 2/2 report **PASS** | `build.gradle` |
| Launcher chạy được client | OK (chỉ lỗi offline-mode 401, vô hại) | `run_client.py` |

Ví dụ dữ liệu thật đã lấy được:

```
a.KB.r   "Loading components" → "Starting services" → "Synchronizing your settings"
a.J8.c   "lower case words joined by hyphens, like item-icon"
a.J8.c   "an identifier in camel case, like chatOpen"
a.X6.c   showHotkey / window / max / bindHotkey
```

**Nghĩa là:** logic đọc được, tên + mô tả setting đọc được. Đây là phần lớn giá trị cần để sửa module, đổi setting, chỉnh GUI.

---

## 2. Còn thiếu gì

Chuỗi literal **bên trong code** vẫn ở dạng mã hoá:

```java
super(eu.B(b<"c">(19748, 2033635723154250756L ^ var1), false, zO.c));
```

Cụ thể là các field `String[]` runtime (`a.X6.b[]`, `a.X6.i[]`, `a.X6.k[]`) — chứa text hiển thị trong GUI, tên item, mô tả tooltip… Dạng thô:

```
a.X6.i[15] = m4-)p*$t8&M_Vrz{1m{5n h&+l7b$q#zM
a.X6.b[4]  = UÂ¬Ãµ5Â"\-MdÂ˜U_#Ã´
```

Đây **không** phải "giải mã trễ" (tôi đã theo dõi 20 sweep, chúng không đổi giá trị). Chúng chỉ được giải khi có code thật gọi decoder.

---

## 3. Cơ chế obfuscation — đã xác định chính xác

### 3.1 J2CC

- `native/Loader.initClass(Class)` gọi trong `<clinit>` của mọi class
- 3.793 / 3.920 class nằm trong package `a.`
- `native-core.dll` là **C PE do LLD link**, 235 MB `.text` — không có bytecode, không trích xuất được
- ~19.830 method "native" thực chất là machine code
- J2CC **viết lại layout class lúc runtime** ⇒ tên field trong jar **không** khớp field đang chạy

### 3.2 Tên file zip ≠ tên class (quan trọng nhất)

Đây là điểm đã làm mất rất nhiều thời gian. Kiểm chứng bằng `javap`:

```
a/X6.class  →  public class a.x6
a/x6.class  →  public class a.x6
```

**Cả hai entry đều chứa class `a.x6`.** Không có "hai class khác nhau" — cùng một class, tên file bị tách rời.

Hệ quả: có **ba lớp tên** cho cùng một class, và các artifact đang key lệch nhau:

| Nguồn | Khoá |
|---|---|
| Entry trong zip | `a.X6` |
| Tên class trong bytecode | `a.x6` |
| Field lúc runtime | `a, b, c, e, f, g, h, i, k` (không có `d`) |

### 3.3 Công thức decoder — ĐÃ CHỨNG MINH

Trích từ `javap -v a_X6.class`:

```
BootstrapMethods:
  0: #76 REF_invokeStatic a/x6.b:(Lookup,String,MethodType)CallSite
  1: #124 REF_invokeStatic a/x6.c:(Lookup,String,MethodType)CallSite
  2: #199 REF_invokeStatic a/x6.a:(Lookup,String,MethodType)CallSite

 17: invokedynamic #79, 0   // InvokeDynamic #0:c:(IJ)I
```

Bytecode constructor:

```
0: getstatic  d:J              ← salt field
3: ldc2_w     24056062252604l  ← C
6: lxor
7: lstore_1                    ← var1 = d ^ C
9: sipush     19748            ← idx
12: ldc2_w    2033635723154250756l
15: lload_1
16: lxor                       ← K ^ var1
17: invokedynamic #79         ← decoder, trả int (code point)
```

**Công thức:**

```
bootstrap = <class>.b(Lookup, "c", MethodType(int, long) -> int)
callSite  = bootstrap.invoke(privateLookupIn(cls), "c", mt)
result    = callSite.getTarget().invokeWithArguments(idx, K ^ (d ^ C))
```

**Bằng chứng chạy thật** (`run/probe-out/probe.log`):

```
probeKnown: d=6568274507768 var1=17702624207300
probeKnown: target type = (int,long)int
probeKnown: invoke -> 8 (Integer)          ← độ dài "Activation", ĐÚNG
```

Công thức **không sai**. Đã verify trên literal có plaintext biết trước.

---

## 4. Vì sao batch chỉ đạt 396/7347

`decoded.tsv` hiện tại: **396 / 7347 call site (5.4%)**.

Toàn bộ 396 thành công thuộc các class mà ba tên trùng nhau. `a.X6` (và nhóm `a.X*` viết hoa) **fail** vì:

- `literals.tsv` key theo entry zip → `a.X6`
- class runtime tên → `a.x6`
- field `d` chỉ đọc được khi tra đúng tên class runtime

Tôi đã thử 5 vòng sửa quanh vấn đề này, chưa khớp hết. **Đây là việc cơ học, không còn ẩn số kỹ thuật** — chỉ cần một bảng nối tên.

---

## 5. Việc cần làm tiếp (phiên mới)

### Bước 1 — Tạo `literal_map.tsv`

Nối ba tên cho mọi entry. Không cần chạy client:

```python
# đọc hằng số pool của từng .class trong jar, lấy this_class name
# entry "a/X6.class" -> this_class "a/x6"
# xuất: entry_name <TAB> class_name
```

Chỉ cần parse constant pool (tag 7 → tag 1). ~100 dòng Python. Xuất ra file map, rồi chuẩn hoá **tất cả** artifact (`calls.tsv`, `literals.tsv`, `statics.tsv`) về **một** khoá duy nhất là tên class thật.

### Bước 2 — Chạy lại batch

Sau khi map đúng, `resolveVar()` trong `Stage2Agent.java` sẽ tra được `d` cho mọi class. Sửa hàm này để dùng map thay vì `flipped()` (đoán hoa/thường).

### Bước 3 — Sinh bản dịch

`tools/decompiler/rebuild_strings.py` đã có sẵn: nhóm code point theo `(class, K)`, bỏ header độ dài nếu `codes[0] == len(codes)-1`, xuất `out/strings.tsv`.

### Bước 4 — Rewrite source

Thay `b<"c">(idx, K ^ var1)` bằng `"<plaintext>"` trong `decompiled/*.java`, rồi compile kiểm tra.

---

## 6. Tooling để lại

| File | Việc |
|---|---|
| `tools/decompiler/run-full.ps1` | Vineflower 1.12.0, resolve `-cp` từ `run/launch.args`. **Bắt buộc `.Trim('"')`** cả switch và value |
| `tools/decompiler/extract_literals.py` | Trích `literals.tsv` (2.245 hằng số / 601 class) + `calls.tsv` (7.347 call site / 269 class) |
| `tools/decompiler/rebuild_strings.py` | Ghép code point → chuỗi |
| `tools/probe/src/probe/MutationWatcher.java` | Theo dõi field static đổi giá trị qua thời gian → `mutations.tsv` |
| `tools/probe/src/probe/Stage2Agent.java` | Tái tạo indy call site. `probeKnown()` là phần **đã chứng minh đúng** |
| `tools/probe/src/probe/StaticHarvester.java` | Dump toàn bộ static field |
| `tools/probe/build.ps1` | Compile agent (6 file) |
| `tools/probe/launch-probe.ps1` | Chạy client + agent. **`-Encoding Ascii` bắt buộc** (UTF8 gây BOM → `Could not find or load main class ï»¿-javaagent`) |

---

## 7. Bẫy đã gặp — đừng lặp lại

1. **`Set-Content -Encoding UTF8` ghi BOM** → java không load được class. Dùng `-Encoding Ascii`, hoặc `[System.IO.File]::WriteAllText` với `UTF8Encoding($false)`.
2. **PowerShell `$pid` là biến read-only.** Đừng gán.
3. **`javap` cần file `.class` rời**, không đọc được trong jar trực tiếp.
4. **`a.x6` không tìm qua `Stage2Agent.class.getClassLoader()`** — phải dùng `Instrumentation.getAllLoadedClasses()`.
5. **Timing chập chờn**: `a.x6` có lúc chưa load sau 45 s. Phải **poll** (2 s × 90) chứ đừng `sleep` cố định.
6. **`probe-out` bị xoá mỗi lần chạy** — `launch-probe.ps1` đã carry `calls.tsv` + `literals.tsv`, cần thêm file khác thì sửa danh sách.
7. **Đừng tin `d` đọc theo tên khi class chưa init** — sẽ ra 0 hoặc rác.
8. **Đừng suy đoán kiểu `MethodType`.** Đọc `BootstrapMethods` trong `javap -v` rồi in `mh.type()` thật.

---

## 8. Tính toàn vẹn

```
payload/grim-client-5.0.jar
  size   128.893.391 bytes
  sha256 3d0073ac5b85a0d788398140f3c5574eff11606222acbba040fe84bf9e0acb4e
```

Hash **không đổi** qua toàn bộ quá trình. `payload/` chưa bị sửa.

---

## 9. Đánh giá thẳng

**Đạt:** source đọc được (66 MB), tên + mô tả setting đầy đủ, build/verify/launch hoạt động, và **công thức giải mã đã chứng minh bằng thực nghiệm**.

**Chưa đạt:** chuỗi literal trong code vẫn mã hoá.

**Khoảng cách còn lại là hẹp và xác định:** một bảng nối tên class. Không phải vấn đề thuật toán, không phải thiếu hiểu biết về decoder — chỉ là ba nguồn dữ liệu đang key lệch nhau.

Nếu tiếp tục, **đừng** thử thêm biến thể decoder nữa. Công thức đã đúng. Việc duy nhất là làm cho khoá khớp.

---

## 10. Cập nhật — full sources (đã làm xong các bước 1–4)

### 10.1 Đính chính mục 3.2 (quan trọng)

Mục 3.2 ở trên **sai**. Kiểm chứng lại bằng cả constant-pool parser (`tools/decompiler/build_literal_map.py`, 3.920 entries, 0 lỗi) lẫn `javap` với tên file không va chạm case:

```
a/X6.class -> public class a.X6 extends a.PC<a.ta>   (22.798 bytes)
a/x6.class -> public class a.x6 extends a.xC         (13.689 bytes)
```

Đây là **hai class khác nhau**. Bẫy thật là NTFS: tên file `X6.java`/`x6.java` va chạm khi case-insensitive, nên Vineflower ghi đè lẫn nhau — cây `decompiled/` cũ chỉ còn **1.273 file cho 3.793 class `a/*`, mất 2.520 class** bị shadow. Lệnh `javap` trong mục 3.2 cũ cũng dính bẫy này nếu trích xuất ra file đặt tên theo entry.

Cách sửa: bật **NTFS case-sensitive** cho thư mục đích trước khi có file (`fsutil file setCaseSensitiveInfo <dir> enable`, thư mục con tự kế thừa, Java ghi đúng). Toàn bộ các bước sau đều làm trong thư mục case-sensitive.

### 10.2 Pipeline đã chạy

| Bước | Việc | Kết quả |
|---|---|---|
| 1 | `build_literal_map.py` → `out/literal_map.tsv` (3.920 dòng) + `jar_fields.tsv` | entry→runtime: 97 lệch (toàn bộ là `recovery-bundle.hooks.*`), 4 runtime trùng |
| 1b | `run-full-cs.ps1` decompile lại full jar vào `decompiled_full/` (case-sensitive) | **3.909 file .java, 114,2 MB** (cũ: 1.389 file) |
| 2 | `extract_literals.py` sửa: key theo **declared class trong file** (`package` + `class`), ghi thêm cột indy name/receiver | `calls.tsv` **21.898 call sites / 794 classes** (cũ 7.347/269), `literals.tsv` 6.811 |
| 3 | `Stage2Agent.java` viết lại: (a) chờ + force-load (`Class.forName(..., true, ...)`) các class chưa load thay vì decode ngay khi `a.x6` vừa xuất hiện (bản cũ skip 5.038 row); (b) dò bootstrap theo từng indy name × MethodType, salt field bằng scoring thuần; (c) hỗ trợ indy **trả String nguyên câu** (ghi `S:<base64>`); (d) mask hằng số cho pattern constructor-param `var = field ^ var` (brute-force XOR singles/pairs trong CONSTS của class) | `decoded.tsv` **17.287/21.898 ok (79%)**, trong đó 679 String (cũ: 396/7.347 = 5,4%) |
| 4 | `rewrite_sources.py` (được `rebuild_strings.py` gọi): Tier A gộp buffer-fill sequence (`new int[len]`, fill theo index kể cả index là decoder call, join `c<...>(buf,...)`) thành string literal; Tier B inline mọi decoder call còn lại thành int/string literal | `full_sources/` 3.909 file + 163 file phụ; **438 sequence** gộp thành chuỗi, **9.546 call** inline, `strings.tsv` **1.117 chuỗi** |

Công thức decoder (mục 3.3) không đổi — vẫn đúng, `probeKnown: invoke -> 8` mỗi lần chạy.

### 10.3 Còn unresolved (4.611 row / 4.512 call site trong source)

- 447 classes có row lỗi; nặng nhất: `a.Qa` (262), `a.iI` (254), `a.eu` (90), `a.RC` (67). Danh sách đầy đủ: `tools/decompiler/out/unresolved_classes.tsv`.
- Nguyên nhân chính: pattern constructor/method **long param** (`var = a ^ var`) mà caller nằm ngoài class (native `B(...)` hoặc class khác) — hằng mask không suy ra được offline từ chính class đó. Các class này vẫn nằm trong `full_sources/` ở dạng Tier B một phần hoặc nguyên decoder call.
- Artifact: `full_sources/` (cây đã rewrite, case-sensitive) và `grim-5.0-full-sources.zip` (76 MB, 4.069 entries, giữ nguyên `a/X6.java` lẫn `a/x6.java`, đã loại 3 file DLL cho nhẹ — DLL vẫn có trong payload jar).

### 10.4 Chạy lại từ đầu

```powershell
python tools/decompiler/build_literal_map.py
powershell -ExecutionPolicy Bypass -File tools/decompiler/run-full-cs.ps1
python tools/decompiler/extract_literals.py
powershell -ExecutionPolicy Bypass -File tools/probe/build.ps1
powershell -ExecutionPolicy Bypass -File tools/probe/launch-probe.ps1   # chờ dòng "stage2: ok="
python -c "import shutil; shutil.copy2('run/probe-out/decoded.tsv','tools/decompiler/out/decoded.tsv')"
python tools/decompiler/rewrite_sources.py
```

Lưu ý: `launch-probe.ps1` ghi TSV bằng UTF-8 BOM (PS 5.1) — agent đã tự strip BOM ở tên class đầu file.

---

## 11. Cập nhật — bắt param runtime, lên 92,6%

447 classes unresolved ở mục 10.3 hầu hết là pattern constructor/method **long param** (`var = a ^ var` trong thân) mà caller là native factory — hằng mask không có trong bytecode Java của class. Đã bắt trực tiếp lúc chạy client bằng một agent riêng:

- `tools/probe/src/capture/` — ASM transformer (premain) tiêm lệnh ghi param vào đầu mọi method có long param của các class mục tiêu. Điểm mấu chốt là loader: mod class được KnotClassLoader nạp, class `capture.Capture` được agent **define thẳng vào loader của Knot** lúc transform (đưa ASM/agent jar lên bootstrap loader làm Fabric chết: `missing loader library ASM` ở LibClassifier). Chạy: `build-capture.ps1` + `launch-capture.ps1`, chờ ~4 phút lúc startup.
- Kết quả capture: **31.410 dòng / 333 classes** (`run/capture-out/params.tsv`). Ví dụ `a.eu` chỉ có đúng 1 param value duy nhất `40502849154530` cho constructor private của nó.
- `Stage2Agent` v3 thêm mask phase từ params đã bắt: thử **mọi candidate handle** × {param, param ^ salt(hintField)} trước, rồi mọi salt × param. Đây là điểm quyết định — bản đầu chỉ thử handle thắng field-scoring (toàn 0 điểm khi sai mask) nên eu vẫn 0/90.

Kết quả cuối:

| Chỉ số | Trước (mục 10) | Sau (mục 11) |
|---|---|---|
| Decoded ok | 17.287/21.898 (79%) | **20.288/21.898 (92,6%)**, gồm 3.321 String |
| Classes sạch hoàn toàn | 347/794 | **563/794** |
| Strings trong `full_sources/` | 1.117 | **3.762** (441 sequence gộp + string-call inline) |
| Decoder call còn unresolved trong source | 4.512 | **1.552** |

**Trần thực tế còn lại (1.610 row / 231 classes):** phần lớn nằm ở chính các class máy decoder (`a.Qa` 188, `a.iI` 254, `a.BY` 56...) — các helper `a(int,long)` / `b(long,long)` mà call nội bộ phụ thuộc param **từng lần gọi** (mỗi caller một salt khác nhau), không phải literal tĩnh nên không có một mask hằng số nào đúng cho mọi row. Đây là trần của phương pháp giải tĩnh, không phải thiếu sót tooling. Danh sách: `tools/decompiler/out/unresolved_classes.tsv` (đã sinh lại theo số liệu mục 11).

Chạy lại capture + decode:

```powershell
powershell -ExecutionPolicy Bypass -File tools/probe/build-capture.ps1
powershell -ExecutionPolicy Bypass -File tools/probe/launch-capture.ps1   # chờ ~4 phút, kill client sau khi có params.tsv
Copy-Item run/capture-out/params.tsv run/probe-out/params.tsv
powershell -ExecutionPolicy Bypass -File tools/probe/build.ps1
powershell -ExecutionPolicy Bypass -File tools/probe/launch-probe.ps1     # chờ dòng "stage2: ok="
python -c "import shutil; shutil.copy2('run/probe-out/decoded.tsv','tools/decompiler/out/decoded.tsv')"
python tools/decompiler/rewrite_sources.py
```

---

## 12. Decoder machinery — semantics (mục 11 tiếp nối)

Phân tích đầy đủ: `tools/decompiler/DECODER_MACHINE_ANALYSIS.md`, model Python
chạy được: `tools/decompiler/decoder_model.py`.

Tóm tắt đã kiểm chứng:

- Mỗi machinery class (116 lớp) có 3 subsystem: **String** = DES/CBC/PKCS5
  (key = salt 8 byte BE, IV = 0, seed = `idx ^ (salt & 32767) ^ C_str`, giải
  modified-UTF8); **Int** = DES/CBC/NoPadding trên pool long[] (seed tương tự
  với `C_int`, kết quả là int32 của nửa sau block); **Member** = XOR pool j[]
  bằng key 6 byte rút từ `x = v0 ^ ((v2<<48)|v2)` trừ S-box theo clone, ra
  descriptor `base36 \x08 name \x08 base36...` để resolve Class/Field/Method.
- Bootstrap rewire callsite sang stub hằng số có guard sau lần gọi đầu — đó là
  cơ chế gốc của mọi invokedynamic dạng này trong client.
- Verify bằng Python thuần đối chiếu JVM oracle: int 74/74 (Qa), string 33/33
  (X6), member 102/102 (Qa so với k-cache runtime).
- Trần 7,4% còn lại (mục 11) là các call *bên trong* chính machinery class —
  param thay đổi theo từng invocation nên không có plaintext tĩnh; chi tiết ở
  mục 6 của tài liệu phân tích.

---

## 13. Offline sweep bằng model — lên 93,6%

Sau khi model được verify (mục 12), đã dump pool runtime của 306 classes
(116 machinery + 231 unresolved + mẫu) bằng `Stage2Agent.dumpPools`
(`run/probe-out/pools.tsv`, tách theo loader copy) và chạy
`tools/decompiler/offline_decode.py`: với mỗi group (class, indy, hint), tìm tổ
hợp (pool, hằng số, xor-mask từ long field / capture mask / param đã bắt) khớp
mọi row agent đã giải, rồi áp cho các row ERR của group. Hằng số của họ
pure-Java lấy từ source; của họ native brute-force trong 0..65535 với
prefilter seed-in-pool (đã xác nhận trên x6: `C_int=12525` khớp 186/186,
`C_str=26073` khớp 2/2 — họ native dùng cùng thuật toán DES).

Kết quả fill thêm 207 row (đều là String có nghĩa thật khi đối chiếu tay:
`items-center`, `HotbarSlot`, `context-menu`...):

| Chỉ số | Mục 11 | Mục 13 |
|---|---|---|
| Decoded ok (theo occurrence) | 20.288/21.898 (92,6%) | **20.495/21.898 (93,6%)** |
| String trong `full_sources/` | 3.762 | **3.917** |
| Classes sạch hoàn toàn | 563/794 | **616/794** |
| Classes còn unresolved | 231 | **178** (nặng nhất vẫn là `a.iI` 254 — call nội bộ machinery, invocation-dependent) |

File kết quả: `tools/decompiler/out/decoded_merged.tsv` (đã copy đè lên
`decoded.tsv` làm đầu vào rewrite), báo cáo ở `offline_report.txt`.

---

## 14. Theo method + BY render-thread init — lên 97,3%

Ba cải tiến vòng này:

1. **Extractor ghi thêm cột method** (`calls.tsv` cột 7): group theo
   (class, indy, hint) cũ gộp nhiều method khác mask muối — tách theo method
   giải được phần lớn (`a.BY` W/O/z/t mỗi method một mask riêng từ caller).
2. **Sweep thêm subsystem long** (`c(int,long)->long`, pool long[], kết quả
   int64 toàn khối) + nới plausibility cho group đã verify bằng oracle
   (int32 đầy đủ, không chỉ codepoint range).
3. **`a.BY` init trên render thread**: `<clinit>` của BY tạo TextureTarget nên
   throw `Rendersystem called from wrong thread` khi force-init từ agent thread
   — và một lần init fail là poison vĩnh viễn trong JVM. Stage2Agent nay init
   BY qua `Minecraft.getInstance().execute(...)` ngay từ đầu (không thử agent
   thread trước), pool về đủ.

Tối ưu thuật toán kèm theo: hằng số ứng viên suy từ seed của row đầu
(`C = base ^ seed` với seed ∈ pool keys) thay vì brute 65.536; XOR-mask gồm
singles/pairs hằng số của class (mặt nạ khi salt field tự triệt tiêu kiểu
`var = a ^ var`).

| Chỉ số | Mục 13 | Mục 14 |
|---|---|---|
| Decoded ok (occurrence) | 20.495/21.898 (93,6%) | **21.307/21.898 (97,3%)** |
| Classes sạch hoàn toàn | 616/794 | **747/794** |
| Classes còn unresolved | 178 | **47** |
| Decoder call còn trong source | 1.391 | **595** |
| Strings trong `full_sources/` | 3.917 | **4.303** |

Còn lại 591 row: nặng nhất `a.iI` (179 — call nội bộ machinery,
invocation-dependent), `a.Xe` (42), `a.tC` (32), `a.BY` (21 — nhóm biểu thức
SSA `var6xx/var7x` mà extractor không suy được mask dạng bit-slicing).

---

## 15. Per-method pending + SSA evaluate — lên 97,7%

Hai sửa chữa cuối ở sweep:

1. **Pending theo subsystem**: một group (indy, hint, method) có thể trộn
   int và string (cùng tên indy, khác MethodType → bootstrap khác nhau — ca
   `a.Xe`). Trước đây combo đầu tiên "thắng" là đóng cả group kể cả khi áp
   được 0 row. Nay mỗi subsystem xử lý phần row còn pending của nó.
2. **SSA evaluator** cho hint dạng `var6xx/var12xx`: đi các assignment trong
   method theo thứ tự, seed field bằng giá trị runtime từ pool dump và long
   param bằng giá trị đã capture (khi param chỉ có một giá trị duy nhất),
   đánh giá biểu thức Java (shift/xor/cast...) tại call site để suy salt
   trực tiếp. Gỡ được 9 row của `a.BY` (vd `shiftBlue`, `contour`); các group
   còn lại (`a.Z1`, `a.Xq`, `a.W_`) là clone native — hằng số không có trong
   source nên SSA chưa áp được.

| Chỉ số | Mục 14 | Mục 15 |
|---|---|---|
| Decoded ok (occurrence) | 21.307/21.898 (97,3%) | **21.402/21.898 (97,7%)** |
| Classes sạch hoàn toàn | 747/794 | **750/794** |
| Classes còn unresolved | 47 | **44** |
| Decoder call còn trong source | 595 | **500** |
| Strings trong `full_sources/` | 4.303 | **4.398** |

496 row còn lại chủ yếu là trần machinery-internal: các method `Object[]`
dispatch của `a.iI` (178) và tương tự ở `a.tC`/`a.e8`/`a.Ww` — salt nằm trong
phần tử mảng truyền vào theo từng invocation, không tồn tại plaintext tĩnh
cho call site.
