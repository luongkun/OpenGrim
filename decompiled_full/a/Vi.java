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
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class Vi extends Vb {
   final Iu this$0;
   private static final long a = odd.iI(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[39];
   private static final String[] f = new String[39];

   private Vi(Iu var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   protected boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Vi.a J
      // 003: ldc2_w 69723061091069
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 18598790134914
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 33804648000753
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 22201389274656
      // 01a: lxor
      // 01b: lstore 7
      // 01d: dup2
      // 01e: ldc2_w 721440366286
      // 021: lxor
      // 022: lstore 9
      // 024: pop2
      // 025: ldc2_w 4969588981174157366
      // 028: lload 1
      // 029: invokedynamic ÿ (JJ)I bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: aload 0
      // 02f: getfield a/Vi.this$0 La/Iu;
      // 032: ldc2_w 4968763736267665288
      // 035: lload 1
      // 036: invokedynamic k (Ljava/lang/Object;JJ)La/Le; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: astore 12
      // 03d: istore 11
      // 03f: aload 0
      // 040: getfield a/Vi.this$0 La/Iu;
      // 043: ldc2_w 4969998916122538104
      // 046: lload 1
      // 047: invokedynamic k (Ljava/lang/Object;JJ)La/Le; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: astore 13
      // 04e: iload 11
      // 050: aload 0
      // 051: getfield a/Vi.this$0 La/Iu;
      // 054: ldc2_w 4969562063377128226
      // 057: lload 1
      // 058: invokedynamic k (Ljava/lang/Object;JJ)La/Le; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: astore 14
      // 05f: aload 0
      // 060: getfield a/Vi.this$0 La/Iu;
      // 063: ldc2_w 4969490693140260007
      // 066: lload 1
      // 067: invokedynamic k (Ljava/lang/Object;JJ)La/Le; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: astore 15
      // 06e: aload 0
      // 06f: getfield a/Vi.this$0 La/Iu;
      // 072: ldc2_w 4968917003318531703
      // 075: lload 1
      // 076: invokedynamic k (Ljava/lang/Object;JJ)La/Le; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: astore 16
      // 07d: ifne 134
      // 080: aload 0
      // 081: getfield a/Vi.this$0 La/Iu;
      // 084: ldc2_w 4970087756998300956
      // 087: lload 1
      // 088: invokedynamic ª (Ljava/lang/Object;JJ)La/f; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ifnull 10b
      // 090: goto 09d
      // 093: ldc2_w 4970054442683152061
      // 096: lload 1
      // 097: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 12
      // 09f: iload 11
      // 0a1: ifne 0c3
      // 0a4: goto 0b1
      // 0a7: ldc2_w 4970054442683152061
      // 0aa: lload 1
      // 0ab: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: ifnull 10b
      // 0b4: goto 0c1
      // 0b7: ldc2_w 4970054442683152061
      // 0ba: lload 1
      // 0bb: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: aload 13
      // 0c3: iload 11
      // 0c5: ifne 0da
      // 0c8: ifnull 10b
      // 0cb: goto 0d8
      // 0ce: ldc2_w 4970054442683152061
      // 0d1: lload 1
      // 0d2: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 14
      // 0da: iload 11
      // 0dc: ifne 0f1
      // 0df: ifnull 10b
      // 0e2: goto 0ef
      // 0e5: ldc2_w 4970054442683152061
      // 0e8: lload 1
      // 0e9: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: aload 15
      // 0f1: iload 11
      // 0f3: ifne 108
      // 0f6: ifnull 10b
      // 0f9: goto 106
      // 0fc: ldc2_w 4970054442683152061
      // 0ff: lload 1
      // 100: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 16
      // 108: ifnonnull 136
      // 10b: aload 0
      // 10c: getfield a/Vi.this$0 La/Iu;
      // 10f: lload 5
      // 111: bipush 1
      // 112: anewarray 86
      // 115: dup_x2
      // 116: dup_x2
      // 117: pop
      // 118: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11b: bipush 0
      // 11c: swap
      // 11d: aastore
      // 11e: ldc2_w 4968734876761200694
      // 121: lload 1
      // 122: invokedynamic ª (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: goto 134
      // 12a: ldc2_w 4970054442683152061
      // 12d: lload 1
      // 12e: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: bipush 0
      // 135: ireturn
      // 136: aload 0
      // 137: getfield a/Vi.this$0 La/Iu;
      // 13a: lload 7
      // 13c: bipush 1
      // 13d: anewarray 86
      // 140: dup_x2
      // 141: dup_x2
      // 142: pop
      // 143: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 146: bipush 0
      // 147: swap
      // 148: aastore
      // 149: ldc2_w 4969695740408917261
      // 14c: lload 1
      // 14d: invokedynamic ª (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: istore 17
      // 154: aload 0
      // 155: getfield a/Vi.this$0 La/Iu;
      // 158: ldc2_w 4969283798522017099
      // 15b: lload 1
      // 15c: invokedynamic k (Ljava/lang/Object;JJ)Z bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: iload 11
      // 163: ifne 178
      // 166: ifeq 191
      // 169: goto 176
      // 16c: ldc2_w 4970054442683152061
      // 16f: lload 1
      // 170: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: athrow
      // 176: iload 17
      // 178: iload 11
      // 17a: ifne 18e
      // 17d: ifeq 191
      // 180: goto 18d
      // 183: ldc2_w 4970054442683152061
      // 186: lload 1
      // 187: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: bipush 1
      // 18e: goto 192
      // 191: bipush 0
      // 192: istore 18
      // 194: aload 13
      // 196: iload 18
      // 198: ifeq 1a9
      // 19b: fconst_1
      // 19c: goto 1aa
      // 19f: ldc2_w 4970054442683152061
      // 1a2: lload 1
      // 1a3: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: fconst_0
      // 1aa: ldc2_w 4969310178039992402
      // 1ad: lload 1
      // 1ae: invokedynamic U (JJ)La/vQ; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: ldc2_w 4969172975672064041
      // 1b6: lload 1
      // 1b7: invokedynamic ª (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: aload 0
      // 1bd: getfield a/Vi.this$0 La/Iu;
      // 1c0: lload 3
      // 1c1: iload 18
      // 1c3: bipush 2
      // 1c4: anewarray 86
      // 1c7: dup_x1
      // 1c8: swap
      // 1c9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1cc: bipush 1
      // 1cd: swap
      // 1ce: aastore
      // 1cf: dup_x2
      // 1d0: dup_x2
      // 1d1: pop
      // 1d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d5: bipush 0
      // 1d6: swap
      // 1d7: aastore
      // 1d8: ldc2_w 4970218290445421532
      // 1db: lload 1
      // 1dc: invokedynamic ª (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: aload 0
      // 1e2: getfield a/Vi.this$0 La/Iu;
      // 1e5: aload 12
      // 1e7: ldc2_w 4969766704295098345
      // 1ea: lload 1
      // 1eb: invokedynamic ª (Ljava/lang/Object;JJ)F bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: ldc2_w 4970177296315399465
      // 1f3: lload 1
      // 1f4: invokedynamic Ø (Ljava/lang/Object;FJJ)V bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: aload 0
      // 1fa: getfield a/Vi.this$0 La/Iu;
      // 1fd: aload 13
      // 1ff: ldc2_w 4969766704295098345
      // 202: lload 1
      // 203: invokedynamic ª (Ljava/lang/Object;JJ)F bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: ldc2_w 4969823331693513042
      // 20b: lload 1
      // 20c: invokedynamic Ø (Ljava/lang/Object;FJJ)V bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: aload 0
      // 212: getfield a/Vi.this$0 La/Iu;
      // 215: aload 14
      // 217: ldc2_w 4969766704295098345
      // 21a: lload 1
      // 21b: invokedynamic ª (Ljava/lang/Object;JJ)F bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ldc2_w 4968604716359483836
      // 223: lload 1
      // 224: invokedynamic Ø (Ljava/lang/Object;FJJ)V bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: aload 0
      // 22a: getfield a/Vi.this$0 La/Iu;
      // 22d: aload 15
      // 22f: ldc2_w 4969766704295098345
      // 232: lload 1
      // 233: invokedynamic ª (Ljava/lang/Object;JJ)F bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: ldc2_w 4969399423792758037
      // 23b: lload 1
      // 23c: invokedynamic Ø (Ljava/lang/Object;FJJ)V bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: aload 0
      // 242: getfield a/Vi.this$0 La/Iu;
      // 245: aload 16
      // 247: ldc2_w 4969766704295098345
      // 24a: lload 1
      // 24b: invokedynamic ª (Ljava/lang/Object;JJ)F bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: ldc2_w 4968856257251214971
      // 253: lload 1
      // 254: invokedynamic Ø (Ljava/lang/Object;FJJ)V bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: aload 0
      // 25a: getfield a/Vi.this$0 La/Iu;
      // 25d: lload 9
      // 25f: bipush 1
      // 260: anewarray 86
      // 263: dup_x2
      // 264: dup_x2
      // 265: pop
      // 266: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 269: bipush 0
      // 26a: swap
      // 26b: aastore
      // 26c: ldc2_w 4969104909024426122
      // 26f: lload 1
      // 270: invokedynamic ª (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: aload 12
      // 277: ldc2_w 4969052327524124266
      // 27a: lload 1
      // 27b: invokedynamic ª (Ljava/lang/Object;JJ)Z bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: iload 11
      // 282: ifne 430
      // 285: ifne 42f
      // 288: goto 295
      // 28b: ldc2_w 4970054442683152061
      // 28e: lload 1
      // 28f: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: athrow
      // 295: aload 13
      // 297: ldc2_w 4969052327524124266
      // 29a: lload 1
      // 29b: invokedynamic ª (Ljava/lang/Object;JJ)Z bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: iload 11
      // 2a2: ifne 430
      // 2a5: goto 2b2
      // 2a8: ldc2_w 4970054442683152061
      // 2ab: lload 1
      // 2ac: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: athrow
      // 2b2: ifne 42f
      // 2b5: goto 2c2
      // 2b8: ldc2_w 4970054442683152061
      // 2bb: lload 1
      // 2bc: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: athrow
      // 2c2: aload 14
      // 2c4: ldc2_w 4969052327524124266
      // 2c7: lload 1
      // 2c8: invokedynamic ª (Ljava/lang/Object;JJ)Z bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: dup
      // 2ce: istore 19
      // 2d0: iload 11
      // 2d2: ifne 319
      // 2d5: ifne 2fc
      // 2d8: goto 2e5
      // 2db: ldc2_w 4970054442683152061
      // 2de: lload 1
      // 2df: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: athrow
      // 2e5: iload 19
      // 2e7: sipush 1632
      // 2ea: ldc2_w 8364096016614760145
      // 2ed: lload 1
      // 2ee: lxor
      // 2ef: invokedynamic k (IJ)I bsm=a/Vi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: ixor
      // 2f5: istore 20
      // 2f7: iload 11
      // 2f9: ifeq 435
      // 2fc: iload 19
      // 2fe: sipush 27704
      // 301: ldc2_w 6392390386718766223
      // 304: lload 1
      // 305: lxor
      // 306: invokedynamic k (IJ)I bsm=a/Vi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: ixor
      // 30c: goto 319
      // 30f: ldc2_w 4970054442683152061
      // 312: lload 1
      // 313: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: athrow
      // 319: istore 20
      // 31b: iload 11
      // 31d: ifeq 435
      // 320: aload 15
      // 322: ldc2_w 4969052327524124266
      // 325: lload 1
      // 326: invokedynamic ª (Ljava/lang/Object;JJ)Z bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: iload 11
      // 32d: ifne 430
      // 330: goto 33d
      // 333: ldc2_w 4970054442683152061
      // 336: lload 1
      // 337: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: athrow
      // 33d: ifne 42f
      // 340: goto 34d
      // 343: ldc2_w 4970054442683152061
      // 346: lload 1
      // 347: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34c: athrow
      // 34d: aload 16
      // 34f: ldc2_w 4969052327524124266
      // 352: lload 1
      // 353: invokedynamic ª (Ljava/lang/Object;JJ)Z bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: dup
      // 359: iload 11
      // 35b: ifne 3a3
      // 35e: goto 36b
      // 361: ldc2_w 4970054442683152061
      // 364: lload 1
      // 365: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: athrow
      // 36b: istore 19
      // 36d: ifne 387
      // 370: iload 19
      // 372: sipush 31886
      // 375: ldc2_w 1376514422168773693
      // 378: lload 1
      // 379: lxor
      // 37a: invokedynamic k (IJ)I bsm=a/Vi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: ixor
      // 380: istore 20
      // 382: iload 11
      // 384: ifeq 435
      // 387: iload 19
      // 389: sipush 24935
      // 38c: ldc2_w 7739711434203822551
      // 38f: lload 1
      // 390: lxor
      // 391: invokedynamic k (IJ)I bsm=a/Vi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: goto 3a3
      // 399: ldc2_w 4970054442683152061
      // 39c: lload 1
      // 39d: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a2: athrow
      // 3a3: ixor
      // 3a4: istore 20
      // 3a6: iload 11
      // 3a8: ifeq 435
      // 3ab: aload 0
      // 3ac: getfield a/Vi.this$0 La/Iu;
      // 3af: ldc2_w 4969283798522017099
      // 3b2: lload 1
      // 3b3: invokedynamic k (Ljava/lang/Object;JJ)Z bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: iload 11
      // 3ba: ifne 3f1
      // 3bd: goto 3ca
      // 3c0: ldc2_w 4970054442683152061
      // 3c3: lload 1
      // 3c4: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: athrow
      // 3ca: ifeq 433
      // 3cd: goto 3da
      // 3d0: ldc2_w 4970054442683152061
      // 3d3: lload 1
      // 3d4: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d9: athrow
      // 3da: iload 17
      // 3dc: iload 11
      // 3de: ifne 428
      // 3e1: goto 3ee
      // 3e4: ldc2_w 4970054442683152061
      // 3e7: lload 1
      // 3e8: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ed: athrow
      // 3ee: dup
      // 3ef: istore 19
      // 3f1: ifne 40b
      // 3f4: iload 19
      // 3f6: sipush 4036
      // 3f9: ldc2_w 8968941236413765494
      // 3fc: lload 1
      // 3fd: lxor
      // 3fe: invokedynamic k (IJ)I bsm=a/Vi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: ixor
      // 404: istore 20
      // 406: iload 11
      // 408: ifeq 435
      // 40b: iload 19
      // 40d: sipush 22509
      // 410: ldc2_w 4258526675751456603
      // 413: lload 1
      // 414: lxor
      // 415: invokedynamic k (IJ)I bsm=a/Vi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41a: ixor
      // 41b: goto 428
      // 41e: ldc2_w 4970054442683152061
      // 421: lload 1
      // 422: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vi.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 427: athrow
      // 428: istore 20
      // 42a: iload 11
      // 42c: ifeq 435
      // 42f: bipush 1
      // 430: goto 434
      // 433: bipush 0
      // 434: ireturn
      // 435: iload 20
      // 437: iload 19
      // 439: ixor
      // 43a: sipush 24935
      // 43d: ldc2_w 7739711434203822551
      // 440: lload 1
      // 441: lxor
      // 442: invokedynamic k (IJ)I bsm=a/Vi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 447: ixor
      // 448: tableswitch 40 0 5 -25 -25 -21 -157 -25 -296
      // 470: aconst_null
      // 471: athrow
      // try (57 -> 64): 65 a/Pl
      // try (58 -> 72): 73 a/Pl
      // try (69 -> 78): 79 a/Pl
      // try (84 -> 87): 88 a/Pl
      // try (93 -> 96): 97 a/Pl
      // try (102 -> 105): 106 a/Pl
      // try (111 -> 127): 128 a/Pl
      // try (150 -> 158): 159 a/Pl
      // try (164 -> 167): 168 a/Pl
      // try (176 -> 181): 181 a/Pl
      // try (186 -> 281): 282 a/Pl
      // try (280 -> 292): 293 a/Pl
      // try (286 -> 298): 299 a/Pl
      // try (309 -> 312): 313 a/Pl
      // try (325 -> 334): 335 a/Pl
      // try (340 -> 348): 349 a/Pl
      // try (342 -> 354): 355 a/Pl
      // try (353 -> 366): 367 a/Pl
      // try (381 -> 389): 390 a/Pl
      // try (396 -> 405): 406 a/Pl
      // try (398 -> 411): 412 a/Pl
      // try (410 -> 419): 420 a/Pl
      // try (435 -> 444): 445 a/Pl
   }

   static {
      b();
      long var0 = a ^ 12268606550526L;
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
      String var6 = "¤]Ë\u0011ì/9ßuX©bÖ×»ÂÁAð&\u000fx\u0016øcV¡Ø{\u0091ë\u0010";
      int var7 = "¤]Ë\u0011ì/9ßuX©bÖ×»ÂÁAð&\u000fx\u0016øcV¡Ø{\u0091ë\u0010".length();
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

                  var6 = "\u0090Õ^*mQ\u008d(PTÎM\u0097ºv\u0019";
                  var7 = "\u0090Õ^*mQ\u008d(PTÎM\u0097ºv\u0019".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23618;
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
         throw new RuntimeException("a/Vi", var15);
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
         throw new RuntimeException("a/Vi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 10;
         case 1 -> 8;
         case 2 -> 53;
         case 3 -> 19;
         case 4 -> 20;
         case 5 -> 50;
         case 6 -> 4;
         case 7 -> 39;
         case 8 -> 28;
         case 9 -> 14;
         case 10 -> 13;
         case 11 -> 33;
         case 12 -> 42;
         case 13 -> 34;
         case 14 -> 5;
         case 15 -> 49;
         case 16 -> 45;
         case 17 -> 22;
         case 18 -> 26;
         case 19 -> 44;
         case 20 -> 38;
         case 21 -> 56;
         case 22 -> 17;
         case 23 -> 55;
         case 24 -> 62;
         case 25 -> 59;
         case 26 -> 16;
         case 27 -> 40;
         case 28 -> 30;
         case 29 -> 29;
         case 30 -> 6;
         case 31 -> 0;
         case 32 -> 58;
         case 33 -> 47;
         case 34 -> 3;
         case 35 -> 36;
         case 36 -> 63;
         case 37 -> 23;
         case 38 -> 31;
         case 39 -> 41;
         case 40 -> 18;
         case 41 -> 46;
         case 42 -> 24;
         case 43 -> 43;
         case 44 -> 27;
         case 45 -> 57;
         case 46 -> 11;
         case 47 -> 52;
         case 48 -> 61;
         case 49 -> 37;
         case 50 -> 48;
         case 51 -> 15;
         case 52 -> 21;
         case 53 -> 9;
         case 54 -> 7;
         case 55 -> 35;
         case 56 -> 1;
         case 57 -> 51;
         case 58 -> 60;
         case 59 -> 25;
         case 60 -> 32;
         case 61 -> 2;
         case 62 -> 12;
         default -> 54;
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

   private static void b() {
      e[0] = "[\u0002dd";
      e[1] = ",Q\u000b\u0010";
      e[2] = ".\u000f\u0002\u0016@s[/\t\u0019Q<:!\u0002\u0012UfN";
      e[3] = void.class;
      f[3] = "java/lang/Void";
      e[4] = boolean.class;
      f[4] = "java/lang/Boolean";
      e[5] = "|B\u0016\u0003\u000f]\tb\u001d\f\u001e\u0012hl\u0016\u0007\u001aH\u001c";
      e[6] = float.class;
      f[6] = "java/lang/Float";
      e[7] = "\rGMH\u000fSxgFG\u001e\u001c\u0019iML\u001aFm";
      e[8] = "_\u000fE\u0014";
      e[9] = int.class;
      f[9] = "java/lang/Integer";
      e[10] = "1X|";
      e[11] = "+1\u001bq";
      e[12] = "\u001b\u001c\u0005";
      e[13] = " W@\u0011";
      e[14] = "2\u0005j[";
      e[15] = "p3T|e#\u0005\u0013_stld\u001dTxp6\u0010";
      e[16] = "6j\u0005?a\t=e\u0014p\u0000\u00076n\u0010*";
      e[17] = "R-uT$\u0018_l7dL\u0014;k6\u0007e\fVup\u0016";
      e[18] = "F Fq\u000f/Ka\u0004AnJFxC\u007fK-T!E~7p\u0010&CxL5Vc@A";
      e[19] = "E\u0011A\b+\r[WPq\u0019`\u0005\u0014P\n>\u001d^\u0017M\u001cZ";
      e[20] = "\n<FI\u0001R\u0007}\u0004yh7\ndCGEP\u0018=EF9\r\\:C@BH\u001a\u007f@y";
      e[21] = "&>\u0012I: +\u007fPyR{O>KA2,.~\u0013\u0003g";
      e[22] = "D>-@^\u001eI\u007fop6\u0015->tHV\u0012L~,\n\u0003";
      e[23] = "[1FFe\u0015Vp\u0004v\r)2w\u0005\u0015$\u0001_iC\u0004";
      e[24] = "&p\u0015\u001c=L+1W,UJO6VO|X\"(\u0010^";
      e[25] = "\u0005\u001f<18s\b^~\u0001PIlY\u007fbyg\u0001G9s";
      e[26] = "Bk|\u001f\u001a>O*>/}[B3y\u0011^<Pj\u007f\u0010\"aV%<K_:U8*/";
      e[27] = "\u0006p$G?c\u0005~?D[e;2;G7|Qp0Ya\u0019";
      e[28] = "\u00073b<\u001eh\nr \fvmn5$~]i\u0013n'cK";
      e[29] = "R@{~%^L\u0006j\u0007/3\u0014Z 7=RT\u0002bbT\f\u0013Z!;>R\u0016_~\u0007n\f\u0012\u0006!|+JW\u0005\u0018";
      e[30] = "\u000bH.QQ?\u0006\tla9'bHwYY3\u0003\b/\u001b\f";
      e[31] = "\u001b\b\u000bS9n\u0016IIcQHr\u0004\u0001\u0019}i\u001fIO\u0018y";
      e[32] = "zI801&w\bz\u0000pC#\u0010<|n?u\u00188b\t";
      e[33] = "\u0006i@@KyPy\u0000P$u77O\\GyG8O\u0011^\u001c\u0006tLNAl\tt\u0001W$";
      e[34] = "(3\u0017&#O%rU\u0016A*(k\u0012(gM:2\u0014)\u001b\u0010~5\u0012/`U8p\u0011\u0016";
      e[35] = "=`L\u0002pH0!\u000e2\u0018\u0012T`\u0015\nxD5 MH-";
      e[36] = "Pj!DOj]+ct'R9jxLGfX* \u000e\u0012";
      e[37] = "eK#$9\u0017{\r2]\u0004z#Qxm!\u001bc\t:8H";
      e[38] = "l3Kj\u001f\"ar\tZw7\u0005u\b9^6hkN(";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, Vi.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(1142916044845432L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1142916044845432L, 0L);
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
            var23 = f(1142916044845432L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'k' && var8 != 216 && var8 != 'U' && var8 != 206) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 170) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 255) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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
         throw new RuntimeException("a/Vi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
