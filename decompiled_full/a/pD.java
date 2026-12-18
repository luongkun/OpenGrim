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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.UnaryOperator;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public sealed interface pD permits N, CPb, DT, RO, C3, ny {
   long c = odd.CR(MethodHandles.lookup().lookupClass());
   long[] d;
   ConcurrentMap f;
   Map g = new HashMap(13);
   Object[] n = new Object[100];
   String[] o = new String[100];

   m properties();

   default pD c(double var1) {
      long var3 = c ^ 491385701062L;
      long var5 = var3 ^ 75154274853155L;
      double var10001 = c<"ó">(c<"ó">(this, 3312932375204485613L, var3), 3313930125440313626L, var3) * var1;
      Object[] var10004 = new Object[]{null, var5};
      var10004[0] = var10001;
      return c<"ó">(this, var10004, 3314071051200623328L, var3);
   }

   default pD B(double var1) {
      long var3 = c ^ 57615235771142L;
      long var5 = var3 ^ 73944914142422L;
      long var7 = var3 ^ 123483676510435L;
      pD var10000 = c<"ó">(this, (UnaryOperator)var2 -> {
         var5 = c ^ var5;
         return c<"ó">(var2, 255.0, 5748641340729224199L, var5);
      }, -8918002432541256026L, var3);
      double var10001 = var1 / 255.0;
      Object[] var10004 = new Object[]{null, var7};
      var10004[0] = var10001;
      return c<"ó">(var10000, var10004, -8917753867718862048L, var3);
   }

   default pD x(pD param1, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/pD.c J
      // 003: ldc2_w 64996040255784
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 135273000020694
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 55537451078777
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 95679445588793
      // 01d: lxor
      // 01e: lstore 10
      // 020: dup2
      // 021: ldc2_w 122991239859102
      // 024: lxor
      // 025: lstore 12
      // 027: dup2
      // 028: ldc2_w 16502619505817
      // 02b: lxor
      // 02c: lstore 14
      // 02e: dup2
      // 02f: ldc2_w 57890499734873
      // 032: lxor
      // 033: lstore 16
      // 035: pop2
      // 036: ldc2_w -4174108574485627004
      // 039: lload 4
      // 03b: invokedynamic ý (JJ)[Ljava/lang/String; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: dload 2
      // 041: dconst_0
      // 042: dconst_1
      // 043: invokestatic java/lang/Math.clamp (DDD)D
      // 046: dstore 19
      // 048: astore 18
      // 04a: dload 19
      // 04c: aload 18
      // 04e: ifnonnull 073
      // 051: dconst_0
      // 052: dcmpl
      // 053: ifne 071
      // 056: goto 064
      // 059: ldc2_w -4173439298747925509
      // 05c: lload 4
      // 05e: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: aload 0
      // 065: areturn
      // 066: ldc2_w -4173439298747925509
      // 069: lload 4
      // 06b: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: dload 19
      // 073: dconst_1
      // 074: dcmpl
      // 075: ifne 085
      // 078: aload 1
      // 079: areturn
      // 07a: ldc2_w -4173439298747925509
      // 07d: lload 4
      // 07f: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: aload 0
      // 086: dup
      // 087: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 08a: pop
      // 08b: astore 21
      // 08d: bipush 0
      // 08e: istore 22
      // 090: aload 21
      // 092: iload 22
      // 094: invokedynamic typeSwitch (La/pD;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/sz, a/MU, a/Bc, a/sz, a/MU, a/sz, a/Bc ]
      // 099: tableswitch 1463 0 6 43 243 577 1035 1139 1243 1353
      // 0c4: aload 21
      // 0c6: checkcast a/sz
      // 0c9: astore 23
      // 0cb: aload 18
      // 0cd: ifnonnull 0f3
      // 0d0: aload 1
      // 0d1: instanceof a/sz
      // 0d4: ifeq 0f0
      // 0d7: goto 0e5
      // 0da: ldc2_w -4173439298747925509
      // 0dd: lload 4
      // 0df: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: aload 1
      // 0e6: checkcast a/sz
      // 0e9: astore 24
      // 0eb: aload 18
      // 0ed: ifnull 0f6
      // 0f0: bipush 1
      // 0f1: istore 22
      // 0f3: goto 090
      // 0f6: new a/Wi
      // 0f9: dup
      // 0fa: aload 0
      // 0fb: ldc2_w -4172623407913979389
      // 0fe: lload 4
      // 100: invokedynamic ó (Ljava/lang/Object;JJ)La/m; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: lload 6
      // 107: dup2_x1
      // 108: pop2
      // 109: aload 1
      // 10a: ldc2_w -4172623407913979389
      // 10d: lload 4
      // 10f: invokedynamic ó (Ljava/lang/Object;JJ)La/m; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: dload 19
      // 116: bipush 4
      // 117: anewarray 4
      // 11a: dup_x2
      // 11b: dup_x2
      // 11c: pop
      // 11d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 120: bipush 3
      // 121: swap
      // 122: aastore
      // 123: dup_x1
      // 124: swap
      // 125: bipush 2
      // 126: swap
      // 127: aastore
      // 128: dup_x1
      // 129: swap
      // 12a: bipush 1
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x2
      // 12e: dup_x2
      // 12f: pop
      // 130: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 133: bipush 0
      // 134: swap
      // 135: aastore
      // 136: ldc2_w -4174380201855782765
      // 139: lload 4
      // 13b: invokedynamic ý (Ljava/lang/Object;JJ)La/m; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: aload 23
      // 142: ldc2_w -4176627299776589474
      // 145: lload 4
      // 147: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: lload 12
      // 14e: dup2_x1
      // 14f: pop2
      // 150: aload 24
      // 152: ldc2_w -4176627299776589474
      // 155: lload 4
      // 157: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: dload 19
      // 15e: bipush 4
      // 15f: anewarray 4
      // 162: dup_x2
      // 163: dup_x2
      // 164: pop
      // 165: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 168: bipush 3
      // 169: swap
      // 16a: aastore
      // 16b: dup_x1
      // 16c: swap
      // 16d: bipush 2
      // 16e: swap
      // 16f: aastore
      // 170: dup_x1
      // 171: swap
      // 172: bipush 1
      // 173: swap
      // 174: aastore
      // 175: dup_x2
      // 176: dup_x2
      // 177: pop
      // 178: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17b: bipush 0
      // 17c: swap
      // 17d: aastore
      // 17e: ldc2_w -4176374203428260495
      // 181: lload 4
      // 183: invokedynamic ý (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: invokespecial a/Wi.<init> (La/m;La/od;)V
      // 18b: areturn
      // 18c: aload 21
      // 18e: checkcast a/MU
      // 191: astore 25
      // 193: aload 18
      // 195: ifnonnull 1bb
      // 198: aload 1
      // 199: instanceof a/MU
      // 19c: ifeq 1b8
      // 19f: goto 1ad
      // 1a2: ldc2_w -4173439298747925509
      // 1a5: lload 4
      // 1a7: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: athrow
      // 1ad: aload 1
      // 1ae: checkcast a/MU
      // 1b1: astore 26
      // 1b3: aload 18
      // 1b5: ifnull 1be
      // 1b8: bipush 2
      // 1b9: istore 22
      // 1bb: goto 090
      // 1be: aload 25
      // 1c0: aload 18
      // 1c2: ifnonnull 1fc
      // 1c5: ldc2_w -4176725809749831356
      // 1c8: lload 4
      // 1ca: invokedynamic ó (Ljava/lang/Object;JJ)La/dK; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: aload 26
      // 1d1: ldc2_w -4176725809749831356
      // 1d4: lload 4
      // 1d6: invokedynamic ó (Ljava/lang/Object;JJ)La/dK; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: if_acmpne 27f
      // 1de: goto 1ec
      // 1e1: ldc2_w -4173439298747925509
      // 1e4: lload 4
      // 1e6: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: athrow
      // 1ec: aload 25
      // 1ee: goto 1fc
      // 1f1: ldc2_w -4173439298747925509
      // 1f4: lload 4
      // 1f6: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: athrow
      // 1fc: ldc2_w -4176941918880987817
      // 1ff: lload 4
      // 201: invokedynamic ó (Ljava/lang/Object;JJ)La/Gz; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: aload 26
      // 208: ldc2_w -4176941918880987817
      // 20b: lload 4
      // 20d: invokedynamic ó (Ljava/lang/Object;JJ)La/Gz; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: ldc2_w -4170521941212934655
      // 215: lload 4
      // 217: invokedynamic ó (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: aload 18
      // 21e: ifnonnull 293
      // 221: ifeq 27f
      // 224: goto 232
      // 227: ldc2_w -4173439298747925509
      // 22a: lload 4
      // 22c: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: athrow
      // 232: aload 25
      // 234: aload 18
      // 236: ifnonnull 2d9
      // 239: goto 247
      // 23c: ldc2_w -4173439298747925509
      // 23f: lload 4
      // 241: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: athrow
      // 247: aload 26
      // 249: lload 14
      // 24b: dup2_x2
      // 24c: pop2
      // 24d: bipush 3
      // 24e: anewarray 4
      // 251: dup_x1
      // 252: swap
      // 253: bipush 2
      // 254: swap
      // 255: aastore
      // 256: dup_x1
      // 257: swap
      // 258: bipush 1
      // 259: swap
      // 25a: aastore
      // 25b: dup_x2
      // 25c: dup_x2
      // 25d: pop
      // 25e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 261: bipush 0
      // 262: swap
      // 263: aastore
      // 264: ldc2_w -4174464859092780719
      // 267: lload 4
      // 269: invokedynamic ý (Ljava/lang/Object;JJ)Z bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: ifne 2a7
      // 271: goto 27f
      // 274: ldc2_w -4173439298747925509
      // 277: lload 4
      // 279: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: athrow
      // 27f: dload 19
      // 281: ldc2_w 0.5
      // 284: dcmpg
      // 285: goto 293
      // 288: ldc2_w -4173439298747925509
      // 28b: lload 4
      // 28d: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: athrow
      // 293: ifge 2a5
      // 296: aload 0
      // 297: goto 2a6
      // 29a: ldc2_w -4173439298747925509
      // 29d: lload 4
      // 29f: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: athrow
      // 2a5: aload 1
      // 2a6: areturn
      // 2a7: aload 25
      // 2a9: aload 26
      // 2ab: lload 10
      // 2ad: dload 19
      // 2af: bipush 4
      // 2b0: anewarray 4
      // 2b3: dup_x2
      // 2b4: dup_x2
      // 2b5: pop
      // 2b6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2b9: bipush 3
      // 2ba: swap
      // 2bb: aastore
      // 2bc: dup_x2
      // 2bd: dup_x2
      // 2be: pop
      // 2bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c2: bipush 2
      // 2c3: swap
      // 2c4: aastore
      // 2c5: dup_x1
      // 2c6: swap
      // 2c7: bipush 1
      // 2c8: swap
      // 2c9: aastore
      // 2ca: dup_x1
      // 2cb: swap
      // 2cc: bipush 0
      // 2cd: swap
      // 2ce: aastore
      // 2cf: ldc2_w -4175892206940611454
      // 2d2: lload 4
      // 2d4: invokedynamic ý (Ljava/lang/Object;JJ)La/MU; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: areturn
      // 2da: aload 21
      // 2dc: checkcast a/Bc
      // 2df: astore 27
      // 2e1: aload 18
      // 2e3: ifnonnull 363
      // 2e6: aload 1
      // 2e7: instanceof a/Bc
      // 2ea: ifeq 360
      // 2ed: goto 2fb
      // 2f0: ldc2_w -4173439298747925509
      // 2f3: lload 4
      // 2f5: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: athrow
      // 2fb: aload 1
      // 2fc: checkcast a/Bc
      // 2ff: astore 28
      // 301: aload 28
      // 303: ldc2_w -4175520884934949821
      // 306: lload 4
      // 308: invokedynamic ó (Ljava/lang/Object;JJ)La/m; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: astore 34
      // 30f: aload 34
      // 311: astore 29
      // 313: aload 28
      // 315: ldc2_w -4173605144089942417
      // 318: lload 4
      // 31a: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31f: astore 34
      // 321: aload 34
      // 323: astore 30
      // 325: aload 28
      // 327: ldc2_w -4172880237750883600
      // 32a: lload 4
      // 32c: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: astore 34
      // 333: aload 34
      // 335: astore 31
      // 337: aload 28
      // 339: ldc2_w -4173148627559639737
      // 33c: lload 4
      // 33e: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: astore 34
      // 345: aload 34
      // 347: astore 32
      // 349: aload 28
      // 34b: ldc2_w -4176591888190396336
      // 34e: lload 4
      // 350: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 355: astore 34
      // 357: aload 18
      // 359: aload 34
      // 35b: astore 33
      // 35d: ifnull 366
      // 360: bipush 3
      // 361: istore 22
      // 363: goto 090
      // 366: new a/Bc
      // 369: dup
      // 36a: aload 27
      // 36c: ldc2_w -4175520884934949821
      // 36f: lload 4
      // 371: invokedynamic ó (Ljava/lang/Object;JJ)La/m; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 376: lload 6
      // 378: dup2_x1
      // 379: pop2
      // 37a: aload 29
      // 37c: dload 19
      // 37e: bipush 4
      // 37f: anewarray 4
      // 382: dup_x2
      // 383: dup_x2
      // 384: pop
      // 385: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 388: bipush 3
      // 389: swap
      // 38a: aastore
      // 38b: dup_x1
      // 38c: swap
      // 38d: bipush 2
      // 38e: swap
      // 38f: aastore
      // 390: dup_x1
      // 391: swap
      // 392: bipush 1
      // 393: swap
      // 394: aastore
      // 395: dup_x2
      // 396: dup_x2
      // 397: pop
      // 398: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39b: bipush 0
      // 39c: swap
      // 39d: aastore
      // 39e: ldc2_w -4174380201855782765
      // 3a1: lload 4
      // 3a3: invokedynamic ý (Ljava/lang/Object;JJ)La/m; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a8: aload 27
      // 3aa: ldc2_w -4173605144089942417
      // 3ad: lload 4
      // 3af: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b4: lload 12
      // 3b6: dup2_x1
      // 3b7: pop2
      // 3b8: aload 30
      // 3ba: dload 19
      // 3bc: bipush 4
      // 3bd: anewarray 4
      // 3c0: dup_x2
      // 3c1: dup_x2
      // 3c2: pop
      // 3c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3c6: bipush 3
      // 3c7: swap
      // 3c8: aastore
      // 3c9: dup_x1
      // 3ca: swap
      // 3cb: bipush 2
      // 3cc: swap
      // 3cd: aastore
      // 3ce: dup_x1
      // 3cf: swap
      // 3d0: bipush 1
      // 3d1: swap
      // 3d2: aastore
      // 3d3: dup_x2
      // 3d4: dup_x2
      // 3d5: pop
      // 3d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d9: bipush 0
      // 3da: swap
      // 3db: aastore
      // 3dc: ldc2_w -4176374203428260495
      // 3df: lload 4
      // 3e1: invokedynamic ý (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: aload 27
      // 3e8: ldc2_w -4172880237750883600
      // 3eb: lload 4
      // 3ed: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f2: lload 12
      // 3f4: dup2_x1
      // 3f5: pop2
      // 3f6: aload 31
      // 3f8: dload 19
      // 3fa: bipush 4
      // 3fb: anewarray 4
      // 3fe: dup_x2
      // 3ff: dup_x2
      // 400: pop
      // 401: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 404: bipush 3
      // 405: swap
      // 406: aastore
      // 407: dup_x1
      // 408: swap
      // 409: bipush 2
      // 40a: swap
      // 40b: aastore
      // 40c: dup_x1
      // 40d: swap
      // 40e: bipush 1
      // 40f: swap
      // 410: aastore
      // 411: dup_x2
      // 412: dup_x2
      // 413: pop
      // 414: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 417: bipush 0
      // 418: swap
      // 419: aastore
      // 41a: ldc2_w -4176374203428260495
      // 41d: lload 4
      // 41f: invokedynamic ý (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: aload 27
      // 426: ldc2_w -4173148627559639737
      // 429: lload 4
      // 42b: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: lload 12
      // 432: dup2_x1
      // 433: pop2
      // 434: aload 32
      // 436: dload 19
      // 438: bipush 4
      // 439: anewarray 4
      // 43c: dup_x2
      // 43d: dup_x2
      // 43e: pop
      // 43f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 442: bipush 3
      // 443: swap
      // 444: aastore
      // 445: dup_x1
      // 446: swap
      // 447: bipush 2
      // 448: swap
      // 449: aastore
      // 44a: dup_x1
      // 44b: swap
      // 44c: bipush 1
      // 44d: swap
      // 44e: aastore
      // 44f: dup_x2
      // 450: dup_x2
      // 451: pop
      // 452: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 455: bipush 0
      // 456: swap
      // 457: aastore
      // 458: ldc2_w -4176374203428260495
      // 45b: lload 4
      // 45d: invokedynamic ý (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: aload 27
      // 464: ldc2_w -4176591888190396336
      // 467: lload 4
      // 469: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46e: lload 12
      // 470: dup2_x1
      // 471: pop2
      // 472: aload 33
      // 474: dload 19
      // 476: bipush 4
      // 477: anewarray 4
      // 47a: dup_x2
      // 47b: dup_x2
      // 47c: pop
      // 47d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 480: bipush 3
      // 481: swap
      // 482: aastore
      // 483: dup_x1
      // 484: swap
      // 485: bipush 2
      // 486: swap
      // 487: aastore
      // 488: dup_x1
      // 489: swap
      // 48a: bipush 1
      // 48b: swap
      // 48c: aastore
      // 48d: dup_x2
      // 48e: dup_x2
      // 48f: pop
      // 490: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 493: bipush 0
      // 494: swap
      // 495: aastore
      // 496: ldc2_w -4176374203428260495
      // 499: lload 4
      // 49b: invokedynamic ý (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a0: invokespecial a/Bc.<init> (La/m;La/od;La/od;La/od;La/od;)V
      // 4a3: areturn
      // 4a4: aload 21
      // 4a6: checkcast a/sz
      // 4a9: astore 34
      // 4ab: aload 18
      // 4ad: ifnonnull 4d3
      // 4b0: aload 1
      // 4b1: instanceof a/MU
      // 4b4: ifeq 4d0
      // 4b7: goto 4c5
      // 4ba: ldc2_w -4173439298747925509
      // 4bd: lload 4
      // 4bf: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c4: athrow
      // 4c5: aload 1
      // 4c6: checkcast a/MU
      // 4c9: astore 35
      // 4cb: aload 18
      // 4cd: ifnull 4d6
      // 4d0: bipush 4
      // 4d1: istore 22
      // 4d3: goto 090
      // 4d6: aload 34
      // 4d8: aload 35
      // 4da: lload 16
      // 4dc: bipush 3
      // 4dd: anewarray 4
      // 4e0: dup_x2
      // 4e1: dup_x2
      // 4e2: pop
      // 4e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e6: bipush 2
      // 4e7: swap
      // 4e8: aastore
      // 4e9: dup_x1
      // 4ea: swap
      // 4eb: bipush 1
      // 4ec: swap
      // 4ed: aastore
      // 4ee: dup_x1
      // 4ef: swap
      // 4f0: bipush 0
      // 4f1: swap
      // 4f2: aastore
      // 4f3: ldc2_w -4175611688742357206
      // 4f6: lload 4
      // 4f8: invokedynamic ý (Ljava/lang/Object;JJ)La/MU; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fd: aload 35
      // 4ff: dload 19
      // 501: ldc2_w -4173135217844454027
      // 504: lload 4
      // 506: invokedynamic ó (Ljava/lang/Object;Ljava/lang/Object;DJJ)La/pD; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50b: areturn
      // 50c: aload 21
      // 50e: checkcast a/MU
      // 511: astore 36
      // 513: aload 18
      // 515: ifnonnull 53b
      // 518: aload 1
      // 519: instanceof a/sz
      // 51c: ifeq 538
      // 51f: goto 52d
      // 522: ldc2_w -4173439298747925509
      // 525: lload 4
      // 527: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52c: athrow
      // 52d: aload 1
      // 52e: checkcast a/sz
      // 531: astore 37
      // 533: aload 18
      // 535: ifnull 53e
      // 538: bipush 5
      // 539: istore 22
      // 53b: goto 090
      // 53e: aload 36
      // 540: aload 37
      // 542: aload 36
      // 544: lload 16
      // 546: bipush 3
      // 547: anewarray 4
      // 54a: dup_x2
      // 54b: dup_x2
      // 54c: pop
      // 54d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 550: bipush 2
      // 551: swap
      // 552: aastore
      // 553: dup_x1
      // 554: swap
      // 555: bipush 1
      // 556: swap
      // 557: aastore
      // 558: dup_x1
      // 559: swap
      // 55a: bipush 0
      // 55b: swap
      // 55c: aastore
      // 55d: ldc2_w -4175611688742357206
      // 560: lload 4
      // 562: invokedynamic ý (Ljava/lang/Object;JJ)La/MU; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 567: dload 19
      // 569: ldc2_w -4173135217844454027
      // 56c: lload 4
      // 56e: invokedynamic ó (Ljava/lang/Object;Ljava/lang/Object;DJJ)La/pD; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 573: areturn
      // 574: aload 21
      // 576: checkcast a/sz
      // 579: astore 38
      // 57b: aload 18
      // 57d: ifnonnull 5b0
      // 580: aload 1
      // 581: instanceof a/Bc
      // 584: ifeq 5a0
      // 587: goto 595
      // 58a: ldc2_w -4173439298747925509
      // 58d: lload 4
      // 58f: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 594: athrow
      // 595: aload 1
      // 596: checkcast a/Bc
      // 599: astore 39
      // 59b: aload 18
      // 59d: ifnull 5b3
      // 5a0: sipush 25057
      // 5a3: ldc2_w 2286000733285285244
      // 5a6: lload 4
      // 5a8: lxor
      // 5a9: invokedynamic x (IJ)I bsm=a/pD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ae: istore 22
      // 5b0: goto 090
      // 5b3: aload 38
      // 5b5: lload 8
      // 5b7: bipush 2
      // 5b8: anewarray 4
      // 5bb: dup_x2
      // 5bc: dup_x2
      // 5bd: pop
      // 5be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5c1: bipush 1
      // 5c2: swap
      // 5c3: aastore
      // 5c4: dup_x1
      // 5c5: swap
      // 5c6: bipush 0
      // 5c7: swap
      // 5c8: aastore
      // 5c9: ldc2_w -4170437021777882226
      // 5cc: lload 4
      // 5ce: invokedynamic ý (Ljava/lang/Object;JJ)La/Bc; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d3: aload 39
      // 5d5: dload 19
      // 5d7: ldc2_w -4174562147295811177
      // 5da: lload 4
      // 5dc: invokedynamic ó (Ljava/lang/Object;Ljava/lang/Object;DJJ)La/pD; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e1: areturn
      // 5e2: aload 21
      // 5e4: checkcast a/Bc
      // 5e7: astore 40
      // 5e9: aload 18
      // 5eb: ifnonnull 61e
      // 5ee: aload 1
      // 5ef: instanceof a/sz
      // 5f2: ifeq 60e
      // 5f5: goto 603
      // 5f8: ldc2_w -4173439298747925509
      // 5fb: lload 4
      // 5fd: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 602: athrow
      // 603: aload 1
      // 604: checkcast a/sz
      // 607: astore 41
      // 609: aload 18
      // 60b: ifnull 621
      // 60e: sipush 24891
      // 611: ldc2_w 8541208096425377191
      // 614: lload 4
      // 616: lxor
      // 617: invokedynamic x (IJ)I bsm=a/pD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61c: istore 22
      // 61e: goto 090
      // 621: aload 40
      // 623: aload 41
      // 625: lload 8
      // 627: bipush 2
      // 628: anewarray 4
      // 62b: dup_x2
      // 62c: dup_x2
      // 62d: pop
      // 62e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 631: bipush 1
      // 632: swap
      // 633: aastore
      // 634: dup_x1
      // 635: swap
      // 636: bipush 0
      // 637: swap
      // 638: aastore
      // 639: ldc2_w -4170437021777882226
      // 63c: lload 4
      // 63e: invokedynamic ý (Ljava/lang/Object;JJ)La/Bc; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 643: dload 19
      // 645: ldc2_w -4174562147295811177
      // 648: lload 4
      // 64a: invokedynamic ó (Ljava/lang/Object;Ljava/lang/Object;DJJ)La/pD; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64f: areturn
      // 650: goto 653
      // 653: dload 19
      // 655: ldc2_w 0.5
      // 658: dcmpg
      // 659: ifge 66b
      // 65c: aload 0
      // 65d: goto 66c
      // 660: ldc2_w -4173439298747925509
      // 663: lload 4
      // 665: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66a: athrow
      // 66b: aload 1
      // 66c: areturn
      // 66d: astore 21
      // 66f: new java/lang/MatchException
      // 672: dup
      // 673: aload 21
      // 675: invokevirtual java/lang/Throwable.toString ()Ljava/lang/String;
      // 678: aload 21
      // 67a: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 67d: athrow
      // try (339 -> 344): 345 java/lang/Throwable
      // try (293 -> 296): 296 java/lang/Throwable
      // try (253 -> 288): 289 java/lang/Throwable
      // try (245 -> 280): 281 java/lang/Throwable
      // try (239 -> 248): 249 java/lang/Throwable
      // try (227 -> 240): 241 java/lang/Throwable
      // try (208 -> 222): 223 java/lang/Throwable
      // try (205 -> 216): 217 java/lang/Throwable
      // try (187 -> 192): 193 java/lang/Throwable
      // try (80 -> 85): 86 java/lang/Throwable
      // try (57 -> 62): 62 java/lang/Throwable
      // try (42 -> 52): 52 java/lang/Throwable
      // try (39 -> 45): 46 java/lang/Throwable
      // try (353 -> 356): 803 java/lang/Throwable
      // try (360 -> 363): 803 java/lang/Throwable
      // try (367 -> 370): 803 java/lang/Throwable
      // try (374 -> 377): 803 java/lang/Throwable
      // try (381 -> 384): 803 java/lang/Throwable
      // try (589 -> 594): 595 java/lang/Throwable
      // try (641 -> 646): 647 java/lang/Throwable
      // try (693 -> 698): 699 java/lang/Throwable
      // try (743 -> 748): 749 java/lang/Throwable
      // try (791 -> 797): 797 java/lang/Throwable
   }

   default pD y(UnaryOperator<od> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/pD.c J
      // 03: ldc2_w 74739469483891
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8049640379106170401
      // 0b: lload 2
      // 0c: invokedynamic ý (JJ)[Ljava/lang/String; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: dup
      // 13: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 16: pop
      // 17: astore 5
      // 19: astore 4
      // 1b: bipush 0
      // 1c: istore 6
      // 1e: aload 5
      // 20: aload 4
      // 22: ifnonnull 59
      // 25: iload 6
      // 27: invokedynamic typeSwitch (La/pD;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/CPb ]
      // 2c: lookupswitch 114 1 0 30
      // 40: ldc2_w -8048055725045699168
      // 43: lload 2
      // 44: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 5
      // 4c: goto 59
      // 4f: ldc2_w -8048055725045699168
      // 52: lload 2
      // 53: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: checkcast a/CPb
      // 5c: astore 7
      // 5e: new a/CPb
      // 61: dup
      // 62: aload 7
      // 64: ldc2_w -8049781620371105377
      // 67: lload 2
      // 68: invokedynamic ó (Ljava/lang/Object;JJ)La/yR; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: aload 7
      // 6f: ldc2_w -8049859672782050382
      // 72: lload 2
      // 73: invokedynamic ó (Ljava/lang/Object;JJ)La/C0s; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: aload 7
      // 7a: ldc2_w -8048949837726431709
      // 7d: lload 2
      // 7e: invokedynamic ó (Ljava/lang/Object;JJ)La/T3; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: aload 7
      // 85: ldc2_w -8046964111939715943
      // 88: lload 2
      // 89: invokedynamic ó (Ljava/lang/Object;JJ)La/N; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: aload 1
      // 8f: ldc2_w -8048383891350477413
      // 92: lload 2
      // 93: invokedynamic ó (Ljava/lang/Object;Ljava/lang/Object;JJ)La/N; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: invokespecial a/CPb.<init> (La/yR;La/C0s;La/T3;La/N;)V
      // 9b: goto b1
      // 9e: new java/lang/IllegalArgumentException
      // a1: dup
      // a2: aload 0
      // a3: invokeinterface a/pD.getClass ()Ljava/lang/Class; 1
      // a8: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // ab: pop
      // ac: aconst_null
      // ad: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // b0: athrow
      // b1: areturn
      // try (15 -> 21): 21 java/lang/MatchException
      // try (18 -> 26): 27 java/lang/MatchException
   }

   default pD h(KO var1) {
      long var2 = c ^ 77284563026171L;
      long var4 = var2 ^ 106524571368537L;
      return c<"ý">(
         new Object[]{
            this,
            var4,
            new m(
               c<"ó">(c<"ó">(this, -1169633767501358128L, var2), -1163752673578002805L, var2),
               c<"ó">(c<"ó">(this, -1169633767501358128L, var2), -1170874482946594009L, var2),
               Objects.requireNonNull(var1, null)
            )
         },
         -1169798740662039825L,
         var2
      );
   }

   static boolean X(List<pD> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/pD.c J
      // 03: ldc2_w 55413323832992
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8186030254251345932
      // 0b: lload 1
      // 0c: invokedynamic ý (JJ)[Ljava/lang/String; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 17: astore 4
      // 19: astore 3
      // 1a: aload 4
      // 1c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 21: ifeq 6f
      // 24: aload 4
      // 26: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2b: checkcast a/pD
      // 2e: astore 5
      // 30: aload 5
      // 32: ldc2_w 8187496185612797323
      // 35: lload 1
      // 36: invokedynamic ó (Ljava/lang/Object;JJ)La/m; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: ldc2_w 8179365079593928912
      // 3e: lload 1
      // 3f: invokedynamic ó (Ljava/lang/Object;JJ)Z bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: aload 3
      // 45: ifnonnull 70
      // 48: aload 3
      // 49: ifnonnull 6a
      // 4c: goto 59
      // 4f: ldc2_w 8186697950263954547
      // 52: lload 1
      // 53: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: ifeq 6b
      // 5c: goto 69
      // 5f: ldc2_w 8186697950263954547
      // 62: lload 1
      // 63: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: bipush 1
      // 6a: ireturn
      // 6b: aload 3
      // 6c: ifnull 1a
      // 6f: bipush 0
      // 70: ireturn
      // try (18 -> 29): 30 java/lang/MatchException
      // try (27 -> 35): 36 java/lang/MatchException
   }

   private pD u(Object[] var1) {
      long var4 = (Long)var1[1];
      var4 = c ^ var4;
      long var6 = var4 ^ 7019238027368L;
      return c<"ý">(
         new Object[]{
            this,
            var6,
            new m(
               c<"ó">(c<"ó">(this, -2020490289222019103L, var4), -2024117775211636038L, var4),
               Math.clamp((Double)var1[0], 0.0, 1.0),
               c<"ó">(c<"ó">(this, -2020490289222019103L, var4), -2024044502631104311L, var4)
            )
         },
         -2020589293966211362L,
         var4
      );
   }

   private static m O(Object[] var0) {
      long var4 = (Long)var0[0];
      m var6 = (m)var0[2];
      m var3 = (m)var0[1];
      double var1 = (Double)var0[3];
      var4 = c ^ var4;

      m var10000;
      m var10001;
      boolean var10002;
      label22: {
         try {
            var10000 = new m;
            var10001 = var10000;
            if (var1 < 0.5) {
               var10002 = c<"ó">(var3, 284825916319218337L, var4);
               break label22;
            }
         } catch (MatchException var7) {
            throw c<"ý">(var7, 283138488084250114L, var4);
         }

         var10002 = c<"ó">(var6, 284825916319218337L, var4);
      }

      double var10003 = c<"ó">(var3, 282131861467481869L, var4);
      double var10004 = c<"ó">(var6, 282131861467481869L, var4);
      Object[] var10007 = new Object[]{null, null, var1};
      var10007[1] = var10004;
      var10007[0] = var10003;
      var10001./* $VF: Unable to resugar constructor */<init>(
         var10002, c<"ý">(var10007, 282754086976429511L, var4), var1 < 0.5 ? c<"ó">(var3, 284327167165964498L, var4) : c<"ó">(var6, 284327167165964498L, var4)
      );
      return var10000;
   }

   private static od J(Object[] var0) {
      od var2 = (od)var0[2];
      double var5 = (Double)var0[3];
      long var3 = (Long)var0[0];
      od var1 = (od)var0[1];
      var3 = c ^ var3;
      double var10002 = c<"ó">(var1, -6720051969539041841L, var3);
      double var10003 = c<"ó">(var2, -6720051969539041841L, var3);
      Object[] var10006 = new Object[]{null, null, var5};
      var10006[1] = var10003;
      var10006[0] = var10002;
      var10002 = c<"ý">(var10006, -6727076556194071409L, var3);
      var10003 = c<"ó">(var1, -6727749360469360242L, var3);
      double var10004 = c<"ó">(var2, -6727749360469360242L, var3);
      Object[] var10007 = new Object[]{null, null, var5};
      var10007[1] = var10004;
      var10007[0] = var10003;
      var10003 = c<"ý">(var10007, -6727076556194071409L, var3);
      var10004 = c<"ó">(var1, -6720653632248558855L, var3);
      double var10005 = c<"ó">(var2, -6720653632248558855L, var3);
      Object[] var10008 = new Object[]{null, null, var5};
      var10008[1] = var10005;
      var10008[0] = var10004;
      var10004 = c<"ý">(var10008, -6727076556194071409L, var3);
      var10005 = c<"ó">(var1, -6721594331230286116L, var3);
      double var14 = c<"ó">(var2, -6721594331230286116L, var3);
      Object[] var10009 = new Object[]{null, null, var5};
      var10009[1] = var14;
      var10009[0] = var10005;
      return new od(var10002, var10003, var10004, c<"ý">(var10009, -6727076556194071409L, var3));
   }

   private static boolean T(Object[] param0) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/MU
      // 11: astore 3
      // 12: dup
      // 13: bipush 2
      // 14: aaload
      // 15: checkcast a/MU
      // 18: astore 4
      // 1a: pop
      // 1b: getstatic a/pD.c J
      // 1e: lload 1
      // 1f: lxor
      // 20: lstore 1
      // 21: ldc2_w 3289032619148039218
      // 24: lload 1
      // 25: invokedynamic ý (JJ)[Ljava/lang/String; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: astore 5
      // 2c: aload 3
      // 2d: ldc2_w 3296044710497387259
      // 30: lload 1
      // 31: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: invokeinterface java/util/List.size ()I 1
      // 3b: aload 5
      // 3d: ifnonnull 6d
      // 40: aload 4
      // 42: ldc2_w 3296044710497387259
      // 45: lload 1
      // 46: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: invokeinterface java/util/List.size ()I 1
      // 50: if_icmpeq 6c
      // 53: goto 60
      // 56: ldc2_w 3288363239240077389
      // 59: lload 1
      // 5a: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: bipush 0
      // 61: ireturn
      // 62: ldc2_w 3288363239240077389
      // 65: lload 1
      // 66: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: bipush 0
      // 6d: istore 6
      // 6f: iload 6
      // 71: aload 3
      // 72: ldc2_w 3296044710497387259
      // 75: lload 1
      // 76: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: invokeinterface java/util/List.size ()I 1
      // 80: if_icmpge f6
      // 83: aload 3
      // 84: ldc2_w 3296044710497387259
      // 87: lload 1
      // 88: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: iload 6
      // 8f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 94: checkcast a/b5
      // 97: ldc2_w 3289287135965512383
      // 9a: lload 1
      // 9b: invokedynamic ó (Ljava/lang/Object;JJ)D bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: aload 4
      // a2: ldc2_w 3296044710497387259
      // a5: lload 1
      // a6: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: iload 6
      // ad: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // b2: checkcast a/b5
      // b5: ldc2_w 3289287135965512383
      // b8: lload 1
      // b9: invokedynamic ó (Ljava/lang/Object;JJ)D bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: dcmpl
      // bf: aload 5
      // c1: lconst_0
      // c2: lload 1
      // c3: lcmp
      // c4: ifgt cc
      // c7: ifnonnull fd
      // ca: aload 5
      // cc: ifnonnull ed
      // cf: goto dc
      // d2: ldc2_w 3288363239240077389
      // d5: lload 1
      // d6: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db: athrow
      // dc: ifeq ee
      // df: goto ec
      // e2: ldc2_w 3288363239240077389
      // e5: lload 1
      // e6: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: athrow
      // ec: bipush 0
      // ed: ireturn
      // ee: iinc 6 1
      // f1: aload 5
      // f3: ifnull 6f
      // f6: lconst_1
      // f7: lload 1
      // f8: lcmp
      // f9: ifge 83
      // fc: bipush 1
      // fd: ireturn
      // try (26 -> 39): 40 java/lang/MatchException
      // try (33 -> 46): 46 java/lang/MatchException
      // try (59 -> 88): 89 java/lang/MatchException
      // try (86 -> 94): 95 java/lang/MatchException
   }

   private static MU j(Object[] var0) {
      sz var2 = (sz)var0[0];
      long var3 = (Long)var0[2];
      MU var1 = (MU)var0[1];
      var3 = c ^ var3;
      long var5 = var3 ^ 125405264234634L;
      return new MU(
         c<"ó">(var2, 316042575990787708L, var3), c<"ó">(var1, 324006586059002674L, var3), c<"ó">(var1, 323657291677739835L, var3).stream().map(var3x -> {
            var5 = c ^ var5;
            return new b5(c<"ó">(var3x, -6647092659040547622L, var5), c<"ó">(var2, -6639742698179234675L, var5));
         }).toList(), c<"ó">(var1, 323930626004731681L, var3)
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static MU o(Object[] var0) {
      MU var1 = (MU)var0[1];
      MU var2 = (MU)var0[0];
      double var5 = (Double)var0[3];
      long var3 = (Long)var0[2];
      var3 = c ^ var3;
      long var7 = var3 ^ 80129688870592L;
      long var9 = var3 ^ 101409405058952L;
      String[] var10000 = c<"ý">(-1007498194090325102L, var3);
      ArrayList var12 = new ArrayList(c<"ó">(var2, -1000433311096808101L, var3).size());
      String[] var11 = var10000;
      int var13 = 0;

      label26:
      while (true) {
         Object var17;
         if (var13 < c<"ó">(var2, -1000433311096808101L, var3).size()) {
            var17 = var2;
         } else {
            Object[] var10007 = new Object[]{null, c<"ó">(var2, -1000289368614091482L, var3), c<"ó">(var1, -1000289368614091482L, var3), var5};
            var10007[0] = var7;
            var17 = new MU(
               c<"ý">(var10007, -1006646095481191291L, var3), c<"ó">(var2, -999946562176096942L, var3), var12, c<"ó">(var2, -1000161322285911743L, var3)
            );
            if (var3 > 0L) {
               return (MU)var17;
            }
         }

         do {
            if (8467269153980923543L > var3) {
               if (var11 != null) {
                  return (MU)var17;
               }

               var17 = c<"ó">(var17, -1000433311096808101L, var3).get(var13);
            }

            b5 var14 = (b5)var17;
            b5 var15 = (b5)c<"ó">(var1, -1000433311096808101L, var3).get(var13);
            double var10004 = c<"ó">(var14, -1007190866371584737L, var3);
            Object[] var10010 = new Object[]{null, c<"ó">(var14, -1007868216720373428L, var3), c<"ó">(var15, -1007868216720373428L, var3), var5};
            var10010[0] = var9;
            var12.add(new b5(var10004, c<"ý">(var10010, -1000720314659471001L, var3)));
            var13++;
            if (var11 == null) {
               continue label26;
            }

            Object[] var18 = new Object[]{null, c<"ó">(var2, -1000289368614091482L, var3), c<"ó">(var1, -1000289368614091482L, var3), var5};
            var18[0] = var7;
            var17 = new MU(
               c<"ý">(var18, -1006646095481191291L, var3), c<"ó">(var2, -999946562176096942L, var3), var12, c<"ó">(var2, -1000161322285911743L, var3)
            );
         } while (var3 <= 0L);

         return (MU)var17;
      }
   }

   private static Bc f(Object[] var0) {
      sz var3 = (sz)var0[0];
      long var1 = (Long)var0[1];
      var1 = c ^ var1;
      return new Bc(
         c<"ó">(var3, 4414311758940059484L, var1),
         c<"ó">(var3, 4422523811622152712L, var1),
         c<"ó">(var3, 4422523811622152712L, var1),
         c<"ó">(var3, 4422523811622152712L, var1),
         c<"ó">(var3, 4422523811622152712L, var1)
      );
   }

   private static double E(Object[] var0) {
      double var1 = (Double)var0[0];
      double var5 = (Double)var0[2];
      double var3 = (Double)var0[1];
      return var1 + (var3 - var1) * var5;
   }

   private static pD X(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast a/pD
      // 007: astore 3
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 1
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast a/m
      // 018: astore 4
      // 01a: pop
      // 01b: getstatic a/pD.c J
      // 01e: lload 1
      // 01f: lxor
      // 020: lstore 1
      // 021: lload 1
      // 022: dup2
      // 023: ldc2_w 15924168866730
      // 026: lxor
      // 027: lstore 5
      // 029: pop2
      // 02a: aload 3
      // 02b: dup
      // 02c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 02f: pop
      // 030: astore 8
      // 032: ldc2_w 8986914411663754529
      // 035: lload 1
      // 036: invokedynamic ý (JJ)[Ljava/lang/String; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: bipush 0
      // 03c: istore 9
      // 03e: astore 7
      // 040: aload 8
      // 042: aload 7
      // 044: ifnonnull 20e
      // 047: iload 9
      // 049: invokedynamic typeSwitch (La/pD;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/N, a/CPb, a/DT, a/RO, a/C3, a/ny ]
      // 04e: tableswitch 48 0 5 68 116 213 287 350 446
      // 074: ldc2_w 8985119166497866078
      // 077: lload 1
      // 078: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: new java/lang/MatchException
      // 081: dup
      // 082: aconst_null
      // 083: aconst_null
      // 084: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 087: athrow
      // 088: ldc2_w 8985119166497866078
      // 08b: lload 1
      // 08c: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 8
      // 094: checkcast a/N
      // 097: astore 10
      // 099: aload 10
      // 09b: aload 4
      // 09d: lload 5
      // 09f: bipush 3
      // 0a0: anewarray 4
      // 0a3: dup_x2
      // 0a4: dup_x2
      // 0a5: pop
      // 0a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a9: bipush 2
      // 0aa: swap
      // 0ab: aastore
      // 0ac: dup_x1
      // 0ad: swap
      // 0ae: bipush 1
      // 0af: swap
      // 0b0: aastore
      // 0b1: dup_x1
      // 0b2: swap
      // 0b3: bipush 0
      // 0b4: swap
      // 0b5: aastore
      // 0b6: ldc2_w 8984281340057028570
      // 0b9: lload 1
      // 0ba: invokedynamic ý (Ljava/lang/Object;JJ)La/N; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: goto 249
      // 0c2: aload 8
      // 0c4: checkcast a/CPb
      // 0c7: astore 11
      // 0c9: new a/CPb
      // 0cc: dup
      // 0cd: aload 11
      // 0cf: ldc2_w 8986774691209098593
      // 0d2: lload 1
      // 0d3: invokedynamic ó (Ljava/lang/Object;JJ)La/yR; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: aload 11
      // 0da: ldc2_w 8986694413667764044
      // 0dd: lload 1
      // 0de: invokedynamic ó (Ljava/lang/Object;JJ)La/C0s; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: aload 11
      // 0e5: ldc2_w 8985353570330225373
      // 0e8: lload 1
      // 0e9: invokedynamic ó (Ljava/lang/Object;JJ)La/T3; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: aload 11
      // 0f0: ldc2_w 8983961582962135143
      // 0f3: lload 1
      // 0f4: invokedynamic ó (Ljava/lang/Object;JJ)La/N; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: aload 4
      // 0fb: lload 5
      // 0fd: bipush 3
      // 0fe: anewarray 4
      // 101: dup_x2
      // 102: dup_x2
      // 103: pop
      // 104: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 107: bipush 2
      // 108: swap
      // 109: aastore
      // 10a: dup_x1
      // 10b: swap
      // 10c: bipush 1
      // 10d: swap
      // 10e: aastore
      // 10f: dup_x1
      // 110: swap
      // 111: bipush 0
      // 112: swap
      // 113: aastore
      // 114: ldc2_w 8984281340057028570
      // 117: lload 1
      // 118: invokedynamic ý (Ljava/lang/Object;JJ)La/N; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: invokespecial a/CPb.<init> (La/yR;La/C0s;La/T3;La/N;)V
      // 120: goto 249
      // 123: aload 8
      // 125: checkcast a/DT
      // 128: astore 12
      // 12a: new a/DT
      // 12d: dup
      // 12e: aload 4
      // 130: aload 12
      // 132: ldc2_w 8987694265125204264
      // 135: lload 1
      // 136: invokedynamic ó (Ljava/lang/Object;JJ)La/yR; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: aload 12
      // 13d: ldc2_w 8984010072542110862
      // 140: lload 1
      // 141: invokedynamic ó (Ljava/lang/Object;JJ)La/C0s; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 12
      // 148: ldc2_w 8984125444201695463
      // 14b: lload 1
      // 14c: invokedynamic ó (Ljava/lang/Object;JJ)La/T3; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aload 12
      // 153: ldc2_w 8985979655647665069
      // 156: lload 1
      // 157: invokedynamic ó (Ljava/lang/Object;JJ)D bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: aload 12
      // 15e: ldc2_w 8985568871998347984
      // 161: lload 1
      // 162: invokedynamic ó (Ljava/lang/Object;JJ)Z bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: invokespecial a/DT.<init> (La/m;La/yR;La/C0s;La/T3;DZ)V
      // 16a: goto 249
      // 16d: aload 8
      // 16f: checkcast a/RO
      // 172: astore 13
      // 174: new a/RO
      // 177: dup
      // 178: aload 4
      // 17a: aload 13
      // 17c: ldc2_w 8986361596427699876
      // 17f: lload 1
      // 180: invokedynamic ó (Ljava/lang/Object;JJ)La/yR; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: aload 13
      // 187: ldc2_w 8982892178065325189
      // 18a: lload 1
      // 18b: invokedynamic ó (Ljava/lang/Object;JJ)La/C0s; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: aload 13
      // 192: ldc2_w 8985763806259699300
      // 195: lload 1
      // 196: invokedynamic ó (Ljava/lang/Object;JJ)La/T3; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: aload 13
      // 19d: ldc2_w 8982608808173872107
      // 1a0: lload 1
      // 1a1: invokedynamic ó (Ljava/lang/Object;JJ)D bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: invokespecial a/RO.<init> (La/m;La/yR;La/C0s;La/T3;D)V
      // 1a9: goto 249
      // 1ac: aload 8
      // 1ae: checkcast a/C3
      // 1b1: astore 14
      // 1b3: new a/C3
      // 1b6: dup
      // 1b7: aload 4
      // 1b9: aload 14
      // 1bb: ldc2_w 8982478804396613161
      // 1be: lload 1
      // 1bf: invokedynamic ó (Ljava/lang/Object;JJ)La/yR; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: aload 14
      // 1c6: ldc2_w 8984480486003921696
      // 1c9: lload 1
      // 1ca: invokedynamic ó (Ljava/lang/Object;JJ)La/pL; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: aload 14
      // 1d1: ldc2_w 8987632953749877244
      // 1d4: lload 1
      // 1d5: invokedynamic ó (Ljava/lang/Object;JJ)La/Eb; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: aload 14
      // 1dc: ldc2_w 8985886183893884335
      // 1df: lload 1
      // 1e0: invokedynamic ó (Ljava/lang/Object;JJ)D bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: aload 14
      // 1e7: ldc2_w 8985034226784921668
      // 1ea: lload 1
      // 1eb: invokedynamic ó (Ljava/lang/Object;JJ)La/pL; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: aload 14
      // 1f2: ldc2_w 8986220922791362648
      // 1f5: lload 1
      // 1f6: invokedynamic ó (Ljava/lang/Object;JJ)La/CP2; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: aload 14
      // 1fd: ldc2_w 8982839336291156475
      // 200: lload 1
      // 201: invokedynamic ó (Ljava/lang/Object;JJ)La/CP2; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: invokespecial a/C3.<init> (La/m;La/yR;La/pL;La/Eb;DLa/pL;La/CP2;La/CP2;)V
      // 209: goto 249
      // 20c: aload 8
      // 20e: checkcast a/ny
      // 211: astore 15
      // 213: new a/ny
      // 216: dup
      // 217: aload 15
      // 219: ldc2_w 8985475883893008506
      // 21c: lload 1
      // 21d: invokedynamic ó (Ljava/lang/Object;JJ)La/N; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: aload 4
      // 224: lload 5
      // 226: bipush 3
      // 227: anewarray 4
      // 22a: dup_x2
      // 22b: dup_x2
      // 22c: pop
      // 22d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 230: bipush 2
      // 231: swap
      // 232: aastore
      // 233: dup_x1
      // 234: swap
      // 235: bipush 1
      // 236: swap
      // 237: aastore
      // 238: dup_x1
      // 239: swap
      // 23a: bipush 0
      // 23b: swap
      // 23c: aastore
      // 23d: ldc2_w 8984281340057028570
      // 240: lload 1
      // 241: invokedynamic ý (Ljava/lang/Object;JJ)La/N; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: invokespecial a/ny.<init> (La/N;)V
      // 249: areturn
      // try (39 -> 45): 45 java/lang/MatchException
      // try (42 -> 55): 55 java/lang/MatchException
   }

   private static N I(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast a/N
      // 007: astore 4
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 1
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast a/m
      // 019: astore 3
      // 01a: pop
      // 01b: getstatic a/pD.c J
      // 01e: lload 1
      // 01f: lxor
      // 020: lstore 1
      // 021: ldc2_w 2896524377858757028
      // 024: lload 1
      // 025: invokedynamic ý (JJ)[Ljava/lang/String; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: aload 4
      // 02c: dup
      // 02d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 030: pop
      // 031: astore 6
      // 033: astore 5
      // 035: bipush 0
      // 036: istore 7
      // 038: aload 6
      // 03a: aload 5
      // 03c: ifnonnull 0d0
      // 03f: iload 7
      // 041: invokedynamic typeSwitch (La/N;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/sz, a/MU, a/Bc ]
      // 046: tableswitch 36 0 2 56 85 136
      // 060: ldc2_w 2897192108750378459
      // 063: lload 1
      // 064: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: new java/lang/MatchException
      // 06d: dup
      // 06e: aconst_null
      // 06f: aconst_null
      // 070: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 073: athrow
      // 074: ldc2_w 2897192108750378459
      // 077: lload 1
      // 078: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: aload 6
      // 080: checkcast a/sz
      // 083: astore 8
      // 085: new a/Wi
      // 088: dup
      // 089: aload 3
      // 08a: aload 8
      // 08c: ldc2_w 2894038126891040638
      // 08f: lload 1
      // 090: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: invokespecial a/Wi.<init> (La/m;La/od;)V
      // 098: goto 109
      // 09b: aload 6
      // 09d: checkcast a/MU
      // 0a0: astore 9
      // 0a2: new a/MU
      // 0a5: dup
      // 0a6: aload 3
      // 0a7: aload 9
      // 0a9: ldc2_w 2893942985248948068
      // 0ac: lload 1
      // 0ad: invokedynamic ó (Ljava/lang/Object;JJ)La/dK; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: aload 9
      // 0b4: ldc2_w 2894582134607611757
      // 0b7: lload 1
      // 0b8: invokedynamic ó (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: aload 9
      // 0bf: ldc2_w 2893728486998010743
      // 0c2: lload 1
      // 0c3: invokedynamic ó (Ljava/lang/Object;JJ)La/Gz; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: invokespecial a/MU.<init> (La/m;La/dK;Ljava/util/List;La/Gz;)V
      // 0cb: goto 109
      // 0ce: aload 6
      // 0d0: checkcast a/Bc
      // 0d3: astore 10
      // 0d5: new a/Bc
      // 0d8: dup
      // 0d9: aload 3
      // 0da: aload 10
      // 0dc: ldc2_w 2897067957947353167
      // 0df: lload 1
      // 0e0: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: aload 10
      // 0e7: ldc2_w 2897750005551236304
      // 0ea: lload 1
      // 0eb: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: aload 10
      // 0f2: ldc2_w 2897482108584786791
      // 0f5: lload 1
      // 0f6: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: aload 10
      // 0fd: ldc2_w 2894072937453373040
      // 100: lload 1
      // 101: invokedynamic ó (Ljava/lang/Object;JJ)La/od; bsm=a/pD.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: invokespecial a/Bc.<init> (La/m;La/od;La/od;La/od;La/od;)V
      // 109: areturn
      // try (33 -> 39): 39 java/lang/MatchException
      // try (36 -> 49): 49 java/lang/MatchException
   }

   static {
      b();
      long var0 = c ^ 114293339947337L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "ª¼'òâ^Ø\u0096ûseÊ©%Î%";
      int var7 = "ª¼'òâ^Ø\u0096ûseÊ©%Î%".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      d = var8;
      f = new ConcurrentHashMap();
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23195;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/pD", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/pD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (o[var4] != null) {
         return var4;
      }

      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 1;
         case 1 -> 47;
         case 2 -> 48;
         case 3 -> 58;
         case 4 -> 14;
         case 5 -> 17;
         case 6 -> 39;
         case 7 -> 25;
         case 8 -> 28;
         case 9 -> 13;
         case 10 -> 42;
         case 11 -> 53;
         case 12 -> 30;
         case 13 -> 41;
         case 14 -> 40;
         case 15 -> 2;
         case 16 -> 23;
         case 17 -> 19;
         case 18 -> 55;
         case 19 -> 34;
         case 20 -> 31;
         case 21 -> 6;
         case 22 -> 21;
         case 23 -> 18;
         case 24 -> 7;
         case 25 -> 10;
         case 26 -> 9;
         case 27 -> 11;
         case 28 -> 43;
         case 29 -> 50;
         case 30 -> 44;
         case 31 -> 63;
         case 32 -> 37;
         case 33 -> 52;
         case 34 -> 49;
         case 35 -> 16;
         case 36 -> 38;
         case 37 -> 59;
         case 38 -> 12;
         case 39 -> 0;
         case 40 -> 29;
         case 41 -> 61;
         case 42 -> 54;
         case 43 -> 46;
         case 44 -> 15;
         case 45 -> 62;
         case 46 -> 51;
         case 47 -> 45;
         case 48 -> 4;
         case 49 -> 56;
         case 50 -> 8;
         case 51 -> 57;
         case 52 -> 20;
         case 53 -> 3;
         case 54 -> 27;
         case 55 -> 24;
         case 56 -> 36;
         case 57 -> 22;
         case 58 -> 32;
         case 59 -> 60;
         case 60 -> 33;
         case 61 -> 35;
         case 62 -> 5;
         default -> 26;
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

      o[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      n[0] = "\u0003\u0014,z";
      n[1] = "l6,";
      n[2] = boolean.class;
      o[2] = "java/lang/Boolean";
      n[3] = "EU\u001aM]X0u\u0011BL\u0017Q{\u001aIHM%";
      n[4] = "/xL\\";
      n[5] = "@l\u0010\u0003\u001e\f5L\u001b\f\u000fCTB\u0010\u0007\u000b\u0019 ";
      n[6] = double.class;
      o[6] = "java/lang/Double";
      n[7] = "d\"\bL:[o-\u0019\u0003@_|,\tLv[k";
      n[8] = "o)X2\u001e";
      n[9] = "m\u0019(y-\f\u00189#v<Ce!0q5\n\r";
      n[10] = "\u001e\u001a`";
      n[11] = "8(\u001ftC & \u0005;\u000b <*\u001d|\u0002;|\u001c\u0007t\u001f,\u001d9\fg\f!=;";
      n[12] = "Z;\u0004)\f";
      n[13] = "S;78";
      n[14] = "Upk\\K";
      n[15] = "xY7x";
      n[16] = "1xn\b";
      n[17] = "Kmbv";
      n[18] = "\b\u0000n;";
      n[19] = "\u001ckf_r+iKmPcd\bEf[g>|";
      n[20] = "\"\u001a\u0001\"";
      n[21] = "rE9c";
      n[22] = "Oi\tY";
      n[23] = "\u000e\u001enEQ/\u0010\u0016t\n33\u0017\u000b";
      n[24] = "6\u0005P\u0016b\rC%[\u0019sB\"+P\u0012w\u0018V";
      n[25] = "Uy\u0004\u001d\u0011L Y\u000f\u0012\u0000\u0003AW\u0004\u0019\u0004Y5";
      n[26] = "\u001fV~1\u000f\u000fjvu>\u001e@\u000bx~5\u001a\u001a\u007f";
      n[27] = "_\rg\u0006;\u0003*-l\t*LK#g\u0002.\u0016?";
      n[28] = "\u0007\\wN";
      n[29] = "\\CEF-\u001a)cNI<UHmEB8\u000f<";
      n[30] = "k+`Cs$`$q\f\u0012*k/uV";
      n[31] = "`>\u0011\u0002hK\u0015\u001e\u001a\ry\u0004t\u0010\u0011\u0006}^\u0000";
      n[32] = "R>;P";
      n[33] = "\\|\t.";
      n[34] = "QAI\u000b";
      n[35] = "b7?>";
      n[36] = "%t\u000e\u00165";
      n[37] = "\u0007l\u0018{";
      n[38] = "KY \u0004";
      n[39] = "\u0012:\u0006:\u0011Yg\u001a\r5\u0000\u0016\u0006\u0014\u0006>\u0004Lr";
      n[40] = "t\u000e^\\ /i\u000fZ\u0007\u001d=JcK^ m(\u001cDA~b\u0011";
      n[41] = "d0\u000fI.Vl&E)1.}=\u0012\u0016+\u0015hd\fVSC:<\u0004\u00161E:1\u001b)";
      n[42] = "m^{f;,w_on\u0002Y1:5vrtq\nkq9'\n";
      n[43] = "`2gX&9p#cPC{x+`T9\u007fc!c9z3i|x\u0006#`8.\u0018";
      n[44] = "\n7<<i\u001c\u0002!v\\sd\u0013:!cl_\u0006c?#\u0014\tT;7cv\u000fT6(\\";
      n[45] = "@\u000fK nN]\u000eO{Sx\u001abO lN\u0015\u0007I!1\r%";
      n[46] = "E9X\u0014j;_8L\u001cSwk]\u001b\u000f8pH6KD-x\"";
      n[47] = "mBmR\u000b\u0000}\u0004)\rb\u001c\\\u007fm\u001b\u0012\u0014}O3\u001cYG\u0006";
      n[48] = "\u00102?\u000b.@\u0006:)\u001eDl\u0004Hb\u0004tZ\u001fy>_/Dv";
      n[49] = "\n@z{W\u0012S\u0013+)7fRp+4Y@X\u0011-*OW3";
      n[50] = "%\u0001o*\u0012\u0019-\u0017%J.a<\fru\u0017Z)Ul5o^$\u0012m,\u0013\u0007)\u0000yJ";
      n[51] = "4\u001ad\u000f}\\2\u001ai\u0010B[\u000e'j\u001fx\u00022^d\u0017<\u0007Y";
      n[52] = "LC\u0004\b\"7\\\u0005@WK+F~\u0004A;#\\NZFpp'";
      n[53] = "\u0003><\u0018a\u0003\u001e?8C\\\u001f\u0001S9\u0014&G_3 \u001e9\u000ff";
      n[54] = "\bG!?]\u0015Q\u0014pm=Dswsk\u0001S^\u0010+\u007fY\u00141";
      n[55] = "((\u000bZ\u0016\u0003 >A:){1%\u0016\u0005\u0013@$|\bEk\u0010vyAS\u0016\u00000=\u001e:";
      n[56] = "Kfur*XMfxm\u0015Px[y{(\u0003Ac{~w\u0006&";
      n[57] = "kW\u0005\u0019W={\u0011AF>!_j\u0005PN){Z[W\u0005z\u0000";
      n[58] = "la2b1e|p6jT\u0010h\u001f&>hogb6x,0\u000e";
      n[59] = "\u0010%K\u0013qL\u0010?\u0011\r\u001cUz/GU,^\u0007?\u0001\u0011s7";
      n[60] = "n\u0007^h\u000ehh\u0007Sw1ry]GtKvbWD\u0019\b:h\n_&Qi9X?";
      n[61] = "M5_s4L@/Cm[j%Q\u001er%O\u001b-G\u007f7[}";
      n[62] = "_8>D\u001f\u0010I0(Qu\u001bWBc_\u001e\u000bS)3\u0014\u000b\u00039";
      n[63] = "S+[u\\_U+VjcEQ\u0016Tn\u0002C_)Kd\u0001\u0005>";
      n[64] = "\u0003X=\u0016Ua\u000bNwvx\u0019\u001aU IP\"\u000f\f>\t(z\rO'\u000bPr\u001b\u0005G";
      n[65] = "\u00103c\u0011~\u001f\u001d)\u007f\u000f\u0011\u0004IW,\u0014!\u001fIfpOz\u0001 ";
      n[66] = "\\\b[|6/T\u001e\u0011\u001c3-X\u001dLf76R\u001e!%{<\u000f\u0005\u001e|(m]e";
      n[67] = "\u000eTp.j\u0007W\u000676\u000ez\u001a=v(pE\u000eA/%bQh";
      n[68] = "U\r/4)\u0018C\u00059!C\u0002\u0002wz9\u007f\u0000\\\u0010\"-'G3";
      n[69] = "`h\u0016)G\u0006fh\u001b6x\u0014\r6\u001a\"\u0018\u0019u>\fhxXt%\u001e#H\u0006snMX\u001b\tw5\n \u0013\u001f=U";
      n[70] = "\n0q-F{\u001a!u%#\u000e\u0014Neq\u001fq\u00013u7[.h";
      n[71] = "B|\u00031\u001a\u0015X}\u00179#ux\u0018@>\u0013_L)\u001ceHA%";
      n[72] = "\u001e\u0010W-}ZH\u001fW(Fo\u0004vQmz\r\u001c\u000bA+>Ru";
      n[73] = "\u0002(J7:D[%X#\\A=uR!:[O+K) 8\u0002(J7:D[%X#\\";
      n[74] = "\u001fwi\u0017d\u0011\u000ffm\u001f\u0001d\u000f\t}K=\u001b\u0014tm\ryD}";
      n[75] = "\u000bFe\u0000AA\u0003P/`q9\u0012Kx_D\u0002\u0007\u0012f\u001f<\u0005\u0011[v\u001b\f[\u0016\u0010%`";
      n[76] = "\u001c:\u001b~ST\f+\u001fv6! D\u000f\"\n^\u00179\u001fdN\u0001~";
      n[77] = "\u0006>\u0001E*(\u001b?\u0005\u001e\u00174$S\u0004ImlZ3\u001dCr$c";
      n[78] = "\fSOX06\u0004E\u00058$NR\u0006\bAt,PW_\u0004MsW\u0003L\u0001/q\u0006T\t8";
      n[79] = "p\u0010Y\u001cuzp\n\u0003\u0002\u0018y`\u0016\u0010\u000bb}{\u001c\u0013f!1qA\bYxb \u0013h";
      n[80] = ",\u000bq\u0016\u0010UuX Dp*n;&_\u0000\u0003n\u000bxXKP\u0015";
      n[81] = "\u0003\u001dE\u0002ZX\u0013[\u0001]3D4 EKCL\u0013\u0010\u001bL\b\u001fh";
      n[82] = "s['\u0014v>{MmtvFjV:Ks}\u007f\u000f$\u000b\u000b%}L=\ts-k\u0006]";
      n[83] = "s>{\u0013y\u0015%1{\u0016B,@X*\u00172\u001bcht\u0010yH\u0018";
      n[84] = "2&\u00041\u0011\u001e?<\u0018/~)aBK \u0015\u001fh)\u001bk\u0000\u0017\u0002";
      n[85] = "L/<\u0011;\u007fA5 \u000fTUAK+\u0015i:E4$\n75|";
      n[86] = "8vP$\u0012!0`\u001aD\u001eYd}D\"\f+:dL8o:6aJ9\u00172 +*";
      n[87] = "\u001a\u0016_\u0007\f\u000fUUO\u0019c\u0014$\u0011P\u0005\u001c\u001dNA\u0007\u0019[s";
      n[88] = "\u0010qK\u00101l\u0018g\u0001p\u0010\u0014\t|VO4/\u001c%H\u000fL-\u0017 H\u001f+u\u0003x\u000fp";
      n[89] = "J\u0012[f\u000erW\u0013_=3L\u0012\u007f\u001bzCgTOE}\b4/";
      n[90] = "x\u000fICy5n\u0007_V\u0013=Yu\u0019Sc=eEGT(n\u001e";
      n[91] = "z3a>\u001c`r%+^&\u0018c>|a\u0019#vgb!a!)5+>^xzdy^";
      n[92] = "CCs\nHLS\u00057U!T(B6JHJ\u0018\u001c1\u0001\u001b1CCs\nHLS\u00057U!";
      n[93] = " a\t<R\u001c=`\rgo*\u0003\f\r<P\u001cui\u000b=\r_E";
      n[94] = "mNg?Oa}_c7*+\u000fSu$J&w[cn*gv@q%\u001a9q\u000b\"^I6uPe&A ?0";
      n[95] = "*|~(mW0}j T\u001d\u0000\u0018e&iXtgj97WM";
      n[96] = "%c\t\u001a\ta:i\n\\h32t\u0001\u0000\u0013^/cW\u0014\u00064/9\u0010\u0006hg/5\u0011\u000b\u000f?;mVd";
      n[97] = "B!\u000fy0=_ \u000b\"\r&XL\nb<,\u001d5N\"m&'";
      n[98] = "W\u00160g\u0017\rA\u001e&r}\u001eNl5i@R\b\u0013:v\u001e]1";
      n[99] = "Y\u0010Ngd\u001fQ\u0006\u0004\u0007wg@\u001dS8a\\UDMx\u0019\u0005D\u0002Ub#\u0015U\u0006]\u0007";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4], false, pD.class.getClassLoader());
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

      String var6 = o[var4];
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
            var12 = f(2164412608443991L, 0L);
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

      String var6 = o[var4];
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
            var23 = f(2164412608443991L, 0L);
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
            var23 = f(2164412608443991L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'd' && var8 != 'K' && var8 != 'U' && var8 != 210) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)n[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 243) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 253) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)n[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'd') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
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
         throw new RuntimeException("a/pD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
