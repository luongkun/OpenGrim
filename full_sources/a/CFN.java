package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.EnumSet;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class CFN {
   private final EnumSet<CEb> L;
   private int Q;
   private lo H;
   private int U;
   private boolean R;
   private xF j;
   private Object I;
   private static AY[] K;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   private CFN(long var1, EnumSet var3) {
      var1 = a ^ var1;
      super();
      this.Q = a<"a">(15922, 6446520326232331704L ^ var1);
      this.H = lo.K;
      this.U = a<"a">(28936, 1423250526722595459L ^ var1);
      this.L = var3;
   }

   public native CFN f(int var1);

   public native CFN E();

   public native CFN V(lo var1);

   public native CFN J(int var1);

   public native CFN V();

   public native CFN u(xF var1);

   public native CFN w(Object var1);

   public native tY Y();

   public static void U(AY[] var0) {
      K = var0;
   }

   public static AY[] I() {
      return K;
   }

   static {
      Loader.initClass(CFN.class);
      _dff4cfb31a3fa3774fdd5b1784386d06();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _dff4cfb31a3fa3774fdd5b1784386d06();
}
