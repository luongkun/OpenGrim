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

public class F7 {
   public static TU b;
   public static TU F;
   public static TU f;
   public static TU C;
   public static TU M;
   public static TU w;
   private static long a;
   private static long c;
   private static long d;
   private static Object[] e;
   private static String[] g;

   public static native TU m(float var0, float var1);

   public static native float V(float var0, float var1);

   public static native TU I(TU var0, TU var1);

   public static native TU x(double var0, double var2);

   public static native double V(mz var0, mz var1, TU var2);

   public static double L(SI var0) {
      long var1 = a ^ 40065070232229L;
      return a<"û">(
         TU.S(a<"û">(var0, -6600122430681328692L, var1)),
         a<"Ø">(a<"û">(a<"ò">(-6600300073027271364L, var1), -6601646928796058848L, var1), -6601099621370783382L, var1),
         -6600907648604964184L,
         var1
      );
   }

   public static native double t(TU var0, SI var1);

   public static native boolean Q(SI var0, SI var1);

   public static native mz G(float var0, float var1);

   public static native float m(float var0);

   public static native float[] E(float var0, float var1);

   public static native @Nullable TU E(SI var0);

   public static native double T(mz var0);

   public static native void C(Object var0, mz var1);

   public static native void A(Object var0, TU var1);

   public static native TU q(mz var0);

   public static native TU Z(mz var0, mz var1);

   static {
      Loader.initClass(F7.class);
      _3298779591314d172492125862082d0d();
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

   private static native void _3298779591314d172492125862082d0d();
}
