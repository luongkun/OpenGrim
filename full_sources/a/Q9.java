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

public class Q9 {
   private String d;
   private String K;
   private String r;
   private double O;
   private double P;
   private double k;
   private boolean L;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] j;

   public native boolean H();

   @Generated
   public native String H();

   @Generated
   public native String P();

   @Generated
   public native String s();

   @Generated
   public native double u();

   @Generated
   public native double z();

   @Generated
   public native double k();

   @Generated
   public native boolean o();

   @Generated
   public native Q9 U(String var1);

   @Generated
   public native Q9 D(String var1);

   @Generated
   public native Q9 h(String var1);

   @Generated
   public native Q9 i(double var1);

   @Generated
   public native Q9 c(double var1);

   @Generated
   public native Q9 I(double var1);

   @Generated
   public native Q9 m(boolean var1);

   @Generated
   @Override
   public native boolean equals(Object var1);

   @Generated
   protected native boolean p(Object var1);

   @Generated
   @Override
   public native int hashCode();

   @Generated
   @Override
   public native String toString();

   @Generated
   public Q9() {
   }

   @Generated
   public Q9(String var1, String var2, String var3, double var4, double var6, double var8, boolean var10) {
      this.d = var1;
      this.K = var2;
      this.r = var3;
      this.O = var4;
      this.P = var6;
      this.k = var8;
      this.L = var10;
   }

   static {
      Loader.initClass(Q9.class);
      _19b8fdcaff46297ffe7732ac925a95a2();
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

   private static native void _19b8fdcaff46297ffe7732ac925a95a2();
}
