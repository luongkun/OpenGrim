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
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class Pb {
   public static int E;
   private static int[] f;
   private static Pattern y;
   private static Pattern s;
   private static T_ v;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] e;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] j;

   public static native boolean N(String var0);

   public static native T_ k(String var0);

   public static native T_ a();

   public static native int[] N(String var0);

   public static native int[] T(String var0);

   public static native String Z(int[] var0);

   public static native boolean S(int[] var0);

   public static native boolean j(int[] var0, int[] var1);

   public static native boolean g(List<int[]> var0, int[] var1);

   public static native <T extends Qt> @Nullable T l(int @Nullable [] var0, List<? extends T> var1, Map<d9, ? extends T> var2);

   public static native d9 V(int[] var0);

   public static native int[] g(int[] var0);

   static {
      Loader.initClass(Pb.class);
      _1945aa85d4112ec15ee0b8a8344a0b62();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _1945aa85d4112ec15ee0b8a8344a0b62();
}
