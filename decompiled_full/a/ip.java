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

public non-sealed class ip implements IL {
   private static final int J;
   private final double[] a;
   private final oi[] C;
   private static final long b = odd.RN(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[30];
   private static final String[] g = new String[30];

   private ip(double[] var1, oi[] var2) {
      this.a = var1;
      this.C = var2;
   }

   public static ip S(double... param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ip.b J
      // 003: ldc2_w 24225069473720
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 34042702396296
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: aload 0
      // 011: arraylength
      // 012: ifeq 035
      // 015: aload 0
      // 016: arraylength
      // 017: sipush 4443
      // 01a: ldc2_w 5399823109230698956
      // 01d: lload 1
      // 01e: lxor
      // 01f: invokedynamic w (IJ)I bsm=a/ip.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: irem
      // 025: ifeq 04b
      // 028: goto 035
      // 02b: ldc2_w -800086203533376808
      // 02e: lload 1
      // 02f: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: athrow
      // 035: new java/lang/IllegalArgumentException
      // 038: dup
      // 039: aload 0
      // 03a: arraylength
      // 03b: pop
      // 03c: aconst_null
      // 03d: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 040: athrow
      // 041: ldc2_w -800086203533376808
      // 044: lload 1
      // 045: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 0
      // 04c: arraylength
      // 04d: sipush 4443
      // 050: ldc2_w 5399823109230698956
      // 053: lload 1
      // 054: lxor
      // 055: invokedynamic w (IJ)I bsm=a/ip.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: idiv
      // 05b: istore 5
      // 05d: iload 5
      // 05f: newarray 7
      // 061: astore 6
      // 063: iload 5
      // 065: anewarray 71
      // 068: astore 7
      // 06a: dconst_0
      // 06b: dstore 8
      // 06d: dconst_0
      // 06e: dstore 10
      // 070: bipush 0
      // 071: istore 12
      // 073: iload 12
      // 075: iload 5
      // 077: if_icmpge 0ea
      // 07a: iload 12
      // 07c: sipush 4443
      // 07f: ldc2_w 5399823109230698956
      // 082: lload 1
      // 083: lxor
      // 084: invokedynamic w (IJ)I bsm=a/ip.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: imul
      // 08a: istore 13
      // 08c: aload 0
      // 08d: iload 13
      // 08f: bipush 4
      // 090: iadd
      // 091: daload
      // 092: dstore 14
      // 094: aload 0
      // 095: iload 13
      // 097: bipush 5
      // 098: iadd
      // 099: daload
      // 09a: dstore 16
      // 09c: aload 6
      // 09e: iload 12
      // 0a0: dload 8
      // 0a2: dastore
      // 0a3: aload 7
      // 0a5: iload 12
      // 0a7: new a/oi
      // 0aa: dup
      // 0ab: new a/LS
      // 0ae: dup
      // 0af: dload 8
      // 0b1: aload 0
      // 0b2: iload 13
      // 0b4: daload
      // 0b5: aload 0
      // 0b6: iload 13
      // 0b8: bipush 2
      // 0b9: iadd
      // 0ba: daload
      // 0bb: dload 14
      // 0bd: invokespecial a/LS.<init> (DDDD)V
      // 0c0: new a/LS
      // 0c3: dup
      // 0c4: dload 10
      // 0c6: aload 0
      // 0c7: iload 13
      // 0c9: bipush 1
      // 0ca: iadd
      // 0cb: daload
      // 0cc: aload 0
      // 0cd: iload 13
      // 0cf: bipush 3
      // 0d0: iadd
      // 0d1: daload
      // 0d2: dload 16
      // 0d4: invokespecial a/LS.<init> (DDDD)V
      // 0d7: lload 3
      // 0d8: invokespecial a/oi.<init> (La/LS;La/LS;J)V
      // 0db: aastore
      // 0dc: dload 14
      // 0de: dstore 8
      // 0e0: dload 16
      // 0e2: dstore 10
      // 0e4: iinc 12 1
      // 0e7: goto 073
      // 0ea: dload 8
      // 0ec: dconst_1
      // 0ed: dcmpl
      // 0ee: ifne 105
      // 0f1: dload 10
      // 0f3: dconst_1
      // 0f4: dcmpl
      // 0f5: ifeq 11e
      // 0f8: goto 105
      // 0fb: ldc2_w -800086203533376808
      // 0fe: lload 1
      // 0ff: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: new java/lang/IllegalArgumentException
      // 108: dup
      // 109: dload 8
      // 10b: dload 10
      // 10d: pop2
      // 10e: pop2
      // 10f: aconst_null
      // 110: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 113: athrow
      // 114: ldc2_w -800086203533376808
      // 117: lload 1
      // 118: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: new a/ip
      // 121: dup
      // 122: aload 6
      // 124: aload 7
      // 126: invokespecial a/ip.<init> ([D[La/oi;)V
      // 129: areturn
      // try (10 -> 22): 23 java/lang/IllegalArgumentException
      // try (13 -> 35): 35 java/lang/IllegalArgumentException
      // try (128 -> 136): 137 java/lang/IllegalArgumentException
      // try (132 -> 150): 150 java/lang/IllegalArgumentException
   }

   @Override
   public double G(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ip.b J
      // 003: ldc2_w 91220109511837
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 86499679267896
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 68015141943674
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 132323543897247
      // 01b: lxor
      // 01c: lstore 9
      // 01e: pop2
      // 01f: ldc2_w -6358908225426425095
      // 022: lload 3
      // 023: invokedynamic u (JJ)I bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: istore 11
      // 02a: dload 1
      // 02b: iload 11
      // 02d: ifne 050
      // 030: invokestatic java/lang/Double.isNaN (D)Z
      // 033: ifeq 04f
      // 036: goto 043
      // 039: ldc2_w -6358870293080731139
      // 03c: lload 3
      // 03d: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: dload 1
      // 044: dreturn
      // 045: ldc2_w -6358870293080731139
      // 048: lload 3
      // 049: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: dload 1
      // 050: dconst_0
      // 051: iload 11
      // 053: ifne 0f5
      // 056: dcmpl
      // 057: ifle 0e1
      // 05a: goto 067
      // 05d: ldc2_w -6358870293080731139
      // 060: lload 3
      // 061: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: dload 1
      // 068: iload 11
      // 06a: ifne 0e2
      // 06d: goto 07a
      // 070: ldc2_w -6358870293080731139
      // 073: lload 3
      // 074: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: dconst_1
      // 07b: dcmpg
      // 07c: ifge 0e1
      // 07f: goto 08c
      // 082: ldc2_w -6358870293080731139
      // 085: lload 3
      // 086: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 0
      // 08d: getfield a/ip.C [La/oi;
      // 090: aload 0
      // 091: lload 7
      // 093: dload 1
      // 094: bipush 2
      // 095: anewarray 4
      // 098: dup_x2
      // 099: dup_x2
      // 09a: pop
      // 09b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 09e: bipush 1
      // 09f: swap
      // 0a0: aastore
      // 0a1: dup_x2
      // 0a2: dup_x2
      // 0a3: pop
      // 0a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a7: bipush 0
      // 0a8: swap
      // 0a9: aastore
      // 0aa: ldc2_w -6358155716287488349
      // 0ad: lload 3
      // 0ae: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: aaload
      // 0b4: lload 9
      // 0b6: dload 1
      // 0b7: bipush 2
      // 0b8: anewarray 4
      // 0bb: dup_x2
      // 0bc: dup_x2
      // 0bd: pop
      // 0be: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c1: bipush 1
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x2
      // 0c5: dup_x2
      // 0c6: pop
      // 0c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ca: bipush 0
      // 0cb: swap
      // 0cc: aastore
      // 0cd: ldc2_w -6358949729815353030
      // 0d0: lload 3
      // 0d1: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: dreturn
      // 0d7: ldc2_w -6358870293080731139
      // 0da: lload 3
      // 0db: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: dload 1
      // 0e2: iload 11
      // 0e4: ifne 176
      // 0e7: dconst_0
      // 0e8: goto 0f5
      // 0eb: ldc2_w -6358870293080731139
      // 0ee: lload 3
      // 0ef: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: dcmpg
      // 0f6: ifgt 175
      // 0f9: dload 1
      // 0fa: iload 11
      // 0fc: ifne 12d
      // 0ff: goto 10c
      // 102: ldc2_w -6358870293080731139
      // 105: lload 3
      // 106: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: dconst_0
      // 10d: dcmpl
      // 10e: ifne 12c
      // 111: goto 11e
      // 114: ldc2_w -6358870293080731139
      // 117: lload 3
      // 118: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: dconst_0
      // 11f: goto 174
      // 122: ldc2_w -6358870293080731139
      // 125: lload 3
      // 126: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: dconst_0
      // 12d: aload 0
      // 12e: getfield a/ip.C [La/oi;
      // 131: bipush 0
      // 132: aaload
      // 133: bipush 0
      // 134: anewarray 4
      // 137: ldc2_w -6358041448411554987
      // 13a: lload 3
      // 13b: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: lload 5
      // 142: dload 1
      // 143: bipush 4
      // 144: anewarray 4
      // 147: dup_x2
      // 148: dup_x2
      // 149: pop
      // 14a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 14d: bipush 3
      // 14e: swap
      // 14f: aastore
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 156: bipush 2
      // 157: swap
      // 158: aastore
      // 159: dup_x2
      // 15a: dup_x2
      // 15b: pop
      // 15c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 15f: bipush 1
      // 160: swap
      // 161: aastore
      // 162: dup_x2
      // 163: dup_x2
      // 164: pop
      // 165: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 168: bipush 0
      // 169: swap
      // 16a: aastore
      // 16b: ldc2_w -6358764032274272067
      // 16e: lload 3
      // 16f: invokedynamic u (Ljava/lang/Object;JJ)D bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: dreturn
      // 175: dload 1
      // 176: iload 11
      // 178: ifne 19c
      // 17b: dconst_1
      // 17c: dcmpl
      // 17d: ifne 19b
      // 180: goto 18d
      // 183: ldc2_w -6358870293080731139
      // 186: lload 3
      // 187: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: dconst_1
      // 18e: goto 1ef
      // 191: ldc2_w -6358870293080731139
      // 194: lload 3
      // 195: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: dconst_1
      // 19c: aload 0
      // 19d: bipush 0
      // 19e: anewarray 4
      // 1a1: ldc2_w -6358663876144419759
      // 1a4: lload 3
      // 1a5: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)La/oi; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: bipush 0
      // 1ab: anewarray 4
      // 1ae: ldc2_w -6358222764108051361
      // 1b1: lload 3
      // 1b2: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: dload 1
      // 1b8: dconst_1
      // 1b9: dsub
      // 1ba: lload 5
      // 1bc: dup2_x2
      // 1bd: pop2
      // 1be: bipush 4
      // 1bf: anewarray 4
      // 1c2: dup_x2
      // 1c3: dup_x2
      // 1c4: pop
      // 1c5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c8: bipush 3
      // 1c9: swap
      // 1ca: aastore
      // 1cb: dup_x2
      // 1cc: dup_x2
      // 1cd: pop
      // 1ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d1: bipush 2
      // 1d2: swap
      // 1d3: aastore
      // 1d4: dup_x2
      // 1d5: dup_x2
      // 1d6: pop
      // 1d7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1da: bipush 1
      // 1db: swap
      // 1dc: aastore
      // 1dd: dup_x2
      // 1de: dup_x2
      // 1df: pop
      // 1e0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1e3: bipush 0
      // 1e4: swap
      // 1e5: aastore
      // 1e6: ldc2_w -6358764032274272067
      // 1e9: lload 3
      // 1ea: invokedynamic u (Ljava/lang/Object;JJ)D bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: dreturn
      // try (22 -> 27): 28 java/lang/IllegalArgumentException
      // try (25 -> 34): 34 java/lang/IllegalArgumentException
      // try (39 -> 44): 45 java/lang/IllegalArgumentException
      // try (42 -> 52): 53 java/lang/IllegalArgumentException
      // try (49 -> 60): 61 java/lang/IllegalArgumentException
      // try (57 -> 112): 112 java/lang/IllegalArgumentException
      // try (117 -> 120): 121 java/lang/IllegalArgumentException
      // try (125 -> 130): 131 java/lang/IllegalArgumentException
      // try (127 -> 138): 139 java/lang/IllegalArgumentException
      // try (135 -> 145): 145 java/lang/IllegalArgumentException
      // try (196 -> 201): 202 java/lang/IllegalArgumentException
      // try (198 -> 208): 208 java/lang/IllegalArgumentException
   }

   @Override
   public double t(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ip.b J
      // 003: ldc2_w 53952417095856
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 43409368465929
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 103607810741591
      // 014: lxor
      // 015: lstore 7
      // 017: dup2
      // 018: ldc2_w 64677979867723
      // 01b: lxor
      // 01c: lstore 9
      // 01e: pop2
      // 01f: ldc2_w 859621623412250324
      // 022: lload 3
      // 023: invokedynamic u (JJ)I bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: istore 11
      // 02a: dload 1
      // 02b: iload 11
      // 02d: ifne 050
      // 030: invokestatic java/lang/Double.isNaN (D)Z
      // 033: ifeq 04f
      // 036: goto 043
      // 039: ldc2_w 859522117341625808
      // 03c: lload 3
      // 03d: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: dload 1
      // 044: dreturn
      // 045: ldc2_w 859522117341625808
      // 048: lload 3
      // 049: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: dload 1
      // 050: dconst_0
      // 051: iload 11
      // 053: ifne 180
      // 056: dcmpl
      // 057: ifle 17e
      // 05a: goto 067
      // 05d: ldc2_w 859522117341625808
      // 060: lload 3
      // 061: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: dload 1
      // 068: iload 11
      // 06a: ifne 17f
      // 06d: goto 07a
      // 070: ldc2_w 859522117341625808
      // 073: lload 3
      // 074: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: dconst_1
      // 07b: dcmpg
      // 07c: ifge 17e
      // 07f: goto 08c
      // 082: ldc2_w 859522117341625808
      // 085: lload 3
      // 086: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 0
      // 08d: lload 7
      // 08f: dload 1
      // 090: bipush 2
      // 091: anewarray 4
      // 094: dup_x2
      // 095: dup_x2
      // 096: pop
      // 097: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 09a: bipush 1
      // 09b: swap
      // 09c: aastore
      // 09d: dup_x2
      // 09e: dup_x2
      // 09f: pop
      // 0a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a3: bipush 0
      // 0a4: swap
      // 0a5: aastore
      // 0a6: ldc2_w 859669621011001998
      // 0a9: lload 3
      // 0aa: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: istore 12
      // 0b1: iload 12
      // 0b3: iload 11
      // 0b5: ifne 0f0
      // 0b8: ifle 154
      // 0bb: goto 0c8
      // 0be: ldc2_w 859522117341625808
      // 0c1: lload 3
      // 0c2: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: dload 1
      // 0c9: iload 11
      // 0cb: ifne 17d
      // 0ce: goto 0db
      // 0d1: ldc2_w 859522117341625808
      // 0d4: lload 3
      // 0d5: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: aload 0
      // 0dc: getfield a/ip.a [D
      // 0df: iload 12
      // 0e1: daload
      // 0e2: dcmpl
      // 0e3: goto 0f0
      // 0e6: ldc2_w 859522117341625808
      // 0e9: lload 3
      // 0ea: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: ifne 154
      // 0f3: aload 0
      // 0f4: getfield a/ip.C [La/oi;
      // 0f7: iload 12
      // 0f9: bipush 1
      // 0fa: isub
      // 0fb: aaload
      // 0fc: bipush 0
      // 0fd: anewarray 4
      // 100: ldc2_w 859417933622126149
      // 103: lload 3
      // 104: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: lload 9
      // 10b: dup2_x2
      // 10c: pop2
      // 10d: aload 0
      // 10e: getfield a/ip.C [La/oi;
      // 111: iload 12
      // 113: aaload
      // 114: bipush 0
      // 115: anewarray 4
      // 118: ldc2_w 860097868818952526
      // 11b: lload 3
      // 11c: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: bipush 3
      // 122: anewarray 4
      // 125: dup_x2
      // 126: dup_x2
      // 127: pop
      // 128: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 12b: bipush 2
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x2
      // 12f: dup_x2
      // 130: pop
      // 131: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 134: bipush 1
      // 135: swap
      // 136: aastore
      // 137: dup_x2
      // 138: dup_x2
      // 139: pop
      // 13a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13d: bipush 0
      // 13e: swap
      // 13f: aastore
      // 140: ldc2_w 860143972578655435
      // 143: lload 3
      // 144: invokedynamic u (Ljava/lang/Object;JJ)D bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: dreturn
      // 14a: ldc2_w 859522117341625808
      // 14d: lload 3
      // 14e: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: aload 0
      // 155: getfield a/ip.C [La/oi;
      // 158: iload 12
      // 15a: aaload
      // 15b: lload 5
      // 15d: dload 1
      // 15e: bipush 2
      // 15f: anewarray 4
      // 162: dup_x2
      // 163: dup_x2
      // 164: pop
      // 165: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 168: bipush 1
      // 169: swap
      // 16a: aastore
      // 16b: dup_x2
      // 16c: dup_x2
      // 16d: pop
      // 16e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 171: bipush 0
      // 172: swap
      // 173: aastore
      // 174: ldc2_w 859809370863457774
      // 177: lload 3
      // 178: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: dreturn
      // 17e: dload 1
      // 17f: dconst_0
      // 180: iload 11
      // 182: ifne 206
      // 185: dcmpg
      // 186: ifgt 1f2
      // 189: goto 196
      // 18c: ldc2_w 859522117341625808
      // 18f: lload 3
      // 190: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: dload 1
      // 197: iload 11
      // 199: ifne 1db
      // 19c: goto 1a9
      // 19f: ldc2_w 859522117341625808
      // 1a2: lload 3
      // 1a3: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: dconst_0
      // 1aa: dcmpl
      // 1ab: ifne 1de
      // 1ae: goto 1bb
      // 1b1: ldc2_w 859522117341625808
      // 1b4: lload 3
      // 1b5: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: athrow
      // 1bb: aload 0
      // 1bc: getfield a/ip.C [La/oi;
      // 1bf: bipush 0
      // 1c0: aaload
      // 1c1: bipush 0
      // 1c2: anewarray 4
      // 1c5: ldc2_w 860097868818952526
      // 1c8: lload 3
      // 1c9: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: goto 1db
      // 1d1: ldc2_w 859522117341625808
      // 1d4: lload 3
      // 1d5: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: athrow
      // 1db: goto 1f1
      // 1de: aload 0
      // 1df: getfield a/ip.C [La/oi;
      // 1e2: bipush 0
      // 1e3: aaload
      // 1e4: bipush 0
      // 1e5: anewarray 4
      // 1e8: ldc2_w 859854489021495160
      // 1eb: lload 3
      // 1ec: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: dreturn
      // 1f2: dload 1
      // 1f3: iload 11
      // 1f5: ifne 232
      // 1f8: dconst_1
      // 1f9: goto 206
      // 1fc: ldc2_w 859522117341625808
      // 1ff: lload 3
      // 200: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: athrow
      // 206: dcmpl
      // 207: ifne 235
      // 20a: aload 0
      // 20b: bipush 0
      // 20c: anewarray 4
      // 20f: ldc2_w 859095730438209660
      // 212: lload 3
      // 213: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)La/oi; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: bipush 0
      // 219: anewarray 4
      // 21c: ldc2_w 859417933622126149
      // 21f: lload 3
      // 220: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: goto 232
      // 228: ldc2_w 859522117341625808
      // 22b: lload 3
      // 22c: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: athrow
      // 232: goto 250
      // 235: aload 0
      // 236: bipush 0
      // 237: anewarray 4
      // 23a: ldc2_w 859095730438209660
      // 23d: lload 3
      // 23e: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)La/oi; bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: bipush 0
      // 244: anewarray 4
      // 247: ldc2_w 859745466199777394
      // 24a: lload 3
      // 24b: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/ip.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: dreturn
      // try (22 -> 27): 28 java/lang/IllegalArgumentException
      // try (25 -> 34): 34 java/lang/IllegalArgumentException
      // try (39 -> 44): 45 java/lang/IllegalArgumentException
      // try (42 -> 52): 53 java/lang/IllegalArgumentException
      // try (49 -> 60): 61 java/lang/IllegalArgumentException
      // try (88 -> 92): 93 java/lang/IllegalArgumentException
      // try (91 -> 100): 101 java/lang/IllegalArgumentException
      // try (97 -> 110): 111 java/lang/IllegalArgumentException
      // try (115 -> 166): 166 java/lang/IllegalArgumentException
      // try (198 -> 202): 203 java/lang/IllegalArgumentException
      // try (200 -> 210): 211 java/lang/IllegalArgumentException
      // try (207 -> 218): 219 java/lang/IllegalArgumentException
      // try (215 -> 232): 233 java/lang/IllegalArgumentException
      // try (248 -> 252): 253 java/lang/IllegalArgumentException
      // try (257 -> 270): 271 java/lang/IllegalArgumentException
   }

   private oi M(Object[] var1) {
      return this.C[this.C.length - 1];
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private int f(Object[] var1) {
      double var4 = (Double)var1[1];
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      int var10000 = b<"u">(-5340845946568513320L, var2);
      int var7 = 0;
      int var8 = this.a.length;
      int var6 = var10000;

      while (true) {
         if (var8 - var7 > 1) {
            var10000 = var7 + var8;
            if (var2 >= 0L) {
               if (var6 != 0) {
                  break;
               }

               var10000 >>>= 1;
            }

            int var9 = var10000;

            label50: {
               label49: {
                  label48: {
                     label62: {
                        try {
                           double var17;
                           var10000 = (var17 = this.a[var9] - var4) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
                           if (var6 != 0) {
                              break label48;
                           }

                           if (var10000 > 0) {
                              break label62;
                           }
                        } catch (IllegalArgumentException var12) {
                           throw b<"u">(var12, -5340742042451147812L, var2);
                        }

                        var10000 = var9;
                        if (0L > var2) {
                           break label50;
                        }

                        var7 = var9;

                        try {
                           if (var6 == 0) {
                              break label49;
                           }
                        } catch (IllegalArgumentException var11) {
                           throw b<"u">(var11, -5340742042451147812L, var2);
                        }
                     }

                     try {
                        var10000 = var9;
                     } catch (IllegalArgumentException var10) {
                        throw b<"u">(var10, -5340742042451147812L, var2);
                     }
                  }

                  var8 = var10000;
               }

               var10000 = var6;
            }

            if (var10000 == 0) {
               continue;
            }
         }

         var10000 = var7;
         break;
      }

      return var10000;
   }

   static {
      a();
      long var0 = b ^ 133296166237744L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "ªn\u00155}\u009b\u0088(@\u0001\u009aÖ\u009f \u008c:";
      int var7 = "ªn\u00155}\u009b\u0088(@\u0001\u009aÖ\u009f \u008c:".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)(var10 >>> 56),
               (byte)(var10 >>> 48),
               (byte)(var10 >>> 40),
               (byte)(var10 >>> 32),
               (byte)(var10 >>> 24),
               (byte)(var10 >>> 16),
               (byte)(var10 >>> 8),
               (byte)var10
            }
         );
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      c = var8;
      d = new ConcurrentHashMap();
      J = a<"w">(10027, var0 ^ 5407258243682762293L);
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17525;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/ip", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/ip" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 27;
         case 1 -> 62;
         case 2 -> 32;
         case 3 -> 10;
         case 4 -> 48;
         case 5 -> 49;
         case 6 -> 23;
         case 7 -> 51;
         case 8 -> 19;
         case 9 -> 50;
         case 10 -> 35;
         case 11 -> 30;
         case 12 -> 6;
         case 13 -> 24;
         case 14 -> 18;
         case 15 -> 13;
         case 16 -> 29;
         case 17 -> 52;
         case 18 -> 26;
         case 19 -> 45;
         case 20 -> 25;
         case 21 -> 2;
         case 22 -> 8;
         case 23 -> 31;
         case 24 -> 61;
         case 25 -> 33;
         case 26 -> 37;
         case 27 -> 36;
         case 28 -> 42;
         case 29 -> 5;
         case 30 -> 60;
         case 31 -> 4;
         case 32 -> 3;
         case 33 -> 38;
         case 34 -> 44;
         case 35 -> 53;
         case 36 -> 20;
         case 37 -> 47;
         case 38 -> 1;
         case 39 -> 0;
         case 40 -> 56;
         case 41 -> 9;
         case 42 -> 41;
         case 43 -> 43;
         case 44 -> 58;
         case 45 -> 40;
         case 46 -> 54;
         case 47 -> 46;
         case 48 -> 22;
         case 49 -> 16;
         case 50 -> 21;
         case 51 -> 63;
         case 52 -> 17;
         case 53 -> 7;
         case 54 -> 14;
         case 55 -> 59;
         case 56 -> 57;
         case 57 -> 28;
         case 58 -> 39;
         case 59 -> 15;
         case 60 -> 55;
         case 61 -> 12;
         case 62 -> 34;
         default -> 11;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = ",Lad";
      f[1] = "E\u001fZNm-0?QA|bQ1ZJx8%";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "g?\u007f>";
      f[4] = "=OU^\flHo^Q\u001d#)aUZ\u0019y]";
      f[5] = double.class;
      g[5] = "java/lang/Double";
      f[6] = "G(/c\u0005W2\b$l\u0014\u0018S\u0006/g\u0010B'";
      f[7] = "J\bLz'$A\u0007]5@$L\f]ze\tR\u000eOvl&T,Bxl8T\u0000Uu";
      f[8] = "d\u001a5-$2\u0011:>\"5}p45)1'\u0004";
      f[9] = "{eo\u001cn]\u000eEd\u0013\u007f\u0012oKo\u0018{H\u001b";
      f[10] = "@@^\u0014";
      f[11] = "wSN;";
      f[12] = "!q\u0005}\"\u0006TQ\u000er3I5_\u0005y7\u0013A";
      f[13] = "W|ST\u0015\u0012\"\\X[\u0004]CRSP\u0000\u00077";
      f[14] = "SJq~mA&jzq|\u000eGdqzxT3";
      f[15] = "B\u001f};%_7?v44\u0010V1}?0J\"";
      f[16] = "9IDR'\u001fLiO]6P-gDV2\nY";
      f[17] = "\u0019\u0018a\u0007t\u0016\u0012\u0017pH\u0015\u0018\u0019\u001ct\u0012";
      f[18] = "CZs\u0005)\u0002\u0017Xe\u001dO\ry\f\u007fB(D\b\ft\u0018-\u007fB\u001d(\u00006\u0001\u0012\rsFO";
      f[19] = "pY2\u0002?i$\f*\u0001Q@@\u0003'\u0004681\u0003,^3\u0003{\u0012pF(}+\u0002+\u0000Q";
      f[20] = "\fgW@\u0016<Rf\u0016z\u0006[_uQ\u001dS*_~\u000b\u0018hbM'\u001c\u0004\u0017 \no\u000fz";
      f[21] = "YNQ/=`\rLG7[Gc\u0018]h<&\u0012\u0018V29\u001dX\t\n*\"c\b\u0019Ql[";
      f[22] = "/'1|h:{%'d\u000e.\u0015q=;i|dq6alG.`jyw9~p1?\u000e";
      f[23] = "nV\u000ec\r\b:T\u0018{k%T\u0000\u0002$\fN%\u0000\t~\tuo\u0011Uf\u0012\u000b?\u0001\u000e k";
      f[24] = "\"(7=\u0013)v*!%u\u0005\u0018~;z\u0012oi~0 \u0017T#ol8\f*s\u007f7~u";
      f[25] = "|\u001a&[7Y(\u00180CQTFL*\u001c6\u001f7L!F3$}]}^(Z-M&\u0018Q";
      f[26] = "\u007f\u001d\u000e<Dn!\u001cO\u0006S\t{\\[8Hk&\f]f:4\u007f\n\ntXi/\fT\u0006";
      f[27] = "^y\u0014#@Y\u0002$\u000e+#Ea$\u0017rRF\u001efP:A8";
      f[28] = "\u0016*YT{bH+\u0018n@\u0005E8_\t>tE3\u0005\f\u0005?\u00134\u0018\bxk\u0011\"\u0000n";
      f[29] = "Cb7\u0006s\u0000\u00177/\u0005\u001d\u000es8\"\u0000zQ\u00028)Z\u007fjH)uBd\u0014\u00189.\u0004\u001d";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, ip.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1245445345165086L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1245445345165086L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1245445345165086L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 's' && var8 != 'M' && var8 != 212) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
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
         throw new RuntimeException("a/ip" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
