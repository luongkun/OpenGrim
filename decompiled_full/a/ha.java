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
import org.jspecify.annotations.Nullable;

public class ha extends xC {
   private final bZ M;
   private final ri c;
   private final ri o;
   private final AQ b;
   private final bN X;
   private final bJ n;
   private final AC l;
   private final bN I;
   private final dp a;
   private boolean F;
   private int R;
   private int E;
   private int G;
   private long J;
   private boolean v;
   private boolean u;
   private int A;
   private zD w;
   private static long d;
   private static String[] f;
   private static ConcurrentMap g;
   private static Map h;
   private static long[] j;
   private static ConcurrentMap k;
   private static Map p;
   private static long q;
   private static Object[] r;
   private static String[] s;

   public ha() {
      long var1 = d ^ 126887451985361L;
      super(eu.B(b<"j">(5139, 884083096452914413L ^ var1), false, zO.c));
      int[] var10004 = new int[b<"j">(6628, 2255741226413871383L ^ var1)];
      var10004[0] = b<"j">(22293, 1576929887917088723L ^ var1);
      var10004[1] = b<"j">(287, 1458934617668209115L ^ var1);
      var10004[2] = b<"j">(25921, 6543248515411160500L ^ var1);
      var10004[3] = b<"j">(20134, 3090583012361995871L ^ var1);
      var10004[4] = b<"j">(20134, 3090583012361995871L ^ var1);
      var10004[5] = b<"j">(20329, 6879620796188395409L ^ var1);
      var10004[b<"j">(7288, 8727445869263738002L ^ var1)] = b<"j">(287, 1458934617668209115L ^ var1);
      this.M = new bZ(this, c<"á">(var10004, -7899446392199243857L, var1));
      this.c = new ri(
         this.M,
         c<"á">(
            new int[]{
               b<"j">(27768, 771420589099000976L ^ var1),
               b<"j">(5139, 884083096452914413L ^ var1),
               b<"j">(22886, 1800393573038428559L ^ var1),
               b<"j">(15347, 1795338397062361857L ^ var1)
            },
            -7899446392199243857L,
            var1
         )
      );
      bZ var10003 = this.M;
      var10004 = new int[b<"j">(28843, 6131997413745965151L ^ var1)];
      var10004[0] = b<"j">(28905, 1288731853206960135L ^ var1);
      var10004[1] = b<"j">(24105, 7403010659520288492L ^ var1);
      var10004[2] = b<"j">(7521, 4865351457609340300L ^ var1);
      var10004[3] = b<"j">(27768, 771420589099000976L ^ var1);
      var10004[4] = b<"j">(22886, 1800393573038428559L ^ var1);
      var10004[5] = b<"j">(22886, 1800393573038428559L ^ var1);
      var10004[b<"j">(7288, 8727445869263738002L ^ var1)] = b<"j">(19658, 3254614949691065390L ^ var1);
      var10004[b<"j">(6628, 2255741226413871383L ^ var1)] = b<"j">(4686, 6175164625347074722L ^ var1);
      var10004[b<"j">(22281, 895049061769289717L ^ var1)] = b<"j">(6966, 4381503849798423497L ^ var1);
      this.o = new ri(var10003, c<"á">(var10004, -7899446392199243857L, var1));
      var10004 = new int[b<"j">(379, 390461461679557005L ^ var1)];
      var10004[0] = b<"j">(31241, 1411449562273428217L ^ var1);
      var10004[1] = b<"j">(20155, 6468326386545100378L ^ var1);
      var10004[2] = b<"j">(19658, 3254614949691065390L ^ var1);
      var10004[3] = b<"j">(24105, 7403010659520288492L ^ var1);
      var10004[4] = b<"j">(20134, 3090583012361995871L ^ var1);
      var10004[5] = b<"j">(20329, 6879620796188395409L ^ var1);
      var10004[b<"j">(7288, 8727445869263738002L ^ var1)] = b<"j">(7521, 4865351457609340300L ^ var1);
      var10004[b<"j">(6628, 2255741226413871383L ^ var1)] = b<"j">(27768, 771420589099000976L ^ var1);
      var10004[b<"j">(22281, 895049061769289717L ^ var1)] = b<"j">(287, 1458934617668209115L ^ var1);
      var10004[b<"j">(28843, 6131997413745965151L ^ var1)] = b<"j">(4301, 4465649236494211112L ^ var1);
      var10004[b<"j">(23164, 6865251894685799046L ^ var1)] = b<"j">(15347, 1795338397062361857L ^ var1);
      var10004[b<"j">(24005, 698799140057617698L ^ var1)] = b<"j">(287, 1458934617668209115L ^ var1);
      this.b = (AQ)c<"S">(new AQ(this, c<"á">(var10004, -7899446392199243857L, var1)), false, -7906479180968075200L, var1);
      var10004 = new int[b<"j">(1577, 6790455884777017026L ^ var1)];
      var10004[0] = b<"j">(28605, 6656019845196031814L ^ var1);
      var10004[1] = b<"j">(25921, 6543248515411160500L ^ var1);
      var10004[2] = b<"j">(24105, 7403010659520288492L ^ var1);
      var10004[3] = b<"j">(7521, 4865351457609340300L ^ var1);
      var10004[4] = b<"j">(2443, 4274192937982083402L ^ var1);
      var10004[5] = b<"j">(19658, 3254614949691065390L ^ var1);
      var10004[b<"j">(7288, 8727445869263738002L ^ var1)] = b<"j">(3407, 7365625645394740670L ^ var1);
      var10004[b<"j">(6628, 2255741226413871383L ^ var1)] = b<"j">(3407, 7365625645394740670L ^ var1);
      var10004[b<"j">(22281, 895049061769289717L ^ var1)] = b<"j">(7521, 4865351457609340300L ^ var1);
      var10004[b<"j">(28843, 6131997413745965151L ^ var1)] = b<"j">(25362, 6482545595517873105L ^ var1);
      var10004[b<"j">(23164, 6865251894685799046L ^ var1)] = b<"j">(25921, 6543248515411160500L ^ var1);
      var10004[b<"j">(24005, 698799140057617698L ^ var1)] = b<"j">(24470, 923491422019917665L ^ var1);
      var10004[b<"j">(379, 390461461679557005L ^ var1)] = b<"j">(22886, 1800393573038428559L ^ var1);
      var10004[b<"j">(4243, 5830974916960508017L ^ var1)] = b<"j">(19658, 3254614949691065390L ^ var1);
      var10004[b<"j">(417, 4834583152465234268L ^ var1)] = b<"j">(24105, 7403010659520288492L ^ var1);
      var10004[b<"j">(27361, 3072533193243009543L ^ var1)] = b<"j">(4686, 6175164625347074722L ^ var1);
      var10004[b<"j">(7792, 3865249296641873555L ^ var1)] = b<"j">(20329, 6879620796188395409L ^ var1);
      this.X = c<"S">(
         c<"S">(
            c<"S">(
               c<"S">(c<"S">(new bN(this, c<"á">(var10004, -7899446392199243857L, var1)), 0.1, -7907291699430974714L, var1), 0.0, -7908320098615717170L, var1),
               12.0,
               -7907617094698784011L,
               var1
            ),
            1.5,
            -7907133308961867324L,
            var1
         ),
         a<"d">(29250, 3051562844717491113L ^ var1),
         -7906244325960216389L,
         var1
      );
      var10004 = new int[b<"j">(23164, 6865251894685799046L ^ var1)];
      var10004[0] = b<"j">(28605, 6656019845196031814L ^ var1);
      var10004[1] = b<"j">(19658, 3254614949691065390L ^ var1);
      var10004[2] = b<"j">(4686, 6175164625347074722L ^ var1);
      var10004[3] = b<"j">(20329, 6879620796188395409L ^ var1);
      var10004[4] = b<"j">(7521, 4865351457609340300L ^ var1);
      var10004[5] = b<"j">(25362, 6482545595517873105L ^ var1);
      var10004[b<"j">(7288, 8727445869263738002L ^ var1)] = b<"j">(20329, 6879620796188395409L ^ var1);
      var10004[b<"j">(6628, 2255741226413871383L ^ var1)] = b<"j">(3407, 7365625645394740670L ^ var1);
      var10004[b<"j">(22281, 895049061769289717L ^ var1)] = b<"j">(19658, 3254614949691065390L ^ var1);
      var10004[b<"j">(28843, 6131997413745965151L ^ var1)] = b<"j">(12235, 6217940700740216585L ^ var1);
      this.n = c<"S">(
         c<"S">(
            c<"S">(
               c<"S">(c<"S">(new bJ(this, c<"á">(var10004, -7899446392199243857L, var1)), 1.0, -7908035243590505852L, var1), 1.0, -7907034505282240214L, var1),
               4.0,
               -7907454857832510208L,
               var1
            ),
            1.0,
            1.0,
            -7906527662467759033L,
            var1
         ),
         a<"d">(20593, 2889842469977424283L ^ var1),
         -7906139023875471015L,
         var1
      );
      this.l = new AC(this, false, false);
      var10004 = new int[b<"j">(7288, 8727445869263738002L ^ var1)];
      var10004[0] = b<"j">(31241, 1411449562273428217L ^ var1);
      var10004[1] = b<"j">(20155, 6468326386545100378L ^ var1);
      var10004[2] = b<"j">(19658, 3254614949691065390L ^ var1);
      var10004[3] = b<"j">(24105, 7403010659520288492L ^ var1);
      var10004[4] = b<"j">(4686, 6175164625347074722L ^ var1);
      var10004[5] = b<"j">(20329, 6879620796188395409L ^ var1);
      this.I = c<"S">(
         c<"S">(
            c<"S">(
               c<"S">(c<"S">(new bN(this, c<"á">(var10004, -7899446392199243857L, var1)), 1.0, -7907291699430974714L, var1), 1.0, -7908320098615717170L, var1),
               100.0,
               -7907617094698784011L,
               var1
            ),
            100.0,
            -7907133308961867324L,
            var1
         ),
         "%",
         -7906244325960216389L,
         var1
      );
      this.a = new dp();
      this.E = b<"j">(9769, 6416355598925590249L ^ var1);
      this.G = b<"j">(9769, 6416355598925590249L ^ var1);
      this.A = b<"j">(9769, 6416355598925590249L ^ var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void E(Yr var1);

   @EventHandler
   public native void O(YF var1);

   @EventHandler
   public native void n(Y4 var1);

   @EventHandler
   public native void M(Y5 var1);

   private native CEs u(Object[] var1);

   private native @Nullable CEs C(Object[] var1);

   private native boolean Z(Object[] var1);

   private native @Nullable C01 w(Object[] var1);

   private native boolean s(Object[] var1);

   private native void B(Object[] var1);

   private native void a(Object[] var1);

   private native void u(Object[] var1);

   private native void w(Object[] var1);

   private native boolean W(Object[] var1);

   private native boolean B(Object[] var1);

   private native void M(Object[] var1);

   private native boolean P(Object[] var1);

   private native void c(Object[] var1);

   private native boolean d(Object[] var1);

   private native boolean n(Object[] var1);

   private native boolean X(Object[] var1);

   @Generated
   public native bZ B();

   @Generated
   public native ri q();

   @Generated
   public native ri h();

   @Generated
   public native AQ j();

   @Generated
   public native bN S();

   @Generated
   public native bJ m();

   @Generated
   public native AC O();

   @Generated
   public native bN I();

   @Generated
   public native dp c();

   @Generated
   public native boolean p();

   @Generated
   public native int V();

   @Generated
   public native int w();

   @Generated
   public native int m();

   @Generated
   public native long q();

   @Generated
   public native boolean T();

   @Generated
   public native boolean m();

   @Generated
   public native int h();

   @Generated
   public native zD i();

   static {
      Loader.initClass(ha.class);
      _fb6228bf98b77853bcc9e18015c6789c();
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

   private static native void _fb6228bf98b77853bcc9e18015c6789c();
}
