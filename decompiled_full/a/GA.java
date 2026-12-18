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
import java.util.List;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

public record GA(List<D2> TF, No IG) implements FO {
   private static final long a = odd.IQ(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[26];
   private static final String[] f = new String[26];

   public GA(List<D2> TF, No IG) {
      long var3 = a ^ 26965629735041L;
      super();
      TF = b<"Å">(null, TF, -4749064131359097294L, var3);
      if (TF.isEmpty()) {
         throw new IllegalArgumentException((String)null);
      }

      Objects.requireNonNull(IG, null);
      this.TF = TF;
      this.IG = IG;
   }

   @Override
   public ls l() {
      long var1 = a ^ 20346122256642L;
      ArrayList var3 = new ArrayList();

      for (D2 var5 : this.TF) {
         var3.add(b<"Ç">(var5, 8040198304578814346L, var1));
         pL var6 = b<"Ç">(var5, 8040198304578814346L, var1);

         for (Qm var8 : b<"Ç">(var5, 8039938705645364137L, var1)) {
            var3.add(b<"Ç">(var8, 8039753054593946029L, var1));
            switch (var8) {
               case sJ var11:
                  var3.add(b<"Ç">(var11, 8039858427478529501L, var1));
                  break;
               case cA var12:
                  var3.add(b<"Ç">(var12, 8039833471980112096L, var1));
                  var3.add(b<"Ç">(var12, 8039579264279084924L, var1));
                  break;
               case CJR var13:
                  double var14 = Math.max(
                     Math.abs(b<"Ç">(b<"Ç">(var13, 8040123554756654238L, var1), 8039694376352064434L, var1)),
                     Math.abs(b<"Ç">(b<"Ç">(var13, 8040123554756654238L, var1), 8039271180133839428L, var1))
                  );
                  pL var16 = new pL(var14, var14);
                  var3.add(b<"Ç">(var6, var16, 8039538025698582768L, var1));
                  var3.add(b<"Ç">(var6, var16, 8039994540898409231L, var1));
                  var3.add(b<"Ç">(b<"Ç">(var8, 8039753054593946029L, var1), var16, 8039538025698582768L, var1));
                  var3.add(b<"Ç">(b<"Ç">(var8, 8039753054593946029L, var1), var16, 8039994540898409231L, var1));
                  break;
               default:
            }

            var6 = b<"Ç">(var8, 8039753054593946029L, var1);
         }
      }

      return b<"Å">(var3, 8039292780684786271L, var1);
   }

   private static ls B(List<pL> var0) {
      long var1 = a ^ 14755464644801L;
      double var3 = Double.POSITIVE_INFINITY;
      double var5 = Double.POSITIVE_INFINITY;
      double var7 = Double.NEGATIVE_INFINITY;
      double var9 = Double.NEGATIVE_INFINITY;

      for (int var11 = 0; var11 < var0.size(); var11++) {
         pL var12 = (pL)var0.get(var11);
         var3 = Math.min(var3, b<"Ç">(var12, 2761169031518153329L, var1));
         var5 = Math.min(var5, b<"Ç">(var12, 2761310623658736519L, var1));
         var7 = Math.max(var7, b<"Ç">(var12, 2761169031518153329L, var1));
         var9 = Math.max(var9, b<"Ç">(var12, 2761310623658736519L, var1));
      }

      return new ls(var3, var5, var7, var9);
   }

   static {
      b();
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 14;
         case 1 -> 16;
         case 2 -> 60;
         case 3 -> 58;
         case 4 -> 33;
         case 5 -> 21;
         case 6 -> 0;
         case 7 -> 22;
         case 8 -> 35;
         case 9 -> 24;
         case 10 -> 7;
         case 11 -> 27;
         case 12 -> 59;
         case 13 -> 25;
         case 14 -> 15;
         case 15 -> 63;
         case 16 -> 30;
         case 17 -> 44;
         case 18 -> 5;
         case 19 -> 45;
         case 20 -> 20;
         case 21 -> 4;
         case 22 -> 3;
         case 23 -> 53;
         case 24 -> 31;
         case 25 -> 34;
         case 26 -> 52;
         case 27 -> 8;
         case 28 -> 23;
         case 29 -> 9;
         case 30 -> 37;
         case 31 -> 43;
         case 32 -> 41;
         case 33 -> 47;
         case 34 -> 62;
         case 35 -> 32;
         case 36 -> 12;
         case 37 -> 46;
         case 38 -> 38;
         case 39 -> 56;
         case 40 -> 42;
         case 41 -> 61;
         case 42 -> 49;
         case 43 -> 17;
         case 44 -> 40;
         case 45 -> 39;
         case 46 -> 2;
         case 47 -> 57;
         case 48 -> 51;
         case 49 -> 26;
         case 50 -> 10;
         case 51 -> 18;
         case 52 -> 36;
         case 53 -> 1;
         case 54 -> 48;
         case 55 -> 6;
         case 56 -> 54;
         case 57 -> 13;
         case 58 -> 50;
         case 59 -> 55;
         case 60 -> 11;
         case 61 -> 29;
         case 62 -> 19;
         default -> 28;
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
      c[0] = "\u0012\u000bg|\r";
      c[1] = "I#\u0010B";
      c[2] = "Dn@`";
      c[3] = "l:,\u0003";
      c[4] = "R9hX";
      c[5] = "NG\u0019\n\u0018`PO\u0003Ez|WR";
      c[6] = double.class;
      f[6] = "java/lang/Double";
      c[7] = "\u0014T\u0007\u0013";
      c[8] = "9~i\u000e";
      c[9] = "9Fe3";
      c[10] = "+\u007f\rf";
      c[11] = "EO<\"9YN@-mDA]G$$";
      c[12] = "m\u0015P\bULf\u001aAG4Bm\u0011E\u001d";
      c[13] = ",\u0015\u0001\u007fe\u00131\u0001\u0002\u0005s\u0012O\u0006]y#\u000b#FX`\u001f";
      c[14] = "\u0018|tt'W[{s;\u0017\u0007C\u001edmkTHr$hrh";
      c[15] = "m+X\u001b\tg=*\u001bKnARv\u001a\u0015R?kt\nF\u0004\u0004nq^G\u00124.%\u001bMn8jt\u000eV^x>1\u0004*";
      c[16] = "R`mv!\u0016\u00062~\"F\u001e0\\ny:C\u00010.|#\u007f";
      c[17] = "\u0000@.75P\u0007\u0017r>U}a/0i)\u0007RCpl0;";
      c[18] = "Yb\u001aS.\u000b\u001ae\u001d\u001c\u001ev\r\u0000K\u0014#Y\u001c0\u000b@fS`";
      c[19] = "i?Q\u0005S\u0005):H9yii?Q\u0005S\u0005):H9G\u000fheDU\u0007\nqY";
      c[20] = "J\u0005 B\u0005I\n\u00009~\b%J\u0005 B\u0005I\n\u00009~\u0011CK_5\u0012QFRc";
      c[21] = "@74<e5\u0014e'h\u0002=#\u000b73~`\u0013gw6g\\";
      c[22] = "\u007f$UE\u0013\u001b?!Ly\u0004J\u0002~EG\u0000\u001d; R\u0017\u0007w";
      c[23] = "\u0016\u001e\u0007\u00004oBK\u001cQPsM\u001em\u00146b\u0017\u001b\u0001T3{+";
      c[24] = "z.]+Z7:+D\u0017M\u0017\u0007tM)I1>*ZyN[";
      c[25] = "%\f|SU9t\u0010u\u000b+\u0002\u0018@&TF4(\u0000r\u0011LH&\u001e}\u0004Kq%\u001ep\u0018+";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, GA.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(902702668220985L, 0L);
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
      Object var5 = c[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(902702668220985L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(902702668220985L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 165 && var8 != 170 && var8 != 234 && var8 != 'x') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 197) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 170) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 234) {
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
         throw new RuntimeException("a/GA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
