package a;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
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
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.Font.GlyphVisitor;
import net.minecraft.client.gui.font.TextRenderable;
import org.joml.Matrix4f;

class KZ implements GlyphVisitor, AutoCloseable {
   private static final int j;
   private final Matrix4f A = new Matrix4f();
   private ir J;
   private BufferBuilder a;
   private RenderPipeline l;
   private GpuTextureView e;
   private static final long b = odd.Nt(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] d;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[12];
   private static final String[] i = new String[12];

   private KZ() {
   }

   void Q(Object[] var1) {
      this.A.set((Matrix4f)var1[0]);
   }

   public void acceptRenderable(TextRenderable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/KZ.b J
      // 003: ldc2_w 105113740625049
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 120439538895493
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 1895327951124
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: aload 1
      // 019: invokeinterface net/minecraft/client/gui/font/TextRenderable.guiPipeline ()Lcom/mojang/blaze3d/pipeline/RenderPipeline; 1
      // 01e: astore 9
      // 020: ldc2_w 2937329440428376310
      // 023: lload 2
      // 024: invokedynamic õ (JJ)[I bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: aload 1
      // 02a: invokeinterface net/minecraft/client/gui/font/TextRenderable.textureView ()Lcom/mojang/blaze3d/textures/GpuTextureView; 1
      // 02f: astore 10
      // 031: astore 8
      // 033: aload 0
      // 034: aload 8
      // 036: ifnull 0bd
      // 039: getfield a/KZ.a Lcom/mojang/blaze3d/vertex/BufferBuilder;
      // 03c: ifnull 0bc
      // 03f: goto 04c
      // 042: ldc2_w 2937470285940701658
      // 045: lload 2
      // 046: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: aload 0
      // 04d: aload 8
      // 04f: ifnull 0aa
      // 052: goto 05f
      // 055: ldc2_w 2937470285940701658
      // 058: lload 2
      // 059: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: getfield a/KZ.l Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 062: aload 9
      // 064: if_acmpne 09c
      // 067: goto 074
      // 06a: ldc2_w 2937470285940701658
      // 06d: lload 2
      // 06e: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 0
      // 075: aload 8
      // 077: ifnull 0bd
      // 07a: goto 087
      // 07d: ldc2_w 2937470285940701658
      // 080: lload 2
      // 081: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: getfield a/KZ.e Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 08a: aload 10
      // 08c: if_acmpeq 0bc
      // 08f: goto 09c
      // 092: ldc2_w 2937470285940701658
      // 095: lload 2
      // 096: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 0
      // 09d: goto 0aa
      // 0a0: ldc2_w 2937470285940701658
      // 0a3: lload 2
      // 0a4: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: lload 4
      // 0ac: bipush 1
      // 0ad: anewarray 4
      // 0b0: dup_x2
      // 0b1: dup_x2
      // 0b2: pop
      // 0b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b6: bipush 0
      // 0b7: swap
      // 0b8: aastore
      // 0b9: invokevirtual a/KZ.H ([Ljava/lang/Object;)V
      // 0bc: aload 0
      // 0bd: aload 8
      // 0bf: ifnull 0e3
      // 0c2: getfield a/KZ.a Lcom/mojang/blaze3d/vertex/BufferBuilder;
      // 0c5: ifnonnull 103
      // 0c8: goto 0d5
      // 0cb: ldc2_w 2937470285940701658
      // 0ce: lload 2
      // 0cf: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 0
      // 0d6: goto 0e3
      // 0d9: ldc2_w 2937470285940701658
      // 0dc: lload 2
      // 0dd: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 9
      // 0e5: aload 10
      // 0e7: lload 6
      // 0e9: bipush 3
      // 0ea: anewarray 4
      // 0ed: dup_x2
      // 0ee: dup_x2
      // 0ef: pop
      // 0f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f3: bipush 2
      // 0f4: swap
      // 0f5: aastore
      // 0f6: dup_x1
      // 0f7: swap
      // 0f8: bipush 1
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x1
      // 0fc: swap
      // 0fd: bipush 0
      // 0fe: swap
      // 0ff: aastore
      // 100: invokevirtual a/KZ.n ([Ljava/lang/Object;)V
      // 103: aload 1
      // 104: aload 0
      // 105: getfield a/KZ.A Lorg/joml/Matrix4f;
      // 108: aload 0
      // 109: getfield a/KZ.a Lcom/mojang/blaze3d/vertex/BufferBuilder;
      // 10c: sipush 18981
      // 10f: ldc2_w 1484319482955269764
      // 112: lload 2
      // 113: lxor
      // 114: invokedynamic o (IJ)I bsm=a/KZ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: bipush 1
      // 11a: invokeinterface net/minecraft/client/gui/font/TextRenderable.render (Lorg/joml/Matrix4fc;Lcom/mojang/blaze3d/vertex/VertexConsumer;IZ)V 5
      // 11f: aload 8
      // 121: ifnonnull 155
      // 124: ldc2_w 2937369909109516904
      // 127: lload 2
      // 128: invokedynamic õ (JJ)Z bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ifeq 14b
      // 130: goto 13d
      // 133: ldc2_w 2937470285940701658
      // 136: lload 2
      // 137: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: bipush 0
      // 13e: goto 14c
      // 141: ldc2_w 2937470285940701658
      // 144: lload 2
      // 145: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: athrow
      // 14b: bipush 1
      // 14c: ldc2_w 2937192869694736872
      // 14f: lload 2
      // 150: invokedynamic õ (ZJJ)V bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: return
      // try (24 -> 29): 30 a/Pl
      // try (27 -> 37): 38 a/Pl
      // try (34 -> 45): 46 a/Pl
      // try (42 -> 53): 54 a/Pl
      // try (50 -> 61): 62 a/Pl
      // try (58 -> 67): 68 a/Pl
      // try (84 -> 88): 89 a/Pl
      // try (86 -> 94): 95 a/Pl
      // try (122 -> 140): 141 a/Pl
      // try (136 -> 147): 147 a/Pl
   }

   void H(Object[] param1) {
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
      // 0c: getstatic a/KZ.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 124580314137746
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 1017288953837905451
      // 1e: lload 2
      // 1f: invokedynamic õ (JJ)[I bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 0
      // 25: getfield a/KZ.a Lcom/mojang/blaze3d/vertex/BufferBuilder;
      // 28: astore 7
      // 2a: astore 6
      // 2c: aload 7
      // 2e: ifnonnull 3c
      // 31: return
      // 32: ldc2_w 1017429583184174855
      // 35: lload 2
      // 36: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: getfield a/KZ.l Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 40: astore 8
      // 42: aload 0
      // 43: getfield a/KZ.e Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 46: astore 9
      // 48: aload 0
      // 49: aconst_null
      // 4a: putfield a/KZ.a Lcom/mojang/blaze3d/vertex/BufferBuilder;
      // 4d: aload 0
      // 4e: aconst_null
      // 4f: putfield a/KZ.l Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 52: aload 0
      // 53: aconst_null
      // 54: putfield a/KZ.e Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 57: aload 7
      // 59: invokevirtual com/mojang/blaze3d/vertex/BufferBuilder.build ()Lcom/mojang/blaze3d/vertex/MeshData;
      // 5c: astore 10
      // 5e: aload 10
      // 60: ldc2_w 121272802419643442
      // 63: lload 2
      // 64: lcmp
      // 65: ifle 9f
      // 68: aload 6
      // 6a: ifnull 9f
      // 6d: ifnull 9d
      // 70: goto 7d
      // 73: ldc2_w 1017429583184174855
      // 76: lload 2
      // 77: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: getstatic a/DV.g La/DV;
      // 80: aload 8
      // 82: aload 10
      // 84: aload 9
      // 86: lload 4
      // 88: invokedynamic accept (Lcom/mojang/blaze3d/textures/GpuTextureView;J)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/KZ.lambda$flush$0 (Lcom/mojang/blaze3d/textures/GpuTextureView;JLcom/mojang/blaze3d/systems/RenderPass;)V, (Lcom/mojang/blaze3d/systems/RenderPass;)V ]
      // 8d: invokestatic a/C.a (La/DV;Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lcom/mojang/blaze3d/vertex/MeshData;Ljava/util/function/Consumer;)V
      // 90: goto 9d
      // 93: ldc2_w 1017429583184174855
      // 96: lload 2
      // 97: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: aload 10
      // 9f: aload 6
      // a1: ifnull b6
      // a4: ifnull e9
      // a7: goto b4
      // aa: ldc2_w 1017429583184174855
      // ad: lload 2
      // ae: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: athrow
      // b4: aload 10
      // b6: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // b9: goto e9
      // bc: astore 11
      // be: aload 6
      // c0: ifnull da
      // c3: aload 10
      // c5: ifnull e6
      // c8: goto d5
      // cb: ldc2_w 1017429583184174855
      // ce: lload 2
      // cf: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d4: athrow
      // d5: aload 10
      // d7: invokevirtual com/mojang/blaze3d/vertex/MeshData.close ()V
      // da: goto e6
      // dd: astore 12
      // df: aload 11
      // e1: aload 12
      // e3: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // e6: aload 11
      // e8: athrow
      // e9: return
      // try (57 -> 70): 71 java/lang/Throwable
      // try (50 -> 58): 59 java/lang/Throwable
      // try (25 -> 28): 28 java/lang/Throwable
      // try (50 -> 75): 87 java/lang/Throwable
      // try (88 -> 92): 93 java/lang/Throwable
      // try (76 -> 79): 80 java/lang/Throwable
      // try (97 -> 99): 100 java/lang/Throwable
   }

   private void n(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic a/KZ.b J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w -5940442682335148614
      // 15: lload 3
      // 16: invokedynamic õ (JJ)[I bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 6
      // 1d: aload 0
      // 1e: aload 6
      // 20: ifnull 70
      // 23: getfield a/KZ.J La/ir;
      // 26: ifnonnull 4d
      // 29: goto 36
      // 2c: ldc2_w -5940301905097048938
      // 2f: lload 3
      // 30: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getstatic a/KZ.j I
      // 3a: invokestatic a/s9.B (I)La/ir;
      // 3d: putfield a/KZ.J La/ir;
      // 40: goto 4d
      // 43: ldc2_w -5940301905097048938
      // 46: lload 3
      // 47: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: new com/mojang/blaze3d/vertex/BufferBuilder
      // 51: dup
      // 52: aload 0
      // 53: getfield a/KZ.J La/ir;
      // 56: invokevirtual a/ir.j ()Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;
      // 59: getstatic com/mojang/blaze3d/PrimitiveTopology.QUADS Lcom/mojang/blaze3d/PrimitiveTopology;
      // 5c: getstatic com/mojang/blaze3d/vertex/DefaultVertexFormat.POSITION_TEX_COLOR Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 5f: invokespecial com/mojang/blaze3d/vertex/BufferBuilder.<init> (Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;Lcom/mojang/blaze3d/PrimitiveTopology;Lcom/mojang/blaze3d/vertex/VertexFormat;)V
      // 62: putfield a/KZ.a Lcom/mojang/blaze3d/vertex/BufferBuilder;
      // 65: aload 0
      // 66: aload 1
      // 67: bipush 0
      // 68: aaload
      // 69: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 6c: putfield a/KZ.l Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 6f: aload 0
      // 70: aload 1
      // 71: bipush 1
      // 72: aaload
      // 73: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 76: putfield a/KZ.e Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 79: return
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 30): 31 a/Pl
   }

   @Override
   public void close() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/KZ.b J
      // 03: ldc2_w 11268345789221
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 61762392716601
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -7530255839218401462
      // 13: lload 1
      // 14: invokedynamic õ (JJ)[I bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: aload 0
      // 1c: lload 3
      // 1d: bipush 1
      // 1e: anewarray 4
      // 21: dup_x2
      // 22: dup_x2
      // 23: pop
      // 24: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27: bipush 0
      // 28: swap
      // 29: aastore
      // 2a: invokevirtual a/KZ.H ([Ljava/lang/Object;)V
      // 2d: aload 5
      // 2f: ifnull 52
      // 32: aload 0
      // 33: getfield a/KZ.J La/ir;
      // 36: ifnull 8c
      // 39: aload 0
      // 3a: getfield a/KZ.J La/ir;
      // 3d: invokevirtual a/ir.close ()V
      // 40: aload 0
      // 41: aconst_null
      // 42: putfield a/KZ.J La/ir;
      // 45: goto 52
      // 48: ldc2_w -7530115268264720794
      // 4b: lload 1
      // 4c: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: goto 8c
      // 55: astore 6
      // 57: aload 5
      // 59: ifnull 84
      // 5c: aload 0
      // 5d: getfield a/KZ.J La/ir;
      // 60: ifnull 89
      // 63: goto 70
      // 66: ldc2_w -7530115268264720794
      // 69: lload 1
      // 6a: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: getfield a/KZ.J La/ir;
      // 74: invokevirtual a/ir.close ()V
      // 77: goto 84
      // 7a: ldc2_w -7530115268264720794
      // 7d: lload 1
      // 7e: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/KZ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 0
      // 85: aconst_null
      // 86: putfield a/KZ.J La/ir;
      // 89: aload 6
      // 8b: athrow
      // 8c: return
      // try (14 -> 28): 43 null
      // try (28 -> 37): 38 a/Pl
      // try (44 -> 49): 50 a/Pl
      // try (46 -> 57): 58 a/Pl
   }

   private static void lambda$flush$0(GpuTextureView var0, long var1, RenderPass var3) {
      var1 = b ^ var1;
      var3.bindTexture(c, var0, Dq.N());
   }

   static {
      long var14 = b ^ 72570596208743L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("]Ü\u009a´×É\tZ\u00824¿\u000eq\u0014§Q".getBytes("ISO-8859-1"));
      String var19 = a(var13).intern();
      int var10001 = -1;
      c = var19;
      g = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "Ò@\u0085.\u001fái\u001e;\u0018³Ëù\u0094¡ñ";
      int var5 = "Ò@\u0085.\u001fái\u001e;\u0018³Ëù\u0094¡ñ".length();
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

      d = var6;
      f = new ConcurrentHashMap();
      j = DefaultVertexFormat.POSITION_TEX_COLOR.getVertexSize() * 4 * a<"o">(28254, 1937521853670413824L ^ var14);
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25696;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/KZ", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/KZ" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 58;
         case 1 -> 18;
         case 2 -> 57;
         case 3 -> 13;
         case 4 -> 22;
         case 5 -> 33;
         case 6 -> 10;
         case 7 -> 56;
         case 8 -> 34;
         case 9 -> 24;
         case 10 -> 28;
         case 11 -> 30;
         case 12 -> 23;
         case 13 -> 54;
         case 14 -> 62;
         case 15 -> 8;
         case 16 -> 37;
         case 17 -> 44;
         case 18 -> 15;
         case 19 -> 49;
         case 20 -> 16;
         case 21 -> 5;
         case 22 -> 0;
         case 23 -> 45;
         case 24 -> 50;
         case 25 -> 19;
         case 26 -> 32;
         case 27 -> 17;
         case 28 -> 55;
         case 29 -> 7;
         case 30 -> 35;
         case 31 -> 53;
         case 32 -> 11;
         case 33 -> 27;
         case 34 -> 6;
         case 35 -> 43;
         case 36 -> 52;
         case 37 -> 40;
         case 38 -> 39;
         case 39 -> 46;
         case 40 -> 59;
         case 41 -> 21;
         case 42 -> 12;
         case 43 -> 47;
         case 44 -> 29;
         case 45 -> 61;
         case 46 -> 1;
         case 47 -> 41;
         case 48 -> 31;
         case 49 -> 3;
         case 50 -> 63;
         case 51 -> 14;
         case 52 -> 26;
         case 53 -> 51;
         case 54 -> 4;
         case 55 -> 60;
         case 56 -> 38;
         case 57 -> 48;
         case 58 -> 20;
         case 59 -> 42;
         case 60 -> 36;
         case 61 -> 9;
         case 62 -> 2;
         default -> 25;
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
      h[0] = "\u0015gZy";
      h[1] = "3m\u0018^>C8b\t\u0011DG+c\u0019^rC<";
      h[2] = "\u001ak2U";
      h[3] = "+s";
      h[4] = "9>$.";
      h[5] = boolean.class;
      i[5] = "java/lang/Boolean";
      h[6] = void.class;
      i[6] = "java/lang/Void";
      h[7] = "\u0003)U;\\A\b&Dt=O\u0003-@.";
      h[8] = "8aIlP\u0014<g\u0010f2m\u0001=E'\u0002[em^y\n)";
      h[9] = "F\bS @zLYW.9h}\\K/Ut\u0004\u001dW`\u0007\u0010A\u000b\u00060Tj\u0014]V.9";
      h[10] = "W\u0012mb\u0019R\u0012\u0004`\u0002\u000foU\u001fv2[\u0003\b\u0018f{fV\u0007\u001d/?\n\u000b\u0000\rf\u0002";
      h[11] = "k&:n\u0006yaw>`\u007fsPr\"a\u0013w)3>.A\u0013";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, KZ.class.getClassLoader());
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
            var12 = b(540881454859073L, 0L);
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
            var23 = b(540881454859073L, 0L);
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
            var23 = b(540881454859073L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 227 && var8 != 226 && var8 != 'Q' && var8 != 239) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 227) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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
         throw new RuntimeException("a/KZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
