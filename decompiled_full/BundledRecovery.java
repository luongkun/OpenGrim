import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Map.Entry;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public final class BundledRecovery implements PreLaunchEntrypoint {
   private static String hash(byte[] var0) throws Exception {
      return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0));
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static byte[] resource(String var0) throws IOException {
      Throwable var1 = null;
      Object var2 = null;

      try {
         InputStream var3 = BundledRecovery.class.getResourceAsStream("/recovery-bundle/" + var0);

         byte[] var10000;
         try {
            if (var3 == null) {
               throw new FileNotFoundException("Bundled client resource: " + var0);
            }

            var10000 = var3.readAllBytes();
         } finally {
            if (var3 != null) {
               var3.close();
            }
         }

         return var10000;
      } catch (Throwable var9) {
         if (var1 == null) {
            var1 = var9;
         } else if (var1 != var9) {
            var1.addSuppressed(var9);
         }

         throw var1;
      }
   }

   public void onPreLaunch() {
      try {
         if (System.getProperty("os.name").startsWith("Windows") && System.getProperty("os.arch").equals("amd64")) {
            byte[] var1 = resource("manifest.json");
            JsonObject var2 = JsonParser.parseString(new String(var1, StandardCharsets.UTF_8)).getAsJsonObject();
            Path var3 = FabricLoader.getInstance().getGameDir().toAbsolutePath().resolve(".recovered-client").resolve(hash(var1).substring(0, 16)).normalize();
            Files.createDirectories(var3);

            for (Entry var4 : var2.entrySet()) {
               Path var6 = var3.resolve((String)var4.getKey()).normalize();
               if (!var6.startsWith(var3)) {
                  throw new IOException("Invalid runtime resource path");
               }

               String var7 = ((JsonElement)var4.getValue()).getAsString();
               if (!Files.isRegularFile(var6) || !hash(Files.readAllBytes(var6)).equals(var7)) {
                  byte[] var8 = resource((String)var4.getKey());
                  if (!hash(var8).equals(var7)) {
                     throw new IOException("Corrupted runtime resource: " + (String)var4.getKey());
                  }

                  Files.createDirectories(var6.getParent());
                  Path var9 = var6.resolveSibling(var6.getFileName() + "." + ProcessHandle.current().pid() + ".tmp");
                  Files.write(var9, var8);
                  Files.move(var9, var6, StandardCopyOption.REPLACE_EXISTING);
               }
            }

            System.setProperty("recovery.assets", var3.resolve("assets").toString());
            System.setProperty("recovery.native", var3.resolve("native/native-core.dll").toString());
            System.setProperty("recovery.bridge", var3.resolve("native/jni-bridge.dll").toString());
            System.setProperty("recovery.hooksLibrary", var3.resolve("native/native-agent.dll").toString());
            System.setProperty("recovery.hooksDirectory", var3.resolve("hooks").toString());
            String[] var14;
            int var13 = (var14 = new String[]{"offline", "offlineStages", "offlineShaders", "embeddedHooks"}).length;

            for (int var12 = 0; var12 < var13; var12++) {
               String var11 = var14[var12];
               System.setProperty("recovery." + var11, "true");
            }

            new RecoveryEntry().onPreLaunch();
            System.out.println("[Recovery bundle] Native runtime, hooks and assets installed from this mod");
         } else {
            throw new IllegalStateException("This recovered native runtime requires Windows x64");
         }
      } catch (Throwable var10) {
         throw new RuntimeException("Cannot initialize bundled recovered client", var10);
      }
   }
}
