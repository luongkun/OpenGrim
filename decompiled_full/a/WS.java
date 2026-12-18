package a;

import org.joml.Matrix4f;

class WS {
   private Matrix4f x;
   private float z;
   private float H;
   private float g;
   private float R;
   private float J;

   private WS() {
   }

   private WS Z(Object[] var1) {
      this.x = (Matrix4f)var1[0];
      this.z = (Float)var1[1];
      this.H = (Float)var1[2];
      this.g = (Float)var1[3];
      this.R = (Float)var1[4];
      this.J = (Float)var1[5];
      return this;
   }
}
