package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import native.Loader;

public class kj {
   private final wX S;
   private final List<cw> z;
   private final jn g;
   private final double l;
   private final int N;
   private static String[] A;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public kj(wX var1, List<cw> var2, jn var3) {
      long var4 = a ^ 67273199516567L;
      super();
      this.S = Objects.requireNonNull(var1, null);
      this.g = Objects.requireNonNull(var3, null);
      this.z = List.copyOf(Objects.requireNonNull(var2, null));
      double var7 = 0.0;
      String[] var10000 = a<"É">(-2025135240985575954L, var4);
      int var9 = 0;
      String[] var6 = var10000;
      Iterator var10 = this.z.iterator();

      while (true) {
         if (var10.hasNext()) {
            cw var11 = (cw)var10.next();
            var10000 = var6;
            var7 += a<"S">(var11, -2025675696728782862L, var4);
            var9 += a<"S">(var11, -2025064428886247434L, var4);

            try {
               if (var10000 != null) {
                  break;
               }

               if (var6 == null) {
                  continue;
               }
            } catch (IndexOutOfBoundsException var13) {
               throw a<"É">(var13, -2025983159899471034L, var4);
            }
         }

         this.l = var7;
         this.N = var9;
         break;
      }

      try {
         if (!a<"É">(-2024996667173240787L, var4)) {
            a<"É">(new String[5], -2025986548206674526L, var4);
         }
      } catch (IndexOutOfBoundsException var12) {
         throw a<"É">(var12, -2025983159899471034L, var4);
      }
   }

   public native wX d();

   public List<cw> J() {
      return this.z;
   }

   public native jn a();

   public double M() {
      return this.l;
   }

   public native int Z();

   public int G() {
      return this.z.size();
   }

   public native boolean a();

   public native wX V();

   public native kj K(int var1, kj var2);

   public static void y(String[] var0) {
      A = var0;
   }

   public static native String[] c();

   static {
      Loader.initClass(kj.class);
      _a25b4860824214de2ba78ee156ca0f70();
   }

   private static native IndexOutOfBoundsException a(IndexOutOfBoundsException var0);

   private static native int a(long var0, long var2);

   private static native void b();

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

   private static native void _a25b4860824214de2ba78ee156ca0f70();
}
