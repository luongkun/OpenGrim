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

class Nm implements DR {
   private static final long a = odd.FP(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[21];
   private static final String[] c = new String[21];

   private Nm() {
   }

   @Override
   public VM c() {
      long var1 = a ^ 22306636036393L;
      return a<"Ò">(new od(0.08, 0.09, 0.12, 0.92), -1593250170109172249L, var1);
   }

   @Override
   public VM a() {
      long var1 = a ^ 123751895558035L;
      return a<"Ò">(new od(0.12, 0.13, 0.17, 0.92), 8600124513387314013L, var1);
   }

   @Override
   public LG W() {
      long var1 = a ^ 108999101502828L;
      return a<"à">(
         a<"Ò">(a<"à">(a<"k">(-4206124507014480995L, var1), 45.9, -4204282599613890878L, var1), 1.0, -4204328600347195065L, var1),
         a<"k">(-4206226543008506946L, var1),
         -4204228876927130267L,
         var1
      );
   }

   @Override
   public aN g() {
      long var1 = a ^ 76865318862219L;
      return a<"Ò">(20.0, -5960947496338833842L, var1);
   }

   @Override
   public FD f() {
      long var1 = a ^ 2746864314148L;
      return a<"Ò">(20.0, 4028712333896008586L, var1);
   }

   @Override
   public QF m() {
      long var1 = a ^ 137023225121626L;
      return a<"Ò">(12.0, a<"à">(a<"k">(-2623690144669555285L, var1), 0.3, -2623857181673741142L, var1), -2625083255101835079L, var1);
   }

   @Override
   public D X() {
      long var1 = a ^ 84131208710324L;
      return a<"Ò">(6376735832326836706L, var1);
   }

   static {
      b();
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
         case 0 -> 0;
         case 1 -> 39;
         case 2 -> 27;
         case 3 -> 17;
         case 4 -> 43;
         case 5 -> 23;
         case 6 -> 16;
         case 7 -> 12;
         case 8 -> 41;
         case 9 -> 9;
         case 10 -> 53;
         case 11 -> 50;
         case 12 -> 37;
         case 13 -> 62;
         case 14 -> 35;
         case 15 -> 19;
         case 16 -> 38;
         case 17 -> 21;
         case 18 -> 44;
         case 19 -> 55;
         case 20 -> 1;
         case 21 -> 20;
         case 22 -> 15;
         case 23 -> 49;
         case 24 -> 59;
         case 25 -> 2;
         case 26 -> 4;
         case 27 -> 26;
         case 28 -> 40;
         case 29 -> 13;
         case 30 -> 58;
         case 31 -> 22;
         case 32 -> 25;
         case 33 -> 60;
         case 34 -> 52;
         case 35 -> 30;
         case 36 -> 61;
         case 37 -> 7;
         case 38 -> 8;
         case 39 -> 28;
         case 40 -> 14;
         case 41 -> 10;
         case 42 -> 48;
         case 43 -> 46;
         case 44 -> 11;
         case 45 -> 33;
         case 46 -> 6;
         case 47 -> 54;
         case 48 -> 32;
         case 49 -> 29;
         case 50 -> 5;
         case 51 -> 36;
         case 52 -> 31;
         case 53 -> 51;
         case 54 -> 42;
         case 55 -> 18;
         case 56 -> 45;
         case 57 -> 34;
         case 58 -> 63;
         case 59 -> 57;
         case 60 -> 24;
         case 61 -> 47;
         case 62 -> 56;
         default -> 3;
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

   private static void b() {
      b[0] = "\u001eIF";
      b[1] = "u}g?";
      b[2] = "\u0007\u0005LL";
      b[3] = double.class;
      c[3] = "java/lang/Double";
      b[4] = "\u00120P1";
      b[5] = "\u0010V8K\u001e";
      b[6] = "\u0015SbJ";
      b[7] = "DP\rr";
      b[8] = "?JTc";
      b[9] = "u@2\u0016F\u0005~O#Y'\u000buD'\u0003";
      b[10] = "@\u00059k\u0013\"[]?\u0004\u0013Z\u0001\r+zTfZ\u0018<al\"^\u001f*{\u00149\u0006\u0019E";
      b[11] = "YG=@\u000ebRMb27\tYG=@\u000ebRMb2";
      b[12] = "HD\u001eMSg\u0013Q\tVk>q\u0010\u001aU[a\u0013H\nZ\t[HD\u001eMSg\u0013Q\tVk";
      b[13] = "u]$!dR=Cg \u001f.O\u0018t\"aQsCa5ziuK||%\u000b-[s.\u001fS3\u001fw7$\u001b-\\vL";
      b[14] = "Kk&CW\u0015\u000eb.\u00167~vh+\u001a\u0007\u0016\u00140;\u0015U,O</\u0002\u000f\u0010\u0014)8\u00197\u0011O5~\u001c\u000eTF=+|";
      b[15] = "P\rAAO\u000f\u0018\u0013\u0002@4OjJ\u0004\u0015NP\u0006A\u0018^U4P\rAAO\u000f\u0018\u0013\u0002@4";
      b[16] = "I \u000f6_uB<D-;Xr`MuA}\u001ekQ>Z";
      b[17] = "aX\u0019QT*:M\u000eJluX\f\u001dI\\,:T\rF\u000e\u0016aX\u0019QT*:M\u000eJl";
      b[18] = "\u00187\u0016\rpIC\"\u0001\u0016H$!`\u0016\u001d6M\u001d;\u0003\n-";
      b[19] = "\u0007z$[R\t[<=\t3`:8*\u0002\u0003\u000bX`:\rQ1\u0007z$[R\t[<=\t3";
      b[20] = "B^\u0015\u0010y\u001d\u0007\u001c\u0017\u0014\u001d$~\u001dA\u000f-N\u001cEQ\u0000\u007ftB^\u0015\u0010y\u001d\u0007\u001c\u0017\u0014\u001d";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Nm.class.getClassLoader());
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
            var12 = b(666876059978906L, 0L);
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
            var23 = b(666876059978906L, 0L);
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
            var23 = b(666876059978906L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'h' && var8 != 234 && var8 != 'k' && var8 != 231) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 224) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 210) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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
         throw new RuntimeException("a/Nm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
