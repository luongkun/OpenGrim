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

public class ut extends xC {
   private final AQ I;
   private final bJ O;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public ut() {
      long var1 = a ^ 101130838502343L;
      super(eu.B(52, false, zO.P));
      this.I = (AQ)b<"Â">(new AQ(this, "Only If W Pressed"), false, -2045916672465303698L, var1);
      this.O = b<"Â">(
         b<"Â">(
            b<"Â">(b<"Â">(new bJ(this, "Edge Distance"), 0.001, -2047137356605866212L, var1), 0.001, -2046532444056827586L, var1),
            0.1,
            -2045989581421156783L,
            var1
         ),
         0.001,
         0.001,
         -2046359797148973324L,
         var1
      );
   }

   @EventHandler
   public native void Y(YC var1);

   private native boolean V(Object[] var1);

   static {
      Loader.initClass(ut.class);
      _0e97aaca372fa50b3b09e8b6c2f527f9();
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

   private static native void _0e97aaca372fa50b3b09e8b6c2f527f9();
}
