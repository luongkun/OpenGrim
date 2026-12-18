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

public class Jw {
   private final Fg E;
   private final CEg g;
   private static final long a = odd.tW(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[70];
   private static final String[] f = new String[70];

   Jw(Fg var1, CEg var2) {
      this.E = var1;
      this.g = var2;
   }

   boolean I(Object[] param1) {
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
      // 004: checkcast a/CJ2
      // 007: astore 7
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast a/fS
      // 00f: astore 8
      // 011: dup
      // 012: bipush 3
      // 013: aaload
      // 014: checkcast java/lang/Long
      // 017: invokevirtual java/lang/Long.longValue ()J
      // 01a: lstore 2
      // 01b: dup
      // 01c: bipush 1
      // 01d: aaload
      // 01e: checkcast java/lang/Integer
      // 021: invokevirtual java/lang/Integer.intValue ()I
      // 024: istore 6
      // 026: dup
      // 027: bipush 4
      // 028: aaload
      // 029: checkcast java/lang/Long
      // 02c: invokevirtual java/lang/Long.longValue ()J
      // 02f: lstore 4
      // 031: pop
      // 032: getstatic a/Jw.a J
      // 035: lload 4
      // 037: lxor
      // 038: lstore 4
      // 03a: lload 4
      // 03c: dup2
      // 03d: ldc2_w 45719236973598
      // 040: lxor
      // 041: lstore 9
      // 043: dup2
      // 044: ldc2_w 136045554060472
      // 047: lxor
      // 048: lstore 11
      // 04a: dup2
      // 04b: ldc2_w 78031130530505
      // 04e: lxor
      // 04f: lstore 13
      // 051: dup2
      // 052: ldc2_w 5461365510155
      // 055: lxor
      // 056: lstore 15
      // 058: pop2
      // 059: ldc2_w 8195310349242093879
      // 05c: lload 4
      // 05e: invokedynamic ¥ (JJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: istore 17
      // 065: aload 8
      // 067: ldc2_w 8193712825524940679
      // 06a: lload 4
      // 06c: invokedynamic R (JJ)La/fS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: if_acmpne 14e
      // 074: iload 6
      // 076: ldc2_w 8195398470426511385
      // 079: lload 4
      // 07b: invokedynamic R (JJ)La/U; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w 8191256250674069804
      // 083: lload 4
      // 085: invokedynamic e (Ljava/lang/Object;JJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: bipush -1
      // 08b: ixor
      // 08c: iand
      // 08d: ifne 14c
      // 090: goto 09e
      // 093: ldc2_w 8193847004542742908
      // 096: lload 4
      // 098: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 0
      // 09f: getfield a/Jw.E La/Fg;
      // 0a2: iload 6
      // 0a4: iload 17
      // 0a6: ifne 0c9
      // 0a9: goto 0b7
      // 0ac: ldc2_w 8193847004542742908
      // 0af: lload 4
      // 0b1: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: ifeq 0cc
      // 0ba: goto 0c8
      // 0bd: ldc2_w 8193847004542742908
      // 0c0: lload 4
      // 0c2: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: bipush 1
      // 0c9: goto 0cd
      // 0cc: bipush 0
      // 0cd: lload 2
      // 0ce: ldc2_w 8195099199075395675
      // 0d1: lload 4
      // 0d3: invokedynamic e (Ljava/lang/Object;ZJJJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: dup
      // 0d9: istore 19
      // 0db: iload 17
      // 0dd: ifne 12f
      // 0e0: ifeq 110
      // 0e3: goto 0f1
      // 0e6: ldc2_w 8193847004542742908
      // 0e9: lload 4
      // 0eb: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: iload 19
      // 0f3: sipush 11665
      // 0f6: ldc2_w 4778026293371357578
      // 0f9: lload 4
      // 0fb: lxor
      // 0fc: invokedynamic k (IJ)I bsm=a/Jw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ixor
      // 102: istore 20
      // 104: iload 17
      // 106: lload 4
      // 108: lconst_0
      // 109: lcmp
      // 10a: iflt 505
      // 10d: ifeq 4f1
      // 110: iload 19
      // 112: sipush 29076
      // 115: ldc2_w 129090297950541196
      // 118: lload 4
      // 11a: lxor
      // 11b: invokedynamic k (IJ)I bsm=a/Jw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ixor
      // 121: goto 12f
      // 124: ldc2_w 8193847004542742908
      // 127: lload 4
      // 129: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: istore 20
      // 131: iload 17
      // 133: lload 4
      // 135: lconst_0
      // 136: lcmp
      // 137: ifle 505
      // 13a: ifeq 4f1
      // 13d: bipush 1
      // 13e: goto 14d
      // 141: ldc2_w 8193847004542742908
      // 144: lload 4
      // 146: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: bipush 0
      // 14d: ireturn
      // 14e: iload 6
      // 150: dup
      // 151: istore 19
      // 153: iload 17
      // 155: ifne 1a9
      // 158: ifeq 18a
      // 15b: goto 169
      // 15e: ldc2_w 8193847004542742908
      // 161: lload 4
      // 163: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: athrow
      // 169: iload 19
      // 16b: sipush 18451
      // 16e: ldc2_w 328763929320532997
      // 171: lload 4
      // 173: lxor
      // 174: invokedynamic k (IJ)I bsm=a/Jw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ixor
      // 17a: istore 20
      // 17c: iload 17
      // 17e: lload 4
      // 180: ldc2_w -4046464309281395217
      // 183: lcmp
      // 184: ifle 505
      // 187: ifeq 4f1
      // 18a: iload 19
      // 18c: sipush 26135
      // 18f: ldc2_w 246800822357393929
      // 192: lload 4
      // 194: lxor
      // 195: invokedynamic k (IJ)I bsm=a/Jw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: ixor
      // 19b: goto 1a9
      // 19e: ldc2_w 8193847004542742908
      // 1a1: lload 4
      // 1a3: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: istore 20
      // 1ab: iload 17
      // 1ad: ldc2_w -4587214867632368282
      // 1b0: lload 4
      // 1b2: lcmp
      // 1b3: ifge 505
      // 1b6: ifeq 4f1
      // 1b9: bipush 0
      // 1ba: ireturn
      // 1bb: ldc2_w 8193847004542742908
      // 1be: lload 4
      // 1c0: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: athrow
      // 1c6: aload 8
      // 1c8: ldc2_w 8194210524446281349
      // 1cb: lload 4
      // 1cd: invokedynamic R (JJ)La/fS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: if_acmpne 286
      // 1d5: aload 0
      // 1d6: getfield a/Jw.g La/CEg;
      // 1d9: ldc2_w 8193577864935364722
      // 1dc: lload 4
      // 1de: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: iload 17
      // 1e5: ifne 208
      // 1e8: goto 1f6
      // 1eb: ldc2_w 8193847004542742908
      // 1ee: lload 4
      // 1f0: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: athrow
      // 1f6: ifeq 209
      // 1f9: goto 207
      // 1fc: ldc2_w 8193847004542742908
      // 1ff: lload 4
      // 201: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: athrow
      // 207: bipush 1
      // 208: ireturn
      // 209: aload 7
      // 20b: iload 17
      // 20d: ifne 223
      // 210: ifnull 226
      // 213: goto 221
      // 216: ldc2_w 8193847004542742908
      // 219: lload 4
      // 21b: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: athrow
      // 221: aload 7
      // 223: goto 234
      // 226: aload 0
      // 227: getfield a/Jw.E La/Fg;
      // 22a: ldc2_w 8194126014073376864
      // 22d: lload 4
      // 22f: invokedynamic e (Ljava/lang/Object;JJ)La/CJ2; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: astore 18
      // 236: aload 18
      // 238: ifnull 284
      // 23b: aload 0
      // 23c: aload 18
      // 23e: lload 15
      // 240: bipush 2
      // 241: anewarray 4
      // 244: dup_x2
      // 245: dup_x2
      // 246: pop
      // 247: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24a: bipush 1
      // 24b: swap
      // 24c: aastore
      // 24d: dup_x1
      // 24e: swap
      // 24f: bipush 0
      // 250: swap
      // 251: aastore
      // 252: ldc2_w 8193352824584754005
      // 255: lload 4
      // 257: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: iload 17
      // 25e: ifne 281
      // 261: goto 26f
      // 264: ldc2_w 8193847004542742908
      // 267: lload 4
      // 269: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: athrow
      // 26f: ifeq 284
      // 272: goto 280
      // 275: ldc2_w 8193847004542742908
      // 278: lload 4
      // 27a: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: athrow
      // 280: bipush 1
      // 281: goto 285
      // 284: bipush 0
      // 285: ireturn
      // 286: aload 7
      // 288: ifnonnull 298
      // 28b: bipush 0
      // 28c: ireturn
      // 28d: ldc2_w 8193847004542742908
      // 290: lload 4
      // 292: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: athrow
      // 298: ldc2_w 8192166154096593575
      // 29b: lload 4
      // 29d: invokedynamic R (JJ)[I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: aload 8
      // 2a4: invokevirtual a/fS.ordinal ()I
      // 2a7: iaload
      // 2a8: iload 17
      // 2aa: ifne 316
      // 2ad: tableswitch 578 1 9 62 62 261 393 393 393 393 446 512
      // 2e0: ldc2_w 8193847004542742908
      // 2e3: lload 4
      // 2e5: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: athrow
      // 2eb: aload 0
      // 2ec: getfield a/Jw.E La/Fg;
      // 2ef: ldc2_w 8194945428238292310
      // 2f2: lload 4
      // 2f4: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: lload 4
      // 2fb: lconst_0
      // 2fc: lcmp
      // 2fd: ifle 35d
      // 300: dup
      // 301: iload 17
      // 303: ifne 358
      // 306: goto 314
      // 309: ldc2_w 8193847004542742908
      // 30c: lload 4
      // 30e: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: athrow
      // 314: istore 19
      // 316: ifne 33a
      // 319: iload 19
      // 31b: sipush 16821
      // 31e: ldc2_w 7622097085792429487
      // 321: lload 4
      // 323: ldc2_w -782417620087946134
      // 326: lload 4
      // 328: lcmp
      // 329: ifge 4fe
      // 32c: lxor
      // 32d: invokedynamic k (IJ)I bsm=a/Jw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 332: ixor
      // 333: istore 20
      // 335: iload 17
      // 337: ifeq 4f1
      // 33a: iload 19
      // 33c: sipush 13119
      // 33f: ldc2_w 924923865905321763
      // 342: lload 4
      // 344: lxor
      // 345: invokedynamic k (IJ)I bsm=a/Jw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: goto 358
      // 34d: ldc2_w 8193847004542742908
      // 350: lload 4
      // 352: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: athrow
      // 358: ixor
      // 359: istore 20
      // 35b: iload 17
      // 35d: ifeq 4f1
      // 360: lload 9
      // 362: aload 7
      // 364: bipush 0
      // 365: bipush 3
      // 366: anewarray 4
      // 369: dup_x1
      // 36a: swap
      // 36b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 36e: bipush 2
      // 36f: swap
      // 370: aastore
      // 371: dup_x1
      // 372: swap
      // 373: bipush 1
      // 374: swap
      // 375: aastore
      // 376: dup_x2
      // 377: dup_x2
      // 378: pop
      // 379: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 37c: bipush 0
      // 37d: swap
      // 37e: aastore
      // 37f: ldc2_w 8193210535821628114
      // 382: lload 4
      // 384: invokedynamic ¥ (Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 389: iload 17
      // 38b: ifne 3af
      // 38e: ifeq 3ae
      // 391: goto 39f
      // 394: ldc2_w 8193847004542742908
      // 397: lload 4
      // 399: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39e: athrow
      // 39f: bipush 1
      // 3a0: goto 4f0
      // 3a3: ldc2_w 8193847004542742908
      // 3a6: lload 4
      // 3a8: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: athrow
      // 3ae: bipush 0
      // 3af: goto 4f0
      // 3b2: aload 0
      // 3b3: getfield a/Jw.E La/Fg;
      // 3b6: ldc2_w 8194945428238292310
      // 3b9: lload 4
      // 3bb: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: iload 17
      // 3c2: ifne 433
      // 3c5: ifne 432
      // 3c8: goto 3d6
      // 3cb: ldc2_w 8193847004542742908
      // 3ce: lload 4
      // 3d0: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d5: athrow
      // 3d6: lload 9
      // 3d8: aload 7
      // 3da: bipush 1
      // 3db: bipush 3
      // 3dc: anewarray 4
      // 3df: dup_x1
      // 3e0: swap
      // 3e1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3e4: bipush 2
      // 3e5: swap
      // 3e6: aastore
      // 3e7: dup_x1
      // 3e8: swap
      // 3e9: bipush 1
      // 3ea: swap
      // 3eb: aastore
      // 3ec: dup_x2
      // 3ed: dup_x2
      // 3ee: pop
      // 3ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f2: bipush 0
      // 3f3: swap
      // 3f4: aastore
      // 3f5: ldc2_w 8193210535821628114
      // 3f8: lload 4
      // 3fa: invokedynamic ¥ (Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ff: iload 17
      // 401: ifne 433
      // 404: goto 412
      // 407: ldc2_w 8193847004542742908
      // 40a: lload 4
      // 40c: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 411: athrow
      // 412: ifeq 432
      // 415: goto 423
      // 418: ldc2_w 8193847004542742908
      // 41b: lload 4
      // 41d: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 422: athrow
      // 423: bipush 1
      // 424: goto 4f0
      // 427: ldc2_w 8193847004542742908
      // 42a: lload 4
      // 42c: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: athrow
      // 432: bipush 0
      // 433: goto 4f0
      // 436: aload 0
      // 437: lload 13
      // 439: aload 7
      // 43b: aload 8
      // 43d: lload 2
      // 43e: bipush 4
      // 43f: anewarray 4
      // 442: dup_x2
      // 443: dup_x2
      // 444: pop
      // 445: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 448: bipush 3
      // 449: swap
      // 44a: aastore
      // 44b: dup_x1
      // 44c: swap
      // 44d: bipush 2
      // 44e: swap
      // 44f: aastore
      // 450: dup_x1
      // 451: swap
      // 452: bipush 1
      // 453: swap
      // 454: aastore
      // 455: dup_x2
      // 456: dup_x2
      // 457: pop
      // 458: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 45b: bipush 0
      // 45c: swap
      // 45d: aastore
      // 45e: ldc2_w 8192253329506967828
      // 461: lload 4
      // 463: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 468: goto 4f0
      // 46b: aload 0
      // 46c: aload 7
      // 46e: ldc2_w 8193783296445762473
      // 471: lload 4
      // 473: invokedynamic R (JJ)La/CG; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 478: ldc2_w 8194916571222037776
      // 47b: lload 4
      // 47d: invokedynamic R (JJ)La/zS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: lload 11
      // 484: bipush 4
      // 485: anewarray 4
      // 488: dup_x2
      // 489: dup_x2
      // 48a: pop
      // 48b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 48e: bipush 3
      // 48f: swap
      // 490: aastore
      // 491: dup_x1
      // 492: swap
      // 493: bipush 2
      // 494: swap
      // 495: aastore
      // 496: dup_x1
      // 497: swap
      // 498: bipush 1
      // 499: swap
      // 49a: aastore
      // 49b: dup_x1
      // 49c: swap
      // 49d: bipush 0
      // 49e: swap
      // 49f: aastore
      // 4a0: ldc2_w 8193257999603880444
      // 4a3: lload 4
      // 4a5: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4aa: goto 4f0
      // 4ad: aload 0
      // 4ae: aload 7
      // 4b0: ldc2_w 8193783296445762473
      // 4b3: lload 4
      // 4b5: invokedynamic R (JJ)La/CG; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ba: ldc2_w 8194249011956128653
      // 4bd: lload 4
      // 4bf: invokedynamic R (JJ)La/zS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c4: lload 11
      // 4c6: bipush 4
      // 4c7: anewarray 4
      // 4ca: dup_x2
      // 4cb: dup_x2
      // 4cc: pop
      // 4cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d0: bipush 3
      // 4d1: swap
      // 4d2: aastore
      // 4d3: dup_x1
      // 4d4: swap
      // 4d5: bipush 2
      // 4d6: swap
      // 4d7: aastore
      // 4d8: dup_x1
      // 4d9: swap
      // 4da: bipush 1
      // 4db: swap
      // 4dc: aastore
      // 4dd: dup_x1
      // 4de: swap
      // 4df: bipush 0
      // 4e0: swap
      // 4e1: aastore
      // 4e2: ldc2_w 8193257999603880444
      // 4e5: lload 4
      // 4e7: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ec: goto 4f0
      // 4ef: bipush 0
      // 4f0: ireturn
      // 4f1: iload 20
      // 4f3: iload 19
      // 4f5: ixor
      // 4f6: sipush 11665
      // 4f9: ldc2_w 4778026293371357578
      // 4fc: lload 4
      // 4fe: lxor
      // 4ff: invokedynamic k (IJ)I bsm=a/Jw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 504: ixor
      // 505: tableswitch 39 0 5 -968 -343 -831 -844 -953 -421
      // 52c: aconst_null
      // 52d: athrow
      // try (56 -> 72): 73 a/Pl
      // try (61 -> 82): 83 a/Pl
      // try (77 -> 88): 89 a/Pl
      // try (102 -> 105): 106 a/Pl
      // try (118 -> 131): 132 a/Pl
      // try (137 -> 145): 145 a/Pl
      // try (154 -> 157): 158 a/Pl
      // try (170 -> 183): 184 a/Pl
      // try (189 -> 197): 197 a/Pl
      // try (201 -> 213): 214 a/Pl
      // try (206 -> 219): 220 a/Pl
      // try (226 -> 230): 231 a/Pl
      // try (243 -> 267): 268 a/Pl
      // try (245 -> 273): 274 a/Pl
      // try (282 -> 286): 286 a/Pl
      // try (290 -> 299): 299 a/Pl
      // try (298 -> 315): 316 a/Pl
      // try (334 -> 342): 343 a/Pl
      // try (351 -> 380): 381 a/Pl
      // try (379 -> 387): 387 a/Pl
      // try (393 -> 401): 402 a/Pl
      // try (400 -> 434): 435 a/Pl
      // try (406 -> 440): 441 a/Pl
      // try (439 -> 447): 447 a/Pl
   }

   private static boolean C(Object[] param0) {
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
      // 004: checkcast a/CJ2
      // 007: astore 1
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Boolean
      // 018: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01b: istore 2
      // 01c: pop
      // 01d: getstatic a/Jw.a J
      // 020: lload 3
      // 021: lxor
      // 022: lstore 3
      // 023: ldc2_w 2408589034671642122
      // 026: lload 3
      // 027: invokedynamic ¥ (JJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: istore 5
      // 02e: ldc2_w 2408654960678803756
      // 031: lload 3
      // 032: invokedynamic R (JJ)[I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: aload 1
      // 038: ldc2_w 2409455484752962440
      // 03b: lload 3
      // 03c: invokedynamic e (Ljava/lang/Object;JJ)La/CG; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: invokevirtual a/CG.ordinal ()I
      // 044: iaload
      // 045: iload 5
      // 047: ifeq 096
      // 04a: tableswitch 238 1 5 44 44 44 79 172
      // 06c: ldc2_w 2407843099054989728
      // 06f: lload 3
      // 070: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 1
      // 077: ldc2_w 2408836827930684951
      // 07a: lload 3
      // 07b: invokedynamic R (JJ)La/zS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w 2408880150388702512
      // 083: lload 3
      // 084: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: goto 096
      // 08c: ldc2_w 2407843099054989728
      // 08f: lload 3
      // 090: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: goto 139
      // 099: iload 2
      // 09a: iload 5
      // 09c: ifeq 0f3
      // 09f: ifeq 0f2
      // 0a2: goto 0af
      // 0a5: ldc2_w 2407843099054989728
      // 0a8: lload 3
      // 0a9: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 1
      // 0b0: ldc2_w 2408836827930684951
      // 0b3: lload 3
      // 0b4: invokedynamic R (JJ)La/zS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: ldc2_w 2408880150388702512
      // 0bc: lload 3
      // 0bd: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: iload 5
      // 0c4: ifeq 0f3
      // 0c7: goto 0d4
      // 0ca: ldc2_w 2407843099054989728
      // 0cd: lload 3
      // 0ce: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: ifeq 0f2
      // 0d7: goto 0e4
      // 0da: ldc2_w 2407843099054989728
      // 0dd: lload 3
      // 0de: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: bipush 1
      // 0e5: goto 139
      // 0e8: ldc2_w 2407843099054989728
      // 0eb: lload 3
      // 0ec: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: bipush 0
      // 0f3: goto 139
      // 0f6: aload 1
      // 0f7: aload 1
      // 0f8: ldc2_w 2409190271440366083
      // 0fb: lload 3
      // 0fc: invokedynamic e (Ljava/lang/Object;JJ)La/CPm; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w 2409421563069423049
      // 104: lload 3
      // 105: invokedynamic R (JJ)La/CPm; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: if_acmpne 123
      // 10d: ldc2_w 2409969977152234254
      // 110: lload 3
      // 111: invokedynamic R (JJ)La/zS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: goto 12c
      // 119: ldc2_w 2407843099054989728
      // 11c: lload 3
      // 11d: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: ldc2_w 2409885060942592038
      // 126: lload 3
      // 127: invokedynamic R (JJ)La/zS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ldc2_w 2408880150388702512
      // 12f: lload 3
      // 130: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: goto 139
      // 138: bipush 0
      // 139: ireturn
      // try (27 -> 39): 39 a/Pl
      // try (38 -> 50): 51 a/Pl
      // try (56 -> 60): 61 a/Pl
      // try (59 -> 74): 75 a/Pl
      // try (65 -> 80): 81 a/Pl
      // try (79 -> 87): 87 a/Pl
      // try (93 -> 106): 106 a/Pl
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
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 6
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast a/fS
      // 012: astore 5
      // 014: dup
      // 015: bipush 3
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 3
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast a/CJ2
      // 024: astore 2
      // 025: pop
      // 026: getstatic a/Jw.a J
      // 029: lload 6
      // 02b: lxor
      // 02c: lstore 6
      // 02e: lload 6
      // 030: dup2
      // 031: ldc2_w 106339145239486
      // 034: lxor
      // 035: lstore 8
      // 037: pop2
      // 038: ldc2_w 2862716631391473885
      // 03b: lload 6
      // 03d: invokedynamic ¥ (JJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: istore 10
      // 044: aload 5
      // 046: iload 10
      // 048: ifeq 076
      // 04b: ldc2_w 2862580579160881440
      // 04e: lload 6
      // 050: invokedynamic R (JJ)La/fS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: if_acmpeq 083
      // 058: goto 066
      // 05b: ldc2_w 2863462419890202487
      // 05e: lload 6
      // 060: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: aload 5
      // 068: goto 076
      // 06b: ldc2_w 2863462419890202487
      // 06e: lload 6
      // 070: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: ldc2_w 2862968190330186343
      // 079: lload 6
      // 07b: invokedynamic R (JJ)La/fS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: if_acmpne 092
      // 083: bipush 1
      // 084: goto 093
      // 087: ldc2_w 2863462419890202487
      // 08a: lload 6
      // 08c: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: bipush 0
      // 093: istore 11
      // 095: aload 5
      // 097: lload 6
      // 099: lconst_1
      // 09a: lcmp
      // 09b: iflt 0ce
      // 09e: iload 10
      // 0a0: ifeq 0ce
      // 0a3: ldc2_w 2862351682541744847
      // 0a6: lload 6
      // 0a8: invokedynamic R (JJ)La/fS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: if_acmpeq 0db
      // 0b0: goto 0be
      // 0b3: ldc2_w 2863462419890202487
      // 0b6: lload 6
      // 0b8: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: aload 5
      // 0c0: goto 0ce
      // 0c3: ldc2_w 2863462419890202487
      // 0c6: lload 6
      // 0c8: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: ldc2_w 2862968190330186343
      // 0d1: lload 6
      // 0d3: invokedynamic R (JJ)La/fS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: if_acmpne 0ea
      // 0db: bipush 1
      // 0dc: goto 0eb
      // 0df: ldc2_w 2863462419890202487
      // 0e2: lload 6
      // 0e4: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: bipush 0
      // 0eb: istore 12
      // 0ed: ldc2_w 8893012616103015278
      // 0f0: lload 6
      // 0f2: lcmp
      // 0f3: ifle 130
      // 0f6: ldc2_w 2862650541103521787
      // 0f9: lload 6
      // 0fb: invokedynamic R (JJ)[I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: aload 2
      // 101: ldc2_w 2857381764989527391
      // 104: lload 6
      // 106: invokedynamic e (Ljava/lang/Object;JJ)La/CG; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: invokevirtual a/CG.ordinal ()I
      // 10e: iaload
      // 10f: tableswitch 293 2 6 153 223 293 100 33
      // 130: aload 2
      // 131: iload 11
      // 133: ifeq 15c
      // 136: goto 144
      // 139: ldc2_w 2863462419890202487
      // 13c: lload 6
      // 13e: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: ldc2_w 2860287294033313612
      // 147: lload 6
      // 149: invokedynamic R (JJ)La/zS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: goto 166
      // 151: ldc2_w 2863462419890202487
      // 154: lload 6
      // 156: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: athrow
      // 15c: ldc2_w 2863299609563155768
      // 15f: lload 6
      // 161: invokedynamic R (JJ)La/zS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ldc2_w 2862425515666996199
      // 169: lload 6
      // 16b: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: goto 235
      // 173: aload 2
      // 174: iload 12
      // 176: ifeq 191
      // 179: ldc2_w 2860287294033313612
      // 17c: lload 6
      // 17e: invokedynamic R (JJ)La/zS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: goto 19b
      // 186: ldc2_w 2863462419890202487
      // 189: lload 6
      // 18b: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: athrow
      // 191: ldc2_w 2863299609563155768
      // 194: lload 6
      // 196: invokedynamic R (JJ)La/zS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: ldc2_w 2862425515666996199
      // 19e: lload 6
      // 1a0: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: goto 235
      // 1a8: aload 0
      // 1a9: lload 8
      // 1ab: aload 2
      // 1ac: ldc2_w 2862260417208070012
      // 1af: lload 6
      // 1b1: invokedynamic R (JJ)La/CG; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: iload 12
      // 1b8: lload 3
      // 1b9: bipush 5
      // 1ba: anewarray 4
      // 1bd: dup_x2
      // 1be: dup_x2
      // 1bf: pop
      // 1c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c3: bipush 4
      // 1c4: swap
      // 1c5: aastore
      // 1c6: dup_x1
      // 1c7: swap
      // 1c8: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1cb: bipush 3
      // 1cc: swap
      // 1cd: aastore
      // 1ce: dup_x1
      // 1cf: swap
      // 1d0: bipush 2
      // 1d1: swap
      // 1d2: aastore
      // 1d3: dup_x1
      // 1d4: swap
      // 1d5: bipush 1
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x2
      // 1d9: dup_x2
      // 1da: pop
      // 1db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1de: bipush 0
      // 1df: swap
      // 1e0: aastore
      // 1e1: ldc2_w 2863683138539500177
      // 1e4: lload 6
      // 1e6: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: goto 235
      // 1ee: aload 0
      // 1ef: lload 8
      // 1f1: aload 2
      // 1f2: ldc2_w 2857307698173172916
      // 1f5: lload 6
      // 1f7: invokedynamic R (JJ)La/CG; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: iload 12
      // 1fe: lload 3
      // 1ff: bipush 5
      // 200: anewarray 4
      // 203: dup_x2
      // 204: dup_x2
      // 205: pop
      // 206: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 209: bipush 4
      // 20a: swap
      // 20b: aastore
      // 20c: dup_x1
      // 20d: swap
      // 20e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 211: bipush 3
      // 212: swap
      // 213: aastore
      // 214: dup_x1
      // 215: swap
      // 216: bipush 2
      // 217: swap
      // 218: aastore
      // 219: dup_x1
      // 21a: swap
      // 21b: bipush 1
      // 21c: swap
      // 21d: aastore
      // 21e: dup_x2
      // 21f: dup_x2
      // 220: pop
      // 221: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 224: bipush 0
      // 225: swap
      // 226: aastore
      // 227: ldc2_w 2863683138539500177
      // 22a: lload 6
      // 22c: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: goto 235
      // 234: bipush 0
      // 235: ireturn
      // try (38 -> 45): 46 a/Pl
      // try (41 -> 51): 52 a/Pl
      // try (56 -> 62): 62 a/Pl
      // try (68 -> 79): 80 a/Pl
      // try (75 -> 85): 86 a/Pl
      // try (90 -> 96): 96 a/Pl
      // try (106 -> 119): 120 a/Pl
      // try (116 -> 128): 128 a/Pl
      // try (139 -> 146): 146 a/Pl
   }

   private boolean p(Object[] param1) {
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
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/CJ2
      // 011: astore 6
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Boolean
      // 019: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01c: istore 8
      // 01e: dup
      // 01f: bipush 2
      // 020: aaload
      // 021: checkcast a/CG
      // 024: astore 7
      // 026: pop
      // 027: getstatic a/Jw.a J
      // 02a: lload 2
      // 02b: lxor
      // 02c: lstore 2
      // 02d: lload 2
      // 02e: dup2
      // 02f: ldc2_w 93432527670304
      // 032: lxor
      // 033: lstore 9
      // 035: dup2
      // 036: ldc2_w 116822319760497
      // 039: lxor
      // 03a: lstore 11
      // 03c: pop2
      // 03d: ldc2_w 2938075675829804961
      // 040: lload 2
      // 041: invokedynamic ¥ (JJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: aload 0
      // 047: getfield a/Jw.E La/Fg;
      // 04a: ldc2_w 2937416524672017583
      // 04d: lload 2
      // 04e: invokedynamic e (Ljava/lang/Object;JJ)La/PD; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: astore 14
      // 055: aload 14
      // 057: lload 9
      // 059: aload 6
      // 05b: bipush 3
      // 05c: anewarray 4
      // 05f: dup_x1
      // 060: swap
      // 061: bipush 2
      // 062: swap
      // 063: aastore
      // 064: dup_x2
      // 065: dup_x2
      // 066: pop
      // 067: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06a: bipush 1
      // 06b: swap
      // 06c: aastore
      // 06d: dup_x1
      // 06e: swap
      // 06f: bipush 0
      // 070: swap
      // 071: aastore
      // 072: ldc2_w 2937054305618227701
      // 075: lload 2
      // 076: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: istore 15
      // 07d: istore 13
      // 07f: iload 15
      // 081: iload 13
      // 083: ifeq 097
      // 086: ifge 09a
      // 089: goto 096
      // 08c: ldc2_w 2936701270817269771
      // 08f: lload 2
      // 090: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: bipush -1
      // 097: goto 0ca
      // 09a: aload 14
      // 09c: iload 15
      // 09e: lload 11
      // 0a0: aload 7
      // 0a2: bipush 4
      // 0a3: anewarray 4
      // 0a6: dup_x1
      // 0a7: swap
      // 0a8: bipush 3
      // 0a9: swap
      // 0aa: aastore
      // 0ab: dup_x2
      // 0ac: dup_x2
      // 0ad: pop
      // 0ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b1: bipush 2
      // 0b2: swap
      // 0b3: aastore
      // 0b4: dup_x1
      // 0b5: swap
      // 0b6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b9: bipush 1
      // 0ba: swap
      // 0bb: aastore
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: bipush 0
      // 0bf: swap
      // 0c0: aastore
      // 0c1: ldc2_w 2938015112415127387
      // 0c4: lload 2
      // 0c5: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: istore 16
      // 0cc: iload 16
      // 0ce: dup
      // 0cf: istore 20
      // 0d1: iload 13
      // 0d3: ifeq 120
      // 0d6: ifge 103
      // 0d9: goto 0e6
      // 0dc: ldc2_w 2936701270817269771
      // 0df: lload 2
      // 0e0: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: iload 20
      // 0e8: sipush 19050
      // 0eb: ldc2_w 7872283606731749120
      // 0ee: lload 2
      // 0ef: lxor
      // 0f0: invokedynamic k (IJ)I bsm=a/Jw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ixor
      // 0f6: istore 21
      // 0f8: iload 13
      // 0fa: lload 2
      // 0fb: lconst_1
      // 0fc: lcmp
      // 0fd: ifle 2eb
      // 100: ifne 2d8
      // 103: iload 20
      // 105: sipush 4637
      // 108: ldc2_w 1860217689397735283
      // 10b: lload 2
      // 10c: lxor
      // 10d: invokedynamic k (IJ)I bsm=a/Jw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: ixor
      // 113: goto 120
      // 116: ldc2_w 2936701270817269771
      // 119: lload 2
      // 11a: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: istore 21
      // 122: iload 13
      // 124: ldc2_w 151445438938005179
      // 127: lload 2
      // 128: lcmp
      // 129: ifle 2eb
      // 12c: ifne 2d8
      // 12f: bipush 0
      // 130: ireturn
      // 131: ldc2_w 2936701270817269771
      // 134: lload 2
      // 135: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: iload 8
      // 13d: lload 2
      // 13e: lconst_0
      // 13f: lcmp
      // 140: iflt 194
      // 143: dup
      // 144: iload 13
      // 146: ifeq 18f
      // 149: istore 20
      // 14b: lload 2
      // 14c: ldc2_w -3001958722934879313
      // 14f: lcmp
      // 150: ifle 175
      // 153: ifeq 173
      // 156: iload 20
      // 158: sipush 22038
      // 15b: ldc2_w 638351118582311798
      // 15e: lload 2
      // 15f: lxor
      // 160: lload 2
      // 161: lconst_1
      // 162: lcmp
      // 163: ifle 2e5
      // 166: invokedynamic k (IJ)I bsm=a/Jw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ixor
      // 16c: istore 21
      // 16e: iload 13
      // 170: ifne 2d8
      // 173: iload 20
      // 175: sipush 26095
      // 178: ldc2_w 4613924684316465287
      // 17b: lload 2
      // 17c: lxor
      // 17d: invokedynamic k (IJ)I bsm=a/Jw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: goto 18f
      // 185: ldc2_w 2936701270817269771
      // 188: lload 2
      // 189: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: athrow
      // 18f: ixor
      // 190: istore 21
      // 192: iload 13
      // 194: ifne 2d8
      // 197: bipush 1
      // 198: goto 19c
      // 19b: bipush -1
      // 19c: istore 17
      // 19e: iload 15
      // 1a0: iload 17
      // 1a2: iadd
      // 1a3: istore 18
      // 1a5: iload 18
      // 1a7: iflt 2d0
      // 1aa: iload 18
      // 1ac: iload 13
      // 1ae: lconst_1
      // 1af: lload 2
      // 1b0: lcmp
      // 1b1: ifgt 1b9
      // 1b4: ifeq 2d7
      // 1b7: iload 13
      // 1b9: ifeq 2d7
      // 1bc: goto 1c9
      // 1bf: ldc2_w 2936701270817269771
      // 1c2: lload 2
      // 1c3: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: athrow
      // 1c9: aload 14
      // 1cb: ldc2_w 2937584974447035859
      // 1ce: lload 2
      // 1cf: invokedynamic e (Ljava/lang/Object;JJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: if_icmpge 2d0
      // 1d7: goto 1e4
      // 1da: ldc2_w 2936701270817269771
      // 1dd: lload 2
      // 1de: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: athrow
      // 1e4: aload 14
      // 1e6: iload 18
      // 1e8: ldc2_w 2938178675914933396
      // 1eb: lload 2
      // 1ec: invokedynamic e (Ljava/lang/Object;IJJ)La/CJ2; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: astore 19
      // 1f3: iload 13
      // 1f5: lconst_1
      // 1f6: lload 2
      // 1f7: lcmp
      // 1f8: ifge 2cd
      // 1fb: ifeq 2cb
      // 1fe: aload 19
      // 200: ldc2_w 2944008675491916323
      // 203: lload 2
      // 204: invokedynamic e (Ljava/lang/Object;JJ)La/CG; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: aload 6
      // 20b: ldc2_w 2944008675491916323
      // 20e: lload 2
      // 20f: invokedynamic e (Ljava/lang/Object;JJ)La/CG; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: if_acmpne 2c4
      // 217: goto 224
      // 21a: ldc2_w 2936701270817269771
      // 21d: lload 2
      // 21e: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: athrow
      // 224: aload 14
      // 226: iload 18
      // 228: lload 11
      // 22a: aload 7
      // 22c: bipush 4
      // 22d: anewarray 4
      // 230: dup_x1
      // 231: swap
      // 232: bipush 3
      // 233: swap
      // 234: aastore
      // 235: dup_x2
      // 236: dup_x2
      // 237: pop
      // 238: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23b: bipush 2
      // 23c: swap
      // 23d: aastore
      // 23e: dup_x1
      // 23f: swap
      // 240: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 243: bipush 1
      // 244: swap
      // 245: aastore
      // 246: dup_x1
      // 247: swap
      // 248: bipush 0
      // 249: swap
      // 24a: aastore
      // 24b: ldc2_w 2938015112415127387
      // 24e: lload 2
      // 24f: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: iload 13
      // 256: ifeq 2c9
      // 259: goto 266
      // 25c: ldc2_w 2936701270817269771
      // 25f: lload 2
      // 260: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: athrow
      // 266: iload 16
      // 268: lconst_0
      // 269: lload 2
      // 26a: lcmp
      // 26b: ifge 2c8
      // 26e: if_icmpne 2c4
      // 271: goto 27e
      // 274: ldc2_w 2936701270817269771
      // 277: lload 2
      // 278: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: athrow
      // 27e: aload 0
      // 27f: getfield a/Jw.E La/Fg;
      // 282: aload 19
      // 284: aload 1
      // 285: bipush 4
      // 286: aaload
      // 287: checkcast java/lang/Long
      // 28a: invokevirtual java/lang/Long.longValue ()J
      // 28d: ldc2_w 2936916141514940917
      // 290: lload 2
      // 291: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: iload 13
      // 298: ifeq 2c9
      // 29b: goto 2a8
      // 29e: ldc2_w 2936701270817269771
      // 2a1: lload 2
      // 2a2: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: athrow
      // 2a8: ifeq 2c4
      // 2ab: goto 2b8
      // 2ae: ldc2_w 2936701270817269771
      // 2b1: lload 2
      // 2b2: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: athrow
      // 2b8: bipush 1
      // 2b9: ireturn
      // 2ba: ldc2_w 2936701270817269771
      // 2bd: lload 2
      // 2be: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: athrow
      // 2c4: iload 18
      // 2c6: iload 17
      // 2c8: iadd
      // 2c9: istore 18
      // 2cb: iload 13
      // 2cd: ifne 1a5
      // 2d0: lconst_0
      // 2d1: lload 2
      // 2d2: lcmp
      // 2d3: ifge 1d7
      // 2d6: bipush 0
      // 2d7: ireturn
      // 2d8: iload 21
      // 2da: iload 20
      // 2dc: ixor
      // 2dd: sipush 26095
      // 2e0: ldc2_w 4613924684316465287
      // 2e3: lload 2
      // 2e4: lxor
      // 2e5: invokedynamic k (IJ)I bsm=a/Jw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: ixor
      // 2eb: tableswitch 29 0 3 -336 -432 -340 -444
      // 308: aconst_null
      // 309: athrow
      // try (74 -> 78): 79 a/Pl
      // try (121 -> 124): 125 a/Pl
      // try (137 -> 150): 151 a/Pl
      // try (156 -> 164): 164 a/Pl
      // try (194 -> 202): 203 a/Pl
      // try (221 -> 230): 231 a/Pl
      // try (228 -> 240): 241 a/Pl
      // try (251 -> 266): 267 a/Pl
      // try (257 -> 305): 306 a/Pl
      // try (271 -> 316): 317 a/Pl
      // try (310 -> 334): 335 a/Pl
      // try (321 -> 340): 341 a/Pl
      // try (339 -> 347): 347 a/Pl
   }

   private boolean F(Object[] param1) {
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
      // 04: checkcast a/CJ2
      // 07: astore 6
      // 09: dup
      // 0a: bipush 3
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 3
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast a/CG
      // 19: astore 2
      // 1a: pop
      // 1b: getstatic a/Jw.a J
      // 1e: lload 3
      // 1f: lxor
      // 20: lstore 3
      // 21: lload 3
      // 22: dup2
      // 23: ldc2_w 40008561859885
      // 26: lxor
      // 27: lstore 7
      // 29: pop2
      // 2a: ldc2_w 8773506314409236813
      // 2d: lload 3
      // 2e: invokedynamic ¥ (JJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: aload 0
      // 34: getfield a/Jw.E La/Fg;
      // 37: ldc2_w 8777159839243662754
      // 3a: lload 3
      // 3b: invokedynamic e (Ljava/lang/Object;JJ)La/PD; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: astore 10
      // 42: istore 9
      // 44: aload 10
      // 46: lload 7
      // 48: aload 6
      // 4a: bipush 3
      // 4b: anewarray 4
      // 4e: dup_x1
      // 4f: swap
      // 50: bipush 2
      // 51: swap
      // 52: aastore
      // 53: dup_x2
      // 54: dup_x2
      // 55: pop
      // 56: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 59: bipush 1
      // 5a: swap
      // 5b: aastore
      // 5c: dup_x1
      // 5d: swap
      // 5e: bipush 0
      // 5f: swap
      // 60: aastore
      // 61: ldc2_w 8777502267556667640
      // 64: lload 3
      // 65: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: istore 11
      // 6c: iload 11
      // 6e: iflt e0
      // 71: aload 10
      // 73: iload 9
      // 75: ldc2_w 2118196956805416134
      // 78: lload 3
      // 79: lcmp
      // 7a: iflt d0
      // 7d: ifne ce
      // 80: iload 11
      // 82: ldc2_w 8776373738645542297
      // 85: lload 3
      // 86: invokedynamic e (Ljava/lang/Object;IJJ)La/CJ2; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: ldc2_w 8779284582246415150
      // 8e: lload 3
      // 8f: invokedynamic e (Ljava/lang/Object;JJ)La/CG; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: aload 2
      // 95: if_acmpne cc
      // 98: goto a5
      // 9b: ldc2_w 8776445461679651078
      // 9e: lload 3
      // 9f: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 10
      // a7: iload 11
      // a9: ldc2_w 8776373738645542297
      // ac: lload 3
      // ad: invokedynamic e (Ljava/lang/Object;IJJ)La/CJ2; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: aload 1
      // b3: bipush 2
      // b4: aaload
      // b5: checkcast a/zS
      // b8: ldc2_w 8775366766892492182
      // bb: lload 3
      // bc: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: ireturn
      // c2: ldc2_w 8776445461679651078
      // c5: lload 3
      // c6: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: athrow
      // cc: aload 10
      // ce: iload 11
      // d0: ldc2_w 8776535623218501466
      // d3: lload 3
      // d4: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: istore 11
      // db: iload 9
      // dd: ifeq 6c
      // e0: lconst_1
      // e1: lload 3
      // e2: lcmp
      // e3: ifgt 71
      // e6: bipush 0
      // e7: ireturn
      // try (66 -> 82): 83 a/Pl
      // try (73 -> 100): 100 a/Pl
   }

   private boolean J(Object[] param1) {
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
      // 04: checkcast a/CJ2
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/Jw.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w 100258364391838
      // 1f: lxor
      // 20: lstore 5
      // 22: pop2
      // 23: ldc2_w 7310114938376046078
      // 26: lload 2
      // 27: invokedynamic ¥ (JJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: aload 0
      // 2d: getfield a/Jw.E La/Fg;
      // 30: ldc2_w 7313215855534106897
      // 33: lload 2
      // 34: invokedynamic e (Ljava/lang/Object;JJ)La/PD; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: astore 8
      // 3b: aload 8
      // 3d: lload 5
      // 3f: aload 4
      // 41: bipush 3
      // 42: anewarray 4
      // 45: dup_x1
      // 46: swap
      // 47: bipush 2
      // 48: swap
      // 49: aastore
      // 4a: dup_x2
      // 4b: dup_x2
      // 4c: pop
      // 4d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 50: bipush 1
      // 51: swap
      // 52: aastore
      // 53: dup_x1
      // 54: swap
      // 55: bipush 0
      // 56: swap
      // 57: aastore
      // 58: ldc2_w 7312874387614121035
      // 5b: lload 2
      // 5c: invokedynamic ¥ (Ljava/lang/Object;JJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: istore 9
      // 63: istore 7
      // 65: iload 9
      // 67: iflt ed
      // 6a: aload 8
      // 6c: iload 9
      // 6e: ldc2_w 7311750291112905002
      // 71: lload 2
      // 72: invokedynamic e (Ljava/lang/Object;IJJ)La/CJ2; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: astore 10
      // 79: iload 7
      // 7b: lconst_1
      // 7c: lload 2
      // 7d: lcmp
      // 7e: ifgt ea
      // 81: ifne e8
      // 84: aload 10
      // 86: ldc2_w 7312126752323116582
      // 89: lload 2
      // 8a: invokedynamic R (JJ)La/zS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: ldc2_w 7306049068262193429
      // 92: lload 2
      // 93: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: iload 7
      // 9a: ifne ee
      // 9d: goto aa
      // a0: ldc2_w 7313649986588976565
      // a3: lload 2
      // a4: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: ifeq d9
      // ad: goto ba
      // b0: ldc2_w 7313649986588976565
      // b3: lload 2
      // b4: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: aload 10
      // bc: ldc2_w 7312126752323116582
      // bf: lload 2
      // c0: invokedynamic R (JJ)La/zS; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: ldc2_w 7312476733797120293
      // c8: lload 2
      // c9: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: ireturn
      // cf: ldc2_w 7313649986588976565
      // d2: lload 2
      // d3: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8: athrow
      // d9: aload 8
      // db: iload 9
      // dd: ldc2_w 7313841303197584361
      // e0: lload 2
      // e1: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e6: istore 9
      // e8: iload 7
      // ea: ifeq 65
      // ed: bipush 0
      // ee: ireturn
      // try (67 -> 82): 83 a/Pl
      // try (73 -> 88): 89 a/Pl
      // try (87 -> 101): 101 a/Pl
   }

   private static int q(Object[] param0) {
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
      // 04: checkcast a/PD
      // 07: astore 2
      // 08: dup
      // 09: bipush 3
      // 0a: aaload
      // 0b: checkcast a/CG
      // 0e: astore 5
      // 10: dup
      // 11: bipush 2
      // 12: aaload
      // 13: checkcast java/lang/Long
      // 16: invokevirtual java/lang/Long.longValue ()J
      // 19: lstore 3
      // 1a: pop
      // 1b: getstatic a/Jw.a J
      // 1e: lload 3
      // 1f: lxor
      // 20: lstore 3
      // 21: ldc2_w 7530007895381526771
      // 24: lload 3
      // 25: invokedynamic ¥ (JJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: aload 2
      // 2b: aload 0
      // 2c: bipush 1
      // 2d: aaload
      // 2e: checkcast java/lang/Integer
      // 31: invokevirtual java/lang/Integer.intValue ()I
      // 34: ldc2_w 7526275210129442532
      // 37: lload 3
      // 38: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: istore 7
      // 3f: istore 6
      // 41: iload 7
      // 43: iflt 9a
      // 46: aload 2
      // 47: iload 6
      // 49: ldc2_w 8761024412491060131
      // 4c: lload 3
      // 4d: lcmp
      // 4e: iflt 8a
      // 51: ifne 88
      // 54: iload 7
      // 56: ldc2_w 7527140750452114471
      // 59: lload 3
      // 5a: invokedynamic e (Ljava/lang/Object;IJJ)La/CJ2; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ldc2_w 7523402932868639376
      // 62: lload 3
      // 63: invokedynamic e (Ljava/lang/Object;JJ)La/CG; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: aload 5
      // 6a: if_acmpne 87
      // 6d: goto 7a
      // 70: ldc2_w 7526083899963287736
      // 73: lload 3
      // 74: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: iload 7
      // 7c: ireturn
      // 7d: ldc2_w 7526083899963287736
      // 80: lload 3
      // 81: invokedynamic ¥ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: aload 2
      // 88: iload 7
      // 8a: ldc2_w 7526275210129442532
      // 8d: lload 3
      // 8e: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=a/Jw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: istore 7
      // 95: iload 6
      // 97: ifeq 41
      // 9a: lconst_1
      // 9b: lload 3
      // 9c: lcmp
      // 9d: ifgt 46
      // a0: bipush -1
      // a1: ireturn
      // try (38 -> 54): 55 a/Pl
      // try (45 -> 61): 61 a/Pl
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static int p(Object[] var0) {
      long var1 = (Long)var0[1];
      PD var4 = (PD)var0[0];
      CJ2 var3 = (CJ2)var0[2];
      var1 = a ^ var1;
      int var10000 = b<"¥">(2319011375258140834L, var1);
      int var6 = 0;
      int var5 = var10000;

      label27:
      while (var6 < b<"e">(var4, 2316570324661554481L, var1) || 1L > var1) {
         do {
            try {
               if (b<"e">(var4, var6, 2316249233554967670L, var1) == var3) {
                  return var6;
               }
            } catch (Pl var7) {
               throw b<"¥">(var7, 2315760229282308329L, var1);
            }

            var6++;
            if (var5 == 0) {
               continue label27;
            }
         } while (1L > var1);

         return -1;
      }

      return -1;
   }

   static {
      a();
      long var0 = a ^ 118434999365589L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[10];
      int var5 = 0;
      String var6 = " /µvÔðé\u0081\u0017údM@\u0002ÊP\u0011\u0012·ª]A\u009a£ÌºJF§\u0086Î\u0007òãÖÙc2Òî\u009bGqírZ\\C÷æÄ\u0096\u0019/^5\u008büL¤,®\u008cÛ";
      int var7 = " /µvÔðé\u0081\u0017údM@\u0002ÊP\u0011\u0012·ª]A\u009a£ÌºJF§\u0086Î\u0007òãÖÙc2Òî\u009bGqírZ\\C÷æÄ\u0096\u0019/^5\u008büL¤,®\u008cÛ".length();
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

                  var6 = "`\u001dWéòd>¯w¾\n|\bC=\u0082";
                  var7 = "`\u001dWéòd>¯w¾\n|\bC=\u0082".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5538;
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
         throw new RuntimeException("a/Jw", var15);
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
         throw new RuntimeException("a/Jw" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 1;
         case 1 -> 17;
         case 2 -> 9;
         case 3 -> 42;
         case 4 -> 52;
         case 5 -> 55;
         case 6 -> 53;
         case 7 -> 0;
         case 8 -> 8;
         case 9 -> 49;
         case 10 -> 33;
         case 11 -> 29;
         case 12 -> 3;
         case 13 -> 40;
         case 14 -> 20;
         case 15 -> 35;
         case 16 -> 13;
         case 17 -> 60;
         case 18 -> 37;
         case 19 -> 46;
         case 20 -> 27;
         case 21 -> 19;
         case 22 -> 11;
         case 23 -> 58;
         case 24 -> 31;
         case 25 -> 4;
         case 26 -> 30;
         case 27 -> 59;
         case 28 -> 57;
         case 29 -> 36;
         case 30 -> 12;
         case 31 -> 62;
         case 32 -> 24;
         case 33 -> 10;
         case 34 -> 5;
         case 35 -> 34;
         case 36 -> 39;
         case 37 -> 54;
         case 38 -> 47;
         case 39 -> 56;
         case 40 -> 61;
         case 41 -> 15;
         case 42 -> 14;
         case 43 -> 16;
         case 44 -> 6;
         case 45 -> 38;
         case 46 -> 45;
         case 47 -> 22;
         case 48 -> 18;
         case 49 -> 26;
         case 50 -> 25;
         case 51 -> 63;
         case 52 -> 2;
         case 53 -> 41;
         case 54 -> 44;
         case 55 -> 51;
         case 56 -> 28;
         case 57 -> 32;
         case 58 -> 23;
         case 59 -> 43;
         case 60 -> 48;
         case 61 -> 50;
         case 62 -> 21;
         default -> 7;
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
      e[0] = "]z\u001cx";
      e[1] = "\u0006a";
      e[2] = "M|\r5";
      e[3] = "w,GcH";
      e[4] = "(\u001e7\u001dX";
      e[5] = boolean.class;
      f[5] = "java/lang/Boolean";
      e[6] = "Ba{\u0019";
      e[7] = ",W3Q";
      e[8] = "|f8x\u0007";
      e[9] = int.class;
      f[9] = "java/lang/Integer";
      e[10] = "\u0016B-\u0001";
      e[11] = "W-_M";
      e[12] = "\f\u001f\u001c|`|y?\u0017sq3\u00181\u001cxuil";
      e[13] = ";\u001cKf";
      e[14] = "=1\t\u001f";
      e[15] = long.class;
      f[15] = "java/lang/Long";
      e[16] = "z\u0018U\u001b\u0016\u001e\u000f8^\u0014\u0007Qn6U\u001f\u0003\u000b\u001a";
      e[17] = "_>'3t%*\u001e,<ejK\u0010'7a0?";
      e[18] = "\u0015\u0010\u007f";
      e[19] = "qpAeb";
      e[20] = "gZ";
      e[21] = "Ca'\u001dl$6A,\u0012}kWO'\u0019y1#";
      e[22] = "LB\u0000\u0002Ec9b\u000b\rT,Xl\u0000\u0006Pv,";
      e[23] = "cS%K\n)\u0016s.D\u001bfw}%O\u001f<\u0003";
      e[24] = "aB5k[\u0006\u0014b>dJIul5oN\u0013\u0001";
      e[25] = "\u0017Vg\fu\u0015\u001cYvC\u0014\u001b\u0017Rr\u0019";
      e[26] = "Ch\u007f+\u0018\u0000\u0007f9/!\u001c~*k-\u001d\u0011Buf*Zz";
      e[27] = "8=\u001d\u0000!D-\"I\\K\u000eS2\u001d\\s\u0016k'\u0002\b/";
      e[28] = " %\u0003/*Dz1Ch\u0010\u0012\u0019sP)*N))Dim";
      e[29] = "iPyj8T'\u0014c`\u0007uX\u0015`h}\u0000=Dt}|9";
      e[30] = "]\u000bXL9l\u0007\u001f\u0018\u000b\u0003\u0004d]\u000bJ9fT\u0007\u001f\n~";
      e[31] = "BqPE\u00161\f5JO)\u001ds4IGSe\u0016e]RR\\\u001abA\u001d\u00168\u001foJ\u0019)g\nkJ\u001aL6\u001e~K#";
      e[32] = "I+|\u0001]r\u0007of\u000bbuxo}\u0016\u0013z\u001fmvX\u001d\u001f\u00118mY]{\u00145f]b$\u00011f^\u0007u\u0015$gg";
      e[33] = "a#}Mu(|2eBO9\rrgJ5rh#s_4K";
      e[34] = "u\u001e\b\u0018\u0018\u0000#B\f\u0000$II\u0013\u0018\r\u001cX(\f\u0003\rO1w\u0017\u0018UO\r(\u001a\u001f\u0012$";
      e[35] = "\u0019\u0001\u0013\u0019P\nHW\n\u0012=g`tc\u0013\u0002K\u0013SRBTR\u0018";
      e[36] = "\u001aT1O*~L\b5W\u0016\u0004&Y!Z.&GF:Z}O\u001dO<D/*L[)E\u0016";
      e[37] = "\\a\u001f@\u0001\u000f\n=\u001bX=p`l\u000fU\u0005W\u0001s\u0014UV>[z\u0012K\u0004[\nn\u0007J=";
      e[38] = "!!,\u0013+{w}(\u000b\u0017\b\u001d,<\u0006/#|3'\u0006|J&:!\u0018./w.4\u0019\u0017";
      e[39] = "\u0017\u0000\u0010_&;YD\nU\u00196&O\u0010^zi\u001c\u0019\u0012DxV";
      e[40] = "j`\u00180vE0tXwL\u0005S6K6vOcl_v1";
      e[41] = "G>\u001cA(\\\tz\u0006K\u0017Ovz\u001dVfT\u0011x\u0016\u0018h1";
      e[42] = "`N1\u0019421\u0018(\u0012YN\u000b:\b{\u0014\u0003`N1\u0019421\u0018(\u0012";
      e[43] = ":zr;\b.`n2|2{\u0003,!=\b$3v5}O";
      e[44] = "?\u001ccI6\u0016j\u0013?GY\u000b\u0000IkU'\u0016o\u001cd\t)";
      e[45] = "\u0005~~9|1S\"z!@i9!w-\"a\b&tq,\u0000\u0004|r*!1\u0003\u007f.$@";
      e[46] = "G7.P/!\u0011k*H\u0013h{:>E+y\u001a%%Ex\u0010@,#[*u\u001186Z\u0013";
      e[47] = ")1]\bt1\u007f3G\nKz\u0018oQ\u0012w`$0\\\u00150\u000b&:CW 7y7D\u0010K";
      e[48] = "[\u0014\u001ab\u0006F\u001f\u001a\\f?^fV\u000ed\u0003WZ\t\u0003cD<";
      e[49] = "b68{!Era9\u001d7:n8#{;Gxk}v";
      e[50] = "4Z-3ejbX71Z\u001a\u0005\u0004!)f;9[,.!P?[;!?7=Pu/Z";
      e[51] = "mG<P;Y7S|\u0017\u0001/T\u0011oV;SdK{\u0016|";
      e[52] = "o\tTA}w>_MJ\u0010\u000f\u0005lc$G\u001c\u001eyd'\u0010v`F\u001e\u0016!'6_\u0015";
      e[53] = "=_~bL+-\b\u007f\u0004tT1QebV)'\u0002;o";
      e[54] = "\u001fL~D% I\u0010z\\\u0019O#AnQ!xB^uQr\u0011\u0018WsO tICfN\u0019";
      e[55] = "+ 7Mx\u001eq4w\nBO\u0012vdKx\u0014\",p\u000b?";
      e[56] = "\u001c\u0000);o!\u001e\u000bg5\n\u0004&Z1t:{O\u0006du`F";
      e[57] = "FOkCp4\u0010MqAOrw\u0011gYseKNj^4\u000e";
      e[58] = "*Vw0\fC\u007fY+>cq\u0015\u0003\u007f,\u001dCzVpp\u0013";
      e[59] = "gg2\u0002{\u001c;23XF+\\5e\fvH5i0\r,";
      e[60] = ">3\u0002\u0010U><8L\u001e0%\u0004k\u001c]\nc41\b\u001dMY?+\u0017\u001b\t<n?\u0002\u001a0";
      e[61] = "96IHnch`PC\u0003\u001bSS~-T\u001eNV\u007fr3my3TCb;`8";
      e[62] = ">)`\u0016sVo\u007fy\u001d\u001e.TLWsI:V\u0016 \u0013n]c'qEwV";
      e[63] = "a^;\u001aXg7\u0002?\u0002d/]S+\u000f\\?<L0\u000f\u000fVcW+W\u000fj<Z,\u0010d";
      e[64] = "SAk\u0013RPF^?O868\u001bdR\u0004\u0003\u0004DiUCh";
      e[65] = "#@S.\u0012G!K\u001d wr\u0019\u0018McM\u001a)BY#\n \"XF%NEsLS$w";
      e[66] = "v\u0014\u001ew\u001ey,\u0000^0$\fOBMq\u001es\u007f\u0018Y1Y";
      e[67] = ".CYrOPtW\u00195u=\u0017\u0015\ntOZ'O\u001e4\b";
      e[68] = ")aLz\u0011\u000f+j\u0002tt\u0018\u0013?Wi\n\u0007|jX5\u0004h";
      e[69] = "\u0015BU7/3@M\t9@#*\u0017]+>3EBRw0";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Jw.class.getClassLoader());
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
            var12 = b(1809552023096116L, 0L);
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
            var23 = b(1809552023096116L, 0L);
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
            var23 = b(1809552023096116L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 246 && var8 != 224 && var8 != 'R' && var8 != 'S') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 165) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 246) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 224) {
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
         throw new RuntimeException("a/Jw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
