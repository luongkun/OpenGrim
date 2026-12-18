package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import native.Loader;

public class Ku {
   final Wc n;
   final NG z;
   final fH M;
   final List<C_> r;
   final long V;
   zD W;
   int t;
   private static long a;
   private static Object[] b;
   private static String[] c;

   Ku(Wc var1, NG var2, long var3, long var5) {
      var5 = a ^ var5;
      super();
      this.n = var1;
      this.z = var2;
      this.M = new fH(a<"ù">(var1, 2363354968870971278L, var5), a<"ù">(var1, 2363102641602646557L, var5));
      a<"õ">(2363331944608813212L, var5);
      this.r = a<"ù">(var1, 2362926601128227440L, var5).stream().map(C_::Y).toList();

      try {
         this.V = var3;
         if (!a<"õ">(2363168608635041975L, var5)) {
            a<"õ">(new int[1], 2363251688892952044L, var5);
         }
      } catch (Pl var8) {
         throw a<"õ">(var8, 2363033440917397478L, var5);
      }
   }

   static {
      Loader.initClass(Ku.class);
      _54eddcf72d4d1990f41566a3c939232a();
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

   private static native void _54eddcf72d4d1990f41566a3c939232a();
}
