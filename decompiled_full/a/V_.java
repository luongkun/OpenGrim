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

class V_ extends Vb {
   final IM this$0;
   private static final long a = odd.oI(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[49];
   private static final String[] f = new String[49];

   private V_(IM var1) {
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
      // 000: getstatic a/V_.a J
      // 003: ldc2_w 67495809484341
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 106575361494866
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 119572032186468
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 27213992075170
      // 01a: lxor
      // 01b: lstore 7
      // 01d: pop2
      // 01e: ldc2_w 4970104485589411145
      // 021: lload 1
      // 022: invokedynamic g (JJ)[I bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: aload 0
      // 028: getfield a/V_.this$0 La/IM;
      // 02b: ldc2_w 4969397576956377686
      // 02e: lload 1
      // 02f: invokedynamic þ (Ljava/lang/Object;JJ)La/Le; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 10
      // 036: aload 0
      // 037: getfield a/V_.this$0 La/IM;
      // 03a: ldc2_w 4968683621684848266
      // 03d: lload 1
      // 03e: invokedynamic þ (Ljava/lang/Object;JJ)La/Le; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: astore 11
      // 045: astore 9
      // 047: aload 0
      // 048: getfield a/V_.this$0 La/IM;
      // 04b: ldc2_w 4970696593041308383
      // 04e: lload 1
      // 04f: invokedynamic þ (Ljava/lang/Object;JJ)La/Le; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: astore 12
      // 056: aload 0
      // 057: getfield a/V_.this$0 La/IM;
      // 05a: ldc2_w 4969769218270127949
      // 05d: lload 1
      // 05e: invokedynamic þ (Ljava/lang/Object;JJ)La/Le; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: astore 13
      // 065: aload 0
      // 066: getfield a/V_.this$0 La/IM;
      // 069: ldc2_w 4970348946291017721
      // 06c: lload 1
      // 06d: invokedynamic þ (Ljava/lang/Object;JJ)La/Ln; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: astore 14
      // 074: aload 0
      // 075: aload 9
      // 077: ifnonnull 10d
      // 07a: getfield a/V_.this$0 La/IM;
      // 07d: ldc2_w 4970055235242151670
      // 080: lload 1
      // 081: invokedynamic L (Ljava/lang/Object;JJ)La/f; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ifnull 0ff
      // 089: goto 096
      // 08c: ldc2_w 4969823688030179728
      // 08f: lload 1
      // 090: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 10
      // 098: aload 9
      // 09a: ifnonnull 0bc
      // 09d: goto 0aa
      // 0a0: ldc2_w 4969823688030179728
      // 0a3: lload 1
      // 0a4: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: ifnull 0ff
      // 0ad: goto 0ba
      // 0b0: ldc2_w 4969823688030179728
      // 0b3: lload 1
      // 0b4: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 11
      // 0bc: aload 9
      // 0be: ifnonnull 0d3
      // 0c1: ifnull 0ff
      // 0c4: goto 0d1
      // 0c7: ldc2_w 4969823688030179728
      // 0ca: lload 1
      // 0cb: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: aload 12
      // 0d3: aload 9
      // 0d5: ifnonnull 0ea
      // 0d8: ifnull 0ff
      // 0db: goto 0e8
      // 0de: ldc2_w 4969823688030179728
      // 0e1: lload 1
      // 0e2: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 13
      // 0ea: ifnull 0ff
      // 0ed: aload 14
      // 0ef: ifnonnull 12a
      // 0f2: goto 0ff
      // 0f5: ldc2_w 4969823688030179728
      // 0f8: lload 1
      // 0f9: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 0
      // 100: goto 10d
      // 103: ldc2_w 4969823688030179728
      // 106: lload 1
      // 107: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: getfield a/V_.this$0 La/IM;
      // 110: lload 5
      // 112: bipush 1
      // 113: anewarray 87
      // 116: dup_x2
      // 117: dup_x2
      // 118: pop
      // 119: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11c: bipush 0
      // 11d: swap
      // 11e: aastore
      // 11f: ldc2_w 4969293290859672477
      // 122: lload 1
      // 123: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: bipush 0
      // 129: ireturn
      // 12a: aload 0
      // 12b: getfield a/V_.this$0 La/IM;
      // 12e: aload 10
      // 130: ldc2_w 4971233730720522355
      // 133: lload 1
      // 134: invokedynamic L (Ljava/lang/Object;JJ)F bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ldc2_w 4969901822812153150
      // 13c: lload 1
      // 13d: invokedynamic b (Ljava/lang/Object;FJJ)V bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: aload 0
      // 143: getfield a/V_.this$0 La/IM;
      // 146: aload 11
      // 148: ldc2_w 4971233730720522355
      // 14b: lload 1
      // 14c: invokedynamic L (Ljava/lang/Object;JJ)F bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: ldc2_w 4970213506741436562
      // 154: lload 1
      // 155: invokedynamic b (Ljava/lang/Object;FJJ)V bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: aload 0
      // 15b: getfield a/V_.this$0 La/IM;
      // 15e: lload 3
      // 15f: bipush 1
      // 160: anewarray 87
      // 163: dup_x2
      // 164: dup_x2
      // 165: pop
      // 166: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 169: bipush 0
      // 16a: swap
      // 16b: aastore
      // 16c: ldc2_w 4970742273525726893
      // 16f: lload 1
      // 170: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: istore 15
      // 177: aload 12
      // 179: aload 0
      // 17a: getfield a/V_.this$0 La/IM;
      // 17d: ldc2_w 4970838701784902816
      // 180: lload 1
      // 181: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: aload 9
      // 188: ifnonnull 19d
      // 18b: ifeq 1ae
      // 18e: goto 19b
      // 191: ldc2_w 4969823688030179728
      // 194: lload 1
      // 195: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: iload 15
      // 19d: ifeq 1ae
      // 1a0: fconst_1
      // 1a1: goto 1af
      // 1a4: ldc2_w 4969823688030179728
      // 1a7: lload 1
      // 1a8: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: athrow
      // 1ae: fconst_0
      // 1af: ldc2_w 4969165758934813708
      // 1b2: lload 1
      // 1b3: invokedynamic ª (JJ)La/vQ; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: ldc2_w 4970270193993397722
      // 1bb: lload 1
      // 1bc: invokedynamic L (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: aload 0
      // 1c2: getfield a/V_.this$0 La/IM;
      // 1c5: aload 12
      // 1c7: ldc2_w 4971233730720522355
      // 1ca: lload 1
      // 1cb: invokedynamic L (Ljava/lang/Object;JJ)F bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ldc2_w 4969508196185238952
      // 1d3: lload 1
      // 1d4: invokedynamic b (Ljava/lang/Object;FJJ)V bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: aload 0
      // 1da: aload 9
      // 1dc: ifnonnull 262
      // 1df: getfield a/V_.this$0 La/IM;
      // 1e2: fconst_0
      // 1e3: aload 13
      // 1e5: ldc2_w 4971233730720522355
      // 1e8: lload 1
      // 1e9: invokedynamic L (Ljava/lang/Object;JJ)F bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: invokestatic java/lang/Math.max (FF)F
      // 1f1: ldc2_w 4970363696852360658
      // 1f4: lload 1
      // 1f5: invokedynamic b (Ljava/lang/Object;FJJ)V bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: aload 0
      // 1fb: getfield a/V_.this$0 La/IM;
      // 1fe: aload 14
      // 200: ldc2_w 4969719382253540314
      // 203: lload 1
      // 204: invokedynamic L (Ljava/lang/Object;JJ)I bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: ldc2_w 4970445797111069703
      // 20c: lload 1
      // 20d: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: aload 0
      // 213: getfield a/V_.this$0 La/IM;
      // 216: lload 7
      // 218: bipush 1
      // 219: anewarray 87
      // 21c: dup_x2
      // 21d: dup_x2
      // 21e: pop
      // 21f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 222: bipush 0
      // 223: swap
      // 224: aastore
      // 225: ldc2_w 4969345683045826964
      // 228: lload 1
      // 229: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: aload 0
      // 22f: getfield a/V_.this$0 La/IM;
      // 232: ldc2_w 4969605089412641371
      // 235: lload 1
      // 236: invokedynamic þ (Ljava/lang/Object;JJ)La/M8; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: ldc2_w 4969950635549585998
      // 23e: lload 1
      // 23f: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: ifeq 2e5
      // 247: goto 254
      // 24a: ldc2_w 4969823688030179728
      // 24d: lload 1
      // 24e: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: athrow
      // 254: aload 0
      // 255: goto 262
      // 258: ldc2_w 4969823688030179728
      // 25b: lload 1
      // 25c: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: athrow
      // 262: getfield a/V_.this$0 La/IM;
      // 265: ldc2_w 4970213506741436562
      // 268: lload 1
      // 269: invokedynamic þ (Ljava/lang/Object;JJ)F bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: fconst_0
      // 26f: fcmpg
      // 270: aload 9
      // 272: ifnonnull 29d
      // 275: ifgt 2e5
      // 278: goto 285
      // 27b: ldc2_w 4969823688030179728
      // 27e: lload 1
      // 27f: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: athrow
      // 285: aload 11
      // 287: ldc2_w 4969538808156099008
      // 28a: lload 1
      // 28b: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: goto 29d
      // 293: ldc2_w 4969823688030179728
      // 296: lload 1
      // 297: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: athrow
      // 29d: aload 9
      // 29f: ifnonnull 2cc
      // 2a2: ifne 2e5
      // 2a5: goto 2b2
      // 2a8: ldc2_w 4969823688030179728
      // 2ab: lload 1
      // 2ac: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: athrow
      // 2b2: aload 0
      // 2b3: getfield a/V_.this$0 La/IM;
      // 2b6: ldc2_w 4970526019989342435
      // 2b9: lload 1
      // 2ba: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: goto 2cc
      // 2c2: ldc2_w 4969823688030179728
      // 2c5: lload 1
      // 2c6: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: athrow
      // 2cc: aload 9
      // 2ce: ifnonnull 2e2
      // 2d1: ifne 2e5
      // 2d4: goto 2e1
      // 2d7: ldc2_w 4969823688030179728
      // 2da: lload 1
      // 2db: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: athrow
      // 2e1: bipush 1
      // 2e2: goto 2e6
      // 2e5: bipush 0
      // 2e6: istore 16
      // 2e8: aload 9
      // 2ea: ifnonnull 37a
      // 2ed: iload 16
      // 2ef: ifeq 36b
      // 2f2: goto 2ff
      // 2f5: ldc2_w 4969823688030179728
      // 2f8: lload 1
      // 2f9: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: athrow
      // 2ff: aload 0
      // 300: getfield a/V_.this$0 La/IM;
      // 303: aload 9
      // 305: ifnonnull 36f
      // 308: goto 315
      // 30b: ldc2_w 4969823688030179728
      // 30e: lload 1
      // 30f: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: athrow
      // 315: ldc2_w 4968655661981369169
      // 318: lload 1
      // 319: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: ifeq 36b
      // 321: goto 32e
      // 324: ldc2_w 4969823688030179728
      // 327: lload 1
      // 328: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: athrow
      // 32e: aload 0
      // 32f: getfield a/V_.this$0 La/IM;
      // 332: sipush 3654
      // 335: ldc2_w 4354512221143864013
      // 338: lload 1
      // 339: lxor
      // 33a: invokedynamic p (IJ)I bsm=a/V_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33f: ldc2_w 4970526019989342435
      // 342: lload 1
      // 343: invokedynamic b (Ljava/lang/Object;ZJJ)V bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: aload 0
      // 349: getfield a/V_.this$0 La/IM;
      // 34c: ldc2_w 4968797307169493887
      // 34f: lload 1
      // 350: invokedynamic þ (Ljava/lang/Object;JJ)La/fL; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 355: ldc2_w 4970573408481681842
      // 358: lload 1
      // 359: invokedynamic L (Ljava/lang/Object;JJ)V bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: goto 36b
      // 361: ldc2_w 4969823688030179728
      // 364: lload 1
      // 365: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: athrow
      // 36b: aload 0
      // 36c: getfield a/V_.this$0 La/IM;
      // 36f: iload 16
      // 371: ldc2_w 4968655661981369169
      // 374: lload 1
      // 375: invokedynamic b (Ljava/lang/Object;ZJJ)V bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: aload 10
      // 37c: ldc2_w 4969538808156099008
      // 37f: lload 1
      // 380: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 385: dup
      // 386: istore 17
      // 388: aload 9
      // 38a: ifnonnull 3d1
      // 38d: ifne 3b4
      // 390: goto 39d
      // 393: ldc2_w 4969823688030179728
      // 396: lload 1
      // 397: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: athrow
      // 39d: iload 17
      // 39f: sipush 4543
      // 3a2: ldc2_w 1646441254409801013
      // 3a5: lload 1
      // 3a6: lxor
      // 3a7: invokedynamic p (IJ)I bsm=a/V_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: ixor
      // 3ad: istore 18
      // 3af: aload 9
      // 3b1: ifnull 56b
      // 3b4: iload 17
      // 3b6: sipush 32668
      // 3b9: ldc2_w 7714487404315697938
      // 3bc: lload 1
      // 3bd: lxor
      // 3be: invokedynamic p (IJ)I bsm=a/V_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: ixor
      // 3c4: goto 3d1
      // 3c7: ldc2_w 4969823688030179728
      // 3ca: lload 1
      // 3cb: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d0: athrow
      // 3d1: istore 18
      // 3d3: aload 9
      // 3d5: ifnull 56b
      // 3d8: aload 11
      // 3da: ldc2_w 4969538808156099008
      // 3dd: lload 1
      // 3de: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e3: aload 9
      // 3e5: ifnonnull 566
      // 3e8: goto 3f5
      // 3eb: ldc2_w 4969823688030179728
      // 3ee: lload 1
      // 3ef: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f4: athrow
      // 3f5: ifne 565
      // 3f8: goto 405
      // 3fb: ldc2_w 4969823688030179728
      // 3fe: lload 1
      // 3ff: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 404: athrow
      // 405: aload 12
      // 407: ldc2_w 4969538808156099008
      // 40a: lload 1
      // 40b: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: aload 9
      // 412: ifnonnull 566
      // 415: goto 422
      // 418: ldc2_w 4969823688030179728
      // 41b: lload 1
      // 41c: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: athrow
      // 422: ifne 565
      // 425: goto 432
      // 428: ldc2_w 4969823688030179728
      // 42b: lload 1
      // 42c: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: athrow
      // 432: aload 13
      // 434: ldc2_w 4969538808156099008
      // 437: lload 1
      // 438: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: aload 9
      // 43f: ifnonnull 489
      // 442: goto 44f
      // 445: ldc2_w 4969823688030179728
      // 448: lload 1
      // 449: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44e: athrow
      // 44f: dup
      // 450: istore 17
      // 452: ifne 46c
      // 455: iload 17
      // 457: sipush 10895
      // 45a: ldc2_w 1572033367184946695
      // 45d: lload 1
      // 45e: lxor
      // 45f: invokedynamic p (IJ)I bsm=a/V_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 464: ixor
      // 465: istore 18
      // 467: aload 9
      // 469: ifnull 56b
      // 46c: iload 17
      // 46e: sipush 1553
      // 471: ldc2_w 2226832721301183133
      // 474: lload 1
      // 475: lxor
      // 476: invokedynamic p (IJ)I bsm=a/V_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47b: ixor
      // 47c: goto 489
      // 47f: ldc2_w 4969823688030179728
      // 482: lload 1
      // 483: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 488: athrow
      // 489: istore 18
      // 48b: aload 9
      // 48d: ifnull 56b
      // 490: aload 14
      // 492: ldc2_w 4968859456596776185
      // 495: lload 1
      // 496: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49b: aload 9
      // 49d: ifnonnull 566
      // 4a0: goto 4ad
      // 4a3: ldc2_w 4969823688030179728
      // 4a6: lload 1
      // 4a7: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ac: athrow
      // 4ad: ifne 565
      // 4b0: goto 4bd
      // 4b3: ldc2_w 4969823688030179728
      // 4b6: lload 1
      // 4b7: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bc: athrow
      // 4bd: aload 0
      // 4be: getfield a/V_.this$0 La/IM;
      // 4c1: ldc2_w 4970838701784902816
      // 4c4: lload 1
      // 4c5: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ca: aload 9
      // 4cc: ifnonnull 516
      // 4cf: goto 4dc
      // 4d2: ldc2_w 4969823688030179728
      // 4d5: lload 1
      // 4d6: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4db: athrow
      // 4dc: dup
      // 4dd: istore 17
      // 4df: ifeq 4f9
      // 4e2: iload 17
      // 4e4: sipush 25637
      // 4e7: ldc2_w 1834026189475477674
      // 4ea: lload 1
      // 4eb: lxor
      // 4ec: invokedynamic p (IJ)I bsm=a/V_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f1: ixor
      // 4f2: istore 18
      // 4f4: aload 9
      // 4f6: ifnull 56b
      // 4f9: iload 17
      // 4fb: sipush 5423
      // 4fe: ldc2_w 772087375854995878
      // 501: lload 1
      // 502: lxor
      // 503: invokedynamic p (IJ)I bsm=a/V_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 508: ixor
      // 509: goto 516
      // 50c: ldc2_w 4969823688030179728
      // 50f: lload 1
      // 510: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 515: athrow
      // 516: istore 18
      // 518: aload 9
      // 51a: ifnull 56b
      // 51d: iload 15
      // 51f: aload 9
      // 521: ifnonnull 566
      // 524: goto 531
      // 527: ldc2_w 4969823688030179728
      // 52a: lload 1
      // 52b: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 530: athrow
      // 531: ifeq 565
      // 534: goto 541
      // 537: ldc2_w 4969823688030179728
      // 53a: lload 1
      // 53b: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 540: athrow
      // 541: iload 16
      // 543: aload 9
      // 545: ifnonnull 566
      // 548: goto 555
      // 54b: ldc2_w 4969823688030179728
      // 54e: lload 1
      // 54f: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 554: athrow
      // 555: ifeq 569
      // 558: goto 565
      // 55b: ldc2_w 4969823688030179728
      // 55e: lload 1
      // 55f: invokedynamic g (Ljava/lang/Object;JJ)La/Pl; bsm=a/V_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 564: athrow
      // 565: bipush 1
      // 566: goto 56a
      // 569: bipush 0
      // 56a: ireturn
      // 56b: iload 18
      // 56d: iload 17
      // 56f: ixor
      // 570: sipush 10895
      // 573: ldc2_w 1572033367184946695
      // 576: lload 1
      // 577: lxor
      // 578: invokedynamic p (IJ)I bsm=a/V_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57d: ixor
      // 57e: tableswitch 38 0 5 -238 -61 -25 -422 -97 -25
      // 5a4: aconst_null
      // 5a5: athrow
      // try (52 -> 60): 61 a/Pl
      // try (55 -> 68): 69 a/Pl
      // try (65 -> 74): 75 a/Pl
      // try (80 -> 83): 84 a/Pl
      // try (89 -> 92): 93 a/Pl
      // try (98 -> 101): 102 a/Pl
      // try (99 -> 107): 108 a/Pl
      // try (162 -> 171): 172 a/Pl
      // try (177 -> 180): 180 a/Pl
      // try (185 -> 246): 247 a/Pl
      // try (203 -> 252): 253 a/Pl
      // try (257 -> 266): 267 a/Pl
      // try (265 -> 275): 276 a/Pl
      // try (280 -> 283): 284 a/Pl
      // try (282 -> 293): 294 a/Pl
      // try (298 -> 301): 302 a/Pl
      // try (310 -> 314): 315 a/Pl
      // try (312 -> 323): 324 a/Pl
      // try (319 -> 332): 333 a/Pl
      // try (328 -> 355): 356 a/Pl
      // try (372 -> 375): 376 a/Pl
      // try (388 -> 397): 398 a/Pl
      // try (403 -> 411): 412 a/Pl
      // try (405 -> 417): 418 a/Pl
      // try (416 -> 428): 429 a/Pl
      // try (422 -> 434): 435 a/Pl
      // try (433 -> 445): 446 a/Pl
      // try (461 -> 470): 471 a/Pl
      // try (476 -> 484): 485 a/Pl
      // try (478 -> 490): 491 a/Pl
      // try (489 -> 502): 503 a/Pl
      // try (518 -> 527): 528 a/Pl
      // try (533 -> 538): 539 a/Pl
      // try (535 -> 544): 545 a/Pl
      // try (543 -> 552): 553 a/Pl
      // try (549 -> 558): 559 a/Pl
   }

   static {
      b();
      long var0 = a ^ 17577678130507L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[7];
      int var5 = 0;
      String var6 = "âi(ÂÏ8\u0016»Õ\u0018íû[`\u009cKO»³DøLØ½c©\u0088T |8\u0096Úa\u0081)\u009c\u0018û\u0082";
      int var7 = "âi(ÂÏ8\u0016»Õ\u0018íû[`\u009cKO»³DøLØ½c©\u0088T |8\u0096Úa\u0081)\u009c\u0018û\u0082".length();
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

                  var6 = "û\u001b\u008c¿t\u008dÛ<\u0088\u007fA\u00991N#x";
                  var7 = "û\u001b\u008c¿t\u008dÛ<\u0088\u007fA\u00991N#x".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22651;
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
         throw new RuntimeException("a/V_", var15);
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
         throw new RuntimeException("a/V_" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 32;
         case 1 -> 41;
         case 2 -> 57;
         case 3 -> 14;
         case 4 -> 2;
         case 5 -> 23;
         case 6 -> 42;
         case 7 -> 11;
         case 8 -> 59;
         case 9 -> 52;
         case 10 -> 53;
         case 11 -> 7;
         case 12 -> 39;
         case 13 -> 37;
         case 14 -> 15;
         case 15 -> 12;
         case 16 -> 0;
         case 17 -> 63;
         case 18 -> 45;
         case 19 -> 16;
         case 20 -> 27;
         case 21 -> 61;
         case 22 -> 48;
         case 23 -> 51;
         case 24 -> 30;
         case 25 -> 26;
         case 26 -> 56;
         case 27 -> 3;
         case 28 -> 29;
         case 29 -> 35;
         case 30 -> 62;
         case 31 -> 9;
         case 32 -> 1;
         case 33 -> 50;
         case 34 -> 8;
         case 35 -> 31;
         case 36 -> 47;
         case 37 -> 17;
         case 38 -> 5;
         case 39 -> 44;
         case 40 -> 28;
         case 41 -> 20;
         case 42 -> 21;
         case 43 -> 46;
         case 44 -> 33;
         case 45 -> 10;
         case 46 -> 49;
         case 47 -> 24;
         case 48 -> 22;
         case 49 -> 18;
         case 50 -> 6;
         case 51 -> 54;
         case 52 -> 4;
         case 53 -> 60;
         case 54 -> 19;
         case 55 -> 34;
         case 56 -> 40;
         case 57 -> 55;
         case 58 -> 13;
         case 59 -> 58;
         case 60 -> 36;
         case 61 -> 43;
         case 62 -> 38;
         default -> 25;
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
      e[0] = "Yt\\\u0004";
      e[1] = "%\u007f5{";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = "?\u0000+h";
      e[4] = "e\u00116H";
      e[5] = float.class;
      f[5] = "java/lang/Float";
      e[6] = int.class;
      f[6] = "java/lang/Integer";
      e[7] = "/'pf";
      e[8] = "9\u001b&br\u0004L;-mcK-5&fg\u0011Y";
      e[9] = void.class;
      f[9] = "java/lang/Void";
      e[10] = "n\u0005t\u000f";
      e[11] = "J=\r\u0015fk?\u001d\u0006\u001aw$^\u0013\r\u0011s~*";
      e[12] = "\u0015\u0016@{";
      e[13] = "Xe";
      e[14] = "\u0002Mg";
      e[15] = "VZ9";
      e[16] = "\u0015\t{k";
      e[17] = "_P\u007fZ";
      e[18] = "%,$\u001c\u000f~P\f/\u0013\u001e11\u0002$\u0018\u001akE";
      e[19] = "\u00147kNQt\u001f8z\u00010z\u00143~[";
      e[20] = "\u000b}ko'>P&nRz;2\u007f:)r?]:/8*";
      e[21] = "LvC\u001cGx\u0017-F!\u001aeut\u0007@O$\u00044\tBF";
      e[22] = "z+Z:jG=m\u0013m\u0007<@.\u0017c?C1n\u0019a6\u007f";
      e[23] = "\u0003V\"KA0X\r'v\u001cn:Vt\u001aI`P\u000b~H\u000e";
      e[24] = "hC+1\u0006\u0011-V:ig=Q\u0013,5_B S\"7V~";
      e[25] = "k+?H+r0p:uv|R+h\f+k7qv\u0018k";
      e[26] = "XzQ\u0011\u0019I\u001f<\u0018Ft\bbz\u001cF\u0005\u0017\t/\u000bJKq";
      e[27] = "R+Si\u000b\u0018\tpVTV;k,\u001b?\u0000\u0005\u000euV0K";
      e[28] = "^M=Tv$\u0005\u00168i>D\f\u0013<Q~*\\\u001cg\u0018FzV\f~\f6 \u0006\u0014ei";
      e[29] = "7sk}0\u001cl(n@m#\u000ev#%~\u001e3\"==;";
      e[30] = "?a#7Ycd:&\n\u0004g\u0006crq\fbi&g`T";
      e[31] = "M\u0001*E>\t\u0016Z/xVi\u001f_+@6\u0007OPp\t\u000eWE@i\u001d~\r\u0015Xrx";
      e[32] = "11o\n;E01p\u0010\u00001\u0001ja\u0015g\u000e?atMlu";
      e[33] = "\u0000\u0012^|o\"[I[A&BPD]:;+WI\u0018=_";
      e[34] = "FG0\u00043D\u0003R!\\RP\u007f\u0015$\u0018bR\u001aO:\f\"+\u0016H \u001b4L\u0003\u0010{\u001dR\u0015NT0\u0004\"O\u001eL+a";
      e[35] = "f\u0010EZN9=K@g\u0013h_\u0010\u0012\u001eN :J\f\n\u000e";
      e[36] = "f@2y\u0013\u0019~\u0014:f~L\f\u0015r}\u001bZ}\u001c'4\u000e%gD1a\u0001Tn\u0011xt~";
      e[37] = "~h\u0000L\u0014I%3\u0005qI@GjQ\nAH(/D\u001b\u0019";
      e[38] = "t\f^;\u0016X-AQpk`HEIaS\u00019\u0005GcZ=";
      e[39] = "z*1J\bT!q4wUhC*f\u000e\bM&px\u001aH";
      e[40] = "W\u007f/pVH\f$*M\u000byn}~6\u0003I\u00018k'[";
      e[41] = "]Y%NyX\u0000Sw\tIPf\tx\f2W\u0016S(\u0014)2";
      e[42] = "\f\u001cT;\tZWGQ\u0006Td5\u001e\u0010g\u0001\u0006D^\u001ee\b";
      e[43] = "\"c[Y\u0005My8^dt-p=Z\\\rC 2\u0001\u00155\u0014g9[XDTi;Rd";
      e[44] = "aD)\u001f\u001e\u007f:\u001f,\"C}XD~[\u001ef=\u001e`O^";
      e[45] = "B\u001e\u0005#>`\u0019E\u0000\u001ecA{\u001f\u0001/6mCXGfa";
      e[46] = "\u0005w\u0010\\D\u001e^,\u0015a\u0019;<uT\u0000LBM5Z\u0002E";
      e[47] = "U\rB\u001a\\\u0001\u000eVG'\u0001\u001al\n\u0006H\u001d\u0007\u0007_\u0011DS";
      e[48] = "\u0000)a\r|)E<pU\u001d\n9{u\u0011-?\\!k\u0005mF";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, V_.class.getClassLoader());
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
            var12 = f(1337722433260206L, 0L);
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
            var23 = f(1337722433260206L, 0L);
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
            var23 = f(1337722433260206L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 254 && var8 != 'b' && var8 != 170 && var8 != 216) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'g') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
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
         throw new RuntimeException("a/V_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
