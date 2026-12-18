package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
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

public class sC {
   static final int N;
   static final int j;
   private static final int B;
   private double[] R;
   private double[] i;
   private float[] Z;
   private double[] d;
   private int K;
   private static final long a = odd.ZO(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] k = new Object[41];
   private static final String[] l = new String[41];

   public sC() {
      long var1 = a ^ 18577928428294L;
      super();
      this.R = new double[b<"l">(25287, 8187715184148289483L ^ var1)];
      this.i = new double[b<"l">(8266, 2247134048942118215L ^ var1)];
      this.Z = new float[b<"l">(8266, 2247134048942118215L ^ var1)];
      this.d = new double[b<"l">(24284, 7418042044707580889L ^ var1)];
   }

   public int X() {
      return this.K;
   }

   public void f() {
      long var1 = a ^ 41116077717109L;
      this.K = b<"l">(17218, 3917051614318287666L ^ var1);
   }

   int w(Object[] param1) {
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
      // 0c: getstatic a/sC.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 40389572188056
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w -5631803265451545466
      // 1e: lload 2
      // 1f: invokedynamic ¤ (JJ)[La/AY; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 6
      // 26: aload 0
      // 27: aload 6
      // 29: ifnonnull 6b
      // 2c: getfield a/sC.K I
      // 2f: aload 0
      // 30: getfield a/sC.d [D
      // 33: arraylength
      // 34: if_icmpne 6a
      // 37: goto 44
      // 3a: ldc2_w -5631968483886110466
      // 3d: lload 2
      // 3e: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: aload 0
      // 45: lload 4
      // 47: bipush 1
      // 48: anewarray 4
      // 4b: dup_x2
      // 4c: dup_x2
      // 4d: pop
      // 4e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 51: bipush 0
      // 52: swap
      // 53: aastore
      // 54: ldc2_w -5632470862699428685
      // 57: lload 2
      // 58: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: goto 6a
      // 60: ldc2_w -5631968483886110466
      // 63: lload 2
      // 64: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 0
      // 6b: getfield a/sC.K I
      // 6e: ireturn
      // try (22 -> 30): 31 a/Pl
      // try (25 -> 49): 50 a/Pl
   }

   void s(Object[] var1) {
      long var2 = (Long)var1[1];
      int var4 = (Integer)var1[0];
      var2 = a ^ var2;
      c<"E">((Cut)var1[2], this.R, var4 * b<"l">(32641, 5989223385254886589L ^ var2), -2604840579551091527L, var2);
   }

   void r(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 5
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 10
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 4
      // 017: dup
      // 018: bipush 3
      // 019: aaload
      // 01a: checkcast java/lang/Long
      // 01d: invokevirtual java/lang/Long.longValue ()J
      // 020: lstore 6
      // 022: dup
      // 023: bipush 0
      // 024: aaload
      // 025: checkcast java/lang/Integer
      // 028: invokevirtual java/lang/Integer.intValue ()I
      // 02b: istore 3
      // 02c: dup
      // 02d: bipush 1
      // 02e: aaload
      // 02f: checkcast a/CJ5
      // 032: astore 2
      // 033: dup
      // 034: bipush 4
      // 035: aaload
      // 036: checkcast java/lang/Double
      // 039: invokevirtual java/lang/Double.doubleValue ()D
      // 03c: dstore 8
      // 03e: pop
      // 03f: getstatic a/sC.a J
      // 042: lload 6
      // 044: lxor
      // 045: lstore 6
      // 047: iload 3
      // 048: sipush 32641
      // 04b: ldc2_w 5989110747390613894
      // 04e: lload 6
      // 050: lxor
      // 051: invokedynamic l (IJ)I bsm=a/sC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: imul
      // 057: istore 13
      // 059: aload 0
      // 05a: getfield a/sC.R [D
      // 05d: iload 13
      // 05f: aload 2
      // 060: ldc2_w -4691848839981347812
      // 063: lload 6
      // 065: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: dastore
      // 06b: ldc2_w -4689137055228877891
      // 06e: lload 6
      // 070: invokedynamic ¤ (JJ)[La/AY; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: aload 0
      // 076: getfield a/sC.R [D
      // 079: iload 13
      // 07b: bipush 1
      // 07c: iadd
      // 07d: aload 2
      // 07e: ldc2_w -4691780398659407581
      // 081: lload 6
      // 083: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: dastore
      // 089: aload 0
      // 08a: getfield a/sC.R [D
      // 08d: iload 13
      // 08f: bipush 2
      // 090: iadd
      // 091: aload 2
      // 092: ldc2_w -4692461836203073604
      // 095: lload 6
      // 097: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: dastore
      // 09d: aload 0
      // 09e: getfield a/sC.R [D
      // 0a1: iload 13
      // 0a3: bipush 3
      // 0a4: iadd
      // 0a5: dload 4
      // 0a7: dastore
      // 0a8: aload 0
      // 0a9: getfield a/sC.R [D
      // 0ac: iload 13
      // 0ae: bipush 4
      // 0af: iadd
      // 0b0: aload 2
      // 0b1: ldc2_w -4692168257219891369
      // 0b4: lload 6
      // 0b6: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: dastore
      // 0bc: aload 0
      // 0bd: getfield a/sC.R [D
      // 0c0: iload 13
      // 0c2: bipush 5
      // 0c3: iadd
      // 0c4: aload 2
      // 0c5: ldc2_w -4688999285237093467
      // 0c8: lload 6
      // 0ca: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: dastore
      // 0d0: aload 0
      // 0d1: getfield a/sC.R [D
      // 0d4: iload 13
      // 0d6: sipush 980
      // 0d9: ldc2_w 6724380914706245073
      // 0dc: lload 6
      // 0de: lxor
      // 0df: invokedynamic l (IJ)I bsm=a/sC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: iadd
      // 0e5: aload 2
      // 0e6: ldc2_w -4692243294332127173
      // 0e9: lload 6
      // 0eb: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: dastore
      // 0f1: aload 0
      // 0f2: getfield a/sC.R [D
      // 0f5: iload 13
      // 0f7: sipush 2395
      // 0fa: ldc2_w 2932538340658147167
      // 0fd: lload 6
      // 0ff: lxor
      // 100: invokedynamic l (IJ)I bsm=a/sC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: iadd
      // 106: dload 8
      // 108: dastore
      // 109: aload 0
      // 10a: getfield a/sC.R [D
      // 10d: iload 13
      // 10f: sipush 27000
      // 112: ldc2_w 7336005234521739134
      // 115: lload 6
      // 117: lxor
      // 118: invokedynamic l (IJ)I bsm=a/sC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: iadd
      // 11e: aload 2
      // 11f: ldc2_w -4692499197362131557
      // 122: lload 6
      // 124: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: dastore
      // 12a: aload 0
      // 12b: getfield a/sC.R [D
      // 12e: iload 13
      // 130: sipush 5994
      // 133: ldc2_w 4158989088660943207
      // 136: lload 6
      // 138: lxor
      // 139: invokedynamic l (IJ)I bsm=a/sC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: iadd
      // 13f: aload 2
      // 140: ldc2_w -4689064767142311545
      // 143: lload 6
      // 145: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: dastore
      // 14b: astore 12
      // 14d: aload 0
      // 14e: getfield a/sC.R [D
      // 151: iload 13
      // 153: sipush 32586
      // 156: ldc2_w 8498270840126478657
      // 159: lload 6
      // 15b: lxor
      // 15c: invokedynamic l (IJ)I bsm=a/sC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: iadd
      // 162: aload 2
      // 163: ldc2_w -4692288792682799498
      // 166: lload 6
      // 168: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: dastore
      // 16e: aload 0
      // 16f: getfield a/sC.R [D
      // 172: iload 13
      // 174: sipush 11470
      // 177: ldc2_w 7718416014126697153
      // 17a: lload 6
      // 17c: lxor
      // 17d: invokedynamic l (IJ)I bsm=a/sC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: iadd
      // 183: dload 10
      // 185: dastore
      // 186: aload 12
      // 188: ifnull 1c0
      // 18b: ldc2_w -4691672598343254919
      // 18e: lload 6
      // 190: invokedynamic ¤ (JJ)Z bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: ifeq 1b5
      // 198: goto 1a6
      // 19b: ldc2_w -4689306088467339323
      // 19e: lload 6
      // 1a0: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: bipush 0
      // 1a7: goto 1b6
      // 1aa: ldc2_w -4689306088467339323
      // 1ad: lload 6
      // 1af: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: bipush 1
      // 1b6: ldc2_w -4692596000944653732
      // 1b9: lload 6
      // 1bb: invokedynamic ¤ (ZJJ)V bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: return
      // try (161 -> 192): 193 a/Pl
      // try (188 -> 199): 199 a/Pl
   }

   void e(Object[] param1) {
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
      // 004: checkcast a/CFo
      // 007: astore 3
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast a/od
      // 00e: astore 2
      // 00f: dup
      // 010: bipush 0
      // 011: aaload
      // 012: checkcast java/lang/Long
      // 015: invokevirtual java/lang/Long.longValue ()J
      // 018: lstore 6
      // 01a: dup
      // 01b: bipush 3
      // 01c: aaload
      // 01d: checkcast java/lang/Double
      // 020: invokevirtual java/lang/Double.doubleValue ()D
      // 023: dstore 4
      // 025: pop
      // 026: getstatic a/sC.a J
      // 029: lload 6
      // 02b: lxor
      // 02c: lstore 6
      // 02e: ldc2_w 3672074512721751972
      // 031: lload 6
      // 033: invokedynamic ¤ (JJ)[La/AY; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: astore 8
      // 03a: getstatic a/sC.V Z
      // 03d: aload 8
      // 03f: ifnonnull 0cb
      // 042: ifne 0c0
      // 045: goto 053
      // 048: ldc2_w 3671909328046943196
      // 04b: lload 6
      // 04d: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: aload 0
      // 054: aload 8
      // 056: ifnonnull 0c1
      // 059: goto 067
      // 05c: ldc2_w 3671909328046943196
      // 05f: lload 6
      // 061: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: getfield a/sC.K I
      // 06a: aload 0
      // 06b: getfield a/sC.d [D
      // 06e: arraylength
      // 06f: if_icmplt 0c0
      // 072: goto 080
      // 075: ldc2_w 3671909328046943196
      // 078: lload 6
      // 07a: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: new java/lang/AssertionError
      // 083: dup
      // 084: aload 0
      // 085: getfield a/sC.K I
      // 088: aload 0
      // 089: getfield a/sC.d [D
      // 08c: arraylength
      // 08d: sipush 23018
      // 090: ldc2_w 5218302257777051963
      // 093: lload 6
      // 095: lxor
      // 096: invokedynamic h (IJ)Ljava/lang/String; bsm=a/sC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: dup_x2
      // 09c: pop
      // 09d: sipush 3260
      // 0a0: ldc2_w 6019334214740597868
      // 0a3: lload 6
      // 0a5: lxor
      // 0a6: invokedynamic h (IJ)Ljava/lang/String; bsm=a/sC.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: swap
      // 0ac: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 0b1: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 0b4: athrow
      // 0b5: ldc2_w 3671909328046943196
      // 0b8: lload 6
      // 0ba: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: aload 0
      // 0c1: dup
      // 0c2: getfield a/sC.K I
      // 0c5: dup_x1
      // 0c6: bipush 1
      // 0c7: iadd
      // 0c8: putfield a/sC.K I
      // 0cb: istore 9
      // 0cd: iload 9
      // 0cf: bipush 4
      // 0d0: imul
      // 0d1: istore 10
      // 0d3: aload 0
      // 0d4: getfield a/sC.i [D
      // 0d7: iload 10
      // 0d9: aload 2
      // 0da: ldc2_w 3671934986464820884
      // 0dd: lload 6
      // 0df: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: dastore
      // 0e5: aload 0
      // 0e6: getfield a/sC.i [D
      // 0e9: iload 10
      // 0eb: bipush 1
      // 0ec: iadd
      // 0ed: aload 2
      // 0ee: ldc2_w 3673401367932670115
      // 0f1: lload 6
      // 0f3: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: dastore
      // 0f9: aload 0
      // 0fa: getfield a/sC.i [D
      // 0fd: iload 10
      // 0ff: bipush 2
      // 100: iadd
      // 101: aload 2
      // 102: ldc2_w 3671753844017820439
      // 105: lload 6
      // 107: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: dastore
      // 10d: aload 0
      // 10e: getfield a/sC.i [D
      // 111: iload 10
      // 113: bipush 3
      // 114: iadd
      // 115: aload 2
      // 116: ldc2_w 3673619857360846027
      // 119: lload 6
      // 11b: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: dastore
      // 121: aload 0
      // 122: getfield a/sC.Z [F
      // 125: iload 10
      // 127: aload 3
      // 128: ldc2_w 3672814314902480998
      // 12b: lload 6
      // 12d: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: d2f
      // 133: fastore
      // 134: aload 0
      // 135: getfield a/sC.Z [F
      // 138: iload 10
      // 13a: bipush 1
      // 13b: iadd
      // 13c: aload 3
      // 13d: ldc2_w 3672026626978453682
      // 140: lload 6
      // 142: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: d2f
      // 148: fastore
      // 149: aload 0
      // 14a: getfield a/sC.Z [F
      // 14d: iload 10
      // 14f: bipush 2
      // 150: iadd
      // 151: aload 3
      // 152: ldc2_w 3672995656984552713
      // 155: lload 6
      // 157: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: d2f
      // 15d: fastore
      // 15e: aload 0
      // 15f: getfield a/sC.Z [F
      // 162: iload 10
      // 164: bipush 3
      // 165: iadd
      // 166: aload 3
      // 167: ldc2_w 3673690855072822518
      // 16a: lload 6
      // 16c: invokedynamic E (Ljava/lang/Object;JJ)D bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: d2f
      // 172: fastore
      // 173: aload 0
      // 174: getfield a/sC.d [D
      // 177: iload 9
      // 179: dload 4
      // 17b: dastore
      // 17c: return
      // try (32 -> 36): 37 a/Pl
      // try (35 -> 44): 45 a/Pl
      // try (41 -> 54): 55 a/Pl
      // try (49 -> 82): 82 a/Pl
   }

   double M(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: dup
      // 17: bipush 1
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 5
      // 21: pop
      // 22: getstatic a/sC.a J
      // 25: lload 2
      // 26: lxor
      // 27: lstore 2
      // 28: lload 2
      // 29: dup2
      // 2a: ldc2_w 3901352671461
      // 2d: lxor
      // 2e: lstore 6
      // 30: pop2
      // 31: ldc2_w 8262041458140049401
      // 34: lload 2
      // 35: invokedynamic ¤ (JJ)[La/AY; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 8
      // 3c: getstatic a/sC.V Z
      // 3f: aload 8
      // 41: ifnonnull 96
      // 44: ifne ad
      // 47: goto 54
      // 4a: ldc2_w 8261924617612503937
      // 4d: lload 2
      // 4e: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 0
      // 55: aload 8
      // 57: ifnonnull ae
      // 5a: goto 67
      // 5d: ldc2_w 8261924617612503937
      // 60: lload 2
      // 61: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: iload 4
      // 69: lload 6
      // 6b: bipush 2
      // 6c: anewarray 4
      // 6f: dup_x2
      // 70: dup_x2
      // 71: pop
      // 72: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 75: bipush 1
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7d: bipush 0
      // 7e: swap
      // 7f: aastore
      // 80: ldc2_w 8262311125748445732
      // 83: lload 2
      // 84: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: goto 96
      // 8c: ldc2_w 8261924617612503937
      // 8f: lload 2
      // 90: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: ifne ad
      // 99: new java/lang/AssertionError
      // 9c: dup
      // 9d: iload 4
      // 9f: invokespecial java/lang/AssertionError.<init> (I)V
      // a2: athrow
      // a3: ldc2_w 8261924617612503937
      // a6: lload 2
      // a7: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: aload 0
      // ae: getfield a/sC.R [D
      // b1: iload 4
      // b3: sipush 32641
      // b6: ldc2_w 5989193912319464898
      // b9: lload 2
      // ba: lxor
      // bb: invokedynamic l (IJ)I bsm=a/sC.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: imul
      // c1: iload 5
      // c3: iadd
      // c4: daload
      // c5: dreturn
      // try (34 -> 38): 39 a/Pl
      // try (37 -> 46): 47 a/Pl
      // try (43 -> 71): 72 a/Pl
      // try (76 -> 82): 82 a/Pl
   }

   double q(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: dup
      // 17: bipush 1
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 5
      // 21: pop
      // 22: getstatic a/sC.a J
      // 25: lload 2
      // 26: lxor
      // 27: lstore 2
      // 28: lload 2
      // 29: dup2
      // 2a: ldc2_w 8247509774297
      // 2d: lxor
      // 2e: lstore 6
      // 30: pop2
      // 31: ldc2_w -1903704454492686139
      // 34: lload 2
      // 35: invokedynamic ¤ (JJ)[La/AY; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 8
      // 3c: getstatic a/sC.V Z
      // 3f: aload 8
      // 41: ifnonnull 96
      // 44: ifne ad
      // 47: goto 54
      // 4a: ldc2_w -1903821260190139203
      // 4d: lload 2
      // 4e: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 0
      // 55: aload 8
      // 57: ifnonnull ae
      // 5a: goto 67
      // 5d: ldc2_w -1903821260190139203
      // 60: lload 2
      // 61: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: iload 4
      // 69: lload 6
      // 6b: bipush 2
      // 6c: anewarray 4
      // 6f: dup_x2
      // 70: dup_x2
      // 71: pop
      // 72: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 75: bipush 1
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7d: bipush 0
      // 7e: swap
      // 7f: aastore
      // 80: ldc2_w -1903434683872385768
      // 83: lload 2
      // 84: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: goto 96
      // 8c: ldc2_w -1903821260190139203
      // 8f: lload 2
      // 90: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: ifne ad
      // 99: new java/lang/AssertionError
      // 9c: dup
      // 9d: iload 4
      // 9f: invokespecial java/lang/AssertionError.<init> (I)V
      // a2: athrow
      // a3: ldc2_w -1903821260190139203
      // a6: lload 2
      // a7: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: aload 0
      // ae: getfield a/sC.i [D
      // b1: iload 4
      // b3: bipush 4
      // b4: imul
      // b5: iload 5
      // b7: iadd
      // b8: daload
      // b9: dreturn
      // try (34 -> 38): 39 a/Pl
      // try (37 -> 46): 47 a/Pl
      // try (43 -> 71): 72 a/Pl
      // try (76 -> 82): 82 a/Pl
   }

   float V(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: dup
      // 17: bipush 1
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 5
      // 21: pop
      // 22: getstatic a/sC.a J
      // 25: lload 2
      // 26: lxor
      // 27: lstore 2
      // 28: lload 2
      // 29: dup2
      // 2a: ldc2_w 36379719022801
      // 2d: lxor
      // 2e: lstore 6
      // 30: pop2
      // 31: ldc2_w -5576432204151836723
      // 34: lload 2
      // 35: invokedynamic ¤ (JJ)[La/AY; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 8
      // 3c: getstatic a/sC.V Z
      // 3f: aload 8
      // 41: ifnonnull 96
      // 44: ifne ad
      // 47: goto 54
      // 4a: ldc2_w -5576474278089528395
      // 4d: lload 2
      // 4e: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 0
      // 55: aload 8
      // 57: ifnonnull ae
      // 5a: goto 67
      // 5d: ldc2_w -5576474278089528395
      // 60: lload 2
      // 61: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: iload 5
      // 69: lload 6
      // 6b: bipush 2
      // 6c: anewarray 4
      // 6f: dup_x2
      // 70: dup_x2
      // 71: pop
      // 72: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 75: bipush 1
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7d: bipush 0
      // 7e: swap
      // 7f: aastore
      // 80: ldc2_w -5576157090726432240
      // 83: lload 2
      // 84: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: goto 96
      // 8c: ldc2_w -5576474278089528395
      // 8f: lload 2
      // 90: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: ifne ad
      // 99: new java/lang/AssertionError
      // 9c: dup
      // 9d: iload 5
      // 9f: invokespecial java/lang/AssertionError.<init> (I)V
      // a2: athrow
      // a3: ldc2_w -5576474278089528395
      // a6: lload 2
      // a7: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: aload 0
      // ae: getfield a/sC.Z [F
      // b1: iload 5
      // b3: bipush 4
      // b4: imul
      // b5: iload 4
      // b7: iadd
      // b8: faload
      // b9: freturn
      // try (34 -> 38): 39 a/Pl
      // try (37 -> 46): 47 a/Pl
      // try (43 -> 71): 72 a/Pl
      // try (76 -> 82): 82 a/Pl
   }

   double g(Object[] param1) {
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
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 4
      // 16: pop
      // 17: getstatic a/sC.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: lload 2
      // 1e: dup2
      // 1f: ldc2_w 139175223701495
      // 22: lxor
      // 23: lstore 5
      // 25: pop2
      // 26: ldc2_w 2718722778990950635
      // 29: lload 2
      // 2a: invokedynamic ¤ (JJ)[La/AY; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: astore 7
      // 31: getstatic a/sC.V Z
      // 34: aload 7
      // 36: ifnonnull 8b
      // 39: ifne a2
      // 3c: goto 49
      // 3f: ldc2_w 2718553162245045395
      // 42: lload 2
      // 43: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: aload 7
      // 4c: ifnonnull a3
      // 4f: goto 5c
      // 52: ldc2_w 2718553162245045395
      // 55: lload 2
      // 56: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: iload 4
      // 5e: lload 5
      // 60: bipush 2
      // 61: anewarray 4
      // 64: dup_x2
      // 65: dup_x2
      // 66: pop
      // 67: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6a: bipush 1
      // 6b: swap
      // 6c: aastore
      // 6d: dup_x1
      // 6e: swap
      // 6f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 72: bipush 0
      // 73: swap
      // 74: aastore
      // 75: ldc2_w 2719009969864582454
      // 78: lload 2
      // 79: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: goto 8b
      // 81: ldc2_w 2718553162245045395
      // 84: lload 2
      // 85: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: ifne a2
      // 8e: new java/lang/AssertionError
      // 91: dup
      // 92: iload 4
      // 94: invokespecial java/lang/AssertionError.<init> (I)V
      // 97: athrow
      // 98: ldc2_w 2718553162245045395
      // 9b: lload 2
      // 9c: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: athrow
      // a2: aload 0
      // a3: getfield a/sC.d [D
      // a6: iload 4
      // a8: daload
      // a9: dreturn
      // try (28 -> 32): 33 a/Pl
      // try (31 -> 40): 41 a/Pl
      // try (37 -> 65): 66 a/Pl
      // try (70 -> 76): 76 a/Pl
   }

   private boolean Q(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: pop
      // 16: getstatic a/sC.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: ldc2_w 4368710801429209585
      // 1f: lload 3
      // 20: invokedynamic ¤ (JJ)[La/AY; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 5
      // 27: iload 2
      // 28: aload 5
      // 2a: ifnonnull 3e
      // 2d: iflt 96
      // 30: goto 3d
      // 33: ldc2_w 4368541218775000457
      // 36: lload 3
      // 37: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: iload 2
      // 3e: aload 0
      // 3f: lload 3
      // 40: lconst_0
      // 41: lcmp
      // 42: ifle 7e
      // 45: aload 5
      // 47: ifnonnull 7e
      // 4a: getfield a/sC.K I
      // 4d: if_icmpgt 96
      // 50: goto 5d
      // 53: ldc2_w 4368541218775000457
      // 56: lload 3
      // 57: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: iload 2
      // 5e: aload 5
      // 60: ifnonnull 93
      // 63: goto 70
      // 66: ldc2_w 4368541218775000457
      // 69: lload 3
      // 6a: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: goto 7e
      // 74: ldc2_w 4368541218775000457
      // 77: lload 3
      // 78: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: getfield a/sC.d [D
      // 81: arraylength
      // 82: if_icmpge 96
      // 85: bipush 1
      // 86: goto 93
      // 89: ldc2_w 4368541218775000457
      // 8c: lload 3
      // 8d: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/sC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: goto 97
      // 96: bipush 0
      // 97: ireturn
      // try (22 -> 26): 27 a/Pl
      // try (32 -> 41): 42 a/Pl
      // try (39 -> 49): 50 a/Pl
      // try (46 -> 55): 56 a/Pl
      // try (60 -> 64): 65 a/Pl
   }

   private void G(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      int var4 = this.d.length * 2;
      this.R = Arrays.copyOf(this.R, b<"l">(32641, 5989176730901116872L ^ var2) * var4);
      this.i = Arrays.copyOf(this.i, 4 * var4);
      this.Z = Arrays.copyOf(this.Z, 4 * var4);
      this.d = Arrays.copyOf(this.d, var4);
   }

   static {
      a();
      long var11 = a ^ 37550864645557L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "\u0086+ì\\2\u0011³½zKy°Üi½,\u008b³+ÇK´À¬\u0012«²¹t\u0010?²À\u0018-o\u0000ué(tS\u000e\u0090õ9D¨\u0090§@\u0013\f\u0001¼Ý\u0010ª\u0093\u0080\u0091\u001aÃ\u0006'\u009a³rz¸\u000b7\b";
      int var19 = "\u0086+ì\\2\u0011³½zKy°Üi½,\u008b³+ÇK´À¬\u0012«²¹t\u0010?²À\u0018-o\u0000ué(tS\u000e\u0090õ9D¨\u0090§@\u0013\f\u0001¼Ý\u0010ª\u0093\u0080\u0091\u001aÃ\u0006'\u009a³rz¸\u000b7\b"
         .length();
      char var16 = '8';
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var32 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var32;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new ConcurrentHashMap();
            h = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[14];
            int var3 = 0;
            String var4 = ")\u0011'èÃ¾mñ/ÊGÂ\u001chw©\u0080nõ*ãaÕ\u0084{i\u008b»à÷ÿHÕ\u00ad\u008a\u0087\u000e\u0083\u0016zj÷5*;d\\J\u009a\u0018M¯\u009eìÙH\u0086P¤x\u0010S\u008a\u008d(<VÏU\u0000$\u0082Ó8\u0013G\u0092¨+VfB\u000b\u0082\u0084©\tHÎB\u0084^\u0004g\u00113";
            int var5 = ")\u0011'èÃ¾mñ/ÊGÂ\u001chw©\u0080nõ*ãaÕ\u0084{i\u008b»à÷ÿHÕ\u00ad\u008a\u0087\u000e\u0083\u0016zj÷5*;d\\J\u009a\u0018M¯\u009eìÙH\u0086P¤x\u0010S\u008a\u008d(<VÏU\u0000$\u0082Ó8\u0013G\u0092¨+VfB\u000b\u0082\u0084©\tHÎB\u0084^\u0004g\u00113"
               .length();
            byte var2 = 0;

            label47:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var26 = var6;
               var10001 = var3++;
               long var35 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var38 = -1;

               while (true) {
                  long var8 = var35;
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
                  long var40 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var38) {
                     case 0:
                        var26[var10001] = var40;
                        if (var2 >= var5) {
                           f = var6;
                           g = new ConcurrentHashMap();
                           B = b<"l">(23611, var11 ^ 5421142799492845449L);
                           N = b<"l">(8625, var11 ^ 2811387645596594700L);
                           j = b<"l">(29457, var11 ^ 8156898471670882477L);

                           label36: {
                              try {
                                 if (!sC.class.desiredAssertionStatus()) {
                                    var27 = true;
                                    break label36;
                                 }
                              } catch (Pl var22) {
                                 throw a(var22);
                              }

                              var27 = false;
                           }

                           V = var27;
                           return;
                        }
                        break;
                     default:
                        var26[var10001] = var40;
                        if (var2 < var5) {
                           continue label47;
                        }

                        var4 = "[Me2®\u001cÎÇRÅÿ_EJ#E";
                        var5 = "[Me2®\u001cÎÇRÅÿ_EJ#E".length();
                        var2 = 0;
                  }

                  byte var31 = var2;
                  var2 += 8;
                  var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                  var26 = var6;
                  var10001 = var3++;
                  var35 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var38 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25132;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/sC", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/sC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22755;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/sC", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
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
         throw new RuntimeException("a/sC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 17;
         case 1 -> 56;
         case 2 -> 33;
         case 3 -> 10;
         case 4 -> 61;
         case 5 -> 52;
         case 6 -> 36;
         case 7 -> 43;
         case 8 -> 54;
         case 9 -> 25;
         case 10 -> 27;
         case 11 -> 53;
         case 12 -> 0;
         case 13 -> 29;
         case 14 -> 49;
         case 15 -> 63;
         case 16 -> 1;
         case 17 -> 9;
         case 18 -> 2;
         case 19 -> 12;
         case 20 -> 11;
         case 21 -> 55;
         case 22 -> 4;
         case 23 -> 45;
         case 24 -> 38;
         case 25 -> 41;
         case 26 -> 5;
         case 27 -> 32;
         case 28 -> 20;
         case 29 -> 21;
         case 30 -> 3;
         case 31 -> 34;
         case 32 -> 31;
         case 33 -> 8;
         case 34 -> 24;
         case 35 -> 19;
         case 36 -> 6;
         case 37 -> 44;
         case 38 -> 47;
         case 39 -> 13;
         case 40 -> 35;
         case 41 -> 15;
         case 42 -> 62;
         case 43 -> 26;
         case 44 -> 23;
         case 45 -> 14;
         case 46 -> 16;
         case 47 -> 57;
         case 48 -> 46;
         case 49 -> 37;
         case 50 -> 39;
         case 51 -> 7;
         case 52 -> 58;
         case 53 -> 59;
         case 54 -> 30;
         case 55 -> 50;
         case 56 -> 60;
         case 57 -> 51;
         case 58 -> 28;
         case 59 -> 42;
         case 60 -> 22;
         case 61 -> 18;
         case 62 -> 48;
         default -> 40;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      k[0] = "\u000f/;0";
      k[1] = ";>\u0015\b";
      k[2] = "((?n";
      k[3] = "aXq\u0019nP\u0001";
      k[4] = "n_\u001aG}{\u001b\u007f\u0011Hl4zq\u001aChn\u000e";
      k[5] = boolean.class;
      l[5] = "java/lang/Boolean";
      k[6] = "F\\f\tD";
      k[7] = "$x";
      k[8] = int.class;
      l[8] = "java/lang/Integer";
      k[9] = void.class;
      l[9] = "java/lang/Void";
      k[10] = " [\u001e\u00078";
      k[11] = double.class;
      l[11] = "java/lang/Double";
      k[12] = "Jui|";
      k[13] = "nX>/V";
      k[14] = "\u0005ZNr";
      k[15] = "W\u0004>W\u000b\u001c\"$5X\u001aSC*>S\u001e\t7";
      k[16] = "^\u0002oo\t2U\r~ h<^\u0006zz";
      k[17] = "M*\u001fL\u001eD\u0011|\u000e\f#\u0015\u0000\u001bIOZ\u0006\u0011{\u0016NJ\br";
      k[18] = "R1g\bx\u001dXhi\u0011\u001f<2\u000f$\u0011f\u0006\u0000o{\u0010v\bc";
      k[19] = "\u0013)\u0013lq\u0002\u0014x\\%\nAz*W\"3I\n'\u0015gl9Ds\n;c\u0003\u0003h\u0000a\n";
      k[20] = "Kc\u0013O-J\u00175\u0002\u000f\u0010\u001b)RELi\b\u00172\u001aMy\u0006t";
      k[21] = "\btD5V\"\u0002-J,1\u0003IJ\u0007,H9Z*X-X79";
      k[22] = "\u0006\u0012nC\u0015!\fK`Zr\u0000V,-Z\u000b:TLr[\u001b47";
      k[23] = "\nLF\u0019a2\u0000\u0015H\u0000\u0006\u0013\u0002r\u0005\u0000\u007f)X\u0012Z\u0001o';";
      k[24] = "p`{L+\u0016\u007fsfBW\u0010\u001f\u00018H.\u000f#agI>\u0001@";
      k[25] = "v-R\rwE|t\\\u0014\u0010d\u007f\u0013\u0011\u0014i^$sN\u0015yPG";
      k[26] = "\u0018%\"9;SCu2&GA$&}f&C\u0019~\u007f$+?\u0019i{07PJ$\"fG\u0001A}$3}FZw~Z";
      k[27] = "\nZ@\\geV\fQ\u001cZ4sk\u0016_#'V\u000bI^3)5";
      k[28] = "\u000b\u0006;$p*\u0001_5=\u0017\u000b\u00008x=n1YX'<~?:";
      k[29] = "lY`k?\u000ef\u0000nrX/\u0014g#r!\u0015>\u0007|s1\u001b]";
      k[30] = ")d(m*B.5g$Q0@gl#h\t0j.f7y";
      k[31] = "\u000ff\u0017\u0017iX\u0000u\n\u0019\u0015^c\u0007T\u0013lA\\g\u000b\u0012|O?";
      k[32] = "e@65\u0010ZjS+;l\\\u000f!u1\u0015C6A*0\u0005MU";
      k[33] = ">-7\\!\ni\"&cqwm++^'Oni;\u000e\u0018Nm|x\\ M/l(c";
      k[34] = ";>\u0002\u00066\u001cl'\u001d\u001c\u0006@\u0002c\u001bY<\u0019m4\u0010\u000be%";
      k[35] = "?\u0014y-\r\u0007cBhm0Vy%/.IEcEp/YK\u0000";
      k[36] = "[xIa\u0002iQ!GxeH6F\nx\u001cr\t&Uy\f|j";
      k[37] = "S^\u001c\u001c\u00052Y\u0007\u0012\u0005b\u0013?`_\u0005\u001b)\u0001\u0000\u0000\u0004\u000b'b";
      k[38] = "\u0002A\u001b4E\u0002UN\n\u000b%\u007f\u0001\u0006\u00142F\u0016\u001aDTq|CS\u0000P{\fN\u0011E\u000f\u000b";
      k[39] = "+Vv7\u0019;$Ek9e=z753\u001c\"xWj2\f,\u001b";
      k[40] = "\u001d\u0019F\n|:J\u0016W5\nG\u001e^I\f\u007f.\u0005\u001c\tOEy\u0012@S\\\u007f>\tJ\t5";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, sC.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1177892798131731L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1177892798131731L, 0L);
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
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1177892798131731L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'o' && var8 != 'x' && var8 != 204 && var8 != 'l') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'E') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 164) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'o') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/sC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
