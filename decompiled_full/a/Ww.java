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
import org.jspecify.annotations.Nullable;

public enum Ww {
   private static final long a = odd.Bp(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[13];
   private static final String[] g = new String[13];

   public static void P(RE param0, CNw param1, @Nullable Hs param2, ls param3, Gz param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Ww.a J
      // 003: ldc2_w 139028114588204
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 27502399645025
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 120787972161599
      // 016: lxor
      // 017: lstore 9
      // 019: pop2
      // 01a: ldc2_w 5814225533661873526
      // 01d: lload 5
      // 01f: invokedynamic ë (JJ)Ljava/lang/String; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: sipush 20369
      // 028: ldc2_w 883572607271389320
      // 02b: lload 5
      // 02d: lxor
      // 02e: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: aload 1
      // 034: invokestatic a/w8.q (La/CNw;)La/w8;
      // 037: invokevirtual a/w8.S ()I
      // 03a: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 03d: pop
      // 03e: astore 11
      // 040: aload 0
      // 041: aload 11
      // 043: ifnonnull 102
      // 046: sipush 22152
      // 049: ldc2_w 3334665080823402901
      // 04c: lload 5
      // 04e: lxor
      // 04f: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: aload 1
      // 055: invokevirtual a/CNw.I ()D
      // 058: d2f
      // 059: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 05c: pop
      // 05d: aload 1
      // 05e: invokevirtual a/CNw.x ()La/ac;
      // 061: getstatic a/ac.x La/ac;
      // 064: if_acmpne 0ec
      // 067: goto 075
      // 06a: ldc2_w 5814400983189346337
      // 06d: lload 5
      // 06f: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: aload 0
      // 076: sipush 27029
      // 079: ldc2_w 2133564203349307018
      // 07c: lload 5
      // 07e: lxor
      // 07f: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: aload 1
      // 085: bipush 0
      // 086: bipush 4
      // 087: anewarray 122
      // 08a: dup_x1
      // 08b: swap
      // 08c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08f: bipush 3
      // 090: swap
      // 091: aastore
      // 092: dup_x1
      // 093: swap
      // 094: bipush 2
      // 095: swap
      // 096: aastore
      // 097: dup_x1
      // 098: swap
      // 099: bipush 1
      // 09a: swap
      // 09b: aastore
      // 09c: dup_x1
      // 09d: swap
      // 09e: bipush 0
      // 09f: swap
      // 0a0: aastore
      // 0a1: invokestatic a/Ww.N ([Ljava/lang/Object;)V
      // 0a4: aload 11
      // 0a6: ifnull 103
      // 0a9: goto 0b7
      // 0ac: ldc2_w 5814400983189346337
      // 0af: lload 5
      // 0b1: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: ldc2_w 5814158482815540090
      // 0ba: lload 5
      // 0bc: invokedynamic ë (JJ)Z bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ifeq 0e1
      // 0c4: goto 0d2
      // 0c7: ldc2_w 5814400983189346337
      // 0ca: lload 5
      // 0cc: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: bipush 0
      // 0d3: goto 0e2
      // 0d6: ldc2_w 5814400983189346337
      // 0d9: lload 5
      // 0db: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: bipush 1
      // 0e2: ldc2_w 5814356674192833328
      // 0e5: lload 5
      // 0e7: invokedynamic ë (ZJJ)V bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: aload 0
      // 0ed: sipush 27029
      // 0f0: ldc2_w 2133564203349307018
      // 0f3: lload 5
      // 0f5: lxor
      // 0f6: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: fconst_1
      // 0fc: fconst_1
      // 0fd: fconst_1
      // 0fe: fconst_1
      // 0ff: invokevirtual a/RE.S (Ljava/lang/String;FFFF)La/RE;
      // 102: pop
      // 103: aload 0
      // 104: sipush 15465
      // 107: ldc2_w 4278146535355562865
      // 10a: lload 5
      // 10c: lxor
      // 10d: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: aload 3
      // 113: invokevirtual a/ls.Y ()D
      // 116: d2f
      // 117: aload 3
      // 118: invokevirtual a/ls.U ()D
      // 11b: d2f
      // 11c: invokevirtual a/RE.l (Ljava/lang/String;FF)La/RE;
      // 11f: pop
      // 120: aload 0
      // 121: sipush 25445
      // 124: ldc2_w 8821806861798859892
      // 127: lload 5
      // 129: lxor
      // 12a: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: aload 4
      // 131: invokevirtual a/RE.C (Ljava/lang/String;La/CNk;)La/RE;
      // 134: pop
      // 135: aload 0
      // 136: sipush 11428
      // 139: ldc2_w 1735248075412024243
      // 13c: lload 5
      // 13e: lxor
      // 13f: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: bipush 0
      // 145: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 148: pop
      // 149: aload 0
      // 14a: aload 1
      // 14b: invokestatic a/Ww.x (La/RE;La/CNw;)V
      // 14e: aload 0
      // 14f: lload 7
      // 151: aload 2
      // 152: bipush 3
      // 153: anewarray 122
      // 156: dup_x1
      // 157: swap
      // 158: bipush 2
      // 159: swap
      // 15a: aastore
      // 15b: dup_x2
      // 15c: dup_x2
      // 15d: pop
      // 15e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 161: bipush 1
      // 162: swap
      // 163: aastore
      // 164: dup_x1
      // 165: swap
      // 166: bipush 0
      // 167: swap
      // 168: aastore
      // 169: invokestatic a/Ww.I ([Ljava/lang/Object;)V
      // 16c: aload 0
      // 16d: aload 1
      // 16e: lload 9
      // 170: bipush 3
      // 171: anewarray 122
      // 174: dup_x2
      // 175: dup_x2
      // 176: pop
      // 177: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17a: bipush 2
      // 17b: swap
      // 17c: aastore
      // 17d: dup_x1
      // 17e: swap
      // 17f: bipush 1
      // 180: swap
      // 181: aastore
      // 182: dup_x1
      // 183: swap
      // 184: bipush 0
      // 185: swap
      // 186: aastore
      // 187: invokestatic a/Ww.f ([Ljava/lang/Object;)V
      // 18a: return
      // try (29 -> 46): 47 java/lang/IllegalArgumentException
      // try (32 -> 85): 86 java/lang/IllegalArgumentException
      // try (51 -> 94): 95 java/lang/IllegalArgumentException
      // try (90 -> 101): 101 java/lang/IllegalArgumentException
   }

   public static void x(RE param0, CNw param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ww.a J
      // 03: ldc2_w 101255316517913
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2775736019618788163
      // 0b: lload 2
      // 0c: invokedynamic ë (JJ)Ljava/lang/String; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 55
      // 19: sipush 25824
      // 1c: ldc2_w 3059664256448107973
      // 1f: lload 2
      // 20: lxor
      // 21: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: getstatic a/G5.N La/G5;
      // 29: invokevirtual a/G5.e ()I
      // 2c: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 2f: pop
      // 30: aload 1
      // 31: invokevirtual a/CNw.x ()La/ac;
      // 34: getstatic a/ac.x La/ac;
      // 37: if_acmpeq 59
      // 3a: goto 47
      // 3d: ldc2_w 2775840826069134868
      // 40: lload 2
      // 41: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 0
      // 48: goto 55
      // 4b: ldc2_w 2775840826069134868
      // 4e: lload 2
      // 4f: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 1
      // 56: invokestatic a/Ww.L (La/RE;La/CNw;)V
      // 59: return
      // try (8 -> 24): 25 java/lang/IllegalArgumentException
      // try (11 -> 30): 31 java/lang/IllegalArgumentException
   }

   public static void L(RE param0, CNw param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ww.a J
      // 03: ldc2_w 17918251481138
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 29349434545437
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 60119083742427
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w -6147930911648383128
      // 1b: lload 2
      // 1c: invokedynamic ë (JJ)Ljava/lang/String; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: astore 8
      // 23: getstatic a/co.I [I
      // 26: aload 1
      // 27: invokevirtual a/CNw.x ()La/ac;
      // 2a: invokevirtual a/ac.ordinal ()I
      // 2d: iaload
      // 2e: tableswitch 149 1 3 26 74 122
      // 48: aload 0
      // 49: aload 1
      // 4a: lload 4
      // 4c: bipush 3
      // 4d: anewarray 122
      // 50: dup_x2
      // 51: dup_x2
      // 52: pop
      // 53: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 56: bipush 2
      // 57: swap
      // 58: aastore
      // 59: dup_x1
      // 5a: swap
      // 5b: bipush 1
      // 5c: swap
      // 5d: aastore
      // 5e: dup_x1
      // 5f: swap
      // 60: bipush 0
      // 61: swap
      // 62: aastore
      // 63: invokestatic a/Ww.l ([Ljava/lang/Object;)V
      // 66: aload 8
      // 68: ifnull c3
      // 6b: goto 78
      // 6e: ldc2_w -6147825969101069761
      // 71: lload 2
      // 72: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 0
      // 79: lload 6
      // 7b: aload 1
      // 7c: bipush 3
      // 7d: anewarray 122
      // 80: dup_x1
      // 81: swap
      // 82: bipush 2
      // 83: swap
      // 84: aastore
      // 85: dup_x2
      // 86: dup_x2
      // 87: pop
      // 88: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8b: bipush 1
      // 8c: swap
      // 8d: aastore
      // 8e: dup_x1
      // 8f: swap
      // 90: bipush 0
      // 91: swap
      // 92: aastore
      // 93: invokestatic a/Ww.h ([Ljava/lang/Object;)V
      // 96: aload 8
      // 98: ifnull c3
      // 9b: goto a8
      // 9e: ldc2_w -6147825969101069761
      // a1: lload 2
      // a2: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: new java/lang/IllegalArgumentException
      // ab: dup
      // ac: aload 1
      // ad: invokevirtual a/CNw.x ()La/ac;
      // b0: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // b3: pop
      // b4: aconst_null
      // b5: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // b8: athrow
      // b9: ldc2_w -6147825969101069761
      // bc: lload 2
      // bd: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: athrow
      // c3: return
      // try (18 -> 49): 50 java/lang/IllegalArgumentException
      // try (24 -> 79): 80 java/lang/IllegalArgumentException
      // try (54 -> 93): 93 java/lang/IllegalArgumentException
   }

   private static void l(Object[] var0) {
      long var2 = (Long)var0[2];
      CNw var4 = (CNw)var0[1];
      RE var1 = (RE)var0[0];
      var2 = a ^ var2;
      var1.N(a<"b">(25824, 3059697358075649645L ^ var2), G5.l.e());
      N(new Object[]{var1, a<"b">(1490, 1173944658611027780L ^ var2), var4, 0});
      N(new Object[]{var1, a<"b">(17998, 8486091217115577541L ^ var2), var4, 3});
      N(new Object[]{var1, a<"b">(28867, 8504515070126901836L ^ var2), var4, 1});
      N(new Object[]{var1, a<"b">(11503, 5431934232669165182L ^ var2), var4, 2});
      var1.O(a<"b">(28487, 2672598018104415689L ^ var2), 0.0F);
      var1.N(a<"b">(14787, 3661731480724079450L ^ var2), 0);
      var1.N(a<"b">(31437, 2446987223161192524L ^ var2), 0);
      var1.C(a<"b">(10098, 876585554009857510L ^ var2), Gz.G);
   }

   public static void z(RE param0, CNw param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ww.a J
      // 03: ldc2_w 24895344279085
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1391278551962437257
      // 0b: lload 2
      // 0c: invokedynamic ë (JJ)Ljava/lang/String; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 1
      // 12: invokevirtual a/CNw.O ()La/pD;
      // 15: instanceof a/MU
      // 18: istore 5
      // 1a: astore 4
      // 1c: aload 0
      // 1d: sipush 24649
      // 20: ldc2_w 1939405310317321042
      // 23: lload 2
      // 24: lxor
      // 25: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: iload 5
      // 2c: aload 4
      // 2e: ifnonnull 42
      // 31: ifeq 45
      // 34: goto 41
      // 37: ldc2_w -1391174451463560160
      // 3a: lload 2
      // 3b: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: bipush 1
      // 42: goto 46
      // 45: bipush 0
      // 46: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 49: aload 4
      // 4b: ifnonnull 6f
      // 4e: pop
      // 4f: iload 5
      // 51: ifeq 73
      // 54: goto 61
      // 57: ldc2_w -1391174451463560160
      // 5a: lload 2
      // 5b: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 0
      // 62: goto 6f
      // 65: ldc2_w -1391174451463560160
      // 68: lload 2
      // 69: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 1
      // 70: invokestatic a/Ww.c (La/RE;La/CNw;)V
      // 73: return
      // try (12 -> 22): 23 java/lang/IllegalArgumentException
      // try (30 -> 36): 37 java/lang/IllegalArgumentException
      // try (33 -> 42): 43 java/lang/IllegalArgumentException
   }

   public static void c(RE var0, CNw var1) {
      long var2 = a ^ 109498632387596L;
      String var10000 = b<"ë">(3355281460047674198L, var2);
      var0.N(a<"b">(25824, 3059672509566066128L ^ var2), G5.H(var1.g()).e());
      var0.O(a<"b">(28487, 2672570657031362164L ^ var2), 0.0F);
      var0.N(a<"b">(14787, 3661721196410880231L ^ var2), 1);
      var0.N(a<"b">(31437, 2446976925995566065L ^ var2), var1.y());
      var0.C(a<"b">(10098, 876610436869742171L ^ var2), var1.H());
      int var5 = 0;
      String var4 = var10000;

      while (var5 < var1.y()) {
         var0.Z(a<"b">(26312, 327290088786468860L ^ var2), var5, (float)var1.T(var5), (float)var1.K(var5), (float)var1.m(var5), (float)var1.F(var5));
         var0.K(a<"b">(23744, 9012491067028612586L ^ var2), var5, (float)var1.P(var5));
         var5++;
         if (var4 != null) {
            break;
         }
      }

      try {
         if (!b<"ë">(3355207773489931610L, var2)) {
            b<"ë">("Yb6xs", 3355515069076286076L, var2);
         }
      } catch (IllegalArgumentException var6) {
         throw b<"ë">(var6, 3355457733143471617L, var2);
      }
   }

   private static void h(Object[] var0) {
      RE var2 = (RE)var0[0];
      CNw var1 = (CNw)var0[2];
      long var3 = (Long)var0[1];
      var3 = a ^ var3;
      c(var2, var1);
      int var5 = var1.y() - 1;
      N(new Object[]{var2, a<"b">(1490, 1173922651698470530L ^ var3), var1, 0});
      N(new Object[]{var2, a<"b">(17998, 8486060553696173315L ^ var3), var1, 0});
      N(new Object[]{var2, a<"b">(28867, 8504545940774939530L ^ var3), var1, var5});
      N(new Object[]{var2, a<"b">(11503, 5431965103320217528L ^ var3), var1, var5});
   }

   private static void I(Object[] param0) {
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
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast a/Hs
      // 011: astore 4
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast a/RE
      // 019: astore 1
      // 01a: pop
      // 01b: getstatic a/Ww.a J
      // 01e: lload 2
      // 01f: lxor
      // 020: lstore 2
      // 021: ldc2_w -6390838388502564215
      // 024: lload 2
      // 025: invokedynamic ë (JJ)Ljava/lang/String; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: astore 5
      // 02c: aload 4
      // 02e: aload 5
      // 030: ifnonnull 055
      // 033: ifnonnull 053
      // 036: goto 043
      // 039: ldc2_w -6390731107857518626
      // 03c: lload 2
      // 03d: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: getstatic a/Gz.G La/Gz;
      // 046: goto 058
      // 049: ldc2_w -6390731107857518626
      // 04c: lload 2
      // 04d: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: aload 4
      // 055: invokevirtual a/Hs.qM ()La/Gz;
      // 058: astore 6
      // 05a: aload 1
      // 05b: sipush 6735
      // 05e: ldc2_w 4592900903581379263
      // 061: lload 2
      // 062: lxor
      // 063: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: aload 6
      // 06a: invokevirtual a/RE.C (Ljava/lang/String;La/CNk;)La/RE;
      // 06d: pop
      // 06e: aload 1
      // 06f: sipush 31427
      // 072: ldc2_w 7546659609071290930
      // 075: lload 2
      // 076: lxor
      // 077: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: aload 4
      // 07e: aload 5
      // 080: ifnonnull 0a3
      // 083: ifnonnull 0a1
      // 086: goto 093
      // 089: ldc2_w -6390731107857518626
      // 08c: lload 2
      // 08d: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: fconst_1
      // 094: goto 0aa
      // 097: ldc2_w -6390731107857518626
      // 09a: lload 2
      // 09b: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: aload 4
      // 0a3: invokevirtual a/Hs.E8 ()La/pL;
      // 0a6: invokevirtual a/pL.v5 ()D
      // 0a9: d2f
      // 0aa: aload 4
      // 0ac: aload 5
      // 0ae: ifnonnull 0d1
      // 0b1: ifnonnull 0cf
      // 0b4: goto 0c1
      // 0b7: ldc2_w -6390731107857518626
      // 0ba: lload 2
      // 0bb: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: fconst_1
      // 0c2: goto 0d8
      // 0c5: ldc2_w -6390731107857518626
      // 0c8: lload 2
      // 0c9: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 4
      // 0d1: invokevirtual a/Hs.E8 ()La/pL;
      // 0d4: invokevirtual a/pL.vD ()D
      // 0d7: d2f
      // 0d8: invokevirtual a/RE.l (Ljava/lang/String;FF)La/RE;
      // 0db: pop
      // 0dc: aload 1
      // 0dd: sipush 16969
      // 0e0: ldc2_w 2343682830266282664
      // 0e3: lload 2
      // 0e4: lxor
      // 0e5: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: aload 4
      // 0ec: lconst_1
      // 0ed: lload 2
      // 0ee: lcmp
      // 0ef: ifgt 109
      // 0f2: aload 5
      // 0f4: ifnonnull 109
      // 0f7: ifnull 125
      // 0fa: goto 107
      // 0fd: ldc2_w -6390731107857518626
      // 100: lload 2
      // 101: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: athrow
      // 107: aload 4
      // 109: invokevirtual a/Hs.vq ()Z
      // 10c: aload 5
      // 10e: ifnonnull 122
      // 111: ifeq 125
      // 114: goto 121
      // 117: ldc2_w -6390731107857518626
      // 11a: lload 2
      // 11b: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: bipush 1
      // 122: goto 126
      // 125: bipush 0
      // 126: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 129: pop
      // 12a: aload 1
      // 12b: sipush 5743
      // 12e: ldc2_w 3151188672725411480
      // 131: lload 2
      // 132: lxor
      // 133: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: aload 4
      // 13a: lload 2
      // 13b: lconst_1
      // 13c: lcmp
      // 13d: ifle 157
      // 140: aload 5
      // 142: ifnonnull 157
      // 145: ifnull 173
      // 148: goto 155
      // 14b: ldc2_w -6390731107857518626
      // 14e: lload 2
      // 14f: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: aload 4
      // 157: invokevirtual a/Hs.vS ()Z
      // 15a: aload 5
      // 15c: ifnonnull 170
      // 15f: ifeq 173
      // 162: goto 16f
      // 165: ldc2_w -6390731107857518626
      // 168: lload 2
      // 169: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: bipush 1
      // 170: goto 174
      // 173: bipush 0
      // 174: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 177: pop
      // 178: aload 1
      // 179: sipush 20016
      // 17c: ldc2_w 871087999012912852
      // 17f: lload 2
      // 180: lxor
      // 181: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: aload 4
      // 188: aload 5
      // 18a: ifnonnull 1ad
      // 18d: ifnonnull 1ab
      // 190: goto 19d
      // 193: ldc2_w -6390731107857518626
      // 196: lload 2
      // 197: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: bipush 0
      // 19e: goto 1b0
      // 1a1: ldc2_w -6390731107857518626
      // 1a4: lload 2
      // 1a5: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: athrow
      // 1ab: aload 4
      // 1ad: invokevirtual a/Hs.gb ()I
      // 1b0: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 1b3: pop
      // 1b4: return
      // try (26 -> 30): 31 java/lang/IllegalArgumentException
      // try (29 -> 37): 37 java/lang/IllegalArgumentException
      // try (44 -> 63): 64 java/lang/IllegalArgumentException
      // try (62 -> 70): 70 java/lang/IllegalArgumentException
      // try (78 -> 82): 83 java/lang/IllegalArgumentException
      // try (81 -> 89): 89 java/lang/IllegalArgumentException
      // try (97 -> 113): 114 java/lang/IllegalArgumentException
      // try (119 -> 123): 124 java/lang/IllegalArgumentException
      // try (131 -> 147): 148 java/lang/IllegalArgumentException
      // try (153 -> 157): 158 java/lang/IllegalArgumentException
      // try (165 -> 177): 178 java/lang/IllegalArgumentException
      // try (176 -> 184): 184 java/lang/IllegalArgumentException
   }

   private static void f(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast a/RE
      // 007: astore 4
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/Ww.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: ldc2_w -4462686246611609641
      // 01d: lload 2
      // 01e: invokedynamic ë (JJ)Ljava/lang/String; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: aload 0
      // 024: bipush 1
      // 025: aaload
      // 026: checkcast a/CNw
      // 029: invokevirtual a/CNw.O ()La/pD;
      // 02c: dup
      // 02d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 030: pop
      // 031: astore 7
      // 033: astore 5
      // 035: bipush 0
      // 036: istore 8
      // 038: aload 7
      // 03a: iload 8
      // 03c: invokedynamic typeSwitch (La/pD;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/CPb, a/DT, a/RO, a/N, a/C3, a/ny ]
      // 041: tableswitch 39 0 5 49 64 79 94 94 94
      // 068: new java/lang/MatchException
      // 06b: dup
      // 06c: aconst_null
      // 06d: aconst_null
      // 06e: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 071: athrow
      // 072: aload 7
      // 074: checkcast a/CPb
      // 077: astore 9
      // 079: aload 9
      // 07b: invokevirtual a/CPb.ha ()La/T3;
      // 07e: goto 124
      // 081: aload 7
      // 083: checkcast a/DT
      // 086: astore 10
      // 088: aload 10
      // 08a: invokevirtual a/DT.Ez ()La/T3;
      // 08d: goto 124
      // 090: aload 7
      // 092: checkcast a/RO
      // 095: astore 11
      // 097: aload 11
      // 099: invokevirtual a/RO.YU ()La/T3;
      // 09c: goto 124
      // 09f: aload 7
      // 0a1: lconst_1
      // 0a2: lload 2
      // 0a3: lcmp
      // 0a4: ifgt 0ce
      // 0a7: aload 5
      // 0a9: ifnonnull 0ce
      // 0ac: instanceof a/N
      // 0af: ifeq 0cc
      // 0b2: goto 0bf
      // 0b5: ldc2_w -4462509559286379904
      // 0b8: lload 2
      // 0b9: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: goto 11e
      // 0c2: ldc2_w -4462509559286379904
      // 0c5: lload 2
      // 0c6: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: aload 7
      // 0ce: aload 5
      // 0d0: ifnonnull 0f5
      // 0d3: instanceof a/C3
      // 0d6: ifeq 0f3
      // 0d9: goto 0e6
      // 0dc: ldc2_w -4462509559286379904
      // 0df: lload 2
      // 0e0: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: goto 11e
      // 0e9: ldc2_w -4462509559286379904
      // 0ec: lload 2
      // 0ed: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: aload 7
      // 0f5: instanceof a/ny
      // 0f8: aload 5
      // 0fa: ifnonnull 117
      // 0fd: ifeq 113
      // 100: goto 10d
      // 103: ldc2_w -4462509559286379904
      // 106: lload 2
      // 107: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: lconst_1
      // 10e: lload 2
      // 10f: lcmp
      // 110: ifle 11e
      // 113: getstatic a/Ww.e J
      // 116: l2i
      // 117: istore 8
      // 119: aload 5
      // 11b: ifnull 038
      // 11e: getstatic a/T3.q La/T3;
      // 121: goto 124
      // 124: astore 6
      // 126: aload 4
      // 128: sipush 27662
      // 12b: ldc2_w 1139458478589835682
      // 12e: lload 2
      // 12f: lxor
      // 130: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: aload 6
      // 137: getstatic a/T3.q La/T3;
      // 13a: invokevirtual a/T3.equals (Ljava/lang/Object;)Z
      // 13d: aload 5
      // 13f: ifnonnull 153
      // 142: ifeq 156
      // 145: goto 152
      // 148: ldc2_w -4462509559286379904
      // 14b: lload 2
      // 14c: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/Ww.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: bipush 0
      // 153: goto 157
      // 156: bipush 1
      // 157: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 15a: pop
      // 15b: aload 4
      // 15d: sipush 5546
      // 160: ldc2_w 7689039544655970334
      // 163: lload 2
      // 164: lxor
      // 165: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: aload 6
      // 16c: invokevirtual a/T3.SA ()D
      // 16f: d2f
      // 170: aload 6
      // 172: invokevirtual a/T3.S2 ()D
      // 175: d2f
      // 176: aload 6
      // 178: invokevirtual a/T3.Sd ()D
      // 17b: d2f
      // 17c: aload 6
      // 17e: invokevirtual a/T3.Sa ()D
      // 181: d2f
      // 182: invokevirtual a/RE.S (Ljava/lang/String;FFFF)La/RE;
      // 185: pop
      // 186: aload 4
      // 188: sipush 2768
      // 18b: ldc2_w 9161194603765047156
      // 18e: lload 2
      // 18f: lxor
      // 190: invokedynamic b (IJ)Ljava/lang/String; bsm=a/Ww.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: aload 6
      // 197: invokevirtual a/T3.Se ()D
      // 19a: d2f
      // 19b: aload 6
      // 19d: invokevirtual a/T3.Sw ()D
      // 1a0: d2f
      // 1a1: aload 6
      // 1a3: invokevirtual a/T3.S0 ()D
      // 1a6: d2f
      // 1a7: invokevirtual a/RE.y (Ljava/lang/String;FFF)La/RE;
      // 1aa: pop
      // 1ab: return
      // try (60 -> 69): 70 java/lang/IllegalArgumentException
      // try (67 -> 75): 75 java/lang/IllegalArgumentException
      // try (80 -> 84): 85 java/lang/IllegalArgumentException
      // try (82 -> 90): 90 java/lang/IllegalArgumentException
      // try (95 -> 99): 100 java/lang/IllegalArgumentException
      // try (116 -> 128): 129 java/lang/IllegalArgumentException
   }

   private static void N(Object[] var0) {
      int var2 = (Integer)var0[3];
      CNw var1 = (CNw)var0[2];
      ((RE)var0[0]).S((String)var0[1], (float)var1.T(var2), (float)var1.K(var2), (float)var1.m(var2), (float)var1.F(var2));
   }

   static {
      a();
      long var5 = a ^ 25844496231095L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[26];
      int var12 = 0;
      String var11 = "\u0088êl>/[à\u0083\u009dæÞ%öü_0\u0012'j%£G\u0017½\u0001í\u0012JÂ¾\u0012\u0001 %Ä\u0011Ð%è¦¤¨o©\u0005R¼ê¨\båîì\u0000ÆºLø\u0091}\u0013\u0017\níÌ(ÿÿ(\u0081\u0093\u008do\u0015Ü\u007f8äéL\t\"À @^3ä\u008de\u009bi\u0011î\u0094°É\u007fÎÿA\u0099 \u0088æ\u009e ¨\u0019\u0096¡\u008e\u0093w\u0004\u0086Q¢!Ùv0þX\u001f³gðÚÆÚë\u000eJEg¦ç\u0006 ý\u0091\u0016\u0084 ¾~rg{Ý§u=Î«z\u0010KaíRÖ\tg¶y\u001aóÛ\u0012a\u0018ÉK°ý°\u0095Sh\u00848Iþpª\u001cÁ#VÛãj·^\f\u0018\u001f]\n\u0000XÒQÓÇEI±ñÏ\u008dQ«Ç:®Ñkÿ¹ 2\u009apó¹\u008bâ\u0002H\b¹ý\u0083`§iø\u0004\u0010y$\u0091\u0006\u008f\u0006@\u0001MÄmË\u0097\u0018v\u0005E\u0000»BÔOL!\u00982\u0003\u0016Æ\u0012Ë\u009cêß4\u008dÂ\u00060f|ã\u001cQg\u0017Ä\u0097Òå\u007f2ø¯\"±Â*ä`5~\u0082U\u0012>Ëv\u000fÂ@%B\u0088\r\u001d´?P/¬Q_\u0005\u0098>£ :F8F¾µt\u008cø0\u0084Z\u0085xÃ\u001e¡C·\u0017è\u00939Ð?\u0087£\u0016ðì2Í(?fõ»\u00824Ðã\u008c\u0087dQps\u0019ÓÃÎÑQÑ÷ \u0005\u0087CµD\u001eoÂ3¯\u0091Ó {©¨t\u0018\u0005ô9\u0084\u0000\u0087&dï\u0000\u0019ã\u001fò¯\u0081á¯}Îy7^µ83\u0084\u0005öûïÞ·\u0013òþ\u0080Ã\u001d*A|\u001dLº5\u0016ûG¾x£dïÉVRø^\u0003G\u000f\u0017\u0018D\u0016¼¸Þ¾n·P§Íåf\u0091\u0080\u0013\u0085 Î\u009dXè73\u009c´\u008c¢¤\u0013Ë\u0006\u0082Ûä5;±\u009b|M¨\u00809t\b\u0093\u008f¿\t ¶÷\tfØ\u0004OJ·~\\\u0011¿1éq\u000f«ä\u0093\u009a÷\f£\u0013¥O³ÂÁ¶Ñ ×\u009f\u0004Í.\u001aIQzG¹2IT\u0001µß¡½\u00adl\u0098\u0095B·$)ò¬¿ÿü\u0018\u0013MÂxY1\u0001\u0016ï\u009c\u0005un\u0015\u0000_¾\u0006¼\r.ÒXP(Á\u0007S½\u001f~Á\u0017\u0093¹\u0097ÞÄ6YÌA\u0015°sÉf\u008d³ãXùü\u0093·ÃØù\u0088ùÄ\u0084ß3Z(\u009f\u0081®ÐÒà\u001e¢«<|´\u0094\u001c!ô`\u0015 ?\b\u0090©Á{b\u001cÕ$74\u0080´:\u001d¢ u\u0089â x\b²À=wÕV{÷Ò©n\u009eº±¦â¦»Ë\u0000< ^=#\u0004)Û×\u000f\u0018\u008c¼ê9»\u001a-\u000b¬\u009d)E]\\\u0083\u001f\u0091pü\u0004ÛX¨j \u000eÔ\u009fJ\u0001\u0000i\u009a;ÑÕ¦E[\u0011o\u0086\u0007ÏØg«.\u001a\u0017\në®ãÖ\u008eÝ\u0010Èi\u0002\u001a+\u0007ÿ\n\u0084é\u00ad9o2±ê";
      int var13 = "\u0088êl>/[à\u0083\u009dæÞ%öü_0\u0012'j%£G\u0017½\u0001í\u0012JÂ¾\u0012\u0001 %Ä\u0011Ð%è¦¤¨o©\u0005R¼ê¨\båîì\u0000ÆºLø\u0091}\u0013\u0017\níÌ(ÿÿ(\u0081\u0093\u008do\u0015Ü\u007f8äéL\t\"À @^3ä\u008de\u009bi\u0011î\u0094°É\u007fÎÿA\u0099 \u0088æ\u009e ¨\u0019\u0096¡\u008e\u0093w\u0004\u0086Q¢!Ùv0þX\u001f³gðÚÆÚë\u000eJEg¦ç\u0006 ý\u0091\u0016\u0084 ¾~rg{Ý§u=Î«z\u0010KaíRÖ\tg¶y\u001aóÛ\u0012a\u0018ÉK°ý°\u0095Sh\u00848Iþpª\u001cÁ#VÛãj·^\f\u0018\u001f]\n\u0000XÒQÓÇEI±ñÏ\u008dQ«Ç:®Ñkÿ¹ 2\u009apó¹\u008bâ\u0002H\b¹ý\u0083`§iø\u0004\u0010y$\u0091\u0006\u008f\u0006@\u0001MÄmË\u0097\u0018v\u0005E\u0000»BÔOL!\u00982\u0003\u0016Æ\u0012Ë\u009cêß4\u008dÂ\u00060f|ã\u001cQg\u0017Ä\u0097Òå\u007f2ø¯\"±Â*ä`5~\u0082U\u0012>Ëv\u000fÂ@%B\u0088\r\u001d´?P/¬Q_\u0005\u0098>£ :F8F¾µt\u008cø0\u0084Z\u0085xÃ\u001e¡C·\u0017è\u00939Ð?\u0087£\u0016ðì2Í(?fõ»\u00824Ðã\u008c\u0087dQps\u0019ÓÃÎÑQÑ÷ \u0005\u0087CµD\u001eoÂ3¯\u0091Ó {©¨t\u0018\u0005ô9\u0084\u0000\u0087&dï\u0000\u0019ã\u001fò¯\u0081á¯}Îy7^µ83\u0084\u0005öûïÞ·\u0013òþ\u0080Ã\u001d*A|\u001dLº5\u0016ûG¾x£dïÉVRø^\u0003G\u000f\u0017\u0018D\u0016¼¸Þ¾n·P§Íåf\u0091\u0080\u0013\u0085 Î\u009dXè73\u009c´\u008c¢¤\u0013Ë\u0006\u0082Ûä5;±\u009b|M¨\u00809t\b\u0093\u008f¿\t ¶÷\tfØ\u0004OJ·~\\\u0011¿1éq\u000f«ä\u0093\u009a÷\f£\u0013¥O³ÂÁ¶Ñ ×\u009f\u0004Í.\u001aIQzG¹2IT\u0001µß¡½\u00adl\u0098\u0095B·$)ò¬¿ÿü\u0018\u0013MÂxY1\u0001\u0016ï\u009c\u0005un\u0015\u0000_¾\u0006¼\r.ÒXP(Á\u0007S½\u001f~Á\u0017\u0093¹\u0097ÞÄ6YÌA\u0015°sÉf\u008d³ãXùü\u0093·ÃØù\u0088ùÄ\u0084ß3Z(\u009f\u0081®ÐÒà\u001e¢«<|´\u0094\u001c!ô`\u0015 ?\b\u0090©Á{b\u001cÕ$74\u0080´:\u001d¢ u\u0089â x\b²À=wÕV{÷Ò©n\u009eº±¦â¦»Ë\u0000< ^=#\u0004)Û×\u000f\u0018\u008c¼ê9»\u001a-\u000b¬\u009d)E]\\\u0083\u001f\u0091pü\u0004ÛX¨j \u000eÔ\u009fJ\u0001\u0000i\u009a;ÑÕ¦E[\u0011o\u0086\u0007ÏØg«.\u001a\u0017\në®ãÖ\u008eÝ\u0010Èi\u0002\u001a+\u0007ÿ\n\u0084é\u00ad9o2±ê"
         .length();
      char var10 = ' ';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 7431102471772724687L;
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
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     e = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "\u009fJ<Ö\u0082\u0089j\u0013¤\t§³ð\u0001\u0093m¨ÖTi5¢IÓ¼¹G©kf\u0097xz\b¢\u0015Ì¨ÖÊ(ïîÀí\u009d\\W-ECóa£Nã\u0092Õ7Iw¹çªN»\u0014fåï¡¯õñnÅê\u0004·FÒ";
                  var13 = "\u009fJ<Ö\u0082\u0089j\u0013¤\t§³ð\u0001\u0093m¨ÖTi5¢IÓ¼¹G©kf\u0097xz\b¢\u0015Ì¨ÖÊ(ïîÀí\u009d\\W-ECóa£Nã\u0092Õ7Iw¹çªN»\u0014fåï¡¯õñnÅê\u0004·FÒ"
                     .length();
                  var10 = '(';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22446;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/Ww", var11);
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
         throw new RuntimeException("a/Ww" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 33;
         case 1 -> 43;
         case 2 -> 21;
         case 3 -> 60;
         case 4 -> 3;
         case 5 -> 7;
         case 6 -> 49;
         case 7 -> 5;
         case 8 -> 1;
         case 9 -> 34;
         case 10 -> 55;
         case 11 -> 53;
         case 12 -> 14;
         case 13 -> 18;
         case 14 -> 63;
         case 15 -> 45;
         case 16 -> 32;
         case 17 -> 51;
         case 18 -> 16;
         case 19 -> 0;
         case 20 -> 50;
         case 21 -> 8;
         case 22 -> 29;
         case 23 -> 15;
         case 24 -> 24;
         case 25 -> 9;
         case 26 -> 40;
         case 27 -> 46;
         case 28 -> 62;
         case 29 -> 47;
         case 30 -> 52;
         case 31 -> 25;
         case 32 -> 58;
         case 33 -> 13;
         case 34 -> 56;
         case 35 -> 42;
         case 36 -> 57;
         case 37 -> 22;
         case 38 -> 6;
         case 39 -> 35;
         case 40 -> 59;
         case 41 -> 30;
         case 42 -> 61;
         case 43 -> 19;
         case 44 -> 48;
         case 45 -> 26;
         case 46 -> 27;
         case 47 -> 31;
         case 48 -> 20;
         case 49 -> 4;
         case 50 -> 28;
         case 51 -> 11;
         case 52 -> 37;
         case 53 -> 39;
         case 54 -> 36;
         case 55 -> 44;
         case 56 -> 54;
         case 57 -> 38;
         case 58 -> 23;
         case 59 -> 2;
         case 60 -> 12;
         case 61 -> 41;
         case 62 -> 10;
         default -> 17;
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
      f[0] = "IO\u0017Y";
      f[1] = "\u0019PMGy)\u0012_\\\b\u00041\u0001XUA";
      f[2] = "\\\u0004?\u0018";
      f[3] = "}V(\u0012fIvY9]\u0001I{R9\u0012$deP+\u001e-Kcr&\u0010-Uc^1\u001d";
      f[4] = void.class;
      g[4] = "java/lang/Void";
      f[5] = "d!Z\u0013";
      f[6] = boolean.class;
      g[6] = "java/lang/Boolean";
      f[7] = "\u0015\u0015uDB\u000f\u001e\u001ad\u000b#\u0001\u0015\u0011`Q";
      f[8] = "iB|G\b.6\u001e}Ed\\R\u001fvT\u0014x/^gP\u001a\u0015";
      f[9] = " ym\t~\r|>ueZ<lfu\u0019pVgt9e";
      f[10] = "^\\l2Ca\u0001\u0000m0/\"e\u0001f!_7\u0018@w%QZ^\u0005q.P(\fVr-/";
      f[11] = "MLJ-\u001f\fD\u0015L8r\u001dt\u0014](\u000e\u0006\u0012T\fm\u0002tNEI+\u0000\u0012\u000e\u0014\f'r";
      f[12] = "\\\u0010J\u00079x\u0000WRk\u0011I\u0010\u000fR\u00177#\u001b\u001d\u001ekoq\r\t_\u0019=\"\u000e\n ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Ww.class.getClassLoader());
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
            var12 = b(511417141856392L, 0L);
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
            var23 = b(511417141856392L, 0L);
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
            var23 = b(511417141856392L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 237 && var8 != 'H' && var8 != 'c' && var8 != 238) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 235) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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
         throw new RuntimeException("a/Ww" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
