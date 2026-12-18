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

public class hQ extends xC {
   private final bJ c;
   private final bJ o;
   private final A4 n;
   private final AQ a;
   private final AQ k;
   private final bu h;
   private final rR p;
   private final rR d;
   private final rR N;
   private final rR S;
   private final aZ E;
   private boolean j;
   private boolean X;
   private static long b;
   private static String[] f;
   private static ConcurrentMap g;
   private static Map l;
   private static long[] q;
   private static ConcurrentMap r;
   private static Map s;
   private static Object[] u;
   private static String[] v;

   public hQ() {
      long var1 = b ^ 13634922832929L;
      super(eu.B(b<"h">(25988, 6592034587349053868L ^ var1), false, zO.P));
      int[] var10004 = new int[b<"h">(24312, 7511294636574886603L ^ var1)];
      var10004[0] = b<"h">(16863, 8505343250651502041L ^ var1);
      var10004[1] = b<"h">(11280, 5361115428018698264L ^ var1);
      var10004[2] = b<"h">(27714, 9150191945441409093L ^ var1);
      var10004[3] = b<"h">(13931, 4809011213581460037L ^ var1);
      var10004[4] = b<"h">(4325, 1617118292189054193L ^ var1);
      var10004[5] = b<"h">(31631, 7475832688019173303L ^ var1);
      var10004[b<"h">(17694, 5194030132154978591L ^ var1)] = b<"h">(24220, 1690675288671111819L ^ var1);
      var10004[b<"h">(22012, 8042966215580271049L ^ var1)] = b<"h">(1507, 985601300267012603L ^ var1);
      var10004[b<"h">(16454, 6704707435434038341L ^ var1)] = b<"h">(18335, 8884494186158576552L ^ var1);
      var10004[b<"h">(18342, 1147001834576925592L ^ var1)] = b<"h">(16054, 2042465776628869769L ^ var1);
      var10004[b<"h">(7604, 6445703210666101133L ^ var1)] = b<"h">(21426, 1343188131607726014L ^ var1);
      var10004[b<"h">(10951, 5807028109120126665L ^ var1)] = b<"h">(23324, 503429392810037022L ^ var1);
      var10004[b<"h">(20117, 1644067166920563359L ^ var1)] = b<"h">(13931, 4809011213581460037L ^ var1);
      this.c = c<"Y">(
         c<"Y">(
            c<"Y">(
               c<"Y">(c<"Y">(new bJ(this, c<"Â">(var10004, 1874338267699329813L, var1)), 0.2, 0.2, 1874350837983459723L, var1), 0.0, 1881987704658368981L, var1),
               0.3,
               1881916359730964799L,
               var1
            ),
            0.01,
            1875310848047472439L,
            var1
         ),
         a<"w">(10062, 1994811540064200355L ^ var1),
         1873973207516867144L,
         var1
      );
      var10004 = new int[b<"h">(24312, 7511294636574886603L ^ var1)];
      var10004[0] = b<"h">(6523, 5769145143725624692L ^ var1);
      var10004[1] = b<"h">(21426, 1343188131607726014L ^ var1);
      var10004[2] = b<"h">(1507, 985601300267012603L ^ var1);
      var10004[3] = b<"h">(21426, 1343188131607726014L ^ var1);
      var10004[4] = b<"h">(13931, 4809011213581460037L ^ var1);
      var10004[5] = b<"h">(16054, 2042465776628869769L ^ var1);
      var10004[b<"h">(17694, 5194030132154978591L ^ var1)] = b<"h">(20637, 5664504081433478327L ^ var1);
      var10004[b<"h">(22012, 8042966215580271049L ^ var1)] = b<"h">(4325, 1617118292189054193L ^ var1);
      var10004[b<"h">(16454, 6704707435434038341L ^ var1)] = b<"h">(31631, 7475832688019173303L ^ var1);
      var10004[b<"h">(18342, 1147001834576925592L ^ var1)] = b<"h">(13931, 4809011213581460037L ^ var1);
      var10004[b<"h">(7604, 6445703210666101133L ^ var1)] = b<"h">(25556, 3389817153565095887L ^ var1);
      var10004[b<"h">(10951, 5807028109120126665L ^ var1)] = b<"h">(16054, 2042465776628869769L ^ var1);
      var10004[b<"h">(20117, 1644067166920563359L ^ var1)] = b<"h">(23408, 3091344349517107061L ^ var1);
      this.o = c<"Y">(
         c<"Y">(
            c<"Y">(
               c<"Y">(
                  c<"Y">(new bJ(this, c<"Â">(var10004, 1874338267699329813L, var1)), 50.0, 50.0, 1874350837983459723L, var1), 0.0, 1881987704658368981L, var1
               ),
               250.0,
               1881916359730964799L,
               var1
            ),
            5.0,
            1875310848047472439L,
            var1
         ),
         a<"w">(10302, 6782716569459747282L ^ var1),
         1873973207516867144L,
         var1
      );
      this.n = new A4(this);
      var10004 = new int[b<"h">(24312, 7511294636574886603L ^ var1)];
      var10004[0] = b<"h">(11796, 4086742501983762978L ^ var1);
      var10004[1] = b<"h">(21426, 1343188131607726014L ^ var1);
      var10004[2] = b<"h">(13931, 4809011213581460037L ^ var1);
      var10004[3] = b<"h">(16054, 2042465776628869769L ^ var1);
      var10004[4] = b<"h">(20637, 5664504081433478327L ^ var1);
      var10004[5] = b<"h">(4325, 1617118292189054193L ^ var1);
      var10004[b<"h">(17694, 5194030132154978591L ^ var1)] = b<"h">(12929, 8957633978774464152L ^ var1);
      var10004[b<"h">(22012, 8042966215580271049L ^ var1)] = b<"h">(21426, 1343188131607726014L ^ var1);
      var10004[b<"h">(16454, 6704707435434038341L ^ var1)] = b<"h">(4325, 1617118292189054193L ^ var1);
      var10004[b<"h">(18342, 1147001834576925592L ^ var1)] = b<"h">(18845, 5420412693100715421L ^ var1);
      var10004[b<"h">(7604, 6445703210666101133L ^ var1)] = b<"h">(27742, 785505531563341892L ^ var1);
      var10004[b<"h">(10951, 5807028109120126665L ^ var1)] = b<"h">(17320, 844723079086790586L ^ var1);
      var10004[b<"h">(20117, 1644067166920563359L ^ var1)] = b<"h">(17053, 222277538577897101L ^ var1);
      this.a = new AQ(this, c<"Â">(var10004, 1874338267699329813L, var1));
      var10004 = new int[b<"h">(28858, 48930391657800894L ^ var1)];
      var10004[0] = b<"h">(4699, 7560544273102898807L ^ var1);
      var10004[1] = b<"h">(3909, 4003969177515662184L ^ var1);
      var10004[2] = b<"h">(1490, 5953774058469331424L ^ var1);
      var10004[3] = b<"h">(24220, 1690675288671111819L ^ var1);
      var10004[4] = b<"h">(11280, 5361115428018698264L ^ var1);
      var10004[5] = b<"h">(4325, 1617118292189054193L ^ var1);
      var10004[b<"h">(17694, 5194030132154978591L ^ var1)] = b<"h">(31631, 7475832688019173303L ^ var1);
      var10004[b<"h">(22012, 8042966215580271049L ^ var1)] = b<"h">(1490, 5953774058469331424L ^ var1);
      var10004[b<"h">(16454, 6704707435434038341L ^ var1)] = b<"h">(27742, 785505531563341892L ^ var1);
      var10004[b<"h">(18342, 1147001834576925592L ^ var1)] = b<"h">(10549, 2648557159400619292L ^ var1);
      var10004[b<"h">(7604, 6445703210666101133L ^ var1)] = b<"h">(25556, 3389817153565095887L ^ var1);
      var10004[b<"h">(10951, 5807028109120126665L ^ var1)] = b<"h">(13931, 4809011213581460037L ^ var1);
      var10004[b<"h">(20117, 1644067166920563359L ^ var1)] = b<"h">(4325, 1617118292189054193L ^ var1);
      var10004[b<"h">(24312, 7511294636574886603L ^ var1)] = b<"h">(11796, 4086742501983762978L ^ var1);
      var10004[b<"h">(2564, 2605758310283943481L ^ var1)] = b<"h">(21426, 1343188131607726014L ^ var1);
      var10004[b<"h">(14082, 8854982146866750258L ^ var1)] = b<"h">(13931, 4809011213581460037L ^ var1);
      var10004[b<"h">(15080, 4618617774659645175L ^ var1)] = b<"h">(16054, 2042465776628869769L ^ var1);
      var10004[b<"h">(31860, 9221400188344658026L ^ var1)] = b<"h">(20637, 5664504081433478327L ^ var1);
      var10004[b<"h">(4126, 4229295799050077220L ^ var1)] = b<"h">(24220, 1690675288671111819L ^ var1);
      var10004[b<"h">(5828, 8841911466583229133L ^ var1)] = b<"h">(21426, 1343188131607726014L ^ var1);
      var10004[b<"h">(8307, 6791663977778918466L ^ var1)] = b<"h">(27714, 9150191945441409093L ^ var1);
      this.k = new AQ(this, c<"Â">(var10004, 1874338267699329813L, var1));
      var10004 = new int[b<"h">(24312, 7511294636574886603L ^ var1)];
      var10004[0] = b<"h">(4699, 7560544273102898807L ^ var1);
      var10004[1] = b<"h">(23324, 503429392810037022L ^ var1);
      var10004[2] = b<"h">(18335, 8884494186158576552L ^ var1);
      var10004[3] = b<"h">(24220, 1690675288671111819L ^ var1);
      var10004[4] = b<"h">(3909, 4003969177515662184L ^ var1);
      var10004[5] = b<"h">(16054, 2042465776628869769L ^ var1);
      var10004[b<"h">(17694, 5194030132154978591L ^ var1)] = b<"h">(18335, 8884494186158576552L ^ var1);
      var10004[b<"h">(22012, 8042966215580271049L ^ var1)] = b<"h">(13931, 4809011213581460037L ^ var1);
      var10004[b<"h">(16454, 6704707435434038341L ^ var1)] = b<"h">(4325, 1617118292189054193L ^ var1);
      var10004[b<"h">(18342, 1147001834576925592L ^ var1)] = b<"h">(9007, 7812720174751856418L ^ var1);
      var10004[b<"h">(7604, 6445703210666101133L ^ var1)] = b<"h">(30100, 4231305578615103912L ^ var1);
      var10004[b<"h">(10951, 5807028109120126665L ^ var1)] = b<"h">(13931, 4809011213581460037L ^ var1);
      var10004[b<"h">(20117, 1644067166920563359L ^ var1)] = b<"h">(21426, 1343188131607726014L ^ var1);
      this.h = new bu(this, c<"Â">(var10004, 1874338267699329813L, var1));
      bu var10003 = this.h;
      var10004 = new int[b<"h">(31860, 9221400188344658026L ^ var1)];
      var10004[0] = b<"h">(11796, 4086742501983762978L ^ var1);
      var10004[1] = b<"h">(21426, 1343188131607726014L ^ var1);
      var10004[2] = b<"h">(13931, 4809011213581460037L ^ var1);
      var10004[3] = b<"h">(16054, 2042465776628869769L ^ var1);
      var10004[4] = b<"h">(20637, 5664504081433478327L ^ var1);
      var10004[5] = b<"h">(4325, 1617118292189054193L ^ var1);
      var10004[b<"h">(17694, 5194030132154978591L ^ var1)] = b<"h">(26407, 1910629090709730076L ^ var1);
      var10004[b<"h">(22012, 8042966215580271049L ^ var1)] = b<"h">(13931, 4809011213581460037L ^ var1);
      var10004[b<"h">(16454, 6704707435434038341L ^ var1)] = b<"h">(23408, 3091344349517107061L ^ var1);
      var10004[b<"h">(18342, 1147001834576925592L ^ var1)] = b<"h">(4325, 1617118292189054193L ^ var1);
      var10004[b<"h">(7604, 6445703210666101133L ^ var1)] = b<"h">(18714, 2792046959907364111L ^ var1);
      var10004[b<"h">(10951, 5807028109120126665L ^ var1)] = b<"h">(7781, 4076502946468235850L ^ var1);
      var10004[b<"h">(20117, 1644067166920563359L ^ var1)] = b<"h">(13931, 4809011213581460037L ^ var1);
      var10004[b<"h">(24312, 7511294636574886603L ^ var1)] = b<"h">(1507, 985601300267012603L ^ var1);
      var10004[b<"h">(2564, 2605758310283943481L ^ var1)] = b<"h">(1507, 985601300267012603L ^ var1);
      var10004[b<"h">(14082, 8854982146866750258L ^ var1)] = b<"h">(13931, 4809011213581460037L ^ var1);
      var10004[b<"h">(15080, 4618617774659645175L ^ var1)] = b<"h">(11280, 5361115428018698264L ^ var1);
      this.p = new rR(var10003, c<"Â">(var10004, 1874338267699329813L, var1));
      var10003 = this.h;
      var10004 = new int[b<"h">(2564, 2605758310283943481L ^ var1)];
      var10004[0] = b<"h">(28760, 599797599490270276L ^ var1);
      var10004[1] = b<"h">(1490, 5953774058469331424L ^ var1);
      var10004[2] = b<"h">(25556, 3389817153565095887L ^ var1);
      var10004[3] = b<"h">(11280, 5361115428018698264L ^ var1);
      var10004[4] = b<"h">(24220, 1690675288671111819L ^ var1);
      var10004[5] = b<"h">(21426, 1343188131607726014L ^ var1);
      var10004[b<"h">(17694, 5194030132154978591L ^ var1)] = b<"h">(27714, 9150191945441409093L ^ var1);
      var10004[b<"h">(22012, 8042966215580271049L ^ var1)] = b<"h">(4325, 1617118292189054193L ^ var1);
      var10004[b<"h">(16454, 6704707435434038341L ^ var1)] = b<"h">(28930, 849155956036527379L ^ var1);
      var10004[b<"h">(18342, 1147001834576925592L ^ var1)] = b<"h">(25556, 3389817153565095887L ^ var1);
      var10004[b<"h">(7604, 6445703210666101133L ^ var1)] = b<"h">(1490, 5953774058469331424L ^ var1);
      var10004[b<"h">(10951, 5807028109120126665L ^ var1)] = b<"h">(23324, 503429392810037022L ^ var1);
      var10004[b<"h">(20117, 1644067166920563359L ^ var1)] = b<"h">(20637, 5664504081433478327L ^ var1);
      var10004[b<"h">(24312, 7511294636574886603L ^ var1)] = b<"h">(1507, 985601300267012603L ^ var1);
      this.d = new rR(var10003, c<"Â">(var10004, 1874338267699329813L, var1));
      var10003 = this.h;
      var10004 = new int[b<"h">(20117, 1644067166920563359L ^ var1)];
      var10004[0] = b<"h">(28129, 7666355490018556402L ^ var1);
      var10004[1] = b<"h">(1490, 5953774058469331424L ^ var1);
      var10004[2] = b<"h">(1490, 5953774058469331424L ^ var1);
      var10004[3] = b<"h">(20637, 5664504081433478327L ^ var1);
      var10004[4] = b<"h">(24220, 1690675288671111819L ^ var1);
      var10004[5] = b<"h">(21426, 1343188131607726014L ^ var1);
      var10004[b<"h">(17694, 5194030132154978591L ^ var1)] = b<"h">(27714, 9150191945441409093L ^ var1);
      var10004[b<"h">(22012, 8042966215580271049L ^ var1)] = b<"h">(4325, 1617118292189054193L ^ var1);
      var10004[b<"h">(16454, 6704707435434038341L ^ var1)] = b<"h">(31631, 7475832688019173303L ^ var1);
      var10004[b<"h">(18342, 1147001834576925592L ^ var1)] = b<"h">(1490, 5953774058469331424L ^ var1);
      var10004[b<"h">(7604, 6445703210666101133L ^ var1)] = b<"h">(18011, 2135631158941012591L ^ var1);
      var10004[b<"h">(10951, 5807028109120126665L ^ var1)] = b<"h">(21426, 1343188131607726014L ^ var1);
      this.N = new rR(var10003, c<"Â">(var10004, 1874338267699329813L, var1));
      var10003 = this.h;
      var10004 = new int[b<"h">(4126, 4229295799050077220L ^ var1)];
      var10004[0] = b<"h">(22973, 7359920675517615531L ^ var1);
      var10004[1] = b<"h">(1490, 5953774058469331424L ^ var1);
      var10004[2] = b<"h">(18335, 8884494186158576552L ^ var1);
      var10004[3] = b<"h">(4325, 1617118292189054193L ^ var1);
      var10004[4] = b<"h">(14839, 7616910177573121514L ^ var1);
      var10004[5] = b<"h">(1490, 5953774058469331424L ^ var1);
      var10004[b<"h">(17694, 5194030132154978591L ^ var1)] = b<"h">(3909, 4003969177515662184L ^ var1);
      var10004[b<"h">(22012, 8042966215580271049L ^ var1)] = b<"h">(24220, 1690675288671111819L ^ var1);
      var10004[b<"h">(16454, 6704707435434038341L ^ var1)] = b<"h">(21426, 1343188131607726014L ^ var1);
      var10004[b<"h">(18342, 1147001834576925592L ^ var1)] = b<"h">(27714, 9150191945441409093L ^ var1);
      var10004[b<"h">(7604, 6445703210666101133L ^ var1)] = b<"h">(4325, 1617118292189054193L ^ var1);
      var10004[b<"h">(10951, 5807028109120126665L ^ var1)] = b<"h">(12206, 8530956363224071077L ^ var1);
      var10004[b<"h">(20117, 1644067166920563359L ^ var1)] = b<"h">(1490, 5953774058469331424L ^ var1);
      var10004[b<"h">(24312, 7511294636574886603L ^ var1)] = b<"h">(7781, 4076502946468235850L ^ var1);
      var10004[b<"h">(2564, 2605758310283943481L ^ var1)] = b<"h">(18011, 2135631158941012591L ^ var1);
      var10004[b<"h">(14082, 8854982146866750258L ^ var1)] = b<"h">(16054, 2042465776628869769L ^ var1);
      var10004[b<"h">(15080, 4618617774659645175L ^ var1)] = b<"h">(7781, 4076502946468235850L ^ var1);
      var10004[b<"h">(31860, 9221400188344658026L ^ var1)] = b<"h">(11280, 5361115428018698264L ^ var1);
      this.S = new rR(var10003, c<"Â">(var10004, 1874338267699329813L, var1));
      this.E = c<"Â">(1874839369965548460L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void r(Y5 var1);

   @EventHandler
   public native void k(YZ var1);

   @EventHandler
   public native void t(YM var1);

   @EventHandler(priority = Priority.CRITICAL)
   public native void Z(YW var1);

   @EventHandler(priority = Priority.LOWEST)
   public native void O(YV var1);

   private native boolean K(Object[] var1);

   private native boolean S(Object[] var1);

   private native boolean H(Object[] var1);

   private native double u(Object[] var1);

   private native boolean l(Object[] var1);

   private native void M(Object[] var1);

   static {
      Loader.initClass(hQ.class);
      _4e769e2f1203907a2a96247622ef7198();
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

   private static native void _4e769e2f1203907a2a96247622ef7198();
}
