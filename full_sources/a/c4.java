package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class c4 {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public static native @Nullable Pg C(@Nullable SI var0);

   public static boolean z(SI var0) {
      long var1 = a ^ 9707664281791L;
      long var3 = var1 ^ 10454816270397L;
      String var5 = a<"è">(303311379069208237L, var1);

      eO var10000;
      label50: {
         try {
            if (XG.C()) {
               var10000 = null;
               break label50;
            }
         } catch (Pl var9) {
            throw a<"è">(var9, 303152611687281296L, var1);
         }

         var10000 = y(new Object[]{var0, var3});
      }

      eO var6 = var10000;

      label39: {
         try {
            var10000 = var6;
            if (var5 != null) {
               break label39;
            }

            if (var6 == null) {
               return false;
            }
         } catch (Pl var8) {
            throw a<"è">(var8, 303152611687281296L, var1);
         }

         var10000 = var6;
      }

      try {
         boolean var11 = a<"ü">(var10000, 303145920098983187L, var1);
         if (var5 != null) {
            return var11;
         }

         if (var11) {
            return true;
         }
      } catch (Pl var7) {
         throw a<"è">(var7, 303152611687281296L, var1);
      }

      return false;
   }

   static native eO a(Object[] var0);

   static native @Nullable eO J(Object[] var0);

   private static native @Nullable eO y(Object @Nullable [] var0);

   private static native double x(int var0, char var1, int var2, eO var3);

   static {
      Loader.initClass(c4.class);
      _3cbd11a639cee846cce8639602a40005();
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

   private static native void _3cbd11a639cee846cce8639602a40005();
}
