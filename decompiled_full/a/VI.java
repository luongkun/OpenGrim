package a;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class VI {
   private static final Map<RenderPipeline, String> z;
   private static final long a = odd.Os(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[7];
   private static final String[] d = new String[7];

   public static void F(RenderPipeline var0, RenderTarget var1, Consumer<RenderPass> var2) {
      long var3 = a ^ 102098881066005L;
      long var5 = var3 ^ 133932394379164L;
      GpuTextureView var10002 = C.l(var1);
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, 1.0F, var2};
      var10011[7] = 1.0F;
      var10011[6] = 0.0F;
      var10011[5] = 0.0F;
      var10011[4] = false;
      var10011[3] = var5;
      var10011[2] = var10002;
      var10011[1] = var1;
      var10011[0] = var0;
      H(var10011);
   }

   public static void K(RenderPipeline var0, RenderTarget var1, int var2, int var3, Consumer<RenderPass> var4) {
      long var5 = a ^ 122819420364062L;
      long var7 = var5 ^ 82051872054935L;
      GpuTextureView var10002 = C.l(var1);
      float var10006 = 1.0F - (float)var1.height / var3;
      float var10007 = (float)var1.width / var2;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, 1.0F, var4};
      var10011[7] = var10007;
      var10011[6] = var10006;
      var10011[5] = 0.0F;
      var10011[4] = false;
      var10011[3] = var7;
      var10011[2] = var10002;
      var10011[1] = var1;
      var10011[0] = var0;
      H(var10011);
   }

   public static void J(RenderPipeline var0, GpuTextureView var1, Consumer<RenderPass> var2) {
      long var3 = a ^ 96948132739916L;
      long var5 = var3 ^ 137680818059461L;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, 1.0F, var2};
      var10011[7] = 1.0F;
      var10011[6] = 0.0F;
      var10011[5] = 0.0F;
      var10011[4] = false;
      var10011[3] = var5;
      var10011[2] = var1;
      var10011[1] = null;
      var10011[0] = var0;
      H(var10011);
   }

   public static void Q(RenderPipeline var0, GpuTextureView var1, float var2, float var3, float var4, float var5, Consumer<RenderPass> var6) {
      long var7 = a ^ 135900730068522L;
      long var9 = var7 ^ 103963810483619L;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, var5, var6};
      var10011[7] = var4;
      var10011[6] = var3;
      var10011[5] = var2;
      var10011[4] = true;
      var10011[3] = var9;
      var10011[2] = var1;
      var10011[1] = null;
      var10011[0] = var0;
      H(var10011);
   }

   private static void H(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 5
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 7
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 012: astore 5
      // 014: dup
      // 015: bipush 9
      // 017: aaload
      // 018: checkcast java/util/function/Consumer
      // 01b: astore 9
      // 01d: dup
      // 01e: bipush 1
      // 01f: aaload
      // 020: checkcast com/mojang/blaze3d/pipeline/RenderTarget
      // 023: astore 1
      // 024: dup
      // 025: bipush 8
      // 027: aaload
      // 028: checkcast java/lang/Float
      // 02b: invokevirtual java/lang/Float.floatValue ()F
      // 02e: fstore 8
      // 030: dup
      // 031: bipush 7
      // 033: aaload
      // 034: checkcast java/lang/Float
      // 037: invokevirtual java/lang/Float.floatValue ()F
      // 03a: fstore 4
      // 03c: dup
      // 03d: bipush 3
      // 03e: aaload
      // 03f: checkcast java/lang/Long
      // 042: invokevirtual java/lang/Long.longValue ()J
      // 045: lstore 2
      // 046: dup
      // 047: bipush 6
      // 049: aaload
      // 04a: checkcast java/lang/Float
      // 04d: invokevirtual java/lang/Float.floatValue ()F
      // 050: fstore 10
      // 052: dup
      // 053: bipush 4
      // 054: aaload
      // 055: checkcast java/lang/Boolean
      // 058: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 05b: istore 11
      // 05d: dup
      // 05e: bipush 0
      // 05f: aaload
      // 060: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 063: astore 6
      // 065: pop
      // 066: getstatic a/VI.a J
      // 069: lload 2
      // 06a: lxor
      // 06b: lstore 2
      // 06c: lload 2
      // 06d: dup2
      // 06e: ldc2_w 9648750412188
      // 071: lxor
      // 072: lstore 12
      // 074: dup2
      // 075: ldc2_w 15664192414710
      // 078: lxor
      // 079: lstore 14
      // 07b: dup2
      // 07c: ldc2_w 4663726602567
      // 07f: lxor
      // 080: lstore 16
      // 082: pop2
      // 083: ldc2_w -4357028610443556198
      // 086: lload 2
      // 087: invokedynamic ê (JJ)Z bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: istore 18
      // 08e: fload 7
      // 090: fconst_0
      // 091: fcmpl
      // 092: iload 18
      // 094: ifeq 216
      // 097: ifne 20e
      // 09a: goto 0a7
      // 09d: ldc2_w -4357150513286946718
      // 0a0: lload 2
      // 0a1: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: fload 10
      // 0a9: fconst_0
      // 0aa: fcmpl
      // 0ab: iload 18
      // 0ad: ifeq 216
      // 0b0: goto 0bd
      // 0b3: ldc2_w -4357150513286946718
      // 0b6: lload 2
      // 0b7: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: ifne 20e
      // 0c0: goto 0cd
      // 0c3: ldc2_w -4357150513286946718
      // 0c6: lload 2
      // 0c7: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: fload 4
      // 0cf: fconst_1
      // 0d0: fcmpl
      // 0d1: iload 18
      // 0d3: ifeq 216
      // 0d6: goto 0e3
      // 0d9: ldc2_w -4357150513286946718
      // 0dc: lload 2
      // 0dd: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: ifne 20e
      // 0e6: goto 0f3
      // 0e9: ldc2_w -4357150513286946718
      // 0ec: lload 2
      // 0ed: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: fload 8
      // 0f5: fconst_1
      // 0f6: fcmpl
      // 0f7: iload 18
      // 0f9: ifeq 216
      // 0fc: goto 109
      // 0ff: ldc2_w -4357150513286946718
      // 102: lload 2
      // 103: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: ifne 20e
      // 10c: goto 119
      // 10f: ldc2_w -4357150513286946718
      // 112: lload 2
      // 113: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: invokestatic a/G6.y ()La/nW;
      // 11c: astore 19
      // 11e: aload 19
      // 120: invokevirtual a/nW.sY ()F
      // 123: fconst_0
      // 124: fcmpl
      // 125: iload 18
      // 127: ifeq 152
      // 12a: ifle 14c
      // 12d: goto 13a
      // 130: ldc2_w -4357150513286946718
      // 133: lload 2
      // 134: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: aload 19
      // 13c: invokevirtual a/nW.sY ()F
      // 13f: goto 153
      // 142: ldc2_w -4357150513286946718
      // 145: lload 2
      // 146: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: aload 5
      // 14e: bipush 0
      // 14f: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.getWidth (I)I
      // 152: i2f
      // 153: fstore 20
      // 155: aload 19
      // 157: invokevirtual a/nW.s8 ()F
      // 15a: fconst_0
      // 15b: fcmpl
      // 15c: iload 18
      // 15e: ifeq 189
      // 161: ifle 183
      // 164: goto 171
      // 167: ldc2_w -4357150513286946718
      // 16a: lload 2
      // 16b: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: aload 19
      // 173: invokevirtual a/nW.s8 ()F
      // 176: goto 18a
      // 179: ldc2_w -4357150513286946718
      // 17c: lload 2
      // 17d: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: aload 5
      // 185: bipush 0
      // 186: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.getHeight (I)I
      // 189: i2f
      // 18a: fstore 21
      // 18c: lconst_0
      // 18d: lload 2
      // 18e: lcmp
      // 18f: ifgt 1e5
      // 192: iload 18
      // 194: ifeq 1e5
      // 197: aload 1
      // 198: ifnull 1ea
      // 19b: goto 1a8
      // 19e: ldc2_w -4357150513286946718
      // 1a1: lload 2
      // 1a2: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: athrow
      // 1a8: aload 6
      // 1aa: aload 1
      // 1ab: aload 6
      // 1ad: fload 20
      // 1af: fload 21
      // 1b1: iload 11
      // 1b3: aload 9
      // 1b5: invokedynamic run (Lcom/mojang/blaze3d/pipeline/RenderTarget;Lcom/mojang/blaze3d/pipeline/RenderPipeline;FFZLjava/util/function/Consumer;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/VI.lambda$drawTextured$0 (Lcom/mojang/blaze3d/pipeline/RenderTarget;Lcom/mojang/blaze3d/pipeline/RenderPipeline;FFZLjava/util/function/Consumer;)V, ()V ]
      // 1ba: lload 14
      // 1bc: dup2_x1
      // 1bd: pop2
      // 1be: bipush 3
      // 1bf: anewarray 4
      // 1c2: dup_x1
      // 1c3: swap
      // 1c4: bipush 2
      // 1c5: swap
      // 1c6: aastore
      // 1c7: dup_x2
      // 1c8: dup_x2
      // 1c9: pop
      // 1ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cd: bipush 1
      // 1ce: swap
      // 1cf: aastore
      // 1d0: dup_x1
      // 1d1: swap
      // 1d2: bipush 0
      // 1d3: swap
      // 1d4: aastore
      // 1d5: invokestatic a/VI.d ([Ljava/lang/Object;)V
      // 1d8: goto 1e5
      // 1db: ldc2_w -4357150513286946718
      // 1de: lload 2
      // 1df: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: athrow
      // 1e5: iload 18
      // 1e7: ifne 20d
      // 1ea: aload 6
      // 1ec: lload 12
      // 1ee: aload 5
      // 1f0: fload 20
      // 1f2: fload 21
      // 1f4: iload 11
      // 1f6: aload 9
      // 1f8: invokedynamic run (Lcom/mojang/blaze3d/pipeline/RenderPipeline;JLcom/mojang/blaze3d/textures/GpuTextureView;FFZLjava/util/function/Consumer;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/VI.lambda$drawTextured$1 (Lcom/mojang/blaze3d/pipeline/RenderPipeline;JLcom/mojang/blaze3d/textures/GpuTextureView;FFZLjava/util/function/Consumer;)V, ()V ]
      // 1fd: invokestatic a/CJB.R (Ljava/lang/Runnable;)V
      // 200: goto 20d
      // 203: ldc2_w -4357150513286946718
      // 206: lload 2
      // 207: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: athrow
      // 20d: return
      // 20e: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_TEX Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 211: invokevirtual com/mojang/blaze3d/vertex/VertexFormat.getVertexSize ()I
      // 214: bipush 4
      // 215: imul
      // 216: invokestatic a/s9.B (I)La/ir;
      // 219: astore 19
      // 21b: new com/mojang/blaze3d/vertex/BufferBuilder
      // 21e: dup
      // 21f: aload 19
      // 221: invokevirtual a/ir.j ()Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;
      // 224: getstatic com/mojang/blaze3d/PrimitiveTopology.QUADS Lcom/mojang/blaze3d/PrimitiveTopology;
      // 227: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_TEX Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 22a: invokespecial com/mojang/blaze3d/vertex/BufferBuilder.<init> (Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;Lcom/mojang/blaze3d/PrimitiveTopology;Lcom/mojang/blaze3d/vertex/VertexFormat;)V
      // 22d: astore 20
      // 22f: invokestatic a/G6.y ()La/nW;
      // 232: astore 21
      // 234: aload 21
      // 236: invokevirtual a/nW.sY ()F
      // 239: fconst_0
      // 23a: fcmpl
      // 23b: iload 18
      // 23d: ifeq 268
      // 240: ifle 262
      // 243: goto 250
      // 246: ldc2_w -4357150513286946718
      // 249: lload 2
      // 24a: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: athrow
      // 250: aload 21
      // 252: invokevirtual a/nW.sY ()F
      // 255: goto 269
      // 258: ldc2_w -4357150513286946718
      // 25b: lload 2
      // 25c: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: athrow
      // 262: aload 5
      // 264: bipush 0
      // 265: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.getWidth (I)I
      // 268: i2f
      // 269: fstore 22
      // 26b: aload 21
      // 26d: invokevirtual a/nW.s8 ()F
      // 270: fconst_0
      // 271: fcmpl
      // 272: iload 18
      // 274: ifeq 29f
      // 277: ifle 299
      // 27a: goto 287
      // 27d: ldc2_w -4357150513286946718
      // 280: lload 2
      // 281: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: athrow
      // 287: aload 21
      // 289: invokevirtual a/nW.s8 ()F
      // 28c: goto 2a0
      // 28f: ldc2_w -4357150513286946718
      // 292: lload 2
      // 293: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: athrow
      // 299: aload 5
      // 29b: bipush 0
      // 29c: invokevirtual com/mojang/blaze3d/textures/GpuTextureView.getHeight (I)I
      // 29f: i2f
      // 2a0: fstore 23
      // 2a2: iload 11
      // 2a4: ifeq 2b6
      // 2a7: fload 23
      // 2a9: goto 2b7
      // 2ac: ldc2_w -4357150513286946718
      // 2af: lload 2
      // 2b0: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: athrow
      // 2b6: fconst_0
      // 2b7: fstore 24
      // 2b9: iload 11
      // 2bb: ifeq 2cc
      // 2be: fconst_0
      // 2bf: goto 2ce
      // 2c2: ldc2_w -4357150513286946718
      // 2c5: lload 2
      // 2c6: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: athrow
      // 2cc: fload 23
      // 2ce: fstore 25
      // 2d0: aload 20
      // 2d2: fconst_0
      // 2d3: fload 24
      // 2d5: fconst_0
      // 2d6: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.addVertex (FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;
      // 2d9: fload 7
      // 2db: fload 8
      // 2dd: invokeinterface com/mojang/blaze3d/vertex/VertexConsumer.setUv (FF)Lcom/mojang/blaze3d/vertex/VertexConsumer; 3
      // 2e2: pop
      // 2e3: aload 20
      // 2e5: fconst_0
      // 2e6: fload 25
      // 2e8: fconst_0
      // 2e9: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.addVertex (FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;
      // 2ec: fload 7
      // 2ee: fload 10
      // 2f0: invokeinterface com/mojang/blaze3d/vertex/VertexConsumer.setUv (FF)Lcom/mojang/blaze3d/vertex/VertexConsumer; 3
      // 2f5: pop
      // 2f6: aload 20
      // 2f8: fload 22
      // 2fa: fload 25
      // 2fc: fconst_0
      // 2fd: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.addVertex (FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;
      // 300: fload 4
      // 302: fload 10
      // 304: invokeinterface com/mojang/blaze3d/vertex/VertexConsumer.setUv (FF)Lcom/mojang/blaze3d/vertex/VertexConsumer; 3
      // 309: pop
      // 30a: aload 20
      // 30c: fload 22
      // 30e: fload 24
      // 310: fconst_0
      // 311: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.addVertex (FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;
      // 314: fload 4
      // 316: fload 8
      // 318: invokeinterface com/mojang/blaze3d/vertex/VertexConsumer.setUv (FF)Lcom/mojang/blaze3d/vertex/VertexConsumer; 3
      // 31d: pop
      // 31e: aload 20
      // 320: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.build ()Lcom/mojang/blaze3d/vertex/MeshData;
      // 323: astore 26
      // 325: aload 26
      // 327: lconst_1
      // 328: lload 2
      // 329: lcmp
      // 32a: ifge 3b2
      // 32d: iload 18
      // 32f: ifeq 3b2
      // 332: ifnull 3b0
      // 335: goto 342
      // 338: ldc2_w -4357150513286946718
      // 33b: lload 2
      // 33c: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: athrow
      // 342: aload 1
      // 343: ifnull 391
      // 346: goto 353
      // 349: ldc2_w -4357150513286946718
      // 34c: lload 2
      // 34d: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: athrow
      // 353: aload 6
      // 355: aload 1
      // 356: aload 6
      // 358: aload 26
      // 35a: aload 9
      // 35c: invokedynamic run (Lcom/mojang/blaze3d/pipeline/RenderTarget;Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/vertex/MeshData;Ljava/util/function/Consumer;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/VI.lambda$drawTextured$3 (Lcom/mojang/blaze3d/pipeline/RenderTarget;Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/vertex/MeshData;Ljava/util/function/Consumer;)V, ()V ]
      // 361: lload 14
      // 363: dup2_x1
      // 364: pop2
      // 365: bipush 3
      // 366: anewarray 4
      // 369: dup_x1
      // 36a: swap
      // 36b: bipush 2
      // 36c: swap
      // 36d: aastore
      // 36e: dup_x2
      // 36f: dup_x2
      // 370: pop
      // 371: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 374: bipush 1
      // 375: swap
      // 376: aastore
      // 377: dup_x1
      // 378: swap
      // 379: bipush 0
      // 37a: swap
      // 37b: aastore
      // 37c: invokestatic a/VI.d ([Ljava/lang/Object;)V
      // 37f: iload 18
      // 381: ifne 3b0
      // 384: goto 391
      // 387: ldc2_w -4357150513286946718
      // 38a: lload 2
      // 38b: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: athrow
      // 391: lload 16
      // 393: aload 6
      // 395: aload 5
      // 397: aload 26
      // 399: aload 9
      // 39b: invokedynamic run (JLcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/textures/GpuTextureView;Lcom/mojang/blaze3d/vertex/MeshData;Ljava/util/function/Consumer;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/VI.lambda$drawTextured$4 (JLcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/textures/GpuTextureView;Lcom/mojang/blaze3d/vertex/MeshData;Ljava/util/function/Consumer;)V, ()V ]
      // 3a0: invokestatic a/CJB.R (Ljava/lang/Runnable;)V
      // 3a3: goto 3b0
      // 3a6: ldc2_w -4357150513286946718
      // 3a9: lload 2
      // 3aa: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3af: athrow
      // 3b0: aload 26
      // 3b2: iload 18
      // 3b4: ifeq 3c9
      // 3b7: ifnull 3fc
      // 3ba: goto 3c7
      // 3bd: ldc2_w -4357150513286946718
      // 3c0: lload 2
      // 3c1: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: athrow
      // 3c7: aload 26
      // 3c9: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 3cc: goto 3fc
      // 3cf: astore 27
      // 3d1: iload 18
      // 3d3: ifeq 3ed
      // 3d6: aload 26
      // 3d8: ifnull 3f9
      // 3db: goto 3e8
      // 3de: ldc2_w -4357150513286946718
      // 3e1: lload 2
      // 3e2: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: athrow
      // 3e8: aload 26
      // 3ea: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // 3ed: goto 3f9
      // 3f0: astore 28
      // 3f2: aload 27
      // 3f4: aload 28
      // 3f6: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 3f9: aload 27
      // 3fb: athrow
      // 3fc: aload 19
      // 3fe: iload 18
      // 400: ifeq 415
      // 403: ifnull 448
      // 406: goto 413
      // 409: ldc2_w -4357150513286946718
      // 40c: lload 2
      // 40d: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 412: athrow
      // 413: aload 19
      // 415: invokevirtual a/ir.close ()V
      // 418: goto 448
      // 41b: astore 20
      // 41d: iload 18
      // 41f: ifeq 439
      // 422: aload 19
      // 424: ifnull 445
      // 427: goto 434
      // 42a: ldc2_w -4357150513286946718
      // 42d: lload 2
      // 42e: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/VI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 433: athrow
      // 434: aload 19
      // 436: invokevirtual a/ir.close ()V
      // 439: goto 445
      // 43c: astore 21
      // 43e: aload 20
      // 440: aload 21
      // 442: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 445: aload 20
      // 447: athrow
      // 448: return
      // try (398 -> 441): 442 java/lang/Throwable
      // try (391 -> 429): 430 java/lang/Throwable
      // try (385 -> 393): 394 java/lang/Throwable
      // try (378 -> 386): 387 java/lang/Throwable
      // try (329 -> 333): 333 java/lang/Throwable
      // try (319 -> 323): 323 java/lang/Throwable
      // try (301 -> 310): 310 java/lang/Throwable
      // try (295 -> 302): 303 java/lang/Throwable
      // try (277 -> 286): 286 java/lang/Throwable
      // try (271 -> 278): 279 java/lang/Throwable
      // try (238 -> 249): 250 java/lang/Throwable
      // try (195 -> 233): 234 java/lang/Throwable
      // try (193 -> 197): 198 java/lang/Throwable
      // try (171 -> 180): 180 java/lang/Throwable
      // try (165 -> 172): 173 java/lang/Throwable
      // try (147 -> 156): 156 java/lang/Throwable
      // try (141 -> 148): 149 java/lang/Throwable
      // try (123 -> 134): 135 java/lang/Throwable
      // try (117 -> 128): 129 java/lang/Throwable
      // try (107 -> 118): 119 java/lang/Throwable
      // try (101 -> 112): 113 java/lang/Throwable
      // try (91 -> 102): 103 java/lang/Throwable
      // try (85 -> 96): 97 java/lang/Throwable
      // try (80 -> 86): 87 java/lang/Throwable
      // try (378 -> 446): 458 java/lang/Throwable
      // try (459 -> 463): 464 java/lang/Throwable
      // try (447 -> 450): 451 java/lang/Throwable
      // try (468 -> 470): 471 java/lang/Throwable
      // try (261 -> 477): 489 java/lang/Throwable
      // try (490 -> 494): 495 java/lang/Throwable
      // try (477 -> 481): 482 java/lang/Throwable
      // try (499 -> 501): 502 java/lang/Throwable
   }

   public static void q(RenderPipeline var0, RenderTarget var1, Consumer<RenderPass> var2) {
      long var3 = a ^ 21019980590494L;
      long var5 = var3 ^ 53173920331331L;
      d(new Object[]{var0, var5, (Runnable)() -> C.i(var1, var0, var2)});
   }

   private static void d(Object[] var0) {
      RenderPipeline var2 = (RenderPipeline)var0[0];
      long var3 = (Long)var0[1];
      var3 = a ^ var3;
      long var5 = var3 ^ 60289368732624L;
      oR.s(z.computeIfAbsent(var2, var2x -> {
         var5 = a ^ var5;
         return b + var2x.getLocation().getPath();
      }), (Runnable)var0[2]);
   }

   static {
      a();
      long var0 = a ^ 68639358801079L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("vË\u008f\u008b\u009cç8¤".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
      z = new IdentityHashMap<>();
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 60;
         case 1 -> 48;
         case 2 -> 10;
         case 3 -> 7;
         case 4 -> 35;
         case 5 -> 6;
         case 6 -> 59;
         case 7 -> 8;
         case 8 -> 36;
         case 9 -> 5;
         case 10 -> 24;
         case 11 -> 18;
         case 12 -> 30;
         case 13 -> 49;
         case 14 -> 31;
         case 15 -> 54;
         case 16 -> 50;
         case 17 -> 14;
         case 18 -> 9;
         case 19 -> 37;
         case 20 -> 19;
         case 21 -> 46;
         case 22 -> 0;
         case 23 -> 57;
         case 24 -> 33;
         case 25 -> 42;
         case 26 -> 16;
         case 27 -> 63;
         case 28 -> 21;
         case 29 -> 40;
         case 30 -> 17;
         case 31 -> 43;
         case 32 -> 44;
         case 33 -> 20;
         case 34 -> 62;
         case 35 -> 61;
         case 36 -> 27;
         case 37 -> 2;
         case 38 -> 47;
         case 39 -> 15;
         case 40 -> 58;
         case 41 -> 29;
         case 42 -> 34;
         case 43 -> 11;
         case 44 -> 53;
         case 45 -> 32;
         case 46 -> 12;
         case 47 -> 3;
         case 48 -> 13;
         case 49 -> 4;
         case 50 -> 56;
         case 51 -> 51;
         case 52 -> 26;
         case 53 -> 23;
         case 54 -> 1;
         case 55 -> 22;
         case 56 -> 38;
         case 57 -> 25;
         case 58 -> 45;
         case 59 -> 52;
         case 60 -> 39;
         case 61 -> 55;
         case 62 -> 41;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = ",<\u0010F";
      c[1] = "d=0$oxo2!k\u0015||31$#xk";
      c[2] = "}i'$";
      c[3] = boolean.class;
      d[3] = "java/lang/Boolean";
      c[4] = "Xz\u0012c\f2Su\u0003,m<X~\u0007v";
      c[5] = "\u0001! Y1AZ{GT\u0000]@g&RbTVoGD}]\\q%MkU=";
      c[6] = "3\u0002\u000eGr7oJZY\u000ba\t\u0000VZv2w\\[Xq\f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, VI.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(296636972684517L, 0L);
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
      Object var5 = c[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(296636972684517L, 0L);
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
            var23 = b(296636972684517L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 163 && var8 != 195 && var8 != 193 && var8 != 209) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 234) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 195) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 193) {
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
         throw new RuntimeException("a/VI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
