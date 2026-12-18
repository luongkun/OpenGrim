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

public class nc {
   private final bZ l;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] e;
   private static String[] f;

   public nc(xr var1) {
      long var2 = a ^ 128862684940263L;
      super();
      int[] var10004 = new int[a<"w">(32553, 1465344918521155597L ^ var2)];
      var10004[0] = a<"w">(22948, 8841932975208740484L ^ var2);
      var10004[1] = a<"w">(24116, 4606296918441898269L ^ var2);
      var10004[2] = a<"w">(17929, 713437178446948655L ^ var2);
      var10004[3] = a<"w">(11389, 2357542051161850696L ^ var2);
      var10004[4] = a<"w">(14451, 3530733421553276746L ^ var2);
      var10004[5] = a<"w">(27234, 7129281133411730774L ^ var2);
      var10004[a<"w">(25949, 5454405528748919405L ^ var2)] = a<"w">(26595, 3663308278126610628L ^ var2);
      var10004[a<"w">(2345, 6564384554944161307L ^ var2)] = a<"w">(26703, 4978723347266963310L ^ var2);
      var10004[a<"w">(6079, 8501204274129500307L ^ var2)] = a<"w">(4739, 4431259337977036205L ^ var2);
      var10004[a<"w">(4215, 798811107331178308L ^ var2)] = a<"w">(30065, 6956822860195437146L ^ var2);
      var10004[a<"w">(27909, 5695740353565688370L ^ var2)] = a<"w">(28253, 202360078129201528L ^ var2);
      var10004[a<"w">(23976, 457865696832795271L ^ var2)] = a<"w">(29817, 209527148094364499L ^ var2);
      var10004[a<"w">(12361, 1253171058949480292L ^ var2)] = a<"w">(24116, 4606296918441898269L ^ var2);
      this.l = (bZ)b<"Ö">(new bZ(var1, b<"µ">(var10004, 658610897173386899L, var2)), b<"r">(658562824987351158L, var2), 658332280616864024L, var2);
      b<"Ö">(
         new ri(
            this.l,
            b<"µ">(
               new int[]{
                  a<"w">(25301, 5293710022408637933L ^ var2),
                  a<"w">(17929, 713437178446948655L ^ var2),
                  a<"w">(11389, 2357542051161850696L ^ var2),
                  a<"w">(30065, 6956822860195437146L ^ var2),
                  a<"w">(24116, 4606296918441898269L ^ var2)
               },
               658610897173386899L,
               var2
            )
         ),
         658682381050447755L,
         var2
      );
      new ri(
         this.l,
         b<"µ">(
            new int[]{a<"w">(1715, 8090040059362929041L ^ var2), a<"w">(17929, 713437178446948655L ^ var2), a<"w">(24620, 6858986211685273348L ^ var2)},
            658610897173386899L,
            var2
         )
      );
      bZ var10002 = this.l;
      int[] var10003 = new int[a<"w">(2345, 6564384554944161307L ^ var2)];
      var10003[0] = a<"w">(5623, 8990558040020286145L ^ var2);
      var10003[1] = a<"w">(17929, 713437178446948655L ^ var2);
      var10003[2] = a<"w">(10125, 5246585121549568188L ^ var2);
      var10003[3] = a<"w">(24116, 4606296918441898269L ^ var2);
      var10003[4] = a<"w">(14451, 3530733421553276746L ^ var2);
      var10003[5] = a<"w">(17929, 713437178446948655L ^ var2);
      var10003[a<"w">(25949, 5454405528748919405L ^ var2)] = a<"w">(29999, 4268394757979904524L ^ var2);
      new ri(var10002, b<"µ">(var10003, 658610897173386899L, var2));
   }

   native void n(Object[] var1);

   native du X(Object[] var1);

   native void l(Object[] var1);

   static {
      Loader.initClass(nc.class);
      _848d94c0dc2807f8a6d5576ad20ca77e();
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

   private static native void _848d94c0dc2807f8a6d5576ad20ca77e();
}
