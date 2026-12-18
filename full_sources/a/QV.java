package a;

import com.mojang.blaze3d.opengl.GlProgram;
import com.mojang.blaze3d.opengl.GlShaderModule;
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
import org.jspecify.annotations.Nullable;

class QV {
   private static Map<DI, GlShaderModule> Z;
   private static Map<GlShaderModule, CFT> w;
   private static Map<GlProgram, Bj> M;
   private static Map<String, IllegalArgumentException> e;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] i;
   private static String[] j;

   static native void l(Object[] var0);

   static native @Nullable mg W(Object[] var0);

   static native void R(Object[] var0);

   private static native GlShaderModule Y(Object[] var0);

   private static native String h(Object[] var0);

   private static native jQ q(Object[] var0);

   private static native Map q(Object[] var0);

   static native GlShaderModule c(Object[] var0);

   static native void y(Object[] var0);

   static native void o(Object[] var0);

   static native boolean X(Object[] var0);

   static native @Nullable IllegalArgumentException s(Object[] var0);

   private static native IllegalArgumentException A(Object[] var0);

   private static native void r(Object[] var0);

   static native void W(Object[] var0);

   private static native void v(Object[] var0);

   static {
      Loader.initClass(QV.class);
      _5fde8ec6fcaa64ecb37d33945e937908();
   }

   private static native Exception a(Exception var0);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _5fde8ec6fcaa64ecb37d33945e937908();
}
