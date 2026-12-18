package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import native.Loader;

public class Nr {
   private static i9 j;
   private final List<wX> b = new ArrayList<>();
   private final wg G = new wg();
   private boolean i;
   private static long a;
   private static long[] c;
   private static ConcurrentMap d;
   private static Map e;
   private static Object[] f;
   private static String[] g;

   void b(Object[] param1) {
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
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast a/bf
      // 011: astore 4
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast a/tt
      // 019: astore 5
      // 01b: pop
      // 01c: getstatic a/Nr.a J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: lload 2
      // 023: dup2
      // 024: ldc2_w 66633075083564
      // 027: lxor
      // 028: lstore 7
      // 02a: pop2
      // 02b: ldc2_w -4825059524723429487
      // 02e: lload 2
      // 02f: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 9
      // 036: aload 0
      // 037: aload 9
      // 039: ifnonnull 06c
      // 03c: getfield a/Nr.i Z
      // 03f: ifeq 05a
      // 042: goto 04f
      // 045: ldc2_w -4826374084999935804
      // 048: lload 2
      // 049: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: return
      // 050: ldc2_w -4826374084999935804
      // 053: lload 2
      // 054: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 0
      // 05b: sipush 30000
      // 05e: ldc2_w 3233933760024906819
      // 061: lload 2
      // 062: lxor
      // 063: invokedynamic w (IJ)I bsm=a/Nr.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: putfield a/Nr.i Z
      // 06b: aload 0
      // 06c: getfield a/Nr.b Ljava/util/List;
      // 06f: invokeinterface java/util/List.clear ()V 1
      // 074: aload 5
      // 076: ldc2_w -4824836104368523102
      // 079: lload 2
      // 07a: invokedynamic Á (Ljava/lang/Object;JJ)La/W5; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: astore 10
      // 081: aload 10
      // 083: ldc2_w -4825971899527282789
      // 086: lload 2
      // 087: invokedynamic n (Ljava/lang/Object;JJ)D bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: invokestatic java/lang/Math.floor (D)D
      // 08f: d2i
      // 090: istore 11
      // 092: iload 11
      // 094: i2d
      // 095: aload 10
      // 097: ldc2_w -4824782095960214287
      // 09a: lload 2
      // 09b: invokedynamic n (Ljava/lang/Object;JJ)D bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: dcmpg
      // 0a1: ifge 21a
      // 0a4: aload 10
      // 0a6: ldc2_w -4825545139052144014
      // 0a9: lload 2
      // 0aa: invokedynamic n (Ljava/lang/Object;JJ)D bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: invokestatic java/lang/Math.floor (D)D
      // 0b2: d2i
      // 0b3: istore 12
      // 0b5: iload 12
      // 0b7: i2d
      // 0b8: aload 10
      // 0ba: ldc2_w -4825889244287551728
      // 0bd: lload 2
      // 0be: invokedynamic n (Ljava/lang/Object;JJ)D bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: dcmpg
      // 0c4: ifge 20c
      // 0c7: aload 10
      // 0c9: ldc2_w -4826440471837338667
      // 0cc: lload 2
      // 0cd: invokedynamic n (Ljava/lang/Object;JJ)D bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: aload 9
      // 0d4: ifnonnull 095
      // 0d7: invokestatic java/lang/Math.floor (D)D
      // 0da: lconst_1
      // 0db: lload 2
      // 0dc: lcmp
      // 0dd: ifgt 0b2
      // 0e0: d2i
      // 0e1: istore 13
      // 0e3: iload 13
      // 0e5: i2d
      // 0e6: aload 10
      // 0e8: ldc2_w -4826533514884216101
      // 0eb: lload 2
      // 0ec: invokedynamic n (Ljava/lang/Object;JJ)D bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: dcmpg
      // 0f2: ifge 1fe
      // 0f5: aload 9
      // 0f7: lconst_1
      // 0f8: lload 2
      // 0f9: lcmp
      // 0fa: ifge 209
      // 0fd: ifnonnull 207
      // 100: aload 0
      // 101: getfield a/Nr.G La/wg;
      // 104: iload 13
      // 106: iload 11
      // 108: iload 12
      // 10a: ldc2_w -4824506959396755387
      // 10d: lload 2
      // 10e: invokedynamic Á (Ljava/lang/Object;IIIJJ)La/wg; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: pop
      // 114: aload 9
      // 116: lconst_1
      // 117: lload 2
      // 118: lcmp
      // 119: ifgt 1fb
      // 11c: ifnonnull 1f9
      // 11f: goto 12c
      // 122: ldc2_w -4826374084999935804
      // 125: lload 2
      // 126: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: aload 5
      // 12e: aload 0
      // 12f: getfield a/Nr.G La/wg;
      // 132: ldc2_w -4825480583614939593
      // 135: lload 2
      // 136: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ifeq 1f6
      // 13e: goto 14b
      // 141: ldc2_w -4826374084999935804
      // 144: lload 2
      // 145: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: athrow
      // 14b: aload 1
      // 14c: bipush 3
      // 14d: aaload
      // 14e: checkcast a/NL
      // 151: aload 0
      // 152: getfield a/Nr.G La/wg;
      // 155: ldc2_w -4824732936567885965
      // 158: lload 2
      // 159: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: ldc2_w 8610321501146761155
      // 161: lload 2
      // 162: lcmp
      // 163: iflt 1bd
      // 166: aload 9
      // 168: ifnonnull 1bd
      // 16b: goto 178
      // 16e: ldc2_w -4826374084999935804
      // 171: lload 2
      // 172: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: ifne 1f6
      // 17b: goto 188
      // 17e: ldc2_w -4826374084999935804
      // 181: lload 2
      // 182: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: lload 7
      // 18a: aload 4
      // 18c: aload 0
      // 18d: getfield a/Nr.G La/wg;
      // 190: bipush 3
      // 191: anewarray 4
      // 194: dup_x1
      // 195: swap
      // 196: bipush 2
      // 197: swap
      // 198: aastore
      // 199: dup_x1
      // 19a: swap
      // 19b: bipush 1
      // 19c: swap
      // 19d: aastore
      // 19e: dup_x2
      // 19f: dup_x2
      // 1a0: pop
      // 1a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a4: bipush 0
      // 1a5: swap
      // 1a6: aastore
      // 1a7: ldc2_w -4826510389712315590
      // 1aa: lload 2
      // 1ab: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: goto 1bd
      // 1b3: ldc2_w -4826374084999935804
      // 1b6: lload 2
      // 1b7: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: aload 9
      // 1bf: ifnonnull 1f5
      // 1c2: ifeq 1f6
      // 1c5: goto 1d2
      // 1c8: ldc2_w -4826374084999935804
      // 1cb: lload 2
      // 1cc: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: aload 0
      // 1d3: getfield a/Nr.b Ljava/util/List;
      // 1d6: aload 0
      // 1d7: getfield a/Nr.G La/wg;
      // 1da: ldc2_w -4826190170938820286
      // 1dd: lload 2
      // 1de: invokedynamic Á (Ljava/lang/Object;JJ)La/wX; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1e8: goto 1f5
      // 1eb: ldc2_w -4826374084999935804
      // 1ee: lload 2
      // 1ef: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: athrow
      // 1f5: pop
      // 1f6: iinc 13 1
      // 1f9: aload 9
      // 1fb: ifnull 0e3
      // 1fe: lconst_1
      // 1ff: lload 2
      // 200: lcmp
      // 201: ifge 0f5
      // 204: iinc 12 1
      // 207: aload 9
      // 209: ifnull 0b5
      // 20c: lload 2
      // 20d: lconst_1
      // 20e: lcmp
      // 20f: ifle 220
      // 212: iinc 11 1
      // 215: aload 9
      // 217: ifnull 092
      // 21a: lload 2
      // 21b: lconst_1
      // 21c: lcmp
      // 21d: ifle 0a4
      // 220: return
      // try (32 -> 37): 38 a/Pl
      // try (35 -> 43): 43 a/Pl
      // try (113 -> 134): 135 a/Pl
      // try (119 -> 146): 147 a/Pl
      // try (139 -> 166): 167 a/Pl
      // try (151 -> 172): 173 a/Pl
      // try (171 -> 203): 204 a/Pl
      // try (208 -> 211): 212 a/Pl
      // try (210 -> 224): 225 a/Pl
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
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast a/mz
      // 012: astore 4
      // 014: dup
      // 015: bipush 2
      // 016: aaload
      // 017: checkcast a/bf
      // 01a: astore 2
      // 01b: dup
      // 01c: bipush 3
      // 01d: aaload
      // 01e: checkcast java/util/List
      // 021: astore 3
      // 022: pop
      // 023: getstatic a/Nr.a J
      // 026: lload 5
      // 028: lxor
      // 029: lstore 5
      // 02b: lload 5
      // 02d: dup2
      // 02e: ldc2_w 65413603114330
      // 031: lxor
      // 032: lstore 7
      // 034: dup2
      // 035: ldc2_w 72510265179432
      // 038: lxor
      // 039: lstore 9
      // 03b: pop2
      // 03c: ldc2_w -3959353992032363627
      // 03f: lload 5
      // 041: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: aload 0
      // 047: getfield a/Nr.b Ljava/util/List;
      // 04a: invokeinterface java/util/List.size ()I 1
      // 04f: bipush 1
      // 050: isub
      // 051: istore 12
      // 053: astore 11
      // 055: iload 12
      // 057: iflt 184
      // 05a: aload 0
      // 05b: getfield a/Nr.b Ljava/util/List;
      // 05e: iload 12
      // 060: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 065: checkcast a/wX
      // 068: astore 13
      // 06a: lconst_0
      // 06b: lload 5
      // 06d: lcmp
      // 06e: ifge 0ce
      // 071: aload 11
      // 073: ifnonnull 0ce
      // 076: lload 9
      // 078: aload 2
      // 079: aload 13
      // 07b: bipush 3
      // 07c: anewarray 4
      // 07f: dup_x1
      // 080: swap
      // 081: bipush 2
      // 082: swap
      // 083: aastore
      // 084: dup_x1
      // 085: swap
      // 086: bipush 1
      // 087: swap
      // 088: aastore
      // 089: dup_x2
      // 08a: dup_x2
      // 08b: pop
      // 08c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f: bipush 0
      // 090: swap
      // 091: aastore
      // 092: lconst_1
      // 093: lload 5
      // 095: lcmp
      // 096: ifge 0f7
      // 099: ldc2_w -3962966221071356098
      // 09c: lload 5
      // 09e: invokedynamic V (Ljava/lang/Object;JJ)Z bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ifne 0da
      // 0a6: goto 0b4
      // 0a9: ldc2_w -3962821051545420608
      // 0ac: lload 5
      // 0ae: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 0
      // 0b5: getfield a/Nr.b Ljava/util/List;
      // 0b8: iload 12
      // 0ba: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 0bf: pop
      // 0c0: goto 0ce
      // 0c3: ldc2_w -3962821051545420608
      // 0c6: lload 5
      // 0c8: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: aload 11
      // 0d0: lconst_0
      // 0d1: lload 5
      // 0d3: lcmp
      // 0d4: ifge 181
      // 0d7: ifnull 17c
      // 0da: aload 4
      // 0dc: lload 7
      // 0de: aload 13
      // 0e0: bipush 3
      // 0e1: anewarray 4
      // 0e4: dup_x1
      // 0e5: swap
      // 0e6: bipush 2
      // 0e7: swap
      // 0e8: aastore
      // 0e9: dup_x2
      // 0ea: dup_x2
      // 0eb: pop
      // 0ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ef: bipush 1
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: bipush 0
      // 0f5: swap
      // 0f6: aastore
      // 0f7: invokestatic a/Nr.l ([Ljava/lang/Object;)D
      // 0fa: goto 108
      // 0fd: ldc2_w -3962821051545420608
      // 100: lload 5
      // 102: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: dstore 14
      // 10a: bipush 0
      // 10b: istore 16
      // 10d: iload 16
      // 10f: aload 3
      // 110: invokeinterface java/util/List.size ()I 1
      // 115: if_icmpge 172
      // 118: aload 4
      // 11a: aload 3
      // 11b: iload 16
      // 11d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 122: lload 7
      // 124: dup2_x1
      // 125: pop2
      // 126: checkcast a/wX
      // 129: bipush 3
      // 12a: anewarray 4
      // 12d: dup_x1
      // 12e: swap
      // 12f: bipush 2
      // 130: swap
      // 131: aastore
      // 132: dup_x2
      // 133: dup_x2
      // 134: pop
      // 135: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 138: bipush 1
      // 139: swap
      // 13a: aastore
      // 13b: dup_x1
      // 13c: swap
      // 13d: bipush 0
      // 13e: swap
      // 13f: aastore
      // 140: invokestatic a/Nr.l ([Ljava/lang/Object;)D
      // 143: aload 11
      // 145: ifnonnull 108
      // 148: lconst_0
      // 149: lload 5
      // 14b: lcmp
      // 14c: ifgt 0fa
      // 14f: dload 14
      // 151: dcmpg
      // 152: ifgt 172
      // 155: iinc 16 1
      // 158: aload 11
      // 15a: ifnull 10d
      // 15d: lload 5
      // 15f: lconst_0
      // 160: lcmp
      // 161: iflt 10a
      // 164: goto 172
      // 167: ldc2_w -3962821051545420608
      // 16a: lload 5
      // 16c: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Nr.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: aload 3
      // 173: iload 16
      // 175: aload 13
      // 177: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
      // 17c: iinc 12 -1
      // 17f: aload 11
      // 181: ifnull 055
      // 184: return
      // try (59 -> 91): 92 a/Pl
      // try (61 -> 101): 102 a/Pl
      // try (106 -> 135): 136 a/Pl
      // try (177 -> 187): 192 a/Pl
   }

   native void A(Object[] var1);

   private static boolean v(Object[] var0) {
      long var3 = (Long)var0[0];
      var3 = a ^ var3;

      try {
         if (b<"V">(b<"Á">((bf)var0[1], (wX)var0[2], 4064044489011151549L, var3), j, 4064893339111501283L, var3) == lk.M) {
            return true;
         }
      } catch (Pl var5) {
         throw b<"V">(var5, 4064295678107258278L, var3);
      }

      return false;
   }

   private static native double l(Object[] var0);

   static {
      Loader.initClass(Nr.class);
      _2a3063135a39efd0048d579460e445bf();
   }

   private static native Pl a(Pl var0);

   private static native int a(int var0, long var1);

   private static native int a(int var0, long var1, int var3, int var4, long var5);

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native int a(long var0, long var2);

   private static native void a();

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Nr.class.getClassLoader());
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static native Field a(Class var0, String var1, Class var2);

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

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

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

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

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
         throw new RuntimeException("a/Nr" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static native void _2a3063135a39efd0048d579460e445bf();
}
