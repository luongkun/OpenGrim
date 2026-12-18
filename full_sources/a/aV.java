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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class aV {
   private final iC z;
   private final iC Z = new iC();
   private final iC u = new iC();
   private final iC o = new iC();
   private final by C = new by();
   private final by f = new by();
   private final t2 t;
   private final Kl Q;
   private final wR c = new wR();
   private final dn F = new dn();
   private final CNw R = new CNw(od.L);
   private final l3 V = new l3();
   private final l3 g = new l3();
   private final O4 O = new O4();
   private @Nullable yZ K;
   private static String[] U;
   private static final long a = odd.Hq(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] d = new Object[9];
   private static final String[] e = new String[9];

   public aV(iC var1, Kl var2) {
      this.z = new iC(var1);
      this.Q = var2;
      this.t = new t2(var1, var2);
   }

   public void c(iC var1) {
      this.z.U(var1);
      this.t.o(new Object[]{var1});
   }

   public void v(e_ param1, pD param2, Gz param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/aV.a J
      // 003: ldc2_w 29445113143054
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 69243527093053
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 34979308122640
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 140089515696712
      // 01d: lxor
      // 01e: lstore 10
      // 020: dup2
      // 021: ldc2_w 3701223833151
      // 024: lxor
      // 025: lstore 12
      // 027: dup2
      // 028: ldc2_w 62964528762657
      // 02b: lxor
      // 02c: lstore 14
      // 02e: pop2
      // 02f: ldc2_w 3882267193525386041
      // 032: lload 4
      // 034: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: astore 16
      // 03b: aload 0
      // 03c: aload 16
      // 03e: ifnonnull 09e
      // 041: aload 1
      // 042: aload 2
      // 043: lload 6
      // 045: bipush 3
      // 046: anewarray 4
      // 049: dup_x2
      // 04a: dup_x2
      // 04b: pop
      // 04c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04f: bipush 2
      // 050: swap
      // 051: aastore
      // 052: dup_x1
      // 053: swap
      // 054: bipush 1
      // 055: swap
      // 056: aastore
      // 057: dup_x1
      // 058: swap
      // 059: bipush 0
      // 05a: swap
      // 05b: aastore
      // 05c: invokevirtual a/aV.Q ([Ljava/lang/Object;)La/QZ;
      // 05f: invokevirtual a/QZ.ordinal ()I
      // 062: tableswitch 553 0 4 45 92 253 333 499
      // 084: ldc2_w 3882381042865264616
      // 087: lload 4
      // 089: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 0
      // 090: goto 09e
      // 093: ldc2_w 3882381042865264616
      // 096: lload 4
      // 098: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: getfield a/aV.c La/wR;
      // 0a1: aload 0
      // 0a2: getfield a/aV.g La/l3;
      // 0a5: aload 0
      // 0a6: aload 3
      // 0a7: bipush 1
      // 0a8: anewarray 4
      // 0ab: dup_x1
      // 0ac: swap
      // 0ad: bipush 0
      // 0ae: swap
      // 0af: aastore
      // 0b0: invokevirtual a/aV.i ([Ljava/lang/Object;)La/iC;
      // 0b3: aload 2
      // 0b4: bipush 0
      // 0b5: dconst_0
      // 0b6: invokevirtual a/wR.z (La/l3;La/iC;La/pD;ZD)V
      // 0b9: aload 16
      // 0bb: ifnull 28b
      // 0be: aload 0
      // 0bf: getfield a/aV.c La/wR;
      // 0c2: aload 0
      // 0c3: getfield a/aV.g La/l3;
      // 0c6: aload 0
      // 0c7: aload 3
      // 0c8: bipush 1
      // 0c9: anewarray 4
      // 0cc: dup_x1
      // 0cd: swap
      // 0ce: bipush 0
      // 0cf: swap
      // 0d0: aastore
      // 0d1: invokevirtual a/aV.i ([Ljava/lang/Object;)La/iC;
      // 0d4: aload 0
      // 0d5: getfield a/aV.K La/yZ;
      // 0d8: aconst_null
      // 0d9: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 0dc: checkcast a/yZ
      // 0df: aload 0
      // 0e0: getfield a/aV.O La/O4;
      // 0e3: invokevirtual a/O4.h ()F
      // 0e6: aload 0
      // 0e7: getfield a/aV.O La/O4;
      // 0ea: invokevirtual a/O4.f ()F
      // 0ed: aload 0
      // 0ee: getfield a/aV.O La/O4;
      // 0f1: invokevirtual a/O4.L ()F
      // 0f4: aload 0
      // 0f5: getfield a/aV.O La/O4;
      // 0f8: invokevirtual a/O4.r ()F
      // 0fb: aload 2
      // 0fc: checkcast a/CPb
      // 0ff: invokevirtual a/CPb.UP ()La/N;
      // 102: lload 10
      // 104: bipush 9
      // 106: anewarray 4
      // 109: dup_x2
      // 10a: dup_x2
      // 10b: pop
      // 10c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10f: bipush 8
      // 111: swap
      // 112: aastore
      // 113: dup_x1
      // 114: swap
      // 115: bipush 7
      // 117: swap
      // 118: aastore
      // 119: dup_x1
      // 11a: swap
      // 11b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 11e: bipush 6
      // 120: swap
      // 121: aastore
      // 122: dup_x1
      // 123: swap
      // 124: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 127: bipush 5
      // 128: swap
      // 129: aastore
      // 12a: dup_x1
      // 12b: swap
      // 12c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 12f: bipush 4
      // 130: swap
      // 131: aastore
      // 132: dup_x1
      // 133: swap
      // 134: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 137: bipush 3
      // 138: swap
      // 139: aastore
      // 13a: dup_x1
      // 13b: swap
      // 13c: bipush 2
      // 13d: swap
      // 13e: aastore
      // 13f: dup_x1
      // 140: swap
      // 141: bipush 1
      // 142: swap
      // 143: aastore
      // 144: dup_x1
      // 145: swap
      // 146: bipush 0
      // 147: swap
      // 148: aastore
      // 149: invokevirtual a/wR.j ([Ljava/lang/Object;)V
      // 14c: aload 16
      // 14e: ifnull 28b
      // 151: goto 15f
      // 154: ldc2_w 3882381042865264616
      // 157: lload 4
      // 159: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: aload 0
      // 160: getfield a/aV.c La/wR;
      // 163: aload 1
      // 164: invokevirtual a/e_.jB ()La/FO;
      // 167: lload 14
      // 169: dup2_x1
      // 16a: pop2
      // 16b: checkcast a/NU
      // 16e: aload 0
      // 16f: aload 3
      // 170: bipush 1
      // 171: anewarray 4
      // 174: dup_x1
      // 175: swap
      // 176: bipush 0
      // 177: swap
      // 178: aastore
      // 179: invokevirtual a/aV.i ([Ljava/lang/Object;)La/iC;
      // 17c: aload 2
      // 17d: bipush 4
      // 17e: anewarray 4
      // 181: dup_x1
      // 182: swap
      // 183: bipush 3
      // 184: swap
      // 185: aastore
      // 186: dup_x1
      // 187: swap
      // 188: bipush 2
      // 189: swap
      // 18a: aastore
      // 18b: dup_x1
      // 18c: swap
      // 18d: bipush 1
      // 18e: swap
      // 18f: aastore
      // 190: dup_x2
      // 191: dup_x2
      // 192: pop
      // 193: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 196: bipush 0
      // 197: swap
      // 198: aastore
      // 199: invokevirtual a/wR.t ([Ljava/lang/Object;)V
      // 19c: aload 16
      // 19e: ifnull 28b
      // 1a1: goto 1af
      // 1a4: ldc2_w 3882381042865264616
      // 1a7: lload 4
      // 1a9: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: athrow
      // 1af: aload 0
      // 1b0: getfield a/aV.c La/wR;
      // 1b3: aload 1
      // 1b4: invokevirtual a/e_.jB ()La/FO;
      // 1b7: checkcast a/NU
      // 1ba: aload 0
      // 1bb: aload 3
      // 1bc: bipush 1
      // 1bd: anewarray 4
      // 1c0: dup_x1
      // 1c1: swap
      // 1c2: bipush 0
      // 1c3: swap
      // 1c4: aastore
      // 1c5: invokevirtual a/aV.i ([Ljava/lang/Object;)La/iC;
      // 1c8: aload 0
      // 1c9: getfield a/aV.K La/yZ;
      // 1cc: aconst_null
      // 1cd: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 1d0: checkcast a/yZ
      // 1d3: aload 0
      // 1d4: getfield a/aV.O La/O4;
      // 1d7: invokevirtual a/O4.h ()F
      // 1da: aload 0
      // 1db: getfield a/aV.O La/O4;
      // 1de: invokevirtual a/O4.f ()F
      // 1e1: lload 12
      // 1e3: dup2_x1
      // 1e4: pop2
      // 1e5: aload 0
      // 1e6: getfield a/aV.O La/O4;
      // 1e9: invokevirtual a/O4.L ()F
      // 1ec: aload 0
      // 1ed: getfield a/aV.O La/O4;
      // 1f0: invokevirtual a/O4.r ()F
      // 1f3: aload 2
      // 1f4: checkcast a/CPb
      // 1f7: invokevirtual a/CPb.UP ()La/N;
      // 1fa: bipush 9
      // 1fc: anewarray 4
      // 1ff: dup_x1
      // 200: swap
      // 201: bipush 8
      // 203: swap
      // 204: aastore
      // 205: dup_x1
      // 206: swap
      // 207: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 20a: bipush 7
      // 20c: swap
      // 20d: aastore
      // 20e: dup_x1
      // 20f: swap
      // 210: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 213: bipush 6
      // 215: swap
      // 216: aastore
      // 217: dup_x1
      // 218: swap
      // 219: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 21c: bipush 5
      // 21d: swap
      // 21e: aastore
      // 21f: dup_x2
      // 220: dup_x2
      // 221: pop
      // 222: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 225: bipush 4
      // 226: swap
      // 227: aastore
      // 228: dup_x1
      // 229: swap
      // 22a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 22d: bipush 3
      // 22e: swap
      // 22f: aastore
      // 230: dup_x1
      // 231: swap
      // 232: bipush 2
      // 233: swap
      // 234: aastore
      // 235: dup_x1
      // 236: swap
      // 237: bipush 1
      // 238: swap
      // 239: aastore
      // 23a: dup_x1
      // 23b: swap
      // 23c: bipush 0
      // 23d: swap
      // 23e: aastore
      // 23f: invokevirtual a/wR.D ([Ljava/lang/Object;)V
      // 242: aload 16
      // 244: ifnull 28b
      // 247: goto 255
      // 24a: ldc2_w 3882381042865264616
      // 24d: lload 4
      // 24f: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: athrow
      // 255: aload 0
      // 256: getfield a/aV.t La/t2;
      // 259: lload 8
      // 25b: aload 1
      // 25c: aload 2
      // 25d: aload 3
      // 25e: bipush 4
      // 25f: anewarray 4
      // 262: dup_x1
      // 263: swap
      // 264: bipush 3
      // 265: swap
      // 266: aastore
      // 267: dup_x1
      // 268: swap
      // 269: bipush 2
      // 26a: swap
      // 26b: aastore
      // 26c: dup_x1
      // 26d: swap
      // 26e: bipush 1
      // 26f: swap
      // 270: aastore
      // 271: dup_x2
      // 272: dup_x2
      // 273: pop
      // 274: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 277: bipush 0
      // 278: swap
      // 279: aastore
      // 27a: invokevirtual a/t2.R ([Ljava/lang/Object;)V
      // 27d: goto 28b
      // 280: ldc2_w 3882381042865264616
      // 283: lload 4
      // 285: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: athrow
      // 28b: return
      // try (30 -> 58): 58 a/Pl
      // try (33 -> 63): 64 a/Pl
      // try (68 -> 178): 179 a/Pl
      // try (87 -> 229): 230 a/Pl
      // try (183 -> 328): 329 a/Pl
      // try (234 -> 364): 365 a/Pl
   }

   public boolean h(e_ param1, pD param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aV.a J
      // 03: ldc2_w 68265442724372
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 28776064962087
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w -6846964980801130973
      // 14: lload 3
      // 15: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 7
      // 1c: aload 2
      // 1d: invokeinterface a/pD.properties ()La/m; 1
      // 22: invokevirtual a/m.Ci ()La/KO;
      // 25: invokestatic a/fY.D (La/KO;)La/fY;
      // 28: ifnonnull 37
      // 2b: bipush 0
      // 2c: ireturn
      // 2d: ldc2_w -6846922595975740686
      // 30: lload 3
      // 31: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: aload 1
      // 39: aload 2
      // 3a: lload 5
      // 3c: bipush 3
      // 3d: anewarray 4
      // 40: dup_x2
      // 41: dup_x2
      // 42: pop
      // 43: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 46: bipush 2
      // 47: swap
      // 48: aastore
      // 49: dup_x1
      // 4a: swap
      // 4b: bipush 1
      // 4c: swap
      // 4d: aastore
      // 4e: dup_x1
      // 4f: swap
      // 50: bipush 0
      // 51: swap
      // 52: aastore
      // 53: invokevirtual a/aV.Q ([Ljava/lang/Object;)La/QZ;
      // 56: astore 8
      // 58: aload 8
      // 5a: aload 7
      // 5c: ifnonnull 81
      // 5f: getstatic a/QZ.N La/QZ;
      // 62: if_acmpeq 87
      // 65: goto 72
      // 68: ldc2_w -6846922595975740686
      // 6b: lload 3
      // 6c: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: aload 8
      // 74: goto 81
      // 77: ldc2_w -6846922595975740686
      // 7a: lload 3
      // 7b: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: getstatic a/QZ.W La/QZ;
      // 84: if_acmpne 95
      // 87: bipush 1
      // 88: goto 96
      // 8b: ldc2_w -6846922595975740686
      // 8e: lload 3
      // 8f: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: bipush 0
      // 96: ireturn
      // try (14 -> 21): 21 a/Pl
      // try (50 -> 55): 56 a/Pl
      // try (53 -> 61): 62 a/Pl
      // try (66 -> 70): 70 a/Pl
   }

   public void K(e_ param1, rq param2, Gz param3, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aV.a J
      // 03: ldc2_w 44895889169817
      // 06: lxor
      // 07: lstore 6
      // 09: lload 6
      // 0b: dup2
      // 0c: ldc2_w 78085702991773
      // 0f: lxor
      // 10: lstore 8
      // 12: dup2
      // 13: ldc2_w 82548817161273
      // 16: lxor
      // 17: lstore 10
      // 19: pop2
      // 1a: ldc2_w -614838780012037714
      // 1d: lload 6
      // 1f: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 1
      // 25: invokevirtual a/e_.jB ()La/FO;
      // 28: astore 14
      // 2a: astore 12
      // 2c: aload 14
      // 2e: aload 12
      // 30: ifnonnull 57
      // 33: instanceof a/NU
      // 36: ifeq a2
      // 39: goto 47
      // 3c: ldc2_w -614795295993817729
      // 3f: lload 6
      // 41: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 14
      // 49: goto 57
      // 4c: ldc2_w -614795295993817729
      // 4f: lload 6
      // 51: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: checkcast a/NU
      // 5a: astore 13
      // 5c: aload 12
      // 5e: aload 0
      // 5f: getfield a/aV.c La/wR;
      // 62: lload 10
      // 64: aload 13
      // 66: aload 0
      // 67: aload 3
      // 68: bipush 1
      // 69: anewarray 4
      // 6c: dup_x1
      // 6d: swap
      // 6e: bipush 0
      // 6f: swap
      // 70: aastore
      // 71: invokevirtual a/aV.i ([Ljava/lang/Object;)La/iC;
      // 74: aload 2
      // 75: dload 4
      // 77: bipush 5
      // 78: anewarray 4
      // 7b: dup_x2
      // 7c: dup_x2
      // 7d: pop
      // 7e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 81: bipush 4
      // 82: swap
      // 83: aastore
      // 84: dup_x1
      // 85: swap
      // 86: bipush 3
      // 87: swap
      // 88: aastore
      // 89: dup_x1
      // 8a: swap
      // 8b: bipush 2
      // 8c: swap
      // 8d: aastore
      // 8e: dup_x1
      // 8f: swap
      // 90: bipush 1
      // 91: swap
      // 92: aastore
      // 93: dup_x2
      // 94: dup_x2
      // 95: pop
      // 96: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 99: bipush 0
      // 9a: swap
      // 9b: aastore
      // 9c: invokevirtual a/wR.i ([Ljava/lang/Object;)V
      // 9f: ifnull e3
      // a2: aload 0
      // a3: getfield a/aV.t La/t2;
      // a6: aload 1
      // a7: aload 2
      // a8: lload 8
      // aa: aload 3
      // ab: dload 4
      // ad: bipush 5
      // ae: anewarray 4
      // b1: dup_x2
      // b2: dup_x2
      // b3: pop
      // b4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b7: bipush 4
      // b8: swap
      // b9: aastore
      // ba: dup_x1
      // bb: swap
      // bc: bipush 3
      // bd: swap
      // be: aastore
      // bf: dup_x2
      // c0: dup_x2
      // c1: pop
      // c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c5: bipush 2
      // c6: swap
      // c7: aastore
      // c8: dup_x1
      // c9: swap
      // ca: bipush 1
      // cb: swap
      // cc: aastore
      // cd: dup_x1
      // ce: swap
      // cf: bipush 0
      // d0: swap
      // d1: aastore
      // d2: invokevirtual a/t2.m ([Ljava/lang/Object;)V
      // d5: goto e3
      // d8: ldc2_w -614795295993817729
      // db: lload 6
      // dd: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: athrow
      // e3: return
      // try (21 -> 26): 27 a/Pl
      // try (24 -> 32): 33 a/Pl
      // try (39 -> 128): 129 a/Pl
   }

   public boolean O(CJ9 param1, e_ param2, pD param3, CNk param4, tQ param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aV.a J
      // 03: ldc2_w 67668175816979
      // 06: lxor
      // 07: lstore 6
      // 09: lload 6
      // 0b: dup2
      // 0c: ldc2_w 94290657115961
      // 0f: lxor
      // 10: lstore 8
      // 12: dup2
      // 13: ldc2_w 45957119082168
      // 16: lxor
      // 17: lstore 10
      // 19: pop2
      // 1a: ldc2_w 7205110953945132324
      // 1d: lload 6
      // 1f: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 12
      // 26: aload 3
      // 27: invokeinterface a/pD.properties ()La/m; 1
      // 2c: invokevirtual a/m.Ci ()La/KO;
      // 2f: invokestatic a/fY.D (La/KO;)La/fY;
      // 32: ifnull 82
      // 35: aload 0
      // 36: aload 12
      // 38: ifnonnull 98
      // 3b: goto 49
      // 3e: ldc2_w 7205156534780068341
      // 41: lload 6
      // 43: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: getfield a/aV.V La/l3;
      // 4c: aload 2
      // 4d: invokevirtual a/e_.jB ()La/FO;
      // 50: lload 8
      // 52: dconst_0
      // 53: bipush 3
      // 54: anewarray 4
      // 57: dup_x2
      // 58: dup_x2
      // 59: pop
      // 5a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5d: bipush 2
      // 5e: swap
      // 5f: aastore
      // 60: dup_x2
      // 61: dup_x2
      // 62: pop
      // 63: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 66: bipush 1
      // 67: swap
      // 68: aastore
      // 69: dup_x1
      // 6a: swap
      // 6b: bipush 0
      // 6c: swap
      // 6d: aastore
      // 6e: invokevirtual a/l3.U ([Ljava/lang/Object;)Z
      // 71: ifne 8f
      // 74: goto 82
      // 77: ldc2_w 7205156534780068341
      // 7a: lload 6
      // 7c: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: bipush 0
      // 83: ireturn
      // 84: ldc2_w 7205156534780068341
      // 87: lload 6
      // 89: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: aload 0
      // 90: getfield a/aV.R La/CNw;
      // 93: aload 3
      // 94: invokevirtual a/CNw.D (La/pD;)V
      // 97: aload 0
      // 98: aload 1
      // 99: aload 0
      // 9a: getfield a/aV.V La/l3;
      // 9d: aload 0
      // 9e: getfield a/aV.R La/CNw;
      // a1: aload 0
      // a2: aload 4
      // a4: bipush 1
      // a5: anewarray 4
      // a8: dup_x1
      // a9: swap
      // aa: bipush 0
      // ab: swap
      // ac: aastore
      // ad: invokevirtual a/aV.A ([Ljava/lang/Object;)La/iC;
      // b0: dconst_0
      // b1: lload 10
      // b3: aload 5
      // b5: bipush 7
      // b7: anewarray 4
      // ba: dup_x1
      // bb: swap
      // bc: bipush 6
      // be: swap
      // bf: aastore
      // c0: dup_x2
      // c1: dup_x2
      // c2: pop
      // c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c6: bipush 5
      // c7: swap
      // c8: aastore
      // c9: dup_x2
      // ca: dup_x2
      // cb: pop
      // cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // cf: bipush 4
      // d0: swap
      // d1: aastore
      // d2: dup_x1
      // d3: swap
      // d4: bipush 3
      // d5: swap
      // d6: aastore
      // d7: dup_x1
      // d8: swap
      // d9: bipush 2
      // da: swap
      // db: aastore
      // dc: dup_x1
      // dd: swap
      // de: bipush 1
      // df: swap
      // e0: aastore
      // e1: dup_x1
      // e2: swap
      // e3: bipush 0
      // e4: swap
      // e5: aastore
      // e6: invokevirtual a/aV.E ([Ljava/lang/Object;)Z
      // e9: ireturn
      // try (18 -> 26): 27 a/Pl
      // try (23 -> 59): 60 a/Pl
      // try (31 -> 66): 66 a/Pl
   }

   public boolean J(CJ9 var1, yG var2, CNw var3, iC var4, double var5, tQ var7) {
      long var8 = a ^ 37773598255731L;
      long var10 = var8 ^ 112218987815092L;
      long var12 = var8 ^ 59501834345944L;
      l3 var10002 = this.V.t(new Object[]{var10, var2});
      Object[] var10009 = new Object[]{null, null, null, null, null, var12, var7};
      var10009[4] = var5;
      var10009[3] = var4;
      var10009[2] = var3;
      var10009[1] = var10002;
      var10009[0] = var1;
      return this.E(var10009);
   }

   public void S(CJ9 param1, yG param2, CNw param3, double param4, iC param6, tQ param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aV.a J
      // 03: ldc2_w 122143527712324
      // 06: lxor
      // 07: lstore 8
      // 09: lload 8
      // 0b: dup2
      // 0c: ldc2_w 47674616495235
      // 0f: lxor
      // 10: lstore 10
      // 12: dup2
      // 13: ldc2_w 135783036042759
      // 16: lxor
      // 17: lstore 12
      // 19: pop2
      // 1a: ldc2_w -2545975657344707981
      // 1d: lload 8
      // 1f: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 14
      // 26: aload 2
      // 27: invokevirtual a/yG.jw ()D
      // 2a: aload 14
      // 2c: ifnonnull 54
      // 2f: dconst_0
      // 30: dcmpl
      // 31: ifle c6
      // 34: goto 42
      // 37: ldc2_w -2546071815530791262
      // 3a: lload 8
      // 3c: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 2
      // 43: invokevirtual a/yG.jC ()D
      // 46: goto 54
      // 49: ldc2_w -2546071815530791262
      // 4c: lload 8
      // 4e: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: dconst_0
      // 55: dcmpl
      // 56: ifle c6
      // 59: aload 1
      // 5a: aload 0
      // 5b: getfield a/aV.V La/l3;
      // 5e: lload 10
      // 60: aload 2
      // 61: bipush 2
      // 62: anewarray 4
      // 65: dup_x1
      // 66: swap
      // 67: bipush 1
      // 68: swap
      // 69: aastore
      // 6a: dup_x2
      // 6b: dup_x2
      // 6c: pop
      // 6d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 70: bipush 0
      // 71: swap
      // 72: aastore
      // 73: invokevirtual a/l3.t ([Ljava/lang/Object;)La/l3;
      // 76: aload 6
      // 78: lload 12
      // 7a: aload 3
      // 7b: dload 4
      // 7d: dconst_1
      // 7e: aload 7
      // 80: bipush 7
      // 82: anewarray 4
      // 85: dup_x1
      // 86: swap
      // 87: bipush 6
      // 89: swap
      // 8a: aastore
      // 8b: dup_x2
      // 8c: dup_x2
      // 8d: pop
      // 8e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 91: bipush 5
      // 92: swap
      // 93: aastore
      // 94: dup_x2
      // 95: dup_x2
      // 96: pop
      // 97: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9a: bipush 4
      // 9b: swap
      // 9c: aastore
      // 9d: dup_x1
      // 9e: swap
      // 9f: bipush 3
      // a0: swap
      // a1: aastore
      // a2: dup_x2
      // a3: dup_x2
      // a4: pop
      // a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a8: bipush 2
      // a9: swap
      // aa: aastore
      // ab: dup_x1
      // ac: swap
      // ad: bipush 1
      // ae: swap
      // af: aastore
      // b0: dup_x1
      // b1: swap
      // b2: bipush 0
      // b3: swap
      // b4: aastore
      // b5: invokevirtual a/CJ9.t ([Ljava/lang/Object;)V
      // b8: goto c6
      // bb: ldc2_w -2546071815530791262
      // be: lload 8
      // c0: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: athrow
      // c6: return
      // try (18 -> 25): 26 a/Pl
      // try (22 -> 32): 33 a/Pl
      // try (37 -> 110): 111 a/Pl
   }

   public void c(CJ9 param1, yG param2, rq param3, float param4, float param5, float param6, float param7, iC param8, tQ param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aV.a J
      // 03: ldc2_w 104081920916424
      // 06: lxor
      // 07: lstore 10
      // 09: lload 10
      // 0b: dup2
      // 0c: ldc2_w 29565093966095
      // 0f: lxor
      // 10: lstore 12
      // 12: dup2
      // 13: ldc2_w 60552821754501
      // 16: lxor
      // 17: lstore 14
      // 19: pop2
      // 1a: ldc2_w 1235905080131428351
      // 1d: lload 10
      // 1f: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 16
      // 26: aload 2
      // 27: invokevirtual a/yG.jw ()D
      // 2a: dconst_0
      // 2b: aload 16
      // 2d: ifnonnull 55
      // 30: dcmpl
      // 31: ifle db
      // 34: goto 42
      // 37: ldc2_w 1235878092797375278
      // 3a: lload 10
      // 3c: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 2
      // 43: invokevirtual a/yG.jC ()D
      // 46: dconst_0
      // 47: goto 55
      // 4a: ldc2_w 1235878092797375278
      // 4d: lload 10
      // 4f: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: dcmpl
      // 56: ifle db
      // 59: aload 1
      // 5a: aload 0
      // 5b: getfield a/aV.V La/l3;
      // 5e: lload 12
      // 60: aload 2
      // 61: bipush 2
      // 62: anewarray 4
      // 65: dup_x1
      // 66: swap
      // 67: bipush 1
      // 68: swap
      // 69: aastore
      // 6a: dup_x2
      // 6b: dup_x2
      // 6c: pop
      // 6d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 70: bipush 0
      // 71: swap
      // 72: aastore
      // 73: invokevirtual a/l3.t ([Ljava/lang/Object;)La/l3;
      // 76: lload 14
      // 78: aload 8
      // 7a: aload 3
      // 7b: fload 4
      // 7d: fload 5
      // 7f: fload 6
      // 81: fload 7
      // 83: aload 9
      // 85: bipush 9
      // 87: anewarray 4
      // 8a: dup_x1
      // 8b: swap
      // 8c: bipush 8
      // 8e: swap
      // 8f: aastore
      // 90: dup_x1
      // 91: swap
      // 92: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 95: bipush 7
      // 97: swap
      // 98: aastore
      // 99: dup_x1
      // 9a: swap
      // 9b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 9e: bipush 6
      // a0: swap
      // a1: aastore
      // a2: dup_x1
      // a3: swap
      // a4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // a7: bipush 5
      // a8: swap
      // a9: aastore
      // aa: dup_x1
      // ab: swap
      // ac: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // af: bipush 4
      // b0: swap
      // b1: aastore
      // b2: dup_x1
      // b3: swap
      // b4: bipush 3
      // b5: swap
      // b6: aastore
      // b7: dup_x1
      // b8: swap
      // b9: bipush 2
      // ba: swap
      // bb: aastore
      // bc: dup_x2
      // bd: dup_x2
      // be: pop
      // bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c2: bipush 1
      // c3: swap
      // c4: aastore
      // c5: dup_x1
      // c6: swap
      // c7: bipush 0
      // c8: swap
      // c9: aastore
      // ca: invokevirtual a/CJ9.i ([Ljava/lang/Object;)V
      // cd: goto db
      // d0: ldc2_w 1235878092797375278
      // d3: lload 10
      // d5: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da: athrow
      // db: return
      // try (18 -> 25): 26 a/Pl
      // try (23 -> 33): 34 a/Pl
      // try (38 -> 122): 123 a/Pl
   }

   public void C(CJ9 param1, yG param2, yZ param3, float param4, float param5, float param6, float param7, int param8, iC param9, tQ param10) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/aV.a J
      // 003: ldc2_w 72669517023968
      // 006: lxor
      // 007: lstore 11
      // 009: lload 11
      // 00b: dup2
      // 00c: ldc2_w 6998342991911
      // 00f: lxor
      // 010: lstore 13
      // 012: dup2
      // 013: ldc2_w 84506038675543
      // 016: lxor
      // 017: lstore 15
      // 019: pop2
      // 01a: ldc2_w -2301676265884193065
      // 01d: lload 11
      // 01f: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 17
      // 026: aload 2
      // 027: invokevirtual a/yG.jw ()D
      // 02a: dconst_0
      // 02b: aload 17
      // 02d: ifnonnull 055
      // 030: dcmpl
      // 031: ifle 111
      // 034: goto 042
      // 037: ldc2_w -2301721845964209658
      // 03a: lload 11
      // 03c: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: aload 2
      // 043: invokevirtual a/yG.jC ()D
      // 046: dconst_0
      // 047: goto 055
      // 04a: ldc2_w -2301721845964209658
      // 04d: lload 11
      // 04f: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: dcmpl
      // 056: aload 17
      // 058: ifnonnull 081
      // 05b: ifle 111
      // 05e: goto 06c
      // 061: ldc2_w -2301721845964209658
      // 064: lload 11
      // 066: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: iload 8
      // 06e: getstatic a/aV.b J
      // 071: l2i
      // 072: iushr
      // 073: goto 081
      // 076: ldc2_w -2301721845964209658
      // 079: lload 11
      // 07b: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: ifeq 111
      // 084: aload 1
      // 085: aload 0
      // 086: getfield a/aV.V La/l3;
      // 089: lload 13
      // 08b: aload 2
      // 08c: bipush 2
      // 08d: anewarray 4
      // 090: dup_x1
      // 091: swap
      // 092: bipush 1
      // 093: swap
      // 094: aastore
      // 095: dup_x2
      // 096: dup_x2
      // 097: pop
      // 098: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09b: bipush 0
      // 09c: swap
      // 09d: aastore
      // 09e: invokevirtual a/l3.t ([Ljava/lang/Object;)La/l3;
      // 0a1: aload 9
      // 0a3: aload 3
      // 0a4: lload 15
      // 0a6: fload 4
      // 0a8: fload 5
      // 0aa: fload 6
      // 0ac: fload 7
      // 0ae: iload 8
      // 0b0: aload 10
      // 0b2: bipush 10
      // 0b4: anewarray 4
      // 0b7: dup_x1
      // 0b8: swap
      // 0b9: bipush 9
      // 0bb: swap
      // 0bc: aastore
      // 0bd: dup_x1
      // 0be: swap
      // 0bf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c2: bipush 8
      // 0c4: swap
      // 0c5: aastore
      // 0c6: dup_x1
      // 0c7: swap
      // 0c8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0cb: bipush 7
      // 0cd: swap
      // 0ce: aastore
      // 0cf: dup_x1
      // 0d0: swap
      // 0d1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d4: bipush 6
      // 0d6: swap
      // 0d7: aastore
      // 0d8: dup_x1
      // 0d9: swap
      // 0da: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0dd: bipush 5
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x1
      // 0e1: swap
      // 0e2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e5: bipush 4
      // 0e6: swap
      // 0e7: aastore
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ee: bipush 3
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: bipush 2
      // 0f4: swap
      // 0f5: aastore
      // 0f6: dup_x1
      // 0f7: swap
      // 0f8: bipush 1
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x1
      // 0fc: swap
      // 0fd: bipush 0
      // 0fe: swap
      // 0ff: aastore
      // 100: invokevirtual a/CJ9.Q ([Ljava/lang/Object;)V
      // 103: goto 111
      // 106: ldc2_w -2301721845964209658
      // 109: lload 11
      // 10b: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: return
      // try (18 -> 25): 26 a/Pl
      // try (23 -> 33): 34 a/Pl
      // try (38 -> 42): 43 a/Pl
      // try (41 -> 51): 52 a/Pl
      // try (56 -> 146): 147 a/Pl
   }

   private boolean E(Object[] param1) {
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
      // 004: checkcast a/CNw
      // 007: astore 4
      // 009: dup
      // 00a: bipush 4
      // 00b: aaload
      // 00c: checkcast java/lang/Double
      // 00f: invokevirtual java/lang/Double.doubleValue ()D
      // 012: dstore 5
      // 014: dup
      // 015: bipush 6
      // 017: aaload
      // 018: checkcast a/tQ
      // 01b: astore 3
      // 01c: dup
      // 01d: bipush 1
      // 01e: aaload
      // 01f: checkcast a/l3
      // 022: astore 9
      // 024: dup
      // 025: bipush 3
      // 026: aaload
      // 027: checkcast a/iC
      // 02a: astore 2
      // 02b: dup
      // 02c: bipush 5
      // 02d: aaload
      // 02e: checkcast java/lang/Long
      // 031: invokevirtual java/lang/Long.longValue ()J
      // 034: lstore 7
      // 036: dup
      // 037: bipush 0
      // 038: aaload
      // 039: checkcast a/CJ9
      // 03c: astore 10
      // 03e: pop
      // 03f: getstatic a/aV.a J
      // 042: lload 7
      // 044: lxor
      // 045: lstore 7
      // 047: lload 7
      // 049: dup2
      // 04a: ldc2_w 86791988507133
      // 04d: lxor
      // 04e: lstore 11
      // 050: dup2
      // 051: ldc2_w 36996519190563
      // 054: lxor
      // 055: lstore 13
      // 057: dup2
      // 058: ldc2_w 45038021428059
      // 05b: lxor
      // 05c: lstore 15
      // 05e: dup2
      // 05f: ldc2_w 93615572078549
      // 062: lxor
      // 063: lstore 17
      // 065: pop2
      // 066: ldc2_w -600407068763784845
      // 069: lload 7
      // 06b: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: astore 19
      // 072: aload 9
      // 074: lload 11
      // 076: bipush 1
      // 077: anewarray 4
      // 07a: dup_x2
      // 07b: dup_x2
      // 07c: pop
      // 07d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 080: bipush 0
      // 081: swap
      // 082: aastore
      // 083: invokevirtual a/l3.i ([Ljava/lang/Object;)Z
      // 086: aload 19
      // 088: ifnonnull 0c4
      // 08b: ifne 0b5
      // 08e: goto 09c
      // 091: ldc2_w -600520819151923806
      // 094: lload 7
      // 096: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 4
      // 09e: invokevirtual a/CNw.Q ()La/KO;
      // 0a1: invokestatic a/fY.D (La/KO;)La/fY;
      // 0a4: ifnonnull 0c5
      // 0a7: goto 0b5
      // 0aa: ldc2_w -600520819151923806
      // 0ad: lload 7
      // 0af: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: bipush 0
      // 0b6: goto 0c4
      // 0b9: ldc2_w -600520819151923806
      // 0bc: lload 7
      // 0be: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: ireturn
      // 0c5: dload 5
      // 0c7: dconst_0
      // 0c8: dcmpl
      // 0c9: aload 19
      // 0cb: ifnonnull 0e0
      // 0ce: ifle 0e3
      // 0d1: goto 0df
      // 0d4: ldc2_w -600520819151923806
      // 0d7: lload 7
      // 0d9: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: bipush 1
      // 0e0: goto 0e4
      // 0e3: bipush 0
      // 0e4: istore 20
      // 0e6: ldc2_w -3088648448512263255
      // 0e9: lload 7
      // 0eb: lcmp
      // 0ec: ifgt 146
      // 0ef: aload 4
      // 0f1: invokestatic a/w8.q (La/CNw;)La/w8;
      // 0f4: getstatic a/w8.K La/w8;
      // 0f7: if_acmpne 146
      // 0fa: aload 0
      // 0fb: aload 10
      // 0fd: aload 9
      // 0ff: aload 4
      // 101: aload 2
      // 102: iload 20
      // 104: aload 3
      // 105: lload 17
      // 107: bipush 7
      // 109: anewarray 4
      // 10c: dup_x2
      // 10d: dup_x2
      // 10e: pop
      // 10f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 112: bipush 6
      // 114: swap
      // 115: aastore
      // 116: dup_x1
      // 117: swap
      // 118: bipush 5
      // 119: swap
      // 11a: aastore
      // 11b: dup_x1
      // 11c: swap
      // 11d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 120: bipush 4
      // 121: swap
      // 122: aastore
      // 123: dup_x1
      // 124: swap
      // 125: bipush 3
      // 126: swap
      // 127: aastore
      // 128: dup_x1
      // 129: swap
      // 12a: bipush 2
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x1
      // 12e: swap
      // 12f: bipush 1
      // 130: swap
      // 131: aastore
      // 132: dup_x1
      // 133: swap
      // 134: bipush 0
      // 135: swap
      // 136: aastore
      // 137: invokevirtual a/aV.Y ([Ljava/lang/Object;)Z
      // 13a: ireturn
      // 13b: ldc2_w -600520819151923806
      // 13e: lload 7
      // 140: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: aload 9
      // 148: lload 13
      // 14a: aload 4
      // 14c: bipush 3
      // 14d: anewarray 4
      // 150: dup_x1
      // 151: swap
      // 152: bipush 2
      // 153: swap
      // 154: aastore
      // 155: dup_x2
      // 156: dup_x2
      // 157: pop
      // 158: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15b: bipush 1
      // 15c: swap
      // 15d: aastore
      // 15e: dup_x1
      // 15f: swap
      // 160: bipush 0
      // 161: swap
      // 162: aastore
      // 163: invokestatic a/aV.i ([Ljava/lang/Object;)Z
      // 166: aload 19
      // 168: ifnonnull 1d0
      // 16b: ifeq 1cf
      // 16e: goto 17c
      // 171: ldc2_w -600520819151923806
      // 174: lload 7
      // 176: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: aload 10
      // 17e: aload 9
      // 180: aload 2
      // 181: aload 4
      // 183: lload 15
      // 185: iload 20
      // 187: dload 5
      // 189: aload 3
      // 18a: bipush 7
      // 18c: anewarray 4
      // 18f: dup_x1
      // 190: swap
      // 191: bipush 6
      // 193: swap
      // 194: aastore
      // 195: dup_x2
      // 196: dup_x2
      // 197: pop
      // 198: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 19b: bipush 5
      // 19c: swap
      // 19d: aastore
      // 19e: dup_x1
      // 19f: swap
      // 1a0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1a3: bipush 4
      // 1a4: swap
      // 1a5: aastore
      // 1a6: dup_x2
      // 1a7: dup_x2
      // 1a8: pop
      // 1a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ac: bipush 3
      // 1ad: swap
      // 1ae: aastore
      // 1af: dup_x1
      // 1b0: swap
      // 1b1: bipush 2
      // 1b2: swap
      // 1b3: aastore
      // 1b4: dup_x1
      // 1b5: swap
      // 1b6: bipush 1
      // 1b7: swap
      // 1b8: aastore
      // 1b9: dup_x1
      // 1ba: swap
      // 1bb: bipush 0
      // 1bc: swap
      // 1bd: aastore
      // 1be: invokevirtual a/CJ9.T ([Ljava/lang/Object;)V
      // 1c1: goto 1cf
      // 1c4: ldc2_w -600520819151923806
      // 1c7: lload 7
      // 1c9: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: athrow
      // 1cf: bipush 1
      // 1d0: ireturn
      // try (65 -> 80): 81 a/Pl
      // try (79 -> 89): 90 a/Pl
      // try (85 -> 95): 96 a/Pl
      // try (101 -> 107): 108 a/Pl
      // try (120 -> 174): 174 a/Pl
      // try (178 -> 204): 205 a/Pl
      // try (203 -> 260): 261 a/Pl
   }

   private boolean Y(Object[] param1) {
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
      // 004: checkcast a/tQ
      // 007: astore 4
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast a/CNw
      // 00f: astore 2
      // 010: dup
      // 011: bipush 4
      // 012: aaload
      // 013: checkcast java/lang/Boolean
      // 016: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 019: istore 3
      // 01a: dup
      // 01b: bipush 0
      // 01c: aaload
      // 01d: checkcast a/CJ9
      // 020: astore 5
      // 022: dup
      // 023: bipush 6
      // 025: aaload
      // 026: checkcast java/lang/Long
      // 029: invokevirtual java/lang/Long.longValue ()J
      // 02c: lstore 7
      // 02e: dup
      // 02f: bipush 3
      // 030: aaload
      // 031: checkcast a/iC
      // 034: astore 9
      // 036: dup
      // 037: bipush 1
      // 038: aaload
      // 039: checkcast a/l3
      // 03c: astore 6
      // 03e: pop
      // 03f: getstatic a/aV.a J
      // 042: lload 7
      // 044: lxor
      // 045: lstore 7
      // 047: lload 7
      // 049: dup2
      // 04a: ldc2_w 3865467897113
      // 04d: lxor
      // 04e: lstore 10
      // 050: dup2
      // 051: ldc2_w 84720019017351
      // 054: lxor
      // 055: lstore 12
      // 057: pop2
      // 058: ldc2_w -3273889512022451127
      // 05b: lload 7
      // 05d: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: astore 14
      // 064: iload 3
      // 065: aload 14
      // 067: ifnonnull 0f0
      // 06a: ifne 0e1
      // 06d: goto 07b
      // 070: ldc2_w -3273932927506042728
      // 073: lload 7
      // 075: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: aload 2
      // 07c: aload 14
      // 07e: ifnonnull 0b5
      // 081: goto 08f
      // 084: ldc2_w -3273932927506042728
      // 087: lload 7
      // 089: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: invokevirtual a/CNw.x ()La/ac;
      // 092: getstatic a/ac.x La/ac;
      // 095: if_acmpne 0e1
      // 098: goto 0a6
      // 09b: ldc2_w -3273932927506042728
      // 09e: lload 7
      // 0a0: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 2
      // 0a7: goto 0b5
      // 0aa: ldc2_w -3273932927506042728
      // 0ad: lload 7
      // 0af: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: invokevirtual a/CNw.O ()La/pD;
      // 0b8: astore 16
      // 0ba: aload 16
      // 0bc: instanceof a/CPb
      // 0bf: aload 14
      // 0c1: ifnonnull 0f0
      // 0c4: ifeq 0e1
      // 0c7: goto 0d5
      // 0ca: ldc2_w -3273932927506042728
      // 0cd: lload 7
      // 0cf: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 16
      // 0d7: checkcast a/CPb
      // 0da: astore 15
      // 0dc: aload 14
      // 0de: ifnull 0f1
      // 0e1: bipush 0
      // 0e2: goto 0f0
      // 0e5: ldc2_w -3273932927506042728
      // 0e8: lload 7
      // 0ea: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: ireturn
      // 0f1: aload 0
      // 0f2: getfield a/aV.O La/O4;
      // 0f5: aload 15
      // 0f7: invokevirtual a/O4.T (La/CPb;)Z
      // 0fa: istore 16
      // 0fc: aload 0
      // 0fd: getfield a/aV.Q La/Kl;
      // 100: aload 15
      // 102: invokevirtual a/Kl.q (La/pD;)La/yZ;
      // 105: astore 17
      // 107: iload 16
      // 109: aload 14
      // 10b: ifnonnull 141
      // 10e: ifeq 132
      // 111: goto 11f
      // 114: ldc2_w -3273932927506042728
      // 117: lload 7
      // 119: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 17
      // 121: ifnonnull 142
      // 124: goto 132
      // 127: ldc2_w -3273932927506042728
      // 12a: lload 7
      // 12c: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: bipush 0
      // 133: goto 141
      // 136: ldc2_w -3273932927506042728
      // 139: lload 7
      // 13b: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: ireturn
      // 142: aload 6
      // 144: lload 10
      // 146: aload 2
      // 147: bipush 3
      // 148: anewarray 4
      // 14b: dup_x1
      // 14c: swap
      // 14d: bipush 2
      // 14e: swap
      // 14f: aastore
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 156: bipush 1
      // 157: swap
      // 158: aastore
      // 159: dup_x1
      // 15a: swap
      // 15b: bipush 0
      // 15c: swap
      // 15d: aastore
      // 15e: invokestatic a/aV.i ([Ljava/lang/Object;)Z
      // 161: aload 14
      // 163: ifnonnull 1f4
      // 166: ifeq 1f3
      // 169: goto 177
      // 16c: ldc2_w -3273932927506042728
      // 16f: lload 7
      // 171: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: athrow
      // 177: aload 2
      // 178: bipush 0
      // 179: invokevirtual a/CNw.R (I)D
      // 17c: dconst_0
      // 17d: dcmpl
      // 17e: aload 14
      // 180: ifnonnull 1f4
      // 183: goto 191
      // 186: ldc2_w -3273932927506042728
      // 189: lload 7
      // 18b: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: athrow
      // 191: ifle 1f3
      // 194: goto 1a2
      // 197: ldc2_w -3273932927506042728
      // 19a: lload 7
      // 19c: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: aload 5
      // 1a4: aload 6
      // 1a6: aload 9
      // 1a8: aload 2
      // 1a9: aload 17
      // 1ab: aload 0
      // 1ac: getfield a/aV.O La/O4;
      // 1af: lload 12
      // 1b1: dup2_x1
      // 1b2: pop2
      // 1b3: aload 4
      // 1b5: bipush 7
      // 1b7: anewarray 4
      // 1ba: dup_x1
      // 1bb: swap
      // 1bc: bipush 6
      // 1be: swap
      // 1bf: aastore
      // 1c0: dup_x1
      // 1c1: swap
      // 1c2: bipush 5
      // 1c3: swap
      // 1c4: aastore
      // 1c5: dup_x2
      // 1c6: dup_x2
      // 1c7: pop
      // 1c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cb: bipush 4
      // 1cc: swap
      // 1cd: aastore
      // 1ce: dup_x1
      // 1cf: swap
      // 1d0: bipush 3
      // 1d1: swap
      // 1d2: aastore
      // 1d3: dup_x1
      // 1d4: swap
      // 1d5: bipush 2
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x1
      // 1d9: swap
      // 1da: bipush 1
      // 1db: swap
      // 1dc: aastore
      // 1dd: dup_x1
      // 1de: swap
      // 1df: bipush 0
      // 1e0: swap
      // 1e1: aastore
      // 1e2: invokevirtual a/CJ9.N ([Ljava/lang/Object;)V
      // 1e5: goto 1f3
      // 1e8: ldc2_w -3273932927506042728
      // 1eb: lload 7
      // 1ed: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: athrow
      // 1f3: bipush 1
      // 1f4: ireturn
      // try (57 -> 61): 62 a/Pl
      // try (60 -> 69): 70 a/Pl
      // try (66 -> 77): 78 a/Pl
      // try (74 -> 83): 84 a/Pl
      // try (90 -> 95): 96 a/Pl
      // try (103 -> 106): 107 a/Pl
      // try (122 -> 126): 127 a/Pl
      // try (125 -> 133): 134 a/Pl
      // try (131 -> 139): 140 a/Pl
      // try (145 -> 171): 172 a/Pl
      // try (170 -> 183): 184 a/Pl
      // try (176 -> 189): 190 a/Pl
      // try (188 -> 245): 246 a/Pl
   }

   private static boolean i(Object[] param0) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/l3
      // 11: astore 1
      // 12: pop
      // 13: getstatic a/aV.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w -187257460983106625
      // 1c: lload 3
      // 1d: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 5
      // 24: aload 0
      // 25: bipush 2
      // 26: aaload
      // 27: checkcast a/CNw
      // 2a: invokevirtual a/CNw.e ()Z
      // 2d: aload 5
      // 2f: ifnonnull 71
      // 32: ifeq a4
      // 35: goto 42
      // 38: ldc2_w -187229408564273298
      // 3b: lload 3
      // 3c: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 1
      // 43: bipush 0
      // 44: anewarray 4
      // 47: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 4a: lconst_0
      // 4b: lload 3
      // 4c: lcmp
      // 4d: ifge 89
      // 50: aload 5
      // 52: ifnonnull 89
      // 55: goto 62
      // 58: ldc2_w -187229408564273298
      // 5b: lload 3
      // 5c: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: dconst_0
      // 63: dcmpl
      // 64: goto 71
      // 67: ldc2_w -187229408564273298
      // 6a: lload 3
      // 6b: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: ifle a4
      // 74: aload 1
      // 75: bipush 0
      // 76: anewarray 4
      // 79: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 7c: goto 89
      // 7f: ldc2_w -187229408564273298
      // 82: lload 3
      // 83: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: dconst_0
      // 8a: dcmpl
      // 8b: aload 5
      // 8d: ifnonnull a1
      // 90: ifle a4
      // 93: goto a0
      // 96: ldc2_w -187229408564273298
      // 99: lload 3
      // 9a: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: bipush 1
      // a1: goto a5
      // a4: bipush 0
      // a5: ireturn
      // try (21 -> 29): 30 a/Pl
      // try (28 -> 44): 45 a/Pl
      // try (34 -> 51): 52 a/Pl
      // try (56 -> 61): 62 a/Pl
      // try (66 -> 71): 72 a/Pl
   }

   public boolean L(e_ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aV.a J
      // 03: ldc2_w 78299698182033
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 117221554412328
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 52211387744699
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w 6737324022487045030
      // 1b: lload 2
      // 1c: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: astore 8
      // 23: aload 0
      // 24: getfield a/aV.V La/l3;
      // 27: aload 8
      // 29: ifnonnull 72
      // 2c: aload 1
      // 2d: invokevirtual a/e_.jB ()La/FO;
      // 30: lload 6
      // 32: dconst_0
      // 33: bipush 3
      // 34: anewarray 4
      // 37: dup_x2
      // 38: dup_x2
      // 39: pop
      // 3a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3d: bipush 2
      // 3e: swap
      // 3f: aastore
      // 40: dup_x2
      // 41: dup_x2
      // 42: pop
      // 43: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 46: bipush 1
      // 47: swap
      // 48: aastore
      // 49: dup_x1
      // 4a: swap
      // 4b: bipush 0
      // 4c: swap
      // 4d: aastore
      // 4e: invokevirtual a/l3.U ([Ljava/lang/Object;)Z
      // 51: ifeq 9d
      // 54: goto 61
      // 57: ldc2_w 6737280641395703671
      // 5a: lload 2
      // 5b: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 0
      // 62: getfield a/aV.V La/l3;
      // 65: goto 72
      // 68: ldc2_w 6737280641395703671
      // 6b: lload 2
      // 6c: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: lload 4
      // 74: bipush 1
      // 75: anewarray 4
      // 78: dup_x2
      // 79: dup_x2
      // 7a: pop
      // 7b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7e: bipush 0
      // 7f: swap
      // 80: aastore
      // 81: invokevirtual a/l3.i ([Ljava/lang/Object;)Z
      // 84: aload 8
      // 86: ifnonnull 9a
      // 89: ifne 9d
      // 8c: goto 99
      // 8f: ldc2_w 6737280641395703671
      // 92: lload 2
      // 93: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: bipush 1
      // 9a: goto 9e
      // 9d: bipush 0
      // 9e: ireturn
      // try (18 -> 49): 50 a/Pl
      // try (22 -> 56): 57 a/Pl
      // try (61 -> 75): 76 a/Pl
   }

   public boolean w(CJ9 param1, e_ param2, rq param3, CNk param4, double param5, tQ param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/aV.a J
      // 003: ldc2_w 130356725408315
      // 006: lxor
      // 007: lstore 8
      // 009: lload 8
      // 00b: dup2
      // 00c: ldc2_w 17018066876313
      // 00f: lxor
      // 010: lstore 10
      // 012: dup2
      // 013: ldc2_w 100216063757954
      // 016: lxor
      // 017: lstore 12
      // 019: dup2
      // 01a: ldc2_w 33835530425361
      // 01d: lxor
      // 01e: lstore 14
      // 020: pop2
      // 021: ldc2_w -8586683090448546292
      // 024: lload 8
      // 026: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 16
      // 02d: aload 0
      // 02e: getfield a/aV.V La/l3;
      // 031: aload 2
      // 032: invokevirtual a/e_.jB ()La/FO;
      // 035: lload 14
      // 037: dconst_0
      // 038: bipush 3
      // 039: anewarray 4
      // 03c: dup_x2
      // 03d: dup_x2
      // 03e: pop
      // 03f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 042: bipush 2
      // 043: swap
      // 044: aastore
      // 045: dup_x2
      // 046: dup_x2
      // 047: pop
      // 048: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04b: bipush 1
      // 04c: swap
      // 04d: aastore
      // 04e: dup_x1
      // 04f: swap
      // 050: bipush 0
      // 051: swap
      // 052: aastore
      // 053: invokevirtual a/l3.U ([Ljava/lang/Object;)Z
      // 056: aload 16
      // 058: ifnonnull 0b5
      // 05b: ifeq 0a6
      // 05e: goto 06c
      // 061: ldc2_w -8586798004537890083
      // 064: lload 8
      // 066: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 0
      // 06d: getfield a/aV.V La/l3;
      // 070: aload 16
      // 072: ifnonnull 0ba
      // 075: goto 083
      // 078: ldc2_w -8586798004537890083
      // 07b: lload 8
      // 07d: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: lload 12
      // 085: bipush 1
      // 086: anewarray 4
      // 089: dup_x2
      // 08a: dup_x2
      // 08b: pop
      // 08c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f: bipush 0
      // 090: swap
      // 091: aastore
      // 092: invokevirtual a/l3.i ([Ljava/lang/Object;)Z
      // 095: ifeq 0b6
      // 098: goto 0a6
      // 09b: ldc2_w -8586798004537890083
      // 09e: lload 8
      // 0a0: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: bipush 0
      // 0a7: goto 0b5
      // 0aa: ldc2_w -8586798004537890083
      // 0ad: lload 8
      // 0af: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: ireturn
      // 0b6: aload 0
      // 0b7: getfield a/aV.V La/l3;
      // 0ba: bipush 0
      // 0bb: anewarray 4
      // 0be: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 0c1: dconst_0
      // 0c2: dcmpl
      // 0c3: aload 16
      // 0c5: ifnonnull 1bf
      // 0c8: ifle 1be
      // 0cb: goto 0d9
      // 0ce: ldc2_w -8586798004537890083
      // 0d1: lload 8
      // 0d3: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 0
      // 0da: getfield a/aV.V La/l3;
      // 0dd: bipush 0
      // 0de: anewarray 4
      // 0e1: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 0e4: dconst_0
      // 0e5: dcmpl
      // 0e6: aload 16
      // 0e8: ifnonnull 1bf
      // 0eb: goto 0f9
      // 0ee: ldc2_w -8586798004537890083
      // 0f1: lload 8
      // 0f3: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: ifle 1be
      // 0fc: goto 10a
      // 0ff: ldc2_w -8586798004537890083
      // 102: lload 8
      // 104: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: dload 5
      // 10c: dconst_0
      // 10d: dcmpl
      // 10e: aload 16
      // 110: ifnonnull 1bf
      // 113: goto 121
      // 116: ldc2_w -8586798004537890083
      // 119: lload 8
      // 11b: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: ifle 1be
      // 124: goto 132
      // 127: ldc2_w -8586798004537890083
      // 12a: lload 8
      // 12c: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: invokestatic a/G6.y ()La/nW;
      // 135: astore 17
      // 137: aload 0
      // 138: getfield a/aV.R La/CNw;
      // 13b: getstatic a/od.T La/od;
      // 13e: invokevirtual a/CNw.D (La/pD;)V
      // 141: aload 0
      // 142: getfield a/aV.R La/CNw;
      // 145: dload 5
      // 147: dconst_0
      // 148: dconst_1
      // 149: invokestatic java/lang/Math.clamp (DDD)D
      // 14c: d2f
      // 14d: f2d
      // 14e: invokevirtual a/CNw.i (D)V
      // 151: aload 1
      // 152: aload 0
      // 153: getfield a/aV.V La/l3;
      // 156: aload 0
      // 157: aload 4
      // 159: bipush 1
      // 15a: anewarray 4
      // 15d: dup_x1
      // 15e: swap
      // 15f: bipush 0
      // 160: swap
      // 161: aastore
      // 162: invokevirtual a/aV.A ([Ljava/lang/Object;)La/iC;
      // 165: aload 0
      // 166: getfield a/aV.R La/CNw;
      // 169: aload 3
      // 16a: aload 17
      // 16c: invokevirtual a/nW.sY ()F
      // 16f: fconst_1
      // 170: invokestatic java/lang/Math.max (FF)F
      // 173: lload 10
      // 175: dup2_x1
      // 176: pop2
      // 177: aload 17
      // 179: invokevirtual a/nW.s8 ()F
      // 17c: fconst_1
      // 17d: invokestatic java/lang/Math.max (FF)F
      // 180: aload 7
      // 182: bipush 8
      // 184: anewarray 4
      // 187: dup_x1
      // 188: swap
      // 189: bipush 7
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x1
      // 18e: swap
      // 18f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 192: bipush 6
      // 194: swap
      // 195: aastore
      // 196: dup_x1
      // 197: swap
      // 198: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 19b: bipush 5
      // 19c: swap
      // 19d: aastore
      // 19e: dup_x2
      // 19f: dup_x2
      // 1a0: pop
      // 1a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a4: bipush 4
      // 1a5: swap
      // 1a6: aastore
      // 1a7: dup_x1
      // 1a8: swap
      // 1a9: bipush 3
      // 1aa: swap
      // 1ab: aastore
      // 1ac: dup_x1
      // 1ad: swap
      // 1ae: bipush 2
      // 1af: swap
      // 1b0: aastore
      // 1b1: dup_x1
      // 1b2: swap
      // 1b3: bipush 1
      // 1b4: swap
      // 1b5: aastore
      // 1b6: dup_x1
      // 1b7: swap
      // 1b8: bipush 0
      // 1b9: swap
      // 1ba: aastore
      // 1bb: invokevirtual a/CJ9.d ([Ljava/lang/Object;)V
      // 1be: bipush 1
      // 1bf: ireturn
      // try (22 -> 53): 54 a/Pl
      // try (52 -> 62): 63 a/Pl
      // try (58 -> 79): 80 a/Pl
      // try (67 -> 85): 86 a/Pl
      // try (93 -> 101): 102 a/Pl
      // try (100 -> 115): 116 a/Pl
      // try (106 -> 121): 122 a/Pl
      // try (120 -> 131): 132 a/Pl
      // try (126 -> 137): 138 a/Pl
   }

   public void R(CJ9 param1, yG param2, rq param3, iC param4, tQ param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aV.a J
      // 03: ldc2_w 73796447616438
      // 06: lxor
      // 07: lstore 6
      // 09: lload 6
      // 0b: dup2
      // 0c: ldc2_w 64782242736148
      // 0f: lxor
      // 10: lstore 8
      // 12: dup2
      // 13: ldc2_w 8060815521649
      // 16: lxor
      // 17: lstore 10
      // 19: pop2
      // 1a: ldc2_w -2929366534944827007
      // 1d: lload 6
      // 1f: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 12
      // 26: aload 2
      // 27: invokevirtual a/yG.jw ()D
      // 2a: dconst_0
      // 2b: aload 12
      // 2d: ifnonnull 55
      // 30: dcmpl
      // 31: ifle e0
      // 34: goto 42
      // 37: ldc2_w -2929409980543519408
      // 3a: lload 6
      // 3c: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 2
      // 43: invokevirtual a/yG.jC ()D
      // 46: dconst_0
      // 47: goto 55
      // 4a: ldc2_w -2929409980543519408
      // 4d: lload 6
      // 4f: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: dcmpl
      // 56: ifle e0
      // 59: invokestatic a/G6.y ()La/nW;
      // 5c: astore 13
      // 5e: aload 0
      // 5f: getfield a/aV.R La/CNw;
      // 62: getstatic a/od.T La/od;
      // 65: invokevirtual a/CNw.D (La/pD;)V
      // 68: aload 1
      // 69: aload 0
      // 6a: getfield a/aV.V La/l3;
      // 6d: lload 10
      // 6f: aload 2
      // 70: bipush 2
      // 71: anewarray 4
      // 74: dup_x1
      // 75: swap
      // 76: bipush 1
      // 77: swap
      // 78: aastore
      // 79: dup_x2
      // 7a: dup_x2
      // 7b: pop
      // 7c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7f: bipush 0
      // 80: swap
      // 81: aastore
      // 82: invokevirtual a/l3.t ([Ljava/lang/Object;)La/l3;
      // 85: aload 4
      // 87: aload 0
      // 88: getfield a/aV.R La/CNw;
      // 8b: aload 3
      // 8c: aload 13
      // 8e: invokevirtual a/nW.sY ()F
      // 91: fconst_1
      // 92: invokestatic java/lang/Math.max (FF)F
      // 95: lload 8
      // 97: dup2_x1
      // 98: pop2
      // 99: aload 13
      // 9b: invokevirtual a/nW.s8 ()F
      // 9e: fconst_1
      // 9f: invokestatic java/lang/Math.max (FF)F
      // a2: aload 5
      // a4: bipush 8
      // a6: anewarray 4
      // a9: dup_x1
      // aa: swap
      // ab: bipush 7
      // ad: swap
      // ae: aastore
      // af: dup_x1
      // b0: swap
      // b1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // b4: bipush 6
      // b6: swap
      // b7: aastore
      // b8: dup_x1
      // b9: swap
      // ba: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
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
      // cb: bipush 3
      // cc: swap
      // cd: aastore
      // ce: dup_x1
      // cf: swap
      // d0: bipush 2
      // d1: swap
      // d2: aastore
      // d3: dup_x1
      // d4: swap
      // d5: bipush 1
      // d6: swap
      // d7: aastore
      // d8: dup_x1
      // d9: swap
      // da: bipush 0
      // db: swap
      // dc: aastore
      // dd: invokevirtual a/CJ9.d ([Ljava/lang/Object;)V
      // e0: return
      // try (18 -> 25): 26 a/Pl
      // try (23 -> 33): 34 a/Pl
   }

   public void E(CJ9 var1, yG var2, gD var3, rq var4, iC var5, tQ var6) {
      long var7 = a ^ 64555584920527L;
      long var9 = var7 ^ 139622301896968L;
      long var11 = var7 ^ 101747449408130L;
      l3 var10001 = this.V.t(new Object[]{var9, var2});
      Object[] var10009 = new Object[]{null, null, null, null, null, var11, var6};
      var10009[4] = 1.0;
      var10009[3] = var4;
      var10009[2] = var3;
      var10009[1] = var5;
      var10009[0] = var10001;
      var1.K(var10009);
   }

   public boolean s(CJ9 param1, e_ param2, gD param3, rq param4, CNk param5, tQ param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aV.a J
      // 03: ldc2_w 69614536612542
      // 06: lxor
      // 07: lstore 7
      // 09: lload 7
      // 0b: dup2
      // 0c: ldc2_w 98333504367603
      // 0f: lxor
      // 10: lstore 9
      // 12: dup2
      // 13: ldc2_w 95771818175636
      // 16: lxor
      // 17: lstore 11
      // 19: pop2
      // 1a: ldc2_w -5741895021448118647
      // 1d: lload 7
      // 1f: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 13
      // 26: aload 0
      // 27: getfield a/aV.V La/l3;
      // 2a: aload 2
      // 2b: invokevirtual a/e_.jB ()La/FO;
      // 2e: lload 11
      // 30: dconst_0
      // 31: bipush 3
      // 32: anewarray 4
      // 35: dup_x2
      // 36: dup_x2
      // 37: pop
      // 38: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3b: bipush 2
      // 3c: swap
      // 3d: aastore
      // 3e: dup_x2
      // 3f: dup_x2
      // 40: pop
      // 41: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 44: bipush 1
      // 45: swap
      // 46: aastore
      // 47: dup_x1
      // 48: swap
      // 49: bipush 0
      // 4a: swap
      // 4b: aastore
      // 4c: invokevirtual a/l3.U ([Ljava/lang/Object;)Z
      // 4f: aload 13
      // 51: ifnonnull cc
      // 54: ifne 72
      // 57: goto 65
      // 5a: ldc2_w -5741850472343776680
      // 5d: lload 7
      // 5f: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: bipush 0
      // 66: ireturn
      // 67: ldc2_w -5741850472343776680
      // 6a: lload 7
      // 6c: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: aload 1
      // 73: aload 0
      // 74: getfield a/aV.V La/l3;
      // 77: aload 0
      // 78: aload 5
      // 7a: bipush 1
      // 7b: anewarray 4
      // 7e: dup_x1
      // 7f: swap
      // 80: bipush 0
      // 81: swap
      // 82: aastore
      // 83: invokevirtual a/aV.A ([Ljava/lang/Object;)La/iC;
      // 86: aload 3
      // 87: aload 4
      // 89: aload 2
      // 8a: invokevirtual a/e_.properties ()La/Lr;
      // 8d: invokevirtual a/Lr.UU ()La/oI;
      // 90: invokevirtual a/oI.vF ()D
      // 93: lload 9
      // 95: aload 6
      // 97: bipush 7
      // 99: anewarray 4
      // 9c: dup_x1
      // 9d: swap
      // 9e: bipush 6
      // a0: swap
      // a1: aastore
      // a2: dup_x2
      // a3: dup_x2
      // a4: pop
      // a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a8: bipush 5
      // a9: swap
      // aa: aastore
      // ab: dup_x2
      // ac: dup_x2
      // ad: pop
      // ae: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b1: bipush 4
      // b2: swap
      // b3: aastore
      // b4: dup_x1
      // b5: swap
      // b6: bipush 3
      // b7: swap
      // b8: aastore
      // b9: dup_x1
      // ba: swap
      // bb: bipush 2
      // bc: swap
      // bd: aastore
      // be: dup_x1
      // bf: swap
      // c0: bipush 1
      // c1: swap
      // c2: aastore
      // c3: dup_x1
      // c4: swap
      // c5: bipush 0
      // c6: swap
      // c7: aastore
      // c8: invokevirtual a/CJ9.K ([Ljava/lang/Object;)V
      // cb: bipush 1
      // cc: ireturn
      // try (18 -> 49): 50 a/Pl
      // try (48 -> 56): 56 a/Pl
   }

   public void H(e_ param1, Ag param2, Gz param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/aV.a J
      // 003: ldc2_w 109375015061783
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 12314248085309
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 57454940821770
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: ldc2_w -2019322580299518688
      // 01d: lload 4
      // 01f: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 2
      // 025: invokevirtual a/Ag.jo ()La/dL;
      // 028: invokevirtual a/dL.Nk ()La/CJF;
      // 02b: invokevirtual a/CJF.T ()D
      // 02e: dstore 11
      // 030: astore 10
      // 032: dload 11
      // 034: dconst_0
      // 035: dcmpg
      // 036: ifgt 045
      // 039: return
      // 03a: ldc2_w -2019436432978345487
      // 03d: lload 4
      // 03f: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: aload 1
      // 046: invokevirtual a/e_.jB ()La/FO;
      // 049: astore 14
      // 04b: aload 14
      // 04d: instanceof a/By
      // 050: aload 10
      // 052: ifnonnull 0da
      // 055: ifeq 0a8
      // 058: goto 066
      // 05b: ldc2_w -2019436432978345487
      // 05e: lload 4
      // 060: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 14
      // 068: checkcast a/By
      // 06b: astore 13
      // 06d: aload 0
      // 06e: aload 10
      // 070: ifnonnull 0a9
      // 073: getfield a/aV.F La/dn;
      // 076: aload 13
      // 078: aload 0
      // 079: getfield a/aV.o La/iC;
      // 07c: aload 0
      // 07d: getfield a/aV.z La/iC;
      // 080: invokevirtual a/iC.U (La/iC;)La/iC;
      // 083: aload 3
      // 084: invokevirtual a/iC.l (La/CNk;)La/iC;
      // 087: aload 2
      // 088: invokevirtual a/dn.T (La/By;La/iC;La/Ag;)Z
      // 08b: ifeq 0a8
      // 08e: goto 09c
      // 091: ldc2_w -2019436432978345487
      // 094: lload 4
      // 096: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: return
      // 09d: ldc2_w -2019436432978345487
      // 0a0: lload 4
      // 0a2: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 0
      // 0a9: aload 10
      // 0ab: ifnonnull 146
      // 0ae: aload 1
      // 0af: aload 2
      // 0b0: lload 8
      // 0b2: bipush 3
      // 0b3: anewarray 4
      // 0b6: dup_x2
      // 0b7: dup_x2
      // 0b8: pop
      // 0b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bc: bipush 2
      // 0bd: swap
      // 0be: aastore
      // 0bf: dup_x1
      // 0c0: swap
      // 0c1: bipush 1
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: bipush 0
      // 0c7: swap
      // 0c8: aastore
      // 0c9: invokevirtual a/aV.V ([Ljava/lang/Object;)Z
      // 0cc: goto 0da
      // 0cf: ldc2_w -2019436432978345487
      // 0d2: lload 4
      // 0d4: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: ifeq 137
      // 0dd: aload 0
      // 0de: aload 10
      // 0e0: ifnonnull 151
      // 0e3: goto 0f1
      // 0e6: ldc2_w -2019436432978345487
      // 0e9: lload 4
      // 0eb: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: getfield a/aV.g La/l3;
      // 0f4: aload 1
      // 0f5: invokevirtual a/e_.jB ()La/FO;
      // 0f8: aload 2
      // 0f9: invokevirtual a/Ag.jo ()La/dL;
      // 0fc: invokevirtual a/dL.DU ()La/CEO;
      // 0ff: dload 11
      // 101: invokevirtual a/CEO.F (D)D
      // 104: lload 6
      // 106: dup2_x2
      // 107: pop2
      // 108: bipush 3
      // 109: anewarray 4
      // 10c: dup_x2
      // 10d: dup_x2
      // 10e: pop
      // 10f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 112: bipush 2
      // 113: swap
      // 114: aastore
      // 115: dup_x2
      // 116: dup_x2
      // 117: pop
      // 118: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11b: bipush 1
      // 11c: swap
      // 11d: aastore
      // 11e: dup_x1
      // 11f: swap
      // 120: bipush 0
      // 121: swap
      // 122: aastore
      // 123: invokevirtual a/l3.U ([Ljava/lang/Object;)Z
      // 126: ifne 150
      // 129: goto 137
      // 12c: ldc2_w -2019436432978345487
      // 12f: lload 4
      // 131: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: aload 0
      // 138: goto 146
      // 13b: ldc2_w -2019436432978345487
      // 13e: lload 4
      // 140: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: getfield a/aV.t La/t2;
      // 149: aload 1
      // 14a: aload 2
      // 14b: aload 3
      // 14c: invokevirtual a/t2.g (La/e_;La/Ag;La/Gz;)V
      // 14f: return
      // 150: aload 0
      // 151: getfield a/aV.c La/wR;
      // 154: aload 0
      // 155: getfield a/aV.g La/l3;
      // 158: aload 0
      // 159: aload 3
      // 15a: bipush 1
      // 15b: anewarray 4
      // 15e: dup_x1
      // 15f: swap
      // 160: bipush 0
      // 161: swap
      // 162: aastore
      // 163: invokevirtual a/aV.i ([Ljava/lang/Object;)La/iC;
      // 166: aload 2
      // 167: invokevirtual a/Ag.jP ()La/pD;
      // 16a: bipush 1
      // 16b: dload 11
      // 16d: invokevirtual a/wR.z (La/l3;La/iC;La/pD;ZD)V
      // 170: return
      // try (23 -> 28): 28 a/Pl
      // try (35 -> 40): 41 a/Pl
      // try (48 -> 63): 64 a/Pl
      // try (51 -> 69): 69 a/Pl
      // try (74 -> 99): 100 a/Pl
      // try (104 -> 108): 109 a/Pl
      // try (105 -> 147): 148 a/Pl
      // try (113 -> 153): 154 a/Pl
   }

   public boolean m(CJ9 param1, e_ param2, Ag param3, CNk param4, tQ param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/aV.a J
      // 003: ldc2_w 36146689394255
      // 006: lxor
      // 007: lstore 6
      // 009: lload 6
      // 00b: dup2
      // 00c: ldc2_w 79899110846565
      // 00f: lxor
      // 010: lstore 8
      // 012: dup2
      // 013: ldc2_w 131772032079442
      // 016: lxor
      // 017: lstore 10
      // 019: dup2
      // 01a: ldc2_w 57892111659492
      // 01d: lxor
      // 01e: lstore 12
      // 020: pop2
      // 021: ldc2_w -6007327643124555144
      // 024: lload 6
      // 026: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: aload 3
      // 02c: invokevirtual a/Ag.jo ()La/dL;
      // 02f: invokevirtual a/dL.Nk ()La/CJF;
      // 032: invokevirtual a/CJF.T ()D
      // 035: dstore 15
      // 037: astore 14
      // 039: dload 15
      // 03b: dconst_0
      // 03c: dcmpg
      // 03d: aload 14
      // 03f: ifnonnull 067
      // 042: ifgt 060
      // 045: goto 053
      // 048: ldc2_w -6007301785484046679
      // 04b: lload 6
      // 04d: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: bipush 1
      // 054: ireturn
      // 055: ldc2_w -6007301785484046679
      // 058: lload 6
      // 05a: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: aload 3
      // 061: invokevirtual a/Ag.jP ()La/pD;
      // 064: invokestatic a/Xd.f (La/pD;)Z
      // 067: aload 14
      // 069: ifnonnull 129
      // 06c: ifeq 11a
      // 06f: goto 07d
      // 072: ldc2_w -6007301785484046679
      // 075: lload 6
      // 077: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 0
      // 07e: aload 2
      // 07f: aload 3
      // 080: lload 10
      // 082: bipush 3
      // 083: anewarray 4
      // 086: dup_x2
      // 087: dup_x2
      // 088: pop
      // 089: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08c: bipush 2
      // 08d: swap
      // 08e: aastore
      // 08f: dup_x1
      // 090: swap
      // 091: bipush 1
      // 092: swap
      // 093: aastore
      // 094: dup_x1
      // 095: swap
      // 096: bipush 0
      // 097: swap
      // 098: aastore
      // 099: invokevirtual a/aV.V ([Ljava/lang/Object;)Z
      // 09c: aload 14
      // 09e: ifnonnull 129
      // 0a1: goto 0af
      // 0a4: ldc2_w -6007301785484046679
      // 0a7: lload 6
      // 0a9: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: ifeq 11a
      // 0b2: goto 0c0
      // 0b5: ldc2_w -6007301785484046679
      // 0b8: lload 6
      // 0ba: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: aload 0
      // 0c1: aload 14
      // 0c3: ifnonnull 136
      // 0c6: goto 0d4
      // 0c9: ldc2_w -6007301785484046679
      // 0cc: lload 6
      // 0ce: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: getfield a/aV.V La/l3;
      // 0d7: aload 2
      // 0d8: invokevirtual a/e_.jB ()La/FO;
      // 0db: aload 3
      // 0dc: invokevirtual a/Ag.jo ()La/dL;
      // 0df: invokevirtual a/dL.DU ()La/CEO;
      // 0e2: dload 15
      // 0e4: invokevirtual a/CEO.F (D)D
      // 0e7: lload 8
      // 0e9: dup2_x2
      // 0ea: pop2
      // 0eb: bipush 3
      // 0ec: anewarray 4
      // 0ef: dup_x2
      // 0f0: dup_x2
      // 0f1: pop
      // 0f2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f5: bipush 2
      // 0f6: swap
      // 0f7: aastore
      // 0f8: dup_x2
      // 0f9: dup_x2
      // 0fa: pop
      // 0fb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fe: bipush 1
      // 0ff: swap
      // 100: aastore
      // 101: dup_x1
      // 102: swap
      // 103: bipush 0
      // 104: swap
      // 105: aastore
      // 106: invokevirtual a/l3.U ([Ljava/lang/Object;)Z
      // 109: ifne 12a
      // 10c: goto 11a
      // 10f: ldc2_w -6007301785484046679
      // 112: lload 6
      // 114: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: bipush 0
      // 11b: goto 129
      // 11e: ldc2_w -6007301785484046679
      // 121: lload 6
      // 123: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: ireturn
      // 12a: aload 0
      // 12b: getfield a/aV.R La/CNw;
      // 12e: aload 3
      // 12f: invokevirtual a/Ag.jP ()La/pD;
      // 132: invokevirtual a/CNw.D (La/pD;)V
      // 135: aload 0
      // 136: aload 1
      // 137: aload 0
      // 138: getfield a/aV.V La/l3;
      // 13b: aload 0
      // 13c: getfield a/aV.R La/CNw;
      // 13f: aload 0
      // 140: aload 4
      // 142: bipush 1
      // 143: anewarray 4
      // 146: dup_x1
      // 147: swap
      // 148: bipush 0
      // 149: swap
      // 14a: aastore
      // 14b: invokevirtual a/aV.A ([Ljava/lang/Object;)La/iC;
      // 14e: dload 15
      // 150: lload 12
      // 152: aload 5
      // 154: bipush 7
      // 156: anewarray 4
      // 159: dup_x1
      // 15a: swap
      // 15b: bipush 6
      // 15d: swap
      // 15e: aastore
      // 15f: dup_x2
      // 160: dup_x2
      // 161: pop
      // 162: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 165: bipush 5
      // 166: swap
      // 167: aastore
      // 168: dup_x2
      // 169: dup_x2
      // 16a: pop
      // 16b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 16e: bipush 4
      // 16f: swap
      // 170: aastore
      // 171: dup_x1
      // 172: swap
      // 173: bipush 3
      // 174: swap
      // 175: aastore
      // 176: dup_x1
      // 177: swap
      // 178: bipush 2
      // 179: swap
      // 17a: aastore
      // 17b: dup_x1
      // 17c: swap
      // 17d: bipush 1
      // 17e: swap
      // 17f: aastore
      // 180: dup_x1
      // 181: swap
      // 182: bipush 0
      // 183: swap
      // 184: aastore
      // 185: invokevirtual a/aV.E ([Ljava/lang/Object;)Z
      // 188: ireturn
      // try (27 -> 33): 34 a/Pl
      // try (32 -> 40): 40 a/Pl
      // try (47 -> 50): 51 a/Pl
      // try (49 -> 81): 82 a/Pl
      // try (55 -> 87): 88 a/Pl
      // try (86 -> 95): 96 a/Pl
      // try (92 -> 134): 135 a/Pl
      // try (100 -> 140): 141 a/Pl
   }

   public void P(e_ param1, Ag param2, Gz param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/aV.a J
      // 003: ldc2_w 138833779969771
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 140146280482279
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 121678500517997
      // 016: lxor
      // 017: dup2
      // 018: bipush 48
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 8
      // 01e: dup2
      // 01f: bipush 16
      // 021: lshl
      // 022: bipush 48
      // 024: lushr
      // 025: l2i
      // 026: istore 9
      // 028: dup2
      // 029: bipush 32
      // 02b: lshl
      // 02c: bipush 32
      // 02e: lushr
      // 02f: l2i
      // 030: istore 10
      // 032: pop2
      // 033: dup2
      // 034: ldc2_w 20775716761216
      // 037: lxor
      // 038: lstore 11
      // 03a: dup2
      // 03b: ldc2_w 24250369521857
      // 03e: lxor
      // 03f: lstore 13
      // 041: pop2
      // 042: ldc2_w 2595746786137778908
      // 045: lload 4
      // 047: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: aload 2
      // 04d: invokevirtual a/Ag.jo ()La/dL;
      // 050: invokevirtual a/dL.Nk ()La/CJF;
      // 053: invokevirtual a/CJF.T ()D
      // 056: dstore 16
      // 058: astore 15
      // 05a: dload 16
      // 05c: dconst_0
      // 05d: dcmpg
      // 05e: ifgt 06d
      // 061: return
      // 062: ldc2_w 2595648428877858317
      // 065: lload 4
      // 067: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: aload 1
      // 06e: invokevirtual a/e_.jB ()La/FO;
      // 071: astore 19
      // 073: aload 19
      // 075: instanceof a/By
      // 078: aload 15
      // 07a: ifnonnull 100
      // 07d: ifeq 0e3
      // 080: goto 08e
      // 083: ldc2_w 2595648428877858317
      // 086: lload 4
      // 088: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 19
      // 090: checkcast a/By
      // 093: astore 18
      // 095: aload 0
      // 096: getfield a/aV.F La/dn;
      // 099: aload 18
      // 09b: aload 0
      // 09c: getfield a/aV.o La/iC;
      // 09f: aload 0
      // 0a0: getfield a/aV.z La/iC;
      // 0a3: invokevirtual a/iC.U (La/iC;)La/iC;
      // 0a6: aload 3
      // 0a7: invokevirtual a/iC.l (La/CNk;)La/iC;
      // 0aa: lload 11
      // 0ac: aload 2
      // 0ad: bipush 4
      // 0ae: anewarray 4
      // 0b1: dup_x1
      // 0b2: swap
      // 0b3: bipush 3
      // 0b4: swap
      // 0b5: aastore
      // 0b6: dup_x2
      // 0b7: dup_x2
      // 0b8: pop
      // 0b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bc: bipush 2
      // 0bd: swap
      // 0be: aastore
      // 0bf: dup_x1
      // 0c0: swap
      // 0c1: bipush 1
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: bipush 0
      // 0c7: swap
      // 0c8: aastore
      // 0c9: invokevirtual a/dn.J ([Ljava/lang/Object;)Z
      // 0cc: aload 15
      // 0ce: ifnonnull 100
      // 0d1: ifeq 0e3
      // 0d4: goto 0e2
      // 0d7: ldc2_w 2595648428877858317
      // 0da: lload 4
      // 0dc: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: return
      // 0e3: aload 2
      // 0e4: invokevirtual a/Ag.jo ()La/dL;
      // 0e7: aload 15
      // 0e9: ifnonnull 115
      // 0ec: invokevirtual a/dL.Nk ()La/CJF;
      // 0ef: invokevirtual a/CJF.v ()Z
      // 0f2: goto 100
      // 0f5: ldc2_w 2595648428877858317
      // 0f8: lload 4
      // 0fa: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: ifeq 201
      // 103: aload 2
      // 104: invokevirtual a/Ag.jo ()La/dL;
      // 107: goto 115
      // 10a: ldc2_w 2595648428877858317
      // 10d: lload 4
      // 10f: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 15
      // 117: ifnonnull 143
      // 11a: invokevirtual a/dL.p4 ()La/ek;
      // 11d: invokevirtual a/ek.v ()Z
      // 120: ifeq 201
      // 123: goto 131
      // 126: ldc2_w 2595648428877858317
      // 129: lload 4
      // 12b: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: aload 2
      // 132: invokevirtual a/Ag.jo ()La/dL;
      // 135: goto 143
      // 138: ldc2_w 2595648428877858317
      // 13b: lload 4
      // 13d: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: invokevirtual a/dL.vk ()Ljava/util/List;
      // 146: invokeinterface java/util/List.isEmpty ()Z 1
      // 14b: aload 15
      // 14d: ifnonnull 176
      // 150: ifeq 201
      // 153: goto 161
      // 156: ldc2_w 2595648428877858317
      // 159: lload 4
      // 15b: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: aload 1
      // 162: invokevirtual a/e_.jB ()La/FO;
      // 165: instanceof a/fI
      // 168: goto 176
      // 16b: ldc2_w 2595648428877858317
      // 16e: lload 4
      // 170: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: athrow
      // 176: aload 15
      // 178: ifnonnull 1fe
      // 17b: ifeq 1a7
      // 17e: goto 18c
      // 181: ldc2_w 2595648428877858317
      // 184: lload 4
      // 186: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: aload 2
      // 18d: invokevirtual a/Ag.jo ()La/dL;
      // 190: invokevirtual a/dL.wK ()La/wY;
      // 193: getstatic a/wY.R La/wY;
      // 196: if_acmpne 201
      // 199: goto 1a7
      // 19c: ldc2_w 2595648428877858317
      // 19f: lload 4
      // 1a1: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: athrow
      // 1a7: aload 0
      // 1a8: aload 15
      // 1aa: ifnonnull 24c
      // 1ad: goto 1bb
      // 1b0: ldc2_w 2595648428877858317
      // 1b3: lload 4
      // 1b5: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: athrow
      // 1bb: getfield a/aV.g La/l3;
      // 1be: aload 1
      // 1bf: invokevirtual a/e_.jB ()La/FO;
      // 1c2: aload 2
      // 1c3: invokevirtual a/Ag.jo ()La/dL;
      // 1c6: invokevirtual a/dL.DU ()La/CEO;
      // 1c9: dload 16
      // 1cb: invokevirtual a/CEO.F (D)D
      // 1ce: lload 13
      // 1d0: dup2_x2
      // 1d1: pop2
      // 1d2: bipush 3
      // 1d3: anewarray 4
      // 1d6: dup_x2
      // 1d7: dup_x2
      // 1d8: pop
      // 1d9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1dc: bipush 2
      // 1dd: swap
      // 1de: aastore
      // 1df: dup_x2
      // 1e0: dup_x2
      // 1e1: pop
      // 1e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e5: bipush 1
      // 1e6: swap
      // 1e7: aastore
      // 1e8: dup_x1
      // 1e9: swap
      // 1ea: bipush 0
      // 1eb: swap
      // 1ec: aastore
      // 1ed: invokevirtual a/l3.U ([Ljava/lang/Object;)Z
      // 1f0: goto 1fe
      // 1f3: ldc2_w 2595648428877858317
      // 1f6: lload 4
      // 1f8: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: athrow
      // 1fe: ifne 24b
      // 201: aload 0
      // 202: getfield a/aV.t La/t2;
      // 205: iload 8
      // 207: i2s
      // 208: iload 9
      // 20a: i2c
      // 20b: aload 1
      // 20c: aload 2
      // 20d: aload 3
      // 20e: iload 10
      // 210: bipush 6
      // 212: anewarray 4
      // 215: dup_x1
      // 216: swap
      // 217: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 21a: bipush 5
      // 21b: swap
      // 21c: aastore
      // 21d: dup_x1
      // 21e: swap
      // 21f: bipush 4
      // 220: swap
      // 221: aastore
      // 222: dup_x1
      // 223: swap
      // 224: bipush 3
      // 225: swap
      // 226: aastore
      // 227: dup_x1
      // 228: swap
      // 229: bipush 2
      // 22a: swap
      // 22b: aastore
      // 22c: dup_x1
      // 22d: swap
      // 22e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 231: bipush 1
      // 232: swap
      // 233: aastore
      // 234: dup_x1
      // 235: swap
      // 236: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 239: bipush 0
      // 23a: swap
      // 23b: aastore
      // 23c: invokevirtual a/t2.p ([Ljava/lang/Object;)V
      // 23f: return
      // 240: ldc2_w 2595648428877858317
      // 243: lload 4
      // 245: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: athrow
      // 24b: aload 0
      // 24c: getfield a/aV.c La/wR;
      // 24f: aload 0
      // 250: getfield a/aV.g La/l3;
      // 253: aload 0
      // 254: aload 3
      // 255: bipush 1
      // 256: anewarray 4
      // 259: dup_x1
      // 25a: swap
      // 25b: bipush 0
      // 25c: swap
      // 25d: aastore
      // 25e: invokevirtual a/aV.i ([Ljava/lang/Object;)La/iC;
      // 261: bipush 1
      // 262: lload 6
      // 264: dload 16
      // 266: bipush 5
      // 267: anewarray 4
      // 26a: dup_x2
      // 26b: dup_x2
      // 26c: pop
      // 26d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 270: bipush 4
      // 271: swap
      // 272: aastore
      // 273: dup_x2
      // 274: dup_x2
      // 275: pop
      // 276: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 279: bipush 3
      // 27a: swap
      // 27b: aastore
      // 27c: dup_x1
      // 27d: swap
      // 27e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 281: bipush 2
      // 282: swap
      // 283: aastore
      // 284: dup_x1
      // 285: swap
      // 286: bipush 1
      // 287: swap
      // 288: aastore
      // 289: dup_x1
      // 28a: swap
      // 28b: bipush 0
      // 28c: swap
      // 28d: aastore
      // 28e: invokevirtual a/wR.c ([Ljava/lang/Object;)V
      // 291: return
      // try (50 -> 55): 55 a/Pl
      // try (62 -> 67): 68 a/Pl
      // try (75 -> 115): 116 a/Pl
      // try (121 -> 127): 128 a/Pl
      // try (132 -> 135): 136 a/Pl
      // try (140 -> 145): 146 a/Pl
      // try (142 -> 152): 153 a/Pl
      // try (157 -> 162): 163 a/Pl
      // try (161 -> 170): 171 a/Pl
      // try (175 -> 178): 179 a/Pl
      // try (177 -> 188): 189 a/Pl
      // try (183 -> 196): 197 a/Pl
      // try (193 -> 234): 235 a/Pl
      // try (239 -> 287): 287 a/Pl
   }

   public void U(FO var1, Gz var2) {
      this.T(var1, var2, 0.0, 0.0, 0.0);
   }

   public void T(FO var1, Gz var2, double var3, double var5, double var7) {
      long var9 = a ^ 65873753218374L;
      long var11 = var9 ^ 64716412655178L;
      long var13 = var9 ^ 34261081012619L;
      long var15 = var9 ^ 120911181498572L;
      long var17 = var9 ^ 98443334134627L;
      long var19 = var9 ^ 91962046901100L;
      String[] var21 = a<"s">(8622339808142883185L, var9);

      label36: {
         aV var26;
         label40: {
            label34: {
               try {
                  var10000 = var1 instanceof NU;
                  if (var21 != null) {
                     break label34;
                  }

                  if (var10000) {
                     break label36;
                  }
               } catch (Pl var24) {
                  throw a<"s">(var24, 8622385388307781024L, var9);
               }

               try {
                  var26 = this;
                  if (var21 != null) {
                     break label40;
                  }

                  l3 var27 = this.g;
                  Object[] var10005 = new Object[]{null, null, 0.0};
                  var10005[1] = var19;
                  var10005[0] = var1;
                  var10000 = var27.U(var10005);
               } catch (Pl var23) {
                  throw a<"s">(var23, 8622385388307781024L, var9);
               }
            }

            if (!var10000) {
               ls var25 = var1.l();
               t2 var30 = this.t;
               double var36 = var25.UO();
               double var37 = var25.Ui();
               double var39 = var25.UW();
               double var40 = var25.Us();
               Object[] var41 = new Object[]{null, null, null, null, null, null, null, var7};
               var41[6] = var5;
               var41[5] = var3;
               var41[4] = var40;
               var41[3] = var39;
               var41[2] = var37;
               var41[1] = var36;
               var41[0] = var2;
               var30.H(new Object[]{var15, var1, Gz.X(this.E(var41))});
               return;
            }

            var26 = this;
         }

         wR var29 = var26.c;
         l3 var10001 = this.g;
         Object[] var34 = new Object[]{null, var3};
         var34[0] = var17;
         var10001 = var10001.W(var34);
         var34 = new Object[]{null, var7};
         var34[0] = var5;
         var10001 = var10001.a(var34);
         iC var10002 = this.i(new Object[]{var2});
         Object[] var38 = new Object[]{null, null, null, null, 0.0};
         var38[3] = var11;
         var38[2] = false;
         var38[1] = var10002;
         var38[0] = var10001;
         var29.c(var38);
         return;
      }

      NU var22 = (NU)var1;
      wR var28 = this.c;
      double var33 = var22.rd();
      double var10006 = var22.rm();
      double var10007 = var22.rb();
      double var10008 = var22.rc();
      Object[] var10013 = new Object[]{null, null, null, null, null, null, null, var7};
      var10013[6] = var5;
      var10013[5] = var3;
      var10013[4] = var10008;
      var10013[3] = var10007;
      var10013[2] = var10006;
      var10013[1] = var33;
      var10013[0] = var2;
      var28.T(new Object[]{var22, var13, this.i(new Object[]{this.E(var10013)})});
   }

   public void g(e_ param1, Vz param2, Gz param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aV.a J
      // 03: ldc2_w 6608513180716
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 32398140464426
      // 0f: lxor
      // 10: dup2
      // 11: bipush 8
      // 13: lushr
      // 14: lstore 6
      // 16: dup2
      // 17: bipush 56
      // 19: lshl
      // 1a: bipush 56
      // 1c: lushr
      // 1d: l2i
      // 1e: istore 8
      // 20: pop2
      // 21: dup2
      // 22: ldc2_w 121256902840838
      // 25: lxor
      // 26: lstore 9
      // 28: dup2
      // 29: ldc2_w 76853194650216
      // 2c: lxor
      // 2d: lstore 11
      // 2f: pop2
      // 30: ldc2_w -3548122147766583269
      // 33: lload 4
      // 35: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 13
      // 3c: aload 0
      // 3d: aload 13
      // 3f: ifnonnull 8a
      // 42: getfield a/aV.g La/l3;
      // 45: aload 1
      // 46: invokevirtual a/e_.jB ()La/FO;
      // 49: lload 9
      // 4b: dconst_0
      // 4c: bipush 3
      // 4d: anewarray 4
      // 50: dup_x2
      // 51: dup_x2
      // 52: pop
      // 53: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 56: bipush 2
      // 57: swap
      // 58: aastore
      // 59: dup_x2
      // 5a: dup_x2
      // 5b: pop
      // 5c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5f: bipush 1
      // 60: swap
      // 61: aastore
      // 62: dup_x1
      // 63: swap
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: invokevirtual a/l3.U ([Ljava/lang/Object;)Z
      // 6a: ifeq fc
      // 6d: goto 7b
      // 70: ldc2_w -3548027025071067958
      // 73: lload 4
      // 75: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 0
      // 7c: goto 8a
      // 7f: ldc2_w -3548027025071067958
      // 82: lload 4
      // 84: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: getfield a/aV.c La/wR;
      // 8d: aload 0
      // 8e: getfield a/aV.g La/l3;
      // 91: lload 6
      // 93: dup2_x1
      // 94: pop2
      // 95: aload 0
      // 96: aload 3
      // 97: bipush 1
      // 98: anewarray 4
      // 9b: dup_x1
      // 9c: swap
      // 9d: bipush 0
      // 9e: swap
      // 9f: aastore
      // a0: invokevirtual a/aV.i ([Ljava/lang/Object;)La/iC;
      // a3: iload 8
      // a5: i2b
      // a6: swap
      // a7: aload 2
      // a8: aload 2
      // a9: aload 1
      // aa: invokevirtual a/e_.jB ()La/FO;
      // ad: lload 11
      // af: dup2_x1
      // b0: pop2
      // b1: bipush 3
      // b2: anewarray 4
      // b5: dup_x1
      // b6: swap
      // b7: bipush 2
      // b8: swap
      // b9: aastore
      // ba: dup_x2
      // bb: dup_x2
      // bc: pop
      // bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c0: bipush 1
      // c1: swap
      // c2: aastore
      // c3: dup_x1
      // c4: swap
      // c5: bipush 0
      // c6: swap
      // c7: aastore
      // c8: invokestatic a/aV.P ([Ljava/lang/Object;)D
      // cb: bipush 6
      // cd: anewarray 4
      // d0: dup_x2
      // d1: dup_x2
      // d2: pop
      // d3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // d6: bipush 5
      // d7: swap
      // d8: aastore
      // d9: dup_x1
      // da: swap
      // db: bipush 4
      // dc: swap
      // dd: aastore
      // de: dup_x1
      // df: swap
      // e0: bipush 3
      // e1: swap
      // e2: aastore
      // e3: dup_x1
      // e4: swap
      // e5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // e8: bipush 2
      // e9: swap
      // ea: aastore
      // eb: dup_x1
      // ec: swap
      // ed: bipush 1
      // ee: swap
      // ef: aastore
      // f0: dup_x2
      // f1: dup_x2
      // f2: pop
      // f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // f6: bipush 0
      // f7: swap
      // f8: aastore
      // f9: invokevirtual a/wR.I ([Ljava/lang/Object;)V
      // fc: return
      // try (33 -> 64): 65 a/Pl
      // try (36 -> 70): 71 a/Pl
   }

   public boolean u(CJ9 param1, e_ param2, Vz param3, CNk param4, double param5, tQ param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aV.a J
      // 03: ldc2_w 126017163636876
      // 06: lxor
      // 07: lstore 8
      // 09: lload 8
      // 0b: dup2
      // 0c: ldc2_w 29507780888230
      // 0f: lxor
      // 10: lstore 10
      // 12: dup2
      // 13: ldc2_w 97081103061644
      // 16: lxor
      // 17: lstore 12
      // 19: pop2
      // 1a: ldc2_w 6513046370394297531
      // 1d: lload 8
      // 1f: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 14
      // 26: aload 3
      // 27: invokevirtual a/Vz.jH ()La/pD;
      // 2a: instanceof a/sz
      // 2d: aload 14
      // 2f: ifnonnull 91
      // 32: ifeq 90
      // 35: goto 43
      // 38: ldc2_w 6512931452076013674
      // 3b: lload 8
      // 3d: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aload 0
      // 44: getfield a/aV.V La/l3;
      // 47: aload 2
      // 48: invokevirtual a/e_.jB ()La/FO;
      // 4b: lload 10
      // 4d: dconst_0
      // 4e: bipush 3
      // 4f: anewarray 4
      // 52: dup_x2
      // 53: dup_x2
      // 54: pop
      // 55: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 58: bipush 2
      // 59: swap
      // 5a: aastore
      // 5b: dup_x2
      // 5c: dup_x2
      // 5d: pop
      // 5e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 61: bipush 1
      // 62: swap
      // 63: aastore
      // 64: dup_x1
      // 65: swap
      // 66: bipush 0
      // 67: swap
      // 68: aastore
      // 69: invokevirtual a/l3.U ([Ljava/lang/Object;)Z
      // 6c: aload 14
      // 6e: ifnonnull dc
      // 71: goto 7f
      // 74: ldc2_w 6512931452076013674
      // 77: lload 8
      // 79: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: ifne 92
      // 82: goto 90
      // 85: ldc2_w 6512931452076013674
      // 88: lload 8
      // 8a: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: bipush 0
      // 91: ireturn
      // 92: aload 1
      // 93: aload 0
      // 94: getfield a/aV.V La/l3;
      // 97: aload 0
      // 98: aload 4
      // 9a: bipush 1
      // 9b: anewarray 4
      // 9e: dup_x1
      // 9f: swap
      // a0: bipush 0
      // a1: swap
      // a2: aastore
      // a3: invokevirtual a/aV.A ([Ljava/lang/Object;)La/iC;
      // a6: aload 3
      // a7: dload 5
      // a9: aload 7
      // ab: lload 12
      // ad: bipush 6
      // af: anewarray 4
      // b2: dup_x2
      // b3: dup_x2
      // b4: pop
      // b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b8: bipush 5
      // b9: swap
      // ba: aastore
      // bb: dup_x1
      // bc: swap
      // bd: bipush 4
      // be: swap
      // bf: aastore
      // c0: dup_x2
      // c1: dup_x2
      // c2: pop
      // c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c6: bipush 3
      // c7: swap
      // c8: aastore
      // c9: dup_x1
      // ca: swap
      // cb: bipush 2
      // cc: swap
      // cd: aastore
      // ce: dup_x1
      // cf: swap
      // d0: bipush 1
      // d1: swap
      // d2: aastore
      // d3: dup_x1
      // d4: swap
      // d5: bipush 0
      // d6: swap
      // d7: aastore
      // d8: invokevirtual a/CJ9.B ([Ljava/lang/Object;)V
      // db: bipush 1
      // dc: ireturn
      // try (18 -> 24): 25 a/Pl
      // try (23 -> 59): 60 a/Pl
      // try (29 -> 65): 66 a/Pl
   }

   public @Nullable yG B(FO param1, double param2, CEO param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aV.a J
      // 03: ldc2_w 123618660118508
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 126443685723348
      // 0f: lxor
      // 10: lstore 7
      // 12: dup2
      // 13: ldc2_w 26546368190918
      // 16: lxor
      // 17: lstore 9
      // 19: pop2
      // 1a: ldc2_w -8862239813283410981
      // 1d: lload 5
      // 1f: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 11
      // 26: aload 0
      // 27: aload 11
      // 29: ifnonnull 78
      // 2c: getfield a/aV.g La/l3;
      // 2f: aload 1
      // 30: aload 4
      // 32: dload 2
      // 33: invokevirtual a/CEO.F (D)D
      // 36: lload 9
      // 38: dup2_x2
      // 39: pop2
      // 3a: bipush 3
      // 3b: anewarray 4
      // 3e: dup_x2
      // 3f: dup_x2
      // 40: pop
      // 41: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 44: bipush 2
      // 45: swap
      // 46: aastore
      // 47: dup_x2
      // 48: dup_x2
      // 49: pop
      // 4a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d: bipush 1
      // 4e: swap
      // 4f: aastore
      // 50: dup_x1
      // 51: swap
      // 52: bipush 0
      // 53: swap
      // 54: aastore
      // 55: invokevirtual a/l3.U ([Ljava/lang/Object;)Z
      // 58: ifeq 90
      // 5b: goto 69
      // 5e: ldc2_w -8862355826751215862
      // 61: lload 5
      // 63: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 0
      // 6a: goto 78
      // 6d: ldc2_w -8862355826751215862
      // 70: lload 5
      // 72: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: getfield a/aV.g La/l3;
      // 7b: lload 7
      // 7d: bipush 1
      // 7e: anewarray 4
      // 81: dup_x2
      // 82: dup_x2
      // 83: pop
      // 84: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 87: bipush 0
      // 88: swap
      // 89: aastore
      // 8a: invokevirtual a/l3.j ([Ljava/lang/Object;)La/yG;
      // 8d: goto 91
      // 90: aconst_null
      // 91: areturn
      // try (18 -> 52): 53 a/Pl
      // try (21 -> 58): 59 a/Pl
   }

   public iC F(CNk var1) {
      return new iC(this.z).l(var1);
   }

   private iC A(Object[] var1) {
      return this.Z.U(this.z).l((CNk)var1[0]);
   }

   private iC i(Object[] var1) {
      return this.u.U(this.z).l((CNk)var1[0]);
   }

   public Gz x(Gz var1) {
      Gz var2 = new Gz(this.z.S(), this.z.o(), this.z.q(), this.z.O(), this.z.J(), this.z.z());
      return var2.H(var1);
   }

   private boolean g(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/pD
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/aV.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w 4382528515361124872
      // 1d: lload 2
      // 1e: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 5
      // 25: aload 4
      // 27: instanceof a/sz
      // 2a: aload 5
      // 2c: ifnonnull b5
      // 2f: ifne b4
      // 32: goto 3f
      // 35: ldc2_w 4382486203481775833
      // 38: lload 2
      // 39: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 4
      // 41: instanceof a/MU
      // 44: aload 5
      // 46: ifnonnull b5
      // 49: goto 56
      // 4c: ldc2_w 4382486203481775833
      // 4f: lload 2
      // 50: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: ifne b4
      // 59: goto 66
      // 5c: ldc2_w 4382486203481775833
      // 5f: lload 2
      // 60: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: aload 4
      // 68: instanceof a/Bc
      // 6b: aload 5
      // 6d: ifnonnull b5
      // 70: goto 7d
      // 73: ldc2_w 4382486203481775833
      // 76: lload 2
      // 77: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: ifne b4
      // 80: goto 8d
      // 83: ldc2_w 4382486203481775833
      // 86: lload 2
      // 87: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: aload 4
      // 8f: instanceof a/ny
      // 92: aload 5
      // 94: ifnonnull b5
      // 97: goto a4
      // 9a: ldc2_w 4382486203481775833
      // 9d: lload 2
      // 9e: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: ifeq b8
      // a7: goto b4
      // aa: ldc2_w 4382486203481775833
      // ad: lload 2
      // ae: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: athrow
      // b4: bipush 1
      // b5: goto b9
      // b8: bipush 0
      // b9: ireturn
      // try (21 -> 26): 27 a/Pl
      // try (25 -> 35): 36 a/Pl
      // try (31 -> 41): 42 a/Pl
      // try (40 -> 50): 51 a/Pl
      // try (46 -> 56): 57 a/Pl
      // try (55 -> 65): 66 a/Pl
      // try (61 -> 71): 72 a/Pl
   }

   private boolean V(Object[] param1) {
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
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/Ag
      // 011: astore 5
      // 013: pop
      // 014: getstatic a/aV.a J
      // 017: lload 3
      // 018: lxor
      // 019: lstore 3
      // 01a: lload 3
      // 01b: dup2
      // 01c: ldc2_w 7669588575778
      // 01f: lxor
      // 020: lstore 6
      // 022: pop2
      // 023: ldc2_w 1160995820428500677
      // 026: lload 3
      // 027: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: astore 8
      // 02e: aload 0
      // 02f: aload 5
      // 031: invokevirtual a/Ag.jP ()La/pD;
      // 034: lload 6
      // 036: bipush 2
      // 037: anewarray 4
      // 03a: dup_x2
      // 03b: dup_x2
      // 03c: pop
      // 03d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 040: bipush 1
      // 041: swap
      // 042: aastore
      // 043: dup_x1
      // 044: swap
      // 045: bipush 0
      // 046: swap
      // 047: aastore
      // 048: invokevirtual a/aV.g ([Ljava/lang/Object;)Z
      // 04b: aload 8
      // 04d: ifnonnull 092
      // 050: ifeq 157
      // 053: goto 060
      // 056: ldc2_w 1161020510374523412
      // 059: lload 3
      // 05a: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: aload 5
      // 062: invokevirtual a/Ag.jo ()La/dL;
      // 065: lload 3
      // 066: ldc2_w 5820579014080424900
      // 069: lcmp
      // 06a: ifge 0bf
      // 06d: aload 8
      // 06f: ifnonnull 0bf
      // 072: goto 07f
      // 075: ldc2_w 1161020510374523412
      // 078: lload 3
      // 079: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: invokevirtual a/dL.Nk ()La/CJF;
      // 082: invokevirtual a/CJF.v ()Z
      // 085: goto 092
      // 088: ldc2_w 1161020510374523412
      // 08b: lload 3
      // 08c: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: ifeq 157
      // 095: aload 5
      // 097: lload 3
      // 098: lconst_1
      // 099: lcmp
      // 09a: iflt 0d7
      // 09d: aload 8
      // 09f: ifnonnull 0d7
      // 0a2: goto 0af
      // 0a5: ldc2_w 1161020510374523412
      // 0a8: lload 3
      // 0a9: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: invokevirtual a/Ag.jo ()La/dL;
      // 0b2: goto 0bf
      // 0b5: ldc2_w 1161020510374523412
      // 0b8: lload 3
      // 0b9: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: invokevirtual a/dL.p4 ()La/ek;
      // 0c2: invokevirtual a/ek.v ()Z
      // 0c5: ifeq 157
      // 0c8: aload 5
      // 0ca: goto 0d7
      // 0cd: ldc2_w 1161020510374523412
      // 0d0: lload 3
      // 0d1: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: invokevirtual a/Ag.jo ()La/dL;
      // 0da: invokevirtual a/dL.vk ()Ljava/util/List;
      // 0dd: invokeinterface java/util/List.isEmpty ()Z 1
      // 0e2: lconst_1
      // 0e3: lload 3
      // 0e4: lcmp
      // 0e5: ifge 116
      // 0e8: aload 8
      // 0ea: ifnonnull 116
      // 0ed: ifeq 157
      // 0f0: goto 0fd
      // 0f3: ldc2_w 1161020510374523412
      // 0f6: lload 3
      // 0f7: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: aload 1
      // 0fe: bipush 0
      // 0ff: aaload
      // 100: checkcast a/e_
      // 103: invokevirtual a/e_.jB ()La/FO;
      // 106: instanceof a/fI
      // 109: goto 116
      // 10c: ldc2_w 1161020510374523412
      // 10f: lload 3
      // 110: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: aload 8
      // 118: ifnonnull 154
      // 11b: ifeq 146
      // 11e: goto 12b
      // 121: ldc2_w 1161020510374523412
      // 124: lload 3
      // 125: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: aload 5
      // 12d: invokevirtual a/Ag.jo ()La/dL;
      // 130: invokevirtual a/dL.wK ()La/wY;
      // 133: getstatic a/wY.R La/wY;
      // 136: if_acmpne 157
      // 139: goto 146
      // 13c: ldc2_w 1161020510374523412
      // 13f: lload 3
      // 140: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: bipush 1
      // 147: goto 154
      // 14a: ldc2_w 1161020510374523412
      // 14d: lload 3
      // 14e: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: goto 158
      // 157: bipush 0
      // 158: ireturn
      // try (27 -> 49): 50 a/Pl
      // try (48 -> 62): 63 a/Pl
      // try (54 -> 69): 70 a/Pl
      // try (74 -> 82): 83 a/Pl
      // try (75 -> 88): 89 a/Pl
      // try (93 -> 97): 98 a/Pl
      // try (102 -> 112): 113 a/Pl
      // try (111 -> 123): 124 a/Pl
      // try (128 -> 131): 132 a/Pl
      // try (130 -> 141): 142 a/Pl
      // try (136 -> 147): 148 a/Pl
   }

   private QZ Q(Object[] param1) {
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
      // 004: checkcast a/pD
      // 007: astore 2
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 0
      // 014: aaload
      // 015: checkcast a/e_
      // 018: astore 5
      // 01a: pop
      // 01b: getstatic a/aV.a J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: lload 3
      // 022: dup2
      // 023: ldc2_w 65376977393910
      // 026: lxor
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w 129727657464332
      // 02d: lxor
      // 02e: lstore 8
      // 030: pop2
      // 031: ldc2_w -8920825430837032213
      // 034: lload 3
      // 035: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: astore 10
      // 03c: aload 2
      // 03d: instanceof a/CPb
      // 040: aload 10
      // 042: ifnonnull 158
      // 045: ifeq 13f
      // 048: goto 055
      // 04b: ldc2_w -8920868876166994374
      // 04e: lload 3
      // 04f: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 2
      // 056: checkcast a/CPb
      // 059: astore 11
      // 05b: aload 0
      // 05c: aload 10
      // 05e: ifnonnull 140
      // 061: getfield a/aV.O La/O4;
      // 064: aload 11
      // 066: invokevirtual a/O4.T (La/CPb;)Z
      // 069: ifeq 13f
      // 06c: goto 079
      // 06f: ldc2_w -8920868876166994374
      // 072: lload 3
      // 073: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: aload 0
      // 07a: aload 10
      // 07c: ifnonnull 140
      // 07f: goto 08c
      // 082: ldc2_w -8920868876166994374
      // 085: lload 3
      // 086: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 0
      // 08d: getfield a/aV.Q La/Kl;
      // 090: aload 11
      // 092: invokevirtual a/Kl.q (La/pD;)La/yZ;
      // 095: putfield a/aV.K La/yZ;
      // 098: aload 0
      // 099: getfield a/aV.K La/yZ;
      // 09c: ifnull 13f
      // 09f: goto 0ac
      // 0a2: ldc2_w -8920868876166994374
      // 0a5: lload 3
      // 0a6: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: aload 5
      // 0ae: invokevirtual a/e_.jB ()La/FO;
      // 0b1: instanceof a/NU
      // 0b4: lload 3
      // 0b5: ldc2_w 6314593434282989967
      // 0b8: lcmp
      // 0b9: ifgt 12e
      // 0bc: aload 10
      // 0be: ifnonnull 12e
      // 0c1: goto 0ce
      // 0c4: ldc2_w -8920868876166994374
      // 0c7: lload 3
      // 0c8: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: ifeq 0ec
      // 0d1: goto 0de
      // 0d4: ldc2_w -8920868876166994374
      // 0d7: lload 3
      // 0d8: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: getstatic a/QZ.p La/QZ;
      // 0e1: areturn
      // 0e2: ldc2_w -8920868876166994374
      // 0e5: lload 3
      // 0e6: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 0
      // 0ed: aload 10
      // 0ef: lconst_1
      // 0f0: lload 3
      // 0f1: lcmp
      // 0f2: ifge 155
      // 0f5: ifnonnull 140
      // 0f8: getfield a/aV.g La/l3;
      // 0fb: aload 5
      // 0fd: invokevirtual a/e_.jB ()La/FO;
      // 100: lload 6
      // 102: dconst_0
      // 103: bipush 3
      // 104: anewarray 4
      // 107: dup_x2
      // 108: dup_x2
      // 109: pop
      // 10a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 10d: bipush 2
      // 10e: swap
      // 10f: aastore
      // 110: dup_x2
      // 111: dup_x2
      // 112: pop
      // 113: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 116: bipush 1
      // 117: swap
      // 118: aastore
      // 119: dup_x1
      // 11a: swap
      // 11b: bipush 0
      // 11c: swap
      // 11d: aastore
      // 11e: invokevirtual a/l3.U ([Ljava/lang/Object;)Z
      // 121: goto 12e
      // 124: ldc2_w -8920868876166994374
      // 127: lload 3
      // 128: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: ifeq 13f
      // 131: getstatic a/QZ.W La/QZ;
      // 134: areturn
      // 135: ldc2_w -8920868876166994374
      // 138: lload 3
      // 139: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: athrow
      // 13f: aload 0
      // 140: aload 2
      // 141: lload 8
      // 143: bipush 2
      // 144: anewarray 4
      // 147: dup_x2
      // 148: dup_x2
      // 149: pop
      // 14a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14d: bipush 1
      // 14e: swap
      // 14f: aastore
      // 150: dup_x1
      // 151: swap
      // 152: bipush 0
      // 153: swap
      // 154: aastore
      // 155: invokevirtual a/aV.g ([Ljava/lang/Object;)Z
      // 158: aload 10
      // 15a: lconst_1
      // 15b: lload 3
      // 15c: lcmp
      // 15d: ifge 18b
      // 160: ifnonnull 189
      // 163: ifne 181
      // 166: goto 173
      // 169: ldc2_w -8920868876166994374
      // 16c: lload 3
      // 16d: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: getstatic a/QZ.S La/QZ;
      // 176: areturn
      // 177: ldc2_w -8920868876166994374
      // 17a: lload 3
      // 17b: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: aload 5
      // 183: invokevirtual a/e_.jB ()La/FO;
      // 186: instanceof a/NU
      // 189: aload 10
      // 18b: ifnonnull 1d6
      // 18e: ifeq 1ac
      // 191: goto 19e
      // 194: ldc2_w -8920868876166994374
      // 197: lload 3
      // 198: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: getstatic a/QZ.I La/QZ;
      // 1a1: areturn
      // 1a2: ldc2_w -8920868876166994374
      // 1a5: lload 3
      // 1a6: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: athrow
      // 1ac: aload 0
      // 1ad: getfield a/aV.g La/l3;
      // 1b0: aload 5
      // 1b2: invokevirtual a/e_.jB ()La/FO;
      // 1b5: lload 6
      // 1b7: dconst_0
      // 1b8: bipush 3
      // 1b9: anewarray 4
      // 1bc: dup_x2
      // 1bd: dup_x2
      // 1be: pop
      // 1bf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c2: bipush 2
      // 1c3: swap
      // 1c4: aastore
      // 1c5: dup_x2
      // 1c6: dup_x2
      // 1c7: pop
      // 1c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cb: bipush 1
      // 1cc: swap
      // 1cd: aastore
      // 1ce: dup_x1
      // 1cf: swap
      // 1d0: bipush 0
      // 1d1: swap
      // 1d2: aastore
      // 1d3: invokevirtual a/l3.U ([Ljava/lang/Object;)Z
      // 1d6: ifeq 1e9
      // 1d9: getstatic a/QZ.N La/QZ;
      // 1dc: goto 1ec
      // 1df: ldc2_w -8920868876166994374
      // 1e2: lload 3
      // 1e3: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: athrow
      // 1e9: getstatic a/QZ.S La/QZ;
      // 1ec: areturn
      // try (36 -> 41): 42 a/Pl
      // try (49 -> 56): 57 a/Pl
      // try (52 -> 64): 65 a/Pl
      // try (61 -> 77): 78 a/Pl
      // try (69 -> 91): 92 a/Pl
      // try (82 -> 97): 98 a/Pl
      // try (96 -> 104): 104 a/Pl
      // try (108 -> 142): 143 a/Pl
      // try (147 -> 150): 150 a/Pl
      // try (172 -> 179): 180 a/Pl
      // try (178 -> 186): 186 a/Pl
      // try (193 -> 196): 197 a/Pl
      // try (195 -> 203): 203 a/Pl
      // try (235 -> 238): 238 a/Pl
   }

   private by E(Object[] var1) {
      double var9 = (Double)var1[4];
      double var15 = (Double)var1[7];
      double var5 = (Double)var1[2];
      double var13 = (Double)var1[6];
      double var3 = (Double)var1[1];
      double var11 = (Double)var1[5];
      double var7 = (Double)var1[3];
      double var17 = Math.max(var7 - var3, 1.0E-9);
      double var19 = Math.max(var9 - var5, 1.0E-9);
      double var21 = (var3 + var7) * 0.5;
      double var23 = (var5 + var9) * 0.5;
      this.C
         .j(1.0, 0.0, var21 + var13, 0.0, 1.0, var23 + var15)
         .s(Math.max(var17 + var11 * 2.0, 0.0) / var17, 0.0, 0.0, 0.0, Math.max(var19 + var11 * 2.0, 0.0) / var19, 0.0)
         .s(1.0, 0.0, -var21, 0.0, 1.0, -var23);
      return this.f.i((Gz)var1[0]).H(this.C);
   }

   private static double P(Object[] param0) {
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
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/Vz
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/aV.a J
      // 17: lload 1
      // 18: lxor
      // 19: lstore 1
      // 1a: ldc2_w 6216580829379745948
      // 1d: lload 1
      // 1e: invokedynamic s (JJ)[Ljava/lang/String; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: aload 4
      // 25: invokevirtual a/Vz.Cb ()D
      // 28: dstore 6
      // 2a: astore 5
      // 2c: dload 6
      // 2e: aload 5
      // 30: ifnonnull 54
      // 33: dconst_0
      // 34: dcmpl
      // 35: iflt 55
      // 38: goto 45
      // 3b: ldc2_w 6216606717135074381
      // 3e: lload 1
      // 3f: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: dload 6
      // 47: goto 54
      // 4a: ldc2_w 6216606717135074381
      // 4d: lload 1
      // 4e: invokedynamic s (Ljava/lang/Object;JJ)La/Pl; bsm=a/aV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: dreturn
      // 55: aload 0
      // 56: bipush 2
      // 57: aaload
      // 58: checkcast a/FO
      // 5b: invokeinterface a/FO.l ()La/ls; 1
      // 60: astore 8
      // 62: dload 6
      // 64: aload 8
      // 66: invokevirtual a/ls.Y ()D
      // 69: aload 8
      // 6b: invokevirtual a/ls.U ()D
      // 6e: invokestatic java/lang/Math.min (DD)D
      // 71: dneg
      // 72: ldc2_w 0.5
      // 75: dmul
      // 76: invokestatic java/lang/Math.max (DD)D
      // 79: dreturn
      // try (24 -> 30): 31 a/Pl
      // try (27 -> 36): 37 a/Pl
   }

   public static void X(String[] var0) {
      U = var0;
   }

   public static String[] j() {
      return U;
   }

   static {
      long var5 = a ^ 44608687202440L;
      a();
      if (a<"s">(749470163149882559L, var5) != null) {
         a<"s">(new String[3], 749111220367001381L, var5);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 2477353759289277563L;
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
      long var7 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var10001 = -1;
      b = var7;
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

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 61;
         case 1 -> 28;
         case 2 -> 23;
         case 3 -> 60;
         case 4 -> 2;
         case 5 -> 14;
         case 6 -> 63;
         case 7 -> 24;
         case 8 -> 26;
         case 9 -> 7;
         case 10 -> 34;
         case 11 -> 59;
         case 12 -> 21;
         case 13 -> 55;
         case 14 -> 52;
         case 15 -> 58;
         case 16 -> 17;
         case 17 -> 3;
         case 18 -> 20;
         case 19 -> 9;
         case 20 -> 57;
         case 21 -> 19;
         case 22 -> 50;
         case 23 -> 44;
         case 24 -> 0;
         case 25 -> 6;
         case 26 -> 38;
         case 27 -> 1;
         case 28 -> 31;
         case 29 -> 41;
         case 30 -> 18;
         case 31 -> 37;
         case 32 -> 45;
         case 33 -> 62;
         case 34 -> 16;
         case 35 -> 8;
         case 36 -> 46;
         case 37 -> 47;
         case 38 -> 10;
         case 39 -> 35;
         case 40 -> 42;
         case 41 -> 15;
         case 42 -> 56;
         case 43 -> 32;
         case 44 -> 25;
         case 45 -> 43;
         case 46 -> 51;
         case 47 -> 12;
         case 48 -> 49;
         case 49 -> 22;
         case 50 -> 33;
         case 51 -> 36;
         case 52 -> 48;
         case 53 -> 4;
         case 54 -> 13;
         case 55 -> 54;
         case 56 -> 39;
         case 57 -> 29;
         case 58 -> 30;
         case 59 -> 40;
         case 60 -> 5;
         case 61 -> 27;
         case 62 -> 11;
         default -> 53;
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
      d[0] = "]w\u0016g";
      d[1] = "\u000e\u0017>]";
      d[2] = "\u0011\u000f%|]^d/.sL\u0011\u00197=tEXq";
      d[3] = "\u00141E~8\u000ea\u0011Nq)A\u001c\t]v \bt";
      d[4] = void.class;
      e[4] = "java/lang/Void";
      d[5] = "tx:Yvn\u007fw+\u0016\u0017`t|/L";
      d[6] = "\u0016 kall\u001dma\u0001wSHcq~&)Aao1\u001ejN r9dcL>=\u0001";
      d[7] = "d4*{hzoy \u001bxE9!)+ezi$& \u001a";
      d[8] = "BOTv\u001a?I\u0002^\u00168\u0000\u001fZW&\u0017?O_X-h:U\\\t/XcWBW\u0016";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, aV.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(406731481283489L, 0L);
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
      Object var5 = d[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(406731481283489L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(406731481283489L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 232 && var8 != 'v' && var8 != 'k' && var8 != 245) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 's') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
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
         throw new RuntimeException("a/aV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
