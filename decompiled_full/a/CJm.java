package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class CJm {
   public static List<Integer> v;
   public static fS l;
   private int u;
   private int q;
   private boolean U;
   private boolean C;
   private boolean p;
   private du o;
   private boolean O;
   private zl A;
   private double T;
   private int e;
   private iZ Y;
   private int m;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] j;

   public native CJm w();

   public native CJm c(int var1);

   @Generated
   public CJm() {
      long var1 = a ^ 83781105432980L;
      super();
      this.u = c<"í">(c<"I">(1282893840933184825L, var1), 1281875225742053327L, var1);
      this.q = c<"í">(c<"I">(1282560748468180720L, var1), 1281875225742053327L, var1);
      this.U = (boolean)b<"v">(1038, 8265912718790559565L ^ var1);
      this.C = (boolean)b<"v">(21093, 4763299960209887548L ^ var1);
      this.p = (boolean)b<"v">(21093, 4763299960209887548L ^ var1);
      this.o = du.V;
      this.O = (boolean)b<"v">(21093, 4763299960209887548L ^ var1);
      this.A = zl.q;
      this.T = 70.0;
      this.e = c<"í">(l, 1281875225742053327L, var1);
      this.Y = iZ.a;
      this.m = b<"v">(15165, 2556834149927237739L ^ var1);
   }

   @Generated
   public native int B();

   @Generated
   public native int c();

   @Generated
   public native boolean s();

   @Generated
   public native boolean g();

   @Generated
   public native boolean w();

   @Generated
   public native du O();

   @Generated
   public native boolean x();

   @Generated
   public native zl r();

   @Generated
   public native double R();

   @Generated
   public native int s();

   @Generated
   public native iZ a();

   @Generated
   public native int G();

   @Generated
   public native CJm o(int var1);

   @Generated
   public native CJm E(int var1);

   @Generated
   public native CJm P(boolean var1);

   @Generated
   public native CJm j(boolean var1);

   @Generated
   public native CJm R(boolean var1);

   @Generated
   public native CJm B(du var1);

   @Generated
   public native CJm G(boolean var1);

   @Generated
   public native CJm l(zl var1);

   @Generated
   public native CJm f(double var1);

   @Generated
   public native CJm I(int var1);

   @Generated
   public native CJm k(iZ var1);

   @Generated
   @Override
   public native boolean equals(Object var1);

   @Generated
   protected native boolean D(Object var1);

   @Generated
   @Override
   public native int hashCode();

   @Generated
   @Override
   public native String toString();

   static {
      Loader.initClass(CJm.class);
      _25ce22c332a1957988a4368ff96b7cb2();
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

   private static native void b();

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

   private static native void _25ce22c332a1957988a4368ff96b7cb2();
}
