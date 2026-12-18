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

public class nc {
   private final bZ l;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public nc(xr var1) {
      long var2 = a ^ 128862684940263L;
      super();
      this.l = (bZ)b<"Ö">(new bZ(var1, "Health Source"), b<"r">(658562824987351158L, var2), 658332280616864024L, var2);
      b<"Ö">(
         new ri(
            this.l,
            b<"µ">(
               new int[]{
                  86,
                  97,
                  108,
                  117,
                  101
               },
               658610897173386899L,
               var2
            )
         ),
         658682381050447755L,
         var2
      );
      new ri(
         this.l,
         b<"µ">(
            new int[]{84, 97, 98},
            658610897173386899L,
            var2
         )
      );
      bZ var10002 = this.l;
      new ri(var10002, "Nametag");
   }

   native void n(Object[] var1);

   native du X(Object[] var1);

   native void l(Object[] var1);

   static {
      Loader.initClass(nc.class);
      _848d94c0dc2807f8a6d5576ad20ca77e();
   }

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

   private static native void _848d94c0dc2807f8a6d5576ad20ca77e();
}
