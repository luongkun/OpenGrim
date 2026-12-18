package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;

class Bw {
   private final List<pL> G;
   private final boolean[] a;
   private final int[][] B;
   private final double[] d;
   private final double v;
   private final double u;
   private final int S;
   private static final long b = odd.QQ(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[35];
   private static final String[] e = new String[35];

   Bw(List param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Bw.b J
      // 003: lload 2
      // 004: lxor
      // 005: lstore 2
      // 006: lload 2
      // 007: dup2
      // 008: ldc2_w 112275358164370
      // 00b: lxor
      // 00c: lstore 4
      // 00e: dup2
      // 00f: ldc2_w 120575159534042
      // 012: lxor
      // 013: lstore 6
      // 015: pop2
      // 016: aload 0
      // 017: invokespecial java/lang/Object.<init> ()V
      // 01a: aload 0
      // 01b: aload 1
      // 01c: putfield a/Bw.G Ljava/util/List;
      // 01f: aload 0
      // 020: aload 1
      // 021: invokeinterface java/util/List.size ()I 1
      // 026: newarray 4
      // 028: putfield a/Bw.a [Z
      // 02b: aload 0
      // 02c: lload 6
      // 02e: aload 1
      // 02f: bipush 2
      // 030: anewarray 4
      // 033: dup_x1
      // 034: swap
      // 035: bipush 1
      // 036: swap
      // 037: aastore
      // 038: dup_x2
      // 039: dup_x2
      // 03a: pop
      // 03b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03e: bipush 0
      // 03f: swap
      // 040: aastore
      // 041: ldc2_w -6738205217712673865
      // 044: lload 2
      // 045: invokedynamic Ç (Ljava/lang/Object;JJ)[D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: putfield a/Bw.d [D
      // 04d: ldc2_w -6741827688417587318
      // 050: lload 2
      // 051: invokedynamic Ç (JJ)[I bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: aload 0
      // 057: bipush 1
      // 058: aload 1
      // 059: invokeinterface java/util/List.size ()I 1
      // 05e: i2d
      // 05f: invokestatic java/lang/Math.sqrt (D)D
      // 062: invokestatic java/lang/Math.ceil (D)D
      // 065: d2i
      // 066: invokestatic java/lang/Math.max (II)I
      // 069: putfield a/Bw.S I
      // 06c: astore 8
      // 06e: aload 0
      // 06f: aload 0
      // 070: getfield a/Bw.d [D
      // 073: bipush 2
      // 074: daload
      // 075: aload 0
      // 076: getfield a/Bw.d [D
      // 079: bipush 0
      // 07a: daload
      // 07b: dsub
      // 07c: aload 0
      // 07d: getfield a/Bw.S I
      // 080: i2d
      // 081: ddiv
      // 082: ldc2_w 1.0E-9
      // 085: invokestatic java/lang/Math.max (DD)D
      // 088: putfield a/Bw.v D
      // 08b: aload 0
      // 08c: aload 0
      // 08d: getfield a/Bw.d [D
      // 090: bipush 3
      // 091: daload
      // 092: aload 0
      // 093: getfield a/Bw.d [D
      // 096: bipush 1
      // 097: daload
      // 098: dsub
      // 099: aload 0
      // 09a: getfield a/Bw.S I
      // 09d: i2d
      // 09e: ddiv
      // 09f: ldc2_w 1.0E-9
      // 0a2: invokestatic java/lang/Math.max (DD)D
      // 0a5: putfield a/Bw.u D
      // 0a8: aload 1
      // 0a9: invokeinterface java/util/List.size ()I 1
      // 0ae: newarray 10
      // 0b0: astore 9
      // 0b2: aload 0
      // 0b3: getfield a/Bw.S I
      // 0b6: aload 0
      // 0b7: getfield a/Bw.S I
      // 0ba: imul
      // 0bb: newarray 10
      // 0bd: astore 10
      // 0bf: bipush 0
      // 0c0: istore 11
      // 0c2: iload 11
      // 0c4: aload 1
      // 0c5: invokeinterface java/util/List.size ()I 1
      // 0ca: if_icmpge 1de
      // 0cd: aload 1
      // 0ce: iload 11
      // 0d0: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0d5: checkcast a/pL
      // 0d8: astore 12
      // 0da: aload 8
      // 0dc: lload 2
      // 0dd: lconst_0
      // 0de: lcmp
      // 0df: ifle 0fd
      // 0e2: ifnonnull 1e8
      // 0e5: aload 1
      // 0e6: iload 11
      // 0e8: bipush 1
      // 0e9: isub
      // 0ea: aload 1
      // 0eb: invokeinterface java/util/List.size ()I 1
      // 0f0: iadd
      // 0f1: aload 1
      // 0f2: invokeinterface java/util/List.size ()I 1
      // 0f7: irem
      // 0f8: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0fd: checkcast a/pL
      // 100: astore 13
      // 102: aload 8
      // 104: aload 1
      // 105: iload 11
      // 107: bipush 1
      // 108: iadd
      // 109: aload 1
      // 10a: invokeinterface java/util/List.size ()I 1
      // 10f: irem
      // 110: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 115: checkcast a/pL
      // 118: astore 14
      // 11a: lload 2
      // 11b: lconst_1
      // 11c: lcmp
      // 11d: iflt 1ab
      // 120: ifnonnull 1a9
      // 123: aload 9
      // 125: iload 11
      // 127: bipush -1
      // 128: iastore
      // 129: aload 13
      // 12b: aload 12
      // 12d: ldc2_w -6737812444919753260
      // 130: lload 2
      // 131: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: aload 14
      // 138: aload 12
      // 13a: ldc2_w -6737812444919753260
      // 13d: lload 2
      // 13e: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: ldc2_w -6737563113773431903
      // 146: lload 2
      // 147: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ldc2_w -1.0E-10
      // 14f: dcmpl
      // 150: iflt 1a6
      // 153: goto 160
      // 156: ldc2_w -6738114400384426805
      // 159: lload 2
      // 15a: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: aload 0
      // 161: getfield a/Bw.a [Z
      // 164: iload 11
      // 166: bipush 1
      // 167: bastore
      // 168: aload 9
      // 16a: iload 11
      // 16c: aload 0
      // 16d: aload 12
      // 16f: lload 4
      // 171: bipush 2
      // 172: anewarray 4
      // 175: dup_x2
      // 176: dup_x2
      // 177: pop
      // 178: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17b: bipush 1
      // 17c: swap
      // 17d: aastore
      // 17e: dup_x1
      // 17f: swap
      // 180: bipush 0
      // 181: swap
      // 182: aastore
      // 183: ldc2_w -6737918562816690744
      // 186: lload 2
      // 187: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: iastore
      // 18d: aload 10
      // 18f: aload 9
      // 191: iload 11
      // 193: iaload
      // 194: dup2
      // 195: iaload
      // 196: bipush 1
      // 197: iadd
      // 198: iastore
      // 199: goto 1a6
      // 19c: ldc2_w -6738114400384426805
      // 19f: lload 2
      // 1a0: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: iinc 11 1
      // 1a9: aload 8
      // 1ab: ifnull 0c2
      // 1ae: lload 2
      // 1af: lconst_0
      // 1b0: lcmp
      // 1b1: ifle 0da
      // 1b4: ldc2_w -6737742220865815083
      // 1b7: lload 2
      // 1b8: invokedynamic Ç (JJ)Z bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: lload 2
      // 1be: lconst_1
      // 1bf: lcmp
      // 1c0: ifle 1c7
      // 1c3: ifeq 1d4
      // 1c6: bipush 0
      // 1c7: goto 1d5
      // 1ca: ldc2_w -6738114400384426805
      // 1cd: lload 2
      // 1ce: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: athrow
      // 1d4: bipush 1
      // 1d5: ldc2_w -6737969114440400098
      // 1d8: lload 2
      // 1d9: invokedynamic Ç (ZJJ)V bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: aload 0
      // 1df: aload 10
      // 1e1: arraylength
      // 1e2: anewarray 136
      // 1e5: putfield a/Bw.B [[I
      // 1e8: bipush 0
      // 1e9: istore 11
      // 1eb: iload 11
      // 1ed: aload 10
      // 1ef: arraylength
      // 1f0: if_icmpge 209
      // 1f3: aload 0
      // 1f4: getfield a/Bw.B [[I
      // 1f7: iload 11
      // 1f9: aload 10
      // 1fb: iload 11
      // 1fd: iaload
      // 1fe: newarray 10
      // 200: aastore
      // 201: aload 8
      // 203: iinc 11 1
      // 206: ifnull 1eb
      // 209: aload 10
      // 20b: lconst_0
      // 20c: lload 2
      // 20d: lcmp
      // 20e: ifgt 206
      // 211: arraylength
      // 212: newarray 10
      // 214: astore 11
      // 216: bipush 0
      // 217: istore 12
      // 219: iload 12
      // 21b: aload 9
      // 21d: arraylength
      // 21e: if_icmpge 26e
      // 221: aload 9
      // 223: iload 12
      // 225: iaload
      // 226: istore 13
      // 228: aload 8
      // 22a: lload 2
      // 22b: lconst_0
      // 22c: lcmp
      // 22d: ifle 26b
      // 230: ifnonnull 269
      // 233: iload 13
      // 235: iflt 266
      // 238: goto 245
      // 23b: ldc2_w -6738114400384426805
      // 23e: lload 2
      // 23f: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: athrow
      // 245: aload 0
      // 246: getfield a/Bw.B [[I
      // 249: iload 13
      // 24b: aaload
      // 24c: aload 11
      // 24e: iload 13
      // 250: dup2
      // 251: iaload
      // 252: dup_x2
      // 253: bipush 1
      // 254: iadd
      // 255: iastore
      // 256: iload 12
      // 258: iastore
      // 259: goto 266
      // 25c: ldc2_w -6738114400384426805
      // 25f: lload 2
      // 260: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: athrow
      // 266: iinc 12 1
      // 269: aload 8
      // 26b: ifnull 219
      // 26e: return
      // try (149 -> 170): 171 a/Pl
      // try (150 -> 212): 213 a/Pl
      // try (220 -> 234): 234 a/Pl
      // try (282 -> 290): 291 a/Pl
      // try (288 -> 309): 310 a/Pl
   }

   boolean g(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 6
      // 004: aaload
      // 005: checkcast java/lang/Long
      // 008: invokevirtual java/lang/Long.longValue ()J
      // 00b: lstore 8
      // 00d: dup
      // 00e: bipush 1
      // 00f: aaload
      // 010: checkcast a/pL
      // 013: astore 5
      // 015: dup
      // 016: bipush 2
      // 017: aaload
      // 018: checkcast a/pL
      // 01b: astore 3
      // 01c: dup
      // 01d: bipush 5
      // 01e: aaload
      // 01f: checkcast java/lang/Integer
      // 022: invokevirtual java/lang/Integer.intValue ()I
      // 025: istore 7
      // 027: dup
      // 028: bipush 0
      // 029: aaload
      // 02a: checkcast a/pL
      // 02d: astore 4
      // 02f: dup
      // 030: bipush 4
      // 031: aaload
      // 032: checkcast java/lang/Integer
      // 035: invokevirtual java/lang/Integer.intValue ()I
      // 038: istore 2
      // 039: dup
      // 03a: bipush 3
      // 03b: aaload
      // 03c: checkcast java/lang/Integer
      // 03f: invokevirtual java/lang/Integer.intValue ()I
      // 042: istore 6
      // 044: pop
      // 045: getstatic a/Bw.b J
      // 048: lload 8
      // 04a: lxor
      // 04b: lstore 8
      // 04d: lload 8
      // 04f: dup2
      // 050: ldc2_w 60326861100850
      // 053: lxor
      // 054: lstore 10
      // 056: dup2
      // 057: ldc2_w 136018472812462
      // 05a: lxor
      // 05b: lstore 12
      // 05d: pop2
      // 05e: aload 4
      // 060: ldc2_w -3851082705100282297
      // 063: lload 8
      // 065: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: aload 5
      // 06c: ldc2_w -3851082705100282297
      // 06f: lload 8
      // 071: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: aload 3
      // 077: ldc2_w -3851082705100282297
      // 07a: lload 8
      // 07c: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: invokestatic java/lang/Math.min (DD)D
      // 084: invokestatic java/lang/Math.min (DD)D
      // 087: dstore 15
      // 089: aload 4
      // 08b: ldc2_w -3854591347282567325
      // 08e: lload 8
      // 090: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: aload 5
      // 097: ldc2_w -3854591347282567325
      // 09a: lload 8
      // 09c: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: aload 3
      // 0a2: ldc2_w -3854591347282567325
      // 0a5: lload 8
      // 0a7: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: invokestatic java/lang/Math.min (DD)D
      // 0af: invokestatic java/lang/Math.min (DD)D
      // 0b2: dstore 17
      // 0b4: ldc2_w -3854794736893401221
      // 0b7: lload 8
      // 0b9: invokedynamic Ç (JJ)[I bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: aload 4
      // 0c0: ldc2_w -3851082705100282297
      // 0c3: lload 8
      // 0c5: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: aload 5
      // 0cc: ldc2_w -3851082705100282297
      // 0cf: lload 8
      // 0d1: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: aload 3
      // 0d7: ldc2_w -3851082705100282297
      // 0da: lload 8
      // 0dc: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: invokestatic java/lang/Math.max (DD)D
      // 0e4: invokestatic java/lang/Math.max (DD)D
      // 0e7: dstore 19
      // 0e9: astore 14
      // 0eb: aload 4
      // 0ed: ldc2_w -3854591347282567325
      // 0f0: lload 8
      // 0f2: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: aload 5
      // 0f9: ldc2_w -3854591347282567325
      // 0fc: lload 8
      // 0fe: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: aload 3
      // 104: ldc2_w -3854591347282567325
      // 107: lload 8
      // 109: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: invokestatic java/lang/Math.max (DD)D
      // 111: invokestatic java/lang/Math.max (DD)D
      // 114: dstore 21
      // 116: aload 0
      // 117: dload 15
      // 119: bipush 1
      // 11a: anewarray 4
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 123: bipush 0
      // 124: swap
      // 125: aastore
      // 126: ldc2_w -3850979966995263868
      // 129: lload 8
      // 12b: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: istore 23
      // 132: aload 0
      // 133: dload 19
      // 135: bipush 1
      // 136: anewarray 4
      // 139: dup_x2
      // 13a: dup_x2
      // 13b: pop
      // 13c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13f: bipush 0
      // 140: swap
      // 141: aastore
      // 142: ldc2_w -3850979966995263868
      // 145: lload 8
      // 147: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: istore 24
      // 14e: aload 0
      // 14f: dload 17
      // 151: bipush 1
      // 152: anewarray 4
      // 155: dup_x2
      // 156: dup_x2
      // 157: pop
      // 158: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 15b: bipush 0
      // 15c: swap
      // 15d: aastore
      // 15e: ldc2_w -3851494262621468380
      // 161: lload 8
      // 163: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: istore 25
      // 16a: aload 0
      // 16b: dload 21
      // 16d: bipush 1
      // 16e: anewarray 4
      // 171: dup_x2
      // 172: dup_x2
      // 173: pop
      // 174: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 177: bipush 0
      // 178: swap
      // 179: aastore
      // 17a: ldc2_w -3851494262621468380
      // 17d: lload 8
      // 17f: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: istore 26
      // 186: iload 25
      // 188: istore 27
      // 18a: iload 27
      // 18c: iload 26
      // 18e: if_icmpgt 5b6
      // 191: iload 23
      // 193: lload 8
      // 195: lconst_0
      // 196: lcmp
      // 197: iflt 5b7
      // 19a: aload 14
      // 19c: ifnonnull 5b7
      // 19f: istore 28
      // 1a1: iload 28
      // 1a3: iload 24
      // 1a5: if_icmpgt 5a7
      // 1a8: aload 0
      // 1a9: getfield a/Bw.B [[I
      // 1ac: iload 27
      // 1ae: aload 0
      // 1af: getfield a/Bw.S I
      // 1b2: imul
      // 1b3: iload 28
      // 1b5: iadd
      // 1b6: aaload
      // 1b7: astore 29
      // 1b9: aload 29
      // 1bb: arraylength
      // 1bc: istore 30
      // 1be: aload 14
      // 1c0: ifnonnull 5b1
      // 1c3: bipush 0
      // 1c4: istore 31
      // 1c6: iload 31
      // 1c8: iload 30
      // 1ca: if_icmpge 596
      // 1cd: aload 29
      // 1cf: aload 14
      // 1d1: ifnonnull 1bb
      // 1d4: iload 31
      // 1d6: iaload
      // 1d7: lconst_0
      // 1d8: lload 8
      // 1da: lcmp
      // 1db: ifge 1c4
      // 1de: istore 32
      // 1e0: lload 8
      // 1e2: lconst_1
      // 1e3: lcmp
      // 1e4: ifle 1ec
      // 1e7: aload 14
      // 1e9: ifnonnull 591
      // 1ec: aload 0
      // 1ed: getfield a/Bw.a [Z
      // 1f0: iload 32
      // 1f2: baload
      // 1f3: ifeq 58e
      // 1f6: goto 204
      // 1f9: ldc2_w -3851603162780519366
      // 1fc: lload 8
      // 1fe: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: athrow
      // 204: iload 32
      // 206: lconst_0
      // 207: lload 8
      // 209: lcmp
      // 20a: ifgt 243
      // 20d: aload 14
      // 20f: ifnonnull 243
      // 212: goto 220
      // 215: ldc2_w -3851603162780519366
      // 218: lload 8
      // 21a: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: athrow
      // 220: iload 6
      // 222: if_icmpeq 58e
      // 225: goto 233
      // 228: ldc2_w -3851603162780519366
      // 22b: lload 8
      // 22d: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: athrow
      // 233: iload 32
      // 235: goto 243
      // 238: ldc2_w -3851603162780519366
      // 23b: lload 8
      // 23d: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: athrow
      // 243: aload 14
      // 245: ifnonnull 26a
      // 248: iload 2
      // 249: if_icmpeq 58e
      // 24c: goto 25a
      // 24f: ldc2_w -3851603162780519366
      // 252: lload 8
      // 254: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: athrow
      // 25a: iload 32
      // 25c: goto 26a
      // 25f: ldc2_w -3851603162780519366
      // 262: lload 8
      // 264: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: athrow
      // 26a: iload 7
      // 26c: if_icmpne 282
      // 26f: aload 14
      // 271: ifnull 58e
      // 274: goto 282
      // 277: ldc2_w -3851603162780519366
      // 27a: lload 8
      // 27c: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: athrow
      // 282: aload 0
      // 283: getfield a/Bw.G Ljava/util/List;
      // 286: iload 32
      // 288: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 28d: checkcast a/pL
      // 290: astore 33
      // 292: aload 14
      // 294: lconst_1
      // 295: lload 8
      // 297: lcmp
      // 298: ifge 593
      // 29b: aload 33
      // 29d: ldc2_w -3851082705100282297
      // 2a0: lload 8
      // 2a2: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: dstore 34
      // 2a9: ifnonnull 591
      // 2ac: aload 33
      // 2ae: ldc2_w -3854591347282567325
      // 2b1: lload 8
      // 2b3: invokedynamic a (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: dstore 36
      // 2ba: dload 34
      // 2bc: lload 8
      // 2be: lconst_0
      // 2bf: lcmp
      // 2c0: iflt 2cb
      // 2c3: dload 15
      // 2c5: dcmpg
      // 2c6: iflt 58e
      // 2c9: dload 36
      // 2cb: dload 17
      // 2cd: lload 8
      // 2cf: lconst_1
      // 2d0: lcmp
      // 2d1: ifle 30b
      // 2d4: aload 14
      // 2d6: ifnonnull 30b
      // 2d9: goto 2e7
      // 2dc: ldc2_w -3851603162780519366
      // 2df: lload 8
      // 2e1: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: athrow
      // 2e7: dcmpg
      // 2e8: iflt 58e
      // 2eb: goto 2f9
      // 2ee: ldc2_w -3851603162780519366
      // 2f1: lload 8
      // 2f3: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: athrow
      // 2f9: dload 34
      // 2fb: dload 19
      // 2fd: goto 30b
      // 300: ldc2_w -3851603162780519366
      // 303: lload 8
      // 305: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: athrow
      // 30b: aload 14
      // 30d: ifnonnull 334
      // 310: dcmpl
      // 311: ifgt 58e
      // 314: goto 322
      // 317: ldc2_w -3851603162780519366
      // 31a: lload 8
      // 31c: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: athrow
      // 322: dload 36
      // 324: dload 21
      // 326: goto 334
      // 329: ldc2_w -3851603162780519366
      // 32c: lload 8
      // 32e: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: athrow
      // 334: dcmpl
      // 335: aload 14
      // 337: ifnonnull 3ad
      // 33a: ifle 35e
      // 33d: goto 34b
      // 340: ldc2_w -3851603162780519366
      // 343: lload 8
      // 345: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: athrow
      // 34b: aload 14
      // 34d: ifnull 58e
      // 350: goto 35e
      // 353: ldc2_w -3851603162780519366
      // 356: lload 8
      // 358: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: athrow
      // 35e: aload 33
      // 360: lconst_0
      // 361: lload 8
      // 363: lcmp
      // 364: ifgt 3b2
      // 367: aload 14
      // 369: ifnonnull 3b2
      // 36c: goto 37a
      // 36f: ldc2_w -3851603162780519366
      // 372: lload 8
      // 374: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: athrow
      // 37a: aload 4
      // 37c: lload 10
      // 37e: bipush 3
      // 37f: anewarray 4
      // 382: dup_x2
      // 383: dup_x2
      // 384: pop
      // 385: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 388: bipush 2
      // 389: swap
      // 38a: aastore
      // 38b: dup_x1
      // 38c: swap
      // 38d: bipush 1
      // 38e: swap
      // 38f: aastore
      // 390: dup_x1
      // 391: swap
      // 392: bipush 0
      // 393: swap
      // 394: aastore
      // 395: ldc2_w -3850873828133127042
      // 398: lload 8
      // 39a: invokedynamic Ç (Ljava/lang/Object;JJ)Z bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: goto 3ad
      // 3a2: ldc2_w -3851603162780519366
      // 3a5: lload 8
      // 3a7: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: athrow
      // 3ad: ifne 58e
      // 3b0: aload 33
      // 3b2: aload 5
      // 3b4: lconst_0
      // 3b5: lload 8
      // 3b7: lcmp
      // 3b8: ifgt 405
      // 3bb: aload 14
      // 3bd: ifnonnull 405
      // 3c0: lload 10
      // 3c2: bipush 3
      // 3c3: anewarray 4
      // 3c6: dup_x2
      // 3c7: dup_x2
      // 3c8: pop
      // 3c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3cc: bipush 2
      // 3cd: swap
      // 3ce: aastore
      // 3cf: dup_x1
      // 3d0: swap
      // 3d1: bipush 1
      // 3d2: swap
      // 3d3: aastore
      // 3d4: dup_x1
      // 3d5: swap
      // 3d6: bipush 0
      // 3d7: swap
      // 3d8: aastore
      // 3d9: ldc2_w -3850873828133127042
      // 3dc: lload 8
      // 3de: invokedynamic Ç (Ljava/lang/Object;JJ)Z bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e3: ifne 58e
      // 3e6: goto 3f4
      // 3e9: ldc2_w -3851603162780519366
      // 3ec: lload 8
      // 3ee: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: athrow
      // 3f4: aload 33
      // 3f6: aload 3
      // 3f7: goto 405
      // 3fa: ldc2_w -3851603162780519366
      // 3fd: lload 8
      // 3ff: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 404: athrow
      // 405: aload 14
      // 407: ifnonnull 463
      // 40a: lload 10
      // 40c: bipush 3
      // 40d: anewarray 4
      // 410: dup_x2
      // 411: dup_x2
      // 412: pop
      // 413: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 416: bipush 2
      // 417: swap
      // 418: aastore
      // 419: dup_x1
      // 41a: swap
      // 41b: bipush 1
      // 41c: swap
      // 41d: aastore
      // 41e: dup_x1
      // 41f: swap
      // 420: bipush 0
      // 421: swap
      // 422: aastore
      // 423: ldc2_w -3850873828133127042
      // 426: lload 8
      // 428: invokedynamic Ç (Ljava/lang/Object;JJ)Z bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42d: ifeq 451
      // 430: goto 43e
      // 433: ldc2_w -3851603162780519366
      // 436: lload 8
      // 438: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: athrow
      // 43e: aload 14
      // 440: ifnull 58e
      // 443: goto 451
      // 446: ldc2_w -3851603162780519366
      // 449: lload 8
      // 44b: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 450: athrow
      // 451: aload 4
      // 453: aload 5
      // 455: goto 463
      // 458: ldc2_w -3851603162780519366
      // 45b: lload 8
      // 45d: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: athrow
      // 463: dload 34
      // 465: dload 36
      // 467: lload 12
      // 469: bipush 5
      // 46a: anewarray 4
      // 46d: dup_x2
      // 46e: dup_x2
      // 46f: pop
      // 470: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 473: bipush 4
      // 474: swap
      // 475: aastore
      // 476: dup_x2
      // 477: dup_x2
      // 478: pop
      // 479: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 47c: bipush 3
      // 47d: swap
      // 47e: aastore
      // 47f: dup_x2
      // 480: dup_x2
      // 481: pop
      // 482: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 485: bipush 2
      // 486: swap
      // 487: aastore
      // 488: dup_x1
      // 489: swap
      // 48a: bipush 1
      // 48b: swap
      // 48c: aastore
      // 48d: dup_x1
      // 48e: swap
      // 48f: bipush 0
      // 490: swap
      // 491: aastore
      // 492: ldc2_w -3850622600792489395
      // 495: lload 8
      // 497: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49c: lconst_0
      // 49d: lload 8
      // 49f: lcmp
      // 4a0: ifge 507
      // 4a3: aload 14
      // 4a5: ifnonnull 507
      // 4a8: ldc2_w 1.0E-10
      // 4ab: dcmpl
      // 4ac: ifle 58e
      // 4af: goto 4bd
      // 4b2: ldc2_w -3851603162780519366
      // 4b5: lload 8
      // 4b7: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bc: athrow
      // 4bd: aload 5
      // 4bf: aload 3
      // 4c0: dload 34
      // 4c2: dload 36
      // 4c4: lload 12
      // 4c6: bipush 5
      // 4c7: anewarray 4
      // 4ca: dup_x2
      // 4cb: dup_x2
      // 4cc: pop
      // 4cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d0: bipush 4
      // 4d1: swap
      // 4d2: aastore
      // 4d3: dup_x2
      // 4d4: dup_x2
      // 4d5: pop
      // 4d6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4d9: bipush 3
      // 4da: swap
      // 4db: aastore
      // 4dc: dup_x2
      // 4dd: dup_x2
      // 4de: pop
      // 4df: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4e2: bipush 2
      // 4e3: swap
      // 4e4: aastore
      // 4e5: dup_x1
      // 4e6: swap
      // 4e7: bipush 1
      // 4e8: swap
      // 4e9: aastore
      // 4ea: dup_x1
      // 4eb: swap
      // 4ec: bipush 0
      // 4ed: swap
      // 4ee: aastore
      // 4ef: ldc2_w -3850622600792489395
      // 4f2: lload 8
      // 4f4: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f9: goto 507
      // 4fc: ldc2_w -3851603162780519366
      // 4ff: lload 8
      // 501: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 506: athrow
      // 507: ldc2_w 1.0E-10
      // 50a: lconst_1
      // 50b: lload 8
      // 50d: lcmp
      // 50e: ifge 575
      // 511: aload 14
      // 513: ifnonnull 575
      // 516: dcmpl
      // 517: ifle 58e
      // 51a: goto 528
      // 51d: ldc2_w -3851603162780519366
      // 520: lload 8
      // 522: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 527: athrow
      // 528: aload 3
      // 529: aload 4
      // 52b: dload 34
      // 52d: dload 36
      // 52f: lload 12
      // 531: bipush 5
      // 532: anewarray 4
      // 535: dup_x2
      // 536: dup_x2
      // 537: pop
      // 538: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53b: bipush 4
      // 53c: swap
      // 53d: aastore
      // 53e: dup_x2
      // 53f: dup_x2
      // 540: pop
      // 541: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 544: bipush 3
      // 545: swap
      // 546: aastore
      // 547: dup_x2
      // 548: dup_x2
      // 549: pop
      // 54a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 54d: bipush 2
      // 54e: swap
      // 54f: aastore
      // 550: dup_x1
      // 551: swap
      // 552: bipush 1
      // 553: swap
      // 554: aastore
      // 555: dup_x1
      // 556: swap
      // 557: bipush 0
      // 558: swap
      // 559: aastore
      // 55a: ldc2_w -3850622600792489395
      // 55d: lload 8
      // 55f: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 564: ldc2_w 1.0E-10
      // 567: goto 575
      // 56a: ldc2_w -3851603162780519366
      // 56d: lload 8
      // 56f: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 574: athrow
      // 575: dcmpl
      // 576: aload 14
      // 578: ifnonnull 58d
      // 57b: ifle 58e
      // 57e: goto 58c
      // 581: ldc2_w -3851603162780519366
      // 584: lload 8
      // 586: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: athrow
      // 58c: bipush 1
      // 58d: ireturn
      // 58e: iinc 31 1
      // 591: aload 14
      // 593: ifnull 1c6
      // 596: lload 8
      // 598: ldc2_w 875905944182932692
      // 59b: lcmp
      // 59c: ifgt 1be
      // 59f: iinc 28 1
      // 5a2: aload 14
      // 5a4: ifnull 1a1
      // 5a7: lconst_1
      // 5a8: lload 8
      // 5aa: lcmp
      // 5ab: ifgt 5b1
      // 5ae: iinc 27 1
      // 5b1: aload 14
      // 5b3: ifnull 18a
      // 5b6: bipush 0
      // 5b7: ldc2_w -3850708702219578076
      // 5ba: lload 8
      // 5bc: invokedynamic Ç (JJ)Z bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c1: lload 8
      // 5c3: lconst_1
      // 5c4: lcmp
      // 5c5: iflt 5cc
      // 5c8: ifeq 5e6
      // 5cb: bipush 1
      // 5cc: newarray 10
      // 5ce: ldc2_w -3854687514991529902
      // 5d1: lload 8
      // 5d3: invokedynamic Ç (Ljava/lang/Object;JJ)V bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d8: goto 5e6
      // 5db: ldc2_w -3851603162780519366
      // 5de: lload 8
      // 5e0: invokedynamic Ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/Bw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e5: athrow
      // 5e6: ireturn
      // try (229 -> 236): 237 a/Pl
      // try (231 -> 248): 249 a/Pl
      // try (241 -> 255): 256 a/Pl
      // try (253 -> 261): 262 a/Pl
      // try (266 -> 270): 271 a/Pl
      // try (268 -> 276): 277 a/Pl
      // try (281 -> 285): 286 a/Pl
      // try (312 -> 328): 329 a/Pl
      // try (320 -> 335): 336 a/Pl
      // try (333 -> 342): 343 a/Pl
      // try (347 -> 351): 352 a/Pl
      // try (349 -> 358): 359 a/Pl
      // try (363 -> 367): 368 a/Pl
      // try (366 -> 374): 375 a/Pl
      // try (372 -> 386): 387 a/Pl
      // try (379 -> 415): 416 a/Pl
      // try (422 -> 453): 454 a/Pl
      // try (429 -> 460): 461 a/Pl
      // try (465 -> 491): 492 a/Pl
      // try (467 -> 498): 499 a/Pl
      // try (496 -> 505): 506 a/Pl
      // try (510 -> 558): 559 a/Pl
      // try (555 -> 604): 605 a/Pl
      // try (609 -> 618): 619 a/Pl
      // try (616 -> 665): 666 a/Pl
      // try (670 -> 674): 675 a/Pl
      // try (699 -> 712): 713 a/Pl
   }

   void g(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.a[var2] = false;
   }

   private static double M(Object[] var0) {
      pL var8 = (pL)var0[0];
      pL var7 = (pL)var0[1];
      long var5 = (Long)var0[4];
      double var1 = (Double)var0[2];
      double var3 = (Double)var0[3];
      var5 = b ^ var5;
      return (a<"a">(var7, 8337359347369926525L, var5) - a<"a">(var8, 8337359347369926525L, var5)) * (var3 - a<"a">(var8, 8339480272939591257L, var5))
         - (a<"a">(var7, 8339480272939591257L, var5) - a<"a">(var8, 8339480272939591257L, var5)) * (var1 - a<"a">(var8, 8337359347369926525L, var5));
   }

   private int p(Object[] var1) {
      long var3 = (Long)var1[1];
      pL var2 = (pL)var1[0];
      var3 = b ^ var3;
      return a<"a">(this, new Object[]{a<"a">(var2, 105525922285835412L, var3)}, 106930306982003411L, var3) * this.S
         + a<"a">(this, new Object[]{a<"a">(var2, 106237549357575600L, var3)}, 106336846472463731L, var3);
   }

   private int j(Object[] var1) {
      double var2 = (Double)var1[0];
      return Math.clamp((int)((var2 - this.d[0]) / this.v), 0, this.S - 1);
   }

   private int m(Object[] var1) {
      double var2 = (Double)var1[0];
      return Math.clamp((int)((var2 - this.d[1]) / this.u), 0, this.S - 1);
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 34;
         case 1 -> 44;
         case 2 -> 9;
         case 3 -> 51;
         case 4 -> 19;
         case 5 -> 16;
         case 6 -> 50;
         case 7 -> 26;
         case 8 -> 32;
         case 9 -> 25;
         case 10 -> 24;
         case 11 -> 22;
         case 12 -> 12;
         case 13 -> 59;
         case 14 -> 5;
         case 15 -> 28;
         case 16 -> 49;
         case 17 -> 54;
         case 18 -> 58;
         case 19 -> 46;
         case 20 -> 47;
         case 21 -> 45;
         case 22 -> 39;
         case 23 -> 17;
         case 24 -> 0;
         case 25 -> 10;
         case 26 -> 7;
         case 27 -> 62;
         case 28 -> 4;
         case 29 -> 14;
         case 30 -> 31;
         case 31 -> 18;
         case 32 -> 41;
         case 33 -> 1;
         case 34 -> 61;
         case 35 -> 23;
         case 36 -> 38;
         case 37 -> 11;
         case 38 -> 55;
         case 39 -> 13;
         case 40 -> 2;
         case 41 -> 57;
         case 42 -> 6;
         case 43 -> 42;
         case 44 -> 35;
         case 45 -> 60;
         case 46 -> 36;
         case 47 -> 29;
         case 48 -> 48;
         case 49 -> 40;
         case 50 -> 43;
         case 51 -> 8;
         case 52 -> 21;
         case 53 -> 37;
         case 54 -> 3;
         case 55 -> 27;
         case 56 -> 52;
         case 57 -> 15;
         case 58 -> 30;
         case 59 -> 63;
         case 60 -> 33;
         case 61 -> 53;
         case 62 -> 56;
         default -> 20;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "G>d0";
      c[1] = double.class;
      e[1] = "java/lang/Double";
      c[2] = "|x\fA";
      c[3] = "\u0011C\u001f5";
      c[4] = "\u0015\u001b}\u001fm\u0012`;v\u0010|]\u00015}\u001bx\u0007u";
      c[5] = int.class;
      e[5] = "java/lang/Integer";
      c[6] = "H\u0002%7";
      c[7] = boolean.class;
      e[7] = "java/lang/Boolean";
      c[8] = "\u001efEU6lkFNZ'#\nHEQ#y~";
      c[9] = "uAP\u0015h}\u0000a[\u001ay2aoP\u0011}h\u0015";
      c[10] = "tkZN";
      c[11] = "(y]P\u0016v]YV_\u00079<W]T\u0003cH";
      c[12] = "7PR;";
      c[13] = "i;";
      c[14] = "\u0007\u000b";
      c[15] = void.class;
      e[15] = "java/lang/Void";
      c[16] = "\u001d\n@ysnh*Kvb!\t$@}f{}";
      c[17] = "\f\b";
      c[18] = "8od~miMOoq|&,Adzx|X";
      c[19] = "Ub\u0019{F@^m\b4'NUf\fn";
      c[20] = "w\u0000\u0005vv\u0006qH\u0001~\u000bvI\u001aY&0\r0A\u00056g7\"KJ9tL9\f\u0007;\u000b";
      c[21] = "Lg/\u0001C\u0014\u0010\u007fi\u0005~Mu!1\u0018\u0014B\rz/\u0013\u0012$Oz4\u0016\u0018\\\u0014d?\u0010~";
      c[22] = "?cyAE.c{?Ex{\u0006te]C$\u007f/9M\u0014\u001e=n<^\u0002o{`cPx";
      c[23] = "~b\u00067sRy}\u000b9\u000bWB?\u001e%a\u0014\":\n(o/(;\u0003$a\u0012ra\u0001u\u000b";
      c[24] = "'\f1RHF{\u0014wVu\u000e\u001e\u001b-NNLg@q^\u0019v%\u0001tM\u000f\u0007c\u000f+Cu";
      c[25] = "j\u001c%\u0016'~nFkk\u001b\u0005j\u001c%\u0016'~nFkkcb!\u0006*\u0010g8o{";
      c[26] = "dz5\"k|ce8,\u0013aX'-0y:8\"9=w\u0001";
      c[27] = "J\u0001?\u00067\r\u0016\u0019y\u0002\nxs\u0016#\u001a1\u0007\nM\u007f\nf=JL\"BxAIL>\t\n";
      c[28] = "|\u0019`QZQxC.,[\u0017GG!N\u001cX;D!RW*";
      c[29] = "sP\u000f:E;w\nAG}@sP\u000f:E;w\nAG\u0003q*\u000e\r;\u0000q6E\u007f";
      c[30] = "\u001a]\u000f,33FEI(\u000ea#J\u0013059Z\u0011O b\u0003\u0018PJ3tr^^\u0015=\u000e";
      c[31] = "<\u0004w@H~:LsH5\r\u0002\u001e+\u0010\u000eu{Ew\u0000YO>\u000b&\u001b\u000e/;\u001f+\u00155";
      c[32] = "z/u!GM--c)(OJ:?/\u0013E(?~(E?";
      c[33] = "EE\f\t/T\u0012G\u001a\u0001@LuPF\u0007{\\\u0017U\u0007\u0000-&\u001f\u0001\u0014\b*\u001bE[\u0016Y@";
      c[34] = "v{\u001e\u001bc r!Pfb\u0017M%_\u0004%)1&_\u0018n[";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, Bw.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1398181582851809L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1398181582851809L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1398181582851809L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 222 && var8 != 198 && var8 != 245 && var8 != 'C') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 199) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 222) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Bw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
