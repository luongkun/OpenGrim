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

public class hM extends xC {
   private final bZ w;
   private final ri r;
   private final ri d;
   private final bZ j;
   private final ri F;
   private final ri c;
   private final bZ N;
   private final ri q;
   private final bE f;
   private final bN R;
   private final ri D;
   private final bN I;
   private final AQ l;
   private float E;
   private float V;
   private SI z;
   private int U;
   private boolean M;
   private boolean k;
   private double a;
   private boolean G;
   private nI O;
   private static long b;
   private static String g;
   private static long[] h;
   private static ConcurrentMap n;
   private static Map o;
   private static Object[] p;
   private static String[] s;

   public hM() {
      long var1 = b ^ 5125283687292L;
      super(eu.B(a<"k">(21637, 8308532529068079609L ^ var1), false, zO.c));
      this.w = new bZ(
         this,
         b<"P">(
            new int[]{
               a<"k">(25881, 3391901564848359495L ^ var1),
               a<"k">(17112, 5618379181631696827L ^ var1),
               a<"k">(16154, 6568609261266670158L ^ var1),
               a<"k">(18460, 4055457083354735969L ^ var1)
            },
            -3645715827377448459L,
            var1
         )
      );
      bZ var10003 = this.w;
      int[] var10004 = new int[a<"k">(3775, 5396789016762655734L ^ var1)];
      var10004[0] = a<"k">(32375, 5643391593936180020L ^ var1);
      var10004[1] = a<"k">(17112, 5618379181631696827L ^ var1);
      var10004[2] = a<"k">(19897, 3946919871334965472L ^ var1);
      var10004[3] = a<"k">(19976, 7000916502957253461L ^ var1);
      var10004[4] = a<"k">(19897, 3946919871334965472L ^ var1);
      var10004[5] = a<"k">(31704, 8585833305023239818L ^ var1);
      var10004[a<"k">(5556, 2844642854296598723L ^ var1)] = a<"k">(17112, 5618379181631696827L ^ var1);
      var10004[a<"k">(32507, 343746103292580749L ^ var1)] = a<"k">(28246, 2181031087780840249L ^ var1);
      this.r = new ri(var10003, b<"P">(var10004, -3645715827377448459L, var1));
      var10003 = this.w;
      var10004 = new int[a<"k">(32507, 343746103292580749L ^ var1)];
      var10004[0] = a<"k">(31161, 2281147362648118527L ^ var1);
      var10004[1] = a<"k">(28246, 2181031087780840249L ^ var1);
      var10004[2] = a<"k">(32693, 5827754732597498610L ^ var1);
      var10004[3] = a<"k">(19897, 3946919871334965472L ^ var1);
      var10004[4] = a<"k">(19976, 7000916502957253461L ^ var1);
      var10004[5] = a<"k">(28246, 2181031087780840249L ^ var1);
      var10004[a<"k">(5556, 2844642854296598723L ^ var1)] = a<"k">(19897, 3946919871334965472L ^ var1);
      this.d = new ri(var10003, b<"P">(var10004, -3645715827377448459L, var1));
      var10004 = new int[a<"k">(3775, 5396789016762655734L ^ var1)];
      var10004[0] = a<"k">(27876, 3387376343762354568L ^ var1);
      var10004[1] = a<"k">(31704, 8585833305023239818L ^ var1);
      var10004[2] = a<"k">(32693, 5827754732597498610L ^ var1);
      var10004[3] = a<"k">(7595, 6915040186145026256L ^ var1);
      var10004[4] = a<"k">(9148, 4917055683866365681L ^ var1);
      var10004[5] = a<"k">(19976, 7000916502957253461L ^ var1);
      var10004[a<"k">(5556, 2844642854296598723L ^ var1)] = a<"k">(17311, 4472132038587051738L ^ var1);
      var10004[a<"k">(32507, 343746103292580749L ^ var1)] = a<"k">(18460, 4055457083354735969L ^ var1);
      this.j = new bZ(this, b<"P">(var10004, -3645715827377448459L, var1));
      var10003 = this.j;
      var10004 = new int[a<"k">(5556, 2844642854296598723L ^ var1)];
      var10004[0] = a<"k">(15799, 1674426577209823449L ^ var1);
      var10004[1] = a<"k">(9148, 4917055683866365681L ^ var1);
      var10004[2] = a<"k">(20313, 3832233754096558652L ^ var1);
      var10004[3] = a<"k">(19976, 7000916502957253461L ^ var1);
      var10004[4] = a<"k">(28921, 501229060046544312L ^ var1);
      var10004[5] = a<"k">(32693, 5827754732597498610L ^ var1);
      this.F = new ri(var10003, b<"P">(var10004, -3645715827377448459L, var1));
      var10003 = this.j;
      var10004 = new int[a<"k">(1586, 146280468650797914L ^ var1)];
      var10004[0] = a<"k">(7269, 8396853134299509021L ^ var1);
      var10004[1] = a<"k">(31704, 8585833305023239818L ^ var1);
      var10004[2] = a<"k">(19897, 3946919871334965472L ^ var1);
      var10004[3] = a<"k">(24378, 5997696034595304015L ^ var1);
      var10004[4] = a<"k">(20444, 6082854095005147791L ^ var1);
      var10004[5] = a<"k">(16749, 1193591025987152921L ^ var1);
      var10004[a<"k">(5556, 2844642854296598723L ^ var1)] = a<"k">(28246, 2181031087780840249L ^ var1);
      var10004[a<"k">(32507, 343746103292580749L ^ var1)] = a<"k">(17112, 5618379181631696827L ^ var1);
      var10004[a<"k">(3775, 5396789016762655734L ^ var1)] = a<"k">(17311, 4472132038587051738L ^ var1);
      var10004[a<"k">(22055, 253850518674013042L ^ var1)] = a<"k">(5268, 4965906961617336790L ^ var1);
      var10004[a<"k">(1789, 3495322286419585922L ^ var1)] = a<"k">(10133, 4831720045590710981L ^ var1);
      var10004[a<"k">(6093, 4769268911344073372L ^ var1)] = a<"k">(19976, 7000916502957253461L ^ var1);
      var10004[a<"k">(7955, 3201396469812605537L ^ var1)] = a<"k">(17311, 4472132038587051738L ^ var1);
      var10004[a<"k">(21199, 3692488727078436779L ^ var1)] = a<"k">(5268, 4965906961617336790L ^ var1);
      var10004[a<"k">(9835, 8812649849493064485L ^ var1)] = a<"k">(20444, 6082854095005147791L ^ var1);
      var10004[a<"k">(2430, 9045055809602102322L ^ var1)] = a<"k">(4467, 8682135557201673275L ^ var1);
      var10004[a<"k">(11011, 4635375957188413027L ^ var1)] = a<"k">(28246, 2181031087780840249L ^ var1);
      var10004[a<"k">(15518, 3288409402401362423L ^ var1)] = a<"k">(9148, 4917055683866365681L ^ var1);
      var10004[a<"k">(2709, 965452549791098819L ^ var1)] = a<"k">(28921, 501229060046544312L ^ var1);
      this.c = new ri(var10003, b<"P">(var10004, -3645715827377448459L, var1));
      var10004 = new int[a<"k">(1586, 146280468650797914L ^ var1)];
      var10004[0] = a<"k">(16749, 1193591025987152921L ^ var1);
      var10004[1] = a<"k">(28246, 2181031087780840249L ^ var1);
      var10004[2] = a<"k">(17112, 5618379181631696827L ^ var1);
      var10004[3] = a<"k">(17311, 4472132038587051738L ^ var1);
      var10004[4] = a<"k">(5268, 4965906961617336790L ^ var1);
      var10004[5] = a<"k">(10133, 4831720045590710981L ^ var1);
      var10004[a<"k">(5556, 2844642854296598723L ^ var1)] = a<"k">(19976, 7000916502957253461L ^ var1);
      var10004[a<"k">(32507, 343746103292580749L ^ var1)] = a<"k">(17311, 4472132038587051738L ^ var1);
      var10004[a<"k">(3775, 5396789016762655734L ^ var1)] = a<"k">(5268, 4965906961617336790L ^ var1);
      var10004[a<"k">(22055, 253850518674013042L ^ var1)] = a<"k">(20444, 6082854095005147791L ^ var1);
      var10004[a<"k">(1789, 3495322286419585922L ^ var1)] = a<"k">(27876, 3387376343762354568L ^ var1);
      var10004[a<"k">(6093, 4769268911344073372L ^ var1)] = a<"k">(31704, 8585833305023239818L ^ var1);
      var10004[a<"k">(7955, 3201396469812605537L ^ var1)] = a<"k">(18262, 4103831042947115542L ^ var1);
      var10004[a<"k">(21199, 3692488727078436779L ^ var1)] = a<"k">(18460, 4055457083354735969L ^ var1);
      var10004[a<"k">(9835, 8812649849493064485L ^ var1)] = a<"k">(17311, 4472132038587051738L ^ var1);
      var10004[a<"k">(2430, 9045055809602102322L ^ var1)] = a<"k">(19897, 3946919871334965472L ^ var1);
      var10004[a<"k">(11011, 4635375957188413027L ^ var1)] = a<"k">(31704, 8585833305023239818L ^ var1);
      var10004[a<"k">(15518, 3288409402401362423L ^ var1)] = a<"k">(17112, 5618379181631696827L ^ var1);
      var10004[a<"k">(2709, 965452549791098819L ^ var1)] = a<"k">(28246, 2181031087780840249L ^ var1);
      this.N = new bZ(this, b<"P">(var10004, -3645715827377448459L, var1));
      var10003 = this.N;
      var10004 = new int[a<"k">(32507, 343746103292580749L ^ var1)];
      var10004[0] = a<"k">(27876, 3387376343762354568L ^ var1);
      var10004[1] = a<"k">(28921, 501229060046544312L ^ var1);
      var10004[2] = a<"k">(28246, 2181031087780840249L ^ var1);
      var10004[3] = a<"k">(19976, 7000916502957253461L ^ var1);
      var10004[4] = a<"k">(30475, 7686790187558853234L ^ var1);
      var10004[5] = a<"k">(31704, 8585833305023239818L ^ var1);
      var10004[a<"k">(5556, 2844642854296598723L ^ var1)] = a<"k">(17311, 4472132038587051738L ^ var1);
      this.q = b<"ü">(new ri(var10003, b<"P">(var10004, -3645715827377448459L, var1)), -3642930073034145043L, var1);
      var10004 = new int[a<"k">(11011, 4635375957188413027L ^ var1)];
      var10004[0] = a<"k">(23095, 3425754481540036459L ^ var1);
      var10004[1] = a<"k">(24378, 5997696034595304015L ^ var1);
      var10004[2] = a<"k">(19976, 7000916502957253461L ^ var1);
      var10004[3] = a<"k">(28246, 2181031087780840249L ^ var1);
      var10004[4] = a<"k">(11045, 4614892459698816638L ^ var1);
      var10004[5] = a<"k">(18460, 4055457083354735969L ^ var1);
      var10004[a<"k">(5556, 2844642854296598723L ^ var1)] = a<"k">(20444, 6082854095005147791L ^ var1);
      var10004[a<"k">(32507, 343746103292580749L ^ var1)] = a<"k">(15799, 1674426577209823449L ^ var1);
      var10004[a<"k">(3775, 5396789016762655734L ^ var1)] = a<"k">(28246, 2181031087780840249L ^ var1);
      var10004[a<"k">(22055, 253850518674013042L ^ var1)] = a<"k">(11045, 4614892459698816638L ^ var1);
      var10004[a<"k">(1789, 3495322286419585922L ^ var1)] = a<"k">(9148, 4917055683866365681L ^ var1);
      var10004[a<"k">(6093, 4769268911344073372L ^ var1)] = a<"k">(18460, 4055457083354735969L ^ var1);
      var10004[a<"k">(7955, 3201396469812605537L ^ var1)] = a<"k">(20444, 6082854095005147791L ^ var1);
      var10004[a<"k">(21199, 3692488727078436779L ^ var1)] = a<"k">(16749, 1193591025987152921L ^ var1);
      var10004[a<"k">(9835, 8812649849493064485L ^ var1)] = a<"k">(18460, 4055457083354735969L ^ var1);
      var10004[a<"k">(2430, 9045055809602102322L ^ var1)] = a<"k">(28921, 501229060046544312L ^ var1);
      this.f = b<"ü">(new bE(this, b<"P">(var10004, -3645715827377448459L, var1)), b<"r">(-3645950209714637850L, var1), -3643074078984534750L, var1);
      var10004 = new int[a<"k">(1789, 3495322286419585922L ^ var1)];
      var10004[0] = a<"k">(15799, 1674426577209823449L ^ var1);
      var10004[1] = a<"k">(28246, 2181031087780840249L ^ var1);
      var10004[2] = a<"k">(11045, 4614892459698816638L ^ var1);
      var10004[3] = a<"k">(9148, 4917055683866365681L ^ var1);
      var10004[4] = a<"k">(18460, 4055457083354735969L ^ var1);
      var10004[5] = a<"k">(20444, 6082854095005147791L ^ var1);
      var10004[a<"k">(5556, 2844642854296598723L ^ var1)] = a<"k">(20876, 6431249248663272700L ^ var1);
      var10004[a<"k">(32507, 343746103292580749L ^ var1)] = a<"k">(19897, 3946919871334965472L ^ var1);
      var10004[a<"k">(3775, 5396789016762655734L ^ var1)] = a<"k">(18460, 4055457083354735969L ^ var1);
      var10004[a<"k">(22055, 253850518674013042L ^ var1)] = a<"k">(7595, 6915040186145026256L ^ var1);
      this.R = b<"ü">(
         b<"ü">(
            b<"ü">(b<"ü">(new bN(this, b<"P">(var10004, -3645715827377448459L, var1)), 1.0, -3639944579373211014L, var1), 90.0, -3642671747908359528L, var1),
            1.0,
            -3639676859542140256L,
            var1
         ),
         180.0,
         -3640099496298562350L,
         var1
      );
      var10003 = this.N;
      var10004 = new int[a<"k">(22055, 253850518674013042L ^ var1)];
      var10004[0] = a<"k">(27876, 3387376343762354568L ^ var1);
      var10004[1] = a<"k">(31704, 8585833305023239818L ^ var1);
      var10004[2] = a<"k">(18262, 4103831042947115542L ^ var1);
      var10004[3] = a<"k">(18460, 4055457083354735969L ^ var1);
      var10004[4] = a<"k">(17311, 4472132038587051738L ^ var1);
      var10004[5] = a<"k">(19897, 3946919871334965472L ^ var1);
      var10004[a<"k">(5556, 2844642854296598723L ^ var1)] = a<"k">(31704, 8585833305023239818L ^ var1);
      var10004[a<"k">(32507, 343746103292580749L ^ var1)] = a<"k">(17112, 5618379181631696827L ^ var1);
      var10004[a<"k">(3775, 5396789016762655734L ^ var1)] = a<"k">(28246, 2181031087780840249L ^ var1);
      this.D = new ri(var10003, b<"P">(var10004, -3645715827377448459L, var1));
      var10004 = new int[a<"k">(2430, 9045055809602102322L ^ var1)];
      var10004[0] = a<"k">(21285, 1633349232719167067L ^ var1);
      var10004[1] = a<"k">(31704, 8585833305023239818L ^ var1);
      var10004[2] = a<"k">(15639, 2743105024495521885L ^ var1);
      var10004[3] = a<"k">(18460, 4055457083354735969L ^ var1);
      var10004[4] = a<"k">(28246, 2181031087780840249L ^ var1);
      var10004[5] = a<"k">(20444, 6082854095005147791L ^ var1);
      var10004[a<"k">(5556, 2844642854296598723L ^ var1)] = a<"k">(27876, 3387376343762354568L ^ var1);
      var10004[a<"k">(32507, 343746103292580749L ^ var1)] = a<"k">(31704, 8585833305023239818L ^ var1);
      var10004[a<"k">(3775, 5396789016762655734L ^ var1)] = a<"k">(18262, 4103831042947115542L ^ var1);
      var10004[a<"k">(22055, 253850518674013042L ^ var1)] = a<"k">(18460, 4055457083354735969L ^ var1);
      var10004[a<"k">(1789, 3495322286419585922L ^ var1)] = a<"k">(17311, 4472132038587051738L ^ var1);
      var10004[a<"k">(6093, 4769268911344073372L ^ var1)] = a<"k">(19897, 3946919871334965472L ^ var1);
      var10004[a<"k">(7955, 3201396469812605537L ^ var1)] = a<"k">(31704, 8585833305023239818L ^ var1);
      var10004[a<"k">(21199, 3692488727078436779L ^ var1)] = a<"k">(17112, 5618379181631696827L ^ var1);
      var10004[a<"k">(9835, 8812649849493064485L ^ var1)] = a<"k">(28246, 2181031087780840249L ^ var1);
      this.I = b<"ü">(
         b<"ü">(
            b<"ü">(
               b<"ü">(
                  b<"ü">(new bN(this, b<"P">(var10004, -3645715827377448459L, var1)), 1.0, -3639944579373211014L, var1), -180.0, -3639676859542140256L, var1
               ),
               180.0,
               -3640099496298562350L,
               var1
            ),
            180.0,
            -3642671747908359528L,
            var1
         ),
         g,
         -3643205972408092598L,
         var1
      );
      var10004 = new int[a<"k">(21199, 3692488727078436779L ^ var1)];
      var10004[0] = a<"k">(29039, 4468208606716353549L ^ var1);
      var10004[1] = a<"k">(31704, 8585833305023239818L ^ var1);
      var10004[2] = a<"k">(16154, 6568609261266670158L ^ var1);
      var10004[3] = a<"k">(18460, 4055457083354735969L ^ var1);
      var10004[4] = a<"k">(20444, 6082854095005147791L ^ var1);
      var10004[5] = a<"k">(32375, 5643391593936180020L ^ var1);
      var10004[a<"k">(5556, 2844642854296598723L ^ var1)] = a<"k">(17112, 5618379181631696827L ^ var1);
      var10004[a<"k">(32507, 343746103292580749L ^ var1)] = a<"k">(19897, 3946919871334965472L ^ var1);
      var10004[a<"k">(3775, 5396789016762655734L ^ var1)] = a<"k">(19976, 7000916502957253461L ^ var1);
      var10004[a<"k">(22055, 253850518674013042L ^ var1)] = a<"k">(19897, 3946919871334965472L ^ var1);
      var10004[a<"k">(1789, 3495322286419585922L ^ var1)] = a<"k">(31704, 8585833305023239818L ^ var1);
      var10004[a<"k">(6093, 4769268911344073372L ^ var1)] = a<"k">(17112, 5618379181631696827L ^ var1);
      var10004[a<"k">(7955, 3201396469812605537L ^ var1)] = a<"k">(28246, 2181031087780840249L ^ var1);
      this.l = new AQ(this, b<"P">(var10004, -3645715827377448459L, var1));
      this.E = 180.0F;
      b<"ü">(this.f, this.q::P, -3639723633302902778L, var1);
      b<"ü">(this.R, this.q::P, -3646130486381115884L, var1);
      b<"ü">(this.I, this.D::P, -3646130486381115884L, var1);
      b<"ü">(this.l, this.r::P, -3640397372078861242L, var1);
   }

   @Override
   public native void W();

   @EventHandler
   public native void O(JL var1);

   @EventHandler
   public native void B(Yr var1);

   @EventHandler
   public native void G(YF var1);

   @EventHandler
   public native void w(Y4 var1);

   @EventHandler
   public native void M(Y5 var1);

   @EventHandler(priority = Priority.CRUCIAL)
   public native void X(YW var1);

   @EventHandler
   public native void R(Yh var1);

   private native float J(Object[] var1);

   private native void i(Object[] var1);

   private native void w(Object[] var1);

   private native boolean c(Object[] var1);

   private native boolean t(Object[] var1);

   private native void K(Object[] var1);

   private native void O(Object[] var1);

   private native void E(Object[] var1);

   private native void s(Object[] var1);

   private native void u(Object[] var1);

   private native void V(Object[] var1);

   @Generated
   public native bZ T();

   @Generated
   public native ri i();

   @Generated
   public native ri m();

   @Generated
   public native bZ w();

   @Generated
   public native ri J();

   @Generated
   public native ri O();

   @Generated
   public native bZ z();

   @Generated
   public native ri z();

   @Generated
   public native bE H();

   @Generated
   public native bN P();

   @Generated
   public native ri q();

   @Generated
   public native bN V();

   @Generated
   public native AQ c();

   @Generated
   public native float Z();

   @Generated
   public native float o();

   @Generated
   public native SI p();

   @Generated
   public native int I();

   @Generated
   public native boolean M();

   @Generated
   public native boolean f();

   @Generated
   public native double Q();

   @Generated
   public native boolean Z();

   @Generated
   public native nI P();

   static {
      Loader.initClass(hM.class);
      _8028ccf13a11de99d716d06de036508b();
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

   private static native void _8028ccf13a11de99d716d06de036508b();
}
