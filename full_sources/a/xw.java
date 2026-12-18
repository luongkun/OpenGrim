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

public class xw extends xk {
   private final bJ u;
   private static long a;
   private static String b;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map i;
   private static Object[] l;
   private static String[] n;

   public xw() {
      long var1 = a ^ 51730717356913L;
      super(
         N9.N(
            new int[]{
               87,
               97,
               105,
               116
            }
         )
      );
      this.u = d<"ø">(
         d<"ø">(
            d<"ø">(
               d<"ø">(d<"ø">(new bJ(this, "Duration"), 0.0, 2211260656618920568L, var1), 5000.0, 2211049713073920791L, var1),
               10.0,
               2210368933988144570L,
               var1
            ),
            50.0,
            100.0,
            2210762239241754013L,
            var1
         ),
         b,
         2210822264060303807L,
         var1
      );
   }

   @Override
   public native C_ t(xC var1);

   @Generated
   public native bJ I();

   static {
      Loader.initClass(xw.class);
      _2658ab19a2384833877cd90ee9ddc1bc();
   }

   private static native String a(byte[] var0);

   private static native int b(int var0, long var1);

   private static native int b(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int i(long var0, long var2);

   private static native void b();

   private static native Class j(long var0, long var2);

   private static native Field e(Class var0, String var1, Class var2);

   private static native Field f(Class var0, String var1, Class var2);

   private static native Field k(long var0, long var2);

   private static native Method e(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method f(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method l(long var0, long var2);

   private static native MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _2658ab19a2384833877cd90ee9ddc1bc();
}
