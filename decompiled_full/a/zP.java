package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class zP {
   private static boolean j;
   private static Object[] a;
   private static String[] b;

   public static Nt<C01> o() {
      return new Nv();
   }

   public static Nt<C01> D(CEs var0) {
      return new Nv(var0);
   }

   public static native Nt<C0y> g();

   public static native Nt<C0y> j(CEs var0);

   public static native Nt<C0H> A();

   public static native Nt<C0H> C(zr var0);

   public static native Nt<C08> V();

   public static native Nt<C08> y(zr var0);

   public static native void d(boolean var0);

   public static boolean E() {
      return j;
   }

   public static boolean z() {
      boolean var0 = E();
      return !var0;
   }

   static {
      Loader.initClass(zP.class);
      _4a546c696ad5d4e36ea5b096ca5cb02b();
   }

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

   private static native void _4a546c696ad5d4e36ea5b096ca5cb02b();
}
