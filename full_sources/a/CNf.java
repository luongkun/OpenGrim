package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

class CNf {
   private final int e;
   private final int @Nullable [] R;
   private final String X;
   private final String f;
   private final @Nullable gJ d;
   private int @Nullable [] z;
   private String q;
   private String r;
   private @Nullable yR P;
   private @Nullable Bt g;
   private @Nullable String y;
   private @Nullable CEm t;
   private long b;
   private long C;
   private boolean Y;
   private String a;
   private String F;
   private String E;
   private @Nullable String l;
   private @Nullable yR Z;
   private @Nullable Bt A;
   private @Nullable Cuu j;
   private static long c;
   private static String[] h;
   private static ConcurrentMap i;
   private static Map k;
   private static long[] m;
   private static ConcurrentMap n;
   private static Map o;
   private static long[] p;
   private static ConcurrentMap s;
   private static Map u;
   private static Object[] v;
   private static String[] w;

   private CNf(int var1, int @Nullable [] var2, String var3, @Nullable long var4, gJ var6) {
      var4 = c ^ var4;
      super();
      this.b = c<"t">(27136, 2924903188018566954L ^ var4);
      this.C = c<"t">(27136, 2924903188018566954L ^ var4);
      this.a = "";
      this.F = "";
      this.E = "";
      this.e = var1;
      this.R = var2;
      this.X = var3;
      this.f = var3.toLowerCase(Locale.ROOT);
      this.d = var6;
      this.q = var3;
      this.r = this.f;
   }

   private native gJ w(Object[] var1);

   private native boolean m(Object[] var1);

   private native void s(Object[] var1);

   private native void r(Object[] var1);

   private native void L(Object[] var1);

   private native void u(Object[] var1);

   private native @Nullable Bt m(Object[] var1);

   private native Cuu L(Object[] var1);

   static {
      Loader.initClass(CNf.class);
      _c1e715c2f876a0225aa718ed586cb709();
   }

   private static native IllegalStateException a(IllegalStateException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native long c(int var0, long var1);

   private static native long a(int var0, long var1, long var3, int var5, long var6);

   private static native long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _c1e715c2f876a0225aa718ed586cb709();
}
