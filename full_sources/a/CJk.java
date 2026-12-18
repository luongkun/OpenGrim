package a;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollector.CustomGeometryRenderer;
import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState.LeashState;
import net.minecraft.client.renderer.entity.state.EntityRenderState.ShadowPiece;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.gizmos.DrawableGizmoPrimitives.Group;
import net.minecraft.client.renderer.item.ItemStackRenderState.FoilType;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.QuadParticleRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Quaternionf;

class CJk implements OrderedSubmitNodeCollector {
   private final OrderedSubmitNodeCollector w;
   protected final jm e;

   CJk(OrderedSubmitNodeCollector var1, jm var2) {
      this.w = var1;
      this.e = var2;
   }

   public void submitShadow(PoseStack var1, float var2, List<ShadowPiece> var3) {
      this.w.submitShadow(var1, var2, var3);
   }

   public void submitNameTag(PoseStack var1, Vec3 var2, int var3, Component var4, boolean var5, int var6, CameraRenderState var7) {
      this.w.submitNameTag(var1, var2, var3, var4, var5, var6, var7);
   }

   public void submitText(
      PoseStack var1, float var2, float var3, FormattedCharSequence var4, boolean var5, DisplayMode var6, int var7, int var8, int var9, int var10
   ) {
      this.w.submitText(var1, var2, var3, var4, var5, var6, var7, this.e.H(var8), this.e.H(var9), this.e.H(var10));
   }

   public void submitFlame(PoseStack var1, EntityRenderState var2, Quaternionf var3) {
      this.w.submitFlame(var1, var2, var3);
   }

   public void submitLeash(PoseStack var1, LeashState var2) {
      this.w.submitLeash(var1, var2);
   }

   public <S> void submitModel(
      Model<? super S> var1, S var2, PoseStack var3, RenderType var4, int var5, int var6, int var7, TextureAtlasSprite var8, int var9, CrumblingOverlay var10
   ) {
      this.w.submitModel(var1, var2, var3, this.e.n(var4), var5, var6, this.e.H(var7), var8, this.e.H(var9), var10);
   }

   public void submitMovingBlock(PoseStack var1, MovingBlockRenderState var2, int var3) {
      this.w.submitMovingBlock(var1, var2, this.e.H(var3));
   }

   public void submitBreakingBlockModel(PoseStack var1, List<BlockStateModelPart> var2, int var3) {
      this.w.submitBreakingBlockModel(var1, var2, var3);
   }

   public void submitBlockModel(PoseStack var1, RenderType var2, List<BlockStateModelPart> var3, int[] var4, int var5, int var6, int var7) {
      this.w.submitBlockModel(var1, this.e.n(var2), var3, this.e.V(var4), var5, var6, this.e.H(var7));
   }

   public void submitShapeOutline(PoseStack var1, VoxelShape var2, RenderType var3, int var4, float var5, boolean var6) {
      this.w.submitShapeOutline(var1, var2, this.e.n(var3), this.e.H(var4), var5, var6);
   }

   public void submitItem(PoseStack var1, ItemDisplayContext var2, int var3, int var4, int var5, int[] var6, List<BakedQuad> var7, FoilType var8) {
      this.w.submitItem(var1, var2, var3, var4, this.e.H(var5), this.e.V(var6), this.e.E(var7), var8);
   }

   public void submitCustomGeometry(PoseStack var1, RenderType var2, CustomGeometryRenderer var3) {
      this.w.submitCustomGeometry(var1, this.e.n(var2), (var2x, var3x) -> var3.render(var2x, new CNl(var3x, this.e)));
   }

   public void submitQuadParticleGroup(QuadParticleRenderState var1) {
      this.w.submitQuadParticleGroup(var1);
   }

   public void submitGizmoPrimitives(Group var1, CameraRenderState var2, boolean var3) {
      this.w.submitGizmoPrimitives(var1, var2, var3);
   }
}
