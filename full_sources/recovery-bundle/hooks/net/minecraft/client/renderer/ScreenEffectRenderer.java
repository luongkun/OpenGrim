package net.minecraft.client.renderer;

import a._P;
import a.u_;
import b.b;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.llamalad7.mixinextras.sugar.impl.ref.generated.LocalRefImpl;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.BlockStateModelSet;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.WindowRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.resources.model.sprite.Material.Baked;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class ScreenEffectRenderer {
   private static final Identifier UNDERWATER_LOCATION = Identifier.withDefaultNamespace("textures/misc/underwater.png");
   private final Minecraft minecraft;
   private final SpriteGetter sprites;
   public static final int ITEM_ACTIVATION_ANIMATION_LENGTH = 40;
   private ItemStack itemActivationItem;
   private int itemActivationTicks;
   private float itemActivationOffX;
   private float itemActivationOffY;
   private static BlockPos pos;

   public ScreenEffectRenderer(Minecraft var1, SpriteGetter var2) {
      this.minecraft = var1;
      this.sprites = var2;
   }

   public void tick() {
      if (this.itemActivationTicks > 0) {
         this.itemActivationTicks--;
         if (this.itemActivationTicks == 0) {
            this.itemActivationItem = null;
         }
      }
   }

   public void submit(boolean var1, boolean var2, float var3, SubmitNodeCollector var4, boolean var5) {
      PoseStack var6 = new PoseStack();
      Player var7 = this.minecraft.player;
      if (var1 && !var2) {
         BlockState var8 = getViewBlockingState(var7);
         if (var8 != null) {
            BlockStateModelSet var9 = this.minecraft.getModelManager().getBlockStateModelSet();
            BlockState var12 = var8;
            BlockStateModelSet var11 = var9;
            Operation var10002 = var0 -> {
               WrapOperationRuntime.checkArgumentCount(
                  var0, 2, "[net.minecraft.client.renderer.block.BlockStateModelSet, net.minecraft.world.level.block.state.BlockState]"
               );
               return ((BlockStateModelSet)var0[0]).getParticleMaterial((BlockState)var0[1]);
            };
            LocalRefImpl var13 = new LocalRefImpl();
            var13.init(var7);
            Baked var10000 = wrapOperation$znn000$fabric_renderer_api_v1$getParticleMaterialProxy$mixinextras$bridge$19/* $VF was: wrapOperation$znn000$fabric-renderer-api-v1$getParticleMaterialProxy$mixinextras$bridge$19 */(
               var11, var12, var10002, var13
            );
            var7 = (Player)var13.dispose();
            TextureAtlasSprite var10 = var10000.sprite();
            submitBlockSprite(var10, var6, var4, -15132391);
         }

         if (!this.minecraft.player.isSpectator()) {
            if (this.minecraft.player.isEyeInFluid(FluidTags.WATER)) {
               submitWater(this.minecraft, var6, var4);
            }

            if (this.minecraft.player.isOnFire()) {
               TextureAtlasSprite var15 = this.sprites.get(ModelBakery.FIRE_1);
               submitFire(var6, var4, var15);
            }
         }
      }

      if (!var5) {
         this.renderItemActivationAnimation(var6, var3, var4);
      }
   }

   public void resetItemActivation() {
      this.itemActivationItem = null;
   }

   public void displayItemActivation(ItemStack var1, RandomSource var2) {
      this.itemActivationItem = var1;
      this.itemActivationTicks = 40;
      this.itemActivationOffX = var2.nextFloat() * 2.0F - 1.0F;
      this.itemActivationOffY = var2.nextFloat() * 2.0F - 1.0F;
   }

   private static void handler$znn000$fabric_renderer_api_v1$onReturnGetInWallBlockState/* $VF was: handler$znn000$fabric-renderer-api-v1$onReturnGetInWallBlockState */(
      CallbackInfoReturnable var0, MutableBlockPos var1
   ) {
      pos = var1.immutable();
   }

   private static Baked wrapOperation$znn000$fabric_renderer_api_v1$getParticleMaterialProxy/* $VF was: wrapOperation$znn000$fabric-renderer-api-v1$getParticleMaterialProxy */(
      BlockStateModelSet var0, BlockState var1, Operation var2, Player var3
   ) {
      if (pos != null && var3.level() instanceof BlockAndTintGetter var4) {
         Baked var6 = var0.getParticleMaterial(var1, var4, pos);
         pos = null;
         return var6;
      } else {
         return (Baked)var2.call(new Object[]{var0, var1});
      }
   }

   private void renderItemActivationAnimation(PoseStack var1, float var2, SubmitNodeCollector var3) {
      if (this.itemActivationItem != null && this.itemActivationTicks > 0) {
         int var4 = 40 - this.itemActivationTicks;
         float var5 = (var4 + var2) / 40.0F;
         float var6 = var5 * var5;
         float var7 = var5 * var6;
         float var8 = 10.25F * var7 * var6 - 24.95F * var6 * var6 + 25.5F * var7 - 13.8F * var6 + 4.0F * var5;
         float var9 = var8 * (float) Math.PI;
         WindowRenderState var10 = this.minecraft.gameRenderer.gameRenderState().windowRenderState;
         float var11 = (float)var10.width / var10.height;
         float var12 = this.itemActivationOffX * 0.3F * var11;
         float var13 = this.itemActivationOffY * 0.3F;
         var1.pushPose();
         var1.translate(var12 * Mth.abs(Mth.sin(var9 * 2.0F)), var13 * Mth.abs(Mth.sin(var9 * 2.0F)), -10.0F + 9.0F * Mth.sin(var9));
         float var14 = 0.8F;
         var1.scale(0.8F, 0.8F, 0.8F);
         var1.mulPose(Axis.YP.rotationDegrees(900.0F * Mth.abs(Mth.sin(var9))));
         var1.mulPose(Axis.XP.rotationDegrees(6.0F * Mth.cos(var5 * 8.0F)));
         var1.mulPose(Axis.ZP.rotationDegrees(6.0F * Mth.cos(var5 * 8.0F)));
         this.minecraft.gameRenderer.lighting().setupFor(Entry.ITEMS_3D);
         ItemStackRenderState var15 = new ItemStackRenderState();
         this.minecraft.getItemModelResolver().updateForTopItem(var15, this.itemActivationItem, ItemDisplayContext.FIXED, this.minecraft.level, null, 0);
         var15.submit(var1, var3, 15728880, OverlayTexture.NO_OVERLAY, 0);
         var1.popPose();
      }
   }

   private static Baked wrapOperation$znn000$fabric_renderer_api_v1$getParticleMaterialProxy$mixinextras$bridge$19/* $VF was: wrapOperation$znn000$fabric-renderer-api-v1$getParticleMaterialProxy$mixinextras$bridge$19 */(
      BlockStateModelSet var0, BlockState var1, Operation var2, LocalRef var3
   ) {
      return wrapOperation$znn000$fabric_renderer_api_v1$getParticleMaterialProxy/* $VF was: wrapOperation$znn000$fabric-renderer-api-v1$getParticleMaterialProxy */(
         var0, var1, var2, (Player)var3.get()
      );
   }

   private static void submitFire(PoseStack var0, SubmitNodeCollector var1, TextureAtlasSprite var2) {
      b var3 = new b(true);
      u_ var4 = _P.H(u_.class);
      if (var4 != null && var4.L() && var4.J().P()) {
         var3.c(true);
      }

      if (!var3.a()) {
         var1.submitCustomGeometry(var0, RenderTypes.fireScreenEffect(var2.atlasLocation()), (var1x, var2x) -> {
            Matrix4f var3x = new Matrix4f();
            var3x.set(var1x.pose());
            var3x.translate(0.24F, -0.3F, 0.0F);
            var3x.rotateY((float) (-Math.PI / 18));
            buildFireQuad(var2, var2x, var3x);
            var3x.set(var1x.pose());
            var3x.translate(-0.24F, -0.3F, 0.0F);
            var3x.rotateY((float) (Math.PI / 18));
            buildFireQuad(var2, var2x, var3x);
         });
      }
   }

   private static void buildQuad(
      VertexConsumer var0,
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11
   ) {
      var0.addVertex(var1, var2, var3, var6).setUv(var7, var8).setColor(var11);
      var0.addVertex(var1, var4, var3, var6).setUv(var9, var8).setColor(var11);
      var0.addVertex(var1, var4, var5, var6).setUv(var9, var10).setColor(var11);
      var0.addVertex(var1, var2, var5, var6).setUv(var7, var10).setColor(var11);
   }

   private static BlockState getViewBlockingState(Player var0) {
      if (var0.noPhysics) {
         return null;
      }

      MutableBlockPos var1 = new MutableBlockPos();

      for (int var2 = 0; var2 < 8; var2++) {
         var1.set(
            var0.getX() + ((var2 >> 0) % 2 - 0.5F) * var0.getBbWidth() * 0.8F,
            var0.getEyeY() + ((var2 >> 1) % 2 - 0.5F) * 0.1F * var0.getScale(),
            var0.getZ() + ((var2 >> 2) % 2 - 0.5F) * var0.getBbWidth() * 0.8F
         );
         BlockState var3 = var0.level().getBlockState(var1);
         if (var3.getRenderShape() != RenderShape.INVISIBLE && var3.isViewBlocking(var0.level(), var1)) {
            handler$znn000$fabric_renderer_api_v1$onReturnGetInWallBlockState/* $VF was: handler$znn000$fabric-renderer-api-v1$onReturnGetInWallBlockState */(
               null, var1
            );
            return var3;
         }
      }

      return null;
   }

   private static void buildFireQuad(TextureAtlasSprite var0, VertexConsumer var1, Matrix4f var2) {
      float var3 = 1.0F;
      buildSpriteQuad(var1, var2, var0, -0.5F, -0.5F, 0.5F, 0.5F, -0.5F, -436207617);
   }

   private static void submitWater(Minecraft var0, PoseStack var1, SubmitNodeCollector var2) {
      b var9 = new b(true);
      u_ var10 = _P.H(u_.class);
      if (var10 != null && var10.L() && var10.T().P()) {
         var9.c(true);
      }

      if (!var9.a()) {
         LocalPlayer var3 = var0.player;
         BlockPos var4 = BlockPos.containing(var3.getEyePosition());
         float var5 = Lightmap.getBrightness(var3.level().dimensionType(), var3.level().getMaxLocalRawBrightness(var4));
         int var6 = ARGB.colorFromFloat(0.1F, var5, var5, var5);
         float var7 = -var3.getYRot() / 64.0F;
         float var8 = var3.getXRot() / 64.0F;
         var2.submitCustomGeometry(var1, RenderTypes.blockScreenEffect(UNDERWATER_LOCATION), (var3x, var4x) -> {
            float var5x = 4.0F;
            buildQuad(var4x, var3x.pose(), -1.0F, -1.0F, 1.0F, 1.0F, -0.5F, var7 + 4.0F, var8 + 4.0F, var7, var8, var6);
         });
      }
   }

   private static void buildSpriteQuad(
      VertexConsumer var0, Matrix4f var1, TextureAtlasSprite var2, float var3, float var4, float var5, float var6, float var7, int var8
   ) {
      buildQuad(var0, var1, var3, var4, var5, var6, var7, var2.getU1(), var2.getV1(), var2.getU0(), var2.getV0(), var8);
   }

   private static void submitBlockSprite(TextureAtlasSprite var0, PoseStack var1, SubmitNodeCollector var2, int var3) {
      b var4 = new b(true);
      u_ var5 = _P.H(u_.class);
      if (var5 != null && var5.L() && var5.E().P()) {
         var4.c(true);
      }

      if (!var4.a()) {
         var2.submitCustomGeometry(
            var1,
            RenderTypes.blockScreenEffect(var0.atlasLocation()),
            (var2x, var3x) -> buildSpriteQuad(var3x, var2x.pose(), var0, -1.0F, -1.0F, 1.0F, 1.0F, -0.5F, var3)
         );
      }
   }
}
