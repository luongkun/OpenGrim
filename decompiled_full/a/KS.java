package a;

public record KS(eX Vp, eX Vb) {
   private static final String t = "start";
   private static final String G = "end";
   private static final String P = "x";
   private static final String L = "y";
   public static final KS C = new KS(eX.a, new eX(1.0F, 1.0F));

   public KS k(eX var1) {
      return new KS(var1, this.Vb);
   }

   public KS D(eX var1) {
      return new KS(this.Vp, var1);
   }

   public C0E I() {
      C0E var1 = new C0E();
      var1.w("start", Z(this.Vp));
      var1.w("end", Z(this.Vb));
      return var1;
   }

   public KS g(C0E var1) {
      return new KS(J(var1, "start", this.Vp), J(var1, "end", this.Vb));
   }

   private static C0E Z(eX var0) {
      C0E var1 = new C0E();
      if (var0 != null) {
         var1.n("x", var0.R);
         var1.n("y", var0.b);
      }

      return var1;
   }

   private static eX J(C0E var0, String var1, eX var2) {
      CJQ var3 = var0.k(var1);
      if (var3 != null && var3.p()) {
         C0E var4 = var3.e();
         float var5 = var2 != null ? var2.R : 0.0F;
         float var6 = var2 != null ? var2.b : 0.0F;
         float var7 = var4.M("x") ? var4.k("x").C() : var5;
         float var8 = var4.M("y") ? var4.k("y").C() : var6;
         return new eX(var7, var8);
      } else {
         return var2;
      }
   }
}
