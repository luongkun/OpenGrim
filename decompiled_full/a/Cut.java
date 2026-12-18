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

public record Cut(cI I2, s1 cz, cI Iy, cI I9) {
   public static final Cut G;
   private static final long a = odd.nP(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[35];
   private static final String[] c = new String[35];

   public Cut(cI I2, s1 cz, cI Iy, cI I9) {
      Objects.requireNonNull(I2, null);
      Objects.requireNonNull(cz, null);
      Objects.requireNonNull(Iy, null);
      Objects.requireNonNull(I9, null);
      this.I2 = I2;
      this.cz = cz;
      this.Iy = Iy;
      this.I9 = I9;
   }

   public static Cut m(cI var0) {
      long var1 = a ^ 63032964188941L;
      return new Cut(var0, a<"i">(6140704427850285945L, var1), a<"i">(6140788445562516586L, var1), a<"i">(6140803438452636618L, var1));
   }

   public static Cut O(s1 var0) {
      long var1 = a ^ 5715302899958L;
      return new Cut(a<"i">(-4700710899766357967L, var1), var0, a<"i">(-4700831221968904303L, var1), a<"i">(-4700710899766357967L, var1));
   }

   public static Cut W(double var0) {
      long var2 = a ^ 102467992485422L;
      return a<"ñ">(new cI(var0, var0, var0), 2311512356999433718L, var2);
   }

   public static Cut H(cI var0) {
      long var1 = a ^ 45374775005095L;
      return new Cut(a<"i">(5877923335314046816L, var1), a<"i">(5877824462149601235L, var1), var0, a<"i">(5877923335314046816L, var1));
   }

   public static Cut g(cI var0, s1 var1, cI var2) {
      long var3 = a ^ 122843596723561L;
      return new Cut(var0, var1, var2, a<"i">(-3792924940027173458L, var3));
   }

   public CJ5 J() {
      long var1 = a ^ 127004504266684L;
      if (this == G) {
         return a<"i">(5297651899532337417L, var1);
      }

      double[] var3 = new double[12];
      a<"ß">(this, var3, 0, 5297458854541907408L, var1);
      return new CJ5(var3[0], var3[1], var3[2], var3[3], var3[4], var3[5], var3[6], var3[7], var3[8], var3[9], var3[10], var3[11]);
   }

   public void U(CJ5 var1, double[] var2, int var3) {
      long var4 = a ^ 121212577094582L;
      a<"ß">(this, var2, var3, 5012022043411143130L, var4);
      if (var1 != a<"i">(5012251200142798083L, var4)) {
         a<"ß">(var1, var2, var3, 5011687233745958180L, var4);
      }
   }

   public void v(double[] var1, int var2) {
      long var3 = a ^ 62686888776813L;
      assert var2 >= 0 && var2 + 12 <= var1.length : "offset " + var2 + " leaves no room for 12 in " + var1.length;
      if (a<"ß">(this.cz, 745125482445614761L, var3) == 0.0
         && a<"ß">(this.cz, 744731338659448705L, var3) == 0.0
         && a<"ß">(this.cz, 744456069963036673L, var3) == 0.0
         && a<"ß">(this.cz, 744078076876126584L, var3) == 1.0) {
         a<"ß">(this, var1, var2, 744121590664980403L, var3);
      } else {
         a<"ß">(this, var1, var2, 744195581664764424L, var3);
      }
   }

   private void U(double[] var1, int var2) {
      long var3 = a ^ 20609551361764L;
      double var5 = a<"ß">(this.Iy, 4096642866955570018L, var3);
      double var7 = a<"ß">(this.Iy, 4098230182565197803L, var3);
      double var9 = a<"ß">(this.Iy, 4097572484108364208L, var3);
      var1[var2] = var5;
      var1[var2 + 1] = 0.0;
      var1[var2 + 2] = 0.0;
      var1[var2 + 3] = a<"ß">(this.I2, 4096642866955570018L, var3)
         + a<"ß">(this.I9, 4096642866955570018L, var3)
         - var5 * a<"ß">(this.I9, 4096642866955570018L, var3);
      var1[var2 + 4] = 0.0;
      var1[var2 + 5] = var7;
      var1[var2 + 6] = 0.0;
      var1[var2 + 7] = a<"ß">(this.I2, 4098230182565197803L, var3)
         + a<"ß">(this.I9, 4098230182565197803L, var3)
         - var7 * a<"ß">(this.I9, 4098230182565197803L, var3);
      var1[var2 + 8] = 0.0;
      var1[var2 + 9] = 0.0;
      var1[var2 + 10] = var9;
      var1[var2 + 11] = a<"ß">(this.I2, 4097572484108364208L, var3)
         + a<"ß">(this.I9, 4097572484108364208L, var3)
         - var9 * a<"ß">(this.I9, 4097572484108364208L, var3);
   }

   private void Y(double[] var1, int var2) {
      long var3 = a ^ 58840664800724L;
      double var5 = a<"ß">(this.cz, -6633876888267586149L, var3);
      double var7 = var5 <= 0.0 ? 0.0 : 1.0 / var5;
      double var9 = a<"ß">(this.cz, -6634300135887894768L, var3) * var7;
      double var11 = a<"ß">(this.cz, -6634684384103010760L, var3) * var7;
      double var13 = a<"ß">(this.cz, -6634406598308064840L, var3) * var7;
      double var15 = var5 <= 0.0 ? 1.0 : a<"ß">(this.cz, -6635364034033233727L, var3) * var7;
      double var17 = (1.0 - 2.0 * (var11 * var11 + var13 * var13)) * a<"ß">(this.Iy, -6635467156927098798L, var3);
      double var19 = 2.0 * (var9 * var11 - var15 * var13) * a<"ß">(this.Iy, -6633818063583728421L, var3);
      double var21 = 2.0 * (var9 * var13 + var15 * var11) * a<"ß">(this.Iy, -6634462733257330048L, var3);
      double var23 = 2.0 * (var9 * var11 + var15 * var13) * a<"ß">(this.Iy, -6635467156927098798L, var3);
      double var25 = (1.0 - 2.0 * (var9 * var9 + var13 * var13)) * a<"ß">(this.Iy, -6633818063583728421L, var3);
      double var27 = 2.0 * (var11 * var13 - var15 * var9) * a<"ß">(this.Iy, -6634462733257330048L, var3);
      double var29 = 2.0 * (var9 * var13 - var15 * var11) * a<"ß">(this.Iy, -6635467156927098798L, var3);
      double var31 = 2.0 * (var11 * var13 + var15 * var9) * a<"ß">(this.Iy, -6633818063583728421L, var3);
      double var33 = (1.0 - 2.0 * (var9 * var9 + var11 * var11)) * a<"ß">(this.Iy, -6634462733257330048L, var3);
      var1[var2] = var17;
      var1[var2 + 1] = var19;
      var1[var2 + 2] = var21;
      var1[var2 + 3] = a<"ß">(this.I2, -6635467156927098798L, var3)
         + a<"ß">(this.I9, -6635467156927098798L, var3)
         - var17 * a<"ß">(this.I9, -6635467156927098798L, var3)
         - var19 * a<"ß">(this.I9, -6633818063583728421L, var3)
         - var21 * a<"ß">(this.I9, -6634462733257330048L, var3);
      var1[var2 + 4] = var23;
      var1[var2 + 5] = var25;
      var1[var2 + 6] = var27;
      var1[var2 + 7] = a<"ß">(this.I2, -6633818063583728421L, var3)
         + a<"ß">(this.I9, -6633818063583728421L, var3)
         - var23 * a<"ß">(this.I9, -6635467156927098798L, var3)
         - var25 * a<"ß">(this.I9, -6633818063583728421L, var3)
         - var27 * a<"ß">(this.I9, -6634462733257330048L, var3);
      var1[var2 + 8] = var29;
      var1[var2 + 9] = var31;
      var1[var2 + 10] = var33;
      var1[var2 + 11] = a<"ß">(this.I2, -6634462733257330048L, var3)
         + a<"ß">(this.I9, -6634462733257330048L, var3)
         - var29 * a<"ß">(this.I9, -6635467156927098798L, var3)
         - var31 * a<"ß">(this.I9, -6633818063583728421L, var3)
         - var33 * a<"ß">(this.I9, -6634462733257330048L, var3);
   }

   public cI E(cI var1) {
      long var2 = a ^ 74358178809624L;
      return a<"ß">(a<"ß">(this, 6422913599673604145L, var2), var1, 6422158114905118552L, var2);
   }

   public cI K(cI var1) {
      long var2 = a ^ 8928887901966L;
      return a<"ß">(a<"ß">(this, -3371913687748669401L, var2), var1, -3371320376144735067L, var2);
   }

   public cI O(cI var1) {
      long var2 = a ^ 54965633521605L;
      return a<"ß">(a<"ß">(this, 5332182514667096300L, var2), var1, 5331137467253797854L, var2);
   }

   public Cut J(Cut var1, double var2) {
      long var4 = a ^ 45277080972665L;
      return new Cut(
         a<"ß">(this.I2, var1.I2, var2, 3694031373632553506L, var4),
         a<"ß">(this.cz, var1.cz, var2, 3693523436893928138L, var4),
         a<"ß">(this.Iy, var1.Iy, var2, 3694031373632553506L, var4),
         a<"ß">(this.I9, var1.I9, var2, 3694031373632553506L, var4)
      );
   }

   static {
      long var0 = a ^ 135750161853029L;
      a();
      G = new Cut(
         a<"i">(3769730676994808482L, var0), a<"i">(3769627265805263377L, var0), a<"i">(3769570804129322242L, var0), a<"i">(3769730676994808482L, var0)
      );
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
         case 0 -> 30;
         case 1 -> 16;
         case 2 -> 55;
         case 3 -> 37;
         case 4 -> 38;
         case 5 -> 4;
         case 6 -> 1;
         case 7 -> 62;
         case 8 -> 18;
         case 9 -> 44;
         case 10 -> 35;
         case 11 -> 50;
         case 12 -> 48;
         case 13 -> 7;
         case 14 -> 39;
         case 15 -> 56;
         case 16 -> 49;
         case 17 -> 19;
         case 18 -> 46;
         case 19 -> 41;
         case 20 -> 63;
         case 21 -> 52;
         case 22 -> 20;
         case 23 -> 3;
         case 24 -> 45;
         case 25 -> 25;
         case 26 -> 28;
         case 27 -> 2;
         case 28 -> 12;
         case 29 -> 22;
         case 30 -> 53;
         case 31 -> 36;
         case 32 -> 27;
         case 33 -> 33;
         case 34 -> 23;
         case 35 -> 11;
         case 36 -> 26;
         case 37 -> 32;
         case 38 -> 61;
         case 39 -> 9;
         case 40 -> 57;
         case 41 -> 10;
         case 42 -> 59;
         case 43 -> 29;
         case 44 -> 15;
         case 45 -> 54;
         case 46 -> 14;
         case 47 -> 42;
         case 48 -> 21;
         case 49 -> 31;
         case 50 -> 24;
         case 51 -> 13;
         case 52 -> 5;
         case 53 -> 6;
         case 54 -> 43;
         case 55 -> 40;
         case 56 -> 0;
         case 57 -> 58;
         case 58 -> 8;
         case 59 -> 47;
         case 60 -> 60;
         case 61 -> 51;
         case 62 -> 17;
         default -> 34;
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
      b[0] = "/}n\u000b";
      b[1] = "z<Oy";
      b[2] = "v\f3?E";
      b[3] = "E\u000f\u0015PY";
      b[4] = "<N";
      b[5] = int.class;
      c[5] = "java/lang/Integer";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = double.class;
      c[7] = "java/lang/Double";
      b[8] = "\u00129";
      b[9] = "\u0011\u001e";
      b[10] = "\"_";
      b[11] = "\u0011G3xz\u0013\u001aH\"7\u001b\u001d\u0011C&m";
      b[12] = "oHnoe\u001b2Ml<]j8v<=$Y'\bx?8[V";
      b[13] = "C2\ng*pP)\u0001\u000e=&/i\nw#lQ-\bk!\u001d";
      b[14] = "1FO%$(lVU~Z\u000f\u000b\u0018\u0006<gmz\u0019\u0000#%R7\u001fR'b#wB\u0001<Zn4_Ywdbl\u0017NF";
      b[15] = "S\u0004U8=!\u000e\u0014OcC\niZ\u001c!~d\u0018[\u001a><[U]H:{*\u0015\u0000\u001b!CgV\u001dCj}k\u000eUT[";
      b[16] = "\u000e\\\u0018#3\u0006U\u0007\t~L,7\u0005E.pF\rX@,#~\u000e\u0002\u0014}tDS\u0007\u0016.L";
      b[17] = "<\u0014\u0010ek#gO\u00018\u0014\u001e\u0005M\u0013dv$}\u0016Hu+";
      b[18] = "6\u001a\u0007,8}k\u001f\u0005\u007f\u0000\fQ$U~y?~Z\u0011|e=\u000f";
      b[19] = "0T(ZLG#O#3[E\\\u000f(JE[\"K*VG*";
      b[20] = "\u001fK9lc\\B[#7\u001dX%\u0015pu \u0019T\u0014vjb&\u0019\u0012$n%WYOwu\u001d\u001a\u001aR/>#\u0016B\u001a8\u000f";
      b[21] = "\u0011i\u0013P\u001f9J2\u0002\r`#(0N]\\y\u0012mK_\u000fA\u00117\u001f\u000eX{L2\u001d]`";
      b[22] = ":\"\r\u001f%-ay\u001cBZ9\u0003{P\u0012fm9&U\u00105U:|\u0001Abogy\u0003\u0012Z";
      b[23] = "\u0012^t:j,\u0001E\u007fS}\u0007~\u0005t*c0\u0000Av6aA";
      b[24] = "\u0014T#F\u00189\u0007O(/\u0007T\u0014T#F\u00189\u0007O(/T:\u0001J<Q\u00108\u001dHMC\u000f:\u0011C P\u00141x";
      b[25] = "\u001aY.x[\nA\u0002?%$\u0015#\u0006u`\u0019MR\u0007s\u007f[r\u001f\u0001!{\u001c\u0003_\\r`$N\u001cA*+\u001aBD\t=\u001a";
      b[26] = "PkiBL>Cpb+[o<0iRE\"BtkNGS";
      b[27] = "mJc5O!0OafwP\u001at1g\u000ec%\nue\u0012aT";
      b[28] = "li\u00042]1\u007fr\u000f[J$\u00002\u0004\"T-~v\u0006>V\\";
      b[29] = "\u00169q\u0012PBK)kI.x,a>\u001e\u0012\u0000\u0016<;\u001cA8\u00169q\u0012PBK)kI.";
      b[30] = "==x\u0013\u0017\u0001`-bHi9\u0007ei\u0013\u000b\u0004\u007f>2\u0002V{";
      b[31] = "p`\u000b\u0003pv-e\tPH\u0017IgZPtts:_R'Lt0\u001dG9202\u0001EHuw1X\u0007r(r3\u000b?";
      b[32] = "\u0014N63\u007fF\u0007U=ZD+\u0014N63\u007fF\u0007U=";
      b[33] = "k\n9V)\u00036\u000f;\u0005\u0011iR\rh\u0005-\u0001hPm\u0007~";
      b[34] = "\u001b^\u0001Z\u0003bF[\u0003\t;*\"YP\t\u0007`\u0018\u0004U\u000bT";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Cut.class.getClassLoader());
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
            var12 = b(779366318356894L, 0L);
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
            var23 = b(779366318356894L, 0L);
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
            var23 = b(779366318356894L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'l' && var8 != 'T' && var8 != 'i' && var8 != 'b') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 241) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'i') {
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
         throw new RuntimeException("a/Cut" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
