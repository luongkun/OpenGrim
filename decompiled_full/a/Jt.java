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
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.client.renderer.texture.AbstractTexture;
import org.jspecify.annotations.Nullable;

public class Jt {
   private static final Map<String, sL> q = new ConcurrentHashMap<>();
   private static final Map<String, sL> P = new ConcurrentHashMap<>();
   private static final AtomicLong c = new AtomicLong();
   private static final long a = odd.rr(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] d = new String[8];

   public static AbstractTexture d(String var0) {
      long var1 = a ^ 33297381272253L;
      long var3 = var1 ^ 42719493100898L;
      Object[] var10005 = new Object[]{null, q, 1, var0};
      var10005[0] = var3;
      return X(var10005);
   }

   public static AbstractTexture Z(String var0) {
      long var1 = a ^ 27778461076524L;
      long var3 = var1 ^ 37183208371187L;
      Object[] var10005 = new Object[]{null, P, 2, var0};
      var10005[0] = var3;
      return X(var10005);
   }

   public static R3 p(long var0, int var2, int var3) {
      long var4 = a ^ 5644476587345L;
      long var10001 = var4 ^ 92257294733667L;
      int var6 = (int)((var4 ^ 92257294733667L) >>> 32);
      int var7 = (int)((var4 ^ 92257294733667L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      return new R3(var2, var3, var6, var7, (short)var8, var2x -> ic.R(var2x, var0));
   }

   private static R3 s(Object[] var0) {
      R3 var1 = (R3)var0[0];
      var1.I(Dq.G());
      return var1;
   }

   public static R3 q(String var0, int var1, int var2) {
      long var3 = a ^ 103866903614428L;
      long var10001 = var3 ^ 9607903092718L;
      int var5 = (int)((var3 ^ 9607903092718L) >>> 32);
      int var6 = (int)((var3 ^ 9607903092718L) << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      return new R3(var1, var2, var5, var6, (short)var7, var1x -> ic.Z(var1x, var0));
   }

   public static R3 k(String var0, int var1, int var2, int var3) {
      long var4 = a ^ 13795134976576L;
      long var10001 = var4 ^ 99237507169906L;
      int var6 = (int)((var4 ^ 99237507169906L) >>> 32);
      int var7 = (int)((var4 ^ 99237507169906L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      R3 var9 = new R3(var2, var3, var6, var7, (short)var8, var2x -> ic.K(var2x, var0, var1));
      var9.I(Dq.N());
      return var9;
   }

   public static R3 y(long var0, int var2, int var3) {
      long var4 = a ^ 113994062530358L;
      long var10001 = var4 ^ 54319153466116L;
      int var6 = (int)((var4 ^ 54319153466116L) >>> 32);
      int var7 = (int)((var4 ^ 54319153466116L) << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      return new R3(var2, var3, var6, var7, (short)var8, var2x -> ic.U(var2x, var0));
   }

   public static R3 v(long var0, int var2, int var3, int var4) {
      long var5 = a ^ 108514211810125L;
      long var10001 = var5 ^ 57703041730431L;
      int var7 = (int)((var5 ^ 57703041730431L) >>> 32);
      int var8 = (int)((var5 ^ 57703041730431L) << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      R3 var10 = new R3(var3, var4, var7, var8, (short)var9, var3x -> {
         if (!LocalAnimations.upload(var3x, var0, var2)) {
            ic.D(var3x, var0, var2);
         }
      });
      var10.I(Dq.G());
      return var10;
   }

   public static void d() {
      long var0 = a ^ 123137851510689L;
      long var2 = var0 ^ 106647568865940L;
      c.incrementAndGet();
      Map var10001 = q;
      r(new Object[]{var2, var10001});
      var10001 = P;
      r(new Object[]{var2, var10001});
      dW.E();
      jN.D();
   }

   private static @Nullable AbstractTexture X(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/String
      // 007: astore 1
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 2
      // 012: dup
      // 013: bipush 1
      // 014: aaload
      // 015: checkcast java/util/Map
      // 018: astore 4
      // 01a: dup
      // 01b: bipush 2
      // 01c: aaload
      // 01d: checkcast java/lang/Integer
      // 020: invokevirtual java/lang/Integer.intValue ()I
      // 023: istore 5
      // 025: pop
      // 026: getstatic a/Jt.a J
      // 029: lload 2
      // 02a: lxor
      // 02b: lstore 2
      // 02c: lload 2
      // 02d: dup2
      // 02e: ldc2_w 15899953225344
      // 031: lxor
      // 032: lstore 6
      // 034: pop2
      // 035: getstatic a/Jt.c Ljava/util/concurrent/atomic/AtomicLong;
      // 038: invokevirtual java/util/concurrent/atomic/AtomicLong.get ()J
      // 03b: lstore 9
      // 03d: ldc2_w 4602388933949056389
      // 040: lload 2
      // 041: invokedynamic N (JJ)Z bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: aload 4
      // 048: aload 1
      // 049: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 04e: checkcast a/sL
      // 051: astore 11
      // 053: istore 8
      // 055: aload 11
      // 057: iload 8
      // 059: ifeq 06e
      // 05c: ifnull 0c9
      // 05f: goto 06c
      // 062: ldc2_w 4602199012951750031
      // 065: lload 2
      // 066: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 11
      // 06e: getfield a/sL.Pg J
      // 071: iload 8
      // 073: ifeq 0cf
      // 076: lload 9
      // 078: lcmp
      // 079: lload 2
      // 07a: lconst_1
      // 07b: lcmp
      // 07c: iflt 0cb
      // 07f: ifne 0c9
      // 082: goto 08f
      // 085: ldc2_w 4602199012951750031
      // 088: lload 2
      // 089: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 11
      // 091: iload 8
      // 093: ifeq 0c5
      // 096: goto 0a3
      // 099: ldc2_w 4602199012951750031
      // 09c: lload 2
      // 09d: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: getfield a/sL.Dt La/R3;
      // 0a6: ifnull 0c9
      // 0a9: goto 0b6
      // 0ac: ldc2_w 4602199012951750031
      // 0af: lload 2
      // 0b0: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: aload 11
      // 0b8: goto 0c5
      // 0bb: ldc2_w 4602199012951750031
      // 0be: lload 2
      // 0bf: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: getfield a/sL.Dt La/R3;
      // 0c8: areturn
      // 0c9: iload 5
      // 0cb: aload 1
      // 0cc: invokestatic a/da.W (ILjava/lang/String;)J
      // 0cf: lstore 12
      // 0d1: lload 12
      // 0d3: lconst_0
      // 0d4: lcmp
      // 0d5: ifne 0e4
      // 0d8: aconst_null
      // 0d9: areturn
      // 0da: ldc2_w 4602199012951750031
      // 0dd: lload 2
      // 0de: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: aload 4
      // 0e6: iload 5
      // 0e8: aload 1
      // 0e9: lload 12
      // 0eb: lload 9
      // 0ed: lload 6
      // 0ef: bipush 6
      // 0f1: anewarray 4
      // 0f4: dup_x2
      // 0f5: dup_x2
      // 0f6: pop
      // 0f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fa: bipush 5
      // 0fb: swap
      // 0fc: aastore
      // 0fd: dup_x2
      // 0fe: dup_x2
      // 0ff: pop
      // 100: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 103: bipush 4
      // 104: swap
      // 105: aastore
      // 106: dup_x2
      // 107: dup_x2
      // 108: pop
      // 109: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10c: bipush 3
      // 10d: swap
      // 10e: aastore
      // 10f: dup_x1
      // 110: swap
      // 111: bipush 2
      // 112: swap
      // 113: aastore
      // 114: dup_x1
      // 115: swap
      // 116: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 119: bipush 1
      // 11a: swap
      // 11b: aastore
      // 11c: dup_x1
      // 11d: swap
      // 11e: bipush 0
      // 11f: swap
      // 120: aastore
      // 121: invokestatic a/Jt.M ([Ljava/lang/Object;)Lnet/minecraft/client/renderer/texture/AbstractTexture;
      // 124: areturn
      // try (46 -> 50): 51 java/lang/RuntimeException
      // try (56 -> 66): 67 java/lang/RuntimeException
      // try (59 -> 74): 75 java/lang/RuntimeException
      // try (71 -> 81): 82 java/lang/RuntimeException
      // try (79 -> 87): 88 java/lang/RuntimeException
      // try (98 -> 104): 104 java/lang/RuntimeException
   }

   private static AbstractTexture M(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/String
      // 007: astore 1
      // 008: dup
      // 009: bipush 5
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 7
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/util/Map
      // 019: astore 2
      // 01a: dup
      // 01b: bipush 4
      // 01c: aaload
      // 01d: checkcast java/lang/Long
      // 020: invokevirtual java/lang/Long.longValue ()J
      // 023: lstore 5
      // 025: dup
      // 026: bipush 3
      // 027: aaload
      // 028: checkcast java/lang/Long
      // 02b: invokevirtual java/lang/Long.longValue ()J
      // 02e: lstore 3
      // 02f: pop
      // 030: getstatic a/Jt.a J
      // 033: lload 7
      // 035: lxor
      // 036: lstore 7
      // 038: lload 7
      // 03a: dup2
      // 03b: ldc2_w 105747865218413
      // 03e: lxor
      // 03f: dup2
      // 040: bipush 32
      // 042: lushr
      // 043: l2i
      // 044: istore 10
      // 046: dup2
      // 047: bipush 32
      // 049: lshl
      // 04a: bipush 48
      // 04c: lushr
      // 04d: l2i
      // 04e: istore 11
      // 050: dup2
      // 051: bipush 48
      // 053: lshl
      // 054: bipush 48
      // 056: lushr
      // 057: l2i
      // 058: istore 12
      // 05a: pop2
      // 05b: dup2
      // 05c: ldc2_w 102968178147620
      // 05f: lxor
      // 060: lstore 13
      // 062: pop2
      // 063: ldc2_w 8247172484408977448
      // 066: lload 7
      // 068: invokedynamic N (JJ)Z bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: lload 3
      // 06e: aload 0
      // 06f: bipush 1
      // 070: aaload
      // 071: checkcast java/lang/Integer
      // 074: invokevirtual java/lang/Integer.intValue ()I
      // 077: invokestatic a/da.y (JI)[I
      // 07a: astore 16
      // 07c: istore 15
      // 07e: aload 16
      // 080: iload 15
      // 082: ifeq 098
      // 085: ifnull 0e6
      // 088: goto 096
      // 08b: ldc2_w 8247045750686365730
      // 08e: lload 7
      // 090: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 16
      // 098: bipush 0
      // 099: lload 7
      // 09b: lconst_0
      // 09c: lcmp
      // 09d: ifle 0c8
      // 0a0: iload 15
      // 0a2: ifeq 0c8
      // 0a5: iaload
      // 0a6: ifle 0e6
      // 0a9: goto 0b7
      // 0ac: ldc2_w 8247045750686365730
      // 0af: lload 7
      // 0b1: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 16
      // 0b9: bipush 1
      // 0ba: goto 0c8
      // 0bd: ldc2_w 8247045750686365730
      // 0c0: lload 7
      // 0c2: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: iaload
      // 0c9: lconst_1
      // 0ca: lload 7
      // 0cc: lcmp
      // 0cd: ifgt 10c
      // 0d0: iload 15
      // 0d2: ifeq 10c
      // 0d5: ifgt 0f3
      // 0d8: goto 0e6
      // 0db: ldc2_w 8247045750686365730
      // 0de: lload 7
      // 0e0: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: aconst_null
      // 0e7: areturn
      // 0e8: ldc2_w 8247045750686365730
      // 0eb: lload 7
      // 0ed: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 0f6: iload 15
      // 0f8: ifeq 15b
      // 0fb: invokevirtual net/minecraft/client/Minecraft.isSameThread ()Z
      // 0fe: goto 10c
      // 101: ldc2_w 8247045750686365730
      // 104: lload 7
      // 106: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: ifeq 148
      // 10f: new a/R3
      // 112: dup
      // 113: aload 16
      // 115: bipush 0
      // 116: iaload
      // 117: aload 16
      // 119: bipush 1
      // 11a: iaload
      // 11b: lload 3
      // 11c: invokedynamic T (J)La/zn; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lcom/mojang/blaze3d/textures/GpuTexture;)V, a/Jt.lambda$build$0 (JLcom/mojang/blaze3d/textures/GpuTexture;)V, (Lcom/mojang/blaze3d/textures/GpuTexture;)V ]
      // 121: iload 10
      // 123: swap
      // 124: iload 11
      // 126: swap
      // 127: iload 12
      // 129: i2s
      // 12a: swap
      // 12b: invokespecial a/R3.<init> (IIIISLa/zn;)V
      // 12e: bipush 1
      // 12f: anewarray 4
      // 132: dup_x1
      // 133: swap
      // 134: bipush 0
      // 135: swap
      // 136: aastore
      // 137: invokestatic a/Jt.s ([Ljava/lang/Object;)La/R3;
      // 13a: goto 15e
      // 13d: ldc2_w 8247045750686365730
      // 140: lload 7
      // 142: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 14b: lload 13
      // 14d: aload 16
      // 14f: lload 3
      // 150: invokedynamic get (J[IJ)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/Jt.lambda$build$1 (J[IJ)La/R3;, ()La/R3; ]
      // 155: invokevirtual net/minecraft/client/Minecraft.submit (Ljava/util/function/Supplier;)Ljava/util/concurrent/CompletableFuture;
      // 158: invokevirtual java/util/concurrent/CompletableFuture.join ()Ljava/lang/Object;
      // 15b: checkcast a/R3
      // 15e: astore 17
      // 160: iload 15
      // 162: new a/sL
      // 165: dup
      // 166: lload 3
      // 167: aload 17
      // 169: lload 5
      // 16b: invokespecial a/sL.<init> (JLa/R3;J)V
      // 16e: astore 18
      // 170: aload 2
      // 171: aload 1
      // 172: aload 18
      // 174: invokeinterface java/util/Map.putIfAbsent (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 179: checkcast a/sL
      // 17c: astore 19
      // 17e: ifeq 1d5
      // 181: aload 19
      // 183: ifnull 1cb
      // 186: goto 194
      // 189: ldc2_w 8247045750686365730
      // 18c: lload 7
      // 18e: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: aload 19
      // 196: iload 15
      // 198: ifeq 1d4
      // 19b: goto 1a9
      // 19e: ldc2_w 8247045750686365730
      // 1a1: lload 7
      // 1a3: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: getfield a/sL.Pg J
      // 1ac: lload 5
      // 1ae: lcmp
      // 1af: ifne 1cb
      // 1b2: goto 1c0
      // 1b5: ldc2_w 8247045750686365730
      // 1b8: lload 7
      // 1ba: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: athrow
      // 1c0: aload 17
      // 1c2: invokevirtual a/R3.close ()V
      // 1c5: aload 19
      // 1c7: getfield a/sL.Dt La/R3;
      // 1ca: areturn
      // 1cb: aload 2
      // 1cc: aload 1
      // 1cd: aload 18
      // 1cf: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 1d4: pop
      // 1d5: aload 17
      // 1d7: areturn
      // 1d8: astore 17
      // 1da: aconst_null
      // 1db: areturn
      // try (197 -> 209): 210 java/lang/RuntimeException
      // try (190 -> 200): 201 java/lang/RuntimeException
      // try (189 -> 192): 193 java/lang/RuntimeException
      // try (134 -> 162): 162 java/lang/RuntimeException
      // try (125 -> 129): 130 java/lang/RuntimeException
      // try (113 -> 121): 121 java/lang/RuntimeException
      // try (106 -> 114): 115 java/lang/RuntimeException
      // try (92 -> 101): 102 java/lang/RuntimeException
      // try (85 -> 94): 95 java/lang/RuntimeException
      // try (75 -> 79): 80 java/lang/RuntimeException
      // try (125 -> 218): 226 java/lang/RuntimeException
      // try (219 -> 225): 226 java/lang/RuntimeException
   }

   private static void r(Object[] param0) {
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
      // 0e: checkcast java/util/Map
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/Jt.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w -7695381121516235156
      // 1c: lload 1
      // 1d: invokedynamic N (JJ)Z bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 3
      // 23: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 28: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 2d: astore 5
      // 2f: istore 4
      // 31: aload 5
      // 33: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 38: ifeq d1
      // 3b: aload 5
      // 3d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 42: checkcast a/sL
      // 45: astore 6
      // 47: lconst_1
      // 48: lload 1
      // 49: lcmp
      // 4a: ifge 52
      // 4d: iload 4
      // 4f: ifne dd
      // 52: aload 6
      // 54: lconst_1
      // 55: lload 1
      // 56: lcmp
      // 57: ifgt 96
      // 5a: iload 4
      // 5c: ifne 96
      // 5f: goto 6c
      // 62: ldc2_w -7695389471355183259
      // 65: lload 1
      // 66: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: getfield a/sL.Dt La/R3;
      // 6f: ifnull 94
      // 72: goto 7f
      // 75: ldc2_w -7695389471355183259
      // 78: lload 1
      // 79: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: aload 6
      // 81: getfield a/sL.Dt La/R3;
      // 84: invokevirtual a/R3.close ()V
      // 87: goto 94
      // 8a: ldc2_w -7695389471355183259
      // 8d: lload 1
      // 8e: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: aload 6
      // 96: getfield a/sL.Pn J
      // 99: iload 4
      // 9b: ifne c8
      // 9e: lconst_0
      // 9f: lcmp
      // a0: lload 1
      // a1: lconst_1
      // a2: lcmp
      // a3: iflt ce
      // a6: ifeq cc
      // a9: goto b6
      // ac: ldc2_w -7695389471355183259
      // af: lload 1
      // b0: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: aload 6
      // b8: getfield a/sL.Pn J
      // bb: goto c8
      // be: ldc2_w -7695389471355183259
      // c1: lload 1
      // c2: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/Jt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: athrow
      // c8: invokestatic a/da.l (J)Z
      // cb: pop
      // cc: iload 4
      // ce: ifeq 31
      // d1: lload 1
      // d2: lconst_0
      // d3: lcmp
      // d4: ifle dd
      // d7: aload 3
      // d8: invokeinterface java/util/Map.clear ()V 1
      // dd: return
      // try (36 -> 45): 46 java/lang/RuntimeException
      // try (38 -> 52): 53 java/lang/RuntimeException
      // try (50 -> 60): 61 java/lang/RuntimeException
      // try (66 -> 76): 77 java/lang/RuntimeException
      // try (69 -> 83): 84 java/lang/RuntimeException
   }

   static {
      a();
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 15;
         case 1 -> 21;
         case 2 -> 56;
         case 3 -> 63;
         case 4 -> 35;
         case 5 -> 36;
         case 6 -> 62;
         case 7 -> 14;
         case 8 -> 61;
         case 9 -> 54;
         case 10 -> 48;
         case 11 -> 44;
         case 12 -> 24;
         case 13 -> 38;
         case 14 -> 19;
         case 15 -> 58;
         case 16 -> 26;
         case 17 -> 59;
         case 18 -> 17;
         case 19 -> 60;
         case 20 -> 27;
         case 21 -> 20;
         case 22 -> 25;
         case 23 -> 3;
         case 24 -> 4;
         case 25 -> 37;
         case 26 -> 9;
         case 27 -> 0;
         case 28 -> 10;
         case 29 -> 8;
         case 30 -> 5;
         case 31 -> 12;
         case 32 -> 13;
         case 33 -> 40;
         case 34 -> 30;
         case 35 -> 11;
         case 36 -> 32;
         case 37 -> 28;
         case 38 -> 16;
         case 39 -> 18;
         case 40 -> 47;
         case 41 -> 33;
         case 42 -> 31;
         case 43 -> 52;
         case 44 -> 34;
         case 45 -> 57;
         case 46 -> 22;
         case 47 -> 53;
         case 48 -> 39;
         case 49 -> 6;
         case 50 -> 2;
         case 51 -> 50;
         case 52 -> 29;
         case 53 -> 51;
         case 54 -> 42;
         case 55 -> 41;
         case 56 -> 7;
         case 57 -> 49;
         case 58 -> 46;
         case 59 -> 55;
         case 60 -> 43;
         case 61 -> 23;
         case 62 -> 45;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "\u0012\u0001;1";
      b[1] = boolean.class;
      d[1] = "java/lang/Boolean";
      b[2] = "\f#@d";
      b[3] = "6P\u000b!\u0001\u0002=_\u001an}\u001b2E\u0014-J+$R\u00180[\u00073_";
      b[4] = "\r\t\u0001_\u0000\u0000\u0006\u0006\u0010\u0010a\u000e\r\r\u0014J";
      b[5] = "f1Vv~q&$Bc\u0002'_rIa}(`.\u001exhNe/Tddq9xMq\u0002";
      b[6] = "< \u0010f\u000f8my\u000e[\rF8r\u001c0\b~?v\u0011bs";
      b[7] = "Gkr}yE\u00162l@Z;C9~+~\u0003D=sy\u0005";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Jt.class.getClassLoader());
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

      String var6 = d[var4];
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
            var12 = b(316313078799994L, 0L);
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

      String var6 = d[var4];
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
            var23 = b(316313078799994L, 0L);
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
            var23 = b(316313078799994L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 211 && var8 != 204 && var8 != 'H' && var8 != 210) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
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
         throw new RuntimeException("a/Jt" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
