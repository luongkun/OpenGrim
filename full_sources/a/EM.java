package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class EM {
   private boolean o;
   private boolean z;
   private boolean T;
   private boolean f;
   private boolean p;
   private mz A;
   private wX r;
   private wX F;
   private wX b;
   private static int[] v;
   private static long a;
   private static long c;
   private static Object[] d;
   private static String[] e;

   private EM() {
   }

   public native EM w();

   public native EM n();

   public native EM I(boolean var1);

   public native EM s(boolean var1);

   public native EM x(boolean var1);

   public native EM S(mz var1);

   public native EM w(wX var1);

   public native EM G(wX var1);

   public native EM K(wX var1);

   public native va C();

   public static void E(int[] var0) {
      v = var0;
   }

   public static int[] L() {
      return v;
   }

   static {
      Loader.initClass(EM.class);
      _501e142a2ecd719af033b020baca97f4();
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

   private static native void _501e142a2ecd719af033b020baca97f4();
}
