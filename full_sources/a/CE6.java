package a;

import com.mojang.blaze3d.vulkan.glsl.IntermediaryShaderModule;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class CE6 {
   private static String Q;
   private static Constructor<?> v;
   private static Constructor<?> H;
   private static Constructor<?> B;
   private static Constructor<?> d;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map e;
   private static long f;
   private static Object[] g;
   private static String[] h;

   static native Constructor t(Object... var0);

   public static native IntermediaryShaderModule C(String var0, List<String> var1, List<String> var2, int[] var3, List<String> var4, List<String> var5);

   private static native List W(Object[] var0);

   private static native Object v(Object... var0);

   static {
      Loader.initClass(CE6.class);
      _325c14dc33b32cf6b3fde70c1848b6dc();
   }

   private static native IllegalStateException a(IllegalStateException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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

   private static native void _325c14dc33b32cf6b3fde70c1848b6dc();
}
