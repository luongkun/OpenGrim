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

public class Of extends Os {
   private static final float oz = 144.31999F;
   private static final float o8 = 16.0F;
   private static final float oi = 16.0F;
   private static final float ol = 140.0F;
   private static final float oK = 37.275543F;
   private static final float oX = 91.04445F;
   private static final float oH = 172.0F;
   private static final int ou;
   private static final G4 o7;
   private static final IO oQ;
   private static final IO oN;
   public final MW<@Nullable gJ> oB;
   public final M8 o5;
   public final fL on;
   public final fL oA;
   private final KJ oR;
   private final sQ ox;
   private final sQ oS;
   private final sQ oL;
   private final sQ o_;
   private @Nullable Po oT;
   private @Nullable a1 oc;
   private @Nullable a1 oU;
   private String oO;
   private String o6;
   private int @Nullable [] oY;
   private boolean oV;
   private static final long bb = odd.GF(MethodHandles.lookup().lookupClass());
   private static final String[] db;
   private static final ConcurrentMap eb;
   private static final Map gb = new HashMap(13);
   private static final long[] ib;
   private static final ConcurrentMap kb;
   private static final Map lb;
   private static final Object[] rb = new Object[13];
   private static final String[] sb = new String[13];

   public Of() {
      long var1 = bb ^ 114612052938073L;
      super();
      f<"Á">(1409003229573110400L, var1);
      this.oB = new MW<>(this, null, Kw.e);
      this.o5 = new M8(this, false, Kw.e);
      this.on = new fL();
      this.oA = new fL();
      this.oR = new KJ();
      this.ox = new sQ();

      try {
         this.oS = new sQ();
         this.oL = new sQ();
         this.o_ = new sQ();
         this.oO = "";
         this.o6 = "";
         if (f<"Á">(1408535571992405953L, var1)) {
            f<"Á">(new AY[1], 1408970348102422263L, var1);
         }
      } catch (Pl var4) {
         throw f<"Á">(var4, 1408872534811996586L, var1);
      }
   }

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      long var5 = bb ^ 81876349806868L;
      this.oT = var4;
      this.oc = var4.Y(tG.Z, 14.0F, fQ.I, false, d<"i">(7148, 624148251946467397L ^ var5));
      this.oU = var4.Y(tG.Z, 15.0F, fQ.I, false, d<"i">(7148, 624148251946467397L ^ var5));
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
      // 00: getstatic a/Of.bb J
      // 03: ldc2_w 43488799114663
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 76274087182319
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -7245298630342815106
      // 13: lload 1
      // 14: invokedynamic Á (JJ)[La/AY; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: getfield a/Of.oc La/a1;
      // 1d: astore 6
      // 1f: astore 5
      // 21: aload 6
      // 23: aload 5
      // 25: ifnull 5e
      // 28: ifnull 61
      // 2b: goto 38
      // 2e: ldc2_w -7245414752286246572
      // 31: lload 1
      // 32: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: aload 5
      // 3b: ifnull 63
      // 3e: goto 4b
      // 41: ldc2_w -7245414752286246572
      // 44: lload 1
      // 45: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: getfield a/Of.oB La/MW;
      // 4e: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 51: goto 5e
      // 54: ldc2_w -7245414752286246572
      // 57: lload 1
      // 58: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: ifnonnull 62
      // 61: return
      // 62: aload 0
      // 63: aload 5
      // 65: ifnull a6
      // 68: getfield a/Of.XF La/M8;
      // 6b: invokevirtual a/M8.U ()Z
      // 6e: ifeq 98
      // 71: goto 7e
      // 74: ldc2_w -7245414752286246572
      // 77: lload 1
      // 78: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: aload 0
      // 7f: ldc 328.0
      // 81: ldc 144.31999
      // 83: invokevirtual a/Of.s (FF)V
      // 86: aload 5
      // 88: ifnonnull cf
      // 8b: goto 98
      // 8e: ldc2_w -7245414752286246572
      // 91: lload 1
      // 92: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: aload 0
      // 99: goto a6
      // 9c: ldc2_w -7245414752286246572
      // 9f: lload 1
      // a0: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: ldc 30.0
      // a8: aload 0
      // a9: getfield a/Of.ox La/sQ;
      // ac: aload 0
      // ad: lload 3
      // ae: bipush 1
      // af: anewarray 231
      // b2: dup_x2
      // b3: dup_x2
      // b4: pop
      // b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b8: bipush 0
      // b9: swap
      // ba: aastore
      // bb: invokevirtual a/Of.J ([Ljava/lang/Object;)Ljava/lang/String;
      // be: aload 6
      // c0: invokevirtual a/sQ.E (Ljava/lang/String;La/a1;)La/gP;
      // c3: invokevirtual a/gP.o ()F
      // c6: fadd
      // c7: ldc 14.0
      // c9: fadd
      // ca: ldc 30.0
      // cc: invokevirtual a/Of.s (FF)V
      // cf: return
      // try (17 -> 21): 22 a/Pl
      // try (20 -> 29): 30 a/Pl
      // try (26 -> 36): 37 a/Pl
      // try (44 -> 49): 50 a/Pl
      // try (46 -> 60): 61 a/Pl
      // try (54 -> 66): 67 a/Pl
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
      // 000: getstatic a/Of.bb J
      // 003: ldc2_w 40252209790755
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 5418791725865
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 77277284599147
      // 014: lxor
      // 015: lstore 6
      // 017: pop2
      // 018: aload 0
      // 019: getfield a/Of.oT La/Po;
      // 01c: astore 9
      // 01e: ldc2_w -6775801574656775942
      // 021: lload 2
      // 022: invokedynamic Á (JJ)[La/AY; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: aload 0
      // 028: getfield a/Of.oc La/a1;
      // 02b: astore 10
      // 02d: astore 8
      // 02f: aload 0
      // 030: getfield a/Of.oB La/MW;
      // 033: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 036: checkcast a/gJ
      // 039: astore 11
      // 03b: aload 9
      // 03d: ifnull 08a
      // 040: aload 10
      // 042: ifnull 08a
      // 045: goto 052
      // 048: ldc2_w -6775913313577712688
      // 04b: lload 2
      // 04c: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: aload 11
      // 054: ifnull 08a
      // 057: goto 064
      // 05a: ldc2_w -6775913313577712688
      // 05d: lload 2
      // 05e: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: aload 0
      // 065: aload 8
      // 067: ifnull 096
      // 06a: goto 077
      // 06d: ldc2_w -6775913313577712688
      // 070: lload 2
      // 071: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: invokevirtual a/Of.O ()La/ZE;
      // 07a: ifnonnull 095
      // 07d: goto 08a
      // 080: ldc2_w -6775913313577712688
      // 083: lload 2
      // 084: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: return
      // 08b: ldc2_w -6775913313577712688
      // 08e: lload 2
      // 08f: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 0
      // 096: getfield a/Of.oR La/KJ;
      // 099: aload 1
      // 09a: aload 9
      // 09c: aload 11
      // 09e: aload 0
      // 09f: invokevirtual a/Of.R ()F
      // 0a2: aload 0
      // 0a3: invokevirtual a/Of.T ()F
      // 0a6: aload 0
      // 0a7: invokevirtual a/Of.U ()F
      // 0aa: invokevirtual a/KJ.p (La/KN;La/Po;La/gJ;FFF)V
      // 0ad: aload 9
      // 0af: getstatic a/Of.oQ La/IO;
      // 0b2: invokevirtual a/Po.A (La/IO;)La/pD;
      // 0b5: astore 12
      // 0b7: aload 0
      // 0b8: getfield a/Of.ox La/sQ;
      // 0bb: aload 0
      // 0bc: aload 8
      // 0be: ifnull 0f8
      // 0c1: getfield a/Of.XF La/M8;
      // 0c4: invokevirtual a/M8.U ()Z
      // 0c7: ifeq 0f7
      // 0ca: goto 0d7
      // 0cd: ldc2_w -6775913313577712688
      // 0d0: lload 2
      // 0d1: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: aload 0
      // 0d8: lload 4
      // 0da: bipush 1
      // 0db: anewarray 231
      // 0de: dup_x2
      // 0df: dup_x2
      // 0e0: pop
      // 0e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e4: bipush 0
      // 0e5: swap
      // 0e6: aastore
      // 0e7: invokevirtual a/Of.h ([Ljava/lang/Object;)Ljava/lang/String;
      // 0ea: goto 10a
      // 0ed: ldc2_w -6775913313577712688
      // 0f0: lload 2
      // 0f1: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: aload 0
      // 0f8: lload 6
      // 0fa: bipush 1
      // 0fb: anewarray 231
      // 0fe: dup_x2
      // 0ff: dup_x2
      // 100: pop
      // 101: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 104: bipush 0
      // 105: swap
      // 106: aastore
      // 107: invokevirtual a/Of.J ([Ljava/lang/Object;)Ljava/lang/String;
      // 10a: aload 10
      // 10c: invokevirtual a/sQ.E (Ljava/lang/String;La/a1;)La/gP;
      // 10f: astore 13
      // 111: aload 1
      // 112: aload 13
      // 114: aload 0
      // 115: invokevirtual a/Of.I ()F
      // 118: aload 0
      // 119: aload 13
      // 11b: invokestatic a/sQ.n (La/gP;)F
      // 11e: invokevirtual a/Of.L (F)F
      // 121: aload 9
      // 123: aload 12
      // 125: invokevirtual a/Po.q (La/pD;)La/Is;
      // 128: invokestatic a/sQ.g (La/KN;La/gP;FFLa/Is;)V
      // 12b: aload 0
      // 12c: invokevirtual a/Of.c ()F
      // 12f: fstore 14
      // 131: fload 14
      // 133: fconst_0
      // 134: fcmpg
      // 135: ifgt 143
      // 138: return
      // 139: ldc2_w -6775913313577712688
      // 13c: lload 2
      // 13d: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: aload 1
      // 144: aload 0
      // 145: getfield a/Of.oS La/sQ;
      // 148: aload 0
      // 149: getfield a/Of.o5 La/M8;
      // 14c: invokevirtual a/M8.U ()Z
      // 14f: ifeq 16c
      // 152: sipush 25105
      // 155: ldc2_w 6058659269479002739
      // 158: lload 2
      // 159: lxor
      // 15a: invokedynamic h (IJ)Ljava/lang/String; bsm=a/Of.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: goto 179
      // 162: ldc2_w -6775913313577712688
      // 165: lload 2
      // 166: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: athrow
      // 16c: sipush 20690
      // 16f: ldc2_w 167997927846789302
      // 172: lload 2
      // 173: lxor
      // 174: invokedynamic h (IJ)Ljava/lang/String; bsm=a/Of.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: aload 10
      // 17b: invokevirtual a/sQ.E (Ljava/lang/String;La/a1;)La/gP;
      // 17e: aload 0
      // 17f: invokevirtual a/Of.V ()F
      // 182: aload 0
      // 183: invokevirtual a/Of.f ()F
      // 186: aload 9
      // 188: aload 12
      // 18a: ldc_w 0.7
      // 18d: fload 14
      // 18f: fmul
      // 190: f2d
      // 191: invokeinterface a/pD.c (D)La/pD; 3
      // 196: invokevirtual a/Po.q (La/pD;)La/Is;
      // 199: invokestatic a/sQ.g (La/KN;La/gP;FFLa/Is;)V
      // 19c: aload 0
      // 19d: getfield a/Of.oU La/a1;
      // 1a0: astore 15
      // 1a2: aload 0
      // 1a3: getfield a/Of.o5 La/M8;
      // 1a6: invokevirtual a/M8.U ()Z
      // 1a9: ifeq 1be
      // 1ac: aload 15
      // 1ae: ifnonnull 1c9
      // 1b1: goto 1be
      // 1b4: ldc2_w -6775913313577712688
      // 1b7: lload 2
      // 1b8: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: athrow
      // 1be: return
      // 1bf: ldc2_w -6775913313577712688
      // 1c2: lload 2
      // 1c3: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: athrow
      // 1c9: aload 9
      // 1cb: getstatic a/Of.oN La/IO;
      // 1ce: invokevirtual a/Po.A (La/IO;)La/pD;
      // 1d1: astore 16
      // 1d3: aload 16
      // 1d5: aload 8
      // 1d7: ifnull 1fc
      // 1da: instanceof a/sz
      // 1dd: ifeq 202
      // 1e0: goto 1ed
      // 1e3: ldc2_w -6775913313577712688
      // 1e6: lload 2
      // 1e7: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: athrow
      // 1ed: aload 16
      // 1ef: goto 1fc
      // 1f2: ldc2_w -6775913313577712688
      // 1f5: lload 2
      // 1f6: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: athrow
      // 1fc: invokestatic a/C0b.k (La/pD;)La/od;
      // 1ff: goto 205
      // 202: getstatic a/od.T La/od;
      // 205: astore 17
      // 207: aload 1
      // 208: aload 9
      // 20a: ldc 16.0
      // 20c: aload 0
      // 20d: getfield a/Of.oL La/sQ;
      // 210: sipush 13324
      // 213: ldc2_w 4868513638445851754
      // 216: lload 2
      // 217: lxor
      // 218: invokedynamic h (IJ)Ljava/lang/String; bsm=a/Of.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: aload 15
      // 21f: invokevirtual a/sQ.E (Ljava/lang/String;La/a1;)La/gP;
      // 222: getstatic a/od.t La/od;
      // 225: fload 14
      // 227: f2d
      // 228: invokevirtual a/od.k (D)La/od;
      // 22b: aload 12
      // 22d: fload 14
      // 22f: f2d
      // 230: invokeinterface a/pD.c (D)La/pD; 3
      // 235: bipush 6
      // 237: anewarray 231
      // 23a: dup_x1
      // 23b: swap
      // 23c: bipush 5
      // 23d: swap
      // 23e: aastore
      // 23f: dup_x1
      // 240: swap
      // 241: bipush 4
      // 242: swap
      // 243: aastore
      // 244: dup_x1
      // 245: swap
      // 246: bipush 3
      // 247: swap
      // 248: aastore
      // 249: dup_x1
      // 24a: swap
      // 24b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 24e: bipush 2
      // 24f: swap
      // 250: aastore
      // 251: dup_x1
      // 252: swap
      // 253: bipush 1
      // 254: swap
      // 255: aastore
      // 256: dup_x1
      // 257: swap
      // 258: bipush 0
      // 259: swap
      // 25a: aastore
      // 25b: invokestatic a/Of.D ([Ljava/lang/Object;)V
      // 25e: aload 1
      // 25f: aload 9
      // 261: ldc 172.0
      // 263: aload 0
      // 264: getfield a/Of.o_ La/sQ;
      // 267: sipush 27490
      // 26a: ldc2_w 722946809316211457
      // 26d: lload 2
      // 26e: lxor
      // 26f: invokedynamic h (IJ)Ljava/lang/String; bsm=a/Of.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: aload 15
      // 276: invokevirtual a/sQ.E (Ljava/lang/String;La/a1;)La/gP;
      // 279: getstatic a/od.Y La/od;
      // 27c: aload 17
      // 27e: ldc_w 0.22
      // 281: invokevirtual a/od.u (La/od;F)La/od;
      // 284: fload 14
      // 286: f2d
      // 287: invokevirtual a/od.k (D)La/od;
      // 28a: aload 16
      // 28c: fload 14
      // 28e: f2d
      // 28f: invokeinterface a/pD.c (D)La/pD; 3
      // 294: bipush 6
      // 296: anewarray 231
      // 299: dup_x1
      // 29a: swap
      // 29b: bipush 5
      // 29c: swap
      // 29d: aastore
      // 29e: dup_x1
      // 29f: swap
      // 2a0: bipush 4
      // 2a1: swap
      // 2a2: aastore
      // 2a3: dup_x1
      // 2a4: swap
      // 2a5: bipush 3
      // 2a6: swap
      // 2a7: aastore
      // 2a8: dup_x1
      // 2a9: swap
      // 2aa: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2ad: bipush 2
      // 2ae: swap
      // 2af: aastore
      // 2b0: dup_x1
      // 2b1: swap
      // 2b2: bipush 1
      // 2b3: swap
      // 2b4: aastore
      // 2b5: dup_x1
      // 2b6: swap
      // 2b7: bipush 0
      // 2b8: swap
      // 2b9: aastore
      // 2ba: invokestatic a/Of.D ([Ljava/lang/Object;)V
      // 2bd: return
      // try (29 -> 33): 34 a/Pl
      // try (31 -> 40): 41 a/Pl
      // try (38 -> 48): 49 a/Pl
      // try (45 -> 55): 56 a/Pl
      // try (53 -> 61): 61 a/Pl
      // try (81 -> 89): 90 a/Pl
      // try (86 -> 107): 107 a/Pl
      // try (141 -> 146): 146 a/Pl
      // try (150 -> 163): 163 a/Pl
      // try (190 -> 196): 197 a/Pl
      // try (194 -> 202): 202 a/Pl
      // try (210 -> 215): 216 a/Pl
      // try (213 -> 221): 222 a/Pl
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
      // 000: getstatic a/Of.bb J
      // 003: ldc2_w 98035738185407
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5795000138925545830
      // 00b: lload 2
      // 00c: invokedynamic Á (JJ)[La/AY; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 1
      // 014: aload 4
      // 016: ifnull 03d
      // 019: invokevirtual a/CFK.U ()La/n8;
      // 01c: getstatic a/n8.c La/n8;
      // 01f: if_acmpne 105
      // 022: goto 02f
      // 025: ldc2_w 5794834264045367884
      // 028: lload 2
      // 029: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: aload 1
      // 030: goto 03d
      // 033: ldc2_w 5794834264045367884
      // 036: lload 2
      // 037: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 4
      // 03f: ifnull 066
      // 042: invokevirtual a/CFK.S ()La/fS;
      // 045: getstatic a/fS.MOUSE_LEFT La/fS;
      // 048: if_acmpne 105
      // 04b: goto 058
      // 04e: ldc2_w 5794834264045367884
      // 051: lload 2
      // 052: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: aload 1
      // 059: goto 066
      // 05c: ldc2_w 5794834264045367884
      // 05f: lload 2
      // 060: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: invokevirtual a/CFK.s ()La/OB;
      // 069: aload 0
      // 06a: if_acmpne 105
      // 06d: aload 0
      // 06e: getfield a/Of.XF La/M8;
      // 071: aload 4
      // 073: ifnull 0a7
      // 076: goto 083
      // 079: ldc2_w 5794834264045367884
      // 07c: lload 2
      // 07d: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: invokevirtual a/M8.U ()Z
      // 086: ifeq 105
      // 089: goto 096
      // 08c: ldc2_w 5794834264045367884
      // 08f: lload 2
      // 090: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 0
      // 097: getfield a/Of.o5 La/M8;
      // 09a: goto 0a7
      // 09d: ldc2_w 5794834264045367884
      // 0a0: lload 2
      // 0a1: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: invokevirtual a/M8.U ()Z
      // 0aa: aload 4
      // 0ac: ifnull 0e5
      // 0af: ifeq 105
      // 0b2: goto 0bf
      // 0b5: ldc2_w 5794834264045367884
      // 0b8: lload 2
      // 0b9: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 1
      // 0c0: aload 4
      // 0c2: ifnull 0e9
      // 0c5: goto 0d2
      // 0c8: ldc2_w 5794834264045367884
      // 0cb: lload 2
      // 0cc: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: invokevirtual a/CFK.B ()F
      // 0d5: ldc 91.04445
      // 0d7: fcmpg
      // 0d8: goto 0e5
      // 0db: ldc2_w 5794834264045367884
      // 0de: lload 2
      // 0df: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: iflt 105
      // 0e8: aload 1
      // 0e9: invokevirtual a/CFK.B ()F
      // 0ec: aload 4
      // 0ee: ifnull 114
      // 0f1: ldc_w 128.31999
      // 0f4: fcmpl
      // 0f5: ifle 110
      // 0f8: goto 105
      // 0fb: ldc2_w 5794834264045367884
      // 0fe: lload 2
      // 0ff: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: return
      // 106: ldc2_w 5794834264045367884
      // 109: lload 2
      // 10a: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 1
      // 111: invokevirtual a/CFK.b ()F
      // 114: aload 4
      // 116: ifnull 184
      // 119: ldc 172.0
      // 11b: fcmpl
      // 11c: iflt 173
      // 11f: goto 12c
      // 122: ldc2_w 5794834264045367884
      // 125: lload 2
      // 126: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: aload 1
      // 12d: invokevirtual a/CFK.b ()F
      // 130: ldc_w 312.0
      // 133: aload 4
      // 135: ifnull 198
      // 138: goto 145
      // 13b: ldc2_w 5794834264045367884
      // 13e: lload 2
      // 13f: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: fcmpg
      // 146: ifgt 173
      // 149: goto 156
      // 14c: ldc2_w 5794834264045367884
      // 14f: lload 2
      // 150: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: aload 1
      // 157: invokevirtual a/CFK.c ()V
      // 15a: aload 4
      // 15c: aload 0
      // 15d: getfield a/Of.on La/fL;
      // 160: invokevirtual a/fL.j ()V
      // 163: ifnonnull 1de
      // 166: goto 173
      // 169: ldc2_w 5794834264045367884
      // 16c: lload 2
      // 16d: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: aload 1
      // 174: invokevirtual a/CFK.b ()F
      // 177: goto 184
      // 17a: ldc2_w 5794834264045367884
      // 17d: lload 2
      // 17e: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: athrow
      // 184: aload 4
      // 186: ifnull 1bf
      // 189: ldc 16.0
      // 18b: goto 198
      // 18e: ldc2_w 5794834264045367884
      // 191: lload 2
      // 192: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: fcmpl
      // 199: iflt 1de
      // 19c: aload 1
      // 19d: aload 4
      // 19f: ifnull 1d4
      // 1a2: goto 1af
      // 1a5: ldc2_w 5794834264045367884
      // 1a8: lload 2
      // 1a9: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: athrow
      // 1af: invokevirtual a/CFK.b ()F
      // 1b2: goto 1bf
      // 1b5: ldc2_w 5794834264045367884
      // 1b8: lload 2
      // 1b9: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: ldc_w 156.0
      // 1c2: fcmpg
      // 1c3: ifgt 1de
      // 1c6: aload 1
      // 1c7: goto 1d4
      // 1ca: ldc2_w 5794834264045367884
      // 1cd: lload 2
      // 1ce: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: athrow
      // 1d4: invokevirtual a/CFK.c ()V
      // 1d7: aload 0
      // 1d8: getfield a/Of.oA La/fL;
      // 1db: invokevirtual a/fL.j ()V
      // 1de: return
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (25 -> 30): 31 a/Pl
      // try (27 -> 36): 37 a/Pl
      // try (41 -> 48): 49 a/Pl
      // try (44 -> 55): 56 a/Pl
      // try (53 -> 62): 63 a/Pl
      // try (67 -> 71): 72 a/Pl
      // try (70 -> 79): 80 a/Pl
      // try (76 -> 87): 88 a/Pl
      // try (94 -> 100): 101 a/Pl
      // try (97 -> 106): 106 a/Pl
      // try (112 -> 117): 118 a/Pl
      // try (114 -> 127): 128 a/Pl
      // try (122 -> 134): 135 a/Pl
      // try (132 -> 146): 147 a/Pl
      // try (139 -> 153): 154 a/Pl
      // try (158 -> 161): 162 a/Pl
      // try (166 -> 171): 172 a/Pl
      // try (168 -> 177): 178 a/Pl
      // try (182 -> 186): 187 a/Pl
   }

   private static void D(Object[] var0) {
      gP var1 = (gP)var0[3];
      float var6 = (Float)var0[2];
      Po var2 = (Po)var0[1];
      KN var5 = (KN)var0[0];
      var5.R(var6, 91.04445F, 140.0F, 37.275543F, o7, var2.q(Km.s((od)var0[4])));
      sQ.g(var5, var1, var6 + (140.0F - var1.o()) / 2.0F, 91.04445F + (37.275543F - sQ.n(var1)) / 2.0F, var2.q((pD)var0[5]));
   }

   private String h(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = bb ^ var2;
      long var4 = var2 ^ 22508325777556L;
      this.J(new Object[]{var4});
      return this.oO;
   }

   private String J(Object[] param1) {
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
      // 00c: getstatic a/Of.bb J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w 8812019220837053255
      // 015: lload 2
      // 016: invokedynamic Á (JJ)[La/AY; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: aload 0
      // 01c: getfield a/Of.oB La/MW;
      // 01f: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 022: checkcast a/gJ
      // 025: astore 5
      // 027: astore 4
      // 029: aload 5
      // 02b: aload 4
      // 02d: ifnull 050
      // 030: ifnonnull 04e
      // 033: goto 040
      // 036: ldc2_w 8811871189400590445
      // 039: lload 2
      // 03a: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: aconst_null
      // 041: goto 053
      // 044: ldc2_w 8811871189400590445
      // 047: lload 2
      // 048: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 5
      // 050: invokevirtual a/gJ.I ()[I
      // 053: astore 6
      // 055: lconst_1
      // 056: lload 2
      // 057: lcmp
      // 058: ifge 0d3
      // 05b: aload 4
      // 05d: ifnull 0d3
      // 060: aload 6
      // 062: aload 0
      // 063: getfield a/Of.oY [I
      // 066: if_acmpne 0a3
      // 069: goto 076
      // 06c: ldc2_w 8811871189400590445
      // 06f: lload 2
      // 070: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 0
      // 077: aload 4
      // 079: ifnull 148
      // 07c: goto 089
      // 07f: ldc2_w 8811871189400590445
      // 082: lload 2
      // 083: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: getfield a/Of.oV Z
      // 08c: aload 0
      // 08d: getfield a/Of.o5 La/M8;
      // 090: invokevirtual a/M8.U ()Z
      // 093: if_icmpeq 147
      // 096: goto 0a3
      // 099: ldc2_w 8811871189400590445
      // 09c: lload 2
      // 09d: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: aload 6
      // 0a6: aload 4
      // 0a8: ifnull 0ea
      // 0ab: goto 0b8
      // 0ae: ldc2_w 8811871189400590445
      // 0b1: lload 2
      // 0b2: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: putfield a/Of.oY [I
      // 0bb: aload 0
      // 0bc: aload 0
      // 0bd: getfield a/Of.o5 La/M8;
      // 0c0: invokevirtual a/M8.U ()Z
      // 0c3: putfield a/Of.oV Z
      // 0c6: goto 0d3
      // 0c9: ldc2_w 8811871189400590445
      // 0cc: lload 2
      // 0cd: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: aload 0
      // 0d4: aload 6
      // 0d6: ifnonnull 0e8
      // 0d9: ldc ""
      // 0db: goto 0ed
      // 0de: ldc2_w 8811871189400590445
      // 0e1: lload 2
      // 0e2: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 6
      // 0ea: invokestatic a/cb.p ([I)Ljava/lang/String;
      // 0ed: putfield a/Of.oO Ljava/lang/String;
      // 0f0: aload 0
      // 0f1: aload 0
      // 0f2: aload 4
      // 0f4: ifnull 12f
      // 0f7: getfield a/Of.oV Z
      // 0fa: ifeq 12e
      // 0fd: goto 10a
      // 100: ldc2_w 8811871189400590445
      // 103: lload 2
      // 104: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: aload 0
      // 10b: getfield a/Of.oO Ljava/lang/String;
      // 10e: sipush 18927
      // 111: ldc2_w 8870170969530237495
      // 114: lload 2
      // 115: lxor
      // 116: invokedynamic h (IJ)Ljava/lang/String; bsm=a/Of.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: swap
      // 11c: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 121: goto 144
      // 124: ldc2_w 8811871189400590445
      // 127: lload 2
      // 128: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/Of.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: aload 0
      // 12f: getfield a/Of.oO Ljava/lang/String;
      // 132: sipush 291
      // 135: ldc2_w 8120295456982387449
      // 138: lload 2
      // 139: lxor
      // 13a: invokedynamic h (IJ)Ljava/lang/String; bsm=a/Of.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 144: putfield a/Of.o6 Ljava/lang/String;
      // 147: aload 0
      // 148: getfield a/Of.o6 Ljava/lang/String;
      // 14b: areturn
      // try (21 -> 25): 26 a/Pl
      // try (24 -> 32): 32 a/Pl
      // try (43 -> 49): 50 a/Pl
      // try (45 -> 57): 58 a/Pl
      // try (54 -> 67): 68 a/Pl
      // try (62 -> 76): 77 a/Pl
      // try (72 -> 87): 88 a/Pl
      // try (92 -> 97): 97 a/Pl
      // try (103 -> 110): 111 a/Pl
      // try (108 -> 125): 125 a/Pl
   }

   static {
      p();
      long var11 = bb ^ 50439571541106L;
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
      String var17 = "v¼,\u0099F,\u0015\"Õ\u0093.):[XO0\u0004õ0¥\u008de\u008cëÖ,Ýrëã!\u0095o\u009dò\u0015©\u009coJK\u0084Ä\u009f\u0004©ê¡no/Ioè×\u0010Ç¬ Åc´È30÷Z«/×3ÍÖE\u001a\u00172£æ\u001f\u0097¡ ´\u0093\u0007\u001c\u0010\u0095\u0006Æ\u008c\tô\u001eªÕ\u008ak».©Wê³hy¿ãIÅä-8\u001f7BñLJCµ#¤íåCYË@\u0001IÄß½Ý \u000f\u0080\u0001\u001fd%\u008bke«;ùXCN&A;åó_è_Nj3\u009c7\u001f j<í";
      int var19 = "v¼,\u0099F,\u0015\"Õ\u0093.):[XO0\u0004õ0¥\u008de\u008cëÖ,Ýrëã!\u0095o\u009dò\u0015©\u009coJK\u0084Ä\u009f\u0004©ê¡no/Ioè×\u0010Ç¬ Åc´È30÷Z«/×3ÍÖE\u001a\u00172£æ\u001f\u0097¡ ´\u0093\u0007\u001c\u0010\u0095\u0006Æ\u008c\tô\u001eªÕ\u008ak».©Wê³hy¿ãIÅä-8\u001f7BñLJCµ#¤íåCYË@\u0001IÄß½Ý \u000f\u0080\u0001\u001fd%\u008bke«;ùXCN&A;åó_è_Nj3\u009c7\u001f j<í"
         .length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     db = var20;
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
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\u001a9\u0091ÅeX\u0006¦êÈÀ\u001b9\u0091zÜ";
                     int var5 = "\u001a9\u0091ÅeX\u0006¦êÈÀ\u001b9\u0091zÜ".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     ib = var6;
                     kb = new ConcurrentHashMap();
                     ou = d<"i">(11123, var11 ^ 4439534494137030077L);
                     o7 = G4.k(18.637772F);
                     oQ = new IO(c1.n, 1.0F);
                     oN = new IO(c1.p, 1.0F);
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

                  var17 = "\u0094Mö¨w'd`Uó%\u008c\u009e¸òäÔ\u001c\u0014T\u0097?ä#0ñ\u008b\u0002\u0018s¡Àô´ºAÄ\u008fJÀ[Ø\u0094¨\u0091:\u0012ù\u001076Â\u009f,Ow¶³¢à·I¸\u0083b";
                  var19 = "\u0094Mö¨w'd`Uó%\u008c\u009e¸òäÔ\u001c\u0014T\u0097?ä#0ñ\u008b\u0002\u0018s¡Àô´ºAÄ\u008fJÀ[Ø\u0094¨\u0091:\u0012ù\u001076Â\u009f,Ow¶³¢à·I¸\u0083b"
                     .length();
                  var16 = '0';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12691;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = eb.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])gb.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            gb.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Of", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = db[var5].getBytes("ISO-8859-1");
      String var13 = b(((Cipher)var4[0]).doFinal(var9));
      var10000 = eb.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String b(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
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
         throw new RuntimeException("a/Of" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27754;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = kb.get(var14);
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
         throw new RuntimeException("a/Of", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = kb.putIfAbsent(var14, var17);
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

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/Of" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 27;
         case 1 -> 63;
         case 2 -> 45;
         case 3 -> 56;
         case 4 -> 46;
         case 5 -> 53;
         case 6 -> 58;
         case 7 -> 35;
         case 8 -> 10;
         case 9 -> 16;
         case 10 -> 4;
         case 11 -> 54;
         case 12 -> 3;
         case 13 -> 42;
         case 14 -> 37;
         case 15 -> 38;
         case 16 -> 48;
         case 17 -> 40;
         case 18 -> 20;
         case 19 -> 25;
         case 20 -> 9;
         case 21 -> 62;
         case 22 -> 15;
         case 23 -> 44;
         case 24 -> 51;
         case 25 -> 47;
         case 26 -> 49;
         case 27 -> 32;
         case 28 -> 13;
         case 29 -> 57;
         case 30 -> 41;
         case 31 -> 6;
         case 32 -> 19;
         case 33 -> 7;
         case 34 -> 61;
         case 35 -> 55;
         case 36 -> 1;
         case 37 -> 59;
         case 38 -> 12;
         case 39 -> 50;
         case 40 -> 2;
         case 41 -> 14;
         case 42 -> 5;
         case 43 -> 23;
         case 44 -> 24;
         case 45 -> 33;
         case 46 -> 21;
         case 47 -> 60;
         case 48 -> 52;
         case 49 -> 34;
         case 50 -> 36;
         case 51 -> 22;
         case 52 -> 29;
         case 53 -> 30;
         case 54 -> 18;
         case 55 -> 26;
         case 56 -> 43;
         case 57 -> 39;
         case 58 -> 31;
         case 59 -> 0;
         case 60 -> 11;
         case 61 -> 28;
         case 62 -> 17;
         default -> 8;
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
      rb[0] = "q\u0012%Q";
      rb[1] = "uPx=";
      rb[2] = ",<\u0017y)";
      rb[3] = ",D+i\u0014;L";
      rb[4] = ",5`a";
      rb[5] = boolean.class;
      sb[5] = "java/lang/Boolean";
      rb[6] = "|Z\u0006\u001b\tN\u001c";
      rb[7] = void.class;
      sb[7] = "java/lang/Void";
      rb[8] = ";~zJ\\\t0qk\u0005=\u0007;zo_";
      rb[9] = "\u0014`l}F3\u0014/a\u0007E\r\u000fhq=C<\u0005nd\u0007Tw\u0006(o6^q\u0013\u0012";
      rb[10] = "2\u0012f@\u0007\u00042\u0017u]wE\u000bTaC\u0010Ij\u0006=\u001e\u001257\u0018i\u001d\u0015\\y\u000f|\\w";
      rb[11] = "\u0016\u0018d<\u000eJ\u0016\u001dw!~\u001a/^c?\u0019\u0007N\f?b\u001b{";
      rb[12] = "-N_'4,fMH\u007fV,\u0016\u0018\t#-uxE\n .L";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = rb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(sb[var4], false, Of.class.getClassLoader());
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
            var12 = j(576476828718365L, 0L);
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
            var23 = j(576476828718365L, 0L);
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
            var23 = j(576476828718365L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'a' && var8 != 203 && var8 != 's' && var8 != 'w') {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)rb[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'N') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 193) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)rb[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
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
         throw new RuntimeException("a/Of" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
