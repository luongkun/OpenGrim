package a;

import java.util.function.Function;
import java.util.function.Predicate;

// $VF: synthetic class
final class zJ$$Lambda implements Function {
   private final o4 arg$1;
   private final Predicate arg$2;
   private final long arg$3;

   private zJ$$Lambda(o4 var1, Predicate var2, long var3) {
      this.arg$1 = var1;
      this.arg$2 = var2;
      this.arg$3 = var3;
   }

   @Override
   public Object apply(Object var1) {
      return zJ.lambda$scanBlocksAroundPlayer$0(this.arg$1, this.arg$2, this.arg$3, (MR)var1);
   }
}
