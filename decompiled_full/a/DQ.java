package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.BooleanSupplier;
import native.Loader;

public class DQ implements C_ {
   private final BooleanSupplier d;
   private final long K;
   private long a;
   private static long b;
   private static long c;
   private static Object[] e;
   private static String[] f;

   public DQ(BooleanSupplier var1, long var2) {
      long var4 = b ^ 53562400592153L;
      super();
      this.a = c;
      this.d = var1;
      this.K = Math.max(0L, var2);
   }

   @Override
   public native cL w(mN var1);

   @Override
   public native C_ Y();

   static {
      Loader.initClass(DQ.class);
      _06ca0436b06199179477aa7973ee12ee();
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

   private static native void _06ca0436b06199179477aa7973ee12ee();
}
