import a.C0E;
import a.C0N;
import a.CJG;
import a.CJQ;
import a.Dy;
import a.L6;
import a.Q7;
import a.ie;
import a.pQ;
import a.pd;
import a.th;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;

public final class LocalThemeBackend implements th<pQ> {
   private final Q7 manager;
   private final Path directory;
   private final Map<String, pQ> themes = new LinkedHashMap<>();
   private Consumer<Dy<pQ>> listener;

   private LocalThemeBackend(Q7 var1) {
      this.manager = var1;
      this.directory = Minecraft.getInstance().gameDirectory.toPath().resolve(".recovered-client/local/themes");
   }

   public static void install(Object var0) throws Exception {
      Field var1 = var0.getClass().getDeclaredField("E");
      var1.setAccessible(true);
      Q7 var2 = (Q7)var1.get(var0);
      Field var3 = Q7.class.getDeclaredField("Z");
      var3.setAccessible(true);
      if (!(var3.get(var2) instanceof LocalThemeBackend)) {
         LocalThemeBackend var4 = new LocalThemeBackend(var2);
         var3.set(var2, var4);
         var4.B(var1x -> var2.T().L(var1x));
         var4.restore();
         System.out.println("[Recovery local] Theme presets and custom themes use local storage");
      }
   }

   private static String key(int[] var0) {
      return Arrays.toString(var0);
   }

   private static int[] chars(String var0) {
      return var0.codePoints().toArray();
   }

   private static CJQ convert(JsonElement var0) {
      if (var0.isJsonObject()) {
         C0E var5 = new C0E();

         for (Entry var7 : var0.getAsJsonObject().entrySet()) {
            if (!((JsonElement)var7.getValue()).isJsonNull()) {
               var5.w((String)var7.getKey(), convert((JsonElement)var7.getValue()));
            }
         }

         return var5;
      } else if (var0.isJsonArray()) {
         CJG var4 = new CJG();

         for (JsonElement var3 : var0.getAsJsonArray()) {
            if (!var3.isJsonNull()) {
               var4.e(convert(var3));
            }
         }

         return var4;
      } else {
         JsonPrimitive var1 = var0.getAsJsonPrimitive();
         if (var1.isBoolean()) {
            return new C0N(var1.getAsBoolean());
         } else {
            return var1.isNumber() ? new C0N(var1.getAsNumber()) : new C0N(var1.getAsString());
         }
      }
   }

   private void restore() {
      try {
         if (Files.isDirectory(this.directory)) {
            try (Stream var1 = Files.list(this.directory)) {
               for (Path var3 : var1.filter(var0 -> var0.getFileName().toString().endsWith(".json") && !var0.getFileName().toString().equals("active.json"))
                  .toList()) {
                  pQ var4 = new pQ();
                  var4.f((C0E)convert(JsonParser.parseString(Files.readString(var3))));
                  this.themes.put(key(var4.K()), var4);
               }
            }
         }

         this.emit(ie.K, new ArrayList<>(this.themes.values()), null);
         Path var8 = this.directory.resolve("active.json");
         if (Files.isRegularFile(var8)) {
            int[] var9 = (int[])new Gson().fromJson(Files.readString(var8), int[].class);
            pd var10 = this.find(var9);
            if (var10 != null) {
               this.manager.T(var10);
            }
         }
      } catch (Exception var7) {
         System.err.println("[Recovery local] Could not restore themes: " + var7);
      }
   }

   private pd find(int[] var1) {
      pd var2 = this.themes.get(key(var1));
      if (var2 != null) {
         return var2;
      }

      for (Field var6 : pd.class.getDeclaredFields()) {
         if (Modifier.isStatic(var6.getModifiers()) && var6.getType() == pd.class) {
            try {
               var6.setAccessible(true);
               pd var7 = (pd)var6.get(null);
               if (var7 != null && Arrays.equals(var7.K(), var1)) {
                  return var7;
               }
            } catch (ReflectiveOperationException var8) {
            }
         }
      }

      return null;
   }

   private void emit(ie var1, List<pQ> var2, int[] var3) {
      if (this.listener != null) {
         this.listener.accept(new Dy<>(var1, var2, var3));
      }
   }

   @Override
   public void B(Consumer<Dy<pQ>> var1) {
      this.listener = var1;
   }

   @Override
   public CompletableFuture<Void> I() {
      this.emit(ie.K, new ArrayList<>(this.themes.values()), null);
      return CompletableFuture.completedFuture(null);
   }

   @Override
   public CompletableFuture<L6<pQ>> p(C0E var1) {
      try {
         pQ var2 = new pQ();
         var2.f(var1);
         if (var2.K() == null || var2.K().length == 0) {
            var2.p(chars(UUID.randomUUID().toString()));
         }

         String var3 = key(var2.K());
         this.themes.put(var3, var2);
         Files.createDirectories(this.directory);
         Path var4 = this.directory.resolve(Integer.toUnsignedString(Arrays.hashCode(var2.K())) + ".json");
         String var5 = var2.Z().toString();
         JsonParser.parseString(var5);
         Files.writeString(var4, var5);
         this.emit(ie.A, List.of(var2), var2.K());
         return CompletableFuture.completedFuture(new L6<>(true, var2, 1, 0));
      } catch (Exception var6) {
         return CompletableFuture.failedFuture(var6);
      }
   }

   @Override
   public CompletableFuture<Boolean> t(int[] var1) {
      try {
         boolean var2 = this.themes.remove(key(var1)) != null;
         if (var2) {
            Files.deleteIfExists(this.directory.resolve(Integer.toUnsignedString(Arrays.hashCode(var1)) + ".json"));
            this.emit(ie.v, List.of(), var1);
         }

         return CompletableFuture.completedFuture(var2);
      } catch (Exception var3) {
         return CompletableFuture.failedFuture(var3);
      }
   }

   @Override
   public CompletableFuture<L6<pQ>> T(int[] var1) {
      pQ var2 = this.themes.get(key(var1));
      return CompletableFuture.completedFuture(new L6<>(var2 != null, var2, 1, 0));
   }

   @Override
   public CompletableFuture<Boolean> C(int[] var1) {
      try {
         Files.createDirectories(this.directory);
         Files.writeString(this.directory.resolve("active.json"), new Gson().toJson(var1));
         System.out.println("[Recovery local] Applied local theme " + key(var1));
         return CompletableFuture.completedFuture(true);
      } catch (Exception var3) {
         return CompletableFuture.failedFuture(var3);
      }
   }
}
