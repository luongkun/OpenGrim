package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public abstract class B2 {
   private static float A;
   private static float l;
   protected final xC w;
   protected final AC H;
   private zD E;
   private int F;
   private int C;
   private static int f;
   private static long c;
   private static long g;
   private static Object[] m;
   private static String[] o;

   protected B2(xC var1, AC var2) {
      this.w = var1;
      this.H = var2;
   }

   public abstract boolean g();

   public abstract boolean F();

   public abstract void h();

   public native mz A();

   public native boolean M();

   public native TU J();

   public native boolean h();

   public native boolean s();

   protected native C01 K();

   protected native C01 Z();

   protected native boolean C();

   protected native int v();

   protected native int f();

   protected native boolean p();

   protected native boolean R();

   protected native void p();

   protected final native void L(int var1);

   protected final native boolean Z();

   protected native boolean o(C01 var1);

   protected native boolean c();

   protected native void b(boolean var1);

   public static void O(int var0) {
      f = var0;
   }

   public static int I() {
      return f;
   }

   public static int q() {
      int var0 = I();
      return var0 == 0 ? 11 : 0;
   }

   static {
      Loader.initClass(B2.class);
      _a3184472025afbb10b92cc78cc4c6330();
   }

   private static native Pl b(Pl var0);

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

   private static native void _a3184472025afbb10b92cc78cc4c6330();
}
