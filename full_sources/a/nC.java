package a;

import org.jspecify.annotations.Nullable;

public record nC(@Nullable SI W, boolean k) {
   public static final nC s = new nC(null, false);

   public static nC g(SI var0) {
      return new nC(var0, false);
   }

   public static nC a(SI var0) {
      return new nC(var0, true);
   }
}
