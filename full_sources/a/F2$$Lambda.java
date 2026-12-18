package a;

import java.util.function.Predicate;

// $VF: synthetic class
final class F2$$Lambda implements Predicate {
   private final F2 arg$1;
   private final short arg$2;
   private final long arg$3;

   private F2$$Lambda(F2 var1, short var2, long var3) {
      this.arg$1 = var1;
      this.arg$2 = var2;
      this.arg$3 = var3;
   }

   @Override
   public boolean test(Object var1) {
      return this.arg$1.lambda$findEntityHit$0(this.arg$2, this.arg$3, (SI)var1);
   }
}
