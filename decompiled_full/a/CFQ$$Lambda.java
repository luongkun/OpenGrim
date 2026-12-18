package a;

import java.util.function.Predicate;

// $VF: synthetic class
final class CFQ$$Lambda implements Predicate {
   private final Predicate arg$1;

   private CFQ$$Lambda(Predicate var1) {
      this.arg$1 = var1;
   }

   @Override
   public boolean test(Object var1) {
      return CFQ.lambda$openOutgoing$0(this.arg$1, (Yk)var1);
   }
}
