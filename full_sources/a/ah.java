package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import org.jspecify.annotations.Nullable;

public record ah(mz M3, mz MA) {
   private static final long a = odd.ck(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[40];
   private static final String[] c = new String[40];

   public ah(mz M3, mz MA) {
      long var3 = a ^ 25122462714372L;
      super();
      mz var5 = new mz(
         Math.min(a<"D">(M3, 7866503479444194962L, var3), a<"D">(MA, 7866503479444194962L, var3)),
         Math.min(a<"D">(M3, 7866171012862506156L, var3), a<"D">(MA, 7866171012862506156L, var3)),
         Math.min(a<"D">(M3, 7864432031246392365L, var3), a<"D">(MA, 7864432031246392365L, var3))
      );
      MA = new mz(
         Math.max(a<"D">(M3, 7866503479444194962L, var3), a<"D">(MA, 7866503479444194962L, var3)),
         Math.max(a<"D">(M3, 7866171012862506156L, var3), a<"D">(MA, 7866171012862506156L, var3)),
         Math.max(a<"D">(M3, 7864432031246392365L, var3), a<"D">(MA, 7864432031246392365L, var3))
      );
      M3 = var5;
      this.M3 = M3;
      this.MA = MA;
   }

   public mz MC() {
      long var1 = a ^ 101389490635504L;
      return a<"ò">(this.M3, this.MA, 0.5, -1886021631389053944L, var1);
   }

   public mz ML() {
      long var1 = a ^ 107174389348900L;
      return a<"ò">(this.MA, this.M3, -2520853339464601290L, var1);
   }

   public double c() {
      long var1 = a ^ 92541011793847L;
      mz var3 = a<"ò">(this, -5721626576018423865L, var1);
      return a<"D">(var3, -5721772958252229855L, var1) * a<"D">(var3, -5721539450149721825L, var1)
         + a<"D">(var3, -5721539450149721825L, var1) * a<"D">(var3, -5722014981236407906L, var1)
         + a<"D">(var3, -5721772958252229855L, var1) * a<"D">(var3, -5722014981236407906L, var1);
   }

   public ah g() {
      long var1 = a ^ 92342317823864L;
      mz var3 = a<"ò">(a<"ò">(this, 1177609010779725576L, var1), 0.15, 1177532907536936055L, var1);
      return new ah(a<"ò">(this.M3, var3, 1177997303557711780L, var1), a<"ò">(this.MA, var3, 1177712996675239018L, var1));
   }

   public ah h(double var1) {
      long var3 = a ^ 137302030248277L;
      return new ah(
         new mz(
            a<"D">(this.M3, 5654837802046547395L, var3),
            Math.max(a<"D">(this.M3, 5655160921705601021L, var3), var1),
            a<"D">(this.M3, 5653558474667147132L, var3)
         ),
         new mz(
            a<"D">(this.MA, 5654837802046547395L, var3),
            Math.max(a<"D">(this.MA, 5655160921705601021L, var3), var1),
            a<"D">(this.MA, 5653558474667147132L, var3)
         )
      );
   }

   public ah t(mz var1) {
      long var2 = a ^ 33721505044093L;
      return new ah(a<"ò">(this.M3, var1, 8168503987372656289L, var2), a<"ò">(this.MA, var1, 8168503987372656289L, var2));
   }

   public ah D(W5 var1) {
      long var2 = a ^ 22685075057678L;
      return new ah(a<"m">(this.M3, var1, 805140113264843818L, var2), a<"m">(this.MA, var1, 805140113264843818L, var2));
   }

   public mz U(na var1) {
      long var2 = a ^ 25741376456773L;
      PF var4 = a<"ò">(this, -5808072730759378484L, var2);
      List var5 = a<"ò">(this, -5806332008499547945L, var2);
      mz var6 = a<"ò">(var4, var1, -5806386154020731274L, var2);
      if (var6 != null) {
         boolean var7 = true;
         Iterator var8 = var5.iterator();

         while (true) {
            if (var8.hasNext()) {
               CZ var9 = (CZ)var8.next();
               mz var10 = a<"ò">(var9, 0.5, -5806640736636523740L, var2);
               if (a<"ò">(
                     a<"ò">(var10, var6, -5808140287454444713L, var2),
                     a<"ò">(var10, a<"ò">(this, -5806484058911389458L, var2), -5808140287454444713L, var2),
                     -5807949454838806204L,
                     var2
                  )
                  > 0.0) {
                  continue;
               }

               var7 = false;
            }

            if (var5.isEmpty() || var7) {
               return var6;
            }
            break;
         }
      }

      mz var15 = null;
      double var16 = Double.POSITIVE_INFINITY;

      for (CZ var11 : var5) {
         Md var12 = a<"m">(var11, var1, -5808470419051707668L, var2);
         if (var12 != null) {
            double var13 = a<"ò">(a<"ò">(var12, -5807995510620395118L, var2), a<"ò">(var12, -5808360319522508767L, var2), -5807751523635188282L, var2);
            if (var13 < var16) {
               var16 = var13;
               var15 = a<"ò">(var12, -5807995510620395118L, var2);
            }
         }
      }

      return var15 != null ? var15 : (var6 != null ? var6 : a<"ò">(this, -5806484058911389458L, var2));
   }

   public @Nullable CZ x(na var1) {
      long var2 = a ^ 103688789123679L;
      ArrayList var4 = new ArrayList(4);

      for (CZ var6 : a<"ò">(this, 5003933397497649869L, var2)) {
         Md var7 = a<"m">(var6, var1, 5007549551643977974L, var2);
         if (var7 != null) {
            var4.add(
               new Gj(
                  a<"ò">(a<"ò">(var7, 5007884031409292168L, var2), a<"ò">(var7, 5007657765402450491L, var2), 5007142856361854940L, var2),
                  a<"ò">(var7, 5007884031409292168L, var2)
               )
            );
         }
      }

      var4.sort(Comparator.comparingDouble(Gj::Eu));
      return var4.size() >= 2
            && !a<"m">(
               a<"ò">(
                  a<"ò">(a<"ò">((Gj)var4.get(1), 5007342890353200518L, var2), a<"ò">((Gj)var4.get(0), 5007342890353200518L, var2), 5007754343190653261L, var2),
                  5007611319246214659L,
                  var2
               ),
               0.0,
               5006881655745993350L,
               var2
            )
         ? new CZ(a<"ò">((Gj)var4.get(0), 5007342890353200518L, var2), a<"ò">((Gj)var4.get(1), 5007342890353200518L, var2))
         : null;
   }

   public PF d() {
      long var1 = a ^ 94444413509624L;
      mz[] var3 = a<"ò">(this, -515024482535844149L, var1);
      return a<"m">(this.M3, var3[0], var3[1], -514845416840961097L, var1);
   }

   private List<CZ> A() {
      long var1 = a ^ 136062553540560L;
      mz[] var3 = a<"ò">(this, -2237605478302593309L, var1);
      ArrayList var4 = new ArrayList(4);
      if (!a<"m">(a<"ò">(var3[0], -2237798612119587956L, var1), 0.0, -2237407597345734903L, var1)) {
         var4.add(new CZ(this.M3, a<"ò">(this.M3, var3[0], -2237939309979494644L, var1)));
         var4.add(new CZ(this.MA, a<"ò">(this.MA, var3[0], -2238223075896800062L, var1)));
      }

      if (!a<"m">(a<"ò">(var3[1], -2237798612119587956L, var1), 0.0, -2237407597345734903L, var1)) {
         var4.add(new CZ(this.M3, a<"ò">(this.M3, var3[1], -2237939309979494644L, var1)));
         var4.add(new CZ(this.MA, a<"ò">(this.MA, var3[1], -2238223075896800062L, var1)));
      }

      return var4;
   }

   private mz[] H() {
      long var1 = a ^ 68849649294133L;
      mz var3 = a<"ò">(this, -4892360251598326971L, var1);
      if (a<"m">(a<"D">(var3, -4892519449880324189L, var1), 0.0, -4893613421746314260L, var1)) {
         return new mz[]{new mz(0.0, a<"D">(var3, -4892201555049044579L, var1), 0.0), new mz(0.0, 0.0, a<"D">(var3, -4893940528360338148L, var1))};
      } else if (a<"m">(a<"D">(var3, -4892201555049044579L, var1), 0.0, -4893613421746314260L, var1)) {
         return new mz[]{new mz(a<"D">(var3, -4892519449880324189L, var1), 0.0, 0.0), new mz(0.0, 0.0, a<"D">(var3, -4893940528360338148L, var1))};
      } else if (a<"m">(a<"D">(var3, -4893940528360338148L, var1), 0.0, -4893613421746314260L, var1)) {
         return new mz[]{new mz(0.0, a<"D">(var3, -4892201555049044579L, var1), 0.0), new mz(a<"D">(var3, -4892519449880324189L, var1), 0.0, 0.0)};
      } else {
         throw new IllegalStateException((String)null);
      }
   }

   public mz[] l() {
      long var1 = a ^ 98300250267574L;
      return new mz[]{
         new mz(a<"D">(this.M3, -5145045354887146720L, var1), a<"D">(this.M3, -5145345660485361378L, var1), a<"D">(this.M3, -5145823279194453601L, var1)),
         new mz(a<"D">(this.M3, -5145045354887146720L, var1), a<"D">(this.M3, -5145345660485361378L, var1), a<"D">(this.MA, -5145823279194453601L, var1)),
         new mz(a<"D">(this.M3, -5145045354887146720L, var1), a<"D">(this.MA, -5145345660485361378L, var1), a<"D">(this.M3, -5145823279194453601L, var1)),
         new mz(a<"D">(this.M3, -5145045354887146720L, var1), a<"D">(this.MA, -5145345660485361378L, var1), a<"D">(this.MA, -5145823279194453601L, var1)),
         new mz(a<"D">(this.MA, -5145045354887146720L, var1), a<"D">(this.M3, -5145345660485361378L, var1), a<"D">(this.M3, -5145823279194453601L, var1)),
         new mz(a<"D">(this.MA, -5145045354887146720L, var1), a<"D">(this.M3, -5145345660485361378L, var1), a<"D">(this.MA, -5145823279194453601L, var1)),
         new mz(a<"D">(this.MA, -5145045354887146720L, var1), a<"D">(this.MA, -5145345660485361378L, var1), a<"D">(this.M3, -5145823279194453601L, var1)),
         new mz(a<"D">(this.MA, -5145045354887146720L, var1), a<"D">(this.MA, -5145345660485361378L, var1), a<"D">(this.MA, -5145823279194453601L, var1))
      };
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
         case 0 -> 60;
         case 1 -> 62;
         case 2 -> 57;
         case 3 -> 7;
         case 4 -> 32;
         case 5 -> 28;
         case 6 -> 17;
         case 7 -> 1;
         case 8 -> 11;
         case 9 -> 38;
         case 10 -> 14;
         case 11 -> 46;
         case 12 -> 54;
         case 13 -> 29;
         case 14 -> 41;
         case 15 -> 63;
         case 16 -> 21;
         case 17 -> 33;
         case 18 -> 19;
         case 19 -> 31;
         case 20 -> 34;
         case 21 -> 53;
         case 22 -> 40;
         case 23 -> 37;
         case 24 -> 3;
         case 25 -> 10;
         case 26 -> 12;
         case 27 -> 36;
         case 28 -> 0;
         case 29 -> 49;
         case 30 -> 5;
         case 31 -> 27;
         case 32 -> 13;
         case 33 -> 2;
         case 34 -> 56;
         case 35 -> 6;
         case 36 -> 22;
         case 37 -> 15;
         case 38 -> 26;
         case 39 -> 4;
         case 40 -> 23;
         case 41 -> 61;
         case 42 -> 39;
         case 43 -> 45;
         case 44 -> 47;
         case 45 -> 52;
         case 46 -> 24;
         case 47 -> 50;
         case 48 -> 25;
         case 49 -> 51;
         case 50 -> 58;
         case 51 -> 55;
         case 52 -> 9;
         case 53 -> 35;
         case 54 -> 20;
         case 55 -> 42;
         case 56 -> 59;
         case 57 -> 44;
         case 58 -> 8;
         case 59 -> 16;
         case 60 -> 30;
         case 61 -> 43;
         case 62 -> 48;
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
      b[0] = "\u001c~x\u0002";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = "#v#'";
      b[3] = "`\u0007|";
      b[4] = "\u001fv\u0000N";
      b[5] = "]FY\u0016\u0011.=";
      b[6] = "2\u001e7d";
      b[7] = boolean.class;
      c[7] = "java/lang/Boolean";
      b[8] = "S\u007f\u00015";
      b[9] = "X]\u00051";
      b[10] = ".cad";
      b[11] = "=\u001de\f";
      b[12] = "Zpat";
      b[13] = "\\]x @XBUbo\"DEH";
      b[14] = "}\u000f\tP";
      b[15] = "k\u0018a3FV`\u0017p|'Xk\u001ct&";
      b[16] = "c\u0012\u001ft%\u0016d\u0006X`H1ZS\\t2\u0000:\u000e\u001b*,q";
      b[17] = "Zm\r\u0006A\b\\v\u000eP!\b``\bA\u0019D\u0000e\u001b]!N\\;\u0012^D\u0014Yp\u0013=J\u0016\u001c3Z]O\u0005\u0000\u000b";
      b[18] = ".yYLs](sE\u001e\u000fj\u0013wZ\t7\u0003srI\u0015\u000fYp`\u0001Do\\c|9\u001elN+-Y\u001b\u007fR\u0013!\\\u00156N|'V\td2";
      b[19] = "V\u0003S0V;\u0016\u0013\u0002ki%\u0005|\u0002l\u0015\u007fV\u001c\u0007\u007f\tG";
      b[20] = "UDUu\u0015oPWIMf\u000fUDUu\u0015oPWIMYmLNVpJq\u0003'";
      b[21] = "s\u0002\u000esyb#\u0003\u0019}\u001f\u001cO\u0012\ndv r\u0001\u0016+\u001f\"-\u001d\u0001i\"11Rh+te1\u0017\tpv\"+o";
      b[22] = "O1x3a\u0010J\"d\u000b\tpO1x3a\u0010J\"d\u000b-\u0012V;{6>\u000e\u0019R";
      b[23] = "5u6h\u0010\\0f*PF<5u6h\u0010\\0f*P\\^,\u007f5mOBc\u0016!3]\u0004ov$ A<";
      b[24] = "\u00029B\u001b\u001d9\u0007*^#pY\u00148LJSd\u0007$\u0003";
      b[25] = "l_j\u000fzwiLv7!\u0017l_j\u000fzwiLv7 t{\u0004'W%gg<";
      b[26] = "t=bd%Ms)%pHFM}}bqV\"{w~#*";
      b[27] = "U*tR.\u0003\u00049d[^h A}[\"\nZ!xH>2";
      b[28] = "j]\u001eCe`)\\N\u0002\u00146U\u000eO_,10F\u001cZ\u007fXeU\u0005C/($@\u0001Q\u0014f>\\\u0015C%7-L\u001c3";
      b[29] = "\u001a\u0015\u00106w1\u001f\u0006\f\u000e;Q\u001a\u0015\u00106w1\u001f\u0006\f\u000e-2\rN]n(!\u0011v";
      b[30] = "?p9Q\\\u0011nc)X,zs\u001b0XP\u00180{5KL ";
      b[31] = "\u000b2W\rJ/\u000e!K52O\u001d3Y\\\u0004r\u000e/\u00165";
      b[32] = "r\u001a\u0006\u007fD0u\u000eAk)\u0012\u0000g\u0017zUoz\u0007\u0012iIW";
      b[33] = "T\\\u001f\tG1QO\u00031)QB]\u0011X\tlQA^";
      b[34] = ";*f\u0011$t= zCXj\u0006\u007fmR( v>xV:\u001bm,z\u0010i{h?f(";
      b[35] = "$/hVy~#;/B\u0014P\u001dc(O+|\u007fj(R.\u0019";
      b[36] = "\r]?.\u0000\u0002\bN#\u0016nb\u001b\\1\u007fN_\b@~\u0016Z\u0001\u001a\u0006rv_\u0012\u0006>";
      b[37] = "h\u000e+SkCm\u001d7k>#~\u000f%\u0002%\u001em\u0013j";
      b[38] = "WY\u0017V7x\u001f\n\u0012\u0005^Og\u0014\u0019\u001c7bZ\u0007\u0005S^v\u0004\u0015C_>s\u0017\t{";
      b[39] = "z/BB\u0017E};\u0005Vzg\u0007RSG\u0006\u001ar2VT\u001a\"";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, ah.class.getClassLoader());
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
            var12 = b(1070662496178161L, 0L);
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
            var23 = b(1070662496178161L, 0L);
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
            var23 = b(1070662496178161L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'D' && var8 != 'j' && var8 != 'd' && var8 != 206) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'm') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'D') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("a/ah" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
