package a;

import java.lang.invoke.MethodHandles;

public non-sealed class zG implements V, CJs {
   private final cg m;
   private final CNw k;
   private static final long a = odd.cN(MethodHandles.lookup().lookupClass());

   zG(cg var1, CNw var2) {
      this.m = var1;
      this.k = var2;
   }

   @Override
   public cg V() {
      return this.m;
   }

   @Override
   public CNw T(nR var1) {
      long var2 = a ^ 35992929887103L;
      long var4 = var2 ^ 75143382899769L;
      CNw var10002 = this.k;
      return var1.i(new Object[]{var4, var10002});
   }

   @Override
   public void X(int var1, double var2) {
      this.k.x(var1, var2);
   }

   @Override
   public void f(double var1) {
      this.k.i(var1);
   }
}
