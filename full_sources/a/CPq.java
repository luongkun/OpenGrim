package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class CPq {
   private final float[] d;
   private final int[] X;
   private final float[] b;
   private final float[] r;
   private final float[] h;
   private final CPh E;
   private final fV c;
   private final boolean u;
   private final nG W;
   private static int z;
   private static final long a = odd.qP(MethodHandles.lookup().lookupClass());
   private static final String[] e;
   private static final ConcurrentMap f;
   private static final Map g = new HashMap(13);
   private static final long[] i;
   private static final ConcurrentMap j;
   private static final Map k;
   private static final Object[] l = new Object[57];
   private static final String[] m = new String[57];

   CPq(float[] var1, int[] var2, float @Nullable [] var3, float @Nullable [] var4, @Nullable long var5, float[] var7, CPh var8, nG var9) {
      var5 = a ^ var5;
      long var10 = var5 ^ 99062371349852L;
      long var12 = var5 ^ 75512929917035L;
      long var14 = var5 ^ 28806792083850L;
      long var16 = var5 ^ 35562750905724L;
      super();
      this.d = c<"Õ">(new Object[]{var1, var16}, -9216328238976774244L, var5);
      int var10002 = var1.length / 3;
      Object[] var10006 = new Object[]{null, null, var14, var8};
      var10006[1] = var10002;
      var10006[0] = var2;
      this.X = c<"Õ">(var10006, -9215568132599075824L, var5);
      String var10001 = a<"p">(29190, 3201729909056870247L ^ var5);
      var10006 = new Object[]{null, null, null, var1.length};
      var10006[2] = var12;
      var10006[1] = var3;
      var10006[0] = var10001;
      this.b = c<"Õ">(var10006, -9215660588354043882L, var5);
      var10001 = a<"p">(3182, 8454596082944370958L ^ var5);
      var10006 = new Object[]{null, null, null, var1.length / 3 * 2};
      var10006[2] = var12;
      var10006[1] = var4;
      var10006[0] = var10001;
      this.r = c<"Õ">(var10006, -9215660588354043882L, var5);
      var10001 = a<"p">(5323, 4686087709065081256L ^ var5);
      var10006 = new Object[]{null, null, null, var1.length / 3 * 4};
      var10006[2] = var12;
      var10006[1] = var7;
      var10006[0] = var10001;
      this.h = c<"Õ">(var10006, -9215660588354043882L, var5);
      this.E = Objects.requireNonNull(var8, null);
      this.c = c<"Õ">(var1, -9216069457193547154L, var5);
      float[] var21 = this.h;
      this.u = c<"Õ">(new Object[]{var10, var21}, -9215091401002299305L, var5);
      this.W = Objects.requireNonNull(var9, null);
   }

   public static CPq V(float[] var0, int[] var1) {
      long var2 = a ^ 102910410092485L;
      long var4 = var2 ^ 87941035528177L;
      return c<"Õ">(new Object[]{var0, var1, var4, c<"¢">(-5787206051383284139L, var2)}, -5789867768050458137L, var2);
   }

   public static CPq r(float[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CPq.a J
      // 03: ldc2_w 58327062637822
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 43360909364426
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 3213713222867355764
      // 13: lload 1
      // 14: invokedynamic Õ (JJ)I bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: aload 0
      // 1c: arraylength
      // 1d: sipush 22544
      // 20: ldc2_w 1285550381069321153
      // 23: lload 1
      // 24: lxor
      // 25: invokedynamic a (IJ)I bsm=a/CPq.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: iload 5
      // 2c: ifeq 59
      // 2f: irem
      // 30: ifeq 56
      // 33: goto 40
      // 36: ldc2_w 3213472779908749937
      // 39: lload 1
      // 3a: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: new java/lang/IllegalArgumentException
      // 43: dup
      // 44: aload 0
      // 45: arraylength
      // 46: pop
      // 47: aconst_null
      // 48: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4b: athrow
      // 4c: ldc2_w 3213472779908749937
      // 4f: lload 1
      // 50: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 0
      // 57: arraylength
      // 58: bipush 3
      // 59: idiv
      // 5a: newarray 10
      // 5c: astore 6
      // 5e: bipush 0
      // 5f: istore 7
      // 61: iload 7
      // 63: aload 6
      // 65: arraylength
      // 66: if_icmpge 78
      // 69: aload 6
      // 6b: iload 7
      // 6d: iload 7
      // 6f: iastore
      // 70: iload 5
      // 72: iinc 7 1
      // 75: ifne 61
      // 78: aload 0
      // 79: aload 6
      // 7b: lload 3
      // 7c: ldc2_w 3213321715187905357
      // 7f: lload 1
      // 80: invokedynamic ¢ (JJ)La/nG; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: bipush 4
      // 86: anewarray 4
      // 89: dup_x1
      // 8a: swap
      // 8b: bipush 3
      // 8c: swap
      // 8d: aastore
      // 8e: dup_x2
      // 8f: dup_x2
      // 90: pop
      // 91: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 94: bipush 2
      // 95: swap
      // 96: aastore
      // 97: dup_x1
      // 98: swap
      // 99: bipush 1
      // 9a: swap
      // 9b: aastore
      // 9c: dup_x1
      // 9d: swap
      // 9e: bipush 0
      // 9f: swap
      // a0: aastore
      // a1: ldc2_w 3214771218576630492
      // a4: lload 1
      // a5: invokedynamic Õ (Ljava/lang/Object;JJ)La/CPq; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: areturn
      // try (14 -> 25): 26 java/lang/IllegalArgumentException
      // try (23 -> 38): 38 java/lang/IllegalArgumentException
   }

   private static CPq a(Object[] var0) {
      long var3 = (Long)var0[2];
      var3 = a ^ var3;
      long var6 = var3 ^ 80716211888200L;
      long var8 = var3 ^ 3063569916591L;
      float[] var10 = (float[])((float[])var0[0]).clone();
      return new CPq(
         var10,
         (int[])((int[])var0[1]).clone(),
         null,
         c<"Õ">(new Object[]{var8, var10}, -2288540266755588569L, var3),
         var6,
         null,
         c<"¢">(-2289981213262877362L, var3),
         (nG)var0[3]
      );
   }

   private static float[] m(Object[] var0) {
      float[] var3 = (float[])var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var4 = var1 ^ 10162066836648L;
      int var6 = var3.length / 3;
      double var7 = Double.POSITIVE_INFINITY;
      double var9 = Double.NEGATIVE_INFINITY;
      double var11 = Double.POSITIVE_INFINITY;
      double var13 = Double.NEGATIVE_INFINITY;
      int var15 = 0;

      float[] var10000;
      while (true) {
         if (var15 < var6) {
            int var16 = var15 * 3;
            var10000 = var3;
            if (1L > var1) {
               break;
            }

            double var17 = var3[var16] - var3[var16 + 2];
            double var19 = var3[var16 + 1] + (var3[var16] + var3[var16 + 2]) * 0.5;
            var7 = Math.min(var7, var17);
            long var31;
            int var28 = (var31 = 0L - var1) == 0L ? 0 : (var31 < 0L ? -1 : 1);
            var9 = Math.max(var9, var17);
            var11 = Math.min(var11, var19);
            var13 = Math.max(var13, var19);
            var15++;
            if (var28 <= 0) {
               continue;
            }
         }

         var10000 = new float[var6 * 2];
         break;
      }

      float[] var24 = var10000;
      int var25 = 0;

      while (true) {
         if (var25 < var6) {
            int var26 = var25 * 3;
            int var18 = var25 * 2;
            double var27 = var3[var26] - var3[var26 + 2];
            var10000 = var3;
            if (var1 <= 1L) {
               break;
            }

            double var21 = var3[var26 + 1] + (var3[var26] + var3[var26 + 2]) * 0.5;
            Object[] var10008 = new Object[]{null, null, null, var4};
            var10008[2] = var9;
            var10008[1] = var7;
            var10008[0] = var27;
            var24[var18] = c<"Õ">(var10008, -9007423774537667060L, var1);
            int var10003 = var18 + 1;
            Object[] var10009 = new Object[]{null, null, null, var4};
            var10009[2] = var13;
            var10009[1] = var11;
            var10009[0] = var21;
            var24[var10003] = c<"Õ">(var10009, -9007423774537667060L, var1);
            long var32;
            int var30 = (var32 = var1 - 1L) == 0L ? 0 : (var32 < 0L ? -1 : 1);
            var25++;
            if (var30 > 0) {
               continue;
            }
         }

         var10000 = var24;
         break;
      }

      return var10000;
   }

   private static float X(Object[] var0) {
      double var5 = (Double)var0[2];
      double var3 = (Double)var0[1];
      double var1 = (Double)var0[0];
      long var7 = (Long)var0[3];
      var7 = a ^ var7;
      double var9 = var5 - var3;

      try {
         if (var9 > 1.0E-12) {
            return (float)Math.clamp((var1 - var3) / var9, 0.0, 1.0);
         }
      } catch (IllegalArgumentException var11) {
         throw c<"Õ">(var11, -8198611319983654703L, var7);
      }

      return 0.5F;
   }

   private static float[] J(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast [F
      // 07: astore 3
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: pop
      // 13: getstatic a/CPq.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: aload 3
      // 1a: aconst_null
      // 1b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 1e: pop
      // 1f: aload 3
      // 20: arraylength
      // 21: ifeq 3e
      // 24: aload 3
      // 25: lconst_0
      // 26: lload 1
      // 27: lcmp
      // 28: ifgt 55
      // 2b: arraylength
      // 2c: bipush 3
      // 2d: irem
      // 2e: ifeq 54
      // 31: goto 3e
      // 34: ldc2_w 5551756052560378850
      // 37: lload 1
      // 38: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: new java/lang/IllegalArgumentException
      // 41: dup
      // 42: aload 3
      // 43: arraylength
      // 44: pop
      // 45: aconst_null
      // 46: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 49: athrow
      // 4a: ldc2_w 5551756052560378850
      // 4d: lload 1
      // 4e: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 3
      // 55: areturn
      // try (17 -> 33): 34 java/lang/IllegalArgumentException
      // try (24 -> 46): 46 java/lang/IllegalArgumentException
   }

   private static int[] r(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast [I
      // 11: astore 2
      // 12: dup
      // 13: bipush 3
      // 14: aaload
      // 15: checkcast a/CPh
      // 18: astore 3
      // 19: dup
      // 1a: bipush 2
      // 1b: aaload
      // 1c: checkcast java/lang/Long
      // 1f: invokevirtual java/lang/Long.longValue ()J
      // 22: lstore 4
      // 24: pop
      // 25: getstatic a/CPq.a J
      // 28: lload 4
      // 2a: lxor
      // 2b: lstore 4
      // 2d: aload 2
      // 2e: aconst_null
      // 2f: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 32: pop
      // 33: aload 3
      // 34: ldc2_w 4177661920961967244
      // 37: lload 4
      // 39: invokedynamic ¢ (JJ)La/CPh; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: if_acmpne 50
      // 41: bipush 2
      // 42: goto 51
      // 45: ldc2_w 4178767454623043348
      // 48: lload 4
      // 4a: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: bipush 3
      // 51: istore 6
      // 53: aload 2
      // 54: lload 4
      // 56: lconst_0
      // 57: lcmp
      // 58: iflt 60
      // 5b: arraylength
      // 5c: ifeq 7c
      // 5f: aload 2
      // 60: lload 4
      // 62: lconst_1
      // 63: lcmp
      // 64: ifle 9c
      // 67: arraylength
      // 68: iload 6
      // 6a: irem
      // 6b: ifeq 9b
      // 6e: goto 7c
      // 71: ldc2_w 4178767454623043348
      // 74: lload 4
      // 76: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: new java/lang/IllegalArgumentException
      // 7f: dup
      // 80: iload 6
      // 82: aload 3
      // 83: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 86: aload 2
      // 87: arraylength
      // 88: pop
      // 89: pop
      // 8a: pop
      // 8b: aconst_null
      // 8c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 8f: athrow
      // 90: ldc2_w 4178767454623043348
      // 93: lload 4
      // 95: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: aload 2
      // 9c: astore 7
      // 9e: aload 7
      // a0: arraylength
      // a1: istore 8
      // a3: bipush 0
      // a4: istore 9
      // a6: iload 9
      // a8: iload 8
      // aa: if_icmpge fe
      // ad: aload 7
      // af: lconst_1
      // b0: lload 4
      // b2: lcmp
      // b3: ifge ff
      // b6: iload 9
      // b8: iaload
      // b9: istore 10
      // bb: iload 10
      // bd: lconst_0
      // be: lload 4
      // c0: lcmp
      // c1: ifgt c9
      // c4: iflt db
      // c7: iload 10
      // c9: iload 1
      // ca: if_icmplt f4
      // cd: goto db
      // d0: ldc2_w 4178767454623043348
      // d3: lload 4
      // d5: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da: athrow
      // db: new java/lang/IllegalArgumentException
      // de: dup
      // df: iload 10
      // e1: iload 1
      // e2: pop
      // e3: pop
      // e4: aconst_null
      // e5: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // e8: athrow
      // e9: ldc2_w 4178767454623043348
      // ec: lload 4
      // ee: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f3: athrow
      // f4: iinc 9 1
      // f7: lconst_1
      // f8: lload 4
      // fa: lcmp
      // fb: iflt a6
      // fe: aload 2
      // ff: areturn
      // try (28 -> 39): 39 java/lang/IllegalArgumentException
      // try (45 -> 61): 62 java/lang/IllegalArgumentException
      // try (52 -> 79): 79 java/lang/IllegalArgumentException
      // try (101 -> 110): 111 java/lang/IllegalArgumentException
      // try (107 -> 124): 124 java/lang/IllegalArgumentException
   }

   private static boolean N(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast [F
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/CPq.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: aload 3
      // 1a: ifnonnull 29
      // 1d: bipush 0
      // 1e: ireturn
      // 1f: ldc2_w -5392014952709323838
      // 22: lload 1
      // 23: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: bipush 3
      // 2a: istore 4
      // 2c: iload 4
      // 2e: aload 3
      // 2f: arraylength
      // 30: if_icmpge 64
      // 33: aload 3
      // 34: iload 4
      // 36: faload
      // 37: fconst_1
      // 38: fcmpg
      // 39: lload 1
      // 3a: lconst_0
      // 3b: lcmp
      // 3c: iflt 65
      // 3f: ifge 5b
      // 42: goto 4f
      // 45: ldc2_w -5392014952709323838
      // 48: lload 1
      // 49: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: bipush 1
      // 50: ireturn
      // 51: ldc2_w -5392014952709323838
      // 54: lload 1
      // 55: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: iinc 4 4
      // 5e: lload 1
      // 5f: lconst_0
      // 60: lcmp
      // 61: ifgt 2c
      // 64: bipush 0
      // 65: ireturn
      // try (17 -> 21): 21 java/lang/IllegalArgumentException
      // try (27 -> 41): 42 java/lang/IllegalArgumentException
      // try (31 -> 48): 48 java/lang/IllegalArgumentException
   }

   private static float @Nullable [] k(Object[] var0) {
      float[] var4 = (float[])var0[1];
      int var3 = (Integer)var0[3];
      long var1 = (Long)var0[2];
      var1 = a ^ var1;

      try {
         if (var4 == null) {
            return null;
         }
      } catch (IllegalArgumentException var5) {
         throw c<"Õ">(var5, -2874237458600169739L, var1);
      }

      try {
         if (1L > var1) {
            return var4;
         }

         if (var4.length != var3) {
            Object var10002 = null;
            int var10004 = var4.length;
            throw new IllegalArgumentException((String)null);
         }
      } catch (IllegalArgumentException var6) {
         throw c<"Õ">(var6, -2874237458600169739L, var1);
      }

      return var4;
   }

   public float[] Y() {
      return this.d;
   }

   public int[] e() {
      return this.X;
   }

   public float @Nullable [] o() {
      return this.b;
   }

   public float @Nullable [] h() {
      return this.r;
   }

   public float @Nullable [] G() {
      return this.h;
   }

   public CPh r() {
      return this.E;
   }

   public fV V() {
      return this.c;
   }

   public boolean m() {
      return this.u;
   }

   public nG W() {
      return this.W;
   }

   public int D() {
      return this.d.length / 3;
   }

   public int l() {
      return this.X.length;
   }

   public GP Z() {
      long var1 = a ^ 120341449927459L;

      try {
         if (c<"â">(this, -6105889355686242690L, var1) <= b<"a">(30207, 603112284746902002L ^ var1)) {
            return c<"¢">(-6105074446904494896L, var1);
         }
      } catch (IllegalArgumentException var3) {
         throw c<"Õ">(var3, -6105240585593971284L, var1);
      }

      return c<"¢">(-6104133784120323302L, var1);
   }

   public CPq W(Cut var1) {
      long var2 = a ^ 46050974727099L;
      return c<"â">(this, c<"â">(var1, 4313471274082850502L, var2), 4313847906050716423L, var2);
   }

   public CPq Y(CJ5 var1) {
      long var2 = a ^ 84184824379516L;
      long var4 = var2 ^ 27505269667949L;
      float[] var6 = new float[this.d.length];

      for (byte var7 = 0; var7 < this.d.length; var7 += 3) {
         cI var8 = c<"â">(var1, new cI(this.d[var7], this.d[var7 + 1], this.d[var7 + 2]), 4043214150874490842L, var2);
         var6[var7] = (float)c<"â">(var8, 4041482989342356166L, var2);
         var6[var7 + 1] = (float)c<"â">(var8, 4043335539193327902L, var2);
         var6[var7 + 2] = (float)c<"â">(var8, 4043656039777502142L, var2);
      }

      float[] var11 = null;
      if (this.b != null) {
         CJ5 var12 = c<"â">(var1, 4042551614926341285L, var2);
         var11 = new float[this.b.length];

         for (byte var9 = 0; var9 < this.b.length; var9 += 3) {
            cI var10 = c<"â">(c<"â">(var12, new cI(this.b[var9], this.b[var9 + 1], this.b[var9 + 2]), 4042403852265315176L, var2), 4041526777838375475L, var2);
            var11[var9] = (float)c<"â">(var10, 4041482989342356166L, var2);
            var11[var9 + 1] = (float)c<"â">(var10, 4043335539193327902L, var2);
            var11[var9 + 2] = (float)c<"â">(var10, 4043656039777502142L, var2);
         }
      }

      return new CPq(var6, (int[])this.X.clone(), var11, this.r, var4, this.h, this.E, this.W);
   }

   public CPq B() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CPq.a J
      // 003: ldc2_w 112217144748406
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 56742026307943
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w -6262815594150708854
      // 013: lload 1
      // 014: invokedynamic Õ (JJ)I bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: aload 0
      // 01a: getfield a/CPq.X [I
      // 01d: invokevirtual [I.clone ()Ljava/lang/Object;
      // 020: checkcast [I
      // 023: astore 6
      // 025: istore 5
      // 027: aload 0
      // 028: getfield a/CPq.E La/CPh;
      // 02b: ldc2_w -6262378891665955356
      // 02e: lload 1
      // 02f: invokedynamic ¢ (JJ)La/CPh; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: if_acmpne 06a
      // 037: bipush 0
      // 038: istore 7
      // 03a: iload 7
      // 03c: aload 6
      // 03e: arraylength
      // 03f: if_icmpge 06a
      // 042: aload 6
      // 044: iload 7
      // 046: bipush 1
      // 047: iadd
      // 048: iaload
      // 049: istore 8
      // 04b: iload 5
      // 04d: aload 6
      // 04f: iload 7
      // 051: bipush 1
      // 052: iadd
      // 053: aload 6
      // 055: iload 7
      // 057: bipush 2
      // 058: iadd
      // 059: iaload
      // 05a: iastore
      // 05b: aload 6
      // 05d: iload 7
      // 05f: bipush 2
      // 060: iadd
      // 061: iload 8
      // 063: iastore
      // 064: iinc 7 3
      // 067: ifeq 03a
      // 06a: aconst_null
      // 06b: astore 7
      // 06d: aload 0
      // 06e: iload 5
      // 070: ifne 094
      // 073: getfield a/CPq.b [F
      // 076: ifnull 0be
      // 079: goto 086
      // 07c: ldc2_w -6264261390466506759
      // 07f: lload 1
      // 080: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 0
      // 087: goto 094
      // 08a: ldc2_w -6264261390466506759
      // 08d: lload 1
      // 08e: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: getfield a/CPq.b [F
      // 097: arraylength
      // 098: newarray 6
      // 09a: astore 7
      // 09c: bipush 0
      // 09d: istore 8
      // 09f: iload 8
      // 0a1: aload 0
      // 0a2: getfield a/CPq.b [F
      // 0a5: arraylength
      // 0a6: if_icmpge 0be
      // 0a9: aload 7
      // 0ab: iload 8
      // 0ad: aload 0
      // 0ae: getfield a/CPq.b [F
      // 0b1: iload 8
      // 0b3: faload
      // 0b4: fneg
      // 0b5: fastore
      // 0b6: iload 5
      // 0b8: iinc 8 1
      // 0bb: ifeq 09f
      // 0be: new a/CPq
      // 0c1: dup
      // 0c2: aload 0
      // 0c3: getfield a/CPq.d [F
      // 0c6: aload 6
      // 0c8: aload 7
      // 0ca: aload 0
      // 0cb: getfield a/CPq.r [F
      // 0ce: aload 0
      // 0cf: getfield a/CPq.h [F
      // 0d2: lload 3
      // 0d3: dup2_x1
      // 0d4: pop2
      // 0d5: aload 0
      // 0d6: getfield a/CPq.E La/CPh;
      // 0d9: aload 0
      // 0da: getfield a/CPq.W La/nG;
      // 0dd: invokespecial a/CPq.<init> ([F[I[F[FJ[FLa/CPh;La/nG;)V
      // 0e0: ldc2_w -6263723694271816139
      // 0e3: lload 1
      // 0e4: invokedynamic Õ (JJ)Z bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ifeq 107
      // 0ec: iinc 5 1
      // 0ef: iload 5
      // 0f1: ldc2_w -6263774103269333374
      // 0f4: lload 1
      // 0f5: invokedynamic Õ (IJJ)V bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: goto 107
      // 0fd: ldc2_w -6264261390466506759
      // 100: lload 1
      // 101: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CPq.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: areturn
      // try (58 -> 63): 64 java/lang/IllegalArgumentException
      // try (61 -> 69): 70 java/lang/IllegalArgumentException
      // try (96 -> 123): 124 java/lang/IllegalArgumentException
   }

   public static void w(int var0) {
      z = var0;
   }

   public static int g() {
      return z;
   }

   public static int E() {
      int var0 = g();
      return var0 == 0 ? 20 : 0;
   }

   static {
      long var20 = a ^ 67085498904209L;
      a();
      c<"Õ">(0, -5839548381012221595L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[3];
      int var16 = 0;
      String var15 = "µP\u0013wg[CÚ[\u0099G\u0082ÃüTÐ\u0010PÁ \u00adÁ\u008fnüå¬\u0098\u0017\u001c!;9\u0010Ç>z\u0085o{Õà:\u001c\u009f \u001e{\rí";
      int var17 = "µP\u0013wg[CÚ[\u0099G\u0082ÃüTÐ\u0010PÁ \u00adÁ\u008fnüå¬\u0098\u0017\u001c!;9\u0010Ç>z\u0085o{Õà:\u001c\u009f \u001e{\rí".length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var27 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var27;
         if ((var13 += var14) >= var17) {
            e = var18;
            f = new ConcurrentHashMap();
            k = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "u\u000buø*h\u0094J\u0000É/<ôºÂ\u0093";
            int var5 = "u\u000buø*h\u0094J\u0000É/<ôºÂ\u0093".length();
            byte var2 = 0;

            do {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               var10001 = var3++;
               long var8 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte[] var10 = var0.doFinal(
                  new byte[]{
                     (byte)(var8 >>> 56),
                     (byte)(var8 >>> 48),
                     (byte)(var8 >>> 40),
                     (byte)(var8 >>> 32),
                     (byte)(var8 >>> 24),
                     (byte)(var8 >>> 16),
                     (byte)(var8 >>> 8),
                     (byte)var8
                  }
               );
               long var10004 = (var10[0] & 255L) << 56
                  | (var10[1] & 255L) << 48
                  | (var10[2] & 255L) << 40
                  | (var10[3] & 255L) << 32
                  | (var10[4] & 255L) << 24
                  | (var10[5] & 255L) << 16
                  | (var10[6] & 255L) << 8
                  | var10[7] & 255L;
               byte var31 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            i = var6;
            j = new ConcurrentHashMap();
            return;
         }

         var14 = var15.charAt(var13);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25968;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = f.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])g.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/CPq", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = e[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = f.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CPq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14147;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = j.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = i[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])k.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            k.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CPq", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = j.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CPq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      }

      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 29;
         case 1 -> 27;
         case 2 -> 37;
         case 3 -> 2;
         case 4 -> 26;
         case 5 -> 9;
         case 6 -> 46;
         case 7 -> 24;
         case 8 -> 42;
         case 9 -> 14;
         case 10 -> 15;
         case 11 -> 33;
         case 12 -> 55;
         case 13 -> 10;
         case 14 -> 50;
         case 15 -> 44;
         case 16 -> 61;
         case 17 -> 23;
         case 18 -> 12;
         case 19 -> 18;
         case 20 -> 58;
         case 21 -> 35;
         case 22 -> 21;
         case 23 -> 28;
         case 24 -> 41;
         case 25 -> 13;
         case 26 -> 43;
         case 27 -> 40;
         case 28 -> 56;
         case 29 -> 49;
         case 30 -> 54;
         case 31 -> 45;
         case 32 -> 4;
         case 33 -> 3;
         case 34 -> 11;
         case 35 -> 51;
         case 36 -> 34;
         case 37 -> 47;
         case 38 -> 53;
         case 39 -> 60;
         case 40 -> 30;
         case 41 -> 52;
         case 42 -> 22;
         case 43 -> 39;
         case 44 -> 5;
         case 45 -> 31;
         case 46 -> 17;
         case 47 -> 63;
         case 48 -> 59;
         case 49 -> 7;
         case 50 -> 1;
         case 51 -> 19;
         case 52 -> 48;
         case 53 -> 20;
         case 54 -> 38;
         case 55 -> 0;
         case 56 -> 36;
         case 57 -> 57;
         case 58 -> 16;
         case 59 -> 25;
         case 60 -> 8;
         case 61 -> 32;
         case 62 -> 6;
         default -> 62;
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

      m[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      l[0] = "g\u0006MF\u000b";
      l[1] = "\u000fn}\u00106{\u0004al_Q{\tjl\u0010tV\u0017h~\u001c}y\u0011Js\u0012}g\u0011fd\u001f";
      l[2] = "\u0006Bd\u0015J";
      l[3] = "\u0002m\u001d8";
      l[4] = int.class;
      m[4] = "java/lang/Integer";
      l[5] = "cg\u0011f\u0006J\u0016G\u001ai\u0017\u0005wI\u0011b\u0013_\u0003";
      l[6] = "Rh?7g";
      l[7] = "\u0013!\u0003\f9";
      l[8] = void.class;
      m[8] = "java/lang/Void";
      l[9] = "T+4'";
      l[10] = boolean.class;
      m[10] = "java/lang/Boolean";
      l[11] = "&7\u0013<rZS\u0017\u00183c\u00152\u0019\u00138gOF";
      l[12] = "-5\u001d6n\u001dX\u0015\u00169\u007fR9\u001b\u001d2{\bM";
      l[13] = "gq";
      l[14] = "4# \f";
      l[15] = "Lj";
      l[16] = "\u0013huo\u00025fH~`\u0013z\u0007Fuk\u0017 s";
      l[17] = "#f";
      l[18] = "6\u0010\b$jQC0\u0003+{\u001e\">\b \u007fDV";
      l[19] = "(R";
      l[20] = "\u0000?\u007fH";
      l[21] = double.class;
      m[21] = "java/lang/Double";
      l[22] = "<,0\u0017";
      l[23] = "\u000ey\nr2\u001d{Y\u0001}#R\u001aW\nv'\bn";
      l[24] = float.class;
      m[24] = "java/lang/Float";
      l[25] = "\u0015N`P```nk_q/\u0001``Tuuu";
      l[26] = "c\u007f";
      l[27] = "ml\u001bL\t#fc\n\u0003h-mh\u000eY";
      l[28] = "\u0019*,\bHH\u0018#9T\"7u6-C\u0018\u001aM7$VDp";
      l[29] = "\u0010y*\u001f=\u0011\u0011p?CWb\u0012\t5\u001fnNLp?Z2\u0012|";
      l[30] = "l2\u0017r'Azc\u000bzZL\u00023\u001av<C}%Kj4";
      l[31] = "M}GA+6\u001dd\u0016^B\u0007w#CP3%\rsZ\u0001,";
      l[32] = "\u0012?\u001dDo\u000e\u0004n\u0001L\u0012<|>\u0010@t\f\u0003(A\\|";
      l[33] = "pA;P\n=-\f{5/[)MyT\u0002&wQ|Im:(M#\rW5$Rw5";
      l[34] = "jmTTR><xT_h\u001e[}RX\f{ar^GXCjmTTR><xT_h";
      l[35] = "\u0016m^%aJP6Du\u0003Z*b_59\\\u0012cV e6F~^~i\u000eGwK\"\u0003";
      l[36] = "/\u001aY\u001cW7rW\u0019y`Qv\u0016\u001b\u0018_,(\n\u001e\u00050>j\u0016@\u001eV4k\u001bLy";
      l[37] = "\u0018puP~\u0006E=55|`A|7Tv\u001d\u001f`2I\u0019\u0001@|m\r#\u000eLc95";
      l[38] = "IQsf;(FH{zXxw\u0005 {iy\u0006\u0005&o(\u0018";
      l[39] = "\u000feo\u007fx\u007fR(/\u001a`\u0019\r\u007fw!m}Hm|%\u001f$G~juzbHq\"\u001a";
      l[40] = "z'S\u0002&>'j\u0013g\"X#+\u0011\u0006.%}7\u0014\u001bA9\"+K_{6.4\u001fg";
      l[41] = "KSh)B%\u0016\u001e(LhCIIpwW'\f[{s%";
      l[42] = "\\\u001d{(PC\u0007Evt48aAgfU\u0018\u001d\u0007<|\u0005z";
      l[43] = "Y\r\r>P\u0006\u0004@M[M`\u0000\u0001O:X\u001d^\u001dJ'7\f\u0006LA'\u000f\u001f\u0001\u0001\n[";
      l[44] = "l\b\u000fPl^<\u0011^O\u0005zVV\u000bAtM,\u0006\u0012\u0010k";
      l[45] = "&\u0006MI\bi`]W\u0019jm\u001aY_Y\u000bwf\u001f\u0004C[\u0015";
      l[46] = "lF\u00168!-1\u000bV]/Kl\u000e\u000e4*%)W\n6FrlS\u00031(75W\u0001]";
      l[47] = "~;e;d%#v%^RC{)h?a?=rro\u0003z66|9e'{v\u0019";
      l[48] = "\u0019\\V\"\u001btD\u0011\u0016G:\u0012@P\u0014&\u0013o\u001eL\u0011;|-\u001eR\u001b&\r-\u0018FZG";
      l[49] = "NEer`[\u0015A*;\u0006\u000fw\u0001jrt\u0000JZn==";
      l[50] = "U~']\u0010\u001aTw2\u0001zig\u000e8]CE\tw2\u0018\u001f\u00199";
      l[51] = "\u0016\u001ep\u0011\u000esM\u001a?Xh!/Z\u007f\u0011\u001a(\u0012\u0001{^S";
      l[52] = "d?\u0007\u0000\u007fU\"d\u001dP\u001dKX0\u0006\u0010'C`1\u000f\u0005{)4,\u0007[w\u00115%\u0012\u0007\u001d";
      l[53] = "\u0002)\u0010|\u0019\b_dP\u0019\u0011n\u00003\b\"\f\nE!\u0003&~";
      l[54] = "C3\u0014B\u0012]B:\u0001\u001ex.aC\u000bBA\u0002\u001f:\u0001\u0007\u001d^/";
      l[55] = "8Q\u000bF.\u0019e\u001cK#\u0005\u007f:K\u0013\u0018;\u001b\u007fY\u0018\u001cI";
      l[56] = "u2\u001etm[(\u007f^\u0011c=,>\\pe@r\"Ym\n\u0004=?\u0007vlYp\u007fb";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4], false, CPq.class.getClassLoader());
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            l[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  l[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1922882899828195L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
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
            l[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1922882899828195L, 0L);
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
                  l[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1922882899828195L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'm' && var8 != 'K' && var8 != 162 && var8 != 212) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 226) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 213) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/CPq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
