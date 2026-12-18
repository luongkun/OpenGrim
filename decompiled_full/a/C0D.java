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
import java.util.Objects;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class C0D {
   private final sC X;
   private final Ok U;
   private final sH h;
   private final CFb s;
   private final CJ5 n;
   private final Map<V8, bT> q;
   private final List<bT> t;
   private int T;
   private int L;
   private static final long a = odd.bP(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] i = new Object[71];
   private static final String[] j = new String[71];

   public C0D(sC var1, Ok var2, sH var3) {
      long var4 = a ^ 139837912718887L;
      super();
      this.q = new HashMap<>();
      this.t = new ArrayList<>();
      this.X = Objects.requireNonNull(var1, null);
      this.U = Objects.requireNonNull(var2, null);
      this.h = Objects.requireNonNull(var3, null);
      this.s = c<"f">(var3, var2, 5884831237833694548L, var4);
      this.n = c<"K">(var2, 5884515465936050968L, var4);
   }

   public Ok f() {
      return this.U;
   }

   public sH q() {
      return this.h;
   }

   public bT x(CPq param1, Ey param2, i3 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/C0D.a J
      // 003: ldc2_w 137824403419000
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 22781063960069
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 77289895567484
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: aload 1
      // 01b: aconst_null
      // 01c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 01f: pop
      // 020: aload 2
      // 021: aconst_null
      // 022: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 025: pop
      // 026: aload 3
      // 027: aconst_null
      // 028: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 02b: pop
      // 02c: ldc2_w 2373606038966093044
      // 02f: lload 4
      // 031: invokedynamic f (JJ)[La/AY; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: new a/V8
      // 039: dup
      // 03a: aload 3
      // 03b: aload 1
      // 03c: aload 2
      // 03d: invokespecial a/V8.<init> (La/i3;La/CPq;La/Ey;)V
      // 040: astore 11
      // 042: aload 0
      // 043: getfield a/C0D.q Ljava/util/Map;
      // 046: aload 11
      // 048: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 04d: checkcast a/bT
      // 050: astore 12
      // 052: astore 10
      // 054: aload 12
      // 056: aload 10
      // 058: ifnonnull 06e
      // 05b: ifnull 06f
      // 05e: goto 06c
      // 061: ldc2_w 2375239560369246486
      // 064: lload 4
      // 066: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 12
      // 06e: areturn
      // 06f: aload 0
      // 070: aload 10
      // 072: ifnonnull 0c8
      // 075: getfield a/C0D.T I
      // 078: aload 0
      // 079: getfield a/C0D.t Ljava/util/List;
      // 07c: invokeinterface java/util/List.size ()I 1
      // 081: if_icmpne 0b4
      // 084: goto 092
      // 087: ldc2_w 2375239560369246486
      // 08a: lload 4
      // 08c: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: aload 0
      // 093: getfield a/C0D.t Ljava/util/List;
      // 096: new a/bT
      // 099: dup
      // 09a: aload 0
      // 09b: lload 6
      // 09d: invokespecial a/bT.<init> (La/C0D;J)V
      // 0a0: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0a5: pop
      // 0a6: goto 0b4
      // 0a9: ldc2_w 2375239560369246486
      // 0ac: lload 4
      // 0ae: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 0
      // 0b5: getfield a/C0D.t Ljava/util/List;
      // 0b8: aload 0
      // 0b9: dup
      // 0ba: getfield a/C0D.T I
      // 0bd: dup_x1
      // 0be: bipush 1
      // 0bf: iadd
      // 0c0: putfield a/C0D.T I
      // 0c3: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0c8: checkcast a/bT
      // 0cb: astore 13
      // 0cd: aload 13
      // 0cf: aload 3
      // 0d0: lload 8
      // 0d2: aload 1
      // 0d3: aload 2
      // 0d4: bipush 4
      // 0d5: anewarray 4
      // 0d8: dup_x1
      // 0d9: swap
      // 0da: bipush 3
      // 0db: swap
      // 0dc: aastore
      // 0dd: dup_x1
      // 0de: swap
      // 0df: bipush 2
      // 0e0: swap
      // 0e1: aastore
      // 0e2: dup_x2
      // 0e3: dup_x2
      // 0e4: pop
      // 0e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e8: bipush 1
      // 0e9: swap
      // 0ea: aastore
      // 0eb: dup_x1
      // 0ec: swap
      // 0ed: bipush 0
      // 0ee: swap
      // 0ef: aastore
      // 0f0: ldc2_w 2373842777750885477
      // 0f3: lload 4
      // 0f5: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: aload 0
      // 0fb: getfield a/C0D.q Ljava/util/Map;
      // 0fe: aload 11
      // 100: aload 13
      // 102: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 107: pop
      // 108: aload 13
      // 10a: areturn
      // try (43 -> 47): 48 a/Pl
      // try (54 -> 62): 63 a/Pl
      // try (57 -> 76): 77 a/Pl
   }

   public boolean Y() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0D.a J
      // 03: ldc2_w 81910546283214
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -772779398967127742
      // 0b: lload 1
      // 0c: invokedynamic f (JJ)[La/AY; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: bipush 0
      // 12: istore 4
      // 14: astore 3
      // 15: iload 4
      // 17: aload 0
      // 18: getfield a/C0D.T I
      // 1b: if_icmpge 67
      // 1e: aload 0
      // 1f: getfield a/C0D.t Ljava/util/List;
      // 22: iload 4
      // 24: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 29: checkcast a/bT
      // 2c: bipush 0
      // 2d: anewarray 4
      // 30: ldc2_w -773458970294496692
      // 33: lload 1
      // 34: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: aload 3
      // 3a: ifnonnull 68
      // 3d: aload 3
      // 3e: ifnonnull 5f
      // 41: goto 4e
      // 44: ldc2_w -774411408273357664
      // 47: lload 1
      // 48: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ifle 60
      // 51: goto 5e
      // 54: ldc2_w -774411408273357664
      // 57: lload 1
      // 58: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: bipush 0
      // 5f: ireturn
      // 60: iinc 4 1
      // 63: aload 3
      // 64: ifnull 15
      // 67: bipush 1
      // 68: ireturn
      // try (14 -> 28): 29 a/Pl
      // try (26 -> 34): 35 a/Pl
   }

   public void t() {
      long var1 = a ^ 132765956773408L;
      this.q.clear();
      this.T = b<"j">(12895, 1867228130846719096L ^ var1);
      this.L = b<"j">(12895, 1867228130846719096L ^ var1);
   }

   public void B(C0D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/C0D.a J
      // 03: ldc2_w 135276242788421
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 17955822607072
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -5778760109757477943
      // 14: lload 2
      // 15: invokedynamic f (JJ)[La/AY; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: bipush 0
      // 1b: istore 7
      // 1d: astore 6
      // 1f: iload 7
      // 21: aload 1
      // 22: getfield a/C0D.T I
      // 25: if_icmpge eb
      // 28: aload 1
      // 29: getfield a/C0D.t Ljava/util/List;
      // 2c: iload 7
      // 2e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 33: checkcast a/bT
      // 36: astore 8
      // 38: aload 6
      // 3a: ifnonnull f8
      // 3d: aload 8
      // 3f: aload 6
      // 41: ifnonnull c4
      // 44: goto 51
      // 47: ldc2_w -5779370002511749589
      // 4a: lload 2
      // 4b: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: bipush 0
      // 52: anewarray 4
      // 55: ldc2_w -5778348819286095673
      // 58: lload 2
      // 59: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ifne 80
      // 61: goto 6e
      // 64: ldc2_w -5779370002511749589
      // 67: lload 2
      // 68: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: aload 6
      // 70: ifnull e3
      // 73: goto 80
      // 76: ldc2_w -5779370002511749589
      // 79: lload 2
      // 7a: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 0
      // 81: aload 8
      // 83: bipush 0
      // 84: anewarray 4
      // 87: ldc2_w -5777516532122635592
      // 8a: lload 2
      // 8b: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)La/CPq; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: aload 8
      // 92: bipush 0
      // 93: anewarray 4
      // 96: ldc2_w -5777136292256840594
      // 99: lload 2
      // 9a: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Ey; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: aload 8
      // a1: bipush 0
      // a2: anewarray 4
      // a5: ldc2_w -5777037775272963836
      // a8: lload 2
      // a9: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)La/i3; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: ldc2_w -5778723482687367938
      // b1: lload 2
      // b2: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)La/bT; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: goto c4
      // ba: ldc2_w -5779370002511749589
      // bd: lload 2
      // be: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3: athrow
      // c4: aload 8
      // c6: lload 4
      // c8: bipush 2
      // c9: anewarray 4
      // cc: dup_x2
      // cd: dup_x2
      // ce: pop
      // cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d2: bipush 1
      // d3: swap
      // d4: aastore
      // d5: dup_x1
      // d6: swap
      // d7: bipush 0
      // d8: swap
      // d9: aastore
      // da: ldc2_w -5777397865911236659
      // dd: lload 2
      // de: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: iinc 7 1
      // e6: aload 6
      // e8: ifnull 1f
      // eb: aload 0
      // ec: dup
      // ed: getfield a/C0D.L I
      // f0: aload 1
      // f1: getfield a/C0D.L I
      // f4: iadd
      // f5: putfield a/C0D.L I
      // f8: return
      // try (26 -> 31): 32 a/Pl
      // try (28 -> 42): 43 a/Pl
      // try (36 -> 49): 50 a/Pl
      // try (47 -> 76): 77 a/Pl
   }

   void u(Object[] var1) {
      long var6 = (Long)var1[2];
      od var3 = (od)var1[3];
      bT var5 = (bT)var1[0];
      CFo var4 = (CFo)var1[4];
      Cut var2 = (Cut)var1[1];
      var6 = a ^ var6;
      long var8 = var6 ^ 137425259949461L;
      long var10 = var6 ^ 72467567713570L;
      long var12 = var6 ^ 140453831859895L;
      AY[] var14 = c<"f">(-5509360126775240818L, var6);

      int var10000;
      label22: {
         try {
            var10000 = c<"K">(c<"K">(var5, new Object[0], -5506750824729372631L, var6), -5508451364495948385L, var6);
            if (var14 != null) {
               break label22;
            }

            if (var10000 == 0) {
               return;
            }
         } catch (Pl var16) {
            throw c<"f">(var16, -5508773217766735252L, var6);
         }

         var10000 = c<"K">(this, new Object[]{var10}, -5509651693811820020L, var6);
      }

      int var15 = var10000;
      sC var18 = this.X;
      Object[] var10005 = new Object[]{null, var12, var2};
      var10005[0] = var15;
      c<"K">(var18, var10005, -5508202353813525334L, var6);
      Object[] var10007 = new Object[]{null, null, var3, var4, var8};
      var10007[1] = var15;
      var10007[0] = var5;
      c<"K">(this, var10007, -5509226204763629373L, var6);
   }

   void P(Object[] var1) {
      long var3 = (Long)var1[6];
      bT var2 = (bT)var1[0];
      double var9 = (Double)var1[3];
      double var7 = (Double)var1[2];
      double var11 = (Double)var1[4];
      CFo var13 = (CFo)var1[7];
      od var5 = (od)var1[5];
      CJ5 var6 = (CJ5)var1[1];
      var3 = a ^ var3;
      long var14 = var3 ^ 8881875403718L;
      long var16 = var3 ^ 58306822124401L;
      long var18 = var3 ^ 120685329257951L;
      AY[] var20 = c<"f">(-7072438358779725347L, var3);

      int var10000;
      label22: {
         try {
            var10000 = c<"K">(c<"K">(var2, new Object[0], -7077578740886096262L, var3), -7071363604527830068L, var3);
            if (var20 != null) {
               break label22;
            }

            if (var10000 == 0) {
               return;
            }
         } catch (Pl var22) {
            throw c<"f">(var22, -7070771129666884545L, var3);
         }

         var10000 = c<"K">(this, new Object[]{var16}, -7072133458314808225L, var3);
      }

      int var21 = var10000;
      sC var24 = this.X;
      Object[] var10008 = new Object[]{null, null, null, null, null, var11};
      var10008[4] = var9;
      var10008[3] = var18;
      var10008[2] = var7;
      var10008[1] = var6;
      var10008[0] = var21;
      c<"K">(var24, var10008, -7071231589301152550L, var3);
      Object[] var10007 = new Object[]{null, null, var5, var13, var14};
      var10007[1] = var21;
      var10007[0] = var2;
      c<"K">(this, var10007, -7072833827390851440L, var3);
   }

   private int W(Object[] param1) {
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
      // 0c: getstatic a/C0D.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 136104314660370
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w 7003016843694540075
      // 1e: lload 2
      // 1f: invokedynamic f (JJ)[La/AY; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 0
      // 25: getfield a/C0D.X La/sC;
      // 28: lload 4
      // 2a: bipush 1
      // 2b: anewarray 4
      // 2e: dup_x2
      // 2f: dup_x2
      // 30: pop
      // 31: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34: bipush 0
      // 35: swap
      // 36: aastore
      // 37: ldc2_w 7002190119050768323
      // 3a: lload 2
      // 3b: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: istore 7
      // 42: astore 6
      // 44: getstatic a/C0D.E Z
      // 47: aload 6
      // 49: ifnonnull df
      // 4c: ifne dd
      // 4f: goto 5c
      // 52: ldc2_w 7001271549524562121
      // 55: lload 2
      // 56: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: iload 7
      // 5e: aload 6
      // 60: ifnonnull df
      // 63: goto 70
      // 66: ldc2_w 7001271549524562121
      // 69: lload 2
      // 6a: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: getfield a/C0D.X La/sC;
      // 74: ldc2_w 7001999663162949317
      // 77: lload 2
      // 78: invokedynamic K (Ljava/lang/Object;JJ)I bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: if_icmpeq dd
      // 80: goto 8d
      // 83: ldc2_w 7001271549524562121
      // 86: lload 2
      // 87: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: athrow
      // 8d: new java/lang/AssertionError
      // 90: dup
      // 91: iload 7
      // 93: aload 0
      // 94: getfield a/C0D.X La/sC;
      // 97: ldc2_w 7001999663162949317
      // 9a: lload 2
      // 9b: invokedynamic K (Ljava/lang/Object;JJ)I bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: sipush 7972
      // a3: ldc2_w 559955460765397294
      // a6: lload 2
      // a7: lxor
      // a8: invokedynamic b (IJ)Ljava/lang/String; bsm=a/C0D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: dup_x2
      // ae: pop
      // af: sipush 1931
      // b2: ldc2_w 5625528305753237890
      // b5: lload 2
      // b6: lxor
      // b7: invokedynamic b (IJ)Ljava/lang/String; bsm=a/C0D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: swap
      // bd: sipush 29434
      // c0: ldc2_w 9081055797936282866
      // c3: lload 2
      // c4: lxor
      // c5: invokedynamic b (IJ)Ljava/lang/String; bsm=a/C0D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001" ]
      // cf: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // d2: athrow
      // d3: ldc2_w 7001271549524562121
      // d6: lload 2
      // d7: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: athrow
      // dd: iload 7
      // df: ireturn
      // try (38 -> 42): 43 a/Pl
      // try (41 -> 50): 51 a/Pl
      // try (47 -> 61): 62 a/Pl
      // try (55 -> 95): 95 a/Pl
   }

   private void g(Object[] param1) {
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
      // 004: checkcast a/CFo
      // 007: astore 3
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast a/od
      // 00e: astore 4
      // 010: dup
      // 011: bipush 4
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 5
      // 01b: dup
      // 01c: bipush 0
      // 01d: aaload
      // 01e: checkcast a/bT
      // 021: astore 2
      // 022: dup
      // 023: bipush 1
      // 024: aaload
      // 025: checkcast java/lang/Integer
      // 028: invokevirtual java/lang/Integer.intValue ()I
      // 02b: istore 7
      // 02d: pop
      // 02e: getstatic a/C0D.a J
      // 031: lload 5
      // 033: lxor
      // 034: lstore 5
      // 036: lload 5
      // 038: dup2
      // 039: ldc2_w 72884375819655
      // 03c: lxor
      // 03d: lstore 8
      // 03f: dup2
      // 040: ldc2_w 87281621286335
      // 043: lxor
      // 044: lstore 10
      // 046: dup2
      // 047: ldc2_w 67033553425882
      // 04a: lxor
      // 04b: lstore 12
      // 04d: pop2
      // 04e: aload 0
      // 04f: getfield a/C0D.X La/sC;
      // 052: iload 7
      // 054: bipush 0
      // 055: lload 12
      // 057: bipush 3
      // 058: anewarray 4
      // 05b: dup_x2
      // 05c: dup_x2
      // 05d: pop
      // 05e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 061: bipush 2
      // 062: swap
      // 063: aastore
      // 064: dup_x1
      // 065: swap
      // 066: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 069: bipush 1
      // 06a: swap
      // 06b: aastore
      // 06c: dup_x1
      // 06d: swap
      // 06e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 071: bipush 0
      // 072: swap
      // 073: aastore
      // 074: ldc2_w -7960126948687289577
      // 077: lload 5
      // 079: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: dstore 15
      // 080: ldc2_w -7955455208076511844
      // 083: lload 5
      // 085: invokedynamic f (JJ)[La/AY; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 0
      // 08b: getfield a/C0D.X La/sC;
      // 08e: iload 7
      // 090: bipush 1
      // 091: lload 12
      // 093: bipush 3
      // 094: anewarray 4
      // 097: dup_x2
      // 098: dup_x2
      // 099: pop
      // 09a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09d: bipush 2
      // 09e: swap
      // 09f: aastore
      // 0a0: dup_x1
      // 0a1: swap
      // 0a2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a5: bipush 1
      // 0a6: swap
      // 0a7: aastore
      // 0a8: dup_x1
      // 0a9: swap
      // 0aa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ad: bipush 0
      // 0ae: swap
      // 0af: aastore
      // 0b0: ldc2_w -7960126948687289577
      // 0b3: lload 5
      // 0b5: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: dstore 17
      // 0bc: astore 14
      // 0be: aload 0
      // 0bf: getfield a/C0D.X La/sC;
      // 0c2: iload 7
      // 0c4: bipush 2
      // 0c5: lload 12
      // 0c7: bipush 3
      // 0c8: anewarray 4
      // 0cb: dup_x2
      // 0cc: dup_x2
      // 0cd: pop
      // 0ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d1: bipush 2
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d9: bipush 1
      // 0da: swap
      // 0db: aastore
      // 0dc: dup_x1
      // 0dd: swap
      // 0de: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e1: bipush 0
      // 0e2: swap
      // 0e3: aastore
      // 0e4: ldc2_w -7960126948687289577
      // 0e7: lload 5
      // 0e9: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: dstore 19
      // 0f0: aload 0
      // 0f1: getfield a/C0D.X La/sC;
      // 0f4: iload 7
      // 0f6: bipush 3
      // 0f7: lload 12
      // 0f9: bipush 3
      // 0fa: anewarray 4
      // 0fd: dup_x2
      // 0fe: dup_x2
      // 0ff: pop
      // 100: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 103: bipush 2
      // 104: swap
      // 105: aastore
      // 106: dup_x1
      // 107: swap
      // 108: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10b: bipush 1
      // 10c: swap
      // 10d: aastore
      // 10e: dup_x1
      // 10f: swap
      // 110: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 113: bipush 0
      // 114: swap
      // 115: aastore
      // 116: ldc2_w -7960126948687289577
      // 119: lload 5
      // 11b: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: dstore 21
      // 122: aload 0
      // 123: getfield a/C0D.X La/sC;
      // 126: iload 7
      // 128: bipush 4
      // 129: lload 12
      // 12b: bipush 3
      // 12c: anewarray 4
      // 12f: dup_x2
      // 130: dup_x2
      // 131: pop
      // 132: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 135: bipush 2
      // 136: swap
      // 137: aastore
      // 138: dup_x1
      // 139: swap
      // 13a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13d: bipush 1
      // 13e: swap
      // 13f: aastore
      // 140: dup_x1
      // 141: swap
      // 142: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 145: bipush 0
      // 146: swap
      // 147: aastore
      // 148: ldc2_w -7960126948687289577
      // 14b: lload 5
      // 14d: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: dstore 23
      // 154: aload 0
      // 155: getfield a/C0D.X La/sC;
      // 158: iload 7
      // 15a: bipush 5
      // 15b: lload 12
      // 15d: bipush 3
      // 15e: anewarray 4
      // 161: dup_x2
      // 162: dup_x2
      // 163: pop
      // 164: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 167: bipush 2
      // 168: swap
      // 169: aastore
      // 16a: dup_x1
      // 16b: swap
      // 16c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16f: bipush 1
      // 170: swap
      // 171: aastore
      // 172: dup_x1
      // 173: swap
      // 174: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 177: bipush 0
      // 178: swap
      // 179: aastore
      // 17a: ldc2_w -7960126948687289577
      // 17d: lload 5
      // 17f: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: dstore 25
      // 186: aload 0
      // 187: getfield a/C0D.X La/sC;
      // 18a: iload 7
      // 18c: sipush 30551
      // 18f: ldc2_w 51072723103297869
      // 192: lload 5
      // 194: lxor
      // 195: invokedynamic j (IJ)I bsm=a/C0D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: lload 12
      // 19c: bipush 3
      // 19d: anewarray 4
      // 1a0: dup_x2
      // 1a1: dup_x2
      // 1a2: pop
      // 1a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a6: bipush 2
      // 1a7: swap
      // 1a8: aastore
      // 1a9: dup_x1
      // 1aa: swap
      // 1ab: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ae: bipush 1
      // 1af: swap
      // 1b0: aastore
      // 1b1: dup_x1
      // 1b2: swap
      // 1b3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b6: bipush 0
      // 1b7: swap
      // 1b8: aastore
      // 1b9: ldc2_w -7960126948687289577
      // 1bc: lload 5
      // 1be: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: dstore 27
      // 1c5: aload 0
      // 1c6: getfield a/C0D.X La/sC;
      // 1c9: iload 7
      // 1cb: sipush 3871
      // 1ce: ldc2_w 2326146645301872905
      // 1d1: lload 5
      // 1d3: lxor
      // 1d4: invokedynamic j (IJ)I bsm=a/C0D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: lload 12
      // 1db: bipush 3
      // 1dc: anewarray 4
      // 1df: dup_x2
      // 1e0: dup_x2
      // 1e1: pop
      // 1e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e5: bipush 2
      // 1e6: swap
      // 1e7: aastore
      // 1e8: dup_x1
      // 1e9: swap
      // 1ea: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ed: bipush 1
      // 1ee: swap
      // 1ef: aastore
      // 1f0: dup_x1
      // 1f1: swap
      // 1f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f5: bipush 0
      // 1f6: swap
      // 1f7: aastore
      // 1f8: ldc2_w -7960126948687289577
      // 1fb: lload 5
      // 1fd: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: dstore 29
      // 204: aload 0
      // 205: getfield a/C0D.X La/sC;
      // 208: iload 7
      // 20a: sipush 2027
      // 20d: ldc2_w 3663618410705666555
      // 210: lload 5
      // 212: lxor
      // 213: invokedynamic j (IJ)I bsm=a/C0D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: lload 12
      // 21a: bipush 3
      // 21b: anewarray 4
      // 21e: dup_x2
      // 21f: dup_x2
      // 220: pop
      // 221: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 224: bipush 2
      // 225: swap
      // 226: aastore
      // 227: dup_x1
      // 228: swap
      // 229: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 22c: bipush 1
      // 22d: swap
      // 22e: aastore
      // 22f: dup_x1
      // 230: swap
      // 231: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 234: bipush 0
      // 235: swap
      // 236: aastore
      // 237: ldc2_w -7960126948687289577
      // 23a: lload 5
      // 23c: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: dstore 31
      // 243: aload 0
      // 244: getfield a/C0D.X La/sC;
      // 247: iload 7
      // 249: sipush 1968
      // 24c: ldc2_w 7583725406143496619
      // 24f: lload 5
      // 251: lxor
      // 252: invokedynamic j (IJ)I bsm=a/C0D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: lload 12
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
      // 268: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 26b: bipush 1
      // 26c: swap
      // 26d: aastore
      // 26e: dup_x1
      // 26f: swap
      // 270: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 273: bipush 0
      // 274: swap
      // 275: aastore
      // 276: ldc2_w -7960126948687289577
      // 279: lload 5
      // 27b: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: dstore 33
      // 282: aload 0
      // 283: getfield a/C0D.X La/sC;
      // 286: iload 7
      // 288: sipush 3651
      // 28b: ldc2_w 2680276206484408410
      // 28e: lload 5
      // 290: lxor
      // 291: invokedynamic j (IJ)I bsm=a/C0D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: lload 12
      // 298: bipush 3
      // 299: anewarray 4
      // 29c: dup_x2
      // 29d: dup_x2
      // 29e: pop
      // 29f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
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
      // 2af: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b2: bipush 0
      // 2b3: swap
      // 2b4: aastore
      // 2b5: ldc2_w -7960126948687289577
      // 2b8: lload 5
      // 2ba: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: dstore 35
      // 2c1: aload 0
      // 2c2: getfield a/C0D.X La/sC;
      // 2c5: iload 7
      // 2c7: sipush 3825
      // 2ca: ldc2_w 919565596088191204
      // 2cd: lload 5
      // 2cf: lxor
      // 2d0: invokedynamic j (IJ)I bsm=a/C0D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: lload 12
      // 2d7: bipush 3
      // 2d8: anewarray 4
      // 2db: dup_x2
      // 2dc: dup_x2
      // 2dd: pop
      // 2de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e1: bipush 2
      // 2e2: swap
      // 2e3: aastore
      // 2e4: dup_x1
      // 2e5: swap
      // 2e6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2e9: bipush 1
      // 2ea: swap
      // 2eb: aastore
      // 2ec: dup_x1
      // 2ed: swap
      // 2ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2f1: bipush 0
      // 2f2: swap
      // 2f3: aastore
      // 2f4: ldc2_w -7960126948687289577
      // 2f7: lload 5
      // 2f9: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: dstore 37
      // 300: aload 2
      // 301: bipush 0
      // 302: anewarray 4
      // 305: ldc2_w -7954962398332725077
      // 308: lload 5
      // 30a: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: dstore 39
      // 311: aload 2
      // 312: bipush 0
      // 313: anewarray 4
      // 316: ldc2_w -7954634322547128755
      // 319: lload 5
      // 31b: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: dstore 41
      // 322: aload 2
      // 323: bipush 0
      // 324: anewarray 4
      // 327: ldc2_w -7954176404285401874
      // 32a: lload 5
      // 32c: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: dstore 43
      // 333: aload 2
      // 334: bipush 0
      // 335: anewarray 4
      // 338: ldc2_w -7954777855322374376
      // 33b: lload 5
      // 33d: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 342: dstore 45
      // 344: aload 2
      // 345: bipush 0
      // 346: anewarray 4
      // 349: ldc2_w -7954889034564575946
      // 34c: lload 5
      // 34e: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 353: dstore 47
      // 355: aload 2
      // 356: bipush 0
      // 357: anewarray 4
      // 35a: ldc2_w -7955249034156890458
      // 35d: lload 5
      // 35f: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 364: dstore 49
      // 366: dload 17
      // 368: aload 14
      // 36a: ifnonnull 5a9
      // 36d: dconst_0
      // 36e: ldc2_w -3867382676820999108
      // 371: lload 5
      // 373: lcmp
      // 374: ifgt 59a
      // 377: dcmpl
      // 378: ifne 587
      // 37b: goto 389
      // 37e: ldc2_w -7953710481613971330
      // 381: lload 5
      // 383: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: athrow
      // 389: dload 19
      // 38b: dconst_0
      // 38c: dcmpl
      // 38d: dup
      // 38e: istore 65
      // 390: aload 14
      // 392: ifnonnull 3e4
      // 395: ifne 3c5
      // 398: goto 3a6
      // 39b: ldc2_w -7953710481613971330
      // 39e: lload 5
      // 3a0: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: athrow
      // 3a6: iload 65
      // 3a8: sipush 20734
      // 3ab: ldc2_w 5496588480088905452
      // 3ae: lload 5
      // 3b0: lconst_1
      // 3b1: lcmp
      // 3b2: iflt 3d0
      // 3b5: lload 5
      // 3b7: lxor
      // 3b8: invokedynamic j (IJ)I bsm=a/C0D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: ixor
      // 3be: istore 66
      // 3c0: aload 14
      // 3c2: ifnull 744
      // 3c5: iload 65
      // 3c7: sipush 16255
      // 3ca: ldc2_w 2487686095280240999
      // 3cd: lload 5
      // 3cf: lxor
      // 3d0: invokedynamic j (IJ)I bsm=a/C0D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d5: ixor
      // 3d6: goto 3e4
      // 3d9: ldc2_w -7953710481613971330
      // 3dc: lload 5
      // 3de: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e3: athrow
      // 3e4: istore 66
      // 3e6: aload 14
      // 3e8: ifnull 744
      // 3eb: dload 23
      // 3ed: dconst_0
      // 3ee: dcmpl
      // 3ef: aload 14
      // 3f1: ifnonnull 456
      // 3f4: lload 5
      // 3f6: lconst_0
      // 3f7: lcmp
      // 3f8: iflt 758
      // 3fb: goto 409
      // 3fe: ldc2_w -7953710481613971330
      // 401: lload 5
      // 403: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 408: athrow
      // 409: dup
      // 40a: lload 5
      // 40c: lconst_1
      // 40d: lcmp
      // 40e: iflt 447
      // 411: istore 65
      // 413: ifne 437
      // 416: iload 65
      // 418: sipush 17925
      // 41b: ldc2_w 9175584978158321681
      // 41e: lload 5
      // 420: ldc2_w 7245681823482061854
      // 423: lcmp
      // 424: ifgt 752
      // 427: lload 5
      // 429: lxor
      // 42a: invokedynamic j (IJ)I bsm=a/C0D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42f: ixor
      // 430: istore 66
      // 432: aload 14
      // 434: ifnull 744
      // 437: iload 65
      // 439: sipush 22504
      // 43c: ldc2_w 4925362849320210939
      // 43f: lload 5
      // 441: lxor
      // 442: invokedynamic j (IJ)I bsm=a/C0D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 447: ixor
      // 448: goto 456
      // 44b: ldc2_w -7953710481613971330
      // 44e: lload 5
      // 450: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 455: athrow
      // 456: istore 66
      // 458: lload 5
      // 45a: lconst_0
      // 45b: lcmp
      // 45c: iflt 464
      // 45f: aload 14
      // 461: ifnull 744
      // 464: dload 27
      // 466: aload 14
      // 468: ifnonnull 5a9
      // 46b: ldc2_w 7953659431640804509
      // 46e: lload 5
      // 470: lcmp
      // 471: ifle 5a9
      // 474: goto 482
      // 477: ldc2_w -7953710481613971330
      // 47a: lload 5
      // 47c: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 481: athrow
      // 482: dconst_0
      // 483: lload 5
      // 485: lconst_0
      // 486: lcmp
      // 487: iflt 59a
      // 48a: dcmpl
      // 48b: ifne 587
      // 48e: goto 49c
      // 491: ldc2_w -7953710481613971330
      // 494: lload 5
      // 496: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49b: athrow
      // 49c: dload 31
      // 49e: dconst_0
      // 49f: dcmpl
      // 4a0: aload 14
      // 4a2: ifnonnull 500
      // 4a5: goto 4b3
      // 4a8: ldc2_w -7953710481613971330
      // 4ab: lload 5
      // 4ad: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b2: athrow
      // 4b3: dup
      // 4b4: lconst_0
      // 4b5: lload 5
      // 4b7: lcmp
      // 4b8: ifge 4f1
      // 4bb: istore 65
      // 4bd: ifne 4e1
      // 4c0: iload 65
      // 4c2: lload 5
      // 4c4: ldc2_w 3437054107343238408
      // 4c7: lcmp
      // 4c8: ifge 758
      // 4cb: sipush 6075
      // 4ce: ldc2_w 6076952215646392746
      // 4d1: lload 5
      // 4d3: lxor
      // 4d4: invokedynamic j (IJ)I bsm=a/C0D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d9: ixor
      // 4da: istore 66
      // 4dc: aload 14
      // 4de: ifnull 744
      // 4e1: iload 65
      // 4e3: sipush 30186
      // 4e6: ldc2_w 2225257055435633652
      // 4e9: lload 5
      // 4eb: lxor
      // 4ec: invokedynamic j (IJ)I bsm=a/C0D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f1: ixor
      // 4f2: goto 500
      // 4f5: ldc2_w -7953710481613971330
      // 4f8: lload 5
      // 4fa: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ff: athrow
      // 500: istore 66
      // 502: lload 5
      // 504: lconst_1
      // 505: lcmp
      // 506: iflt 50e
      // 509: aload 14
      // 50b: ifnull 744
      // 50e: dload 33
      // 510: aload 14
      // 512: ifnonnull 5a9
      // 515: goto 523
      // 518: ldc2_w -7953710481613971330
      // 51b: lload 5
      // 51d: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 522: athrow
      // 523: dconst_0
      // 524: lload 5
      // 526: ldc2_w 1402195435851211894
      // 529: lcmp
      // 52a: ifgt 59a
      // 52d: dcmpl
      // 52e: ifne 587
      // 531: goto 53f
      // 534: ldc2_w -7953710481613971330
      // 537: lload 5
      // 539: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53e: athrow
      // 53f: dload 15
      // 541: lload 5
      // 543: lconst_0
      // 544: lcmp
      // 545: iflt 59b
      // 548: dload 39
      // 54a: dmul
      // 54b: dload 21
      // 54d: dadd
      // 54e: dstore 51
      // 550: aload 14
      // 552: dload 25
      // 554: dload 41
      // 556: dmul
      // 557: dload 29
      // 559: dadd
      // 55a: dstore 53
      // 55c: dload 35
      // 55e: dload 43
      // 560: dmul
      // 561: dload 37
      // 563: dadd
      // 564: dstore 55
      // 566: dload 15
      // 568: invokestatic java/lang/Math.abs (D)D
      // 56b: dload 45
      // 56d: dmul
      // 56e: dstore 57
      // 570: dload 25
      // 572: invokestatic java/lang/Math.abs (D)D
      // 575: dload 47
      // 577: dmul
      // 578: dstore 59
      // 57a: dload 35
      // 57c: invokestatic java/lang/Math.abs (D)D
      // 57f: dload 49
      // 581: dmul
      // 582: dstore 61
      // 584: ifnull 62b
      // 587: dload 15
      // 589: dload 39
      // 58b: dmul
      // 58c: dload 17
      // 58e: dload 41
      // 590: dmul
      // 591: dadd
      // 592: dload 19
      // 594: dload 43
      // 596: dmul
      // 597: dadd
      // 598: dload 21
      // 59a: dadd
      // 59b: goto 5a9
      // 59e: ldc2_w -7953710481613971330
      // 5a1: lload 5
      // 5a3: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a8: athrow
      // 5a9: dstore 51
      // 5ab: dload 23
      // 5ad: dload 39
      // 5af: dmul
      // 5b0: dload 25
      // 5b2: dload 41
      // 5b4: dmul
      // 5b5: dadd
      // 5b6: dload 27
      // 5b8: dload 43
      // 5ba: dmul
      // 5bb: dadd
      // 5bc: dload 29
      // 5be: dadd
      // 5bf: dstore 53
      // 5c1: dload 31
      // 5c3: dload 39
      // 5c5: dmul
      // 5c6: dload 33
      // 5c8: dload 41
      // 5ca: dmul
      // 5cb: dadd
      // 5cc: dload 35
      // 5ce: dload 43
      // 5d0: dmul
      // 5d1: dadd
      // 5d2: dload 37
      // 5d4: dadd
      // 5d5: dstore 55
      // 5d7: dload 15
      // 5d9: invokestatic java/lang/Math.abs (D)D
      // 5dc: dload 45
      // 5de: dmul
      // 5df: dload 17
      // 5e1: invokestatic java/lang/Math.abs (D)D
      // 5e4: dload 47
      // 5e6: dmul
      // 5e7: dadd
      // 5e8: dload 19
      // 5ea: invokestatic java/lang/Math.abs (D)D
      // 5ed: dload 49
      // 5ef: dmul
      // 5f0: dadd
      // 5f1: dstore 57
      // 5f3: dload 23
      // 5f5: invokestatic java/lang/Math.abs (D)D
      // 5f8: dload 45
      // 5fa: dmul
      // 5fb: dload 25
      // 5fd: invokestatic java/lang/Math.abs (D)D
      // 600: dload 47
      // 602: dmul
      // 603: dadd
      // 604: dload 27
      // 606: invokestatic java/lang/Math.abs (D)D
      // 609: dload 49
      // 60b: dmul
      // 60c: dadd
      // 60d: dstore 59
      // 60f: dload 31
      // 611: invokestatic java/lang/Math.abs (D)D
      // 614: dload 45
      // 616: dmul
      // 617: dload 33
      // 619: invokestatic java/lang/Math.abs (D)D
      // 61c: dload 47
      // 61e: dmul
      // 61f: dadd
      // 620: dload 35
      // 622: invokestatic java/lang/Math.abs (D)D
      // 625: dload 49
      // 627: dmul
      // 628: dadd
      // 629: dstore 61
      // 62b: aload 0
      // 62c: aload 14
      // 62e: ifnonnull 672
      // 631: getfield a/C0D.s La/CFb;
      // 634: dload 51
      // 636: dload 53
      // 638: dload 55
      // 63a: dload 57
      // 63c: dload 59
      // 63e: dload 61
      // 640: ldc2_w -7954050372835371448
      // 643: lload 5
      // 645: invokedynamic K (Ljava/lang/Object;DDDDDDJJ)Z bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64a: ifne 671
      // 64d: goto 65b
      // 650: ldc2_w -7953710481613971330
      // 653: lload 5
      // 655: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65a: athrow
      // 65b: aload 0
      // 65c: dup
      // 65d: getfield a/C0D.L I
      // 660: bipush 1
      // 661: iadd
      // 662: putfield a/C0D.L I
      // 665: return
      // 666: ldc2_w -7953710481613971330
      // 669: lload 5
      // 66b: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 670: athrow
      // 671: aload 0
      // 672: getfield a/C0D.n La/CJ5;
      // 675: ldc2_w -7954128314131281906
      // 678: lload 5
      // 67a: invokedynamic K (Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67f: dload 51
      // 681: dmul
      // 682: aload 0
      // 683: getfield a/C0D.n La/CJ5;
      // 686: ldc2_w -7960260815286836573
      // 689: lload 5
      // 68b: invokedynamic K (Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 690: dload 53
      // 692: dmul
      // 693: dadd
      // 694: aload 0
      // 695: getfield a/C0D.n La/CJ5;
      // 698: ldc2_w -7955486238672825957
      // 69b: lload 5
      // 69d: invokedynamic K (Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a2: dload 55
      // 6a4: dmul
      // 6a5: dadd
      // 6a6: aload 0
      // 6a7: getfield a/C0D.n La/CJ5;
      // 6aa: ldc2_w -7960659465723865743
      // 6ad: lload 5
      // 6af: invokedynamic K (Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b4: dadd
      // 6b5: dstore 63
      // 6b7: aload 0
      // 6b8: getfield a/C0D.X La/sC;
      // 6bb: lload 8
      // 6bd: aload 4
      // 6bf: aload 3
      // 6c0: dload 63
      // 6c2: bipush 4
      // 6c3: anewarray 4
      // 6c6: dup_x2
      // 6c7: dup_x2
      // 6c8: pop
      // 6c9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6cc: bipush 3
      // 6cd: swap
      // 6ce: aastore
      // 6cf: dup_x1
      // 6d0: swap
      // 6d1: bipush 2
      // 6d2: swap
      // 6d3: aastore
      // 6d4: dup_x1
      // 6d5: swap
      // 6d6: bipush 1
      // 6d7: swap
      // 6d8: aastore
      // 6d9: dup_x2
      // 6da: dup_x2
      // 6db: pop
      // 6dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6df: bipush 0
      // 6e0: swap
      // 6e1: aastore
      // 6e2: ldc2_w -7955091216636774105
      // 6e5: lload 5
      // 6e7: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ec: aload 2
      // 6ed: iload 7
      // 6ef: aload 4
      // 6f1: ldc2_w -7955549817740108181
      // 6f4: lload 5
      // 6f6: invokedynamic K (Ljava/lang/Object;JJ)D bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fb: dconst_1
      // 6fc: dcmpg
      // 6fd: aload 14
      // 6ff: ifnonnull 714
      // 702: ifge 717
      // 705: goto 713
      // 708: ldc2_w -7953710481613971330
      // 70b: lload 5
      // 70d: invokedynamic f (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 712: athrow
      // 713: bipush 1
      // 714: goto 718
      // 717: bipush 0
      // 718: lload 10
      // 71a: dup2_x2
      // 71b: pop2
      // 71c: bipush 3
      // 71d: anewarray 4
      // 720: dup_x1
      // 721: swap
      // 722: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 725: bipush 2
      // 726: swap
      // 727: aastore
      // 728: dup_x1
      // 729: swap
      // 72a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 72d: bipush 1
      // 72e: swap
      // 72f: aastore
      // 730: dup_x2
      // 731: dup_x2
      // 732: pop
      // 733: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 736: bipush 0
      // 737: swap
      // 738: aastore
      // 739: ldc2_w -7953963757528800922
      // 73c: lload 5
      // 73e: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/C0D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 743: return
      // 744: iload 66
      // 746: iload 65
      // 748: ixor
      // 749: sipush 6075
      // 74c: ldc2_w 6076952215646392746
      // 74f: lload 5
      // 751: lxor
      // 752: invokedynamic j (IJ)I bsm=a/C0D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 757: ixor
      // 758: tableswitch 40 0 5 -586 -877 -756 -465 -465 -465
      // 780: aconst_null
      // 781: athrow
      // try (477 -> 487): 488 a/Pl
      // try (497 -> 500): 501 a/Pl
      // try (517 -> 526): 527 a/Pl
      // try (532 -> 539): 544 a/Pl
      // try (567 -> 576): 577 a/Pl
      // try (586 -> 591): 596 a/Pl
      // try (588 -> 607): 608 a/Pl
      // try (600 -> 617): 618 a/Pl
      // try (641 -> 650): 651 a/Pl
      // try (660 -> 665): 666 a/Pl
      // try (662 -> 677): 678 a/Pl
      // try (720 -> 734): 735 a/Pl
      // try (813 -> 827): 828 a/Pl
      // try (816 -> 839): 839 a/Pl
      // try (873 -> 919): 920 a/Pl
   }

   sC P(Object[] var1) {
      return this.X;
   }

   int Q(Object[] var1) {
      return this.T;
   }

   bT U(Object[] var1) {
      return this.t.get((Integer)var1[0]);
   }

   int T(Object[] var1) {
      return this.L;
   }

   static {
      a();
      long var11 = a ^ 85995846723171L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[3];
      int var18 = 0;
      String var17 = "µB!$NªÁÁ8É>«\u0095\u00079òF]/²â\u001bÙs\u0086Y´6}IßÞ\u0010\u00019G6¯oêN©n7S¼`*\u0005(X2»ü´lÕ\u0095hÚ;\u000bdA\u009f\u0001p5E\u0089\u0089ß\u008bI\u0087\u001f\u0000î/L?¥']! 5\u008eC\u007f";
      int var19 = "µB!$NªÁÁ8É>«\u0095\u00079òF]/²â\u001bÙs\u0086Y´6}IßÞ\u0010\u00019G6¯oêN©n7S¼`*\u0005(X2»ü´lÕ\u0095hÚ;\u000bdA\u009f\u0001p5E\u0089\u0089ß\u008bI\u0087\u001f\u0000î/L?¥']! 5\u008eC\u007f"
         .length();
      char var16 = ' ';
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var32 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var32;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new ConcurrentHashMap();
            g = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[13];
            int var3 = 0;
            String var4 = "¼\tÕµ\u008dó!ô \u009d§M\u0019P\u0014ú\u0089ªÏ\u0082rÂGúý7xîBP~\u0085\u0089¶Þvn\u0003ý8\u0007\u0019â¹Aå2ÏËsÖ!4\u0088V§\u0004°÷§B3éÔ»\u0015K\tà`Ã¡T\u009b\u0003Ý6\u001f\u0097c\u008d\u000fû\u0095\u0093\u008e'}";
            int var5 = "¼\tÕµ\u008dó!ô \u009d§M\u0019P\u0014ú\u0089ªÏ\u0082rÂGúý7xîBP~\u0085\u0089¶Þvn\u0003ý8\u0007\u0019â¹Aå2ÏËsÖ!4\u0088V§\u0004°÷§B3éÔ»\u0015K\tà`Ã¡T\u009b\u0003Ý6\u001f\u0097c\u008d\u000fû\u0095\u0093\u008e'}"
               .length();
            byte var2 = 0;

            label47:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var26 = var6;
               var10001 = var3++;
               long var35 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var38 = -1;

               while (true) {
                  long var8 = var35;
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
                  long var40 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var38) {
                     case 0:
                        var26[var10001] = var40;
                        if (var2 >= var5) {
                           e = var6;
                           f = new ConcurrentHashMap();

                           label36: {
                              try {
                                 if (!C0D.class.desiredAssertionStatus()) {
                                    var27 = true;
                                    break label36;
                                 }
                              } catch (Pl var22) {
                                 throw a(var22);
                              }

                              var27 = false;
                           }

                           E = var27;
                           return;
                        }
                        break;
                     default:
                        var26[var10001] = var40;
                        if (var2 < var5) {
                           continue label47;
                        }

                        var4 = "£]y\u0002²\u0088\u0097feO8ÙÕ¼[\u009f";
                        var5 = "£]y\u0002²\u0088\u0097feO8ÙÕ¼[\u009f".length();
                        var2 = 0;
                  }

                  byte var31 = var2;
                  var2 += 8;
                  var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                  var26 = var6;
                  var10001 = var3++;
                  var35 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var38 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20264;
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
         throw new RuntimeException("a/C0D", var11);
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
         throw new RuntimeException("a/C0D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22405;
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/C0D", var15);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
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
         throw new RuntimeException("a/C0D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 43;
         case 1 -> 44;
         case 2 -> 47;
         case 3 -> 58;
         case 4 -> 61;
         case 5 -> 11;
         case 6 -> 48;
         case 7 -> 57;
         case 8 -> 33;
         case 9 -> 40;
         case 10 -> 63;
         case 11 -> 21;
         case 12 -> 20;
         case 13 -> 59;
         case 14 -> 55;
         case 15 -> 17;
         case 16 -> 35;
         case 17 -> 50;
         case 18 -> 39;
         case 19 -> 15;
         case 20 -> 32;
         case 21 -> 26;
         case 22 -> 18;
         case 23 -> 53;
         case 24 -> 3;
         case 25 -> 62;
         case 26 -> 16;
         case 27 -> 34;
         case 28 -> 28;
         case 29 -> 54;
         case 30 -> 24;
         case 31 -> 14;
         case 32 -> 22;
         case 33 -> 52;
         case 34 -> 0;
         case 35 -> 5;
         case 36 -> 31;
         case 37 -> 10;
         case 38 -> 30;
         case 39 -> 56;
         case 40 -> 29;
         case 41 -> 6;
         case 42 -> 46;
         case 43 -> 42;
         case 44 -> 19;
         case 45 -> 1;
         case 46 -> 51;
         case 47 -> 7;
         case 48 -> 27;
         case 49 -> 38;
         case 50 -> 13;
         case 51 -> 49;
         case 52 -> 2;
         case 53 -> 8;
         case 54 -> 23;
         case 55 -> 9;
         case 56 -> 60;
         case 57 -> 37;
         case 58 -> 45;
         case 59 -> 12;
         case 60 -> 25;
         case 61 -> 36;
         case 62 -> 4;
         default -> 41;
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
      i[0] = "\r([\u000b\u0007";
      i[1] = "w%7y";
      i[2] = "R`Kn";
      i[3] = "\u0005I-\u001b\u0000Opi&\u0014\u0011\u0000\u0011g-\u001f\u0015Ze";
      i[4] = void.class;
      j[4] = "java/lang/Void";
      i[5] = "\u0014b\u001b\u0002\u001fmt";
      i[6] = "q/O9oO\u0004\u000fD6~\u0000e\u0001O=zZ\u0011";
      i[7] = int.class;
      j[7] = "java/lang/Integer";
      i[8] = "Gh#\u0017E\\2H(\u0018T\u0013SF#\u0013PI'";
      i[9] = double.class;
      j[9] = "java/lang/Double";
      i[10] = "hC\u0003}\u001fX\u001dc\br\u000e\u0017|m\u0003y\nM\b";
      i[11] = "\u0012\rc`)Wg-ho8\u0018\u0006#cd<Br";
      i[12] = "G1P_H";
      i[13] = "\f\r\"\bN9y-)\u0007_v\u0018#\"\f[,l";
      i[14] = "d\u001dh-So\u0011=c\"B p3h)Fz\u0004";
      i[15] = "\u0007>M;";
      i[16] = "J\"R\u0013]H?\u0002Y\u001cL\u0007^\fR\u0017H]*";
      i[17] = "6N-:c%Cn&5rj\"`->v0V";
      i[18] = "Op\u001a4\u0015";
      i[19] = boolean.class;
      j[19] = "java/lang/Boolean";
      i[20] = "4P\u001fN";
      i[21] = "\r\u001f\u0011\u000f!2x?\u001a\u00000}\u00191\u0011\u000b4'm";
      i[22] = ")B#v_I\\b(yN\u0006=l#rJ\\I";
      i[23] = "\u0006\ti\u0017\u0013Us)b\u0018\u0002\u001a\u0012'i\u0013\u0006@f";
      i[24] = "\u0019M~-";
      i[25] = "}ZI:U\u001f\bzB5DPitI>@\n\u001d";
      i[26] = "X\u0007^C,v-'UL=9L)^G9c8";
      i[27] = "\u00051^V}\u0010p\u0011UYl_\u0011\u001f^Rh\u0005e";
      i[28] = "0&n]\"jE\u0006eR3%$\bnY7\u007fP";
      i[29] = "\u0010\u001df4";
      i[30] = "\u000f }\u000f";
      i[31] = "\\1\f:1";
      i[32] = "z|Fi";
      i[33] = "\u000bF\u0005\u0011\u0013\u0006~f\u000e\u001e\u0002I\u001fh\u0005\u0015\u0006\u0013k";
      i[34] = "Q\u0016fPI=$6m_XrE8fT\\(1";
      i[35] = "T)\r\u0003?;!\t\u0006\f.t@\u0007\r\u0007*.4";
      i[36] = "\u001cv?\u000b,XiV4\u0004=\u0017\bX?\u000f9M|";
      i[37] = ";\u001a];\\<0\u0015Lt=2;\u001eH.";
      i[38] = "S#,}yK_&{z\u0007y0s|9ySJ%-.{:";
      i[39] = "Jk \b\u0019\u0012\u0003/>h\u0000oJ*.\u0019\n^O->\u0005iVOd-\u000bXSHt1h";
      i[40] = "P\u000e\u00057\u007fv\u0006_\u00125\u0016H1oA%-j\u001f\u0017Eqxi`";
      i[41] = "\u007f+bn\u0015\u0014(jaiz'Eubc\u0013X7ui`Fi{~+i\u0005\u0011\u007f*~jz";
      i[42] = "\u001diDD\u0007\u0005J(GCh\u0014'7DI\u0001IU7OJTx\u001c`\\\u001f\u001a@Ga\u000fXh";
      i[43] = "\u0017wZLZ\u0002G:\u0007_bu|;\t\u0018\u0004M\u0004?]M\u00072Bi^E\u001dJF=\u000bFb\f\u0010>\u0003\\\u001a\bDk\u0000#\\^Gc\u001a[X\n\u0012`e\u001d\u000e\t\u001az\u001d\u0019Z\\\u0019\u0005[OYT\u0003}_\u001b\fW|i\tI\u001b\t\u0002y\fR\u000b2";
      i[44] = "8&v[\u0000Qn\"eO=0\u0015\\jOW\u0012l\"zJL\u0002W";
      i[45] = "=\u000fP`WzmB\rso\nV\u0019^uPu*\u0007\u000ed_J5\u001d^1\u0011;9\u0018\t6o!$B\u00007_qi\u001f\u0013\u000f";
      i[46] = "`f\n&\u0017\rqbX+w\u000b\tlFw\u001e@{lMtKq2;^!\u0005Ii:\rfw";
      i[47] = "1:\u000euOl >\\x/kX0B$F!*0I'\u0013\u0010cgZr](8f\t5/";
      i[48] = "v\u0019Gt\u0018_!XDswOLGGy\u001e\u0013>GLzK\"rL\u000es\bZv\u0018[pw";
      i[49] = "\u001aic\u0004pJ\u000bm1\t\u0010fs8/KaZI56\u0002a6";
      i[50] = " M\u000f#{-1I].\u001b.IGCrr`;GHq'QuRCowkxK\no\u001b";
      i[51] = "B\f<+R\u0015\u000bH\"K}h\u001c\u0003,\"\u0013\u001a\u001c\b/w\"T\t\u00031'\u0018Y\u0010J1K";
      i[52] = "\u0012cr\u0010\raE\"q\u0017b}(=r\u001d\u000b-Z=y\u001e^\u001c\u00166;\u0017\u001dd\u0012bn\u0014b";
      i[53] = "[\tL\u0005U\u001c\fHO\u0002:&aWL\bSP\u0013WG\u000b\u0006a]BL\u0015V[P[\u0005\u0015:";
      i[54] = "<fnQB\"k'mV- \u00068n\\Dnt8e_\u0011_83'VR'<grU-";
      i[55] = "\u0017\u0001q :\u0010@@r'U\u001c-_q-<\\__z.im\u0013T8'*\u0015\u0017\u0000m$U";
      i[56] = "*o\u007f\u0012H\u0007}.|\u0015'\u0010\u00101\u007f\u001fNKb1t\u001c\u001bz.:6\u0015X\u0002*nc\u0016'";
      i[57] = "^\u00134e0M\u0017W*\u0005/0\u0000\u001c$lqB\u0000\u0017'9@\u000bW\u0004rwxPVW5\u0005";
      i[58] = "R3qGv\tC7#J\u0016\u0018;9=\u0016\u007fDI96\u0015*u\u0000n%@dM[ov\u0007\u0016";
      i[59] = "J\"|k_\u001c\u001dc\u007fl0<p||fYP\u0002|we\faK+d0BY\u0010*7w0";
      i[60] = "\u000bC\u0000\u00104\u0013]\u0012\u0017\u0012]-\u0002\"D\u0002f\u000fDZ@V3\f;";
      i[61] = "\n@0MtX\u0005\u00063\u0015\u0005\u00038}\u007fE>\u0004\u0018\u0005{\u0011k\u0007g";
      i[62] = "xgRr:}1#L\u0012:\u0000%hGws|/s\\cJo;jV/p9?yB\u0012/i~`V-;`%'.(sr uS\u007f2q'\u001a";
      i[63] = "\u0010\u0013\u0003wD\u0013GR\u0000p+\u000b*\u0016JmY\u0004V\u0017\u0018-\u0013n";
      i[64] = "\u001ag{\u0010:[L6l\u0012Sew\u0006?\u0002hGU~;V=D*";
      i[65] = "$\u0018\\yK\u0019sY_~$/\u001eF\\tMUlFWw\u0018dzSG}\u001d\u0018pH\\i$";
      i[66] = "L\u0000S\u0000E<]\u0004\u0001\r%\u0005%\n\u001fQLqW\n\u0014R\u0019@\u001b\u0001V[Z8\u001fU\u0003X%";
      i[67] = "\u00162\u0005r)xAs\u0006uFH,l\u0005\u007f/4^l\u000e|z\u0005\u0017;\u001d)4=L:NnF";
      i[68] = "{\u007fp\u001eQ~,>s\u0019>}A!p\u0013W23!{\u0010\u0002\u0003.<r\u0007\u00039x8a\u0013>";
      i[69] = "D\\R[g\u0011\u0012\rEY\u000e/\t=\u0016I5\r\u000bE\u0012\u001d`\u000et";
      i[70] = "$2o!\u001a3ssl&u\u001f\u001elo,\u001c\u007flld/IN{b\":\rqoky}u";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, C0D.class.getClassLoader());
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
            var12 = b(2633437047095906L, 0L);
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(2633437047095906L, 0L);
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
            var23 = b(2633437047095906L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 212 && var8 != 'S' && var8 != 193 && var8 != 196) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'S') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 193) {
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
         throw new RuntimeException("a/C0D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
