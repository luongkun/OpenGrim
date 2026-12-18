package a;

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

public class Rh {
   private static long a;
   private static Object[] b;
   private static String[] c;

   static native fg D(Object[] var0);

   static native W8 f(Object[] var0);

   static native @Nullable c I(long var0, O5 var2);

   static native @Nullable Mt s(long var0, O5 var2);

   static native yH X(Object[] var0);

   static native yH d(Object[] var0);

   static native yH P(Object[] var0);

   static native yH I(Object[] var0);

   private static native nu P(Object[] var0);

   private static native List x(Object[] var0);

   private static native Fx L(Object[] var0);

   private static native CNN r(Object[] var0);

   private static native c r(Object[] var0);

   private static native Mt B(Object[] var0);

   private static native sf Y(Object[] var0);

   static {
      Loader.initClass(Rh.class);
      _0f812cf6ad689838b1cd2a7b196371a1();
   }

   private static native IllegalStateException a(IllegalStateException var0);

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

   private static native void _0f812cf6ad689838b1cd2a7b196371a1();
}
