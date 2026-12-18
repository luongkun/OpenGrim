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
import native.Loader;

public class hz extends xC {
   boolean o;
   int g;
   aZ X;
   NJ M;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long f;
   private static Object[] h;
   private static String[] j;

   public hz() {
      long var1 = a ^ 49655460148939L;
      super(eu.B(a<"g">(17419, 6692107341943639106L ^ var1), false, zO.c));
      this.X = b<"b">(-6739172567854567245L, var1);
      this.M = new NJ(this);
   }

   @Override
   public native void W();

   @EventHandler
   public native void X(Y4 var1);

   @EventHandler
   public native void U(JT var1);

   @EventHandler
   public native void b(Y5 var1);

   static {
      Loader.initClass(hz.class);
      _c70366364982bbdc389a43186964635f();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _c70366364982bbdc389a43186964635f();
}
