import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.TreeMap;

public final class LocalModuleMetadata {
   static Field field(Class<?> var0, String var1) throws Exception {
      Field var2 = var0.getDeclaredField(var1);
      var2.setAccessible(true);
      return var2;
   }

   static Object enumValue(Class<?> var0, String var1) throws Exception {
      if (var1 == null) {
         return null;
      }

      for (Field var5 : var0.getDeclaredFields()) {
         if (Modifier.isStatic(var5.getModifiers()) && var5.getType() == var0) {
            var5.setAccessible(true);
            Object var6 = var5.get(null);
            if (var6 instanceof Enum var7 && var7.name().equals(var1)) {
               return var6;
            }
         }
      }

      throw new IllegalArgumentException("Unknown category " + var1);
   }

   public static void apply(Object var0) throws Exception {
      Class var1 = Class.forName("a.xC");
      Field var2 = field(var1, "P");
      Field var3 = field(var1, "Q");
      Field var4 = field(var1, "B");
      Map var5 = (Map)field(var0.getClass(), "F").get(var0);

      JsonObject var6;
      try (InputStream var7 = LocalModuleMetadata.class.getResourceAsStream("/recovery/local/module-metadata.json")) {
         if (var7 == null) {
            throw new FileNotFoundException("Original module category metadata");
         }

         var6 = JsonParser.parseReader(new InputStreamReader(var7, StandardCharsets.UTF_8)).getAsJsonObject();
      }

      int var16 = 0;
      TreeMap var8 = new TreeMap();

      for (Object var10 : var5.values()) {
         JsonObject var11 = var6.getAsJsonObject(var10.getClass().getName());
         if (var11 != null) {
            if (var11.get("id").getAsInt() != var2.getInt(var10)) {
               throw new IllegalStateException("Module ID mismatch: " + var10.getClass().getName());
            }

            String var12 = var11.get("category").getAsString();
            String var13 = var11.get("subgroup").isJsonNull() ? null : var11.get("subgroup").getAsString();
            var3.set(var10, enumValue(var3.getType(), var12));
            var4.set(var10, enumValue(var4.getType(), var13));
            var16++;
            var8.merge(var12 + "/" + var13, 1, Integer::sum);
         }
      }

      System.out.println("[Recovery local] Restored categories for " + var16 + " modules: " + var8);
   }
}
