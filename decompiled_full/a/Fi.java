package a;

class Fi {
   private float l;
   private float p;
   private float b;
   private float W;
   private float n;
   private float r;

   private Fi() {
   }

   void M(Object[] var1) {
      this.l = (Float)var1[0];
      this.p = (Float)var1[1];
      this.b = (Float)var1[2];
      this.W = (Float)var1[3];
      this.n = (Float)var1[4];
      this.r = (Float)var1[5];
   }

   float h(Object[] var1) {
      float var2 = (Float)var1[0];
      return this.l + var2 * this.b;
   }

   float e(Object[] var1) {
      float var2 = (Float)var1[0];
      return this.p + this.W - (var2 - this.n) / (this.r - this.n) * this.W;
   }

   float H(Object[] var1) {
      float var2 = (Float)var1[0];
      return this.n + (this.p + this.W - var2) / this.W * (this.r - this.n);
   }
}
