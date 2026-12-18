package a;

public class Ad extends A7<KS, Ad> {
   public Ad(N9 var1) {
      super(var1, KS.C);
   }

   public Ad(xr var1, N9 var2) {
      super(var1, var2, KS.C);
   }

   public eX H() {
      return this.f().Vp();
   }

   public eX Y() {
      return this.f().Vb();
   }

   public Ad Q(eX var1) {
      return this.A(this.f().k(var1));
   }

   public Ad E(eX var1) {
      return this.A(this.f().D(var1));
   }

   public Ad E(float var1, float var2) {
      return this.Q(new eX(var1, var2));
   }

   public Ad D(float var1, float var2) {
      return this.E(new eX(var1, var2));
   }

   public Ad n(cU var1) {
      return this.Q(new eX(var1.T(), var1.y()));
   }

   public Ad E(cU var1) {
      return this.E(new eX(var1.T(), var1.y()));
   }

   @Override
   protected CJQ j() {
      return this.f().I();
   }

   @Override
   protected void r(CJQ var1) {
      try {
         if (var1.p()) {
            this.A(this.f().g(var1.e()));
         }
      } catch (Pl var2) {
         throw a(var2);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }
}
