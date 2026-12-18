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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class GB {
   private static final int r;
   private static final int j;
   private static final jI X;
   private final aV z;
   private final Hx N;
   private static final long a = odd.aq(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[13];
   private static final String[] f = new String[13];

   public GB(aV var1, Hx var2) {
      this.z = var1;
      this.N = var2;
   }

   public void K(gD param1, wQ param2, rq param3, rq param4, rq param5, rq param6, rq param7, boolean param8, double param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/GB.a J
      // 03: ldc2_w 85279093852814
      // 06: lxor
      // 07: lstore 11
      // 09: lload 11
      // 0b: dup2
      // 0c: ldc2_w 116195227263556
      // 0f: lxor
      // 10: dup2
      // 11: bipush 32
      // 13: lushr
      // 14: l2i
      // 15: istore 13
      // 17: dup2
      // 18: bipush 32
      // 1a: lshl
      // 1b: bipush 48
      // 1d: lushr
      // 1e: l2i
      // 1f: istore 14
      // 21: dup2
      // 22: bipush 48
      // 24: lshl
      // 25: bipush 48
      // 27: lushr
      // 28: l2i
      // 29: istore 15
      // 2b: pop2
      // 2c: pop2
      // 2d: getstatic a/GB.X La/jI;
      // 30: aload 5
      // 32: invokeinterface a/jI.f (La/rq;)V 2
      // 37: getstatic a/GB.X La/jI;
      // 3a: invokeinterface a/jI.r ()V 1
      // 3f: invokestatic a/ia.N ()La/ia;
      // 42: invokeinterface a/ia.K ()La/pX; 1
      // 47: getstatic a/GB.X La/jI;
      // 4a: aload 0
      // 4b: iload 13
      // 4d: aload 2
      // 4e: aload 1
      // 4f: aload 3
      // 50: iload 14
      // 52: iload 15
      // 54: i2s
      // 55: invokedynamic run (La/GB;ILa/wQ;La/gD;La/rq;IS)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/GB.lambda$composite$0 (ILa/wQ;La/gD;La/rq;IS)V, ()V ]
      // 5a: invokeinterface a/pX.S (La/rq;Ljava/lang/Runnable;)V 3
      // 5f: ldc2_w -3487540230430914449
      // 62: lload 11
      // 64: invokedynamic Ï (JJ)[La/AY; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: getstatic a/GB.X La/jI;
      // 6c: aload 4
      // 6e: iload 8
      // 70: invokestatic a/Ts.l (La/rq;La/rq;Z)La/Ts;
      // 73: astore 17
      // 75: astore 16
      // 77: invokestatic a/fo.E ()F
      // 7a: f2d
      // 7b: dstore 18
      // 7d: aload 0
      // 7e: getfield a/GB.N La/Hx;
      // 81: aload 16
      // 83: ifnonnull bd
      // 86: aload 17
      // 88: aload 5
      // 8a: aload 7
      // 8c: aload 1
      // 8d: invokevirtual a/gD.blendMode ()La/KO;
      // 90: dload 9
      // 92: dload 18
      // 94: dmul
      // 95: invokevirtual a/Hx.S (La/Ts;La/rq;La/rq;La/KO;D)V
      // 98: aload 6
      // 9a: ifnull cb
      // 9d: goto ab
      // a0: ldc2_w -3487670408646331337
      // a3: lload 11
      // a5: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: athrow
      // ab: aload 0
      // ac: getfield a/GB.N La/Hx;
      // af: goto bd
      // b2: ldc2_w -3487670408646331337
      // b5: lload 11
      // b7: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: athrow
      // bd: aload 17
      // bf: aload 6
      // c1: aconst_null
      // c2: aload 1
      // c3: invokevirtual a/gD.blendMode ()La/KO;
      // c6: dload 18
      // c8: invokevirtual a/Hx.S (La/Ts;La/rq;La/rq;La/KO;D)V
      // cb: ldc2_w -3487974286726899785
      // ce: lload 11
      // d0: invokedynamic Ï (JJ)Z bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: ifeq f4
      // d8: bipush 1
      // d9: anewarray 135
      // dc: ldc2_w -3487587581259616005
      // df: lload 11
      // e1: invokedynamic Ï (Ljava/lang/Object;JJ)V bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e6: goto f4
      // e9: ldc2_w -3487670408646331337
      // ec: lload 11
      // ee: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f3: athrow
      // f4: return
      // try (59 -> 74): 75 java/lang/MatchException
      // try (63 -> 81): 82 java/lang/MatchException
      // try (93 -> 102): 103 java/lang/MatchException
   }

   public void W(gD var1, wQ var2, rq var3, rq var4) {
      long var5 = a ^ 120014751264550L;
      long var7 = var5 ^ 106601205881851L;
      ia.N().K().S(var4, () -> {
         var7 = a ^ var7;
         long var6 = var7 ^ 119210384067196L;
         long var8 = var7 ^ 121826192149849L;
         od var10003 = od.T;
         this.a(new Object[]{var2, var8, var10003, (Consumer<So>)var6x -> {
            var6 = a ^ var6;
            long var7x = var6 ^ 70008632870081L;
            Object[] var10008 = new Object[]{null, var6x, var1, var2, var3, 1};
            var10008[0] = var7x;
            this.M(var10008);
         }});
      });
   }

   public wQ t(TD param1, Gz param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/GB.a J
      // 003: ldc2_w 89574076990432
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 502107770445283585
      // 00b: lload 3
      // 00c: invokedynamic Ï (JJ)[La/AY; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aconst_null
      // 012: astore 6
      // 014: astore 5
      // 016: aload 1
      // 017: aload 5
      // 019: ifnonnull 03d
      // 01c: instanceof a/e_
      // 01f: ifeq 063
      // 022: goto 02f
      // 025: ldc2_w 501960893428186457
      // 028: lload 3
      // 029: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: aload 1
      // 030: goto 03d
      // 033: ldc2_w 501960893428186457
      // 036: lload 3
      // 037: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: checkcast a/e_
      // 040: astore 8
      // 042: aload 0
      // 043: getfield a/GB.z La/aV;
      // 046: aload 8
      // 048: invokevirtual a/e_.jB ()La/FO;
      // 04b: dconst_0
      // 04c: getstatic a/CEO.I La/CEO;
      // 04f: invokevirtual a/aV.B (La/FO;DLa/CEO;)La/yG;
      // 052: astore 6
      // 054: aload 8
      // 056: invokevirtual a/e_.jB ()La/FO;
      // 059: invokeinterface a/FO.l ()La/ls; 1
      // 05e: astore 7
      // 060: goto 070
      // 063: new a/MD
      // 066: dup
      // 067: invokespecial a/MD.<init> ()V
      // 06a: aload 1
      // 06b: invokevirtual a/MD.A (La/TD;)La/ls;
      // 06e: astore 7
      // 070: aload 6
      // 072: aload 5
      // 074: ifnonnull 0b9
      // 077: ifnonnull 0bb
      // 07a: goto 087
      // 07d: ldc2_w 501960893428186457
      // 080: lload 3
      // 081: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: new a/yG
      // 08a: dup
      // 08b: aload 7
      // 08d: invokevirtual a/ls.UO ()D
      // 090: aload 7
      // 092: invokevirtual a/ls.Ui ()D
      // 095: aload 7
      // 097: invokevirtual a/ls.Y ()D
      // 09a: aload 7
      // 09c: invokevirtual a/ls.U ()D
      // 09f: getstatic a/lx.T La/lx;
      // 0a2: getstatic a/G4.H La/G4;
      // 0a5: dconst_0
      // 0a6: ldc2_w 1.5
      // 0a9: invokespecial a/yG.<init> (DDDDLa/lx;La/G4;DD)V
      // 0ac: goto 0b9
      // 0af: ldc2_w 501960893428186457
      // 0b2: lload 3
      // 0b3: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: astore 6
      // 0bb: aload 1
      // 0bc: aload 5
      // 0be: ifnonnull 0e2
      // 0c1: instanceof a/e_
      // 0c4: ifeq 121
      // 0c7: goto 0d4
      // 0ca: ldc2_w 501960893428186457
      // 0cd: lload 3
      // 0ce: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: aload 1
      // 0d5: goto 0e2
      // 0d8: ldc2_w 501960893428186457
      // 0db: lload 3
      // 0dc: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: checkcast a/e_
      // 0e5: astore 10
      // 0e7: aload 10
      // 0e9: invokevirtual a/e_.jB ()La/FO;
      // 0ec: astore 11
      // 0ee: aload 11
      // 0f0: aload 5
      // 0f2: ifnonnull 117
      // 0f5: instanceof a/NU
      // 0f8: ifeq 121
      // 0fb: goto 108
      // 0fe: ldc2_w 501960893428186457
      // 101: lload 3
      // 102: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 11
      // 10a: goto 117
      // 10d: ldc2_w 501960893428186457
      // 110: lload 3
      // 111: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: checkcast a/NU
      // 11a: astore 9
      // 11c: aload 9
      // 11e: goto 122
      // 121: aconst_null
      // 122: astore 8
      // 124: new a/wQ
      // 127: dup
      // 128: aload 0
      // 129: getfield a/GB.z La/aV;
      // 12c: aload 2
      // 12d: invokevirtual a/aV.F (La/CNk;)La/iC;
      // 130: aload 6
      // 132: aload 8
      // 134: invokespecial a/wQ.<init> (La/iC;La/yG;La/NU;)V
      // 137: areturn
      // try (10 -> 15): 16 java/lang/MatchException
      // try (13 -> 21): 22 java/lang/MatchException
      // try (47 -> 51): 52 java/lang/MatchException
      // try (50 -> 71): 72 java/lang/MatchException
      // try (77 -> 82): 83 java/lang/MatchException
      // try (80 -> 88): 89 java/lang/MatchException
      // try (98 -> 103): 104 java/lang/MatchException
      // try (101 -> 109): 110 java/lang/MatchException
   }

   private void M(Object[] var1) {
      gD var3 = (gD)var1[2];
      long var6 = (Long)var1[0];
      wQ var5 = (wQ)var1[3];
      So var8 = (So)var1[1];
      int var4 = (Integer)var1[5];
      var6 = a ^ var6;
      long var9 = var6 ^ 33104949033458L;
      var8.W(a<"q">(15993, 5518464741640719191L ^ var6), ((rq)var1[4]).T(), CB.Y);
      var8.H(var6x -> {
         var9 = a ^ var9;
         long var7 = var9 ^ 53143121389006L;
         long var9x = var9 ^ 6238934112079L;
         yG var11x = var5.AU();
         var6x.l(a<"q">(2356, 3898463074649342189L ^ var9), (float)(var11x.jw() * 0.5), (float)(var11x.jC() * 0.5));
         var6x.O(a<"q">(12932, 319357234057067356L ^ var9), 1.0F);
         Gz var12 = Qi.b(var5);
         var6x.C(a<"q">(32603, 4266295238470006428L ^ var9), var12);
         var6x.C(a<"q">(21299, 2450098185802799865L ^ var9), var12.m());
         var6x.O(a<"q">(21321, 3423308678647437957L ^ var9), Qi.U(new Object[]{var5}));
         var6x.O(a<"q">(21248, 1379961399525989079L ^ var9), (float)var3.Ta());
         float var13 = (float)Qi.b(var3.Tp(), var11x.jw(), var11x.jC(), 1.0);
         var6x.O(a<"q">(32269, 6162141433678821335L ^ var9), var13);
         var6x.O(a<"q">(17492, 4020190248838581654L ^ var9), (float)var3.TN());
         var6x.O(a<"q">(12120, 756651590140307078L ^ var9), (float)var3.TS());
         var6x.O(a<"q">(13374, 8028343074172681710L ^ var9), (float)var3.Tb());
         var6x.O(a<"q">(12377, 2148583468446890394L ^ var9), (float)var3.TH());
         var6x.O(a<"q">(6260, 1966118816394645928L ^ var9), (float)var3.Tw());
         this.f(new Object[]{var9x, var6x, var5});
         var6x.N(a<"q">(28929, 5947720641096382684L ^ var9), var4);
         var6x.q(a<"q">(20308, 477983190116320914L ^ var9), var3.Nw().u());
         this.e(new Object[]{var7, var6x, var3});
         float[] var14 = fo.d();
         var6x.S(a<"q">(19100, 4574211924137263946L ^ var9), var14[0], var14[1], var14[2], 1.0F);
      });
   }

   private void e(Object[] param1) {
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
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast a/gD
      // 012: astore 3
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast a/RE
      // 019: astore 2
      // 01a: pop
      // 01b: getstatic a/GB.a J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: ldc2_w -1846845493575343704
      // 026: lload 4
      // 028: invokedynamic Ï (JJ)[La/AY; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: astore 6
      // 02f: aload 3
      // 030: invokevirtual a/gD.af ()La/pD;
      // 033: aload 6
      // 035: ifnonnull 063
      // 038: invokeinterface a/pD.properties ()La/m; 1
      // 03d: invokevirtual a/m.fJ ()Z
      // 040: ifeq 06f
      // 043: goto 051
      // 046: ldc2_w -1846997765073183248
      // 049: lload 4
      // 04b: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: aload 3
      // 052: invokevirtual a/gD.af ()La/pD;
      // 055: goto 063
      // 058: ldc2_w -1846997765073183248
      // 05b: lload 4
      // 05d: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: invokeinterface a/pD.properties ()La/m; 1
      // 068: invokevirtual a/m.Hs ()D
      // 06b: d2f
      // 06c: goto 070
      // 06f: fconst_0
      // 070: fstore 7
      // 072: aload 2
      // 073: sipush 15772
      // 076: ldc2_w 5252693873151874188
      // 079: lload 4
      // 07b: lxor
      // 07c: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: fload 7
      // 083: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 086: pop
      // 087: aload 3
      // 088: invokevirtual a/gD.af ()La/pD;
      // 08b: astore 9
      // 08d: aload 9
      // 08f: aload 6
      // 091: ifnonnull 10f
      // 094: instanceof a/sz
      // 097: ifeq 10b
      // 09a: goto 0a8
      // 09d: ldc2_w -1846997765073183248
      // 0a0: lload 4
      // 0a2: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 9
      // 0aa: checkcast a/sz
      // 0ad: astore 8
      // 0af: aload 2
      // 0b0: sipush 2206
      // 0b3: ldc2_w 8888181482462421381
      // 0b6: lload 4
      // 0b8: lxor
      // 0b9: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: bipush 0
      // 0bf: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 0c2: pop
      // 0c3: aload 2
      // 0c4: sipush 14089
      // 0c7: ldc2_w 4049618596009647619
      // 0ca: lload 4
      // 0cc: lxor
      // 0cd: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: aload 8
      // 0d4: invokeinterface a/sz.j ()La/od; 1
      // 0d9: invokevirtual a/od.u ()[F
      // 0dc: invokevirtual a/RE.q (Ljava/lang/String;[F)La/RE;
      // 0df: pop
      // 0e0: aload 2
      // 0e1: sipush 14938
      // 0e4: ldc2_w 4360817990945116997
      // 0e7: lload 4
      // 0e9: lxor
      // 0ea: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: bipush 0
      // 0f0: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 0f3: pop
      // 0f4: aload 2
      // 0f5: sipush 17115
      // 0f8: ldc2_w 8668975376927157202
      // 0fb: lload 4
      // 0fd: lxor
      // 0fe: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: getstatic a/Gz.G La/Gz;
      // 106: invokevirtual a/RE.C (Ljava/lang/String;La/CNk;)La/RE;
      // 109: pop
      // 10a: return
      // 10b: aload 3
      // 10c: invokevirtual a/gD.af ()La/pD;
      // 10f: checkcast a/MU
      // 112: astore 8
      // 114: aload 2
      // 115: sipush 2206
      // 118: ldc2_w 8888181482462421381
      // 11b: lload 4
      // 11d: lxor
      // 11e: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: getstatic a/Ry.H [I
      // 126: aload 8
      // 128: invokevirtual a/MU.bV ()La/dK;
      // 12b: invokevirtual a/dK.ordinal ()I
      // 12e: iaload
      // 12f: tableswitch 29 1 4 50 54 58 62
      // 14c: new java/lang/MatchException
      // 14f: dup
      // 150: aconst_null
      // 151: aconst_null
      // 152: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 155: athrow
      // 156: ldc2_w -1846997765073183248
      // 159: lload 4
      // 15b: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: bipush 1
      // 162: goto 16e
      // 165: bipush 2
      // 166: goto 16e
      // 169: bipush 3
      // 16a: goto 16e
      // 16d: bipush 4
      // 16e: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 171: pop
      // 172: aload 2
      // 173: sipush 14089
      // 176: ldc2_w 4049618596009647619
      // 179: lload 4
      // 17b: lxor
      // 17c: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: getstatic a/od.L La/od;
      // 184: invokevirtual a/od.u ()[F
      // 187: invokevirtual a/RE.q (Ljava/lang/String;[F)La/RE;
      // 18a: pop
      // 18b: aload 2
      // 18c: sipush 14938
      // 18f: ldc2_w 4360817990945116997
      // 192: lload 4
      // 194: lxor
      // 195: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: aload 8
      // 19c: invokevirtual a/MU.m_ ()Ljava/util/List;
      // 19f: invokeinterface java/util/List.size ()I 1
      // 1a4: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 1a7: pop
      // 1a8: aload 2
      // 1a9: sipush 17115
      // 1ac: ldc2_w 8668975376927157202
      // 1af: lload 4
      // 1b1: lxor
      // 1b2: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: aload 8
      // 1b9: invokevirtual a/MU.pg ()La/Gz;
      // 1bc: invokevirtual a/Gz.m ()La/Gz;
      // 1bf: invokevirtual a/RE.C (Ljava/lang/String;La/CNk;)La/RE;
      // 1c2: pop
      // 1c3: bipush 0
      // 1c4: istore 9
      // 1c6: iload 9
      // 1c8: aload 8
      // 1ca: invokevirtual a/MU.m_ ()Ljava/util/List;
      // 1cd: invokeinterface java/util/List.size ()I 1
      // 1d2: if_icmpge 226
      // 1d5: aload 8
      // 1d7: invokevirtual a/MU.m_ ()Ljava/util/List;
      // 1da: iload 9
      // 1dc: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1e1: checkcast a/b5
      // 1e4: astore 10
      // 1e6: aload 6
      // 1e8: aload 2
      // 1e9: sipush 13079
      // 1ec: ldc2_w 6638664820044798489
      // 1ef: lload 4
      // 1f1: lxor
      // 1f2: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: iload 9
      // 1f9: aload 10
      // 1fb: invokevirtual a/b5.Zy ()La/od;
      // 1fe: invokevirtual a/od.u ()[F
      // 201: invokevirtual a/RE.h (Ljava/lang/String;I[F)La/RE;
      // 204: pop
      // 205: aload 2
      // 206: sipush 8965
      // 209: ldc2_w 9136851285299464709
      // 20c: lload 4
      // 20e: lxor
      // 20f: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: iload 9
      // 216: aload 10
      // 218: invokevirtual a/b5.VP ()D
      // 21b: d2f
      // 21c: invokevirtual a/RE.K (Ljava/lang/String;IF)La/RE;
      // 21f: pop
      // 220: iinc 9 1
      // 223: ifnull 1c6
      // 226: return
      // try (26 -> 33): 34 java/lang/MatchException
      // try (30 -> 40): 41 java/lang/MatchException
      // try (63 -> 68): 69 java/lang/MatchException
      // try (119 -> 137): 137 java/lang/MatchException
   }

   private void f(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast a/wQ
      // 011: astore 2
      // 012: dup
      // 013: bipush 1
      // 014: aaload
      // 015: checkcast a/RE
      // 018: astore 5
      // 01a: pop
      // 01b: getstatic a/GB.a J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: ldc2_w 1504090360602022697
      // 024: lload 3
      // 025: invokedynamic Ï (JJ)[La/AY; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: aload 2
      // 02b: invokevirtual a/wQ.AU ()La/yG;
      // 02e: astore 7
      // 030: astore 6
      // 032: aload 7
      // 034: invokevirtual a/yG._w ()La/G4;
      // 037: astore 8
      // 039: aload 7
      // 03b: invokevirtual a/yG.t ()D
      // 03e: dstore 9
      // 040: aload 5
      // 042: sipush 29460
      // 045: ldc2_w 8834449138873247901
      // 048: lload 3
      // 049: lxor
      // 04a: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: aload 8
      // 051: invokevirtual a/G4.ga ()D
      // 054: dload 9
      // 056: dmul
      // 057: d2f
      // 058: aload 8
      // 05a: invokevirtual a/G4.gl ()D
      // 05d: dload 9
      // 05f: dmul
      // 060: d2f
      // 061: aload 8
      // 063: invokevirtual a/G4.gJ ()D
      // 066: dload 9
      // 068: dmul
      // 069: d2f
      // 06a: aload 8
      // 06c: invokevirtual a/G4.gC ()D
      // 06f: dload 9
      // 071: dmul
      // 072: d2f
      // 073: invokevirtual a/RE.S (Ljava/lang/String;FFFF)La/RE;
      // 076: pop
      // 077: aload 7
      // 079: invokevirtual a/yG.j4 ()D
      // 07c: d2f
      // 07d: fstore 11
      // 07f: aload 5
      // 081: sipush 9606
      // 084: ldc2_w 81545445768592916
      // 087: lload 3
      // 088: lxor
      // 089: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: fload 11
      // 090: fload 11
      // 092: fload 11
      // 094: fload 11
      // 096: invokevirtual a/RE.S (Ljava/lang/String;FFFF)La/RE;
      // 099: pop
      // 09a: aload 2
      // 09b: invokevirtual a/wQ.jJ ()La/NU;
      // 09e: astore 12
      // 0a0: aload 5
      // 0a2: sipush 306
      // 0a5: ldc2_w 5619862919470766775
      // 0a8: lload 3
      // 0a9: lxor
      // 0aa: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: aload 12
      // 0b1: ifnonnull 0c9
      // 0b4: aload 7
      // 0b6: invokevirtual a/yG.wf ()La/lx;
      // 0b9: invokevirtual a/lx.f ()I
      // 0bc: goto 0ca
      // 0bf: ldc2_w 1503939115420462961
      // 0c2: lload 3
      // 0c3: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: bipush 4
      // 0ca: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 0cd: pop
      // 0ce: aload 12
      // 0d0: aload 6
      // 0d2: ifnonnull 0f5
      // 0d5: ifnonnull 0f3
      // 0d8: goto 0e5
      // 0db: ldc2_w 1503939115420462961
      // 0de: lload 3
      // 0df: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: dconst_0
      // 0e6: goto 100
      // 0e9: ldc2_w 1503939115420462961
      // 0ec: lload 3
      // 0ed: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 12
      // 0f5: invokevirtual a/NU.rY ()D
      // 0f8: aload 12
      // 0fa: invokevirtual a/NU.rk ()D
      // 0fd: invokestatic java/lang/Math.min (DD)D
      // 100: dstore 13
      // 102: aload 5
      // 104: sipush 14208
      // 107: ldc2_w 5316587385854520334
      // 10a: lload 3
      // 10b: lxor
      // 10c: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: aload 12
      // 113: ifnonnull 124
      // 116: fconst_0
      // 117: goto 12d
      // 11a: ldc2_w 1503939115420462961
      // 11d: lload 3
      // 11e: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: dload 13
      // 126: aload 12
      // 128: invokevirtual a/NU.rp ()D
      // 12b: dmul
      // 12c: d2f
      // 12d: dload 13
      // 12f: d2f
      // 130: aload 12
      // 132: aload 6
      // 134: ifnonnull 157
      // 137: ifnonnull 155
      // 13a: goto 147
      // 13d: ldc2_w 1503939115420462961
      // 140: lload 3
      // 141: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: fconst_0
      // 148: goto 15b
      // 14b: ldc2_w 1503939115420462961
      // 14e: lload 3
      // 14f: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: aload 12
      // 157: invokevirtual a/NU.rA ()D
      // 15a: d2f
      // 15b: aload 12
      // 15d: aload 6
      // 15f: ifnonnull 182
      // 162: ifnonnull 180
      // 165: goto 172
      // 168: ldc2_w 1503939115420462961
      // 16b: lload 3
      // 16c: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: fconst_0
      // 173: goto 186
      // 176: ldc2_w 1503939115420462961
      // 179: lload 3
      // 17a: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: aload 12
      // 182: invokevirtual a/NU.rG ()D
      // 185: d2f
      // 186: invokevirtual a/RE.S (Ljava/lang/String;FFFF)La/RE;
      // 189: pop
      // 18a: aload 5
      // 18c: sipush 30149
      // 18f: ldc2_w 2428111036642012762
      // 192: lload 3
      // 193: lxor
      // 194: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: aload 12
      // 19b: aload 6
      // 19d: ifnonnull 1c0
      // 1a0: ifnonnull 1be
      // 1a3: goto 1b0
      // 1a6: ldc2_w 1503939115420462961
      // 1a9: lload 3
      // 1aa: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: fconst_0
      // 1b1: goto 1c4
      // 1b4: ldc2_w 1503939115420462961
      // 1b7: lload 3
      // 1b8: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: athrow
      // 1be: aload 12
      // 1c0: invokevirtual a/NU.rl ()D
      // 1c3: d2f
      // 1c4: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 1c7: pop
      // 1c8: aload 5
      // 1ca: sipush 5402
      // 1cd: ldc2_w 6593669249073041025
      // 1d0: lload 3
      // 1d1: lxor
      // 1d2: invokedynamic q (IJ)Ljava/lang/String; bsm=a/GB.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: aload 12
      // 1d9: ldc2_w -5506133921706253374
      // 1dc: lload 3
      // 1dd: lcmp
      // 1de: ifgt 1f8
      // 1e1: aload 6
      // 1e3: ifnonnull 1f8
      // 1e6: ifnull 214
      // 1e9: goto 1f6
      // 1ec: ldc2_w 1503939115420462961
      // 1ef: lload 3
      // 1f0: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: athrow
      // 1f6: aload 12
      // 1f8: invokevirtual a/NU.rt ()Z
      // 1fb: aload 6
      // 1fd: ifnonnull 211
      // 200: ifeq 214
      // 203: goto 210
      // 206: ldc2_w 1503939115420462961
      // 209: lload 3
      // 20a: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: athrow
      // 210: bipush 1
      // 211: goto 215
      // 214: bipush 0
      // 215: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 218: pop
      // 219: return
      // try (82 -> 94): 94 java/lang/MatchException
      // try (99 -> 105): 106 java/lang/MatchException
      // try (104 -> 112): 112 java/lang/MatchException
      // try (122 -> 132): 132 java/lang/MatchException
      // try (141 -> 147): 148 java/lang/MatchException
      // try (146 -> 154): 154 java/lang/MatchException
      // try (161 -> 165): 166 java/lang/MatchException
      // try (164 -> 172): 172 java/lang/MatchException
      // try (179 -> 191): 192 java/lang/MatchException
      // try (190 -> 198): 198 java/lang/MatchException
      // try (205 -> 221): 222 java/lang/MatchException
      // try (227 -> 231): 232 java/lang/MatchException
   }

   private void a(Object[] param1) {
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
      // 04: checkcast a/wQ
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: dup
      // 13: bipush 2
      // 14: aaload
      // 15: checkcast a/od
      // 18: astore 5
      // 1a: pop
      // 1b: getstatic a/GB.a J
      // 1e: lload 3
      // 1f: lxor
      // 20: lstore 3
      // 21: ldc2_w -4858282067396953243
      // 24: lload 3
      // 25: invokedynamic Ï (JJ)[La/AY; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: aload 2
      // 2b: invokevirtual a/wQ.AU ()La/yG;
      // 2e: astore 8
      // 30: astore 7
      // 32: aload 8
      // 34: aload 7
      // 36: ifnonnull 5d
      // 39: invokevirtual a/yG.jw ()D
      // 3c: dconst_0
      // 3d: dcmpg
      // 3e: ifle 77
      // 41: goto 4e
      // 44: ldc2_w -4858433273810843843
      // 47: lload 3
      // 48: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 8
      // 50: goto 5d
      // 53: ldc2_w -4858433273810843843
      // 56: lload 3
      // 57: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 7
      // 5f: ifnonnull 84
      // 62: invokevirtual a/yG.jC ()D
      // 65: dconst_0
      // 66: dcmpg
      // 67: ifgt 82
      // 6a: goto 77
      // 6d: ldc2_w -4858433273810843843
      // 70: lload 3
      // 71: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: return
      // 78: ldc2_w -4858433273810843843
      // 7b: lload 3
      // 7c: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/GB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 8
      // 84: invokevirtual a/yG.j7 ()D
      // 87: dstore 9
      // 89: invokestatic a/ia.N ()La/ia;
      // 8c: invokeinterface a/ia.K ()La/pX; 1
      // 91: getstatic a/n_.gH La/n_;
      // 94: bipush 4
      // 95: aload 2
      // 96: aload 8
      // 98: dload 9
      // 9a: aload 5
      // 9c: invokedynamic accept (La/wQ;La/yG;DLa/od;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/GB.lambda$drawQuad$0 (La/wQ;La/yG;DLa/od;La/B7;)V, (La/B7;)V ]
      // a1: aload 1
      // a2: bipush 3
      // a3: aaload
      // a4: checkcast java/util/function/Consumer
      // a7: invokeinterface a/pX.v (La/n_;ILjava/util/function/Consumer;Ljava/util/function/Consumer;)V 5
      // ac: return
      // try (29 -> 36): 37 java/lang/MatchException
      // try (32 -> 42): 43 java/lang/MatchException
      // try (47 -> 53): 54 java/lang/MatchException
      // try (49 -> 59): 59 java/lang/MatchException
   }

   public static void Q() {
      X.Q();
   }

   static {
      a();
      long var11 = a ^ 86027314428415L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[29];
      int var18 = 0;
      String var17 = "û\u008eø®ô/MÔáQ$^\u009e\u009azöÓÐU\u0018D!\u0017>¹EV\u0017\u0090\u0016,c ¦;rÚ`\u001c£PLb\u0099È\u0088\u008b¡\u009dÉûê\u000e°ÜÖ¬/è¾\u0007?ñ\\y äÆâ\u0094f7®È\u0096T9³¼ÇM\u0088õE\u001e\u0016;\u000e}2º~U½q`ÑØ å\u000bggÎ+$®\u0097Ükê:§\fÖ.p¹¼aUpèhF5>i\u000fC>(\u0092ª3U\u0098×û\u0097\u008aé\u00068}ÜÇ ÞnMÏHçHM%Þ\u0083¹lù$Óè\u0080÷m\u009bÈ\u001a\u0085(\u0011²\u007f\u001e¶éÄ\u0094i¤ÜÜæÛ0G\u0019°\u0014õ\u0089-\räº¯WÂ\u0011øÐ\u001cJñWöMÚ\u0012\u0002 Ì)í,@\u0006\u009fFÓxöÛËLY\u0081?\u0087J^¥}pÓf½±Î\u0018]dy(iA\u0089¬½ÜÍ\nnM©4®ô7Ùã\u008cøÏ7\u0086ÎÀ\u008bN\u00ad\u008c*xôÄ4Ä\u0097Ñ\u009e\u00945-({ÅJßÒ*ãÐH7G\u0000ø´1_Çs\u0092\u000fP\u0096¯\u0091B\u007fîk«\u0013\u0007Oä\u0081OÕ=\u0087µ? «\u0099\u009a\u0090B÷\u0012FIþj\u0086²7·{õ\u001bë.Q\u0087¸áÙ ;O ¶ip(¾\u001d \u009d\u00057\u001b\u0087mR$=R\u000eK\u007f\"\u0094N\u0093Ò\u008aÿoZú\u0090ÎÊå\u008a.tµ/å\u0006\u0080r.(Àå\u0012ò«!9N\u001de]O\u0092\u0001pè\u001eÞLi4:/\u001d\u009cz»À¿·}\u0018peë\u0004Ú\u0087\u001ed ½\u007f3\u0097¼\u007f°(ÿÚ±FDP»Üú\u0018\u001a\\|ýÎ¤l\u009dÚ;\u008b\u0095\u0003u\u0018G\u0015Ô\u009c\u0002ÝHçA&Uk\u001ev`\u0010\u009cã/t¼Ê\u0019\u009b \bkÂE0Ü\u0099±röó\f\u008d\u0090ß¶T©©\u00172\u0093C¼\u0019,¤ø\u0085\u009e@\u0014\u0018oý×¿-c%½³Á\u0081ã\nØ\u008f\u000b`è,\f\n\u0095\u0092p\u0018M \u0083l\u001c\u00adan>Zr\u0097\u0090ÇG\u0013;J\u0089\u0010@\u0085þ¤(Àb¿ôR>\u009e¾\u008a\u0017\u0090£®ââ&¶\u008a0×$ð\nxÏ\u0014\u0085D\u001c¾Á\u009aúÕÄÿb\u0012a\u00010\u000b\u0017ZmÁ&\u0091\u008b]RhwFªùý\u009fäòÙÀÀå]0Ì\u0096\u009fXó\u0097Ì)³þá°Ù¿Ó\u0012\u0001v\u0097\f=]}\u0018\u000e\u009eôgÔoºH\u009a§H£\u0017_\u0005LbÎí¹\u0098âì~\u0018\u001bJ.A·¿þk)\u0010DÍ\u0015\u0092{à\u0092µ\u0003\bAïÿÏ(ïPîµ.(3m\u000b \u0093vøD\u0090¥y:Úè<ÇìýyÏûn\u0090V\u000f×Ú\u0089\f|e%\u0012\u009a ð0çØ\fø\u008b\u0012ùðAï¤Ku(,\u009b%h\u0087\u000e¢~\u007fu à\\\u000fD\u008f(Ô\u0086¶Â¾\u0083\u0083C¬lÝ\u008eÞ?y&-\u008b¯\"[Ë\u001bÉÆÑ\u0017\u0007¡¼õã¦jÚºë~£D(¢5¦ýÄí÷Û£Æ\u001c._ëÛW *\u00ad]¹Oc¯\u0085LÞkPm*»ÕZ\u0013 ¦E¦¦ ØK kÎL\u008cO÷\u008féo\u008aÛ)\u0098ZÜ9Gú)C\u000e-~º{>\bÞæ(fm\u009431òGo\u001b7Å0\u000bÐUc¢\u0085(Zw\u000fÐÓÔ\u000b\\\u0096\n·í\u0083JÎb?-mÏ\u001b";
      int var19 = "û\u008eø®ô/MÔáQ$^\u009e\u009azöÓÐU\u0018D!\u0017>¹EV\u0017\u0090\u0016,c ¦;rÚ`\u001c£PLb\u0099È\u0088\u008b¡\u009dÉûê\u000e°ÜÖ¬/è¾\u0007?ñ\\y äÆâ\u0094f7®È\u0096T9³¼ÇM\u0088õE\u001e\u0016;\u000e}2º~U½q`ÑØ å\u000bggÎ+$®\u0097Ükê:§\fÖ.p¹¼aUpèhF5>i\u000fC>(\u0092ª3U\u0098×û\u0097\u008aé\u00068}ÜÇ ÞnMÏHçHM%Þ\u0083¹lù$Óè\u0080÷m\u009bÈ\u001a\u0085(\u0011²\u007f\u001e¶éÄ\u0094i¤ÜÜæÛ0G\u0019°\u0014õ\u0089-\räº¯WÂ\u0011øÐ\u001cJñWöMÚ\u0012\u0002 Ì)í,@\u0006\u009fFÓxöÛËLY\u0081?\u0087J^¥}pÓf½±Î\u0018]dy(iA\u0089¬½ÜÍ\nnM©4®ô7Ùã\u008cøÏ7\u0086ÎÀ\u008bN\u00ad\u008c*xôÄ4Ä\u0097Ñ\u009e\u00945-({ÅJßÒ*ãÐH7G\u0000ø´1_Çs\u0092\u000fP\u0096¯\u0091B\u007fîk«\u0013\u0007Oä\u0081OÕ=\u0087µ? «\u0099\u009a\u0090B÷\u0012FIþj\u0086²7·{õ\u001bë.Q\u0087¸áÙ ;O ¶ip(¾\u001d \u009d\u00057\u001b\u0087mR$=R\u000eK\u007f\"\u0094N\u0093Ò\u008aÿoZú\u0090ÎÊå\u008a.tµ/å\u0006\u0080r.(Àå\u0012ò«!9N\u001de]O\u0092\u0001pè\u001eÞLi4:/\u001d\u009cz»À¿·}\u0018peë\u0004Ú\u0087\u001ed ½\u007f3\u0097¼\u007f°(ÿÚ±FDP»Üú\u0018\u001a\\|ýÎ¤l\u009dÚ;\u008b\u0095\u0003u\u0018G\u0015Ô\u009c\u0002ÝHçA&Uk\u001ev`\u0010\u009cã/t¼Ê\u0019\u009b \bkÂE0Ü\u0099±röó\f\u008d\u0090ß¶T©©\u00172\u0093C¼\u0019,¤ø\u0085\u009e@\u0014\u0018oý×¿-c%½³Á\u0081ã\nØ\u008f\u000b`è,\f\n\u0095\u0092p\u0018M \u0083l\u001c\u00adan>Zr\u0097\u0090ÇG\u0013;J\u0089\u0010@\u0085þ¤(Àb¿ôR>\u009e¾\u008a\u0017\u0090£®ââ&¶\u008a0×$ð\nxÏ\u0014\u0085D\u001c¾Á\u009aúÕÄÿb\u0012a\u00010\u000b\u0017ZmÁ&\u0091\u008b]RhwFªùý\u009fäòÙÀÀå]0Ì\u0096\u009fXó\u0097Ì)³þá°Ù¿Ó\u0012\u0001v\u0097\f=]}\u0018\u000e\u009eôgÔoºH\u009a§H£\u0017_\u0005LbÎí¹\u0098âì~\u0018\u001bJ.A·¿þk)\u0010DÍ\u0015\u0092{à\u0092µ\u0003\bAïÿÏ(ïPîµ.(3m\u000b \u0093vøD\u0090¥y:Úè<ÇìýyÏûn\u0090V\u000f×Ú\u0089\f|e%\u0012\u009a ð0çØ\fø\u008b\u0012ùðAï¤Ku(,\u009b%h\u0087\u000e¢~\u007fu à\\\u000fD\u008f(Ô\u0086¶Â¾\u0083\u0083C¬lÝ\u008eÞ?y&-\u008b¯\"[Ë\u001bÉÆÑ\u0017\u0007¡¼õã¦jÚºë~£D(¢5¦ýÄí÷Û£Æ\u001c._ëÛW *\u00ad]¹Oc¯\u0085LÞkPm*»ÕZ\u0013 ¦E¦¦ ØK kÎL\u008cO÷\u008féo\u008aÛ)\u0098ZÜ9Gú)C\u000e-~º{>\bÞæ(fm\u009431òGo\u001b7Å0\u000bÐUc¢\u0085(Zw\u000fÐÓÔ\u000b\\\u0096\n·í\u0083JÎb?-mÏ\u001b"
         .length();
      char var16 = ' ';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new ConcurrentHashMap();
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[2];
                     int var4 = 0;
                     String var5 = "«\\,\u008f\u008b<Ù__ÞìD\u0004ñÐO";
                     int var6 = "«\\,\u008f\u008b<Ù__ÞìD\u0004ñÐO".length();
                     byte var3 = 0;

                     do {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        var10001 = var4++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte[] var10 = var1.doFinal(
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var38 = -1;
                        var0[var10001] = var10004;
                     } while (var3 < var6);

                     r = (int)var0[0];
                     j = (int)var0[1];
                     X = ia.N().K().A(ef.U, false);
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "ì©Û\u0003ñ\u009a0@\u009a\u007f=à³\u001aÕòÀ\u0001!«h\u00ad>4 \u0010ßÏ\u000bÎmöT?\u008c\u008bF\u008fuv\u009b\u001d\u000b@9PÈêL6Å¾\u0097%;,ô";
                  var19 = "ì©Û\u0003ñ\u009a0@\u009a\u007f=à³\u001aÕòÀ\u0001!«h\u00ad>4 \u0010ßÏ\u000bÎmöT?\u008c\u008bF\u008fuv\u009b\u001d\u000b@9PÈêL6Å¾\u0097%;,ô"
                     .length();
                  var16 = 24;
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20311;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/GB", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/GB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 35;
         case 1 -> 50;
         case 2 -> 25;
         case 3 -> 6;
         case 4 -> 28;
         case 5 -> 0;
         case 6 -> 4;
         case 7 -> 29;
         case 8 -> 10;
         case 9 -> 22;
         case 10 -> 61;
         case 11 -> 42;
         case 12 -> 24;
         case 13 -> 20;
         case 14 -> 23;
         case 15 -> 32;
         case 16 -> 17;
         case 17 -> 54;
         case 18 -> 30;
         case 19 -> 33;
         case 20 -> 60;
         case 21 -> 31;
         case 22 -> 58;
         case 23 -> 36;
         case 24 -> 7;
         case 25 -> 34;
         case 26 -> 19;
         case 27 -> 51;
         case 28 -> 46;
         case 29 -> 12;
         case 30 -> 40;
         case 31 -> 18;
         case 32 -> 26;
         case 33 -> 55;
         case 34 -> 27;
         case 35 -> 41;
         case 36 -> 39;
         case 37 -> 43;
         case 38 -> 2;
         case 39 -> 38;
         case 40 -> 1;
         case 41 -> 15;
         case 42 -> 11;
         case 43 -> 53;
         case 44 -> 9;
         case 45 -> 5;
         case 46 -> 37;
         case 47 -> 57;
         case 48 -> 3;
         case 49 -> 14;
         case 50 -> 63;
         case 51 -> 16;
         case 52 -> 21;
         case 53 -> 59;
         case 54 -> 47;
         case 55 -> 44;
         case 56 -> 8;
         case 57 -> 48;
         case 58 -> 45;
         case 59 -> 13;
         case 60 -> 49;
         case 61 -> 62;
         case 62 -> 56;
         default -> 52;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "rMd5";
      e[1] = "c0rf\u0004{h?c)gv}2lBRtl!pnEy";
      e[2] = "\n)\u0005\u0019";
      e[3] = ")\u0003\u0016ZZ\u001cI";
      e[4] = "\u000e\u0019Qr";
      e[5] = boolean.class;
      f[5] = "java/lang/Boolean";
      e[6] = "=\u00171v\u0001:]";
      e[7] = void.class;
      f[7] = "java/lang/Void";
      e[8] = "\u00197\u0007q8,\u00128\u0016>Y\"\u00193\u0012d";
      e[9] = "`w.a5|dt.\u001b9\u0005qu)&9=vpl\u001b+gr*8#,b7\u0017";
      e[10] = "\u000b_=\u0017\\,C\u0006fLl\u00102\u0004:J\b*MW \u0012\u0001N\u000f\u0002;M\u00115SQc\u0013l";
      e[11] = "wErV[\"?\u001c)\rk\u001cN\u001eu\u000b\u000f$1MoS\u0006@";
      e[12] = "`QeJ\u0015T'\u0000eM.J[\u0001%\u001cCQ<A\"\u0011\u0017*";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, GB.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(616134016112472L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(616134016112472L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(616134016112472L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 230 && var8 != 'c' && var8 != 'W' && var8 != 227) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 207) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'c') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'W') {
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
         throw new RuntimeException("a/GB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
