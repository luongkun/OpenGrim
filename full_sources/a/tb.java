package a;

import java.util.Objects;
import org.jspecify.annotations.Nullable;

public interface tb<R> {
   @Nullable R v(y8 var1);

   void B(M var1, R var2);

   void X();

   default boolean d() {
      return false;
   }

   static <R> tb<R> V(tb<R> var0) {
      Objects.requireNonNull(var0, null);
      return new z9(var0);
   }
}
