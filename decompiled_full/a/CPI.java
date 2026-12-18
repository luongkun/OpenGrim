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

public class CPI {
   private final AQ l;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public CPI(xr var1) {
      long var2 = a ^ 7160352494894L;
      super();
      int[] var10004 = new int[a<"p">(13076, 668348530114613652L ^ var2)];
      var10004[0] = a<"p">(26127, 3873928941882705040L ^ var2);
      var10004[1] = a<"p">(10957, 3331588290622834782L ^ var2);
      var10004[2] = a<"p">(1405, 2934800975325521918L ^ var2);
      var10004[3] = a<"p">(1405, 2934800975325521918L ^ var2);
      var10004[4] = a<"p">(20278, 2806500751824367018L ^ var2);
      var10004[5] = a<"p">(13734, 2994757978713118512L ^ var2);
      var10004[a<"p">(15451, 7042200590948982484L ^ var2)] = a<"p">(12290, 1132053900628218506L ^ var2);
      var10004[a<"p">(15121, 7514561849962748316L ^ var2)] = a<"p">(10519, 1604666045015673733L ^ var2);
      var10004[a<"p">(22706, 2296237133176289827L ^ var2)] = a<"p">(30405, 8363680583583765589L ^ var2);
      var10004[a<"p">(18045, 6075508701195150565L ^ var2)] = a<"p">(31098, 2610418660748205043L ^ var2);
      var10004[a<"p">(2768, 1022093797827078225L ^ var2)] = a<"p">(29411, 1742597130964701281L ^ var2);
      var10004[a<"p">(22427, 7778734580446278924L ^ var2)] = a<"p">(29411, 1742597130964701281L ^ var2);
      var10004[a<"p">(26228, 5583111285382317289L ^ var2)] = a<"p">(7879, 3816327417190186059L ^ var2);
      var10004[a<"p">(10007, 5831820957619733890L ^ var2)] = a<"p">(11619, 3255560838299602937L ^ var2);
      var10004[a<"p">(378, 1472673374397031408L ^ var2)] = a<"p">(26918, 6049891502399491007L ^ var2);
      var10004[a<"p">(31738, 4780214559763634529L ^ var2)] = a<"p">(22159, 4449452594660553732L ^ var2);
      var10004[a<"p">(6739, 2969953076296186077L ^ var2)] = a<"p">(10957, 3331588290622834782L ^ var2);
      var10004[a<"p">(5628, 2791162497638037352L ^ var2)] = a<"p">(13734, 2994757978713118512L ^ var2);
      var10004[a<"p">(31611, 570134678212778469L ^ var2)] = a<"p">(11619, 3255560838299602937L ^ var2);
      this.l = (AQ)b<"ü">(
         (AQ)b<"ü">(new AQ(var1, b<"G">(var10004, -7109621287327036318L, var2)), true, -7109726214781293730L, var2),
         b<"W">(-7109647421557069569L, var2),
         -7109928434789781356L,
         var2
      );
   }

   native void r(Object[] var1);

   native boolean n(Object[] var1);

   native void A(Object[] var1);

   static {
      Loader.initClass(CPI.class);
      _05aad2266e3e3de3bc4412735c7b49ca();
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

   private static native void _05aad2266e3e3de3bc4412735c7b49ca();
}
