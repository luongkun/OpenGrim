package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;
import org.jspecify.annotations.Nullable;

public class Uv extends xC implements F5 {
   private final bu U;
   private final rR D;
   private final rR h;
   private final rR v;
   private final rR q;
   private final rR b;
   private final AQ F;
   private final bJ S;
   private final bN k;
   private final AG j;
   private final AG Z;
   private final AK L;
   private final AQ X;
   private final AQ u;
   private final AT s;
   private final Hd N;
   private final OR p;
   private final CNp l;
   private final Consumer<Fe> E;
   private volatile int R;
   private final List<W5> g;
   private final List<W5> d;
   private final List<mz> w;
   private final List<bi> A;
   private final Pw<Ld> O;
   private final List<cD> c;
   private final List<List<W5>> z;
   private @Nullable n5 M;
   private int J;
   private int G;
   private static String a;
   private static final long f = odd.mC(MethodHandles.lookup().lookupClass());
   private static final String[] n;
   private static final ConcurrentMap o;
   private static final Map r = new HashMap(13);
   private static final long[] I;
   private static final ConcurrentMap V;
   private static final Map ab;
   private static final long cb;
   private static final Object[] db = new Object[11];
   private static final String[] fb = new String[11];

   public Uv() {
      long var1 = f ^ 50431637916185L;
      long var3 = var1 ^ 92198084518250L;
      long var10001 = var1 ^ 136444223625734L;
      int var5 = (int)((var1 ^ 136444223625734L) >>> 48);
      int var6 = (int)((var1 ^ 136444223625734L) << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      super(eu.B(b<"h">(19141, 1763127193715983940L ^ var1), false, zO.Z));
      this.U = new bu(
         this,
         N9.N(
            new int[]{
               b<"h">(20674, 8361993007571262550L ^ var1),
               b<"h">(20438, 2831922962290262879L ^ var1),
               b<"h">(22843, 2266452102315693449L ^ var1),
               b<"h">(1733, 6426368587880434288L ^ var1)
            }
         )
      );
      bu var10003 = this.U;
      int[] var10004 = new int[b<"h">(24235, 1998198901436797488L ^ var1)];
      var10004[0] = b<"h">(20674, 8361993007571262550L ^ var1);
      var10004[1] = b<"h">(4589, 374467235836796283L ^ var1);
      var10004[2] = b<"h">(22843, 2266452102315693449L ^ var1);
      var10004[3] = b<"h">(27444, 6578493223479732138L ^ var1);
      var10004[4] = b<"h">(31270, 1131934694382270131L ^ var1);
      var10004[5] = b<"h">(28694, 8628589673991732353L ^ var1);
      var10004[b<"h">(29986, 5868214041559562686L ^ var1)] = b<"h">(20998, 5878355048597053109L ^ var1);
      this.D = new rR(var10003, N9.N(var10004)).O();
      var10003 = this.U;
      var10004 = new int[b<"h">(27031, 2462639399482156316L ^ var1)];
      var10004[0] = b<"h">(20674, 8361993007571262550L ^ var1);
      var10004[1] = b<"h">(28203, 3663525126744564397L ^ var1);
      var10004[2] = b<"h">(31270, 1131934694382270131L ^ var1);
      var10004[3] = b<"h">(1733, 6426368587880434288L ^ var1);
      var10004[4] = b<"h">(15555, 7474074780146348103L ^ var1);
      var10004[5] = b<"h">(20998, 5878355048597053109L ^ var1);
      var10004[b<"h">(29986, 5868214041559562686L ^ var1)] = b<"h">(27444, 6578493223479732138L ^ var1);
      var10004[b<"h">(24235, 1998198901436797488L ^ var1)] = b<"h">(25363, 6612872390985215894L ^ var1);
      this.h = new rR(var10003, N9.N(var10004)).O();
      var10003 = this.U;
      var10004 = new int[b<"h">(25253, 1198754149675789845L ^ var1)];
      var10004[0] = b<"h">(1770, 3469220762288982645L ^ var1);
      var10004[1] = b<"h">(22843, 2266452102315693449L ^ var1);
      var10004[2] = b<"h">(27444, 6578493223479732138L ^ var1);
      var10004[3] = b<"h">(5521, 981538730571241765L ^ var1);
      var10004[4] = b<"h">(25363, 6612872390985215894L ^ var1);
      var10004[5] = b<"h">(4589, 374467235836796283L ^ var1);
      var10004[b<"h">(29986, 5868214041559562686L ^ var1)] = b<"h">(31270, 1131934694382270131L ^ var1);
      var10004[b<"h">(24235, 1998198901436797488L ^ var1)] = b<"h">(4589, 374467235836796283L ^ var1);
      var10004[b<"h">(27031, 2462639399482156316L ^ var1)] = b<"h">(7318, 609741732883828763L ^ var1);
      var10004[b<"h">(81, 5034510264531553483L ^ var1)] = b<"h">(22843, 2266452102315693449L ^ var1);
      var10004[b<"h">(20917, 8749981453227679012L ^ var1)] = b<"h">(15555, 7474074780146348103L ^ var1);
      var10004[b<"h">(16169, 7936879854829581215L ^ var1)] = b<"h">(25363, 6612872390985215894L ^ var1);
      this.v = new rR(var10003, N9.N(var10004));
      this.q = new rR(
         this.U,
         N9.N(
            new int[]{
               b<"h">(20674, 8361993007571262550L ^ var1),
               b<"h">(7318, 609741732883828763L ^ var1),
               b<"h">(28694, 8628589673991732353L ^ var1),
               b<"h">(15555, 7474074780146348103L ^ var1),
               b<"h">(25363, 6612872390985215894L ^ var1)
            }
         )
      );
      var10003 = this.U;
      var10004 = new int[b<"h">(30977, 3861343507693335961L ^ var1)];
      var10004[0] = b<"h">(9101, 3050625449539677983L ^ var1);
      var10004[1] = b<"h">(7318, 609741732883828763L ^ var1);
      var10004[2] = b<"h">(28694, 8628589673991732353L ^ var1);
      var10004[3] = b<"h">(20438, 2831922962290262879L ^ var1);
      var10004[4] = b<"h">(4589, 374467235836796283L ^ var1);
      var10004[5] = b<"h">(15384, 1609124850678870162L ^ var1);
      var10004[b<"h">(29986, 5868214041559562686L ^ var1)] = b<"h">(20674, 8361993007571262550L ^ var1);
      var10004[b<"h">(24235, 1998198901436797488L ^ var1)] = b<"h">(22843, 2266452102315693449L ^ var1);
      var10004[b<"h">(27031, 2462639399482156316L ^ var1)] = b<"h">(31934, 3991856636137762866L ^ var1);
      var10004[b<"h">(81, 5034510264531553483L ^ var1)] = b<"h">(27444, 6578493223479732138L ^ var1);
      var10004[b<"h">(20917, 8749981453227679012L ^ var1)] = b<"h">(11780, 8517865725013107338L ^ var1);
      var10004[b<"h">(16169, 7936879854829581215L ^ var1)] = b<"h">(20998, 5878355048597053109L ^ var1);
      var10004[b<"h">(25253, 1198754149675789845L ^ var1)] = b<"h">(25363, 6612872390985215894L ^ var1);
      this.b = new rR(var10003, N9.N(var10004)).O();
      var10004 = new int[b<"h">(16169, 7936879854829581215L ^ var1)];
      var10004[0] = b<"h">(24665, 3205217113373699268L ^ var1);
      var10004[1] = b<"h">(15555, 7474074780146348103L ^ var1);
      var10004[2] = b<"h">(14516, 5702662179309401093L ^ var1);
      var10004[3] = b<"h">(13824, 5376922249528818323L ^ var1);
      var10004[4] = b<"h">(15384, 1609124850678870162L ^ var1);
      var10004[5] = b<"h">(628, 6495190238374432500L ^ var1);
      var10004[b<"h">(29986, 5868214041559562686L ^ var1)] = b<"h">(7318, 609741732883828763L ^ var1);
      var10004[b<"h">(24235, 1998198901436797488L ^ var1)] = b<"h">(14924, 2953838782360008398L ^ var1);
      var10004[b<"h">(27031, 2462639399482156316L ^ var1)] = b<"h">(14924, 2953838782360008398L ^ var1);
      var10004[b<"h">(81, 5034510264531553483L ^ var1)] = b<"h">(20998, 5878355048597053109L ^ var1);
      var10004[b<"h">(20917, 8749981453227679012L ^ var1)] = b<"h">(15555, 7474074780146348103L ^ var1);
      this.F = new AQ(this, N9.N(var10004)).A(true);
      c<"s">(2734622629565566000L, var1);
      int[] var10005 = new int[b<"h">(29986, 5868214041559562686L ^ var1)];
      var10005[0] = b<"h">(628, 6495190238374432500L ^ var1);
      var10005[1] = b<"h">(20998, 5878355048597053109L ^ var1);
      var10005[2] = b<"h">(7318, 609741732883828763L ^ var1);
      var10005[3] = b<"h">(28694, 8628589673991732353L ^ var1);
      var10005[4] = b<"h">(20438, 2831922962290262879L ^ var1);
      var10005[5] = b<"h">(4589, 374467235836796283L ^ var1);
      this.S = new bJ(this, N9.N(var10005)).O(1.0).E(-64.0).S(320.0).h(-64.0, 320.0);
      this.k = new bN(
            this,
            N9.N(
               new int[]{
                  b<"h">(12343, 5203485111446125742L ^ var1),
                  b<"h">(31270, 1131934694382270131L ^ var1),
                  b<"h">(15555, 7474074780146348103L ^ var1),
                  b<"h">(28694, 8628589673991732353L ^ var1),
                  b<"h">(20998, 5878355048597053109L ^ var1)
               }
            )
         )
         .N(8.0)
         .j(16.0)
         .B(512.0)
         .F(160.0)
         .P(a<"b">(6762, 1354334964316185547L ^ var1));
      var10005 = new int[b<"h">(25253, 1198754149675789845L ^ var1)];
      var10005[0] = b<"h">(628, 6495190238374432500L ^ var1);
      var10005[1] = b<"h">(7318, 609741732883828763L ^ var1);
      var10005[2] = b<"h">(14924, 2953838782360008398L ^ var1);
      var10005[3] = b<"h">(14924, 2953838782360008398L ^ var1);
      var10005[4] = b<"h">(20998, 5878355048597053109L ^ var1);
      var10005[5] = b<"h">(15555, 7474074780146348103L ^ var1);
      var10005[b<"h">(29986, 5868214041559562686L ^ var1)] = b<"h">(15384, 1609124850678870162L ^ var1);
      var10005[b<"h">(24235, 1998198901436797488L ^ var1)] = b<"h">(16256, 6229574017340322567L ^ var1);
      var10005[b<"h">(27031, 2462639399482156316L ^ var1)] = b<"h">(22843, 2266452102315693449L ^ var1);
      var10005[b<"h">(81, 5034510264531553483L ^ var1)] = b<"h">(14516, 5702662179309401093L ^ var1);
      var10005[b<"h">(20917, 8749981453227679012L ^ var1)] = b<"h">(22843, 2266452102315693449L ^ var1);
      var10005[b<"h">(16169, 7936879854829581215L ^ var1)] = b<"h">(27444, 6578493223479732138L ^ var1);
      this.j = new AG(this, N9.N(var10005)).<AG>w(od.g(255.0F, 64.0F, 64.0F)).F(false);
      var10005 = new int[b<"h">(30977, 3861343507693335961L ^ var1)];
      var10005[0] = b<"h">(11955, 6529409890975162928L ^ var1);
      var10005[1] = b<"h">(7318, 609741732883828763L ^ var1);
      var10005[2] = b<"h">(25363, 6612872390985215894L ^ var1);
      var10005[3] = b<"h">(7318, 609741732883828763L ^ var1);
      var10005[4] = b<"h">(24147, 1963745855864689347L ^ var1);
      var10005[5] = b<"h">(14516, 5702662179309401093L ^ var1);
      var10005[b<"h">(29986, 5868214041559562686L ^ var1)] = b<"h">(20998, 5878355048597053109L ^ var1);
      var10005[b<"h">(24235, 1998198901436797488L ^ var1)] = b<"h">(15384, 1609124850678870162L ^ var1);
      var10005[b<"h">(27031, 2462639399482156316L ^ var1)] = b<"h">(16256, 6229574017340322567L ^ var1);
      var10005[b<"h">(81, 5034510264531553483L ^ var1)] = b<"h">(22843, 2266452102315693449L ^ var1);
      var10005[b<"h">(20917, 8749981453227679012L ^ var1)] = b<"h">(14516, 5702662179309401093L ^ var1);
      var10005[b<"h">(16169, 7936879854829581215L ^ var1)] = b<"h">(22843, 2266452102315693449L ^ var1);
      var10005[b<"h">(25253, 1198754149675789845L ^ var1)] = b<"h">(27444, 6578493223479732138L ^ var1);
      this.Z = new AG(this, N9.N(var10005)).<AG>w(od.g(64.0F, 200.0F, 255.0F)).F(false);
      this.L = new AK(this, this.j::C).P(true);

      try {
         var10004 = new int[b<"h">(29986, 5868214041559562686L ^ var1)];
         var10004[0] = b<"h">(9101, 3050625449539677983L ^ var1);
         var10004[1] = b<"h">(31270, 1131934694382270131L ^ var1);
         var10004[2] = b<"h">(24147, 1963745855864689347L ^ var1);
         var10004[3] = b<"h">(20998, 5878355048597053109L ^ var1);
         var10004[4] = b<"h">(14516, 5702662179309401093L ^ var1);
         var10004[5] = b<"h">(25363, 6612872390985215894L ^ var1);
         this.X = new AQ(this, N9.N(var10004)).A(true);
         var10004 = new int[b<"h">(16169, 7936879854829581215L ^ var1)];
         var10004[0] = b<"h">(9101, 3050625449539677983L ^ var1);
         var10004[1] = b<"h">(22843, 2266452102315693449L ^ var1);
         var10004[2] = b<"h">(28694, 8628589673991732353L ^ var1);
         var10004[3] = b<"h">(15384, 1609124850678870162L ^ var1);
         var10004[4] = b<"h">(19069, 4207893877426472693L ^ var1);
         var10004[5] = b<"h">(22843, 2266452102315693449L ^ var1);
         var10004[b<"h">(29986, 5868214041559562686L ^ var1)] = b<"h">(15384, 1609124850678870162L ^ var1);
         var10004[b<"h">(24235, 1998198901436797488L ^ var1)] = b<"h">(16256, 6229574017340322567L ^ var1);
         var10004[b<"h">(27031, 2462639399482156316L ^ var1)] = b<"h">(20438, 2831922962290262879L ^ var1);
         var10004[b<"h">(81, 5034510264531553483L ^ var1)] = b<"h">(31270, 1131934694382270131L ^ var1);
         var10004[b<"h">(20917, 8749981453227679012L ^ var1)] = b<"h">(4589, 374467235836796283L ^ var1);
         this.u = new AQ(this, N9.N(var10004)).A(false);
         this.s = new AT(this).P(this.b::P);
         this.N = new Hd();
         this.p = new OR(this.N, this::l);
         this.l = new CNp();
         this.E = this::d;
         this.g = new ArrayList<>();
         this.d = new ArrayList<>();
         this.w = new ArrayList<>();
         this.A = new ArrayList<>();
         this.O = Pw.L();
         this.c = new ArrayList<>();
         this.z = Stream.generate(ArrayList::new).limit(cb).toList();
         if (!c<"s">(2733868784147316427L, var1)) {
            c<"s">("F9aNO", 2734541675213775991L, var1);
         }
      } catch (MatchException var9) {
         throw c<"s">(var9, 2734776295499869596L, var1);
      }
   }

   @Override
   public void R() {
      long var1 = f ^ 17791439537500L;
      super.R();
      _P.F().S(this.p);
      this.J = b<"h">(14085, 4171221657251722447L ^ var1);
      this.G = b<"h">(14085, 4171221657251722447L ^ var1);
   }

   @Override
   public void W() {
      long var1 = f ^ 15179416653141L;
      long var10001 = var1 ^ 90426765443149L;
      int var3 = (int)((var1 ^ 90426765443149L) >>> 32);
      int var4 = (int)((var1 ^ 90426765443149L) << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      super.W();
      _P.F().t(this.p);
      Object[] var10005 = new Object[]{null, null, var5};
      var10005[1] = var4;
      var10005[0] = var3;
      this.V(var10005);
   }

   private void V(Object[] var1) {
      int var4 = (Integer)var1[2];
      int var3 = (Integer)var1[0];
      int var2 = (Integer)var1[1];
      long var5 = ((long)var3 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ f;
      long var7 = var5 ^ 63846020982738L;
      this.R++;
      this.l.a();
      this.M = null;
      this.J = b<"h">(14085, 4171238024996901731L ^ var5);
      this.G = b<"h">(14085, 4171238024996901731L ^ var5);
      this.c(new Object[]{var7});
   }

   @EventHandler
   public void E(Yr var1) {
      long var2 = f ^ 2156826565979L;
      long var10001 = var2 ^ 103380003770435L;
      int var4 = (int)((var2 ^ 103380003770435L) >>> 32);
      int var5 = (int)((var2 ^ 103380003770435L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      Object[] var10005 = new Object[]{null, null, var6};
      var10005[1] = var5;
      var10005[0] = var4;
      this.V(var10005);
   }

   @EventHandler
   public void J(Ya var1) {
      long var2 = f ^ 22996307948244L;
      long var10001 = var2 ^ 82575481864140L;
      int var4 = (int)((var2 ^ 82575481864140L) >>> 32);
      int var5 = (int)((var2 ^ 82575481864140L) << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      Object[] var10005 = new Object[]{null, null, var6};
      var10005[1] = var5;
      var10005[0] = var4;
      this.V(var10005);
   }

   @EventHandler
   public void D(Yo param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Uv.f J
      // 03: ldc2_w 134417122405059
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 38045569005255
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 371832106047253738
      // 14: lload 2
      // 15: invokedynamic s (JJ)Ljava/lang/String; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 1
      // 1b: invokevirtual a/Yo.i ()La/Di;
      // 1e: astore 7
      // 20: astore 6
      // 22: aload 7
      // 24: instanceof a/CE
      // 27: aload 6
      // 29: ifnonnull 74
      // 2c: ifne 63
      // 2f: goto 3c
      // 32: ldc2_w 372029737715207494
      // 35: lload 2
      // 36: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 7
      // 3e: instanceof a/Sy
      // 41: aload 6
      // 43: ifnonnull 74
      // 46: goto 53
      // 49: ldc2_w 372029737715207494
      // 4c: lload 2
      // 4d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: ifeq 8f
      // 56: goto 63
      // 59: ldc2_w 372029737715207494
      // 5c: lload 2
      // 5d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: aload 0
      // 64: getfield a/Uv.R I
      // 67: goto 74
      // 6a: ldc2_w 372029737715207494
      // 6d: lload 2
      // 6e: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: istore 8
      // 76: invokestatic a/ia.N ()La/ia;
      // 79: invokeinterface a/ia.M ()La/jp; 1
      // 7e: aload 0
      // 7f: iload 8
      // 81: aload 7
      // 83: lload 4
      // 85: invokedynamic run (La/Uv;ILa/mZ;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/Uv.lambda$onPacket$0 (ILa/mZ;J)V, ()V ]
      // 8a: invokeinterface a/jp.execute (Ljava/lang/Runnable;)V 2
      // 8f: return
      // try (17 -> 22): 23 java/lang/MatchException
      // try (21 -> 31): 32 java/lang/MatchException
      // try (27 -> 37): 38 java/lang/MatchException
      // try (36 -> 44): 45 java/lang/MatchException
   }

   @EventHandler
   public void U(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Uv.f J
      // 003: ldc2_w 75570185454700
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 30009650055540
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 32
      // 011: lushr
      // 012: l2i
      // 013: istore 4
      // 015: dup2
      // 016: bipush 32
      // 018: lshl
      // 019: bipush 48
      // 01b: lushr
      // 01c: l2i
      // 01d: istore 5
      // 01f: dup2
      // 020: bipush 48
      // 022: lshl
      // 023: bipush 48
      // 025: lushr
      // 026: l2i
      // 027: istore 6
      // 029: pop2
      // 02a: dup2
      // 02b: ldc2_w 103369112201357
      // 02e: lxor
      // 02f: lstore 7
      // 031: dup2
      // 032: ldc2_w 74812266879047
      // 035: lxor
      // 036: lstore 9
      // 038: dup2
      // 039: ldc2_w 65358735025069
      // 03c: lxor
      // 03d: dup2
      // 03e: bipush 32
      // 040: lushr
      // 041: l2i
      // 042: istore 11
      // 044: dup2
      // 045: bipush 32
      // 047: lshl
      // 048: bipush 40
      // 04a: lushr
      // 04b: l2i
      // 04c: istore 12
      // 04e: dup2
      // 04f: bipush 56
      // 051: lshl
      // 052: bipush 56
      // 054: lushr
      // 055: l2i
      // 056: istore 13
      // 058: pop2
      // 059: pop2
      // 05a: ldc2_w 7747948034923840069
      // 05d: lload 2
      // 05e: invokedynamic s (JJ)Ljava/lang/String; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: astore 14
      // 065: aload 0
      // 066: aload 14
      // 068: ifnonnull 0d3
      // 06b: invokevirtual a/Uv.k ()Z
      // 06e: ifne 0af
      // 071: goto 07e
      // 074: ldc2_w 7748031839146599401
      // 077: lload 2
      // 078: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: aload 0
      // 07f: iload 4
      // 081: iload 5
      // 083: iload 6
      // 085: bipush 3
      // 086: anewarray 515
      // 089: dup_x1
      // 08a: swap
      // 08b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08e: bipush 2
      // 08f: swap
      // 090: aastore
      // 091: dup_x1
      // 092: swap
      // 093: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 096: bipush 1
      // 097: swap
      // 098: aastore
      // 099: dup_x1
      // 09a: swap
      // 09b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09e: bipush 0
      // 09f: swap
      // 0a0: aastore
      // 0a1: invokevirtual a/Uv.V ([Ljava/lang/Object;)V
      // 0a4: return
      // 0a5: ldc2_w 7748031839146599401
      // 0a8: lload 2
      // 0a9: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 0
      // 0b0: aload 14
      // 0b2: ifnonnull 0f1
      // 0b5: getfield a/Uv.l La/CNp;
      // 0b8: aload 0
      // 0b9: getfield a/Uv.E Ljava/util/function/Consumer;
      // 0bc: invokevirtual a/CNp.D (Ljava/util/function/Consumer;)V
      // 0bf: aload 0
      // 0c0: getfield a/Uv.X La/AQ;
      // 0c3: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 0c6: goto 0d3
      // 0c9: ldc2_w 7748031839146599401
      // 0cc: lload 2
      // 0cd: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: checkcast java/lang/Boolean
      // 0d6: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0d9: ifne 0f0
      // 0dc: aload 0
      // 0dd: getfield a/Uv.O La/Pw;
      // 0e0: invokevirtual a/Pw.A ()V
      // 0e3: goto 0f0
      // 0e6: ldc2_w 7748031839146599401
      // 0e9: lload 2
      // 0ea: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: aload 0
      // 0f1: dup
      // 0f2: getfield a/Uv.G I
      // 0f5: dup_x1
      // 0f6: aload 14
      // 0f8: ifnonnull 16f
      // 0fb: bipush 1
      // 0fc: isub
      // 0fd: putfield a/Uv.G I
      // 100: ifgt 155
      // 103: goto 110
      // 106: ldc2_w 7748031839146599401
      // 109: lload 2
      // 10a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 0
      // 111: sipush 20917
      // 114: ldc2_w 8750006583220900689
      // 117: lload 2
      // 118: lxor
      // 119: invokedynamic h (IJ)I bsm=a/Uv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: putfield a/Uv.G I
      // 121: aload 0
      // 122: iload 11
      // 124: iload 12
      // 126: iload 13
      // 128: i2b
      // 129: bipush 3
      // 12a: anewarray 515
      // 12d: dup_x1
      // 12e: swap
      // 12f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 132: bipush 2
      // 133: swap
      // 134: aastore
      // 135: dup_x1
      // 136: swap
      // 137: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13a: bipush 1
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x1
      // 13e: swap
      // 13f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 142: bipush 0
      // 143: swap
      // 144: aastore
      // 145: invokevirtual a/Uv.L ([Ljava/lang/Object;)V
      // 148: goto 155
      // 14b: ldc2_w 7748031839146599401
      // 14e: lload 2
      // 14f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: aload 0
      // 156: aload 14
      // 158: ifnonnull 1a5
      // 15b: dup
      // 15c: getfield a/Uv.J I
      // 15f: dup_x1
      // 160: bipush 1
      // 161: isub
      // 162: goto 16f
      // 165: ldc2_w 7748031839146599401
      // 168: lload 2
      // 169: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: putfield a/Uv.J I
      // 172: ifle 180
      // 175: return
      // 176: ldc2_w 7748031839146599401
      // 179: lload 2
      // 17a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: aload 0
      // 181: sipush 20917
      // 184: ldc2_w 8750006583220900689
      // 187: lload 2
      // 188: lxor
      // 189: invokedynamic h (IJ)I bsm=a/Uv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: putfield a/Uv.J I
      // 191: aload 0
      // 192: lload 9
      // 194: bipush 1
      // 195: anewarray 515
      // 198: dup_x2
      // 199: dup_x2
      // 19a: pop
      // 19b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19e: bipush 0
      // 19f: swap
      // 1a0: aastore
      // 1a1: invokevirtual a/Uv.M ([Ljava/lang/Object;)V
      // 1a4: aload 0
      // 1a5: lload 7
      // 1a7: bipush 1
      // 1a8: anewarray 515
      // 1ab: dup_x2
      // 1ac: dup_x2
      // 1ad: pop
      // 1ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b1: bipush 0
      // 1b2: swap
      // 1b3: aastore
      // 1b4: invokevirtual a/Uv.K ([Ljava/lang/Object;)V
      // 1b7: return
      // try (64 -> 69): 70 java/lang/MatchException
      // try (67 -> 100): 100 java/lang/MatchException
      // try (104 -> 114): 115 java/lang/MatchException
      // try (119 -> 125): 126 java/lang/MatchException
      // try (131 -> 140): 141 java/lang/MatchException
      // try (136 -> 178): 179 java/lang/MatchException
      // try (183 -> 191): 192 java/lang/MatchException
      // try (196 -> 199): 199 java/lang/MatchException
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         switch (gN.S[var1.ordinal()]) {
            case 1:
               return oD.R;
         }
      } catch (MatchException var2) {
         throw a(var2);
      }

      return null;
   }

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Uv.f J
      // 03: ldc2_w 124420609054220
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -5051340877857189851
      // 0c: lload 4
      // 0e: invokedynamic s (JJ)Ljava/lang/String; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: aload 6
      // 18: ifnonnull 53
      // 1b: invokevirtual a/Uv.k ()Z
      // 1e: ifne 3b
      // 21: goto 2f
      // 24: ldc2_w -5051142692218326647
      // 27: lload 4
      // 29: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: return
      // 30: ldc2_w -5051142692218326647
      // 33: lload 4
      // 35: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: getfield a/Uv.g Ljava/util/List;
      // 3f: aload 0
      // 40: getfield a/Uv.j La/AG;
      // 43: invokevirtual a/AG.C ()La/pD;
      // 46: aload 0
      // 47: getfield a/Uv.j La/AG;
      // 4a: invokevirtual a/AG.C ()La/pD;
      // 4d: bipush 1
      // 4e: bipush 1
      // 4f: invokestatic a/BW.Y (Ljava/util/List;La/pD;La/pD;ZZ)V
      // 52: aload 0
      // 53: getfield a/Uv.d Ljava/util/List;
      // 56: aload 0
      // 57: getfield a/Uv.Z La/AG;
      // 5a: invokevirtual a/AG.C ()La/pD;
      // 5d: aload 0
      // 5e: getfield a/Uv.Z La/AG;
      // 61: invokevirtual a/AG.C ()La/pD;
      // 64: bipush 1
      // 65: bipush 1
      // 66: invokestatic a/BW.Y (Ljava/util/List;La/pD;La/pD;ZZ)V
      // 69: bipush 0
      // 6a: istore 7
      // 6c: iload 7
      // 6e: aload 0
      // 6f: getfield a/Uv.z Ljava/util/List;
      // 72: invokeinterface java/util/List.size ()I 1
      // 77: if_icmpge af
      // 7a: aload 0
      // 7b: aload 6
      // 7d: ifnonnull b0
      // 80: getfield a/Uv.s La/AT;
      // 83: iload 7
      // 85: invokevirtual a/AT.R (I)La/pD;
      // 88: astore 8
      // 8a: aload 6
      // 8c: aload 0
      // 8d: getfield a/Uv.z Ljava/util/List;
      // 90: iload 7
      // 92: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 97: checkcast java/util/List
      // 9a: aload 8
      // 9c: aload 8
      // 9e: aload 0
      // 9f: getfield a/Uv.s La/AT;
      // a2: invokevirtual a/AT.i ()Z
      // a5: bipush 1
      // a6: invokestatic a/BW.Y (Ljava/util/List;La/pD;La/pD;ZZ)V
      // a9: iinc 7 1
      // ac: ifnull 6c
      // af: aload 0
      // b0: aload 6
      // b2: ifnonnull db
      // b5: getfield a/Uv.L La/AK;
      // b8: invokevirtual a/AK.F ()Z
      // bb: ifeq ed
      // be: goto cc
      // c1: ldc2_w -5051142692218326647
      // c4: lload 4
      // c6: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: athrow
      // cc: aload 0
      // cd: goto db
      // d0: ldc2_w -5051142692218326647
      // d3: lload 4
      // d5: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da: athrow
      // db: getfield a/Uv.L La/AK;
      // de: aload 3
      // df: invokevirtual a/Dw.U ()La/C0D;
      // e2: aload 2
      // e3: invokevirtual a/J.q ()F
      // e6: aload 0
      // e7: getfield a/Uv.w Ljava/util/List;
      // ea: invokevirtual a/AK.h (La/C0D;FLjava/util/List;)V
      // ed: return
      // try (8 -> 13): 14 java/lang/MatchException
      // try (11 -> 19): 19 java/lang/MatchException
      // try (75 -> 80): 81 java/lang/MatchException
      // try (77 -> 86): 87 java/lang/MatchException
   }

   private void d(long param1, Fe param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Uv.f J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w 22589499132690
      // 00b: lxor
      // 00c: lstore 4
      // 00e: dup2
      // 00f: ldc2_w 98414648295860
      // 012: lxor
      // 013: lstore 6
      // 015: pop2
      // 016: ldc2_w -6092990056965438798
      // 019: lload 1
      // 01a: invokedynamic s (JJ)Ljava/lang/String; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: astore 8
      // 021: aload 0
      // 022: invokevirtual a/Uv.L ()Z
      // 025: ifeq 040
      // 028: getstatic a/an.L La/mx;
      // 02b: invokeinterface a/mx.j ()La/CE2; 1
      // 030: ifnonnull 04b
      // 033: goto 040
      // 036: ldc2_w -6092827598294146274
      // 039: lload 1
      // 03a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: return
      // 041: ldc2_w -6092827598294146274
      // 044: lload 1
      // 045: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 3
      // 04c: invokevirtual a/Fe.pb ()La/CE;
      // 04f: astore 9
      // 051: aload 8
      // 053: aload 9
      // 055: invokeinterface a/CE.Y ()La/wX; 1
      // 05a: aload 9
      // 05c: invokeinterface a/CE.I ()La/CNZ; 1
      // 061: aload 9
      // 063: invokeinterface a/CE.I ()La/sG; 1
      // 068: getstatic a/an.L La/mx;
      // 06b: invokeinterface a/mx.j ()La/CE2; 1
      // 070: aload 9
      // 072: invokeinterface a/CE.Y ()La/wX; 1
      // 077: invokeinterface a/CE2.R (La/wX;)La/i9; 2
      // 07c: invokestatic a/kL.a (La/wX;La/CNZ;La/sG;La/i9;)La/CEi;
      // 07f: astore 10
      // 081: ifnonnull 16b
      // 084: aload 10
      // 086: ifnull 15a
      // 089: goto 096
      // 08c: ldc2_w -6092827598294146274
      // 08f: lload 1
      // 090: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 0
      // 097: aload 8
      // 099: ifnonnull 15b
      // 09c: goto 0a9
      // 09f: ldc2_w -6092827598294146274
      // 0a2: lload 1
      // 0a3: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: getfield a/Uv.N La/Hd;
      // 0ac: aload 10
      // 0ae: aload 3
      // 0af: invokevirtual a/Fe.Z8 ()J
      // 0b2: invokevirtual a/Hd.b (La/CEi;J)Z
      // 0b5: ifeq 15a
      // 0b8: goto 0c5
      // 0bb: ldc2_w -6092827598294146274
      // 0be: lload 1
      // 0bf: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 10
      // 0c7: invokevirtual a/CEi.eK ()Z
      // 0ca: ldc2_w -4192730539376786721
      // 0cd: lload 1
      // 0ce: lcmp
      // 0cf: ifgt 12d
      // 0d2: aload 8
      // 0d4: ifnonnull 12d
      // 0d7: goto 0e4
      // 0da: ldc2_w -6092827598294146274
      // 0dd: lload 1
      // 0de: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: ifeq 15a
      // 0e7: goto 0f4
      // 0ea: ldc2_w -6092827598294146274
      // 0ed: lload 1
      // 0ee: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 0
      // 0f5: aload 8
      // 0f7: ifnonnull 15b
      // 0fa: goto 107
      // 0fd: ldc2_w -6092827598294146274
      // 100: lload 1
      // 101: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: lload 6
      // 109: aload 10
      // 10b: bipush 2
      // 10c: anewarray 515
      // 10f: dup_x1
      // 110: swap
      // 111: bipush 1
      // 112: swap
      // 113: aastore
      // 114: dup_x2
      // 115: dup_x2
      // 116: pop
      // 117: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11a: bipush 0
      // 11b: swap
      // 11c: aastore
      // 11d: invokevirtual a/Uv.E ([Ljava/lang/Object;)Z
      // 120: goto 12d
      // 123: ldc2_w -6092827598294146274
      // 126: lload 1
      // 127: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: ifeq 15a
      // 130: aload 0
      // 131: aload 10
      // 133: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
      // 136: lload 4
      // 138: bipush 2
      // 139: anewarray 515
      // 13c: dup_x2
      // 13d: dup_x2
      // 13e: pop
      // 13f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 142: bipush 1
      // 143: swap
      // 144: aastore
      // 145: dup_x1
      // 146: swap
      // 147: bipush 0
      // 148: swap
      // 149: aastore
      // 14a: invokevirtual a/Uv.S ([Ljava/lang/Object;)V
      // 14d: goto 15a
      // 150: ldc2_w -6092827598294146274
      // 153: lload 1
      // 154: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: aload 0
      // 15b: sipush 14085
      // 15e: ldc2_w 4171203065694860552
      // 161: lload 1
      // 162: lxor
      // 163: invokedynamic h (IJ)I bsm=a/Uv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: putfield a/Uv.J I
      // 16b: return
      // try (18 -> 24): 25 java/lang/MatchException
      // try (21 -> 30): 30 java/lang/MatchException
      // try (51 -> 54): 55 java/lang/MatchException
      // try (52 -> 62): 63 java/lang/MatchException
      // try (59 -> 73): 74 java/lang/MatchException
      // try (67 -> 86): 87 java/lang/MatchException
      // try (78 -> 92): 93 java/lang/MatchException
      // try (91 -> 100): 101 java/lang/MatchException
      // try (97 -> 122): 123 java/lang/MatchException
      // try (127 -> 147): 148 java/lang/MatchException
   }

   private void l(short param1, int param2, char param3, M param4, DH param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: iload 1
      // 001: i2l
      // 002: bipush 48
      // 004: lshl
      // 005: iload 2
      // 006: i2l
      // 007: bipush 32
      // 009: lshl
      // 00a: bipush 16
      // 00c: lushr
      // 00d: lor
      // 00e: iload 3
      // 00f: i2l
      // 010: bipush 48
      // 012: lshl
      // 013: bipush 48
      // 015: lushr
      // 016: lor
      // 017: getstatic a/Uv.f J
      // 01a: lxor
      // 01b: lstore 6
      // 01d: lload 6
      // 01f: dup2
      // 020: ldc2_w 65186471538814
      // 023: lxor
      // 024: lstore 8
      // 026: dup2
      // 027: ldc2_w 130030626650840
      // 02a: lxor
      // 02b: lstore 10
      // 02d: pop2
      // 02e: ldc2_w 1161214097237096926
      // 031: lload 6
      // 033: invokedynamic s (JJ)Ljava/lang/String; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: new java/util/ArrayList
      // 03b: dup
      // 03c: invokespecial java/util/ArrayList.<init> ()V
      // 03f: astore 13
      // 041: astore 12
      // 043: aload 5
      // 045: invokevirtual a/DH.Iu ()Ljava/util/List;
      // 048: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 04d: astore 14
      // 04f: aload 14
      // 051: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 056: ifeq 0f6
      // 059: aload 14
      // 05b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 060: checkcast a/CEi
      // 063: astore 15
      // 065: iload 1
      // 066: iflt 06e
      // 069: aload 12
      // 06b: ifnonnull 13e
      // 06e: aload 15
      // 070: invokevirtual a/CEi.eK ()Z
      // 073: iload 3
      // 074: ifle 0c3
      // 077: aload 12
      // 079: ifnonnull 0c3
      // 07c: goto 08a
      // 07f: ldc2_w 1161297955476707442
      // 082: lload 6
      // 084: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: ifeq 0f1
      // 08d: goto 09b
      // 090: ldc2_w 1161297955476707442
      // 093: lload 6
      // 095: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: aload 0
      // 09c: lload 10
      // 09e: aload 15
      // 0a0: bipush 2
      // 0a1: anewarray 515
      // 0a4: dup_x1
      // 0a5: swap
      // 0a6: bipush 1
      // 0a7: swap
      // 0a8: aastore
      // 0a9: dup_x2
      // 0aa: dup_x2
      // 0ab: pop
      // 0ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0af: bipush 0
      // 0b0: swap
      // 0b1: aastore
      // 0b2: invokevirtual a/Uv.E ([Ljava/lang/Object;)Z
      // 0b5: goto 0c3
      // 0b8: ldc2_w 1161297955476707442
      // 0bb: lload 6
      // 0bd: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 12
      // 0c5: ifnonnull 0f0
      // 0c8: ifeq 0f1
      // 0cb: goto 0d9
      // 0ce: ldc2_w 1161297955476707442
      // 0d1: lload 6
      // 0d3: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 13
      // 0db: aload 15
      // 0dd: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0e2: goto 0f0
      // 0e5: ldc2_w 1161297955476707442
      // 0e8: lload 6
      // 0ea: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: pop
      // 0f1: aload 12
      // 0f3: ifnull 04f
      // 0f6: iload 3
      // 0f7: iflt 13e
      // 0fa: aload 13
      // 0fc: invokeinterface java/util/List.isEmpty ()Z 1
      // 101: ifne 12c
      // 104: aload 0
      // 105: aload 13
      // 107: lload 8
      // 109: bipush 2
      // 10a: anewarray 515
      // 10d: dup_x2
      // 10e: dup_x2
      // 10f: pop
      // 110: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 113: bipush 1
      // 114: swap
      // 115: aastore
      // 116: dup_x1
      // 117: swap
      // 118: bipush 0
      // 119: swap
      // 11a: aastore
      // 11b: invokevirtual a/Uv.S ([Ljava/lang/Object;)V
      // 11e: goto 12c
      // 121: ldc2_w 1161297955476707442
      // 124: lload 6
      // 126: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: aload 0
      // 12d: sipush 14085
      // 130: ldc2_w 4171240165067165284
      // 133: lload 6
      // 135: lxor
      // 136: invokedynamic h (IJ)I bsm=a/Uv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: putfield a/Uv.J I
      // 13e: return
      // try (52 -> 60): 61 java/lang/MatchException
      // try (54 -> 66): 67 java/lang/MatchException
      // try (65 -> 89): 90 java/lang/MatchException
      // try (94 -> 97): 98 java/lang/MatchException
      // try (96 -> 105): 106 java/lang/MatchException
      // try (113 -> 136): 137 java/lang/MatchException
   }

   private void S(Object[] param1) {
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
      // 004: checkcast java/util/List
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/Uv.f J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 9684594785260
      // 01f: lxor
      // 020: lstore 5
      // 022: pop2
      // 023: ldc2_w -3491675525577841080
      // 026: lload 2
      // 027: invokedynamic s (JJ)Ljava/lang/String; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: aload 4
      // 02e: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 033: checkcast a/CEi
      // 036: astore 8
      // 038: astore 7
      // 03a: aload 4
      // 03c: aload 7
      // 03e: ifnonnull 07e
      // 041: invokeinterface java/util/List.size ()I 1
      // 046: bipush 1
      // 047: if_icmpne 07c
      // 04a: goto 057
      // 04d: ldc2_w -3491512522015750172
      // 050: lload 2
      // 051: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: aload 8
      // 059: invokevirtual a/CEi.bG ()Ljava/lang/String;
      // 05c: sipush 6113
      // 05f: ldc2_w 8761611665345692729
      // 062: lload 2
      // 063: lxor
      // 064: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Uv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: swap
      // 06a: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 06f: goto 095
      // 072: ldc2_w -3491512522015750172
      // 075: lload 2
      // 076: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: aload 4
      // 07e: invokeinterface java/util/List.size ()I 1
      // 083: sipush 28718
      // 086: ldc2_w 3893130670111433714
      // 089: lload 2
      // 08a: lxor
      // 08b: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Uv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: invokedynamic makeConcatWithConstants (ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 095: astore 9
      // 097: aload 0
      // 098: new a/n5
      // 09b: dup
      // 09c: aload 9
      // 09e: aload 8
      // 0a0: invokevirtual a/CEi.gV ()La/wX;
      // 0a3: invokestatic a/mz.o (La/wq;)La/mz;
      // 0a6: invokestatic a/aZ.P ()J
      // 0a9: invokespecial a/n5.<init> (Ljava/lang/String;La/mz;J)V
      // 0ac: putfield a/Uv.M La/n5;
      // 0af: aload 0
      // 0b0: getfield a/Uv.u La/AQ;
      // 0b3: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 0b6: checkcast java/lang/Boolean
      // 0b9: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0bc: aload 7
      // 0be: ifnonnull 0d3
      // 0c1: ifne 0d2
      // 0c4: goto 0d1
      // 0c7: ldc2_w -3491512522015750172
      // 0ca: lload 2
      // 0cb: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: return
      // 0d2: bipush 0
      // 0d3: istore 10
      // 0d5: iload 10
      // 0d7: aload 4
      // 0d9: invokeinterface java/util/List.size ()I 1
      // 0de: bipush 5
      // 0df: invokestatic java/lang/Math.min (II)I
      // 0e2: if_icmpge 16a
      // 0e5: aload 4
      // 0e7: iload 10
      // 0e9: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0ee: checkcast a/CEi
      // 0f1: astore 11
      // 0f3: aload 7
      // 0f5: lconst_1
      // 0f6: lload 2
      // 0f7: lcmp
      // 0f8: ifgt 154
      // 0fb: aload 11
      // 0fd: invokevirtual a/CEi.bG ()Ljava/lang/String;
      // 100: aload 11
      // 102: invokevirtual a/CEi.gV ()La/wX;
      // 105: bipush 1
      // 106: anewarray 515
      // 109: dup_x1
      // 10a: swap
      // 10b: bipush 0
      // 10c: swap
      // 10d: aastore
      // 10e: invokestatic a/Uv.W ([Ljava/lang/Object;)Ljava/lang/String;
      // 111: sipush 6113
      // 114: ldc2_w 8761611665345692729
      // 117: lload 2
      // 118: lxor
      // 119: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Uv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: dup_x2
      // 11f: pop
      // 120: sipush 32582
      // 123: ldc2_w 1289300551553821853
      // 126: lload 2
      // 127: lxor
      // 128: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Uv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: swap
      // 12e: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 133: lload 5
      // 135: dup2_x1
      // 136: pop2
      // 137: bipush 2
      // 138: anewarray 515
      // 13b: dup_x1
      // 13c: swap
      // 13d: bipush 1
      // 13e: swap
      // 13f: aastore
      // 140: dup_x2
      // 141: dup_x2
      // 142: pop
      // 143: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 146: bipush 0
      // 147: swap
      // 148: aastore
      // 149: invokestatic a/Uv.b ([Ljava/lang/Object;)V
      // 14c: ifnonnull 1dc
      // 14f: iinc 10 1
      // 152: aload 7
      // 154: ifnull 0d5
      // 157: lconst_0
      // 158: lload 2
      // 159: lcmp
      // 15a: ifgt 0f3
      // 15d: goto 16a
      // 160: ldc2_w -3491512522015750172
      // 163: lload 2
      // 164: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: aload 4
      // 16c: invokeinterface java/util/List.size ()I 1
      // 171: aload 7
      // 173: lload 2
      // 174: lconst_1
      // 175: lcmp
      // 176: ifle 1b0
      // 179: ifnonnull 1a3
      // 17c: bipush 5
      // 17d: if_icmple 1dc
      // 180: goto 18d
      // 183: ldc2_w -3491512522015750172
      // 186: lload 2
      // 187: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: aload 4
      // 18f: invokeinterface java/util/List.size ()I 1
      // 194: bipush 5
      // 195: isub
      // 196: goto 1a3
      // 199: ldc2_w -3491512522015750172
      // 19c: lload 2
      // 19d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: athrow
      // 1a3: sipush 28989
      // 1a6: ldc2_w 5486767175364879072
      // 1a9: lload 2
      // 1aa: lxor
      // 1ab: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Uv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: swap
      // 1b1: sipush 26030
      // 1b4: ldc2_w 4603294743037851249
      // 1b7: lload 2
      // 1b8: lxor
      // 1b9: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Uv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 1c3: lload 5
      // 1c5: dup2_x1
      // 1c6: pop2
      // 1c7: bipush 2
      // 1c8: anewarray 515
      // 1cb: dup_x1
      // 1cc: swap
      // 1cd: bipush 1
      // 1ce: swap
      // 1cf: aastore
      // 1d0: dup_x2
      // 1d1: dup_x2
      // 1d2: pop
      // 1d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d6: bipush 0
      // 1d7: swap
      // 1d8: aastore
      // 1d9: invokestatic a/Uv.b ([Ljava/lang/Object;)V
      // 1dc: return
      // try (31 -> 37): 38 java/lang/MatchException
      // try (34 -> 52): 52 java/lang/MatchException
      // try (65 -> 83): 84 java/lang/MatchException
      // try (102 -> 155): 160 java/lang/MatchException
      // try (164 -> 174): 175 java/lang/MatchException
      // try (172 -> 183): 184 java/lang/MatchException
   }

   private void M(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/Uv.f J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 7315404188550
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w -2582489590807857686
      // 1e: lload 2
      // 1f: invokedynamic s (JJ)Ljava/lang/String; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 0
      // 25: getfield a/Uv.g Ljava/util/List;
      // 28: invokeinterface java/util/List.clear ()V 1
      // 2d: astore 6
      // 2f: aload 0
      // 30: getfield a/Uv.d Ljava/util/List;
      // 33: invokeinterface java/util/List.clear ()V 1
      // 38: aload 0
      // 39: getfield a/Uv.w Ljava/util/List;
      // 3c: invokeinterface java/util/List.clear ()V 1
      // 41: aload 0
      // 42: getfield a/Uv.A Ljava/util/List;
      // 45: invokeinterface java/util/List.clear ()V 1
      // 4a: getstatic a/an.L La/mx;
      // 4d: invokeinterface a/mx.B ()La/z1; 1
      // 52: invokeinterface a/z1.f ()La/mz; 1
      // 57: astore 7
      // 59: aload 0
      // 5a: getfield a/Uv.k La/bN;
      // 5d: invokevirtual a/bN.f ()Ljava/lang/Object;
      // 60: checkcast java/lang/Double
      // 63: invokevirtual java/lang/Double.doubleValue ()D
      // 66: aload 0
      // 67: getfield a/Uv.k La/bN;
      // 6a: invokevirtual a/bN.f ()Ljava/lang/Object;
      // 6d: checkcast java/lang/Double
      // 70: invokevirtual java/lang/Double.doubleValue ()D
      // 73: dmul
      // 74: dstore 8
      // 76: aload 0
      // 77: aload 6
      // 79: ifnonnull d3
      // 7c: getfield a/Uv.N La/Hd;
      // 7f: aload 0
      // 80: aload 7
      // 82: lload 4
      // 84: dload 8
      // 86: invokedynamic accept (La/Uv;La/mz;JD)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/Uv.lambda$collect$0 (La/mz;JDLa/CEi;)V, (La/CEi;)V ]
      // 8b: invokevirtual a/Hd.m (Ljava/util/function/Consumer;)V
      // 8e: aload 0
      // 8f: getfield a/Uv.A Ljava/util/List;
      // 92: invokedynamic applyAsDouble ()Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, a/bi.MB ()D, (La/bi;)D ]
      // 97: invokestatic java/util/Comparator.comparingDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/Comparator;
      // 9a: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 9f: aload 0
      // a0: getfield a/Uv.A Ljava/util/List;
      // a3: invokeinterface java/util/List.size ()I 1
      // a8: sipush 25253
      // ab: ldc2_w 1198704210635626447
      // ae: lload 2
      // af: lxor
      // b0: invokedynamic h (IJ)I bsm=a/Uv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: if_icmple f6
      // b8: goto c5
      // bb: ldc2_w -2582371139084004282
      // be: lload 2
      // bf: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: athrow
      // c5: aload 0
      // c6: goto d3
      // c9: ldc2_w -2582371139084004282
      // cc: lload 2
      // cd: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: athrow
      // d3: getfield a/Uv.A Ljava/util/List;
      // d6: sipush 25253
      // d9: ldc2_w 1198704210635626447
      // dc: lload 2
      // dd: lxor
      // de: invokedynamic h (IJ)I bsm=a/Uv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: aload 0
      // e4: getfield a/Uv.A Ljava/util/List;
      // e7: invokeinterface java/util/List.size ()I 1
      // ec: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
      // f1: invokeinterface java/util/List.clear ()V 1
      // f6: return
      // try (50 -> 74): 75 java/lang/MatchException
      // try (53 -> 80): 81 java/lang/MatchException
   }

   private void L(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 2
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 3
      // 020: pop
      // 021: iload 4
      // 023: i2l
      // 024: bipush 32
      // 026: lshl
      // 027: iload 2
      // 028: i2l
      // 029: bipush 40
      // 02b: lshl
      // 02c: bipush 32
      // 02e: lushr
      // 02f: lor
      // 030: iload 3
      // 031: i2l
      // 032: bipush 56
      // 034: lshl
      // 035: bipush 56
      // 037: lushr
      // 038: lor
      // 039: getstatic a/Uv.f J
      // 03c: lxor
      // 03d: lstore 5
      // 03f: lload 5
      // 041: dup2
      // 042: ldc2_w 111577728226632
      // 045: lxor
      // 046: lstore 7
      // 048: pop2
      // 049: ldc2_w 7476916689107963392
      // 04c: lload 5
      // 04e: invokedynamic s (JJ)Ljava/lang/String; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: astore 9
      // 055: aload 9
      // 057: aload 0
      // 058: lload 7
      // 05a: bipush 1
      // 05b: anewarray 515
      // 05e: dup_x2
      // 05f: dup_x2
      // 060: pop
      // 061: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 064: bipush 0
      // 065: swap
      // 066: aastore
      // 067: invokevirtual a/Uv.Q ([Ljava/lang/Object;)V
      // 06a: ifnonnull 0c2
      // 06d: aload 0
      // 06e: getfield a/Uv.b La/rR;
      // 071: invokevirtual a/rR.P ()Z
      // 074: ifne 091
      // 077: goto 085
      // 07a: ldc2_w 7477079680241495980
      // 07d: lload 5
      // 07f: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: return
      // 086: ldc2_w 7477079680241495980
      // 089: lload 5
      // 08b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: new a/_u
      // 094: dup
      // 095: getstatic a/an.L La/mx;
      // 098: invokeinterface a/mx.j ()La/CE2; 1
      // 09d: invokespecial a/_u.<init> (La/il;)V
      // 0a0: aload 0
      // 0a1: getfield a/Uv.s La/AT;
      // 0a4: getstatic a/an.L La/mx;
      // 0a7: invokeinterface a/mx.B ()La/z1; 1
      // 0ac: invokeinterface a/z1.f ()La/mz; 1
      // 0b1: invokevirtual a/AT.i (La/mz;)La/Ac;
      // 0b4: aload 0
      // 0b5: getfield a/Uv.s La/AT;
      // 0b8: invokevirtual a/AT.h ()La/fM;
      // 0bb: aload 0
      // 0bc: getfield a/Uv.c Ljava/util/List;
      // 0bf: invokestatic a/jY.t (La/L_;La/Ac;La/fM;Ljava/util/List;)V
      // 0c2: aload 0
      // 0c3: getfield a/Uv.c Ljava/util/List;
      // 0c6: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0cb: astore 10
      // 0cd: aload 10
      // 0cf: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0d4: ifeq 13a
      // 0d7: aload 10
      // 0d9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0de: checkcast a/cD
      // 0e1: astore 11
      // 0e3: aload 0
      // 0e4: getfield a/Uv.z Ljava/util/List;
      // 0e7: aload 0
      // 0e8: getfield a/Uv.s La/AT;
      // 0eb: invokevirtual a/AT.U ()Z
      // 0ee: aload 9
      // 0f0: ifnonnull 117
      // 0f3: ifeq 11a
      // 0f6: goto 104
      // 0f9: ldc2_w 7477079680241495980
      // 0fc: lload 5
      // 0fe: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: aload 11
      // 106: invokevirtual a/cD.WL ()I
      // 109: goto 117
      // 10c: ldc2_w 7477079680241495980
      // 10f: lload 5
      // 111: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: goto 11b
      // 11a: bipush 0
      // 11b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 120: checkcast java/util/List
      // 123: new a/W5
      // 126: dup
      // 127: aload 11
      // 129: invokevirtual a/cD.yo ()La/wX;
      // 12c: invokespecial a/W5.<init> (La/wX;)V
      // 12f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 134: pop
      // 135: aload 9
      // 137: ifnull 0cd
      // 13a: return
      // try (51 -> 69): 70 java/lang/MatchException
      // try (65 -> 75): 75 java/lang/MatchException
      // try (107 -> 115): 116 java/lang/MatchException
      // try (114 -> 122): 123 java/lang/MatchException
   }

   private void Q(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:16 from source 13_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:74)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:54)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:43)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:317)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/Uv.f J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 6729331827555071136
      // 15: lload 2
      // 16: invokedynamic s (JJ)Ljava/lang/String; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/Uv.c Ljava/util/List;
      // 1f: invokeinterface java/util/List.clear ()V 1
      // 24: astore 4
      // 26: bipush 0
      // 27: istore 5
      // 29: iload 5
      // 2b: aload 0
      // 2c: getfield a/Uv.z Ljava/util/List;
      // 2f: invokeinterface java/util/List.size ()I 1
      // 34: if_icmpge 52
      // 37: aload 0
      // 38: getfield a/Uv.z Ljava/util/List;
      // 3b: iload 5
      // 3d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 42: checkcast java/util/List
      // 45: invokeinterface java/util/List.clear ()V 1
      // 4a: aload 4
      // 4c: iinc 5 1
      // 4f: ifnull 29
      // 52: lconst_1
      // 53: lload 2
      // 54: lcmp
      // 55: ifge 4a
      // 58: return
   }

   private void K(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/Uv.f J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -1377189510900497120
      // 15: lload 2
      // 16: invokedynamic s (JJ)Ljava/lang/String; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 52
      // 23: getfield a/Uv.X La/AQ;
      // 26: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 29: checkcast java/lang/Boolean
      // 2c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2f: ifne 4a
      // 32: goto 3f
      // 35: ldc2_w -1377106254525340532
      // 38: lload 2
      // 39: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: return
      // 40: ldc2_w -1377106254525340532
      // 43: lload 2
      // 44: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 0
      // 4b: getfield a/Uv.O La/Pw;
      // 4e: invokevirtual a/Pw.f ()V
      // 51: aload 0
      // 52: getfield a/Uv.A Ljava/util/List;
      // 55: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 5a: astore 5
      // 5c: aload 5
      // 5e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 63: ifeq e4
      // 66: aload 5
      // 68: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 6d: checkcast a/bi
      // 70: astore 6
      // 72: aload 4
      // 74: aload 6
      // 76: invokevirtual a/bi.ip ()La/mz;
      // 79: astore 7
      // 7b: ifnonnull f1
      // 7e: aload 7
      // 80: getfield a/mz.l D
      // 83: invokestatic java/lang/Math.floor (D)D
      // 86: d2i
      // 87: aload 7
      // 89: getfield a/mz.W D
      // 8c: invokestatic java/lang/Math.floor (D)D
      // 8f: d2i
      // 90: aload 7
      // 92: getfield a/mz.T D
      // 95: invokestatic java/lang/Math.floor (D)D
      // 98: d2i
      // 99: invokestatic a/wX.m (III)J
      // 9c: lstore 8
      // 9e: aload 4
      // a0: aload 0
      // a1: getfield a/Uv.O La/Pw;
      // a4: lload 8
      // a6: aload 7
      // a8: dconst_0
      // a9: ldc2_w 1.2
      // ac: dconst_0
      // ad: invokevirtual a/mz.x (DDD)La/mz;
      // b0: invokevirtual a/Pw.W (JLa/mz;)Ljava/lang/Object;
      // b3: checkcast a/Ld
      // b6: aload 0
      // b7: getfield a/Uv.j La/AG;
      // ba: invokevirtual a/AG.C ()La/pD;
      // bd: invokevirtual a/Ld.f (La/pD;)La/Ld;
      // c0: aload 6
      // c2: invokevirtual a/bi.hJ ()Ljava/lang/String;
      // c5: invokevirtual a/Ld.w (Ljava/lang/String;)La/Ld;
      // c8: aload 6
      // ca: invokevirtual a/bi.MB ()D
      // cd: invokestatic java/lang/Math.round (D)J
      // d0: invokestatic java/lang/String.valueOf (J)Ljava/lang/String;
      // d3: ldc_w "M"
      // d6: aload 0
      // d7: getfield a/Uv.j La/AG;
      // da: invokevirtual a/AG.C ()La/pD;
      // dd: invokevirtual a/Ld.l (Ljava/lang/String;Ljava/lang/String;La/pD;)La/Ld;
      // e0: pop
      // e1: ifnull 5c
      // e4: lload 2
      // e5: lconst_1
      // e6: lcmp
      // e7: iflt f1
      // ea: aload 0
      // eb: getfield a/Uv.O La/Pw;
      // ee: invokevirtual a/Pw.L ()V
      // f1: return
      // try (16 -> 24): 25 java/lang/MatchException
      // try (19 -> 30): 30 java/lang/MatchException
   }

   private boolean E(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast a/CEi
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/Uv.f J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w -8850313713598288658
      // 1d: lload 2
      // 1e: invokedynamic s (JJ)Ljava/lang/String; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 5
      // 25: aload 0
      // 26: aload 5
      // 28: ifnonnull 6f
      // 2b: getfield a/Uv.F La/AQ;
      // 2e: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 31: checkcast java/lang/Boolean
      // 34: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 37: ifeq 6e
      // 3a: goto 47
      // 3d: ldc2_w -8850159486370247358
      // 40: lload 2
      // 41: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 4
      // 49: invokevirtual a/CEi.eK ()Z
      // 4c: aload 5
      // 4e: ifnonnull 9a
      // 51: goto 5e
      // 54: ldc2_w -8850159486370247358
      // 57: lload 2
      // 58: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: ifeq 99
      // 61: goto 6e
      // 64: ldc2_w -8850159486370247358
      // 67: lload 2
      // 68: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: getfield a/Uv.S La/bJ;
      // 72: aload 4
      // 74: invokevirtual a/CEi.gV ()La/wX;
      // 77: invokevirtual a/wX.O ()I
      // 7a: i2d
      // 7b: invokevirtual a/bJ.c (D)Z
      // 7e: lload 2
      // 7f: lconst_1
      // 80: lcmp
      // 81: ifle a7
      // 84: aload 5
      // 86: ifnonnull a7
      // 89: ifne 9b
      // 8c: goto 99
      // 8f: ldc2_w -8850159486370247358
      // 92: lload 2
      // 93: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: bipush 0
      // 9a: ireturn
      // 9b: getstatic a/gN.L [I
      // 9e: aload 4
      // a0: invokevirtual a/CEi.Il ()La/Kd;
      // a3: invokevirtual a/Kd.ordinal ()I
      // a6: iaload
      // a7: tableswitch 29 1 4 49 59 69 79
      // c4: new java/lang/MatchException
      // c7: dup
      // c8: aconst_null
      // c9: aconst_null
      // ca: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // cd: athrow
      // ce: ldc2_w -8850159486370247358
      // d1: lload 2
      // d2: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/Uv.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: athrow
      // d8: aload 0
      // d9: getfield a/Uv.D La/rR;
      // dc: invokevirtual a/rR.P ()Z
      // df: goto fd
      // e2: aload 0
      // e3: getfield a/Uv.h La/rR;
      // e6: invokevirtual a/rR.P ()Z
      // e9: goto fd
      // ec: aload 0
      // ed: getfield a/Uv.v La/rR;
      // f0: invokevirtual a/rR.P ()Z
      // f3: goto fd
      // f6: aload 0
      // f7: getfield a/Uv.q La/rR;
      // fa: invokevirtual a/rR.P ()Z
      // fd: ireturn
      // try (21 -> 29): 30 java/lang/MatchException
      // try (24 -> 38): 39 java/lang/MatchException
      // try (34 -> 44): 45 java/lang/MatchException
      // try (50 -> 63): 64 java/lang/MatchException
      // try (75 -> 82): 82 java/lang/MatchException
   }

   private void c(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = f ^ var2;
      long var4 = var2 ^ 36912586799019L;
      this.g.clear();
      this.d.clear();
      this.w.clear();
      this.A.clear();
      this.Q(new Object[]{var4});
      this.O.A();
   }

   private static void b(Object[] var0) {
      String var1 = (String)var0[1];
      long var2 = (Long)var0[0];
      var2 = f ^ var2;
      ia.N().g().X(sa.w(a<"b">(8209, 2722482715599677391L ^ var2) + var1));
   }

   private static String W(Object[] var0) {
      wX var1 = (wX)var0[0];
      return var1.W() + " " + var1.O() + " " + var1.S();
   }

   @Generated
   public @Nullable n5 M() {
      return this.M;
   }

   public static void n(String var0) {
      a = var0;
   }

   public static String i() {
      return a;
   }

   static {
      long var25 = f ^ 38716456935322L;
      a();
      c<"s">(null, -5733075994023366156L, var25);
      Cipher var16;
      Cipher var10000 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)(var25 << var17 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var23 = new String[7];
      int var21 = 0;
      String var20 = "æ\u001aiPÏÈi\r1ÁÞowùt\u001a\u0010;\u009eÖøä\u0093bñb!ðóðAnN\u0010Ü;È¨k÷3\u008aú«ÿ×\u0091ìxn\u0018Tu\u009cþWqüì\u00ad\u0093y7!7'e¢ß=\u0011\u008a\tdA \u0099â·@\u001a\u0003\u001cÒ]±ïËªÙç}@\tvó\u0096ch³\u008c\u0089ü\u0004\u0002J\bq";
      int var22 = "æ\u001aiPÏÈi\r1ÁÞowùt\u001a\u0010;\u009eÖøä\u0093bñb!ðóðAnN\u0010Ü;È¨k÷3\u008aú«ÿ×\u0091ìxn\u0018Tu\u009cþWqüì\u00ad\u0093y7!7'e¢ß=\u0011\u008a\tdA \u0099â·@\u001a\u0003\u001cÒ]±ïËªÙç}@\tvó\u0096ch³\u008c\u0089ü\u0004\u0002J\bq"
         .length();
      char var19 = 16;
      int var29 = -1;

      label64:
      while (true) {
         String var30 = var20.substring(++var29, var29 + var19);
         int var10001 = -1;

         while (true) {
            byte[] var24 = var16.doFinal(var30.getBytes("ISO-8859-1"));
            String var43 = a(var24).intern();
            switch (var10001) {
               case 0:
                  var23[var21++] = var43;
                  if ((var29 += var19) >= var22) {
                     n = var23;
                     o = new ConcurrentHashMap();
                     ab = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var25 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[39];
                     int var8 = 0;
                     String var9 = "VaÐ\"Sz'öÏbãó\f¯Î\u0087\u008c÷\u0007öLY\u0017&ÛÓ\\á'yº\u0086§+« _-]_\u008dÜS\u007fÅp¶\u000b\u00030n\u0000¶\u0016ô\u008fý\u0093kX8\u0092Ýúû¤ÇªYøë\t¡ë._=VÉ@ÄúHc\u0006\u0081kyÑ\u0087\u001cÅZFèúB'\u0091bd\u0014\u0012\u0096ëjä\u0004ñ~`öÜ³®ut£Â}\u0093°*å«Â;!\"WqêB«Á\u0007À4®Åà\u001f\u0018BÍ×¿\u0010|S=\u0017ÎWR\u000bà?\u0090\u0019Û\u0000\u001a\u001cßj´ \u009bG£q\u000bÕàQÎ\u0015]\\\u009b\u0080\u0017\u008b°ÚJ8ùï\u008e\u000eäI¹?\u0090\u0086ºn\u0083ÏÇàWúÌ¸Ê\u0006\u0086VÂ*<\u009103ÐÓègç±ûÒ\u0089\u0095\u001b\u0019AFÀ\u0088²Eè¼¾6\u0088\u0083\u008e}ìY\u0013ï·YñlÇ\u0012A\u001d\u007f¥R\b\u0001\t\u0016\u0091ô*æ\u007fAÝ\u009cEÒyºUËpÉS×jgß%½\u00ad¯ðáyÓ\u0006\u009a\u0088Ñ";
                     int var10 = "VaÐ\"Sz'öÏbãó\f¯Î\u0087\u008c÷\u0007öLY\u0017&ÛÓ\\á'yº\u0086§+« _-]_\u008dÜS\u007fÅp¶\u000b\u00030n\u0000¶\u0016ô\u008fý\u0093kX8\u0092Ýúû¤ÇªYøë\t¡ë._=VÉ@ÄúHc\u0006\u0081kyÑ\u0087\u001cÅZFèúB'\u0091bd\u0014\u0012\u0096ëjä\u0004ñ~`öÜ³®ut£Â}\u0093°*å«Â;!\"WqêB«Á\u0007À4®Åà\u001f\u0018BÍ×¿\u0010|S=\u0017ÎWR\u000bà?\u0090\u0019Û\u0000\u001a\u001cßj´ \u009bG£q\u000bÕàQÎ\u0015]\\\u009b\u0080\u0017\u008b°ÚJ8ùï\u008e\u000eäI¹?\u0090\u0086ºn\u0083ÏÇàWúÌ¸Ê\u0006\u0086VÂ*<\u009103ÐÓègç±ûÒ\u0089\u0095\u001b\u0019AFÀ\u0088²Eè¼¾6\u0088\u0083\u008e}ìY\u0013ï·YñlÇ\u0012A\u001d\u007f¥R\b\u0001\t\u0016\u0091ô*æ\u007fAÝ\u009cEÒyºUËpÉS×jgß%½\u00ad¯ðáyÓ\u0006\u009a\u0088Ñ"
                        .length();
                     byte var7 = 0;

                     label46:
                     while (true) {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        long[] var33 = var11;
                        var10001 = var8++;
                        long var47 = (var12[0] & 255L) << 56
                           | (var12[1] & 255L) << 48
                           | (var12[2] & 255L) << 40
                           | (var12[3] & 255L) << 32
                           | (var12[4] & 255L) << 24
                           | (var12[5] & 255L) << 16
                           | (var12[6] & 255L) << 8
                           | var12[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var13 = var47;
                           byte[] var15 = var5.doFinal(
                              new byte[]{
                                 (byte)(var13 >>> 56),
                                 (byte)(var13 >>> 48),
                                 (byte)(var13 >>> 40),
                                 (byte)(var13 >>> 32),
                                 (byte)(var13 >>> 24),
                                 (byte)(var13 >>> 16),
                                 (byte)(var13 >>> 8),
                                 (byte)var13
                              }
                           );
                           long var55 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           switch (var52) {
                              case 0:
                                 var33[var10001] = var55;
                                 if (var7 >= var10) {
                                    I = var11;
                                    V = new ConcurrentHashMap();
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var25 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = -8246999199236043214L;
                                    byte[] var4 = var0.doFinal(
                                       new byte[]{
                                          (byte)(var2 >>> 56),
                                          (byte)(var2 >>> 48),
                                          (byte)(var2 >>> 40),
                                          (byte)(var2 >>> 32),
                                          (byte)(var2 >>> 24),
                                          (byte)(var2 >>> 16),
                                          (byte)(var2 >>> 8),
                                          (byte)var2
                                       }
                                    );
                                    long var50 = (var4[0] & 255L) << 56
                                       | (var4[1] & 255L) << 48
                                       | (var4[2] & 255L) << 40
                                       | (var4[3] & 255L) << 32
                                       | (var4[4] & 255L) << 24
                                       | (var4[5] & 255L) << 16
                                       | (var4[6] & 255L) << 8
                                       | var4[7] & 255L;
                                    byte var41 = -1;
                                    cb = var50;
                                    return;
                                 }
                                 break;
                              default:
                                 var33[var10001] = var55;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "WÏZ4iÒ·W\u00137N,k\u000e\u001f\u001e";
                                 var10 = "WÏZ4iÒ·W\u00137N,k\u000e\u001f\u001e".length();
                                 var7 = 0;
                           }

                           byte var40 = var7;
                           var7 += 8;
                           var12 = var9.substring(var40, var7).getBytes("ISO-8859-1");
                           var33 = var11;
                           var10001 = var8++;
                           var47 = (var12[0] & 255L) << 56
                              | (var12[1] & 255L) << 48
                              | (var12[2] & 255L) << 40
                              | (var12[3] & 255L) << 32
                              | (var12[4] & 255L) << 24
                              | (var12[5] & 255L) << 16
                              | (var12[6] & 255L) << 8
                              | var12[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var19 = var20.charAt(var29);
                  break;
               default:
                  var23[var21++] = var43;
                  if ((var29 += var19) < var22) {
                     var19 = var20.charAt(var29);
                     continue label64;
                  }

                  var20 = "\u0090tM\u0094²\u0000æâãÜBÈk\u0010\u0015\u0004`\u0098ðéC\u009b\u009511W\u0098\u009d\u0087\tñ\u001a-dî¼sÅge\u0010eÌ\u007f\u0099vñ\u0002\u0012\u000bcý4Il¢\u0080";
                  var22 = "\u0090tM\u0094²\u0000æâãÜBÈk\u0010\u0015\u0004`\u0098ðéC\u009b\u009511W\u0098\u009d\u0087\tñ\u001a-dî¼sÅge\u0010eÌ\u007f\u0099vñ\u0002\u0012\u000bcý4Il¢\u0080"
                     .length();
                  var19 = '(';
                  var29 = -1;
            }

            var30 = var20.substring(++var29, var29 + var19);
            var10001 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7248;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = o.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])r.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            r.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Uv", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = n[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = o.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/Uv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10593;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = V.get(var14);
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
      long var5 = I[var3];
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
      Object[] var9 = (Object[])ab.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            ab.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Uv", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = V.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Uv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (fb[var4] != null) {
         return var4;
      }

      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 2;
         case 1 -> 39;
         case 2 -> 18;
         case 3 -> 25;
         case 4 -> 22;
         case 5 -> 5;
         case 6 -> 55;
         case 7 -> 19;
         case 8 -> 11;
         case 9 -> 47;
         case 10 -> 44;
         case 11 -> 49;
         case 12 -> 51;
         case 13 -> 12;
         case 14 -> 41;
         case 15 -> 4;
         case 16 -> 63;
         case 17 -> 26;
         case 18 -> 45;
         case 19 -> 13;
         case 20 -> 28;
         case 21 -> 43;
         case 22 -> 53;
         case 23 -> 59;
         case 24 -> 36;
         case 25 -> 48;
         case 26 -> 37;
         case 27 -> 29;
         case 28 -> 20;
         case 29 -> 32;
         case 30 -> 10;
         case 31 -> 40;
         case 32 -> 7;
         case 33 -> 33;
         case 34 -> 23;
         case 35 -> 16;
         case 36 -> 46;
         case 37 -> 21;
         case 38 -> 17;
         case 39 -> 14;
         case 40 -> 35;
         case 41 -> 50;
         case 42 -> 15;
         case 43 -> 27;
         case 44 -> 61;
         case 45 -> 54;
         case 46 -> 3;
         case 47 -> 0;
         case 48 -> 30;
         case 49 -> 34;
         case 50 -> 31;
         case 51 -> 62;
         case 52 -> 57;
         case 53 -> 38;
         case 54 -> 58;
         case 55 -> 52;
         case 56 -> 6;
         case 57 -> 60;
         case 58 -> 9;
         case 59 -> 24;
         case 60 -> 1;
         case 61 -> 56;
         case 62 -> 8;
         default -> 42;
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

      fb[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      db[0] = "\u0015q\u0015A";
      db[1] = "\u0007N\u001f*\u000b+\fA\u000eev3\u001fF\u0007,";
      db[2] = void.class;
      fb[2] = "java/lang/Void";
      db[3] = "|\u0002%f%uw\r4)Fxb\u0000;Bszs\u0013'ndw";
      db[4] = "1\u000eSU";
      db[5] = boolean.class;
      fb[5] = "java/lang/Boolean";
      db[6] = "3SC\r,P8\\RBM^3WV\u0018";
      db[7] = "SD\"G&d\r\u00056\n\u0018Uh@+K{cR\u0001)]i\u001c";
      db[8] = "\u007f8#U^h!$$9M\u001az~(\u0005@\"=)$\u0006,";
      db[9] = "H\u0019\\k\u0003\u0006\u0016\u0005[\u0007\u0017tM_W;\u001dL\n\b[8qM\u0015\u001d[vN\u0014\u0015_N\u0007";
      db[10] = "p&;L\u0018E.:< \u00037v<b\\P\f!*>Xj\r+b'\u001aQZ=># ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = db[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(fb[var4], false, Uv.class.getClassLoader());
            db[var4] = var5;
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
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = fb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            db[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  db[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(452261010426317L, 0L);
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
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = fb[var4];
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
            db[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(452261010426317L, 0L);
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
                  db[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(452261010426317L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 246 && var8 != 'K' && var8 != 222 && var8 != 239) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)db[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 's') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)db[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 246) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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
         throw new RuntimeException("a/Uv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
