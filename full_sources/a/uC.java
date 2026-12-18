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
      super(eu.B(77, false, zO.z));
      this.O = (AQ)b<"ú">(new AQ(this, "Client"), true, 1514632957073988653L, var1);
      this.A = (AQ)b<"ú">(
         new AQ(
            this,
            b<"ñ">(
               new int[]{
                  66,
                  111,
                  116,
                  104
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
