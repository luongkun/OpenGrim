package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class tv {
   public static int l;
   public static int e;
   public static int i;
   private static int T;
   private static int c;
   private static int X;
   private static volatile long n;
   private static long a;
   private static Object[] b;
   private static String[] d;

   static native void N(Object[] var0);

   public static native void z();

   public static native void s();

   private static native int G(Object[] var0);

   private static native void Y(Object[] var0);

   private static native void h(Object[] var0);

   private static native void H(Object[] var0);

   static {
      Loader.initClass(tv.class);
      _8149b05a8c949cbb08dcc5c1a20db490();
   }

   private static native Throwable a(Throwable var0);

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

   private static native void _8149b05a8c949cbb08dcc5c1a20db490();
}
