package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import native.Loader;

public record yX(mz Fb, mz F2) {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public native mz FS();

   public native float X();

   public native float z();

   public native iq v();

   public iq[] G() {
      long var1 = a ^ 62973548079810L;
      mz var3 = a<"m">(this.FS(), -3564760010512144394L, var1);
      iq[] var4 = (iq[])a<"z">(-3565086483770634554L, var1).clone();
      Arrays.sort(
         var4,
         Comparator.comparingDouble(
            var1x -> {
               long var2 = a ^ 75216290873327L;
               return -(
                  a<"Ú">(var3, 1994036863712262325L, var2) * a<"m">(var1x, 1994062487897031049L, var2)
                     + a<"Ú">(var3, 1993566801978295921L, var2) * a<"m">(var1x, 1993623458900161420L, var2)
                     + a<"Ú">(var3, 1993935269828983958L, var2) * a<"m">(var1x, 1993811215401869393L, var2)
               );
            }
         )
      );
      return var4;
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native mz Fb();

   public native mz F2();

   static {
      Loader.initClass(yX.class);
      _0e3449d61267b58427a9c046d704f716();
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

   private static native void _0e3449d61267b58427a9c046d704f716();
}
