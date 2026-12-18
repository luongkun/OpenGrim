import a.QO;
import a.hu;
import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.MemoryLayout;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.VarHandle;
import net.minecraft.client.Minecraft;

public final class OfflineCombatState {
   private static final long QUERY_MANAGER_RVA = 231865056L;
   private static final long PREPARE_QUERY_RVA = 231861488L;
   private static boolean announced;
   private static MethodHandle nativeOperation;
   private static MethodHandle sessionPhase;
   private static boolean interactionAnnounced;
   private static MethodHandle nativeCreateRotation;
   private static MethodHandle createRotation;
   private static MethodHandle generation;
   private static MemorySegment nativeFeatureWord;
   private static boolean rotationAnnounced;

   public static MethodHandle[] install(MethodHandle[] var0) {
      try {
         if (Boolean.getBoolean("recovery.offline")) {
            nativeOperation = var0[32];
            sessionPhase = NativeBootstrap.LINKER
               .downcallHandle(MemorySegment.ofAddress(NativeBootstrap.MODULE.address() + 231488720L), FunctionDescriptor.of(ValueLayout.JAVA_INT));
            var0[32] = MethodHandles.lookup().findStatic(OfflineCombatState.class, "operation", MethodType.methodType(long.class, MemorySegment.class));
            nativeCreateRotation = var0[64];
            createRotation = NativeBootstrap.LINKER
               .downcallHandle(
                  MemorySegment.ofAddress(NativeBootstrap.MODULE.address() + 231796784L),
                  FunctionDescriptor.of(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_INT, ValueLayout.JAVA_LONG)
               );
            generation = NativeBootstrap.LINKER
               .downcallHandle(MemorySegment.ofAddress(NativeBootstrap.MODULE.address() + 231488688L), FunctionDescriptor.of(ValueLayout.JAVA_LONG));
            MemorySegment var1 = (MemorySegment)NativeBootstrap.call(
               MemorySegment.ofAddress(NativeBootstrap.MODULE.address() + 231134512L), ValueLayout.ADDRESS, new MemoryLayout[0]
            );
            nativeFeatureWord = var1.reinterpret(240L).asSlice(232L, 8L);
            var0[64] = MethodHandles.lookup()
               .findStatic(OfflineCombatState.class, "createRotationState", MethodType.methodType(long.class, MemorySegment.class));
            MethodHandle var2 = MethodHandles.lookup()
               .findStatic(OfflineCombatState.class, "rotationCall", MethodType.methodType(long.class, MethodHandle.class, MemorySegment.class));

            for (int var6 : new int[]{120, 123, 124, 125, 128, 129, 130, 132}) {
               var0[var6] = MethodHandles.insertArguments(var2, 0, var0[var6]);
            }
         }

         var0[134] = MethodHandles.lookup().findStatic(OfflineCombatState.class, "prepare", MethodType.methodType(long.class, MemorySegment.class));
         return var0;
      } catch (Throwable var7) {
         throw new IllegalStateException("Cannot reconnect recovered combat state", var7);
      }
   }

   public static long createRotationState(MemorySegment var0) throws Throwable {
      long var1 = (long)nativeCreateRotation.invokeExact((MemorySegment)var0);
      if (var1 != 0L) {
         return var1;
      }

      int var3 = (int)var0.reinterpret(8L).get(ValueLayout.JAVA_LONG, 0L);

      try (Arena var4 = Arena.ofConfined()) {
         MemorySegment var5 = var4.allocate(ValueLayout.JAVA_LONG);
         MemorySegment var6 = (MemorySegment)createRotation.invokeExact((MemorySegment)var5, (int)var3, (long)(long)generation.invokeExact());
         long var7 = var5.get(ValueLayout.JAVA_LONG, 0L);
         if (var7 != 0L && !rotationAnnounced) {
            rotationAnnounced = true;
            System.out.println("[Recovery combat] Original native rotation state initialized: " + var7);
         }

         return var7;
      }
   }

   public static long rotationCall(MethodHandle var0, MemorySegment var1) throws Throwable {
      long var2 = 32L;
      VarHandle var4 = ValueLayout.JAVA_LONG.varHandle();
      if (OfflineModuleState.isEnabled(5)) {
         var4.getAndBitwiseOr((MemorySegment)nativeFeatureWord, (long)0L, (long)var2);
      } else {
         var4.getAndBitwiseAnd((MemorySegment)nativeFeatureWord, (long)0L, (long)(~var2));
      }

      return (long)var0.invokeExact((MemorySegment)var1);
   }

   public static long operation(MemorySegment var0) throws Throwable {
      long var1 = (long)nativeOperation.invokeExact((MemorySegment)var0);
      if (var1 != 0L) {
         return var1;
      }

      MemorySegment var3 = var0.reinterpret(48L);
      int var4 = (int)var3.get(ValueLayout.JAVA_LONG, 0L);
      int var5 = (int)var3.get(ValueLayout.JAVA_LONG, 8L);
      int var6 = (int)var3.get(ValueLayout.JAVA_LONG, 40L);
      if (var4 == 5 && var5 == 10 && (var6 == 1 || var6 == -1)) {
         int var7 = (int)sessionPhase.invokeExact();
         if (var7 != 2 && var7 != 3) {
            if (QO.a() instanceof hu var9 && var9.L()) {
               Minecraft var10 = Minecraft.getInstance();
               if (var10.player != null && var10.level != null && var10.gameMode != null && !var10.isPaused()) {
                  if (!interactionAnnounced) {
                     interactionAnnounced = true;
                     System.out.println("[Recovery combat] Connected local interaction callback for KillAura");
                  }

                  return 1L;
               } else {
                  return var1;
               }
            } else {
               return var1;
            }
         } else {
            return var1;
         }
      } else {
         return var1;
      }
   }

   public static long prepare(MemorySegment var0) throws Throwable {
      MemorySegment var1 = (MemorySegment)NativeBootstrap.call(
         MemorySegment.ofAddress(NativeBootstrap.MODULE.address() + 231865056L), ValueLayout.ADDRESS, new MemoryLayout[0]
      );

      try (Arena var2 = Arena.ofConfined()) {
         MemorySegment var3 = var2.allocate(ValueLayout.JAVA_LONG);
         NativeBootstrap.call(
            MemorySegment.ofAddress(NativeBootstrap.MODULE.address() + 231861488L),
            ValueLayout.ADDRESS,
            new MemoryLayout[]{ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_LONG},
            var1,
            var3,
            var0.reinterpret(40L),
            0L
         );
         long var4 = var3.get(ValueLayout.JAVA_LONG, 0L);
         if (!announced) {
            announced = true;
            System.out.println("[Recovery combat] Original native geometry query initialized: " + var4);
         }

         return var4;
      }
   }
}
