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

public class qO extends qB {
   public final Mo ub;
   public final M8 ue;
   private float[] uT;
   private int[] ul;
   private float u7;
   private int uA;
   private static final long ab = odd.VW(MethodHandles.lookup().lookupClass());
   private static final long[] db;
   private static final ConcurrentMap eb;
   private static final Map gb = new HashMap(13);
   private static final Object[] kb = new Object[42];
   private static final String[] lb = new String[42];

   public qO() {
      long var1 = ab ^ 17255912517605L;
      super();
      this.ub = new Mo(this, 1, e<"h">(2348191511962773595L, var1));
      this.ue = new M8(this, true, e<"h">(2348191511962773595L, var1));
      this.uT = new float[1];
      this.ul = new int[1];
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
      // 000: getstatic a/qO.ab J
      // 003: ldc2_w 80002798161248
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 34702712508759
      // 00f: lxor
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w 90901125397470
      // 016: lxor
      // 017: lstore 9
      // 019: dup2
      // 01a: ldc2_w 31058298398308
      // 01d: lxor
      // 01e: lstore 11
      // 020: pop2
      // 021: ldc2_w -9071097141323725195
      // 024: lload 5
      // 026: invokedynamic û (JJ)[Ljava/lang/String; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 13
      // 02d: fload 2
      // 02e: ldc Infinity
      // 030: fcmpl
      // 031: aload 13
      // 033: ifnull 06d
      // 036: ifne 05b
      // 039: goto 047
      // 03c: ldc2_w -9073974896396854922
      // 03f: lload 5
      // 041: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: new java/lang/IllegalStateException
      // 04a: dup
      // 04b: aconst_null
      // 04c: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 04f: athrow
      // 050: ldc2_w -9073974896396854922
      // 053: lload 5
      // 055: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: bipush 1
      // 05c: aload 0
      // 05d: getfield a/qO.ub La/Mo;
      // 060: ldc2_w -9073774202140045791
      // 063: lload 5
      // 065: invokedynamic ¤ (Ljava/lang/Object;JJ)I bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: invokestatic java/lang/Math.max (II)I
      // 06d: istore 14
      // 06f: aload 0
      // 070: sipush 26546
      // 073: ldc2_w 161743532536513934
      // 076: lload 5
      // 078: lxor
      // 079: invokedynamic h (IJ)I bsm=a/qO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: putfield a/qO.uA I
      // 081: aload 0
      // 082: fload 2
      // 083: aload 0
      // 084: ldc2_w -9073691488420596575
      // 087: lload 5
      // 089: invokedynamic ¤ (Ljava/lang/Object;JJ)F bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: iload 14
      // 090: bipush 1
      // 091: isub
      // 092: i2f
      // 093: fmul
      // 094: fsub
      // 095: iload 14
      // 097: i2f
      // 098: fdiv
      // 099: putfield a/qO.u7 F
      // 09c: aload 0
      // 09d: getfield a/qO.u7 F
      // 0a0: fconst_0
      // 0a1: fcmpg
      // 0a2: dup
      // 0a3: istore 17
      // 0a5: aload 13
      // 0a7: ifnull 0f2
      // 0aa: ifge 0d3
      // 0ad: goto 0bb
      // 0b0: ldc2_w -9073974896396854922
      // 0b3: lload 5
      // 0b5: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: iload 17
      // 0bd: sipush 10727
      // 0c0: ldc2_w 50532615020514270
      // 0c3: lload 5
      // 0c5: lxor
      // 0c6: invokedynamic h (IJ)I bsm=a/qO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ixor
      // 0cc: istore 18
      // 0ce: aload 13
      // 0d0: ifnonnull 30b
      // 0d3: iload 17
      // 0d5: sipush 4783
      // 0d8: ldc2_w 2833715156660990096
      // 0db: lload 5
      // 0dd: lxor
      // 0de: invokedynamic h (IJ)I bsm=a/qO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ixor
      // 0e4: goto 0f2
      // 0e7: ldc2_w -9073974896396854922
      // 0ea: lload 5
      // 0ec: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: istore 18
      // 0f4: aload 13
      // 0f6: ifnonnull 30b
      // 0f9: aload 0
      // 0fa: fconst_0
      // 0fb: putfield a/qO.u7 F
      // 0fe: aload 0
      // 0ff: ldc2_w -9073746784850967679
      // 102: lload 5
      // 104: invokedynamic ¤ (Ljava/lang/Object;JJ)V bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: goto 117
      // 10c: ldc2_w -9073974896396854922
      // 10f: lload 5
      // 111: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: aload 0
      // 118: getfield a/qO.uT [F
      // 11b: arraylength
      // 11c: aload 13
      // 11e: ifnull 161
      // 121: iload 14
      // 123: swap
      // 124: dup_x1
      // 125: istore 17
      // 127: if_icmpge 142
      // 12a: iload 17
      // 12c: sipush 7980
      // 12f: ldc2_w 8085894809853705490
      // 132: lload 5
      // 134: lxor
      // 135: invokedynamic h (IJ)I bsm=a/qO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: ixor
      // 13b: istore 18
      // 13d: aload 13
      // 13f: ifnonnull 30b
      // 142: iload 17
      // 144: sipush 30344
      // 147: ldc2_w 7348401701392307381
      // 14a: lload 5
      // 14c: lxor
      // 14d: invokedynamic h (IJ)I bsm=a/qO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ixor
      // 153: goto 161
      // 156: ldc2_w -9073974896396854922
      // 159: lload 5
      // 15b: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: istore 18
      // 163: aload 13
      // 165: ifnonnull 30b
      // 168: aload 0
      // 169: iload 14
      // 16b: newarray 6
      // 16d: putfield a/qO.uT [F
      // 170: aload 0
      // 171: iload 14
      // 173: newarray 10
      // 175: putfield a/qO.ul [I
      // 178: goto 186
      // 17b: ldc2_w -9073974896396854922
      // 17e: lload 5
      // 180: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: bipush 0
      // 187: istore 15
      // 189: iload 15
      // 18b: iload 14
      // 18d: if_icmpge 1bb
      // 190: aload 0
      // 191: getfield a/qO.uT [F
      // 194: iload 15
      // 196: fconst_0
      // 197: fastore
      // 198: aload 0
      // 199: aload 13
      // 19b: ifnull 290
      // 19e: getfield a/qO.ul [I
      // 1a1: iload 15
      // 1a3: bipush 0
      // 1a4: iastore
      // 1a5: aload 13
      // 1a7: iinc 15 1
      // 1aa: ifnonnull 189
      // 1ad: goto 1bb
      // 1b0: ldc2_w -9073974896396854922
      // 1b3: lload 5
      // 1b5: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: athrow
      // 1bb: bipush 0
      // 1bc: istore 15
      // 1be: iload 15
      // 1c0: aload 0
      // 1c1: ldc2_w -9074383548432883689
      // 1c4: lload 5
      // 1c6: invokedynamic ¤ (Ljava/lang/Object;JJ)I bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: if_icmpge 265
      // 1ce: aload 0
      // 1cf: iload 15
      // 1d1: ldc2_w -9071059377929300048
      // 1d4: lload 5
      // 1d6: invokedynamic ¤ (Ljava/lang/Object;IJJ)La/OB; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: astore 16
      // 1dd: aload 0
      // 1de: aload 13
      // 1e0: ifnull 290
      // 1e3: aload 16
      // 1e5: lload 7
      // 1e7: iload 14
      // 1e9: bipush 3
      // 1ea: anewarray 143
      // 1ed: dup_x1
      // 1ee: swap
      // 1ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f2: bipush 2
      // 1f3: swap
      // 1f4: aastore
      // 1f5: dup_x2
      // 1f6: dup_x2
      // 1f7: pop
      // 1f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fb: bipush 1
      // 1fc: swap
      // 1fd: aastore
      // 1fe: dup_x1
      // 1ff: swap
      // 200: bipush 0
      // 201: swap
      // 202: aastore
      // 203: ldc2_w -9074280257948845820
      // 206: lload 5
      // 208: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: aload 13
      // 20f: aload 16
      // 211: aload 0
      // 212: getfield a/qO.u7 F
      // 215: aload 0
      // 216: getfield a/qO.u7 F
      // 219: fconst_0
      // 21a: ldc Infinity
      // 21c: ldc2_w -9071282746373921122
      // 21f: lload 5
      // 221: invokedynamic ¤ (Ljava/lang/Object;FFFFJJ)V bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: aload 0
      // 227: aload 16
      // 229: lload 11
      // 22b: iload 14
      // 22d: bipush 3
      // 22e: anewarray 143
      // 231: dup_x1
      // 232: swap
      // 233: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 236: bipush 2
      // 237: swap
      // 238: aastore
      // 239: dup_x2
      // 23a: dup_x2
      // 23b: pop
      // 23c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23f: bipush 1
      // 240: swap
      // 241: aastore
      // 242: dup_x1
      // 243: swap
      // 244: bipush 0
      // 245: swap
      // 246: aastore
      // 247: ldc2_w -9074016865265990259
      // 24a: lload 5
      // 24c: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: iinc 15 1
      // 254: ifnonnull 1be
      // 257: goto 265
      // 25a: ldc2_w -9073974896396854922
      // 25d: lload 5
      // 25f: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: athrow
      // 265: aload 0
      // 266: aconst_null
      // 267: lload 7
      // 269: iload 14
      // 26b: bipush 3
      // 26c: anewarray 143
      // 26f: dup_x1
      // 270: swap
      // 271: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 274: bipush 2
      // 275: swap
      // 276: aastore
      // 277: dup_x2
      // 278: dup_x2
      // 279: pop
      // 27a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27d: bipush 1
      // 27e: swap
      // 27f: aastore
      // 280: dup_x1
      // 281: swap
      // 282: bipush 0
      // 283: swap
      // 284: aastore
      // 285: ldc2_w -9074280257948845820
      // 288: lload 5
      // 28a: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: aload 0
      // 290: getfield a/qO.uT [F
      // 293: aload 0
      // 294: lload 9
      // 296: iload 14
      // 298: bipush 2
      // 299: anewarray 143
      // 29c: dup_x1
      // 29d: swap
      // 29e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2a1: bipush 1
      // 2a2: swap
      // 2a3: aastore
      // 2a4: dup_x2
      // 2a5: dup_x2
      // 2a6: pop
      // 2a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2aa: bipush 0
      // 2ab: swap
      // 2ac: aastore
      // 2ad: ldc2_w -9070945616160563950
      // 2b0: lload 5
      // 2b2: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: faload
      // 2b8: fstore 15
      // 2ba: fload 15
      // 2bc: fload 3
      // 2bd: fload 4
      // 2bf: invokestatic java/lang/Math.clamp (FFF)F
      // 2c2: fstore 16
      // 2c4: aload 0
      // 2c5: fload 15
      // 2c7: fload 16
      // 2c9: ldc2_w -9074413811575258248
      // 2cc: lload 5
      // 2ce: invokedynamic ¤ (Ljava/lang/Object;FFJJ)V bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: aload 0
      // 2d4: fload 2
      // 2d5: fload 16
      // 2d7: ldc2_w -9074191672052231320
      // 2da: lload 5
      // 2dc: invokedynamic ¤ (Ljava/lang/Object;FFJJ)V bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: ldc2_w -9071347829856406995
      // 2e4: lload 5
      // 2e6: invokedynamic û (JJ)Z bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: ifne 30a
      // 2ee: bipush 1
      // 2ef: anewarray 189
      // 2f2: ldc2_w -9070866012555081785
      // 2f5: lload 5
      // 2f7: invokedynamic û (Ljava/lang/Object;JJ)V bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fc: goto 30a
      // 2ff: ldc2_w -9073974896396854922
      // 302: lload 5
      // 304: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: athrow
      // 30a: return
      // 30b: iload 18
      // 30d: iload 17
      // 30f: ixor
      // 310: sipush 7980
      // 313: ldc2_w 8085894809853705490
      // 316: lload 5
      // 318: lxor
      // 319: invokedynamic h (IJ)I bsm=a/qO.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: ixor
      // 31f: tableswitch 29 0 3 -439 -550 -520 -409
      // 33c: aconst_null
      // 33d: athrow
      // try (22 -> 28): 29 java/lang/IllegalStateException
      // try (27 -> 38): 38 java/lang/IllegalStateException
      // try (79 -> 82): 83 java/lang/IllegalStateException
      // try (95 -> 104): 105 java/lang/IllegalStateException
      // try (110 -> 119): 120 java/lang/IllegalStateException
      // try (142 -> 151): 152 java/lang/IllegalStateException
      // try (157 -> 167): 168 java/lang/IllegalStateException
      // try (177 -> 192): 193 java/lang/IllegalStateException
      // try (211 -> 280): 281 java/lang/IllegalStateException
      // try (342 -> 363): 364 java/lang/IllegalStateException
   }

   private void G(Object @Nullable [] param1) {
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
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: pop
      // 17: getstatic a/qO.ab J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: lload 4
      // 21: dup2
      // 22: ldc2_w 32764455155783
      // 25: lxor
      // 26: lstore 6
      // 28: pop2
      // 29: ldc2_w -7187748552067213226
      // 2c: lload 4
      // 2e: invokedynamic û (JJ)[Ljava/lang/String; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: aload 0
      // 34: aload 1
      // 35: bipush 0
      // 36: aaload
      // 37: checkcast a/OB
      // 3a: ldc2_w -7188195728920921853
      // 3d: lload 4
      // 3f: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: astore 9
      // 46: bipush 0
      // 47: istore 10
      // 49: astore 8
      // 4b: iload 10
      // 4d: aload 9
      // 4f: invokeinterface java/util/List.size ()I 1
      // 54: if_icmpge 93
      // 57: aload 0
      // 58: aload 9
      // 5a: iload 10
      // 5c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 61: checkcast a/OB
      // 64: lload 6
      // 66: iload 3
      // 67: bipush 3
      // 68: anewarray 143
      // 6b: dup_x1
      // 6c: swap
      // 6d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 70: bipush 2
      // 71: swap
      // 72: aastore
      // 73: dup_x2
      // 74: dup_x2
      // 75: pop
      // 76: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 79: bipush 1
      // 7a: swap
      // 7b: aastore
      // 7c: dup_x1
      // 7d: swap
      // 7e: bipush 0
      // 7f: swap
      // 80: aastore
      // 81: ldc2_w -7191795264795386962
      // 84: lload 4
      // 86: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: aload 8
      // 8d: iinc 10 1
      // 90: ifnonnull 4b
      // 93: lload 4
      // 95: lconst_1
      // 96: lcmp
      // 97: iflt 8b
      // 9a: return
   }

   private void e(Object[] param1) {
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
      // 004: checkcast a/OB
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 4
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 3
      // 01d: pop
      // 01e: getstatic a/qO.ab J
      // 021: lload 4
      // 023: lxor
      // 024: lstore 4
      // 026: lload 4
      // 028: dup2
      // 029: ldc2_w 95066893702284
      // 02c: lxor
      // 02d: lstore 6
      // 02f: pop2
      // 030: ldc2_w 7713821147191144293
      // 033: lload 4
      // 035: invokedynamic û (JJ)[Ljava/lang/String; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: astore 8
      // 03c: aload 0
      // 03d: aload 8
      // 03f: ifnull 092
      // 042: getfield a/qO.ue La/M8;
      // 045: ldc2_w 7714151346836084243
      // 048: lload 4
      // 04a: invokedynamic ¤ (Ljava/lang/Object;JJ)Z bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: ifeq 091
      // 052: goto 060
      // 055: ldc2_w 7710938452532654182
      // 058: lload 4
      // 05a: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: aload 0
      // 061: iload 3
      // 062: lload 6
      // 064: bipush 2
      // 065: anewarray 143
      // 068: dup_x2
      // 069: dup_x2
      // 06a: pop
      // 06b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06e: bipush 1
      // 06f: swap
      // 070: aastore
      // 071: dup_x1
      // 072: swap
      // 073: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 076: bipush 0
      // 077: swap
      // 078: aastore
      // 079: ldc2_w 7713727260457049299
      // 07c: lload 4
      // 07e: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: goto 09e
      // 086: ldc2_w 7710938452532654182
      // 089: lload 4
      // 08b: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: aload 0
      // 092: dup
      // 093: getfield a/qO.uA I
      // 096: dup_x1
      // 097: bipush 1
      // 098: iadd
      // 099: putfield a/qO.uA I
      // 09c: iload 3
      // 09d: irem
      // 09e: istore 9
      // 0a0: aload 0
      // 0a1: getfield a/qO.uT [F
      // 0a4: iload 9
      // 0a6: faload
      // 0a7: aload 0
      // 0a8: aload 8
      // 0aa: ifnull 0d3
      // 0ad: getfield a/qO.ul [I
      // 0b0: iload 9
      // 0b2: iaload
      // 0b3: ifle 0ec
      // 0b6: goto 0c4
      // 0b9: ldc2_w 7710938452532654182
      // 0bc: lload 4
      // 0be: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: aload 0
      // 0c5: goto 0d3
      // 0c8: ldc2_w 7710938452532654182
      // 0cb: lload 4
      // 0cd: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: ldc2_w 7711226791139712433
      // 0d6: lload 4
      // 0d8: invokedynamic ¤ (Ljava/lang/Object;JJ)F bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: aload 2
      // 0de: ldc2_w 7710821686989869538
      // 0e1: lload 4
      // 0e3: invokedynamic ¤ (Ljava/lang/Object;JJ)F bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: fmul
      // 0e9: goto 0ed
      // 0ec: fconst_0
      // 0ed: fadd
      // 0ee: fstore 10
      // 0f0: aload 0
      // 0f1: aload 2
      // 0f2: iload 9
      // 0f4: i2f
      // 0f5: aload 0
      // 0f6: getfield a/qO.u7 F
      // 0f9: aload 0
      // 0fa: ldc2_w 7711226791139712433
      // 0fd: lload 4
      // 0ff: invokedynamic ¤ (Ljava/lang/Object;JJ)F bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: fadd
      // 105: fmul
      // 106: fload 10
      // 108: ldc2_w 7714186357651577180
      // 10b: lload 4
      // 10d: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: aload 0
      // 113: getfield a/qO.uT [F
      // 116: iload 9
      // 118: fload 10
      // 11a: aload 2
      // 11b: ldc2_w 7710765000734003066
      // 11e: lload 4
      // 120: invokedynamic ¤ (Ljava/lang/Object;JJ)F bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: aload 2
      // 126: ldc2_w 7710821686989869538
      // 129: lload 4
      // 12b: invokedynamic ¤ (Ljava/lang/Object;JJ)F bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: fmul
      // 131: fadd
      // 132: fastore
      // 133: aload 0
      // 134: getfield a/qO.ul [I
      // 137: iload 9
      // 139: dup2
      // 13a: iaload
      // 13b: bipush 1
      // 13c: iadd
      // 13d: iastore
      // 13e: return
      // try (33 -> 41): 42 java/lang/IllegalStateException
      // try (36 -> 68): 68 java/lang/IllegalStateException
      // try (82 -> 93): 94 java/lang/IllegalStateException
      // try (89 -> 99): 100 java/lang/IllegalStateException
   }

   private int H(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 2
      // 15: pop
      // 16: getstatic a/qO.ab J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: bipush 0
      // 1d: istore 6
      // 1f: ldc2_w -5695725881772952419
      // 22: lload 3
      // 23: invokedynamic û (JJ)[Ljava/lang/String; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: bipush 1
      // 29: istore 7
      // 2b: astore 5
      // 2d: iload 7
      // 2f: iload 2
      // 30: if_icmpge 7d
      // 33: aload 0
      // 34: getfield a/qO.uT [F
      // 37: iload 7
      // 39: faload
      // 3a: aload 0
      // 3b: getfield a/qO.uT [F
      // 3e: iload 6
      // 40: faload
      // 41: fcmpg
      // 42: aload 5
      // 44: ldc2_w 5357658663745709584
      // 47: lload 3
      // 48: lcmp
      // 49: ifle 51
      // 4c: ifnull 85
      // 4f: aload 5
      // 51: ifnull 73
      // 54: goto 61
      // 57: ldc2_w -5694087452364493922
      // 5a: lload 3
      // 5b: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: ifge 75
      // 64: goto 71
      // 67: ldc2_w -5694087452364493922
      // 6a: lload 3
      // 6b: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: iload 7
      // 73: istore 6
      // 75: iinc 7 1
      // 78: aload 5
      // 7a: ifnonnull 2d
      // 7d: lconst_0
      // 7e: lload 3
      // 7f: lcmp
      // 80: ifgt 33
      // 83: iload 6
      // 85: ireturn
      // try (29 -> 46): 47 java/lang/IllegalStateException
      // try (44 -> 52): 53 java/lang/IllegalStateException
   }

   private int q(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 2
      // 15: pop
      // 16: getstatic a/qO.ab J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: ldc2_w 8554220141366702815
      // 1f: lload 3
      // 20: invokedynamic û (JJ)[Ljava/lang/String; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: bipush 0
      // 26: istore 6
      // 28: bipush 1
      // 29: istore 7
      // 2b: astore 5
      // 2d: iload 7
      // 2f: iload 2
      // 30: if_icmpge 7b
      // 33: aload 0
      // 34: getfield a/qO.uT [F
      // 37: iload 7
      // 39: faload
      // 3a: aload 0
      // 3b: getfield a/qO.uT [F
      // 3e: iload 6
      // 40: faload
      // 41: fcmpl
      // 42: aload 5
      // 44: lconst_1
      // 45: lload 3
      // 46: lcmp
      // 47: ifgt 4f
      // 4a: ifnull 83
      // 4d: aload 5
      // 4f: ifnull 71
      // 52: goto 5f
      // 55: ldc2_w 8554744966487076316
      // 58: lload 3
      // 59: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ifle 73
      // 62: goto 6f
      // 65: ldc2_w 8554744966487076316
      // 68: lload 3
      // 69: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/qO.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: athrow
      // 6f: iload 7
      // 71: istore 6
      // 73: iinc 7 1
      // 76: aload 5
      // 78: ifnonnull 2d
      // 7b: lconst_1
      // 7c: lload 3
      // 7d: lcmp
      // 7e: ifge 33
      // 81: iload 6
      // 83: ireturn
      // try (29 -> 46): 47 java/lang/IllegalStateException
      // try (44 -> 52): 53 java/lang/IllegalStateException
   }

   static {
      f();
      long var0 = ab ^ 73126811144281L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[5];
      int var5 = 0;
      String var6 = "|¯\n¹\u008fZ\u0019\tb0Æ2A\u000f%ç*7¥º\u0093³N$";
      int var7 = "|¯\n¹\u008fZ\u0019\tb0Æ2A\u000f%ç*7¥º\u0093³N$".length();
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
                     db = var8;
                     eb = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "E \bl\u009eþ\u0086ñU\u008c*\\x~\u0013É";
                  var7 = "E \bl\u009eþ\u0086ñU\u008c*\\x~\u0013É".length();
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

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8233;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = eb.get(var14);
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
      long var5 = db[var3];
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
      Object[] var9 = (Object[])gb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            gb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/qO", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = eb.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int c(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("c", 0, var4, var5, var7));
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
         throw new RuntimeException("a/qO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (lb[var4] != null) {
         return var4;
      }

      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 55;
         case 1 -> 18;
         case 2 -> 60;
         case 3 -> 33;
         case 4 -> 39;
         case 5 -> 20;
         case 6 -> 36;
         case 7 -> 15;
         case 8 -> 1;
         case 9 -> 19;
         case 10 -> 9;
         case 11 -> 48;
         case 12 -> 12;
         case 13 -> 22;
         case 14 -> 45;
         case 15 -> 40;
         case 16 -> 42;
         case 17 -> 7;
         case 18 -> 46;
         case 19 -> 41;
         case 20 -> 5;
         case 21 -> 25;
         case 22 -> 13;
         case 23 -> 63;
         case 24 -> 51;
         case 25 -> 58;
         case 26 -> 54;
         case 27 -> 27;
         case 28 -> 16;
         case 29 -> 30;
         case 30 -> 50;
         case 31 -> 59;
         case 32 -> 32;
         case 33 -> 17;
         case 34 -> 49;
         case 35 -> 14;
         case 36 -> 61;
         case 37 -> 2;
         case 38 -> 26;
         case 39 -> 34;
         case 40 -> 4;
         case 41 -> 37;
         case 42 -> 3;
         case 43 -> 57;
         case 44 -> 0;
         case 45 -> 21;
         case 46 -> 43;
         case 47 -> 24;
         case 48 -> 52;
         case 49 -> 35;
         case 50 -> 47;
         case 51 -> 31;
         case 52 -> 44;
         case 53 -> 29;
         case 54 -> 6;
         case 55 -> 62;
         case 56 -> 23;
         case 57 -> 11;
         case 58 -> 8;
         case 59 -> 53;
         case 60 -> 28;
         case 61 -> 38;
         case 62 -> 10;
         default -> 56;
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

      lb[var4] = new String(var13);
      return var4;
   }

   private static void f() {
      kb[0] = "\u0016SBl";
      kb[1] = "%H\u0003dj\u000f.G\u0012+\r\u000f#L\u0012d(0;H\u0001`\u0001\u001b,L\u0005q-\f!";
      kb[2] = "Cv$\u0007";
      kb[3] = "`jX\t\u0012r\u0015JS\u0006\u0003=hR@\u0001\nt\u0000";
      kb[4] = "\u001eW1s";
      kb[5] = float.class;
      lb[5] = "java/lang/Float";
      kb[6] = "s7\u0007`K.\u0006\u0017\foZag\u0019\u0007d^;\u0013";
      kb[7] = int.class;
      lb[7] = "java/lang/Integer";
      kb[8] = void.class;
      lb[8] = "java/lang/Void";
      kb[9] = "\fJo\u0012";
      kb[10] = boolean.class;
      lb[10] = "java/lang/Boolean";
      kb[11] = "5Gw\u0010?\u001d@g|\u001f.R!iw\u0014*\bU";
      kb[12] = "Rv{9 9'Vp61vFX{=5,2";
      kb[13] = "y,\u001d7";
      kb[14] = "V>%\"";
      kb[15] = "(\u0004=8\u0017R]$67\u0006\u001d <%0\u000fTH";
      kb[16] = "]\u0005\u00021=V(%\t>,\u0019I+\u00025(C=";
      kb[17] = "\u0004*B|\u0011P\u001a\"X3sL\u001d?";
      kb[18] = "\u0007\u0013!B";
      kb[19] = "\u0017\u0005xCsY\u001c\ni\f\u0012W\u0017\u0001mV";
      kb[20] = "S!#aAH\f~+\u0005Jy\u000b\u007f/tBB\u000b!)9:";
      kb[21] = "cmEm<\u0000<2M\t\u00071=,[s,\ftcSuG\nv$YbzC9,_\tzMlaO5x\u000165#";
      kb[22] = "aK.nl@>\u0014&\nVq?\n0p|LvE8v\u0017Jt\u00022a*\u0003;\n4\n*\rnG$6(A4\u0013H";
      kb[23] = "e*?\t\u001f?:u7m+\u000ej+h\u0001Un9q>]d3|qd\u0001X10+0m";
      kb[24] = "\nj\u0005*\u000f_\u0001y\u0001c6B1?\u0010#LL\fv_+J'";
      kb[25] = "w.Mq\u001b\u0010|=I8\"\u0013L{XxX\u0003q2\u0017p^h";
      kb[26] = "EJ\f(GY\u001a\u0015\u0004LUhQC\u00072@\u000f^\u001f\rLMPM\u0005\u0016+B\fG{";
      kb[27] = "\\5\u007fb\u0013S\u0003jw\u0006\u0005bS4(jY\u0002\u0000n~6h_En$jT]\t4p\u0006";
      kb[28] = "P&krQ|\u00134uw`Bawb\u007f\u0011uZw<y\\\r";
      kb[29] = "x&-\"fri=~qVr\u00136n$h/~'uw;";
      kb[30] = "H GfCA\u0017\u007fO\u0002jp\u0016aYxSM_.Q~8";
      kb[31] = "tQJQ\u0013K+\u000eB5\u0018z,\u001cF\b\u0004F.P\u001c\\h";
      kb[32] = "\u0017)\u0013$##\u001c:\u0017m\u001a!,|\u0006-`0\u00115I%f[\u00177\u000e/qf^x\u0006)\u001a`\\?\f>')\u00137\nU!+T=\u001dhhd\\;vhf1\u0011+Jj*kEG";
      kb[33] = ")7L6Ri}a\u0001*?Q@1H1B$ v\u00135\u0007\u0018";
      kb[34] = "_]n>h6\u0007Y.?\r-fM|3u<\u0017Ao%7V";
      kb[35] = "H\u0005\\%D&\u0017ZTA\u007f\u0017G\u0004\u000b-\u000ew\u0014^]q?*B^K9\u0004*\u001cX\u0006A";
      kb[36] = "rrS>M\u0011--[Zl ,-P+\u000fX'>Tb6Jg{^(\bGfz\\Z";
      kb[37] = "\u0015QO\u0015\u000eOJ\u000eGq6~M\u000fC\u0000\rEMQEMuE\u001e\u0005XH\rN\r\u0001\u0011q";
      kb[38] = "\u0011C\u00161\u001cQIGV0yV(S\u0004<\u0001[Y_\u0017*C1\u0015F\u0000s\u0015\r\u0017\nZ'y";
      kb[39] = "fG;Uac9\u001831cRiFl]+2:\u001c:\u0001\u001aol\u001c,I!o2\u001aa1";
      kb[40] = "0\"j &po}bD\u001cAn}i5d9enm|]z%kv/`3jcpDf1-igy/~%o\fy!+h\u007f0{mq<\u0013";
      kb[41] = "\u001a\u001c|\u001dH,F\u0012u\u001b7\t$A,\u0017JhD\u0006w\u0013\u000fT";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = kb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(lb[var4], false, qO.class.getClassLoader());
            kb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = lb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            kb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  kb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(1347319290414692L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = kb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = lb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            kb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(1347319290414692L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  kb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(1347319290414692L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'W' && var8 != 218 && var8 != 'h' && var8 != 209) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)kb[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 164) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 251) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)kb[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'W') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
