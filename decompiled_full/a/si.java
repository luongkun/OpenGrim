package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class si {
   public final LA g;
   public final LA a;
   public final HO e;
   private final Consumer<E0> K;
   private @Nullable E0 t;
   private static long b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] h;
   private static String[] i;

   si(int var1, Uj var2, long var3, Consumer var5) {
      long var6 = ((long)var1 << 32 | var3 << 32 >>> 32) ^ b;
      super();
      this.K = Objects.requireNonNull(var5, null);
      this.g = b<"ç">(var2, a<"u">(74, 8126146286036862819L ^ var6), 315361061562591357L, var6);
      this.a = b<"ç">(var2, a<"u">(25650, 8748627822620484378L ^ var6), 315361061562591357L, var6);
      this.e = b<"ç">(var2, false, 315309454515115421L, var6);
   }

   native void u(Object[] var1);

   native @Nullable E0 A(Object[] var1);

   native void m(Object[] var1);

   static {
      Loader.initClass(si.class);
      _4ce67bd3661559c1a3ca2077a1b2c644();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _4ce67bd3661559c1a3ca2077a1b2c644();
}
