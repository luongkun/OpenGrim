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

public class TK {
   static final float I = 1.0E-5F;
   private final float[] q;
   private boolean P;
   private double T;
   private double H;
   private double t;
   private boolean Q;
   private float h;
   private float N;
   private float y;
   private static final long a = odd.vZ(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[19];
   private static final String[] f = new String[19];

   public TK() {
      long var1 = a ^ 79586690685651L;
      super();
      this.q = new float[a<"n">(6093, 8860020361485418557L ^ var1)];
   }

   public void f(double param1, double param3, double param5, float[] param7, boolean param8, float param9, float param10, float param11) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/TK.a J
      // 003: ldc2_w 4220543323071
      // 006: lxor
      // 007: lstore 12
      // 009: ldc2_w 218936854671885708
      // 00c: lload 12
      // 00e: invokedynamic Õ (JJ)I bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 14
      // 015: aload 7
      // 017: iload 14
      // 019: ifne 054
      // 01c: aconst_null
      // 01d: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 020: pop
      // 021: aload 7
      // 023: arraylength
      // 024: aload 0
      // 025: getfield a/TK.q [F
      // 028: arraylength
      // 029: if_icmpeq 052
      // 02c: goto 03a
      // 02f: ldc2_w 220444019759939173
      // 032: lload 12
      // 034: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: new java/lang/IllegalArgumentException
      // 03d: dup
      // 03e: aload 7
      // 040: arraylength
      // 041: pop
      // 042: aconst_null
      // 043: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 046: athrow
      // 047: ldc2_w 220444019759939173
      // 04a: lload 12
      // 04c: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: aload 7
      // 054: astore 15
      // 056: aload 15
      // 058: arraylength
      // 059: istore 16
      // 05b: bipush 0
      // 05c: istore 17
      // 05e: iload 17
      // 060: iload 16
      // 062: if_icmpge 0e0
      // 065: aload 15
      // 067: iload 17
      // 069: faload
      // 06a: fstore 18
      // 06c: iload 14
      // 06e: ifne 0b4
      // 071: fload 18
      // 073: invokestatic java/lang/Float.isFinite (F)Z
      // 076: iload 14
      // 078: ifne 0e4
      // 07b: goto 089
      // 07e: ldc2_w 220444019759939173
      // 081: lload 12
      // 083: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: ifne 0b1
      // 08c: goto 09a
      // 08f: ldc2_w 220444019759939173
      // 092: lload 12
      // 094: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: new java/lang/IllegalArgumentException
      // 09d: dup
      // 09e: fload 18
      // 0a0: pop
      // 0a1: aconst_null
      // 0a2: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 0a5: athrow
      // 0a6: ldc2_w 220444019759939173
      // 0a9: lload 12
      // 0ab: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: iinc 17 1
      // 0b4: iload 14
      // 0b6: ifeq 05e
      // 0b9: ldc2_w 220589833746919972
      // 0bc: lload 12
      // 0be: invokedynamic Õ (JJ)Z bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ifeq 0d5
      // 0c6: bipush 0
      // 0c7: goto 0d6
      // 0ca: ldc2_w 220444019759939173
      // 0cd: lload 12
      // 0cf: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: bipush 1
      // 0d6: ldc2_w 218541079050272695
      // 0d9: lload 12
      // 0db: invokedynamic Õ (ZJJ)V bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: dload 1
      // 0e1: invokestatic java/lang/Double.isFinite (D)Z
      // 0e4: dup
      // 0e5: istore 19
      // 0e7: iload 14
      // 0e9: ifne 134
      // 0ec: ifeq 115
      // 0ef: goto 0fd
      // 0f2: ldc2_w 220444019759939173
      // 0f5: lload 12
      // 0f7: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: iload 19
      // 0ff: sipush 8062
      // 102: ldc2_w 4307457988471888381
      // 105: lload 12
      // 107: lxor
      // 108: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ixor
      // 10e: istore 20
      // 110: iload 14
      // 112: ifeq 346
      // 115: iload 19
      // 117: sipush 12656
      // 11a: ldc2_w 1439714519830804453
      // 11d: lload 12
      // 11f: lxor
      // 120: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ixor
      // 126: goto 134
      // 129: ldc2_w 220444019759939173
      // 12c: lload 12
      // 12e: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: istore 20
      // 136: iload 14
      // 138: ifeq 346
      // 13b: dload 3
      // 13c: iload 14
      // 13e: ifne 173
      // 141: goto 14f
      // 144: ldc2_w 220444019759939173
      // 147: lload 12
      // 149: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: athrow
      // 14f: invokestatic java/lang/Double.isFinite (D)Z
      // 152: ifeq 18c
      // 155: goto 163
      // 158: ldc2_w 220444019759939173
      // 15b: lload 12
      // 15d: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: dload 5
      // 165: goto 173
      // 168: ldc2_w 220444019759939173
      // 16b: lload 12
      // 16d: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: invokestatic java/lang/Double.isFinite (D)Z
      // 176: iload 14
      // 178: ifne 1be
      // 17b: ifne 1a7
      // 17e: goto 18c
      // 181: ldc2_w 220444019759939173
      // 184: lload 12
      // 186: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: new java/lang/IllegalArgumentException
      // 18f: dup
      // 190: dload 1
      // 191: dload 3
      // 192: dload 5
      // 194: pop2
      // 195: pop2
      // 196: pop2
      // 197: aconst_null
      // 198: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 19b: athrow
      // 19c: ldc2_w 220444019759939173
      // 19f: lload 12
      // 1a1: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: athrow
      // 1a7: fload 9
      // 1a9: iload 14
      // 1ab: ifne 1c3
      // 1ae: fconst_0
      // 1af: fcmpl
      // 1b0: goto 1be
      // 1b3: ldc2_w 220444019759939173
      // 1b6: lload 12
      // 1b8: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: athrow
      // 1be: iflt 260
      // 1c1: fload 9
      // 1c3: ldc Infinity
      // 1c5: iload 14
      // 1c7: ifne 1ed
      // 1ca: fcmpg
      // 1cb: ifge 260
      // 1ce: goto 1dc
      // 1d1: ldc2_w 220444019759939173
      // 1d4: lload 12
      // 1d6: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: athrow
      // 1dc: fload 10
      // 1de: fconst_0
      // 1df: goto 1ed
      // 1e2: ldc2_w 220444019759939173
      // 1e5: lload 12
      // 1e7: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: athrow
      // 1ed: fcmpl
      // 1ee: iload 14
      // 1f0: ifne 230
      // 1f3: dup
      // 1f4: istore 19
      // 1f6: iflt 211
      // 1f9: iload 19
      // 1fb: sipush 4624
      // 1fe: ldc2_w 8674725285182772374
      // 201: lload 12
      // 203: lxor
      // 204: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: ixor
      // 20a: istore 20
      // 20c: iload 14
      // 20e: ifeq 346
      // 211: iload 19
      // 213: sipush 21169
      // 216: ldc2_w 4613859326411527222
      // 219: lload 12
      // 21b: lxor
      // 21c: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: ixor
      // 222: goto 230
      // 225: ldc2_w 220444019759939173
      // 228: lload 12
      // 22a: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: athrow
      // 230: istore 20
      // 232: iload 14
      // 234: ifeq 346
      // 237: fload 10
      // 239: ldc Infinity
      // 23b: iload 14
      // 23d: ifne 290
      // 240: goto 24e
      // 243: ldc2_w 220444019759939173
      // 246: lload 12
      // 248: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: athrow
      // 24e: fcmpg
      // 24f: iflt 27a
      // 252: goto 260
      // 255: ldc2_w 220444019759939173
      // 258: lload 12
      // 25a: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: athrow
      // 260: new java/lang/IllegalArgumentException
      // 263: dup
      // 264: fload 9
      // 266: fload 10
      // 268: pop
      // 269: pop
      // 26a: aconst_null
      // 26b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 26e: athrow
      // 26f: ldc2_w 220444019759939173
      // 272: lload 12
      // 274: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: athrow
      // 27a: fload 11
      // 27c: iload 14
      // 27e: ifne 2a4
      // 281: fconst_0
      // 282: goto 290
      // 285: ldc2_w 220444019759939173
      // 288: lload 12
      // 28a: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: athrow
      // 290: fcmpl
      // 291: iflt 2ef
      // 294: fload 11
      // 296: goto 2a4
      // 299: ldc2_w 220444019759939173
      // 29c: lload 12
      // 29e: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: athrow
      // 2a4: fconst_1
      // 2a5: fcmpg
      // 2a6: dup
      // 2a7: iload 14
      // 2a9: ifne 2e7
      // 2ac: istore 19
      // 2ae: ifle 2c9
      // 2b1: iload 19
      // 2b3: sipush 30642
      // 2b6: ldc2_w 4136607159932875053
      // 2b9: lload 12
      // 2bb: lxor
      // 2bc: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: ixor
      // 2c2: istore 20
      // 2c4: iload 14
      // 2c6: ifeq 346
      // 2c9: iload 19
      // 2cb: sipush 25615
      // 2ce: ldc2_w 7953671868047352476
      // 2d1: lload 12
      // 2d3: lxor
      // 2d4: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: goto 2e7
      // 2dc: ldc2_w 220444019759939173
      // 2df: lload 12
      // 2e1: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: athrow
      // 2e7: ixor
      // 2e8: istore 20
      // 2ea: iload 14
      // 2ec: ifeq 346
      // 2ef: new java/lang/IllegalArgumentException
      // 2f2: dup
      // 2f3: fload 11
      // 2f5: pop
      // 2f6: aconst_null
      // 2f7: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 2fa: athrow
      // 2fb: aload 7
      // 2fd: bipush 0
      // 2fe: aload 0
      // 2ff: getfield a/TK.q [F
      // 302: bipush 0
      // 303: aload 0
      // 304: getfield a/TK.q [F
      // 307: arraylength
      // 308: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 30b: aload 0
      // 30c: dload 1
      // 30d: putfield a/TK.T D
      // 310: aload 0
      // 311: dload 3
      // 312: putfield a/TK.H D
      // 315: aload 0
      // 316: dload 5
      // 318: putfield a/TK.t D
      // 31b: aload 0
      // 31c: iload 8
      // 31e: putfield a/TK.Q Z
      // 321: aload 0
      // 322: fload 9
      // 324: putfield a/TK.h F
      // 327: aload 0
      // 328: fload 10
      // 32a: putfield a/TK.N F
      // 32d: aload 0
      // 32e: fload 11
      // 330: putfield a/TK.y F
      // 333: aload 0
      // 334: sipush 30444
      // 337: ldc2_w 5655777580899102828
      // 33a: lload 12
      // 33c: lxor
      // 33d: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 342: putfield a/TK.P Z
      // 345: return
      // 346: iload 20
      // 348: iload 19
      // 34a: ixor
      // 34b: sipush 12656
      // 34e: ldc2_w 1439714519830804453
      // 351: lload 12
      // 353: lxor
      // 354: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: ixor
      // 35a: tableswitch 38 0 5 -462 -250 -291 -95 -107 -543
      // 380: aconst_null
      // 381: athrow
      // try (8 -> 20): 21 java/lang/IllegalArgumentException
      // try (11 -> 33): 33 java/lang/IllegalArgumentException
      // try (51 -> 57): 58 java/lang/IllegalArgumentException
      // try (53 -> 63): 64 java/lang/IllegalArgumentException
      // try (62 -> 75): 75 java/lang/IllegalArgumentException
      // try (82 -> 88): 88 java/lang/IllegalArgumentException
      // try (100 -> 103): 104 java/lang/IllegalArgumentException
      // try (116 -> 125): 126 java/lang/IllegalArgumentException
      // try (131 -> 136): 137 java/lang/IllegalArgumentException
      // try (133 -> 143): 144 java/lang/IllegalArgumentException
      // try (141 -> 149): 150 java/lang/IllegalArgumentException
      // try (154 -> 158): 159 java/lang/IllegalArgumentException
      // try (157 -> 174): 174 java/lang/IllegalArgumentException
      // try (178 -> 183): 184 java/lang/IllegalArgumentException
      // try (190 -> 195): 196 java/lang/IllegalArgumentException
      // try (193 -> 202): 203 java/lang/IllegalArgumentException
      // try (221 -> 230): 231 java/lang/IllegalArgumentException
      // try (236 -> 242): 243 java/lang/IllegalArgumentException
      // try (238 -> 249): 250 java/lang/IllegalArgumentException
      // try (247 -> 263): 263 java/lang/IllegalArgumentException
      // try (267 -> 271): 272 java/lang/IllegalArgumentException
      // try (276 -> 279): 280 java/lang/IllegalArgumentException
      // try (299 -> 307): 308 java/lang/IllegalArgumentException
   }

   public void k() {
      long var1 = a ^ 11557893476699L;
      this.P = (boolean)a<"n">(25064, 5055128176215801245L ^ var1);
   }

   public boolean T() {
      return this.P;
   }

   public float l() {
      return this.h;
   }

   public float r() {
      return this.N;
   }

   public float i() {
      return this.y;
   }

   public double O(double param1, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/TK.a J
      // 03: ldc2_w 87747350834895
      // 06: lxor
      // 07: lstore 7
      // 09: dload 1
      // 0a: aload 0
      // 0b: getfield a/TK.T D
      // 0e: dsub
      // 0f: dstore 10
      // 11: dload 3
      // 12: aload 0
      // 13: getfield a/TK.H D
      // 16: dsub
      // 17: dstore 12
      // 19: ldc2_w 7384106718783135996
      // 1c: lload 7
      // 1e: invokedynamic Õ (JJ)I bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: dload 5
      // 25: aload 0
      // 26: getfield a/TK.t D
      // 29: dsub
      // 2a: dstore 14
      // 2c: istore 9
      // 2e: dload 10
      // 30: dload 10
      // 32: dmul
      // 33: dload 12
      // 35: dload 12
      // 37: dmul
      // 38: dadd
      // 39: dload 14
      // 3b: dload 14
      // 3d: dmul
      // 3e: dadd
      // 3f: invokestatic java/lang/Math.sqrt (D)D
      // 42: dstore 16
      // 44: dload 16
      // 46: iload 9
      // 48: ifne 74
      // 4b: dconst_0
      // 4c: dcmpl
      // 4d: ifle 77
      // 50: goto 5e
      // 53: ldc2_w 7385728239801932565
      // 56: lload 7
      // 58: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: dload 12
      // 60: invokestatic java/lang/Math.abs (D)D
      // 63: dload 16
      // 65: ddiv
      // 66: goto 74
      // 69: ldc2_w 7385728239801932565
      // 6c: lload 7
      // 6e: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: goto 78
      // 77: dconst_1
      // 78: dreturn
      // try (36 -> 42): 43 java/lang/IllegalArgumentException
      // try (39 -> 51): 52 java/lang/IllegalArgumentException
   }

   public boolean t(double param1, double param3, double param5, Et param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/TK.a J
      // 003: ldc2_w 48169790720969
      // 006: lxor
      // 007: lstore 8
      // 009: ldc2_w -8971511090412495899
      // 00c: lload 8
      // 00e: invokedynamic Õ (JJ)I bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 10
      // 015: aload 0
      // 016: getfield a/TK.P Z
      // 019: iload 10
      // 01b: ifeq 0b7
      // 01e: ifeq 0a8
      // 021: goto 02f
      // 024: ldc2_w -8973135616550502893
      // 027: lload 8
      // 029: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: athrow
      // 02f: dload 1
      // 030: invokestatic java/lang/Double.isFinite (D)Z
      // 033: iload 10
      // 035: ifeq 0b7
      // 038: goto 046
      // 03b: ldc2_w -8973135616550502893
      // 03e: lload 8
      // 040: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: ifeq 0a8
      // 049: goto 057
      // 04c: ldc2_w -8973135616550502893
      // 04f: lload 8
      // 051: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: dload 3
      // 058: invokestatic java/lang/Double.isFinite (D)Z
      // 05b: iload 10
      // 05d: ifeq 0b7
      // 060: goto 06e
      // 063: ldc2_w -8973135616550502893
      // 066: lload 8
      // 068: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: ifeq 0a8
      // 071: goto 07f
      // 074: ldc2_w -8973135616550502893
      // 077: lload 8
      // 079: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: dload 5
      // 081: iload 10
      // 083: ifeq 0be
      // 086: goto 094
      // 089: ldc2_w -8973135616550502893
      // 08c: lload 8
      // 08e: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: invokestatic java/lang/Double.isFinite (D)Z
      // 097: ifne 0b8
      // 09a: goto 0a8
      // 09d: ldc2_w -8973135616550502893
      // 0a0: lload 8
      // 0a2: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: bipush 0
      // 0a9: goto 0b7
      // 0ac: ldc2_w -8973135616550502893
      // 0af: lload 8
      // 0b1: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: ireturn
      // 0b8: dload 1
      // 0b9: aload 0
      // 0ba: getfield a/TK.T D
      // 0bd: dsub
      // 0be: dstore 11
      // 0c0: dload 3
      // 0c1: aload 0
      // 0c2: getfield a/TK.H D
      // 0c5: dsub
      // 0c6: dstore 13
      // 0c8: dload 5
      // 0ca: aload 0
      // 0cb: getfield a/TK.t D
      // 0ce: dsub
      // 0cf: dstore 15
      // 0d1: dload 11
      // 0d3: d2f
      // 0d4: fstore 17
      // 0d6: dload 13
      // 0d8: d2f
      // 0d9: fstore 18
      // 0db: dload 15
      // 0dd: d2f
      // 0de: fstore 19
      // 0e0: aload 0
      // 0e1: getfield a/TK.q [F
      // 0e4: bipush 0
      // 0e5: faload
      // 0e6: fload 17
      // 0e8: fmul
      // 0e9: aload 0
      // 0ea: getfield a/TK.q [F
      // 0ed: bipush 4
      // 0ee: faload
      // 0ef: fload 18
      // 0f1: fmul
      // 0f2: fadd
      // 0f3: aload 0
      // 0f4: getfield a/TK.q [F
      // 0f7: sipush 16302
      // 0fa: ldc2_w 5313287066427570510
      // 0fd: lload 8
      // 0ff: lxor
      // 100: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: faload
      // 106: fload 19
      // 108: fmul
      // 109: fadd
      // 10a: aload 0
      // 10b: getfield a/TK.q [F
      // 10e: sipush 6624
      // 111: ldc2_w 2576360980122050324
      // 114: lload 8
      // 116: lxor
      // 117: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: faload
      // 11d: fadd
      // 11e: fstore 20
      // 120: aload 0
      // 121: getfield a/TK.q [F
      // 124: bipush 1
      // 125: faload
      // 126: fload 17
      // 128: fmul
      // 129: aload 0
      // 12a: getfield a/TK.q [F
      // 12d: bipush 5
      // 12e: faload
      // 12f: fload 18
      // 131: fmul
      // 132: fadd
      // 133: aload 0
      // 134: getfield a/TK.q [F
      // 137: sipush 24498
      // 13a: ldc2_w 8132206338038421825
      // 13d: lload 8
      // 13f: lxor
      // 140: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: faload
      // 146: fload 19
      // 148: fmul
      // 149: fadd
      // 14a: aload 0
      // 14b: getfield a/TK.q [F
      // 14e: sipush 14166
      // 151: ldc2_w 6813212143741743544
      // 154: lload 8
      // 156: lxor
      // 157: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: faload
      // 15d: fadd
      // 15e: fstore 21
      // 160: aload 0
      // 161: getfield a/TK.q [F
      // 164: bipush 2
      // 165: faload
      // 166: fload 17
      // 168: fmul
      // 169: aload 0
      // 16a: getfield a/TK.q [F
      // 16d: sipush 21805
      // 170: ldc2_w 2262969060386591681
      // 173: lload 8
      // 175: lxor
      // 176: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: faload
      // 17c: fload 18
      // 17e: fmul
      // 17f: fadd
      // 180: aload 0
      // 181: getfield a/TK.q [F
      // 184: sipush 20570
      // 187: ldc2_w 3108180233635092136
      // 18a: lload 8
      // 18c: lxor
      // 18d: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: faload
      // 193: fload 19
      // 195: fmul
      // 196: fadd
      // 197: aload 0
      // 198: getfield a/TK.q [F
      // 19b: sipush 31852
      // 19e: ldc2_w 1957167755613829773
      // 1a1: lload 8
      // 1a3: lxor
      // 1a4: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: faload
      // 1aa: fadd
      // 1ab: fstore 22
      // 1ad: aload 0
      // 1ae: getfield a/TK.q [F
      // 1b1: bipush 3
      // 1b2: faload
      // 1b3: fload 17
      // 1b5: fmul
      // 1b6: aload 0
      // 1b7: getfield a/TK.q [F
      // 1ba: sipush 17967
      // 1bd: ldc2_w 7121474665672065229
      // 1c0: lload 8
      // 1c2: lxor
      // 1c3: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: faload
      // 1c9: fload 18
      // 1cb: fmul
      // 1cc: fadd
      // 1cd: aload 0
      // 1ce: getfield a/TK.q [F
      // 1d1: sipush 20825
      // 1d4: ldc2_w 4631534547771348901
      // 1d7: lload 8
      // 1d9: lxor
      // 1da: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: faload
      // 1e0: fload 19
      // 1e2: fmul
      // 1e3: fadd
      // 1e4: aload 0
      // 1e5: getfield a/TK.q [F
      // 1e8: sipush 10981
      // 1eb: ldc2_w 5997178260089646090
      // 1ee: lload 8
      // 1f0: lxor
      // 1f1: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: faload
      // 1f7: fadd
      // 1f8: fstore 23
      // 1fa: fload 20
      // 1fc: invokestatic java/lang/Float.isFinite (F)Z
      // 1ff: iload 10
      // 201: ifeq 2f7
      // 204: ifeq 2f6
      // 207: goto 215
      // 20a: ldc2_w -8973135616550502893
      // 20d: lload 8
      // 20f: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: athrow
      // 215: fload 21
      // 217: invokestatic java/lang/Float.isFinite (F)Z
      // 21a: dup
      // 21b: istore 26
      // 21d: iload 10
      // 21f: ifeq 26a
      // 222: ifeq 24b
      // 225: goto 233
      // 228: ldc2_w -8973135616550502893
      // 22b: lload 8
      // 22d: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: athrow
      // 233: iload 26
      // 235: sipush 30934
      // 238: ldc2_w 8312650225099570736
      // 23b: lload 8
      // 23d: lxor
      // 23e: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: ixor
      // 244: istore 27
      // 246: iload 10
      // 248: ifne 425
      // 24b: iload 26
      // 24d: sipush 31624
      // 250: ldc2_w 8619297709388463487
      // 253: lload 8
      // 255: lxor
      // 256: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: ixor
      // 25c: goto 26a
      // 25f: ldc2_w -8973135616550502893
      // 262: lload 8
      // 264: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: athrow
      // 26a: istore 27
      // 26c: iload 10
      // 26e: ifne 425
      // 271: fload 22
      // 273: invokestatic java/lang/Float.isFinite (F)Z
      // 276: iload 10
      // 278: ifeq 2f7
      // 27b: goto 289
      // 27e: ldc2_w -8973135616550502893
      // 281: lload 8
      // 283: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: athrow
      // 289: ifeq 2f6
      // 28c: goto 29a
      // 28f: ldc2_w -8973135616550502893
      // 292: lload 8
      // 294: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: athrow
      // 29a: fload 23
      // 29c: invokestatic java/lang/Float.isFinite (F)Z
      // 29f: iload 10
      // 2a1: ifeq 2ef
      // 2a4: goto 2b2
      // 2a7: ldc2_w -8973135616550502893
      // 2aa: lload 8
      // 2ac: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: athrow
      // 2b2: dup
      // 2b3: istore 26
      // 2b5: ifne 2d0
      // 2b8: iload 26
      // 2ba: sipush 2955
      // 2bd: ldc2_w 2163141470548757871
      // 2c0: lload 8
      // 2c2: lxor
      // 2c3: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: ixor
      // 2c9: istore 27
      // 2cb: iload 10
      // 2cd: ifne 425
      // 2d0: iload 26
      // 2d2: sipush 12202
      // 2d5: ldc2_w 1260019665590528321
      // 2d8: lload 8
      // 2da: lxor
      // 2db: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: ixor
      // 2e1: goto 2ef
      // 2e4: ldc2_w -8973135616550502893
      // 2e7: lload 8
      // 2e9: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ee: athrow
      // 2ef: istore 27
      // 2f1: iload 10
      // 2f3: ifne 425
      // 2f6: bipush 0
      // 2f7: ireturn
      // 2f8: fload 23
      // 2fa: ldc 1.0E-5
      // 2fc: fcmpg
      // 2fd: iload 10
      // 2ff: ifeq 33f
      // 302: dup
      // 303: istore 26
      // 305: iflt 320
      // 308: iload 26
      // 30a: sipush 15944
      // 30d: ldc2_w 8086592140225231013
      // 310: lload 8
      // 312: lxor
      // 313: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: ixor
      // 319: istore 27
      // 31b: iload 10
      // 31d: ifne 425
      // 320: iload 26
      // 322: sipush 2852
      // 325: ldc2_w 7201104644622257612
      // 328: lload 8
      // 32a: lxor
      // 32b: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: ixor
      // 331: goto 33f
      // 334: ldc2_w -8973135616550502893
      // 337: lload 8
      // 339: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: athrow
      // 33f: istore 27
      // 341: iload 10
      // 343: ifne 425
      // 346: fload 22
      // 348: aload 0
      // 349: getfield a/TK.Q Z
      // 34c: ifeq 35e
      // 34f: fconst_0
      // 350: goto 361
      // 353: ldc2_w -8973135616550502893
      // 356: lload 8
      // 358: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: athrow
      // 35e: fload 23
      // 360: fneg
      // 361: fcmpg
      // 362: iload 10
      // 364: ifeq 379
      // 367: ifge 37a
      // 36a: goto 378
      // 36d: ldc2_w -8973135616550502893
      // 370: lload 8
      // 372: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 377: athrow
      // 378: bipush 0
      // 379: ireturn
      // 37a: fload 20
      // 37c: fload 23
      // 37e: fdiv
      // 37f: fconst_1
      // 380: fadd
      // 381: ldc 0.5
      // 383: fmul
      // 384: aload 0
      // 385: getfield a/TK.h F
      // 388: fmul
      // 389: fstore 24
      // 38b: fconst_1
      // 38c: fload 21
      // 38e: fload 23
      // 390: fdiv
      // 391: fsub
      // 392: ldc 0.5
      // 394: fmul
      // 395: aload 0
      // 396: getfield a/TK.N F
      // 399: fmul
      // 39a: fstore 25
      // 39c: fload 24
      // 39e: invokestatic java/lang/Float.isFinite (F)Z
      // 3a1: iload 10
      // 3a3: ifeq 3e1
      // 3a6: ifeq 3e0
      // 3a9: goto 3b7
      // 3ac: ldc2_w -8973135616550502893
      // 3af: lload 8
      // 3b1: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: athrow
      // 3b7: fload 25
      // 3b9: invokestatic java/lang/Float.isFinite (F)Z
      // 3bc: iload 10
      // 3be: ifeq 424
      // 3c1: goto 3cf
      // 3c4: ldc2_w -8973135616550502893
      // 3c7: lload 8
      // 3c9: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: athrow
      // 3cf: ifne 3e2
      // 3d2: goto 3e0
      // 3d5: ldc2_w -8973135616550502893
      // 3d8: lload 8
      // 3da: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: athrow
      // 3e0: bipush 0
      // 3e1: ireturn
      // 3e2: aload 7
      // 3e4: fload 24
      // 3e6: fload 25
      // 3e8: dload 11
      // 3ea: dload 11
      // 3ec: dmul
      // 3ed: dload 13
      // 3ef: dload 13
      // 3f1: dmul
      // 3f2: dadd
      // 3f3: dload 15
      // 3f5: dload 15
      // 3f7: dmul
      // 3f8: dadd
      // 3f9: invokestatic java/lang/Math.sqrt (D)D
      // 3fc: bipush 3
      // 3fd: anewarray 4
      // 400: dup_x2
      // 401: dup_x2
      // 402: pop
      // 403: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 406: bipush 2
      // 407: swap
      // 408: aastore
      // 409: dup_x1
      // 40a: swap
      // 40b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 40e: bipush 1
      // 40f: swap
      // 410: aastore
      // 411: dup_x1
      // 412: swap
      // 413: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 416: bipush 0
      // 417: swap
      // 418: aastore
      // 419: ldc2_w -8973001853141373464
      // 41c: lload 8
      // 41e: invokedynamic Q (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/TK.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 423: bipush 1
      // 424: ireturn
      // 425: iload 27
      // 427: iload 26
      // 429: ixor
      // 42a: sipush 15944
      // 42d: ldc2_w 8086592140225231013
      // 430: lload 8
      // 432: lxor
      // 433: invokedynamic n (IJ)I bsm=a/TK.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 438: ixor
      // 439: tableswitch 39 0 5 -243 -323 -321 -323 -456 -193
      // 460: aconst_null
      // 461: athrow
      // try (8 -> 13): 14 java/lang/IllegalArgumentException
      // try (12 -> 22): 23 java/lang/IllegalArgumentException
      // try (18 -> 28): 29 java/lang/IllegalArgumentException
      // try (27 -> 37): 38 java/lang/IllegalArgumentException
      // try (33 -> 43): 44 java/lang/IllegalArgumentException
      // try (42 -> 51): 52 java/lang/IllegalArgumentException
      // try (48 -> 58): 59 java/lang/IllegalArgumentException
      // try (56 -> 64): 65 java/lang/IllegalArgumentException
      // try (238 -> 243): 244 java/lang/IllegalArgumentException
      // try (252 -> 255): 256 java/lang/IllegalArgumentException
      // try (268 -> 277): 278 java/lang/IllegalArgumentException
      // try (283 -> 289): 290 java/lang/IllegalArgumentException
      // try (285 -> 295): 296 java/lang/IllegalArgumentException
      // try (294 -> 304): 305 java/lang/IllegalArgumentException
      // try (320 -> 329): 330 java/lang/IllegalArgumentException
      // try (355 -> 364): 365 java/lang/IllegalArgumentException
      // try (372 -> 378): 378 java/lang/IllegalArgumentException
      // try (384 -> 388): 389 java/lang/IllegalArgumentException
      // try (417 -> 422): 423 java/lang/IllegalArgumentException
      // try (421 -> 431): 432 java/lang/IllegalArgumentException
      // try (427 -> 437): 438 java/lang/IllegalArgumentException
   }

   public boolean M(double var1, double var3, double var5, double var7, double var9, double var11, Et var13) {
      long var14 = a ^ 58426008767377L;
      Object[] var10005 = new Object[]{null, var7};
      var10005[0] = var1;
      double var10001 = b<"Q">(this, var10005, -4384628891951762884L, var14);
      Object[] var10006 = new Object[]{null, var9};
      var10006[0] = var3;
      double var10002 = b<"Q">(this, var10006, -4384628891951762884L, var14);
      Object[] var10007 = new Object[]{null, var11};
      var10007[0] = var5;
      return b<"Q">(this, var10001, var10002, b<"Q">(this, var10007, -4384628891951762884L, var14), var13, -4384777081350261098L, var14);
   }

   private double o(Object[] var1) {
      double var4 = (Double)var1[1];
      double var2 = (Double)var1[0];
      return var2 + (var4 - var2) * this.y;
   }

   static {
      a();
      long var0 = a ^ 58808305701580L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[25];
      int var5 = 0;
      String var6 = "\u000b@\u001e&&Qn\"<Ëeè3Ã.\u0012\u0014\u0081»Çî·Ö=3Âû|§ë\u007f~\u0087\u0085ç¶P\u001e¾Í®1!°$KÀÚ\u001cb,3\f\b¿Ç×,\u0006\u0091\u009a\u0006C\u0083ö\u0096j1\u0007\u009bG\u00818)\u0097©Ñ\u0013Â®oCù\u008b\u0098%á\u001døR\u0016\u0002¬\u0088[\u0093Y#_\tî0\u008eæ«Ó^\u0000Ä\u00adé(b¬k<¤÷|¯\u001e1\u000b\u000e¢±eÀº\u008dÝ 3\u0015\u0085\u001fªí\u0087#ÓZ\u0000ð\u0083o\u0006nQgD¬\u0094\u0080n[þ°\fòòz÷rièÁåÉ\u009c\u0012]úå·Jè»¸ãc\u0015(Ý";
      int var7 = "\u000b@\u001e&&Qn\"<Ëeè3Ã.\u0012\u0014\u0081»Çî·Ö=3Âû|§ë\u007f~\u0087\u0085ç¶P\u001e¾Í®1!°$KÀÚ\u001cb,3\f\b¿Ç×,\u0006\u0091\u009a\u0006C\u0083ö\u0096j1\u0007\u009bG\u00818)\u0097©Ñ\u0013Â®oCù\u008b\u0098%á\u001døR\u0016\u0002¬\u0088[\u0093Y#_\tî0\u008eæ«Ó^\u0000Ä\u00adé(b¬k<¤÷|¯\u001e1\u000b\u000e¢±eÀº\u008dÝ 3\u0015\u0085\u001fªí\u0087#ÓZ\u0000ð\u0083o\u0006nQgD¬\u0094\u0080n[þ°\fòòz÷rièÁåÉ\u009c\u0012]úå·Jè»¸ãc\u0015(Ý"
         .length();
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

                  var6 = "s\u0099\u0089o\u007f\u0015\u008e$Í©Pp(àã5";
                  var7 = "s\u0099\u0089o\u007f\u0015\u008e$Í©Pp(àã5".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1433;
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
         throw new RuntimeException("a/TK", var15);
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
         throw new RuntimeException("a/TK" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 18;
         case 1 -> 52;
         case 2 -> 28;
         case 3 -> 39;
         case 4 -> 46;
         case 5 -> 51;
         case 6 -> 21;
         case 7 -> 60;
         case 8 -> 59;
         case 9 -> 24;
         case 10 -> 9;
         case 11 -> 40;
         case 12 -> 32;
         case 13 -> 31;
         case 14 -> 34;
         case 15 -> 13;
         case 16 -> 42;
         case 17 -> 27;
         case 18 -> 55;
         case 19 -> 50;
         case 20 -> 2;
         case 21 -> 0;
         case 22 -> 6;
         case 23 -> 19;
         case 24 -> 25;
         case 25 -> 20;
         case 26 -> 37;
         case 27 -> 44;
         case 28 -> 57;
         case 29 -> 4;
         case 30 -> 43;
         case 31 -> 8;
         case 32 -> 29;
         case 33 -> 15;
         case 34 -> 11;
         case 35 -> 49;
         case 36 -> 35;
         case 37 -> 53;
         case 38 -> 14;
         case 39 -> 63;
         case 40 -> 10;
         case 41 -> 56;
         case 42 -> 5;
         case 43 -> 16;
         case 44 -> 7;
         case 45 -> 3;
         case 46 -> 38;
         case 47 -> 45;
         case 48 -> 48;
         case 49 -> 36;
         case 50 -> 12;
         case 51 -> 26;
         case 52 -> 17;
         case 53 -> 23;
         case 54 -> 58;
         case 55 -> 30;
         case 56 -> 54;
         case 57 -> 41;
         case 58 -> 1;
         case 59 -> 62;
         case 60 -> 22;
         case 61 -> 47;
         case 62 -> 33;
         default -> 61;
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
      e[0] = "dE9,";
      e[1] = "?e/\u001fv\u001d4j>P\u0011\u001d9a>\u001f40'c,\u0013=\u001f!A!\u001d=\u0001!m6\u0010";
      e[2] = "\u0001A.N";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "z\u0014\u000b\u0012\u0002O\u000f4\u0000\u001d\u0013\u0000n:\u000b\u0016\u0017Z\u001a";
      e[5] = void.class;
      f[5] = "java/lang/Void";
      e[6] = double.class;
      f[6] = "java/lang/Double";
      e[7] = boolean.class;
      f[7] = "java/lang/Boolean";
      e[8] = "\t\u000en\u0013+,|.e\u001c:c\u001d n\u0017>9i";
      e[9] = "SE.\u0007";
      e[10] = "x\u0000@\u0005z\u0011s\u000fQJ\u001b\u001fx\u0004U\u0010";
      e[11] = "#J-F\u001f\u0019w\u0003+\b{\f\u001a\u0000:Q\u001c\u0002a\u0004kVJe";
      e[12] = ",l1\u001b\"eci-!0\u0004-54St;/j(\u001fL8w/:\u0019s:(3v!pbm!p\u001er=qmH\u0018<yc74Lu\u007f-SuL3uxk&G k\u0011";
      e[13] = "\u001d\rPNB\nE\u001eW\u0000}H#H\u0000\u000f\fY\u001b\u001b\u000b\u001c\u00120\u0018\u0016\u0015\u0016\u0001LL\fT\r}";
      e[14] = "?C\u007f-#\u0015pFc\u0017*t<F8e|\u0019;\u0006k{MHd\u0000t/rJ;\u001c8\u0017";
      e[15] = "&C[(\u0018/r\n]f|3\u001f\tL?\u001b4d\r\u001d8MS";
      e[16] = "QgaK<'\u001eb}q;F\u001e5~\u0018=/\u001c4zq +\n1w\u0018\"*\u000eX";
      e[17] = "\u0013MH\u0015J*G\u0004N[.0*\u0003\u000fY\\gG\u0004O\nBV\u0011^M\u0001R*ED\f\u001a.";
      e[18] = "\u001eOl\u0016e-F\\kXZw \n<W+~\u0018Y7D5\u0017";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, TK.class.getClassLoader());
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
            var12 = b(753264666423821L, 0L);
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
            var23 = b(753264666423821L, 0L);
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
            var23 = b(753264666423821L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 202 && var8 != 217 && var8 != 235 && var8 != 'G') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 213) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 202) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 235) {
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
         throw new RuntimeException("a/TK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
