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
import org.jspecify.annotations.Nullable;

public class uK extends xC implements F5 {
   private final bZ b;
   private final ri M;
   private final ri d;
   private final ri c;
   private final bN U;
   private final bN w;
   private final AQ V;
   private double G;
   private boolean a;
   private boolean u;
   private mz l;
   private float r;
   private float J;
   private boolean I;
   private volatile boolean o;
   private volatile double h;
   private volatile double g;
   private volatile double E;
   private volatile float q;
   private volatile float A;
   private static final long f = odd.fB(MethodHandles.lookup().lookupClass());
   private static final long[] j;
   private static final ConcurrentMap k;
   private static final Map n = new HashMap(13);
   private static final Object[] p = new Object[8];
   private static final String[] s = new String[8];

   public uK() {
      long var1 = f ^ 55391553671521L;
      super(eu.B(a<"z">(2613, 1984401049620612023L ^ var1), false, zO.z));
      this.b = new bZ(
         this,
         N9.N(
            new int[]{
               a<"z">(10739, 8192642174721302611L ^ var1),
               a<"z">(19345, 2190829708718326318L ^ var1),
               a<"z">(8509, 4122685317949794489L ^ var1),
               a<"z">(32694, 6152021350093256245L ^ var1)
            }
         )
      );
      this.M = new ri(
            this.b,
            N9.N(
               new int[]{
                  a<"z">(2613, 1984401049620612023L ^ var1),
                  a<"z">(3333, 4521988075643634854L ^ var1),
                  a<"z">(16743, 3964835701818804444L ^ var1),
                  a<"z">(16743, 3964835701818804444L ^ var1),
                  a<"z">(3333, 4521988075643634854L ^ var1)
               }
            )
         )
         .a();
      bZ var10003 = this.b;
      int[] var10004 = new int[a<"z">(30309, 3379958006955147217L ^ var1)];
      var10004[0] = a<"z">(25891, 664592119108627588L ^ var1);
      var10004[1] = a<"z">(12561, 6919389387307464848L ^ var1);
      var10004[2] = a<"z">(12561, 6919389387307464848L ^ var1);
      var10004[3] = a<"z">(32694, 6152021350093256245L ^ var1);
      var10004[4] = a<"z">(5676, 2340800015453691786L ^ var1);
      var10004[5] = a<"z">(12166, 3892840469350721086L ^ var1);
      this.d = new ri(var10003, N9.N(var10004));
      var10003 = this.b;
      var10004 = new int[a<"z">(26039, 8148236321464806400L ^ var1)];
      var10004[0] = a<"z">(27431, 1057265884932924044L ^ var1);
      var10004[1] = a<"z">(7264, 8712700450090227140L ^ var1);
      var10004[2] = a<"z">(21085, 1225697536336747503L ^ var1);
      var10004[3] = a<"z">(3333, 4521988075643634854L ^ var1);
      var10004[4] = a<"z">(16743, 3964835701818804444L ^ var1);
      var10004[5] = a<"z">(18323, 7518657437293235775L ^ var1);
      var10004[a<"z">(30309, 3379958006955147217L ^ var1)] = a<"z">(5676, 2340800015453691786L ^ var1);
      this.c = new ri(var10003, N9.N(var10004));
      var10004 = new int[a<"z">(30309, 3379958006955147217L ^ var1)];
      var10004[0] = a<"z">(13623, 4927339587791731862L ^ var1);
      var10004[1] = a<"z">(3333, 4521988075643634854L ^ var1);
      var10004[2] = a<"z">(8509, 4122685317949794489L ^ var1);
      var10004[3] = a<"z">(18323, 7518657437293235775L ^ var1);
      var10004[4] = a<"z">(1832, 6873051054650429074L ^ var1);
      var10004[5] = a<"z">(31869, 5750439607415862723L ^ var1);
      this.U = new bN(this, N9.N(var10004)).j(4.0).B(12.0).N(0.5).F(7.5).P(this.c::P);
      this.w = new bN(
            this,
            N9.N(
               new int[]{
                  a<"z">(3265, 7695047006989485436L ^ var1),
                  a<"z">(18323, 7518657437293235775L ^ var1),
                  a<"z">(10384, 4764637266679439666L ^ var1),
                  a<"z">(12996, 7381576664483281772L ^ var1),
                  a<"z">(12166, 3892840469350721086L ^ var1)
               }
            )
         )
         .j(8.0)
         .B(15.0)
         .N(1.0)
         .F(15.0)
         .P(this.c::P);
      var10004 = new int[a<"z">(11701, 7984347836269175824L ^ var1)];
      var10004[0] = a<"z">(28346, 5135081320953276181L ^ var1);
      var10004[1] = a<"z">(21085, 1225697536336747503L ^ var1);
      var10004[2] = a<"z">(12758, 3828056119346247779L ^ var1);
      var10004[3] = a<"z">(7264, 8712700450090227140L ^ var1);
      var10004[4] = a<"z">(5464, 7454112829558988001L ^ var1);
      var10004[5] = a<"z">(27695, 4279774523380950442L ^ var1);
      var10004[a<"z">(30309, 3379958006955147217L ^ var1)] = a<"z">(21085, 1225697536336747503L ^ var1);
      var10004[a<"z">(26039, 8148236321464806400L ^ var1)] = a<"z">(5464, 7454112829558988001L ^ var1);
      var10004[a<"z">(19830, 5590581457676322008L ^ var1)] = a<"z">(9027, 5309065292333591295L ^ var1);
      var10004[a<"z">(18297, 7967356674728316627L ^ var1)] = a<"z">(3333, 4521988075643634854L ^ var1);
      var10004[a<"z">(29008, 6705781895809202401L ^ var1)] = a<"z">(30530, 3709818908946267889L ^ var1);
      var10004[a<"z">(27014, 808006793567625264L ^ var1)] = a<"z">(32694, 6152021350093256245L ^ var1);
      this.V = new AQ(this, N9.N(var10004)).A(false).P(this.c::P);
      this.r = -1.0F;
      this.J = -1.0F;
   }

   @Override
   public void R() {
      long var1 = f ^ 49208196841032L;
      long var3 = var1 ^ 106429747132889L;
      super.R();
      this.e(new Object[]{var3});
   }

   @Override
   public void W() {
      long var1 = f ^ 54019729159745L;
      long var3 = var1 ^ 22946556599978L;
      long var5 = var1 ^ 21634744235381L;
      long var7 = var1 ^ 52322226022214L;
      super.W();
      this.B(new Object[]{var5});
      this.f(new Object[]{var7});
      this.S(new Object[]{var3});
   }

   @EventHandler
   public void a(Y5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/uK.f J
      // 003: ldc2_w 96309366914300
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 125791505798167
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 30352328932205
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 80403950743035
      // 01b: lxor
      // 01c: lstore 8
      // 01e: dup2
      // 01f: ldc2_w 67785667936469
      // 022: lxor
      // 023: lstore 10
      // 025: pop2
      // 026: ldc2_w -1728992109636465079
      // 029: lload 2
      // 02a: invokedynamic j (JJ)Z bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: istore 12
      // 031: aload 0
      // 032: iload 12
      // 034: ifne 08f
      // 037: lload 6
      // 039: bipush 1
      // 03a: anewarray 259
      // 03d: dup_x2
      // 03e: dup_x2
      // 03f: pop
      // 040: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 043: bipush 0
      // 044: swap
      // 045: aastore
      // 046: invokevirtual a/uK.e ([Ljava/lang/Object;)V
      // 049: aload 0
      // 04a: invokevirtual a/uK.k ()Z
      // 04d: ifne 08e
      // 050: goto 05d
      // 053: ldc2_w -1728924826059709535
      // 056: lload 2
      // 057: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: aload 0
      // 05e: lload 8
      // 060: bipush 1
      // 061: anewarray 259
      // 064: dup_x2
      // 065: dup_x2
      // 066: pop
      // 067: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06a: bipush 0
      // 06b: swap
      // 06c: aastore
      // 06d: invokevirtual a/uK.f ([Ljava/lang/Object;)V
      // 070: aload 0
      // 071: lload 4
      // 073: bipush 1
      // 074: anewarray 259
      // 077: dup_x2
      // 078: dup_x2
      // 079: pop
      // 07a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07d: bipush 0
      // 07e: swap
      // 07f: aastore
      // 080: invokevirtual a/uK.S ([Ljava/lang/Object;)V
      // 083: return
      // 084: ldc2_w -1728924826059709535
      // 087: lload 2
      // 088: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 0
      // 08f: iload 12
      // 091: ifne 0dd
      // 094: getfield a/uK.d La/ri;
      // 097: invokevirtual a/ri.P ()Z
      // 09a: ifeq 0cf
      // 09d: goto 0aa
      // 0a0: ldc2_w -1728924826059709535
      // 0a3: lload 2
      // 0a4: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 0
      // 0ab: lload 10
      // 0ad: bipush 1
      // 0ae: anewarray 259
      // 0b1: dup_x2
      // 0b2: dup_x2
      // 0b3: pop
      // 0b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b7: bipush 0
      // 0b8: swap
      // 0b9: aastore
      // 0ba: invokevirtual a/uK.M ([Ljava/lang/Object;)V
      // 0bd: iload 12
      // 0bf: ifeq 0ef
      // 0c2: goto 0cf
      // 0c5: ldc2_w -1728924826059709535
      // 0c8: lload 2
      // 0c9: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 0
      // 0d0: goto 0dd
      // 0d3: ldc2_w -1728924826059709535
      // 0d6: lload 2
      // 0d7: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: lload 8
      // 0df: bipush 1
      // 0e0: anewarray 259
      // 0e3: dup_x2
      // 0e4: dup_x2
      // 0e5: pop
      // 0e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e9: bipush 0
      // 0ea: swap
      // 0eb: aastore
      // 0ec: invokevirtual a/uK.f ([Ljava/lang/Object;)V
      // 0ef: aload 0
      // 0f0: iload 12
      // 0f2: ifne 119
      // 0f5: getfield a/uK.c La/ri;
      // 0f8: invokevirtual a/ri.P ()Z
      // 0fb: ifne 12b
      // 0fe: goto 10b
      // 101: ldc2_w -1728924826059709535
      // 104: lload 2
      // 105: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 0
      // 10c: goto 119
      // 10f: ldc2_w -1728924826059709535
      // 112: lload 2
      // 113: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: lload 4
      // 11b: bipush 1
      // 11c: anewarray 259
      // 11f: dup_x2
      // 120: dup_x2
      // 121: pop
      // 122: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 125: bipush 0
      // 126: swap
      // 127: aastore
      // 128: invokevirtual a/uK.S ([Ljava/lang/Object;)V
      // 12b: return
      // try (26 -> 43): 44 a/Pl
      // try (29 -> 73): 73 a/Pl
      // try (78 -> 83): 84 a/Pl
      // try (80 -> 102): 103 a/Pl
      // try (88 -> 108): 109 a/Pl
      // try (124 -> 130): 131 a/Pl
      // try (127 -> 136): 137 a/Pl
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.A) {
            return oD.Q;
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
      // 000: getstatic a/uK.f J
      // 003: ldc2_w 85519900618008
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 114591821628915
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 117809096746628
      // 016: lxor
      // 017: dup2
      // 018: bipush 48
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 8
      // 01e: dup2
      // 01f: bipush 16
      // 021: lshl
      // 022: bipush 16
      // 024: lushr
      // 025: lstore 9
      // 027: pop2
      // 028: dup2
      // 029: ldc2_w 17843104509487
      // 02c: lxor
      // 02d: lstore 11
      // 02f: pop2
      // 030: ldc2_w -5051361659916010802
      // 033: lload 4
      // 035: invokedynamic j (JJ)Z bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: istore 13
      // 03c: aload 0
      // 03d: iload 13
      // 03f: ifeq 090
      // 042: getfield a/uK.c La/ri;
      // 045: invokevirtual a/ri.P ()Z
      // 048: ifeq 081
      // 04b: goto 059
      // 04e: ldc2_w -5051426521893490107
      // 051: lload 4
      // 053: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: aload 0
      // 05a: iload 13
      // 05c: ifeq 0bd
      // 05f: goto 06d
      // 062: ldc2_w -5051426521893490107
      // 065: lload 4
      // 067: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: invokevirtual a/uK.k ()Z
      // 070: ifne 0a3
      // 073: goto 081
      // 076: ldc2_w -5051426521893490107
      // 079: lload 4
      // 07b: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: aload 0
      // 082: goto 090
      // 085: ldc2_w -5051426521893490107
      // 088: lload 4
      // 08a: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: lload 6
      // 092: bipush 1
      // 093: anewarray 259
      // 096: dup_x2
      // 097: dup_x2
      // 098: pop
      // 099: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09c: bipush 0
      // 09d: swap
      // 09e: aastore
      // 09f: invokevirtual a/uK.S ([Ljava/lang/Object;)V
      // 0a2: return
      // 0a3: aload 0
      // 0a4: iload 13
      // 0a6: ifeq 11d
      // 0a9: getfield a/uK.V La/AQ;
      // 0ac: invokevirtual a/AQ.f ()Ljava/lang/Object;
      // 0af: goto 0bd
      // 0b2: ldc2_w -5051426521893490107
      // 0b5: lload 4
      // 0b7: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: checkcast java/lang/Boolean
      // 0c0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0c3: ifeq 11c
      // 0c6: aload 0
      // 0c7: iload 13
      // 0c9: ifeq 11d
      // 0cc: goto 0da
      // 0cf: ldc2_w -5051426521893490107
      // 0d2: lload 4
      // 0d4: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: lload 11
      // 0dc: bipush 1
      // 0dd: anewarray 259
      // 0e0: dup_x2
      // 0e1: dup_x2
      // 0e2: pop
      // 0e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e6: bipush 0
      // 0e7: swap
      // 0e8: aastore
      // 0e9: invokevirtual a/uK.f ([Ljava/lang/Object;)Z
      // 0ec: ifne 11c
      // 0ef: goto 0fd
      // 0f2: ldc2_w -5051426521893490107
      // 0f5: lload 4
      // 0f7: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: aload 0
      // 0fe: lload 6
      // 100: bipush 1
      // 101: anewarray 259
      // 104: dup_x2
      // 105: dup_x2
      // 106: pop
      // 107: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10a: bipush 0
      // 10b: swap
      // 10c: aastore
      // 10d: invokevirtual a/uK.S ([Ljava/lang/Object;)V
      // 110: return
      // 111: ldc2_w -5051426521893490107
      // 114: lload 4
      // 116: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aload 0
      // 11d: iload 8
      // 11f: i2c
      // 120: lload 9
      // 122: bipush 2
      // 123: anewarray 259
      // 126: dup_x2
      // 127: dup_x2
      // 128: pop
      // 129: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12c: bipush 1
      // 12d: swap
      // 12e: aastore
      // 12f: dup_x1
      // 130: swap
      // 131: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 134: bipush 0
      // 135: swap
      // 136: aastore
      // 137: invokevirtual a/uK.H ([Ljava/lang/Object;)V
      // 13a: return
      // try (33 -> 39): 40 a/Pl
      // try (36 -> 47): 48 a/Pl
      // try (44 -> 54): 55 a/Pl
      // try (52 -> 60): 61 a/Pl
      // try (77 -> 82): 83 a/Pl
      // try (87 -> 93): 94 a/Pl
      // try (90 -> 110): 111 a/Pl
      // try (98 -> 128): 128 a/Pl
   }

   public boolean I() {
      return this.M.P();
   }

   public int s(int param1, int param2, int param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/uK.f J
      // 03: ldc2_w 50551339464068
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 58667991877321
      // 0f: lxor
      // 10: lstore 7
      // 12: pop2
      // 13: ldc2_w 2412123362852610642
      // 16: lload 5
      // 18: invokedynamic j (JJ)Z bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: istore 9
      // 1f: aload 0
      // 20: getfield a/uK.o Z
      // 23: iload 9
      // 25: ifeq be
      // 28: ifne 47
      // 2b: goto 39
      // 2e: ldc2_w 2412199223301810905
      // 31: lload 5
      // 33: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: iload 4
      // 3b: ireturn
      // 3c: ldc2_w 2412199223301810905
      // 3f: lload 5
      // 41: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: iload 4
      // 49: aload 0
      // 4a: getfield a/uK.h D
      // 4d: aload 0
      // 4e: getfield a/uK.g D
      // 51: aload 0
      // 52: getfield a/uK.E D
      // 55: aload 0
      // 56: getfield a/uK.q F
      // 59: aload 0
      // 5a: getfield a/uK.A F
      // 5d: lload 7
      // 5f: dup2_x1
      // 60: pop2
      // 61: iload 1
      // 62: iload 2
      // 63: iload 3
      // 64: bipush 9
      // 66: anewarray 259
      // 69: dup_x1
      // 6a: swap
      // 6b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6e: bipush 8
      // 70: swap
      // 71: aastore
      // 72: dup_x1
      // 73: swap
      // 74: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 77: bipush 7
      // 79: swap
      // 7a: aastore
      // 7b: dup_x1
      // 7c: swap
      // 7d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 80: bipush 6
      // 82: swap
      // 83: aastore
      // 84: dup_x1
      // 85: swap
      // 86: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 89: bipush 5
      // 8a: swap
      // 8b: aastore
      // 8c: dup_x2
      // 8d: dup_x2
      // 8e: pop
      // 8f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 92: bipush 4
      // 93: swap
      // 94: aastore
      // 95: dup_x1
      // 96: swap
      // 97: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 9a: bipush 3
      // 9b: swap
      // 9c: aastore
      // 9d: dup_x2
      // 9e: dup_x2
      // 9f: pop
      // a0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a3: bipush 2
      // a4: swap
      // a5: aastore
      // a6: dup_x2
      // a7: dup_x2
      // a8: pop
      // a9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ac: bipush 1
      // ad: swap
      // ae: aastore
      // af: dup_x2
      // b0: dup_x2
      // b1: pop
      // b2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b5: bipush 0
      // b6: swap
      // b7: aastore
      // b8: invokestatic a/uK.C ([Ljava/lang/Object;)I
      // bb: invokestatic java/lang/Math.max (II)I
      // be: ireturn
      // try (14 -> 19): 20 a/Pl
      // try (18 -> 26): 26 a/Pl
   }

   static int C(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 13
      // 00c: dup
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 9
      // 017: dup
      // 018: bipush 8
      // 01a: aaload
      // 01b: checkcast java/lang/Integer
      // 01e: invokevirtual java/lang/Integer.intValue ()I
      // 021: istore 8
      // 023: dup
      // 024: bipush 1
      // 025: aaload
      // 026: checkcast java/lang/Double
      // 029: invokevirtual java/lang/Double.doubleValue ()D
      // 02c: dstore 4
      // 02e: dup
      // 02f: bipush 6
      // 031: aaload
      // 032: checkcast java/lang/Integer
      // 035: invokevirtual java/lang/Integer.intValue ()I
      // 038: istore 1
      // 039: dup
      // 03a: bipush 5
      // 03b: aaload
      // 03c: checkcast java/lang/Float
      // 03f: invokevirtual java/lang/Float.floatValue ()F
      // 042: fstore 12
      // 044: dup
      // 045: bipush 0
      // 046: aaload
      // 047: checkcast java/lang/Double
      // 04a: invokevirtual java/lang/Double.doubleValue ()D
      // 04d: dstore 2
      // 04e: dup
      // 04f: bipush 2
      // 050: aaload
      // 051: checkcast java/lang/Double
      // 054: invokevirtual java/lang/Double.doubleValue ()D
      // 057: dstore 6
      // 059: dup
      // 05a: bipush 7
      // 05c: aaload
      // 05d: checkcast java/lang/Integer
      // 060: invokevirtual java/lang/Integer.intValue ()I
      // 063: istore 11
      // 065: pop
      // 066: getstatic a/uK.f J
      // 069: lload 9
      // 06b: lxor
      // 06c: lstore 9
      // 06e: ldc2_w 8308228842106744935
      // 071: lload 9
      // 073: invokedynamic j (JJ)Z bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: istore 14
      // 07a: fload 13
      // 07c: fconst_0
      // 07d: fcmpg
      // 07e: iload 14
      // 080: ifeq 0bd
      // 083: ifle 0bc
      // 086: goto 094
      // 089: ldc2_w 8308170572635699436
      // 08c: lload 9
      // 08e: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: fload 12
      // 096: fconst_0
      // 097: fcmpg
      // 098: iload 14
      // 09a: ifeq 0bf
      // 09d: goto 0ab
      // 0a0: ldc2_w 8308170572635699436
      // 0a3: lload 9
      // 0a5: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: ifgt 0be
      // 0ae: goto 0bc
      // 0b1: ldc2_w 8308170572635699436
      // 0b4: lload 9
      // 0b6: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: bipush 0
      // 0bd: ireturn
      // 0be: iload 1
      // 0bf: i2d
      // 0c0: ldc2_w 0.5
      // 0c3: dadd
      // 0c4: dload 2
      // 0c5: dsub
      // 0c6: dstore 15
      // 0c8: iload 11
      // 0ca: i2d
      // 0cb: ldc2_w 0.5
      // 0ce: dadd
      // 0cf: dload 4
      // 0d1: dsub
      // 0d2: dstore 17
      // 0d4: iload 8
      // 0d6: i2d
      // 0d7: ldc2_w 0.5
      // 0da: dadd
      // 0db: dload 6
      // 0dd: dsub
      // 0de: dstore 19
      // 0e0: dload 15
      // 0e2: dload 15
      // 0e4: dmul
      // 0e5: dload 17
      // 0e7: dload 17
      // 0e9: dmul
      // 0ea: dadd
      // 0eb: dload 19
      // 0ed: dload 19
      // 0ef: dmul
      // 0f0: dadd
      // 0f1: dstore 21
      // 0f3: dload 21
      // 0f5: iload 14
      // 0f7: ifeq 133
      // 0fa: fload 13
      // 0fc: fload 13
      // 0fe: fmul
      // 0ff: f2d
      // 100: lload 9
      // 102: ldc2_w 6121072534083982099
      // 105: lcmp
      // 106: ifge 132
      // 109: dcmpl
      // 10a: ifle 128
      // 10d: goto 11b
      // 110: ldc2_w 8308170572635699436
      // 113: lload 9
      // 115: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: bipush 0
      // 11c: ireturn
      // 11d: ldc2_w 8308170572635699436
      // 120: lload 9
      // 122: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: dconst_1
      // 129: dload 21
      // 12b: invokestatic java/lang/Math.sqrt (D)D
      // 12e: fload 13
      // 130: f2d
      // 131: ddiv
      // 132: dsub
      // 133: dstore 23
      // 135: dload 23
      // 137: fload 12
      // 139: f2d
      // 13a: dmul
      // 13b: invokestatic java/lang/Math.round (D)J
      // 13e: l2i
      // 13f: bipush 0
      // 140: sipush 24939
      // 143: ldc2_w 1431843623352622614
      // 146: lload 9
      // 148: lxor
      // 149: invokedynamic z (IJ)I bsm=a/uK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: invokestatic a/wK.A (III)I
      // 151: ireturn
      // try (64 -> 70): 71 a/Pl
      // try (69 -> 80): 81 a/Pl
      // try (75 -> 86): 87 a/Pl
      // try (126 -> 139): 140 a/Pl
      // try (129 -> 146): 146 a/Pl
   }

   private void e(Object[] param1) {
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
      // 0c: getstatic a/uK.f J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 13937174483033
      // 17: lxor
      // 18: lstore 4
      // 1a: dup2
      // 1b: ldc2_w 127510349581160
      // 1e: lxor
      // 1f: lstore 6
      // 21: pop2
      // 22: ldc2_w -4066720361404735016
      // 25: lload 2
      // 26: invokedynamic j (JJ)Z bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: istore 8
      // 2d: aload 0
      // 2e: iload 8
      // 30: ifne 7c
      // 33: getfield a/uK.M La/ri;
      // 36: invokevirtual a/ri.P ()Z
      // 39: ifeq 6e
      // 3c: goto 49
      // 3f: ldc2_w -4066511107547837392
      // 42: lload 2
      // 43: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: lload 6
      // 4c: bipush 1
      // 4d: anewarray 259
      // 50: dup_x2
      // 51: dup_x2
      // 52: pop
      // 53: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 56: bipush 0
      // 57: swap
      // 58: aastore
      // 59: invokevirtual a/uK.z ([Ljava/lang/Object;)V
      // 5c: iload 8
      // 5e: ifeq 8e
      // 61: goto 6e
      // 64: ldc2_w -4066511107547837392
      // 67: lload 2
      // 68: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: goto 7c
      // 72: ldc2_w -4066511107547837392
      // 75: lload 2
      // 76: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: lload 4
      // 7e: bipush 1
      // 7f: anewarray 259
      // 82: dup_x2
      // 83: dup_x2
      // 84: pop
      // 85: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 88: bipush 0
      // 89: swap
      // 8a: aastore
      // 8b: invokevirtual a/uK.B ([Ljava/lang/Object;)V
      // 8e: return
      // try (26 -> 32): 33 a/Pl
      // try (29 -> 51): 52 a/Pl
      // try (37 -> 57): 58 a/Pl
   }

   private void z(Object[] param1) {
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
      // 0c: getstatic a/uK.f J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -2881028982396626129
      // 15: lload 2
      // 16: invokedynamic j (JJ)Z bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifeq 63
      // 23: getfield a/uK.a Z
      // 26: ifeq 41
      // 29: goto 36
      // 2c: ldc2_w -2880957524259613788
      // 2f: lload 2
      // 30: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: return
      // 37: ldc2_w -2880957524259613788
      // 3a: lload 2
      // 3b: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: aload 0
      // 42: invokestatic a/ia.N ()La/ia;
      // 45: invokeinterface a/ia.L ()La/QK; 1
      // 4a: invokeinterface a/QK.t ()D 1
      // 4f: putfield a/uK.G D
      // 52: invokestatic a/ia.N ()La/ia;
      // 55: invokeinterface a/ia.L ()La/QK; 1
      // 5a: ldc2_w 1000.0
      // 5d: invokeinterface a/QK.Y (D)V 3
      // 62: aload 0
      // 63: sipush 31376
      // 66: ldc2_w 1839697532540972705
      // 69: lload 2
      // 6a: lxor
      // 6b: invokedynamic z (IJ)I bsm=a/uK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: putfield a/uK.a Z
      // 73: return
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 27): 27 a/Pl
   }

   private void B(Object[] param1) {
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
      // 0c: getstatic a/uK.f J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -4380322164790345698
      // 15: lload 2
      // 16: invokedynamic j (JJ)Z bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifeq 53
      // 23: getfield a/uK.a Z
      // 26: ifne 41
      // 29: goto 36
      // 2c: ldc2_w -4380393645345978219
      // 2f: lload 2
      // 30: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: return
      // 37: ldc2_w -4380393645345978219
      // 3a: lload 2
      // 3b: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: invokestatic a/ia.N ()La/ia;
      // 44: invokeinterface a/ia.L ()La/QK; 1
      // 49: aload 0
      // 4a: getfield a/uK.G D
      // 4d: invokeinterface a/QK.Y (D)V 3
      // 52: aload 0
      // 53: sipush 17841
      // 56: ldc2_w 7943672200267254440
      // 59: lload 2
      // 5a: lxor
      // 5b: invokedynamic z (IJ)I bsm=a/uK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: putfield a/uK.a Z
      // 63: return
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 27): 27 a/Pl
   }

   private void M(Object[] param1) {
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
      // 00c: getstatic a/uK.f J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 8473183814127
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 105161796765086
      // 01e: lxor
      // 01f: lstore 6
      // 021: pop2
      // 022: ldc2_w -276903908129940896
      // 025: lload 2
      // 026: invokedynamic j (JJ)Z bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: istore 8
      // 02d: iload 8
      // 02f: getstatic a/an.L La/mx;
      // 032: invokeinterface a/mx.B ()La/z1; 1
      // 037: getstatic a/c9.w La/CN2;
      // 03a: invokeinterface a/z1.Q (La/CN2;)La/rE; 2
      // 03f: astore 9
      // 041: ifne 087
      // 044: aload 9
      // 046: ifnonnull 088
      // 049: goto 056
      // 04c: ldc2_w -276690396026865784
      // 04f: lload 2
      // 050: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 0
      // 057: getstatic a/an.L La/mx;
      // 05a: invokeinterface a/mx.B ()La/z1; 1
      // 05f: aload 0
      // 060: lload 4
      // 062: bipush 1
      // 063: anewarray 259
      // 066: dup_x2
      // 067: dup_x2
      // 068: pop
      // 069: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06c: bipush 0
      // 06d: swap
      // 06e: aastore
      // 06f: invokevirtual a/uK.t ([Ljava/lang/Object;)La/rE;
      // 072: invokeinterface a/z1.Q (La/rE;)Z 2
      // 077: putfield a/uK.u Z
      // 07a: goto 087
      // 07d: ldc2_w -276690396026865784
      // 080: lload 2
      // 081: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: return
      // 088: aload 0
      // 089: lload 2
      // 08a: lconst_1
      // 08b: lcmp
      // 08c: iflt 132
      // 08f: iload 8
      // 091: ifne 132
      // 094: lload 6
      // 096: aload 9
      // 098: bipush 2
      // 099: anewarray 259
      // 09c: dup_x1
      // 09d: swap
      // 09e: bipush 1
      // 09f: swap
      // 0a0: aastore
      // 0a1: dup_x2
      // 0a2: dup_x2
      // 0a3: pop
      // 0a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a7: bipush 0
      // 0a8: swap
      // 0a9: aastore
      // 0aa: invokevirtual a/uK.D ([Ljava/lang/Object;)Z
      // 0ad: ifeq 124
      // 0b0: goto 0bd
      // 0b3: ldc2_w -276690396026865784
      // 0b6: lload 2
      // 0b7: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: aload 9
      // 0bf: invokevirtual a/rE.C ()I
      // 0c2: iload 8
      // 0c4: ifne 163
      // 0c7: goto 0d4
      // 0ca: ldc2_w -276690396026865784
      // 0cd: lload 2
      // 0ce: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: sipush 1882
      // 0d7: ldc2_w 2368287816048031593
      // 0da: lload 2
      // 0db: lxor
      // 0dc: invokedynamic z (IJ)I bsm=a/uK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: if_icmpgt 124
      // 0e4: goto 0f1
      // 0e7: ldc2_w -276690396026865784
      // 0ea: lload 2
      // 0eb: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: getstatic a/an.L La/mx;
      // 0f4: invokeinterface a/mx.B ()La/z1; 1
      // 0f9: aload 0
      // 0fa: lload 4
      // 0fc: bipush 1
      // 0fd: anewarray 259
      // 100: dup_x2
      // 101: dup_x2
      // 102: pop
      // 103: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 106: bipush 0
      // 107: swap
      // 108: aastore
      // 109: invokevirtual a/uK.t ([Ljava/lang/Object;)La/rE;
      // 10c: invokeinterface a/z1.Q (La/rE;)Z 2
      // 111: pop
      // 112: iload 8
      // 114: ifeq 177
      // 117: goto 124
      // 11a: ldc2_w -276690396026865784
      // 11d: lload 2
      // 11e: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: aload 0
      // 125: goto 132
      // 128: ldc2_w -276690396026865784
      // 12b: lload 2
      // 12c: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: iload 8
      // 134: lconst_1
      // 135: lload 2
      // 136: lcmp
      // 137: ifgt 174
      // 13a: ifne 167
      // 13d: lload 6
      // 13f: aload 9
      // 141: bipush 2
      // 142: anewarray 259
      // 145: dup_x1
      // 146: swap
      // 147: bipush 1
      // 148: swap
      // 149: aastore
      // 14a: dup_x2
      // 14b: dup_x2
      // 14c: pop
      // 14d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 150: bipush 0
      // 151: swap
      // 152: aastore
      // 153: invokevirtual a/uK.D ([Ljava/lang/Object;)Z
      // 156: goto 163
      // 159: ldc2_w -276690396026865784
      // 15c: lload 2
      // 15d: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: ifne 177
      // 166: aload 0
      // 167: sipush 17841
      // 16a: ldc2_w 7943751034002437557
      // 16d: lload 2
      // 16e: lxor
      // 16f: invokedynamic z (IJ)I bsm=a/uK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: putfield a/uK.u Z
      // 177: return
      // try (32 -> 35): 36 a/Pl
      // try (33 -> 57): 58 a/Pl
      // try (63 -> 88): 89 a/Pl
      // try (70 -> 97): 98 a/Pl
      // try (93 -> 108): 109 a/Pl
      // try (102 -> 131): 132 a/Pl
      // try (113 -> 137): 138 a/Pl
      // try (142 -> 165): 166 a/Pl
   }

   private void f(Object[] param1) {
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
      // 0c: getstatic a/uK.f J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 47429186414768
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 5838569514050671149
      // 1e: lload 2
      // 1f: invokedynamic j (JJ)Z bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: istore 6
      // 26: getstatic a/an.L La/mx;
      // 29: iload 6
      // 2b: ifeq 62
      // 2e: invokeinterface a/mx.B ()La/z1; 1
      // 33: ifnonnull 5f
      // 36: goto 43
      // 39: ldc2_w 5838506846633777830
      // 3c: lload 2
      // 3d: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 0
      // 44: sipush 17841
      // 47: ldc2_w 7943694417940961435
      // 4a: lload 2
      // 4b: lxor
      // 4c: invokedynamic z (IJ)I bsm=a/uK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: putfield a/uK.u Z
      // 54: return
      // 55: ldc2_w 5838506846633777830
      // 58: lload 2
      // 59: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: getstatic a/an.L La/mx;
      // 62: invokeinterface a/mx.B ()La/z1; 1
      // 67: getstatic a/c9.w La/CN2;
      // 6a: invokeinterface a/z1.Q (La/CN2;)La/rE; 2
      // 6f: astore 7
      // 71: lload 2
      // 72: lconst_1
      // 73: lcmp
      // 74: iflt 7c
      // 77: iload 6
      // 79: ifeq da
      // 7c: aload 0
      // 7d: lload 2
      // 7e: lconst_1
      // 7f: lcmp
      // 80: ifle ca
      // 83: lload 4
      // 85: aload 7
      // 87: bipush 2
      // 88: anewarray 259
      // 8b: dup_x1
      // 8c: swap
      // 8d: bipush 1
      // 8e: swap
      // 8f: aastore
      // 90: dup_x2
      // 91: dup_x2
      // 92: pop
      // 93: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 96: bipush 0
      // 97: swap
      // 98: aastore
      // 99: invokevirtual a/uK.D ([Ljava/lang/Object;)Z
      // 9c: ifeq c9
      // 9f: goto ac
      // a2: ldc2_w 5838506846633777830
      // a5: lload 2
      // a6: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: athrow
      // ac: getstatic a/an.L La/mx;
      // af: invokeinterface a/mx.B ()La/z1; 1
      // b4: getstatic a/c9.w La/CN2;
      // b7: invokeinterface a/z1.V (La/CN2;)V 2
      // bc: goto c9
      // bf: ldc2_w 5838506846633777830
      // c2: lload 2
      // c3: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: athrow
      // c9: aload 0
      // ca: sipush 17841
      // cd: ldc2_w 7943694417940961435
      // d0: lload 2
      // d1: lxor
      // d2: invokedynamic z (IJ)I bsm=a/uK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: putfield a/uK.u Z
      // da: return
      // try (22 -> 27): 28 a/Pl
      // try (25 -> 40): 40 a/Pl
      // try (53 -> 78): 79 a/Pl
      // try (55 -> 87): 88 a/Pl
   }

   private rE t(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = f ^ var2;
      return new rE(c9.w, a<"z">(7397, 3629492664488540610L ^ var2), 0, false, false, false);
   }

   private boolean D(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/rE
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/uK.f J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: ldc2_w 3263575943089303137
      // 01d: lload 2
      // 01e: invokedynamic j (JJ)Z bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: istore 5
      // 025: aload 0
      // 026: getfield a/uK.u Z
      // 029: ifeq 106
      // 02c: aload 4
      // 02e: lload 2
      // 02f: lconst_0
      // 030: lcmp
      // 031: iflt 070
      // 034: iload 5
      // 036: ifeq 070
      // 039: goto 046
      // 03c: ldc2_w 3263634209339188970
      // 03f: lload 2
      // 040: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: ifnull 106
      // 049: goto 056
      // 04c: ldc2_w 3263634209339188970
      // 04f: lload 2
      // 050: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 4
      // 058: lconst_1
      // 059: lload 2
      // 05a: lcmp
      // 05b: ifge 095
      // 05e: iload 5
      // 060: ifeq 095
      // 063: goto 070
      // 066: ldc2_w 3263634209339188970
      // 069: lload 2
      // 06a: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: invokevirtual a/rE.f ()La/CN2;
      // 073: getstatic a/c9.w La/CN2;
      // 076: if_acmpne 106
      // 079: aload 4
      // 07b: lload 2
      // 07c: ldc2_w -6939491994935656184
      // 07f: lcmp
      // 080: ifle 0b5
      // 083: iload 5
      // 085: ifeq 0b5
      // 088: goto 095
      // 08b: ldc2_w 3263634209339188970
      // 08e: lload 2
      // 08f: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: invokevirtual a/rE.G ()I
      // 098: ifne 106
      // 09b: aload 4
      // 09d: lconst_0
      // 09e: lload 2
      // 09f: lcmp
      // 0a0: ifge 0d5
      // 0a3: iload 5
      // 0a5: ifeq 0d5
      // 0a8: goto 0b5
      // 0ab: ldc2_w 3263634209339188970
      // 0ae: lload 2
      // 0af: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: invokevirtual a/rE.i ()Z
      // 0b8: ifne 106
      // 0bb: aload 4
      // 0bd: lconst_1
      // 0be: lload 2
      // 0bf: lcmp
      // 0c0: ifge 0ea
      // 0c3: iload 5
      // 0c5: ifeq 0ea
      // 0c8: goto 0d5
      // 0cb: ldc2_w 3263634209339188970
      // 0ce: lload 2
      // 0cf: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: invokevirtual a/rE.Y ()Z
      // 0d8: ifne 106
      // 0db: aload 4
      // 0dd: goto 0ea
      // 0e0: ldc2_w 3263634209339188970
      // 0e3: lload 2
      // 0e4: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: invokevirtual a/rE.X ()Z
      // 0ed: iload 5
      // 0ef: ifeq 103
      // 0f2: ifne 106
      // 0f5: goto 102
      // 0f8: ldc2_w 3263634209339188970
      // 0fb: lload 2
      // 0fc: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: bipush 1
      // 103: goto 107
      // 106: bipush 0
      // 107: ireturn
      // try (21 -> 31): 32 a/Pl
      // try (24 -> 37): 38 a/Pl
      // try (36 -> 49): 50 a/Pl
      // try (54 -> 64): 65 a/Pl
      // try (69 -> 78): 79 a/Pl
      // try (83 -> 92): 93 a/Pl
      // try (97 -> 100): 101 a/Pl
      // try (105 -> 109): 110 a/Pl
   }

   private boolean f(Object[] param1) {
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
      // 0c: getstatic a/uK.f J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -4380301972714658434
      // 15: lload 2
      // 16: invokedynamic j (JJ)Z bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: getstatic a/an.L La/mx;
      // 1e: invokeinterface a/mx.B ()La/z1; 1
      // 23: invokeinterface a/z1.f ()La/mz; 1
      // 28: invokestatic a/wX.h (La/CR;)La/wX;
      // 2b: astore 5
      // 2d: istore 4
      // 2f: getstatic a/an.L La/mx;
      // 32: iload 4
      // 34: ifne 63
      // 37: invokeinterface a/mx.j ()La/CE2; 1
      // 3c: aload 5
      // 3e: invokeinterface a/CE2.d (La/wX;)Z 2
      // 43: ifne 9f
      // 46: goto 53
      // 49: ldc2_w -4380093403428861802
      // 4c: lload 2
      // 4d: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: getstatic a/an.L La/mx;
      // 56: goto 63
      // 59: ldc2_w -4380093403428861802
      // 5c: lload 2
      // 5d: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: invokeinterface a/mx.j ()La/CE2; 1
      // 68: getstatic a/m0.t La/m0;
      // 6b: aload 5
      // 6d: invokeinterface a/CE2.D (La/m0;La/wX;)I 3
      // 72: iload 4
      // 74: lload 2
      // 75: lconst_0
      // 76: lcmp
      // 77: iflt 7e
      // 7a: ifne 9c
      // 7d: bipush 4
      // 7e: if_icmpge 9f
      // 81: goto 8e
      // 84: ldc2_w -4380093403428861802
      // 87: lload 2
      // 88: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: bipush 1
      // 8f: goto 9c
      // 92: ldc2_w -4380093403428861802
      // 95: lload 2
      // 96: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: goto a0
      // 9f: bipush 0
      // a0: ireturn
      // try (21 -> 28): 29 a/Pl
      // try (24 -> 34): 35 a/Pl
      // try (39 -> 51): 52 a/Pl
      // try (49 -> 57): 58 a/Pl
   }

   private void H(Object[] param1) {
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
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: pop
      // 017: iload 4
      // 019: i2l
      // 01a: bipush 48
      // 01c: lshl
      // 01d: lload 2
      // 01e: bipush 16
      // 020: lshl
      // 021: bipush 16
      // 023: lushr
      // 024: lor
      // 025: getstatic a/uK.f J
      // 028: lxor
      // 029: lstore 5
      // 02b: lload 5
      // 02d: dup2
      // 02e: ldc2_w 78164611378816
      // 031: lxor
      // 032: lstore 7
      // 034: dup2
      // 035: ldc2_w 40518766176392
      // 038: lxor
      // 039: lstore 9
      // 03b: pop2
      // 03c: invokestatic a/ia.N ()La/ia;
      // 03f: invokeinterface a/ia.R ()La/nf; 1
      // 044: invokeinterface a/nf.E ()La/mz; 1
      // 049: astore 12
      // 04b: ldc2_w -3774583438283323210
      // 04e: lload 5
      // 050: invokedynamic j (JJ)Z bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: aload 0
      // 056: getfield a/uK.U La/bN;
      // 059: invokevirtual a/bN.O ()F
      // 05c: fstore 13
      // 05e: istore 11
      // 060: aload 0
      // 061: getfield a/uK.w La/bN;
      // 064: invokevirtual a/bN.O ()F
      // 067: fstore 14
      // 069: aload 0
      // 06a: aload 12
      // 06c: getfield a/mz.l D
      // 06f: putfield a/uK.h D
      // 072: aload 0
      // 073: iload 11
      // 075: ifeq 16f
      // 078: aload 12
      // 07a: getfield a/mz.W D
      // 07d: putfield a/uK.g D
      // 080: aload 0
      // 081: lconst_1
      // 082: lload 2
      // 083: lcmp
      // 084: ifgt 169
      // 087: aload 12
      // 089: getfield a/mz.T D
      // 08c: putfield a/uK.E D
      // 08f: aload 0
      // 090: fload 13
      // 092: putfield a/uK.q F
      // 095: aload 0
      // 096: fload 14
      // 098: putfield a/uK.A F
      // 09b: aload 0
      // 09c: sipush 31376
      // 09f: ldc2_w 1839597386497555768
      // 0a2: lload 5
      // 0a4: lxor
      // 0a5: invokedynamic z (IJ)I bsm=a/uK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: putfield a/uK.o Z
      // 0ad: aload 0
      // 0ae: lload 9
      // 0b0: aload 12
      // 0b2: fload 13
      // 0b4: fload 14
      // 0b6: bipush 4
      // 0b7: anewarray 259
      // 0ba: dup_x1
      // 0bb: swap
      // 0bc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0bf: bipush 3
      // 0c0: swap
      // 0c1: aastore
      // 0c2: dup_x1
      // 0c3: swap
      // 0c4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c7: bipush 2
      // 0c8: swap
      // 0c9: aastore
      // 0ca: dup_x1
      // 0cb: swap
      // 0cc: bipush 1
      // 0cd: swap
      // 0ce: aastore
      // 0cf: dup_x2
      // 0d0: dup_x2
      // 0d1: pop
      // 0d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d5: bipush 0
      // 0d6: swap
      // 0d7: aastore
      // 0d8: invokevirtual a/uK.r ([Ljava/lang/Object;)Z
      // 0db: ifne 0f8
      // 0de: goto 0ec
      // 0e1: ldc2_w -3774663694627356611
      // 0e4: lload 5
      // 0e6: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: return
      // 0ed: ldc2_w -3774663694627356611
      // 0f0: lload 5
      // 0f2: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: aload 0
      // 0f9: aload 0
      // 0fa: getfield a/uK.l La/mz;
      // 0fd: aload 0
      // 0fe: getfield a/uK.r F
      // 101: aload 0
      // 102: getfield a/uK.J F
      // 105: lload 7
      // 107: dup2_x1
      // 108: pop2
      // 109: bipush 4
      // 10a: anewarray 259
      // 10d: dup_x1
      // 10e: swap
      // 10f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 112: bipush 3
      // 113: swap
      // 114: aastore
      // 115: dup_x2
      // 116: dup_x2
      // 117: pop
      // 118: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11b: bipush 2
      // 11c: swap
      // 11d: aastore
      // 11e: dup_x1
      // 11f: swap
      // 120: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 123: bipush 1
      // 124: swap
      // 125: aastore
      // 126: dup_x1
      // 127: swap
      // 128: bipush 0
      // 129: swap
      // 12a: aastore
      // 12b: invokevirtual a/uK.L ([Ljava/lang/Object;)V
      // 12e: aload 0
      // 12f: aload 12
      // 131: fload 13
      // 133: lload 7
      // 135: fload 14
      // 137: bipush 4
      // 138: anewarray 259
      // 13b: dup_x1
      // 13c: swap
      // 13d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 140: bipush 3
      // 141: swap
      // 142: aastore
      // 143: dup_x2
      // 144: dup_x2
      // 145: pop
      // 146: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 149: bipush 2
      // 14a: swap
      // 14b: aastore
      // 14c: dup_x1
      // 14d: swap
      // 14e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 151: bipush 1
      // 152: swap
      // 153: aastore
      // 154: dup_x1
      // 155: swap
      // 156: bipush 0
      // 157: swap
      // 158: aastore
      // 159: invokevirtual a/uK.L ([Ljava/lang/Object;)V
      // 15c: aload 0
      // 15d: aload 12
      // 15f: putfield a/uK.l La/mz;
      // 162: aload 0
      // 163: fload 13
      // 165: putfield a/uK.r F
      // 168: aload 0
      // 169: fload 14
      // 16b: putfield a/uK.J F
      // 16e: aload 0
      // 16f: sipush 31376
      // 172: ldc2_w 1839597386497555768
      // 175: lload 5
      // 177: lxor
      // 178: invokedynamic z (IJ)I bsm=a/uK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: putfield a/uK.I Z
      // 180: return
      // try (53 -> 117): 118 a/Pl
      // try (60 -> 123): 123 a/Pl
   }

   private boolean r(Object[] param1) {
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast a/mz
      // 012: astore 2
      // 013: pop
      // 014: getstatic a/uK.f J
      // 017: lload 4
      // 019: lxor
      // 01a: lstore 4
      // 01c: ldc2_w 8640642603544179906
      // 01f: lload 4
      // 021: invokedynamic j (JJ)Z bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: istore 7
      // 028: aload 0
      // 029: getfield a/uK.I Z
      // 02c: iload 7
      // 02e: ifeq 10a
      // 031: ifeq 109
      // 034: goto 042
      // 037: ldc2_w 8640707462434651209
      // 03a: lload 4
      // 03c: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: aload 0
      // 043: lload 4
      // 045: lconst_0
      // 046: lcmp
      // 047: iflt 080
      // 04a: iload 7
      // 04c: ifeq 080
      // 04f: goto 05d
      // 052: ldc2_w 8640707462434651209
      // 055: lload 4
      // 057: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: getfield a/uK.l La/mz;
      // 060: ifnull 109
      // 063: goto 071
      // 066: ldc2_w 8640707462434651209
      // 069: lload 4
      // 06b: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aload 0
      // 072: goto 080
      // 075: ldc2_w 8640707462434651209
      // 078: lload 4
      // 07a: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: getfield a/uK.r F
      // 083: aload 1
      // 084: bipush 2
      // 085: aaload
      // 086: checkcast java/lang/Float
      // 089: invokevirtual java/lang/Float.floatValue ()F
      // 08c: invokestatic java/lang/Float.compare (FF)I
      // 08f: iload 7
      // 091: ifeq 10a
      // 094: ifne 109
      // 097: goto 0a5
      // 09a: ldc2_w 8640707462434651209
      // 09d: lload 4
      // 09f: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: aload 0
      // 0a6: getfield a/uK.J F
      // 0a9: aload 1
      // 0aa: bipush 3
      // 0ab: aaload
      // 0ac: checkcast java/lang/Float
      // 0af: invokevirtual java/lang/Float.floatValue ()F
      // 0b2: invokestatic java/lang/Float.compare (FF)I
      // 0b5: iload 7
      // 0b7: ifeq 10a
      // 0ba: goto 0c8
      // 0bd: ldc2_w 8640707462434651209
      // 0c0: lload 4
      // 0c2: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: ifne 109
      // 0cb: goto 0d9
      // 0ce: ldc2_w 8640707462434651209
      // 0d1: lload 4
      // 0d3: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 2
      // 0da: aload 0
      // 0db: getfield a/uK.l La/mz;
      // 0de: invokevirtual a/mz.Q (La/mz;)D
      // 0e1: ldc2_w 0.0225
      // 0e4: dcmpl
      // 0e5: iload 7
      // 0e7: ifeq 10a
      // 0ea: goto 0f8
      // 0ed: ldc2_w 8640707462434651209
      // 0f0: lload 4
      // 0f2: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: iflt 10d
      // 0fb: goto 109
      // 0fe: ldc2_w 8640707462434651209
      // 101: lload 4
      // 103: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: bipush 1
      // 10a: goto 10e
      // 10d: bipush 0
      // 10e: ireturn
      // try (21 -> 26): 27 a/Pl
      // try (25 -> 38): 39 a/Pl
      // try (31 -> 45): 46 a/Pl
      // try (43 -> 51): 52 a/Pl
      // try (56 -> 66): 67 a/Pl
      // try (65 -> 81): 82 a/Pl
      // try (71 -> 87): 88 a/Pl
      // try (86 -> 100): 101 a/Pl
      // try (92 -> 106): 107 a/Pl
   }

   private void S(Object[] param1) {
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
      // 0c: getstatic a/uK.f J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 74813773925879
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w -6274922474412790847
      // 1e: lload 2
      // 1f: invokedynamic j (JJ)Z bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: istore 6
      // 26: iload 6
      // 28: aload 0
      // 29: sipush 17841
      // 2c: ldc2_w 7943664424000627063
      // 2f: lload 2
      // 30: lxor
      // 31: invokedynamic z (IJ)I bsm=a/uK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: putfield a/uK.o Z
      // 39: ifeq bb
      // 3c: aload 0
      // 3d: lload 2
      // 3e: ldc2_w -518913303748535171
      // 41: lcmp
      // 42: iflt b6
      // 45: getfield a/uK.I Z
      // 48: ifne 63
      // 4b: goto 58
      // 4e: ldc2_w -6275009326652185782
      // 51: lload 2
      // 52: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: return
      // 59: ldc2_w -6275009326652185782
      // 5c: lload 2
      // 5d: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: aload 0
      // 64: aload 0
      // 65: getfield a/uK.l La/mz;
      // 68: aload 0
      // 69: getfield a/uK.r F
      // 6c: aload 0
      // 6d: getfield a/uK.J F
      // 70: lload 4
      // 72: dup2_x1
      // 73: pop2
      // 74: bipush 4
      // 75: anewarray 259
      // 78: dup_x1
      // 79: swap
      // 7a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 7d: bipush 3
      // 7e: swap
      // 7f: aastore
      // 80: dup_x2
      // 81: dup_x2
      // 82: pop
      // 83: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 86: bipush 2
      // 87: swap
      // 88: aastore
      // 89: dup_x1
      // 8a: swap
      // 8b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 8e: bipush 1
      // 8f: swap
      // 90: aastore
      // 91: dup_x1
      // 92: swap
      // 93: bipush 0
      // 94: swap
      // 95: aastore
      // 96: invokevirtual a/uK.L ([Ljava/lang/Object;)V
      // 99: aload 0
      // 9a: sipush 17841
      // 9d: ldc2_w 7943664424000627063
      // a0: lload 2
      // a1: lxor
      // a2: invokedynamic z (IJ)I bsm=a/uK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: putfield a/uK.I Z
      // aa: aload 0
      // ab: aconst_null
      // ac: putfield a/uK.l La/mz;
      // af: aload 0
      // b0: ldc -1.0
      // b2: putfield a/uK.r F
      // b5: aload 0
      // b6: ldc -1.0
      // b8: putfield a/uK.J F
      // bb: return
      // try (22 -> 38): 39 a/Pl
      // try (31 -> 44): 44 a/Pl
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
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/mz
      // 011: astore 4
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast java/lang/Float
      // 019: invokevirtual java/lang/Float.floatValue ()F
      // 01c: fstore 5
      // 01e: pop
      // 01f: getstatic a/uK.f J
      // 022: lload 2
      // 023: lxor
      // 024: lstore 2
      // 025: aload 4
      // 027: ifnull 056
      // 02a: fload 5
      // 02c: fconst_0
      // 02d: fcmpg
      // 02e: ifle 056
      // 031: goto 03e
      // 034: ldc2_w 8206005356668975681
      // 037: lload 2
      // 038: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: getstatic a/an.L La/mx;
      // 041: invokeinterface a/mx.j ()La/CE2; 1
      // 046: ifnonnull 061
      // 049: goto 056
      // 04c: ldc2_w 8206005356668975681
      // 04f: lload 2
      // 050: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: return
      // 057: ldc2_w 8206005356668975681
      // 05a: lload 2
      // 05b: invokedynamic j (Ljava/lang/Object;JJ)La/Pl; bsm=a/uK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: fload 5
      // 063: f2d
      // 064: invokestatic java/lang/Math.ceil (D)D
      // 067: d2i
      // 068: istore 7
      // 06a: bipush 1
      // 06b: iload 7
      // 06d: i2f
      // 06e: aload 1
      // 06f: bipush 3
      // 070: aaload
      // 071: checkcast java/lang/Float
      // 074: invokevirtual java/lang/Float.floatValue ()F
      // 077: fconst_1
      // 078: invokestatic java/lang/Math.max (FF)F
      // 07b: fdiv
      // 07c: f2d
      // 07d: invokestatic java/lang/Math.ceil (D)D
      // 080: d2i
      // 081: invokestatic java/lang/Math.max (II)I
      // 084: istore 8
      // 086: aload 4
      // 088: getfield a/mz.l D
      // 08b: invokestatic java/lang/Math.floor (D)D
      // 08e: d2i
      // 08f: iload 7
      // 091: isub
      // 092: iload 8
      // 094: isub
      // 095: invokestatic a/wc.b (I)I
      // 098: istore 9
      // 09a: aload 4
      // 09c: getfield a/mz.W D
      // 09f: invokestatic java/lang/Math.floor (D)D
      // 0a2: d2i
      // 0a3: iload 7
      // 0a5: isub
      // 0a6: iload 8
      // 0a8: isub
      // 0a9: invokestatic a/wc.b (I)I
      // 0ac: istore 10
      // 0ae: aload 4
      // 0b0: getfield a/mz.T D
      // 0b3: invokestatic java/lang/Math.floor (D)D
      // 0b6: d2i
      // 0b7: iload 7
      // 0b9: isub
      // 0ba: iload 8
      // 0bc: isub
      // 0bd: invokestatic a/wc.b (I)I
      // 0c0: istore 11
      // 0c2: aload 4
      // 0c4: getfield a/mz.l D
      // 0c7: invokestatic java/lang/Math.floor (D)D
      // 0ca: d2i
      // 0cb: iload 7
      // 0cd: iadd
      // 0ce: iload 8
      // 0d0: iadd
      // 0d1: invokestatic a/wc.b (I)I
      // 0d4: istore 12
      // 0d6: aload 4
      // 0d8: getfield a/mz.W D
      // 0db: invokestatic java/lang/Math.floor (D)D
      // 0de: d2i
      // 0df: iload 7
      // 0e1: iadd
      // 0e2: iload 8
      // 0e4: iadd
      // 0e5: invokestatic a/wc.b (I)I
      // 0e8: istore 13
      // 0ea: aload 4
      // 0ec: getfield a/mz.T D
      // 0ef: invokestatic java/lang/Math.floor (D)D
      // 0f2: d2i
      // 0f3: iload 7
      // 0f5: iadd
      // 0f6: iload 8
      // 0f8: iadd
      // 0f9: invokestatic a/wc.b (I)I
      // 0fc: istore 14
      // 0fe: getstatic a/an.L La/mx;
      // 101: invokeinterface a/mx.j ()La/CE2; 1
      // 106: iload 9
      // 108: iload 10
      // 10a: iload 11
      // 10c: iload 12
      // 10e: iload 13
      // 110: iload 14
      // 112: invokeinterface a/CE2.b (IIIIII)V 7
      // 117: return
      // try (23 -> 29): 30 a/Pl
      // try (25 -> 37): 38 a/Pl
      // try (34 -> 43): 43 a/Pl
   }

   static {
      a();
      long var0 = f ^ 97859716022778L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[39];
      int var5 = 0;
      String var6 = "\u0000\u0093\u000fè)Ìjõ\u00991\u009e B\u001d<\bL\u0086\u0094\u0088\u0004àew\u0012\u001bÚ8\u001fZ\u007fj»n\u008b\u0017á±ë\u000f¨\u009aI\u0019\u000bäúðdã¸\u0099¯ùè\f\u0085±Åö¹\\IýjÑ.\u000b~4\u0098oD_\u001e¦h-\tE(ú$MUþ~>gz\u0096ÃI+û6Ú2\u0003/d¹§ø\u0001¤ÀÒÜ\u0099YÛãÊù%_ñ\u00030WÆ\n%ÏÑçXi\u0083\u0080ã^Ö\f\u0002oú¤\u0018f\u0083\u0000°@.¨|ù¼®¯G\u008d9\u008e¸\u0099\nN\u0096Cïì7e<\u0094\u0011Æ\u000fëâ\u0015H\u0018\u0002hÿ8Z\"Ï\u0019s\u008c<lë\u008cºÓu\u009dÅb·i\u0000\u009a5Ê×\u0007æ©)L`h\u0081!Z~ØÆd\u0088Øn\u00971\u0001¡ön\u0092Ë¶ø\u000f´'\\\u001f(\u008f/ü\u0011\u000eÑ\u001d\u0084ÔVÉ\u0002\u0081\u0004ÆÑ$_1a´ä\u0093r\u001b ¦\u0014Ýi\u007fY¡i\u008b»22\u009b\u0086\u0012\u00addPmP´\ni+\"\u0084ä\u001d\u00128³\u0092\u0086n";
      int var7 = "\u0000\u0093\u000fè)Ìjõ\u00991\u009e B\u001d<\bL\u0086\u0094\u0088\u0004àew\u0012\u001bÚ8\u001fZ\u007fj»n\u008b\u0017á±ë\u000f¨\u009aI\u0019\u000bäúðdã¸\u0099¯ùè\f\u0085±Åö¹\\IýjÑ.\u000b~4\u0098oD_\u001e¦h-\tE(ú$MUþ~>gz\u0096ÃI+û6Ú2\u0003/d¹§ø\u0001¤ÀÒÜ\u0099YÛãÊù%_ñ\u00030WÆ\n%ÏÑçXi\u0083\u0080ã^Ö\f\u0002oú¤\u0018f\u0083\u0000°@.¨|ù¼®¯G\u008d9\u008e¸\u0099\nN\u0096Cïì7e<\u0094\u0011Æ\u000fëâ\u0015H\u0018\u0002hÿ8Z\"Ï\u0019s\u008c<lë\u008cºÓu\u009dÅb·i\u0000\u009a5Ê×\u0007æ©)L`h\u0081!Z~ØÆd\u0088Øn\u00971\u0001¡ön\u0092Ë¶ø\u000f´'\\\u001f(\u008f/ü\u0011\u000eÑ\u001d\u0084ÔVÉ\u0002\u0081\u0004ÆÑ$_1a´ä\u0093r\u001b ¦\u0014Ýi\u007fY¡i\u008b»22\u009b\u0086\u0012\u00addPmP´\ni+\"\u0084ä\u001d\u00128³\u0092\u0086n"
         .length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     j = var8;
                     k = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "n}ÜÏ\u000eÈX\u008bÅ\u0093aR\u000b¶îù";
                  var7 = "n}ÜÏ\u000eÈX\u008bÅ\u0093aR\u000b¶îù".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19516;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = k.get(var14);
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
      long var5 = j[var3];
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
      Object[] var9 = (Object[])n.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            n.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/uK", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = k.putIfAbsent(var14, var17);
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

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/uK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (s[var4] != null) {
         return var4;
      }

      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 42;
         case 1 -> 14;
         case 2 -> 17;
         case 3 -> 4;
         case 4 -> 39;
         case 5 -> 16;
         case 6 -> 51;
         case 7 -> 62;
         case 8 -> 8;
         case 9 -> 50;
         case 10 -> 6;
         case 11 -> 30;
         case 12 -> 26;
         case 13 -> 19;
         case 14 -> 38;
         case 15 -> 25;
         case 16 -> 46;
         case 17 -> 5;
         case 18 -> 52;
         case 19 -> 29;
         case 20 -> 24;
         case 21 -> 15;
         case 22 -> 13;
         case 23 -> 35;
         case 24 -> 45;
         case 25 -> 33;
         case 26 -> 57;
         case 27 -> 56;
         case 28 -> 22;
         case 29 -> 55;
         case 30 -> 10;
         case 31 -> 3;
         case 32 -> 27;
         case 33 -> 20;
         case 34 -> 36;
         case 35 -> 21;
         case 36 -> 58;
         case 37 -> 32;
         case 38 -> 60;
         case 39 -> 11;
         case 40 -> 48;
         case 41 -> 28;
         case 42 -> 43;
         case 43 -> 34;
         case 44 -> 40;
         case 45 -> 7;
         case 46 -> 61;
         case 47 -> 41;
         case 48 -> 2;
         case 49 -> 44;
         case 50 -> 23;
         case 51 -> 0;
         case 52 -> 49;
         case 53 -> 1;
         case 54 -> 59;
         case 55 -> 9;
         case 56 -> 53;
         case 57 -> 63;
         case 58 -> 31;
         case 59 -> 12;
         case 60 -> 18;
         case 61 -> 47;
         case 62 -> 54;
         default -> 37;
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

      s[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      p[0] = "bD\fr";
      p[1] = boolean.class;
      s[1] = "java/lang/Boolean";
      p[2] = "H-N$";
      p[3] = "Ke\u0000n";
      p[4] = "\\\u000e01u2W\u0001!~\u0014<\\\n%$";
      p[5] = "j;[O^M?qY/E2o(K\u0017\u000e\f5<\u001d\u00115";
      p[6] = "&H\u0002=\u0005jeL\u0018b\u007f`\u001f\u0017\u0002<Ot']\u001a9\u0004\t%N\u0007j\u00021oV\u0002!\u007f";
      p[7] = "(BQ](\u0018}\bS=\u001dg-QA\u0005xYwE\u0017\u0003C";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(s[var4], false, uK.class.getClassLoader());
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = s[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            p[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  p[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(350162442156663L, 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = s[var4];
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
            p[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(350162442156663L, 0L);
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
                  p[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(350162442156663L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 235 && var8 != 204 && var8 != 194 && var8 != 'n') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)p[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'j') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)p[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 235) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 194) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/uK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
