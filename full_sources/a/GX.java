package a;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public record GX(PoseStack KI) implements CNB {
   @Override
   public void i(float var1, float var2, float var3) {
      this.KI.translate(var1, var2, var3);
   }

   @Override
   public void O(float var1, float var2, float var3) {
      this.KI.scale(var1, var2, var3);
   }

   @Override
   public void z(float var1) {
      this.KI.mulPose(Axis.XP.rotationDegrees(var1));
   }

   @Override
   public void N(float var1) {
      this.KI.mulPose(Axis.YP.rotationDegrees(var1));
   }

   @Override
   public void M(float var1) {
      this.KI.mulPose(Axis.ZP.rotationDegrees(var1));
   }

   @Override
   public void q(float var1, float var2, float var3) {
      this.KI.mulPose(new Quaternionf().rotationXYZ(var1, var2, var3));
   }

   @Override
   public LI A() {
      return ZN.D(V3.p.gameRenderer.hudProjection.getMatrix(new Matrix4f()).mul(RenderSystem.getModelViewMatrixCopy()).mul(this.KI.last().pose()));
   }
}
