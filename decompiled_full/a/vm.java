package a;

import net.minecraft.client.model.geom.ModelPart;

record vm(ModelPart pW) implements VE {
   @Override
   public float k() {
      return this.pW.x;
   }

   @Override
   public void d(float var1) {
      this.pW.x = var1;
   }

   @Override
   public float J() {
      return this.pW.y;
   }

   @Override
   public void E(float var1) {
      this.pW.y = var1;
   }

   @Override
   public float W() {
      return this.pW.z;
   }

   @Override
   public void v(float var1) {
      this.pW.z = var1;
   }

   @Override
   public float l() {
      return this.pW.xRot;
   }

   @Override
   public void g(float var1) {
      this.pW.xRot = var1;
   }

   @Override
   public float i() {
      return this.pW.yRot;
   }

   @Override
   public void N(float var1) {
      this.pW.yRot = var1;
   }

   @Override
   public float Z() {
      return this.pW.zRot;
   }

   @Override
   public void S(float var1) {
      this.pW.zRot = var1;
   }

   @Override
   public float E() {
      return this.pW.xScale;
   }

   @Override
   public void l(float var1) {
      this.pW.xScale = var1;
   }

   @Override
   public float U() {
      return this.pW.yScale;
   }

   @Override
   public void t(float var1) {
      this.pW.yScale = var1;
   }

   @Override
   public float T() {
      return this.pW.zScale;
   }

   @Override
   public void u(float var1) {
      this.pW.zScale = var1;
   }
}
