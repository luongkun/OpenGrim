package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class hG extends xC {
   static int E;
   static int n;
   static List<wX> b;
   private final AV R;
   private final A4 s;
   private final bN l;
   private final bJ g;
   private final bN M;
   private final AQ X;
   private final AQ r;
   private final bu N;
   private final rR Z;
   private final rR q;
   private final rR p;
   private final Lc j;
   private final Sz z;
   private Ff G;
   private TU u;
   private na S;
   private Float I;
   private int a;
   private int D;
   private static final long c = odd.pA(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap f;
   private static final Map h = new HashMap(13);
   private static final long[] k;
   private static final ConcurrentMap o;
   private static final Map v;
   private static final Object[] w = new Object[7];
   private static final String[] A = new String[7];

   public hG() {
      long var1 = c ^ 31648487287838L;
      super(eu.B(b<"s">(30585, 7486351258704384459L ^ var1), false, zO.P).A(false));
      this.R = new AV(this);
      this.s = new A4(this);
      this.l = new bN(
            this,
            N9.N(
               new int[]{
                  b<"s">(4360, 8691822611821819806L ^ var1),
                  b<"s">(2697, 8595440967922117639L ^ var1),
                  b<"s">(90, 871634870251742957L ^ var1),
                  b<"s">(1413, 2082935110250619694L ^ var1),
                  b<"s">(5456, 1952173660904223685L ^ var1)
               }
            )
         )
         .F(5.0)
         .j(2.0)
         .B(10.0)
         .N(0.1)
         .P(a<"o">(6357, 9181159689411156815L ^ var1));
      int[] var10004 = new int[b<"s">(24931, 1552999227679213559L ^ var1)];
      var10004[0] = b<"s">(9123, 3255469522260313365L ^ var1);
      var10004[1] = b<"s">(7633, 6587011197287562073L ^ var1);
      var10004[2] = b<"s">(2697, 8595440967922117639L ^ var1);
      var10004[3] = b<"s">(32187, 5622604974584503047L ^ var1);
      var10004[4] = b<"s">(5456, 1952173660904223685L ^ var1);
      var10004[5] = b<"s">(21328, 8842177686713742816L ^ var1);
      var10004[b<"s">(15779, 8143272601708190521L ^ var1)] = b<"s">(10519, 1646481459846664081L ^ var1);
      var10004[b<"s">(21153, 3183747428171985938L ^ var1)] = b<"s">(8497, 9024744107624449981L ^ var1);
      var10004[b<"s">(26694, 6806567791743045313L ^ var1)] = b<"s">(5456, 1952173660904223685L ^ var1);
      var10004[b<"s">(26392, 7290605228565299639L ^ var1)] = b<"s">(5456, 1952173660904223685L ^ var1);
      var10004[b<"s">(8698, 6410026015091410774L ^ var1)] = b<"s">(9693, 8559130214544753503L ^ var1);
      this.g = new bJ(this, N9.N(var10004)).h(20.0, 20.0).E(1.0).S(20.0).O(1.0).E(a<"o">(2992, 1821088215503849515L ^ var1));
      var10004 = new int[b<"s">(27468, 8510345274573688301L ^ var1)];
      var10004[0] = b<"s">(29857, 287677790666068484L ^ var1);
      var10004[1] = b<"s">(12870, 6005129565252998348L ^ var1);
      var10004[2] = b<"s">(90, 871634870251742957L ^ var1);
      var10004[3] = b<"s">(12870, 6005129565252998348L ^ var1);
      var10004[4] = b<"s">(17258, 5853797156118570478L ^ var1);
      var10004[5] = b<"s">(30061, 5557557344266097615L ^ var1);
      var10004[b<"s">(15779, 8143272601708190521L ^ var1)] = b<"s">(17258, 5853797156118570478L ^ var1);
      var10004[b<"s">(21153, 3183747428171985938L ^ var1)] = b<"s">(21328, 8842177686713742816L ^ var1);
      var10004[b<"s">(26694, 6806567791743045313L ^ var1)] = b<"s">(8717, 284948150080390314L ^ var1);
      var10004[b<"s">(26392, 7290605228565299639L ^ var1)] = b<"s">(5456, 1952173660904223685L ^ var1);
      var10004[b<"s">(8698, 6410026015091410774L ^ var1)] = b<"s">(12870, 6005129565252998348L ^ var1);
      var10004[b<"s">(24931, 1552999227679213559L ^ var1)] = b<"s">(1413, 2082935110250619694L ^ var1);
      var10004[b<"s">(4410, 228301967727458235L ^ var1)] = b<"s">(10358, 7836137656575282887L ^ var1);
      var10004[b<"s">(12354, 4756412195245938410L ^ var1)] = b<"s">(4227, 978016290658776582L ^ var1);
      this.M = new bN(this, N9.N(var10004)).F(8.0).j(4.0).B(20.0).N(0.1).P(a<"o">(6357, 9181159689411156815L ^ var1));
      var10004 = new int[b<"s">(1320, 1151198229466637224L ^ var1)];
      var10004[0] = b<"s">(20731, 2282787022584428110L ^ var1);
      var10004[1] = b<"s">(5456, 1952173660904223685L ^ var1);
      var10004[2] = b<"s">(5456, 1952173660904223685L ^ var1);
      var10004[3] = b<"s">(8497, 9024744107624449981L ^ var1);
      var10004[4] = b<"s">(21328, 8842177686713742816L ^ var1);
      var10004[5] = b<"s">(9652, 2414869017801114378L ^ var1);
      var10004[b<"s">(15779, 8143272601708190521L ^ var1)] = b<"s">(30061, 5557557344266097615L ^ var1);
      var10004[b<"s">(21153, 3183747428171985938L ^ var1)] = b<"s">(17258, 5853797156118570478L ^ var1);
      var10004[b<"s">(26694, 6806567791743045313L ^ var1)] = b<"s">(8497, 9024744107624449981L ^ var1);
      var10004[b<"s">(26392, 7290605228565299639L ^ var1)] = b<"s">(21328, 8842177686713742816L ^ var1);
      var10004[b<"s">(8698, 6410026015091410774L ^ var1)] = b<"s">(25004, 1297138548697335599L ^ var1);
      var10004[b<"s">(24931, 1552999227679213559L ^ var1)] = b<"s">(12870, 6005129565252998348L ^ var1);
      var10004[b<"s">(4410, 228301967727458235L ^ var1)] = b<"s">(6416, 7275362594366291841L ^ var1);
      var10004[b<"s">(12354, 4756412195245938410L ^ var1)] = b<"s">(5456, 1952173660904223685L ^ var1);
      var10004[b<"s">(27468, 8510345274573688301L ^ var1)] = b<"s">(32187, 5622604974584503047L ^ var1);
      var10004[b<"s">(24657, 599767477468104412L ^ var1)] = b<"s">(4227, 978016290658776582L ^ var1);
      var10004[b<"s">(19537, 8298333856254438126L ^ var1)] = b<"s">(12870, 6005129565252998348L ^ var1);
      var10004[b<"s">(29146, 3707501859843872627L ^ var1)] = b<"s">(10005, 2166586905899024808L ^ var1);
      var10004[b<"s">(20213, 4095990071525714018L ^ var1)] = b<"s">(90, 871634870251742957L ^ var1);
      this.X = new AQ(this, N9.N(var10004));
      var10004 = new int[b<"s">(1320, 1151198229466637224L ^ var1)];
      var10004[0] = b<"s">(7048, 8323827738295401776L ^ var1);
      var10004[1] = b<"s">(90, 871634870251742957L ^ var1);
      var10004[2] = b<"s">(7633, 6587011197287562073L ^ var1);
      var10004[3] = b<"s">(2720, 8926274291585870858L ^ var1);
      var10004[4] = b<"s">(21328, 8842177686713742816L ^ var1);
      var10004[5] = b<"s">(9123, 3255469522260313365L ^ var1);
      var10004[b<"s">(15779, 8143272601708190521L ^ var1)] = b<"s">(7633, 6587011197287562073L ^ var1);
      var10004[b<"s">(21153, 3183747428171985938L ^ var1)] = b<"s">(2697, 8595440967922117639L ^ var1);
      var10004[b<"s">(26694, 6806567791743045313L ^ var1)] = b<"s">(32187, 5622604974584503047L ^ var1);
      var10004[b<"s">(26392, 7290605228565299639L ^ var1)] = b<"s">(5456, 1952173660904223685L ^ var1);
      var10004[b<"s">(8698, 6410026015091410774L ^ var1)] = b<"s">(21328, 8842177686713742816L ^ var1);
      var10004[b<"s">(24931, 1552999227679213559L ^ var1)] = b<"s">(10519, 1646481459846664081L ^ var1);
      var10004[b<"s">(4410, 228301967727458235L ^ var1)] = b<"s">(12870, 6005129565252998348L ^ var1);
      var10004[b<"s">(12354, 4756412195245938410L ^ var1)] = b<"s">(9693, 8559130214544753503L ^ var1);
      var10004[b<"s">(27468, 8510345274573688301L ^ var1)] = b<"s">(5456, 1952173660904223685L ^ var1);
      var10004[b<"s">(24657, 599767477468104412L ^ var1)] = b<"s">(20180, 6989783040573450333L ^ var1);
      var10004[b<"s">(19537, 8298333856254438126L ^ var1)] = b<"s">(2697, 8595440967922117639L ^ var1);
      var10004[b<"s">(29146, 3707501859843872627L ^ var1)] = b<"s">(2720, 8926274291585870858L ^ var1);
      var10004[b<"s">(20213, 4095990071525714018L ^ var1)] = b<"s">(29120, 4977413313525651283L ^ var1);
      this.r = new AQ(this, N9.N(var10004));
      var10004 = new int[b<"s">(12354, 4756412195245938410L ^ var1)];
      var10004[0] = b<"s">(11907, 7830755912792983564L ^ var1);
      var10004[1] = b<"s">(32187, 5622604974584503047L ^ var1);
      var10004[2] = b<"s">(4227, 978016290658776582L ^ var1);
      var10004[3] = b<"s">(12870, 6005129565252998348L ^ var1);
      var10004[4] = b<"s">(25269, 3089542522040255525L ^ var1);
      var10004[5] = b<"s">(2697, 8595440967922117639L ^ var1);
      var10004[b<"s">(15779, 8143272601708190521L ^ var1)] = b<"s">(4227, 978016290658776582L ^ var1);
      var10004[b<"s">(21153, 3183747428171985938L ^ var1)] = b<"s">(5456, 1952173660904223685L ^ var1);
      var10004[b<"s">(26694, 6806567791743045313L ^ var1)] = b<"s">(21328, 8842177686713742816L ^ var1);
      var10004[b<"s">(26392, 7290605228565299639L ^ var1)] = b<"s">(6938, 1135777639053557152L ^ var1);
      var10004[b<"s">(8698, 6410026015091410774L ^ var1)] = b<"s">(10358, 7836137656575282887L ^ var1);
      var10004[b<"s">(24931, 1552999227679213559L ^ var1)] = b<"s">(5456, 1952173660904223685L ^ var1);
      var10004[b<"s">(4410, 228301967727458235L ^ var1)] = b<"s">(90, 871634870251742957L ^ var1);
      this.N = new bu(this, N9.N(var10004));
      bu var10003 = this.N;
      var10004 = new int[b<"s">(15779, 8143272601708190521L ^ var1)];
      var10004[0] = b<"s">(11784, 6765566864310913190L ^ var1);
      var10004[1] = b<"s">(90, 871634870251742957L ^ var1);
      var10004[2] = b<"s">(21328, 8842177686713742816L ^ var1);
      var10004[3] = b<"s">(11907, 7830755912792983564L ^ var1);
      var10004[4] = b<"s">(12870, 6005129565252998348L ^ var1);
      var10004[5] = b<"s">(6416, 7275362594366291841L ^ var1);
      this.Z = new rR(var10003, N9.N(var10004));
      var10003 = this.N;
      var10004 = new int[b<"s">(19537, 8298333856254438126L ^ var1)];
      var10004[0] = b<"s">(4360, 8691822611821819806L ^ var1);
      var10004[1] = b<"s">(5456, 1952173660904223685L ^ var1);
      var10004[2] = b<"s">(32187, 5622604974584503047L ^ var1);
      var10004[3] = b<"s">(5456, 1952173660904223685L ^ var1);
      var10004[4] = b<"s">(90, 871634870251742957L ^ var1);
      var10004[5] = b<"s">(4227, 978016290658776582L ^ var1);
      var10004[b<"s">(15779, 8143272601708190521L ^ var1)] = b<"s">(7633, 6587011197287562073L ^ var1);
      var10004[b<"s">(21153, 3183747428171985938L ^ var1)] = b<"s">(2720, 8926274291585870858L ^ var1);
      var10004[b<"s">(26694, 6806567791743045313L ^ var1)] = b<"s">(21328, 8842177686713742816L ^ var1);
      var10004[b<"s">(26392, 7290605228565299639L ^ var1)] = b<"s">(25004, 1297138548697335599L ^ var1);
      var10004[b<"s">(8698, 6410026015091410774L ^ var1)] = b<"s">(2697, 8595440967922117639L ^ var1);
      var10004[b<"s">(24931, 1552999227679213559L ^ var1)] = b<"s">(17258, 5853797156118570478L ^ var1);
      var10004[b<"s">(4410, 228301967727458235L ^ var1)] = b<"s">(2697, 8595440967922117639L ^ var1);
      var10004[b<"s">(12354, 4756412195245938410L ^ var1)] = b<"s">(1413, 2082935110250619694L ^ var1);
      var10004[b<"s">(27468, 8510345274573688301L ^ var1)] = b<"s">(5456, 1952173660904223685L ^ var1);
      var10004[b<"s">(24657, 599767477468104412L ^ var1)] = b<"s">(9693, 8559130214544753503L ^ var1);
      this.q = new rR(var10003, N9.N(var10004));
      var10003 = this.N;
      var10004 = new int[b<"s">(19537, 8298333856254438126L ^ var1)];
      var10004[0] = b<"s">(29857, 287677790666068484L ^ var1);
      var10004[1] = b<"s">(10005, 2166586905899024808L ^ var1);
      var10004[2] = b<"s">(25269, 3089542522040255525L ^ var1);
      var10004[3] = b<"s">(12870, 6005129565252998348L ^ var1);
      var10004[4] = b<"s">(90, 871634870251742957L ^ var1);
      var10004[5] = b<"s">(1413, 2082935110250619694L ^ var1);
      var10004[b<"s">(15779, 8143272601708190521L ^ var1)] = b<"s">(21328, 8842177686713742816L ^ var1);
      var10004[b<"s">(21153, 3183747428171985938L ^ var1)] = b<"s">(17945, 5317127179497644217L ^ var1);
      var10004[b<"s">(26694, 6806567791743045313L ^ var1)] = b<"s">(2697, 8595440967922117639L ^ var1);
      var10004[b<"s">(26392, 7290605228565299639L ^ var1)] = b<"s">(32187, 5622604974584503047L ^ var1);
      var10004[b<"s">(8698, 6410026015091410774L ^ var1)] = b<"s">(17610, 683773836609823320L ^ var1);
      var10004[b<"s">(24931, 1552999227679213559L ^ var1)] = b<"s">(20180, 6989783040573450333L ^ var1);
      var10004[b<"s">(4410, 228301967727458235L ^ var1)] = b<"s">(2697, 8595440967922117639L ^ var1);
      var10004[b<"s">(12354, 4756412195245938410L ^ var1)] = b<"s">(6416, 7275362594366291841L ^ var1);
      var10004[b<"s">(27468, 8510345274573688301L ^ var1)] = b<"s">(9693, 8559130214544753503L ^ var1);
      var10004[b<"s">(24657, 599767477468104412L ^ var1)] = b<"s">(29120, 4977413313525651283L ^ var1);
      this.p = new rR(var10003, N9.N(var10004));
      this.j = new Lc();
      this.z = new Sz(this, HK.G, this.g.L(0), this.g.L(1), false);
      this.a = n + 1;
      this.D = E + 1;
      this.g.Z(() -> this.z.v(HK.G, this.g.L(0), this.g.L(1)));
      this.s.z().a();
   }

   @Override
   public void R() {
      try {
         if (an.L.B() != null) {
            this.u = TU.L(an.L.B().a() - 180.0F, 90.0F);
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      this.G = null;
      super.R();
   }

   @Override
   public void W() {
      super.W();
      this.z.close();
      this.w(new Object[0]);
      this.s.r();
   }

   @EventHandler
   public void b(Yo var1) {
      long var2 = c ^ 114728687360588L;

      try {
         if (var1.i() instanceof bz) {
            this.D = b<"s">(1953, 7749403585036359511L ^ var2);
         }
      } catch (Pl var4) {
         throw c<"Ù">(var4, -945055227807600267L, var2);
      }
   }

   @EventHandler
   public void N(Ji var1) {
      long var2 = c ^ 111912743344930L;

      try {
         if (!this.k()) {
            return;
         }
      } catch (Pl var4) {
         throw c<"Ù">(var4, 3714467865295925275L, var2);
      }

      try {
         if (var1.T() != an.L.B()) {
            return;
         }
      } catch (Pl var5) {
         throw c<"Ù">(var5, 3714467865295925275L, var2);
      }

      this.a = b<"s">(1953, 7749397605025371705L ^ var2);
   }

   @EventHandler(priority = Priority.LOW)
   public void m(YV param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/hG.c J
      // 003: ldc2_w 89926013647242
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5846966655279892350
      // 00b: lload 2
      // 00c: invokedynamic Ù (JJ)[I bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 4
      // 016: ifnonnull 03d
      // 019: invokevirtual a/hG.k ()Z
      // 01c: ifne 03c
      // 01f: goto 02c
      // 022: ldc2_w 5846873905768714931
      // 025: lload 2
      // 026: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: athrow
      // 02c: aload 0
      // 02d: aconst_null
      // 02e: putfield a/hG.S La/na;
      // 031: return
      // 032: ldc2_w 5846873905768714931
      // 035: lload 2
      // 036: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: aload 0
      // 03d: aload 1
      // 03e: invokevirtual a/YV.y ()La/tS;
      // 041: invokestatic a/yt.F (La/tS;)Z
      // 044: ifeq 05f
      // 047: aload 0
      // 048: getfield a/hG.j La/Lc;
      // 04b: aload 1
      // 04c: invokevirtual a/YV.y ()La/tS;
      // 04f: invokevirtual a/Lc.M (La/tS;)La/na;
      // 052: goto 060
      // 055: ldc2_w 5846873905768714931
      // 058: lload 2
      // 059: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: aconst_null
      // 060: putfield a/hG.S La/na;
      // 063: aload 0
      // 064: getfield a/hG.I Ljava/lang/Float;
      // 067: ifnull 102
      // 06a: aload 1
      // 06b: invokevirtual a/YV.L ()Z
      // 06e: aload 4
      // 070: ifnonnull 0aa
      // 073: goto 080
      // 076: ldc2_w 5846873905768714931
      // 079: lload 2
      // 07a: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: ifeq 102
      // 083: goto 090
      // 086: ldc2_w 5846873905768714931
      // 089: lload 2
      // 08a: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: getstatic a/an.L La/mx;
      // 093: invokeinterface a/mx.B ()La/z1; 1
      // 098: invokeinterface a/z1.S ()Z 1
      // 09d: goto 0aa
      // 0a0: ldc2_w 5846873905768714931
      // 0a3: lload 2
      // 0a4: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 4
      // 0ac: ifnonnull 0ed
      // 0af: ifeq 102
      // 0b2: goto 0bf
      // 0b5: ldc2_w 5846873905768714931
      // 0b8: lload 2
      // 0b9: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: invokestatic a/_P.n ()La/ER;
      // 0c2: invokevirtual a/ER.y ()La/TU;
      // 0c5: invokevirtual a/TU.b ()F
      // 0c8: aload 0
      // 0c9: getfield a/hG.I Ljava/lang/Float;
      // 0cc: invokevirtual java/lang/Float.floatValue ()F
      // 0cf: invokestatic a/F7.V (FF)F
      // 0d2: invokestatic java/lang/Math.abs (F)F
      // 0d5: aload 0
      // 0d6: getfield a/hG.R La/AV;
      // 0d9: invokevirtual a/AV.n ()La/bN;
      // 0dc: invokevirtual a/bN.O ()F
      // 0df: fcmpl
      // 0e0: goto 0ed
      // 0e3: ldc2_w 5846873905768714931
      // 0e6: lload 2
      // 0e7: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: ifle 102
      // 0f0: aload 1
      // 0f1: bipush 0
      // 0f2: invokevirtual a/YV.N (Z)V
      // 0f5: goto 102
      // 0f8: ldc2_w 5846873905768714931
      // 0fb: lload 2
      // 0fc: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: return
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 22): 22 a/Pl
      // try (27 -> 37): 37 a/Pl
      // try (42 -> 50): 51 a/Pl
      // try (46 -> 56): 57 a/Pl
      // try (55 -> 64): 65 a/Pl
      // try (69 -> 72): 73 a/Pl
      // try (71 -> 90): 91 a/Pl
      // try (95 -> 99): 100 a/Pl
   }

   @EventHandler
   public void i(Y4 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/hG.c J
      // 003: ldc2_w 91378918763842
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 122153718104371
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 72423790847450
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 67601189379743
      // 01b: lxor
      // 01c: lstore 8
      // 01e: dup2
      // 01f: ldc2_w 59885539037076
      // 022: lxor
      // 023: dup2
      // 024: bipush 48
      // 026: lushr
      // 027: l2i
      // 028: istore 10
      // 02a: dup2
      // 02b: bipush 16
      // 02d: lshl
      // 02e: bipush 16
      // 030: lushr
      // 031: lstore 11
      // 033: pop2
      // 034: pop2
      // 035: ldc2_w 426887466140849078
      // 038: lload 2
      // 039: invokedynamic Ù (JJ)[I bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: astore 13
      // 040: aload 0
      // 041: aload 13
      // 043: ifnonnull 072
      // 046: invokevirtual a/hG.k ()Z
      // 049: ifne 06c
      // 04c: goto 059
      // 04f: ldc2_w 426793050107217531
      // 052: lload 2
      // 053: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: aload 0
      // 05a: bipush 0
      // 05b: anewarray 392
      // 05e: invokevirtual a/hG.w ([Ljava/lang/Object;)V
      // 061: return
      // 062: ldc2_w 426793050107217531
      // 065: lload 2
      // 066: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 0
      // 06d: aconst_null
      // 06e: putfield a/hG.I Ljava/lang/Float;
      // 071: aload 0
      // 072: lload 6
      // 074: bipush 1
      // 075: anewarray 392
      // 078: dup_x2
      // 079: dup_x2
      // 07a: pop
      // 07b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07e: bipush 0
      // 07f: swap
      // 080: aastore
      // 081: invokevirtual a/hG.S ([Ljava/lang/Object;)Z
      // 084: aload 13
      // 086: ifnonnull 0dc
      // 089: ifne 0ac
      // 08c: goto 099
      // 08f: ldc2_w 426793050107217531
      // 092: lload 2
      // 093: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 0
      // 09a: bipush 0
      // 09b: anewarray 392
      // 09e: invokevirtual a/hG.C ([Ljava/lang/Object;)V
      // 0a1: return
      // 0a2: ldc2_w 426793050107217531
      // 0a5: lload 2
      // 0a6: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: getstatic a/an.L La/mx;
      // 0af: invokeinterface a/mx.j ()La/CE2; 1
      // 0b4: getstatic a/an.L La/mx;
      // 0b7: invokeinterface a/mx.B ()La/z1; 1
      // 0bc: getstatic a/an.L La/mx;
      // 0bf: invokeinterface a/mx.B ()La/z1; 1
      // 0c4: invokeinterface a/z1.r ()La/W5; 1
      // 0c9: dconst_0
      // 0ca: aload 0
      // 0cb: getfield a/hG.M La/bN;
      // 0ce: invokevirtual a/bN.O ()F
      // 0d1: fneg
      // 0d2: f2d
      // 0d3: dconst_0
      // 0d4: invokevirtual a/W5.N (DDD)La/W5;
      // 0d7: invokeinterface a/CE2.X (La/SI;La/W5;)Z 3
      // 0dc: istore 14
      // 0de: iload 14
      // 0e0: ifne 0ee
      // 0e3: return
      // 0e4: ldc2_w 426793050107217531
      // 0e7: lload 2
      // 0e8: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 0
      // 0ef: lload 8
      // 0f1: bipush 1
      // 0f2: anewarray 392
      // 0f5: dup_x2
      // 0f6: dup_x2
      // 0f7: pop
      // 0f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fb: bipush 0
      // 0fc: swap
      // 0fd: aastore
      // 0fe: invokevirtual a/hG.H ([Ljava/lang/Object;)La/mz;
      // 101: astore 15
      // 103: aload 15
      // 105: aload 13
      // 107: ifnonnull 12f
      // 10a: ifnonnull 12d
      // 10d: goto 11a
      // 110: ldc2_w 426793050107217531
      // 113: lload 2
      // 114: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: aload 0
      // 11b: bipush 0
      // 11c: anewarray 392
      // 11f: invokevirtual a/hG.C ([Ljava/lang/Object;)V
      // 122: return
      // 123: ldc2_w 426793050107217531
      // 126: lload 2
      // 127: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: aload 15
      // 12f: invokestatic a/wX.h (La/CR;)La/wX;
      // 132: astore 16
      // 134: aload 16
      // 136: invokestatic a/jF.i (La/wX;)La/jF;
      // 139: aload 0
      // 13a: iload 10
      // 13c: i2c
      // 13d: lload 11
      // 13f: invokedynamic test (La/hG;CJ)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/hG.lambda$onRotatedInput$0 (CJLa/iq;)Z, (La/iq;)Z ]
      // 144: invokevirtual a/jF.J (Ljava/util/function/Predicate;)La/jF;
      // 147: invokevirtual a/jF.k ()La/mK;
      // 14a: astore 17
      // 14c: aload 17
      // 14e: aload 13
      // 150: ifnonnull 178
      // 153: ifnonnull 176
      // 156: goto 163
      // 159: ldc2_w 426793050107217531
      // 15c: lload 2
      // 15d: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: aload 0
      // 164: bipush 0
      // 165: anewarray 392
      // 168: invokevirtual a/hG.C ([Ljava/lang/Object;)V
      // 16b: return
      // 16c: ldc2_w 426793050107217531
      // 16f: lload 2
      // 170: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: athrow
      // 176: aload 17
      // 178: invokevirtual a/mK.mc ()La/lz;
      // 17b: astore 18
      // 17d: aload 13
      // 17f: aload 18
      // 181: invokevirtual a/lz.b ()La/wX;
      // 184: aload 18
      // 186: invokevirtual a/lz.w ()La/iq;
      // 189: getstatic a/an.L La/mx;
      // 18c: invokeinterface a/mx.B ()La/z1; 1
      // 191: invokeinterface a/z1.M ()La/mz; 1
      // 196: aload 0
      // 197: getfield a/hG.S La/na;
      // 19a: invokestatic a/S8.k (La/wX;La/iq;La/mz;La/na;)La/mz;
      // 19d: astore 19
      // 19f: ifnonnull 1f4
      // 1a2: aload 19
      // 1a4: ifnonnull 1c7
      // 1a7: goto 1b4
      // 1aa: ldc2_w 426793050107217531
      // 1ad: lload 2
      // 1ae: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: athrow
      // 1b4: aload 0
      // 1b5: bipush 0
      // 1b6: anewarray 392
      // 1b9: invokevirtual a/hG.C ([Ljava/lang/Object;)V
      // 1bc: return
      // 1bd: ldc2_w 426793050107217531
      // 1c0: lload 2
      // 1c1: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: athrow
      // 1c7: aload 0
      // 1c8: aload 19
      // 1ca: invokestatic a/TU.S (La/mz;)La/TU;
      // 1cd: putfield a/hG.u La/TU;
      // 1d0: aload 0
      // 1d1: new a/Ff
      // 1d4: dup
      // 1d5: aload 18
      // 1d7: invokevirtual a/lz.b ()La/wX;
      // 1da: aload 16
      // 1dc: aload 18
      // 1de: invokevirtual a/lz.w ()La/iq;
      // 1e1: aload 18
      // 1e3: invokevirtual a/lz.b ()La/wX;
      // 1e6: invokevirtual a/wX.O ()I
      // 1e9: i2d
      // 1ea: aload 0
      // 1eb: getfield a/hG.u La/TU;
      // 1ee: invokespecial a/Ff.<init> (La/wX;La/wX;La/iq;DLa/TU;)V
      // 1f1: putfield a/hG.G La/Ff;
      // 1f4: aload 0
      // 1f5: getfield a/hG.u La/TU;
      // 1f8: astore 20
      // 1fa: aload 0
      // 1fb: getfield a/hG.X La/AQ;
      // 1fe: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 201: checkcast java/lang/Boolean
      // 204: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 207: dup
      // 208: istore 21
      // 20a: aload 13
      // 20c: ifnonnull 253
      // 20f: ifeq 236
      // 212: goto 21f
      // 215: ldc2_w 426793050107217531
      // 218: lload 2
      // 219: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: athrow
      // 21f: iload 21
      // 221: sipush 4861
      // 224: ldc2_w 505924346273592618
      // 227: lload 2
      // 228: lxor
      // 229: invokedynamic s (IJ)I bsm=a/hG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: ixor
      // 22f: istore 22
      // 231: aload 13
      // 233: ifnull 3ab
      // 236: iload 21
      // 238: sipush 11404
      // 23b: ldc2_w 4683758526218423165
      // 23e: lload 2
      // 23f: lxor
      // 240: invokedynamic s (IJ)I bsm=a/hG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: ixor
      // 246: goto 253
      // 249: ldc2_w 426793050107217531
      // 24c: lload 2
      // 24d: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: athrow
      // 253: istore 22
      // 255: aload 13
      // 257: ifnull 3ab
      // 25a: getstatic a/an.L La/mx;
      // 25d: invokeinterface a/mx.B ()La/z1; 1
      // 262: invokeinterface a/z1.S ()Z 1
      // 267: dup
      // 268: aload 13
      // 26a: ifnonnull 2b2
      // 26d: goto 27a
      // 270: ldc2_w 426793050107217531
      // 273: lload 2
      // 274: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: athrow
      // 27a: istore 21
      // 27c: ifeq 296
      // 27f: iload 21
      // 281: sipush 4834
      // 284: ldc2_w 4367403161372259594
      // 287: lload 2
      // 288: lxor
      // 289: invokedynamic s (IJ)I bsm=a/hG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: ixor
      // 28f: istore 22
      // 291: aload 13
      // 293: ifnull 3ab
      // 296: iload 21
      // 298: sipush 8058
      // 29b: ldc2_w 2758754871036737695
      // 29e: lload 2
      // 29f: lxor
      // 2a0: invokedynamic s (IJ)I bsm=a/hG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: goto 2b2
      // 2a8: ldc2_w 426793050107217531
      // 2ab: lload 2
      // 2ac: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: athrow
      // 2b2: ixor
      // 2b3: istore 22
      // 2b5: aload 13
      // 2b7: ifnull 3ab
      // 2ba: getstatic a/CP.JUMP La/CP;
      // 2bd: invokestatic a/ei.C (La/CP;)Z
      // 2c0: aload 13
      // 2c2: ifnonnull 2fa
      // 2c5: goto 2d2
      // 2c8: ldc2_w 426793050107217531
      // 2cb: lload 2
      // 2cc: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: athrow
      // 2d2: ifeq 385
      // 2d5: goto 2e2
      // 2d8: ldc2_w 426793050107217531
      // 2db: lload 2
      // 2dc: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: athrow
      // 2e2: invokestatic a/yt.G ()Z
      // 2e5: aload 13
      // 2e7: ifnonnull 331
      // 2ea: goto 2f7
      // 2ed: ldc2_w 426793050107217531
      // 2f0: lload 2
      // 2f1: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: athrow
      // 2f7: dup
      // 2f8: istore 21
      // 2fa: ifeq 314
      // 2fd: iload 21
      // 2ff: sipush 20364
      // 302: ldc2_w 4572196462293067894
      // 305: lload 2
      // 306: lxor
      // 307: invokedynamic s (IJ)I bsm=a/hG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30c: ixor
      // 30d: istore 22
      // 30f: aload 13
      // 311: ifnull 3ab
      // 314: iload 21
      // 316: sipush 20450
      // 319: ldc2_w 2364248644385581061
      // 31c: lload 2
      // 31d: lxor
      // 31e: invokedynamic s (IJ)I bsm=a/hG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: ixor
      // 324: goto 331
      // 327: ldc2_w 426793050107217531
      // 32a: lload 2
      // 32b: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: athrow
      // 331: istore 22
      // 333: aload 13
      // 335: ifnull 3ab
      // 338: aload 0
      // 339: getstatic a/an.L La/mx;
      // 33c: invokeinterface a/mx.B ()La/z1; 1
      // 341: invokeinterface a/z1.O ()La/mz; 1
      // 346: lload 4
      // 348: dup2_x1
      // 349: pop2
      // 34a: invokestatic a/yt.s ()F
      // 34d: bipush 3
      // 34e: anewarray 392
      // 351: dup_x1
      // 352: swap
      // 353: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 356: bipush 2
      // 357: swap
      // 358: aastore
      // 359: dup_x1
      // 35a: swap
      // 35b: bipush 1
      // 35c: swap
      // 35d: aastore
      // 35e: dup_x2
      // 35f: dup_x2
      // 360: pop
      // 361: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 364: bipush 0
      // 365: swap
      // 366: aastore
      // 367: invokestatic a/hG.z ([Ljava/lang/Object;)F
      // 36a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 36d: putfield a/hG.I Ljava/lang/Float;
      // 370: aload 0
      // 371: getfield a/hG.I Ljava/lang/Float;
      // 374: invokevirtual java/lang/Float.floatValue ()F
      // 377: invokestatic a/_P.n ()La/ER;
      // 37a: invokevirtual a/ER.y ()La/TU;
      // 37d: invokevirtual a/TU.i ()F
      // 380: invokestatic a/TU.L (FF)La/TU;
      // 383: astore 20
      // 385: aload 20
      // 387: ifnull 3aa
      // 38a: invokestatic a/_P.n ()La/ER;
      // 38d: aload 0
      // 38e: aload 20
      // 390: aload 0
      // 391: getfield a/hG.R La/AV;
      // 394: invokevirtual a/AV.Q ()La/DC;
      // 397: getstatic a/Priority.CRUCIAL La/Priority;
      // 39a: invokevirtual a/ER.s (Ljava/lang/Object;La/TU;La/DC;La/Priority;)V
      // 39d: goto 3aa
      // 3a0: ldc2_w 426793050107217531
      // 3a3: lload 2
      // 3a4: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: athrow
      // 3aa: return
      // 3ab: iload 22
      // 3ad: iload 21
      // 3af: ixor
      // 3b0: sipush 11404
      // 3b3: ldc2_w 4683758526218423165
      // 3b6: lload 2
      // 3b7: lxor
      // 3b8: invokedynamic s (IJ)I bsm=a/hG.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: ixor
      // 3be: tableswitch 38 0 5 -57 -356 -57 -260 -134 -57
      // 3e4: aconst_null
      // 3e5: athrow
      // try (37 -> 42): 43 a/Pl
      // try (40 -> 52): 52 a/Pl
      // try (60 -> 74): 75 a/Pl
      // try (73 -> 84): 84 a/Pl
      // try (105 -> 108): 108 a/Pl
      // try (125 -> 129): 130 a/Pl
      // try (128 -> 139): 139 a/Pl
      // try (156 -> 160): 161 a/Pl
      // try (159 -> 170): 170 a/Pl
      // try (189 -> 192): 193 a/Pl
      // try (190 -> 202): 202 a/Pl
      // try (236 -> 239): 240 a/Pl
      // try (252 -> 261): 262 a/Pl
      // try (267 -> 275): 276 a/Pl
      // try (290 -> 298): 299 a/Pl
      // try (305 -> 311): 312 a/Pl
      // try (307 -> 317): 318 a/Pl
      // try (316 -> 325): 326 a/Pl
      // try (341 -> 350): 351 a/Pl
      // try (397 -> 407): 408 a/Pl
   }

   @EventHandler
   public void p(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/hG.c J
      // 003: ldc2_w 96624627786216
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 113002560414550
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 76023491209584
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: ldc2_w -8554975510792773860
      // 01b: lload 2
      // 01c: invokedynamic Ù (JJ)[I bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 8
      // 023: aload 0
      // 024: aload 8
      // 026: ifnonnull 057
      // 029: getfield a/hG.D I
      // 02c: getstatic a/hG.E I
      // 02f: if_icmpgt 056
      // 032: goto 03f
      // 035: ldc2_w -8555076781519107375
      // 038: lload 2
      // 039: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: athrow
      // 03f: aload 0
      // 040: dup
      // 041: getfield a/hG.D I
      // 044: bipush 1
      // 045: iadd
      // 046: putfield a/hG.D I
      // 049: goto 056
      // 04c: ldc2_w -8555076781519107375
      // 04f: lload 2
      // 050: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 0
      // 057: aload 8
      // 059: ifnonnull 08a
      // 05c: getfield a/hG.a I
      // 05f: getstatic a/hG.n I
      // 062: if_icmpgt 089
      // 065: goto 072
      // 068: ldc2_w -8555076781519107375
      // 06b: lload 2
      // 06c: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 0
      // 073: dup
      // 074: getfield a/hG.a I
      // 077: bipush 1
      // 078: iadd
      // 079: putfield a/hG.a I
      // 07c: goto 089
      // 07f: ldc2_w -8555076781519107375
      // 082: lload 2
      // 083: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: aload 0
      // 08a: aload 8
      // 08c: ifnonnull 0b7
      // 08f: invokevirtual a/hG.k ()Z
      // 092: ifeq 0b6
      // 095: goto 0a2
      // 098: ldc2_w -8555076781519107375
      // 09b: lload 2
      // 09c: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: aload 0
      // 0a3: getfield a/hG.z La/Sz;
      // 0a6: invokevirtual a/Sz.K ()V
      // 0a9: goto 0b6
      // 0ac: ldc2_w -8555076781519107375
      // 0af: lload 2
      // 0b0: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: aload 0
      // 0b7: aload 8
      // 0b9: ifnonnull 0ec
      // 0bc: lload 6
      // 0be: bipush 1
      // 0bf: anewarray 392
      // 0c2: dup_x2
      // 0c3: dup_x2
      // 0c4: pop
      // 0c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c8: bipush 0
      // 0c9: swap
      // 0ca: aastore
      // 0cb: invokevirtual a/hG.S ([Ljava/lang/Object;)Z
      // 0ce: ifeq 0f2
      // 0d1: goto 0de
      // 0d4: ldc2_w -8555076781519107375
      // 0d7: lload 2
      // 0d8: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 0
      // 0df: goto 0ec
      // 0e2: ldc2_w -8555076781519107375
      // 0e5: lload 2
      // 0e6: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: getfield a/hG.G La/Ff;
      // 0ef: ifnonnull 0fd
      // 0f2: return
      // 0f3: ldc2_w -8555076781519107375
      // 0f6: lload 2
      // 0f7: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: getstatic a/an.L La/mx;
      // 100: invokeinterface a/mx.B ()La/z1; 1
      // 105: invokestatic a/F2.o (La/SI;)La/F2;
      // 108: invokestatic a/_P.n ()La/ER;
      // 10b: invokevirtual a/ER.y ()La/TU;
      // 10e: invokevirtual a/F2.F (La/TU;)La/F2;
      // 111: getstatic a/an.L La/mx;
      // 114: invokeinterface a/mx.B ()La/z1; 1
      // 119: invokeinterface a/z1.O ()D 1
      // 11e: invokevirtual a/F2.n (D)La/F2;
      // 121: invokevirtual a/F2.W ()La/F2;
      // 124: invokevirtual a/F2.X ()La/lz;
      // 127: astore 9
      // 129: aload 9
      // 12b: ifnonnull 139
      // 12e: return
      // 12f: ldc2_w -8555076781519107375
      // 132: lload 2
      // 133: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: aload 0
      // 13a: aload 8
      // 13c: ifnonnull 165
      // 13f: getfield a/hG.G La/Ff;
      // 142: aload 9
      // 144: invokevirtual a/Ff.c (La/lz;)Z
      // 147: ifeq 176
      // 14a: goto 157
      // 14d: ldc2_w -8555076781519107375
      // 150: lload 2
      // 151: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: aload 0
      // 158: goto 165
      // 15b: ldc2_w -8555076781519107375
      // 15e: lload 2
      // 15f: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: getfield a/hG.z La/Sz;
      // 168: aload 0
      // 169: aload 9
      // 16b: lload 4
      // 16d: invokedynamic getAsBoolean (La/hG;La/lz;J)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, a/hG.lambda$onTick$0 (La/lz;J)Z, ()Z ]
      // 172: invokevirtual a/Sz.t (Ljava/util/function/BooleanSupplier;)I
      // 175: pop
      // 176: return
      // try (18 -> 24): 25 a/Pl
      // try (21 -> 35): 36 a/Pl
      // try (41 -> 46): 47 a/Pl
      // try (43 -> 57): 58 a/Pl
      // try (63 -> 67): 68 a/Pl
      // try (65 -> 75): 76 a/Pl
      // try (81 -> 95): 96 a/Pl
      // try (83 -> 101): 102 a/Pl
      // try (106 -> 109): 109 a/Pl
      // try (126 -> 129): 129 a/Pl
      // try (133 -> 140): 141 a/Pl
      // try (136 -> 146): 147 a/Pl
   }

   private boolean N(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/hG.c J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w -6916161165300664738
      // 015: lload 2
      // 016: invokedynamic Ù (JJ)[I bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: bipush 1
      // 01c: istore 5
      // 01e: astore 4
      // 020: aload 0
      // 021: aload 4
      // 023: ifnonnull 075
      // 026: getfield a/hG.Z La/rR;
      // 029: invokevirtual a/rR.P ()Z
      // 02c: ifeq 074
      // 02f: goto 03c
      // 032: ldc2_w -6916400965910420589
      // 035: lload 2
      // 036: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: getstatic a/an.L La/mx;
      // 03f: invokeinterface a/mx.B ()La/z1; 1
      // 044: invokeinterface a/z1.S ()Z 1
      // 049: lconst_1
      // 04a: lload 2
      // 04b: lcmp
      // 04c: ifgt 093
      // 04f: aload 4
      // 051: ifnonnull 093
      // 054: goto 061
      // 057: ldc2_w -6916400965910420589
      // 05a: lload 2
      // 05b: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: ifeq 074
      // 064: goto 071
      // 067: ldc2_w -6916400965910420589
      // 06a: lload 2
      // 06b: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: bipush 0
      // 072: istore 5
      // 074: aload 0
      // 075: getfield a/hG.q La/rR;
      // 078: lconst_1
      // 079: lload 2
      // 07a: lcmp
      // 07b: ifge 0c6
      // 07e: aload 4
      // 080: ifnonnull 0c6
      // 083: invokevirtual a/rR.P ()Z
      // 086: goto 093
      // 089: ldc2_w -6916400965910420589
      // 08c: lload 2
      // 08d: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: ifeq 0c2
      // 096: aload 0
      // 097: aload 4
      // 099: ifnonnull 0c3
      // 09c: goto 0a9
      // 09f: ldc2_w -6916400965910420589
      // 0a2: lload 2
      // 0a3: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: getfield a/hG.a I
      // 0ac: getstatic a/hG.n I
      // 0af: if_icmple 0c2
      // 0b2: goto 0bf
      // 0b5: ldc2_w -6916400965910420589
      // 0b8: lload 2
      // 0b9: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: bipush 0
      // 0c0: istore 5
      // 0c2: aload 0
      // 0c3: getfield a/hG.p La/rR;
      // 0c6: invokevirtual a/rR.P ()Z
      // 0c9: aload 4
      // 0cb: ifnonnull 12a
      // 0ce: ifeq 128
      // 0d1: goto 0de
      // 0d4: ldc2_w -6916400965910420589
      // 0d7: lload 2
      // 0d8: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: fconst_0
      // 0df: getstatic a/an.L La/mx;
      // 0e2: invokeinterface a/mx.B ()La/z1; 1
      // 0e7: invokeinterface a/z1.a ()F 1
      // 0ec: invokestatic a/mz.D (FF)La/mz;
      // 0ef: getstatic a/an.L La/mx;
      // 0f2: invokeinterface a/mx.B ()La/z1; 1
      // 0f7: invokeinterface a/z1.O ()La/mz; 1
      // 0fc: invokevirtual a/mz.J (La/mz;)D
      // 0ff: ldc2_w -1.0E-5
      // 102: dcmpl
      // 103: aload 4
      // 105: ifnonnull 12a
      // 108: goto 115
      // 10b: ldc2_w -6916400965910420589
      // 10e: lload 2
      // 10f: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: iflt 128
      // 118: goto 125
      // 11b: ldc2_w -6916400965910420589
      // 11e: lload 2
      // 11f: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: bipush 0
      // 126: istore 5
      // 128: iload 5
      // 12a: ireturn
      // try (18 -> 24): 25 a/Pl
      // try (21 -> 38): 39 a/Pl
      // try (29 -> 44): 45 a/Pl
      // try (52 -> 60): 61 a/Pl
      // try (65 -> 69): 70 a/Pl
      // try (66 -> 77): 78 a/Pl
      // try (86 -> 90): 91 a/Pl
      // try (89 -> 108): 109 a/Pl
      // try (95 -> 114): 115 a/Pl
   }

   private mz F(Object[] var1) {
      long var2 = (Long)var1[3];
      mz var6 = (mz)var1[0];
      var2 = c ^ var2;
      int[] var10000 = c<"Ù">(-8704707480332021400L, var2);
      mz var8 = var6.x(0.0, -1.0, 0.0);
      mz var9 = null;
      int[] var7 = var10000;
      double var10 = Double.POSITIVE_INFINITY;
      double var12 = this.l.f() * this.l.f();
      Iterator var14 = ((Iterable)var1[1]).iterator();

      while (true) {
         if (var14.hasNext()) {
            var22 = (mz)var14.next();
            if (var7 != null) {
               break;
            }

            mz var15 = var22;

            label62: {
               try {
                  double var24;
                  var23 = (var24 = var6.Q(var15) - var12) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
                  if (var2 <= -1487528346268263024L || var7 != null) {
                     break label62;
                  }

                  if (var23 > 0) {
                     continue;
                  }
               } catch (Pl var20) {
                  throw c<"Ù">(var20, -8704763954552601435L, var2);
               }

               var23 = ((Predicate)var1[2]).test(var15);
            }

            try {
               if (var23 == 0 && var7 == null) {
                  continue;
               }
            } catch (Pl var19) {
               throw c<"Ù">(var19, -8704763954552601435L, var2);
            }

            double var16 = var15.Q(var8);

            label48: {
               label47: {
                  try {
                     if (var7 != null) {
                        break label47;
                     }

                     if (!(var16 < var10)) {
                        break label48;
                     }
                  } catch (Pl var18) {
                     throw c<"Ù">(var18, -8704763954552601435L, var2);
                  }

                  var9 = var15;
               }

               var10 = var16;
            }

            if (var7 == null) {
               continue;
            }
         }

         if (var2 > 1L) {
            var22 = var9;
            break;
         }
      }

      return var22;
   }

   private boolean S(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/hG.c J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 137741880418213
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 6793511108658
      // 01e: lxor
      // 01f: lstore 6
      // 021: pop2
      // 022: ldc2_w -8603639403115061565
      // 025: lload 2
      // 026: invokedynamic Ù (JJ)[I bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: invokestatic a/_P.l ()La/dh;
      // 02e: astore 9
      // 030: astore 8
      // 032: aload 0
      // 033: invokevirtual a/hG.k ()Z
      // 036: aload 8
      // 038: ifnonnull 05f
      // 03b: ifeq 164
      // 03e: goto 04b
      // 041: ldc2_w -8603733003037930738
      // 044: lload 2
      // 045: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: invokestatic a/_P.u ()La/wJ;
      // 04e: aload 0
      // 04f: invokevirtual a/wJ.b (Ljava/lang/Object;)Z
      // 052: goto 05f
      // 055: ldc2_w -8603733003037930738
      // 058: lload 2
      // 059: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: aload 8
      // 061: lload 2
      // 062: lconst_0
      // 063: lcmp
      // 064: iflt 08d
      // 067: ifnonnull 08b
      // 06a: ifne 164
      // 06d: goto 07a
      // 070: ldc2_w -8603733003037930738
      // 073: lload 2
      // 074: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 0
      // 07b: getfield a/hG.D I
      // 07e: goto 08b
      // 081: ldc2_w -8603733003037930738
      // 084: lload 2
      // 085: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: aload 8
      // 08d: ifnonnull 0d1
      // 090: getstatic a/hG.E I
      // 093: if_icmple 164
      // 096: goto 0a3
      // 099: ldc2_w -8603733003037930738
      // 09c: lload 2
      // 09d: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 9
      // 0a5: aload 0
      // 0a6: lconst_0
      // 0a7: lload 2
      // 0a8: lcmp
      // 0a9: ifge 0e4
      // 0ac: aload 8
      // 0ae: ifnonnull 0e4
      // 0b1: goto 0be
      // 0b4: ldc2_w -8603733003037930738
      // 0b7: lload 2
      // 0b8: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: getstatic a/CEb.x La/CEb;
      // 0c1: invokevirtual a/dh.w (Ljava/lang/Object;La/CEb;)Z
      // 0c4: goto 0d1
      // 0c7: ldc2_w -8603733003037930738
      // 0ca: lload 2
      // 0cb: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: ifeq 164
      // 0d4: aload 9
      // 0d6: aload 0
      // 0d7: goto 0e4
      // 0da: ldc2_w -8603733003037930738
      // 0dd: lload 2
      // 0de: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: getstatic a/CEb.W La/CEb;
      // 0e7: invokevirtual a/dh.w (Ljava/lang/Object;La/CEb;)Z
      // 0ea: aload 8
      // 0ec: ifnonnull 139
      // 0ef: ifeq 164
      // 0f2: goto 0ff
      // 0f5: ldc2_w -8603733003037930738
      // 0f8: lload 2
      // 0f9: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 0
      // 100: ldc2_w 3179644549817797354
      // 103: lload 2
      // 104: lcmp
      // 105: iflt 13d
      // 108: aload 8
      // 10a: ifnonnull 13d
      // 10d: goto 11a
      // 110: ldc2_w -8603733003037930738
      // 113: lload 2
      // 114: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: lload 6
      // 11c: bipush 1
      // 11d: anewarray 392
      // 120: dup_x2
      // 121: dup_x2
      // 122: pop
      // 123: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 126: bipush 0
      // 127: swap
      // 128: aastore
      // 129: invokevirtual a/hG.N ([Ljava/lang/Object;)Z
      // 12c: goto 139
      // 12f: ldc2_w -8603733003037930738
      // 132: lload 2
      // 133: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: ifeq 164
      // 13c: aload 0
      // 13d: getfield a/hG.s La/A4;
      // 140: aload 0
      // 141: lload 4
      // 143: invokedynamic test (La/hG;J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/hG.q (JLa/Pg;)Z, (La/Pg;)Z ]
      // 148: invokevirtual a/A4.G (Ljava/util/function/Predicate;)Z
      // 14b: aload 8
      // 14d: ifnonnull 161
      // 150: ifeq 164
      // 153: goto 160
      // 156: ldc2_w -8603733003037930738
      // 159: lload 2
      // 15a: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: bipush 1
      // 161: goto 165
      // 164: bipush 0
      // 165: ireturn
      // try (28 -> 33): 34 a/Pl
      // try (32 -> 41): 42 a/Pl
      // try (46 -> 53): 54 a/Pl
      // try (52 -> 60): 61 a/Pl
      // try (65 -> 69): 70 a/Pl
      // try (67 -> 82): 83 a/Pl
      // try (74 -> 89): 90 a/Pl
      // try (94 -> 97): 98 a/Pl
      // try (102 -> 107): 108 a/Pl
      // try (106 -> 119): 120 a/Pl
      // try (112 -> 135): 136 a/Pl
      // try (142 -> 150): 151 a/Pl
   }

   private mz H(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/hG.c J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 13411766934593
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: getstatic a/an.L La/mx;
      // 01e: invokeinterface a/mx.B ()La/z1; 1
      // 023: invokeinterface a/z1.f ()La/mz; 1
      // 028: astore 7
      // 02a: ldc2_w 3737080773400290694
      // 02d: lload 2
      // 02e: invokedynamic Ù (JJ)[I bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: aload 0
      // 034: getfield a/hG.l La/bN;
      // 037: invokevirtual a/bN.f ()Ljava/lang/Object;
      // 03a: checkcast java/lang/Double
      // 03d: invokevirtual java/lang/Double.doubleValue ()D
      // 040: invokestatic java/lang/Math.ceil (D)D
      // 043: d2i
      // 044: istore 8
      // 046: astore 6
      // 048: new java/util/LinkedHashMap
      // 04b: dup
      // 04c: invokespecial java/util/LinkedHashMap.<init> ()V
      // 04f: astore 9
      // 051: iload 8
      // 053: ineg
      // 054: istore 10
      // 056: iload 10
      // 058: iload 8
      // 05a: if_icmpgt 1e7
      // 05d: iload 8
      // 05f: ineg
      // 060: istore 11
      // 062: iload 11
      // 064: iload 8
      // 066: if_icmpgt 1d9
      // 069: iload 8
      // 06b: aload 6
      // 06d: ifnonnull 058
      // 070: ineg
      // 071: ldc2_w 3833130607333363298
      // 074: lload 2
      // 075: lcmp
      // 076: iflt 060
      // 079: istore 12
      // 07b: iload 12
      // 07d: iload 8
      // 07f: if_icmpgt 1c9
      // 082: aload 7
      // 084: iload 10
      // 086: i2d
      // 087: iload 11
      // 089: i2d
      // 08a: iload 12
      // 08c: i2d
      // 08d: invokevirtual a/mz.x (DDD)La/mz;
      // 090: astore 13
      // 092: aload 6
      // 094: lconst_1
      // 095: lload 2
      // 096: lcmp
      // 097: ifge 1d6
      // 09a: aload 13
      // 09c: invokestatic a/wX.h (La/CR;)La/wX;
      // 09f: astore 14
      // 0a1: ifnonnull 1d4
      // 0a4: getstatic a/an.L La/mx;
      // 0a7: invokeinterface a/mx.j ()La/CE2; 1
      // 0ac: aload 14
      // 0ae: invokeinterface a/CE2.R (La/wX;)La/i9; 2
      // 0b3: astore 15
      // 0b5: aload 6
      // 0b7: lload 2
      // 0b8: ldc2_w 5975161427496393974
      // 0bb: lcmp
      // 0bc: ifgt 1c6
      // 0bf: ifnonnull 1c4
      // 0c2: aload 15
      // 0c4: invokeinterface a/i9.O ()La/CNM; 1
      // 0c9: invokestatic a/so.N (La/CNM;)Z
      // 0cc: ifne 1bb
      // 0cf: goto 0dc
      // 0d2: ldc2_w 3736891266251370571
      // 0d5: lload 2
      // 0d6: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 15
      // 0de: invokeinterface a/i9.h ()Z 1
      // 0e3: ifeq 105
      // 0e6: goto 0f3
      // 0e9: ldc2_w 3736891266251370571
      // 0ec: lload 2
      // 0ed: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 6
      // 0f5: ifnull 1bb
      // 0f8: goto 105
      // 0fb: ldc2_w 3736891266251370571
      // 0fe: lload 2
      // 0ff: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: getstatic a/hG.b Ljava/util/List;
      // 108: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 10d: astore 16
      // 10f: aload 16
      // 111: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 116: ifeq 1bb
      // 119: aload 16
      // 11b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 120: checkcast a/wX
      // 123: astore 17
      // 125: ldc2_w 7486146529445577291
      // 128: lload 2
      // 129: lcmp
      // 12a: ifle 132
      // 12d: aload 6
      // 12f: ifnonnull 1c4
      // 132: aload 0
      // 133: getfield a/hG.r La/AQ;
      // 136: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 139: checkcast java/lang/Boolean
      // 13c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 13f: lconst_0
      // 140: lload 2
      // 141: lcmp
      // 142: ifge 179
      // 145: aload 6
      // 147: ifnonnull 179
      // 14a: goto 157
      // 14d: ldc2_w 3736891266251370571
      // 150: lload 2
      // 151: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: ifeq 18e
      // 15a: goto 167
      // 15d: ldc2_w 3736891266251370571
      // 160: lload 2
      // 161: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: aload 17
      // 169: invokevirtual a/wX.O ()I
      // 16c: goto 179
      // 16f: ldc2_w 3736891266251370571
      // 172: lload 2
      // 173: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: athrow
      // 179: ifeq 18e
      // 17c: aload 6
      // 17e: ifnull 10f
      // 181: goto 18e
      // 184: ldc2_w 3736891266251370571
      // 187: lload 2
      // 188: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: aload 13
      // 190: aload 17
      // 192: invokevirtual a/wX.W ()I
      // 195: i2d
      // 196: aload 17
      // 198: invokevirtual a/wX.O ()I
      // 19b: i2d
      // 19c: aload 17
      // 19e: invokevirtual a/wX.S ()I
      // 1a1: i2d
      // 1a2: invokevirtual a/mz.x (DDD)La/mz;
      // 1a5: astore 18
      // 1a7: aload 6
      // 1a9: aload 9
      // 1ab: aload 18
      // 1ad: invokestatic a/wX.h (La/CR;)La/wX;
      // 1b0: aload 18
      // 1b2: invokeinterface java/util/Map.putIfAbsent (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 1b7: pop
      // 1b8: ifnull 10f
      // 1bb: lload 2
      // 1bc: lconst_0
      // 1bd: lcmp
      // 1be: ifle 1c4
      // 1c1: iinc 12 1
      // 1c4: aload 6
      // 1c6: ifnull 07b
      // 1c9: ldc2_w -3341244691815652359
      // 1cc: lload 2
      // 1cd: lcmp
      // 1ce: ifgt 1d4
      // 1d1: iinc 11 1
      // 1d4: aload 6
      // 1d6: ifnull 062
      // 1d9: lload 2
      // 1da: lconst_1
      // 1db: lcmp
      // 1dc: ifle 1ed
      // 1df: iinc 10 1
      // 1e2: aload 6
      // 1e4: ifnull 056
      // 1e7: lload 2
      // 1e8: lconst_0
      // 1e9: lcmp
      // 1ea: iflt 05d
      // 1ed: aload 0
      // 1ee: aload 7
      // 1f0: aload 9
      // 1f2: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 1f7: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/hG.lambda$findTargetReference$0 (La/mz;)Z, (La/mz;)Z ]
      // 1fc: lload 4
      // 1fe: bipush 4
      // 1ff: anewarray 392
      // 202: dup_x2
      // 203: dup_x2
      // 204: pop
      // 205: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 208: bipush 3
      // 209: swap
      // 20a: aastore
      // 20b: dup_x1
      // 20c: swap
      // 20d: bipush 2
      // 20e: swap
      // 20f: aastore
      // 210: dup_x1
      // 211: swap
      // 212: bipush 1
      // 213: swap
      // 214: aastore
      // 215: dup_x1
      // 216: swap
      // 217: bipush 0
      // 218: swap
      // 219: aastore
      // 21a: invokevirtual a/hG.F ([Ljava/lang/Object;)La/mz;
      // 21d: areturn
      // try (85 -> 95): 96 a/Pl
      // try (91 -> 103): 104 a/Pl
      // try (100 -> 110): 111 a/Pl
      // try (129 -> 142): 143 a/Pl
      // try (131 -> 148): 149 a/Pl
      // try (147 -> 155): 156 a/Pl
      // try (160 -> 163): 164 a/Pl
   }

   private boolean q(long param1, Pg param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/hG.c J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: ldc2_w -30496623592363575
      // 09: lload 1
      // 0a: invokedynamic Ù (JJ)[I bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: astore 4
      // 11: aload 3
      // 12: ifnonnull 23
      // 15: aconst_null
      // 16: goto 36
      // 19: ldc2_w -30545960187266044
      // 1c: lload 1
      // 1d: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: athrow
      // 23: invokestatic a/ia.N ()La/ia;
      // 26: invokeinterface a/ia.A ()La/mE; 1
      // 2b: aload 3
      // 2c: invokeinterface a/Pg.Q ()La/CNH; 1
      // 31: invokeinterface a/mE.u (La/CNH;)La/CNM; 2
      // 36: astore 5
      // 38: aload 5
      // 3a: lconst_1
      // 3b: lload 1
      // 3c: lcmp
      // 3d: ifgt 63
      // 40: aload 4
      // 42: ifnonnull 63
      // 45: ifnonnull 61
      // 48: goto 55
      // 4b: ldc2_w -30545960187266044
      // 4e: lload 1
      // 4f: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: bipush 0
      // 56: ireturn
      // 57: ldc2_w -30545960187266044
      // 5a: lload 1
      // 5b: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 5
      // 63: getstatic a/iY.rB La/CNM;
      // 66: if_acmpeq aa
      // 69: invokestatic a/ia.N ()La/ia;
      // 6c: invokeinterface a/ia.w ()La/CE3; 1
      // 71: aload 5
      // 73: invokeinterface a/CE3.V (La/CNM;)La/i9; 2
      // 78: getstatic a/an.L La/mx;
      // 7b: invokeinterface a/mx.j ()La/CE2; 1
      // 80: getstatic a/wX.e La/wX;
      // 83: invokeinterface a/i9.R (La/bf;La/wX;)Z 3
      // 88: aload 4
      // 8a: ifnonnull ab
      // 8d: goto 9a
      // 90: ldc2_w -30545960187266044
      // 93: lload 1
      // 94: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: ifeq ae
      // 9d: goto aa
      // a0: ldc2_w -30545960187266044
      // a3: lload 1
      // a4: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: bipush 1
      // ab: goto af
      // ae: bipush 0
      // af: ireturn
      // try (8 -> 12): 12 a/Pl
      // try (22 -> 30): 31 a/Pl
      // try (29 -> 37): 37 a/Pl
      // try (42 -> 54): 55 a/Pl
      // try (44 -> 60): 61 a/Pl
   }

   static float z(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast a/mz
      // 07: astore 3
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: dup
      // 13: bipush 2
      // 14: aaload
      // 15: checkcast java/lang/Float
      // 18: invokevirtual java/lang/Float.floatValue ()F
      // 1b: fstore 4
      // 1d: pop
      // 1e: getstatic a/hG.c J
      // 21: lload 1
      // 22: lxor
      // 23: lstore 1
      // 24: ldc2_w -1409462532477830614
      // 27: lload 1
      // 28: invokedynamic Ù (JJ)[I bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: astore 5
      // 2f: aload 3
      // 30: aload 5
      // 32: ifnonnull 5a
      // 35: invokevirtual a/mz.M ()D
      // 38: ldc2_w 1.0E-7
      // 3b: dcmpl
      // 3c: ifle 61
      // 3f: goto 4c
      // 42: ldc2_w -1409546778567184409
      // 45: lload 1
      // 46: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 3
      // 4d: goto 5a
      // 50: ldc2_w -1409546778567184409
      // 53: lload 1
      // 54: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/hG.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: invokestatic a/F7.T (La/mz;)D
      // 5d: d2f
      // 5e: goto 63
      // 61: fload 4
      // 63: freturn
      // try (27 -> 34): 35 a/Pl
      // try (30 -> 40): 41 a/Pl
   }

   private void C(Object[] var1) {
      this.G = null;
   }

   private void w(Object[] var1) {
      this.C(new Object[0]);
      this.j.y();
      this.u = null;
      this.S = null;
      this.I = null;
      this.a = n + 1;
      this.D = E + 1;
   }

   static {
      long var20 = c ^ 17855692022165L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[2];
      int var16 = 0;
      String var15 = "\u009cmßmBß\u009c\u008búe§dè¯\u009e¼\u0010t\u0089ÌZ\u0089\u0098~\u0003çñ\u0013i_÷\u008f\u009c";
      int var17 = "\u009cmßmBß\u009c\u008búe§dè¯\u009e¼\u0010t\u0089ÌZ\u0089\u0098~\u0003çñ\u0013i_÷\u008f\u009c".length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var30 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var30;
         if ((var13 += var14) >= var17) {
            d = var18;
            f = new ConcurrentHashMap();
            v = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[57];
            int var3 = 0;
            String var4 = "\u0099û\u0096\u009ce%¤\u008eå\u00828´íRÏuïö\u0083¡Õ1\u009bÁäÃî\u008f\u0014rý\bå&\u0092ºZu@á¸ÌÛå\bùü\u0018\u007f$Z\u009c#¡Áî5\u0001\u0080w.Í\u0007¢j` 2ÌÔ[ñM\u0097\u001d_HÆJ[\u0087_·B\u009f¡cö\u0010¯L]éÂûþ+eDÊG\u000bâUç\u001d\n\u009b\u001e¯\u0018w¤\u0094öØc\u0081\u0010\u000e¬,Å>çÀE=à/\u0013j\u000e\u0015\u0006F(/\u008b\u008cÎf¾¼~þ\u009c\u0005ì$Qò¦ÃDV4\u001dámOcï$Ê©ÍÑó\u008cA\u0082O\u008d\u0011\u0002£þ\u0098\u000fÍFÞgU·N¡Ä`0\u0091×\u0091z\u009f½M\u0096×\u0092þ>ÞP\r©ü#\"Í:\u0095yeWÂHô:´¾Ä1ß»²\u0001sÊû¤\u0005\u0081\u000f \u001ahs\u008dþ\u009c¤Ï¹óÑ\u008bÊ_-\u0088E´©ÌÙüÛÓÌ~\u007f.ã\u001a\u0006\b,547\u0012e%ÉöÖÌÈÔj6&ðÀM&)ãÅã\u00adþiu\u008bv¶Ä\n¥\u009am\u008dI;ó\u0087Eâ±Of[@\u0019\u0003kòüKuµéSØ\u0096\u0081«\u0018?\u001a]£®\u009d]Ç\u008fA¿\u009a*YæM\u008b¶\u007fï\u008cØ¸àéÒ\u008e+Ð\u008b(Ú\\SK+j`ijRö×\u001a)\\ß\u0081\u0004\u0010MGE\u0099¼4zØ\u008b`âö¾HªF'\u008céø-\u0010R×s1\u0099XÇgÒ\u007fFPôë\u009f^!5;}²YÒ\u0013\u0087äÝ¶UàO¯u¾lÅê";
            int var5 = "\u0099û\u0096\u009ce%¤\u008eå\u00828´íRÏuïö\u0083¡Õ1\u009bÁäÃî\u008f\u0014rý\bå&\u0092ºZu@á¸ÌÛå\bùü\u0018\u007f$Z\u009c#¡Áî5\u0001\u0080w.Í\u0007¢j` 2ÌÔ[ñM\u0097\u001d_HÆJ[\u0087_·B\u009f¡cö\u0010¯L]éÂûþ+eDÊG\u000bâUç\u001d\n\u009b\u001e¯\u0018w¤\u0094öØc\u0081\u0010\u000e¬,Å>çÀE=à/\u0013j\u000e\u0015\u0006F(/\u008b\u008cÎf¾¼~þ\u009c\u0005ì$Qò¦ÃDV4\u001dámOcï$Ê©ÍÑó\u008cA\u0082O\u008d\u0011\u0002£þ\u0098\u000fÍFÞgU·N¡Ä`0\u0091×\u0091z\u009f½M\u0096×\u0092þ>ÞP\r©ü#\"Í:\u0095yeWÂHô:´¾Ä1ß»²\u0001sÊû¤\u0005\u0081\u000f \u001ahs\u008dþ\u009c¤Ï¹óÑ\u008bÊ_-\u0088E´©ÌÙüÛÓÌ~\u007f.ã\u001a\u0006\b,547\u0012e%ÉöÖÌÈÔj6&ðÀM&)ãÅã\u00adþiu\u008bv¶Ä\n¥\u009am\u008dI;ó\u0087Eâ±Of[@\u0019\u0003kòüKuµéSØ\u0096\u0081«\u0018?\u001a]£®\u009d]Ç\u008fA¿\u009a*YæM\u008b¶\u007fï\u008cØ¸àéÒ\u008e+Ð\u008b(Ú\\SK+j`ijRö×\u001a)\\ß\u0081\u0004\u0010MGE\u0099¼4zØ\u008b`âö¾HªF'\u008céø-\u0010R×s1\u0099XÇgÒ\u007fFPôë\u009f^!5;}²YÒ\u0013\u0087äÝ¶UàO¯u¾lÅê"
               .length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               var10001 = var3++;
               long var33 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
                  byte[] var10 = var0.doFinal(
                     new byte[]{
                        (byte)(var8 >>> 56),
                        (byte)(var8 >>> 48),
                        (byte)(var8 >>> 40),
                        (byte)(var8 >>> 32),
                        (byte)(var8 >>> 24),
                        (byte)(var8 >>> 16),
                        (byte)(var8 >>> 8),
                        (byte)var8
                     }
                  );
                  long var38 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var2 >= var5) {
                           k = var6;
                           o = new ConcurrentHashMap();
                           E = b<"s">(24657, 599754602805988183L ^ var20);
                           n = b<"s">(16552, 3041991816710892416L ^ var20);
                           b = List.of(new wX(-1, 0, 0), new wX(1, 0, 0), new wX(0, -1, 0), new wX(0, 1, 0), new wX(0, 0, -1), new wX(0, 0, 1));
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "\u0089\u0017å¨¡S\u0087©¾¹ÉõÂ-$f";
                        var5 = "\u0089\u0017å¨¡S\u0087©¾¹ÉõÂ-$f".length();
                        var2 = 0;
                  }

                  byte var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var10001 = var3++;
                  var33 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var14 = var15.charAt(var13);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18219;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = f.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])h.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/hG", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = d[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = f.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/hG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25107;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = o.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = k[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])v.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            v.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/hG", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = o.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/hG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (A[var4] != null) {
         return var4;
      }

      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 22;
         case 1 -> 58;
         case 2 -> 35;
         case 3 -> 51;
         case 4 -> 54;
         case 5 -> 30;
         case 6 -> 10;
         case 7 -> 25;
         case 8 -> 20;
         case 9 -> 16;
         case 10 -> 47;
         case 11 -> 63;
         case 12 -> 2;
         case 13 -> 49;
         case 14 -> 3;
         case 15 -> 37;
         case 16 -> 34;
         case 17 -> 29;
         case 18 -> 13;
         case 19 -> 31;
         case 20 -> 0;
         case 21 -> 12;
         case 22 -> 44;
         case 23 -> 50;
         case 24 -> 5;
         case 25 -> 26;
         case 26 -> 61;
         case 27 -> 43;
         case 28 -> 62;
         case 29 -> 28;
         case 30 -> 15;
         case 31 -> 7;
         case 32 -> 55;
         case 33 -> 8;
         case 34 -> 41;
         case 35 -> 21;
         case 36 -> 53;
         case 37 -> 19;
         case 38 -> 46;
         case 39 -> 45;
         case 40 -> 18;
         case 41 -> 52;
         case 42 -> 60;
         case 43 -> 56;
         case 44 -> 9;
         case 45 -> 23;
         case 46 -> 1;
         case 47 -> 6;
         case 48 -> 27;
         case 49 -> 57;
         case 50 -> 42;
         case 51 -> 48;
         case 52 -> 4;
         case 53 -> 39;
         case 54 -> 38;
         case 55 -> 17;
         case 56 -> 33;
         case 57 -> 14;
         case 58 -> 11;
         case 59 -> 40;
         case 60 -> 59;
         case 61 -> 36;
         case 62 -> 32;
         default -> 24;
      };
      int[] var7 = new int[6];

      for (int var8 = 0; var8 < 6; var8++) {
         int var9 = 7 * (5 - var8);
         int var10 = (int)(var0 >>> var9 & 127L);
         var10 -= var6;
         if (var10 < 0) {
            var10 += 128;
         }

         var7[var8] = var10;
      }

      char[] var13 = ((String)var5).toCharArray();

      for (int var14 = 0; var14 < var13.length; var14++) {
         int var16 = var7[var14 % var7.length];
         if (var16 == 0) {
            break;
         }

         var13[var14] = (char)(var13[var14] ^ var16);
      }

      A[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      w[0] = "#,\u001d|";
      w[1] = "lfq$";
      w[2] = "Jo7k";
      w[3] = "1\f";
      w[4] = "`\u0012\u0013A>Ak\u001d\u0002\u000e_O`\u0016\u0006T";
      w[5] = "M-{@\u000f\r\u001dzr8\nrH-~E\u0012O\u0003y-\u0006cK\u001a%`I^\u0000Nv#8";
      w[6] = "_n\u0011\f\u0000~\u0002lQ\u0000xRemS\u0011\u0004zY>\u000bU\u0005\u0017";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = w[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(A[var4], false, hG.class.getClassLoader());
            w[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = A[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            w[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  w[var4] = new SimpleImmutableEntry<>(var13, var8);
                  return var13;
               }
            }
         }

         if (var12.getName().equals("java.lang.Object")) {
            StringBuffer var19 = new StringBuffer();
            var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
            throw new RuntimeException(var19.toString());
         }

         var12 = var12.getSuperclass();
         if (var12 == null) {
            var12 = b(321951799971901L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = A[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      int var11 = -1;
      int var12 = var9;

      do {
         var11++;
         var12++;
      } while ((var12 = var6.indexOf(8, var12)) > -1);

      int var13;
      Class[] var14 = new Class[var13 = var11 - 1];
      Class var15 = null;
      var12 = var9 + 1;

      for (int var16 = 0; var16 < var11; var16++) {
         int var17 = var6.indexOf(8, var12);
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            w[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(321951799971901L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  w[var4] = new SimpleImmutableEntry<>(var19, var8);
                  return var19;
               }
            }
         }

         if (var23.getName().equals("java.lang.Object")) {
            StringBuffer var28 = new StringBuffer();
            var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
            int var29 = 0;

            while (var29 < var13) {
               var28.append(var14[var29].getName());
               if (++var29 < var13) {
                  var28.append(", ");
               }
            }

            var28.append(')');
            throw new RuntimeException(var28.toString());
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(321951799971901L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 246 && var8 != 216 && var8 != 162 && var8 != 207) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)w[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 217) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)w[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 246) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/hG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
