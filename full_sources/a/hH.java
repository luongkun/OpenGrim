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

public class hH extends xC {
   private final bZ r;
   private final ri s;
   private final ri n;
   private final ri f;
   private final AQ z;
   private final bJ F;
   private final bJ X;
   private final bN d;
   private boolean S;
   private boolean b;
   private long N;
   private static long a;
   private static String c;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map j;
   private static long k;
   private static Object[] l;
   private static String[] o;

   public hH() {
      long var1 = a ^ 63737718715537L;
      super(eu.B(13, false, zO.c));
      this.r = new bZ(
         this,
         b<"ê">(
            new int[]{
               77,
               111,
               100,
               101
            },
            -5947083265858808468L,
            var1
         )
      );
      this.s = new ri(
         this.r,
         b<"ê">(
            new int[]{
               87,
               84,
               97,
               112
            },
            -5947083265858808468L,
            var1
         )
      );
      this.n = new ri(
         this.r,
         b<"ê">(
            new int[]{
               83,
               84,
               97,
               112
            },
            -5947083265858808468L,
            var1
         )
      );
      bZ var10003 = this.r;
      this.f = new ri(var10003, "SneakTap");
      this.z = (AQ)b<"r">(new AQ(this, "Only On Ground"), false, -5947287112555654890L, var1);
      this.F = b<"r">(
         b<"r">(
            b<"r">(
               b<"r">(b<"r">(new bJ(this, "Tap Start"), 5.0, -5948122130207158048L, var1), 0.0, -5948542242865689468L, var1),
               1000.0,
               -5950344385259529061L,
               var1
            ),
            120.0,
            120.0,
            -5947506063538502175L,
            var1
         ),
         c,
         -5949131136671890010L,
         var1
      );
      this.X = b<"r">(
         b<"r">(
            b<"r">(
               b<"r">(b<"r">(new bJ(this, "Tap Stop"), 5.0, -5948122130207158048L, var1), 1.0, -5948542242865689468L, var1),
               1000.0,
               -5950344385259529061L,
               var1
            ),
            450.0,
            450.0,
            -5947506063538502175L,
            var1
         ),
         c,
         -5949131136671890010L,
         var1
      );
      this.d = b<"r">(
         b<"r">(
            b<"r">(
               b<"r">(b<"r">(new bN(this, "Tap Delay"), 10.0, -5950261318618771956L, var1), 0.0, -5949929941431978861L, var1),
               2500.0,
               -5948258592207861837L,
               var1
            ),
            0.0,
            -5948880034044588342L,
            var1
         ),
         c,
         -5947248605717262245L,
         var1
      );
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @EventHandler
   public native void x(JL var1);

   private native void l(Object[] var1);

   @EventHandler
   public native void y(Yh var1);

   static {
      Loader.initClass(hH.class);
      _20377d094c74c60d371668c3fb3704b9();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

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

   private static native void _20377d094c74c60d371668c3fb3704b9();
}
