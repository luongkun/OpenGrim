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
      super(eu.B(a<"n">(31593, 6271832549841941564L ^ var1), false, zO.c));
      int[] var10004 = new int[a<"n">(7315, 797475989841761227L ^ var1)];
      var10004[0] = a<"n">(5480, 5172758835940809261L ^ var1);
      var10004[1] = a<"n">(28959, 563011835385462371L ^ var1);
      var10004[2] = a<"n">(29498, 5287823954877430872L ^ var1);
      var10004[3] = a<"n">(13941, 8464848974786918719L ^ var1);
      var10004[4] = a<"n">(26692, 793778554441672507L ^ var1);
      var10004[5] = a<"n">(12444, 6195910923405197286L ^ var1);
      var10004[a<"n">(31586, 7776699820895384607L ^ var1)] = a<"n">(20191, 6097930369025769889L ^ var1);
      var10004[a<"n">(29300, 2403484773880020239L ^ var1)] = a<"n">(26692, 793778554441672507L ^ var1);
      var10004[a<"n">(11844, 3958484342405619997L ^ var1)] = a<"n">(28959, 563011835385462371L ^ var1);
      var10004[a<"n">(616, 3776710902095400242L ^ var1)] = a<"n">(29498, 5287823954877430872L ^ var1);
      var10004[a<"n">(21163, 8612146619130453498L ^ var1)] = a<"n">(17410, 2146378898695523136L ^ var1);
      this.O = b<"a">(
         b<"a">(
            b<"a">(
               b<"a">(b<"a">(new bJ(this, b<"ä">(var10004, 3448325805812278524L, var1)), 1.0, 3448894045418922664L, var1), 0.0, 3446983860392915518L, var1),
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
      var10004 = new int[a<"n">(32427, 7528891621197951464L ^ var1)];
      var10004[0] = a<"n">(26014, 1986684539594091242L ^ var1);
      var10004[1] = a<"n">(22760, 6577924726123042728L ^ var1);
      var10004[2] = a<"n">(11646, 1472432588862022153L ^ var1);
      var10004[3] = a<"n">(17798, 546688614283381457L ^ var1);
      var10004[4] = a<"n">(28959, 563011835385462371L ^ var1);
      var10004[5] = a<"n">(29498, 5287823954877430872L ^ var1);
      var10004[a<"n">(31586, 7776699820895384607L ^ var1)] = a<"n">(496, 407764453781720765L ^ var1);
      var10004[a<"n">(29300, 2403484773880020239L ^ var1)] = a<"n">(26692, 793778554441672507L ^ var1);
      var10004[a<"n">(11844, 3958484342405619997L ^ var1)] = a<"n">(12444, 6195910923405197286L ^ var1);
      var10004[a<"n">(616, 3776710902095400242L ^ var1)] = a<"n">(24527, 3097562539820748937L ^ var1);
      var10004[a<"n">(21163, 8612146619130453498L ^ var1)] = a<"n">(16738, 1671915347009342993L ^ var1);
      var10004[a<"n">(7315, 797475989841761227L ^ var1)] = a<"n">(17798, 546688614283381457L ^ var1);
      var10004[a<"n">(28839, 7250826379653365756L ^ var1)] = a<"n">(16963, 8432091835186646322L ^ var1);
      var10004[a<"n">(9275, 151160622951885641L ^ var1)] = a<"n">(26692, 793778554441672507L ^ var1);
      this.v = (AQ)b<"a">(new AQ(this, b<"ä">(var10004, 3448325805812278524L, var1)), false, 3445613835989719957L, var1);
      var10004 = new int[a<"n">(32427, 7528891621197951464L ^ var1)];
      var10004[0] = a<"n">(8956, 5636233498442231214L ^ var1);
      var10004[1] = a<"n">(13941, 8464848974786918719L ^ var1);
      var10004[2] = a<"n">(496, 407764453781720765L ^ var1);
      var10004[3] = a<"n">(22760, 6577924726123042728L ^ var1);
      var10004[4] = a<"n">(31673, 270930591576306929L ^ var1);
      var10004[5] = a<"n">(29498, 5287823954877430872L ^ var1);
      var10004[a<"n">(31586, 7776699820895384607L ^ var1)] = a<"n">(496, 407764453781720765L ^ var1);
      var10004[a<"n">(29300, 2403484773880020239L ^ var1)] = a<"n">(22760, 6577924726123042728L ^ var1);
      var10004[a<"n">(11844, 3958484342405619997L ^ var1)] = a<"n">(16738, 1671915347009342993L ^ var1);
      var10004[a<"n">(616, 3776710902095400242L ^ var1)] = a<"n">(4945, 2682402329200778276L ^ var1);
      var10004[a<"n">(21163, 8612146619130453498L ^ var1)] = a<"n">(12444, 6195910923405197286L ^ var1);
      var10004[a<"n">(7315, 797475989841761227L ^ var1)] = a<"n">(8296, 3460914661984431888L ^ var1);
      var10004[a<"n">(28839, 7250826379653365756L ^ var1)] = a<"n">(26692, 793778554441672507L ^ var1);
      var10004[a<"n">(9275, 151160622951885641L ^ var1)] = a<"n">(17410, 2146378898695523136L ^ var1);
      this.q = b<"a">(new bE(this, b<"ä">(var10004, 3448325805812278524L, var1)), b<"R">(3446814292990085405L, var1), 3445363493993718547L, var1);
      var10004 = new int[a<"n">(6228, 6186218930522380059L ^ var1)];
      var10004[0] = a<"n">(29708, 3514499725869333323L ^ var1);
      var10004[1] = a<"n">(16738, 1671915347009342993L ^ var1);
      var10004[2] = a<"n">(21557, 5326242567682431850L ^ var1);
      var10004[3] = a<"n">(9010, 514832300120501363L ^ var1);
      var10004[4] = a<"n">(12444, 6195910923405197286L ^ var1);
      var10004[5] = a<"n">(29708, 3514499725869333323L ^ var1);
      var10004[a<"n">(31586, 7776699820895384607L ^ var1)] = a<"n">(22760, 6577924726123042728L ^ var1);
      var10004[a<"n">(29300, 2403484773880020239L ^ var1)] = a<"n">(496, 407764453781720765L ^ var1);
      var10004[a<"n">(11844, 3958484342405619997L ^ var1)] = a<"n">(30428, 3379715001356990885L ^ var1);
      var10004[a<"n">(616, 3776710902095400242L ^ var1)] = a<"n">(12444, 6195910923405197286L ^ var1);
      var10004[a<"n">(21163, 8612146619130453498L ^ var1)] = a<"n">(18585, 4837035072479692743L ^ var1);
      var10004[a<"n">(7315, 797475989841761227L ^ var1)] = a<"n">(496, 407764453781720765L ^ var1);
      var10004[a<"n">(28839, 7250826379653365756L ^ var1)] = a<"n">(26692, 793778554441672507L ^ var1);
      var10004[a<"n">(9275, 151160622951885641L ^ var1)] = a<"n">(11646, 1472432588862022153L ^ var1);
      var10004[a<"n">(32427, 7528891621197951464L ^ var1)] = a<"n">(16963, 8432091835186646322L ^ var1);
      this.Z = b<"a">(
         b<"a">(new bA(this, b<"ä">(var10004, 3448325805812278524L, var1)), CFi.Z, 3448221032439235164L, var1),
         new CNc[]{b<"R">(3446877753588903474L, var1)},
         3446025928558446407L,
         var1
      );
      var10004 = new int[a<"n">(9275, 151160622951885641L ^ var1)];
      var10004[0] = a<"n">(24889, 7797570462711852653L ^ var1);
      var10004[1] = a<"n">(22760, 6577924726123042728L ^ var1);
      var10004[2] = a<"n">(11646, 1472432588862022153L ^ var1);
      var10004[3] = a<"n">(22760, 6577924726123042728L ^ var1);
      var10004[4] = a<"n">(496, 407764453781720765L ^ var1);
      var10004[5] = a<"n">(12444, 6195910923405197286L ^ var1);
      var10004[a<"n">(31586, 7776699820895384607L ^ var1)] = a<"n">(28985, 6206602904542592618L ^ var1);
      var10004[a<"n">(29300, 2403484773880020239L ^ var1)] = a<"n">(21557, 5326242567682431850L ^ var1);
      var10004[a<"n">(11844, 3958484342405619997L ^ var1)] = a<"n">(17410, 2146378898695523136L ^ var1);
      var10004[a<"n">(616, 3776710902095400242L ^ var1)] = a<"n">(16963, 8432091835186646322L ^ var1);
      var10004[a<"n">(21163, 8612146619130453498L ^ var1)] = a<"n">(496, 407764453781720765L ^ var1);
      var10004[a<"n">(7315, 797475989841761227L ^ var1)] = a<"n">(29498, 5287823954877430872L ^ var1);
      var10004[a<"n">(28839, 7250826379653365756L ^ var1)] = a<"n">(28959, 563011835385462371L ^ var1);
      this.J = b<"a">(new bZ(this, b<"ä">(var10004, 3448325805812278524L, var1)), 2, 3448949234501927205L, var1);
      bZ var10003 = this.J;
      var10004 = new int[a<"n">(31586, 7776699820895384607L ^ var1)];
      var10004[0] = a<"n">(26014, 1986684539594091242L ^ var1);
      var10004[1] = a<"n">(22760, 6577924726123042728L ^ var1);
      var10004[2] = a<"n">(4945, 2682402329200778276L ^ var1);
      var10004[3] = a<"n">(11175, 891225727742010595L ^ var1);
      var10004[4] = a<"n">(28959, 563011835385462371L ^ var1);
      var10004[5] = a<"n">(26692, 793778554441672507L ^ var1);
      this.a = new ri(var10003, b<"ä">(var10004, 3448325805812278524L, var1));
      var10003 = this.J;
      var10004 = new int[a<"n">(31586, 7776699820895384607L ^ var1)];
      var10004[0] = a<"n">(20191, 6097930369025769889L ^ var1);
      var10004[1] = a<"n">(16738, 1671915347009342993L ^ var1);
      var10004[2] = a<"n">(17798, 546688614283381457L ^ var1);
      var10004[3] = a<"n">(8764, 697095997508873580L ^ var1);
      var10004[4] = a<"n">(28959, 563011835385462371L ^ var1);
      var10004[5] = a<"n">(26692, 793778554441672507L ^ var1);
      this.G = new ri(var10003, b<"ä">(var10004, 3448325805812278524L, var1));
      var10003 = this.J;
      var10004 = new int[a<"n">(11844, 3958484342405619997L ^ var1)];
      var10004[0] = a<"n">(18585, 4837035072479692743L ^ var1);
      var10004[1] = a<"n">(4945, 2682402329200778276L ^ var1);
      var10004[2] = a<"n">(17177, 1383422403442740304L ^ var1);
      var10004[3] = a<"n">(22760, 6577924726123042728L ^ var1);
      var10004[4] = a<"n">(4945, 2682402329200778276L ^ var1);
      var10004[5] = a<"n">(22760, 6577924726123042728L ^ var1);
      var10004[a<"n">(31586, 7776699820895384607L ^ var1)] = a<"n">(496, 407764453781720765L ^ var1);
      var10004[a<"n">(29300, 2403484773880020239L ^ var1)] = a<"n">(26692, 793778554441672507L ^ var1);
      this.z = new ri(var10003, b<"ä">(var10004, 3448325805812278524L, var1));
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
