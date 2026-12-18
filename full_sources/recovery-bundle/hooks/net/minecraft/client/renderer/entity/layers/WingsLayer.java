package net.minecraft.client.renderer.entity.layers;

import a.Li;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.equipment.ElytraModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo.LayerType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;

public class WingsLayer<S extends HumanoidRenderState, M extends EntityModel<S>> extends RenderLayer<S, M> {
   private final ElytraModel elytraModel;
   private final ElytraModel elytraBabyModel;
   private final EquipmentLayerRenderer equipmentRenderer;

   public WingsLayer(RenderLayerParent<S, M> var1, EntityModelSet var2, EquipmentLayerRenderer var3) {
      super(var1);
      this.elytraModel = new ElytraModel(var2.bakeLayer(ModelLayers.ELYTRA));
      this.elytraBabyModel = new ElytraModel(var2.bakeLayer(ModelLayers.ELYTRA_BABY));
      this.equipmentRenderer = var3;
   }

   public void submit(PoseStack var1, SubmitNodeCollector var2, int var3, S var4, float var5, float var6) {
      ItemStack var7 = var4.chestEquipment;
      Equippable var8 = (Equippable)var7.get(DataComponents.EQUIPPABLE);
      if (var8 != null && !var8.assetId().isEmpty()) {
         Identifier var9 = getPlayerElytraTexture(var4);
         ElytraModel var10 = var4.isBaby ? this.elytraBabyModel : this.elytraModel;
         var1.pushPose();
         var1.translate(0.0F, 0.0F, 0.125F);
         EquipmentLayerRenderer var10000 = this.equipmentRenderer;
         LayerType var10001 = LayerType.WINGS;
         ResourceKey var10002 = (ResourceKey)var8.assetId().get();
         byte var22 = 0;
         int var21 = var4.outlineColor;
         Identifier var20 = var9;
         int var19 = var3;
         SubmitNodeCollector var18 = var2;
         PoseStack var17 = var1;
         ItemStack var16 = var7;
         HumanoidRenderState var15 = var4;
         ElytraModel var14 = var10;
         ResourceKey var13 = var10002;
         LayerType var12 = var10001;
         EquipmentLayerRenderer var11 = var10000;
         Li.W(var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22);
         var1.popPose();
      }
   }

   private static Identifier getPlayerElytraTexture(HumanoidRenderState var0) {
      if (var0 instanceof AvatarRenderState var1) {
         PlayerSkin var2 = var1.skin;
         if (var2.elytra() != null) {
            return var2.elytra().texturePath();
         }

         if (var2.cape() != null && var1.showCape) {
            return var2.cape().texturePath();
         }
      }

      return null;
   }
}
