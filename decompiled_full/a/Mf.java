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
import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import native.Loader;

public class Mf {
   private final Map<d9, h> d = new ConcurrentHashMap<>();
   private final List<h> V = List.of(h.w, h.P, h.V, h.z);
   private static long a;
   private static Object[] b;
   private static String[] c;

   public native void S(Dy<u> var1);

   private native void Q(Object[] var1);

   public native u i(int[] var1);

   private native void P(Object[] var1);

   private native void q(Object[] var1);

   @Generated
   public native Map<d9, h> L();

   @Generated
   public native List<h> F();

   static {
      Loader.initClass(Mf.class);
      _ebd649f91afad24c0a244b7d183e6135();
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

   private static native void _ebd649f91afad24c0a244b7d183e6135();
}
