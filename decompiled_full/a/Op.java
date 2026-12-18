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

public class Op extends OB {
   private static final int CN;
   private static final float C1 = 4.0F;
   private static final float CQ = 5.4F;
   private static final float CO = 6.0F;
   private static final float CW = 2.0F;
   private static final float CK = 10.0F;
   private static final float Cv = 10.0F;
   private static final G4 C7;
   private static final int[] CF;
   private static final vQ CB;
   private static final vQ CA;
   public final Mo Cu;
   public final MW<od> Cl;
   private final kp CX;
   private final gP Cn;
   private final V4 Co;
   private @Nullable Po Cz;
   private @Nullable a1 Cf;
   private @Nullable f Ce;
   private @Nullable Le CH;
   private @Nullable Ln CI;
   private final Is[] Ch;
   private int C_;
   private float Cg;
   private int Cp;
   private static final long ab = odd.wF(MethodHandles.lookup().lookupClass());
   private static final String bb;
   private static final long[] db;
   private static final ConcurrentMap eb;
   private static final Map gb;
   private static final Object[] ib = new Object[7];
   private static final String[] kb = new String[7];

   public Op() {
      long var1 = ab ^ 7574105862655L;
      super();
      this.Cu = new Mo(this, 0, Kw.e);
      this.Cl = new MW<>(this, od.T, Kw.H);
      this.CX = new kp(b<"i">(20834, 6346051398181390052L ^ var1));
      this.Cn = new gP();
      this.Co = new V4(this);
      this.Ch = new Is[3];
      this.Cg = Float.NaN;
      this.Cp = b<"i">(27731, 6307029136057154523L ^ var1);
   }

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      long var5 = ab ^ 41295248245140L;
      this.Cz = var4;
      this.Cf = var4.Y(tG.Z, 14.0F, fQ.I, false, b<"i">(25813, 2211991159150691122L ^ var5));
      this.Cp = b<"i">(27731, 6307065848146185136L ^ var5);
      this.C_ = b<"i">(24138, 2029144247119346086L ^ var5);
      this.h();
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Op.ab J
      // 03: ldc2_w 122711799821378
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 53691127251709
      // 0f: lxor
      // 10: lstore 7
      // 12: pop2
      // 13: ldc2_w -9073078732266294020
      // 16: lload 5
      // 18: invokedynamic Ì (JJ)[I bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: aload 0
      // 1e: getfield a/Op.Cf La/a1;
      // 21: astore 10
      // 23: astore 9
      // 25: aload 10
      // 27: ifnull 98
      // 2a: aload 0
      // 2b: aload 9
      // 2d: ifnonnull 8e
      // 30: goto 3e
      // 33: ldc2_w -9073311808188180210
      // 36: lload 5
      // 38: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: getfield a/Op.Cp I
      // 41: aload 0
      // 42: getfield a/Op.Cu La/Mo;
      // 45: invokevirtual a/Mo.G ()I
      // 48: if_icmpeq 98
      // 4b: goto 59
      // 4e: ldc2_w -9073311808188180210
      // 51: lload 5
      // 53: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 0
      // 5a: getfield a/Op.CX La/kp;
      // 5d: aload 0
      // 5e: getfield a/Op.Cu La/Mo;
      // 61: invokevirtual a/Mo.G ()I
      // 64: getstatic a/Op.bb Ljava/lang/String;
      // 67: invokedynamic makeConcatWithConstants (ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 6c: invokevirtual a/kp.F (Ljava/lang/CharSequence;)V
      // 6f: aload 0
      // 70: getfield a/Op.Cn La/gP;
      // 73: aload 0
      // 74: getfield a/Op.CX La/kp;
      // 77: aload 10
      // 79: ldc Infinity
      // 7b: invokevirtual a/gP.b (La/kp;La/a1;F)Z
      // 7e: pop
      // 7f: aload 0
      // 80: goto 8e
      // 83: ldc2_w -9073311808188180210
      // 86: lload 5
      // 88: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: aload 0
      // 8f: getfield a/Op.Cu La/Mo;
      // 92: invokevirtual a/Mo.G ()I
      // 95: putfield a/Op.Cp I
      // 98: ldc 30.2
      // 9a: fstore 11
      // 9c: fload 11
      // 9e: aload 10
      // a0: ifnonnull b2
      // a3: fconst_0
      // a4: goto b9
      // a7: ldc2_w -9073311808188180210
      // aa: lload 5
      // ac: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: athrow
      // b2: aload 0
      // b3: getfield a/Op.Cn La/gP;
      // b6: invokevirtual a/gP.o ()F
      // b9: invokestatic java/lang/Math.max (FF)F
      // bc: fstore 12
      // be: aload 0
      // bf: fload 12
      // c1: fload 1
      // c2: fload 2
      // c3: invokestatic java/lang/Math.clamp (FFF)F
      // c6: ldc 30.0
      // c8: fload 3
      // c9: fload 4
      // cb: invokestatic java/lang/Math.clamp (FFF)F
      // ce: invokevirtual a/Op.I (FF)V
      // d1: aload 0
      // d2: lload 7
      // d4: bipush 1
      // d5: anewarray 254
      // d8: dup_x2
      // d9: dup_x2
      // da: pop
      // db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // de: bipush 0
      // df: swap
      // e0: aastore
      // e1: invokevirtual a/Op.E ([Ljava/lang/Object;)V
      // e4: return
      // try (17 -> 22): 23 a/Pl
      // try (19 -> 32): 33 a/Pl
      // try (27 -> 54): 55 a/Pl
      // try (65 -> 70): 70 a/Pl
   }

   @Override
   protected int W() {
      return 0;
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
      // 000: getstatic a/Op.ab J
      // 003: ldc2_w 82886100178851
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6776556176593152227
      // 00b: lload 2
      // 00c: invokedynamic Ì (JJ)[I bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/Op.Cz La/Po;
      // 015: astore 5
      // 017: astore 4
      // 019: aload 5
      // 01b: ifnonnull 029
      // 01e: return
      // 01f: ldc2_w -6776727755311269137
      // 022: lload 2
      // 023: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: athrow
      // 029: aload 0
      // 02a: aload 4
      // 02c: ifnonnull 051
      // 02f: getfield a/Op.CH La/Le;
      // 032: ifnonnull 050
      // 035: goto 042
      // 038: ldc2_w -6776727755311269137
      // 03b: lload 2
      // 03c: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: fconst_0
      // 043: goto 057
      // 046: ldc2_w -6776727755311269137
      // 049: lload 2
      // 04a: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: aload 0
      // 051: getfield a/Op.CH La/Le;
      // 054: invokevirtual a/Le.D ()F
      // 057: fstore 6
      // 059: aload 0
      // 05a: aload 4
      // 05c: ifnonnull 08d
      // 05f: getfield a/Op.CI La/Ln;
      // 062: ifnonnull 08c
      // 065: goto 072
      // 068: ldc2_w -6776727755311269137
      // 06b: lload 2
      // 06c: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 0
      // 073: getfield a/Op.Cl La/MW;
      // 076: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 079: checkcast a/od
      // 07c: invokevirtual a/od.m ()I
      // 07f: goto 093
      // 082: ldc2_w -6776727755311269137
      // 085: lload 2
      // 086: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 0
      // 08d: getfield a/Op.CI La/Ln;
      // 090: invokevirtual a/Ln.q ()I
      // 093: istore 7
      // 095: aload 0
      // 096: getfield a/Op.C_ I
      // 099: aload 4
      // 09b: ifnonnull 0fe
      // 09e: iload 7
      // 0a0: if_icmpne 0ef
      // 0a3: goto 0b0
      // 0a6: ldc2_w -6776727755311269137
      // 0a9: lload 2
      // 0aa: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: aload 0
      // 0b1: getfield a/Op.Cg F
      // 0b4: fload 6
      // 0b6: fcmpl
      // 0b7: aload 4
      // 0b9: ifnonnull 0fe
      // 0bc: goto 0c9
      // 0bf: ldc2_w -6776727755311269137
      // 0c2: lload 2
      // 0c3: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: ifne 0ef
      // 0cc: goto 0d9
      // 0cf: ldc2_w -6776727755311269137
      // 0d2: lload 2
      // 0d3: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 0
      // 0da: getfield a/Op.Ch [La/Is;
      // 0dd: bipush 0
      // 0de: aaload
      // 0df: ifnonnull 168
      // 0e2: goto 0ef
      // 0e5: ldc2_w -6776727755311269137
      // 0e8: lload 2
      // 0e9: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: iload 7
      // 0f1: goto 0fe
      // 0f4: ldc2_w -6776727755311269137
      // 0f7: lload 2
      // 0f8: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: invokestatic a/od.A (I)La/od;
      // 101: astore 8
      // 103: aload 0
      // 104: getfield a/Op.Ch [La/Is;
      // 107: bipush 0
      // 108: aload 5
      // 10a: aload 8
      // 10c: fload 6
      // 10e: fconst_0
      // 10f: fconst_1
      // 110: invokestatic java/lang/Math.clamp (FFF)F
      // 113: f2d
      // 114: invokevirtual a/od.k (D)La/od;
      // 117: invokestatic a/Km.s (La/od;)La/Wi;
      // 11a: invokevirtual a/Po.q (La/pD;)La/Is;
      // 11d: aastore
      // 11e: aload 0
      // 11f: getfield a/Op.Ch [La/Is;
      // 122: bipush 1
      // 123: aload 5
      // 125: aload 8
      // 127: fconst_1
      // 128: fload 6
      // 12a: fsub
      // 12b: fconst_0
      // 12c: fconst_1
      // 12d: invokestatic java/lang/Math.clamp (FFF)F
      // 130: f2d
      // 131: invokevirtual a/od.k (D)La/od;
      // 134: invokestatic a/Km.s (La/od;)La/Wi;
      // 137: invokevirtual a/Po.q (La/pD;)La/Is;
      // 13a: aastore
      // 13b: aload 0
      // 13c: getfield a/Op.Ch [La/Is;
      // 13f: bipush 2
      // 140: aload 5
      // 142: aload 8
      // 144: ldc_w 0.2
      // 147: fconst_1
      // 148: fload 6
      // 14a: fsub
      // 14b: fconst_0
      // 14c: fconst_1
      // 14d: invokestatic java/lang/Math.clamp (FFF)F
      // 150: fmul
      // 151: f2d
      // 152: invokevirtual a/od.k (D)La/od;
      // 155: invokestatic a/Km.s (La/od;)La/Wi;
      // 158: invokevirtual a/Po.q (La/pD;)La/Is;
      // 15b: aastore
      // 15c: aload 0
      // 15d: iload 7
      // 15f: putfield a/Op.C_ I
      // 162: aload 0
      // 163: fload 6
      // 165: putfield a/Op.Cg F
      // 168: ldc_w 8.0
      // 16b: fload 6
      // 16d: fmul
      // 16e: fstore 8
      // 170: fload 6
      // 172: fconst_0
      // 173: fcmpl
      // 174: dup
      // 175: istore 10
      // 177: aload 4
      // 179: ifnonnull 1c0
      // 17c: ifle 1a3
      // 17f: goto 18c
      // 182: ldc2_w -6776727755311269137
      // 185: lload 2
      // 186: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: iload 10
      // 18e: sipush 23213
      // 191: ldc2_w 710830999878757240
      // 194: lload 2
      // 195: lxor
      // 196: invokedynamic i (IJ)I bsm=a/Op.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: ixor
      // 19c: istore 11
      // 19e: aload 4
      // 1a0: ifnull 35a
      // 1a3: iload 10
      // 1a5: sipush 17061
      // 1a8: ldc2_w 115033285254804345
      // 1ab: lload 2
      // 1ac: lxor
      // 1ad: invokedynamic i (IJ)I bsm=a/Op.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: ixor
      // 1b3: goto 1c0
      // 1b6: ldc2_w -6776727755311269137
      // 1b9: lload 2
      // 1ba: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: athrow
      // 1c0: istore 11
      // 1c2: aload 4
      // 1c4: ifnull 35a
      // 1c7: aload 0
      // 1c8: getfield a/Op.Cn La/gP;
      // 1cb: invokevirtual a/gP.z ()I
      // 1ce: aload 4
      // 1d0: ifnonnull 21a
      // 1d3: goto 1e0
      // 1d6: ldc2_w -6776727755311269137
      // 1d9: lload 2
      // 1da: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: athrow
      // 1e0: dup
      // 1e1: istore 10
      // 1e3: ifle 1fd
      // 1e6: iload 10
      // 1e8: sipush 23439
      // 1eb: ldc2_w 91384827747691100
      // 1ee: lload 2
      // 1ef: lxor
      // 1f0: invokedynamic i (IJ)I bsm=a/Op.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: ixor
      // 1f6: istore 11
      // 1f8: aload 4
      // 1fa: ifnull 35a
      // 1fd: iload 10
      // 1ff: sipush 25591
      // 202: ldc2_w 6315499369862582831
      // 205: lload 2
      // 206: lxor
      // 207: invokedynamic i (IJ)I bsm=a/Op.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ixor
      // 20d: goto 21a
      // 210: ldc2_w -6776727755311269137
      // 213: lload 2
      // 214: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: athrow
      // 21a: istore 11
      // 21c: aload 4
      // 21e: ifnull 35a
      // 221: aload 0
      // 222: getfield a/Op.Cn La/gP;
      // 225: invokevirtual a/gP.i ()F
      // 228: aload 0
      // 229: getfield a/Op.Cn La/gP;
      // 22c: invokevirtual a/gP.I ()I
      // 22f: i2f
      // 230: fdiv
      // 231: aload 0
      // 232: getfield a/Op.Cn La/gP;
      // 235: invokevirtual a/gP.B ()F
      // 238: fsub
      // 239: fstore 9
      // 23b: aload 1
      // 23c: aload 0
      // 23d: getfield a/Op.Cn La/gP;
      // 240: fload 8
      // 242: ldc 10.0
      // 244: fload 9
      // 246: fsub
      // 247: aload 0
      // 248: getfield a/Op.Ch [La/Is;
      // 24b: bipush 0
      // 24c: aaload
      // 24d: invokeinterface a/KN.T (La/gP;FFLa/Is;)V 5
      // 252: fload 6
      // 254: fconst_1
      // 255: fcmpg
      // 256: dup
      // 257: aload 4
      // 259: ifnonnull 294
      // 25c: istore 10
      // 25e: ifge 278
      // 261: iload 10
      // 263: sipush 5362
      // 266: ldc2_w 1797377046877250859
      // 269: lload 2
      // 26a: lxor
      // 26b: invokedynamic i (IJ)I bsm=a/Op.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: ixor
      // 271: istore 11
      // 273: aload 4
      // 275: ifnull 35a
      // 278: iload 10
      // 27a: sipush 8207
      // 27d: ldc2_w 7796132364081172953
      // 280: lload 2
      // 281: lxor
      // 282: invokedynamic i (IJ)I bsm=a/Op.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: goto 294
      // 28a: ldc2_w -6776727755311269137
      // 28d: lload 2
      // 28e: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: athrow
      // 294: ixor
      // 295: istore 11
      // 297: aload 4
      // 299: ifnull 35a
      // 29c: bipush 0
      // 29d: istore 9
      // 29f: iload 9
      // 2a1: bipush 4
      // 2a2: if_icmpge 2ec
      // 2a5: aload 0
      // 2a6: aload 1
      // 2a7: iload 9
      // 2a9: fload 8
      // 2ab: aload 0
      // 2ac: getfield a/Op.Ch [La/Is;
      // 2af: aload 4
      // 2b1: ifnonnull 32e
      // 2b4: bipush 2
      // 2b5: aaload
      // 2b6: bipush 4
      // 2b7: anewarray 254
      // 2ba: dup_x1
      // 2bb: swap
      // 2bc: bipush 3
      // 2bd: swap
      // 2be: aastore
      // 2bf: dup_x1
      // 2c0: swap
      // 2c1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2c4: bipush 2
      // 2c5: swap
      // 2c6: aastore
      // 2c7: dup_x1
      // 2c8: swap
      // 2c9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2cc: bipush 1
      // 2cd: swap
      // 2ce: aastore
      // 2cf: dup_x1
      // 2d0: swap
      // 2d1: bipush 0
      // 2d2: swap
      // 2d3: aastore
      // 2d4: invokevirtual a/Op.V ([Ljava/lang/Object;)V
      // 2d7: aload 4
      // 2d9: iinc 9 1
      // 2dc: ifnull 29f
      // 2df: goto 2ec
      // 2e2: ldc2_w -6776727755311269137
      // 2e5: lload 2
      // 2e6: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: athrow
      // 2ec: bipush 0
      // 2ed: istore 9
      // 2ef: iload 9
      // 2f1: bipush 4
      // 2f2: if_icmpge 359
      // 2f5: aload 0
      // 2f6: aload 4
      // 2f8: ifnonnull 325
      // 2fb: getfield a/Op.Cu La/Mo;
      // 2fe: invokevirtual a/Mo.G ()I
      // 301: getstatic a/Op.CF [I
      // 304: iload 9
      // 306: iaload
      // 307: if_icmpge 351
      // 30a: goto 317
      // 30d: ldc2_w -6776727755311269137
      // 310: lload 2
      // 311: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 316: athrow
      // 317: aload 0
      // 318: goto 325
      // 31b: ldc2_w -6776727755311269137
      // 31e: lload 2
      // 31f: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: athrow
      // 325: aload 1
      // 326: iload 9
      // 328: fload 8
      // 32a: aload 0
      // 32b: getfield a/Op.Ch [La/Is;
      // 32e: bipush 1
      // 32f: aaload
      // 330: bipush 4
      // 331: anewarray 254
      // 334: dup_x1
      // 335: swap
      // 336: bipush 3
      // 337: swap
      // 338: aastore
      // 339: dup_x1
      // 33a: swap
      // 33b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 33e: bipush 2
      // 33f: swap
      // 340: aastore
      // 341: dup_x1
      // 342: swap
      // 343: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 346: bipush 1
      // 347: swap
      // 348: aastore
      // 349: dup_x1
      // 34a: swap
      // 34b: bipush 0
      // 34c: swap
      // 34d: aastore
      // 34e: invokevirtual a/Op.V ([Ljava/lang/Object;)V
      // 351: iinc 9 1
      // 354: aload 4
      // 356: ifnull 2ef
      // 359: return
      // 35a: iload 11
      // 35c: iload 10
      // 35e: ixor
      // 35f: sipush 25591
      // 362: ldc2_w 6315499369862582831
      // 365: lload 2
      // 366: lxor
      // 367: invokedynamic i (IJ)I bsm=a/Op.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: ixor
      // 36d: tableswitch 39 0 5 -283 -422 -283 -209 -20 -332
      // 394: aconst_null
      // 395: athrow
      // try (11 -> 14): 14 a/Pl
      // try (18 -> 23): 24 a/Pl
      // try (21 -> 30): 30 a/Pl
      // try (38 -> 43): 44 a/Pl
      // try (41 -> 54): 54 a/Pl
      // try (62 -> 68): 69 a/Pl
      // try (66 -> 79): 80 a/Pl
      // try (73 -> 85): 86 a/Pl
      // try (84 -> 95): 96 a/Pl
      // try (90 -> 101): 102 a/Pl
      // try (171 -> 174): 175 a/Pl
      // try (187 -> 196): 197 a/Pl
      // try (202 -> 209): 210 a/Pl
      // try (225 -> 234): 235 a/Pl
      // try (283 -> 291): 292 a/Pl
      // try (305 -> 343): 344 a/Pl
      // try (353 -> 362): 363 a/Pl
      // try (356 -> 368): 369 a/Pl
   }

   private void V(Object[] var1) {
      int var5 = (Integer)var1[1];
      float var4 = (Float)var1[2];
      float var6 = 6.0F + 2.0F * var5;
      float var7 = 12.0F;
      ((KN)var1[0]).R(10.0F + var4 + var5 * 5.4F, 10.0F + var7 - var6, 4.0F, var6, C7, (Is)var1[3]);
   }

   private void E(Object[] param1) {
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
      // 0c: getstatic a/Op.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -5278505709064585129
      // 15: lload 2
      // 16: invokedynamic Ì (JJ)[I bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: invokevirtual a/Op.q ()La/f;
      // 1f: astore 5
      // 21: astore 4
      // 23: aload 5
      // 25: aload 4
      // 27: ifnonnull 3c
      // 2a: ifnull 5a
      // 2d: goto 3a
      // 30: ldc2_w -5278756376097706587
      // 33: lload 2
      // 34: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 5
      // 3c: aload 4
      // 3e: lload 2
      // 3f: lconst_0
      // 40: lcmp
      // 41: ifle 6b
      // 44: ifnonnull 69
      // 47: invokevirtual a/f.E ()Z
      // 4a: ifeq 65
      // 4d: goto 5a
      // 50: ldc2_w -5278756376097706587
      // 53: lload 2
      // 54: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: return
      // 5b: ldc2_w -5278756376097706587
      // 5e: lload 2
      // 5f: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 0
      // 66: getfield a/Op.Ce La/f;
      // 69: aload 4
      // 6b: ifnonnull c8
      // 6e: aload 5
      // 70: if_acmpeq c6
      // 73: goto 80
      // 76: ldc2_w -5278756376097706587
      // 79: lload 2
      // 7a: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 0
      // 81: aload 5
      // 83: invokevirtual a/f.p ()La/A1;
      // 86: fconst_0
      // 87: getstatic a/MH.D La/MH;
      // 8a: aload 5
      // 8c: invokevirtual a/f.L ()La/vZ;
      // 8f: invokestatic a/Le.T (La/A1;FLa/MH;La/vZ;)La/Le;
      // 92: putfield a/Op.CH La/Le;
      // 95: aload 0
      // 96: aload 5
      // 98: invokevirtual a/f.p ()La/A1;
      // 9b: aload 0
      // 9c: getfield a/Op.Cl La/MW;
      // 9f: invokevirtual a/MW.a ()Ljava/lang/Object;
      // a2: checkcast a/od
      // a5: invokevirtual a/od.m ()I
      // a8: aload 5
      // aa: invokevirtual a/f.L ()La/vZ;
      // ad: invokestatic a/Ln.G (La/A1;ILa/vZ;)La/Ln;
      // b0: putfield a/Op.CI La/Ln;
      // b3: aload 0
      // b4: aload 5
      // b6: putfield a/Op.Ce La/f;
      // b9: goto c6
      // bc: ldc2_w -5278756376097706587
      // bf: lload 2
      // c0: invokedynamic Ì (Ljava/lang/Object;JJ)La/Pl; bsm=a/Op.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: athrow
      // c6: aload 5
      // c8: aload 0
      // c9: getfield a/Op.Co La/V4;
      // cc: invokevirtual a/f.F (La/Vb;)V
      // cf: return
      // try (19 -> 23): 24 a/Pl
      // try (29 -> 37): 38 a/Pl
      // try (35 -> 43): 43 a/Pl
      // try (49 -> 53): 54 a/Pl
      // try (51 -> 82): 83 a/Pl
   }

   static {
      long var25 = ab ^ 31515108881263L;
      c();
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var25 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var24 = var22.doFinal(">'S\u009dÁ\u0016H:".getBytes("ISO-8859-1"));
      String var36 = b(var24).intern();
      int var10001 = -1;
      bb = var36;
      gb = new HashMap(13);
      Cipher var11;
      var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var25 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var17 = new long[15];
      int var14 = 0;
      String var15 = " ~ö\rù\u0085ª\u0080yÄÈ¶ò\u0088\u0011è¥vâ4ÛÿÏPH¿©\u001b%=¶ß.\u000f\u0014²E4[úó\n\u0094x\fBè¦ÉTûÓ]èhöõ\u007f\u009e®sæÜÙ\u000f\u0096Óf¨¶ÀÕSÑ\u0090\u0098\u001b5\u0018é&DØ>4&öW\\\u0095¬I+\u0013m0.\u00ad\u0016$lTP\u0002";
      int var16 = " ~ö\rù\u0085ª\u0080yÄÈ¶ò\u0088\u0011è¥vâ4ÛÿÏPH¿©\u001b%=¶ß.\u000f\u0014²E4[úó\n\u0094x\fBè¦ÉTûÓ]èhöõ\u007f\u009e®sæÜÙ\u000f\u0096Óf¨¶ÀÕSÑ\u0090\u0098\u001b5\u0018é&DØ>4&öW\\\u0095¬I+\u0013m0.\u00ad\u0016$lTP\u0002"
         .length();
      byte var13 = 0;

      label49:
      while (true) {
         var10001 = var13;
         var13 += 8;
         byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
         long[] var29 = var17;
         var10001 = var14++;
         long var38 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
         byte var42 = -1;

         while (true) {
            long var19 = var38;
            byte[] var21 = var11.doFinal(
               new byte[]{
                  (byte)(var19 >>> 56),
                  (byte)(var19 >>> 48),
                  (byte)(var19 >>> 40),
                  (byte)(var19 >>> 32),
                  (byte)(var19 >>> 24),
                  (byte)(var19 >>> 16),
                  (byte)(var19 >>> 8),
                  (byte)var19
               }
            );
            long var46 = (var21[0] & 255L) << 56
               | (var21[1] & 255L) << 48
               | (var21[2] & 255L) << 40
               | (var21[3] & 255L) << 32
               | (var21[4] & 255L) << 24
               | (var21[5] & 255L) << 16
               | (var21[6] & 255L) << 8
               | var21[7] & 255L;
            switch (var42) {
               case 0:
                  var29[var10001] = var46;
                  if (var13 >= var16) {
                     db = var17;
                     eb = new ConcurrentHashMap();
                     CN = b<"i">(5959, var25 ^ 6164308216193237596L);
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var25 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[2];
                     int var4 = 0;
                     String var5 = "óÝJTTå;\u008fØì¹(»%\u0019j";
                     int var6 = "óÝJTTå;\u008fØì¹(»%\u0019j".length();
                     byte var3 = 0;

                     do {
                        int var34 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var34, var3).getBytes("ISO-8859-1");
                        var34 = var4++;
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
                        var46 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var45 = -1;
                        var0[var34] = var46;
                     } while (var3 < var6);

                     C7 = G4.k(1.2);
                     CF = new int[]{
                        b<"i">(17188, 2820930865534244405L ^ var25),
                        b<"i">(13660, 5234236183814332481L ^ var25),
                        b<"i">(31952, 5924673463060277699L ^ var25),
                        b<"i">(25004, 9097531550100927678L ^ var25)
                     };
                     CB = vQ.Q(var0[1], Lx.p);
                     CA = vQ.Q(var0[0], Lx.h);
                     return;
                  }
                  break;
               default:
                  var29[var10001] = var46;
                  if (var13 < var16) {
                     continue label49;
                  }

                  var15 = "ÚóÂ]ó\n:Òy\u0010\u0014õ¯Â¥\u007f";
                  var16 = "ÚóÂ]ó\n:Òy\u0010\u0014õ¯Â¥\u007f".length();
                  var13 = 0;
            }

            byte var33 = var13;
            var13 += 8;
            var18 = var15.substring(var33, var13).getBytes("ISO-8859-1");
            var29 = var17;
            var10001 = var14++;
            var38 = (var18[0] & 255L) << 56
               | (var18[1] & 255L) << 48
               | (var18[2] & 255L) << 40
               | (var18[3] & 255L) << 32
               | (var18[4] & 255L) << 24
               | (var18[5] & 255L) << 16
               | (var18[6] & 255L) << 8
               | var18[7] & 255L;
            var42 = 0;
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4136;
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
         throw new RuntimeException("a/Op", var15);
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
         throw new RuntimeException("a/Op" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (kb[var4] != null) {
         return var4;
      }

      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 59;
         case 1 -> 6;
         case 2 -> 63;
         case 3 -> 35;
         case 4 -> 14;
         case 5 -> 1;
         case 6 -> 24;
         case 7 -> 8;
         case 8 -> 61;
         case 9 -> 3;
         case 10 -> 37;
         case 11 -> 0;
         case 12 -> 32;
         case 13 -> 53;
         case 14 -> 36;
         case 15 -> 48;
         case 16 -> 50;
         case 17 -> 43;
         case 18 -> 11;
         case 19 -> 21;
         case 20 -> 45;
         case 21 -> 30;
         case 22 -> 9;
         case 23 -> 12;
         case 24 -> 34;
         case 25 -> 18;
         case 26 -> 7;
         case 27 -> 57;
         case 28 -> 13;
         case 29 -> 15;
         case 30 -> 5;
         case 31 -> 42;
         case 32 -> 2;
         case 33 -> 20;
         case 34 -> 10;
         case 35 -> 38;
         case 36 -> 55;
         case 37 -> 60;
         case 38 -> 28;
         case 39 -> 22;
         case 40 -> 4;
         case 41 -> 54;
         case 42 -> 19;
         case 43 -> 25;
         case 44 -> 52;
         case 45 -> 51;
         case 46 -> 56;
         case 47 -> 23;
         case 48 -> 44;
         case 49 -> 47;
         case 50 -> 39;
         case 51 -> 31;
         case 52 -> 58;
         case 53 -> 16;
         case 54 -> 62;
         case 55 -> 27;
         case 56 -> 26;
         case 57 -> 41;
         case 58 -> 29;
         case 59 -> 46;
         case 60 -> 40;
         case 61 -> 49;
         case 62 -> 17;
         default -> 33;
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

      kb[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      ib[0] = "oSvi";
      ib[1] = "\\~7O";
      ib[2] = "Q$J*\u0011";
      ib[3] = "+F";
      ib[4] = "%Xw]9~.Wf\u0012Xp%\\bH";
      ib[5] = "\u0015]h{B8OOtKJ\u0007L\bzpL}\r\n!0#>JU#$Y\u007fH\u000ecK";
      ib[6] = "b\u000bM^]^4S^\u0013?D[UA\u001c\u0001S+\bJ@^:";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = ib[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(kb[var4], false, Op.class.getClassLoader());
            ib[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = kb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            ib[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  ib[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(347024041450934L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = ib[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = kb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            ib[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(347024041450934L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  ib[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(347024041450934L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 233 && var8 != 'B' && var8 != 'g' && var8 != 230) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)ib[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 208) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 204) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)ib[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 233) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'g') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Op" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
