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
import org.jspecify.annotations.Nullable;

public class nd {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native boolean N();

   public static native boolean D();

   public static native boolean x(zr var0, double var1, double var3);

   public static native @Nullable zr D(double var0, double var2, @Nullable Predicate<zr> var4);

   static {
      Loader.initClass(nd.class);
      _23312b106ec6f7ef01821680b12ef9d6();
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

   private static native void _23312b106ec6f7ef01821680b12ef9d6();
}
