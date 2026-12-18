package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class pt {
   private static int R;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public static native int H(int[] var0, int[] var1);

   public static native int[] N(int[] var0);

   public static native boolean E(int[] var0, int[] var1);

   public static native boolean v(CharSequence var0, CharSequence var1);

   public static native boolean i(int[] var0, int[] var1);

   public static native int J(int[] var0, int[] var1);

   public static native int L(int[] var0, int[] var1);

   public static native boolean q(int[] var0, int[] var1);

   public static native boolean R(String var0, String var1);

   public static void V(int var0) {
      R = var0;
   }

   public static int P() {
      return R;
   }

   public static int z() {
      int var0 = P();
      return var0 == 0 ? 48 : 0;
   }

   static {
      Loader.initClass(pt.class);
      _de66117dacc625de3951dd450f324d2b();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native void _de66117dacc625de3951dd450f324d2b();
}
