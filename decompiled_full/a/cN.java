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

public non-sealed class cN implements IL {
   private final double[] s;
   private final double[] P;
   private final int c;
   private final int x;
   private final double y;
   private final double h;
   private static final long a = odd.PN(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[23];
   private static final String[] g = new String[23];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private cN(double[] var1, double[] var2, long var3) {
      var3 = a ^ var3;
      int var10000 = b<"Ú">(-5700865563709767498L, var3);
      super();
      int var5 = var10000;
      this.s = var1;
      this.P = var2;
      int var6 = 0;

      while (true) {
         if (!(var1[var6 + 1] > var1[var6])) {
            var6++;
            if (var5 == 0) {
               continue;
            }
         }

         do {
            var10000 = var1.length;
            if (1L < var3) {
               int var7 = var10000 - 2;

               label38:
               while (!(var1[var7 + 1] > var1[var7])) {
                  while (true) {
                     try {
                        var10000 = var5;
                        if (var3 > 0L) {
                           if (var5 != 0) {
                              return;
                           }

                           var7--;
                           var10000 = var5;
                        }

                        if (var10000 == 0) {
                           break;
                        }
                     } catch (IllegalArgumentException var8) {
                        throw b<"Ú">(var8, -5700455722000654413L, var3);
                     }

                     if (1L <= var3) {
                        break label38;
                     }
                  }
               }

               this.c = var6;
               this.x = var7;
               this.y = b<"q">(this, new Object[]{var6}, -5700517756398443147L, var3);
               this.h = b<"q">(this, new Object[]{var7}, -5700517756398443147L, var3);
               return;
            }
         } while (var10000 != 0);
      }
   }

   public static cN q(double... param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/cN.a J
      // 003: ldc2_w 52884881704177
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 18922652906518
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w -3852502538126296355
      // 013: lload 1
      // 014: invokedynamic Ú (JJ)I bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: istore 5
      // 01b: aload 0
      // 01c: iload 5
      // 01e: ifne 041
      // 021: arraylength
      // 022: bipush 4
      // 023: if_icmplt 059
      // 026: goto 033
      // 029: ldc2_w -3852631457114839592
      // 02c: lload 1
      // 02d: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: aload 0
      // 034: goto 041
      // 037: ldc2_w -3852631457114839592
      // 03a: lload 1
      // 03b: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: athrow
      // 041: iload 5
      // 043: ifne 070
      // 046: arraylength
      // 047: bipush 2
      // 048: irem
      // 049: ifeq 06f
      // 04c: goto 059
      // 04f: ldc2_w -3852631457114839592
      // 052: lload 1
      // 053: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: new java/lang/IllegalArgumentException
      // 05c: dup
      // 05d: aload 0
      // 05e: arraylength
      // 05f: pop
      // 060: aconst_null
      // 061: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 064: athrow
      // 065: ldc2_w -3852631457114839592
      // 068: lload 1
      // 069: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: aload 0
      // 070: arraylength
      // 071: bipush 2
      // 072: idiv
      // 073: istore 6
      // 075: iload 6
      // 077: newarray 7
      // 079: astore 7
      // 07b: iload 6
      // 07d: newarray 7
      // 07f: astore 8
      // 081: bipush 0
      // 082: istore 9
      // 084: iload 9
      // 086: iload 6
      // 088: if_icmpge 18b
      // 08b: aload 0
      // 08c: bipush 2
      // 08d: iload 9
      // 08f: imul
      // 090: daload
      // 091: dstore 10
      // 093: iload 5
      // 095: ifne 2c4
      // 098: aload 0
      // 099: bipush 2
      // 09a: iload 9
      // 09c: imul
      // 09d: bipush 1
      // 09e: iadd
      // 09f: daload
      // 0a0: dstore 12
      // 0a2: dload 10
      // 0a4: iload 5
      // 0a6: ifne 0cb
      // 0a9: invokestatic java/lang/Double.isFinite (D)Z
      // 0ac: ifeq 0e3
      // 0af: goto 0bc
      // 0b2: ldc2_w -3852631457114839592
      // 0b5: lload 1
      // 0b6: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: dload 12
      // 0be: goto 0cb
      // 0c1: ldc2_w -3852631457114839592
      // 0c4: lload 1
      // 0c5: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: invokestatic java/lang/Double.isFinite (D)Z
      // 0ce: iload 5
      // 0d0: ifne 101
      // 0d3: ifne 0ff
      // 0d6: goto 0e3
      // 0d9: ldc2_w -3852631457114839592
      // 0dc: lload 1
      // 0dd: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: new java/lang/IllegalArgumentException
      // 0e6: dup
      // 0e7: iload 9
      // 0e9: dload 10
      // 0eb: dload 12
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: pop
      // 0f0: aconst_null
      // 0f1: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0f4: athrow
      // 0f5: ldc2_w -3852631457114839592
      // 0f8: lload 1
      // 0f9: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: iload 9
      // 101: iload 5
      // 103: ifne 12d
      // 106: ifle 151
      // 109: goto 116
      // 10c: ldc2_w -3852631457114839592
      // 10f: lload 1
      // 110: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: dload 10
      // 118: aload 7
      // 11a: iload 9
      // 11c: bipush 1
      // 11d: isub
      // 11e: daload
      // 11f: dcmpg
      // 120: goto 12d
      // 123: ldc2_w -3852631457114839592
      // 126: lload 1
      // 127: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: ifge 151
      // 130: new java/lang/IllegalArgumentException
      // 133: dup
      // 134: iload 9
      // 136: dload 10
      // 138: aload 7
      // 13a: iload 9
      // 13c: bipush 1
      // 13d: isub
      // 13e: daload
      // 13f: pop2
      // 140: pop2
      // 141: pop
      // 142: aconst_null
      // 143: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 146: athrow
      // 147: ldc2_w -3852631457114839592
      // 14a: lload 1
      // 14b: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: aload 7
      // 153: iload 9
      // 155: dload 10
      // 157: dastore
      // 158: iload 5
      // 15a: aload 8
      // 15c: iload 9
      // 15e: dload 12
      // 160: dastore
      // 161: iinc 9 1
      // 164: ifeq 084
      // 167: ldc2_w -3850695313212482063
      // 16a: lload 1
      // 16b: invokedynamic Ú (JJ)Z bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: ifeq 181
      // 173: bipush 0
      // 174: goto 182
      // 177: ldc2_w -3852631457114839592
      // 17a: lload 1
      // 17b: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: bipush 1
      // 182: ldc2_w -3852802100676393496
      // 185: lload 1
      // 186: invokedynamic Ú (ZJJ)V bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: aload 7
      // 18d: bipush 0
      // 18e: iload 5
      // 190: ifne 1b6
      // 193: daload
      // 194: dconst_0
      // 195: dcmpl
      // 196: ifne 2c4
      // 199: goto 1a6
      // 19c: ldc2_w -3852631457114839592
      // 19f: lload 1
      // 1a0: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: aload 8
      // 1a8: bipush 0
      // 1a9: goto 1b6
      // 1ac: ldc2_w -3852631457114839592
      // 1af: lload 1
      // 1b0: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: athrow
      // 1b6: daload
      // 1b7: dconst_0
      // 1b8: dcmpl
      // 1b9: dup
      // 1ba: istore 14
      // 1bc: iload 5
      // 1be: ifne 205
      // 1c1: ifne 1e8
      // 1c4: goto 1d1
      // 1c7: ldc2_w -3852631457114839592
      // 1ca: lload 1
      // 1cb: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: athrow
      // 1d1: iload 14
      // 1d3: sipush 7320
      // 1d6: ldc2_w 7569822297386733760
      // 1d9: lload 1
      // 1da: lxor
      // 1db: invokedynamic c (IJ)I bsm=a/cN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: ixor
      // 1e1: istore 15
      // 1e3: iload 5
      // 1e5: ifeq 36e
      // 1e8: iload 14
      // 1ea: sipush 22448
      // 1ed: ldc2_w 8174864584291785708
      // 1f0: lload 1
      // 1f1: lxor
      // 1f2: invokedynamic c (IJ)I bsm=a/cN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: ixor
      // 1f8: goto 205
      // 1fb: ldc2_w -3852631457114839592
      // 1fe: lload 1
      // 1ff: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: athrow
      // 205: istore 15
      // 207: iload 5
      // 209: ifeq 36e
      // 20c: aload 7
      // 20e: iload 6
      // 210: bipush 1
      // 211: isub
      // 212: daload
      // 213: dconst_1
      // 214: dcmpl
      // 215: dup
      // 216: iload 5
      // 218: ifne 260
      // 21b: goto 228
      // 21e: ldc2_w -3852631457114839592
      // 221: lload 1
      // 222: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: athrow
      // 228: istore 14
      // 22a: ifne 244
      // 22d: iload 14
      // 22f: sipush 16226
      // 232: ldc2_w 2913237177912128304
      // 235: lload 1
      // 236: lxor
      // 237: invokedynamic c (IJ)I bsm=a/cN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: ixor
      // 23d: istore 15
      // 23f: iload 5
      // 241: ifeq 36e
      // 244: iload 14
      // 246: sipush 21295
      // 249: ldc2_w 564837202238087026
      // 24c: lload 1
      // 24d: lxor
      // 24e: invokedynamic c (IJ)I bsm=a/cN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: goto 260
      // 256: ldc2_w -3852631457114839592
      // 259: lload 1
      // 25a: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: athrow
      // 260: ixor
      // 261: istore 15
      // 263: iload 5
      // 265: ifeq 36e
      // 268: aload 8
      // 26a: iload 6
      // 26c: bipush 1
      // 26d: isub
      // 26e: daload
      // 26f: dconst_1
      // 270: dcmpl
      // 271: iload 5
      // 273: ifne 2bd
      // 276: goto 283
      // 279: ldc2_w -3852631457114839592
      // 27c: lload 1
      // 27d: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: athrow
      // 283: dup
      // 284: istore 14
      // 286: ifeq 2a0
      // 289: iload 14
      // 28b: sipush 24880
      // 28e: ldc2_w 1915799613070388587
      // 291: lload 1
      // 292: lxor
      // 293: invokedynamic c (IJ)I bsm=a/cN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: ixor
      // 299: istore 15
      // 29b: iload 5
      // 29d: ifeq 36e
      // 2a0: iload 14
      // 2a2: sipush 11884
      // 2a5: ldc2_w 7818260228507984444
      // 2a8: lload 1
      // 2a9: lxor
      // 2aa: invokedynamic c (IJ)I bsm=a/cN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: ixor
      // 2b0: goto 2bd
      // 2b3: ldc2_w -3852631457114839592
      // 2b6: lload 1
      // 2b7: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: athrow
      // 2bd: istore 15
      // 2bf: iload 5
      // 2c1: ifeq 36e
      // 2c4: new java/lang/IllegalArgumentException
      // 2c7: dup
      // 2c8: aload 7
      // 2ca: bipush 0
      // 2cb: daload
      // 2cc: aload 8
      // 2ce: bipush 0
      // 2cf: daload
      // 2d0: aload 7
      // 2d2: iload 6
      // 2d4: bipush 1
      // 2d5: isub
      // 2d6: daload
      // 2d7: aload 8
      // 2d9: iload 6
      // 2db: bipush 1
      // 2dc: isub
      // 2dd: daload
      // 2de: pop2
      // 2df: pop2
      // 2e0: pop2
      // 2e1: pop2
      // 2e2: aconst_null
      // 2e3: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 2e6: athrow
      // 2e7: bipush 0
      // 2e8: istore 9
      // 2ea: iload 9
      // 2ec: iload 6
      // 2ee: bipush 1
      // 2ef: isub
      // 2f0: if_icmpge 361
      // 2f3: aload 7
      // 2f5: iload 9
      // 2f7: iload 5
      // 2f9: ifne 328
      // 2fc: bipush 1
      // 2fd: iadd
      // 2fe: daload
      // 2ff: aload 7
      // 301: iload 9
      // 303: daload
      // 304: dcmpl
      // 305: ifle 359
      // 308: goto 315
      // 30b: ldc2_w -3852631457114839592
      // 30e: lload 1
      // 30f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: athrow
      // 315: aload 8
      // 317: iload 9
      // 319: bipush 1
      // 31a: iadd
      // 31b: goto 328
      // 31e: ldc2_w -3852631457114839592
      // 321: lload 1
      // 322: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 327: athrow
      // 328: daload
      // 329: aload 8
      // 32b: iload 9
      // 32d: daload
      // 32e: dsub
      // 32f: aload 7
      // 331: iload 9
      // 333: bipush 1
      // 334: iadd
      // 335: daload
      // 336: aload 7
      // 338: iload 9
      // 33a: daload
      // 33b: dsub
      // 33c: ddiv
      // 33d: invokestatic java/lang/Double.isFinite (D)Z
      // 340: ifne 359
      // 343: new java/lang/IllegalArgumentException
      // 346: dup
      // 347: iload 9
      // 349: pop
      // 34a: aconst_null
      // 34b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 34e: athrow
      // 34f: ldc2_w -3852631457114839592
      // 352: lload 1
      // 353: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: athrow
      // 359: iinc 9 1
      // 35c: iload 5
      // 35e: ifeq 2ea
      // 361: new a/cN
      // 364: dup
      // 365: aload 7
      // 367: aload 8
      // 369: lload 3
      // 36a: invokespecial a/cN.<init> ([D[DJ)V
      // 36d: areturn
      // 36e: iload 15
      // 370: iload 14
      // 372: ixor
      // 373: sipush 7320
      // 376: ldc2_w 7569822297386733760
      // 379: lload 1
      // 37a: lxor
      // 37b: invokedynamic c (IJ)I bsm=a/cN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 380: ixor
      // 381: tableswitch 39 0 5 -373 -189 -154 -189 -281 -189
      // 3a8: aconst_null
      // 3a9: athrow
      // try (14 -> 20): 21 java/lang/IllegalArgumentException
      // try (17 -> 26): 27 java/lang/IllegalArgumentException
      // try (31 -> 37): 38 java/lang/IllegalArgumentException
      // try (33 -> 50): 50 java/lang/IllegalArgumentException
      // try (86 -> 91): 92 java/lang/IllegalArgumentException
      // try (89 -> 97): 98 java/lang/IllegalArgumentException
      // try (102 -> 106): 107 java/lang/IllegalArgumentException
      // try (105 -> 122): 122 java/lang/IllegalArgumentException
      // try (127 -> 130): 131 java/lang/IllegalArgumentException
      // try (129 -> 142): 143 java/lang/IllegalArgumentException
      // try (147 -> 163): 163 java/lang/IllegalArgumentException
      // try (178 -> 184): 184 java/lang/IllegalArgumentException
      // try (192 -> 200): 201 java/lang/IllegalArgumentException
      // try (196 -> 207): 208 java/lang/IllegalArgumentException
      // try (217 -> 220): 221 java/lang/IllegalArgumentException
      // try (233 -> 242): 243 java/lang/IllegalArgumentException
      // try (248 -> 260): 261 java/lang/IllegalArgumentException
      // try (275 -> 283): 284 java/lang/IllegalArgumentException
      // try (290 -> 301): 302 java/lang/IllegalArgumentException
      // try (317 -> 326): 327 java/lang/IllegalArgumentException
      // try (366 -> 378): 379 java/lang/IllegalArgumentException
      // try (370 -> 387): 388 java/lang/IllegalArgumentException
      // try (392 -> 416): 416 java/lang/IllegalArgumentException
   }

   @Override
   public double G(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/cN.a J
      // 003: ldc2_w 68153825749435
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 86499679267896
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 94383241358825
      // 014: lxor
      // 015: lstore 7
      // 017: pop2
      // 018: ldc2_w -6358098241897441677
      // 01b: lload 3
      // 01c: invokedynamic Ú (JJ)I bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: istore 9
      // 023: dload 1
      // 024: iload 9
      // 026: ifeq 049
      // 029: invokestatic java/lang/Double.isNaN (D)Z
      // 02c: ifeq 048
      // 02f: goto 03c
      // 032: ldc2_w -6358315217412634478
      // 035: lload 3
      // 036: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: dload 1
      // 03d: dreturn
      // 03e: ldc2_w -6358315217412634478
      // 041: lload 3
      // 042: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: dload 1
      // 049: dconst_0
      // 04a: iload 9
      // 04c: ifeq 124
      // 04f: dcmpl
      // 050: iflt 110
      // 053: goto 060
      // 056: ldc2_w -6358315217412634478
      // 059: lload 3
      // 05a: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: dload 1
      // 061: dconst_1
      // 062: iload 9
      // 064: ifeq 124
      // 067: goto 074
      // 06a: ldc2_w -6358315217412634478
      // 06d: lload 3
      // 06e: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: dcmpg
      // 075: ifgt 110
      // 078: goto 085
      // 07b: ldc2_w -6358315217412634478
      // 07e: lload 3
      // 07f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: aload 0
      // 086: dload 1
      // 087: lload 7
      // 089: bipush 2
      // 08a: anewarray 4
      // 08d: dup_x2
      // 08e: dup_x2
      // 08f: pop
      // 090: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 093: bipush 1
      // 094: swap
      // 095: aastore
      // 096: dup_x2
      // 097: dup_x2
      // 098: pop
      // 099: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 09c: bipush 0
      // 09d: swap
      // 09e: aastore
      // 09f: ldc2_w -6358414797142183595
      // 0a2: lload 3
      // 0a3: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: istore 10
      // 0aa: aload 0
      // 0ab: getfield a/cN.s [D
      // 0ae: iload 10
      // 0b0: iload 9
      // 0b2: ifeq 0e0
      // 0b5: daload
      // 0b6: dload 1
      // 0b7: dcmpl
      // 0b8: ifne 0da
      // 0bb: goto 0c8
      // 0be: ldc2_w -6358315217412634478
      // 0c1: lload 3
      // 0c2: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: getfield a/cN.P [D
      // 0cc: iload 10
      // 0ce: daload
      // 0cf: dreturn
      // 0d0: ldc2_w -6358315217412634478
      // 0d3: lload 3
      // 0d4: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aload 0
      // 0db: getfield a/cN.P [D
      // 0de: iload 10
      // 0e0: daload
      // 0e1: dload 1
      // 0e2: aload 0
      // 0e3: getfield a/cN.s [D
      // 0e6: iload 10
      // 0e8: daload
      // 0e9: dsub
      // 0ea: aload 0
      // 0eb: getfield a/cN.s [D
      // 0ee: iload 10
      // 0f0: bipush 1
      // 0f1: iadd
      // 0f2: daload
      // 0f3: aload 0
      // 0f4: getfield a/cN.s [D
      // 0f7: iload 10
      // 0f9: daload
      // 0fa: dsub
      // 0fb: ddiv
      // 0fc: aload 0
      // 0fd: getfield a/cN.P [D
      // 100: iload 10
      // 102: bipush 1
      // 103: iadd
      // 104: daload
      // 105: aload 0
      // 106: getfield a/cN.P [D
      // 109: iload 10
      // 10b: daload
      // 10c: dsub
      // 10d: dmul
      // 10e: dadd
      // 10f: dreturn
      // 110: dload 1
      // 111: iload 9
      // 113: ifeq 1bb
      // 116: dconst_0
      // 117: goto 124
      // 11a: ldc2_w -6358315217412634478
      // 11d: lload 3
      // 11e: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: dcmpg
      // 125: ifge 174
      // 128: aload 0
      // 129: getfield a/cN.P [D
      // 12c: aload 0
      // 12d: getfield a/cN.c I
      // 130: daload
      // 131: aload 0
      // 132: getfield a/cN.y D
      // 135: lload 5
      // 137: dload 1
      // 138: bipush 4
      // 139: anewarray 4
      // 13c: dup_x2
      // 13d: dup_x2
      // 13e: pop
      // 13f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 142: bipush 3
      // 143: swap
      // 144: aastore
      // 145: dup_x2
      // 146: dup_x2
      // 147: pop
      // 148: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14b: bipush 2
      // 14c: swap
      // 14d: aastore
      // 14e: dup_x2
      // 14f: dup_x2
      // 150: pop
      // 151: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 154: bipush 1
      // 155: swap
      // 156: aastore
      // 157: dup_x2
      // 158: dup_x2
      // 159: pop
      // 15a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 15d: bipush 0
      // 15e: swap
      // 15f: aastore
      // 160: ldc2_w -6358000204244870687
      // 163: lload 3
      // 164: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: dreturn
      // 16a: ldc2_w -6358315217412634478
      // 16d: lload 3
      // 16e: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: aload 0
      // 175: getfield a/cN.P [D
      // 178: aload 0
      // 179: getfield a/cN.x I
      // 17c: bipush 1
      // 17d: iadd
      // 17e: daload
      // 17f: aload 0
      // 180: getfield a/cN.h D
      // 183: dload 1
      // 184: dconst_1
      // 185: dsub
      // 186: lload 5
      // 188: dup2_x2
      // 189: pop2
      // 18a: bipush 4
      // 18b: anewarray 4
      // 18e: dup_x2
      // 18f: dup_x2
      // 190: pop
      // 191: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 194: bipush 3
      // 195: swap
      // 196: aastore
      // 197: dup_x2
      // 198: dup_x2
      // 199: pop
      // 19a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19d: bipush 2
      // 19e: swap
      // 19f: aastore
      // 1a0: dup_x2
      // 1a1: dup_x2
      // 1a2: pop
      // 1a3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a6: bipush 1
      // 1a7: swap
      // 1a8: aastore
      // 1a9: dup_x2
      // 1aa: dup_x2
      // 1ab: pop
      // 1ac: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1af: bipush 0
      // 1b0: swap
      // 1b1: aastore
      // 1b2: ldc2_w -6358000204244870687
      // 1b5: lload 3
      // 1b6: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: dreturn
      // try (18 -> 23): 24 java/lang/IllegalArgumentException
      // try (21 -> 30): 30 java/lang/IllegalArgumentException
      // try (35 -> 40): 41 java/lang/IllegalArgumentException
      // try (38 -> 49): 50 java/lang/IllegalArgumentException
      // try (45 -> 56): 57 java/lang/IllegalArgumentException
      // try (84 -> 93): 94 java/lang/IllegalArgumentException
      // try (89 -> 103): 103 java/lang/IllegalArgumentException
      // try (143 -> 147): 148 java/lang/IllegalArgumentException
      // try (152 -> 197): 197 java/lang/IllegalArgumentException
   }

   @Override
   public double t(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/cN.a J
      // 003: ldc2_w 103471601436054
      // 006: lxor
      // 007: lstore 3
      // 008: lload 3
      // 009: dup2
      // 00a: ldc2_w 59581380968900
      // 00d: lxor
      // 00e: lstore 5
      // 010: dup2
      // 011: ldc2_w 64677979867723
      // 014: lxor
      // 015: lstore 7
      // 017: pop2
      // 018: ldc2_w 859703023132883898
      // 01b: lload 3
      // 01c: invokedynamic Ú (JJ)I bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: istore 9
      // 023: dload 1
      // 024: invokestatic java/lang/Double.isNaN (D)Z
      // 027: dup
      // 028: istore 18
      // 02a: iload 9
      // 02c: ifne 073
      // 02f: ifeq 056
      // 032: goto 03f
      // 035: ldc2_w 860145852356125887
      // 038: lload 3
      // 039: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: athrow
      // 03f: iload 18
      // 041: sipush 6184
      // 044: ldc2_w 7501623296435557662
      // 047: lload 3
      // 048: lxor
      // 049: invokedynamic c (IJ)I bsm=a/cN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ixor
      // 04f: istore 19
      // 051: iload 9
      // 053: ifeq 2e8
      // 056: iload 18
      // 058: sipush 15559
      // 05b: ldc2_w 1991639005581455870
      // 05e: lload 3
      // 05f: lxor
      // 060: invokedynamic c (IJ)I bsm=a/cN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ixor
      // 066: goto 073
      // 069: ldc2_w 860145852356125887
      // 06c: lload 3
      // 06d: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: istore 19
      // 075: iload 9
      // 077: ifeq 2e8
      // 07a: dload 1
      // 07b: dreturn
      // 07c: ldc2_w 860145852356125887
      // 07f: lload 3
      // 080: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: dload 1
      // 087: dconst_0
      // 088: iload 9
      // 08a: ifne 295
      // 08d: dcmpl
      // 08e: iflt 293
      // 091: goto 09e
      // 094: ldc2_w 860145852356125887
      // 097: lload 3
      // 098: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: dload 1
      // 09f: dconst_1
      // 0a0: dcmpg
      // 0a1: iload 9
      // 0a3: ifne 0ed
      // 0a6: goto 0b3
      // 0a9: ldc2_w 860145852356125887
      // 0ac: lload 3
      // 0ad: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: dup
      // 0b4: istore 18
      // 0b6: ifgt 0d0
      // 0b9: iload 18
      // 0bb: sipush 27385
      // 0be: ldc2_w 1700339983647860676
      // 0c1: lload 3
      // 0c2: lxor
      // 0c3: invokedynamic c (IJ)I bsm=a/cN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ixor
      // 0c9: istore 19
      // 0cb: iload 9
      // 0cd: ifeq 2e8
      // 0d0: iload 18
      // 0d2: sipush 29858
      // 0d5: ldc2_w 1889207251196115350
      // 0d8: lload 3
      // 0d9: lxor
      // 0da: invokedynamic c (IJ)I bsm=a/cN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ixor
      // 0e0: goto 0ed
      // 0e3: ldc2_w 860145852356125887
      // 0e6: lload 3
      // 0e7: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: istore 19
      // 0ef: iload 9
      // 0f1: ifeq 2e8
      // 0f4: aload 0
      // 0f5: dload 1
      // 0f6: lload 5
      // 0f8: bipush 2
      // 0f9: anewarray 4
      // 0fc: dup_x2
      // 0fd: dup_x2
      // 0fe: pop
      // 0ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 102: bipush 1
      // 103: swap
      // 104: aastore
      // 105: dup_x2
      // 106: dup_x2
      // 107: pop
      // 108: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 10b: bipush 0
      // 10c: swap
      // 10d: aastore
      // 10e: ldc2_w 859972613921709432
      // 111: lload 3
      // 112: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: istore 10
      // 119: aload 0
      // 11a: getfield a/cN.s [D
      // 11d: iload 10
      // 11f: daload
      // 120: dload 1
      // 121: dcmpl
      // 122: iload 9
      // 124: ifne 15c
      // 127: ifeq 15a
      // 12a: goto 137
      // 12d: ldc2_w 860145852356125887
      // 130: lload 3
      // 131: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: aload 0
      // 138: iload 10
      // 13a: bipush 1
      // 13b: anewarray 4
      // 13e: dup_x1
      // 13f: swap
      // 140: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 143: bipush 0
      // 144: swap
      // 145: aastore
      // 146: ldc2_w 860050007446314617
      // 149: lload 3
      // 14a: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: dreturn
      // 150: ldc2_w 860145852356125887
      // 153: lload 3
      // 154: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: iload 10
      // 15c: istore 11
      // 15e: iload 11
      // 160: ifle 1aa
      // 163: aload 0
      // 164: getfield a/cN.s [D
      // 167: iload 9
      // 169: ifne 1c7
      // 16c: iload 11
      // 16e: bipush 1
      // 16f: isub
      // 170: daload
      // 171: dload 1
      // 172: dcmpl
      // 173: iload 9
      // 175: ifne 1ac
      // 178: goto 185
      // 17b: ldc2_w 860145852356125887
      // 17e: lload 3
      // 17f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: ifne 1aa
      // 188: goto 195
      // 18b: ldc2_w 860145852356125887
      // 18e: lload 3
      // 18f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: athrow
      // 195: iinc 11 -1
      // 198: iload 9
      // 19a: ifeq 15e
      // 19d: goto 1aa
      // 1a0: ldc2_w 860145852356125887
      // 1a3: lload 3
      // 1a4: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: iload 11
      // 1ac: ifle 1c3
      // 1af: aload 0
      // 1b0: getfield a/cN.P [D
      // 1b3: iload 11
      // 1b5: daload
      // 1b6: goto 1cc
      // 1b9: ldc2_w 860145852356125887
      // 1bc: lload 3
      // 1bd: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: athrow
      // 1c3: aload 0
      // 1c4: getfield a/cN.P [D
      // 1c7: aload 0
      // 1c8: getfield a/cN.c I
      // 1cb: daload
      // 1cc: dstore 12
      // 1ce: dload 12
      // 1d0: aload 0
      // 1d1: getfield a/cN.P [D
      // 1d4: iload 10
      // 1d6: daload
      // 1d7: dcmpl
      // 1d8: iload 9
      // 1da: ifne 1fd
      // 1dd: ifeq 1fb
      // 1e0: goto 1ed
      // 1e3: ldc2_w 860145852356125887
      // 1e6: lload 3
      // 1e7: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: athrow
      // 1ed: ldc2_w NaN
      // 1f0: dreturn
      // 1f1: ldc2_w 860145852356125887
      // 1f4: lload 3
      // 1f5: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: athrow
      // 1fb: iload 11
      // 1fd: ifle 227
      // 200: aload 0
      // 201: iload 11
      // 203: bipush 1
      // 204: isub
      // 205: bipush 1
      // 206: anewarray 4
      // 209: dup_x1
      // 20a: swap
      // 20b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 20e: bipush 0
      // 20f: swap
      // 210: aastore
      // 211: ldc2_w 860050007446314617
      // 214: lload 3
      // 215: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: goto 22b
      // 21d: ldc2_w 860145852356125887
      // 220: lload 3
      // 221: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: aload 0
      // 228: getfield a/cN.y D
      // 22b: dstore 14
      // 22d: iload 10
      // 22f: aload 0
      // 230: getfield a/cN.s [D
      // 233: arraylength
      // 234: bipush 1
      // 235: isub
      // 236: if_icmpge 25e
      // 239: aload 0
      // 23a: iload 10
      // 23c: bipush 1
      // 23d: anewarray 4
      // 240: dup_x1
      // 241: swap
      // 242: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 245: bipush 0
      // 246: swap
      // 247: aastore
      // 248: ldc2_w 860050007446314617
      // 24b: lload 3
      // 24c: invokedynamic q (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: goto 262
      // 254: ldc2_w 860145852356125887
      // 257: lload 3
      // 258: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: athrow
      // 25e: aload 0
      // 25f: getfield a/cN.h D
      // 262: dstore 16
      // 264: lload 7
      // 266: dload 14
      // 268: dload 16
      // 26a: bipush 3
      // 26b: anewarray 4
      // 26e: dup_x2
      // 26f: dup_x2
      // 270: pop
      // 271: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 274: bipush 2
      // 275: swap
      // 276: aastore
      // 277: dup_x2
      // 278: dup_x2
      // 279: pop
      // 27a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 27d: bipush 1
      // 27e: swap
      // 27f: aastore
      // 280: dup_x2
      // 281: dup_x2
      // 282: pop
      // 283: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 286: bipush 0
      // 287: swap
      // 288: aastore
      // 289: ldc2_w 858086001843014314
      // 28c: lload 3
      // 28d: invokedynamic Ú (Ljava/lang/Object;JJ)D bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: dreturn
      // 293: dload 1
      // 294: dconst_0
      // 295: dcmpg
      // 296: iload 9
      // 298: ifne 2d5
      // 29b: dup
      // 29c: istore 18
      // 29e: ifge 2b8
      // 2a1: iload 18
      // 2a3: sipush 26634
      // 2a6: ldc2_w 7441468855172031794
      // 2a9: lload 3
      // 2aa: lxor
      // 2ab: invokedynamic c (IJ)I bsm=a/cN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: ixor
      // 2b1: istore 19
      // 2b3: iload 9
      // 2b5: ifeq 2e8
      // 2b8: iload 18
      // 2ba: sipush 31521
      // 2bd: ldc2_w 8758258408464741919
      // 2c0: lload 3
      // 2c1: lxor
      // 2c2: invokedynamic c (IJ)I bsm=a/cN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: ixor
      // 2c8: goto 2d5
      // 2cb: ldc2_w 860145852356125887
      // 2ce: lload 3
      // 2cf: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/cN.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: athrow
      // 2d5: istore 19
      // 2d7: iload 9
      // 2d9: ifeq 2e8
      // 2dc: aload 0
      // 2dd: getfield a/cN.y D
      // 2e0: goto 2e7
      // 2e3: aload 0
      // 2e4: getfield a/cN.h D
      // 2e7: dreturn
      // 2e8: iload 19
      // 2ea: iload 18
      // 2ec: ixor
      // 2ed: sipush 27385
      // 2f0: ldc2_w 1700339983647860676
      // 2f3: lload 3
      // 2f4: lxor
      // 2f5: invokedynamic c (IJ)I bsm=a/cN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: ixor
      // 2fb: tableswitch 37 0 5 -519 -31 -629 -104 -641 -24
      // 320: aconst_null
      // 321: athrow
      // try (22 -> 25): 26 java/lang/IllegalArgumentException
      // try (38 -> 47): 48 java/lang/IllegalArgumentException
      // try (53 -> 57): 57 java/lang/IllegalArgumentException
      // try (61 -> 67): 68 java/lang/IllegalArgumentException
      // try (65 -> 77): 78 java/lang/IllegalArgumentException
      // try (93 -> 102): 103 java/lang/IllegalArgumentException
      // try (133 -> 142): 143 java/lang/IllegalArgumentException
      // try (141 -> 161): 161 java/lang/IllegalArgumentException
      // try (169 -> 181): 182 java/lang/IllegalArgumentException
      // try (173 -> 187): 188 java/lang/IllegalArgumentException
      // try (186 -> 195): 196 java/lang/IllegalArgumentException
      // try (201 -> 207): 207 java/lang/IllegalArgumentException
      // try (217 -> 226): 227 java/lang/IllegalArgumentException
      // try (225 -> 233): 233 java/lang/IllegalArgumentException
      // try (238 -> 255): 255 java/lang/IllegalArgumentException
      // try (262 -> 283): 283 java/lang/IllegalArgumentException
      // try (336 -> 345): 346 java/lang/IllegalArgumentException
   }

   private double W(Object[] var1) {
      int var2 = (Integer)var1[0];
      return (this.P[var2 + 1] - this.P[var2]) / (this.s[var2 + 1] - this.s[var2]);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private int Q(Object[] var1) {
      double var2 = (Double)var1[0];
      long var4 = (Long)var1[1];
      var4 = a ^ var4;
      int var7 = 0;
      int var10000 = b<"Ú">(312830936575866343L, var4);
      int var8 = this.s.length;
      int var6 = var10000;

      while (true) {
         if (var8 - var7 > 1) {
            var10000 = var7 + var8;
            if (var4 < 2586817929417820122L) {
               if (var6 == 0) {
                  break;
               }

               var10000 >>>= 1;
            }

            int var9 = var10000;

            label50: {
               label49: {
                  label48: {
                     label62: {
                        try {
                           double var17;
                           var10000 = (var17 = this.s[var9] - var2) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
                           if (var6 == 0) {
                              break label48;
                           }

                           if (var10000 > 0) {
                              break label62;
                           }
                        } catch (IllegalArgumentException var12) {
                           throw b<"Ú">(var12, 312613965775072006L, var4);
                        }

                        var10000 = var9;
                        if (var4 <= 0L) {
                           break label50;
                        }

                        var7 = var9;

                        try {
                           if (var6 != 0) {
                              break label49;
                           }
                        } catch (IllegalArgumentException var11) {
                           throw b<"Ú">(var11, 312613965775072006L, var4);
                        }
                     }

                     try {
                        var10000 = var9;
                     } catch (IllegalArgumentException var10) {
                        throw b<"Ú">(var10, 312613965775072006L, var4);
                     }
                  }

                  var8 = var10000;
               }

               var10000 = var6;
            }

            if (var10000 != 0) {
               continue;
            }
         }

         var10000 = var7;
         break;
      }

      return var10000;
   }

   static {
      a();
      long var0 = a ^ 12281567661075L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[12];
      int var5 = 0;
      String var6 = "\u0018uvUn¨\u0090y²®\u0094m\u0004\"\u009dØøÉ;8móRDb°\u001a½\u0012fí>^hÒ\u0083\u001cA\u00adq\"\u0094q'\u0093\u0090\u0087bÉÐ~§Î$ð ÅUð\u0006^\u0000\u0019·\u0015¿\u0094±\u0015\u000f£1ìä{Ë\nò\rn";
      int var7 = "\u0018uvUn¨\u0090y²®\u0094m\u0004\"\u009dØøÉ;8móRDb°\u001a½\u0012fí>^hÒ\u0083\u001cA\u00adq\"\u0094q'\u0093\u0090\u0087bÉÐ~§Î$ð ÅUð\u0006^\u0000\u0019·\u0015¿\u0094±\u0015\u000f£1ìä{Ë\nò\rn"
         .length();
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
                     d = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "#Ä;+Ä:\\Yù+\u0089ÙÌÎm\u0097";
                  var7 = "#Ä;+Ä:\\Yù+\u0089ÙÌÎm\u0097".length();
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

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1748;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/cN", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/cN" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 30;
         case 1 -> 45;
         case 2 -> 9;
         case 3 -> 19;
         case 4 -> 10;
         case 5 -> 43;
         case 6 -> 1;
         case 7 -> 18;
         case 8 -> 47;
         case 9 -> 14;
         case 10 -> 29;
         case 11 -> 2;
         case 12 -> 52;
         case 13 -> 5;
         case 14 -> 6;
         case 15 -> 0;
         case 16 -> 37;
         case 17 -> 57;
         case 18 -> 11;
         case 19 -> 33;
         case 20 -> 46;
         case 21 -> 17;
         case 22 -> 15;
         case 23 -> 60;
         case 24 -> 49;
         case 25 -> 22;
         case 26 -> 55;
         case 27 -> 4;
         case 28 -> 23;
         case 29 -> 50;
         case 30 -> 3;
         case 31 -> 44;
         case 32 -> 26;
         case 33 -> 8;
         case 34 -> 13;
         case 35 -> 20;
         case 36 -> 24;
         case 37 -> 48;
         case 38 -> 21;
         case 39 -> 31;
         case 40 -> 51;
         case 41 -> 58;
         case 42 -> 62;
         case 43 -> 28;
         case 44 -> 42;
         case 45 -> 36;
         case 46 -> 38;
         case 47 -> 54;
         case 48 -> 53;
         case 49 -> 25;
         case 50 -> 35;
         case 51 -> 34;
         case 52 -> 56;
         case 53 -> 7;
         case 54 -> 61;
         case 55 -> 27;
         case 56 -> 40;
         case 57 -> 41;
         case 58 -> 16;
         case 59 -> 59;
         case 60 -> 63;
         case 61 -> 32;
         case 62 -> 12;
         default -> 39;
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
      f[0] = "h0/K";
      f[1] = "0z_8b?EZT7sp$T_<w*P";
      f[2] = double.class;
      g[2] = "java/lang/Double";
      f[3] = ")(\u000b*";
      f[4] = "\u007fXCW^d\nxHXO+kvCSKq\u001f";
      f[5] = "?j\u0011\u00178\u001eJJ\u001a\u0018)Q+D\u0011\u0013-\u000b_";
      f[6] = int.class;
      g[6] = "java/lang/Integer";
      f[7] = "|\u0004#Z\u0003\u0017w\u000b2\u0015d\u0017z\u00002ZA:d\u0002 VH\u0015b -XH\u000bb\f:U";
      f[8] = "Xk\u000bg";
      f[9] = "8\u0010K\u0016";
      f[10] = boolean.class;
      g[10] = "java/lang/Boolean";
      f[11] = void.class;
      g[11] = "java/lang/Void";
      f[12] = "\u000e,S\u000e\\<{\fX\u0001Ms\u001a\u0002S\nI)n";
      f[13] = "$z2G`\u001c/u#\b\u0001\u0012$~'R";
      f[14] = "\u001dmB%\\VFa\u00028eg'>\u000bh\u0000@\u001c2\u0003)\u001b$\u001eiE\"^E\u001b?\u0011&e";
      f[15] = "\u0017_\u0006An\u0005BF\u0002\u0001\u0016,)\u0000\u000e\u000bt\u001fWA\u001c\u000bre";
      f[16] = "V%\u00042\u001bz\b??\u0013#)G~Z.\u0018%O?AJ\u001f~G(T8Q U\"?";
      f[17] = "A\u001e;jx&\u0014\u0007?*\u0000>\u007fA3 b<\u0001\u0000! dF@\u001b1:f>\u0000@<3\u0000";
      f[18] = "\u001c\u001c_w#\u0011B\u0006dP\u001bB\rG\u0001k N\u0005\u0006\u001a\u000f\"\u0015C\r_n'C\u0017\td";
      f[19] = "\u0007X`2\u000bZYB[#3\u0004]H:rTC\u0004I:J\u000e\u0003\u001dSc-IZ\u001cS[";
      f[20] = "\u0001\u0011\u00147g\u0016M\u0013\u001c)XP<V\u0010#?AN\u0018N15*";
      f[21] = "\u001c;znxtP9rpG5!|~z #S2 h*H";
      f[22] = "M\u0007I\u000e\u000f\u0013\u0016\u000b\t\u00136\u0005wT\u0000CS\u0005LX\b\u0002HaN\u0003N\t\r\u0000KU\u001a\r6";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, cN.class.getClassLoader());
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
            var12 = b(931818063918993L, 0L);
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
            var23 = b(931818063918993L, 0L);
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
            var23 = b(931818063918993L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'I' && var8 != 'N' && var8 != 163 && var8 != 209) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 218) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 163) {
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
         throw new RuntimeException("a/cN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
