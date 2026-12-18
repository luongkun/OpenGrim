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

public class oi {
   private static final double S = 1.0E-7;
   private final double r;
   private final double v;
   private final double z;
   private final double e;
   private final double i;
   private final double U;
   private final Qu x;
   private final Qu O;
   private final double p;
   private final double o;
   private final double X;
   private final double C;
   private static final long a = odd.IN(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[29];
   private static final String[] g = new String[29];

   oi(LS param1, LS param2, long param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/oi.a J
      // 003: lload 3
      // 004: lxor
      // 005: lstore 3
      // 006: lload 3
      // 007: dup2
      // 008: ldc2_w 49766218491389
      // 00b: lxor
      // 00c: lstore 5
      // 00e: dup2
      // 00f: ldc2_w 970024033638
      // 012: lxor
      // 013: lstore 7
      // 015: dup2
      // 016: ldc2_w 54591105296800
      // 019: lxor
      // 01a: lstore 9
      // 01c: dup2
      // 01d: ldc2_w 29952352789921
      // 020: lxor
      // 021: lstore 11
      // 023: pop2
      // 024: aload 0
      // 025: invokespecial java/lang/Object.<init> ()V
      // 028: aload 1
      // 029: ldc2_w 8690336982963004075
      // 02c: lload 3
      // 02d: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: aload 1
      // 033: ldc2_w 8690692307972050241
      // 036: lload 3
      // 037: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: dcmpl
      // 03d: ifgt 06e
      // 040: new java/lang/IllegalArgumentException
      // 043: dup
      // 044: aload 1
      // 045: lload 11
      // 047: aload 2
      // 048: bipush 3
      // 049: anewarray 4
      // 04c: dup_x1
      // 04d: swap
      // 04e: bipush 2
      // 04f: swap
      // 050: aastore
      // 051: dup_x2
      // 052: dup_x2
      // 053: pop
      // 054: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 057: bipush 1
      // 058: swap
      // 059: aastore
      // 05a: dup_x1
      // 05b: swap
      // 05c: bipush 0
      // 05d: swap
      // 05e: aastore
      // 05f: ldc2_w 8689755221902758921
      // 062: lload 3
      // 063: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: pop
      // 069: aconst_null
      // 06a: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 06d: athrow
      // 06e: aload 1
      // 06f: ldc2_w 8690270073765868608
      // 072: lload 3
      // 073: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: aload 1
      // 079: ldc2_w 8690692307972050241
      // 07c: lload 3
      // 07d: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: dsub
      // 083: dstore 13
      // 085: aload 1
      // 086: ldc2_w 8690513082903714546
      // 089: lload 3
      // 08a: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: aload 1
      // 090: ldc2_w 8690270073765868608
      // 093: lload 3
      // 094: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: dsub
      // 09a: dstore 15
      // 09c: aload 1
      // 09d: ldc2_w 8690336982963004075
      // 0a0: lload 3
      // 0a1: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: aload 1
      // 0a7: ldc2_w 8690513082903714546
      // 0aa: lload 3
      // 0ab: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: dsub
      // 0b1: dstore 17
      // 0b3: dload 13
      // 0b5: lconst_0
      // 0b6: lload 3
      // 0b7: lcmp
      // 0b8: ifgt 0c2
      // 0bb: dconst_0
      // 0bc: dcmpg
      // 0bd: iflt 10f
      // 0c0: dload 17
      // 0c2: dconst_0
      // 0c3: dcmpg
      // 0c4: iflt 10f
      // 0c7: goto 0d4
      // 0ca: ldc2_w 8689979781427317257
      // 0cd: lload 3
      // 0ce: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: dload 15
      // 0d6: lconst_0
      // 0d7: lload 3
      // 0d8: lcmp
      // 0d9: ifgt 18c
      // 0dc: dconst_0
      // 0dd: dcmpg
      // 0de: ifge 147
      // 0e1: goto 0ee
      // 0e4: ldc2_w 8689979781427317257
      // 0e7: lload 3
      // 0e8: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: dload 15
      // 0f0: dload 15
      // 0f2: lconst_0
      // 0f3: lload 3
      // 0f4: lcmp
      // 0f5: ifgt 18b
      // 0f8: dmul
      // 0f9: dload 13
      // 0fb: dload 17
      // 0fd: dmul
      // 0fe: dcmpl
      // 0ff: ifle 147
      // 102: goto 10f
      // 105: ldc2_w 8689979781427317257
      // 108: lload 3
      // 109: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: new java/lang/IllegalArgumentException
      // 112: dup
      // 113: aload 1
      // 114: lload 11
      // 116: aload 2
      // 117: bipush 3
      // 118: anewarray 4
      // 11b: dup_x1
      // 11c: swap
      // 11d: bipush 2
      // 11e: swap
      // 11f: aastore
      // 120: dup_x2
      // 121: dup_x2
      // 122: pop
      // 123: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 126: bipush 1
      // 127: swap
      // 128: aastore
      // 129: dup_x1
      // 12a: swap
      // 12b: bipush 0
      // 12c: swap
      // 12d: aastore
      // 12e: ldc2_w 8689755221902758921
      // 131: lload 3
      // 132: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: pop
      // 138: aconst_null
      // 139: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 13c: athrow
      // 13d: ldc2_w 8689979781427317257
      // 140: lload 3
      // 141: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: ldc2_w 1.0E-7
      // 14a: dconst_1
      // 14b: aload 2
      // 14c: ldc2_w 8690692307972050241
      // 14f: lload 3
      // 150: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: invokestatic java/lang/Math.abs (D)D
      // 158: aload 2
      // 159: ldc2_w 8690270073765868608
      // 15c: lload 3
      // 15d: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: invokestatic java/lang/Math.abs (D)D
      // 165: invokestatic java/lang/Math.max (DD)D
      // 168: aload 2
      // 169: ldc2_w 8690513082903714546
      // 16c: lload 3
      // 16d: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: invokestatic java/lang/Math.abs (D)D
      // 175: aload 2
      // 176: ldc2_w 8690336982963004075
      // 179: lload 3
      // 17a: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: invokestatic java/lang/Math.abs (D)D
      // 182: invokestatic java/lang/Math.max (DD)D
      // 185: invokestatic java/lang/Math.max (DD)D
      // 188: invokestatic java/lang/Math.max (DD)D
      // 18b: dmul
      // 18c: dstore 19
      // 18e: ldc2_w 3.0
      // 191: aload 2
      // 192: ldc2_w 8690270073765868608
      // 195: lload 3
      // 196: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: aload 2
      // 19c: ldc2_w 8690692307972050241
      // 19f: lload 3
      // 1a0: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: dsub
      // 1a6: invokestatic java/lang/Math.abs (D)D
      // 1a9: aload 2
      // 1aa: ldc2_w 8690513082903714546
      // 1ad: lload 3
      // 1ae: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: aload 2
      // 1b4: ldc2_w 8690270073765868608
      // 1b7: lload 3
      // 1b8: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: dsub
      // 1be: invokestatic java/lang/Math.abs (D)D
      // 1c1: aload 2
      // 1c2: ldc2_w 8690336982963004075
      // 1c5: lload 3
      // 1c6: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: aload 2
      // 1cc: ldc2_w 8690513082903714546
      // 1cf: lload 3
      // 1d0: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: dsub
      // 1d6: invokestatic java/lang/Math.abs (D)D
      // 1d9: invokestatic java/lang/Math.max (DD)D
      // 1dc: invokestatic java/lang/Math.max (DD)D
      // 1df: dmul
      // 1e0: dstore 21
      // 1e2: aload 0
      // 1e3: aload 1
      // 1e4: ldc2_w 8690692307972050241
      // 1e7: lload 3
      // 1e8: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: putfield a/oi.r D
      // 1f0: aload 0
      // 1f1: aload 2
      // 1f2: ldc2_w 8690692307972050241
      // 1f5: lload 3
      // 1f6: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: putfield a/oi.v D
      // 1fe: aload 0
      // 1ff: aload 1
      // 200: ldc2_w 8690336982963004075
      // 203: lload 3
      // 204: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: putfield a/oi.z D
      // 20c: aload 0
      // 20d: aload 2
      // 20e: ldc2_w 8690336982963004075
      // 211: lload 3
      // 212: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: putfield a/oi.e D
      // 21a: aload 0
      // 21b: ldc2_w 0.5
      // 21e: aload 1
      // 21f: ldc2_w 8690692307972050241
      // 222: lload 3
      // 223: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: lload 3
      // 229: lconst_1
      // 22a: lcmp
      // 22b: ifle 249
      // 22e: aload 1
      // 22f: ldc2_w 8690336982963004075
      // 232: lload 3
      // 233: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: dadd
      // 239: dmul
      // 23a: putfield a/oi.i D
      // 23d: aload 0
      // 23e: dload 21
      // 240: dconst_0
      // 241: dcmpl
      // 242: ifle 257
      // 245: dload 19
      // 247: dload 21
      // 249: ddiv
      // 24a: goto 25a
      // 24d: ldc2_w 8689979781427317257
      // 250: lload 3
      // 251: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: athrow
      // 257: ldc2_w Infinity
      // 25a: putfield a/oi.U D
      // 25d: aload 0
      // 25e: new a/Qu
      // 261: dup
      // 262: lload 9
      // 264: aload 1
      // 265: aload 2
      // 266: invokespecial a/Qu.<init> (JLa/LS;La/LS;)V
      // 269: putfield a/oi.x La/Qu;
      // 26c: aload 0
      // 26d: lload 3
      // 26e: lconst_1
      // 26f: lcmp
      // 270: iflt 326
      // 273: new a/Qu
      // 276: dup
      // 277: aload 1
      // 278: ldc2_w 8690438090979423417
      // 27b: lload 3
      // 27c: invokedynamic L (Ljava/lang/Object;JJ)La/LS; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: lload 9
      // 283: dup2_x1
      // 284: pop2
      // 285: aload 2
      // 286: ldc2_w 8690438090979423417
      // 289: lload 3
      // 28a: invokedynamic L (Ljava/lang/Object;JJ)La/LS; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: invokespecial a/Qu.<init> (JLa/LS;La/LS;)V
      // 292: putfield a/oi.O La/Qu;
      // 295: aload 0
      // 296: aload 0
      // 297: getfield a/oi.x La/Qu;
      // 29a: lload 7
      // 29c: bipush 1
      // 29d: anewarray 4
      // 2a0: dup_x2
      // 2a1: dup_x2
      // 2a2: pop
      // 2a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a6: bipush 0
      // 2a7: swap
      // 2a8: aastore
      // 2a9: ldc2_w 8690625444948081100
      // 2ac: lload 3
      // 2ad: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: putfield a/oi.p D
      // 2b5: aload 0
      // 2b6: aload 0
      // 2b7: getfield a/oi.O La/Qu;
      // 2ba: lload 7
      // 2bc: bipush 1
      // 2bd: anewarray 4
      // 2c0: dup_x2
      // 2c1: dup_x2
      // 2c2: pop
      // 2c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c6: bipush 0
      // 2c7: swap
      // 2c8: aastore
      // 2c9: ldc2_w 8690625444948081100
      // 2cc: lload 3
      // 2cd: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: putfield a/oi.o D
      // 2d5: aload 0
      // 2d6: aload 1
      // 2d7: ldc2_w 8690270073765868608
      // 2da: lload 3
      // 2db: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: aload 1
      // 2e1: ldc2_w 8690692307972050241
      // 2e4: lload 3
      // 2e5: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: dcmpl
      // 2eb: ifle 326
      // 2ee: aload 2
      // 2ef: ldc2_w 8690270073765868608
      // 2f2: lload 3
      // 2f3: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: aload 2
      // 2f9: ldc2_w 8690692307972050241
      // 2fc: lload 3
      // 2fd: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 302: dsub
      // 303: aload 1
      // 304: ldc2_w 8690270073765868608
      // 307: lload 3
      // 308: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: aload 1
      // 30e: ldc2_w 8690692307972050241
      // 311: lload 3
      // 312: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: dsub
      // 318: ddiv
      // 319: goto 37d
      // 31c: ldc2_w 8689979781427317257
      // 31f: lload 3
      // 320: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: athrow
      // 326: aload 1
      // 327: ldc2_w 8690513082903714546
      // 32a: lload 3
      // 32b: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: aload 1
      // 331: lload 3
      // 332: lconst_0
      // 333: lcmp
      // 334: ifle 35a
      // 337: ldc2_w 8690692307972050241
      // 33a: lload 3
      // 33b: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 340: dcmpl
      // 341: ifle 37c
      // 344: aload 2
      // 345: ldc2_w 8690513082903714546
      // 348: lload 3
      // 349: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: aload 2
      // 34f: ldc2_w 8690692307972050241
      // 352: lload 3
      // 353: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: dsub
      // 359: aload 1
      // 35a: ldc2_w 8690513082903714546
      // 35d: lload 3
      // 35e: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 363: aload 1
      // 364: ldc2_w 8690692307972050241
      // 367: lload 3
      // 368: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36d: dsub
      // 36e: ddiv
      // 36f: goto 37d
      // 372: ldc2_w 8689979781427317257
      // 375: lload 3
      // 376: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: athrow
      // 37c: dconst_0
      // 37d: putfield a/oi.X D
      // 380: aload 0
      // 381: aload 1
      // 382: ldc2_w 8690513082903714546
      // 385: lconst_1
      // 386: lload 3
      // 387: lcmp
      // 388: ifge 3db
      // 38b: lload 3
      // 38c: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 391: aload 1
      // 392: ldc2_w 8690336982963004075
      // 395: lload 3
      // 396: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: dcmpg
      // 39c: ifge 3d7
      // 39f: aload 2
      // 3a0: ldc2_w 8690336982963004075
      // 3a3: lload 3
      // 3a4: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: aload 2
      // 3aa: ldc2_w 8690513082903714546
      // 3ad: lload 3
      // 3ae: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: dsub
      // 3b4: aload 1
      // 3b5: ldc2_w 8690336982963004075
      // 3b8: lload 3
      // 3b9: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: aload 1
      // 3bf: ldc2_w 8690513082903714546
      // 3c2: lload 3
      // 3c3: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c8: dsub
      // 3c9: ddiv
      // 3ca: goto 42e
      // 3cd: ldc2_w 8689979781427317257
      // 3d0: lload 3
      // 3d1: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d6: athrow
      // 3d7: aload 1
      // 3d8: ldc2_w 8690270073765868608
      // 3db: lload 3
      // 3dc: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e1: lconst_1
      // 3e2: lload 3
      // 3e3: lcmp
      // 3e4: ifgt 420
      // 3e7: aload 1
      // 3e8: ldc2_w 8690336982963004075
      // 3eb: lload 3
      // 3ec: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f1: dcmpg
      // 3f2: ifge 42d
      // 3f5: aload 2
      // 3f6: ldc2_w 8690336982963004075
      // 3f9: lload 3
      // 3fa: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ff: aload 2
      // 400: ldc2_w 8690270073765868608
      // 403: lload 3
      // 404: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 409: dsub
      // 40a: aload 1
      // 40b: ldc2_w 8690336982963004075
      // 40e: lload 3
      // 40f: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 414: aload 1
      // 415: ldc2_w 8690270073765868608
      // 418: lload 3
      // 419: invokedynamic L (Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41e: dsub
      // 41f: ddiv
      // 420: goto 42e
      // 423: ldc2_w 8689979781427317257
      // 426: lload 3
      // 427: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42c: athrow
      // 42d: dconst_0
      // 42e: putfield a/oi.C D
      // 431: aload 0
      // 432: lload 3
      // 433: ldc2_w 4490658474603166939
      // 436: lcmp
      // 437: ifgt 459
      // 43a: getfield a/oi.x La/Qu;
      // 43d: lload 5
      // 43f: bipush 1
      // 440: anewarray 4
      // 443: dup_x2
      // 444: dup_x2
      // 445: pop
      // 446: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 449: bipush 0
      // 44a: swap
      // 44b: aastore
      // 44c: ldc2_w 8690578366572355945
      // 44f: lload 3
      // 450: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 455: ifeq 4dc
      // 458: aload 0
      // 459: getfield a/oi.O La/Qu;
      // 45c: lload 5
      // 45e: bipush 1
      // 45f: anewarray 4
      // 462: dup_x2
      // 463: dup_x2
      // 464: pop
      // 465: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 468: bipush 0
      // 469: swap
      // 46a: aastore
      // 46b: ldc2_w 8690578366572355945
      // 46e: lload 3
      // 46f: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 474: ifeq 4dc
      // 477: goto 484
      // 47a: ldc2_w 8689979781427317257
      // 47d: lload 3
      // 47e: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 483: athrow
      // 484: dload 21
      // 486: invokestatic java/lang/Double.isFinite (D)Z
      // 489: ifeq 4dc
      // 48c: goto 499
      // 48f: ldc2_w 8689979781427317257
      // 492: lload 3
      // 493: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 498: athrow
      // 499: dload 19
      // 49b: invokestatic java/lang/Double.isFinite (D)Z
      // 49e: ifeq 4dc
      // 4a1: goto 4ae
      // 4a4: ldc2_w 8689979781427317257
      // 4a7: lload 3
      // 4a8: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ad: athrow
      // 4ae: aload 0
      // 4af: getfield a/oi.X D
      // 4b2: invokestatic java/lang/Double.isFinite (D)Z
      // 4b5: ifeq 4dc
      // 4b8: goto 4c5
      // 4bb: ldc2_w 8689979781427317257
      // 4be: lload 3
      // 4bf: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c4: athrow
      // 4c5: aload 0
      // 4c6: getfield a/oi.C D
      // 4c9: invokestatic java/lang/Double.isFinite (D)Z
      // 4cc: ifne 514
      // 4cf: goto 4dc
      // 4d2: ldc2_w 8689979781427317257
      // 4d5: lload 3
      // 4d6: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4db: athrow
      // 4dc: new java/lang/IllegalArgumentException
      // 4df: dup
      // 4e0: aload 1
      // 4e1: lload 11
      // 4e3: aload 2
      // 4e4: bipush 3
      // 4e5: anewarray 4
      // 4e8: dup_x1
      // 4e9: swap
      // 4ea: bipush 2
      // 4eb: swap
      // 4ec: aastore
      // 4ed: dup_x2
      // 4ee: dup_x2
      // 4ef: pop
      // 4f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f3: bipush 1
      // 4f4: swap
      // 4f5: aastore
      // 4f6: dup_x1
      // 4f7: swap
      // 4f8: bipush 0
      // 4f9: swap
      // 4fa: aastore
      // 4fb: ldc2_w 8689755221902758921
      // 4fe: lload 3
      // 4ff: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 504: pop
      // 505: aconst_null
      // 506: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 509: athrow
      // 50a: ldc2_w 8689979781427317257
      // 50d: lload 3
      // 50e: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 513: athrow
      // 514: return
      // try (95 -> 107): 108 java/lang/IllegalArgumentException
      // try (103 -> 120): 121 java/lang/IllegalArgumentException
      // try (112 -> 137): 138 java/lang/IllegalArgumentException
      // try (125 -> 173): 173 java/lang/IllegalArgumentException
      // try (240 -> 290): 290 java/lang/IllegalArgumentException
      // try (295 -> 389): 389 java/lang/IllegalArgumentException
      // try (393 -> 427): 427 java/lang/IllegalArgumentException
      // try (432 -> 468): 468 java/lang/IllegalArgumentException
      // try (472 -> 506): 506 java/lang/IllegalArgumentException
      // try (511 -> 548): 549 java/lang/IllegalArgumentException
      // try (532 -> 556): 557 java/lang/IllegalArgumentException
      // try (553 -> 564): 565 java/lang/IllegalArgumentException
      // try (561 -> 573): 574 java/lang/IllegalArgumentException
      // try (569 -> 582): 583 java/lang/IllegalArgumentException
      // try (578 -> 618): 618 java/lang/IllegalArgumentException
   }

   double Y(Object[] param1) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: pop
      // 017: getstatic a/oi.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 23624633617129
      // 022: lxor
      // 023: lstore 6
      // 025: dup2
      // 026: ldc2_w 99466374030578
      // 029: lxor
      // 02a: lstore 8
      // 02c: pop2
      // 02d: ldc2_w -8886870161800076645
      // 030: lload 2
      // 031: invokedynamic K (JJ)I bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: istore 10
      // 038: dload 4
      // 03a: aload 0
      // 03b: iload 10
      // 03d: ifeq 07e
      // 040: getfield a/oi.r D
      // 043: dcmpl
      // 044: ifne 063
      // 047: goto 054
      // 04a: ldc2_w -8886973423983020485
      // 04d: lload 2
      // 04e: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 0
      // 055: getfield a/oi.v D
      // 058: dreturn
      // 059: ldc2_w -8886973423983020485
      // 05c: lload 2
      // 05d: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: dload 4
      // 065: lconst_0
      // 066: lload 2
      // 067: lcmp
      // 068: ifge 096
      // 06b: iload 10
      // 06d: ifeq 096
      // 070: aload 0
      // 071: goto 07e
      // 074: ldc2_w -8886973423983020485
      // 077: lload 2
      // 078: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: getfield a/oi.z D
      // 081: dcmpl
      // 082: ifne 094
      // 085: aload 0
      // 086: getfield a/oi.e D
      // 089: dreturn
      // 08a: ldc2_w -8886973423983020485
      // 08d: lload 2
      // 08e: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: dload 4
      // 096: iload 10
      // 098: ifeq 182
      // 09b: aload 0
      // 09c: lload 2
      // 09d: lconst_1
      // 09e: lcmp
      // 09f: ifle 126
      // 0a2: getfield a/oi.i D
      // 0a5: dcmpg
      // 0a6: ifgt 121
      // 0a9: goto 0b6
      // 0ac: ldc2_w -8886973423983020485
      // 0af: lload 2
      // 0b0: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: aload 0
      // 0b7: getfield a/oi.v D
      // 0ba: aload 0
      // 0bb: getfield a/oi.x La/Qu;
      // 0be: aload 0
      // 0bf: getfield a/oi.x La/Qu;
      // 0c2: dload 4
      // 0c4: aload 0
      // 0c5: getfield a/oi.U D
      // 0c8: lload 6
      // 0ca: dup2_x2
      // 0cb: pop2
      // 0cc: bipush 3
      // 0cd: anewarray 4
      // 0d0: dup_x2
      // 0d1: dup_x2
      // 0d2: pop
      // 0d3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d6: bipush 2
      // 0d7: swap
      // 0d8: aastore
      // 0d9: dup_x2
      // 0da: dup_x2
      // 0db: pop
      // 0dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0df: bipush 1
      // 0e0: swap
      // 0e1: aastore
      // 0e2: dup_x2
      // 0e3: dup_x2
      // 0e4: pop
      // 0e5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e8: bipush 0
      // 0e9: swap
      // 0ea: aastore
      // 0eb: ldc2_w -8886857931802138210
      // 0ee: lload 2
      // 0ef: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: lload 8
      // 0f6: bipush 2
      // 0f7: anewarray 4
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100: bipush 1
      // 101: swap
      // 102: aastore
      // 103: dup_x2
      // 104: dup_x2
      // 105: pop
      // 106: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 109: bipush 0
      // 10a: swap
      // 10b: aastore
      // 10c: ldc2_w -8886762489877983103
      // 10f: lload 2
      // 110: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: dadd
      // 116: dreturn
      // 117: ldc2_w -8886973423983020485
      // 11a: lload 2
      // 11b: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: aload 0
      // 122: getfield a/oi.e D
      // 125: aload 0
      // 126: getfield a/oi.O La/Qu;
      // 129: aload 0
      // 12a: getfield a/oi.O La/Qu;
      // 12d: dload 4
      // 12f: dneg
      // 130: aload 0
      // 131: getfield a/oi.U D
      // 134: lload 6
      // 136: dup2_x2
      // 137: pop2
      // 138: bipush 3
      // 139: anewarray 4
      // 13c: dup_x2
      // 13d: dup_x2
      // 13e: pop
      // 13f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 142: bipush 2
      // 143: swap
      // 144: aastore
      // 145: dup_x2
      // 146: dup_x2
      // 147: pop
      // 148: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14b: bipush 1
      // 14c: swap
      // 14d: aastore
      // 14e: dup_x2
      // 14f: dup_x2
      // 150: pop
      // 151: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 154: bipush 0
      // 155: swap
      // 156: aastore
      // 157: ldc2_w -8886857931802138210
      // 15a: lload 2
      // 15b: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: lload 8
      // 162: bipush 2
      // 163: anewarray 4
      // 166: dup_x2
      // 167: dup_x2
      // 168: pop
      // 169: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16c: bipush 1
      // 16d: swap
      // 16e: aastore
      // 16f: dup_x2
      // 170: dup_x2
      // 171: pop
      // 172: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 175: bipush 0
      // 176: swap
      // 177: aastore
      // 178: ldc2_w -8886762489877983103
      // 17b: lload 2
      // 17c: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: dsub
      // 182: dreturn
      // try (32 -> 39): 40 java/lang/IllegalArgumentException
      // try (36 -> 47): 47 java/lang/IllegalArgumentException
      // try (51 -> 59): 60 java/lang/IllegalArgumentException
      // try (64 -> 70): 70 java/lang/IllegalArgumentException
      // try (75 -> 85): 86 java/lang/IllegalArgumentException
      // try (77 -> 150): 150 java/lang/IllegalArgumentException
   }

   double a(Object[] param1) {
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
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 4
      // 016: pop
      // 017: getstatic a/oi.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w 45871984226386
      // 022: lxor
      // 023: lstore 6
      // 025: dup2
      // 026: ldc2_w 136468158440779
      // 029: lxor
      // 02a: lstore 8
      // 02c: pop2
      // 02d: ldc2_w -4751224589104359392
      // 030: lload 2
      // 031: invokedynamic K (JJ)I bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: istore 10
      // 038: dload 4
      // 03a: aload 0
      // 03b: iload 10
      // 03d: ifeq 07e
      // 040: getfield a/oi.r D
      // 043: dcmpl
      // 044: ifne 063
      // 047: goto 054
      // 04a: ldc2_w -4751266797438530432
      // 04d: lload 2
      // 04e: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: aload 0
      // 055: getfield a/oi.p D
      // 058: dreturn
      // 059: ldc2_w -4751266797438530432
      // 05c: lload 2
      // 05d: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: dload 4
      // 065: lconst_1
      // 066: lload 2
      // 067: lcmp
      // 068: ifge 096
      // 06b: iload 10
      // 06d: ifeq 096
      // 070: aload 0
      // 071: goto 07e
      // 074: ldc2_w -4751266797438530432
      // 077: lload 2
      // 078: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: getfield a/oi.z D
      // 081: dcmpl
      // 082: ifne 094
      // 085: aload 0
      // 086: getfield a/oi.o D
      // 089: dreturn
      // 08a: ldc2_w -4751266797438530432
      // 08d: lload 2
      // 08e: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: dload 4
      // 096: iload 10
      // 098: ifeq 168
      // 09b: aload 0
      // 09c: getfield a/oi.i D
      // 09f: dcmpg
      // 0a0: ifgt 111
      // 0a3: goto 0b0
      // 0a6: ldc2_w -4751266797438530432
      // 0a9: lload 2
      // 0aa: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: aload 0
      // 0b1: getfield a/oi.x La/Qu;
      // 0b4: aload 0
      // 0b5: getfield a/oi.x La/Qu;
      // 0b8: dload 4
      // 0ba: lload 6
      // 0bc: dconst_0
      // 0bd: bipush 3
      // 0be: anewarray 4
      // 0c1: dup_x2
      // 0c2: dup_x2
      // 0c3: pop
      // 0c4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c7: bipush 2
      // 0c8: swap
      // 0c9: aastore
      // 0ca: dup_x2
      // 0cb: dup_x2
      // 0cc: pop
      // 0cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d0: bipush 1
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x2
      // 0d4: dup_x2
      // 0d5: pop
      // 0d6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d9: bipush 0
      // 0da: swap
      // 0db: aastore
      // 0dc: ldc2_w -4751098529720298715
      // 0df: lload 2
      // 0e0: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: lload 8
      // 0e7: bipush 2
      // 0e8: anewarray 4
      // 0eb: dup_x2
      // 0ec: dup_x2
      // 0ed: pop
      // 0ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f1: bipush 1
      // 0f2: swap
      // 0f3: aastore
      // 0f4: dup_x2
      // 0f5: dup_x2
      // 0f6: pop
      // 0f7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0fa: bipush 0
      // 0fb: swap
      // 0fc: aastore
      // 0fd: ldc2_w -4750465204311283338
      // 100: lload 2
      // 101: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: dreturn
      // 107: ldc2_w -4751266797438530432
      // 10a: lload 2
      // 10b: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: aload 0
      // 112: getfield a/oi.O La/Qu;
      // 115: aload 0
      // 116: getfield a/oi.O La/Qu;
      // 119: dload 4
      // 11b: dneg
      // 11c: lload 6
      // 11e: dconst_0
      // 11f: bipush 3
      // 120: anewarray 4
      // 123: dup_x2
      // 124: dup_x2
      // 125: pop
      // 126: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 129: bipush 2
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x2
      // 12d: dup_x2
      // 12e: pop
      // 12f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 132: bipush 1
      // 133: swap
      // 134: aastore
      // 135: dup_x2
      // 136: dup_x2
      // 137: pop
      // 138: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13b: bipush 0
      // 13c: swap
      // 13d: aastore
      // 13e: ldc2_w -4751098529720298715
      // 141: lload 2
      // 142: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: lload 8
      // 149: bipush 2
      // 14a: anewarray 4
      // 14d: dup_x2
      // 14e: dup_x2
      // 14f: pop
      // 150: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 153: bipush 1
      // 154: swap
      // 155: aastore
      // 156: dup_x2
      // 157: dup_x2
      // 158: pop
      // 159: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 15c: bipush 0
      // 15d: swap
      // 15e: aastore
      // 15f: ldc2_w -4750465204311283338
      // 162: lload 2
      // 163: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/oi.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: dreturn
      // try (32 -> 39): 40 java/lang/IllegalArgumentException
      // try (36 -> 47): 47 java/lang/IllegalArgumentException
      // try (51 -> 59): 60 java/lang/IllegalArgumentException
      // try (64 -> 70): 70 java/lang/IllegalArgumentException
      // try (75 -> 81): 82 java/lang/IllegalArgumentException
      // try (77 -> 140): 140 java/lang/IllegalArgumentException
   }

   double z(Object[] var1) {
      return this.p;
   }

   double x(Object[] var1) {
      return this.o;
   }

   double X(Object[] var1) {
      return this.X;
   }

   double R(Object[] var1) {
      return this.C;
   }

   private static String B(Object[] var0) {
      LS var2 = (LS)var0[2];
      LS var1 = (LS)var0[0];
      long var3 = (Long)var0[1];
      var3 = a ^ var3;
      double var10000 = b<"L">(var1, 3084613674510753556L, var3);
      double var10001 = b<"L">(var2, 3084613674510753556L, var3);
      double var10002 = b<"L">(var1, 3084754390807471637L, var3);
      double var10003 = b<"L">(var2, 3084754390807471637L, var3);
      double var10004 = b<"L">(var1, 3084916036277766311L, var3);
      double var10005 = b<"L">(var2, 3084916036277766311L, var3);
      double var10006 = b<"L">(var1, 3084809759347536126L, var3);
      double var5 = b<"L">(var2, 3084809759347536126L, var3);
      double var7 = var10006;
      double var9 = var10005;
      double var11 = var10004;
      double var13 = var10003;
      double var15 = var10002;
      double var17 = var10001;
      double var19 = var10000;
      return a<"f">(30931, 3581414093207216972L ^ var3)
         + var19
         + a<"f">(673, 2548610925973625149L ^ var3)
         + var17
         + a<"f">(11025, 6710100386616111244L ^ var3)
         + var15
         + a<"f">(673, 2548610925973625149L ^ var3)
         + var13
         + a<"f">(11025, 6710100386616111244L ^ var3)
         + var11
         + a<"f">(673, 2548610925973625149L ^ var3)
         + var9
         + a<"f">(11025, 6710100386616111244L ^ var3)
         + var7
         + a<"f">(673, 2548610925973625149L ^ var3)
         + var5
         + ")";
   }

   static {
      a();
      long var0 = a ^ 79983752478562L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "q/A\u0091·`\u0012*\u0083à\u009f\u008a«l.Ã\u0010\u008cò\u0014\u0011Qÿ:¼ª\u000eÖ]¯h{+\u0018!\u0003\u0098hÍ]ë×\u009fLJ\u008b\u001f¼0ü\\Ný\u000bÌÓ®«";
      int var8 = "q/A\u0091·`\u0012*\u0083à\u009f\u008a«l.Ã\u0010\u008cò\u0014\u0011Qÿ:¼ª\u000eÖ]¯h{+\u0018!\u0003\u0098hÍ]ë×\u009fLJ\u008b\u001f¼0ü\\Ný\u000bÌÓ®«"
         .length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new ConcurrentHashMap();
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29015;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/oi", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = c.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/oi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 20;
         case 1 -> 7;
         case 2 -> 21;
         case 3 -> 33;
         case 4 -> 12;
         case 5 -> 19;
         case 6 -> 4;
         case 7 -> 40;
         case 8 -> 32;
         case 9 -> 53;
         case 10 -> 23;
         case 11 -> 16;
         case 12 -> 54;
         case 13 -> 61;
         case 14 -> 38;
         case 15 -> 5;
         case 16 -> 59;
         case 17 -> 46;
         case 18 -> 55;
         case 19 -> 0;
         case 20 -> 63;
         case 21 -> 52;
         case 22 -> 60;
         case 23 -> 14;
         case 24 -> 6;
         case 25 -> 41;
         case 26 -> 51;
         case 27 -> 49;
         case 28 -> 1;
         case 29 -> 13;
         case 30 -> 62;
         case 31 -> 47;
         case 32 -> 17;
         case 33 -> 15;
         case 34 -> 48;
         case 35 -> 18;
         case 36 -> 2;
         case 37 -> 36;
         case 38 -> 37;
         case 39 -> 27;
         case 40 -> 45;
         case 41 -> 43;
         case 42 -> 28;
         case 43 -> 26;
         case 44 -> 58;
         case 45 -> 8;
         case 46 -> 3;
         case 47 -> 56;
         case 48 -> 44;
         case 49 -> 35;
         case 50 -> 30;
         case 51 -> 11;
         case 52 -> 25;
         case 53 -> 9;
         case 54 -> 24;
         case 55 -> 10;
         case 56 -> 22;
         case 57 -> 50;
         case 58 -> 42;
         case 59 -> 29;
         case 60 -> 39;
         case 61 -> 57;
         case 62 -> 34;
         default -> 31;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "%fP ";
      f[1] = "+Wew&=^wnx7r?yes3(K";
      f[2] = boolean.class;
      g[2] = "java/lang/Boolean";
      f[3] = "\u0003$\u001fG\u0019\u0004v\u0004\u0014H\bK\u0017\n\u001fC\f\u0011c";
      f[4] = double.class;
      g[4] = "java/lang/Double";
      f[5] = "\u001b@N\u0004";
      f[6] = "y`^s";
      f[7] = "\\\t\u000f'R0W\u0006\u001eh50Z\r\u001e'\u0010\u001dD\u000f\f+\u00192B-\u0001%\u0019,B\u0001\u0016(";
      f[8] = "w5\u0012cj}\u0002\u0015\u0019l{2c\u001b\u0012g\u007fh\u0017";
      f[9] = "\u0016x*\rIY\u001dw;B4A\u000ep2\u000b";
      f[10] = "K?:* \u0007>\u001f1%1H_\u0011:.5\u0012+";
      f[11] = "3\u0014d ";
      f[12] = int.class;
      g[12] = "java/lang/Integer";
      f[13] = "W\t\u0013\u001bz*\")\u0018\u0014keC'\u0013\u001fo?7";
      f[14] = "bR=M\u00006\u0017r6B\u0011yv|=I\u0015#\u0002";
      f[15] = "dh*Yrfog;\u0016\u0013hdl?L";
      f[16] = ".SJ\u0007\u0012x#F\u0015g\u001dIpZ\u0018X\f0;S\u001cXvp/TB\u0018\u001cs!\u0017Ug";
      f[17] = "\u0006\r\u001b\u0017'%\u000b\u0018Dw,\u0014X\u0004IH9m\u0013\rMHC/RH\u0016\u0018.v\u0013\u001b\u000ew";
      f[18] = "SA\u0007H38\u0003\u0004\u0001\u0007Q\u0014\u001a>A\u0003l&\u0007S\u0018B?>h";
      f[19] = "Sfx\u001d}z^s'}BK\ro*Bc2Ff.B\u0019p\u0007#u\u0012t)Fpm}";
      f[20] = "a\u000f\u001f^\u0012J1J\u0019\u0011pf\u0003pY\u0015MT5\u001d\u0000T\u001eLZ";
      f[21] = "'Q\u0014\u001a\u0013\rw\u0014\u0012Uq!x.RQL\u0013sC\u000b\u0010\u001f\u000b\u001c";
      f[22] = "\u0011\u0012{v\u0007\u000fAW}9e9*Vy{\u0015\u0011V\u0006<}Zs";
      f[23] = "\u000f4NrD#_qH=&\u000fIK\b9\u001b=[&QxH%4";
      f[24] = "X\u0002\u0015'-9\u001f\u0013\u00179VndU[,)7X\u0016\u00140l\u0007X\u0018S*f;\u001bWOoV";
      f[25] = "5\u0007-X&Mt\u0012:\\\u0018\b\nN3_\"\u0012{\u0015#Nbr";
      f[26] = "_@Ep, RU\u001a\u0010\u0018\u0011\u0001I\u0017/2hJ@\u0013/H*\u000b\u0005H\u007f%sJVP\u0010";
      f[27] = "24\u000eui0?!Q\u0015`\u0001l=\\*wx'4X*\r:fq\u0003z`c'\"\u001b\u0015";
      f[28] = "\u0001\u0014v\u0011PVF\u0005t\u000f+\"=N8^\u0014\u0012D\u00051Z\u0014h\u0003Nw^\u0017\u000f\r\u000fs\u0004+";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, oi.class.getClassLoader());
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

      String var6 = g[var4];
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
            var12 = b(1091961047202080L, 0L);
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

      String var6 = g[var4];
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
            var23 = b(1091961047202080L, 0L);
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
            var23 = b(1091961047202080L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 214 && var8 != 212 && var8 != 204 && var8 != 199) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 212) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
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
         throw new RuntimeException("a/oi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
