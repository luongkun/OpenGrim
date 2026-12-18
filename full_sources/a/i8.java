package a;

import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.floats.FloatArrayList;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;

public class i8 {
   private final QI K = new QI();
   private final PoseStack D = new PoseStack();
   private final Matrix4f f = new Matrix4f();
   private final Vector4f T = new Vector4f();
   private float @Nullable [] L;
   private float @Nullable [] G;
   private static final long a = odd.eu(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   public @Nullable Ra c(AbstractClientPlayer var1, float var2) {
      long var3 = a ^ 133626028418449L;
      long var5 = var3 ^ 8182716127271L;
      long var7 = var3 ^ 72917778253248L;
      long var9 = var3 ^ 83349154965353L;
      AvatarRenderer var12 = V3.p.getEntityRenderDispatcher().getPlayerRenderer(var1);
      int[] var10000 = a<"ü">(-3286339195990735576L, var3);
      Object[] var10006 = new Object[]{null, null, null, var9};
      var10006[2] = var2;
      var10006[1] = var1;
      var10006[0] = var12;
      AvatarRenderState var13 = X(var10006);
      int[] var11 = var10000;
      Vec3 var14 = V3.p.gameRenderer.mainCamera().position();
      Vec3 var15 = var1.getPosition(var2);
      Vec3 var16 = var12.getRenderOffset(var13);
      float var17 = (float)(var15.x + var16.x - var14.x);
      float var18 = (float)(var15.y + var16.y - var14.y);
      float var19 = (float)(var15.z + var16.z - var14.z);
      this.D.setIdentity();
      this.D.scale(var13.scale, var13.scale, var13.scale);
      PoseStack var10001 = this.D;
      U(new Object[]{var7, var10001, var13});
      this.D.scale(-1.0F, -1.0F, 1.0F);
      this.D.scale(0.9375F, 0.9375F, 0.9375F);
      this.D.translate(0.0F, -1.501F, 0.0F);
      C02.J(this.f).translate(var17, var18, var19).mul(this.D.last().pose());
      float[] var20 = this.E(new Object[]{var5, var1});
      this.K.W();
      byte var21 = 0;

      while (true) {
         if (var21 < var20.length) {
            try {
               var24 = this;
               if (var11 != null) {
                  break;
               }

               this.T.set(var20[var21], var20[var21 + 1], var20[var21 + 2], 1.0F).mul(this.f);
               C02.a(this.T, this.K);
               var21 += 3;
               if (var11 == null) {
                  continue;
               }
            } catch (Pl var22) {
               throw a<"ü">(var22, -3286456216613068816L, var3);
            }

            label30: {
               try {
                  if (a<"ü">(-3286275456801445437L, var3)) {
                     var25 = false;
                     break label30;
                  }
               } catch (Pl var23) {
                  throw a<"ü">(var23, -3286456216613068816L, var3);
               }

               var25 = true;
            }

            a<"ü">(var25, -3286399456370429023L, var3);
         }

         var24 = this;
         break;
      }

      return var24.K.z();
   }

   private static AvatarRenderState X(Object[] param0) {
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
      // 04: checkcast net/minecraft/client/player/AbstractClientPlayer
      // 07: astore 3
      // 08: dup
      // 09: bipush 3
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 4
      // 13: pop
      // 14: getstatic a/i8.a J
      // 17: lload 4
      // 19: lxor
      // 1a: lstore 4
      // 1c: ldc2_w -4397028871849732682
      // 1f: lload 4
      // 21: invokedynamic ü (JJ)[I bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: aload 3
      // 27: invokestatic a/NW.p (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/client/renderer/entity/state/EntityRenderState;
      // 2a: astore 8
      // 2c: astore 6
      // 2e: aload 8
      // 30: aload 6
      // 32: ifnonnull 59
      // 35: instanceof net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 38: ifeq 61
      // 3b: goto 49
      // 3e: ldc2_w -4397159086586441874
      // 41: lload 4
      // 43: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 8
      // 4b: goto 59
      // 4e: ldc2_w -4397159086586441874
      // 51: lload 4
      // 53: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: checkcast net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 5c: astore 7
      // 5e: aload 7
      // 60: areturn
      // 61: new net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 64: dup
      // 65: invokespecial net/minecraft/client/renderer/entity/state/AvatarRenderState.<init> ()V
      // 68: astore 7
      // 6a: aload 0
      // 6b: bipush 0
      // 6c: aaload
      // 6d: checkcast net/minecraft/client/renderer/entity/player/AvatarRenderer
      // 70: aload 3
      // 71: aload 7
      // 73: aload 0
      // 74: bipush 2
      // 75: aaload
      // 76: checkcast java/lang/Float
      // 79: invokevirtual java/lang/Float.floatValue ()F
      // 7c: invokevirtual net/minecraft/client/renderer/entity/player/AvatarRenderer.extractRenderState (Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V
      // 7f: aload 7
      // 81: areturn
      // try (24 -> 29): 30 a/Pl
      // try (27 -> 35): 36 a/Pl
   }

   private float[] E(Object[] param1) {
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
      // 0c: getstatic a/i8.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -4776963272569525512
      // 15: lload 2
      // 16: invokedynamic ü (JJ)[I bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 5
      // 1d: aload 1
      // 1e: bipush 1
      // 1f: aaload
      // 20: checkcast net/minecraft/client/player/AbstractClientPlayer
      // 23: invokevirtual net/minecraft/client/player/AbstractClientPlayer.getSkin ()Lnet/minecraft/world/entity/player/PlayerSkin;
      // 26: invokevirtual net/minecraft/world/entity/player/PlayerSkin.model ()Lnet/minecraft/world/entity/player/PlayerModelType;
      // 29: getstatic net/minecraft/world/entity/player/PlayerModelType.SLIM Lnet/minecraft/world/entity/player/PlayerModelType;
      // 2c: if_acmpne 8b
      // 2f: aload 0
      // 30: aload 5
      // 32: ifnonnull 87
      // 35: goto 42
      // 38: ldc2_w -4777074950265163744
      // 3b: lload 2
      // 3c: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: getfield a/i8.G [F
      // 45: ifnonnull 86
      // 48: goto 55
      // 4b: ldc2_w -4777074950265163744
      // 4e: lload 2
      // 4f: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: new net/minecraft/client/model/player/PlayerModel
      // 59: dup
      // 5a: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 5d: invokevirtual net/minecraft/client/Minecraft.getEntityModels ()Lnet/minecraft/client/model/geom/EntityModelSet;
      // 60: getstatic net/minecraft/client/model/geom/ModelLayers.PLAYER_SLIM Lnet/minecraft/client/model/geom/ModelLayerLocation;
      // 63: invokevirtual net/minecraft/client/model/geom/EntityModelSet.bakeLayer (Lnet/minecraft/client/model/geom/ModelLayerLocation;)Lnet/minecraft/client/model/geom/ModelPart;
      // 66: bipush 1
      // 67: invokespecial net/minecraft/client/model/player/PlayerModel.<init> (Lnet/minecraft/client/model/geom/ModelPart;Z)V
      // 6a: bipush 1
      // 6b: anewarray 4
      // 6e: dup_x1
      // 6f: swap
      // 70: bipush 0
      // 71: swap
      // 72: aastore
      // 73: invokestatic a/i8.h ([Ljava/lang/Object;)[F
      // 76: putfield a/i8.G [F
      // 79: goto 86
      // 7c: ldc2_w -4777074950265163744
      // 7f: lload 2
      // 80: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 0
      // 87: getfield a/i8.G [F
      // 8a: areturn
      // 8b: aload 0
      // 8c: aload 5
      // 8e: ifnonnull d6
      // 91: getfield a/i8.L [F
      // 94: ifnonnull d5
      // 97: goto a4
      // 9a: ldc2_w -4777074950265163744
      // 9d: lload 2
      // 9e: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: aload 0
      // a5: new net/minecraft/client/model/player/PlayerModel
      // a8: dup
      // a9: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // ac: invokevirtual net/minecraft/client/Minecraft.getEntityModels ()Lnet/minecraft/client/model/geom/EntityModelSet;
      // af: getstatic net/minecraft/client/model/geom/ModelLayers.PLAYER Lnet/minecraft/client/model/geom/ModelLayerLocation;
      // b2: invokevirtual net/minecraft/client/model/geom/EntityModelSet.bakeLayer (Lnet/minecraft/client/model/geom/ModelLayerLocation;)Lnet/minecraft/client/model/geom/ModelPart;
      // b5: bipush 0
      // b6: invokespecial net/minecraft/client/model/player/PlayerModel.<init> (Lnet/minecraft/client/model/geom/ModelPart;Z)V
      // b9: bipush 1
      // ba: anewarray 4
      // bd: dup_x1
      // be: swap
      // bf: bipush 0
      // c0: swap
      // c1: aastore
      // c2: invokestatic a/i8.h ([Ljava/lang/Object;)[F
      // c5: putfield a/i8.L [F
      // c8: goto d5
      // cb: ldc2_w -4777074950265163744
      // ce: lload 2
      // cf: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d4: athrow
      // d5: aload 0
      // d6: getfield a/i8.L [F
      // d9: areturn
      // try (16 -> 27): 28 a/Pl
      // try (24 -> 34): 35 a/Pl
      // try (32 -> 57): 58 a/Pl
      // try (65 -> 70): 71 a/Pl
      // try (68 -> 93): 94 a/Pl
   }

   private static float[] h(Object[] var0) {
      PlayerModel var1 = (PlayerModel)var0[0];
      var1.resetPose();
      FloatArrayList var2 = new FloatArrayList();
      var1.root().visit(new PoseStack(), (var1x, var2x, var3, var4) -> h(new Object[]{var2, var1x.pose(), var4}));
      return var2.toFloatArray();
   }

   private static void h(Object[] var0) {
      Cube var3 = (Cube)var0[2];
      Matrix4f var1 = (Matrix4f)var0[1];
      FloatArrayList var2 = (FloatArrayList)var0[0];
      float var10002 = var3.minX;
      float var10003 = var3.minY;
      Object[] var10006 = new Object[]{null, null, null, null, var3.minZ};
      var10006[3] = var10003;
      var10006[2] = var10002;
      var10006[1] = var1;
      var10006[0] = var2;
      r(var10006);
      var10002 = var3.minX;
      var10003 = var3.minY;
      var10006 = new Object[]{null, null, null, null, var3.maxZ};
      var10006[3] = var10003;
      var10006[2] = var10002;
      var10006[1] = var1;
      var10006[0] = var2;
      r(var10006);
      var10002 = var3.minX;
      var10003 = var3.maxY;
      var10006 = new Object[]{null, null, null, null, var3.minZ};
      var10006[3] = var10003;
      var10006[2] = var10002;
      var10006[1] = var1;
      var10006[0] = var2;
      r(var10006);
      var10002 = var3.minX;
      var10003 = var3.maxY;
      var10006 = new Object[]{null, null, null, null, var3.maxZ};
      var10006[3] = var10003;
      var10006[2] = var10002;
      var10006[1] = var1;
      var10006[0] = var2;
      r(var10006);
      var10002 = var3.maxX;
      var10003 = var3.minY;
      var10006 = new Object[]{null, null, null, null, var3.minZ};
      var10006[3] = var10003;
      var10006[2] = var10002;
      var10006[1] = var1;
      var10006[0] = var2;
      r(var10006);
      var10002 = var3.maxX;
      var10003 = var3.minY;
      var10006 = new Object[]{null, null, null, null, var3.maxZ};
      var10006[3] = var10003;
      var10006[2] = var10002;
      var10006[1] = var1;
      var10006[0] = var2;
      r(var10006);
      var10002 = var3.maxX;
      var10003 = var3.maxY;
      var10006 = new Object[]{null, null, null, null, var3.minZ};
      var10006[3] = var10003;
      var10006[2] = var10002;
      var10006[1] = var1;
      var10006[0] = var2;
      r(var10006);
      var10002 = var3.maxX;
      var10003 = var3.maxY;
      var10006 = new Object[]{null, null, null, null, var3.maxZ};
      var10006[3] = var10003;
      var10006[2] = var10002;
      var10006[1] = var1;
      var10006[0] = var2;
      r(var10006);
   }

   private static void r(Object[] var0) {
      float var1 = (Float)var0[2];
      float var5 = (Float)var0[3];
      FloatArrayList var4 = (FloatArrayList)var0[0];
      Matrix4f var3 = (Matrix4f)var0[1];
      float var2 = (Float)var0[4];
      float var6 = var1 / 16.0F;
      float var7 = var5 / 16.0F;
      float var8 = var2 / 16.0F;
      var4.add(var3.m30() + var3.m00() * var6 + var3.m10() * var7 + var3.m20() * var8);
      var4.add(var3.m31() + var3.m01() * var6 + var3.m11() * var7 + var3.m21() * var8);
      var4.add(var3.m32() + var3.m02() * var6 + var3.m12() * var7 + var3.m22() * var8);
   }

   private static void U(Object[] param0) {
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
      // 004: checkcast net/minecraft/client/renderer/entity/state/AvatarRenderState
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 1
      // 014: aaload
      // 015: checkcast com/mojang/blaze3d/vertex/PoseStack
      // 018: astore 1
      // 019: pop
      // 01a: getstatic a/i8.a J
      // 01d: lload 3
      // 01e: lxor
      // 01f: lstore 3
      // 020: ldc2_w -6894003778727315681
      // 023: lload 3
      // 024: invokedynamic ü (JJ)[I bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: aload 1
      // 02a: getstatic com/mojang/math/Axis.YP Lcom/mojang/math/Axis;
      // 02d: ldc_w 180.0
      // 030: aload 2
      // 031: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.bodyRot F
      // 034: fsub
      // 035: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 03a: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 03d: astore 5
      // 03f: aload 2
      // 040: aload 5
      // 042: ifnonnull 0d0
      // 045: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isFallFlying Z
      // 048: ifeq 0cf
      // 04b: goto 058
      // 04e: ldc2_w -6894115456385208889
      // 051: lload 3
      // 052: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: aload 2
      // 059: lload 3
      // 05a: lconst_1
      // 05b: lcmp
      // 05c: ifle 0ab
      // 05f: aload 5
      // 061: ifnonnull 0ab
      // 064: goto 071
      // 067: ldc2_w -6894115456385208889
      // 06a: lload 3
      // 06b: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isAutoSpinAttack Z
      // 074: ifne 0aa
      // 077: goto 084
      // 07a: ldc2_w -6894115456385208889
      // 07d: lload 3
      // 07e: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: aload 1
      // 085: getstatic com/mojang/math/Axis.XP Lcom/mojang/math/Axis;
      // 088: aload 2
      // 089: invokevirtual net/minecraft/client/renderer/entity/state/AvatarRenderState.fallFlyingScale ()F
      // 08c: ldc_w -90.0
      // 08f: aload 2
      // 090: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.xRot F
      // 093: fsub
      // 094: fmul
      // 095: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 09a: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 09d: goto 0aa
      // 0a0: ldc2_w -6894115456385208889
      // 0a3: lload 3
      // 0a4: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 2
      // 0ab: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.shouldApplyFlyingYRot Z
      // 0ae: ifeq 0ce
      // 0b1: aload 1
      // 0b2: getstatic com/mojang/math/Axis.YP Lcom/mojang/math/Axis;
      // 0b5: aload 2
      // 0b6: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.flyingYRot F
      // 0b9: invokeinterface com/mojang/math/Axis.rotation (F)Lorg/joml/Quaternionf; 2
      // 0be: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 0c1: goto 0ce
      // 0c4: ldc2_w -6894115456385208889
      // 0c7: lload 3
      // 0c8: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: return
      // 0cf: aload 2
      // 0d0: aload 5
      // 0d2: ifnonnull 0f6
      // 0d5: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.swimAmount F
      // 0d8: fconst_0
      // 0d9: fcmpg
      // 0da: ifgt 0f5
      // 0dd: goto 0ea
      // 0e0: ldc2_w -6894115456385208889
      // 0e3: lload 3
      // 0e4: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: return
      // 0eb: ldc2_w -6894115456385208889
      // 0ee: lload 3
      // 0ef: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 2
      // 0f6: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isInWater Z
      // 0f9: ifeq 111
      // 0fc: ldc_w -90.0
      // 0ff: aload 2
      // 100: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.xRot F
      // 103: fsub
      // 104: goto 114
      // 107: ldc2_w -6894115456385208889
      // 10a: lload 3
      // 10b: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: ldc_w -90.0
      // 114: fstore 6
      // 116: lconst_1
      // 117: lload 3
      // 118: lcmp
      // 119: ifgt 137
      // 11c: aload 1
      // 11d: aload 5
      // 11f: ifnonnull 159
      // 122: getstatic com/mojang/math/Axis.XP Lcom/mojang/math/Axis;
      // 125: aload 2
      // 126: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.swimAmount F
      // 129: fconst_0
      // 12a: fload 6
      // 12c: invokestatic net/minecraft/util/Mth.lerp (FFF)F
      // 12f: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 134: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 137: aload 2
      // 138: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isVisuallySwimming Z
      // 13b: ifeq 162
      // 13e: goto 14b
      // 141: ldc2_w -6894115456385208889
      // 144: lload 3
      // 145: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: athrow
      // 14b: aload 1
      // 14c: goto 159
      // 14f: ldc2_w -6894115456385208889
      // 152: lload 3
      // 153: invokedynamic ü (Ljava/lang/Object;JJ)La/Pl; bsm=a/i8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: fconst_0
      // 15a: ldc -1.0
      // 15c: ldc_w 0.3
      // 15f: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 162: return
      // try (34 -> 39): 40 a/Pl
      // try (37 -> 51): 52 a/Pl
      // try (44 -> 58): 59 a/Pl
      // try (56 -> 74): 75 a/Pl
      // try (80 -> 88): 89 a/Pl
      // try (95 -> 101): 102 a/Pl
      // try (97 -> 107): 107 a/Pl
      // try (112 -> 119): 119 a/Pl
      // try (129 -> 143): 144 a/Pl
      // try (132 -> 149): 150 a/Pl
   }

   static {
      a();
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
         case 0 -> 26;
         case 1 -> 36;
         case 2 -> 11;
         case 3 -> 56;
         case 4 -> 3;
         case 5 -> 2;
         case 6 -> 4;
         case 7 -> 57;
         case 8 -> 61;
         case 9 -> 48;
         case 10 -> 0;
         case 11 -> 63;
         case 12 -> 6;
         case 13 -> 34;
         case 14 -> 16;
         case 15 -> 50;
         case 16 -> 38;
         case 17 -> 42;
         case 18 -> 14;
         case 19 -> 7;
         case 20 -> 51;
         case 21 -> 21;
         case 22 -> 46;
         case 23 -> 30;
         case 24 -> 33;
         case 25 -> 17;
         case 26 -> 45;
         case 27 -> 31;
         case 28 -> 58;
         case 29 -> 44;
         case 30 -> 60;
         case 31 -> 39;
         case 32 -> 20;
         case 33 -> 19;
         case 34 -> 35;
         case 35 -> 32;
         case 36 -> 5;
         case 37 -> 41;
         case 38 -> 37;
         case 39 -> 49;
         case 40 -> 13;
         case 41 -> 27;
         case 42 -> 22;
         case 43 -> 10;
         case 44 -> 23;
         case 45 -> 8;
         case 46 -> 53;
         case 47 -> 47;
         case 48 -> 28;
         case 49 -> 29;
         case 50 -> 15;
         case 51 -> 55;
         case 52 -> 52;
         case 53 -> 18;
         case 54 -> 59;
         case 55 -> 43;
         case 56 -> 24;
         case 57 -> 62;
         case 58 -> 40;
         case 59 -> 9;
         case 60 -> 1;
         case 61 -> 25;
         case 62 -> 12;
         default -> 54;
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

   private static void a() {
      b[0] = "\u0018N$W";
      b[1] = "'r5X";
      b[2] = "6C\u0014\u0007";
      b[3] = "i=";
      b[4] = "7r*&";
      b[5] = boolean.class;
      c[5] = "java/lang/Boolean";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "qkg+\u007f\fzdvd\u001e\u0002qor>";
      b[8] = "BnW)nbN`\u0006Hx\u001c\u00186R,+ \u0010<P1\u0011%H;Rr--B9OH";
      b[9] = "5\u0007F^XI5XN\u000b*V\u000e\u0006\u000e]IH4B\b\u000fW.2R\fCPK6S\fI*";
      b[10] = "^\u0004Q]\u00123V\u0003VD,\u000bg]\u000e\u0007Cu\u0015\u0005TNQL";
      b[11] = "\u0004\rT*\fK\u0004R\\\u007f~L?\f\u001c)\u001dJ\u0005H\u001a{\u0003,";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, i8.class.getClassLoader());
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
            var12 = b(529527142397176L, 0L);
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
            var23 = b(529527142397176L, 0L);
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
            var23 = b(529527142397176L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 246 && var8 != 170 && var8 != 249) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 252) {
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
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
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
         throw new RuntimeException("a/i8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
