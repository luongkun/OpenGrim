package a;

import java.util.Comparator;

// $VF: synthetic class
final class we$$Lambda implements Comparator {
   private final long arg$1;
   private final char arg$2;

   private we$$Lambda(long var1, char var3) {
      this.arg$1 = var1;
      this.arg$2 = var3;
   }

   @Override
   public int compare(Object var1, Object var2) {
      return we.lambda$list$0(this.arg$1, this.arg$2, (pA)var1, (pA)var2);
   }
}
