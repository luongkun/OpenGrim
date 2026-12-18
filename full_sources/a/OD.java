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

public class OD {
   private final bZ m;
   private final ri t;
   private final ri J;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public OD(xr var1, boolean var2) {
      long var3 = a ^ 121340133213266L;
      String[] var10000 = b<"l">(8352714133216851880L, var3);
      super();
      String[] var5 = var10000;

      bZ var10001;
      byte var10002;
      label30: {
         label29: {
            try {
               var8 = this;
               var10001 = new bZ(
                  var1,
                  b<"l">(
                     new int[]{
                        83,
                        116,
                        121,
                        108,
                        101
                     },
                     8352911053959028136L,
                     var3
                  )
               );
               var10002 = var2;
               if (var5 == null) {
                  break label30;
               }

               if (var2 != 0) {
                  break label29;
               }
            } catch (Pl var7) {
               throw b<"l">(var7, 8353023137926840714L, var3);
            }

            var10002 = 1;
            break label30;
         }

         var10002 = 0;
      }

      try {
         var8.m = b<"Ò">(var10001, var10002, 8352829451432087966L, var3);
         bZ var10003 = this.m;
         this.t = new ri(var10003, "Connected");
         var10003 = this.m;
         this.J = new ri(var10003, "Disconnected");
         if (b<"l">(8352530546066366891L, var3)) {
            b<"l">(new String[3], 8353206583003722058L, var3);
         }
      } catch (Pl var6) {
         throw b<"l">(var6, 8353023137926840714L, var3);
      }
   }

   public void Q(ci var1) {
      long var2 = a ^ 18562512445432L;
      b<"Ò">(var1, b<"Ò">(this.t, 2900628295622767827L, var2), 2900356970930732343L, var2);
   }

   static {
      Loader.initClass(OD.class);
      _cfd90f9576cc2f5d6c8b49eb8d63dd5e();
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

   private static native void _cfd90f9576cc2f5d6c8b49eb8d63dd5e();
}
