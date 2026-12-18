package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class O7 extends OB {
   private static final float wE = 20.0F;
   private static final float wj = 360.0F;
   private static final float wz = 180.0F;
   private static final MH wh;
   private static final vQ wR;
   private static final G4 wC;
   private static final G4 w7;
   public final Mk wm = new Mk(this, 0.0F, Kw.e);
   public final M8 wZ = new M8(this, false, Kw.e);
   public final MW<od> wQ = new MW<>(this, od.L, Kw.H);
   private final me we = new me();
   private final VS w3 = new VS(this);
   private @Nullable Po wK;
   private @Nullable f w6;
   private @Nullable Le wV;
   private @Nullable Is w5;
   private @Nullable Is wi;
   private @Nullable od wo;
   private float wP = Float.NaN;
   private static final long ab = odd.zF(MethodHandles.lookup().lookupClass());
   private static final String bb;
   private static final Object[] db = new Object[7];
   private static final String[] eb = new String[7];

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      this.wK = var4;
      this.w5 = null;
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
      // 00: getstatic a/O7.ab J
      // 03: ldc2_w 100179861848289
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 76780917530163
      // 0f: lxor
      // 10: lstore 7
      // 12: pop2
      // 13: ldc2_w -9073338584792621120
      // 16: lload 5
      // 18: invokedynamic à (JJ)[I bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: aload 0
      // 1e: lload 7
      // 20: bipush 1
      // 21: anewarray 133
      // 24: dup_x2
      // 25: dup_x2
      // 26: pop
      // 27: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a: bipush 0
      // 2b: swap
      // 2c: aastore
      // 2d: invokevirtual a/O7.C ([Ljava/lang/Object;)V
      // 30: astore 9
      // 32: aload 0
      // 33: getfield a/O7.wZ La/M8;
      // 36: invokevirtual a/M8.U ()Z
      // 39: istore 10
      // 3b: aload 0
      // 3c: iload 10
      // 3e: ifeq 51
      // 41: ldc 20.0
      // 43: goto 53
      // 46: ldc2_w -9073095663549516400
      // 49: lload 5
      // 4b: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: ldc 26.0
      // 53: fload 1
      // 54: aload 9
      // 56: ifnonnull 80
      // 59: fload 2
      // 5a: invokestatic java/lang/Math.clamp (FFF)F
      // 5d: iload 10
      // 5f: ifeq 83
      // 62: goto 70
      // 65: ldc2_w -9073095663549516400
      // 68: lload 5
      // 6a: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: ldc 20.0
      // 72: goto 80
      // 75: ldc2_w -9073095663549516400
      // 78: lload 5
      // 7a: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: goto 85
      // 83: ldc 16.0
      // 85: fload 3
      // 86: fload 4
      // 88: invokestatic java/lang/Math.clamp (FFF)F
      // 8b: invokevirtual a/O7.I (FF)V
      // 8e: return
      // try (30 -> 35): 35 a/Pl
      // try (40 -> 47): 48 a/Pl
      // try (43 -> 53): 54 a/Pl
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
      // 000: getstatic a/O7.ab J
      // 003: ldc2_w 140623883952896
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6776753776672555999
      // 00b: lload 2
      // 00c: invokedynamic à (JJ)[I bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/O7.wK La/Po;
      // 015: astore 5
      // 017: astore 4
      // 019: aload 5
      // 01b: ifnonnull 029
      // 01e: return
      // 01f: ldc2_w -6776572282190145935
      // 022: lload 2
      // 023: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: athrow
      // 029: aload 0
      // 02a: aload 4
      // 02c: ifnonnull 0a8
      // 02f: getfield a/O7.w5 La/Is;
      // 032: ifnull 075
      // 035: goto 042
      // 038: ldc2_w -6776572282190145935
      // 03b: lload 2
      // 03c: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: aload 0
      // 043: aload 4
      // 045: ifnonnull 0a8
      // 048: goto 055
      // 04b: ldc2_w -6776572282190145935
      // 04e: lload 2
      // 04f: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: getfield a/O7.wQ La/MW;
      // 058: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 05b: checkcast a/od
      // 05e: aload 0
      // 05f: getfield a/O7.wo La/od;
      // 062: invokevirtual a/od.equals (Ljava/lang/Object;)Z
      // 065: ifne 0b5
      // 068: goto 075
      // 06b: ldc2_w -6776572282190145935
      // 06e: lload 2
      // 06f: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: aload 0
      // 076: aload 5
      // 078: aload 0
      // 079: getfield a/O7.wQ La/MW;
      // 07c: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 07f: checkcast a/od
      // 082: invokestatic a/Km.s (La/od;)La/Wi;
      // 085: invokevirtual a/Po.q (La/pD;)La/Is;
      // 088: putfield a/O7.w5 La/Is;
      // 08b: aload 0
      // 08c: aload 5
      // 08e: getstatic a/od.T La/od;
      // 091: invokestatic a/Km.s (La/od;)La/Wi;
      // 094: invokevirtual a/Po.q (La/pD;)La/Is;
      // 097: putfield a/O7.wi La/Is;
      // 09a: aload 0
      // 09b: goto 0a8
      // 09e: ldc2_w -6776572282190145935
      // 0a1: lload 2
      // 0a2: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 0
      // 0a9: getfield a/O7.wQ La/MW;
      // 0ac: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 0af: checkcast a/od
      // 0b2: putfield a/O7.wo La/od;
      // 0b5: aload 1
      // 0b6: fconst_0
      // 0b7: fconst_0
      // 0b8: aload 0
      // 0b9: invokevirtual a/O7.P ()F
      // 0bc: aload 0
      // 0bd: invokevirtual a/O7.s ()F
      // 0c0: aload 0
      // 0c1: getfield a/O7.wZ La/M8;
      // 0c4: invokevirtual a/M8.U ()Z
      // 0c7: ifeq 0da
      // 0ca: getstatic a/O7.w7 La/G4;
      // 0cd: goto 0dd
      // 0d0: ldc2_w -6776572282190145935
      // 0d3: lload 2
      // 0d4: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: getstatic a/O7.wC La/G4;
      // 0dd: aload 0
      // 0de: getfield a/O7.w5 La/Is;
      // 0e1: invokeinterface a/KN.R (FFFFLa/G4;La/Is;)V 7
      // 0e6: aload 0
      // 0e7: aload 4
      // 0e9: ifnonnull 10d
      // 0ec: getfield a/O7.wi La/Is;
      // 0ef: ifnull 187
      // 0f2: goto 0ff
      // 0f5: ldc2_w -6776572282190145935
      // 0f8: lload 2
      // 0f9: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 0
      // 100: goto 10d
      // 103: ldc2_w -6776572282190145935
      // 106: lload 2
      // 107: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: aload 4
      // 10f: ifnonnull 13d
      // 112: getfield a/O7.we La/me;
      // 115: aload 5
      // 117: getstatic a/O7.bb Ljava/lang/String;
      // 11a: ldc 12.0
      // 11c: invokevirtual a/me.R (La/Po;Ljava/lang/String;F)Z
      // 11f: ifeq 187
      // 122: goto 12f
      // 125: ldc2_w -6776572282190145935
      // 128: lload 2
      // 129: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: aload 0
      // 130: goto 13d
      // 133: ldc2_w -6776572282190145935
      // 136: lload 2
      // 137: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: getfield a/O7.we La/me;
      // 140: aload 1
      // 141: fconst_0
      // 142: fconst_0
      // 143: aload 0
      // 144: invokevirtual a/O7.P ()F
      // 147: aload 0
      // 148: invokevirtual a/O7.s ()F
      // 14b: aload 0
      // 14c: aload 4
      // 14e: ifnonnull 179
      // 151: getfield a/O7.wV La/Le;
      // 154: ifnonnull 178
      // 157: goto 164
      // 15a: ldc2_w -6776572282190145935
      // 15d: lload 2
      // 15e: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: aload 0
      // 165: getfield a/O7.wm La/Mk;
      // 168: invokevirtual a/Mk.V ()F
      // 16b: goto 17f
      // 16e: ldc2_w -6776572282190145935
      // 171: lload 2
      // 172: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: aload 0
      // 179: getfield a/O7.wV La/Le;
      // 17c: invokevirtual a/Le.D ()F
      // 17f: fconst_1
      // 180: aload 0
      // 181: getfield a/O7.wi La/Is;
      // 184: invokevirtual a/me.u (La/KN;FFFFFFLa/Is;)V
      // 187: return
      // try (11 -> 14): 14 a/Pl
      // try (18 -> 23): 24 a/Pl
      // try (21 -> 31): 32 a/Pl
      // try (28 -> 43): 44 a/Pl
      // try (36 -> 64): 65 a/Pl
      // try (74 -> 87): 87 a/Pl
      // try (92 -> 100): 101 a/Pl
      // try (98 -> 106): 107 a/Pl
      // try (111 -> 119): 120 a/Pl
      // try (113 -> 125): 126 a/Pl
      // try (130 -> 143): 144 a/Pl
      // try (141 -> 152): 152 a/Pl
   }

   private void C(Object[] param1) {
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
      // 00c: getstatic a/O7.ab J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: ldc2_w -2390480295247330554
      // 015: lload 2
      // 016: invokedynamic à (JJ)[I bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: aload 0
      // 01c: invokevirtual a/O7.q ()La/f;
      // 01f: astore 5
      // 021: aload 0
      // 022: getfield a/O7.wm La/Mk;
      // 025: invokevirtual a/Mk.V ()F
      // 028: fstore 6
      // 02a: astore 4
      // 02c: aload 5
      // 02e: aload 4
      // 030: ifnonnull 045
      // 033: ifnull 072
      // 036: goto 043
      // 039: ldc2_w -2390377965467784874
      // 03c: lload 2
      // 03d: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: aload 5
      // 045: invokevirtual a/f.E ()Z
      // 048: aload 4
      // 04a: ifnonnull 06f
      // 04d: ifne 072
      // 050: goto 05d
      // 053: ldc2_w -2390377965467784874
      // 056: lload 2
      // 057: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: fload 6
      // 05f: invokestatic java/lang/Float.isFinite (F)Z
      // 062: goto 06f
      // 065: ldc2_w -2390377965467784874
      // 068: lload 2
      // 069: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: ifne 073
      // 072: return
      // 073: aload 0
      // 074: aload 4
      // 076: ifnonnull 0bc
      // 079: getfield a/O7.w6 La/f;
      // 07c: aload 5
      // 07e: if_acmpeq 0bb
      // 081: goto 08e
      // 084: ldc2_w -2390377965467784874
      // 087: lload 2
      // 088: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 0
      // 08f: aload 5
      // 091: invokevirtual a/f.p ()La/A1;
      // 094: fload 6
      // 096: getstatic a/O7.wh La/MH;
      // 099: aload 5
      // 09b: invokevirtual a/f.L ()La/vZ;
      // 09e: invokestatic a/Le.T (La/A1;FLa/MH;La/vZ;)La/Le;
      // 0a1: putfield a/O7.wV La/Le;
      // 0a4: aload 0
      // 0a5: aload 5
      // 0a7: putfield a/O7.w6 La/f;
      // 0aa: aload 0
      // 0ab: fload 6
      // 0ad: putfield a/O7.wP F
      // 0b0: return
      // 0b1: ldc2_w -2390377965467784874
      // 0b4: lload 2
      // 0b5: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: aload 0
      // 0bc: getfield a/O7.wV La/Le;
      // 0bf: astore 7
      // 0c1: aload 7
      // 0c3: ifnull 0ef
      // 0c6: fload 6
      // 0c8: aload 4
      // 0ca: ifnonnull 0ff
      // 0cd: goto 0da
      // 0d0: ldc2_w -2390377965467784874
      // 0d3: lload 2
      // 0d4: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aload 0
      // 0db: getfield a/O7.wP F
      // 0de: fcmpl
      // 0df: ifne 0fa
      // 0e2: goto 0ef
      // 0e5: ldc2_w -2390377965467784874
      // 0e8: lload 2
      // 0e9: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: return
      // 0f0: ldc2_w -2390377965467784874
      // 0f3: lload 2
      // 0f4: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/O7.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: aload 7
      // 0fc: invokevirtual a/Le.D ()F
      // 0ff: fstore 8
      // 101: fload 6
      // 103: fload 8
      // 105: fsub
      // 106: ldc 360.0
      // 108: frem
      // 109: ldc 360.0
      // 10b: fadd
      // 10c: ldc 180.0
      // 10e: fadd
      // 10f: ldc 360.0
      // 111: frem
      // 112: ldc 180.0
      // 114: fsub
      // 115: fstore 9
      // 117: aload 7
      // 119: fload 8
      // 11b: fload 9
      // 11d: fadd
      // 11e: getstatic a/O7.wR La/vQ;
      // 121: invokevirtual a/Le.s (FLa/t;)V
      // 124: aload 0
      // 125: fload 6
      // 127: putfield a/O7.wP F
      // 12a: aload 5
      // 12c: aload 0
      // 12d: getfield a/O7.w3 La/VS;
      // 130: invokevirtual a/f.F (La/Vb;)V
      // 133: return
      // try (23 -> 27): 28 a/Pl
      // try (33 -> 37): 38 a/Pl
      // try (36 -> 44): 45 a/Pl
      // try (51 -> 57): 58 a/Pl
      // try (54 -> 78): 78 a/Pl
      // try (85 -> 90): 91 a/Pl
      // try (87 -> 99): 100 a/Pl
      // try (95 -> 105): 105 a/Pl
   }

   static {
      long var10 = ab ^ 45893913024518L;
      c();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var10 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("¨\u008b\u0010Ð\u008f\u009a¹ñçL-ø^2\u0099ö".getBytes("ISO-8859-1"));
      String var14 = b(var9).intern();
      byte var10001 = -1;
      bb = var14;
      Cipher var2;
      var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var10 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -2911684823133457877L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var16 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      var10001 = -1;
      long var0 = var16;
      wh = MH.c(0.01, 0.1, 7200.0);
      wR = vQ.Q(var0, Lx.F);
      wC = G4.k(7.0);
      w7 = G4.k(10.0);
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (eb[var4] != null) {
         return var4;
      }

      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 16;
         case 1 -> 36;
         case 2 -> 8;
         case 3 -> 53;
         case 4 -> 43;
         case 5 -> 40;
         case 6 -> 5;
         case 7 -> 54;
         case 8 -> 35;
         case 9 -> 50;
         case 10 -> 37;
         case 11 -> 21;
         case 12 -> 29;
         case 13 -> 22;
         case 14 -> 51;
         case 15 -> 30;
         case 16 -> 46;
         case 17 -> 18;
         case 18 -> 58;
         case 19 -> 9;
         case 20 -> 52;
         case 21 -> 12;
         case 22 -> 13;
         case 23 -> 49;
         case 24 -> 1;
         case 25 -> 6;
         case 26 -> 38;
         case 27 -> 14;
         case 28 -> 34;
         case 29 -> 28;
         case 30 -> 31;
         case 31 -> 11;
         case 32 -> 26;
         case 33 -> 62;
         case 34 -> 60;
         case 35 -> 48;
         case 36 -> 2;
         case 37 -> 41;
         case 38 -> 24;
         case 39 -> 25;
         case 40 -> 17;
         case 41 -> 63;
         case 42 -> 20;
         case 43 -> 0;
         case 44 -> 32;
         case 45 -> 23;
         case 46 -> 45;
         case 47 -> 57;
         case 48 -> 10;
         case 49 -> 56;
         case 50 -> 42;
         case 51 -> 61;
         case 52 -> 19;
         case 53 -> 4;
         case 54 -> 33;
         case 55 -> 44;
         case 56 -> 27;
         case 57 -> 15;
         case 58 -> 7;
         case 59 -> 59;
         case 60 -> 39;
         case 61 -> 55;
         case 62 -> 47;
         default -> 3;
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

      eb[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      db[0] = "\u0000!\u0014u";
      db[1] = ":ME:";
      db[2] = "&\n^DL";
      db[3] = "\u0015\u0014";
      db[4] = "\u0003\u001f~fH\"\b\u0010o)),\u0003\u001bks";
      db[5] = "~U\u0016oi\u0015%G\u001el\u000fJG\u001dDarQ|B\u0002 \u007f(";
      db[6] = "o\b+o`\u001a6\u00007P9e?Tqm!^i\u000e4hP\\>Tt!k\nd\u0011qP";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = db[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(eb[var4], false, O7.class.getClassLoader());
            db[var4] = var5;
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
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = eb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            db[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(317080614896881L, 0L);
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
      Object var5 = db[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = eb[var4];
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
            db[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(317080614896881L, 0L);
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
            var23 = f(317080614896881L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'U' && var8 != 230 && var8 != 229 && var8 != 'X') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)db[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 224) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)db[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 230) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/O7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
