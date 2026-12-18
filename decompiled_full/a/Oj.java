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

public class Oj extends Os {
   private static final float Pi = 200.0F;
   private static final float Pc = 8.4F;
   private static final float PQ = 10.0F;
   private static final float Pz = 18.666668F;
   private static final float PC = 0.3F;
   private static final float P_ = 0.7F;
   private static final float Pn = 260.0F;
   private static final float Pb = 220.0F;
   private static final float P3 = 6.0F;
   private static final float PF = 90.0F;
   private static final float PZ = 54.0F;
   private static final float P9 = 6.0F;
   private static final float PM = 1.5F;
   private static final float PK = 14.0F;
   private static final long PD;
   private static final G4 P6;
   private static final G4 PI;
   private static final IO Ph;
   public final MW<@Nullable Kb> Pp;
   public final fL PW;
   private final float[] PB;
   private final sQ[] Pr;
   private final sQ[] PX;
   private final sQ PU;
   private final sQ Po;
   private final sQ PP;
   private final ge Pg;
   private final C05 P5;
   private final Ra PL;
   private @Nullable Po Ps;
   private @Nullable a1 PR;
   private @Nullable a1 PG;
   private @Nullable a1 PJ;
   private @Nullable RN Pq;
   private @Nullable wz Pj;
   private @Nullable tT Pe;
   private @Nullable Ha PA;
   private @Nullable CPU Pl;
   private @Nullable pD PH;
   private @Nullable Object P7;
   private @Nullable String P1;
   private long Pm;
   private float PV;
   private float Pf;
   private float Py;
   private boolean Pd;
   private static final long bb = odd.PF(MethodHandles.lookup().lookupClass());
   private static final long[] db;
   private static final ConcurrentMap eb;
   private static final Map gb = new HashMap(13);
   private static final long[] ib;
   private static final ConcurrentMap kb;
   private static final Map lb;
   private static final Object[] rb = new Object[7];
   private static final String[] sb = new String[7];

   public Oj() {
      long var1 = bb ^ 11400077090515L;
      super();
      this.Pp = new MW<>(this, null, Kw.H);
      this.PW = new fL();
      this.PB = new float[b<"u">(13219, 494170003155061891L ^ var1)];
      this.Pr = new sQ[]{new sQ(), new sQ()};
      this.PX = new sQ[]{new sQ(), new sQ()};
      this.PU = new sQ();
      this.Po = new sQ();
      this.PP = new sQ();
      this.Pg = new ge();
      this.P5 = new C05();
      this.PL = new Ra(54.0F, 90.0F, 220.0F, 6.0F);
      this.Pm = d<"a">(6944, 6365022741467537216L ^ var1);
      this.PV = 30.0F;
   }

   @Override
   protected void F(ZE var1) {
      long var2 = bb ^ 1456454166738L;
      long var4 = var2 ^ 61973687448972L;
      this.Pq = new RN(var1);
      this.Pj = new wz(var1);
      this.Pe = new tT(var1);
      this.PA = new Ha(var1);
      this.Pl = new CPU(var4, var1);
   }

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      long var5 = bb ^ 40059670064969L;
      this.Ps = var4;
      this.PR = var4.Y(tG.Z, 14.0F, fQ.I, false, b<"u">(13465, 5091296377233308202L ^ var5));
      this.PG = var4.Y(tG.Z, 14.0F, fQ.I, false, b<"u">(706, 202372477220473968L ^ var5));
      this.PJ = var4.Y(tG.Z, 12.0F, fQ.I, false, b<"u">(10161, 702110207815379210L ^ var5));
      this.h();
   }

   @Override
   protected void L() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Oj.bb J
      // 003: ldc2_w 80907699864570
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 5875271675361
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w -7246261612895559444
      // 013: lload 1
      // 014: invokedynamic Ý (JJ)[La/AY; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: aload 0
      // 01a: getfield a/Oj.Pp La/MW;
      // 01d: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 020: checkcast a/Kb
      // 023: astore 6
      // 025: astore 5
      // 027: aload 0
      // 028: getfield a/Oj.PR La/a1;
      // 02b: astore 7
      // 02d: aload 0
      // 02e: aload 5
      // 030: ifnull 055
      // 033: getfield a/Oj.Pj La/wz;
      // 036: ifnonnull 054
      // 039: goto 046
      // 03c: ldc2_w -7246047806344125884
      // 03f: lload 1
      // 040: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: aconst_null
      // 047: goto 05b
      // 04a: ldc2_w -7246047806344125884
      // 04d: lload 1
      // 04e: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 0
      // 055: getfield a/Oj.Pj La/wz;
      // 058: invokevirtual a/wz.p ()La/sh;
      // 05b: astore 8
      // 05d: aload 6
      // 05f: ifnull 09b
      // 062: aload 7
      // 064: ifnull 09b
      // 067: goto 074
      // 06a: ldc2_w -7246047806344125884
      // 06d: lload 1
      // 06e: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 6
      // 076: invokevirtual a/Kb.B ()La/sh;
      // 079: aload 5
      // 07b: ifnull 09e
      // 07e: goto 08b
      // 081: ldc2_w -7246047806344125884
      // 084: lload 1
      // 085: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: ifnonnull 09c
      // 08e: goto 09b
      // 091: ldc2_w -7246047806344125884
      // 094: lload 1
      // 095: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: return
      // 09c: aload 8
      // 09e: ifnonnull 0af
      // 0a1: fconst_0
      // 0a2: goto 0c0
      // 0a5: ldc2_w -7246047806344125884
      // 0a8: lload 1
      // 0a9: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 0
      // 0b0: getfield a/Oj.PU La/sQ;
      // 0b3: aload 8
      // 0b5: invokevirtual a/sh.tK ()Ljava/lang/String;
      // 0b8: aload 7
      // 0ba: invokevirtual a/sQ.E (Ljava/lang/String;La/a1;)La/gP;
      // 0bd: invokevirtual a/gP.o ()F
      // 0c0: fstore 9
      // 0c2: aload 0
      // 0c3: ldc 30.0
      // 0c5: fload 9
      // 0c7: ldc_w 132.93333
      // 0ca: invokestatic java/lang/Math.min (FF)F
      // 0cd: fadd
      // 0ce: ldc 8.4
      // 0d0: fadd
      // 0d1: aload 5
      // 0d3: ifnull 123
      // 0d6: ldc 18.666668
      // 0d8: fadd
      // 0d9: ldc 10.0
      // 0db: fadd
      // 0dc: putfield a/Oj.PV F
      // 0df: aload 0
      // 0e0: getfield a/Oj.XF La/M8;
      // 0e3: invokevirtual a/M8.U ()Z
      // 0e6: ifne 112
      // 0e9: goto 0f6
      // 0ec: ldc2_w -7246047806344125884
      // 0ef: lload 1
      // 0f0: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: aload 0
      // 0f7: aload 0
      // 0f8: getfield a/Oj.PV F
      // 0fb: ldc 30.0
      // 0fd: invokevirtual a/Oj.s (FF)V
      // 100: aload 5
      // 102: ifnonnull 177
      // 105: goto 112
      // 108: ldc2_w -7246047806344125884
      // 10b: lload 1
      // 10c: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: aload 0
      // 113: ldc_w 328.0
      // 116: goto 123
      // 119: ldc2_w -7246047806344125884
      // 11c: lload 1
      // 11d: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: aload 0
      // 124: aload 5
      // 126: ifnull 14a
      // 129: getfield a/Oj.Pl La/CPU;
      // 12c: ifnull 171
      // 12f: goto 13c
      // 132: ldc2_w -7246047806344125884
      // 135: lload 1
      // 136: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: aload 0
      // 13d: goto 14a
      // 140: ldc2_w -7246047806344125884
      // 143: lload 1
      // 144: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: getfield a/Oj.Pl La/CPU;
      // 14d: lload 3
      // 14e: bipush 1
      // 14f: anewarray 339
      // 152: dup_x2
      // 153: dup_x2
      // 154: pop
      // 155: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 158: bipush 0
      // 159: swap
      // 15a: aastore
      // 15b: invokevirtual a/CPU.E ([Ljava/lang/Object;)Z
      // 15e: ifeq 171
      // 161: ldc_w 250.0
      // 164: goto 174
      // 167: ldc2_w -7246047806344125884
      // 16a: lload 1
      // 16b: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: ldc_w 160.0
      // 174: invokevirtual a/Oj.s (FF)V
      // 177: return
      // try (22 -> 27): 28 a/Pl
      // try (25 -> 34): 34 a/Pl
      // try (42 -> 46): 47 a/Pl
      // try (44 -> 55): 56 a/Pl
      // try (51 -> 61): 62 a/Pl
      // try (68 -> 71): 71 a/Pl
      // try (83 -> 102): 103 a/Pl
      // try (93 -> 114): 115 a/Pl
      // try (107 -> 121): 122 a/Pl
      // try (126 -> 131): 132 a/Pl
      // try (129 -> 137): 138 a/Pl
      // try (142 -> 157): 157 a/Pl
   }

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Oj.bb J
      // 003: ldc2_w 81929696442750
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 123238332615097
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 19334953146316
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 55976884995912
      // 01b: lxor
      // 01c: lstore 8
      // 01e: pop2
      // 01f: ldc2_w -6776764726324389272
      // 022: lload 2
      // 023: invokedynamic Ý (JJ)[La/AY; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: aload 0
      // 029: getfield a/Oj.Pp La/MW;
      // 02c: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 02f: checkcast a/Kb
      // 032: astore 15
      // 034: astore 14
      // 036: aload 0
      // 037: getfield a/Oj.Ps La/Po;
      // 03a: astore 16
      // 03c: aload 0
      // 03d: getfield a/Oj.PR La/a1;
      // 040: astore 17
      // 042: aload 15
      // 044: aload 14
      // 046: ifnull 069
      // 049: ifnonnull 067
      // 04c: goto 059
      // 04f: ldc2_w -6776546351521326912
      // 052: lload 2
      // 053: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: aconst_null
      // 05a: goto 06c
      // 05d: ldc2_w -6776546351521326912
      // 060: lload 2
      // 061: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: aload 15
      // 069: invokevirtual a/Kb.B ()La/sh;
      // 06c: astore 18
      // 06e: aload 15
      // 070: ifnull 141
      // 073: aload 16
      // 075: ifnull 141
      // 078: goto 085
      // 07b: ldc2_w -6776546351521326912
      // 07e: lload 2
      // 07f: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: aload 17
      // 087: ifnull 141
      // 08a: goto 097
      // 08d: ldc2_w -6776546351521326912
      // 090: lload 2
      // 091: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 18
      // 099: ifnull 141
      // 09c: goto 0a9
      // 09f: ldc2_w -6776546351521326912
      // 0a2: lload 2
      // 0a3: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 0
      // 0aa: aload 14
      // 0ac: ifnull 0dd
      // 0af: goto 0bc
      // 0b2: ldc2_w -6776546351521326912
      // 0b5: lload 2
      // 0b6: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: invokevirtual a/Oj.O ()La/ZE;
      // 0bf: ifnull 141
      // 0c2: goto 0cf
      // 0c5: ldc2_w -6776546351521326912
      // 0c8: lload 2
      // 0c9: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 0
      // 0d0: goto 0dd
      // 0d3: ldc2_w -6776546351521326912
      // 0d6: lload 2
      // 0d7: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: aload 14
      // 0df: ifnull 103
      // 0e2: getfield a/Oj.Pq La/RN;
      // 0e5: ifnull 141
      // 0e8: goto 0f5
      // 0eb: ldc2_w -6776546351521326912
      // 0ee: lload 2
      // 0ef: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 0
      // 0f6: goto 103
      // 0f9: ldc2_w -6776546351521326912
      // 0fc: lload 2
      // 0fd: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: aload 14
      // 105: ifnull 129
      // 108: getfield a/Oj.Pj La/wz;
      // 10b: ifnull 141
      // 10e: goto 11b
      // 111: ldc2_w -6776546351521326912
      // 114: lload 2
      // 115: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: aload 0
      // 11c: goto 129
      // 11f: ldc2_w -6776546351521326912
      // 122: lload 2
      // 123: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: aload 14
      // 12b: ifnull 163
      // 12e: getfield a/Oj.Pl La/CPU;
      // 131: ifnonnull 14c
      // 134: goto 141
      // 137: ldc2_w -6776546351521326912
      // 13a: lload 2
      // 13b: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: return
      // 142: ldc2_w -6776546351521326912
      // 145: lload 2
      // 146: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: aload 0
      // 14d: getfield a/Oj.Pq La/RN;
      // 150: aload 15
      // 152: invokevirtual a/RN.z (La/Kb;)V
      // 155: aload 0
      // 156: getfield a/Oj.Pj La/wz;
      // 159: aload 18
      // 15b: aload 0
      // 15c: getfield a/Oj.Pq La/RN;
      // 15f: invokevirtual a/wz.D (La/sh;La/RN;)V
      // 162: aload 0
      // 163: getfield a/Oj.Pl La/CPU;
      // 166: aload 18
      // 168: aload 15
      // 16a: lload 6
      // 16c: bipush 3
      // 16d: anewarray 339
      // 170: dup_x2
      // 171: dup_x2
      // 172: pop
      // 173: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 176: bipush 2
      // 177: swap
      // 178: aastore
      // 179: dup_x1
      // 17a: swap
      // 17b: bipush 1
      // 17c: swap
      // 17d: aastore
      // 17e: dup_x1
      // 17f: swap
      // 180: bipush 0
      // 181: swap
      // 182: aastore
      // 183: invokevirtual a/CPU.d ([Ljava/lang/Object;)Z
      // 186: dup
      // 187: istore 26
      // 189: aload 14
      // 18b: ifnull 1d2
      // 18e: ifne 1b5
      // 191: goto 19e
      // 194: ldc2_w -6776546351521326912
      // 197: lload 2
      // 198: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: iload 26
      // 1a0: sipush 2468
      // 1a3: ldc2_w 9045217428634554669
      // 1a6: lload 2
      // 1a7: lxor
      // 1a8: invokedynamic u (IJ)I bsm=a/Oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: ixor
      // 1ae: istore 27
      // 1b0: aload 14
      // 1b2: ifnonnull 3c7
      // 1b5: iload 26
      // 1b7: sipush 17324
      // 1ba: ldc2_w 3784055930314169134
      // 1bd: lload 2
      // 1be: lxor
      // 1bf: invokedynamic u (IJ)I bsm=a/Oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: ixor
      // 1c5: goto 1d2
      // 1c8: ldc2_w -6776546351521326912
      // 1cb: lload 2
      // 1cc: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: istore 27
      // 1d4: aload 14
      // 1d6: ifnonnull 3c7
      // 1d9: aload 0
      // 1da: getfield a/Oj.XF La/M8;
      // 1dd: invokevirtual a/M8.U ()Z
      // 1e0: aload 14
      // 1e2: ifnull 22c
      // 1e5: goto 1f2
      // 1e8: ldc2_w -6776546351521326912
      // 1eb: lload 2
      // 1ec: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: athrow
      // 1f2: dup
      // 1f3: istore 26
      // 1f5: ifne 20f
      // 1f8: iload 26
      // 1fa: sipush 16243
      // 1fd: ldc2_w 8602144349094963186
      // 200: lload 2
      // 201: lxor
      // 202: invokedynamic u (IJ)I bsm=a/Oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: ixor
      // 208: istore 27
      // 20a: aload 14
      // 20c: ifnonnull 3c7
      // 20f: iload 26
      // 211: sipush 12053
      // 214: ldc2_w 6573790973045405597
      // 217: lload 2
      // 218: lxor
      // 219: invokedynamic u (IJ)I bsm=a/Oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: ixor
      // 21f: goto 22c
      // 222: ldc2_w -6776546351521326912
      // 225: lload 2
      // 226: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: athrow
      // 22c: istore 27
      // 22e: aload 14
      // 230: ifnonnull 3c7
      // 233: aload 0
      // 234: getfield a/Oj.P5 La/C05;
      // 237: invokevirtual a/C05.C ()V
      // 23a: aload 0
      // 23b: invokevirtual a/Oj.c ()F
      // 23e: fstore 19
      // 240: aload 16
      // 242: getstatic a/Oj.Ph La/IO;
      // 245: invokevirtual a/Po.A (La/IO;)La/pD;
      // 248: astore 20
      // 24a: aload 0
      // 24b: getfield a/Oj.Pg La/ge;
      // 24e: aload 1
      // 24f: aload 16
      // 251: aload 0
      // 252: getfield a/Oj.Pq La/RN;
      // 255: aload 0
      // 256: invokevirtual a/Oj.R ()F
      // 259: aload 0
      // 25a: invokevirtual a/Oj.T ()F
      // 25d: aload 0
      // 25e: invokevirtual a/Oj.U ()F
      // 261: ldc_w 3.0
      // 264: ldc_w 8.0
      // 267: fload 19
      // 269: fmul
      // 26a: fadd
      // 26b: invokevirtual a/ge.v (La/KN;La/Po;La/RN;FFFF)V
      // 26e: aload 0
      // 26f: getfield a/Oj.XF La/M8;
      // 272: invokevirtual a/M8.U ()Z
      // 275: ifeq 288
      // 278: ldc_w 202.66666
      // 27b: goto 28b
      // 27e: ldc2_w -6776546351521326912
      // 281: lload 2
      // 282: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: athrow
      // 288: ldc_w 141.33333
      // 28b: ldc 0.7
      // 28d: fdiv
      // 28e: fstore 21
      // 290: aload 0
      // 291: getfield a/Oj.Pr [La/sQ;
      // 294: bipush 0
      // 295: aaload
      // 296: aload 18
      // 298: invokevirtual a/sh.tK ()Ljava/lang/String;
      // 29b: aload 17
      // 29d: invokevirtual a/sQ.E (Ljava/lang/String;La/a1;)La/gP;
      // 2a0: invokestatic a/sQ.n (La/gP;)F
      // 2a3: fstore 22
      // 2a5: aload 0
      // 2a6: fload 22
      // 2a8: invokevirtual a/Oj.L (F)F
      // 2ab: fstore 23
      // 2ad: aload 16
      // 2af: aload 20
      // 2b1: invokevirtual a/Po.q (La/pD;)La/Is;
      // 2b4: astore 24
      // 2b6: bipush 0
      // 2b7: istore 25
      // 2b9: iload 25
      // 2bb: aload 0
      // 2bc: getfield a/Oj.Pj La/wz;
      // 2bf: invokevirtual a/wz.I ()I
      // 2c2: if_icmpge 32c
      // 2c5: aload 1
      // 2c6: aload 0
      // 2c7: getfield a/Oj.Pj La/wz;
      // 2ca: iload 25
      // 2cc: invokevirtual a/wz.U (I)F
      // 2cf: fconst_0
      // 2d0: fconst_1
      // 2d1: invokestatic java/lang/Math.clamp (FFF)F
      // 2d4: aload 0
      // 2d5: getfield a/Oj.Pj La/wz;
      // 2d8: iload 25
      // 2da: invokevirtual a/wz.T (I)F
      // 2dd: invokeinterface a/KN.l (FF)V 3
      // 2e2: aload 14
      // 2e4: aload 1
      // 2e5: aload 0
      // 2e6: getfield a/Oj.Pr [La/sQ;
      // 2e9: iload 25
      // 2eb: aaload
      // 2ec: aload 0
      // 2ed: getfield a/Oj.Pj La/wz;
      // 2f0: iload 25
      // 2f2: invokevirtual a/wz.Z (I)La/sh;
      // 2f5: invokevirtual a/sh.tK ()Ljava/lang/String;
      // 2f8: aload 17
      // 2fa: invokevirtual a/sQ.E (Ljava/lang/String;La/a1;)La/gP;
      // 2fd: aload 0
      // 2fe: invokevirtual a/Oj.I ()F
      // 301: fload 23
      // 303: aload 24
      // 305: fload 21
      // 307: ldc 0.3
      // 309: ldc 0.7
      // 30b: invokestatic a/sQ.j (La/KN;La/gP;FFLa/Is;FFF)V
      // 30e: aload 1
      // 30f: invokeinterface a/KN.p ()V 1
      // 314: ifnull 374
      // 317: iinc 25 1
      // 31a: aload 14
      // 31c: ifnonnull 2b9
      // 31f: goto 32c
      // 322: ldc2_w -6776546351521326912
      // 325: lload 2
      // 326: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: athrow
      // 32c: aload 0
      // 32d: aload 1
      // 32e: aload 14
      // 330: ifnull 38a
      // 333: aload 16
      // 335: aload 15
      // 337: fload 23
      // 339: fload 22
      // 33b: fconst_2
      // 33c: fdiv
      // 33d: fadd
      // 33e: lload 4
      // 340: bipush 5
      // 341: anewarray 339
      // 344: dup_x2
      // 345: dup_x2
      // 346: pop
      // 347: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34a: bipush 4
      // 34b: swap
      // 34c: aastore
      // 34d: dup_x1
      // 34e: swap
      // 34f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 352: bipush 3
      // 353: swap
      // 354: aastore
      // 355: dup_x1
      // 356: swap
      // 357: bipush 2
      // 358: swap
      // 359: aastore
      // 35a: dup_x1
      // 35b: swap
      // 35c: bipush 1
      // 35d: swap
      // 35e: aastore
      // 35f: dup_x1
      // 360: swap
      // 361: bipush 0
      // 362: swap
      // 363: aastore
      // 364: invokevirtual a/Oj.a ([Ljava/lang/Object;)V
      // 367: goto 374
      // 36a: ldc2_w -6776546351521326912
      // 36d: lload 2
      // 36e: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 373: athrow
      // 374: fload 19
      // 376: fconst_0
      // 377: fcmpl
      // 378: ifle 3c6
      // 37b: aload 0
      // 37c: aload 1
      // 37d: goto 38a
      // 380: ldc2_w -6776546351521326912
      // 383: lload 2
      // 384: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 389: athrow
      // 38a: aload 16
      // 38c: aload 15
      // 38e: aload 20
      // 390: astore 10
      // 392: astore 11
      // 394: astore 12
      // 396: astore 13
      // 398: lload 8
      // 39a: aload 13
      // 39c: aload 12
      // 39e: aload 11
      // 3a0: aload 10
      // 3a2: bipush 5
      // 3a3: anewarray 339
      // 3a6: dup_x1
      // 3a7: swap
      // 3a8: bipush 4
      // 3a9: swap
      // 3aa: aastore
      // 3ab: dup_x1
      // 3ac: swap
      // 3ad: bipush 3
      // 3ae: swap
      // 3af: aastore
      // 3b0: dup_x1
      // 3b1: swap
      // 3b2: bipush 2
      // 3b3: swap
      // 3b4: aastore
      // 3b5: dup_x1
      // 3b6: swap
      // 3b7: bipush 1
      // 3b8: swap
      // 3b9: aastore
      // 3ba: dup_x2
      // 3bb: dup_x2
      // 3bc: pop
      // 3bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c0: bipush 0
      // 3c1: swap
      // 3c2: aastore
      // 3c3: invokevirtual a/Oj.E ([Ljava/lang/Object;)V
      // 3c6: return
      // 3c7: iload 27
      // 3c9: iload 26
      // 3cb: ixor
      // 3cc: sipush 16243
      // 3cf: ldc2_w 8602144349094963186
      // 3d2: lload 2
      // 3d3: lxor
      // 3d4: invokedynamic u (IJ)I bsm=a/Oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d9: ixor
      // 3da: tableswitch 30 0 3 -423 -416 -423 -513
      // 3f8: aconst_null
      // 3f9: athrow
      // try (33 -> 37): 38 a/Pl
      // try (36 -> 44): 44 a/Pl
      // try (51 -> 55): 56 a/Pl
      // try (53 -> 62): 63 a/Pl
      // try (60 -> 69): 70 a/Pl
      // try (67 -> 77): 78 a/Pl
      // try (74 -> 84): 85 a/Pl
      // try (82 -> 90): 91 a/Pl
      // try (95 -> 99): 100 a/Pl
      // try (97 -> 105): 106 a/Pl
      // try (110 -> 114): 115 a/Pl
      // try (112 -> 120): 121 a/Pl
      // try (125 -> 129): 130 a/Pl
      // try (127 -> 135): 135 a/Pl
      // try (176 -> 179): 180 a/Pl
      // try (192 -> 201): 202 a/Pl
      // try (207 -> 214): 215 a/Pl
      // try (230 -> 239): 240 a/Pl
      // try (257 -> 281): 281 a/Pl
      // try (314 -> 354): 355 a/Pl
      // try (359 -> 402): 403 a/Pl
      // try (407 -> 413): 414 a/Pl
   }

   private void a(Object[] param1) {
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
      // 004: checkcast a/Kb
      // 007: astore 4
      // 009: dup
      // 00a: bipush 4
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 5
      // 014: dup
      // 015: bipush 3
      // 016: aaload
      // 017: checkcast java/lang/Float
      // 01a: invokevirtual java/lang/Float.floatValue ()F
      // 01d: fstore 7
      // 01f: dup
      // 020: bipush 0
      // 021: aaload
      // 022: checkcast a/KN
      // 025: astore 2
      // 026: pop
      // 027: getstatic a/Oj.bb J
      // 02a: lload 5
      // 02c: lxor
      // 02d: lstore 5
      // 02f: ldc2_w 3514585286927715162
      // 032: lload 5
      // 034: invokedynamic Ý (JJ)[La/AY; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: astore 8
      // 03b: aload 8
      // 03d: aload 4
      // 03f: aload 0
      // 040: getfield a/Oj.PB [F
      // 043: invokevirtual a/Kb.o ([F)V
      // 046: ifnull 0a9
      // 049: aload 0
      // 04a: lconst_0
      // 04b: lload 5
      // 04d: lcmp
      // 04e: ifge 093
      // 051: getfield a/Oj.PH La/pD;
      // 054: ifnull 092
      // 057: goto 065
      // 05a: ldc2_w 3514661689171085810
      // 05d: lload 5
      // 05f: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 0
      // 066: aload 8
      // 068: ifnull 0b6
      // 06b: goto 079
      // 06e: ldc2_w 3514661689171085810
      // 071: lload 5
      // 073: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: getfield a/Oj.P7 Ljava/lang/Object;
      // 07c: aload 4
      // 07e: invokevirtual a/Kb.H ()La/ss;
      // 081: if_acmpeq 0b5
      // 084: goto 092
      // 087: ldc2_w 3514661689171085810
      // 08a: lload 5
      // 08c: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 0
      // 093: aload 4
      // 095: invokevirtual a/Kb.H ()La/ss;
      // 098: putfield a/Oj.P7 Ljava/lang/Object;
      // 09b: goto 0a9
      // 09e: ldc2_w 3514661689171085810
      // 0a1: lload 5
      // 0a3: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 0
      // 0aa: aload 4
      // 0ac: invokevirtual a/Kb.H ()La/ss;
      // 0af: invokestatic a/zb.O (La/ss;)La/pD;
      // 0b2: putfield a/Oj.PH La/pD;
      // 0b5: aload 0
      // 0b6: getfield a/Oj.PV F
      // 0b9: ldc 18.666668
      // 0bb: aload 0
      // 0bc: invokevirtual a/Oj.E ()F
      // 0bf: fmul
      // 0c0: fsub
      // 0c1: ldc 10.0
      // 0c3: fsub
      // 0c4: fstore 9
      // 0c6: fload 9
      // 0c8: ldc_w 280.0
      // 0cb: fload 9
      // 0cd: fsub
      // 0ce: aload 0
      // 0cf: invokevirtual a/Oj.c ()F
      // 0d2: fmul
      // 0d3: fadd
      // 0d4: fstore 10
      // 0d6: aload 1
      // 0d7: bipush 1
      // 0d8: aaload
      // 0d9: checkcast a/Po
      // 0dc: aload 0
      // 0dd: getfield a/Oj.PH La/pD;
      // 0e0: invokevirtual a/Po.q (La/pD;)La/Is;
      // 0e3: astore 11
      // 0e5: aload 2
      // 0e6: fconst_1
      // 0e7: invokeinterface a/KN.Z (F)V 2
      // 0ec: bipush 0
      // 0ed: istore 12
      // 0ef: iload 12
      // 0f1: aload 0
      // 0f2: getfield a/Oj.PB [F
      // 0f5: arraylength
      // 0f6: if_icmpge 14e
      // 0f9: ldc_w 12.0
      // 0fc: aload 0
      // 0fd: getfield a/Oj.PB [F
      // 100: iload 12
      // 102: faload
      // 103: fmul
      // 104: fstore 13
      // 106: lload 5
      // 108: lconst_1
      // 109: lcmp
      // 10a: iflt 131
      // 10d: aload 8
      // 10f: ifnull 156
      // 112: aload 2
      // 113: fload 10
      // 115: iload 12
      // 117: i2f
      // 118: ldc_w 3.3333335
      // 11b: fmul
      // 11c: fadd
      // 11d: fload 7
      // 11f: fload 13
      // 121: fconst_2
      // 122: fdiv
      // 123: fsub
      // 124: fconst_2
      // 125: fload 13
      // 127: getstatic a/Oj.PI La/G4;
      // 12a: aload 11
      // 12c: invokeinterface a/KN.R (FFFFLa/G4;La/Is;)V 7
      // 131: aload 8
      // 133: iinc 12 1
      // 136: ifnonnull 0ef
      // 139: lconst_1
      // 13a: lload 5
      // 13c: lcmp
      // 13d: ifgt 10d
      // 140: goto 14e
      // 143: ldc2_w 3514661689171085810
      // 146: lload 5
      // 148: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: aload 2
      // 14f: ldc 1.5
      // 151: invokeinterface a/KN.Z (F)V 2
      // 156: return
      // try (32 -> 45): 46 a/Pl
      // try (38 -> 53): 54 a/Pl
      // try (50 -> 62): 63 a/Pl
      // try (58 -> 71): 72 a/Pl
      // try (129 -> 151): 156 a/Pl
   }

   private void E(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast a/pD
      // 007: astore 5
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 6
      // 014: dup
      // 015: bipush 1
      // 016: aaload
      // 017: checkcast a/KN
      // 01a: astore 2
      // 01b: dup
      // 01c: bipush 2
      // 01d: aaload
      // 01e: checkcast a/Po
      // 021: astore 3
      // 022: dup
      // 023: bipush 3
      // 024: aaload
      // 025: checkcast a/Kb
      // 028: astore 4
      // 02a: pop
      // 02b: getstatic a/Oj.bb J
      // 02e: lload 6
      // 030: lxor
      // 031: lstore 6
      // 033: lload 6
      // 035: dup2
      // 036: ldc2_w 99664689961450
      // 039: lxor
      // 03a: lstore 8
      // 03c: dup2
      // 03d: ldc2_w 48442073686404
      // 040: lxor
      // 041: lstore 10
      // 043: dup2
      // 044: ldc2_w 35360725583582
      // 047: lxor
      // 048: lstore 12
      // 04a: dup2
      // 04b: ldc2_w 91571077309183
      // 04e: lxor
      // 04f: lstore 14
      // 051: dup2
      // 052: ldc2_w 139995956893337
      // 055: lxor
      // 056: lstore 16
      // 058: pop2
      // 059: ldc2_w 9094758098772772267
      // 05c: lload 6
      // 05e: invokedynamic Ý (JJ)[La/AY; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: aload 0
      // 064: getfield a/Oj.PR La/a1;
      // 067: astore 19
      // 069: astore 18
      // 06b: aload 0
      // 06c: getfield a/Oj.PG La/a1;
      // 06f: astore 20
      // 071: aload 0
      // 072: getfield a/Oj.PJ La/a1;
      // 075: astore 21
      // 077: aload 0
      // 078: invokevirtual a/Oj.q ()La/f;
      // 07b: astore 22
      // 07d: aload 19
      // 07f: aload 18
      // 081: ifnull 097
      // 084: ifnull 17c
      // 087: goto 095
      // 08a: ldc2_w 9094971978890528515
      // 08d: lload 6
      // 08f: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 20
      // 097: aload 18
      // 099: ifnull 0af
      // 09c: ifnull 17c
      // 09f: goto 0ad
      // 0a2: ldc2_w 9094971978890528515
      // 0a5: lload 6
      // 0a7: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: aload 21
      // 0af: ifnull 17c
      // 0b2: aload 22
      // 0b4: ifnull 17c
      // 0b7: goto 0c5
      // 0ba: ldc2_w 9094971978890528515
      // 0bd: lload 6
      // 0bf: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 0
      // 0c6: lload 6
      // 0c8: lconst_1
      // 0c9: lcmp
      // 0ca: ifle 103
      // 0cd: aload 18
      // 0cf: ifnull 103
      // 0d2: goto 0e0
      // 0d5: ldc2_w 9094971978890528515
      // 0d8: lload 6
      // 0da: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: getfield a/Oj.Pj La/wz;
      // 0e3: ifnull 17c
      // 0e6: goto 0f4
      // 0e9: ldc2_w 9094971978890528515
      // 0ec: lload 6
      // 0ee: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 0
      // 0f5: goto 103
      // 0f8: ldc2_w 9094971978890528515
      // 0fb: lload 6
      // 0fd: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: aload 18
      // 105: ldc2_w -7051292414563232877
      // 108: lload 6
      // 10a: lcmp
      // 10b: ifge 136
      // 10e: ifnull 134
      // 111: getfield a/Oj.Pe La/tT;
      // 114: ifnull 17c
      // 117: goto 125
      // 11a: ldc2_w 9094971978890528515
      // 11d: lload 6
      // 11f: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: aload 0
      // 126: goto 134
      // 129: ldc2_w 9094971978890528515
      // 12c: lload 6
      // 12e: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: aload 18
      // 136: lconst_1
      // 137: lload 6
      // 139: lcmp
      // 13a: ifge 165
      // 13d: ifnull 163
      // 140: getfield a/Oj.PA La/Ha;
      // 143: ifnull 17c
      // 146: goto 154
      // 149: ldc2_w 9094971978890528515
      // 14c: lload 6
      // 14e: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: aload 0
      // 155: goto 163
      // 158: ldc2_w 9094971978890528515
      // 15b: lload 6
      // 15d: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: aload 18
      // 165: ifnull 189
      // 168: getfield a/Oj.Pl La/CPU;
      // 16b: ifnonnull 188
      // 16e: goto 17c
      // 171: ldc2_w 9094971978890528515
      // 174: lload 6
      // 176: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: return
      // 17d: ldc2_w 9094971978890528515
      // 180: lload 6
      // 182: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: aload 0
      // 189: invokevirtual a/Oj.c ()F
      // 18c: fstore 23
      // 18e: bipush 0
      // 18f: istore 24
      // 191: iload 24
      // 193: aload 0
      // 194: getfield a/Oj.Pj La/wz;
      // 197: invokevirtual a/wz.I ()I
      // 19a: if_icmpge 27a
      // 19d: aload 0
      // 19e: aload 18
      // 1a0: lload 6
      // 1a2: lconst_0
      // 1a3: lcmp
      // 1a4: iflt 28a
      // 1a7: ifnull 27b
      // 1aa: getfield a/Oj.PX [La/sQ;
      // 1ad: iload 24
      // 1af: aaload
      // 1b0: aload 0
      // 1b1: getfield a/Oj.Pj La/wz;
      // 1b4: iload 24
      // 1b6: invokevirtual a/wz.Z (I)La/sh;
      // 1b9: invokevirtual a/sh.t0 ()Ljava/lang/String;
      // 1bc: aload 20
      // 1be: invokevirtual a/sQ.E (Ljava/lang/String;La/a1;)La/gP;
      // 1c1: astore 25
      // 1c3: lload 6
      // 1c5: aload 3
      // 1c6: aload 5
      // 1c8: ldc 0.7
      // 1ca: fload 23
      // 1cc: fmul
      // 1cd: aload 0
      // 1ce: getfield a/Oj.Pj La/wz;
      // 1d1: iload 24
      // 1d3: invokevirtual a/wz.U (I)F
      // 1d6: fconst_0
      // 1d7: fconst_1
      // 1d8: invokestatic java/lang/Math.clamp (FFF)F
      // 1db: fmul
      // 1dc: f2d
      // 1dd: invokeinterface a/pD.c (D)La/pD; 3
      // 1e2: invokevirtual a/Po.q (La/pD;)La/Is;
      // 1e5: astore 26
      // 1e7: ldc2_w 7569126029938830537
      // 1ea: lcmp
      // 1eb: ifge 203
      // 1ee: aload 2
      // 1ef: aload 18
      // 1f1: ifnull 25d
      // 1f4: fconst_1
      // 1f5: aload 0
      // 1f6: getfield a/Oj.Pj La/wz;
      // 1f9: iload 24
      // 1fb: invokevirtual a/wz.T (I)F
      // 1fe: invokeinterface a/KN.l (FF)V 3
      // 203: aload 25
      // 205: invokevirtual a/gP.o ()F
      // 208: ldc 260.0
      // 20a: fcmpl
      // 20b: ifle 24e
      // 20e: goto 21c
      // 211: ldc2_w 9094971978890528515
      // 214: lload 6
      // 216: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: athrow
      // 21c: aload 2
      // 21d: aload 25
      // 21f: aload 0
      // 220: invokevirtual a/Oj.V ()F
      // 223: aload 0
      // 224: invokevirtual a/Oj.f ()F
      // 227: aload 26
      // 229: ldc 260.0
      // 22b: ldc 0.3
      // 22d: ldc 0.7
      // 22f: invokestatic a/sQ.j (La/KN;La/gP;FFLa/Is;FFF)V
      // 232: ldc2_w 7755958728986810996
      // 235: lload 6
      // 237: lcmp
      // 238: ifle 272
      // 23b: aload 18
      // 23d: ifnonnull 26c
      // 240: goto 24e
      // 243: ldc2_w 9094971978890528515
      // 246: lload 6
      // 248: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: athrow
      // 24e: aload 2
      // 24f: goto 25d
      // 252: ldc2_w 9094971978890528515
      // 255: lload 6
      // 257: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: athrow
      // 25d: aload 25
      // 25f: aload 0
      // 260: invokevirtual a/Oj.V ()F
      // 263: aload 0
      // 264: invokevirtual a/Oj.f ()F
      // 267: aload 26
      // 269: invokestatic a/sQ.g (La/KN;La/gP;FFLa/Is;)V
      // 26c: aload 2
      // 26d: invokeinterface a/KN.p ()V 1
      // 272: aload 18
      // 274: iinc 24 1
      // 277: ifnonnull 191
      // 27a: aload 0
      // 27b: lload 8
      // 27d: bipush 1
      // 27e: anewarray 339
      // 281: dup_x2
      // 282: dup_x2
      // 283: pop
      // 284: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 287: bipush 0
      // 288: swap
      // 289: aastore
      // 28a: invokevirtual a/Oj.C ([Ljava/lang/Object;)F
      // 28d: fstore 24
      // 28f: aload 0
      // 290: getfield a/Oj.PA La/Ha;
      // 293: aload 0
      // 294: getfield a/Oj.Pf F
      // 297: aload 0
      // 298: getfield a/Oj.Py F
      // 29b: aload 0
      // 29c: invokevirtual a/Oj.Q ()I
      // 29f: lconst_0
      // 2a0: lload 6
      // 2a2: lcmp
      // 2a3: ifgt 2b2
      // 2a6: aload 18
      // 2a8: ifnull 2d2
      // 2ab: getstatic a/CD.y La/CD;
      // 2ae: invokevirtual a/CD.Y ()I
      // 2b1: iand
      // 2b2: ifeq 2d5
      // 2b5: goto 2c3
      // 2b8: ldc2_w 9094971978890528515
      // 2bb: lload 6
      // 2bd: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: athrow
      // 2c3: bipush 1
      // 2c4: goto 2d2
      // 2c7: ldc2_w 9094971978890528515
      // 2ca: lload 6
      // 2cc: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: athrow
      // 2d2: goto 2d6
      // 2d5: bipush 0
      // 2d6: aload 0
      // 2d7: getfield a/Oj.Pd Z
      // 2da: fload 24
      // 2dc: aload 4
      // 2de: invokevirtual a/Kb.h ()Z
      // 2e1: lload 12
      // 2e3: dup2_x1
      // 2e4: pop2
      // 2e5: aload 0
      // 2e6: getfield a/Oj.Pl La/CPU;
      // 2e9: bipush 0
      // 2ea: anewarray 339
      // 2ed: invokevirtual a/CPU.F ([Ljava/lang/Object;)Z
      // 2f0: bipush 8
      // 2f2: anewarray 339
      // 2f5: dup_x1
      // 2f6: swap
      // 2f7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2fa: bipush 7
      // 2fc: swap
      // 2fd: aastore
      // 2fe: dup_x1
      // 2ff: swap
      // 300: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 303: bipush 6
      // 305: swap
      // 306: aastore
      // 307: dup_x2
      // 308: dup_x2
      // 309: pop
      // 30a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30d: bipush 5
      // 30e: swap
      // 30f: aastore
      // 310: dup_x1
      // 311: swap
      // 312: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 315: bipush 4
      // 316: swap
      // 317: aastore
      // 318: dup_x1
      // 319: swap
      // 31a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 31d: bipush 3
      // 31e: swap
      // 31f: aastore
      // 320: dup_x1
      // 321: swap
      // 322: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 325: bipush 2
      // 326: swap
      // 327: aastore
      // 328: dup_x1
      // 329: swap
      // 32a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 32d: bipush 1
      // 32e: swap
      // 32f: aastore
      // 330: dup_x1
      // 331: swap
      // 332: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 335: bipush 0
      // 336: swap
      // 337: aastore
      // 338: invokevirtual a/Ha.T ([Ljava/lang/Object;)V
      // 33b: aload 0
      // 33c: getfield a/Oj.P5 La/C05;
      // 33f: aload 4
      // 341: invokevirtual a/C05.n (La/VU;)J
      // 344: lstore 25
      // 346: aload 0
      // 347: getfield a/Oj.Pe La/tT;
      // 34a: lload 25
      // 34c: aload 4
      // 34e: invokevirtual a/Kb.q ()J
      // 351: aload 0
      // 352: getfield a/Oj.P5 La/C05;
      // 355: invokevirtual a/C05.f ()Z
      // 358: invokevirtual a/tT.n (JJZ)V
      // 35b: aload 0
      // 35c: getfield a/Oj.Pe La/tT;
      // 35f: ldc 6.0
      // 361: invokevirtual a/tT.C (F)F
      // 364: fstore 27
      // 366: ldc 90.0
      // 368: ldc 6.0
      // 36a: fload 27
      // 36c: fsub
      // 36d: fconst_2
      // 36e: fdiv
      // 36f: fadd
      // 370: fstore 28
      // 372: aload 2
      // 373: ldc 54.0
      // 375: fload 28
      // 377: ldc 220.0
      // 379: fload 27
      // 37b: getstatic a/Oj.P6 La/G4;
      // 37e: aload 3
      // 37f: aload 5
      // 381: ldc_w 63.75
      // 384: fload 23
      // 386: fmul
      // 387: f2d
      // 388: invokeinterface a/pD.B (D)La/pD; 3
      // 38d: invokevirtual a/Po.q (La/pD;)La/Is;
      // 390: invokeinterface a/KN.R (FFFFLa/G4;La/Is;)V 7
      // 395: aload 2
      // 396: ldc 54.0
      // 398: fload 28
      // 39a: ldc 220.0
      // 39c: aload 0
      // 39d: getfield a/Oj.Pe La/tT;
      // 3a0: invokevirtual a/tT.C ()F
      // 3a3: fmul
      // 3a4: fload 27
      // 3a6: getstatic a/Oj.P6 La/G4;
      // 3a9: aload 3
      // 3aa: aload 5
      // 3ac: ldc_w 150.0
      // 3af: fload 23
      // 3b1: fmul
      // 3b2: f2d
      // 3b3: invokeinterface a/pD.B (D)La/pD; 3
      // 3b8: invokevirtual a/Po.q (La/pD;)La/Is;
      // 3bb: invokeinterface a/KN.R (FFFFLa/G4;La/Is;)V 7
      // 3c0: aload 0
      // 3c1: getfield a/Oj.Po La/sQ;
      // 3c4: lload 25
      // 3c6: sipush 14526
      // 3c9: ldc2_w 5257627125223261363
      // 3cc: lload 6
      // 3ce: lxor
      // 3cf: invokedynamic a (IJ)J bsm=a/Oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d4: ldiv
      // 3d5: aload 21
      // 3d7: invokevirtual a/sQ.K (JLa/a1;)La/gP;
      // 3da: astore 29
      // 3dc: aload 0
      // 3dd: getfield a/Oj.PP La/sQ;
      // 3e0: aload 0
      // 3e1: lconst_0
      // 3e2: aload 4
      // 3e4: invokevirtual a/Kb.q ()J
      // 3e7: sipush 14526
      // 3ea: ldc2_w 5257627125223261363
      // 3ed: lload 6
      // 3ef: lxor
      // 3f0: invokedynamic a (IJ)J bsm=a/Oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: ldiv
      // 3f6: lload 25
      // 3f8: sipush 14526
      // 3fb: ldc2_w 5257627125223261363
      // 3fe: lload 6
      // 400: lxor
      // 401: invokedynamic a (IJ)J bsm=a/Oj.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 406: ldiv
      // 407: lsub
      // 408: invokestatic java/lang/Math.max (JJ)J
      // 40b: lload 10
      // 40d: bipush 2
      // 40e: anewarray 339
      // 411: dup_x2
      // 412: dup_x2
      // 413: pop
      // 414: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 417: bipush 1
      // 418: swap
      // 419: aastore
      // 41a: dup_x2
      // 41b: dup_x2
      // 41c: pop
      // 41d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 420: bipush 0
      // 421: swap
      // 422: aastore
      // 423: invokevirtual a/Oj.O ([Ljava/lang/Object;)Ljava/lang/String;
      // 426: aload 21
      // 428: invokevirtual a/sQ.E (Ljava/lang/String;La/a1;)La/gP;
      // 42b: astore 30
      // 42d: aload 3
      // 42e: aload 5
      // 430: ldc_w 0.5
      // 433: fload 23
      // 435: fmul
      // 436: f2d
      // 437: invokeinterface a/pD.c (D)La/pD; 3
      // 43c: invokevirtual a/Po.q (La/pD;)La/Is;
      // 43f: astore 31
      // 441: aload 2
      // 442: aload 29
      // 444: ldc 54.0
      // 446: aload 29
      // 448: invokevirtual a/gP.o ()F
      // 44b: fsub
      // 44c: ldc 6.0
      // 44e: fsub
      // 44f: ldc_w 88.5
      // 452: aload 31
      // 454: invokestatic a/sQ.g (La/KN;La/gP;FFLa/Is;)V
      // 457: aload 2
      // 458: aload 30
      // 45a: ldc_w 280.0
      // 45d: ldc_w 88.5
      // 460: aload 31
      // 462: invokestatic a/sQ.g (La/KN;La/gP;FFLa/Is;)V
      // 465: aload 0
      // 466: getfield a/Oj.Pl La/CPU;
      // 469: aload 2
      // 46a: lload 14
      // 46c: aload 3
      // 46d: aload 4
      // 46f: aload 5
      // 471: aload 19
      // 473: fload 23
      // 475: bipush 7
      // 477: anewarray 339
      // 47a: dup_x1
      // 47b: swap
      // 47c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 47f: bipush 6
      // 481: swap
      // 482: aastore
      // 483: dup_x1
      // 484: swap
      // 485: bipush 5
      // 486: swap
      // 487: aastore
      // 488: dup_x1
      // 489: swap
      // 48a: bipush 4
      // 48b: swap
      // 48c: aastore
      // 48d: dup_x1
      // 48e: swap
      // 48f: bipush 3
      // 490: swap
      // 491: aastore
      // 492: dup_x1
      // 493: swap
      // 494: bipush 2
      // 495: swap
      // 496: aastore
      // 497: dup_x2
      // 498: dup_x2
      // 499: pop
      // 49a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 49d: bipush 1
      // 49e: swap
      // 49f: aastore
      // 4a0: dup_x1
      // 4a1: swap
      // 4a2: bipush 0
      // 4a3: swap
      // 4a4: aastore
      // 4a5: invokevirtual a/CPU.l ([Ljava/lang/Object;)V
      // 4a8: aload 0
      // 4a9: getfield a/Oj.PA La/Ha;
      // 4ac: aload 2
      // 4ad: aload 3
      // 4ae: aload 22
      // 4b0: invokevirtual a/f.L ()La/vZ;
      // 4b3: aload 5
      // 4b5: fload 23
      // 4b7: fload 24
      // 4b9: aload 4
      // 4bb: invokevirtual a/Kb.C ()I
      // 4be: lload 16
      // 4c0: dup2_x1
      // 4c1: pop2
      // 4c2: bipush 8
      // 4c4: anewarray 339
      // 4c7: dup_x1
      // 4c8: swap
      // 4c9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4cc: bipush 7
      // 4ce: swap
      // 4cf: aastore
      // 4d0: dup_x2
      // 4d1: dup_x2
      // 4d2: pop
      // 4d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d6: bipush 6
      // 4d8: swap
      // 4d9: aastore
      // 4da: dup_x1
      // 4db: swap
      // 4dc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4df: bipush 5
      // 4e0: swap
      // 4e1: aastore
      // 4e2: dup_x1
      // 4e3: swap
      // 4e4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4e7: bipush 4
      // 4e8: swap
      // 4e9: aastore
      // 4ea: dup_x1
      // 4eb: swap
      // 4ec: bipush 3
      // 4ed: swap
      // 4ee: aastore
      // 4ef: dup_x1
      // 4f0: swap
      // 4f1: bipush 2
      // 4f2: swap
      // 4f3: aastore
      // 4f4: dup_x1
      // 4f5: swap
      // 4f6: bipush 1
      // 4f7: swap
      // 4f8: aastore
      // 4f9: dup_x1
      // 4fa: swap
      // 4fb: bipush 0
      // 4fc: swap
      // 4fd: aastore
      // 4fe: invokevirtual a/Ha.s ([Ljava/lang/Object;)V
      // 501: return
      // try (70 -> 74): 75 a/Pl
      // try (80 -> 83): 84 a/Pl
      // try (89 -> 92): 93 a/Pl
      // try (90 -> 104): 105 a/Pl
      // try (97 -> 111): 112 a/Pl
      // try (109 -> 117): 118 a/Pl
      // try (122 -> 130): 131 a/Pl
      // try (128 -> 136): 137 a/Pl
      // try (141 -> 149): 150 a/Pl
      // try (147 -> 155): 156 a/Pl
      // try (160 -> 164): 165 a/Pl
      // try (162 -> 170): 170 a/Pl
      // try (223 -> 237): 238 a/Pl
      // try (226 -> 259): 260 a/Pl
      // try (242 -> 265): 266 a/Pl
      // try (295 -> 313): 314 a/Pl
      // try (309 -> 319): 320 a/Pl
   }

   @Override
   protected void M(CFK param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Oj.bb J
      // 003: ldc2_w 60687711733986
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 49728607631285
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 108114920308097
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 13841495346479
      // 01b: lxor
      // 01c: lstore 8
      // 01e: pop2
      // 01f: ldc2_w 5793992867508284404
      // 022: lload 2
      // 023: invokedynamic Ý (JJ)[La/AY; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: aload 0
      // 029: getfield a/Oj.Pp La/MW;
      // 02c: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 02f: checkcast a/Kb
      // 032: astore 11
      // 034: astore 10
      // 036: aload 11
      // 038: ifnull 09c
      // 03b: aload 0
      // 03c: aload 10
      // 03e: ifnull 06f
      // 041: goto 04e
      // 044: ldc2_w 5794060473639496028
      // 047: lload 2
      // 048: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: getfield a/Oj.PA La/Ha;
      // 051: ifnull 09c
      // 054: goto 061
      // 057: ldc2_w 5794060473639496028
      // 05a: lload 2
      // 05b: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: aload 0
      // 062: goto 06f
      // 065: ldc2_w 5794060473639496028
      // 068: lload 2
      // 069: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: aload 10
      // 071: ifnull 098
      // 074: getfield a/Oj.Pl La/CPU;
      // 077: ifnull 09c
      // 07a: goto 087
      // 07d: ldc2_w 5794060473639496028
      // 080: lload 2
      // 081: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: aload 1
      // 088: invokevirtual a/CFK.s ()La/OB;
      // 08b: goto 098
      // 08e: ldc2_w 5794060473639496028
      // 091: lload 2
      // 092: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 0
      // 099: if_acmpeq 0a7
      // 09c: return
      // 09d: ldc2_w 5794060473639496028
      // 0a0: lload 2
      // 0a1: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: aload 0
      // 0a8: getfield a/Oj.XF La/M8;
      // 0ab: invokevirtual a/M8.U ()Z
      // 0ae: istore 12
      // 0b0: getstatic a/Bz.X [I
      // 0b3: aload 1
      // 0b4: invokevirtual a/CFK.U ()La/n8;
      // 0b7: invokevirtual a/n8.ordinal ()I
      // 0ba: iaload
      // 0bb: tableswitch 830 1 4 29 551 645 645
      // 0d8: aload 1
      // 0d9: invokevirtual a/CFK.S ()La/fS;
      // 0dc: aload 10
      // 0de: ifnull 12d
      // 0e1: goto 0ee
      // 0e4: ldc2_w 5794060473639496028
      // 0e7: lload 2
      // 0e8: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: getstatic a/fS.MOUSE_RIGHT La/fS;
      // 0f1: if_acmpne 129
      // 0f4: goto 101
      // 0f7: ldc2_w 5794060473639496028
      // 0fa: lload 2
      // 0fb: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: iload 12
      // 103: ifeq 129
      // 106: goto 113
      // 109: ldc2_w 5794060473639496028
      // 10c: lload 2
      // 10d: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 1
      // 114: invokevirtual a/CFK.c ()V
      // 117: aload 0
      // 118: getfield a/Oj.PW La/fL;
      // 11b: invokevirtual a/fL.j ()V
      // 11e: return
      // 11f: ldc2_w 5794060473639496028
      // 122: lload 2
      // 123: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: aload 1
      // 12a: invokevirtual a/CFK.S ()La/fS;
      // 12d: getstatic a/fS.MOUSE_LEFT La/fS;
      // 130: if_acmpne 1af
      // 133: iload 12
      // 135: dup
      // 136: istore 14
      // 138: aload 10
      // 13a: ifnull 181
      // 13d: ifeq 164
      // 140: goto 14d
      // 143: ldc2_w 5794060473639496028
      // 146: lload 2
      // 147: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: iload 14
      // 14f: sipush 17994
      // 152: ldc2_w 5937535369683726166
      // 155: lload 2
      // 156: lxor
      // 157: invokedynamic u (IJ)I bsm=a/Oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: ixor
      // 15d: istore 15
      // 15f: aload 10
      // 161: ifnonnull 3fa
      // 164: iload 14
      // 166: sipush 3268
      // 169: ldc2_w 655407459186157019
      // 16c: lload 2
      // 16d: lxor
      // 16e: invokedynamic u (IJ)I bsm=a/Oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: ixor
      // 174: goto 181
      // 177: ldc2_w 5794060473639496028
      // 17a: lload 2
      // 17b: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: istore 15
      // 183: aload 10
      // 185: ifnonnull 3fa
      // 188: aload 11
      // 18a: invokevirtual a/Kb.c ()Z
      // 18d: aload 10
      // 18f: ifnull 1f2
      // 192: goto 19f
      // 195: ldc2_w 5794060473639496028
      // 198: lload 2
      // 199: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: athrow
      // 19f: ifne 1b0
      // 1a2: goto 1af
      // 1a5: ldc2_w 5794060473639496028
      // 1a8: lload 2
      // 1a9: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: athrow
      // 1af: return
      // 1b0: aload 0
      // 1b1: sipush 7300
      // 1b4: ldc2_w 8387253475373200786
      // 1b7: lload 2
      // 1b8: lxor
      // 1b9: invokedynamic u (IJ)I bsm=a/Oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: putfield a/Oj.Pd Z
      // 1c1: aload 0
      // 1c2: aload 1
      // 1c3: invokevirtual a/CFK.b ()F
      // 1c6: putfield a/Oj.Pf F
      // 1c9: aload 0
      // 1ca: aload 1
      // 1cb: invokevirtual a/CFK.B ()F
      // 1ce: putfield a/Oj.Py F
      // 1d1: aload 1
      // 1d2: invokevirtual a/CFK.t ()V
      // 1d5: aload 0
      // 1d6: getfield a/Oj.P5 La/C05;
      // 1d9: aload 0
      // 1da: getfield a/Oj.PL La/Ra;
      // 1dd: aload 0
      // 1de: getfield a/Oj.Pf F
      // 1e1: f2d
      // 1e2: aload 0
      // 1e3: getfield a/Oj.Py F
      // 1e6: f2d
      // 1e7: invokevirtual a/C05.r (La/Ra;DD)Z
      // 1ea: dup
      // 1eb: aload 10
      // 1ed: ifnull 228
      // 1f0: istore 14
      // 1f2: ifeq 20c
      // 1f5: iload 14
      // 1f7: sipush 14855
      // 1fa: ldc2_w 2949754105186947861
      // 1fd: lload 2
      // 1fe: lxor
      // 1ff: invokedynamic u (IJ)I bsm=a/Oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: ixor
      // 205: istore 15
      // 207: aload 10
      // 209: ifnonnull 3fa
      // 20c: iload 14
      // 20e: sipush 27148
      // 211: ldc2_w 6667772674306949919
      // 214: lload 2
      // 215: lxor
      // 216: invokedynamic u (IJ)I bsm=a/Oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: goto 228
      // 21e: ldc2_w 5794060473639496028
      // 221: lload 2
      // 222: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: athrow
      // 228: ixor
      // 229: istore 15
      // 22b: aload 10
      // 22d: ifnonnull 3fa
      // 230: aload 1
      // 231: invokevirtual a/CFK.c ()V
      // 234: return
      // 235: ldc2_w 5794060473639496028
      // 238: lload 2
      // 239: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: athrow
      // 23f: aload 0
      // 240: getfield a/Oj.PA La/Ha;
      // 243: aload 0
      // 244: getfield a/Oj.Pf F
      // 247: lload 8
      // 249: dup2_x1
      // 24a: pop2
      // 24b: aload 0
      // 24c: getfield a/Oj.Py F
      // 24f: aload 0
      // 250: lload 4
      // 252: bipush 1
      // 253: anewarray 339
      // 256: dup_x2
      // 257: dup_x2
      // 258: pop
      // 259: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25c: bipush 0
      // 25d: swap
      // 25e: aastore
      // 25f: invokevirtual a/Oj.C ([Ljava/lang/Object;)F
      // 262: bipush 4
      // 263: anewarray 339
      // 266: dup_x1
      // 267: swap
      // 268: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 26b: bipush 3
      // 26c: swap
      // 26d: aastore
      // 26e: dup_x1
      // 26f: swap
      // 270: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 273: bipush 2
      // 274: swap
      // 275: aastore
      // 276: dup_x1
      // 277: swap
      // 278: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 27b: bipush 1
      // 27c: swap
      // 27d: aastore
      // 27e: dup_x2
      // 27f: dup_x2
      // 280: pop
      // 281: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 284: bipush 0
      // 285: swap
      // 286: aastore
      // 287: invokevirtual a/Ha.m ([Ljava/lang/Object;)La/CJa;
      // 28a: astore 13
      // 28c: aload 10
      // 28e: ifnull 2b4
      // 291: aload 13
      // 293: ifnull 2dd
      // 296: goto 2a3
      // 299: ldc2_w 5794060473639496028
      // 29c: lload 2
      // 29d: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: athrow
      // 2a3: aload 1
      // 2a4: invokevirtual a/CFK.c ()V
      // 2a7: goto 2b4
      // 2aa: ldc2_w 5794060473639496028
      // 2ad: lload 2
      // 2ae: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: athrow
      // 2b4: lload 6
      // 2b6: aload 13
      // 2b8: aload 11
      // 2ba: aload 0
      // 2bb: getfield a/Oj.Pl La/CPU;
      // 2be: bipush 4
      // 2bf: anewarray 339
      // 2c2: dup_x1
      // 2c3: swap
      // 2c4: bipush 3
      // 2c5: swap
      // 2c6: aastore
      // 2c7: dup_x1
      // 2c8: swap
      // 2c9: bipush 2
      // 2ca: swap
      // 2cb: aastore
      // 2cc: dup_x1
      // 2cd: swap
      // 2ce: bipush 1
      // 2cf: swap
      // 2d0: aastore
      // 2d1: dup_x2
      // 2d2: dup_x2
      // 2d3: pop
      // 2d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d7: bipush 0
      // 2d8: swap
      // 2d9: aastore
      // 2da: invokestatic a/Oj.f ([Ljava/lang/Object;)V
      // 2dd: aload 10
      // 2df: ifnonnull 3f9
      // 2e2: aload 0
      // 2e3: aload 1
      // 2e4: invokevirtual a/CFK.b ()F
      // 2e7: putfield a/Oj.Pf F
      // 2ea: aload 0
      // 2eb: aload 10
      // 2ed: ifnull 329
      // 2f0: goto 2fd
      // 2f3: ldc2_w 5794060473639496028
      // 2f6: lload 2
      // 2f7: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fc: athrow
      // 2fd: aload 1
      // 2fe: invokevirtual a/CFK.B ()F
      // 301: putfield a/Oj.Py F
      // 304: aload 0
      // 305: getfield a/Oj.P5 La/C05;
      // 308: invokevirtual a/C05.f ()Z
      // 30b: ifeq 3f9
      // 30e: goto 31b
      // 311: ldc2_w 5794060473639496028
      // 314: lload 2
      // 315: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: athrow
      // 31b: aload 0
      // 31c: goto 329
      // 31f: ldc2_w 5794060473639496028
      // 322: lload 2
      // 323: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: athrow
      // 329: getfield a/Oj.P5 La/C05;
      // 32c: aload 11
      // 32e: aload 0
      // 32f: getfield a/Oj.PL La/Ra;
      // 332: aload 0
      // 333: getfield a/Oj.Pf F
      // 336: f2d
      // 337: bipush 1
      // 338: invokevirtual a/C05.d (La/VU;La/Ra;DZ)V
      // 33b: aload 10
      // 33d: ifnonnull 3f9
      // 340: aload 0
      // 341: sipush 773
      // 344: ldc2_w 190390371011701279
      // 347: lload 2
      // 348: lxor
      // 349: invokedynamic u (IJ)I bsm=a/Oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: putfield a/Oj.Pd Z
      // 351: aload 0
      // 352: getfield a/Oj.P5 La/C05;
      // 355: invokevirtual a/C05.f ()Z
      // 358: dup
      // 359: istore 14
      // 35b: aload 10
      // 35d: ifnull 3a4
      // 360: ifeq 387
      // 363: goto 370
      // 366: ldc2_w 5794060473639496028
      // 369: lload 2
      // 36a: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: athrow
      // 370: iload 14
      // 372: sipush 1834
      // 375: ldc2_w 7958137859209932337
      // 378: lload 2
      // 379: lxor
      // 37a: invokedynamic u (IJ)I bsm=a/Oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: ixor
      // 380: istore 15
      // 382: aload 10
      // 384: ifnonnull 3fa
      // 387: iload 14
      // 389: sipush 22231
      // 38c: ldc2_w 6397880575551930304
      // 38f: lload 2
      // 390: lxor
      // 391: invokedynamic u (IJ)I bsm=a/Oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: ixor
      // 397: goto 3a4
      // 39a: ldc2_w 5794060473639496028
      // 39d: lload 2
      // 39e: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: athrow
      // 3a4: istore 15
      // 3a6: aload 10
      // 3a8: ifnonnull 3fa
      // 3ab: aload 0
      // 3ac: aload 1
      // 3ad: aload 10
      // 3af: ifnull 3d6
      // 3b2: invokevirtual a/CFK.U ()La/n8;
      // 3b5: getstatic a/n8.R La/n8;
      // 3b8: if_acmpne 3dc
      // 3bb: goto 3c8
      // 3be: ldc2_w 5794060473639496028
      // 3c1: lload 2
      // 3c2: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c7: athrow
      // 3c8: aload 1
      // 3c9: goto 3d6
      // 3cc: ldc2_w 5794060473639496028
      // 3cf: lload 2
      // 3d0: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d5: athrow
      // 3d6: invokevirtual a/CFK.b ()F
      // 3d9: goto 3e0
      // 3dc: aload 0
      // 3dd: getfield a/Oj.Pf F
      // 3e0: putfield a/Oj.Pf F
      // 3e3: aload 0
      // 3e4: getfield a/Oj.P5 La/C05;
      // 3e7: aload 11
      // 3e9: aload 0
      // 3ea: getfield a/Oj.PL La/Ra;
      // 3ed: aload 0
      // 3ee: getfield a/Oj.Pf F
      // 3f1: f2d
      // 3f2: bipush 0
      // 3f3: invokevirtual a/C05.d (La/VU;La/Ra;DZ)V
      // 3f6: goto 3f9
      // 3f9: return
      // 3fa: iload 15
      // 3fc: iload 14
      // 3fe: ixor
      // 3ff: sipush 3268
      // 402: ldc2_w 655407459186157019
      // 405: lload 2
      // 406: lxor
      // 407: invokedynamic u (IJ)I bsm=a/Oj.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40c: ixor
      // 40d: tableswitch 39 0 5 -606 -20 -645 -462 -98 -477
      // 434: aconst_null
      // 435: athrow
      // try (27 -> 32): 33 a/Pl
      // try (29 -> 39): 40 a/Pl
      // try (37 -> 45): 46 a/Pl
      // try (50 -> 54): 55 a/Pl
      // try (52 -> 61): 62 a/Pl
      // try (66 -> 69): 69 a/Pl
      // try (77 -> 87): 88 a/Pl
      // try (83 -> 94): 95 a/Pl
      // try (92 -> 101): 102 a/Pl
      // try (99 -> 112): 112 a/Pl
      // try (123 -> 126): 127 a/Pl
      // try (139 -> 148): 149 a/Pl
      // try (154 -> 160): 161 a/Pl
      // try (156 -> 166): 167 a/Pl
      // try (213 -> 221): 222 a/Pl
      // try (228 -> 233): 233 a/Pl
      // try (287 -> 291): 292 a/Pl
      // try (289 -> 298): 299 a/Pl
      // try (333 -> 342): 343 a/Pl
      // try (335 -> 354): 355 a/Pl
      // try (347 -> 360): 361 a/Pl
      // try (388 -> 391): 392 a/Pl
      // try (404 -> 413): 414 a/Pl
      // try (421 -> 428): 429 a/Pl
      // try (425 -> 434): 435 a/Pl
   }

   @Override
   protected void f(CFR param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Oj.bb J
      // 03: ldc2_w 61276418279937
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 86362932486339
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 5947959171576981783
      // 14: lload 2
      // 15: invokedynamic Ý (JJ)[La/AY; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: getfield a/Oj.Pp La/MW;
      // 1e: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 21: checkcast a/Kb
      // 24: astore 7
      // 26: astore 6
      // 28: aload 7
      // 2a: ifnull dc
      // 2d: aload 0
      // 2e: aload 6
      // 30: ifnull 61
      // 33: goto 40
      // 36: ldc2_w 5948027810127604671
      // 39: lload 2
      // 3a: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: getfield a/Oj.Pl La/CPU;
      // 43: ifnull dc
      // 46: goto 53
      // 49: ldc2_w 5948027810127604671
      // 4c: lload 2
      // 4d: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 0
      // 54: goto 61
      // 57: ldc2_w 5948027810127604671
      // 5a: lload 2
      // 5b: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 6
      // 63: ifnull 8d
      // 66: getfield a/Oj.XF La/M8;
      // 69: invokevirtual a/M8.U ()Z
      // 6c: ifeq dc
      // 6f: goto 7c
      // 72: ldc2_w 5948027810127604671
      // 75: lload 2
      // 76: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: aload 1
      // 7d: invokevirtual a/CFR.s ()La/OB;
      // 80: goto 8d
      // 83: ldc2_w 5948027810127604671
      // 86: lload 2
      // 87: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: aload 0
      // 8e: if_acmpne dc
      // 91: aload 0
      // 92: getfield a/Oj.Pl La/CPU;
      // 95: aload 7
      // 97: aload 1
      // 98: invokevirtual a/CFR.r ()F
      // 9b: fneg
      // 9c: lload 4
      // 9e: bipush 3
      // 9f: anewarray 339
      // a2: dup_x2
      // a3: dup_x2
      // a4: pop
      // a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a8: bipush 2
      // a9: swap
      // aa: aastore
      // ab: dup_x1
      // ac: swap
      // ad: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // b0: bipush 1
      // b1: swap
      // b2: aastore
      // b3: dup_x1
      // b4: swap
      // b5: bipush 0
      // b6: swap
      // b7: aastore
      // b8: invokevirtual a/CPU.X ([Ljava/lang/Object;)Z
      // bb: ifeq dc
      // be: goto cb
      // c1: ldc2_w 5948027810127604671
      // c4: lload 2
      // c5: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: athrow
      // cb: aload 1
      // cc: invokevirtual a/CFR.c ()V
      // cf: goto dc
      // d2: ldc2_w 5948027810127604671
      // d5: lload 2
      // d6: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db: athrow
      // dc: return
      // try (19 -> 24): 25 a/Pl
      // try (21 -> 31): 32 a/Pl
      // try (29 -> 37): 38 a/Pl
      // try (42 -> 47): 48 a/Pl
      // try (44 -> 54): 55 a/Pl
      // try (59 -> 90): 91 a/Pl
      // try (61 -> 97): 98 a/Pl
   }

   private static void f(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast a/CPU
      // 07: astore 5
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast a/Kb
      // 19: astore 4
      // 1b: pop
      // 1c: getstatic a/Oj.bb J
      // 1f: lload 2
      // 20: lxor
      // 21: lstore 2
      // 22: lload 2
      // 23: dup2
      // 24: ldc2_w 29700287221831
      // 27: lxor
      // 28: lstore 6
      // 2a: pop2
      // 2b: ldc2_w 8458392599059058430
      // 2e: lload 2
      // 2f: invokedynamic Ý (JJ)[La/AY; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: astore 8
      // 36: getstatic a/Bz.B [I
      // 39: aload 0
      // 3a: bipush 1
      // 3b: aaload
      // 3c: checkcast a/CJa
      // 3f: invokevirtual a/CJa.ordinal ()I
      // 42: iaload
      // 43: tableswitch 165 1 5 33 56 79 102 125
      // 64: aload 4
      // 66: invokevirtual a/Kb.p ()V
      // 69: aload 8
      // 6b: ifnonnull e8
      // 6e: goto 7b
      // 71: ldc2_w 8458597776750988374
      // 74: lload 2
      // 75: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 4
      // 7d: invokevirtual a/Kb.N ()V
      // 80: aload 8
      // 82: ifnonnull e8
      // 85: goto 92
      // 88: ldc2_w 8458597776750988374
      // 8b: lload 2
      // 8c: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: athrow
      // 92: aload 4
      // 94: invokevirtual a/Kb.f ()V
      // 97: aload 8
      // 99: ifnonnull e8
      // 9c: goto a9
      // 9f: ldc2_w 8458597776750988374
      // a2: lload 2
      // a3: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: aload 4
      // ab: invokevirtual a/Kb.y ()V
      // ae: aload 8
      // b0: ifnonnull e8
      // b3: goto c0
      // b6: ldc2_w 8458597776750988374
      // b9: lload 2
      // ba: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: aload 5
      // c2: aload 4
      // c4: lload 6
      // c6: bipush 2
      // c7: anewarray 339
      // ca: dup_x2
      // cb: dup_x2
      // cc: pop
      // cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d0: bipush 1
      // d1: swap
      // d2: aastore
      // d3: dup_x1
      // d4: swap
      // d5: bipush 0
      // d6: swap
      // d7: aastore
      // d8: invokevirtual a/CPU.M ([Ljava/lang/Object;)V
      // db: goto e8
      // de: ldc2_w 8458597776750988374
      // e1: lload 2
      // e2: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e7: athrow
      // e8: return
      // try (32 -> 44): 45 a/Pl
      // try (40 -> 53): 54 a/Pl
      // try (49 -> 62): 63 a/Pl
      // try (58 -> 71): 72 a/Pl
      // try (67 -> 94): 95 a/Pl
   }

   private float C(Object[] param1) {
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
      // 0c: getstatic a/Oj.bb J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 120999321569735
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 4563958620577858762
      // 1e: lload 2
      // 1f: invokedynamic Ý (JJ)[La/AY; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 0
      // 25: invokevirtual a/Oj.u ()F
      // 28: fstore 7
      // 2a: astore 6
      // 2c: aload 0
      // 2d: aload 6
      // 2f: ifnull 53
      // 32: getfield a/Oj.Pl La/CPU;
      // 35: ifnull 83
      // 38: goto 45
      // 3b: ldc2_w 4564036151860758114
      // 3e: lload 2
      // 3f: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 0
      // 46: goto 53
      // 49: ldc2_w 4564036151860758114
      // 4c: lload 2
      // 4d: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: getfield a/Oj.Pl La/CPU;
      // 56: lload 4
      // 58: bipush 1
      // 59: anewarray 339
      // 5c: dup_x2
      // 5d: dup_x2
      // 5e: pop
      // 5f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 62: bipush 0
      // 63: swap
      // 64: aastore
      // 65: invokevirtual a/CPU.E ([Ljava/lang/Object;)Z
      // 68: lconst_1
      // 69: lload 2
      // 6a: lcmp
      // 6b: ifge a8
      // 6e: aload 6
      // 70: ifnull a8
      // 73: ifne ab
      // 76: goto 83
      // 79: ldc2_w 4564036151860758114
      // 7c: lload 2
      // 7d: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: fload 7
      // 85: aload 6
      // 87: ifnull c3
      // 8a: goto 97
      // 8d: ldc2_w 4564036151860758114
      // 90: lload 2
      // 91: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: ldc_w 160.0
      // 9a: fcmpl
      // 9b: goto a8
      // 9e: ldc2_w 4564036151860758114
      // a1: lload 2
      // a2: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: ifle c6
      // ab: fload 7
      // ad: ldc_w 160.0
      // b0: ldc_w 250.0
      // b3: invokestatic java/lang/Math.clamp (FFF)F
      // b6: goto c3
      // b9: ldc2_w 4564036151860758114
      // bc: lload 2
      // bd: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: athrow
      // c3: goto c9
      // c6: ldc_w 160.0
      // c9: freturn
      // try (25 -> 30): 31 a/Pl
      // try (28 -> 36): 37 a/Pl
      // try (41 -> 60): 61 a/Pl
      // try (59 -> 68): 69 a/Pl
      // try (65 -> 75): 76 a/Pl
      // try (80 -> 85): 86 a/Pl
   }

   private String O(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: pop
      // 17: getstatic a/Oj.bb J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: ldc2_w 520172925526555812
      // 22: lload 4
      // 24: invokedynamic Ý (JJ)[La/AY; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: astore 6
      // 2b: aload 0
      // 2c: aload 6
      // 2e: ifnull 70
      // 31: getfield a/Oj.P1 Ljava/lang/String;
      // 34: ifnull 5c
      // 37: goto 45
      // 3a: ldc2_w 520376969886088716
      // 3d: lload 4
      // 3f: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: lload 2
      // 46: aload 0
      // 47: getfield a/Oj.Pm J
      // 4a: lcmp
      // 4b: ifeq 7c
      // 4e: goto 5c
      // 51: ldc2_w 520376969886088716
      // 54: lload 4
      // 56: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: lload 2
      // 5e: putfield a/Oj.Pm J
      // 61: aload 0
      // 62: goto 70
      // 65: ldc2_w 520376969886088716
      // 68: lload 4
      // 6a: invokedynamic Ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/Oj.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: lload 2
      // 71: invokestatic a/v_.X (J)Ljava/lang/String;
      // 74: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "-\u0001" ]
      // 79: putfield a/Oj.P1 Ljava/lang/String;
      // 7c: aload 0
      // 7d: getfield a/Oj.P1 Ljava/lang/String;
      // 80: areturn
      // try (22 -> 27): 28 a/Pl
      // try (25 -> 37): 38 a/Pl
      // try (32 -> 46): 47 a/Pl
   }

   static {
      p();
      long var11 = bb ^ 104576155626660L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[16];
      int var16 = 0;
      String var17 = "³ÿ¿7x¿áIéP\u0095#²\u008d%MøØ\u007f.i$\u0010üø)¹ÿ¼ì\u000byx±\u0094\u008f\u0005H_Æ÷\u008eÕðpÃ\u0087à\u0001\u0013bý\u0010¥<0ò\u009f=h6¥øT\u0016$\u0087=x³TÈ\u0015xËe\u0096ê\u008eÚþ2¶z@:È\u008dÆ\u0084©\u0005ýÃ\u0004³[ýe]p\u001d\u008d`õ\u0010d¶S\u0098$\u00ad";
      int var18 = "³ÿ¿7x¿áIéP\u0095#²\u008d%MøØ\u007f.i$\u0010üø)¹ÿ¼ì\u000byx±\u0094\u008f\u0005H_Æ÷\u008eÕðpÃ\u0087à\u0001\u0013bý\u0010¥<0ò\u009f=h6¥øT\u0016$\u0087=x³TÈ\u0015xËe\u0096ê\u008eÚþ2¶z@:È\u008dÆ\u0084©\u0005ýÃ\u0004³[ýe]p\u001d\u008d`õ\u0010d¶S\u0098$\u00ad"
         .length();
      byte var15 = 0;

      label41:
      while (true) {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         long[] var25 = var19;
         var10001 = var16++;
         long var31 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte var34 = -1;

         while (true) {
            long var21 = var31;
            byte[] var23 = var13.doFinal(
               new byte[]{
                  (byte)(var21 >>> 56),
                  (byte)(var21 >>> 48),
                  (byte)(var21 >>> 40),
                  (byte)(var21 >>> 32),
                  (byte)(var21 >>> 24),
                  (byte)(var21 >>> 16),
                  (byte)(var21 >>> 8),
                  (byte)var21
               }
            );
            long var38 = (var23[0] & 255L) << 56
               | (var23[1] & 255L) << 48
               | (var23[2] & 255L) << 40
               | (var23[3] & 255L) << 32
               | (var23[4] & 255L) << 24
               | (var23[5] & 255L) << 16
               | (var23[6] & 255L) << 8
               | var23[7] & 255L;
            switch (var34) {
               case 0:
                  var25[var10001] = var38;
                  if (var15 >= var18) {
                     db = var19;
                     eb = new ConcurrentHashMap();
                     lb = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "ÒÖó»RÝ¬~¨FÅiÁB\u008dK\u009e\\º¥Z\u009aî¨";
                     int var5 = "ÒÖó»RÝ¬~¨FÅiÁB\u008dK\u009e\\º¥Z\u009aî¨".length();
                     byte var2 = 0;

                     do {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                        var29 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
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
                        var38 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var37 = -1;
                        var6[var29] = var38;
                     } while (var2 < var5);

                     ib = var6;
                     kb = new ConcurrentHashMap();
                     PD = d<"a">(28552, var11 ^ 232323876555479454L);
                     P6 = G4.k(2.0);
                     PI = G4.k(1.0);
                     Ph = new IO(c1.n, 1.0F);
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var38;
                  if (var15 < var18) {
                     continue label41;
                  }

                  var17 = "ø<\u0082¡\u0099HCÏ·\u0098¿\u0015ó±#ª";
                  var18 = "ø<\u0082¡\u0099HCÏ·\u0098¿\u0015ó±#ª".length();
                  var15 = 0;
            }

            byte var28 = var15;
            var15 += 8;
            var20 = var17.substring(var28, var15).getBytes("ISO-8859-1");
            var25 = var19;
            var10001 = var16++;
            var31 = (var20[0] & 255L) << 56
               | (var20[1] & 255L) << 48
               | (var20[2] & 255L) << 40
               | (var20[3] & 255L) << 32
               | (var20[4] & 255L) << 24
               | (var20[5] & 255L) << 16
               | (var20[6] & 255L) << 8
               | var20[7] & 255L;
            var34 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31090;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = eb.get(var14);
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
      long var5 = db[var3];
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
      Object[] var9 = (Object[])gb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            gb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Oj", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = eb.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/Oj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16953;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = kb.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      long var5 = ib[var3];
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
      Object[] var9 = (Object[])lb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            lb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Oj", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = kb.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = d(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Oj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (sb[var4] != null) {
         return var4;
      }

      Object var5 = rb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 5;
         case 1 -> 55;
         case 2 -> 42;
         case 3 -> 0;
         case 4 -> 24;
         case 5 -> 7;
         case 6 -> 30;
         case 7 -> 48;
         case 8 -> 34;
         case 9 -> 49;
         case 10 -> 29;
         case 11 -> 31;
         case 12 -> 59;
         case 13 -> 8;
         case 14 -> 40;
         case 15 -> 52;
         case 16 -> 63;
         case 17 -> 10;
         case 18 -> 1;
         case 19 -> 35;
         case 20 -> 32;
         case 21 -> 9;
         case 22 -> 54;
         case 23 -> 4;
         case 24 -> 58;
         case 25 -> 11;
         case 26 -> 12;
         case 27 -> 39;
         case 28 -> 25;
         case 29 -> 33;
         case 30 -> 28;
         case 31 -> 47;
         case 32 -> 45;
         case 33 -> 61;
         case 34 -> 56;
         case 35 -> 57;
         case 36 -> 26;
         case 37 -> 13;
         case 38 -> 36;
         case 39 -> 16;
         case 40 -> 62;
         case 41 -> 6;
         case 42 -> 51;
         case 43 -> 3;
         case 44 -> 19;
         case 45 -> 17;
         case 46 -> 43;
         case 47 -> 15;
         case 48 -> 38;
         case 49 -> 60;
         case 50 -> 41;
         case 51 -> 44;
         case 52 -> 21;
         case 53 -> 27;
         case 54 -> 23;
         case 55 -> 20;
         case 56 -> 53;
         case 57 -> 14;
         case 58 -> 2;
         case 59 -> 46;
         case 60 -> 22;
         case 61 -> 37;
         case 62 -> 18;
         default -> 50;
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

      sb[var4] = new String(var13);
      return var4;
   }

   private static void p() {
      rb[0] = "xEB4,";
      rb[1] = "PHFO\u001bs0";
      rb[2] = "(f\u0018I";
      rb[3] = "Ylsy";
      rb[4] = "\f#oG3^\u0007,~\bRP\f'zR";
      rb[5] = "\fG\u001eX\\~P\u000e\u0006d%\u0019\t\u000eV\u001fZ!\nW\u000b\bc";
      rb[6] = "%aL\u0007\u001eXytWEgS\u001c#_\u0006\u0003Z{(\fP[:&u\u000e_\u0007]-&X\u0007g";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = rb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(sb[var4], false, Oj.class.getClassLoader());
            rb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = rb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = sb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            rb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  rb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(348370865924326L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = rb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = sb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            rb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(348370865924326L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  rb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(348370865924326L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 211 && var8 != 225 && var8 != 255 && var8 != 'Z') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)rb[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 221) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)rb[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Oj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
