package a;

record Mh(g8 oN, float I4, int iq) implements r9 {
   @Override
   public int x() {
      return WL.C.length;
   }

   @Override
   public void A(B7 var1, int var2) {
      float[] var3 = WL.C[var2];
      float var4 = this.I4 * 2.0F;
      var1.c(this.oN, -this.I4 + var4 * var3[0], -this.I4 + var4 * var3[1], 0.0F).v(this.iq).P(var3[0], var3[1]).n(0, 240);
   }
}
