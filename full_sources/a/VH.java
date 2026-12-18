package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;
import native.Loader;
import org.jspecify.annotations.Nullable;

public class VH {
   private static Set<R7<?>> g;
   private static Set<R7<?>> Y;
   private static Set<R7<?>> K;
   private static Set<R7<?>> d;
   private static long a;
   private static Object[] b;
   private static String[] c;

   static native boolean b(Object[] var0);

   static boolean f(Object[] param0) {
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
      // 004: checkcast a/R7
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast a/i9
      // 00f: astore 1
      // 010: dup
      // 011: bipush 2
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 2
      // 01a: pop
      // 01b: getstatic a/VH.a J
      // 01e: lload 2
      // 01f: lxor
      // 020: lstore 2
      // 021: lload 2
      // 022: dup2
      // 023: ldc2_w 127661475553443
      // 026: lxor
      // 027: lstore 5
      // 029: dup2
      // 02a: ldc2_w 19281556026272
      // 02d: lxor
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w 55896656510219
      // 034: lxor
      // 035: lstore 9
      // 037: pop2
      // 038: ldc2_w 8124510417492735045
      // 03b: lload 2
      // 03c: invokedynamic d (JJ)[Ljava/lang/String; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: astore 11
      // 043: getstatic a/VH.Y Ljava/util/Set;
      // 046: aload 4
      // 048: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 04d: aload 11
      // 04f: ifnonnull 299
      // 052: ifne 298
      // 055: goto 062
      // 058: ldc2_w 8139959529006330273
      // 05b: lload 2
      // 05c: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: aload 4
      // 064: lload 2
      // 065: lconst_0
      // 066: lcmp
      // 067: ifle 0d1
      // 06a: aload 11
      // 06c: ifnonnull 0d1
      // 06f: goto 07c
      // 072: ldc2_w 8139959529006330273
      // 075: lload 2
      // 076: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: ldc2_w 8125337355189185318
      // 07f: lload 2
      // 080: invokedynamic È (JJ)La/RG; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: if_acmpne 0cf
      // 088: goto 095
      // 08b: ldc2_w 8139959529006330273
      // 08e: lload 2
      // 08f: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 1
      // 096: lload 7
      // 098: bipush 2
      // 099: anewarray 4
      // 09c: dup_x2
      // 09d: dup_x2
      // 09e: pop
      // 09f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a2: bipush 1
      // 0a3: swap
      // 0a4: aastore
      // 0a5: dup_x1
      // 0a6: swap
      // 0a7: bipush 0
      // 0a8: swap
      // 0a9: aastore
      // 0aa: invokestatic a/VH.W ([Ljava/lang/Object;)Z
      // 0ad: aload 11
      // 0af: ifnonnull 299
      // 0b2: goto 0bf
      // 0b5: ldc2_w 8139959529006330273
      // 0b8: lload 2
      // 0b9: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: ifne 298
      // 0c2: goto 0cf
      // 0c5: ldc2_w 8139959529006330273
      // 0c8: lload 2
      // 0c9: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 4
      // 0d1: aload 11
      // 0d3: lconst_0
      // 0d4: lload 2
      // 0d5: lcmp
      // 0d6: ifge 12e
      // 0d9: ifnonnull 12c
      // 0dc: ldc2_w 8128045913292258122
      // 0df: lload 2
      // 0e0: invokedynamic È (JJ)La/Rd; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: if_acmpne 12a
      // 0e8: goto 0f5
      // 0eb: ldc2_w 8139959529006330273
      // 0ee: lload 2
      // 0ef: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 1
      // 0f6: ldc2_w 8138617589943101877
      // 0f9: lload 2
      // 0fa: invokedynamic È (JJ)La/CPl; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ldc2_w 8133292574878536073
      // 102: lload 2
      // 103: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: aload 11
      // 10a: ifnonnull 299
      // 10d: goto 11a
      // 110: ldc2_w 8139959529006330273
      // 113: lload 2
      // 114: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: ifeq 298
      // 11d: goto 12a
      // 120: ldc2_w 8139959529006330273
      // 123: lload 2
      // 124: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: aload 4
      // 12c: aload 11
      // 12e: lconst_0
      // 12f: lload 2
      // 130: lcmp
      // 131: ifge 189
      // 134: ifnonnull 187
      // 137: ldc2_w 8133102990203591603
      // 13a: lload 2
      // 13b: invokedynamic È (JJ)La/Rd; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: if_acmpne 185
      // 143: goto 150
      // 146: ldc2_w 8139959529006330273
      // 149: lload 2
      // 14a: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: aload 1
      // 151: ldc2_w 8127215638207064770
      // 154: lload 2
      // 155: invokedynamic È (JJ)La/CPl; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: ldc2_w 8133292574878536073
      // 15d: lload 2
      // 15e: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: aload 11
      // 165: ifnonnull 299
      // 168: goto 175
      // 16b: ldc2_w 8139959529006330273
      // 16e: lload 2
      // 16f: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: ifeq 298
      // 178: goto 185
      // 17b: ldc2_w 8139959529006330273
      // 17e: lload 2
      // 17f: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: aload 4
      // 187: aload 11
      // 189: ifnonnull 211
      // 18c: ldc2_w 8128842377264380955
      // 18f: lload 2
      // 190: invokedynamic È (JJ)La/Rd; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: if_acmpne 20f
      // 198: goto 1a5
      // 19b: ldc2_w 8139959529006330273
      // 19e: lload 2
      // 19f: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: athrow
      // 1a5: aload 1
      // 1a6: ldc2_w 8128140740125135665
      // 1a9: lload 2
      // 1aa: invokedynamic È (JJ)La/CNM; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ldc2_w 8132373737750477960
      // 1b2: lload 2
      // 1b3: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: aload 11
      // 1ba: ifnonnull 299
      // 1bd: goto 1ca
      // 1c0: ldc2_w 8139959529006330273
      // 1c3: lload 2
      // 1c4: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: athrow
      // 1ca: ifne 298
      // 1cd: goto 1da
      // 1d0: ldc2_w 8139959529006330273
      // 1d3: lload 2
      // 1d4: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: athrow
      // 1da: aload 1
      // 1db: ldc2_w 8132819881857326962
      // 1de: lload 2
      // 1df: invokedynamic È (JJ)La/CNM; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: ldc2_w 8132373737750477960
      // 1e7: lload 2
      // 1e8: invokedynamic î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: aload 11
      // 1ef: ifnonnull 299
      // 1f2: goto 1ff
      // 1f5: ldc2_w 8139959529006330273
      // 1f8: lload 2
      // 1f9: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: athrow
      // 1ff: ifne 298
      // 202: goto 20f
      // 205: ldc2_w 8139959529006330273
      // 208: lload 2
      // 209: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: athrow
      // 20f: aload 4
      // 211: ldc2_w 8126850058364656120
      // 214: lload 2
      // 215: invokedynamic È (JJ)La/RQ; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: if_acmpeq 257
      // 21d: aload 1
      // 21e: lload 5
      // 220: bipush 2
      // 221: anewarray 4
      // 224: dup_x2
      // 225: dup_x2
      // 226: pop
      // 227: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22a: bipush 1
      // 22b: swap
      // 22c: aastore
      // 22d: dup_x1
      // 22e: swap
      // 22f: bipush 0
      // 230: swap
      // 231: aastore
      // 232: invokestatic a/VH.t ([Ljava/lang/Object;)Z
      // 235: aload 11
      // 237: ifnonnull 299
      // 23a: goto 247
      // 23d: ldc2_w 8139959529006330273
      // 240: lload 2
      // 241: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: athrow
      // 247: ifne 298
      // 24a: goto 257
      // 24d: ldc2_w 8139959529006330273
      // 250: lload 2
      // 251: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: athrow
      // 257: aload 1
      // 258: aload 4
      // 25a: lload 9
      // 25c: bipush 3
      // 25d: anewarray 4
      // 260: dup_x2
      // 261: dup_x2
      // 262: pop
      // 263: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 266: bipush 2
      // 267: swap
      // 268: aastore
      // 269: dup_x1
      // 26a: swap
      // 26b: bipush 1
      // 26c: swap
      // 26d: aastore
      // 26e: dup_x1
      // 26f: swap
      // 270: bipush 0
      // 271: swap
      // 272: aastore
      // 273: invokestatic a/VH.I ([Ljava/lang/Object;)Z
      // 276: aload 11
      // 278: ifnonnull 299
      // 27b: goto 288
      // 27e: ldc2_w 8139959529006330273
      // 281: lload 2
      // 282: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: athrow
      // 288: ifeq 29c
      // 28b: goto 298
      // 28e: ldc2_w 8139959529006330273
      // 291: lload 2
      // 292: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: athrow
      // 298: bipush 1
      // 299: goto 29d
      // 29c: bipush 0
      // 29d: ireturn
      // try (40 -> 46): 47 java/lang/MatchException
      // try (45 -> 58): 59 java/lang/MatchException
      // try (51 -> 67): 68 java/lang/MatchException
      // try (63 -> 91): 92 java/lang/MatchException
      // try (72 -> 97): 98 java/lang/MatchException
      // try (103 -> 113): 114 java/lang/MatchException
      // try (109 -> 127): 128 java/lang/MatchException
      // try (118 -> 133): 134 java/lang/MatchException
      // try (139 -> 149): 150 java/lang/MatchException
      // try (145 -> 163): 164 java/lang/MatchException
      // try (154 -> 169): 170 java/lang/MatchException
      // try (175 -> 181): 182 java/lang/MatchException
      // try (177 -> 195): 196 java/lang/MatchException
      // try (186 -> 201): 202 java/lang/MatchException
      // try (200 -> 215): 216 java/lang/MatchException
      // try (206 -> 221): 222 java/lang/MatchException
      // try (227 -> 250): 251 java/lang/MatchException
      // try (231 -> 256): 257 java/lang/MatchException
      // try (255 -> 286): 287 java/lang/MatchException
      // try (261 -> 292): 293 java/lang/MatchException
   }

   private static native boolean W(Object[] var0);

   private static native boolean I(Object[] var0);

   private static native boolean t(Object[] var0);

   static native @Nullable Wz L(Object[] var0);

   static boolean S(Object[] var0) {
      return K.contains(var0[0]);
   }

   static boolean i(Object[] param0) {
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
      // 0e: checkcast a/R7
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/VH.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w 765615155985583653
      // 1c: lload 1
      // 1d: invokedynamic d (JJ)[Ljava/lang/String; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 3
      // 25: instanceof a/RG
      // 28: aload 4
      // 2a: ifnonnull 53
      // 2d: ifeq 6c
      // 30: goto 3d
      // 33: ldc2_w 763078456170384321
      // 36: lload 1
      // 37: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: getstatic a/VH.d Ljava/util/Set;
      // 40: aload 3
      // 41: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 46: goto 53
      // 49: ldc2_w 763078456170384321
      // 4c: lload 1
      // 4d: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 4
      // 55: ifnonnull 69
      // 58: ifeq 6c
      // 5b: goto 68
      // 5e: ldc2_w 763078456170384321
      // 61: lload 1
      // 62: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/VH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: bipush 1
      // 69: goto 6d
      // 6c: bipush 0
      // 6d: ireturn
      // try (21 -> 26): 27 java/lang/MatchException
      // try (25 -> 34): 35 java/lang/MatchException
      // try (39 -> 42): 43 java/lang/MatchException
   }

   static int H(Object[] var0) {
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      return Math.max(1, a<"î">((R7)var0[0], 6928620370052028711L, var2).size() - 1);
   }

   static {
      Loader.initClass(VH.class);
      _687ae87cb24d08ac29338e2311ae01e2();
   }

   private static native MatchException a(MatchException var0);

   private static native int a(long var0, long var2);

   private static native void a();

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

   private static native Field c(long var0, long var2);

   private static native Method a(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static native Method d(long var0, long var2);

   private static native MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6);

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

   private static native CallSite a(Lookup var0, String var1, MethodType var2);

   private static native void _687ae87cb24d08ac29338e2311ae01e2();
}
