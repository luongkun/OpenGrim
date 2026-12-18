package a;

import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class CNE {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native @Nullable String r(String var0);

   public static native boolean d(String var0, List<String> var1, List<String> var2);

   public static native long T(String var0, long var1);

   public static native void P();

   public static native String o(String var0, int var1, boolean var2, String var3) throws IOException;

   public static native void y(String var0);

   public static native void A(boolean var0);

   public static native void M();

   static {
      Loader.initClass(CNE.class);
      _f49e684e665ae5755d5f14e3bb6949bc();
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

   private static native void _f49e684e665ae5755d5f14e3bb6949bc();
}
