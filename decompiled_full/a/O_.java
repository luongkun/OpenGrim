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

public class O_ extends OB {
   private static final vQ iR;
   private static final vQ iO;
   private static final vQ iA;
   private static final MH i0;
   private static final float iq = 15.0F;
   private static final float iz = 2.0F;
   private static final float i7 = 2.0F;
   private final Hp id = new Hp();
   private final Hp iP = new Hp();
   private final Hp it = new Hp();
   private final Hp i6 = new Hp();
   public final M8 is = new M8(this, false, Kw.e);
   public final MW<od> ii = new MW<>(this, od.T, Kw.e);
   public final MW<@Nullable Ib> iw = new MW<>(this, null, Kw.e);
   public final M8 iN = new M8(this, false, Kw.H);
   public final fL ih = new fL();
   private final VV i1 = new VV(this);
   private @Nullable f il;
   private @Nullable Le ij;
   private @Nullable Le iQ;
   private @Nullable Le ie;
   private @Nullable Ln ir;
   private @Nullable Po ic;
   private @Nullable Is iU;
   private int ib;
   private static final long ab = odd.pF(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final Object[] gb = new Object[7];
   private static final String[] kb = new String[7];

   public O_() {
      this.k().z(dm.T);
   }

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      this.ic = var4;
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
      // 000: getstatic a/O_.ab J
      // 003: ldc2_w 25602837508379
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5793952634110165553
      // 00b: lload 2
      // 00c: invokedynamic p (JJ)[I bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 1
      // 014: aload 4
      // 016: ifnonnull 03d
      // 019: invokevirtual a/CFK.U ()La/n8;
      // 01c: getstatic a/n8.c La/n8;
      // 01f: if_acmpne 095
      // 022: goto 02f
      // 025: ldc2_w 5794025372059451832
      // 028: lload 2
      // 029: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: aload 1
      // 030: goto 03d
      // 033: ldc2_w 5794025372059451832
      // 036: lload 2
      // 037: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 4
      // 03f: ifnonnull 066
      // 042: invokevirtual a/CFK.N ()La/tI;
      // 045: getstatic a/tI.E La/tI;
      // 048: if_acmpeq 095
      // 04b: goto 058
      // 04e: ldc2_w 5794025372059451832
      // 051: lload 2
      // 052: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: aload 1
      // 059: goto 066
      // 05c: ldc2_w 5794025372059451832
      // 05f: lload 2
      // 060: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 4
      // 068: ifnonnull 08c
      // 06b: invokevirtual a/CFK.A ()Z
      // 06e: ifne 095
      // 071: goto 07e
      // 074: ldc2_w 5794025372059451832
      // 077: lload 2
      // 078: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: aload 1
      // 07f: goto 08c
      // 082: ldc2_w 5794025372059451832
      // 085: lload 2
      // 086: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: invokevirtual a/CFK.S ()La/fS;
      // 08f: getstatic a/fS.MOUSE_LEFT La/fS;
      // 092: if_acmpeq 0a0
      // 095: return
      // 096: ldc2_w 5794025372059451832
      // 099: lload 2
      // 09a: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: getfield a/O_.is La/M8;
      // 0a4: aload 4
      // 0a6: ifnonnull 0f5
      // 0a9: invokevirtual a/M8.U ()Z
      // 0ac: ifeq 0d2
      // 0af: goto 0bc
      // 0b2: ldc2_w 5794025372059451832
      // 0b5: lload 2
      // 0b6: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: aload 1
      // 0bd: invokevirtual a/CFK.c ()V
      // 0c0: aload 4
      // 0c2: ifnull 113
      // 0c5: goto 0d2
      // 0c8: ldc2_w 5794025372059451832
      // 0cb: lload 2
      // 0cc: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 0
      // 0d3: aload 4
      // 0d5: ifnonnull 10d
      // 0d8: goto 0e5
      // 0db: ldc2_w 5794025372059451832
      // 0de: lload 2
      // 0df: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: getfield a/O_.iN La/M8;
      // 0e8: goto 0f5
      // 0eb: ldc2_w 5794025372059451832
      // 0ee: lload 2
      // 0ef: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: invokevirtual a/M8.U ()Z
      // 0f8: ifeq 113
      // 0fb: aload 1
      // 0fc: invokevirtual a/CFK.c ()V
      // 0ff: aload 0
      // 100: goto 10d
      // 103: ldc2_w 5794025372059451832
      // 106: lload 2
      // 107: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: getfield a/O_.ih La/fL;
      // 110: invokevirtual a/fL.j ()V
      // 113: return
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 20): 21 a/Pl
      // try (25 -> 30): 31 a/Pl
      // try (27 -> 36): 37 a/Pl
      // try (41 -> 45): 46 a/Pl
      // try (43 -> 51): 52 a/Pl
      // try (56 -> 60): 60 a/Pl
      // try (64 -> 70): 71 a/Pl
      // try (68 -> 79): 80 a/Pl
      // try (75 -> 87): 88 a/Pl
      // try (84 -> 93): 94 a/Pl
      // try (98 -> 103): 104 a/Pl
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
      // 000: getstatic a/O_.ab J
      // 003: ldc2_w 85770870793062
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 5668855424442
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 18544859438050
      // 016: lxor
      // 017: lstore 9
      // 019: pop2
      // 01a: ldc2_w -9073318995560329140
      // 01d: lload 5
      // 01f: invokedynamic p (JJ)[I bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: fconst_0
      // 025: fstore 12
      // 027: astore 11
      // 029: fconst_0
      // 02a: fstore 13
      // 02c: bipush 0
      // 02d: istore 14
      // 02f: iload 14
      // 031: aload 0
      // 032: invokevirtual a/O_.x ()I
      // 035: if_icmpge 0c2
      // 038: aload 0
      // 039: iload 14
      // 03b: invokevirtual a/O_.K (I)La/OB;
      // 03e: astore 15
      // 040: aload 15
      // 042: fconst_0
      // 043: ldc Infinity
      // 045: fconst_0
      // 046: ldc Infinity
      // 048: invokevirtual a/OB.r (FFFF)V
      // 04b: aload 0
      // 04c: aload 15
      // 04e: fconst_0
      // 04f: fconst_0
      // 050: invokevirtual a/O_.I (La/OB;FF)V
      // 053: aload 15
      // 055: invokevirtual a/OB.Q ()I
      // 058: aload 11
      // 05a: ifnonnull 084
      // 05d: getstatic a/CD.E La/CD;
      // 060: invokevirtual a/CD.Y ()I
      // 063: iand
      // 064: ifeq 087
      // 067: goto 075
      // 06a: ldc2_w -9073105993642699835
      // 06d: lload 5
      // 06f: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: bipush 1
      // 076: goto 084
      // 079: ldc2_w -9073105993642699835
      // 07c: lload 5
      // 07e: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: goto 088
      // 087: bipush 0
      // 088: istore 16
      // 08a: aload 11
      // 08c: ifnonnull 0bd
      // 08f: aload 15
      // 091: invokevirtual a/OB.k ()La/Pk;
      // 094: iload 16
      // 096: invokevirtual a/Pk.u (Z)V
      // 099: iload 16
      // 09b: ifeq 0ba
      // 09e: goto 0ac
      // 0a1: ldc2_w -9073105993642699835
      // 0a4: lload 5
      // 0a6: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: aload 15
      // 0ae: invokevirtual a/OB.P ()F
      // 0b1: fstore 12
      // 0b3: aload 15
      // 0b5: invokevirtual a/OB.s ()F
      // 0b8: fstore 13
      // 0ba: iinc 14 1
      // 0bd: aload 11
      // 0bf: ifnull 02f
      // 0c2: fload 12
      // 0c4: fstore 14
      // 0c6: fload 13
      // 0c8: fstore 15
      // 0ca: aload 0
      // 0cb: aload 11
      // 0cd: ifnonnull 19b
      // 0d0: lload 9
      // 0d2: bipush 1
      // 0d3: anewarray 259
      // 0d6: dup_x2
      // 0d7: dup_x2
      // 0d8: pop
      // 0d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dc: bipush 0
      // 0dd: swap
      // 0de: aastore
      // 0df: invokevirtual a/O_.s ([Ljava/lang/Object;)Z
      // 0e2: ifeq 194
      // 0e5: goto 0f3
      // 0e8: ldc2_w -9073105993642699835
      // 0eb: lload 5
      // 0ed: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 0
      // 0f4: getfield a/O_.ij La/Le;
      // 0f7: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0fa: checkcast a/Le
      // 0fd: fload 12
      // 0ff: aload 11
      // 101: ifnonnull 15b
      // 104: goto 112
      // 107: ldc2_w -9073105993642699835
      // 10a: lload 5
      // 10c: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: getstatic a/O_.iR La/vQ;
      // 115: invokevirtual a/Le.s (FLa/t;)V
      // 118: aload 0
      // 119: getfield a/O_.iQ La/Le;
      // 11c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 11f: checkcast a/Le
      // 122: fload 13
      // 124: getstatic a/O_.iR La/vQ;
      // 127: invokevirtual a/Le.s (FLa/t;)V
      // 12a: aload 0
      // 12b: getfield a/O_.ie La/Le;
      // 12e: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 131: checkcast a/Le
      // 134: aload 0
      // 135: getfield a/O_.is La/M8;
      // 138: invokevirtual a/M8.U ()Z
      // 13b: ifeq 15e
      // 13e: goto 14c
      // 141: ldc2_w -9073105993642699835
      // 144: lload 5
      // 146: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: fconst_1
      // 14d: goto 15b
      // 150: ldc2_w -9073105993642699835
      // 153: lload 5
      // 155: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: goto 15f
      // 15e: fconst_0
      // 15f: getstatic a/O_.iO La/vQ;
      // 162: invokevirtual a/Le.s (FLa/t;)V
      // 165: aload 0
      // 166: getfield a/O_.ir La/Ln;
      // 169: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 16c: checkcast a/Ln
      // 16f: aload 0
      // 170: getfield a/O_.ii La/MW;
      // 173: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 176: checkcast a/od
      // 179: invokevirtual a/od.m ()I
      // 17c: getstatic a/O_.iA La/vQ;
      // 17f: invokevirtual a/Ln.w (ILa/t;)V
      // 182: aload 0
      // 183: getfield a/O_.ij La/Le;
      // 186: invokevirtual a/Le.D ()F
      // 189: fstore 14
      // 18b: aload 0
      // 18c: getfield a/O_.iQ La/Le;
      // 18f: invokevirtual a/Le.D ()F
      // 192: fstore 15
      // 194: aload 0
      // 195: getfield a/O_.iw La/MW;
      // 198: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 19b: checkcast a/Ib
      // 19e: astore 16
      // 1a0: aload 11
      // 1a2: ifnonnull 210
      // 1a5: aload 16
      // 1a7: ifnull 1fd
      // 1aa: goto 1b8
      // 1ad: ldc2_w -9073105993642699835
      // 1b0: lload 5
      // 1b2: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: aload 16
      // 1ba: fload 14
      // 1bc: fload 15
      // 1be: aload 0
      // 1bf: getfield a/O_.is La/M8;
      // 1c2: invokevirtual a/M8.U ()Z
      // 1c5: lload 7
      // 1c7: bipush 4
      // 1c8: anewarray 259
      // 1cb: dup_x2
      // 1cc: dup_x2
      // 1cd: pop
      // 1ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d1: bipush 3
      // 1d2: swap
      // 1d3: aastore
      // 1d4: dup_x1
      // 1d5: swap
      // 1d6: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1d9: bipush 2
      // 1da: swap
      // 1db: aastore
      // 1dc: dup_x1
      // 1dd: swap
      // 1de: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1e1: bipush 1
      // 1e2: swap
      // 1e3: aastore
      // 1e4: dup_x1
      // 1e5: swap
      // 1e6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1e9: bipush 0
      // 1ea: swap
      // 1eb: aastore
      // 1ec: invokevirtual a/Ib.i ([Ljava/lang/Object;)V
      // 1ef: goto 1fd
      // 1f2: ldc2_w -9073105993642699835
      // 1f5: lload 5
      // 1f7: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: athrow
      // 1fd: aload 0
      // 1fe: fload 14
      // 200: fload 1
      // 201: fload 2
      // 202: invokestatic java/lang/Math.clamp (FFF)F
      // 205: fload 15
      // 207: fload 3
      // 208: fload 4
      // 20a: invokestatic java/lang/Math.clamp (FFF)F
      // 20d: invokevirtual a/O_.I (FF)V
      // 210: return
      // try (32 -> 51): 52 a/Pl
      // try (47 -> 57): 58 a/Pl
      // try (65 -> 73): 74 a/Pl
      // try (91 -> 106): 107 a/Pl
      // try (94 -> 118): 119 a/Pl
      // try (111 -> 140): 141 a/Pl
      // try (123 -> 146): 147 a/Pl
      // try (179 -> 183): 184 a/Pl
      // try (181 -> 223): 224 a/Pl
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
      // 000: getstatic a/O_.ab J
      // 003: ldc2_w 117628080947335
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 17828325239392
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 6603642920471
      // 014: lxor
      // 015: lstore 6
      // 017: dup2
      // 018: ldc2_w 94428961265261
      // 01b: lxor
      // 01c: lstore 8
      // 01e: dup2
      // 01f: ldc2_w 127044587865477
      // 022: lxor
      // 023: lstore 10
      // 025: pop2
      // 026: ldc2_w -6776724970205563987
      // 029: lload 2
      // 02a: invokedynamic p (JJ)[I bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aload 0
      // 030: getfield a/O_.ic La/Po;
      // 033: astore 13
      // 035: astore 12
      // 037: aload 13
      // 039: ifnull 08c
      // 03c: aload 0
      // 03d: invokevirtual a/O_.P ()F
      // 040: aload 12
      // 042: ifnonnull 087
      // 045: goto 052
      // 048: ldc2_w -6776511357315993564
      // 04b: lload 2
      // 04c: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: fconst_0
      // 053: fcmpg
      // 054: ifle 08c
      // 057: goto 064
      // 05a: ldc2_w -6776511357315993564
      // 05d: lload 2
      // 05e: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: aload 0
      // 065: aload 12
      // 067: ifnonnull 098
      // 06a: goto 077
      // 06d: ldc2_w -6776511357315993564
      // 070: lload 2
      // 071: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: invokevirtual a/O_.s ()F
      // 07a: goto 087
      // 07d: ldc2_w -6776511357315993564
      // 080: lload 2
      // 081: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: fconst_0
      // 088: fcmpg
      // 089: ifgt 097
      // 08c: return
      // 08d: ldc2_w -6776511357315993564
      // 090: lload 2
      // 091: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 0
      // 098: lload 6
      // 09a: bipush 1
      // 09b: anewarray 259
      // 09e: dup_x2
      // 09f: dup_x2
      // 0a0: pop
      // 0a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a4: bipush 0
      // 0a5: swap
      // 0a6: aastore
      // 0a7: invokevirtual a/O_.O ([Ljava/lang/Object;)F
      // 0aa: fstore 14
      // 0ac: aload 0
      // 0ad: lload 8
      // 0af: bipush 1
      // 0b0: anewarray 259
      // 0b3: dup_x2
      // 0b4: dup_x2
      // 0b5: pop
      // 0b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b9: bipush 0
      // 0ba: swap
      // 0bb: aastore
      // 0bc: invokevirtual a/O_.p ([Ljava/lang/Object;)F
      // 0bf: fstore 15
      // 0c1: aload 0
      // 0c2: getfield a/O_.iw La/MW;
      // 0c5: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 0c8: checkcast a/Ib
      // 0cb: astore 16
      // 0cd: aload 16
      // 0cf: aload 12
      // 0d1: ifnonnull 0e6
      // 0d4: ifnull 106
      // 0d7: goto 0e4
      // 0da: ldc2_w -6776511357315993564
      // 0dd: lload 2
      // 0de: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: aload 16
      // 0e6: bipush 0
      // 0e7: anewarray 259
      // 0ea: invokevirtual a/Ib.u ([Ljava/lang/Object;)Z
      // 0ed: aload 12
      // 0ef: ifnonnull 103
      // 0f2: ifeq 106
      // 0f5: goto 102
      // 0f8: ldc2_w -6776511357315993564
      // 0fb: lload 2
      // 0fc: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: bipush 1
      // 103: goto 107
      // 106: bipush 0
      // 107: istore 17
      // 109: iload 17
      // 10b: aload 12
      // 10d: ifnonnull 146
      // 110: ifeq 15f
      // 113: goto 120
      // 116: ldc2_w -6776511357315993564
      // 119: lload 2
      // 11a: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: lload 10
      // 122: aload 16
      // 124: bipush 2
      // 125: anewarray 259
      // 128: dup_x1
      // 129: swap
      // 12a: bipush 1
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x2
      // 12e: dup_x2
      // 12f: pop
      // 130: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 133: bipush 0
      // 134: swap
      // 135: aastore
      // 136: invokestatic a/O_.d ([Ljava/lang/Object;)Z
      // 139: goto 146
      // 13c: ldc2_w -6776511357315993564
      // 13f: lload 2
      // 140: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: aload 12
      // 148: ifnonnull 15c
      // 14b: ifne 15f
      // 14e: goto 15b
      // 151: ldc2_w -6776511357315993564
      // 154: lload 2
      // 155: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: bipush 1
      // 15c: goto 160
      // 15f: bipush 0
      // 160: istore 18
      // 162: aload 0
      // 163: lload 4
      // 165: aload 13
      // 167: bipush 2
      // 168: anewarray 259
      // 16b: dup_x1
      // 16c: swap
      // 16d: bipush 1
      // 16e: swap
      // 16f: aastore
      // 170: dup_x2
      // 171: dup_x2
      // 172: pop
      // 173: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 176: bipush 0
      // 177: swap
      // 178: aastore
      // 179: invokevirtual a/O_.b ([Ljava/lang/Object;)La/Is;
      // 17c: astore 19
      // 17e: aload 1
      // 17f: invokeinterface a/KN.R ()V 1
      // 184: aload 1
      // 185: fconst_2
      // 186: ldc_w 4.0
      // 189: fload 14
      // 18b: fmul
      // 18c: fadd
      // 18d: invokeinterface a/KN.k (F)V 2
      // 192: iload 18
      // 194: dup
      // 195: istore 20
      // 197: aload 12
      // 199: ifnonnull 1e0
      // 19c: ifeq 1c3
      // 19f: goto 1ac
      // 1a2: ldc2_w -6776511357315993564
      // 1a5: lload 2
      // 1a6: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: athrow
      // 1ac: iload 20
      // 1ae: sipush 12282
      // 1b1: ldc2_w 7209337992762841764
      // 1b4: lload 2
      // 1b5: lxor
      // 1b6: invokedynamic s (IJ)I bsm=a/O_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: ixor
      // 1bc: istore 21
      // 1be: aload 12
      // 1c0: ifnull 48d
      // 1c3: iload 20
      // 1c5: sipush 715
      // 1c8: ldc2_w 4257775303203682195
      // 1cb: lload 2
      // 1cc: lxor
      // 1cd: invokedynamic s (IJ)I bsm=a/O_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: ixor
      // 1d3: goto 1e0
      // 1d6: ldc2_w -6776511357315993564
      // 1d9: lload 2
      // 1da: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: athrow
      // 1e0: istore 21
      // 1e2: aload 12
      // 1e4: ifnull 48d
      // 1e7: aload 1
      // 1e8: aload 0
      // 1e9: invokevirtual a/O_.P ()F
      // 1ec: aload 16
      // 1ee: bipush 0
      // 1ef: anewarray 259
      // 1f2: invokevirtual a/Ib.p ([Ljava/lang/Object;)F
      // 1f5: fadd
      // 1f6: fconst_2
      // 1f7: fsub
      // 1f8: aload 16
      // 1fa: bipush 0
      // 1fb: anewarray 259
      // 1fe: invokevirtual a/Ib.T ([Ljava/lang/Object;)F
      // 201: fconst_2
      // 202: fsub
      // 203: aload 16
      // 205: bipush 0
      // 206: anewarray 259
      // 209: invokevirtual a/Ib.v ([Ljava/lang/Object;)F
      // 20c: ldc_w 4.0
      // 20f: fadd
      // 210: aload 16
      // 212: bipush 0
      // 213: anewarray 259
      // 216: invokevirtual a/Ib.X ([Ljava/lang/Object;)F
      // 219: ldc_w 4.0
      // 21c: fadd
      // 21d: aload 0
      // 21e: getfield a/O_.iP La/Hp;
      // 221: aload 16
      // 223: bipush 0
      // 224: anewarray 259
      // 227: invokevirtual a/Ib.h ([Ljava/lang/Object;)F
      // 22a: fconst_2
      // 22b: fadd
      // 22c: f2d
      // 22d: invokevirtual a/Hp.d (D)La/G4;
      // 230: aload 16
      // 232: bipush 0
      // 233: anewarray 259
      // 236: invokevirtual a/Ib.I ([Ljava/lang/Object;)F
      // 239: invokeinterface a/KN.R (FFFFLa/G4;F)V 7
      // 23e: goto 24b
      // 241: ldc2_w -6776511357315993564
      // 244: lload 2
      // 245: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: athrow
      // 24b: aload 1
      // 24c: ldc_w -2.0
      // 24f: ldc_w -2.0
      // 252: aload 0
      // 253: invokevirtual a/O_.P ()F
      // 256: ldc_w 4.0
      // 259: fadd
      // 25a: aload 0
      // 25b: invokevirtual a/O_.s ()F
      // 25e: ldc_w 4.0
      // 261: fadd
      // 262: aload 0
      // 263: getfield a/O_.id La/Hp;
      // 266: fload 15
      // 268: fconst_2
      // 269: fadd
      // 26a: f2d
      // 26b: invokevirtual a/Hp.d (D)La/G4;
      // 26e: fconst_2
      // 26f: aload 19
      // 271: invokeinterface a/KN.S (FFFFLa/G4;FLa/Is;)V 8
      // 276: iload 17
      // 278: aload 12
      // 27a: ifnonnull 311
      // 27d: ifeq 30f
      // 280: goto 28d
      // 283: ldc2_w -6776511357315993564
      // 286: lload 2
      // 287: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: athrow
      // 28d: iload 18
      // 28f: aload 12
      // 291: ifnonnull 311
      // 294: goto 2a1
      // 297: ldc2_w -6776511357315993564
      // 29a: lload 2
      // 29b: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: athrow
      // 2a1: ifne 30f
      // 2a4: goto 2b1
      // 2a7: ldc2_w -6776511357315993564
      // 2aa: lload 2
      // 2ab: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: athrow
      // 2b1: aload 1
      // 2b2: aload 0
      // 2b3: invokevirtual a/O_.P ()F
      // 2b6: aload 16
      // 2b8: bipush 0
      // 2b9: anewarray 259
      // 2bc: invokevirtual a/Ib.p ([Ljava/lang/Object;)F
      // 2bf: fadd
      // 2c0: fconst_2
      // 2c1: fsub
      // 2c2: aload 16
      // 2c4: bipush 0
      // 2c5: anewarray 259
      // 2c8: invokevirtual a/Ib.T ([Ljava/lang/Object;)F
      // 2cb: fconst_2
      // 2cc: fsub
      // 2cd: aload 16
      // 2cf: bipush 0
      // 2d0: anewarray 259
      // 2d3: invokevirtual a/Ib.v ([Ljava/lang/Object;)F
      // 2d6: ldc_w 4.0
      // 2d9: fadd
      // 2da: aload 16
      // 2dc: bipush 0
      // 2dd: anewarray 259
      // 2e0: invokevirtual a/Ib.X ([Ljava/lang/Object;)F
      // 2e3: ldc_w 4.0
      // 2e6: fadd
      // 2e7: aload 0
      // 2e8: getfield a/O_.iP La/Hp;
      // 2eb: aload 16
      // 2ed: bipush 0
      // 2ee: anewarray 259
      // 2f1: invokevirtual a/Ib.h ([Ljava/lang/Object;)F
      // 2f4: fconst_2
      // 2f5: fadd
      // 2f6: f2d
      // 2f7: invokevirtual a/Hp.d (D)La/G4;
      // 2fa: fconst_2
      // 2fb: aload 19
      // 2fd: invokeinterface a/KN.S (FFFFLa/G4;FLa/Is;)V 8
      // 302: goto 30f
      // 305: ldc2_w -6776511357315993564
      // 308: lload 2
      // 309: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: athrow
      // 30f: iload 18
      // 311: aload 12
      // 313: ifnonnull 3a3
      // 316: ifeq 37c
      // 319: goto 326
      // 31c: ldc2_w -6776511357315993564
      // 31f: lload 2
      // 320: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: athrow
      // 326: aload 1
      // 327: aload 0
      // 328: invokevirtual a/O_.P ()F
      // 32b: aload 16
      // 32d: bipush 0
      // 32e: anewarray 259
      // 331: invokevirtual a/Ib.p ([Ljava/lang/Object;)F
      // 334: fadd
      // 335: aload 16
      // 337: bipush 0
      // 338: anewarray 259
      // 33b: invokevirtual a/Ib.T ([Ljava/lang/Object;)F
      // 33e: aload 16
      // 340: bipush 0
      // 341: anewarray 259
      // 344: invokevirtual a/Ib.v ([Ljava/lang/Object;)F
      // 347: aload 16
      // 349: bipush 0
      // 34a: anewarray 259
      // 34d: invokevirtual a/Ib.X ([Ljava/lang/Object;)F
      // 350: aload 0
      // 351: getfield a/O_.it La/Hp;
      // 354: aload 16
      // 356: bipush 0
      // 357: anewarray 259
      // 35a: invokevirtual a/Ib.h ([Ljava/lang/Object;)F
      // 35d: f2d
      // 35e: invokevirtual a/Hp.d (D)La/G4;
      // 361: aload 16
      // 363: bipush 0
      // 364: anewarray 259
      // 367: invokevirtual a/Ib.I ([Ljava/lang/Object;)F
      // 36a: invokeinterface a/KN.R (FFFFLa/G4;F)V 7
      // 36f: goto 37c
      // 372: ldc2_w -6776511357315993564
      // 375: lload 2
      // 376: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: athrow
      // 37c: aload 1
      // 37d: getstatic a/CJr.U La/CJr;
      // 380: fconst_0
      // 381: fconst_0
      // 382: aload 0
      // 383: invokevirtual a/O_.P ()F
      // 386: aload 0
      // 387: invokevirtual a/O_.s ()F
      // 38a: aload 0
      // 38b: getfield a/O_.i6 La/Hp;
      // 38e: fload 15
      // 390: f2d
      // 391: invokevirtual a/Hp.d (D)La/G4;
      // 394: invokeinterface a/KN.l (La/CJr;FFFFLa/G4;)V 7
      // 399: iload 17
      // 39b: aload 12
      // 39d: ifnonnull 3da
      // 3a0: dup
      // 3a1: istore 20
      // 3a3: ifeq 3bd
      // 3a6: iload 20
      // 3a8: sipush 24437
      // 3ab: ldc2_w 5134382689761569320
      // 3ae: lload 2
      // 3af: lxor
      // 3b0: invokedynamic s (IJ)I bsm=a/O_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b5: ixor
      // 3b6: istore 21
      // 3b8: aload 12
      // 3ba: ifnull 48d
      // 3bd: iload 20
      // 3bf: sipush 26359
      // 3c2: ldc2_w 675337962475852715
      // 3c5: lload 2
      // 3c6: lxor
      // 3c7: invokedynamic s (IJ)I bsm=a/O_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cc: ixor
      // 3cd: goto 3da
      // 3d0: ldc2_w -6776511357315993564
      // 3d3: lload 2
      // 3d4: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d9: athrow
      // 3da: istore 21
      // 3dc: aload 12
      // 3de: ifnull 48d
      // 3e1: iload 18
      // 3e3: dup
      // 3e4: aload 12
      // 3e6: ifnonnull 42e
      // 3e9: goto 3f6
      // 3ec: ldc2_w -6776511357315993564
      // 3ef: lload 2
      // 3f0: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: athrow
      // 3f6: istore 20
      // 3f8: ifne 412
      // 3fb: iload 20
      // 3fd: sipush 13773
      // 400: ldc2_w 5738649742999077015
      // 403: lload 2
      // 404: lxor
      // 405: invokedynamic s (IJ)I bsm=a/O_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40a: ixor
      // 40b: istore 21
      // 40d: aload 12
      // 40f: ifnull 48d
      // 412: iload 20
      // 414: sipush 18117
      // 417: ldc2_w 4307688196159222684
      // 41a: lload 2
      // 41b: lxor
      // 41c: invokedynamic s (IJ)I bsm=a/O_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: goto 42e
      // 424: ldc2_w -6776511357315993564
      // 427: lload 2
      // 428: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42d: athrow
      // 42e: ixor
      // 42f: istore 21
      // 431: aload 12
      // 433: ifnull 48d
      // 436: aload 1
      // 437: getstatic a/CJr.U La/CJr;
      // 43a: aload 0
      // 43b: invokevirtual a/O_.P ()F
      // 43e: aload 16
      // 440: bipush 0
      // 441: anewarray 259
      // 444: invokevirtual a/Ib.p ([Ljava/lang/Object;)F
      // 447: fadd
      // 448: aload 16
      // 44a: bipush 0
      // 44b: anewarray 259
      // 44e: invokevirtual a/Ib.T ([Ljava/lang/Object;)F
      // 451: aload 16
      // 453: bipush 0
      // 454: anewarray 259
      // 457: invokevirtual a/Ib.v ([Ljava/lang/Object;)F
      // 45a: aload 16
      // 45c: bipush 0
      // 45d: anewarray 259
      // 460: invokevirtual a/Ib.X ([Ljava/lang/Object;)F
      // 463: aload 0
      // 464: getfield a/O_.it La/Hp;
      // 467: aload 16
      // 469: bipush 0
      // 46a: anewarray 259
      // 46d: invokevirtual a/Ib.h ([Ljava/lang/Object;)F
      // 470: f2d
      // 471: invokevirtual a/Hp.d (D)La/G4;
      // 474: invokeinterface a/KN.l (La/CJr;FFFFLa/G4;)V 7
      // 479: goto 486
      // 47c: ldc2_w -6776511357315993564
      // 47f: lload 2
      // 480: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 485: athrow
      // 486: aload 1
      // 487: invokeinterface a/KN.p ()V 1
      // 48c: return
      // 48d: iload 21
      // 48f: iload 20
      // 491: ixor
      // 492: sipush 26359
      // 495: ldc2_w 675337962475852715
      // 498: lload 2
      // 499: lxor
      // 49a: invokedynamic s (IJ)I bsm=a/O_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49f: ixor
      // 4a0: tableswitch 40 0 5 -26 -697 -191 -597 -106 -26
      // 4c8: aconst_null
      // 4c9: athrow
      // try (29 -> 35): 36 a/Pl
      // try (31 -> 43): 44 a/Pl
      // try (40 -> 51): 52 a/Pl
      // try (48 -> 57): 58 a/Pl
      // try (62 -> 66): 66 a/Pl
      // try (101 -> 105): 106 a/Pl
      // try (111 -> 117): 118 a/Pl
      // try (126 -> 130): 131 a/Pl
      // try (129 -> 152): 153 a/Pl
      // try (157 -> 160): 161 a/Pl
      // try (200 -> 203): 204 a/Pl
      // try (216 -> 225): 226 a/Pl
      // try (231 -> 276): 277 a/Pl
      // try (281 -> 306): 307 a/Pl
      // try (305 -> 314): 315 a/Pl
      // try (311 -> 320): 321 a/Pl
      // try (319 -> 366): 367 a/Pl
      // try (372 -> 375): 376 a/Pl
      // try (374 -> 413): 414 a/Pl
      // try (446 -> 455): 456 a/Pl
      // try (461 -> 467): 468 a/Pl
      // try (482 -> 490): 491 a/Pl
      // try (497 -> 529): 530 a/Pl
   }

   @Override
   public void u(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/O_.ab J
      // 03: ldc2_w 84693436119415
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 125471654604701
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 1730538354794498653
      // 14: lload 2
      // 15: invokedynamic p (JJ)[I bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: invokestatic a/qs.d (La/OB;)La/qs;
      // 1e: astore 7
      // 20: astore 6
      // 22: aload 7
      // 24: aload 6
      // 26: ifnonnull 3b
      // 29: ifnull 84
      // 2c: goto 39
      // 2f: ldc2_w 1730746951144573396
      // 32: lload 2
      // 33: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 7
      // 3b: invokevirtual a/qs.R ()Z
      // 3e: aload 6
      // 40: ifnonnull 78
      // 43: ifeq 84
      // 46: goto 53
      // 49: ldc2_w 1730746951144573396
      // 4c: lload 2
      // 4d: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 0
      // 54: aload 6
      // 56: ifnonnull 7c
      // 59: goto 66
      // 5c: ldc2_w 1730746951144573396
      // 5f: lload 2
      // 60: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: invokevirtual a/O_.P ()F
      // 69: fconst_0
      // 6a: fcmpg
      // 6b: goto 78
      // 6e: ldc2_w 1730746951144573396
      // 71: lload 2
      // 72: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: ifle 84
      // 7b: aload 0
      // 7c: invokevirtual a/O_.s ()F
      // 7f: fconst_0
      // 80: fcmpg
      // 81: ifgt 8f
      // 84: return
      // 85: ldc2_w 1730746951144573396
      // 88: lload 2
      // 89: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: aload 1
      // 90: invokeinterface a/KN.R ()V 1
      // 95: aload 1
      // 96: fconst_0
      // 97: fconst_0
      // 98: aload 0
      // 99: invokevirtual a/O_.P ()F
      // 9c: aload 0
      // 9d: invokevirtual a/O_.s ()F
      // a0: aload 0
      // a1: getfield a/O_.i6 La/Hp;
      // a4: aload 0
      // a5: lload 4
      // a7: bipush 1
      // a8: anewarray 259
      // ab: dup_x2
      // ac: dup_x2
      // ad: pop
      // ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b1: bipush 0
      // b2: swap
      // b3: aastore
      // b4: invokevirtual a/O_.p ([Ljava/lang/Object;)F
      // b7: f2d
      // b8: invokevirtual a/Hp.d (D)La/G4;
      // bb: invokeinterface a/KN.u (FFFFLa/G4;)V 6
      // c0: aload 7
      // c2: aload 1
      // c3: aload 0
      // c4: invokevirtual a/O_.P ()F
      // c7: aload 0
      // c8: invokevirtual a/O_.s ()F
      // cb: invokevirtual a/qs.h (La/KN;FF)V
      // ce: aload 1
      // cf: invokeinterface a/KN.p ()V 1
      // d4: return
      // try (17 -> 21): 22 a/Pl
      // try (27 -> 31): 32 a/Pl
      // try (30 -> 39): 40 a/Pl
      // try (36 -> 47): 48 a/Pl
      // try (54 -> 59): 59 a/Pl
   }

   private float O(Object[] param1) {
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
      // 0c: getstatic a/O_.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 6814265334028455112
      // 15: lload 2
      // 16: invokedynamic p (JJ)[I bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 60
      // 23: getfield a/O_.ie La/Le;
      // 26: ifnonnull 5f
      // 29: goto 36
      // 2c: ldc2_w 6814474475860479809
      // 2f: lload 2
      // 30: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/O_.is La/M8;
      // 3a: invokevirtual a/M8.U ()Z
      // 3d: ifeq 5b
      // 40: goto 4d
      // 43: ldc2_w 6814474475860479809
      // 46: lload 2
      // 47: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: fconst_1
      // 4e: goto 66
      // 51: ldc2_w 6814474475860479809
      // 54: lload 2
      // 55: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: fconst_0
      // 5c: goto 66
      // 5f: aload 0
      // 60: getfield a/O_.ie La/Le;
      // 63: invokevirtual a/Le.D ()F
      // 66: freturn
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 30): 31 a/Pl
      // try (26 -> 37): 37 a/Pl
   }

   private float p(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = ab ^ var2;
      long var4 = var2 ^ 82864529451272L;
      return 15.0F + 23.0F * this.O(new Object[]{var4});
   }

   private static boolean d(Object[] param0) {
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
      // 04: checkcast a/Ib
      // 07: astore 1
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: pop
      // 13: getstatic a/O_.ab J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w -4250457151492073638
      // 1c: lload 2
      // 1d: invokedynamic p (JJ)[I bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 1
      // 25: bipush 0
      // 26: anewarray 259
      // 29: invokevirtual a/Ib.I ([Ljava/lang/Object;)F
      // 2c: aload 4
      // 2e: ifnonnull 58
      // 31: fconst_0
      // 32: fcmpl
      // 33: ifne 75
      // 36: goto 43
      // 39: ldc2_w -4250388815867489069
      // 3c: lload 2
      // 3d: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 1
      // 44: bipush 0
      // 45: anewarray 259
      // 48: invokevirtual a/Ib.p ([Ljava/lang/Object;)F
      // 4b: goto 58
      // 4e: ldc2_w -4250388815867489069
      // 51: lload 2
      // 52: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: ldc_w 8.0
      // 5b: fcmpl
      // 5c: aload 4
      // 5e: ifnonnull 72
      // 61: iflt 75
      // 64: goto 71
      // 67: ldc2_w -4250388815867489069
      // 6a: lload 2
      // 6b: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: bipush 1
      // 72: goto 76
      // 75: bipush 0
      // 76: ireturn
      // try (21 -> 30): 31 a/Pl
      // try (27 -> 39): 40 a/Pl
      // try (44 -> 49): 50 a/Pl
   }

   private Is b(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: pop
      // 0c: getstatic a/O_.ab J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: ldc2_w 3091215372015253695
      // 15: lload 3
      // 16: invokedynamic p (JJ)[I bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 5
      // 1d: aload 0
      // 1e: aload 5
      // 20: ifnonnull 51
      // 23: getfield a/O_.ir La/Ln;
      // 26: ifnonnull 50
      // 29: goto 36
      // 2c: ldc2_w 3091429056845265718
      // 2f: lload 3
      // 30: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/O_.ii La/MW;
      // 3a: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 3d: checkcast a/od
      // 40: invokevirtual a/od.m ()I
      // 43: goto 57
      // 46: ldc2_w 3091429056845265718
      // 49: lload 3
      // 4a: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: getfield a/O_.ir La/Ln;
      // 54: invokevirtual a/Ln.q ()I
      // 57: istore 6
      // 59: aload 0
      // 5a: lload 3
      // 5b: lconst_0
      // 5c: lcmp
      // 5d: iflt 86
      // 60: aload 5
      // 62: ifnonnull 86
      // 65: getfield a/O_.iU La/Is;
      // 68: ifnull a0
      // 6b: goto 78
      // 6e: ldc2_w 3091429056845265718
      // 71: lload 3
      // 72: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 0
      // 79: goto 86
      // 7c: ldc2_w 3091429056845265718
      // 7f: lload 3
      // 80: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 5
      // 88: ifnonnull e9
      // 8b: getfield a/O_.ib I
      // 8e: iload 6
      // 90: if_icmpeq e8
      // 93: goto a0
      // 96: ldc2_w 3091429056845265718
      // 99: lload 3
      // 9a: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: iload 6
      // a2: sipush 21754
      // a5: ldc2_w 4121986765874113203
      // a8: lload 3
      // a9: lxor
      // aa: invokedynamic s (IJ)I bsm=a/O_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: iushr
      // b0: sipush 14452
      // b3: ldc2_w 8207671376807609913
      // b6: lload 3
      // b7: lxor
      // b8: invokedynamic s (IJ)I bsm=a/O_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: iand
      // be: i2f
      // bf: ldc_w 255.0
      // c2: fdiv
      // c3: fstore 7
      // c5: aload 0
      // c6: aload 1
      // c7: bipush 1
      // c8: aaload
      // c9: checkcast a/Po
      // cc: getstatic a/od.T La/od;
      // cf: ldc_w 0.1
      // d2: fload 7
      // d4: fmul
      // d5: f2d
      // d6: invokevirtual a/od.k (D)La/od;
      // d9: invokestatic a/Km.s (La/od;)La/Wi;
      // dc: invokevirtual a/Po.q (La/pD;)La/Is;
      // df: putfield a/O_.iU La/Is;
      // e2: aload 0
      // e3: iload 6
      // e5: putfield a/O_.ib I
      // e8: aload 0
      // e9: getfield a/O_.iU La/Is;
      // ec: areturn
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 32): 32 a/Pl
      // try (40 -> 49): 50 a/Pl
      // try (47 -> 55): 56 a/Pl
      // try (60 -> 65): 66 a/Pl
   }

   private boolean s(Object[] param1) {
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
      // 00c: getstatic a/O_.ab J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w 8684365130072091356
      // 015: lload 2
      // 016: invokedynamic p (JJ)[I bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: aload 0
      // 01c: invokevirtual a/O_.q ()La/f;
      // 01f: astore 5
      // 021: astore 4
      // 023: aload 5
      // 025: aload 4
      // 027: ifnonnull 03c
      // 02a: ifnull 05a
      // 02d: goto 03a
      // 030: ldc2_w 8684578677446109525
      // 033: lload 2
      // 034: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: aload 5
      // 03c: aload 4
      // 03e: lconst_1
      // 03f: lload 2
      // 040: lcmp
      // 041: ifgt 06c
      // 044: ifnonnull 06a
      // 047: invokevirtual a/f.E ()Z
      // 04a: ifeq 066
      // 04d: goto 05a
      // 050: ldc2_w 8684578677446109525
      // 053: lload 2
      // 054: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: bipush 0
      // 05b: ireturn
      // 05c: ldc2_w 8684578677446109525
      // 05f: lload 2
      // 060: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 0
      // 067: getfield a/O_.il La/f;
      // 06a: aload 4
      // 06c: ifnonnull 120
      // 06f: aload 5
      // 071: if_acmpeq 11e
      // 074: goto 081
      // 077: ldc2_w 8684578677446109525
      // 07a: lload 2
      // 07b: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: aload 0
      // 082: aload 5
      // 084: invokevirtual a/f.p ()La/A1;
      // 087: fconst_0
      // 088: aload 4
      // 08a: ifnonnull 0e8
      // 08d: goto 09a
      // 090: ldc2_w 8684578677446109525
      // 093: lload 2
      // 094: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: getstatic a/O_.i0 La/MH;
      // 09d: aload 5
      // 09f: invokevirtual a/f.L ()La/vZ;
      // 0a2: invokestatic a/Le.T (La/A1;FLa/MH;La/vZ;)La/Le;
      // 0a5: putfield a/O_.ij La/Le;
      // 0a8: aload 0
      // 0a9: aload 5
      // 0ab: invokevirtual a/f.p ()La/A1;
      // 0ae: fconst_0
      // 0af: getstatic a/O_.i0 La/MH;
      // 0b2: aload 5
      // 0b4: invokevirtual a/f.L ()La/vZ;
      // 0b7: invokestatic a/Le.T (La/A1;FLa/MH;La/vZ;)La/Le;
      // 0ba: putfield a/O_.iQ La/Le;
      // 0bd: aload 0
      // 0be: aload 5
      // 0c0: invokevirtual a/f.p ()La/A1;
      // 0c3: aload 0
      // 0c4: getfield a/O_.is La/M8;
      // 0c7: invokevirtual a/M8.U ()Z
      // 0ca: ifeq 0eb
      // 0cd: goto 0da
      // 0d0: ldc2_w 8684578677446109525
      // 0d3: lload 2
      // 0d4: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: fconst_1
      // 0db: goto 0e8
      // 0de: ldc2_w 8684578677446109525
      // 0e1: lload 2
      // 0e2: invokedynamic p (Ljava/lang/Object;JJ)La/Pl; bsm=a/O_.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: goto 0ec
      // 0eb: fconst_0
      // 0ec: getstatic a/MH.D La/MH;
      // 0ef: aload 5
      // 0f1: invokevirtual a/f.L ()La/vZ;
      // 0f4: invokestatic a/Le.T (La/A1;FLa/MH;La/vZ;)La/Le;
      // 0f7: putfield a/O_.ie La/Le;
      // 0fa: aload 0
      // 0fb: aload 5
      // 0fd: invokevirtual a/f.p ()La/A1;
      // 100: aload 0
      // 101: getfield a/O_.ii La/MW;
      // 104: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 107: checkcast a/od
      // 10a: invokevirtual a/od.m ()I
      // 10d: aload 5
      // 10f: invokevirtual a/f.L ()La/vZ;
      // 112: invokestatic a/Ln.G (La/A1;ILa/vZ;)La/Ln;
      // 115: putfield a/O_.ir La/Ln;
      // 118: aload 0
      // 119: aload 5
      // 11b: putfield a/O_.il La/f;
      // 11e: aload 5
      // 120: aload 0
      // 121: getfield a/O_.i1 La/VV;
      // 124: invokevirtual a/f.F (La/Vb;)V
      // 127: bipush 1
      // 128: ireturn
      // try (19 -> 23): 24 a/Pl
      // try (29 -> 37): 38 a/Pl
      // try (35 -> 44): 44 a/Pl
      // try (50 -> 54): 55 a/Pl
      // try (52 -> 65): 66 a/Pl
      // try (59 -> 91): 92 a/Pl
      // try (70 -> 97): 98 a/Pl
   }

   static {
      long var22 = ab ^ 116664753599462L;
      c();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var17 = new long[8];
      int var14 = 0;
      String var15 = "\u008f³¨C\u0004\u0094à\u0006üø<ÏOVtnÅG\u0003Ã\u0019\u0080F+\bÎ\fS*\u0007^RµüV>Oï5|\u0001Ró\u0083Á¨-·";
      int var16 = "\u008f³¨C\u0004\u0094à\u0006üø<ÏOVtnÅG\u0003Ã\u0019\u0080F+\bÎ\fS*\u0007^RµüV>Oï5|\u0001Ró\u0083Á¨-·".length();
      byte var13 = 0;

      label43:
      while (true) {
         int var10001 = var13;
         var13 += 8;
         byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
         long[] var25 = var17;
         var10001 = var14++;
         long var31 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
         byte var34 = -1;

         while (true) {
            long var19 = var31;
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
            long var38 = (var21[0] & 255L) << 56
               | (var21[1] & 255L) << 48
               | (var21[2] & 255L) << 40
               | (var21[3] & 255L) << 32
               | (var21[4] & 255L) << 24
               | (var21[5] & 255L) << 16
               | (var21[6] & 255L) << 8
               | var21[7] & 255L;
            switch (var34) {
               case 0:
                  var25[var10001] = var38;
                  if (var13 >= var16) {
                     bb = var17;
                     db = new ConcurrentHashMap();
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var22 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[2];
                     int var4 = 0;
                     String var5 = "\u001fa4;«HèØ\u0010=\u00052tÄíU";
                     int var6 = "\u001fa4;«HèØ\u0010=\u00052tÄíU".length();
                     byte var3 = 0;

                     do {
                        int var29 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var29, var3).getBytes("ISO-8859-1");
                        var29 = var4++;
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
                        var38 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var37 = -1;
                        var0[var29] = var38;
                     } while (var3 < var6);

                     iR = vQ.Q(var0[0], Lx.F);
                     iO = vQ.Q(var0[1], Lx.w);
                     iA = vQ.Q(var0[1], Lx.h);
                     i0 = MH.c(0.5, 2.0, 20000.0);
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var38;
                  if (var13 < var16) {
                     continue label43;
                  }

                  var15 = "Ï]7\u009bÆÊ¤¸ßâf?\u008fzÿµ";
                  var16 = "Ï]7\u009bÆÊ¤¸ßâf?\u008fzÿµ".length();
                  var13 = 0;
            }

            byte var28 = var13;
            var13 += 8;
            var18 = var15.substring(var28, var13).getBytes("ISO-8859-1");
            var25 = var17;
            var10001 = var14++;
            var31 = (var18[0] & 255L) << 56
               | (var18[1] & 255L) << 48
               | (var18[2] & 255L) << 40
               | (var18[3] & 255L) << 32
               | (var18[4] & 255L) << 24
               | (var18[5] & 255L) << 16
               | (var18[6] & 255L) << 8
               | var18[7] & 255L;
            var34 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21672;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = db.get(var14);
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
      long var5 = bb[var3];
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
      Object[] var9 = (Object[])eb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            eb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/O_", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = db.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/O_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (kb[var4] != null) {
         return var4;
      }

      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 53;
         case 1 -> 27;
         case 2 -> 16;
         case 3 -> 40;
         case 4 -> 42;
         case 5 -> 19;
         case 6 -> 2;
         case 7 -> 13;
         case 8 -> 22;
         case 9 -> 15;
         case 10 -> 11;
         case 11 -> 58;
         case 12 -> 51;
         case 13 -> 48;
         case 14 -> 18;
         case 15 -> 43;
         case 16 -> 61;
         case 17 -> 33;
         case 18 -> 63;
         case 19 -> 45;
         case 20 -> 56;
         case 21 -> 12;
         case 22 -> 55;
         case 23 -> 14;
         case 24 -> 23;
         case 25 -> 26;
         case 26 -> 35;
         case 27 -> 25;
         case 28 -> 44;
         case 29 -> 59;
         case 30 -> 20;
         case 31 -> 49;
         case 32 -> 9;
         case 33 -> 10;
         case 34 -> 39;
         case 35 -> 7;
         case 36 -> 54;
         case 37 -> 28;
         case 38 -> 4;
         case 39 -> 17;
         case 40 -> 38;
         case 41 -> 34;
         case 42 -> 57;
         case 43 -> 36;
         case 44 -> 47;
         case 45 -> 37;
         case 46 -> 24;
         case 47 -> 60;
         case 48 -> 8;
         case 49 -> 1;
         case 50 -> 41;
         case 51 -> 6;
         case 52 -> 32;
         case 53 -> 5;
         case 54 -> 29;
         case 55 -> 3;
         case 56 -> 0;
         case 57 -> 21;
         case 58 -> 46;
         case 59 -> 62;
         case 60 -> 30;
         case 61 -> 50;
         case 62 -> 52;
         default -> 31;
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
      gb[0] = "tX\u0005i";
      gb[1] = "\u0019!m\u0018";
      gb[2] = ")0p\n\u001f";
      gb[3] = "g\u001b";
      gb[4] = "-\u0018X[\"9&\u0017I\u0014C7-\u001cMN";
      gb[5] = "\u001dIZV\r\u0019Z\u0016UN\u007f]$\u0017S\u001e\u001fGK@N\u001b\u0018#";
      gb[6] = "f (K{zn(01}B:w<A/syu5]\u0014{= %\n%8?)91";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(kb[var4], false, O_.class.getClassLoader());
            gb[var4] = var5;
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
      Object var5 = gb[var4];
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
            gb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(306560944525288L, 0L);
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
      Object var5 = gb[var4];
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
            gb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(306560944525288L, 0L);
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
                  gb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(306560944525288L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'e' && var8 != 181 && var8 != 198 && var8 != 249) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'p') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'e') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 198) {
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
         throw new RuntimeException("a/O_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
