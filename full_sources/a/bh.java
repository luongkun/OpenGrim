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
import java.util.function.BiFunction;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public class bh {
   private static final double T = -1.0E-7;
   private static final long a = odd.ub(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static <T, C> T Y(mz param0, mz param1, C param2, BiFunction<C, wX, @Nullable T> param3, Function<C, T> param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/bh.a J
      // 003: ldc2_w 138571318158100
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 5844608030521234343
      // 00c: lload 5
      // 00e: invokedynamic R (JJ)[La/AY; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 7
      // 015: aload 0
      // 016: aload 7
      // 018: ifnonnull 046
      // 01b: aload 1
      // 01c: invokevirtual a/mz.equals (Ljava/lang/Object;)Z
      // 01f: ifeq 047
      // 022: goto 030
      // 025: ldc2_w 5844782966888452286
      // 028: lload 5
      // 02a: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: aload 4
      // 032: aload 2
      // 033: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 038: goto 046
      // 03b: ldc2_w 5844782966888452286
      // 03e: lload 5
      // 040: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: areturn
      // 047: ldc2_w -1.0E-7
      // 04a: aload 1
      // 04b: getfield a/mz.l D
      // 04e: aload 0
      // 04f: getfield a/mz.l D
      // 052: invokestatic a/wK.v (DDD)D
      // 055: dstore 8
      // 057: ldc2_w -1.0E-7
      // 05a: aload 1
      // 05b: getfield a/mz.W D
      // 05e: aload 0
      // 05f: getfield a/mz.W D
      // 062: invokestatic a/wK.v (DDD)D
      // 065: dstore 10
      // 067: ldc2_w -1.0E-7
      // 06a: aload 1
      // 06b: getfield a/mz.T D
      // 06e: aload 0
      // 06f: getfield a/mz.T D
      // 072: invokestatic a/wK.v (DDD)D
      // 075: dstore 12
      // 077: ldc2_w -1.0E-7
      // 07a: aload 0
      // 07b: getfield a/mz.l D
      // 07e: aload 1
      // 07f: getfield a/mz.l D
      // 082: invokestatic a/wK.v (DDD)D
      // 085: dstore 14
      // 087: ldc2_w -1.0E-7
      // 08a: aload 0
      // 08b: getfield a/mz.W D
      // 08e: aload 1
      // 08f: getfield a/mz.W D
      // 092: invokestatic a/wK.v (DDD)D
      // 095: dstore 16
      // 097: ldc2_w -1.0E-7
      // 09a: aload 0
      // 09b: getfield a/mz.T D
      // 09e: aload 1
      // 09f: getfield a/mz.T D
      // 0a2: invokestatic a/wK.v (DDD)D
      // 0a5: dstore 18
      // 0a7: dload 14
      // 0a9: invokestatic java/lang/Math.floor (D)D
      // 0ac: d2i
      // 0ad: istore 20
      // 0af: dload 16
      // 0b1: invokestatic java/lang/Math.floor (D)D
      // 0b4: d2i
      // 0b5: istore 21
      // 0b7: dload 18
      // 0b9: invokestatic java/lang/Math.floor (D)D
      // 0bc: d2i
      // 0bd: istore 22
      // 0bf: new a/wg
      // 0c2: dup
      // 0c3: iload 20
      // 0c5: iload 21
      // 0c7: iload 22
      // 0c9: invokespecial a/wg.<init> (III)V
      // 0cc: astore 23
      // 0ce: aload 3
      // 0cf: aload 2
      // 0d0: aload 23
      // 0d2: invokeinterface java/util/function/BiFunction.apply (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0d7: astore 24
      // 0d9: aload 24
      // 0db: aload 7
      // 0dd: ifnonnull 0f3
      // 0e0: ifnull 0f4
      // 0e3: goto 0f1
      // 0e6: ldc2_w 5844782966888452286
      // 0e9: lload 5
      // 0eb: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aload 24
      // 0f3: areturn
      // 0f4: dload 8
      // 0f6: dload 14
      // 0f8: dsub
      // 0f9: dstore 25
      // 0fb: dload 10
      // 0fd: dload 16
      // 0ff: dsub
      // 100: dstore 27
      // 102: dload 12
      // 104: dload 18
      // 106: dsub
      // 107: dstore 29
      // 109: dload 25
      // 10b: invokestatic a/wK.C (D)I
      // 10e: istore 31
      // 110: dload 27
      // 112: invokestatic a/wK.C (D)I
      // 115: istore 32
      // 117: dload 29
      // 119: invokestatic a/wK.C (D)I
      // 11c: istore 33
      // 11e: iload 31
      // 120: aload 7
      // 122: ifnonnull 149
      // 125: ifne 147
      // 128: goto 136
      // 12b: ldc2_w 5844782966888452286
      // 12e: lload 5
      // 130: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: ldc2_w 1.7976931348623157E308
      // 139: goto 14d
      // 13c: ldc2_w 5844782966888452286
      // 13f: lload 5
      // 141: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: iload 31
      // 149: i2d
      // 14a: dload 25
      // 14c: ddiv
      // 14d: dstore 34
      // 14f: iload 32
      // 151: aload 7
      // 153: ifnonnull 17a
      // 156: ifne 178
      // 159: goto 167
      // 15c: ldc2_w 5844782966888452286
      // 15f: lload 5
      // 161: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: ldc2_w 1.7976931348623157E308
      // 16a: goto 17e
      // 16d: ldc2_w 5844782966888452286
      // 170: lload 5
      // 172: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: iload 32
      // 17a: i2d
      // 17b: dload 27
      // 17d: ddiv
      // 17e: dstore 36
      // 180: iload 33
      // 182: aload 7
      // 184: ifnonnull 1ab
      // 187: ifne 1a9
      // 18a: goto 198
      // 18d: ldc2_w 5844782966888452286
      // 190: lload 5
      // 192: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: ldc2_w 1.7976931348623157E308
      // 19b: goto 1af
      // 19e: ldc2_w 5844782966888452286
      // 1a1: lload 5
      // 1a3: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: iload 33
      // 1ab: i2d
      // 1ac: dload 29
      // 1ae: ddiv
      // 1af: dstore 38
      // 1b1: dload 34
      // 1b3: iload 31
      // 1b5: ifle 1cd
      // 1b8: dconst_1
      // 1b9: dload 14
      // 1bb: invokestatic a/wK.F (D)D
      // 1be: dsub
      // 1bf: goto 1d2
      // 1c2: ldc2_w 5844782966888452286
      // 1c5: lload 5
      // 1c7: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: athrow
      // 1cd: dload 14
      // 1cf: invokestatic a/wK.F (D)D
      // 1d2: dmul
      // 1d3: dstore 40
      // 1d5: dload 36
      // 1d7: iload 32
      // 1d9: ifle 1f1
      // 1dc: dconst_1
      // 1dd: dload 16
      // 1df: invokestatic a/wK.F (D)D
      // 1e2: dsub
      // 1e3: goto 1f6
      // 1e6: ldc2_w 5844782966888452286
      // 1e9: lload 5
      // 1eb: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: athrow
      // 1f1: dload 16
      // 1f3: invokestatic a/wK.F (D)D
      // 1f6: dmul
      // 1f7: dstore 42
      // 1f9: dload 38
      // 1fb: iload 33
      // 1fd: ifle 215
      // 200: dconst_1
      // 201: dload 18
      // 203: invokestatic a/wK.F (D)D
      // 206: dsub
      // 207: goto 21a
      // 20a: ldc2_w 5844782966888452286
      // 20d: lload 5
      // 20f: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: athrow
      // 215: dload 18
      // 217: invokestatic a/wK.F (D)D
      // 21a: dmul
      // 21b: dstore 44
      // 21d: dload 40
      // 21f: dconst_1
      // 220: dcmpg
      // 221: ifle 279
      // 224: dload 42
      // 226: aload 7
      // 228: ifnonnull 289
      // 22b: dconst_1
      // 22c: aload 7
      // 22e: ifnonnull 28b
      // 231: goto 23f
      // 234: ldc2_w 5844782966888452286
      // 237: lload 5
      // 239: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: athrow
      // 23f: dcmpg
      // 240: ifle 279
      // 243: goto 251
      // 246: ldc2_w 5844782966888452286
      // 249: lload 5
      // 24b: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: athrow
      // 251: dload 44
      // 253: dconst_1
      // 254: aload 7
      // 256: ifnonnull 28b
      // 259: goto 267
      // 25c: ldc2_w 5844782966888452286
      // 25f: lload 5
      // 261: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: athrow
      // 267: dcmpg
      // 268: ifgt 36f
      // 26b: goto 279
      // 26e: ldc2_w 5844782966888452286
      // 271: lload 5
      // 273: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: athrow
      // 279: dload 40
      // 27b: goto 289
      // 27e: ldc2_w 5844782966888452286
      // 281: lload 5
      // 283: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: athrow
      // 289: dload 42
      // 28b: aload 7
      // 28d: ifnonnull 316
      // 290: dcmpg
      // 291: ifge 2f1
      // 294: goto 2a2
      // 297: ldc2_w 5844782966888452286
      // 29a: lload 5
      // 29c: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: athrow
      // 2a2: dload 40
      // 2a4: dload 44
      // 2a6: aload 7
      // 2a8: ifnonnull 2e9
      // 2ab: goto 2b9
      // 2ae: ldc2_w 5844782966888452286
      // 2b1: lload 5
      // 2b3: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: athrow
      // 2b9: dcmpg
      // 2ba: ifge 2de
      // 2bd: goto 2cb
      // 2c0: ldc2_w 5844782966888452286
      // 2c3: lload 5
      // 2c5: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: athrow
      // 2cb: iload 20
      // 2cd: iload 31
      // 2cf: iadd
      // 2d0: istore 20
      // 2d2: aload 7
      // 2d4: dload 40
      // 2d6: dload 34
      // 2d8: dadd
      // 2d9: dstore 40
      // 2db: ifnull 33b
      // 2de: iload 22
      // 2e0: iload 33
      // 2e2: iadd
      // 2e3: istore 22
      // 2e5: dload 44
      // 2e7: dload 38
      // 2e9: dadd
      // 2ea: dstore 44
      // 2ec: aload 7
      // 2ee: ifnull 33b
      // 2f1: dload 42
      // 2f3: aload 7
      // 2f5: ifnonnull 339
      // 2f8: goto 306
      // 2fb: ldc2_w 5844782966888452286
      // 2fe: lload 5
      // 300: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: athrow
      // 306: dload 44
      // 308: goto 316
      // 30b: ldc2_w 5844782966888452286
      // 30e: lload 5
      // 310: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: athrow
      // 316: dcmpg
      // 317: ifge 32d
      // 31a: iload 21
      // 31c: iload 32
      // 31e: iadd
      // 31f: istore 21
      // 321: aload 7
      // 323: dload 42
      // 325: dload 36
      // 327: dadd
      // 328: dstore 42
      // 32a: ifnull 33b
      // 32d: iload 22
      // 32f: iload 33
      // 331: iadd
      // 332: istore 22
      // 334: dload 44
      // 336: dload 38
      // 338: dadd
      // 339: dstore 44
      // 33b: aload 3
      // 33c: aload 2
      // 33d: aload 23
      // 33f: iload 20
      // 341: iload 21
      // 343: iload 22
      // 345: invokevirtual a/wg.n (III)La/wg;
      // 348: invokeinterface java/util/function/BiFunction.apply (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 34d: astore 46
      // 34f: aload 46
      // 351: aload 7
      // 353: ifnonnull 369
      // 356: ifnull 36a
      // 359: goto 367
      // 35c: ldc2_w 5844782966888452286
      // 35f: lload 5
      // 361: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/bh.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: athrow
      // 367: aload 46
      // 369: areturn
      // 36a: aload 7
      // 36c: ifnull 21d
      // 36f: aload 4
      // 371: aload 2
      // 372: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 377: areturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 22): 23 a/Pl
      // try (94 -> 98): 99 a/Pl
      // try (126 -> 130): 131 a/Pl
      // try (129 -> 137): 137 a/Pl
      // try (146 -> 150): 151 a/Pl
      // try (149 -> 157): 157 a/Pl
      // try (166 -> 170): 171 a/Pl
      // try (169 -> 177): 177 a/Pl
      // try (186 -> 194): 194 a/Pl
      // try (202 -> 210): 210 a/Pl
      // try (218 -> 226): 226 a/Pl
      // try (238 -> 244): 245 a/Pl
      // try (241 -> 251): 252 a/Pl
      // try (249 -> 260): 261 a/Pl
      // try (256 -> 267): 268 a/Pl
      // try (265 -> 273): 274 a/Pl
      // try (279 -> 283): 284 a/Pl
      // try (281 -> 292): 293 a/Pl
      // try (288 -> 299): 300 a/Pl
      // try (322 -> 327): 328 a/Pl
      // try (324 -> 333): 334 a/Pl
      // try (367 -> 371): 372 a/Pl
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
         case 0 -> 52;
         case 1 -> 46;
         case 2 -> 58;
         case 3 -> 15;
         case 4 -> 40;
         case 5 -> 27;
         case 6 -> 62;
         case 7 -> 33;
         case 8 -> 56;
         case 9 -> 30;
         case 10 -> 37;
         case 11 -> 18;
         case 12 -> 25;
         case 13 -> 23;
         case 14 -> 16;
         case 15 -> 55;
         case 16 -> 20;
         case 17 -> 43;
         case 18 -> 44;
         case 19 -> 21;
         case 20 -> 61;
         case 21 -> 1;
         case 22 -> 24;
         case 23 -> 17;
         case 24 -> 11;
         case 25 -> 42;
         case 26 -> 13;
         case 27 -> 12;
         case 28 -> 35;
         case 29 -> 63;
         case 30 -> 53;
         case 31 -> 32;
         case 32 -> 2;
         case 33 -> 31;
         case 34 -> 50;
         case 35 -> 34;
         case 36 -> 9;
         case 37 -> 45;
         case 38 -> 38;
         case 39 -> 54;
         case 40 -> 3;
         case 41 -> 4;
         case 42 -> 14;
         case 43 -> 26;
         case 44 -> 60;
         case 45 -> 39;
         case 46 -> 8;
         case 47 -> 22;
         case 48 -> 6;
         case 49 -> 48;
         case 50 -> 41;
         case 51 -> 29;
         case 52 -> 59;
         case 53 -> 28;
         case 54 -> 10;
         case 55 -> 7;
         case 56 -> 47;
         case 57 -> 49;
         case 58 -> 19;
         case 59 -> 57;
         case 60 -> 36;
         case 61 -> 51;
         case 62 -> 5;
         default -> 0;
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
      b[0] = "\u001cuB\u0017";
      b[1] = "\u0011yS#";
      b[2] = "<MD\\";
      b[3] = "\u0007e\u001ec@Ng";
      b[4] = "_\u001cebz<T\u0013t-\u001b2_\u0018pw";
      b[5] = "NQ\nU\u001bOI\u0013T\\qXw\u0011T\u0000HEH\u0017\n^\u001d&";
      b[6] = "\u000bD~w`KU\u0013rL`)\u001cDx&6D\u0006F>Lq\u0011_\u0016|!k\u0013\u0019|";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, bh.class.getClassLoader());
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
            var12 = b(332297134240610L, 0L);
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
            var23 = b(332297134240610L, 0L);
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
            var23 = b(332297134240610L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 170 && var8 != 'f' && var8 != 'M' && var8 != 'j') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'R') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 170) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'f') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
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
         throw new RuntimeException("a/bh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
