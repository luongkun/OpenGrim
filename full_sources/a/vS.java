package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

public class vS extends v4 {
   private boolean o;
   private boolean v;
   private boolean x;
   private static long a;
   private static String[] d;
   private static ConcurrentMap e;
   private static Map f;
   private static long g;
   private static Object[] j;
   private static String[] k;

   public vS() {
      long var1 = a ^ 61350751905672L;
      super();
      this.o = (boolean)((int)g);
   }

   public native C0E r();

   public static native vS d(C0E var0);

   @Generated
   public native boolean t();

   @Generated
   public native boolean D();

   @Generated
   public native boolean Z();

   @Generated
   public native vS C(boolean var1);

   @Generated
   public native vS I(boolean var1);

   @Generated
   public native vS H(boolean var1);

   static {
      Loader.initClass(vS.class);
      _9e0653788dc44adf97f86b9c245f2d67();
   }

   private static native RuntimeException a(RuntimeException var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int e(long var0, long var2);

   private static native void c();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _9e0653788dc44adf97f86b9c245f2d67();
}
