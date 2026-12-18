package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class Ds {
   private final int T;
   private final int t;
   private final int S;
   private final CharSequence J;
   private final boolean d;
   private boolean X;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public Ds(int var1, int var2, int var3, CharSequence var4, boolean var5) {
      this.T = var1;
      this.t = var2;
      this.S = var3;
      this.J = var4;
      this.d = var5;
   }

   native int x(Object[] var1);

   native int F(Object[] var1);

   native int H(Object[] var1);

   native CharSequence E(Object[] var1);

   public native boolean r();

   public native boolean S();

   public native boolean a(boolean var1);

   static {
      Loader.initClass(Ds.class);
      _1c9ea7d2f19b04c44f453766387a5ef2();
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

   private static native void _1c9ea7d2f19b04c44f453766387a5ef2();
}
