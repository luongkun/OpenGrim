package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Objects;
import java.util.function.BiConsumer;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class CFX implements tb<CEY> {
   private final BiConsumer<M, CEY> g;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public CFX(BiConsumer<M, CEY> var1) {
      this.g = Objects.requireNonNull(var1, null);
   }

   public @Nullable CEY z(y8 var1) {
      long var2 = a ^ 130275923267471L;

      try {
         if (!a<"B">(var1, -4273151435871901895L, var2)) {
            return null;
         }
      } catch (Pl var6) {
         throw a<"Ú">(var6, -4272939399597514757L, var2);
      }

      ArrayList var4 = new ArrayList();
      int var5 = a<"Ú">(var1.d(), (Jk)(var1x, var2x, var3) -> {
         Cu0 var4x = Mi.k(var2x, var3);

         try {
            if (var4x != Cu0.M) {
               var4.add(new Vv(var1x, var2x, var4x));
            }
         } catch (Pl var5x) {
            throw a(var5x);
         }
      }, -4273090649832981894L, var2);
      return new CEY(var5, var4);
   }

   public native void F(M var1, CEY var2);

   @Override
   public native void X();

   static {
      Loader.initClass(CFX.class);
      _4a43b61b6527de71abfcb6fbf72a1893();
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

   private static native void _4a43b61b6527de71abfcb6fbf72a1893();
}
