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

public class uq extends xC {
   private final bN V;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public uq() {
      long var1 = a ^ 14019678051290L;
      super(eu.B(35, false, zO.P));
      this.V = b<"T">(
         b<"T">(
            b<"T">(
               b<"T">(
                  new bN(
                     this,
                     b<"Y">(
                        new int[]{
                           83,
                           112,
                           101,
                           101,
                           100
                        },
                        6312755301006887566L,
                        var1
                     )
                  ),
                  0.05,
                  6310903044180794745L,
                  var1
               ),
               0.25,
               6311665059341208483L,
               var1
            ),
            2.0,
            6311131127536463156L,
            var1
         ),
         0.25,
         6312501976278506021L,
         var1
      );
   }

   @EventHandler
   public native void p(Y5 var1);

   static {
      Loader.initClass(uq.class);
      _30d3460c6acfe9d9410382f725d97a35();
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

   private static native void _30d3460c6acfe9d9410382f725d97a35();
}
