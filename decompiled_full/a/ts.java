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

public class ts implements F5 {
   private static final iq[] F;
   private static final long u;
   private final BT p;
   private final AM f;
   private final List<Cut> g;
   private final List<List<mz>> x;
   private final aZ V;
   private final Runnable M;
   private wl C;
   private static final int R;
   private int E;
   private tt h;
   private static final long a = odd.HL(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap i;
   private static final Map j;
   private static final Object[] k = new Object[14];
   private static final String[] l = new String[14];

   public ts() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ts.a J
      // 03: ldc2_w 85158683688780
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: invokespecial java/lang/Object.<init> ()V
      // 0c: aload 0
      // 0d: new a/BT
      // 10: dup
      // 11: bipush 1
      // 12: invokespecial a/BT.<init> (Z)V
      // 15: putfield a/ts.p La/BT;
      // 18: aload 0
      // 19: invokestatic a/ia.N ()La/ia;
      // 1c: invokeinterface a/ia.i ()La/Ky; 1
      // 21: invokeinterface a/Ky.n ()La/AM; 1
      // 26: putfield a/ts.f La/AM;
      // 29: aload 0
      // 2a: new java/util/ArrayList
      // 2d: dup
      // 2e: invokespecial java/util/ArrayList.<init> ()V
      // 31: putfield a/ts.g Ljava/util/List;
      // 34: ldc2_w -2043420110459176616
      // 37: lload 1
      // 38: invokedynamic t (JJ)[I bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: aload 0
      // 3e: new java/util/ArrayList
      // 41: dup
      // 42: invokespecial java/util/ArrayList.<init> ()V
      // 45: putfield a/ts.x Ljava/util/List;
      // 48: astore 3
      // 49: aload 0
      // 4a: invokestatic a/aZ.I ()La/aZ;
      // 4d: putfield a/ts.V La/aZ;
      // 50: aload 0
      // 51: aload 0
      // 52: invokedynamic run (La/ts;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/ts.K ()V, ()V ]
      // 57: putfield a/ts.M Ljava/lang/Runnable;
      // 5a: aload 0
      // 5b: sipush 11466
      // 5e: ldc2_w 6832614748610236845
      // 61: lload 1
      // 62: lxor
      // 63: invokedynamic g (IJ)I bsm=a/ts.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: putfield a/ts.E I
      // 6b: aload 3
      // 6c: ifnull a0
      // 6f: ldc2_w -2043499399552149652
      // 72: lload 1
      // 73: invokedynamic t (JJ)Z bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: ifeq 96
      // 7b: goto 88
      // 7e: ldc2_w -2043077075056278485
      // 81: lload 1
      // 82: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: bipush 0
      // 89: goto 97
      // 8c: ldc2_w -2043077075056278485
      // 8f: lload 1
      // 90: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: bipush 1
      // 97: ldc2_w -2043208966062593111
      // 9a: lload 1
      // 9b: invokedynamic t (ZJJ)V bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: return
      // try (31 -> 51): 52 a/Pl
      // try (47 -> 58): 58 a/Pl
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.A) {
            return oD.R;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return null;
   }

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ts.a J
      // 003: ldc2_w 29563840783631
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 53387227313908
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 35000164876917
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 66082382040154
      // 01d: lxor
      // 01e: lstore 10
      // 020: pop2
      // 021: ldc2_w -5051060018567339237
      // 024: lload 4
      // 026: invokedynamic t (JJ)[I bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: invokestatic a/_P.U ()La/po;
      // 02e: astore 13
      // 030: astore 12
      // 032: aload 13
      // 034: aload 12
      // 036: ifnonnull 05b
      // 039: ifnonnull 059
      // 03c: goto 04a
      // 03f: ldc2_w -5051104013904535960
      // 042: lload 4
      // 044: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: athrow
      // 04a: aconst_null
      // 04b: goto 05e
      // 04e: ldc2_w -5051104013904535960
      // 051: lload 4
      // 053: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: aload 13
      // 05b: invokevirtual a/po.j ()La/tt;
      // 05e: astore 14
      // 060: aload 12
      // 062: ifnonnull 0de
      // 065: aload 14
      // 067: ifnull 0bd
      // 06a: goto 078
      // 06d: ldc2_w -5051104013904535960
      // 070: lload 4
      // 072: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: getstatic a/an.L La/mx;
      // 07b: aload 12
      // 07d: ifnonnull 0b5
      // 080: goto 08e
      // 083: ldc2_w -5051104013904535960
      // 086: lload 4
      // 088: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: invokeinterface a/mx.j ()La/CE2; 1
      // 093: ifnull 0bd
      // 096: goto 0a4
      // 099: ldc2_w -5051104013904535960
      // 09c: lload 4
      // 09e: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: getstatic a/an.L La/mx;
      // 0a7: goto 0b5
      // 0aa: ldc2_w -5051104013904535960
      // 0ad: lload 4
      // 0af: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: invokeinterface a/mx.B ()La/z1; 1
      // 0ba: ifnonnull 0df
      // 0bd: aload 0
      // 0be: lload 6
      // 0c0: bipush 1
      // 0c1: anewarray 4
      // 0c4: dup_x2
      // 0c5: dup_x2
      // 0c6: pop
      // 0c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ca: bipush 0
      // 0cb: swap
      // 0cc: aastore
      // 0cd: invokevirtual a/ts.Y ([Ljava/lang/Object;)V
      // 0d0: goto 0de
      // 0d3: ldc2_w -5051104013904535960
      // 0d6: lload 4
      // 0d8: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: return
      // 0df: aload 0
      // 0e0: aload 14
      // 0e2: lload 8
      // 0e4: bipush 2
      // 0e5: anewarray 4
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ee: bipush 1
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: bipush 0
      // 0f4: swap
      // 0f5: aastore
      // 0f6: invokevirtual a/ts.n ([Ljava/lang/Object;)V
      // 0f9: invokestatic a/_P.y ()La/Wf;
      // 0fc: invokevirtual a/Wf.e ()La/pd;
      // 0ff: invokevirtual a/pd.z ()La/pD;
      // 102: astore 15
      // 104: aload 3
      // 105: invokevirtual a/Dw.U ()La/C0D;
      // 108: astore 16
      // 10a: aload 0
      // 10b: aload 2
      // 10c: invokevirtual a/J.x ()La/wl;
      // 10f: putfield a/ts.C La/wl;
      // 112: aload 3
      // 113: aload 0
      // 114: getfield a/ts.M Ljava/lang/Runnable;
      // 117: invokevirtual a/Dw.J (Ljava/lang/Runnable;)V
      // 11a: getstatic a/Kf.G La/od;
      // 11d: bipush 0
      // 11e: invokestatic a/a2.O (La/pD;Z)La/Ey;
      // 121: astore 17
      // 123: aload 16
      // 125: getstatic a/a2.s La/CPq;
      // 128: aload 17
      // 12a: getstatic a/i3.Z La/i3;
      // 12d: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 130: astore 18
      // 132: aload 0
      // 133: getfield a/ts.g Ljava/util/List;
      // 136: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 13b: astore 19
      // 13d: aload 19
      // 13f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 144: ifeq 175
      // 147: aload 19
      // 149: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 14e: checkcast a/Cut
      // 151: astore 20
      // 153: aload 12
      // 155: ifnonnull 1a6
      // 158: aload 18
      // 15a: aload 20
      // 15c: getstatic a/od.T La/od;
      // 15f: invokevirtual a/bT.r (La/Cut;La/od;)V
      // 162: aload 12
      // 164: ifnull 13d
      // 167: goto 175
      // 16a: ldc2_w -5051104013904535960
      // 16d: lload 4
      // 16f: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: aload 0
      // 176: lload 10
      // 178: aload 3
      // 179: aload 16
      // 17b: aload 15
      // 17d: aload 14
      // 17f: invokevirtual a/tt.J ()La/W5;
      // 182: bipush 5
      // 183: anewarray 4
      // 186: dup_x1
      // 187: swap
      // 188: bipush 4
      // 189: swap
      // 18a: aastore
      // 18b: dup_x1
      // 18c: swap
      // 18d: bipush 3
      // 18e: swap
      // 18f: aastore
      // 190: dup_x1
      // 191: swap
      // 192: bipush 2
      // 193: swap
      // 194: aastore
      // 195: dup_x1
      // 196: swap
      // 197: bipush 1
      // 198: swap
      // 199: aastore
      // 19a: dup_x2
      // 19b: dup_x2
      // 19c: pop
      // 19d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a0: bipush 0
      // 1a1: swap
      // 1a2: aastore
      // 1a3: invokevirtual a/ts.U ([Ljava/lang/Object;)V
      // 1a6: return
      // try (24 -> 28): 29 a/Pl
      // try (27 -> 35): 35 a/Pl
      // try (42 -> 46): 47 a/Pl
      // try (44 -> 54): 55 a/Pl
      // try (51 -> 61): 62 a/Pl
      // try (59 -> 67): 68 a/Pl
      // try (72 -> 86): 87 a/Pl
      // try (146 -> 154): 155 a/Pl
   }

   private void U(Object[] var1) {
      long var5 = (Long)var1[0];
      pD var7 = (pD)var1[3];
      W5 var2 = (W5)var1[4];
      var5 = a ^ var5;
      long var10001 = var5 ^ 63874366791726L;
      int var8 = (int)((var5 ^ 63874366791726L) >>> 32);
      int var9 = (int)((var5 ^ 63874366791726L) << 32 >>> 48);
      int var10 = (int)(var10001 << 48 >>> 48);
      Object[] var10006 = new Object[]{null, null, null, Integer.valueOf((char)var10)};
      var10006[2] = var9;
      var10006[1] = var8;
      var10006[0] = var2;
      this.K(var10006);
      int[] var10000 = c<"t">(2978584413706531754L, var5);
      C0D var12 = ((Dw)var1[1]).m(var7, this.p.j().O(), this.p.R().O(), this.p.F().c());
      int[] var11 = var10000;

      for (List var14 : this.x) {
         BW.o((C0D)var1[2], var14, var7, true, 1.2F, od.T);
         BW.o(var12, var14, var7, true, 1.2F, od.T);
         if (var11 != null) {
            break;
         }
      }
   }

   private void K(Object[] param1) {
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
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 2
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 5
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast a/W5
      // 027: astore 3
      // 028: pop
      // 029: iload 5
      // 02b: i2l
      // 02c: bipush 32
      // 02e: lshl
      // 02f: iload 4
      // 031: i2l
      // 032: bipush 48
      // 034: lshl
      // 035: bipush 32
      // 037: lushr
      // 038: lor
      // 039: iload 2
      // 03a: i2l
      // 03b: bipush 48
      // 03d: lshl
      // 03e: bipush 48
      // 040: lushr
      // 041: lor
      // 042: getstatic a/ts.a J
      // 045: lxor
      // 046: lstore 6
      // 048: ldc2_w -7668783948037320849
      // 04b: lload 6
      // 04d: invokedynamic t (JJ)[I bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: astore 8
      // 054: aload 0
      // 055: getfield a/ts.x Ljava/util/List;
      // 058: invokeinterface java/util/List.isEmpty ()Z 1
      // 05d: aload 8
      // 05f: ifnonnull 0c3
      // 062: ifeq 0c2
      // 065: goto 073
      // 068: ldc2_w -7668827914112945636
      // 06b: lload 6
      // 06d: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: bipush 0
      // 074: istore 9
      // 076: iload 9
      // 078: sipush 6890
      // 07b: ldc2_w 8126083649626952118
      // 07e: lload 6
      // 080: lxor
      // 081: invokedynamic g (IJ)I bsm=a/ts.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: if_icmpge 0c2
      // 089: aload 0
      // 08a: getfield a/ts.x Ljava/util/List;
      // 08d: new java/util/ArrayList
      // 090: dup
      // 091: getstatic a/mz.g La/mz;
      // 094: getstatic a/mz.g La/mz;
      // 097: invokestatic java/util/List.of (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/List;
      // 09a: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 09d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0a2: aload 8
      // 0a4: ifnonnull 0c3
      // 0a7: pop
      // 0a8: aload 8
      // 0aa: iinc 9 1
      // 0ad: ifnull 076
      // 0b0: iload 2
      // 0b1: iflt 089
      // 0b4: goto 0c2
      // 0b7: ldc2_w -7668827914112945636
      // 0ba: lload 6
      // 0bc: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: bipush 2
      // 0c3: newarray 7
      // 0c5: dup
      // 0c6: bipush 0
      // 0c7: aload 3
      // 0c8: getfield a/W5.Z D
      // 0cb: dastore
      // 0cc: dup
      // 0cd: bipush 1
      // 0ce: aload 3
      // 0cf: getfield a/W5.U D
      // 0d2: dastore
      // 0d3: astore 9
      // 0d5: bipush 2
      // 0d6: newarray 7
      // 0d8: dup
      // 0d9: bipush 0
      // 0da: aload 3
      // 0db: getfield a/W5.p D
      // 0de: dastore
      // 0df: dup
      // 0e0: bipush 1
      // 0e1: aload 3
      // 0e2: getfield a/W5.I D
      // 0e5: dastore
      // 0e6: astore 10
      // 0e8: bipush 2
      // 0e9: newarray 7
      // 0eb: dup
      // 0ec: bipush 0
      // 0ed: aload 3
      // 0ee: getfield a/W5.c D
      // 0f1: dastore
      // 0f2: dup
      // 0f3: bipush 1
      // 0f4: aload 3
      // 0f5: getfield a/W5.D D
      // 0f8: dastore
      // 0f9: astore 11
      // 0fb: bipush 0
      // 0fc: istore 12
      // 0fe: bipush 0
      // 0ff: istore 13
      // 101: iload 13
      // 103: bipush 2
      // 104: if_icmpge 197
      // 107: aload 8
      // 109: ifnonnull 19f
      // 10c: bipush 0
      // 10d: istore 14
      // 10f: iload 14
      // 111: bipush 2
      // 112: if_icmpge 18a
      // 115: aload 0
      // 116: iload 12
      // 118: aload 9
      // 11a: bipush 0
      // 11b: daload
      // 11c: aload 10
      // 11e: iload 13
      // 120: daload
      // 121: aload 11
      // 123: iload 14
      // 125: daload
      // 126: aload 8
      // 128: ifnonnull 282
      // 12b: aload 9
      // 12d: bipush 1
      // 12e: daload
      // 12f: aload 10
      // 131: iload 13
      // 133: daload
      // 134: aload 11
      // 136: iload 14
      // 138: daload
      // 139: bipush 7
      // 13b: anewarray 4
      // 13e: dup_x2
      // 13f: dup_x2
      // 140: pop
      // 141: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 144: bipush 6
      // 146: swap
      // 147: aastore
      // 148: dup_x2
      // 149: dup_x2
      // 14a: pop
      // 14b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 14e: bipush 5
      // 14f: swap
      // 150: aastore
      // 151: dup_x2
      // 152: dup_x2
      // 153: pop
      // 154: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 157: bipush 4
      // 158: swap
      // 159: aastore
      // 15a: dup_x2
      // 15b: dup_x2
      // 15c: pop
      // 15d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 160: bipush 3
      // 161: swap
      // 162: aastore
      // 163: dup_x2
      // 164: dup_x2
      // 165: pop
      // 166: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 169: bipush 2
      // 16a: swap
      // 16b: aastore
      // 16c: dup_x2
      // 16d: dup_x2
      // 16e: pop
      // 16f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 172: bipush 1
      // 173: swap
      // 174: aastore
      // 175: dup_x1
      // 176: swap
      // 177: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17a: bipush 0
      // 17b: swap
      // 17c: aastore
      // 17d: invokevirtual a/ts.v ([Ljava/lang/Object;)I
      // 180: istore 12
      // 182: aload 8
      // 184: iinc 14 1
      // 187: ifnull 10f
      // 18a: iload 5
      // 18c: ifle 2f6
      // 18f: iinc 13 1
      // 192: aload 8
      // 194: ifnull 101
      // 197: iload 4
      // 199: ifle 19f
      // 19c: bipush 0
      // 19d: istore 13
      // 19f: iload 13
      // 1a1: iload 4
      // 1a3: ifle 260
      // 1a6: bipush 2
      // 1a7: if_icmpge 25a
      // 1aa: aload 8
      // 1ac: ifnonnull 262
      // 1af: goto 1bd
      // 1b2: ldc2_w -7668827914112945636
      // 1b5: lload 6
      // 1b7: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: bipush 0
      // 1be: istore 14
      // 1c0: iload 14
      // 1c2: bipush 2
      // 1c3: if_icmpge 252
      // 1c6: aload 0
      // 1c7: iload 12
      // 1c9: aload 9
      // 1cb: iload 13
      // 1cd: daload
      // 1ce: aload 10
      // 1d0: bipush 0
      // 1d1: daload
      // 1d2: aload 11
      // 1d4: iload 14
      // 1d6: daload
      // 1d7: aload 9
      // 1d9: iload 13
      // 1db: daload
      // 1dc: aload 10
      // 1de: bipush 1
      // 1df: daload
      // 1e0: aload 11
      // 1e2: iload 14
      // 1e4: daload
      // 1e5: bipush 7
      // 1e7: anewarray 4
      // 1ea: dup_x2
      // 1eb: dup_x2
      // 1ec: pop
      // 1ed: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f0: bipush 6
      // 1f2: swap
      // 1f3: aastore
      // 1f4: dup_x2
      // 1f5: dup_x2
      // 1f6: pop
      // 1f7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1fa: bipush 5
      // 1fb: swap
      // 1fc: aastore
      // 1fd: dup_x2
      // 1fe: dup_x2
      // 1ff: pop
      // 200: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 203: bipush 4
      // 204: swap
      // 205: aastore
      // 206: dup_x2
      // 207: dup_x2
      // 208: pop
      // 209: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 20c: bipush 3
      // 20d: swap
      // 20e: aastore
      // 20f: dup_x2
      // 210: dup_x2
      // 211: pop
      // 212: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 215: bipush 2
      // 216: swap
      // 217: aastore
      // 218: dup_x2
      // 219: dup_x2
      // 21a: pop
      // 21b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 21e: bipush 1
      // 21f: swap
      // 220: aastore
      // 221: dup_x1
      // 222: swap
      // 223: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 226: bipush 0
      // 227: swap
      // 228: aastore
      // 229: invokevirtual a/ts.v ([Ljava/lang/Object;)I
      // 22c: istore 12
      // 22e: aload 8
      // 230: iload 4
      // 232: ifle 257
      // 235: ifnonnull 255
      // 238: iinc 14 1
      // 23b: aload 8
      // 23d: ifnull 1c0
      // 240: iload 2
      // 241: iflt 22e
      // 244: goto 252
      // 247: ldc2_w -7668827914112945636
      // 24a: lload 6
      // 24c: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: athrow
      // 252: iinc 13 1
      // 255: aload 8
      // 257: ifnull 19f
      // 25a: iload 4
      // 25c: ifle 19f
      // 25f: bipush 0
      // 260: istore 13
      // 262: iload 13
      // 264: bipush 2
      // 265: if_icmpge 2f6
      // 268: bipush 0
      // 269: istore 14
      // 26b: iload 14
      // 26d: bipush 2
      // 26e: if_icmpge 2ea
      // 271: aload 0
      // 272: iload 12
      // 274: aload 9
      // 276: iload 13
      // 278: daload
      // 279: aload 10
      // 27b: iload 14
      // 27d: daload
      // 27e: aload 11
      // 280: bipush 0
      // 281: daload
      // 282: aload 9
      // 284: iload 13
      // 286: daload
      // 287: aload 10
      // 289: iload 14
      // 28b: daload
      // 28c: aload 11
      // 28e: bipush 1
      // 28f: daload
      // 290: bipush 7
      // 292: anewarray 4
      // 295: dup_x2
      // 296: dup_x2
      // 297: pop
      // 298: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 29b: bipush 6
      // 29d: swap
      // 29e: aastore
      // 29f: dup_x2
      // 2a0: dup_x2
      // 2a1: pop
      // 2a2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a5: bipush 5
      // 2a6: swap
      // 2a7: aastore
      // 2a8: dup_x2
      // 2a9: dup_x2
      // 2aa: pop
      // 2ab: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ae: bipush 4
      // 2af: swap
      // 2b0: aastore
      // 2b1: dup_x2
      // 2b2: dup_x2
      // 2b3: pop
      // 2b4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2b7: bipush 3
      // 2b8: swap
      // 2b9: aastore
      // 2ba: dup_x2
      // 2bb: dup_x2
      // 2bc: pop
      // 2bd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2c0: bipush 2
      // 2c1: swap
      // 2c2: aastore
      // 2c3: dup_x2
      // 2c4: dup_x2
      // 2c5: pop
      // 2c6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2c9: bipush 1
      // 2ca: swap
      // 2cb: aastore
      // 2cc: dup_x1
      // 2cd: swap
      // 2ce: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d1: bipush 0
      // 2d2: swap
      // 2d3: aastore
      // 2d4: invokevirtual a/ts.v ([Ljava/lang/Object;)I
      // 2d7: aload 8
      // 2d9: ifnonnull 264
      // 2dc: istore 12
      // 2de: aload 8
      // 2e0: iload 2
      // 2e1: ifle 2f3
      // 2e4: iinc 14 1
      // 2e7: ifnull 26b
      // 2ea: iload 2
      // 2eb: iflt 2fb
      // 2ee: iinc 13 1
      // 2f1: aload 8
      // 2f3: ifnull 262
      // 2f6: iload 5
      // 2f8: ifle 268
      // 2fb: return
      // try (50 -> 56): 57 a/Pl
      // try (70 -> 85): 88 a/Pl
      // try (231 -> 238): 239 a/Pl
      // try (320 -> 327): 330 a/Pl
   }

   private int v(Object[] var1) {
      int var14 = (Integer)var1[0];
      List var15 = this.x.get(var14);
      var15.set(0, new mz((Double)var1[1], (Double)var1[2], (Double)var1[3]));
      var15.set(1, new mz((Double)var1[4], (Double)var1[5], (Double)var1[6]));
      return var14 + 1;
   }

   private void Y(Object[] param1) {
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
      // 0c: getstatic a/ts.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 6050588479156275460
      // 15: lload 2
      // 16: invokedynamic t (JJ)[I bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 62
      // 23: getfield a/ts.E I
      // 26: bipush -1
      // 27: if_icmpne 42
      // 2a: goto 37
      // 2d: ldc2_w 6051107473767036023
      // 30: lload 2
      // 31: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: return
      // 38: ldc2_w 6051107473767036023
      // 3b: lload 2
      // 3c: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 0
      // 43: sipush 11466
      // 46: ldc2_w 6832524682996785649
      // 49: lload 2
      // 4a: lxor
      // 4b: invokedynamic g (IJ)I bsm=a/ts.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: putfield a/ts.E I
      // 53: aload 0
      // 54: aconst_null
      // 55: putfield a/ts.h La/tt;
      // 58: aload 0
      // 59: getfield a/ts.g Ljava/util/List;
      // 5c: invokeinterface java/util/List.clear ()V 1
      // 61: aload 0
      // 62: getfield a/ts.f La/AM;
      // 65: invokeinterface a/AM.W ()V 1
      // 6a: return
      // try (16 -> 22): 23 a/Pl
      // try (19 -> 28): 28 a/Pl
   }

   private void K() {
      this.f.Z(0.5F, this.C);
   }

   private void n(Object[] param1) {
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
      // 004: checkcast a/tt
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic a/ts.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w 130853132645834
      // 01e: lxor
      // 01f: lstore 5
      // 021: pop2
      // 022: ldc2_w 7456040622063058309
      // 025: lload 3
      // 026: invokedynamic t (JJ)[I bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 7
      // 02d: aload 0
      // 02e: aload 7
      // 030: ifnonnull 055
      // 033: getfield a/ts.h La/tt;
      // 036: aload 2
      // 037: if_acmpne 0ab
      // 03a: goto 047
      // 03d: ldc2_w 7455979065389170934
      // 040: lload 3
      // 041: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: aload 0
      // 048: goto 055
      // 04b: ldc2_w 7455979065389170934
      // 04e: lload 3
      // 04f: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 7
      // 057: ifnonnull 07f
      // 05a: getfield a/ts.E I
      // 05d: aload 2
      // 05e: invokevirtual a/tt.E ()I
      // 061: if_icmpne 0ab
      // 064: goto 071
      // 067: ldc2_w 7455979065389170934
      // 06a: lload 3
      // 06b: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: aload 0
      // 072: goto 07f
      // 075: ldc2_w 7455979065389170934
      // 078: lload 3
      // 079: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: getfield a/ts.V La/aZ;
      // 082: sipush 29910
      // 085: ldc2_w 6879295674895260492
      // 088: lload 3
      // 089: lxor
      // 08a: invokedynamic d (IJ)J bsm=a/ts.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: invokevirtual a/aZ.C (J)Z
      // 092: aload 7
      // 094: ifnonnull 0a8
      // 097: ifne 0ab
      // 09a: goto 0a7
      // 09d: ldc2_w 7455979065389170934
      // 0a0: lload 3
      // 0a1: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: bipush 1
      // 0a8: goto 0ac
      // 0ab: bipush 0
      // 0ac: istore 8
      // 0ae: lload 3
      // 0af: lconst_1
      // 0b0: lcmp
      // 0b1: ifle 0b9
      // 0b4: aload 7
      // 0b6: ifnonnull 0fc
      // 0b9: iload 8
      // 0bb: ifeq 0d6
      // 0be: goto 0cb
      // 0c1: ldc2_w 7455979065389170934
      // 0c4: lload 3
      // 0c5: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: return
      // 0cc: ldc2_w 7455979065389170934
      // 0cf: lload 3
      // 0d0: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: aload 0
      // 0d7: aload 2
      // 0d8: invokevirtual a/tt.E ()I
      // 0db: putfield a/ts.E I
      // 0de: aload 0
      // 0df: aload 2
      // 0e0: putfield a/ts.h La/tt;
      // 0e3: aload 0
      // 0e4: getfield a/ts.V La/aZ;
      // 0e7: invokevirtual a/aZ.W ()V
      // 0ea: aload 0
      // 0eb: getfield a/ts.f La/AM;
      // 0ee: invokeinterface a/AM.W ()V 1
      // 0f3: aload 0
      // 0f4: getfield a/ts.g Ljava/util/List;
      // 0f7: invokeinterface java/util/List.clear ()V 1
      // 0fc: aload 2
      // 0fd: invokevirtual a/tt.J ()La/W5;
      // 100: astore 9
      // 102: aload 9
      // 104: invokevirtual a/W5.r ()D
      // 107: dconst_0
      // 108: dcmpg
      // 109: dup
      // 10a: istore 15
      // 10c: aload 7
      // 10e: ifnonnull 15b
      // 111: ifle 13e
      // 114: goto 121
      // 117: ldc2_w 7455979065389170934
      // 11a: lload 3
      // 11b: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: iload 15
      // 123: sipush 26349
      // 126: ldc2_w 116878645224660830
      // 129: lconst_0
      // 12a: lload 3
      // 12b: lcmp
      // 12c: ifgt 148
      // 12f: lload 3
      // 130: lxor
      // 131: invokedynamic g (IJ)I bsm=a/ts.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ixor
      // 137: istore 16
      // 139: aload 7
      // 13b: ifnull 338
      // 13e: iload 15
      // 140: sipush 3727
      // 143: ldc2_w 2308344511858521912
      // 146: lload 3
      // 147: lxor
      // 148: invokedynamic g (IJ)I bsm=a/ts.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ixor
      // 14e: goto 15b
      // 151: ldc2_w 7455979065389170934
      // 154: lload 3
      // 155: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: istore 16
      // 15d: aload 7
      // 15f: ifnull 338
      // 162: aload 9
      // 164: invokevirtual a/W5.X ()D
      // 167: dconst_0
      // 168: dcmpg
      // 169: dup
      // 16a: aload 7
      // 16c: ifnonnull 1c6
      // 16f: lconst_0
      // 170: lload 3
      // 171: lcmp
      // 172: ifgt 34a
      // 175: goto 182
      // 178: ldc2_w 7455979065389170934
      // 17b: lload 3
      // 17c: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: istore 15
      // 184: lconst_1
      // 185: lload 3
      // 186: lcmp
      // 187: ifge 1ac
      // 18a: ifle 1aa
      // 18d: iload 15
      // 18f: sipush 14193
      // 192: ldc2_w 1178833792534154945
      // 195: lload 3
      // 196: lxor
      // 197: invokedynamic g (IJ)I bsm=a/ts.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: lconst_1
      // 19d: lload 3
      // 19e: lcmp
      // 19f: ifge 34a
      // 1a2: ixor
      // 1a3: istore 16
      // 1a5: aload 7
      // 1a7: ifnull 338
      // 1aa: iload 15
      // 1ac: sipush 4334
      // 1af: ldc2_w 2491461916879497562
      // 1b2: lload 3
      // 1b3: lxor
      // 1b4: invokedynamic g (IJ)I bsm=a/ts.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: goto 1c6
      // 1bc: ldc2_w 7455979065389170934
      // 1bf: lload 3
      // 1c0: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: athrow
      // 1c6: ixor
      // 1c7: lload 3
      // 1c8: lconst_1
      // 1c9: lcmp
      // 1ca: iflt 34b
      // 1cd: istore 16
      // 1cf: aload 7
      // 1d1: ifnull 338
      // 1d4: aload 9
      // 1d6: invokevirtual a/W5.w ()D
      // 1d9: dconst_0
      // 1da: dcmpg
      // 1db: dup
      // 1dc: aload 7
      // 1de: ifnonnull 23a
      // 1e1: lload 3
      // 1e2: lconst_0
      // 1e3: lcmp
      // 1e4: iflt 34a
      // 1e7: goto 1f4
      // 1ea: ldc2_w 7455979065389170934
      // 1ed: lload 3
      // 1ee: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: athrow
      // 1f4: istore 15
      // 1f6: ldc2_w -2602437604957854392
      // 1f9: lload 3
      // 1fa: lcmp
      // 1fb: ifge 220
      // 1fe: ifgt 21e
      // 201: iload 15
      // 203: sipush 10103
      // 206: ldc2_w 13285578171391685
      // 209: lload 3
      // 20a: lload 3
      // 20b: lconst_1
      // 20c: lcmp
      // 20d: iflt 344
      // 210: lxor
      // 211: invokedynamic g (IJ)I bsm=a/ts.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: ixor
      // 217: istore 16
      // 219: aload 7
      // 21b: ifnull 338
      // 21e: iload 15
      // 220: sipush 22006
      // 223: ldc2_w 6024352372476800071
      // 226: lload 3
      // 227: lxor
      // 228: invokedynamic g (IJ)I bsm=a/ts.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: goto 23a
      // 230: ldc2_w 7455979065389170934
      // 233: lload 3
      // 234: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: athrow
      // 23a: ixor
      // 23b: lconst_0
      // 23c: lload 3
      // 23d: lcmp
      // 23e: ifge 34b
      // 241: istore 16
      // 243: aload 7
      // 245: ifnull 338
      // 248: return
      // 249: new a/wg
      // 24c: dup
      // 24d: invokespecial a/wg.<init> ()V
      // 250: astore 10
      // 252: aload 9
      // 254: getfield a/W5.p D
      // 257: d2i
      // 258: istore 11
      // 25a: iload 11
      // 25c: i2d
      // 25d: aload 9
      // 25f: getfield a/W5.I D
      // 262: dcmpg
      // 263: ifge 337
      // 266: aload 9
      // 268: getfield a/W5.c D
      // 26b: d2i
      // 26c: istore 12
      // 26e: iload 12
      // 270: i2d
      // 271: aload 9
      // 273: getfield a/W5.D D
      // 276: dcmpg
      // 277: ifge 329
      // 27a: aload 9
      // 27c: aload 7
      // 27e: ifnonnull 268
      // 281: getfield a/W5.Z D
      // 284: lconst_0
      // 285: lload 3
      // 286: lcmp
      // 287: ifgt 271
      // 28a: d2i
      // 28b: istore 13
      // 28d: iload 13
      // 28f: i2d
      // 290: aload 9
      // 292: getfield a/W5.U D
      // 295: dcmpg
      // 296: ifge 31b
      // 299: aload 2
      // 29a: aload 10
      // 29c: iload 13
      // 29e: iload 11
      // 2a0: iload 12
      // 2a2: invokevirtual a/wg.n (III)La/wg;
      // 2a5: invokevirtual a/tt.i (La/wX;)La/i9;
      // 2a8: astore 14
      // 2aa: aload 7
      // 2ac: lload 3
      // 2ad: lconst_0
      // 2ae: lcmp
      // 2af: ifle 326
      // 2b2: ifnonnull 324
      // 2b5: aload 14
      // 2b7: ifnonnull 2df
      // 2ba: goto 2c7
      // 2bd: ldc2_w 7455979065389170934
      // 2c0: lload 3
      // 2c1: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: athrow
      // 2c7: aload 7
      // 2c9: lconst_1
      // 2ca: lload 3
      // 2cb: lcmp
      // 2cc: ifge 318
      // 2cf: ifnull 313
      // 2d2: goto 2df
      // 2d5: ldc2_w 7455979065389170934
      // 2d8: lload 3
      // 2d9: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: athrow
      // 2df: aload 0
      // 2e0: aload 2
      // 2e1: aload 10
      // 2e3: aload 14
      // 2e5: lload 5
      // 2e7: bipush 4
      // 2e8: anewarray 4
      // 2eb: dup_x2
      // 2ec: dup_x2
      // 2ed: pop
      // 2ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f1: bipush 3
      // 2f2: swap
      // 2f3: aastore
      // 2f4: dup_x1
      // 2f5: swap
      // 2f6: bipush 2
      // 2f7: swap
      // 2f8: aastore
      // 2f9: dup_x1
      // 2fa: swap
      // 2fb: bipush 1
      // 2fc: swap
      // 2fd: aastore
      // 2fe: dup_x1
      // 2ff: swap
      // 300: bipush 0
      // 301: swap
      // 302: aastore
      // 303: invokevirtual a/ts.R ([Ljava/lang/Object;)V
      // 306: goto 313
      // 309: ldc2_w 7455979065389170934
      // 30c: lload 3
      // 30d: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: athrow
      // 313: iinc 13 1
      // 316: aload 7
      // 318: ifnull 28d
      // 31b: lconst_0
      // 31c: lload 3
      // 31d: lcmp
      // 31e: ifge 324
      // 321: iinc 12 1
      // 324: aload 7
      // 326: ifnull 26e
      // 329: lconst_1
      // 32a: lload 3
      // 32b: lcmp
      // 32c: ifgt 26e
      // 32f: iinc 11 1
      // 332: aload 7
      // 334: ifnull 25a
      // 337: return
      // 338: iload 16
      // 33a: iload 15
      // 33c: ixor
      // 33d: sipush 14193
      // 340: ldc2_w 1178833792534154945
      // 343: lload 3
      // 344: lxor
      // 345: invokedynamic g (IJ)I bsm=a/ts.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: ixor
      // 34b: tableswitch 37 0 5 -375 -258 -259 -259 -259 -489
      // 370: aconst_null
      // 371: athrow
      // try (27 -> 33): 34 a/Pl
      // try (30 -> 39): 40 a/Pl
      // try (44 -> 50): 51 a/Pl
      // try (46 -> 56): 57 a/Pl
      // try (61 -> 71): 72 a/Pl
      // try (84 -> 88): 89 a/Pl
      // try (86 -> 94): 94 a/Pl
      // try (123 -> 126): 127 a/Pl
      // try (143 -> 152): 153 a/Pl
      // try (158 -> 167): 172 a/Pl
      // try (194 -> 202): 203 a/Pl
      // try (213 -> 222): 227 a/Pl
      // try (249 -> 257): 258 a/Pl
      // try (319 -> 327): 328 a/Pl
      // try (325 -> 338): 339 a/Pl
      // try (332 -> 373): 374 a/Pl
   }

   private void R(Object[] param1) {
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
      // 004: checkcast a/wX
      // 007: astore 5
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast a/i9
      // 00f: astore 2
      // 010: dup
      // 011: bipush 0
      // 012: aaload
      // 013: checkcast a/tt
      // 016: astore 6
      // 018: dup
      // 019: bipush 3
      // 01a: aaload
      // 01b: checkcast java/lang/Long
      // 01e: invokevirtual java/lang/Long.longValue ()J
      // 021: lstore 3
      // 022: pop
      // 023: getstatic a/ts.a J
      // 026: lload 3
      // 027: lxor
      // 028: lstore 3
      // 029: lload 3
      // 02a: dup2
      // 02b: ldc2_w 31064254243046
      // 02e: lxor
      // 02f: lstore 7
      // 031: pop2
      // 032: ldc2_w -8189673347294587740
      // 035: lload 3
      // 036: invokedynamic t (JJ)[I bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: getstatic a/an.L La/mx;
      // 03e: invokeinterface a/mx.j ()La/CE2; 1
      // 043: aload 5
      // 045: invokeinterface a/CE2.R (La/wX;)La/i9; 2
      // 04a: astore 10
      // 04c: astore 9
      // 04e: aload 10
      // 050: aload 9
      // 052: ifnonnull 076
      // 055: aload 2
      // 056: invokestatic a/nX.g (La/i9;La/i9;)Z
      // 059: ifeq 074
      // 05c: goto 069
      // 05f: ldc2_w -8189312692285888041
      // 062: lload 3
      // 063: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: return
      // 06a: ldc2_w -8189312692285888041
      // 06d: lload 3
      // 06e: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 10
      // 076: invokeinterface a/i9.h ()Z 1
      // 07b: aload 9
      // 07d: ifnonnull 12d
      // 080: ifeq 10b
      // 083: goto 090
      // 086: ldc2_w -8189312692285888041
      // 089: lload 3
      // 08a: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: aload 6
      // 092: lload 7
      // 094: aload 5
      // 096: aload 2
      // 097: bipush 4
      // 098: anewarray 4
      // 09b: dup_x1
      // 09c: swap
      // 09d: bipush 3
      // 09e: swap
      // 09f: aastore
      // 0a0: dup_x1
      // 0a1: swap
      // 0a2: bipush 2
      // 0a3: swap
      // 0a4: aastore
      // 0a5: dup_x2
      // 0a6: dup_x2
      // 0a7: pop
      // 0a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ab: bipush 1
      // 0ac: swap
      // 0ad: aastore
      // 0ae: dup_x1
      // 0af: swap
      // 0b0: bipush 0
      // 0b1: swap
      // 0b2: aastore
      // 0b3: invokestatic a/ts.U ([Ljava/lang/Object;)I
      // 0b6: istore 11
      // 0b8: iload 11
      // 0ba: lload 3
      // 0bb: lconst_1
      // 0bc: lcmp
      // 0bd: iflt 0e8
      // 0c0: aload 9
      // 0c2: ifnonnull 0e8
      // 0c5: ifne 0eb
      // 0c8: goto 0d5
      // 0cb: ldc2_w -8189312692285888041
      // 0ce: lload 3
      // 0cf: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 2
      // 0d6: invokeinterface a/i9.Y ()Z 1
      // 0db: goto 0e8
      // 0de: ldc2_w -8189312692285888041
      // 0e1: lload 3
      // 0e2: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: ifne 106
      // 0eb: aload 0
      // 0ec: getfield a/ts.f La/AM;
      // 0ef: aload 5
      // 0f1: aload 2
      // 0f2: iload 11
      // 0f4: invokeinterface a/AM.R (La/wX;La/i9;I)V 4
      // 0f9: goto 106
      // 0fc: ldc2_w -8189312692285888041
      // 0ff: lload 3
      // 100: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 9
      // 108: ifnull 12e
      // 10b: aload 0
      // 10c: getfield a/ts.g Ljava/util/List;
      // 10f: new a/W5
      // 112: dup
      // 113: aload 5
      // 115: invokespecial a/W5.<init> (La/wX;)V
      // 118: invokestatic a/a2.e (La/W5;)La/Cut;
      // 11b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 120: goto 12d
      // 123: ldc2_w -8189312692285888041
      // 126: lload 3
      // 127: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: pop
      // 12e: return
      // try (42 -> 48): 49 a/Pl
      // try (45 -> 54): 54 a/Pl
      // try (59 -> 63): 64 a/Pl
      // try (98 -> 106): 107 a/Pl
      // try (105 -> 113): 114 a/Pl
      // try (118 -> 125): 126 a/Pl
      // try (130 -> 140): 141 a/Pl
   }

   static int U(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast a/i9
      // 007: astore 1
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic a/ts.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: ldc2_w -5596489776823228247
      // 01c: lload 3
      // 01d: invokedynamic t (JJ)[I bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: bipush 0
      // 023: istore 7
      // 025: astore 6
      // 027: invokestatic a/ia.N ()La/ia;
      // 02a: invokeinterface a/ia.w ()La/CE3; 1
      // 02f: getstatic a/iY.Os La/CNM;
      // 032: invokeinterface a/CE3.V (La/CNM;)La/i9; 2
      // 037: astore 8
      // 039: new a/wg
      // 03c: dup
      // 03d: invokespecial a/wg.<init> ()V
      // 040: astore 9
      // 042: getstatic a/ts.F [La/iq;
      // 045: astore 10
      // 047: aload 10
      // 049: arraylength
      // 04a: istore 11
      // 04c: bipush 0
      // 04d: istore 12
      // 04f: iload 12
      // 051: iload 11
      // 053: if_icmpge 0d1
      // 056: aload 10
      // 058: iload 12
      // 05a: aaload
      // 05b: astore 13
      // 05d: aload 0
      // 05e: bipush 0
      // 05f: aaload
      // 060: checkcast a/tt
      // 063: aload 9
      // 065: aload 0
      // 066: bipush 2
      // 067: aaload
      // 068: checkcast a/wX
      // 06b: aload 13
      // 06d: invokevirtual a/wg.j (La/wq;La/iq;)La/wg;
      // 070: invokevirtual a/tt.i (La/wX;)La/i9;
      // 073: astore 14
      // 075: aload 1
      // 076: aload 13
      // 078: aload 14
      // 07a: aload 6
      // 07c: ifnonnull 091
      // 07f: ifnonnull 094
      // 082: goto 08f
      // 085: ldc2_w -5596674478006430246
      // 088: lload 3
      // 089: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 8
      // 091: goto 096
      // 094: aload 14
      // 096: invokeinterface a/i9.H (La/iq;La/i9;)Z 3
      // 09b: aload 6
      // 09d: ifnonnull 0c7
      // 0a0: ifeq 0c9
      // 0a3: goto 0b0
      // 0a6: ldc2_w -5596674478006430246
      // 0a9: lload 3
      // 0aa: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: iload 7
      // 0b2: bipush 1
      // 0b3: aload 13
      // 0b5: invokevirtual a/iq.ordinal ()I
      // 0b8: ishl
      // 0b9: ior
      // 0ba: goto 0c7
      // 0bd: ldc2_w -5596674478006430246
      // 0c0: lload 3
      // 0c1: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: istore 7
      // 0c9: iinc 12 1
      // 0cc: aload 6
      // 0ce: ifnull 04f
      // 0d1: iload 7
      // 0d3: lload 3
      // 0d4: ldc2_w 1215470307485185075
      // 0d7: lcmp
      // 0d8: ifge 0f3
      // 0db: ldc2_w -5596533907390462307
      // 0de: lload 3
      // 0df: invokedynamic t (JJ)Z bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ifeq 100
      // 0e7: bipush 1
      // 0e8: newarray 10
      // 0ea: ldc2_w -5596637093237476008
      // 0ed: lload 3
      // 0ee: invokedynamic t (Ljava/lang/Object;JJ)V bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: goto 100
      // 0f6: ldc2_w -5596674478006430246
      // 0f9: lload 3
      // 0fa: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/ts.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: ireturn
      // try (59 -> 65): 66 a/Pl
      // try (73 -> 77): 78 a/Pl
      // try (76 -> 88): 89 a/Pl
      // try (97 -> 111): 112 a/Pl
   }

   static {
      a();
      long var11 = a ^ 44601606443899L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var19 = new long[9];
      int var16 = 0;
      String var17 = "\u008d i1°\u0002\u008e=ãË\u001bå%æ\u0085\u0081ú[8¶5½\u008ac\u0016\u0094jPG@á\u0086\u0099L~ü¶\u008fz$â|;\\G\u008cZ#¿7iü'\u001df\u0013";
      int var18 = "\u008d i1°\u0002\u008e=ãË\u001bå%æ\u0085\u0081ú[8¶5½\u008ac\u0016\u0094jPG@á\u0086\u0099L~ü¶\u008fz$â|;\\G\u008cZ#¿7iü'\u001df\u0013"
         .length();
      byte var15 = 0;

      label41:
      while (true) {
         int var10001 = var15;
         var15 += 8;
         byte[] var20 = var17.substring(var10001, var15).getBytes("ISO-8859-1");
         long[] var25 = var19;
         var10001 = var16++;
         long var31 = (var20[0] & 255L) << 56
            | (var20[1] & 255L) << 48
            | (var20[2] & 255L) << 40
            | (var20[3] & 255L) << 32
            | (var20[4] & 255L) << 24
            | (var20[5] & 255L) << 16
            | (var20[6] & 255L) << 8
            | var20[7] & 255L;
         byte var34 = -1;

         while (true) {
            long var21 = var31;
            byte[] var23 = var13.doFinal(
               new byte[]{
                  (byte)(var21 >>> 56),
                  (byte)(var21 >>> 48),
                  (byte)(var21 >>> 40),
                  (byte)(var21 >>> 32),
                  (byte)(var21 >>> 24),
                  (byte)(var21 >>> 16),
                  (byte)(var21 >>> 8),
                  (byte)var21
               }
            );
            long var38 = (var23[0] & 255L) << 56
               | (var23[1] & 255L) << 48
               | (var23[2] & 255L) << 40
               | (var23[3] & 255L) << 32
               | (var23[4] & 255L) << 24
               | (var23[5] & 255L) << 16
               | (var23[6] & 255L) << 8
               | var23[7] & 255L;
            switch (var34) {
               case 0:
                  var25[var10001] = var38;
                  if (var15 >= var18) {
                     b = var19;
                     c = new ConcurrentHashMap();
                     R = a<"g">(16505, var11 ^ 5625057209826332966L);
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "J~\u0003\u001d¯ªÔ\u008aý+\u001bb%7%*";
                     int var5 = "J~\u0003\u001d¯ªÔ\u008aý+\u001bb%7%*".length();
                     byte var2 = 0;

                     do {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                        var29 = var3++;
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
                        var38 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var37 = -1;
                        var6[var29] = var38;
                     } while (var2 < var5);

                     e = var6;
                     i = new ConcurrentHashMap();
                     u = b<"d">(28504, var11 ^ 773792912653117481L);
                     F = iq.values();
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var38;
                  if (var15 < var18) {
                     continue label41;
                  }

                  var17 = "»é¢\u0011\u0096ß7då)vVøb\u001eà";
                  var18 = "»é¢\u0011\u0096ß7då)vVøb\u001eà".length();
                  var15 = 0;
            }

            byte var28 = var15;
            var15 += 8;
            var20 = var17.substring(var28, var15).getBytes("ISO-8859-1");
            var25 = var19;
            var10001 = var16++;
            var31 = (var20[0] & 255L) << 56
               | (var20[1] & 255L) << 48
               | (var20[2] & 255L) << 40
               | (var20[3] & 255L) << 32
               | (var20[4] & 255L) << 24
               | (var20[5] & 255L) << 16
               | (var20[6] & 255L) << 8
               | var20[7] & 255L;
            var34 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24264;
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
         throw new RuntimeException("a/ts", var15);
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
         throw new RuntimeException("a/ts" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18657;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
      Object[] var9 = (Object[])j.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            j.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/ts", var15);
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
      var10000 = i.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/ts" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 31;
         case 1 -> 0;
         case 2 -> 62;
         case 3 -> 46;
         case 4 -> 20;
         case 5 -> 24;
         case 6 -> 55;
         case 7 -> 14;
         case 8 -> 13;
         case 9 -> 57;
         case 10 -> 9;
         case 11 -> 29;
         case 12 -> 34;
         case 13 -> 53;
         case 14 -> 56;
         case 15 -> 26;
         case 16 -> 41;
         case 17 -> 59;
         case 18 -> 21;
         case 19 -> 28;
         case 20 -> 18;
         case 21 -> 22;
         case 22 -> 51;
         case 23 -> 39;
         case 24 -> 49;
         case 25 -> 58;
         case 26 -> 27;
         case 27 -> 3;
         case 28 -> 63;
         case 29 -> 32;
         case 30 -> 30;
         case 31 -> 19;
         case 32 -> 47;
         case 33 -> 45;
         case 34 -> 10;
         case 35 -> 38;
         case 36 -> 61;
         case 37 -> 52;
         case 38 -> 5;
         case 39 -> 2;
         case 40 -> 60;
         case 41 -> 42;
         case 42 -> 4;
         case 43 -> 23;
         case 44 -> 48;
         case 45 -> 54;
         case 46 -> 37;
         case 47 -> 43;
         case 48 -> 1;
         case 49 -> 36;
         case 50 -> 8;
         case 51 -> 25;
         case 52 -> 11;
         case 53 -> 33;
         case 54 -> 16;
         case 55 -> 17;
         case 56 -> 50;
         case 57 -> 35;
         case 58 -> 7;
         case 59 -> 12;
         case 60 -> 15;
         case 61 -> 44;
         case 62 -> 6;
         default -> 40;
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
      k[0] = "9\b\u0001e";
      k[1] = "\u0015\u001ci)";
      k[2] = "X!EJ";
      k[3] = "<\u0011";
      k[4] = "\u001f0%f";
      k[5] = boolean.class;
      l[5] = "java/lang/Boolean";
      k[6] = void.class;
      l[6] = "java/lang/Void";
      k[7] = "n}";
      k[8] = "Ti\u001fBF`_f\u000e\r'nTm\nW";
      k[9] = "_~oB\u001e\u001dX.>I}\u0003dzyD\u001aD\u000e!k\u0012\u001d{X\u007fbF\u0014\u001a\u001a<rH}";
      k[10] = "\u0000uB8\u000e\u0002\u0007m\u001d<\u007f\u00039/\u000b4\r\u0002\\sB0\u0001\u007f\u0005-\u00185\u0016\u001eGn\b;\u007f";
      k[11] = "NqX7s\b\f}ZQ!u\u000el^!(\u0013\u000br\u0003Q7\u000bNb\u000172\u0015\u0013\u0012";
      k[12] = "N\u0003\u001cLU\u0003I\u001bCH$\u0013wYU@V\u0003\u0012\u0005\u001cDZ~";
      k[13] = "~?\u000b1AbyoZ:\"dE;\u001d7E;/`\u000faB\u0004";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, ts.class.getClassLoader());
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
            var12 = b(596353775074074L, 0L);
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
            var23 = b(596353775074074L, 0L);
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
            var23 = b(596353775074074L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 162 && var8 != 235 && var8 != 221 && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 't') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)k[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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
         throw new RuntimeException("a/ts" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
