package a;

import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.MemoryLayout;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.foreign.ValueLayout.OfInt;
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

class LH {
   private static final FunctionDescriptor M;
   private final Arena Z;
   private final eQ s;
   private final MemorySegment p;
   private final MemorySegment N;
   private final MemorySegment b;
   private final IT j;
   private final IT V;
   private final ld g;
   private final z4 E;
   private final Lu d;
   private long S;
   private int z;
   private yw a;
   private boolean O;
   private boolean o;
   private boolean D;
   private boolean l;
   private boolean r;
   private long R;
   private static final long c = odd.sT(MethodHandles.lookup().lookupClass());
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final ConcurrentMap k;
   private static final Map m;
   private static final Object[] n = new Object[160];
   private static final String[] q = new String[160];

   LH(short param1, gM param2, int param3, OB param4, Uj param5, @Nullable int param6, WA param7, CFF param8, Object param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: iload 1
      // 001: i2l
      // 002: bipush 48
      // 004: lshl
      // 005: iload 3
      // 006: i2l
      // 007: bipush 32
      // 009: lshl
      // 00a: bipush 16
      // 00c: lushr
      // 00d: lor
      // 00e: iload 6
      // 010: i2l
      // 011: bipush 48
      // 013: lshl
      // 014: bipush 48
      // 016: lushr
      // 017: lor
      // 018: getstatic a/LH.c J
      // 01b: lxor
      // 01c: lstore 10
      // 01e: lload 10
      // 020: dup2
      // 021: ldc2_w 86919924791979
      // 024: lxor
      // 025: lstore 12
      // 027: dup2
      // 028: ldc2_w 57926761667625
      // 02b: lxor
      // 02c: lstore 14
      // 02e: dup2
      // 02f: ldc2_w 64887688581005
      // 032: lxor
      // 033: lstore 16
      // 035: dup2
      // 036: ldc2_w 41507210749964
      // 039: lxor
      // 03a: lstore 18
      // 03c: dup2
      // 03d: ldc2_w 46161062786748
      // 040: lxor
      // 041: lstore 20
      // 043: dup2
      // 044: ldc2_w 79347144742543
      // 047: lxor
      // 048: lstore 22
      // 04a: dup2
      // 04b: ldc2_w 121560115427821
      // 04e: lxor
      // 04f: lstore 24
      // 051: dup2
      // 052: ldc2_w 45309168298834
      // 055: lxor
      // 056: lstore 26
      // 058: dup2
      // 059: ldc2_w 62890430625745
      // 05c: lxor
      // 05d: lstore 28
      // 05f: dup2
      // 060: ldc2_w 77915430386857
      // 063: lxor
      // 064: lstore 30
      // 066: dup2
      // 067: ldc2_w 52989306176382
      // 06a: lxor
      // 06b: lstore 32
      // 06d: dup2
      // 06e: ldc2_w 58489248677682
      // 071: lxor
      // 072: lstore 34
      // 074: pop2
      // 075: aload 0
      // 076: invokespecial java/lang/Object.<init> ()V
      // 079: aload 0
      // 07a: invokestatic java/lang/foreign/Arena.ofConfined ()Ljava/lang/foreign/Arena;
      // 07d: putfield a/LH.Z Ljava/lang/foreign/Arena;
      // 080: ldc2_w 4387962551367086702
      // 083: lload 10
      // 085: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 0
      // 08b: new a/eQ
      // 08e: dup
      // 08f: aload 0
      // 090: getfield a/LH.Z Ljava/lang/foreign/Arena;
      // 093: lload 24
      // 095: invokespecial a/eQ.<init> (Ljava/lang/foreign/Arena;J)V
      // 098: putfield a/LH.s La/eQ;
      // 09b: astore 36
      // 09d: aload 0
      // 09e: aload 0
      // 09f: getfield a/LH.Z Ljava/lang/foreign/Arena;
      // 0a2: getstatic java/lang/foreign/ValueLayout.JAVA_INT Ljava/lang/foreign/ValueLayout$OfInt;
      // 0a5: invokeinterface java/lang/foreign/Arena.allocate (Ljava/lang/foreign/MemoryLayout;)Ljava/lang/foreign/MemorySegment; 2
      // 0aa: putfield a/LH.p Ljava/lang/foreign/MemorySegment;
      // 0ad: aload 0
      // 0ae: aload 0
      // 0af: getfield a/LH.Z Ljava/lang/foreign/Arena;
      // 0b2: sipush 9592
      // 0b5: ldc2_w 8653966324495939952
      // 0b8: lload 10
      // 0ba: lxor
      // 0bb: invokedynamic l (IJ)J bsm=a/LH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: sipush 17532
      // 0c3: ldc2_w 2827787132585711728
      // 0c6: lload 10
      // 0c8: lxor
      // 0c9: invokedynamic l (IJ)J bsm=a/LH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: invokeinterface java/lang/foreign/Arena.allocate (JJ)Ljava/lang/foreign/MemorySegment; 5
      // 0d3: putfield a/LH.N Ljava/lang/foreign/MemorySegment;
      // 0d6: aload 0
      // 0d7: aload 0
      // 0d8: getfield a/LH.Z Ljava/lang/foreign/Arena;
      // 0db: sipush 13311
      // 0de: ldc2_w 7559984240867733493
      // 0e1: lload 10
      // 0e3: lxor
      // 0e4: invokedynamic l (IJ)J bsm=a/LH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: sipush 17532
      // 0ec: ldc2_w 2827787132585711728
      // 0ef: lload 10
      // 0f1: lxor
      // 0f2: invokedynamic l (IJ)J bsm=a/LH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: invokeinterface java/lang/foreign/Arena.allocate (JJ)Ljava/lang/foreign/MemorySegment; 5
      // 0fc: putfield a/LH.b Ljava/lang/foreign/MemorySegment;
      // 0ff: aload 0
      // 100: new a/IT
      // 103: dup
      // 104: aload 0
      // 105: getfield a/LH.Z Ljava/lang/foreign/Arena;
      // 108: sipush 25474
      // 10b: ldc2_w 1609413450397638416
      // 10e: lload 10
      // 110: lxor
      // 111: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: lload 28
      // 118: invokespecial a/IT.<init> (Ljava/lang/foreign/Arena;IJ)V
      // 11b: putfield a/LH.j La/IT;
      // 11e: aload 0
      // 11f: new a/IT
      // 122: dup
      // 123: aload 0
      // 124: getfield a/LH.Z Ljava/lang/foreign/Arena;
      // 127: sipush 6043
      // 12a: ldc2_w 4395156598224726792
      // 12d: lload 10
      // 12f: lxor
      // 130: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: lload 28
      // 137: invokespecial a/IT.<init> (Ljava/lang/foreign/Arena;IJ)V
      // 13a: putfield a/LH.V La/IT;
      // 13d: aload 0
      // 13e: aload 2
      // 13f: ldc2_w 4385168544747951737
      // 142: lload 10
      // 144: invokedynamic ë (Ljava/lang/Object;JJ)La/yw; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: putfield a/LH.a La/yw;
      // 14c: aload 0
      // 14d: new a/ld
      // 150: dup
      // 151: aload 0
      // 152: getfield a/LH.a La/yw;
      // 155: ldc2_w 4388424993689209444
      // 158: lload 10
      // 15a: invokedynamic ë (Ljava/lang/Object;JJ)La/KI; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: aload 0
      // 160: getfield a/LH.a La/yw;
      // 163: ldc2_w 4385260121875113429
      // 166: lload 10
      // 168: invokedynamic ë (Ljava/lang/Object;JJ)[[I bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: aload 5
      // 16f: aload 0
      // 170: getfield a/LH.s La/eQ;
      // 173: lload 16
      // 175: invokespecial a/ld.<init> (La/KI;[[ILa/Uj;La/eQ;J)V
      // 178: putfield a/LH.g La/ld;
      // 17b: aload 0
      // 17c: new a/z4
      // 17f: dup
      // 180: aload 0
      // 181: aload 0
      // 182: getfield a/LH.a La/yw;
      // 185: aload 5
      // 187: aload 0
      // 188: getfield a/LH.g La/ld;
      // 18b: lload 26
      // 18d: aload 7
      // 18f: aload 8
      // 191: invokespecial a/z4.<init> (La/LH;La/yw;La/Uj;La/ld;JLa/WA;La/CFF;)V
      // 194: putfield a/LH.E La/z4;
      // 197: aload 0
      // 198: aload 5
      // 19a: bipush 0
      // 19b: ldc2_w 4386300641637185260
      // 19e: lload 10
      // 1a0: invokedynamic X (Ljava/lang/Object;IJJ)La/Lu; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: putfield a/LH.d La/Lu;
      // 1a8: aload 2
      // 1a9: ldc2_w 4385168544747951737
      // 1ac: lload 10
      // 1ae: invokedynamic ë (Ljava/lang/Object;JJ)La/yw; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: lload 30
      // 1b5: bipush 1
      // 1b6: anewarray 4
      // 1b9: dup_x2
      // 1ba: dup_x2
      // 1bb: pop
      // 1bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bf: bipush 0
      // 1c0: swap
      // 1c1: aastore
      // 1c2: ldc2_w 4389659158300954672
      // 1c5: lload 10
      // 1c7: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: invokestatic java/lang/invoke/MethodHandles.lookup ()Ljava/lang/invoke/MethodHandles$Lookup;
      // 1cf: lload 20
      // 1d1: bipush 1
      // 1d2: anewarray 4
      // 1d5: dup_x2
      // 1d6: dup_x2
      // 1d7: pop
      // 1d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1db: bipush 0
      // 1dc: swap
      // 1dd: aastore
      // 1de: ldc2_w 4387773475232281084
      // 1e1: lload 10
      // 1e3: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/reflect/Method; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: invokevirtual java/lang/invoke/MethodHandles$Lookup.unreflect (Ljava/lang/reflect/Method;)Ljava/lang/invoke/MethodHandle;
      // 1eb: aload 0
      // 1ec: getfield a/LH.g La/ld;
      // 1ef: invokevirtual java/lang/invoke/MethodHandle.bindTo (Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;
      // 1f2: astore 37
      // 1f4: invokestatic java/lang/foreign/Linker.nativeLinker ()Ljava/lang/foreign/Linker;
      // 1f7: aload 37
      // 1f9: getstatic a/LH.M Ljava/lang/foreign/FunctionDescriptor;
      // 1fc: aload 0
      // 1fd: getfield a/LH.Z Ljava/lang/foreign/Arena;
      // 200: bipush 0
      // 201: anewarray 16
      // 204: invokeinterface java/lang/foreign/Linker.upcallStub (Ljava/lang/invoke/MethodHandle;Ljava/lang/foreign/FunctionDescriptor;Ljava/lang/foreign/Arena;[Ljava/lang/foreign/Linker$Option;)Ljava/lang/foreign/MemorySegment; 5
      // 209: astore 38
      // 20b: aload 0
      // 20c: getfield a/LH.s La/eQ;
      // 20f: bipush 3
      // 210: bipush 1
      // 211: anewarray 4
      // 214: dup_x1
      // 215: swap
      // 216: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 219: bipush 0
      // 21a: swap
      // 21b: aastore
      // 21c: ldc2_w 4386015170078157757
      // 21f: lload 10
      // 221: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: pop
      // 227: aload 0
      // 228: getfield a/LH.s La/eQ;
      // 22b: bipush 1
      // 22c: aload 0
      // 22d: getfield a/LH.a La/yw;
      // 230: ldc2_w 4387631726549830472
      // 233: lload 10
      // 235: invokedynamic ë (Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: bipush 2
      // 23b: anewarray 4
      // 23e: dup_x2
      // 23f: dup_x2
      // 240: pop
      // 241: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 244: bipush 1
      // 245: swap
      // 246: aastore
      // 247: dup_x1
      // 248: swap
      // 249: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 24c: bipush 0
      // 24d: swap
      // 24e: aastore
      // 24f: ldc2_w 4384758969740232762
      // 252: lload 10
      // 254: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: aload 0
      // 25a: getfield a/LH.s La/eQ;
      // 25d: aload 36
      // 25f: ifnonnull 322
      // 262: bipush 2
      // 263: aload 38
      // 265: invokeinterface java/lang/foreign/MemorySegment.address ()J 1
      // 26a: bipush 2
      // 26b: anewarray 4
      // 26e: dup_x2
      // 26f: dup_x2
      // 270: pop
      // 271: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 274: bipush 1
      // 275: swap
      // 276: aastore
      // 277: dup_x1
      // 278: swap
      // 279: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27c: bipush 0
      // 27d: swap
      // 27e: aastore
      // 27f: ldc2_w 4384758969740232762
      // 282: lload 10
      // 284: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: iload 3
      // 28a: aload 0
      // 28b: aload 0
      // 28c: getfield a/LH.s La/eQ;
      // 28f: bipush 0
      // 290: anewarray 4
      // 293: ldc2_w 4385011912407232097
      // 296: lload 10
      // 298: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: putfield a/LH.S J
      // 2a0: ifle 2ea
      // 2a3: aload 0
      // 2a4: getfield a/LH.S J
      // 2a7: lconst_0
      // 2a8: lcmp
      // 2a9: ifne 2ea
      // 2ac: goto 2ba
      // 2af: ldc2_w 4386100109895927443
      // 2b2: lload 10
      // 2b4: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: athrow
      // 2ba: new java/lang/IllegalStateException
      // 2bd: dup
      // 2be: aload 0
      // 2bf: getfield a/LH.s La/eQ;
      // 2c2: lload 14
      // 2c4: bipush 1
      // 2c5: anewarray 4
      // 2c8: dup_x2
      // 2c9: dup_x2
      // 2ca: pop
      // 2cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ce: bipush 0
      // 2cf: swap
      // 2d0: aastore
      // 2d1: ldc2_w 4388640326646633553
      // 2d4: lload 10
      // 2d6: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 2de: athrow
      // 2df: ldc2_w 4386100109895927443
      // 2e2: lload 10
      // 2e4: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: athrow
      // 2ea: aload 0
      // 2eb: getfield a/LH.g La/ld;
      // 2ee: aload 36
      // 2f0: iload 3
      // 2f1: iflt 364
      // 2f4: ifnonnull 338
      // 2f7: aload 0
      // 2f8: getfield a/LH.S J
      // 2fb: bipush 1
      // 2fc: anewarray 4
      // 2ff: dup_x2
      // 300: dup_x2
      // 301: pop
      // 302: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 305: bipush 0
      // 306: swap
      // 307: aastore
      // 308: ldc2_w 4389463745029860225
      // 30b: lload 10
      // 30d: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: aload 9
      // 314: goto 322
      // 317: ldc2_w 4386100109895927443
      // 31a: lload 10
      // 31c: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: athrow
      // 322: ifnonnull 334
      // 325: lconst_0
      // 326: goto 36e
      // 329: ldc2_w 4386100109895927443
      // 32c: lload 10
      // 32e: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: athrow
      // 334: aload 0
      // 335: getfield a/LH.g La/ld;
      // 338: aload 2
      // 339: ldc2_w 4386871700883366393
      // 33c: lload 10
      // 33e: invokedynamic X (Ljava/lang/Object;JJ)La/PC; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 346: checkcast a/PC
      // 349: aload 9
      // 34b: lload 12
      // 34d: bipush 3
      // 34e: anewarray 4
      // 351: dup_x2
      // 352: dup_x2
      // 353: pop
      // 354: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 357: bipush 2
      // 358: swap
      // 359: aastore
      // 35a: dup_x1
      // 35b: swap
      // 35c: bipush 1
      // 35d: swap
      // 35e: aastore
      // 35f: dup_x1
      // 360: swap
      // 361: bipush 0
      // 362: swap
      // 363: aastore
      // 364: ldc2_w 4386987186760602433
      // 367: lload 10
      // 369: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: lstore 39
      // 370: aload 0
      // 371: getfield a/LH.g La/ld;
      // 374: lload 32
      // 376: bipush 1
      // 377: anewarray 4
      // 37a: dup_x2
      // 37b: dup_x2
      // 37c: pop
      // 37d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 380: bipush 0
      // 381: swap
      // 382: aastore
      // 383: ldc2_w 4386603814006059685
      // 386: lload 10
      // 388: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38d: aload 0
      // 38e: getfield a/LH.s La/eQ;
      // 391: bipush 5
      // 392: bipush 1
      // 393: anewarray 4
      // 396: dup_x1
      // 397: swap
      // 398: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 39b: bipush 0
      // 39c: swap
      // 39d: aastore
      // 39e: ldc2_w 4386015170078157757
      // 3a1: lload 10
      // 3a3: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a8: pop
      // 3a9: aload 0
      // 3aa: getfield a/LH.s La/eQ;
      // 3ad: bipush 1
      // 3ae: aload 0
      // 3af: getfield a/LH.S J
      // 3b2: bipush 2
      // 3b3: anewarray 4
      // 3b6: dup_x2
      // 3b7: dup_x2
      // 3b8: pop
      // 3b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3bc: bipush 1
      // 3bd: swap
      // 3be: aastore
      // 3bf: dup_x1
      // 3c0: swap
      // 3c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3c4: bipush 0
      // 3c5: swap
      // 3c6: aastore
      // 3c7: ldc2_w 4384758969740232762
      // 3ca: lload 10
      // 3cc: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d1: aload 0
      // 3d2: getfield a/LH.s La/eQ;
      // 3d5: bipush 2
      // 3d6: aload 2
      // 3d7: ldc2_w 4387844461180698068
      // 3da: lload 10
      // 3dc: invokedynamic ë (Ljava/lang/Object;JJ)I bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e1: i2l
      // 3e2: bipush 2
      // 3e3: anewarray 4
      // 3e6: dup_x2
      // 3e7: dup_x2
      // 3e8: pop
      // 3e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ec: bipush 1
      // 3ed: swap
      // 3ee: aastore
      // 3ef: dup_x1
      // 3f0: swap
      // 3f1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3f4: bipush 0
      // 3f5: swap
      // 3f6: aastore
      // 3f7: ldc2_w 4384758969740232762
      // 3fa: lload 10
      // 3fc: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: aload 0
      // 402: getfield a/LH.s La/eQ;
      // 405: bipush 3
      // 406: lload 39
      // 408: bipush 2
      // 409: anewarray 4
      // 40c: dup_x2
      // 40d: dup_x2
      // 40e: pop
      // 40f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 412: bipush 1
      // 413: swap
      // 414: aastore
      // 415: dup_x1
      // 416: swap
      // 417: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 41a: bipush 0
      // 41b: swap
      // 41c: aastore
      // 41d: ldc2_w 4384758969740232762
      // 420: lload 10
      // 422: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 427: aload 0
      // 428: aload 0
      // 429: getfield a/LH.s La/eQ;
      // 42c: bipush 0
      // 42d: anewarray 4
      // 430: ldc2_w 4385011912407232097
      // 433: lload 10
      // 435: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: lload 18
      // 43c: bipush 2
      // 43d: anewarray 4
      // 440: dup_x2
      // 441: dup_x2
      // 442: pop
      // 443: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 446: bipush 1
      // 447: swap
      // 448: aastore
      // 449: dup_x2
      // 44a: dup_x2
      // 44b: pop
      // 44c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 44f: bipush 0
      // 450: swap
      // 451: aastore
      // 452: ldc2_w 4389293818630322121
      // 455: lload 10
      // 457: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45c: aload 0
      // 45d: sipush 2651
      // 460: ldc2_w 3676962770710804163
      // 463: lload 10
      // 465: lxor
      // 466: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46b: putfield a/LH.D Z
      // 46e: aload 0
      // 46f: lload 22
      // 471: ldc2_w 4387232027904776583
      // 474: lload 10
      // 476: invokedynamic X (Ljava/lang/Object;JJJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47b: aload 5
      // 47d: aload 0
      // 47e: lload 22
      // 480: invokedynamic run (La/LH;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/LH.e (J)V, ()V ]
      // 485: ldc2_w 4384956232987109891
      // 488: lload 10
      // 48a: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48f: aload 5
      // 491: aload 0
      // 492: lload 34
      // 494: invokedynamic run (La/LH;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/LH.U (J)V, ()V ]
      // 499: ldc2_w 4387737444087276170
      // 49c: lload 10
      // 49e: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a3: goto 4d2
      // 4a6: astore 37
      // 4a8: aload 0
      // 4a9: lload 34
      // 4ab: ldc2_w 4388341784434002171
      // 4ae: lload 10
      // 4b0: invokedynamic X (Ljava/lang/Object;JJJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b5: new java/lang/IllegalStateException
      // 4b8: dup
      // 4b9: aconst_null
      // 4ba: aload 37
      // 4bc: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 4bf: athrow
      // 4c0: astore 37
      // 4c2: aload 0
      // 4c3: lload 34
      // 4c5: ldc2_w 4388341784434002171
      // 4c8: lload 10
      // 4ca: invokedynamic X (Ljava/lang/Object;JJJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cf: aload 37
      // 4d1: athrow
      // 4d2: ldc2_w 4385521533026146739
      // 4d5: lload 10
      // 4d7: invokedynamic q (JJ)Z bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4dc: iload 1
      // 4dd: iflt 4e4
      // 4e0: ifne 4ff
      // 4e3: bipush 4
      // 4e4: anewarray 375
      // 4e7: ldc2_w 4389371149994948420
      // 4ea: lload 10
      // 4ec: invokedynamic q (Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f1: goto 4ff
      // 4f4: ldc2_w 4386100109895927443
      // 4f7: lload 10
      // 4f9: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fe: athrow
      // 4ff: return
      // try (377 -> 380): 380 java/lang/ReflectiveOperationException
      // try (351 -> 372): 373 java/lang/ReflectiveOperationException
      // try (286 -> 347): 347 java/lang/ReflectiveOperationException
      // try (241 -> 323): 324 java/lang/ReflectiveOperationException
      // try (196 -> 572): 573 java/lang/ReflectiveOperationException
      // try (196 -> 572): 585 java/lang/RuntimeException
      // try (196 -> 572): 585 java/lang/Error
      // try (593 -> 604): 605 java/lang/ReflectiveOperationException
   }

   void K(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/gM
      // 011: astore 4
      // 013: pop
      // 014: getstatic a/LH.c J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w 55300391368304
      // 01f: lxor
      // 020: lstore 5
      // 022: dup2
      // 023: ldc2_w 1809222195528
      // 026: lxor
      // 027: lstore 7
      // 029: dup2
      // 02a: ldc2_w 105149200845043
      // 02d: lxor
      // 02e: lstore 9
      // 030: dup2
      // 031: ldc2_w 43680058973442
      // 034: lxor
      // 035: lstore 11
      // 037: pop2
      // 038: ldc2_w -6730283044893086702
      // 03b: lload 2
      // 03c: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: astore 13
      // 043: aload 4
      // 045: ldc2_w -6726363515251554299
      // 048: lload 2
      // 049: invokedynamic ë (Ljava/lang/Object;JJ)La/yw; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: aload 13
      // 050: ifnonnull 0a2
      // 053: ldc2_w -6729848111815388136
      // 056: lload 2
      // 057: invokedynamic ë (Ljava/lang/Object;JJ)La/KI; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w -6731751952397296552
      // 05f: lload 2
      // 060: invokedynamic ë (Ljava/lang/Object;JJ)La/CE4; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: aload 0
      // 066: getfield a/LH.a La/yw;
      // 069: ldc2_w -6729848111815388136
      // 06c: lload 2
      // 06d: invokedynamic ë (Ljava/lang/Object;JJ)La/KI; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: ldc2_w -6731751952397296552
      // 075: lload 2
      // 076: invokedynamic ë (Ljava/lang/Object;JJ)La/CE4; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: if_acmpeq 09e
      // 07e: goto 08b
      // 081: ldc2_w -6727646375178823441
      // 084: lload 2
      // 085: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: new java/lang/IllegalArgumentException
      // 08e: dup
      // 08f: aconst_null
      // 090: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 093: athrow
      // 094: ldc2_w -6727646375178823441
      // 097: lload 2
      // 098: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 0
      // 09f: getfield a/LH.a La/yw;
      // 0a2: astore 14
      // 0a4: aload 0
      // 0a5: aload 4
      // 0a7: ldc2_w -6726363515251554299
      // 0aa: lload 2
      // 0ab: invokedynamic ë (Ljava/lang/Object;JJ)La/yw; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: putfield a/LH.a La/yw;
      // 0b3: aload 0
      // 0b4: getfield a/LH.g La/ld;
      // 0b7: aload 0
      // 0b8: getfield a/LH.a La/yw;
      // 0bb: ldc2_w -6726260925807002711
      // 0be: lload 2
      // 0bf: invokedynamic ë (Ljava/lang/Object;JJ)[[I bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: bipush 1
      // 0c5: anewarray 4
      // 0c8: dup_x1
      // 0c9: swap
      // 0ca: bipush 0
      // 0cb: swap
      // 0cc: aastore
      // 0cd: ldc2_w -6730064067487854703
      // 0d0: lload 2
      // 0d1: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: aload 0
      // 0d7: getfield a/LH.E La/z4;
      // 0da: aload 0
      // 0db: getfield a/LH.a La/yw;
      // 0de: lload 7
      // 0e0: dup2_x1
      // 0e1: pop2
      // 0e2: bipush 2
      // 0e3: anewarray 4
      // 0e6: dup_x1
      // 0e7: swap
      // 0e8: bipush 1
      // 0e9: swap
      // 0ea: aastore
      // 0eb: dup_x2
      // 0ec: dup_x2
      // 0ed: pop
      // 0ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f1: bipush 0
      // 0f2: swap
      // 0f3: aastore
      // 0f4: ldc2_w -6731589130987179903
      // 0f7: lload 2
      // 0f8: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: aload 0
      // 0fe: getfield a/LH.g La/ld;
      // 101: lload 11
      // 103: bipush 1
      // 104: anewarray 4
      // 107: dup_x2
      // 108: dup_x2
      // 109: pop
      // 10a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10d: bipush 0
      // 10e: swap
      // 10f: aastore
      // 110: ldc2_w -6729416439421735719
      // 113: lload 2
      // 114: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: aload 0
      // 11a: getfield a/LH.s La/eQ;
      // 11d: sipush 17641
      // 120: ldc2_w 9072016159273936409
      // 123: lload 2
      // 124: lxor
      // 125: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: bipush 1
      // 12b: anewarray 4
      // 12e: dup_x1
      // 12f: swap
      // 130: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 133: bipush 0
      // 134: swap
      // 135: aastore
      // 136: ldc2_w -6727720315585546815
      // 139: lload 2
      // 13a: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: pop
      // 140: aload 0
      // 141: getfield a/LH.s La/eQ;
      // 144: bipush 1
      // 145: aload 0
      // 146: getfield a/LH.S J
      // 149: bipush 2
      // 14a: anewarray 4
      // 14d: dup_x2
      // 14e: dup_x2
      // 14f: pop
      // 150: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 153: bipush 1
      // 154: swap
      // 155: aastore
      // 156: dup_x1
      // 157: swap
      // 158: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15b: bipush 0
      // 15c: swap
      // 15d: aastore
      // 15e: ldc2_w -6726727997242436026
      // 161: lload 2
      // 162: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: aload 0
      // 168: getfield a/LH.s La/eQ;
      // 16b: bipush 2
      // 16c: aload 0
      // 16d: getfield a/LH.a La/yw;
      // 170: ldc2_w -6728403937287793356
      // 173: lload 2
      // 174: invokedynamic ë (Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: bipush 2
      // 17a: anewarray 4
      // 17d: dup_x2
      // 17e: dup_x2
      // 17f: pop
      // 180: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 183: bipush 1
      // 184: swap
      // 185: aastore
      // 186: dup_x1
      // 187: swap
      // 188: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18b: bipush 0
      // 18c: swap
      // 18d: aastore
      // 18e: ldc2_w -6726727997242436026
      // 191: lload 2
      // 192: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: aload 0
      // 198: getfield a/LH.s La/eQ;
      // 19b: bipush 3
      // 19c: aload 4
      // 19e: ldc2_w -6730393515987786840
      // 1a1: lload 2
      // 1a2: invokedynamic ë (Ljava/lang/Object;JJ)I bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: i2l
      // 1a8: bipush 2
      // 1a9: anewarray 4
      // 1ac: dup_x2
      // 1ad: dup_x2
      // 1ae: pop
      // 1af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b2: bipush 1
      // 1b3: swap
      // 1b4: aastore
      // 1b5: dup_x1
      // 1b6: swap
      // 1b7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ba: bipush 0
      // 1bb: swap
      // 1bc: aastore
      // 1bd: ldc2_w -6726727997242436026
      // 1c0: lload 2
      // 1c1: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: aload 0
      // 1c7: aload 0
      // 1c8: getfield a/LH.s La/eQ;
      // 1cb: bipush 0
      // 1cc: anewarray 4
      // 1cf: ldc2_w -6726505845418348515
      // 1d2: lload 2
      // 1d3: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: lload 5
      // 1da: bipush 2
      // 1db: anewarray 4
      // 1de: dup_x2
      // 1df: dup_x2
      // 1e0: pop
      // 1e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e4: bipush 1
      // 1e5: swap
      // 1e6: aastore
      // 1e7: dup_x2
      // 1e8: dup_x2
      // 1e9: pop
      // 1ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ed: bipush 0
      // 1ee: swap
      // 1ef: aastore
      // 1f0: ldc2_w -6731209139472258635
      // 1f3: lload 2
      // 1f4: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: aload 0
      // 1fa: sipush 4746
      // 1fd: ldc2_w 4839486860630012010
      // 200: lload 2
      // 201: lxor
      // 202: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: putfield a/LH.r Z
      // 20a: aload 0
      // 20b: sipush 2651
      // 20e: ldc2_w 3676949003287537855
      // 211: lload 2
      // 212: lxor
      // 213: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: putfield a/LH.D Z
      // 21b: aload 0
      // 21c: lload 9
      // 21e: ldc2_w -6728795917876951045
      // 221: lload 2
      // 222: invokedynamic X (Ljava/lang/Object;JJJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: goto 2b6
      // 22a: astore 15
      // 22c: aload 0
      // 22d: aload 14
      // 22f: putfield a/LH.a La/yw;
      // 232: aload 0
      // 233: getfield a/LH.g La/ld;
      // 236: aload 14
      // 238: ldc2_w -6726260925807002711
      // 23b: lload 2
      // 23c: invokedynamic ë (Ljava/lang/Object;JJ)[[I bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: bipush 1
      // 242: anewarray 4
      // 245: dup_x1
      // 246: swap
      // 247: bipush 0
      // 248: swap
      // 249: aastore
      // 24a: ldc2_w -6730064067487854703
      // 24d: lload 2
      // 24e: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: aload 0
      // 254: getfield a/LH.E La/z4;
      // 257: lload 7
      // 259: aload 14
      // 25b: bipush 2
      // 25c: anewarray 4
      // 25f: dup_x1
      // 260: swap
      // 261: bipush 1
      // 262: swap
      // 263: aastore
      // 264: dup_x2
      // 265: dup_x2
      // 266: pop
      // 267: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26a: bipush 0
      // 26b: swap
      // 26c: aastore
      // 26d: ldc2_w -6731589130987179903
      // 270: lload 2
      // 271: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: aload 0
      // 277: sipush 2651
      // 27a: ldc2_w 3676949003287537855
      // 27d: lload 2
      // 27e: lxor
      // 27f: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: putfield a/LH.D Z
      // 287: aload 0
      // 288: lload 9
      // 28a: ldc2_w -6728795917876951045
      // 28d: lload 2
      // 28e: invokedynamic X (Ljava/lang/Object;JJJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: goto 29f
      // 296: astore 16
      // 298: aload 15
      // 29a: aload 16
      // 29c: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 29f: new java/lang/IllegalStateException
      // 2a2: dup
      // 2a3: aload 4
      // 2a5: ldc2_w -6728163444737325404
      // 2a8: lload 2
      // 2a9: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: pop
      // 2af: aconst_null
      // 2b0: aload 15
      // 2b2: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 2b5: athrow
      // 2b6: return
      // try (45 -> 70): 70 java/lang/RuntimeException
      // try (39 -> 60): 61 java/lang/RuntimeException
      // try (124 -> 280): 281 java/lang/RuntimeException
      // try (124 -> 280): 281 java/lang/Error
      // try (329 -> 334): 335 java/lang/RuntimeException
   }

   void e(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/LH.c J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w 55161421458069
      // 00b: lxor
      // 00c: lstore 3
      // 00d: dup2
      // 00e: ldc2_w 46810755933354
      // 011: lxor
      // 012: lstore 5
      // 014: dup2
      // 015: ldc2_w 74978079635411
      // 018: lxor
      // 019: lstore 7
      // 01b: dup2
      // 01c: ldc2_w 102822283973077
      // 01f: lxor
      // 020: lstore 9
      // 022: dup2
      // 023: ldc2_w 81956316839748
      // 026: lxor
      // 027: lstore 11
      // 029: dup2
      // 02a: ldc2_w 32170052704793
      // 02d: lxor
      // 02e: lstore 13
      // 030: pop2
      // 031: ldc2_w -8947244792553730722
      // 034: lload 1
      // 035: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: astore 15
      // 03c: aload 0
      // 03d: aload 15
      // 03f: ifnonnull 0b7
      // 042: getfield a/LH.o Z
      // 045: ifne 0a9
      // 048: goto 055
      // 04b: ldc2_w -8940029837690881629
      // 04e: lload 1
      // 04f: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 0
      // 056: aload 15
      // 058: ifnonnull 0b7
      // 05b: goto 068
      // 05e: ldc2_w -8940029837690881629
      // 061: lload 1
      // 062: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: getfield a/LH.O Z
      // 06b: ifne 0a9
      // 06e: goto 07b
      // 071: ldc2_w -8940029837690881629
      // 074: lload 1
      // 075: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: aload 0
      // 07c: ldc2_w 869509221302292713
      // 07f: lload 1
      // 080: lcmp
      // 081: ifle 0c9
      // 084: aload 15
      // 086: ifnonnull 0c9
      // 089: goto 096
      // 08c: ldc2_w -8940029837690881629
      // 08f: lload 1
      // 090: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: getfield a/LH.r Z
      // 099: ifeq 0c8
      // 09c: goto 0a9
      // 09f: ldc2_w -8940029837690881629
      // 0a2: lload 1
      // 0a3: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 0
      // 0aa: goto 0b7
      // 0ad: ldc2_w -8940029837690881629
      // 0b0: lload 1
      // 0b1: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: sipush 2651
      // 0ba: ldc2_w 3676941558329969139
      // 0bd: lload 1
      // 0be: lxor
      // 0bf: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: putfield a/LH.D Z
      // 0c7: return
      // 0c8: aload 0
      // 0c9: aload 15
      // 0cb: ifnonnull 15e
      // 0ce: getfield a/LH.D Z
      // 0d1: ifne 15d
      // 0d4: goto 0e1
      // 0d7: ldc2_w -8940029837690881629
      // 0da: lload 1
      // 0db: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: aload 0
      // 0e2: aload 15
      // 0e4: ifnonnull 15e
      // 0e7: goto 0f4
      // 0ea: ldc2_w -8940029837690881629
      // 0ed: lload 1
      // 0ee: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: getfield a/LH.g La/ld;
      // 0f7: lload 13
      // 0f9: bipush 1
      // 0fa: anewarray 4
      // 0fd: dup_x2
      // 0fe: dup_x2
      // 0ff: pop
      // 100: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 103: bipush 0
      // 104: swap
      // 105: aastore
      // 106: ldc2_w -8946141443488021609
      // 109: lload 1
      // 10a: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ifne 15d
      // 112: goto 11f
      // 115: ldc2_w -8940029837690881629
      // 118: lload 1
      // 119: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 0
      // 120: aload 15
      // 122: ifnonnull 15e
      // 125: goto 132
      // 128: ldc2_w -8940029837690881629
      // 12b: lload 1
      // 12c: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: getfield a/LH.E La/z4;
      // 135: bipush 0
      // 136: anewarray 4
      // 139: ldc2_w -8941641744301359271
      // 13c: lload 1
      // 13d: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: ifne 15d
      // 145: goto 152
      // 148: ldc2_w -8940029837690881629
      // 14b: lload 1
      // 14c: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: return
      // 153: ldc2_w -8940029837690881629
      // 156: lload 1
      // 157: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: aload 0
      // 15e: sipush 2651
      // 161: ldc2_w 3676941558329969139
      // 164: lload 1
      // 165: lxor
      // 166: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: putfield a/LH.O Z
      // 16e: aload 0
      // 16f: sipush 4746
      // 172: ldc2_w 4839527737545363750
      // 175: lload 1
      // 176: lxor
      // 177: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: putfield a/LH.D Z
      // 17f: aload 0
      // 180: getfield a/LH.g La/ld;
      // 183: lload 7
      // 185: bipush 1
      // 186: anewarray 4
      // 189: dup_x2
      // 18a: dup_x2
      // 18b: pop
      // 18c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18f: bipush 0
      // 190: swap
      // 191: aastore
      // 192: ldc2_w -8940973513221526366
      // 195: lload 1
      // 196: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: pop
      // 19c: aload 0
      // 19d: lload 11
      // 19f: bipush 1
      // 1a0: anewarray 4
      // 1a3: dup_x2
      // 1a4: dup_x2
      // 1a5: pop
      // 1a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a9: bipush 0
      // 1aa: swap
      // 1ab: aastore
      // 1ac: ldc2_w -8940321250430332685
      // 1af: lload 1
      // 1b0: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: aload 0
      // 1b6: getfield a/LH.E La/z4;
      // 1b9: bipush 0
      // 1ba: anewarray 4
      // 1bd: ldc2_w -8941641744301359271
      // 1c0: lload 1
      // 1c1: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: ifle 1f5
      // 1c9: aload 0
      // 1ca: getfield a/LH.E La/z4;
      // 1cd: lload 3
      // 1ce: bipush 1
      // 1cf: anewarray 4
      // 1d2: dup_x2
      // 1d3: dup_x2
      // 1d4: pop
      // 1d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d8: bipush 0
      // 1d9: swap
      // 1da: aastore
      // 1db: ldc2_w -8940242413662337690
      // 1de: lload 1
      // 1df: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: aload 0
      // 1e5: sipush 2651
      // 1e8: ldc2_w 3676941558329969139
      // 1eb: lload 1
      // 1ec: lxor
      // 1ed: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: putfield a/LH.D Z
      // 1f5: aload 0
      // 1f6: getfield a/LH.D Z
      // 1f9: ifne 16e
      // 1fc: lconst_0
      // 1fd: lload 1
      // 1fe: lcmp
      // 1ff: ifgt 1e4
      // 202: aload 15
      // 204: ifnonnull 1e4
      // 207: aload 0
      // 208: lconst_0
      // 209: lload 1
      // 20a: lcmp
      // 20b: ifge 1f6
      // 20e: aload 15
      // 210: ifnonnull 268
      // 213: getfield a/LH.g La/ld;
      // 216: lload 5
      // 218: bipush 1
      // 219: anewarray 4
      // 21c: dup_x2
      // 21d: dup_x2
      // 21e: pop
      // 21f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 222: bipush 0
      // 223: swap
      // 224: aastore
      // 225: ldc2_w -8941323774897951768
      // 228: lload 1
      // 229: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: ifeq 267
      // 231: goto 23e
      // 234: ldc2_w -8940029837690881629
      // 237: lload 1
      // 238: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: athrow
      // 23e: aload 0
      // 23f: getfield a/LH.g La/ld;
      // 242: lload 9
      // 244: bipush 1
      // 245: anewarray 4
      // 248: dup_x2
      // 249: dup_x2
      // 24a: pop
      // 24b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24e: bipush 0
      // 24f: swap
      // 250: aastore
      // 251: ldc2_w -8941500293329710146
      // 254: lload 1
      // 255: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: goto 267
      // 25d: ldc2_w -8940029837690881629
      // 260: lload 1
      // 261: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: athrow
      // 267: aload 0
      // 268: sipush 4746
      // 26b: ldc2_w 4839527737545363750
      // 26e: lload 1
      // 26f: lxor
      // 270: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: putfield a/LH.O Z
      // 278: goto 291
      // 27b: astore 16
      // 27d: aload 0
      // 27e: sipush 4746
      // 281: ldc2_w 4839527737545363750
      // 284: lload 1
      // 285: lxor
      // 286: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: putfield a/LH.O Z
      // 28e: aload 16
      // 290: athrow
      // 291: return
      // try (244 -> 279): 280 java/lang/RuntimeException
      // try (237 -> 259): 260 java/lang/RuntimeException
      // try (137 -> 150): 150 java/lang/RuntimeException
      // try (129 -> 144): 145 java/lang/RuntimeException
      // try (109 -> 132): 133 java/lang/RuntimeException
      // try (101 -> 124): 125 java/lang/RuntimeException
      // try (94 -> 104): 105 java/lang/RuntimeException
      // try (92 -> 96): 97 java/lang/RuntimeException
      // try (71 -> 79): 80 java/lang/RuntimeException
      // try (59 -> 73): 74 java/lang/RuntimeException
      // try (52 -> 66): 67 java/lang/RuntimeException
      // try (44 -> 54): 55 java/lang/RuntimeException
      // try (37 -> 47): 48 java/lang/RuntimeException
      // try (34 -> 39): 40 java/lang/RuntimeException
      // try (161 -> 284): 292 null
   }

   void t(Object[] param1) {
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
      // 0c: getstatic a/LH.c J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 70545862658125
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w -2150709948403258196
      // 1e: lload 2
      // 1f: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 6
      // 26: aload 0
      // 27: aload 6
      // 29: ifnonnull 5e
      // 2c: sipush 2651
      // 2f: ldc2_w 3676971580752685057
      // 32: lload 2
      // 33: lxor
      // 34: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: putfield a/LH.D Z
      // 3c: aload 0
      // 3d: getfield a/LH.O Z
      // 40: ifne 8f
      // 43: goto 50
      // 46: ldc2_w -2153698306883856303
      // 49: lload 2
      // 4a: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: goto 5e
      // 54: ldc2_w -2153698306883856303
      // 57: lload 2
      // 58: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 6
      // 60: ifnonnull 84
      // 63: getfield a/LH.o Z
      // 66: ifne 8f
      // 69: goto 76
      // 6c: ldc2_w -2153698306883856303
      // 6f: lload 2
      // 70: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: aload 0
      // 77: goto 84
      // 7a: ldc2_w -2153698306883856303
      // 7d: lload 2
      // 7e: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: lload 4
      // 86: ldc2_w -2152548773177407675
      // 89: lload 2
      // 8a: invokedynamic X (Ljava/lang/Object;JJJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: return
      // try (22 -> 34): 35 java/lang/RuntimeException
      // try (25 -> 40): 41 java/lang/RuntimeException
      // try (45 -> 49): 50 java/lang/RuntimeException
      // try (47 -> 55): 56 java/lang/RuntimeException
   }

   void E(Object[] var1) {
      int var7 = (Integer)var1[3];
      long var5 = (Long)var1[2];
      int var2 = (Integer)var1[1];
      long var3 = (Long)var1[0];
      long var8 = (var5 << 32 | (long)var7 << 32 >>> 32) ^ c;
      long var10 = var8 ^ 88059853764692L;
      MemorySegment var10004 = MemorySegment.NULL;
      Object[] var10006 = new Object[]{null, null, var2, var10004};
      var10006[1] = var10;
      var10006[0] = var3;
      c<"X">(this, var10006, -8269615462743549742L, var8);
   }

   void l(Object[] var1) {
      long var6 = (Long)var1[1];
      int var2 = (Integer)var1[3];
      long var4 = (Long)var1[0];
      int var3 = (Integer)var1[2];
      var6 = c ^ var6;
      long var8 = var6 ^ 82255327247376L;
      long var10 = var6 ^ 47754257718003L;
      MemorySegment var10000 = this.N;
      Object[] var10007 = new Object[]{null, null, null, null, null, (long)var2};
      var10007[4] = 0;
      var10007[3] = var8;
      var10007[2] = 1;
      var10007[1] = 0L;
      var10007[0] = var10000;
      c<"q">(var10007, -5793332238681709215L, var6);
      MemorySegment var10004 = this.N;
      Object[] var10006 = new Object[]{null, null, var3, var10004};
      var10006[1] = var10;
      var10006[0] = var4;
      c<"X">(this, var10006, -5793010156160943499L, var6);
   }

   void i(Object[] var1) {
      int var4 = (Integer)var1[1];
      long var6 = (Long)var1[2];
      long var2 = (Long)var1[0];
      var6 = c ^ var6;
      long var8 = var6 ^ 101194029759523L;
      long var10 = var6 ^ 67792739801792L;
      MemorySegment var10000 = this.N;
      Object[] var10007 = new Object[]{null, null, null, null, null, (long)Float.floatToRawIntBits((Float)var1[3])};
      var10007[4] = 0;
      var10007[3] = var8;
      var10007[2] = 2;
      var10007[1] = 0L;
      var10007[0] = var10000;
      c<"q">(var10007, 8046496311713932626L, var6);
      MemorySegment var10004 = this.N;
      Object[] var10006 = new Object[]{null, null, var4, var10004};
      var10006[1] = var10;
      var10006[0] = var2;
      c<"X">(this, var10006, 8045682049504655942L, var6);
   }

   void f(Object[] var1) {
      CharSequence var2 = (CharSequence)var1[3];
      long var3 = (Long)var1[0];
      int var5 = (Integer)var1[1];
      long var6 = (Long)var1[2];
      var6 = c ^ var6;
      long var8 = var6 ^ 121130487538676L;
      long var10 = var6 ^ 103110700021781L;
      MemorySegment var10000 = this.N;
      IT var10004 = this.j;
      Object[] var10006 = new Object[]{null, null, var2, var10, var10004};
      var10006[1] = 0L;
      var10006[0] = var10000;
      c<"q">(var10006, -7592175004477351071L, var6);
      MemorySegment var13 = this.N;
      var10006 = new Object[]{null, null, var5, var13};
      var10006[1] = var8;
      var10006[0] = var3;
      c<"X">(this, var10006, -7594103951994862734L, var6);
   }

   void h(Object[] var1) {
      Object var8 = var1[3];
      long var4 = (Long)var1[2];
      int var7 = (Integer)var1[1];
      int var6 = (Integer)var1[4];
      long var2 = (Long)var1[0];
      var4 = c ^ var4;
      long var9 = var4 ^ 62367381283805L;
      long var11 = var4 ^ 97960176485694L;
      long var13 = var4 ^ 24044040065789L;
      MemorySegment var10000 = this.N;
      Object[] var10007 = new Object[]{null, null, null, null, null, c<"X">(this.g, new Object[]{var8, var13}, 8093323324009386317L, var4)};
      var10007[4] = var6;
      var10007[3] = var9;
      var10007[2] = 4;
      var10007[1] = 0L;
      var10007[0] = var10000;
      c<"q">(var10007, 8094236763118779052L, var4);
      MemorySegment var10004 = this.N;
      Object[] var10006 = new Object[]{null, null, var7, var10004};
      var10006[1] = var11;
      var10006[0] = var2;
      c<"X">(this, var10006, 8094768989867025848L, var4);
   }

   void Z(Object[] param1) {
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
      // 004: checkcast a/My
      // 007: astore 6
      // 009: dup
      // 00a: bipush 4
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 5
      // 014: dup
      // 015: bipush 0
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 7
      // 01f: dup
      // 020: bipush 1
      // 021: aaload
      // 022: checkcast java/lang/Integer
      // 025: invokevirtual java/lang/Integer.intValue ()I
      // 028: istore 2
      // 029: dup
      // 02a: bipush 2
      // 02b: aaload
      // 02c: checkcast java/lang/Long
      // 02f: invokevirtual java/lang/Long.longValue ()J
      // 032: lstore 3
      // 033: pop
      // 034: getstatic a/LH.c J
      // 037: lload 3
      // 038: lxor
      // 039: lstore 3
      // 03a: lload 3
      // 03b: dup2
      // 03c: ldc2_w 28255375346427
      // 03f: lxor
      // 040: lstore 9
      // 042: dup2
      // 043: ldc2_w 83554973874169
      // 046: lxor
      // 047: lstore 11
      // 049: dup2
      // 04a: ldc2_w 133714959068062
      // 04d: lxor
      // 04e: lstore 13
      // 050: dup2
      // 051: ldc2_w 32087135466870
      // 054: lxor
      // 055: lstore 15
      // 057: dup2
      // 058: ldc2_w 58091822431195
      // 05b: lxor
      // 05c: lstore 17
      // 05e: pop2
      // 05f: ldc2_w 6434911669585106886
      // 062: lload 3
      // 063: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: astore 22
      // 06a: aload 0
      // 06b: getfield a/LH.o Z
      // 06e: dup
      // 06f: istore 30
      // 071: aload 22
      // 073: ifnonnull 0c2
      // 076: ifne 0a5
      // 079: goto 086
      // 07c: ldc2_w 6446555899744445243
      // 07f: lload 3
      // 080: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: iload 30
      // 088: sipush 18237
      // 08b: ldc2_w 1164117206845332993
      // 08e: lload 3
      // 08f: lxor
      // 090: ldc2_w -4306518103555085187
      // 093: lload 3
      // 094: lcmp
      // 095: ifgt 0af
      // 098: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ixor
      // 09e: istore 31
      // 0a0: aload 22
      // 0a2: ifnull 583
      // 0a5: iload 30
      // 0a7: sipush 25811
      // 0aa: ldc2_w 3992016682696719840
      // 0ad: lload 3
      // 0ae: lxor
      // 0af: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: ixor
      // 0b5: goto 0c2
      // 0b8: ldc2_w 6446555899744445243
      // 0bb: lload 3
      // 0bc: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: istore 31
      // 0c4: aload 22
      // 0c6: ifnull 583
      // 0c9: aload 0
      // 0ca: getfield a/LH.r Z
      // 0cd: aload 22
      // 0cf: ifnonnull 12b
      // 0d2: lconst_1
      // 0d3: lload 3
      // 0d4: lcmp
      // 0d5: ifgt 596
      // 0d8: goto 0e5
      // 0db: ldc2_w 6446555899744445243
      // 0de: lload 3
      // 0df: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: dup
      // 0e6: lload 3
      // 0e7: lconst_1
      // 0e8: lcmp
      // 0e9: ifle 11d
      // 0ec: istore 30
      // 0ee: ifeq 10e
      // 0f1: iload 30
      // 0f3: sipush 7579
      // 0f6: ldc2_w 3895007307618403500
      // 0f9: lload 3
      // 0fa: lconst_0
      // 0fb: lcmp
      // 0fc: ifle 590
      // 0ff: lload 3
      // 100: lxor
      // 101: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ixor
      // 107: istore 31
      // 109: aload 22
      // 10b: ifnull 583
      // 10e: iload 30
      // 110: sipush 21433
      // 113: ldc2_w 5407680064104794756
      // 116: lload 3
      // 117: lxor
      // 118: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ixor
      // 11e: goto 12b
      // 121: ldc2_w 6446555899744445243
      // 124: lload 3
      // 125: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: istore 31
      // 12d: aload 22
      // 12f: ifnull 583
      // 132: return
      // 133: aload 6
      // 135: dup
      // 136: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 139: pop
      // 13a: astore 23
      // 13c: bipush 0
      // 13d: istore 24
      // 13f: aload 23
      // 141: aload 22
      // 143: ifnonnull 340
      // 146: iload 24
      // 148: invokedynamic typeSwitch (La/My;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/M8, a/Mo, a/Mk, a/MY, a/MW ]
      // 14d: tableswitch 45 0 4 65 191 292 396 484
      // 170: ldc2_w 6446555899744445243
      // 173: lload 3
      // 174: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: athrow
      // 17a: new java/lang/MatchException
      // 17d: dup
      // 17e: aconst_null
      // 17f: aconst_null
      // 180: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 183: athrow
      // 184: ldc2_w 6446555899744445243
      // 187: lload 3
      // 188: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: aload 23
      // 190: checkcast a/M8
      // 193: astore 25
      // 195: aload 0
      // 196: getfield a/LH.N Ljava/lang/foreign/MemorySegment;
      // 199: lconst_0
      // 19a: bipush 0
      // 19b: bipush 0
      // 19c: aload 25
      // 19e: ldc2_w 6446763390252074300
      // 1a1: lload 3
      // 1a2: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: ifeq 1b8
      // 1aa: lconst_1
      // 1ab: goto 1b9
      // 1ae: ldc2_w 6446555899744445243
      // 1b1: lload 3
      // 1b2: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: lconst_0
      // 1b9: lstore 19
      // 1bb: istore 21
      // 1bd: lload 9
      // 1bf: iload 21
      // 1c1: lload 19
      // 1c3: bipush 6
      // 1c5: anewarray 4
      // 1c8: dup_x2
      // 1c9: dup_x2
      // 1ca: pop
      // 1cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ce: bipush 5
      // 1cf: swap
      // 1d0: aastore
      // 1d1: dup_x1
      // 1d2: swap
      // 1d3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d6: bipush 4
      // 1d7: swap
      // 1d8: aastore
      // 1d9: dup_x2
      // 1da: dup_x2
      // 1db: pop
      // 1dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1df: bipush 3
      // 1e0: swap
      // 1e1: aastore
      // 1e2: dup_x1
      // 1e3: swap
      // 1e4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e7: bipush 2
      // 1e8: swap
      // 1e9: aastore
      // 1ea: dup_x2
      // 1eb: dup_x2
      // 1ec: pop
      // 1ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f0: bipush 1
      // 1f1: swap
      // 1f2: aastore
      // 1f3: dup_x1
      // 1f4: swap
      // 1f5: bipush 0
      // 1f6: swap
      // 1f7: aastore
      // 1f8: ldc2_w 6445390457460298634
      // 1fb: lload 3
      // 1fc: invokedynamic q (Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: lconst_0
      // 202: lload 3
      // 203: lcmp
      // 204: ifge 3b9
      // 207: aload 22
      // 209: ifnull 3b9
      // 20c: aload 23
      // 20e: checkcast a/Mo
      // 211: astore 26
      // 213: lload 3
      // 214: lconst_1
      // 215: lcmp
      // 216: ifle 3b9
      // 219: aload 22
      // 21b: aload 0
      // 21c: getfield a/LH.N Ljava/lang/foreign/MemorySegment;
      // 21f: lconst_0
      // 220: bipush 1
      // 221: lload 9
      // 223: bipush 0
      // 224: aload 26
      // 226: ldc2_w 6434588424419322171
      // 229: lload 3
      // 22a: invokedynamic X (Ljava/lang/Object;JJ)I bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: i2l
      // 230: bipush 6
      // 232: anewarray 4
      // 235: dup_x2
      // 236: dup_x2
      // 237: pop
      // 238: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23b: bipush 5
      // 23c: swap
      // 23d: aastore
      // 23e: dup_x1
      // 23f: swap
      // 240: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 243: bipush 4
      // 244: swap
      // 245: aastore
      // 246: dup_x2
      // 247: dup_x2
      // 248: pop
      // 249: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24c: bipush 3
      // 24d: swap
      // 24e: aastore
      // 24f: dup_x1
      // 250: swap
      // 251: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 254: bipush 2
      // 255: swap
      // 256: aastore
      // 257: dup_x2
      // 258: dup_x2
      // 259: pop
      // 25a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25d: bipush 1
      // 25e: swap
      // 25f: aastore
      // 260: dup_x1
      // 261: swap
      // 262: bipush 0
      // 263: swap
      // 264: aastore
      // 265: ldc2_w 6445390457460298634
      // 268: lload 3
      // 269: invokedynamic q (Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: ifnull 3b9
      // 271: aload 23
      // 273: checkcast a/Mk
      // 276: astore 27
      // 278: lconst_1
      // 279: lload 3
      // 27a: lcmp
      // 27b: ifgt 3b9
      // 27e: aload 22
      // 280: aload 0
      // 281: getfield a/LH.N Ljava/lang/foreign/MemorySegment;
      // 284: lconst_0
      // 285: bipush 2
      // 286: lload 9
      // 288: bipush 0
      // 289: aload 27
      // 28b: ldc2_w 6445703793930711712
      // 28e: lload 3
      // 28f: invokedynamic X (Ljava/lang/Object;JJ)F bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: invokestatic java/lang/Float.floatToRawIntBits (F)I
      // 297: i2l
      // 298: bipush 6
      // 29a: anewarray 4
      // 29d: dup_x2
      // 29e: dup_x2
      // 29f: pop
      // 2a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a3: bipush 5
      // 2a4: swap
      // 2a5: aastore
      // 2a6: dup_x1
      // 2a7: swap
      // 2a8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2ab: bipush 4
      // 2ac: swap
      // 2ad: aastore
      // 2ae: dup_x2
      // 2af: dup_x2
      // 2b0: pop
      // 2b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b4: bipush 3
      // 2b5: swap
      // 2b6: aastore
      // 2b7: dup_x1
      // 2b8: swap
      // 2b9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2bc: bipush 2
      // 2bd: swap
      // 2be: aastore
      // 2bf: dup_x2
      // 2c0: dup_x2
      // 2c1: pop
      // 2c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c5: bipush 1
      // 2c6: swap
      // 2c7: aastore
      // 2c8: dup_x1
      // 2c9: swap
      // 2ca: bipush 0
      // 2cb: swap
      // 2cc: aastore
      // 2cd: ldc2_w 6445390457460298634
      // 2d0: lload 3
      // 2d1: invokedynamic q (Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: ifnull 3b9
      // 2d9: aload 23
      // 2db: checkcast a/MY
      // 2de: astore 28
      // 2e0: lload 3
      // 2e1: lconst_1
      // 2e2: lcmp
      // 2e3: iflt 3b9
      // 2e6: aload 22
      // 2e8: aload 0
      // 2e9: getfield a/LH.N Ljava/lang/foreign/MemorySegment;
      // 2ec: lconst_0
      // 2ed: aload 28
      // 2ef: ldc2_w 6433852221553451524
      // 2f2: lload 3
      // 2f3: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: aload 0
      // 2f9: getfield a/LH.j La/IT;
      // 2fc: lload 11
      // 2fe: dup2_x1
      // 2ff: pop2
      // 300: bipush 5
      // 301: anewarray 4
      // 304: dup_x1
      // 305: swap
      // 306: bipush 4
      // 307: swap
      // 308: aastore
      // 309: dup_x2
      // 30a: dup_x2
      // 30b: pop
      // 30c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30f: bipush 3
      // 310: swap
      // 311: aastore
      // 312: dup_x1
      // 313: swap
      // 314: bipush 2
      // 315: swap
      // 316: aastore
      // 317: dup_x2
      // 318: dup_x2
      // 319: pop
      // 31a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31d: bipush 1
      // 31e: swap
      // 31f: aastore
      // 320: dup_x1
      // 321: swap
      // 322: bipush 0
      // 323: swap
      // 324: aastore
      // 325: ldc2_w 6435427502187598989
      // 328: lload 3
      // 329: invokedynamic q (Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: ifnull 3b9
      // 331: aload 23
      // 333: goto 340
      // 336: ldc2_w 6446555899744445243
      // 339: lload 3
      // 33a: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33f: athrow
      // 340: checkcast a/MW
      // 343: astore 29
      // 345: aload 0
      // 346: getfield a/LH.N Ljava/lang/foreign/MemorySegment;
      // 349: lconst_0
      // 34a: bipush 4
      // 34b: lload 9
      // 34d: iload 5
      // 34f: aload 0
      // 350: getfield a/LH.g La/ld;
      // 353: aload 29
      // 355: ldc2_w 6434260287822653805
      // 358: lload 3
      // 359: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: lload 17
      // 360: bipush 2
      // 361: anewarray 4
      // 364: dup_x2
      // 365: dup_x2
      // 366: pop
      // 367: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 36a: bipush 1
      // 36b: swap
      // 36c: aastore
      // 36d: dup_x1
      // 36e: swap
      // 36f: bipush 0
      // 370: swap
      // 371: aastore
      // 372: ldc2_w 6446730953769465963
      // 375: lload 3
      // 376: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: bipush 6
      // 37d: anewarray 4
      // 380: dup_x2
      // 381: dup_x2
      // 382: pop
      // 383: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 386: bipush 5
      // 387: swap
      // 388: aastore
      // 389: dup_x1
      // 38a: swap
      // 38b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 38e: bipush 4
      // 38f: swap
      // 390: aastore
      // 391: dup_x2
      // 392: dup_x2
      // 393: pop
      // 394: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 397: bipush 3
      // 398: swap
      // 399: aastore
      // 39a: dup_x1
      // 39b: swap
      // 39c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 39f: bipush 2
      // 3a0: swap
      // 3a1: aastore
      // 3a2: dup_x2
      // 3a3: dup_x2
      // 3a4: pop
      // 3a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a8: bipush 1
      // 3a9: swap
      // 3aa: aastore
      // 3ab: dup_x1
      // 3ac: swap
      // 3ad: bipush 0
      // 3ae: swap
      // 3af: aastore
      // 3b0: ldc2_w 6445390457460298634
      // 3b3: lload 3
      // 3b4: invokedynamic q (Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: aload 0
      // 3ba: getfield a/LH.s La/eQ;
      // 3bd: sipush 21896
      // 3c0: ldc2_w 6227600494468762806
      // 3c3: lload 3
      // 3c4: lxor
      // 3c5: lconst_1
      // 3c6: lload 3
      // 3c7: lcmp
      // 3c8: ifge 49c
      // 3cb: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d0: bipush 1
      // 3d1: anewarray 4
      // 3d4: dup_x1
      // 3d5: swap
      // 3d6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3d9: bipush 0
      // 3da: swap
      // 3db: aastore
      // 3dc: ldc2_w 6446352216686775829
      // 3df: lload 3
      // 3e0: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e5: aload 22
      // 3e7: ifnonnull 50c
      // 3ea: pop
      // 3eb: aload 0
      // 3ec: getfield a/LH.s La/eQ;
      // 3ef: bipush 1
      // 3f0: aload 0
      // 3f1: getfield a/LH.S J
      // 3f4: bipush 2
      // 3f5: anewarray 4
      // 3f8: dup_x2
      // 3f9: dup_x2
      // 3fa: pop
      // 3fb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3fe: bipush 1
      // 3ff: swap
      // 400: aastore
      // 401: dup_x1
      // 402: swap
      // 403: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 406: bipush 0
      // 407: swap
      // 408: aastore
      // 409: ldc2_w 6445075125971873170
      // 40c: lload 3
      // 40d: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 412: aload 0
      // 413: lconst_1
      // 414: lload 3
      // 415: lcmp
      // 416: ifge 509
      // 419: getfield a/LH.s La/eQ;
      // 41c: bipush 2
      // 41d: lload 7
      // 41f: bipush 2
      // 420: anewarray 4
      // 423: dup_x2
      // 424: dup_x2
      // 425: pop
      // 426: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 429: bipush 1
      // 42a: swap
      // 42b: aastore
      // 42c: dup_x1
      // 42d: swap
      // 42e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 431: bipush 0
      // 432: swap
      // 433: aastore
      // 434: ldc2_w 6445075125971873170
      // 437: lload 3
      // 438: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: aload 0
      // 43e: getfield a/LH.s La/eQ;
      // 441: bipush 3
      // 442: iload 2
      // 443: i2l
      // 444: bipush 2
      // 445: anewarray 4
      // 448: dup_x2
      // 449: dup_x2
      // 44a: pop
      // 44b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 44e: bipush 1
      // 44f: swap
      // 450: aastore
      // 451: dup_x1
      // 452: swap
      // 453: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 456: bipush 0
      // 457: swap
      // 458: aastore
      // 459: ldc2_w 6445075125971873170
      // 45c: lload 3
      // 45d: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: aload 0
      // 463: getfield a/LH.s La/eQ;
      // 466: bipush 4
      // 467: aload 0
      // 468: getfield a/LH.N Ljava/lang/foreign/MemorySegment;
      // 46b: invokeinterface java/lang/foreign/MemorySegment.address ()J 1
      // 470: bipush 2
      // 471: anewarray 4
      // 474: dup_x2
      // 475: dup_x2
      // 476: pop
      // 477: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 47a: bipush 1
      // 47b: swap
      // 47c: aastore
      // 47d: dup_x1
      // 47e: swap
      // 47f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 482: bipush 0
      // 483: swap
      // 484: aastore
      // 485: ldc2_w 6445075125971873170
      // 488: lload 3
      // 489: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48e: aload 0
      // 48f: getfield a/LH.s La/eQ;
      // 492: bipush 5
      // 493: aload 0
      // 494: getfield a/LH.b Ljava/lang/foreign/MemorySegment;
      // 497: invokeinterface java/lang/foreign/MemorySegment.address ()J 1
      // 49c: bipush 2
      // 49d: anewarray 4
      // 4a0: dup_x2
      // 4a1: dup_x2
      // 4a2: pop
      // 4a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a6: bipush 1
      // 4a7: swap
      // 4a8: aastore
      // 4a9: dup_x1
      // 4aa: swap
      // 4ab: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4ae: bipush 0
      // 4af: swap
      // 4b0: aastore
      // 4b1: ldc2_w 6445075125971873170
      // 4b4: lload 3
      // 4b5: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ba: aload 0
      // 4bb: aload 0
      // 4bc: getfield a/LH.s La/eQ;
      // 4bf: bipush 0
      // 4c0: anewarray 4
      // 4c3: ldc2_w 6445490789609032649
      // 4c6: lload 3
      // 4c7: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cc: lload 15
      // 4ce: bipush 2
      // 4cf: anewarray 4
      // 4d2: dup_x2
      // 4d3: dup_x2
      // 4d4: pop
      // 4d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d8: bipush 1
      // 4d9: swap
      // 4da: aastore
      // 4db: dup_x2
      // 4dc: dup_x2
      // 4dd: pop
      // 4de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e1: bipush 0
      // 4e2: swap
      // 4e3: aastore
      // 4e4: ldc2_w 6433809563577900676
      // 4e7: lload 3
      // 4e8: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ed: ifeq 508
      // 4f0: goto 4fd
      // 4f3: ldc2_w 6446555899744445243
      // 4f6: lload 3
      // 4f7: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fc: athrow
      // 4fd: return
      // 4fe: ldc2_w 6446555899744445243
      // 501: lload 3
      // 502: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 507: athrow
      // 508: aload 0
      // 509: getfield a/LH.b Ljava/lang/foreign/MemorySegment;
      // 50c: getstatic java/lang/foreign/ValueLayout.JAVA_LONG Ljava/lang/foreign/ValueLayout$OfLong;
      // 50f: lconst_0
      // 510: invokeinterface java/lang/foreign/MemorySegment.get (Ljava/lang/foreign/ValueLayout$OfLong;J)J 4
      // 515: lstore 23
      // 517: lload 3
      // 518: lconst_1
      // 519: lcmp
      // 51a: iflt 575
      // 51d: lload 23
      // 51f: lconst_0
      // 520: lcmp
      // 521: ifeq 582
      // 524: aload 0
      // 525: getfield a/LH.g La/ld;
      // 528: lload 23
      // 52a: aload 0
      // 52b: getfield a/LH.b Ljava/lang/foreign/MemorySegment;
      // 52e: getstatic java/lang/foreign/ValueLayout.JAVA_INT Ljava/lang/foreign/ValueLayout$OfInt;
      // 531: sipush 17532
      // 534: ldc2_w 2827728174616444376
      // 537: lload 3
      // 538: lxor
      // 539: invokedynamic l (IJ)J bsm=a/LH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53e: invokeinterface java/lang/foreign/MemorySegment.get (Ljava/lang/foreign/ValueLayout$OfInt;J)I 4
      // 543: aload 0
      // 544: getfield a/LH.N Ljava/lang/foreign/MemorySegment;
      // 547: lload 13
      // 549: bipush 4
      // 54a: anewarray 4
      // 54d: dup_x2
      // 54e: dup_x2
      // 54f: pop
      // 550: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 553: bipush 3
      // 554: swap
      // 555: aastore
      // 556: dup_x1
      // 557: swap
      // 558: bipush 2
      // 559: swap
      // 55a: aastore
      // 55b: dup_x1
      // 55c: swap
      // 55d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 560: bipush 1
      // 561: swap
      // 562: aastore
      // 563: dup_x2
      // 564: dup_x2
      // 565: pop
      // 566: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 569: bipush 0
      // 56a: swap
      // 56b: aastore
      // 56c: ldc2_w 6434077206759204577
      // 56f: lload 3
      // 570: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 575: goto 582
      // 578: ldc2_w 6446555899744445243
      // 57b: lload 3
      // 57c: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: athrow
      // 582: return
      // 583: iload 31
      // 585: iload 30
      // 587: ixor
      // 588: sipush 18237
      // 58b: ldc2_w 1164117206845332993
      // 58e: lload 3
      // 58f: lxor
      // 590: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 595: ixor
      // 596: tableswitch 30 0 3 -1229 -1123 -1124 -1124
      // 5b4: aconst_null
      // 5b5: athrow
      // try (65 -> 68): 69 java/lang/RuntimeException
      // try (85 -> 94): 95 java/lang/RuntimeException
      // try (100 -> 106): 111 java/lang/RuntimeException
      // try (134 -> 143): 144 java/lang/RuntimeException
      // try (159 -> 165): 165 java/lang/RuntimeException
      // try (162 -> 175): 175 java/lang/RuntimeException
      // try (182 -> 194): 194 java/lang/RuntimeException
      // try (387 -> 436): 437 java/lang/RuntimeException
      // try (516 -> 690): 691 java/lang/RuntimeException
      // try (540 -> 696): 696 java/lang/RuntimeException
      // try (710 -> 759): 760 java/lang/RuntimeException
   }

   long z(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 7
      // 017: dup
      // 018: bipush 2
      // 019: aaload
      // 01a: checkcast java/lang/Long
      // 01d: invokevirtual java/lang/Long.longValue ()J
      // 020: lstore 2
      // 021: dup
      // 022: bipush 3
      // 023: aaload
      // 024: checkcast java/lang/Long
      // 027: invokevirtual java/lang/Long.longValue ()J
      // 02a: lstore 4
      // 02c: pop
      // 02d: getstatic a/LH.c J
      // 030: lload 4
      // 032: lxor
      // 033: lstore 4
      // 035: lload 4
      // 037: dup2
      // 038: ldc2_w 87346542686723
      // 03b: lxor
      // 03c: lstore 9
      // 03e: dup2
      // 03f: ldc2_w 32586153930334
      // 042: lxor
      // 043: lstore 11
      // 045: dup2
      // 046: ldc2_w 130102051566878
      // 049: lxor
      // 04a: lstore 13
      // 04c: pop2
      // 04d: aload 0
      // 04e: getfield a/LH.s La/eQ;
      // 051: sipush 26337
      // 054: ldc2_w 7925470944652899414
      // 057: lload 4
      // 059: lxor
      // 05a: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: bipush 1
      // 060: anewarray 4
      // 063: dup_x1
      // 064: swap
      // 065: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 068: bipush 0
      // 069: swap
      // 06a: aastore
      // 06b: ldc2_w 5977466724127131031
      // 06e: lload 4
      // 070: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: pop
      // 076: aload 0
      // 077: getfield a/LH.s La/eQ;
      // 07a: bipush 1
      // 07b: aload 0
      // 07c: getfield a/LH.S J
      // 07f: bipush 2
      // 080: anewarray 4
      // 083: dup_x2
      // 084: dup_x2
      // 085: pop
      // 086: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 089: bipush 1
      // 08a: swap
      // 08b: aastore
      // 08c: dup_x1
      // 08d: swap
      // 08e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 091: bipush 0
      // 092: swap
      // 093: aastore
      // 094: ldc2_w 5977315550244136464
      // 097: lload 4
      // 099: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: aload 0
      // 09f: getfield a/LH.s La/eQ;
      // 0a2: bipush 2
      // 0a3: lload 7
      // 0a5: bipush 2
      // 0a6: anewarray 4
      // 0a9: dup_x2
      // 0aa: dup_x2
      // 0ab: pop
      // 0ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0af: bipush 1
      // 0b0: swap
      // 0b1: aastore
      // 0b2: dup_x1
      // 0b3: swap
      // 0b4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b7: bipush 0
      // 0b8: swap
      // 0b9: aastore
      // 0ba: ldc2_w 5977315550244136464
      // 0bd: lload 4
      // 0bf: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w 5967084165447343172
      // 0c7: lload 4
      // 0c9: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: aload 0
      // 0cf: getfield a/LH.s La/eQ;
      // 0d2: bipush 3
      // 0d3: iload 6
      // 0d5: i2l
      // 0d6: bipush 2
      // 0d7: anewarray 4
      // 0da: dup_x2
      // 0db: dup_x2
      // 0dc: pop
      // 0dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e0: bipush 1
      // 0e1: swap
      // 0e2: aastore
      // 0e3: dup_x1
      // 0e4: swap
      // 0e5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e8: bipush 0
      // 0e9: swap
      // 0ea: aastore
      // 0eb: ldc2_w 5977315550244136464
      // 0ee: lload 4
      // 0f0: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: aload 0
      // 0f6: getfield a/LH.s La/eQ;
      // 0f9: bipush 4
      // 0fa: lload 2
      // 0fb: bipush 2
      // 0fc: anewarray 4
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 105: bipush 1
      // 106: swap
      // 107: aastore
      // 108: dup_x1
      // 109: swap
      // 10a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10d: bipush 0
      // 10e: swap
      // 10f: aastore
      // 110: ldc2_w 5977315550244136464
      // 113: lload 4
      // 115: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: astore 15
      // 11c: aload 0
      // 11d: getfield a/LH.s La/eQ;
      // 120: bipush 0
      // 121: anewarray 4
      // 124: ldc2_w 5976499658032726091
      // 127: lload 4
      // 129: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: lstore 16
      // 130: aload 0
      // 131: getfield a/LH.g La/ld;
      // 134: lload 13
      // 136: bipush 1
      // 137: anewarray 4
      // 13a: dup_x2
      // 13b: dup_x2
      // 13c: pop
      // 13d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 140: bipush 0
      // 141: swap
      // 142: aastore
      // 143: ldc2_w 5966518001530053537
      // 146: lload 4
      // 148: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: lload 16
      // 14f: aload 15
      // 151: ifnonnull 198
      // 154: lconst_0
      // 155: lcmp
      // 156: ifne 197
      // 159: goto 167
      // 15c: ldc2_w 5977672056174373049
      // 15f: lload 4
      // 161: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: new java/lang/IllegalStateException
      // 16a: dup
      // 16b: aload 0
      // 16c: getfield a/LH.s La/eQ;
      // 16f: lload 9
      // 171: bipush 1
      // 172: anewarray 4
      // 175: dup_x2
      // 176: dup_x2
      // 177: pop
      // 178: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17b: bipush 0
      // 17c: swap
      // 17d: aastore
      // 17e: ldc2_w 5966687863928093307
      // 181: lload 4
      // 183: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 18b: athrow
      // 18c: ldc2_w 5977672056174373049
      // 18f: lload 4
      // 191: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: athrow
      // 197: lload 2
      // 198: lconst_0
      // 199: lcmp
      // 19a: aload 15
      // 19c: ifnonnull 226
      // 19f: ifne 1dd
      // 1a2: goto 1b0
      // 1a5: ldc2_w 5977672056174373049
      // 1a8: lload 4
      // 1aa: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: aload 0
      // 1b1: lload 11
      // 1b3: bipush 1
      // 1b4: anewarray 4
      // 1b7: dup_x2
      // 1b8: dup_x2
      // 1b9: pop
      // 1ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bd: bipush 0
      // 1be: swap
      // 1bf: aastore
      // 1c0: ldc2_w 5978473642315383273
      // 1c3: lload 4
      // 1c5: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: aload 15
      // 1cc: ifnull 247
      // 1cf: goto 1dd
      // 1d2: ldc2_w 5977672056174373049
      // 1d5: lload 4
      // 1d7: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: athrow
      // 1dd: aload 0
      // 1de: sipush 4746
      // 1e1: ldc2_w 4839438843617558588
      // 1e4: lload 4
      // 1e6: lxor
      // 1e7: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: putfield a/LH.l Z
      // 1ef: aload 0
      // 1f0: aload 15
      // 1f2: ifnonnull 22a
      // 1f5: goto 203
      // 1f8: ldc2_w 5977672056174373049
      // 1fb: lload 4
      // 1fd: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: athrow
      // 203: sipush 2651
      // 206: ldc2_w 3676988947237886185
      // 209: lload 4
      // 20b: lxor
      // 20c: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: putfield a/LH.D Z
      // 214: aload 0
      // 215: getfield a/LH.O Z
      // 218: goto 226
      // 21b: ldc2_w 5977672056174373049
      // 21e: lload 4
      // 220: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: athrow
      // 226: ifne 247
      // 229: aload 0
      // 22a: getfield a/LH.d La/Lu;
      // 22d: aload 0
      // 22e: getfield a/LH.d La/Lu;
      // 231: ldc2_w 5963065155324679968
      // 234: lload 4
      // 236: invokedynamic X (Ljava/lang/Object;JJ)I bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: bipush 1
      // 23c: iadd
      // 23d: ldc2_w 5977908567545262191
      // 240: lload 4
      // 242: invokedynamic X (Ljava/lang/Object;IJJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: lload 16
      // 249: lreturn
      // try (165 -> 186): 187 java/lang/RuntimeException
      // try (183 -> 210): 210 java/lang/RuntimeException
      // try (215 -> 220): 221 java/lang/RuntimeException
      // try (219 -> 241): 242 java/lang/RuntimeException
      // try (225 -> 256): 257 java/lang/RuntimeException
      // try (246 -> 269): 270 java/lang/RuntimeException
   }

   void Y(Object[] param1) {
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
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 6
      // 021: pop
      // 022: getstatic a/LH.c J
      // 025: lload 6
      // 027: lxor
      // 028: lstore 6
      // 02a: lload 6
      // 02c: dup2
      // 02d: ldc2_w 29077409070299
      // 030: lxor
      // 031: lstore 8
      // 033: pop2
      // 034: ldc2_w 2896398414291773113
      // 037: lload 6
      // 039: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: astore 10
      // 040: aload 0
      // 041: aload 10
      // 043: ifnonnull 105
      // 046: getfield a/LH.o Z
      // 049: ifne 139
      // 04c: goto 05a
      // 04f: ldc2_w 2885032189111046724
      // 052: lload 6
      // 054: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 0
      // 05b: getfield a/LH.s La/eQ;
      // 05e: sipush 20143
      // 061: ldc2_w 1035279184859457254
      // 064: lload 6
      // 066: lxor
      // 067: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: bipush 1
      // 06d: anewarray 4
      // 070: dup_x1
      // 071: swap
      // 072: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 075: bipush 0
      // 076: swap
      // 077: aastore
      // 078: ldc2_w 2884975837400383338
      // 07b: lload 6
      // 07d: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: pop
      // 083: aload 0
      // 084: getfield a/LH.s La/eQ;
      // 087: bipush 1
      // 088: aload 0
      // 089: getfield a/LH.S J
      // 08c: bipush 2
      // 08d: anewarray 4
      // 090: dup_x2
      // 091: dup_x2
      // 092: pop
      // 093: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 096: bipush 1
      // 097: swap
      // 098: aastore
      // 099: dup_x1
      // 09a: swap
      // 09b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09e: bipush 0
      // 09f: swap
      // 0a0: aastore
      // 0a1: ldc2_w 2886513512555551981
      // 0a4: lload 6
      // 0a6: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 0
      // 0ac: getfield a/LH.s La/eQ;
      // 0af: bipush 2
      // 0b0: lload 2
      // 0b1: bipush 2
      // 0b2: anewarray 4
      // 0b5: dup_x2
      // 0b6: dup_x2
      // 0b7: pop
      // 0b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bb: bipush 1
      // 0bc: swap
      // 0bd: aastore
      // 0be: dup_x1
      // 0bf: swap
      // 0c0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c3: bipush 0
      // 0c4: swap
      // 0c5: aastore
      // 0c6: ldc2_w 2886513512555551981
      // 0c9: lload 6
      // 0cb: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: aload 0
      // 0d1: getfield a/LH.s La/eQ;
      // 0d4: bipush 3
      // 0d5: lload 4
      // 0d7: bipush 2
      // 0d8: anewarray 4
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e1: bipush 1
      // 0e2: swap
      // 0e3: aastore
      // 0e4: dup_x1
      // 0e5: swap
      // 0e6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e9: bipush 0
      // 0ea: swap
      // 0eb: aastore
      // 0ec: ldc2_w 2886513512555551981
      // 0ef: lload 6
      // 0f1: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: aload 0
      // 0f7: goto 105
      // 0fa: ldc2_w 2885032189111046724
      // 0fd: lload 6
      // 0ff: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 0
      // 106: getfield a/LH.s La/eQ;
      // 109: bipush 0
      // 10a: anewarray 4
      // 10d: ldc2_w 2886119804606724790
      // 110: lload 6
      // 112: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: lload 8
      // 119: bipush 2
      // 11a: anewarray 4
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: bipush 1
      // 124: swap
      // 125: aastore
      // 126: dup_x2
      // 127: dup_x2
      // 128: pop
      // 129: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12c: bipush 0
      // 12d: swap
      // 12e: aastore
      // 12f: ldc2_w 2899993575396287262
      // 132: lload 6
      // 134: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: return
      // try (34 -> 39): 40 java/lang/RuntimeException
      // try (37 -> 131): 132 java/lang/RuntimeException
   }

   long[] e(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      return new long[]{
         c<"ë">(this.s, 6956737111235550735L, var2),
         c<"ë">(this.g, 6968606267048848496L, var2),
         c<"ë">(this.g, 6955886369264431861L, var2),
         this.R,
         c<"ë">(this.g, 6955973247605644130L, var2) + c<"ë">(this.E, 6955395584814499797L, var2)
      };
   }

   int y(Object[] param1) {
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
      // 0c: getstatic a/LH.c J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -2416926867973713666
      // 15: lload 2
      // 16: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 78
      // 23: getfield a/LH.o Z
      // 26: ifne 6a
      // 29: goto 36
      // 2c: ldc2_w -2427726419195730941
      // 2f: lload 2
      // 30: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/LH.S J
      // 3a: lload 2
      // 3b: lconst_1
      // 3c: lcmp
      // 3d: iflt eb
      // 40: lconst_0
      // 41: aload 4
      // 43: ifnonnull e8
      // 46: goto 53
      // 49: ldc2_w -2427726419195730941
      // 4c: lload 2
      // 4d: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: lcmp
      // 54: lconst_0
      // 55: lload 2
      // 56: lcmp
      // 57: ifge cd
      // 5a: ifne 7c
      // 5d: goto 6a
      // 60: ldc2_w -2427726419195730941
      // 63: lload 2
      // 64: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 0
      // 6b: goto 78
      // 6e: ldc2_w -2427726419195730941
      // 71: lload 2
      // 72: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: getfield a/LH.z I
      // 7b: ireturn
      // 7c: aload 0
      // 7d: getfield a/LH.s La/eQ;
      // 80: sipush 3588
      // 83: ldc2_w 5316029912591945732
      // 86: lload 2
      // 87: lxor
      // 88: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: bipush 1
      // 8e: anewarray 4
      // 91: dup_x1
      // 92: swap
      // 93: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 96: bipush 0
      // 97: swap
      // 98: aastore
      // 99: ldc2_w -2427944945380996819
      // 9c: lload 2
      // 9d: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: pop
      // a3: sipush 11765
      // a6: aload 0
      // a7: getfield a/LH.s La/eQ;
      // aa: bipush 1
      // ab: aload 0
      // ac: getfield a/LH.S J
      // af: bipush 2
      // b0: anewarray 4
      // b3: dup_x2
      // b4: dup_x2
      // b5: pop
      // b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b9: bipush 1
      // ba: swap
      // bb: aastore
      // bc: dup_x1
      // bd: swap
      // be: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c1: bipush 0
      // c2: swap
      // c3: aastore
      // c4: ldc2_w -2429201145630758230
      // c7: lload 2
      // c8: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: ldc2_w 7609881586365272940
      // d0: lload 2
      // d1: lxor
      // d2: invokedynamic l (IJ)J bsm=a/LH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: aload 0
      // d8: getfield a/LH.s La/eQ;
      // db: bipush 0
      // dc: anewarray 4
      // df: ldc2_w -2428913022941246223
      // e2: lload 2
      // e3: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e8: invokestatic java/lang/Math.min (JJ)J
      // eb: l2i
      // ec: ireturn
      // try (16 -> 21): 22 java/lang/RuntimeException
      // try (19 -> 35): 36 java/lang/RuntimeException
      // try (26 -> 46): 47 java/lang/RuntimeException
      // try (40 -> 52): 53 java/lang/RuntimeException
   }

   int K(Object[] param1) {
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
      // 0c: getstatic a/LH.c J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -3746411793068375415
      // 15: lload 2
      // 16: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: bipush 0
      // 1c: istore 6
      // 1e: astore 5
      // 20: iload 6
      // 22: aload 0
      // 23: getfield a/LH.a La/yw;
      // 26: ldc2_w -3746449927032898941
      // 29: lload 2
      // 2a: invokedynamic ë (Ljava/lang/Object;JJ)La/KI; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: ldc2_w -3742700328841573312
      // 32: lload 2
      // 33: invokedynamic ë (Ljava/lang/Object;JJ)[La/_A; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: arraylength
      // 39: if_icmpge 9c
      // 3c: aload 0
      // 3d: getfield a/LH.a La/yw;
      // 40: ldc2_w -3746449927032898941
      // 43: lload 2
      // 44: invokedynamic ë (Ljava/lang/Object;JJ)La/KI; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ldc2_w -3742700328841573312
      // 4c: lload 2
      // 4d: invokedynamic ë (Ljava/lang/Object;JJ)[La/_A; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: iload 6
      // 54: aaload
      // 55: ldc2_w -3743405623438971453
      // 58: lload 2
      // 59: invokedynamic X (Ljava/lang/Object;JJ)La/QR; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ldc2_w -3730339832113919742
      // 61: lload 2
      // 62: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: aload 1
      // 68: bipush 0
      // 69: aaload
      // 6a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 6d: aload 5
      // 6f: ifnonnull 93
      // 72: ifeq 94
      // 75: goto 82
      // 78: ldc2_w -3730757111974005132
      // 7b: lload 2
      // 7c: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: iload 6
      // 84: bipush 1
      // 85: iadd
      // 86: goto 93
      // 89: ldc2_w -3730757111974005132
      // 8c: lload 2
      // 8d: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: ireturn
      // 94: iinc 6 1
      // 97: aload 5
      // 99: ifnull 20
      // 9c: lload 2
      // 9d: ldc2_w -5828448723555725588
      // a0: lcmp
      // a1: ifle 3c
      // a4: new java/lang/IllegalArgumentException
      // a7: dup
      // a8: aconst_null
      // a9: pop
      // aa: aconst_null
      // ab: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // ae: athrow
      // try (29 -> 52): 53 java/lang/RuntimeException
      // try (51 -> 60): 61 java/lang/RuntimeException
   }

   @Nullable Jl W(Object[] var1) {
      OB var4 = (OB)var1[0];
      long var2 = (Long)var1[1];
      var2 = c ^ var2;
      long var5 = var2 ^ 44075304549731L;
      return c<"X">(this.E, new Object[]{var5, var4}, 1737785529837069363L, var2);
   }

   void U(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/LH.c J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w 113975959088308
      // 00b: lxor
      // 00c: lstore 3
      // 00d: dup2
      // 00e: ldc2_w 70723435765154
      // 011: lxor
      // 012: lstore 5
      // 014: dup2
      // 015: ldc2_w 101572303719865
      // 018: lxor
      // 019: lstore 7
      // 01b: pop2
      // 01c: ldc2_w 3055830182903194851
      // 01f: lload 1
      // 020: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: astore 9
      // 027: aload 0
      // 028: aload 9
      // 02a: ifnonnull 0a2
      // 02d: getfield a/LH.o Z
      // 030: ifeq 04b
      // 033: goto 040
      // 036: ldc2_w 3050026714069012510
      // 039: lload 1
      // 03a: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: return
      // 041: ldc2_w 3050026714069012510
      // 044: lload 1
      // 045: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 0
      // 04c: ldc2_w -1771898032700825695
      // 04f: lload 1
      // 050: lcmp
      // 051: ifgt 087
      // 054: aload 0
      // 055: lload 5
      // 057: bipush 1
      // 058: anewarray 4
      // 05b: dup_x2
      // 05c: dup_x2
      // 05d: pop
      // 05e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 061: bipush 0
      // 062: swap
      // 063: aastore
      // 064: ldc2_w 3057698939983829160
      // 067: lload 1
      // 068: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: putfield a/LH.z I
      // 070: aload 9
      // 072: ifnonnull 136
      // 075: aload 0
      // 076: sipush 2651
      // 079: ldc2_w 3677017322031325262
      // 07c: lload 1
      // 07d: lxor
      // 07e: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: putfield a/LH.o Z
      // 086: aload 0
      // 087: getfield a/LH.E La/z4;
      // 08a: lload 3
      // 08b: bipush 1
      // 08c: anewarray 4
      // 08f: dup_x2
      // 090: dup_x2
      // 091: pop
      // 092: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 095: bipush 0
      // 096: swap
      // 097: aastore
      // 098: ldc2_w 3050604018009031149
      // 09b: lload 1
      // 09c: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: aload 0
      // 0a2: getfield a/LH.S J
      // 0a5: lconst_0
      // 0a6: lload 1
      // 0a7: lcmp
      // 0a8: ifge 103
      // 0ab: lconst_0
      // 0ac: lcmp
      // 0ad: ifeq 12d
      // 0b0: aload 0
      // 0b1: getfield a/LH.s La/eQ;
      // 0b4: bipush 4
      // 0b5: bipush 1
      // 0b6: anewarray 4
      // 0b9: dup_x1
      // 0ba: swap
      // 0bb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0be: bipush 0
      // 0bf: swap
      // 0c0: aastore
      // 0c1: ldc2_w 3049799387226357040
      // 0c4: lload 1
      // 0c5: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: pop
      // 0cb: aload 0
      // 0cc: getfield a/LH.s La/eQ;
      // 0cf: bipush 1
      // 0d0: aload 0
      // 0d1: getfield a/LH.S J
      // 0d4: bipush 2
      // 0d5: anewarray 4
      // 0d8: dup_x2
      // 0d9: dup_x2
      // 0da: pop
      // 0db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0de: bipush 1
      // 0df: swap
      // 0e0: aastore
      // 0e1: dup_x1
      // 0e2: swap
      // 0e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e6: bipush 0
      // 0e7: swap
      // 0e8: aastore
      // 0e9: ldc2_w 3050233136534003383
      // 0ec: lload 1
      // 0ed: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: aload 0
      // 0f3: getfield a/LH.s La/eQ;
      // 0f6: bipush 0
      // 0f7: anewarray 4
      // 0fa: ldc2_w 3051154614210312428
      // 0fd: lload 1
      // 0fe: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: pop2
      // 104: aload 0
      // 105: getfield a/LH.g La/ld;
      // 108: lload 7
      // 10a: bipush 1
      // 10b: anewarray 4
      // 10e: dup_x2
      // 10f: dup_x2
      // 110: pop
      // 111: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 114: bipush 0
      // 115: swap
      // 116: aastore
      // 117: ldc2_w 3056394592319986438
      // 11a: lload 1
      // 11b: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: goto 12d
      // 123: ldc2_w 3050026714069012510
      // 126: lload 1
      // 127: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: aload 0
      // 12e: getfield a/LH.Z Ljava/lang/foreign/Arena;
      // 131: invokeinterface java/lang/foreign/Arena.close ()V 1
      // 136: goto 147
      // 139: astore 10
      // 13b: aload 0
      // 13c: getfield a/LH.Z Ljava/lang/foreign/Arena;
      // 13f: invokeinterface java/lang/foreign/Arena.close ()V 1
      // 144: aload 10
      // 146: athrow
      // 147: goto 1ef
      // 14a: astore 11
      // 14c: aload 9
      // 14e: ifnonnull 1db
      // 151: aload 0
      // 152: lload 1
      // 153: ldc2_w -314609344985347815
      // 156: lcmp
      // 157: iflt 1d3
      // 15a: getfield a/LH.S J
      // 15d: lconst_0
      // 15e: lcmp
      // 15f: ifeq 1d2
      // 162: aload 0
      // 163: getfield a/LH.s La/eQ;
      // 166: bipush 4
      // 167: bipush 1
      // 168: anewarray 4
      // 16b: dup_x1
      // 16c: swap
      // 16d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 170: bipush 0
      // 171: swap
      // 172: aastore
      // 173: ldc2_w 3049799387226357040
      // 176: lload 1
      // 177: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: pop
      // 17d: aload 0
      // 17e: getfield a/LH.s La/eQ;
      // 181: bipush 1
      // 182: aload 0
      // 183: getfield a/LH.S J
      // 186: bipush 2
      // 187: anewarray 4
      // 18a: dup_x2
      // 18b: dup_x2
      // 18c: pop
      // 18d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 190: bipush 1
      // 191: swap
      // 192: aastore
      // 193: dup_x1
      // 194: swap
      // 195: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 198: bipush 0
      // 199: swap
      // 19a: aastore
      // 19b: ldc2_w 3050233136534003383
      // 19e: lload 1
      // 19f: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: aload 0
      // 1a5: getfield a/LH.s La/eQ;
      // 1a8: bipush 0
      // 1a9: anewarray 4
      // 1ac: ldc2_w 3051154614210312428
      // 1af: lload 1
      // 1b0: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: pop2
      // 1b6: aload 0
      // 1b7: getfield a/LH.g La/ld;
      // 1ba: lload 7
      // 1bc: bipush 1
      // 1bd: anewarray 4
      // 1c0: dup_x2
      // 1c1: dup_x2
      // 1c2: pop
      // 1c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c6: bipush 0
      // 1c7: swap
      // 1c8: aastore
      // 1c9: ldc2_w 3056394592319986438
      // 1cc: lload 1
      // 1cd: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: aload 0
      // 1d3: getfield a/LH.Z Ljava/lang/foreign/Arena;
      // 1d6: invokeinterface java/lang/foreign/Arena.close ()V 1
      // 1db: goto 1ec
      // 1de: astore 12
      // 1e0: aload 0
      // 1e1: getfield a/LH.Z Ljava/lang/foreign/Arena;
      // 1e4: invokeinterface java/lang/foreign/Arena.close ()V 1
      // 1e9: aload 12
      // 1eb: athrow
      // 1ec: aload 11
      // 1ee: athrow
      // 1ef: return
      // try (82 -> 151): 152 java/lang/RuntimeException
      // try (25 -> 33): 33 java/lang/RuntimeException
      // try (22 -> 27): 28 java/lang/RuntimeException
      // try (81 -> 156): 160 null
      // try (66 -> 81): 167 null
      // try (170 -> 240): 244 null
   }

   private void J(Object[] param1) {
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
      // 004: checkcast java/lang/foreign/MemorySegment
      // 007: astore 6
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 7
      // 014: dup
      // 015: bipush 1
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 4
      // 01f: dup
      // 020: bipush 0
      // 021: aaload
      // 022: checkcast java/lang/Long
      // 025: invokevirtual java/lang/Long.longValue ()J
      // 028: lstore 2
      // 029: pop
      // 02a: getstatic a/LH.c J
      // 02d: lload 4
      // 02f: lxor
      // 030: lstore 4
      // 032: lload 4
      // 034: dup2
      // 035: ldc2_w 122391326135676
      // 038: lxor
      // 039: lstore 8
      // 03b: dup2
      // 03c: ldc2_w 135451029310931
      // 03f: lxor
      // 040: lstore 10
      // 042: dup2
      // 043: ldc2_w 106405841306579
      // 046: lxor
      // 047: lstore 12
      // 049: dup2
      // 04a: ldc2_w 68891669620972
      // 04d: lxor
      // 04e: lstore 14
      // 050: dup2
      // 051: ldc2_w 80025006315488
      // 054: lxor
      // 055: lstore 16
      // 057: dup2
      // 058: ldc2_w 2070694457553
      // 05b: lxor
      // 05c: lstore 18
      // 05e: dup2
      // 05f: ldc2_w 119089787408458
      // 062: lxor
      // 063: lstore 20
      // 065: dup2
      // 066: ldc2_w 7405680608247
      // 069: lxor
      // 06a: lstore 22
      // 06c: pop2
      // 06d: ldc2_w 2083612867821343329
      // 070: lload 4
      // 072: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: astore 24
      // 079: aload 0
      // 07a: aload 24
      // 07c: ifnonnull 0a2
      // 07f: getfield a/LH.o Z
      // 082: ifne 0c2
      // 085: goto 093
      // 088: ldc2_w 2076679100968806044
      // 08b: lload 4
      // 08d: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: aload 0
      // 094: goto 0a2
      // 097: ldc2_w 2076679100968806044
      // 09a: lload 4
      // 09c: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: aload 24
      // 0a4: lload 4
      // 0a6: lconst_0
      // 0a7: lcmp
      // 0a8: ifle 0d1
      // 0ab: ifnonnull 0cf
      // 0ae: getfield a/LH.r Z
      // 0b1: ifeq 0ce
      // 0b4: goto 0c2
      // 0b7: ldc2_w 2076679100968806044
      // 0ba: lload 4
      // 0bc: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: return
      // 0c3: ldc2_w 2076679100968806044
      // 0c6: lload 4
      // 0c8: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: aload 0
      // 0cf: aload 24
      // 0d1: ifnonnull 0f7
      // 0d4: getfield a/LH.l Z
      // 0d7: ifeq 12a
      // 0da: goto 0e8
      // 0dd: ldc2_w 2076679100968806044
      // 0e0: lload 4
      // 0e2: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 0
      // 0e9: goto 0f7
      // 0ec: ldc2_w 2076679100968806044
      // 0ef: lload 4
      // 0f1: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: getfield a/LH.E La/z4;
      // 0fa: lload 2
      // 0fb: iload 7
      // 0fd: lload 10
      // 0ff: bipush 3
      // 100: anewarray 4
      // 103: dup_x2
      // 104: dup_x2
      // 105: pop
      // 106: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 109: bipush 2
      // 10a: swap
      // 10b: aastore
      // 10c: dup_x1
      // 10d: swap
      // 10e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 111: bipush 1
      // 112: swap
      // 113: aastore
      // 114: dup_x2
      // 115: dup_x2
      // 116: pop
      // 117: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11a: bipush 0
      // 11b: swap
      // 11c: aastore
      // 11d: ldc2_w 2084286186654580951
      // 120: lload 4
      // 122: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)La/t5; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: goto 12b
      // 12a: aconst_null
      // 12b: astore 25
      // 12d: lload 4
      // 12f: lconst_1
      // 130: lcmp
      // 131: ifle 139
      // 134: aload 24
      // 136: ifnonnull 241
      // 139: aload 25
      // 13b: ifnull 224
      // 13e: goto 14c
      // 141: ldc2_w 2076679100968806044
      // 144: lload 4
      // 146: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: aload 0
      // 14d: aload 24
      // 14f: ifnonnull 242
      // 152: goto 160
      // 155: ldc2_w 2076679100968806044
      // 158: lload 4
      // 15a: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: getfield a/LH.g La/ld;
      // 163: lload 16
      // 165: bipush 1
      // 166: anewarray 4
      // 169: dup_x2
      // 16a: dup_x2
      // 16b: pop
      // 16c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16f: bipush 0
      // 170: swap
      // 171: aastore
      // 172: lconst_1
      // 173: lload 4
      // 175: lcmp
      // 176: ifge 237
      // 179: ldc2_w 2076593963753611845
      // 17c: lload 4
      // 17e: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: ifeq 224
      // 186: goto 194
      // 189: ldc2_w 2076679100968806044
      // 18c: lload 4
      // 18e: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: aload 0
      // 195: getfield a/LH.g La/ld;
      // 198: aload 25
      // 19a: ldc2_w 2085028750794946241
      // 19d: lload 4
      // 19f: invokedynamic X (Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: aload 25
      // 1a6: ldc2_w 2076782993290398269
      // 1a9: lload 4
      // 1ab: invokedynamic X (Ljava/lang/Object;JJ)I bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: aload 0
      // 1b1: lload 20
      // 1b3: aload 25
      // 1b5: bipush 2
      // 1b6: anewarray 4
      // 1b9: dup_x1
      // 1ba: swap
      // 1bb: bipush 1
      // 1bc: swap
      // 1bd: aastore
      // 1be: dup_x2
      // 1bf: dup_x2
      // 1c0: pop
      // 1c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c4: bipush 0
      // 1c5: swap
      // 1c6: aastore
      // 1c7: ldc2_w 2084495756801152540
      // 1ca: lload 4
      // 1cc: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: aload 25
      // 1d3: ldc2_w 2083105955804545364
      // 1d6: lload 4
      // 1d8: invokedynamic X (Ljava/lang/Object;JJ)I bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: lload 12
      // 1df: bipush 5
      // 1e0: anewarray 4
      // 1e3: dup_x2
      // 1e4: dup_x2
      // 1e5: pop
      // 1e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e9: bipush 4
      // 1ea: swap
      // 1eb: aastore
      // 1ec: dup_x1
      // 1ed: swap
      // 1ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f1: bipush 3
      // 1f2: swap
      // 1f3: aastore
      // 1f4: dup_x2
      // 1f5: dup_x2
      // 1f6: pop
      // 1f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fa: bipush 2
      // 1fb: swap
      // 1fc: aastore
      // 1fd: dup_x1
      // 1fe: swap
      // 1ff: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 202: bipush 1
      // 203: swap
      // 204: aastore
      // 205: dup_x2
      // 206: dup_x2
      // 207: pop
      // 208: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20b: bipush 0
      // 20c: swap
      // 20d: aastore
      // 20e: ldc2_w 2077950199334437756
      // 211: lload 4
      // 213: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: return
      // 219: ldc2_w 2076679100968806044
      // 21c: lload 4
      // 21e: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: athrow
      // 224: aload 0
      // 225: getfield a/LH.g La/ld;
      // 228: lload 22
      // 22a: bipush 1
      // 22b: anewarray 4
      // 22e: dup_x2
      // 22f: dup_x2
      // 230: pop
      // 231: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 234: bipush 0
      // 235: swap
      // 236: aastore
      // 237: ldc2_w 2082610355479572814
      // 23a: lload 4
      // 23c: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: aload 0
      // 242: getfield a/LH.g La/ld;
      // 245: lload 14
      // 247: bipush 1
      // 248: anewarray 4
      // 24b: dup_x2
      // 24c: dup_x2
      // 24d: pop
      // 24e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 251: bipush 0
      // 252: swap
      // 253: aastore
      // 254: ldc2_w 2077352875628082077
      // 257: lload 4
      // 259: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: istore 26
      // 260: aload 0
      // 261: getfield a/LH.s La/eQ;
      // 264: sipush 29358
      // 267: ldc2_w 5316684928207482412
      // 26a: lload 4
      // 26c: lxor
      // 26d: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: bipush 1
      // 273: anewarray 4
      // 276: dup_x1
      // 277: swap
      // 278: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27b: bipush 0
      // 27c: swap
      // 27d: aastore
      // 27e: ldc2_w 2076467167286823858
      // 281: lload 4
      // 283: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: pop
      // 289: aload 0
      // 28a: getfield a/LH.s La/eQ;
      // 28d: bipush 1
      // 28e: aload 0
      // 28f: getfield a/LH.S J
      // 292: bipush 2
      // 293: anewarray 4
      // 296: dup_x2
      // 297: dup_x2
      // 298: pop
      // 299: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29c: bipush 1
      // 29d: swap
      // 29e: aastore
      // 29f: dup_x1
      // 2a0: swap
      // 2a1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2a4: bipush 0
      // 2a5: swap
      // 2a6: aastore
      // 2a7: ldc2_w 2078021319006103605
      // 2aa: lload 4
      // 2ac: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: aload 0
      // 2b2: getfield a/LH.s La/eQ;
      // 2b5: bipush 2
      // 2b6: lload 2
      // 2b7: bipush 2
      // 2b8: anewarray 4
      // 2bb: dup_x2
      // 2bc: dup_x2
      // 2bd: pop
      // 2be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c1: bipush 1
      // 2c2: swap
      // 2c3: aastore
      // 2c4: dup_x1
      // 2c5: swap
      // 2c6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2c9: bipush 0
      // 2ca: swap
      // 2cb: aastore
      // 2cc: ldc2_w 2078021319006103605
      // 2cf: lload 4
      // 2d1: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: aload 0
      // 2d7: getfield a/LH.s La/eQ;
      // 2da: bipush 3
      // 2db: iload 7
      // 2dd: lload 4
      // 2df: lconst_0
      // 2e0: lcmp
      // 2e1: ifle 33b
      // 2e4: i2l
      // 2e5: aload 24
      // 2e7: ifnonnull 371
      // 2ea: bipush 2
      // 2eb: anewarray 4
      // 2ee: dup_x2
      // 2ef: dup_x2
      // 2f0: pop
      // 2f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f4: bipush 1
      // 2f5: swap
      // 2f6: aastore
      // 2f7: dup_x1
      // 2f8: swap
      // 2f9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2fc: bipush 0
      // 2fd: swap
      // 2fe: aastore
      // 2ff: ldc2_w 2078021319006103605
      // 302: lload 4
      // 304: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: aload 0
      // 30a: getfield a/LH.s La/eQ;
      // 30d: bipush 4
      // 30e: aload 6
      // 310: invokeinterface java/lang/foreign/MemorySegment.address ()J 1
      // 315: bipush 2
      // 316: anewarray 4
      // 319: dup_x2
      // 31a: dup_x2
      // 31b: pop
      // 31c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31f: bipush 1
      // 320: swap
      // 321: aastore
      // 322: dup_x1
      // 323: swap
      // 324: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 327: bipush 0
      // 328: swap
      // 329: aastore
      // 32a: ldc2_w 2078021319006103605
      // 32d: lload 4
      // 32f: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 334: aload 0
      // 335: getfield a/LH.s La/eQ;
      // 338: bipush 5
      // 339: iload 26
      // 33b: ifeq 374
      // 33e: goto 34c
      // 341: ldc2_w 2076679100968806044
      // 344: lload 4
      // 346: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: athrow
      // 34c: aload 0
      // 34d: getfield a/LH.g La/ld;
      // 350: bipush 0
      // 351: anewarray 4
      // 354: ldc2_w 2082129540957093977
      // 357: lload 4
      // 359: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: invokeinterface java/lang/foreign/MemorySegment.address ()J 1
      // 363: goto 371
      // 366: ldc2_w 2076679100968806044
      // 369: lload 4
      // 36b: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: athrow
      // 371: goto 375
      // 374: lconst_0
      // 375: bipush 2
      // 376: anewarray 4
      // 379: dup_x2
      // 37a: dup_x2
      // 37b: pop
      // 37c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 37f: bipush 1
      // 380: swap
      // 381: aastore
      // 382: dup_x1
      // 383: swap
      // 384: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 387: bipush 0
      // 388: swap
      // 389: aastore
      // 38a: ldc2_w 2078021319006103605
      // 38d: lload 4
      // 38f: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 394: aload 0
      // 395: getfield a/LH.s La/eQ;
      // 398: sipush 17641
      // 39b: ldc2_w 9071946496992925802
      // 39e: lload 4
      // 3a0: lxor
      // 3a1: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: aload 0
      // 3a7: getfield a/LH.b Ljava/lang/foreign/MemorySegment;
      // 3aa: invokeinterface java/lang/foreign/MemorySegment.address ()J 1
      // 3af: bipush 2
      // 3b0: anewarray 4
      // 3b3: dup_x2
      // 3b4: dup_x2
      // 3b5: pop
      // 3b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b9: bipush 1
      // 3ba: swap
      // 3bb: aastore
      // 3bc: dup_x1
      // 3bd: swap
      // 3be: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3c1: bipush 0
      // 3c2: swap
      // 3c3: aastore
      // 3c4: ldc2_w 2078021319006103605
      // 3c7: lload 4
      // 3c9: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: aload 0
      // 3cf: aload 0
      // 3d0: getfield a/LH.s La/eQ;
      // 3d3: bipush 0
      // 3d4: anewarray 4
      // 3d7: ldc2_w 2077821296908734062
      // 3da: lload 4
      // 3dc: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e1: lload 18
      // 3e3: bipush 2
      // 3e4: anewarray 4
      // 3e7: dup_x2
      // 3e8: dup_x2
      // 3e9: pop
      // 3ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ed: bipush 1
      // 3ee: swap
      // 3ef: aastore
      // 3f0: dup_x2
      // 3f1: dup_x2
      // 3f2: pop
      // 3f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f6: bipush 0
      // 3f7: swap
      // 3f8: aastore
      // 3f9: ldc2_w 2084717447257791267
      // 3fc: lload 4
      // 3fe: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: lload 4
      // 405: ldc2_w -2772738421119492751
      // 408: lcmp
      // 409: iflt 459
      // 40c: aload 24
      // 40e: ifnonnull 459
      // 411: ifeq 457
      // 414: iload 26
      // 416: ifeq 456
      // 419: aload 0
      // 41a: getfield a/LH.g La/ld;
      // 41d: lload 8
      // 41f: bipush 1
      // 420: anewarray 4
      // 423: dup_x2
      // 424: dup_x2
      // 425: pop
      // 426: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 429: bipush 0
      // 42a: swap
      // 42b: aastore
      // 42c: ldc2_w 2076818188220451807
      // 42f: lload 4
      // 431: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 436: aload 0
      // 437: sipush 4746
      // 43a: ldc2_w 4839415008053497369
      // 43d: lload 4
      // 43f: lxor
      // 440: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 445: putfield a/LH.l Z
      // 448: goto 456
      // 44b: ldc2_w 2076679100968806044
      // 44e: lload 4
      // 450: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 455: athrow
      // 456: return
      // 457: iload 26
      // 459: ifeq 4ec
      // 45c: aload 0
      // 45d: getfield a/LH.g La/ld;
      // 460: lload 8
      // 462: bipush 1
      // 463: anewarray 4
      // 466: dup_x2
      // 467: dup_x2
      // 468: pop
      // 469: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 46c: bipush 0
      // 46d: swap
      // 46e: aastore
      // 46f: ldc2_w 2076818188220451807
      // 472: lload 4
      // 474: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 479: aload 0
      // 47a: sipush 4746
      // 47d: ldc2_w 4839415008053497369
      // 480: lload 4
      // 482: lxor
      // 483: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 488: putfield a/LH.l Z
      // 48b: goto 4ec
      // 48e: ldc2_w 2076679100968806044
      // 491: lload 4
      // 493: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 498: athrow
      // 499: astore 27
      // 49b: lload 4
      // 49d: lconst_0
      // 49e: lcmp
      // 49f: ifle 4a7
      // 4a2: aload 24
      // 4a4: ifnonnull 4d7
      // 4a7: iload 26
      // 4a9: ifeq 4e9
      // 4ac: aload 0
      // 4ad: getfield a/LH.g La/ld;
      // 4b0: lload 8
      // 4b2: bipush 1
      // 4b3: anewarray 4
      // 4b6: dup_x2
      // 4b7: dup_x2
      // 4b8: pop
      // 4b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4bc: bipush 0
      // 4bd: swap
      // 4be: aastore
      // 4bf: ldc2_w 2076818188220451807
      // 4c2: lload 4
      // 4c4: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c9: goto 4d7
      // 4cc: ldc2_w 2076679100968806044
      // 4cf: lload 4
      // 4d1: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d6: athrow
      // 4d7: aload 0
      // 4d8: sipush 4746
      // 4db: ldc2_w 4839415008053497369
      // 4de: lload 4
      // 4e0: lxor
      // 4e1: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e6: putfield a/LH.l Z
      // 4e9: aload 27
      // 4eb: athrow
      // 4ec: aload 0
      // 4ed: getfield a/LH.b Ljava/lang/foreign/MemorySegment;
      // 4f0: getstatic java/lang/foreign/ValueLayout.JAVA_LONG Ljava/lang/foreign/ValueLayout$OfLong;
      // 4f3: lconst_0
      // 4f4: invokeinterface java/lang/foreign/MemorySegment.get (Ljava/lang/foreign/ValueLayout$OfLong;J)J 4
      // 4f9: lstore 27
      // 4fb: lconst_1
      // 4fc: lload 4
      // 4fe: lcmp
      // 4ff: ifgt 598
      // 502: lload 27
      // 504: lconst_0
      // 505: lcmp
      // 506: ifeq 5a6
      // 509: aload 0
      // 50a: getfield a/LH.g La/ld;
      // 50d: lload 27
      // 50f: aload 0
      // 510: getfield a/LH.b Ljava/lang/foreign/MemorySegment;
      // 513: getstatic java/lang/foreign/ValueLayout.JAVA_INT Ljava/lang/foreign/ValueLayout$OfInt;
      // 516: sipush 17532
      // 519: ldc2_w 2827705339329001599
      // 51c: lload 4
      // 51e: lxor
      // 51f: invokedynamic l (IJ)J bsm=a/LH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 524: invokeinterface java/lang/foreign/MemorySegment.get (Ljava/lang/foreign/ValueLayout$OfInt;J)I 4
      // 529: aload 0
      // 52a: getfield a/LH.b Ljava/lang/foreign/MemorySegment;
      // 52d: getstatic java/lang/foreign/ValueLayout.JAVA_LONG Ljava/lang/foreign/ValueLayout$OfLong;
      // 530: sipush 8205
      // 533: ldc2_w 934860262199385103
      // 536: lload 4
      // 538: lxor
      // 539: invokedynamic l (IJ)J bsm=a/LH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53e: invokeinterface java/lang/foreign/MemorySegment.get (Ljava/lang/foreign/ValueLayout$OfLong;J)J 4
      // 543: aload 0
      // 544: getfield a/LH.b Ljava/lang/foreign/MemorySegment;
      // 547: getstatic java/lang/foreign/ValueLayout.JAVA_INT Ljava/lang/foreign/ValueLayout$OfInt;
      // 54a: sipush 32532
      // 54d: ldc2_w 5698578245664932624
      // 550: lload 4
      // 552: lxor
      // 553: invokedynamic l (IJ)J bsm=a/LH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 558: invokeinterface java/lang/foreign/MemorySegment.get (Ljava/lang/foreign/ValueLayout$OfInt;J)I 4
      // 55d: lload 12
      // 55f: bipush 5
      // 560: anewarray 4
      // 563: dup_x2
      // 564: dup_x2
      // 565: pop
      // 566: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 569: bipush 4
      // 56a: swap
      // 56b: aastore
      // 56c: dup_x1
      // 56d: swap
      // 56e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 571: bipush 3
      // 572: swap
      // 573: aastore
      // 574: dup_x2
      // 575: dup_x2
      // 576: pop
      // 577: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 57a: bipush 2
      // 57b: swap
      // 57c: aastore
      // 57d: dup_x1
      // 57e: swap
      // 57f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 582: bipush 1
      // 583: swap
      // 584: aastore
      // 585: dup_x2
      // 586: dup_x2
      // 587: pop
      // 588: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 58b: bipush 0
      // 58c: swap
      // 58d: aastore
      // 58e: ldc2_w 2077950199334437756
      // 591: lload 4
      // 593: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 598: goto 5a6
      // 59b: ldc2_w 2076679100968806044
      // 59e: lload 4
      // 5a0: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a5: athrow
      // 5a6: return
      // try (378 -> 437): 438 java/lang/RuntimeException
      // try (303 -> 424): 425 java/lang/RuntimeException
      // try (170 -> 268): 268 java/lang/RuntimeException
      // try (162 -> 189): 190 java/lang/RuntimeException
      // try (155 -> 165): 166 java/lang/RuntimeException
      // try (153 -> 157): 158 java/lang/RuntimeException
      // try (104 -> 112): 113 java/lang/RuntimeException
      // try (102 -> 106): 107 java/lang/RuntimeException
      // try (89 -> 97): 97 java/lang/RuntimeException
      // try (83 -> 91): 92 java/lang/RuntimeException
      // try (70 -> 78): 79 java/lang/RuntimeException
      // try (67 -> 72): 73 java/lang/RuntimeException
      // try (490 -> 525): 584 null
      // try (556 -> 580): 580 java/lang/RuntimeException
      // try (525 -> 549): 550 java/lang/RuntimeException
      // try (584 -> 591): 584 null
      // try (591 -> 608): 609 java/lang/RuntimeException
      // try (632 -> 705): 706 java/lang/RuntimeException
   }

   private long l(Object[] var1) {
      long var2 = (Long)var1[0];
      t5 var4 = (t5)var1[1];
      var2 = c ^ var2;
      long var5 = var2 ^ 15319752472233L;
      long var7 = var2 ^ 101659991996102L;
      String[] var10000 = c<"q">(7286668400323586964L, var2);
      int var10 = c<"X">(var4, 7286161487449454753L, var2);
      String[] var9 = var10000;

      try {
         if (var10 == 0) {
            return 0L;
         }
      } catch (RuntimeException var14) {
         throw c<"q">(var14, 7288179015042228073L, var2);
      }

      IT var16 = this.V;
      long var10001 = b<"l">(9592, 8654034444483534986L ^ var2) * var10;
      Object[] var10004 = new Object[]{null, var7};
      var10004[0] = var10001;
      MemorySegment var11 = c<"X">(var16, var10004, 7286733453869327754L, var2);
      int var12 = 0;

      label38:
      while (var12 < var10) {
         do {
            try {
               Object[] var18 = var9;
               if (var2 >= 1L) {
                  if (var9 != null) {
                     return var11.address();
                  }

                  var10001 = b<"l">(9592, 8654034444483534986L ^ var2) * var12;
                  int var10002 = c<"X">(var4, 7288564129075436740L, var2)[var12];
                  int var21 = c<"X">(var4, 7285259055268498676L, var2)[var12];
                  Object[] var10007 = new Object[]{null, null, null, null, null, c<"X">(var4, 7284954998520373055L, var2)[var12]};
                  var10007[4] = var21;
                  var10007[3] = var5;
                  var10007[2] = var10002;
                  var18 = var10007;
                  var10007[1] = var10001;
               }

               var18[0] = var11;
               c<"q">(var18, 7287022266219900888L, var2);
               var12++;
               if (var9 == null) {
                  continue label38;
               }
            } catch (RuntimeException var13) {
               throw c<"q">(var13, 7288179015042228073L, var2);
            }
         } while (var2 >= 688652384990175108L);

         return var11.address();
      }

      return var11.address();
   }

   private void b(Object[] param1) {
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
      // 00c: getstatic a/LH.c J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 59427907171810
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 65558294633656
      // 01e: lxor
      // 01f: lstore 6
      // 021: dup2
      // 022: ldc2_w 139998474613557
      // 025: lxor
      // 026: lstore 8
      // 028: dup2
      // 029: ldc2_w 70726625589546
      // 02c: lxor
      // 02d: lstore 10
      // 02f: dup2
      // 030: ldc2_w 16698539029247
      // 033: lxor
      // 034: lstore 12
      // 036: pop2
      // 037: aload 0
      // 038: getfield a/LH.p Ljava/lang/foreign/MemorySegment;
      // 03b: getstatic java/lang/foreign/ValueLayout.JAVA_INT Ljava/lang/foreign/ValueLayout$OfInt;
      // 03e: lconst_0
      // 03f: bipush 0
      // 040: invokeinterface java/lang/foreign/MemorySegment.set (Ljava/lang/foreign/ValueLayout$OfInt;JI)V 5
      // 045: aload 0
      // 046: getfield a/LH.s La/eQ;
      // 049: sipush 5096
      // 04c: ldc2_w 5334980069651515058
      // 04f: lload 2
      // 050: lxor
      // 051: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: bipush 1
      // 057: anewarray 4
      // 05a: dup_x1
      // 05b: swap
      // 05c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 05f: bipush 0
      // 060: swap
      // 061: aastore
      // 062: ldc2_w -7704177728660110730
      // 065: lload 2
      // 066: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: pop
      // 06c: aload 0
      // 06d: getfield a/LH.s La/eQ;
      // 070: bipush 1
      // 071: aload 0
      // 072: getfield a/LH.S J
      // 075: bipush 2
      // 076: anewarray 4
      // 079: dup_x2
      // 07a: dup_x2
      // 07b: pop
      // 07c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07f: bipush 1
      // 080: swap
      // 081: aastore
      // 082: dup_x1
      // 083: swap
      // 084: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 087: bipush 0
      // 088: swap
      // 089: aastore
      // 08a: ldc2_w -7704874260324048399
      // 08d: lload 2
      // 08e: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: aload 0
      // 094: getfield a/LH.s La/eQ;
      // 097: bipush 2
      // 098: aload 0
      // 099: getfield a/LH.g La/ld;
      // 09c: bipush 0
      // 09d: anewarray 4
      // 0a0: ldc2_w -7700767206337820259
      // 0a3: lload 2
      // 0a4: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/foreign/MemorySegment; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: invokeinterface java/lang/foreign/MemorySegment.address ()J 1
      // 0ae: bipush 2
      // 0af: anewarray 4
      // 0b2: dup_x2
      // 0b3: dup_x2
      // 0b4: pop
      // 0b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b8: bipush 1
      // 0b9: swap
      // 0ba: aastore
      // 0bb: dup_x1
      // 0bc: swap
      // 0bd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c0: bipush 0
      // 0c1: swap
      // 0c2: aastore
      // 0c3: ldc2_w -7704874260324048399
      // 0c6: lload 2
      // 0c7: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ldc2_w -7697164055421314139
      // 0cf: lload 2
      // 0d0: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aload 0
      // 0d6: getfield a/LH.s La/eQ;
      // 0d9: bipush 3
      // 0da: aload 0
      // 0db: getfield a/LH.p Ljava/lang/foreign/MemorySegment;
      // 0de: invokeinterface java/lang/foreign/MemorySegment.address ()J 1
      // 0e3: bipush 2
      // 0e4: anewarray 4
      // 0e7: dup_x2
      // 0e8: dup_x2
      // 0e9: pop
      // 0ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ed: bipush 1
      // 0ee: swap
      // 0ef: aastore
      // 0f0: dup_x1
      // 0f1: swap
      // 0f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f5: bipush 0
      // 0f6: swap
      // 0f7: aastore
      // 0f8: ldc2_w -7704874260324048399
      // 0fb: lload 2
      // 0fc: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: aload 0
      // 102: getfield a/LH.s La/eQ;
      // 105: bipush 0
      // 106: anewarray 4
      // 109: ldc2_w -7705179873900951638
      // 10c: lload 2
      // 10d: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: lstore 15
      // 114: aload 0
      // 115: getfield a/LH.g La/ld;
      // 118: lload 6
      // 11a: bipush 1
      // 11b: anewarray 4
      // 11e: dup_x2
      // 11f: dup_x2
      // 120: pop
      // 121: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 124: bipush 0
      // 125: swap
      // 126: aastore
      // 127: ldc2_w -7703965800244526565
      // 12a: lload 2
      // 12b: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: aload 0
      // 131: getfield a/LH.g La/ld;
      // 134: lload 12
      // 136: bipush 1
      // 137: anewarray 4
      // 13a: dup_x2
      // 13b: dup_x2
      // 13c: pop
      // 13d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 140: bipush 0
      // 141: swap
      // 142: aastore
      // 143: ldc2_w -7697727089914289088
      // 146: lload 2
      // 147: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: aload 0
      // 14d: getfield a/LH.p Ljava/lang/foreign/MemorySegment;
      // 150: getstatic java/lang/foreign/ValueLayout.JAVA_INT Ljava/lang/foreign/ValueLayout$OfInt;
      // 153: lconst_0
      // 154: invokeinterface java/lang/foreign/MemorySegment.get (Ljava/lang/foreign/ValueLayout$OfInt;J)I 4
      // 159: istore 17
      // 15b: astore 14
      // 15d: lload 15
      // 15f: lconst_0
      // 160: lcmp
      // 161: aload 14
      // 163: ifnonnull 23c
      // 166: ifne 23a
      // 169: goto 176
      // 16c: ldc2_w -7704097191175868584
      // 16f: lload 2
      // 170: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: athrow
      // 176: aload 0
      // 177: getfield a/LH.s La/eQ;
      // 17a: lload 4
      // 17c: bipush 1
      // 17d: anewarray 4
      // 180: dup_x2
      // 181: dup_x2
      // 182: pop
      // 183: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 186: bipush 0
      // 187: swap
      // 188: aastore
      // 189: ldc2_w -7697611071905022566
      // 18c: lload 2
      // 18d: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: astore 18
      // 194: aload 18
      // 196: aload 14
      // 198: ifnonnull 20f
      // 19b: invokevirtual java/lang/String.isEmpty ()Z
      // 19e: ifne 20d
      // 1a1: goto 1ae
      // 1a4: ldc2_w -7704097191175868584
      // 1a7: lload 2
      // 1a8: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: athrow
      // 1ae: aload 0
      // 1af: lload 10
      // 1b1: bipush 1
      // 1b2: anewarray 4
      // 1b5: dup_x2
      // 1b6: dup_x2
      // 1b7: pop
      // 1b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bb: bipush 0
      // 1bc: swap
      // 1bd: aastore
      // 1be: ldc2_w -7700595515335462604
      // 1c1: lload 2
      // 1c2: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: lload 2
      // 1c8: ldc2_w -888859095415529968
      // 1cb: lcmp
      // 1cc: ifle 212
      // 1cf: aload 14
      // 1d1: ifnonnull 212
      // 1d4: goto 1e1
      // 1d7: ldc2_w -7704097191175868584
      // 1da: lload 2
      // 1db: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: athrow
      // 1e1: ifne 20d
      // 1e4: goto 1f1
      // 1e7: ldc2_w -7704097191175868584
      // 1ea: lload 2
      // 1eb: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: athrow
      // 1f1: aload 0
      // 1f2: sipush 2651
      // 1f5: ldc2_w 3676960994796183304
      // 1f8: lload 2
      // 1f9: lxor
      // 1fa: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: putfield a/LH.r Z
      // 202: return
      // 203: ldc2_w -7704097191175868584
      // 206: lload 2
      // 207: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: athrow
      // 20d: aload 18
      // 20f: invokevirtual java/lang/String.isEmpty ()Z
      // 212: aload 14
      // 214: ifnonnull 23c
      // 217: ifne 23a
      // 21a: goto 227
      // 21d: ldc2_w -7704097191175868584
      // 220: lload 2
      // 221: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: new java/lang/IllegalStateException
      // 22a: dup
      // 22b: aconst_null
      // 22c: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 22f: athrow
      // 230: ldc2_w -7704097191175868584
      // 233: lload 2
      // 234: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: athrow
      // 23a: iload 17
      // 23c: ifle 289
      // 23f: aload 0
      // 240: dup
      // 241: getfield a/LH.R J
      // 244: iload 17
      // 246: i2l
      // 247: ladd
      // 248: putfield a/LH.R J
      // 24b: aload 0
      // 24c: getfield a/LH.E La/z4;
      // 24f: lload 15
      // 251: lload 8
      // 253: iload 17
      // 255: bipush 3
      // 256: anewarray 4
      // 259: dup_x1
      // 25a: swap
      // 25b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 25e: bipush 2
      // 25f: swap
      // 260: aastore
      // 261: dup_x2
      // 262: dup_x2
      // 263: pop
      // 264: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 267: bipush 1
      // 268: swap
      // 269: aastore
      // 26a: dup_x2
      // 26b: dup_x2
      // 26c: pop
      // 26d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 270: bipush 0
      // 271: swap
      // 272: aastore
      // 273: ldc2_w -7704204105307842768
      // 276: lload 2
      // 277: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: goto 289
      // 27f: ldc2_w -7704097191175868584
      // 282: lload 2
      // 283: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: athrow
      // 289: aload 0
      // 28a: sipush 2651
      // 28d: ldc2_w 3676960994796183304
      // 290: lload 2
      // 291: lxor
      // 292: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: putfield a/LH.l Z
      // 29a: return
      // try (183 -> 189): 190 java/lang/RuntimeException
      // try (210 -> 215): 216 java/lang/RuntimeException
      // try (213 -> 240): 241 java/lang/RuntimeException
      // try (220 -> 246): 247 java/lang/RuntimeException
      // try (245 -> 259): 259 java/lang/RuntimeException
      // try (265 -> 268): 269 java/lang/RuntimeException
      // try (267 -> 278): 278 java/lang/RuntimeException
      // try (283 -> 321): 322 java/lang/RuntimeException
   }

   private boolean O(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: pop
      // 17: getstatic a/LH.c J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: lload 4
      // 21: dup2
      // 22: ldc2_w 24813861032301
      // 25: lxor
      // 26: lstore 6
      // 28: dup2
      // 29: ldc2_w 124938919897472
      // 2c: lxor
      // 2d: lstore 8
      // 2f: pop2
      // 30: ldc2_w 397477715694947087
      // 33: lload 4
      // 35: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 10
      // 3c: lload 2
      // 3d: lconst_0
      // 3e: lcmp
      // 3f: aload 10
      // 41: ifnonnull de
      // 44: ifeq b9
      // 47: goto 55
      // 4a: ldc2_w 414258181279334386
      // 4d: lload 4
      // 4f: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: aload 10
      // 58: lload 4
      // 5a: lconst_0
      // 5b: lcmp
      // 5c: iflt d3
      // 5f: ifnonnull ba
      // 62: goto 70
      // 65: ldc2_w 414258181279334386
      // 68: lload 4
      // 6a: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: lload 8
      // 72: bipush 1
      // 73: anewarray 4
      // 76: dup_x2
      // 77: dup_x2
      // 78: pop
      // 79: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c: bipush 0
      // 7d: swap
      // 7e: aastore
      // 7f: ldc2_w 399638251945730462
      // 82: lload 4
      // 84: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ifne b9
      // 8c: goto 9a
      // 8f: ldc2_w 414258181279334386
      // 92: lload 4
      // 94: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: aload 0
      // 9b: sipush 2651
      // 9e: ldc2_w 3676909243520225186
      // a1: lload 4
      // a3: lxor
      // a4: invokedynamic y (IJ)I bsm=a/LH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: putfield a/LH.r Z
      // ac: bipush 1
      // ad: ireturn
      // ae: ldc2_w 414258181279334386
      // b1: lload 4
      // b3: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: athrow
      // b9: aload 0
      // ba: lload 2
      // bb: lload 6
      // bd: bipush 2
      // be: anewarray 4
      // c1: dup_x2
      // c2: dup_x2
      // c3: pop
      // c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c7: bipush 1
      // c8: swap
      // c9: aastore
      // ca: dup_x2
      // cb: dup_x2
      // cc: pop
      // cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d0: bipush 0
      // d1: swap
      // d2: aastore
      // d3: ldc2_w 398801842560372392
      // d6: lload 4
      // d8: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd: bipush 0
      // de: ireturn
      // try (32 -> 38): 39 java/lang/RuntimeException
      // try (37 -> 50): 51 java/lang/RuntimeException
      // try (43 -> 69): 70 java/lang/RuntimeException
      // try (55 -> 83): 83 java/lang/RuntimeException
   }

   private boolean i(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      String[] var10000 = c<"q">(-8810436569495434448L, var2);
      c<"X">(this.s, new Object[]{a<"y">(6582, 2923825083721620594L ^ var2)}, -8826941330319666461L, var2);
      String[] var4 = var10000;

      try {
         eQ var7 = this.s;
         Object[] var10004 = new Object[]{null, this.S};
         var10004[0] = 1;
         c<"X">(var7, var10004, -8824824211303452316L, var2);
         long var9;
         int var8 = (var9 = c<"X">(this.s, new Object[0], -8825763109675395265L, var2) - 1L) == 0L ? 0 : (var9 < 0L ? -1 : 1);
         if (var4 != null) {
            return (boolean)var8;
         }

         if (!var8) {
            return true;
         }
      } catch (RuntimeException var5) {
         throw c<"q">(var5, -8826869588658962483L, var2);
      }

      return false;
   }

   private void s(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (Long)var1[1];
      var4 = c ^ var4;
      long var6 = var4 ^ 607453391208L;
      long var8 = var4 ^ 84194604325511L;
      c<"X">(this.g, new Object[]{var8}, -4804093672737551304L, var4);
      eQ var10000 = this.s;
      Object[] var10004 = new Object[]{null, var6};
      var10004[0] = var2;
      c<"X">(var10000, var10004, -4797796101137299130L, var4);
   }

   private static Method d(Object[] param0) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic a/LH.c J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: getstatic a/LH.M Ljava/lang/foreign/FunctionDescriptor;
      // 015: invokeinterface java/lang/foreign/FunctionDescriptor.toMethodType ()Ljava/lang/invoke/MethodType; 1
      // 01a: astore 4
      // 01c: aconst_null
      // 01d: astore 5
      // 01f: ldc a/ld
      // 021: invokevirtual java/lang/Class.getDeclaredMethods ()[Ljava/lang/reflect/Method;
      // 024: astore 6
      // 026: aload 6
      // 028: arraylength
      // 029: istore 7
      // 02b: ldc2_w 2586862331812162925
      // 02e: lload 1
      // 02f: invokedynamic q (JJ)[Ljava/lang/String; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: bipush 0
      // 035: istore 8
      // 037: astore 3
      // 038: iload 8
      // 03a: iload 7
      // 03c: if_icmpge 114
      // 03f: aload 6
      // 041: iload 8
      // 043: aaload
      // 044: astore 9
      // 046: aload 3
      // 047: lload 1
      // 048: lconst_1
      // 049: lcmp
      // 04a: ifle 051
      // 04d: ifnonnull 149
      // 050: aload 3
      // 051: lload 1
      // 052: ldc2_w 6401144033471374191
      // 055: lcmp
      // 056: ifge 111
      // 059: ifnonnull 110
      // 05c: goto 069
      // 05f: ldc2_w 2584437176822733200
      // 062: lload 1
      // 063: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 9
      // 06b: invokevirtual java/lang/reflect/Method.getModifiers ()I
      // 06e: invokestatic java/lang/reflect/Modifier.isStatic (I)Z
      // 071: ifne 10d
      // 074: goto 081
      // 077: ldc2_w 2584437176822733200
      // 07a: lload 1
      // 07b: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: aload 9
      // 083: lload 1
      // 084: ldc2_w 3337915227585355376
      // 087: lcmp
      // 088: ifge 0dc
      // 08b: aload 3
      // 08c: ifnonnull 0dc
      // 08f: goto 09c
      // 092: ldc2_w 2584437176822733200
      // 095: lload 1
      // 096: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: invokevirtual java/lang/reflect/Method.getReturnType ()Ljava/lang/Class;
      // 09f: aload 9
      // 0a1: invokevirtual java/lang/reflect/Method.getParameterTypes ()[Ljava/lang/Class;
      // 0a4: invokestatic java/lang/invoke/MethodType.methodType (Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/invoke/MethodType;
      // 0a7: aload 4
      // 0a9: invokevirtual java/lang/invoke/MethodType.equals (Ljava/lang/Object;)Z
      // 0ac: ifne 0cd
      // 0af: goto 0bc
      // 0b2: ldc2_w 2584437176822733200
      // 0b5: lload 1
      // 0b6: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: aload 3
      // 0bd: ifnull 10d
      // 0c0: goto 0cd
      // 0c3: ldc2_w 2584437176822733200
      // 0c6: lload 1
      // 0c7: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: aload 5
      // 0cf: goto 0dc
      // 0d2: ldc2_w 2584437176822733200
      // 0d5: lload 1
      // 0d6: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 3
      // 0dd: ifnonnull 10b
      // 0e0: ifnull 109
      // 0e3: goto 0f0
      // 0e6: ldc2_w 2584437176822733200
      // 0e9: lload 1
      // 0ea: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: new java/lang/IllegalStateException
      // 0f3: dup
      // 0f4: aload 4
      // 0f6: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0f9: pop
      // 0fa: aconst_null
      // 0fb: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0fe: athrow
      // 0ff: ldc2_w 2584437176822733200
      // 102: lload 1
      // 103: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: aload 9
      // 10b: astore 5
      // 10d: iinc 8 1
      // 110: aload 3
      // 111: ifnull 038
      // 114: lconst_0
      // 115: lload 1
      // 116: lcmp
      // 117: ifge 149
      // 11a: aload 5
      // 11c: aload 3
      // 11d: ifnonnull 14b
      // 120: ifnonnull 149
      // 123: goto 130
      // 126: ldc2_w 2584437176822733200
      // 129: lload 1
      // 12a: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: new java/lang/IllegalStateException
      // 133: dup
      // 134: aload 4
      // 136: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 139: pop
      // 13a: aconst_null
      // 13b: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 13e: athrow
      // 13f: ldc2_w 2584437176822733200
      // 142: lload 1
      // 143: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=a/LH.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: aload 5
      // 14b: areturn
      // try (36 -> 48): 49 java/lang/RuntimeException
      // try (42 -> 57): 58 java/lang/RuntimeException
      // try (53 -> 69): 70 java/lang/RuntimeException
      // try (62 -> 81): 82 java/lang/RuntimeException
      // try (74 -> 88): 89 java/lang/RuntimeException
      // try (86 -> 94): 95 java/lang/RuntimeException
      // try (99 -> 102): 103 java/lang/RuntimeException
      // try (101 -> 115): 115 java/lang/RuntimeException
      // try (124 -> 132): 133 java/lang/RuntimeException
      // try (131 -> 145): 145 java/lang/RuntimeException
   }

   static {
      long var22 = c ^ 26881136915024L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var17 = new long[18];
      int var14 = 0;
      String var15 = "²ðt¶\u0090Êí9\u00adª\u001dM\u001a¹xS\u0018w{HéSÙ/w\u008cÝÕ_\u0005)]gfôÀ&ËîÊØÑ\u0081\u0096\u001f\u008f×\u0003\u0084J\u009fÔüEÖ=\u0086Õ¾¿±ßG½ô\u0084\u008aÖëµTÅÊ\u0006þP\u0088\u0010\u0086\u008dQË,º!½rgÐf\u008d~Û¦³\u008dÓ\u0089¶ª\u001c$\u0096ìã-\u007fäþ\u009aK&\u0098\u008e\"/ \u001d\u0083<e=ÿeÆk/¹";
      int var16 = "²ðt¶\u0090Êí9\u00adª\u001dM\u001a¹xS\u0018w{HéSÙ/w\u008cÝÕ_\u0005)]gfôÀ&ËîÊØÑ\u0081\u0096\u001f\u008f×\u0003\u0084J\u009fÔüEÖ=\u0086Õ¾¿±ßG½ô\u0084\u008aÖëµTÅÊ\u0006þP\u0088\u0010\u0086\u008dQË,º!½rgÐf\u008d~Û¦³\u008dÓ\u0089¶ª\u001c$\u0096ìã-\u007fäþ\u009aK&\u0098\u008e\"/ \u001d\u0083<e=ÿeÆk/¹"
         .length();
      byte var13 = 0;

      label50:
      while (true) {
         int var10001 = var13;
         var13 += 8;
         byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
         long[] var26 = var17;
         var10001 = var14++;
         long var36 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
         byte var41 = -1;

         while (true) {
            long var19 = var36;
            byte[] var21 = var11.doFinal(
               new byte[]{
                  (byte)(var19 >>> 56),
                  (byte)(var19 >>> 48),
                  (byte)(var19 >>> 40),
                  (byte)(var19 >>> 32),
                  (byte)(var19 >>> 24),
                  (byte)(var19 >>> 16),
                  (byte)(var19 >>> 8),
                  (byte)var19
               }
            );
            long var46 = (var21[0] & 255L) << 56
               | (var21[1] & 255L) << 48
               | (var21[2] & 255L) << 40
               | (var21[3] & 255L) << 32
               | (var21[4] & 255L) << 24
               | (var21[5] & 255L) << 16
               | (var21[6] & 255L) << 8
               | var21[7] & 255L;
            switch (var41) {
               case 0:
                  var26[var10001] = var46;
                  if (var13 >= var16) {
                     e = var17;
                     f = new ConcurrentHashMap();
                     m = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "Ì>ÌÎ¾¯HÇ¨X\u0002ÈP4\u0099£¤J-\u001c.Y\u0016°\u008d\\3ñl[Ø0";
                     int var5 = "Ì>ÌÎ¾¯HÇ¨X\u0002ÈP4\u0099£¤J-\u001c.Y\u0016°\u008d\\3ñl[Ø0".length();
                     byte var2 = 0;

                     label34:
                     while (true) {
                        int var32 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var32, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var32 = var3++;
                        long var39 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var44 = -1;

                        while (true) {
                           long var8 = var39;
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
                           var46 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var44) {
                              case 0:
                                 var28[var32] = var46;
                                 if (var2 >= var5) {
                                    i = var6;
                                    k = new ConcurrentHashMap();
                                    OfInt var29 = ValueLayout.JAVA_INT;
                                    MemoryLayout[] var35 = new MemoryLayout[a<"y">(10567, 2673796629963354818L ^ var22)];
                                    var35[0] = ValueLayout.JAVA_LONG;
                                    var35[1] = ValueLayout.JAVA_INT;
                                    var35[2] = ValueLayout.JAVA_LONG;
                                    var35[3] = ValueLayout.JAVA_INT;
                                    var35[4] = ValueLayout.JAVA_INT;
                                    var35[5] = ValueLayout.JAVA_LONG;
                                    var35[a<"y">(17641, 9071947502312742775L ^ var22)] = ValueLayout.JAVA_INT;
                                    var35[a<"y">(12601, 7746577587421588146L ^ var22)] = ValueLayout.JAVA_LONG;
                                    M = FunctionDescriptor.of(var29, var35);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var32] = var46;
                                 if (var2 < var5) {
                                    continue label34;
                                 }

                                 var4 = "Fºóh\u0014\u0001°uÏt<©%ð'ò";
                                 var5 = "Fºóh\u0014\u0001°uÏt<©%ð'ò".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var32 = var3++;
                           var39 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var26[var10001] = var46;
                  if (var13 < var16) {
                     continue label50;
                  }

                  var15 = "\u00170¡r0³\u000f\u0012\u0001>w8à\bE.";
                  var16 = "\u00170¡r0³\u000f\u0012\u0001>w8à\bE.".length();
                  var13 = 0;
            }

            byte var31 = var13;
            var13 += 8;
            var18 = var15.substring(var31, var13).getBytes("ISO-8859-1");
            var26 = var17;
            var10001 = var14++;
            var36 = (var18[0] & 255L) << 56
               | (var18[1] & 255L) << 48
               | (var18[2] & 255L) << 40
               | (var18[3] & 255L) << 32
               | (var18[4] & 255L) << 24
               | (var18[5] & 255L) << 16
               | (var18[6] & 255L) << 8
               | var18[7] & 255L;
            var41 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 97;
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
      long var5 = e[var3];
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
         throw new RuntimeException("a/LH", var15);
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
         throw new RuntimeException("a/LH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24821;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = k.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
      long var5 = i[var3];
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
      Object[] var9 = (Object[])m.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            m.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/LH", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = k.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/LH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      }

      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 39;
         case 1 -> 9;
         case 2 -> 24;
         case 3 -> 25;
         case 4 -> 46;
         case 5 -> 6;
         case 6 -> 49;
         case 7 -> 55;
         case 8 -> 34;
         case 9 -> 16;
         case 10 -> 54;
         case 11 -> 56;
         case 12 -> 14;
         case 13 -> 7;
         case 14 -> 58;
         case 15 -> 59;
         case 16 -> 45;
         case 17 -> 63;
         case 18 -> 37;
         case 19 -> 19;
         case 20 -> 38;
         case 21 -> 23;
         case 22 -> 1;
         case 23 -> 5;
         case 24 -> 48;
         case 25 -> 13;
         case 26 -> 60;
         case 27 -> 31;
         case 28 -> 26;
         case 29 -> 52;
         case 30 -> 62;
         case 31 -> 12;
         case 32 -> 33;
         case 33 -> 18;
         case 34 -> 28;
         case 35 -> 40;
         case 36 -> 29;
         case 37 -> 11;
         case 38 -> 57;
         case 39 -> 53;
         case 40 -> 3;
         case 41 -> 50;
         case 42 -> 32;
         case 43 -> 2;
         case 44 -> 27;
         case 45 -> 20;
         case 46 -> 44;
         case 47 -> 35;
         case 48 -> 42;
         case 49 -> 22;
         case 50 -> 4;
         case 51 -> 30;
         case 52 -> 10;
         case 53 -> 36;
         case 54 -> 47;
         case 55 -> 15;
         case 56 -> 61;
         case 57 -> 8;
         case 58 -> 41;
         case 59 -> 0;
         case 60 -> 43;
         case 61 -> 17;
         case 62 -> 21;
         default -> 51;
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

      q[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      n[0] = "\"PD)";
      n[1] = "\u001ey_n%S\u0015vN!NG\u0017}Y{bP\u001a";
      n[2] = "W\u0014%\u000b";
      n[3] = "\b\u0003suJZ}#xz[\u0015\u0000;k}R\\h";
      n[4] = long.class;
      q[4] = "java/lang/Long";
      n[5] = void.class;
      q[5] = "java/lang/Void";
      n[6] = "\u000fA( ";
      n[7] = " >M\"< U\u001eF--o4\u0010M&)5@";
      n[8] = "ZLN3ZzQC_|\u0012yBHQ5\u001a8}HU=\u0006ocH_?\u0011xD";
      n[9] = "`Cs7Xl\u0015cx8I#tms3My\u0000";
      n[10] = boolean.class;
      q[10] = "java/lang/Boolean";
      n[11] = "hq-P";
      n[12] = int.class;
      q[12] = "java/lang/Integer";
      n[13] = ",JM\u0015uhYjF\u001ad'8dM\u0011`}L";
      n[14] = "m\u0012$\u000b";
      n[15] = "\u0012\b\u001a9\u0010<\u0019\u0007\u000bv}8\u0019\u001b?=O%\u001d\u0007\u000f=";
      n[16] = "qO\u0004n";
      n[17] = "\u0006\u0006\u0000\u000f;|s&\u000b\u0000*3\u0012(\u0000\u000b.if";
      n[18] = "\"s\"{";
      n[19] = "^\u001fH}KUU\u0010Y2*[^\u001b]h";
      n[20] = " {\u0011=s\u0016U[\u001a2bY4U\u00119f\u0003@";
      n[21] = "9\tPS?PL)[\\.\u001f-'PW*EY";
      n[22] = "\u0005Fw7";
      n[23] = float.class;
      q[23] = "java/lang/Float";
      n[24] = "Q\u0013\nUL>$3\u0001Z]qE=\nQY+1";
      n[25] = "f>6\nKZ\u0013\u001e=\u0005Z\u0015r\u00106\u000e^O\u0006";
      n[26] = "j\t\u0010R";
      n[27] = "xW3\f=D\rw8\u0003,\u000bly3\b(Q\u0018";
      n[28] = "\u0011I\u0007.g,di\f!vc\u0005g\u0007*r9q";
      n[29] = "$a\u000711]QA\f> \u00120O\u00075$HD";
      n[30] = "%_oqjkP\u007fd~{$1qou\u007f~E";
      n[31] = "y\u007f\u0001 P2\f_\n/A}mQ\u0001$E'\u0019";
      n[32] = "\u0014zHD:\taZCK+F\u0000TH@/\u001ct";
      n[33] = "$!\u0003\u0006\t\nQ\u0001\b\t\u0018E0\u000f\u0003\u0002\u001c\u001fD";
      n[34] = "\u0004M\r\u001f#uqm\u0006\u00102:\u0010c\r\u001b6`d";
      n[35] = "-\u0007\u0007+";
      n[36] = "\u0019_Y%";
      n[37] = "\f\u001eSVU$y>XYDk\u00180SR@1l";
      n[38] = "O\u001c\u0014r\r\u001c:<\u001f}\u001cS[2\u0014v\u0018\t/";
      n[39] = "+\u0016v%_;^6}*Nt?8v!J.K";
      n[40] = "\u0003\u007fp#";
      n[41] = ",j\u001d\u0010.PYJ\u0016\u001f?\u001f8D\u001d\u0014;EL";
      n[42] = "\n\u0007";
      n[43] = "hW";
      n[44] = "V-";
      n[45] = "e }[pB\u0010\u0000vTa\rq\u000e}_eW\u0005";
      n[46] = "s\rZ0";
      n[47] = "k\u0010s(\u0015";
      n[48] = "C\u000f-KFV6/&DW\u0019W!-OSC#";
      n[49] = "+n\u0007\u000b1/^N\f\u0004 `?@\u0007\u000f$:K";
      n[50] = "P(W-";
      n[51] = "TVO1";
      n[52] = "{\u001f\nKH_\u000e?\u0001DY\u0010o1\nO]J\u001b";
      n[53] = "y6e\u007f&fr9t0[~a>}y";
      n[54] = "\u0014BB";
      n[55] = "\u0002\u0018g\fc/w8l\u0003r`\u00166g\bv:b";
      n[56] = "@\u0015+pe855 \u007ftwT;+tp- ";
      n[57] = "wT@^1$\u0002tKQ kcz@Z$1\u0017";
      n[58] = "]\bdm\u0010\u0013((ob\u0001\\I&di\u0005\u0006=";
      n[59] = "u\u0015\u0005c\t\u007f\u00005\u000el\u00180a;\u0005g\u001cj\u0015";
      n[60] = "2\u0001\u0000@>\u001eG!\u000bO/Q&/\u0000D+\u000bR";
      n[61] = "h\u0011ifN{\u001d1bi_4|?ib[n\b";
      n[62] = "vogs3\t\u0003Ol|\"FbAgw&\u001c\u0016";
      n[63] = "U(y\u0004c{ \br\u000br4A\u0006y\u0000vn5";
      n[64] = "<r\u0003s\u00131\\";
      n[65] = "0Q\\/";
      n[66] = "*$[\n";
      n[67] = "K\t!\u0003aQ>)*\fp\u001e_'!\u0007tD+";
      n[68] = "_u]\u000fMX*UV\u0000\\\u0017WME\u0007U^?";
      n[69] = "%\u0016Cz\n,P6Hu\u001bc18C~\u001f9E";
      n[70] = "6X*9";
      n[71] = "#Y>8R\u0010(V/w.\t'V);\u0010\u0019";
      n[72] = "kc-x/{\u001eC&w>4\u007fM-|:n\u000b";
      n[73] = "2f7\fjy9i&C6p>k$\u000e0;\u0015b5\u0005+q";
      n[74] = "m@O`";
      n[75] = "P\u001c\u0003-";
      n[76] = "+Fxv";
      n[77] = "\u0017]`iQ\u0013b}kf@\\\u0003s`mD\u0006w";
      n[78] = "n\u001e;\u0004n\u0000\u001b>0\u000b\u007fOz0;\u0000{\u0015\u000e";
      n[79] = "\n|\u001b\u0003";
      n[80] = "\b98\u000f<M}\u00193\u0000-\u0002\u001c\u00178\u000b)Xh";
      n[81] = "Sr\\Y}$&RWVlkG\\\\]h13";
      n[82] = "\u0002\u001fRcEa\u0016X\u0011z*Ih\u0018I`\u0016k\u0012\u001d\u0017sKqh\u001aMuSk\u0019@\u0015}S\u000b";
      n[83] = "\u001d#;'X~I?&V\u001f\u0002\u001e .j\u0004x\u001b~=7\u001e\u0002\u001c$;/\u0004sF|3/d";
      n[84] = "V\u0017.'\u0015}\u0014E1=g\u001a)\fi)\f\"L\u0012;3\u001b";
      n[85] = "\"1\u001cE\u0005o`c\u0003_w\u001e]cW_N*lf[DK!";
      n[86] = "\nLH\u0002\u001c=\u0019A\u0002\u0006z\u0016r\u001cQ\u0015F&\b\u0019\u000f\u0006\u001b<r\u001eU\u0000\u0003&\u0003D\r\b\u0003F";
      n[87] = "q4ul$\u007fes6uKj\u001b3nowua60|*o\u001b5`u(d&2fj4\u0015";
      n[88] = "A;C$ 1\rnO}[\u001e32I>g/I7\u0017-:530M+\"/Bj\u0015#\"O";
      n[89] = "\u0004v;UI\f\u0007`8EIlB\u0018yH\u0014\u001eZt\"J\u0019\u001c=";
      n[90] = " oGn{\u007f3b\rj\u001ddX=\u0000=,e\"lL:~";
      n[91] = "\t~_$yC\n0\u00062z\"zO\u0000~n\u001eP&\u0002u'[ZO";
      n[92] = "Fw}\u0013\f\u0016\u0013y%WwM\u007f2(MLOD4\u007f\u0010\u0011S\u007f0%D\u000eI\u000ej}L\u000e)";
      n[93] = "a\\=;\u001d\u000eu\u001b~\"r&\u000b[&8N\u0004q^x+\u0013\u001e\u000b\\}/H\u000f3\\=r\td";
      n[94] = "&Nq`\u001b(2\t2yt'LIjcH\"6L4p\u00158LKnv\r\"=\u00116~\rB";
      n[95] = "*\u0001Q\\-'~\u001dL-p[)\u0002D\u0011q!,\\WLk[/\f^N`f(\nAR\u0011";
      n[96] = "9$4rvLl*l6\r1\u0000aa,6\u0015;g6qk\t\u0000";
      n[97] = ">VW\u0004D\u0006*\u0011\u0014\u001d+'TS\u0012C\u001a\r.\u0002^DH";
      n[98] = "\u0000$f\u000e<4\u0014c%\u0017S?j!#Ib?\u0010poN0";
      n[99] = "P|5vh^\u001b~-1U/*=(3i\u0001P8v 4\u001b*:s$o\n\u0012:3y.a";
      n[100] = "\u001fh|1F\u0007N`$i q >&oRYLe$bP>";
      n[101] = ";\u00138k\u0019Xx\u001d{k\u00171Hxs<\u001c\u000b?\u001a64MNmxq7\u0019Hb\t+o\u0011H\u0002";
      n[102] = "]Cu8\\;\t_hI\fG^@`u\u0000=[\u001es(\u001aG^M&;\u000f&\u001b\\ep\nG";
      n[103] = "&`n3N\u0016~34\"\u0013)cXf*\u0016[x4=(\u001bY";
      n[104] = "'#\b\u0000-<3dK\u0019B\u000eM$\u0013\u0003~67!M\u0010#,M&\u0017\u0016;6<|O\u001e;V";
      n[105] = "\u000fA|\u0016c#\u001b\u0006?\u000f\f\u0010eFg\u00150)\u001fC9\u0006m3eDc\u0000u)\u0014\u001e;\buI";
      n[106] = "Cg!\tAy\u00116eP>I\u007fn=\u0013\u0002y\u0005kc\u0000_c\u007fnf\u0017\u0003d\u0002obTXy\u007f";
      n[107] = "]\u001cm\u0006Vm\u000b\f$\u0013$D|ff\u001f@m]\n=\u001dMo:";
      n[108] = "\u001f_1\r+`\u000b\u0018r\u0014DNuX*\u000exj\u000f]t\u001d%puZ.\u001b=j\u0004\u0000v\u0013=\n";
      n[109] = "J=N'\u0011`\u0018l\n~n\\v6\fy_a\fg@~\r";
      n[110] = "0>E7Qwd\"XF0\u000b1c\u0014w\fq`/\u0013%m0m1S&\u001cj59SF";
      n[111] = "wKdE/~;\u001eh\u001cTo\u0005\u0004f^+r;F4A1";
      n[112] = "<M{k=?hQf\u001aFC?Nn&a9:\u0010}{{C9@typ~>Fke\u0001";
      n[113] = "Y\u0015ZTJ\u007f\u0001F\u0000E\u0017@\u0001-[@\n$\u0003T\rK\u000e*Z-";
      n[114] = "\n\t/a%}\u001eNlxJ]`\u000e4bvw\u001a\u000bjq+m`\fj&{v\u001a]&!)\u0017";
      n[115] = "-9L(0\nn#]6Pv\u001c+S!:Kv2@w9;";
      n[116] = "\u000e\u0019uNA!X\t<[36Uc3YT9\u0018\u0019*VWoi";
      n[117] = "}\u0017yHw.iP:Q\u0018\u0004\u0017\u0010bK$$m\u0015<Xy>\u0017\u0012f^a$fH>VaD";
      n[118] = "FJ\"&3kUGh\"UZ>\u001a;1ipD\u001fe\"4j>\u001a: 9kTI6-+a>";
      n[119] = "\u0012\u0002N/SrD\u0012\u0007:!f\u0015xNi\u001f1\u0014\u0002\u001f%\u0018cu";
      n[120] = "\u001bw8}(lMgqhZ{\u0004\r~|?gMbhv?&|";
      n[121] = "{\f#0LNb\rg4*\u001b\u0010\u0010i+\u001bC}\u0011%4Zr";
      n[122] = "j;Z<XPy6\u00108>w\u0012kC+\u0002Khn\u001d8_Q\u00125ZjEY`cJ#P+";
      n[123] = "Zcw_3p\u00166{\u0006HB(h#\u0001yoR9o\u0006+";
      n[124] = "=\n%\u001e?o)Mf\u0007PiW\r>\u001dle-\b`\u000e1\u007fW\u000f:\b)e&Ub\u0000)\u0005";
      n[125] = "O;S4z5\u001b'NE7IL8Fy&3IfU$<IE9X7!%\u001e;U5F";
      n[126] = "\u00161\u000b$\u001b+B-\u0016UJW\u0017lZdF-F ]6'lK>\u001d5V6\u00136\u001dU";
      n[127] = "rY\u001cU!\u001a&E\u0001$yfqZ\t\u0018}\u001ct\u0004\u001aEgfs\u0004M\u0015|\u001c\"HJG\u001d";
      n[128] = "mD{dy\u007fy\u00038}\u0016z\u0007C`g*u}F>two\u0007Adrouv\u001b<zo\u0015";
      n[129] = "\u000f\u0019\u0001L\u0014jY\tHYfC2c\nU\u0002j\u000f\u000fQW\u000fhh";
      n[130] = "Co$_=U\u0017s9.k)@l1\u0012aSE2\"O{)Bh$WaX\u00180,W\u0001";
      n[131] = "{$\u0014v\nqh)^rl@\u0003t\raPjyqSr\rp\u0003v\tt\u0015jr,Q|\u0015\n";
      n[132] = " \u0013Km\u0014k\"\u0018\u0002(\u001e\u0002_p9hL|$_DiH?\u007fB9";
      n[133] = "\u007f?J-&V)/\u00038TA\\E\f:3Ni?\u001550\u0018\u0018";
      n[134] = "BZ%(ps\tJ#5y\u001424g%pw\n\t`#ok{";
      n[135] = "\\OQa)M\u0004\u001c\u000bptr\u0014wP\"kO\u0018\nQ&(\u0014\u0005w";
      n[136] = "\u001f18\u000fNG\u000bv{\u0016!ku6#\f\u001dM\u000f3}\u001f@Wu4}H\u0010L\u000fe1OB-";
      n[137] = "QSH\u007f\u0003\u0000\u0012]\u000b\u007f\ri\u00048\n&\b\u001b\u000fTQ$\u0005\u0019h\u0001T6\u0013P\b\u0002B5\u0003Ph";
      n[138] = "\u001aut\u0019\u0019s\u0019cw\t\u0019\u0013Y\u001b6\u0004DaDwm\u0006Ic# a\tYsRz9\u0001Y\u0013";
      n[139] = "/DlhA\r,\u001br>0<N\u001b|fS\u0010s\u001czyOa";
      n[140] = "\u001e\u007f7d\u0005\u001e\rr}`c\u0018f/.s_\u0005\u001c*p`\u0002\u001ff-*f\u001a\u0005\u0017wrn\u001ae";
      n[141] = "NFi\u0005V[\u001c\u0017-\\)^rOu\u001f\u0015[\bJ+\fHArH.\b\u0013PJHnUR;";
      n[142] = "}\t.\u0015`:)\u00153d5F<\u0005,]0''T>d'**P-\u0005<{8i";
      n[143] = "jb\u0001&\u000f@~%B?`l\u0000e\u001a%\\Jz`D6\u0001P\u0000c\u0014?\u0003[=d\u0012 \u001f*";
      n[144] = "WR\u001ea`4C\u0015]x\u000f$=U\u0005b3>GP[qn$=W\u0001wv>L\rY\u007fv^";
      n[145] = "aY9'\u0017!u\u001ez>x\u0002\u000b^\"$D+q[|7\u00191\u000b\\&1\u0001+z\u0006~9\u0001K";
      n[146] = ":\u000fvN?\u0000h^2\u0017@\u0010\u0006\u0006jT|\u0000|\u00034G!\u001a\u0006\u0004nA9\u0000w^6I9`";
      n[147] = "c\u0011+0\u001e/1@oia0_\u00187*]/%\u001di9\u00005_\u001a3?\u0018/.@k7\u0018O";
      n[148] = "\u000fQM\u0002Aa[MPs?\u001d\fRXO\u001dg\t\fK\u0012\u0007\u001d\u000eVM\n\u001dlT\u000eE\n}";
      n[149] = "\rsS7:F\u00194\u0010.U\\gv\u0016pdM\u001d'Zw6";
      n[150] = "$d`?p\u00177i*;\u0016\u0015\\4y(*\f&1';w\u0016\\6}=o\f-l%5ol";
      n[151] = "\u0001!V}R$\u0012,\u001cy4#yqOj\b?\u0003t\u0011yU%yxNtF8\u0015#LyD_";
      n[152] = "'U:t\u0010d\u007f\u0006`eM[Fmp?E;e\u0013<jIb";
      n[153] = "!\u0003\u0000~,>5DCgC8K\u0004\u001b}\u007f41\u0001En\".K\u0002\u0015g %v\u0005\u0013x<T";
      n[154] = "#Z\u0001embo\u000f\r<\u0016WQSQ~xs,\u0006\u0010wkb";
      n[155] = "$\u0002U%y\u00004IS+E=J]\u0019{\"\r8@\u0018+<c";
      n[156] = "?\u0010S3N\u001c+W\u0010*!/U\u0017H0\u001d\u0016/\u0012\u0016#@\fU\u0011F*B\u0007h\u0016@5^v";
      n[157] = "Fy[uK\u001c\u0005w\u0018uEu\"\u0012\u0010\"NOBpU*\u001f\n\u0010\u0012\u0012)K\f\u001fcHqC\f\u007f";
      n[158] = ">bogmyl3+>\u0012z\u0002ks}.yxn-nsc\u0002i-9#xx8a>q\u0019";
      n[159] = "-j$v\u0010#9-go\u007f\u0018Gm?uC)=haf\u001e3Go;`\u0006)65ch\u0006I";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4], false, LH.class.getClassLoader());
            n[var4] = var5;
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            n[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(1347727053567165L, 0L);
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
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
            n[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1347727053567165L, 0L);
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
            var23 = b(1347727053567165L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 235 && var8 != 195 && var8 != 'm' && var8 != 218) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)n[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'X') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)n[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 235) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 195) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'm') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/LH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
