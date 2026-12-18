package net.minecraft.client.renderer.entity;

import a.V3;
import a._P;
import a.u_;
import b.b;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.state.FishingHookRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.phys.Vec3;

public class FishingHookRenderer extends EntityRenderer<FishingHook, FishingHookRenderState> {
   private static final Identifier TEXTURE_LOCATION = Identifier.withDefaultNamespace("textures/entity/fishing/fishing_hook.png");
   private static final RenderType RENDER_TYPE = RenderTypes.entityCutoutCull(TEXTURE_LOCATION);
   private static final double VIEW_BOBBING_SCALE = 960.0;

   public FishingHookRenderer(Context var1) {
      super(var1);
   }

   private static float fraction(int var0, int var1) {
      return (float)var0 / var1;
   }

   public void submit(FishingHookRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4) {
      var2.pushPose();
      var2.pushPose();
      var2.scale(0.5F, 0.5F, 0.5F);
      var2.mulPose(var4.orientation);
      var3.submitCustomGeometry(var2, RENDER_TYPE, (var1x, var2x) -> {
         vertex(var2x, var1x, var1.lightCoords, 0.0F, 0, 0, 1);
         vertex(var2x, var1x, var1.lightCoords, 1.0F, 0, 1, 1);
         vertex(var2x, var1x, var1.lightCoords, 1.0F, 1, 1, 0);
         vertex(var2x, var1x, var1.lightCoords, 0.0F, 1, 0, 0);
      });
      var2.popPose();
      float var5 = (float)var1.lineOriginOffset.x;
      float var6 = (float)var1.lineOriginOffset.y;
      float var7 = (float)var1.lineOriginOffset.z;
      float var8 = Minecraft.getInstance().gameRenderer.gameRenderState().windowRenderState.appropriateLineWidth;
      var3.submitCustomGeometry(var2, RenderTypes.lines(), (var4x, var5x) -> {
         byte var6x = 16;

         for (int var7x = 0; var7x < 16; var7x++) {
            float var8x = fraction(var7x, 16);
            float var9 = fraction(var7x + 1, 16);
            stringVertex(var5, var6, var7, var5x, var4x, var8x, var9, var8);
            stringVertex(var5, var6, var7, var5x, var4x, var9, var8x, var8);
         }
      });
      var2.popPose();
      super.submit(var1, var2, var3, var4);
   }

   protected boolean affectedByCulling(FishingHook var1) {
      return false;
   }

   private static void vertex(VertexConsumer var0, Pose var1, int var2, float var3, int var4, int var5, int var6) {
      var0.addVertex(var1, var3 - 0.5F, var4 - 0.5F, 0.0F)
         .setColor(-1)
         .setUv(var5, var6)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(var2)
         .setNormal(var1, 0.0F, 1.0F, 0.0F);
   }

   public boolean shouldRender(FishingHook var1, Frustum var2, double var3, double var5, double var7) {
      b var9 = new b(true);
      var1 = var1;
      var2 = var2;
      if (V3.p.player != null && var1.getHookedIn() == V3.p.player) {
         u_ var10 = _P.H(u_.class);
         if (var10 != null && var10.L() && var10.P().P()) {
            var9.d(false);
         }
      }

      return var9.a() ? (Boolean)var9.b() : super.shouldRender(var1, var2, var3, var5, var7) && var1.getPlayerOwner() != null;
   }

   public void extractRenderState(FishingHook var1, FishingHookRenderState var2, float var3) {
      super.extractRenderState(var1, var2, var3);
      Player var4 = var1.getPlayerOwner();
      if (var4 == null) {
         var2.lineOriginOffset = Vec3.ZERO;
      } else {
         float var5 = var4.getAttackAnim(var3);
         float var6 = Mth.sin(Mth.sqrt(var5) * (float) Math.PI);
         Vec3 var7 = this.getPlayerHandPos(var4, var6, var3);
         Vec3 var8 = var1.getPosition(var3).add(0.0, 0.25, 0.0);
         var2.lineOriginOffset = var7.subtract(var8);
      }
   }

   public FishingHookRenderState createRenderState() {
      return new FishingHookRenderState();
   }

   public static HumanoidArm getHoldingArm(Player var0) {
      return var0.getMainHandItem().getItem() instanceof FishingRodItem ? var0.getMainArm() : var0.getMainArm().getOpposite();
   }

   private static void stringVertex(float var0, float var1, float var2, VertexConsumer var3, Pose var4, float var5, float var6, float var7) {
      float var8 = var0 * var5;
      float var9 = var1 * (var5 * var5 + var5) * 0.5F + 0.25F;
      float var10 = var2 * var5;
      float var11 = var0 * var6 - var8;
      float var12 = var1 * (var6 * var6 + var6) * 0.5F + 0.25F - var9;
      float var13 = var2 * var6 - var10;
      float var14 = Mth.sqrt(var11 * var11 + var12 * var12 + var13 * var13);
      var11 /= var14;
      var12 /= var14;
      var13 /= var14;
      var3.addVertex(var4, var8, var9, var10).setColor(-16777216).setNormal(var4, var11, var12, var13).setLineWidth(var7);
   }

   private Vec3 getPlayerHandPos(Player var1, float var2, float var3) {
      int var4 = getHoldingArm(var1) == HumanoidArm.RIGHT ? 1 : -1;
      if (this.entityRenderDispatcher.options.getCameraType().isFirstPerson() && var1 == Minecraft.getInstance().player) {
         float var16 = ((Integer)this.entityRenderDispatcher.options.fov().get()).intValue();
         double var17 = 960.0 / var16;
         Vec3 var18 = this.entityRenderDispatcher
            .camera
            .getNearPlane(var16)
            .getPointOnPlane(var4 * 0.525F, -0.1F)
            .scale(var17)
            .yRot(var2 * 0.5F)
            .xRot(-var2 * 0.7F);
         return var1.getEyePosition(var3).add(var18);
      } else {
         float var5 = Mth.lerp(var3, var1.yBodyRotO, var1.yBodyRot) * (float) (Math.PI / 180.0);
         double var6 = Mth.sin(var5);
         double var8 = Mth.cos(var5);
         float var10 = var1.getScale();
         double var11 = var4 * 0.35 * var10;
         double var13 = 0.8 * var10;
         float var15 = var1.isCrouching() ? -0.1875F : 0.0F;
         return var1.getEyePosition(var3).add(-var8 * var11 - var6 * var13, var15 - 0.45 * var10, -var6 * var11 + var8 * var13);
      }
   }
}
