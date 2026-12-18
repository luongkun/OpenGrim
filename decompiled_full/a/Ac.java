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

public record Ac(mz pD, int wF, int wp, int wP, double HS) {
   private static long a;
   private static Object[] b;
   private static String[] c;

   public Ac(mz pD, int wF, int wp, int wP, double HS) {
      Objects.requireNonNull(pD, null);
      if (wF < 0) {
         throw new IllegalArgumentException((String)null);
      }

      if (!(HS > 0.0)) {
         throw new IllegalArgumentException((String)null);
      }

      this.pD = pD;
      this.wF = wF;
      this.wp = wp;
      this.wP = wP;
      this.HS = HS;
   }

   public native int w7();

   public native int wC();

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native mz pD();

   public native int wF();

   public native int wp();

   public native int wP();

   public native double HS();

   static {
      Loader.initClass(Ac.class);
      _826dbffcb713dc70718b1a679e6784d8();
   }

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

   private static native void _826dbffcb713dc70718b1a679e6784d8();
}
