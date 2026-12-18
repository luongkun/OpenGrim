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

public class CFA {
   static final float l = 64.0F;
   private float[] T;
   private float[] W;
   private float[] h;
   private float[] x;
   private int b;
   private int[] r;
   private int[] O;
   private int[] K;
   private int S;
   private int a;
   private int Z;
   private long X;
   private static final long c = odd.qZ(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final long g;
   private static final Object[] i = new Object[17];
   private static final String[] j = new String[17];

   public CFA() {
      long var1 = c ^ 61056664074033L;
      super();
      this.T = new float[a<"q">(24088, 1455543884267512543L ^ var1)];
      this.W = new float[a<"q">(24088, 1455543884267512543L ^ var1)];
      this.h = new float[a<"q">(24088, 1455543884267512543L ^ var1)];
      this.x = new float[a<"q">(24088, 1455543884267512543L ^ var1)];
      this.r = new int[a<"q">(24088, 1455543884267512543L ^ var1)];
      this.O = new int[a<"q">(4949, 3853889950558629783L ^ var1)];
      this.K = new int[a<"q">(4949, 3853889950558629783L ^ var1)];
   }

   void Y(Object[] param1) {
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 3
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 2
      // 020: pop
      // 021: getstatic a/CFA.c J
      // 024: lload 4
      // 026: lxor
      // 027: lstore 4
      // 029: ldc2_w 8684495909828865244
      // 02c: lload 4
      // 02e: invokedynamic ¢ (JJ)I bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: aload 0
      // 034: bipush 1
      // 035: fload 2
      // 036: ldc 64.0
      // 038: fdiv
      // 039: f2d
      // 03a: invokestatic java/lang/Math.ceil (D)D
      // 03d: d2i
      // 03e: invokestatic java/lang/Math.max (II)I
      // 041: putfield a/CFA.a I
      // 044: istore 6
      // 046: aload 0
      // 047: bipush 1
      // 048: fload 3
      // 049: ldc 64.0
      // 04b: fdiv
      // 04c: f2d
      // 04d: invokestatic java/lang/Math.ceil (D)D
      // 050: d2i
      // 051: invokestatic java/lang/Math.max (II)I
      // 054: putfield a/CFA.Z I
      // 057: iload 6
      // 059: aload 0
      // 05a: getfield a/CFA.a I
      // 05d: aload 0
      // 05e: getfield a/CFA.Z I
      // 061: imul
      // 062: istore 7
      // 064: ifeq 0dc
      // 067: aload 0
      // 068: lload 4
      // 06a: lconst_1
      // 06b: lcmp
      // 06c: ifle 0d6
      // 06f: getfield a/CFA.r [I
      // 072: arraylength
      // 073: iload 7
      // 075: if_icmpge 0a6
      // 078: goto 086
      // 07b: ldc2_w 8684627085329015657
      // 07e: lload 4
      // 080: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 0
      // 087: iload 7
      // 089: bipush 2
      // 08a: aload 0
      // 08b: getfield a/CFA.r [I
      // 08e: arraylength
      // 08f: imul
      // 090: invokestatic java/lang/Math.max (II)I
      // 093: newarray 10
      // 095: putfield a/CFA.r [I
      // 098: goto 0a6
      // 09b: ldc2_w 8684627085329015657
      // 09e: lload 4
      // 0a0: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: getfield a/CFA.r [I
      // 0aa: bipush 0
      // 0ab: iload 7
      // 0ad: bipush -1
      // 0ae: invokestatic java/util/Arrays.fill ([IIII)V
      // 0b1: aload 0
      // 0b2: sipush 12866
      // 0b5: ldc2_w 4921713378646820397
      // 0b8: lload 4
      // 0ba: lxor
      // 0bb: invokedynamic q (IJ)I bsm=a/CFA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: putfield a/CFA.b I
      // 0c3: aload 0
      // 0c4: sipush 12866
      // 0c7: ldc2_w 4921713378646820397
      // 0ca: lload 4
      // 0cc: lxor
      // 0cd: invokedynamic q (IJ)I bsm=a/CFA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: putfield a/CFA.S I
      // 0d5: aload 0
      // 0d6: getstatic a/CFA.g J
      // 0d9: putfield a/CFA.X J
      // 0dc: ldc2_w 8684337228429303064
      // 0df: lload 4
      // 0e1: invokedynamic ¢ (JJ)Z bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: lload 4
      // 0e8: lconst_0
      // 0e9: lcmp
      // 0ea: iflt 0f5
      // 0ed: ifne 10d
      // 0f0: iinc 6 1
      // 0f3: iload 6
      // 0f5: ldc2_w 8683589344826395123
      // 0f8: lload 4
      // 0fa: invokedynamic ¢ (IJJ)V bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: goto 10d
      // 102: ldc2_w 8684627085329015657
      // 105: lload 4
      // 107: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: return
      // try (55 -> 65): 66 a/Pl
      // try (56 -> 80): 81 a/Pl
      // try (108 -> 121): 122 a/Pl
   }

   boolean q(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 8
      // 00c: dup
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 2
      // 016: dup
      // 017: bipush 5
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 4
      // 021: dup
      // 022: bipush 3
      // 023: aaload
      // 024: checkcast java/lang/Float
      // 027: invokevirtual java/lang/Float.floatValue ()F
      // 02a: fstore 3
      // 02b: dup
      // 02c: bipush 2
      // 02d: aaload
      // 02e: checkcast java/lang/Long
      // 031: invokevirtual java/lang/Long.longValue ()J
      // 034: lstore 6
      // 036: dup
      // 037: bipush 1
      // 038: aaload
      // 039: checkcast java/lang/Float
      // 03c: invokevirtual java/lang/Float.floatValue ()F
      // 03f: fstore 9
      // 041: pop
      // 042: getstatic a/CFA.c J
      // 045: lload 6
      // 047: lxor
      // 048: lstore 6
      // 04a: ldc2_w 7049915965495000732
      // 04d: lload 6
      // 04f: invokedynamic ¢ (JJ)I bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: istore 10
      // 056: aload 0
      // 057: getfield a/CFA.b I
      // 05a: dup
      // 05b: istore 19
      // 05d: iload 10
      // 05f: ifne 0b1
      // 062: ifle 092
      // 065: goto 073
      // 068: ldc2_w 7049971419396291130
      // 06b: lload 6
      // 06d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: iload 19
      // 075: sipush 18312
      // 078: ldc2_w 5629911182829447858
      // 07b: lload 6
      // 07d: lxor
      // 07e: invokedynamic q (IJ)I bsm=a/CFA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ixor
      // 084: istore 20
      // 086: iload 10
      // 088: lload 6
      // 08a: lconst_1
      // 08b: lcmp
      // 08c: iflt 342
      // 08f: ifeq 32e
      // 092: iload 19
      // 094: sipush 18513
      // 097: ldc2_w 9183672436157080940
      // 09a: lload 6
      // 09c: lxor
      // 09d: invokedynamic q (IJ)I bsm=a/CFA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ixor
      // 0a3: goto 0b1
      // 0a6: ldc2_w 7049971419396291130
      // 0a9: lload 6
      // 0ab: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: istore 20
      // 0b3: iload 10
      // 0b5: lload 6
      // 0b7: lconst_1
      // 0b8: lcmp
      // 0b9: iflt 342
      // 0bc: ifeq 32e
      // 0bf: aload 0
      // 0c0: getfield a/CFA.X J
      // 0c3: lload 4
      // 0c5: lcmp
      // 0c6: iload 10
      // 0c8: ifne 12b
      // 0cb: lconst_0
      // 0cc: lload 6
      // 0ce: lcmp
      // 0cf: ifge 12f
      // 0d2: goto 0e0
      // 0d5: ldc2_w 7049971419396291130
      // 0d8: lload 6
      // 0da: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: dup
      // 0e1: lload 6
      // 0e3: lconst_1
      // 0e4: lcmp
      // 0e5: iflt 11c
      // 0e8: istore 19
      // 0ea: iflt 10c
      // 0ed: iload 19
      // 0ef: sipush 32523
      // 0f2: ldc2_w 1825109068265542195
      // 0f5: lload 6
      // 0f7: lxor
      // 0f8: lconst_1
      // 0f9: lload 6
      // 0fb: lcmp
      // 0fc: ifge 33c
      // 0ff: invokedynamic q (IJ)I bsm=a/CFA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ixor
      // 105: istore 20
      // 107: iload 10
      // 109: ifeq 32e
      // 10c: iload 19
      // 10e: sipush 9671
      // 111: ldc2_w 8829999795727108344
      // 114: lload 6
      // 116: lxor
      // 117: invokedynamic q (IJ)I bsm=a/CFA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: ixor
      // 11d: goto 12b
      // 120: ldc2_w 7049971419396291130
      // 123: lload 6
      // 125: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: istore 20
      // 12d: iload 10
      // 12f: lconst_0
      // 130: lload 6
      // 132: lcmp
      // 133: ifge 342
      // 136: ifeq 32e
      // 139: bipush 1
      // 13a: ireturn
      // 13b: ldc2_w 7049971419396291130
      // 13e: lload 6
      // 140: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: aload 0
      // 147: fload 8
      // 149: bipush 1
      // 14a: anewarray 4
      // 14d: dup_x1
      // 14e: swap
      // 14f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 152: bipush 0
      // 153: swap
      // 154: aastore
      // 155: ldc2_w 7050377166469172739
      // 158: lload 6
      // 15a: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: istore 11
      // 161: aload 0
      // 162: fload 3
      // 163: bipush 1
      // 164: anewarray 4
      // 167: dup_x1
      // 168: swap
      // 169: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 16c: bipush 0
      // 16d: swap
      // 16e: aastore
      // 16f: ldc2_w 7050377166469172739
      // 172: lload 6
      // 174: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: istore 12
      // 17b: aload 0
      // 17c: fload 9
      // 17e: bipush 1
      // 17f: anewarray 4
      // 182: dup_x1
      // 183: swap
      // 184: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 187: bipush 0
      // 188: swap
      // 189: aastore
      // 18a: ldc2_w 7049836636997777979
      // 18d: lload 6
      // 18f: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: istore 13
      // 196: aload 0
      // 197: fload 2
      // 198: bipush 1
      // 199: anewarray 4
      // 19c: dup_x1
      // 19d: swap
      // 19e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1a1: bipush 0
      // 1a2: swap
      // 1a3: aastore
      // 1a4: ldc2_w 7049836636997777979
      // 1a7: lload 6
      // 1a9: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: istore 14
      // 1b0: iload 13
      // 1b2: istore 15
      // 1b4: iload 15
      // 1b6: iload 14
      // 1b8: if_icmpgt 32c
      // 1bb: iload 11
      // 1bd: iload 10
      // 1bf: ifne 32d
      // 1c2: istore 16
      // 1c4: iload 16
      // 1c6: iload 12
      // 1c8: if_icmpgt 31d
      // 1cb: iload 10
      // 1cd: lconst_1
      // 1ce: lload 6
      // 1d0: lcmp
      // 1d1: ifge 329
      // 1d4: ifne 327
      // 1d7: aload 0
      // 1d8: getfield a/CFA.r [I
      // 1db: iload 15
      // 1dd: aload 0
      // 1de: getfield a/CFA.a I
      // 1e1: imul
      // 1e2: iload 16
      // 1e4: iadd
      // 1e5: iaload
      // 1e6: istore 17
      // 1e8: iload 17
      // 1ea: iflt 30e
      // 1ed: iload 10
      // 1ef: lconst_1
      // 1f0: lload 6
      // 1f2: lcmp
      // 1f3: ifge 31a
      // 1f6: ifne 318
      // 1f9: aload 0
      // 1fa: iload 10
      // 1fc: ifne 23c
      // 1ff: goto 20d
      // 202: ldc2_w 7049971419396291130
      // 205: lload 6
      // 207: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: athrow
      // 20d: getfield a/CFA.X J
      // 210: lload 4
      // 212: lcmp
      // 213: iflt 231
      // 216: goto 224
      // 219: ldc2_w 7049971419396291130
      // 21c: lload 6
      // 21e: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: athrow
      // 224: bipush 1
      // 225: ireturn
      // 226: ldc2_w 7049971419396291130
      // 229: lload 6
      // 22b: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: athrow
      // 231: aload 0
      // 232: dup
      // 233: getfield a/CFA.X J
      // 236: lconst_1
      // 237: ladd
      // 238: putfield a/CFA.X J
      // 23b: aload 0
      // 23c: getfield a/CFA.O [I
      // 23f: iload 17
      // 241: iaload
      // 242: istore 18
      // 244: iload 10
      // 246: lload 6
      // 248: lconst_0
      // 249: lcmp
      // 24a: iflt 30b
      // 24d: ifne 309
      // 250: fload 8
      // 252: aload 0
      // 253: getfield a/CFA.h [F
      // 256: iload 18
      // 258: faload
      // 259: fcmpg
      // 25a: ifge 300
      // 25d: goto 26b
      // 260: ldc2_w 7049971419396291130
      // 263: lload 6
      // 265: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: athrow
      // 26b: aload 0
      // 26c: iload 10
      // 26e: ifne 301
      // 271: goto 27f
      // 274: ldc2_w 7049971419396291130
      // 277: lload 6
      // 279: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: athrow
      // 27f: getfield a/CFA.T [F
      // 282: iload 18
      // 284: faload
      // 285: fload 3
      // 286: fcmpg
      // 287: ifge 300
      // 28a: goto 298
      // 28d: ldc2_w 7049971419396291130
      // 290: lload 6
      // 292: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: athrow
      // 298: fload 9
      // 29a: aload 0
      // 29b: getfield a/CFA.x [F
      // 29e: iload 18
      // 2a0: faload
      // 2a1: fcmpg
      // 2a2: iload 10
      // 2a4: ifne 307
      // 2a7: goto 2b5
      // 2aa: ldc2_w 7049971419396291130
      // 2ad: lload 6
      // 2af: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: athrow
      // 2b5: ifge 300
      // 2b8: goto 2c6
      // 2bb: ldc2_w 7049971419396291130
      // 2be: lload 6
      // 2c0: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: athrow
      // 2c6: aload 0
      // 2c7: iload 10
      // 2c9: ifne 301
      // 2cc: goto 2da
      // 2cf: ldc2_w 7049971419396291130
      // 2d2: lload 6
      // 2d4: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: athrow
      // 2da: getfield a/CFA.W [F
      // 2dd: iload 18
      // 2df: faload
      // 2e0: fload 2
      // 2e1: fcmpg
      // 2e2: ifge 300
      // 2e5: goto 2f3
      // 2e8: ldc2_w 7049971419396291130
      // 2eb: lload 6
      // 2ed: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: athrow
      // 2f3: bipush 1
      // 2f4: ireturn
      // 2f5: ldc2_w 7049971419396291130
      // 2f8: lload 6
      // 2fa: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: athrow
      // 300: aload 0
      // 301: getfield a/CFA.K [I
      // 304: iload 17
      // 306: iaload
      // 307: istore 17
      // 309: iload 10
      // 30b: ifeq 1e8
      // 30e: lconst_1
      // 30f: lload 6
      // 311: lcmp
      // 312: ifge 1ed
      // 315: iinc 16 1
      // 318: iload 10
      // 31a: ifeq 1c4
      // 31d: lconst_0
      // 31e: lload 6
      // 320: lcmp
      // 321: ifge 327
      // 324: iinc 15 1
      // 327: iload 10
      // 329: ifeq 1b4
      // 32c: bipush 0
      // 32d: ireturn
      // 32e: iload 20
      // 330: iload 19
      // 332: ixor
      // 333: sipush 32523
      // 336: ldc2_w 1825109068265542195
      // 339: lload 6
      // 33b: lxor
      // 33c: invokedynamic q (IJ)I bsm=a/CFA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: ixor
      // 342: tableswitch 30 0 3 -521 -508 -508 -643
      // 360: aconst_null
      // 361: athrow
      // try (50 -> 53): 54 a/Pl
      // try (66 -> 79): 80 a/Pl
      // try (85 -> 97): 102 a/Pl
      // try (125 -> 134): 135 a/Pl
      // try (140 -> 148): 148 a/Pl
      // try (238 -> 247): 248 a/Pl
      // try (244 -> 256): 257 a/Pl
      // try (252 -> 263): 263 a/Pl
      // try (278 -> 291): 292 a/Pl
      // try (284 -> 299): 300 a/Pl
      // try (296 -> 310): 311 a/Pl
      // try (304 -> 323): 324 a/Pl
      // try (315 -> 329): 330 a/Pl
      // try (328 -> 337): 338 a/Pl
      // try (334 -> 348): 349 a/Pl
      // try (342 -> 355): 355 a/Pl
   }

   void R(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 6
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 2
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 7
      // 021: dup
      // 022: bipush 4
      // 023: aaload
      // 024: checkcast java/lang/Float
      // 027: invokevirtual java/lang/Float.floatValue ()F
      // 02a: fstore 5
      // 02c: dup
      // 02d: bipush 0
      // 02e: aaload
      // 02f: checkcast java/lang/Long
      // 032: invokevirtual java/lang/Long.longValue ()J
      // 035: lstore 3
      // 036: pop
      // 037: getstatic a/CFA.c J
      // 03a: lload 3
      // 03b: lxor
      // 03c: lstore 3
      // 03d: ldc2_w 8391055389169101625
      // 040: lload 3
      // 041: invokedynamic ¢ (JJ)I bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: istore 8
      // 048: aload 0
      // 049: iload 8
      // 04b: ifne 0b8
      // 04e: getfield a/CFA.b I
      // 051: aload 0
      // 052: getfield a/CFA.T [F
      // 055: arraylength
      // 056: if_icmpne 0b7
      // 059: goto 066
      // 05c: ldc2_w 8391286906669215647
      // 05f: lload 3
      // 060: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 0
      // 067: aload 0
      // 068: getfield a/CFA.T [F
      // 06b: bipush 2
      // 06c: aload 0
      // 06d: getfield a/CFA.b I
      // 070: imul
      // 071: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 074: putfield a/CFA.T [F
      // 077: aload 0
      // 078: aload 0
      // 079: getfield a/CFA.W [F
      // 07c: bipush 2
      // 07d: aload 0
      // 07e: getfield a/CFA.b I
      // 081: imul
      // 082: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 085: putfield a/CFA.W [F
      // 088: aload 0
      // 089: aload 0
      // 08a: getfield a/CFA.h [F
      // 08d: bipush 2
      // 08e: aload 0
      // 08f: getfield a/CFA.b I
      // 092: imul
      // 093: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 096: putfield a/CFA.h [F
      // 099: aload 0
      // 09a: aload 0
      // 09b: getfield a/CFA.x [F
      // 09e: bipush 2
      // 09f: aload 0
      // 0a0: getfield a/CFA.b I
      // 0a3: imul
      // 0a4: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 0a7: putfield a/CFA.x [F
      // 0aa: goto 0b7
      // 0ad: ldc2_w 8391286906669215647
      // 0b0: lload 3
      // 0b1: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: dup
      // 0b9: getfield a/CFA.b I
      // 0bc: dup_x1
      // 0bd: bipush 1
      // 0be: iadd
      // 0bf: putfield a/CFA.b I
      // 0c2: istore 9
      // 0c4: aload 0
      // 0c5: getfield a/CFA.T [F
      // 0c8: iload 9
      // 0ca: fload 2
      // 0cb: fastore
      // 0cc: aload 0
      // 0cd: getfield a/CFA.W [F
      // 0d0: iload 9
      // 0d2: fload 7
      // 0d4: fastore
      // 0d5: aload 0
      // 0d6: getfield a/CFA.h [F
      // 0d9: iload 9
      // 0db: fload 6
      // 0dd: fastore
      // 0de: aload 0
      // 0df: getfield a/CFA.x [F
      // 0e2: iload 9
      // 0e4: fload 5
      // 0e6: fastore
      // 0e7: aload 0
      // 0e8: fload 7
      // 0ea: bipush 1
      // 0eb: anewarray 4
      // 0ee: dup_x1
      // 0ef: swap
      // 0f0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f3: bipush 0
      // 0f4: swap
      // 0f5: aastore
      // 0f6: ldc2_w 8391152016930074526
      // 0f9: lload 3
      // 0fa: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: istore 10
      // 101: iload 10
      // 103: aload 0
      // 104: fload 5
      // 106: bipush 1
      // 107: anewarray 4
      // 10a: dup_x1
      // 10b: swap
      // 10c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 10f: bipush 0
      // 110: swap
      // 111: aastore
      // 112: ldc2_w 8391152016930074526
      // 115: lload 3
      // 116: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: if_icmpgt 207
      // 11e: aload 0
      // 11f: fload 2
      // 120: bipush 1
      // 121: anewarray 4
      // 124: dup_x1
      // 125: swap
      // 126: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 129: bipush 0
      // 12a: swap
      // 12b: aastore
      // 12c: ldc2_w 8390955910080076710
      // 12f: lload 3
      // 130: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: istore 11
      // 137: iload 11
      // 139: aload 0
      // 13a: fload 6
      // 13c: bipush 1
      // 13d: anewarray 4
      // 140: dup_x1
      // 141: swap
      // 142: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 145: bipush 0
      // 146: swap
      // 147: aastore
      // 148: ldc2_w 8390955910080076710
      // 14b: lload 3
      // 14c: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: if_icmpgt 1f9
      // 154: aload 0
      // 155: iload 8
      // 157: ifne 11f
      // 15a: lload 3
      // 15b: lconst_1
      // 15c: lcmp
      // 15d: iflt 11f
      // 160: getfield a/CFA.S I
      // 163: iload 8
      // 165: lload 3
      // 166: lconst_1
      // 167: lcmp
      // 168: ifle 179
      // 16b: ifne 1c2
      // 16e: aload 0
      // 16f: lconst_1
      // 170: lload 3
      // 171: lcmp
      // 172: ifge 1bb
      // 175: getfield a/CFA.O [I
      // 178: arraylength
      // 179: if_icmpne 1b8
      // 17c: goto 189
      // 17f: ldc2_w 8391286906669215647
      // 182: lload 3
      // 183: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: aload 0
      // 18a: aload 0
      // 18b: getfield a/CFA.O [I
      // 18e: bipush 2
      // 18f: aload 0
      // 190: getfield a/CFA.S I
      // 193: imul
      // 194: invokestatic java/util/Arrays.copyOf ([II)[I
      // 197: putfield a/CFA.O [I
      // 19a: aload 0
      // 19b: aload 0
      // 19c: getfield a/CFA.K [I
      // 19f: bipush 2
      // 1a0: aload 0
      // 1a1: getfield a/CFA.S I
      // 1a4: imul
      // 1a5: invokestatic java/util/Arrays.copyOf ([II)[I
      // 1a8: putfield a/CFA.K [I
      // 1ab: goto 1b8
      // 1ae: ldc2_w 8391286906669215647
      // 1b1: lload 3
      // 1b2: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: iload 10
      // 1ba: aload 0
      // 1bb: getfield a/CFA.a I
      // 1be: imul
      // 1bf: iload 11
      // 1c1: iadd
      // 1c2: istore 12
      // 1c4: iload 8
      // 1c6: aload 0
      // 1c7: getfield a/CFA.O [I
      // 1ca: aload 0
      // 1cb: getfield a/CFA.S I
      // 1ce: iload 9
      // 1d0: iastore
      // 1d1: aload 0
      // 1d2: getfield a/CFA.K [I
      // 1d5: aload 0
      // 1d6: getfield a/CFA.S I
      // 1d9: aload 0
      // 1da: getfield a/CFA.r [I
      // 1dd: iload 12
      // 1df: iaload
      // 1e0: iastore
      // 1e1: aload 0
      // 1e2: getfield a/CFA.r [I
      // 1e5: iload 12
      // 1e7: aload 0
      // 1e8: dup
      // 1e9: getfield a/CFA.S I
      // 1ec: dup_x1
      // 1ed: bipush 1
      // 1ee: iadd
      // 1ef: putfield a/CFA.S I
      // 1f2: iastore
      // 1f3: iinc 11 1
      // 1f6: ifeq 137
      // 1f9: lload 3
      // 1fa: lconst_1
      // 1fb: lcmp
      // 1fc: ifle 137
      // 1ff: iinc 10 1
      // 202: iload 8
      // 204: ifeq 101
      // 207: return
      // try (40 -> 48): 49 a/Pl
      // try (43 -> 89): 90 a/Pl
      // try (183 -> 202): 203 a/Pl
      // try (194 -> 225): 226 a/Pl
   }

   private int e(Object[] var1) {
      float var2 = (Float)var1[0];
      return Math.clamp((int)Math.floor(var2 / 64.0F), 0, this.a - 1);
   }

   private int d(Object[] var1) {
      float var2 = (Float)var1[0];
      return Math.clamp((int)Math.floor(var2 / 64.0F), 0, this.Z - 1);
   }

   static {
      a();
      long var5 = c ^ 60241672538416L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[7];
      int var10 = 0;
      String var11 = "$ãº\u0098úÇïðê×è-§ä©}Ém\u0017\u000bé)ù#³\u000eñ\f\u001e_\u009dÛ\u0084\u0003ò»Æ\tq\u0004";
      int var12 = "$ãº\u0098úÇïðê×è-§ä©}Ém\u0017\u000bé)ù#³\u000eñ\f\u001e_\u009dÛ\u0084\u0003ò»Æ\tq\u0004".length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var19 = var13;
         var10001 = var10++;
         long var24 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var15 = var24;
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
            long var31 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var31;
                  if (var9 >= var12) {
                     d = var13;
                     e = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 6872542294049780640L;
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
                     long var27 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var23 = -1;
                     g = var27;
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "há;wL\u0092FW\u0016õ\u0006p\u009eÚe¦";
                  var12 = "há;wL\u0092FW\u0016õ\u0006p\u009eÚe¦".length();
                  var9 = 0;
            }

            byte var22 = var9;
            var9 += 8;
            var14 = var11.substring(var22, var9).getBytes("ISO-8859-1");
            var19 = var13;
            var10001 = var10++;
            var24 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var28 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19691;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CFA", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/CFA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 44;
         case 1 -> 28;
         case 2 -> 5;
         case 3 -> 46;
         case 4 -> 19;
         case 5 -> 58;
         case 6 -> 26;
         case 7 -> 30;
         case 8 -> 47;
         case 9 -> 54;
         case 10 -> 35;
         case 11 -> 33;
         case 12 -> 11;
         case 13 -> 51;
         case 14 -> 36;
         case 15 -> 13;
         case 16 -> 4;
         case 17 -> 56;
         case 18 -> 37;
         case 19 -> 2;
         case 20 -> 14;
         case 21 -> 40;
         case 22 -> 38;
         case 23 -> 0;
         case 24 -> 32;
         case 25 -> 43;
         case 26 -> 50;
         case 27 -> 29;
         case 28 -> 25;
         case 29 -> 10;
         case 30 -> 63;
         case 31 -> 27;
         case 32 -> 53;
         case 33 -> 15;
         case 34 -> 7;
         case 35 -> 61;
         case 36 -> 39;
         case 37 -> 23;
         case 38 -> 17;
         case 39 -> 18;
         case 40 -> 55;
         case 41 -> 42;
         case 42 -> 52;
         case 43 -> 6;
         case 44 -> 12;
         case 45 -> 45;
         case 46 -> 60;
         case 47 -> 8;
         case 48 -> 31;
         case 49 -> 20;
         case 50 -> 48;
         case 51 -> 22;
         case 52 -> 3;
         case 53 -> 57;
         case 54 -> 59;
         case 55 -> 21;
         case 56 -> 24;
         case 57 -> 41;
         case 58 -> 1;
         case 59 -> 16;
         case 60 -> 49;
         case 61 -> 34;
         case 62 -> 62;
         default -> 9;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "/ZW\u000b'";
      i[1] = "|#!<9^\t\u0003*3(\u0011h\r!8,K\u001c";
      i[2] = int.class;
      j[2] = "java/lang/Integer";
      i[3] = ".\"FQYT[\u0002M^H\u001b:\fFULAN";
      i[4] = "\u000bL\u0006'";
      i[5] = "BN\u0002F";
      i[6] = "\\/\u0016Q";
      i[7] = boolean.class;
      j[7] = "java/lang/Boolean";
      i[8] = void.class;
      j[8] = "java/lang/Void";
      i[9] = "VZ;5\u0013S]U*zr]V^. ";
      i[10] = "'6\u0010)Lt}*Pk1M\u001be];Lxx\"\u001e7C\u0004";
      i[11] = "8-V\u0018*/?1\u0014\";]e#CG=?`rFBVd<,F\u00187?80K\"";
      i[12] = ">\u000bl0m*9\u0017.\n}Xc\u0005yoz:fT|j\u0011a:\n|0p:>\u0016q\n";
      i[13] = "\u0001\\^t7sZXI3\u000ep;\u001aDhd#ZA@ti\u0019";
      i[14] = "M:/NT\"J&mtAP\u0011$-KDnAeh\u001d(kT\"j\u0018\u0016;\u0015g<t";
      i[15] = "1\u000b>Z)(j\u000f)\u001d\u0010\"\u000bM$Fzxj\u0016 ZwB";
      i[16] = "_`\u0000<\u001d]\u0004d\u0017{$}e&\u001a N\r\u0004}\u001e<C7['\u001c0\u0018N\fz\u001b3$";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, CFA.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(658771726512871L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = j[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(658771726512871L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(658771726512871L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'V' && var8 != 'L' && var8 != 'T' && var8 != 'j') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 162) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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
         throw new RuntimeException("a/CFA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
