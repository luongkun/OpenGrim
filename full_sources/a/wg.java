package a;

public class wg extends wX {
   public wg() {
      this(0, 0, 0);
   }

   public wg(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   @Override
   public wX z(int var1, int var2, int var3) {
      return super.z(var1, var2, var3).D();
   }

   @Override
   public wX O(iq var1, int var2) {
      return super.O(var1, var2).D();
   }

   @Override
   public wX o(CU var1, int var2) {
      return super.o(var1, var2).D();
   }

   public wg n(int var1, int var2, int var3) {
      this.m(var1);
      this.N(var2);
      this.K(var3);
      return this;
   }

   public wg y(wq var1) {
      return this.n(var1.W(), var1.O(), var1.S());
   }

   public wg j(wq var1, iq var2) {
      return this.n(var1.W() + var2.K(), var1.O() + var2.s(), var1.S() + var2.V());
   }

   @Override
   public wX D() {
      return new wX(this);
   }
}
