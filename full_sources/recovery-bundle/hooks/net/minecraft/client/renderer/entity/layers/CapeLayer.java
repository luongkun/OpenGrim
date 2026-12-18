package net.minecraft.client.renderer.entity.layers;

import a.Dr;
import a.Li;
import b.b;
import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRenderEvents.AllowCapeRender;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.player.PlayerCapeModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.EquipmentAssetManager;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.client.resources.model.EquipmentClientInfo.LayerType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class CapeLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
   private final HumanoidModel<AvatarRenderState> model;
   private final EquipmentAssetManager equipmentAssets;

   public CapeLayer(RenderLayerParent<AvatarRenderState, PlayerModel> var1, EntityModelSet var2, EquipmentAssetManager var3) {
      super(var1);
      this.model = new PlayerCapeModel(var2.bakeLayer(ModelLayers.PLAYER_CAPE));
      this.equipmentAssets = var3;
   }

   public void submit(PoseStack var1, SubmitNodeCollector var2, int var3, AvatarRenderState var4, float var5, float var6) {
      b var18 = new b(true);
      var1 = var1;
      var2 = var2;
      var4 = var4;
      Dr.l((PlayerModel)this.getParentModel());
      if (Dr.H(var4)) {
         var18.c(true);
      }

      if (!var18.a()) {
         CallbackInfo var8 = new CallbackInfo("submit", true);
         this.handler$zop000$fabric_rendering_v1$injectCapeRenderCheck/* $VF was: handler$zop000$fabric-rendering-v1$injectCapeRenderCheck */(
            var1, var2, var3, var4, var5, var6, var8, var4
         );
         if (!var8.isCancelled()) {
            if (!var4.isInvisible && var4.showCape) {
               PlayerSkin var7 = var4.skin;
               if (var7.cape() != null) {
                  if (!this.hasLayer(var4.chestEquipment, LayerType.WINGS)) {
                     var1.pushPose();
                     if (this.hasLayer(var4.chestEquipment, LayerType.HUMANOID)) {
                        var1.translate(0.0F, -0.053125F, 0.06875F);
                     }

                     HumanoidModel var10001 = this.model;
                     RenderType var10004 = RenderTypes.entitySolid(var7.cape().texturePath());
                     Object var17 = null;
                     int var16 = var4.outlineColor;
                     int var15 = OverlayTexture.NO_OVERLAY;
                     int var14 = var3;
                     RenderType var13 = var10004;
                     PoseStack var12 = var1;
                     AvatarRenderState var11 = var4;
                     HumanoidModel var10 = var10001;
                     SubmitNodeCollector var9 = var2;
                     Li.T(var9, var10, var11, var12, var13, var14, var15, var16, (CrumblingOverlay)var17, Dr.F());
                     var1.popPose();
                  }
               }
            }
         }
      }
   }

   public void handler$zop000$fabric_rendering_v1$injectCapeRenderCheck/* $VF was: handler$zop000$fabric-rendering-v1$injectCapeRenderCheck */(
      PoseStack var1, SubmitNodeCollector var2, int var3, AvatarRenderState var4, float var5, float var6, CallbackInfo var7, AvatarRenderState var8
   ) {
      if (!((AllowCapeRender)LivingEntityFeatureRenderEvents.ALLOW_CAPE_RENDER.invoker()).allowCapeRender(var8)) {
         var7.cancel();
      }
   }

   private boolean hasLayer(ItemStack var1, LayerType var2) {
      Equippable var3 = (Equippable)var1.get(DataComponents.EQUIPPABLE);
      if (var3 != null && !var3.assetId().isEmpty()) {
         EquipmentClientInfo var4 = this.equipmentAssets.get((ResourceKey)var3.assetId().get());
         return !var4.getLayers(var2).isEmpty();
      } else {
         return false;
      }
   }
}
