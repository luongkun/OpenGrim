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

public class qE extends OO {
   private static final float W7 = 220.0F;
   private static final float Wy = 6.0F;
   private static final float WP = 6.0F;
   private static final long Wl;
   private static final G4 Wd;
   private static final IO W8;
   private static final IO W_;
   private static final IO Wk;
   private final C05 Wz = new C05();
   private final Ra WW = new Ra(0.0F, 0.0F, 220.0F, 6.0F);
   private final sQ WI = new sQ();
   private final sQ Wr = new sQ();
   private @Nullable tT Wf;
   private @Nullable Po Wt;
   private @Nullable a1 Wo;
   private float WZ;
   private static final long bb = odd.TG(MethodHandles.lookup().lookupClass());
   private static final long db;
   private static final long[] eb;
   private static final ConcurrentMap gb;
   private static final Map ib;
   private static final Object[] kb = new Object[7];
   private static final String[] lb = new String[7];

   @Override
   protected void j(ZE var1) {
      this.Wf = new tT(var1);
   }

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      long var5 = bb ^ 23461939527576L;
      this.Wt = var4;
      this.Wo = var4.Y(tG.Z, 12.0F, fQ.I, false, (int)db);
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      this.I(Math.clamp(220.0F, var1, var2), Math.clamp(16.0F, var3, var4));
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
      // 000: getstatic a/qE.bb J
      // 003: ldc2_w 136038937176495
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6776724454700384560
      // 00b: lload 2
      // 00c: invokedynamic A (JJ)[I bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/qE.FL La/MW;
      // 015: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 018: checkcast a/Kb
      // 01b: astore 5
      // 01d: aload 0
      // 01e: getfield a/qE.Wt La/Po;
      // 021: astore 6
      // 023: aload 0
      // 024: getfield a/qE.Wo La/a1;
      // 027: astore 7
      // 029: astore 4
      // 02b: aload 5
      // 02d: ifnull 08e
      // 030: aload 6
      // 032: ifnull 08e
      // 035: goto 042
      // 038: ldc2_w -6776544492626169451
      // 03b: lload 2
      // 03c: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: aload 7
      // 044: ifnull 08e
      // 047: goto 054
      // 04a: ldc2_w -6776544492626169451
      // 04d: lload 2
      // 04e: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 0
      // 055: aload 4
      // 057: ifnonnull 088
      // 05a: goto 067
      // 05d: ldc2_w -6776544492626169451
      // 060: lload 2
      // 061: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: invokevirtual a/qE.v ()La/ZE;
      // 06a: ifnull 08e
      // 06d: goto 07a
      // 070: ldc2_w -6776544492626169451
      // 073: lload 2
      // 074: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 0
      // 07b: goto 088
      // 07e: ldc2_w -6776544492626169451
      // 081: lload 2
      // 082: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: getfield a/qE.Wf La/tT;
      // 08b: ifnonnull 099
      // 08e: return
      // 08f: ldc2_w -6776544492626169451
      // 092: lload 2
      // 093: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 5
      // 09b: aload 4
      // 09d: ifnonnull 0c9
      // 0a0: invokevirtual a/Kb.c ()Z
      // 0a3: ifne 0c7
      // 0a6: goto 0b3
      // 0a9: ldc2_w -6776544492626169451
      // 0ac: lload 2
      // 0ad: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: getfield a/qE.Wz La/C05;
      // 0b7: invokevirtual a/C05.C ()V
      // 0ba: goto 0c7
      // 0bd: ldc2_w -6776544492626169451
      // 0c0: lload 2
      // 0c1: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: aload 5
      // 0c9: invokevirtual a/Kb.B ()La/sh;
      // 0cc: ifnonnull 0da
      // 0cf: return
      // 0d0: ldc2_w -6776544492626169451
      // 0d3: lload 2
      // 0d4: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aload 0
      // 0db: bipush 0
      // 0dc: anewarray 171
      // 0df: invokevirtual a/qE.l ([Ljava/lang/Object;)La/Ra;
      // 0e2: astore 8
      // 0e4: aload 0
      // 0e5: getfield a/qE.Wz La/C05;
      // 0e8: aload 5
      // 0ea: invokevirtual a/C05.n (La/VU;)J
      // 0ed: lstore 9
      // 0ef: aload 0
      // 0f0: getfield a/qE.Wf La/tT;
      // 0f3: lload 9
      // 0f5: aload 5
      // 0f7: invokevirtual a/Kb.q ()J
      // 0fa: aload 0
      // 0fb: getfield a/qE.Wz La/C05;
      // 0fe: invokevirtual a/C05.f ()Z
      // 101: invokevirtual a/tT.n (JJZ)V
      // 104: aload 0
      // 105: getfield a/qE.Wf La/tT;
      // 108: ldc 6.0
      // 10a: invokevirtual a/tT.C (F)F
      // 10d: fstore 11
      // 10f: aload 8
      // 111: invokevirtual a/Ra.l ()F
      // 114: ldc 6.0
      // 116: fload 11
      // 118: fsub
      // 119: fconst_2
      // 11a: fdiv
      // 11b: fadd
      // 11c: fstore 12
      // 11e: aload 1
      // 11f: aload 8
      // 121: invokevirtual a/Ra.v ()F
      // 124: fload 12
      // 126: ldc 220.0
      // 128: fload 11
      // 12a: getstatic a/qE.Wd La/G4;
      // 12d: aload 6
      // 12f: getstatic a/qE.W8 La/IO;
      // 132: invokevirtual a/Po.h (La/IO;)La/Is;
      // 135: invokeinterface a/KN.R (FFFFLa/G4;La/Is;)V 7
      // 13a: aload 1
      // 13b: aload 8
      // 13d: invokevirtual a/Ra.v ()F
      // 140: fload 12
      // 142: ldc 220.0
      // 144: aload 0
      // 145: getfield a/qE.Wf La/tT;
      // 148: invokevirtual a/tT.C ()F
      // 14b: fmul
      // 14c: fload 11
      // 14e: getstatic a/qE.Wd La/G4;
      // 151: aload 6
      // 153: getstatic a/qE.W_ La/IO;
      // 156: invokevirtual a/Po.h (La/IO;)La/Is;
      // 159: invokeinterface a/KN.R (FFFFLa/G4;La/Is;)V 7
      // 15e: aload 0
      // 15f: getfield a/qE.WI La/sQ;
      // 162: lload 9
      // 164: sipush 30252
      // 167: ldc2_w 7716712573172697632
      // 16a: lload 2
      // 16b: lxor
      // 16c: invokedynamic q (IJ)J bsm=a/qE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: ldiv
      // 172: aload 7
      // 174: invokevirtual a/sQ.K (JLa/a1;)La/gP;
      // 177: astore 13
      // 179: aload 0
      // 17a: getfield a/qE.Wr La/sQ;
      // 17d: lconst_0
      // 17e: aload 5
      // 180: invokevirtual a/Kb.q ()J
      // 183: sipush 30252
      // 186: ldc2_w 7716712573172697632
      // 189: lload 2
      // 18a: lxor
      // 18b: invokedynamic q (IJ)J bsm=a/qE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ldiv
      // 191: lload 9
      // 193: sipush 30252
      // 196: ldc2_w 7716712573172697632
      // 199: lload 2
      // 19a: lxor
      // 19b: invokedynamic q (IJ)J bsm=a/qE.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: ldiv
      // 1a1: lsub
      // 1a2: invokestatic java/lang/Math.max (JJ)J
      // 1a5: aload 7
      // 1a7: invokevirtual a/sQ.K (JLa/a1;)La/gP;
      // 1aa: astore 14
      // 1ac: aload 8
      // 1ae: invokevirtual a/Ra.l ()F
      // 1b1: ldc 1.5
      // 1b3: fsub
      // 1b4: fstore 15
      // 1b6: aload 1
      // 1b7: aload 13
      // 1b9: aload 8
      // 1bb: invokevirtual a/Ra.v ()F
      // 1be: aload 13
      // 1c0: invokevirtual a/gP.o ()F
      // 1c3: fsub
      // 1c4: ldc 6.0
      // 1c6: fsub
      // 1c7: fload 15
      // 1c9: aload 6
      // 1cb: getstatic a/qE.Wk La/IO;
      // 1ce: invokevirtual a/Po.h (La/IO;)La/Is;
      // 1d1: invokestatic a/sQ.g (La/KN;La/gP;FFLa/Is;)V
      // 1d4: aload 1
      // 1d5: aload 14
      // 1d7: aload 8
      // 1d9: invokevirtual a/Ra.v ()F
      // 1dc: ldc 220.0
      // 1de: fadd
      // 1df: ldc 6.0
      // 1e1: fadd
      // 1e2: fload 15
      // 1e4: aload 6
      // 1e6: getstatic a/qE.Wk La/IO;
      // 1e9: invokevirtual a/Po.h (La/IO;)La/Is;
      // 1ec: invokestatic a/sQ.g (La/KN;La/gP;FFLa/Is;)V
      // 1ef: return
      // try (19 -> 23): 24 a/Pl
      // try (21 -> 30): 31 a/Pl
      // try (28 -> 38): 39 a/Pl
      // try (35 -> 45): 46 a/Pl
      // try (43 -> 51): 52 a/Pl
      // try (56 -> 59): 59 a/Pl
      // try (63 -> 68): 69 a/Pl
      // try (66 -> 76): 77 a/Pl
      // try (82 -> 85): 85 a/Pl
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
      // 000: getstatic a/qE.bb J
      // 003: ldc2_w 6632561268787
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5793952049885515596
      // 00b: lload 2
      // 00c: invokedynamic A (JJ)[I bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/qE.FL La/MW;
      // 015: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 018: checkcast a/Kb
      // 01b: astore 5
      // 01d: astore 4
      // 01f: aload 5
      // 021: ifnull 039
      // 024: aload 1
      // 025: invokevirtual a/CFK.s ()La/OB;
      // 028: aload 0
      // 029: if_acmpeq 044
      // 02c: goto 039
      // 02f: ldc2_w 5794053553661198345
      // 032: lload 2
      // 033: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: return
      // 03a: ldc2_w 5794053553661198345
      // 03d: lload 2
      // 03e: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: getstatic a/ml.u [I
      // 047: aload 1
      // 048: invokevirtual a/CFK.U ()La/n8;
      // 04b: invokevirtual a/n8.ordinal ()I
      // 04e: iaload
      // 04f: tableswitch 431 1 4 29 205 295 295
      // 06c: aload 1
      // 06d: invokevirtual a/CFK.S ()La/fS;
      // 070: getstatic a/fS.MOUSE_LEFT La/fS;
      // 073: if_acmpne 1fe
      // 076: goto 083
      // 079: ldc2_w 5794053553661198345
      // 07c: lload 2
      // 07d: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 5
      // 085: aload 4
      // 087: ifnonnull 0b9
      // 08a: goto 097
      // 08d: ldc2_w 5794053553661198345
      // 090: lload 2
      // 091: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: invokevirtual a/Kb.c ()Z
      // 09a: ifeq 1fe
      // 09d: goto 0aa
      // 0a0: ldc2_w 5794053553661198345
      // 0a3: lload 2
      // 0a4: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 5
      // 0ac: goto 0b9
      // 0af: ldc2_w 5794053553661198345
      // 0b2: lload 2
      // 0b3: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: invokevirtual a/Kb.B ()La/sh;
      // 0bc: ifnull 1fe
      // 0bf: aload 0
      // 0c0: aload 4
      // 0c2: ifnonnull 108
      // 0c5: goto 0d2
      // 0c8: ldc2_w 5794053553661198345
      // 0cb: lload 2
      // 0cc: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: getfield a/qE.Wz La/C05;
      // 0d5: aload 0
      // 0d6: bipush 0
      // 0d7: anewarray 171
      // 0da: invokevirtual a/qE.l ([Ljava/lang/Object;)La/Ra;
      // 0dd: aload 1
      // 0de: invokevirtual a/CFK.b ()F
      // 0e1: f2d
      // 0e2: aload 1
      // 0e3: invokevirtual a/CFK.B ()F
      // 0e6: f2d
      // 0e7: invokevirtual a/C05.r (La/Ra;DD)Z
      // 0ea: ifeq 1fe
      // 0ed: goto 0fa
      // 0f0: ldc2_w 5794053553661198345
      // 0f3: lload 2
      // 0f4: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: aload 0
      // 0fb: goto 108
      // 0fe: ldc2_w 5794053553661198345
      // 101: lload 2
      // 102: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: aload 1
      // 109: invokevirtual a/CFK.b ()F
      // 10c: putfield a/qE.WZ F
      // 10f: aload 4
      // 111: aload 1
      // 112: invokevirtual a/CFK.c ()V
      // 115: aload 1
      // 116: invokevirtual a/CFK.t ()V
      // 119: ifnull 1fe
      // 11c: aload 0
      // 11d: aload 4
      // 11f: ifnonnull 15b
      // 122: goto 12f
      // 125: ldc2_w 5794053553661198345
      // 128: lload 2
      // 129: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: getfield a/qE.Wz La/C05;
      // 132: invokevirtual a/C05.f ()Z
      // 135: ifeq 1fe
      // 138: goto 145
      // 13b: ldc2_w 5794053553661198345
      // 13e: lload 2
      // 13f: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: aload 0
      // 146: aload 1
      // 147: invokevirtual a/CFK.b ()F
      // 14a: putfield a/qE.WZ F
      // 14d: aload 0
      // 14e: goto 15b
      // 151: ldc2_w 5794053553661198345
      // 154: lload 2
      // 155: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: getfield a/qE.Wz La/C05;
      // 15e: aload 5
      // 160: aload 0
      // 161: bipush 0
      // 162: anewarray 171
      // 165: invokevirtual a/qE.l ([Ljava/lang/Object;)La/Ra;
      // 168: aload 0
      // 169: getfield a/qE.WZ F
      // 16c: f2d
      // 16d: bipush 1
      // 16e: invokevirtual a/C05.d (La/VU;La/Ra;DZ)V
      // 171: aload 4
      // 173: ifnull 1fe
      // 176: aload 0
      // 177: aload 4
      // 179: ifnonnull 1ad
      // 17c: goto 189
      // 17f: ldc2_w 5794053553661198345
      // 182: lload 2
      // 183: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: getfield a/qE.Wz La/C05;
      // 18c: invokevirtual a/C05.f ()Z
      // 18f: ifeq 1fe
      // 192: goto 19f
      // 195: ldc2_w 5794053553661198345
      // 198: lload 2
      // 199: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: athrow
      // 19f: aload 0
      // 1a0: goto 1ad
      // 1a3: ldc2_w 5794053553661198345
      // 1a6: lload 2
      // 1a7: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: athrow
      // 1ad: aload 1
      // 1ae: aload 4
      // 1b0: ifnonnull 1d7
      // 1b3: invokevirtual a/CFK.U ()La/n8;
      // 1b6: getstatic a/n8.R La/n8;
      // 1b9: if_acmpne 1dd
      // 1bc: goto 1c9
      // 1bf: ldc2_w 5794053553661198345
      // 1c2: lload 2
      // 1c3: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: athrow
      // 1c9: aload 1
      // 1ca: goto 1d7
      // 1cd: ldc2_w 5794053553661198345
      // 1d0: lload 2
      // 1d1: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/qE.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: athrow
      // 1d7: invokevirtual a/CFK.b ()F
      // 1da: goto 1e1
      // 1dd: aload 0
      // 1de: getfield a/qE.WZ F
      // 1e1: putfield a/qE.WZ F
      // 1e4: aload 0
      // 1e5: getfield a/qE.Wz La/C05;
      // 1e8: aload 5
      // 1ea: aload 0
      // 1eb: bipush 0
      // 1ec: anewarray 171
      // 1ef: invokevirtual a/qE.l ([Ljava/lang/Object;)La/Ra;
      // 1f2: aload 0
      // 1f3: getfield a/qE.WZ F
      // 1f6: f2d
      // 1f7: bipush 0
      // 1f8: invokevirtual a/C05.d (La/VU;La/Ra;DZ)V
      // 1fb: goto 1fe
      // 1fe: return
      // try (13 -> 19): 20 a/Pl
      // try (15 -> 25): 25 a/Pl
      // try (29 -> 39): 40 a/Pl
      // try (35 -> 47): 48 a/Pl
      // try (44 -> 54): 55 a/Pl
      // try (52 -> 60): 61 a/Pl
      // try (65 -> 70): 71 a/Pl
      // try (67 -> 88): 89 a/Pl
      // try (75 -> 94): 95 a/Pl
      // try (99 -> 111): 112 a/Pl
      // try (108 -> 119): 120 a/Pl
      // try (116 -> 129): 130 a/Pl
      // try (134 -> 150): 151 a/Pl
      // try (147 -> 158): 159 a/Pl
      // try (155 -> 164): 165 a/Pl
      // try (169 -> 175): 176 a/Pl
      // try (172 -> 181): 182 a/Pl
   }

   private Ra l(Object[] var1) {
      this.WW.w((this.P() - 220.0F) / 2.0F, (this.s() - 6.0F) / 2.0F, 220.0F, 6.0F);
      return this.WW;
   }

   static {
      f();
      long var11 = bb ^ 136855842537518L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var15 = -6067466494125934427L;
      byte[] var17 = var13.doFinal(
         new byte[]{
            (byte)(var15 >>> 56),
            (byte)(var15 >>> 48),
            (byte)(var15 >>> 40),
            (byte)(var15 >>> 32),
            (byte)(var15 >>> 24),
            (byte)(var15 >>> 16),
            (byte)(var15 >>> 8),
            (byte)var15
         }
      );
      long var21 = (var17[0] & 255L) << 56
         | (var17[1] & 255L) << 48
         | (var17[2] & 255L) << 40
         | (var17[3] & 255L) << 32
         | (var17[4] & 255L) << 24
         | (var17[5] & 255L) << 16
         | (var17[6] & 255L) << 8
         | var17[7] & 255L;
      int var10001 = -1;
      db = var21;
      ib = new HashMap(13);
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
      String var4 = "f\u0007\u0086K\u00ad\u007fã\u0010ã¦\u009amt\u0083ìv";
      int var5 = "f\u0007\u0086K\u00ad\u007fã\u0010ã¦\u009amt\u0083ìv".length();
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
         byte var24 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      eb = var6;
      gb = new ConcurrentHashMap();
      Wl = b<"q">(2331, var11 ^ 4906318039238433943L);
      Wd = G4.k(2.0);
      W8 = new IO(c1.n, 0.3F);
      W_ = new IO(c1.n, 0.5882353F);
      Wk = new IO(c1.n, 0.5F);
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7672;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = gb.get(var14);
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
      long var5 = eb[var3];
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
      Object[] var9 = (Object[])ib.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            ib.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/qE", var15);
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
      var10000 = gb.putIfAbsent(var14, var17);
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

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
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
         throw new RuntimeException("a/qE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (lb[var4] != null) {
         return var4;
      }

      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 45;
         case 1 -> 7;
         case 2 -> 2;
         case 3 -> 38;
         case 4 -> 56;
         case 5 -> 35;
         case 6 -> 11;
         case 7 -> 61;
         case 8 -> 3;
         case 9 -> 53;
         case 10 -> 30;
         case 11 -> 25;
         case 12 -> 21;
         case 13 -> 17;
         case 14 -> 33;
         case 15 -> 16;
         case 16 -> 32;
         case 17 -> 59;
         case 18 -> 55;
         case 19 -> 28;
         case 20 -> 49;
         case 21 -> 44;
         case 22 -> 9;
         case 23 -> 40;
         case 24 -> 22;
         case 25 -> 43;
         case 26 -> 12;
         case 27 -> 31;
         case 28 -> 50;
         case 29 -> 14;
         case 30 -> 10;
         case 31 -> 24;
         case 32 -> 54;
         case 33 -> 20;
         case 34 -> 4;
         case 35 -> 60;
         case 36 -> 8;
         case 37 -> 1;
         case 38 -> 13;
         case 39 -> 36;
         case 40 -> 6;
         case 41 -> 52;
         case 42 -> 42;
         case 43 -> 27;
         case 44 -> 39;
         case 45 -> 19;
         case 46 -> 0;
         case 47 -> 48;
         case 48 -> 15;
         case 49 -> 47;
         case 50 -> 41;
         case 51 -> 18;
         case 52 -> 58;
         case 53 -> 46;
         case 54 -> 34;
         case 55 -> 57;
         case 56 -> 51;
         case 57 -> 29;
         case 58 -> 63;
         case 59 -> 26;
         case 60 -> 37;
         case 61 -> 5;
         case 62 -> 23;
         default -> 62;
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

      lb[var4] = new String(var13);
      return var4;
   }

   private static void f() {
      kb[0] = "5|*\u000f";
      kb[1] = "\nm_'";
      kb[2] = ";_?\u0017";
      kb[3] = ",\u0019";
      kb[4] = "_V\u001fWO|TY\u000e\u0018.r_R\nB";
      kb[5] = "}S*\f\u001bq4\u000esG*}D\u0004/\\N|\"C*SU\u0001";
      kb[6] = "bi\u00119h.;kMBzPg<M-+o0/X:\u0010i5;Ny/>&.YB";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = kb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(lb[var4], false, qE.class.getClassLoader());
            kb[var4] = var5;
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
      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = lb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            kb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  kb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(297820849898422L, 0L);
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
      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = lb[var4];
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
            kb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(297820849898422L, 0L);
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
                  kb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(297820849898422L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 199 && var8 != 242 && var8 != 233 && var8 != 214) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)kb[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)kb[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 199) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 242) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 233) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
