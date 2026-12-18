package a;

record At(pD fx, long UE) implements dS {
   @Override
   public pD C(float var1, float var2, long var3) {
      long var5 = this.UE * 1000000L;
      pD var10000 = this.fx;
      double var10001 = Vc.S(new Object[]{(double)(var3 % var5) / var5});
      Object[] var10004 = new Object[]{null, null, var2};
      var10004[1] = var10001;
      var10004[0] = var10000;
      return Vc.h(var10004);
   }

   At R() {
      return new At(this.fx.c(0.5), this.UE);
   }
}
