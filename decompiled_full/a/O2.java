package a;

public class O2 {
   private vE j = new vE(0.0F, 0.0F);
   private final vE u = new vE(0.0F, 0.0F);
   private boolean E;

   float v(Object[] var1) {
      return wK.N((Float)var1[0], this.u.z, this.j.z);
   }

   float S(Object[] var1) {
      return wK.N((Float)var1[0], this.u.B, this.j.B);
   }

   float c(Object[] var1) {
      return 0.0F;
   }

   vE U(Object[] var1) {
      float var2 = (Float)var1[0];
      return new vE(this.v(new Object[]{var2}), this.S(new Object[]{var2}), this.c(new Object[]{var2}));
   }
}
