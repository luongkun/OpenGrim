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

public class d2 {
   private static final int N;
   private OB[] j;
   private int i;
   private @Nullable OB a;
   private long f;
   private OB[] I;
   private int G;
   private OB[] n;
   private OB[] s;
   private String[] K;
   private int g;
   private static final long b = odd.fW(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long h;
   private static final Object[] k = new Object[38];
   private static final String[] l = new String[38];

   public d2() {
      long var1 = b ^ 54496316441168L;
      super();
      this.j = new OB[a<"t">(24385, 5562976547130982480L ^ var1)];
      this.f = h;
      this.I = new OB[a<"t">(24385, 5562976547130982480L ^ var1)];
      this.n = new OB[a<"t">(24385, 5562976547130982480L ^ var1)];
      this.s = new OB[a<"t">(24385, 5562976547130982480L ^ var1)];
      this.K = new String[a<"t">(24385, 5562976547130982480L ^ var1)];
   }

   void P(Object[] param1) {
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
      // 004: checkcast a/tO
      // 007: astore 2
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 5
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 4
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast a/CPg
      // 024: astore 3
      // 025: pop
      // 026: getstatic a/d2.b J
      // 029: lload 5
      // 02b: lxor
      // 02c: lstore 5
      // 02e: lload 5
      // 030: dup2
      // 031: ldc2_w 50403888996634
      // 034: lxor
      // 035: lstore 7
      // 037: dup2
      // 038: ldc2_w 32297700398629
      // 03b: lxor
      // 03c: lstore 9
      // 03e: dup2
      // 03f: ldc2_w 126626491620002
      // 042: lxor
      // 043: lstore 11
      // 045: dup2
      // 046: ldc2_w 13787746323290
      // 049: lxor
      // 04a: lstore 13
      // 04c: pop2
      // 04d: aconst_null
      // 04e: astore 16
      // 050: ldc2_w 1791283095841379423
      // 053: lload 5
      // 055: invokedynamic Y (JJ)I bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: bipush 0
      // 05b: istore 17
      // 05d: istore 15
      // 05f: iload 17
      // 061: iload 4
      // 063: if_icmpge 0b4
      // 066: aload 16
      // 068: ifnonnull 0b4
      // 06b: aload 2
      // 06c: aload 3
      // 06d: iload 17
      // 06f: ldc2_w 1791056689544849286
      // 072: lload 5
      // 074: invokedynamic R (Ljava/lang/Object;IJJ)I bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w 1789861044528363372
      // 07c: lload 5
      // 07e: invokedynamic R (Ljava/lang/Object;IJJ)Z bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ldc2_w -77352183355259592
      // 086: lload 5
      // 088: lcmp
      // 089: ifgt 0b1
      // 08c: ifeq 0ac
      // 08f: goto 09d
      // 092: ldc2_w 1791184607898126999
      // 095: lload 5
      // 097: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 3
      // 09e: iload 17
      // 0a0: ldc2_w 1789610734396744010
      // 0a3: lload 5
      // 0a5: invokedynamic R (Ljava/lang/Object;IJJ)La/OB; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: astore 16
      // 0ac: iinc 17 1
      // 0af: iload 15
      // 0b1: ifne 05f
      // 0b4: bipush 0
      // 0b5: istore 17
      // 0b7: lconst_0
      // 0b8: lload 5
      // 0ba: lcmp
      // 0bb: ifgt 06b
      // 0be: bipush 0
      // 0bf: istore 18
      // 0c1: iload 18
      // 0c3: iload 4
      // 0c5: if_icmpge 190
      // 0c8: aload 2
      // 0c9: iload 15
      // 0cb: lload 5
      // 0cd: lconst_0
      // 0ce: lcmp
      // 0cf: iflt 0e2
      // 0d2: ifeq 1af
      // 0d5: aload 3
      // 0d6: iload 18
      // 0d8: ldc2_w 1791056689544849286
      // 0db: lload 5
      // 0dd: invokedynamic R (Ljava/lang/Object;IJJ)I bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ldc2_w 1789861044528363372
      // 0e5: lload 5
      // 0e7: invokedynamic R (Ljava/lang/Object;IJJ)Z bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: lconst_0
      // 0ed: lload 5
      // 0ef: lcmp
      // 0f0: ifgt 18d
      // 0f3: ifeq 188
      // 0f6: goto 104
      // 0f9: ldc2_w 1791184607898126999
      // 0fc: lload 5
      // 0fe: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: aload 3
      // 105: iload 18
      // 107: ldc2_w 1789610734396744010
      // 10a: lload 5
      // 10c: invokedynamic R (Ljava/lang/Object;IJJ)La/OB; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ldc2_w 1789789016563510612
      // 114: lload 5
      // 116: invokedynamic R (Ljava/lang/Object;JJ)La/Pk; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ldc2_w 1790867901869834656
      // 11e: lload 5
      // 120: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ifnull 188
      // 128: goto 136
      // 12b: ldc2_w 1791184607898126999
      // 12e: lload 5
      // 130: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: iload 17
      // 138: aload 0
      // 139: getfield a/d2.n [La/OB;
      // 13c: arraylength
      // 13d: if_icmpne 171
      // 140: goto 14e
      // 143: ldc2_w 1791184607898126999
      // 146: lload 5
      // 148: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: aload 0
      // 14f: aload 0
      // 150: getfield a/d2.n [La/OB;
      // 153: bipush 2
      // 154: aload 0
      // 155: getfield a/d2.n [La/OB;
      // 158: arraylength
      // 159: imul
      // 15a: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 15d: checkcast [La/OB;
      // 160: putfield a/d2.n [La/OB;
      // 163: goto 171
      // 166: ldc2_w 1791184607898126999
      // 169: lload 5
      // 16b: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: aload 0
      // 172: getfield a/d2.n [La/OB;
      // 175: iload 17
      // 177: iinc 17 1
      // 17a: aload 3
      // 17b: iload 18
      // 17d: ldc2_w 1789610734396744010
      // 180: lload 5
      // 182: invokedynamic R (Ljava/lang/Object;IJJ)La/OB; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: aastore
      // 188: iinc 18 1
      // 18b: iload 15
      // 18d: ifne 0c1
      // 190: lload 5
      // 192: lconst_0
      // 193: lcmp
      // 194: iflt 0c8
      // 197: aload 16
      // 199: aload 0
      // 19a: getfield a/d2.a La/OB;
      // 19d: if_acmpne 2cc
      // 1a0: aload 2
      // 1a1: goto 1af
      // 1a4: ldc2_w 1791184607898126999
      // 1a7: lload 5
      // 1a9: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: athrow
      // 1af: ldc2_w 1789517726121503474
      // 1b2: lload 5
      // 1b4: invokedynamic R (Ljava/lang/Object;JJ)J bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: aload 0
      // 1ba: getfield a/d2.f J
      // 1bd: lcmp
      // 1be: dup
      // 1bf: istore 21
      // 1c1: iload 15
      // 1c3: ifeq 217
      // 1c6: ifne 1f8
      // 1c9: goto 1d7
      // 1cc: ldc2_w 1791184607898126999
      // 1cf: lload 5
      // 1d1: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: athrow
      // 1d7: iload 21
      // 1d9: sipush 9073
      // 1dc: ldc2_w 8387511890876180314
      // 1df: lload 5
      // 1e1: lxor
      // 1e2: invokedynamic t (IJ)I bsm=a/d2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: ixor
      // 1e8: istore 22
      // 1ea: iload 15
      // 1ec: lload 5
      // 1ee: ldc2_w -8574182600949837485
      // 1f1: lcmp
      // 1f2: iflt 4b2
      // 1f5: ifne 49e
      // 1f8: iload 21
      // 1fa: sipush 24978
      // 1fd: ldc2_w 7069871841241163188
      // 200: lload 5
      // 202: lxor
      // 203: invokedynamic t (IJ)I bsm=a/d2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: ixor
      // 209: goto 217
      // 20c: ldc2_w 1791184607898126999
      // 20f: lload 5
      // 211: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: athrow
      // 217: istore 22
      // 219: iload 15
      // 21b: lconst_1
      // 21c: lload 5
      // 21e: lcmp
      // 21f: ifge 4b2
      // 222: ifne 49e
      // 225: aload 0
      // 226: iload 17
      // 228: lload 11
      // 22a: bipush 2
      // 22b: anewarray 4
      // 22e: dup_x2
      // 22f: dup_x2
      // 230: pop
      // 231: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 234: bipush 1
      // 235: swap
      // 236: aastore
      // 237: dup_x1
      // 238: swap
      // 239: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 23c: bipush 0
      // 23d: swap
      // 23e: aastore
      // 23f: ldc2_w 1789462203352660461
      // 242: lload 5
      // 244: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: dup
      // 24a: iload 15
      // 24c: ifeq 2b1
      // 24f: lconst_0
      // 250: lload 5
      // 252: lcmp
      // 253: ifge 4b1
      // 256: goto 264
      // 259: ldc2_w 1791184607898126999
      // 25c: lload 5
      // 25e: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: athrow
      // 264: istore 21
      // 266: lload 5
      // 268: ldc2_w -5246307259645339335
      // 26b: lcmp
      // 26c: iflt 295
      // 26f: ifeq 293
      // 272: iload 21
      // 274: ldc2_w -9117364481784315363
      // 277: lload 5
      // 279: lcmp
      // 27a: ifgt 4b2
      // 27d: sipush 13857
      // 280: ldc2_w 1841233705052189195
      // 283: lload 5
      // 285: lxor
      // 286: invokedynamic t (IJ)I bsm=a/d2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: ixor
      // 28c: istore 22
      // 28e: iload 15
      // 290: ifne 49e
      // 293: iload 21
      // 295: sipush 11151
      // 298: ldc2_w 6115664826708635559
      // 29b: lload 5
      // 29d: lxor
      // 29e: invokedynamic t (IJ)I bsm=a/d2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: goto 2b1
      // 2a6: ldc2_w 1791184607898126999
      // 2a9: lload 5
      // 2ab: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: athrow
      // 2b1: ixor
      // 2b2: lconst_0
      // 2b3: lload 5
      // 2b5: lcmp
      // 2b6: ifgt 4b2
      // 2b9: istore 22
      // 2bb: iload 15
      // 2bd: ifne 49e
      // 2c0: return
      // 2c1: ldc2_w 1791184607898126999
      // 2c4: lload 5
      // 2c6: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: athrow
      // 2cc: aload 0
      // 2cd: lload 7
      // 2cf: bipush 1
      // 2d0: anewarray 4
      // 2d3: dup_x2
      // 2d4: dup_x2
      // 2d5: pop
      // 2d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d9: bipush 0
      // 2da: swap
      // 2db: aastore
      // 2dc: ldc2_w 1789208995959371513
      // 2df: lload 5
      // 2e1: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: aload 0
      // 2e7: aload 16
      // 2e9: putfield a/d2.a La/OB;
      // 2ec: aload 0
      // 2ed: aload 2
      // 2ee: ldc2_w 1789517726121503474
      // 2f1: lload 5
      // 2f3: invokedynamic R (Ljava/lang/Object;JJ)J bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: putfield a/d2.f J
      // 2fb: bipush 0
      // 2fc: istore 18
      // 2fe: iload 18
      // 300: iload 4
      // 302: if_icmpge 408
      // 305: aload 3
      // 306: iload 18
      // 308: ldc2_w 1791056689544849286
      // 30b: lload 5
      // 30d: invokedynamic R (Ljava/lang/Object;IJJ)I bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: iload 15
      // 314: lload 5
      // 316: ldc2_w 8256590076144376171
      // 319: lcmp
      // 31a: ifge 417
      // 31d: ifeq 414
      // 320: istore 19
      // 322: lload 5
      // 324: lconst_1
      // 325: lcmp
      // 326: iflt 32e
      // 329: iload 15
      // 32b: ifeq 403
      // 32e: aload 2
      // 32f: iload 19
      // 331: ldc2_w 1789861044528363372
      // 334: lload 5
      // 336: invokedynamic R (Ljava/lang/Object;IJJ)Z bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: ifeq 400
      // 33e: goto 34c
      // 341: ldc2_w 1791184607898126999
      // 344: lload 5
      // 346: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: athrow
      // 34c: aload 0
      // 34d: lload 9
      // 34f: aload 2
      // 350: iload 19
      // 352: bipush 3
      // 353: anewarray 4
      // 356: dup_x1
      // 357: swap
      // 358: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 35b: bipush 2
      // 35c: swap
      // 35d: aastore
      // 35e: dup_x1
      // 35f: swap
      // 360: bipush 1
      // 361: swap
      // 362: aastore
      // 363: dup_x2
      // 364: dup_x2
      // 365: pop
      // 366: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 369: bipush 0
      // 36a: swap
      // 36b: aastore
      // 36c: ldc2_w 1789303546586463013
      // 36f: lload 5
      // 371: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 376: iload 15
      // 378: ldc2_w -1428724811849056907
      // 37b: lload 5
      // 37d: lcmp
      // 37e: ifgt 405
      // 381: ifeq 403
      // 384: goto 392
      // 387: ldc2_w 1791184607898126999
      // 38a: lload 5
      // 38c: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 391: athrow
      // 392: aload 3
      // 393: iload 18
      // 395: ldc2_w 1789610734396744010
      // 398: lload 5
      // 39a: invokedynamic R (Ljava/lang/Object;IJJ)La/OB; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: ldc2_w 1789789016563510612
      // 3a2: lload 5
      // 3a4: invokedynamic R (Ljava/lang/Object;JJ)La/Pk; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: ldc2_w 1790867901869834656
      // 3ac: lload 5
      // 3ae: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: astore 20
      // 3b5: lload 5
      // 3b7: lconst_0
      // 3b8: lcmp
      // 3b9: iflt 3f2
      // 3bc: aload 20
      // 3be: ifnull 400
      // 3c1: aload 0
      // 3c2: aload 2
      // 3c3: lload 13
      // 3c5: iload 19
      // 3c7: aload 20
      // 3c9: bipush 4
      // 3ca: anewarray 4
      // 3cd: dup_x1
      // 3ce: swap
      // 3cf: bipush 3
      // 3d0: swap
      // 3d1: aastore
      // 3d2: dup_x1
      // 3d3: swap
      // 3d4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3d7: bipush 2
      // 3d8: swap
      // 3d9: aastore
      // 3da: dup_x2
      // 3db: dup_x2
      // 3dc: pop
      // 3dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e0: bipush 1
      // 3e1: swap
      // 3e2: aastore
      // 3e3: dup_x1
      // 3e4: swap
      // 3e5: bipush 0
      // 3e6: swap
      // 3e7: aastore
      // 3e8: ldc2_w 1789359441668769115
      // 3eb: lload 5
      // 3ed: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f2: goto 400
      // 3f5: ldc2_w 1791184607898126999
      // 3f8: lload 5
      // 3fa: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ff: athrow
      // 400: iinc 18 1
      // 403: iload 15
      // 405: ifne 2fe
      // 408: lload 5
      // 40a: lconst_1
      // 40b: lcmp
      // 40c: iflt 2fb
      // 40f: aload 0
      // 410: getfield a/d2.I [La/OB;
      // 413: arraylength
      // 414: iload 17
      // 416: swap
      // 417: dup_x1
      // 418: istore 21
      // 41a: iload 15
      // 41c: ifeq 46d
      // 41f: if_icmpge 44f
      // 422: goto 430
      // 425: ldc2_w 1791184607898126999
      // 428: lload 5
      // 42a: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42f: athrow
      // 430: iload 21
      // 432: sipush 15865
      // 435: ldc2_w 4660019720837773783
      // 438: lload 5
      // 43a: lxor
      // 43b: invokedynamic t (IJ)I bsm=a/d2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 440: ixor
      // 441: istore 22
      // 443: iload 15
      // 445: lload 5
      // 447: lconst_0
      // 448: lcmp
      // 449: ifle 4b2
      // 44c: ifne 49e
      // 44f: iload 21
      // 451: sipush 19652
      // 454: ldc2_w 2665845576293533929
      // 457: lload 5
      // 459: lxor
      // 45a: invokedynamic t (IJ)I bsm=a/d2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45f: goto 46d
      // 462: ldc2_w 1791184607898126999
      // 465: lload 5
      // 467: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46c: athrow
      // 46d: ixor
      // 46e: istore 22
      // 470: iload 15
      // 472: ifne 49e
      // 475: aload 0
      // 476: aload 0
      // 477: getfield a/d2.I [La/OB;
      // 47a: aload 0
      // 47b: getfield a/d2.n [La/OB;
      // 47e: arraylength
      // 47f: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 482: checkcast [La/OB;
      // 485: putfield a/d2.I [La/OB;
      // 488: aload 0
      // 489: getfield a/d2.n [La/OB;
      // 48c: bipush 0
      // 48d: aload 0
      // 48e: getfield a/d2.I [La/OB;
      // 491: bipush 0
      // 492: iload 17
      // 494: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // 497: aload 0
      // 498: iload 17
      // 49a: putfield a/d2.G I
      // 49d: return
      // 49e: iload 22
      // 4a0: iload 21
      // 4a2: ixor
      // 4a3: sipush 24978
      // 4a6: ldc2_w 7069871841241163188
      // 4a9: lload 5
      // 4ab: lxor
      // 4ac: invokedynamic t (IJ)I bsm=a/d2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b1: ixor
      // 4b2: tableswitch 38 0 5 -486 -486 -42 -653 -61 -498
      // 4d8: aconst_null
      // 4d9: athrow
      // try (57 -> 73): 74 a/Pl
      // try (98 -> 118): 119 a/Pl
      // try (105 -> 135): 136 a/Pl
      // try (123 -> 145): 146 a/Pl
      // try (140 -> 161): 162 a/Pl
      // try (179 -> 188): 189 a/Pl
      // try (201 -> 204): 205 a/Pl
      // try (217 -> 230): 231 a/Pl
      // try (236 -> 266): 271 a/Pl
      // try (293 -> 301): 302 a/Pl
      // try (312 -> 315): 315 a/Pl
      // try (363 -> 371): 372 a/Pl
      // try (365 -> 409): 410 a/Pl
      // try (430 -> 465): 466 a/Pl
      // try (484 -> 487): 488 a/Pl
      // try (500 -> 512): 513 a/Pl
   }

   private boolean N(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic a/d2.b J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: ldc2_w 271589673719598912
      // 20: lload 2
      // 21: invokedynamic Y (JJ)I bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: istore 5
      // 28: iload 4
      // 2a: iload 5
      // 2c: ifeq 50
      // 2f: aload 0
      // 30: getfield a/d2.G I
      // 33: if_icmpeq 4f
      // 36: goto 43
      // 39: ldc2_w 271513176038396296
      // 3c: lload 2
      // 3d: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: bipush 0
      // 44: ireturn
      // 45: ldc2_w 271513176038396296
      // 48: lload 2
      // 49: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: bipush 0
      // 50: istore 6
      // 52: iload 6
      // 54: iload 4
      // 56: if_icmpge 7e
      // 59: aload 0
      // 5a: getfield a/d2.n [La/OB;
      // 5d: iload 6
      // 5f: aaload
      // 60: aload 0
      // 61: getfield a/d2.I [La/OB;
      // 64: iload 6
      // 66: aaload
      // 67: if_acmpeq 76
      // 6a: bipush 0
      // 6b: ireturn
      // 6c: ldc2_w 271513176038396296
      // 6f: lload 2
      // 70: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: iinc 6 1
      // 79: iload 5
      // 7b: ifne 52
      // 7e: ldc2_w -8935226000663755079
      // 81: lload 2
      // 82: lcmp
      // 83: ifgt 59
      // 86: bipush 1
      // 87: ireturn
      // try (22 -> 28): 29 a/Pl
      // try (25 -> 35): 35 a/Pl
      // try (44 -> 55): 55 a/Pl
   }

   private void e(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: dup
      // 17: bipush 0
      // 18: aaload
      // 19: checkcast a/tO
      // 1c: astore 5
      // 1e: dup
      // 1f: bipush 3
      // 20: aaload
      // 21: checkcast java/lang/String
      // 24: astore 6
      // 26: pop
      // 27: getstatic a/d2.b J
      // 2a: lload 2
      // 2b: lxor
      // 2c: lstore 2
      // 2d: ldc2_w -7912653834107133663
      // 30: lload 2
      // 31: invokedynamic Y (JJ)I bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: aload 5
      // 38: iload 4
      // 3a: ldc2_w -7912519008830824389
      // 3d: lload 2
      // 3e: invokedynamic R (Ljava/lang/Object;IJJ)I bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: istore 8
      // 45: iload 4
      // 47: bipush 1
      // 48: iadd
      // 49: istore 9
      // 4b: istore 7
      // 4d: iload 9
      // 4f: iload 8
      // 51: if_icmpge f4
      // 54: aload 0
      // 55: iload 7
      // 57: ifne 95
      // 5a: getfield a/d2.g I
      // 5d: aload 0
      // 5e: getfield a/d2.s [La/OB;
      // 61: arraylength
      // 62: if_icmpne a9
      // 65: goto 72
      // 68: ldc2_w -7909195696363880336
      // 6b: lload 2
      // 6c: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: aload 0
      // 73: aload 0
      // 74: getfield a/d2.s [La/OB;
      // 77: bipush 2
      // 78: aload 0
      // 79: getfield a/d2.s [La/OB;
      // 7c: arraylength
      // 7d: imul
      // 7e: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 81: checkcast [La/OB;
      // 84: putfield a/d2.s [La/OB;
      // 87: aload 0
      // 88: goto 95
      // 8b: ldc2_w -7909195696363880336
      // 8e: lload 2
      // 8f: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: aload 0
      // 96: getfield a/d2.K [Ljava/lang/String;
      // 99: bipush 2
      // 9a: aload 0
      // 9b: getfield a/d2.K [Ljava/lang/String;
      // 9e: arraylength
      // 9f: imul
      // a0: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // a3: checkcast [Ljava/lang/String;
      // a6: putfield a/d2.K [Ljava/lang/String;
      // a9: aload 5
      // ab: iload 9
      // ad: ldc2_w -7911856798973958024
      // b0: lload 2
      // b1: invokedynamic R (Ljava/lang/Object;IJJ)La/OB; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: astore 10
      // b8: iload 7
      // ba: aload 10
      // bc: ldc2_w -7911975317611255309
      // bf: lload 2
      // c0: invokedynamic R (Ljava/lang/Object;JJ)La/C0; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: aload 6
      // c7: bipush 1
      // c8: ldc2_w -7912408771780709471
      // cb: lload 2
      // cc: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: aload 0
      // d2: getfield a/d2.s [La/OB;
      // d5: aload 0
      // d6: getfield a/d2.g I
      // d9: aload 10
      // db: aastore
      // dc: aload 0
      // dd: getfield a/d2.K [Ljava/lang/String;
      // e0: aload 0
      // e1: dup
      // e2: getfield a/d2.g I
      // e5: dup_x1
      // e6: bipush 1
      // e7: iadd
      // e8: putfield a/d2.g I
      // eb: aload 6
      // ed: aastore
      // ee: iinc 9 1
      // f1: ifeq 4d
      // f4: lconst_0
      // f5: lload 2
      // f6: lcmp
      // f7: ifgt 54
      // fa: return
      // try (45 -> 53): 54 a/Pl
      // try (48 -> 70): 71 a/Pl
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   void U(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      int var10000 = b<"Y">(8682024891086796024L, var2);
      int var5 = 0;
      int var4 = var10000;

      label100: {
         label99:
         while (true) {
            if (var5 < this.i) {
               try {
                  b<"R">(b<"R">(this.j[var5], 8679321604343301043L, var2), b<"ö">(8681845073867965995L, var2), false, 8682168289747827163L, var2);
               } catch (Pl var7) {
                  throw b<"Y">(var7, 8682031020057307696L, var2);
               }

               do {
                  try {
                     var10000 = var4;
                     if (1L >= var2) {
                        break label100;
                     }

                     if (var4 == 0) {
                        break label99;
                     }

                     this.j[var5] = null;
                     var5++;
                     if (var4 != 0) {
                        continue label99;
                     }
                  } catch (Pl var11) {
                     throw b<"Y">(var11, 8682031020057307696L, var2);
                  }
               } while (var2 <= 0L);
            }

            this.i = a<"t">(5185, 6625570095298932943L ^ var2);
            this.a = null;
            break;
         }

         var10000 = 0;
      }

      var5 = var10000;

      label81: {
         label80:
         while (true) {
            if (var5 < this.g) {
               try {
                  b<"R">(b<"R">(this.s[var5], 8679321604343301043L, var2), this.K[var5], false, 8678818534115875297L, var2);
                  if (1L >= var2) {
                     break label81;
                  }
               } catch (Pl var9) {
                  throw b<"Y">(var9, 8682031020057307696L, var2);
               }

               do {
                  try {
                     var16 = this;
                     if (var4 == 0) {
                        break label80;
                     }

                     this.s[var5] = null;
                     this.K[var5] = null;
                     var5++;
                     if (var4 != 0) {
                        continue label80;
                     }
                  } catch (Pl var10) {
                     throw b<"Y">(var10, 8682031020057307696L, var2);
                  }
               } while (var2 <= 0L);
            }

            var16 = this;
            break;
         }

         var16.g = a<"t">(5185, 6625570095298932943L ^ var2);
      }

      var5 = 0;

      label62:
      while (var5 < this.G) {
         try {
            this.I[var5] = null;
         } catch (Pl var6) {
            throw b<"Y">(var6, 8682031020057307696L, var2);
         }

         do {
            try {
               if (1L < var2) {
                  if (var4 == 0) {
                     return;
                  }

                  var5++;
               }

               if (var4 != 0) {
                  continue label62;
               }
            } catch (Pl var8) {
               throw b<"Y">(var8, 8682031020057307696L, var2);
            }
         } while (0L > var2);
         break;
      }

      this.G = a<"t">(5185, 6625570095298932943L ^ var2);
   }

   private void M(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast a/tO
      // 012: astore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 3
      // 01d: pop
      // 01e: getstatic a/d2.b J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: ldc2_w -3511805865659186233
      // 027: lload 3
      // 028: invokedynamic Y (JJ)I bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: aload 2
      // 02e: iload 5
      // 030: ldc2_w -3508862422967272124
      // 033: lload 3
      // 034: invokedynamic R (Ljava/lang/Object;IJJ)I bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: istore 7
      // 03b: iload 5
      // 03d: bipush 1
      // 03e: iadd
      // 03f: istore 8
      // 041: istore 6
      // 043: iload 8
      // 045: iload 7
      // 047: if_icmpge 113
      // 04a: aload 0
      // 04b: iload 6
      // 04d: ifeq 076
      // 050: getfield a/d2.i I
      // 053: aload 0
      // 054: getfield a/d2.j [La/OB;
      // 057: arraylength
      // 058: if_icmpne 08a
      // 05b: goto 068
      // 05e: ldc2_w -3511693084093866737
      // 061: lload 3
      // 062: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: aload 0
      // 069: goto 076
      // 06c: ldc2_w -3511693084093866737
      // 06f: lload 3
      // 070: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 0
      // 077: getfield a/d2.j [La/OB;
      // 07a: bipush 2
      // 07b: aload 0
      // 07c: getfield a/d2.j [La/OB;
      // 07f: arraylength
      // 080: imul
      // 081: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 084: checkcast [La/OB;
      // 087: putfield a/d2.j [La/OB;
      // 08a: aload 2
      // 08b: iload 8
      // 08d: ldc2_w -3509322269599419129
      // 090: lload 3
      // 091: invokedynamic R (Ljava/lang/Object;IJJ)La/OB; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: astore 9
      // 098: aload 9
      // 09a: ldc2_w -3509406318935788404
      // 09d: lload 3
      // 09e: invokedynamic R (Ljava/lang/Object;JJ)La/C0; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ldc2_w -3511914283875978988
      // 0a6: lload 3
      // 0a7: invokedynamic ö (JJ)La/CD; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: bipush 1
      // 0ad: ldc2_w -3512118834116440348
      // 0b0: lload 3
      // 0b1: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: aload 0
      // 0b7: getfield a/d2.j [La/OB;
      // 0ba: aload 0
      // 0bb: dup
      // 0bc: getfield a/d2.i I
      // 0bf: dup_x1
      // 0c0: bipush 1
      // 0c1: iadd
      // 0c2: putfield a/d2.i I
      // 0c5: aload 9
      // 0c7: aastore
      // 0c8: aload 2
      // 0c9: iload 8
      // 0cb: ldc2_w -3508664247848148748
      // 0ce: lload 3
      // 0cf: invokedynamic R (Ljava/lang/Object;IJJ)Z bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: iload 6
      // 0d6: lload 3
      // 0d7: lconst_1
      // 0d8: lcmp
      // 0d9: ifle 10b
      // 0dc: ifeq 10a
      // 0df: ifeq 108
      // 0e2: goto 0ef
      // 0e5: ldc2_w -3511693084093866737
      // 0e8: lload 3
      // 0e9: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: aload 2
      // 0f0: iload 8
      // 0f2: ldc2_w -3508862422967272124
      // 0f5: lload 3
      // 0f6: invokedynamic R (Ljava/lang/Object;IJJ)I bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: goto 10c
      // 0fe: ldc2_w -3511693084093866737
      // 101: lload 3
      // 102: invokedynamic Y (Ljava/lang/Object;JJ)La/Pl; bsm=a/d2.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: iload 8
      // 10a: bipush 1
      // 10b: iadd
      // 10c: istore 8
      // 10e: iload 6
      // 110: ifne 043
      // 113: lconst_1
      // 114: lload 3
      // 115: lcmp
      // 116: ifge 04a
      // 119: return
      // try (40 -> 48): 49 a/Pl
      // try (43 -> 54): 55 a/Pl
      // try (75 -> 109): 110 a/Pl
      // try (108 -> 120): 120 a/Pl
   }

   static {
      a();
      long var5 = b ^ 96509188956205L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[9];
      int var10 = 0;
      String var11 = "w[C\u0086\u0088¶ìÓi67\u0014n\u0017\n\u009beB\u0018\u0002\u0002ë\t\u0010p\u0011\u0080\u0087S'\u000eÊ\u008dxQr\u0094¹(\u009b[we\u0084æ\u000fÕ\u008b5\u008c\rwñ¶5\u009a";
      int var12 = "w[C\u0086\u0088¶ìÓi67\u0014n\u0017\n\u009beB\u0018\u0002\u0002ë\t\u0010p\u0011\u0080\u0087S'\u000eÊ\u008dxQr\u0094¹(\u009b[we\u0084æ\u000fÕ\u008b5\u008c\rwñ¶5\u009a"
         .length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var19 = var13;
         var10001 = var10++;
         long var24 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var15 = var24;
            byte[] var17 = var7.doFinal(
               new byte[]{
                  (byte)(var15 >>> 56),
                  (byte)(var15 >>> 48),
                  (byte)(var15 >>> 40),
                  (byte)(var15 >>> 32),
                  (byte)(var15 >>> 24),
                  (byte)(var15 >>> 16),
                  (byte)(var15 >>> 8),
                  (byte)var15
               }
            );
            long var31 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var31;
                  if (var9 >= var12) {
                     c = var13;
                     d = new ConcurrentHashMap();
                     N = a<"t">(8784, var5 ^ 4826522365884964671L);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -6269717582741805828L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var27 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var23 = -1;
                     h = var27;
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "õ)¥§%»^ý[c÷§agN\u0017";
                  var12 = "õ)¥§%»^ý[c÷§agN\u0017".length();
                  var9 = 0;
            }

            byte var22 = var9;
            var9 += 8;
            var14 = var11.substring(var22, var9).getBytes("ISO-8859-1");
            var19 = var13;
            var10001 = var10++;
            var24 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var28 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7421;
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
         throw new RuntimeException("a/d2", var15);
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
         throw new RuntimeException("a/d2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 11;
         case 1 -> 28;
         case 2 -> 50;
         case 3 -> 49;
         case 4 -> 26;
         case 5 -> 18;
         case 6 -> 1;
         case 7 -> 60;
         case 8 -> 62;
         case 9 -> 19;
         case 10 -> 31;
         case 11 -> 15;
         case 12 -> 7;
         case 13 -> 24;
         case 14 -> 51;
         case 15 -> 58;
         case 16 -> 53;
         case 17 -> 57;
         case 18 -> 34;
         case 19 -> 61;
         case 20 -> 25;
         case 21 -> 40;
         case 22 -> 43;
         case 23 -> 38;
         case 24 -> 59;
         case 25 -> 17;
         case 26 -> 2;
         case 27 -> 0;
         case 28 -> 14;
         case 29 -> 37;
         case 30 -> 44;
         case 31 -> 5;
         case 32 -> 36;
         case 33 -> 33;
         case 34 -> 42;
         case 35 -> 63;
         case 36 -> 46;
         case 37 -> 39;
         case 38 -> 20;
         case 39 -> 35;
         case 40 -> 56;
         case 41 -> 54;
         case 42 -> 52;
         case 43 -> 9;
         case 44 -> 21;
         case 45 -> 23;
         case 46 -> 16;
         case 47 -> 48;
         case 48 -> 13;
         case 49 -> 8;
         case 50 -> 12;
         case 51 -> 32;
         case 52 -> 27;
         case 53 -> 29;
         case 54 -> 45;
         case 55 -> 47;
         case 56 -> 41;
         case 57 -> 30;
         case 58 -> 3;
         case 59 -> 6;
         case 60 -> 4;
         case 61 -> 22;
         case 62 -> 10;
         default -> 55;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      k[0] = "^\u0004rH";
      k[1] = "h$*X";
      k[2] = "\u00002Z\u0007";
      k[3] = int.class;
      l[3] = "java/lang/Integer";
      k[4] = boolean.class;
      l[4] = "java/lang/Boolean";
      k[5] = "zQ8z";
      k[6] = "]n`P\u001eN(Nk_\u000f\u0001I@`T\u000b[=";
      k[7] = void.class;
      l[7] = "java/lang/Void";
      k[8] = "j `!q<\u001f\u0000k.`s~\u000e`%d)\n";
      k[9] = long.class;
      l[9] = "java/lang/Long";
      k[10] = "K8}\u0004\n";
      k[11] = "q\u001abSs^\u0004:i\\b\u0011e4bWfK\u0011";
      k[12] = ",]@tQ_Y}K{@\u00108s@pDJL";
      k[13] = "7\"Fb";
      k[14] = "eX-3\u001f";
      k[15] = "?UY'~p4ZHh\u0003h']A!";
      k[16] = "\u0004+`\\";
      k[17] = "jJbp";
      k[18] = "]?M3\u007f\u0003V0\\|\u001e\r];X&";
      k[19] = "NiV3c\u0005N<X7X\u0011'k^e)\u000e\u0017(J<?w";
      k[20] = "5\u0012ClC41\u0004\u0010\u007f9f_\u001d\u0019jV3n\u000b\u0006lI\u000bdEG\u007f[n>M\u0012|97-\f@m\u0002b.\u0010\u0019\u0001";
      k[21] = "TR&\u0017V\u0007\u0003U7\u00120\u000em\t;AA\u0012]J/\u0018WkW_g\u0000I[\u0014K>\u00160";
      k[22] = "\u0011,\u001bE-P\u0015qX7,k\u0014|ZH.\u001bF7@PO";
      k[23] = " #\u0017\u00029Sw$\u0006\u0007_U\u0019x\nT.F);\u001e\r8?\"s^\u001a=Zx{\u000b\u0019_";
      k[24] = "\\)AOh-Xj[E\u00022gaP_{.[/J]3_[#S\u0002nd\u000e O[\u0002";
      k[25] = "\\Y;v\"FX\u001a!|Hrg\u0011*f1E[_0dy4\\\u0010iz*Q\u0006\u0018<yH";
      k[26] = "@\u001b\u0019hZ\u0015\u0017\u001c\bm<&yD\u000b>\u0000\u0001\u0001\u0006\u0001l\u0005y";
      k[27] = "^\u001e03~\u0001\u001eLiiB$a\u00155a3\u0001QV!8%x]Nb# CY\u0013!Q";
      k[28] = "]yMkVt\n~\\n0Ud\"P=AaTaDdW\u0018Xy\u0007\u007fR#\\$D\r";
      k[29] = "\u0010wjS\u001fv\u0014*)!\u000fMFpmL\u0007rBf>_}";
      k[30] = "$iT\bWy *N\u0002=V\u001f!E\u0018Dz#o_\u001a\f\u000b#cFEQ0v`Z\u001c=";
      k[31] = "G+lC_\u0016ChvI5!|c}SL\u0015@-gQ\u0004d@!~\u000eY_\u0015\"bW5";
      k[32] = "$ZW#VHd\b\u000eyjQ\u001bQRq\u001bH+\u0012F(\r1!\u0007\u000e0\u0013\u0001b\u0013W&j";
      k[33] = "\u000e\tqz\u000es\u0002Kflk\rd\u0018v`\r+Y\u00144w\u001b";
      k[34] = "E6J9\u0018`AuP3r{~\u007f\u001c6\u0014/\f$\u001d'\u0011\u0012Or]-O`\u0014sL(r";
      k[35] = "\u000f,+0&r\u000fy%4\u001dbf.#flyVm7?z\u0000";
      k[36] = "tWX. IpA\u000b=Z\u0006\u001e[\u001f?<\u0013#W](*v%\u0000\\=8\u0013\u007f\b\t>ZJlI[/a\u001foU\u0002C";
      k[37] = "\u0015=MVY\tGvWN8&,eQBWA\u001dsNDHy";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, d2.class.getClassLoader());
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            k[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1305641845163175L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            k[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1305641845163175L, 0L);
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
                  k[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1305641845163175L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 238 && var8 != 'o' && var8 != 246 && var8 != 237) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 246) {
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
         throw new RuntimeException("a/d2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
