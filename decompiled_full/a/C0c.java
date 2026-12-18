package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Predicate;
import native.Loader;

public abstract class C0c {
   private static int W;
   private static long d;
   private static Object[] f;
   private static String[] g;

   public abstract Pg m();

   public abstract int Q();

   public native int w();

   public native CNH X();

   public boolean i() {
      long var1 = d ^ 27166605963096L;
      return b<"Î">(b<"Î">(this, 2251527408289085940L, var1), 2249987997629991081L, var1);
   }

   public boolean W(CNH var1) {
      long var2 = d ^ 19197004220439L;
      return b<"Î">(b<"Î">(this, -544933359170904389L, var2), var1, -544811082691462028L, var2);
   }

   public boolean G(Predicate<Pg> var1) {
      long var2 = d ^ 36041746482916L;
      return var1.test(b<"Î">(this, -683649611063455672L, var2));
   }

   public static void g(int var0) {
      W = var0;
   }

   public static native int b();

   public static native int a();

   static {
      Loader.initClass(C0c.class);
      _45fe9d5eb211925115e5622347fdbec8();
   }

   private static native Pl b(Pl var0);

   private static native int a(long var0, long var2);

   private static native void c();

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

   private static native void _45fe9d5eb211925115e5622347fdbec8();
}
