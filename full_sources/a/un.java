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

public class un extends xC {
   private final bN z;
   private static long a;
   private static String b;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] h;

   public un() {
      long var1 = a ^ 84619915282647L;
      super(eu.B(57, false, zO.z));
      this.z = b<"¥">(
         b<"¥">(
            b<"¥">(
               b<"¥">(b<"¥">(new bN(this, "Destroy Delay"), 1.0, -2219831354407929003L, var1), 0.0, -2219565223361641474L, var1),
               10.0,
               -2219967759740806830L,
               var1
            ),
            0.0,
            -2220254623768554585L,
            var1
         ),
         b,
         -2219625339149055444L,
         var1
      );
   }

   @EventHandler
   public native void o(Y5 var1);

   static {
      Loader.initClass(un.class);
      _6f9c5f283c81062597e1cb2f33646627();
   }

   private static native Pl a(Pl var0);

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

   private static native void _6f9c5f283c81062597e1cb2f33646627();
}
