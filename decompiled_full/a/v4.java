package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicLong;
import lombok.Generated;
import native.Loader;

public class v4 {
   private static AtomicLong Y;
   public static int G;
   private vL m;
   private fS b;
   private static long c;
   private static Object[] h;
   private static String[] i;

   public v4() {
      long var1 = c ^ 3974079906368L;
      super();
      this.m = vL.N;
      this.b = b<"C">(6793580106819628333L, var1);
   }

   public static native long w();

   public static native void b();

   public native v4 z(fS var1);

   public native boolean l(fS var1);

   public native void X();

   public native boolean K();

   @Generated
   public native vL E();

   @Generated
   public native fS G();

   @Generated
   public native v4 L(vL var1);

   static {
      Loader.initClass(v4.class);
      _d19d1513479d441f72f996d179d11a3a();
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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _d19d1513479d441f72f996d179d11a3a();
}
