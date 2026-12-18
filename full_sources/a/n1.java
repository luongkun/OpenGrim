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

public class n1 {
   private final bZ Y;
   private final bN g;
   private final AU h;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] i;

   public n1(xr var1) {
      long var2 = a ^ 120366819083702L;
      super();
      this.Y = new bZ("Sound Type");
      this.g = b<"ô">(
         b<"ô">(
            b<"ô">(
               b<"ô">(b<"ô">(new bN("Sound Volume"), 1.0, -6093397027247576496L, var2), 0.0, -6097528626485829164L, var2),
               100.0,
               -6093649701273953211L,
               var2
            ),
            30.0,
            -6093982476370609991L,
            var2
         ),
         b,
         -6093845052806276495L,
         var2
      );
      bZ var10002 = this.Y;
      new ri(var10002, "Normal");
      var10002 = this.Y;
      new ri(var10002, "Bubble");
      this.h = (AU)b<"ô">(
         b<"ô">(
            b<"ô">(new AU(var1, "Client Sounds"), true, -6093466476029465513L, var2),
            new AY[]{this.Y, this.g},
            -6094379816957624776L,
            var2
         ),
         b<"h">(-6094249896931087827L, var2),
         -6097510696688009870L,
         var2
      );
   }

   native void D(Object[] var1);

   native boolean r(Object[] var1);

   native void s(Object[] var1);

   native zl F(Object[] var1);

   native void v(Object[] var1);

   native float U(Object[] var1);

   native void c(Object[] var1);

   static {
      Loader.initClass(n1.class);
      _cad9c618cc944e6bfca0371ae7667a7e();
   }

   private static native String a(byte[] var0);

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

   private static native void _cad9c618cc944e6bfca0371ae7667a7e();
}
