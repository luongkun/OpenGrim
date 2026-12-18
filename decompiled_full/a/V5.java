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

public abstract class V5 extends Vw {
   private final HQ c;
   private long E;
   private boolean f;
   private boolean o;
   private static boolean W;
   private static final long d = odd.GY(MethodHandles.lookup().lookupClass());
   private static final long[] h;
   private static final ConcurrentMap i;
   private static final Map j = new HashMap(13);
   private static final Object[] n = new Object[35];
   private static final String[] p = new String[35];

   V5(yT var1, HQ var2, HQ[] var3, long var4) {
      var4 = d ^ var4;
      long var6 = var4 ^ 28027572462959L;
      long var8 = var4 ^ 83402390519134L;
      super(var1, var6, var3);
      this.c = var2;
      c<"E">(this, new Object[]{var8}, -5641236270471710414L, var4);
   }

   abstract boolean L(Object[] var1);

   void A(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/V5.d J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 26670069343920
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 87621003374143
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 121244217206625
      // 025: lxor
      // 026: lstore 8
      // 028: pop2
      // 029: ldc2_w 370212586026477359
      // 02c: lload 2
      // 02d: invokedynamic y (JJ)Z bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: istore 10
      // 034: aload 0
      // 035: iload 10
      // 037: ifeq 06b
      // 03a: bipush 0
      // 03b: anewarray 38
      // 03e: ldc2_w 369699928622309609
      // 041: lload 2
      // 042: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ifeq 06a
      // 04a: goto 057
      // 04d: ldc2_w 370297441386061412
      // 050: lload 2
      // 051: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: new java/lang/IllegalStateException
      // 05a: dup
      // 05b: aconst_null
      // 05c: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 05f: athrow
      // 060: ldc2_w 370297441386061412
      // 063: lload 2
      // 064: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: aload 0
      // 06b: iload 10
      // 06d: lload 2
      // 06e: ldc2_w -5202770391061171987
      // 071: lcmp
      // 072: iflt 0a1
      // 075: ifeq 09f
      // 078: getfield a/V5.o Z
      // 07b: ifeq 09e
      // 07e: goto 08b
      // 081: ldc2_w 370297441386061412
      // 084: lload 2
      // 085: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: new java/lang/IllegalStateException
      // 08e: dup
      // 08f: aconst_null
      // 090: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 093: athrow
      // 094: ldc2_w 370297441386061412
      // 097: lload 2
      // 098: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 0
      // 09f: iload 10
      // 0a1: ifeq 123
      // 0a4: getfield a/V5.f Z
      // 0a7: ifeq 106
      // 0aa: goto 0b7
      // 0ad: ldc2_w 370297441386061412
      // 0b0: lload 2
      // 0b1: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: lload 2
      // 0b9: lconst_1
      // 0ba: lcmp
      // 0bb: ifle 123
      // 0be: iload 10
      // 0c0: ifeq 123
      // 0c3: goto 0d0
      // 0c6: ldc2_w 370297441386061412
      // 0c9: lload 2
      // 0ca: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: getfield a/V5.E J
      // 0d3: aload 0
      // 0d4: ldc2_w 372917746347852089
      // 0d7: lload 2
      // 0d8: invokedynamic f (Ljava/lang/Object;JJ)La/yT; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: bipush 0
      // 0de: anewarray 38
      // 0e1: ldc2_w 369964713632498125
      // 0e4: lload 2
      // 0e5: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: lcmp
      // 0eb: ifne 106
      // 0ee: goto 0fb
      // 0f1: ldc2_w 370297441386061412
      // 0f4: lload 2
      // 0f5: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: return
      // 0fc: ldc2_w 370297441386061412
      // 0ff: lload 2
      // 100: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 0
      // 107: iload 10
      // 109: lconst_0
      // 10a: lload 2
      // 10b: lcmp
      // 10c: ifge 11f
      // 10f: ifeq 18e
      // 112: sipush 18085
      // 115: ldc2_w 744339202510081376
      // 118: lload 2
      // 119: lxor
      // 11a: invokedynamic n (IJ)I bsm=a/V5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: putfield a/V5.o Z
      // 122: aload 0
      // 123: lload 4
      // 125: lload 2
      // 126: lconst_0
      // 127: lcmp
      // 128: ifle 174
      // 12b: bipush 1
      // 12c: anewarray 38
      // 12f: dup_x2
      // 130: dup_x2
      // 131: pop
      // 132: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 135: bipush 0
      // 136: swap
      // 137: aastore
      // 138: ldc2_w 370153602226793718
      // 13b: lload 2
      // 13c: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: ifne 170
      // 144: aload 0
      // 145: iload 10
      // 147: lload 2
      // 148: lconst_0
      // 149: lcmp
      // 14a: ifle 29a
      // 14d: ifeq 28d
      // 150: goto 15d
      // 153: ldc2_w 370297441386061412
      // 156: lload 2
      // 157: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: getfield a/V5.f Z
      // 160: ifne 271
      // 163: goto 170
      // 166: ldc2_w 370297441386061412
      // 169: lload 2
      // 16a: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: athrow
      // 170: aload 0
      // 171: ldc2_w 372917746347852089
      // 174: lload 2
      // 175: invokedynamic f (Ljava/lang/Object;JJ)La/yT; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: aload 0
      // 17b: bipush 1
      // 17c: anewarray 38
      // 17f: dup_x1
      // 180: swap
      // 181: bipush 0
      // 182: swap
      // 183: aastore
      // 184: ldc2_w 369865274572943479
      // 187: lload 2
      // 188: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: aload 0
      // 18e: lload 8
      // 190: bipush 1
      // 191: anewarray 38
      // 194: dup_x2
      // 195: dup_x2
      // 196: pop
      // 197: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19a: bipush 0
      // 19b: swap
      // 19c: aastore
      // 19d: ldc2_w 369821847453171747
      // 1a0: lload 2
      // 1a1: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: istore 11
      // 1a8: aload 0
      // 1a9: ldc2_w 372917746347852089
      // 1ac: lload 2
      // 1ad: invokedynamic f (Ljava/lang/Object;JJ)La/yT; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: bipush 0
      // 1b3: anewarray 38
      // 1b6: ldc2_w 370360111520983326
      // 1b9: lload 2
      // 1ba: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: goto 1de
      // 1c2: astore 12
      // 1c4: aload 0
      // 1c5: ldc2_w 372917746347852089
      // 1c8: lload 2
      // 1c9: invokedynamic f (Ljava/lang/Object;JJ)La/yT; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: bipush 0
      // 1cf: anewarray 38
      // 1d2: ldc2_w 370360111520983326
      // 1d5: lload 2
      // 1d6: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: aload 12
      // 1dd: athrow
      // 1de: aload 0
      // 1df: iload 10
      // 1e1: ifeq 248
      // 1e4: lload 6
      // 1e6: bipush 1
      // 1e7: anewarray 38
      // 1ea: dup_x2
      // 1eb: dup_x2
      // 1ec: pop
      // 1ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f0: bipush 0
      // 1f1: swap
      // 1f2: aastore
      // 1f3: ldc2_w 369718505164730129
      // 1f6: lload 2
      // 1f7: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: iload 11
      // 1fe: ifne 23a
      // 201: goto 20e
      // 204: ldc2_w 370297441386061412
      // 207: lload 2
      // 208: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: athrow
      // 20e: aload 0
      // 20f: iload 10
      // 211: lconst_0
      // 212: lload 2
      // 213: lcmp
      // 214: ifgt 26e
      // 217: ifeq 261
      // 21a: goto 227
      // 21d: ldc2_w 370297441386061412
      // 220: lload 2
      // 221: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: getfield a/V5.f Z
      // 22a: ifne 260
      // 22d: goto 23a
      // 230: ldc2_w 370297441386061412
      // 233: lload 2
      // 234: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: athrow
      // 23a: aload 0
      // 23b: goto 248
      // 23e: ldc2_w 370297441386061412
      // 241: lload 2
      // 242: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: athrow
      // 248: getfield a/V5.c La/HQ;
      // 24b: dup
      // 24c: ldc2_w 369613104535144688
      // 24f: lload 2
      // 250: invokedynamic f (Ljava/lang/Object;JJ)J bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: lconst_1
      // 256: ladd
      // 257: ldc2_w 369613104535144688
      // 25a: lload 2
      // 25b: invokedynamic h (Ljava/lang/Object;JJJ)V bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: aload 0
      // 261: sipush 18085
      // 264: ldc2_w 744339202510081376
      // 267: lload 2
      // 268: lxor
      // 269: invokedynamic n (IJ)I bsm=a/V5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: putfield a/V5.f Z
      // 271: aload 0
      // 272: aload 0
      // 273: ldc2_w 372917746347852089
      // 276: lload 2
      // 277: invokedynamic f (Ljava/lang/Object;JJ)La/yT; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: bipush 0
      // 27d: anewarray 38
      // 280: ldc2_w 369964713632498125
      // 283: lload 2
      // 284: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: putfield a/V5.E J
      // 28c: aload 0
      // 28d: sipush 19946
      // 290: ldc2_w 8526918453660829230
      // 293: lload 2
      // 294: lxor
      // 295: invokedynamic n (IJ)I bsm=a/V5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: putfield a/V5.o Z
      // 29d: goto 2b6
      // 2a0: astore 13
      // 2a2: aload 0
      // 2a3: sipush 19946
      // 2a6: ldc2_w 8526918453660829230
      // 2a9: lload 2
      // 2aa: lxor
      // 2ab: invokedynamic n (IJ)I bsm=a/V5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: putfield a/V5.o Z
      // 2b3: aload 13
      // 2b5: athrow
      // 2b6: return
      // try (152 -> 166): 167 java/lang/IllegalStateException
      // try (134 -> 159): 160 java/lang/IllegalStateException
      // try (98 -> 116): 116 java/lang/IllegalStateException
      // try (86 -> 110): 111 java/lang/IllegalStateException
      // try (79 -> 93): 94 java/lang/IllegalStateException
      // try (77 -> 81): 82 java/lang/IllegalStateException
      // try (60 -> 72): 72 java/lang/IllegalStateException
      // try (54 -> 62): 63 java/lang/IllegalStateException
      // try (33 -> 49): 49 java/lang/IllegalStateException
      // try (30 -> 39): 40 java/lang/IllegalStateException
      // try (186 -> 201): 211 null
      // try (258 -> 266): 267 java/lang/IllegalStateException
      // try (246 -> 260): 261 java/lang/IllegalStateException
      // try (226 -> 253): 254 java/lang/IllegalStateException
      // try (223 -> 241): 242 java/lang/IllegalStateException
      // try (133 -> 299): 307 null
   }

   @Override
   void g(Object[] param1) {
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
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: lload 4
      // 19: dup2
      // 1a: ldc2_w 31081178951930
      // 1d: lxor
      // 1e: dup2
      // 1f: bipush 32
      // 21: lushr
      // 22: l2i
      // 23: istore 6
      // 25: dup2
      // 26: bipush 32
      // 28: lshl
      // 29: bipush 48
      // 2b: lushr
      // 2c: l2i
      // 2d: istore 7
      // 2f: dup2
      // 30: bipush 48
      // 32: lshl
      // 33: bipush 48
      // 35: lushr
      // 36: l2i
      // 37: istore 8
      // 39: pop2
      // 3a: dup2
      // 3b: ldc2_w 101489581926575
      // 3e: lxor
      // 3f: lstore 9
      // 41: pop2
      // 42: ldc2_w 9134939695885561348
      // 45: lload 4
      // 47: invokedynamic y (JJ)Z bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: istore 11
      // 4e: aload 0
      // 4f: iload 11
      // 51: ifne aa
      // 54: iload 6
      // 56: lload 2
      // 57: iload 7
      // 59: iload 8
      // 5b: bipush 4
      // 5c: anewarray 38
      // 5f: dup_x1
      // 60: swap
      // 61: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 64: bipush 3
      // 65: swap
      // 66: aastore
      // 67: dup_x1
      // 68: swap
      // 69: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6c: bipush 2
      // 6d: swap
      // 6e: aastore
      // 6f: dup_x2
      // 70: dup_x2
      // 71: pop
      // 72: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 75: bipush 1
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7d: bipush 0
      // 7e: swap
      // 7f: aastore
      // 80: ldc2_w 9135872905277205953
      // 83: lload 4
      // 85: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: ifeq d0
      // 8d: goto 9b
      // 90: ldc2_w 9135250862837278081
      // 93: lload 4
      // 95: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: aload 0
      // 9c: goto aa
      // 9f: ldc2_w 9135250862837278081
      // a2: lload 4
      // a4: invokedynamic y (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: athrow
      // aa: getfield a/V5.c La/HQ;
      // ad: lload 2
      // ae: lload 9
      // b0: bipush 2
      // b1: anewarray 38
      // b4: dup_x2
      // b5: dup_x2
      // b6: pop
      // b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ba: bipush 1
      // bb: swap
      // bc: aastore
      // bd: dup_x2
      // be: dup_x2
      // bf: pop
      // c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c3: bipush 0
      // c4: swap
      // c5: aastore
      // c6: ldc2_w 9135546946726536363
      // c9: lload 4
      // cb: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/V5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: return
      // try (47 -> 85): 86 java/lang/IllegalStateException
      // try (50 -> 91): 92 java/lang/IllegalStateException
   }

   public static void X(boolean var0) {
      W = var0;
   }

   public static boolean j() {
      return W;
   }

   public static boolean C() {
      boolean var0 = j();
      return !var0;
   }

   static {
      long var11 = d ^ 75539158841993L;
      b();
      c<"y">(true, 8512623870988768685L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = ".\u008d6\u0085C\t¥\u001bg~u\u0018P^üÉ";
      int var5 = ".\u008d6\u0085C\t¥\u001bg~u\u0018P^üÉ".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte[] var10 = var0.doFinal(
            new byte[]{
               (byte)(var8 >>> 56),
               (byte)(var8 >>> 48),
               (byte)(var8 >>> 40),
               (byte)(var8 >>> 32),
               (byte)(var8 >>> 24),
               (byte)(var8 >>> 16),
               (byte)(var8 >>> 8),
               (byte)var8
            }
         );
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      h = var6;
      i = new ConcurrentHashMap();
   }

   private static IllegalStateException b(IllegalStateException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3808;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
      long var5 = h[var3];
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/V5", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/V5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      }

      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 0;
         case 1 -> 42;
         case 2 -> 3;
         case 3 -> 49;
         case 4 -> 13;
         case 5 -> 40;
         case 6 -> 2;
         case 7 -> 17;
         case 8 -> 18;
         case 9 -> 33;
         case 10 -> 14;
         case 11 -> 57;
         case 12 -> 6;
         case 13 -> 16;
         case 14 -> 44;
         case 15 -> 51;
         case 16 -> 46;
         case 17 -> 7;
         case 18 -> 37;
         case 19 -> 35;
         case 20 -> 4;
         case 21 -> 12;
         case 22 -> 34;
         case 23 -> 10;
         case 24 -> 56;
         case 25 -> 63;
         case 26 -> 54;
         case 27 -> 23;
         case 28 -> 15;
         case 29 -> 58;
         case 30 -> 31;
         case 31 -> 19;
         case 32 -> 24;
         case 33 -> 32;
         case 34 -> 41;
         case 35 -> 11;
         case 36 -> 29;
         case 37 -> 38;
         case 38 -> 9;
         case 39 -> 60;
         case 40 -> 61;
         case 41 -> 52;
         case 42 -> 43;
         case 43 -> 5;
         case 44 -> 36;
         case 45 -> 59;
         case 46 -> 62;
         case 47 -> 55;
         case 48 -> 50;
         case 49 -> 27;
         case 50 -> 8;
         case 51 -> 45;
         case 52 -> 30;
         case 53 -> 47;
         case 54 -> 28;
         case 55 -> 53;
         case 56 -> 26;
         case 57 -> 39;
         case 58 -> 25;
         case 59 -> 48;
         case 60 -> 20;
         case 61 -> 1;
         case 62 -> 22;
         default -> 21;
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

      p[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      n[0] = "k\u000e|$";
      n[1] = boolean.class;
      p[1] = "java/lang/Boolean";
      n[2] = "8|#+";
      n[3] = "@)8\u001as\t5\t3\u0015bFT\u00078\u001ef\u001c ";
      n[4] = void.class;
      p[4] = "java/lang/Void";
      n[5] = "e)>|";
      n[6] = "C\rs\u0016&\u0017H\u0002bYA\u0017E\tb\u0016d(]\rq\u0012M\u0003J\tu\u0003a\u0014G";
      n[7] = "\u007f+nNT7\n\u000beAExk\u0005nJA\"\u001f";
      n[8] = "`\u001e\u0006AT8\u0015>\rNEwt0\u0006EA-\u0000";
      n[9] = "ri4*-]\u0007I?%<\u0012fG4.8H\u0012";
      n[10] = long.class;
      p[10] = "java/lang/Long";
      n[11] = "$*bZ\u0001SQ\niU\u0010\u001c0\u0004b^\u0014FD";
      n[12] = "Y\u001e8!\u0016g,>3.\u0007(M08%\u0003r9";
      n[13] = "`Grl";
      n[14] = "!\u001a`\u001f]\rT:k\u0010LB54`\u001bH\u0018A";
      n[15] = "rCT\u000f'\u000f\u0007c_\u00006@fmT\u000b2\u001a\u0012";
      n[16] = "\"\u0013~*[:W3u%Ju6=~.N/B";
      n[17] = "\u0006s\u0001\u000fs&sS\n\u0000bi\u0012]\u0001\u000bf3f";
      n[18] = "\u0018kfJ\u001c2\u0013dw\u0005}<\u0018os_";
      n[19] = "W&\u0015h\u001f'Tu\u0016\u0002\u0002\u0018@t\u000b2\u0001%BiU\u0002";
      n[20] = "\u001dq\u0007`BX@4\u0003z2K&d[}]E\u001d7\u0016hN4[m\u00043W\tYpZ\u0003";
      n[21] = "J\u0013U\u0016\nEB\u000b\u0018\u000fpws]\r\u0018\u001c^MYT\u0002O";
      n[22] = "\u0004{?\u000f\u001e\u0007Y>;\u0015n/?nc\u0012\u0001\u001a\u0004=.\u0007\u0012kBg<\\\u000bV@zbl";
      n[23] = "Xc'^\\a\u0005&#D,`cv{CC|X%6VP\rYf.F\u001dfRz<\u0004,";
      n[24] = "Mb=(j\u000b\u000ezx2PY|iz7?AG:7\",0Cf.%7\u000eG?4vP";
      n[25] = "\f$bk\u0006.O<'q<W=/%tSd\u0006|ha@\u0015\u0007?pq\r~\f#b3<";
      n[26] = "?\u000e`Sq/bKdI\u0001\u0013\u0004\raP1&9\u000f|\u000e\u0001y\u007f\u001ax\u0001jrc\b:0";
      n[27] = "C\u0000E\u0005A\u001dK\u0018\b\u001c;\u001bz\u001aF\u001eT\u0010AI\u000b\u000bGa@\n\u0013\u001b\n\nK\u0016\u0001Y;";
      n[28] = "\\Ec#xe_\u0016`InZK\u0017}yfgI\n#I";
      n[29] = "Gd^\u0017c~\u001a!Z\r\u0013u|q\u0002\n|cG\"O\u001fo\u0012\u0001x]Dv/\u0003e\u0003t";
      n[30] = "OS0\u0017\u00165\fKu\r,j~Xw\bC\u007fE\u000b:\u001dP\u000eDH\"\r\u001deOT0O,";
      n[31] = "\u0003<HHdB^yLR\u0014D8~BYyOF=\u0016\u001bq.\u0004+YFuPG\u007f\u001bN\u0014";
      n[32] = "G7b3`\u0016\u001arf)\u0010\u0014|\">.\u007f\u000bGqs;lz\u0001+a`uG\u00036?P";
      n[33] = "\u0006\u0013%G\u0014\u0003[V!]d\u0006=\u0006yZ\u000b\u001e\u0006U4O\u0018o\u0007\u0016,_U\u0004\f\n>\u001dd";
      n[34] = "z9\u000e\f\u001c\u001d'|\n\u0016l\u001eAv\r\u0017\rKz5\u0015R\u0017";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4], false, V5.class.getClassLoader());
            n[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            n[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  n[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1303455897106331L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = p[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            n[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1303455897106331L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  n[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1303455897106331L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'f' && var8 != 'h' && var8 != 204 && var8 != 'd') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)n[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'E') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)n[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/V5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
