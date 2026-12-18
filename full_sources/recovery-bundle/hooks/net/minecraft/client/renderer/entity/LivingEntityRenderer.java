package net.minecraft.client.renderer.entity;

import a.Dr;
import a.Li;
import a.TU;
import a.UD;
import a.Yi;
import a.su;
import b.b;
import com.google.common.collect.Lists;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.llamalad7.mixinextras.sugar.impl.ref.generated.LocalRefImpl;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.impl.client.rendering.ArmorRendererRegistryImpl;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.LivingEntityRenderer.1;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.block.AbstractSkullBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Team.Visibility;

public abstract class LivingEntityRenderer<T extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel<? super S>>
   extends EntityRenderer<T, S>
   implements RenderLayerParent<S, M>,
    {
   private static final float EYE_BED_OFFSET = 0.1F;
   protected M model;
   protected final ItemModelResolver itemModelResolver;
   protected final List<RenderLayer<S, M>> layers = Lists.newArrayList();

   public LivingEntityRenderer(Context var1, M var2, float var3) {
      super(var1);
      this.itemModelResolver = var1.getItemModelResolver();
      this.model = (M)var2;
      this.shadowRadius = var3;
   }

   public void scale(S var1, PoseStack var2) {
   }

   public void submit(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4) {
      b var30 = new b(true);
      var1 = var1;
      var2 = var2;
      var3 = var3;
      var4 = var4;
      LivingEntity var31 = (LivingEntity)Dr.H(var1);
      Yi var32 = new Yi(su.P(var31), var1.lightCoords == 15728880);
      var32.R();
      if (var32.w()) {
         var30.c(true);
      }

      if (var30.a() && UD.b(su.P(var31))) {
         super.submit((S)var1, var2, var3, var4);
      }

      if (!var30.a()) {
         var2.pushPose();
         if (var1.hasPose(Pose.SLEEPING)) {
            Direction var5 = var1.bedOrientation;
            if (var5 != null) {
               float var6 = var1.eyeHeight - 0.1F;
               var2.translate(-var5.getStepX() * var6, 0.0F, -var5.getStepZ() * var6);
            }
         }

         float var37 = var1.scale;
         var2.scale(var37, var37, var37);
         this.setupRotations((S)var1, var2, var1.bodyRot, var37);
         var2.scale(-1.0F, -1.0F, 1.0F);
         this.scale((S)var1, var2);
         var2.translate(0.0F, -1.501F, 0.0F);
         boolean var38 = this.isBodyVisible((S)var1);
         boolean var7 = !var38 && !var1.isInvisibleToPlayer;
         RenderType var8 = this.getRenderType((S)var1, var38, var7, var1.appearsGlowing());
         if (var8 != null) {
            int var9 = getOverlayCoords(var1, this.getWhiteOverlayProgress((S)var1));
            int var10 = var7 ? 654311423 : -1;
            int var11 = ARGB.multiply(var10, this.getModelTint((S)var1));
            Object var22 = null;
            int var21 = var1.outlineColor;
            Object var20 = null;
            int var19 = var11;
            int var18 = var9;
            int var17 = var1.lightCoords;
            RenderType var16 = var8;
            PoseStack var15 = var2;
            LivingEntityRenderState var14 = var1;
            EntityModel var13 = this.model;
            SubmitNodeCollector var12 = var3;
            Li.c(var12, var13, var14, var15, var16, var17, var18, var19, (TextureAtlasSprite)var20, var21, (CrumblingOverlay)var22);
         }

         if (this.shouldRenderLayers((S)var1) && !this.layers.isEmpty()) {
            this.model.setupAnim(var1);

            for (RenderLayer var40 : this.layers) {
               float var29 = var1.xRot;
               float var28 = var1.yRot;
               LivingEntityRenderState var27 = var1;
               int var26 = var1.lightCoords;
               SubmitNodeCollector var25 = var3;
               PoseStack var24 = var2;
               RenderLayer var23 = var40;
               Li.l(var23, var24, var25, var26, var27, var28, var29);
            }
         }

         var2.popPose();
         super.submit((S)var1, var2, var3, var4);
      }
   }

   protected RenderType getRenderType(S var1, boolean var2, boolean var3, boolean var4) {
      Identifier var5 = this.getTextureLocation((S)var1);
      if (var3) {
         return RenderTypes.entityTranslucentCullItemTarget(var5);
      } else if (var2) {
         return this.model.renderType(var5);
      } else {
         return var4 ? RenderTypes.outline(var5) : null;
      }
   }

   protected AABB getBoundingBoxForCulling(T var1) {
      AABB var2 = super.getBoundingBoxForCulling((T)var1);
      if (var1.getItemBySlot(EquipmentSlot.HEAD).is(Items.DRAGON_HEAD)) {
         float var3 = 0.5F;
         return var2.inflate(0.5, 0.5, 0.5);
      } else {
         return var2;
      }
   }

   protected float getShadowRadius(S var1) {
      return super.getShadowRadius((S)var1) * var1.scale;
   }

   protected final boolean addLayer(RenderLayer<S, M> var1) {
      return this.layers.add(var1);
   }

   protected boolean isBodyVisible(S var1) {
      return !var1.isInvisible;
   }

   protected int getModelTint(S var1) {
      return -1;
   }

   protected boolean shouldRenderLayers(S var1) {
      return true;
   }

   public static int getOverlayCoords(LivingEntityRenderState var0, float var1) {
      return OverlayTexture.pack(OverlayTexture.u(var1), OverlayTexture.v(var0.hasRedOverlay));
   }

   protected float getWhiteOverlayProgress(S var1) {
      return 0.0F;
   }

   public void setupRotations(S var1, PoseStack var2, float var3, float var4) {
      if (this.isShaking((S)var1)) {
         var3 += (float)(Math.cos(Mth.floor(var1.ageInTicks) * 3.25F) * Math.PI * 0.4F);
      }

      if (!var1.hasPose(Pose.SLEEPING)) {
         var2.mulPose(Axis.YP.rotationDegrees(180.0F - var3));
      }

      if (var1.deathTime > 0.0F) {
         float var5 = (var1.deathTime - 1.0F) / 20.0F * 1.6F;
         var5 = Mth.sqrt(var5);
         if (var5 > 1.0F) {
            var5 = 1.0F;
         }

         var2.mulPose(Axis.ZP.rotationDegrees(var5 * this.getFlipDegrees()));
      } else if (var1.isAutoSpinAttack) {
         var2.mulPose(Axis.XP.rotationDegrees(-90.0F - var1.xRot));
         var2.mulPose(Axis.YP.rotationDegrees(var1.ageInTicks * -75.0F));
      } else if (var1.hasPose(Pose.SLEEPING)) {
         Direction var8 = var1.bedOrientation;
         float var6 = var8 != null ? sleepDirectionToRotation(var8) : var3;
         var2.mulPose(Axis.YP.rotationDegrees(var6));
         var2.mulPose(Axis.ZP.rotationDegrees(this.getFlipDegrees()));
         var2.mulPose(Axis.YP.rotationDegrees(270.0F));
      } else if (var1.isUpsideDown) {
         var2.translate(0.0F, (var1.boundingBoxHeight + 0.1F) / var4, 0.0F);
         var2.mulPose(Axis.ZP.rotationDegrees(180.0F));
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static float sleepDirectionToRotation(Direction var0) {
      return switch (1.$SwitchMap$net$minecraft$core$Direction[var0.ordinal()]) {
         case 1 -> 90.0F;
         case 2 -> 0.0F;
         case 3 -> 270.0F;
         case 4 -> 180.0F;
         default -> 0.0F;
      };
   }

   protected float getFlipDegrees() {
      return 90.0F;
   }

   private static float solveBodyRot(LivingEntity var0, float var1, float var2) {
      if (var0.getVehicle() instanceof LivingEntity var3) {
         float var7 = Mth.rotLerp(var2, var3.yBodyRotO, var3.yBodyRot);
         float var5 = 85.0F;
         float var6 = Mth.clamp(Mth.wrapDegrees(var1 - var7), -85.0F, 85.0F);
         var7 = var1 - var6;
         if (Math.abs(var6) > 50.0F) {
            var7 += var6 * 0.2F;
         }

         return var7;
      } else {
         return Mth.rotLerp(var2, var0.yBodyRotO, var0.yBodyRot);
      }
   }

   public boolean isEntityUpsideDown(T var1) {
      Component var2 = var1.getCustomName();
      return var2 != null && isUpsideDownName(var2.getString());
   }

   protected static boolean isUpsideDownName(String var0) {
      return "Dinnerbone".equals(var0) || "Grumm".equals(var0);
   }

   public boolean callAddLayer(RenderLayer var1) {
      return this.addLayer(var1);
   }

   protected void extractNameTags(T var1, S var2, float var3) {
      double var4 = var1.getAttribute(Attributes.NAME_TAG_DISTANCE).getValue();
      double var6 = var1.getAttribute(Attributes.BELOW_NAME_DISTANCE).getValue();
      super.extractNameTags((T)var1, (S)var2, var3, var4, var6);
   }

   public M getModel() {
      return this.model;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected boolean shouldShowName(T var1, double var2) {
      if (var1.isDiscrete()) {
         float var4 = 32.0F;
         if (var2 >= 1024.0) {
            return false;
         }
      }

      Minecraft var10 = Minecraft.getInstance();
      LocalPlayer var5 = var10.player;
      boolean var6 = !var1.isInvisibleTo(var5);
      if (var1 != var5) {
         PlayerTeam var7 = var1.getTeam();
         PlayerTeam var8 = var5.getTeam();
         if (var7 != null) {
            Visibility var9 = var7.getNameTagVisibility();

            return switch (1.$SwitchMap$net$minecraft$world$scores$Team$Visibility[var9.ordinal()]) {
               case 1 -> var6;
               case 2 -> false;
               case 3 -> var8 == null ? var6 : var7.isAlliedTo(var8) && (var7.canSeeFriendlyInvisibles() || var6);
               case 4 -> var8 == null ? var6 : !var7.isAlliedTo(var8) && var6;
               default -> throw new MatchException(null, null);
            };
         }
      }

      return !Minecraft.getInstance().gui.hud.isHidden() && var1 != var10.getCameraEntity() && var6 && !var1.isVehicle();
   }

   public void extractRenderState(T var1, S var2, float var3) {
      super.extractRenderState((T)var1, (S)var2, var3);
      float var13 = Mth.rotLerp(var3, var1.yHeadRotO, var1.yHeadRot);
      TU var14 = Dr.P(var1, var3);
      float var4 = var14 != null ? var14.b() : var13;
      var2.bodyRot = solveBodyRot(var1, var4, var3);
      var2.yRot = Mth.wrapDegrees(var4 - var2.bodyRot);
      float var15 = var1.getXRot(var3);
      TU var16 = Dr.P(var1, var3);
      var2.xRot = var16 != null ? var16.i() : var15;
      var2.isUpsideDown = this.isEntityUpsideDown((T)var1);
      if (var2.isUpsideDown) {
         var2.xRot *= -1.0F;
         var2.yRot *= -1.0F;
      }

      if (!var1.isPassenger() && var1.isAlive()) {
         var2.walkAnimationPos = var1.walkAnimation.position(var3);
         var2.walkAnimationSpeed = var1.walkAnimation.speed(var3);
      } else {
         var2.walkAnimationPos = 0.0F;
         var2.walkAnimationSpeed = 0.0F;
      }

      if (var1.getVehicle() instanceof LivingEntity var5) {
         var2.wornHeadAnimationPos = var5.walkAnimation.position(var3);
      } else {
         var2.wornHeadAnimationPos = var2.walkAnimationPos;
      }

      var2.scale = var1.getScale();
      var2.ageScale = var1.getAgeScale();
      var2.pose = var1.getPose();
      var2.bedOrientation = var1.getBedOrientation();
      if (var2.bedOrientation != null) {
         var2.eyeHeight = var1.getEyeHeight(Pose.STANDING);
      }

      var2.isFullyFrozen = var1.isFullyFrozen();
      var2.isBaby = var1.isBaby();
      var2.isInWater = var1.isInWater();
      var2.isAutoSpinAttack = var1.isAutoSpinAttack();
      var2.ticksSinceKineticHitFeedback = var1.getTicksSinceLastKineticHitFeedback(var3);
      var2.hasRedOverlay = var1.hurtTime > 0 || var1.deathTime > 0;
      ItemStack var19 = var1.getItemBySlot(EquipmentSlot.HEAD);
      if (var19.getItem() instanceof BlockItem var20 && var20.getBlock() instanceof AbstractSkullBlock var7) {
         var2.wornHeadType = var7.getType();
         var2.wornHeadProfile = (ResolvableProfile)var19.get(DataComponents.PROFILE);
         var2.headItem.clear();
      } else {
         var2.wornHeadType = null;
         var2.wornHeadProfile = null;
         EquipmentSlot var10 = EquipmentSlot.HEAD;
         ItemStack var9 = var19;
         Operation var10003 = var0 -> {
            WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.world.item.ItemStack, net.minecraft.world.entity.EquipmentSlot]");
            return HumanoidArmorLayer.shouldRender((ItemStack)var0[0], (EquipmentSlot)var0[1]);
         };
         LocalRefImpl var11 = new LocalRefImpl();
         var11.init(var1);
         boolean var10000 = this.wrapOperation$baa000$fabric_rendering_v1$toggleDefaultHeadItem$mixinextras$bridge$31/* $VF was: wrapOperation$baa000$fabric-rendering-v1$toggleDefaultHeadItem$mixinextras$bridge$31 */(
            var9, var10, var10003, var11
         );
         var1 = (LivingEntity)var11.dispose();
         if (!var10000) {
            this.itemModelResolver.updateForLiving(var2.headItem, var19, ItemDisplayContext.HEAD, var1);
         } else {
            var2.headItem.clear();
         }
      }

      var2.deathTime = var1.deathTime > 0 ? var1.deathTime + var3 : 0.0F;
      Minecraft var21 = Minecraft.getInstance();
      var2.isInvisibleToPlayer = var2.isInvisible && var1.isInvisibleTo(var21.player);
      b var12 = new b(false);
      var1 = var1;
      var2 = var2;
      Dr.M(var2, var1);
      if (!var12.a()) {
         ;
      }
   }

   public abstract Identifier getTextureLocation(S var1);

   protected boolean isShaking(S var1) {
      return var1.isFullyFrozen;
   }

   private boolean wrapOperation$baa000$fabric_rendering_v1$toggleDefaultHeadItem$mixinextras$bridge$31/* $VF was: wrapOperation$baa000$fabric-rendering-v1$toggleDefaultHeadItem$mixinextras$bridge$31 */(
      ItemStack var1, EquipmentSlot var2, Operation var3, LocalRef var4
   ) {
      return this.wrapOperation$baa000$fabric_rendering_v1$toggleDefaultHeadItem/* $VF was: wrapOperation$baa000$fabric-rendering-v1$toggleDefaultHeadItem */(
         var1, var2, var3, (LivingEntity)var4.get()
      );
   }

   private boolean wrapOperation$baa000$fabric_rendering_v1$toggleDefaultHeadItem/* $VF was: wrapOperation$baa000$fabric-rendering-v1$toggleDefaultHeadItem */(
      ItemStack var1, EquipmentSlot var2, Operation var3, LivingEntity var4
   ) {
      if ((Boolean)var3.call(new Object[]{var1, var2})) {
         return true;
      }

      ArmorRenderer var5 = ArmorRendererRegistryImpl.get(var1.getItem());
      return var5 != null && !var5.shouldRenderDefaultHeadItem(var4, var1);
   }
}
