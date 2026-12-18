package a;

import java.util.function.Predicate;

// $VF: synthetic class
final class E$$Lambda implements Predicate {
   private final long arg$1;

   private E$$Lambda(long var1) {
      this.arg$1 = var1;
   }

   @Override
   public boolean test(Object var1) {
      return E.lambda$isStuckInBlock$0(this.arg$1, (i9)var1);
   }
}
