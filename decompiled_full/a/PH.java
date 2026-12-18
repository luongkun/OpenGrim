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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

class PH implements Consumer<So> {
   private static final float[] E;
   private final Consumer<RE> R;
   private final CNw X;
   private @Nullable NU p;
   private float v;
   private float D;
   private w8 i;
   private @Nullable pD a;
   private @Nullable yZ h;
   private @Nullable rq K;
   private @Nullable rq N;
   private boolean f;
   private static final long b = odd.pq(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] g = new Object[7];
   private static final String[] j = new String[7];

   private PH(long var1) {
      var1 = b ^ var1;
      long var3 = var1 ^ 72842386206837L;
      super();
      this.R = this::F;
      this.X = new CNw(od.L);
      this.i = w8.r;
   }

   void J(Object[] var1) {
      double var10 = (Double)var1[2];
      double var8 = (Double)var1[1];
      this.p = (NU)var1[0];
      this.v = (float)var8;
      this.D = (float)var10;
      this.i = (w8)var1[3];
      this.a = (pD)var1[4];
      this.h = (yZ)var1[5];
      this.K = (rq)var1[6];
      this.N = (rq)var1[7];
      this.f = (Boolean)var1[8];
   }

   public void B(So param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/PH.b J
      // 03: ldc2_w 58152522877225
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3465407669493659521
      // 0b: lload 2
      // 0c: invokedynamic ö (JJ)[Ljava/lang/String; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/PH.K La/rq;
      // 15: astore 5
      // 17: astore 4
      // 19: aload 0
      // 1a: getfield a/PH.h La/yZ;
      // 1d: astore 6
      // 1f: aload 4
      // 21: ifnonnull 60
      // 24: aload 5
      // 26: ifnull 65
      // 29: goto 36
      // 2c: ldc2_w 3465334771621594872
      // 2f: lload 2
      // 30: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: sipush 15735
      // 3a: ldc2_w 5309702624205358960
      // 3d: lload 2
      // 3e: lxor
      // 3f: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: aload 5
      // 46: invokeinterface a/rq.T ()La/FR; 1
      // 4b: getstatic a/CB.Y La/CB;
      // 4e: invokeinterface a/So.W (Ljava/lang/String;La/FR;La/CB;)V 4
      // 53: goto 60
      // 56: ldc2_w 3465334771621594872
      // 59: lload 2
      // 5a: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: aload 4
      // 62: ifnull be
      // 65: aload 6
      // 67: ifnull 9e
      // 6a: goto 77
      // 6d: ldc2_w 3465334771621594872
      // 70: lload 2
      // 71: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: aload 1
      // 78: sipush 15735
      // 7b: ldc2_w 5309702624205358960
      // 7e: lload 2
      // 7f: lxor
      // 80: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: aload 6
      // 87: invokeinterface a/So.X (Ljava/lang/String;La/yZ;)V 3
      // 8c: aload 4
      // 8e: ifnull be
      // 91: goto 9e
      // 94: ldc2_w 3465334771621594872
      // 97: lload 2
      // 98: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: aload 1
      // 9f: sipush 15735
      // a2: ldc2_w 5309702624205358960
      // a5: lload 2
      // a6: lxor
      // a7: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: invokeinterface a/So.D (Ljava/lang/String;)V 2
      // b1: goto be
      // b4: ldc2_w 3465334771621594872
      // b7: lload 2
      // b8: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: aload 1
      // bf: aload 0
      // c0: getfield a/PH.R Ljava/util/function/Consumer;
      // c3: invokeinterface a/So.H (Ljava/util/function/Consumer;)V 2
      // c8: return
      // try (14 -> 18): 19 a/Pl
      // try (16 -> 33): 34 a/Pl
      // try (38 -> 42): 43 a/Pl
      // try (40 -> 57): 58 a/Pl
      // try (47 -> 69): 70 a/Pl
   }

   private void F(long param1, RE param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/PH.b J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: ldc2_w -567231342899904586
      // 009: lload 1
      // 00a: invokedynamic ö (JJ)[Ljava/lang/String; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f: aload 0
      // 010: getfield a/PH.p La/NU;
      // 013: aconst_null
      // 014: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 017: checkcast a/NU
      // 01a: astore 5
      // 01c: astore 4
      // 01e: aload 5
      // 020: invokevirtual a/NU.rY ()D
      // 023: aload 5
      // 025: invokevirtual a/NU.rk ()D
      // 028: invokestatic java/lang/Math.min (DD)D
      // 02b: dstore 6
      // 02d: aload 0
      // 02e: getfield a/PH.N La/rq;
      // 031: astore 8
      // 033: aload 3
      // 034: bipush 92
      // 036: ldc2_w 899254414744007277
      // 039: lload 1
      // 03a: lxor
      // 03b: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: aload 0
      // 041: aload 4
      // 043: ifnonnull 0f9
      // 046: getfield a/PH.v F
      // 049: aload 0
      // 04a: getfield a/PH.D F
      // 04d: invokevirtual a/RE.l (Ljava/lang/String;FF)La/RE;
      // 050: pop
      // 051: aload 3
      // 052: sipush 31728
      // 055: ldc2_w 4455910243927116226
      // 058: lload 1
      // 059: lxor
      // 05a: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: dload 6
      // 061: aload 5
      // 063: invokevirtual a/NU.rp ()D
      // 066: dmul
      // 067: d2f
      // 068: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 06b: pop
      // 06c: aload 3
      // 06d: sipush 19072
      // 070: ldc2_w 1948865986509404351
      // 073: lload 1
      // 074: lxor
      // 075: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: dload 6
      // 07c: d2f
      // 07d: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 080: pop
      // 081: aload 3
      // 082: sipush 29944
      // 085: ldc2_w 5641006703228503749
      // 088: lload 1
      // 089: lxor
      // 08a: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: aload 5
      // 091: invokevirtual a/NU.rA ()D
      // 094: d2f
      // 095: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 098: pop
      // 099: aload 3
      // 09a: sipush 7952
      // 09d: ldc2_w 1782363543540346150
      // 0a0: lload 1
      // 0a1: lxor
      // 0a2: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: aload 5
      // 0a9: invokevirtual a/NU.rG ()D
      // 0ac: d2f
      // 0ad: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 0b0: pop
      // 0b1: aload 3
      // 0b2: sipush 27251
      // 0b5: ldc2_w 4638730024030984265
      // 0b8: lload 1
      // 0b9: lxor
      // 0ba: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: aload 5
      // 0c1: invokevirtual a/NU.rl ()D
      // 0c4: d2f
      // 0c5: invokevirtual a/RE.O (Ljava/lang/String;F)La/RE;
      // 0c8: pop
      // 0c9: aload 3
      // 0ca: sipush 18931
      // 0cd: ldc2_w 9000951180008455117
      // 0d0: lload 1
      // 0d1: lxor
      // 0d2: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: aload 0
      // 0d8: getfield a/PH.h La/yZ;
      // 0db: ifnonnull 0ff
      // 0de: goto 0eb
      // 0e1: ldc2_w -567448681603772721
      // 0e4: lload 1
      // 0e5: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aload 0
      // 0ec: goto 0f9
      // 0ef: ldc2_w -567448681603772721
      // 0f2: lload 1
      // 0f3: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: getfield a/PH.K La/rq;
      // 0fc: ifnull 10d
      // 0ff: bipush 1
      // 100: goto 10e
      // 103: ldc2_w -567448681603772721
      // 106: lload 1
      // 107: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: bipush 0
      // 10e: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 111: pop
      // 112: aload 3
      // 113: sipush 11928
      // 116: ldc2_w 6536566238427421860
      // 119: lload 1
      // 11a: lxor
      // 11b: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: aload 5
      // 122: invokevirtual a/NU.rt ()Z
      // 125: aload 4
      // 127: ifnonnull 13b
      // 12a: ifeq 13e
      // 12d: goto 13a
      // 130: ldc2_w -567448681603772721
      // 133: lload 1
      // 134: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: bipush 1
      // 13b: goto 13f
      // 13e: bipush 0
      // 13f: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 142: pop
      // 143: aload 3
      // 144: sipush 1140
      // 147: ldc2_w 1633545738032035407
      // 14a: lconst_0
      // 14b: lload 1
      // 14c: lcmp
      // 14d: ifgt 170
      // 150: lload 1
      // 151: lxor
      // 152: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: aload 0
      // 158: getfield a/PH.i La/w8;
      // 15b: invokevirtual a/w8.K ()I
      // 15e: aload 4
      // 160: ifnonnull 197
      // 163: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 166: pop
      // 167: aload 3
      // 168: sipush 23007
      // 16b: ldc2_w 7556602063357275116
      // 16e: lload 1
      // 16f: lxor
      // 170: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: aload 0
      // 176: getfield a/PH.K La/rq;
      // 179: ifnonnull 19a
      // 17c: goto 189
      // 17f: ldc2_w -567448681603772721
      // 182: lload 1
      // 183: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: bipush 0
      // 18a: goto 197
      // 18d: ldc2_w -567448681603772721
      // 190: lload 1
      // 191: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: athrow
      // 197: goto 19b
      // 19a: bipush 1
      // 19b: invokevirtual a/RE.N (Ljava/lang/String;I)La/RE;
      // 19e: pop
      // 19f: aload 3
      // 1a0: sipush 10538
      // 1a3: ldc2_w 914806938053974803
      // 1a6: lload 1
      // 1a7: lxor
      // 1a8: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: aload 8
      // 1af: aload 4
      // 1b1: ifnonnull 1d4
      // 1b4: ifnonnull 1d2
      // 1b7: goto 1c4
      // 1ba: ldc2_w -567448681603772721
      // 1bd: lload 1
      // 1be: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: fconst_0
      // 1c5: goto 1da
      // 1c8: ldc2_w -567448681603772721
      // 1cb: lload 1
      // 1cc: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: aload 8
      // 1d4: invokeinterface a/rq.T ()I 1
      // 1d9: i2f
      // 1da: aload 8
      // 1dc: aload 4
      // 1de: ifnonnull 201
      // 1e1: ifnonnull 1ff
      // 1e4: goto 1f1
      // 1e7: ldc2_w -567448681603772721
      // 1ea: lload 1
      // 1eb: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: athrow
      // 1f1: fconst_0
      // 1f2: goto 207
      // 1f5: ldc2_w -567448681603772721
      // 1f8: lload 1
      // 1f9: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: athrow
      // 1ff: aload 8
      // 201: invokeinterface a/rq.n ()I 1
      // 206: i2f
      // 207: invokevirtual a/RE.l (Ljava/lang/String;FF)La/RE;
      // 20a: pop
      // 20b: aload 3
      // 20c: sipush 12433
      // 20f: ldc2_w 8693399159527899817
      // 212: lload 1
      // 213: lxor
      // 214: invokedynamic l (IJ)Ljava/lang/String; bsm=a/PH.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: aload 0
      // 21a: getfield a/PH.f Z
      // 21d: ifeq 230
      // 220: getstatic a/PH.E [F
      // 223: goto 233
      // 226: ldc2_w -567448681603772721
      // 229: lload 1
      // 22a: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: athrow
      // 230: invokestatic a/fo.d ()[F
      // 233: invokevirtual a/RE.q (Ljava/lang/String;[F)La/RE;
      // 236: aload 4
      // 238: ifnonnull 273
      // 23b: pop
      // 23c: aload 0
      // 23d: getfield a/PH.i La/w8;
      // 240: invokevirtual a/w8.R ()Z
      // 243: ifeq 27a
      // 246: goto 253
      // 249: ldc2_w -567448681603772721
      // 24c: lload 1
      // 24d: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: athrow
      // 253: aload 0
      // 254: getfield a/PH.X La/CNw;
      // 257: aload 0
      // 258: getfield a/PH.a La/pD;
      // 25b: aconst_null
      // 25c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 25f: checkcast a/pD
      // 262: invokevirtual a/CNw.D (La/pD;)V
      // 265: aload 3
      // 266: goto 273
      // 269: ldc2_w -567448681603772721
      // 26c: lload 1
      // 26d: invokedynamic ö (Ljava/lang/Object;JJ)La/Pl; bsm=a/PH.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: athrow
      // 273: aload 0
      // 274: getfield a/PH.X La/CNw;
      // 277: invokestatic a/Ww.L (La/RE;La/CNw;)V
      // 27a: return
      // try (23 -> 102): 103 a/Pl
      // try (32 -> 108): 109 a/Pl
      // try (113 -> 117): 117 a/Pl
      // try (122 -> 135): 136 a/Pl
      // try (143 -> 171): 172 a/Pl
      // try (160 -> 177): 178 a/Pl
      // try (184 -> 196): 197 a/Pl
      // try (195 -> 203): 203 a/Pl
      // try (210 -> 214): 215 a/Pl
      // try (213 -> 221): 221 a/Pl
      // try (228 -> 241): 241 a/Pl
      // try (246 -> 254): 255 a/Pl
      // try (249 -> 268): 269 a/Pl
   }

   static {
      a();
      long var0 = b ^ 75212632940908L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[13];
      int var7 = 0;
      String var6 = "\u0001¾,\u000fX\u0099\u0081\"\u0014\u0099æ¿<489û\u0018£:³\u001d<\u001f \u0083\r\u0099P¾°ã_MÌ7ó\u008b\u0098ØS\u009cbgøuÂ\u0014Ê¯p\u008bÔ0(JB\u0018^¾\u0082gî) \n\u0016Þm\u0019å\t\u0017«n]\u008a\u0003¸\u008d¼s\u0018xü*cÃ5\u0081ã0\u0018¨\tÓVúJ«bRÃ\u0085}\u00833 è\u0006dI\u008d\u0019\u0015î7@N@`£{¯\u0003TÀ`èõ\u0088p:9¬U1XY\u0011\u0018\u0016\u0007\u00149\u0081£Ì«TÂ\u0086ý\u0080\u0004«÷\u0004Å¾Ï\f\u0004{ß \u0089ñ\u001aS!Üî¦p\u0015Ì.se\u0019xj.k\u0081ûÆ&à¸¯\u001bÏ¦\u0016#ú *íïýñ9à\u000e\u0003Iíñ4\u0082÷>â\u0086Ó8\"ýÜ?EVR\u0005\u0086¬\u001dd\u0018¤ff¸\u0097ö¤¿\u009c\u001a:\u0019ñ¦@¡\u008e¥äÈÁ9Õn\u0018W\u0092t\\`sÆ\u008f£±ýâ\u0007¿×jn°gÞ\u0096)CÆ 0\u0088ÂÚtZ\u0087æzü\u0017\u0086S½Mæ\u0094\u008fIóÖï\"dmDµ\u0091çÿ Ü";
      int var8 = "\u0001¾,\u000fX\u0099\u0081\"\u0014\u0099æ¿<489û\u0018£:³\u001d<\u001f \u0083\r\u0099P¾°ã_MÌ7ó\u008b\u0098ØS\u009cbgøuÂ\u0014Ê¯p\u008bÔ0(JB\u0018^¾\u0082gî) \n\u0016Þm\u0019å\t\u0017«n]\u008a\u0003¸\u008d¼s\u0018xü*cÃ5\u0081ã0\u0018¨\tÓVúJ«bRÃ\u0085}\u00833 è\u0006dI\u008d\u0019\u0015î7@N@`£{¯\u0003TÀ`èõ\u0088p:9¬U1XY\u0011\u0018\u0016\u0007\u00149\u0081£Ì«TÂ\u0086ý\u0080\u0004«÷\u0004Å¾Ï\f\u0004{ß \u0089ñ\u001aS!Üî¦p\u0015Ì.se\u0019xj.k\u0081ûÆ&à¸¯\u001bÏ¦\u0016#ú *íïýñ9à\u000e\u0003Iíñ4\u0082÷>â\u0086Ó8\"ýÜ?EVR\u0005\u0086¬\u001dd\u0018¤ff¸\u0097ö¤¿\u009c\u001a:\u0019ñ¦@¡\u008e¥äÈÁ9Õn\u0018W\u0092t\\`sÆ\u008f£±ýâ\u0007¿×jn°gÞ\u0096)CÆ 0\u0088ÂÚtZ\u0087æzü\u0017\u0086S½Mæ\u0094\u008fIóÖï\"dmDµ\u0091çÿ Ü"
         .length();
      char var5 = 24;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new ConcurrentHashMap();
                     E = new float[]{1.0F, 1.0F, 1.0F, 1.0F};
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "§ç\bê-húÑ2Mñ\u0083\u0089Õm¬\u0018\u0094]\u009bøWL\u008eu¿ÏK\u00976z\u0019/\u008aüêsNî´!";
                  var8 = "§ç\bê-húÑ2Mñ\u0083\u0089Õm¬\u0018\u0094]\u009bøWL\u008eu¿ÏK\u00976z\u0019/\u008aüêsNî´!".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18971;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/PH", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/PH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 28;
         case 1 -> 15;
         case 2 -> 8;
         case 3 -> 29;
         case 4 -> 12;
         case 5 -> 3;
         case 6 -> 31;
         case 7 -> 21;
         case 8 -> 34;
         case 9 -> 10;
         case 10 -> 13;
         case 11 -> 5;
         case 12 -> 20;
         case 13 -> 48;
         case 14 -> 33;
         case 15 -> 43;
         case 16 -> 40;
         case 17 -> 14;
         case 18 -> 37;
         case 19 -> 22;
         case 20 -> 23;
         case 21 -> 35;
         case 22 -> 42;
         case 23 -> 58;
         case 24 -> 17;
         case 25 -> 52;
         case 26 -> 47;
         case 27 -> 36;
         case 28 -> 41;
         case 29 -> 30;
         case 30 -> 44;
         case 31 -> 49;
         case 32 -> 6;
         case 33 -> 57;
         case 34 -> 2;
         case 35 -> 63;
         case 36 -> 7;
         case 37 -> 27;
         case 38 -> 50;
         case 39 -> 61;
         case 40 -> 11;
         case 41 -> 62;
         case 42 -> 53;
         case 43 -> 18;
         case 44 -> 39;
         case 45 -> 46;
         case 46 -> 59;
         case 47 -> 38;
         case 48 -> 32;
         case 49 -> 9;
         case 50 -> 55;
         case 51 -> 51;
         case 52 -> 19;
         case 53 -> 45;
         case 54 -> 26;
         case 55 -> 60;
         case 56 -> 54;
         case 57 -> 1;
         case 58 -> 56;
         case 59 -> 25;
         case 60 -> 16;
         case 61 -> 4;
         case 62 -> 24;
         default -> 0;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "^B2\u0016";
      g[1] = "Ccmu";
      g[2] = "\u001dzF\\";
      g[3] = "F !\u0017e\u001d3\u0000*\u0018tRN\u00189\u001f}\u001b&";
      g[4] = ":\u007f\u0007$Bw1p\u0016k#y:{\u00121";
      g[5] = "r!p\u0002Y\u0006/8apR<2#s\u0017BS5)dp@L04s\u001fGF'S";
      g[6] = "\u001f,?k~s\u001f.nw\u0000z&n=ybsD$0qc\u0018";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, PH.class.getClassLoader());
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

      String var6 = j[var4];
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
            var12 = b(346947229157052L, 0L);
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

      String var6 = j[var4];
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
            var23 = b(346947229157052L, 0L);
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
            var23 = b(346947229157052L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 164 && var8 != 225 && var8 != 195 && var8 != 'M') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 246) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 195) {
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
         throw new RuntimeException("a/PH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
