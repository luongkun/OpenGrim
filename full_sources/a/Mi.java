package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class Mi {
   private static Set<CNM> s;
   private static Set<CNu> y;
   private static Set<CNM> L;
   private static Set<CPl> K;
   private static Set<CNu> v;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public static native Cu0 k(i9 var0, boolean var1);

   public static native @Nullable d7 V(i9 var0, i9 var1);

   private static native boolean S(i9 var0);

   private static native boolean a(CNM var0);

   private static native boolean f(CNM var0);

   private static native boolean g(CNM var0);

   private static native boolean c(CNM var0);

   static {
      Loader.initClass(Mi.class);
      _ea3a640600ccbcf259c7b42b9785e5a8();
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

   private static native void _ea3a640600ccbcf259c7b42b9785e5a8();
}
