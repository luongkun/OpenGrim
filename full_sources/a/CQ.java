package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class CQ<T> {
   private final int I;
   private final jS<T> Y;
   private static int[] l;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public CQ(int var1) {
      long var2 = a ^ 82926529634137L;
      int[] var10000 = a<"e">(-3439371553281136201L, var2);
      super();
      int[] var4 = var10000;

      label21: {
         try {
            var6 = this;
            if (var4 != null) {
               break label21;
            }

            this.Y = new jS<>();
            if (var1 < 1) {
               throw new IllegalArgumentException((String)null);
            }
         } catch (IllegalArgumentException var5) {
            throw a<"e">(var5, -3439463184554099005L, var2);
         }

         var6 = this;
      }

      var6.I = var1;
   }

   public native @Nullable T e(M var1, T var2);

   public native @Nullable T j(M var1);

   public native @Nullable T X(long var1);

   public native int w();

   public native void R();

   public native Collection<T> M();

   public native void V(er<? super T> var1);

   public static void F(int[] var0) {
      l = var0;
   }

   public static int[] Y() {
      return l;
   }

   static {
      Loader.initClass(CQ.class);
      _dce11f170efc2af7d36af4597601adef();
   }

   private static native IllegalArgumentException a(IllegalArgumentException var0);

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

   private static native void _dce11f170efc2af7d36af4597601adef();
}
