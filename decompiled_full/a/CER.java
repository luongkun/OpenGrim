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
import java.util.List;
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

public class CER {
   private static final int L;
   private static final int Z;
   private static final int O;
   private static final int D;
   public static final int v;
   private static final float b = 0.05F;
   private static final float c = 0.5F;
   private static final double s = 0.5;
   private static final jI Y;
   private static final jI M;
   private static final yz m;
   private final iC N;
   private final iC I;
   private final b6 P;
   private final Hx U;
   private final Jc j;
   private final CNw a;
   private final Gi G;
   private final BU z;
   private final List<L4> y;
   private static final long d = odd.Qq(MethodHandles.lookup().lookupClass());
   private static final String[] e;
   private static final ConcurrentMap f;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[12];
   private static final String[] i = new String[12];

   public CER(iC param1, Hx param2, Kl param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CER.d J
      // 03: ldc2_w 23956484137678
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: invokespecial java/lang/Object.<init> ()V
      // 0d: aload 0
      // 0e: new a/iC
      // 11: dup
      // 12: invokespecial a/iC.<init> ()V
      // 15: putfield a/CER.I La/iC;
      // 18: aload 0
      // 19: new a/Jc
      // 1c: dup
      // 1d: invokespecial a/Jc.<init> ()V
      // 20: putfield a/CER.j La/Jc;
      // 23: aload 0
      // 24: new a/CNw
      // 27: dup
      // 28: getstatic a/od.L La/od;
      // 2b: invokespecial a/CNw.<init> (La/pD;)V
      // 2e: putfield a/CER.a La/CNw;
      // 31: aload 0
      // 32: new a/Gi
      // 35: dup
      // 36: invokespecial a/Gi.<init> ()V
      // 39: putfield a/CER.G La/Gi;
      // 3c: ldc2_w -8087930974758936136
      // 3f: lload 4
      // 41: invokedynamic ñ (JJ)Z bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: aload 0
      // 47: new a/BU
      // 4a: dup
      // 4b: invokespecial a/BU.<init> ()V
      // 4e: putfield a/CER.z La/BU;
      // 51: istore 6
      // 53: aload 0
      // 54: new java/util/ArrayList
      // 57: dup
      // 58: invokespecial java/util/ArrayList.<init> ()V
      // 5b: putfield a/CER.y Ljava/util/List;
      // 5e: aload 0
      // 5f: new a/iC
      // 62: dup
      // 63: aload 1
      // 64: invokespecial a/iC.<init> (La/iC;)V
      // 67: putfield a/CER.N La/iC;
      // 6a: aload 0
      // 6b: aload 2
      // 6c: putfield a/CER.U La/Hx;
      // 6f: aload 0
      // 70: new a/b6
      // 73: dup
      // 74: aload 3
      // 75: invokespecial a/b6.<init> (La/Kl;)V
      // 78: putfield a/CER.P La/b6;
      // 7b: ldc2_w -8088026087128852130
      // 7e: lload 4
      // 80: invokedynamic ñ (JJ)Z bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: ifeq b5
      // 88: iload 6
      // 8a: ifeq aa
      // 8d: goto 9b
      // 90: ldc2_w -8088056413737347857
      // 93: lload 4
      // 95: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: bipush 0
      // 9c: goto ab
      // 9f: ldc2_w -8088056413737347857
      // a2: lload 4
      // a4: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: bipush 1
      // ab: ldc2_w -8088155036322239331
      // ae: lload 4
      // b0: invokedynamic ñ (ZJJ)V bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: return
      // try (36 -> 62): 63 java/lang/MatchException
      // try (60 -> 69): 69 java/lang/MatchException
   }

   public void m(iC var1) {
      this.N.U(var1);
   }

   public void V(re var1, xH var2, Gz var3, rq var4) {
      long var5 = d ^ 96847824018284L;
      long var7 = var5 ^ 15468857265812L;
      pD var10003 = var2.CH();
      int var10004 = var2.j6();
      Object[] var10010 = new Object[]{null, null, null, null, null, null, 0.0F, var4};
      var10010[5] = 0;
      var10010[4] = var3;
      var10010[3] = var10004;
      var10010[2] = var10003;
      var10010[1] = var7;
      var10010[0] = var1;
      this.V(var10010);
   }

   public boolean Y(CJ9 param1, rD param2, pD param3, int param4, CNk param5, tQ param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CER.d J
      // 003: ldc2_w 54348234775593
      // 006: lxor
      // 007: lstore 7
      // 009: lload 7
      // 00b: dup2
      // 00c: ldc2_w 35831398378257
      // 00f: lxor
      // 010: lstore 9
      // 012: dup2
      // 013: ldc2_w 9937889612798
      // 016: lxor
      // 017: lstore 11
      // 019: dup2
      // 01a: ldc2_w 99794667209033
      // 01d: lxor
      // 01e: dup2
      // 01f: bipush 48
      // 021: lushr
      // 022: l2i
      // 023: istore 13
      // 025: dup2
      // 026: bipush 16
      // 028: lshl
      // 029: bipush 32
      // 02b: lushr
      // 02c: l2i
      // 02d: istore 14
      // 02f: dup2
      // 030: bipush 48
      // 032: lshl
      // 033: bipush 48
      // 035: lushr
      // 036: l2i
      // 037: istore 15
      // 039: pop2
      // 03a: dup2
      // 03b: ldc2_w 88914381178074
      // 03e: lxor
      // 03f: lstore 16
      // 041: pop2
      // 042: ldc2_w -1070250981138712494
      // 045: lload 7
      // 047: invokedynamic ñ (JJ)Z bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: istore 18
      // 04e: aload 3
      // 04f: iload 18
      // 051: ifne 076
      // 054: invokestatic a/Jc.P (La/pD;)Z
      // 057: ifne 075
      // 05a: goto 068
      // 05d: ldc2_w -1070072000378181112
      // 060: lload 7
      // 062: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: bipush 0
      // 069: ireturn
      // 06a: ldc2_w -1070072000378181112
      // 06d: lload 7
      // 06f: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: aload 3
      // 076: invokeinterface a/pD.properties ()La/m; 1
      // 07b: invokevirtual a/m.fJ ()Z
      // 07e: iload 18
      // 080: ifne 0d0
      // 083: ifne 0a1
      // 086: goto 094
      // 089: ldc2_w -1070072000378181112
      // 08c: lload 7
      // 08e: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: bipush 1
      // 095: ireturn
      // 096: ldc2_w -1070072000378181112
      // 099: lload 7
      // 09b: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: aload 0
      // 0a2: iload 18
      // 0a4: ifne 138
      // 0a7: getfield a/CER.j La/Jc;
      // 0aa: aload 3
      // 0ab: lload 11
      // 0ad: bipush 2
      // 0ae: anewarray 4
      // 0b1: dup_x2
      // 0b2: dup_x2
      // 0b3: pop
      // 0b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b7: bipush 1
      // 0b8: swap
      // 0b9: aastore
      // 0ba: dup_x1
      // 0bb: swap
      // 0bc: bipush 0
      // 0bd: swap
      // 0be: aastore
      // 0bf: invokevirtual a/Jc.e ([Ljava/lang/Object;)Z
      // 0c2: goto 0d0
      // 0c5: ldc2_w -1070072000378181112
      // 0c8: lload 7
      // 0ca: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: ifne 137
      // 0d3: aload 0
      // 0d4: iload 13
      // 0d6: i2c
      // 0d7: iload 14
      // 0d9: aload 1
      // 0da: aload 2
      // 0db: iload 15
      // 0dd: aload 3
      // 0de: checkcast a/MU
      // 0e1: iload 4
      // 0e3: aload 5
      // 0e5: aload 6
      // 0e7: bipush 9
      // 0e9: anewarray 4
      // 0ec: dup_x1
      // 0ed: swap
      // 0ee: bipush 8
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: bipush 7
      // 0f6: swap
      // 0f7: aastore
      // 0f8: dup_x1
      // 0f9: swap
      // 0fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fd: bipush 6
      // 0ff: swap
      // 100: aastore
      // 101: dup_x1
      // 102: swap
      // 103: bipush 5
      // 104: swap
      // 105: aastore
      // 106: dup_x1
      // 107: swap
      // 108: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10b: bipush 4
      // 10c: swap
      // 10d: aastore
      // 10e: dup_x1
      // 10f: swap
      // 110: bipush 3
      // 111: swap
      // 112: aastore
      // 113: dup_x1
      // 114: swap
      // 115: bipush 2
      // 116: swap
      // 117: aastore
      // 118: dup_x1
      // 119: swap
      // 11a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11d: bipush 1
      // 11e: swap
      // 11f: aastore
      // 120: dup_x1
      // 121: swap
      // 122: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 125: bipush 0
      // 126: swap
      // 127: aastore
      // 128: invokevirtual a/CER.R ([Ljava/lang/Object;)Z
      // 12b: ireturn
      // 12c: ldc2_w -1070072000378181112
      // 12f: lload 7
      // 131: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: aload 0
      // 138: getfield a/CER.j La/Jc;
      // 13b: bipush 0
      // 13c: anewarray 4
      // 13f: invokevirtual a/Jc.U ([Ljava/lang/Object;)La/CNw;
      // 142: astore 19
      // 144: aload 19
      // 146: bipush 0
      // 147: invokevirtual a/CNw.R (I)D
      // 14a: dconst_0
      // 14b: dcmpg
      // 14c: iload 18
      // 14e: ifne 163
      // 151: ifgt 164
      // 154: goto 162
      // 157: ldc2_w -1070072000378181112
      // 15a: lload 7
      // 15c: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: bipush 1
      // 163: ireturn
      // 164: aload 0
      // 165: aload 5
      // 167: bipush 1
      // 168: anewarray 4
      // 16b: dup_x1
      // 16c: swap
      // 16d: bipush 0
      // 16e: swap
      // 16f: aastore
      // 170: invokevirtual a/CER.W ([Ljava/lang/Object;)La/iC;
      // 173: astore 20
      // 175: iload 18
      // 177: ldc NaN
      // 179: fstore 21
      // 17b: ldc NaN
      // 17d: fstore 22
      // 17f: ifne 232
      // 182: aload 0
      // 183: getfield a/CER.j La/Jc;
      // 186: lload 16
      // 188: bipush 1
      // 189: anewarray 4
      // 18c: dup_x2
      // 18d: dup_x2
      // 18e: pop
      // 18f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 192: bipush 0
      // 193: swap
      // 194: aastore
      // 195: invokevirtual a/Jc.W ([Ljava/lang/Object;)Z
      // 198: ifeq 1ee
      // 19b: goto 1a9
      // 19e: ldc2_w -1070072000378181112
      // 1a1: lload 7
      // 1a3: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: aload 20
      // 1ab: invokevirtual a/iC.S ()F
      // 1ae: f2d
      // 1af: aload 20
      // 1b1: invokevirtual a/iC.O ()F
      // 1b4: f2d
      // 1b5: invokestatic java/lang/Math.hypot (DD)D
      // 1b8: d2f
      // 1b9: ldc 1.0E-6
      // 1bb: invokestatic java/lang/Math.max (FF)F
      // 1be: fstore 23
      // 1c0: aload 20
      // 1c2: invokevirtual a/iC.q ()F
      // 1c5: aload 0
      // 1c6: getfield a/CER.j La/Jc;
      // 1c9: bipush 0
      // 1ca: anewarray 4
      // 1cd: invokevirtual a/Jc.W ([Ljava/lang/Object;)D
      // 1d0: d2f
      // 1d1: fload 23
      // 1d3: fmul
      // 1d4: fadd
      // 1d5: fstore 21
      // 1d7: aload 20
      // 1d9: invokevirtual a/iC.q ()F
      // 1dc: aload 0
      // 1dd: getfield a/CER.j La/Jc;
      // 1e0: bipush 0
      // 1e1: anewarray 4
      // 1e4: invokevirtual a/Jc.T ([Ljava/lang/Object;)D
      // 1e7: d2f
      // 1e8: fload 23
      // 1ea: fmul
      // 1eb: fadd
      // 1ec: fstore 22
      // 1ee: aload 0
      // 1ef: aload 1
      // 1f0: aload 2
      // 1f1: iload 4
      // 1f3: aload 0
      // 1f4: getfield a/CER.G La/Gi;
      // 1f7: aload 20
      // 1f9: aload 19
      // 1fb: aload 6
      // 1fd: invokevirtual a/Gi.F (La/iC;La/CNw;La/tQ;)La/Gi;
      // 200: fload 21
      // 202: fload 22
      // 204: invokevirtual a/Gi.Z (FF)La/Gi;
      // 207: lload 9
      // 209: dup2_x1
      // 20a: pop2
      // 20b: bipush 5
      // 20c: anewarray 4
      // 20f: dup_x1
      // 210: swap
      // 211: bipush 4
      // 212: swap
      // 213: aastore
      // 214: dup_x2
      // 215: dup_x2
      // 216: pop
      // 217: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21a: bipush 3
      // 21b: swap
      // 21c: aastore
      // 21d: dup_x1
      // 21e: swap
      // 21f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 222: bipush 2
      // 223: swap
      // 224: aastore
      // 225: dup_x1
      // 226: swap
      // 227: bipush 1
      // 228: swap
      // 229: aastore
      // 22a: dup_x1
      // 22b: swap
      // 22c: bipush 0
      // 22d: swap
      // 22e: aastore
      // 22f: invokevirtual a/CER.l ([Ljava/lang/Object;)V
      // 232: bipush 1
      // 233: ireturn
      // try (45 -> 50): 51 java/lang/MatchException
      // try (48 -> 57): 57 java/lang/MatchException
      // try (62 -> 67): 68 java/lang/MatchException
      // try (66 -> 74): 74 java/lang/MatchException
      // try (78 -> 99): 100 java/lang/MatchException
      // try (104 -> 170): 170 java/lang/MatchException
      // try (180 -> 188): 189 java/lang/MatchException
      // try (211 -> 226): 227 java/lang/MatchException
   }

   private boolean R(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 7
      // 004: aaload
      // 005: checkcast a/CNk
      // 008: astore 3
      // 009: dup
      // 00a: bipush 5
      // 00b: aaload
      // 00c: checkcast a/MU
      // 00f: astore 7
      // 011: dup
      // 012: bipush 6
      // 014: aaload
      // 015: checkcast java/lang/Integer
      // 018: invokevirtual java/lang/Integer.intValue ()I
      // 01b: istore 2
      // 01c: dup
      // 01d: bipush 2
      // 01e: aaload
      // 01f: checkcast a/CJ9
      // 022: astore 4
      // 024: dup
      // 025: bipush 1
      // 026: aaload
      // 027: checkcast java/lang/Integer
      // 02a: invokevirtual java/lang/Integer.intValue ()I
      // 02d: istore 10
      // 02f: dup
      // 030: bipush 0
      // 031: aaload
      // 032: checkcast java/lang/Integer
      // 035: invokevirtual java/lang/Integer.intValue ()I
      // 038: istore 5
      // 03a: dup
      // 03b: bipush 3
      // 03c: aaload
      // 03d: checkcast a/rD
      // 040: astore 8
      // 042: dup
      // 043: bipush 4
      // 044: aaload
      // 045: checkcast java/lang/Integer
      // 048: invokevirtual java/lang/Integer.intValue ()I
      // 04b: istore 9
      // 04d: pop
      // 04e: iload 5
      // 050: i2l
      // 051: bipush 48
      // 053: lshl
      // 054: iload 10
      // 056: i2l
      // 057: bipush 32
      // 059: lshl
      // 05a: bipush 16
      // 05c: lushr
      // 05d: lor
      // 05e: iload 9
      // 060: i2l
      // 061: bipush 48
      // 063: lshl
      // 064: bipush 48
      // 066: lushr
      // 067: lor
      // 068: getstatic a/CER.d J
      // 06b: lxor
      // 06c: lstore 11
      // 06e: lload 11
      // 070: dup2
      // 071: ldc2_w 31890124408661
      // 074: lxor
      // 075: lstore 13
      // 077: pop2
      // 078: ldc2_w -2494561048611613674
      // 07b: lload 11
      // 07d: invokedynamic ñ (JJ)Z bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: aload 8
      // 084: invokevirtual a/rD.f ()La/ls;
      // 087: astore 16
      // 089: istore 15
      // 08b: aload 16
      // 08d: invokevirtual a/ls.Y ()D
      // 090: dconst_0
      // 091: dcmpg
      // 092: iload 15
      // 094: ifne 102
      // 097: ifle 101
      // 09a: goto 0a8
      // 09d: ldc2_w -2494313899750209972
      // 0a0: lload 11
      // 0a2: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 16
      // 0aa: invokevirtual a/ls.U ()D
      // 0ad: dconst_0
      // 0ae: dcmpg
      // 0af: iload 15
      // 0b1: ifne 102
      // 0b4: goto 0c2
      // 0b7: ldc2_w -2494313899750209972
      // 0ba: lload 11
      // 0bc: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: ifle 101
      // 0c5: goto 0d3
      // 0c8: ldc2_w -2494313899750209972
      // 0cb: lload 11
      // 0cd: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: aload 7
      // 0d5: invokevirtual a/MU.properties ()La/m;
      // 0d8: invokevirtual a/m.Hs ()D
      // 0db: dconst_0
      // 0dc: dcmpg
      // 0dd: iload 15
      // 0df: ifne 168
      // 0e2: goto 0f0
      // 0e5: ldc2_w -2494313899750209972
      // 0e8: lload 11
      // 0ea: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: ifgt 103
      // 0f3: goto 101
      // 0f6: ldc2_w -2494313899750209972
      // 0f9: lload 11
      // 0fb: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: bipush 1
      // 102: ireturn
      // 103: aload 0
      // 104: getfield a/CER.a La/CNw;
      // 107: aload 7
      // 109: invokevirtual a/CNw.D (La/pD;)V
      // 10c: aload 0
      // 10d: aload 4
      // 10f: aload 8
      // 111: iload 2
      // 112: aload 0
      // 113: getfield a/CER.G La/Gi;
      // 116: aload 0
      // 117: aload 3
      // 118: bipush 1
      // 119: anewarray 4
      // 11c: dup_x1
      // 11d: swap
      // 11e: bipush 0
      // 11f: swap
      // 120: aastore
      // 121: invokevirtual a/CER.W ([Ljava/lang/Object;)La/iC;
      // 124: aload 0
      // 125: getfield a/CER.a La/CNw;
      // 128: aload 16
      // 12a: invokevirtual a/ls.Y ()D
      // 12d: aload 16
      // 12f: invokevirtual a/ls.U ()D
      // 132: aload 1
      // 133: bipush 8
      // 135: aaload
      // 136: checkcast a/tQ
      // 139: invokevirtual a/Gi.X (La/iC;La/CNw;DDLa/tQ;)La/Gi;
      // 13c: lload 13
      // 13e: dup2_x1
      // 13f: pop2
      // 140: bipush 5
      // 141: anewarray 4
      // 144: dup_x1
      // 145: swap
      // 146: bipush 4
      // 147: swap
      // 148: aastore
      // 149: dup_x2
      // 14a: dup_x2
      // 14b: pop
      // 14c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14f: bipush 3
      // 150: swap
      // 151: aastore
      // 152: dup_x1
      // 153: swap
      // 154: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 157: bipush 2
      // 158: swap
      // 159: aastore
      // 15a: dup_x1
      // 15b: swap
      // 15c: bipush 1
      // 15d: swap
      // 15e: aastore
      // 15f: dup_x1
      // 160: swap
      // 161: bipush 0
      // 162: swap
      // 163: aastore
      // 164: invokevirtual a/CER.l ([Ljava/lang/Object;)V
      // 167: bipush 1
      // 168: ireturn
      // try (80 -> 87): 88 java/lang/MatchException
      // try (86 -> 98): 99 java/lang/MatchException
      // try (92 -> 104): 105 java/lang/MatchException
      // try (103 -> 116): 117 java/lang/MatchException
      // try (109 -> 122): 123 java/lang/MatchException
   }

   private void l(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 7
      // 017: dup
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast a/rD
      // 01d: astore 3
      // 01e: pop
      // 01f: getstatic a/CER.d J
      // 022: lload 5
      // 024: lxor
      // 025: lstore 5
      // 027: lload 5
      // 029: dup2
      // 02a: ldc2_w 33131238364662
      // 02d: lxor
      // 02e: lstore 8
      // 030: pop2
      // 031: ldc2_w -632044609288791741
      // 034: lload 5
      // 036: invokedynamic ñ (JJ)Z bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: aload 3
      // 03c: invokevirtual a/rD.p ()La/gP;
      // 03f: astore 11
      // 041: istore 10
      // 043: bipush 0
      // 044: istore 12
      // 046: iload 12
      // 048: aload 11
      // 04a: invokevirtual a/gP.z ()I
      // 04d: if_icmpge 108
      // 050: aload 11
      // 052: iload 12
      // 054: invokevirtual a/gP.i (I)La/k_;
      // 057: astore 13
      // 059: iload 10
      // 05b: lload 5
      // 05d: lconst_0
      // 05e: lcmp
      // 05f: iflt 105
      // 062: ifeq 103
      // 065: aload 11
      // 067: iload 12
      // 069: invokevirtual a/gP.y (I)I
      // 06c: lload 8
      // 06e: dup2_x1
      // 06f: pop2
      // 070: iload 7
      // 072: bipush 3
      // 073: anewarray 4
      // 076: dup_x1
      // 077: swap
      // 078: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07b: bipush 2
      // 07c: swap
      // 07d: aastore
      // 07e: dup_x1
      // 07f: swap
      // 080: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 083: bipush 1
      // 084: swap
      // 085: aastore
      // 086: dup_x2
      // 087: dup_x2
      // 088: pop
      // 089: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08c: bipush 0
      // 08d: swap
      // 08e: aastore
      // 08f: invokestatic a/CER.n ([Ljava/lang/Object;)Z
      // 092: ifeq 100
      // 095: goto 0a3
      // 098: ldc2_w -632174188212982764
      // 09b: lload 5
      // 09d: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: getfield a/CER.z La/BU;
      // 0a7: aload 13
      // 0a9: aload 11
      // 0ab: iload 12
      // 0ad: invokevirtual a/gP.H (I)F
      // 0b0: f2d
      // 0b1: aload 3
      // 0b2: iload 12
      // 0b4: invokevirtual a/rD.Y (I)F
      // 0b7: f2d
      // 0b8: aload 11
      // 0ba: invokevirtual a/gP.M ()F
      // 0bd: f2d
      // 0be: invokevirtual a/BU.K (La/k_;DDD)Z
      // 0c1: ifeq 100
      // 0c4: goto 0d2
      // 0c7: ldc2_w -632174188212982764
      // 0ca: lload 5
      // 0cc: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 11
      // 0d4: iload 12
      // 0d6: invokevirtual a/gP.B (I)La/L4;
      // 0d9: checkcast a/CNo
      // 0dc: astore 14
      // 0de: aload 1
      // 0df: bipush 0
      // 0e0: aaload
      // 0e1: checkcast a/CJ9
      // 0e4: aload 1
      // 0e5: bipush 4
      // 0e6: aaload
      // 0e7: checkcast a/Gi
      // 0ea: aload 0
      // 0eb: getfield a/CER.z La/BU;
      // 0ee: aload 14
      // 0f0: invokevirtual a/CNo.A ()La/yZ;
      // 0f3: aload 14
      // 0f5: invokevirtual a/CNo.t ()La/FZ;
      // 0f8: invokevirtual a/FZ.F ()F
      // 0fb: aload 13
      // 0fd: invokevirtual a/CJ9.h (La/Gi;La/BU;La/yZ;FLa/k_;)V
      // 100: iinc 12 1
      // 103: iload 10
      // 105: ifne 046
      // 108: return
      // try (46 -> 82): 83 java/lang/MatchException
      // try (52 -> 103): 104 java/lang/MatchException
   }

   public void J(re var1, Fq var2, Gz var3, rq var4) {
      long var5 = d ^ 75858028985149L;
      long var7 = var5 ^ 138522003691816L;
      long var9 = var5 ^ 20867791007429L;
      Ag var11 = var2.j5();
      pD var10003 = var11.jP();
      int var10004 = var2.V3();
      int var10006 = this.B(new Object[]{var11, var7});
      Object[] var10010 = new Object[]{null, null, null, null, null, null, this.T(new Object[]{var11, var3}), var4};
      var10010[5] = var10006;
      var10010[4] = var3;
      var10010[3] = var10004;
      var10010[2] = var10003;
      var10010[1] = var9;
      var10010[0] = var1;
      this.V(var10010);
   }

   public void g(re var1, Gz var2) {
      long var3 = d ^ 124494643542129L;
      long var5 = var3 ^ 22800305682579L;
      Object[] var10008 = new Object[]{null, null, null, null, null, 0.0F};
      var10008[4] = var5;
      var10008[3] = 0;
      var10008[2] = var2;
      var10008[1] = -1;
      var10008[0] = var1;
      this.d(var10008);
   }

   public void n(re param1, Gz param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CER.d J
      // 003: ldc2_w 77963261537412
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 38957695741030
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 14206706760541
      // 014: lxor
      // 015: lstore 7
      // 017: pop2
      // 018: ldc2_w -4500302739059429390
      // 01b: lload 3
      // 01c: invokedynamic ñ (JJ)Z bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 1
      // 022: invokevirtual a/re.properties ()La/Lr;
      // 025: invokevirtual a/Lr.UU ()La/oI;
      // 028: invokevirtual a/oI.oG ()Z
      // 02b: istore 10
      // 02d: istore 9
      // 02f: iload 10
      // 031: ifeq 07c
      // 034: aload 0
      // 035: aload 1
      // 036: bipush -1
      // 037: aload 2
      // 038: bipush 0
      // 039: lload 5
      // 03b: fconst_0
      // 03c: bipush 6
      // 03e: anewarray 4
      // 041: dup_x1
      // 042: swap
      // 043: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 046: bipush 5
      // 047: swap
      // 048: aastore
      // 049: dup_x2
      // 04a: dup_x2
      // 04b: pop
      // 04c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04f: bipush 4
      // 050: swap
      // 051: aastore
      // 052: dup_x1
      // 053: swap
      // 054: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 057: bipush 3
      // 058: swap
      // 059: aastore
      // 05a: dup_x1
      // 05b: swap
      // 05c: bipush 2
      // 05d: swap
      // 05e: aastore
      // 05f: dup_x1
      // 060: swap
      // 061: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 064: bipush 1
      // 065: swap
      // 066: aastore
      // 067: dup_x1
      // 068: swap
      // 069: bipush 0
      // 06a: swap
      // 06b: aastore
      // 06c: invokevirtual a/CER.d ([Ljava/lang/Object;)V
      // 06f: goto 07c
      // 072: ldc2_w -4500467485041632603
      // 075: lload 3
      // 076: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: aload 1
      // 07d: invokevirtual a/re.properties ()La/Lr;
      // 080: invokevirtual a/Lr.UU ()La/oI;
      // 083: invokevirtual a/oI.o6 ()Ljava/util/List;
      // 086: astore 11
      // 088: aload 11
      // 08a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 08f: astore 12
      // 091: aload 12
      // 093: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 098: ifeq 102
      // 09b: aload 12
      // 09d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a2: checkcast a/Ag
      // 0a5: astore 13
      // 0a7: iload 9
      // 0a9: ifeq 112
      // 0ac: aload 13
      // 0ae: invokevirtual a/Ag.p ()Z
      // 0b1: ifeq 0fd
      // 0b4: goto 0c1
      // 0b7: ldc2_w -4500467485041632603
      // 0ba: lload 3
      // 0bb: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: aload 0
      // 0c2: aload 1
      // 0c3: lload 7
      // 0c5: bipush -1
      // 0c6: aload 13
      // 0c8: aload 2
      // 0c9: bipush 5
      // 0ca: anewarray 4
      // 0cd: dup_x1
      // 0ce: swap
      // 0cf: bipush 4
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x1
      // 0d3: swap
      // 0d4: bipush 3
      // 0d5: swap
      // 0d6: aastore
      // 0d7: dup_x1
      // 0d8: swap
      // 0d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0dc: bipush 2
      // 0dd: swap
      // 0de: aastore
      // 0df: dup_x2
      // 0e0: dup_x2
      // 0e1: pop
      // 0e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e5: bipush 1
      // 0e6: swap
      // 0e7: aastore
      // 0e8: dup_x1
      // 0e9: swap
      // 0ea: bipush 0
      // 0eb: swap
      // 0ec: aastore
      // 0ed: invokevirtual a/CER.j ([Ljava/lang/Object;)V
      // 0f0: goto 0fd
      // 0f3: ldc2_w -4500467485041632603
      // 0f6: lload 3
      // 0f7: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: iload 9
      // 0ff: ifne 091
      // 102: iload 10
      // 104: ifeq 112
      // 107: return
      // 108: ldc2_w -4500467485041632603
      // 10b: lload 3
      // 10c: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: aload 1
      // 113: invokevirtual a/re.l6 ()La/CEP;
      // 116: invokevirtual a/CEP.mg ()Ljava/util/List;
      // 119: astore 12
      // 11b: bipush 0
      // 11c: istore 13
      // 11e: iload 13
      // 120: aload 12
      // 122: invokeinterface java/util/List.size ()I 1
      // 127: if_icmpge 18d
      // 12a: aload 12
      // 12c: iload 13
      // 12e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 133: checkcast a/Cj
      // 136: invokevirtual a/Cj.B ()Z
      // 139: ifeq 185
      // 13c: aload 0
      // 13d: aload 1
      // 13e: iload 13
      // 140: aload 2
      // 141: bipush 0
      // 142: lload 5
      // 144: fconst_0
      // 145: bipush 6
      // 147: anewarray 4
      // 14a: dup_x1
      // 14b: swap
      // 14c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 14f: bipush 5
      // 150: swap
      // 151: aastore
      // 152: dup_x2
      // 153: dup_x2
      // 154: pop
      // 155: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 158: bipush 4
      // 159: swap
      // 15a: aastore
      // 15b: dup_x1
      // 15c: swap
      // 15d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 160: bipush 3
      // 161: swap
      // 162: aastore
      // 163: dup_x1
      // 164: swap
      // 165: bipush 2
      // 166: swap
      // 167: aastore
      // 168: dup_x1
      // 169: swap
      // 16a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16d: bipush 1
      // 16e: swap
      // 16f: aastore
      // 170: dup_x1
      // 171: swap
      // 172: bipush 0
      // 173: swap
      // 174: aastore
      // 175: invokevirtual a/CER.d ([Ljava/lang/Object;)V
      // 178: goto 185
      // 17b: ldc2_w -4500467485041632603
      // 17e: lload 3
      // 17f: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: iinc 13 1
      // 188: iload 9
      // 18a: ifne 11e
      // 18d: return
      // try (23 -> 70): 71 java/lang/MatchException
      // try (90 -> 95): 96 java/lang/MatchException
      // try (92 -> 137): 138 java/lang/MatchException
      // try (144 -> 147): 147 java/lang/MatchException
      // try (161 -> 212): 213 java/lang/MatchException
   }

   public void N(re var1, Gz var2) {
      long var3 = d ^ 85717777291086L;
      long var5 = var3 ^ 21395949745289L;
      long var7 = var3 ^ 30721937851062L;
      boolean var10000 = b<"ñ">(4198138801918735157L, var3);
      List var10 = var1.properties().UU().oW();
      boolean var9 = var10000;

      for (pD var12 : var10) {
         try {
            if (var12.properties().fJ()) {
               Object[] var10010 = new Object[]{null, null, null, null, null, null, 0.0F, null};
               var10010[5] = 0;
               var10010[4] = var2;
               var10010[3] = -1;
               var10010[2] = var12;
               var10010[1] = var7;
               var10010[0] = var1;
               this.V(var10010);
            }
         } catch (MatchException var19) {
            throw b<"ñ">(var19, 4197684393534103919L, var3);
         }

         if (var9) {
            break;
         }
      }

      for (Ag var13 : var1.properties().UU().o6()) {
         try {
            if (var13.p()) {
               Object[] var10007 = new Object[]{null, var1, var13, -1, var2};
               var10007[0] = var5;
               this.I(var10007);
            }
         } catch (MatchException var18) {
            throw b<"ñ">(var18, 4197684393534103919L, var3);
         }

         if (var9) {
            break;
         }
      }

      List var22 = var1.l6().mg();
      int var23 = 0;

      while (var23 < var22.size()) {
         Object var24 = var22.get(var23);

         label60:
         while (true) {
            for (pD var16 : ((Cj)var24).yv()) {
               var24 = var16;
               if (var9) {
                  continue label60;
               }

               try {
                  if (((pD)var24).properties().fJ()) {
                     Object[] var25 = new Object[]{null, null, null, null, null, null, 0.0F, null};
                     var25[5] = 0;
                     var25[4] = var2;
                     var25[3] = var23;
                     var25[2] = var16;
                     var25[1] = var7;
                     var25[0] = var1;
                     this.V(var25);
                  }
               } catch (MatchException var17) {
                  throw b<"ñ">(var17, 4197684393534103919L, var3);
               }

               if (var9) {
                  break;
               }
            }

            var23++;
            if (var9) {
               return;
            }
            break;
         }
      }
   }

   private void I(Object[] var1) {
      Ag var5 = (Ag)var1[2];
      re var4 = (re)var1[1];
      long var6 = (Long)var1[0];
      int var3 = (Integer)var1[3];
      Gz var2 = (Gz)var1[4];
      var6 = d ^ var6;
      long var8 = var6 ^ 924418436319L;
      long var10 = var6 ^ 122946529401650L;
      pD var10003 = var5.jP();
      int var10006 = this.B(new Object[]{var5, var8});
      Object[] var10010 = new Object[]{null, null, null, null, null, null, this.T(new Object[]{var5, var2}), null};
      var10010[5] = var10006;
      var10010[4] = var2;
      var10010[3] = var3;
      var10010[2] = var10003;
      var10010[1] = var10;
      var10010[0] = var4;
      this.V(var10010);
   }

   private void j(Object[] var1) {
      re var7 = (re)var1[0];
      Ag var3 = (Ag)var1[3];
      long var5 = (Long)var1[1];
      int var4 = (Integer)var1[2];
      Gz var2 = (Gz)var1[4];
      var5 = d ^ var5;
      long var8 = var5 ^ 22354747414721L;
      long var10 = var5 ^ 80059563293238L;
      int var10004 = this.B(new Object[]{var3, var8});
      Object[] var10008 = new Object[]{null, null, null, null, null, this.T(new Object[]{var3, var2})};
      var10008[4] = var10;
      var10008[3] = var10004;
      var10008[2] = var2;
      var10008[1] = var4;
      var10008[0] = var7;
      this.d(var10008);
   }

   private int B(Object[] var1) {
      long var2 = (Long)var1[1];
      var2 = d ^ var2;

      try {
         switch (mI.w[((Ag)var1[0]).jo().DU().ordinal()]) {
            case 1:
               return 1;
            case 2:
               return 2;
            case 3:
               return 3;
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var4) {
         throw b<"ñ">(var4, 2456493787444623673L, var2);
      }
   }

   private float T(Object[] var1) {
      Gz var3 = (Gz)var1[1];
      return (float)((Ag)var1[0]).jo().Nk().T() * this.S(new Object[]{var3});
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
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast a/Gz
      // 007: astore 7
      // 009: dup
      // 00a: bipush 6
      // 00c: aaload
      // 00d: checkcast java/lang/Float
      // 010: invokevirtual java/lang/Float.floatValue ()F
      // 013: fstore 4
      // 015: dup
      // 016: bipush 5
      // 017: aaload
      // 018: checkcast java/lang/Integer
      // 01b: invokevirtual java/lang/Integer.intValue ()I
      // 01e: istore 8
      // 020: dup
      // 021: bipush 0
      // 022: aaload
      // 023: checkcast a/re
      // 026: astore 6
      // 028: dup
      // 029: bipush 1
      // 02a: aaload
      // 02b: checkcast java/lang/Long
      // 02e: invokevirtual java/lang/Long.longValue ()J
      // 031: lstore 2
      // 032: dup
      // 033: bipush 2
      // 034: aaload
      // 035: checkcast a/pD
      // 038: astore 10
      // 03a: dup
      // 03b: bipush 3
      // 03c: aaload
      // 03d: checkcast java/lang/Integer
      // 040: invokevirtual java/lang/Integer.intValue ()I
      // 043: istore 9
      // 045: pop
      // 046: getstatic a/CER.d J
      // 049: lload 2
      // 04a: lxor
      // 04b: lstore 2
      // 04c: lload 2
      // 04d: dup2
      // 04e: ldc2_w 32303571016871
      // 051: lxor
      // 052: lstore 11
      // 054: pop2
      // 055: ldc2_w -3028190969348776818
      // 058: lload 2
      // 059: invokedynamic ñ (JJ)Z bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: istore 13
      // 060: aload 10
      // 062: invokeinterface a/pD.properties ()La/m; 1
      // 067: invokevirtual a/m.fJ ()Z
      // 06a: ifne 078
      // 06d: return
      // 06e: ldc2_w -3028012059632546092
      // 071: lload 2
      // 072: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: invokestatic a/ia.N ()La/ia;
      // 07b: invokeinterface a/ia.K ()La/pX; 1
      // 080: astore 14
      // 082: iload 13
      // 084: aload 14
      // 086: getstatic a/n_.e La/n_;
      // 089: invokeinterface a/pX.t (La/n_;)La/rq; 2
      // 08e: astore 15
      // 090: ifne 0d4
      // 093: aload 15
      // 095: ifnonnull 0b0
      // 098: goto 0a5
      // 09b: ldc2_w -3028012059632546092
      // 09e: lload 2
      // 09f: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: return
      // 0a6: ldc2_w -3028012059632546092
      // 0a9: lload 2
      // 0aa: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: getstatic a/CER.Y La/jI;
      // 0b3: aload 15
      // 0b5: invokeinterface a/jI.f (La/rq;)V 2
      // 0ba: getstatic a/CER.M La/jI;
      // 0bd: aload 15
      // 0bf: invokeinterface a/jI.f (La/rq;)V 2
      // 0c4: getstatic a/CER.Y La/jI;
      // 0c7: invokeinterface a/jI.r ()V 1
      // 0cc: getstatic a/CER.M La/jI;
      // 0cf: invokeinterface a/jI.r ()V 1
      // 0d4: aload 0
      // 0d5: aload 6
      // 0d7: invokevirtual a/CER.A (La/re;)La/rD;
      // 0da: astore 16
      // 0dc: aload 16
      // 0de: invokevirtual a/rD.f ()La/ls;
      // 0e1: astore 17
      // 0e3: aload 6
      // 0e5: invokevirtual a/re.l6 ()La/CEP;
      // 0e8: invokevirtual a/CEP.Zp ()D
      // 0eb: ldc2_w 0.5
      // 0ee: dmul
      // 0ef: dstore 18
      // 0f1: aload 14
      // 0f3: getstatic a/CER.Y La/jI;
      // 0f6: aload 0
      // 0f7: aload 6
      // 0f9: lload 11
      // 0fb: iload 9
      // 0fd: aload 7
      // 0ff: iload 8
      // 101: fload 4
      // 103: invokedynamic run (La/CER;La/re;JILa/Gz;IF)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/CER.lambda$renderPaint$0 (La/re;JILa/Gz;IF)V, ()V ]
      // 108: invokeinterface a/pX.S (La/rq;Ljava/lang/Runnable;)V 3
      // 10d: aload 14
      // 10f: getstatic a/CER.M La/jI;
      // 112: aload 0
      // 113: aload 17
      // 115: dload 18
      // 117: aload 7
      // 119: aload 10
      // 11b: invokedynamic run (La/CER;La/ls;DLa/Gz;La/pD;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/CER.lambda$renderPaint$1 (La/ls;DLa/Gz;La/pD;)V, ()V ]
      // 120: invokeinterface a/pX.S (La/rq;Ljava/lang/Runnable;)V 3
      // 125: aload 0
      // 126: getfield a/CER.U La/Hx;
      // 129: getstatic a/CER.M La/jI;
      // 12c: getstatic a/CER.Y La/jI;
      // 12f: bipush 0
      // 130: invokestatic a/Ts.l (La/rq;La/rq;Z)La/Ts;
      // 133: aload 15
      // 135: aload 1
      // 136: bipush 7
      // 138: aaload
      // 139: checkcast a/rq
      // 13c: aload 10
      // 13e: invokeinterface a/pD.properties ()La/m; 1
      // 143: invokevirtual a/m.Ci ()La/KO;
      // 146: dconst_1
      // 147: invokevirtual a/Hx.S (La/Ts;La/rq;La/rq;La/KO;D)V
      // 14a: return
      // try (55 -> 60): 60 java/lang/MatchException
      // try (72 -> 75): 76 java/lang/MatchException
      // try (73 -> 81): 81 java/lang/MatchException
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
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/Gz
      // 007: astore 3
      // 008: dup
      // 009: bipush 5
      // 00a: aaload
      // 00b: checkcast java/lang/Float
      // 00e: invokevirtual java/lang/Float.floatValue ()F
      // 011: fstore 4
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast a/re
      // 019: astore 5
      // 01b: dup
      // 01c: bipush 4
      // 01d: aaload
      // 01e: checkcast java/lang/Long
      // 021: invokevirtual java/lang/Long.longValue ()J
      // 024: lstore 6
      // 026: dup
      // 027: bipush 3
      // 028: aaload
      // 029: checkcast java/lang/Integer
      // 02c: invokevirtual java/lang/Integer.intValue ()I
      // 02f: istore 2
      // 030: pop
      // 031: getstatic a/CER.d J
      // 034: lload 6
      // 036: lxor
      // 037: lstore 6
      // 039: lload 6
      // 03b: dup2
      // 03c: ldc2_w 122592510351753
      // 03f: lxor
      // 040: lstore 9
      // 042: pop2
      // 043: ldc2_w -4547641830699726444
      // 046: lload 6
      // 048: invokedynamic ñ (JJ)Z bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: new a/FU
      // 050: dup
      // 051: aload 0
      // 052: aload 5
      // 054: invokevirtual a/CER.A (La/re;)La/rD;
      // 057: aload 5
      // 059: invokevirtual a/re.l6 ()La/CEP;
      // 05c: invokevirtual a/CEP.Zp ()D
      // 05f: d2f
      // 060: aload 1
      // 061: bipush 1
      // 062: aaload
      // 063: checkcast java/lang/Integer
      // 066: invokevirtual java/lang/Integer.intValue ()I
      // 069: aload 0
      // 06a: aload 3
      // 06b: bipush 1
      // 06c: anewarray 4
      // 06f: dup_x1
      // 070: swap
      // 071: bipush 0
      // 072: swap
      // 073: aastore
      // 074: invokevirtual a/CER.m ([Ljava/lang/Object;)La/iC;
      // 077: invokespecial a/FU.<init> (La/rD;FILa/iC;)V
      // 07a: astore 12
      // 07c: aload 12
      // 07e: invokevirtual a/FU.dC ()La/rD;
      // 081: invokevirtual a/rD.p ()La/gP;
      // 084: astore 13
      // 086: istore 11
      // 088: aload 0
      // 089: getfield a/CER.y Ljava/util/List;
      // 08c: invokeinterface java/util/List.clear ()V 1
      // 091: bipush 0
      // 092: istore 14
      // 094: iload 14
      // 096: aload 13
      // 098: invokevirtual a/gP.z ()I
      // 09b: if_icmpge 137
      // 09e: iload 11
      // 0a0: lconst_1
      // 0a1: lload 6
      // 0a3: lcmp
      // 0a4: ifge 145
      // 0a7: ifne 143
      // 0aa: aload 12
      // 0ac: iload 14
      // 0ae: invokevirtual a/FU.q (I)Z
      // 0b1: lload 6
      // 0b3: lconst_0
      // 0b4: lcmp
      // 0b5: ifle 10d
      // 0b8: iload 11
      // 0ba: ifne 10d
      // 0bd: goto 0cb
      // 0c0: ldc2_w -4548525049064924210
      // 0c3: lload 6
      // 0c5: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: ifeq 12f
      // 0ce: goto 0dc
      // 0d1: ldc2_w -4548525049064924210
      // 0d4: lload 6
      // 0d6: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 0
      // 0dd: getfield a/CER.y Ljava/util/List;
      // 0e0: aload 13
      // 0e2: iload 14
      // 0e4: iload 11
      // 0e6: ifne 126
      // 0e9: goto 0f7
      // 0ec: ldc2_w -4548525049064924210
      // 0ef: lload 6
      // 0f1: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: invokevirtual a/gP.B (I)La/L4;
      // 0fa: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 0ff: goto 10d
      // 102: ldc2_w -4548525049064924210
      // 105: lload 6
      // 107: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: ifne 12f
      // 110: aload 0
      // 111: getfield a/CER.y Ljava/util/List;
      // 114: aload 13
      // 116: iload 14
      // 118: goto 126
      // 11b: ldc2_w -4548525049064924210
      // 11e: lload 6
      // 120: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: invokevirtual a/gP.B (I)La/L4;
      // 129: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 12e: pop
      // 12f: iinc 14 1
      // 132: iload 11
      // 134: ifeq 094
      // 137: ldc2_w 7536364704187256884
      // 13a: lload 6
      // 13c: lcmp
      // 13d: ifle 09e
      // 140: bipush 0
      // 141: istore 14
      // 143: iload 14
      // 145: lload 6
      // 147: lconst_1
      // 148: lcmp
      // 149: iflt 19d
      // 14c: aload 0
      // 14d: getfield a/CER.y Ljava/util/List;
      // 150: invokeinterface java/util/List.size ()I 1
      // 155: if_icmpge 1b5
      // 158: aload 0
      // 159: aload 12
      // 15b: aload 0
      // 15c: getfield a/CER.y Ljava/util/List;
      // 15f: iload 14
      // 161: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 166: checkcast a/CNo
      // 169: iload 2
      // 16a: lload 9
      // 16c: fload 4
      // 16e: bipush 5
      // 16f: anewarray 4
      // 172: dup_x1
      // 173: swap
      // 174: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 177: bipush 4
      // 178: swap
      // 179: aastore
      // 17a: dup_x2
      // 17b: dup_x2
      // 17c: pop
      // 17d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 180: bipush 3
      // 181: swap
      // 182: aastore
      // 183: dup_x1
      // 184: swap
      // 185: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 188: bipush 2
      // 189: swap
      // 18a: aastore
      // 18b: dup_x1
      // 18c: swap
      // 18d: bipush 1
      // 18e: swap
      // 18f: aastore
      // 190: dup_x1
      // 191: swap
      // 192: bipush 0
      // 193: swap
      // 194: aastore
      // 195: invokevirtual a/CER.s ([Ljava/lang/Object;)V
      // 198: iload 11
      // 19a: iinc 14 1
      // 19d: ifeq 143
      // 1a0: lconst_1
      // 1a1: lload 6
      // 1a3: lcmp
      // 1a4: ifge 143
      // 1a7: goto 1b5
      // 1aa: ldc2_w -4548525049064924210
      // 1ad: lload 6
      // 1af: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: return
      // try (83 -> 98): 99 java/lang/MatchException
      // try (89 -> 104): 105 java/lang/MatchException
      // try (103 -> 115): 116 java/lang/MatchException
      // try (109 -> 122): 123 java/lang/MatchException
      // try (127 -> 132): 133 java/lang/MatchException
      // try (149 -> 203): 208 java/lang/MatchException
   }

   private void s(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/CNo
      // 011: astore 6
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 4
      // 01e: dup
      // 01f: bipush 0
      // 020: aaload
      // 021: checkcast a/FU
      // 024: astore 5
      // 026: dup
      // 027: bipush 4
      // 028: aaload
      // 029: checkcast java/lang/Float
      // 02c: invokevirtual java/lang/Float.floatValue ()F
      // 02f: fstore 7
      // 031: pop
      // 032: getstatic a/CER.d J
      // 035: lload 2
      // 036: lxor
      // 037: lstore 2
      // 038: lload 2
      // 039: dup2
      // 03a: ldc2_w 101239294840316
      // 03d: lxor
      // 03e: lstore 8
      // 040: dup2
      // 041: ldc2_w 66880147769813
      // 044: lxor
      // 045: dup2
      // 046: bipush 32
      // 048: lushr
      // 049: l2i
      // 04a: istore 10
      // 04c: dup2
      // 04d: bipush 32
      // 04f: lshl
      // 050: bipush 48
      // 052: lushr
      // 053: l2i
      // 054: istore 11
      // 056: dup2
      // 057: bipush 48
      // 059: lshl
      // 05a: bipush 48
      // 05c: lushr
      // 05d: l2i
      // 05e: istore 12
      // 060: pop2
      // 061: pop2
      // 062: ldc2_w 8387831105438039312
      // 065: lload 2
      // 066: invokedynamic ñ (JJ)Z bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: aload 5
      // 06d: invokevirtual a/FU.dC ()La/rD;
      // 070: invokevirtual a/rD.p ()La/gP;
      // 073: astore 14
      // 075: bipush 0
      // 076: istore 15
      // 078: istore 13
      // 07a: bipush 0
      // 07b: istore 16
      // 07d: iload 16
      // 07f: aload 14
      // 081: invokevirtual a/gP.z ()I
      // 084: if_icmpge 0e0
      // 087: iload 13
      // 089: lload 2
      // 08a: lconst_1
      // 08b: lcmp
      // 08c: iflt 099
      // 08f: ifne 119
      // 092: aload 5
      // 094: iload 16
      // 096: invokevirtual a/FU.q (I)Z
      // 099: lconst_0
      // 09a: lload 2
      // 09b: lcmp
      // 09c: ifgt 0dd
      // 09f: ifeq 0d8
      // 0a2: goto 0af
      // 0a5: ldc2_w 8386947958472470346
      // 0a8: lload 2
      // 0a9: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 14
      // 0b1: iload 16
      // 0b3: invokevirtual a/gP.B (I)La/L4;
      // 0b6: aload 6
      // 0b8: if_acmpne 0d8
      // 0bb: goto 0c8
      // 0be: ldc2_w 8386947958472470346
      // 0c1: lload 2
      // 0c2: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: iinc 15 1
      // 0cb: goto 0d8
      // 0ce: ldc2_w 8386947958472470346
      // 0d1: lload 2
      // 0d2: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: iinc 16 1
      // 0db: iload 13
      // 0dd: ifeq 07d
      // 0e0: lconst_0
      // 0e1: lload 2
      // 0e2: lcmp
      // 0e3: ifge 087
      // 0e6: invokestatic a/ia.N ()La/ia;
      // 0e9: invokeinterface a/ia.K ()La/pX; 1
      // 0ee: getstatic a/n_.e La/n_;
      // 0f1: iload 15
      // 0f3: bipush 4
      // 0f4: imul
      // 0f5: aload 0
      // 0f6: aload 14
      // 0f8: lload 8
      // 0fa: aload 5
      // 0fc: aload 6
      // 0fe: invokedynamic accept (La/CER;La/gP;JLa/FU;La/CNo;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/CER.lambda$renderGlyphs$0 (La/gP;JLa/FU;La/CNo;La/B7;)V, (La/B7;)V ]
      // 103: aload 6
      // 105: iload 10
      // 107: iload 11
      // 109: iload 12
      // 10b: iload 4
      // 10d: fload 7
      // 10f: invokedynamic accept (La/CNo;IIIIF)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/CER.lambda$renderGlyphs$1 (La/CNo;IIIIFLa/So;)V, (La/So;)V ]
      // 114: invokeinterface a/pX.v (La/n_;ILjava/util/function/Consumer;Ljava/util/function/Consumer;)V 5
      // 119: return
      // try (79 -> 93): 94 java/lang/MatchException
      // try (85 -> 103): 104 java/lang/MatchException
      // try (98 -> 109): 110 java/lang/MatchException
   }

   private void S(Object[] var1) {
      int var4 = (Integer)var1[2];
      B7 var3 = (B7)var1[0];
      FU var2 = (FU)var1[1];
      gP var5 = var2.dC().p();
      k_ var6 = var5.i(var4);
      iC var7 = var2.sx();
      float var8 = var2.Ke();
      float var9 = (float)(var6.FY() * var8);
      float var10 = (float)(var6.Fl() * var8);
      float var11 = var5.H(var4) + (float)(var6.Fu() * var8);
      float var12 = var2.dC().Y(var4) - (float)(var6.Fq() * var8);
      int var13 = od.T.m();
      Object[] var10005 = new Object[]{null, null, null, var12};
      var10005[2] = var11;
      var10005[1] = var7;
      var10005[0] = var3;
      B(var10005).P(var6.YC(), var6.Yl()).v(var13);
      var10005 = new Object[]{null, null, null, var12 + var10};
      var10005[2] = var11;
      var10005[1] = var7;
      var10005[0] = var3;
      B(var10005).P(var6.YC(), var6.Yy()).v(var13);
      float var10002 = var11 + var9;
      var10005 = new Object[]{null, null, null, var12 + var10};
      var10005[2] = var10002;
      var10005[1] = var7;
      var10005[0] = var3;
      B(var10005).P(var6.YN(), var6.Yy()).v(var13);
      var10002 = var11 + var9;
      var10005 = new Object[]{null, null, null, var12};
      var10005[2] = var10002;
      var10005[1] = var7;
      var10005[0] = var3;
      B(var10005).P(var6.YN(), var6.Yl()).v(var13);
   }

   private static B7 B(Object[] var0) {
      float var1 = (Float)var0[2];
      float var2 = (Float)var0[3];
      iC var4 = (iC)var0[1];
      return ((B7)var0[0]).h(var4.S() * var1 + (var4.o() * var2 + var4.q()), var4.O() * var1 + (var4.J() * var2 + var4.z()), 0.0F);
   }

   public rD A(re var1) {
      return m.a(var1.l6());
   }

   private static boolean n(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 4
      // 16: dup
      // 17: bipush 2
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 3
      // 20: pop
      // 21: getstatic a/CER.d J
      // 24: lload 1
      // 25: lxor
      // 26: lstore 1
      // 27: ldc2_w -3476063334761855307
      // 2a: lload 1
      // 2b: invokedynamic ñ (JJ)Z bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: istore 5
      // 32: iload 3
      // 33: iload 5
      // 35: ifne 7c
      // 38: bipush -1
      // 39: if_icmpeq 6e
      // 3c: goto 49
      // 3f: ldc2_w -3476381334871878417
      // 42: lload 1
      // 43: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: iload 3
      // 4a: iload 5
      // 4c: ifne 7c
      // 4f: goto 5c
      // 52: ldc2_w -3476381334871878417
      // 55: lload 1
      // 56: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: iload 4
      // 5e: if_icmpne 7f
      // 61: goto 6e
      // 64: ldc2_w -3476381334871878417
      // 67: lload 1
      // 68: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: bipush 1
      // 6f: goto 7c
      // 72: ldc2_w -3476381334871878417
      // 75: lload 1
      // 76: invokedynamic ñ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/CER.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: goto 80
      // 7f: bipush 0
      // 80: ireturn
      // try (28 -> 33): 34 java/lang/MatchException
      // try (31 -> 41): 42 java/lang/MatchException
      // try (38 -> 48): 49 java/lang/MatchException
      // try (46 -> 54): 55 java/lang/MatchException
   }

   private List U(Object[] var1) {
      ls var2 = (ls)var1[0];
      pL var3 = new pL(var2.UO(), var2.Ui());
      pL var4 = new pL(var2.UW(), var2.Ui());
      pL var5 = new pL(var2.UW(), var2.Us());
      pL var6 = new pL(var2.UO(), var2.Us());
      return List.of(var3, var6, var5, var3, var5, var4);
   }

   private float S(Object[] var1) {
      Gz var2 = (Gz)var1[0];
      double var3 = Math.hypot(var2.p(), var2.q());
      double var5 = Math.hypot(var2.P(), var2.D());
      return (float)((var3 + var5) * 0.5);
   }

   private iC m(Object[] var1) {
      return new iC(this.N).l((Gz)var1[0]);
   }

   private iC W(Object[] var1) {
      return this.I.U(this.N).l((CNk)var1[0]);
   }

   public static void X() {
      m.p();
      Y.Q();
      M.Q();
   }

   static {
      a();
      long var11 = d ^ 54159884715683L;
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
      String var17 = "\u0091ð\u008fÇ\u0099Ï+®C\u0019\u0095Y¶sºLT\u009að\u0003¶Ûc  \u0010\u0086®\u00adÖ\u008e²\u0018{i\u0087ÛB\u001b\u00ad\u0093£\u0011¢9Ìy`B\u0006\u0015ôÙBÔ;p\u0010\tj\\@\r\u009b*·G\\ûùjãÀ\\ nÃßÇÎªÕ\u008d-\\À`\r\u0000\u0085\u0083g\u000e\u0082±p¿,\u0019ú%Î\"C ê+";
      int var19 = "\u0091ð\u008fÇ\u0099Ï+®C\u0019\u0095Y¶sºLT\u009að\u0003¶Ûc  \u0010\u0086®\u00adÖ\u008e²\u0018{i\u0087ÛB\u001b\u00ad\u0093£\u0011¢9Ìy`B\u0006\u0015ôÙBÔ;p\u0010\tj\\@\r\u009b*·G\\ûùjãÀ\\ nÃßÇÎªÕ\u008d-\\À`\r\u0000\u0085\u0083g\u000e\u0082±p¿,\u0019ú%Î\"C ê+"
         .length();
      char var16 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     e = var20;
                     f = new ConcurrentHashMap();
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)(var11 << var2 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[5];
                     int var4 = 0;
                     String var5 = "oC\"\u0091[d=.zZ\u0092\u0097Q3í\u0017Y½aÉLïâ¶";
                     int var6 = "oC\"\u0091[d=.zZ\u0092\u0097Q3í\u0017Y½aÉLïâ¶".length();
                     byte var3 = 0;

                     label36:
                     while (true) {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        long[] var28 = var0;
                        var10001 = var4++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var3 >= var6) {
                                    L = (int)var0[2];
                                    O = (int)var0[3];
                                    Z = (int)var0[0];
                                    D = (int)var0[4];
                                    v = (int)var0[1];
                                    Y = ia.N().K().A(ef.f, false);
                                    M = ia.N().K().A(ef.U, false);
                                    m = new yz(new NC());
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var3 < var6) {
                                    continue label36;
                                 }

                                 var5 = "=fL¿'ò\u001e\u009fj\u009f\u0085«\u008a\u000f0T";
                                 var6 = "=fL¿'ò\u001e\u009fj\u009f\u0085«\u008a\u000f0T".length();
                                 var3 = 0;
                           }

                           byte var34 = var3;
                           var3 += 8;
                           var7 = var5.substring(var34, var3).getBytes("ISO-8859-1");
                           var28 = var0;
                           var10001 = var4++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "ës~§¶ÛÌ´\u009aÛÍcçÖ\\æit\u0088\u000bÉ\u0083*\u0011[Ñ\u001e\u001319üi ÷I@%æ\u0093D\\\u0095ñD*Ì_Ü\u0014_M\u001f1\u008eÃ\u0083\u001aKgñ6ù8$\"";
                  var19 = "ës~§¶ÛÌ´\u009aÛÍcçÖ\\æit\u0088\u000bÉ\u0083*\u0011[Ñ\u001e\u001319üi ÷I@%æ\u0093D\\\u0095ñD*Ì_Ü\u0014_M\u001f1\u008eÃ\u0083\u001aKgñ6ù8$\""
                     .length();
                  var16 = ' ';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11804;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = f.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])g.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/CER", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = e[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = f.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/CER" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 43;
         case 1 -> 51;
         case 2 -> 41;
         case 3 -> 11;
         case 4 -> 58;
         case 5 -> 52;
         case 6 -> 18;
         case 7 -> 30;
         case 8 -> 2;
         case 9 -> 8;
         case 10 -> 48;
         case 11 -> 1;
         case 12 -> 38;
         case 13 -> 15;
         case 14 -> 40;
         case 15 -> 27;
         case 16 -> 14;
         case 17 -> 32;
         case 18 -> 17;
         case 19 -> 55;
         case 20 -> 54;
         case 21 -> 23;
         case 22 -> 22;
         case 23 -> 63;
         case 24 -> 62;
         case 25 -> 61;
         case 26 -> 6;
         case 27 -> 57;
         case 28 -> 5;
         case 29 -> 50;
         case 30 -> 25;
         case 31 -> 35;
         case 32 -> 21;
         case 33 -> 37;
         case 34 -> 13;
         case 35 -> 19;
         case 36 -> 60;
         case 37 -> 12;
         case 38 -> 4;
         case 39 -> 53;
         case 40 -> 47;
         case 41 -> 0;
         case 42 -> 44;
         case 43 -> 59;
         case 44 -> 46;
         case 45 -> 45;
         case 46 -> 31;
         case 47 -> 33;
         case 48 -> 49;
         case 49 -> 7;
         case 50 -> 42;
         case 51 -> 26;
         case 52 -> 20;
         case 53 -> 3;
         case 54 -> 29;
         case 55 -> 39;
         case 56 -> 56;
         case 57 -> 34;
         case 58 -> 28;
         case 59 -> 9;
         case 60 -> 10;
         case 61 -> 36;
         case 62 -> 16;
         default -> 24;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "FBW\n[";
      h[1] = "I)\b32dB&\u0019|QiW+\u0016\u0017dkF8\n;sf";
      h[2] = "<\u00047>";
      h[3] = boolean.class;
      i[3] = "java/lang/Boolean";
      h[4] = "jAk\u001e";
      h[5] = void.class;
      i[5] = "java/lang/Void";
      h[6] = "(2t\u0002y&#=eM\u0018((6a\u0017";
      h[7] = "!v\u001fh1V|}\u0000gRv\u001bv_m7Wv._q16";
      h[8] = "\u0015<T&y9\u001f}\u0006Ij\t\u0000w\u0019u>9\u001a%\u0004I|8\u000fzTyfj\u0012F";
      h[9] = "P\u000f\u001d\u0016+0\r\u0004\u0002\u0019H\u001cj\u000f]\u0013-1\u0007W]\u000f+PQOY\u0001)mZM\u001c\rH";
      h[10] = "i~F\u0002;\u00074uY\rX\u0017S~\u0006\u0007=\u0006>&\u0006\u001b;g";
      h[11] = "-O[^`hqA\u0017G\u001dm\u0017\u0004\u001aHxlz\\\u001aT~\r";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, CER.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(457089862731391L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(457089862731391L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(457089862731391L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 164 && var8 != 211 && var8 != 242 && var8 != 'k') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 241) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 242) {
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
         throw new RuntimeException("a/CER" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
