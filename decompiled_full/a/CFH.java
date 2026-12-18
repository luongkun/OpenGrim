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

public class CFH {
   private static final double B = 1.0E-7;
   private static final long a = odd.wb(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[7];
   private static final String[] f = new String[7];

   public static boolean J(W5 var0, mz var1, mz var2) {
      long var3 = a ^ 122207569424913L;
      long var5 = var3 ^ 59269056262204L;
      AY[] var7 = b<"ý">(2824903879590003687L, var3);

      try {
         Object[] var10006 = new Object[]{null, null, var1, var2, true};
         var10006[1] = var5;
         var10006[0] = var0;
         double var9;
         int var10000 = (var9 = d(var10006) - 1.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
         if (var7 != null) {
            return (boolean)var10000;
         }

         if (var10000 < 0) {
            return true;
         }
      } catch (Pl var8) {
         throw b<"ý">(var8, 2825147925607047119L, var3);
      }

      return false;
   }

   static double d(Object[] param0) {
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
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast a/mz
      // 011: astore 5
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast a/mz
      // 019: astore 6
      // 01b: dup
      // 01c: bipush 4
      // 01d: aaload
      // 01e: checkcast java/lang/Boolean
      // 021: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 024: istore 3
      // 025: dup
      // 026: bipush 0
      // 027: aaload
      // 028: checkcast a/W5
      // 02b: astore 4
      // 02d: pop
      // 02e: getstatic a/CFH.a J
      // 031: lload 1
      // 032: lxor
      // 033: lstore 1
      // 034: lload 1
      // 035: dup2
      // 036: ldc2_w 139455572011878
      // 039: lxor
      // 03a: lstore 7
      // 03c: pop2
      // 03d: dconst_1
      // 03e: dstore 10
      // 040: ldc2_w -4455178136066775297
      // 043: lload 1
      // 044: invokedynamic ý (JJ)[La/AY; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: aload 6
      // 04b: getfield a/mz.l D
      // 04e: aload 5
      // 050: getfield a/mz.l D
      // 053: dsub
      // 054: dstore 12
      // 056: astore 9
      // 058: aload 6
      // 05a: getfield a/mz.W D
      // 05d: aload 5
      // 05f: getfield a/mz.W D
      // 062: dsub
      // 063: dstore 14
      // 065: aload 6
      // 067: getfield a/mz.T D
      // 06a: aload 5
      // 06c: getfield a/mz.T D
      // 06f: dsub
      // 070: dstore 16
      // 072: dload 12
      // 074: aload 9
      // 076: ifnonnull 15f
      // 079: ldc2_w 1.0E-7
      // 07c: dcmpl
      // 07d: ifle 150
      // 080: goto 08d
      // 083: ldc2_w -4454934024689829161
      // 086: lload 1
      // 087: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: dload 10
      // 08f: lload 1
      // 090: lconst_1
      // 091: lcmp
      // 092: iflt 152
      // 095: lload 7
      // 097: dload 12
      // 099: dload 14
      // 09b: dload 16
      // 09d: aload 4
      // 09f: getfield a/W5.Z D
      // 0a2: aload 4
      // 0a4: getfield a/W5.p D
      // 0a7: aload 4
      // 0a9: getfield a/W5.I D
      // 0ac: aload 4
      // 0ae: getfield a/W5.c D
      // 0b1: aload 4
      // 0b3: getfield a/W5.D D
      // 0b6: aload 5
      // 0b8: getfield a/mz.l D
      // 0bb: aload 5
      // 0bd: getfield a/mz.W D
      // 0c0: aload 5
      // 0c2: getfield a/mz.T D
      // 0c5: bipush 13
      // 0c7: anewarray 4
      // 0ca: dup_x2
      // 0cb: dup_x2
      // 0cc: pop
      // 0cd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d0: bipush 12
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x2
      // 0d5: dup_x2
      // 0d6: pop
      // 0d7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0da: bipush 11
      // 0dc: swap
      // 0dd: aastore
      // 0de: dup_x2
      // 0df: dup_x2
      // 0e0: pop
      // 0e1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e4: bipush 10
      // 0e6: swap
      // 0e7: aastore
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ee: bipush 9
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x2
      // 0f3: dup_x2
      // 0f4: pop
      // 0f5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f8: bipush 8
      // 0fa: swap
      // 0fb: aastore
      // 0fc: dup_x2
      // 0fd: dup_x2
      // 0fe: pop
      // 0ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 102: bipush 7
      // 104: swap
      // 105: aastore
      // 106: dup_x2
      // 107: dup_x2
      // 108: pop
      // 109: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 10c: bipush 6
      // 10e: swap
      // 10f: aastore
      // 110: dup_x2
      // 111: dup_x2
      // 112: pop
      // 113: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 116: bipush 5
      // 117: swap
      // 118: aastore
      // 119: dup_x2
      // 11a: dup_x2
      // 11b: pop
      // 11c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 11f: bipush 4
      // 120: swap
      // 121: aastore
      // 122: dup_x2
      // 123: dup_x2
      // 124: pop
      // 125: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 128: bipush 3
      // 129: swap
      // 12a: aastore
      // 12b: dup_x2
      // 12c: dup_x2
      // 12d: pop
      // 12e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 131: bipush 2
      // 132: swap
      // 133: aastore
      // 134: dup_x2
      // 135: dup_x2
      // 136: pop
      // 137: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13a: bipush 1
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x2
      // 13e: dup_x2
      // 13f: pop
      // 140: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 143: bipush 0
      // 144: swap
      // 145: aastore
      // 146: invokestatic a/CFH.g ([Ljava/lang/Object;)D
      // 149: dstore 10
      // 14b: aload 9
      // 14d: ifnull 236
      // 150: dload 12
      // 152: goto 15f
      // 155: ldc2_w -4454934024689829161
      // 158: lload 1
      // 159: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: ldc2_w -1.0E-7
      // 162: dcmpg
      // 163: lconst_1
      // 164: lload 1
      // 165: lcmp
      // 166: ifge 237
      // 169: aload 9
      // 16b: ifnonnull 237
      // 16e: ifge 236
      // 171: goto 17e
      // 174: ldc2_w -4454934024689829161
      // 177: lload 1
      // 178: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: dload 10
      // 180: lload 7
      // 182: dload 12
      // 184: dload 14
      // 186: dload 16
      // 188: aload 4
      // 18a: getfield a/W5.U D
      // 18d: aload 4
      // 18f: getfield a/W5.p D
      // 192: aload 4
      // 194: getfield a/W5.I D
      // 197: aload 4
      // 199: getfield a/W5.c D
      // 19c: aload 4
      // 19e: getfield a/W5.D D
      // 1a1: aload 5
      // 1a3: getfield a/mz.l D
      // 1a6: aload 5
      // 1a8: getfield a/mz.W D
      // 1ab: aload 5
      // 1ad: getfield a/mz.T D
      // 1b0: bipush 13
      // 1b2: anewarray 4
      // 1b5: dup_x2
      // 1b6: dup_x2
      // 1b7: pop
      // 1b8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1bb: bipush 12
      // 1bd: swap
      // 1be: aastore
      // 1bf: dup_x2
      // 1c0: dup_x2
      // 1c1: pop
      // 1c2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c5: bipush 11
      // 1c7: swap
      // 1c8: aastore
      // 1c9: dup_x2
      // 1ca: dup_x2
      // 1cb: pop
      // 1cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1cf: bipush 10
      // 1d1: swap
      // 1d2: aastore
      // 1d3: dup_x2
      // 1d4: dup_x2
      // 1d5: pop
      // 1d6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d9: bipush 9
      // 1db: swap
      // 1dc: aastore
      // 1dd: dup_x2
      // 1de: dup_x2
      // 1df: pop
      // 1e0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1e3: bipush 8
      // 1e5: swap
      // 1e6: aastore
      // 1e7: dup_x2
      // 1e8: dup_x2
      // 1e9: pop
      // 1ea: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ed: bipush 7
      // 1ef: swap
      // 1f0: aastore
      // 1f1: dup_x2
      // 1f2: dup_x2
      // 1f3: pop
      // 1f4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f7: bipush 6
      // 1f9: swap
      // 1fa: aastore
      // 1fb: dup_x2
      // 1fc: dup_x2
      // 1fd: pop
      // 1fe: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 201: bipush 5
      // 202: swap
      // 203: aastore
      // 204: dup_x2
      // 205: dup_x2
      // 206: pop
      // 207: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 20a: bipush 4
      // 20b: swap
      // 20c: aastore
      // 20d: dup_x2
      // 20e: dup_x2
      // 20f: pop
      // 210: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 213: bipush 3
      // 214: swap
      // 215: aastore
      // 216: dup_x2
      // 217: dup_x2
      // 218: pop
      // 219: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 21c: bipush 2
      // 21d: swap
      // 21e: aastore
      // 21f: dup_x2
      // 220: dup_x2
      // 221: pop
      // 222: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 225: bipush 1
      // 226: swap
      // 227: aastore
      // 228: dup_x2
      // 229: dup_x2
      // 22a: pop
      // 22b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 22e: bipush 0
      // 22f: swap
      // 230: aastore
      // 231: invokestatic a/CFH.g ([Ljava/lang/Object;)D
      // 234: dstore 10
      // 236: iload 3
      // 237: aload 9
      // 239: ifnonnull 2a5
      // 23c: ifeq 287
      // 23f: goto 24c
      // 242: ldc2_w -4454934024689829161
      // 245: lload 1
      // 246: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: athrow
      // 24c: dload 10
      // 24e: lload 1
      // 24f: ldc2_w -2935828411414474710
      // 252: lcmp
      // 253: ifle 289
      // 256: aload 9
      // 258: ifnonnull 289
      // 25b: goto 268
      // 25e: ldc2_w -4454934024689829161
      // 261: lload 1
      // 262: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: athrow
      // 268: dconst_1
      // 269: dcmpg
      // 26a: ifge 287
      // 26d: goto 27a
      // 270: ldc2_w -4454934024689829161
      // 273: lload 1
      // 274: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: athrow
      // 27a: dload 10
      // 27c: dreturn
      // 27d: ldc2_w -4454934024689829161
      // 280: lload 1
      // 281: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: athrow
      // 287: dload 14
      // 289: ldc2_w 1.0E-7
      // 28c: lconst_1
      // 28d: lload 1
      // 28e: lcmp
      // 28f: ifgt 37d
      // 292: aload 9
      // 294: ifnonnull 37d
      // 297: dcmpl
      // 298: goto 2a5
      // 29b: ldc2_w -4454934024689829161
      // 29e: lload 1
      // 29f: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: athrow
      // 2a5: ifle 36b
      // 2a8: dload 10
      // 2aa: lload 1
      // 2ab: lconst_1
      // 2ac: lcmp
      // 2ad: ifle 36d
      // 2b0: lload 7
      // 2b2: dload 14
      // 2b4: dload 16
      // 2b6: dload 12
      // 2b8: aload 4
      // 2ba: getfield a/W5.p D
      // 2bd: aload 4
      // 2bf: getfield a/W5.c D
      // 2c2: aload 4
      // 2c4: getfield a/W5.D D
      // 2c7: aload 4
      // 2c9: getfield a/W5.Z D
      // 2cc: aload 4
      // 2ce: getfield a/W5.U D
      // 2d1: aload 5
      // 2d3: getfield a/mz.W D
      // 2d6: aload 5
      // 2d8: getfield a/mz.T D
      // 2db: aload 5
      // 2dd: getfield a/mz.l D
      // 2e0: bipush 13
      // 2e2: anewarray 4
      // 2e5: dup_x2
      // 2e6: dup_x2
      // 2e7: pop
      // 2e8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2eb: bipush 12
      // 2ed: swap
      // 2ee: aastore
      // 2ef: dup_x2
      // 2f0: dup_x2
      // 2f1: pop
      // 2f2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2f5: bipush 11
      // 2f7: swap
      // 2f8: aastore
      // 2f9: dup_x2
      // 2fa: dup_x2
      // 2fb: pop
      // 2fc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ff: bipush 10
      // 301: swap
      // 302: aastore
      // 303: dup_x2
      // 304: dup_x2
      // 305: pop
      // 306: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 309: bipush 9
      // 30b: swap
      // 30c: aastore
      // 30d: dup_x2
      // 30e: dup_x2
      // 30f: pop
      // 310: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 313: bipush 8
      // 315: swap
      // 316: aastore
      // 317: dup_x2
      // 318: dup_x2
      // 319: pop
      // 31a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 31d: bipush 7
      // 31f: swap
      // 320: aastore
      // 321: dup_x2
      // 322: dup_x2
      // 323: pop
      // 324: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 327: bipush 6
      // 329: swap
      // 32a: aastore
      // 32b: dup_x2
      // 32c: dup_x2
      // 32d: pop
      // 32e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 331: bipush 5
      // 332: swap
      // 333: aastore
      // 334: dup_x2
      // 335: dup_x2
      // 336: pop
      // 337: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 33a: bipush 4
      // 33b: swap
      // 33c: aastore
      // 33d: dup_x2
      // 33e: dup_x2
      // 33f: pop
      // 340: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 343: bipush 3
      // 344: swap
      // 345: aastore
      // 346: dup_x2
      // 347: dup_x2
      // 348: pop
      // 349: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 34c: bipush 2
      // 34d: swap
      // 34e: aastore
      // 34f: dup_x2
      // 350: dup_x2
      // 351: pop
      // 352: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 355: bipush 1
      // 356: swap
      // 357: aastore
      // 358: dup_x2
      // 359: dup_x2
      // 35a: pop
      // 35b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 35e: bipush 0
      // 35f: swap
      // 360: aastore
      // 361: invokestatic a/CFH.g ([Ljava/lang/Object;)D
      // 364: dstore 10
      // 366: aload 9
      // 368: ifnull 44b
      // 36b: dload 14
      // 36d: ldc2_w -1.0E-7
      // 370: goto 37d
      // 373: ldc2_w -4454934024689829161
      // 376: lload 1
      // 377: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: athrow
      // 37d: dcmpg
      // 37e: aload 9
      // 380: ifnonnull 44c
      // 383: ifge 44b
      // 386: goto 393
      // 389: ldc2_w -4454934024689829161
      // 38c: lload 1
      // 38d: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 392: athrow
      // 393: dload 10
      // 395: lload 7
      // 397: dload 14
      // 399: dload 16
      // 39b: dload 12
      // 39d: aload 4
      // 39f: getfield a/W5.I D
      // 3a2: aload 4
      // 3a4: getfield a/W5.c D
      // 3a7: aload 4
      // 3a9: getfield a/W5.D D
      // 3ac: aload 4
      // 3ae: getfield a/W5.Z D
      // 3b1: aload 4
      // 3b3: getfield a/W5.U D
      // 3b6: aload 5
      // 3b8: getfield a/mz.W D
      // 3bb: aload 5
      // 3bd: getfield a/mz.T D
      // 3c0: aload 5
      // 3c2: getfield a/mz.l D
      // 3c5: bipush 13
      // 3c7: anewarray 4
      // 3ca: dup_x2
      // 3cb: dup_x2
      // 3cc: pop
      // 3cd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3d0: bipush 12
      // 3d2: swap
      // 3d3: aastore
      // 3d4: dup_x2
      // 3d5: dup_x2
      // 3d6: pop
      // 3d7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3da: bipush 11
      // 3dc: swap
      // 3dd: aastore
      // 3de: dup_x2
      // 3df: dup_x2
      // 3e0: pop
      // 3e1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3e4: bipush 10
      // 3e6: swap
      // 3e7: aastore
      // 3e8: dup_x2
      // 3e9: dup_x2
      // 3ea: pop
      // 3eb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3ee: bipush 9
      // 3f0: swap
      // 3f1: aastore
      // 3f2: dup_x2
      // 3f3: dup_x2
      // 3f4: pop
      // 3f5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3f8: bipush 8
      // 3fa: swap
      // 3fb: aastore
      // 3fc: dup_x2
      // 3fd: dup_x2
      // 3fe: pop
      // 3ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 402: bipush 7
      // 404: swap
      // 405: aastore
      // 406: dup_x2
      // 407: dup_x2
      // 408: pop
      // 409: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 40c: bipush 6
      // 40e: swap
      // 40f: aastore
      // 410: dup_x2
      // 411: dup_x2
      // 412: pop
      // 413: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 416: bipush 5
      // 417: swap
      // 418: aastore
      // 419: dup_x2
      // 41a: dup_x2
      // 41b: pop
      // 41c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 41f: bipush 4
      // 420: swap
      // 421: aastore
      // 422: dup_x2
      // 423: dup_x2
      // 424: pop
      // 425: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 428: bipush 3
      // 429: swap
      // 42a: aastore
      // 42b: dup_x2
      // 42c: dup_x2
      // 42d: pop
      // 42e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 431: bipush 2
      // 432: swap
      // 433: aastore
      // 434: dup_x2
      // 435: dup_x2
      // 436: pop
      // 437: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 43a: bipush 1
      // 43b: swap
      // 43c: aastore
      // 43d: dup_x2
      // 43e: dup_x2
      // 43f: pop
      // 440: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 443: bipush 0
      // 444: swap
      // 445: aastore
      // 446: invokestatic a/CFH.g ([Ljava/lang/Object;)D
      // 449: dstore 10
      // 44b: iload 3
      // 44c: dup
      // 44d: istore 18
      // 44f: aload 9
      // 451: ifnonnull 49e
      // 454: ifeq 481
      // 457: goto 464
      // 45a: ldc2_w -4454934024689829161
      // 45d: lload 1
      // 45e: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 463: athrow
      // 464: iload 18
      // 466: lload 1
      // 467: lconst_0
      // 468: lcmp
      // 469: ifle 491
      // 46c: sipush 9714
      // 46f: ldc2_w 5285879751148723977
      // 472: lload 1
      // 473: lxor
      // 474: invokedynamic v (IJ)I bsm=a/CFH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 479: ixor
      // 47a: istore 19
      // 47c: aload 9
      // 47e: ifnull 737
      // 481: iload 18
      // 483: sipush 21191
      // 486: ldc2_w 3878717424002705469
      // 489: lload 1
      // 48a: lxor
      // 48b: invokedynamic v (IJ)I bsm=a/CFH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: ixor
      // 491: goto 49e
      // 494: ldc2_w -4454934024689829161
      // 497: lload 1
      // 498: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49d: athrow
      // 49e: istore 19
      // 4a0: lload 1
      // 4a1: lconst_0
      // 4a2: lcmp
      // 4a3: ifle 4ab
      // 4a6: aload 9
      // 4a8: ifnull 737
      // 4ab: dload 10
      // 4ad: dconst_1
      // 4ae: aload 9
      // 4b0: ifnonnull 4e9
      // 4b3: lload 1
      // 4b4: lconst_1
      // 4b5: lcmp
      // 4b6: iflt 610
      // 4b9: goto 4c6
      // 4bc: ldc2_w -4454934024689829161
      // 4bf: lload 1
      // 4c0: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c5: athrow
      // 4c6: dcmpg
      // 4c7: ifge 4e4
      // 4ca: goto 4d7
      // 4cd: ldc2_w -4454934024689829161
      // 4d0: lload 1
      // 4d1: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d6: athrow
      // 4d7: dload 10
      // 4d9: dreturn
      // 4da: ldc2_w -4454934024689829161
      // 4dd: lload 1
      // 4de: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e3: athrow
      // 4e4: dload 16
      // 4e6: ldc2_w 1.0E-7
      // 4e9: dcmpl
      // 4ea: lconst_0
      // 4eb: lload 1
      // 4ec: lcmp
      // 4ed: ifge 4fe
      // 4f0: aload 9
      // 4f2: ifnonnull 53b
      // 4f5: dup
      // 4f6: lconst_1
      // 4f7: lload 1
      // 4f8: lcmp
      // 4f9: ifge 52d
      // 4fc: istore 18
      // 4fe: ifle 51e
      // 501: iload 18
      // 503: lconst_1
      // 504: lload 1
      // 505: lcmp
      // 506: ifgt 74a
      // 509: sipush 13013
      // 50c: ldc2_w 6965929013456947241
      // 50f: lload 1
      // 510: lxor
      // 511: invokedynamic v (IJ)I bsm=a/CFH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 516: ixor
      // 517: istore 19
      // 519: aload 9
      // 51b: ifnull 737
      // 51e: iload 18
      // 520: sipush 30520
      // 523: ldc2_w 8314842341470834112
      // 526: lload 1
      // 527: lxor
      // 528: invokedynamic v (IJ)I bsm=a/CFH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52d: ixor
      // 52e: goto 53b
      // 531: ldc2_w -4454934024689829161
      // 534: lload 1
      // 535: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53a: athrow
      // 53b: istore 19
      // 53d: lconst_1
      // 53e: lload 1
      // 53f: lcmp
      // 540: ifge 600
      // 543: aload 9
      // 545: ifnull 737
      // 548: dload 10
      // 54a: lload 7
      // 54c: dload 16
      // 54e: dload 12
      // 550: dload 14
      // 552: aload 4
      // 554: getfield a/W5.c D
      // 557: aload 4
      // 559: getfield a/W5.Z D
      // 55c: aload 4
      // 55e: getfield a/W5.U D
      // 561: aload 4
      // 563: getfield a/W5.p D
      // 566: aload 4
      // 568: getfield a/W5.I D
      // 56b: aload 5
      // 56d: getfield a/mz.T D
      // 570: aload 5
      // 572: getfield a/mz.l D
      // 575: aload 5
      // 577: getfield a/mz.W D
      // 57a: bipush 13
      // 57c: anewarray 4
      // 57f: dup_x2
      // 580: dup_x2
      // 581: pop
      // 582: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 585: bipush 12
      // 587: swap
      // 588: aastore
      // 589: dup_x2
      // 58a: dup_x2
      // 58b: pop
      // 58c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 58f: bipush 11
      // 591: swap
      // 592: aastore
      // 593: dup_x2
      // 594: dup_x2
      // 595: pop
      // 596: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 599: bipush 10
      // 59b: swap
      // 59c: aastore
      // 59d: dup_x2
      // 59e: dup_x2
      // 59f: pop
      // 5a0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5a3: bipush 9
      // 5a5: swap
      // 5a6: aastore
      // 5a7: dup_x2
      // 5a8: dup_x2
      // 5a9: pop
      // 5aa: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5ad: bipush 8
      // 5af: swap
      // 5b0: aastore
      // 5b1: dup_x2
      // 5b2: dup_x2
      // 5b3: pop
      // 5b4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5b7: bipush 7
      // 5b9: swap
      // 5ba: aastore
      // 5bb: dup_x2
      // 5bc: dup_x2
      // 5bd: pop
      // 5be: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5c1: bipush 6
      // 5c3: swap
      // 5c4: aastore
      // 5c5: dup_x2
      // 5c6: dup_x2
      // 5c7: pop
      // 5c8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5cb: bipush 5
      // 5cc: swap
      // 5cd: aastore
      // 5ce: dup_x2
      // 5cf: dup_x2
      // 5d0: pop
      // 5d1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5d4: bipush 4
      // 5d5: swap
      // 5d6: aastore
      // 5d7: dup_x2
      // 5d8: dup_x2
      // 5d9: pop
      // 5da: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5dd: bipush 3
      // 5de: swap
      // 5df: aastore
      // 5e0: dup_x2
      // 5e1: dup_x2
      // 5e2: pop
      // 5e3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5e6: bipush 2
      // 5e7: swap
      // 5e8: aastore
      // 5e9: dup_x2
      // 5ea: dup_x2
      // 5eb: pop
      // 5ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ef: bipush 1
      // 5f0: swap
      // 5f1: aastore
      // 5f2: dup_x2
      // 5f3: dup_x2
      // 5f4: pop
      // 5f5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5f8: bipush 0
      // 5f9: swap
      // 5fa: aastore
      // 5fb: invokestatic a/CFH.g ([Ljava/lang/Object;)D
      // 5fe: dstore 10
      // 600: aload 9
      // 602: ifnull 734
      // 605: dload 16
      // 607: lconst_1
      // 608: lload 1
      // 609: lcmp
      // 60a: ifgt 736
      // 60d: ldc2_w -1.0E-7
      // 610: dcmpg
      // 611: dup
      // 612: aload 9
      // 614: ifnonnull 66e
      // 617: lload 1
      // 618: lconst_1
      // 619: lcmp
      // 61a: iflt 749
      // 61d: goto 62a
      // 620: ldc2_w -4454934024689829161
      // 623: lload 1
      // 624: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 629: athrow
      // 62a: istore 18
      // 62c: lload 1
      // 62d: lconst_0
      // 62e: lcmp
      // 62f: iflt 654
      // 632: ifge 652
      // 635: iload 18
      // 637: sipush 2242
      // 63a: ldc2_w 1731019691794559547
      // 63d: lconst_1
      // 63e: lload 1
      // 63f: lcmp
      // 640: ifgt 744
      // 643: lload 1
      // 644: lxor
      // 645: invokedynamic v (IJ)I bsm=a/CFH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64a: ixor
      // 64b: istore 19
      // 64d: aload 9
      // 64f: ifnull 737
      // 652: iload 18
      // 654: sipush 11877
      // 657: ldc2_w 6833466089450132632
      // 65a: lload 1
      // 65b: lxor
      // 65c: invokedynamic v (IJ)I bsm=a/CFH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 661: goto 66e
      // 664: ldc2_w -4454934024689829161
      // 667: lload 1
      // 668: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66d: athrow
      // 66e: ixor
      // 66f: lload 1
      // 670: lconst_1
      // 671: lcmp
      // 672: ifle 74a
      // 675: istore 19
      // 677: aload 9
      // 679: ifnull 737
      // 67c: dload 10
      // 67e: lload 7
      // 680: dload 16
      // 682: dload 12
      // 684: dload 14
      // 686: aload 4
      // 688: getfield a/W5.D D
      // 68b: aload 4
      // 68d: getfield a/W5.Z D
      // 690: aload 4
      // 692: getfield a/W5.U D
      // 695: aload 4
      // 697: getfield a/W5.p D
      // 69a: aload 4
      // 69c: getfield a/W5.I D
      // 69f: aload 5
      // 6a1: getfield a/mz.T D
      // 6a4: aload 5
      // 6a6: getfield a/mz.l D
      // 6a9: aload 5
      // 6ab: getfield a/mz.W D
      // 6ae: bipush 13
      // 6b0: anewarray 4
      // 6b3: dup_x2
      // 6b4: dup_x2
      // 6b5: pop
      // 6b6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6b9: bipush 12
      // 6bb: swap
      // 6bc: aastore
      // 6bd: dup_x2
      // 6be: dup_x2
      // 6bf: pop
      // 6c0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6c3: bipush 11
      // 6c5: swap
      // 6c6: aastore
      // 6c7: dup_x2
      // 6c8: dup_x2
      // 6c9: pop
      // 6ca: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6cd: bipush 10
      // 6cf: swap
      // 6d0: aastore
      // 6d1: dup_x2
      // 6d2: dup_x2
      // 6d3: pop
      // 6d4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6d7: bipush 9
      // 6d9: swap
      // 6da: aastore
      // 6db: dup_x2
      // 6dc: dup_x2
      // 6dd: pop
      // 6de: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6e1: bipush 8
      // 6e3: swap
      // 6e4: aastore
      // 6e5: dup_x2
      // 6e6: dup_x2
      // 6e7: pop
      // 6e8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6eb: bipush 7
      // 6ed: swap
      // 6ee: aastore
      // 6ef: dup_x2
      // 6f0: dup_x2
      // 6f1: pop
      // 6f2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6f5: bipush 6
      // 6f7: swap
      // 6f8: aastore
      // 6f9: dup_x2
      // 6fa: dup_x2
      // 6fb: pop
      // 6fc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6ff: bipush 5
      // 700: swap
      // 701: aastore
      // 702: dup_x2
      // 703: dup_x2
      // 704: pop
      // 705: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 708: bipush 4
      // 709: swap
      // 70a: aastore
      // 70b: dup_x2
      // 70c: dup_x2
      // 70d: pop
      // 70e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 711: bipush 3
      // 712: swap
      // 713: aastore
      // 714: dup_x2
      // 715: dup_x2
      // 716: pop
      // 717: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 71a: bipush 2
      // 71b: swap
      // 71c: aastore
      // 71d: dup_x2
      // 71e: dup_x2
      // 71f: pop
      // 720: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 723: bipush 1
      // 724: swap
      // 725: aastore
      // 726: dup_x2
      // 727: dup_x2
      // 728: pop
      // 729: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 72c: bipush 0
      // 72d: swap
      // 72e: aastore
      // 72f: invokestatic a/CFH.g ([Ljava/lang/Object;)D
      // 732: dstore 10
      // 734: dload 10
      // 736: dreturn
      // 737: iload 19
      // 739: iload 18
      // 73b: ixor
      // 73c: sipush 21191
      // 73f: ldc2_w 3878717424002705469
      // 742: lload 1
      // 743: lxor
      // 744: invokedynamic v (IJ)I bsm=a/CFH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 749: ixor
      // 74a: tableswitch 38 0 5 -614 -514 -22 -206 -325 -671
      // 770: aconst_null
      // 771: athrow
      // try (63 -> 69): 70 a/Pl
      // try (194 -> 197): 198 a/Pl
      // try (202 -> 211): 212 a/Pl
      // try (333 -> 336): 337 a/Pl
      // try (335 -> 348): 349 a/Pl
      // try (341 -> 356): 357 a/Pl
      // try (353 -> 363): 363 a/Pl
      // try (368 -> 376): 377 a/Pl
      // try (502 -> 506): 507 a/Pl
      // try (511 -> 515): 516 a/Pl
      // try (639 -> 642): 643 a/Pl
      // try (659 -> 668): 669 a/Pl
      // try (678 -> 684): 689 a/Pl
      // try (680 -> 695): 696 a/Pl
      // try (693 -> 702): 702 a/Pl
      // try (734 -> 743): 744 a/Pl
      // try (871 -> 883): 888 a/Pl
      // try (910 -> 918): 919 a/Pl
   }

   private static double g(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 7
      // 004: aaload
      // 005: checkcast java/lang/Double
      // 008: invokevirtual java/lang/Double.doubleValue ()D
      // 00b: dstore 15
      // 00d: dup
      // 00e: bipush 12
      // 010: aaload
      // 011: checkcast java/lang/Double
      // 014: invokevirtual java/lang/Double.doubleValue ()D
      // 017: dstore 25
      // 019: dup
      // 01a: bipush 8
      // 01c: aaload
      // 01d: checkcast java/lang/Double
      // 020: invokevirtual java/lang/Double.doubleValue ()D
      // 023: dstore 17
      // 025: dup
      // 026: bipush 9
      // 028: aaload
      // 029: checkcast java/lang/Double
      // 02c: invokevirtual java/lang/Double.doubleValue ()D
      // 02f: dstore 19
      // 031: dup
      // 032: bipush 4
      // 033: aaload
      // 034: checkcast java/lang/Double
      // 037: invokevirtual java/lang/Double.doubleValue ()D
      // 03a: dstore 9
      // 03c: dup
      // 03d: bipush 0
      // 03e: aaload
      // 03f: checkcast java/lang/Double
      // 042: invokevirtual java/lang/Double.doubleValue ()D
      // 045: dstore 1
      // 046: dup
      // 047: bipush 5
      // 048: aaload
      // 049: checkcast java/lang/Double
      // 04c: invokevirtual java/lang/Double.doubleValue ()D
      // 04f: dstore 11
      // 051: dup
      // 052: bipush 2
      // 053: aaload
      // 054: checkcast java/lang/Double
      // 057: invokevirtual java/lang/Double.doubleValue ()D
      // 05a: dstore 5
      // 05c: dup
      // 05d: bipush 10
      // 05f: aaload
      // 060: checkcast java/lang/Double
      // 063: invokevirtual java/lang/Double.doubleValue ()D
      // 066: dstore 21
      // 068: dup
      // 069: bipush 3
      // 06a: aaload
      // 06b: checkcast java/lang/Double
      // 06e: invokevirtual java/lang/Double.doubleValue ()D
      // 071: dstore 7
      // 073: dup
      // 074: bipush 1
      // 075: aaload
      // 076: checkcast java/lang/Long
      // 079: invokevirtual java/lang/Long.longValue ()J
      // 07c: lstore 3
      // 07d: dup
      // 07e: bipush 6
      // 080: aaload
      // 081: checkcast java/lang/Double
      // 084: invokevirtual java/lang/Double.doubleValue ()D
      // 087: dstore 13
      // 089: dup
      // 08a: bipush 11
      // 08c: aaload
      // 08d: checkcast java/lang/Double
      // 090: invokevirtual java/lang/Double.doubleValue ()D
      // 093: dstore 23
      // 095: pop
      // 096: getstatic a/CFH.a J
      // 099: lload 3
      // 09a: lxor
      // 09b: lstore 3
      // 09c: ldc2_w -4868857189675411267
      // 09f: lload 3
      // 0a0: invokedynamic ý (JJ)[La/AY; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: dload 11
      // 0a7: dload 21
      // 0a9: dsub
      // 0aa: dload 5
      // 0ac: ddiv
      // 0ad: dstore 28
      // 0af: dload 23
      // 0b1: dload 28
      // 0b3: dload 7
      // 0b5: dmul
      // 0b6: dadd
      // 0b7: dstore 30
      // 0b9: astore 27
      // 0bb: dload 25
      // 0bd: dload 28
      // 0bf: dload 9
      // 0c1: dmul
      // 0c2: dadd
      // 0c3: dstore 32
      // 0c5: dconst_0
      // 0c6: aload 27
      // 0c8: ifnonnull 1be
      // 0cb: dload 28
      // 0cd: dcmpg
      // 0ce: ifge 1bd
      // 0d1: goto 0de
      // 0d4: ldc2_w -4868749484174949227
      // 0d7: lload 3
      // 0d8: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: dload 28
      // 0e0: aload 27
      // 0e2: ifnonnull 1be
      // 0e5: goto 0f2
      // 0e8: ldc2_w -4868749484174949227
      // 0eb: lload 3
      // 0ec: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: dload 1
      // 0f3: dcmpg
      // 0f4: ifge 1bd
      // 0f7: goto 104
      // 0fa: ldc2_w -4868749484174949227
      // 0fd: lload 3
      // 0fe: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: dload 13
      // 106: aload 27
      // 108: ifnonnull 1be
      // 10b: goto 118
      // 10e: ldc2_w -4868749484174949227
      // 111: lload 3
      // 112: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: ldc2_w 1.0E-7
      // 11b: dsub
      // 11c: dload 30
      // 11e: dcmpg
      // 11f: ifge 1bd
      // 122: goto 12f
      // 125: ldc2_w -4868749484174949227
      // 128: lload 3
      // 129: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: dload 30
      // 131: aload 27
      // 133: ifnonnull 1be
      // 136: goto 143
      // 139: ldc2_w -4868749484174949227
      // 13c: lload 3
      // 13d: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: dload 15
      // 145: ldc2_w 1.0E-7
      // 148: dadd
      // 149: dcmpg
      // 14a: ifge 1bd
      // 14d: goto 15a
      // 150: ldc2_w -4868749484174949227
      // 153: lload 3
      // 154: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: dload 17
      // 15c: aload 27
      // 15e: ifnonnull 1be
      // 161: goto 16e
      // 164: ldc2_w -4868749484174949227
      // 167: lload 3
      // 168: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: ldc2_w 1.0E-7
      // 171: dsub
      // 172: dload 32
      // 174: dcmpg
      // 175: ifge 1bd
      // 178: goto 185
      // 17b: ldc2_w -4868749484174949227
      // 17e: lload 3
      // 17f: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: dload 32
      // 187: aload 27
      // 189: ifnonnull 1be
      // 18c: goto 199
      // 18f: ldc2_w -4868749484174949227
      // 192: lload 3
      // 193: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: dload 19
      // 19b: ldc2_w 1.0E-7
      // 19e: dadd
      // 19f: dcmpg
      // 1a0: ifge 1bd
      // 1a3: goto 1b0
      // 1a6: ldc2_w -4868749484174949227
      // 1a9: lload 3
      // 1aa: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: dload 28
      // 1b2: dreturn
      // 1b3: ldc2_w -4868749484174949227
      // 1b6: lload 3
      // 1b7: invokedynamic ý (Ljava/lang/Object;JJ)La/Pl; bsm=a/CFH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: dload 1
      // 1be: dreturn
      // try (106 -> 112): 113 a/Pl
      // try (109 -> 120): 121 a/Pl
      // try (117 -> 128): 129 a/Pl
      // try (125 -> 136): 137 a/Pl
      // try (133 -> 146): 147 a/Pl
      // try (141 -> 154): 155 a/Pl
      // try (151 -> 164): 165 a/Pl
      // try (159 -> 172): 173 a/Pl
      // try (169 -> 182): 183 a/Pl
      // try (177 -> 190): 191 a/Pl
      // try (187 -> 200): 201 a/Pl
      // try (195 -> 207): 207 a/Pl
   }

   static {
      a();
      long var0 = a ^ 58742512320061L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[6];
      int var5 = 0;
      String var6 = "£+CuË¶æ\u008cåW»zñ¬Ï¡¾`×\u0012¸q±\u008eüÈÏ{S*\u0011®";
      int var7 = "£+CuË¶æ\u008cåW»zñ¬Ï¡¾`×\u0012¸q±\u008eüÈÏ{S*\u0011®".length();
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

                  var6 = "\u001b´\u0003\rô¹\u00071 ^X\u0088vÜ\u0097\u0080";
                  var7 = "\u001b´\u0003\rô¹\u00071 ^X\u0088vÜ\u0097\u0080".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14548;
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
         throw new RuntimeException("a/CFH", var15);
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
         throw new RuntimeException("a/CFH" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 20;
         case 1 -> 1;
         case 2 -> 38;
         case 3 -> 14;
         case 4 -> 5;
         case 5 -> 41;
         case 6 -> 51;
         case 7 -> 4;
         case 8 -> 12;
         case 9 -> 16;
         case 10 -> 8;
         case 11 -> 31;
         case 12 -> 29;
         case 13 -> 45;
         case 14 -> 40;
         case 15 -> 10;
         case 16 -> 13;
         case 17 -> 6;
         case 18 -> 62;
         case 19 -> 9;
         case 20 -> 32;
         case 21 -> 43;
         case 22 -> 55;
         case 23 -> 47;
         case 24 -> 60;
         case 25 -> 19;
         case 26 -> 34;
         case 27 -> 42;
         case 28 -> 26;
         case 29 -> 36;
         case 30 -> 56;
         case 31 -> 25;
         case 32 -> 49;
         case 33 -> 50;
         case 34 -> 22;
         case 35 -> 37;
         case 36 -> 33;
         case 37 -> 0;
         case 38 -> 63;
         case 39 -> 23;
         case 40 -> 11;
         case 41 -> 39;
         case 42 -> 35;
         case 43 -> 27;
         case 44 -> 28;
         case 45 -> 44;
         case 46 -> 59;
         case 47 -> 7;
         case 48 -> 15;
         case 49 -> 53;
         case 50 -> 48;
         case 51 -> 61;
         case 52 -> 30;
         case 53 -> 54;
         case 54 -> 46;
         case 55 -> 52;
         case 56 -> 58;
         case 57 -> 18;
         case 58 -> 17;
         case 59 -> 3;
         case 60 -> 21;
         case 61 -> 24;
         case 62 -> 2;
         default -> 57;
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
      e[0] = "\u0001hQ<";
      e[1] = "J\u001f\u0017\u0003w\u0018*";
      e[2] = "9\u000f\u0005\u0000\u0015";
      e[3] = "n\u001b,.";
      e[4] = "\u0006\u000f\b4\u001f\u0017\r\u0000\u0019{~\u0019\u0006\u000b\u001d!";
      e[5] = "<W$ilZ3\u0013-\u0018l+sH>b`J=L3\u0018";
      e[6] = "EgYuSE\u0003~Q&b\u0012| Q%\u001a\u001b\u0001cEd\u001d{F`\u0010f\u0002\u0006\u0005tQab";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, CFH.class.getClassLoader());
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
            var12 = b(325351856758923L, 0L);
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
            var23 = b(325351856758923L, 0L);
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
            var23 = b(325351856758923L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Z' && var8 != 170 && var8 != 'n' && var8 != 163) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 253) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 170) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'n') {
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
         throw new RuntimeException("a/CFH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
