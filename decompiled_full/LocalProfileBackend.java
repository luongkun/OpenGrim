import a.Ak;
import a.CEr;
import a.MO;
import a.OJ;
import a.OK;
import a.Q9;
import a.bl;
import a.fr;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;

public final class LocalProfileBackend implements Ak {
   private static final Gson JSON = new GsonBuilder().setPrettyPrinting().create();
   private static final ScheduledExecutorService WRITER = Executors.newSingleThreadScheduledExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Recovered local preferences");
      var1.setDaemon(true);
      return var1;
   });
   private final MO manager;
   private final Path directory;
   private ScheduledFuture<?> pending;
   private String settingsJson;
   private String waypointsJson;
   private int revision;

   private LocalProfileBackend(MO var1) {
      this.manager = var1;
      this.directory = Minecraft.getInstance().gameDirectory.toPath().resolve(".recovered-client/local");
   }

   public static void install() throws Throwable {
      Class var0 = Class.forName("a._P");
      Field var1 = var0.getDeclaredField("i");
      var1.setAccessible(true);
      Object var2 = var1.get(null);
      Field var3 = var0.getDeclaredField("y");
      var3.setAccessible(true);
      MO var4 = (MO)var3.get(var2);
      Field var5 = MO.class.getDeclaredField("u");
      var5.setAccessible(true);
      if (!(var5.get(var4) instanceof LocalProfileBackend)) {
         LocalProfileBackend var6 = new LocalProfileBackend(var4);
         var5.set(var4, var6);
         var6.restore();
         LocalThemeBackend.install(var2);
         Runtime.getRuntime().addShutdownHook(new Thread(var6::flush, "Recovered preference flush"));
         System.out.println("[Recovery local] Profile settings and waypoints use local storage");
      }
   }

   private void restore() {
      try {
         fr var1 = this.manager.B();
         if (var1 == null) {
            try (InputStream var2 = LocalProfileBackend.class.getResourceAsStream("/recovery/local/default-profile.json")) {
               if (var2 == null) {
                  throw new FileNotFoundException("Local profile defaults");
               }

               var1 = (fr)JSON.fromJson(new InputStreamReader(var2, StandardCharsets.UTF_8), fr.class);
            }

            Field var9 = MO.class.getDeclaredField("s");
            var9.setAccessible(true);
            var9.set(this.manager, var1);
         }

         Path var10 = this.directory.resolve("profile-settings.json");
         if (Files.isRegularFile(var10)) {
            String var3 = Files.readString(var10);
            OK var4 = (OK)JSON.fromJson(var3, OK.class);
            if (var4 == null || var4.v() == null || var4.w() == null) {
               throw new IOException("Incomplete profile settings");
            }

            var1.u(var4);
            this.settingsJson = JSON.toJson(var4);
         }

         Path var11 = this.directory.resolve("waypoints.json");
         if (Files.isRegularFile(var11)) {
            String var12 = Files.readString(var11);
            Q9[] var5 = (Q9[])JSON.fromJson(var12, Q9[].class);
            if (var5 != null) {
               var1.q(new ArrayList<>(Arrays.asList(var5)));
               this.waypointsJson = JSON.toJson(var5);
            }
         }

         this.manager.P(var1);
      } catch (Exception var8) {
         System.err.println("[Recovery local] Could not restore preferences: " + var8);
      }
   }

   @Override
   public CompletableFuture<bl> H(OK var1) {
      Objects.requireNonNull(var1, "settings");

      try {
         String var2 = JSON.toJson(var1);
         synchronized (this) {
            this.settingsJson = var2;
            this.scheduleFlush();
         }

         fr var3 = this.manager.B();
         var3.u(var1);
         this.manager.P(var3);
         return CompletableFuture.completedFuture(new bl(OJ.b, ++this.revision));
      } catch (Exception var6) {
         System.err.println("[Recovery local] Could not apply preferences: " + var6);
         return CompletableFuture.failedFuture(var6);
      }
   }

   @Override
   public CompletableFuture<bl> i(List<Q9> var1) {
      try {
         ArrayList var2 = new ArrayList(var1);
         synchronized (this) {
            this.waypointsJson = JSON.toJson(var2);
            this.scheduleFlush();
         }

         fr var3 = this.manager.B();
         var3.q(var2);
         this.manager.P(var3);
         return CompletableFuture.completedFuture(new bl(OJ.b, ++this.revision));
      } catch (Exception var6) {
         return CompletableFuture.failedFuture(var6);
      }
   }

   private void scheduleFlush() {
      if (this.pending != null) {
         this.pending.cancel(false);
      }

      this.pending = WRITER.schedule(this::flush, 300L, TimeUnit.MILLISECONDS);
   }

   private synchronized void flush() {
      try {
         Files.createDirectories(this.directory);
         if (this.settingsJson != null) {
            writeAtomic(this.directory.resolve("profile-settings.json"), this.settingsJson);
         }

         if (this.waypointsJson != null) {
            writeAtomic(this.directory.resolve("waypoints.json"), this.waypointsJson);
         }
      } catch (IOException var2) {
         System.err.println("[Recovery local] Could not save preferences: " + var2);
      }
   }

   private static void writeAtomic(Path var0, String var1) throws IOException {
      Path var2 = var0.resolveSibling(var0.getFileName() + ".tmp");
      Files.writeString(var2, var1, StandardCharsets.UTF_8);

      try {
         Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      } catch (AtomicMoveNotSupportedException var4) {
         Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
      }
   }

   @Override
   public CompletableFuture<Void> Q() {
      return CompletableFuture.completedFuture(null);
   }

   @Override
   public void P(Consumer<CEr> var1) {
   }

   @Override
   public CompletableFuture<Boolean> A(String var1) {
      return CompletableFuture.completedFuture(false);
   }

   @Override
   public CompletableFuture<Boolean> R(String var1) {
      return CompletableFuture.completedFuture(false);
   }

   @Override
   public CompletableFuture<Boolean> O(String var1) {
      return CompletableFuture.completedFuture(false);
   }

   @Override
   public CompletableFuture<Boolean> X(String var1) {
      return CompletableFuture.completedFuture(false);
   }

   @Override
   public CompletableFuture<Boolean> F(String var1) {
      return CompletableFuture.completedFuture(false);
   }

   @Override
   public CompletableFuture<Boolean> B(String var1) {
      return CompletableFuture.completedFuture(false);
   }

   @Override
   public CompletableFuture<Boolean> Q(String var1) {
      return CompletableFuture.completedFuture(false);
   }

   @Override
   public CompletableFuture<Boolean> C(boolean var1) {
      return CompletableFuture.completedFuture(false);
   }
}
