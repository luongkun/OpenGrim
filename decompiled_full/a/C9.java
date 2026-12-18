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

public class C9 {
   private final AQ h;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public C9(xr var1) {
      long var2 = a ^ 132426495993215L;
      super();
      int[] var10004 = new int[a<"l">(3710, 957964718620432618L ^ var2)];
      var10004[0] = a<"l">(25709, 6738663728473125618L ^ var2);
      var10004[1] = a<"l">(12709, 3330064095062484798L ^ var2);
      var10004[2] = a<"l">(13332, 5533194102661407390L ^ var2);
      var10004[3] = a<"l">(31657, 2968506405788298530L ^ var2);
      var10004[4] = a<"l">(6124, 7618906113085948287L ^ var2);
      var10004[5] = a<"l">(32258, 7920233140181280923L ^ var2);
      var10004[a<"l">(22288, 1161016458857349506L ^ var2)] = a<"l">(9803, 4321975910010187973L ^ var2);
      var10004[a<"l">(17622, 5816783294454862400L ^ var2)] = a<"l">(3573, 4499781758302870397L ^ var2);
      var10004[a<"l">(9298, 5965573676360889027L ^ var2)] = a<"l">(21673, 5816305872115237427L ^ var2);
      var10004[a<"l">(5493, 6152791604044055522L ^ var2)] = a<"l">(31657, 2968506405788298530L ^ var2);
      var10004[a<"l">(1064, 5589524743761449652L ^ var2)] = a<"l">(27718, 638972193138719446L ^ var2);
      var10004[a<"l">(2596, 3834637121851940026L ^ var2)] = a<"l">(12709, 3330064095062484798L ^ var2);
      var10004[a<"l">(18176, 2922549622804681097L ^ var2)] = a<"l">(30778, 9167679639183208098L ^ var2);
      var10004[a<"l">(27476, 1758443575341759937L ^ var2)] = a<"l">(12709, 3330064095062484798L ^ var2);
      var10004[a<"l">(8783, 721470699771458770L ^ var2)] = a<"l">(27718, 638972193138719446L ^ var2);
      var10004[a<"l">(14235, 8567311174683058454L ^ var2)] = a<"l">(19780, 6814829142777338827L ^ var2);
      this.h = (AQ)b<"w">(
         (AQ)b<"w">(new AQ(var1, b<"D">(var10004, 5642940501571011994L, var2)), true, 5642858213013475018L, var2),
         b<"Ç">(5642492441080651713L, var2),
         5642873885446764223L,
         var2
      );
      b<"w">(this.h, this::A, 5642729803183872534L, var2);
   }

   native void A(Object[] var1);

   native boolean J(Object[] var1);

   native void I(Object[] var1);

   public native void A();

   static {
      Loader.initClass(C9.class);
      _ffbb4fe7a23f1252070b69d9208dcb05();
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

   private static native void _ffbb4fe7a23f1252070b69d9208dcb05();
}
