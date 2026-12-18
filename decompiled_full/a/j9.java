package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.CompletableFuture;
import lombok.Generated;
import native.Loader;

public class j9 {
   private final String d;
   private final long K;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public native String B();

   public native CompletableFuture<Boolean> a();

   public native CompletableFuture<Boolean> J();

   @Generated
   public native String b();

   @Generated
   public native long W();

   @Generated
   public j9(String var1, long var2) {
      this.d = var1;
      this.K = var2;
   }

   static {
      Loader.initClass(j9.class);
      _35bdb9a51c1cfff8a22250b2edc5ee67();
   }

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _35bdb9a51c1cfff8a22250b2edc5ee67();
}
