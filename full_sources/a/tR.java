package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import lombok.Generated;
import native.Loader;

public class tR implements K8 {
   private OL f = new OL();
   private OL w = new OL();
   private static long a;
   private static Object[] b;
   private static String[] c;

   @Override
   public native void f(C0E var1);

   @Override
   public native C0E Z();

   public native OL N(nx var1);

   @Generated
   public native OL b();

   @Generated
   public native OL x();

   @Generated
   public native tR E(OL var1);

   @Generated
   public native tR S(OL var1);

   static {
      Loader.initClass(tR.class);
      _a741047aad97c687ed124ca0e4a3287c();
   }

   private static native Pl a(Pl var0);

   private static native int e(long var0, long var2);

   private static native void a();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _a741047aad97c687ed124ca0e4a3287c();
}
