import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.lang.foreign.AddressLayout;
import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.MemoryLayout;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.foreign.ValueLayout.OfInt;
import java.lang.foreign.ValueLayout.OfLong;
import java.lang.invoke.MethodHandle;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import org.lwjgl.opengl.GL11C;
import org.lwjgl.opengl.GL15C;

public final class OfflineFontState {
   private static final Map<String, JsonObject> FONTS = new LinkedHashMap<>();
   private static boolean ready;
   private static MethodHandle allocator;
   private static final AddressLayout A = ValueLayout.ADDRESS;
   private static final OfLong J = ValueLayout.JAVA_LONG;
   private static final OfInt I = ValueLayout.JAVA_INT;

   public static long uploadAtlas(MemorySegment var0) throws Throwable {
      var0 = var0.reinterpret(16L);
      String var1 = var0.get(A, 0L).reinterpret(4096L).getString(0L);
      int var2 = var0.get(I, 8L);
      JsonObject var3 = FONTS.get(var1);
      if (var3 == null) {
         return OfflineImageState.upload(var1, var2);
      } else {
         Path var4 = Path.of(System.getProperty("recovery.assets", "recovery-assets"), "font-atlases", var1 + ".rgba");
         if (!Files.exists(var4)) {
            System.err.println("[Recovery] Font atlas pixels still missing: " + var1);
            return 0L;
         } else {
            int var5 = var3.get("width").getAsInt();
            int var6 = var3.get("height").getAsInt();
            byte[] var7 = Files.readAllBytes(var4);
            return uploadPixels(var1, var2, var5, var6, var7);
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long uploadPixels(String var0, int var1, int var2, int var3, byte[] var4) throws Throwable {
      if (var4.length != var2 * var3 * 4) {
         throw new IllegalStateException("Invalid recovered atlas dimensions");
      }

      int var5 = GL11C.glGetInteger(32873);
      int[] var6 = new int[]{3317, 3314, 3315, 3316};
      int[] var7 = new int[var6.length];

      for (int var8 = 0; var8 < var6.length; var8++) {
         var7[var8] = GL11C.glGetInteger(var6[var8]);
      }

      int var43 = GL11C.glGetInteger(35055);
      System.out.println("[Recovery font upload state] " + var0 + " unpack=" + Arrays.toString(var7) + " buffer=" + var43);

      try {
         Throwable var9 = null;
         Object var10 = null;

         try {
            Arena var11 = Arena.ofConfined();

            try {
               MemorySegment var12 = var11.allocate(var4.length, 4L);
               var12.copyFrom(MemorySegment.ofArray(var4));
               GL11C.glBindTexture(3553, var1);
               int var13 = GL11C.glGetTexLevelParameteri(3553, 0, 4096);
               int var14 = GL11C.glGetTexLevelParameteri(3553, 0, 4097);
               if (var13 != var2 || var14 != var3) {
                  throw new IllegalStateException("Unexpected target atlas: " + var13 + "x" + var14);
               }

               GL15C.glBindBuffer(35052, 0);

               for (int var15 = 0; var15 < var6.length; var15++) {
                  GL11C.glPixelStorei(var6[var15], var15 == 0 ? 1 : 0);
               }

               GL11C.nglTexSubImage2D(3553, 0, 0, 0, var2, var3, 6408, 5121, var12.address());
               if (Boolean.getBoolean("recovery.verifyFonts")) {
                  int[] var44 = new int[]{3333, 3330, 3331, 3332};
                  int[] var16 = new int[var44.length];

                  for (int var17 = 0; var17 < var44.length; var17++) {
                     var16[var17] = GL11C.glGetInteger(var44[var17]);
                  }

                  int var45 = GL11C.glGetInteger(35053);

                  try {
                     GL15C.glBindBuffer(35051, 0);

                     for (int var18 = 0; var18 < var44.length; var18++) {
                        GL11C.glPixelStorei(var44[var18], var18 == 0 ? 1 : 0);
                     }

                     MemorySegment var46 = var11.allocate(var4.length, 4L);
                     GL11C.nglGetTexImage(3553, 0, 6408, 5121, var46.address());
                     if (!Arrays.equals(var4, var46.toArray(ValueLayout.JAVA_BYTE))) {
                        throw new IllegalStateException("GPU font atlas pixels do not match: " + var0);
                     }

                     System.out.println("[Recovery font verification] Exact GPU pixel match: " + var0 + " bytes=" + var4.length);
                  } finally {
                     for (int var20 = 0; var20 < var44.length; var20++) {
                        GL11C.glPixelStorei(var44[var20], var16[var20]);
                     }

                     GL15C.glBindBuffer(35051, var45);
                  }
               }

               System.out.println("[Recovery] Uploaded recovered texture: " + var0 + " texture=" + var1 + " " + var2 + "x" + var3);
            } finally {
               if (var11 != null) {
                  var11.close();
               }
            }
         } catch (Throwable var41) {
            if (var9 == null) {
               var9 = var41;
            } else if (var9 != var41) {
               var9.addSuppressed(var41);
            }

            throw var9;
         }
      } finally {
         for (int var22 = 0; var22 < var6.length; var22++) {
            GL11C.glPixelStorei(var6[var22], var7[var22]);
         }

         GL15C.glBindBuffer(35052, var43);
         GL11C.glBindTexture(3553, var5);
      }

      return 0L;
   }

   private static MemorySegment allocate(long var0) throws Throwable {
      MemorySegment var2 = (MemorySegment)allocator.invokeExact((long)var0);
      if (var2.address() == 0L) {
         throw new OutOfMemoryError("Native font registry");
      } else {
         return var2.reinterpret(var0).fill((byte)0);
      }
   }

   private static int[] indices(JsonArray var0) {
      int[] var1 = new int[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = var0.get(var2).getAsInt();
      }

      return var1;
   }

   private static void links(MemorySegment var0, JsonArray var1, MemorySegment[] var2, MemorySegment var3) {
      int[] var4 = indices(var1);

      for (int var5 = 0; var5 < 3; var5++) {
         var0.set(A, var5 * 8L, var4[var5] < 0 ? var3 : var2[var4[var5]]);
      }
   }

   private static void sentinel(MemorySegment var0) {
      for (int var1 = 0; var1 < 3; var1++) {
         var0.set(A, var1 * 8L, var0);
      }

      var0.set(ValueLayout.JAVA_BYTE, 24L, (byte)1);
      var0.set(ValueLayout.JAVA_BYTE, 25L, (byte)1);
   }

   public static synchronized void initialize() throws Throwable {
      if (!ready) {
         Path var0 = Path.of(System.getProperty("recovery.assets", "recovery-assets"), "fonts.json");
         JsonObject var1 = JsonParser.parseString(Files.readString(var0)).getAsJsonObject();
         allocator = NativeBootstrap.LINKER.downcallHandle(MemorySegment.ofAddress(NativeBootstrap.MODULE.address() + 233432680L), FunctionDescriptor.of(A, J));
         MemorySegment var2 = (MemorySegment)NativeBootstrap.call(
            MemorySegment.ofAddress(NativeBootstrap.MODULE.address() + 231080544L), A, new MemoryLayout[0]
         );
         var2 = var2.reinterpret(104L);
         NativeBootstrap.call(MemorySegment.ofAddress(NativeBootstrap.MODULE.address() + 231078432L), null, new MemoryLayout[]{A}, var2);
         MemorySegment var3 = var2.get(A, 80L).reinterpret(96L);
         if (var2.get(J, 88L) != 0L) {
            throw new IllegalStateException("Font registry must be empty before restoring it");
         }

         JsonArray var4 = var1.getAsJsonArray("fonts");
         MemorySegment[] var5 = new MemorySegment[var4.size()];

         for (int var6 = 0; var6 < var5.length; var6++) {
            var5[var6] = allocate(96L);
         }

         for (int var19 = 0; var19 < var5.length; var19++) {
            JsonObject var7 = var4.get(var19).getAsJsonObject();
            MemorySegment var8 = var5[var19];
            links(var8, var7.getAsJsonArray("links"), var5, var3);
            var8.set(ValueLayout.JAVA_BYTE, 24L, var7.get("color").getAsByte());
            var8.set(J, 32L, var7.get("id").getAsLong());
            var8.set(J, 40L, 1L);
            JsonArray var9 = var7.getAsJsonArray("metrics");

            for (int var10 = 0; var10 < 3; var10++) {
               var8.set(I, 48L + var10 * 4L, var9.get(var10).getAsInt());
            }

            MemorySegment var20 = allocate(72L);
            sentinel(var20);
            JsonArray var11 = var7.getAsJsonArray("glyphs");
            MemorySegment[] var12 = new MemorySegment[var11.size()];

            for (int var13 = 0; var13 < var12.length; var13++) {
               var12[var13] = allocate(72L);
            }

            for (int var21 = 0; var21 < var12.length; var21++) {
               JsonObject var14 = var11.get(var21).getAsJsonObject();
               MemorySegment var15 = var12[var21];
               links(var15, var14.getAsJsonArray("links"), var12, var20);
               var15.set(ValueLayout.JAVA_BYTE, 24L, var14.get("color").getAsByte());
               var15.set(I, 28L, var14.get("codepoint").getAsInt());
               JsonArray var16 = var14.getAsJsonArray("metrics");

               for (int var17 = 0; var17 < 9; var17++) {
                  var15.set(I, 32L + var17 * 4L, var16.get(var17).getAsInt());
               }
            }

            links(var20, var7.getAsJsonArray("glyphHead"), var12, var20);
            var8.set(A, 64L, var20);
            var8.set(J, 72L, var12.length);
            MemorySegment var22 = allocate(48L);
            sentinel(var22);
            var8.set(A, 80L, var22);
            var8.set(J, 88L, 0L);
            FONTS.put(var7.get("name").getAsString(), var7);
         }

         links(var3, var1.getAsJsonArray("head"), var5, var3);
         var2.set(J, 88L, var5.length);
         var2.set(J, 96L, 7L);
         ready = true;
         System.out.println("[Recovery] Restored original metrics and glyph tables for " + var5.length + " fonts");
      }
   }

   public static long load(MemorySegment var0) throws Throwable {
      try {
         initialize();
         var0 = var0.reinterpret(32L);
         String var1 = var0.get(A, 0L).reinterpret(4096L).getString(0L);
         JsonObject var2 = FONTS.get(var1);
         if (var2 == null) {
            throw new IllegalArgumentException("Unknown original font: " + var1);
         }

         MemorySegment var3 = var0.get(A, 16L).reinterpret(12L);
         MemorySegment var4 = var0.get(A, 24L).reinterpret(8L);
         JsonArray var5 = var2.getAsJsonArray("metrics");

         for (int var6 = 0; var6 < 3; var6++) {
            var3.set(I, var6 * 4L, var5.get(var6).getAsInt());
         }

         var4.set(I, 0L, var2.get("width").getAsInt());
         var4.set(I, 4L, var2.get("height").getAsInt());
         return var2.get("id").getAsLong();
      } catch (Throwable var7) {
         System.err.println("[Recovery] Offline font load failed");
         var7.printStackTrace();
         throw var7;
      }
   }

   public static void main(String[] var0) throws Throwable {
      NativeBootstrap.initialize(var0[0]);
      MemorySegment var1 = (MemorySegment)NativeBootstrap.call(MemorySegment.ofAddress(NativeBootstrap.MODULE.address() + 231080544L), A, new MemoryLayout[0]);
      NativeBootstrap.call(MemorySegment.ofAddress(NativeBootstrap.MODULE.address() + 231078432L), null, new MemoryLayout[]{A}, var1);
      initialize();
      Class var2 = Class.forName("a.yO");
      Object var3 = var2.getConstructor().newInstance();
      float[] var4 = new float[9];
      Object var5 = var2.getMethod("E", long.class, int.class, float[].class).invoke(var3, 6L, 65, var4);
      System.out.println("Original glyph A: " + var5 + " " + Arrays.toString(var4));
   }
}
