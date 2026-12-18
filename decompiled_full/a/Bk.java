package a;

import java.lang.invoke.MethodHandles;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

class Bk implements Runnable {
   private @Nullable WF m;
   private @Nullable jI P;
   private int d;
   private int U;
   final nR this$0;
   private static final long a = odd.mN(MethodHandles.lookup().lookupClass());

   private Bk(nR var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   void s(Object[] var1) {
      this.m = (WF)var1[0];
      this.P = (jI)var1[1];
      this.d = (Integer)var1[2];
      this.U = (Integer)var1[3];
   }

   @Override
   public void run() {
      long var1 = a ^ 92530759492992L;
      long var3 = var1 ^ 92752782938315L;
      WF var5 = this.m;
      this.m = null;
      pY var10000 = this.this$0.J;
      int var10001 = this.d;
      Object[] var10005 = new Object[]{null, null, this.U};
      var10005[1] = var3;
      var10005[0] = var10001;
      var10000.l(var10005);
      var5.U(this.P, this.d, this.U);
   }
}
