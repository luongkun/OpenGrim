package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.ref.WeakReference;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.Generated;
import org.jspecify.annotations.Nullable;

public class Ut extends xC implements F5 {
   private final AQ M;
   private final AQ n;
   private final AQ G;
   private final AQ S;
   private final AG A;
   private final AG I;
   private final bN V;
   private final kx g;
   private final CFP j;
   private final S9 b;
   private final Ql E;
   private final ZE r;
   private final sq k;
   private final List<cY> X;
   private final List<cY> s;
   private final List<W5> D;
   private @Nullable n5 N;
   private double L;
   private boolean w;
   private WeakReference<il> f;
   private static final long a = odd.fC(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final ConcurrentMap o;
   private static final Map p;
   private static final Object[] q = new Object[7];
   private static final String[] u = new String[7];

   public Ut() {
      long var1 = a ^ 73071679142977L;
      long var3 = var1 ^ 15847428187756L;
      long var5 = var1 ^ 124162502601842L;
      super(eu.B(b<"h">(25961, 3396916899537478338L ^ var1), false, zO.Z));
      int[] var10004 = new int[b<"h">(25035, 6090535622936192595L ^ var1)];
      var10004[0] = b<"h">(3063, 4018076111109033026L ^ var1);
      var10004[1] = b<"h">(23188, 8448894310867721531L ^ var1);
      var10004[2] = b<"h">(15786, 322490174135056921L ^ var1);
      var10004[3] = b<"h">(22236, 3971802169590501732L ^ var1);
      var10004[4] = b<"h">(11192, 4975045211113794563L ^ var1);
      var10004[5] = b<"h">(23188, 8448894310867721531L ^ var1);
      var10004[b<"h">(2484, 8438506996108529172L ^ var1)] = b<"h">(22236, 3971802169590501732L ^ var1);
      var10004[b<"h">(32276, 8185425123689920939L ^ var1)] = b<"h">(30534, 5434937688330367208L ^ var1);
      var10004[b<"h">(21787, 8047791381108576939L ^ var1)] = b<"h">(11027, 4628811082732874913L ^ var1);
      var10004[b<"h">(30841, 8740711754320805828L ^ var1)] = b<"h">(2473, 2672826186662907404L ^ var1);
      var10004[b<"h">(2251, 5288181914512559970L ^ var1)] = b<"h">(17690, 3859506397237887675L ^ var1);
      this.M = new AQ(this, N9.N(var10004)).A(false);
      var10004 = new int[b<"h">(23530, 2569776360245288027L ^ var1)];
      var10004[0] = b<"h">(17800, 5279616050728092192L ^ var1);
      var10004[1] = b<"h">(11027, 4628811082732874913L ^ var1);
      var10004[2] = b<"h">(23188, 8448894310867721531L ^ var1);
      var10004[3] = b<"h">(30641, 3087813046874697756L ^ var1);
      var10004[4] = b<"h">(22236, 3971802169590501732L ^ var1);
      var10004[5] = b<"h">(30534, 5434937688330367208L ^ var1);
      var10004[b<"h">(2484, 8438506996108529172L ^ var1)] = b<"h">(11027, 4628811082732874913L ^ var1);
      var10004[b<"h">(32276, 8185425123689920939L ^ var1)] = b<"h">(2473, 2672826186662907404L ^ var1);
      var10004[b<"h">(21787, 8047791381108576939L ^ var1)] = b<"h">(11691, 1825625202927282695L ^ var1);
      var10004[b<"h">(30841, 8740711754320805828L ^ var1)] = b<"h">(15786, 322490174135056921L ^ var1);
      var10004[b<"h">(2251, 5288181914512559970L ^ var1)] = b<"h">(14736, 5020191081613770279L ^ var1);
      var10004[b<"h">(25035, 6090535622936192595L ^ var1)] = b<"h">(25798, 6538645988863107937L ^ var1);
      this.n = new AQ(this, N9.N(var10004)).A(false);
      var10004 = new int[b<"h">(28701, 3952064387471734695L ^ var1)];
      var10004[0] = b<"h">(30534, 5434937688330367208L ^ var1);
      var10004[1] = b<"h">(27818, 8640760518748695296L ^ var1);
      var10004[2] = b<"h">(14736, 5020191081613770279L ^ var1);
      var10004[3] = b<"h">(2473, 2672826186662907404L ^ var1);
      var10004[4] = b<"h">(31717, 6658148658482150483L ^ var1);
      var10004[5] = b<"h">(22236, 3971802169590501732L ^ var1);
      var10004[b<"h">(2484, 8438506996108529172L ^ var1)] = b<"h">(2467, 3614262335354867205L ^ var1);
      var10004[b<"h">(32276, 8185425123689920939L ^ var1)] = b<"h">(11691, 1825625202927282695L ^ var1);
      var10004[b<"h">(21787, 8047791381108576939L ^ var1)] = b<"h">(22236, 3971802169590501732L ^ var1);
      var10004[b<"h">(30841, 8740711754320805828L ^ var1)] = b<"h">(11192, 4975045211113794563L ^ var1);
      var10004[b<"h">(2251, 5288181914512559970L ^ var1)] = b<"h">(23188, 8448894310867721531L ^ var1);
      var10004[b<"h">(25035, 6090535622936192595L ^ var1)] = b<"h">(15786, 322490174135056921L ^ var1);
      var10004[b<"h">(23530, 2569776360245288027L ^ var1)] = b<"h">(15786, 322490174135056921L ^ var1);
      var10004[b<"h">(29674, 3875906493398283348L ^ var1)] = b<"h">(27818, 8640760518748695296L ^ var1);
      var10004[b<"h">(5594, 2700790347901473401L ^ var1)] = b<"h">(14736, 5020191081613770279L ^ var1);
      this.G = new AQ(this, N9.N(var10004)).A(true);
      var10004 = new int[b<"h">(28206, 2276458586321774994L ^ var1)];
      var10004[0] = b<"h">(30398, 3639533495441453319L ^ var1);
      var10004[1] = b<"h">(26252, 5200461409091117358L ^ var1);
      var10004[2] = b<"h">(15786, 322490174135056921L ^ var1);
      var10004[3] = b<"h">(11027, 4628811082732874913L ^ var1);
      var10004[4] = b<"h">(27818, 8640760518748695296L ^ var1);
      var10004[5] = b<"h">(26252, 5200461409091117358L ^ var1);
      var10004[b<"h">(2484, 8438506996108529172L ^ var1)] = b<"h">(15786, 322490174135056921L ^ var1);
      var10004[b<"h">(32276, 8185425123689920939L ^ var1)] = b<"h">(11027, 4628811082732874913L ^ var1);
      var10004[b<"h">(21787, 8047791381108576939L ^ var1)] = b<"h">(17690, 3859506397237887675L ^ var1);
      var10004[b<"h">(30841, 8740711754320805828L ^ var1)] = b<"h">(22236, 3971802169590501732L ^ var1);
      var10004[b<"h">(2251, 5288181914512559970L ^ var1)] = b<"h">(17800, 5279616050728092192L ^ var1);
      var10004[b<"h">(25035, 6090535622936192595L ^ var1)] = b<"h">(23188, 8448894310867721531L ^ var1);
      var10004[b<"h">(23530, 2569776360245288027L ^ var1)] = b<"h">(18424, 8150697156485333068L ^ var1);
      var10004[b<"h">(29674, 3875906493398283348L ^ var1)] = b<"h">(31717, 6658148658482150483L ^ var1);
      var10004[b<"h">(5594, 2700790347901473401L ^ var1)] = b<"h">(15916, 797291140877728136L ^ var1);
      var10004[b<"h">(28701, 3952064387471734695L ^ var1)] = b<"h">(14736, 5020191081613770279L ^ var1);
      this.S = new AQ(this, N9.N(var10004)).A(true);
      var10004 = new int[b<"h">(2251, 5288181914512559970L ^ var1)];
      var10004[0] = b<"h">(18900, 5099969744568405581L ^ var1);
      var10004[1] = b<"h">(31717, 6658148658482150483L ^ var1);
      var10004[2] = b<"h">(14736, 5020191081613770279L ^ var1);
      var10004[3] = b<"h">(2473, 2672826186662907404L ^ var1);
      var10004[4] = b<"h">(22236, 3971802169590501732L ^ var1);
      var10004[5] = b<"h">(30534, 5434937688330367208L ^ var1);
      var10004[b<"h">(2484, 8438506996108529172L ^ var1)] = b<"h">(23188, 8448894310867721531L ^ var1);
      var10004[b<"h">(32276, 8185425123689920939L ^ var1)] = b<"h">(27818, 8640760518748695296L ^ var1);
      var10004[b<"h">(21787, 8047791381108576939L ^ var1)] = b<"h">(23188, 8448894310867721531L ^ var1);
      var10004[b<"h">(30841, 8740711754320805828L ^ var1)] = b<"h">(31717, 6658148658482150483L ^ var1);
      this.A = new AG(this, N9.N(var10004)).<AG>w(od.g(255.0F, 40.0F, 40.0F)).F(false);
      var10004 = new int[b<"h">(23530, 2569776360245288027L ^ var1)];
      var10004[0] = b<"h">(17800, 5279616050728092192L ^ var1);
      var10004[1] = b<"h">(23188, 8448894310867721531L ^ var1);
      var10004[2] = b<"h">(18424, 8150697156485333068L ^ var1);
      var10004[3] = b<"h">(31717, 6658148658482150483L ^ var1);
      var10004[4] = b<"h">(15916, 797291140877728136L ^ var1);
      var10004[5] = b<"h">(14736, 5020191081613770279L ^ var1);
      var10004[b<"h">(2484, 8438506996108529172L ^ var1)] = b<"h">(22236, 3971802169590501732L ^ var1);
      var10004[b<"h">(32276, 8185425123689920939L ^ var1)] = b<"h">(30534, 5434937688330367208L ^ var1);
      var10004[b<"h">(21787, 8047791381108576939L ^ var1)] = b<"h">(23188, 8448894310867721531L ^ var1);
      var10004[b<"h">(30841, 8740711754320805828L ^ var1)] = b<"h">(27818, 8640760518748695296L ^ var1);
      var10004[b<"h">(2251, 5288181914512559970L ^ var1)] = b<"h">(23188, 8448894310867721531L ^ var1);
      var10004[b<"h">(25035, 6090535622936192595L ^ var1)] = b<"h">(31717, 6658148658482150483L ^ var1);
      this.I = new AG(this, N9.N(var10004)).<AG>w(od.g(0.0F, 255.0F, 255.0F)).<AG>F(false).P(this.S::f);
      var10004 = new int[b<"h">(2484, 8438506996108529172L ^ var1)];
      var10004[0] = b<"h">(30398, 3639533495441453319L ^ var1);
      var10004[1] = b<"h">(14736, 5020191081613770279L ^ var1);
      var10004[2] = b<"h">(26252, 5200461409091117358L ^ var1);
      var10004[3] = b<"h">(15786, 322490174135056921L ^ var1);
      var10004[4] = b<"h">(11027, 4628811082732874913L ^ var1);
      var10004[5] = b<"h">(17690, 3859506397237887675L ^ var1);
      this.V = new bN(this, N9.N(var10004)).N(1.0).j(-64.0).B(320.0).F(63.0);
      this.g = new kx();
      this.j = Ut::y;
      this.b = new S9(this::g);
      this.E = new Ql();
      this.r = new ZE();
      this.k = new sq();
      this.X = new ArrayList<>();
      this.s = new ArrayList<>();
      this.D = new ArrayList<>();
      this.L = Double.NaN;
      this.f = new WeakReference<>(null);
   }

   @Override
   public void R() {
      long var1 = a ^ 59974745416979L;
      long var3 = var1 ^ 40109464031519L;
      super.R();
      this.U(new Object[]{var3});
      _P.F().S(this.b);
   }

   @Override
   public void W() {
      long var1 = a ^ 47741425593626L;
      long var3 = var1 ^ 63337505806614L;
      super.W();
      _P.F().t(this.b);
      this.U(new Object[]{var3});
   }

   @EventHandler
   public void H(Yr var1) {
      this.C(new Object[0]);
   }

   @EventHandler
   public void m(Ya var1) {
      this.C(new Object[0]);
   }

   @EventHandler
   public void e(Yw param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ut.a J
      // 03: ldc2_w 77864357902384
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 139098850216438
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 125051299241789
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w -606135882484276449
      // 1b: lload 2
      // 1c: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: astore 8
      // 23: aload 0
      // 24: invokevirtual a/Ut.k ()Z
      // 27: aload 8
      // 29: ifnonnull 5b
      // 2c: ifeq 5e
      // 2f: goto 3c
      // 32: ldc2_w -606205785358027880
      // 35: lload 2
      // 36: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: lload 6
      // 3e: bipush 1
      // 3f: anewarray 342
      // 42: dup_x2
      // 43: dup_x2
      // 44: pop
      // 45: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 48: bipush 0
      // 49: swap
      // 4a: aastore
      // 4b: invokestatic a/Ut.R ([Ljava/lang/Object;)Z
      // 4e: goto 5b
      // 51: ldc2_w -606205785358027880
      // 54: lload 2
      // 55: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: ifne 5f
      // 5e: return
      // 5f: getstatic a/an.L La/mx;
      // 62: invokeinterface a/mx.B ()La/z1; 1
      // 67: invokeinterface a/z1.M ()La/M; 1
      // 6c: astore 9
      // 6e: aload 0
      // 6f: aload 8
      // 71: ifnonnull eb
      // 74: getfield a/Ut.g La/kx;
      // 77: aload 9
      // 79: invokevirtual a/M.X7 ()I
      // 7c: aload 9
      // 7e: invokevirtual a/M.XA ()I
      // 81: aload 0
      // 82: getfield a/Ut.j La/CFP;
      // 85: invokevirtual a/kx.Z (IILa/CFP;)V
      // 88: aload 0
      // 89: getfield a/Ut.V La/bN;
      // 8c: invokevirtual a/bN.f ()Ljava/lang/Object;
      // 8f: checkcast java/lang/Double
      // 92: invokevirtual java/lang/Double.doubleValue ()D
      // 95: aload 0
      // 96: getfield a/Ut.L D
      // 99: dcmpl
      // 9a: ifne dd
      // 9d: goto aa
      // a0: ldc2_w -606205785358027880
      // a3: lload 2
      // a4: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: aload 0
      // ab: aload 8
      // ad: ifnonnull eb
      // b0: goto bd
      // b3: ldc2_w -606205785358027880
      // b6: lload 2
      // b7: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: getfield a/Ut.S La/AQ;
      // c0: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // c3: checkcast java/lang/Boolean
      // c6: invokevirtual java/lang/Boolean.booleanValue ()Z
      // c9: aload 0
      // ca: getfield a/Ut.w Z
      // cd: if_icmpeq fd
      // d0: goto dd
      // d3: ldc2_w -606205785358027880
      // d6: lload 2
      // d7: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: athrow
      // dd: aload 0
      // de: goto eb
      // e1: ldc2_w -606205785358027880
      // e4: lload 2
      // e5: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ea: athrow
      // eb: lload 4
      // ed: bipush 1
      // ee: anewarray 342
      // f1: dup_x2
      // f2: dup_x2
      // f3: pop
      // f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // f7: bipush 0
      // f8: swap
      // f9: aastore
      // fa: invokevirtual a/Ut.s ([Ljava/lang/Object;)V
      // fd: return
      // try (18 -> 23): 24 a/Pl
      // try (22 -> 39): 40 a/Pl
      // try (50 -> 70): 71 a/Pl
      // try (53 -> 78): 79 a/Pl
      // try (75 -> 90): 91 a/Pl
      // try (83 -> 96): 97 a/Pl
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         switch (SQ.N[var1.ordinal()]) {
            case 1:
               return oD.R;
         }
      } catch (Pl var2) {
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
      // 00: getstatic a/Ut.a J
      // 03: ldc2_w 96265236837955
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 106547604574542
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w -5051486288189690516
      // 16: lload 4
      // 18: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 8
      // 1f: aload 0
      // 20: invokevirtual a/Ut.k ()Z
      // 23: aload 8
      // 25: ifnonnull 59
      // 28: ifeq 5c
      // 2b: goto 39
      // 2e: ldc2_w -5051558493435658773
      // 31: lload 4
      // 33: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: lload 6
      // 3b: bipush 1
      // 3c: anewarray 342
      // 3f: dup_x2
      // 40: dup_x2
      // 41: pop
      // 42: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 45: bipush 0
      // 46: swap
      // 47: aastore
      // 48: invokestatic a/Ut.R ([Ljava/lang/Object;)Z
      // 4b: goto 59
      // 4e: ldc2_w -5051558493435658773
      // 51: lload 4
      // 53: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: ifne 5d
      // 5c: return
      // 5d: aload 0
      // 5e: getfield a/Ut.r La/ZE;
      // 61: invokevirtual a/ZE.h ()J
      // 64: lstore 9
      // 66: aload 3
      // 67: invokevirtual a/Dw.U ()La/C0D;
      // 6a: aload 0
      // 6b: getfield a/Ut.X Ljava/util/List;
      // 6e: lload 9
      // 70: aload 0
      // 71: getfield a/Ut.A La/AG;
      // 74: invokevirtual a/AG.C ()La/pD;
      // 77: bipush 1
      // 78: invokestatic a/BW.O (La/C0D;Ljava/util/List;JLa/pD;Z)V
      // 7b: aload 3
      // 7c: invokevirtual a/Dw.U ()La/C0D;
      // 7f: aload 0
      // 80: getfield a/Ut.s Ljava/util/List;
      // 83: lload 9
      // 85: aload 0
      // 86: getfield a/Ut.I La/AG;
      // 89: invokevirtual a/AG.C ()La/pD;
      // 8c: bipush 1
      // 8d: invokestatic a/BW.O (La/C0D;Ljava/util/List;JLa/pD;Z)V
      // 90: aload 0
      // 91: aload 8
      // 93: ifnonnull c2
      // 96: getfield a/Ut.n La/AQ;
      // 99: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 9c: checkcast java/lang/Boolean
      // 9f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // a2: ifeq d8
      // a5: goto b3
      // a8: ldc2_w -5051558493435658773
      // ab: lload 4
      // ad: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: aload 0
      // b4: goto c2
      // b7: ldc2_w -5051558493435658773
      // ba: lload 4
      // bc: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: athrow
      // c2: getfield a/Ut.D Ljava/util/List;
      // c5: aload 0
      // c6: getfield a/Ut.A La/AG;
      // c9: invokevirtual a/AG.C ()La/pD;
      // cc: aload 0
      // cd: getfield a/Ut.A La/AG;
      // d0: invokevirtual a/AG.C ()La/pD;
      // d3: bipush 1
      // d4: bipush 1
      // d5: invokestatic a/BW.Y (Ljava/util/List;La/pD;La/pD;ZZ)V
      // d8: return
      // try (14 -> 19): 20 a/Pl
      // try (18 -> 35): 36 a/Pl
      // try (46 -> 74): 75 a/Pl
      // try (69 -> 80): 81 a/Pl
   }

   private void U(Object[] param1) {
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
      // 0c: getstatic a/Ut.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 8362549980417597572
      // 15: lload 2
      // 16: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/Ut.g La/kx;
      // 1f: invokevirtual a/kx.n ()V
      // 22: astore 4
      // 24: aload 0
      // 25: aload 4
      // 27: ifnonnull 94
      // 2a: getfield a/Ut.D Ljava/util/List;
      // 2d: invokeinterface java/util/List.clear ()V 1
      // 32: aload 0
      // 33: lconst_0
      // 34: lload 2
      // 35: lcmp
      // 36: ifgt 87
      // 39: getfield a/Ut.G La/AQ;
      // 3c: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 3f: checkcast java/lang/Boolean
      // 42: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 45: ifne 86
      // 48: goto 55
      // 4b: ldc2_w 8362480039423848451
      // 4e: lload 2
      // 4f: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: aload 4
      // 58: ifnonnull 94
      // 5b: goto 68
      // 5e: ldc2_w 8362480039423848451
      // 61: lload 2
      // 62: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: getfield a/Ut.f Ljava/lang/ref/WeakReference;
      // 6b: invokevirtual java/lang/ref/WeakReference.get ()Ljava/lang/Object;
      // 6e: getstatic a/an.L La/mx;
      // 71: invokeinterface a/mx.j ()La/CE2; 1
      // 76: if_acmpeq 9b
      // 79: goto 86
      // 7c: ldc2_w 8362480039423848451
      // 7f: lload 2
      // 80: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 0
      // 87: goto 94
      // 8a: ldc2_w 8362480039423848451
      // 8d: lload 2
      // 8e: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: bipush 0
      // 95: anewarray 342
      // 98: invokevirtual a/Ut.C ([Ljava/lang/Object;)V
      // 9b: return
      // try (19 -> 34): 35 a/Pl
      // try (22 -> 42): 43 a/Pl
      // try (39 -> 52): 53 a/Pl
      // try (47 -> 58): 59 a/Pl
   }

   private void C(Object[] var1) {
      this.f = new WeakReference<>(an.L.j());
      this.g.n();
      this.E.g();
      this.D.clear();
      this.X.clear();
      this.s.clear();
      this.k.P();
      this.N = null;
      this.L = Double.NaN;
   }

   private void g(long param1, yV param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Ut.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w 43748326008845
      // 00b: lxor
      // 00c: lstore 4
      // 00e: dup2
      // 00f: ldc2_w 126084901465682
      // 012: lxor
      // 013: lstore 6
      // 015: dup2
      // 016: ldc2_w 138082427353241
      // 019: lxor
      // 01a: lstore 8
      // 01c: pop2
      // 01d: ldc2_w -3444516431144352581
      // 020: lload 1
      // 021: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: astore 10
      // 028: aload 0
      // 029: invokevirtual a/Ut.k ()Z
      // 02c: aload 10
      // 02e: ifnonnull 060
      // 031: ifeq 063
      // 034: goto 041
      // 037: ldc2_w -3444586161681492932
      // 03a: lload 1
      // 03b: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: athrow
      // 041: lload 8
      // 043: bipush 1
      // 044: anewarray 342
      // 047: dup_x2
      // 048: dup_x2
      // 049: pop
      // 04a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04d: bipush 0
      // 04e: swap
      // 04f: aastore
      // 050: invokestatic a/Ut.R ([Ljava/lang/Object;)Z
      // 053: goto 060
      // 056: ldc2_w -3444586161681492932
      // 059: lload 1
      // 05a: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: ifne 064
      // 063: return
      // 064: aload 0
      // 065: getfield a/Ut.g La/kx;
      // 068: aload 3
      // 069: invokevirtual a/kx.w (La/yV;)La/Vl;
      // 06c: astore 11
      // 06e: aload 11
      // 070: aload 10
      // 072: ifnonnull 088
      // 075: ifnonnull 086
      // 078: goto 085
      // 07b: ldc2_w -3444586161681492932
      // 07e: lload 1
      // 07f: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: return
      // 086: aload 11
      // 088: invokevirtual a/Vl.GT ()La/wX;
      // 08b: astore 12
      // 08d: aload 3
      // 08e: invokevirtual a/yV.W ()La/M;
      // 091: astore 13
      // 093: aload 0
      // 094: ldc2_w -1858431798897032770
      // 097: lload 1
      // 098: lcmp
      // 099: ifge 144
      // 09c: aload 10
      // 09e: ifnonnull 144
      // 0a1: getfield a/Ut.n La/AQ;
      // 0a4: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 0a7: checkcast java/lang/Boolean
      // 0aa: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0ad: ifeq 11e
      // 0b0: goto 0bd
      // 0b3: ldc2_w -3444586161681492932
      // 0b6: lload 1
      // 0b7: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: aload 11
      // 0bf: invokevirtual a/Vl.HX ()La/i9;
      // 0c2: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0c5: aload 11
      // 0c7: invokevirtual a/Vl.HR ()La/i9;
      // 0ca: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0cd: sipush 9563
      // 0d0: ldc2_w 1287768801869821934
      // 0d3: lload 1
      // 0d4: lxor
      // 0d5: invokedynamic l (IJ)Ljava/lang/String; bsm=a/Ut.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: dup_x2
      // 0db: pop
      // 0dc: sipush 31086
      // 0df: ldc2_w 8271637188866124760
      // 0e2: lload 1
      // 0e3: lxor
      // 0e4: invokedynamic l (IJ)Ljava/lang/String; bsm=a/Ut.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: swap
      // 0ea: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 0ef: lload 4
      // 0f1: bipush 2
      // 0f2: anewarray 342
      // 0f5: dup_x2
      // 0f6: dup_x2
      // 0f7: pop
      // 0f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fb: bipush 1
      // 0fc: swap
      // 0fd: aastore
      // 0fe: dup_x1
      // 0ff: swap
      // 100: bipush 0
      // 101: swap
      // 102: aastore
      // 103: invokestatic a/Ut.V ([Ljava/lang/Object;)V
      // 106: lload 1
      // 107: lconst_1
      // 108: lcmp
      // 109: ifle 1fd
      // 10c: aload 10
      // 10e: ifnull 199
      // 111: goto 11e
      // 114: ldc2_w -3444586161681492932
      // 117: lload 1
      // 118: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: aload 0
      // 11f: aload 10
      // 121: ifnonnull 1fe
      // 124: goto 131
      // 127: ldc2_w -3444586161681492932
      // 12a: lload 1
      // 12b: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: getfield a/Ut.M La/AQ;
      // 134: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 137: goto 144
      // 13a: ldc2_w -3444586161681492932
      // 13d: lload 1
      // 13e: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: checkcast java/lang/Boolean
      // 147: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 14a: lload 1
      // 14b: lconst_0
      // 14c: lcmp
      // 14d: ifle 1bc
      // 150: ifeq 199
      // 153: aload 13
      // 155: invokevirtual a/M.X7 ()I
      // 158: aload 13
      // 15a: invokevirtual a/M.XA ()I
      // 15d: sipush 17292
      // 160: ldc2_w 425043613453422907
      // 163: lload 1
      // 164: lxor
      // 165: invokedynamic l (IJ)Ljava/lang/String; bsm=a/Ut.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: dup_x2
      // 16b: pop
      // 16c: ldc_w " "
      // 16f: swap
      // 170: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 175: lload 4
      // 177: bipush 2
      // 178: anewarray 342
      // 17b: dup_x2
      // 17c: dup_x2
      // 17d: pop
      // 17e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 181: bipush 1
      // 182: swap
      // 183: aastore
      // 184: dup_x1
      // 185: swap
      // 186: bipush 0
      // 187: swap
      // 188: aastore
      // 189: invokestatic a/Ut.V ([Ljava/lang/Object;)V
      // 18c: goto 199
      // 18f: ldc2_w -3444586161681492932
      // 192: lload 1
      // 193: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: aload 0
      // 19a: getfield a/Ut.E La/Ql;
      // 19d: aload 13
      // 19f: invokevirtual a/M.X7 ()I
      // 1a2: aload 13
      // 1a4: invokevirtual a/M.XA ()I
      // 1a7: invokevirtual a/Ql.F (II)V
      // 1aa: aload 0
      // 1ab: getfield a/Ut.D Ljava/util/List;
      // 1ae: new a/W5
      // 1b1: dup
      // 1b2: aload 12
      // 1b4: invokespecial a/W5.<init> (La/wX;)V
      // 1b7: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1bc: pop
      // 1bd: aload 0
      // 1be: new a/n5
      // 1c1: dup
      // 1c2: sipush 25045
      // 1c5: ldc2_w 5308250087189230439
      // 1c8: lload 1
      // 1c9: lxor
      // 1ca: invokedynamic l (IJ)Ljava/lang/String; bsm=a/Ut.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: new a/mz
      // 1d2: dup
      // 1d3: aload 13
      // 1d5: invokevirtual a/M.X7 ()I
      // 1d8: bipush 4
      // 1d9: ishl
      // 1da: i2d
      // 1db: ldc2_w 8.0
      // 1de: dadd
      // 1df: aload 12
      // 1e1: invokevirtual a/wX.O ()I
      // 1e4: i2d
      // 1e5: aload 13
      // 1e7: invokevirtual a/M.XA ()I
      // 1ea: bipush 4
      // 1eb: ishl
      // 1ec: i2d
      // 1ed: ldc2_w 8.0
      // 1f0: dadd
      // 1f1: invokespecial a/mz.<init> (DDD)V
      // 1f4: invokestatic a/aZ.P ()J
      // 1f7: invokespecial a/n5.<init> (Ljava/lang/String;La/mz;J)V
      // 1fa: putfield a/Ut.N La/n5;
      // 1fd: aload 0
      // 1fe: lload 6
      // 200: bipush 1
      // 201: anewarray 342
      // 204: dup_x2
      // 205: dup_x2
      // 206: pop
      // 207: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20a: bipush 0
      // 20b: swap
      // 20c: aastore
      // 20d: invokevirtual a/Ut.s ([Ljava/lang/Object;)V
      // 210: return
      // try (22 -> 27): 28 a/Pl
      // try (26 -> 43): 44 a/Pl
      // try (55 -> 59): 60 a/Pl
      // try (71 -> 83): 84 a/Pl
      // try (78 -> 130): 131 a/Pl
      // try (88 -> 138): 139 a/Pl
      // try (135 -> 145): 146 a/Pl
      // try (150 -> 187): 188 a/Pl
   }

   private void s(Object[] param1) {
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
      // 0c: getstatic a/Ut.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 34623820269700
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: aload 0
      // 1c: getfield a/Ut.V La/bN;
      // 1f: invokevirtual a/bN.f ()Ljava/lang/Object;
      // 22: checkcast java/lang/Double
      // 25: invokevirtual java/lang/Double.doubleValue ()D
      // 28: dstore 7
      // 2a: aload 0
      // 2b: getfield a/Ut.S La/AQ;
      // 2e: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 31: checkcast java/lang/Boolean
      // 34: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 37: istore 9
      // 39: aload 0
      // 3a: dload 7
      // 3c: putfield a/Ut.L D
      // 3f: ldc2_w -1024687368127830706
      // 42: lload 2
      // 43: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: aload 0
      // 49: iload 9
      // 4b: putfield a/Ut.w Z
      // 4e: aload 0
      // 4f: getfield a/Ut.r La/ZE;
      // 52: invokevirtual a/ZE.h ()J
      // 55: lstore 10
      // 57: aload 0
      // 58: getfield a/Ut.X Ljava/util/List;
      // 5b: invokeinterface java/util/List.clear ()V 1
      // 60: astore 6
      // 62: aload 0
      // 63: getfield a/Ut.s Ljava/util/List;
      // 66: invokeinterface java/util/List.clear ()V 1
      // 6b: aload 6
      // 6d: ifnonnull c9
      // 70: aload 0
      // 71: getfield a/Ut.k La/sq;
      // 74: invokevirtual a/sq.F ()V
      // 77: lload 2
      // 78: lconst_1
      // 79: lcmp
      // 7a: ifle c9
      // 7d: aload 0
      // 7e: getfield a/Ut.E La/Ql;
      // 81: aload 0
      // 82: iload 9
      // 84: lload 4
      // 86: dload 7
      // 88: lload 10
      // 8a: invokedynamic accept (La/Ut;ZJDJ)Ljava/util/function/LongConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (J)V, a/Ut.lambda$layOut$0 (ZJDJJ)V, (J)V ]
      // 8f: invokevirtual a/Ql.M (Ljava/util/function/LongConsumer;)V
      // 92: iload 9
      // 94: ifeq c2
      // 97: goto a4
      // 9a: ldc2_w -1024755934998317623
      // 9d: lload 2
      // 9e: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: aload 0
      // a5: getfield a/Ut.E La/Ql;
      // a8: aload 0
      // a9: dload 7
      // ab: lload 10
      // ad: invokedynamic accept (La/Ut;DJ)Ljava/util/function/LongConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (J)V, a/Ut.lambda$layOut$1 (DJJ)V, (J)V ]
      // b2: invokevirtual a/Ql.j (Ljava/util/function/LongConsumer;)V
      // b5: goto c2
      // b8: ldc2_w -1024755934998317623
      // bb: lload 2
      // bc: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: athrow
      // c2: aload 0
      // c3: getfield a/Ut.k La/sq;
      // c6: invokevirtual a/sq.c ()V
      // c9: return
      // try (47 -> 70): 71 a/Pl
      // try (52 -> 82): 83 a/Pl
   }

   private cY r(Object[] var1) {
      long var2 = (Long)var1[0];
      return new cY(a.M.n(var2), a.M.m(var2), (Double)var1[1], 1.0F, this.k.P(var2, (Long)var1[2]));
   }

   private static boolean R(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      return TV.M(a<"l">(3916, 5990599604619619009L ^ var1));
   }

   private static @Nullable yV y(long param0, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ut.a J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: ldc2_w -7337243353648836955
      // 09: lload 0
      // 0a: invokedynamic ô (JJ)Ljava/lang/String; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: getstatic a/an.L La/mx;
      // 12: invokeinterface a/mx.j ()La/CE2; 1
      // 17: astore 5
      // 19: astore 4
      // 1b: aload 5
      // 1d: aload 4
      // 1f: ifnonnull 34
      // 22: ifnull 6c
      // 25: goto 32
      // 28: ldc2_w -7337452688341148126
      // 2b: lload 0
      // 2c: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: aload 5
      // 34: aload 4
      // 36: ifnonnull 5f
      // 39: iload 2
      // 3a: iload 3
      // 3b: invokeinterface a/il.q (II)Z 3
      // 40: ifeq 6c
      // 43: goto 50
      // 46: ldc2_w -7337452688341148126
      // 49: lload 0
      // 4a: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 5
      // 52: goto 5f
      // 55: ldc2_w -7337452688341148126
      // 58: lload 0
      // 59: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/Ut.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: iload 2
      // 60: iload 3
      // 61: invokeinterface a/il.m (II)La/oH; 3
      // 66: invokestatic a/yV.E (La/oH;)La/yV;
      // 69: goto 6d
      // 6c: aconst_null
      // 6d: areturn
      // try (11 -> 15): 16 a/Pl
      // try (21 -> 27): 28 a/Pl
      // try (23 -> 33): 34 a/Pl
   }

   private static void V(Object[] var0) {
      String var1 = (String)var0[0];
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      ia.N().g().X(sa.w(a<"l">(8163, 8314232189349554941L ^ var2) + var1));
   }

   @Generated
   public @Nullable n5 i() {
      return this.N;
   }

   static {
      a();
      long var11 = a ^ 34562282674765L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[6];
      int var18 = 0;
      String var17 = ":4ùØ\u0099áZ\u0013¥\u0011¸kc\"Ù\u000bý6ò¨\u0017£`K\u0018îâÚ¹:\u001bÖ.\r#\u00ad\u0084Ü =Ê\u0080ÿ3\u0093p\u001b!A((ÊÐè3!³L£o\u008f(\u0000\u0095FÐ\u0094é¹F\u0080\u001a¿\u0091lØ\u0006siÒH\u0080Ç.B\u0014ë}Ê' ºc7ÕÓîs\u000fYj\nWÓj7é\r(ÙÕúúÊUÚí\u0098\u0094%î\u0084?";
      int var19 = ":4ùØ\u0099áZ\u0013¥\u0011¸kc\"Ù\u000bý6ò¨\u0017£`K\u0018îâÚ¹:\u001bÖ.\r#\u00ad\u0084Ü =Ê\u0080ÿ3\u0093p\u001b!A((ÊÐè3!³L£o\u008f(\u0000\u0095FÐ\u0094é¹F\u0080\u001a¿\u0091lØ\u0006siÒH\u0080Ç.B\u0014ë}Ê' ºc7ÕÓîs\u000fYj\nWÓj7é\r(ÙÕúúÊUÚí\u0098\u0094%î\u0084?"
         .length();
      char var16 = 24;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     c = var20;
                     d = new ConcurrentHashMap();
                     p = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[34];
                     int var3 = 0;
                     String var4 = "&ßçÁ\tkÛ\u001eU8!M\\\"¸èU\u0098þïcLÓT\u0007\u0086\u008b\u009bpþí[\u009dèêÃ¼m]\u0089[æ\u0083Ò\u0092Äáã\u0006¡\u0007Ô8*~\u0097ù, H\u009b¥¥\u008ee\u0012\u009eÙ²\"K$y1\u000fæ 2W\u0088\u0099\"Þý³4\u009e\u0089ô×ïlTZc÷Ó}~Æh\u00883þ\u009fÈòùµ\u0017\u0099U²w4\u0090¼TÙK®\u001a\u0000\u000b\u0019ÛZy\u0081¦ë\u0087lv-gëÿ\u0088\u001bàFÔÊ0\u007fFnæ¡\u0006uy\u0092èGeFå\u0006\u0094,Z¹§vÅrøùÌ¦¿na\u008bh\u001a\u001c\u009d\u0018®Ê+£/FÓ£KLúåó8o`\u001c\u001c\rpó¨\u0082ã\u0012<<_J\t1\u009a\u001erçæ[\r\u008a.û.al \u0084¨·kÅÙ\u0098ï\u008bÿ¯\u001eþj\u0000G\u009bô\u0084³\u008f\u0082½TÔ\tÚë\u009e\u008a";
                     int var5 = "&ßçÁ\tkÛ\u001eU8!M\\\"¸èU\u0098þïcLÓT\u0007\u0086\u008b\u009bpþí[\u009dèêÃ¼m]\u0089[æ\u0083Ò\u0092Äáã\u0006¡\u0007Ô8*~\u0097ù, H\u009b¥¥\u008ee\u0012\u009eÙ²\"K$y1\u000fæ 2W\u0088\u0099\"Þý³4\u009e\u0089ô×ïlTZc÷Ó}~Æh\u00883þ\u009fÈòùµ\u0017\u0099U²w4\u0090¼TÙK®\u001a\u0000\u000b\u0019ÛZy\u0081¦ë\u0087lv-gëÿ\u0088\u001bàFÔÊ0\u007fFnæ¡\u0006uy\u0092èGeFå\u0006\u0094,Z¹§vÅrøùÌ¦¿na\u008bh\u001a\u001c\u009d\u0018®Ê+£/FÓ£KLúåó8o`\u001c\u001c\rpó¨\u0082ã\u0012<<_J\t1\u009a\u001erçæ[\r\u008a.û.al \u0084¨·kÅÙ\u0098ï\u008bÿ¯\u001eþj\u0000G\u009bô\u0084³\u008f\u0082½TÔ\tÚë\u009e\u008a"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    l = var6;
                                    o = new ConcurrentHashMap();
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "ÔÎÐàÏ]I\u0087A¯Õu0©dî";
                                 var5 = "ÔÎÐàÏ]I\u0087A¯Õu0©dî".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "Ô\u00852Q\u00024i Í:ÖØ¨Û>\u001aÆ²/\u009edS/\u0007(Þ=Ô\u0010\"n¶\u0013¦9Y\u00ad\r LòÅ¾kD1rKUyð*ý¿gH^\u0084Óqèö\u009fUº";
                  var19 = "Ô\u00852Q\u00024i Í:ÖØ¨Û>\u001aÆ²/\u009edS/\u0007(Þ=Ô\u0010\"n¶\u0013¦9Y\u00ad\r LòÅ¾kD1rKUyð*ý¿gH^\u0084Óqèö\u009fUº".length();
                  var16 = 24;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 645;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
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
         throw new RuntimeException("a/Ut", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/Ut" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13407;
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
      long var5 = l[var3];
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
      Object[] var9 = (Object[])p.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            p.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Ut", var15);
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
         throw new RuntimeException("a/Ut" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      }

      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 18;
         case 1 -> 42;
         case 2 -> 30;
         case 3 -> 28;
         case 4 -> 7;
         case 5 -> 41;
         case 6 -> 52;
         case 7 -> 37;
         case 8 -> 5;
         case 9 -> 63;
         case 10 -> 26;
         case 11 -> 1;
         case 12 -> 13;
         case 13 -> 47;
         case 14 -> 36;
         case 15 -> 29;
         case 16 -> 0;
         case 17 -> 25;
         case 18 -> 59;
         case 19 -> 3;
         case 20 -> 55;
         case 21 -> 31;
         case 22 -> 12;
         case 23 -> 44;
         case 24 -> 4;
         case 25 -> 61;
         case 26 -> 46;
         case 27 -> 11;
         case 28 -> 39;
         case 29 -> 35;
         case 30 -> 58;
         case 31 -> 27;
         case 32 -> 24;
         case 33 -> 8;
         case 34 -> 22;
         case 35 -> 33;
         case 36 -> 45;
         case 37 -> 43;
         case 38 -> 32;
         case 39 -> 34;
         case 40 -> 15;
         case 41 -> 60;
         case 42 -> 14;
         case 43 -> 10;
         case 44 -> 38;
         case 45 -> 57;
         case 46 -> 21;
         case 47 -> 54;
         case 48 -> 49;
         case 49 -> 48;
         case 50 -> 2;
         case 51 -> 56;
         case 52 -> 53;
         case 53 -> 50;
         case 54 -> 40;
         case 55 -> 16;
         case 56 -> 62;
         case 57 -> 9;
         case 58 -> 6;
         case 59 -> 23;
         case 60 -> 51;
         case 61 -> 17;
         case 62 -> 19;
         default -> 20;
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

      u[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      q[0] = "/k\u000f$";
      q[1] = "jYoj";
      q[2] = "\u0007jV?";
      q[3] = "\u000f]Y)\u0012p\u0004RHfoh\u0017UA/";
      q[4] = "0\u00166\u0001p>;\u0019'N\u001100\u0012#\u0014";
      q[5] = "\u001f\u001ba;DiA\u001dlR\u001c\f\u001d\u001fm8\r4\u001fC:0u5\u0019\u00127*M7EE?R";
      q[6] = "I\u0015en.\u001bK\nx\u007f\u0017\u0017p@\"krH\t\u0006ub|v";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4], false, Ut.class.getClassLoader());
            q[var4] = var5;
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = u[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            q[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  q[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(333012574695379L, 0L);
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = u[var4];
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
            q[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(333012574695379L, 0L);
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
                  q[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(333012574695379L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 't' && var8 != 255 && var8 != 'u' && var8 != 228) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)q[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)q[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'u') {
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
         throw new RuntimeException("a/Ut" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
