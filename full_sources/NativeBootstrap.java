import java.lang.foreign.AddressLayout;
import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.Linker;
import java.lang.foreign.MemoryLayout;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.SymbolLookup;
import java.lang.foreign.ValueLayout;
import java.lang.foreign.ValueLayout.OfInt;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class NativeBootstrap {
   static final Arena ARENA = Arena.ofShared();
   static final Linker LINKER = Linker.nativeLinker();
   static final AddressLayout A = ValueLayout.ADDRESS;
   static final OfInt I = ValueLayout.JAVA_INT;
   static MemorySegment ENV;
   static MemorySegment JNI;
   static MemorySegment MODULE;

   static native boolean installHooks(String var0);

   static native void bindLoader(long var0);

   static native void traceNativeFailure(long var0);

   public static int rootIndex(long var0, long var2) throws Throwable {
      System.out.println("ROOT_INDEX " + Long.toUnsignedString(var0) + " " + Long.toUnsignedString(var2));
      Method var4 = Class.forName("a._P", false, NativeBootstrap.class.getClassLoader()).getDeclaredMethod("recoveredIndex", long.class, long.class);
      var4.setAccessible(true);

      try {
         return (Integer)var4.invoke(null, var0, var2);
      } catch (InvocationTargetException var6) {
         throw var6.getCause();
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static MethodHandle[] recoveredSocketHandles() {
      MethodHandle[] var10000;
      try {
         Throwable var0 = null;
         Object var1 = null;

         try {
            Arena var2 = Arena.ofConfined();

            try {
               long var3 = MODULE.address() + 231463904L;
               MemorySegment var5 = var2.allocate(1368L, 8L);
               call(MemorySegment.ofAddress(var3), null, new MemoryLayout[]{A, I}, var5, 171);
               Field var6 = Class.forName("a.iI", false, NativeBootstrap.class.getClassLoader()).getDeclaredField("Z0");
               var6.setAccessible(true);
               var6.setLong(null, var3);
               MethodHandle[] var7 = new MethodHandle[171];
               FunctionDescriptor var8 = FunctionDescriptor.of(ValueLayout.JAVA_LONG, A);

               for (int var9 = 0; var9 < 171; var9++) {
                  long var10 = var5.get(ValueLayout.JAVA_LONG, var9 * 8L);
                  if (var10 == 0L) {
                     throw new IllegalStateException("Missing native socket function " + var9);
                  }

                  var7[var9] = LINKER.downcallHandle(MemorySegment.ofAddress(var10), var8);
               }

               if (Boolean.getBoolean("recovery.offline")) {
                  OfflineImageState.initialize();
                  LocalAnimations.install(var7);
               }

               if (Boolean.getBoolean("recovery.offline")) {
                  var7[48] = MethodHandles.lookup().findStatic(OfflineFontState.class, "load", MethodType.methodType(long.class, MemorySegment.class));
               }

               if (Boolean.getBoolean("recovery.offlineShaders")) {
                  var7[52] = MethodHandles.lookup().findStatic(OfflineShaderState.class, "prepare", MethodType.methodType(long.class, MemorySegment.class));
               }

               if (Boolean.getBoolean("recovery.diagnoseWithoutAtlases")) {
                  var7[60] = MethodHandles.lookup()
                     .findStatic(NativeBootstrap.class, "diagnosticAtlas", MethodType.methodType(long.class, MemorySegment.class));
               } else if (Boolean.getBoolean("recovery.offline")) {
                  var7[60] = MethodHandles.lookup().findStatic(OfflineFontState.class, "uploadAtlas", MethodType.methodType(long.class, MemorySegment.class));
               }

               if (Boolean.getBoolean("recovery.traceCalls")) {
                  for (int var21 = 0; var21 < 171; var21++) {
                     MethodHandle var22 = MethodHandles.lookup()
                        .findStatic(NativeBootstrap.class, "traceSocket", MethodType.methodType(long.class, MethodHandle.class, int.class, MemorySegment.class));
                     var7[var21] = MethodHandles.insertArguments(var22, 0, var7[var21], var21);
                  }
               }

               System.out.println("Recovered socket table: 171 native functions");
               var10000 = var7;
            } finally {
               if (var2 != null) {
                  var2.close();
               }
            }
         } catch (Throwable var19) {
            if (var0 == null) {
               var0 = var19;
            } else if (var0 != var19) {
               var0.addSuppressed(var19);
            }

            throw var0;
         }
      } catch (Throwable var20) {
         throw new RuntimeException(var20);
      }

      return OfflineCombatState.install(var10000);
   }

   public static SymbolLookup recoveredSymbols(String var0) {
      try {
         long[] var1 = Files.lines(Path.of("work/socket-rvas.txt")).mapToLong(Long::parseLong).toArray();
         LinkedHashMap var2 = new LinkedHashMap();
         AtomicInteger var3 = new AtomicInteger();
         return var3x -> Optional.of(var2.computeIfAbsent(var3x, var2xx -> {
            int var3xx = var3.getAndIncrement();
            if (var3xx >= var1.length) {
               throw new IllegalArgumentException("No recovered symbol " + var2xx);
            }

            System.out.println("Recovered FFM symbol " + var3xx + " " + var2xx + " +0x" + Long.toHexString(var1[var3xx]));
            return MemorySegment.ofAddress(MODULE.address() + var1[var3xx]);
         }));
      } catch (Exception var4) {
         throw new RuntimeException(var4);
      }
   }

   static Object call(MemorySegment var0, MemoryLayout var1, MemoryLayout[] var2, Object... var3) throws Throwable {
      FunctionDescriptor var4 = var1 == null ? FunctionDescriptor.ofVoid(var2) : FunctionDescriptor.of(var1, var2);
      return LINKER.downcallHandle(var0, var4).invokeWithArguments(var3);
   }

   public static long diagnosticAtlas(MemorySegment var0) {
      String var1 = var0.reinterpret(16L).get(A, 0L).reinterpret(4096L).getString(0L);
      System.out.println("[Recovery diagnostic only] Font atlas required: " + var1);
      return 0L;
   }

   public static long traceSocket(MethodHandle var0, int var1, MemorySegment var2) throws Throwable {
      long[] var3 = new long[4];
      MemorySegment var4 = var2.reinterpret(32L);

      for (int var5 = 0; var5 < var3.length; var5++) {
         var3[var5] = var4.get(ValueLayout.JAVA_LONG, var5 * 8L);
      }

      System.out.println("[Native call] " + var1 + " " + Arrays.toString(var3));
      long var7 = (long)var0.invokeExact((MemorySegment)var2);
      System.out.println("[Native result] " + var1 + " = " + var7);
      return var7;
   }

   static MemorySegment pointer(MemorySegment var0, long var1) {
      return var0.reinterpret((var1 + 1L) * 8L).get(A, var1 * 8L);
   }

   static MemorySegment utf16(String var0) {
      byte[] var1 = (var0 + "\u0000").getBytes(StandardCharsets.UTF_16LE);
      MemorySegment var2 = ARENA.allocate(var1.length, 2L);
      var2.copyFrom(MemorySegment.ofArray(var1));
      return var2;
   }

   static MemorySegment findClass(String var0) throws Throwable {
      MemorySegment var1 = (MemorySegment)call(pointer(JNI, 6L), A, new MemoryLayout[]{A, A}, ENV, ARENA.allocateFrom("java/lang/ClassLoader"));
      MemorySegment var2 = (MemorySegment)call(
         pointer(JNI, 113L),
         A,
         new MemoryLayout[]{A, A, A, A},
         ENV,
         var1,
         ARENA.allocateFrom("getSystemClassLoader"),
         ARENA.allocateFrom("()Ljava/lang/ClassLoader;")
      );
      MemorySegment var3 = (MemorySegment)call(pointer(JNI, 116L), A, new MemoryLayout[]{A, A, A, A}, ENV, var1, var2, MemorySegment.NULL);
      MemorySegment var4 = (MemorySegment)call(
         pointer(JNI, 33L),
         A,
         new MemoryLayout[]{A, A, A, A},
         ENV,
         var1,
         ARENA.allocateFrom("loadClass"),
         ARENA.allocateFrom("(Ljava/lang/String;)Ljava/lang/Class;")
      );
      MemorySegment var5 = (MemorySegment)call(pointer(JNI, 167L), A, new MemoryLayout[]{A, A}, ENV, ARENA.allocateFrom(var0.replace('/', '.')));
      MemorySegment var6 = ARENA.allocate(A);
      var6.set(A, 0L, var5);
      MemorySegment var7 = (MemorySegment)call(pointer(JNI, 36L), A, new MemoryLayout[]{A, A, A, A}, ENV, var3, var4, var6);
      if (var7.address() == 0L) {
         checkException();
         throw new ClassNotFoundException(var0);
      } else {
         return var7;
      }
   }

   static void checkException() throws Throwable {
      byte var0 = (Byte)call(pointer(JNI, 228L), ValueLayout.JAVA_BYTE, new MemoryLayout[]{A}, ENV);
      if (var0 != 0) {
         call(pointer(JNI, 16L), null, new MemoryLayout[]{A}, ENV);
         throw new IllegalStateException("JNI exception");
      }
   }

   static void initialize(String var0) throws Throwable {
      SymbolLookup var1 = SymbolLookup.libraryLookup("kernel32", ARENA);
      Path var2 = Path.of(var0).toAbsolutePath();
      SymbolLookup.libraryLookup(var2, ARENA);
      MODULE = (MemorySegment)call(var1.find("GetModuleHandleW").orElseThrow(), A, new MemoryLayout[]{A}, utf16(var2.toString()));
      System.out.println("Native image loaded at 0x" + Long.toHexString(MODULE.address()));
      System.load(Path.of(System.getProperty("recovery.bridge", "work/jni-bridge.dll")).toAbsolutePath().toString());
      bindLoader(MODULE.address() + 6784L);
      if (Boolean.getBoolean("recovery.traceNative")) {
         traceNativeFailure(MODULE.address());
      }

      System.out.println("native.Loader.initClass registered");
   }

   public static void main(String[] var0) throws Throwable {
      initialize(var0[0]);
      Method var1 = Class.forName("native.Loader").getMethod("initClass", Class.class);

      for (int var2 = 1; var2 < var0.length; var2++) {
         String var3 = var0[var2];
         boolean var4 = var3.startsWith("!");
         if (var4) {
            var3 = var3.substring(1);
         }

         Class var5 = Class.forName(var3, false, NativeBootstrap.class.getClassLoader());
         System.out.println("Registering " + var3);
         var1.invoke(null, var5);
         System.out.println("Registered " + var3 + " methods=" + var5.getDeclaredMethods().length);
         if (var4) {
            Class.forName(var3, true, NativeBootstrap.class.getClassLoader());
            System.out.println("Initialized " + var3);
         }

         if (var4 && var3.equals("a._P")) {
            Field var6 = var5.getDeclaredField("i");
            var6.setAccessible(true);
            Object var7 = var6.get(null);
            int var8 = 0;
            int var9 = 0;
            Field[] var13;
            int var12 = (var13 = var5.getDeclaredFields()).length;

            for (int var11 = 0; var11 < var12; var11++) {
               Field var10 = var13[var11];
               if (!Modifier.isStatic(var10.getModifiers())) {
                  var10.setAccessible(true);
                  var9++;
                  if (var10.get(var7) != null) {
                     var8++;
                  }
               }
            }

            System.out.println("Client managers initialized " + var8 + "/" + var9);
            String var20 = System.getProperty("recovery.start");
            if (var20 != null) {
               Field var21 = var5.getDeclaredField("eb");
               var21.setAccessible(true);
               Object[] var22 = (Object[])var21.get(null);
               ArrayList var23 = new ArrayList();
               Object[] var17 = var22;
               int var16 = var22.length;

               for (int var15 = 0; var15 < var16; var15++) {
                  var23.add(var17[var15] instanceof String var18 ? Base64.getEncoder().encodeToString(var18.getBytes(StandardCharsets.UTF_16LE)) : "");
               }

               long var10000;
               label63: {
                  Files.write(Path.of("work/root-cipher-cache.txt"), var23);
                  Field var24 = var5.getDeclaredField("ab");
                  var24.setAccessible(true);
                  long var25 = var24.getLong(null);
                  String var19 = var20;
                  switch (var20.hashCode()) {
                     case 3735208:
                        if (var19.equals("zero")) {
                           var10000 = 0L;
                           break label63;
                        }
                        break;
                     case 94742904:
                        if (var19.equals("class")) {
                           var10000 = var25;
                           break label63;
                        }
                        break;
                     case 508663171:
                        if (var19.equals("candidate")) {
                           var10000 = var25 ^ 50644436471341L;
                           break label63;
                        }
                  }

                  var10000 = Long.parseLong(var20);
               }

               long var26 = var10000;
               Method var27 = var5.getDeclaredMethod("T", Object[].class);
               var27.setAccessible(true);
               System.out.println("Invoking client startup with " + var20 + " seed");
               var27.invoke(null, (Object)new Object[]{var26});
               System.out.println("Client startup returned");
            }
         }
      }

      System.out.println("Native bootstrap check finished");
   }
}
