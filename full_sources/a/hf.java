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

public class hf extends xC {
   private final bA b;
   private final AC l;
   private final NJ z;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public hf() {
      long var1 = a ^ 139132219315994L;
      super(eu.B(128, false, zO.c));
      this.b = b<"Â">(
         b<"Â">(new bA(this, "Allowed Items"), CFi.Z, 4298561849757786077L, var1),
         new CNc[]{b<"Ó">(4304308786022191993L, var1), b<"Ó">(4296733767863707078L, var1)},
         4298496149568783457L,
         var1
      );
      this.l = new AC(this, false, false);
      this.z = new NJ(this);
   }

   @Override
   public native void W();

   @EventHandler
   public native void G(Y4 var1);

   @EventHandler
   public native void v(YF var1);

   @EventHandler
   public native void L(JT var1);

   private native C01 B(Object[] var1);

   private native C01 f(Object[] var1);

   private native float n(Object[] var1);

   @Generated
   public native bA z();

   @Generated
   public native AC C();

   @Generated
   public native NJ x();

   static {
      Loader.initClass(hf.class);
      _567fc79d58142e0a1defc4cdbb2e3f05();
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

   private static native void _567fc79d58142e0a1defc4cdbb2e3f05();
}
