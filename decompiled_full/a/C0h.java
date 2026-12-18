package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import native.Loader;

public class C0h implements ST {
   private final t4 u;
   private final wH d = new wH();
   private static long a;
   private static Object[] b;
   private static String[] c;

   public C0h(t4 var1) {
      this.u = Objects.requireNonNull(var1, null);
   }

   @Override
   public native mz A();

   @Override
   public native wX j();

   @Override
   public native boolean B();

   @Override
   public native int t();

   @Override
   public native boolean L();

   @Override
   public native double a();

   @Override
   public native boolean r(CNH var1);

   @Override
   public native boolean F(CNH var1);

   @Override
   public native int M(CNH var1);

   @Override
   public native int n();

   @Override
   public native Ow t();

   @Override
   public native boolean A(Pg var1);

   @Override
   public native boolean k(wX var1);

   static {
      Loader.initClass(C0h.class);
      _889530ec177e4d74f42bf72bf0b68ae4();
   }

   private static native Pl a(Pl var0);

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

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _889530ec177e4d74f42bf72bf0b68ae4();
}
