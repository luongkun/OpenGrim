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

public class MH {
   public static final MH D;
   public static final MH O;
   private final double E;
   private final double N;
   private final double m;
   private static final long a = odd.AN(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   private MH(double var1, double var3, double var5) {
      this.E = var1;
      this.N = var3;
      this.m = var5;
   }

   public static MH c(double var0, double var2, double var4) {
      long var6 = a ^ 69331794314842L;
      return new MH(
         a<"º">(var0, null, -2610037430459423342L, var6), a<"º">(var2, null, -2610037430459423342L, var6), a<"º">(var4, null, -2610037430459423342L, var6)
      );
   }

   public double B() {
      return this.E;
   }

   public double V() {
      return this.N;
   }

   public double f() {
      return this.m;
   }

   public boolean k(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/MH.a J
      // 03: ldc2_w 90740722101128
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -714492279014350217
      // 0c: lload 5
      // 0e: invokedynamic º (JJ)Z bsm=a/MH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 7
      // 15: dload 1
      // 16: iload 7
      // 18: ifeq 46
      // 1b: invokestatic java/lang/Math.abs (D)D
      // 1e: aload 0
      // 1f: getfield a/MH.E D
      // 22: dcmpg
      // 23: ifgt 65
      // 26: goto 34
      // 29: ldc2_w -714563802584637398
      // 2c: lload 5
      // 2e: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: dload 3
      // 35: invokestatic java/lang/Math.abs (D)D
      // 38: goto 46
      // 3b: ldc2_w -714563802584637398
      // 3e: lload 5
      // 40: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 0
      // 47: getfield a/MH.N D
      // 4a: dcmpg
      // 4b: iload 7
      // 4d: ifeq 62
      // 50: ifgt 65
      // 53: goto 61
      // 56: ldc2_w -714563802584637398
      // 59: lload 5
      // 5b: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: bipush 1
      // 62: goto 66
      // 65: bipush 0
      // 66: ireturn
      // try (8 -> 16): 17 a/Pl
      // try (11 -> 23): 24 a/Pl
      // try (28 -> 34): 35 a/Pl
   }

   public double q(double var1) {
      return Math.min(this.N, var1 * this.E);
   }

   public double o(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/MH.a J
      // 03: ldc2_w 132459988706779
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -556536029388515768
      // 0b: lload 3
      // 0c: invokedynamic º (JJ)Z bsm=a/MH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: dload 1
      // 14: iload 5
      // 16: ifne 45
      // 19: invokestatic java/lang/Double.isNaN (D)Z
      // 1c: ifeq 38
      // 1f: goto 2c
      // 22: ldc2_w -556626668768973191
      // 25: lload 3
      // 26: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: dconst_0
      // 2d: dreturn
      // 2e: ldc2_w -556626668768973191
      // 31: lload 3
      // 32: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/MH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: dload 1
      // 39: aload 0
      // 3a: getfield a/MH.m D
      // 3d: dneg
      // 3e: aload 0
      // 3f: getfield a/MH.m D
      // 42: invokestatic java/lang/Math.clamp (DDD)D
      // 45: dreturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
   }

   static {
      long var0 = a ^ 400980972923L;
      a();
      D = a<"º">(0.001, 0.01, 20.0, 641604206460468942L, var0);
      O = a<"º">(0.5, 2.0, 20000.0, 641604206460468942L, var0);
   }

   private static Pl a(Pl var0) {
      return var0;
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
         case 0 -> 47;
         case 1 -> 4;
         case 2 -> 39;
         case 3 -> 7;
         case 4 -> 53;
         case 5 -> 63;
         case 6 -> 2;
         case 7 -> 57;
         case 8 -> 54;
         case 9 -> 13;
         case 10 -> 17;
         case 11 -> 60;
         case 12 -> 1;
         case 13 -> 37;
         case 14 -> 28;
         case 15 -> 21;
         case 16 -> 22;
         case 17 -> 49;
         case 18 -> 55;
         case 19 -> 62;
         case 20 -> 19;
         case 21 -> 14;
         case 22 -> 52;
         case 23 -> 15;
         case 24 -> 26;
         case 25 -> 45;
         case 26 -> 0;
         case 27 -> 46;
         case 28 -> 30;
         case 29 -> 34;
         case 30 -> 59;
         case 31 -> 41;
         case 32 -> 5;
         case 33 -> 44;
         case 34 -> 31;
         case 35 -> 35;
         case 36 -> 6;
         case 37 -> 56;
         case 38 -> 20;
         case 39 -> 61;
         case 40 -> 23;
         case 41 -> 29;
         case 42 -> 50;
         case 43 -> 40;
         case 44 -> 58;
         case 45 -> 32;
         case 46 -> 16;
         case 47 -> 36;
         case 48 -> 48;
         case 49 -> 18;
         case 50 -> 42;
         case 51 -> 3;
         case 52 -> 43;
         case 53 -> 24;
         case 54 -> 9;
         case 55 -> 10;
         case 56 -> 33;
         case 57 -> 51;
         case 58 -> 25;
         case 59 -> 12;
         case 60 -> 27;
         case 61 -> 8;
         case 62 -> 38;
         default -> 11;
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
      b[0] = "J8y/";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = "\t;{6";
      b[3] = "\u0002K8D\u0011X\tD)\u000bl@\u001aC B";
      b[4] = "c>D4";
      b[5] = "U:|\u000e";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "\u000e\u0003(qvx\u0005\f9>\u0017v\u000e\u0007=d";
      b[8] = "\nTjf\u0001?\f\u0015gjp\u00153\u0017tj\u0015;\u000bL\u007f7J[\t\u001fr2K)\u0002\u0014cepb_O}kH9T\u0012\"\u000b";
      b[9] = "WaIfddYz\u0012\u0016b\u001c\\oLob~\u000b}\u0016z\u000b&\u0017yR\u007fiq\u0005#G\u0016";
      b[10] = "!ZW\u0014vWv\u001d\u0001\u0014\fl\u001a\u001d[Is\u000bkP@\u0017t4";
      b[11] = "\u0006z{m^7Q=-m$\r==w0[kLpln\\T";
      b[12] = "F>f\u000eT\u0001H%=~PyN-e\u001b[A\u0015&8D;@\u001b a\u001e\u0003\u001b\u0010}>~\u0002\u0015\u0016$dFY\u001eK{\u0004OD\u001b\u0007.|A_@w";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, MH.class.getClassLoader());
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
            var12 = b(501065078846758L, 0L);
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
            var23 = b(501065078846758L, 0L);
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
            var23 = b(501065078846758L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'f' && var8 != 195 && var8 != 216 && var8 != 197) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'J') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 186) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 195) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 216) {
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
         throw new RuntimeException("a/MH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
