package a;

import com.mojang.blaze3d.opengl.GlProgram;
import com.mojang.blaze3d.opengl.GlShaderModule;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.vulkan.glsl.IntermediaryShaderModule;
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
import native.Loader;
import net.minecraft.client.renderer.ShaderDefines;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public class c0 {
   private static String O;
   private static String u;
   private static int[] v;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public static native String w(String var0, ShaderType var1);

   public static native String t();

   public static native void J();

   public static native void f(boolean var0);

   public static native void c(Identifier var0, ShaderType var1, String var2, Map<String, Integer> var3);

   public static native GlShaderModule p(Identifier var0, ShaderType var1, ShaderDefines var2);

   public static native @Nullable mg v(GlShaderModule var0, GlShaderModule var1);

   public static native void C(GlProgram var0, GlShaderModule var1, GlShaderModule var2);

   public static native boolean h(GlProgram var0, List<BindGroupLayout> var1);

   public static native @Nullable IllegalArgumentException S(Identifier var0);

   public static native void d(GlProgram var0);

   public static native String v(IntermediaryShaderModule var0);

   public static native boolean w(String var0, List<String> var1, List<String> var2);

   public static native long a(String var0, long var1);

   public static native IntermediaryShaderModule G(Identifier var0, ShaderType var1, ShaderDefines var2);

   public static native void D();

   private static native String y(Object[] var0);

   private static native UnsupportedOperationException q(Object[] var0);

   public static void r(int[] var0) {
      v = var0;
   }

   public static int[] T() {
      return v;
   }

   static {
      Loader.initClass(c0.class);
      _39e35de5cd8ea6e5b24e93f4642cbdd8();
   }

   private static native UnsupportedOperationException a(UnsupportedOperationException var0);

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

   private static native void _39e35de5cd8ea6e5b24e93f4642cbdd8();
}
