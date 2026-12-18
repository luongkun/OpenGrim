import a.Dy;
import a.HB;
import a.HS;
import a.L6;
import a.T8;
import a._P;
import a.bj;
import a.fr;
import a.gu;
import a.ie;
import a.oA;
import a.w3;
import a.wf;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;

public final class LocalConfigBackend implements T8 {
   private static final Gson JSON = new GsonBuilder().setPrettyPrinting().create();
   private final oA manager;
   private final Path directory;
   private final Map<String, HB> configs = new LinkedHashMap<>();
   private final Set<String> favourites = new LinkedHashSet<>();
   private final Set<String> liked = new LinkedHashSet<>();
   private final Set<String> disliked = new LinkedHashSet<>();
   private final Set<String> imported = new LinkedHashSet<>();
   private String active = "";
   private Consumer<Dy<HS>> listener;

   private LocalConfigBackend(oA var1) {
      this.manager = var1;
      this.directory = Minecraft.getInstance().gameDirectory.toPath().resolve("tru3club/configs");
   }

   public static void install() throws Exception {
      Field var0 = _P.class.getDeclaredField("i");
      var0.setAccessible(true);
      Field var1 = _P.class.getDeclaredField("T");
      var1.setAccessible(true);
      oA var2 = (oA)var1.get(var0.get(null));
      Field var3 = oA.class.getDeclaredField("B");
      var3.setAccessible(true);
      if (!(var3.get(var2) instanceof LocalConfigBackend)) {
         LocalConfigBackend var4 = new LocalConfigBackend(var2);
         Method var5 = oA.class.getDeclaredMethod("lambda$new$1", Dy.class);
         var5.setAccessible(true);
         var4.C(var2x -> {
            try {
               var5.invoke(var2, var2x);
            } catch (ReflectiveOperationException var4x) {
               throw new IllegalStateException("Local config metadata", var4x);
            }
         });
         var4.restore();
         var3.set(var2, var4);
         var4.refresh();
         System.out.println("[Recovery local] Configs connected to " + var4.directory.toAbsolutePath());
      }
   }

   private static int[] chars(String var0) {
      return (var0 == null ? "" : var0).codePoints().toArray();
   }

   private static String text(int[] var0) {
      return var0 == null ? "" : new String(var0, 0, var0.length);
   }

   private Path file(String var1) {
      UUID.fromString(var1);
      return this.directory.resolve(var1 + ".json");
   }

   private static <T> CompletableFuture<T> done(T var0) {
      return CompletableFuture.completedFuture((T)var0);
   }

   private static <T> CompletableFuture<T> failed(Exception var0) {
      System.err.println("[Recovery local configs] " + var0);
      return CompletableFuture.failedFuture(var0);
   }

   private void write(Path var1, JsonObject var2) throws Exception {
      Files.createDirectories(this.directory);
      Path var3 = Files.createTempFile(this.directory, ".config-", ".tmp");

      try {
         Files.writeString(var3, JSON.toJson(var2));

         try {
            Files.move(var3, var1, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var8) {
            Files.move(var3, var1, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(var3);
      }
   }

   private static String server(HB var0) {
      try {
         Field var1 = HS.class.getDeclaredField("a");
         var1.setAccessible(true);
         return (String)var1.get(var0);
      } catch (Exception var2) {
         throw new IllegalStateException(var2);
      }
   }

   private JsonObject encode(HB var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("format", 1);
      var2.addProperty("id", text(var1.Y()));
      var2.addProperty("name", text(var1.e()));
      var2.addProperty("description", text(var1.R()));
      var2.addProperty("visibility", var1.a().name());
      var2.addProperty("server", server(var1));
      var2.addProperty("created", var1.z().toString());
      var2.addProperty("updated", var1.L().toString());
      var2.addProperty("downloads", var1.I());
      var2.add("settings", JsonParser.parseString(var1.h()));
      return var2;
   }

   private HB decode(JsonObject var1) {
      LocalConfig var2 = new LocalConfig();
      String var3 = var1.get("id").getAsString();
      UUID.fromString(var3);
      var2.A(chars(var3))
         .f(chars(var1.get("name").getAsString()))
         .l(chars(var1.has("description") ? var1.get("description").getAsString() : ""))
         .h(gu.valueOf(var1.get("visibility").getAsString()))
         .K(this.manager.z().B().K())
         .P(var1.has("server") ? var1.get("server").getAsString() : "localhost")
         .B(Instant.parse(var1.get("created").getAsString()))
         .M(Instant.parse(var1.get("updated").getAsString()))
         .a(var1.has("downloads") ? var1.get("downloads").getAsInt() : 0);
      var2.H(var1.get("settings").toString());
      return var2;
   }

   private void restore() throws Exception {
      Files.createDirectories(this.directory);
      this.configs.clear();

      try (Stream var1 = Files.list(this.directory)) {
         for (Path var3 : var1.filter(var0 -> var0.getFileName().toString().endsWith(".json") && !var0.getFileName().toString().equals("index.json"))
            .sorted()
            .toList()) {
            try {
               HB var4 = this.decode(JsonParser.parseString(Files.readString(var3)).getAsJsonObject());
               if (!var3.getFileName().toString().equals(text(var4.Y()) + ".json")) {
                  throw new IllegalArgumentException("Config filename must match id");
               }

               this.configs.put(text(var4.Y()), var4);
            } catch (Exception var6) {
               System.err.println("[Recovery local configs] Cannot read " + var3 + ": " + var6);
            }
         }
      }

      Path var8 = this.directory.resolve("index.json");
      if (Files.exists(var8)) {
         JsonObject var9 = JsonParser.parseString(Files.readString(var8)).getAsJsonObject();
         this.readSet(var9, "favourites", this.favourites);
         this.readSet(var9, "liked", this.liked);
         this.readSet(var9, "disliked", this.disliked);
         this.readSet(var9, "imported", this.imported);
         this.active = var9.has("active") ? var9.get("active").getAsString() : "";
      }

      if (!this.configs.containsKey(this.active)) {
         this.active = "";
      }
   }

   private void readSet(JsonObject var1, String var2, Set<String> var3) {
      var3.clear();
      if (var1.has(var2)) {
         for (JsonElement var5 : var1.getAsJsonArray(var2)) {
            if (this.configs.containsKey(var5.getAsString())) {
               var3.add(var5.getAsString());
            }
         }
      }
   }

   private void saveIndex() throws Exception {
      JsonObject var1 = new JsonObject();
      var1.addProperty("format", 1);
      var1.addProperty("active", this.active);
      var1.add("favourites", JSON.toJsonTree(this.favourites));
      var1.add("liked", JSON.toJsonTree(this.liked));
      var1.add("disliked", JSON.toJsonTree(this.disliked));
      var1.add("imported", JSON.toJsonTree(this.imported));
      this.write(this.directory.resolve("index.json"), var1);
   }

   private void profileField(String var1, Object var2) {
      try {
         Field var3 = fr.class.getDeclaredField(var1);
         var3.setAccessible(true);
         var3.set(this.manager.z().B(), var2);
      } catch (Exception var4) {
         throw new IllegalStateException(var4);
      }
   }

   private List<int[]> ids(Collection<String> var1) {
      return var1.stream().map(LocalConfigBackend::chars).toList();
   }

   private void syncProfile() {
      this.profileField("k", new ArrayList<>(this.ids(this.configs.keySet())));
      this.profileField("R", new ArrayList<>(this.ids(this.favourites)));
      this.profileField("D", new ArrayList<>(this.ids(this.imported)));
      this.profileField("u", new ArrayList<>(this.ids(this.liked)));
      this.profileField("K", new ArrayList<>(this.ids(this.disliked)));
      this.profileField("M", this.active.isEmpty() ? null : chars(this.active));

      for (Entry var2 : this.configs.entrySet()) {
         ((HB)var2.getValue()).P(this.liked.contains(var2.getKey()) ? 1 : 0).h(this.disliked.contains(var2.getKey()) ? 1 : 0);
      }
   }

   private void emit(ie var1, List<HS> var2, int[] var3) {
      if (this.listener != null) {
         this.listener.accept(new Dy<>(var1, var2, var3));
      }
   }

   private void refresh() {
      this.syncProfile();
      this.emit(ie.K, new ArrayList<>(this.configs.values()), null);
   }

   @Override
   public synchronized void C(Consumer<Dy<HS>> var1) {
      this.listener = var1;
   }

   @Override
   public synchronized CompletableFuture<Void> p() {
      try {
         this.restore();
         this.refresh();
         return done(null);
      } catch (Exception var2) {
         return failed(var2);
      }
   }

   @Override
   public synchronized CompletableFuture<bj> e(w3 var1) {
      try {
         String var2 = text(var1.Cc()).toLowerCase(Locale.ROOT);
         ArrayList var3 = new ArrayList<>(
            this.configs
               .values()
               .stream()
               .filter(var1x -> var2.isBlank() || (text(var1x.e()) + " " + text(var1x.R())).toLowerCase(Locale.ROOT).contains(var2))
               .toList()
         );
         if (var1.uH() != null) {
            var3.sort(var1.yW() ? var1.uH().S().reversed() : var1.uH().S());
         }

         int var4 = var3.size();
         int var5 = (int)Math.min(var4, (long)var1.Ms() * var1.Mf());
         return done(new bj(new ArrayList<>(var3.subList(var5, Math.min(var4, var5 + var1.Mf()))), var4));
      } catch (Exception var6) {
         return failed(var6);
      }
   }

   @Override
   public synchronized CompletableFuture<L6<HB>> B(wf var1) {
      try {
         if (var1.EQ() != null && !text(var1.EQ()).isBlank()) {
            LocalConfig var2 = new LocalConfig();
            var2.A(chars(UUID.randomUUID().toString()))
               .K(this.manager.z().B().K())
               .f(var1.EQ())
               .l(var1.Ec() == null ? new int[0] : var1.Ec())
               .h(var1.t5() == null ? gu.z : var1.t5())
               .P(var1.Kf() == null ? "localhost" : var1.Kf())
               .B(Instant.now())
               .M(Instant.now());
            var2.H(var1.Ks() == null ? "{}" : var1.Ks());
            this.write(this.file(text(var2.Y())), this.encode(var2));
            this.configs.put(text(var2.Y()), var2);
            this.saveIndex();
            this.syncProfile();
            this.emit(ie.A, List.of(var2), var2.Y());
            System.out.println("[Recovery local configs] Created " + text(var2.e()));
            return done(new L6<>(true, var2, this.configs.size(), 0));
         } else {
            throw new IllegalArgumentException("Config name is empty");
         }
      } catch (Exception var3) {
         return failed(var3);
      }
   }

   @Override
   public synchronized CompletableFuture<L6<HB>> g(int[] var1, wf var2) {
      try {
         HB var3 = this.configs.get(text(var1));
         if (var3 == null) {
            return done(new L6<>(false, null, 0, 0));
         }

         HB var4 = this.decode(this.encode(var3));
         if (var2.EQ() != null) {
            var4.f(var2.EQ());
         }

         if (var2.Ec() != null) {
            var4.l(var2.Ec());
         }

         if (var2.t5() != null) {
            var4.h(var2.t5());
         }

         if (var2.Kf() != null) {
            var4.P(var2.Kf());
         }

         if (var2.Ks() != null) {
            var4.H(var2.Ks());
         }

         if (text(var4.e()).isBlank()) {
            throw new IllegalArgumentException("Config name is empty");
         }

         var4.M(Instant.now());
         this.write(this.file(text(var1)), this.encode(var4));
         this.configs.put(text(var1), var4);
         this.syncProfile();
         this.emit(ie.A, List.of(var4), var1);
         return done(new L6<>(true, var4, this.configs.size(), 0));
      } catch (Exception var5) {
         return failed(var5);
      }
   }

   @Override
   public synchronized CompletableFuture<Boolean> p(int[] var1) {
      try {
         String var2 = text(var1);
         if (!this.configs.containsKey(var2)) {
            return done(false);
         }

         Files.deleteIfExists(this.file(var2));
         this.configs.remove(var2);
         this.favourites.remove(var2);
         this.liked.remove(var2);
         this.disliked.remove(var2);
         this.imported.remove(var2);
         if (this.active.equals(var2)) {
            this.active = "";
         }

         this.saveIndex();
         this.syncProfile();
         this.emit(ie.v, List.of(), var1);
         return done(true);
      } catch (Exception var3) {
         return failed(var3);
      }
   }

   @Override
   public synchronized CompletableFuture<HB> o(int[] var1) {
      return done(this.configs.get(text(var1)));
   }

   @Override
   public synchronized CompletableFuture<L6<HB>> A(int[] var1) {
      return this.action(var1, "import");
   }

   @Override
   public synchronized CompletableFuture<L6<HB>> N(int[] var1) {
      return this.action(var1, "like");
   }

   @Override
   public synchronized CompletableFuture<L6<HB>> w(int[] var1) {
      return this.action(var1, "dislike");
   }

   @Override
   public synchronized CompletableFuture<L6<HB>> n(int[] var1) {
      return this.action(var1, "favourite");
   }

   private CompletableFuture<L6<HB>> action(int[] var1, String var2) {
      try {
         String var3 = text(var1);
         HB var4 = this.configs.get(var3);
         if (var4 == null) {
            return done(new L6<>(false, null, 0, 0));
         }

         Set var5 = switch (var2) {
            case "like" -> this.liked;
            case "dislike" -> this.disliked;
            case "favourite" -> this.favourites;
            default -> this.imported;
         };
         if (!var5.remove(var3)) {
            var5.add(var3);
            if (var2.equals("like")) {
               this.disliked.remove(var3);
            }

            if (var2.equals("dislike")) {
               this.liked.remove(var3);
            }
         }

         this.saveIndex();
         this.syncProfile();
         this.emit(ie.A, List.of(var4), var1);
         return done(new L6<>(true, var4, this.configs.size(), 0));
      } catch (Exception var8) {
         return failed(var8);
      }
   }

   @Override
   public synchronized CompletableFuture<Boolean> v(int[] var1) {
      try {
         String var2 = text(var1);
         HB var3 = this.configs.get(var2);
         if (var3 == null) {
            return done(false);
         }

         this.active = var2;
         this.saveIndex();
         this.syncProfile();
         this.emit(ie.A, List.of(var3), var1);
         System.out.println("[Recovery local configs] Loaded " + text(var3.e()));
         return done(true);
      } catch (Exception var4) {
         return failed(var4);
      }
   }

   @Override
   public synchronized CompletableFuture<Boolean> P() {
      try {
         this.active = "";
         this.saveIndex();
         this.syncProfile();
         return done(true);
      } catch (Exception var2) {
         return failed(var2);
      }
   }

   public static void run(String var0) throws Exception {
      install();
   }

   public static void restoreCurrent() throws Exception {
      Field var0 = _P.class.getDeclaredField("i");
      var0.setAccessible(true);
      Field var1 = _P.class.getDeclaredField("T");
      var1.setAccessible(true);
      oA var2 = (oA)var1.get(var0.get(null));
      Field var3 = oA.class.getDeclaredField("B");
      var3.setAccessible(true);
      if (var3.get(var2) instanceof LocalConfigBackend var4 && !var4.active.isEmpty()) {
         HB var6 = var4.configs.get(var4.active);
         if (var6 != null) {
            var2.e(var6).exceptionally(var0x -> {
               System.err.println("[Recovery local configs] Cannot restore active config: " + var0x);
               return false;
            });
         }
      }
   }
}
