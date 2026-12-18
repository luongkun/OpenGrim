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

public class hY extends xC {
   private final bJ O;
   private final AC S;
   private final AQ v;
   private final bE q;
   private final bA Z;
   private final bZ J;
   private final ri a;
   private final ri G;
   private final ri z;
   private final Aw L;
   private final aZ R;
   private boolean u;
   private boolean b;
   private boolean n;
   private zD d;
   private int o;
   private static int[] N;
   private static long c;
   private static String f;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map j;
   private static Object[] k;
   private static String[] l;

   public hY() {
      long var1 = c ^ 88907447454316L;
      super(eu.B(29, false, zO.c));
      this.O = b<"a">(
         b<"a">(
            b<"a">(
               b<"a">(b<"a">(new bJ(this, "Place Delay"), 1.0, 3448894045418922664L, var1), 0.0, 3446983860392915518L, var1),
               20.0,
               3449279162612926036L,
               var1
            ),
            0.0,
            0.0,
            3445822077398463464L,
            var1
         ),
         f,
         3445416593279902850L,
         var1
      );
      this.S = new AC(this, false, true);
      this.v = (AQ)b<"a">(new AQ(this, "Simulate Mouse"), false, 3445613835989719957L, var1);
      this.q = b<"a">(new bE(this, "Activation Key"), b<"R">(3446814292990085405L, var1), 3445363493993718547L, var1);
      this.Z = b<"a">(
         b<"a">(new bA(this, "Work With Items"), CFi.Z, 3448221032439235164L, var1),
         new CNc[]{b<"R">(3446877753588903474L, var1)},
         3446025928558446407L,
         var1
      );
      this.J = b<"a">(new bZ(this, "Limit Crystal"), 2, 3448949234501927205L, var1);
      bZ var10003 = this.J;
      this.a = new ri(var10003, "Single");
      var10003 = this.J;
      this.G = new ri(var10003, "Double");
      var10003 = this.J;
      this.z = new ri(var10003, "Infinite");
      this.L = new Aw(this);
      this.R = b<"ä">(3446300932553209757L, var1);
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @EventHandler
   public native void S(Y5 var1);

   @EventHandler
   public native void W(Yy var1);

   public native boolean N();

   public native void c();

   private native boolean d(Object[] var1);

   private native void E(Object[] var1);

   public static native void a(int[] var0);

   public static int[] M() {
      return N;
   }

   static {
      Loader.initClass(hY.class);
      _f0e5daef31840c2c629b1e9b6f725682();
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

   private static native void _f0e5daef31840c2c629b1e9b6f725682();
}
