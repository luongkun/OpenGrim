package a;

import java.util.Objects;
import org.jspecify.annotations.Nullable;

class Q1 implements Runnable {
   private @Nullable Tf Q;
   private float m;
   private float R;
   private Gz C;
   final nR this$0;

   private Q1(nR var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.C = Gz.G;
   }

   void K(Object[] var1) {
      this.Q = (Tf)var1[0];
      this.m = (Float)var1[1];
      this.R = (Float)var1[2];
      this.C = (Gz)var1[3];
   }

   @Override
   public void run() {
      Tf var1 = Objects.requireNonNull(this.Q, null);
      this.Q = null;
      _F var2 = Objects.requireNonNull(this.this$0.LZ, null);
      lf var3 = var2.S();
      var3.T();
      var3.z(this.C);
      var1.F(var2, this.m, this.R);
      var2.y();
      var3.e();
   }
}
