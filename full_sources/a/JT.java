package a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import org.jspecify.annotations.Nullable;

public class JT extends Jn {
   private static final Comparator<eO> Q = Comparator.<eO>comparingInt(var0 -> var0.cF().getPriority()).reversed();
   private final @Nullable SI q;
   private final List<eO> W = new ArrayList<>();

   public JT(@Nullable SI var1) {
      this.q = var1;
   }

   public @Nullable SI r() {
      return this.q;
   }

   public void h(Priority var1, C01 var2, Predicate<C01> var3) {
      this.W.add(new eO(var1, var2, var3, QO.a()));
   }

   public List<eO> w() {
      this.W.sort(Q);
      return Collections.unmodifiableList(this.W);
   }
}
