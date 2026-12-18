package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public record oY(x5 di, Ra GE) {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public void x(_F var1, Ra var2, SI var3, boolean var4) {
      long var5 = a ^ 51727163695104L;
      a<"x">(this, var1, this.GE, var2, var3, var4, 4370893913134926351L, var5);
   }

   public void X(_F var1, Ra var2, Ra var3, SI var4, boolean var5) {
      long var6 = a ^ 16374678411600L;
      if (this.di instanceof R0 var11) {
         a<"x">(var11, var1, var2, var4, var5, 5042118902051426921L, var6);
      } else if (this.di instanceof C1 var10) {
         a<"x">(var10, var1, var2, var3, var4, var5, 5042025743144368433L, var6);
      } else {
         if (this.di instanceof eV var8) {
            a<"x">(var8, var1, var2, var3, var4, var5, 5042143589581922624L, var6);
         }
      }
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native x5 di();

   public native Ra GE();

   static {
      Loader.initClass(oY.class);
      _5840b8bdb8e37f499b38ea9ea266b667();
   }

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

   private static native void _5840b8bdb8e37f499b38ea9ea266b667();
}
