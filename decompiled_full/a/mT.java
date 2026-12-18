package a;

import java.lang.invoke.MethodHandles;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

class mT implements Runnable {
   private @Nullable rq w;
   private @Nullable rq z;
   private float k;
   final nR this$0;
   private static final long a = odd.jN(MethodHandles.lookup().lookupClass());

   private mT(nR var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   void i(Object[] var1) {
      this.w = (rq)var1[0];
      this.z = (rq)var1[1];
      this.k = (Float)var1[2];
   }

   @Override
   public void run() {
      long var1 = a ^ 6037104259072L;
      long var3 = var1 ^ 12630900337410L;
      pY var10000 = this.this$0.J;
      rq var10001 = Objects.requireNonNull(this.w, null);
      Object[] var10006 = new Object[]{null, null, Objects.requireNonNull(this.z, null), this.k};
      var10006[1] = var3;
      var10006[0] = var10001;
      var10000.M(var10006);
   }
}
