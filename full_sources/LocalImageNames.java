import java.util.Map;

public final class LocalImageNames {
   private LocalImageNames() {
   }

   public static Long lookup(Map<String, Long> var0, String var1) {
      Long var2 = (Long)var0.get(var1);
      return var2 == null && var1 != null && !var1.startsWith("texture/") ? (Long)var0.get("texture/" + var1) : var2;
   }
}
