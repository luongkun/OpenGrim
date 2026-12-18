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

public class vB extends v4 {
   private cS P;
   private boolean W;
   private l5 U;
   private l5 Q;
   private static long a;
   private static String[] d;
   private static ConcurrentMap e;
   private static Map f;
   private static long g;
   private static Object[] j;
   private static String[] k;

   public vB(cS var1) {
      long var2 = a ^ 111264856630749L;
      super();
      this.W = (boolean)((int)g);
      this.P = var1;
   }

   public native boolean z(cS var1);

   public native boolean Q(AY var1);

   public native void L(AY var1);

   public native void q(AY var1);

   private native void T(Object[] var1);

   private native l5 q(Object[] var1);

   private native boolean u(Object[] var1);

   public native C0E O();

   public static native vB M(C0E var0);

   @Generated
   public native cS b();

   @Generated
   public native boolean e();

   @Generated
   public native l5 E();

   @Generated
   public native l5 i();

   @Generated
   public native vB S(cS var1);

   @Generated
   public native vB p(boolean var1);

   static {
      Loader.initClass(vB.class);
      _a744992d412ef0820c627f1413d417e8();
   }

   private static native RuntimeException a(RuntimeException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int e(long var0, long var2);

   private static native void c();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _a744992d412ef0820c627f1413d417e8();
}
