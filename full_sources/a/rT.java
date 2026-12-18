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
import java.util.Iterator;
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

public class rT extends r3 {
   private static final long c = odd.WF(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap g;
   private static final Map i = new HashMap(13);
   private static final Object[] j = new Object[12];
   private static final String[] k = new String[12];

   public rT(bu param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/rT.c J
      // 003: ldc2_w 100499799793198
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 564932976388520711
      // 00b: lload 2
      // 00c: invokedynamic º (JJ)[I bsm=a/rT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: aload 1
      // 013: sipush 32087
      // 016: ldc2_w 3021697750703723213
      // 019: lload 2
      // 01a: lxor
      // 01b: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: newarray 10
      // 022: dup
      // 023: bipush 0
      // 024: sipush 12073
      // 027: ldc2_w 3718119730236358832
      // 02a: lload 2
      // 02b: lxor
      // 02c: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: iastore
      // 032: dup
      // 033: bipush 1
      // 034: sipush 13500
      // 037: ldc2_w 7947802204488506153
      // 03a: lload 2
      // 03b: lxor
      // 03c: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: iastore
      // 042: dup
      // 043: bipush 2
      // 044: sipush 13684
      // 047: ldc2_w 2888740126719384297
      // 04a: lload 2
      // 04b: lxor
      // 04c: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: iastore
      // 052: dup
      // 053: bipush 3
      // 054: sipush 5694
      // 057: ldc2_w 4368902247204633007
      // 05a: lload 2
      // 05b: lxor
      // 05c: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: iastore
      // 062: dup
      // 063: bipush 4
      // 064: sipush 8274
      // 067: ldc2_w 7190309791461478337
      // 06a: lload 2
      // 06b: lxor
      // 06c: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: iastore
      // 072: dup
      // 073: bipush 5
      // 074: sipush 5694
      // 077: ldc2_w 4368902247204633007
      // 07a: lload 2
      // 07b: lxor
      // 07c: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: iastore
      // 082: dup
      // 083: sipush 5222
      // 086: ldc2_w 5148929720662801384
      // 089: lload 2
      // 08a: lxor
      // 08b: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: sipush 31613
      // 093: ldc2_w 1413810010167268594
      // 096: lload 2
      // 097: lxor
      // 098: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: iastore
      // 09e: dup
      // 09f: sipush 7011
      // 0a2: ldc2_w 3626753224930014463
      // 0a5: lload 2
      // 0a6: lxor
      // 0a7: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: sipush 7867
      // 0af: ldc2_w 6462044848924307759
      // 0b2: lload 2
      // 0b3: lxor
      // 0b4: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: iastore
      // 0ba: dup
      // 0bb: sipush 3831
      // 0be: ldc2_w 7215863124246339957
      // 0c1: lload 2
      // 0c2: lxor
      // 0c3: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: sipush 13684
      // 0cb: ldc2_w 2888740126719384297
      // 0ce: lload 2
      // 0cf: lxor
      // 0d0: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: iastore
      // 0d6: dup
      // 0d7: sipush 19031
      // 0da: ldc2_w 1587438522176628186
      // 0dd: lload 2
      // 0de: lxor
      // 0df: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: sipush 5694
      // 0e7: ldc2_w 4368902247204633007
      // 0ea: lload 2
      // 0eb: lxor
      // 0ec: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: iastore
      // 0f2: dup
      // 0f3: sipush 17922
      // 0f6: ldc2_w 5676875563678493081
      // 0f9: lload 2
      // 0fa: lxor
      // 0fb: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: sipush 13500
      // 103: ldc2_w 7947802204488506153
      // 106: lload 2
      // 107: lxor
      // 108: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: iastore
      // 10e: dup
      // 10f: sipush 7400
      // 112: ldc2_w 6273491584554644329
      // 115: lload 2
      // 116: lxor
      // 117: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: sipush 21865
      // 11f: ldc2_w 8500828083550452471
      // 122: lload 2
      // 123: lxor
      // 124: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: iastore
      // 12a: dup
      // 12b: sipush 26902
      // 12e: ldc2_w 5082212114515183254
      // 131: lload 2
      // 132: lxor
      // 133: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: sipush 23582
      // 13b: ldc2_w 5746268130006070165
      // 13e: lload 2
      // 13f: lxor
      // 140: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: iastore
      // 146: dup
      // 147: sipush 21527
      // 14a: ldc2_w 6608190194822347675
      // 14d: lload 2
      // 14e: lxor
      // 14f: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: sipush 32197
      // 157: ldc2_w 3042838168625205853
      // 15a: lload 2
      // 15b: lxor
      // 15c: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: iastore
      // 162: dup
      // 163: sipush 28592
      // 166: ldc2_w 879366226623938599
      // 169: lload 2
      // 16a: lxor
      // 16b: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: sipush 31613
      // 173: ldc2_w 1413810010167268594
      // 176: lload 2
      // 177: lxor
      // 178: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: iastore
      // 17e: dup
      // 17f: sipush 24216
      // 182: ldc2_w 4217341207506940170
      // 185: lload 2
      // 186: lxor
      // 187: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: sipush 13684
      // 18f: ldc2_w 2888740126719384297
      // 192: lload 2
      // 193: lxor
      // 194: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: iastore
      // 19a: dup
      // 19b: sipush 32323
      // 19e: ldc2_w 5316836978029973971
      // 1a1: lload 2
      // 1a2: lxor
      // 1a3: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: sipush 5694
      // 1ab: ldc2_w 4368902247204633007
      // 1ae: lload 2
      // 1af: lxor
      // 1b0: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: iastore
      // 1b6: dup
      // 1b7: sipush 14221
      // 1ba: ldc2_w 896642002218129435
      // 1bd: lload 2
      // 1be: lxor
      // 1bf: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: sipush 17351
      // 1c7: ldc2_w 3081034893987638350
      // 1ca: lload 2
      // 1cb: lxor
      // 1cc: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: iastore
      // 1d2: dup
      // 1d3: sipush 941
      // 1d6: ldc2_w 3884696166905490471
      // 1d9: lload 2
      // 1da: lxor
      // 1db: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: sipush 5694
      // 1e3: ldc2_w 4368902247204633007
      // 1e6: lload 2
      // 1e7: lxor
      // 1e8: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: iastore
      // 1ee: dup
      // 1ef: sipush 6790
      // 1f2: ldc2_w 4126525472484603141
      // 1f5: lload 2
      // 1f6: lxor
      // 1f7: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: sipush 13684
      // 1ff: ldc2_w 2888740126719384297
      // 202: lload 2
      // 203: lxor
      // 204: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: iastore
      // 20a: dup
      // 20b: sipush 24787
      // 20e: ldc2_w 1611132810182741836
      // 211: lload 2
      // 212: lxor
      // 213: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: sipush 29571
      // 21b: ldc2_w 8991248294104947723
      // 21e: lload 2
      // 21f: lxor
      // 220: invokedynamic k (IJ)I bsm=a/rT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: iastore
      // 226: invokestatic a/N9.N ([I)La/N9;
      // 229: invokespecial a/r3.<init> (La/bu;La/N9;)V
      // 22c: astore 4
      // 22e: aload 4
      // 230: ifnull 264
      // 233: ldc2_w 565069858348605558
      // 236: lload 2
      // 237: invokedynamic º (JJ)Z bsm=a/rT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: ifeq 25a
      // 23f: goto 24c
      // 242: ldc2_w 565168532007074979
      // 245: lload 2
      // 246: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/rT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: athrow
      // 24c: bipush 0
      // 24d: goto 25b
      // 250: ldc2_w 565168532007074979
      // 253: lload 2
      // 254: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/rT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: athrow
      // 25a: bipush 1
      // 25b: ldc2_w 564995028304043583
      // 25e: lload 2
      // 25f: invokedynamic º (ZJJ)V bsm=a/rT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: return
      // try (246 -> 252): 253 a/Pl
      // try (248 -> 259): 259 a/Pl
   }

   @Override
   public CN5 n(cp var1) {
      return var1.a;
   }

   @Override
   public boolean z() {
      long var1 = c ^ 58487390424499L;
      long var3 = var1 ^ 139330250064359L;

      try {
         if (U(new Object[]{var3}) != null) {
            return true;
         }
      } catch (Pl var5) {
         throw c<"º">(var5, -7761233091225571522L, var1);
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
      // 00: getstatic a/rT.c J
      // 03: ldc2_w 77556001025158
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 14296264909010
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -756861599986005585
      // 14: lload 2
      // 15: invokedynamic º (JJ)[I bsm=a/rT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: lload 4
      // 1c: bipush 1
      // 1d: anewarray 140
      // 20: dup_x2
      // 21: dup_x2
      // 22: pop
      // 23: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26: bipush 0
      // 27: swap
      // 28: aastore
      // 29: invokestatic a/rT.U ([Ljava/lang/Object;)La/Im;
      // 2c: astore 7
      // 2e: astore 6
      // 30: aload 7
      // 32: ifnonnull 40
      // 35: return
      // 36: ldc2_w -756608967609987573
      // 39: lload 2
      // 3a: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/rT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 1
      // 41: getfield a/cp.a La/CNR;
      // 44: getfield a/CNR.b La/LA;
      // 47: aload 7
      // 49: aload 6
      // 4b: ifnonnull 75
      // 4e: invokevirtual a/Im.v ()Z
      // 51: ifeq 73
      // 54: goto 61
      // 57: ldc2_w -756608967609987573
      // 5a: lload 2
      // 5b: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/rT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 7
      // 63: invokevirtual a/Im.p ()La/N9;
      // 66: goto 78
      // 69: ldc2_w -756608967609987573
      // 6c: lload 2
      // 6d: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/rT.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 7
      // 75: invokevirtual a/Im.r ()La/N9;
      // 78: invokevirtual a/LA.M (Ljava/lang/CharSequence;)V
      // 7b: aload 1
      // 7c: getfield a/cp.a La/CNR;
      // 7f: getfield a/CNR.R La/L0;
      // 82: aload 7
      // 84: invokevirtual a/Im.w ()La/aZ;
      // 87: invokevirtual a/aZ.J ()J
      // 8a: l2f
      // 8b: aload 7
      // 8d: invokevirtual a/Im.P ()J
      // 90: l2f
      // 91: fdiv
      // 92: fconst_0
      // 93: fconst_1
      // 94: invokestatic java/lang/Math.clamp (FFF)F
      // 97: invokevirtual a/L0.T (F)V
      // 9a: aload 1
      // 9b: getfield a/cp.a La/CNR;
      // 9e: getfield a/CNR.k La/L0;
      // a1: aload 7
      // a3: invokevirtual a/Im.l ()F
      // a6: invokevirtual a/L0.T (F)V
      // a9: aload 1
      // aa: getfield a/cp.a La/CNR;
      // ad: getfield a/CNR.S La/L2;
      // b0: aload 7
      // b2: invokevirtual a/Im.U ()La/sn;
      // b5: invokevirtual a/sn.A ()La/od;
      // b8: invokevirtual a/L2.y (Ljava/lang/Object;)V
      // bb: return
      // try (26 -> 29): 29 a/Pl
      // try (33 -> 41): 42 a/Pl
      // try (39 -> 49): 49 a/Pl
   }

   private static @Nullable Im U(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = c ^ var1;
      int[] var10000 = c<"º">(-8334406392948641658L, var1);
      Im var4 = null;
      int[] var3 = var10000;
      Iterator var5 = sm.f.iterator();

      while (true) {
         if (var5.hasNext()) {
            var8 = (Im)var5.next();
            if (var3 != null) {
               break;
            }

            Im var6 = var8;
            var4 = var6;
            if (var3 == null) {
               continue;
            }
         }

         var8 = var4;
         break;
      }

      return var8;
   }

   static {
      d();
      long var0 = c ^ 33873755998911L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[28];
      int var5 = 0;
      String var6 = "¬\u0091JÔIüï\u0006\u0003Ê\u001fÌ÷ø\u0013mþú\u009fC\u0085r]>\u0018\u000f´\u008c\u008dÎhz\u001eFáë\u001fb\u001f6E\u001aL\ff|Ûµ\u0098ê\u001eh}\u001fË\u0090N\u0082è³vV[M\u0011kY\nJ\u001cÂRE·ë!ré `®\u0081\u008a±_¸\u0086\u0081ëé`Q_¥\u0084`\u0007-Ôl\u0014q)\u0083Ü\u0007%j\u0011{òÔ\u00040ú\u008b©Cý.G±µZí\u0093n¾Ý«\u000f7ºà¥h\u0017®h\u0092\u0083Ä\u00072\u000e(8Ð\u0091î\u0096ÇÛ\u009c\u0093\u0081Kwðÿ¥N\u0086\u009e\u007f\u009c\u0089UC\u0019Íp|\u0088\u00ad}þè\u0086#´÷ÉÛz\u007fi¹ÑdSO\u008fç\u0092ªÕÆðÔ\u00adãÄ&\u0087öb\u0019";
      int var7 = "¬\u0091JÔIüï\u0006\u0003Ê\u001fÌ÷ø\u0013mþú\u009fC\u0085r]>\u0018\u000f´\u008c\u008dÎhz\u001eFáë\u001fb\u001f6E\u001aL\ff|Ûµ\u0098ê\u001eh}\u001fË\u0090N\u0082è³vV[M\u0011kY\nJ\u001cÂRE·ë!ré `®\u0081\u008a±_¸\u0086\u0081ëé`Q_¥\u0084`\u0007-Ôl\u0014q)\u0083Ü\u0007%j\u0011{òÔ\u00040ú\u008b©Cý.G±µZí\u0093n¾Ý«\u000f7ºà¥h\u0017®h\u0092\u0083Ä\u00072\u000e(8Ð\u0091î\u0096ÇÛ\u009c\u0093\u0081Kwðÿ¥N\u0086\u009e\u007f\u009c\u0089UC\u0019Íp|\u0088\u00ad}þè\u0086#´÷ÉÛz\u007fi¹ÑdSO\u008fç\u0092ªÕÆðÔ\u00adãÄ&\u0087öb\u0019"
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

                  var6 = "»ëR\u009eÒÝ$ü¶\u0010\u001em\u001bõÉõ";
                  var7 = "»ëR\u009eÒÝ$ü¶\u0010\u001em\u001bõÉõ".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10316;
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
         throw new RuntimeException("a/rT", var15);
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
         throw new RuntimeException("a/rT" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 14;
         case 1 -> 44;
         case 2 -> 36;
         case 3 -> 25;
         case 4 -> 31;
         case 5 -> 16;
         case 6 -> 23;
         case 7 -> 55;
         case 8 -> 61;
         case 9 -> 38;
         case 10 -> 41;
         case 11 -> 51;
         case 12 -> 27;
         case 13 -> 39;
         case 14 -> 2;
         case 15 -> 20;
         case 16 -> 5;
         case 17 -> 24;
         case 18 -> 53;
         case 19 -> 59;
         case 20 -> 28;
         case 21 -> 45;
         case 22 -> 54;
         case 23 -> 12;
         case 24 -> 46;
         case 25 -> 47;
         case 26 -> 40;
         case 27 -> 42;
         case 28 -> 34;
         case 29 -> 29;
         case 30 -> 13;
         case 31 -> 15;
         case 32 -> 4;
         case 33 -> 1;
         case 34 -> 30;
         case 35 -> 33;
         case 36 -> 63;
         case 37 -> 35;
         case 38 -> 11;
         case 39 -> 58;
         case 40 -> 10;
         case 41 -> 37;
         case 42 -> 9;
         case 43 -> 57;
         case 44 -> 21;
         case 45 -> 17;
         case 46 -> 52;
         case 47 -> 18;
         case 48 -> 0;
         case 49 -> 6;
         case 50 -> 50;
         case 51 -> 3;
         case 52 -> 19;
         case 53 -> 32;
         case 54 -> 48;
         case 55 -> 43;
         case 56 -> 56;
         case 57 -> 60;
         case 58 -> 62;
         case 59 -> 22;
         case 60 -> 7;
         case 61 -> 49;
         case 62 -> 26;
         default -> 8;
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
      j[0] = "\tE\u0006S";
      j[1] = boolean.class;
      k[1] = "java/lang/Boolean";
      j[2] = void.class;
      k[2] = "java/lang/Void";
      j[3] = ";\u0001\r\"";
      j[4] = "=`Oi";
      j[5] = "+\u001d>IW";
      j[6] = "|^";
      j[7] = "\u0004B\u001b{\u0014t\u000fM\n4uz\u0004F\u000en";
      j[8] = "XsImubV$T\no^\u000b'Vey`\twXs\u0017gSu\u001axg'C#\u0017\n";
      j[9] = "\u0017!$\blM@{-\u0017Tv+&$\u0004kDYd.\t>=";
      j[10] = "|\tH\u0016\tF4PM\u00064]F\u000f\u001aGHW#RQ\u0001V4}\u0005\u0010\u0000WQ NV\u001e4";
      j[11] = "\u001dxLdtF\u0013/Q\u0003vzN,SlxDL|]z\u0016";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, rT.class.getClassLoader());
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
            var12 = j(541112467728430L, 0L);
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
            var23 = j(541112467728430L, 0L);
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
            var23 = j(541112467728430L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 219 && var8 != 'b' && var8 != 'V' && var8 != 200) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 252) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 186) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 219) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'V') {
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
         throw new RuntimeException("a/rT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
