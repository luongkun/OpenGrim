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

public class ua extends xC {
   private final bZ j;
   private final ri G;
   private final ri n;
   private final ri h;
   private final b0 c;
   private static long a;
   private static long[] b;
   private static ConcurrentMap d;
   private static Map f;
   private static Object[] g;
   private static String[] k;

   public ua() {
      long var1 = a ^ 24101732309503L;
      super(eu.B(70, false, zO.z));
      this.j = new bZ(
         this,
         b<"n">(
            new int[]{
               77,
               111,
               100,
               101
            },
            -3961744471405581787L,
            var1
         )
      );
      bZ var10003 = this.j;
      this.G = new ri(var10003, "All Items");
      var10003 = this.j;
      this.n = new ri(var10003, "Only Weapons");
      var10003 = this.j;
      this.h = new ri(var10003, "Specified Slots");
      this.c = new b0(
         this,
         b<"n">(
            new int[]{
               83,
               108,
               111,
               116,
               115
            },
            -3961744471405581787L,
            var1
         )
      );
   }

   @EventHandler
   public native void E(Yy var1);

   static {
      Loader.initClass(ua.class);
      _907a6bf89ac49199f2352943591eb2bd();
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

   private static native void _907a6bf89ac49199f2352943591eb2bd();
}
