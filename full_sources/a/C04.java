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

class C04 implements C_ {
   private long W;
   private long i;
   final jW val$selectedItem;
   final xC val$owner;
   final xI this$0;
   private static long a;
   private static long b;
   private static Object[] c;
   private static String[] d;

   C04(xI var1, long var2, jW var4, xC var5) {
      var2 = a ^ var2;
      this.val$selectedItem = var4;
      this.val$owner = var5;
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.W = b;
   }

   @Override
   public native cL w(mN var1);

   static {
      Loader.initClass(C04.class);
      _ac7aecb6fc357f4d5d9ceefb8bde4536();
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

   private static native void _ac7aecb6fc357f4d5d9ceefb8bde4536();
}
