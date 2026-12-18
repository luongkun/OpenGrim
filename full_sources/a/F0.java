package a;

import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.buffers.GpuBuffer;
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
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import org.jspecify.annotations.Nullable;

public class F0 {
   private static int T;
   private static int z;
   private static @Nullable RenderPass N;
   private static @Nullable GpuTextureView J;
   private static @Nullable GpuTextureView V;
   private static final long a = odd.Ft(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[7];
   private static final String[] f = new String[7];

   public static void r() {
      T++;
   }

   public static void b() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/F0.a J
      // 03: ldc2_w 38240438234827
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -9177668184858817115
      // 0b: lload 0
      // 0c: invokedynamic Á (JJ)[Ljava/lang/String; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: getstatic a/F0.G Z
      // 15: aload 2
      // 16: ifnonnull 75
      // 19: ifne 6c
      // 1c: goto 29
      // 1f: ldc2_w -9177595478181424542
      // 22: lload 0
      // 23: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: getstatic a/F0.T I
      // 2c: aload 2
      // 2d: ifnonnull 75
      // 30: goto 3d
      // 33: ldc2_w -9177595478181424542
      // 36: lload 0
      // 37: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: ifgt 6c
      // 40: goto 4d
      // 43: ldc2_w -9177595478181424542
      // 46: lload 0
      // 47: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: new java/lang/AssertionError
      // 50: dup
      // 51: sipush 27638
      // 54: ldc2_w 2093593256230038721
      // 57: lload 0
      // 58: lxor
      // 59: invokedynamic m (IJ)Ljava/lang/String; bsm=a/F0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 61: athrow
      // 62: ldc2_w -9177595478181424542
      // 65: lload 0
      // 66: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: getstatic a/F0.T I
      // 6f: bipush 1
      // 70: isub
      // 71: dup
      // 72: putstatic a/F0.T I
      // 75: ifne 7b
      // 78: invokestatic a/F0.w ()V
      // 7b: return
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (17 -> 26): 27 a/Pl
      // try (25 -> 40): 40 a/Pl
   }

   static void S(Object[] var0) {
      z++;
      r();

      try {
         ((Runnable)var0[0]).run();
      } finally {
         b();
         z--;
      }
   }

   public static boolean E(PreparedRenderType param0, GpuBuffer param1, GpuBuffer param2, IndexType param3, int param4, int param5, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/F0.a J
      // 003: ldc2_w 68676205068602
      // 006: lxor
      // 007: lstore 7
      // 009: lload 7
      // 00b: dup2
      // 00c: ldc2_w 17996688599240
      // 00f: lxor
      // 010: lstore 9
      // 012: pop2
      // 013: ldc2_w -1201542067157441964
      // 016: lload 7
      // 018: invokedynamic Á (JJ)[Ljava/lang/String; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: astore 11
      // 01f: getstatic a/F0.T I
      // 022: aload 11
      // 024: ifnonnull 039
      // 027: ifne 03a
      // 02a: goto 038
      // 02d: ldc2_w -1201408610287895149
      // 030: lload 7
      // 032: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: athrow
      // 038: bipush 0
      // 039: ireturn
      // 03a: aload 0
      // 03b: invokevirtual net/minecraft/client/renderer/rendertype/PreparedRenderType.outputTarget ()Lnet/minecraft/client/renderer/rendertype/OutputTarget;
      // 03e: invokevirtual net/minecraft/client/renderer/rendertype/OutputTarget.getRenderTarget ()Lcom/mojang/blaze3d/pipeline/RenderTarget;
      // 041: astore 12
      // 043: getstatic com/mojang/blaze3d/systems/RenderSystem.outputColorTextureOverride Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 046: aload 11
      // 048: ifnonnull 05f
      // 04b: ifnull 062
      // 04e: goto 05c
      // 051: ldc2_w -1201408610287895149
      // 054: lload 7
      // 056: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: getstatic com/mojang/blaze3d/systems/RenderSystem.outputColorTextureOverride Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 05f: goto 067
      // 062: aload 12
      // 064: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getColorTextureView ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 067: astore 13
      // 069: aload 12
      // 06b: getfield com/mojang/blaze3d/pipeline/RenderTarget.useDepth Z
      // 06e: ifne 080
      // 071: aconst_null
      // 072: goto 0a4
      // 075: ldc2_w -1201408610287895149
      // 078: lload 7
      // 07a: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: getstatic com/mojang/blaze3d/systems/RenderSystem.outputDepthTextureOverride Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 083: aload 11
      // 085: ifnonnull 09c
      // 088: ifnull 09f
      // 08b: goto 099
      // 08e: ldc2_w -1201408610287895149
      // 091: lload 7
      // 093: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: getstatic com/mojang/blaze3d/systems/RenderSystem.outputDepthTextureOverride Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 09c: goto 0a4
      // 09f: aload 12
      // 0a1: invokevirtual com/mojang/blaze3d/pipeline/RenderTarget.getDepthTextureView ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 0a4: astore 14
      // 0a6: aload 11
      // 0a8: aload 0
      // 0a9: lload 9
      // 0ab: aload 13
      // 0ad: aload 14
      // 0af: bipush 4
      // 0b0: anewarray 4
      // 0b3: dup_x1
      // 0b4: swap
      // 0b5: bipush 3
      // 0b6: swap
      // 0b7: aastore
      // 0b8: dup_x1
      // 0b9: swap
      // 0ba: bipush 2
      // 0bb: swap
      // 0bc: aastore
      // 0bd: dup_x2
      // 0be: dup_x2
      // 0bf: pop
      // 0c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c3: bipush 1
      // 0c4: swap
      // 0c5: aastore
      // 0c6: dup_x1
      // 0c7: swap
      // 0c8: bipush 0
      // 0c9: swap
      // 0ca: aastore
      // 0cb: invokestatic a/F0.e ([Ljava/lang/Object;)Lcom/mojang/blaze3d/systems/RenderPass;
      // 0ce: astore 15
      // 0d0: aload 15
      // 0d2: aload 0
      // 0d3: invokevirtual net/minecraft/client/renderer/rendertype/PreparedRenderType.pipeline ()Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 0d6: invokevirtual com/mojang/blaze3d/systems/RenderPass.setPipeline (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V
      // 0d9: aload 0
      // 0da: invokevirtual net/minecraft/client/renderer/rendertype/PreparedRenderType.scissorState ()Lcom/mojang/blaze3d/systems/ScissorState;
      // 0dd: astore 16
      // 0df: ifnonnull 11f
      // 0e2: aload 16
      // 0e4: invokevirtual com/mojang/blaze3d/systems/ScissorState.enabled ()Z
      // 0e7: ifeq 124
      // 0ea: goto 0f8
      // 0ed: ldc2_w -1201408610287895149
      // 0f0: lload 7
      // 0f2: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: aload 15
      // 0fa: aload 16
      // 0fc: invokevirtual com/mojang/blaze3d/systems/ScissorState.x ()I
      // 0ff: aload 16
      // 101: invokevirtual com/mojang/blaze3d/systems/ScissorState.y ()I
      // 104: aload 16
      // 106: invokevirtual com/mojang/blaze3d/systems/ScissorState.width ()I
      // 109: aload 16
      // 10b: invokevirtual com/mojang/blaze3d/systems/ScissorState.height ()I
      // 10e: invokevirtual com/mojang/blaze3d/systems/RenderPass.enableScissor (IIII)V
      // 111: goto 11f
      // 114: ldc2_w -1201408610287895149
      // 117: lload 7
      // 119: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 11
      // 121: ifnull 137
      // 124: aload 15
      // 126: invokevirtual com/mojang/blaze3d/systems/RenderPass.disableScissor ()V
      // 129: goto 137
      // 12c: ldc2_w -1201408610287895149
      // 12f: lload 7
      // 131: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: aload 15
      // 139: invokestatic com/mojang/blaze3d/systems/RenderSystem.bindDefaultUniforms (Lcom/mojang/blaze3d/systems/RenderPass;)V
      // 13c: aload 15
      // 13e: sipush 18272
      // 141: ldc2_w 6253065027349147556
      // 144: lload 7
      // 146: lxor
      // 147: invokedynamic m (IJ)Ljava/lang/String; bsm=a/F0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: aload 0
      // 14d: invokevirtual net/minecraft/client/renderer/rendertype/PreparedRenderType.dynamicTransforms ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 150: invokevirtual com/mojang/blaze3d/systems/RenderPass.setUniform (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 153: aload 15
      // 155: bipush 0
      // 156: aload 1
      // 157: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.slice ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 15a: invokevirtual com/mojang/blaze3d/systems/RenderPass.setVertexBuffer (ILcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 15d: aload 0
      // 15e: invokevirtual net/minecraft/client/renderer/rendertype/PreparedRenderType.textures ()Ljava/util/List;
      // 161: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 166: astore 17
      // 168: aload 17
      // 16a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 16f: ifeq 1aa
      // 172: aload 17
      // 174: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 179: checkcast net/minecraft/client/renderer/rendertype/PreparedRenderType$Texture
      // 17c: astore 18
      // 17e: aload 11
      // 180: ifnonnull 1d1
      // 183: aload 15
      // 185: aload 18
      // 187: invokevirtual net/minecraft/client/renderer/rendertype/PreparedRenderType$Texture.name ()Ljava/lang/String;
      // 18a: aload 18
      // 18c: invokevirtual net/minecraft/client/renderer/rendertype/PreparedRenderType$Texture.textureView ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 18f: aload 18
      // 191: invokevirtual net/minecraft/client/renderer/rendertype/PreparedRenderType$Texture.sampler ()Lcom/mojang/blaze3d/textures/GpuSampler;
      // 194: invokevirtual com/mojang/blaze3d/systems/RenderPass.bindTexture (Ljava/lang/String;Lcom/mojang/blaze3d/textures/GpuTextureView;Lcom/mojang/blaze3d/textures/GpuSampler;)V
      // 197: aload 11
      // 199: ifnull 168
      // 19c: goto 1aa
      // 19f: ldc2_w -1201408610287895149
      // 1a2: lload 7
      // 1a4: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: aload 15
      // 1ac: aload 2
      // 1ad: aload 3
      // 1ae: invokevirtual com/mojang/blaze3d/systems/RenderPass.setIndexBuffer (Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/IndexType;)V
      // 1b1: aload 11
      // 1b3: ifnonnull 1e8
      // 1b6: aload 15
      // 1b8: iload 6
      // 1ba: bipush 1
      // 1bb: iload 5
      // 1bd: iload 4
      // 1bf: bipush 0
      // 1c0: invokevirtual com/mojang/blaze3d/systems/RenderPass.drawIndexed (IIIII)V
      // 1c3: goto 1d1
      // 1c6: ldc2_w -1201408610287895149
      // 1c9: lload 7
      // 1cb: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: athrow
      // 1d1: getstatic a/F0.z I
      // 1d4: ifle 1ed
      // 1d7: invokestatic a/oR.S ()V
      // 1da: goto 1e8
      // 1dd: ldc2_w -1201408610287895149
      // 1e0: lload 7
      // 1e2: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: athrow
      // 1e8: aload 11
      // 1ea: ifnull 1fe
      // 1ed: invokestatic a/oR.l ()V
      // 1f0: goto 1fe
      // 1f3: ldc2_w -1201408610287895149
      // 1f6: lload 7
      // 1f8: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: athrow
      // 1fe: bipush 1
      // 1ff: ireturn
      // try (14 -> 18): 19 a/Pl
      // try (29 -> 33): 34 a/Pl
      // try (43 -> 48): 48 a/Pl
      // try (52 -> 56): 57 a/Pl
      // try (104 -> 108): 109 a/Pl
      // try (105 -> 123): 124 a/Pl
      // try (128 -> 132): 133 a/Pl
      // try (164 -> 176): 177 a/Pl
      // try (181 -> 194): 195 a/Pl
      // try (199 -> 202): 203 a/Pl
      // try (207 -> 210): 211 a/Pl
   }

   public static void w() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/F0.a J
      // 03: ldc2_w 13424370004495
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 2046447992669770081
      // 0b: lload 0
      // 0c: invokedynamic Á (JJ)[Ljava/lang/String; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: aload 2
      // 13: getstatic a/F0.N Lcom/mojang/blaze3d/systems/RenderPass;
      // 16: astore 3
      // 17: ifnonnull 44
      // 1a: aload 3
      // 1b: ifnull 48
      // 1e: goto 2b
      // 21: ldc2_w 2046480841540980390
      // 24: lload 0
      // 25: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: athrow
      // 2b: aconst_null
      // 2c: putstatic a/F0.N Lcom/mojang/blaze3d/systems/RenderPass;
      // 2f: aconst_null
      // 30: putstatic a/F0.J Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 33: aconst_null
      // 34: putstatic a/F0.V Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 37: goto 44
      // 3a: ldc2_w 2046480841540980390
      // 3d: lload 0
      // 3e: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 3
      // 45: invokevirtual com/mojang/blaze3d/systems/RenderPass.close ()V
      // 48: return
      // try (11 -> 14): 15 a/Pl
      // try (12 -> 25): 26 a/Pl
   }

   private static RenderPass e(Object[] param0) {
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
      // 004: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 007: astore 1
      // 008: dup
      // 009: bipush 3
      // 00a: aaload
      // 00b: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 00e: astore 2
      // 00f: dup
      // 010: bipush 1
      // 011: aaload
      // 012: checkcast java/lang/Long
      // 015: invokevirtual java/lang/Long.longValue ()J
      // 018: lstore 3
      // 019: pop
      // 01a: getstatic a/F0.a J
      // 01d: lload 3
      // 01e: lxor
      // 01f: lstore 3
      // 020: lload 3
      // 021: dup2
      // 022: ldc2_w 82924265004791
      // 025: lxor
      // 026: dup2
      // 027: bipush 48
      // 029: lushr
      // 02a: l2i
      // 02b: istore 5
      // 02d: dup2
      // 02e: bipush 16
      // 030: lshl
      // 031: bipush 16
      // 033: lushr
      // 034: lstore 6
      // 036: pop2
      // 037: pop2
      // 038: ldc2_w -1588851553859771148
      // 03b: lload 3
      // 03c: invokedynamic Á (JJ)[Ljava/lang/String; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: astore 8
      // 043: aload 8
      // 045: getstatic a/F0.N Lcom/mojang/blaze3d/systems/RenderPass;
      // 048: astore 9
      // 04a: ifnonnull 0d7
      // 04d: aload 9
      // 04f: ifnull 0ac
      // 052: goto 05f
      // 055: ldc2_w -1588718372172219597
      // 058: lload 3
      // 059: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: aload 1
      // 060: lconst_0
      // 061: lload 3
      // 062: lcmp
      // 063: ifgt 099
      // 066: aload 8
      // 068: ifnonnull 099
      // 06b: goto 078
      // 06e: ldc2_w -1588718372172219597
      // 071: lload 3
      // 072: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: getstatic a/F0.J Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 07b: if_acmpne 0ac
      // 07e: goto 08b
      // 081: ldc2_w -1588718372172219597
      // 084: lload 3
      // 085: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 2
      // 08c: goto 099
      // 08f: ldc2_w -1588718372172219597
      // 092: lload 3
      // 093: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: getstatic a/F0.V Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 09c: if_acmpne 0ac
      // 09f: aload 9
      // 0a1: areturn
      // 0a2: ldc2_w -1588718372172219597
      // 0a5: lload 3
      // 0a6: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: invokestatic a/F0.w ()V
      // 0af: lconst_0
      // 0b0: lload 3
      // 0b1: lcmp
      // 0b2: ifgt 0ed
      // 0b5: aload 8
      // 0b7: ifnonnull 0ed
      // 0ba: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 0bd: invokevirtual com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 0c0: iload 5
      // 0c2: i2c
      // 0c3: lload 6
      // 0c5: invokedynamic get (CJ)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/F0.lambda$open$0 (CJ)Ljava/lang/String;, ()Ljava/lang/String; ]
      // 0ca: aload 1
      // 0cb: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 0ce: aload 2
      // 0cf: invokestatic java/util/OptionalDouble.empty ()Ljava/util/OptionalDouble;
      // 0d2: invokevirtual com/mojang/blaze3d/systems/CommandEncoder.createRenderPass (Ljava/util/function/Supplier;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/Optional;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalDouble;)Lcom/mojang/blaze3d/systems/RenderPass;
      // 0d5: astore 9
      // 0d7: getstatic a/F0.z I
      // 0da: ifle 0f2
      // 0dd: invokestatic a/oR.q ()V
      // 0e0: goto 0ed
      // 0e3: ldc2_w -1588718372172219597
      // 0e6: lload 3
      // 0e7: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: aload 8
      // 0ef: ifnull 102
      // 0f2: invokestatic a/oR.o ()V
      // 0f5: goto 102
      // 0f8: ldc2_w -1588718372172219597
      // 0fb: lload 3
      // 0fc: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: aload 9
      // 104: putstatic a/F0.N Lcom/mojang/blaze3d/systems/RenderPass;
      // 107: aload 1
      // 108: putstatic a/F0.J Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 10b: aload 2
      // 10c: putstatic a/F0.V Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 10f: aload 9
      // 111: areturn
      // try (46 -> 49): 50 a/Pl
      // try (47 -> 61): 62 a/Pl
      // try (54 -> 68): 69 a/Pl
      // try (66 -> 74): 75 a/Pl
      // try (79 -> 83): 83 a/Pl
      // try (106 -> 109): 110 a/Pl
      // try (114 -> 117): 118 a/Pl
   }

   static {
      a();
      long var0 = a ^ 36954652976215L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "M\u001bs\u008e\u0015O°¹,ñÎüÊGÙð\u0019Â\u0005Ó.ù\b-å\u0091¹\u001a¿=\u0005#¯\u0019ë?¬\u008aõm(½yV\u0004Wá\u0016õzÒ¾L\u0095Í\u001d^ }Ç\u000eøéåÛ¯)¥_\u009a¸\u009cpí\u0085\u009cÀÎ]\u0096F(\u0006Sò¸\u0090\u0091ÃOµ\u0015çdÍqýÁYÌX¿¯Eê\u0016\u0004õ\u0099èEhÉ \u0092®ZTÅ\u0003þ\u000b";
      int var8 = "M\u001bs\u008e\u0015O°¹,ñÎüÊGÙð\u0019Â\u0005Ó.ù\b-å\u0091¹\u001a¿=\u0005#¯\u0019ë?¬\u008aõm(½yV\u0004Wá\u0016õzÒ¾L\u0095Í\u001d^ }Ç\u000eøéåÛ¯)¥_\u009a¸\u009cpí\u0085\u009cÀÎ]\u0096F(\u0006Sò¸\u0090\u0091ÃOµ\u0015çdÍqýÁYÌX¿¯Eê\u0016\u0004õ\u0099èEhÉ \u0092®ZTÅ\u0003þ\u000b"
         .length();
      char var5 = '(';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var15 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var15;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new ConcurrentHashMap();

            label25: {
               try {
                  if (!F0.class.desiredAssertionStatus()) {
                     var13 = true;
                     break label25;
                  }
               } catch (Pl var11) {
                  throw a(var11);
               }

               var13 = false;
            }

            G = var13;
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static Pl a(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18324;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/F0", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/F0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 57;
         case 1 -> 24;
         case 2 -> 10;
         case 3 -> 5;
         case 4 -> 34;
         case 5 -> 25;
         case 6 -> 48;
         case 7 -> 18;
         case 8 -> 17;
         case 9 -> 63;
         case 10 -> 13;
         case 11 -> 47;
         case 12 -> 19;
         case 13 -> 26;
         case 14 -> 3;
         case 15 -> 27;
         case 16 -> 52;
         case 17 -> 21;
         case 18 -> 29;
         case 19 -> 30;
         case 20 -> 37;
         case 21 -> 53;
         case 22 -> 59;
         case 23 -> 42;
         case 24 -> 6;
         case 25 -> 41;
         case 26 -> 23;
         case 27 -> 31;
         case 28 -> 1;
         case 29 -> 35;
         case 30 -> 55;
         case 31 -> 51;
         case 32 -> 7;
         case 33 -> 49;
         case 34 -> 12;
         case 35 -> 22;
         case 36 -> 62;
         case 37 -> 33;
         case 38 -> 9;
         case 39 -> 11;
         case 40 -> 4;
         case 41 -> 32;
         case 42 -> 54;
         case 43 -> 44;
         case 44 -> 56;
         case 45 -> 28;
         case 46 -> 8;
         case 47 -> 46;
         case 48 -> 38;
         case 49 -> 16;
         case 50 -> 36;
         case 51 -> 0;
         case 52 -> 61;
         case 53 -> 20;
         case 54 -> 14;
         case 55 -> 2;
         case 56 -> 50;
         case 57 -> 39;
         case 58 -> 45;
         case 59 -> 58;
         case 60 -> 60;
         case 61 -> 15;
         case 62 -> 43;
         default -> 40;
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

   private static void a() {
      e[0] = "q\u000bN1";
      e[1] = "}\u000b ~";
      e[2] = "\fN\u0019P";
      e[3] = "h\u00121re\u001f\u001d2:}tP`*)z}\u0019\b";
      e[4] = "xJ\u001c\u001bA=sE\rT 3xN\t\u000e";
      e[5] = "(IYk\u001d\u0017uE[es\u001d\u0011\u000fKb\u0018\u0001/YEbCo";
      e[6] = "\u0012k5IVmBd+;\u0006\u000bUa#C_;Jb7;\u0014q@c}\u000b\u000brT\u001b";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, F0.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(287334121898985L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(287334121898985L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(287334121898985L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 164 && var8 != 232 && var8 != 'n' && var8 != 210) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 193) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'n') {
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
         throw new RuntimeException("a/F0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
