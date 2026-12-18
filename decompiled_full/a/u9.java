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

public class u9 extends xC implements F5 {
   private bN j;
   private AQ a;
   private AQ h;
   private AQ X;
   private PW R;
   private BG q;
   private mz S;
   private mz v;
   private boolean k;
   private boolean l;
   private boolean U;
   private boolean b;
   private boolean L;
   private boolean g;
   private boolean M;
   private TU A;
   private TU E;
   private static long c;
   private static long[] d;
   private static ConcurrentMap f;
   private static Map n;
   private static Object[] o;
   private static String[] p;

   public u9() {
      long var1 = c ^ 131767005409445L;
      super(eu.B(a<"y">(7927, 6927520762830251743L ^ var1), false, zO.z).A(false).Y(true));
      this.j = b<"t">(
         b<"t">(
            b<"t">(
               b<"t">(
                  new bN(
                     this,
                     b<"ø">(
                        new int[]{
                           a<"y">(4496, 1400287342501849486L ^ var1),
                           a<"y">(10643, 2253411314086629782L ^ var1),
                           a<"y">(28977, 1504961676039588140L ^ var1),
                           a<"y">(28977, 1504961676039588140L ^ var1),
                           a<"y">(25941, 6360338859928690003L ^ var1)
                        },
                        -2036379974495207185L,
                        var1
                     )
                  ),
                  0.1,
                  -2049647243766267723L,
                  var1
               ),
               1.0,
               -2049843495044850831L,
               var1
            ),
            10.0,
            -2049150902832057051L,
            var1
         ),
         3.0,
         -2038187801601646124L,
         var1
      );
      int[] var10004 = new int[a<"y">(29188, 5851394048725027366L ^ var1)];
      var10004[0] = a<"y">(8106, 3725913413839906722L ^ var1);
      var10004[1] = a<"y">(11574, 885324515998356791L ^ var1);
      var10004[2] = a<"y">(9411, 8871564675762281673L ^ var1);
      var10004[3] = a<"y">(5468, 8037163689791122761L ^ var1);
      var10004[4] = a<"y">(9411, 8871564675762281673L ^ var1);
      var10004[5] = a<"y">(28977, 1504961676039588140L ^ var1);
      this.a = (AQ)b<"t">(new AQ(this, b<"ø">(var10004, -2036379974495207185L, var1)), false, -2037791131631575334L, var1);
      var10004 = new int[a<"y">(10325, 1788324270361497724L ^ var1)];
      var10004[0] = a<"y">(17219, 7456693726744099669L ^ var1);
      var10004[1] = a<"y">(25167, 8730521016156133986L ^ var1);
      var10004[2] = a<"y">(24, 4965820998782613559L ^ var1);
      var10004[3] = a<"y">(5468, 8037163689791122761L ^ var1);
      var10004[4] = a<"y">(20738, 2731850475069942040L ^ var1);
      var10004[5] = a<"y">(24966, 5672235121549154705L ^ var1);
      var10004[a<"y">(29188, 5851394048725027366L ^ var1)] = a<"y">(28977, 1504961676039588140L ^ var1);
      var10004[a<"y">(17799, 1250638466680208809L ^ var1)] = a<"y">(23406, 2146066095950209919L ^ var1);
      var10004[a<"y">(5306, 3895548637619186878L ^ var1)] = a<"y">(11574, 885324515998356791L ^ var1);
      var10004[a<"y">(8222, 1653481537006622732L ^ var1)] = a<"y">(16320, 3487723060059326428L ^ var1);
      var10004[a<"y">(18073, 8739858173071212166L ^ var1)] = a<"y">(23406, 2146066095950209919L ^ var1);
      var10004[a<"y">(4891, 7958661989935541014L ^ var1)] = a<"y">(17219, 7456693726744099669L ^ var1);
      var10004[a<"y">(31353, 2553430373215109725L ^ var1)] = a<"y">(5468, 8037163689791122761L ^ var1);
      var10004[a<"y">(22690, 2239692778909802668L ^ var1)] = a<"y">(22642, 3329323372782461016L ^ var1);
      var10004[a<"y">(4156, 7186823796004677680L ^ var1)] = a<"y">(5468, 8037163689791122761L ^ var1);
      var10004[a<"y">(16411, 5672128343566530608L ^ var1)] = a<"y">(22008, 4430138969516682712L ^ var1);
      var10004[a<"y">(19331, 5032756775420801936L ^ var1)] = a<"y">(28977, 1504961676039588140L ^ var1);
      this.h = (AQ)b<"t">(new AQ(this, b<"ø">(var10004, -2036379974495207185L, var1)), false, -2037791131631575334L, var1);
      var10004 = new int[a<"y">(4891, 7958661989935541014L ^ var1)];
      var10004[0] = a<"y">(8106, 3725913413839906722L ^ var1);
      var10004[1] = a<"y">(28977, 1504961676039588140L ^ var1);
      var10004[2] = a<"y">(16320, 3487723060059326428L ^ var1);
      var10004[3] = a<"y">(25941, 6360338859928690003L ^ var1);
      var10004[4] = a<"y">(28977, 1504961676039588140L ^ var1);
      var10004[5] = a<"y">(6507, 6148442447931564395L ^ var1);
      var10004[a<"y">(29188, 5851394048725027366L ^ var1)] = a<"y">(23406, 2146066095950209919L ^ var1);
      var10004[a<"y">(17799, 1250638466680208809L ^ var1)] = a<"y">(26703, 5647087259286311022L ^ var1);
      var10004[a<"y">(5306, 3895548637619186878L ^ var1)] = a<"y">(5468, 8037163689791122761L ^ var1);
      var10004[a<"y">(8222, 1653481537006622732L ^ var1)] = a<"y">(16320, 3487723060059326428L ^ var1);
      var10004[a<"y">(18073, 8739858173071212166L ^ var1)] = a<"y">(25941, 6360338859928690003L ^ var1);
      this.X = (AQ)b<"t">(new AQ(this, b<"ø">(var10004, -2036379974495207185L, var1)), false, -2037791131631575334L, var1);
      this.R = new PW(this, b<"ú">(-2037002652252649146L, var1), true);
      b<"t">(this.R, b<"t">(b<"ø">(-2049954511800537077L, var1), true, -2038819852921276750L, var1), -2036826500480232500L, var1);
   }

   @Override
   public native void R();

   @Override
   public native void W();

   @EventHandler
   public native void f(Yw var1);

   @EventHandler(priority = Priority.LOWEST)
   public native void F(Yh var1);

   @EventHandler
   public native void e(YY var1);

   private native void t(Object[] var1);

   private native void S(Object[] var1);

   @EventHandler
   public void j(Yr var1) {
      this.m(false);
   }

   @EventHandler
   public native void q(JV var1);

   @EventHandler
   public void g(YA var1) {
      long var2 = c ^ 89020358871254L;
      b<"t">(var1, true, 6613961738943172197L, var2);
   }

   @EventHandler(priority = Priority.CRITICAL)
   public void r(Yj var1) {
      long var2 = c ^ 72546630258819L;

      try {
         if (!(Boolean)b<"t">(this.X, 4875865660825071941L, var2)) {
            b<"t">(var1, true, 4875768000301972923L, var2);
         }
      } catch (Pl var4) {
         throw b<"ø">(var4, 4869591026793657041L, var2);
      }
   }

   @EventHandler
   public native void i(Ji var1);

   @Override
   public native @Nullable oD f(cC var1);

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/u9.c J
      // 03: ldc2_w 127425083386606
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 82387018327772
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w -5046267127882396256
      // 16: lload 4
      // 18: invokedynamic ø (JJ)Z bsm=a/u9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: istore 8
      // 1f: aload 0
      // 20: iload 8
      // 22: ifeq 4d
      // 25: ldc2_w -5047218312460634580
      // 28: lload 4
      // 2a: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=a/u9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: ifne 4c
      // 32: goto 40
      // 35: ldc2_w -5045877514576869188
      // 38: lload 4
      // 3a: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/u9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: return
      // 41: ldc2_w -5045877514576869188
      // 44: lload 4
      // 46: invokedynamic ø (Ljava/lang/Object;JJ)La/Pl; bsm=a/u9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 0
      // 4d: getfield a/u9.R La/PW;
      // 50: ldc2_w -5048114448924101492
      // 53: lload 4
      // 55: invokedynamic ú (JJ)La/mx; bsm=a/u9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ldc2_w -5046493270126314991
      // 5d: lload 4
      // 5f: invokedynamic t (Ljava/lang/Object;JJ)La/z1; bsm=a/u9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: aload 2
      // 65: ldc2_w -5044339632099130434
      // 68: lload 4
      // 6a: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/u9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: ldc2_w -5050207831214140839
      // 72: lload 4
      // 74: invokedynamic t (Ljava/lang/Object;FJJ)La/mz; bsm=a/u9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ldc2_w -5048114448924101492
      // 7c: lload 4
      // 7e: invokedynamic ú (JJ)La/mx; bsm=a/u9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: ldc2_w -5046493270126314991
      // 86: lload 4
      // 88: invokedynamic t (Ljava/lang/Object;JJ)La/z1; bsm=a/u9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: ldc2_w -5047019391671741663
      // 90: lload 4
      // 92: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/u9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: aload 3
      // 98: aload 0
      // 99: lload 6
      // 9b: aload 2
      // 9c: invokedynamic run (La/u9;JLa/J;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/u9.lambda$submit$0 (JLa/J;)V, ()V ]
      // a1: ldc2_w -5061743422385467924
      // a4: lload 4
      // a6: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/u9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: return
      // try (14 -> 21): 22 a/Pl
      // try (17 -> 27): 27 a/Pl
   }

   @EventHandler
   public native void M(Y4 var1);

   @EventHandler(priority = Priority.LOWEST)
   public void j(Jf var1) {
      long var2 = c ^ 135152399210848L;

      try {
         if (b<"t">(b<"ú">(-3855231190584342782L, var2), -3858986919732358053L, var2) == null || this.M) {
            return;
         }
      } catch (Pl var15) {
         throw b<"ø">(var15, -3857482418669110478L, var2);
      }

      b<"t">(var1, true, -3856226069839917275L, var2);
      SI var4 = b<"t">(b<"ú">(-3855231190584342782L, var2), -3858986919732358053L, var2);
      double var5 = b<"t">(var4, -3859453611597739340L, var2);
      double var7 = b<"t">(var4, -3856803707942948930L, var2);
      double var9 = b<"t">(var4, -3858098545835643319L, var2);
      mz var11 = b<"t">(var4, -3857097428049222118L, var2);
      TU var12 = b<"ø">(var4, -3869733289651436452L, var2);
      float var13 = b<"t">(var4, -3868674398275149687L, var2);
      float var14 = b<"t">(var4, -3868606880132455861L, var2);
      b<"t">(
         var4,
         b<"K">(this.v, -3855328093945440728L, var2),
         b<"K">(this.v, -3857552541645096796L, var2) - b<"t">(var4, b<"t">(var4, -3858385479294703384L, var2), -3869464198251668713L, var2),
         b<"K">(this.v, -3862559574802211031L, var2),
         -3859039171178643196L,
         var2
      );
      b<"t">(
         var4,
         b<"K">(this.S, -3855328093945440728L, var2),
         b<"K">(this.S, -3857552541645096796L, var2) - b<"t">(var4, b<"t">(var4, -3858385479294703384L, var2), -3869464198251668713L, var2),
         b<"K">(this.S, -3862559574802211031L, var2),
         -3857020547385833811L,
         var2
      );
      this.A.O(var4);
      b<"t">(var4, b<"t">(this.E, -3855899817741388510L, var2), -3858862953873336421L, var2);
      b<"t">(var4, b<"t">(this.E, -3857462761212153841L, var2), -3870175193980796534L, var2);
      this.M = (boolean)a<"y">(2418, 5349836199906433196L ^ var2);
      b<"t">(
         b<"ú">(-3855231190584342782L, var2),
         b<"t">(
            b<"t">(b<"ø">(-3858230982006184133L, var2), -3859441086621966693L, var2),
            var4,
            b<"t">(var1, -3862538352191894074L, var2),
            -3869588600731869449L,
            var2
         ),
         -3869335679896163981L,
         var2
      );
      this.M = (boolean)a<"y">(25772, 7088716542746277245L ^ var2);
      b<"t">(var4, var5, var7, var9, -3859039171178643196L, var2);
      b<"t">(
         var4,
         b<"K">(var11, -3855328093945440728L, var2),
         b<"K">(var11, -3857552541645096796L, var2),
         b<"K">(var11, -3862559574802211031L, var2),
         -3857020547385833811L,
         var2
      );
      var12.O(var4);
      b<"t">(var4, var13, -3858862953873336421L, var2);
      b<"t">(var4, var14, -3870175193980796534L, var2);
   }

   public native void w(double var1, double var3);

   public native mz L(float var1);

   public TU g(float var1) {
      long var2 = c ^ 33626881013471L;
      return b<"ø">(
         b<"ø">(var1, b<"t">(this.E, 2720864622381177501L, var2), b<"t">(this.A, 2720864622381177501L, var2), 2720878065328997375L, var2),
         b<"ø">(var1, b<"t">(this.E, 2722688142490738608L, var2), b<"t">(this.A, 2722688142490738608L, var2), 2720878065328997375L, var2),
         2721636927383562237L,
         var2
      );
   }

   @Generated
   public bN x() {
      return this.j;
   }

   @Generated
   public AQ g() {
      return this.a;
   }

   @Generated
   public native AQ D();

   @Generated
   public native AQ y();

   @Generated
   public native PW G();

   @Generated
   public native BG Z();

   @Generated
   public native mz a();

   @Generated
   public native mz Z();

   @Generated
   public native boolean W();

   @Generated
   public native boolean p();

   @Generated
   public native boolean V();

   @Generated
   public native boolean Q();

   @Generated
   public native boolean R();

   @Generated
   public native boolean N();

   @Generated
   public native boolean o();

   @Generated
   public native TU F();

   @Generated
   public native TU a();

   static {
      Loader.initClass(u9.class);
      _073dd09a5816541a782850cbf7082785();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void d();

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

   private static native void _073dd09a5816541a782850cbf7082785();
}
