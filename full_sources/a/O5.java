package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class O5 {
   private final ByteBuffer B;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public O5(byte[] var1) {
      this.B = ByteBuffer.wrap(var1);
   }

   public native int f();

   public native boolean a();

   public native int G();

   public native long b();

   public native double u();

   public native String i();

   public native int[] j();

   public native int @Nullable [] Q();

   public native @Nullable String W();

   public native int K();

   public native void y();

   private native int V(Object[] var1);

   private native void Y(Object[] var1);

   static {
      Loader.initClass(O5.class);
      _bc0f062bbcf6ab5eb795539441d44c32();
   }

   private static native IllegalStateException a(IllegalStateException var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void c();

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

   private static native void _bc0f062bbcf6ab5eb795539441d44c32();
}
