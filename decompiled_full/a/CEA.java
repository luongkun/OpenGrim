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
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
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

public class CEA {
   private static final CFO M;
   private static final CFO c;
   private static final float R = 0.2F;
   private static final float B = 0.25F;
   private static final float s = 0.01F;
   static final od G;
   static final od L;
   static final od g;
   private static final int[] x;
   private static final Comparator<wy> t;
   private final ZE p;
   private final Map<pV, wy> a = new IdentityHashMap<>();
   private final List<wy> E = new ArrayList<>();
   private final List<wy> u = new ArrayList<>();
   private wi j;
   private PL J;
   private float h;
   private float N;
   private Collection<? extends pV> U = List.of();
   private @Nullable wi V;
   private pD y = od.T;
   private double F = 1.0;
   private boolean W;
   private static final long b = odd.TE(MethodHandles.lookup().lookupClass());
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] i = new Object[12];
   private static final String[] k = new String[12];

   CEA(ZE var1) {
      this.p = var1;
   }

   void p(Object[] var1) {
      this.U = (Collection<? extends pV>)var1[0];
      this.V = (wi)var1[1];
   }

   void o(Object[] var1) {
      this.y = (pD)var1[0];
      this.F = (Double)var1[1];
      this.W = (Boolean)var1[2];
   }

   void j(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 23280318622339L;
      wi var6 = this.V;

      try {
         if (var6 != null) {
            Collection var10002 = this.U;
            this.J(new Object[]{var4, var10002, var6});
         }
      } catch (Pl var7) {
         throw b<"N">(var7, -2240767163555857985L, var2);
      }
   }

   void J(Object[] param1) {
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
      // 004: checkcast a/wi
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 4
      // 013: pop
      // 014: getstatic a/CEA.b J
      // 017: lload 4
      // 019: lxor
      // 01a: lstore 4
      // 01c: lload 4
      // 01e: dup2
      // 01f: ldc2_w 19698002500470
      // 022: lxor
      // 023: lstore 6
      // 025: dup2
      // 026: ldc2_w 61133644839670
      // 029: lxor
      // 02a: lstore 8
      // 02c: dup2
      // 02d: ldc2_w 36958558547491
      // 030: lxor
      // 031: lstore 10
      // 033: pop2
      // 034: ldc2_w 3999983808644137066
      // 037: lload 4
      // 039: invokedynamic N (JJ)Ljava/lang/String; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: astore 12
      // 040: aload 2
      // 041: aload 0
      // 042: getfield a/CEA.j La/wi;
      // 045: if_acmpeq 063
      // 048: aload 0
      // 049: aload 2
      // 04a: putfield a/CEA.j La/wi;
      // 04d: aload 0
      // 04e: aload 2
      // 04f: invokestatic a/PL.C (La/wi;)La/PL;
      // 052: putfield a/CEA.J La/PL;
      // 055: goto 063
      // 058: ldc2_w 3999831263153057498
      // 05b: lload 4
      // 05d: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: aload 0
      // 064: getfield a/CEA.E Ljava/util/List;
      // 067: invokeinterface java/util/List.clear ()V 1
      // 06c: aload 0
      // 06d: ldc 120.0
      // 06f: putfield a/CEA.h F
      // 072: aload 1
      // 073: bipush 1
      // 074: aaload
      // 075: checkcast java/util/Collection
      // 078: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 07d: astore 13
      // 07f: aload 13
      // 081: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 086: ifeq 2da
      // 089: aload 13
      // 08b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 090: checkcast a/pV
      // 093: astore 14
      // 095: lload 4
      // 097: lconst_1
      // 098: lcmp
      // 099: ifle 0a1
      // 09c: aload 12
      // 09e: ifnonnull 329
      // 0a1: aload 14
      // 0a3: aload 12
      // 0a5: ifnonnull 10b
      // 0a8: goto 0b6
      // 0ab: ldc2_w 3999831263153057498
      // 0ae: lload 4
      // 0b0: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: invokeinterface a/pV.r ()Z 1
      // 0bb: ifeq 109
      // 0be: goto 0cc
      // 0c1: ldc2_w 3999831263153057498
      // 0c4: lload 4
      // 0c6: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: aload 0
      // 0cd: getfield a/CEA.a Ljava/util/Map;
      // 0d0: aload 14
      // 0d2: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0d7: checkcast a/wy
      // 0da: astore 15
      // 0dc: aload 12
      // 0de: lload 4
      // 0e0: lconst_0
      // 0e1: lcmp
      // 0e2: ifle 106
      // 0e5: ifnonnull 104
      // 0e8: aload 15
      // 0ea: ifnull 07f
      // 0ed: goto 0fb
      // 0f0: ldc2_w 3999831263153057498
      // 0f3: lload 4
      // 0f5: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: aload 15
      // 0fd: bipush 0
      // 0fe: anewarray 4
      // 101: invokevirtual a/wy.W ([Ljava/lang/Object;)V
      // 104: aload 12
      // 106: ifnull 07f
      // 109: aload 14
      // 10b: invokeinterface a/pV.L ()Z 1
      // 110: istore 15
      // 112: aload 0
      // 113: getfield a/CEA.a Ljava/util/Map;
      // 116: aload 14
      // 118: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 11d: checkcast a/wy
      // 120: astore 16
      // 122: aload 16
      // 124: ifnonnull 14d
      // 127: iload 15
      // 129: ifne 14d
      // 12c: goto 13a
      // 12f: ldc2_w 3999831263153057498
      // 132: lload 4
      // 134: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: aload 12
      // 13c: ifnull 07f
      // 13f: goto 14d
      // 142: ldc2_w 3999831263153057498
      // 145: lload 4
      // 147: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: aload 14
      // 14f: invokeinterface a/pV.U ()[I 1
      // 154: astore 17
      // 156: ldc2_w 2172998864866274186
      // 159: lload 4
      // 15b: lcmp
      // 15c: ifle 177
      // 15f: aload 17
      // 161: ifnonnull 177
      // 164: aload 12
      // 166: ifnull 07f
      // 169: goto 177
      // 16c: ldc2_w 3999831263153057498
      // 16f: lload 4
      // 171: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: athrow
      // 177: aload 16
      // 179: lload 4
      // 17b: lconst_0
      // 17c: lcmp
      // 17d: iflt 1ba
      // 180: aload 12
      // 182: ifnonnull 1ba
      // 185: ifnonnull 1b1
      // 188: goto 196
      // 18b: ldc2_w 3999831263153057498
      // 18e: lload 4
      // 190: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: new a/wy
      // 199: dup
      // 19a: aload 0
      // 19b: getfield a/CEA.p La/ZE;
      // 19e: invokespecial a/wy.<init> (La/ZE;)V
      // 1a1: astore 16
      // 1a3: aload 0
      // 1a4: getfield a/CEA.a Ljava/util/Map;
      // 1a7: aload 14
      // 1a9: aload 16
      // 1ab: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 1b0: pop
      // 1b1: aload 16
      // 1b3: iload 15
      // 1b5: putfield a/wy.P Z
      // 1b8: aload 16
      // 1ba: getfield a/wy.B La/Le;
      // 1bd: iload 15
      // 1bf: ifeq 1d1
      // 1c2: fconst_1
      // 1c3: goto 1d2
      // 1c6: ldc2_w 3999831263153057498
      // 1c9: lload 4
      // 1cb: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: athrow
      // 1d1: fconst_0
      // 1d2: getstatic a/CEA.M La/CFO;
      // 1d5: invokevirtual a/Le.s (FLa/t;)V
      // 1d8: aload 12
      // 1da: lload 4
      // 1dc: lconst_1
      // 1dd: lcmp
      // 1de: iflt 2d7
      // 1e1: ifnonnull 2d5
      // 1e4: iload 15
      // 1e6: ifne 249
      // 1e9: goto 1f7
      // 1ec: ldc2_w 3999831263153057498
      // 1ef: lload 4
      // 1f1: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: athrow
      // 1f7: aload 16
      // 1f9: aload 12
      // 1fb: ifnonnull 24b
      // 1fe: goto 20c
      // 201: ldc2_w 3999831263153057498
      // 204: lload 4
      // 206: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: athrow
      // 20c: getfield a/wy.B La/Le;
      // 20f: invokevirtual a/Le.K ()Z
      // 212: ifne 249
      // 215: goto 223
      // 218: ldc2_w 3999831263153057498
      // 21b: lload 4
      // 21d: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: athrow
      // 223: aload 16
      // 225: sipush 15548
      // 228: ldc2_w 5669457616887458507
      // 22b: lload 4
      // 22d: lxor
      // 22e: invokedynamic z (IJ)I bsm=a/CEA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: putfield a/wy.O Z
      // 236: aload 12
      // 238: ifnull 07f
      // 23b: goto 249
      // 23e: ldc2_w 3999831263153057498
      // 241: lload 4
      // 243: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: athrow
      // 249: aload 16
      // 24b: aload 0
      // 24c: getfield a/CEA.J La/PL;
      // 24f: aload 16
      // 251: getfield a/wy.U La/CJC;
      // 254: aload 17
      // 256: aload 2
      // 257: lload 10
      // 259: bipush 3
      // 25a: anewarray 4
      // 25d: dup_x2
      // 25e: dup_x2
      // 25f: pop
      // 260: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 263: bipush 2
      // 264: swap
      // 265: aastore
      // 266: dup_x1
      // 267: swap
      // 268: bipush 1
      // 269: swap
      // 26a: aastore
      // 26b: dup_x1
      // 26c: swap
      // 26d: bipush 0
      // 26e: swap
      // 26f: aastore
      // 270: invokevirtual a/CJC.i ([Ljava/lang/Object;)F
      // 273: aload 16
      // 275: getfield a/wy.i La/CJC;
      // 278: aload 14
      // 27a: invokeinterface a/pV.c ()Ljava/util/List; 1
      // 27f: lload 6
      // 281: bipush 2
      // 282: anewarray 4
      // 285: dup_x2
      // 286: dup_x2
      // 287: pop
      // 288: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28b: bipush 1
      // 28c: swap
      // 28d: aastore
      // 28e: dup_x1
      // 28f: swap
      // 290: bipush 0
      // 291: swap
      // 292: aastore
      // 293: invokestatic a/CEA.n ([Ljava/lang/Object;)[I
      // 296: aload 2
      // 297: lload 10
      // 299: bipush 3
      // 29a: anewarray 4
      // 29d: dup_x2
      // 29e: dup_x2
      // 29f: pop
      // 2a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a3: bipush 2
      // 2a4: swap
      // 2a5: aastore
      // 2a6: dup_x1
      // 2a7: swap
      // 2a8: bipush 1
      // 2a9: swap
      // 2aa: aastore
      // 2ab: dup_x1
      // 2ac: swap
      // 2ad: bipush 0
      // 2ae: swap
      // 2af: aastore
      // 2b0: invokevirtual a/CJC.i ([Ljava/lang/Object;)F
      // 2b3: invokevirtual a/PL.w (FF)F
      // 2b6: putfield a/wy.d F
      // 2b9: aload 0
      // 2ba: aload 0
      // 2bb: getfield a/CEA.h F
      // 2be: aload 16
      // 2c0: getfield a/wy.d F
      // 2c3: invokestatic java/lang/Math.max (FF)F
      // 2c6: putfield a/CEA.h F
      // 2c9: aload 0
      // 2ca: getfield a/CEA.E Ljava/util/List;
      // 2cd: aload 16
      // 2cf: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2d4: pop
      // 2d5: aload 12
      // 2d7: ifnull 07f
      // 2da: aload 0
      // 2db: lconst_0
      // 2dc: lload 4
      // 2de: lcmp
      // 2df: ifgt 090
      // 2e2: getfield a/CEA.E Ljava/util/List;
      // 2e5: bipush 1
      // 2e6: anewarray 4
      // 2e9: dup_x1
      // 2ea: swap
      // 2eb: bipush 0
      // 2ec: swap
      // 2ed: aastore
      // 2ee: invokestatic a/CEA.B ([Ljava/lang/Object;)V
      // 2f1: aload 0
      // 2f2: aload 0
      // 2f3: getfield a/CEA.E Ljava/util/List;
      // 2f6: aload 0
      // 2f7: getfield a/CEA.J La/PL;
      // 2fa: invokevirtual a/PL.W3 ()F
      // 2fd: lload 8
      // 2ff: dup2_x1
      // 300: pop2
      // 301: getstatic a/CEA.c La/CFO;
      // 304: bipush 4
      // 305: anewarray 4
      // 308: dup_x1
      // 309: swap
      // 30a: bipush 3
      // 30b: swap
      // 30c: aastore
      // 30d: dup_x1
      // 30e: swap
      // 30f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 312: bipush 2
      // 313: swap
      // 314: aastore
      // 315: dup_x2
      // 316: dup_x2
      // 317: pop
      // 318: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31b: bipush 1
      // 31c: swap
      // 31d: aastore
      // 31e: dup_x1
      // 31f: swap
      // 320: bipush 0
      // 321: swap
      // 322: aastore
      // 323: invokestatic a/CEA.b ([Ljava/lang/Object;)F
      // 326: putfield a/CEA.N F
      // 329: return
      // try (35 -> 46): 47 a/Pl
      // try (74 -> 79): 80 a/Pl
      // try (76 -> 86): 87 a/Pl
      // try (97 -> 105): 106 a/Pl
      // try (125 -> 129): 130 a/Pl
      // try (127 -> 136): 137 a/Pl
      // try (148 -> 152): 153 a/Pl
      // try (157 -> 165): 166 a/Pl
      // try (186 -> 191): 191 a/Pl
      // try (196 -> 206): 207 a/Pl
      // try (204 -> 214): 215 a/Pl
      // try (211 -> 222): 223 a/Pl
      // try (219 -> 236): 237 a/Pl
   }

   void d(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 5
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Float
      // 01c: invokevirtual java/lang/Float.floatValue ()F
      // 01f: fstore 2
      // 020: dup
      // 021: bipush 0
      // 022: aaload
      // 023: checkcast java/lang/Float
      // 026: invokevirtual java/lang/Float.floatValue ()F
      // 029: fstore 4
      // 02b: dup
      // 02c: bipush 3
      // 02d: aaload
      // 02e: checkcast java/lang/Long
      // 031: invokevirtual java/lang/Long.longValue ()J
      // 034: lstore 6
      // 036: pop
      // 037: getstatic a/CEA.b J
      // 03a: lload 6
      // 03c: lxor
      // 03d: lstore 6
      // 03f: lload 6
      // 041: dup2
      // 042: ldc2_w 106265510104907
      // 045: lxor
      // 046: lstore 8
      // 048: dup2
      // 049: ldc2_w 21588822725289
      // 04c: lxor
      // 04d: lstore 10
      // 04f: pop2
      // 050: ldc2_w 8578788671963922661
      // 053: lload 6
      // 055: invokedynamic N (JJ)Ljava/lang/String; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: astore 12
      // 05c: aload 0
      // 05d: aload 12
      // 05f: ifnonnull 0dd
      // 062: getfield a/CEA.E Ljava/util/List;
      // 065: lconst_0
      // 066: lload 6
      // 068: lcmp
      // 069: ifge 092
      // 06c: invokeinterface java/util/List.isEmpty ()Z 1
      // 071: ifeq 08e
      // 074: goto 082
      // 077: ldc2_w 8578644372944268885
      // 07a: lload 6
      // 07c: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: return
      // 083: ldc2_w 8578644372944268885
      // 086: lload 6
      // 088: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 0
      // 08f: getfield a/CEA.E Ljava/util/List;
      // 092: lload 8
      // 094: dup2_x1
      // 095: pop2
      // 096: aload 0
      // 097: getfield a/CEA.J La/PL;
      // 09a: fload 4
      // 09c: fload 2
      // 09d: fload 5
      // 09f: iload 3
      // 0a0: bipush 7
      // 0a2: anewarray 4
      // 0a5: dup_x1
      // 0a6: swap
      // 0a7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0aa: bipush 6
      // 0ac: swap
      // 0ad: aastore
      // 0ae: dup_x1
      // 0af: swap
      // 0b0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b3: bipush 5
      // 0b4: swap
      // 0b5: aastore
      // 0b6: dup_x1
      // 0b7: swap
      // 0b8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0bb: bipush 4
      // 0bc: swap
      // 0bd: aastore
      // 0be: dup_x1
      // 0bf: swap
      // 0c0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c3: bipush 3
      // 0c4: swap
      // 0c5: aastore
      // 0c6: dup_x1
      // 0c7: swap
      // 0c8: bipush 2
      // 0c9: swap
      // 0ca: aastore
      // 0cb: dup_x1
      // 0cc: swap
      // 0cd: bipush 1
      // 0ce: swap
      // 0cf: aastore
      // 0d0: dup_x2
      // 0d1: dup_x2
      // 0d2: pop
      // 0d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d6: bipush 0
      // 0d7: swap
      // 0d8: aastore
      // 0d9: invokestatic a/CEA.n ([Ljava/lang/Object;)V
      // 0dc: aload 0
      // 0dd: getfield a/CEA.E Ljava/util/List;
      // 0e0: aload 0
      // 0e1: getfield a/CEA.u Ljava/util/List;
      // 0e4: lload 10
      // 0e6: dup2_x1
      // 0e7: pop2
      // 0e8: aload 0
      // 0e9: getfield a/CEA.J La/PL;
      // 0ec: invokevirtual a/PL.WC ()F
      // 0ef: bipush 4
      // 0f0: anewarray 4
      // 0f3: dup_x1
      // 0f4: swap
      // 0f5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f8: bipush 3
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x1
      // 0fc: swap
      // 0fd: bipush 2
      // 0fe: swap
      // 0ff: aastore
      // 100: dup_x2
      // 101: dup_x2
      // 102: pop
      // 103: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 106: bipush 1
      // 107: swap
      // 108: aastore
      // 109: dup_x1
      // 10a: swap
      // 10b: bipush 0
      // 10c: swap
      // 10d: aastore
      // 10e: invokestatic a/CEA.F ([Ljava/lang/Object;)V
      // 111: return
      // try (50 -> 60): 61 a/Pl
      // try (53 -> 66): 66 a/Pl
   }

   boolean U(Object[] var1) {
      return this.E.isEmpty();
   }

   List e(Object[] var1) {
      return this.E;
   }

   @Nullable PL K(Object[] var1) {
      return this.J;
   }

   pD Y(Object[] var1) {
      return this.y;
   }

   double u(Object[] var1) {
      return this.F;
   }

   boolean G(Object[] var1) {
      return this.W;
   }

   float W(Object[] var1) {
      return this.h;
   }

   float o(Object[] var1) {
      return this.N;
   }

   float L(Object[] var1) {
      wy var2 = (wy)var1[0];
      return var2.n + var2.U.x(new Object[0]) + this.J.Wz();
   }

   static od s(Object[] var0) {
      long var2 = (Long)var0[0];
      float var1 = (Float)var0[2];
      od var4 = (od)var0[1];
      var2 = b ^ var2;

      try {
         if (var1 >= 1.0F) {
            return var4;
         }
      } catch (Pl var5) {
         throw b<"N">(var5, 9117294507774715871L, var2);
      }

      return var4.k((double)var1);
   }

   static float b(Object[] param0) {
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
      // 004: checkcast java/util/List
      // 007: astore 5
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Float
      // 00f: invokevirtual java/lang/Float.floatValue ()F
      // 012: fstore 1
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 3
      // 01d: pop
      // 01e: getstatic a/CEA.b J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: fconst_0
      // 025: fstore 7
      // 027: ldc2_w -1111652616264906886
      // 02a: lload 3
      // 02b: invokedynamic N (JJ)Ljava/lang/String; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: fload 1
      // 031: fstore 8
      // 033: bipush 0
      // 034: istore 9
      // 036: astore 6
      // 038: iload 9
      // 03a: aload 5
      // 03c: invokeinterface java/util/List.size ()I 1
      // 041: if_icmpge 109
      // 044: aload 5
      // 046: iload 9
      // 048: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 04d: checkcast a/wy
      // 050: astore 10
      // 052: aload 10
      // 054: lload 3
      // 055: lconst_0
      // 056: lcmp
      // 057: iflt 099
      // 05a: aload 6
      // 05c: ifnonnull 099
      // 05f: getfield a/wy.P Z
      // 062: ifne 08a
      // 065: goto 072
      // 068: ldc2_w -1111807919129318966
      // 06b: lload 3
      // 06c: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 6
      // 074: lconst_0
      // 075: lload 3
      // 076: lcmp
      // 077: ifge 106
      // 07a: ifnull 101
      // 07d: goto 08a
      // 080: ldc2_w -1111807919129318966
      // 083: lload 3
      // 084: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: aload 10
      // 08c: goto 099
      // 08f: ldc2_w -1111807919129318966
      // 092: lload 3
      // 093: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 6
      // 09b: ifnonnull 0dc
      // 09e: getfield a/wy.O Z
      // 0a1: ifne 0da
      // 0a4: goto 0b1
      // 0a7: ldc2_w -1111807919129318966
      // 0aa: lload 3
      // 0ab: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 10
      // 0b3: getfield a/wy.F La/Le;
      // 0b6: fload 7
      // 0b8: invokevirtual a/Le.I (F)V
      // 0bb: aload 10
      // 0bd: sipush 27223
      // 0c0: ldc2_w 687691081345678129
      // 0c3: lload 3
      // 0c4: lxor
      // 0c5: invokedynamic z (IJ)I bsm=a/CEA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: putfield a/wy.O Z
      // 0cd: goto 0da
      // 0d0: ldc2_w -1111807919129318966
      // 0d3: lload 3
      // 0d4: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aload 10
      // 0dc: getfield a/wy.F La/Le;
      // 0df: fload 7
      // 0e1: aload 0
      // 0e2: bipush 3
      // 0e3: aaload
      // 0e4: checkcast a/t
      // 0e7: invokevirtual a/Le.s (FLa/t;)V
      // 0ea: fload 8
      // 0ec: aload 10
      // 0ee: getfield a/wy.F La/Le;
      // 0f1: invokevirtual a/Le.D ()F
      // 0f4: fload 1
      // 0f5: fadd
      // 0f6: invokestatic java/lang/Math.max (FF)F
      // 0f9: fstore 8
      // 0fb: fload 7
      // 0fd: fload 1
      // 0fe: fadd
      // 0ff: fstore 7
      // 101: iinc 9 1
      // 104: aload 6
      // 106: ifnull 038
      // 109: fload 8
      // 10b: freturn
      // try (42 -> 51): 52 a/Pl
      // try (49 -> 62): 63 a/Pl
      // try (56 -> 68): 69 a/Pl
      // try (73 -> 77): 78 a/Pl
      // try (75 -> 93): 94 a/Pl
   }

   static void n(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 7
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast a/PL
      // 012: astore 6
      // 014: dup
      // 015: bipush 1
      // 016: aaload
      // 017: checkcast java/util/List
      // 01a: astore 3
      // 01b: dup
      // 01c: bipush 5
      // 01d: aaload
      // 01e: checkcast java/lang/Float
      // 021: invokevirtual java/lang/Float.floatValue ()F
      // 024: fstore 1
      // 025: dup
      // 026: bipush 0
      // 027: aaload
      // 028: checkcast java/lang/Long
      // 02b: invokevirtual java/lang/Long.longValue ()J
      // 02e: lstore 4
      // 030: dup
      // 031: bipush 3
      // 032: aaload
      // 033: checkcast java/lang/Float
      // 036: invokevirtual java/lang/Float.floatValue ()F
      // 039: fstore 8
      // 03b: dup
      // 03c: bipush 6
      // 03e: aaload
      // 03f: checkcast java/lang/Boolean
      // 042: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 045: istore 2
      // 046: pop
      // 047: getstatic a/CEA.b J
      // 04a: lload 4
      // 04c: lxor
      // 04d: lstore 4
      // 04f: ldc2_w -4206084814925483448
      // 052: lload 4
      // 054: invokedynamic N (JJ)Ljava/lang/String; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: bipush 0
      // 05a: istore 10
      // 05c: astore 9
      // 05e: iload 10
      // 060: aload 3
      // 061: invokeinterface java/util/List.size ()I 1
      // 066: if_icmpge 169
      // 069: aload 3
      // 06a: iload 10
      // 06c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 071: checkcast a/wy
      // 074: astore 11
      // 076: fconst_0
      // 077: aload 11
      // 079: getfield a/wy.B La/Le;
      // 07c: invokevirtual a/Le.D ()F
      // 07f: invokestatic java/lang/Math.max (FF)F
      // 082: fstore 12
      // 084: aload 11
      // 086: aload 11
      // 088: getfield a/wy.d F
      // 08b: lload 4
      // 08d: ldc2_w 2306959830879111388
      // 090: lcmp
      // 091: ifgt 0d6
      // 094: fload 12
      // 096: fmul
      // 097: putfield a/wy.f F
      // 09a: aload 11
      // 09c: fload 12
      // 09e: fconst_1
      // 09f: aload 9
      // 0a1: ifnonnull 0d5
      // 0a4: invokestatic java/lang/Math.min (FF)F
      // 0a7: putfield a/wy.K F
      // 0aa: aload 11
      // 0ac: iload 2
      // 0ad: ifeq 0d9
      // 0b0: goto 0be
      // 0b3: ldc2_w -4206237369012937480
      // 0b6: lload 4
      // 0b8: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: fload 8
      // 0c0: fload 1
      // 0c1: fadd
      // 0c2: aload 11
      // 0c4: getfield a/wy.f F
      // 0c7: goto 0d5
      // 0ca: ldc2_w -4206237369012937480
      // 0cd: lload 4
      // 0cf: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: fsub
      // 0d6: goto 0db
      // 0d9: fload 8
      // 0db: putfield a/wy.y F
      // 0de: lload 4
      // 0e0: lconst_1
      // 0e1: lcmp
      // 0e2: iflt 10d
      // 0e5: aload 11
      // 0e7: fload 7
      // 0e9: aload 11
      // 0eb: getfield a/wy.F La/Le;
      // 0ee: invokevirtual a/Le.D ()F
      // 0f1: aload 9
      // 0f3: ifnonnull 14d
      // 0f6: fadd
      // 0f7: ldc2_w 7408402375222688737
      // 0fa: lload 4
      // 0fc: lcmp
      // 0fd: ifle 142
      // 100: putfield a/wy.o F
      // 103: aload 11
      // 105: aload 6
      // 107: invokevirtual a/PL.W3 ()F
      // 10a: putfield a/wy.x F
      // 10d: aload 11
      // 10f: iload 2
      // 110: ifeq 13a
      // 113: goto 121
      // 116: ldc2_w -4206237369012937480
      // 119: lload 4
      // 11b: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: aload 11
      // 123: getfield a/wy.y F
      // 126: aload 6
      // 128: invokevirtual a/PL.WA ()F
      // 12b: fadd
      // 12c: goto 14e
      // 12f: ldc2_w -4206237369012937480
      // 132: lload 4
      // 134: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: fload 8
      // 13c: aload 6
      // 13e: invokevirtual a/PL.WZ ()F
      // 141: fadd
      // 142: aload 11
      // 144: getfield a/wy.d F
      // 147: aload 11
      // 149: getfield a/wy.f F
      // 14c: fsub
      // 14d: fsub
      // 14e: putfield a/wy.n F
      // 151: aload 9
      // 153: aload 11
      // 155: aload 11
      // 157: getfield a/wy.o F
      // 15a: aload 6
      // 15c: invokevirtual a/PL.WR ()F
      // 15f: fadd
      // 160: putfield a/wy.W F
      // 163: iinc 10 1
      // 166: ifnull 05e
      // 169: return
      // try (67 -> 87): 88 a/Pl
      // try (82 -> 97): 98 a/Pl
      // try (105 -> 130): 131 a/Pl
      // try (117 -> 141): 141 a/Pl
   }

   static void F(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/util/List
      // 007: astore 5
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 3
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Float
      // 019: invokevirtual java/lang/Float.floatValue ()F
      // 01c: fstore 1
      // 01d: dup
      // 01e: bipush 0
      // 01f: aaload
      // 020: checkcast java/util/List
      // 023: astore 2
      // 024: pop
      // 025: getstatic a/CEA.b J
      // 028: lload 3
      // 029: lxor
      // 02a: lstore 3
      // 02b: lload 3
      // 02c: dup2
      // 02d: ldc2_w 10032954824178
      // 030: lxor
      // 031: lstore 6
      // 033: dup2
      // 034: ldc2_w 55585211572999
      // 037: lxor
      // 038: lstore 8
      // 03a: pop2
      // 03b: ldc2_w -7475255055007551574
      // 03e: lload 3
      // 03f: invokedynamic N (JJ)Ljava/lang/String; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: aload 5
      // 046: invokeinterface java/util/List.clear ()V 1
      // 04b: astore 10
      // 04d: bipush 0
      // 04e: istore 11
      // 050: iload 11
      // 052: aload 2
      // 053: invokeinterface java/util/List.size ()I 1
      // 058: if_icmpge 114
      // 05b: aload 2
      // 05c: iload 11
      // 05e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 063: checkcast a/wy
      // 066: astore 12
      // 068: lconst_1
      // 069: lload 3
      // 06a: lcmp
      // 06b: ifgt 11f
      // 06e: aload 10
      // 070: ifnonnull 11f
      // 073: aload 12
      // 075: fconst_0
      // 076: putfield a/wy.r F
      // 079: aload 12
      // 07b: aload 10
      // 07d: ifnonnull 0df
      // 080: goto 08d
      // 083: ldc2_w -7475409814422175462
      // 086: lload 3
      // 087: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: fconst_0
      // 08e: putfield a/wy.H F
      // 091: aload 12
      // 093: lload 3
      // 094: ldc2_w -428539543118556326
      // 097: lcmp
      // 098: iflt 0d2
      // 09b: getfield a/wy.P Z
      // 09e: ifeq 0d0
      // 0a1: goto 0ae
      // 0a4: ldc2_w -7475409814422175462
      // 0a7: lload 3
      // 0a8: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: aload 5
      // 0b0: aload 12
      // 0b2: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0b7: pop
      // 0b8: lconst_1
      // 0b9: lload 3
      // 0ba: lcmp
      // 0bb: ifge 10f
      // 0be: aload 10
      // 0c0: ifnull 10c
      // 0c3: goto 0d0
      // 0c6: ldc2_w -7475409814422175462
      // 0c9: lload 3
      // 0ca: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: aload 12
      // 0d2: goto 0df
      // 0d5: ldc2_w -7475409814422175462
      // 0d8: lload 3
      // 0d9: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: aconst_null
      // 0e0: aconst_null
      // 0e1: lload 8
      // 0e3: fload 1
      // 0e4: bipush 5
      // 0e5: anewarray 4
      // 0e8: dup_x1
      // 0e9: swap
      // 0ea: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ed: bipush 4
      // 0ee: swap
      // 0ef: aastore
      // 0f0: dup_x2
      // 0f1: dup_x2
      // 0f2: pop
      // 0f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f6: bipush 3
      // 0f7: swap
      // 0f8: aastore
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: bipush 2
      // 0fc: swap
      // 0fd: aastore
      // 0fe: dup_x1
      // 0ff: swap
      // 100: bipush 1
      // 101: swap
      // 102: aastore
      // 103: dup_x1
      // 104: swap
      // 105: bipush 0
      // 106: swap
      // 107: aastore
      // 108: invokestatic a/CEA.O ([Ljava/lang/Object;)La/N8;
      // 10b: pop
      // 10c: iinc 11 1
      // 10f: aload 10
      // 111: ifnull 050
      // 114: lload 3
      // 115: ldc2_w 5369037240476820299
      // 118: lcmp
      // 119: ifgt 11f
      // 11c: bipush 0
      // 11d: istore 11
      // 11f: iload 11
      // 121: lconst_1
      // 122: lload 3
      // 123: lcmp
      // 124: ifgt 133
      // 127: aload 5
      // 129: invokeinterface java/util/List.size ()I 1
      // 12e: if_icmpge 235
      // 131: iload 11
      // 133: ifle 15e
      // 136: goto 143
      // 139: ldc2_w -7475409814422175462
      // 13c: lload 3
      // 13d: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: aload 5
      // 145: iload 11
      // 147: bipush 1
      // 148: isub
      // 149: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 14e: checkcast a/wy
      // 151: goto 15f
      // 154: ldc2_w -7475409814422175462
      // 157: lload 3
      // 158: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: aconst_null
      // 15f: astore 12
      // 161: iload 11
      // 163: bipush 1
      // 164: iadd
      // 165: aload 5
      // 167: invokeinterface java/util/List.size ()I 1
      // 16c: if_icmpge 18a
      // 16f: aload 5
      // 171: iload 11
      // 173: bipush 1
      // 174: iadd
      // 175: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 17a: checkcast a/wy
      // 17d: goto 18b
      // 180: ldc2_w -7475409814422175462
      // 183: lload 3
      // 184: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: aconst_null
      // 18b: astore 13
      // 18d: aload 10
      // 18f: lload 3
      // 190: lconst_1
      // 191: lcmp
      // 192: iflt 232
      // 195: ifnonnull 230
      // 198: aload 12
      // 19a: lload 3
      // 19b: ldc2_w 7164095595895772789
      // 19e: lcmp
      // 19f: ifgt 1fe
      // 1a2: ifnull 1f2
      // 1a5: goto 1b2
      // 1a8: ldc2_w -7475409814422175462
      // 1ab: lload 3
      // 1ac: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: aload 12
      // 1b4: aload 5
      // 1b6: iload 11
      // 1b8: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1bd: checkcast a/wy
      // 1c0: lload 6
      // 1c2: fload 1
      // 1c3: bipush 4
      // 1c4: anewarray 4
      // 1c7: dup_x1
      // 1c8: swap
      // 1c9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1cc: bipush 3
      // 1cd: swap
      // 1ce: aastore
      // 1cf: dup_x2
      // 1d0: dup_x2
      // 1d1: pop
      // 1d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d5: bipush 2
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x1
      // 1d9: swap
      // 1da: bipush 1
      // 1db: swap
      // 1dc: aastore
      // 1dd: dup_x1
      // 1de: swap
      // 1df: bipush 0
      // 1e0: swap
      // 1e1: aastore
      // 1e2: invokestatic a/CEA.Y ([Ljava/lang/Object;)V
      // 1e5: goto 1f2
      // 1e8: ldc2_w -7475409814422175462
      // 1eb: lload 3
      // 1ec: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: athrow
      // 1f2: aload 5
      // 1f4: iload 11
      // 1f6: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1fb: checkcast a/wy
      // 1fe: aload 12
      // 200: aload 13
      // 202: lload 8
      // 204: fload 1
      // 205: bipush 5
      // 206: anewarray 4
      // 209: dup_x1
      // 20a: swap
      // 20b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 20e: bipush 4
      // 20f: swap
      // 210: aastore
      // 211: dup_x2
      // 212: dup_x2
      // 213: pop
      // 214: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 217: bipush 3
      // 218: swap
      // 219: aastore
      // 21a: dup_x1
      // 21b: swap
      // 21c: bipush 2
      // 21d: swap
      // 21e: aastore
      // 21f: dup_x1
      // 220: swap
      // 221: bipush 1
      // 222: swap
      // 223: aastore
      // 224: dup_x1
      // 225: swap
      // 226: bipush 0
      // 227: swap
      // 228: aastore
      // 229: invokestatic a/CEA.O ([Ljava/lang/Object;)La/N8;
      // 22c: pop
      // 22d: iinc 11 1
      // 230: aload 10
      // 232: ifnull 11f
      // 235: lload 3
      // 236: ldc2_w 1007559556498320543
      // 239: lcmp
      // 23a: ifgt 11f
      // 23d: return
      // try (59 -> 67): 68 a/Pl
      // try (61 -> 81): 82 a/Pl
      // try (72 -> 96): 97 a/Pl
      // try (86 -> 102): 103 a/Pl
      // try (152 -> 162): 163 a/Pl
      // try (160 -> 174): 174 a/Pl
      // try (180 -> 193): 193 a/Pl
      // try (199 -> 211): 212 a/Pl
      // try (205 -> 249): 250 a/Pl
   }

   static void Y(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/wy
      // 011: astore 4
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast a/wy
      // 019: astore 3
      // 01a: dup
      // 01b: bipush 3
      // 01c: aaload
      // 01d: checkcast java/lang/Float
      // 020: invokevirtual java/lang/Float.floatValue ()F
      // 023: fstore 5
      // 025: pop
      // 026: getstatic a/CEA.b J
      // 029: lload 1
      // 02a: lxor
      // 02b: lstore 1
      // 02c: lload 1
      // 02d: dup2
      // 02e: ldc2_w 89864792154307
      // 031: lxor
      // 032: lstore 6
      // 034: pop2
      // 035: ldc2_w 3483218087072188350
      // 038: lload 1
      // 039: invokedynamic N (JJ)Ljava/lang/String; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: aload 4
      // 040: getfield a/wy.o F
      // 043: aload 3
      // 044: getfield a/wy.o F
      // 047: aload 3
      // 048: getfield a/wy.x F
      // 04b: fadd
      // 04c: fsub
      // 04d: fstore 9
      // 04f: astore 8
      // 051: aload 3
      // 052: aload 8
      // 054: ifnonnull 0bd
      // 057: aload 4
      // 059: lload 6
      // 05b: dup2_x2
      // 05c: pop2
      // 05d: bipush 3
      // 05e: anewarray 4
      // 061: dup_x1
      // 062: swap
      // 063: bipush 2
      // 064: swap
      // 065: aastore
      // 066: dup_x1
      // 067: swap
      // 068: bipush 1
      // 069: swap
      // 06a: aastore
      // 06b: dup_x2
      // 06c: dup_x2
      // 06d: pop
      // 06e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 071: bipush 0
      // 072: swap
      // 073: aastore
      // 074: invokestatic a/CEA.g ([Ljava/lang/Object;)Z
      // 077: ifeq 0ae
      // 07a: goto 087
      // 07d: ldc2_w 3483091373791799566
      // 080: lload 1
      // 081: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: aload 4
      // 089: fconst_0
      // 08a: fload 9
      // 08c: fload 5
      // 08e: aload 3
      // 08f: getfield a/wy.x F
      // 092: invokestatic java/lang/Math.min (FF)F
      // 095: fadd
      // 096: invokestatic java/lang/Math.max (FF)F
      // 099: putfield a/wy.r F
      // 09c: aload 8
      // 09e: ifnull 113
      // 0a1: goto 0ae
      // 0a4: ldc2_w 3483091373791799566
      // 0a7: lload 1
      // 0a8: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: aload 4
      // 0b0: goto 0bd
      // 0b3: ldc2_w 3483091373791799566
      // 0b6: lload 1
      // 0b7: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: aload 8
      // 0bf: ifnonnull 0ff
      // 0c2: aload 3
      // 0c3: lload 6
      // 0c5: dup2_x2
      // 0c6: pop2
      // 0c7: bipush 3
      // 0c8: anewarray 4
      // 0cb: dup_x1
      // 0cc: swap
      // 0cd: bipush 2
      // 0ce: swap
      // 0cf: aastore
      // 0d0: dup_x1
      // 0d1: swap
      // 0d2: bipush 1
      // 0d3: swap
      // 0d4: aastore
      // 0d5: dup_x2
      // 0d6: dup_x2
      // 0d7: pop
      // 0d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0db: bipush 0
      // 0dc: swap
      // 0dd: aastore
      // 0de: invokestatic a/CEA.g ([Ljava/lang/Object;)Z
      // 0e1: ifeq 113
      // 0e4: goto 0f1
      // 0e7: ldc2_w 3483091373791799566
      // 0ea: lload 1
      // 0eb: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aload 3
      // 0f2: goto 0ff
      // 0f5: ldc2_w 3483091373791799566
      // 0f8: lload 1
      // 0f9: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: fconst_0
      // 100: fload 9
      // 102: fload 5
      // 104: aload 4
      // 106: getfield a/wy.x F
      // 109: invokestatic java/lang/Math.min (FF)F
      // 10c: fadd
      // 10d: invokestatic java/lang/Math.max (FF)F
      // 110: putfield a/wy.H F
      // 113: return
      // try (47 -> 75): 76 a/Pl
      // try (50 -> 92): 93 a/Pl
      // try (80 -> 98): 99 a/Pl
      // try (103 -> 130): 131 a/Pl
      // try (105 -> 136): 137 a/Pl
   }

   private static boolean g(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast a/wy
      // 11: astore 4
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast a/wy
      // 19: astore 1
      // 1a: pop
      // 1b: getstatic a/CEA.b J
      // 1e: lload 2
      // 1f: lxor
      // 20: lstore 2
      // 21: ldc2_w 7886884345890347675
      // 24: lload 2
      // 25: invokedynamic N (JJ)Ljava/lang/String; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: astore 5
      // 2c: aload 1
      // 2d: getfield a/wy.y F
      // 30: aload 4
      // 32: aload 5
      // 34: ifnonnull 66
      // 37: getfield a/wy.y F
      // 3a: ldc 0.01
      // 3c: fsub
      // 3d: fcmpl
      // 3e: iflt 8c
      // 41: goto 4e
      // 44: ldc2_w 7886747178525471787
      // 47: lload 2
      // 48: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 1
      // 4f: getfield a/wy.y F
      // 52: aload 1
      // 53: getfield a/wy.f F
      // 56: fadd
      // 57: aload 4
      // 59: goto 66
      // 5c: ldc2_w 7886747178525471787
      // 5f: lload 2
      // 60: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: getfield a/wy.y F
      // 69: aload 4
      // 6b: getfield a/wy.f F
      // 6e: fadd
      // 6f: ldc 0.01
      // 71: fadd
      // 72: fcmpg
      // 73: aload 5
      // 75: ifnonnull 89
      // 78: ifgt 8c
      // 7b: goto 88
      // 7e: ldc2_w 7886747178525471787
      // 81: lload 2
      // 82: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: bipush 1
      // 89: goto 8d
      // 8c: bipush 0
      // 8d: ireturn
      // try (26 -> 36): 37 a/Pl
      // try (31 -> 47): 48 a/Pl
      // try (52 -> 62): 63 a/Pl
   }

   static N8 O(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/wy
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast a/wy
      // 00e: astore 6
      // 010: dup
      // 011: bipush 3
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 3
      // 01a: dup
      // 01b: bipush 1
      // 01c: aaload
      // 01d: checkcast a/wy
      // 020: astore 5
      // 022: pop
      // 023: getstatic a/CEA.b J
      // 026: lload 3
      // 027: lxor
      // 028: lstore 3
      // 029: lload 3
      // 02a: dup2
      // 02b: ldc2_w 107102949094917
      // 02e: lxor
      // 02f: lstore 7
      // 031: pop2
      // 032: ldc2_w 478467840296907083
      // 035: lload 3
      // 036: invokedynamic N (JJ)Ljava/lang/String; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: aload 0
      // 03c: bipush 4
      // 03d: aaload
      // 03e: checkcast java/lang/Float
      // 041: invokevirtual java/lang/Float.floatValue ()F
      // 044: aload 6
      // 046: getfield a/wy.x F
      // 049: fconst_2
      // 04a: fdiv
      // 04b: invokestatic java/lang/Math.min (FF)F
      // 04e: fstore 13
      // 050: astore 12
      // 052: aload 6
      // 054: getfield a/wy.y F
      // 057: aload 6
      // 059: getfield a/wy.f F
      // 05c: fadd
      // 05d: fstore 14
      // 05f: aload 5
      // 061: aload 12
      // 063: ifnonnull 078
      // 066: ifnull 099
      // 069: goto 076
      // 06c: ldc2_w 478321318629564411
      // 06f: lload 3
      // 070: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 5
      // 078: getfield a/wy.y F
      // 07b: aload 6
      // 07d: getfield a/wy.y F
      // 080: fsub
      // 081: ldc 0.01
      // 083: fcmpl
      // 084: aload 12
      // 086: ifnonnull 09a
      // 089: ifle 09d
      // 08c: goto 099
      // 08f: ldc2_w 478321318629564411
      // 092: lload 3
      // 093: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: bipush 1
      // 09a: goto 09e
      // 09d: bipush 0
      // 09e: istore 15
      // 0a0: aload 5
      // 0a2: ifnull 0d8
      // 0a5: fload 14
      // 0a7: aload 5
      // 0a9: getfield a/wy.y F
      // 0ac: aload 5
      // 0ae: getfield a/wy.f F
      // 0b1: fadd
      // 0b2: fsub
      // 0b3: ldc 0.01
      // 0b5: fcmpl
      // 0b6: aload 12
      // 0b8: ifnonnull 0d9
      // 0bb: goto 0c8
      // 0be: ldc2_w 478321318629564411
      // 0c1: lload 3
      // 0c2: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: ifle 0dc
      // 0cb: goto 0d8
      // 0ce: ldc2_w 478321318629564411
      // 0d1: lload 3
      // 0d2: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: bipush 1
      // 0d9: goto 0dd
      // 0dc: bipush 0
      // 0dd: istore 16
      // 0df: aload 2
      // 0e0: lload 3
      // 0e1: lconst_0
      // 0e2: lcmp
      // 0e3: ifle 0fc
      // 0e6: aload 12
      // 0e8: ifnonnull 0fc
      // 0eb: ifnull 11d
      // 0ee: goto 0fb
      // 0f1: ldc2_w 478321318629564411
      // 0f4: lload 3
      // 0f5: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: aload 2
      // 0fc: getfield a/wy.y F
      // 0ff: aload 6
      // 101: getfield a/wy.y F
      // 104: fsub
      // 105: ldc 0.01
      // 107: fcmpl
      // 108: aload 12
      // 10a: ifnonnull 11e
      // 10d: ifle 121
      // 110: goto 11d
      // 113: ldc2_w 478321318629564411
      // 116: lload 3
      // 117: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: bipush 1
      // 11e: goto 122
      // 121: bipush 0
      // 122: istore 17
      // 124: aload 2
      // 125: ifnull 159
      // 128: fload 14
      // 12a: aload 2
      // 12b: getfield a/wy.y F
      // 12e: aload 2
      // 12f: getfield a/wy.f F
      // 132: fadd
      // 133: fsub
      // 134: ldc 0.01
      // 136: fcmpl
      // 137: aload 12
      // 139: ifnonnull 15a
      // 13c: goto 149
      // 13f: ldc2_w 478321318629564411
      // 142: lload 3
      // 143: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: ifle 15d
      // 14c: goto 159
      // 14f: ldc2_w 478321318629564411
      // 152: lload 3
      // 153: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: bipush 1
      // 15a: goto 15e
      // 15d: bipush 0
      // 15e: istore 18
      // 160: aload 6
      // 162: iload 15
      // 164: ifeq 176
      // 167: fload 13
      // 169: goto 177
      // 16c: ldc2_w 478321318629564411
      // 16f: lload 3
      // 170: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: athrow
      // 176: fconst_0
      // 177: iload 16
      // 179: ifeq 18b
      // 17c: fload 13
      // 17e: goto 18c
      // 181: ldc2_w 478321318629564411
      // 184: lload 3
      // 185: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: fconst_0
      // 18c: iload 17
      // 18e: ifeq 1a0
      // 191: fload 13
      // 193: goto 1a1
      // 196: ldc2_w 478321318629564411
      // 199: lload 3
      // 19a: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: fconst_0
      // 1a1: iload 18
      // 1a3: ifeq 1b5
      // 1a6: fload 13
      // 1a8: goto 1b6
      // 1ab: ldc2_w 478321318629564411
      // 1ae: lload 3
      // 1af: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: fconst_0
      // 1b6: fstore 9
      // 1b8: fstore 10
      // 1ba: fstore 11
      // 1bc: lload 7
      // 1be: fload 11
      // 1c0: fload 10
      // 1c2: fload 9
      // 1c4: bipush 5
      // 1c5: anewarray 4
      // 1c8: dup_x1
      // 1c9: swap
      // 1ca: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1cd: bipush 4
      // 1ce: swap
      // 1cf: aastore
      // 1d0: dup_x1
      // 1d1: swap
      // 1d2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1d5: bipush 3
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x1
      // 1d9: swap
      // 1da: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1dd: bipush 2
      // 1de: swap
      // 1df: aastore
      // 1e0: dup_x2
      // 1e1: dup_x2
      // 1e2: pop
      // 1e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e6: bipush 1
      // 1e7: swap
      // 1e8: aastore
      // 1e9: dup_x1
      // 1ea: swap
      // 1eb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1ee: bipush 0
      // 1ef: swap
      // 1f0: aastore
      // 1f1: invokevirtual a/wy.R ([Ljava/lang/Object;)La/N8;
      // 1f4: ldc2_w 3001984805780731582
      // 1f7: lload 3
      // 1f8: lcmp
      // 1f9: iflt 214
      // 1fc: ldc2_w 478376762427007283
      // 1ff: lload 3
      // 200: invokedynamic N (JJ)Z bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: ifeq 221
      // 208: ldc_w "IO2ws"
      // 20b: ldc2_w 478242950312360449
      // 20e: lload 3
      // 20f: invokedynamic N (Ljava/lang/Object;JJ)V bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: goto 221
      // 217: ldc2_w 478321318629564411
      // 21a: lload 3
      // 21b: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: athrow
      // 221: areturn
      // try (54 -> 58): 59 a/Pl
      // try (64 -> 73): 74 a/Pl
      // try (82 -> 95): 96 a/Pl
      // try (84 -> 101): 102 a/Pl
      // try (110 -> 118): 119 a/Pl
      // try (124 -> 133): 134 a/Pl
      // try (142 -> 155): 156 a/Pl
      // try (144 -> 161): 162 a/Pl
      // try (170 -> 175): 175 a/Pl
      // try (180 -> 184): 184 a/Pl
      // try (189 -> 193): 193 a/Pl
      // try (198 -> 202): 202 a/Pl
      // try (210 -> 260): 261 a/Pl
   }

   static void B(Object[] var0) {
      ((List)var0[0]).sort(t);
   }

   static int[] n(Object[] param0) {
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
      // 004: checkcast java/util/List
      // 007: astore 1
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 2
      // 012: pop
      // 013: getstatic a/CEA.b J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: ldc2_w -3381434047208380678
      // 01c: lload 2
      // 01d: invokedynamic N (JJ)Ljava/lang/String; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: bipush 0
      // 023: istore 5
      // 025: astore 4
      // 027: iload 5
      // 029: aload 1
      // 02a: invokeinterface java/util/List.size ()I 1
      // 02f: if_icmpge 0fb
      // 032: aload 1
      // 033: iload 5
      // 035: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 03a: astore 7
      // 03c: aload 4
      // 03e: ldc2_w -7147477220223048075
      // 041: lload 2
      // 042: lcmp
      // 043: ifgt 04b
      // 046: ifnonnull 0f6
      // 049: aload 7
      // 04b: instanceof a/bZ
      // 04e: ifeq 0f3
      // 051: goto 05e
      // 054: ldc2_w -3381580012681787318
      // 057: lload 2
      // 058: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: aload 7
      // 060: checkcast a/bZ
      // 063: astore 6
      // 065: aload 4
      // 067: lload 2
      // 068: lconst_0
      // 069: lcmp
      // 06a: ifle 0f8
      // 06d: ifnonnull 0f6
      // 070: aload 6
      // 072: invokevirtual a/bZ.L ()Ljava/util/function/Supplier;
      // 075: invokeinterface java/util/function/Supplier.get ()Ljava/lang/Object; 1
      // 07a: checkcast java/lang/Boolean
      // 07d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 080: ifeq 0f3
      // 083: goto 090
      // 086: ldc2_w -3381580012681787318
      // 089: lload 2
      // 08a: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: aload 6
      // 092: lconst_0
      // 093: lload 2
      // 094: lcmp
      // 095: ifgt 0d7
      // 098: aload 4
      // 09a: ifnonnull 0d7
      // 09d: goto 0aa
      // 0a0: ldc2_w -3381580012681787318
      // 0a3: lload 2
      // 0a4: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: invokevirtual a/bZ.s ()Ljava/util/List;
      // 0ad: invokeinterface java/util/List.size ()I 1
      // 0b2: bipush 1
      // 0b3: if_icmple 0f3
      // 0b6: goto 0c3
      // 0b9: ldc2_w -3381580012681787318
      // 0bc: lload 2
      // 0bd: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 6
      // 0c5: aload 4
      // 0c7: ifnonnull 0ef
      // 0ca: goto 0d7
      // 0cd: ldc2_w -3381580012681787318
      // 0d0: lload 2
      // 0d1: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: invokevirtual a/bZ.f ()La/ri;
      // 0da: invokevirtual a/ri.F ()Z
      // 0dd: ifeq 0f3
      // 0e0: aload 6
      // 0e2: goto 0ef
      // 0e5: ldc2_w -3381580012681787318
      // 0e8: lload 2
      // 0e9: invokedynamic N (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: invokevirtual a/bZ.S ()[I
      // 0f2: areturn
      // 0f3: iinc 5 1
      // 0f6: aload 4
      // 0f8: ifnull 027
      // 0fb: getstatic a/CEA.x [I
      // 0fe: lload 2
      // 0ff: lconst_0
      // 100: lcmp
      // 101: ifle 03a
      // 104: areturn
      // try (31 -> 40): 41 a/Pl
      // try (48 -> 60): 61 a/Pl
      // try (54 -> 72): 73 a/Pl
      // try (65 -> 81): 82 a/Pl
      // try (77 -> 89): 90 a/Pl
      // try (94 -> 98): 99 a/Pl
   }

   static {
      a();
      long var0 = b ^ 87830774550372L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "ÛbùM³ö\u0017tnq×#õ05Ù";
      int var7 = "ÛbùM³ö\u0017tnq×#õ05Ù".length();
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

      d = var8;
      e = new ConcurrentHashMap();
      M = CFO.H(0.27, 1.0);
      c = CFO.H(0.24, 0.78);
      G = od.Z(204.0F, 204.0F, 204.0F, 255.0F);
      L = G.l(0.25F);
      g = G.k(0.2F);
      x = new int[0];
      t = Comparator.comparingDouble(var0x -> -var0x.d);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8695;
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
         throw new RuntimeException("a/CEA", var15);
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
         throw new RuntimeException("a/CEA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 37;
         case 1 -> 1;
         case 2 -> 54;
         case 3 -> 26;
         case 4 -> 38;
         case 5 -> 43;
         case 6 -> 22;
         case 7 -> 31;
         case 8 -> 21;
         case 9 -> 30;
         case 10 -> 58;
         case 11 -> 15;
         case 12 -> 61;
         case 13 -> 55;
         case 14 -> 32;
         case 15 -> 50;
         case 16 -> 6;
         case 17 -> 47;
         case 18 -> 10;
         case 19 -> 3;
         case 20 -> 5;
         case 21 -> 4;
         case 22 -> 40;
         case 23 -> 35;
         case 24 -> 53;
         case 25 -> 16;
         case 26 -> 13;
         case 27 -> 28;
         case 28 -> 24;
         case 29 -> 9;
         case 30 -> 14;
         case 31 -> 12;
         case 32 -> 60;
         case 33 -> 8;
         case 34 -> 57;
         case 35 -> 27;
         case 36 -> 25;
         case 37 -> 29;
         case 38 -> 18;
         case 39 -> 52;
         case 40 -> 62;
         case 41 -> 19;
         case 42 -> 11;
         case 43 -> 33;
         case 44 -> 51;
         case 45 -> 48;
         case 46 -> 41;
         case 47 -> 63;
         case 48 -> 39;
         case 49 -> 44;
         case 50 -> 0;
         case 51 -> 59;
         case 52 -> 36;
         case 53 -> 45;
         case 54 -> 17;
         case 55 -> 42;
         case 56 -> 20;
         case 57 -> 56;
         case 58 -> 7;
         case 59 -> 23;
         case 60 -> 34;
         case 61 -> 2;
         case 62 -> 46;
         default -> 49;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "z;f\u001c_";
      i[1] = "n(Z8";
      i[2] = "\u0019\u001b3#";
      i[3] = "P.e]75[!t\u0012J-H&}[";
      i[4] = "<\rRi";
      i[5] = boolean.class;
      k[5] = "java/lang/Boolean";
      i[6] = void.class;
      k[6] = "java/lang/Void";
      i[7] = "3\u0011\n\u0019^t8\u001e\u001bV?z3\u0015\u001f\f";
      i[8] = "\u0004Mfgk\tE\\z\u001er3\u0000\u0016}#q\u000bUHmf\u001b\n\bF!t#_VVd\u001e";
      i[9] = "\rU\u0016J0CXSQGB\u00134\u0015A\t,\u0002[RTZ\"y\bW\u0017\b:E\f\u001e\u0015CB";
      i[10] = "n\u0013I\",c;\u0015\u000e/^4WS\u001ea0\"8\u0014\u000b2>Y";
      i[11] = "I\u001fC\u0015O\u001c\u0015\u0018J\u001c \u0003sYYOP\f\t\u000e\u001d\u0010Dc";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, CEA.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(506474202453459L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(506474202453459L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(506474202453459L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 192 && var8 != 248 && var8 != 213 && var8 != 199) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 226) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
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
         throw new RuntimeException("a/CEA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
