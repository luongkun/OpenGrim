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

public class IN extends OB {
   private static final vQ pE;
   public final Mo p6;
   public final M8 pz;
   public final fL pC;
   private final lH pJ;
   private @Nullable Le pt;
   private @Nullable f ph;
   private int pO;
   private int pT;
   private float pK;
   private static final long ab = odd.XW(MethodHandles.lookup().lookupClass());
   private static final long bb;
   private static final Object[] db = new Object[70];
   private static final String[] eb = new String[70];

   public IN() {
      long var1 = ab ^ 125394967221231L;
      super();
      this.p6 = new Mo(this, 0, b<"x">(-4168142305985943251L, var1));
      this.pz = new M8(this, false, b<"x">(-4161945813234299349L, var1));
      this.pC = new fL();
      this.pJ = new lH(this);
      this.pO = (int)bb;
      this.pT = (int)bb;
      this.pK = 1.0F;
      b<"T">(b<"T">(this, -4170275870619783648L, var1), b<"x">(-4168903517243845055L, var1), -4167375554342993174L, var1);
   }

   @Override
   public boolean T() {
      return true;
   }

   @Override
   public boolean M(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/IN.ab J
      // 03: ldc2_w 68184325606246
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 119686080842539
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 6822897627715039717
      // 14: lload 2
      // 15: invokedynamic ú (JJ)[Ljava/lang/String; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: iload 1
      // 1d: aload 6
      // 1f: ifnull 99
      // 22: aload 0
      // 23: getfield a/IN.pO I
      // 26: if_icmpeq 8b
      // 29: goto 36
      // 2c: ldc2_w 6820963449326955254
      // 2f: lload 2
      // 30: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: lload 4
      // 39: bipush 1
      // 3a: anewarray 124
      // 3d: dup_x2
      // 3e: dup_x2
      // 3f: pop
      // 40: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 43: bipush 0
      // 44: swap
      // 45: aastore
      // 46: ldc2_w 6821611423866225608
      // 49: lload 2
      // 4a: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: aload 6
      // 51: ifnull 72
      // 54: goto 61
      // 57: ldc2_w 6820963449326955254
      // 5a: lload 2
      // 5b: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: ifeq 9c
      // 64: goto 71
      // 67: ldc2_w 6820963449326955254
      // 6a: lload 2
      // 6b: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: iload 1
      // 72: aload 6
      // 74: ifnull 99
      // 77: aload 0
      // 78: getfield a/IN.pT I
      // 7b: if_icmpne 9c
      // 7e: goto 8b
      // 81: ldc2_w 6820963449326955254
      // 84: lload 2
      // 85: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: bipush 1
      // 8c: goto 99
      // 8f: ldc2_w 6820963449326955254
      // 92: lload 2
      // 93: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: goto 9d
      // 9c: bipush 0
      // 9d: ireturn
      // try (14 -> 20): 21 a/Pl
      // try (17 -> 41): 42 a/Pl
      // try (25 -> 47): 48 a/Pl
      // try (53 -> 58): 59 a/Pl
      // try (55 -> 64): 65 a/Pl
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
      // 000: getstatic a/IN.ab J
      // 003: ldc2_w 134910167816150
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 120142722045190
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 44439094794139
      // 016: lxor
      // 017: lstore 9
      // 019: pop2
      // 01a: ldc2_w -9070379879896208043
      // 01d: lload 5
      // 01f: invokedynamic ú (JJ)[Ljava/lang/String; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: fconst_0
      // 025: fstore 12
      // 027: fconst_0
      // 028: fstore 13
      // 02a: astore 11
      // 02c: bipush 0
      // 02d: istore 14
      // 02f: iload 14
      // 031: aload 0
      // 032: ldc2_w -9077925758803843910
      // 035: lload 5
      // 037: invokedynamic T (Ljava/lang/Object;JJ)I bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: if_icmpge 092
      // 03f: aload 0
      // 040: iload 14
      // 042: ldc2_w -9070925820457020449
      // 045: lload 5
      // 047: invokedynamic T (Ljava/lang/Object;IJJ)La/OB; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: astore 15
      // 04e: aload 15
      // 050: fload 1
      // 051: fload 2
      // 052: fload 3
      // 053: fload 4
      // 055: ldc2_w -9070306574235419707
      // 058: lload 5
      // 05a: invokedynamic T (Ljava/lang/Object;FFFFJJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: fload 12
      // 061: aload 15
      // 063: ldc2_w -9071036720118503500
      // 066: lload 5
      // 068: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: invokestatic java/lang/Math.max (FF)F
      // 070: fstore 12
      // 072: fload 13
      // 074: aload 15
      // 076: ldc2_w -9071680581733915781
      // 079: lload 5
      // 07b: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: aload 11
      // 082: ifnull 095
      // 085: invokestatic java/lang/Math.max (FF)F
      // 088: fstore 13
      // 08a: aload 11
      // 08c: iinc 14 1
      // 08f: ifnonnull 02f
      // 092: fload 12
      // 094: fload 1
      // 095: fload 2
      // 096: invokestatic java/lang/Math.clamp (FFF)F
      // 099: fstore 14
      // 09b: aload 0
      // 09c: fload 14
      // 09e: fload 13
      // 0a0: fload 3
      // 0a1: fload 4
      // 0a3: invokestatic java/lang/Math.clamp (FFF)F
      // 0a6: ldc2_w -9077818184924100043
      // 0a9: lload 5
      // 0ab: invokedynamic T (Ljava/lang/Object;FFJJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: aload 0
      // 0b1: lload 7
      // 0b3: bipush 1
      // 0b4: anewarray 124
      // 0b7: dup_x2
      // 0b8: dup_x2
      // 0b9: pop
      // 0ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bd: bipush 0
      // 0be: swap
      // 0bf: aastore
      // 0c0: ldc2_w -9072257687406937303
      // 0c3: lload 5
      // 0c5: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: aload 0
      // 0cb: getfield a/IN.pT I
      // 0ce: aload 0
      // 0cf: getfield a/IN.pO I
      // 0d2: isub
      // 0d3: invokestatic java/lang/Integer.signum (I)I
      // 0d6: i2f
      // 0d7: fload 14
      // 0d9: fmul
      // 0da: fstore 15
      // 0dc: bipush 0
      // 0dd: istore 16
      // 0df: iload 16
      // 0e1: aload 0
      // 0e2: ldc2_w -9077925758803843910
      // 0e5: lload 5
      // 0e7: invokedynamic T (Ljava/lang/Object;JJ)I bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: if_icmpge 1aa
      // 0ef: aload 0
      // 0f0: iload 16
      // 0f2: ldc2_w -9070925820457020449
      // 0f5: lload 5
      // 0f7: invokedynamic T (Ljava/lang/Object;IJJ)La/OB; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: astore 17
      // 0fe: aload 0
      // 0ff: lload 9
      // 101: bipush 1
      // 102: anewarray 124
      // 105: dup_x2
      // 106: dup_x2
      // 107: pop
      // 108: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10b: bipush 0
      // 10c: swap
      // 10d: aastore
      // 10e: ldc2_w -9071516549760950408
      // 111: lload 5
      // 113: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: aload 11
      // 11a: ifnull 13f
      // 11d: ifne 13d
      // 120: goto 12e
      // 123: ldc2_w -9072313783406381498
      // 126: lload 5
      // 128: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: fconst_0
      // 12f: goto 190
      // 132: ldc2_w -9072313783406381498
      // 135: lload 5
      // 137: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: iload 16
      // 13f: aload 0
      // 140: aload 11
      // 142: ifnull 172
      // 145: getfield a/IN.pO I
      // 148: if_icmpne 16f
      // 14b: goto 159
      // 14e: ldc2_w -9072313783406381498
      // 151: lload 5
      // 153: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: aload 0
      // 15a: getfield a/IN.pK F
      // 15d: fneg
      // 15e: fload 15
      // 160: fmul
      // 161: goto 190
      // 164: ldc2_w -9072313783406381498
      // 167: lload 5
      // 169: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: iload 16
      // 171: aload 0
      // 172: getfield a/IN.pT I
      // 175: if_icmpne 18f
      // 178: fconst_1
      // 179: aload 0
      // 17a: getfield a/IN.pK F
      // 17d: fsub
      // 17e: fload 15
      // 180: fmul
      // 181: goto 190
      // 184: ldc2_w -9072313783406381498
      // 187: lload 5
      // 189: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: athrow
      // 18f: fconst_0
      // 190: fstore 18
      // 192: aload 11
      // 194: aload 0
      // 195: aload 17
      // 197: fload 18
      // 199: fconst_0
      // 19a: ldc2_w -9071229237616530626
      // 19d: lload 5
      // 19f: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: iinc 16 1
      // 1a7: ifnonnull 0df
      // 1aa: return
      // try (115 -> 132): 133 a/Pl
      // try (131 -> 139): 139 a/Pl
      // try (144 -> 149): 150 a/Pl
      // try (147 -> 160): 160 a/Pl
      // try (166 -> 175): 175 a/Pl
   }

   @Override
   public void i(cJ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/IN.ab J
      // 03: ldc2_w 120044633268651
      // 06: lxor
      // 07: lstore 2
      // 08: aload 1
      // 09: ldc2_w -5447325545430920870
      // 0c: lload 2
      // 0d: invokedynamic T (Ljava/lang/Object;JJ)La/f; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12: astore 4
      // 14: aload 4
      // 16: ifnull 49
      // 19: aload 0
      // 1a: getfield a/IN.pt La/Le;
      // 1d: ifnull 49
      // 20: goto 2d
      // 23: ldc2_w -5447740146282233797
      // 26: lload 2
      // 27: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 4
      // 2f: aload 0
      // 30: getfield a/IN.pJ La/lH;
      // 33: ldc2_w -5442192899501783369
      // 36: lload 2
      // 37: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: goto 49
      // 3f: ldc2_w -5447740146282233797
      // 42: lload 2
      // 43: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: return
      // try (9 -> 14): 15 a/Pl
      // try (11 -> 25): 26 a/Pl
   }

   private boolean L(Object[] param1) {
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
      // 0c: getstatic a/IN.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -9203512758432256244
      // 15: lload 2
      // 16: invokedynamic ú (JJ)[Ljava/lang/String; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: getfield a/IN.pO I
      // 21: aload 4
      // 23: ifnull 48
      // 26: aload 0
      // 27: getfield a/IN.pT I
      // 2a: if_icmpeq 4b
      // 2d: goto 3a
      // 30: ldc2_w -9204883986900339681
      // 33: lload 2
      // 34: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: bipush 1
      // 3b: goto 48
      // 3e: ldc2_w -9204883986900339681
      // 41: lload 2
      // 42: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: goto 4c
      // 4b: bipush 0
      // 4c: ireturn
      // try (16 -> 23): 24 a/Pl
      // try (20 -> 29): 30 a/Pl
   }

   private void S(Object[] param1) {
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
      // 00c: getstatic a/IN.ab J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 30718131381596
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 12885021251262
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 115595210397535
      // 025: lxor
      // 026: lstore 8
      // 028: pop2
      // 029: ldc2_w 205978963723300241
      // 02c: lload 2
      // 02d: invokedynamic ú (JJ)[Ljava/lang/String; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 10
      // 034: aload 0
      // 035: aload 10
      // 037: ifnull 062
      // 03a: ldc2_w 198435281658012798
      // 03d: lload 2
      // 03e: invokedynamic T (Ljava/lang/Object;JJ)I bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ifne 061
      // 046: goto 053
      // 049: ldc2_w 206299059016644226
      // 04c: lload 2
      // 04d: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: bipush 0
      // 054: goto 07f
      // 057: ldc2_w 206299059016644226
      // 05a: lload 2
      // 05b: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: aload 0
      // 062: getfield a/IN.p6 La/Mo;
      // 065: ldc2_w 205741226487398754
      // 068: lload 2
      // 069: invokedynamic T (Ljava/lang/Object;JJ)I bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: i2l
      // 06f: bipush 0
      // 070: aload 0
      // 071: ldc2_w 198435281658012798
      // 074: lload 2
      // 075: invokedynamic T (Ljava/lang/Object;JJ)I bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: bipush 1
      // 07b: isub
      // 07c: invokestatic java/lang/Math.clamp (JII)I
      // 07f: istore 11
      // 081: iload 11
      // 083: aload 0
      // 084: getfield a/IN.pT I
      // 087: if_icmpne 095
      // 08a: return
      // 08b: ldc2_w 206299059016644226
      // 08e: lload 2
      // 08f: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 0
      // 096: ldc2_w 206852856001886634
      // 099: lload 2
      // 09a: invokedynamic T (Ljava/lang/Object;JJ)La/f; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: astore 12
      // 0a1: lload 2
      // 0a2: lconst_1
      // 0a3: lcmp
      // 0a4: iflt 0ac
      // 0a7: aload 10
      // 0a9: ifnull 15b
      // 0ac: aload 0
      // 0ad: lload 2
      // 0ae: lconst_1
      // 0af: lcmp
      // 0b0: iflt 12c
      // 0b3: getfield a/IN.pO I
      // 0b6: iflt 112
      // 0b9: goto 0c6
      // 0bc: ldc2_w 206299059016644226
      // 0bf: lload 2
      // 0c0: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: aload 12
      // 0c8: lload 2
      // 0c9: ldc2_w -8991843899722939535
      // 0cc: lcmp
      // 0cd: ifle 0f4
      // 0d0: aload 10
      // 0d2: ifnull 0f4
      // 0d5: goto 0e2
      // 0d8: ldc2_w 206299059016644226
      // 0db: lload 2
      // 0dc: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: ifnull 112
      // 0e5: goto 0f2
      // 0e8: ldc2_w 206299059016644226
      // 0eb: lload 2
      // 0ec: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: aload 12
      // 0f4: aload 10
      // 0f6: ifnull 172
      // 0f9: ldc2_w 207120525959687365
      // 0fc: lload 2
      // 0fd: invokedynamic T (Ljava/lang/Object;JJ)Z bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: ifeq 15c
      // 105: goto 112
      // 108: ldc2_w 206299059016644226
      // 10b: lload 2
      // 10c: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: aload 0
      // 113: lload 6
      // 115: bipush 1
      // 116: anewarray 124
      // 119: dup_x2
      // 11a: dup_x2
      // 11b: pop
      // 11c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11f: bipush 0
      // 120: swap
      // 121: aastore
      // 122: ldc2_w 206478123074839559
      // 125: lload 2
      // 126: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: aload 0
      // 12c: lload 4
      // 12e: iload 11
      // 130: bipush 2
      // 131: anewarray 124
      // 134: dup_x1
      // 135: swap
      // 136: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 139: bipush 1
      // 13a: swap
      // 13b: aastore
      // 13c: dup_x2
      // 13d: dup_x2
      // 13e: pop
      // 13f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 142: bipush 0
      // 143: swap
      // 144: aastore
      // 145: ldc2_w 205594270197252054
      // 148: lload 2
      // 149: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: goto 15b
      // 151: ldc2_w 206299059016644226
      // 154: lload 2
      // 155: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: return
      // 15c: aload 0
      // 15d: aload 10
      // 15f: ifnull 1f9
      // 162: getfield a/IN.ph La/f;
      // 165: goto 172
      // 168: ldc2_w 206299059016644226
      // 16b: lload 2
      // 16c: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: aload 12
      // 174: if_acmpne 1a5
      // 177: aload 0
      // 178: lload 2
      // 179: ldc2_w -6268341211379213742
      // 17c: lcmp
      // 17d: iflt 225
      // 180: aload 10
      // 182: ifnull 225
      // 185: goto 192
      // 188: ldc2_w 206299059016644226
      // 18b: lload 2
      // 18c: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: getfield a/IN.pt La/Le;
      // 195: ifnonnull 1fe
      // 198: goto 1a5
      // 19b: ldc2_w 206299059016644226
      // 19e: lload 2
      // 19f: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: athrow
      // 1a5: aload 0
      // 1a6: lload 6
      // 1a8: bipush 1
      // 1a9: anewarray 124
      // 1ac: dup_x2
      // 1ad: dup_x2
      // 1ae: pop
      // 1af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b2: bipush 0
      // 1b3: swap
      // 1b4: aastore
      // 1b5: ldc2_w 206478123074839559
      // 1b8: lload 2
      // 1b9: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: aload 0
      // 1bf: aload 12
      // 1c1: ldc2_w 206575141047481267
      // 1c4: lload 2
      // 1c5: invokedynamic T (Ljava/lang/Object;JJ)La/A1; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: fconst_0
      // 1cb: ldc2_w 205230709303605182
      // 1ce: lload 2
      // 1cf: invokedynamic x (JJ)La/MH; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: aload 12
      // 1d6: ldc2_w 205860388274894908
      // 1d9: lload 2
      // 1da: invokedynamic T (Ljava/lang/Object;JJ)La/vZ; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: ldc2_w 206654393825267686
      // 1e2: lload 2
      // 1e3: invokedynamic ú (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: putfield a/IN.pt La/Le;
      // 1eb: aload 0
      // 1ec: goto 1f9
      // 1ef: ldc2_w 206299059016644226
      // 1f2: lload 2
      // 1f3: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: athrow
      // 1f9: aload 12
      // 1fb: putfield a/IN.ph La/f;
      // 1fe: aload 0
      // 1ff: aload 0
      // 200: getfield a/IN.pT I
      // 203: lload 2
      // 204: lconst_1
      // 205: lcmp
      // 206: iflt 214
      // 209: putfield a/IN.pO I
      // 20c: aload 0
      // 20d: aload 10
      // 20f: ifnull 275
      // 212: iload 11
      // 214: putfield a/IN.pT I
      // 217: aload 0
      // 218: goto 225
      // 21b: ldc2_w 206299059016644226
      // 21e: lload 2
      // 21f: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: athrow
      // 225: lload 8
      // 227: bipush 1
      // 228: anewarray 124
      // 22b: dup_x2
      // 22c: dup_x2
      // 22d: pop
      // 22e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 231: bipush 0
      // 232: swap
      // 233: lconst_0
      // 234: lload 2
      // 235: lcmp
      // 236: ifgt 25f
      // 239: aastore
      // 23a: ldc2_w 206952870819028924
      // 23d: lload 2
      // 23e: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: ifne 274
      // 246: aload 0
      // 247: lload 4
      // 249: iload 11
      // 24b: bipush 2
      // 24c: anewarray 124
      // 24f: dup_x1
      // 250: swap
      // 251: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 254: bipush 1
      // 255: swap
      // 256: aastore
      // 257: dup_x2
      // 258: dup_x2
      // 259: pop
      // 25a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25d: bipush 0
      // 25e: swap
      // 25f: aastore
      // 260: ldc2_w 205594270197252054
      // 263: lload 2
      // 264: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: return
      // 26a: ldc2_w 206299059016644226
      // 26d: lload 2
      // 26e: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: athrow
      // 274: aload 0
      // 275: getfield a/IN.pt La/Le;
      // 278: astore 13
      // 27a: lconst_1
      // 27b: lload 2
      // 27c: lcmp
      // 27d: ifge 291
      // 280: aload 13
      // 282: aload 10
      // 284: ifnull 2e6
      // 287: fconst_0
      // 288: ldc2_w 207046593515407090
      // 28b: lload 2
      // 28c: invokedynamic T (Ljava/lang/Object;FJJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: aload 0
      // 292: getfield a/IN.pz La/M8;
      // 295: ldc2_w 206354470796122053
      // 298: lload 2
      // 299: invokedynamic T (Ljava/lang/Object;JJ)Z bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: ifeq 2d7
      // 2a1: goto 2ae
      // 2a4: ldc2_w 206299059016644226
      // 2a7: lload 2
      // 2a8: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: athrow
      // 2ae: aload 13
      // 2b0: fconst_1
      // 2b1: getstatic a/IN.pE La/vQ;
      // 2b4: ldc2_w 206044827162398641
      // 2b7: lload 2
      // 2b8: invokedynamic T (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: ldc2_w -4647905898777601396
      // 2c0: lload 2
      // 2c1: lcmp
      // 2c2: ifge 343
      // 2c5: aload 10
      // 2c7: ifnonnull 307
      // 2ca: goto 2d7
      // 2cd: ldc2_w 206299059016644226
      // 2d0: lload 2
      // 2d1: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: athrow
      // 2d7: aload 13
      // 2d9: goto 2e6
      // 2dc: ldc2_w 206299059016644226
      // 2df: lload 2
      // 2e0: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e5: athrow
      // 2e6: fconst_1
      // 2e7: getstatic a/IN.pE La/vQ;
      // 2ea: aload 12
      // 2ec: ldc2_w 206575141047481267
      // 2ef: lload 2
      // 2f0: invokedynamic T (Ljava/lang/Object;JJ)La/A1; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: ldc2_w 205818257216169473
      // 2f8: lload 2
      // 2f9: invokedynamic T (Ljava/lang/Object;JJ)J bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: ldc2_w 205544616906995782
      // 301: lload 2
      // 302: invokedynamic T (Ljava/lang/Object;FLjava/lang/Object;JJJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: aload 0
      // 308: aload 13
      // 30a: ldc2_w 198442005108810029
      // 30d: lload 2
      // 30e: invokedynamic T (Ljava/lang/Object;JJ)F bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: putfield a/IN.pK F
      // 316: aload 0
      // 317: ldc2_w 206459425635560157
      // 31a: lload 2
      // 31b: invokedynamic T (Ljava/lang/Object;JJ)La/Pk; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: bipush 0
      // 321: ldc2_w 205377729797575596
      // 324: lload 2
      // 325: invokedynamic T (Ljava/lang/Object;ZJJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: aload 0
      // 32b: ldc2_w 198267823551085358
      // 32e: lload 2
      // 32f: invokedynamic T (Ljava/lang/Object;JJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 334: aload 12
      // 336: aload 0
      // 337: getfield a/IN.pJ La/lH;
      // 33a: ldc2_w 198198729051910158
      // 33d: lload 2
      // 33e: invokedynamic T (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: return
      // try (30 -> 37): 38 a/Pl
      // try (33 -> 44): 44 a/Pl
      // try (63 -> 68): 68 a/Pl
      // try (81 -> 90): 91 a/Pl
      // try (83 -> 102): 103 a/Pl
      // try (95 -> 108): 109 a/Pl
      // try (114 -> 120): 121 a/Pl
      // try (116 -> 160): 161 a/Pl
      // try (166 -> 170): 171 a/Pl
      // try (175 -> 184): 185 a/Pl
      // try (177 -> 191): 192 a/Pl
      // try (189 -> 228): 229 a/Pl
      // try (235 -> 249): 250 a/Pl
      // try (254 -> 294): 294 a/Pl
      // try (305 -> 318): 319 a/Pl
      // try (308 -> 335): 336 a/Pl
      // try (323 -> 341): 342 a/Pl
   }

   private void w(Object[] var1) {
      long var2 = (Long)var1[0];
      int var4 = (Integer)var1[1];
      var2 = ab ^ var2;
      this.pO = var4;
      this.pT = var4;
      this.pK = 1.0F;
      b<"T">(b<"T">(this, -5601551886445290941L, var2), true, -5600347043700153550L, var2);
      b<"T">(this, -5593940826243904592L, var2);
   }

   private void T(Object[] param1) {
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
      // 0c: getstatic a/IN.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -4492358827962274067
      // 15: lload 2
      // 16: invokedynamic ú (JJ)[Ljava/lang/String; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnull 56
      // 23: getfield a/IN.pt La/Le;
      // 26: ifnull 50
      // 29: goto 36
      // 2c: ldc2_w -4494367773166209538
      // 2f: lload 2
      // 30: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/IN.pt La/Le;
      // 3a: ldc2_w -4494507253662677920
      // 3d: lload 2
      // 3e: invokedynamic T (Ljava/lang/Object;JJ)V bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: goto 50
      // 46: ldc2_w -4494367773166209538
      // 49: lload 2
      // 4a: invokedynamic ú (Ljava/lang/Object;JJ)La/Pl; bsm=a/IN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: aconst_null
      // 52: putfield a/IN.pt La/Le;
      // 55: aload 0
      // 56: aconst_null
      // 57: putfield a/IN.ph La/f;
      // 5a: return
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 31): 32 a/Pl
   }

   static {
      long var12 = ab ^ 18678811353748L;
      c();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var12 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var12 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var9 = 8234022250046321856L;
      byte[] var11 = var7.doFinal(
         new byte[]{
            (byte)(var9 >>> 56),
            (byte)(var9 >>> 48),
            (byte)(var9 >>> 40),
            (byte)(var9 >>> 32),
            (byte)(var9 >>> 24),
            (byte)(var9 >>> 16),
            (byte)(var9 >>> 8),
            (byte)var9
         }
      );
      long var16 = (var11[0] & 255L) << 56
         | (var11[1] & 255L) << 48
         | (var11[2] & 255L) << 40
         | (var11[3] & 255L) << 32
         | (var11[4] & 255L) << 24
         | (var11[5] & 255L) << 16
         | (var11[6] & 255L) << 8
         | var11[7] & 255L;
      byte var10001 = -1;
      bb = var16;
      Cipher var2;
      var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var12 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var12 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -7583608843117992784L;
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
      long var18 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      var10001 = -1;
      long var0 = var18;
      pE = b<"ú">(var0, b<"x">(-622050063280686163L, var12), -623327081536735774L, var12);
   }

   private static Pl a(Pl var0) {
      return var0;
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
         case 0 -> 14;
         case 1 -> 49;
         case 2 -> 62;
         case 3 -> 30;
         case 4 -> 44;
         case 5 -> 20;
         case 6 -> 35;
         case 7 -> 29;
         case 8 -> 61;
         case 9 -> 26;
         case 10 -> 45;
         case 11 -> 59;
         case 12 -> 58;
         case 13 -> 38;
         case 14 -> 12;
         case 15 -> 7;
         case 16 -> 33;
         case 17 -> 19;
         case 18 -> 37;
         case 19 -> 28;
         case 20 -> 18;
         case 21 -> 34;
         case 22 -> 6;
         case 23 -> 63;
         case 24 -> 4;
         case 25 -> 54;
         case 26 -> 21;
         case 27 -> 41;
         case 28 -> 2;
         case 29 -> 52;
         case 30 -> 0;
         case 31 -> 50;
         case 32 -> 53;
         case 33 -> 5;
         case 34 -> 55;
         case 35 -> 56;
         case 36 -> 47;
         case 37 -> 24;
         case 38 -> 1;
         case 39 -> 31;
         case 40 -> 11;
         case 41 -> 23;
         case 42 -> 10;
         case 43 -> 60;
         case 44 -> 48;
         case 45 -> 42;
         case 46 -> 9;
         case 47 -> 25;
         case 48 -> 36;
         case 49 -> 16;
         case 50 -> 51;
         case 51 -> 32;
         case 52 -> 3;
         case 53 -> 13;
         case 54 -> 46;
         case 55 -> 17;
         case 56 -> 27;
         case 57 -> 15;
         case 58 -> 39;
         case 59 -> 40;
         case 60 -> 57;
         case 61 -> 43;
         case 62 -> 22;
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

      eb[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      db[0] = "NP.K";
      db[1] = "\f?RA0Fy\u001fYN!\t\u0004\u0007JI(@l";
      db[2] = "m:dK";
      db[3] = void.class;
      eb[3] = "java/lang/Void";
      db[4] = "/I5\u001f";
      db[5] = "\u0003g\u0010%";
      db[6] = "~?E\u000f";
      db[7] = ">}\u00033";
      db[8] = "?$:K";
      db[9] = "\b,0F";
      db[10] = ";bl";
      db[11] = "\"\u0011e\\";
      db[12] = boolean.class;
      eb[12] = "java/lang/Boolean";
      db[13] = "\u000frDT!kzRO[0$\u001b\\DP4~o";
      db[14] = "\u000fY>\u0015K!zy5\u001aZn\u001bw>\u0011^4o";
      db[15] = "\u00135Z\u0017";
      db[16] = "f\u0017Pm";
      db[17] = float.class;
      eb[17] = "java/lang/Float";
      db[18] = ";6\u0007+";
      db[19] = "/\"E";
      db[20] = long.class;
      eb[20] = "java/lang/Long";
      db[21] = "%\u0013\u001d?\bKP3\u00160\u0019\u00041=\u001d;\u001d^E";
      db[22] = "2\u0006\u00184";
      db[23] = int.class;
      eb[23] = "java/lang/Integer";
      db[24] = "EOLx";
      db[25] = "U\u0001)\u0013";
      db[26] = "~8\r0C`\u000b\u0018\u0006?R/j\u0016\r4Vu\u001e";
      db[27] = "K}\u0007o";
      db[28] = "?\u001bA\b";
      db[29] = "&;0V";
      db[30] = "\u000e%\u00033,\u001b\u0005*\u0012|M\u0015\u000e!\u0016&";
      db[31] = "[KiK\u001eF\\@i\u0007pLg\f*\u0007\u0010\u0005\u001bJa\u0015\u0013>]W`J\u001cB\r\r!Kp";
      db[32] = "\n&q|AbTsf0{\u0004h~{x\u0006&\u0007dpd\u001c";
      db[33] = "\u0010V(OH3V\u001d:Ls\u0013-Zk]\u0013tQ\u001c O\u0010";
      db[34] = "l-x=j$/w8>T\u001eW'`zk-+w:;jA";
      db[35] = "AR)MyJ\u0002\biNGnz\u0002,K=\u0017B\u001c9\u001c;/\u0011\u000ef\u000e8QB\b(\u0013GD\u0016S(\u000e9\u0017\u0010\u001d5q}I\u0001];\r-\u0013@\\W";
      db[36] = "1\u001cn}|pc\u001fkfL\f[\u001blr,pkIow7";
      db[37] = "&\u001agWw,8\u000f0QOLF\n1\u001c0k8Y7R-\u0014";
      db[38] = "$\u000f\u0007\u0007\u0014<#\u0004\u0007Kz9\u0018E\u001aP\u00055x\u0015\u0014VED\"\u0013\u000e\u0006\u00168rIO\u0007z";
      db[39] = "dB4t5F'\u0018tw\u000b`_\u001d!+n\u00189\u0000u%o#?\tp23\u001b!\u001c'4\u000b";
      db[40] = "-\u0018\u0016Cx\\~\u0010H\u0001@\u001d\u0014\u001e\u001d\n?\u001ejM\u001bD\"ax\u0019LZ+Zd\u0014KT@\rk\u0011\u000e\n*Y%J\u0003;z\u0007oJ\u001dG*].Kq";
      db[41] = "C_(#~9\u0000\u0005h @#x\u000eoz==\b\r/sz\\B\t- , \u0012Sl!@";
      db[42] = "\b\u0014\u001a\u0018*\u0005\f\u0015\u0011YN\r5R\u0011Su\u0004PV\u0010X4";
      db[43] = "\u0006y\u0005r\u001dV\u0001y\u001e)pdhh\u0016u\u0015\u0010\u000euB{\u0014+";
      db[44] = "\u0011\u0015^Bjq\u0013YG\u001b\u0004vx\bZ\u001a{-\u0012\\\u0014Av\u001c";
      db[45] = "\tG\u0012X:&Y\u0014\u0016SX\u000b6\u0012\u0017\u00002/U\t\r\u00005O";
      db[46] = "'\"ZYB`97\r_z\"G2\f\u0012\u0005'9a\n\\\u0018X,5Q\\\u0005&\u007f3\u001fAz3+h\u001f\\\u0004`-&\u0002#\u00114v&\u001f]B28;`\u0019\u001c#x5\u001cIFbyY";
      db[47] = "$va%%F-t\u000fdEG2lug)T!i\u000f";
      db[48] = "\u000e\u001fJ]^\u0000]\u0017\u0014\u001ffF7\u0019A\u0014\u0019BIJGZ\u0004=[\u001e\u0010D\r\u0006G\u0013\u0017Jf\u0007Q\t\u0012I\u001aW\u000bH\u0013%";
      db[49] = "E~\u0014Ai/\u0016vJ\u0003QH|)\u0015Bn~\u0000yO\u0003o\u0012";
      db[50] = "\u00194XX\rkZn\u0018[3U\"e\u001f\u0001NoRf_\b\t\u000e\u0018b][_rH8\u001cZ3";
      db[51] = "I6x\u0010V'\nl8\u0013h+r=c\\\u0014\"\u00117~H\u0004BIcvP\b!C~b@h";
      db[52] = "\u0011Hu\u001a\u0000o\u001aH8]d\u0002qC*H\u001b.\u0011\u0013$N[_";
      db[53] = "\u0002e`\u0016\r\u0015A? \u00153\u00139idX\r\u001eAnoXAp";
      db[54] = "\u0016`.*z;U:n)D\u0002-1is9?]2)z~^\u00176+)(\"Glj(D";
      db[55] = "_b_\u001bCK\u000f1[\u0010!Z`5K\u0006\u001dL\r7\u0007\u001fD\"";
      db[56] = "!\\]\u001e>\u001frT\u0003\\\u0006~\u0018XK\u001d:LuZ\u0007\u0004c\"s]\u000b\u0019y\\ [E\u0004\u0006Hu^ZV6\u001av[AfmB&[Z\u0005vX&\\:_kE`\t\u0007\fc\u001b\"1";
      db[57] = "\u000eirdsJPg/h\u001e\u00120((`x\u0015Yx{dsw";
      db[58] = "\u0004ZEN\u0019f\u001aO\u0012H!%dJ\u0013\u0005^!\u001a\u0019\u0015KC^";
      db[59] = "R!Pb}\"\u0011{\u0010aC>i.\u0010;%%\u0000~C?.G";
      db[60] = "1\u001718;RrMq;\u0005s\nFvaxVzE6h?7:H&{tWjF ;\u0005";
      db[61] = "8n\u0006\u0012R 0~\u0016\u0016lB[m\u0003J\u0013*19M\u0011\u001e\u001b9p\u0005S\u0017t#{\u0019Ilx4{@\u0010Wp$kD.";
      db[62] = "0g`>3(co>|\u000bT\takwtjw2m9i\u00153l|ygic6=x\u000b";
      db[63] = "M2:1R\u0010\u001da>:04r<0>O\b\u0012l>8\u000fy";
      db[64] = "\u0019\u001b`NAEIHdE#b&\u001a|Y\u0019\u0010\u0016JuLG,\u001cC~\u0017OPL\u0019?\u0016#";
      db[65] = "h\u0006lc\t'+\\,`7%S\ft$\b./\\.e\tB";
      db[66] = ".\n\u001db\r:*\u000b\u0016#i\u001f\u0013L\u0016)R;vH\u0017\"\u0013";
      db[67] = "oHXY\u0013k,\u0012\u0018Z-~T\u0017M\u0006H52\n\u0019\bI\u000e";
      db[68] = "\u001dHD\u0007\u0003\\N@\u001aE;-$NOND\u001eZ\u001dI\u0000Ya";
      db[69] = "\u0007CLk]\u0011D\u0019\fhc5<\u0018^f\u001c\u000bBKX(\u0001tW\u001f\u0003(\u001c\n\u0004\u0019M5cNZ\b\r;\u001f\u001e\u0000I\fW";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = db[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(eb[var4], false, IN.class.getClassLoader());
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
            var12 = f(2168747561260577L, 0L);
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
            var23 = f(2168747561260577L, 0L);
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
            var23 = f(2168747561260577L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 206 && var8 != 'L' && var8 != 'x' && var8 != 'H') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)db[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'T') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 250) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)db[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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
         throw new RuntimeException("a/IN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
