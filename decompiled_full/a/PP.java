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
import lombok.Generated;
import native.Loader;

public class PP implements CJf {
   private String Z;
   private boolean D;
   private int n;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap f;
   private static Map g;
   private static Object[] h;
   private static String[] i;

   @Override
   public native void f(C0E var1);

   @Override
   public native C0E Z();

   @Override
   public native boolean H(Pg var1);

   private native boolean l(Object[] var1);

   private native boolean T(Object[] var1);

   @Generated
   public native String V();

   @Generated
   public native boolean s();

   @Generated
   public native int i();

   @Generated
   public native void F(String var1);

   @Generated
   public native void m(boolean var1);

   @Generated
   public native void R(int var1);

   @Generated
   @Override
   public native boolean equals(Object var1);

   @Generated
   protected native boolean E(Object var1);

   @Generated
   @Override
   public native int hashCode();

   @Generated
   @Override
   public native String toString();

   static {
      Loader.initClass(PP.class);
      _2306c66af20a35b84970c705be96aea3();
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

   private static native void _2306c66af20a35b84970c705be96aea3();
}
