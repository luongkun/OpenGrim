package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;

public record od(double iR, double iT, double ii, double iW) implements sz {
   public static final od L = new od(0.0, 0.0, 0.0, 0.0);
   public static final od Y = new od(0.0, 0.0, 0.0, 1.0);
   public static final od T = new od(1.0, 1.0, 1.0, 1.0);
   public static final od j;
   public static final od D;
   public static final od s;
   public static final od e;
   public static final od W;
   public static final od N;
   public static final od m;
   public static final od r;
   public static final od i;
   public static final od l;
   public static final od B;
   public static final od t;
   private static final long a = odd.xO(MethodHandles.lookup().lookupClass());
   private static final Object[] p = new Object[33];
   private static final String[] q = new String[33];

   public od(double iR, double iT, double ii, double iW) {
      long var9 = a ^ 122657895074616L;
      super();
      iR = d<"f">(null, iR, -2939227108411061119L, var9);
      iT = d<"f">(null, iT, -2939227108411061119L, var9);
      ii = d<"f">(null, ii, -2939227108411061119L, var9);
      iW = d<"f">(null, iW, -2939227108411061119L, var9);
      this.iR = iR;
      this.iT = iT;
      this.ii = ii;
      this.iW = iW;
   }

   public static od g(float var0, float var1, float var2) {
      long var3 = a ^ 120242267047318L;
      return d<"f">(var0, var1, var2, 255.0F, 6456094773445665069L, var3);
   }

   public static od Z(float var0, float var1, float var2, float var3) {
      return new od(
         Math.clamp(var0, 0.0F, 255.0F) / 255.0,
         Math.clamp(var1, 0.0F, 255.0F) / 255.0,
         Math.clamp(var2, 0.0F, 255.0F) / 255.0,
         Math.clamp(var3, 0.0F, 255.0F) / 255.0
      );
   }

   public static od A(int var0) {
      long var1 = a ^ 85862917735298L;
      return d<"f">(var0 >> 16 & 0xFF, var0 >> 8 & 0xFF, var0 & 0xFF, var0 >>> 24, 2273337829240563513L, var1);
   }

   public static od T(float var0, float var1, float var2) {
      long var3 = a ^ 78813624806650L;
      return d<"f">(d<"f">(var0, var1, var2, 3528235777295400064L, var3), 3527077512789427295L, var3);
   }

   public static od J(float var0, float var1, float var2) {
      long var3 = a ^ 79880032886203L;
      float var5 = (1.0F - Math.abs(2.0F * var2 - 1.0F)) * var1;
      float var6 = var0 * 6.0F;
      float var7 = var5 * (1.0F - Math.abs(var6 % 2.0F - 1.0F));
      float var8;
      float var9;
      float var10;
      if (var6 < 1.0F) {
         var8 = var5;
         var9 = var7;
         var10 = 0.0F;
      } else if (var6 < 2.0F) {
         var8 = var7;
         var9 = var5;
         var10 = 0.0F;
      } else if (var6 < 3.0F) {
         var8 = 0.0F;
         var9 = var5;
         var10 = var7;
      } else if (var6 < 4.0F) {
         var8 = 0.0F;
         var9 = var7;
         var10 = var5;
      } else if (var6 < 5.0F) {
         var8 = var7;
         var9 = 0.0F;
         var10 = var5;
      } else {
         var8 = var5;
         var9 = 0.0F;
         var10 = var7;
      }

      float var11 = var2 - var5 / 2.0F;
      return d<"f">((var8 + var11) * 255.0F, (var9 + var11) * 255.0F, (var10 + var11) * 255.0F, 122715747869648118L, var3);
   }

   public static od e(String var0) {
      long var1 = a ^ 134582770004424L;
      int var3 = Integer.decode(var0);
      return d<"f">(var3 >> 16 & 0xFF, var3 >> 8 & 0xFF, var3 & 0xFF, -1314827259326822267L, var1);
   }

   @Override
   public m properties() {
      long var1 = a ^ 36416289074679L;
      return d<"D">(8212675198260827963L, var1);
   }

   @Override
   public od j() {
      return this;
   }

   public float W() {
      return (float)(this.iR * 255.0);
   }

   public float Z() {
      return (float)(this.iT * 255.0);
   }

   public float e() {
      return (float)(this.ii * 255.0);
   }

   public float S() {
      return (float)(this.iW * 255.0);
   }

   public boolean D() {
      return this.iW <= 0.0;
   }

   public od h(float var1) {
      long var2 = a ^ 136999657360063L;
      return d<"f">(
         var1,
         d<"m">(this, 6248521363274653050L, var2),
         d<"m">(this, 6247148711331765160L, var2),
         d<"m">(this, 6247208625870861755L, var2),
         6246974510663740932L,
         var2
      );
   }

   public od k(float var1) {
      long var2 = a ^ 120877819835041L;
      return d<"f">(
         d<"m">(this, 3363410302300419320L, var2),
         var1,
         d<"m">(this, 3363139776253420470L, var2),
         d<"m">(this, 3363232676682370469L, var2),
         3364091415375271450L,
         var2
      );
   }

   public od K(float var1) {
      long var2 = a ^ 98259056471953L;
      return d<"f">(
         d<"m">(this, 3719145859127601608L, var2),
         d<"m">(this, 3718021482617354324L, var2),
         var1,
         d<"m">(this, 3719039675454230677L, var2),
         3719854528758631210L,
         var2
      );
   }

   public od m(double var1) {
      return new od(this.iR, this.iT, this.ii, Math.clamp(var1, 0.0, 255.0) / 255.0);
   }

   public od k(double var1) {
      return new od(this.iR, this.iT, this.ii, this.iW * var1);
   }

   public od u(od var1, float var2) {
      long var3 = a ^ 15886355389240L;
      return d<"m">(this, var1, var2, -4093315337959238401L, var3);
   }

   public od B(od var1, double var2) {
      long var4 = a ^ 463169260025L;
      double var6 = Math.clamp(var2, 0.0, 1.0);
      return new od(
         d<"f">(this.iR, var1.iR, var6, 1583675618024772675L, var4),
         d<"f">(this.iT, var1.iT, var6, 1583675618024772675L, var4),
         d<"f">(this.ii, var1.ii, var6, 1583675618024772675L, var4),
         d<"f">(this.iW, var1.iW, var6, 1583675618024772675L, var4)
      );
   }

   public od v() {
      long var1 = a ^ 9992686331501L;
      return d<"m">(this, 0.7F, -404537124369576197L, var1);
   }

   public od l(float var1) {
      return new od(Math.max(this.iR * var1, 0.0), Math.max(this.iT * var1, 0.0), Math.max(this.ii * var1, 0.0), this.iW);
   }

   public od H() {
      long var1 = a ^ 79860096479742L;
      return d<"m">(this, 0.7F, -5912702191178869399L, var1);
   }

   public od R(float var1) {
      return new od(Math.min(this.iR / var1, 1.0), Math.min(this.iT / var1, 1.0), Math.min(this.ii / var1, 1.0), this.iW);
   }

   public int m() {
      long var1 = a ^ 89719400988621L;
      return d<"f">(this.iR, this.iT, this.ii, this.iW, 7188184440996042601L, var1);
   }

   public static int C(double var0, double var2, double var4, double var6) {
      int var8 = Math.round((float)(var6 * 255.0));
      int var9 = Math.round((float)(var0 * 255.0));
      int var10 = Math.round((float)(var2 * 255.0));
      int var11 = Math.round((float)(var4 * 255.0));
      return (var8 & 0xFF) << 24 | (var9 & 0xFF) << 16 | (var10 & 0xFF) << 8 | var11 & 0xFF;
   }

   public float J() {
      long var1 = a ^ 2021232893578L;
      return d<"m">(this, 4792978184564965910L, var1)[0];
   }

   public float R() {
      long var1 = a ^ 50250943709495L;
      return d<"m">(this, 6717462058621279659L, var1)[2];
   }

   public float U() {
      long var1 = a ^ 49166218531312L;
      return d<"m">(this, -8215065850893120148L, var1)[1];
   }

   public float[] d() {
      long var1 = a ^ 26847286009672L;
      float var3 = Math.max(d<"m">(this, 235399131809470737L, var1), Math.max(d<"m">(this, 234277209789401229L, var1), d<"m">(this, 235647693326863967L, var1)))
         / 255.0F;
      float var4 = Math.min(d<"m">(this, 235399131809470737L, var1), Math.min(d<"m">(this, 234277209789401229L, var1), d<"m">(this, 235647693326863967L, var1)))
         / 255.0F;
      float var5 = (var3 + var4) / 2.0F;
      float var6 = var3 - var4;
      float var7 = var6 == 0.0F ? 0.0F : var6 / (1.0F - Math.abs(2.0F * var5 - 1.0F));
      return new float[]{d<"m">(this, 235701673846329703L, var1), var7, var5};
   }

   public String T(float var1) {
      long var2 = a ^ 89161951021568L;
      float[] var4 = d<"m">(this, 1589599691923177582L, var2);
      return Math.round(Math.clamp(var1, 0.0F, 1.0F) * 360.0F) + ", " + Math.round(var4[1] * 100.0F) + ", " + Math.round(var4[2] * 100.0F);
   }

   public float[] u() {
      return new float[]{(float)this.iR, (float)this.iT, (float)this.ii, (float)this.iW};
   }

   public String E() {
      long var1 = a ^ 131186724004956L;
      return String.format(
         "#%02X%02X%02X%02X",
         Math.round(d<"m">(this, 8669852511369550680L, var1)),
         Math.round(d<"m">(this, 8669466089670255109L, var1)),
         Math.round(d<"m">(this, 8670624293325960089L, var1)),
         Math.round(d<"m">(this, 8669815685997933899L, var1))
      );
   }

   public od g() {
      return new od(this.iR * this.iW, this.iT * this.iW, this.ii * this.iW, this.iW);
   }

   private float[] n() {
      long var1 = a ^ 30781551477953L;
      return d<"f">(
         Math.round(d<"m">(this, 1787170214600983192L, var1)),
         Math.round(d<"m">(this, 1786049392679359236L, var1)),
         Math.round(d<"m">(this, 1786860052445943254L, var1)),
         1786002284931772887L,
         var1
      );
   }

   private static int p(float var0, float var1, float var2) {
      long var3 = a ^ 124373160643926L;
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;
      if (var1 == 0.0F) {
         var5 = var6 = var7 = (int)(var2 * 255.0F + 0.5F);
      } else {
         float var8 = (var0 - (float)Math.floor(var0)) * 6.0F;
         float var9 = var8 - (float)Math.floor(var8);
         float var10 = var2 * (1.0F - var1);
         float var11 = var2 * (1.0F - var1 * var9);
         float var12 = var2 * (1.0F - var1 * (1.0F - var9));
         switch ((int)var8) {
            case 0:
               var5 = d<"f">(var2, 5861772308517146783L, var3);
               var6 = d<"f">(var12, 5861772308517146783L, var3);
               var7 = d<"f">(var10, 5861772308517146783L, var3);
               break;
            case 1:
               var5 = d<"f">(var11, 5861772308517146783L, var3);
               var6 = d<"f">(var2, 5861772308517146783L, var3);
               var7 = d<"f">(var10, 5861772308517146783L, var3);
               break;
            case 2:
               var5 = d<"f">(var10, 5861772308517146783L, var3);
               var6 = d<"f">(var2, 5861772308517146783L, var3);
               var7 = d<"f">(var12, 5861772308517146783L, var3);
               break;
            case 3:
               var5 = d<"f">(var10, 5861772308517146783L, var3);
               var6 = d<"f">(var11, 5861772308517146783L, var3);
               var7 = d<"f">(var2, 5861772308517146783L, var3);
               break;
            case 4:
               var5 = d<"f">(var12, 5861772308517146783L, var3);
               var6 = d<"f">(var10, 5861772308517146783L, var3);
               var7 = d<"f">(var2, 5861772308517146783L, var3);
               break;
            case 5:
               var5 = d<"f">(var2, 5861772308517146783L, var3);
               var6 = d<"f">(var10, 5861772308517146783L, var3);
               var7 = d<"f">(var11, 5861772308517146783L, var3);
         }
      }

      return 0xFF000000 | var5 << 16 | var6 << 8 | var7;
   }

   private static float[] z(int var0, int var1, int var2) {
      int var3 = Math.max(var0, Math.max(var1, var2));
      int var4 = Math.min(var0, Math.min(var1, var2));
      float var5 = var3 / 255.0F;
      float var6 = var3 == 0 ? 0.0F : (float)(var3 - var4) / var3;
      float var7 = 0.0F;
      if (var6 != 0.0F) {
         float var8 = (float)(var3 - var0) / (var3 - var4);
         float var9 = (float)(var3 - var1) / (var3 - var4);
         float var10 = (float)(var3 - var2) / (var3 - var4);
         if (var0 == var3) {
            var7 = var10 - var9;
         } else if (var1 == var3) {
            var7 = 2.0F + var8 - var10;
         } else {
            var7 = 4.0F + var9 - var8;
         }

         var7 /= 6.0F;
         if (var7 < 0.0F) {
            var7++;
         }
      }

      return new float[]{var7, var6, var5};
   }

   private static int j(float var0) {
      return (int)(var0 * 255.0F + 0.5F);
   }

   private static double p(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   static {
      long var0 = a ^ 109585159038529L;
      c();
      j = d<"f">(255.0F, 0.0F, 0.0F, 4200119432369659660L, var0);
      D = d<"f">(0.0F, 255.0F, 71.0F, 4200119432369659660L, var0);
      s = d<"f">(0.0F, 255.0F, 255.0F, 4200119432369659660L, var0);
      e = d<"f">(0.0F, 71.0F, 255.0F, 4200119432369659660L, var0);
      W = d<"f">(128.0F, 205.0F, 255.0F, 4200119432369659660L, var0);
      N = d<"f">(88.0F, 86.0F, 214.0F, 4200119432369659660L, var0);
      m = d<"f">(255.0F, 255.0F, 0.0F, 4200119432369659660L, var0);
      r = d<"f">(255.0F, 155.0F, 0.0F, 4200119432369659660L, var0);
      i = d<"f">(151.0F, 71.0F, 255.0F, 4200119432369659660L, var0);
      l = d<"f">(255.0F, 45.0F, 85.0F, 4200119432369659660L, var0);
      B = d<"f">(192.0F, 192.0F, 192.0F, 4200119432369659660L, var0);
      t = d<"f">(44.0F, 44.0F, 44.0F, 4200119432369659660L, var0);
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      }

      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 57;
         case 1 -> 28;
         case 2 -> 19;
         case 3 -> 34;
         case 4 -> 41;
         case 5 -> 0;
         case 6 -> 30;
         case 7 -> 5;
         case 8 -> 46;
         case 9 -> 58;
         case 10 -> 55;
         case 11 -> 59;
         case 12 -> 16;
         case 13 -> 44;
         case 14 -> 6;
         case 15 -> 56;
         case 16 -> 7;
         case 17 -> 25;
         case 18 -> 52;
         case 19 -> 10;
         case 20 -> 26;
         case 21 -> 27;
         case 22 -> 47;
         case 23 -> 43;
         case 24 -> 15;
         case 25 -> 2;
         case 26 -> 35;
         case 27 -> 1;
         case 28 -> 3;
         case 29 -> 36;
         case 30 -> 17;
         case 31 -> 60;
         case 32 -> 42;
         case 33 -> 48;
         case 34 -> 23;
         case 35 -> 50;
         case 36 -> 61;
         case 37 -> 20;
         case 38 -> 63;
         case 39 -> 54;
         case 40 -> 37;
         case 41 -> 18;
         case 42 -> 21;
         case 43 -> 24;
         case 44 -> 22;
         case 45 -> 32;
         case 46 -> 9;
         case 47 -> 39;
         case 48 -> 31;
         case 49 -> 4;
         case 50 -> 38;
         case 51 -> 13;
         case 52 -> 11;
         case 53 -> 33;
         case 54 -> 14;
         case 55 -> 29;
         case 56 -> 53;
         case 57 -> 51;
         case 58 -> 8;
         case 59 -> 12;
         case 60 -> 49;
         case 61 -> 62;
         case 62 -> 40;
         default -> 45;
      };
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      q[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      p[0] = ";Ju]";
      p[1] = float.class;
      q[1] = "java/lang/Float";
      p[2] = double.class;
      q[2] = "java/lang/Double";
      p[3] = int.class;
      q[3] = "java/lang/Integer";
      p[4] = "9/v";
      p[5] = "Br";
      p[6] = "]h\u0005c";
      p[7] = "F\u001f7S'vM\u0010&\u001cZn^\u0017/U";
      p[8] = "x\u0004";
      p[9] = "b\u007f";
      p[10] = "^\u001bi*KRU\u0014xe*\\^\u001f|?";
      p[11] = "x,l\u0001y#p'cl^Ix,l\u0001y#p'cl-7fvdQ$7\"=\u0005\u000f\u007f v*o\u0007t/\u001b";
      p[12] = "\u0011>^naY\u00195Q\u0003^3Ke]sb\u0003\u00146[r\f";
      p[13] = "\u001fU{Fs\u0003\u0017^t+liF\u000fbHaX\fF\u007fN\u001eSMNqT/\u0019\u0004Sw+$X\f]m\u001an\u0011\u0011[\u0012\u0015}\f\u0007\\+HsS\u0001>";
      p[14] = "\u000b]\u007fi,l\u0003Vp\u0004\b\u0006R\u0007fg>7\u0018N{aAe\u0003_{i+m\bP\u0016";
      p[15] = ":0Q;|w2;^V~\u001d`kR&\u007f-?8T'\u0011$i1H8!{:7IV(-3+Vfw~5*85zt46R=q{Y";
      p[16] = "`\t5`/kh\u0002:\r \u0001:R6},1e\u00010|B;2\u0012?rsq{\u000f9\r";
      p[17] = "\u0006Fq~m#\u000eM~\u0013lI[N}hbp\u0006@\"n\u0000";
      p[18] = "+\u001a>]Z\u0011#\u001110S{qA=@YK.\u0012;A7\u0018#\u0018:]]\u0010(\u0017W";
      p[19] = "wj\u0003D5\u0019\u007fa\f)\u0002s-1\u0000Y6Crb\u0006XX\u0010\u007fh\u0007D2\u0018tgj";
      p[20] = "e\u001bD>a&dEZ)\u001eA^\u001a\u001d2qg`\u001bC,f";
      p[21] = "\u0018\u001fO\u007f\u0003\u001e\u0010\u0014@\u0012\btE\u0017Ci\fM\u0018\u0019\u001con";
      p[22] = ":%[\u0013?{2.T~\u0000\u0011`~X\u000e<!?-^\u000fR(i$B\u0010bw:\"C~k!3>\\N4r5?2Gb{) \u0002\u00181}(NQ\u0015;|4$Y\u001e4\u0011";
      p[23] = "J|\\yw4BwS\u0014\u007f^\u0010iH%{c\u0019i\fn\u001a=B~Xyp5Iq5";
      p[24] = "}K^b{|u@Q\u000fT\u0016'\u0010]\u007fx&xC[~\u0016";
      p[25] = "seRO\u0012\u001b{n]\"\u0012q)>QR\u0011AvmWS\u007f";
      p[26] = "@\u000bN\u000fC\rH\u0000Abug\u001aPM\u0012@WE\u0003K\u0013.";
      p[27] = "a/i|\u001aMl+#*'Z]hb;^K<74;[\"d+.qF\u001fm+j:'\u001b#(b!\u001a\u0012#l)@";
      p[28] = "\u0012>/dQ0\u001a5 \tcZHe,yRj\u00176*x<";
      p[29] = "d*UL.xl!Z! \u0012>?A\u0010\"/7?\u0005[Cql(QL)yg'<";
      p[30] = "/_M\u0012V\u001b'TB\u007fpquJYNZL|J\u001d\u0005;H2I\u0015\u001e\u0006A2\r^\u007f\u0002\u000f1\u0005EB\u000b\u000fuN$FE\f}U\u0019OEH64\u001eNK\u00123\u0005T\u0007V\u0014L";
      p[31] = "s@5'\u0017){K:J\u0002C)\u001b6:\u0014svH0;zz A,$J%sG-JCsz[2z\u001c |Z\\pK3sTm:\u0002.u+";
      p[32] = "nrc&\u0000qfylK\u0015\u001b4gwz\f&=g31m\"sd;*P+s pKTep(kv]e4c\nr\u0013f<x7{\u0013\"w\u0019";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4], false, od.class.getClassLoader());
            p[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            p[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  p[var4] = new SimpleImmutableEntry<>(var13, var8);
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = j(715065193446997L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            p[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(715065193446997L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  p[var4] = new SimpleImmutableEntry<>(var19, var8);
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(715065193446997L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 249 && var8 != 'Z' && var8 != 'D' && var8 != 231) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)p[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)p[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/od" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
