package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import lombok.Generated;
import native.Loader;

public class yk {
   private final oV h;
   private final long q;
   private final long z;
   private final CF0 w;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public yk(oV var1, long var2, CF0 var4) {
      long var5 = a ^ 109561030071242L;
      super();
      a<"A">(-2080748379261777512L, var5);
      this.h = var1;
      this.q = var2;
      this.w = var4;

      try {
         this.z = mw.g();
         if (a<"A">(-2081149313577570261L, var5)) {
            a<"A">(new String[4], -2080896528799039087L, var5);
         }
      } catch (Pl var8) {
         throw a<"A">(var8, -2080704188562581896L, var5);
      }
   }

   public native boolean i(Tc var1);

   private native boolean P(Object[] var1);

   @Generated
   public native oV G();

   @Generated
   public native long Q();

   @Generated
   public native long O();

   @Generated
   public native CF0 D();

   static {
      Loader.initClass(yk.class);
      _af4908401576fc79a47470a3470fa8f8();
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

   private static native void _af4908401576fc79a47470a3470fa8f8();
}
