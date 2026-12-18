package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class ox {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native boolean W(bf var0, tt var1, wX var2, i9 var3);

   public static native boolean Y(i9 var0, i9 var1);

   public static native boolean q(i9 var0);

   private static native i9 C(Object[] var0);

   private static native boolean q(Object[] var0);

   static {
      Loader.initClass(ox.class);
      _09ecac59ba9988d2d2deeb2fb2203cdb();
   }

   private static native Pl a(Pl var0);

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

   private static native void _09ecac59ba9988d2d2deeb2fb2203cdb();
}
