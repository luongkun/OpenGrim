import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.lang.foreign.AddressLayout;
import java.lang.foreign.MemoryLayout;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.foreign.ValueLayout.OfInt;
import java.lang.foreign.ValueLayout.OfLong;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.nio.file.Files;
import java.nio.file.Path;

public final class OfflineStoreState {
   private static final AddressLayout A = ValueLayout.ADDRESS;
   private static final OfLong J = ValueLayout.JAVA_LONG;
   private static final OfInt I = ValueLayout.JAVA_INT;

   private static MemorySegment allocate(long var0) throws Throwable {
      long var2 = var0 >= 4096L ? 39 : 0;
      MemorySegment var4 = (MemorySegment)NativeBootstrap.call(
         MemorySegment.ofAddress(NativeBootstrap.MODULE.address() + 233432680L), A, new MemoryLayout[]{J}, var0 + var2
      );
      if (var4.address() == 0L) {
         throw new OutOfMemoryError("Original GUI program allocation");
      }

      if (var2 != 0L) {
         long var5 = var4.address() + 39L & -32L;
         MemorySegment.ofAddress(var5 - 8L).reinterpret(8L).set(A, 0L, var4);
         var4 = MemorySegment.ofAddress(var5);
      }

      return var4.reinterpret(var0).fill((byte)0);
   }

   private static long cloneProgram(long var0) throws Throwable {
      Path var2 = Path.of(System.getProperty("recovery.assets", "recovery-assets"));
      Path var3 = var2.resolve("ui-program-typed");
      JsonObject var4 = JsonParser.parseString(Files.readString(var3.resolve("program.json"))).getAsJsonObject();
      byte[] var5 = Files.readAllBytes(var3.resolve("blocks.bin"));
      JsonArray var6 = var4.getAsJsonArray("blocks");
      MemorySegment[] var7 = new MemorySegment[var6.size()];
      MemorySegment var8 = allocate(280L);
      var8.set(J, 0L, var4.get("vtable").getAsLong());
      var8.set(I, 8L, 1);
      var8.set(I, 12L, 1);

      for (int var9 = 0; var9 < var7.length; var9++) {
         JsonObject var10 = var6.get(var9).getAsJsonObject();
         int var11 = var10.get("size").getAsInt();
         long var12 = var10.get("capacity").getAsLong();
         var7[var9] = var9 == 0 ? var8.asSlice(16L, 264L) : allocate(var12);
         var7[var9].asSlice(0L, var11).copyFrom(MemorySegment.ofArray(var5).asSlice(var10.get("fileOffset").getAsLong(), var11));
      }

      for (JsonElement var14 : var4.getAsJsonArray("relocations")) {
         JsonObject var18 = var14.getAsJsonObject();
         long var20 = var7[var18.get("target").getAsInt()].address() + var18.get("addend").getAsLong();
         var7[var18.get("block").getAsInt()].set(J, var18.get("offset").getAsLong(), var20);
      }

      MemorySegment var15 = MemorySegment.ofAddress(var0).reinterpret(16L);
      var7[0].asSlice(0L, 16L).copyFrom(var15);
      MemorySegment var17 = var15.get(A, 8L).reinterpret(16L);
      var17.set(I, 8L, var17.get(I, 8L) + 1);
      var7[0].set(J, 168L, NativeBootstrap.MODULE.address() + 231488688L);
      var7[0].set(J, 176L, 0L);
      var7[0].set(J, 184L, 0L);
      MemorySegment var19 = allocate(40L);
      var19.set(A, 0L, var7[0]);
      var19.set(A, 8L, var8);
      byte[] var21 = Files.readAllBytes(var2.resolve("store-p.bin"));
      MemorySegment var13 = allocate(var21.length);
      var13.copyFrom(MemorySegment.ofArray(var21));
      var19.set(A, 16L, var13);
      var19.set(J, 24L, var13.address() + var21.length);
      var19.set(J, 32L, var13.address() + var21.length);
      System.out.println("[Recovery] Restored compiled GUI program: " + var7.length + " native allocations");
      return var19.address();
   }

   public static Object open(Object var0) throws Throwable {
      ClassLoader var1 = OfflineStoreState.class.getClassLoader();
      Class var2 = Class.forName("a.KI", true, var1);
      Class var3 = Class.forName("a.wh", true, var1);
      Class var4 = Class.forName("a.sg", true, var1);
      Class var5 = Class.forName("a.yw", true, var1);
      Object var6 = var2.getMethod("D", var0.getClass()).invoke(null, var0);
      byte[] var7 = Files.readAllBytes(Path.of(System.getProperty("recovery.assets", "recovery-assets"), "store-p.bin"));
      Object var8 = Proxy.newProxyInstance(var1, new Class[]{var3}, (var0x, var1x, var2x) -> {
         if (var1x.getName().equals("z")) {
            return cloneProgram((Long)var2x[0]);
         } else if (var1x.getName().equals("toString")) {
            return "Recovered original GUI program";
         } else if (var1x.getName().equals("hashCode")) {
            return System.identityHashCode(var0x);
         } else if (var1x.getName().equals("equals")) {
            return var0x == var2x[0] ? true : false;
         } else {
            throw new UnsupportedOperationException(var1x.getName());
         }
      });
      Object var9 = var4.getField("J").get(null);

      try {
         Object var10 = var5.getMethod("I", var3, var2, String.class, var4)
            .invoke(null, var8, var6, "5ee1f84a42796733fa77e90b9d20663ac8385ccca297d5068db303947b41b1e1", var9);
         System.out.println("[Recovery] Restored original GUI component archive: " + var7.length + " bytes");
         return var10;
      } catch (InvocationTargetException var11) {
         var11.getCause().printStackTrace();
         throw var11.getCause();
      }
   }
}
