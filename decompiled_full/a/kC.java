package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class kC {
   public static double o;
   private static double U;
   private static double H;
   private static double r;
   private static double E;
   private static double P;
   private static double M;
   private static double X;
   private static double d;
   private static double l;
   public static int e;
   public static double z;
   public static double t;
   public static double q;
   public static double L;
   public static double f;
   public static double Q;
   public static double O;
   public static double g;
   public static double x;
   private static double Y;
   public static double c;
   public static double W;
   private static double[] F;
   public static double S;
   public static double b;
   public static double V;
   public static double s;
   public static double v;
   public static double I;
   private static double w;
   private static double A;
   private static long a;
   private static long[] h;
   private static ConcurrentMap i;
   private static Map j;
   private static Object[] k;
   private static String[] m;

   public static native double X(double var0, double var2);

   public static double m(int param0, int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/kC.a J
      // 03: ldc2_w 117380892605715
      // 06: lxor
      // 07: lstore 3
      // 08: iload 0
      // 09: invokestatic java/lang/Math.abs (I)I
      // 0c: istore 6
      // 0e: iload 2
      // 0f: invokestatic java/lang/Math.abs (I)I
      // 12: istore 7
      // 14: iload 6
      // 16: iload 7
      // 18: invokestatic java/lang/Math.min (II)I
      // 1b: istore 8
      // 1d: iload 6
      // 1f: iload 7
      // 21: invokestatic java/lang/Math.max (II)I
      // 24: iload 8
      // 26: isub
      // 27: istore 9
      // 29: ldc2_w 7643903207807881980
      // 2c: lload 3
      // 2d: invokedynamic ¢ (JJ)I bsm=a/kC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: iload 9
      // 34: i2d
      // 35: ldc2_w 2.857142857142857
      // 38: dmul
      // 39: iload 8
      // 3b: i2d
      // 3c: ldc2_w 2.857142857142857
      // 3f: dmul
      // 40: getstatic a/kC.Y D
      // 43: dmul
      // 44: dadd
      // 45: dstore 10
      // 47: istore 5
      // 49: iload 6
      // 4b: iload 7
      // 4d: invokestatic java/lang/Math.max (II)I
      // 50: istore 12
      // 52: bipush 0
      // 53: iload 1
      // 54: iload 12
      // 56: isub
      // 57: invokestatic java/lang/Math.max (II)I
      // 5a: istore 13
      // 5c: bipush 0
      // 5d: iload 1
      // 5e: ineg
      // 5f: iload 12
      // 61: isub
      // 62: invokestatic java/lang/Math.max (II)I
      // 65: istore 14
      // 67: dload 10
      // 69: iload 13
      // 6b: i2d
      // 6c: getstatic a/kC.b D
      // 6f: ldc2_w 5.0
      // 72: invokestatic java/lang/Math.min (DD)D
      // 75: dmul
      // 76: dadd
      // 77: iload 14
      // 79: sipush 23999
      // 7c: ldc2_w 5876590770403825631
      // 7f: lload 3
      // 80: lxor
      // 81: invokedynamic k (IJ)I bsm=a/kC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: invokestatic java/lang/Math.min (II)I
      // 89: ldc2_w 7644222914641555260
      // 8c: lload 3
      // 8d: invokedynamic ¢ (IJJ)D bsm=a/kC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: dadd
      // 93: iload 5
      // 95: ifne c9
      // 98: ldc2_w 7643864952078616458
      // 9b: lload 3
      // 9c: invokedynamic ¢ (JJ)Z bsm=a/kC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: ifeq bf
      // a4: goto b1
      // a7: ldc2_w 7643965562792461829
      // aa: lload 3
      // ab: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: bipush 0
      // b2: goto c0
      // b5: ldc2_w 7643965562792461829
      // b8: lload 3
      // b9: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: bipush 1
      // c0: ldc2_w 7643786678183157387
      // c3: lload 3
      // c4: invokedynamic ¢ (ZJJ)V bsm=a/kC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: dreturn
      // try (53 -> 78): 79 java/lang/IllegalArgumentException
      // try (74 -> 85): 85 java/lang/IllegalArgumentException
   }

   public static double B(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/kC.a J
      // 03: ldc2_w 105084284995517
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3406220893510621102
      // 0b: lload 1
      // 0c: invokedynamic ¢ (JJ)I bsm=a/kC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: iload 0
      // 13: iload 3
      // 14: ifeq 3d
      // 17: ifge 3c
      // 1a: goto 27
      // 1d: ldc2_w -3406155644019737429
      // 20: lload 1
      // 21: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: new java/lang/IllegalArgumentException
      // 2a: dup
      // 2b: iload 0
      // 2c: pop
      // 2d: aconst_null
      // 2e: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 31: athrow
      // 32: ldc2_w -3406155644019737429
      // 35: lload 1
      // 36: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: iload 0
      // 3d: getstatic a/kC.F [D
      // 40: arraylength
      // 41: if_icmplt 52
      // 44: ldc2_w 1000000.0
      // 47: dreturn
      // 48: ldc2_w -3406155644019737429
      // 4b: lload 1
      // 4c: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/kC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: getstatic a/kC.F [D
      // 55: iload 0
      // 56: daload
      // 57: dreturn
      // try (8 -> 12): 13 java/lang/IllegalArgumentException
      // try (11 -> 24): 24 java/lang/IllegalArgumentException
      // try (29 -> 34): 34 java/lang/IllegalArgumentException
   }

   private static native double X(Object[] var0);

   private static native double Z(Object[] var0);

   private static double[] b(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      double[] var3 = new double[a<"k">(11504, 3585173060753894275L ^ var1)];
      double var4 = 0.0;
      double var6 = 0.0;
      int var8 = 0;
      int var9 = 1;

      while (var9 < var3.length) {
         double var10 = var6;
         var4 = (var4 + 0.08) * 0.98;
         double var10000 = var6 + var4;

         label35:
         while (true) {
            var6 = var10000;
            var8++;

            do {
               try {
                  if (var9 >= var3.length) {
                     break;
                  }

                  var10000 = var6;
                  if (var1 <= 0L) {
                     continue label35;
                  }

                  if (!(var6 >= var9)) {
                     break;
                  }
               } catch (IllegalArgumentException var14) {
                  throw b<"¢">(var14, 7423531534717307668L, var1);
               }

               double var12 = (var9 - var10) / (var6 - var10);
               var3[var9] = var8 - 1 + var12;
               var9++;
            } while (1L < var1);

            if (0L >= var1) {
               return var3;
            }
            break;
         }
      }

      return var3;
   }

   static {
      Loader.initClass(kC.class);
      _7fa55d72f3a4b1d24eade36642c0de48();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4], false, kC.class.getClassLoader());
            k[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static native Field a(Class var0, String var1, Class var2);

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

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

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

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/kC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static native void _7fa55d72f3a4b1d24eade36642c0de48();
}
