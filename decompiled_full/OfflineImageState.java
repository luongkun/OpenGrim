import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.lang.foreign.AddressLayout;
import java.lang.foreign.MemoryLayout;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.foreign.ValueLayout.OfLong;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class OfflineImageState {
   private static final AddressLayout A = ValueLayout.ADDRESS;
   private static final OfLong J = ValueLayout.JAVA_LONG;
   private static boolean ready;
   private static final Map<String, Long> HANDLES = new LinkedHashMap<>();
   private static final Map<Long, String> NAMES = new LinkedHashMap<>();
   private static final Map<String, int[]> SIZES = new LinkedHashMap<>();
   private static final Set<String> gameRequests = ConcurrentHashMap.newKeySet();

   public static Object gameResource(String var0) throws Exception {
      if (gameRequests.add(var0)) {
         System.out.println("[Recovery game texture request] " + var0);
      }

      String var1 = var0;
      int var2 = var1.indexOf(58);
      String var3 = var2 < 0 ? "minecraft" : var1.substring(0, var2);
      if (var2 >= 0) {
         var1 = var1.substring(var2 + 1);
      }

      if (var1.endsWith(".png")) {
         var1 = var1.substring(0, var1.length() - 4);
      }

      if (!var3.equals("minecraft") && var1.startsWith("textures/")) {
         var1 = "texture/" + var1.substring(9);
      }

      if (!var3.equals("minecraft") && !var1.startsWith("texture/")) {
         var1 = "texture/" + var1;
      }

      if (handle(1, var1) == 0L) {
         return null;
      }

      Object var4 = Class.forName("a.La").getField("L").get(null);
      return var4.getClass().getMethod("n", String.class).invoke(var4, var1);
   }

   public static synchronized long handle(int var0, String var1) throws Exception {
      if (HANDLES.isEmpty()) {
         Path var2 = Path.of(System.getProperty("recovery.assets", "recovery-assets"), "images");

         for (JsonElement var4 : JsonParser.parseString(Files.readString(var2.resolve("cache.json"))).getAsJsonObject().getAsJsonArray("nodes")) {
            JsonObject var6 = var4.getAsJsonObject();
            String var7 = var6.get("name").getAsString();
            long var8 = 5928218151782187008L + HANDLES.size() + 1L;
            HANDLES.put(var7, var8);
            NAMES.put(var8, var7);
            ByteBuffer var10 = ByteBuffer.wrap(Files.readAllBytes(var2.resolve(var6.get("file").getAsString())));
            SIZES.put(var7, new int[]{var10.getInt(16), var10.getInt(20)});
         }
      }

      Long var11 = var0 == 1 ? LocalImageNames.lookup(HANDLES, var1) : null;
      if (var11 != null) {
         System.out.println("[Recovery resource handle] " + var1 + " -> " + var11);
      }

      return var11 == null ? 0L : var11;
   }

   public static boolean owns(long var0) {
      return NAMES.containsKey(var0);
   }

   public static int[] dimensions(long var0, int var2) {
      String var3 = NAMES.get(var0);
      return var3 == null ? null : (int[])SIZES.get(var3).clone();
   }

   public static void uploadHandle(long var0, int var2) throws Throwable {
      String var3 = NAMES.get(var0);
      if (var3 == null) {
         throw new IllegalArgumentException("Unknown recovered resource handle");
      }

      upload(var3, var2);
   }

   private static MemorySegment allocate(long var0) throws Throwable {
      long var2 = var0 >= 4096L ? 39 : 0;
      MemorySegment var4 = (MemorySegment)NativeBootstrap.call(
         MemorySegment.ofAddress(NativeBootstrap.MODULE.address() + 233432680L), A, new MemoryLayout[]{J}, var0 + var2
      );
      if (var4.address() == 0L) {
         throw new OutOfMemoryError("Recovered image cache");
      }

      if (var2 != 0L) {
         long var5 = var4.address() + 39L & -32L;
         MemorySegment.ofAddress(var5 - 8L).reinterpret(8L).set(A, 0L, var4);
         var4 = MemorySegment.ofAddress(var5);
      }

      return var4.reinterpret(var0).fill((byte)0);
   }

   private static void links(MemorySegment var0, JsonArray var1, MemorySegment[] var2, MemorySegment var3) {
      for (int var4 = 0; var4 < 3; var4++) {
         int var5 = var1.get(var4).getAsInt();
         var0.set(A, var4 * 8L, var5 < 0 ? var3 : var2[var5]);
      }
   }

   public static synchronized void initialize() throws Throwable {
      if (!ready) {
         Path var0 = Path.of(System.getProperty("recovery.assets", "recovery-assets"), "images");
         JsonObject var1 = JsonParser.parseString(Files.readString(var0.resolve("cache.json"))).getAsJsonObject();
         JsonArray var2 = var1.getAsJsonArray("nodes");
         MemorySegment var3 = ((MemorySegment)NativeBootstrap.call(
               MemorySegment.ofAddress(NativeBootstrap.MODULE.address() + 231677888L), A, new MemoryLayout[0]
            ))
            .reinterpret(104L);
         MemorySegment var4 = allocate(96L);
         var4.set(ValueLayout.JAVA_BYTE, 24L, (byte)1);
         var4.set(ValueLayout.JAVA_BYTE, 25L, (byte)1);
         MemorySegment[] var5 = new MemorySegment[var2.size()];

         for (int var6 = 0; var6 < var5.length; var6++) {
            var5[var6] = allocate(96L);
         }

         for (int var13 = 0; var13 < var5.length; var13++) {
            JsonObject var7 = var2.get(var13).getAsJsonObject();
            MemorySegment var8 = var5[var13];
            links(var8, var7.getAsJsonArray("links"), var5, var4);
            var8.set(ValueLayout.JAVA_BYTE, 24L, var7.get("color").getAsByte());
            byte[] var9 = var7.get("name").getAsString().getBytes(StandardCharsets.UTF_8);
            MemorySegment var10 = var9.length > 15 ? allocate(var9.length + 1) : var8.asSlice(32L, 16L);
            var10.asSlice(0L, var9.length).copyFrom(MemorySegment.ofArray(var9));
            if (var9.length > 15) {
               var8.set(A, 32L, var10);
            }

            var8.set(J, 48L, var9.length);
            var8.set(J, 56L, Math.max(15, var9.length));
            byte[] var11 = Files.readAllBytes(var0.resolve(var7.get("file").getAsString()));
            MemorySegment var12 = allocate(var11.length);
            var12.copyFrom(MemorySegment.ofArray(var11));
            var8.set(A, 64L, var12);
            var8.set(J, 72L, var12.address() + var11.length);
            var8.set(J, 80L, var12.address() + var11.length);
         }

         links(var4, var1.getAsJsonArray("head"), var5, var4);
         var3.set(A, 80L, var4);
         var3.set(J, 88L, var5.length);
         ready = true;
         System.out.println("[Recovery] Loaded " + var5.length + " local PNG textures");
      }
   }

   public static long upload(String var0, int var1) throws Throwable {
      Path var2 = Path.of(System.getProperty("recovery.assets", "recovery-assets"), "images");
      JsonArray var3 = JsonParser.parseString(Files.readString(var2.resolve("cache.json"))).getAsJsonObject().getAsJsonArray("nodes");
      Path var4 = null;

      for (JsonElement var5 : var3) {
         JsonObject var7 = var5.getAsJsonObject();
         if (var7.get("name").getAsString().equals(var0)) {
            var4 = var2.resolve(var7.get("file").getAsString());
            break;
         }
      }

      if (var4 == null) {
         throw new IllegalArgumentException("Missing original texture: " + var0);
      }

      byte[] var8 = Files.readAllBytes(var4);
      ByteBuffer var9 = ByteBuffer.wrap(var8);
      byte[] var10 = Files.readAllBytes(var4.resolveSibling(var4.getFileName().toString().replace(".png", ".rgba")));
      return OfflineFontState.uploadPixels(var0, var1, var9.getInt(16), var9.getInt(20), var10);
   }

   public static void verifyTextures() throws Throwable {
      Path var0 = Path.of(System.getProperty("recovery.assets", "recovery-assets"), "images");

      for (JsonElement var2 : JsonParser.parseString(Files.readString(var0.resolve("cache.json"))).getAsJsonObject().getAsJsonArray("nodes")) {
         JsonObject var4 = var2.getAsJsonObject();
         String var5 = var4.get("name").getAsString();
         Object var6 = Class.forName("a.Jt").getMethod("d", String.class).invoke(null, var5);
         if (var6 == null) {
            throw new IllegalStateException("Original resource lookup returned null: " + var5);
         }

         System.out
            .println(
               "[Recovery resource verification] Original particle resource path loaded "
                  + var5
                  + " "
                  + var6.getClass().getMethod("Z").invoke(var6)
                  + "x"
                  + var6.getClass().getMethod("t").invoke(var6)
            );
      }
   }
}
