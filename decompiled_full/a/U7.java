package a;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.DepthStencilState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.vertex.QuadInstance;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.ARGB;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class U7 {
   private static final Direction[] q;
   private static final int o;
   private static final RenderType v;
   private final List<BlockStateModelPart> r;
   private final List<BakedQuad> M;
   private final RandomSource b;
   private final List<wZ> u;
   private final Consumer<wZ> U;
   private final Pose R;
   private final QuadInstance L;
   private C0S<wZ> D;
   private Wy<wZ> G;
   private Ki a;
   private Vec3 C;
   private int F;
   private static final long c = odd.Wt(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map f;
   private static final Object[] g = new Object[13];
   private static final String[] h = new String[13];

   public U7() {
      long var1 = c ^ 23576806372623L;
      super();
      this.r = new ArrayList<>();
      b<"Ç">(5470613536251880446L, var1);
      this.M = new ArrayList<>();

      try {
         this.b = RandomSource.create();
         this.u = new ArrayList<>();
         this.U = this.u::add;
         this.R = new Pose();
         this.L = new QuadInstance();
         this.G = Wy.N();
         this.C = Vec3.ZERO;
         this.L.setLightCoords(a<"q">(12842, 303907302057115953L ^ var1));
         if (b<"Ç">(5470313596034417033L, var1)) {
            b<"Ç">(new int[5], 5470677564060731531L, var1);
         }
      } catch (Pl var4) {
         throw b<"Ç">(var4, 5470491473993947566L, var1);
      }
   }

   public void D(BlockPos param1, BlockState param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/U7.c J
      // 003: ldc2_w 87824256399318
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 74581316651879
      // 00f: lxor
      // 010: lstore 6
      // 012: pop2
      // 013: aload 0
      // 014: getfield a/U7.b Lnet/minecraft/util/RandomSource;
      // 017: aload 2
      // 018: aload 1
      // 019: invokevirtual net/minecraft/world/level/block/state/BlockState.getSeed (Lnet/minecraft/core/BlockPos;)J
      // 01c: invokeinterface net/minecraft/util/RandomSource.setSeed (J)V 3
      // 021: ldc2_w -8560537398011928281
      // 024: lload 4
      // 026: invokedynamic Ç (JJ)[I bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 0
      // 02c: getfield a/U7.r Ljava/util/List;
      // 02f: invokeinterface java/util/List.clear ()V 1
      // 034: astore 8
      // 036: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 039: invokevirtual net/minecraft/client/Minecraft.getModelManager ()Lnet/minecraft/client/resources/model/ModelManager;
      // 03c: invokevirtual net/minecraft/client/resources/model/ModelManager.getBlockStateModelSet ()Lnet/minecraft/client/renderer/block/BlockStateModelSet;
      // 03f: aload 2
      // 040: invokevirtual net/minecraft/client/renderer/block/BlockStateModelSet.get (Lnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/client/renderer/block/dispatch/BlockStateModel;
      // 043: aload 0
      // 044: getfield a/U7.b Lnet/minecraft/util/RandomSource;
      // 047: aload 0
      // 048: getfield a/U7.r Ljava/util/List;
      // 04b: invokeinterface net/minecraft/client/renderer/block/dispatch/BlockStateModel.collectParts (Lnet/minecraft/util/RandomSource;Ljava/util/List;)V 3
      // 050: aload 0
      // 051: getfield a/U7.M Ljava/util/List;
      // 054: invokeinterface java/util/List.clear ()V 1
      // 059: aload 0
      // 05a: getfield a/U7.r Ljava/util/List;
      // 05d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 062: astore 9
      // 064: aload 9
      // 066: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 06b: ifeq 0fe
      // 06e: aload 9
      // 070: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 075: checkcast net/minecraft/client/renderer/block/dispatch/BlockStateModelPart
      // 078: astore 10
      // 07a: aload 8
      // 07c: ifnonnull 11a
      // 07f: getstatic a/U7.q [Lnet/minecraft/core/Direction;
      // 082: astore 11
      // 084: aload 11
      // 086: arraylength
      // 087: istore 12
      // 089: bipush 0
      // 08a: istore 13
      // 08c: iload 13
      // 08e: iload 12
      // 090: if_icmpge 0e7
      // 093: aload 11
      // 095: aload 8
      // 097: ifnonnull 086
      // 09a: iload 13
      // 09c: aaload
      // 09d: astore 14
      // 09f: aload 8
      // 0a1: ifnonnull 0e2
      // 0a4: iload 3
      // 0a5: bipush 1
      // 0a6: aload 14
      // 0a8: invokevirtual net/minecraft/core/Direction.ordinal ()I
      // 0ab: ishl
      // 0ac: iand
      // 0ad: ifeq 0df
      // 0b0: goto 0be
      // 0b3: ldc2_w -8560694644893574281
      // 0b6: lload 4
      // 0b8: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: aload 0
      // 0bf: getfield a/U7.M Ljava/util/List;
      // 0c2: aload 10
      // 0c4: aload 14
      // 0c6: invokeinterface net/minecraft/client/renderer/block/dispatch/BlockStateModelPart.getQuads (Lnet/minecraft/core/Direction;)Ljava/util/List; 2
      // 0cb: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 0d0: pop
      // 0d1: goto 0df
      // 0d4: ldc2_w -8560694644893574281
      // 0d7: lload 4
      // 0d9: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: iinc 13 1
      // 0e2: aload 8
      // 0e4: ifnull 08c
      // 0e7: aload 0
      // 0e8: getfield a/U7.M Ljava/util/List;
      // 0eb: aload 10
      // 0ed: aconst_null
      // 0ee: invokeinterface net/minecraft/client/renderer/block/dispatch/BlockStateModelPart.getQuads (Lnet/minecraft/core/Direction;)Ljava/util/List; 2
      // 0f3: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 0f8: pop
      // 0f9: aload 8
      // 0fb: ifnull 064
      // 0fe: aload 0
      // 0ff: getfield a/U7.r Ljava/util/List;
      // 102: aload 8
      // 104: ifnonnull 13c
      // 107: invokeinterface java/util/List.clear ()V 1
      // 10c: goto 11a
      // 10f: ldc2_w -8560694644893574281
      // 112: lload 4
      // 114: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: aload 0
      // 11b: getfield a/U7.M Ljava/util/List;
      // 11e: invokeinterface java/util/List.isEmpty ()Z 1
      // 123: ifeq 132
      // 126: return
      // 127: ldc2_w -8560694644893574281
      // 12a: lload 4
      // 12c: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 135: invokevirtual net/minecraft/client/Minecraft.getBlockColors ()Lnet/minecraft/client/color/block/BlockColors;
      // 138: aload 2
      // 139: invokevirtual net/minecraft/client/color/block/BlockColors.getTintSources (Lnet/minecraft/world/level/block/state/BlockState;)Ljava/util/List;
      // 13c: astore 9
      // 13e: aload 9
      // 140: invokeinterface java/util/List.size ()I 1
      // 145: newarray 10
      // 147: astore 10
      // 149: bipush 0
      // 14a: istore 11
      // 14c: iload 11
      // 14e: aload 10
      // 150: arraylength
      // 151: if_icmpge 17a
      // 154: aload 10
      // 156: iload 11
      // 158: aload 9
      // 15a: iload 11
      // 15c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 161: checkcast net/minecraft/client/color/block/BlockTintSource
      // 164: aload 2
      // 165: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 168: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 16b: aload 1
      // 16c: invokeinterface net/minecraft/client/color/block/BlockTintSource.colorInWorld (Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/client/renderer/block/BlockAndTintGetter;Lnet/minecraft/core/BlockPos;)I 4
      // 171: iastore
      // 172: aload 8
      // 174: iinc 11 1
      // 177: ifnull 14c
      // 17a: aload 0
      // 17b: getfield a/U7.M Ljava/util/List;
      // 17e: bipush 0
      // 17f: anewarray 15
      // 182: invokeinterface java/util/List.toArray ([Ljava/lang/Object;)[Ljava/lang/Object; 2
      // 187: checkcast [Lnet/minecraft/client/resources/model/geometry/BakedQuad;
      // 18a: astore 11
      // 18c: aload 0
      // 18d: getfield a/U7.M Ljava/util/List;
      // 190: invokeinterface java/util/List.clear ()V 1
      // 195: aload 11
      // 197: arraylength
      // 198: newarray 10
      // 19a: astore 12
      // 19c: bipush 0
      // 19d: istore 13
      // 19f: iload 13
      // 1a1: aload 11
      // 1a3: arraylength
      // 1a4: if_icmpge 245
      // 1a7: aload 11
      // 1a9: iload 13
      // 1ab: aaload
      // 1ac: astore 14
      // 1ae: aload 14
      // 1b0: invokevirtual net/minecraft/client/resources/model/geometry/BakedQuad.materialInfo ()Lnet/minecraft/client/resources/model/geometry/BakedQuad$MaterialInfo;
      // 1b3: invokevirtual net/minecraft/client/resources/model/geometry/BakedQuad$MaterialInfo.tintIndex ()I
      // 1b6: istore 15
      // 1b8: iload 15
      // 1ba: aload 8
      // 1bc: ifnonnull 1d2
      // 1bf: iflt 201
      // 1c2: goto 1d0
      // 1c5: ldc2_w -8560694644893574281
      // 1c8: lload 4
      // 1ca: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: athrow
      // 1d0: iload 15
      // 1d2: aload 8
      // 1d4: ifnonnull 1fe
      // 1d7: aload 10
      // 1d9: arraylength
      // 1da: if_icmpge 201
      // 1dd: goto 1eb
      // 1e0: ldc2_w -8560694644893574281
      // 1e3: lload 4
      // 1e5: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: athrow
      // 1eb: aload 10
      // 1ed: iload 15
      // 1ef: iaload
      // 1f0: goto 1fe
      // 1f3: ldc2_w -8560694644893574281
      // 1f6: lload 4
      // 1f8: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: athrow
      // 1fe: goto 202
      // 201: bipush -1
      // 202: istore 16
      // 204: aload 14
      // 206: invokevirtual net/minecraft/client/resources/model/geometry/BakedQuad.materialInfo ()Lnet/minecraft/client/resources/model/geometry/BakedQuad$MaterialInfo;
      // 209: invokevirtual net/minecraft/client/resources/model/geometry/BakedQuad$MaterialInfo.shade ()Z
      // 20c: ifeq 22e
      // 20f: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 212: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 215: invokevirtual net/minecraft/client/multiplayer/ClientLevel.cardinalLighting ()Lnet/minecraft/world/level/CardinalLighting;
      // 218: aload 14
      // 21a: invokevirtual net/minecraft/client/resources/model/geometry/BakedQuad.direction ()Lnet/minecraft/core/Direction;
      // 21d: invokevirtual net/minecraft/world/level/CardinalLighting.byFace (Lnet/minecraft/core/Direction;)F
      // 220: goto 22f
      // 223: ldc2_w -8560694644893574281
      // 226: lload 4
      // 228: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: athrow
      // 22e: fconst_1
      // 22f: fstore 17
      // 231: aload 8
      // 233: aload 12
      // 235: iload 13
      // 237: iload 16
      // 239: fload 17
      // 23b: invokestatic net/minecraft/util/ARGB.scaleRGB (IF)I
      // 23e: iastore
      // 23f: iinc 13 1
      // 242: ifnull 19f
      // 245: aload 2
      // 246: aload 1
      // 247: invokevirtual net/minecraft/world/level/block/state/BlockState.getOffset (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/Vec3;
      // 24a: astore 13
      // 24c: aload 0
      // 24d: new a/wZ
      // 250: dup
      // 251: aload 1
      // 252: invokevirtual net/minecraft/core/BlockPos.getX ()I
      // 255: i2d
      // 256: aload 13
      // 258: getfield net/minecraft/world/phys/Vec3.x D
      // 25b: dadd
      // 25c: aload 1
      // 25d: invokevirtual net/minecraft/core/BlockPos.getY ()I
      // 260: i2d
      // 261: aload 13
      // 263: getfield net/minecraft/world/phys/Vec3.y D
      // 266: dadd
      // 267: aload 1
      // 268: invokevirtual net/minecraft/core/BlockPos.getZ ()I
      // 26b: i2d
      // 26c: aload 13
      // 26e: getfield net/minecraft/world/phys/Vec3.z D
      // 271: dadd
      // 272: aload 11
      // 274: aload 12
      // 276: invokespecial a/wZ.<init> (DDD[Lnet/minecraft/client/resources/model/geometry/BakedQuad;[I)V
      // 279: lload 6
      // 27b: bipush 2
      // 27c: anewarray 4
      // 27f: dup_x2
      // 280: dup_x2
      // 281: pop
      // 282: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 285: bipush 1
      // 286: swap
      // 287: aastore
      // 288: dup_x1
      // 289: swap
      // 28a: bipush 0
      // 28b: swap
      // 28c: aastore
      // 28d: invokevirtual a/U7.E ([Ljava/lang/Object;)V
      // 290: return
      // try (65 -> 74): 75 a/Pl
      // try (67 -> 86): 87 a/Pl
      // try (103 -> 108): 109 a/Pl
      // try (113 -> 118): 118 a/Pl
      // try (180 -> 184): 185 a/Pl
      // try (190 -> 195): 196 a/Pl
      // try (192 -> 203): 204 a/Pl
      // try (211 -> 222): 222 a/Pl
   }

   public void C(Vec3 param1, float param2, wl param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/U7.c J
      // 003: ldc2_w 91121276719060
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 139651327050457
      // 00f: lxor
      // 010: lstore 6
      // 012: pop2
      // 013: ldc2_w -1067140182647301851
      // 016: lload 4
      // 018: invokedynamic Ç (JJ)[I bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: astore 8
      // 01f: aload 0
      // 020: aload 8
      // 022: ifnonnull 080
      // 025: getfield a/U7.D La/C0S;
      // 028: ifnull 057
      // 02b: goto 039
      // 02e: ldc2_w -1067264410775854219
      // 031: lload 4
      // 033: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: aload 0
      // 03a: aload 0
      // 03b: getfield a/U7.D La/C0S;
      // 03e: invokevirtual a/C0S.P ()La/Wy;
      // 041: putfield a/U7.G La/Wy;
      // 044: aload 0
      // 045: aconst_null
      // 046: putfield a/U7.D La/C0S;
      // 049: goto 057
      // 04c: ldc2_w -1067264410775854219
      // 04f: lload 4
      // 051: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: aload 0
      // 058: getfield a/U7.u Ljava/util/List;
      // 05b: invokeinterface java/util/List.clear ()V 1
      // 060: aload 0
      // 061: aload 8
      // 063: ifnonnull 098
      // 066: getfield a/U7.G La/Wy;
      // 069: aload 3
      // 06a: aload 0
      // 06b: getfield a/U7.U Ljava/util/function/Consumer;
      // 06e: invokevirtual a/Wy.e (La/wl;Ljava/util/function/Consumer;)V
      // 071: aload 0
      // 072: goto 080
      // 075: ldc2_w -1067264410775854219
      // 078: lload 4
      // 07a: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: getfield a/U7.u Ljava/util/List;
      // 083: invokeinterface java/util/List.isEmpty ()Z 1
      // 088: ifeq 097
      // 08b: return
      // 08c: ldc2_w -1067264410775854219
      // 08f: lload 4
      // 091: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 0
      // 098: aload 8
      // 09a: ifnonnull 100
      // 09d: getfield a/U7.a La/Ki;
      // 0a0: ifnonnull 0ca
      // 0a3: goto 0b1
      // 0a6: ldc2_w -1067264410775854219
      // 0a9: lload 4
      // 0ab: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: new a/Ki
      // 0b5: dup
      // 0b6: invokespecial a/Ki.<init> ()V
      // 0b9: putfield a/U7.a La/Ki;
      // 0bc: goto 0ca
      // 0bf: ldc2_w -1067264410775854219
      // 0c2: lload 4
      // 0c4: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: aload 0
      // 0cb: aload 1
      // 0cc: putfield a/U7.C Lnet/minecraft/world/phys/Vec3;
      // 0cf: aload 0
      // 0d0: fload 2
      // 0d1: fconst_0
      // 0d2: fconst_1
      // 0d3: invokestatic java/lang/Math.clamp (FFF)F
      // 0d6: ldc_w 255.0
      // 0d9: fmul
      // 0da: invokestatic java/lang/Math.round (F)I
      // 0dd: putfield a/U7.F I
      // 0e0: aload 0
      // 0e1: getfield a/U7.a La/Ki;
      // 0e4: invokevirtual a/Ki.u ()Lnet/minecraft/client/renderer/SubmitNodeStorage;
      // 0e7: invokestatic a/C02.h ()Lcom/mojang/blaze3d/vertex/PoseStack;
      // 0ea: getstatic a/U7.v Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 0ed: aload 0
      // 0ee: lload 6
      // 0f0: invokedynamic render (La/U7;J)Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V, a/U7.r (JLcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V, (Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V ]
      // 0f5: invokevirtual net/minecraft/client/renderer/SubmitNodeStorage.submitCustomGeometry (Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;Lnet/minecraft/client/renderer/SubmitNodeCollector$CustomGeometryRenderer;)V
      // 0f8: aload 0
      // 0f9: getfield a/U7.a La/Ki;
      // 0fc: invokevirtual a/Ki.g ()V
      // 0ff: aload 0
      // 100: getfield a/U7.a La/Ki;
      // 103: invokevirtual a/Ki.L ()V
      // 106: goto 115
      // 109: astore 9
      // 10b: aload 0
      // 10c: getfield a/U7.a La/Ki;
      // 10f: invokevirtual a/Ki.L ()V
      // 112: aload 9
      // 114: athrow
      // 115: return
      // try (65 -> 77): 78 a/Pl
      // try (63 -> 67): 68 a/Pl
      // try (54 -> 58): 58 a/Pl
      // try (37 -> 49): 50 a/Pl
      // try (17 -> 32): 33 a/Pl
      // try (14 -> 19): 20 a/Pl
      // try (103 -> 106): 110 null
      // try (110 -> 111): 110 null
   }

   public void v() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/U7.c J
      // 03: ldc2_w 137012926670636
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7365373395916721699
      // 0b: lload 1
      // 0c: invokedynamic Ç (JJ)[I bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: aconst_null
      // 13: putfield a/U7.D La/C0S;
      // 16: astore 3
      // 17: aload 0
      // 18: aload 3
      // 19: ifnonnull 5f
      // 1c: invokestatic a/Wy.N ()La/Wy;
      // 1f: putfield a/U7.G La/Wy;
      // 22: aload 0
      // 23: getfield a/U7.u Ljava/util/List;
      // 26: invokeinterface java/util/List.clear ()V 1
      // 2b: aload 0
      // 2c: getfield a/U7.r Ljava/util/List;
      // 2f: invokeinterface java/util/List.clear ()V 1
      // 34: aload 0
      // 35: getfield a/U7.M Ljava/util/List;
      // 38: invokeinterface java/util/List.clear ()V 1
      // 3d: aload 0
      // 3e: getfield a/U7.a La/Ki;
      // 41: ifnull 65
      // 44: goto 51
      // 47: ldc2_w -7365497624128943219
      // 4a: lload 1
      // 4b: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 0
      // 52: goto 5f
      // 55: ldc2_w -7365497624128943219
      // 58: lload 1
      // 59: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: getfield a/U7.a La/Ki;
      // 62: invokevirtual a/Ki.L ()V
      // 65: return
      // try (11 -> 28): 29 a/Pl
      // try (14 -> 34): 35 a/Pl
   }

   private void E(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/wZ
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/U7.c J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: ldc_w Infinity
      // 01c: fstore 6
      // 01e: ldc_w Infinity
      // 021: fstore 7
      // 023: ldc_w Infinity
      // 026: fstore 8
      // 028: ldc2_w 4374116154840306854
      // 02b: lload 3
      // 02c: invokedynamic Ç (JJ)[I bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc_w -Infinity
      // 034: fstore 9
      // 036: ldc_w -Infinity
      // 039: fstore 10
      // 03b: astore 5
      // 03d: ldc_w -Infinity
      // 040: fstore 11
      // 042: aload 2
      // 043: getfield a/wZ.CA [Lnet/minecraft/client/resources/model/geometry/BakedQuad;
      // 046: astore 12
      // 048: aload 12
      // 04a: arraylength
      // 04b: istore 13
      // 04d: bipush 0
      // 04e: istore 14
      // 050: iload 14
      // 052: iload 13
      // 054: if_icmpge 0ec
      // 057: aload 12
      // 059: iload 14
      // 05b: aaload
      // 05c: astore 15
      // 05e: aload 5
      // 060: ifnonnull 15a
      // 063: bipush 0
      // 064: istore 16
      // 066: iload 16
      // 068: bipush 4
      // 069: if_icmpge 0dc
      // 06c: aload 15
      // 06e: iload 16
      // 070: invokevirtual net/minecraft/client/resources/model/geometry/BakedQuad.position (I)Lorg/joml/Vector3fc;
      // 073: astore 17
      // 075: aload 5
      // 077: fload 6
      // 079: aload 17
      // 07b: invokeinterface org/joml/Vector3fc.x ()F 1
      // 080: invokestatic java/lang/Math.min (FF)F
      // 083: fstore 6
      // 085: lconst_1
      // 086: lload 3
      // 087: lcmp
      // 088: ifge 0e9
      // 08b: fload 7
      // 08d: aload 17
      // 08f: invokeinterface org/joml/Vector3fc.y ()F 1
      // 094: invokestatic java/lang/Math.min (FF)F
      // 097: fstore 7
      // 099: ifnonnull 0e7
      // 09c: fload 8
      // 09e: aload 17
      // 0a0: invokeinterface org/joml/Vector3fc.z ()F 1
      // 0a5: invokestatic java/lang/Math.min (FF)F
      // 0a8: fstore 8
      // 0aa: aload 5
      // 0ac: fload 9
      // 0ae: aload 17
      // 0b0: invokeinterface org/joml/Vector3fc.x ()F 1
      // 0b5: invokestatic java/lang/Math.max (FF)F
      // 0b8: fstore 9
      // 0ba: fload 10
      // 0bc: aload 17
      // 0be: invokeinterface org/joml/Vector3fc.y ()F 1
      // 0c3: invokestatic java/lang/Math.max (FF)F
      // 0c6: fstore 10
      // 0c8: fload 11
      // 0ca: aload 17
      // 0cc: invokeinterface org/joml/Vector3fc.z ()F 1
      // 0d1: invokestatic java/lang/Math.max (FF)F
      // 0d4: fstore 11
      // 0d6: iinc 16 1
      // 0d9: ifnull 066
      // 0dc: ldc2_w -5654386920706956973
      // 0df: lload 3
      // 0e0: lcmp
      // 0e1: ifgt 0e7
      // 0e4: iinc 14 1
      // 0e7: aload 5
      // 0e9: ifnull 050
      // 0ec: ldc2_w 5674019457526240683
      // 0ef: lload 3
      // 0f0: lcmp
      // 0f1: iflt 15a
      // 0f4: aload 0
      // 0f5: aload 5
      // 0f7: ifnonnull 122
      // 0fa: getfield a/U7.D La/C0S;
      // 0fd: ifnonnull 121
      // 100: goto 10d
      // 103: ldc2_w 4373956707710611190
      // 106: lload 3
      // 107: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: aload 0
      // 10e: invokestatic a/Wy.n ()La/C0S;
      // 111: putfield a/U7.D La/C0S;
      // 114: goto 121
      // 117: ldc2_w 4373956707710611190
      // 11a: lload 3
      // 11b: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/U7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: aload 0
      // 122: getfield a/U7.D La/C0S;
      // 125: aload 2
      // 126: aload 2
      // 127: getfield a/wZ.OU D
      // 12a: fload 6
      // 12c: f2d
      // 12d: dadd
      // 12e: aload 2
      // 12f: getfield a/wZ.O9 D
      // 132: fload 7
      // 134: f2d
      // 135: dadd
      // 136: aload 2
      // 137: getfield a/wZ.OH D
      // 13a: fload 8
      // 13c: f2d
      // 13d: dadd
      // 13e: aload 2
      // 13f: getfield a/wZ.OU D
      // 142: fload 9
      // 144: f2d
      // 145: dadd
      // 146: aload 2
      // 147: getfield a/wZ.O9 D
      // 14a: fload 10
      // 14c: f2d
      // 14d: dadd
      // 14e: aload 2
      // 14f: getfield a/wZ.OH D
      // 152: fload 11
      // 154: f2d
      // 155: dadd
      // 156: invokevirtual a/C0S.a (Ljava/lang/Object;DDDDDD)La/C0S;
      // 159: pop
      // 15a: return
      // try (109 -> 114): 115 a/Pl
      // try (112 -> 122): 123 a/Pl
   }

   private void r(long var1, Pose var3, VertexConsumer var4) {
      var1 = c ^ var1;
      int[] var10000 = b<"Ç">(5552897244322899226L, var1);
      Iterator var6 = this.u.iterator();
      int[] var5 = var10000;

      while (var6.hasNext()) {
         Object var12 = var6.next();

         label35:
         while (true) {
            wZ var7 = (wZ)var12;
            this.R.set(var3);
            this.R.translate((float)(var7.OU - this.C.x), (float)(var7.O9 - this.C.y), (float)(var7.OH - this.C.z));
            BakedQuad[] var8 = var7.CA;
            int[] var9 = var7.LE;

            do {
               int var10 = 0;

               while (var10 < var8.length) {
                  var12 = this.L;
                  if (var5 != null) {
                     continue label35;
                  }

                  this.L.setColor(ARGB.color(this.F, var9[var10]));
                  if (var1 < 1L) {
                     break;
                  }

                  var4.putBakedQuad(this.R, var8[var10], this.L);
                  var10++;
                  if (var5 != null) {
                     break;
                  }
               }
            } while (1L >= var1);

            if (var5 != null) {
               return;
            }
            break;
         }
      }
   }

   static {
      long var20 = c ^ 72552269816478L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[4];
      int var17 = 0;
      String var16 = "Y\u001d_Ô\u0014Ô\u001b\u0081ìÀ\fh³\níÅ °æ·s¬·\u0000'Û}\u008dW]Í\u0012¾\u0089w2\u009e\u0098Hãv°\u009aqn1\u0099øU";
      int var18 = "Y\u001d_Ô\u0014Ô\u001b\u0081ìÀ\fh³\níÅ °æ·s¬·\u0000'Û}\u008dW]Í\u0012¾\u0089w2\u009e\u0098Hãv°\u009aqn1\u0099øU".length();
      char var15 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var16.substring(++var23, var23 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var33;
                  if ((var23 += var15) >= var18) {
                     f = new HashMap(13);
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
                     String var4 = "\u001fãUèTÁæ*à¿û\u001eÀ\u0081Wc";
                     int var5 = "\u001fãUèTÁæ*à¿û\u001eÀ\u0081Wc".length();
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
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     d = var6;
                     e = new ConcurrentHashMap();
                     o = a<"q">(7295, var20 ^ 9025960583984986356L);
                     q = Direction.values();
                     v = RenderType.create(
                        var11[2],
                        RenderSetup.builder(
                              RenderPipeline.builder(new Snippet[]{RenderPipelines.BLOCK_SNIPPET})
                                 .withLocation(var11[1])
                                 .withShaderDefine(var11[3], 0.1F)
                                 .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
                                 .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
                                 .withCull(false)
                                 .build()
                           )
                           .withTexture(var11[0], TextureAtlas.LOCATION_BLOCKS)
                           .useLightmap()
                           .createRenderSetup()
                     );
                     return;
                  }

                  var15 = var16.charAt(var23);
                  break;
               default:
                  var11[var17++] = var33;
                  if ((var23 += var15) < var18) {
                     var15 = var16.charAt(var23);
                     continue label45;
                  }

                  var16 = "ÚBË\u0002\u000fóÉ¦T[\u001a\u001fÚ\rÊ\u0095|.\u0091ø·³~r\u0010N¦5Zä¬\u0082VóZO\u0090A¿7ý";
                  var18 = "ÚBË\u0002\u000fóÉ¦T[\u001a\u001fÚ\rÊ\u0095|.\u0091ø·³~r\u0010N¦5Zä¬\u0082VóZO\u0090A¿7ý".length();
                  var15 = 24;
                  var23 = -1;
            }

            var24 = var16.substring(++var23, var23 + var15);
            var10001 = 0;
         }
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30962;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/U7", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/U7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 49;
         case 1 -> 47;
         case 2 -> 62;
         case 3 -> 41;
         case 4 -> 53;
         case 5 -> 32;
         case 6 -> 10;
         case 7 -> 13;
         case 8 -> 56;
         case 9 -> 63;
         case 10 -> 5;
         case 11 -> 22;
         case 12 -> 23;
         case 13 -> 50;
         case 14 -> 34;
         case 15 -> 1;
         case 16 -> 28;
         case 17 -> 61;
         case 18 -> 14;
         case 19 -> 3;
         case 20 -> 46;
         case 21 -> 27;
         case 22 -> 26;
         case 23 -> 52;
         case 24 -> 37;
         case 25 -> 38;
         case 26 -> 36;
         case 27 -> 40;
         case 28 -> 17;
         case 29 -> 42;
         case 30 -> 54;
         case 31 -> 12;
         case 32 -> 33;
         case 33 -> 11;
         case 34 -> 9;
         case 35 -> 25;
         case 36 -> 39;
         case 37 -> 58;
         case 38 -> 59;
         case 39 -> 51;
         case 40 -> 7;
         case 41 -> 15;
         case 42 -> 6;
         case 43 -> 24;
         case 44 -> 8;
         case 45 -> 18;
         case 46 -> 20;
         case 47 -> 29;
         case 48 -> 0;
         case 49 -> 45;
         case 50 -> 2;
         case 51 -> 48;
         case 52 -> 4;
         case 53 -> 57;
         case 54 -> 44;
         case 55 -> 16;
         case 56 -> 31;
         case 57 -> 21;
         case 58 -> 55;
         case 59 -> 35;
         case 60 -> 19;
         case 61 -> 60;
         case 62 -> 43;
         default -> 30;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "`\\a\u000e";
      g[1] = "Y?t1";
      g[2] = "}Tap";
      g[3] = "fh";
      g[4] = "\u001d,lx";
      g[5] = boolean.class;
      h[5] = "java/lang/Boolean";
      g[6] = ":\u0016";
      g[7] = void.class;
      h[7] = "java/lang/Void";
      g[8] = "aqb\u000fHRj~s@)\\auw\u001a";
      g[9] = "\u0011'd4\u0007@D1\"^\u001f)U60=\u000eU\u0017a>^\tGG;%\"K\u0010IX";
      g[10] = ")\u0006Di\u0015l{\u0000A3v\r\u0010BW7\t6k\u0006Bd\u000bR-E\u00017\fmk\u0014Grv";
      g[11] = "\u001d\b)w\u007fmO\u000e,-\u001c\u0014$L:)c7_\b/zaS";
      g[12] = "S\u0003\u0000K\n\u0003Q\u0004\u000fAmYh\u0006\u0003\u001e\u0012^\u0014G\u0002C\u00139";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, U7.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(594568768584139L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(594568768584139L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(594568768584139L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 163 && var8 != 'V' && var8 != 255 && var8 != 'a') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 212) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 199) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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
         throw new RuntimeException("a/U7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
