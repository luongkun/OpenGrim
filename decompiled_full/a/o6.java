package a;

import java.lang.invoke.MethodHandles;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

class o6 implements Runnable {
   private @Nullable jI o;
   private @Nullable rq l;
   final nR this$0;
   private static final long a = odd.lN(MethodHandles.lookup().lookupClass());

   private o6(nR var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   void m(Object[] var1) {
      this.o = (jI)var1[0];
      this.l = (rq)var1[1];
   }

   @Override
   public void run() {
      long var1 = a ^ 29943854158362L;
      long var3 = var1 ^ 103530317154520L;
      this.this$0.J.Q(new Object[]{Objects.requireNonNull(this.o, null), var3, Objects.requireNonNull(this.l, null)});
   }
}
