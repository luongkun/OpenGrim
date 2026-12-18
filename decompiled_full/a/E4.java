package a;

import java.lang.invoke.MethodHandles;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

class E4 implements Runnable {
   private int D;
   private int r;
   private @Nullable rq L;
   private int N;
   final nR this$0;
   private static final long a = odd.kN(MethodHandles.lookup().lookupClass());

   private E4(nR var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   void u(Object[] var1) {
      this.D = (Integer)var1[0];
      this.r = (Integer)var1[1];
      this.L = (rq)var1[2];
      this.N = (Integer)var1[3];
   }

   @Override
   public void run() {
      long var1 = a ^ 114170473850566L;
      long var3 = var1 ^ 37578938328258L;
      nR var10000 = this.this$0;
      int var10001 = this.D;
      int var10003 = this.r;
      Object[] var10007 = new Object[]{null, null, null, this.L, this.N};
      var10007[2] = var10003;
      var10007[1] = var3;
      var10007[0] = var10001;
      var10000.t(var10007);
      this.this$0.Lq.Y();
   }
}
