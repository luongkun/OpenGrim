package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class G1 {
   public static int d;
   public static int s;
   public static int a;
   public static int o;
   public static int r;
   public static int y;
   public static int F;
   public static int e;
   public static int U;
   public static int R;
   public static int n;
   public static int g;
   private static Object G;
   private static Map<Object, Integer> m;
   private static List<Object> B;
   private static long b;
   private static Object[] c;
   private static String[] f;

   public static native Object J(@Nullable Object var0);

   public static synchronized native int J(@Nullable Object var0);

   public static native int b(Object var0);

   public static native zD o(Object var0, tY var1, int var2, int var3);

   public static native @Nullable zD Z(Object var0, int var1, CEb var2, CEb... var3);

   public static native void P(long var0, int[] var2, int var3);

   public static native boolean F(Object var0, CEb var1);

   public static native @Nullable Object l(CEb var0);

   public static synchronized native @Nullable Object p(int var0);

   public static native void Y(Object var0, CEb var1);

   public static native void a();

   public static native long L(long var0);

   public static native void b(long var0);

   public static native int M(Object var0, int var1, int var2);

   public static native boolean b(Object var0);

   public static native int R(Object var0);

   public static native int i(Object var0, int var1);

   public static native boolean L(Object var0);

   public static native void G();

   private static native int H(Object[] var0);

   static {
      Loader.initClass(G1.class);
      _706100260882f8bf73b02fab6ce2e9b2();
   }

   private static native Pl a(Pl var0);

   private static native int a(long var0, long var2);

   private static native void b();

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

   private static native void _706100260882f8bf73b02fab6ce2e9b2();
}
