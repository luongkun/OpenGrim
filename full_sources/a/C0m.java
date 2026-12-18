package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class C0m {
   private final int K;
   private final bg<?> r;
   private final CJ0<?> l;
   private final N9 y;
   private @Nullable D0 k;
   private String t;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   C0m(int var1, bg var2, long var3, CJ0 var5) {
      var3 = a ^ var3;
      super();
      this.t = "";
      this.K = var1;
      this.r = var2;
      this.l = var5;
      this.y = b<"Ò">(b<"k">(var5, -7901444094484644027L, var3), -7901283363359541596L, var3);
   }

   public native int V();

   public native CharSequence o();

   public native boolean A();

   public native String F();

   public native CJ0<?> X();

   static {
      Loader.initClass(C0m.class);
      _c261ce23a4101eb81d2cece5c1945a51();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _c261ce23a4101eb81d2cece5c1945a51();
}
