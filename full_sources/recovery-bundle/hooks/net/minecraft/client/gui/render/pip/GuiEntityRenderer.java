package net.minecraft.client.gui.render.pip;

import a.Li;
import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.gui.pip.GuiEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3fc;

public class GuiEntityRenderer extends PictureInPictureRenderer<GuiEntityRenderState> {
   private final EntityRenderDispatcher entityRenderDispatcher;

   public GuiEntityRenderer(EntityRenderDispatcher var1) {
      this.entityRenderDispatcher = var1;
   }

   public Class<GuiEntityRenderState> getRenderStateClass() {
      return GuiEntityRenderState.class;
   }

   protected void renderToTexture(GuiEntityRenderState var1, PoseStack var2, SubmitNodeCollector var3) {
      Minecraft.getInstance().gameRenderer.lighting().setupFor(Entry.ENTITY_IN_UI);
      Vector3fc var4 = var1.translation();
      var2.translate(var4.x(), var4.y(), var4.z());
      var2.mulPose(var1.rotation());
      Quaternionfc var5 = var1.overrideCameraAngle();
      CameraRenderState var6 = new CameraRenderState();
      if (var5 != null) {
         var6.orientation = var5.conjugate(new Quaternionf()).rotateY((float) Math.PI);
      }

      EntityRenderDispatcher var10000 = this.entityRenderDispatcher;
      EntityRenderState var10001 = var1.renderState();
      SubmitNodeCollector var17 = var3;
      PoseStack var16 = var2;
      double var14 = 0.0;
      double var12 = 0.0;
      double var10 = 0.0;
      CameraRenderState var9 = var6;
      EntityRenderState var8 = var10001;
      EntityRenderDispatcher var7 = var10000;
      Li.I(var7, var8, var9, var10, var12, var14, var16, var17);
   }

   protected float getTranslateY(int var1, int var2) {
      return var1 / 2.0F;
   }

   protected String getTextureLabel() {
      return "entity";
   }
}
