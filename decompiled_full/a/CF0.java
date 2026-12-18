package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class CF0 implements K8 {
   private transient boolean Q;
   private String v;
   private sj d;
   private PP i;
   private List<PP> o;
   private Ii I;
   private List<tF> O;
   private long t;
   private long p;
   private transient boolean f;
   private static boolean j;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map l;
   private static Object[] m;
   private static String[] n;

   @Override
   public native void f(C0E var1);

   @Override
   public native C0E Z();

   public native boolean W();

   public native boolean j();

   public native boolean D(int var1);

   public native void g();

   public native boolean N(oV var1);

   public native boolean n(Pg var1);

   public native int G();

   private native boolean G(Object[] var1);

   private native boolean i(Object[] var1);

   private native boolean B(Object[] var1);

   private native int T(Object[] var1);

   private native int x(Object[] var1);

   @Generated
   public native boolean P();

   @Generated
   public native String q();

   @Generated
   public native sj C();

   @Generated
   public native PP Y();

   @Generated
   public native List<PP> X();

   @Generated
   public native Ii J();

   @Generated
   public native List<tF> Y();

   @Generated
   public native long h();

   @Generated
   public native long u();

   @Generated
   public native boolean r();

   @Generated
   public native void c(boolean var1);

   @Generated
   public native void F(String var1);

   @Generated
   public native void K(sj var1);

   @Generated
   public native void q(PP var1);

   @Generated
   public native void V(List<PP> var1);

   @Generated
   public native void d(Ii var1);

   @Generated
   public native void o(List<tF> var1);

   @Generated
   public native void p(long var1);

   @Generated
   public native void V(long var1);

   @Generated
   public native void y(boolean var1);

   @Generated
   @Override
   public native boolean equals(Object var1);

   @Generated
   protected native boolean Y(Object var1);

   @Generated
   @Override
   public native int hashCode();

   @Generated
   @Override
   public native String toString();

   @Generated
   public CF0() {
      long var1 = a ^ 131893741800748L;
      super();
      this.Q = (boolean)b<"p">(27559, 5079212915256539998L ^ var1);
      this.o = new ArrayList<>();
      this.O = new ArrayList<>();
   }

   public static void L(boolean var0) {
      j = var0;
   }

   public static boolean t() {
      return j;
   }

   public static boolean O() {
      boolean var0 = t();
      return !var0;
   }

   static {
      Loader.initClass(CF0.class);
      _1e71a8ad1d491cde193c29ae4a637dc8();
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

   private static native int e(long var0, long var2);

   private static native void a();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _1e71a8ad1d491cde193c29ae4a637dc8();
}
