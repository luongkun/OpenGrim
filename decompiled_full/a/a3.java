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

public class a3 implements K8 {
   private String n;
   private mJ Q;
   private Integer H;
   private sV f;
   private Float e;
   private C0E h;
   private boolean r;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long g;
   private static Object[] i;
   private static String[] j;

   @Override
   public native void f(C0E var1);

   @Override
   public native C0E Z();

   @Generated
   public native String Q();

   @Generated
   public native mJ k();

   @Generated
   public native Integer C();

   @Generated
   public native sV n();

   @Generated
   public native Float L();

   @Generated
   public native C0E I();

   @Generated
   public native boolean n();

   @Generated
   public native a3 X(String var1);

   @Generated
   public native a3 O(mJ var1);

   @Generated
   public native a3 d(Integer var1);

   @Generated
   public native a3 p(sV var1);

   @Generated
   public native a3 e(Float var1);

   @Generated
   public native a3 a(C0E var1);

   @Generated
   public native a3 N(boolean var1);

   @Generated
   public a3() {
      long var1 = a ^ 123846456995028L;
      super();
      this.r = (boolean)((int)g);
   }

   static {
      Loader.initClass(a3.class);
      _67ef6814d608e0f528679f08f28e8a13();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _67ef6814d608e0f528679f08f28e8a13();
}
