package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

public record wd(wX Bf, mz ND, mz N_, float CD, boolean Ws, boolean Wv, boolean WX, double Ua, int Zo, dw eG) {
   private static final double x = 0.5;
   private static final double X = 0.1251;
   static final double D = 0.3;
   public static final double h = 1.8;
   private static final double L = 2.2026431718061676;
   private static final double P = 0.5;
   private static final long a = odd.gj(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[48];
   private static final String[] c = new String[48];

   public wd(wX Bf, mz ND, mz N_, float CD, boolean Ws, boolean Wv, boolean WX, double Ua, int Zo, dw eG) {
      Objects.requireNonNull(Bf, null);
      Objects.requireNonNull(ND, null);
      Objects.requireNonNull(N_, null);
      Objects.requireNonNull(eG, null);
      this.Bf = Bf;
      this.ND = ND;
      this.N_ = N_;
      this.CD = CD;
      this.Ws = Ws;
      this.Wv = Wv;
      this.WX = WX;
      this.Ua = Ua;
      this.Zo = Zo;
      this.eG = eG;
   }

   public static wd V(mz var0, mz var1, float var2, boolean var3, boolean var4, double var5, int var7, dw var8, wH var9) {
      long var10 = a ^ 79213895570331L;
      Objects.requireNonNull(var0, null);
      Objects.requireNonNull(var8, null);
      Objects.requireNonNull(var9, null);
      boolean var12 = a<"s">(var0, var8, var9, -3615119548934633232L, var10);
      return new wd(a<"s">(var0, var3, var12, var8, var9, -3613370870164221647L, var10), var0, var1, var2, var3, var12, var4, var5, var7, var8);
   }

   public static wX a(mz var0, boolean var1, dw var2, wH var3) {
      long var4 = a ^ 12774741880129L;
      Objects.requireNonNull(var0, null);
      Objects.requireNonNull(var2, null);
      Objects.requireNonNull(var3, null);
      return a<"s">(var0, var1, a<"s">(var0, var2, var3, 3679089574698989098L, var4), var2, var3, 3675211915068895211L, var4);
   }

   private static boolean E(mz var0, dw var1, wH var2) {
      long var3 = a ^ 106573929401012L;
      return a<"Y">(
         var2,
         a<"Y">(
            var1,
            (int)Math.floor(a<"è">(var0, -3101686035559497504L, var3)),
            (int)Math.floor(a<"è">(var0, -3100288838909874218L, var3) + 0.1251),
            (int)Math.floor(a<"è">(var0, -3100160219571292090L, var3)),
            -3101297128464265068L,
            var3
         ),
         a<"ò">(-3099985998885012273L, var3),
         -3101495098457657511L,
         var3
      );
   }

   private static wX C(mz var0, boolean var1, boolean var2, dw var3, wH var4) {
      long var5 = a ^ 82049493657949L;
      int var7 = (int)Math.floor(a<"è">(var0, -640159266736970999L, var5));
      int var8 = (int)Math.floor(a<"è">(var0, -643118890984940625L, var5));
      int var9 = (int)Math.floor(a<"è">(var0, -643832468025963457L, var5) + (var2 ? 0.1251 : 0.5));
      if (var9 > (int)Math.floor(a<"è">(var0, -643832468025963457L, var5))
         && !a<"Y">(var4, a<"Y">(var3, var7, var9, var8, -640407509358939267L, var5), a<"ò">(-639564627967353627L, var5), -640517398330815312L, var5)) {
         var9 = (int)Math.floor(a<"è">(var0, -643832468025963457L, var5));
      }

      if (var1 && !var2 && !a<"s">(var4, var3, var7, var9 - 1, var8, -640261781104550794L, var5)) {
         double var10 = Double.MAX_VALUE;

         for (int var12 = (int)Math.floor(a<"è">(var0, -640159266736970999L, var5) - 0.3);
            var12 <= (int)Math.floor(a<"è">(var0, -640159266736970999L, var5) + 0.3);
            var12++
         ) {
            for (int var13 = (int)Math.floor(a<"è">(var0, -643118890984940625L, var5) - 0.3);
               var13 <= (int)Math.floor(a<"è">(var0, -643118890984940625L, var5) + 0.3);
               var13++
            ) {
               double var14 = Math.abs(a<"è">(var0, -640159266736970999L, var5) - var12 - 0.5)
                  + Math.abs(a<"è">(var0, -643118890984940625L, var5) - var13 - 0.5);
               if (var14 < var10 && a<"s">(var4, var3, var12, var9 - 1, var13, -640261781104550794L, var5)) {
                  var10 = var14;
                  var7 = var12;
                  var8 = var13;
               }
            }
         }

         if (var10 == Double.MAX_VALUE
            && a<"è">(var0, -643832468025963457L, var5) < var9
            && a<"s">(var4, var3, var7, var9 - 2, var8, -643573887746057779L, var5)) {
            var9--;
         }
      }

      return new wX(var7, var9, var8);
   }

   private static boolean j(wH var0, dw var1, int var2, int var3, int var4) {
      long var5 = a ^ 116205326482805L;
      return a<"Y">(var0, a<"Y">(var1, var2, var3, var4, 2536920689063110485L, var5), a<"ò">(2538075517091719057L, var5), 2536740444265519256L, var5);
   }

   private static boolean T(wH var0, dw var1, int var2, int var3, int var4) {
      long var5 = a ^ 133176272989332L;
      return a<"Y">(var0, a<"Y">(var1, var2, var3, var4, 3663083749974161076L, var5), a<"ò">(3663419209175334052L, var5), 3662938676764412281L, var5);
   }

   public boolean W4() {
      long var1 = a ^ 103842591514321L;
      return a<"s">(
            a<"è">(this.ND, 40996837168780421L, var1),
            a<"Y">(this.Bf, 44714818010099904L, var1),
            a<"è">(this.N_, 40996837168780421L, var1),
            41055948008406148L,
            var1
         )
         || a<"s">(
            a<"è">(this.ND, 44818467795512355L, var1),
            a<"Y">(this.Bf, 40814269975360574L, var1),
            a<"è">(this.N_, 44818467795512355L, var1),
            41055948008406148L,
            var1
         );
   }

   private static boolean T(double var0, int var2, double var3) {
      int var5 = (int)Math.floor(var0);
      return var5 > var2 && var3 > 0.0 || var5 < var2 && var3 < 0.0;
   }

   public boolean W0() {
      long var1 = a ^ 98858626335844L;
      return a<"Y">(this, a<"è">(this.ND, -2727877357391720912L, var1), a<"è">(this.ND, -2726298796788156778L, var1), -2726091812724555754L, var1)
         && !a<"Y">(
            this,
            a<"è">(this.ND, -2727877357391720912L, var1) + a<"è">(this.N_, -2727877357391720912L, var1) * 2.2026431718061676,
            a<"è">(this.ND, -2726298796788156778L, var1) + a<"è">(this.N_, -2726298796788156778L, var1) * 2.2026431718061676,
            -2726091812724555754L,
            var1
         );
   }

   private boolean e(double var1, double var3) {
      long var5 = a ^ 9539633477948L;
      int var7 = (int)Math.floor(a<"è">(this.ND, 7453993922103712862L, var5) - 0.5) - 1;
      int var8 = (int)Math.floor(a<"è">(this.ND, 7453993922103712862L, var5));

      for (int var9 = (int)Math.floor(var1 - 0.3); var9 <= (int)Math.floor(var1 + 0.3); var9++) {
         for (int var10 = (int)Math.floor(var3 - 0.3); var10 <= (int)Math.floor(var3 + 0.3); var10++) {
            for (int var11 = var7; var11 <= var8; var11++) {
               if (a<"Y">(this, var9, var11, var10, var1, var3, 7457189206713010044L, var5)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private boolean j(int var1, int var2, int var3, double var4, double var6) {
      long var8 = a ^ 29072347642988L;
      Kr var10 = a<"Y">(
         a<"Y">(this.eG, var1, var2, var3, -6760606538455144884L, var8),
         a<"Y">(a<"Y">(a<"s">(-6759917023813520484L, var8), -6764020379950761887L, var8), -6760454536018798556L, var8),
         a<"ò">(-6760015931110514376L, var8),
         -6760392279779803672L,
         var8
      );

      for (W5 var12 : a<"Y">(var10, -6760206745104102514L, var8)) {
         double var13 = var2 + a<"è">(var12, -6763959084317093684L, var8);
         if (var13 >= a<"è">(this.ND, -6763855615930705650L, var8) - 0.5
            && var13 <= a<"è">(this.ND, -6763855615930705650L, var8) + 1.0E-6
            && var1 + a<"è">(var12, -6763551058959610889L, var8) < var4 + 0.3
            && var1 + a<"è">(var12, -6763788005606216908L, var8) > var4 - 0.3
            && var3 + a<"è">(var12, -6764196812498598738L, var8) < var6 + 0.3
            && var3 + a<"è">(var12, -6760180402253257754L, var8) > var6 - 0.3) {
            return true;
         }
      }

      return false;
   }

   public boolean WS() {
      long var1 = a ^ 47726643880933L;
      return this.Ws
         || this.Wv
         || a<"s">(
            a<"Y">(
               this.eG,
               a<"Y">(this.Bf, 4443556372710166004L, var1),
               a<"Y">(this.Bf, 4443141826675324163L, var1),
               a<"Y">(this.Bf, 4442085547670096138L, var1),
               4441869973658352069L,
               var1
            ),
            4442869422191770643L,
            var1
         );
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 12;
         case 1 -> 5;
         case 2 -> 60;
         case 3 -> 15;
         case 4 -> 54;
         case 5 -> 13;
         case 6 -> 47;
         case 7 -> 6;
         case 8 -> 26;
         case 9 -> 30;
         case 10 -> 1;
         case 11 -> 43;
         case 12 -> 62;
         case 13 -> 0;
         case 14 -> 63;
         case 15 -> 29;
         case 16 -> 36;
         case 17 -> 14;
         case 18 -> 2;
         case 19 -> 56;
         case 20 -> 19;
         case 21 -> 3;
         case 22 -> 25;
         case 23 -> 59;
         case 24 -> 49;
         case 25 -> 38;
         case 26 -> 11;
         case 27 -> 41;
         case 28 -> 45;
         case 29 -> 24;
         case 30 -> 40;
         case 31 -> 44;
         case 32 -> 55;
         case 33 -> 50;
         case 34 -> 37;
         case 35 -> 17;
         case 36 -> 48;
         case 37 -> 46;
         case 38 -> 20;
         case 39 -> 35;
         case 40 -> 58;
         case 41 -> 16;
         case 42 -> 42;
         case 43 -> 53;
         case 44 -> 9;
         case 45 -> 4;
         case 46 -> 34;
         case 47 -> 10;
         case 48 -> 31;
         case 49 -> 51;
         case 50 -> 52;
         case 51 -> 32;
         case 52 -> 23;
         case 53 -> 22;
         case 54 -> 7;
         case 55 -> 57;
         case 56 -> 21;
         case 57 -> 28;
         case 58 -> 33;
         case 59 -> 8;
         case 60 -> 39;
         case 61 -> 61;
         case 62 -> 27;
         default -> 18;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "FP\u0010;";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = "D1jr";
      b[3] = "xQZ\u0016";
      b[4] = "r\u00142N";
      b[5] = boolean.class;
      c[5] = "java/lang/Boolean";
      b[6] = "U-,1";
      b[7] = int.class;
      c[7] = "java/lang/Integer";
      b[8] = "\u0001nF\u0012";
      b[9] = "29|\u0014";
      b[10] = "z-\u0002H";
      b[11] = "W>7y";
      b[12] = "\u001b\u0017u5";
      b[13] = "F}=(";
      b[14] = "\u0005\u00063U{";
      b[15] = ",g\"PPO2o8\u001f2S5r";
      b[16] = "%k\u0013Z2K.d\u0002\u0015SE%o\u0006O";
      b[17] = "\u0016kB|I[Y2\u001e>2m)6Mi_^E4\u000bz\r";
      b[18] = " %1@ \u0019'=kQ[,\u001did@0\ba0wT[]-6wR=\u0006f43/a\u0001|2pO:\u0011m;\n\u0014;\u000b} x^7\u0001rY";
      b[19] = "TSeWy\u000e\u000b\u0005oUHmj\u00058C-X\u0017DqR42";
      b[20] = "(]NzOzqNZ\u0011z\u0006!\rH|Gj#K[.";
      b[21] = "N\u0014a1\u0012\u000e\u0001M=si7qIn$\u0004\u000b\u001dK(7V";
      b[22] = "\u0012\u0017\u0015hJ;@L\u0000\u007f#y+N\ni]j\u0013\u001cQ|J";
      b[23] = "'=#<`h %y-\u001b}\u001ax&:vqvz`)$\u0010#\u007fq>z|!9bl\u001b+z+x*iav!wS";
      b[24] = "0}b\\QPfwg\\-@\u0000}:\u0004\u001d\u000ex*n\u001eQ?";
      b[25] = "Rc\u0010\r:j\ts\u0001\u0004@Ih8\u001c\u000224\u0018lN\u0005|\nSc\u001b\u00069x\u0019o\u0011\t@";
      b[26] = "r\u001b\u0013\u0004\u0007m+\b\u0007o1\u0011{K\u0015\u0002\u000f}y\r\u0006P";
      b[27] = "[m\rRAT\u00144Q\u0010:qd0\u0002GWQ\b2DT\u0005";
      b[28] = "'m\u001f\u0003?4u6\n\u0014V}\u001e4\u0000\u0002(e&f[\u0017?";
      b[29] = "V^cL7\u001e\t\biN\u0006eh\b>XcH\u0015IwIz\"";
      b[30] = "x_\u0015;^[\u007fGO*%AE\u0019N5NY%B^$G#y\u0013A)XE\"XCm%\u001e~\\K>X_7MRT\u0018\u0018:FD)YQ+_.i\u001e\\ IS(WM9#\u00154OC<Q_8ELE";
      b[31] = "+y'b6md { Mb\u0014$(w hx&ndr";
      b[32] = "KCsW\u001fm\u0019\u0018f@v\rr\u001alV\b<JH7C\u001f";
      b[33] = "A|\u001a7\u0003B\u000e%Fuxj~!\u0015\"\u0015G\u0012#S1G";
      b[34] = "e#$A\u001df3)!AaOUz+\u0018^u:,!\u001d^\t";
      b[35] = "\u0016mLYk_I;F[Z\u000e(8AT1R\u0014g\u0017^3";
      b[36] = "ZAzW?a\u000e\u0013}\u0019\u0001za\u001c\u007f\u0018bt\rP&I~\u0011_GxN0-\u0000\u0011rL\u0001 \n@\u007f\u0019n`PV!%";
      b[37] = "{\b\u0004db\u001a,\\\u001e(S\u001a\u0012\u0006\u0002i0\u0007~J[8,b";
      b[38] = "\\9\u0003\u0016\u0005`\u001cc\u0015H9dm;\u0010F\u00073\u0001o\u000fI@\u000f";
      b[39] = "YD\bJVc\u000b\u001f\u001d]??`\u001d\u0017KA2XOL^V";
      b[40] = "n\n,,G\u000fi\u0012v=<\u0015SK,<Y\u001d.\ne-@wnMh&V\n/\u0004y?<Jh\tr)A\u000b!\u0018kC\u0005I:\u001bv/\u0007\u000f)I\u0017z\u0002\u001e>\u0017{xD\rlv,#V\u0017*\u0004f/\\\u0018S";
      b[41] = "b\u00017\f<\u00159\u0011&\u0005F\u0018XZ;\u00034K(\u000ei\u0004zua\u0001)\u0019/M3Z<\u000eFN8\u000b6\u001e4\u00044\u00019g";
      b[42] = "lrM\u001adOkj\u0017\u000b\u001f|Q>\u0018\u001at^-g\u000b\u000e\u001f\f1d\u0016\fmF=n\u0019u$W;n\u000f\u0007n[1avI/X,s\u0010\u0012dZh\u000eL\u0015~\\+n\u0017\u0005oUQ0\u001d\u0013t\u0006moK\u0019v7";
      b[43] = "P\u001bp\f\u0004:\u000bPrHy\u0013l\u0016$\u000e\u001c6\u0011Wm\u001f\u0005\\Q\u0010`\u0014\u0013!\u0010Yq\ryaWTz\u001b\u0004 \u001eEcqB1\bY!\u0001\u0016c\u000f\u0017\u001f";
      b[44] = "^z\u0010\u0015e#\u0001,\u001a\u0017TD`,M\u00011u\u001dm\u0004\u0010(\u001f";
      b[45] = "r#\u0007[ -u;]J[\tOe\\U0//>LD9UsoSI&3($Q\r[ht Y^&)=1@4fn0:VI''!#<\t`**5AH);3_\u0007T156-MX;:O";
      b[46] = "\u0011ol8~bH|xSs\u001e\u0018?j>vr\u001ayyl";
      b[47] = "rynk7\u001aua4zL>O<km!\u0003#>-~sbr>*a&\u001f3w;xL[ql8e Y7\u007fj\u0004w\u0002%e,v=\u000e/jU";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, wd.class.getClassLoader());
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1187973267631590L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1187973267631590L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1187973267631590L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 232 && var8 != 255 && var8 != 242 && var8 != 164) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 's') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 242) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/wd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
