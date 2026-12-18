package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class Q7 {
   private final yp P;
   private final th<pQ> Z;
   private final MO g;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap f;
   private static Map h;
   private static Object[] i;
   private static String[] j;

   public Q7(th<pQ> var1, MO var2) {
      long var3 = a ^ 18289143696084L;
      long var5 = var3 ^ 54491728656651L;
      long var7 = (var3 ^ 32293628051993L) >>> 8;
      int var9 = (int)((var3 ^ 32293628051993L) << 56 >>> 56);
      super();
      this.Z = var1;
      this.g = var2;
      this.P = new yp();
      c<"Ô">(2535307593496176221L, var3);
      c<"Ô">(new ce(), 2533652781325116132L, var3);
      var1.B(this::v);

      try {
         var2.B(this::g);
         if (!c<"Ô">(2534081126795250698L, var3)) {
            c<"Ô">(new String[2], 2534203110639515727L, var3);
         }
      } catch (Pl var11) {
         throw c<"Ô">(var11, 2533723792976048906L, var3);
      }
   }

   public native CompletableFuture<Void> O();

   public native void p(pd var1);

   public native CompletableFuture<Boolean> T(int[] var1);

   public native CompletableFuture<Boolean> N(String var1);

   public native CompletableFuture<Boolean> q(int[] var1);

   public native CompletableFuture<Boolean> T(pd var1);

   private native void v(long var1, Dy var3);

   private native void S(Object[] var1);

   private native void t(Object[] var1);

   private native void g(long var1, byte var3);

   @Generated
   public native yp T();

   @Generated
   public native th<pQ> q();

   @Generated
   public native MO b();

   static {
      Loader.initClass(Q7.class);
      _147d5fb20ac6b456f7810b252a7cc83b();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _147d5fb20ac6b456f7810b252a7cc83b();
}
