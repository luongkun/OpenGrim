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

public class qb extends OB {
   private static final float wn = 3.0F;
   public final Mk wl;
   private static final long ab = odd.sV(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final Object[] gb = new Object[22];
   private static final String[] ib = new String[22];

   public qb() {
      long var1 = ab ^ 65056401497018L;
      super();
      this.wl = new Mk(this, 0.0F, d<"µ">(8039100969060539317L, var1));
   }

   @Override
   protected int W() {
      return 3;
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qb.ab J
      // 003: ldc2_w 41389401994810
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w -9074708342179129701
      // 00c: lload 5
      // 00e: invokedynamic ö (JJ)I bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: fload 1
      // 014: fstore 8
      // 016: istore 7
      // 018: fload 3
      // 019: fstore 9
      // 01b: iload 7
      // 01d: ifeq 095
      // 020: aload 0
      // 021: ldc2_w -9074677571481800403
      // 024: lload 5
      // 026: invokedynamic Û (Ljava/lang/Object;JJ)I bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: ifle 086
      // 02e: goto 03c
      // 031: ldc2_w -9072767995744100494
      // 034: lload 5
      // 036: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: aload 0
      // 03d: bipush 0
      // 03e: ldc2_w -9072686448524994958
      // 041: lload 5
      // 043: invokedynamic Û (Ljava/lang/Object;IJJ)La/OB; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: astore 10
      // 04a: aload 10
      // 04c: fload 1
      // 04d: fload 2
      // 04e: fload 3
      // 04f: fload 4
      // 051: ldc2_w -9072806973083357843
      // 054: lload 5
      // 056: invokedynamic Û (Ljava/lang/Object;FFFFJJ)V bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: aload 10
      // 05d: ldc2_w -9072502187771798299
      // 060: lload 5
      // 062: invokedynamic Û (Ljava/lang/Object;JJ)F bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: fstore 8
      // 069: aload 10
      // 06b: ldc2_w -9074448568059746969
      // 06e: lload 5
      // 070: invokedynamic Û (Ljava/lang/Object;JJ)F bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: fstore 9
      // 077: aload 0
      // 078: aload 10
      // 07a: fconst_0
      // 07b: fconst_0
      // 07c: ldc2_w -9074393634549090231
      // 07f: lload 5
      // 081: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: aload 0
      // 087: fload 8
      // 089: fload 9
      // 08b: ldc2_w -9072605476806920819
      // 08e: lload 5
      // 090: invokedynamic Û (Ljava/lang/Object;FFJJ)V bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: aload 0
      // 096: getfield a/qb.wl La/Mk;
      // 099: ldc2_w -9074521793917807551
      // 09c: lload 5
      // 09e: invokedynamic Û (Ljava/lang/Object;JJ)F bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: fconst_0
      // 0a4: fconst_1
      // 0a5: invokestatic java/lang/Math.clamp (FFF)F
      // 0a8: fstore 10
      // 0aa: fload 9
      // 0ac: fload 8
      // 0ae: fcmpl
      // 0af: iload 7
      // 0b1: ifeq 0c6
      // 0b4: ifle 0c9
      // 0b7: goto 0c5
      // 0ba: ldc2_w -9072767995744100494
      // 0bd: lload 5
      // 0bf: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: bipush 1
      // 0c6: goto 0ca
      // 0c9: bipush 0
      // 0ca: istore 11
      // 0cc: iload 11
      // 0ce: ifeq 0e1
      // 0d1: fload 9
      // 0d3: goto 0e3
      // 0d6: ldc2_w -9072767995744100494
      // 0d9: lload 5
      // 0db: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: fload 8
      // 0e3: fload 10
      // 0e5: fmul
      // 0e6: fstore 12
      // 0e8: aload 0
      // 0e9: ldc2_w -9074677571481800403
      // 0ec: lload 5
      // 0ee: invokedynamic Û (Ljava/lang/Object;JJ)I bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: bipush 1
      // 0f4: swap
      // 0f5: dup_x1
      // 0f6: istore 14
      // 0f8: iload 7
      // 0fa: ifeq 144
      // 0fd: if_icmple 126
      // 100: goto 10e
      // 103: ldc2_w -9072767995744100494
      // 106: lload 5
      // 108: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: iload 14
      // 110: sipush 1351
      // 113: ldc2_w 7621568043617667243
      // 116: lload 5
      // 118: lxor
      // 119: invokedynamic j (IJ)I bsm=a/qb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: ixor
      // 11f: istore 15
      // 121: iload 7
      // 123: ifne 317
      // 126: iload 14
      // 128: sipush 13042
      // 12b: ldc2_w 5894636470731996956
      // 12e: lload 5
      // 130: lxor
      // 131: invokedynamic j (IJ)I bsm=a/qb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: goto 144
      // 139: ldc2_w -9072767995744100494
      // 13c: lload 5
      // 13e: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: ixor
      // 145: istore 15
      // 147: iload 7
      // 149: ifne 317
      // 14c: aload 0
      // 14d: bipush 1
      // 14e: ldc2_w -9072686448524994958
      // 151: lload 5
      // 153: invokedynamic Û (Ljava/lang/Object;IJJ)La/OB; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: astore 13
      // 15a: iload 7
      // 15c: ifeq 1f8
      // 15f: iload 11
      // 161: ifeq 1c6
      // 164: goto 172
      // 167: ldc2_w -9072767995744100494
      // 16a: lload 5
      // 16c: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: aload 13
      // 174: fload 8
      // 176: fload 8
      // 178: fload 12
      // 17a: fload 12
      // 17c: ldc2_w -9072806973083357843
      // 17f: lload 5
      // 181: invokedynamic Û (Ljava/lang/Object;FFFFJJ)V bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: iload 7
      // 188: aload 13
      // 18a: fload 8
      // 18c: fload 9
      // 18e: ldc2_w -9072890879657869242
      // 191: lload 5
      // 193: invokedynamic Û (Ljava/lang/Object;FFJJ)V bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: aload 0
      // 199: aload 13
      // 19b: fconst_0
      // 19c: fload 9
      // 19e: aload 13
      // 1a0: ldc2_w -9074448568059746969
      // 1a3: lload 5
      // 1a5: invokedynamic Û (Ljava/lang/Object;JJ)F bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: fsub
      // 1ab: ldc2_w -9074393634549090231
      // 1ae: lload 5
      // 1b0: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: ifne 207
      // 1b8: goto 1c6
      // 1bb: ldc2_w -9072767995744100494
      // 1be: lload 5
      // 1c0: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: athrow
      // 1c6: aload 13
      // 1c8: fload 12
      // 1ca: fload 12
      // 1cc: fload 9
      // 1ce: fload 9
      // 1d0: ldc2_w -9072806973083357843
      // 1d3: lload 5
      // 1d5: invokedynamic Û (Ljava/lang/Object;FFFFJJ)V bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: aload 13
      // 1dc: fload 8
      // 1de: fload 9
      // 1e0: ldc2_w -9072890879657869242
      // 1e3: lload 5
      // 1e5: invokedynamic Û (Ljava/lang/Object;FFJJ)V bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: goto 1f8
      // 1ed: ldc2_w -9072767995744100494
      // 1f0: lload 5
      // 1f2: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: aload 0
      // 1f9: aload 13
      // 1fb: fconst_0
      // 1fc: fconst_0
      // 1fd: ldc2_w -9074393634549090231
      // 200: lload 5
      // 202: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: aload 0
      // 208: ldc2_w -9074677571481800403
      // 20b: lload 5
      // 20d: invokedynamic Û (Ljava/lang/Object;JJ)I bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: bipush 2
      // 213: swap
      // 214: iload 7
      // 216: ifeq 255
      // 219: dup_x1
      // 21a: istore 14
      // 21c: if_icmple 237
      // 21f: iload 14
      // 221: sipush 25015
      // 224: ldc2_w 6262939132771871834
      // 227: lload 5
      // 229: lxor
      // 22a: invokedynamic j (IJ)I bsm=a/qb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: ixor
      // 230: istore 15
      // 232: iload 7
      // 234: ifne 317
      // 237: iload 14
      // 239: sipush 25713
      // 23c: ldc2_w 8955317495638862238
      // 23f: lload 5
      // 241: lxor
      // 242: invokedynamic j (IJ)I bsm=a/qb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: goto 255
      // 24a: ldc2_w -9072767995744100494
      // 24d: lload 5
      // 24f: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: athrow
      // 255: ixor
      // 256: istore 15
      // 258: iload 7
      // 25a: ifne 317
      // 25d: aload 0
      // 25e: bipush 2
      // 25f: ldc2_w -9072686448524994958
      // 262: lload 5
      // 264: invokedynamic Û (Ljava/lang/Object;IJJ)La/OB; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: astore 13
      // 26b: iload 7
      // 26d: ifeq 2d6
      // 270: aload 13
      // 272: fconst_0
      // 273: ldc Infinity
      // 275: fconst_0
      // 276: ldc Infinity
      // 278: ldc2_w -9072806973083357843
      // 27b: lload 5
      // 27d: invokedynamic Û (Ljava/lang/Object;FFFFJJ)V bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: iload 11
      // 284: ifeq 2db
      // 287: goto 295
      // 28a: ldc2_w -9072767995744100494
      // 28d: lload 5
      // 28f: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: athrow
      // 295: aload 0
      // 296: aload 13
      // 298: fload 8
      // 29a: aload 13
      // 29c: ldc2_w -9072502187771798299
      // 29f: lload 5
      // 2a1: invokedynamic Û (Ljava/lang/Object;JJ)F bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: fsub
      // 2a7: fconst_2
      // 2a8: fdiv
      // 2a9: fload 9
      // 2ab: fload 12
      // 2ad: fsub
      // 2ae: ldc 3.0
      // 2b0: fsub
      // 2b1: aload 13
      // 2b3: ldc2_w -9074448568059746969
      // 2b6: lload 5
      // 2b8: invokedynamic Û (Ljava/lang/Object;JJ)F bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: fsub
      // 2be: ldc2_w -9074393634549090231
      // 2c1: lload 5
      // 2c3: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: goto 2d6
      // 2cb: ldc2_w -9072767995744100494
      // 2ce: lload 5
      // 2d0: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: athrow
      // 2d6: iload 7
      // 2d8: ifne 316
      // 2db: aload 0
      // 2dc: aload 13
      // 2de: fload 12
      // 2e0: aload 13
      // 2e2: ldc2_w -9072502187771798299
      // 2e5: lload 5
      // 2e7: invokedynamic Û (Ljava/lang/Object;JJ)F bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: fconst_2
      // 2ed: fdiv
      // 2ee: fsub
      // 2ef: ldc -3.0
      // 2f1: aload 13
      // 2f3: ldc2_w -9074448568059746969
      // 2f6: lload 5
      // 2f8: invokedynamic Û (Ljava/lang/Object;JJ)F bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: fsub
      // 2fe: ldc2_w -9074393634549090231
      // 301: lload 5
      // 303: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 308: goto 316
      // 30b: ldc2_w -9072767995744100494
      // 30e: lload 5
      // 310: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/qb.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: athrow
      // 316: return
      // 317: iload 15
      // 319: iload 14
      // 31b: ixor
      // 31c: sipush 1351
      // 31f: ldc2_w 7621568043617667243
      // 322: lload 5
      // 324: lxor
      // 325: invokedynamic j (IJ)I bsm=a/qb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: ixor
      // 32b: tableswitch 29 0 3 -479 -292 -21 -206
      // 348: aconst_null
      // 349: athrow
      // try (12 -> 19): 20 a/Pl
      // try (70 -> 76): 77 a/Pl
      // try (85 -> 89): 89 a/Pl
      // try (105 -> 108): 109 a/Pl
      // try (121 -> 129): 130 a/Pl
      // try (144 -> 148): 149 a/Pl
      // try (146 -> 181): 182 a/Pl
      // try (153 -> 200): 201 a/Pl
      // try (231 -> 239): 240 a/Pl
      // try (254 -> 266): 267 a/Pl
      // try (256 -> 294): 295 a/Pl
      // try (299 -> 320): 321 a/Pl
   }

   static {
      c();
      long var0 = ab ^ 45843308408426L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "¦a\u007f(ÌLÖ¿A\u0093«å\u000f!d8";
      int var7 = "¦a\u007f(ÌLÖ¿A\u0093«å\u000f!d8".length();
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
                     bb = var8;
                     db = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "â,\u001anÊÃÞ2#\u0081æ\u0098¶#»©";
                  var7 = "â,\u001anÊÃÞ2#\u0081æ\u0098¶#»©".length();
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20473;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = db.get(var14);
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
      long var5 = bb[var3];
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
      Object[] var9 = (Object[])eb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            eb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/qb", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = db.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (ib[var4] != null) {
         return var4;
      }

      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 5;
         case 1 -> 20;
         case 2 -> 60;
         case 3 -> 40;
         case 4 -> 62;
         case 5 -> 54;
         case 6 -> 44;
         case 7 -> 2;
         case 8 -> 24;
         case 9 -> 45;
         case 10 -> 27;
         case 11 -> 48;
         case 12 -> 10;
         case 13 -> 23;
         case 14 -> 16;
         case 15 -> 4;
         case 16 -> 11;
         case 17 -> 59;
         case 18 -> 12;
         case 19 -> 14;
         case 20 -> 33;
         case 21 -> 28;
         case 22 -> 9;
         case 23 -> 37;
         case 24 -> 52;
         case 25 -> 49;
         case 26 -> 17;
         case 27 -> 35;
         case 28 -> 43;
         case 29 -> 42;
         case 30 -> 39;
         case 31 -> 50;
         case 32 -> 36;
         case 33 -> 56;
         case 34 -> 34;
         case 35 -> 7;
         case 36 -> 30;
         case 37 -> 32;
         case 38 -> 61;
         case 39 -> 6;
         case 40 -> 25;
         case 41 -> 21;
         case 42 -> 3;
         case 43 -> 1;
         case 44 -> 53;
         case 45 -> 38;
         case 46 -> 31;
         case 47 -> 26;
         case 48 -> 57;
         case 49 -> 22;
         case 50 -> 18;
         case 51 -> 8;
         case 52 -> 46;
         case 53 -> 58;
         case 54 -> 47;
         case 55 -> 63;
         case 56 -> 51;
         case 57 -> 55;
         case 58 -> 0;
         case 59 -> 15;
         case 60 -> 13;
         case 61 -> 41;
         case 62 -> 19;
         default -> 29;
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

      ib[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      gb[0] = "\u000e>,/";
      gb[1] = int.class;
      ib[1] = "java/lang/Integer";
      gb[2] = "\r5CP";
      gb[3] = float.class;
      ib[3] = "java/lang/Float";
      gb[4] = void.class;
      ib[4] = "java/lang/Void";
      gb[5] = "V>o-";
      gb[6] = "I5\u001a\u0014";
      gb[7] = "\u0014\bA4";
      gb[8] = "\u0013en{";
      gb[9] = "\u001a\u0001Ex7m\u0011\u000eT7Vc\u001a\u0005Pm";
      gb[10] = "H\u000fi~(%\f\rslL-qStd/,\u001c\u000fuv)WK\r{l7:\u0017\fijLm\u0015\u0002st!1\u0014\u0010u\u000fv3\u001a\nkb*2\b\f\u0010500\u0015\u0016tn%+\u0003i";
      gb[11] = "j\u0007|+\u001e:.\u0005f9z9S[a1\u00193>\u0007`#\u001fHi\u0005n9\u0001%5\u0004|?zr/\u0006a%\u001e):\u001dwZ";
      gb[12] = "-`YW[\u000fz}X0hihtHSK\u0000q&^0\u0012\u000fjj]BV\rpx9";
      gb[13] = "j7]\u007fI3=*\\\u0018PUo5@aCo+r\u0003~9n-1Db\u0003*jr[\u0018";
      gb[14] = "\u000b@|MV\u0014OBf_2>2\u001caWQ\u001d_@`EWf";
      gb[15] = "di\u0011c>\u001e3t\u0010\u0004\u000fx`v\u001ag5\u0015<w\baNB>y\u0012\u007f#\u001e?k\u0014\u0004t\u0004=v\u000e`/\u0011&`q";
      gb[16] = "9\u0000\u0015BP\u0015n\u001d\u0014%Ps|\u0014\u0004F@\u001aeF\u0012%";
      gb[17] = "/>\u0015S\u001f4y1\u001f\u0015\u007f\u001a\u0013*K\u001f\u001c5z3\u0019\t\u007f";
      gb[18] = "z\\\u0007X\u0019r&OV\u001b|KG\u0007\\I\u001fn*[][\u0019\u0015";
      gb[19] = "\u0002Z8.Z\u0016UA2u&\u001f?\u0015 }\u001f\u0013FB;wD";
      gb[20] = "AUT1Nq\u0016HUV\u007f\u0017FHM'Ze\u0002JW5>-\u001bEW-Sq\u001aWQV\u0004s\u0014MO;Xr\u0006K4lBp\u001bQP7Wk\r.";
      gb[21] = "XX\"&/\u0012\u001cZ84K\u001ba\u0004?<(\u001b\fX>..`";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ib[var4], false, qb.class.getClassLoader());
            gb[var4] = var5;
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
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(669745606256309L, 0L);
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
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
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
            gb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(669745606256309L, 0L);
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
                  gb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(669745606256309L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'g' && var8 != 241 && var8 != 181 && var8 != 'a') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 246) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
