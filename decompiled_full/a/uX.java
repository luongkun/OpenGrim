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

public class uX extends xC {
   private final bN J;
   private static long a;
   private static long[] b;
   private static ConcurrentMap c;
   private static Map d;
   private static Object[] f;
   private static String[] g;

   public uX() {
      long var1 = a ^ 38930421812672L;
      super(eu.B(a<"k">(25813, 637643215410273870L ^ var1), false, zO.P));
      int[] var10004 = new int[a<"k">(3708, 5396266373819725046L ^ var1)];
      var10004[0] = a<"k">(11007, 7368824241916268650L ^ var1);
      var10004[1] = a<"k">(10118, 3377138188344319248L ^ var1);
      var10004[2] = a<"k">(10118, 3377138188344319248L ^ var1);
      var10004[3] = a<"k">(16544, 7472802411924699704L ^ var1);
      var10004[4] = a<"k">(26220, 3405098380183969009L ^ var1);
      var10004[5] = a<"k">(25395, 8790954295178729895L ^ var1);
      var10004[a<"k">(10543, 8873532805336617912L ^ var1)] = a<"k">(19261, 1621718696903094690L ^ var1);
      var10004[a<"k">(8318, 3601833881468099300L ^ var1)] = a<"k">(11885, 4691895869196227836L ^ var1);
      var10004[a<"k">(28625, 1619047843338982733L ^ var1)] = a<"k">(5124, 7691584191747780253L ^ var1);
      var10004[a<"k">(20183, 6635547496923247685L ^ var1)] = a<"k">(2978, 4386926861240922418L ^ var1);
      var10004[a<"k">(18846, 6491420768101053197L ^ var1)] = a<"k">(26393, 8749516697787211143L ^ var1);
      this.J = b<"ì">(
         b<"ì">(
            b<"ì">(b<"ì">(new bN(this, b<"ó">(var10004, -7854630416153510861L, var1)), 0.01, -7854587622448007236L, var1), 1.5, -7855026569401453339L, var1),
            3.0,
            -7855062944498078811L,
            var1
         ),
         1.5,
         -7854771256022170861L,
         var1
      );
   }

   @Generated
   public native bN n();

   static {
      Loader.initClass(uX.class);
      _3b2d50ceef5f48780b85d576f00c62cc();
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

   private static native void _3b2d50ceef5f48780b85d576f00c62cc();
}
