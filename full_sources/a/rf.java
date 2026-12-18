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

public class rf extends r6 {
   private final bN e;
   private final bN Z;
   private final bN C;
   private final bN s;
   private final F6 V;
   private static final long a = odd.HC(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map h;
   private static final Object[] j = new Object[12];
   private static final String[] l = new String[12];

   public rf(Uk param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/rf.a J
      // 003: ldc2_w 98405300916982
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 23225987305910
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 79581414112822
      // 014: lxor
      // 015: dup2
      // 016: bipush 32
      // 018: lushr
      // 019: l2i
      // 01a: istore 6
      // 01c: dup2
      // 01d: bipush 32
      // 01f: lshl
      // 020: bipush 48
      // 022: lushr
      // 023: l2i
      // 024: istore 7
      // 026: dup2
      // 027: bipush 48
      // 029: lshl
      // 02a: bipush 48
      // 02c: lushr
      // 02d: l2i
      // 02e: istore 8
      // 030: pop2
      // 031: pop2
      // 032: ldc2_w -3814849899607709730
      // 035: lload 2
      // 036: invokedynamic à (JJ)Ljava/lang/String; bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: aload 0
      // 03c: aload 1
      // 03d: sipush 29154
      // 040: ldc2_w 5629430856105710495
      // 043: lload 2
      // 044: lxor
      // 045: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: newarray 10
      // 04c: dup
      // 04d: bipush 0
      // 04e: sipush 1865
      // 051: ldc2_w 4799425792018261289
      // 054: lload 2
      // 055: lxor
      // 056: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: iastore
      // 05c: dup
      // 05d: bipush 1
      // 05e: sipush 29165
      // 061: ldc2_w 8025426039142863744
      // 064: lload 2
      // 065: lxor
      // 066: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: iastore
      // 06c: dup
      // 06d: bipush 2
      // 06e: sipush 23339
      // 071: ldc2_w 7139670340272257352
      // 074: lload 2
      // 075: lxor
      // 076: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: iastore
      // 07c: dup
      // 07d: bipush 3
      // 07e: sipush 5764
      // 081: ldc2_w 1095939798769677567
      // 084: lload 2
      // 085: lxor
      // 086: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: iastore
      // 08c: dup
      // 08d: bipush 4
      // 08e: sipush 16149
      // 091: ldc2_w 1499117523232005503
      // 094: lload 2
      // 095: lxor
      // 096: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: iastore
      // 09c: dup
      // 09d: bipush 5
      // 09e: sipush 29759
      // 0a1: ldc2_w 5686149156174878302
      // 0a4: lload 2
      // 0a5: lxor
      // 0a6: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: iastore
      // 0ac: dup
      // 0ad: sipush 27806
      // 0b0: ldc2_w 8242650361580441318
      // 0b3: lload 2
      // 0b4: lxor
      // 0b5: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: sipush 19293
      // 0bd: ldc2_w 4504735245452568891
      // 0c0: lload 2
      // 0c1: lxor
      // 0c2: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: iastore
      // 0c8: dup
      // 0c9: sipush 26621
      // 0cc: ldc2_w 8426198041481201050
      // 0cf: lload 2
      // 0d0: lxor
      // 0d1: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: sipush 5764
      // 0d9: ldc2_w 1095939798769677567
      // 0dc: lload 2
      // 0dd: lxor
      // 0de: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: iastore
      // 0e4: invokestatic a/N9.N ([I)La/N9;
      // 0e7: invokespecial a/r6.<init> (La/Uk;La/N9;)V
      // 0ea: aload 0
      // 0eb: new a/bN
      // 0ee: dup
      // 0ef: aload 0
      // 0f0: getfield a/rf.t La/Uk;
      // 0f3: bipush 4
      // 0f4: newarray 10
      // 0f6: dup
      // 0f7: bipush 0
      // 0f8: sipush 2562
      // 0fb: ldc2_w 9033796589548775549
      // 0fe: lload 2
      // 0ff: lxor
      // 100: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: iastore
      // 106: dup
      // 107: bipush 1
      // 108: sipush 19293
      // 10b: ldc2_w 4504735245452568891
      // 10e: lload 2
      // 10f: lxor
      // 110: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: iastore
      // 116: dup
      // 117: bipush 2
      // 118: sipush 11217
      // 11b: ldc2_w 2414172873167964596
      // 11e: lload 2
      // 11f: lxor
      // 120: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: iastore
      // 126: dup
      // 127: bipush 3
      // 128: sipush 29165
      // 12b: ldc2_w 8025426039142863744
      // 12e: lload 2
      // 12f: lxor
      // 130: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: iastore
      // 136: invokestatic a/N9.N ([I)La/N9;
      // 139: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 13c: dconst_1
      // 13d: invokevirtual a/bN.N (D)La/bN;
      // 140: dconst_0
      // 141: invokevirtual a/bN.j (D)La/bN;
      // 144: ldc2_w 100.0
      // 147: invokevirtual a/bN.B (D)La/bN;
      // 14a: dconst_0
      // 14b: invokevirtual a/bN.F (D)La/bN;
      // 14e: putfield a/rf.e La/bN;
      // 151: astore 9
      // 153: aload 0
      // 154: new a/bN
      // 157: dup
      // 158: aload 0
      // 159: getfield a/rf.t La/Uk;
      // 15c: sipush 22185
      // 15f: ldc2_w 7016144577287648464
      // 162: lload 2
      // 163: lxor
      // 164: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: newarray 10
      // 16b: dup
      // 16c: bipush 0
      // 16d: sipush 31708
      // 170: ldc2_w 530608317603207584
      // 173: lload 2
      // 174: lxor
      // 175: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: iastore
      // 17b: dup
      // 17c: bipush 1
      // 17d: sipush 1184
      // 180: ldc2_w 6645403512215611092
      // 183: lload 2
      // 184: lxor
      // 185: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: iastore
      // 18b: dup
      // 18c: bipush 2
      // 18d: sipush 6929
      // 190: ldc2_w 3802892093877238118
      // 193: lload 2
      // 194: lxor
      // 195: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: iastore
      // 19b: dup
      // 19c: bipush 3
      // 19d: sipush 29165
      // 1a0: ldc2_w 8025426039142863744
      // 1a3: lload 2
      // 1a4: lxor
      // 1a5: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: iastore
      // 1ab: dup
      // 1ac: bipush 4
      // 1ad: sipush 29759
      // 1b0: ldc2_w 5686149156174878302
      // 1b3: lload 2
      // 1b4: lxor
      // 1b5: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: iastore
      // 1bb: dup
      // 1bc: bipush 5
      // 1bd: sipush 27401
      // 1c0: ldc2_w 2287079604556941669
      // 1c3: lload 2
      // 1c4: lxor
      // 1c5: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: iastore
      // 1cb: dup
      // 1cc: sipush 27806
      // 1cf: ldc2_w 8242650361580441318
      // 1d2: lload 2
      // 1d3: lxor
      // 1d4: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: sipush 16149
      // 1dc: ldc2_w 1499117523232005503
      // 1df: lload 2
      // 1e0: lxor
      // 1e1: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: iastore
      // 1e7: dup
      // 1e8: sipush 26621
      // 1eb: ldc2_w 8426198041481201050
      // 1ee: lload 2
      // 1ef: lxor
      // 1f0: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: sipush 23865
      // 1f8: ldc2_w 8211940520249098066
      // 1fb: lload 2
      // 1fc: lxor
      // 1fd: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: iastore
      // 203: dup
      // 204: sipush 29154
      // 207: ldc2_w 5629430856105710495
      // 20a: lload 2
      // 20b: lxor
      // 20c: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: sipush 30344
      // 214: ldc2_w 9001621205582664938
      // 217: lload 2
      // 218: lxor
      // 219: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: iastore
      // 21f: dup
      // 220: sipush 9827
      // 223: ldc2_w 4640205204183942165
      // 226: lload 2
      // 227: lxor
      // 228: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: sipush 12700
      // 230: ldc2_w 6818280390553867253
      // 233: lload 2
      // 234: lxor
      // 235: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: iastore
      // 23b: invokestatic a/N9.N ([I)La/N9;
      // 23e: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 241: dconst_1
      // 242: invokevirtual a/bN.N (D)La/bN;
      // 245: dconst_0
      // 246: invokevirtual a/bN.j (D)La/bN;
      // 249: ldc2_w 100.0
      // 24c: invokevirtual a/bN.B (D)La/bN;
      // 24f: dconst_0
      // 250: invokevirtual a/bN.F (D)La/bN;
      // 253: putfield a/rf.Z La/bN;
      // 256: aload 0
      // 257: new a/bN
      // 25a: dup
      // 25b: aload 0
      // 25c: getfield a/rf.t La/Uk;
      // 25f: sipush 22185
      // 262: ldc2_w 7016144577287648464
      // 265: lload 2
      // 266: lxor
      // 267: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: newarray 10
      // 26e: dup
      // 26f: bipush 0
      // 270: sipush 27450
      // 273: ldc2_w 3493742120813545792
      // 276: lload 2
      // 277: lxor
      // 278: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: iastore
      // 27e: dup
      // 27f: bipush 1
      // 280: sipush 23865
      // 283: ldc2_w 8211940520249098066
      // 286: lload 2
      // 287: lxor
      // 288: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: iastore
      // 28e: dup
      // 28f: bipush 2
      // 290: sipush 5764
      // 293: ldc2_w 1095939798769677567
      // 296: lload 2
      // 297: lxor
      // 298: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: iastore
      // 29e: dup
      // 29f: bipush 3
      // 2a0: sipush 7563
      // 2a3: ldc2_w 7983749172258488293
      // 2a6: lload 2
      // 2a7: lxor
      // 2a8: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: iastore
      // 2ae: dup
      // 2af: bipush 4
      // 2b0: sipush 1184
      // 2b3: ldc2_w 6645403512215611092
      // 2b6: lload 2
      // 2b7: lxor
      // 2b8: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: iastore
      // 2be: dup
      // 2bf: bipush 5
      // 2c0: sipush 29165
      // 2c3: ldc2_w 8025426039142863744
      // 2c6: lload 2
      // 2c7: lxor
      // 2c8: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: iastore
      // 2ce: dup
      // 2cf: sipush 27806
      // 2d2: ldc2_w 8242650361580441318
      // 2d5: lload 2
      // 2d6: lxor
      // 2d7: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: sipush 5764
      // 2df: ldc2_w 1095939798769677567
      // 2e2: lload 2
      // 2e3: lxor
      // 2e4: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: iastore
      // 2ea: dup
      // 2eb: sipush 26621
      // 2ee: ldc2_w 8426198041481201050
      // 2f1: lload 2
      // 2f2: lxor
      // 2f3: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: sipush 23865
      // 2fb: ldc2_w 8211940520249098066
      // 2fe: lload 2
      // 2ff: lxor
      // 300: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: iastore
      // 306: dup
      // 307: sipush 29154
      // 30a: ldc2_w 5629430856105710495
      // 30d: lload 2
      // 30e: lxor
      // 30f: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: sipush 30344
      // 317: ldc2_w 9001621205582664938
      // 31a: lload 2
      // 31b: lxor
      // 31c: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: iastore
      // 322: dup
      // 323: sipush 9827
      // 326: ldc2_w 4640205204183942165
      // 329: lload 2
      // 32a: lxor
      // 32b: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: sipush 12700
      // 333: ldc2_w 6818280390553867253
      // 336: lload 2
      // 337: lxor
      // 338: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: iastore
      // 33e: invokestatic a/N9.N ([I)La/N9;
      // 341: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 344: dconst_1
      // 345: invokevirtual a/bN.N (D)La/bN;
      // 348: dconst_0
      // 349: invokevirtual a/bN.j (D)La/bN;
      // 34c: ldc2_w 100.0
      // 34f: invokevirtual a/bN.B (D)La/bN;
      // 352: dconst_0
      // 353: invokevirtual a/bN.F (D)La/bN;
      // 356: putfield a/rf.C La/bN;
      // 359: aload 0
      // 35a: new a/bN
      // 35d: dup
      // 35e: aload 0
      // 35f: getfield a/rf.t La/Uk;
      // 362: sipush 9827
      // 365: ldc2_w 4640205204183942165
      // 368: lload 2
      // 369: lxor
      // 36a: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: newarray 10
      // 371: dup
      // 372: bipush 0
      // 373: sipush 15976
      // 376: ldc2_w 5697776736718101511
      // 379: lload 2
      // 37a: lxor
      // 37b: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 380: iastore
      // 381: dup
      // 382: bipush 1
      // 383: sipush 29759
      // 386: ldc2_w 5686149156174878302
      // 389: lload 2
      // 38a: lxor
      // 38b: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: iastore
      // 391: dup
      // 392: bipush 2
      // 393: sipush 31078
      // 396: ldc2_w 2417799248232340243
      // 399: lload 2
      // 39a: lxor
      // 39b: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: iastore
      // 3a1: dup
      // 3a2: bipush 3
      // 3a3: sipush 1184
      // 3a6: ldc2_w 6645403512215611092
      // 3a9: lload 2
      // 3aa: lxor
      // 3ab: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: iastore
      // 3b1: dup
      // 3b2: bipush 4
      // 3b3: sipush 28990
      // 3b6: ldc2_w 5391264768288084800
      // 3b9: lload 2
      // 3ba: lxor
      // 3bb: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: iastore
      // 3c1: dup
      // 3c2: bipush 5
      // 3c3: sipush 11085
      // 3c6: ldc2_w 1672906569493940521
      // 3c9: lload 2
      // 3ca: lxor
      // 3cb: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d0: iastore
      // 3d1: dup
      // 3d2: sipush 27806
      // 3d5: ldc2_w 8242650361580441318
      // 3d8: lload 2
      // 3d9: lxor
      // 3da: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: sipush 23865
      // 3e2: ldc2_w 8211940520249098066
      // 3e5: lload 2
      // 3e6: lxor
      // 3e7: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ec: iastore
      // 3ed: dup
      // 3ee: sipush 26621
      // 3f1: ldc2_w 8426198041481201050
      // 3f4: lload 2
      // 3f5: lxor
      // 3f6: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fb: sipush 31078
      // 3fe: ldc2_w 2417799248232340243
      // 401: lload 2
      // 402: lxor
      // 403: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 408: iastore
      // 409: dup
      // 40a: sipush 29154
      // 40d: ldc2_w 5629430856105710495
      // 410: lload 2
      // 411: lxor
      // 412: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 417: sipush 1184
      // 41a: ldc2_w 6645403512215611092
      // 41d: lload 2
      // 41e: lxor
      // 41f: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: iastore
      // 425: invokestatic a/N9.N ([I)La/N9;
      // 428: invokespecial a/bN.<init> (La/xr;La/N9;)V
      // 42b: ldc2_w 0.1
      // 42e: invokevirtual a/bN.N (D)La/bN;
      // 431: dconst_1
      // 432: invokevirtual a/bN.j (D)La/bN;
      // 435: ldc2_w 6.0
      // 438: invokevirtual a/bN.B (D)La/bN;
      // 43b: ldc2_w 2.0
      // 43e: invokevirtual a/bN.F (D)La/bN;
      // 441: putfield a/rf.s La/bN;
      // 444: aload 0
      // 445: new a/F6
      // 448: dup
      // 449: invokespecial a/F6.<init> ()V
      // 44c: putfield a/rf.V La/F6;
      // 44f: aload 0
      // 450: getfield a/rf.e La/bN;
      // 453: aload 0
      // 454: invokedynamic get (La/rf;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ri.P ()Z, ()Ljava/lang/Boolean; ]
      // 459: invokevirtual a/bN.P (Ljava/util/function/Supplier;)La/AY;
      // 45c: pop
      // 45d: aload 0
      // 45e: getfield a/rf.Z La/bN;
      // 461: aload 0
      // 462: invokedynamic get (La/rf;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/ri.P ()Z, ()Ljava/lang/Boolean; ]
      // 467: invokevirtual a/bN.P (Ljava/util/function/Supplier;)La/AY;
      // 46a: pop
      // 46b: aload 0
      // 46c: getfield a/rf.C La/bN;
      // 46f: aload 0
      // 470: lload 4
      // 472: invokedynamic get (La/rf;J)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/rf.lambda$new$0 (J)Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 477: invokevirtual a/bN.P (Ljava/util/function/Supplier;)La/AY;
      // 47a: pop
      // 47b: aload 0
      // 47c: getfield a/rf.s La/bN;
      // 47f: aload 0
      // 480: iload 6
      // 482: iload 7
      // 484: i2s
      // 485: iload 8
      // 487: invokedynamic get (La/rf;ISI)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, a/rf.lambda$new$1 (ISI)Ljava/lang/Boolean;, ()Ljava/lang/Boolean; ]
      // 48c: invokevirtual a/bN.P (Ljava/util/function/Supplier;)La/AY;
      // 48f: pop
      // 490: aload 9
      // 492: ifnull 4c6
      // 495: ldc2_w -3814949779579108091
      // 498: lload 2
      // 499: invokedynamic à (JJ)Z bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49e: ifeq 4bc
      // 4a1: goto 4ae
      // 4a4: ldc2_w -3815003079027879094
      // 4a7: lload 2
      // 4a8: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ad: athrow
      // 4ae: bipush 0
      // 4af: goto 4bd
      // 4b2: ldc2_w -3815003079027879094
      // 4b5: lload 2
      // 4b6: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bb: athrow
      // 4bc: bipush 1
      // 4bd: ldc2_w -3815081456549234099
      // 4c0: lload 2
      // 4c1: invokedynamic à (ZJJ)V bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c6: return
      // try (169 -> 551): 552 a/Pl
      // try (547 -> 558): 558 a/Pl
   }

   private boolean p(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/rf.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -4739569737401511191
      // 15: lload 2
      // 16: invokedynamic à (JJ)Ljava/lang/String; bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: getfield a/rf.e La/bN;
      // 21: invokevirtual a/bN.O ()F
      // 24: fconst_0
      // 25: fcmpl
      // 26: aload 4
      // 28: ifnonnull 67
      // 2b: ifgt 66
      // 2e: goto 3b
      // 31: ldc2_w -4739714541350623619
      // 34: lload 2
      // 35: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: getfield a/rf.Z La/bN;
      // 3f: invokevirtual a/bN.O ()F
      // 42: fconst_0
      // 43: fcmpl
      // 44: aload 4
      // 46: ifnonnull 67
      // 49: goto 56
      // 4c: ldc2_w -4739714541350623619
      // 4f: lload 2
      // 50: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: ifle 6a
      // 59: goto 66
      // 5c: ldc2_w -4739714541350623619
      // 5f: lload 2
      // 60: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: bipush 1
      // 67: goto 6b
      // 6a: bipush 0
      // 6b: ireturn
      // try (16 -> 24): 25 a/Pl
      // try (23 -> 36): 37 a/Pl
      // try (29 -> 42): 43 a/Pl
   }

   @Override
   public void B(AZ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/rf.a J
      // 003: ldc2_w 58543732824126
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 6833297597957
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: aload 1
      // 012: invokevirtual a/AZ.e ()F
      // 015: fstore 7
      // 017: aload 1
      // 018: invokevirtual a/AZ.w ()La/mz;
      // 01b: astore 8
      // 01d: aload 1
      // 01e: invokevirtual a/AZ.V ()La/zr;
      // 021: invokeinterface a/zr.m ()F 1
      // 026: ldc_w 1.5
      // 029: fmul
      // 02a: fstore 9
      // 02c: ldc_w 0.1
      // 02f: fstore 10
      // 031: ldc2_w -9095438930805396202
      // 034: lload 2
      // 035: invokedynamic à (JJ)Ljava/lang/String; bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: aload 1
      // 03b: invokevirtual a/AZ.U ()La/pD;
      // 03e: astore 11
      // 040: new a/cI
      // 043: dup
      // 044: fload 10
      // 046: f2d
      // 047: fload 10
      // 049: ldc_w 1.5
      // 04c: fmul
      // 04d: f2d
      // 04e: fload 10
      // 050: f2d
      // 051: invokespecial a/cI.<init> (DDD)V
      // 054: astore 12
      // 056: astore 6
      // 058: aload 0
      // 059: getfield a/rf.e La/bN;
      // 05c: invokevirtual a/bN.O ()F
      // 05f: invokestatic a/F6.i (F)F
      // 062: fstore 13
      // 064: aload 0
      // 065: lload 4
      // 067: bipush 1
      // 068: anewarray 282
      // 06b: dup_x2
      // 06c: dup_x2
      // 06d: pop
      // 06e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 071: bipush 0
      // 072: swap
      // 073: aastore
      // 074: invokevirtual a/rf.p ([Ljava/lang/Object;)Z
      // 077: ifeq 08e
      // 07a: new java/util/ArrayList
      // 07d: dup
      // 07e: invokespecial java/util/ArrayList.<init> ()V
      // 081: goto 08f
      // 084: ldc2_w -9095566280246503038
      // 087: lload 2
      // 088: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aconst_null
      // 08f: astore 14
      // 091: invokestatic a/ia.N ()La/ia;
      // 094: invokeinterface a/ia.R ()La/nf; 1
      // 099: invokeinterface a/nf.S ()La/s1; 1
      // 09e: astore 15
      // 0a0: aload 15
      // 0a2: getstatic a/cI.A La/cI;
      // 0a5: invokevirtual a/s1.D (La/cI;)La/cI;
      // 0a8: astore 16
      // 0aa: aload 15
      // 0ac: getstatic a/cI.p La/cI;
      // 0af: invokevirtual a/s1.D (La/cI;)La/cI;
      // 0b2: astore 17
      // 0b4: aload 15
      // 0b6: getstatic a/cI.Z La/cI;
      // 0b9: invokevirtual a/s1.D (La/cI;)La/cI;
      // 0bc: astore 18
      // 0be: ldc_w 1.2
      // 0c1: ldc_w 0.5
      // 0c4: fload 7
      // 0c6: fmul
      // 0c7: fsub
      // 0c8: fstore 19
      // 0ca: fload 7
      // 0cc: fconst_0
      // 0cd: fconst_1
      // 0ce: invokestatic java/lang/Math.clamp (FFF)F
      // 0d1: fstore 20
      // 0d3: fload 10
      // 0d5: aload 0
      // 0d6: getfield a/rf.s La/bN;
      // 0d9: invokevirtual a/bN.O ()F
      // 0dc: fmul
      // 0dd: fstore 21
      // 0df: aload 8
      // 0e1: dconst_0
      // 0e2: aload 1
      // 0e3: invokevirtual a/AZ.V ()La/zr;
      // 0e6: invokeinterface a/zr.T ()F 1
      // 0eb: f2d
      // 0ec: ldc2_w 2.0
      // 0ef: ddiv
      // 0f0: dconst_0
      // 0f1: invokevirtual a/mz.x (DDD)La/mz;
      // 0f4: astore 22
      // 0f6: aload 1
      // 0f7: getstatic a/a2.I La/CPq;
      // 0fa: getstatic a/od.T La/od;
      // 0fd: bipush 0
      // 0fe: invokestatic a/a2.O (La/pD;Z)La/Ey;
      // 101: invokevirtual a/AZ.R (La/CPq;La/Ey;)La/bT;
      // 104: astore 23
      // 106: bipush 0
      // 107: istore 24
      // 109: iload 24
      // 10b: sipush 13352
      // 10e: ldc2_w 3302513275321670792
      // 111: lload 2
      // 112: lxor
      // 113: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: if_icmpge 215
      // 11b: aload 0
      // 11c: aload 6
      // 11e: ifnonnull 216
      // 121: aload 1
      // 122: iload 24
      // 124: fload 9
      // 126: fload 19
      // 128: bipush 4
      // 129: anewarray 282
      // 12c: dup_x1
      // 12d: swap
      // 12e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 131: bipush 3
      // 132: swap
      // 133: aastore
      // 134: dup_x1
      // 135: swap
      // 136: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 139: bipush 2
      // 13a: swap
      // 13b: aastore
      // 13c: dup_x1
      // 13d: swap
      // 13e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 141: bipush 1
      // 142: swap
      // 143: aastore
      // 144: dup_x1
      // 145: swap
      // 146: bipush 0
      // 147: swap
      // 148: aastore
      // 149: invokevirtual a/rf.U ([Ljava/lang/Object;)La/mz;
      // 14c: astore 25
      // 14e: aload 6
      // 150: new a/mz
      // 153: dup
      // 154: aload 25
      // 156: getfield a/mz.l D
      // 159: aload 8
      // 15b: getfield a/mz.W D
      // 15e: dconst_1
      // 15f: dadd
      // 160: aload 25
      // 162: getfield a/mz.T D
      // 165: invokespecial a/mz.<init> (DDD)V
      // 168: astore 26
      // 16a: aload 22
      // 16c: aload 26
      // 16e: invokevirtual a/mz.b (La/mz;)La/mz;
      // 171: invokevirtual a/mz.C ()La/mz;
      // 174: astore 27
      // 176: ifnonnull 210
      // 179: aload 23
      // 17b: new a/cI
      // 17e: dup
      // 17f: aload 25
      // 181: getfield a/mz.l D
      // 184: aload 25
      // 186: getfield a/mz.W D
      // 189: aload 25
      // 18b: getfield a/mz.T D
      // 18e: invokespecial a/cI.<init> (DDD)V
      // 191: getstatic a/cI.p La/cI;
      // 194: new a/cI
      // 197: dup
      // 198: aload 27
      // 19a: getfield a/mz.l D
      // 19d: aload 27
      // 19f: getfield a/mz.W D
      // 1a2: aload 27
      // 1a4: getfield a/mz.T D
      // 1a7: invokespecial a/cI.<init> (DDD)V
      // 1aa: invokestatic a/s1.Y (La/cI;La/cI;)La/s1;
      // 1ad: aload 12
      // 1af: invokestatic a/Cut.g (La/cI;La/s1;La/cI;)La/Cut;
      // 1b2: aload 11
      // 1b4: iload 24
      // 1b6: i2d
      // 1b7: ldc2_w 360.0
      // 1ba: ddiv
      // 1bb: invokestatic a/C0b.f (La/pD;D)La/od;
      // 1be: fload 20
      // 1c0: f2d
      // 1c1: invokevirtual a/od.k (D)La/od;
      // 1c4: invokevirtual a/bT.r (La/Cut;La/od;)V
      // 1c7: aload 14
      // 1c9: ifnull 20d
      // 1cc: goto 1d9
      // 1cf: ldc2_w -9095566280246503038
      // 1d2: lload 2
      // 1d3: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: athrow
      // 1d9: aload 14
      // 1db: new a/oz
      // 1de: dup
      // 1df: aload 25
      // 1e1: aload 16
      // 1e3: aload 18
      // 1e5: aload 17
      // 1e7: fload 21
      // 1e9: fload 21
      // 1eb: getstatic a/ni.H La/ni;
      // 1ee: fconst_1
      // 1ef: getstatic a/od.T La/od;
      // 1f2: invokevirtual a/od.m ()I
      // 1f5: fload 20
      // 1f7: invokespecial a/oz.<init> (La/mz;La/cI;La/cI;La/cI;FFLa/ni;FIF)V
      // 1fa: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1ff: pop
      // 200: goto 20d
      // 203: ldc2_w -9095566280246503038
      // 206: lload 2
      // 207: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: athrow
      // 20d: iinc 24 20
      // 210: aload 6
      // 212: ifnull 109
      // 215: aload 0
      // 216: getfield a/rf.t La/Uk;
      // 219: invokevirtual a/Uk.V ()La/AR;
      // 21c: astore 24
      // 21e: aload 24
      // 220: aload 6
      // 222: ifnonnull 247
      // 225: invokevirtual a/AR.D ()Z
      // 228: ifeq 30a
      // 22b: goto 238
      // 22e: ldc2_w -9095566280246503038
      // 231: lload 2
      // 232: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: athrow
      // 238: aload 24
      // 23a: goto 247
      // 23d: ldc2_w -9095566280246503038
      // 240: lload 2
      // 241: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: athrow
      // 247: ldc_w 0.33
      // 24a: invokevirtual a/AR.l (F)F
      // 24d: fstore 25
      // 24f: aload 24
      // 251: invokevirtual a/AR.Q ()F
      // 254: ldc_w 10.0
      // 257: fdiv
      // 258: fstore 26
      // 25a: invokestatic a/ia.N ()La/ia;
      // 25d: invokeinterface a/ia.R ()La/nf; 1
      // 262: invokeinterface a/nf.k ()La/s1; 1
      // 267: astore 27
      // 269: aload 1
      // 26a: getstatic a/rf.c Ljava/lang/String;
      // 26d: invokestatic a/Fh.h (Ljava/lang/String;)La/yR;
      // 270: aload 1
      // 271: invokevirtual a/AZ.j ()La/pD;
      // 274: invokevirtual a/AZ.g (La/yR;La/pD;)La/bT;
      // 277: astore 28
      // 279: aload 27
      // 27b: fload 25
      // 27d: fneg
      // 27e: f2d
      // 27f: ldc2_w 2.0
      // 282: ddiv
      // 283: fload 25
      // 285: fneg
      // 286: f2d
      // 287: ldc2_w 2.0
      // 28a: ddiv
      // 28b: dconst_0
      // 28c: fload 25
      // 28e: f2d
      // 28f: fload 25
      // 291: f2d
      // 292: invokestatic a/a2.r (La/s1;DDDDD)La/CP9;
      // 295: astore 29
      // 297: getstatic a/od.T La/od;
      // 29a: fload 26
      // 29c: f2d
      // 29d: invokevirtual a/od.k (D)La/od;
      // 2a0: astore 30
      // 2a2: bipush 0
      // 2a3: istore 31
      // 2a5: iload 31
      // 2a7: sipush 13352
      // 2aa: ldc2_w 3302513275321670792
      // 2ad: lload 2
      // 2ae: lxor
      // 2af: invokedynamic k (IJ)I bsm=a/rf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: if_icmpge 30a
      // 2b7: aload 0
      // 2b8: aload 6
      // 2ba: ifnonnull 322
      // 2bd: aload 1
      // 2be: iload 31
      // 2c0: fload 9
      // 2c2: fload 19
      // 2c4: bipush 4
      // 2c5: anewarray 282
      // 2c8: dup_x1
      // 2c9: swap
      // 2ca: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2cd: bipush 3
      // 2ce: swap
      // 2cf: aastore
      // 2d0: dup_x1
      // 2d1: swap
      // 2d2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2d5: bipush 2
      // 2d6: swap
      // 2d7: aastore
      // 2d8: dup_x1
      // 2d9: swap
      // 2da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2dd: bipush 1
      // 2de: swap
      // 2df: aastore
      // 2e0: dup_x1
      // 2e1: swap
      // 2e2: bipush 0
      // 2e3: swap
      // 2e4: aastore
      // 2e5: invokevirtual a/rf.U ([Ljava/lang/Object;)La/mz;
      // 2e8: astore 32
      // 2ea: aload 6
      // 2ec: aload 29
      // 2ee: aload 28
      // 2f0: aload 32
      // 2f2: getfield a/mz.l D
      // 2f5: aload 32
      // 2f7: getfield a/mz.W D
      // 2fa: aload 32
      // 2fc: getfield a/mz.T D
      // 2ff: aload 30
      // 301: invokevirtual a/CP9.a (La/bT;DDDLa/od;)V
      // 304: iinc 31 20
      // 307: ifnull 2a5
      // 30a: aload 14
      // 30c: aload 6
      // 30e: ifnonnull 357
      // 311: ifnull 35e
      // 314: goto 321
      // 317: ldc2_w -9095566280246503038
      // 31a: lload 2
      // 31b: invokedynamic à (Ljava/lang/Object;JJ)La/Pl; bsm=a/rf.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: athrow
      // 321: aload 0
      // 322: getfield a/rf.V La/F6;
      // 325: aload 0
      // 326: getfield a/rf.Z La/bN;
      // 329: invokevirtual a/bN.O ()F
      // 32c: ldc_w 0.01
      // 32f: fmul
      // 330: invokevirtual a/F6.m (F)La/F6;
      // 333: aload 0
      // 334: getfield a/rf.C La/bN;
      // 337: invokevirtual a/bN.O ()F
      // 33a: ldc_w 0.01
      // 33d: fmul
      // 33e: invokevirtual a/F6.V (F)La/F6;
      // 341: fload 13
      // 343: invokevirtual a/F6.k (F)La/F6;
      // 346: aload 0
      // 347: getfield a/rf.e La/bN;
      // 34a: invokevirtual a/bN.O ()F
      // 34d: ldc_w 0.01
      // 350: fmul
      // 351: invokevirtual a/F6.x (F)La/F6;
      // 354: pop
      // 355: aload 14
      // 357: aload 0
      // 358: getfield a/rf.V La/F6;
      // 35b: invokestatic a/yr.o (Ljava/util/List;La/F6;)V
      // 35e: aload 1
      // 35f: aload 11
      // 361: invokevirtual a/AZ.i (La/pD;)V
      // 364: return
      // try (48 -> 65): 65 a/Pl
      // try (183 -> 219): 220 a/Pl
      // try (184 -> 241): 242 a/Pl
      // try (253 -> 258): 259 a/Pl
      // try (256 -> 264): 265 a/Pl
      // try (367 -> 371): 372 a/Pl
   }

   private mz U(Object[] var1) {
      int var4 = (Integer)var1[1];
      float var3 = (Float)var1[3];
      AZ var5 = (AZ)var1[0];
      float var2 = (Float)var1[2];
      float var6 = var5.M();
      float var7 = (float)(Math.sin(Math.toRadians(var4 + var6 * 0.3F)) * var2 * var3);
      float var8 = (float)(0.1F + var5.V().T() * Math.abs(Math.sin(var4)));
      float var9 = (float)(Math.cos(Math.toRadians(var4 + var6 * 0.3F)) * var2 * var3);
      return var5.w().x(var7, var8, var9);
   }

   static {
      d();
      long var11 = a ^ 39072350737406L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("¢N\u00adwf\u0099é{".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      c = var22;
      h = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[28];
      int var3 = 0;
      String var4 = "\u001a(ýfN\u0015Óü\u0098®dÅ\u0002Ó\f½uú²\f\u0014VdÈØ=ý\u0095\u00808\u0018\u009bMÝ²7ô¨!ö\u0017&®ß\u008a-¾Ç\u0001c:£±\u007fêvüQ8¿\u001b/´BÖf-7¤\u0006?>~z²ö\u008e\u0016\u001d\u0099 5È\u0011ç?\u0092£\u000b¿8p\b<\u0083öòÊ|_(»\u0088Y\u009aq\u008d\u0000Ri\u0005F\u0016gÌ»\u0086id%\u0013H\u0081\u001e~K\u0082·¤ððÕ(V\u0015¢<í^`D{\u0088\u0084¿Ä±pK\u008aà¿è©\u0097d:×\u0006\u007f\u0013\u0097\nÓ\u009f\u0092~J\u0006ØyS¼B\u0014\"b®n\u0086\u0013T\\Ù\u0017\u0006\u001f\rw¦\u0095ÎJ¶\u0017\u0083@µYN\u0083M.`À\u0099\u0007h";
      int var5 = "\u001a(ýfN\u0015Óü\u0098®dÅ\u0002Ó\f½uú²\f\u0014VdÈØ=ý\u0095\u00808\u0018\u009bMÝ²7ô¨!ö\u0017&®ß\u008a-¾Ç\u0001c:£±\u007fêvüQ8¿\u001b/´BÖf-7¤\u0006?>~z²ö\u008e\u0016\u001d\u0099 5È\u0011ç?\u0092£\u000b¿8p\b<\u0083öòÊ|_(»\u0088Y\u009aq\u008d\u0000Ri\u0005F\u0016gÌ»\u0086id%\u0013H\u0081\u001e~K\u0082·¤ððÕ(V\u0015¢<í^`D{\u0088\u0084¿Ä±pK\u008aà¿è©\u0097d:×\u0006\u007f\u0013\u0097\nÓ\u009f\u0092~J\u0006ØyS¼B\u0014\"b®n\u0086\u0013T\\Ù\u0017\u0006\u001f\rw¦\u0095ÎJ¶\u0017\u0083@µYN\u0083M.`À\u0099\u0007h"
         .length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     f = var6;
                     g = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "Ùú\u008c}79ÌË\u0096\u0082¡3\u008a\u008fuw";
                  var5 = "Ùú\u008c}79ÌË\u0096\u0082¡3\u008a\u008fuw".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26979;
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/rf", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/rf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 55;
         case 1 -> 21;
         case 2 -> 6;
         case 3 -> 46;
         case 4 -> 48;
         case 5 -> 51;
         case 6 -> 59;
         case 7 -> 33;
         case 8 -> 17;
         case 9 -> 40;
         case 10 -> 37;
         case 11 -> 62;
         case 12 -> 5;
         case 13 -> 50;
         case 14 -> 7;
         case 15 -> 22;
         case 16 -> 41;
         case 17 -> 58;
         case 18 -> 10;
         case 19 -> 16;
         case 20 -> 43;
         case 21 -> 24;
         case 22 -> 8;
         case 23 -> 32;
         case 24 -> 38;
         case 25 -> 34;
         case 26 -> 49;
         case 27 -> 13;
         case 28 -> 19;
         case 29 -> 52;
         case 30 -> 42;
         case 31 -> 23;
         case 32 -> 9;
         case 33 -> 45;
         case 34 -> 35;
         case 35 -> 3;
         case 36 -> 39;
         case 37 -> 36;
         case 38 -> 2;
         case 39 -> 61;
         case 40 -> 60;
         case 41 -> 31;
         case 42 -> 29;
         case 43 -> 27;
         case 44 -> 44;
         case 45 -> 20;
         case 46 -> 11;
         case 47 -> 15;
         case 48 -> 4;
         case 49 -> 1;
         case 50 -> 12;
         case 51 -> 28;
         case 52 -> 14;
         case 53 -> 53;
         case 54 -> 26;
         case 55 -> 25;
         case 56 -> 47;
         case 57 -> 0;
         case 58 -> 30;
         case 59 -> 57;
         case 60 -> 63;
         case 61 -> 54;
         case 62 -> 18;
         default -> 56;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      j[0] = "SJL\t";
      j[1] = "e'\t)";
      j[2] = "z<q^";
      j[3] = "E/ocj`N ~,\u0017x]'we";
      j[4] = "'-T6";
      j[5] = boolean.class;
      l[5] = "java/lang/Boolean";
      j[6] = void.class;
      l[6] = "java/lang/Void";
      j[7] = "*TO\u0000'\u0019![^OF\u0017*PZ\u0015";
      j[8] = "1DACD&j\u0010Y~\u001c\u001b2\u001bY\u0015OklN\u001f\u001au\":UMD\u0005|o\u0013B~";
      j[9] = "!Q>\u0002mW~M1[]D\u001a\u0006-\u000b`\\\u007fL'\b;<&Pb\u00062\u0005`R6Q]";
      j[10] = "\u001b\u0010{\u0001='YPx\u001e_8\"Zt\u0015 1Z\u001c)\u001b8X";
      j[11] = "4\u001d\u00050$jk\u0001\ni\u0014a\u000fJ\u00169)aj\u0000\u001c:r\u0001";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, rf.class.getClassLoader());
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

      String var6 = l[var4];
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
            var12 = j(549752844854324L, 0L);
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

      String var6 = l[var4];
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
            var23 = j(549752844854324L, 0L);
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
            var23 = j(549752844854324L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'n' && var8 != 'E' && var8 != 164 && var8 != 209) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 224) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'n') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'E') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 164) {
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
         throw new RuntimeException("a/rf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
