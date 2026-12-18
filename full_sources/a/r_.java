package a;

public class r_ extends r6 {
   private static final float V = 1.5F;
   private final String L;

   public r_(Uk var1, N9 var2, String var3) {
      super(var1, var2);
      this.L = var3;
   }

   @Override
   public boolean M() {
      return false;
   }

   @Override
   public void B(AZ var1) {
      zr var2 = var1.V();
      float var3 = var1.M();
      mz var4 = var1.w().x(0.0, var2.e(var2.b()) / 2.0F, 0.0);
      s1 var5 = ia.N().R().S().I(s1.V(cI.n, Math.toRadians(var3)));
      pD var6 = var1.j();
      bT var7 = var1.Z(a2.C, a2.T(Fh.h(this.L), var6).g(true), i3.Z);
      var7.r(a2.B(var4, var5, -0.75, -0.75, 0.01, 1.5, 1.5), od.T);
      var1.i(var6);
   }
}
