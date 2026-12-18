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

public class qC extends OB {
   private static final float sK = 4.0F;
   private static final vQ sP;
   public final Mo sW;
   public final fh s5;
   private final lX st;
   private float[] sI;
   private float[] sL;
   private final float[] sm;
   private int sN;
   private float sp;
   private float so;
   private float sZ;
   private float su;
   private @Nullable Le s7;
   private @Nullable Le sV;
   private @Nullable f si;
   private static final long ab = odd.GV(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final Object[] gb = new Object[81];
   private static final String[] ib = new String[81];

   public qC() {
      long var1 = ab ^ 48556857491855L;
      super();
      this.sW = new Mo(this, 0, d<"S">(-883609626944365775L, var1));
      this.s5 = new fh();
      this.st = new lX(this);
      this.sI = new float[4];
      this.sL = new float[4];
      this.sm = new float[]{Float.NaN, Float.NaN, Float.NaN, Float.NaN};
      this.sN = b<"i">(18051, 7062617377837423824L ^ var1);
      this.sZ = Float.NaN;
      this.su = Float.NaN;
      d<"C">(d<"C">(this, -890562491135712551L, var1), d<"S">(-883374173148402591L, var1), -891505129515005197L, var1);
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
      // 000: getstatic a/qC.ab J
      // 003: ldc2_w 71951974953013
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 91009533515980
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 140414264771160
      // 016: lxor
      // 017: lstore 9
      // 019: dup2
      // 01a: ldc2_w 52270380763639
      // 01d: lxor
      // 01e: lstore 11
      // 020: pop2
      // 021: ldc2_w -9071873840219515249
      // 024: lload 5
      // 026: invokedynamic Í (JJ)I bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: bipush 0
      // 02c: aload 0
      // 02d: ldc2_w -9072158397877403662
      // 030: lload 5
      // 032: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: bipush 1
      // 038: isub
      // 039: invokestatic java/lang/Math.max (II)I
      // 03c: istore 14
      // 03e: istore 13
      // 040: aload 0
      // 041: iload 14
      // 043: fload 1
      // 044: lload 9
      // 046: fload 2
      // 047: fload 3
      // 048: fload 4
      // 04a: bipush 6
      // 04c: anewarray 150
      // 04f: dup_x1
      // 050: swap
      // 051: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 054: bipush 5
      // 055: swap
      // 056: aastore
      // 057: dup_x1
      // 058: swap
      // 059: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 05c: bipush 4
      // 05d: swap
      // 05e: aastore
      // 05f: dup_x1
      // 060: swap
      // 061: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 064: bipush 3
      // 065: swap
      // 066: aastore
      // 067: dup_x2
      // 068: dup_x2
      // 069: pop
      // 06a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06d: bipush 2
      // 06e: swap
      // 06f: aastore
      // 070: dup_x1
      // 071: swap
      // 072: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 075: bipush 1
      // 076: swap
      // 077: aastore
      // 078: dup_x1
      // 079: swap
      // 07a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07d: bipush 0
      // 07e: swap
      // 07f: aastore
      // 080: ldc2_w -9070644292368533655
      // 083: lload 5
      // 085: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: dup
      // 08b: istore 18
      // 08d: iload 13
      // 08f: ifne 0da
      // 092: ifeq 0bb
      // 095: goto 0a3
      // 098: ldc2_w -9071440332075569848
      // 09b: lload 5
      // 09d: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: iload 18
      // 0a5: sipush 10372
      // 0a8: ldc2_w 3350826795484644192
      // 0ab: lload 5
      // 0ad: lxor
      // 0ae: invokedynamic i (IJ)I bsm=a/qC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ixor
      // 0b4: istore 19
      // 0b6: iload 13
      // 0b8: ifeq 2e7
      // 0bb: iload 18
      // 0bd: sipush 27203
      // 0c0: ldc2_w 6737604195745776040
      // 0c3: lload 5
      // 0c5: lxor
      // 0c6: invokedynamic i (IJ)I bsm=a/qC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ixor
      // 0cc: goto 0da
      // 0cf: ldc2_w -9071440332075569848
      // 0d2: lload 5
      // 0d4: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: istore 19
      // 0dc: iload 13
      // 0de: ifeq 2e7
      // 0e1: bipush 0
      // 0e2: istore 15
      // 0e4: iload 15
      // 0e6: iload 14
      // 0e8: if_icmpge 128
      // 0eb: aload 0
      // 0ec: aload 0
      // 0ed: iload 15
      // 0ef: bipush 1
      // 0f0: iadd
      // 0f1: ldc2_w -9077811914428222609
      // 0f4: lload 5
      // 0f6: invokedynamic C (Ljava/lang/Object;IJJ)La/OB; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: aload 0
      // 0fc: getfield a/qC.sI [F
      // 0ff: iload 15
      // 101: faload
      // 102: fconst_0
      // 103: ldc2_w -9071608429736419674
      // 106: lload 5
      // 108: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: iload 13
      // 10f: ifne 198
      // 112: iinc 15 1
      // 115: iload 13
      // 117: ifeq 0e4
      // 11a: goto 128
      // 11d: ldc2_w -9071440332075569848
      // 120: lload 5
      // 122: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: iload 13
      // 12a: ifeq 185
      // 12d: aload 0
      // 12e: iload 14
      // 130: fload 1
      // 131: fload 2
      // 132: fload 3
      // 133: lload 7
      // 135: fload 4
      // 137: bipush 6
      // 139: anewarray 150
      // 13c: dup_x1
      // 13d: swap
      // 13e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 141: bipush 5
      // 142: swap
      // 143: aastore
      // 144: dup_x2
      // 145: dup_x2
      // 146: pop
      // 147: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14a: bipush 4
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x1
      // 14e: swap
      // 14f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 152: bipush 3
      // 153: swap
      // 154: aastore
      // 155: dup_x1
      // 156: swap
      // 157: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 15a: bipush 2
      // 15b: swap
      // 15c: aastore
      // 15d: dup_x1
      // 15e: swap
      // 15f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 162: bipush 1
      // 163: swap
      // 164: aastore
      // 165: dup_x1
      // 166: swap
      // 167: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16a: bipush 0
      // 16b: swap
      // 16c: aastore
      // 16d: ldc2_w -9077343894009565864
      // 170: lload 5
      // 172: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: goto 185
      // 17a: ldc2_w -9071440332075569848
      // 17d: lload 5
      // 17f: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: aload 0
      // 186: aload 0
      // 187: getfield a/qC.sp F
      // 18a: aload 0
      // 18b: getfield a/qC.so F
      // 18e: ldc2_w -9072129865905353531
      // 191: lload 5
      // 193: invokedynamic C (Ljava/lang/Object;FFJJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: iload 14
      // 19a: iload 13
      // 19c: ifne 1dc
      // 19f: dup
      // 1a0: istore 18
      // 1a2: ifle 1bd
      // 1a5: iload 18
      // 1a7: sipush 28289
      // 1aa: ldc2_w 4743798515797247332
      // 1ad: lload 5
      // 1af: lxor
      // 1b0: invokedynamic i (IJ)I bsm=a/qC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: ixor
      // 1b6: istore 19
      // 1b8: iload 13
      // 1ba: ifeq 2e7
      // 1bd: iload 18
      // 1bf: sipush 26964
      // 1c2: ldc2_w 4224162554553090750
      // 1c5: lload 5
      // 1c7: lxor
      // 1c8: invokedynamic i (IJ)I bsm=a/qC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ixor
      // 1ce: goto 1dc
      // 1d1: ldc2_w -9071440332075569848
      // 1d4: lload 5
      // 1d6: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: athrow
      // 1dc: istore 19
      // 1de: iload 13
      // 1e0: ifeq 2e7
      // 1e3: aload 0
      // 1e4: ldc2_w -9072158397877403662
      // 1e7: lload 5
      // 1e9: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: iload 13
      // 1f0: ifne 23e
      // 1f3: goto 201
      // 1f6: ldc2_w -9071440332075569848
      // 1f9: lload 5
      // 1fb: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: athrow
      // 201: dup
      // 202: istore 18
      // 204: ifle 21f
      // 207: iload 18
      // 209: sipush 3666
      // 20c: ldc2_w 4539875831538361789
      // 20f: lload 5
      // 211: lxor
      // 212: invokedynamic i (IJ)I bsm=a/qC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: ixor
      // 218: istore 19
      // 21a: iload 13
      // 21c: ifeq 2e7
      // 21f: iload 18
      // 221: sipush 5391
      // 224: ldc2_w 5983619651869196001
      // 227: lload 5
      // 229: lxor
      // 22a: invokedynamic i (IJ)I bsm=a/qC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: ixor
      // 230: goto 23e
      // 233: ldc2_w -9071440332075569848
      // 236: lload 5
      // 238: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: athrow
      // 23e: istore 19
      // 240: iload 13
      // 242: ifeq 2e7
      // 245: aload 0
      // 246: getfield a/qC.sW La/Mo;
      // 249: ldc2_w -9070440230279013117
      // 24c: lload 5
      // 24e: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: i2l
      // 254: bipush 0
      // 255: iload 14
      // 257: bipush 1
      // 258: isub
      // 259: invokestatic java/lang/Math.clamp (JII)I
      // 25c: istore 15
      // 25e: aload 0
      // 25f: aload 0
      // 260: getfield a/qC.sI [F
      // 263: iload 15
      // 265: faload
      // 266: ldc 4.0
      // 268: fadd
      // 269: fconst_0
      // 26a: aload 0
      // 26b: getfield a/qC.sL [F
      // 26e: iload 15
      // 270: faload
      // 271: ldc 8.0
      // 273: fsub
      // 274: invokestatic java/lang/Math.max (FF)F
      // 277: lload 11
      // 279: bipush 3
      // 27a: anewarray 150
      // 27d: dup_x2
      // 27e: dup_x2
      // 27f: pop
      // 280: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 283: bipush 2
      // 284: swap
      // 285: aastore
      // 286: dup_x1
      // 287: swap
      // 288: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 28b: bipush 1
      // 28c: swap
      // 28d: aastore
      // 28e: dup_x1
      // 28f: swap
      // 290: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 293: bipush 0
      // 294: swap
      // 295: aastore
      // 296: ldc2_w -9070958482500257344
      // 299: lload 5
      // 29b: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: aload 0
      // 2a1: bipush 0
      // 2a2: ldc2_w -9077811914428222609
      // 2a5: lload 5
      // 2a7: invokedynamic C (Ljava/lang/Object;IJJ)La/OB; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: astore 16
      // 2ae: fconst_0
      // 2af: aload 0
      // 2b0: getfield a/qC.so F
      // 2b3: ldc 8.0
      // 2b5: fsub
      // 2b6: invokestatic java/lang/Math.max (FF)F
      // 2b9: fstore 17
      // 2bb: aload 16
      // 2bd: aload 0
      // 2be: getfield a/qC.su F
      // 2c1: aload 0
      // 2c2: getfield a/qC.su F
      // 2c5: fload 17
      // 2c7: fload 17
      // 2c9: ldc2_w -9070297011986112228
      // 2cc: lload 5
      // 2ce: invokedynamic C (Ljava/lang/Object;FFFFJJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: aload 0
      // 2d4: aload 16
      // 2d6: aload 0
      // 2d7: getfield a/qC.sZ F
      // 2da: ldc 4.0
      // 2dc: ldc2_w -9071608429736419674
      // 2df: lload 5
      // 2e1: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: return
      // 2e7: iload 19
      // 2e9: iload 18
      // 2eb: ixor
      // 2ec: sipush 3666
      // 2ef: ldc2_w 4539875831538361789
      // 2f2: lload 5
      // 2f4: lxor
      // 2f5: invokedynamic i (IJ)I bsm=a/qC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: ixor
      // 2fb: tableswitch 37 0 5 -182 -21 -280 -21 -462 -538
      // 320: aconst_null
      // 321: athrow
      // try (82 -> 85): 86 a/Pl
      // try (98 -> 107): 108 a/Pl
      // try (120 -> 141): 142 a/Pl
      // try (146 -> 197): 198 a/Pl
      // try (224 -> 233): 234 a/Pl
      // try (239 -> 247): 248 a/Pl
      // try (263 -> 272): 273 a/Pl
   }

   private boolean w(Object[] param1) {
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
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 6
      // 016: dup
      // 017: bipush 5
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 8
      // 021: dup
      // 022: bipush 3
      // 023: aaload
      // 024: checkcast java/lang/Float
      // 027: invokevirtual java/lang/Float.floatValue ()F
      // 02a: fstore 5
      // 02c: dup
      // 02d: bipush 0
      // 02e: aaload
      // 02f: checkcast java/lang/Integer
      // 032: invokevirtual java/lang/Integer.intValue ()I
      // 035: istore 4
      // 037: dup
      // 038: bipush 4
      // 039: aaload
      // 03a: checkcast java/lang/Float
      // 03d: invokevirtual java/lang/Float.floatValue ()F
      // 040: fstore 7
      // 042: pop
      // 043: getstatic a/qC.ab J
      // 046: lload 2
      // 047: lxor
      // 048: lstore 2
      // 049: ldc2_w -981339592546196809
      // 04c: lload 2
      // 04d: invokedynamic Í (JJ)I bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: istore 9
      // 054: iload 4
      // 056: aload 0
      // 057: getfield a/qC.sN I
      // 05a: swap
      // 05b: dup_x1
      // 05c: istore 11
      // 05e: iload 9
      // 060: ifeq 0ae
      // 063: if_icmpne 092
      // 066: goto 073
      // 069: ldc2_w -981031073353196239
      // 06c: lload 2
      // 06d: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: iload 11
      // 075: sipush 19262
      // 078: ldc2_w 8344888546809811114
      // 07b: lload 2
      // 07c: lxor
      // 07d: invokedynamic i (IJ)I bsm=a/qC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ixor
      // 083: istore 12
      // 085: iload 9
      // 087: lload 2
      // 088: ldc2_w 4158542163404506360
      // 08b: lcmp
      // 08c: ifge 279
      // 08f: ifne 266
      // 092: iload 11
      // 094: sipush 25391
      // 097: ldc2_w 8351761291130484912
      // 09a: lload 2
      // 09b: lxor
      // 09c: invokedynamic i (IJ)I bsm=a/qC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: goto 0ae
      // 0a4: ldc2_w -981031073353196239
      // 0a7: lload 2
      // 0a8: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: ixor
      // 0af: istore 12
      // 0b1: iload 9
      // 0b3: lconst_0
      // 0b4: lload 2
      // 0b5: lcmp
      // 0b6: ifge 279
      // 0b9: ifne 266
      // 0bc: fload 6
      // 0be: aload 0
      // 0bf: getfield a/qC.sm [F
      // 0c2: bipush 0
      // 0c3: faload
      // 0c4: fcmpl
      // 0c5: iload 9
      // 0c7: ifeq 125
      // 0ca: lconst_1
      // 0cb: lload 2
      // 0cc: lcmp
      // 0cd: ifge 129
      // 0d0: goto 0dd
      // 0d3: ldc2_w -981031073353196239
      // 0d6: lload 2
      // 0d7: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: dup
      // 0de: lload 2
      // 0df: lconst_1
      // 0e0: lcmp
      // 0e1: iflt 117
      // 0e4: istore 11
      // 0e6: ifne 108
      // 0e9: iload 11
      // 0eb: sipush 11843
      // 0ee: ldc2_w 7786065970823722456
      // 0f1: lload 2
      // 0f2: lxor
      // 0f3: ldc2_w 2779485567192045572
      // 0f6: lload 2
      // 0f7: lcmp
      // 0f8: ifle 273
      // 0fb: invokedynamic i (IJ)I bsm=a/qC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: ixor
      // 101: istore 12
      // 103: iload 9
      // 105: ifne 266
      // 108: iload 11
      // 10a: sipush 29456
      // 10d: ldc2_w 7900602404314884229
      // 110: lload 2
      // 111: lxor
      // 112: invokedynamic i (IJ)I bsm=a/qC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ixor
      // 118: goto 125
      // 11b: ldc2_w -981031073353196239
      // 11e: lload 2
      // 11f: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: istore 12
      // 127: iload 9
      // 129: lconst_1
      // 12a: lload 2
      // 12b: lcmp
      // 12c: ifge 279
      // 12f: ifne 266
      // 132: fload 5
      // 134: aload 0
      // 135: getfield a/qC.sm [F
      // 138: bipush 1
      // 139: faload
      // 13a: fcmpl
      // 13b: iload 9
      // 13d: ifeq 205
      // 140: lload 2
      // 141: lconst_0
      // 142: lcmp
      // 143: iflt 205
      // 146: goto 153
      // 149: ldc2_w -981031073353196239
      // 14c: lload 2
      // 14d: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: ifne 204
      // 156: goto 163
      // 159: ldc2_w -981031073353196239
      // 15c: lload 2
      // 15d: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: fload 7
      // 165: aload 0
      // 166: getfield a/qC.sm [F
      // 169: bipush 2
      // 16a: faload
      // 16b: fcmpl
      // 16c: iload 9
      // 16e: ifeq 205
      // 171: goto 17e
      // 174: ldc2_w -981031073353196239
      // 177: lload 2
      // 178: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: ifne 204
      // 181: goto 18e
      // 184: ldc2_w -981031073353196239
      // 187: lload 2
      // 188: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: fload 8
      // 190: aload 0
      // 191: getfield a/qC.sm [F
      // 194: bipush 3
      // 195: faload
      // 196: fcmpl
      // 197: lload 2
      // 198: ldc2_w -3165828531913192448
      // 19b: lcmp
      // 19c: iflt 201
      // 19f: dup
      // 1a0: iload 9
      // 1a2: ifeq 1f6
      // 1a5: goto 1b2
      // 1a8: ldc2_w -981031073353196239
      // 1ab: lload 2
      // 1ac: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: istore 11
      // 1b4: lload 2
      // 1b5: lconst_1
      // 1b6: lcmp
      // 1b7: ifle 1dc
      // 1ba: ifeq 1da
      // 1bd: iload 11
      // 1bf: sipush 14573
      // 1c2: ldc2_w 8662224222729331571
      // 1c5: lload 2
      // 1c6: lconst_1
      // 1c7: lcmp
      // 1c8: ifle 273
      // 1cb: lload 2
      // 1cc: lxor
      // 1cd: invokedynamic i (IJ)I bsm=a/qC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: ixor
      // 1d3: istore 12
      // 1d5: iload 9
      // 1d7: ifne 266
      // 1da: iload 11
      // 1dc: sipush 20672
      // 1df: ldc2_w 729688583584254801
      // 1e2: lload 2
      // 1e3: lxor
      // 1e4: invokedynamic i (IJ)I bsm=a/qC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: goto 1f6
      // 1ec: ldc2_w -981031073353196239
      // 1ef: lload 2
      // 1f0: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: athrow
      // 1f6: ixor
      // 1f7: lconst_0
      // 1f8: lload 2
      // 1f9: lcmp
      // 1fa: ifge 279
      // 1fd: istore 12
      // 1ff: iload 9
      // 201: ifne 266
      // 204: bipush 0
      // 205: ireturn
      // 206: bipush 0
      // 207: istore 10
      // 209: iload 10
      // 20b: iload 4
      // 20d: if_icmpge 25e
      // 210: aload 0
      // 211: iload 10
      // 213: bipush 1
      // 214: iadd
      // 215: ldc2_w -973821695370460394
      // 218: lload 2
      // 219: invokedynamic C (Ljava/lang/Object;IJJ)La/OB; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: ldc2_w -973123525382529162
      // 221: lload 2
      // 222: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: iload 9
      // 229: lconst_1
      // 22a: lload 2
      // 22b: lcmp
      // 22c: ifgt 234
      // 22f: ifeq 265
      // 232: iload 9
      // 234: ifeq 255
      // 237: goto 244
      // 23a: ldc2_w -981031073353196239
      // 23d: lload 2
      // 23e: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: athrow
      // 244: ifeq 256
      // 247: goto 254
      // 24a: ldc2_w -981031073353196239
      // 24d: lload 2
      // 24e: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: athrow
      // 254: bipush 0
      // 255: ireturn
      // 256: iinc 10 1
      // 259: iload 9
      // 25b: ifne 209
      // 25e: lload 2
      // 25f: lconst_0
      // 260: lcmp
      // 261: iflt 210
      // 264: bipush 1
      // 265: ireturn
      // 266: iload 12
      // 268: iload 11
      // 26a: ixor
      // 26b: sipush 19262
      // 26e: ldc2_w 8344888546809811114
      // 271: lload 2
      // 272: lxor
      // 273: invokedynamic i (IJ)I bsm=a/qC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: ixor
      // 279: tableswitch 39 0 5 -445 -117 -327 -117 -117 -115
      // 2a0: aconst_null
      // 2a1: athrow
      // try (52 -> 55): 56 a/Pl
      // try (68 -> 80): 81 a/Pl
      // try (87 -> 101): 106 a/Pl
      // try (129 -> 138): 139 a/Pl
      // try (144 -> 158): 163 a/Pl
      // try (150 -> 168): 169 a/Pl
      // try (167 -> 181): 182 a/Pl
      // try (173 -> 187): 188 a/Pl
      // try (186 -> 205): 206 a/Pl
      // try (228 -> 236): 237 a/Pl
      // try (256 -> 274): 275 a/Pl
      // try (272 -> 280): 281 a/Pl
   }

   private void d(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 7
      // 00c: dup
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 3
      // 016: dup
      // 017: bipush 5
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 6
      // 021: dup
      // 022: bipush 2
      // 023: aaload
      // 024: checkcast java/lang/Float
      // 027: invokevirtual java/lang/Float.floatValue ()F
      // 02a: fstore 8
      // 02c: dup
      // 02d: bipush 3
      // 02e: aaload
      // 02f: checkcast java/lang/Float
      // 032: invokevirtual java/lang/Float.floatValue ()F
      // 035: fstore 5
      // 037: dup
      // 038: bipush 0
      // 039: aaload
      // 03a: checkcast java/lang/Integer
      // 03d: invokevirtual java/lang/Integer.intValue ()I
      // 040: istore 2
      // 041: pop
      // 042: getstatic a/qC.ab J
      // 045: lload 3
      // 046: lxor
      // 047: lstore 3
      // 048: ldc2_w -1660216763004684253
      // 04b: lload 3
      // 04c: invokedynamic Í (JJ)I bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: istore 9
      // 053: aload 0
      // 054: iload 9
      // 056: ifeq 083
      // 059: getfield a/qC.sI [F
      // 05c: arraylength
      // 05d: iload 2
      // 05e: if_icmpge 089
      // 061: goto 06e
      // 064: ldc2_w -1659998542818932827
      // 067: lload 3
      // 068: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: aload 0
      // 06f: iload 2
      // 070: newarray 6
      // 072: putfield a/qC.sI [F
      // 075: aload 0
      // 076: goto 083
      // 079: ldc2_w -1659998542818932827
      // 07c: lload 3
      // 07d: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: iload 2
      // 084: newarray 6
      // 086: putfield a/qC.sL [F
      // 089: fconst_0
      // 08a: fstore 10
      // 08c: fconst_0
      // 08d: fstore 11
      // 08f: bipush 0
      // 090: istore 12
      // 092: iload 12
      // 094: iload 2
      // 095: if_icmpge 102
      // 098: aload 0
      // 099: iload 12
      // 09b: bipush 1
      // 09c: iadd
      // 09d: ldc2_w -1663966663695591038
      // 0a0: lload 3
      // 0a1: invokedynamic C (Ljava/lang/Object;IJJ)La/OB; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: astore 13
      // 0a8: lload 3
      // 0a9: lconst_0
      // 0aa: lcmp
      // 0ab: iflt 0e8
      // 0ae: aload 13
      // 0b0: fconst_0
      // 0b1: ldc_w Infinity
      // 0b4: fload 5
      // 0b6: fload 6
      // 0b8: ldc2_w -1661104892235707407
      // 0bb: lload 3
      // 0bc: invokedynamic C (Ljava/lang/Object;FFFFJJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: aload 0
      // 0c2: getfield a/qC.sL [F
      // 0c5: iload 12
      // 0c7: aload 13
      // 0c9: ldc2_w -1661626025427639729
      // 0cc: lload 3
      // 0cd: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc_w 12.0
      // 0d5: fadd
      // 0d6: fastore
      // 0d7: fload 10
      // 0d9: aload 0
      // 0da: getfield a/qC.sL [F
      // 0dd: iload 12
      // 0df: faload
      // 0e0: fadd
      // 0e1: iload 9
      // 0e3: ifeq 111
      // 0e6: fstore 10
      // 0e8: iload 9
      // 0ea: fload 11
      // 0ec: aload 13
      // 0ee: ldc2_w -1664028802453855370
      // 0f1: lload 3
      // 0f2: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: invokestatic java/lang/Math.max (FF)F
      // 0fa: fstore 11
      // 0fc: iinc 12 1
      // 0ff: ifne 092
      // 102: fload 10
      // 104: lload 3
      // 105: lconst_0
      // 106: lcmp
      // 107: ifle 111
      // 10a: fload 7
      // 10c: fload 8
      // 10e: invokestatic java/lang/Math.clamp (FFF)F
      // 111: fstore 12
      // 113: fload 11
      // 115: fload 5
      // 117: fload 6
      // 119: invokestatic java/lang/Math.clamp (FFF)F
      // 11c: fstore 13
      // 11e: fconst_0
      // 11f: fstore 14
      // 121: bipush 0
      // 122: istore 15
      // 124: iload 15
      // 126: iload 2
      // 127: if_icmpge 1da
      // 12a: iload 9
      // 12c: ifeq 213
      // 12f: fload 10
      // 131: iload 9
      // 133: ifeq 177
      // 136: goto 143
      // 139: ldc2_w -1659998542818932827
      // 13c: lload 3
      // 13d: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: fload 12
      // 145: fcmpl
      // 146: ifle 170
      // 149: goto 156
      // 14c: ldc2_w -1659998542818932827
      // 14f: lload 3
      // 150: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: aload 0
      // 157: getfield a/qC.sL [F
      // 15a: iload 15
      // 15c: faload
      // 15d: fload 12
      // 15f: fmul
      // 160: fload 10
      // 162: fdiv
      // 163: goto 180
      // 166: ldc2_w -1659998542818932827
      // 169: lload 3
      // 16a: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: athrow
      // 170: aload 0
      // 171: getfield a/qC.sL [F
      // 174: iload 15
      // 176: faload
      // 177: fload 12
      // 179: fload 10
      // 17b: fsub
      // 17c: iload 2
      // 17d: i2f
      // 17e: fdiv
      // 17f: fadd
      // 180: fstore 16
      // 182: iload 9
      // 184: aload 0
      // 185: getfield a/qC.sL [F
      // 188: iload 15
      // 18a: fload 16
      // 18c: fastore
      // 18d: aload 0
      // 18e: getfield a/qC.sI [F
      // 191: iload 15
      // 193: fload 14
      // 195: fastore
      // 196: fload 14
      // 198: fload 16
      // 19a: fadd
      // 19b: fstore 14
      // 19d: aload 0
      // 19e: iload 15
      // 1a0: bipush 1
      // 1a1: iadd
      // 1a2: ldc2_w -1663966663695591038
      // 1a5: lload 3
      // 1a6: invokedynamic C (Ljava/lang/Object;IJJ)La/OB; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: astore 17
      // 1ad: aload 17
      // 1af: fload 16
      // 1b1: fload 16
      // 1b3: fload 13
      // 1b5: fload 13
      // 1b7: ldc2_w -1661104892235707407
      // 1ba: lload 3
      // 1bb: invokedynamic C (Ljava/lang/Object;FFFFJJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: aload 0
      // 1c1: aload 17
      // 1c3: aload 0
      // 1c4: getfield a/qC.sI [F
      // 1c7: iload 15
      // 1c9: faload
      // 1ca: fconst_0
      // 1cb: ldc2_w -1660023723283418037
      // 1ce: lload 3
      // 1cf: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: iinc 15 1
      // 1d7: ifne 124
      // 1da: aload 0
      // 1db: iload 2
      // 1dc: putfield a/qC.sN I
      // 1df: aload 0
      // 1e0: getfield a/qC.sm [F
      // 1e3: bipush 0
      // 1e4: fload 7
      // 1e6: fastore
      // 1e7: aload 0
      // 1e8: getfield a/qC.sm [F
      // 1eb: bipush 1
      // 1ec: lload 3
      // 1ed: ldc2_w 5039548963649607728
      // 1f0: lcmp
      // 1f1: ifge 176
      // 1f4: fload 8
      // 1f6: fastore
      // 1f7: aload 0
      // 1f8: getfield a/qC.sm [F
      // 1fb: bipush 2
      // 1fc: fload 5
      // 1fe: fastore
      // 1ff: aload 0
      // 200: getfield a/qC.sm [F
      // 203: bipush 3
      // 204: fload 6
      // 206: fastore
      // 207: aload 0
      // 208: fload 12
      // 20a: putfield a/qC.sp F
      // 20d: aload 0
      // 20e: fload 13
      // 210: putfield a/qC.so F
      // 213: return
      // try (46 -> 53): 54 a/Pl
      // try (49 -> 63): 64 a/Pl
      // try (150 -> 155): 156 a/Pl
      // try (152 -> 163): 164 a/Pl
      // try (160 -> 177): 177 a/Pl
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
      // 000: getstatic a/qC.ab J
      // 003: ldc2_w 26644528603720
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5793218907545419955
      // 00b: lload 2
      // 00c: invokedynamic Í (JJ)I bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 1
      // 014: iload 4
      // 016: ifeq 049
      // 019: ldc2_w 5791709996312757364
      // 01c: lload 2
      // 01d: invokedynamic C (Ljava/lang/Object;JJ)La/n8; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: ldc2_w 5793637345801212399
      // 025: lload 2
      // 026: invokedynamic S (JJ)La/n8; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: if_acmpne 098
      // 02e: goto 03b
      // 031: ldc2_w 5793489905367269173
      // 034: lload 2
      // 035: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: aload 1
      // 03c: goto 049
      // 03f: ldc2_w 5793489905367269173
      // 042: lload 2
      // 043: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: iload 4
      // 04b: ifeq 083
      // 04e: ldc2_w 5798923700641298064
      // 051: lload 2
      // 052: invokedynamic C (Ljava/lang/Object;JJ)La/tI; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ldc2_w 5792672119894964564
      // 05a: lload 2
      // 05b: invokedynamic S (JJ)La/tI; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: if_acmpeq 098
      // 063: goto 070
      // 066: ldc2_w 5793489905367269173
      // 069: lload 2
      // 06a: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: aload 1
      // 071: iload 4
      // 073: ifeq 0a4
      // 076: goto 083
      // 079: ldc2_w 5793489905367269173
      // 07c: lload 2
      // 07d: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: ldc2_w 5793595417874765777
      // 086: lload 2
      // 087: invokedynamic C (Ljava/lang/Object;JJ)La/fS; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w 5798542377735725085
      // 08f: lload 2
      // 090: invokedynamic S (JJ)La/fS; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: if_acmpeq 0a3
      // 098: return
      // 099: ldc2_w 5793489905367269173
      // 09c: lload 2
      // 09d: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 1
      // 0a4: ldc2_w 5793109345060468967
      // 0a7: lload 2
      // 0a8: invokedynamic C (Ljava/lang/Object;JJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: bipush 0
      // 0ae: aload 0
      // 0af: ldc2_w 5792861998982196623
      // 0b2: lload 2
      // 0b3: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: bipush 1
      // 0b9: isub
      // 0ba: invokestatic java/lang/Math.max (II)I
      // 0bd: istore 5
      // 0bf: aload 1
      // 0c0: ldc2_w 5799028605212717445
      // 0c3: lload 2
      // 0c4: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: aload 0
      // 0ca: ldc2_w 5793082828246753604
      // 0cd: lload 2
      // 0ce: invokedynamic C (Ljava/lang/Object;JJ)La/CJE; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc2_w 5793021455170828911
      // 0d6: lload 2
      // 0d7: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: fsub
      // 0dd: fstore 6
      // 0df: bipush 0
      // 0e0: istore 7
      // 0e2: iload 7
      // 0e4: iload 5
      // 0e6: if_icmpge 173
      // 0e9: fload 6
      // 0eb: aload 0
      // 0ec: getfield a/qC.sI [F
      // 0ef: iload 7
      // 0f1: faload
      // 0f2: iload 4
      // 0f4: ifeq 126
      // 0f7: fcmpl
      // 0f8: iflt 16b
      // 0fb: goto 108
      // 0fe: ldc2_w 5793489905367269173
      // 101: lload 2
      // 102: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: fload 6
      // 10a: aload 0
      // 10b: getfield a/qC.sI [F
      // 10e: iload 7
      // 110: faload
      // 111: aload 0
      // 112: getfield a/qC.sL [F
      // 115: iload 7
      // 117: faload
      // 118: fadd
      // 119: goto 126
      // 11c: ldc2_w 5793489905367269173
      // 11f: lload 2
      // 120: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: fcmpg
      // 127: iload 4
      // 129: ifeq 13e
      // 12c: ifge 16b
      // 12f: goto 13c
      // 132: ldc2_w 5793489905367269173
      // 135: lload 2
      // 136: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: iload 7
      // 13e: aload 0
      // 13f: getfield a/qC.sW La/Mo;
      // 142: ldc2_w 5792205135028375422
      // 145: lload 2
      // 146: invokedynamic C (Ljava/lang/Object;JJ)I bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: if_icmpeq 16a
      // 14e: aload 0
      // 14f: getfield a/qC.s5 La/fh;
      // 152: iload 7
      // 154: ldc2_w 5798744391986025083
      // 157: lload 2
      // 158: invokedynamic C (Ljava/lang/Object;IJJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: goto 16a
      // 160: ldc2_w 5793489905367269173
      // 163: lload 2
      // 164: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: return
      // 16b: iinc 7 1
      // 16e: iload 4
      // 170: ifne 0e2
      // 173: return
      // try (8 -> 18): 19 a/Pl
      // try (11 -> 24): 25 a/Pl
      // try (29 -> 38): 39 a/Pl
      // try (31 -> 46): 47 a/Pl
      // try (51 -> 59): 59 a/Pl
      // try (94 -> 103): 104 a/Pl
      // try (101 -> 118): 119 a/Pl
      // try (123 -> 127): 128 a/Pl
      // try (133 -> 145): 146 a/Pl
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
      // 00: getstatic a/qC.ab J
      // 03: ldc2_w 95578976437832
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5447689578329955149
      // 0b: lload 2
      // 0c: invokedynamic Í (JJ)I bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: ldc2_w -5442047535033257838
      // 15: lload 2
      // 16: invokedynamic C (Ljava/lang/Object;JJ)La/f; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 5
      // 1d: istore 4
      // 1f: aload 5
      // 21: ifnull 7a
      // 24: aload 0
      // 25: iload 4
      // 27: ifeq 58
      // 2a: goto 37
      // 2d: ldc2_w -5447435210379240651
      // 30: lload 2
      // 31: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: getfield a/qC.s7 La/Le;
      // 3a: ifnonnull 5e
      // 3d: goto 4a
      // 40: ldc2_w -5447435210379240651
      // 43: lload 2
      // 44: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 0
      // 4b: goto 58
      // 4e: ldc2_w -5447435210379240651
      // 51: lload 2
      // 52: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: getfield a/qC.sV La/Le;
      // 5b: ifnull 7a
      // 5e: aload 5
      // 60: aload 0
      // 61: getfield a/qC.st La/lX;
      // 64: ldc2_w -5441707151193372473
      // 67: lload 2
      // 68: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: goto 7a
      // 70: ldc2_w -5447435210379240651
      // 73: lload 2
      // 74: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: return
      // try (13 -> 18): 19 a/Pl
      // try (15 -> 25): 26 a/Pl
      // try (23 -> 31): 32 a/Pl
      // try (36 -> 44): 45 a/Pl
   }

   private void V(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 5
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 2
      // 020: pop
      // 021: getstatic a/qC.ab J
      // 024: lload 3
      // 025: lxor
      // 026: lstore 3
      // 027: lload 3
      // 028: dup2
      // 029: ldc2_w 1362215352485
      // 02c: lxor
      // 02d: lstore 6
      // 02f: pop2
      // 030: ldc2_w 4164706551903890777
      // 033: lload 3
      // 034: invokedynamic Í (JJ)I bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: istore 8
      // 03b: iload 8
      // 03d: aload 0
      // 03e: ldc2_w 4163647913434462485
      // 041: lload 3
      // 042: invokedynamic C (Ljava/lang/Object;JJ)La/f; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: astore 9
      // 049: ifne 0e4
      // 04c: aload 0
      // 04d: lload 3
      // 04e: lconst_1
      // 04f: lcmp
      // 050: ifle 0d3
      // 053: getfield a/qC.sZ F
      // 056: invokestatic java/lang/Float.isNaN (F)Z
      // 059: ifne 0b3
      // 05c: goto 069
      // 05f: ldc2_w 4165263755326543518
      // 062: lload 3
      // 063: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 9
      // 06b: lload 3
      // 06c: lconst_1
      // 06d: lcmp
      // 06e: iflt 095
      // 071: iload 8
      // 073: ifne 095
      // 076: goto 083
      // 079: ldc2_w 4165263755326543518
      // 07c: lload 3
      // 07d: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: ifnull 0b3
      // 086: goto 093
      // 089: ldc2_w 4165263755326543518
      // 08c: lload 3
      // 08d: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: aload 9
      // 095: iload 8
      // 097: ifne 0fb
      // 09a: ldc2_w 4165938465912811112
      // 09d: lload 3
      // 09e: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ifeq 0e5
      // 0a6: goto 0b3
      // 0a9: ldc2_w 4165263755326543518
      // 0ac: lload 3
      // 0ad: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: lload 6
      // 0b6: bipush 1
      // 0b7: anewarray 150
      // 0ba: dup_x2
      // 0bb: dup_x2
      // 0bc: pop
      // 0bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c0: bipush 0
      // 0c1: swap
      // 0c2: aastore
      // 0c3: ldc2_w 4163903152633047155
      // 0c6: lload 3
      // 0c7: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: aload 0
      // 0cd: fload 5
      // 0cf: putfield a/qC.sZ F
      // 0d2: aload 0
      // 0d3: fload 2
      // 0d4: putfield a/qC.su F
      // 0d7: goto 0e4
      // 0da: ldc2_w 4165263755326543518
      // 0dd: lload 3
      // 0de: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: return
      // 0e5: aload 0
      // 0e6: iload 8
      // 0e8: ifne 12d
      // 0eb: getfield a/qC.si La/f;
      // 0ee: goto 0fb
      // 0f1: ldc2_w 4165263755326543518
      // 0f4: lload 3
      // 0f5: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: aload 9
      // 0fd: if_acmpeq 12c
      // 100: aload 0
      // 101: lload 6
      // 103: bipush 1
      // 104: anewarray 150
      // 107: dup_x2
      // 108: dup_x2
      // 109: pop
      // 10a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10d: bipush 0
      // 10e: swap
      // 10f: aastore
      // 110: ldc2_w 4163903152633047155
      // 113: lload 3
      // 114: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: aload 0
      // 11a: aload 9
      // 11c: putfield a/qC.si La/f;
      // 11f: goto 12c
      // 122: ldc2_w 4165263755326543518
      // 125: lload 3
      // 126: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: aload 0
      // 12d: getfield a/qC.s7 La/Le;
      // 130: astore 10
      // 132: iload 8
      // 134: aload 0
      // 135: getfield a/qC.sV La/Le;
      // 138: astore 11
      // 13a: ifne 1e1
      // 13d: aload 10
      // 13f: lconst_0
      // 140: lload 3
      // 141: lcmp
      // 142: ifge 1d9
      // 145: ifnull 17f
      // 148: goto 155
      // 14b: ldc2_w 4165263755326543518
      // 14e: lload 3
      // 14f: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: aload 11
      // 157: lconst_1
      // 158: lload 3
      // 159: lcmp
      // 15a: ifge 242
      // 15d: iload 8
      // 15f: ifne 242
      // 162: goto 16f
      // 165: ldc2_w 4165263755326543518
      // 168: lload 3
      // 169: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: ifnonnull 1e7
      // 172: goto 17f
      // 175: ldc2_w 4165263755326543518
      // 178: lload 3
      // 179: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: athrow
      // 17f: aload 9
      // 181: ldc2_w 4164890480601464807
      // 184: lload 3
      // 185: invokedynamic C (Ljava/lang/Object;JJ)La/A1; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: aload 0
      // 18b: getfield a/qC.sZ F
      // 18e: ldc2_w 4164288134824033248
      // 191: lload 3
      // 192: invokedynamic S (JJ)La/MH; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: aload 9
      // 199: ldc2_w 4164013696012562001
      // 19c: lload 3
      // 19d: invokedynamic C (Ljava/lang/Object;JJ)La/vZ; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: ldc2_w 4166511326482496753
      // 1a5: lload 3
      // 1a6: invokedynamic Í (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: astore 10
      // 1ad: aload 9
      // 1af: ldc2_w 4164890480601464807
      // 1b2: lload 3
      // 1b3: invokedynamic C (Ljava/lang/Object;JJ)La/A1; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: aload 0
      // 1b9: getfield a/qC.su F
      // 1bc: ldc2_w 4164288134824033248
      // 1bf: lload 3
      // 1c0: invokedynamic S (JJ)La/MH; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: aload 9
      // 1c7: ldc2_w 4164013696012562001
      // 1ca: lload 3
      // 1cb: invokedynamic C (Ljava/lang/Object;JJ)La/vZ; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ldc2_w 4166511326482496753
      // 1d3: lload 3
      // 1d4: invokedynamic Í (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: astore 11
      // 1db: aload 0
      // 1dc: aload 10
      // 1de: putfield a/qC.s7 La/Le;
      // 1e1: aload 0
      // 1e2: aload 11
      // 1e4: putfield a/qC.sV La/Le;
      // 1e7: aload 10
      // 1e9: lconst_0
      // 1ea: lload 3
      // 1eb: lcmp
      // 1ec: ifge 25d
      // 1ef: fload 5
      // 1f1: getstatic a/qC.sP La/vQ;
      // 1f4: ldc2_w 4165444925594356612
      // 1f7: lload 3
      // 1f8: invokedynamic C (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: aload 11
      // 1ff: iload 8
      // 201: ifne 25d
      // 204: fload 2
      // 205: getstatic a/qC.sP La/vQ;
      // 208: ldc2_w 4165444925594356612
      // 20b: lload 3
      // 20c: invokedynamic C (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: aload 0
      // 212: aload 10
      // 214: ldc2_w 4167626618905695057
      // 217: lload 3
      // 218: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: putfield a/qC.sZ F
      // 220: aload 0
      // 221: fconst_0
      // 222: aload 11
      // 224: ldc2_w 4167626618905695057
      // 227: lload 3
      // 228: invokedynamic C (Ljava/lang/Object;JJ)F bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: invokestatic java/lang/Math.max (FF)F
      // 230: putfield a/qC.su F
      // 233: aload 10
      // 235: goto 242
      // 238: ldc2_w 4165263755326543518
      // 23b: lload 3
      // 23c: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: athrow
      // 242: ldc2_w 4164573553986124115
      // 245: lload 3
      // 246: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: ifne 269
      // 24e: aload 11
      // 250: goto 25d
      // 253: ldc2_w 4165263755326543518
      // 256: lload 3
      // 257: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: athrow
      // 25d: ldc2_w 4164573553986124115
      // 260: lload 3
      // 261: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: ifeq 285
      // 269: aload 9
      // 26b: aload 0
      // 26c: getfield a/qC.st La/lX;
      // 26f: ldc2_w 4165834010297435500
      // 272: lload 3
      // 273: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: goto 285
      // 27b: ldc2_w 4165263755326543518
      // 27e: lload 3
      // 27f: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: athrow
      // 285: return
      // try (40 -> 49): 50 a/Pl
      // try (41 -> 61): 62 a/Pl
      // try (54 -> 67): 68 a/Pl
      // try (73 -> 79): 80 a/Pl
      // try (75 -> 104): 105 a/Pl
      // try (110 -> 114): 115 a/Pl
      // try (119 -> 138): 139 a/Pl
      // try (150 -> 157): 158 a/Pl
      // try (151 -> 169): 170 a/Pl
      // try (162 -> 175): 176 a/Pl
      // try (220 -> 253): 254 a/Pl
      // try (258 -> 263): 264 a/Pl
      // try (268 -> 278): 279 a/Pl
   }

   private void C(Object[] param1) {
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
      // 0c: getstatic a/qC.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 8307683476769170332
      // 15: lload 2
      // 16: invokedynamic Í (JJ)I bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: iload 4
      // 20: ifeq 56
      // 23: getfield a/qC.s7 La/Le;
      // 26: ifnull 55
      // 29: goto 36
      // 2c: ldc2_w 8307430075429362714
      // 2f: lload 2
      // 30: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/qC.s7 La/Le;
      // 3a: ldc2_w 8307973590412189651
      // 3d: lload 2
      // 3e: invokedynamic C (Ljava/lang/Object;JJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: aload 0
      // 44: aconst_null
      // 45: putfield a/qC.s7 La/Le;
      // 48: goto 55
      // 4b: ldc2_w 8307430075429362714
      // 4e: lload 2
      // 4f: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: iload 4
      // 58: ifeq 8e
      // 5b: getfield a/qC.sV La/Le;
      // 5e: ifnull 8d
      // 61: goto 6e
      // 64: ldc2_w 8307430075429362714
      // 67: lload 2
      // 68: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 0
      // 6f: getfield a/qC.sV La/Le;
      // 72: ldc2_w 8307973590412189651
      // 75: lload 2
      // 76: invokedynamic C (Ljava/lang/Object;JJ)V bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: aload 0
      // 7c: aconst_null
      // 7d: putfield a/qC.sV La/Le;
      // 80: goto 8d
      // 83: ldc2_w 8307430075429362714
      // 86: lload 2
      // 87: invokedynamic Í (Ljava/lang/Object;JJ)La/Pl; bsm=a/qC.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: aload 0
      // 8e: aconst_null
      // 8f: putfield a/qC.si La/f;
      // 92: return
      // try (16 -> 21): 22 a/Pl
      // try (19 -> 34): 35 a/Pl
      // try (40 -> 44): 45 a/Pl
      // try (42 -> 57): 58 a/Pl
   }

   static {
      long var18 = ab ^ 128460792357414L;
      c();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var18 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[13];
      int var10 = 0;
      String var11 = "îl~\u0007T'MÊkÅ¬4éT\u0002\u0091e¡±D\u0003KV\u0018 ÎK\u0099zÈ%O\u001be\u0097ÎdUM\u0019ó2¤\u0091á^Ò\u0083£\u008fÖ`,\nsZ\u0018\u0014\u0006.\u000e\u0088ôþíÌUåJr\u0088\u001c\u0090\u009fØ·÷\u0013\u0010üï\u001cHù\u008eLì÷";
      int var12 = "îl~\u0007T'MÊkÅ¬4éT\u0002\u0091e¡±D\u0003KV\u0018 ÎK\u0099zÈ%O\u001be\u0097ÎdUM\u0019ó2¤\u0091á^Ò\u0083£\u008fÖ`,\nsZ\u0018\u0014\u0006.\u000e\u0088ôþíÌUåJr\u0088\u001c\u0090\u009fØ·÷\u0013\u0010üï\u001cHù\u008eLì÷"
         .length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var21 = var13;
         var10001 = var10++;
         long var26 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var30 = -1;

         while (true) {
            long var15 = var26;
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
            long var33 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var30) {
               case 0:
                  var21[var10001] = var33;
                  if (var9 >= var12) {
                     bb = var13;
                     db = new ConcurrentHashMap();
                     Cipher var2;
                     var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var18 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var3 = 1; var3 < 8; var3++) {
                        var10003[var3] = (byte)(var18 << var3 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var4 = 2641179589296330313L;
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
                     long var29 = (var6[0] & 255L) << 56
                        | (var6[1] & 255L) << 48
                        | (var6[2] & 255L) << 40
                        | (var6[3] & 255L) << 32
                        | (var6[4] & 255L) << 24
                        | (var6[5] & 255L) << 16
                        | (var6[6] & 255L) << 8
                        | var6[7] & 255L;
                     byte var25 = -1;
                     long var0 = var29;
                     sP = d<"Í">(var0, d<"S">(-8064719730552271561L, var18), -8064088377869561774L, var18);
                     return;
                  }
                  break;
               default:
                  var21[var10001] = var33;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "\u00815/x<]©üL\u0083Q\u0095«\u0001\ty";
                  var12 = "\u00815/x<]©üL\u0083Q\u0095«\u0001\ty".length();
                  var9 = 0;
            }

            byte var24 = var9;
            var9 += 8;
            var14 = var11.substring(var24, var9).getBytes("ISO-8859-1");
            var21 = var13;
            var10001 = var10++;
            var26 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var30 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10746;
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
         throw new RuntimeException("a/qC", var15);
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
         throw new RuntimeException("a/qC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (ib[var4] != null) {
         return var4;
      }

      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 26;
         case 1 -> 63;
         case 2 -> 13;
         case 3 -> 33;
         case 4 -> 35;
         case 5 -> 54;
         case 6 -> 60;
         case 7 -> 24;
         case 8 -> 50;
         case 9 -> 41;
         case 10 -> 22;
         case 11 -> 39;
         case 12 -> 47;
         case 13 -> 0;
         case 14 -> 16;
         case 15 -> 12;
         case 16 -> 58;
         case 17 -> 57;
         case 18 -> 28;
         case 19 -> 45;
         case 20 -> 56;
         case 21 -> 34;
         case 22 -> 4;
         case 23 -> 19;
         case 24 -> 37;
         case 25 -> 6;
         case 26 -> 18;
         case 27 -> 25;
         case 28 -> 7;
         case 29 -> 38;
         case 30 -> 3;
         case 31 -> 20;
         case 32 -> 17;
         case 33 -> 43;
         case 34 -> 30;
         case 35 -> 46;
         case 36 -> 42;
         case 37 -> 2;
         case 38 -> 62;
         case 39 -> 14;
         case 40 -> 5;
         case 41 -> 1;
         case 42 -> 49;
         case 43 -> 44;
         case 44 -> 59;
         case 45 -> 27;
         case 46 -> 53;
         case 47 -> 9;
         case 48 -> 52;
         case 49 -> 23;
         case 50 -> 31;
         case 51 -> 51;
         case 52 -> 40;
         case 53 -> 32;
         case 54 -> 55;
         case 55 -> 21;
         case 56 -> 8;
         case 57 -> 11;
         case 58 -> 48;
         case 59 -> 10;
         case 60 -> 29;
         case 61 -> 15;
         case 62 -> 36;
         default -> 61;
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

      ib[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      gb[0] = "cz\u007f\u0017)";
      gb[1] = "jdpb";
      gb[2] = void.class;
      ib[2] = "java/lang/Void";
      gb[3] = "?A/T";
      gb[4] = "\u0011'Ji";
      gb[5] = "\u000e\u000b!?";
      gb[6] = long.class;
      ib[6] = "java/lang/Long";
      gb[7] = "CV%s";
      gb[8] = "Th\u0003\u0016";
      gb[9] = "\n\u000f\u0018W";
      gb[10] = float.class;
      ib[10] = "java/lang/Float";
      gb[11] = "\u0003\nn\n";
      gb[12] = int.class;
      ib[12] = "java/lang/Integer";
      gb[13] = "ueRG";
      gb[14] = "^\u001fS&u)+?X)dfJ1S\"`<>";
      gb[15] = "z{%r7V\u000f[.}&\u0019nU%v\"C\u001a";
      gb[16] = boolean.class;
      ib[16] = "java/lang/Boolean";
      gb[17] = "W\f_.";
      gb[18] = "\u000fX\u0015\u0012)\rzx\u001e\u001d8B\u001bv\u0015\u0016<\u0018o";
      gb[19] = "4Q\u0005@";
      gb[20] = "\u0019\u0002~\u0019-";
      gb[21] = "\u001f[\n\u0006";
      gb[22] = "\u001b\u0011R)";
      gb[23] = "yjd\u0010";
      gb[24] = "i>hB";
      gb[25] = "<\u0012MK:";
      gb[26] = "9YQ%";
      gb[27] = "\u0002hR";
      gb[28] = "=(7(";
      gb[29] = "Yoj\b";
      gb[30] = "\u0014VV3";
      gb[31] = "1\u0007\u0001 ";
      gb[32] = "U Gvi\u001a \u0000LyxUA\u000eGr|\u000f5";
      gb[33] = "\u0011#-";
      gb[34] = "\u0004*\u001cc\f\\\u000f%\r,mR\u0004.\tv";
      gb[35] = "[#\".1\u0014G~$v\\=8|d7?\u0017V`91g";
      gb[36] = "$/m]eI$~1\tX{\u001e%h\u0016!Np>5\u0001!%'9a\u00065\u001bp+oYX";
      gb[37] = "r\u0018%\u0006\u0017\u0014f\u0019o\u001eg1\u001e\u000bb[\t]&Vy\u000f\u0019l";
      gb[38] = "<I\u0001,qA;@\u0004d\u001ce\u0002\u000e\t0nOg\u0001\u001f6 =";
      gb[39] = "\u0006\u0003/b\u0019|RW+k~Mj\r-oB1\u0007\u0002xx\u0013\u000e";
      gb[40] = "#0\u001dSN4#aA\u0007s1\u00191\u0001V\u0019&tc\u0010\ts";
      gb[41] = "C~g\u000b|{C/;_Anysh\u0003zi\bs`\u000b3\u0017";
      gb[42] = "_ZT2z<@\\\u0016=\u0015M0K\u0015f~o\fT\u0013$q";
      gb[43] = "pj*\u001b\u0002.p;vO?=J`/PF)${rGFB ;#\u001e\u0000//n4O?";
      gb[44] = "!WG\u0015K*0S\u0005^w\u001fK\u0018\u0015\u0001\u000ehwV\u0018\u001d\u000fP";
      gb[45] = ":\u001aET2q:K\u0019\u0000\u000fV\u0000\u0010@\u001fvvn\u000b\u001d\bv\u001d9\fI\u000fb#n\u001eGP\u000f";
      gb[46] = "\u000fXh\u0001P\u0003\bQmI=\u00051\u001f`\u001dO\rT\u0010v\u001b\u0001\u007f\u000eLa\u0002O\u001a\u0001ZgL=@]M~\u0002XOKK0p\u0002\u0013\\R~\u0015\r\u0005Z\u001c\fID\u0010SM2\u001eV\u001e\f ";
      gb[47] = "!\u0017`1Qr!\u001fhx/GC\u001f6{Ob#\u0007=;M\u0003";
      gb[48] = "#7\u000f\u0019\f`#fSM1p\u00198\t\u001cKli$\u0001\u001cH\f";
      gb[49] = "m[IZ\\\u0011yZ\u0003B,\u0017\u0001\u001c\u000bWN\u0004?K\u0019Y\u0011i";
      gb[50] = "(8v\u0012\u001eG\"hkSxn\u00199iK\u0001\u0019%wdW\u0000!";
      gb[51] = "\u000eJ\u0011u^iZ\u001e\u0015|9`b\u0011A\u007fKi\u0007\u001eWy\u0005\u001b\u0004\u0016\u0013x@'\u0006I@l9\"\u001bAO\u007f\u0007u\tO\u0010\u0012";
      gb[52] = "\u0018\u0016&\u001bkv\u0018GzOV[\"F)O$hGI?Ij\u001a\u001d\u0015(P$\u007f\u0012\u0003.\u001eV#[\u0016'OhtI\u0018x\"";
      gb[53] = "\f\u0002H\nW)\fS\u0014^j56]DW\u0013}\n\u0013IK\u0012E";
      gb[54] = "^\u000fG\b;j\n[C\u0001\\B2R\u0002\u0000>u\f\u0005\u0010\u000ea\u0018";
      gb[55] = "\u001fH\u0007\u0011\u007f1\u0003@\u0007\u0012\u001f?\u0014-\u0004\u0007r3\rH\u000b\u0011t}\u007f";
      gb[56] = "okLpeo2p\u0018`T<\u0002z\u000f!:f:'\u0014u*";
      gb[57] = "L8\n&~lFh\u0017g\u0018@}9\u0015\u007fa2Aw\u0018c`\n";
      gb[58] = "\\\u00160?1W\u000e\u0007oU\u000e:\u000bUse D\n\u00105?O\u0003K\u0006n8qTY\b1U";
      gb[59] = "$cCs\u0003w$kK:}~FkB$@v\"3\u0018'B\u0006";
      gb[60] = "Ly-QA\u0006L(q\u0005|5v/7\u0007\u001e\u0007Hx%\tAj";
      gb[61] = "|5WV\u0003K|d\u000b\u0002>fFdL\u000bOJ:cE\u000e\u0007'y6Y\u001dLBv _S>\u0018*7F\u001d[\u0017<1\bo\u0007^)8YQPL'g4";
      gb[62] = "yh!~\u0001Vy9}*<SC8?xQB17);Q:|z}*DHsl>*<";
      gb[63] = "3uM\u0010\nk't\u0007\bzH_e\bLA\u007f>u\u0014\u0017@\u0013";
      gb[64] = "\u0005\u001a^a$\u000eQNZhC i\u001aRj~\f\rB\bi||V\u0012\u000ft1\u0019Y\u0004\t:C\u001fU\u0004\u0001k-\u0003\b\u0002Y\u0006'\u001b\u0018\u001e\u0003f?\u0010X\u001cbj'@\u000e\u0019\u0010>sD\u0007~";
      gb[65] = "\u001cF41\u001dA\u001a\u001e$%`0sM2'\u0019FO\u0003?;\u0018~J\u00042!\r@\u001d\u0016<~`";
      gb[66] = "5\u0015qL\u0006\u0010-\u0010%Ef\rTJt\u0011]\u0016%J|\u0019\u0014h";
      gb[67] = "C;W#:\u001eW:\u001d;J /*\u0012~!\t\u00135\u0014<.f";
      gb[68] = "/\\5&nw(U0n\u0003p\u0011\u001b=:qyt\u0014+<?\u000b";
      gb[69] = "^>/\b\t1^os\\4\u001eda#UMeX/.IL]Z)(@Y!] -\b4";
      gb[70] = "\u001d$wa+\n\r8,`G.4\u0007\u0012\u0017\u0010/>\u0014\u0015Z)\u0015Ma%;9\t\u0016`";
      gb[71] = "7k&\u00113Rm;)HT`\f7zRnTr5vBm910)B1\u0004jr(FT\u0002l;+K?X<4r,";
      gb[72] = "\nO\b#xp\nG\u0000j\u0006LhI\u0007r:>\u0005FRek\u0001";
      gb[73] = "b?:p\u0016lb729hS\u00001n%\u0017ri<m&\u0011\u001d9*d)\u0005#n8jvh";
      gb[74] = "-.\rkeZ-\u007fQ?XZ\u0017$\b !]y?U7!6.8\u000105\by*\u000foX";
      gb[75] = "\u001dm1x\fg\u001fjtp<z&lpoP:Knw*X";
      gb[76] = "n\u0001\\J]B(\u0010H\u0003&SSB\n\rHIn\u0019H\fL";
      gb[77] = "jY\u0007\u001drC~XM\u0005\u0002Q\u0006\u0018P\u0012pIc\u0017F\u0014>;";
      gb[78] = "7>L\u0006Y86{\n\\69\u000e;\u000fI\u0006)p:J\u000f\\";
      gb[79] = "{}Z\u0004S\u0003|t_L>:Eo\u0000\u001f\u0002@(`U\bS\u007f";
      gb[80] = "\u0010+\u0001\u0000[\bD\u007f\u0005\t<6|pQ\nN\b\u0019\u007fG\f\u0000z";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ib[var4], false, qC.class.getClassLoader());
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

      String var6 = ib[var4];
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
            var12 = f(2410985571427930L, 0L);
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

      String var6 = ib[var4];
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
            var23 = f(2410985571427930L, 0L);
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
            var23 = f(2410985571427930L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 224 && var8 != 'v' && var8 != 'S' && var8 != 202) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'C') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 205) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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
         throw new RuntimeException("a/qC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
