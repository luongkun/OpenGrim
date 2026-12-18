package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;
import native.Loader;

class KH {
   static Set<CNM> s;
   static Set<CNM> H;
   static Set<CNM> F;
   static Set<CNM> D;
   static Set<CNM> X;
   static Set<CNM> b;
   static Set<CNM> p;
   static Set<CNM> j;
   static Set<CNM> R;
   private static Object[] a;
   private static String[] c;

   private KH() {
   }

   private static native Set<CNM> E(Set<CNM> var0, Set<CNM> var1);

   static {
      Loader.initClass(KH.class);
      _eea7c7bba12212f2d99c916e539076a3();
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

   private static native void _eea7c7bba12212f2d99c916e539076a3();
}
