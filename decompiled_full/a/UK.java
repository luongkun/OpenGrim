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
import org.jspecify.annotations.Nullable;

public class UK extends UI<c_> {
   private static final int w;
   private static final int H;
   private final aZ t;
   private final List<M0> O;
   private boolean T;
   private static boolean v;
   private static final long b = odd.bF(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map f;
   private static final long i;
   private static final Object[] j = new Object[11];
   private static final String[] k = new String[11];

   public UK() {
      long var1 = b ^ 17701360740458L;
      long var3 = var1 ^ 63388098032547L;
      super(a<"z">(22486, 3453078425340554742L ^ var1), De.X, c, (var2, var3x) -> {
         var3 = b ^ var3;
         long var4 = var3 ^ 85948018560787L;
         return new c_(var2, var3x, UK::G);
      });
      this.t = aZ.T();
      this.O = new ArrayList<>();
   }

   protected void w(c_ param1, @Nullable z1 param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/UK.b J
      // 003: ldc2_w 100922826032227
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 5559797445859
      // 00f: lxor
      // 010: lstore 6
      // 012: pop2
      // 013: ldc2_w 6939818863932943452
      // 016: lload 4
      // 018: invokedynamic ¤ (JJ)Z bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: istore 8
      // 01f: aload 0
      // 020: getfield a/UK.t La/aZ;
      // 023: getstatic a/UK.i J
      // 026: invokevirtual a/aZ.C (J)Z
      // 029: dup
      // 02a: istore 17
      // 02c: iload 8
      // 02e: ifeq 079
      // 031: ifeq 05a
      // 034: goto 042
      // 037: ldc2_w 6939973861725319943
      // 03a: lload 4
      // 03c: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: athrow
      // 042: iload 17
      // 044: sipush 6559
      // 047: ldc2_w 3985305073948053431
      // 04a: lload 4
      // 04c: lxor
      // 04d: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ixor
      // 053: istore 18
      // 055: iload 8
      // 057: ifne 2cc
      // 05a: iload 17
      // 05c: sipush 21686
      // 05f: ldc2_w 2782602027516166835
      // 062: lload 4
      // 064: lxor
      // 065: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: ixor
      // 06b: goto 079
      // 06e: ldc2_w 6939973861725319943
      // 071: lload 4
      // 073: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: istore 18
      // 07b: iload 8
      // 07d: ifne 2cc
      // 080: aload 0
      // 081: getfield a/UK.t La/aZ;
      // 084: invokevirtual a/aZ.W ()V
      // 087: invokestatic a/_P.w ()La/gt;
      // 08a: ldc a/U2
      // 08c: invokevirtual a/gt.m (Ljava/lang/Class;)La/xC;
      // 08f: checkcast a/U2
      // 092: astore 9
      // 094: aload 2
      // 095: ifnull 0c1
      // 098: aload 9
      // 09a: iload 8
      // 09c: ifeq 0d4
      // 09f: goto 0ad
      // 0a2: ldc2_w 6939973861725319943
      // 0a5: lload 4
      // 0a7: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: invokevirtual a/U2.L ()Z
      // 0b0: ifne 0d2
      // 0b3: goto 0c1
      // 0b6: ldc2_w 6939973861725319943
      // 0b9: lload 4
      // 0bb: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: invokestatic java/util/List.of ()Ljava/util/List;
      // 0c4: goto 0d7
      // 0c7: ldc2_w 6939973861725319943
      // 0ca: lload 4
      // 0cc: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 9
      // 0d4: invokevirtual a/U2.p ()Ljava/util/List;
      // 0d7: astore 10
      // 0d9: aload 9
      // 0db: invokevirtual a/U2.D ()La/CFj;
      // 0de: astore 11
      // 0e0: invokestatic a/_P.O ()La/wF;
      // 0e3: invokevirtual a/wF.s ()La/C0U;
      // 0e6: astore 12
      // 0e8: aload 0
      // 0e9: getfield a/UK.O Ljava/util/List;
      // 0ec: invokeinterface java/util/List.clear ()V 1
      // 0f1: bipush 0
      // 0f2: istore 13
      // 0f4: iload 13
      // 0f6: aload 10
      // 0f8: invokeinterface java/util/List.size ()I 1
      // 0fd: if_icmpge 1d7
      // 100: iload 13
      // 102: iload 8
      // 104: ifeq 21b
      // 107: sipush 24147
      // 10a: ldc2_w 2173708783042529364
      // 10d: lload 4
      // 10f: lxor
      // 110: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: if_icmpge 1d7
      // 118: goto 126
      // 11b: ldc2_w 6939973861725319943
      // 11e: lload 4
      // 120: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: aload 10
      // 128: iload 13
      // 12a: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 12f: checkcast a/CFj
      // 132: astore 14
      // 134: aload 11
      // 136: iload 8
      // 138: ifeq 14e
      // 13b: ifnull 171
      // 13e: goto 14c
      // 141: ldc2_w 6939973861725319943
      // 144: lload 4
      // 146: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: aload 11
      // 14e: invokevirtual a/CFj.F ()J
      // 151: aload 14
      // 153: invokevirtual a/CFj.F ()J
      // 156: lcmp
      // 157: iload 8
      // 159: ifeq 16e
      // 15c: ifne 171
      // 15f: goto 16d
      // 162: ldc2_w 6939973861725319943
      // 165: lload 4
      // 167: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: bipush 1
      // 16e: goto 172
      // 171: bipush 0
      // 172: istore 15
      // 174: aload 14
      // 176: invokevirtual a/CFj.F ()J
      // 179: lload 6
      // 17b: aload 12
      // 17d: bipush 3
      // 17e: anewarray 197
      // 181: dup_x1
      // 182: swap
      // 183: bipush 2
      // 184: swap
      // 185: aastore
      // 186: dup_x2
      // 187: dup_x2
      // 188: pop
      // 189: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18c: bipush 1
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x2
      // 190: dup_x2
      // 191: pop
      // 192: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 195: bipush 0
      // 196: swap
      // 197: aastore
      // 198: invokestatic a/UK.x ([Ljava/lang/Object;)La/Dp;
      // 19b: ifnonnull 1ad
      // 19e: bipush 1
      // 19f: goto 1ae
      // 1a2: ldc2_w 6939973861725319943
      // 1a5: lload 4
      // 1a7: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: athrow
      // 1ad: bipush 0
      // 1ae: istore 16
      // 1b0: iload 8
      // 1b2: aload 0
      // 1b3: getfield a/UK.O Ljava/util/List;
      // 1b6: aload 14
      // 1b8: aload 2
      // 1b9: invokeinterface a/z1.f ()La/mz; 1
      // 1be: aload 2
      // 1bf: invokeinterface a/z1.a ()F 1
      // 1c4: iload 15
      // 1c6: iload 16
      // 1c8: invokestatic a/M0.g (La/CFj;La/mz;FZZ)La/M0;
      // 1cb: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1d0: pop
      // 1d1: iinc 13 1
      // 1d4: ifne 0f4
      // 1d7: aload 1
      // 1d8: aload 0
      // 1d9: getfield a/UK.O Ljava/util/List;
      // 1dc: aload 10
      // 1de: invokeinterface java/util/List.size ()I 1
      // 1e3: invokevirtual a/c_.C (Ljava/util/List;I)V
      // 1e6: aload 1
      // 1e7: aload 0
      // 1e8: getfield a/UK.O Ljava/util/List;
      // 1eb: invokeinterface java/util/List.isEmpty ()Z 1
      // 1f0: iload 8
      // 1f2: ifeq 207
      // 1f5: ifne 20a
      // 1f8: goto 206
      // 1fb: ldc2_w 6939973861725319943
      // 1fe: lload 4
      // 200: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: athrow
      // 206: bipush 1
      // 207: goto 20b
      // 20a: bipush 0
      // 20b: iload 3
      // 20c: invokevirtual a/c_.f (ZZ)V
      // 20f: aload 0
      // 210: getfield a/UK.T Z
      // 213: iload 8
      // 215: ifeq 255
      // 218: dup
      // 219: istore 17
      // 21b: ifeq 236
      // 21e: iload 17
      // 220: sipush 2683
      // 223: ldc2_w 6935383844968291429
      // 226: lload 4
      // 228: lxor
      // 229: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: ixor
      // 22f: istore 18
      // 231: iload 8
      // 233: ifne 2cc
      // 236: iload 17
      // 238: sipush 10751
      // 23b: ldc2_w 7872750345703555044
      // 23e: lload 4
      // 240: lxor
      // 241: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: ixor
      // 247: goto 255
      // 24a: ldc2_w 6939973861725319943
      // 24d: lload 4
      // 24f: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: athrow
      // 255: istore 18
      // 257: iload 8
      // 259: ifne 2cc
      // 25c: iload 3
      // 25d: iload 8
      // 25f: ifeq 2ad
      // 262: goto 270
      // 265: ldc2_w 6939973861725319943
      // 268: lload 4
      // 26a: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: athrow
      // 270: dup
      // 271: istore 17
      // 273: ifne 28e
      // 276: iload 17
      // 278: sipush 11669
      // 27b: ldc2_w 7113218112855243701
      // 27e: lload 4
      // 280: lxor
      // 281: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: ixor
      // 287: istore 18
      // 289: iload 8
      // 28b: ifne 2cc
      // 28e: iload 17
      // 290: sipush 19296
      // 293: ldc2_w 6421896939283160427
      // 296: lload 4
      // 298: lxor
      // 299: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: ixor
      // 29f: goto 2ad
      // 2a2: ldc2_w 6939973861725319943
      // 2a5: lload 4
      // 2a7: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: athrow
      // 2ad: istore 18
      // 2af: iload 8
      // 2b1: ifne 2cc
      // 2b4: aload 1
      // 2b5: invokevirtual a/c_.J ()V
      // 2b8: goto 2c6
      // 2bb: ldc2_w 6939973861725319943
      // 2be: lload 4
      // 2c0: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: athrow
      // 2c6: aload 0
      // 2c7: iload 3
      // 2c8: putfield a/UK.T Z
      // 2cb: return
      // 2cc: iload 18
      // 2ce: iload 17
      // 2d0: ixor
      // 2d1: sipush 11669
      // 2d4: ldc2_w 7113218112855243701
      // 2d7: lload 4
      // 2d9: lxor
      // 2da: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: ixor
      // 2e0: tableswitch 40 0 5 -44 -250 -132 -608 -26 -26
      // 308: aconst_null
      // 309: athrow
      // try (20 -> 23): 24 a/Pl
      // try (36 -> 45): 46 a/Pl
      // try (61 -> 66): 67 a/Pl
      // try (63 -> 73): 74 a/Pl
      // try (71 -> 80): 80 a/Pl
      // try (102 -> 111): 112 a/Pl
      // try (121 -> 125): 126 a/Pl
      // try (131 -> 138): 139 a/Pl
      // try (147 -> 176): 176 a/Pl
      // try (203 -> 210): 211 a/Pl
      // try (235 -> 244): 245 a/Pl
      // try (250 -> 255): 256 a/Pl
      // try (271 -> 280): 281 a/Pl
      // try (286 -> 290): 291 a/Pl
   }

   private static void G(long param0, M0 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/UK.b J
      // 003: lload 0
      // 004: lxor
      // 005: lstore 0
      // 006: lload 0
      // 007: dup2
      // 008: ldc2_w 63029176607834
      // 00b: lxor
      // 00c: lstore 3
      // 00d: pop2
      // 00e: ldc2_w -5695351340538397467
      // 011: lload 0
      // 012: invokedynamic ¤ (JJ)Z bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: invokestatic a/_P.O ()La/wF;
      // 01a: astore 6
      // 01c: istore 5
      // 01e: aload 2
      // 01f: invokevirtual a/M0.ot ()J
      // 022: aload 6
      // 024: invokevirtual a/wF.s ()La/C0U;
      // 027: lload 3
      // 028: dup2_x1
      // 029: pop2
      // 02a: bipush 3
      // 02b: anewarray 197
      // 02e: dup_x1
      // 02f: swap
      // 030: bipush 2
      // 031: swap
      // 032: aastore
      // 033: dup_x2
      // 034: dup_x2
      // 035: pop
      // 036: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 039: bipush 1
      // 03a: swap
      // 03b: aastore
      // 03c: dup_x2
      // 03d: dup_x2
      // 03e: pop
      // 03f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 042: bipush 0
      // 043: swap
      // 044: aastore
      // 045: invokestatic a/UK.x ([Ljava/lang/Object;)La/Dp;
      // 048: astore 7
      // 04a: iload 5
      // 04c: ifeq 2ed
      // 04f: aload 7
      // 051: ifnonnull 2e0
      // 054: goto 061
      // 057: ldc2_w -5695222668743351362
      // 05a: lload 0
      // 05b: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: aload 6
      // 063: invokevirtual a/wF.K ()V
      // 066: sipush 25312
      // 069: ldc2_w 2578300993623254086
      // 06c: lload 0
      // 06d: lxor
      // 06e: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: newarray 10
      // 075: dup
      // 076: bipush 0
      // 077: sipush 20990
      // 07a: ldc2_w 7864159920132478825
      // 07d: lload 0
      // 07e: lxor
      // 07f: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: iastore
      // 085: dup
      // 086: bipush 1
      // 087: sipush 2993
      // 08a: ldc2_w 2156769939254152484
      // 08d: lload 0
      // 08e: lxor
      // 08f: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: iastore
      // 095: dup
      // 096: bipush 2
      // 097: sipush 19263
      // 09a: ldc2_w 3666408133473553835
      // 09d: lload 0
      // 09e: lxor
      // 09f: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: iastore
      // 0a5: dup
      // 0a6: bipush 3
      // 0a7: sipush 25972
      // 0aa: ldc2_w 947162890514293709
      // 0ad: lload 0
      // 0ae: lxor
      // 0af: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: iastore
      // 0b5: dup
      // 0b6: bipush 4
      // 0b7: sipush 8757
      // 0ba: ldc2_w 4229727833135588486
      // 0bd: lload 0
      // 0be: lxor
      // 0bf: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: iastore
      // 0c5: dup
      // 0c6: bipush 5
      // 0c7: sipush 28153
      // 0ca: ldc2_w 8317555783810902866
      // 0cd: lload 0
      // 0ce: lxor
      // 0cf: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: iastore
      // 0d5: dup
      // 0d6: sipush 28873
      // 0d9: ldc2_w 2253475776528512620
      // 0dc: lload 0
      // 0dd: lxor
      // 0de: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: sipush 15758
      // 0e6: ldc2_w 5339621659076180793
      // 0e9: lload 0
      // 0ea: lxor
      // 0eb: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: iastore
      // 0f1: dup
      // 0f2: sipush 16283
      // 0f5: ldc2_w 7158916853449505069
      // 0f8: lload 0
      // 0f9: lxor
      // 0fa: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: sipush 368
      // 102: ldc2_w 726676137951627220
      // 105: lload 0
      // 106: lxor
      // 107: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: iastore
      // 10d: dup
      // 10e: sipush 25055
      // 111: ldc2_w 519802588259870582
      // 114: lload 0
      // 115: lxor
      // 116: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: sipush 17339
      // 11e: ldc2_w 6213220351965021463
      // 121: lload 0
      // 122: lxor
      // 123: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: iastore
      // 129: dup
      // 12a: sipush 21796
      // 12d: ldc2_w 6482525337144284059
      // 130: lload 0
      // 131: lxor
      // 132: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: sipush 25972
      // 13a: ldc2_w 947162890514293709
      // 13d: lload 0
      // 13e: lxor
      // 13f: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: iastore
      // 145: dup
      // 146: sipush 21160
      // 149: ldc2_w 1171305891518895106
      // 14c: lload 0
      // 14d: lxor
      // 14e: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: sipush 24966
      // 156: ldc2_w 4731880736781297449
      // 159: lload 0
      // 15a: lxor
      // 15b: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: iastore
      // 161: invokestatic a/N9.N ([I)La/N9;
      // 164: sipush 20719
      // 167: ldc2_w 7964744331870885452
      // 16a: lload 0
      // 16b: lxor
      // 16c: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: newarray 10
      // 173: dup
      // 174: bipush 0
      // 175: sipush 29838
      // 178: ldc2_w 111645306350727732
      // 17b: lload 0
      // 17c: lxor
      // 17d: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: iastore
      // 183: dup
      // 184: bipush 1
      // 185: sipush 30894
      // 188: ldc2_w 5468254922075930131
      // 18b: lload 0
      // 18c: lxor
      // 18d: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: iastore
      // 193: dup
      // 194: bipush 2
      // 195: sipush 32561
      // 198: ldc2_w 3985953372847012228
      // 19b: lload 0
      // 19c: lxor
      // 19d: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: iastore
      // 1a3: dup
      // 1a4: bipush 3
      // 1a5: sipush 2287
      // 1a8: ldc2_w 4995759080641105529
      // 1ab: lload 0
      // 1ac: lxor
      // 1ad: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: iastore
      // 1b3: dup
      // 1b4: bipush 4
      // 1b5: sipush 2287
      // 1b8: ldc2_w 4995759080641105529
      // 1bb: lload 0
      // 1bc: lxor
      // 1bd: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: iastore
      // 1c3: dup
      // 1c4: bipush 5
      // 1c5: sipush 25972
      // 1c8: ldc2_w 947162890514293709
      // 1cb: lload 0
      // 1cc: lxor
      // 1cd: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: iastore
      // 1d3: dup
      // 1d4: sipush 28873
      // 1d7: ldc2_w 2253475776528512620
      // 1da: lload 0
      // 1db: lxor
      // 1dc: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: sipush 17339
      // 1e4: ldc2_w 6213220351965021463
      // 1e7: lload 0
      // 1e8: lxor
      // 1e9: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: iastore
      // 1ef: dup
      // 1f0: sipush 16283
      // 1f3: ldc2_w 7158916853449505069
      // 1f6: lload 0
      // 1f7: lxor
      // 1f8: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: sipush 8757
      // 200: ldc2_w 4229727833135588486
      // 203: lload 0
      // 204: lxor
      // 205: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: iastore
      // 20b: dup
      // 20c: sipush 25055
      // 20f: ldc2_w 519802588259870582
      // 212: lload 0
      // 213: lxor
      // 214: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: sipush 3014
      // 21c: ldc2_w 6920886339245706606
      // 21f: lload 0
      // 220: lxor
      // 221: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: iastore
      // 227: dup
      // 228: sipush 21796
      // 22b: ldc2_w 6482525337144284059
      // 22e: lload 0
      // 22f: lxor
      // 230: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: sipush 2993
      // 238: ldc2_w 2156769939254152484
      // 23b: lload 0
      // 23c: lxor
      // 23d: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: iastore
      // 243: dup
      // 244: sipush 21160
      // 247: ldc2_w 1171305891518895106
      // 24a: lload 0
      // 24b: lxor
      // 24c: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: sipush 23816
      // 254: ldc2_w 3320141621160074138
      // 257: lload 0
      // 258: lxor
      // 259: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: iastore
      // 25f: dup
      // 260: sipush 25312
      // 263: ldc2_w 2578300993623254086
      // 266: lload 0
      // 267: lxor
      // 268: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: sipush 3436
      // 270: ldc2_w 3615125916239891394
      // 273: lload 0
      // 274: lxor
      // 275: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: iastore
      // 27b: dup
      // 27c: sipush 28555
      // 27f: ldc2_w 1203447807751088427
      // 282: lload 0
      // 283: lxor
      // 284: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: sipush 15758
      // 28c: ldc2_w 5339621659076180793
      // 28f: lload 0
      // 290: lxor
      // 291: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: iastore
      // 297: dup
      // 298: sipush 24422
      // 29b: ldc2_w 7087974268107971030
      // 29e: lload 0
      // 29f: lxor
      // 2a0: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: sipush 368
      // 2a8: ldc2_w 726676137951627220
      // 2ab: lload 0
      // 2ac: lxor
      // 2ad: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: iastore
      // 2b3: dup
      // 2b4: sipush 20660
      // 2b7: ldc2_w 6541831763088135680
      // 2ba: lload 0
      // 2bb: lxor
      // 2bc: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: sipush 4562
      // 2c4: ldc2_w 5500570348719511423
      // 2c7: lload 0
      // 2c8: lxor
      // 2c9: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: iastore
      // 2cf: invokestatic a/N9.N ([I)La/N9;
      // 2d2: invokestatic a/sm.G (La/N9;La/N9;)V
      // 2d5: return
      // 2d6: ldc2_w -5695222668743351362
      // 2d9: lload 0
      // 2da: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: athrow
      // 2e0: aload 6
      // 2e2: aload 7
      // 2e4: invokestatic a/t0.K ()La/tL;
      // 2e7: invokevirtual a/tL.G ()La/jn;
      // 2ea: invokevirtual a/wF.p (La/C0U;La/jn;)V
      // 2ed: sipush 25312
      // 2f0: ldc2_w 2578300993623254086
      // 2f3: lload 0
      // 2f4: lxor
      // 2f5: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: newarray 10
      // 2fc: dup
      // 2fd: bipush 0
      // 2fe: sipush 20990
      // 301: ldc2_w 7864159920132478825
      // 304: lload 0
      // 305: lxor
      // 306: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: iastore
      // 30c: dup
      // 30d: bipush 1
      // 30e: sipush 2993
      // 311: ldc2_w 2156769939254152484
      // 314: lload 0
      // 315: lxor
      // 316: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: iastore
      // 31c: dup
      // 31d: bipush 2
      // 31e: sipush 19263
      // 321: ldc2_w 3666408133473553835
      // 324: lload 0
      // 325: lxor
      // 326: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: iastore
      // 32c: dup
      // 32d: bipush 3
      // 32e: sipush 25972
      // 331: ldc2_w 947162890514293709
      // 334: lload 0
      // 335: lxor
      // 336: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: iastore
      // 33c: dup
      // 33d: bipush 4
      // 33e: sipush 8757
      // 341: ldc2_w 4229727833135588486
      // 344: lload 0
      // 345: lxor
      // 346: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: iastore
      // 34c: dup
      // 34d: bipush 5
      // 34e: sipush 28153
      // 351: ldc2_w 8317555783810902866
      // 354: lload 0
      // 355: lxor
      // 356: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: iastore
      // 35c: dup
      // 35d: sipush 28873
      // 360: ldc2_w 2253475776528512620
      // 363: lload 0
      // 364: lxor
      // 365: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: sipush 15758
      // 36d: ldc2_w 5339621659076180793
      // 370: lload 0
      // 371: lxor
      // 372: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 377: iastore
      // 378: dup
      // 379: sipush 16283
      // 37c: ldc2_w 7158916853449505069
      // 37f: lload 0
      // 380: lxor
      // 381: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: sipush 368
      // 389: ldc2_w 726676137951627220
      // 38c: lload 0
      // 38d: lxor
      // 38e: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: iastore
      // 394: dup
      // 395: sipush 25055
      // 398: ldc2_w 519802588259870582
      // 39b: lload 0
      // 39c: lxor
      // 39d: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a2: sipush 17339
      // 3a5: ldc2_w 6213220351965021463
      // 3a8: lload 0
      // 3a9: lxor
      // 3aa: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3af: iastore
      // 3b0: dup
      // 3b1: sipush 21796
      // 3b4: ldc2_w 6482525337144284059
      // 3b7: lload 0
      // 3b8: lxor
      // 3b9: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: sipush 25972
      // 3c1: ldc2_w 947162890514293709
      // 3c4: lload 0
      // 3c5: lxor
      // 3c6: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cb: iastore
      // 3cc: dup
      // 3cd: sipush 21160
      // 3d0: ldc2_w 1171305891518895106
      // 3d3: lload 0
      // 3d4: lxor
      // 3d5: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3da: sipush 24966
      // 3dd: ldc2_w 4731880736781297449
      // 3e0: lload 0
      // 3e1: lxor
      // 3e2: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: iastore
      // 3e8: invokestatic a/N9.N ([I)La/N9;
      // 3eb: aload 7
      // 3ed: invokevirtual a/Dp.iS ()I
      // 3f0: aload 7
      // 3f2: invokevirtual a/Dp.iA ()I
      // 3f5: istore 9
      // 3f7: istore 8
      // 3f9: invokestatic a/N9.k ()La/C8;
      // 3fc: sipush 28555
      // 3ff: ldc2_w 1203447807751088427
      // 402: lload 0
      // 403: lxor
      // 404: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 409: newarray 10
      // 40b: dup
      // 40c: bipush 0
      // 40d: sipush 31706
      // 410: ldc2_w 6330954667566136649
      // 413: lload 0
      // 414: lxor
      // 415: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41a: iastore
      // 41b: dup
      // 41c: bipush 1
      // 41d: sipush 25972
      // 420: ldc2_w 947162890514293709
      // 423: lload 0
      // 424: lxor
      // 425: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42a: iastore
      // 42b: dup
      // 42c: bipush 2
      // 42d: sipush 2993
      // 430: ldc2_w 2156769939254152484
      // 433: lload 0
      // 434: lxor
      // 435: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: iastore
      // 43b: dup
      // 43c: bipush 3
      // 43d: sipush 17339
      // 440: ldc2_w 6213220351965021463
      // 443: lload 0
      // 444: lxor
      // 445: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44a: iastore
      // 44b: dup
      // 44c: bipush 4
      // 44d: sipush 15758
      // 450: ldc2_w 5339621659076180793
      // 453: lload 0
      // 454: lxor
      // 455: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45a: iastore
      // 45b: dup
      // 45c: bipush 5
      // 45d: sipush 368
      // 460: ldc2_w 726676137951627220
      // 463: lload 0
      // 464: lxor
      // 465: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46a: iastore
      // 46b: dup
      // 46c: sipush 28873
      // 46f: ldc2_w 2253475776528512620
      // 472: lload 0
      // 473: lxor
      // 474: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 479: sipush 4562
      // 47c: ldc2_w 5500570348719511423
      // 47f: lload 0
      // 480: lxor
      // 481: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 486: iastore
      // 487: dup
      // 488: sipush 16283
      // 48b: ldc2_w 7158916853449505069
      // 48e: lload 0
      // 48f: lxor
      // 490: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 495: sipush 8757
      // 498: ldc2_w 4229727833135588486
      // 49b: lload 0
      // 49c: lxor
      // 49d: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a2: iastore
      // 4a3: dup
      // 4a4: sipush 25055
      // 4a7: ldc2_w 519802588259870582
      // 4aa: lload 0
      // 4ab: lxor
      // 4ac: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b1: sipush 9838
      // 4b4: ldc2_w 975569652326408399
      // 4b7: lload 0
      // 4b8: lxor
      // 4b9: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4be: iastore
      // 4bf: dup
      // 4c0: sipush 21796
      // 4c3: ldc2_w 6482525337144284059
      // 4c6: lload 0
      // 4c7: lxor
      // 4c8: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cd: sipush 32561
      // 4d0: ldc2_w 3985953372847012228
      // 4d3: lload 0
      // 4d4: lxor
      // 4d5: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4da: iastore
      // 4db: dup
      // 4dc: sipush 21160
      // 4df: ldc2_w 1171305891518895106
      // 4e2: lload 0
      // 4e3: lxor
      // 4e4: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e9: sipush 24966
      // 4ec: ldc2_w 4731880736781297449
      // 4ef: lload 0
      // 4f0: lxor
      // 4f1: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f6: iastore
      // 4f7: dup
      // 4f8: sipush 25312
      // 4fb: ldc2_w 2578300993623254086
      // 4fe: lload 0
      // 4ff: lxor
      // 500: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 505: sipush 8757
      // 508: ldc2_w 4229727833135588486
      // 50b: lload 0
      // 50c: lxor
      // 50d: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 512: iastore
      // 513: invokevirtual a/C8.b ([I)La/C8;
      // 516: iload 8
      // 518: invokevirtual a/C8.B (I)La/C8;
      // 51b: bipush 2
      // 51c: newarray 10
      // 51e: dup
      // 51f: bipush 0
      // 520: sipush 21823
      // 523: ldc2_w 5891625917736047495
      // 526: lload 0
      // 527: lxor
      // 528: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52d: iastore
      // 52e: dup
      // 52f: bipush 1
      // 530: sipush 8757
      // 533: ldc2_w 4229727833135588486
      // 536: lload 0
      // 537: lxor
      // 538: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53d: iastore
      // 53e: invokevirtual a/C8.b ([I)La/C8;
      // 541: iload 9
      // 543: invokevirtual a/C8.B (I)La/C8;
      // 546: invokevirtual a/C8.o ()[I
      // 549: invokestatic a/N9.N ([I)La/N9;
      // 54c: invokestatic a/sm.G (La/N9;La/N9;)V
      // 54f: return
      // try (46 -> 50): 51 a/Pl
      // try (48 -> 337): 337 a/Pl
   }

   static @Nullable Dp x(Object[] param0) {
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
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: pop
      // 17: getstatic a/UK.b J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: ldc2_w 8107142780868443281
      // 22: lload 4
      // 24: invokedynamic ¤ (JJ)Z bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: new a/Dp
      // 2c: dup
      // 2d: lload 2
      // 2e: invokestatic a/M.n (J)I
      // 31: bipush 4
      // 32: ishl
      // 33: sipush 25055
      // 36: ldc2_w 519852350575093506
      // 39: lload 4
      // 3b: lxor
      // 3c: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: iadd
      // 42: lload 2
      // 43: invokestatic a/M.m (J)I
      // 46: bipush 4
      // 47: ishl
      // 48: sipush 25055
      // 4b: ldc2_w 519852350575093506
      // 4e: lload 4
      // 50: lxor
      // 51: invokedynamic z (IJ)I bsm=a/UK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: iadd
      // 57: invokespecial a/Dp.<init> (II)V
      // 5a: astore 7
      // 5c: istore 6
      // 5e: aload 7
      // 60: aload 0
      // 61: bipush 2
      // 62: aaload
      // 63: invokevirtual a/Dp.equals (Ljava/lang/Object;)Z
      // 66: ifeq 78
      // 69: aconst_null
      // 6a: goto 7a
      // 6d: ldc2_w 8107278047589966794
      // 70: lload 4
      // 72: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: aload 7
      // 7a: ldc2_w 8107017294021677147
      // 7d: lload 4
      // 7f: invokedynamic ¤ (JJ)Z bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: lconst_1
      // 85: lload 4
      // 87: lcmp
      // 88: ifge 90
      // 8b: ifne bb
      // 8e: iload 6
      // 90: ifeq b0
      // 93: goto a1
      // 96: ldc2_w 8107278047589966794
      // 99: lload 4
      // 9b: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: bipush 0
      // a2: goto b1
      // a5: ldc2_w 8107278047589966794
      // a8: lload 4
      // aa: invokedynamic ¤ (Ljava/lang/Object;JJ)La/Pl; bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: bipush 1
      // b1: ldc2_w 8107058031740884851
      // b4: lload 4
      // b6: invokedynamic ¤ (ZJJ)V bsm=a/UK.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: areturn
      // try (46 -> 54): 54 a/Pl
      // try (59 -> 69): 70 a/Pl
      // try (67 -> 76): 76 a/Pl
   }

   public static void d(boolean var0) {
      v = var0;
   }

   public static boolean f() {
      return v;
   }

   public static boolean n() {
      boolean var0 = f();
      return !var0;
   }

   static {
      long var19 = b ^ 75572212769256L;
      d();
      if (c<"¤">(-4195107462813064145L, var19)) {
         c<"¤">(true, -4196094559182314955L, var19);
      }

      Cipher var16;
      Cipher var10000 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)(var19 << var17 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var18 = var16.doFinal("è=¾\u001e:Ô\u0091Ü\u008d\u0012-\u0007Ca\u009b´".getBytes("ISO-8859-1"));
      String var29 = a(var18).intern();
      int var10001 = -1;
      c = var29;
      f = new HashMap(13);
      Cipher var5;
      var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var19 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[41];
      int var8 = 0;
      String var9 = "!\"ßw\u0083~Q£³òÁ\u0001vø\u0005\u0081\f9±B\u0005\u0000\u0081q_ºÔàXA¦Ö÷VJxì\u0089ø³+á/Ef#\u008bÙÕç\u0096\u001bZÿyKG_¡p\u008e\u0006\u0014\u0013·\u0010@c\u0080¸\u0013¦×Ã¦LD \u001a\u0010ÀO£\u0005Ç\u008fX7\u008dÿwIúD¢&?xB\u0002{\u0007uO\u00993c$ZòßòÏk3WÏ\u0004îþüsíÓ\u0090ÚÎË=Û\"»ÚþÇzwÈë\u0094µ\u0014X¢~ô\u00ad)\u008e\u0015ö\u008fhÄ\u0092¡Ño½µ®r`Â\u0080ø\u0096ÛO-é:Ìµ\u0092w\nóî~±:µÚo\u0086ðÞô[\u0092ì\u0084]Ë\u0087F\u0002æ\u0080ð\t<zj{8Øç\u008e¶\u0016\u0081n³\u0017\u0088ËSVlÍ\u0099\u0014\u0011Ã¤34¬Ì\u001dp+\u0019/\u0017S,\u0085]K\u0097\u00adiÍÞg]'}ØSèz\u000fÔ;;\u0010·¨ù»Ö.\u0002#c\u001bË\f5\u0016\u0099\u000fpè\u009a±\u008b\u0001wå`y\u008f\u0017C½Ó%öÜDbäÐ¸üAÐÖ»µDC²öE¶|";
      int var10 = "!\"ßw\u0083~Q£³òÁ\u0001vø\u0005\u0081\f9±B\u0005\u0000\u0081q_ºÔàXA¦Ö÷VJxì\u0089ø³+á/Ef#\u008bÙÕç\u0096\u001bZÿyKG_¡p\u008e\u0006\u0014\u0013·\u0010@c\u0080¸\u0013¦×Ã¦LD \u001a\u0010ÀO£\u0005Ç\u008fX7\u008dÿwIúD¢&?xB\u0002{\u0007uO\u00993c$ZòßòÏk3WÏ\u0004îþüsíÓ\u0090ÚÎË=Û\"»ÚþÇzwÈë\u0094µ\u0014X¢~ô\u00ad)\u008e\u0015ö\u008fhÄ\u0092¡Ño½µ®r`Â\u0080ø\u0096ÛO-é:Ìµ\u0092w\nóî~±:µÚo\u0086ðÞô[\u0092ì\u0084]Ë\u0087F\u0002æ\u0080ð\t<zj{8Øç\u008e¶\u0016\u0081n³\u0017\u0088ËSVlÍ\u0099\u0014\u0011Ã¤34¬Ì\u001dp+\u0019/\u0017S,\u0085]K\u0097\u00adiÍÞg]'}ØSèz\u000fÔ;;\u0010·¨ù»Ö.\u0002#c\u001bË\f5\u0016\u0099\u000fpè\u009a±\u008b\u0001wå`y\u008f\u0017C½Ó%öÜDbäÐ¸üAÐÖ»µDC²öE¶|"
         .length();
      byte var7 = 0;

      label43:
      while (true) {
         var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var23 = var11;
         var10001 = var8++;
         long var31 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var36 = -1;

         while (true) {
            long var13 = var31;
            byte[] var15 = var5.doFinal(
               new byte[]{
                  (byte)(var13 >>> 56),
                  (byte)(var13 >>> 48),
                  (byte)(var13 >>> 40),
                  (byte)(var13 >>> 32),
                  (byte)(var13 >>> 24),
                  (byte)(var13 >>> 16),
                  (byte)(var13 >>> 8),
                  (byte)var13
               }
            );
            long var39 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var36) {
               case 0:
                  var23[var10001] = var39;
                  if (var7 >= var10) {
                     d = var11;
                     e = new ConcurrentHashMap();
                     H = a<"z">(7221, var19 ^ 8573259190081548214L);
                     w = a<"z">(30586, var19 ^ 442432980921255155L);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var19 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 2329913201004303670L;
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
                     long var34 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var28 = -1;
                     i = var34;
                     return;
                  }
                  break;
               default:
                  var23[var10001] = var39;
                  if (var7 < var10) {
                     continue label43;
                  }

                  var9 = "Í¨!¯+lÚh\u0010s\u001fÀè^#\u001b";
                  var10 = "Í¨!¯+lÚh\u0010s\u001fÀè^#\u001b".length();
                  var7 = 0;
            }

            byte var27 = var7;
            var7 += 8;
            var12 = var9.substring(var27, var7).getBytes("ISO-8859-1");
            var23 = var11;
            var10001 = var8++;
            var31 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var36 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13893;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      long var5 = d[var3];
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/UK", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/UK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 54;
         case 1 -> 60;
         case 2 -> 47;
         case 3 -> 45;
         case 4 -> 5;
         case 5 -> 37;
         case 6 -> 18;
         case 7 -> 1;
         case 8 -> 50;
         case 9 -> 33;
         case 10 -> 43;
         case 11 -> 62;
         case 12 -> 8;
         case 13 -> 3;
         case 14 -> 59;
         case 15 -> 23;
         case 16 -> 11;
         case 17 -> 55;
         case 18 -> 49;
         case 19 -> 30;
         case 20 -> 27;
         case 21 -> 29;
         case 22 -> 34;
         case 23 -> 42;
         case 24 -> 61;
         case 25 -> 25;
         case 26 -> 58;
         case 27 -> 32;
         case 28 -> 26;
         case 29 -> 16;
         case 30 -> 12;
         case 31 -> 4;
         case 32 -> 56;
         case 33 -> 52;
         case 34 -> 41;
         case 35 -> 15;
         case 36 -> 14;
         case 37 -> 46;
         case 38 -> 9;
         case 39 -> 38;
         case 40 -> 28;
         case 41 -> 63;
         case 42 -> 2;
         case 43 -> 7;
         case 44 -> 39;
         case 45 -> 6;
         case 46 -> 53;
         case 47 -> 13;
         case 48 -> 44;
         case 49 -> 19;
         case 50 -> 31;
         case 51 -> 22;
         case 52 -> 17;
         case 53 -> 35;
         case 54 -> 21;
         case 55 -> 10;
         case 56 -> 51;
         case 57 -> 20;
         case 58 -> 36;
         case 59 -> 57;
         case 60 -> 40;
         case 61 -> 0;
         case 62 -> 48;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      j[0] = "~oy0";
      j[1] = boolean.class;
      k[1] = "java/lang/Boolean";
      j[2] = void.class;
      k[2] = "java/lang/Void";
      j[3] = "JO%/";
      j[4] = "\u0004H\f0";
      j[5] = "8bMh\r73m\\'l98fX}";
      j[6] = "Xy\u0000^X>]j\u001cW3\u0014b<\u0012S\rf\u0010l\u0002\u0003I]";
      j[7] = "}Ix\u001d\u0002*x_~w\\P(MnI\u0001\"x]>\r:";
      j[8] = "\u001c/DSl'\u00199B9:]I+R\u0007o/\u0019;\u0002CT";
      j[9] = "\u0013O6\"\u0004*\u0016Y0HPPFK v\u0007\"\u0016[p2<jGF.,\u0003m\u0000C&H";
      j[10] = "\b\bh2MS\r\u001enX\u001c)^\nz4\t\u0016\t_zcu\u0013\t\n{$JD\\\n,X";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, UK.class.getClassLoader());
            j[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(416650363230183L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(416650363230183L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(416650363230183L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 234 && var8 != 217 && var8 != 'Q' && var8 != 241) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 164) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/UK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
