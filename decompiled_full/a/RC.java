package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import native.Loader;

class RC extends RV {
   private final b0 k;
   private final AQ U;
   private static long a;
   private static long[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static Object[] l;
   private static String[] m;

   private RC(long var1, jW var3) {
      var1 = a ^ var1;
      super(var3);
      int[] var10003 = new int[b<"p">(282, 180130259856560542L ^ var1)];
      var10003[0] = b<"p">(18645, 8816079218394191964L ^ var1);
      var10003[1] = b<"p">(724, 9048143323821675103L ^ var1);
      var10003[2] = b<"p">(30476, 556986706292074369L ^ var1);
      var10003[3] = b<"p">(29915, 1946615398367716419L ^ var1);
      var10003[4] = b<"p">(20410, 8855912463547981613L ^ var1);
      var10003[5] = b<"p">(9957, 6069013010033948258L ^ var1);
      var10003[b<"p">(4831, 5938117176175297121L ^ var1)] = b<"p">(18474, 2214798408527861944L ^ var1);
      var10003[b<"p">(10785, 4199633626183219886L ^ var1)] = b<"p">(30476, 556986706292074369L ^ var1);
      var10003[b<"p">(4892, 2219306730365813658L ^ var1)] = b<"p">(9957, 6069013010033948258L ^ var1);
      var10003[b<"p">(15117, 489100628934405010L ^ var1)] = b<"p">(17505, 6624746021151003883L ^ var1);
      var10003[b<"p">(7937, 7933344874654535555L ^ var1)] = b<"p">(30237, 3747020477271598733L ^ var1);
      var10003[b<"p">(4382, 6470723582981931408L ^ var1)] = b<"p">(24690, 1581948262128611556L ^ var1);
      var10003[b<"p">(5140, 2770694898610963594L ^ var1)] = b<"p">(5426, 4298381757551609263L ^ var1);
      var10003[b<"p">(12426, 5909167943148052507L ^ var1)] = b<"p">(724, 9048143323821675103L ^ var1);
      var10003[b<"p">(28881, 4247782400967663724L ^ var1)] = b<"p">(724, 9048143323821675103L ^ var1);
      b0 var10001 = new b0(d<"M">(var10003, 8407797303433310870L, var1));
      int[] var10002 = new int[b<"p">(15117, 489100628934405010L ^ var1)];
      var10002[0] = 0;
      var10002[1] = 1;
      var10002[2] = 2;
      var10002[3] = 3;
      var10002[4] = 4;
      var10002[5] = 5;
      var10002[b<"p">(4831, 5938117176175297121L ^ var1)] = b<"p">(4831, 5938117176175297121L ^ var1);
      var10002[b<"p">(10785, 4199633626183219886L ^ var1)] = b<"p">(10785, 4199633626183219886L ^ var1);
      var10002[b<"p">(4892, 2219306730365813658L ^ var1)] = b<"p">(4892, 2219306730365813658L ^ var1);
      this.k = d<"Ú">(var10001, var10002, 8407670485867856779L, var1);
      var10003 = new int[b<"p">(2049, 8577949845412223117L ^ var1)];
      var10003[0] = b<"p">(17505, 6624746021151003883L ^ var1);
      var10003[1] = b<"p">(30237, 3747020477271598733L ^ var1);
      var10003[2] = b<"p">(1959, 6879049475039565630L ^ var1);
      var10003[3] = b<"p">(724, 9048143323821675103L ^ var1);
      var10003[4] = b<"p">(6310, 9082428445576693806L ^ var1);
      var10003[5] = b<"p">(23628, 8898334037317209328L ^ var1);
      var10003[b<"p">(4831, 5938117176175297121L ^ var1)] = b<"p">(30237, 3747020477271598733L ^ var1);
      var10003[b<"p">(10785, 4199633626183219886L ^ var1)] = b<"p">(9957, 6069013010033948258L ^ var1);
      var10003[b<"p">(4892, 2219306730365813658L ^ var1)] = b<"p">(6749, 2311292578709277383L ^ var1);
      var10003[b<"p">(15117, 489100628934405010L ^ var1)] = b<"p">(7215, 9053269229171117243L ^ var1);
      var10003[b<"p">(7937, 7933344874654535555L ^ var1)] = b<"p">(19298, 1704757192269323262L ^ var1);
      var10003[b<"p">(4382, 6470723582981931408L ^ var1)] = b<"p">(19298, 1704757192269323262L ^ var1);
      var10003[b<"p">(5140, 2770694898610963594L ^ var1)] = b<"p">(30237, 3747020477271598733L ^ var1);
      var10003[b<"p">(12426, 5909167943148052507L ^ var1)] = b<"p">(26415, 8993732841157064622L ^ var1);
      var10003[b<"p">(28881, 4247782400967663724L ^ var1)] = b<"p">(29915, 1946615398367716419L ^ var1);
      var10003[b<"p">(282, 180130259856560542L ^ var1)] = b<"p">(9957, 6069013010033948258L ^ var1);
      var10003[b<"p">(17613, 648800244521227342L ^ var1)] = b<"p">(17000, 2749699918950486760L ^ var1);
      var10003[b<"p">(14004, 6412300029756319279L ^ var1)] = b<"p">(29915, 1946615398367716419L ^ var1);
      var10003[b<"p">(9870, 6713141846189192731L ^ var1)] = b<"p">(30237, 3747020477271598733L ^ var1);
      var10003[b<"p">(1982, 1781048159178266427L ^ var1)] = b<"p">(25775, 1173375608349094972L ^ var1);
      this.U = new AQ(d<"M">(var10003, 8407797303433310870L, var1));
   }

   @Override
   public native List<AY> U();

   @Generated
   public native b0 s();

   @Generated
   public native AQ Q();

   static {
      Loader.initClass(RC.class);
      _4cd689c7839166be6668e5b9079b644f();
   }

   private static native int b(int var0, long var1);

   private static native int b(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

   private static native int e(long var0, long var2);

   private static native void b();

   private static native Class f(long var0, long var2);

   private static native Field c(Class var0, String var1, Class var2);

   private static native Field d(Class var0, String var1, Class var2);

   private static native Field g(long var0, long var2);

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method h(long var0, long var2);

   private static native MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite d(Lookup var0, String var1, MethodType var2);

   private static native void _4cd689c7839166be6668e5b9079b644f();
}
