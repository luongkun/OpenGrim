package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Supplier;

public abstract class g3<B extends g3<B>> extends gR {
   private final oZ e;
   private static final long b = odd.HP(MethodHandles.lookup().lookupClass());
   private static final Object[] d = new Object[23];
   private static final String[] g = new String[23];

   protected g3(oZ var1) {
      this.e = Objects.requireNonNull(var1, null);
   }

   protected g3() {
      long var1 = b ^ 44756039047513L;
      this(b<"o">(2165247375334963959L, var1));
   }

   protected final oZ o() {
      return this.e;
   }

   protected final oI Y(xu var1) {
      long var2 = b ^ 94410405166017L;
      return b<"æ">(this.e, var1, -4858213639041868931L, var2);
   }

   protected abstract B G(oZ var1);

   public final B r(r1 var1) {
      long var2 = b ^ 34259564480909L;
      return (B)b<"æ">(this, b<"æ">(this.e, Objects.requireNonNull(var1, null), -3542038422141240368L, var2), -3540147023331027327L, var2);
   }

   public final B n(Supplier<VM> var1) {
      long var2 = b ^ 70431348027572L;
      Objects.requireNonNull(var1, null);
      return (B)b<"æ">(this, (r1)var1x -> (VM)var1.get(), -585429412021115560L, var2);
   }

   public final B H(m8 var1) {
      long var2 = b ^ 127145395273406L;
      return (B)b<"æ">(this, b<"æ">(this.e, Objects.requireNonNull(var1, null), -5049142737397665035L, var2), -5049182235873779278L, var2);
   }

   public final B R(Supplier<LG> var1) {
      long var2 = b ^ 17626914803812L;
      Objects.requireNonNull(var1, null);
      return (B)b<"æ">(this, (m8)var1x -> (LG)var1.get(), -2938835057016864035L, var2);
   }

   public final B O(CJ var1) {
      long var2 = b ^ 60655080592899L;
      return (B)b<"æ">(this, b<"æ">(this.e, Objects.requireNonNull(var1, null), 5861169244637610995L, var2), 5859454742296594703L, var2);
   }

   public final B O(Supplier<List<? extends KT>> var1) {
      long var2 = b ^ 55353818846812L;
      Objects.requireNonNull(var1, null);
      return (B)b<"æ">(this, (CJ)var1x -> (List<? extends KT>)var1.get(), -7994038252034819853L, var2);
   }

   public final void B(p3 var1, CN7 var2) {
      long var3 = b ^ 15972831502185L;
      long var5 = var3 ^ 97861724937079L;
      b<"æ">(this, var1, b<"æ">(this, new Object[]{var1, Objects.requireNonNull(var2, null), var5}, -7476641568253573482L, var3), -7476604609371941136L, var3);
   }

   static {
      a();
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 16;
         case 1 -> 7;
         case 2 -> 43;
         case 3 -> 37;
         case 4 -> 21;
         case 5 -> 25;
         case 6 -> 49;
         case 7 -> 1;
         case 8 -> 23;
         case 9 -> 18;
         case 10 -> 61;
         case 11 -> 13;
         case 12 -> 31;
         case 13 -> 6;
         case 14 -> 22;
         case 15 -> 26;
         case 16 -> 24;
         case 17 -> 56;
         case 18 -> 47;
         case 19 -> 28;
         case 20 -> 11;
         case 21 -> 38;
         case 22 -> 41;
         case 23 -> 12;
         case 24 -> 51;
         case 25 -> 5;
         case 26 -> 44;
         case 27 -> 35;
         case 28 -> 9;
         case 29 -> 40;
         case 30 -> 45;
         case 31 -> 39;
         case 32 -> 2;
         case 33 -> 46;
         case 34 -> 57;
         case 35 -> 32;
         case 36 -> 0;
         case 37 -> 58;
         case 38 -> 36;
         case 39 -> 53;
         case 40 -> 48;
         case 41 -> 54;
         case 42 -> 3;
         case 43 -> 34;
         case 44 -> 52;
         case 45 -> 59;
         case 46 -> 19;
         case 47 -> 42;
         case 48 -> 8;
         case 49 -> 15;
         case 50 -> 17;
         case 51 -> 29;
         case 52 -> 27;
         case 53 -> 10;
         case 54 -> 14;
         case 55 -> 30;
         case 56 -> 50;
         case 57 -> 4;
         case 58 -> 62;
         case 59 -> 60;
         case 60 -> 20;
         case 61 -> 55;
         case 62 -> 63;
         default -> 33;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "1|\"\u007f";
      d[1] = "Joc1";
      d[2] = "4\u0004\u0001\u001e";
      d[3] = "\u0012{Gf";
      d[4] = " \u000f-7";
      d[5] = "S\t]'(u&)V(9:G']#=`3";
      d[6] = "7)m\u000f";
      d[7] = "%cY\u0019";
      d[8] = void.class;
      g[8] = "java/lang/Void";
      d[9] = "w;Wp";
      d[10] = "Ox\u000b-";
      d[11] = "2\u0017l1[$9\u0018}~:*2\u0013y$";
      d[12] = "\"WN\u000f/:;S^kQ_kR\u0000\u0016*%.V[R\u0011-:BUUt4>R1";
      d[13] = "\u0010\u0018@m\u001b4\t\u001cP\tbQ[\u0016AiL!\u0013\u0013D4%#\b\r[7@:\f\u001d?";
      d[14] = "[_4[aoQ\u0003dkl\u0000\u000e\u0000k\u00160zK\u00040R\u000bn\u0005\u0001j\u0001ddYQZ";
      d[15] = "Uw]K$SLsM/U6I-L\u001fpYCq\u001c/h\\Xy\u001cJqXH\u001d";
      d[16] = "3T8\fqi9\bh<P\u0006d\u0000(\\rv,\u0005-\u0001\u001bhm\nfVtb1ZV";
      d[17] = "x\u0017rWHxa\u0013b3\f\u001d0\u0005<V\fqj\u001aw\u000evo`\u0002i\r\u0013vd\u0012\r";
      d[18] = "\\*\u001a\u001c?\u0016E.\nxjs\u00151\b\u0016>\u0013\u0010!\u0001\n\u0001OK+YG>\u0002M!\u0002x";
      d[19] = ")VIt4C0RY\u0010r&fQ[.{Y9X[i\n\u001a>W\n/5W8]Q\u00107BbZ\u0006uu_j\u00006";
      d[20] = "\u0002NJT:\u001c\b\u0012\u001ad)sV\u0006\u0015\u0001*\u001f\f\u0019^YP\u001d\\\u0010\u0014\u000e?\u0017\u0000@$";
      d[21] = "*`\u0005-~^ <U\u001dt1z/\u000e\u007f{P?jWr\u0014\u000ex`\f'fXu=\u0017\u001d";
      d[22] = "\"LBPl$(\u0010\u0012`{K\"LBPl$(\u0010\u0012";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, g3.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(823135494674564L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(823135494674564L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(823135494674564L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != '$' && var8 != 'p' && var8 != 'o' && var8 != 'N') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == '$') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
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
         throw new RuntimeException("a/g3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
