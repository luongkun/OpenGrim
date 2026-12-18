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

public class xQ extends xC {
   private final bN L;
   private final bu J;
   private final rR N;
   private final rR S;
   private final rR j;
   private final rR R;
   private final rR F;
   private final AQ a;
   private final AQ O;
   private final bF v;
   private final AQ q;
   private final bE M;
   private final AQ s;
   private static long b;
   private static String[] c;
   private static ConcurrentMap d;
   private static Map f;
   private static long[] g;
   private static ConcurrentMap h;
   private static Map k;
   private static Object[] l;
   private static String[] n;

   public xQ() {
      long var1 = b ^ 131010897488006L;
      super(eu.B(2, false, zO.c));
      this.L = c<"N">(
         c<"N">(
            c<"N">(
               c<"N">(c<"N">(new bN(this, "Distance"), 1.0, 1266172071859541429L, var1), 1.0, 1266924811219128067L, var1),
               100.0,
               1266120303679327792L,
               var1
            ),
            16.0,
            1265989602578204524L,
            var1
         ),
         " blocks",
         1264442138974796474L,
         var1
      );
      this.J = new bu(this, "Logout From");
      bu var10003 = this.J;
      this.N = c<"N">(new rR(var10003, "Pearls"), 1266646173897541822L, var1);
      var10003 = this.J;
      this.S = c<"N">(new rR(var10003, "Snowballs"), 1266646173897541822L, var1);
      var10003 = this.J;
      this.j = c<"N">(new rR(var10003, "Arrows"), 1266646173897541822L, var1);
      var10003 = this.J;
      this.R = c<"N">(new rR(var10003, "Fish Rods"), 1266646173897541822L, var1);
      var10003 = this.J;
      this.F = c<"N">(new rR(var10003, "Potions"), 1266646173897541822L, var1);
      this.a = (AQ)c<"N">(new AQ(this, "Ignore Friends"), true, 1264919314341171530L, var1);
      this.O = (AQ)c<"N">(new AQ(this, "Invisible"), false, 1264919314341171530L, var1);
      this.v = (bF)c<"N">(
         c<"N">(new bF(this, "Disconnect Message"), 32, 1265207727102937568L, var1),
         "Disconnected",
         1264201069356473273L,
         var1
      );
      this.q = (AQ)c<"N">(new AQ(this, "Logout on Key"), false, 1264919314341171530L, var1);
      this.M = c<"N">(new bE(this, "Logout Key"), c<"Ö">(1264707884443521593L, var1), 1265276691085476584L, var1);
      this.s = (AQ)c<"N">(new AQ(this, "Disable On Logout"), false, 1264919314341171530L, var1);
      c<"N">(this.M, this.q::f, 1267094912593376720L, var1);
   }

   @EventHandler
   public native void j(Y5 var1);

   @EventHandler
   public native void W(Yh var1);

   private native boolean z(long var1, ff var3);

   private native void J(Object[] var1);

   static {
      Loader.initClass(xQ.class);
      _9c69e2092fec896c028592350f69af94();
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

   private static native void _9c69e2092fec896c028592350f69af94();
}
