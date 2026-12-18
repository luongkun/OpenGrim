package a;

import com.mojang.blaze3d.vertex.PoseStack;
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
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollector.CustomGeometryRenderer;
import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState.LeashState;
import net.minecraft.client.renderer.entity.state.EntityRenderState.ShadowPiece;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.gizmos.DrawableGizmoPrimitives.Group;
import net.minecraft.client.renderer.item.ItemStackRenderState.FoilType;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.state.level.QuadParticleRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Quaternionf;
import org.jspecify.annotations.NonNull;

class C0T implements SubmitNodeCollector {
   private static final float h = 16.0F;
   private static final float U = 1.0E-5F;
   private final List<wT> J = new ArrayList<>();
   private static final long a = odd.du(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[7];
   private static final String[] f = new String[7];

   static List q(Object[] var0) {
      float var1 = (Float)var0[1];
      LivingEntity var2 = (LivingEntity)var0[0];
      C0T var3 = new C0T();
      NW.X(() -> var3.z(new Object[]{var2, var1}));
      return var3.J;
   }

   private void z(Object[] var1) {
      try {
         EntityRenderDispatcher var4 = V3.p.getEntityRenderDispatcher();
         LevelRenderState var5 = V3.p.levelRenderer.levelRenderState;
         EntityRenderState var6 = var4.extractEntity((LivingEntity)var1[0], (Float)var1[1]);
         var4.submit(var6, var5.cameraRenderState, 0.0, 0.0, 0.0, new PoseStack(), this);
      } catch (Throwable var7) {
      }
   }

   private void P(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast net/minecraft/client/model/geom/ModelPart
      // 012: astore 3
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast com/mojang/blaze3d/vertex/PoseStack
      // 019: astore 2
      // 01a: pop
      // 01b: getstatic a/C0T.a J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w 6514069382281
      // 029: lxor
      // 02a: lstore 6
      // 02c: dup2
      // 02d: ldc2_w 135819780557189
      // 030: lxor
      // 031: lstore 8
      // 033: pop2
      // 034: ldc2_w -2337734190959119488
      // 037: lload 4
      // 039: invokedynamic õ (JJ)[I bsm=a/C0T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: astore 10
      // 040: aload 3
      // 041: aload 10
      // 043: ifnonnull 073
      // 046: getfield net/minecraft/client/model/geom/ModelPart.visible Z
      // 049: ifne 066
      // 04c: goto 05a
      // 04f: ldc2_w -2337812365039389559
      // 052: lload 4
      // 054: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: return
      // 05b: ldc2_w -2337812365039389559
      // 05e: lload 4
      // 060: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 2
      // 067: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 06a: aload 3
      // 06b: aload 2
      // 06c: invokevirtual net/minecraft/client/model/geom/ModelPart.translateAndRotate (Lcom/mojang/blaze3d/vertex/PoseStack;)V
      // 06f: aload 3
      // 070: checkcast net/minecraft/client/model/geom/ModelPart
      // 073: getfield net/minecraft/client/model/geom/ModelPart.cubes Ljava/util/List;
      // 076: astore 11
      // 078: aload 3
      // 079: getfield net/minecraft/client/model/geom/ModelPart.skipDraw Z
      // 07c: dup
      // 07d: istore 15
      // 07f: aload 10
      // 081: ifnonnull 0d3
      // 084: ifne 0b4
      // 087: goto 095
      // 08a: ldc2_w -2337812365039389559
      // 08d: lload 4
      // 08f: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: iload 15
      // 097: sipush 8144
      // 09a: ldc2_w 2710284245284210948
      // 09d: lload 4
      // 09f: lload 4
      // 0a1: lconst_1
      // 0a2: lcmp
      // 0a3: iflt 0be
      // 0a6: lxor
      // 0a7: invokedynamic b (IJ)I bsm=a/C0T.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ixor
      // 0ad: istore 16
      // 0af: aload 10
      // 0b1: ifnull 22b
      // 0b4: iload 15
      // 0b6: sipush 6951
      // 0b9: ldc2_w 4161737719814016497
      // 0bc: lload 4
      // 0be: lxor
      // 0bf: invokedynamic b (IJ)I bsm=a/C0T.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ixor
      // 0c5: goto 0d3
      // 0c8: ldc2_w -2337812365039389559
      // 0cb: lload 4
      // 0cd: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: istore 16
      // 0d5: aload 10
      // 0d7: ifnull 22b
      // 0da: aload 11
      // 0dc: invokeinterface java/util/List.isEmpty ()Z 1
      // 0e1: dup
      // 0e2: aload 10
      // 0e4: ifnonnull 147
      // 0e7: lload 4
      // 0e9: ldc2_w 9093025710773672035
      // 0ec: lcmp
      // 0ed: ifge 23e
      // 0f0: goto 0fe
      // 0f3: ldc2_w -2337812365039389559
      // 0f6: lload 4
      // 0f8: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: istore 15
      // 100: lload 4
      // 102: lconst_0
      // 103: lcmp
      // 104: iflt 12b
      // 107: ifne 129
      // 10a: iload 15
      // 10c: sipush 3779
      // 10f: ldc2_w 4705795358331525140
      // 112: lload 4
      // 114: lxor
      // 115: invokedynamic b (IJ)I bsm=a/C0T.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: lconst_1
      // 11b: lload 4
      // 11d: lcmp
      // 11e: ifgt 23e
      // 121: ixor
      // 122: istore 16
      // 124: aload 10
      // 126: ifnull 22b
      // 129: iload 15
      // 12b: sipush 16201
      // 12e: ldc2_w 3943507930208725404
      // 131: lload 4
      // 133: lxor
      // 134: invokedynamic b (IJ)I bsm=a/C0T.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: goto 147
      // 13c: ldc2_w -2337812365039389559
      // 13f: lload 4
      // 141: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: ixor
      // 148: lload 4
      // 14a: lconst_0
      // 14b: lcmp
      // 14c: iflt 23f
      // 14f: istore 16
      // 151: aload 10
      // 153: ifnull 22b
      // 156: new org/joml/Matrix4f
      // 159: dup
      // 15a: aload 2
      // 15b: invokevirtual com/mojang/blaze3d/vertex/PoseStack.last ()Lcom/mojang/blaze3d/vertex/PoseStack$Pose;
      // 15e: invokevirtual com/mojang/blaze3d/vertex/PoseStack$Pose.pose ()Lorg/joml/Matrix4f;
      // 161: invokespecial org/joml/Matrix4f.<init> (Lorg/joml/Matrix4fc;)V
      // 164: astore 12
      // 166: aload 11
      // 168: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 16d: astore 13
      // 16f: aload 13
      // 171: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 176: ifeq 1b7
      // 179: aload 13
      // 17b: lload 4
      // 17d: lconst_0
      // 17e: lcmp
      // 17f: ifle 18c
      // 182: aload 10
      // 184: ifnonnull 1c8
      // 187: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 18c: checkcast net/minecraft/client/model/geom/ModelPart$Cube
      // 18f: astore 14
      // 191: aload 10
      // 193: aload 0
      // 194: aload 14
      // 196: lload 6
      // 198: aload 12
      // 19a: bipush 3
      // 19b: anewarray 4
      // 19e: dup_x1
      // 19f: swap
      // 1a0: bipush 2
      // 1a1: swap
      // 1a2: aastore
      // 1a3: dup_x2
      // 1a4: dup_x2
      // 1a5: pop
      // 1a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a9: bipush 1
      // 1aa: swap
      // 1ab: aastore
      // 1ac: dup_x1
      // 1ad: swap
      // 1ae: bipush 0
      // 1af: swap
      // 1b0: aastore
      // 1b1: invokevirtual a/C0T.t ([Ljava/lang/Object;)V
      // 1b4: ifnull 16f
      // 1b7: aload 3
      // 1b8: checkcast net/minecraft/client/model/geom/ModelPart
      // 1bb: getfield net/minecraft/client/model/geom/ModelPart.children Ljava/util/Map;
      // 1be: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 1c3: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 1c8: astore 12
      // 1ca: aload 12
      // 1cc: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1d1: ifeq 226
      // 1d4: aload 12
      // 1d6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1db: checkcast net/minecraft/client/model/geom/ModelPart
      // 1de: astore 13
      // 1e0: lconst_1
      // 1e1: lload 4
      // 1e3: lcmp
      // 1e4: ifgt 20c
      // 1e7: aload 10
      // 1e9: ifnonnull 22a
      // 1ec: aload 0
      // 1ed: aload 13
      // 1ef: aload 2
      // 1f0: lload 8
      // 1f2: bipush 3
      // 1f3: anewarray 4
      // 1f6: dup_x2
      // 1f7: dup_x2
      // 1f8: pop
      // 1f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fc: bipush 2
      // 1fd: swap
      // 1fe: aastore
      // 1ff: dup_x1
      // 200: swap
      // 201: bipush 1
      // 202: swap
      // 203: aastore
      // 204: dup_x1
      // 205: swap
      // 206: bipush 0
      // 207: swap
      // 208: aastore
      // 209: invokevirtual a/C0T.P ([Ljava/lang/Object;)V
      // 20c: aload 10
      // 20e: ifnull 1ca
      // 211: lload 4
      // 213: lconst_1
      // 214: lcmp
      // 215: iflt 1e7
      // 218: goto 226
      // 21b: ldc2_w -2337812365039389559
      // 21e: lload 4
      // 220: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: athrow
      // 226: aload 2
      // 227: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 22a: return
      // 22b: iload 16
      // 22d: iload 15
      // 22f: ixor
      // 230: sipush 3779
      // 233: ldc2_w 4705795358331525140
      // 236: lload 4
      // 238: lxor
      // 239: invokedynamic b (IJ)I bsm=a/C0T.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: ixor
      // 23f: tableswitch 29 0 3 -233 -136 -357 -136
      // 25c: aconst_null
      // 25d: athrow
      // try (36 -> 41): 42 a/Pl
      // try (39 -> 47): 47 a/Pl
      // try (64 -> 67): 68 a/Pl
      // try (84 -> 93): 94 a/Pl
      // try (99 -> 106): 111 a/Pl
      // try (133 -> 141): 142 a/Pl
      // try (220 -> 248): 253 a/Pl
   }

   private void t(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast net/minecraft/client/model/geom/ModelPart$Cube
      // 012: astore 3
      // 013: pop
      // 014: getstatic a/C0T.a J
      // 017: lload 4
      // 019: lxor
      // 01a: lstore 4
      // 01c: ldc2_w 8251383176645320332
      // 01f: lload 4
      // 021: invokedynamic õ (JJ)[I bsm=a/C0T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 3
      // 027: getfield net/minecraft/client/model/geom/ModelPart$Cube.minX F
      // 02a: aload 3
      // 02b: getfield net/minecraft/client/model/geom/ModelPart$Cube.maxX F
      // 02e: invokestatic java/lang/Math.min (FF)F
      // 031: ldc 16.0
      // 033: fdiv
      // 034: fstore 7
      // 036: aload 3
      // 037: getfield net/minecraft/client/model/geom/ModelPart$Cube.minY F
      // 03a: aload 3
      // 03b: getfield net/minecraft/client/model/geom/ModelPart$Cube.maxY F
      // 03e: invokestatic java/lang/Math.min (FF)F
      // 041: ldc 16.0
      // 043: fdiv
      // 044: fstore 8
      // 046: aload 3
      // 047: getfield net/minecraft/client/model/geom/ModelPart$Cube.minZ F
      // 04a: aload 3
      // 04b: getfield net/minecraft/client/model/geom/ModelPart$Cube.maxZ F
      // 04e: invokestatic java/lang/Math.min (FF)F
      // 051: ldc 16.0
      // 053: fdiv
      // 054: fstore 9
      // 056: aload 3
      // 057: getfield net/minecraft/client/model/geom/ModelPart$Cube.minX F
      // 05a: aload 3
      // 05b: getfield net/minecraft/client/model/geom/ModelPart$Cube.maxX F
      // 05e: invokestatic java/lang/Math.max (FF)F
      // 061: ldc 16.0
      // 063: fdiv
      // 064: fstore 10
      // 066: aload 3
      // 067: getfield net/minecraft/client/model/geom/ModelPart$Cube.minY F
      // 06a: aload 3
      // 06b: getfield net/minecraft/client/model/geom/ModelPart$Cube.maxY F
      // 06e: invokestatic java/lang/Math.max (FF)F
      // 071: ldc 16.0
      // 073: fdiv
      // 074: fstore 11
      // 076: aload 3
      // 077: getfield net/minecraft/client/model/geom/ModelPart$Cube.minZ F
      // 07a: aload 3
      // 07b: getfield net/minecraft/client/model/geom/ModelPart$Cube.maxZ F
      // 07e: invokestatic java/lang/Math.max (FF)F
      // 081: ldc 16.0
      // 083: fdiv
      // 084: fstore 12
      // 086: astore 6
      // 088: fload 10
      // 08a: fload 7
      // 08c: fsub
      // 08d: fstore 13
      // 08f: aload 6
      // 091: fload 11
      // 093: fload 8
      // 095: fsub
      // 096: fstore 14
      // 098: fload 12
      // 09a: fload 9
      // 09c: fsub
      // 09d: fstore 15
      // 09f: fconst_2
      // 0a0: fload 13
      // 0a2: fload 14
      // 0a4: fmul
      // 0a5: fload 13
      // 0a7: fload 15
      // 0a9: fmul
      // 0aa: fadd
      // 0ab: fload 14
      // 0ad: fload 15
      // 0af: fmul
      // 0b0: fadd
      // 0b1: fmul
      // 0b2: fstore 16
      // 0b4: ifnonnull 105
      // 0b7: fload 16
      // 0b9: ldc 1.0E-5
      // 0bb: fcmpg
      // 0bc: lconst_0
      // 0bd: lload 4
      // 0bf: lcmp
      // 0c0: ifge 104
      // 0c3: ifge 0e0
      // 0c6: goto 0d4
      // 0c9: ldc2_w 8251177678930123141
      // 0cc: lload 4
      // 0ce: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: return
      // 0d5: ldc2_w 8251177678930123141
      // 0d8: lload 4
      // 0da: invokedynamic õ (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0T.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: aload 0
      // 0e1: getfield a/C0T.J Ljava/util/List;
      // 0e4: new a/wT
      // 0e7: dup
      // 0e8: aload 1
      // 0e9: bipush 2
      // 0ea: aaload
      // 0eb: checkcast org/joml/Matrix4f
      // 0ee: fload 7
      // 0f0: fload 8
      // 0f2: fload 9
      // 0f4: fload 10
      // 0f6: fload 11
      // 0f8: fload 12
      // 0fa: fload 16
      // 0fc: invokespecial a/wT.<init> (Lorg/joml/Matrix4f;FFFFFFF)V
      // 0ff: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 104: pop
      // 105: return
      // try (96 -> 105): 106 a/Pl
      // try (97 -> 111): 111 a/Pl
   }

   public @NonNull OrderedSubmitNodeCollector order(int var1) {
      return this;
   }

   public <S> void submitModel(
      Model<? super S> var1, S var2, PoseStack var3, RenderType var4, int var5, int var6, int var7, TextureAtlasSprite var8, int var9, CrumblingOverlay var10
   ) {
      long var11 = a ^ 9144274815971L;
      long var13 = var11 ^ 12890854151276L;
      this.P(new Object[]{var1.root(), var3, var13});
   }

   public void submitShadow(PoseStack var1, float var2, List<ShadowPiece> var3) {
   }

   public void submitNameTag(PoseStack var1, Vec3 var2, int var3, Component var4, boolean var5, int var6, CameraRenderState var7) {
   }

   public void submitText(
      PoseStack var1, float var2, float var3, FormattedCharSequence var4, boolean var5, DisplayMode var6, int var7, int var8, int var9, int var10
   ) {
   }

   public void submitFlame(PoseStack var1, EntityRenderState var2, Quaternionf var3) {
   }

   public void submitLeash(PoseStack var1, LeashState var2) {
   }

   public void submitMovingBlock(PoseStack var1, MovingBlockRenderState var2, int var3) {
   }

   public void submitBreakingBlockModel(PoseStack var1, List<BlockStateModelPart> var2, int var3) {
   }

   public void submitBlockModel(PoseStack var1, RenderType var2, List<BlockStateModelPart> var3, int[] var4, int var5, int var6, int var7) {
   }

   public void submitShapeOutline(PoseStack var1, VoxelShape var2, RenderType var3, int var4, float var5, boolean var6) {
   }

   public void submitItem(PoseStack var1, ItemDisplayContext var2, int var3, int var4, int var5, int[] var6, List<BakedQuad> var7, FoilType var8) {
   }

   public void submitCustomGeometry(PoseStack var1, RenderType var2, CustomGeometryRenderer var3) {
   }

   public void submitQuadParticleGroup(QuadParticleRenderState var1) {
   }

   public void submitGizmoPrimitives(Group var1, CameraRenderState var2, boolean var3) {
   }

   static {
      a();
      long var0 = a ^ 19112342438779L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "·Å!\u0091ü\u0087¶\u0089[\u009d\u0004\u0093ê\u0018\u0098Ñ";
      int var7 = "·Å!\u0091ü\u0087¶\u0089[\u009d\u0004\u0093ê\u0018\u0098Ñ".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "úÿ_®2ñh\u000eÉä\u0000\u0018Î0°k";
                  var7 = "úÿ_®2ñh\u000eÉä\u0000\u0018Î0°k".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2395;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/C0T", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/C0T" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 24;
         case 1 -> 48;
         case 2 -> 57;
         case 3 -> 54;
         case 4 -> 26;
         case 5 -> 51;
         case 6 -> 36;
         case 7 -> 53;
         case 8 -> 45;
         case 9 -> 5;
         case 10 -> 2;
         case 11 -> 39;
         case 12 -> 6;
         case 13 -> 63;
         case 14 -> 49;
         case 15 -> 1;
         case 16 -> 18;
         case 17 -> 40;
         case 18 -> 0;
         case 19 -> 46;
         case 20 -> 34;
         case 21 -> 14;
         case 22 -> 20;
         case 23 -> 29;
         case 24 -> 55;
         case 25 -> 37;
         case 26 -> 11;
         case 27 -> 21;
         case 28 -> 27;
         case 29 -> 19;
         case 30 -> 47;
         case 31 -> 58;
         case 32 -> 44;
         case 33 -> 23;
         case 34 -> 8;
         case 35 -> 10;
         case 36 -> 16;
         case 37 -> 62;
         case 38 -> 38;
         case 39 -> 13;
         case 40 -> 33;
         case 41 -> 52;
         case 42 -> 43;
         case 43 -> 42;
         case 44 -> 35;
         case 45 -> 59;
         case 46 -> 4;
         case 47 -> 12;
         case 48 -> 50;
         case 49 -> 28;
         case 50 -> 7;
         case 51 -> 61;
         case 52 -> 15;
         case 53 -> 30;
         case 54 -> 31;
         case 55 -> 17;
         case 56 -> 32;
         case 57 -> 22;
         case 58 -> 9;
         case 59 -> 56;
         case 60 -> 25;
         case 61 -> 60;
         case 62 -> 3;
         default -> 41;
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
      e[0] = "1@.m\u0003";
      e[1] = "\u0017V@0";
      e[2] = "\u000fLD\u0019";
      e[3] = "C*";
      e[4] = "\u0007i!J\u001aI\ff0\u0005{G\u0007m4_";
      e[5] = "\u0003t/\u007f7@R\u007f0\u0000 y\u0017?0`8\u0012\ffn\u00001@\u000ef k*\u0019P\u0006";
      e[6] = "Gc\u001bsP\u0019\u001a\u007f@n=#~(\u001cjO\u0005Fc\u0018fBd";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, C0T.class.getClassLoader());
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
            var12 = b(308459441744969L, 0L);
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
            var23 = b(308459441744969L, 0L);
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
            var23 = b(308459441744969L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'V' && var8 != 'i' && var8 != 'O' && var8 != 195) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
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
         throw new RuntimeException("a/C0T" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
