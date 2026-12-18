package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.EnumMap;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.player.PlayerModelType;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;

class vR implements Ky {
   private final i8 I = new i8();
   private @Nullable Ki V;
   private final Map<PlayerModelType, PlayerModel> D = new EnumMap<>(PlayerModelType.class);
   private static final long a = odd.po(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   @Override
   public @Nullable T o(zr var1, float var2) {
      return vd.D(su.U(var1), var2);
   }

   @Override
   public @Nullable Ra K(CEs param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/vR.a J
      // 03: ldc2_w 84897824857799
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -3069922952013664732
      // 0b: lload 3
      // 0c: invokedynamic À (JJ)I bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: invokestatic a/su.H (La/CEs;)Lnet/minecraft/world/entity/player/Player;
      // 15: astore 7
      // 17: istore 5
      // 19: aload 7
      // 1b: iload 5
      // 1d: ifeq 42
      // 20: instanceof net/minecraft/client/player/AbstractClientPlayer
      // 23: ifeq 54
      // 26: goto 33
      // 29: ldc2_w -3069799790769974850
      // 2c: lload 3
      // 2d: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 7
      // 35: goto 42
      // 38: ldc2_w -3069799790769974850
      // 3b: lload 3
      // 3c: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: checkcast net/minecraft/client/player/AbstractClientPlayer
      // 45: astore 6
      // 47: aload 0
      // 48: getfield a/vR.I La/i8;
      // 4b: aload 6
      // 4d: fload 2
      // 4e: invokevirtual a/i8.c (Lnet/minecraft/client/player/AbstractClientPlayer;F)La/Ra;
      // 51: goto 55
      // 54: aconst_null
      // 55: areturn
      // try (11 -> 16): 17 a/Pl
      // try (14 -> 22): 23 a/Pl
   }

   @Override
   public void P(CEs var1, float var2, bT var3, od var4, float var5) {
      pe.Z(var2, (AbstractClientPlayer)su.H(var1), var3, var4, var5);
   }

   @Override
   public EY X(O9 var1) {
      return new IS(var1);
   }

   @Override
   public AM n() {
      return new lG();
   }

   @Override
   public void a() {
      RW.F();
   }

   @Override
   public void V() {
      RW.X();
      RW.k();
   }

   @Override
   public void z(M3 var1) {
      V3.p.getEntityRenderDispatcher().getItemInHandRenderer().itemUsed(tj.I(var1));
   }

   @Override
   public void U(M3 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/vR.a J
      // 03: ldc2_w 104600092758040
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2613584157144072531
      // 0b: lload 2
      // 0c: invokedynamic À (JJ)I bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 14: invokevirtual net/minecraft/client/Minecraft.getEntityRenderDispatcher ()Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;
      // 17: invokevirtual net/minecraft/client/renderer/entity/EntityRenderDispatcher.getItemInHandRenderer ()Lnet/minecraft/client/renderer/ItemInHandRenderer;
      // 1a: checkcast net/minecraft/client/renderer/ItemInHandRenderer
      // 1d: astore 5
      // 1f: istore 4
      // 21: aload 1
      // 22: getstatic a/M3.i La/M3;
      // 25: if_acmpne 77
      // 28: aload 5
      // 2a: iload 4
      // 2c: ifne 66
      // 2f: goto 3c
      // 32: ldc2_w -2613509116991611039
      // 35: lload 2
      // 36: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: getfield net/minecraft/client/renderer/ItemInHandRenderer.mainHandHeight F
      // 3f: fconst_1
      // 40: fcmpg
      // 41: ifgt c1
      // 44: goto 51
      // 47: ldc2_w -2613509116991611039
      // 4a: lload 2
      // 4b: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 5
      // 53: fconst_1
      // 54: putfield net/minecraft/client/renderer/ItemInHandRenderer.mainHandHeight F
      // 57: aload 5
      // 59: goto 66
      // 5c: ldc2_w -2613509116991611039
      // 5f: lload 2
      // 60: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 69: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 6c: invokevirtual net/minecraft/client/player/LocalPlayer.getMainHandItem ()Lnet/minecraft/world/item/ItemStack;
      // 6f: putfield net/minecraft/client/renderer/ItemInHandRenderer.mainHandItem Lnet/minecraft/world/item/ItemStack;
      // 72: iload 4
      // 74: ifeq c1
      // 77: aload 5
      // 79: iload 4
      // 7b: ifne b5
      // 7e: goto 8b
      // 81: ldc2_w -2613509116991611039
      // 84: lload 2
      // 85: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: getfield net/minecraft/client/renderer/ItemInHandRenderer.offHandHeight F
      // 8e: fconst_1
      // 8f: fcmpg
      // 90: ifgt c1
      // 93: goto a0
      // 96: ldc2_w -2613509116991611039
      // 99: lload 2
      // 9a: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: aload 5
      // a2: fconst_1
      // a3: putfield net/minecraft/client/renderer/ItemInHandRenderer.offHandHeight F
      // a6: aload 5
      // a8: goto b5
      // ab: ldc2_w -2613509116991611039
      // ae: lload 2
      // af: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // b8: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // bb: invokevirtual net/minecraft/client/player/LocalPlayer.getOffhandItem ()Lnet/minecraft/world/item/ItemStack;
      // be: putfield net/minecraft/client/renderer/ItemInHandRenderer.offHandItem Lnet/minecraft/world/item/ItemStack;
      // c1: return
      // try (13 -> 19): 20 a/Pl
      // try (16 -> 28): 29 a/Pl
      // try (24 -> 37): 38 a/Pl
      // try (42 -> 51): 52 a/Pl
      // try (48 -> 60): 61 a/Pl
      // try (56 -> 69): 70 a/Pl
   }

   @Override
   public void c(float param1, LI param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/vR.a J
      // 003: ldc2_w 106123485229746
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 59027621383824
      // 00d: lxor
      // 00e: lstore 5
      // 010: pop2
      // 011: ldc2_w 4111888598431351377
      // 014: lload 3
      // 015: invokedynamic À (JJ)I bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 01d: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 020: invokevirtual net/minecraft/client/renderer/GameRenderer.gameRenderState ()Lnet/minecraft/client/renderer/state/GameRenderState;
      // 023: astore 8
      // 025: istore 7
      // 027: aload 8
      // 029: lload 5
      // 02b: bipush 2
      // 02c: anewarray 4
      // 02f: dup_x2
      // 030: dup_x2
      // 031: pop
      // 032: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 035: bipush 1
      // 036: swap
      // 037: aastore
      // 038: dup_x1
      // 039: swap
      // 03a: bipush 0
      // 03b: swap
      // 03c: aastore
      // 03d: invokestatic a/vR.J ([Ljava/lang/Object;)Z
      // 040: ifne 04e
      // 043: return
      // 044: ldc2_w 4112011760075324875
      // 047: lload 3
      // 048: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 0
      // 04f: iload 7
      // 051: ifeq 075
      // 054: getfield a/vR.V La/Ki;
      // 057: ifnonnull 07f
      // 05a: goto 067
      // 05d: ldc2_w 4112011760075324875
      // 060: lload 3
      // 061: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: aload 0
      // 068: goto 075
      // 06b: ldc2_w 4112011760075324875
      // 06e: lload 3
      // 06f: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: new a/Ki
      // 078: dup
      // 079: invokespecial a/Ki.<init> ()V
      // 07c: putfield a/vR.V La/Ki;
      // 07f: aload 2
      // 080: invokestatic a/ZN.D (La/LI;)Lorg/joml/Matrix4f;
      // 083: astore 9
      // 085: new com/mojang/blaze3d/vertex/PoseStack
      // 088: dup
      // 089: invokespecial com/mojang/blaze3d/vertex/PoseStack.<init> ()V
      // 08c: astore 10
      // 08e: aload 10
      // 090: aload 9
      // 092: new org/joml/Matrix4f
      // 095: dup
      // 096: invokespecial org/joml/Matrix4f.<init> ()V
      // 099: invokevirtual org/joml/Matrix4f.invert (Lorg/joml/Matrix4f;)Lorg/joml/Matrix4f;
      // 09c: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Matrix4fc;)V
      // 09f: aload 8
      // 0a1: getfield net/minecraft/client/renderer/state/GameRenderState.levelRenderState Lnet/minecraft/client/renderer/state/level/LevelRenderState;
      // 0a4: getfield net/minecraft/client/renderer/state/level/LevelRenderState.cameraRenderState Lnet/minecraft/client/renderer/state/level/CameraRenderState;
      // 0a7: astore 11
      // 0a9: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 0ac: getfield net/minecraft/client/Minecraft.gameRenderer Lnet/minecraft/client/renderer/GameRenderer;
      // 0af: checkcast net/minecraft/client/renderer/GameRenderer
      // 0b2: astore 12
      // 0b4: aload 12
      // 0b6: iload 7
      // 0b8: ifeq 0e9
      // 0bb: aload 11
      // 0bd: aload 10
      // 0bf: invokevirtual net/minecraft/client/renderer/GameRenderer.bobHurt (Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V
      // 0c2: aload 8
      // 0c4: getfield net/minecraft/client/renderer/state/GameRenderState.optionsRenderState Lnet/minecraft/client/renderer/state/OptionsRenderState;
      // 0c7: getfield net/minecraft/client/renderer/state/OptionsRenderState.bobView Z
      // 0ca: ifeq 0f0
      // 0cd: goto 0da
      // 0d0: ldc2_w 4112011760075324875
      // 0d3: lload 3
      // 0d4: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aload 12
      // 0dc: goto 0e9
      // 0df: ldc2_w 4112011760075324875
      // 0e2: lload 3
      // 0e3: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: aload 11
      // 0eb: aload 10
      // 0ed: invokevirtual net/minecraft/client/renderer/GameRenderer.bobView (Lnet/minecraft/client/renderer/state/level/CameraRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V
      // 0f0: aload 0
      // 0f1: getfield a/vR.V La/Ki;
      // 0f4: astore 13
      // 0f6: invokestatic com/mojang/blaze3d/systems/RenderSystem.getModelViewStack ()Lorg/joml/Matrix4fStack;
      // 0f9: astore 14
      // 0fb: aload 14
      // 0fd: invokevirtual org/joml/Matrix4fStack.pushMatrix ()Lorg/joml/Matrix4fStack;
      // 100: aload 9
      // 102: invokevirtual org/joml/Matrix4fStack.mul (Lorg/joml/Matrix4fc;)Lorg/joml/Matrix4f;
      // 105: pop
      // 106: aload 13
      // 108: fload 1
      // 109: aload 10
      // 10b: aload 13
      // 10d: invokedynamic run (FLcom/mojang/blaze3d/vertex/PoseStack;La/Ki;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/vR.lambda$drawHand$0 (FLcom/mojang/blaze3d/vertex/PoseStack;La/Ki;)V, ()V ]
      // 112: invokestatic a/C0t.P (La/Ki;Ljava/lang/Runnable;)V
      // 115: aload 13
      // 117: invokevirtual a/Ki.g ()V
      // 11a: aload 14
      // 11c: invokevirtual org/joml/Matrix4fStack.popMatrix ()Lorg/joml/Matrix4fStack;
      // 11f: pop
      // 120: goto 12e
      // 123: astore 15
      // 125: aload 14
      // 127: invokevirtual org/joml/Matrix4fStack.popMatrix ()Lorg/joml/Matrix4fStack;
      // 12a: pop
      // 12b: aload 15
      // 12d: athrow
      // 12e: return
      // try (86 -> 99): 100 a/Pl
      // try (83 -> 93): 94 a/Pl
      // try (44 -> 52): 53 a/Pl
      // try (41 -> 46): 47 a/Pl
      // try (18 -> 37): 37 a/Pl
      // try (117 -> 125): 129 null
      // try (129 -> 130): 129 null
   }

   private static boolean J(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast net/minecraft/client/renderer/state/GameRenderState
      // 11: astore 1
      // 12: pop
      // 13: getstatic a/vR.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w 4333341982265296738
      // 1c: lload 2
      // 1d: invokedynamic À (JJ)I bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 1
      // 23: getfield net/minecraft/client/renderer/state/GameRenderState.levelRenderState Lnet/minecraft/client/renderer/state/level/LevelRenderState;
      // 26: getfield net/minecraft/client/renderer/state/level/LevelRenderState.cameraRenderState Lnet/minecraft/client/renderer/state/level/CameraRenderState;
      // 29: astore 5
      // 2b: istore 4
      // 2d: aload 5
      // 2f: getfield net/minecraft/client/renderer/state/level/CameraRenderState.isPanoramicMode Z
      // 32: iload 4
      // 34: ifeq 5e
      // 37: ifne e4
      // 3a: goto 47
      // 3d: ldc2_w 4333465180224338168
      // 40: lload 2
      // 41: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 1
      // 48: getfield net/minecraft/client/renderer/state/GameRenderState.optionsRenderState Lnet/minecraft/client/renderer/state/OptionsRenderState;
      // 4b: getfield net/minecraft/client/renderer/state/OptionsRenderState.cameraType Lnet/minecraft/client/CameraType;
      // 4e: invokevirtual net/minecraft/client/CameraType.isFirstPerson ()Z
      // 51: goto 5e
      // 54: ldc2_w 4333465180224338168
      // 57: lload 2
      // 58: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: iload 4
      // 60: lload 2
      // 61: lconst_0
      // 62: lcmp
      // 63: ifle 90
      // 66: ifeq 8e
      // 69: ifeq e4
      // 6c: goto 79
      // 6f: ldc2_w 4333465180224338168
      // 72: lload 2
      // 73: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 5
      // 7b: getfield net/minecraft/client/renderer/state/level/CameraRenderState.entityRenderState Lnet/minecraft/client/renderer/state/level/CameraEntityRenderState;
      // 7e: getfield net/minecraft/client/renderer/state/level/CameraEntityRenderState.isSleeping Z
      // 81: goto 8e
      // 84: ldc2_w 4333465180224338168
      // 87: lload 2
      // 88: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: iload 4
      // 90: ifeq b7
      // 93: ifne e4
      // 96: goto a3
      // 99: ldc2_w 4333465180224338168
      // 9c: lload 2
      // 9d: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: aload 1
      // a4: getfield net/minecraft/client/renderer/state/GameRenderState.guiRenderState Lnet/minecraft/client/renderer/state/gui/GuiRenderState;
      // a7: getfield net/minecraft/client/renderer/state/gui/GuiRenderState.isHudHidden Z
      // aa: goto b7
      // ad: ldc2_w 4333465180224338168
      // b0: lload 2
      // b1: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: athrow
      // b7: ifne e4
      // ba: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // bd: getfield net/minecraft/client/Minecraft.gameMode Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;
      // c0: invokevirtual net/minecraft/client/multiplayer/MultiPlayerGameMode.getPlayerMode ()Lnet/minecraft/world/level/GameType;
      // c3: getstatic net/minecraft/world/level/GameType.SPECTATOR Lnet/minecraft/world/level/GameType;
      // c6: if_acmpeq e4
      // c9: goto d6
      // cc: ldc2_w 4333465180224338168
      // cf: lload 2
      // d0: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: athrow
      // d6: bipush 1
      // d7: goto e5
      // da: ldc2_w 4333465180224338168
      // dd: lload 2
      // de: invokedynamic À (Ljava/lang/Object;JJ)La/Pl; bsm=a/vR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: athrow
      // e4: bipush 0
      // e5: ireturn
      // try (25 -> 30): 31 a/Pl
      // try (29 -> 39): 40 a/Pl
      // try (44 -> 51): 52 a/Pl
      // try (50 -> 59): 60 a/Pl
      // try (64 -> 67): 68 a/Pl
      // try (66 -> 75): 76 a/Pl
      // try (80 -> 86): 87 a/Pl
      // try (81 -> 93): 93 a/Pl
   }

   @Override
   public mr B(CEs var1) {
      long var2 = a ^ 117117403076013L;
      long var4 = var2 ^ 24428859847505L;
      return new E7(su.H(var1), var3 -> {
         var4 = a ^ var4;
         long var4x = var4 ^ 122664235721821L;
         return this.D.computeIfAbsent(var3, vR::w);
      });
   }

   private static PlayerModel w(long var0, PlayerModelType var2) {
      var0 = a ^ var0;

      boolean var10000;
      label31: {
         try {
            if (var2 == PlayerModelType.SLIM) {
               var10000 = true;
               break label31;
            }
         } catch (Pl var6) {
            throw a<"À">(var6, -8573798912284750376L, var0);
         }

         var10000 = false;
      }

      boolean var3 = var10000;

      PlayerModel var10001;
      EntityModelSet var10002;
      ModelLayerLocation var10003;
      label23: {
         try {
            var8 = new PlayerModel;
            var10001 = var8;
            var10002 = V3.p.getEntityModels();
            if (var3) {
               var10003 = ModelLayers.PLAYER_SLIM;
               break label23;
            }
         } catch (Pl var5) {
            throw a<"À">(var5, -8573798912284750376L, var0);
         }

         var10003 = ModelLayers.PLAYER;
      }

      var10001./* $VF: Unable to resugar constructor */<init>(var10002.bakeLayer(var10003), var3);
      PlayerModel var4 = var8;
      var4.getHead().offsetScale(new Vector3f(-0.3F, -0.3F, -0.3F));
      return var4;
   }

   static {
      b();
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
         case 0 -> 14;
         case 1 -> 31;
         case 2 -> 19;
         case 3 -> 0;
         case 4 -> 5;
         case 5 -> 25;
         case 6 -> 49;
         case 7 -> 48;
         case 8 -> 23;
         case 9 -> 13;
         case 10 -> 51;
         case 11 -> 20;
         case 12 -> 26;
         case 13 -> 38;
         case 14 -> 50;
         case 15 -> 2;
         case 16 -> 45;
         case 17 -> 43;
         case 18 -> 28;
         case 19 -> 41;
         case 20 -> 30;
         case 21 -> 16;
         case 22 -> 55;
         case 23 -> 60;
         case 24 -> 33;
         case 25 -> 24;
         case 26 -> 15;
         case 27 -> 42;
         case 28 -> 47;
         case 29 -> 8;
         case 30 -> 40;
         case 31 -> 56;
         case 32 -> 62;
         case 33 -> 27;
         case 34 -> 4;
         case 35 -> 59;
         case 36 -> 34;
         case 37 -> 52;
         case 38 -> 18;
         case 39 -> 63;
         case 40 -> 58;
         case 41 -> 21;
         case 42 -> 53;
         case 43 -> 11;
         case 44 -> 29;
         case 45 -> 12;
         case 46 -> 32;
         case 47 -> 3;
         case 48 -> 37;
         case 49 -> 54;
         case 50 -> 35;
         case 51 -> 46;
         case 52 -> 6;
         case 53 -> 22;
         case 54 -> 17;
         case 55 -> 57;
         case 56 -> 39;
         case 57 -> 36;
         case 58 -> 61;
         case 59 -> 7;
         case 60 -> 44;
         case 61 -> 9;
         case 62 -> 10;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      b[0] = "L*\f2";
      b[1] = "\u0007%k5";
      b[2] = "h~\u0015)";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "Ej<R\u007f6Ne-\u001d\u001e8En)G";
      b[5] = "\n\u0013&\u001e#LM\u0016{RRu3K{I8^I\u0014$N<,";
      b[6] = "r^\u0007_V\u00135[Z\u0013'\u0003K\u0006Z\bM\u00011Y\u0005\u000fIs";
      b[7] = ")Y#W\u0011$*\\r%\u0019At\u000evD\u0000pqI\"CpxsY~UA}4\ry%";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, vR.class.getClassLoader());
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
            var12 = b(323125605576551L, 0L);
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
            var23 = b(323125605576551L, 0L);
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
            var23 = b(323125605576551L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 248 && var8 != 204 && var8 != 214) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 192) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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
         throw new RuntimeException("a/vR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
