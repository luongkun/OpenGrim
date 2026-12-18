package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.EnumSet;
import java.util.Set;
import native.Loader;

public record fM(int OA, boolean Qf, Set<xl> pf) {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public fM(int OA, boolean Qf, Set<xl> pf) {
      if (OA >= 0 && OA <= 15) {
         pf = pf.isEmpty() ? Set.of() : Set.copyOf(EnumSet.copyOf(pf));
         this.OA = OA;
         this.Qf = Qf;
         this.pf = pf;
      } else {
         throw new IllegalArgumentException((String)null);
      }
   }

   public boolean Z(i9 var1) {
      long var2 = a ^ 45792876708974L;
      if (this.Qf && a<"P">(var1, -4433775576221307086L, var2) == 0) {
         return false;
      }

      xl var4 = a<"S">(var1, -4433669110616173890L, var2);
      return var4 == null || !this.pf.contains(var4);
   }

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native int OA();

   public native boolean Qf();

   public native Set<xl> pf();

   static {
      Loader.initClass(fM.class);
      _6d07362d77eb44c397f9779ffae08057();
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

   private static native void _6d07362d77eb44c397f9779ffae08057();
}
