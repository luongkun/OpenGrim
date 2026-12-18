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

public class uC extends xC {
   private final AQ O;
   private final AQ A;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public uC() {
      long var1 = a ^ 21202363784444L;
      super(eu.B(a<"m">(2905, 5795758112519530407L ^ var1), false, zO.z));
      int[] var10004 = new int[a<"m">(21620, 5460244440494962821L ^ var1)];
      var10004[0] = a<"m">(27894, 4698970421263679497L ^ var1);
      var10004[1] = a<"m">(21477, 5162677354072604440L ^ var1);
      var10004[2] = a<"m">(12028, 676691173644141061L ^ var1);
      var10004[3] = a<"m">(16412, 6563697766820408544L ^ var1);
      var10004[4] = a<"m">(22928, 8632222824322430306L ^ var1);
      var10004[5] = a<"m">(4725, 6984645558490513038L ^ var1);
      this.O = (AQ)b<"ú">(new AQ(this, b<"ñ">(var10004, 1514859425267674446L, var1)), true, 1514632957073988653L, var1);
      this.A = (AQ)b<"ú">(
         new AQ(
            this,
            b<"ñ">(
               new int[]{
                  a<"m">(22851, 38461030983595451L ^ var1),
                  a<"m">(15975, 2522015007761437332L ^ var1),
                  a<"m">(4725, 6984645558490513038L ^ var1),
                  a<"m">(28390, 6434925939975701020L ^ var1)
               },
               1514859425267674446L,
               var1
            )
         ),
         false,
         1514632957073988653L,
         var1
      );
   }

   @Generated
   public native AQ Q();

   @Generated
   public native AQ Z();

   static {
      Loader.initClass(uC.class);
      _8680f3e55cb97e8926065a0bf29156a5();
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

   private static native void _8680f3e55cb97e8926065a0bf29156a5();
}
