package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import native.Loader;

public class CN_ implements tb<List<vh>> {
   private final CJS A;
   private final CQ<List<vh>> D;
   private static long a;
   private static Object[] b;
   private static String[] c;

   public CN_(CJS var1, CQ<List<vh>> var2) {
      long var3 = a ^ 119981583212869L;
      a<"Õ">(-3629519870706566060L, var3);
      super();
      this.A = Objects.requireNonNull(var1, null);

      try {
         this.D = Objects.requireNonNull(var2, null);
         if (!a<"Õ">(-3629587127350137864L, var3)) {
            a<"Õ">("pL3cR", -3629457601414481432L, var3);
         }
      } catch (Pl var6) {
         throw a<"Õ">(var6, -3629637248794672251L, var3);
      }
   }

   public native List<vh> E(y8 var1);

   public native void E(M var1, List<vh> var2);

   @Override
   public native void X();

   @Override
   public native boolean d();

   static {
      Loader.initClass(CN_.class);
      _bbfd4646fca776dc6acfaa64eecfa48b();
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

   private static native void _bbfd4646fca776dc6acfaa64eecfa48b();
}
