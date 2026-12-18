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

public class UY extends xr {
   private static UY w;
   private final PY I;
   private final C9 W;
   private final CPI B;
   private final nc L;
   private final n1 e;
   private final lm i;
   private final vf v;
   private boolean R;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   private UY(int var1, int var2, int var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long var6 = var4 ^ 75453125821689L;
      long var8 = var4 ^ 98593390371809L;
      long var10 = var4 ^ 99329587606577L;
      long var12 = var4 ^ 4199243595322L;
      long var14 = var4 ^ 18612522668330L;
      long var16 = var4 ^ 76148457581430L;
      long var18 = var4 ^ 65582064281297L;
      super();
      this.v = new vf();
      this.I = new PY(this);
      this.W = new C9(this);
      this.B = new CPI(this);
      this.L = new nc(this);
      this.e = new n1(this);
      this.i = new lm(this);
      this.W.A();
      this.I.j(new Object[]{this::A, var18});
      this.W.A(new Object[]{this::A, var16});
      this.B.r(new Object[]{var6, this::A});
      this.L.n(new Object[]{var14, this::A});
      this.e.D(new Object[]{var8, this::A});
      this.i.M(new Object[]{this::A, var12});
   }

   public static UY l() {
      return w;
   }

   public native void f();

   public native boolean W(fS var1);

   public native iZ O();

   public native boolean x();

   public native zl o();

   public du z() {
      long var1 = a ^ 137383160556075L;
      long var3 = var1 ^ 18105845704695L;
      return this.L.X(new Object[]{var3});
   }

   public native float a();

   public native void R();

   private native void p(long var1);

   private native void A(long var1);

   static {
      Loader.initClass(UY.class);
      _8b76a9d5e47957c418cad840b410a904();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native void _8b76a9d5e47957c418cad840b410a904();
}
