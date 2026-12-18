package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class AH implements CEx {
   private final p_ C;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;

   public AH(p_ var1) {
      this.C = Objects.requireNonNull(var1, null);
   }

   @Override
   public native CompletableFuture<Void> a(String var1, String var2);

   @Override
   public native void t(String var1, UUID var2, int[] var3);

   @Override
   public native void d(wk var1, @Nullable Integer var2, mz var3);

   @Override
   public native void q(wk var1);

   @Override
   public native void O(Consumer<E_> var1);

   @Override
   public native void d(Consumer<zz> var1);

   @Override
   public native void h(Consumer<CS> var1);

   @Override
   public native void z(Consumer<CEe> var1);

   @Override
   public native void e(Consumer<Map<String, CPa>> var1);

   static {
      Loader.initClass(AH.class);
      _30701eeea63e7b99829da61dd6959962();
   }

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _30701eeea63e7b99829da61dd6959962();
}
