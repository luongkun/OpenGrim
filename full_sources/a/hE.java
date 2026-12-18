package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class hE extends xC {
   private final bZ v;
   private final ri u;
   private final ri l;
   private final AC Z;
   private final bJ L;
   private final bZ A;
   private final ri N;
   private final ri j;
   private final ri p;
   private final bN S;
   private final bJ w;
   private final AQ O;
   private final AQ z;
   private final AQ I;
   private final Aw g;
   private @Nullable CEs V;
   private final dp q;
   private final Set<CEs> c;
   private static long a;
   private static String[] b;
   private static ConcurrentMap d;
   private static Map f;
   private static long[] h;
   private static ConcurrentMap k;
   private static Map n;
   private static long o;
   private static Object[] r;
   private static String[] s;

   public hE() {
      long var1 = a ^ 92820875193867L;
      super(eu.B(3, false, zO.c));
      this.v = new bZ(this, "Attack Mode");
      this.u = new ri(
         this.v,
         c<"ø">(
            new int[]{
               65,
               117,
               116,
               111
            },
            -3618928312617223872L,
            var1
         )
      );
      bZ var10003 = this.v;
      this.l = new ri(var10003, "Manual");
      this.Z = new AC(this, true, true);
      this.L = c<"ç">(
         c<"ç">(
            c<"ç">(
               c<"ç">(
                  c<"ç">(
                     new bJ(
                        this,
                        c<"ø">(
                           new int[]{
                              82,
                              97,
                              110,
                              103,
                              101
                           },
                           -3618928312617223872L,
                           var1
                        )
                     ),
                     0.1,
                     -3612095700774338783L,
                     var1
                  ),
                  1.0,
                  -3615689344954786107L,
                  var1
               ),
               6.0,
               -3613565572754858732L,
               var1
            ),
            2.5,
            3.0,
            -3612277561484817795L,
            var1
         ),
         " blocks",
         -3616275956578530671L,
         var1
      );
      this.A = c<"ç">(new bZ(this, "Disable Mode"), 1, -3612600545267986081L, var1);
      var10003 = this.A;
      this.N = new ri(var10003, "Single");
      this.j = new ri(
         this.A,
         c<"ø">(
            new int[]{
               83,
               116,
               117,
               110
            },
            -3618928312617223872L,
            var1
         )
      );
      this.p = new ri(
         this.A,
         c<"ø">(
            new int[]{
               83,
               112,
               97,
               109
            },
            -3618928312617223872L,
            var1
         )
      );
      this.S = c<"ç">(
         c<"ç">(
            c<"ç">(
               c<"ç">(c<"ç">(new bN(this, "Stun Chance"), 1.0, -3613432218005718362L, var1), 1.0, -3612925689305994406L, var1),
               100.0,
               -3613046368611106963L,
               var1
            ),
            100.0,
            -3615360521612970023L,
            var1
         ),
         " %",
         -3615951304799678084L,
         var1
      );
      this.w = c<"ç">(
         c<"ç">(
            c<"ç">(
               c<"ç">(c<"ç">(new bJ(this, "Spam CPS"), 1.0, -3612095700774338783L, var1), 1.0, -3615689344954786107L, var1),
               20.0,
               -3613565572754858732L,
               var1
            ),
            4.0,
            6.0,
            -3612277561484817795L,
            var1
         ),
         " cps",
         -3616275956578530671L,
         var1
      );
      this.O = (AQ)c<"ç">(new AQ(this, "Ignore Walls"), false, -3612204990998896766L, var1);
      this.z = (AQ)c<"ç">(new AQ(this, "Simulate Mouse"), false, -3612204990998896766L, var1);
      this.I = (AQ)c<"ç">(new AQ(this, "Ignore Friends"), true, -3612204990998896766L, var1);
      this.g = new Aw(this);
      this.q = new dp();
      this.c = new HashSet<>();
      c<"ç">(this.S, this.j::P, -3618817288677824618L, var1);
      c<"ç">(this.w, this.p::P, -3614809228545264338L, var1);
      c<"ç">(this.Z, this.u::P, -3615859305517141691L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void C(Yr var1);

   @EventHandler
   public native void V(JT var1);

   @EventHandler
   public native void n(Jb var1);

   @EventHandler
   public native void f(Y5 var1);

   private native boolean P(Object[] var1);

   private native @Nullable CEs H(Object @Nullable [] var1);

   private native boolean X(Object[] var1);

   private native void B(Object[] var1);

   private native void G(Object[] var1);

   private native boolean F(Object[] var1);

   static {
      Loader.initClass(hE.class);
      _0997c4ebd21d6aab128ea2e708e3c771();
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

   private static native void _0997c4ebd21d6aab128ea2e708e3c771();
}
