package a;

import java.lang.invoke.MethodHandles;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

class FX implements Runnable {
   private @Nullable rq c;
   private @Nullable rq T;
   private static final long a = odd.ct(MethodHandles.lookup().lookupClass());

   private FX() {
   }

   rq Q(Object[] var1) {
      rq var3 = (rq)var1[0];
      this.c = var3;
      this.T = var3;

      try {
         CJB.M((VX)var1[1], this);
         return Objects.requireNonNull(this.T, null);
      } finally {
         this.c = null;
         this.T = null;
      }
   }

   @Override
   public void run() {
      long var1 = a ^ 64556600805341L;
      long var3 = var1 ^ 16711172735410L;
      this.T = jX.k(new Object[]{jX.L, var3, Objects.requireNonNull(this.c, null)});
   }
}
