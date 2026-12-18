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
import lombok.Generated;
import native.Loader;

public class hs extends xC {
   private final bE n;
   private final R4 r;
   private final AQ E;
   private final AC X;
   private final aZ s;
   private boolean g;
   private zD l;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] h;

   public hs() {
      long var1 = a ^ 63042729689358L;
      super(eu.B(148, false, zO.c));
      this.n = b<"q">(new bE(this, "Activation Key"), b<"Ð">(-5456384553285463594L, var1), -5458348164477912717L, var1);
      this.r = new R4(this);
      this.E = new AQ(this, "Check Cooldown");
      this.X = new AC(this, false, true);
      this.s = b<"Ò">(-5456530303693438724L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void U(Yr var1);

   @EventHandler
   public native void y(Yh var1);

   @EventHandler
   public native void G(Y5 var1);

   private native boolean c(Object[] var1);

   private native boolean j(Object[] var1);

   private native void Y(Object[] var1);

   private native void F(Object[] var1);

   private native void z(Object[] var1);

   private native void I(Object[] var1);

   @Generated
   public native bE g();

   @Generated
   public native R4 r();

   @Generated
   public native AQ J();

   @Generated
   public native AC c();

   @Generated
   public native aZ W();

   @Generated
   public native boolean m();

   @Generated
   public native zD e();

   static {
      Loader.initClass(hs.class);
      _2eecf6f31f9031d32b9176e35b976297();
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

   private static native void _2eecf6f31f9031d32b9176e35b976297();
}
