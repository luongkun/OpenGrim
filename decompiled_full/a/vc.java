package a;

import java.util.Objects;
import org.jspecify.annotations.Nullable;

class vc implements Runnable {
   private @Nullable jI R;
   private float A;
   final nR this$0;

   private vc(nR var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   void F(Object[] var1) {
      this.R = (jI)var1[0];
      this.A = (Float)var1[1];
   }

   @Override
   public void run() {
      this.this$0.J.a(new Object[]{Objects.requireNonNull(this.R, null), this.A});
   }
}
