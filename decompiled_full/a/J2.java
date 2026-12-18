package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class J2 {
   private final SI b;
   private TU Z;
   private mz L;
   private CNO R = CNO.J;
   private float K = 3.0F;
   private float I = 3.0F;
   private boolean e;
   private float x = 100.0F;
   private float k = 100.0F;
   private boolean f;
   private static int[] h;
   private static long a;
   private static Object[] c;
   private static String[] d;

   private J2(SI var1) {
      this.b = var1;
   }

   public native J2 a(TU var1);

   public native J2 C(mz var1);

   public native J2 e(CNO var1);

   public native J2 z(float var1);

   public native J2 g(float var1);

   public native J2 c(boolean var1);

   public native J2 g(float var1, float var2);

   public native J2 z(boolean var1);

   public native CEz q();

   public static void f(int[] var0) {
      h = var0;
   }

   public static int[] W() {
      return h;
   }

   static {
      Loader.initClass(J2.class);
      _ee44a15ca8d6e82521651517998afa7f();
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

   private static native void _ee44a15ca8d6e82521651517998afa7f();
}
