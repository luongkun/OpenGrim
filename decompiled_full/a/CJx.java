package a;

import com.mojang.blaze3d.systems.RenderPass;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

class CJx {
   private final List<T4> N;
   private final Runnable g;
   private int E;
   private boolean Q;
   private @Nullable RenderPass j;
   private @Nullable T4 f;
   private static final long a = odd.mr(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e;
   private static final Object[] h = new Object[8];
   private static final String[] i = new String[8];

   CJx(long var1) {
      var1 = a ^ var1;
      long var3 = var1 ^ 80278078578482L;
      super();
      this.N = new ArrayList<>();
      this.g = this::r;
   }

   T4 x(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/CJx.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 5648586317368808765
      // 15: lload 2
      // 16: invokedynamic ó (JJ)I bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifeq 6a
      // 23: getfield a/CJx.E I
      // 26: aload 0
      // 27: getfield a/CJx.N Ljava/util/List;
      // 2a: invokeinterface java/util/List.size ()I 1
      // 2f: if_icmpne 5d
      // 32: goto 3f
      // 35: ldc2_w 5648559173289981898
      // 38: lload 2
      // 39: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: getfield a/CJx.N Ljava/util/List;
      // 43: new a/T4
      // 46: dup
      // 47: invokespecial a/T4.<init> ()V
      // 4a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 4f: pop
      // 50: goto 5d
      // 53: ldc2_w 5648559173289981898
      // 56: lload 2
      // 57: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 0
      // 5e: getfield a/CJx.N Ljava/util/List;
      // 61: aload 0
      // 62: getfield a/CJx.E I
      // 65: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 6a: checkcast a/T4
      // 6d: areturn
      // try (16 -> 24): 25 a/Pl
      // try (19 -> 36): 37 a/Pl
   }

   void k(Object[] var1) {
      this.E++;
   }

   void a(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/CJx.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 18020145722124
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 19738488579035
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 58232479485163
      // 025: lxor
      // 026: lstore 8
      // 028: pop2
      // 029: ldc2_w 3255831155250978574
      // 02c: lload 2
      // 02d: invokedynamic ó (JJ)I bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: istore 10
      // 034: aload 0
      // 035: iload 10
      // 037: ifne 059
      // 03a: getfield a/CJx.Q Z
      // 03d: ifeq 058
      // 040: goto 04d
      // 043: ldc2_w 3255979563986736262
      // 046: lload 2
      // 047: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: return
      // 04e: ldc2_w 3255979563986736262
      // 051: lload 2
      // 052: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: aload 0
      // 059: sipush 2990
      // 05c: ldc2_w 3286306428364122299
      // 05f: lload 2
      // 060: lxor
      // 061: invokedynamic y (IJ)I bsm=a/CJx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: putfield a/CJx.Q Z
      // 069: bipush 0
      // 06a: istore 11
      // 06c: iload 11
      // 06e: aload 0
      // 06f: getfield a/CJx.E I
      // 072: if_icmpge 425
      // 075: aload 0
      // 076: getfield a/CJx.N Ljava/util/List;
      // 079: iload 11
      // 07b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 080: checkcast a/T4
      // 083: astore 12
      // 085: iload 10
      // 087: ifne 451
      // 08a: iload 10
      // 08c: lload 2
      // 08d: lconst_1
      // 08e: lcmp
      // 08f: iflt 0a1
      // 092: ifne 10f
      // 095: aload 12
      // 097: bipush 0
      // 098: anewarray 4
      // 09b: invokevirtual a/T4.a ([Ljava/lang/Object;)Ljava/util/Optional;
      // 09e: invokevirtual java/util/Optional.isEmpty ()Z
      // 0a1: ifeq 103
      // 0a4: goto 0b1
      // 0a7: ldc2_w 3255979563986736262
      // 0aa: lload 2
      // 0ab: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 12
      // 0b3: iload 10
      // 0b5: lload 2
      // 0b6: lconst_0
      // 0b7: lcmp
      // 0b8: ifle 106
      // 0bb: ifne 105
      // 0be: goto 0cb
      // 0c1: ldc2_w 3255979563986736262
      // 0c4: lload 2
      // 0c5: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: bipush 0
      // 0cc: anewarray 4
      // 0cf: invokevirtual a/T4.k ([Ljava/lang/Object;)La/tQ;
      // 0d2: invokevirtual a/tQ.Fx ()La/VX;
      // 0d5: invokestatic a/CJB.R (La/VX;)Z
      // 0d8: ifeq 103
      // 0db: goto 0e8
      // 0de: ldc2_w 3255979563986736262
      // 0e1: lload 2
      // 0e2: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: iinc 11 1
      // 0eb: iload 10
      // 0ed: lconst_0
      // 0ee: lload 2
      // 0ef: lcmp
      // 0f0: ifgt 06e
      // 0f3: ifeq 06c
      // 0f6: goto 103
      // 0f9: ldc2_w 3255979563986736262
      // 0fc: lload 2
      // 0fd: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: aload 12
      // 105: bipush 0
      // 106: anewarray 4
      // 109: invokevirtual a/T4.E ([Ljava/lang/Object;)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 10c: invokestatic a/jf.Q (Lcom/mojang/blaze3d/textures/GpuTextureView;)V
      // 10f: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 112: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 115: astore 13
      // 117: aload 13
      // 119: lload 4
      // 11b: invokedynamic get (J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/CJx.lambda$flush$0 (J)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 120: aload 12
      // 122: bipush 0
      // 123: anewarray 4
      // 126: invokevirtual a/T4.E ([Ljava/lang/Object;)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 129: aload 12
      // 12b: bipush 0
      // 12c: anewarray 4
      // 12f: invokevirtual a/T4.a ([Ljava/lang/Object;)Ljava/util/Optional;
      // 132: aload 12
      // 134: bipush 0
      // 135: anewarray 4
      // 138: invokevirtual a/T4.J ([Ljava/lang/Object;)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 13b: invokestatic java/util/OptionalDouble.empty ()Ljava/util/OptionalDouble;
      // 13e: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.createRenderPass (Ljava/util/function/Supplier;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/Optional;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalDouble;)Lcom/mojang/blaze3d/systems/RenderPass;
      // 141: astore 14
      // 143: invokestatic a/oR.q ()V
      // 146: aconst_null
      // 147: astore 15
      // 149: aconst_null
      // 14a: astore 16
      // 14c: aconst_null
      // 14d: astore 17
      // 14f: aconst_null
      // 150: astore 18
      // 152: aconst_null
      // 153: astore 19
      // 155: iload 11
      // 157: aload 0
      // 158: getfield a/CJx.E I
      // 15b: if_icmpge 3ce
      // 15e: aload 0
      // 15f: getfield a/CJx.N Ljava/util/List;
      // 162: iload 11
      // 164: iload 10
      // 166: ifne 07b
      // 169: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 16e: checkcast a/T4
      // 171: lconst_1
      // 172: lload 2
      // 173: lcmp
      // 174: ifgt 083
      // 177: astore 20
      // 179: aload 20
      // 17b: lconst_0
      // 17c: lload 2
      // 17d: lcmp
      // 17e: ifgt 1b5
      // 181: iload 10
      // 183: ifne 1b5
      // 186: bipush 0
      // 187: anewarray 4
      // 18a: invokevirtual a/T4.P ([Ljava/lang/Object;)Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 18d: aload 12
      // 18f: bipush 0
      // 190: anewarray 4
      // 193: invokevirtual a/T4.P ([Ljava/lang/Object;)Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 196: if_acmpne 3ce
      // 199: goto 1a6
      // 19c: ldc2_w 3255979563986736262
      // 19f: lload 2
      // 1a0: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: aload 20
      // 1a8: goto 1b5
      // 1ab: ldc2_w 3255979563986736262
      // 1ae: lload 2
      // 1af: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: iload 10
      // 1b7: lconst_0
      // 1b8: lload 2
      // 1b9: lcmp
      // 1ba: ifgt 1e2
      // 1bd: ifne 1e1
      // 1c0: aload 12
      // 1c2: if_acmpeq 206
      // 1c5: goto 1d2
      // 1c8: ldc2_w 3255979563986736262
      // 1cb: lload 2
      // 1cc: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: aload 20
      // 1d4: goto 1e1
      // 1d7: ldc2_w 3255979563986736262
      // 1da: lload 2
      // 1db: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: athrow
      // 1e1: bipush 0
      // 1e2: anewarray 4
      // 1e5: invokevirtual a/T4.a ([Ljava/lang/Object;)Ljava/util/Optional;
      // 1e8: invokevirtual java/util/Optional.isPresent ()Z
      // 1eb: lload 2
      // 1ec: lconst_0
      // 1ed: lcmp
      // 1ee: iflt 1f6
      // 1f1: ifeq 206
      // 1f4: iload 10
      // 1f6: ifeq 3ce
      // 1f9: goto 206
      // 1fc: ldc2_w 3255979563986736262
      // 1ff: lload 2
      // 200: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: athrow
      // 206: aload 15
      // 208: iload 10
      // 20a: ifne 266
      // 20d: goto 21a
      // 210: ldc2_w 3255979563986736262
      // 213: lload 2
      // 214: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: athrow
      // 21a: aload 20
      // 21c: bipush 0
      // 21d: anewarray 4
      // 220: invokevirtual a/T4.P ([Ljava/lang/Object;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 223: if_acmpeq 268
      // 226: goto 233
      // 229: ldc2_w 3255979563986736262
      // 22c: lload 2
      // 22d: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: athrow
      // 233: aload 20
      // 235: bipush 0
      // 236: anewarray 4
      // 239: invokevirtual a/T4.P ([Ljava/lang/Object;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 23c: invokestatic a/Ks.c (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V
      // 23f: aload 14
      // 241: aload 20
      // 243: bipush 0
      // 244: anewarray 4
      // 247: invokevirtual a/T4.P ([Ljava/lang/Object;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 24a: invokevirtual com/mojang/blaze3d/systems/RenderPass.setPipeline (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V
      // 24d: invokestatic a/oR.f ()V
      // 250: aload 20
      // 252: bipush 0
      // 253: anewarray 4
      // 256: invokevirtual a/T4.P ([Ljava/lang/Object;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 259: goto 266
      // 25c: ldc2_w 3255979563986736262
      // 25f: lload 2
      // 260: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: athrow
      // 266: astore 15
      // 268: aload 16
      // 26a: lconst_1
      // 26b: lload 2
      // 26c: lcmp
      // 26d: ifge 2ba
      // 270: iload 10
      // 272: ifne 2ba
      // 275: aload 20
      // 277: bipush 0
      // 278: anewarray 4
      // 27b: invokevirtual a/T4.Q ([Ljava/lang/Object;)La/Gg;
      // 27e: invokestatic java/util/Objects.equals (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 281: ifne 2b1
      // 284: goto 291
      // 287: ldc2_w 3255979563986736262
      // 28a: lload 2
      // 28b: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: athrow
      // 291: aload 14
      // 293: bipush 0
      // 294: aload 20
      // 296: bipush 0
      // 297: anewarray 4
      // 29a: invokevirtual a/T4.Q ([Ljava/lang/Object;)La/Gg;
      // 29d: invokevirtual a/Gg.eS ()Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 2a0: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.slice ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 2a3: invokevirtual com/mojang/blaze3d/systems/RenderPass.setVertexBuffer (ILcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 2a6: aload 20
      // 2a8: bipush 0
      // 2a9: anewarray 4
      // 2ac: invokevirtual a/T4.Q ([Ljava/lang/Object;)La/Gg;
      // 2af: astore 16
      // 2b1: aload 20
      // 2b3: bipush 0
      // 2b4: anewarray 4
      // 2b7: invokevirtual a/T4.o ([Ljava/lang/Object;)La/Gg;
      // 2ba: aload 17
      // 2bc: invokestatic java/util/Objects.equals (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 2bf: ifne 31e
      // 2c2: aload 14
      // 2c4: bipush 1
      // 2c5: aload 20
      // 2c7: iload 10
      // 2c9: lload 2
      // 2ca: lconst_1
      // 2cb: lcmp
      // 2cc: iflt 307
      // 2cf: ifne 306
      // 2d2: goto 2df
      // 2d5: ldc2_w 3255979563986736262
      // 2d8: lload 2
      // 2d9: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: athrow
      // 2df: bipush 0
      // 2e0: anewarray 4
      // 2e3: invokevirtual a/T4.o ([Ljava/lang/Object;)La/Gg;
      // 2e6: ifnonnull 304
      // 2e9: goto 2f6
      // 2ec: ldc2_w 3255979563986736262
      // 2ef: lload 2
      // 2f0: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: athrow
      // 2f6: aconst_null
      // 2f7: goto 310
      // 2fa: ldc2_w 3255979563986736262
      // 2fd: lload 2
      // 2fe: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: athrow
      // 304: aload 20
      // 306: bipush 0
      // 307: anewarray 4
      // 30a: invokevirtual a/T4.o ([Ljava/lang/Object;)La/Gg;
      // 30d: invokevirtual a/Gg.K ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 310: invokevirtual com/mojang/blaze3d/systems/RenderPass.setVertexBuffer (ILcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 313: aload 20
      // 315: bipush 0
      // 316: anewarray 4
      // 319: invokevirtual a/T4.o ([Ljava/lang/Object;)La/Gg;
      // 31c: astore 17
      // 31e: aload 18
      // 320: iload 10
      // 322: ifne 398
      // 325: aload 20
      // 327: bipush 0
      // 328: anewarray 4
      // 32b: invokevirtual a/T4.u ([Ljava/lang/Object;)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 32e: if_acmpne 36b
      // 331: goto 33e
      // 334: ldc2_w 3255979563986736262
      // 337: lload 2
      // 338: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: athrow
      // 33e: aload 19
      // 340: iload 10
      // 342: ifne 3a3
      // 345: goto 352
      // 348: ldc2_w 3255979563986736262
      // 34b: lload 2
      // 34c: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: athrow
      // 352: aload 20
      // 354: bipush 0
      // 355: anewarray 4
      // 358: invokevirtual a/T4.a ([Ljava/lang/Object;)Lcom/mojang/blaze3d/IndexType;
      // 35b: if_acmpeq 3a5
      // 35e: goto 36b
      // 361: ldc2_w 3255979563986736262
      // 364: lload 2
      // 365: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: athrow
      // 36b: aload 14
      // 36d: aload 20
      // 36f: bipush 0
      // 370: anewarray 4
      // 373: invokevirtual a/T4.u ([Ljava/lang/Object;)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 376: aload 20
      // 378: bipush 0
      // 379: anewarray 4
      // 37c: invokevirtual a/T4.a ([Ljava/lang/Object;)Lcom/mojang/blaze3d/IndexType;
      // 37f: invokevirtual com/mojang/blaze3d/systems/RenderPass.setIndexBuffer (Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/IndexType;)V
      // 382: aload 20
      // 384: bipush 0
      // 385: anewarray 4
      // 388: invokevirtual a/T4.u ([Ljava/lang/Object;)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 38b: goto 398
      // 38e: ldc2_w 3255979563986736262
      // 391: lload 2
      // 392: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: athrow
      // 398: astore 18
      // 39a: aload 20
      // 39c: bipush 0
      // 39d: anewarray 4
      // 3a0: invokevirtual a/T4.a ([Ljava/lang/Object;)Lcom/mojang/blaze3d/IndexType;
      // 3a3: astore 19
      // 3a5: aload 0
      // 3a6: aload 14
      // 3a8: lload 6
      // 3aa: aload 20
      // 3ac: bipush 3
      // 3ad: anewarray 4
      // 3b0: dup_x1
      // 3b1: swap
      // 3b2: bipush 2
      // 3b3: swap
      // 3b4: aastore
      // 3b5: dup_x2
      // 3b6: dup_x2
      // 3b7: pop
      // 3b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3bb: bipush 1
      // 3bc: swap
      // 3bd: aastore
      // 3be: dup_x1
      // 3bf: swap
      // 3c0: bipush 0
      // 3c1: swap
      // 3c2: aastore
      // 3c3: invokevirtual a/CJx.D ([Ljava/lang/Object;)V
      // 3c6: iload 10
      // 3c8: iinc 11 1
      // 3cb: ifeq 155
      // 3ce: lload 2
      // 3cf: lconst_0
      // 3d0: lcmp
      // 3d1: iflt 085
      // 3d4: aload 14
      // 3d6: iload 10
      // 3d8: ifne 3ed
      // 3db: ifnull 420
      // 3de: goto 3eb
      // 3e1: ldc2_w 3255979563986736262
      // 3e4: lload 2
      // 3e5: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: athrow
      // 3eb: aload 14
      // 3ed: invokevirtual com/mojang/blaze3d/systems/RenderPass.close ()V
      // 3f0: goto 420
      // 3f3: astore 15
      // 3f5: iload 10
      // 3f7: ifne 411
      // 3fa: aload 14
      // 3fc: ifnull 41d
      // 3ff: goto 40c
      // 402: ldc2_w 3255979563986736262
      // 405: lload 2
      // 406: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: athrow
      // 40c: aload 14
      // 40e: invokevirtual com/mojang/blaze3d/systems/RenderPass.close ()V
      // 411: goto 41d
      // 414: astore 16
      // 416: aload 15
      // 418: aload 16
      // 41a: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 41d: aload 15
      // 41f: athrow
      // 420: iload 10
      // 422: ifeq 06c
      // 425: aload 0
      // 426: lload 8
      // 428: bipush 1
      // 429: anewarray 4
      // 42c: dup_x2
      // 42d: dup_x2
      // 42e: pop
      // 42f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 432: bipush 0
      // 433: swap
      // 434: aastore
      // 435: invokevirtual a/CJx.X ([Ljava/lang/Object;)V
      // 438: ldc2_w -1795947868749673097
      // 43b: lload 2
      // 43c: lcmp
      // 43d: ifge 451
      // 440: aload 0
      // 441: sipush 16565
      // 444: ldc2_w 7134860269910827937
      // 447: lload 2
      // 448: lxor
      // 449: invokedynamic y (IJ)I bsm=a/CJx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44e: putfield a/CJx.Q Z
      // 451: goto 47d
      // 454: astore 21
      // 456: aload 0
      // 457: lload 8
      // 459: bipush 1
      // 45a: anewarray 4
      // 45d: dup_x2
      // 45e: dup_x2
      // 45f: pop
      // 460: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 463: bipush 0
      // 464: swap
      // 465: aastore
      // 466: invokevirtual a/CJx.X ([Ljava/lang/Object;)V
      // 469: aload 0
      // 46a: sipush 16565
      // 46d: ldc2_w 7134860269910827937
      // 470: lload 2
      // 471: lxor
      // 472: invokedynamic y (IJ)I bsm=a/CJx.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 477: putfield a/CJx.Q Z
      // 47a: aload 21
      // 47c: athrow
      // 47d: return
      // try (372 -> 396): 397 java/lang/Throwable
      // try (364 -> 377): 378 java/lang/Throwable
      // try (354 -> 367): 368 java/lang/Throwable
      // try (351 -> 359): 360 java/lang/Throwable
      // try (325 -> 336): 336 java/lang/Throwable
      // try (311 -> 329): 330 java/lang/Throwable
      // try (308 -> 320): 321 java/lang/Throwable
      // try (272 -> 285): 286 java/lang/Throwable
      // try (240 -> 266): 267 java/lang/Throwable
      // try (232 -> 245): 246 java/lang/Throwable
      // try (225 -> 235): 236 java/lang/Throwable
      // try (216 -> 227): 228 java/lang/Throwable
      // try (203 -> 211): 212 java/lang/Throwable
      // try (197 -> 205): 206 java/lang/Throwable
      // try (178 -> 192): 193 java/lang/Throwable
      // try (171 -> 186): 187 java/lang/Throwable
      // try (95 -> 113): 114 java/lang/Throwable
      // try (83 -> 101): 102 java/lang/Throwable
      // try (72 -> 90): 91 java/lang/Throwable
      // try (66 -> 78): 79 java/lang/Throwable
      // try (33 -> 41): 41 java/lang/Throwable
      // try (30 -> 35): 36 java/lang/Throwable
      // try (144 -> 434): 450 java/lang/Throwable
      // try (451 -> 455): 456 java/lang/Throwable
      // try (438 -> 442): 443 java/lang/Throwable
      // try (460 -> 462): 463 java/lang/Throwable
      // try (54 -> 471): 495 null
      // try (495 -> 496): 495 null
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   void X(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      int var10000 = b<"ó">(-4098922571842855869L, var2);
      int var5 = 0;
      int var4 = var10000;

      label36:
      while (var5 < this.E) {
         try {
            this.N.get(var5).s(new Object[0]);
         } catch (Pl var6) {
            throw b<"ó">(var6, -4098897626829242700L, var2);
         }

         do {
            try {
               if (var2 >= 1L) {
                  if (var4 == 0) {
                     return;
                  }

                  var5++;
               }

               if (var4 != 0) {
                  continue label36;
               }
            } catch (Pl var7) {
               throw b<"ó">(var7, -4098897626829242700L, var2);
            }
         } while (var2 <= 0L);
         break;
      }

      this.E = a<"y">(16565, 7134906770806262163L ^ var2);
   }

   private void D(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast a/T4
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/CJx.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 7506786242747439628
      // 1c: lload 3
      // 1d: invokedynamic ó (JJ)I bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: istore 6
      // 24: aload 2
      // 25: iload 6
      // 27: ifne 62
      // 2a: bipush 0
      // 2b: anewarray 4
      // 2e: invokevirtual a/T4.k ([Ljava/lang/Object;)La/tQ;
      // 31: invokevirtual a/tQ.Fx ()La/VX;
      // 34: invokestatic a/CJB.R (La/VX;)Z
      // 37: ifeq 52
      // 3a: goto 47
      // 3d: ldc2_w 7506919309528928644
      // 40: lload 3
      // 41: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: return
      // 48: ldc2_w 7506919309528928644
      // 4b: lload 3
      // 4c: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: aload 1
      // 54: bipush 0
      // 55: aaload
      // 56: checkcast com/mojang/blaze3d/systems/RenderPass
      // 59: putfield a/CJx.j Lcom/mojang/blaze3d/systems/RenderPass;
      // 5c: aload 0
      // 5d: aload 2
      // 5e: putfield a/CJx.f La/T4;
      // 61: aload 2
      // 62: bipush 0
      // 63: anewarray 4
      // 66: invokevirtual a/T4.k ([Ljava/lang/Object;)La/tQ;
      // 69: aload 0
      // 6a: getfield a/CJx.g Ljava/lang/Runnable;
      // 6d: invokevirtual a/tQ.Q (Ljava/lang/Runnable;)V
      // 70: aload 0
      // 71: aconst_null
      // 72: putfield a/CJx.j Lcom/mojang/blaze3d/systems/RenderPass;
      // 75: aload 0
      // 76: aconst_null
      // 77: putfield a/CJx.f La/T4;
      // 7a: goto 8c
      // 7d: astore 7
      // 7f: aload 0
      // 80: aconst_null
      // 81: putfield a/CJx.j Lcom/mojang/blaze3d/systems/RenderPass;
      // 84: aload 0
      // 85: aconst_null
      // 86: putfield a/CJx.f La/T4;
      // 89: aload 7
      // 8b: athrow
      // 8c: return
      // try (24 -> 36): 36 a/Pl
      // try (21 -> 30): 31 a/Pl
      // try (49 -> 56): 63 null
   }

   private void r(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJx.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w 129764084643155
      // 0b: lxor
      // 0c: lstore 3
      // 0d: pop2
      // 0e: aload 0
      // 0f: getfield a/CJx.j Lcom/mojang/blaze3d/systems/RenderPass;
      // 12: astore 6
      // 14: ldc2_w -4803473589722438136
      // 17: lload 1
      // 18: invokedynamic ó (JJ)I bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: aload 0
      // 1e: getfield a/CJx.f La/T4;
      // 21: astore 7
      // 23: istore 5
      // 25: lload 3
      // 26: aload 6
      // 28: aload 7
      // 2a: bipush 0
      // 2b: anewarray 4
      // 2e: invokevirtual a/T4.P ([Ljava/lang/Object;)Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 31: aload 7
      // 33: bipush 0
      // 34: anewarray 4
      // 37: invokevirtual a/T4.j ([Ljava/lang/Object;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 3a: aload 7
      // 3c: bipush 0
      // 3d: anewarray 4
      // 40: invokevirtual a/T4.H ([Ljava/lang/Object;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 43: bipush 5
      // 44: anewarray 4
      // 47: dup_x1
      // 48: swap
      // 49: bipush 4
      // 4a: swap
      // 4b: aastore
      // 4c: dup_x1
      // 4d: swap
      // 4e: bipush 3
      // 4f: swap
      // 50: aastore
      // 51: dup_x1
      // 52: swap
      // 53: bipush 2
      // 54: swap
      // 55: aastore
      // 56: dup_x1
      // 57: swap
      // 58: bipush 1
      // 59: swap
      // 5a: aastore
      // 5b: dup_x2
      // 5c: dup_x2
      // 5d: pop
      // 5e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 61: bipush 0
      // 62: swap
      // 63: aastore
      // 64: invokestatic a/C.E ([Ljava/lang/Object;)V
      // 67: aload 6
      // 69: aload 7
      // 6b: bipush 0
      // 6c: anewarray 4
      // 6f: invokevirtual a/T4.E ([Ljava/lang/Object;)Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 72: invokestatic a/GN.T (Lcom/mojang/blaze3d/systems/RenderPass;Lcom/mojang/blaze3d/textures/GpuTextureView;)Z
      // 75: ifne 83
      // 78: return
      // 79: ldc2_w -4803410298931198721
      // 7c: lload 1
      // 7d: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: aload 7
      // 85: iload 5
      // 87: lconst_1
      // 88: lload 1
      // 89: lcmp
      // 8a: ifgt b7
      // 8d: ifeq b6
      // 90: bipush 0
      // 91: anewarray 4
      // 94: invokevirtual a/T4.z ([Ljava/lang/Object;)Ljava/util/function/Consumer;
      // 97: ifnull c4
      // 9a: goto a7
      // 9d: ldc2_w -4803410298931198721
      // a0: lload 1
      // a1: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: athrow
      // a7: aload 7
      // a9: goto b6
      // ac: ldc2_w -4803410298931198721
      // af: lload 1
      // b0: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJx.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: bipush 0
      // b7: anewarray 4
      // ba: invokevirtual a/T4.z ([Ljava/lang/Object;)Ljava/util/function/Consumer;
      // bd: aload 6
      // bf: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // c4: aload 6
      // c6: aload 7
      // c8: bipush 0
      // c9: anewarray 4
      // cc: invokevirtual a/T4.H ([Ljava/lang/Object;)I
      // cf: aload 7
      // d1: bipush 0
      // d2: anewarray 4
      // d5: invokevirtual a/T4.t ([Ljava/lang/Object;)I
      // d8: bipush 0
      // d9: aload 7
      // db: bipush 0
      // dc: anewarray 4
      // df: invokevirtual a/T4.Q ([Ljava/lang/Object;)La/Gg;
      // e2: invokevirtual a/Gg.KN ()I
      // e5: bipush 0
      // e6: invokevirtual com/mojang/blaze3d/systems/RenderPass.drawIndexed (IIIII)V
      // e9: invokestatic a/oR.S ()V
      // ec: return
      // try (20 -> 72): 72 a/Pl
      // try (76 -> 87): 88 a/Pl
      // try (83 -> 93): 94 a/Pl
   }

   static {
      a();
      long var11 = a ^ 114203028363863L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("H[Q¼\u0019*àBÃéW²IQ(]".getBytes("ISO-8859-1"));
      String var19 = a(var15).intern();
      int var10001 = -1;
      b = var19;
      e = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "é½|C%TÊ¢\u008bnÖux\u0090\u0099:";
      int var5 = "é½|C%TÊ¢\u008bnÖux\u0090\u0099:".length();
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
         byte var22 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new ConcurrentHashMap();
   }

   private static Throwable a(Throwable var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20027;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CJx", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/CJx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 38;
         case 1 -> 20;
         case 2 -> 2;
         case 3 -> 33;
         case 4 -> 62;
         case 5 -> 1;
         case 6 -> 60;
         case 7 -> 12;
         case 8 -> 36;
         case 9 -> 59;
         case 10 -> 22;
         case 11 -> 29;
         case 12 -> 24;
         case 13 -> 61;
         case 14 -> 14;
         case 15 -> 54;
         case 16 -> 51;
         case 17 -> 39;
         case 18 -> 13;
         case 19 -> 42;
         case 20 -> 45;
         case 21 -> 40;
         case 22 -> 17;
         case 23 -> 21;
         case 24 -> 7;
         case 25 -> 48;
         case 26 -> 41;
         case 27 -> 0;
         case 28 -> 18;
         case 29 -> 32;
         case 30 -> 35;
         case 31 -> 47;
         case 32 -> 25;
         case 33 -> 44;
         case 34 -> 49;
         case 35 -> 8;
         case 36 -> 16;
         case 37 -> 57;
         case 38 -> 28;
         case 39 -> 53;
         case 40 -> 63;
         case 41 -> 3;
         case 42 -> 46;
         case 43 -> 9;
         case 44 -> 27;
         case 45 -> 34;
         case 46 -> 43;
         case 47 -> 10;
         case 48 -> 58;
         case 49 -> 23;
         case 50 -> 15;
         case 51 -> 31;
         case 52 -> 26;
         case 53 -> 5;
         case 54 -> 52;
         case 55 -> 37;
         case 56 -> 56;
         case 57 -> 19;
         case 58 -> 50;
         case 59 -> 11;
         case 60 -> 55;
         case 61 -> 30;
         case 62 -> 4;
         default -> 6;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "w#;A";
      h[1] = int.class;
      i[1] = "java/lang/Integer";
      h[2] = "-%\u0013sB";
      h[3] = "z\u00066\u0019(\u0002q\t'VR\u0006b\b7\u0019d\u0002u";
      h[4] = "Y>jNZbR1{\u0001;lY:\u007f[";
      h[5] = "\u0005\"C^\r\u001b\u0019 De_x\\iB\tFBZ5MZ<";
      h[6] = "?G$_3X#E#dX;f\f%\bx\u0001`P*[\u0002";
      h[7] = "\u00062DhTF[-V6eC?i\u001d.\u0005\u0016\u0002(B;Y*\u0005h_7Y\u0017D7Jke";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, CJx.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(327995215660324L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(327995215660324L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(327995215660324L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'E' && var8 != 'T' && var8 != 's' && var8 != 'a') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 243) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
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
         throw new RuntimeException("a/CJx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
