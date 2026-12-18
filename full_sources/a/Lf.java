package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public record Lf(M3 oD, CNb As, lz Z6, mK GQ, boolean LO, boolean Ls) {
   public static Lf A;
   public static Lf T;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public Lf(M3 oD, CNb As, lz Z6, mK GQ, boolean LO, boolean Ls) {
      long var7 = a ^ 95425072019085L;
      super();
      oD = oD == null ? a<"Å">(-6940376523269733296L, var7) : oD;
      As = As == null ? CNb.b : As;
      Z6 = GQ == null ? Z6 : a<"z">(GQ, -6940410950756985347L, var7);
      this.oD = oD;
      this.As = As;
      this.Z6 = Z6;
      this.GQ = GQ;
      this.LO = LO;
      this.Ls = Ls;
   }

   public static native RK s(M3 var0);

   public static native RK S();

   public native lz Z6();

   public native wX t();

   public native Lf y(M3 var1);

   public native Lf Z(lz var1);

   public native Lf d(mK var1);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native M3 oD();

   public native CNb As();

   public native mK GQ();

   public native boolean LO();

   public native boolean Ls();

   static {
      Loader.initClass(Lf.class);
      _a39c60313d152045535c0c36fc143fe8();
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

   private static native void _a39c60313d152045535c0c36fc143fe8();
}
