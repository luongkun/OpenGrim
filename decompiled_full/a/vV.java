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
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;

public class vV {
   private static String[] g;
   private static final long a = odd.Nh(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   public static List<wX> N(mz var0) {
      long var1 = a ^ 138714230754927L;
      long var3 = var1 ^ 81027155701967L;
      long var5 = var1 ^ 109703423324587L;
      ArrayList var8 = new ArrayList();
      String[] var10000 = a<"Ñ">(5602943097847625630L, var1);
      double var9 = var0.E() - Math.floor(var0.E());
      double var11 = var0.b() - Math.floor(var0.b());
      Object[] var10004 = new Object[]{null, var3};
      var10004[0] = var9;
      int var13 = E(var10004);
      var10004 = new Object[]{null, var3};
      var10004[0] = var11;
      int var14 = E(var10004);
      var8.add(r(new Object[]{var5, var0}));
      String[] var7 = var10000;

      for (int var15 = 0; var15 <= Math.abs(var13); var15++) {
         int var16 = 0;

         while (var16 <= Math.abs(var14)) {
            int var17 = var15 * var13;
            int var18 = var16 * var14;

            try {
               if (var7 != null) {
                  return var8;
               }

               var8.add(r(new Object[]{var5, var0}).z(var17, 0, var18));
               var16++;
               if (var7 != null) {
                  return var8;
               }
            } catch (Pl var19) {
               throw a<"Ñ">(var19, 5602773352083630948L, var1);
            }
         }
         break;
      }

      return var8;
   }

   public static List<wX> E(mz param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/vV.a J
      // 003: ldc2_w 43719227818070
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 14421503837017
      // 00d: lxor
      // 00e: dup2
      // 00f: bipush 48
      // 011: lushr
      // 012: l2i
      // 013: istore 3
      // 014: dup2
      // 015: bipush 16
      // 017: lshl
      // 018: bipush 32
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 4
      // 01e: dup2
      // 01f: bipush 48
      // 021: lshl
      // 022: bipush 48
      // 024: lushr
      // 025: l2i
      // 026: istore 5
      // 028: pop2
      // 029: dup2
      // 02a: ldc2_w 80894686410110
      // 02d: lxor
      // 02e: lstore 6
      // 030: pop2
      // 031: ldc2_w 286258831855942055
      // 034: lload 1
      // 035: invokedynamic Ñ (JJ)[Ljava/lang/String; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: aload 0
      // 03b: invokestatic a/wX.h (La/CR;)La/wX;
      // 03e: astore 16
      // 040: astore 15
      // 042: new java/util/ArrayList
      // 045: dup
      // 046: invokespecial java/util/ArrayList.<init> ()V
      // 049: astore 17
      // 04b: aload 0
      // 04c: invokevirtual a/mz.E ()D
      // 04f: invokestatic java/lang/Math.abs (D)D
      // 052: aload 0
      // 053: invokevirtual a/mz.E ()D
      // 056: invokestatic java/lang/Math.abs (D)D
      // 059: invokestatic java/lang/Math.floor (D)D
      // 05c: dsub
      // 05d: dstore 18
      // 05f: aload 0
      // 060: invokevirtual a/mz.b ()D
      // 063: invokestatic java/lang/Math.abs (D)D
      // 066: aload 0
      // 067: invokevirtual a/mz.b ()D
      // 06a: invokestatic java/lang/Math.abs (D)D
      // 06d: invokestatic java/lang/Math.floor (D)D
      // 070: dsub
      // 071: dstore 20
      // 073: lload 6
      // 075: dload 18
      // 077: bipush 0
      // 078: bipush 3
      // 079: anewarray 4
      // 07c: dup_x1
      // 07d: swap
      // 07e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 081: bipush 2
      // 082: swap
      // 083: aastore
      // 084: dup_x2
      // 085: dup_x2
      // 086: pop
      // 087: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 08a: bipush 1
      // 08b: swap
      // 08c: aastore
      // 08d: dup_x2
      // 08e: dup_x2
      // 08f: pop
      // 090: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 093: bipush 0
      // 094: swap
      // 095: aastore
      // 096: invokestatic a/vV.e ([Ljava/lang/Object;)I
      // 099: istore 22
      // 09b: lload 6
      // 09d: dload 18
      // 09f: bipush 1
      // 0a0: bipush 3
      // 0a1: anewarray 4
      // 0a4: dup_x1
      // 0a5: swap
      // 0a6: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0a9: bipush 2
      // 0aa: swap
      // 0ab: aastore
      // 0ac: dup_x2
      // 0ad: dup_x2
      // 0ae: pop
      // 0af: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b2: bipush 1
      // 0b3: swap
      // 0b4: aastore
      // 0b5: dup_x2
      // 0b6: dup_x2
      // 0b7: pop
      // 0b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bb: bipush 0
      // 0bc: swap
      // 0bd: aastore
      // 0be: invokestatic a/vV.e ([Ljava/lang/Object;)I
      // 0c1: istore 23
      // 0c3: lload 6
      // 0c5: dload 20
      // 0c7: bipush 0
      // 0c8: bipush 3
      // 0c9: anewarray 4
      // 0cc: dup_x1
      // 0cd: swap
      // 0ce: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0d1: bipush 2
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x2
      // 0d5: dup_x2
      // 0d6: pop
      // 0d7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0da: bipush 1
      // 0db: swap
      // 0dc: aastore
      // 0dd: dup_x2
      // 0de: dup_x2
      // 0df: pop
      // 0e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e3: bipush 0
      // 0e4: swap
      // 0e5: aastore
      // 0e6: invokestatic a/vV.e ([Ljava/lang/Object;)I
      // 0e9: istore 24
      // 0eb: lload 6
      // 0ed: dload 20
      // 0ef: bipush 1
      // 0f0: bipush 3
      // 0f1: anewarray 4
      // 0f4: dup_x1
      // 0f5: swap
      // 0f6: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0f9: bipush 2
      // 0fa: swap
      // 0fb: aastore
      // 0fc: dup_x2
      // 0fd: dup_x2
      // 0fe: pop
      // 0ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 102: bipush 1
      // 103: swap
      // 104: aastore
      // 105: dup_x2
      // 106: dup_x2
      // 107: pop
      // 108: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10b: bipush 0
      // 10c: swap
      // 10d: aastore
      // 10e: invokestatic a/vV.e ([Ljava/lang/Object;)I
      // 111: istore 25
      // 113: bipush 1
      // 114: istore 26
      // 116: iload 26
      // 118: iload 22
      // 11a: bipush 1
      // 11b: iadd
      // 11c: if_icmpge 217
      // 11f: aload 17
      // 121: aload 16
      // 123: aload 15
      // 125: ifnonnull 4b9
      // 128: iload 26
      // 12a: i2d
      // 12b: dconst_0
      // 12c: bipush 1
      // 12d: iload 24
      // 12f: iadd
      // 130: i2d
      // 131: dstore 8
      // 133: dstore 10
      // 135: dstore 12
      // 137: astore 14
      // 139: iload 3
      // 13a: i2s
      // 13b: aload 14
      // 13d: iload 4
      // 13f: iload 5
      // 141: i2s
      // 142: dload 12
      // 144: dload 10
      // 146: dload 8
      // 148: bipush 7
      // 14a: anewarray 4
      // 14d: dup_x2
      // 14e: dup_x2
      // 14f: pop
      // 150: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 153: bipush 6
      // 155: swap
      // 156: aastore
      // 157: dup_x2
      // 158: dup_x2
      // 159: pop
      // 15a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 15d: bipush 5
      // 15e: swap
      // 15f: aastore
      // 160: dup_x2
      // 161: dup_x2
      // 162: pop
      // 163: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 166: bipush 4
      // 167: swap
      // 168: aastore
      // 169: dup_x1
      // 16a: swap
      // 16b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16e: bipush 3
      // 16f: swap
      // 170: aastore
      // 171: dup_x1
      // 172: swap
      // 173: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 176: bipush 2
      // 177: swap
      // 178: aastore
      // 179: dup_x1
      // 17a: swap
      // 17b: bipush 1
      // 17c: swap
      // 17d: aastore
      // 17e: dup_x1
      // 17f: swap
      // 180: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 183: bipush 0
      // 184: swap
      // 185: aastore
      // 186: invokestatic a/vV.E ([Ljava/lang/Object;)La/wX;
      // 189: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 18c: pop
      // 18d: aload 15
      // 18f: aload 17
      // 191: iload 3
      // 192: i2s
      // 193: aload 16
      // 195: iload 26
      // 197: i2d
      // 198: iload 4
      // 19a: dup_x2
      // 19b: pop
      // 19c: iload 5
      // 19e: i2s
      // 19f: dup_x2
      // 1a0: pop
      // 1a1: dconst_0
      // 1a2: bipush 1
      // 1a3: iload 25
      // 1a5: iadd
      // 1a6: ineg
      // 1a7: i2d
      // 1a8: bipush 7
      // 1aa: anewarray 4
      // 1ad: dup_x2
      // 1ae: dup_x2
      // 1af: pop
      // 1b0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b3: bipush 6
      // 1b5: swap
      // 1b6: aastore
      // 1b7: dup_x2
      // 1b8: dup_x2
      // 1b9: pop
      // 1ba: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1bd: bipush 5
      // 1be: swap
      // 1bf: aastore
      // 1c0: dup_x2
      // 1c1: dup_x2
      // 1c2: pop
      // 1c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c6: bipush 4
      // 1c7: swap
      // 1c8: aastore
      // 1c9: dup_x1
      // 1ca: swap
      // 1cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ce: bipush 3
      // 1cf: swap
      // 1d0: aastore
      // 1d1: dup_x1
      // 1d2: swap
      // 1d3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d6: bipush 2
      // 1d7: swap
      // 1d8: aastore
      // 1d9: dup_x1
      // 1da: swap
      // 1db: bipush 1
      // 1dc: swap
      // 1dd: aastore
      // 1de: dup_x1
      // 1df: swap
      // 1e0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e3: bipush 0
      // 1e4: swap
      // 1e5: aastore
      // 1e6: invokestatic a/vV.E ([Ljava/lang/Object;)La/wX;
      // 1e9: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 1ec: pop
      // 1ed: iinc 26 1
      // 1f0: ifnull 116
      // 1f3: ldc2_w 286035691385976806
      // 1f6: lload 1
      // 1f7: invokedynamic Ñ (JJ)Z bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: ifeq 20d
      // 1ff: bipush 0
      // 200: goto 20e
      // 203: ldc2_w 286072335717393757
      // 206: lload 1
      // 207: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: athrow
      // 20d: bipush 1
      // 20e: ldc2_w 286275713744971606
      // 211: lload 1
      // 212: invokedynamic Ñ (ZJJ)V bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: bipush 0
      // 218: istore 26
      // 21a: iload 26
      // 21c: iload 23
      // 21e: if_icmpgt 2f8
      // 221: aload 17
      // 223: iload 3
      // 224: i2s
      // 225: aload 16
      // 227: iload 26
      // 229: ineg
      // 22a: i2d
      // 22b: iload 4
      // 22d: dup_x2
      // 22e: pop
      // 22f: iload 5
      // 231: i2s
      // 232: dup_x2
      // 233: pop
      // 234: dconst_0
      // 235: bipush 1
      // 236: iload 24
      // 238: iadd
      // 239: i2d
      // 23a: bipush 7
      // 23c: anewarray 4
      // 23f: dup_x2
      // 240: dup_x2
      // 241: pop
      // 242: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 245: bipush 6
      // 247: swap
      // 248: aastore
      // 249: dup_x2
      // 24a: dup_x2
      // 24b: pop
      // 24c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 24f: bipush 5
      // 250: swap
      // 251: aastore
      // 252: dup_x2
      // 253: dup_x2
      // 254: pop
      // 255: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 258: bipush 4
      // 259: swap
      // 25a: aastore
      // 25b: dup_x1
      // 25c: swap
      // 25d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 260: bipush 3
      // 261: swap
      // 262: aastore
      // 263: dup_x1
      // 264: swap
      // 265: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 268: bipush 2
      // 269: swap
      // 26a: aastore
      // 26b: dup_x1
      // 26c: swap
      // 26d: bipush 1
      // 26e: swap
      // 26f: aastore
      // 270: dup_x1
      // 271: swap
      // 272: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 275: bipush 0
      // 276: swap
      // 277: aastore
      // 278: invokestatic a/vV.E ([Ljava/lang/Object;)La/wX;
      // 27b: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 27e: pop
      // 27f: aload 17
      // 281: iload 3
      // 282: i2s
      // 283: aload 16
      // 285: iload 26
      // 287: ineg
      // 288: i2d
      // 289: iload 4
      // 28b: dup_x2
      // 28c: pop
      // 28d: iload 5
      // 28f: i2s
      // 290: dup_x2
      // 291: pop
      // 292: dconst_0
      // 293: bipush 1
      // 294: iload 25
      // 296: iadd
      // 297: ineg
      // 298: i2d
      // 299: bipush 7
      // 29b: anewarray 4
      // 29e: dup_x2
      // 29f: dup_x2
      // 2a0: pop
      // 2a1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a4: bipush 6
      // 2a6: swap
      // 2a7: aastore
      // 2a8: dup_x2
      // 2a9: dup_x2
      // 2aa: pop
      // 2ab: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ae: bipush 5
      // 2af: swap
      // 2b0: aastore
      // 2b1: dup_x2
      // 2b2: dup_x2
      // 2b3: pop
      // 2b4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2b7: bipush 4
      // 2b8: swap
      // 2b9: aastore
      // 2ba: dup_x1
      // 2bb: swap
      // 2bc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2bf: bipush 3
      // 2c0: swap
      // 2c1: aastore
      // 2c2: dup_x1
      // 2c3: swap
      // 2c4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2c7: bipush 2
      // 2c8: swap
      // 2c9: aastore
      // 2ca: dup_x1
      // 2cb: swap
      // 2cc: bipush 1
      // 2cd: swap
      // 2ce: aastore
      // 2cf: dup_x1
      // 2d0: swap
      // 2d1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d4: bipush 0
      // 2d5: swap
      // 2d6: aastore
      // 2d7: invokestatic a/vV.E ([Ljava/lang/Object;)La/wX;
      // 2da: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 2dd: aload 15
      // 2df: ifnonnull 2f9
      // 2e2: pop
      // 2e3: aload 15
      // 2e5: iinc 26 1
      // 2e8: ifnull 21a
      // 2eb: goto 2f8
      // 2ee: ldc2_w 286072335717393757
      // 2f1: lload 1
      // 2f2: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: athrow
      // 2f8: bipush 1
      // 2f9: istore 26
      // 2fb: iload 26
      // 2fd: iload 24
      // 2ff: bipush 1
      // 300: iadd
      // 301: if_icmpge 3d8
      // 304: aload 17
      // 306: aload 16
      // 308: bipush 1
      // 309: aload 15
      // 30b: ifnonnull 45b
      // 30e: iload 22
      // 310: iadd
      // 311: i2d
      // 312: dconst_0
      // 313: iload 26
      // 315: i2d
      // 316: dstore 8
      // 318: dstore 10
      // 31a: dstore 12
      // 31c: astore 14
      // 31e: iload 3
      // 31f: i2s
      // 320: aload 14
      // 322: iload 4
      // 324: iload 5
      // 326: i2s
      // 327: dload 12
      // 329: dload 10
      // 32b: dload 8
      // 32d: bipush 7
      // 32f: anewarray 4
      // 332: dup_x2
      // 333: dup_x2
      // 334: pop
      // 335: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 338: bipush 6
      // 33a: swap
      // 33b: aastore
      // 33c: dup_x2
      // 33d: dup_x2
      // 33e: pop
      // 33f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 342: bipush 5
      // 343: swap
      // 344: aastore
      // 345: dup_x2
      // 346: dup_x2
      // 347: pop
      // 348: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 34b: bipush 4
      // 34c: swap
      // 34d: aastore
      // 34e: dup_x1
      // 34f: swap
      // 350: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 353: bipush 3
      // 354: swap
      // 355: aastore
      // 356: dup_x1
      // 357: swap
      // 358: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 35b: bipush 2
      // 35c: swap
      // 35d: aastore
      // 35e: dup_x1
      // 35f: swap
      // 360: bipush 1
      // 361: swap
      // 362: aastore
      // 363: dup_x1
      // 364: swap
      // 365: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 368: bipush 0
      // 369: swap
      // 36a: aastore
      // 36b: invokestatic a/vV.E ([Ljava/lang/Object;)La/wX;
      // 36e: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 371: pop
      // 372: aload 15
      // 374: aload 17
      // 376: iload 3
      // 377: i2s
      // 378: aload 16
      // 37a: bipush 1
      // 37b: iload 23
      // 37d: iadd
      // 37e: ineg
      // 37f: i2d
      // 380: iload 4
      // 382: dup_x2
      // 383: pop
      // 384: iload 5
      // 386: i2s
      // 387: dup_x2
      // 388: pop
      // 389: dconst_0
      // 38a: iload 26
      // 38c: i2d
      // 38d: bipush 7
      // 38f: anewarray 4
      // 392: dup_x2
      // 393: dup_x2
      // 394: pop
      // 395: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 398: bipush 6
      // 39a: swap
      // 39b: aastore
      // 39c: dup_x2
      // 39d: dup_x2
      // 39e: pop
      // 39f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a2: bipush 5
      // 3a3: swap
      // 3a4: aastore
      // 3a5: dup_x2
      // 3a6: dup_x2
      // 3a7: pop
      // 3a8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3ab: bipush 4
      // 3ac: swap
      // 3ad: aastore
      // 3ae: dup_x1
      // 3af: swap
      // 3b0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3b3: bipush 3
      // 3b4: swap
      // 3b5: aastore
      // 3b6: dup_x1
      // 3b7: swap
      // 3b8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3bb: bipush 2
      // 3bc: swap
      // 3bd: aastore
      // 3be: dup_x1
      // 3bf: swap
      // 3c0: bipush 1
      // 3c1: swap
      // 3c2: aastore
      // 3c3: dup_x1
      // 3c4: swap
      // 3c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3c8: bipush 0
      // 3c9: swap
      // 3ca: aastore
      // 3cb: invokestatic a/vV.E ([Ljava/lang/Object;)La/wX;
      // 3ce: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 3d1: pop
      // 3d2: iinc 26 1
      // 3d5: ifnull 2fb
      // 3d8: bipush 0
      // 3d9: istore 26
      // 3db: iload 26
      // 3dd: iload 25
      // 3df: if_icmpgt 4c5
      // 3e2: aload 17
      // 3e4: aload 15
      // 3e6: ifnonnull 4c7
      // 3e9: iload 3
      // 3ea: i2s
      // 3eb: aload 16
      // 3ed: bipush 1
      // 3ee: iload 22
      // 3f0: iadd
      // 3f1: i2d
      // 3f2: iload 4
      // 3f4: dup_x2
      // 3f5: pop
      // 3f6: iload 5
      // 3f8: i2s
      // 3f9: dup_x2
      // 3fa: pop
      // 3fb: dconst_0
      // 3fc: iload 26
      // 3fe: ineg
      // 3ff: i2d
      // 400: bipush 7
      // 402: anewarray 4
      // 405: dup_x2
      // 406: dup_x2
      // 407: pop
      // 408: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 40b: bipush 6
      // 40d: swap
      // 40e: aastore
      // 40f: dup_x2
      // 410: dup_x2
      // 411: pop
      // 412: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 415: bipush 5
      // 416: swap
      // 417: aastore
      // 418: dup_x2
      // 419: dup_x2
      // 41a: pop
      // 41b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 41e: bipush 4
      // 41f: swap
      // 420: aastore
      // 421: dup_x1
      // 422: swap
      // 423: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 426: bipush 3
      // 427: swap
      // 428: aastore
      // 429: dup_x1
      // 42a: swap
      // 42b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 42e: bipush 2
      // 42f: swap
      // 430: aastore
      // 431: dup_x1
      // 432: swap
      // 433: bipush 1
      // 434: swap
      // 435: aastore
      // 436: dup_x1
      // 437: swap
      // 438: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 43b: bipush 0
      // 43c: swap
      // 43d: aastore
      // 43e: invokestatic a/vV.E ([Ljava/lang/Object;)La/wX;
      // 441: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 444: pop
      // 445: aload 17
      // 447: aload 16
      // 449: bipush 1
      // 44a: iload 23
      // 44c: iadd
      // 44d: ineg
      // 44e: goto 45b
      // 451: ldc2_w 286072335717393757
      // 454: lload 1
      // 455: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45a: athrow
      // 45b: i2d
      // 45c: dconst_0
      // 45d: iload 26
      // 45f: ineg
      // 460: i2d
      // 461: dstore 8
      // 463: dstore 10
      // 465: dstore 12
      // 467: astore 14
      // 469: iload 3
      // 46a: i2s
      // 46b: aload 14
      // 46d: iload 4
      // 46f: iload 5
      // 471: i2s
      // 472: dload 12
      // 474: dload 10
      // 476: dload 8
      // 478: bipush 7
      // 47a: anewarray 4
      // 47d: dup_x2
      // 47e: dup_x2
      // 47f: pop
      // 480: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 483: bipush 6
      // 485: swap
      // 486: aastore
      // 487: dup_x2
      // 488: dup_x2
      // 489: pop
      // 48a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 48d: bipush 5
      // 48e: swap
      // 48f: aastore
      // 490: dup_x2
      // 491: dup_x2
      // 492: pop
      // 493: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 496: bipush 4
      // 497: swap
      // 498: aastore
      // 499: dup_x1
      // 49a: swap
      // 49b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 49e: bipush 3
      // 49f: swap
      // 4a0: aastore
      // 4a1: dup_x1
      // 4a2: swap
      // 4a3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4a6: bipush 2
      // 4a7: swap
      // 4a8: aastore
      // 4a9: dup_x1
      // 4aa: swap
      // 4ab: bipush 1
      // 4ac: swap
      // 4ad: aastore
      // 4ae: dup_x1
      // 4af: swap
      // 4b0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4b3: bipush 0
      // 4b4: swap
      // 4b5: aastore
      // 4b6: invokestatic a/vV.E ([Ljava/lang/Object;)La/wX;
      // 4b9: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 4bc: pop
      // 4bd: aload 15
      // 4bf: iinc 26 1
      // 4c2: ifnull 3db
      // 4c5: aload 17
      // 4c7: areturn
      // try (321 -> 327): 327 a/Pl
      // try (340 -> 482): 483 a/Pl
      // try (643 -> 719): 720 a/Pl
   }

   private static wX r(Object[] param0) {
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
      // 0e: checkcast a/mz
      // 11: astore 1
      // 12: pop
      // 13: getstatic a/vV.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w -16079969649130087
      // 1c: lload 2
      // 1d: invokedynamic Ñ (JJ)[Ljava/lang/String; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 1
      // 25: invokevirtual a/mz.E ()D
      // 28: aload 1
      // 29: aload 4
      // 2b: ifnonnull 64
      // 2e: invokevirtual a/mz.F ()D
      // 31: aload 1
      // 32: invokevirtual a/mz.F ()D
      // 35: invokestatic java/lang/Math.floor (D)D
      // 38: dsub
      // 39: ldc2_w 0.8
      // 3c: dcmpl
      // 3d: ifle 63
      // 40: goto 4d
      // 43: ldc2_w -16196938856162973
      // 46: lload 2
      // 47: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 1
      // 4e: invokevirtual a/mz.F ()D
      // 51: invokestatic java/lang/Math.floor (D)D
      // 54: dconst_1
      // 55: dadd
      // 56: goto 6a
      // 59: ldc2_w -16196938856162973
      // 5c: lload 2
      // 5d: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: aload 1
      // 64: invokevirtual a/mz.F ()D
      // 67: invokestatic java/lang/Math.floor (D)D
      // 6a: aload 1
      // 6b: invokevirtual a/mz.b ()D
      // 6e: invokestatic a/wX.K (DDD)La/wX;
      // 71: areturn
      // try (21 -> 34): 35 a/Pl
      // try (26 -> 45): 45 a/Pl
   }

   private static int E(Object[] param0) {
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
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: pop
      // 16: getstatic a/vV.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: ldc2_w 4513439352790336765
      // 1f: lload 3
      // 20: invokedynamic Ñ (JJ)[Ljava/lang/String; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 5
      // 27: dload 1
      // 28: aload 5
      // 2a: ifnonnull 50
      // 2d: ldc2_w 0.7
      // 30: dcmpl
      // 31: iflt 4f
      // 34: goto 41
      // 37: ldc2_w 4513273747104421895
      // 3a: lload 3
      // 3b: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: bipush 1
      // 42: goto 6e
      // 45: ldc2_w 4513273747104421895
      // 48: lload 3
      // 49: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: dload 1
      // 50: ldc2_w 0.3
      // 53: dcmpg
      // 54: aload 5
      // 56: ifnonnull 6a
      // 59: ifgt 6d
      // 5c: goto 69
      // 5f: ldc2_w 4513273747104421895
      // 62: lload 3
      // 63: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: bipush -1
      // 6a: goto 6e
      // 6d: bipush 0
      // 6e: ireturn
      // try (22 -> 28): 29 a/Pl
      // try (25 -> 35): 35 a/Pl
      // try (40 -> 45): 46 a/Pl
   }

   private static int e(Object[] param0) {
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
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: dup
      // 17: bipush 2
      // 18: aaload
      // 19: checkcast java/lang/Boolean
      // 1c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1f: istore 1
      // 20: pop
      // 21: getstatic a/vV.a J
      // 24: lload 2
      // 25: lxor
      // 26: lstore 2
      // 27: ldc2_w 8442750551056650101
      // 2a: lload 2
      // 2b: invokedynamic Ñ (JJ)[Ljava/lang/String; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: astore 6
      // 32: iload 1
      // 33: aload 6
      // 35: ifnonnull 7c
      // 38: ifeq 76
      // 3b: goto 48
      // 3e: ldc2_w 8442568453501490063
      // 41: lload 2
      // 42: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: dload 4
      // 4a: ldc2_w 0.3
      // 4d: dcmpg
      // 4e: aload 6
      // 50: ifnonnull 71
      // 53: goto 60
      // 56: ldc2_w 8442568453501490063
      // 59: lload 2
      // 5a: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: ifgt 74
      // 63: goto 70
      // 66: ldc2_w 8442568453501490063
      // 69: lload 2
      // 6a: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: bipush 1
      // 71: goto 75
      // 74: bipush 0
      // 75: ireturn
      // 76: dload 4
      // 78: ldc2_w 0.7
      // 7b: dcmpl
      // 7c: aload 6
      // 7e: ifnonnull 92
      // 81: iflt 95
      // 84: goto 91
      // 87: ldc2_w 8442568453501490063
      // 8a: lload 2
      // 8b: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/vV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: bipush 1
      // 92: goto 96
      // 95: bipush 0
      // 96: ireturn
      // try (28 -> 32): 33 a/Pl
      // try (31 -> 42): 43 a/Pl
      // try (37 -> 48): 49 a/Pl
      // try (60 -> 63): 64 a/Pl
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static wX E(Object[] var0) {
      int var1 = (Integer)var0[0];
      double var6 = (Double)var0[5];
      double var8 = (Double)var0[6];
      int var10 = (Integer)var0[3];
      int var3 = (Integer)var0[2];
      wX var2 = (wX)var0[1];
      double var4 = (Double)var0[4];
      long var11 = ((long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var10 << 48 >>> 48) ^ a;
      String[] var13 = a<"Ñ">(4831773517293173074L, var11);

      wX var10000;
      label61: {
         label60: {
            try {
               var10000 = var2;
               if (var13 != null) {
                  break label61;
               }

               if (var2.W() >= 0) {
                  break label60;
               }
            } catch (Pl var17) {
               throw a<"Ñ">(var17, 4831592501937776040L, var11);
            }

            var4 = -var4;
         }

         var10000 = var2;
      }

      String[] var10001;
      label52: {
         label51: {
            label50: {
               try {
                  var10001 = var13;
                  if (var1 < 0) {
                     break label52;
                  }

                  if (var13 != null) {
                     break label51;
                  }

                  if (var10000.O() >= 0) {
                     break label50;
                  }
               } catch (Pl var16) {
                  throw a<"Ñ">(var16, 4831592501937776040L, var11);
               }

               var6 = -var6;
            }

            var10000 = var2;
         }

         try {
            var10001 = var13;
         } catch (Pl var14) {
            throw a<"Ñ">(var14, 4831592501937776040L, var11);
         }
      }

      try {
         if (var10001 != null) {
            return var10000;
         }

         if (var10000.S() >= 0) {
            return var2.C(wX.K(var4, var6, var8));
         }
      } catch (Pl var15) {
         throw a<"Ñ">(var15, 4831592501937776040L, var11);
      }

      var8 = -var8;
      return var2.C(wX.K(var4, var6, var8));
   }

   public static void t(String[] var0) {
      g = var0;
   }

   public static String[] Y() {
      return g;
   }

   static {
      long var0 = a ^ 123252387071005L;
      a();
      if (a<"Ñ">(-8668398766201242132L, var0) != null) {
         a<"Ñ">(new String[5], -8668311038847838052L, var0);
      }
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
         case 0 -> 40;
         case 1 -> 57;
         case 2 -> 52;
         case 3 -> 20;
         case 4 -> 44;
         case 5 -> 51;
         case 6 -> 38;
         case 7 -> 1;
         case 8 -> 28;
         case 9 -> 6;
         case 10 -> 39;
         case 11 -> 25;
         case 12 -> 17;
         case 13 -> 14;
         case 14 -> 29;
         case 15 -> 61;
         case 16 -> 31;
         case 17 -> 18;
         case 18 -> 62;
         case 19 -> 59;
         case 20 -> 16;
         case 21 -> 12;
         case 22 -> 54;
         case 23 -> 33;
         case 24 -> 58;
         case 25 -> 4;
         case 26 -> 0;
         case 27 -> 55;
         case 28 -> 47;
         case 29 -> 35;
         case 30 -> 22;
         case 31 -> 46;
         case 32 -> 32;
         case 33 -> 21;
         case 34 -> 26;
         case 35 -> 53;
         case 36 -> 63;
         case 37 -> 23;
         case 38 -> 43;
         case 39 -> 3;
         case 40 -> 49;
         case 41 -> 36;
         case 42 -> 24;
         case 43 -> 27;
         case 44 -> 30;
         case 45 -> 10;
         case 46 -> 37;
         case 47 -> 7;
         case 48 -> 11;
         case 49 -> 9;
         case 50 -> 48;
         case 51 -> 13;
         case 52 -> 5;
         case 53 -> 45;
         case 54 -> 34;
         case 55 -> 15;
         case 56 -> 8;
         case 57 -> 42;
         case 58 -> 41;
         case 59 -> 60;
         case 60 -> 50;
         case 61 -> 56;
         case 62 -> 2;
         default -> 19;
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
      b[0] = ",Zq\u0004";
      b[1] = "\u0017C/\u007f";
      b[2] = "%R\u0012f\u0000tPr\u0019i\u0011;-j\nn\u0018rE";
      b[3] = "b@\"*\u0005\u0016\u0017`)%\u0014Yjx:\"\u001d\u0010\u0002";
      b[4] = void.class;
      c[4] = "java/lang/Void";
      b[5] = "K\u0001\u0012/";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "\u0003D \u0006K#\bK1I*-\u0003@5\u0013";
      b[8] = "So,\u0019abW,w\u000b\\Ih-w\u0018b\u007fWz?\u000e=\u0000";
      b[9] = "\u0013\u0002poyIC\u001a3\u0015,/U\u001dqp\"\u0013C\u001fc\u0015:UT\u0002h),WFg";
      b[10] = " \u000b-\u007fK\u0000p\u0013n\u0005\u000bf#Sm<\r[)\u0003.nw\\b\b-j\n\u0004g\u0000.\u0005";
      b[11] = "z.+D]<*6h>0Zyvk\u0007\u001bgs&(Ua";
      b[12] = "\u000f%\fM\rq\u000bfW_0k4gWL\u000el\u000b0\u001fZQ\u0013\u000e \u0000X_nV%\b[0";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, vV.class.getClassLoader());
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
            var12 = b(513964433421652L, 0L);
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
            var23 = b(513964433421652L, 0L);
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
            var23 = b(513964433421652L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 255 && var8 != 233 && var8 != 'R' && var8 != 205) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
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
         throw new RuntimeException("a/vV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
