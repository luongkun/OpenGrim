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
import org.jspecify.annotations.Nullable;

public class ja {
   private static int[] h;
   private static final long a = odd.GL(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[9];
   private static final String[] c = new String[9];

   public ja() {
      QO.f(this);
   }

   public boolean x(km param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ja.a J
      // 003: ldc2_w 16040014045102
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 42252202403152
      // 00f: lxor
      // 010: lstore 8
      // 012: dup2
      // 013: ldc2_w 131567410820293
      // 016: lxor
      // 017: lstore 10
      // 019: pop2
      // 01a: ldc2_w -7485134747659899102
      // 01d: lload 6
      // 01f: invokedynamic I (JJ)[I bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 12
      // 026: getstatic a/an.L La/mx;
      // 029: aload 12
      // 02b: ifnonnull 055
      // 02e: invokeinterface a/mx.B ()La/z1; 1
      // 033: ifnull 0a1
      // 036: goto 044
      // 039: ldc2_w -7485838153974922144
      // 03c: lload 6
      // 03e: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: getstatic a/an.L La/mx;
      // 047: goto 055
      // 04a: ldc2_w -7485838153974922144
      // 04d: lload 6
      // 04f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 12
      // 057: ifnonnull 081
      // 05a: invokeinterface a/mx.K ()La/sP; 1
      // 05f: ifnull 0a1
      // 062: goto 070
      // 065: ldc2_w -7485838153974922144
      // 068: lload 6
      // 06a: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: getstatic a/an.L La/mx;
      // 073: goto 081
      // 076: ldc2_w -7485838153974922144
      // 079: lload 6
      // 07b: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: invokeinterface a/mx.B ()La/z1; 1
      // 086: invokeinterface a/z1.r ()Z 1
      // 08b: aload 12
      // 08d: ifnonnull 0a2
      // 090: ifne 0a3
      // 093: goto 0a1
      // 096: ldc2_w -7485838153974922144
      // 099: lload 6
      // 09b: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: bipush 0
      // 0a2: ireturn
      // 0a3: lload 10
      // 0a5: bipush 1
      // 0a6: anewarray 4
      // 0a9: dup_x2
      // 0aa: dup_x2
      // 0ab: pop
      // 0ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0af: bipush 0
      // 0b0: swap
      // 0b1: aastore
      // 0b2: invokestatic a/ja.q ([Ljava/lang/Object;)La/C00;
      // 0b5: astore 13
      // 0b7: aload 13
      // 0b9: ifnonnull 0c9
      // 0bc: bipush 0
      // 0bd: ireturn
      // 0be: ldc2_w -7485838153974922144
      // 0c1: lload 6
      // 0c3: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 1
      // 0ca: dload 2
      // 0cb: dload 4
      // 0cd: invokeinterface a/km.z (DD)La/CuF; 5
      // 0d2: astore 14
      // 0d4: aload 14
      // 0d6: aload 12
      // 0d8: ifnonnull 0ee
      // 0db: ifnull 109
      // 0de: goto 0ec
      // 0e1: ldc2_w -7485838153974922144
      // 0e4: lload 6
      // 0e6: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 14
      // 0ee: aload 12
      // 0f0: ifnonnull 118
      // 0f3: invokeinterface a/CuF.D ()Z 1
      // 0f8: ifne 116
      // 0fb: goto 109
      // 0fe: ldc2_w -7485838153974922144
      // 101: lload 6
      // 103: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: bipush 0
      // 10a: ireturn
      // 10b: ldc2_w -7485838153974922144
      // 10e: lload 6
      // 110: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: aload 14
      // 118: invokeinterface a/CuF.L ()La/Pg; 1
      // 11d: astore 15
      // 11f: aload 15
      // 121: invokeinterface a/Pg.W ()Z 1
      // 126: aload 12
      // 128: ifnonnull 19a
      // 12b: ifne 18b
      // 12e: goto 13c
      // 131: ldc2_w -7485838153974922144
      // 134: lload 6
      // 136: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: aload 15
      // 13e: invokeinterface a/Pg.s ()I 1
      // 143: aload 12
      // 145: ifnonnull 19a
      // 148: goto 156
      // 14b: ldc2_w -7485838153974922144
      // 14e: lload 6
      // 150: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: aload 15
      // 158: invokeinterface a/Pg.m ()I 1
      // 15d: if_icmpge 18b
      // 160: goto 16e
      // 163: ldc2_w -7485838153974922144
      // 166: lload 6
      // 168: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: aload 13
      // 170: aload 15
      // 172: invokeinterface a/Pg.Q ()La/CNH; 1
      // 177: invokevirtual a/C00.d (La/CNH;)La/x1;
      // 17a: ifnonnull 19b
      // 17d: goto 18b
      // 180: ldc2_w -7485838153974922144
      // 183: lload 6
      // 185: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: bipush 0
      // 18c: goto 19a
      // 18f: ldc2_w -7485838153974922144
      // 192: lload 6
      // 194: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: athrow
      // 19a: ireturn
      // 19b: lload 8
      // 19d: aload 14
      // 19f: bipush 2
      // 1a0: anewarray 4
      // 1a3: dup_x1
      // 1a4: swap
      // 1a5: bipush 1
      // 1a6: swap
      // 1a7: aastore
      // 1a8: dup_x2
      // 1a9: dup_x2
      // 1aa: pop
      // 1ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ae: bipush 0
      // 1af: swap
      // 1b0: aastore
      // 1b1: invokestatic a/ja.O ([Ljava/lang/Object;)I
      // 1b4: istore 16
      // 1b6: iload 16
      // 1b8: aload 12
      // 1ba: ifnonnull 1de
      // 1bd: bipush -1
      // 1be: if_icmpne 1df
      // 1c1: goto 1cf
      // 1c4: ldc2_w -7485838153974922144
      // 1c7: lload 6
      // 1c9: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: athrow
      // 1cf: bipush 0
      // 1d0: goto 1de
      // 1d3: ldc2_w -7485838153974922144
      // 1d6: lload 6
      // 1d8: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: athrow
      // 1de: ireturn
      // 1df: aload 15
      // 1e1: invokeinterface a/Pg.Q ()La/Pg; 1
      // 1e6: astore 17
      // 1e8: aload 17
      // 1ea: aload 15
      // 1ec: invokeinterface a/Pg.m ()I 1
      // 1f1: invokeinterface a/Pg.v (I)V 2
      // 1f6: getstatic a/an.L La/mx;
      // 1f9: invokeinterface a/mx.B ()La/z1; 1
      // 1fe: invokeinterface a/z1.h ()La/KR; 1
      // 203: iload 16
      // 205: invokeinterface a/KR.U (I)La/CuF; 2
      // 20a: aload 17
      // 20c: invokeinterface a/CuF.C (La/Pg;)V 2
      // 211: getstatic a/an.L La/mx;
      // 214: invokeinterface a/mx.K ()La/sP; 1
      // 219: aload 17
      // 21b: iload 16
      // 21d: invokeinterface a/sP.h (La/Pg;I)V 3
      // 222: bipush 1
      // 223: ireturn
      // try (18 -> 23): 24 a/Pl
      // try (21 -> 29): 30 a/Pl
      // try (34 -> 38): 39 a/Pl
      // try (36 -> 44): 45 a/Pl
      // try (49 -> 54): 55 a/Pl
      // try (73 -> 77): 77 a/Pl
      // try (86 -> 90): 91 a/Pl
      // try (96 -> 100): 101 a/Pl
      // try (98 -> 107): 107 a/Pl
      // try (114 -> 119): 120 a/Pl
      // try (118 -> 128): 129 a/Pl
      // try (124 -> 136): 137 a/Pl
      // try (133 -> 146): 147 a/Pl
      // try (141 -> 152): 153 a/Pl
      // try (176 -> 181): 182 a/Pl
      // try (179 -> 187): 188 a/Pl
   }

   @EventHandler
   public void f(Ym param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ja.a J
      // 003: ldc2_w 65792266354927
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 73564253694852
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: ldc2_w 530933111965413475
      // 014: lload 2
      // 015: invokedynamic I (JJ)[I bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: lload 4
      // 01c: bipush 1
      // 01d: anewarray 4
      // 020: dup_x2
      // 021: dup_x2
      // 022: pop
      // 023: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 026: bipush 0
      // 027: swap
      // 028: aastore
      // 029: invokestatic a/ja.q ([Ljava/lang/Object;)La/C00;
      // 02c: astore 7
      // 02e: astore 6
      // 030: aload 7
      // 032: ifnonnull 040
      // 035: return
      // 036: ldc2_w 530792110530419489
      // 039: lload 2
      // 03a: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: aload 1
      // 041: invokevirtual a/Ym.A ()La/km;
      // 044: astore 8
      // 046: invokestatic a/_P.N ()La/Cz;
      // 049: astore 9
      // 04b: aload 8
      // 04d: invokeinterface a/km.z ()La/KR; 1
      // 052: invokeinterface a/KR.S ()Ljava/util/List; 1
      // 057: astore 10
      // 059: bipush 0
      // 05a: istore 11
      // 05c: iload 11
      // 05e: aload 10
      // 060: invokeinterface java/util/List.size ()I 1
      // 065: if_icmpge 117
      // 068: aload 10
      // 06a: iload 11
      // 06c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 071: checkcast a/CuF
      // 074: astore 12
      // 076: aload 12
      // 078: invokeinterface a/CuF.L ()La/Pg; 1
      // 07d: astore 13
      // 07f: aload 13
      // 081: invokeinterface a/Pg.W ()Z 1
      // 086: ifeq 09b
      // 089: aload 6
      // 08b: ifnull 10f
      // 08e: goto 09b
      // 091: ldc2_w 530792110530419489
      // 094: lload 2
      // 095: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: aload 7
      // 09d: aload 13
      // 09f: invokeinterface a/Pg.Q ()La/CNH; 1
      // 0a4: invokevirtual a/C00.d (La/CNH;)La/x1;
      // 0a7: astore 14
      // 0a9: aload 14
      // 0ab: ifnonnull 0c0
      // 0ae: aload 6
      // 0b0: ifnull 10f
      // 0b3: goto 0c0
      // 0b6: ldc2_w 530792110530419489
      // 0b9: lload 2
      // 0ba: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: aload 9
      // 0c2: iload 11
      // 0c4: aload 8
      // 0c6: invokeinterface a/km.C ()I 1
      // 0cb: aload 12
      // 0cd: invokeinterface a/CuF.d ()I 1
      // 0d2: iadd
      // 0d3: i2f
      // 0d4: aload 8
      // 0d6: invokeinterface a/km.O ()I 1
      // 0db: aload 12
      // 0dd: invokeinterface a/CuF.N ()I 1
      // 0e2: iadd
      // 0e3: i2f
      // 0e4: aload 14
      // 0e6: invokevirtual a/x1.N ()I
      // 0e9: ifle 109
      // 0ec: goto 0f9
      // 0ef: ldc2_w 530792110530419489
      // 0f2: lload 2
      // 0f3: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: getstatic a/fD.i La/fD;
      // 0fc: goto 10c
      // 0ff: ldc2_w 530792110530419489
      // 102: lload 2
      // 103: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: getstatic a/fD.F La/fD;
      // 10c: invokevirtual a/Cz.q (IFFLa/fD;)V
      // 10f: iinc 11 1
      // 112: aload 6
      // 114: ifnull 05c
      // 117: return
      // try (26 -> 29): 29 a/Pl
      // try (56 -> 61): 62 a/Pl
      // try (71 -> 75): 76 a/Pl
      // try (73 -> 97): 98 a/Pl
      // try (80 -> 104): 104 a/Pl
   }

   private static @Nullable C00 q(Object[] param0) {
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
      // 0b: pop
      // 0c: getstatic a/ja.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w -1483561731528844204
      // 15: lload 1
      // 16: invokedynamic I (JJ)[I bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: invokestatic a/_P.U ()La/po;
      // 1e: astore 4
      // 20: astore 3
      // 21: aload 4
      // 23: aload 3
      // 24: ifnonnull 39
      // 27: ifnull 50
      // 2a: goto 37
      // 2d: ldc2_w -1483139817489156330
      // 30: lload 1
      // 31: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 4
      // 39: aload 3
      // 3a: ifnonnull 60
      // 3d: invokevirtual a/po.G ()Z
      // 40: ifne 5e
      // 43: goto 50
      // 46: ldc2_w -1483139817489156330
      // 49: lload 1
      // 4a: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aconst_null
      // 51: goto 66
      // 54: ldc2_w -1483139817489156330
      // 57: lload 1
      // 58: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 4
      // 60: invokevirtual a/po.q ()La/C0i;
      // 63: invokevirtual a/C0i.G ()La/C00;
      // 66: areturn
      // try (18 -> 22): 23 a/Pl
      // try (28 -> 32): 33 a/Pl
      // try (30 -> 39): 39 a/Pl
   }

   private static int O(Object[] param0) {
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
      // 0e: checkcast a/CuF
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/ja.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w 4250278411778837953
      // 1c: lload 1
      // 1d: invokedynamic I (JJ)[I bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: getstatic a/an.L La/mx;
      // 25: invokeinterface a/mx.B ()La/z1; 1
      // 2a: invokeinterface a/z1.h ()La/KR; 1
      // 2f: astore 5
      // 31: bipush 0
      // 32: istore 6
      // 34: astore 4
      // 36: iload 6
      // 38: aload 5
      // 3a: invokeinterface a/KR.S ()Ljava/util/List; 1
      // 3f: invokeinterface java/util/List.size ()I 1
      // 44: if_icmpge d6
      // 47: aload 5
      // 49: invokeinterface a/KR.S ()Ljava/util/List; 1
      // 4e: iload 6
      // 50: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 55: checkcast a/CuF
      // 58: astore 7
      // 5a: aload 4
      // 5c: lload 1
      // 5d: lconst_1
      // 5e: lcmp
      // 5f: ifle d3
      // 62: ifnonnull d1
      // 65: aload 7
      // 67: aload 3
      // 68: invokeinterface a/CuF.D (La/CuF;)Z 2
      // 6d: aload 4
      // 6f: ifnonnull d7
      // 72: goto 7f
      // 75: ldc2_w 4251263859988948611
      // 78: lload 1
      // 79: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: ifeq ce
      // 82: goto 8f
      // 85: ldc2_w 4251263859988948611
      // 88: lload 1
      // 89: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: aload 7
      // 91: invokeinterface a/CuF.z ()I 1
      // 96: aload 4
      // 98: ifnonnull cd
      // 9b: goto a8
      // 9e: ldc2_w 4251263859988948611
      // a1: lload 1
      // a2: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: aload 3
      // a9: invokeinterface a/CuF.z ()I 1
      // ae: if_icmpne ce
      // b1: goto be
      // b4: ldc2_w 4251263859988948611
      // b7: lload 1
      // b8: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: iload 6
      // c0: goto cd
      // c3: ldc2_w 4251263859988948611
      // c6: lload 1
      // c7: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/ja.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: athrow
      // cd: ireturn
      // ce: iinc 6 1
      // d1: aload 4
      // d3: ifnull 36
      // d6: bipush -1
      // d7: ireturn
      // try (38 -> 49): 50 a/Pl
      // try (44 -> 55): 56 a/Pl
      // try (54 -> 64): 65 a/Pl
      // try (60 -> 72): 73 a/Pl
      // try (69 -> 78): 79 a/Pl
   }

   public static void t(int[] var0) {
      h = var0;
   }

   public static int[] e() {
      return h;
   }

   static {
      long var0 = a ^ 64401359421135L;
      a();
      if (a<"I">(-468865160669557181L, var0) != null) {
         a<"I">(new int[4], -469037610396254917L, var0);
      }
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
         case 0 -> 16;
         case 1 -> 62;
         case 2 -> 25;
         case 3 -> 57;
         case 4 -> 45;
         case 5 -> 0;
         case 6 -> 10;
         case 7 -> 55;
         case 8 -> 13;
         case 9 -> 4;
         case 10 -> 6;
         case 11 -> 51;
         case 12 -> 43;
         case 13 -> 12;
         case 14 -> 9;
         case 15 -> 23;
         case 16 -> 19;
         case 17 -> 47;
         case 18 -> 48;
         case 19 -> 63;
         case 20 -> 14;
         case 21 -> 41;
         case 22 -> 59;
         case 23 -> 44;
         case 24 -> 8;
         case 25 -> 58;
         case 26 -> 54;
         case 27 -> 11;
         case 28 -> 3;
         case 29 -> 50;
         case 30 -> 24;
         case 31 -> 15;
         case 32 -> 22;
         case 33 -> 18;
         case 34 -> 27;
         case 35 -> 56;
         case 36 -> 2;
         case 37 -> 31;
         case 38 -> 26;
         case 39 -> 28;
         case 40 -> 46;
         case 41 -> 52;
         case 42 -> 1;
         case 43 -> 21;
         case 44 -> 33;
         case 45 -> 35;
         case 46 -> 42;
         case 47 -> 40;
         case 48 -> 5;
         case 49 -> 20;
         case 50 -> 36;
         case 51 -> 30;
         case 52 -> 61;
         case 53 -> 29;
         case 54 -> 53;
         case 55 -> 39;
         case 56 -> 49;
         case 57 -> 38;
         case 58 -> 32;
         case 59 -> 60;
         case 60 -> 7;
         case 61 -> 37;
         case 62 -> 17;
         default -> 34;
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
      b[0] = "My\u0018\t";
      b[1] = "`hN\u0001";
      b[2] = "\u0005j";
      b[3] = "\u00129";
      b[4] = void.class;
      c[4] = "java/lang/Void";
      b[5] = "'RA6yz,]Py\u0018t'VT#";
      b[6] = "9\u001f)ID]d\u0001!*B`~[3HY\n:\t5*Q[f\u0002#@\u0015\t``";
      b[7] = "k\u001f#Q\u0003\u00166\u0001+2\u0010+l\u000f S]G)\u000b*Ul\u0010l\u00058R\u001eOj\u000522";
      b[8] = "C\u0015/7\\9\u001e\u000b'T^\u0004D\u0005,5\u0002h\u0001\u0001&33";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, ja.class.getClassLoader());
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
            var12 = b(407383676726553L, 0L);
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
            var23 = b(407383676726553L, 0L);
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
            var23 = b(407383676726553L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 205 && var8 != '$' && var8 != 'k' && var8 != 'w') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'N') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 205) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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
         throw new RuntimeException("a/ja" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
