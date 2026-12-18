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

public class u8 extends xC {
   private final AQ O;
   private final AQ h;
   private final bN M;
   private final bN w;
   private final bN j;
   private final AQ A;
   private final bN o;
   private final AQ k;
   private final aZ d;
   private final aZ L;
   private final aZ N;
   private boolean E;
   private boolean R;
   private int p;
   private static long a;
   private static String[] b;
   private static ConcurrentMap c;
   private static Map f;
   private static long[] g;
   private static ConcurrentMap l;
   private static Map n;
   private static long q;
   private static Object[] r;
   private static String[] s;

   public u8() {
      long var1 = a ^ 27103542593349L;
      super(eu.B(66, false, zO.z));
      this.O = (AQ)c<"Ú">(new AQ(this, "Anti Break"), false, -5652719682719709711L, var1);
      this.h = (AQ)c<"Ú">(new AQ(this, "Auto Cast"), false, -5652719682719709711L, var1);
      this.M = c<"Ú">(
         c<"Ú">(
            c<"Ú">(
               c<"Ú">(c<"Ú">(new bN(this, "Recast Delay"), 50.0, -5652535632418260131L, var1), 0.0, -5652189058745391593L, var1),
               5000.0,
               -5651511181191438440L,
               var1
            ),
            750.0,
            -5653226280348154865L,
            var1
         ),
         " ms",
         -5653653206931349854L,
         var1
      );
      this.w = c<"Ú">(
         c<"Ú">(
            c<"Ú">(
               c<"Ú">(c<"Ú">(new bN(this, "Catch Delay"), 50.0, -5652535632418260131L, var1), 0.0, -5652189058745391593L, var1),
               3000.0,
               -5651511181191438440L,
               var1
            ),
            250.0,
            -5653226280348154865L,
            var1
         ),
         " ms",
         -5653653206931349854L,
         var1
      );
      this.j = c<"Ú">(
         c<"Ú">(
            c<"Ú">(
               c<"Ú">(c<"Ú">(new bN(this, "Throw Delay"), 50.0, -5652535632418260131L, var1), 0.0, -5652189058745391593L, var1),
               3000.0,
               -5651511181191438440L,
               var1
            ),
            250.0,
            -5653226280348154865L,
            var1
         ),
         " ms",
         -5653653206931349854L,
         var1
      );
      this.A = (AQ)c<"Ú">(new AQ(this, "Splash Detection Range"), false, -5652719682719709711L, var1);
      this.o = c<"Ú">(
         c<"Ú">(
            c<"Ú">(
               c<"Ú">(c<"Ú">(new bN(this, "Splash Detection "), 0.1, -5652535632418260131L, var1), 0.0, -5652189058745391593L, var1),
               10.0,
               -5651511181191438440L,
               var1
            ),
            5.0,
            -5653226280348154865L,
            var1
         ),
         " blocks",
         -5653653206931349854L,
         var1
      );
      this.k = (AQ)c<"Ú">(new AQ(this, "Cancel In Screens"), true, -5652719682719709711L, var1);
      this.d = c<"ú">(-5652650245606983569L, var1);
      this.L = c<"ú">(-5652789003514392548L, var1);
      this.N = c<"ú">(-5652789003514392548L, var1);
      c<"Ú">(this.O, this.h::f, -5651665463355694043L, var1);
      c<"Ú">(this.M, this.h::f, -5651340246323538767L, var1);
      c<"Ú">(this.o, this.A::f, -5651340246323538767L, var1);
   }

   @Override
   public native void R();

   @EventHandler
   public native void y(YI var1);

   @EventHandler
   public native void B(Y5 var1);

   @EventHandler
   public native void C(Yb var1);

   static {
      Loader.initClass(u8.class);
      _c6749d87f9a679b8bd25a362827ebfe6();
   }

   private static native Pl a(Pl var0);

   private static native String a(byte[] var0);

   private static native String a(int var0, long var1);

   private static native String a(int var0, long var1, String var3, int var4, long var5);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int b(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite b(Lookup var0, String var1, MethodType var2);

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

   private static native CallSite c(Lookup var0, String var1, MethodType var2);

   private static native void _c6749d87f9a679b8bd25a362827ebfe6();
}
