package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.function.Consumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class S9 implements tb<yV> {
   private final Consumer<yV> H;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public S9(Consumer<yV> var1) {
      this.H = Objects.requireNonNull(var1, null);
   }

   public native @Nullable yV Q(y8 var1);

   public native void c(M var1, yV var2);

   @Override
   public native void X();

   static {
      Loader.initClass(S9.class);
      _627dc6ec65e5c6e8cf354a273d7aafc1();
   }

   private static native Pl a(Pl var0);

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _627dc6ec65e5c6e8cf354a273d7aafc1();
}
