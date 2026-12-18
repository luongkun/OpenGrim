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

public class Dt {
   private final CF_ D;
   private static final long a = odd.ar(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   Dt(_F var1) {
      this.D = new CF_(var1);
   }

   void S(Object[] param1) {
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
      // 015: fstore 10
      // 017: dup
      // 018: bipush 0
      // 019: aaload
      // 01a: checkcast a/De
      // 01d: astore 2
      // 01e: dup
      // 01f: bipush 4
      // 020: aaload
      // 021: checkcast java/lang/Float
      // 024: invokevirtual java/lang/Float.floatValue ()F
      // 027: fstore 9
      // 029: dup
      // 02a: bipush 6
      // 02c: aaload
      // 02d: checkcast java/lang/Float
      // 030: invokevirtual java/lang/Float.floatValue ()F
      // 033: fstore 7
      // 035: dup
      // 036: bipush 5
      // 037: aaload
      // 038: checkcast java/lang/Float
      // 03b: invokevirtual java/lang/Float.floatValue ()F
      // 03e: fstore 8
      // 040: dup
      // 041: bipush 7
      // 043: aaload
      // 044: checkcast a/pD
      // 047: astore 6
      // 049: dup
      // 04a: bipush 3
      // 04b: aaload
      // 04c: checkcast java/lang/Float
      // 04f: invokevirtual java/lang/Float.floatValue ()F
      // 052: fstore 3
      // 053: pop
      // 054: getstatic a/Dt.a J
      // 057: lload 4
      // 059: lxor
      // 05a: lstore 4
      // 05c: ldc2_w 457486011811741277
      // 05f: lload 4
      // 061: invokedynamic ã (JJ)[La/AY; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: astore 11
      // 068: fload 9
      // 06a: aload 11
      // 06c: ifnull 092
      // 06f: fconst_0
      // 070: fcmpg
      // 071: ifle 0bf
      // 074: goto 082
      // 077: ldc2_w 457549137396230867
      // 07a: lload 4
      // 07c: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: fload 8
      // 084: goto 092
      // 087: ldc2_w 457549137396230867
      // 08a: lload 4
      // 08c: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 11
      // 094: ifnull 0ba
      // 097: fconst_0
      // 098: fcmpg
      // 099: ifle 0bf
      // 09c: goto 0aa
      // 09f: ldc2_w 457549137396230867
      // 0a2: lload 4
      // 0a4: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: fload 7
      // 0ac: goto 0ba
      // 0af: ldc2_w 457549137396230867
      // 0b2: lload 4
      // 0b4: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: fconst_0
      // 0bb: fcmpg
      // 0bc: ifgt 0cb
      // 0bf: return
      // 0c0: ldc2_w 457549137396230867
      // 0c3: lload 4
      // 0c5: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: new a/CH
      // 0ce: dup
      // 0cf: fload 7
      // 0d1: invokespecial a/CH.<init> (F)V
      // 0d4: astore 12
      // 0d6: aload 12
      // 0d8: aload 2
      // 0d9: invokevirtual a/CH.s (La/De;)Z
      // 0dc: ifne 0eb
      // 0df: return
      // 0e0: ldc2_w 457549137396230867
      // 0e3: lload 4
      // 0e5: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: fload 10
      // 0ed: aload 12
      // 0ef: aload 2
      // 0f0: invokevirtual a/CH.h (La/De;)F
      // 0f3: fload 9
      // 0f5: invokestatic a/v_.V (FF)F
      // 0f8: fadd
      // 0f9: aload 12
      // 0fb: aload 2
      // 0fc: invokevirtual a/CH.q (La/De;)F
      // 0ff: fsub
      // 100: fstore 13
      // 102: fload 3
      // 103: aload 12
      // 105: aload 2
      // 106: invokevirtual a/CH.c (La/De;)F
      // 109: fload 8
      // 10b: invokestatic a/v_.V (FF)F
      // 10e: fadd
      // 10f: fstore 14
      // 111: fload 14
      // 113: aload 12
      // 115: aload 2
      // 116: invokevirtual a/CH.b (La/De;)F
      // 119: fadd
      // 11a: aload 12
      // 11c: invokevirtual a/CH.j ()F
      // 11f: fsub
      // 120: fstore 15
      // 122: aload 0
      // 123: getfield a/Dt.D La/CF_;
      // 126: aload 12
      // 128: aload 2
      // 129: fload 13
      // 12b: fload 15
      // 12d: aload 6
      // 12f: bipush 5
      // 130: anewarray 4
      // 133: dup_x1
      // 134: swap
      // 135: bipush 4
      // 136: swap
      // 137: aastore
      // 138: dup_x1
      // 139: swap
      // 13a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 13d: bipush 3
      // 13e: swap
      // 13f: aastore
      // 140: dup_x1
      // 141: swap
      // 142: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 145: bipush 2
      // 146: swap
      // 147: aastore
      // 148: dup_x1
      // 149: swap
      // 14a: bipush 1
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x1
      // 14e: swap
      // 14f: bipush 0
      // 150: swap
      // 151: aastore
      // 152: invokevirtual a/CF_.W ([Ljava/lang/Object;)V
      // 155: return
      // try (56 -> 62): 63 a/Pl
      // try (59 -> 68): 69 a/Pl
      // try (73 -> 78): 79 a/Pl
      // try (75 -> 84): 85 a/Pl
      // try (89 -> 93): 93 a/Pl
      // try (102 -> 107): 107 a/Pl
   }

   void L(Object[] param1) {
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
      // 04: checkcast a/wi
      // 07: astore 6
      // 09: dup
      // 0a: bipush 5
      // 0b: aaload
      // 0c: checkcast a/pD
      // 0f: astore 5
      // 11: dup
      // 12: bipush 2
      // 13: aaload
      // 14: checkcast java/lang/Long
      // 17: invokevirtual java/lang/Long.longValue ()J
      // 1a: lstore 3
      // 1b: dup
      // 1c: bipush 1
      // 1d: aaload
      // 1e: checkcast java/lang/String
      // 21: astore 8
      // 23: dup
      // 24: bipush 3
      // 25: aaload
      // 26: checkcast java/lang/Float
      // 29: invokevirtual java/lang/Float.floatValue ()F
      // 2c: fstore 2
      // 2d: dup
      // 2e: bipush 4
      // 2f: aaload
      // 30: checkcast java/lang/Float
      // 33: invokevirtual java/lang/Float.floatValue ()F
      // 36: fstore 7
      // 38: pop
      // 39: getstatic a/Dt.a J
      // 3c: lload 3
      // 3d: lxor
      // 3e: lstore 3
      // 3f: lload 3
      // 40: dup2
      // 41: ldc2_w 59452252770293
      // 44: lxor
      // 45: lstore 9
      // 47: pop2
      // 48: ldc2_w -1133672646844004288
      // 4b: lload 3
      // 4c: invokedynamic ã (JJ)[La/AY; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: astore 11
      // 53: aload 6
      // 55: ifnull 8c
      // 58: aload 8
      // 5a: lload 3
      // 5b: ldc2_w 6508992140224828786
      // 5e: lcmp
      // 5f: ifgt 86
      // 62: aload 11
      // 64: ifnull 86
      // 67: goto 74
      // 6a: ldc2_w -1133577636296057650
      // 6d: lload 3
      // 6e: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: ifnull 8c
      // 77: goto 84
      // 7a: ldc2_w -1133577636296057650
      // 7d: lload 3
      // 7e: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 8
      // 86: invokevirtual java/lang/String.isBlank ()Z
      // 89: ifeq 97
      // 8c: return
      // 8d: ldc2_w -1133577636296057650
      // 90: lload 3
      // 91: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: aload 0
      // 98: getfield a/Dt.D La/CF_;
      // 9b: aload 6
      // 9d: lload 9
      // 9f: aload 8
      // a1: fload 2
      // a2: fload 7
      // a4: aload 5
      // a6: bipush 6
      // a8: anewarray 4
      // ab: dup_x1
      // ac: swap
      // ad: bipush 5
      // ae: swap
      // af: aastore
      // b0: dup_x1
      // b1: swap
      // b2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // b5: bipush 4
      // b6: swap
      // b7: aastore
      // b8: dup_x1
      // b9: swap
      // ba: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // bd: bipush 3
      // be: swap
      // bf: aastore
      // c0: dup_x1
      // c1: swap
      // c2: bipush 2
      // c3: swap
      // c4: aastore
      // c5: dup_x2
      // c6: dup_x2
      // c7: pop
      // c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cb: bipush 1
      // cc: swap
      // cd: aastore
      // ce: dup_x1
      // cf: swap
      // d0: bipush 0
      // d1: swap
      // d2: aastore
      // d3: invokevirtual a/CF_.Y ([Ljava/lang/Object;)V
      // d6: return
      // try (49 -> 58): 59 a/Pl
      // try (51 -> 64): 65 a/Pl
      // try (70 -> 73): 73 a/Pl
   }

   void l(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 4
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Float
      // 11: invokevirtual java/lang/Float.floatValue ()F
      // 14: fstore 8
      // 16: dup
      // 17: bipush 1
      // 18: aaload
      // 19: checkcast [I
      // 1c: astore 7
      // 1e: dup
      // 1f: bipush 0
      // 20: aaload
      // 21: checkcast a/wi
      // 24: astore 4
      // 26: dup
      // 27: bipush 3
      // 28: aaload
      // 29: checkcast java/lang/Float
      // 2c: invokevirtual java/lang/Float.floatValue ()F
      // 2f: fstore 6
      // 31: dup
      // 32: bipush 5
      // 33: aaload
      // 34: checkcast a/pD
      // 37: astore 5
      // 39: pop
      // 3a: getstatic a/Dt.a J
      // 3d: lload 2
      // 3e: lxor
      // 3f: lstore 2
      // 40: lload 2
      // 41: dup2
      // 42: ldc2_w 128563113537090
      // 45: lxor
      // 46: lstore 9
      // 48: pop2
      // 49: ldc2_w 1364423619679464171
      // 4c: lload 2
      // 4d: invokedynamic ã (JJ)[La/AY; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: astore 11
      // 54: aload 4
      // 56: ifnull 89
      // 59: aload 7
      // 5b: lconst_0
      // 5c: lload 2
      // 5d: lcmp
      // 5e: ifge 85
      // 61: aload 11
      // 63: ifnull 85
      // 66: goto 73
      // 69: ldc2_w 1364506656734707301
      // 6c: lload 2
      // 6d: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: ifnull 89
      // 76: goto 83
      // 79: ldc2_w 1364506656734707301
      // 7c: lload 2
      // 7d: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: aload 7
      // 85: arraylength
      // 86: ifne 94
      // 89: return
      // 8a: ldc2_w 1364506656734707301
      // 8d: lload 2
      // 8e: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: aload 0
      // 95: getfield a/Dt.D La/CF_;
      // 98: aload 4
      // 9a: aload 7
      // 9c: fload 8
      // 9e: fload 6
      // a0: lload 9
      // a2: aload 5
      // a4: bipush 6
      // a6: anewarray 4
      // a9: dup_x1
      // aa: swap
      // ab: bipush 5
      // ac: swap
      // ad: aastore
      // ae: dup_x2
      // af: dup_x2
      // b0: pop
      // b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b4: bipush 4
      // b5: swap
      // b6: aastore
      // b7: dup_x1
      // b8: swap
      // b9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // bc: bipush 3
      // bd: swap
      // be: aastore
      // bf: dup_x1
      // c0: swap
      // c1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // c4: bipush 2
      // c5: swap
      // c6: aastore
      // c7: dup_x1
      // c8: swap
      // c9: bipush 1
      // ca: swap
      // cb: aastore
      // cc: dup_x1
      // cd: swap
      // ce: bipush 0
      // cf: swap
      // d0: aastore
      // d1: invokevirtual a/CF_.l ([Ljava/lang/Object;)V
      // d4: return
      // try (49 -> 58): 59 a/Pl
      // try (51 -> 64): 65 a/Pl
      // try (70 -> 73): 73 a/Pl
   }

   void r(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 5
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 6
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Float
      // 12: invokevirtual java/lang/Float.floatValue ()F
      // 15: fstore 2
      // 16: dup
      // 17: bipush 0
      // 18: aaload
      // 19: checkcast a/wi
      // 1c: astore 5
      // 1e: dup
      // 1f: bipush 3
      // 20: aaload
      // 21: checkcast java/lang/Float
      // 24: invokevirtual java/lang/Float.floatValue ()F
      // 27: fstore 4
      // 29: dup
      // 2a: bipush 1
      // 2b: aaload
      // 2c: checkcast java/lang/String
      // 2f: astore 9
      // 31: dup
      // 32: bipush 4
      // 33: aaload
      // 34: checkcast a/pD
      // 37: astore 8
      // 39: dup
      // 3a: bipush 6
      // 3c: aaload
      // 3d: checkcast java/lang/Float
      // 40: invokevirtual java/lang/Float.floatValue ()F
      // 43: fstore 3
      // 44: pop
      // 45: getstatic a/Dt.a J
      // 48: lload 6
      // 4a: lxor
      // 4b: lstore 6
      // 4d: lload 6
      // 4f: dup2
      // 50: ldc2_w 94357247437469
      // 53: lxor
      // 54: lstore 10
      // 56: pop2
      // 57: ldc2_w -5639850766224258625
      // 5a: lload 6
      // 5c: invokedynamic ã (JJ)[La/AY; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: astore 12
      // 63: aload 5
      // 65: ifnull 9d
      // 68: aload 9
      // 6a: lconst_1
      // 6b: lload 6
      // 6d: lcmp
      // 6e: ifgt 97
      // 71: aload 12
      // 73: ifnull 97
      // 76: goto 84
      // 79: ldc2_w -5639665596132270799
      // 7c: lload 6
      // 7e: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: ifnull 9d
      // 87: goto 95
      // 8a: ldc2_w -5639665596132270799
      // 8d: lload 6
      // 8f: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: aload 9
      // 97: invokevirtual java/lang/String.isBlank ()Z
      // 9a: ifeq a9
      // 9d: return
      // 9e: ldc2_w -5639665596132270799
      // a1: lload 6
      // a3: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: aload 0
      // aa: getfield a/Dt.D La/CF_;
      // ad: aload 5
      // af: aload 9
      // b1: invokestatic a/cb.q (Ljava/lang/String;)[I
      // b4: fload 2
      // b5: fload 4
      // b7: aload 8
      // b9: fload 3
      // ba: lload 10
      // bc: bipush 7
      // be: anewarray 4
      // c1: dup_x2
      // c2: dup_x2
      // c3: pop
      // c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c7: bipush 6
      // c9: swap
      // ca: aastore
      // cb: dup_x1
      // cc: swap
      // cd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d0: bipush 5
      // d1: swap
      // d2: aastore
      // d3: dup_x1
      // d4: swap
      // d5: bipush 4
      // d6: swap
      // d7: aastore
      // d8: dup_x1
      // d9: swap
      // da: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // dd: bipush 3
      // de: swap
      // df: aastore
      // e0: dup_x1
      // e1: swap
      // e2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // e5: bipush 2
      // e6: swap
      // e7: aastore
      // e8: dup_x1
      // e9: swap
      // ea: bipush 1
      // eb: swap
      // ec: aastore
      // ed: dup_x1
      // ee: swap
      // ef: bipush 0
      // f0: swap
      // f1: aastore
      // f2: invokevirtual a/CF_.U ([Ljava/lang/Object;)V
      // f5: return
      // try (55 -> 64): 65 a/Pl
      // try (57 -> 70): 71 a/Pl
      // try (76 -> 79): 79 a/Pl
   }

   void K(Object[] var1) {
      float var8 = (Float)var1[3];
      wi var6 = (wi)var1[0];
      long var2 = (Long)var1[4];
      float var7 = (Float)var1[2];
      var2 = a ^ var2;
      long var9 = var2 ^ 116073453923360L;
      List var10003 = CFB.c((String)var1[1], (od)var1[5]);
      Object[] var10007 = new Object[]{null, null, null, null, var8};
      var10007[3] = var7;
      var10007[2] = var10003;
      var10007[1] = var6;
      var10007[0] = var9;
      this.T(var10007);
   }

   void G(Object[] var1) {
      float var4 = (Float)var1[3];
      float var2 = (Float)var1[4];
      wi var7 = (wi)var1[0];
      long var5 = (Long)var1[2];
      var5 = a ^ var5;
      long var9 = var5 ^ 17818220772552L;
      List var10003 = CFB.B((int[])var1[1], (od)var1[5]);
      Object[] var10007 = new Object[]{null, null, null, null, var2};
      var10007[3] = var4;
      var10007[2] = var10003;
      var10007[1] = var7;
      var10007[0] = var9;
      this.T(var10007);
   }

   private void T(Object[] var1) {
      List var2 = (List)var1[2];
      wi var5 = (wi)var1[1];
      float var4 = (Float)var1[4];
      float var3 = (Float)var1[3];
      long var6 = (Long)var1[0];
      var6 = a ^ var6;
      long var8 = var6 ^ 55915837052689L;
      CF_ var10000 = this.D;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, false};
      var10011[7] = 0.0F;
      var10011[6] = 1.0F;
      var10011[5] = 0.0F;
      var10011[4] = var4;
      var10011[3] = var3;
      var10011[2] = var2;
      var10011[1] = var5;
      var10011[0] = var8;
      var10000.O(var10011);
   }

   void y(Object[] var1) {
      pD var11 = (pD)var1[5];
      wi var3 = (wi)var1[0];
      float var6 = (Float)var1[6];
      float var12 = (Float)var1[10];
      boolean var7 = (Boolean)var1[9];
      long var4 = (Long)var1[4];
      float var10 = (Float)var1[2];
      float var8 = (Float)var1[8];
      float var13 = (Float)var1[7];
      float var9 = (Float)var1[3];
      var4 = a ^ var4;
      long var14 = var4 ^ 31455825983849L;
      CF_ var10000 = this.D;
      int[] var10003 = cb.q((String)var1[1]);
      Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, null, null, var12};
      var10013[9] = var7;
      var10013[8] = var8;
      var10013[7] = var13;
      var10013[6] = var6;
      var10013[5] = var11;
      var10013[4] = var9;
      var10013[3] = var10;
      var10013[2] = var10003;
      var10013[1] = var3;
      var10013[0] = var14;
      var10000.S(var10013);
   }

   void c(Object[] var1) {
      float var7 = (Float)var1[8];
      float var5 = (Float)var1[9];
      float var6 = (Float)var1[6];
      int[] var11 = (int[])var1[2];
      wi var3 = (wi)var1[0];
      int var2 = (Integer)var1[5];
      int var8 = (Integer)var1[1];
      pD var4 = (pD)var1[7];
      float var9 = (Float)var1[10];
      float var10 = (Float)var1[4];
      int var12 = (Integer)var1[3];
      long var13 = ((long)var8 << 48 | (long)var12 << 48 >>> 16 | (long)var2 << 32 >>> 32) ^ a;
      long var15 = var13 ^ 5493221884878L;
      CF_ var10000 = this.D;
      Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, null, null, 0.0F};
      var10013[9] = false;
      var10013[8] = var9;
      var10013[7] = var5;
      var10013[6] = var7;
      var10013[5] = var4;
      var10013[4] = var6;
      var10013[3] = var10;
      var10013[2] = var11;
      var10013[1] = var3;
      var10013[0] = var15;
      var10000.S(var10013);
   }

   void D(Object[] var1) {
      float var3 = (Float)var1[3];
      float var11 = (Float)var1[4];
      wi var2 = (wi)var1[1];
      float var6 = (Float)var1[8];
      float var7 = (Float)var1[7];
      float var10 = (Float)var1[6];
      long var8 = (Long)var1[0];
      var8 = a ^ var8;
      long var12 = var8 ^ 112812633194650L;
      List var10002 = CFB.c((String)var1[2], (od)var1[5]);
      Object[] var10010 = new Object[]{null, null, null, null, null, null, null, var6};
      var10010[6] = var7;
      var10010[5] = var12;
      var10010[4] = var10;
      var10010[3] = var11;
      var10010[2] = var3;
      var10010[1] = var10002;
      var10010[0] = var2;
      this.p(var10010);
   }

   void i(Object[] var1) {
      long var11 = (Long)var1[3];
      float var6 = (Float)var1[7];
      float var7 = (Float)var1[4];
      float var10 = (Float)var1[9];
      float var5 = (Float)var1[8];
      int var2 = (Integer)var1[2];
      float var9 = (Float)var1[5];
      wi var4 = (wi)var1[0];
      long var13 = ((long)var2 << 48 | var11 << 16 >>> 16) ^ a;
      long var15 = var13 ^ 35595779140471L;
      List var10002 = CFB.B((int[])var1[1], (od)var1[6]);
      Object[] var10010 = new Object[]{null, null, null, null, null, null, null, var10};
      var10010[6] = var5;
      var10010[5] = var15;
      var10010[4] = var6;
      var10010[3] = var9;
      var10010[2] = var7;
      var10010[1] = var10002;
      var10010[0] = var4;
      this.p(var10010);
   }

   private void p(Object[] var1) {
      wi var3 = (wi)var1[0];
      float var10 = (Float)var1[6];
      List var2 = (List)var1[1];
      float var9 = (Float)var1[4];
      long var4 = (Long)var1[5];
      float var6 = (Float)var1[7];
      float var7 = (Float)var1[2];
      float var8 = (Float)var1[3];
      var4 = a ^ var4;
      long var11 = var4 ^ 7208982515748L;
      CF_ var10000 = this.D;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, true};
      var10011[7] = var6;
      var10011[6] = var10;
      var10011[5] = var9;
      var10011[4] = var8;
      var10011[3] = var7;
      var10011[2] = var2;
      var10011[1] = var3;
      var10011[0] = var11;
      var10000.O(var10011);
   }

   void J(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/String
      // 07: astore 3
      // 08: dup
      // 09: bipush 5
      // 0a: aaload
      // 0b: checkcast a/pD
      // 0e: astore 5
      // 10: dup
      // 11: bipush 2
      // 12: aaload
      // 13: checkcast java/lang/Float
      // 16: invokevirtual java/lang/Float.floatValue ()F
      // 19: fstore 6
      // 1b: dup
      // 1c: bipush 0
      // 1d: aaload
      // 1e: checkcast a/wi
      // 21: astore 4
      // 23: dup
      // 24: bipush 4
      // 25: aaload
      // 26: checkcast java/lang/Long
      // 29: invokevirtual java/lang/Long.longValue ()J
      // 2c: lstore 7
      // 2e: dup
      // 2f: bipush 3
      // 30: aaload
      // 31: checkcast java/lang/Float
      // 34: invokevirtual java/lang/Float.floatValue ()F
      // 37: fstore 2
      // 38: pop
      // 39: getstatic a/Dt.a J
      // 3c: lload 7
      // 3e: lxor
      // 3f: lstore 7
      // 41: lload 7
      // 43: dup2
      // 44: ldc2_w 71649099564220
      // 47: lxor
      // 48: lstore 9
      // 4a: pop2
      // 4b: ldc2_w -4609984903910950910
      // 4e: lload 7
      // 50: invokedynamic ã (JJ)[La/AY; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: astore 11
      // 57: aload 4
      // 59: ifnull 8f
      // 5c: aload 3
      // 5d: lload 7
      // 5f: lconst_0
      // 60: lcmp
      // 61: ifle 89
      // 64: aload 11
      // 66: ifnull 89
      // 69: goto 77
      // 6c: ldc2_w -4609767674907513716
      // 6f: lload 7
      // 71: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: ifnull 8f
      // 7a: goto 88
      // 7d: ldc2_w -4609767674907513716
      // 80: lload 7
      // 82: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: aload 3
      // 89: invokevirtual java/lang/String.isBlank ()Z
      // 8c: ifeq 9b
      // 8f: return
      // 90: ldc2_w -4609767674907513716
      // 93: lload 7
      // 95: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: aload 0
      // 9c: aload 4
      // 9e: aload 3
      // 9f: fload 6
      // a1: aload 4
      // a3: invokevirtual a/wi.B ()La/FZ;
      // a6: aload 3
      // a7: aload 4
      // a9: invokevirtual a/wi.E ()F
      // ac: invokevirtual a/FZ.j (Ljava/lang/String;F)F
      // af: fsub
      // b0: lload 9
      // b2: dup2_x1
      // b3: pop2
      // b4: fload 2
      // b5: aload 5
      // b7: bipush 6
      // b9: anewarray 4
      // bc: dup_x1
      // bd: swap
      // be: bipush 5
      // bf: swap
      // c0: aastore
      // c1: dup_x1
      // c2: swap
      // c3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // c6: bipush 4
      // c7: swap
      // c8: aastore
      // c9: dup_x1
      // ca: swap
      // cb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // ce: bipush 3
      // cf: swap
      // d0: aastore
      // d1: dup_x2
      // d2: dup_x2
      // d3: pop
      // d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d7: bipush 2
      // d8: swap
      // d9: aastore
      // da: dup_x1
      // db: swap
      // dc: bipush 1
      // dd: swap
      // de: aastore
      // df: dup_x1
      // e0: swap
      // e1: bipush 0
      // e2: swap
      // e3: aastore
      // e4: invokevirtual a/Dt.L ([Ljava/lang/Object;)V
      // e7: return
      // try (49 -> 58): 59 a/Pl
      // try (51 -> 64): 65 a/Pl
      // try (70 -> 73): 73 a/Pl
   }

   void W(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 5
      // 03: aaload
      // 04: checkcast a/pD
      // 07: astore 3
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast a/wi
      // 0e: astore 6
      // 10: dup
      // 11: bipush 4
      // 12: aaload
      // 13: checkcast java/lang/Float
      // 16: invokevirtual java/lang/Float.floatValue ()F
      // 19: fstore 2
      // 1a: dup
      // 1b: bipush 3
      // 1c: aaload
      // 1d: checkcast java/lang/Float
      // 20: invokevirtual java/lang/Float.floatValue ()F
      // 23: fstore 7
      // 25: dup
      // 26: bipush 2
      // 27: aaload
      // 28: checkcast [I
      // 2b: astore 8
      // 2d: dup
      // 2e: bipush 0
      // 2f: aaload
      // 30: checkcast java/lang/Long
      // 33: invokevirtual java/lang/Long.longValue ()J
      // 36: lstore 4
      // 38: pop
      // 39: getstatic a/Dt.a J
      // 3c: lload 4
      // 3e: lxor
      // 3f: lstore 4
      // 41: lload 4
      // 43: dup2
      // 44: ldc2_w 127490657945264
      // 47: lxor
      // 48: lstore 9
      // 4a: pop2
      // 4b: ldc2_w -2260469152268134235
      // 4e: lload 4
      // 50: invokedynamic ã (JJ)[La/AY; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: astore 11
      // 57: aload 6
      // 59: ifnull 8f
      // 5c: aload 8
      // 5e: lconst_0
      // 5f: lload 4
      // 61: lcmp
      // 62: ifgt 8b
      // 65: aload 11
      // 67: ifnull 8b
      // 6a: goto 78
      // 6d: ldc2_w -2260269528130646997
      // 70: lload 4
      // 72: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: ifnull 8f
      // 7b: goto 89
      // 7e: ldc2_w -2260269528130646997
      // 81: lload 4
      // 83: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: aload 8
      // 8b: arraylength
      // 8c: ifne 9b
      // 8f: return
      // 90: ldc2_w -2260269528130646997
      // 93: lload 4
      // 95: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: aload 0
      // 9c: aload 6
      // 9e: aload 8
      // a0: fload 7
      // a2: aload 6
      // a4: invokevirtual a/wi.B ()La/FZ;
      // a7: aload 8
      // a9: aload 6
      // ab: invokevirtual a/wi.E ()F
      // ae: invokevirtual a/FZ.O ([IF)F
      // b1: fsub
      // b2: fload 2
      // b3: lload 9
      // b5: aload 3
      // b6: bipush 6
      // b8: anewarray 4
      // bb: dup_x1
      // bc: swap
      // bd: bipush 5
      // be: swap
      // bf: aastore
      // c0: dup_x2
      // c1: dup_x2
      // c2: pop
      // c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c6: bipush 4
      // c7: swap
      // c8: aastore
      // c9: dup_x1
      // ca: swap
      // cb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // ce: bipush 3
      // cf: swap
      // d0: aastore
      // d1: dup_x1
      // d2: swap
      // d3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d6: bipush 2
      // d7: swap
      // d8: aastore
      // d9: dup_x1
      // da: swap
      // db: bipush 1
      // dc: swap
      // dd: aastore
      // de: dup_x1
      // df: swap
      // e0: bipush 0
      // e1: swap
      // e2: aastore
      // e3: invokevirtual a/Dt.l ([Ljava/lang/Object;)V
      // e6: return
      // try (49 -> 58): 59 a/Pl
      // try (51 -> 64): 65 a/Pl
      // try (70 -> 73): 73 a/Pl
   }

   void b(Object[] param1) {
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
      // 04: checkcast a/wi
      // 07: astore 2
      // 08: dup
      // 09: bipush 3
      // 0a: aaload
      // 0b: checkcast java/lang/Float
      // 0e: invokevirtual java/lang/Float.floatValue ()F
      // 11: fstore 8
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast java/lang/String
      // 19: astore 4
      // 1b: dup
      // 1c: bipush 5
      // 1d: aaload
      // 1e: checkcast a/od
      // 21: astore 5
      // 23: dup
      // 24: bipush 1
      // 25: aaload
      // 26: checkcast java/lang/Long
      // 29: invokevirtual java/lang/Long.longValue ()J
      // 2c: lstore 6
      // 2e: dup
      // 2f: bipush 4
      // 30: aaload
      // 31: checkcast java/lang/Float
      // 34: invokevirtual java/lang/Float.floatValue ()F
      // 37: fstore 3
      // 38: pop
      // 39: getstatic a/Dt.a J
      // 3c: lload 6
      // 3e: lxor
      // 3f: lstore 6
      // 41: lload 6
      // 43: dup2
      // 44: ldc2_w 90157650145126
      // 47: lxor
      // 48: lstore 9
      // 4a: pop2
      // 4b: ldc2_w 2375949367768815869
      // 4e: lload 6
      // 50: invokedynamic ã (JJ)[La/AY; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: astore 11
      // 57: aload 2
      // 58: ifnull 90
      // 5b: aload 4
      // 5d: lload 6
      // 5f: lconst_0
      // 60: lcmp
      // 61: iflt 8a
      // 64: aload 11
      // 66: ifnull 8a
      // 69: goto 77
      // 6c: ldc2_w 2376153213664152691
      // 6f: lload 6
      // 71: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: ifnull 90
      // 7a: goto 88
      // 7d: ldc2_w 2376153213664152691
      // 80: lload 6
      // 82: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: aload 4
      // 8a: invokevirtual java/lang/String.isBlank ()Z
      // 8d: ifeq 9c
      // 90: return
      // 91: ldc2_w 2376153213664152691
      // 94: lload 6
      // 96: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: aload 0
      // 9d: aload 2
      // 9e: aload 4
      // a0: fload 8
      // a2: aload 2
      // a3: invokevirtual a/wi.B ()La/FZ;
      // a6: aload 4
      // a8: aload 2
      // a9: invokevirtual a/wi.E ()F
      // ac: invokevirtual a/FZ.j (Ljava/lang/String;F)F
      // af: fsub
      // b0: fload 3
      // b1: lload 9
      // b3: aload 5
      // b5: bipush 6
      // b7: anewarray 4
      // ba: dup_x1
      // bb: swap
      // bc: bipush 5
      // bd: swap
      // be: aastore
      // bf: dup_x2
      // c0: dup_x2
      // c1: pop
      // c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c5: bipush 4
      // c6: swap
      // c7: aastore
      // c8: dup_x1
      // c9: swap
      // ca: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // cd: bipush 3
      // ce: swap
      // cf: aastore
      // d0: dup_x1
      // d1: swap
      // d2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d5: bipush 2
      // d6: swap
      // d7: aastore
      // d8: dup_x1
      // d9: swap
      // da: bipush 1
      // db: swap
      // dc: aastore
      // dd: dup_x1
      // de: swap
      // df: bipush 0
      // e0: swap
      // e1: aastore
      // e2: invokevirtual a/Dt.K ([Ljava/lang/Object;)V
      // e5: return
      // try (49 -> 58): 59 a/Pl
      // try (51 -> 64): 65 a/Pl
      // try (70 -> 73): 73 a/Pl
   }

   void F(Object[] param1) {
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
      // 04: checkcast a/wi
      // 07: astore 5
      // 09: dup
      // 0a: bipush 5
      // 0b: aaload
      // 0c: checkcast a/od
      // 0f: astore 2
      // 10: dup
      // 11: bipush 2
      // 12: aaload
      // 13: checkcast [I
      // 16: astore 7
      // 18: dup
      // 19: bipush 4
      // 1a: aaload
      // 1b: checkcast java/lang/Float
      // 1e: invokevirtual java/lang/Float.floatValue ()F
      // 21: fstore 6
      // 23: dup
      // 24: bipush 1
      // 25: aaload
      // 26: checkcast java/lang/Long
      // 29: invokevirtual java/lang/Long.longValue ()J
      // 2c: lstore 3
      // 2d: dup
      // 2e: bipush 3
      // 2f: aaload
      // 30: checkcast java/lang/Float
      // 33: invokevirtual java/lang/Float.floatValue ()F
      // 36: fstore 8
      // 38: pop
      // 39: getstatic a/Dt.a J
      // 3c: lload 3
      // 3d: lxor
      // 3e: lstore 3
      // 3f: lload 3
      // 40: dup2
      // 41: ldc2_w 75160512353570
      // 44: lxor
      // 45: lstore 9
      // 47: pop2
      // 48: ldc2_w 744639154461061713
      // 4b: lload 3
      // 4c: invokedynamic ã (JJ)[La/AY; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: astore 11
      // 53: aload 5
      // 55: ifnull 8a
      // 58: aload 7
      // 5a: ldc2_w -769656308538162810
      // 5d: lload 3
      // 5e: lcmp
      // 5f: ifge 86
      // 62: aload 11
      // 64: ifnull 86
      // 67: goto 74
      // 6a: ldc2_w 744684670402815711
      // 6d: lload 3
      // 6e: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: ifnull 8a
      // 77: goto 84
      // 7a: ldc2_w 744684670402815711
      // 7d: lload 3
      // 7e: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 7
      // 86: arraylength
      // 87: ifne 95
      // 8a: return
      // 8b: ldc2_w 744684670402815711
      // 8e: lload 3
      // 8f: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/Dt.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: aload 0
      // 96: aload 5
      // 98: aload 7
      // 9a: fload 8
      // 9c: aload 5
      // 9e: invokevirtual a/wi.B ()La/FZ;
      // a1: aload 7
      // a3: aload 5
      // a5: invokevirtual a/wi.E ()F
      // a8: invokevirtual a/FZ.O ([IF)F
      // ab: fsub
      // ac: lload 9
      // ae: dup2_x1
      // af: pop2
      // b0: fload 6
      // b2: aload 2
      // b3: bipush 6
      // b5: anewarray 4
      // b8: dup_x1
      // b9: swap
      // ba: bipush 5
      // bb: swap
      // bc: aastore
      // bd: dup_x1
      // be: swap
      // bf: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // c2: bipush 4
      // c3: swap
      // c4: aastore
      // c5: dup_x1
      // c6: swap
      // c7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // ca: bipush 3
      // cb: swap
      // cc: aastore
      // cd: dup_x2
      // ce: dup_x2
      // cf: pop
      // d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d3: bipush 2
      // d4: swap
      // d5: aastore
      // d6: dup_x1
      // d7: swap
      // d8: bipush 1
      // d9: swap
      // da: aastore
      // db: dup_x1
      // dc: swap
      // dd: bipush 0
      // de: swap
      // df: aastore
      // e0: invokevirtual a/Dt.G ([Ljava/lang/Object;)V
      // e3: return
      // try (49 -> 58): 59 a/Pl
      // try (51 -> 64): 65 a/Pl
      // try (70 -> 73): 73 a/Pl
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
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 45;
         case 1 -> 53;
         case 2 -> 27;
         case 3 -> 7;
         case 4 -> 37;
         case 5 -> 54;
         case 6 -> 40;
         case 7 -> 19;
         case 8 -> 30;
         case 9 -> 5;
         case 10 -> 42;
         case 11 -> 28;
         case 12 -> 50;
         case 13 -> 49;
         case 14 -> 15;
         case 15 -> 60;
         case 16 -> 1;
         case 17 -> 46;
         case 18 -> 52;
         case 19 -> 16;
         case 20 -> 31;
         case 21 -> 63;
         case 22 -> 48;
         case 23 -> 32;
         case 24 -> 59;
         case 25 -> 25;
         case 26 -> 58;
         case 27 -> 11;
         case 28 -> 26;
         case 29 -> 8;
         case 30 -> 2;
         case 31 -> 17;
         case 32 -> 57;
         case 33 -> 61;
         case 34 -> 35;
         case 35 -> 24;
         case 36 -> 14;
         case 37 -> 0;
         case 38 -> 47;
         case 39 -> 18;
         case 40 -> 23;
         case 41 -> 22;
         case 42 -> 21;
         case 43 -> 56;
         case 44 -> 55;
         case 45 -> 51;
         case 46 -> 29;
         case 47 -> 10;
         case 48 -> 34;
         case 49 -> 39;
         case 50 -> 13;
         case 51 -> 20;
         case 52 -> 33;
         case 53 -> 38;
         case 54 -> 6;
         case 55 -> 41;
         case 56 -> 3;
         case 57 -> 44;
         case 58 -> 12;
         case 59 -> 62;
         case 60 -> 9;
         case 61 -> 43;
         case 62 -> 4;
         default -> 36;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "\u000eh\n\u0011";
      b[1] = "]/F2\\n=";
      b[2] = "l7SL";
      b[3] = "\u0010gkG";
      b[4] = ")g\\vsF\"hM9\u0012H)cIc";
      b[5] = "%\t\"4 -p^\u0013\u001eJ/-\u001fpj'42\u001f\u0013";
      b[6] = "G]\u0010x)\u000b\u0013\u0000KxO\u0018}_Yrp\u001b@\u0003\u001a-vqG\u001c\u001bv%L\u001b_DpO";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Dt.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(338286850754524L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(338286850754524L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(338286850754524L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 213 && var8 != 'R' && var8 != 'a') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 227) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'R') {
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
         throw new RuntimeException("a/Dt" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
