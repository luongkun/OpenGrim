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

class zV implements C_ {
   private long w;
   final M3 val$hand;
   final CNb val$swing;
   private static long a;
   private static long b;
   private static Object[] c;
   private static String[] d;

   zV(char var1, short var2, xU var3, int var4, M3 var5, CNb var6) {
      long var7 = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ a;
      this.val$hand = var5;
      this.val$swing = var6;
      Objects.requireNonNull(var3);
      super();
      this.w = b;
   }

   @Override
   public native cL w(mN var1);

   static {
      Loader.initClass(zV.class);
      _7d98e4c6fe13407c75c001e61440e940();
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

   private static native void _7d98e4c6fe13407c75c001e61440e940();
}
