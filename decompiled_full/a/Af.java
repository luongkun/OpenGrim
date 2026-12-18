package a;

import java.util.Map;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;

public class Af extends As {
   private final Supplier<Map<String, Integer>> P;
   private final ObjIntConsumer<String> x;

   public Af(N9 var1, Supplier<Map<String, Integer>> var2, ObjIntConsumer<String> var3) {
      super(var1);
      this.P = var2;
      this.x = var3;
   }

   public Map<String, Integer> n() {
      return this.P.get();
   }

   public void r(String var1, int var2) {
      this.x.accept(var1, var2);
   }

   public void T(String var1) {
      this.x.accept(var1, 0);
   }
}
