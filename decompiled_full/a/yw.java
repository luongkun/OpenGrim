package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.ref.Cleaner.Cleanable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class yw implements AutoCloseable {
   final KI g;
   final long D;
   final i2[] W;
   final int[][] C;
   private final List<gM> S;
   private final Cleanable s;
   private final eQ o;
   private final AtomicReference<@Nullable Thread> R;
   private final List<Ws> e;
   private static final long a = odd.wT(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[54];
   private static final String[] h = new String[54];

   private yw(long param1, KI param3, long param4, eQ param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/yw.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w 114186746869375
      // 00b: lxor
      // 00c: lstore 7
      // 00e: pop2
      // 00f: aload 0
      // 010: invokespecial java/lang/Object.<init> ()V
      // 013: aload 0
      // 014: new java/util/concurrent/atomic/AtomicReference
      // 017: dup
      // 018: invokespecial java/util/concurrent/atomic/AtomicReference.<init> ()V
      // 01b: putfield a/yw.R Ljava/util/concurrent/atomic/AtomicReference;
      // 01e: ldc2_w -7269401078862569910
      // 021: lload 1
      // 022: invokedynamic á (JJ)[Ljava/lang/String; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: aload 0
      // 028: aload 3
      // 029: putfield a/yw.g La/KI;
      // 02c: aload 0
      // 02d: lload 4
      // 02f: putfield a/yw.D J
      // 032: aload 0
      // 033: aload 6
      // 035: putfield a/yw.o La/eQ;
      // 038: aload 6
      // 03a: ldc2_w -7272353263611959568
      // 03d: lload 1
      // 03e: invokedynamic Ó (Ljava/lang/Object;JJ)Ljava/lang/foreign/Arena; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: getstatic java/lang/foreign/ValueLayout.JAVA_INT Ljava/lang/foreign/ValueLayout$OfInt;
      // 046: invokeinterface java/lang/foreign/Arena.allocate (Ljava/lang/foreign/MemoryLayout;)Ljava/lang/foreign/MemorySegment; 2
      // 04b: astore 10
      // 04d: aload 6
      // 04f: bipush 2
      // 050: bipush 1
      // 051: anewarray 4
      // 054: dup_x1
      // 055: swap
      // 056: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 059: bipush 0
      // 05a: swap
      // 05b: aastore
      // 05c: ldc2_w -7272305279537628565
      // 05f: lload 1
      // 060: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: pop
      // 066: aload 6
      // 068: bipush 1
      // 069: lload 4
      // 06b: bipush 2
      // 06c: anewarray 4
      // 06f: dup_x2
      // 070: dup_x2
      // 071: pop
      // 072: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 075: bipush 1
      // 076: swap
      // 077: aastore
      // 078: dup_x1
      // 079: swap
      // 07a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07d: bipush 0
      // 07e: swap
      // 07f: aastore
      // 080: ldc2_w -7273051303214538898
      // 083: lload 1
      // 084: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: astore 9
      // 08b: aload 6
      // 08d: bipush 2
      // 08e: aload 10
      // 090: invokeinterface java/lang/foreign/MemorySegment.address ()J 1
      // 095: bipush 2
      // 096: anewarray 4
      // 099: dup_x2
      // 09a: dup_x2
      // 09b: pop
      // 09c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09f: bipush 1
      // 0a0: swap
      // 0a1: aastore
      // 0a2: dup_x1
      // 0a3: swap
      // 0a4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a7: bipush 0
      // 0a8: swap
      // 0a9: aastore
      // 0aa: ldc2_w -7273051303214538898
      // 0ad: lload 1
      // 0ae: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: aload 6
      // 0b5: bipush 0
      // 0b6: anewarray 4
      // 0b9: ldc2_w -7271488195149208988
      // 0bc: lload 1
      // 0bd: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: lstore 11
      // 0c4: aload 10
      // 0c6: getstatic java/lang/foreign/ValueLayout.JAVA_INT Ljava/lang/foreign/ValueLayout$OfInt;
      // 0c9: lconst_0
      // 0ca: invokeinterface java/lang/foreign/MemorySegment.get (Ljava/lang/foreign/ValueLayout$OfInt;J)I 4
      // 0cf: istore 13
      // 0d1: lload 11
      // 0d3: lconst_0
      // 0d4: lcmp
      // 0d5: aload 9
      // 0d7: ifnonnull 0ec
      // 0da: ifeq 0fc
      // 0dd: goto 0ea
      // 0e0: ldc2_w -7273240758659734288
      // 0e3: lload 1
      // 0e4: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: iload 13
      // 0ec: sipush 22957
      // 0ef: ldc2_w 1168017961912578466
      // 0f2: lload 1
      // 0f3: lxor
      // 0f4: invokedynamic x (IJ)I bsm=a/yw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: if_icmpge 10f
      // 0fc: new java/lang/IllegalArgumentException
      // 0ff: dup
      // 100: aconst_null
      // 101: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 104: athrow
      // 105: ldc2_w -7273240758659734288
      // 108: lload 1
      // 109: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: lload 11
      // 111: invokestatic java/lang/foreign/MemorySegment.ofAddress (J)Ljava/lang/foreign/MemorySegment;
      // 114: iload 13
      // 116: i2l
      // 117: invokeinterface java/lang/foreign/MemorySegment.reinterpret (J)Ljava/lang/foreign/MemorySegment; 3
      // 11c: invokeinterface java/lang/foreign/MemorySegment.asByteBuffer ()Ljava/nio/ByteBuffer; 1
      // 121: getstatic java/nio/ByteOrder.LITTLE_ENDIAN Ljava/nio/ByteOrder;
      // 124: invokevirtual java/nio/ByteBuffer.order (Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;
      // 127: astore 14
      // 129: aload 0
      // 12a: aload 14
      // 12c: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 12f: anewarray 191
      // 132: putfield a/yw.W [La/i2;
      // 135: bipush 0
      // 136: istore 15
      // 138: iload 15
      // 13a: aload 0
      // 13b: getfield a/yw.W [La/i2;
      // 13e: arraylength
      // 13f: if_icmpge 197
      // 142: aload 0
      // 143: getfield a/yw.W [La/i2;
      // 146: iload 15
      // 148: aload 14
      // 14a: lload 7
      // 14c: bipush 2
      // 14d: anewarray 4
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 156: bipush 1
      // 157: swap
      // 158: aastore
      // 159: dup_x1
      // 15a: swap
      // 15b: bipush 0
      // 15c: swap
      // 15d: aastore
      // 15e: ldc2_w -7272544626719426299
      // 161: lload 1
      // 162: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ldc2_w -7272427347005343081
      // 16a: lload 1
      // 16b: invokedynamic á (Ljava/lang/Object;JJ)La/i2; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: aastore
      // 171: lload 1
      // 172: lconst_0
      // 173: lcmp
      // 174: ifle 17f
      // 177: aload 9
      // 179: ifnonnull 19e
      // 17c: iinc 15 1
      // 17f: aload 9
      // 181: ifnull 138
      // 184: lconst_1
      // 185: lload 1
      // 186: lcmp
      // 187: ifge 171
      // 18a: goto 197
      // 18d: ldc2_w -7273240758659734288
      // 190: lload 1
      // 191: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: athrow
      // 197: aload 14
      // 199: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 19c: istore 15
      // 19e: new java/util/ArrayList
      // 1a1: dup
      // 1a2: iload 15
      // 1a4: invokespecial java/util/ArrayList.<init> (I)V
      // 1a7: astore 16
      // 1a9: bipush 0
      // 1aa: istore 17
      // 1ac: iload 17
      // 1ae: iload 15
      // 1b0: if_icmpge 2df
      // 1b3: aload 9
      // 1b5: lconst_1
      // 1b6: lload 1
      // 1b7: lcmp
      // 1b8: ifge 1d4
      // 1bb: ifnonnull 2ee
      // 1be: aload 14
      // 1c0: lload 7
      // 1c2: bipush 2
      // 1c3: anewarray 4
      // 1c6: dup_x2
      // 1c7: dup_x2
      // 1c8: pop
      // 1c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cc: bipush 1
      // 1cd: swap
      // 1ce: aastore
      // 1cf: dup_x1
      // 1d0: swap
      // 1d1: bipush 0
      // 1d2: swap
      // 1d3: aastore
      // 1d4: ldc2_w -7272544626719426299
      // 1d7: lload 1
      // 1d8: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: astore 18
      // 1df: aload 14
      // 1e1: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 1e4: istore 19
      // 1e6: iload 19
      // 1e8: ifge 1f9
      // 1eb: aconst_null
      // 1ec: goto 206
      // 1ef: ldc2_w -7273240758659734288
      // 1f2: lload 1
      // 1f3: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: athrow
      // 1f9: aload 3
      // 1fa: ldc2_w -7271465880578012279
      // 1fd: lload 1
      // 1fe: invokedynamic Ó (Ljava/lang/Object;JJ)[La/PC; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: iload 19
      // 205: aaload
      // 206: astore 20
      // 208: aload 14
      // 20a: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 20d: istore 21
      // 20f: aconst_null
      // 210: astore 22
      // 212: bipush 0
      // 213: istore 23
      // 215: iload 23
      // 217: iload 21
      // 219: if_icmpge 2b9
      // 21c: aload 14
      // 21e: lload 7
      // 220: bipush 2
      // 221: anewarray 4
      // 224: dup_x2
      // 225: dup_x2
      // 226: pop
      // 227: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22a: bipush 1
      // 22b: swap
      // 22c: aastore
      // 22d: dup_x1
      // 22e: swap
      // 22f: bipush 0
      // 230: swap
      // 231: aastore
      // 232: ldc2_w -7272544626719426299
      // 235: lload 1
      // 236: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: astore 24
      // 23d: aload 9
      // 23f: lconst_1
      // 240: lload 1
      // 241: lcmp
      // 242: ifge 2dc
      // 245: ifnonnull 2da
      // 248: aload 14
      // 24a: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 24d: pop
      // 24e: aload 9
      // 250: ldc2_w -8576290494874352832
      // 253: lload 1
      // 254: lcmp
      // 255: ifgt 2b6
      // 258: aload 14
      // 25a: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 25d: pop
      // 25e: ifnonnull 2b4
      // 261: goto 26e
      // 264: ldc2_w -7273240758659734288
      // 267: lload 1
      // 268: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: athrow
      // 26e: aload 14
      // 270: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 273: pop
      // 274: aload 14
      // 276: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 279: ifne 2b1
      // 27c: goto 289
      // 27f: ldc2_w -7273240758659734288
      // 282: lload 1
      // 283: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: athrow
      // 289: aload 22
      // 28b: aload 9
      // 28d: ifnonnull 2af
      // 290: goto 29d
      // 293: ldc2_w -7273240758659734288
      // 296: lload 1
      // 297: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: athrow
      // 29d: ifnonnull 2b1
      // 2a0: goto 2ad
      // 2a3: ldc2_w -7273240758659734288
      // 2a6: lload 1
      // 2a7: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: athrow
      // 2ad: aload 24
      // 2af: astore 22
      // 2b1: iinc 23 1
      // 2b4: aload 9
      // 2b6: ifnull 215
      // 2b9: aload 16
      // 2bb: lload 1
      // 2bc: lconst_1
      // 2bd: lcmp
      // 2be: ifle 2f7
      // 2c1: new a/gM
      // 2c4: dup
      // 2c5: aload 0
      // 2c6: iload 17
      // 2c8: aload 18
      // 2ca: aload 20
      // 2cc: aload 22
      // 2ce: invokespecial a/gM.<init> (La/yw;ILjava/lang/String;La/PC;Ljava/lang/String;)V
      // 2d1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2d6: pop
      // 2d7: iinc 17 1
      // 2da: aload 9
      // 2dc: ifnull 1ac
      // 2df: aload 14
      // 2e1: ldc2_w 6726887156136087516
      // 2e4: lload 1
      // 2e5: lcmp
      // 2e6: iflt 1c0
      // 2e9: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 2ec: istore 17
      // 2ee: new java/util/ArrayList
      // 2f1: dup
      // 2f2: iload 17
      // 2f4: invokespecial java/util/ArrayList.<init> (I)V
      // 2f7: astore 18
      // 2f9: bipush 0
      // 2fa: istore 19
      // 2fc: iload 19
      // 2fe: iload 17
      // 300: if_icmpge 36b
      // 303: aload 9
      // 305: ifnonnull 38c
      // 308: aload 18
      // 30a: new a/Ws
      // 30d: dup
      // 30e: aload 0
      // 30f: getfield a/yw.W [La/i2;
      // 312: aload 14
      // 314: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 317: aaload
      // 318: aload 0
      // 319: getfield a/yw.W [La/i2;
      // 31c: aload 14
      // 31e: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 321: aaload
      // 322: aload 0
      // 323: getfield a/yw.W [La/i2;
      // 326: aload 14
      // 328: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 32b: aaload
      // 32c: aload 0
      // 32d: getfield a/yw.W [La/i2;
      // 330: aload 14
      // 332: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 335: aaload
      // 336: aload 14
      // 338: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 33b: ifeq 359
      // 33e: goto 34b
      // 341: ldc2_w -7273240758659734288
      // 344: lload 1
      // 345: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: athrow
      // 34b: bipush 1
      // 34c: goto 35a
      // 34f: ldc2_w -7273240758659734288
      // 352: lload 1
      // 353: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: athrow
      // 359: bipush 0
      // 35a: invokespecial a/Ws.<init> (La/i2;La/i2;La/i2;La/i2;Z)V
      // 35d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 362: pop
      // 363: aload 9
      // 365: iinc 19 1
      // 368: ifnull 2fc
      // 36b: aload 0
      // 36c: aload 18
      // 36e: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 371: putfield a/yw.e Ljava/util/List;
      // 374: aload 0
      // 375: lconst_1
      // 376: lload 1
      // 377: lcmp
      // 378: ifge 424
      // 37b: aload 3
      // 37c: ldc2_w -7269514440839052877
      // 37f: lload 1
      // 380: invokedynamic Ó (Ljava/lang/Object;JJ)[La/_A; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 385: arraylength
      // 386: anewarray 246
      // 389: putfield a/yw.C [[I
      // 38c: bipush 0
      // 38d: istore 19
      // 38f: iload 19
      // 391: aload 0
      // 392: getfield a/yw.C [[I
      // 395: arraylength
      // 396: if_icmpge 3f9
      // 399: aload 9
      // 39b: ifnonnull 43f
      // 39e: aload 0
      // 39f: getfield a/yw.C [[I
      // 3a2: iload 19
      // 3a4: goto 3b1
      // 3a7: ldc2_w -7273240758659734288
      // 3aa: lload 1
      // 3ab: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: athrow
      // 3b1: aload 14
      // 3b3: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 3b6: newarray 10
      // 3b8: aastore
      // 3b9: bipush 0
      // 3ba: istore 20
      // 3bc: iload 20
      // 3be: aload 0
      // 3bf: getfield a/yw.C [[I
      // 3c2: iload 19
      // 3c4: aaload
      // 3c5: arraylength
      // 3c6: if_icmpge 3eb
      // 3c9: aload 0
      // 3ca: getfield a/yw.C [[I
      // 3cd: iload 19
      // 3cf: aload 9
      // 3d1: ifnonnull 3b1
      // 3d4: aaload
      // 3d5: iload 20
      // 3d7: aload 14
      // 3d9: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 3dc: iastore
      // 3dd: aload 9
      // 3df: lload 1
      // 3e0: lconst_0
      // 3e1: lcmp
      // 3e2: iflt 3f6
      // 3e5: iinc 20 1
      // 3e8: ifnull 3bc
      // 3eb: iinc 19 1
      // 3ee: lconst_1
      // 3ef: lload 1
      // 3f0: lcmp
      // 3f1: ifgt 3b9
      // 3f4: aload 9
      // 3f6: ifnull 38f
      // 3f9: lload 1
      // 3fa: lconst_0
      // 3fb: lcmp
      // 3fc: iflt 399
      // 3ff: aload 14
      // 401: invokevirtual java/nio/ByteBuffer.hasRemaining ()Z
      // 404: ifeq 41a
      // 407: new java/lang/IllegalArgumentException
      // 40a: dup
      // 40b: aconst_null
      // 40c: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 40f: athrow
      // 410: ldc2_w -7273240758659734288
      // 413: lload 1
      // 414: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 419: athrow
      // 41a: aload 0
      // 41b: aload 16
      // 41d: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 420: putfield a/yw.S Ljava/util/List;
      // 423: aload 0
      // 424: ldc2_w -7272498607186960377
      // 427: lload 1
      // 428: invokedynamic z (JJ)Ljava/lang/ref/Cleaner; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42d: aload 0
      // 42e: new a/az
      // 431: dup
      // 432: lload 4
      // 434: aload 6
      // 436: invokespecial a/az.<init> (JLa/eQ;)V
      // 439: invokevirtual java/lang/ref/Cleaner.register (Ljava/lang/Object;Ljava/lang/Runnable;)Ljava/lang/ref/Cleaner$Cleanable;
      // 43c: putfield a/yw.s Ljava/lang/ref/Cleaner$Cleanable;
      // 43f: return
      // try (106 -> 112): 113 java/lang/IllegalArgumentException
      // try (118 -> 129): 129 java/lang/IllegalArgumentException
      // try (154 -> 189): 194 java/lang/IllegalArgumentException
      // try (240 -> 244): 244 java/lang/IllegalArgumentException
      // try (285 -> 303): 304 java/lang/IllegalArgumentException
      // try (291 -> 314): 315 java/lang/IllegalArgumentException
      // try (308 -> 322): 323 java/lang/IllegalArgumentException
      // try (319 -> 328): 329 java/lang/IllegalArgumentException
      // try (373 -> 401): 402 java/lang/IllegalArgumentException
      // try (375 -> 408): 408 java/lang/IllegalArgumentException
      // try (442 -> 447): 448 java/lang/IllegalArgumentException
      // try (489 -> 501): 501 java/lang/IllegalArgumentException
   }

   public static yw I(wh param0, KI param1, String param2, sg param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/yw.a J
      // 003: ldc2_w 44807492810379
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 47355562732945
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 80015352494674
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: aload 0
      // 01b: aconst_null
      // 01c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 01f: pop
      // 020: aload 1
      // 021: aconst_null
      // 022: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 025: pop
      // 026: ldc2_w -52382839318873582
      // 029: lload 4
      // 02b: invokedynamic á (JJ)[Ljava/lang/String; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: aload 3
      // 031: aconst_null
      // 032: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 035: pop
      // 036: invokestatic java/util/HexFormat.of ()Ljava/util/HexFormat;
      // 039: aload 2
      // 03a: invokevirtual java/util/HexFormat.parseHex (Ljava/lang/CharSequence;)[B
      // 03d: astore 11
      // 03f: astore 10
      // 041: aload 11
      // 043: arraylength
      // 044: sipush 22406
      // 047: ldc2_w 2449404962696354770
      // 04a: lload 4
      // 04c: lxor
      // 04d: invokedynamic x (IJ)I bsm=a/yw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: if_icmpeq 06d
      // 055: new java/lang/IllegalArgumentException
      // 058: dup
      // 059: aload 11
      // 05b: arraylength
      // 05c: pop
      // 05d: aconst_null
      // 05e: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 061: athrow
      // 062: ldc2_w -51718558762286936
      // 065: lload 4
      // 067: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: invokestatic java/lang/foreign/Arena.ofShared ()Ljava/lang/foreign/Arena;
      // 070: astore 12
      // 072: aconst_null
      // 073: astore 13
      // 075: lconst_0
      // 076: lstore 14
      // 078: invokestatic java/lang/foreign/Arena.ofConfined ()Ljava/lang/foreign/Arena;
      // 07b: astore 16
      // 07d: new a/eQ
      // 080: dup
      // 081: aload 12
      // 083: lload 8
      // 085: invokespecial a/eQ.<init> (Ljava/lang/foreign/Arena;J)V
      // 088: astore 13
      // 08a: aload 16
      // 08c: getstatic java/lang/foreign/ValueLayout.JAVA_BYTE Ljava/lang/foreign/ValueLayout$OfByte;
      // 08f: aload 11
      // 091: invokeinterface java/lang/foreign/Arena.allocateFrom (Ljava/lang/foreign/ValueLayout$OfByte;[B)Ljava/lang/foreign/MemorySegment; 3
      // 096: astore 17
      // 098: aload 16
      // 09a: getstatic java/lang/foreign/ValueLayout.JAVA_INT Ljava/lang/foreign/ValueLayout$OfInt;
      // 09d: sipush 9781
      // 0a0: ldc2_w 3266251457314466400
      // 0a3: lload 4
      // 0a5: lxor
      // 0a6: invokedynamic x (IJ)I bsm=a/yw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: newarray 10
      // 0ad: dup
      // 0ae: bipush 0
      // 0af: aload 3
      // 0b0: ldc2_w -50083466311993913
      // 0b3: lload 4
      // 0b5: invokedynamic R (Ljava/lang/Object;JJ)I bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: iastore
      // 0bb: dup
      // 0bc: bipush 1
      // 0bd: aload 3
      // 0be: ldc2_w -51100885587002034
      // 0c1: lload 4
      // 0c3: invokedynamic R (Ljava/lang/Object;JJ)I bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: iastore
      // 0c9: dup
      // 0ca: bipush 2
      // 0cb: aload 3
      // 0cc: ldc2_w -51387925441609755
      // 0cf: lload 4
      // 0d1: invokedynamic R (Ljava/lang/Object;JJ)I bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: iastore
      // 0d7: dup
      // 0d8: bipush 3
      // 0d9: aload 3
      // 0da: ldc2_w -50729512201870788
      // 0dd: lload 4
      // 0df: invokedynamic R (Ljava/lang/Object;JJ)I bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: iastore
      // 0e5: dup
      // 0e6: bipush 4
      // 0e7: aload 3
      // 0e8: ldc2_w -51645408612540189
      // 0eb: lload 4
      // 0ed: invokedynamic R (Ljava/lang/Object;JJ)I bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: iastore
      // 0f3: dup
      // 0f4: bipush 5
      // 0f5: aload 3
      // 0f6: ldc2_w -51507980333764415
      // 0f9: lload 4
      // 0fb: invokedynamic R (Ljava/lang/Object;JJ)I bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: iastore
      // 101: invokeinterface java/lang/foreign/Arena.allocateFrom (Ljava/lang/foreign/ValueLayout$OfInt;[I)Ljava/lang/foreign/MemorySegment; 3
      // 106: astore 18
      // 108: aload 0
      // 109: aload 1
      // 10a: ldc2_w -52471868724263569
      // 10d: lload 4
      // 10f: invokedynamic Ó (Ljava/lang/Object;JJ)J bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: aload 17
      // 116: aload 18
      // 118: ldc2_w -49825521494011686
      // 11b: lload 4
      // 11d: invokedynamic R (Ljava/lang/Object;JLjava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: lstore 14
      // 124: lload 14
      // 126: lconst_0
      // 127: lcmp
      // 128: ifne 13f
      // 12b: new java/lang/IllegalArgumentException
      // 12e: dup
      // 12f: aconst_null
      // 130: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 133: athrow
      // 134: ldc2_w -51718558762286936
      // 137: lload 4
      // 139: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: athrow
      // 13f: new a/yw
      // 142: dup
      // 143: lload 6
      // 145: aload 1
      // 146: lload 14
      // 148: aload 13
      // 14a: invokespecial a/yw.<init> (JLa/KI;JLa/eQ;)V
      // 14d: astore 19
      // 14f: aload 16
      // 151: aload 10
      // 153: ifnonnull 169
      // 156: ifnull 16e
      // 159: goto 167
      // 15c: ldc2_w -51718558762286936
      // 15f: lload 4
      // 161: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: aload 16
      // 169: invokeinterface java/lang/foreign/Arena.close ()V 1
      // 16e: aload 19
      // 170: areturn
      // 171: astore 17
      // 173: aload 10
      // 175: ifnonnull 192
      // 178: aload 16
      // 17a: ifnull 19e
      // 17d: goto 18b
      // 180: ldc2_w -51718558762286936
      // 183: lload 4
      // 185: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: aload 16
      // 18d: invokeinterface java/lang/foreign/Arena.close ()V 1
      // 192: goto 19e
      // 195: astore 18
      // 197: aload 17
      // 199: aload 18
      // 19b: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 19e: aload 17
      // 1a0: athrow
      // 1a1: astore 16
      // 1a3: aload 13
      // 1a5: ifnull 22d
      // 1a8: lload 14
      // 1aa: lconst_0
      // 1ab: lcmp
      // 1ac: aload 10
      // 1ae: ifnonnull 24c
      // 1b1: goto 1bf
      // 1b4: ldc2_w -51718558762286936
      // 1b7: lload 4
      // 1b9: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: ifeq 22d
      // 1c2: goto 1d0
      // 1c5: ldc2_w -51718558762286936
      // 1c8: lload 4
      // 1ca: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: athrow
      // 1d0: aload 13
      // 1d2: bipush 1
      // 1d3: bipush 1
      // 1d4: anewarray 4
      // 1d7: dup_x1
      // 1d8: swap
      // 1d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1dc: bipush 0
      // 1dd: swap
      // 1de: aastore
      // 1df: ldc2_w -50783354266952141
      // 1e2: lload 4
      // 1e4: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: pop
      // 1ea: aload 13
      // 1ec: bipush 1
      // 1ed: lload 14
      // 1ef: bipush 2
      // 1f0: anewarray 4
      // 1f3: dup_x2
      // 1f4: dup_x2
      // 1f5: pop
      // 1f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f9: bipush 1
      // 1fa: swap
      // 1fb: aastore
      // 1fc: dup_x1
      // 1fd: swap
      // 1fe: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 201: bipush 0
      // 202: swap
      // 203: aastore
      // 204: ldc2_w -51529223861896394
      // 207: lload 4
      // 209: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: aload 13
      // 210: bipush 0
      // 211: anewarray 4
      // 214: ldc2_w -49966012447914436
      // 217: lload 4
      // 219: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: pop2
      // 21f: goto 22d
      // 222: ldc2_w -51718558762286936
      // 225: lload 4
      // 227: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: athrow
      // 22d: aload 12
      // 22f: aload 10
      // 231: ifnonnull 251
      // 234: invokeinterface java/lang/foreign/Arena.scope ()Ljava/lang/foreign/MemorySegment$Scope; 1
      // 239: invokeinterface java/lang/foreign/MemorySegment$Scope.isAlive ()Z 1
      // 23e: goto 24c
      // 241: ldc2_w -51718558762286936
      // 244: lload 4
      // 246: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: athrow
      // 24c: ifeq 256
      // 24f: aload 12
      // 251: invokeinterface java/lang/foreign/Arena.close ()V 1
      // 256: aload 16
      // 258: athrow
      // try (136 -> 145): 145 java/lang/Throwable
      // try (34 -> 50): 50 java/lang/Throwable
      // try (62 -> 157): 170 java/lang/Throwable
      // try (157 -> 161): 162 java/lang/Throwable
      // try (180 -> 182): 183 java/lang/Throwable
      // try (60 -> 168): 189 java/lang/RuntimeException
      // try (60 -> 168): 189 java/lang/Error
      // try (171 -> 175): 176 java/lang/Throwable
      // try (170 -> 189): 189 java/lang/RuntimeException
      // try (170 -> 189): 189 java/lang/Error
      // try (190 -> 197): 198 java/lang/Throwable
      // try (192 -> 203): 204 java/lang/Throwable
      // try (202 -> 250): 251 java/lang/Throwable
      // try (255 -> 260): 261 java/lang/Throwable
   }

   public @Nullable gM W(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/yw.a J
      // 03: ldc2_w 82960381906912
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4166245653087042695
      // 0b: lload 2
      // 0c: invokedynamic á (JJ)[Ljava/lang/String; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/yw.S Ljava/util/List;
      // 15: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1a: astore 5
      // 1c: astore 4
      // 1e: aload 5
      // 20: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 25: ifeq 6d
      // 28: aload 5
      // 2a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2f: checkcast a/gM
      // 32: astore 6
      // 34: aload 6
      // 36: aload 4
      // 38: ifnonnull 67
      // 3b: ldc2_w -4169936727426220674
      // 3e: lload 2
      // 3f: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: aload 1
      // 45: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 48: ifeq 68
      // 4b: goto 58
      // 4e: ldc2_w -4169451937956824637
      // 51: lload 2
      // 52: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 6
      // 5a: goto 67
      // 5d: ldc2_w -4169451937956824637
      // 60: lload 2
      // 61: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: areturn
      // 68: aload 4
      // 6a: ifnull 1e
      // 6d: aconst_null
      // 6e: areturn
      // try (19 -> 28): 29 java/lang/IllegalArgumentException
      // try (22 -> 34): 35 java/lang/IllegalArgumentException
   }

   public List<gM> B() {
      return this.S;
   }

   @Override
   public void close() {
      long var1 = a ^ 19728069446196L;
      int var3 = (int)((var1 ^ 35130722514188L) >>> 56);
      long var4 = (var1 ^ 35130722514188L) << 8 >>> 8;
      byte var10001 = (byte)var3;
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = Integer.valueOf(var10001);
      b<"R">(this, var10004, -8936770497407336244L, var1);
      this.s.clean();
   }

   void Y(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      int var4 = (int)((var2 ^ 120295552188268L) >>> 56);
      long var5 = (var2 ^ 120295552188268L) << 8 >>> 8;

      try {
         byte var10001 = (byte)var4;
         Object[] var10004 = new Object[]{null, var5};
         var10004[0] = Integer.valueOf(var10001);
         b<"R">(this, var10004, 691940324393863852L, var2);
         if (!b<"Ó">(this.o, 690214820429247607L, var2).scope().isAlive()) {
            throw new IllegalStateException((String)null);
         }
      } catch (IllegalArgumentException var7) {
         throw b<"á">(var7, 691031601518556791L, var2);
      }
   }

   private void y(Object[] var1) {
      int var4 = (Integer)var1[0];
      long var2 = (Long)var1[1];
      long var5 = ((long)var4 << 56 | var2 << 8 >>> 8) ^ a;
      String[] var10000 = b<"á">(4557620730794064488L, var5);
      Thread var8 = Thread.currentThread();
      Thread var9 = this.R.get();
      String[] var7 = var10000;

      label28: {
         label27: {
            try {
               var12 = var9;
               if (var7 != null) {
                  break label28;
               }

               if (var9 != null) {
                  break label27;
               }
            } catch (IllegalArgumentException var11) {
               throw b<"á">(var11, 4553789872788209874L, var5);
            }

            this.R.compareAndSet(null, var8);
            var9 = this.R.get();
         }

         var12 = var9;
      }

      try {
         if (var12 != var8) {
            throw new IllegalStateException((String)null);
         }
      } catch (IllegalArgumentException var10) {
         throw b<"á">(var10, 4553789872788209874L, var5);
      }
   }

   Ws R(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 8
      // 00c: dup
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 5
      // 017: dup
      // 018: bipush 2
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 9
      // 022: dup
      // 023: bipush 0
      // 024: aaload
      // 025: checkcast java/lang/Integer
      // 028: invokevirtual java/lang/Integer.intValue ()I
      // 02b: istore 3
      // 02c: dup
      // 02d: bipush 6
      // 02f: aaload
      // 030: checkcast java/lang/Boolean
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: istore 2
      // 037: dup
      // 038: bipush 1
      // 039: aaload
      // 03a: checkcast java/lang/Integer
      // 03d: invokevirtual java/lang/Integer.intValue ()I
      // 040: istore 4
      // 042: dup
      // 043: bipush 5
      // 044: aaload
      // 045: checkcast java/lang/Integer
      // 048: invokevirtual java/lang/Integer.intValue ()I
      // 04b: istore 7
      // 04d: pop
      // 04e: iload 3
      // 04f: i2l
      // 050: bipush 48
      // 052: lshl
      // 053: lload 5
      // 055: bipush 16
      // 057: lshl
      // 058: bipush 16
      // 05a: lushr
      // 05b: lor
      // 05c: getstatic a/yw.a J
      // 05f: lxor
      // 060: lstore 10
      // 062: ldc2_w 3463437981091214663
      // 065: lload 10
      // 067: invokedynamic á (JJ)[Ljava/lang/String; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: aload 0
      // 06d: getfield a/yw.W [La/i2;
      // 070: iload 4
      // 072: aaload
      // 073: astore 13
      // 075: aload 0
      // 076: getfield a/yw.W [La/i2;
      // 079: iload 9
      // 07b: aaload
      // 07c: astore 14
      // 07e: aload 0
      // 07f: getfield a/yw.W [La/i2;
      // 082: iload 8
      // 084: aaload
      // 085: astore 15
      // 087: aload 0
      // 088: getfield a/yw.W [La/i2;
      // 08b: iload 7
      // 08d: aaload
      // 08e: astore 16
      // 090: aload 0
      // 091: getfield a/yw.e Ljava/util/List;
      // 094: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 099: astore 17
      // 09b: astore 12
      // 09d: aload 17
      // 09f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a4: ifeq 1ba
      // 0a7: aload 17
      // 0a9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ae: checkcast a/Ws
      // 0b1: astore 18
      // 0b3: aload 18
      // 0b5: lload 5
      // 0b7: lconst_0
      // 0b8: lcmp
      // 0b9: iflt 0ee
      // 0bc: aload 12
      // 0be: ifnonnull 0ee
      // 0c1: ldc2_w 3466084113406689685
      // 0c4: lload 10
      // 0c6: invokedynamic R (Ljava/lang/Object;JJ)La/i2; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: aload 13
      // 0cd: if_acmpne 1b5
      // 0d0: goto 0de
      // 0d3: ldc2_w 3466995823042498557
      // 0d6: lload 10
      // 0d8: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 18
      // 0e0: goto 0ee
      // 0e3: ldc2_w 3466995823042498557
      // 0e6: lload 10
      // 0e8: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 12
      // 0f0: lload 5
      // 0f2: ldc2_w 7251166830712541284
      // 0f5: lcmp
      // 0f6: ifge 12b
      // 0f9: ifnonnull 129
      // 0fc: ldc2_w 3466858892329584677
      // 0ff: lload 10
      // 101: invokedynamic R (Ljava/lang/Object;JJ)La/i2; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: aload 14
      // 108: if_acmpne 1b5
      // 10b: goto 119
      // 10e: ldc2_w 3466995823042498557
      // 111: lload 10
      // 113: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: aload 18
      // 11b: goto 129
      // 11e: ldc2_w 3466995823042498557
      // 121: lload 10
      // 123: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: aload 12
      // 12b: ifnonnull 164
      // 12e: ldc2_w 3466805258743925890
      // 131: lload 10
      // 133: invokedynamic R (Ljava/lang/Object;JJ)La/i2; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: aload 15
      // 13a: if_acmpne 1b5
      // 13d: goto 14b
      // 140: ldc2_w 3466995823042498557
      // 143: lload 10
      // 145: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: athrow
      // 14b: aload 18
      // 14d: iload 3
      // 14e: iflt 183
      // 151: aload 12
      // 153: ifnonnull 183
      // 156: goto 164
      // 159: ldc2_w 3466995823042498557
      // 15c: lload 10
      // 15e: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: ldc2_w 3467026968553540646
      // 167: lload 10
      // 169: invokedynamic R (Ljava/lang/Object;JJ)La/i2; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: aload 16
      // 170: if_acmpne 1b5
      // 173: aload 18
      // 175: goto 183
      // 178: ldc2_w 3466995823042498557
      // 17b: lload 10
      // 17d: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: aload 12
      // 185: ifnonnull 1b4
      // 188: ldc2_w 3466200658416448642
      // 18b: lload 10
      // 18d: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: iload 2
      // 193: if_icmpne 1b5
      // 196: goto 1a4
      // 199: ldc2_w 3466995823042498557
      // 19c: lload 10
      // 19e: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: athrow
      // 1a4: aload 18
      // 1a6: goto 1b4
      // 1a9: ldc2_w 3466995823042498557
      // 1ac: lload 10
      // 1ae: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: athrow
      // 1b4: areturn
      // 1b5: aload 12
      // 1b7: ifnull 09d
      // 1ba: new java/lang/IllegalArgumentException
      // 1bd: dup
      // 1be: aconst_null
      // 1bf: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 1c2: iload 3
      // 1c3: iflt 0ae
      // 1c6: athrow
      // try (92 -> 104): 105 java/lang/IllegalArgumentException
      // try (99 -> 110): 111 java/lang/IllegalArgumentException
      // try (115 -> 126): 127 java/lang/IllegalArgumentException
      // try (121 -> 132): 133 java/lang/IllegalArgumentException
      // try (137 -> 144): 145 java/lang/IllegalArgumentException
      // try (139 -> 154): 155 java/lang/IllegalArgumentException
      // try (159 -> 165): 166 java/lang/IllegalArgumentException
      // try (170 -> 177): 178 java/lang/IllegalArgumentException
      // try (172 -> 183): 184 java/lang/IllegalArgumentException
   }

   private static String P(Object[] param0) {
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
      // 04: checkcast java/nio/ByteBuffer
      // 07: astore 1
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: pop
      // 13: getstatic a/yw.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w 7254079496092967420
      // 1c: lload 2
      // 1d: invokedynamic á (JJ)[Ljava/lang/String; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 1
      // 23: invokevirtual java/nio/ByteBuffer.getInt ()I
      // 26: istore 5
      // 28: astore 4
      // 2a: iload 5
      // 2c: aload 4
      // 2e: ifnonnull 43
      // 31: iflt 5c
      // 34: goto 41
      // 37: ldc2_w 7252500696760539974
      // 3a: lload 2
      // 3b: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: iload 5
      // 43: aload 4
      // 45: ifnonnull 71
      // 48: aload 1
      // 49: invokevirtual java/nio/ByteBuffer.remaining ()I
      // 4c: if_icmple 6f
      // 4f: goto 5c
      // 52: ldc2_w 7252500696760539974
      // 55: lload 2
      // 56: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: new java/lang/IllegalArgumentException
      // 5f: dup
      // 60: aconst_null
      // 61: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 64: athrow
      // 65: ldc2_w 7252500696760539974
      // 68: lload 2
      // 69: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yw.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: iload 5
      // 71: newarray 8
      // 73: astore 6
      // 75: aload 1
      // 76: aload 6
      // 78: invokevirtual java/nio/ByteBuffer.get ([B)Ljava/nio/ByteBuffer;
      // 7b: pop
      // 7c: new java/lang/String
      // 7f: dup
      // 80: aload 6
      // 82: getstatic java/nio/charset/StandardCharsets.UTF_8 Ljava/nio/charset/Charset;
      // 85: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 88: areturn
      // try (24 -> 28): 29 java/lang/IllegalArgumentException
      // try (34 -> 39): 40 java/lang/IllegalArgumentException
      // try (36 -> 49): 49 java/lang/IllegalArgumentException
   }

   static {
      a();
      long var0 = a ^ 90629151856478L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = "¥Ú÷\u00197¾IÀp\u0098ôý{\u0086\u0000¸´Æ×r\u0085üDE";
      int var7 = "¥Ú÷\u00197¾IÀp\u0098ôý{\u0086\u0000¸´Æ×r\u0085üDE".length();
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

      b = var8;
      c = new ConcurrentHashMap();
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29463;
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
         throw new RuntimeException("a/yw", var15);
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
         throw new RuntimeException("a/yw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 42;
         case 1 -> 1;
         case 2 -> 27;
         case 3 -> 12;
         case 4 -> 29;
         case 5 -> 19;
         case 6 -> 2;
         case 7 -> 35;
         case 8 -> 38;
         case 9 -> 37;
         case 10 -> 50;
         case 11 -> 7;
         case 12 -> 23;
         case 13 -> 57;
         case 14 -> 33;
         case 15 -> 20;
         case 16 -> 26;
         case 17 -> 8;
         case 18 -> 55;
         case 19 -> 60;
         case 20 -> 51;
         case 21 -> 48;
         case 22 -> 30;
         case 23 -> 11;
         case 24 -> 32;
         case 25 -> 4;
         case 26 -> 14;
         case 27 -> 9;
         case 28 -> 0;
         case 29 -> 43;
         case 30 -> 22;
         case 31 -> 13;
         case 32 -> 39;
         case 33 -> 40;
         case 34 -> 18;
         case 35 -> 54;
         case 36 -> 25;
         case 37 -> 56;
         case 38 -> 36;
         case 39 -> 28;
         case 40 -> 52;
         case 41 -> 5;
         case 42 -> 58;
         case 43 -> 17;
         case 44 -> 62;
         case 45 -> 45;
         case 46 -> 34;
         case 47 -> 31;
         case 48 -> 59;
         case 49 -> 16;
         case 50 -> 53;
         case 51 -> 15;
         case 52 -> 10;
         case 53 -> 44;
         case 54 -> 61;
         case 55 -> 63;
         case 56 -> 47;
         case 57 -> 41;
         case 58 -> 6;
         case 59 -> 3;
         case 60 -> 24;
         case 61 -> 21;
         case 62 -> 49;
         default -> 46;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "W\u001d?+";
      f[1] = "v=%Wc\u0018}24\u0018+\u001bn9:Q#Z].6X,";
      f[2] = "\u0018{3D";
      f[3] = "?V\u0019\u000fXX_";
      f[4] = "4p#\u0014hbAP(\u001by- ^#\u0010}wT";
      f[5] = "+\t\u0004y\u001cU \u0006\u00156TV3\r\u001b\u007f\\\u0017\f\r\u001fw@@\u0012\r\u0015uWW5";
      f[6] = "F\u0005zW";
      f[7] = "I\u0010m(GFB\u001f|g=BQ\u001el(\u000bFF";
      f[8] = "NH\u001eX";
      f[9] = "I!!/+O<\u0001* :\u0000A\u00199'3I)";
      f[10] = "\u000f~:$5nz^1+$!\u001bP:  {o";
      f[11] = void.class;
      h[11] = "java/lang/Void";
      f[12] = "Jl7F\u0007=?L<I\u0016r^B7B\u0012(*";
      f[13] = "\u00123\u0003+\u001cb\u0019<\u0012daz\n;\u001b-";
      f[14] = "q\u00039\u0017";
      f[15] = "C7S\r>EH8BBbLOxf\u0000uHG3W";
      f[16] = "wKx==[\u0002ks2,\u0014cex9(N\u0017";
      f[17] = long.class;
      h[17] = "java/lang/Long";
      f[18] = "\u0007u~DH\u000fg";
      f[19] = "5ts\u0016";
      f[20] = "\u0014So\u0017loasd\u0018} \u0000}o\u0013yzt";
      f[21] = "(>FX";
      f[22] = "\u001f%.+";
      f[23] = int.class;
      h[23] = "java/lang/Integer";
      f[24] = "8\\:e";
      f[25] = "\u000f{\u007fF";
      f[26] = boolean.class;
      h[26] = "java/lang/Boolean";
      f[27] = "\br\u0019\fo\u0014\u0003}\bC\u000e\u001a\bv\f\u0019";
      f[28] = "K\"'a\u001c@\u0019tfgr\\w\u007f#q\u0012\u0015\u001en$zI-G)  KO\u0016){sr";
      f[29] = " wTg\u001cta0\u0015\" [\u00193\u0001:N)(d\u0014`M";
      f[30] = "\u0015\u001a{3\b\u001dT]:v4!,\u000e51Q\u0002A\u0007=zN";
      f[31] = "!\u000bH>\rA#\bR2im\u001cIB4U\u0011xF\u0015k\u0005/";
      f[32] = "dQ\u001c):SnQR,SE\nYU2-Jc\u0015\u000bk04";
      f[33] = "2y#\u0013:\u0007f~!NQ\u0006m\u0017%M(\b=y(Q.\t\\";
      f[34] = "NSC3D\u0018\u001c\u0005\u00025*-r\u000eG#JM\u001b\u001f@(\u0011uC[\u001d3T\u001c\u000f\u0005D.*";
      f[35] = "S\u0017R\u0001|DDNPAE\u001b:FHS=\f\\\u0011UF;";
      f[36] = "xs\r\u0017)\rmk\u0003\u001d\u0016=\u0014:D\u0010h\u001e}v\u001aIu`xs\r\u0017)\rmk\u0003\u001d\u0016";
      f[37] = "'<7]_?<}n\"%T5{=\u0012X1~.7";
      f[38] = "F\u0014`Y8Z]U9&g1KQgF:XZVl\u001d\u0002\n\\[8Am\f\u001a\u001ag&";
      f[39] = "Q\u0012g=I\b\u0005\u0015e`\"\u0017{|ac[\u0007^\u0012l\u007f]\u0006?";
      f[40] = "jp\u0017#'{ay\\'[F\n{_)<;gnG'6\u0004";
      f[41] = "*<s(\u00035xj2.m1\u00161t;\u0003(qi28\nX+5 8\u001d?ss#1m";
      f[42] = "Y\u000e\t?t\u001f\r\t\u000bb\u001f\u0000o`\u000faf\u0010V\u000e\u0002}`\u00117";
      f[43] = "F\u001cy\u001e7\u0012]] aryKY~\u00015\u0010Z^uZ\rI\u001dZ/Xo\u0018\u001d\u0001|a";
      f[44] = "{x)E\u0016?/\u007f+\u0018} K\u0016/\u001b\u00040tx\"\u0007\u00021\u0015";
      f[45] = "~H^Y\u001bx*O\\\u0004pgj&X\u0007\twqHU\u001b\u000fv\u0010";
      f[46] = "D3,$%dO:g YX$8d.>$I-| 4\u001b";
      f[47] = "'\u001f^Y\u0002e,\u0016\u0015]~pG\u0014\u0016S\u0019%*\u0001\u000e]\u0013\u001a";
      f[48] = "QUR;\u001b\u000e\u0005RPfp\u0011M;Te\t\u0001^UYy\u000f\u0000?";
      f[49] = "\u0005n\u0007\u0001W\u0012\u001e/^~\u000ey\b+\u0000\u001eU\u0010\u0019,\u000bEm\u0013\u0015*\u000b\u0001\u0000\u001a\u001da\u0014~";
      f[50] = "k\u0013\u0001?<\u0012*T@z\u0000#R\u0006Cj0\u00028\u0001Eoo";
      f[51] = "8 I\u000fT\u001ea&\u0019\u0013&\u001dXu\u0005DC\u00105|\r\u000f\\oceENA\u0000e#\u0004\u0011&T\"/D\u0018IRdn\u001b\u007fL\u001fcz\n\u0012E\u0017(eu";
      f[52] = "k7\fj\u0002u`>Gn~X\u000b1Sj@qp,Sx\u0011\n";
      f[53] = "!\u001d\u0002L\"\u0002*\u0014IH^\u001fA\u0016JF9B,\u0003RH3}";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, yw.class.getClassLoader());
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

      String var6 = h[var4];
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
            var12 = b(1962199900207401L, 0L);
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

      String var6 = h[var4];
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
            var23 = b(1962199900207401L, 0L);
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
            var23 = b(1962199900207401L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 211 && var8 != 'K' && var8 != 'z' && var8 != 'f') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 225) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'z') {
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
         throw new RuntimeException("a/yw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
