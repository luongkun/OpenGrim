package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class BS {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static mz k(mz var0, mz var1, double var2) {
      long var4 = a ^ 7893523923616L;
      int var10000 = a<"ì">(9143338503213150962L, var4);
      double var7 = a<"a">(var0, 9143403404500398016L, var4) + (a<"a">(var1, 9143403404500398016L, var4) - a<"a">(var0, 9143403404500398016L, var4)) * var2;
      int var6 = var10000;
      double var9 = a<"a">(var0, 9143207090391980667L, var4) + (a<"a">(var1, 9143207090391980667L, var4) - a<"a">(var0, 9143207090391980667L, var4)) * var2;
      double var11 = a<"a">(var0, 9143246455179059077L, var4) + (a<"a">(var1, 9143246455179059077L, var4) - a<"a">(var0, 9143246455179059077L, var4)) * var2;

      try {
         mz var15 = new mz(var7, var9, var11);
         if (!a<"ì">(9143037474827829200L, var4)) {
            a<"ì">(++var6, 9143124413556167638L, var4);
         }

         return var15;
      } catch (Pl var13) {
         throw a<"ì">(var13, 9143440921652628320L, var4);
      }
   }

   static {
      Loader.initClass(BS.class);
      _1b7921bc9dc6ee7fca74a68a7d828f1a();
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

   private static native void _1b7921bc9dc6ee7fca74a68a7d828f1a();
}
