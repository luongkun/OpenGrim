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

public class pG implements K8 {
   private String s;
   private od E;
   private String u;
   private String v;
   private String h;
   private fW d = null;
   private SL R = null;
   private SL f = null;
   private SG F = null;
   private List<Vq> o = new ArrayList<>();
   private static String[] Z;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static long[] g;
   private static ConcurrentMap i;
   private static Map j;
   private static Object[] l;
   private static String[] m;

   public native pG i(SL var1);

   public native pG v(String var1);

   public native pG j(SL var1);

   public native pG D(String var1);

   public native pG C(String var1, String var2);

   public native pG y(String var1, String var2, boolean var3);

   public native pG s(fW var1);

   public native pG L(String var1, String var2);

   @Override
   public native void f(C0E var1);

   @Override
   public native C0E Z();

   @Generated
   public native String J();

   @Generated
   public native od F();

   @Generated
   public native String R();

   @Generated
   public native String q();

   @Generated
   public native String S();

   @Generated
   public native fW b();

   @Generated
   public native SL V();

   @Generated
   public native SL I();

   @Generated
   public native SG s();

   @Generated
   public native List<Vq> k();

   @Generated
   public native pG V(String var1);

   @Generated
   public native pG r(od var1);

   @Generated
   public native pG L(String var1);

   @Generated
   public native pG z(String var1);

   @Generated
   public native pG H(String var1);

   @Generated
   public native pG j(SG var1);

   @Generated
   public native pG n(List<Vq> var1);

   @Generated
   @Override
   public native boolean equals(Object var1);

   @Generated
   protected native boolean z(Object var1);

   @Generated
   @Override
   public native int hashCode();

   @Generated
   @Override
   public native String toString();

   public static void l(String[] var0) {
      Z = var0;
   }

   public static native String[] c();

   static {
      Loader.initClass(pG.class);
      _c7ae2c2ca09b19933ec2ecfc0567f168();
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

   private static native void _c7ae2c2ca09b19933ec2ecfc0567f168();
}
