package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Map;
import native.Loader;

public class lQ {
   private final aZ V;
   private final Map<Object, Double> Q;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public lQ() {
      long var1 = a ^ 13388531188049L;
      super();
      this.V = a<"à">(5845851396232883938L, var1);
      this.Q = new IdentityHashMap<>();
      a<"à">(this, 5849803162125260101L, var1);
   }

   public native double P(bJ var1);

   public static native HU Y(bZ var0);

   public native boolean G(HU var1, float var2, int var3);

   public native int w(HU var1, float var2, int var3);

   public native int n(HU var1, float var2, int var3);

   private static native int k(Object[] var0);

   public native boolean c(int var1);

   public native long h();

   public native void Z();

   static {
      Loader.initClass(lQ.class);
      _0eb77996dced6d8d98d0adc5540255d8();
   }

   private static native MatchException a(MatchException var0);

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _0eb77996dced6d8d98d0adc5540255d8();
}
