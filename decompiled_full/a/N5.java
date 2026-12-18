package a;

import java.util.function.Consumer;

class N5 implements Consumer<B7> {
   private iC T = new iC();
   private float j;
   private float V;
   private float a;
   private float S;
   private int P;

   private N5() {
   }

   void T(Object[] var1) {
      double var7 = (Double)var1[3];
      double var3 = (Double)var1[1];
      double var9 = (Double)var1[4];
      double var5 = (Double)var1[2];
      this.T = (iC)var1[0];
      this.j = (float)var3;
      this.V = (float)var5;
      this.a = (float)(var3 + var7);
      this.S = (float)(var5 + var9);
      this.P = (Integer)var1[5];
   }

   public void a(B7 var1) {
      var1.K(this.T, this.j, this.V).v(this.P);
      var1.K(this.T, this.j, this.S).v(this.P);
      var1.K(this.T, this.a, this.S).v(this.P);
      var1.K(this.T, this.a, this.V).v(this.P);
   }
}
