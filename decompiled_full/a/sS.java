package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class sS {
   private final List<od> Z;
   private final od h;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public sS(yp var1, pd var2) {
      long var3 = a ^ 31851021930168L;
      long var5 = var3 ^ 61576846834321L;
      long var7 = var3 ^ 23692546069749L;
      super();
      this.Z = new ArrayList<>();
      this.h = b(new Object[]{var2, var5});
      this.w(new Object[]{var7, var1.m()});
      this.w(new Object[]{var7, var1.w().values()});
   }

   public native int j(List<? extends xr> var1);

   private native int i(Object[] var1);

   private native boolean b(Object[] var1);

   private native @Nullable od T(Object[] var1);

   private native void w(Object[] var1);

   private static native od b(Object[] var0);

   private static native int S(Object[] var0);

   static {
      Loader.initClass(sS.class);
      _375aab1ad5a34ccaa999bb977b6e762e();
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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _375aab1ad5a34ccaa999bb977b6e762e();
}
