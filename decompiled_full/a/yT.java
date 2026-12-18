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

public class yT {
   private static final int G;
   private final rG N;
   private final List<Uj> u;
   private final List<HQ> l;
   private final iV S;
   private final List<V5> z;
   private final List<pF> b;
   private long t;
   private long O;
   private long w;
   private boolean Q;
   private @Nullable VR M;
   private boolean y;
   private static int[] q;
   private static final long a = odd.TY(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map f;
   private static final Object[] g = new Object[57];
   private static final String[] h = new String[57];

   public yT(Thread var1) {
      long var2 = a ^ 8078020273540L;
      super();
      this.u = new ArrayList<>(a<"w">(8494, 3364671404407202963L ^ var2));
      this.l = new ArrayList<>(a<"w">(8494, 3364671404407202963L ^ var2));
      this.S = new iV();
      this.z = new ArrayList<>(a<"w">(8494, 3364671404407202963L ^ var2));
      this.b = new ArrayList<>(0);
      this.N = new rG(var1, c);
   }

   public Uj y() {
      long var1 = a ^ 10093620371821L;
      long var3 = var1 ^ 99629050462790L;
      b<"ú">(this, new Object[]{var3}, 2286799875226992874L, var1);
      Uj var5 = new Uj(this, null);
      this.u.add(var5);
      return var5;
   }

   public void U() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/yT.a J
      // 003: ldc2_w 133490245215798
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 135786778419678
      // 00d: lxor
      // 00e: lstore 3
      // 00f: dup2
      // 010: ldc2_w 45996266643052
      // 013: lxor
      // 014: lstore 5
      // 016: dup2
      // 017: ldc2_w 104905038172953
      // 01a: lxor
      // 01b: lstore 7
      // 01d: dup2
      // 01e: ldc2_w 17969007349269
      // 021: lxor
      // 022: lstore 9
      // 024: dup2
      // 025: ldc2_w 118408595320971
      // 028: lxor
      // 029: lstore 11
      // 02b: dup2
      // 02c: ldc2_w 108772914147242
      // 02f: lxor
      // 030: lstore 13
      // 032: dup2
      // 033: ldc2_w 81535050337922
      // 036: lxor
      // 037: lstore 15
      // 039: dup2
      // 03a: ldc2_w 114990799282355
      // 03d: lxor
      // 03e: lstore 17
      // 040: pop2
      // 041: ldc2_w -7427568580380659287
      // 044: lload 1
      // 045: invokedynamic ï (JJ)Z bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: aload 0
      // 04b: lload 11
      // 04d: bipush 1
      // 04e: anewarray 4
      // 051: dup_x2
      // 052: dup_x2
      // 053: pop
      // 054: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 057: bipush 0
      // 058: swap
      // 059: aastore
      // 05a: ldc2_w -7429608566902781164
      // 05d: lload 1
      // 05e: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: istore 19
      // 065: aload 0
      // 066: iload 19
      // 068: ifne 092
      // 06b: getfield a/yT.Q Z
      // 06e: ifeq 091
      // 071: goto 07e
      // 074: ldc2_w -7429282161715155978
      // 077: lload 1
      // 078: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: new java/lang/IllegalStateException
      // 081: dup
      // 082: aconst_null
      // 083: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 086: athrow
      // 087: ldc2_w -7429282161715155978
      // 08a: lload 1
      // 08b: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: aload 0
      // 092: iload 19
      // 094: ifne 0b8
      // 097: getfield a/yT.y Z
      // 09a: ifne 0d5
      // 09d: goto 0aa
      // 0a0: ldc2_w -7429282161715155978
      // 0a3: lload 1
      // 0a4: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 0
      // 0ab: goto 0b8
      // 0ae: ldc2_w -7429282161715155978
      // 0b1: lload 1
      // 0b2: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: iload 19
      // 0ba: ifne 0e1
      // 0bd: getfield a/yT.l Ljava/util/List;
      // 0c0: invokeinterface java/util/List.isEmpty ()Z 1
      // 0c5: ifeq 0e0
      // 0c8: goto 0d5
      // 0cb: ldc2_w -7429282161715155978
      // 0ce: lload 1
      // 0cf: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: return
      // 0d6: ldc2_w -7429282161715155978
      // 0d9: lload 1
      // 0da: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: aload 0
      // 0e1: sipush 31257
      // 0e4: ldc2_w 3111910168308104209
      // 0e7: lload 1
      // 0e8: lxor
      // 0e9: invokedynamic w (IJ)I bsm=a/yT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: putfield a/yT.Q Z
      // 0f1: aconst_null
      // 0f2: astore 20
      // 0f4: aload 0
      // 0f5: dup
      // 0f6: getfield a/yT.O J
      // 0f9: lconst_1
      // 0fa: ladd
      // 0fb: dup2_x1
      // 0fc: putfield a/yT.O J
      // 0ff: lstore 21
      // 101: bipush 0
      // 102: istore 23
      // 104: iload 23
      // 106: aload 0
      // 107: getfield a/yT.l Ljava/util/List;
      // 10a: invokeinterface java/util/List.size ()I 1
      // 10f: if_icmpge 153
      // 112: aload 0
      // 113: getfield a/yT.l Ljava/util/List;
      // 116: iload 23
      // 118: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 11d: checkcast a/HQ
      // 120: lload 21
      // 122: lload 15
      // 124: bipush 2
      // 125: anewarray 4
      // 128: dup_x2
      // 129: dup_x2
      // 12a: pop
      // 12b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12e: bipush 1
      // 12f: swap
      // 130: aastore
      // 131: dup_x2
      // 132: dup_x2
      // 133: pop
      // 134: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 137: bipush 0
      // 138: swap
      // 139: aastore
      // 13a: ldc2_w -7430718864365319097
      // 13d: lload 1
      // 13e: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: iinc 23 1
      // 146: goto 104
      // 149: ldc2_w -7429282161715155978
      // 14c: lload 1
      // 14d: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: aload 0
      // 154: getfield a/yT.S La/iV;
      // 157: lload 7
      // 159: bipush 1
      // 15a: anewarray 4
      // 15d: dup_x2
      // 15e: dup_x2
      // 15f: pop
      // 160: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 163: bipush 0
      // 164: swap
      // 165: aastore
      // 166: ldc2_w -7430307492489193232
      // 169: lload 1
      // 16a: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ifne 1e1
      // 172: aload 0
      // 173: aload 0
      // 174: getfield a/yT.S La/iV;
      // 177: lload 5
      // 179: bipush 1
      // 17a: anewarray 4
      // 17d: dup_x2
      // 17e: dup_x2
      // 17f: pop
      // 180: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 183: bipush 0
      // 184: swap
      // 185: aastore
      // 186: ldc2_w -7429424176403151841
      // 189: lload 1
      // 18a: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)La/VR; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: putfield a/yT.M La/VR;
      // 192: aload 0
      // 193: getfield a/yT.M La/VR;
      // 196: lload 17
      // 198: bipush 1
      // 199: anewarray 4
      // 19c: dup_x2
      // 19d: dup_x2
      // 19e: pop
      // 19f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a2: bipush 0
      // 1a3: swap
      // 1a4: aastore
      // 1a5: ldc2_w -7430535232823953547
      // 1a8: lload 1
      // 1a9: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: aload 0
      // 1af: aconst_null
      // 1b0: putfield a/yT.M La/VR;
      // 1b3: goto 1dc
      // 1b6: astore 23
      // 1b8: aload 20
      // 1ba: aload 23
      // 1bc: ldc2_w -7430771528531371190
      // 1bf: lload 1
      // 1c0: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: checkcast java/lang/RuntimeException
      // 1c8: astore 20
      // 1ca: aload 0
      // 1cb: aconst_null
      // 1cc: putfield a/yT.M La/VR;
      // 1cf: goto 1dc
      // 1d2: astore 24
      // 1d4: aload 0
      // 1d5: aconst_null
      // 1d6: putfield a/yT.M La/VR;
      // 1d9: aload 24
      // 1db: athrow
      // 1dc: iload 19
      // 1de: ifeq 153
      // 1e1: bipush 0
      // 1e2: istore 23
      // 1e4: iload 23
      // 1e6: aload 0
      // 1e7: getfield a/yT.b Ljava/util/List;
      // 1ea: invokeinterface java/util/List.size ()I 1
      // 1ef: if_icmpge 263
      // 1f2: iload 19
      // 1f4: ifne 28f
      // 1f7: aload 0
      // 1f8: getfield a/yT.b Ljava/util/List;
      // 1fb: iload 23
      // 1fd: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 202: checkcast a/pF
      // 205: astore 24
      // 207: aload 24
      // 209: iload 19
      // 20b: ifne 236
      // 20e: ldc2_w -7429323519362807470
      // 211: lload 1
      // 212: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: ifeq 244
      // 21a: goto 227
      // 21d: ldc2_w -7429282161715155978
      // 220: lload 1
      // 221: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: aload 24
      // 229: goto 236
      // 22c: ldc2_w -7429282161715155978
      // 22f: lload 1
      // 230: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: athrow
      // 236: ldc2_w -7430409102653820902
      // 239: lload 1
      // 23a: invokedynamic w (Ljava/lang/Object;JJ)Ljava/lang/Runnable; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: invokeinterface java/lang/Runnable.run ()V 1
      // 244: goto 25b
      // 247: astore 24
      // 249: aload 20
      // 24b: aload 24
      // 24d: ldc2_w -7430771528531371190
      // 250: lload 1
      // 251: invokedynamic ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: checkcast java/lang/RuntimeException
      // 259: astore 20
      // 25b: iinc 23 1
      // 25e: iload 19
      // 260: ifeq 1e4
      // 263: aload 0
      // 264: getfield a/yT.S La/iV;
      // 267: lload 3
      // 268: bipush 1
      // 269: anewarray 4
      // 26c: dup_x2
      // 26d: dup_x2
      // 26e: pop
      // 26f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 272: bipush 0
      // 273: swap
      // 274: aastore
      // 275: ldc2_w -7429009055365604748
      // 278: lload 1
      // 279: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: aload 0
      // 27f: getfield a/yT.b Ljava/util/List;
      // 282: lload 13
      // 284: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/yT.lambda$commit$0 (JLa/pF;)Z, (La/pF;)Z ]
      // 289: invokeinterface java/util/List.removeIf (Ljava/util/function/Predicate;)Z 2
      // 28e: pop
      // 28f: bipush 0
      // 290: istore 21
      // 292: iload 21
      // 294: aload 0
      // 295: getfield a/yT.l Ljava/util/List;
      // 298: invokeinterface java/util/List.size ()I 1
      // 29d: if_icmpge 2fc
      // 2a0: aload 0
      // 2a1: getfield a/yT.l Ljava/util/List;
      // 2a4: iload 21
      // 2a6: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 2ab: checkcast a/HQ
      // 2ae: astore 22
      // 2b0: iload 19
      // 2b2: aload 22
      // 2b4: lload 9
      // 2b6: bipush 1
      // 2b7: anewarray 4
      // 2ba: dup_x2
      // 2bb: dup_x2
      // 2bc: pop
      // 2bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c0: bipush 0
      // 2c1: swap
      // 2c2: aastore
      // 2c3: ldc2_w -7430487892297768556
      // 2c6: lload 1
      // 2c7: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: aload 22
      // 2ce: sipush 21084
      // 2d1: ldc2_w 5828502497062884439
      // 2d4: lload 1
      // 2d5: lxor
      // 2d6: invokedynamic w (IJ)I bsm=a/yT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: ldc2_w -7429688016150907543
      // 2de: lload 1
      // 2df: invokedynamic Ä (Ljava/lang/Object;ZJJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: ifne 316
      // 2e7: iinc 21 1
      // 2ea: iload 19
      // 2ec: ifeq 292
      // 2ef: goto 2fc
      // 2f2: ldc2_w -7429282161715155978
      // 2f5: lload 1
      // 2f6: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: athrow
      // 2fc: aload 0
      // 2fd: getfield a/yT.l Ljava/util/List;
      // 300: invokeinterface java/util/List.clear ()V 1
      // 305: aload 0
      // 306: sipush 21084
      // 309: ldc2_w 5828502497062884439
      // 30c: lload 1
      // 30d: lxor
      // 30e: invokedynamic w (IJ)I bsm=a/yT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: putfield a/yT.Q Z
      // 316: goto 3d1
      // 319: astore 25
      // 31b: aload 0
      // 31c: getfield a/yT.S La/iV;
      // 31f: lload 3
      // 320: bipush 1
      // 321: anewarray 4
      // 324: dup_x2
      // 325: dup_x2
      // 326: pop
      // 327: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32a: bipush 0
      // 32b: swap
      // 32c: aastore
      // 32d: ldc2_w -7429009055365604748
      // 330: lload 1
      // 331: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 336: aload 0
      // 337: getfield a/yT.b Ljava/util/List;
      // 33a: lload 13
      // 33c: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/yT.lambda$commit$0 (JLa/pF;)Z, (La/pF;)Z ]
      // 341: invokeinterface java/util/List.removeIf (Ljava/util/function/Predicate;)Z 2
      // 346: pop
      // 347: bipush 0
      // 348: istore 26
      // 34a: iload 26
      // 34c: aload 0
      // 34d: getfield a/yT.l Ljava/util/List;
      // 350: invokeinterface java/util/List.size ()I 1
      // 355: if_icmpge 3b4
      // 358: aload 0
      // 359: getfield a/yT.l Ljava/util/List;
      // 35c: iload 26
      // 35e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 363: checkcast a/HQ
      // 366: astore 27
      // 368: iload 19
      // 36a: aload 27
      // 36c: lload 9
      // 36e: bipush 1
      // 36f: anewarray 4
      // 372: dup_x2
      // 373: dup_x2
      // 374: pop
      // 375: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 378: bipush 0
      // 379: swap
      // 37a: aastore
      // 37b: ldc2_w -7430487892297768556
      // 37e: lload 1
      // 37f: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: aload 27
      // 386: sipush 21084
      // 389: ldc2_w 5828502497062884439
      // 38c: lload 1
      // 38d: lxor
      // 38e: invokedynamic w (IJ)I bsm=a/yT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: ldc2_w -7429688016150907543
      // 396: lload 1
      // 397: invokedynamic Ä (Ljava/lang/Object;ZJJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: ifne 3ce
      // 39f: iinc 26 1
      // 3a2: iload 19
      // 3a4: ifeq 34a
      // 3a7: goto 3b4
      // 3aa: ldc2_w -7429282161715155978
      // 3ad: lload 1
      // 3ae: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: athrow
      // 3b4: aload 0
      // 3b5: getfield a/yT.l Ljava/util/List;
      // 3b8: invokeinterface java/util/List.clear ()V 1
      // 3bd: aload 0
      // 3be: sipush 21084
      // 3c1: ldc2_w 5828502497062884439
      // 3c4: lload 1
      // 3c5: lxor
      // 3c6: invokedynamic w (IJ)I bsm=a/yT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cb: putfield a/yT.Q Z
      // 3ce: aload 25
      // 3d0: athrow
      // 3d1: aload 20
      // 3d3: iload 19
      // 3d5: ifne 3ea
      // 3d8: ifnull 3eb
      // 3db: goto 3e8
      // 3de: ldc2_w -7429282161715155978
      // 3e1: lload 1
      // 3e2: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: athrow
      // 3e8: aload 20
      // 3ea: athrow
      // 3eb: return
      // try (125 -> 158): 158 java/lang/RuntimeException
      // try (93 -> 102): 102 java/lang/RuntimeException
      // try (91 -> 96): 97 java/lang/RuntimeException
      // try (78 -> 86): 87 java/lang/RuntimeException
      // try (76 -> 80): 81 java/lang/RuntimeException
      // try (59 -> 71): 71 java/lang/RuntimeException
      // try (56 -> 61): 62 java/lang/RuntimeException
      // try (195 -> 210): 214 java/lang/RuntimeException
      // try (195 -> 210): 226 null
      // try (214 -> 222): 226 null
      // try (226 -> 227): 226 null
      // try (252 -> 262): 263 java/lang/RuntimeException
      // try (249 -> 256): 257 java/lang/RuntimeException
      // try (241 -> 271): 272 java/lang/RuntimeException
      // try (115 -> 283): 361 null
      // try (317 -> 345): 346 java/lang/RuntimeException
      // try (361 -> 362): 361 null
      // try (396 -> 424): 425 java/lang/RuntimeException
      // try (441 -> 445): 446 java/lang/RuntimeException
   }

   public void K() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/yT.a J
      // 003: ldc2_w 47256791797656
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w 61724798441765
      // 00d: lxor
      // 00e: lstore 3
      // 00f: pop2
      // 010: ldc2_w -1058551851821982523
      // 013: lload 1
      // 014: invokedynamic ï (JJ)Z bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: aload 0
      // 01a: lload 3
      // 01b: bipush 1
      // 01c: anewarray 4
      // 01f: dup_x2
      // 020: dup_x2
      // 021: pop
      // 022: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 025: bipush 0
      // 026: swap
      // 027: aastore
      // 028: ldc2_w -1059777695356558662
      // 02b: lload 1
      // 02c: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: istore 5
      // 033: aload 0
      // 034: getfield a/yT.y Z
      // 037: dup
      // 038: istore 7
      // 03a: iload 5
      // 03c: ifeq 083
      // 03f: ifeq 066
      // 042: goto 04f
      // 045: ldc2_w -1059559025202560424
      // 048: lload 1
      // 049: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: iload 7
      // 051: sipush 25706
      // 054: ldc2_w 2776457501690252238
      // 057: lload 1
      // 058: lxor
      // 059: invokedynamic w (IJ)I bsm=a/yT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: ixor
      // 05f: istore 8
      // 061: iload 5
      // 063: ifne 1a2
      // 066: iload 7
      // 068: sipush 13531
      // 06b: ldc2_w 1406361321448217468
      // 06e: lload 1
      // 06f: lxor
      // 070: invokedynamic w (IJ)I bsm=a/yT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: ixor
      // 076: goto 083
      // 079: ldc2_w -1059559025202560424
      // 07c: lload 1
      // 07d: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: istore 8
      // 085: iload 5
      // 087: ifne 1a2
      // 08a: return
      // 08b: ldc2_w -1059559025202560424
      // 08e: lload 1
      // 08f: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 0
      // 096: getfield a/yT.Q Z
      // 099: iload 5
      // 09b: ifeq 0d8
      // 09e: dup
      // 09f: istore 7
      // 0a1: ifeq 0bb
      // 0a4: iload 7
      // 0a6: sipush 32709
      // 0a9: ldc2_w 3529199964705378407
      // 0ac: lload 1
      // 0ad: lxor
      // 0ae: invokedynamic w (IJ)I bsm=a/yT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ixor
      // 0b4: istore 8
      // 0b6: iload 5
      // 0b8: ifne 1a2
      // 0bb: iload 7
      // 0bd: sipush 8136
      // 0c0: ldc2_w 4795712758993563755
      // 0c3: lload 1
      // 0c4: lxor
      // 0c5: invokedynamic w (IJ)I bsm=a/yT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ixor
      // 0cb: goto 0d8
      // 0ce: ldc2_w -1059559025202560424
      // 0d1: lload 1
      // 0d2: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: istore 8
      // 0da: iload 5
      // 0dc: ifne 1a2
      // 0df: new java/lang/IllegalStateException
      // 0e2: dup
      // 0e3: aconst_null
      // 0e4: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 0e7: athrow
      // 0e8: aload 0
      // 0e9: sipush 31257
      // 0ec: ldc2_w 3111963553494619583
      // 0ef: lload 1
      // 0f0: lxor
      // 0f1: invokedynamic w (IJ)I bsm=a/yT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: putfield a/yT.y Z
      // 0f9: aload 0
      // 0fa: getfield a/yT.u Ljava/util/List;
      // 0fd: invokeinterface java/util/List.size ()I 1
      // 102: bipush 1
      // 103: isub
      // 104: istore 6
      // 106: iload 6
      // 108: iflt 13c
      // 10b: iload 5
      // 10d: ifeq 13f
      // 110: aload 0
      // 111: getfield a/yT.u Ljava/util/List;
      // 114: iload 6
      // 116: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 11b: checkcast a/Uj
      // 11e: ldc2_w -1060565727700040811
      // 121: lload 1
      // 122: invokedynamic ú (Ljava/lang/Object;JJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: iload 5
      // 129: iinc 6 -1
      // 12c: ifne 106
      // 12f: goto 13c
      // 132: ldc2_w -1059559025202560424
      // 135: lload 1
      // 136: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: bipush 0
      // 13d: istore 6
      // 13f: iload 6
      // 141: aload 0
      // 142: getfield a/yT.l Ljava/util/List;
      // 145: invokeinterface java/util/List.size ()I 1
      // 14a: if_icmpge 198
      // 14d: aload 0
      // 14e: getfield a/yT.l Ljava/util/List;
      // 151: iload 6
      // 153: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 158: checkcast a/HQ
      // 15b: sipush 21084
      // 15e: ldc2_w 5828594365224025593
      // 161: lload 1
      // 162: lxor
      // 163: invokedynamic w (IJ)I bsm=a/yT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ldc2_w -1059997863025222457
      // 16b: lload 1
      // 16c: invokedynamic Ä (Ljava/lang/Object;ZJJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: iload 5
      // 173: ifeq 1a1
      // 176: goto 183
      // 179: ldc2_w -1059559025202560424
      // 17c: lload 1
      // 17d: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: iinc 6 1
      // 186: iload 5
      // 188: ifne 13f
      // 18b: goto 198
      // 18e: ldc2_w -1059559025202560424
      // 191: lload 1
      // 192: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: aload 0
      // 199: getfield a/yT.l Ljava/util/List;
      // 19c: invokeinterface java/util/List.clear ()V 1
      // 1a1: return
      // 1a2: iload 8
      // 1a4: iload 7
      // 1a6: ixor
      // 1a7: sipush 13531
      // 1aa: ldc2_w 1406361321448217468
      // 1ad: lload 1
      // 1ae: lxor
      // 1af: invokedynamic w (IJ)I bsm=a/yT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ixor
      // 1b5: tableswitch 31 0 3 -288 -214 -299 -205
      // 1d4: aconst_null
      // 1d5: athrow
      // try (32 -> 35): 36 java/lang/RuntimeException
      // try (48 -> 57): 58 java/lang/RuntimeException
      // try (63 -> 66): 66 java/lang/RuntimeException
      // try (85 -> 94): 95 java/lang/RuntimeException
      // try (122 -> 135): 136 java/lang/RuntimeException
      // try (142 -> 162): 163 java/lang/RuntimeException
      // try (147 -> 170): 171 java/lang/RuntimeException
   }

   public boolean d() {
      return this.y;
   }

   long a(Object[] var1) {
      return this.t;
   }

   long S(Object[] var1) {
      return this.w++;
   }

   void F(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      b<"ú">(this.N, 632961312892877405L, var2);
   }

   void Y(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 131860087939237L;

      try {
         b<"ú">(this, new Object[]{var4}, -7588279789064407545L, var2);
         if (!this.z.isEmpty()) {
            throw new IllegalStateException((String)null);
         }
      } catch (RuntimeException var6) {
         throw b<"ï">(var6, -7587180417146919513L, var2);
      }
   }

   void Q(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 37923049048908L;

      try {
         b<"ú">(this, new Object[]{var4}, -6691236805333569325L, var2);
         if (this.y) {
            throw new IllegalStateException((String)null);
         }
      } catch (RuntimeException var6) {
         throw b<"ï">(var6, -6691598144703082447L, var2);
      }
   }

   void o(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 88201459424439L;

      try {
         b<"ú">(this, new Object[]{var4}, -4517863615712076261L, var2);
         if (this.Q) {
            throw new IllegalStateException((String)null);
         }
      } catch (RuntimeException var6) {
         throw b<"ï">(var6, -4517222721119178148L, var2);
      }
   }

   void I(Object[] param1) {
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
      // 04: checkcast a/VR
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic a/yT.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w 137541057596488
      // 1e: lxor
      // 1f: lstore 5
      // 21: pop2
      // 22: ldc2_w -5487227385526231469
      // 25: lload 3
      // 26: invokedynamic ï (JJ)Z bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: istore 7
      // 2d: aload 0
      // 2e: iload 7
      // 30: ifeq 7f
      // 33: getfield a/yT.Q Z
      // 36: ifne 71
      // 39: goto 46
      // 3c: ldc2_w -5486079378682658610
      // 3f: lload 3
      // 40: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 0
      // 47: lload 5
      // 49: bipush 1
      // 4a: anewarray 4
      // 4d: dup_x2
      // 4e: dup_x2
      // 4f: pop
      // 50: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53: bipush 0
      // 54: swap
      // 55: aastore
      // 56: ldc2_w -5485651262587636658
      // 59: lload 3
      // 5a: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: iload 7
      // 61: ifne 99
      // 64: goto 71
      // 67: ldc2_w -5486079378682658610
      // 6a: lload 3
      // 6b: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: aload 0
      // 72: goto 7f
      // 75: ldc2_w -5486079378682658610
      // 78: lload 3
      // 79: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: getfield a/yT.M La/VR;
      // 82: aload 2
      // 83: if_acmpeq 99
      // 86: new java/lang/IllegalStateException
      // 89: dup
      // 8a: aconst_null
      // 8b: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 8e: athrow
      // 8f: ldc2_w -5486079378682658610
      // 92: lload 3
      // 93: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: return
      // try (27 -> 32): 33 java/lang/RuntimeException
      // try (30 -> 53): 54 java/lang/RuntimeException
      // try (37 -> 59): 60 java/lang/RuntimeException
      // try (64 -> 72): 72 java/lang/RuntimeException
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
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/HQ
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/yT.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w 90960118592157
      // 1e: lxor
      // 1f: lstore 5
      // 21: dup2
      // 22: ldc2_w 133547668092360
      // 25: lxor
      // 26: lstore 7
      // 28: pop2
      // 29: ldc2_w 7274686856597736886
      // 2c: lload 3
      // 2d: invokedynamic ï (JJ)Z bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: istore 9
      // 34: aload 0
      // 35: iload 9
      // 37: ifne 5b
      // 3a: getfield a/yT.Q Z
      // 3d: ifeq ab
      // 40: goto 4d
      // 43: ldc2_w 7276404820920670185
      // 46: lload 3
      // 47: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: goto 5b
      // 51: ldc2_w 7276404820920670185
      // 54: lload 3
      // 55: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: dup
      // 5c: getfield a/yT.t J
      // 5f: lconst_1
      // 60: ladd
      // 61: putfield a/yT.t J
      // 64: lconst_0
      // 65: lload 3
      // 66: lcmp
      // 67: ifgt c4
      // 6a: iload 9
      // 6c: aload 2
      // 6d: dup
      // 6e: ldc2_w 7277643341426278355
      // 71: lload 3
      // 72: invokedynamic w (Ljava/lang/Object;JJ)J bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: lconst_1
      // 78: ladd
      // 79: ldc2_w 7277643341426278355
      // 7c: lload 3
      // 7d: invokedynamic Ä (Ljava/lang/Object;JJJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: aload 2
      // 83: aload 0
      // 84: getfield a/yT.O J
      // 87: lload 5
      // 89: bipush 2
      // 8a: anewarray 4
      // 8d: dup_x2
      // 8e: dup_x2
      // 8f: pop
      // 90: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 93: bipush 1
      // 94: swap
      // 95: aastore
      // 96: dup_x2
      // 97: dup_x2
      // 98: pop
      // 99: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9c: bipush 0
      // 9d: swap
      // 9e: aastore
      // 9f: ldc2_w 7277764300352974936
      // a2: lload 3
      // a3: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: ifeq d1
      // ab: aload 2
      // ac: lload 7
      // ae: bipush 1
      // af: anewarray 4
      // b2: dup_x2
      // b3: dup_x2
      // b4: pop
      // b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b8: bipush 0
      // b9: swap
      // ba: aastore
      // bb: ldc2_w 7276424948516293053
      // be: lload 3
      // bf: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: goto d1
      // c7: ldc2_w 7276404820920670185
      // ca: lload 3
      // cb: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: athrow
      // d1: return
      // try (31 -> 36): 37 java/lang/RuntimeException
      // try (34 -> 42): 43 java/lang/RuntimeException
      // try (47 -> 105): 106 java/lang/RuntimeException
   }

   void v(Object[] param1) {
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
      // 0e: checkcast a/HQ
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/yT.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: ldc2_w 6531412142480111406
      // 1c: lload 3
      // 1d: invokedynamic ï (JJ)Z bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: istore 5
      // 24: iload 5
      // 26: aload 0
      // 27: dup
      // 28: getfield a/yT.t J
      // 2b: lconst_1
      // 2c: ladd
      // 2d: putfield a/yT.t J
      // 30: ifeq 80
      // 33: aload 2
      // 34: lload 3
      // 35: lconst_0
      // 36: lcmp
      // 37: iflt 5f
      // 3a: ldc2_w 6530599343678289708
      // 3d: lload 3
      // 3e: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ifeq 5e
      // 46: goto 53
      // 49: ldc2_w 6530440056889190835
      // 4c: lload 3
      // 4d: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: return
      // 54: ldc2_w 6530440056889190835
      // 57: lload 3
      // 58: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 2
      // 5f: sipush 31257
      // 62: ldc2_w 3111866752009567828
      // 65: lload 3
      // 66: lxor
      // 67: invokedynamic w (IJ)I bsm=a/yT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: ldc2_w 6530599343678289708
      // 6f: lload 3
      // 70: invokedynamic Ä (Ljava/lang/Object;ZJJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: aload 0
      // 76: getfield a/yT.l Ljava/util/List;
      // 79: aload 2
      // 7a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 7f: pop
      // 80: return
      // try (21 -> 38): 39 java/lang/RuntimeException
      // try (29 -> 44): 44 java/lang/RuntimeException
   }

   void K(Object[] var1) {
      long var2 = (Long)var1[0];
      VR var4 = (VR)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 1307347486196L;
      b<"ú">(this.S, new Object[]{var4, var5}, 5437102153959471842L, var2);
   }

   void m(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      long var6 = var3 ^ 125526285645306L;
      this.b.add(new pF(var6, (Uj)var1[0], (Runnable)var1[2]));
   }

   void X(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast a/Uj
      // 012: astore 2
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 3
      // 01d: dup
      // 01e: bipush 2
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 5
      // 028: pop
      // 029: iload 4
      // 02b: i2l
      // 02c: bipush 32
      // 02e: lshl
      // 02f: iload 5
      // 031: i2l
      // 032: bipush 48
      // 034: lshl
      // 035: bipush 32
      // 037: lushr
      // 038: lor
      // 039: iload 3
      // 03a: i2l
      // 03b: bipush 48
      // 03d: lshl
      // 03e: bipush 48
      // 040: lushr
      // 041: lor
      // 042: getstatic a/yT.a J
      // 045: lxor
      // 046: lstore 6
      // 048: ldc2_w 1185843845701597494
      // 04b: lload 6
      // 04d: invokedynamic ï (JJ)Z bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: aload 0
      // 053: getfield a/yT.b Ljava/util/List;
      // 056: invokeinterface java/util/List.size ()I 1
      // 05b: bipush 1
      // 05c: isub
      // 05d: istore 9
      // 05f: istore 8
      // 061: iload 9
      // 063: iflt 122
      // 066: aload 0
      // 067: iload 4
      // 069: iflt 0a9
      // 06c: iload 8
      // 06e: ifne 0a9
      // 071: getfield a/yT.b Ljava/util/List;
      // 074: iload 9
      // 076: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 07b: checkcast a/pF
      // 07e: ldc2_w 1187278169182945362
      // 081: lload 6
      // 083: invokedynamic w (Ljava/lang/Object;JJ)La/Uj; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: aload 2
      // 089: if_acmpne 11a
      // 08c: goto 09a
      // 08f: ldc2_w 1187521173227627369
      // 092: lload 6
      // 094: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: aload 0
      // 09b: goto 0a9
      // 09e: ldc2_w 1187521173227627369
      // 0a1: lload 6
      // 0a3: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: iload 8
      // 0ab: ifne 119
      // 0ae: getfield a/yT.Q Z
      // 0b1: ifeq 100
      // 0b4: goto 0c2
      // 0b7: ldc2_w 1187521173227627369
      // 0ba: lload 6
      // 0bc: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: aload 0
      // 0c3: getfield a/yT.b Ljava/util/List;
      // 0c6: iload 9
      // 0c8: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0cd: checkcast a/pF
      // 0d0: sipush 21084
      // 0d3: ldc2_w 5828519009741937864
      // 0d6: lload 6
      // 0d8: lxor
      // 0d9: invokedynamic w (IJ)I bsm=a/yT.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ldc2_w 1187457802256400845
      // 0e1: lload 6
      // 0e3: invokedynamic Ä (Ljava/lang/Object;ZJJ)V bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: iload 4
      // 0ea: ifle 11d
      // 0ed: iload 8
      // 0ef: ifeq 11a
      // 0f2: goto 100
      // 0f5: ldc2_w 1187521173227627369
      // 0f8: lload 6
      // 0fa: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: aload 0
      // 101: getfield a/yT.b Ljava/util/List;
      // 104: iload 9
      // 106: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
      // 10b: goto 119
      // 10e: ldc2_w 1187521173227627369
      // 111: lload 6
      // 113: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: pop
      // 11a: iinc 9 -1
      // 11d: iload 8
      // 11f: ifeq 061
      // 122: iload 4
      // 124: ifle 066
      // 127: return
      // try (58 -> 72): 73 java/lang/RuntimeException
      // try (63 -> 78): 79 java/lang/RuntimeException
      // try (83 -> 87): 88 java/lang/RuntimeException
      // try (85 -> 109): 110 java/lang/RuntimeException
      // try (92 -> 118): 119 java/lang/RuntimeException
   }

   void k(Object[] var1) {
      this.u.remove(var1[0]);
   }

   void J(Object[] var1) {
      this.z.add((V5)var1[0]);
   }

   void l(Object[] var1) {
      this.z.removeLast();
   }

   boolean w(Object[] param1) {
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
      // 0e: checkcast a/HQ
      // 11: astore 2
      // 12: pop
      // 13: getstatic a/yT.a J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w 53927390612513
      // 1e: lxor
      // 1f: lstore 5
      // 21: pop2
      // 22: ldc2_w 365455245827860632
      // 25: lload 3
      // 26: invokedynamic ï (JJ)Z bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: istore 7
      // 2d: aload 0
      // 2e: getfield a/yT.z Ljava/util/List;
      // 31: invokeinterface java/util/List.isEmpty ()Z 1
      // 36: iload 7
      // 38: ifeq 98
      // 3b: ifne 97
      // 3e: goto 4b
      // 41: ldc2_w 366673387444041221
      // 44: lload 3
      // 45: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 0
      // 4c: getfield a/yT.z Ljava/util/List;
      // 4f: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 54: checkcast a/V5
      // 57: lload 5
      // 59: aload 2
      // 5a: bipush 2
      // 5b: anewarray 4
      // 5e: dup_x1
      // 5f: swap
      // 60: bipush 1
      // 61: swap
      // 62: aastore
      // 63: dup_x2
      // 64: dup_x2
      // 65: pop
      // 66: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 69: bipush 0
      // 6a: swap
      // 6b: aastore
      // 6c: ldc2_w 366184043029403202
      // 6f: lload 3
      // 70: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: iload 7
      // 77: ifeq 98
      // 7a: goto 87
      // 7d: ldc2_w 366673387444041221
      // 80: lload 3
      // 81: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: ifeq 9b
      // 8a: goto 97
      // 8d: ldc2_w 366673387444041221
      // 90: lload 3
      // 91: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=a/yT.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: bipush 1
      // 98: goto 9c
      // 9b: bipush 0
      // 9c: ireturn
      // try (27 -> 33): 34 java/lang/RuntimeException
      // try (32 -> 63): 64 java/lang/RuntimeException
      // try (38 -> 69): 70 java/lang/RuntimeException
   }

   public static void O(int[] var0) {
      q = var0;
   }

   public static int[] z() {
      return q;
   }

   static {
      long var14 = a ^ 113103555719191L;
      a();
      if (b<"ï">(-3546888473280840502L, var14) == null) {
         b<"ï">(new int[4], -3547188948036686178L, var14);
      }

      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("§G<ªC×ô¨Y\u0007\u000fV\u0094¶6ï".getBytes("ISO-8859-1"));
      String var22 = a(var13).intern();
      int var10001 = -1;
      c = var22;
      f = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[8];
      int var3 = 0;
      String var4 = "né\u001eÔ\u009dÙù¸\u0011À2húÜ^t\u008fÞ<Cc\u0003\u0013\u00050Òi=\u008eðNÈïÏ\u0015wÖ\u008eµ²Ï\u008eBõã\u0096\u007f0";
      int var5 = "né\u001eÔ\u009dÙù¸\u0011À2húÜ^t\u008fÞ<Cc\u0003\u0013\u00050Òi=\u008eðNÈïÏ\u0015wÖ\u008eµ²Ï\u008eBõã\u0096\u007f0".length();
      byte var2 = 0;

      label33:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     d = var6;
                     e = new ConcurrentHashMap();
                     G = a<"w">(13493, var14 ^ 4749306746958718106L);
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label33;
                  }

                  var4 = "àq\u0016w B\u001aÄÞ§ß~uI\u0083h";
                  var5 = "àq\u0016w B\u001aÄÞ§ß~uI\u0083h".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
      }
   }

   private static RuntimeException a(RuntimeException var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24288;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/yT", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/yT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 6;
         case 1 -> 22;
         case 2 -> 40;
         case 3 -> 15;
         case 4 -> 41;
         case 5 -> 63;
         case 6 -> 43;
         case 7 -> 31;
         case 8 -> 24;
         case 9 -> 7;
         case 10 -> 16;
         case 11 -> 55;
         case 12 -> 28;
         case 13 -> 30;
         case 14 -> 5;
         case 15 -> 12;
         case 16 -> 0;
         case 17 -> 32;
         case 18 -> 14;
         case 19 -> 13;
         case 20 -> 45;
         case 21 -> 47;
         case 22 -> 53;
         case 23 -> 17;
         case 24 -> 36;
         case 25 -> 33;
         case 26 -> 62;
         case 27 -> 39;
         case 28 -> 19;
         case 29 -> 38;
         case 30 -> 21;
         case 31 -> 37;
         case 32 -> 58;
         case 33 -> 44;
         case 34 -> 59;
         case 35 -> 3;
         case 36 -> 1;
         case 37 -> 25;
         case 38 -> 29;
         case 39 -> 26;
         case 40 -> 20;
         case 41 -> 54;
         case 42 -> 8;
         case 43 -> 52;
         case 44 -> 10;
         case 45 -> 18;
         case 46 -> 56;
         case 47 -> 11;
         case 48 -> 42;
         case 49 -> 60;
         case 50 -> 4;
         case 51 -> 27;
         case 52 -> 34;
         case 53 -> 2;
         case 54 -> 61;
         case 55 -> 49;
         case 56 -> 46;
         case 57 -> 23;
         case 58 -> 57;
         case 59 -> 50;
         case 60 -> 35;
         case 61 -> 48;
         case 62 -> 51;
         default -> 9;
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
      g[0] = "3\u0000\u001e<";
      g[1] = boolean.class;
      h[1] = "java/lang/Boolean";
      g[2] = "\u0003<9\u0018";
      g[3] = "J\u001c{`\t\u001f?<po\u0018P^2{d\u001c\n*";
      g[4] = void.class;
      h[4] = "java/lang/Void";
      g[5] = "Fcc\"8tMlrmDmBv|.s]Tap3bqCl";
      g[6] = "\u000e\u0015$\\";
      g[7] = "v\u007f #";
      g[8] = "\u0014l";
      g[9] = "Jf";
      g[10] = "Ii \u0011";
      g[11] = "I7x\b)]<\u0017s\u00078\u0012]\u0019x\f<H)";
      g[12] = "#Fs>GxVfx1V77hs:RmC";
      g[13] = "\u0016y0m^YcY;bO\u0016\u0002W0iKLv";
      g[14] = long.class;
      h[14] = "java/lang/Long";
      g[15] = "\u00139\n\u0007*\u001df\u0019\u0001\b;R\u0007\u0017\n\u0003?\bs";
      g[16] = "\u0004x\u001d(yqqX\u0016'h>\u0010V\u001d,ldd";
      g[17] = "{jHH";
      g[18] = "\u00063\u0002[\\7s\u0013\tTMx\u0012\u001d\u0002_I\"f";
      g[19] = "\u0002,m4(\u0014w\ff;9[\u0016\u0002m0=\u0001b";
      g[20] = "'B:i";
      g[21] = "=Nf%";
      g[22] = "&tS:1d-{BuK`>zR:}d)";
      g[23] = "\u000fvvt)]zV}{8\u0012\u001bXvp<Ho";
      g[24] = "wM3PS\u000b\u0002m8_BDcc3TF\u001e\u0017";
      g[25] = "I5L]+\u0005B:]\u0012W\u001cM:[^i\f";
      g[26] = "`d,\\.\u001d\u0015D'S?RtJ,X;\b\u0000";
      g[27] = "*z5SqS_Z>\\`\u001c>T5WdFJ";
      g[28] = "\u0006<pz";
      g[29] = ",\n|~\u0016LY*wq\u0007\u00038$|z\u0003YL";
      g[30] = "\u0004\u0019w&JB\u000f\u0016fi+L\u0004\u001db3";
      g[31] = "~qsqJ.ro3\u007f,yB+tu\u0015s?h$tE\u001f";
      g[32] = "k\u0000\u0004\u0016yE'H\u0006d\b78WT\u000f#^bFZ]C\r*Q\u000f]9\\!\b\bd";
      g[33] = "vD\u0012\"/=:\f\u0010PTO\u007fF\u001aiy2<\u0016\u001b9";
      g[34] = "As\u0002Za\u0002\u0014d\u000b@\u001b=xi\u0007\u000ep\f\u00113\u0016\u0000\"lB{\u0001U\"\u0016\u0013pXR\u001b";
      g[35] = "w\u0015\\i}D\"\u0002Us\u0007mNRRf7[~\u001d\bq|*t\u001d_f>P%\u0016\u0006a\u0007";
      g[36] = "(\r\u000f~\u0017\u0003q\u0007\u001ef}#\u0015Q\u00061\u001f\u0018$]\u0018q\u0011";
      g[37] = "\u001b_3sN?\u001d\n>r,\u001fpV6uG6\u0019\f'{\u0015V\u001dU<%\u00160\u0001G!*,";
      g[38] = "s5{q\u000f}*?jieONl+e\\l3/{d\f";
      g[39] = "D\u0000YjA\u0001\u0011\u0017Pp;\u0006}BKeY\u0000\u001c\b\u0003yEoF\u0001VbT\u000e\fIJ~;";
      g[40] = "3}VR!e5([SCQXtST(l1.BZz\fbfU\u000fzv3m\f\bC";
      g[41] = "D\u0011\u0010iX\u0011H\u000fPg>QxH\\b[\u0019\u0002\u0019W;\\ ";
      g[42] = "e\r\u0002'cv~\u0001\n!Rs\u0007F\ts7%}\u0017\u0002*0\u001c";
      g[43] = "q\u0010n\u000b1\u000fwEc\nS*\u001a\u0019k\r8\u0006sCz\u0003jf \u000bmVj\u001cq\u00004QS";
      g[44] = "\u0001:d\nP'T-m\u0010*\u00108 a^A)QzpP\u0013I\u00022g\u0005\u00133S9>\u0002*";
      g[45] = "P\b\u007f\u001a\u000ea\u0005\u001fv\u0000thi\u0012zN\u001fo\u0000Hk@M\u000fS\u0000|\u0015Mu\u0002\u000b%\u0012t";
      g[46] = "W?Jj\nOTj\u0000:xNh3_8\u0013O\u0001iN6A/QjV?\u0014R\u0012:Wox";
      g[47] = "-\u00076p@3x\u0010?j:/\u0014@8\u007f\n,$\u000fbhA]";
      g[48] = "2B\u0018kjwgU\u0011q\u0010W\u000bX\u001d?{yb\u0002\f1)\u00191J\u001bd)c`ABc\u0010";
      g[49] = "A\u0018VC \u0006\rPT1Tt@]TCk\u001f\u0001K\u0001R";
      g[50] = "Em->yY\u001245dE\u001e(`!b~\u0018Bq.|.dFs:?9\u000eW|$oE\nUhgx/\u001bZv7\u0004";
      g[51] = "\u0004Ker5sH\u0003g\u0000u\u0001W\u001c5koh\r\r;9\u000f;E\u001an9ujNCi\u0000";
      g[52] = "(1W\u001c\"A$/\u0017\u0012D\u001d\u0014kP\u0018}\u001ci(\u0000\u0019-p";
      g[53] = "rD{-\u000b\u001dnVf\"1:\u001fGq}Z\u001bv\u001d`s\b{%Uw&\b\u0001t^.!1";
      g[54] = "Y\r\nB\nD\u0015E\b0q6\nZZ[P_PKT\t0\f\u0018\\\u0001\tJ]\u0013\u0005\u00060";
      g[55] = "fg*.|6?m;6\u0016*[g=-m{6h*>i";
      g[56] = "q4aC\u0013twalBq_\u001a=dE\u001a}sguKH\u001d#dmB\u001d``4l\u0012q";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, yT.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(2173953653067366L, 0L);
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
      Object var5 = g[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(2173953653067366L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(2173953653067366L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'w' && var8 != 196 && var8 != 245 && var8 != 212) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 239) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'w') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/yT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
