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
      int[] var10004 = new int[b<"p">(20074, 4658072779119106241L ^ var1)];
      var10004[0] = b<"p">(11799, 2163011464702228670L ^ var1);
      var10004[1] = b<"p">(3518, 8439995802408114963L ^ var1);
      var10004[2] = b<"p">(3518, 8439995802408114963L ^ var1);
      var10004[3] = b<"p">(15915, 597033348940556441L ^ var1);
      var10004[4] = b<"p">(30782, 8300275267795398299L ^ var1);
      var10004[5] = b<"p">(14804, 5484646217791663995L ^ var1);
      var10004[b<"p">(25771, 5322248858233025041L ^ var1)] = b<"p">(21353, 2975511232583435738L ^ var1);
      var10004[b<"p">(32704, 5410575214467295572L ^ var1)] = b<"p">(12733, 6339832271461148441L ^ var1);
      var10004[b<"p">(9793, 2450350489765245161L ^ var1)] = b<"p">(4119, 3432079501672531625L ^ var1);
      var10004[b<"p">(29791, 449205182517945075L ^ var1)] = b<"p">(6513, 4188493374162620391L ^ var1);
      var10004[b<"p">(23706, 3297944671525276206L ^ var1)] = b<"p">(17586, 8708669368656859650L ^ var1);
      this.v = new bZ(this, c<"ø">(var10004, -3618928312617223872L, var1));
      this.u = new ri(
         this.v,
         c<"ø">(
            new int[]{
               b<"p">(11799, 2163011464702228670L ^ var1),
               b<"p">(21306, 7759574818090321325L ^ var1),
               b<"p">(3518, 8439995802408114963L ^ var1),
               b<"p">(4119, 3432079501672531625L ^ var1)
            },
            -3618928312617223872L,
            var1
         )
      );
      bZ var10003 = this.v;
      var10004 = new int[b<"p">(25771, 5322248858233025041L ^ var1)];
      var10004[0] = b<"p">(12733, 6339832271461148441L ^ var1);
      var10004[1] = b<"p">(15915, 597033348940556441L ^ var1);
      var10004[2] = b<"p">(9181, 5092003223122998643L ^ var1);
      var10004[3] = b<"p">(21306, 7759574818090321325L ^ var1);
      var10004[4] = b<"p">(15915, 597033348940556441L ^ var1);
      var10004[5] = b<"p">(31734, 5956396671126187350L ^ var1);
      this.l = new ri(var10003, c<"ø">(var10004, -3618928312617223872L, var1));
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
                              b<"p">(13751, 6624971269749564168L ^ var1),
                              b<"p">(15915, 597033348940556441L ^ var1),
                              b<"p">(9181, 5092003223122998643L ^ var1),
                              b<"p">(265, 3382768174418450330L ^ var1),
                              b<"p">(17586, 8708669368656859650L ^ var1)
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
         a<"f">(475, 7203975838427680281L ^ var1),
         -3616275956578530671L,
         var1
      );
      var10004 = new int[b<"p">(28532, 601357389512260045L ^ var1)];
      var10004[0] = b<"p">(4278, 2140755439715042839L ^ var1);
      var10004[1] = b<"p">(31609, 5592644965122026945L ^ var1);
      var10004[2] = b<"p">(25762, 7519044569237205525L ^ var1);
      var10004[3] = b<"p">(15915, 597033348940556441L ^ var1);
      var10004[4] = b<"p">(9136, 5254862237266605338L ^ var1);
      var10004[5] = b<"p">(31734, 5956396671126187350L ^ var1);
      var10004[b<"p">(25771, 5322248858233025041L ^ var1)] = b<"p">(17586, 8708669368656859650L ^ var1);
      var10004[b<"p">(32704, 5410575214467295572L ^ var1)] = b<"p">(21353, 2975511232583435738L ^ var1);
      var10004[b<"p">(9793, 2450350489765245161L ^ var1)] = b<"p">(12733, 6339832271461148441L ^ var1);
      var10004[b<"p">(29791, 449205182517945075L ^ var1)] = b<"p">(4119, 3432079501672531625L ^ var1);
      var10004[b<"p">(23706, 3297944671525276206L ^ var1)] = b<"p">(6513, 4188493374162620391L ^ var1);
      var10004[b<"p">(20074, 4658072779119106241L ^ var1)] = b<"p">(17586, 8708669368656859650L ^ var1);
      this.A = c<"ç">(new bZ(this, c<"ø">(var10004, -3618928312617223872L, var1)), 1, -3612600545267986081L, var1);
      var10003 = this.A;
      var10004 = new int[b<"p">(25771, 5322248858233025041L ^ var1)];
      var10004[0] = b<"p">(30391, 4476966955641970698L ^ var1);
      var10004[1] = b<"p">(31609, 5592644965122026945L ^ var1);
      var10004[2] = b<"p">(9181, 5092003223122998643L ^ var1);
      var10004[3] = b<"p">(265, 3382768174418450330L ^ var1);
      var10004[4] = b<"p">(31734, 5956396671126187350L ^ var1);
      var10004[5] = b<"p">(17586, 8708669368656859650L ^ var1);
      this.N = new ri(var10003, c<"ø">(var10004, -3618928312617223872L, var1));
      this.j = new ri(
         this.A,
         c<"ø">(
            new int[]{
               b<"p">(30391, 4476966955641970698L ^ var1),
               b<"p">(3518, 8439995802408114963L ^ var1),
               b<"p">(21306, 7759574818090321325L ^ var1),
               b<"p">(9181, 5092003223122998643L ^ var1)
            },
            -3618928312617223872L,
            var1
         )
      );
      this.p = new ri(
         this.A,
         c<"ø">(
            new int[]{
               b<"p">(30391, 4476966955641970698L ^ var1),
               b<"p">(13366, 4814155171472761508L ^ var1),
               b<"p">(15915, 597033348940556441L ^ var1),
               b<"p">(1622, 5877841250335740131L ^ var1)
            },
            -3618928312617223872L,
            var1
         )
      );
      var10004 = new int[b<"p">(20074, 4658072779119106241L ^ var1)];
      var10004[0] = b<"p">(30391, 4476966955641970698L ^ var1);
      var10004[1] = b<"p">(3518, 8439995802408114963L ^ var1);
      var10004[2] = b<"p">(21306, 7759574818090321325L ^ var1);
      var10004[3] = b<"p">(9181, 5092003223122998643L ^ var1);
      var10004[4] = b<"p">(21353, 2975511232583435738L ^ var1);
      var10004[5] = b<"p">(32695, 2867839614372489506L ^ var1);
      var10004[b<"p">(25771, 5322248858233025041L ^ var1)] = b<"p">(11994, 8471891169299527782L ^ var1);
      var10004[b<"p">(32704, 5410575214467295572L ^ var1)] = b<"p">(15915, 597033348940556441L ^ var1);
      var10004[b<"p">(9793, 2450350489765245161L ^ var1)] = b<"p">(9181, 5092003223122998643L ^ var1);
      var10004[b<"p">(29791, 449205182517945075L ^ var1)] = b<"p">(30782, 8300275267795398299L ^ var1);
      var10004[b<"p">(23706, 3297944671525276206L ^ var1)] = b<"p">(17586, 8708669368656859650L ^ var1);
      this.S = c<"ç">(
         c<"ç">(
            c<"ç">(
               c<"ç">(c<"ç">(new bN(this, c<"ø">(var10004, -3618928312617223872L, var1)), 1.0, -3613432218005718362L, var1), 1.0, -3612925689305994406L, var1),
               100.0,
               -3613046368611106963L,
               var1
            ),
            100.0,
            -3615360521612970023L,
            var1
         ),
         a<"f">(4395, 5411771615647309546L ^ var1),
         -3615951304799678084L,
         var1
      );
      var10004 = new int[b<"p">(9793, 2450350489765245161L ^ var1)];
      var10004[0] = b<"p">(30391, 4476966955641970698L ^ var1);
      var10004[1] = b<"p">(13366, 4814155171472761508L ^ var1);
      var10004[2] = b<"p">(15915, 597033348940556441L ^ var1);
      var10004[3] = b<"p">(1622, 5877841250335740131L ^ var1);
      var10004[4] = b<"p">(21353, 2975511232583435738L ^ var1);
      var10004[5] = b<"p">(32695, 2867839614372489506L ^ var1);
      var10004[b<"p">(25771, 5322248858233025041L ^ var1)] = b<"p">(2241, 415905015293664890L ^ var1);
      var10004[b<"p">(32704, 5410575214467295572L ^ var1)] = b<"p">(30391, 4476966955641970698L ^ var1);
      this.w = c<"ç">(
         c<"ç">(
            c<"ç">(
               c<"ç">(c<"ç">(new bJ(this, c<"ø">(var10004, -3618928312617223872L, var1)), 1.0, -3612095700774338783L, var1), 1.0, -3615689344954786107L, var1),
               20.0,
               -3613565572754858732L,
               var1
            ),
            4.0,
            6.0,
            -3612277561484817795L,
            var1
         ),
         a<"f">(23058, 166245172098815442L ^ var1),
         -3616275956578530671L,
         var1
      );
      var10004 = new int[b<"p">(28532, 601357389512260045L ^ var1)];
      var10004[0] = b<"p">(31487, 8173174170467576910L ^ var1);
      var10004[1] = b<"p">(265, 3382768174418450330L ^ var1);
      var10004[2] = b<"p">(9181, 5092003223122998643L ^ var1);
      var10004[3] = b<"p">(4119, 3432079501672531625L ^ var1);
      var10004[4] = b<"p">(25073, 6745260214421829462L ^ var1);
      var10004[5] = b<"p">(17586, 8708669368656859650L ^ var1);
      var10004[b<"p">(25771, 5322248858233025041L ^ var1)] = b<"p">(21353, 2975511232583435738L ^ var1);
      var10004[b<"p">(32704, 5410575214467295572L ^ var1)] = b<"p">(27663, 6209828108806437545L ^ var1);
      var10004[b<"p">(9793, 2450350489765245161L ^ var1)] = b<"p">(15915, 597033348940556441L ^ var1);
      var10004[b<"p">(29791, 449205182517945075L ^ var1)] = b<"p">(31734, 5956396671126187350L ^ var1);
      var10004[b<"p">(23706, 3297944671525276206L ^ var1)] = b<"p">(31734, 5956396671126187350L ^ var1);
      var10004[b<"p">(20074, 4658072779119106241L ^ var1)] = b<"p">(25762, 7519044569237205525L ^ var1);
      this.O = (AQ)c<"ç">(new AQ(this, c<"ø">(var10004, -3618928312617223872L, var1)), false, -3612204990998896766L, var1);
      var10004 = new int[b<"p">(16860, 7360123575802107775L ^ var1)];
      var10004[0] = b<"p">(30391, 4476966955641970698L ^ var1);
      var10004[1] = b<"p">(31609, 5592644965122026945L ^ var1);
      var10004[2] = b<"p">(1622, 5877841250335740131L ^ var1);
      var10004[3] = b<"p">(21306, 7759574818090321325L ^ var1);
      var10004[4] = b<"p">(31734, 5956396671126187350L ^ var1);
      var10004[5] = b<"p">(15915, 597033348940556441L ^ var1);
      var10004[b<"p">(25771, 5322248858233025041L ^ var1)] = b<"p">(3518, 8439995802408114963L ^ var1);
      var10004[b<"p">(32704, 5410575214467295572L ^ var1)] = b<"p">(17586, 8708669368656859650L ^ var1);
      var10004[b<"p">(9793, 2450350489765245161L ^ var1)] = b<"p">(21353, 2975511232583435738L ^ var1);
      var10004[b<"p">(29791, 449205182517945075L ^ var1)] = b<"p">(12733, 6339832271461148441L ^ var1);
      var10004[b<"p">(23706, 3297944671525276206L ^ var1)] = b<"p">(4119, 3432079501672531625L ^ var1);
      var10004[b<"p">(20074, 4658072779119106241L ^ var1)] = b<"p">(21306, 7759574818090321325L ^ var1);
      var10004[b<"p">(28532, 601357389512260045L ^ var1)] = b<"p">(25762, 7519044569237205525L ^ var1);
      var10004[b<"p">(23223, 6214023551048092693L ^ var1)] = b<"p">(17586, 8708669368656859650L ^ var1);
      this.z = (AQ)c<"ç">(new AQ(this, c<"ø">(var10004, -3618928312617223872L, var1)), false, -3612204990998896766L, var1);
      var10004 = new int[b<"p">(16860, 7360123575802107775L ^ var1)];
      var10004[0] = b<"p">(31487, 8173174170467576910L ^ var1);
      var10004[1] = b<"p">(265, 3382768174418450330L ^ var1);
      var10004[2] = b<"p">(9181, 5092003223122998643L ^ var1);
      var10004[3] = b<"p">(4119, 3432079501672531625L ^ var1);
      var10004[4] = b<"p">(25073, 6745260214421829462L ^ var1);
      var10004[5] = b<"p">(17586, 8708669368656859650L ^ var1);
      var10004[b<"p">(25771, 5322248858233025041L ^ var1)] = b<"p">(21353, 2975511232583435738L ^ var1);
      var10004[b<"p">(32704, 5410575214467295572L ^ var1)] = b<"p">(32631, 3907507432012917185L ^ var1);
      var10004[b<"p">(9793, 2450350489765245161L ^ var1)] = b<"p">(25073, 6745260214421829462L ^ var1);
      var10004[b<"p">(29791, 449205182517945075L ^ var1)] = b<"p">(31609, 5592644965122026945L ^ var1);
      var10004[b<"p">(23706, 3297944671525276206L ^ var1)] = b<"p">(17586, 8708669368656859650L ^ var1);
      var10004[b<"p">(20074, 4658072779119106241L ^ var1)] = b<"p">(9181, 5092003223122998643L ^ var1);
      var10004[b<"p">(28532, 601357389512260045L ^ var1)] = b<"p">(6513, 4188493374162620391L ^ var1);
      var10004[b<"p">(23223, 6214023551048092693L ^ var1)] = b<"p">(25762, 7519044569237205525L ^ var1);
      this.I = (AQ)c<"ç">(new AQ(this, c<"ø">(var10004, -3618928312617223872L, var1)), true, -3612204990998896766L, var1);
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
