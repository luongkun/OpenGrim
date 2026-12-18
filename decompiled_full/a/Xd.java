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

public enum Xd {
   private static final long a = odd.Rp(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[8];
   private static final String[] f = new String[8];

   public static boolean C(TD param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Xd.a J
      // 003: ldc2_w 15365982146333
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 63279184318939
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 124204513094963
      // 013: lxor
      // 014: dup2
      // 015: bipush 48
      // 017: lushr
      // 018: l2i
      // 019: istore 5
      // 01b: dup2
      // 01c: bipush 16
      // 01e: lshl
      // 01f: bipush 32
      // 021: lushr
      // 022: l2i
      // 023: istore 6
      // 025: dup2
      // 026: bipush 48
      // 028: lshl
      // 029: bipush 48
      // 02b: lushr
      // 02c: l2i
      // 02d: istore 7
      // 02f: pop2
      // 030: dup2
      // 031: ldc2_w 89505565844135
      // 034: lxor
      // 035: lstore 8
      // 037: dup2
      // 038: ldc2_w 70285790636304
      // 03b: lxor
      // 03c: lstore 10
      // 03e: pop2
      // 03f: ldc2_w -4559481674224335839
      // 042: lload 1
      // 043: invokedynamic I (JJ)I bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: istore 12
      // 04a: aload 0
      // 04b: iload 12
      // 04d: ifne 095
      // 050: instanceof a/e_
      // 053: ifeq 094
      // 056: goto 063
      // 059: ldc2_w -4559359517734056256
      // 05c: lload 1
      // 05d: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aload 0
      // 064: iload 12
      // 066: ifne 095
      // 069: goto 076
      // 06c: ldc2_w -4559359517734056256
      // 06f: lload 1
      // 070: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: checkcast a/e_
      // 079: astore 13
      // 07b: aload 13
      // 07d: invokevirtual a/e_.jB ()La/FO;
      // 080: invokeinterface a/FO.U ()Z 1
      // 085: ifeq 094
      // 088: bipush 0
      // 089: ireturn
      // 08a: ldc2_w -4559359517734056256
      // 08d: lload 1
      // 08e: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: aload 0
      // 095: invokeinterface a/TD.properties ()La/Lr; 1
      // 09a: invokevirtual a/Lr.UU ()La/oI;
      // 09d: astore 13
      // 09f: aload 13
      // 0a1: invokevirtual a/oI.jz ()La/KO;
      // 0a4: invokevirtual a/KO.W ()Z
      // 0a7: iload 12
      // 0a9: ifne 111
      // 0ac: ifne 110
      // 0af: goto 0bc
      // 0b2: ldc2_w -4559359517734056256
      // 0b5: lload 1
      // 0b6: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: aload 13
      // 0be: invokevirtual a/oI.fK ()La/d1;
      // 0c1: instanceof a/dd
      // 0c4: iload 12
      // 0c6: ifne 111
      // 0c9: goto 0d6
      // 0cc: ldc2_w -4559359517734056256
      // 0cf: lload 1
      // 0d0: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: ifeq 110
      // 0d9: goto 0e6
      // 0dc: ldc2_w -4559359517734056256
      // 0df: lload 1
      // 0e0: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: aload 13
      // 0e8: invokevirtual a/oI.Ry ()La/E8;
      // 0eb: instanceof a/n3
      // 0ee: iload 12
      // 0f0: ifne 128
      // 0f3: goto 100
      // 0f6: ldc2_w -4559359517734056256
      // 0f9: lload 1
      // 0fa: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: ifne 112
      // 103: goto 110
      // 106: ldc2_w -4559359517734056256
      // 109: lload 1
      // 10a: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: bipush 0
      // 111: ireturn
      // 112: aload 0
      // 113: iload 12
      // 115: ifne 173
      // 118: instanceof a/e_
      // 11b: goto 128
      // 11e: ldc2_w -4559359517734056256
      // 121: lload 1
      // 122: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: ifeq 172
      // 12b: aload 0
      // 12c: checkcast a/e_
      // 12f: iload 12
      // 131: ifne 173
      // 134: goto 141
      // 137: ldc2_w -4559359517734056256
      // 13a: lload 1
      // 13b: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: astore 14
      // 143: lload 8
      // 145: aload 14
      // 147: aload 13
      // 149: bipush 3
      // 14a: anewarray 123
      // 14d: dup_x1
      // 14e: swap
      // 14f: bipush 2
      // 150: swap
      // 151: aastore
      // 152: dup_x1
      // 153: swap
      // 154: bipush 1
      // 155: swap
      // 156: aastore
      // 157: dup_x2
      // 158: dup_x2
      // 159: pop
      // 15a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15d: bipush 0
      // 15e: swap
      // 15f: aastore
      // 160: invokestatic a/Xd.P ([Ljava/lang/Object;)Z
      // 163: ifeq 172
      // 166: bipush 1
      // 167: ireturn
      // 168: ldc2_w -4559359517734056256
      // 16b: lload 1
      // 16c: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: aload 0
      // 173: instanceof a/e_
      // 176: iload 12
      // 178: ifne 1c0
      // 17b: ifeq 1b9
      // 17e: goto 18b
      // 181: ldc2_w -4559359517734056256
      // 184: lload 1
      // 185: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: aload 0
      // 18c: checkcast a/e_
      // 18f: astore 14
      // 191: aload 14
      // 193: aload 13
      // 195: invokestatic a/Xd.j (La/e_;La/oI;)Z
      // 198: iload 12
      // 19a: ifne 1c0
      // 19d: ifeq 1b9
      // 1a0: goto 1ad
      // 1a3: ldc2_w -4559359517734056256
      // 1a6: lload 1
      // 1a7: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: athrow
      // 1ad: bipush 1
      // 1ae: ireturn
      // 1af: ldc2_w -4559359517734056256
      // 1b2: lload 1
      // 1b3: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: athrow
      // 1b9: aload 13
      // 1bb: invokevirtual a/oI.vF ()D
      // 1be: dconst_1
      // 1bf: dcmpl
      // 1c0: iload 12
      // 1c2: ifne 226
      // 1c5: ifne 225
      // 1c8: goto 1d5
      // 1cb: ldc2_w -4559359517734056256
      // 1ce: lload 1
      // 1cf: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: athrow
      // 1d5: aload 13
      // 1d7: iload 5
      // 1d9: i2s
      // 1da: iload 6
      // 1dc: iload 7
      // 1de: i2c
      // 1df: bipush 4
      // 1e0: anewarray 123
      // 1e3: dup_x1
      // 1e4: swap
      // 1e5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e8: bipush 3
      // 1e9: swap
      // 1ea: aastore
      // 1eb: dup_x1
      // 1ec: swap
      // 1ed: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f0: bipush 2
      // 1f1: swap
      // 1f2: aastore
      // 1f3: dup_x1
      // 1f4: swap
      // 1f5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f8: bipush 1
      // 1f9: swap
      // 1fa: aastore
      // 1fb: dup_x1
      // 1fc: swap
      // 1fd: bipush 0
      // 1fe: swap
      // 1ff: aastore
      // 200: invokestatic a/Xd.r ([Ljava/lang/Object;)Z
      // 203: iload 12
      // 205: ifne 226
      // 208: goto 215
      // 20b: ldc2_w -4559359517734056256
      // 20e: lload 1
      // 20f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: athrow
      // 215: ifeq 227
      // 218: goto 225
      // 21b: ldc2_w -4559359517734056256
      // 21e: lload 1
      // 21f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: athrow
      // 225: bipush 0
      // 226: ireturn
      // 227: aload 0
      // 228: dup
      // 229: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 22c: pop
      // 22d: astore 14
      // 22f: bipush 0
      // 230: istore 15
      // 232: aload 14
      // 234: iload 12
      // 236: ifne 275
      // 239: iload 15
      // 23b: invokedynamic typeSwitch (La/TD;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/e_, a/re ]
      // 240: lookupswitch 134 2 0 38 1 92
      // 25c: ldc2_w -4559359517734056256
      // 25f: lload 1
      // 260: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: athrow
      // 266: aload 14
      // 268: goto 275
      // 26b: ldc2_w -4559359517734056256
      // 26e: lload 1
      // 26f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: athrow
      // 275: checkcast a/e_
      // 278: astore 16
      // 27a: aload 16
      // 27c: lload 3
      // 27d: aload 13
      // 27f: bipush 3
      // 280: anewarray 123
      // 283: dup_x1
      // 284: swap
      // 285: bipush 2
      // 286: swap
      // 287: aastore
      // 288: dup_x2
      // 289: dup_x2
      // 28a: pop
      // 28b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28e: bipush 1
      // 28f: swap
      // 290: aastore
      // 291: dup_x1
      // 292: swap
      // 293: bipush 0
      // 294: swap
      // 295: aastore
      // 296: invokestatic a/Xd.k ([Ljava/lang/Object;)Z
      // 299: goto 2c7
      // 29c: aload 14
      // 29e: checkcast a/re
      // 2a1: astore 17
      // 2a3: aload 17
      // 2a5: aload 13
      // 2a7: lload 10
      // 2a9: bipush 3
      // 2aa: anewarray 123
      // 2ad: dup_x2
      // 2ae: dup_x2
      // 2af: pop
      // 2b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b3: bipush 2
      // 2b4: swap
      // 2b5: aastore
      // 2b6: dup_x1
      // 2b7: swap
      // 2b8: bipush 1
      // 2b9: swap
      // 2ba: aastore
      // 2bb: dup_x1
      // 2bc: swap
      // 2bd: bipush 0
      // 2be: swap
      // 2bf: aastore
      // 2c0: invokestatic a/Xd.d ([Ljava/lang/Object;)Z
      // 2c3: goto 2c7
      // 2c6: bipush 0
      // 2c7: ireturn
      // try (45 -> 50): 51 a/Pl
      // try (48 -> 58): 59 a/Pl
      // try (65 -> 71): 71 a/Pl
      // try (79 -> 85): 86 a/Pl
      // try (84 -> 95): 96 a/Pl
      // try (90 -> 101): 102 a/Pl
      // try (100 -> 111): 112 a/Pl
      // try (106 -> 117): 118 a/Pl
      // try (124 -> 128): 129 a/Pl
      // try (133 -> 138): 139 a/Pl
      // try (144 -> 170): 170 a/Pl
      // try (175 -> 179): 180 a/Pl
      // try (187 -> 193): 194 a/Pl
      // try (192 -> 200): 200 a/Pl
      // try (208 -> 211): 212 a/Pl
      // try (210 -> 250): 251 a/Pl
      // try (216 -> 256): 257 a/Pl
      // try (270 -> 276): 276 a/Pl
      // try (273 -> 281): 282 a/Pl
   }

   private static boolean P(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/e_
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast a/oI
      // 019: astore 1
      // 01a: pop
      // 01b: getstatic a/Xd.a J
      // 01e: lload 2
      // 01f: lxor
      // 020: lstore 2
      // 021: ldc2_w 7907172812272041344
      // 024: lload 2
      // 025: invokedynamic I (JJ)I bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: istore 5
      // 02c: aload 1
      // 02d: invokevirtual a/oI.oW ()Ljava/util/List;
      // 030: invokeinterface java/util/List.isEmpty ()Z 1
      // 035: iload 5
      // 037: ifeq 0e2
      // 03a: ifeq 0d4
      // 03d: goto 04a
      // 040: ldc2_w 7907056804545881026
      // 043: lload 2
      // 044: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: aload 1
      // 04b: invokevirtual a/oI.o6 ()Ljava/util/List;
      // 04e: invokeinterface java/util/List.isEmpty ()Z 1
      // 053: iload 5
      // 055: ifeq 0e2
      // 058: goto 065
      // 05b: ldc2_w 7907056804545881026
      // 05e: lload 2
      // 05f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: ifeq 0d4
      // 068: goto 075
      // 06b: ldc2_w 7907056804545881026
      // 06e: lload 2
      // 06f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: aload 1
      // 076: invokevirtual a/oI.oi ()Ljava/util/List;
      // 079: invokeinterface java/util/List.size ()I 1
      // 07e: iload 5
      // 080: ifeq 0e2
      // 083: goto 090
      // 086: ldc2_w 7907056804545881026
      // 089: lload 2
      // 08a: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: bipush 1
      // 091: if_icmpne 0d4
      // 094: goto 0a1
      // 097: ldc2_w 7907056804545881026
      // 09a: lload 2
      // 09b: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: aload 1
      // 0a2: invokevirtual a/oI.oi ()Ljava/util/List;
      // 0a5: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 0aa: iload 5
      // 0ac: ifeq 0ec
      // 0af: goto 0bc
      // 0b2: ldc2_w 7907056804545881026
      // 0b5: lload 2
      // 0b6: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: checkcast a/g0
      // 0bf: invokeinterface a/g0.visible ()Z 1
      // 0c4: ifne 0e3
      // 0c7: goto 0d4
      // 0ca: ldc2_w 7907056804545881026
      // 0cd: lload 2
      // 0ce: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: bipush 0
      // 0d5: goto 0e2
      // 0d8: ldc2_w 7907056804545881026
      // 0db: lload 2
      // 0dc: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: ireturn
      // 0e3: aload 1
      // 0e4: invokevirtual a/oI.oi ()Ljava/util/List;
      // 0e7: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 0ec: checkcast a/g0
      // 0ef: astore 6
      // 0f1: aload 6
      // 0f3: lconst_1
      // 0f4: lload 2
      // 0f5: lcmp
      // 0f6: ifge 167
      // 0f9: iload 5
      // 0fb: ifeq 167
      // 0fe: instanceof a/Hf
      // 101: ifeq 165
      // 104: goto 111
      // 107: ldc2_w 7907056804545881026
      // 10a: lload 2
      // 10b: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: aload 4
      // 113: invokevirtual a/e_.jB ()La/FO;
      // 116: instanceof a/fI
      // 119: iload 5
      // 11b: ifeq 1b2
      // 11e: goto 12b
      // 121: ldc2_w 7907056804545881026
      // 124: lload 2
      // 125: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: ifne 1b1
      // 12e: goto 13b
      // 131: ldc2_w 7907056804545881026
      // 134: lload 2
      // 135: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 4
      // 13d: invokevirtual a/e_.jB ()La/FO;
      // 140: instanceof a/CEG
      // 143: iload 5
      // 145: ifeq 1b2
      // 148: goto 155
      // 14b: ldc2_w 7907056804545881026
      // 14e: lload 2
      // 14f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: ifne 1b1
      // 158: goto 165
      // 15b: ldc2_w 7907056804545881026
      // 15e: lload 2
      // 15f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: aload 6
      // 167: instanceof a/gD
      // 16a: ldc2_w 1254476818339876923
      // 16d: lload 2
      // 16e: lcmp
      // 16f: ifle 19c
      // 172: iload 5
      // 174: ifeq 19c
      // 177: ifeq 1b5
      // 17a: goto 187
      // 17d: ldc2_w 7907056804545881026
      // 180: lload 2
      // 181: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: athrow
      // 187: aload 4
      // 189: invokevirtual a/e_.jB ()La/FO;
      // 18c: instanceof a/fI
      // 18f: goto 19c
      // 192: ldc2_w 7907056804545881026
      // 195: lload 2
      // 196: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: athrow
      // 19c: iload 5
      // 19e: ifeq 1b2
      // 1a1: ifeq 1b5
      // 1a4: goto 1b1
      // 1a7: ldc2_w 7907056804545881026
      // 1aa: lload 2
      // 1ab: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: athrow
      // 1b1: bipush 1
      // 1b2: goto 1b6
      // 1b5: bipush 0
      // 1b6: ireturn
      // try (26 -> 32): 33 a/Pl
      // try (31 -> 42): 43 a/Pl
      // try (37 -> 48): 49 a/Pl
      // try (47 -> 58): 59 a/Pl
      // try (53 -> 65): 66 a/Pl
      // try (63 -> 75): 76 a/Pl
      // try (70 -> 83): 84 a/Pl
      // try (80 -> 89): 90 a/Pl
      // try (100 -> 109): 110 a/Pl
      // try (107 -> 119): 120 a/Pl
      // try (114 -> 125): 126 a/Pl
      // try (124 -> 135): 136 a/Pl
      // try (130 -> 141): 142 a/Pl
      // try (147 -> 155): 156 a/Pl
      // try (154 -> 163): 164 a/Pl
      // try (168 -> 171): 172 a/Pl
   }

   public static boolean j(e_ param0, oI param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Xd.a J
      // 003: ldc2_w 91269474617218
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8636169704747971394
      // 00b: lload 2
      // 00c: invokedynamic I (JJ)I bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 0
      // 014: invokevirtual a/e_.jB ()La/FO;
      // 017: instanceof a/CEG
      // 01a: iload 4
      // 01c: ifne 128
      // 01f: ifne 10d
      // 022: goto 02f
      // 025: ldc2_w -8636012550940588449
      // 028: lload 2
      // 029: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: aload 0
      // 030: invokevirtual a/e_.jB ()La/FO;
      // 033: astore 6
      // 035: aload 6
      // 037: instanceof a/fI
      // 03a: iload 4
      // 03c: ifne 10c
      // 03f: ifeq 10b
      // 042: goto 04f
      // 045: ldc2_w -8636012550940588449
      // 048: lload 2
      // 049: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 6
      // 051: checkcast a/fI
      // 054: astore 5
      // 056: aload 5
      // 058: invokevirtual a/fI.BV ()D
      // 05b: dconst_0
      // 05c: dcmpl
      // 05d: iload 4
      // 05f: ifne 10c
      // 062: ifgt 10b
      // 065: goto 072
      // 068: ldc2_w -8636012550940588449
      // 06b: lload 2
      // 06c: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 5
      // 074: invokevirtual a/fI.m1 ()La/G4;
      // 077: invokevirtual a/G4.ga ()D
      // 07a: aload 5
      // 07c: invokevirtual a/fI.m1 ()La/G4;
      // 07f: invokevirtual a/G4.gJ ()D
      // 082: dcmpl
      // 083: iload 4
      // 085: ifne 10c
      // 088: goto 095
      // 08b: ldc2_w -8636012550940588449
      // 08e: lload 2
      // 08f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: ifne 10b
      // 098: goto 0a5
      // 09b: ldc2_w -8636012550940588449
      // 09e: lload 2
      // 09f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: aload 5
      // 0a7: invokevirtual a/fI.m1 ()La/G4;
      // 0aa: invokevirtual a/G4.gJ ()D
      // 0ad: aload 5
      // 0af: invokevirtual a/fI.m1 ()La/G4;
      // 0b2: invokevirtual a/G4.gC ()D
      // 0b5: dcmpl
      // 0b6: iload 4
      // 0b8: ifne 10c
      // 0bb: goto 0c8
      // 0be: ldc2_w -8636012550940588449
      // 0c1: lload 2
      // 0c2: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: ifne 10b
      // 0cb: goto 0d8
      // 0ce: ldc2_w -8636012550940588449
      // 0d1: lload 2
      // 0d2: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 5
      // 0da: invokevirtual a/fI.m1 ()La/G4;
      // 0dd: invokevirtual a/G4.gC ()D
      // 0e0: aload 5
      // 0e2: invokevirtual a/fI.m1 ()La/G4;
      // 0e5: invokevirtual a/G4.gl ()D
      // 0e8: dcmpl
      // 0e9: iload 4
      // 0eb: ifne 128
      // 0ee: goto 0fb
      // 0f1: ldc2_w -8636012550940588449
      // 0f4: lload 2
      // 0f5: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: ifeq 10d
      // 0fe: goto 10b
      // 101: ldc2_w -8636012550940588449
      // 104: lload 2
      // 105: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: bipush 0
      // 10c: ireturn
      // 10d: aload 1
      // 10e: iload 4
      // 110: ifne 13e
      // 113: invokevirtual a/oI.oW ()Ljava/util/List;
      // 116: invokeinterface java/util/List.isEmpty ()Z 1
      // 11b: goto 128
      // 11e: ldc2_w -8636012550940588449
      // 121: lload 2
      // 122: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: ifeq 245
      // 12b: aload 1
      // 12c: iload 4
      // 12e: ifne 15c
      // 131: goto 13e
      // 134: ldc2_w -8636012550940588449
      // 137: lload 2
      // 138: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: invokevirtual a/oI.o6 ()Ljava/util/List;
      // 141: invokeinterface java/util/List.isEmpty ()Z 1
      // 146: ifeq 245
      // 149: aload 1
      // 14a: iload 4
      // 14c: ifne 17e
      // 14f: goto 15c
      // 152: ldc2_w -8636012550940588449
      // 155: lload 2
      // 156: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: athrow
      // 15c: invokevirtual a/oI.oi ()Ljava/util/List;
      // 15f: invokeinterface java/util/List.size ()I 1
      // 164: bipush 1
      // 165: if_icmpne 245
      // 168: aload 1
      // 169: invokevirtual a/oI.oi ()Ljava/util/List;
      // 16c: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 171: goto 17e
      // 174: ldc2_w -8636012550940588449
      // 177: lload 2
      // 178: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: astore 7
      // 180: aload 7
      // 182: iload 4
      // 184: ifne 1a9
      // 187: instanceof a/Vz
      // 18a: ifeq 245
      // 18d: goto 19a
      // 190: ldc2_w -8636012550940588449
      // 193: lload 2
      // 194: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: athrow
      // 19a: aload 7
      // 19c: goto 1a9
      // 19f: ldc2_w -8636012550940588449
      // 1a2: lload 2
      // 1a3: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: checkcast a/Vz
      // 1ac: astore 6
      // 1ae: aload 6
      // 1b0: iload 4
      // 1b2: ifne 1dc
      // 1b5: invokevirtual a/Vz.visible ()Z
      // 1b8: ifeq 245
      // 1bb: goto 1c8
      // 1be: ldc2_w -8636012550940588449
      // 1c1: lload 2
      // 1c2: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: athrow
      // 1c8: aload 6
      // 1ca: iload 4
      // 1cc: ifne 1f4
      // 1cf: goto 1dc
      // 1d2: ldc2_w -8636012550940588449
      // 1d5: lload 2
      // 1d6: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: athrow
      // 1dc: invokevirtual a/Vz.blendMode ()La/KO;
      // 1df: getstatic a/KO.O La/KO;
      // 1e2: if_acmpne 245
      // 1e5: aload 6
      // 1e7: goto 1f4
      // 1ea: ldc2_w -8636012550940588449
      // 1ed: lload 2
      // 1ee: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: athrow
      // 1f4: invokevirtual a/Vz.jH ()La/pD;
      // 1f7: astore 7
      // 1f9: aload 7
      // 1fb: iload 4
      // 1fd: ifne 222
      // 200: instanceof a/sz
      // 203: ifeq 245
      // 206: goto 213
      // 209: ldc2_w -8636012550940588449
      // 20c: lload 2
      // 20d: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: athrow
      // 213: aload 7
      // 215: goto 222
      // 218: ldc2_w -8636012550940588449
      // 21b: lload 2
      // 21c: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: checkcast a/sz
      // 225: astore 5
      // 227: aload 5
      // 229: invokeinterface a/sz.properties ()La/m; 1
      // 22e: invokevirtual a/m.Ci ()La/KO;
      // 231: getstatic a/KO.O La/KO;
      // 234: if_acmpne 245
      // 237: bipush 1
      // 238: goto 246
      // 23b: ldc2_w -8636012550940588449
      // 23e: lload 2
      // 23f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: athrow
      // 245: bipush 0
      // 246: ireturn
      // try (8 -> 14): 15 a/Pl
      // try (22 -> 27): 28 a/Pl
      // try (35 -> 42): 43 a/Pl
      // try (41 -> 56): 57 a/Pl
      // try (47 -> 62): 63 a/Pl
      // try (61 -> 76): 77 a/Pl
      // try (67 -> 82): 83 a/Pl
      // try (81 -> 96): 97 a/Pl
      // try (87 -> 102): 103 a/Pl
      // try (109 -> 114): 115 a/Pl
      // try (119 -> 123): 124 a/Pl
      // try (128 -> 134): 135 a/Pl
      // try (139 -> 146): 147 a/Pl
      // try (152 -> 157): 158 a/Pl
      // try (155 -> 163): 164 a/Pl
      // try (170 -> 175): 176 a/Pl
      // try (173 -> 183): 184 a/Pl
      // try (188 -> 192): 193 a/Pl
      // try (199 -> 204): 205 a/Pl
      // try (202 -> 210): 211 a/Pl
      // try (217 -> 224): 224 a/Pl
   }

   private static boolean r(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Integer
      // 12: invokevirtual java/lang/Integer.intValue ()I
      // 15: istore 2
      // 16: dup
      // 17: bipush 3
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 1
      // 20: pop
      // 21: iload 2
      // 22: i2l
      // 23: bipush 48
      // 25: lshl
      // 26: iload 4
      // 28: i2l
      // 29: bipush 32
      // 2b: lshl
      // 2c: bipush 16
      // 2e: lushr
      // 2f: lor
      // 30: iload 1
      // 31: i2l
      // 32: bipush 48
      // 34: lshl
      // 35: bipush 48
      // 37: lushr
      // 38: lor
      // 39: getstatic a/Xd.a J
      // 3c: lxor
      // 3d: lstore 5
      // 3f: ldc2_w -6760128527229458761
      // 42: lload 5
      // 44: invokedynamic I (JJ)I bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: aload 0
      // 4a: bipush 0
      // 4b: aaload
      // 4c: checkcast a/oI
      // 4f: invokevirtual a/oI.oi ()Ljava/util/List;
      // 52: astore 8
      // 54: istore 7
      // 56: aload 8
      // 58: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 5d: astore 9
      // 5f: aload 9
      // 61: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 66: ifeq b0
      // 69: aload 9
      // 6b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 70: checkcast a/g0
      // 73: astore 10
      // 75: aload 10
      // 77: invokeinterface a/g0.visible ()Z 1
      // 7c: iload 7
      // 7e: iload 2
      // 7f: iflt 87
      // 82: ifne b1
      // 85: iload 7
      // 87: ifne aa
      // 8a: goto 98
      // 8d: ldc2_w -6760004384540709802
      // 90: lload 5
      // 92: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: ifeq ab
      // 9b: goto a9
      // 9e: ldc2_w -6760004384540709802
      // a1: lload 5
      // a3: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: bipush 1
      // aa: ireturn
      // ab: iload 7
      // ad: ifeq 5f
      // b0: bipush 0
      // b1: ireturn
      // try (61 -> 69): 70 a/Pl
      // try (67 -> 75): 76 a/Pl
   }

   private static boolean k(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/e_
      // 011: astore 3
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast a/oI
      // 018: astore 4
      // 01a: pop
      // 01b: getstatic a/Xd.a J
      // 01e: lload 1
      // 01f: lxor
      // 020: lstore 1
      // 021: lload 1
      // 022: dup2
      // 023: ldc2_w 22266272426109
      // 026: lxor
      // 027: lstore 5
      // 029: dup2
      // 02a: ldc2_w 56270172285258
      // 02d: lxor
      // 02e: dup2
      // 02f: bipush 32
      // 031: lushr
      // 032: l2i
      // 033: istore 7
      // 035: dup2
      // 036: bipush 32
      // 038: lshl
      // 039: bipush 48
      // 03b: lushr
      // 03c: l2i
      // 03d: istore 8
      // 03f: dup2
      // 040: bipush 48
      // 042: lshl
      // 043: bipush 48
      // 045: lushr
      // 046: l2i
      // 047: istore 9
      // 049: pop2
      // 04a: pop2
      // 04b: ldc2_w -2393800444756275460
      // 04e: lload 1
      // 04f: invokedynamic I (JJ)I bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: istore 10
      // 056: aload 3
      // 057: invokevirtual a/e_.jB ()La/FO;
      // 05a: instanceof a/fI
      // 05d: dup
      // 05e: istore 15
      // 060: iload 10
      // 062: ifeq 0b1
      // 065: ifne 094
      // 068: goto 075
      // 06b: ldc2_w -2393686636296515394
      // 06e: lload 1
      // 06f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: iload 15
      // 077: sipush 24596
      // 07a: ldc2_w 7588088686262097405
      // 07d: lload 1
      // 07e: lxor
      // 07f: invokedynamic n (IJ)I bsm=a/Xd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ixor
      // 085: istore 16
      // 087: iload 10
      // 089: lload 1
      // 08a: ldc2_w -1147647163112618660
      // 08d: lcmp
      // 08e: ifle 245
      // 091: ifne 232
      // 094: iload 15
      // 096: sipush 29568
      // 099: ldc2_w 6138406835024234091
      // 09c: lload 1
      // 09d: lxor
      // 09e: invokedynamic n (IJ)I bsm=a/Xd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ixor
      // 0a4: goto 0b1
      // 0a7: ldc2_w -2393686636296515394
      // 0aa: lload 1
      // 0ab: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: istore 16
      // 0b3: iload 10
      // 0b5: lconst_0
      // 0b6: lload 1
      // 0b7: lcmp
      // 0b8: ifgt 245
      // 0bb: ifne 232
      // 0be: aload 3
      // 0bf: invokevirtual a/e_.jB ()La/FO;
      // 0c2: instanceof a/CEG
      // 0c5: iload 10
      // 0c7: ifeq 125
      // 0ca: lconst_1
      // 0cb: lload 1
      // 0cc: lcmp
      // 0cd: ifgt 129
      // 0d0: goto 0dd
      // 0d3: ldc2_w -2393686636296515394
      // 0d6: lload 1
      // 0d7: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: dup
      // 0de: lconst_1
      // 0df: lload 1
      // 0e0: lcmp
      // 0e1: ifge 117
      // 0e4: istore 15
      // 0e6: ifne 108
      // 0e9: iload 15
      // 0eb: sipush 23864
      // 0ee: lload 1
      // 0ef: ldc2_w 5414053325014332501
      // 0f2: lcmp
      // 0f3: ifgt 244
      // 0f6: ldc2_w 6364368294297282770
      // 0f9: lload 1
      // 0fa: lxor
      // 0fb: invokedynamic n (IJ)I bsm=a/Xd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: ixor
      // 101: istore 16
      // 103: iload 10
      // 105: ifne 232
      // 108: iload 15
      // 10a: sipush 21413
      // 10d: ldc2_w 5759695046899541581
      // 110: lload 1
      // 111: lxor
      // 112: invokedynamic n (IJ)I bsm=a/Xd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ixor
      // 118: goto 125
      // 11b: ldc2_w -2393686636296515394
      // 11e: lload 1
      // 11f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: istore 16
      // 127: iload 10
      // 129: lconst_1
      // 12a: lload 1
      // 12b: lcmp
      // 12c: ifge 245
      // 12f: ifne 232
      // 132: bipush 0
      // 133: ireturn
      // 134: ldc2_w -2393686636296515394
      // 137: lload 1
      // 138: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: aload 4
      // 140: invokevirtual a/oI.oW ()Ljava/util/List;
      // 143: astore 11
      // 145: aload 11
      // 147: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 14c: astore 12
      // 14e: aload 12
      // 150: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 155: ifeq 199
      // 158: aload 12
      // 15a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 15f: checkcast a/pD
      // 162: astore 13
      // 164: lload 5
      // 166: aload 13
      // 168: bipush 2
      // 169: anewarray 123
      // 16c: dup_x1
      // 16d: swap
      // 16e: bipush 1
      // 16f: swap
      // 170: aastore
      // 171: dup_x2
      // 172: dup_x2
      // 173: pop
      // 174: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 177: bipush 0
      // 178: swap
      // 179: aastore
      // 17a: invokestatic a/Xd.U ([Ljava/lang/Object;)Z
      // 17d: iload 10
      // 17f: ifeq 193
      // 182: ifne 194
      // 185: goto 192
      // 188: ldc2_w -2393686636296515394
      // 18b: lload 1
      // 18c: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: bipush 0
      // 193: ireturn
      // 194: iload 10
      // 196: ifne 14e
      // 199: aload 4
      // 19b: ldc2_w -7597029133481238315
      // 19e: lload 1
      // 19f: lcmp
      // 1a0: ifgt 15f
      // 1a3: invokevirtual a/oI.o6 ()Ljava/util/List;
      // 1a6: astore 12
      // 1a8: aload 12
      // 1aa: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1af: astore 13
      // 1b1: aload 13
      // 1b3: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1b8: ifeq 230
      // 1bb: aload 13
      // 1bd: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1c2: checkcast a/Ag
      // 1c5: astore 14
      // 1c7: aload 3
      // 1c8: aload 14
      // 1ca: iload 7
      // 1cc: iload 8
      // 1ce: iload 9
      // 1d0: i2c
      // 1d1: bipush 5
      // 1d2: anewarray 123
      // 1d5: dup_x1
      // 1d6: swap
      // 1d7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1da: bipush 4
      // 1db: swap
      // 1dc: aastore
      // 1dd: dup_x1
      // 1de: swap
      // 1df: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e2: bipush 3
      // 1e3: swap
      // 1e4: aastore
      // 1e5: dup_x1
      // 1e6: swap
      // 1e7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ea: bipush 2
      // 1eb: swap
      // 1ec: aastore
      // 1ed: dup_x1
      // 1ee: swap
      // 1ef: bipush 1
      // 1f0: swap
      // 1f1: aastore
      // 1f2: dup_x1
      // 1f3: swap
      // 1f4: bipush 0
      // 1f5: swap
      // 1f6: aastore
      // 1f7: invokestatic a/Xd.a ([Ljava/lang/Object;)Z
      // 1fa: iload 10
      // 1fc: ldc2_w -5033781834289140390
      // 1ff: lload 1
      // 200: lcmp
      // 201: ifge 209
      // 204: ifeq 231
      // 207: iload 10
      // 209: ifeq 22a
      // 20c: goto 219
      // 20f: ldc2_w -2393686636296515394
      // 212: lload 1
      // 213: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: athrow
      // 219: ifne 22b
      // 21c: goto 229
      // 21f: ldc2_w -2393686636296515394
      // 222: lload 1
      // 223: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: athrow
      // 229: bipush 0
      // 22a: ireturn
      // 22b: iload 10
      // 22d: ifne 1b1
      // 230: bipush 1
      // 231: ireturn
      // 232: iload 16
      // 234: iload 15
      // 236: ixor
      // 237: sipush 21413
      // 23a: ldc2_w 5759695046899541581
      // 23d: lload 1
      // 23e: lxor
      // 23f: invokedynamic n (IJ)I bsm=a/Xd.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: ixor
      // 245: tableswitch 31 0 3 -263 -263 -391 -275
      // 264: aconst_null
      // 265: athrow
      // try (60 -> 63): 64 a/Pl
      // try (76 -> 89): 90 a/Pl
      // try (95 -> 106): 111 a/Pl
      // try (134 -> 143): 144 a/Pl
      // try (149 -> 157): 157 a/Pl
      // try (174 -> 194): 195 a/Pl
      // try (220 -> 265): 266 a/Pl
      // try (263 -> 271): 272 a/Pl
   }

   private static boolean d(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/oI
      // 007: astore 3
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 1
      // 012: pop
      // 013: getstatic a/Xd.a J
      // 016: lload 1
      // 017: lxor
      // 018: lstore 1
      // 019: ldc2_w 2741704750976492180
      // 01c: lload 1
      // 01d: invokedynamic I (JJ)I bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: istore 5
      // 024: aload 3
      // 025: iload 5
      // 027: ifne 04f
      // 02a: invokevirtual a/oI.o6 ()Ljava/util/List;
      // 02d: invokeinterface java/util/List.isEmpty ()Z 1
      // 032: ifne 04e
      // 035: goto 042
      // 038: ldc2_w 2741826643628304501
      // 03b: lload 1
      // 03c: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: bipush 0
      // 043: ireturn
      // 044: ldc2_w 2741826643628304501
      // 047: lload 1
      // 048: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 3
      // 04f: invokevirtual a/oI.oW ()Ljava/util/List;
      // 052: astore 6
      // 054: aload 6
      // 056: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 05b: astore 7
      // 05d: aload 7
      // 05f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 064: ifeq 094
      // 067: aload 7
      // 069: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 06e: checkcast a/pD
      // 071: astore 8
      // 073: aload 8
      // 075: invokestatic a/Jc.P (La/pD;)Z
      // 078: iload 5
      // 07a: ifne 08e
      // 07d: ifne 08f
      // 080: goto 08d
      // 083: ldc2_w 2741826643628304501
      // 086: lload 1
      // 087: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: bipush 0
      // 08e: ireturn
      // 08f: iload 5
      // 091: ifeq 05d
      // 094: aload 0
      // 095: bipush 0
      // 096: aaload
      // 097: lload 1
      // 098: lconst_0
      // 099: lcmp
      // 09a: iflt 06e
      // 09d: checkcast a/re
      // 0a0: invokevirtual a/re.l6 ()La/CEP;
      // 0a3: invokevirtual a/CEP.mg ()Ljava/util/List;
      // 0a6: astore 7
      // 0a8: aload 7
      // 0aa: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0af: astore 8
      // 0b1: aload 8
      // 0b3: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0b8: ifeq 126
      // 0bb: aload 8
      // 0bd: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0c2: checkcast a/Cj
      // 0c5: astore 9
      // 0c7: aload 9
      // 0c9: invokevirtual a/Cj.yv ()Ljava/util/List;
      // 0cc: astore 10
      // 0ce: aload 10
      // 0d0: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0d5: astore 11
      // 0d7: aload 11
      // 0d9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0de: ifeq 119
      // 0e1: aload 11
      // 0e3: iload 5
      // 0e5: ifne 0b3
      // 0e8: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ed: lconst_0
      // 0ee: lload 1
      // 0ef: lcmp
      // 0f0: ifgt 0c2
      // 0f3: checkcast a/pD
      // 0f6: astore 12
      // 0f8: aload 12
      // 0fa: invokestatic a/Jc.P (La/pD;)Z
      // 0fd: iload 5
      // 0ff: ifne 113
      // 102: ifne 114
      // 105: goto 112
      // 108: ldc2_w 2741826643628304501
      // 10b: lload 1
      // 10c: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: bipush 0
      // 113: ireturn
      // 114: iload 5
      // 116: ifeq 0d7
      // 119: lload 1
      // 11a: ldc2_w 7874022324532634183
      // 11d: lcmp
      // 11e: ifgt 126
      // 121: iload 5
      // 123: ifeq 0b1
      // 126: bipush 1
      // 127: lload 1
      // 128: lconst_1
      // 129: lcmp
      // 12a: iflt 0b8
      // 12d: ireturn
      // try (21 -> 27): 28 a/Pl
      // try (24 -> 34): 34 a/Pl
      // try (51 -> 56): 57 a/Pl
      // try (105 -> 110): 111 a/Pl
   }

   private static boolean U(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast a/pD
      // 007: astore 3
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 1
      // 012: pop
      // 013: getstatic a/Xd.a J
      // 016: lload 1
      // 017: lxor
      // 018: lstore 1
      // 019: lload 1
      // 01a: dup2
      // 01b: ldc2_w 65187824334279
      // 01e: lxor
      // 01f: lstore 4
      // 021: pop2
      // 022: ldc2_w 8727873701644003620
      // 025: lload 1
      // 026: invokedynamic I (JJ)I bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: istore 6
      // 02d: aload 3
      // 02e: iload 6
      // 030: ifeq 05c
      // 033: invokeinterface a/pD.properties ()La/m; 1
      // 038: invokevirtual a/m.Ci ()La/KO;
      // 03b: invokestatic a/fY.D (La/KO;)La/fY;
      // 03e: ifnull 116
      // 041: goto 04e
      // 044: ldc2_w 8727918223663953766
      // 047: lload 1
      // 048: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 3
      // 04f: goto 05c
      // 052: ldc2_w 8727918223663953766
      // 055: lload 1
      // 056: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: lload 4
      // 05e: bipush 2
      // 05f: anewarray 123
      // 062: dup_x2
      // 063: dup_x2
      // 064: pop
      // 065: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 068: bipush 1
      // 069: swap
      // 06a: aastore
      // 06b: dup_x1
      // 06c: swap
      // 06d: bipush 0
      // 06e: swap
      // 06f: aastore
      // 070: invokestatic a/Xd.S ([Ljava/lang/Object;)Z
      // 073: iload 6
      // 075: ifeq 113
      // 078: ifne 112
      // 07b: goto 088
      // 07e: ldc2_w 8727918223663953766
      // 081: lload 1
      // 082: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: aload 3
      // 089: iload 6
      // 08b: ifeq 0bc
      // 08e: goto 09b
      // 091: ldc2_w 8727918223663953766
      // 094: lload 1
      // 095: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: instanceof a/CPb
      // 09e: ifeq 116
      // 0a1: goto 0ae
      // 0a4: ldc2_w 8727918223663953766
      // 0a7: lload 1
      // 0a8: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: aload 3
      // 0af: goto 0bc
      // 0b2: ldc2_w 8727918223663953766
      // 0b5: lload 1
      // 0b6: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: checkcast a/CPb
      // 0bf: astore 7
      // 0c1: aload 7
      // 0c3: invokevirtual a/CPb.UP ()La/N;
      // 0c6: instanceof a/sz
      // 0c9: lload 1
      // 0ca: lconst_1
      // 0cb: lcmp
      // 0cc: ifle 0fd
      // 0cf: iload 6
      // 0d1: ifeq 0fd
      // 0d4: ifeq 116
      // 0d7: goto 0e4
      // 0da: ldc2_w 8727918223663953766
      // 0dd: lload 1
      // 0de: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: new a/O4
      // 0e7: dup
      // 0e8: invokespecial a/O4.<init> ()V
      // 0eb: aload 7
      // 0ed: invokevirtual a/O4.T (La/CPb;)Z
      // 0f0: goto 0fd
      // 0f3: ldc2_w 8727918223663953766
      // 0f6: lload 1
      // 0f7: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: iload 6
      // 0ff: ifeq 113
      // 102: ifeq 116
      // 105: goto 112
      // 108: ldc2_w 8727918223663953766
      // 10b: lload 1
      // 10c: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: bipush 1
      // 113: goto 117
      // 116: bipush 0
      // 117: ireturn
      // try (27 -> 34): 35 a/Pl
      // try (30 -> 40): 41 a/Pl
      // try (45 -> 64): 65 a/Pl
      // try (63 -> 72): 73 a/Pl
      // try (69 -> 79): 80 a/Pl
      // try (77 -> 85): 86 a/Pl
      // try (92 -> 102): 103 a/Pl
      // try (101 -> 112): 113 a/Pl
      // try (117 -> 120): 121 a/Pl
   }

   private static boolean a(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 3
      // 015: dup
      // 016: bipush 4
      // 017: aaload
      // 018: checkcast java/lang/Integer
      // 01b: invokevirtual java/lang/Integer.intValue ()I
      // 01e: istore 4
      // 020: dup
      // 021: bipush 1
      // 022: aaload
      // 023: checkcast a/Ag
      // 026: astore 1
      // 027: pop
      // 028: iload 2
      // 029: i2l
      // 02a: bipush 32
      // 02c: lshl
      // 02d: iload 3
      // 02e: i2l
      // 02f: bipush 48
      // 031: lshl
      // 032: bipush 32
      // 034: lushr
      // 035: lor
      // 036: iload 4
      // 038: i2l
      // 039: bipush 48
      // 03b: lshl
      // 03c: bipush 48
      // 03e: lushr
      // 03f: lor
      // 040: getstatic a/Xd.a J
      // 043: lxor
      // 044: lstore 6
      // 046: ldc2_w 4046621924012883120
      // 049: lload 6
      // 04b: invokedynamic I (JJ)I bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: istore 8
      // 052: aload 1
      // 053: iload 8
      // 055: ifne 07e
      // 058: invokevirtual a/Ag.jP ()La/pD;
      // 05b: invokestatic a/Xd.f (La/pD;)Z
      // 05e: ifeq 166
      // 061: goto 06f
      // 064: ldc2_w 4046743805381490257
      // 067: lload 6
      // 069: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: aload 1
      // 070: goto 07e
      // 073: ldc2_w 4046743805381490257
      // 076: lload 6
      // 078: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: invokevirtual a/Ag.jo ()La/dL;
      // 081: iload 4
      // 083: iflt 0cb
      // 086: iload 8
      // 088: ifne 0cb
      // 08b: invokevirtual a/dL.Nk ()La/CJF;
      // 08e: invokevirtual a/CJF.v ()Z
      // 091: ifeq 166
      // 094: goto 0a2
      // 097: ldc2_w 4046743805381490257
      // 09a: lload 6
      // 09c: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: aload 1
      // 0a3: iload 3
      // 0a4: ifle 0e3
      // 0a7: iload 8
      // 0a9: ifne 0e3
      // 0ac: goto 0ba
      // 0af: ldc2_w 4046743805381490257
      // 0b2: lload 6
      // 0b4: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: invokevirtual a/Ag.jo ()La/dL;
      // 0bd: goto 0cb
      // 0c0: ldc2_w 4046743805381490257
      // 0c3: lload 6
      // 0c5: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: invokevirtual a/dL.p4 ()La/ek;
      // 0ce: invokevirtual a/ek.v ()Z
      // 0d1: ifeq 166
      // 0d4: aload 1
      // 0d5: goto 0e3
      // 0d8: ldc2_w 4046743805381490257
      // 0db: lload 6
      // 0dd: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: invokevirtual a/Ag.jo ()La/dL;
      // 0e6: invokevirtual a/dL.vk ()Ljava/util/List;
      // 0e9: invokeinterface java/util/List.isEmpty ()Z 1
      // 0ee: iload 4
      // 0f0: iflt 123
      // 0f3: iload 8
      // 0f5: ifne 123
      // 0f8: ifeq 166
      // 0fb: goto 109
      // 0fe: ldc2_w 4046743805381490257
      // 101: lload 6
      // 103: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: aload 0
      // 10a: bipush 0
      // 10b: aaload
      // 10c: checkcast a/e_
      // 10f: invokevirtual a/e_.jB ()La/FO;
      // 112: instanceof a/fI
      // 115: goto 123
      // 118: ldc2_w 4046743805381490257
      // 11b: lload 6
      // 11d: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: iload 8
      // 125: ifne 163
      // 128: ifeq 154
      // 12b: goto 139
      // 12e: ldc2_w 4046743805381490257
      // 131: lload 6
      // 133: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: aload 1
      // 13a: invokevirtual a/Ag.jo ()La/dL;
      // 13d: invokevirtual a/dL.wK ()La/wY;
      // 140: getstatic a/wY.R La/wY;
      // 143: if_acmpne 166
      // 146: goto 154
      // 149: ldc2_w 4046743805381490257
      // 14c: lload 6
      // 14e: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: bipush 1
      // 155: goto 163
      // 158: ldc2_w 4046743805381490257
      // 15b: lload 6
      // 15d: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: goto 167
      // 166: bipush 0
      // 167: ireturn
      // try (50 -> 56): 57 a/Pl
      // try (53 -> 62): 63 a/Pl
      // try (67 -> 75): 76 a/Pl
      // try (72 -> 85): 86 a/Pl
      // try (80 -> 91): 92 a/Pl
      // try (96 -> 100): 101 a/Pl
      // try (105 -> 113): 114 a/Pl
      // try (112 -> 124): 125 a/Pl
      // try (129 -> 132): 133 a/Pl
      // try (131 -> 142): 143 a/Pl
      // try (137 -> 148): 149 a/Pl
   }

   public static boolean f(pD param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Xd.a J
      // 03: ldc2_w 87746342006846
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 93127967814466
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 4583034552206195458
      // 13: lload 1
      // 14: invokedynamic I (JJ)I bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: aload 0
      // 1c: iload 5
      // 1e: ifne 4a
      // 21: invokeinterface a/pD.properties ()La/m; 1
      // 26: invokevirtual a/m.Ci ()La/KO;
      // 29: getstatic a/KO.O La/KO;
      // 2c: if_acmpne 79
      // 2f: goto 3c
      // 32: ldc2_w 4583156558380773859
      // 35: lload 1
      // 36: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: goto 4a
      // 40: ldc2_w 4583156558380773859
      // 43: lload 1
      // 44: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: lload 3
      // 4b: bipush 2
      // 4c: anewarray 123
      // 4f: dup_x2
      // 50: dup_x2
      // 51: pop
      // 52: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 55: bipush 1
      // 56: swap
      // 57: aastore
      // 58: dup_x1
      // 59: swap
      // 5a: bipush 0
      // 5b: swap
      // 5c: aastore
      // 5d: invokestatic a/Xd.S ([Ljava/lang/Object;)Z
      // 60: iload 5
      // 62: ifne 76
      // 65: ifeq 79
      // 68: goto 75
      // 6b: ldc2_w 4583156558380773859
      // 6e: lload 1
      // 6f: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: bipush 1
      // 76: goto 7a
      // 79: bipush 0
      // 7a: ireturn
      // try (14 -> 21): 22 a/Pl
      // try (17 -> 27): 28 a/Pl
      // try (32 -> 51): 52 a/Pl
   }

   private static boolean S(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/pD
      // 11: astore 1
      // 12: pop
      // 13: getstatic a/Xd.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w 251450174175594469
      // 1c: lload 2
      // 1d: invokedynamic I (JJ)I bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: istore 4
      // 24: aload 1
      // 25: instanceof a/sz
      // 28: iload 4
      // 2a: ifne b0
      // 2d: ifne af
      // 30: goto 3d
      // 33: ldc2_w 251574472026131716
      // 36: lload 2
      // 37: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 1
      // 3e: instanceof a/MU
      // 41: iload 4
      // 43: ifne b0
      // 46: goto 53
      // 49: ldc2_w 251574472026131716
      // 4c: lload 2
      // 4d: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: ifne af
      // 56: goto 63
      // 59: ldc2_w 251574472026131716
      // 5c: lload 2
      // 5d: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: aload 1
      // 64: instanceof a/Bc
      // 67: iload 4
      // 69: ifne b0
      // 6c: goto 79
      // 6f: ldc2_w 251574472026131716
      // 72: lload 2
      // 73: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: ifne af
      // 7c: goto 89
      // 7f: ldc2_w 251574472026131716
      // 82: lload 2
      // 83: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: aload 1
      // 8a: instanceof a/ny
      // 8d: iload 4
      // 8f: ifne b0
      // 92: goto 9f
      // 95: ldc2_w 251574472026131716
      // 98: lload 2
      // 99: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: athrow
      // 9f: ifeq b3
      // a2: goto af
      // a5: ldc2_w 251574472026131716
      // a8: lload 2
      // a9: invokedynamic I (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xd.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: bipush 1
      // b0: goto b4
      // b3: bipush 0
      // b4: ireturn
      // try (21 -> 26): 27 a/Pl
      // try (25 -> 35): 36 a/Pl
      // try (31 -> 41): 42 a/Pl
      // try (40 -> 50): 51 a/Pl
      // try (46 -> 56): 57 a/Pl
      // try (55 -> 65): 66 a/Pl
      // try (61 -> 71): 72 a/Pl
   }

   static {
      a();
      long var0 = a ^ 64858034948039L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "AËð\u0011\u0001Ä«4Ûa|ìÝb¤\u0016";
      int var7 = "AËð\u0011\u0001Ä«4Ûa|ìÝb¤\u0016".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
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
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "Â;Ùµ,6\u009cqÆÿ©ìÏîÖ\u008b";
                  var7 = "Â;Ùµ,6\u009cqÆÿ©ìÏîÖ\u008b".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11055;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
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
      long var5 = b[var3];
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Xd", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Xd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 29;
         case 1 -> 0;
         case 2 -> 40;
         case 3 -> 20;
         case 4 -> 12;
         case 5 -> 30;
         case 6 -> 7;
         case 7 -> 2;
         case 8 -> 47;
         case 9 -> 62;
         case 10 -> 5;
         case 11 -> 21;
         case 12 -> 46;
         case 13 -> 24;
         case 14 -> 9;
         case 15 -> 44;
         case 16 -> 26;
         case 17 -> 23;
         case 18 -> 45;
         case 19 -> 52;
         case 20 -> 43;
         case 21 -> 8;
         case 22 -> 22;
         case 23 -> 55;
         case 24 -> 48;
         case 25 -> 32;
         case 26 -> 57;
         case 27 -> 51;
         case 28 -> 39;
         case 29 -> 53;
         case 30 -> 58;
         case 31 -> 17;
         case 32 -> 6;
         case 33 -> 33;
         case 34 -> 37;
         case 35 -> 18;
         case 36 -> 59;
         case 37 -> 25;
         case 38 -> 31;
         case 39 -> 60;
         case 40 -> 14;
         case 41 -> 4;
         case 42 -> 35;
         case 43 -> 10;
         case 44 -> 50;
         case 45 -> 56;
         case 46 -> 11;
         case 47 -> 49;
         case 48 -> 15;
         case 49 -> 13;
         case 50 -> 16;
         case 51 -> 34;
         case 52 -> 63;
         case 53 -> 28;
         case 54 -> 36;
         case 55 -> 38;
         case 56 -> 1;
         case 57 -> 3;
         case 58 -> 42;
         case 59 -> 61;
         case 60 -> 19;
         case 61 -> 41;
         case 62 -> 27;
         default -> 54;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "\u001e$1\u000f";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "BT,e";
      e[3] = "oqSd";
      e[4] = "%WJu\u0014T.X[:uZ%S_`";
      e[5] = "|m\u0004A`\u00000qBy9my,\u0007\t3\u0015yjC\u000b]";
      e[6] = "\u0007*\u0000j]gK6FR=\n\u0002k\u0003\"\u000er\u0002-G `";
      e[7] = "\u0004w}U@dEl>\u000b~3=?/OObV>&WNZ\u0007f3\u0001F1\u0006o+\u0000~";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Xd.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(321016013321447L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(321016013321447L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(321016013321447L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 234 && var8 != 209 && var8 != 240 && var8 != 193) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 209) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 240) {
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
         throw new RuntimeException("a/Xd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
