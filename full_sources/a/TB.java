package a;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class TB extends TS {
   private final CFt y;

   TB(List<CJI> var1, Map<String, CJI> var2, Map<String, N1> var3, Set<Ie> var4, CFt var5) {
      super(var1, var2, var3, var4);
      this.y = Objects.requireNonNull(var5, null);
   }

   public CFt U() {
      return this.y;
   }
}
