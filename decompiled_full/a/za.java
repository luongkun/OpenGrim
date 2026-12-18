package a;

import java.lang.invoke.MethodHandles;

public non-sealed class za implements V, nP {
   private final cg f;
   private final CFd P;
   private static final long a = odd.bN(MethodHandles.lookup().lookupClass());

   za(cg var1, CFd var2) {
      this.f = var1;
      this.P = var2;
   }

   @Override
   public cg V() {
      return this.f;
   }

   @Override
   public CNw T(nR var1) {
      long var2 = a ^ 130846378229699L;
      long var4 = var2 ^ 75143382899769L;
      return var1.i(new Object[]{var4, this.P.G()});
   }

   @Override
   public void Q(pD var1, t var2) {
      long var3 = a ^ 50441794558734L;
      long var5 = var3 ^ 59518154811052L;
      this.P.E(cg.Z(new Object[]{var5, var1}), var2);
   }

   @Override
   public void v(pD var1) {
      long var2 = a ^ 76639129302446L;
      long var4 = var2 ^ 103844580509708L;
      this.P.n(cg.Z(new Object[]{var4, var1}));
   }

   @Override
   public boolean N() {
      return this.P.e();
   }

   @Override
   public pD H() {
      return this.P.W();
   }

   @Override
   public void e() {
      this.P.y();
   }
}
