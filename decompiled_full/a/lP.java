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
import org.jspecify.annotations.Nullable;

public class lP extends Vb {
   private static final t g;
   private final OB k;
   private @Nullable t y;
   private @Nullable f N;
   private @Nullable OB b;
   private @Nullable Le J;
   private @Nullable Le x;
   private boolean Y;
   boolean P;
   private static final long a = odd.lU(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[47];
   private static final String[] h = new String[47];

   lP(OB var1) {
      this.k = var1;
   }

   void H(Object @Nullable [] var1) {
      this.y = (t)var1[0];
   }

   void Y(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      this.Y = (boolean)a<"x">(32586, 5475092155167584297L ^ var2);
   }

   void L(Object @Nullable [] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/f
      // 011: astore 2
      // 012: pop
      // 013: getstatic a/lP.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 129833756047422
      // 01e: lxor
      // 01f: lstore 5
      // 021: dup2
      // 022: ldc2_w 87068154144510
      // 025: lxor
      // 026: dup2
      // 027: bipush 32
      // 029: lushr
      // 02a: l2i
      // 02b: istore 7
      // 02d: dup2
      // 02e: bipush 32
      // 030: lshl
      // 031: bipush 48
      // 033: lushr
      // 034: l2i
      // 035: istore 8
      // 037: dup2
      // 038: bipush 48
      // 03a: lshl
      // 03b: bipush 48
      // 03d: lushr
      // 03e: l2i
      // 03f: istore 9
      // 041: pop2
      // 042: pop2
      // 043: ldc2_w 3962889948830780576
      // 046: lload 3
      // 047: invokedynamic f (JJ)Ljava/lang/String; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: aload 0
      // 04d: sipush 12749
      // 050: ldc2_w 8176375879434955376
      // 053: lload 3
      // 054: lxor
      // 055: invokedynamic x (IJ)I bsm=a/lP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: putfield a/lP.P Z
      // 05d: astore 10
      // 05f: aload 0
      // 060: getfield a/lP.Y Z
      // 063: istore 11
      // 065: aload 10
      // 067: ifnonnull 0d2
      // 06a: aload 0
      // 06b: lconst_1
      // 06c: lload 3
      // 06d: lcmp
      // 06e: ifge 0ad
      // 071: sipush 12749
      // 074: ldc2_w 8176375879434955376
      // 077: lload 3
      // 078: lxor
      // 079: invokedynamic x (IJ)I bsm=a/lP.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: putfield a/lP.Y Z
      // 081: aload 2
      // 082: ifnull 0ac
      // 085: goto 092
      // 088: ldc2_w 3959349415182007092
      // 08b: lload 3
      // 08c: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 2
      // 093: ldc2_w 3963074630696395462
      // 096: lload 3
      // 097: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ifeq 0d3
      // 09f: goto 0ac
      // 0a2: ldc2_w 3959349415182007092
      // 0a5: lload 3
      // 0a6: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: aload 0
      // 0ad: lload 5
      // 0af: bipush 1
      // 0b0: anewarray 96
      // 0b3: dup_x2
      // 0b4: dup_x2
      // 0b5: pop
      // 0b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b9: bipush 0
      // 0ba: swap
      // 0bb: aastore
      // 0bc: ldc2_w 3958810157040832189
      // 0bf: lload 3
      // 0c0: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: goto 0d2
      // 0c8: ldc2_w 3959349415182007092
      // 0cb: lload 3
      // 0cc: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: return
      // 0d3: aload 0
      // 0d4: getfield a/lP.k La/OB;
      // 0d7: ldc2_w 3962081396360464802
      // 0da: lload 3
      // 0db: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: fstore 12
      // 0e2: aload 10
      // 0e4: aload 0
      // 0e5: getfield a/lP.k La/OB;
      // 0e8: ldc2_w 3962560483177398158
      // 0eb: lload 3
      // 0ec: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: fstore 13
      // 0f3: aload 0
      // 0f4: getfield a/lP.J La/Le;
      // 0f7: astore 14
      // 0f9: aload 0
      // 0fa: getfield a/lP.x La/Le;
      // 0fd: astore 15
      // 0ff: ifnonnull 226
      // 102: aload 14
      // 104: ifnull 192
      // 107: goto 114
      // 10a: ldc2_w 3959349415182007092
      // 10d: lload 3
      // 10e: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: aload 15
      // 116: ifnull 192
      // 119: goto 126
      // 11c: ldc2_w 3959349415182007092
      // 11f: lload 3
      // 120: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: aload 0
      // 127: aload 10
      // 129: ifnonnull 1fb
      // 12c: goto 139
      // 12f: ldc2_w 3959349415182007092
      // 132: lload 3
      // 133: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: getfield a/lP.N La/f;
      // 13c: aload 2
      // 13d: if_acmpne 192
      // 140: goto 14d
      // 143: ldc2_w 3959349415182007092
      // 146: lload 3
      // 147: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: aload 0
      // 14e: aload 10
      // 150: ifnonnull 1fb
      // 153: goto 160
      // 156: ldc2_w 3959349415182007092
      // 159: lload 3
      // 15a: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: getfield a/lP.b La/OB;
      // 163: aload 0
      // 164: getfield a/lP.k La/OB;
      // 167: ldc2_w 3962637752407133415
      // 16a: lload 3
      // 16b: invokedynamic t (Ljava/lang/Object;JJ)La/OB; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: if_acmpne 192
      // 173: goto 180
      // 176: ldc2_w 3959349415182007092
      // 179: lload 3
      // 17a: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: iload 11
      // 182: ifeq 227
      // 185: goto 192
      // 188: ldc2_w 3959349415182007092
      // 18b: lload 3
      // 18c: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: aload 0
      // 193: lload 5
      // 195: bipush 1
      // 196: anewarray 96
      // 199: dup_x2
      // 19a: dup_x2
      // 19b: pop
      // 19c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19f: bipush 0
      // 1a0: swap
      // 1a1: aastore
      // 1a2: ldc2_w 3958810157040832189
      // 1a5: lload 3
      // 1a6: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: aload 0
      // 1ac: aload 2
      // 1ad: putfield a/lP.N La/f;
      // 1b0: aload 0
      // 1b1: aload 0
      // 1b2: getfield a/lP.k La/OB;
      // 1b5: ldc2_w 3962637752407133415
      // 1b8: lload 3
      // 1b9: invokedynamic t (Ljava/lang/Object;JJ)La/OB; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: putfield a/lP.b La/OB;
      // 1c1: aload 0
      // 1c2: aload 2
      // 1c3: ldc2_w 3962157327476019952
      // 1c6: lload 3
      // 1c7: invokedynamic t (Ljava/lang/Object;JJ)La/A1; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: fload 12
      // 1ce: ldc2_w 3958903014056513276
      // 1d1: lload 3
      // 1d2: invokedynamic Î (JJ)La/MH; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: aload 2
      // 1d8: ldc2_w 3959260888244902983
      // 1db: lload 3
      // 1dc: invokedynamic t (Ljava/lang/Object;JJ)La/vZ; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: ldc2_w 3962210487188977670
      // 1e4: lload 3
      // 1e5: invokedynamic f (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: putfield a/lP.J La/Le;
      // 1ed: aload 0
      // 1ee: goto 1fb
      // 1f1: ldc2_w 3959349415182007092
      // 1f4: lload 3
      // 1f5: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: athrow
      // 1fb: aload 2
      // 1fc: ldc2_w 3962157327476019952
      // 1ff: lload 3
      // 200: invokedynamic t (Ljava/lang/Object;JJ)La/A1; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: fload 13
      // 207: ldc2_w 3958903014056513276
      // 20a: lload 3
      // 20b: invokedynamic Î (JJ)La/MH; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: aload 2
      // 211: ldc2_w 3959260888244902983
      // 214: lload 3
      // 215: invokedynamic t (Ljava/lang/Object;JJ)La/vZ; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: ldc2_w 3962210487188977670
      // 21d: lload 3
      // 21e: invokedynamic f (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: putfield a/lP.x La/Le;
      // 226: return
      // 227: aload 0
      // 228: aload 10
      // 22a: ifnonnull 251
      // 22d: getfield a/lP.y La/t;
      // 230: ifnonnull 250
      // 233: goto 240
      // 236: ldc2_w 3959349415182007092
      // 239: lload 3
      // 23a: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: athrow
      // 240: getstatic a/lP.g La/t;
      // 243: goto 254
      // 246: ldc2_w 3959349415182007092
      // 249: lload 3
      // 24a: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: athrow
      // 250: aload 0
      // 251: getfield a/lP.y La/t;
      // 254: astore 16
      // 256: aload 14
      // 258: lload 3
      // 259: lconst_1
      // 25a: lcmp
      // 25b: iflt 2e4
      // 25e: fload 12
      // 260: aload 16
      // 262: ldc2_w 3962431468268251036
      // 265: lload 3
      // 266: invokedynamic t (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: aload 15
      // 26d: fload 13
      // 26f: aload 16
      // 271: ldc2_w 3962431468268251036
      // 274: lload 3
      // 275: invokedynamic t (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: aload 0
      // 27b: aload 14
      // 27d: iload 7
      // 27f: iload 8
      // 281: aload 15
      // 283: iload 9
      // 285: i2c
      // 286: bipush 5
      // 287: anewarray 96
      // 28a: dup_x1
      // 28b: swap
      // 28c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 28f: bipush 4
      // 290: swap
      // 291: aastore
      // 292: dup_x1
      // 293: swap
      // 294: bipush 3
      // 295: swap
      // 296: aastore
      // 297: dup_x1
      // 298: swap
      // 299: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 29c: bipush 2
      // 29d: swap
      // 29e: aastore
      // 29f: dup_x1
      // 2a0: swap
      // 2a1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2a4: bipush 1
      // 2a5: swap
      // 2a6: aastore
      // 2a7: dup_x1
      // 2a8: swap
      // 2a9: bipush 0
      // 2aa: swap
      // 2ab: aastore
      // 2ac: ldc2_w 3959562644430992812
      // 2af: lload 3
      // 2b0: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: aload 14
      // 2b7: aload 10
      // 2b9: ifnonnull 2e4
      // 2bc: ldc2_w 3959665744270392464
      // 2bf: lload 3
      // 2c0: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: ifne 2f0
      // 2c8: goto 2d5
      // 2cb: ldc2_w 3959349415182007092
      // 2ce: lload 3
      // 2cf: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: athrow
      // 2d5: aload 15
      // 2d7: goto 2e4
      // 2da: ldc2_w 3959349415182007092
      // 2dd: lload 3
      // 2de: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: athrow
      // 2e4: ldc2_w 3959665744270392464
      // 2e7: lload 3
      // 2e8: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: ifeq 308
      // 2f0: aload 2
      // 2f1: aload 0
      // 2f2: ldc2_w 3963099116264039825
      // 2f5: lload 3
      // 2f6: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: goto 308
      // 2fe: ldc2_w 3959349415182007092
      // 301: lload 3
      // 302: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: athrow
      // 308: return
      // try (60 -> 75): 76 a/Pl
      // try (62 -> 85): 86 a/Pl
      // try (80 -> 104): 105 a/Pl
      // try (129 -> 132): 133 a/Pl
      // try (130 -> 139): 140 a/Pl
      // try (137 -> 147): 148 a/Pl
      // try (144 -> 155): 156 a/Pl
      // try (152 -> 163): 164 a/Pl
      // try (160 -> 175): 176 a/Pl
      // try (168 -> 182): 183 a/Pl
      // try (180 -> 229): 230 a/Pl
      // try (251 -> 256): 257 a/Pl
      // try (254 -> 263): 263 a/Pl
      // try (270 -> 333): 334 a/Pl
      // try (329 -> 339): 340 a/Pl
      // try (344 -> 353): 354 a/Pl
   }

   void i(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 2
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast a/f
      // 01c: astore 3
      // 01d: dup
      // 01e: bipush 3
      // 01f: aaload
      // 020: checkcast java/lang/Long
      // 023: invokevirtual java/lang/Long.longValue ()J
      // 026: lstore 5
      // 028: pop
      // 029: getstatic a/lP.a J
      // 02c: lload 5
      // 02e: lxor
      // 02f: lstore 5
      // 031: lload 5
      // 033: dup2
      // 034: ldc2_w 69752204188378
      // 037: lxor
      // 038: lstore 7
      // 03a: dup2
      // 03b: ldc2_w 6962541806618
      // 03e: lxor
      // 03f: dup2
      // 040: bipush 32
      // 042: lushr
      // 043: l2i
      // 044: istore 9
      // 046: dup2
      // 047: bipush 32
      // 049: lshl
      // 04a: bipush 48
      // 04c: lushr
      // 04d: l2i
      // 04e: istore 10
      // 050: dup2
      // 051: bipush 48
      // 053: lshl
      // 054: bipush 48
      // 056: lushr
      // 057: l2i
      // 058: istore 11
      // 05a: pop2
      // 05b: pop2
      // 05c: ldc2_w -3162852894916170172
      // 05f: lload 5
      // 061: invokedynamic f (JJ)Ljava/lang/String; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: aload 0
      // 067: getfield a/lP.J La/Le;
      // 06a: astore 13
      // 06c: astore 12
      // 06e: aload 0
      // 06f: getfield a/lP.x La/Le;
      // 072: astore 14
      // 074: aload 12
      // 076: ifnonnull 1d1
      // 079: aload 13
      // 07b: lload 5
      // 07d: lconst_1
      // 07e: lcmp
      // 07f: ifle 18f
      // 082: ifnull 126
      // 085: goto 093
      // 088: ldc2_w -3164299674876110384
      // 08b: lload 5
      // 08d: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: aload 14
      // 095: aload 12
      // 097: ifnonnull 1c9
      // 09a: goto 0a8
      // 09d: ldc2_w -3164299674876110384
      // 0a0: lload 5
      // 0a2: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: ifnull 126
      // 0ab: goto 0b9
      // 0ae: ldc2_w -3164299674876110384
      // 0b1: lload 5
      // 0b3: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 0
      // 0ba: aload 12
      // 0bc: ifnonnull 1d2
      // 0bf: goto 0cd
      // 0c2: ldc2_w -3164299674876110384
      // 0c5: lload 5
      // 0c7: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: getfield a/lP.N La/f;
      // 0d0: lconst_1
      // 0d1: lload 5
      // 0d3: lcmp
      // 0d4: ifgt 192
      // 0d7: aload 3
      // 0d8: if_acmpne 126
      // 0db: goto 0e9
      // 0de: ldc2_w -3164299674876110384
      // 0e1: lload 5
      // 0e3: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: aload 0
      // 0ea: lload 5
      // 0ec: lconst_0
      // 0ed: lcmp
      // 0ee: ifle 1d8
      // 0f1: aload 12
      // 0f3: ifnonnull 1d8
      // 0f6: goto 104
      // 0f9: ldc2_w -3164299674876110384
      // 0fc: lload 5
      // 0fe: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: getfield a/lP.b La/OB;
      // 107: aload 0
      // 108: getfield a/lP.k La/OB;
      // 10b: ldc2_w -3163119652939928061
      // 10e: lload 5
      // 110: invokedynamic t (Ljava/lang/Object;JJ)La/OB; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: if_acmpeq 1d7
      // 118: goto 126
      // 11b: ldc2_w -3164299674876110384
      // 11e: lload 5
      // 120: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: aload 0
      // 127: lload 7
      // 129: bipush 1
      // 12a: anewarray 96
      // 12d: dup_x2
      // 12e: dup_x2
      // 12f: pop
      // 130: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 133: bipush 0
      // 134: swap
      // 135: aastore
      // 136: ldc2_w -3164678440425984935
      // 139: lload 5
      // 13b: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: aload 0
      // 141: aload 3
      // 142: putfield a/lP.N La/f;
      // 145: aload 0
      // 146: aload 0
      // 147: getfield a/lP.k La/OB;
      // 14a: ldc2_w -3163119652939928061
      // 14d: lload 5
      // 14f: invokedynamic t (Ljava/lang/Object;JJ)La/OB; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: putfield a/lP.b La/OB;
      // 157: aload 3
      // 158: ldc2_w -3163743013128523756
      // 15b: lload 5
      // 15d: invokedynamic t (Ljava/lang/Object;JJ)La/A1; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: aload 0
      // 163: getfield a/lP.k La/OB;
      // 166: ldc2_w -3163658425245815994
      // 169: lload 5
      // 16b: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: ldc2_w -3164746077190673384
      // 173: lload 5
      // 175: invokedynamic Î (JJ)La/MH; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: aload 3
      // 17b: ldc2_w -3164245308219736413
      // 17e: lload 5
      // 180: invokedynamic t (Ljava/lang/Object;JJ)La/vZ; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ldc2_w -3163549940160193822
      // 188: lload 5
      // 18a: invokedynamic f (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: astore 13
      // 191: aload 3
      // 192: ldc2_w -3163743013128523756
      // 195: lload 5
      // 197: invokedynamic t (Ljava/lang/Object;JJ)La/A1; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: aload 0
      // 19d: getfield a/lP.k La/OB;
      // 1a0: ldc2_w -3163322823599252118
      // 1a3: lload 5
      // 1a5: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ldc2_w -3164746077190673384
      // 1ad: lload 5
      // 1af: invokedynamic Î (JJ)La/MH; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: aload 3
      // 1b5: ldc2_w -3164245308219736413
      // 1b8: lload 5
      // 1ba: invokedynamic t (Ljava/lang/Object;JJ)La/vZ; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: ldc2_w -3163549940160193822
      // 1c2: lload 5
      // 1c4: invokedynamic f (Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;JJ)La/Le; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: astore 14
      // 1cb: aload 0
      // 1cc: aload 13
      // 1ce: putfield a/lP.J La/Le;
      // 1d1: aload 0
      // 1d2: aload 14
      // 1d4: putfield a/lP.x La/Le;
      // 1d7: aload 0
      // 1d8: aload 12
      // 1da: ifnonnull 203
      // 1dd: getfield a/lP.y La/t;
      // 1e0: ifnonnull 202
      // 1e3: goto 1f1
      // 1e6: ldc2_w -3164299674876110384
      // 1e9: lload 5
      // 1eb: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: athrow
      // 1f1: getstatic a/lP.g La/t;
      // 1f4: goto 206
      // 1f7: ldc2_w -3164299674876110384
      // 1fa: lload 5
      // 1fc: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: athrow
      // 202: aload 0
      // 203: getfield a/lP.y La/t;
      // 206: astore 15
      // 208: aload 13
      // 20a: aload 0
      // 20b: getfield a/lP.k La/OB;
      // 20e: ldc2_w -3163658425245815994
      // 211: lload 5
      // 213: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: fload 2
      // 219: fadd
      // 21a: ldc2_w -3162927723277740755
      // 21d: lload 5
      // 21f: invokedynamic t (Ljava/lang/Object;FJJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: lload 5
      // 226: aload 14
      // 228: aload 0
      // 229: getfield a/lP.k La/OB;
      // 22c: ldc2_w -3163322823599252118
      // 22f: lload 5
      // 231: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: fload 4
      // 238: fadd
      // 239: ldc2_w -3162927723277740755
      // 23c: lload 5
      // 23e: invokedynamic t (Ljava/lang/Object;FJJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: lconst_1
      // 244: aload 13
      // 246: aload 0
      // 247: getfield a/lP.k La/OB;
      // 24a: ldc2_w -3163658425245815994
      // 24d: lload 5
      // 24f: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: aload 15
      // 256: ldc2_w -3163449949802756744
      // 259: lload 5
      // 25b: invokedynamic t (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: lcmp
      // 261: aload 14
      // 263: aload 0
      // 264: getfield a/lP.k La/OB;
      // 267: ldc2_w -3163322823599252118
      // 26a: lload 5
      // 26c: invokedynamic t (Ljava/lang/Object;JJ)F bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: aload 15
      // 273: ldc2_w -3163449949802756744
      // 276: lload 5
      // 278: invokedynamic t (Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: ifle 2e1
      // 280: aload 0
      // 281: aload 13
      // 283: iload 9
      // 285: iload 10
      // 287: aload 14
      // 289: iload 11
      // 28b: i2c
      // 28c: bipush 5
      // 28d: anewarray 96
      // 290: dup_x1
      // 291: swap
      // 292: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 295: bipush 4
      // 296: swap
      // 297: aastore
      // 298: dup_x1
      // 299: swap
      // 29a: bipush 3
      // 29b: swap
      // 29c: aastore
      // 29d: dup_x1
      // 29e: swap
      // 29f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2a2: bipush 2
      // 2a3: swap
      // 2a4: aastore
      // 2a5: dup_x1
      // 2a6: swap
      // 2a7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2aa: bipush 1
      // 2ab: swap
      // 2ac: aastore
      // 2ad: dup_x1
      // 2ae: swap
      // 2af: bipush 0
      // 2b0: swap
      // 2b1: aastore
      // 2b2: ldc2_w -3163927884682897592
      // 2b5: lload 5
      // 2b7: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: aload 3
      // 2bd: aload 0
      // 2be: ldc2_w -3162783941406505099
      // 2c1: lload 5
      // 2c3: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: ldc2_w -3164152633436237456
      // 2cb: lload 5
      // 2cd: invokedynamic f (JJ)Z bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: ifne 2ef
      // 2d5: ldc "jGPpxb"
      // 2d7: ldc2_w -3164062112505475962
      // 2da: lload 5
      // 2dc: invokedynamic f (Ljava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: goto 2ef
      // 2e4: ldc2_w -3164299674876110384
      // 2e7: lload 5
      // 2e9: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ee: athrow
      // 2ef: return
      // try (68 -> 76): 77 a/Pl
      // try (70 -> 84): 85 a/Pl
      // try (81 -> 90): 91 a/Pl
      // try (89 -> 98): 99 a/Pl
      // try (95 -> 110): 111 a/Pl
      // try (103 -> 122): 123 a/Pl
      // try (115 -> 134): 135 a/Pl
      // try (210 -> 214): 215 a/Pl
      // try (212 -> 221): 221 a/Pl
      // try (228 -> 327): 328 a/Pl
   }

   void X(Object[] param1) {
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
      // 0c: getstatic a/lP.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: aload 1
      // 13: bipush 0
      // 14: aaload
      // 15: checkcast a/cJ
      // 18: ldc2_w 7899484470050788423
      // 1b: lload 2
      // 1c: invokedynamic t (Ljava/lang/Object;JJ)La/f; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: astore 5
      // 23: aload 5
      // 25: ifnull 55
      // 28: aload 0
      // 29: getfield a/lP.J La/Le;
      // 2c: ifnull 55
      // 2f: goto 3c
      // 32: ldc2_w 7903316560652968040
      // 35: lload 2
      // 36: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 5
      // 3e: aload 0
      // 3f: ldc2_w 7900323643579268813
      // 42: lload 2
      // 43: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: goto 55
      // 4b: ldc2_w 7903316560652968040
      // 4e: lload 2
      // 4f: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: return
      // try (20 -> 25): 26 a/Pl
      // try (22 -> 35): 36 a/Pl
   }

   void N(Object[] param1) {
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
      // 0c: getstatic a/lP.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 2190529569654596665
      // 15: lload 2
      // 16: invokedynamic f (JJ)Ljava/lang/String; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/lP.J La/Le;
      // 1f: astore 5
      // 21: astore 4
      // 23: aload 0
      // 24: getfield a/lP.x La/Le;
      // 27: astore 6
      // 29: aload 4
      // 2b: ifnonnull b3
      // 2e: aload 5
      // 30: ifnull 87
      // 33: goto 40
      // 36: ldc2_w 2191915122943120301
      // 39: lload 2
      // 3a: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: aload 6
      // 42: aload 4
      // 44: ifnonnull 7e
      // 47: goto 54
      // 4a: ldc2_w 2191915122943120301
      // 4d: lload 2
      // 4e: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: ifnull 87
      // 57: goto 64
      // 5a: ldc2_w 2191915122943120301
      // 5d: lload 2
      // 5e: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 5
      // 66: ldc2_w 2190132119133225663
      // 69: lload 2
      // 6a: invokedynamic t (Ljava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: aload 6
      // 71: goto 7e
      // 74: ldc2_w 2191915122943120301
      // 77: lload 2
      // 78: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: ldc2_w 2190132119133225663
      // 81: lload 2
      // 82: invokedynamic t (Ljava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: aload 0
      // 88: aconst_null
      // 89: putfield a/lP.J La/Le;
      // 8c: aload 0
      // 8d: aconst_null
      // 8e: putfield a/lP.x La/Le;
      // 91: aload 0
      // 92: aconst_null
      // 93: putfield a/lP.N La/f;
      // 96: aload 0
      // 97: aconst_null
      // 98: putfield a/lP.b La/OB;
      // 9b: aload 0
      // 9c: getfield a/lP.k La/OB;
      // 9f: ldc2_w 2191744402089358674
      // a2: lload 2
      // a3: invokedynamic t (Ljava/lang/Object;JJ)La/Pk; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: fconst_0
      // a9: fconst_0
      // aa: ldc2_w 2189997873502253445
      // ad: lload 2
      // ae: invokedynamic t (Ljava/lang/Object;FFJJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: return
      // try (22 -> 26): 27 a/Pl
      // try (24 -> 34): 35 a/Pl
      // try (31 -> 40): 41 a/Pl
      // try (39 -> 50): 51 a/Pl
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
      // 000: getstatic a/lP.a J
      // 003: ldc2_w 105449640875094
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 34156312382010
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 42012402472186
      // 013: lxor
      // 014: dup2
      // 015: bipush 32
      // 017: lushr
      // 018: l2i
      // 019: istore 5
      // 01b: dup2
      // 01c: bipush 32
      // 01e: lshl
      // 01f: bipush 48
      // 021: lushr
      // 022: l2i
      // 023: istore 6
      // 025: dup2
      // 026: bipush 48
      // 028: lshl
      // 029: bipush 48
      // 02b: lushr
      // 02c: l2i
      // 02d: istore 7
      // 02f: pop2
      // 030: pop2
      // 031: ldc2_w 4970683627436457636
      // 034: lload 1
      // 035: invokedynamic f (JJ)Ljava/lang/String; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: astore 8
      // 03c: aload 0
      // 03d: aload 8
      // 03f: ifnonnull 083
      // 042: getfield a/lP.k La/OB;
      // 045: ldc2_w 4970287603659038363
      // 048: lload 1
      // 049: invokedynamic t (Ljava/lang/Object;JJ)La/cJ; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ifnonnull 082
      // 051: goto 05e
      // 054: ldc2_w 4969166201757862192
      // 057: lload 1
      // 058: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: aload 0
      // 05f: lload 3
      // 060: bipush 1
      // 061: anewarray 96
      // 064: dup_x2
      // 065: dup_x2
      // 066: pop
      // 067: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06a: bipush 0
      // 06b: swap
      // 06c: aastore
      // 06d: ldc2_w 4968857805488782521
      // 070: lload 1
      // 071: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: bipush 0
      // 077: ireturn
      // 078: ldc2_w 4969166201757862192
      // 07b: lload 1
      // 07c: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 0
      // 083: getfield a/lP.J La/Le;
      // 086: astore 9
      // 088: aload 0
      // 089: getfield a/lP.x La/Le;
      // 08c: astore 10
      // 08e: aload 9
      // 090: aload 8
      // 092: ifnonnull 0a7
      // 095: ifnull 0bc
      // 098: goto 0a5
      // 09b: ldc2_w 4969166201757862192
      // 09e: lload 1
      // 09f: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: aload 10
      // 0a7: aload 8
      // 0a9: ifnonnull 105
      // 0ac: ifnonnull 0c8
      // 0af: goto 0bc
      // 0b2: ldc2_w 4969166201757862192
      // 0b5: lload 1
      // 0b6: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: bipush 0
      // 0bd: ireturn
      // 0be: ldc2_w 4969166201757862192
      // 0c1: lload 1
      // 0c2: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: aload 9
      // 0cb: iload 5
      // 0cd: iload 6
      // 0cf: aload 10
      // 0d1: iload 7
      // 0d3: i2c
      // 0d4: bipush 5
      // 0d5: anewarray 96
      // 0d8: dup_x1
      // 0d9: swap
      // 0da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0dd: bipush 4
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x1
      // 0e1: swap
      // 0e2: bipush 3
      // 0e3: swap
      // 0e4: aastore
      // 0e5: dup_x1
      // 0e6: swap
      // 0e7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ea: bipush 2
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f2: bipush 1
      // 0f3: swap
      // 0f4: aastore
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: ldc2_w 4969537724034992040
      // 0fd: lload 1
      // 0fe: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: aload 9
      // 105: ldc2_w 4969693627282460308
      // 108: lload 1
      // 109: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: aload 8
      // 110: ifnonnull 151
      // 113: ifne 150
      // 116: goto 123
      // 119: ldc2_w 4969166201757862192
      // 11c: lload 1
      // 11d: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: athrow
      // 123: aload 10
      // 125: ldc2_w 4969693627282460308
      // 128: lload 1
      // 129: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: aload 8
      // 130: ifnonnull 151
      // 133: goto 140
      // 136: ldc2_w 4969166201757862192
      // 139: lload 1
      // 13a: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: ifeq 154
      // 143: goto 150
      // 146: ldc2_w 4969166201757862192
      // 149: lload 1
      // 14a: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/lP.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: bipush 1
      // 151: goto 155
      // 154: bipush 0
      // 155: ireturn
      // try (37 -> 45): 46 a/Pl
      // try (40 -> 66): 66 a/Pl
      // try (76 -> 80): 81 a/Pl
      // try (86 -> 89): 90 a/Pl
      // try (88 -> 96): 96 a/Pl
      // try (141 -> 147): 148 a/Pl
      // try (146 -> 158): 159 a/Pl
      // try (152 -> 164): 165 a/Pl
   }

   private void D(Object[] var1) {
      int var4 = (Integer)var1[2];
      int var6 = (Integer)var1[4];
      int var2 = (Integer)var1[1];
      long var7 = ((long)var2 << 32 | (long)var4 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ a;
      c<"t">(
         c<"t">(this.k, -9175351078165533806L, var7),
         c<"t">((Le)var1[0], -9176117559380088948L, var7) - c<"t">(this.k, -9176843672640585733L, var7),
         c<"t">((Le)var1[3], -9176117559380088948L, var7) - c<"t">(this.k, -9177000655439443497L, var7),
         -9177115225781375163L,
         var7
      );
   }

   static {
      long var11 = a ^ 30643176044406L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "Ö\u0081µP¸\u0082°e'À×\u00052J0\u001a";
      int var5 = "Ö\u0081µP¸\u0082°e'À×\u00052J0\u001a".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      c = var6;
      d = new ConcurrentHashMap();
      g = c<"Î">(-1740822105273172083L, var11);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27976;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/lP", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/lP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 30;
         case 1 -> 32;
         case 2 -> 41;
         case 3 -> 6;
         case 4 -> 13;
         case 5 -> 58;
         case 6 -> 9;
         case 7 -> 54;
         case 8 -> 14;
         case 9 -> 4;
         case 10 -> 10;
         case 11 -> 28;
         case 12 -> 8;
         case 13 -> 60;
         case 14 -> 52;
         case 15 -> 27;
         case 16 -> 51;
         case 17 -> 48;
         case 18 -> 29;
         case 19 -> 7;
         case 20 -> 26;
         case 21 -> 46;
         case 22 -> 45;
         case 23 -> 3;
         case 24 -> 25;
         case 25 -> 40;
         case 26 -> 24;
         case 27 -> 31;
         case 28 -> 42;
         case 29 -> 61;
         case 30 -> 43;
         case 31 -> 21;
         case 32 -> 57;
         case 33 -> 56;
         case 34 -> 53;
         case 35 -> 0;
         case 36 -> 16;
         case 37 -> 23;
         case 38 -> 36;
         case 39 -> 34;
         case 40 -> 5;
         case 41 -> 15;
         case 42 -> 44;
         case 43 -> 62;
         case 44 -> 47;
         case 45 -> 39;
         case 46 -> 18;
         case 47 -> 50;
         case 48 -> 63;
         case 49 -> 35;
         case 50 -> 22;
         case 51 -> 1;
         case 52 -> 33;
         case 53 -> 38;
         case 54 -> 59;
         case 55 -> 17;
         case 56 -> 12;
         case 57 -> 2;
         case 58 -> 49;
         case 59 -> 37;
         case 60 -> 55;
         case 61 -> 20;
         case 62 -> 11;
         default -> 19;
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

   private static void b() {
      f[0] = "Dx,\r";
      f[1] = "u\u007fvv\u00042\u0000_}y\u0015}aQvr\u0011'\u0015";
      f[2] = void.class;
      h[2] = "java/lang/Void";
      f[3] = "L;\u001e;c>9\u001b\u00154rqX\u0015\u001e?v+,";
      f[4] = "UL\u000b\u0010";
      f[5] = boolean.class;
      h[5] = "java/lang/Boolean";
      f[6] = "\u0012[)5";
      f[7] = "T4xE";
      f[8] = "\u001bEO\"|\"\u0010J^m\u0001:\u0003MW$";
      f[9] = "_O0G";
      f[10] = "\u001c\u000e~\u0000";
      f[11] = "\u0015:'T";
      f[12] = float.class;
      h[12] = "java/lang/Float";
      f[13] = "<ro";
      f[14] = "G\\';";
      f[15] = "\u0005tE/)";
      f[16] = "N\u000f@8";
      f[17] = "E\"C=";
      f[18] = "\"5DM";
      f[19] = "tkr\u0003";
      f[20] = "f2\r";
      f[21] = "\u001c\u0002\u0015X\f<\u0017\r\u0004\u0017m2\u001c\u0006\u0000M";
      f[22] = "J[)<#H\u0002NxG\u00179@\u001b9~0GGLywQ\u0000\u0014\u00108#0DK\u0014%G";
      f[23] = "@\bE25JIWD1R<*\u0000K!-\u001c\u001b\t\u0014 .";
      f[24] = "\u001f\u0000:Y\u00022W\u0015k\"<C\u0015@*\u001b\u0011=\u0012\u0017j\u0012pzAK+F\u0011>\u001eO6\"";
      f[25] = "|9\u000f#~\fg'\\%\u0000f\u0015.\u001f$iB%5\u0001wo";
      f[26] = "cAm&\u0007q'\u0013;#z\bX\u0015-<D9\"U4:\u000bK";
      f[27] = "aUJp/U&ZMxBY_\u0005\u0013os@dZ\u0016;+:";
      f[28] = "|\u00105<9D<F(*G`MDc`x\u001e.Qa>x$";
      f[29] = "[\u001c\u001ci|U\u0013\tM\u0012g$W\u0001\u0015l>XP\u001f\u0012\"\u000e\u0018\u0007\u000e\b\"r\u001f\u0019\tF\u0012";
      f[30] = "S\u0013KVG=\u001e\u000fDP*ro_O\u0014Ie\u0016\u0003K\u0004I\u0000V\f\u0017\u0016Na\u0012S\u0013\u000b*";
      f[31] = "m1'/=Ant6;[k\u00014*'eP{t3!*\"";
      f[32] = "lB{01~3G/hK\u0003\\Oekwy'\u0005 m7El\u0004t=w>&Ar}K|2Eee*8mAx\u0001";
      f[33] = "\u0006\u001c\u001at\r\rBNLqpL=C]eL\u000bF\t\u0018c\f7PHIs\u0000\\M\u0018\u00187p\u000eSI]k\u0011J\fM@\u000f";
      f[34] = "0\b=\u0013x\u0015tZk\u0016\u0005u\u000b^oR~Kj\u001a0Vc/";
      f[35] = "q@ZR\n?6O]Zg9O\u0010EB[l4Z\u0000D\u001bP";
      f[36] = "aY6-'|&V1%Jq_\t)=v/$Cl;6\u0013";
      f[37] = "?`Vqk2\u007f6Kg\u0015*\u000e2Ggxlra\bs$R";
      f[38] = "4F\r=\u001d\fp\u0014[8`j\u000fCO7\r\bs\u0010\u0000#Q6?R[z\\Mu\u0017]:`\\mEN!QU2DMF\f\u000f4\u0016\u000b%\u0019\rj\u00161}\u000f\ntT\u000b9]\\q)";
      f[39] = "FQ\u0017^\u000bn\u001aJ\u0013\nj0x\u0012I]\r+\u0018R\u001f@\u001bU";
      f[40] = "F\u0018\u001cC\u0002}\u000b\u0004\u0013Eo'zT\u0018\u0001\f%\u0003\b\u001c\u0011\f@";
      f[41] = "MZ\u001d\r\n\u000b\t\bK\bwpv\u0005Z\u001cK\r\rO\u001f\u001a\u000b1O[\u001b\r\u0013P\u000b\u0004\u001f\u0010w";
      f[42] = "UeB0`I\u00153_&\u001eddfQ6 [\u001e&H0o)";
      f[43] = "<F\r`s+|\u0010\u0010v\r\u0005\rO\u001d<w26\u0004Xy0K4\u0010X|i*pO\\a\r";
      f[44] = "{#\u0007\u0006\u000bk<,\u0000\u000ef]E}\u0003\u0018\u001ci*:\f\u001f\u0014\u0004";
      f[45] = "|#{QlX;,|Y\u0001pB}mMmVy!vI97";
      f[46] = "[\u0007\u001e\"_N\u001fUH'\"8`XY3\u001eH\u001b\u0012\u001c5^t";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, lP.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(1536679238021005L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1536679238021005L, 0L);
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
            var23 = f(1536679238021005L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 219 && var8 != 'M' && var8 != 206 && var8 != 200) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 219) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'M') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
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
         throw new RuntimeException("a/lP" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
