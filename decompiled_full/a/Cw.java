package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class Cw {
   private static int n;
   private final int a;
   private final CF0 w;
   private final LM<CED> Q;
   private final LM<CED> K;
   private final LM<CED> U;
   private boolean L;
   private @Nullable mt I;
   private String R;
   private int D;
   private String x;
   private boolean Z;
   private boolean C;
   private String G;
   private String q;
   private String B;
   private String j;
   private boolean c;
   private String P;
   private boolean v;
   private static int X;
   private static long b;
   private static String[] d;
   private static ConcurrentMap e;
   private static Map f;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map i;
   private static Object[] k;
   private static String[] l;

   Cw(long var1, Uj var3, int var4, CF0 var5) {
      var1 = b ^ var1;
      long var6 = var1 ^ 1272731246303L;
      super();
      this.R = "";
      this.x = "";
      this.G = "";
      this.q = "";
      this.B = "";
      this.j = "";
      this.P = "";
      this.a = var4;
      this.w = var5;
      this.Q = c<"Õ">(var3, b<"f">(31657, 6651027843483131140L ^ var1), 3121157560825029381L, var1);
      this.K = c<"Õ">(var3, b<"f">(31657, 6651027843483131140L ^ var1), 3121157560825029381L, var1);
      this.U = c<"Õ">(var3, b<"f">(31657, 6651027843483131140L ^ var1), 3121157560825029381L, var1);
      this.X(new Object[]{var6});
   }

   native CF0 U(Object[] var1);

   native void Q(Object[] var1);

   native void X(Object[] var1);

   public native int f();

   public native @Nullable mt z();

   public native String h();

   public native boolean h();

   public native boolean w();

   public native int y();

   public native String i();

   public native boolean o();

   public native boolean i();

   public native String b();

   public native String E();

   public native String Z();

   public native boolean V();

   public native String I();

   public native boolean C();

   public native String c();

   public native boolean D();

   public native boolean P();

   public native boolean Q();

   public native LM<CED> r();

   public native LM<CED> V();

   public native LM<CED> I();

   public static void H(int var0) {
      X = var0;
   }

   public static int l() {
      return X;
   }

   public static int L() {
      int var0 = l();
      return var0 == 0 ? 58 : 0;
   }

   static {
      Loader.initClass(Cw.class);
      _cc14c404372abfd4ceccb52991f7668e();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _cc14c404372abfd4ceccb52991f7668e();
}
