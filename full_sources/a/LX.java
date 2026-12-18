package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import lombok.Generated;
import native.Loader;

public class LX {
   private final List<xk> w;
   private xk n;
   private static int I;
   private static long a;
   private static Object[] b;
   private static String[] c;

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public LX(int var1) {
      long var2 = a ^ 91094804531721L;
      super();
      int var10000 = a<"û">(-1971164828252466110L, var2);
      this.w = xk.o();
      int var4 = var10000;

      label31: {
         label30: {
            label29: {
               try {
                  var10000 = var1;
                  if (var4 == 0) {
                     break label29;
                  }

                  if (var1 < 0) {
                     break label30;
                  }
               } catch (IllegalArgumentException var7) {
                  throw a<"û">(var7, -1970701152139705591L, var2);
               }

               var10000 = var1;
            }

            try {
               if (var10000 < this.w.size()) {
                  break label31;
               }
            } catch (IllegalArgumentException var6) {
               throw a<"û">(var6, -1970701152139705591L, var2);
            }
         }

         try {
            throw new IllegalArgumentException((String)null);
         } catch (IllegalArgumentException var5) {
            throw a<"û">(var5, -1970701152139705591L, var2);
         }
      }

      this.n = this.w.get(var1);
   }

   public native <T extends xk> T v(Class<T> var1);

   public native boolean m(xk var1);

   @Generated
   public native List<xk> I();

   @Generated
   public native xk l();

   public static void R(int var0) {
      I = var0;
   }

   public static int z() {
      return I;
   }

   public static int W() {
      int var0 = z();
      return var0 == 0 ? 106 : 0;
   }

   static {
      Loader.initClass(LX.class);
      _dd9bf3e8a5e20762d08b5a74ff6cc486();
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

   private static native void _dd9bf3e8a5e20762d08b5a74ff6cc486();
}
