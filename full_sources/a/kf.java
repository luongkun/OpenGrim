package a;

import java.util.Objects;
import org.jspecify.annotations.Nullable;

class kf implements Runnable {
   private @Nullable rq A;

   private kf() {
   }

   void Z(Object[] var1) {
      this.A = (rq)var1[0];

      try {
         CJB.M((VX)var1[1], this);
      } finally {
         this.A = null;
      }
   }

   @Override
   public void run() {
      jX.K.A(new Object[]{Objects.requireNonNull(this.A, null), jX.q});
   }
}
