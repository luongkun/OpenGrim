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

public class r4 extends r3 {
   private @Nullable CEs D;
   private static final long c = odd.hG(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap g;
   private static final Map i = new HashMap(13);
   private static final Object[] j = new Object[12];
   private static final String[] k = new String[12];

   public r4(bu param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/r4.c J
      // 003: ldc2_w 108110953762140
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6827738831435055504
      // 00b: lload 2
      // 00c: invokedynamic G (JJ)I bsm=a/r4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: aload 1
      // 013: sipush 9084
      // 016: ldc2_w 1316351173606551371
      // 019: lload 2
      // 01a: lxor
      // 01b: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: newarray 10
      // 022: dup
      // 023: bipush 0
      // 024: sipush 17685
      // 027: ldc2_w 7926366887007176998
      // 02a: lload 2
      // 02b: lxor
      // 02c: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: iastore
      // 032: dup
      // 033: bipush 1
      // 034: sipush 21738
      // 037: ldc2_w 1449946361868900568
      // 03a: lload 2
      // 03b: lxor
      // 03c: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: iastore
      // 042: dup
      // 043: bipush 2
      // 044: sipush 4162
      // 047: ldc2_w 6636767621960735842
      // 04a: lload 2
      // 04b: lxor
      // 04c: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: iastore
      // 052: dup
      // 053: bipush 3
      // 054: sipush 22664
      // 057: ldc2_w 3205303000955049150
      // 05a: lload 2
      // 05b: lxor
      // 05c: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: iastore
      // 062: dup
      // 063: bipush 4
      // 064: sipush 4320
      // 067: ldc2_w 3562907270492134608
      // 06a: lload 2
      // 06b: lxor
      // 06c: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: iastore
      // 072: dup
      // 073: bipush 5
      // 074: sipush 2672
      // 077: ldc2_w 4035255123853051479
      // 07a: lload 2
      // 07b: lxor
      // 07c: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: iastore
      // 082: dup
      // 083: sipush 8469
      // 086: ldc2_w 697088378836921657
      // 089: lload 2
      // 08a: lxor
      // 08b: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: sipush 25784
      // 093: ldc2_w 6726977567995422854
      // 096: lload 2
      // 097: lxor
      // 098: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: iastore
      // 09e: dup
      // 09f: sipush 5434
      // 0a2: ldc2_w 7856792659807508759
      // 0a5: lload 2
      // 0a6: lxor
      // 0a7: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: sipush 27400
      // 0af: ldc2_w 3751408431009195810
      // 0b2: lload 2
      // 0b3: lxor
      // 0b4: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: iastore
      // 0ba: dup
      // 0bb: sipush 17901
      // 0be: ldc2_w 2619153505261603282
      // 0c1: lload 2
      // 0c2: lxor
      // 0c3: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: sipush 15716
      // 0cb: ldc2_w 2110126141946540359
      // 0ce: lload 2
      // 0cf: lxor
      // 0d0: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: iastore
      // 0d6: dup
      // 0d7: sipush 25238
      // 0da: ldc2_w 5926342008151568047
      // 0dd: lload 2
      // 0de: lxor
      // 0df: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: sipush 25260
      // 0e7: ldc2_w 5363215923069873805
      // 0ea: lload 2
      // 0eb: lxor
      // 0ec: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: iastore
      // 0f2: dup
      // 0f3: sipush 18099
      // 0f6: ldc2_w 423827338639788687
      // 0f9: lload 2
      // 0fa: lxor
      // 0fb: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: sipush 4264
      // 103: ldc2_w 1178844565135531136
      // 106: lload 2
      // 107: lxor
      // 108: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: iastore
      // 10e: dup
      // 10f: sipush 6199
      // 112: ldc2_w 8832081510032938008
      // 115: lload 2
      // 116: lxor
      // 117: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: sipush 4320
      // 11f: ldc2_w 3562907270492134608
      // 122: lload 2
      // 123: lxor
      // 124: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: iastore
      // 12a: dup
      // 12b: sipush 540
      // 12e: ldc2_w 7382449196669603373
      // 131: lload 2
      // 132: lxor
      // 133: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: sipush 19542
      // 13b: ldc2_w 6153690584797659252
      // 13e: lload 2
      // 13f: lxor
      // 140: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: iastore
      // 146: dup
      // 147: sipush 945
      // 14a: ldc2_w 3031660358700404632
      // 14d: lload 2
      // 14e: lxor
      // 14f: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: sipush 25784
      // 157: ldc2_w 6726977567995422854
      // 15a: lload 2
      // 15b: lxor
      // 15c: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: iastore
      // 162: dup
      // 163: sipush 19836
      // 166: ldc2_w 2605068423842120023
      // 169: lload 2
      // 16a: lxor
      // 16b: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: sipush 21140
      // 173: ldc2_w 8185055244980248242
      // 176: lload 2
      // 177: lxor
      // 178: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: iastore
      // 17e: dup
      // 17f: sipush 6287
      // 182: ldc2_w 6219499295935075511
      // 185: lload 2
      // 186: lxor
      // 187: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: sipush 4162
      // 18f: ldc2_w 6636767621960735842
      // 192: lload 2
      // 193: lxor
      // 194: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: iastore
      // 19a: dup
      // 19b: sipush 32711
      // 19e: ldc2_w 6948389353647797225
      // 1a1: lload 2
      // 1a2: lxor
      // 1a3: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: sipush 19542
      // 1ab: ldc2_w 6153690584797659252
      // 1ae: lload 2
      // 1af: lxor
      // 1b0: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: iastore
      // 1b6: dup
      // 1b7: sipush 14618
      // 1ba: ldc2_w 7182144212878701863
      // 1bd: lload 2
      // 1be: lxor
      // 1bf: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: sipush 31638
      // 1c7: ldc2_w 2440240745264084899
      // 1ca: lload 2
      // 1cb: lxor
      // 1cc: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: iastore
      // 1d2: dup
      // 1d3: sipush 17613
      // 1d6: ldc2_w 8717530326751463657
      // 1d9: lload 2
      // 1da: lxor
      // 1db: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: sipush 28411
      // 1e3: ldc2_w 5040266864745046735
      // 1e6: lload 2
      // 1e7: lxor
      // 1e8: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: iastore
      // 1ee: dup
      // 1ef: sipush 15008
      // 1f2: ldc2_w 6805653815187551898
      // 1f5: lload 2
      // 1f6: lxor
      // 1f7: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: sipush 31638
      // 1ff: ldc2_w 2440240745264084899
      // 202: lload 2
      // 203: lxor
      // 204: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: iastore
      // 20a: dup
      // 20b: sipush 30995
      // 20e: ldc2_w 6835880062765823286
      // 211: lload 2
      // 212: lxor
      // 213: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: sipush 19542
      // 21b: ldc2_w 6153690584797659252
      // 21e: lload 2
      // 21f: lxor
      // 220: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: iastore
      // 226: dup
      // 227: sipush 25933
      // 22a: ldc2_w 7932519620446316864
      // 22d: lload 2
      // 22e: lxor
      // 22f: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: sipush 12652
      // 237: ldc2_w 370904710379322711
      // 23a: lload 2
      // 23b: lxor
      // 23c: invokedynamic r (IJ)I bsm=a/r4.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: iastore
      // 242: invokestatic a/N9.N ([I)La/N9;
      // 245: invokespecial a/r3.<init> (La/bu;La/N9;)V
      // 248: istore 4
      // 24a: iload 4
      // 24c: ifne 280
      // 24f: ldc2_w -6827894525434842333
      // 252: lload 2
      // 253: invokedynamic G (JJ)Z bsm=a/r4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: ifeq 276
      // 25b: goto 268
      // 25e: ldc2_w -6827969244838998410
      // 261: lload 2
      // 262: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/r4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: athrow
      // 268: bipush 0
      // 269: goto 277
      // 26c: ldc2_w -6827969244838998410
      // 26f: lload 2
      // 270: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/r4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: athrow
      // 276: bipush 1
      // 277: ldc2_w -6827844275484269252
      // 27a: lload 2
      // 27b: invokedynamic G (ZJJ)V bsm=a/r4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: return
      // try (258 -> 264): 265 a/Pl
      // try (260 -> 271): 271 a/Pl
   }

   @Override
   public CN5 n(cp var1) {
      return var1.r;
   }

   @Override
   public boolean z() {
      long var1 = c ^ 102381984413736L;
      long var3 = var1 ^ 63318216698275L;

      try {
         if (E(new Object[]{var3}) != null) {
            return true;
         }
      } catch (Pl var5) {
         throw c<"G">(var5, -7761371853286442238L, var1);
      }

      return false;
   }

   @Override
   public void F(cp param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/r4.c J
      // 03: ldc2_w 51287950006557
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 81564282456214
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -756689108543706575
      // 14: lload 2
      // 15: invokedynamic G (JJ)I bsm=a/r4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: lload 4
      // 1c: bipush 1
      // 1d: anewarray 152
      // 20: dup_x2
      // 21: dup_x2
      // 22: pop
      // 23: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26: bipush 0
      // 27: swap
      // 28: aastore
      // 29: invokestatic a/r4.E ([Ljava/lang/Object;)La/CEs;
      // 2c: astore 7
      // 2e: istore 6
      // 30: aload 7
      // 32: iload 6
      // 34: ifeq 5e
      // 37: ifnull 5a
      // 3a: goto 47
      // 3d: ldc2_w -756777553949091273
      // 40: lload 2
      // 41: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/r4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 0
      // 48: aload 7
      // 4a: putfield a/r4.D La/CEs;
      // 4d: goto 5a
      // 50: ldc2_w -756777553949091273
      // 53: lload 2
      // 54: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/r4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: aload 0
      // 5b: getfield a/r4.D La/CEs;
      // 5e: astore 8
      // 60: aload 8
      // 62: iload 6
      // 64: ifeq 7a
      // 67: ifnonnull 78
      // 6a: goto 77
      // 6d: ldc2_w -756777553949091273
      // 70: lload 2
      // 71: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/r4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: return
      // 78: aload 8
      // 7a: invokeinterface a/CEs.K ()La/RR; 1
      // 7f: invokevirtual a/RR.u ()Ljava/lang/String;
      // 82: astore 9
      // 84: aload 1
      // 85: getfield a/cp.r La/CNz;
      // 88: getfield a/CNz.z La/LA;
      // 8b: aload 9
      // 8d: iload 6
      // 8f: ifeq d3
      // 92: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 95: aload 1
      // 96: getfield a/cp.r La/CNz;
      // 99: getfield a/CNz.D La/LA;
      // 9c: aload 8
      // 9e: getstatic a/an.L La/mx;
      // a1: invokeinterface a/mx.B ()La/z1; 1
      // a6: if_acmpne d6
      // a9: goto b6
      // ac: ldc2_w -756777553949091273
      // af: lload 2
      // b0: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/r4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: invokestatic a/_P.w ()La/gt;
      // b9: ldc a/xx
      // bb: invokevirtual a/gt.m (Ljava/lang/Class;)La/xC;
      // be: checkcast a/xx
      // c1: aload 9
      // c3: invokevirtual a/xx.o (Ljava/lang/String;)Ljava/lang/String;
      // c6: goto d3
      // c9: ldc2_w -756777553949091273
      // cc: lload 2
      // cd: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/r4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: athrow
      // d3: goto d8
      // d6: aload 9
      // d8: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // db: return
      // try (26 -> 30): 31 a/Pl
      // try (29 -> 38): 39 a/Pl
      // try (46 -> 50): 51 a/Pl
      // try (60 -> 74): 75 a/Pl
      // try (66 -> 85): 86 a/Pl
   }

   private static @Nullable CEs E(Object[] param0) {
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
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic a/r4.c J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w -7959628932241223993
      // 15: lload 1
      // 16: invokedynamic G (JJ)I bsm=a/r4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: invokestatic a/_P.w ()La/gt;
      // 1e: ldc a/hD
      // 20: invokevirtual a/gt.m (Ljava/lang/Class;)La/xC;
      // 23: checkcast a/hD
      // 26: astore 4
      // 28: istore 3
      // 29: aload 4
      // 2b: iload 3
      // 2c: ifeq 51
      // 2f: invokevirtual a/hD.L ()Z
      // 32: ifeq 57
      // 35: goto 42
      // 38: ldc2_w -7959718472593735999
      // 3b: lload 1
      // 3c: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/r4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 4
      // 44: goto 51
      // 47: ldc2_w -7959718472593735999
      // 4a: lload 1
      // 4b: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/r4.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: invokevirtual a/hD.z ()La/CEs;
      // 54: goto 58
      // 57: aconst_null
      // 58: areturn
      // try (21 -> 26): 27 a/Pl
      // try (24 -> 32): 33 a/Pl
   }

   static {
      d();
      long var0 = c ^ 63982583200897L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[33];
      int var5 = 0;
      String var6 = "\fxJ\\A°\u0096\u00ad¢i dÍ½¥x\u0006N¥ò\bÝé¤Q\u0089 \u001a4Ì\\¹Ï»rÑ\u0001t\u0093öxw'\u00ad3¿\"ñ\u0001\u0007[hV\u0019º(È(\u0015õÔs0`B³ÌÜrj\u009cÑüÛæ\b7lãÛÝU`Ïûd¤3I\u00adé\u001fì\u0090\u00ada\næ9[PèrÛÄhÇÛ-\u009fó\u000b\\Ø\u0099\u0096Johë\u0016\u007f?_\u009dº!\u000e\u0088\u0084\u009fÊ:\u0001Üº¬Í¹\bc\u0001Ù5:-Ý\u0010K\u0014Ò$a¿ÿ¬\u008c£Â\u0092<UqÕ\u0083ñ\u00ad\u008a3É¥UFk`P¾\u0082£ú\u0016ß-\u0094üLçx@º\u001c9ÿì¶\u0095X\u0097K±§ ¹åh~ÔtÎ/'\u0080\u0092ì½3\u008d°\u0085¢ÔX·ÿ\u0015ª×µ¾:<\u0080\\Ëè[àÁèX±\bBjIìª\t";
      int var7 = "\fxJ\\A°\u0096\u00ad¢i dÍ½¥x\u0006N¥ò\bÝé¤Q\u0089 \u001a4Ì\\¹Ï»rÑ\u0001t\u0093öxw'\u00ad3¿\"ñ\u0001\u0007[hV\u0019º(È(\u0015õÔs0`B³ÌÜrj\u009cÑüÛæ\b7lãÛÝU`Ïûd¤3I\u00adé\u001fì\u0090\u00ada\næ9[PèrÛÄhÇÛ-\u009fó\u000b\\Ø\u0099\u0096Johë\u0016\u007f?_\u009dº!\u000e\u0088\u0084\u009fÊ:\u0001Üº¬Í¹\bc\u0001Ù5:-Ý\u0010K\u0014Ò$a¿ÿ¬\u008c£Â\u0092<UqÕ\u0083ñ\u00ad\u008a3É¥UFk`P¾\u0082£ú\u0016ß-\u0094üLçx@º\u001c9ÿì¶\u0095X\u0097K±§ ¹åh~ÔtÎ/'\u0080\u0092ì½3\u008d°\u0085¢ÔX·ÿ\u0015ª×µ¾:<\u0080\\Ëè[àÁèX±\bBjIìª\t"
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
                     d = var8;
                     g = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "m_Ýà#bãi8]\u0095¬fâ¥Ã";
                  var7 = "m_Ýà#bãi8]\u0095¬fâ¥Ã".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11537;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/r4", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/r4" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 61;
         case 1 -> 29;
         case 2 -> 49;
         case 3 -> 50;
         case 4 -> 60;
         case 5 -> 2;
         case 6 -> 16;
         case 7 -> 39;
         case 8 -> 54;
         case 9 -> 22;
         case 10 -> 53;
         case 11 -> 13;
         case 12 -> 11;
         case 13 -> 10;
         case 14 -> 7;
         case 15 -> 57;
         case 16 -> 47;
         case 17 -> 37;
         case 18 -> 32;
         case 19 -> 51;
         case 20 -> 24;
         case 21 -> 52;
         case 22 -> 44;
         case 23 -> 20;
         case 24 -> 31;
         case 25 -> 18;
         case 26 -> 41;
         case 27 -> 27;
         case 28 -> 28;
         case 29 -> 48;
         case 30 -> 17;
         case 31 -> 23;
         case 32 -> 9;
         case 33 -> 34;
         case 34 -> 59;
         case 35 -> 1;
         case 36 -> 8;
         case 37 -> 6;
         case 38 -> 25;
         case 39 -> 12;
         case 40 -> 26;
         case 41 -> 38;
         case 42 -> 4;
         case 43 -> 46;
         case 44 -> 21;
         case 45 -> 15;
         case 46 -> 35;
         case 47 -> 14;
         case 48 -> 33;
         case 49 -> 62;
         case 50 -> 55;
         case 51 -> 43;
         case 52 -> 40;
         case 53 -> 56;
         case 54 -> 19;
         case 55 -> 63;
         case 56 -> 0;
         case 57 -> 3;
         case 58 -> 36;
         case 59 -> 45;
         case 60 -> 58;
         case 61 -> 30;
         case 62 -> 42;
         default -> 5;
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
      j[0] = "w|\u001en";
      j[1] = "\\DGZ";
      j[2] = "pl;}\u0012";
      j[3] = int.class;
      k[3] = "java/lang/Integer";
      j[4] = "&{\u0017g";
      j[5] = boolean.class;
      k[5] = "java/lang/Boolean";
      j[6] = void.class;
      k[6] = "java/lang/Void";
      j[7] = "$<T<d./3Es\u0005 $8A)";
      j[8] = "v\u0019sqEb-I)\u000e@\u0005(M/~F:k\u001e~7)<.Oba\u0016\u007f}\u001e+\u000e";
      j[9] = "\u000e\b!3`mHV5+\u0018J5\u0004c8cj\bJ.;d\u0003";
      j[10] = "eSD#\u0003\r#\rP;{\u001b^_\u0006(\u0000\nc\u0011K+\u0007cb\u001aV?\u0000\u001f.\u0002@){";
      j[11] = "\rbaI~IK`/K\u001eI4!|Io\u0011\t` \u001eu,";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, r4.class.getClassLoader());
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
            var12 = j(514229341878634L, 0L);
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
            var23 = j(514229341878634L, 0L);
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
            var23 = j(514229341878634L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 229 && var8 != 'X' && var8 != 'a' && var8 != 224) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 229) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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
         throw new RuntimeException("a/r4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
