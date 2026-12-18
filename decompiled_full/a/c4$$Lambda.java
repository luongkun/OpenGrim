package a;

import java.util.function.ToDoubleFunction;

// $VF: synthetic class
final class c4$$Lambda implements ToDoubleFunction {
   private final int arg$1;
   private final char arg$2;
   private final int arg$3;

   private c4$$Lambda(int var1, char var2, int var3) {
      this.arg$1 = var1;
      this.arg$2 = var2;
      this.arg$3 = var3;
   }

   @Override
   public double applyAsDouble(Object var1) {
      return c4.x(this.arg$1, this.arg$2, this.arg$3, (eO)var1);
   }
}
