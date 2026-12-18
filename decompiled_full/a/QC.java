package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import native.Loader;

public class QC {
   private static double u;
   private static d7[] B;
   private static double C;
   private final j4<zv> m = new j4<>();
   private static long a;
   private static Object[] b;
   private static String[] c;

   public void K(M1 var1, long var2) {
      long var4 = a ^ 116601085631443L;
      AY[] var10000 = a<"É">(-1800027627087965923L, var4);
      Objects.requireNonNull(var1, null);
      AY[] var6 = var10000;
      long var7 = a<"É">(a<"ú">(var1, -1799510703820852885L, var4), a<"ú">(var1, -1799331075389644811L, var4), -1799198836914009201L, var4);
      var10000 = var6;
      zv var9 = (zv)a<"ú">(this.m, var7, -1799874821847966524L, var4);

      label53: {
         label52: {
            try {
               if (var10000 != null) {
                  break label52;
               }

               if (var9 != null) {
                  break label53;
               }
            } catch (Pl var15) {
               throw a<"É">(var15, -1799419266800227889L, var4);
            }

            var9 = new zv();
         }

         a<"ú">(this.m, var7, var9, -1799952205329680667L, var4);
      }

      double var10 = this.i(var9, var2);
      int var12 = 0;

      while (true) {
         if (var12 < B.length) {
            try {
               var17 = var9.w;
               if (var6 != null) {
                  break;
               }

               var9.w[var12] = var9.w[var12] * var10;
               var12++;
               if (var6 == null) {
                  continue;
               }
            } catch (Pl var13) {
               throw a<"É">(var13, -1799419266800227889L, var4);
            }

            label38: {
               try {
                  if (a<"É">(-1800306595863087664L, var4)) {
                     var18 = false;
                     break label38;
                  }
               } catch (Pl var14) {
                  throw a<"É">(var14, -1799419266800227889L, var4);
               }

               var18 = true;
            }

            a<"É">(var18, -1799773345572758294L, var4);
         }

         var17 = var9.w;
         break;
      }

      var17[a<"ú">(var1, -1799326677661596440L, var4).ordinal()] += a<"ú">(var1, -1800045041722663996L, var4);
      var9.K = var2;
   }

   public native void O(long var1, BB var3);

   public native void S();

   private native double i(zv var1, long var2);

   static {
      Loader.initClass(QC.class);
      _5d5c17dd4aac45c391f84342335c729f();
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

   private static native void _5d5c17dd4aac45c391f84342335c729f();
}
