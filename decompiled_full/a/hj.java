package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import native.Loader;

public class hj extends xC {
   private final aZ U;
   private static long a;
   private static long b;
   private static long c;
   private static Object[] d;
   private static String[] f;

   public hj() {
      long var1 = a ^ 91419380665130L;
      super(eu.B((int)b, false, zO.P).A(false));
      this.U = a<"ô">(1256657946690883115L, var1);
   }

   @EventHandler
   public native void j(Yr var1);

   @EventHandler
   public native void c(JV var1);

   @EventHandler
   public native void b(YE var1);

   static {
      Loader.initClass(hj.class);
      _8844098cedff58f300ce67ad23330c3d();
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

   private static native void _8844098cedff58f300ce67ad23330c3d();
}
