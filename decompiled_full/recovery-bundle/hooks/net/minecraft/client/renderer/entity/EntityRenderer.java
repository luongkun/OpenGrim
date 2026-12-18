package net.minecraft.client.renderer.entity;

import a.Dr;
import a.Li;
import a._P;
import a.uK;
import b.b;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import net.caffeinemc.mods.sodium.client.render.SodiumWorldRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.Lightmap;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState.LeashState;
import net.minecraft.client.renderer.entity.state.EntityRenderState.ShadowPiece;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.ARGB;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityAttachment;
import net.minecraft.world.entity.Leashable;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.entity.vehicle.minecart.NewMinecartBehavior;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public abstract class EntityRenderer<T extends Entity, S extends EntityRenderState> implements  {
   private static final float SHADOW_POWER_FALLOFF_Y = 0.5F;
   private static final float MAX_SHADOW_RADIUS = 32.0F;
   public static final float NAMETAG_SCALE = 0.025F;
   protected final EntityRenderDispatcher entityRenderDispatcher;
   private final Font font;
   protected float shadowRadius;
   protected float shadowStrength = 1.0F;

   protected EntityRenderer(Context var1) {
      this.entityRenderDispatcher = var1.getEntityRenderDispatcher();
      this.font = var1.getFont();
   }

   public void submit(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4) {
      if (var1.leashStates != null) {
         for (LeashState var6 : var1.leashStates) {
            var3.submitLeash(var2, var6);
         }
      }

      Object var12 = null;
      CameraRenderState var11 = var4;
      SubmitNodeCollector var10 = var3;
      PoseStack var9 = var2;
      EntityRenderState var8 = var1;
      EntityRenderer var7 = this;
      SubmitNodeCollector var13 = Li.z(var8, var9, var10);
      if (var13 != null) {
         Object[] var14 = new Object[]{var7, var8, var9, var13, var11};
         ((EntityRenderer)var14[0]).submitNameDisplay((S)var14[1], (PoseStack)var14[2], (SubmitNodeCollector)var14[3], (CameraRenderState)var14[4]);
         Object var10000 = null;
      }
   }

   protected float getShadowStrength(S var1) {
      return this.shadowStrength;
   }

   protected AABB getBoundingBoxForCulling(T var1) {
      return var1.getBoundingBox();
   }

   protected boolean affectedByCulling(T var1) {
      return true;
   }

   protected float getShadowRadius(S var1) {
      return this.shadowRadius;
   }

   protected Component getNameTag(T var1) {
      return var1.getDisplayName();
   }

   protected void extractNameTags(T var1, S var2, float var3) {
      this.extractNameTags((T)var1, (S)var2, var3, 64.0, 10.0);
   }

   protected final void extractNameTags(T var1, S var2, float var3, double var4, double var6) {
      if (this.entityRenderDispatcher.camera != null) {
         var2.distanceToCameraSq = this.entityRenderDispatcher.distanceToSqr(var1);
         boolean var8 = var2.distanceToCameraSq < Mth.square(var4) && this.shouldShowName((T)var1, var2.distanceToCameraSq);
         if (var8) {
            var2.nameTag = this.getNameTag((T)var1);
            var2.nameTagAttachment = var1.getAttachments().getNullable(EntityAttachment.NAME_TAG, 0, var1.getYRot(var3));
         } else {
            var2.nameTag = null;
         }

         if (var2.distanceToCameraSq < Mth.square(var6)) {
            var2.scoreText = var1.belowNameDisplay();
         } else {
            var2.scoreText = null;
         }
      }
   }

   protected int getBlockLightLevel(T var1, BlockPos var2) {
      return var1.isOnFire() ? 15 : var1.level().getBrightness(LightLayer.BLOCK, var2);
   }

   protected int getSkyLightLevel(T var1, BlockPos var2) {
      return var1.level().getBrightness(LightLayer.SKY, var2);
   }

   protected void finalizeRenderState(T var1, S var2) {
      Minecraft var3 = Minecraft.getInstance();
      Level var4 = var1.level();
      this.extractShadow((S)var2, var3, var4);
   }

   public Font getFont() {
      return this.font;
   }

   public boolean shouldRender(T var1, Frustum var2, double var3, double var5, double var7) {
      if (!var1.shouldRender(var3, var5, var7)) {
         return false;
      }

      if (!this.affectedByCulling((T)var1)) {
         return true;
      }

      AABB var9 = this.getBoundingBoxForCulling((T)var1).inflate(0.5);
      if (var9.hasNaN() || var9.getSize() == 0.0) {
         var9 = new AABB(var1.getX() - 2.0, var1.getY() - 2.0, var1.getZ() - 2.0, var1.getX() + 2.0, var1.getY() + 2.0, var1.getZ() + 2.0);
      }

      AABB var14 = var9;
      Frustum var13 = var2;
      if (this.wrapOperation$bgg000$sodium$preShouldRender(var13, var14, var0 -> {
         WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.client.renderer.culling.Frustum, net.minecraft.world.phys.AABB]");
         return ((Frustum)var0[0]).isVisible((AABB)var0[1]);
      }, var1)) {
         return true;
      }

      if (var1 instanceof Leashable var10) {
         Entity var11 = var10.getLeashHolder();
         if (var11 != null) {
            AABB var12 = this.entityRenderDispatcher.getRenderer(var11).getBoundingBoxForCulling(var11);
            return var2.isVisible(var12) || var2.isVisible(var9.minmax(var12));
         }
      }

      return false;
   }

   protected boolean shouldShowName(T var1, double var2) {
      return var1.shouldShowName() || var1.hasCustomName() && var1 == this.entityRenderDispatcher.crosshairPickEntity;
   }

   public void extractRenderState(T var1, S var2, float var3) {
      var2.entityType = var1.getType();
      var2.x = Mth.lerp(var3, var1.xOld, var1.getX());
      var2.y = Mth.lerp(var3, var1.yOld, var1.getY());
      var2.z = Mth.lerp(var3, var1.zOld, var1.getZ());
      var2.isInvisible = var1.isInvisible();
      var2.ageInTicks = var1.tickCount + var3;
      var2.boundingBoxWidth = var1.getBbWidth();
      var2.boundingBoxHeight = var1.getBbHeight();
      var2.eyeHeight = var1.getEyeHeight();
      if (var1.isPassenger()
         && var1.getVehicle() instanceof AbstractMinecart var4
         && var4.getBehavior() instanceof NewMinecartBehavior var5
         && var5.cartHasPosRotLerp()) {
         double var30 = Mth.lerp(var3, var4.xOld, var4.getX());
         double var8 = Mth.lerp(var3, var4.yOld, var4.getY());
         double var10 = Mth.lerp(var3, var4.zOld, var4.getZ());
         var2.passengerOffset = var5.getCartLerpPosition(var3).subtract(new Vec3(var30, var8, var10));
      } else {
         var2.passengerOffset = null;
      }

      this.extractNameTags((T)var1, (S)var2, var3);
      var2.isDiscrete = var1.isDiscrete();
      Level var26 = var1.level();
      if (var1 instanceof Leashable var27 && var27.getLeashHolder() != null) {
         Entity var31 = var27.getLeashHolder();
         float var7 = var1.getPreciseBodyRotation(var3) * (float) (Math.PI / 180.0);
         Vec3 var33 = var27.getLeashOffset(var3);
         BlockPos var9 = BlockPos.containing(var1.getEyePosition(var3));
         BlockPos var34 = BlockPos.containing(var31.getEyePosition(var3));
         int var11 = this.getBlockLightLevel((T)var1, var9);
         int var12 = this.entityRenderDispatcher.getRenderer(var31).getBlockLightLevel(var31, var34);
         int var13 = var26.getBrightness(LightLayer.SKY, var9);
         int var14 = var26.getBrightness(LightLayer.SKY, var34);
         boolean var15 = var31.supportQuadLeashAsHolder() && var27.supportQuadLeash();
         int var16 = var15 ? 4 : 1;
         if (var2.leashStates == null || var2.leashStates.size() != var16) {
            var2.leashStates = new ArrayList(var16);

            for (int var17 = 0; var17 < var16; var17++) {
               var2.leashStates.add(new LeashState());
            }
         }

         if (var15) {
            float var35 = var31.getPreciseBodyRotation(var3) * (float) (Math.PI / 180.0);
            Vec3 var18 = var31.getPosition(var3);
            Vec3[] var19 = var27.getQuadLeashOffsets();
            Vec3[] var20 = var31.getQuadLeashHolderOffsets();

            for (int var21 = 0; var21 < var16; var21++) {
               LeashState var22 = (LeashState)var2.leashStates.get(var21);
               var22.offset = var19[var21].yRot(-var7);
               var22.start = var1.getPosition(var3).add(var22.offset);
               var22.end = var18.add(var20[var21].yRot(-var35));
               var22.startBlockLight = var11;
               var22.endBlockLight = var12;
               var22.startSkyLight = var13;
               var22.endSkyLight = var14;
               var22.slack = false;
            }
         } else {
            Vec3 var36 = var33.yRot(-var7);
            LeashState var37 = (LeashState)var2.leashStates.getFirst();
            var37.offset = var36;
            var37.start = var1.getPosition(var3).add(var36);
            var37.end = var31.getRopeHoldPosition(var3);
            var37.startBlockLight = var11;
            var37.endBlockLight = var12;
            var37.startSkyLight = var13;
            var37.endSkyLight = var14;
         }
      } else {
         var2.leashStates = null;
      }

      var2.displayFireAnimation = var1.displayFireAnimation();
      Minecraft var28 = Minecraft.getInstance();
      boolean var32 = var28.shouldEntityAppearGlowing(var1);
      var2.outlineColor = var32 ? ARGB.opaque(var1.getTeamColor()) : 0;
      var2.lightCoords = this.getPackedLightCoords((T)var1, var3);
      b var23 = new b(false);
      var1 = var1;
      var2 = var2;
      Dr.M(var2, var1);
      if (!var23.a()) {
         ;
      }
   }

   public final S createRenderState(T var1, float var2) {
      EntityRenderState var3 = this.createRenderState();
      this.extractRenderState((T)var1, (S)var3, var2);
      this.finalizeRenderState((T)var1, (S)var3);
      return (S)var3;
   }

   public abstract S createRenderState();

   private boolean wrapOperation$bgg000$sodium$preShouldRender(Frustum var1, AABB var2, Operation var3, Entity var4) {
      SodiumWorldRenderer var5 = SodiumWorldRenderer.instanceNullable();
      return var5 == null ? (Boolean)var3.call(new Object[]{var1, var2}) : var5.isEntityVisible(this, var4) && (Boolean)var3.call(new Object[]{var1, var2});
   }

   protected void submitNameDisplay(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4) {
      this.submitNameDisplay(var1, var2, var3, var4, 0);
   }

   protected final <S extends EntityRenderState> void submitNameDisplay(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, int var5) {
      var2.pushPose();
      if (var1.scoreText != null) {
         var3.submitNameTag(var2, var1.nameTagAttachment, var5, var1.scoreText, !var1.isDiscrete, var1.lightCoords, var4);
         var2.translate(0.0F, 9.0F * 1.15F * 0.025F, 0.0F);
      }

      if (var1.nameTag != null) {
         var3.submitNameTag(var2, var1.nameTagAttachment, var5, var1.nameTag, !var1.isDiscrete, var1.lightCoords, var4);
      }

      var2.popPose();
   }

   public final int getPackedLightCoords(T var1, float var2) {
      BlockPos var3 = BlockPos.containing(var1.getLightProbePosition(var2));
      int var4 = LightCoordsUtil.pack(this.getBlockLightLevel((T)var1, var3), this.getSkyLightLevel((T)var1, var3));
      uK var5 = _P.H(uK.class);
      int var10000;
      if (var5 != null && var5.L()) {
         BlockPos var6 = BlockPos.containing(var1.getLightProbePosition(var2));
         var10000 = Li.u(var5, var6, var4);
      } else {
         var10000 = var4;
      }

      return var10000;
   }

   public Vec3 getRenderOffset(S var1) {
      return var1.passengerOffset != null ? var1.passengerOffset : Vec3.ZERO;
   }

   public AABB sodium$getBoundingBoxForCulling(Entity var1) {
      return this.getBoundingBoxForCulling((T)var1);
   }

   private void extractShadowPiece(S var1, Level var2, float var3, MutableBlockPos var4, ChunkAccess var5) {
      float var6 = var3 - (float)(var1.y - var4.getY()) * 0.5F;
      BlockPos var7 = var4.below();
      BlockState var8 = var5.getBlockState(var7);
      if (var8.getRenderShape() != RenderShape.INVISIBLE) {
         int var9 = var2.getMaxLocalRawBrightness(var4);
         if (var9 > 3) {
            if (var8.isCollisionShapeFullBlock(var5, var7)) {
               VoxelShape var10 = var8.getShape(var5, var7);
               if (!var10.isEmpty()) {
                  float var11 = Mth.clamp(var6 * 0.5F * Lightmap.getBrightness(var2.dimensionType(), var9), 0.0F, 1.0F);
                  float var12 = (float)(var4.getX() - var1.x);
                  float var13 = (float)(var4.getY() - var1.y);
                  float var14 = (float)(var4.getZ() - var1.z);
                  var1.shadowPieces.add(new ShadowPiece(var12, var13, var14, var10, var11));
               }
            }
         }
      }
   }

   private void extractShadow(S var1, Minecraft var2, Level var3) {
      var1.shadowPieces.clear();
      if ((Boolean)var2.options.entityShadows().get() && !var1.isInvisible) {
         float var4 = Math.min(this.getShadowRadius((S)var1), 32.0F);
         var1.shadowRadius = var4;
         if (var4 > 0.0F) {
            double var5 = var1.distanceToCameraSq;
            float var7 = (float)((1.0 - var5 / 256.0) * this.getShadowStrength((S)var1));
            if (var7 > 0.0F) {
               int var8 = Mth.floor(var1.x - var4);
               int var9 = Mth.floor(var1.x + var4);
               int var10 = Mth.floor(var1.z - var4);
               int var11 = Mth.floor(var1.z + var4);
               float var12 = Math.min(var7 / 0.5F - 1.0F, var4);
               int var13 = Mth.floor(var1.y - var12);
               int var14 = Mth.floor(var1.y);
               MutableBlockPos var15 = new MutableBlockPos();

               for (int var16 = var10; var16 <= var11; var16++) {
                  for (int var17 = var8; var17 <= var9; var17++) {
                     var15.set(var17, 0, var16);
                     ChunkAccess var18 = var3.getChunk(var15);

                     for (int var19 = var13; var19 <= var14; var19++) {
                        var15.setY(var19);
                        this.extractShadowPiece((S)var1, var3, var7, var15, var18);
                     }
                  }
               }
            }
         }
      } else {
         var1.shadowRadius = 0.0F;
      }
   }

   private static Entity getServerSideEntity(Entity var0) {
      IntegratedServer var1 = Minecraft.getInstance().getSingleplayerServer();
      if (var1 != null) {
         ServerLevel var2 = var1.getLevel(var0.level().dimension());
         if (var2 != null) {
            return var2.getEntity(var0.getId());
         }
      }

      return null;
   }
}
