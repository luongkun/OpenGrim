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

public abstract class qW extends OB {
   private static final float Pa = 14.0F;
   private final Hp PW;
   public final Mk Pt;
   public final fz PY;
   private final lF PF;
   private @Nullable Po Pd;
   private @Nullable Is Pb;
   private boolean Pl;
   private float PJ;
   private static final long bb = odd.KU(MethodHandles.lookup().lookupClass());
   private static final long[] db;
   private static final ConcurrentMap eb;
   private static final Map gb = new HashMap(13);
   private static final long lb;
   private static final Object[] mb = new Object[74];
   private static final String[] pb = new String[74];

   public qW() {
      long var1 = bb ^ 38823804256537L;
      super();
      this.PW = new Hp();
      this.Pt = new Mk(this, 0.0F, e<"Ý">(4081783412831894275L, var1));
      this.PY = new fz();
      this.PF = new lF(this, e<"H">(lb, e<"Ý">(4088506865819996000L, var1), 4081571684087998477L, var1));
      this.PJ = Float.NaN;
   }

   abstract Is M(Object[] var1);

   abstract void X(Object[] var1);

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qW.bb J
      // 003: ldc2_w 79172752857176
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 7777049531434
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w -6774313351718812837
      // 014: lload 2
      // 015: invokedynamic H (JJ)[I bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: aload 0
      // 01b: getfield a/qW.Pd La/Po;
      // 01e: astore 7
      // 020: astore 6
      // 022: aload 7
      // 024: ifnonnull 032
      // 027: return
      // 028: ldc2_w -6773591017792103494
      // 02b: lload 2
      // 02c: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: athrow
      // 032: aload 0
      // 033: getfield a/qW.Pb La/Is;
      // 036: astore 8
      // 038: aload 6
      // 03a: ifnonnull 06e
      // 03d: aload 8
      // 03f: ifnonnull 074
      // 042: goto 04f
      // 045: ldc2_w -6773591017792103494
      // 048: lload 2
      // 049: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 7
      // 051: ldc2_w -6775161998117475498
      // 054: lload 2
      // 055: invokedynamic Ý (JJ)La/od; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: ldc2_w -6775560536253976665
      // 05d: lload 2
      // 05e: invokedynamic H (Ljava/lang/Object;JJ)La/Wi; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: ldc2_w -6775035301450796497
      // 066: lload 2
      // 067: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: astore 8
      // 06e: aload 0
      // 06f: aload 8
      // 071: putfield a/qW.Pb La/Is;
      // 074: aload 0
      // 075: ldc2_w -6780387917950925257
      // 078: lload 2
      // 079: invokedynamic T (Ljava/lang/Object;JJ)La/CJE; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc2_w -6775293713885336524
      // 081: lload 2
      // 082: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: fstore 9
      // 089: aload 0
      // 08a: ldc2_w -6780387917950925257
      // 08d: lload 2
      // 08e: invokedynamic T (Ljava/lang/Object;JJ)La/CJE; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ldc2_w -6781107190541841989
      // 096: lload 2
      // 097: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: fstore 10
      // 09e: aload 0
      // 09f: ldc2_w -6775652438396311494
      // 0a2: lload 2
      // 0a3: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: fload 9
      // 0aa: fsub
      // 0ab: aload 0
      // 0ac: ldc2_w -6780387917950925257
      // 0af: lload 2
      // 0b0: invokedynamic T (Ljava/lang/Object;JJ)La/CJE; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ldc2_w -6780805415843511749
      // 0b8: lload 2
      // 0b9: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: fsub
      // 0bf: fstore 11
      // 0c1: aload 0
      // 0c2: ldc2_w -6773540262476736444
      // 0c5: lload 2
      // 0c6: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: fload 10
      // 0cd: fsub
      // 0ce: aload 0
      // 0cf: ldc2_w -6780387917950925257
      // 0d2: lload 2
      // 0d3: invokedynamic T (Ljava/lang/Object;JJ)La/CJE; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w -6773831708191013704
      // 0db: lload 2
      // 0dc: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: fsub
      // 0e2: fstore 12
      // 0e4: fload 11
      // 0e6: aload 6
      // 0e8: ifnonnull 10c
      // 0eb: fconst_0
      // 0ec: fcmpg
      // 0ed: ifle 111
      // 0f0: goto 0fd
      // 0f3: ldc2_w -6773591017792103494
      // 0f6: lload 2
      // 0f7: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: fload 12
      // 0ff: goto 10c
      // 102: ldc2_w -6773591017792103494
      // 105: lload 2
      // 106: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: fconst_0
      // 10d: fcmpg
      // 10e: ifgt 11c
      // 111: return
      // 112: ldc2_w -6773591017792103494
      // 115: lload 2
      // 116: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aload 1
      // 11d: fload 9
      // 11f: fload 10
      // 121: fload 11
      // 123: fload 12
      // 125: aload 0
      // 126: getfield a/qW.PW La/Hp;
      // 129: fload 12
      // 12b: fconst_2
      // 12c: fdiv
      // 12d: f2d
      // 12e: ldc2_w -6781201181985866191
      // 131: lload 2
      // 132: invokedynamic T (Ljava/lang/Object;DJJ)La/G4; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: aload 0
      // 138: aload 7
      // 13a: lload 4
      // 13c: bipush 2
      // 13d: anewarray 166
      // 140: dup_x2
      // 141: dup_x2
      // 142: pop
      // 143: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 146: bipush 1
      // 147: swap
      // 148: aastore
      // 149: dup_x1
      // 14a: swap
      // 14b: bipush 0
      // 14c: swap
      // 14d: aastore
      // 14e: ldc2_w -6774707796820326022
      // 151: lload 2
      // 152: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: ldc2_w -6774544458697840165
      // 15a: lload 2
      // 15b: invokedynamic T (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: aload 1
      // 161: fload 9
      // 163: fload 11
      // 165: ldc 14.0
      // 167: fsub
      // 168: aload 0
      // 169: getfield a/qW.PF La/lF;
      // 16c: ldc2_w -6773455061090924818
      // 16f: lload 2
      // 170: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: fconst_0
      // 176: fconst_1
      // 177: invokestatic java/lang/Math.clamp (FFF)F
      // 17a: fmul
      // 17b: fadd
      // 17c: ldc 7.0
      // 17e: fadd
      // 17f: fload 10
      // 181: fload 12
      // 183: fconst_2
      // 184: fdiv
      // 185: fadd
      // 186: ldc 7.0
      // 188: fconst_2
      // 189: fconst_0
      // 18a: ldc 360.0
      // 18c: aload 8
      // 18e: ldc2_w -6775319201515058676
      // 191: lload 2
      // 192: invokedynamic T (Ljava/lang/Object;FFFFFFLjava/lang/Object;JJ)V bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: return
      // try (17 -> 20): 20 a/Pl
      // try (27 -> 31): 32 a/Pl
      // try (96 -> 102): 103 a/Pl
      // try (99 -> 108): 109 a/Pl
      // try (113 -> 117): 117 a/Pl
   }

   @Override
   protected void l(MQ param1, long param2, Po param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qW.bb J
      // 03: ldc2_w 42801359998575
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 4020486358413464940
      // 0c: lload 5
      // 0e: invokedynamic H (JJ)[I bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: aload 7
      // 18: ifnonnull 4b
      // 1b: getfield a/qW.Pd La/Po;
      // 1e: aload 4
      // 20: if_acmpeq 59
      // 23: goto 31
      // 26: ldc2_w 4019515683878276493
      // 29: lload 5
      // 2b: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 0
      // 32: aload 4
      // 34: putfield a/qW.Pd La/Po;
      // 37: aload 0
      // 38: aconst_null
      // 39: putfield a/qW.Pb La/Is;
      // 3c: aload 0
      // 3d: goto 4b
      // 40: ldc2_w 4019515683878276493
      // 43: lload 5
      // 45: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: bipush 0
      // 4c: anewarray 166
      // 4f: ldc2_w 4019916914738907195
      // 52: lload 5
      // 54: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: return
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 26): 27 a/Pl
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
      // 00: getstatic a/qW.bb J
      // 03: ldc2_w 119815268039609
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -9070837753017573190
      // 0c: lload 5
      // 0e: invokedynamic H (JJ)[I bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: fload 2
      // 17: aload 7
      // 19: ifnonnull 3f
      // 1c: invokestatic java/lang/Float.isFinite (F)Z
      // 1f: ifeq 42
      // 22: goto 30
      // 25: ldc2_w -9070678312911914917
      // 28: lload 5
      // 2a: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: fload 2
      // 31: goto 3f
      // 34: ldc2_w -9070678312911914917
      // 37: lload 5
      // 39: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: goto 44
      // 42: ldc 195.0
      // 44: fload 1
      // 45: fload 2
      // 46: invokestatic java/lang/Math.clamp (FFF)F
      // 49: ldc 10.0
      // 4b: fload 3
      // 4c: fload 4
      // 4e: invokestatic java/lang/Math.clamp (FFF)F
      // 51: ldc2_w -9071454861765643479
      // 54: lload 5
      // 56: invokedynamic T (Ljava/lang/Object;FFJJ)V bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: aload 0
      // 5c: getfield a/qW.PF La/lF;
      // 5f: aload 0
      // 60: getfield a/qW.Pt La/Mk;
      // 63: ldc2_w -9077636180023328731
      // 66: lload 5
      // 68: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: fconst_0
      // 6e: fconst_1
      // 6f: invokestatic java/lang/Math.clamp (FFF)F
      // 72: aload 0
      // 73: getfield a/qW.PF La/lF;
      // 76: ldc2_w -9070501300084122536
      // 79: lload 5
      // 7b: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: invokestatic java/lang/Float.isNaN (F)Z
      // 83: ldc2_w -9077999224867255529
      // 86: lload 5
      // 88: invokedynamic T (Ljava/lang/Object;FZJJ)V bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: return
      // try (8 -> 14): 15 a/Pl
      // try (12 -> 20): 21 a/Pl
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
      // 000: getstatic a/qW.bb J
      // 003: ldc2_w 59045536639428
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 98301346334280
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w 5791822996870968007
      // 014: lload 2
      // 015: invokedynamic H (JJ)[I bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: astore 6
      // 01c: ldc2_w 5793279080767053445
      // 01f: lload 2
      // 020: invokedynamic Ý (JJ)[I bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: aload 1
      // 026: ldc2_w 5791903571852061141
      // 029: lload 2
      // 02a: invokedynamic T (Ljava/lang/Object;JJ)La/n8; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: invokevirtual a/n8.ordinal ()I
      // 032: iaload
      // 033: aload 6
      // 035: ifnonnull 073
      // 038: tableswitch 401 1 4 42 272 371 371
      // 058: ldc2_w 5792512480434088486
      // 05b: lload 2
      // 05c: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 0
      // 063: getfield a/qW.Pl Z
      // 066: goto 073
      // 069: ldc2_w 5792512480434088486
      // 06c: lload 2
      // 06d: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: ifne 1c9
      // 076: aload 1
      // 077: aload 6
      // 079: ifnonnull 0b9
      // 07c: goto 089
      // 07f: ldc2_w 5792512480434088486
      // 082: lload 2
      // 083: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: ldc2_w 5793701402026762093
      // 08c: lload 2
      // 08d: invokedynamic T (Ljava/lang/Object;JJ)La/tI; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ldc2_w 5792559544230905038
      // 095: lload 2
      // 096: invokedynamic Ý (JJ)La/tI; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: if_acmpeq 1c9
      // 09e: goto 0ab
      // 0a1: ldc2_w 5792512480434088486
      // 0a4: lload 2
      // 0a5: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 1
      // 0ac: goto 0b9
      // 0af: ldc2_w 5792512480434088486
      // 0b2: lload 2
      // 0b3: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 6
      // 0bb: ifnonnull 0f8
      // 0be: ldc2_w 5792905190357739324
      // 0c1: lload 2
      // 0c2: invokedynamic T (Ljava/lang/Object;JJ)La/fS; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: ldc2_w 5793333285705749234
      // 0ca: lload 2
      // 0cb: invokedynamic Ý (JJ)La/fS; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: if_acmpne 1c9
      // 0d3: goto 0e0
      // 0d6: ldc2_w 5792512480434088486
      // 0d9: lload 2
      // 0da: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: aload 1
      // 0e1: ldc2_w 5792973668913978654
      // 0e4: lload 2
      // 0e5: invokedynamic T (Ljava/lang/Object;JJ)V bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: aload 1
      // 0eb: goto 0f8
      // 0ee: ldc2_w 5792512480434088486
      // 0f1: lload 2
      // 0f2: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: ldc2_w 5798792975885644423
      // 0fb: lload 2
      // 0fc: invokedynamic T (Ljava/lang/Object;JJ)V bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: aload 6
      // 103: aload 0
      // 104: sipush 10644
      // 107: ldc2_w 2981012977756143772
      // 10a: lload 2
      // 10b: lxor
      // 10c: invokedynamic v (IJ)I bsm=a/qW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: putfield a/qW.Pl Z
      // 114: aload 0
      // 115: ldc NaN
      // 117: putfield a/qW.PJ F
      // 11a: aload 0
      // 11b: aload 1
      // 11c: ldc2_w 5799248749447640149
      // 11f: lload 2
      // 120: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: lload 4
      // 127: bipush 2
      // 128: anewarray 166
      // 12b: dup_x2
      // 12c: dup_x2
      // 12d: pop
      // 12e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 131: bipush 1
      // 132: swap
      // 133: aastore
      // 134: dup_x1
      // 135: swap
      // 136: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 139: bipush 0
      // 13a: swap
      // 13b: aastore
      // 13c: ldc2_w 5793831310361274492
      // 13f: lload 2
      // 140: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ifnull 1c9
      // 148: aload 0
      // 149: aload 6
      // 14b: ifnonnull 17c
      // 14e: goto 15b
      // 151: ldc2_w 5792512480434088486
      // 154: lload 2
      // 155: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: getfield a/qW.Pl Z
      // 15e: ifeq 1c9
      // 161: goto 16e
      // 164: ldc2_w 5792512480434088486
      // 167: lload 2
      // 168: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: aload 0
      // 16f: goto 17c
      // 172: ldc2_w 5792512480434088486
      // 175: lload 2
      // 176: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: aload 1
      // 17d: ldc2_w 5799248749447640149
      // 180: lload 2
      // 181: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: lload 4
      // 188: bipush 2
      // 189: anewarray 166
      // 18c: dup_x2
      // 18d: dup_x2
      // 18e: pop
      // 18f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 192: bipush 1
      // 193: swap
      // 194: aastore
      // 195: dup_x1
      // 196: swap
      // 197: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 19a: bipush 0
      // 19b: swap
      // 19c: aastore
      // 19d: ldc2_w 5793831310361274492
      // 1a0: lload 2
      // 1a1: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: aload 6
      // 1a8: ifnull 1c9
      // 1ab: aload 0
      // 1ac: sipush 17672
      // 1af: ldc2_w 4176710125545188353
      // 1b2: lload 2
      // 1b3: lxor
      // 1b4: invokedynamic v (IJ)I bsm=a/qW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: putfield a/qW.Pl Z
      // 1bc: goto 1c9
      // 1bf: ldc2_w 5792512480434088486
      // 1c2: lload 2
      // 1c3: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: athrow
      // 1c9: return
      // try (14 -> 26): 26 a/Pl
      // try (25 -> 32): 33 a/Pl
      // try (37 -> 41): 42 a/Pl
      // try (38 -> 53): 54 a/Pl
      // try (46 -> 59): 60 a/Pl
      // try (64 -> 73): 74 a/Pl
      // try (66 -> 83): 84 a/Pl
      // try (88 -> 130): 131 a/Pl
      // try (127 -> 137): 138 a/Pl
      // try (135 -> 143): 144 a/Pl
      // try (148 -> 181): 181 a/Pl
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public void i(cJ var1) {
      long var2 = bb ^ 135675926367684L;
      e<"T">(this.PF, var1, -5448668399274298179L, var2);
   }

   private void m(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 4
      // 016: pop
      // 017: getstatic a/qW.bb J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: ldc2_w -1187310429640979166
      // 020: lload 2
      // 021: invokedynamic H (JJ)[I bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 0
      // 027: ldc2_w -1188648400231356861
      // 02a: lload 2
      // 02b: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: aload 0
      // 031: ldc2_w -1180462558707972018
      // 034: lload 2
      // 035: invokedynamic T (Ljava/lang/Object;JJ)La/CJE; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: ldc2_w -1188865837531782579
      // 03d: lload 2
      // 03e: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: fsub
      // 044: aload 0
      // 045: ldc2_w -1180462558707972018
      // 048: lload 2
      // 049: invokedynamic T (Ljava/lang/Object;JJ)La/CJE; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ldc2_w -1180888729697055678
      // 051: lload 2
      // 052: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: fsub
      // 058: ldc 14.0
      // 05a: fsub
      // 05b: fstore 6
      // 05d: astore 5
      // 05f: fload 6
      // 061: aload 5
      // 063: ifnonnull 0a8
      // 066: fconst_0
      // 067: lload 2
      // 068: lconst_1
      // 069: lcmp
      // 06a: iflt 0a7
      // 06d: fcmpg
      // 06e: ifgt 08c
      // 071: goto 07e
      // 074: ldc2_w -1187190769354091069
      // 077: lload 2
      // 078: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: fconst_0
      // 07f: goto 0ad
      // 082: ldc2_w -1187190769354091069
      // 085: lload 2
      // 086: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: fload 4
      // 08e: aload 0
      // 08f: ldc2_w -1180462558707972018
      // 092: lload 2
      // 093: invokedynamic T (Ljava/lang/Object;JJ)La/CJE; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: ldc2_w -1188865837531782579
      // 09b: lload 2
      // 09c: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: fsub
      // 0a2: ldc 7.0
      // 0a4: fsub
      // 0a5: fload 6
      // 0a7: fdiv
      // 0a8: fconst_0
      // 0a9: fconst_1
      // 0aa: invokestatic java/lang/Math.clamp (FFF)F
      // 0ad: fstore 7
      // 0af: fload 7
      // 0b1: aload 0
      // 0b2: aload 5
      // 0b4: ifnonnull 0e8
      // 0b7: getfield a/qW.PJ F
      // 0ba: invokestatic java/lang/Float.isNaN (F)Z
      // 0bd: ifeq 0e7
      // 0c0: goto 0cd
      // 0c3: ldc2_w -1187190769354091069
      // 0c6: lload 2
      // 0c7: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: aload 0
      // 0ce: getfield a/qW.Pt La/Mk;
      // 0d1: ldc2_w -1180510904187048515
      // 0d4: lload 2
      // 0d5: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: goto 0eb
      // 0dd: ldc2_w -1187190769354091069
      // 0e0: lload 2
      // 0e1: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: aload 0
      // 0e8: getfield a/qW.PJ F
      // 0eb: fcmpl
      // 0ec: ifeq 111
      // 0ef: aload 0
      // 0f0: fload 7
      // 0f2: putfield a/qW.PJ F
      // 0f5: aload 0
      // 0f6: getfield a/qW.PY La/fz;
      // 0f9: fload 7
      // 0fb: ldc2_w -1187890390665735218
      // 0fe: lload 2
      // 0ff: invokedynamic T (Ljava/lang/Object;FJJ)V bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: goto 111
      // 107: ldc2_w -1187190769354091069
      // 10a: lload 2
      // 10b: invokedynamic H (Ljava/lang/Object;JJ)La/Pl; bsm=a/qW.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: return
      // try (45 -> 55): 56 a/Pl
      // try (48 -> 62): 62 a/Pl
      // try (83 -> 90): 91 a/Pl
      // try (87 -> 101): 101 a/Pl
      // try (107 -> 118): 119 a/Pl
   }

   static {
      c();
      long var5 = bb ^ 122523105529515L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[2];
      int var10 = 0;
      String var11 = "\u0013/\t×ÀBÚC.3O6\u0087Â¡â";
      int var12 = "\u0013/\t×ÀBÚC.3O6\u0087Â¡â".length();
      byte var9 = 0;

      do {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         var10001 = var10++;
         long var15 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte[] var17 = var7.doFinal(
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
         long var10004 = (var17[0] & 255L) << 56
            | (var17[1] & 255L) << 48
            | (var17[2] & 255L) << 40
            | (var17[3] & 255L) << 32
            | (var17[4] & 255L) << 24
            | (var17[5] & 255L) << 16
            | (var17[6] & 255L) << 8
            | var17[7] & 255L;
         byte var23 = -1;
         var13[var10001] = var10004;
      } while (var9 < var12);

      db = var13;
      eb = new ConcurrentHashMap();
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 2242258993289286790L;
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
      long var22 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var20 = -1;
      lb = var22;
   }

   private static Pl b(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31072;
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
         throw new RuntimeException("a/qW", var15);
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
         throw new RuntimeException("a/qW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (pb[var4] != null) {
         return var4;
      }

      Object var5 = mb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 63;
         case 1 -> 9;
         case 2 -> 22;
         case 3 -> 48;
         case 4 -> 43;
         case 5 -> 58;
         case 6 -> 47;
         case 7 -> 18;
         case 8 -> 2;
         case 9 -> 23;
         case 10 -> 27;
         case 11 -> 24;
         case 12 -> 40;
         case 13 -> 25;
         case 14 -> 45;
         case 15 -> 29;
         case 16 -> 0;
         case 17 -> 57;
         case 18 -> 53;
         case 19 -> 20;
         case 20 -> 26;
         case 21 -> 8;
         case 22 -> 52;
         case 23 -> 38;
         case 24 -> 36;
         case 25 -> 49;
         case 26 -> 19;
         case 27 -> 42;
         case 28 -> 35;
         case 29 -> 5;
         case 30 -> 50;
         case 31 -> 30;
         case 32 -> 13;
         case 33 -> 1;
         case 34 -> 21;
         case 35 -> 17;
         case 36 -> 4;
         case 37 -> 12;
         case 38 -> 39;
         case 39 -> 15;
         case 40 -> 51;
         case 41 -> 31;
         case 42 -> 44;
         case 43 -> 16;
         case 44 -> 46;
         case 45 -> 62;
         case 46 -> 11;
         case 47 -> 54;
         case 48 -> 6;
         case 49 -> 41;
         case 50 -> 61;
         case 51 -> 3;
         case 52 -> 14;
         case 53 -> 60;
         case 54 -> 55;
         case 55 -> 33;
         case 56 -> 37;
         case 57 -> 7;
         case 58 -> 28;
         case 59 -> 56;
         case 60 -> 59;
         case 61 -> 32;
         case 62 -> 34;
         default -> 10;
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

      pb[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      mb[0] = "M|\bX";
      mb[1] = "\u0012a";
      mb[2] = "!t{P";
      mb[3] = "IE";
      mb[4] = "*o8<6";
      mb[5] = "=Q\n\u001c";
      mb[6] = "?Si\u0007";
      mb[7] = ";0`X";
      mb[8] = "\u00051qw";
      mb[9] = void.class;
      pb[9] = "java/lang/Void";
      mb[10] = "Z Y0";
      mb[11] = "l\u001f\u001fD\u0002h\u0019?\u0014K\u0013'x1\u001f@\u0017}\f";
      mb[12] = float.class;
      pb[12] = "java/lang/Float";
      mb[13] = "o\u0006Fp";
      mb[14] = "/WS:";
      mb[15] = "8WNN";
      mb[16] = long.class;
      pb[16] = "java/lang/Long";
      mb[17] = "SI0F";
      mb[18] = "v\u0019 #";
      mb[19] = "/(=_\u001e";
      mb[20] = "!W`O";
      mb[21] = "u\u000f\f\u007f\u0017\\\u0000/\u0007p\u0006\u0013a!\f{\u0002I\u0015";
      mb[22] = " \b\u0018b";
      mb[23] = "2gH,";
      mb[24] = "\u0006ZJo";
      mb[25] = "RZP+!+'z[$0dFtP/4>2";
      mb[26] = "\"\u007f|u";
      mb[27] = "1C3l";
      mb[28] = "kOb\u0013";
      mb[29] = "xD9E";
      mb[30] = "jK\u0017s";
      mb[31] = "z?S5";
      mb[32] = "RO~K";
      mb[33] = double.class;
      pb[33] = "java/lang/Double";
      mb[34] = "K\u0011!w";
      mb[35] = boolean.class;
      pb[35] = "java/lang/Boolean";
      mb[36] = "T\\\u0018yb]_S\t6\u0003STX\rl";
      mb[37] = "\b$P\u0012,\\Uu\u001f\u001e]k9\"P\u0016;[D*^Mm";
      mb[38] = "\fa%\u0002l\u001b\u000b'$D\u000716c9\u001e;LT49\u00056p";
      mb[39] = "\u001eRL?8y\u001c]Ve[I%YP3 $W_Jn:\u0014";
      mb[40] = "N\n;\u00114TJ\u000eb\u0010TUs\u000e:C8U\u0002\u000e|E.?M\rlD>NMKjRT";
      mb[41] = "\u000f\u0006z]SM^KoI!b0\u0005(M_]RTeXK";
      mb[42] = "\u0007%\u001d`E\u0006\u0001y\u0005n*(d.\u0006e\u0010Y\u001a'\nkVg";
      mb[43] = "k\u0012Js\u0001Do\u0016\u0013raTV\u0018\n/[\u0011(\u0011\u0006!\u001d/";
      mb[44] = "ya2\u0019>E\u007f=*\u0017Q|\u001a=e\u001f:Yc9,\u0018l$$#%@nC!#2AQ";
      mb[45] = "toR\u001bOQr3J\u0015 M\u0017dI\u001e\u001a\u000eimE\u0010\\0";
      mb[46] = "\u0011KES\u001a\u000f\u0015O\u001cRz4,\u0011\u0000\u0001@YB\t\u0010\u000b\u0018d\u0012\b\tSE\u0003\u0017\b\u001eRz";
      mb[47] = "\u001fdP\r{u\u0011lX\u000f\u0007d\u0014\u001e\u0002\u001cb M`\u000b\u0010lfs";
      mb[48] = "\u001a))\fmX\u0014!!\u000e\u0011I\u001dS{\u001dt\rH-r\u0011zKv";
      mb[49] = "\u001c\u0005a\u0014JpC\u0007sB*\b}EsA\u0010r\u0003L\u007fOVLM\tj\u001e\u00142D\u0005dX*|\u0001\u00105\u001aTu\r\u001es$\u001a0\u0018O1Z\u0013<\u0016\t\u000f\u0014V)GKq\u001dZ'\u0001u?XOvC\u000b6TA0}\u0014iNJ-\u0005\u001fj\u0015\u0011LC\f\u007f\u001d\u0015+F\fh\u001c*";
      mb[50] = "\u0018x\u0002[zu\r`\u0017\u001f\u0002Lvm\u0005\\yh\u0013x\u001dI=";
      mb[51] = "k \u0007,85l7TBIVn3^~;493Es";
      mb[52] = "EI=<n@O\tc&\fI*\u001az&wJO\u000fb332JIc5b\u000f\u0016\u0019>>\f";
      mb[53] = "\u001fR\u001b\u000e\u001dR\u001bVB\u000f}a\"X[RG\u0007\\QW\\\u00019";
      mb[54] = "X9\u0007\r\u00061Z6\u001dWe\u0007c5R]\\m\th\u000b\\[\\";
      mb[55] = "[~\u0003E6_Yq\u0019\u001fUN`p\u001f\bl\r\u0007u\u001f\u001fm2";
      mb[56] = "GnKc\u007f6Cj\u0012b\u001f\u0018z4\u000e1%`\u0014,\u001e;}]\u001b2\u001d:~%\u00101Fa\u001f";
      mb[57] = "|hI}o\u000f~gS'\f$Gg\u0010.r\u0010%6];fb";
      mb[58] = "@gx\u001e\u0013-\u001fejHsK!'jKI/_.fE\u000f\u0011\u0011ks\u0014Mo\u0018g}Rs!]r,\u0010\r(Q|j.CmD-(PJaJk\u0016L\u0003hD{&\u0014\u001da^\u0017wH\u0019q@o|KB*!)o^J.F,oIK\u0011";
      mb[59] = "4\u001dL{'\u00170\u0019\u0015zG\u0019\tG\t)}Ag_\u0019#%|7^\u0000{x\u001b2^\u0017zG";
      mb[60] = "0Xv#\u007f>m\u0001w$N\u0011K5@W\u0019\u0010A&G\u001ardaQ*p/=`V";
      mb[61] = "&\u001d\r5%~)\u0002\r/\u001b7E\tIm*/;\u0011Dl{N$\n\u001e6z6/\tEm\u001b";
      mb[62] = "1_mC^\u0003g\u0005\"V`P]T!MZ\u0004#]-C\u001c:c\u001d-\u0011_]f\u001d:\u0010`";
      mb[63] = "27\u0003\u0015U{63Z\u00145Q\u000f=CI\u000f.q4OGI\u0010?qZ\u0016\u000bn6}TP5.v}\u0006\u0013R+vj\u0007,";
      mb[64] = "G\u0017flwhAK~b\u0018E$\u001c}i\"7Z\u0015qgd\tCNfivn\u0018Wan\u00187]\\83\u007f2]K9\f";
      mb[65] = "@VO\fL5BYUV/3{XSA\u0016g\u001c]SV\u0017X";
      mb[66] = "D\u000e\u000f\u001eYyK\u0005\n\u000fcR-\u0016ON^n\u0012A\n\u0018\u0013\u000bDM\u0015\u0012\nvLCNDcb_\u0003\u001aN\u0011mT\u0006\u000bt";
      mb[67] = "\u0005~QQ0,\u000bvYSL=Y\u0004\u0003@)yWz\nL'?i";
      mb[68] = "\"(iD\u001f\u001b7(dU IG~9AXE'yn_\u001e%%hp_L\u0015}vyE ";
      mb[69] = "i ` \u0016nxj`<ll\u0002{0-\u0001fpjz-\u001d";
      mb[70] = "8a*\u000eKR%-}\u0011psT!<\bJ\u0013*(0\u0006\f-";
      mb[71] = ";\\\\\"mp5TT \u0011a\u0013&\u000e3t%iX\u0007?zcW";
      mb[72] = "\u001fY\u0005\u001b]O\u001dV\u001fA>H$Y\u001cC\u0004\u001cZP\u0010MB\"";
      mb[73] = "\u0003G\"\u001frn\u0007C{\u001e\u0012y>\u0011dD\u007fyQ\u001flL}\u0005";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = mb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(pb[var4], false, qW.class.getClassLoader());
            mb[var4] = var5;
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
      Object var5 = mb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = pb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            mb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  mb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(2575800346603976L, 0L);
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
      Object var5 = mb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = pb[var4];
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
            mb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(2575800346603976L, 0L);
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
                  mb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(2575800346603976L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 193 && var8 != 212 && var8 != 221 && var8 != 214) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)mb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'T') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)mb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 212) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
