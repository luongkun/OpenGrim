package a;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.math.Axis;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class Rj implements MP {
   private static final Axis Q = Axis.of(new Vector3f(1.5F, 0.0F, 2.5F).normalize());
   private static final Axis T = Axis.of(new Vector3f(1.5F, 0.0F, -2.5F).normalize());
   private final S3 y;
   private static final long a = odd.sd(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   public Rj() {
      long var1 = a ^ 122514375898156L;
      a<"Ï">(-2898365738193381352L, var1);
      super();

      try {
         this.y = new S3(1);
         if (a<"Ï">(-2898253839582821719L, var1)) {
            a<"Ï">(new int[3], -2898455063823928066L, var1);
         }
      } catch (Pl var4) {
         throw a<"Ï">(var4, -2898609709715432258L, var1);
      }
   }

   @Override
   public Fd I() {
      return Fd.B;
   }

   @Override
   public void x(dD param1, Fx param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Rj.a J
      // 003: ldc2_w 140127199847072
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 4704853872255995540
      // 00b: lload 3
      // 00c: invokedynamic Ï (JJ)[I bsm=a/Rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 1
      // 012: invokevirtual a/dD.eP ()Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;
      // 015: astore 6
      // 017: astore 5
      // 019: aload 6
      // 01b: aload 5
      // 01d: ifnull 040
      // 020: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isInvisible Z
      // 023: ifeq 03e
      // 026: goto 033
      // 029: ldc2_w 4704574751120247346
      // 02c: lload 3
      // 02d: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: return
      // 034: ldc2_w 4704574751120247346
      // 037: lload 3
      // 038: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: aload 6
      // 040: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.chestEquipment Lnet/minecraft/world/item/ItemStack;
      // 043: astore 7
      // 045: aload 7
      // 047: getstatic net/minecraft/world/item/Items.ELYTRA Lnet/minecraft/world/item/Item;
      // 04a: invokevirtual net/minecraft/world/item/ItemStack.is (Ljava/lang/Object;)Z
      // 04d: ifeq 05b
      // 050: return
      // 051: ldc2_w 4704574751120247346
      // 054: lload 3
      // 055: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: getstatic a/xP.P La/xP;
      // 05e: astore 8
      // 060: aload 8
      // 062: aload 2
      // 063: invokevirtual a/xP.O (La/Fx;)Lnet/minecraft/resources/Identifier;
      // 066: astore 9
      // 068: aload 9
      // 06a: ifnonnull 078
      // 06d: return
      // 06e: ldc2_w 4704574751120247346
      // 071: lload 3
      // 072: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: aload 8
      // 07a: aload 9
      // 07c: invokevirtual a/xP.Y (Lnet/minecraft/resources/Identifier;)La/jq;
      // 07f: astore 10
      // 081: aload 10
      // 083: ifnonnull 091
      // 086: return
      // 087: ldc2_w 4704574751120247346
      // 08a: lload 3
      // 08b: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: aload 6
      // 093: getfield net/minecraft/client/renderer/entity/state/AvatarRenderState.isCrouching Z
      // 096: istore 11
      // 098: iload 11
      // 09a: ifeq 0ab
      // 09d: fconst_1
      // 09e: goto 0ac
      // 0a1: ldc2_w 4704574751120247346
      // 0a4: lload 3
      // 0a5: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: fconst_0
      // 0ac: fstore 12
      // 0ae: fload 12
      // 0b0: ldc 0.2
      // 0b2: ldc 0.185
      // 0b4: invokestatic net/minecraft/util/Mth.lerp (FFF)F
      // 0b7: fstore 13
      // 0b9: fload 12
      // 0bb: ldc 0.125
      // 0bd: ldc 0.175
      // 0bf: invokestatic net/minecraft/util/Mth.lerp (FFF)F
      // 0c2: fstore 14
      // 0c4: fload 12
      // 0c6: ldc 24.0
      // 0c8: ldc 33.0
      // 0ca: invokestatic net/minecraft/util/Mth.lerp (FFF)F
      // 0cd: fstore 15
      // 0cf: iload 11
      // 0d1: ifeq 0e4
      // 0d4: getstatic a/Rj.Q Lcom/mojang/math/Axis;
      // 0d7: goto 0e7
      // 0da: ldc2_w 4704574751120247346
      // 0dd: lload 3
      // 0de: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: getstatic com/mojang/math/Axis.ZP Lcom/mojang/math/Axis;
      // 0e7: astore 16
      // 0e9: iload 11
      // 0eb: ifeq 0fe
      // 0ee: getstatic a/Rj.T Lcom/mojang/math/Axis;
      // 0f1: goto 101
      // 0f4: ldc2_w 4704574751120247346
      // 0f7: lload 3
      // 0f8: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rj.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: getstatic com/mojang/math/Axis.ZN Lcom/mojang/math/Axis;
      // 101: astore 17
      // 103: fload 15
      // 105: aload 1
      // 106: invokevirtual a/dD.jO ()F
      // 109: ldc 4.0
      // 10b: fdiv
      // 10c: f2d
      // 10d: invokestatic net/minecraft/util/Mth.sin (D)F
      // 110: ldc 20.0
      // 112: fmul
      // 113: fadd
      // 114: fstore 18
      // 116: aload 9
      // 118: invokestatic net/minecraft/client/renderer/rendertype/RenderTypes.entityCutout (Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;
      // 11b: astore 19
      // 11d: aload 1
      // 11e: invokevirtual a/dD.YF ()Lcom/mojang/blaze3d/vertex/PoseStack;
      // 121: astore 20
      // 123: aload 1
      // 124: invokevirtual a/dD.fk ()I
      // 127: istore 21
      // 129: aload 20
      // 12b: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 12e: aload 20
      // 130: ldc 1.1
      // 132: ldc 1.1
      // 134: ldc 1.1
      // 136: invokevirtual com/mojang/blaze3d/vertex/PoseStack.scale (FFF)V
      // 139: aload 20
      // 13b: fconst_0
      // 13c: fload 13
      // 13e: fload 14
      // 140: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 143: aload 20
      // 145: getstatic com/mojang/math/Axis.XP Lcom/mojang/math/Axis;
      // 148: ldc 90.0
      // 14a: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 14f: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 152: aload 20
      // 154: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 157: aload 20
      // 159: aload 16
      // 15b: fload 18
      // 15d: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 162: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 165: aload 20
      // 167: ldc -0.125
      // 169: ldc 0.125
      // 16b: ldc 0.18
      // 16d: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 170: aload 20
      // 172: getstatic com/mojang/math/Axis.YP Lcom/mojang/math/Axis;
      // 175: ldc 100.0
      // 177: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 17c: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 17f: aload 0
      // 180: aload 1
      // 181: aload 20
      // 183: aload 19
      // 185: aload 10
      // 187: iload 21
      // 189: bipush 5
      // 18a: anewarray 4
      // 18d: dup_x1
      // 18e: swap
      // 18f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 192: bipush 4
      // 193: swap
      // 194: aastore
      // 195: dup_x1
      // 196: swap
      // 197: bipush 3
      // 198: swap
      // 199: aastore
      // 19a: dup_x1
      // 19b: swap
      // 19c: bipush 2
      // 19d: swap
      // 19e: aastore
      // 19f: dup_x1
      // 1a0: swap
      // 1a1: bipush 1
      // 1a2: swap
      // 1a3: aastore
      // 1a4: dup_x1
      // 1a5: swap
      // 1a6: bipush 0
      // 1a7: swap
      // 1a8: aastore
      // 1a9: invokevirtual a/Rj.K ([Ljava/lang/Object;)V
      // 1ac: aload 20
      // 1ae: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 1b1: aload 20
      // 1b3: invokevirtual com/mojang/blaze3d/vertex/PoseStack.pushPose ()V
      // 1b6: aload 20
      // 1b8: aload 17
      // 1ba: fload 18
      // 1bc: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 1c1: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 1c4: aload 20
      // 1c6: fconst_0
      // 1c7: ldc 0.125
      // 1c9: ldc 0.18
      // 1cb: invokevirtual com/mojang/blaze3d/vertex/PoseStack.translate (FFF)V
      // 1ce: aload 20
      // 1d0: getstatic com/mojang/math/Axis.YP Lcom/mojang/math/Axis;
      // 1d3: ldc 80.0
      // 1d5: invokeinterface com/mojang/math/Axis.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 1da: invokevirtual com/mojang/blaze3d/vertex/PoseStack.mulPose (Lorg/joml/Quaternionfc;)V
      // 1dd: aload 0
      // 1de: aload 1
      // 1df: aload 20
      // 1e1: aload 19
      // 1e3: aload 10
      // 1e5: iload 21
      // 1e7: bipush 5
      // 1e8: anewarray 4
      // 1eb: dup_x1
      // 1ec: swap
      // 1ed: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f0: bipush 4
      // 1f1: swap
      // 1f2: aastore
      // 1f3: dup_x1
      // 1f4: swap
      // 1f5: bipush 3
      // 1f6: swap
      // 1f7: aastore
      // 1f8: dup_x1
      // 1f9: swap
      // 1fa: bipush 2
      // 1fb: swap
      // 1fc: aastore
      // 1fd: dup_x1
      // 1fe: swap
      // 1ff: bipush 1
      // 200: swap
      // 201: aastore
      // 202: dup_x1
      // 203: swap
      // 204: bipush 0
      // 205: swap
      // 206: aastore
      // 207: invokevirtual a/Rj.K ([Ljava/lang/Object;)V
      // 20a: aload 20
      // 20c: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 20f: aload 20
      // 211: invokevirtual com/mojang/blaze3d/vertex/PoseStack.popPose ()V
      // 214: return
      // try (11 -> 16): 17 a/Pl
      // try (14 -> 22): 22 a/Pl
      // try (29 -> 34): 34 a/Pl
      // try (44 -> 47): 47 a/Pl
      // try (55 -> 58): 58 a/Pl
      // try (65 -> 69): 69 a/Pl
      // try (90 -> 94): 94 a/Pl
      // try (100 -> 104): 104 a/Pl
   }

   private void K(Object[] var1) {
      int var2 = (Integer)var1[4];
      jq var6 = (jq)var1[3];
      PoseStack var3 = (PoseStack)var1[1];
      RenderType var5 = (RenderType)var1[2];
      var3.pushPose();
      var3.translate(1.0, -0.10000001, 0.1);
      var3.scale(1.875F, 1.875F, 1.0F);
      var3.translate(-0.9375F, -0.0625F, 0.0F);
      var3.scale(1.0F, 1.0F, 0.7F);
      ((dD)var1[0]).QW().submitCustomGeometry(var3, var5, (var3x, var4) -> this.h(new Object[]{var3x, var4, var6, var2}));
      var3.popPose();
   }

   private void h(Object[] var1) {
      int var4 = (Integer)var1[3];
      VertexConsumer var5 = (VertexConsumer)var1[1];
      Pose var2 = (Pose)var1[0];
      Matrix4f var6 = var2.pose();
      Vector3f var7 = var2.transformNormal(0.0F, 0.0F, 1.0F, new Vector3f());
      Vector3f var8 = var2.transformNormal(0.0F, 0.0F, -1.0F, new Vector3f());
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, var4};
      var10011[7] = 1.0F;
      var10011[6] = 1.0F;
      var10011[5] = 0.0F;
      var10011[4] = 0.0F;
      var10011[3] = 0.0F;
      var10011[2] = var7;
      var10011[1] = var5;
      var10011[0] = var6;
      this.A(var10011);
      var10011 = new Object[]{null, null, null, null, null, null, null, null, var4};
      var10011[7] = 1.0F;
      var10011[6] = 0.0F;
      var10011[5] = 0.0F;
      var10011[4] = 0.0F;
      var10011[3] = 1.0F;
      var10011[2] = var7;
      var10011[1] = var5;
      var10011[0] = var6;
      this.A(var10011);
      var10011 = new Object[]{null, null, null, null, null, null, null, null, var4};
      var10011[7] = 0.0F;
      var10011[6] = 0.0F;
      var10011[5] = 0.0F;
      var10011[4] = 1.0F;
      var10011[3] = 1.0F;
      var10011[2] = var7;
      var10011[1] = var5;
      var10011[0] = var6;
      this.A(var10011);
      var10011 = new Object[]{null, null, null, null, null, null, null, null, var4};
      var10011[7] = 0.0F;
      var10011[6] = 1.0F;
      var10011[5] = 0.0F;
      var10011[4] = 1.0F;
      var10011[3] = 0.0F;
      var10011[2] = var7;
      var10011[1] = var5;
      var10011[0] = var6;
      this.A(var10011);
      var10011 = new Object[]{null, null, null, null, null, null, null, null, var4};
      var10011[7] = 0.0F;
      var10011[6] = 1.0F;
      var10011[5] = -0.078125F;
      var10011[4] = 1.0F;
      var10011[3] = 0.0F;
      var10011[2] = var8;
      var10011[1] = var5;
      var10011[0] = var6;
      this.A(var10011);
      var10011 = new Object[]{null, null, null, null, null, null, null, null, var4};
      var10011[7] = 0.0F;
      var10011[6] = 0.0F;
      var10011[5] = -0.078125F;
      var10011[4] = 1.0F;
      var10011[3] = 1.0F;
      var10011[2] = var8;
      var10011[1] = var5;
      var10011[0] = var6;
      this.A(var10011);
      var10011 = new Object[]{null, null, null, null, null, null, null, null, var4};
      var10011[7] = 1.0F;
      var10011[6] = 0.0F;
      var10011[5] = -0.078125F;
      var10011[4] = 0.0F;
      var10011[3] = 1.0F;
      var10011[2] = var8;
      var10011[1] = var5;
      var10011[0] = var6;
      this.A(var10011);
      var10011 = new Object[]{null, null, null, null, null, null, null, null, var4};
      var10011[7] = 1.0F;
      var10011[6] = 1.0F;
      var10011[5] = -0.078125F;
      var10011[4] = 0.0F;
      var10011[3] = 0.0F;
      var10011[2] = var8;
      var10011[1] = var5;
      var10011[0] = var6;
      this.A(var10011);
      ((jq)var1[2]).Z(var2, this.y, var5, 0.078125F, OverlayTexture.NO_OVERLAY, var4);
   }

   private void A(Object[] var1) {
      Vector3f var6 = (Vector3f)var1[2];
      this.y.Y(0, (Matrix4f)var1[0], (Float)var1[3], (Float)var1[4], (Float)var1[5]);
      this.y.O((VertexConsumer)var1[1], 0, -1, (Float)var1[6], (Float)var1[7], OverlayTexture.NO_OVERLAY, (Integer)var1[8], var6.x, var6.y, var6.z);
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
         case 0 -> 44;
         case 1 -> 58;
         case 2 -> 63;
         case 3 -> 41;
         case 4 -> 39;
         case 5 -> 46;
         case 6 -> 9;
         case 7 -> 16;
         case 8 -> 13;
         case 9 -> 28;
         case 10 -> 25;
         case 11 -> 18;
         case 12 -> 0;
         case 13 -> 7;
         case 14 -> 27;
         case 15 -> 14;
         case 16 -> 60;
         case 17 -> 49;
         case 18 -> 61;
         case 19 -> 51;
         case 20 -> 34;
         case 21 -> 1;
         case 22 -> 57;
         case 23 -> 35;
         case 24 -> 24;
         case 25 -> 10;
         case 26 -> 5;
         case 27 -> 47;
         case 28 -> 11;
         case 29 -> 62;
         case 30 -> 12;
         case 31 -> 48;
         case 32 -> 33;
         case 33 -> 36;
         case 34 -> 21;
         case 35 -> 26;
         case 36 -> 52;
         case 37 -> 37;
         case 38 -> 4;
         case 39 -> 23;
         case 40 -> 50;
         case 41 -> 19;
         case 42 -> 20;
         case 43 -> 42;
         case 44 -> 56;
         case 45 -> 45;
         case 46 -> 54;
         case 47 -> 43;
         case 48 -> 53;
         case 49 -> 31;
         case 50 -> 2;
         case 51 -> 29;
         case 52 -> 8;
         case 53 -> 32;
         case 54 -> 17;
         case 55 -> 22;
         case 56 -> 40;
         case 57 -> 38;
         case 58 -> 55;
         case 59 -> 3;
         case 60 -> 15;
         case 61 -> 30;
         case 62 -> 6;
         default -> 59;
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
      b[0] = "E>cR";
      b[1] = "6v>\u001f";
      b[2] = "\tf\u0017'";
      b[3] = "yE";
      b[4] = "|3";
      b[5] = void.class;
      c[5] = "java/lang/Void";
      b[6] = "$xi\u001c";
      b[7] = boolean.class;
      c[7] = "java/lang/Boolean";
      b[8] = "G\u001bl\u0013=)L\u0014}\\\\'G\u001fy\u0006";
      b[9] = "Gp5_;DY'\u0004[P\r\fr}M(ESe~2i\r^`{J!RIc\u0004";
      b[10] = "\u0013\u001e<`mr\u0013\u0016dx\u0002>*Dea}$V\u000f;6sO";
      b[11] = "9\u000b\u0013\u0019'\u00019\u0003K\u0001HB\u0000QJ\u00187W|\u001a\u0014O9<;\u001bL\ty\u0006mRI\u0011H";
      b[12] = "ZBw>[\tZQun\"\u0005f\u0012k0F\\\u001aQr/[e";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Rj.class.getClassLoader());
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
            var12 = b(627002254251872L, 0L);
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
            var23 = b(627002254251872L, 0L);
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
            var23 = b(627002254251872L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'F' && var8 != 239 && var8 != 241 && var8 != 'o') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 251) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 207) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 241) {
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
         throw new RuntimeException("a/Rj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
