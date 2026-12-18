import a.Jt;
import a.R3;
import a.da;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.opengl.GlTexture;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.lwjgl.opengl.GL45C;

public final class LocalAnimations {
   private static final String ASSETS = "/recovery/local/animations/";
   private static final long HANDLE_BASE = 5928218430955061248L;
   private static volatile Map<String, LocalAnimations.Clip> clips = Map.of();

   private LocalAnimations() {
   }

   public static synchronized void install(MethodHandle[] var0) throws ReflectiveOperationException, IOException {
      if (clips.isEmpty()) {
         LinkedHashMap var1 = new LinkedHashMap();

         try (InputStream var2 = LocalAnimations.class.getResourceAsStream("/recovery/local/animations/animations.json")) {
            if (var2 == null) {
               throw new IOException("Missing original animation metadata");
            }

            for (JsonElement var4 : JsonParser.parseReader(new InputStreamReader(var2, StandardCharsets.UTF_8)).getAsJsonArray()) {
               JsonObject var5 = var4.getAsJsonObject();
               String var6 = var5.get("name").getAsString();
               int var7 = var5.get("width").getAsInt();
               int var8 = var5.get("height").getAsInt();
               int var9 = var5.get("fps").getAsInt();
               int var10 = var5.get("count").getAsInt();

               try (InputStream var11 = LocalAnimations.class.getResourceAsStream("/recovery/local/animations/" + var6 + ".rgba")) {
                  if (var11 == null) {
                     throw new IOException("Missing original animation " + var6);
                  }

                  byte[] var12 = var11.readAllBytes();
                  if (var12.length != var7 * var8 * var10 * 4) {
                     throw new IOException("Wrong frame count for " + var6);
                  }

                  ByteBuffer var13 = ByteBuffer.allocateDirect(var12.length).put(var12).flip();
                  var1.put(var6, new LocalAnimations.Clip(5928218430955061248L + var1.size() + 1L, var7, var8, var9, var10, var13.asReadOnlyBuffer()));
               }
            }
         }

         clips = Map.copyOf(var1);
      }

      var0[49] = MethodHandles.lookup().findStatic(LocalAnimations.class, "metadata", MethodType.methodType(long.class, MemorySegment.class));
   }

   private static long metadata(MemorySegment var0) {
      MemorySegment var1 = var0.reinterpret(24L);
      MemorySegment var2 = var1.get(ValueLayout.ADDRESS, 0L);
      MemorySegment var3 = var1.get(ValueLayout.ADDRESS, 16L);
      if (var2.address() != 0L && var3.address() != 0L) {
         LocalAnimations.Clip var4 = clips.get(var2.reinterpret(4096L).getString(0L));
         if (var4 == null) {
            return 0L;
         }

         MemorySegment var5 = var3.reinterpret(16L);
         var5.setAtIndex(ValueLayout.JAVA_INT, 0L, var4.width);
         var5.setAtIndex(ValueLayout.JAVA_INT, 1L, var4.height);
         var5.setAtIndex(ValueLayout.JAVA_INT, 2L, var4.fps);
         var5.setAtIndex(ValueLayout.JAVA_INT, 3L, var4.count);
         return var4.handle;
      } else {
         return 0L;
      }
   }

   public static boolean upload(GpuTexture var0, long var1, int var3) throws IOException {
      if (var1 > 5928218430955061248L && var1 <= 5928218430955061248L + clips.size()) {
         for (LocalAnimations.Clip var5 : clips.values()) {
            if (var5.handle == var1) {
               if (var3 >= 0 && var3 < var5.count) {
                  RenderSystem.getDevice().createCommandEncoder().writeToTexture(var0, var5.frame(var3), 0, 0, 0, 0, var5.width, var5.height);
                  return true;
               }

               throw new IOException("Original animation frame out of range: " + var3);
            }
         }

         return false;
      } else {
         return false;
      }
   }

   static void verify() {
      int var0 = 0;

      for (Entry var2 : clips.entrySet()) {
         String var3 = (String)var2.getKey();
         LocalAnimations.Clip var4 = (LocalAnimations.Clip)var2.getValue();
         long[] var5 = da.T(var3);
         if (var5 == null
            || var5.length != 5
            || var5[0] != var4.handle
            || var5[1] != var4.width
            || var5[2] != var4.height
            || var5[3] != var4.fps
            || var5[4] != var4.count) {
            throw new IllegalStateException("Wrong animation metadata for " + var3 + ": " + Arrays.toString(var5));
         }

         for (int var9 : new int[]{0, var4.count / 2, var4.count - 1}) {
            R3 var10 = Jt.v(var4.handle, var9, var4.width, var4.height);

            try {
               GlTexture var11 = (GlTexture)var10.getTexture();
               ByteBuffer var12 = ByteBuffer.allocateDirect(var4.width * var4.height * 4);
               GL45C.glGetTextureImage(var11.glId(), 0, 6408, 5121, var12);
               if (!var12.equals(var4.frame(var9))) {
                  throw new IllegalStateException("Animation upload mismatch " + var3 + " frame " + var9);
               }

               var0++;
            } catch (Throwable var14) {
               if (var10 != null) {
                  try {
                     var10.close();
                  } catch (Throwable var13) {
                     var14.addSuppressed(var13);
                  }
               }

               throw var14;
            }

            if (var10 != null) {
               var10.close();
            }
         }
      }

      if (var0 != 24) {
         throw new IllegalStateException("Expected 24 original animation samples");
      }

      System.out.println("[Grim animation] Verified 8 original animations and " + var0 + " exact GPU frame samples");
   }

   private record Clip(long handle, int width, int height, int fps, int count, ByteBuffer pixels) {
      ByteBuffer frame(int var1) {
         int var2 = this.width * this.height * 4;
         return this.pixels.slice(var1 * var2, var2);
      }
   }
}
