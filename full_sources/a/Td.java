package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class Td extends Tf {
   private od l;
   private float r;
   private static long a;
   private static String b;
   private static Object[] e;
   private static String[] f;

   public Td() {
      long var1 = a ^ 56610555641472L;
      super();
      this.l = b<"G">(1226199738458622006L, var1);
   }

   native void t(Object[] var1);

   @Override
   public void F(_F var1, float var2, float var3) {
      long var4 = a ^ 71565379402753L;
      b<"M">(var1, 0.0F, 0.0F, var2, var3, b<"M">(this.l, 80.0F * this.r, 6018114306721981269L, var4), 6018021947835159504L, var4);
      float var6 = Math.max(1.0F, 60.0F * this.r);
      b<"M">(var1, var6, 6017982334242312655L, var4);
      b<"M">(var1, 0.0F, 0.0F, var2, var3, 0.0F, b<"G">(6018328576666256462L, var4), var6, this.r, 6018166029799279624L, var4);
      b<"M">(var1, 0.0F, 0.0F, var2, var3, b<"M">(b<"G">(6018256336151349943L, var4), 155.0F * this.r, 6018114306721981269L, var4), 6018021947835159504L, var4);
   }

   @Override
   public native String toString();

   static {
      Loader.initClass(Td.class);
      _0c1b43db45c15b714feb5421ad2a1532();
   }

   private static native String a(byte[] var0);

   private static native int e(long var0, long var2);

   private static native void b();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _0c1b43db45c15b714feb5421ad2a1532();
}
