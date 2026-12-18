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

public class CNN {
   private String F;
   private String Z;
   private String J;
   private String U;
   private String d;
   private boolean i;
   private String s;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] j;
   private static String[] k;

   public native boolean M();

   public native s g();

   public native String M();

   @Generated
   public native String e();

   @Generated
   public native String X();

   @Generated
   public native String U();

   @Generated
   public native String T();

   @Generated
   public native String J();

   @Generated
   public native boolean A();

   @Generated
   public native String A();

   @Generated
   public native CNN V(String var1);

   @Generated
   public native CNN L(String var1);

   @Generated
   public native CNN c(String var1);

   @Generated
   public native CNN o(String var1);

   @Generated
   public native CNN m(String var1);

   @Generated
   public native CNN p(boolean var1);

   @Generated
   public native CNN K(String var1);

   @Generated
   @Override
   public native boolean equals(Object var1);

   @Generated
   protected native boolean k(Object var1);

   @Generated
   @Override
   public native int hashCode();

   @Generated
   @Override
   public native String toString();

   static {
      Loader.initClass(CNN.class);
      _95cdc666452e9e203c04abd5fa7132dc();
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

   private static native void _95cdc666452e9e203c04abd5fa7132dc();
}
