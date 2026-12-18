package a;

import java.io.ByteArrayOutputStream;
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
import java.util.List;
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

class ae {
   private final CE4 K;
   private final ByteArrayOutputStream B;
   private final Map<String, Integer> y;
   private static final long a = odd.vT(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[76];
   private static final String[] f = new String[76];

   ae(long var1, CE4 var3) {
      var1 = a ^ var1;
      super();
      this.B = new ByteArrayOutputStream(a<"m">(24940, 6130112274009753027L ^ var1));
      this.y = new HashMap<>();
      this.K = var3;
   }

   byte[] K(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/ae.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 30275041832020
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 118740139556633
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 77233806614990
      // 025: lxor
      // 026: lstore 8
      // 028: dup2
      // 029: ldc2_w 12227199009563
      // 02c: lxor
      // 02d: lstore 10
      // 02f: dup2
      // 030: ldc2_w 8566338700569
      // 033: lxor
      // 034: lstore 12
      // 036: pop2
      // 037: aload 0
      // 038: lload 8
      // 03a: sipush 18792
      // 03d: ldc2_w 770549845679919711
      // 040: lload 2
      // 041: lxor
      // 042: invokedynamic m (IJ)I bsm=a/ae.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: bipush 2
      // 048: anewarray 4
      // 04b: dup_x1
      // 04c: swap
      // 04d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 050: bipush 1
      // 051: swap
      // 052: aastore
      // 053: dup_x2
      // 054: dup_x2
      // 055: pop
      // 056: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 059: bipush 0
      // 05a: swap
      // 05b: aastore
      // 05c: ldc2_w 6484074189117300672
      // 05f: lload 2
      // 060: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ldc2_w 6478179530050899773
      // 068: lload 2
      // 069: invokedynamic r (JJ)[Ljava/lang/String; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: aload 0
      // 06f: getfield a/ae.K La/CE4;
      // 072: ldc2_w 6477574313202282858
      // 075: lload 2
      // 076: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: invokeinterface java/util/Set.stream ()Ljava/util/stream/Stream; 1
      // 080: invokeinterface java/util/stream/Stream.sorted ()Ljava/util/stream/Stream; 1
      // 085: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 08a: astore 15
      // 08c: aload 0
      // 08d: aload 15
      // 08f: invokeinterface java/util/List.size ()I 1
      // 094: lload 8
      // 096: dup2_x1
      // 097: pop2
      // 098: bipush 2
      // 099: anewarray 4
      // 09c: dup_x1
      // 09d: swap
      // 09e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a1: bipush 1
      // 0a2: swap
      // 0a3: aastore
      // 0a4: dup_x2
      // 0a5: dup_x2
      // 0a6: pop
      // 0a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0aa: bipush 0
      // 0ab: swap
      // 0ac: aastore
      // 0ad: ldc2_w 6484074189117300672
      // 0b0: lload 2
      // 0b1: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: astore 14
      // 0b8: bipush 0
      // 0b9: istore 16
      // 0bb: iload 16
      // 0bd: aload 15
      // 0bf: invokeinterface java/util/List.size ()I 1
      // 0c4: if_icmpge 116
      // 0c7: aload 0
      // 0c8: getfield a/ae.y Ljava/util/Map;
      // 0cb: aload 15
      // 0cd: iload 16
      // 0cf: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0d4: checkcast java/lang/String
      // 0d7: iload 16
      // 0d9: bipush 1
      // 0da: iadd
      // 0db: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0de: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0e3: pop
      // 0e4: aload 14
      // 0e6: aload 0
      // 0e7: aload 15
      // 0e9: iload 16
      // 0eb: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0f0: checkcast java/lang/String
      // 0f3: lload 12
      // 0f5: bipush 2
      // 0f6: anewarray 4
      // 0f9: dup_x2
      // 0fa: dup_x2
      // 0fb: pop
      // 0fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ff: bipush 1
      // 100: swap
      // 101: aastore
      // 102: dup_x1
      // 103: swap
      // 104: bipush 0
      // 105: swap
      // 106: aastore
      // 107: ldc2_w 6478139660088534506
      // 10a: lload 2
      // 10b: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: iinc 16 1
      // 113: ifnull 0bb
      // 116: aload 15
      // 118: lconst_0
      // 119: lload 2
      // 11a: lcmp
      // 11b: ifgt 0e3
      // 11e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 123: astore 16
      // 125: aload 16
      // 127: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 12c: ifeq 2c0
      // 12f: aload 16
      // 131: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 136: checkcast java/lang/String
      // 139: astore 17
      // 13b: aload 0
      // 13c: getfield a/ae.K La/CE4;
      // 13f: aload 14
      // 141: ifnonnull 2ca
      // 144: aload 17
      // 146: ldc2_w 6484891955061686079
      // 149: lload 2
      // 14a: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)La/_A; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: ldc2_w 6477893952541360900
      // 152: lload 2
      // 153: invokedynamic D (Ljava/lang/Object;JJ)La/QR; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: astore 18
      // 15a: aload 0
      // 15b: aload 18
      // 15d: ldc2_w 6484221376289999509
      // 160: lload 2
      // 161: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: invokeinterface java/util/List.size ()I 1
      // 16b: lload 8
      // 16d: dup2_x1
      // 16e: pop2
      // 16f: bipush 2
      // 170: anewarray 4
      // 173: dup_x1
      // 174: swap
      // 175: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 178: bipush 1
      // 179: swap
      // 17a: aastore
      // 17b: dup_x2
      // 17c: dup_x2
      // 17d: pop
      // 17e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 181: bipush 0
      // 182: swap
      // 183: aastore
      // 184: ldc2_w 6484074189117300672
      // 187: lload 2
      // 188: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: aload 18
      // 18f: ldc2_w 6484221376289999509
      // 192: lload 2
      // 193: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 19d: astore 19
      // 19f: aload 19
      // 1a1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1a6: ifeq 22a
      // 1a9: aload 19
      // 1ab: lconst_1
      // 1ac: lload 2
      // 1ad: lcmp
      // 1ae: ifgt 26d
      // 1b1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1b6: checkcast a/FC
      // 1b9: astore 20
      // 1bb: aload 14
      // 1bd: aload 0
      // 1be: aload 20
      // 1c0: ldc2_w 6477011391824202692
      // 1c3: lload 2
      // 1c4: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: lload 12
      // 1cb: bipush 2
      // 1cc: anewarray 4
      // 1cf: dup_x2
      // 1d0: dup_x2
      // 1d1: pop
      // 1d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d5: bipush 1
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x1
      // 1d9: swap
      // 1da: bipush 0
      // 1db: swap
      // 1dc: aastore
      // 1dd: ldc2_w 6478139660088534506
      // 1e0: lload 2
      // 1e1: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: ifnonnull 25d
      // 1e9: aload 0
      // 1ea: aload 20
      // 1ec: ldc2_w 6476345513131806826
      // 1ef: lload 2
      // 1f0: invokedynamic D (Ljava/lang/Object;JJ)La/lR; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: lload 4
      // 1f7: bipush 2
      // 1f8: anewarray 4
      // 1fb: dup_x2
      // 1fc: dup_x2
      // 1fd: pop
      // 1fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 201: bipush 1
      // 202: swap
      // 203: aastore
      // 204: dup_x1
      // 205: swap
      // 206: bipush 0
      // 207: swap
      // 208: aastore
      // 209: ldc2_w 6476589918438282601
      // 20c: lload 2
      // 20d: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: aload 14
      // 214: ifnull 19f
      // 217: lload 2
      // 218: lconst_0
      // 219: lcmp
      // 21a: iflt 1bb
      // 21d: goto 22a
      // 220: ldc2_w 6484413264455161311
      // 223: lload 2
      // 224: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: athrow
      // 22a: aload 0
      // 22b: aload 18
      // 22d: ldc2_w 6484155795720235209
      // 230: lload 2
      // 231: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: invokeinterface java/util/List.size ()I 1
      // 23b: lload 8
      // 23d: dup2_x1
      // 23e: pop2
      // 23f: bipush 2
      // 240: anewarray 4
      // 243: dup_x1
      // 244: swap
      // 245: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 248: bipush 1
      // 249: swap
      // 24a: aastore
      // 24b: dup_x2
      // 24c: dup_x2
      // 24d: pop
      // 24e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 251: bipush 0
      // 252: swap
      // 253: aastore
      // 254: ldc2_w 6484074189117300672
      // 257: lload 2
      // 258: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: aload 18
      // 25f: ldc2_w 6484155795720235209
      // 262: lload 2
      // 263: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 26d: astore 19
      // 26f: aload 19
      // 271: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 276: ifeq 2b5
      // 279: aload 19
      // 27b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 280: checkcast java/lang/String
      // 283: astore 20
      // 285: aload 14
      // 287: ifnonnull 125
      // 28a: aload 0
      // 28b: aload 20
      // 28d: lload 12
      // 28f: bipush 2
      // 290: anewarray 4
      // 293: dup_x2
      // 294: dup_x2
      // 295: pop
      // 296: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 299: bipush 1
      // 29a: swap
      // 29b: aastore
      // 29c: dup_x1
      // 29d: swap
      // 29e: bipush 0
      // 29f: swap
      // 2a0: aastore
      // 2a1: ldc2_w 6478139660088534506
      // 2a4: lload 2
      // 2a5: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: lconst_1
      // 2ab: lload 2
      // 2ac: lcmp
      // 2ad: ifgt 13b
      // 2b0: aload 14
      // 2b2: ifnull 26f
      // 2b5: lconst_0
      // 2b6: lload 2
      // 2b7: lcmp
      // 2b8: ifge 125
      // 2bb: aload 14
      // 2bd: ifnull 125
      // 2c0: aload 0
      // 2c1: lconst_1
      // 2c2: lload 2
      // 2c3: lcmp
      // 2c4: ifgt 136
      // 2c7: getfield a/ae.K La/CE4;
      // 2ca: ldc2_w 6477377514607541899
      // 2cd: lload 2
      // 2ce: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: invokeinterface java/util/Set.stream ()Ljava/util/stream/Stream; 1
      // 2d8: invokeinterface java/util/stream/Stream.sorted ()Ljava/util/stream/Stream; 1
      // 2dd: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 2e2: astore 16
      // 2e4: aload 0
      // 2e5: aload 16
      // 2e7: invokeinterface java/util/List.size ()I 1
      // 2ec: lload 8
      // 2ee: dup2_x1
      // 2ef: pop2
      // 2f0: bipush 2
      // 2f1: anewarray 4
      // 2f4: dup_x1
      // 2f5: swap
      // 2f6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2f9: bipush 1
      // 2fa: swap
      // 2fb: aastore
      // 2fc: dup_x2
      // 2fd: dup_x2
      // 2fe: pop
      // 2ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 302: bipush 0
      // 303: swap
      // 304: aastore
      // 305: ldc2_w 6484074189117300672
      // 308: lload 2
      // 309: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: aload 16
      // 310: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 315: astore 17
      // 317: aload 17
      // 319: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 31e: ifeq 3c5
      // 321: aload 17
      // 323: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 328: checkcast java/lang/String
      // 32b: astore 18
      // 32d: aload 0
      // 32e: getfield a/ae.K La/CE4;
      // 331: aload 14
      // 333: ifnonnull 3cf
      // 336: aload 18
      // 338: ldc2_w 6477219816989854894
      // 33b: lload 2
      // 33c: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)La/C0k; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: ldc2_w 6484712826273168466
      // 344: lload 2
      // 345: invokedynamic D (Ljava/lang/Object;JJ)La/ti; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: astore 19
      // 34c: aload 14
      // 34e: aload 0
      // 34f: aload 18
      // 351: lload 12
      // 353: bipush 2
      // 354: anewarray 4
      // 357: dup_x2
      // 358: dup_x2
      // 359: pop
      // 35a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 35d: bipush 1
      // 35e: swap
      // 35f: aastore
      // 360: dup_x1
      // 361: swap
      // 362: bipush 0
      // 363: swap
      // 364: aastore
      // 365: ldc2_w 6478139660088534506
      // 368: lload 2
      // 369: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: aload 0
      // 36f: aload 19
      // 371: ldc2_w 6478038853865169925
      // 374: lload 2
      // 375: invokedynamic D (Ljava/lang/Object;JJ)La/lR; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: lload 4
      // 37c: bipush 2
      // 37d: anewarray 4
      // 380: dup_x2
      // 381: dup_x2
      // 382: pop
      // 383: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 386: bipush 1
      // 387: swap
      // 388: aastore
      // 389: dup_x1
      // 38a: swap
      // 38b: bipush 0
      // 38c: swap
      // 38d: aastore
      // 38e: ldc2_w 6476589918438282601
      // 391: lload 2
      // 392: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: aload 0
      // 398: aload 19
      // 39a: ldc2_w 6484534705406020787
      // 39d: lload 2
      // 39e: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: lload 10
      // 3a5: dup2_x1
      // 3a6: pop2
      // 3a7: bipush 2
      // 3a8: anewarray 4
      // 3ab: dup_x1
      // 3ac: swap
      // 3ad: bipush 1
      // 3ae: swap
      // 3af: aastore
      // 3b0: dup_x2
      // 3b1: dup_x2
      // 3b2: pop
      // 3b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b6: bipush 0
      // 3b7: swap
      // 3b8: aastore
      // 3b9: ldc2_w 6476637875655694878
      // 3bc: lload 2
      // 3bd: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: ifnull 317
      // 3c5: aload 0
      // 3c6: lload 2
      // 3c7: lconst_0
      // 3c8: lcmp
      // 3c9: iflt 328
      // 3cc: getfield a/ae.K La/CE4;
      // 3cf: ldc2_w 6477443612939265733
      // 3d2: lload 2
      // 3d3: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d8: invokeinterface java/util/Set.stream ()Ljava/util/stream/Stream; 1
      // 3dd: invokeinterface java/util/stream/Stream.sorted ()Ljava/util/stream/Stream; 1
      // 3e2: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 3e7: astore 17
      // 3e9: aload 0
      // 3ea: aload 17
      // 3ec: invokeinterface java/util/List.size ()I 1
      // 3f1: lload 8
      // 3f3: dup2_x1
      // 3f4: pop2
      // 3f5: bipush 2
      // 3f6: anewarray 4
      // 3f9: dup_x1
      // 3fa: swap
      // 3fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3fe: bipush 1
      // 3ff: swap
      // 400: aastore
      // 401: dup_x2
      // 402: dup_x2
      // 403: pop
      // 404: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 407: bipush 0
      // 408: swap
      // 409: aastore
      // 40a: ldc2_w 6484074189117300672
      // 40d: lload 2
      // 40e: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: aload 17
      // 415: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 41a: astore 18
      // 41c: aload 18
      // 41e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 423: ifeq 59d
      // 426: aload 18
      // 428: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 42d: checkcast java/lang/String
      // 430: astore 19
      // 432: aload 0
      // 433: getfield a/ae.K La/CE4;
      // 436: aload 14
      // 438: ifnonnull 5a9
      // 43b: aload 19
      // 43d: ldc2_w 6484677396186169168
      // 440: lload 2
      // 441: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Z2; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 446: ldc2_w 6477626238489338926
      // 449: lload 2
      // 44a: invokedynamic D (Ljava/lang/Object;JJ)La/C7; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44f: astore 20
      // 451: aload 0
      // 452: aload 19
      // 454: lload 12
      // 456: bipush 2
      // 457: anewarray 4
      // 45a: dup_x2
      // 45b: dup_x2
      // 45c: pop
      // 45d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 460: bipush 1
      // 461: swap
      // 462: aastore
      // 463: dup_x1
      // 464: swap
      // 465: bipush 0
      // 466: swap
      // 467: aastore
      // 468: ldc2_w 6478139660088534506
      // 46b: lload 2
      // 46c: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 471: aload 0
      // 472: aload 20
      // 474: ldc2_w 6484385355627996700
      // 477: lload 2
      // 478: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: invokeinterface java/util/List.size ()I 1
      // 482: lload 8
      // 484: dup2_x1
      // 485: pop2
      // 486: bipush 2
      // 487: anewarray 4
      // 48a: dup_x1
      // 48b: swap
      // 48c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 48f: bipush 1
      // 490: swap
      // 491: aastore
      // 492: dup_x2
      // 493: dup_x2
      // 494: pop
      // 495: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 498: bipush 0
      // 499: swap
      // 49a: aastore
      // 49b: ldc2_w 6484074189117300672
      // 49e: lload 2
      // 49f: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a4: aload 20
      // 4a6: ldc2_w 6484385355627996700
      // 4a9: lload 2
      // 4aa: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4af: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 4b4: astore 21
      // 4b6: aload 21
      // 4b8: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4bd: ifeq 567
      // 4c0: aload 21
      // 4c2: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4c7: checkcast a/rr
      // 4ca: astore 22
      // 4cc: aload 14
      // 4ce: lconst_0
      // 4cf: lload 2
      // 4d0: lcmp
      // 4d1: ifge 59a
      // 4d4: aload 0
      // 4d5: aload 22
      // 4d7: ldc2_w 6476249095393835167
      // 4da: lload 2
      // 4db: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e0: lload 12
      // 4e2: bipush 2
      // 4e3: anewarray 4
      // 4e6: dup_x2
      // 4e7: dup_x2
      // 4e8: pop
      // 4e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4ec: bipush 1
      // 4ed: swap
      // 4ee: aastore
      // 4ef: dup_x1
      // 4f0: swap
      // 4f1: bipush 0
      // 4f2: swap
      // 4f3: aastore
      // 4f4: ldc2_w 6478139660088534506
      // 4f7: lload 2
      // 4f8: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fd: ifnonnull 598
      // 500: aload 0
      // 501: aload 22
      // 503: ldc2_w 6477059212064818518
      // 506: lload 2
      // 507: invokedynamic D (Ljava/lang/Object;JJ)La/lR; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50c: lload 4
      // 50e: bipush 2
      // 50f: anewarray 4
      // 512: dup_x2
      // 513: dup_x2
      // 514: pop
      // 515: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 518: bipush 1
      // 519: swap
      // 51a: aastore
      // 51b: dup_x1
      // 51c: swap
      // 51d: bipush 0
      // 51e: swap
      // 51f: aastore
      // 520: ldc2_w 6476589918438282601
      // 523: lload 2
      // 524: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 529: aload 0
      // 52a: getfield a/ae.B Ljava/io/ByteArrayOutputStream;
      // 52d: aload 22
      // 52f: ldc2_w 6484768698676613577
      // 532: lload 2
      // 533: invokedynamic D (Ljava/lang/Object;JJ)Z bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 538: aload 14
      // 53a: ifnonnull 55b
      // 53d: goto 54a
      // 540: ldc2_w 6484413264455161311
      // 543: lload 2
      // 544: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 549: athrow
      // 54a: ifeq 55e
      // 54d: goto 55a
      // 550: ldc2_w 6484413264455161311
      // 553: lload 2
      // 554: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 559: athrow
      // 55a: bipush 1
      // 55b: goto 55f
      // 55e: bipush 0
      // 55f: invokevirtual java/io/ByteArrayOutputStream.write (I)V
      // 562: aload 14
      // 564: ifnull 4b6
      // 567: aload 0
      // 568: aload 20
      // 56a: ldc2_w 6476419235640115149
      // 56d: lload 2
      // 56e: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 573: lload 6
      // 575: dup2_x1
      // 576: pop2
      // 577: bipush 2
      // 578: anewarray 4
      // 57b: dup_x1
      // 57c: swap
      // 57d: bipush 1
      // 57e: swap
      // 57f: aastore
      // 580: dup_x2
      // 581: dup_x2
      // 582: pop
      // 583: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 586: bipush 0
      // 587: swap
      // 588: aastore
      // 589: ldc2_w 6477274637281281252
      // 58c: lload 2
      // 58d: lconst_0
      // 58e: lload 2
      // 58f: lcmp
      // 590: ifge 49f
      // 593: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 598: aload 14
      // 59a: ifnull 41c
      // 59d: aload 0
      // 59e: ldc2_w 1835974873484606749
      // 5a1: lload 2
      // 5a2: lcmp
      // 5a3: iflt 42d
      // 5a6: getfield a/ae.K La/CE4;
      // 5a9: ldc2_w 6477314148879110615
      // 5ac: lload 2
      // 5ad: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b2: invokeinterface java/util/Set.stream ()Ljava/util/stream/Stream; 1
      // 5b7: invokeinterface java/util/stream/Stream.sorted ()Ljava/util/stream/Stream; 1
      // 5bc: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 5c1: astore 18
      // 5c3: aload 0
      // 5c4: aload 18
      // 5c6: invokeinterface java/util/List.size ()I 1
      // 5cb: lload 8
      // 5cd: dup2_x1
      // 5ce: pop2
      // 5cf: bipush 2
      // 5d0: anewarray 4
      // 5d3: dup_x1
      // 5d4: swap
      // 5d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5d8: bipush 1
      // 5d9: swap
      // 5da: aastore
      // 5db: dup_x2
      // 5dc: dup_x2
      // 5dd: pop
      // 5de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5e1: bipush 0
      // 5e2: swap
      // 5e3: aastore
      // 5e4: ldc2_w 6484074189117300672
      // 5e7: lload 2
      // 5e8: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ed: aload 18
      // 5ef: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 5f4: astore 19
      // 5f6: aload 19
      // 5f8: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 5fd: ifeq 8bc
      // 600: aload 19
      // 602: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 607: checkcast java/lang/String
      // 60a: astore 20
      // 60c: aload 0
      // 60d: getfield a/ae.K La/CE4;
      // 610: aload 20
      // 612: ldc2_w 6476243219988100195
      // 615: lload 2
      // 616: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)La/PC; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61b: ldc2_w 6478254459464171422
      // 61e: lload 2
      // 61f: invokedynamic D (Ljava/lang/Object;JJ)La/ma; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 624: astore 21
      // 626: aload 0
      // 627: aload 14
      // 629: ifnonnull 8bd
      // 62c: aload 20
      // 62e: lload 12
      // 630: bipush 2
      // 631: anewarray 4
      // 634: dup_x2
      // 635: dup_x2
      // 636: pop
      // 637: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 63a: bipush 1
      // 63b: swap
      // 63c: aastore
      // 63d: dup_x1
      // 63e: swap
      // 63f: bipush 0
      // 640: swap
      // 641: aastore
      // 642: ldc2_w 6478139660088534506
      // 645: lload 2
      // 646: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64b: aload 0
      // 64c: aload 21
      // 64e: ldc2_w 6476761041084834709
      // 651: lload 2
      // 652: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 657: invokeinterface java/util/List.size ()I 1
      // 65c: lload 8
      // 65e: dup2_x1
      // 65f: pop2
      // 660: bipush 2
      // 661: anewarray 4
      // 664: dup_x1
      // 665: swap
      // 666: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 669: bipush 1
      // 66a: swap
      // 66b: aastore
      // 66c: dup_x2
      // 66d: dup_x2
      // 66e: pop
      // 66f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 672: bipush 0
      // 673: swap
      // 674: aastore
      // 675: ldc2_w 6484074189117300672
      // 678: lload 2
      // 679: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67e: aload 21
      // 680: ldc2_w 6476761041084834709
      // 683: lload 2
      // 684: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 689: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 68e: astore 22
      // 690: aload 22
      // 692: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 697: ifeq 741
      // 69a: aload 22
      // 69c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 6a1: checkcast a/CNr
      // 6a4: astore 23
      // 6a6: aload 0
      // 6a7: aload 23
      // 6a9: ldc2_w 6478411532724488076
      // 6ac: lload 2
      // 6ad: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b2: lload 12
      // 6b4: bipush 2
      // 6b5: anewarray 4
      // 6b8: dup_x2
      // 6b9: dup_x2
      // 6ba: pop
      // 6bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6be: bipush 1
      // 6bf: swap
      // 6c0: aastore
      // 6c1: dup_x1
      // 6c2: swap
      // 6c3: bipush 0
      // 6c4: swap
      // 6c5: aastore
      // 6c6: ldc2_w 6478139660088534506
      // 6c9: lload 2
      // 6ca: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6cf: lload 2
      // 6d0: lconst_0
      // 6d1: lcmp
      // 6d2: ifle 77c
      // 6d5: aload 0
      // 6d6: aload 14
      // 6d8: ifnonnull 74a
      // 6db: aload 23
      // 6dd: ldc2_w 6477994107229281551
      // 6e0: lload 2
      // 6e1: invokedynamic D (Ljava/lang/Object;JJ)La/lR; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e6: lload 4
      // 6e8: bipush 2
      // 6e9: anewarray 4
      // 6ec: dup_x2
      // 6ed: dup_x2
      // 6ee: pop
      // 6ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6f2: bipush 1
      // 6f3: swap
      // 6f4: aastore
      // 6f5: dup_x1
      // 6f6: swap
      // 6f7: bipush 0
      // 6f8: swap
      // 6f9: aastore
      // 6fa: ldc2_w 6476589918438282601
      // 6fd: lload 2
      // 6fe: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 703: aload 0
      // 704: getfield a/ae.B Ljava/io/ByteArrayOutputStream;
      // 707: aload 23
      // 709: ldc2_w 6476513955068961780
      // 70c: lload 2
      // 70d: invokedynamic D (Ljava/lang/Object;JJ)Z bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 712: aload 14
      // 714: ifnonnull 735
      // 717: goto 724
      // 71a: ldc2_w 6484413264455161311
      // 71d: lload 2
      // 71e: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 723: athrow
      // 724: ifeq 738
      // 727: goto 734
      // 72a: ldc2_w 6484413264455161311
      // 72d: lload 2
      // 72e: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 733: athrow
      // 734: bipush 1
      // 735: goto 739
      // 738: bipush 0
      // 739: invokevirtual java/io/ByteArrayOutputStream.write (I)V
      // 73c: aload 14
      // 73e: ifnull 690
      // 741: ldc2_w -7968493180716268683
      // 744: lload 2
      // 745: lcmp
      // 746: ifge 77c
      // 749: aload 0
      // 74a: aload 21
      // 74c: ldc2_w 6478355028019713986
      // 74f: lload 2
      // 750: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 755: invokeinterface java/util/List.size ()I 1
      // 75a: lload 8
      // 75c: dup2_x1
      // 75d: pop2
      // 75e: bipush 2
      // 75f: anewarray 4
      // 762: dup_x1
      // 763: swap
      // 764: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 767: bipush 1
      // 768: swap
      // 769: aastore
      // 76a: dup_x2
      // 76b: dup_x2
      // 76c: pop
      // 76d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 770: bipush 0
      // 771: swap
      // 772: aastore
      // 773: ldc2_w 6484074189117300672
      // 776: lload 2
      // 777: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77c: aload 21
      // 77e: ldc2_w 6478355028019713986
      // 781: lload 2
      // 782: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 787: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 78c: astore 22
      // 78e: aload 22
      // 790: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 795: ifeq 81d
      // 798: aload 22
      // 79a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 79f: checkcast a/Fn
      // 7a2: astore 23
      // 7a4: lload 2
      // 7a5: ldc2_w 9069786810241772186
      // 7a8: lcmp
      // 7a9: ifgt 850
      // 7ac: aload 0
      // 7ad: aload 14
      // 7af: ifnonnull 81e
      // 7b2: aload 23
      // 7b4: ldc2_w 6484284087532798936
      // 7b7: lload 2
      // 7b8: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7bd: lload 12
      // 7bf: bipush 2
      // 7c0: anewarray 4
      // 7c3: dup_x2
      // 7c4: dup_x2
      // 7c5: pop
      // 7c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c9: bipush 1
      // 7ca: swap
      // 7cb: aastore
      // 7cc: dup_x1
      // 7cd: swap
      // 7ce: bipush 0
      // 7cf: swap
      // 7d0: aastore
      // 7d1: ldc2_w 6478139660088534506
      // 7d4: lload 2
      // 7d5: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7da: aload 14
      // 7dc: aload 0
      // 7dd: aload 23
      // 7df: ldc2_w 6477782456036298115
      // 7e2: lload 2
      // 7e3: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e8: lload 10
      // 7ea: dup2_x1
      // 7eb: pop2
      // 7ec: bipush 2
      // 7ed: anewarray 4
      // 7f0: dup_x1
      // 7f1: swap
      // 7f2: bipush 1
      // 7f3: swap
      // 7f4: aastore
      // 7f5: dup_x2
      // 7f6: dup_x2
      // 7f7: pop
      // 7f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7fb: bipush 0
      // 7fc: swap
      // 7fd: aastore
      // 7fe: ldc2_w 6476637875655694878
      // 801: lload 2
      // 802: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 807: ifnull 78e
      // 80a: lconst_0
      // 80b: lload 2
      // 80c: lcmp
      // 80d: ifge 7ac
      // 810: goto 81d
      // 813: ldc2_w 6484413264455161311
      // 816: lload 2
      // 817: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81c: athrow
      // 81d: aload 0
      // 81e: aload 21
      // 820: ldc2_w 6477141410677465565
      // 823: lload 2
      // 824: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 829: invokeinterface java/util/List.size ()I 1
      // 82e: lload 8
      // 830: dup2_x1
      // 831: pop2
      // 832: bipush 2
      // 833: anewarray 4
      // 836: dup_x1
      // 837: swap
      // 838: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 83b: bipush 1
      // 83c: swap
      // 83d: aastore
      // 83e: dup_x2
      // 83f: dup_x2
      // 840: pop
      // 841: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 844: bipush 0
      // 845: swap
      // 846: aastore
      // 847: ldc2_w 6484074189117300672
      // 84a: lload 2
      // 84b: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 850: aload 21
      // 852: ldc2_w 6477141410677465565
      // 855: lload 2
      // 856: invokedynamic D (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 860: astore 22
      // 862: aload 22
      // 864: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 869: ifeq 8b1
      // 86c: aload 22
      // 86e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 873: aload 14
      // 875: ifnonnull 607
      // 878: checkcast a/eg
      // 87b: astore 23
      // 87d: aload 14
      // 87f: lconst_0
      // 880: lload 2
      // 881: lcmp
      // 882: ifge 8b9
      // 885: aload 0
      // 886: aload 23
      // 888: ldc2_w 6476862027622685124
      // 88b: lload 2
      // 88c: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 891: lload 12
      // 893: bipush 2
      // 894: anewarray 4
      // 897: dup_x2
      // 898: dup_x2
      // 899: pop
      // 89a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 89d: bipush 1
      // 89e: swap
      // 89f: aastore
      // 8a0: dup_x1
      // 8a1: swap
      // 8a2: bipush 0
      // 8a3: swap
      // 8a4: aastore
      // 8a5: ldc2_w 6478139660088534506
      // 8a8: lload 2
      // 8a9: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ae: ifnull 862
      // 8b1: lload 2
      // 8b2: lconst_1
      // 8b3: lcmp
      // 8b4: ifle 626
      // 8b7: aload 14
      // 8b9: ifnull 5f6
      // 8bc: aload 0
      // 8bd: getfield a/ae.B Ljava/io/ByteArrayOutputStream;
      // 8c0: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 8c3: areturn
      // try (210 -> 260): 265 java/lang/IllegalArgumentException
      // try (591 -> 651): 652 java/lang/IllegalArgumentException
      // try (620 -> 657): 658 java/lang/IllegalArgumentException
      // try (818 -> 878): 879 java/lang/IllegalArgumentException
      // try (848 -> 884): 885 java/lang/IllegalArgumentException
      // try (943 -> 995): 1000 java/lang/IllegalArgumentException
   }

   private void y(Object[] var1) {
      List var2 = (List)var1[1];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      long var5 = var3 ^ 125211291854037L;
      long var7 = var3 ^ 48754691680591L;
      String[] var10000 = b<"r">(-3357864958708971588L, var3);
      Object[] var10005 = new Object[]{null, var2.size()};
      var10005[0] = var7;
      b<"D">(this, var10005, -3351410985917081791L, var3);
      Iterator var10 = var2.iterator();
      String[] var9 = var10000;

      while (var10.hasNext()) {
         lR var11 = (lR)var10.next();
         b<"D">(this, new Object[]{var11, var5}, -3359665124533314072L, var3);
         if (var9 != null) {
            break;
         }
      }
   }

   private void j(Object[] var1) {
      long var2 = (Long)var1[0];
      List var4 = (List)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 18698351843543L;
      long var7 = var2 ^ 84349334066509L;
      long var9 = var2 ^ 14585575829914L;
      String[] var10000 = b<"r">(-1340920964109059138L, var2);
      Object[] var10005 = new Object[]{null, var4.size()};
      var10005[0] = var7;
      b<"D">(this, var10005, -1333340816262943933L, var2);
      Iterator var12 = var4.iterator();
      String[] var11 = var10000;

      while (var12.hasNext()) {
         Bn var13 = (Bn)var12.next();

         byte var10001;
         label34: {
            try {
               b<"D">(this, new Object[]{b<"D">(var13, -1340164833129471716L, var2), var9}, -1340397876031663767L, var2);
               var17 = this.B;
               if (b<"D">(var13, -1341594695810619166L, var2) == null) {
                  var10001 = 0;
                  break label34;
               }
            } catch (IllegalArgumentException var15) {
               throw b<"r">(var15, -1333548126229896868L, var2);
            }

            var10001 = 1;
         }

         try {
            var17.write(var10001);
            if (0L <= var2 && b<"D">(var13, -1341594695810619166L, var2) != null) {
               b<"D">(this, new Object[]{b<"D">(var13, -1341594695810619166L, var2), var5}, -1341383578132389398L, var2);
            }
         } catch (IllegalArgumentException var14) {
            throw b<"r">(var14, -1333548126229896868L, var2);
         }

         if (var11 != null) {
            break;
         }
      }
   }

   private void T(Object[] param1) {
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
      // 04: checkcast a/lR
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/ae.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w 66802827888128
      // 1e: lxor
      // 1f: lstore 5
      // 21: pop2
      // 22: ldc2_w 9090910617428830451
      // 25: lload 3
      // 26: invokedynamic r (JJ)[Ljava/lang/String; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: aload 0
      // 2c: getfield a/ae.B Ljava/io/ByteArrayOutputStream;
      // 2f: aload 2
      // 30: ldc2_w 9091387888414880097
      // 33: lload 3
      // 34: invokedynamic D (Ljava/lang/Object;JJ)La/f9; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: invokevirtual a/f9.ordinal ()I
      // 3c: invokevirtual java/io/ByteArrayOutputStream.write (I)V
      // 3f: astore 7
      // 41: aload 0
      // 42: aload 2
      // 43: aload 7
      // 45: ifnonnull 82
      // 48: ldc2_w 9093794116603420805
      // 4b: lload 3
      // 4c: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ifnonnull 6f
      // 54: goto 61
      // 57: ldc2_w 9093675285112844817
      // 5a: lload 3
      // 5b: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: bipush 0
      // 62: goto 88
      // 65: ldc2_w 9093675285112844817
      // 68: lload 3
      // 69: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: aload 0
      // 70: getfield a/ae.y Ljava/util/Map;
      // 73: aload 2
      // 74: ldc2_w 9093794116603420805
      // 77: lload 3
      // 78: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 82: checkcast java/lang/Integer
      // 85: invokevirtual java/lang/Integer.intValue ()I
      // 88: lload 5
      // 8a: dup2_x1
      // 8b: pop2
      // 8c: bipush 2
      // 8d: anewarray 4
      // 90: dup_x1
      // 91: swap
      // 92: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 95: bipush 1
      // 96: swap
      // 97: aastore
      // 98: dup_x2
      // 99: dup_x2
      // 9a: pop
      // 9b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9e: bipush 0
      // 9f: swap
      // a0: aastore
      // a1: ldc2_w 9093460207527639054
      // a4: lload 3
      // a5: invokedynamic D (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: aload 0
      // ab: getfield a/ae.B Ljava/io/ByteArrayOutputStream;
      // ae: aload 2
      // af: ldc2_w 9092629292068317825
      // b2: lload 3
      // b3: invokedynamic D (Ljava/lang/Object;JJ)Z bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: aload 7
      // ba: ifnonnull ce
      // bd: ifeq d1
      // c0: goto cd
      // c3: ldc2_w 9093675285112844817
      // c6: lload 3
      // c7: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: athrow
      // cd: bipush 1
      // ce: goto d2
      // d1: bipush 0
      // d2: invokevirtual java/io/ByteArrayOutputStream.write (I)V
      // d5: return
      // try (35 -> 43): 44 java/lang/IllegalArgumentException
      // try (39 -> 50): 50 java/lang/IllegalArgumentException
      // try (63 -> 93): 94 java/lang/IllegalArgumentException
   }

   private void L(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:16 from source 13_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:74)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:54)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:43)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:317)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 4
      // 16: pop
      // 17: getstatic a/ae.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: ldc2_w -886300118705592983
      // 20: lload 2
      // 21: invokedynamic r (JJ)[Ljava/lang/String; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: bipush 0
      // 27: istore 6
      // 29: astore 5
      // 2b: iload 6
      // 2d: sipush 20018
      // 30: ldc2_w 6073841727837830997
      // 33: lload 2
      // 34: lxor
      // 35: invokedynamic m (IJ)I bsm=a/ae.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: if_icmpge 5f
      // 3d: aload 0
      // 3e: getfield a/ae.B Ljava/io/ByteArrayOutputStream;
      // 41: iload 4
      // 43: iload 6
      // 45: iushr
      // 46: sipush 23150
      // 49: ldc2_w 1791956262817196815
      // 4c: lload 2
      // 4d: lxor
      // 4e: invokedynamic m (IJ)I bsm=a/ae.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: iand
      // 54: invokevirtual java/io/ByteArrayOutputStream.write (I)V
      // 57: aload 5
      // 59: iinc 6 8
      // 5c: ifnull 2b
      // 5f: lload 2
      // 60: lconst_0
      // 61: lcmp
      // 62: iflt 57
      // 65: return
   }

   private void A(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/ae.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 1685607709713514942
      // 15: lload 2
      // 16: invokedynamic r (JJ)[Ljava/lang/String; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 5
      // 1d: aload 5
      // 1f: aload 1
      // 20: bipush 0
      // 21: aaload
      // 22: checkcast java/lang/String
      // 25: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 28: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 2b: astore 6
      // 2d: ifnonnull a0
      // 30: aload 6
      // 32: arraylength
      // 33: sipush 17935
      // 36: ldc2_w 2179039444905137080
      // 39: lload 2
      // 3a: lxor
      // 3b: invokedynamic m (IJ)I bsm=a/ae.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: if_icmple 67
      // 43: goto 50
      // 46: ldc2_w 1692831465595214684
      // 49: lload 2
      // 4a: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: new java/lang/IllegalArgumentException
      // 53: dup
      // 54: aload 6
      // 56: arraylength
      // 57: pop
      // 58: aconst_null
      // 59: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 5c: athrow
      // 5d: ldc2_w 1692831465595214684
      // 60: lload 2
      // 61: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ae.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 0
      // 68: getfield a/ae.B Ljava/io/ByteArrayOutputStream;
      // 6b: aload 6
      // 6d: arraylength
      // 6e: sipush 23150
      // 71: ldc2_w 1791886533553917912
      // 74: lload 2
      // 75: lxor
      // 76: invokedynamic m (IJ)I bsm=a/ae.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: iand
      // 7c: invokevirtual java/io/ByteArrayOutputStream.write (I)V
      // 7f: aload 0
      // 80: getfield a/ae.B Ljava/io/ByteArrayOutputStream;
      // 83: aload 6
      // 85: arraylength
      // 86: sipush 16635
      // 89: ldc2_w 4872127081571980618
      // 8c: lload 2
      // 8d: lxor
      // 8e: invokedynamic m (IJ)I bsm=a/ae.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: iushr
      // 94: invokevirtual java/io/ByteArrayOutputStream.write (I)V
      // 97: aload 0
      // 98: getfield a/ae.B Ljava/io/ByteArrayOutputStream;
      // 9b: aload 6
      // 9d: invokevirtual java/io/ByteArrayOutputStream.writeBytes ([B)V
      // a0: return
      // try (24 -> 33): 34 java/lang/IllegalArgumentException
      // try (25 -> 46): 46 java/lang/IllegalArgumentException
   }

   static {
      a();
      long var0 = a ^ 69664620408637L;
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
      String var6 = "ãÑû\u001a~Üj\u0093÷\u000f29\u001a+cÀKÐhý\u0093÷>ýy\u009e\"iÙ\u0083\u009d\u009e";
      int var7 = "ãÑû\u001a~Üj\u0093÷\u000f29\u001a+cÀKÐhý\u0093÷>ýy\u009e\"iÙ\u0083\u009d\u009e".length();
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

                  var6 = "ç{zÌL\u0015 Ò¾i´eéMÛw";
                  var7 = "ç{zÌL\u0015 Ò¾i´eéMÛw".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17114;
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
         throw new RuntimeException("a/ae", var15);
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
         throw new RuntimeException("a/ae" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 16;
         case 1 -> 9;
         case 2 -> 38;
         case 3 -> 60;
         case 4 -> 30;
         case 5 -> 21;
         case 6 -> 27;
         case 7 -> 13;
         case 8 -> 49;
         case 9 -> 10;
         case 10 -> 12;
         case 11 -> 23;
         case 12 -> 55;
         case 13 -> 63;
         case 14 -> 2;
         case 15 -> 35;
         case 16 -> 36;
         case 17 -> 53;
         case 18 -> 4;
         case 19 -> 25;
         case 20 -> 6;
         case 21 -> 3;
         case 22 -> 41;
         case 23 -> 34;
         case 24 -> 42;
         case 25 -> 51;
         case 26 -> 11;
         case 27 -> 39;
         case 28 -> 8;
         case 29 -> 50;
         case 30 -> 61;
         case 31 -> 54;
         case 32 -> 40;
         case 33 -> 46;
         case 34 -> 33;
         case 35 -> 43;
         case 36 -> 57;
         case 37 -> 17;
         case 38 -> 14;
         case 39 -> 15;
         case 40 -> 0;
         case 41 -> 20;
         case 42 -> 29;
         case 43 -> 37;
         case 44 -> 1;
         case 45 -> 5;
         case 46 -> 24;
         case 47 -> 47;
         case 48 -> 59;
         case 49 -> 26;
         case 50 -> 22;
         case 51 -> 48;
         case 52 -> 44;
         case 53 -> 19;
         case 54 -> 32;
         case 55 -> 18;
         case 56 -> 56;
         case 57 -> 52;
         case 58 -> 28;
         case 59 -> 7;
         case 60 -> 31;
         case 61 -> 45;
         case 62 -> 62;
         default -> 58;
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
      e[0] = "+z\u001cm";
      e[1] = "\r-C?+\u000bx\rH0:D\u0019\u0003C;>\u001em";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "m]N*";
      e[4] = "\u001fP\\`;K\u0014_M/FS\u0007XDf";
      e[5] = "?t\u0012\u0002xYJT\u0019\ri\u0016+Z\u0012\u0006mL_";
      e[6] = "?C@\u001b";
      e[7] = "JwAN";
      e[8] = "\u001f\u001a/\b>2j:$\u0007/}\u0017\"7\u0000&4\u007f";
      e[9] = "S@\u0006G\u0001\u001c&`\rH\u0010SGn\u0006C\u0014\t3";
      e[10] = "BZx\u0019/6IUiVH6D^i\u0019m\u001bZ\\{\u0015d4\\~v\u001bd*\\Ra\u0016";
      e[11] = "\u007f\\<t\r";
      e[12] = "\u0006l5-r{\u0018d/b\u000fk\u0018";
      e[13] = "]Cf%";
      e[14] = "\u00126'\u0003";
      e[15] = "\u001ca+R";
      e[16] = "\\\tDbb-B\u0001^-\u00001E\u001c";
      e[17] = ":\u0010\u001a>";
      e[18] = ">\u001c\u00058";
      e[19] = "#}\u00066_";
      e[20] = "\u0015\f\u0016\u0002";
      e[21] = "\u000f\u0013#3";
      e[22] = "\u0016\u001eV4";
      e[23] = "\u0004&t\u0004";
      e[24] = "\u0005gye";
      e[25] = boolean.class;
      f[25] = "java/lang/Boolean";
      e[26] = "@&\u0019U#-5\u0006\u0012Z2bT\b\u0019Q68 ";
      e[27] = "Q\\C\"";
      e[28] = "S\u0002\u00187\u001c";
      e[29] = "w\td\u0017}K\u0002)o\u0018l\u0004c'd\u0013h^\u0017";
      e[30] = "\u001e\u0018A\u0014";
      e[31] = ";4\u001eS\u001a*0;\u000f\u001c{$;0\u000bF";
      e[32] = "?`\u0010fiI\u007fwT<\u000e|\u0000\"\u0002a\u007fDim\u000f729";
      e[33] = "dK;j,$$\\\u007f0K\u0010[\t)m:)2F$;wT";
      e[34] = "\u0002\t\u0011Y6|B\u001eU\u0003Qn=K\u0003^ qT\u0004\u000e\bm\f";
      e[35] = ")\u0012VS^\u001ei\u0005\u0012\t9\u000e\u0016PDTH\u0013\u007f\u001fI\u0002\u0005n";
      e[36] = "JJ\u0006\u0006my\u0019\u0016\n\n]\u007f{F\u000f\f&e\u0003\u001d\u0017\u00163\u0014";
      e[37] = "-'\u0016Ar\u0019+r\\G\r`SB\b\u00135Yv T\u0005jX\u0011";
      e[38] = "'3\u0010cqR\"cIf\u0012\u0018\u0001S\u001bnoW\"4M:qTN";
      e[39] = "pP\u0005:\u0006\u000e*\f\u001dfhc3aE}\u0016\\ \u0003\u0002fQHJ";
      e[40] = ")EC]FJ{V[\u000f~kBE^\u0007\u0017N+V\u0018\u0013\u0001!";
      e[41] = "_P\u0017V\u0004VW\u0004\u0018\u0017hTI:YO\u0012\nL\u0001_\u001aX\f3";
      e[42] = "h\u001aXa\bQ~\fSbr*Ut\u001e|\bXzO\u0018)B^\u0005";
      e[43] = "Q$}`\u0002\u0017\u0004`<Y${\u000en8b\u0017\u001bPb,;mB\t$.9V\u0018\u000efxY";
      e[44] = "\f\u0004{2\u0002/V\u000f-i~P1T(m\u000f-S\u0019*u\u001c\u0012";
      e[45] = "\u0012W\u007f.J-\u0018R\u007fr;\u001c|\u0007$2Yi\u0011\b-,JQ";
      e[46] = "%YIbS\u0010*PWqk\u0019w<Sm\u0016C'[\u00059\b@K";
      e[47] = "ZBk\u0016N\"R\u0016dW\"\u001fh(#\u0017\\)\\Jd\f\u001b=6";
      e[48] = "\u0003\u0003/\u0016R\tC\u0014kL5 <K-\tZ\u0013^\f6NNyROn\u001bD\u0005XJnG5";
      e[49] = "\u0005\u001c{'+{S\tu}\u0013\u001a-x!bm+\u0000\u001afy*?j";
      e[50] = "\u0006\u0010\rzh{\u001dWT1\u0006R *\to|1\u0019\u0011\u000f:67f";
      e[51] = "\u000b!o(TrP9u=%AXZf>X4V=0jF7:";
      e[52] = "y#9=\u0003gqw6|oLoI+,\u0016~*r: _=\u0015";
      e[53] = "qC\u0011.qf$\u0007P\u0017B\n.\tT,djp\u0005@u\u001e3)CBw%i.\u0001\u0014\u0017";
      e[54] = "=\u0019v@;#h]7y%ObS3B./<_'\u001bTve\u0019%\u0019o,b[sy";
      e[55] = "un\u001e>a#s;T8\u001eW2\u000b\u0004kgev0\u0015g.&I";
      e[56] = "tWGWa3{^YDY:p2]X$`vU\u000b\f:c\u001a";
      e[57] = "~$\"\u0013>4x-7\rT[gMf\u0016*cv/!\rmw\u001c";
      e[58] = "\u0005h1]\u001cI_4)\u0001r\u000e\u000fYw\u0002\bL@bqWBJ?";
      e[59] = "wdk)brl#2b\ff\\^i$ro}<.?5{\u0017";
      e[60] = "\u0014w\u0003wMIBb\r-u\u000f\u0002\u0013_*\u000fN\u0004(Y\u007fEH{";
      e[61] = "59\"g|h:0<tDa!\\8h9;7;n<'8[";
      e[62] = "h\u001fzbsL(\b>8\u0014EWWx}{V5\u0010c:o<5\u00035h,Ak\u00038r\u0014";
      e[63] = "Ndw7C\u0016\u001b 6\u000eNz\u0011.25V\u001aO\"&l,C\u0016d$n\u0017\u0019\u0011&r\u000e";
      e[64] = "H\u000eZ\u001b<\u001f\u001dJ\u001b\"\u0017s\u0017D\u001f\u0019)\u0013IH\u000b@SJ\u0010\u000e\tBh\u0010\u0017L_\"";
      e[65] = "Qv\u007fYW\u0012B0kO8;x\u000bp]EEVl&\t[F:";
      e[66] = "Z\u0005\u0016ni\u0000IC\u0002x\u0006)zx\u0019j{W]\u001fO>eT1";
      e[67] = "7\tDL\u0017O2Y\u001dIt: i\u001fQ\n\u001b4\u000bXJM\u000f^";
      e[68] = "8J2)\u000f\u0017cR(<~$71;?\u0003QeVmk\u001dR\t";
      e[69] = "#NK\\\u0016hv\n\ne\u0010\u0004 \u000b\u001e\t\u001a<g\t\u001e\u0002y; [\u001d\u0006A|\"[\u0016e";
      e[70] = "\u0004a\r\u0002ii\u0012w\u0006\u0001\u0013;\u0016\u000f\u001d\u0017nf\u0005hKCpei";
      e[71] = "0gi\"i;62#$\u0016^R\u0002)ghof`n|/{\f";
      e[72] = "\u001b\u000f4n/W[\u0018p4H`$G6q'MF\u0000-63'\u0015@9fxJF\u001c5jH";
      e[73] = "\u0010\u0006h=%}N\u0006e'\u001d`r\u00056,ezC\u0013 'f\u0000";
      e[74] = "\u001ei7|C?H|9&{\\+\r7)\u0002}N6&%K>q";
      e[75] = "Bf3QBK\u0002qw\u000b%d}.1NJQ\u001fi*\t^;\u0016\u007f,\u000f\u001dPDl4]%";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, ae.class.getClassLoader());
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
            var12 = b(2193795203605852L, 0L);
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
            var23 = b(2193795203605852L, 0L);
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
            var23 = b(2193795203605852L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'S' && var8 != 216 && var8 != 254 && var8 != 'c') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'D') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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
         throw new RuntimeException("a/ae" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
