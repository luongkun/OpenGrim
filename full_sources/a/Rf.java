package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;
import native.Loader;

public class Rf {
   public static String n;
   public static String T;
   public static String t;
   public static String r;
   public static String u;
   public static String d;
   public static String X;
   public static String M;
   public static String Y;
   private static Set<String> v;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native String y(xr var0);

   public static native boolean Z(String var0);

   static {
      Loader.initClass(Rf.class);
      _b5d297b1b26dda010a4c5efb61136fe6();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native void _b5d297b1b26dda010a4c5efb61136fe6();
}
