package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class f1 {
   private static long a;
   private static String b;
   private static Object[] c;
   private static String[] d;

   public static native C0E E(C0E var0, C0E var1);

   private static native CJQ O(Object[] var0);

   private static native void p(Object[] var0);

   private static native CJG y(Object[] var0);

   private static native CJQ m(Object[] var0);

   private static native boolean H(Object[] var0);

   static {
      Loader.initClass(f1.class);
      _04ba766fbfcbbd647992aea5c46052e2();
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

   private static native void _04ba766fbfcbbd647992aea5c46052e2();
}
