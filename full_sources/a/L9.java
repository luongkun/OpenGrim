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

public class L9<T> extends L5 {
   private final ws<T> O;
   private final double[] M;
   private final double[] i;
   private static final long a = odd.xN(MethodHandles.lookup().lookupClass());
   private static final Object[] e = new Object[26];
   private static final String[] f = new String[26];

   private L9(sy var1, long var2, ws var4) {
      var2 = a ^ var2;
      super(var1);
      this.O = var4;
      this.M = new double[b<"Î">(var1, 2500093182570991749L, var2)];
      this.i = new double[b<"Î">(var1, 2500093182570991749L, var2)];
   }

   public static <T> L9<T> F(A1 var0, ws<T> var1, T var2, vZ var3) {
      long var4 = a ^ 102893764191074L;
      long var6 = var4 ^ 108417763082708L;
      Objects.requireNonNull(var1, null);
      Objects.requireNonNull(var2, (String)null);
      SV var8 = b<"Ù">(var1, -6303528899726341466L, var4);
      double[] var9 = new double[b<"Î">(var8, -6303339002821543701L, var4)];
      b<"Î">(var1, var2, var9, -6303237506757394076L, var4);
      return new L9<>(new sy(var0, var3, var8, var9), var6, var1);
   }

   public void s(T var1) {
      long var2 = a ^ 3732740633822L;
      Objects.requireNonNull(var1, (String)null);
      int var4 = 0;

      try {
         while (var4 < this.i.length) {
            this.i[var4] = b<"Î">(b<"g">(this, -55238669476876710L, var2), var4, -55014481400593004L, var2);
            var4++;
         }
      } catch (Pl var5) {
         throw b<"Ù">(var5, -55932193107408615L, var2);
      }

      b<"Î">(this.O, this.i, var1, -55278509240755277L, var2);
   }

   public void y(T var1, t var2) {
      long var3 = a ^ 96108787004959L;
      b<"Î">(this.O, Objects.requireNonNull(var1, (String)null), this.M, -145403678489652199L, var3);
      b<"Î">(b<"g">(this, -145640532603753317L, var3), this.M, var2, -145288070346626922L, var3);
   }

   public void D(T var1) {
      long var2 = a ^ 125010324457353L;
      b<"Î">(this.O, Objects.requireNonNull(var1, (String)null), this.M, -8327917926582147697L, var2);
      b<"Î">(b<"g">(this, -8328085424784188147L, var2), this.M, -8328176143893463862L, var2);
   }

   public void y(N0 var1) {
      long var2 = a ^ 4415900975335L;
      b<"Î">(b<"g">(this, -8429955821027239325L, var2), var1, -8429674249689637360L, var2);
   }

   static {
      b();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 0;
         case 1 -> 20;
         case 2 -> 60;
         case 3 -> 31;
         case 4 -> 37;
         case 5 -> 23;
         case 6 -> 15;
         case 7 -> 13;
         case 8 -> 44;
         case 9 -> 43;
         case 10 -> 8;
         case 11 -> 19;
         case 12 -> 28;
         case 13 -> 56;
         case 14 -> 51;
         case 15 -> 14;
         case 16 -> 57;
         case 17 -> 12;
         case 18 -> 22;
         case 19 -> 11;
         case 20 -> 27;
         case 21 -> 50;
         case 22 -> 39;
         case 23 -> 33;
         case 24 -> 30;
         case 25 -> 34;
         case 26 -> 62;
         case 27 -> 7;
         case 28 -> 10;
         case 29 -> 5;
         case 30 -> 9;
         case 31 -> 55;
         case 32 -> 32;
         case 33 -> 4;
         case 34 -> 25;
         case 35 -> 2;
         case 36 -> 35;
         case 37 -> 26;
         case 38 -> 52;
         case 39 -> 29;
         case 40 -> 58;
         case 41 -> 63;
         case 42 -> 3;
         case 43 -> 17;
         case 44 -> 53;
         case 45 -> 54;
         case 46 -> 42;
         case 47 -> 18;
         case 48 -> 16;
         case 49 -> 21;
         case 50 -> 59;
         case 51 -> 6;
         case 52 -> 46;
         case 53 -> 41;
         case 54 -> 48;
         case 55 -> 49;
         case 56 -> 36;
         case 57 -> 40;
         case 58 -> 38;
         case 59 -> 45;
         case 60 -> 61;
         case 61 -> 47;
         case 62 -> 24;
         default -> 1;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "q)=\u0012";
      e[1] = "D\u0018i[";
      e[2] = int.class;
      f[2] = "java/lang/Integer";
      e[3] = "K.SU'4@!B\u001aF:K*F@";
      e[4] = "\r\u000b";
      e[5] = void.class;
      f[5] = "java/lang/Void";
      e[6] = "I\u0019\u00120";
      e[7] = "\u00036";
      e[8] = "t\u001ds\u0002";
      e[9] = " $";
      e[10] = "2\u0018<";
      e[11] = "U\u0012`W";
      e[12] = double.class;
      f[12] = "java/lang/Double";
      e[13] = "\"ap ";
      e[14] = "(k";
      e[15] = "@\u0011,[zI\u0004DfD@)|\u0014oH.\u0011\r\u0016lV~vLP'Q)O\u001e\u001e7\u000e@";
      e[16] = "\u0011wJ\u0017\n0U\"\u0000\b0@-r\t\u0004^h\\p\n\u001a\u000e\u000f";
      e[17] = ">Rn}d z\u0007$b^e\u0002\u0004~\u007f5/aQdc7\u001f>Pq|`y>\bo|^";
      e[18] = "^\u001d\b~\u001eO\u001bK\u0013n`ncGQ{\u000f\u0019\\\u0003\u00041\u0010";
      e[19] = "FS\u0014\u0016+9P\u0001\ro/\u0003]\t\u0012\u0004p`\b\u0013\u000e\u0006@9[^\u001d\u0016/oE\t\u0010o|>Q\rA\t|fO\r\u007f";
      e[20] = ">l\u001bUQZp!\u00155\u001184d\u001b[\u0007I6g\u0005\u000b`";
      e[21] = "scT\u0004Ore1M}bH;<\u0002\u001f]'m\"U\u0012$!k>TMGtq\"V}\u0018ud=\u0001\u001b\u0018-z=?";
      e[22] = "]=\u0000(Bk\u0019hJ7x\u000ba2C%\u0018l\u0004:D5HT]?\u001f)F2]g\u0001)x";
      e[23] = "C?[@4s\u0007j\u0011_\u000e%\u007fiKBe|\u001c<Q^gL@`]Jvs\r|XC\u000epBeO\u0011hp\u001a{O/";
      e[24] = "1,+<\u0012ztz0,l\u007f\f{/3R,=p?&\u0000\u0016=(=}V'68(/l";
      e[25] = "\u0001iyt\u001fmO$w\u0014P\u000fChnmE5U:w\u0014\u001e>M84vPsCX";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, L9.class.getClassLoader());
            e[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(248692451186428L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(248692451186428L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(248692451186428L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'g' && var8 != 'K' && var8 != 255 && var8 != 227) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 217) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/L9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
