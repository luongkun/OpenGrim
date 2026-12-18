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
import java.util.function.Consumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class Hd {
   private static int L;
   private static int K;
   private final CQ<DH> E;
   private final Map<wX, CPf> v;
   private static AY[] j;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public Hd() {
      long var1 = a ^ 117122276457332L;
      super();
      this.E = new CQ<>(a<"b">(13894, 4585626475353149538L ^ var1));
      this.v = new CEC(this, a<"b">(21499, 2972434952123741661L ^ var1), 0.75F, true);
   }

   public native @Nullable DH b(M var1, DH var2);

   public native boolean b(CEi var1, long var2);

   public native void m();

   public native void m(Consumer<CEi> var1);

   public static void l(AY[] var0) {
      j = var0;
   }

   public static AY[] K() {
      return j;
   }

   static {
      Loader.initClass(Hd.class);
      _57d9a4d22cc4051a49986a9687848463();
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

   private static native void _57d9a4d22cc4051a49986a9687848463();
}
