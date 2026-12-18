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

public class ul extends xC {
   private final bu A;
   private final rR Z;
   private final rR p;
   private final AQ c;
   private Rp R;
   private float v;
   private static long a;
   private static long[] b;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public ul() {
      long var1 = a ^ 99182190989956L;
      super(eu.B(130, false, zO.z));
      this.A = new bu(this, "Work With");
      bu var10003 = this.A;
      this.Z = new rR(var10003, "Auto Trap");
      var10003 = this.A;
      this.p = new rR(var10003, "Auto Web");
      this.c = (AQ)b<"Ù">(new AQ(this, "Ignore Walls"), true, 5514527641016678855L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void O(Y4 var1);

   @EventHandler
   public native void y(Y5 var1);

   private native void C(Object[] var1);

   @EventHandler
   public native void o(Yt var1);

   private native void N(Object[] var1);

   private native void B(Object[] var1);

   private native void S(Object[] var1);

   @Generated
   public native bu N();

   @Generated
   public native rR J();

   @Generated
   public native rR g();

   @Generated
   public native AQ p();

   @Generated
   public native Rp d();

   @Generated
   public native float S();

   static {
      Loader.initClass(ul.class);
      _eaf7d3066a6ce7015f6a72b479998f8f();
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

   private static native void _eaf7d3066a6ce7015f6a72b479998f8f();
}
