package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Consumer;

public class b6 {
   private final Kl D;
   private final Pq<L8> Q;
   private final Pq<ji> A;
   private final m1 i;
   private final CJ_ O;
   private static final long a = odd.Aq(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public b6(Kl var1) {
      long var2 = a ^ 112662484839253L;
      long var4 = var2 ^ 31932759838608L;
      long var6 = var2 ^ 80572349175817L;
      super();
      this.Q = new Pq<>(var6::new);
      this.A = new Pq<>(var4::new);
      this.i = new m1();
      this.O = new CJ_();
      this.D = var1;
   }

   public void v(List<pL> param1, ls param2, iC param3, pD param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/b6.a J
      // 03: ldc2_w 103233198711001
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -623501852199845766
      // 0c: lload 5
      // 0e: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 1
      // 16: invokeinterface java/util/List.isEmpty ()Z 1
      // 1b: aload 7
      // 1d: ifnonnull 49
      // 20: ifne 4c
      // 23: goto 31
      // 26: ldc2_w -623688100826295372
      // 29: lload 5
      // 2b: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 4
      // 33: invokeinterface a/pD.properties ()La/m; 1
      // 38: invokevirtual a/m.fJ ()Z
      // 3b: goto 49
      // 3e: ldc2_w -623688100826295372
      // 41: lload 5
      // 43: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: ifne 4d
      // 4c: return
      // 4d: aload 0
      // 4e: aload 1
      // 4f: aload 2
      // 50: aload 3
      // 51: getstatic a/od.T La/od;
      // 54: getstatic a/n_.X La/n_;
      // 57: aload 0
      // 58: aload 4
      // 5a: aload 2
      // 5b: bipush 2
      // 5c: anewarray 4
      // 5f: dup_x1
      // 60: swap
      // 61: bipush 1
      // 62: swap
      // 63: aastore
      // 64: dup_x1
      // 65: swap
      // 66: bipush 0
      // 67: swap
      // 68: aastore
      // 69: invokevirtual a/b6.K ([Ljava/lang/Object;)La/L8;
      // 6c: bipush 6
      // 6e: anewarray 4
      // 71: dup_x1
      // 72: swap
      // 73: bipush 5
      // 74: swap
      // 75: aastore
      // 76: dup_x1
      // 77: swap
      // 78: bipush 4
      // 79: swap
      // 7a: aastore
      // 7b: dup_x1
      // 7c: swap
      // 7d: bipush 3
      // 7e: swap
      // 7f: aastore
      // 80: dup_x1
      // 81: swap
      // 82: bipush 2
      // 83: swap
      // 84: aastore
      // 85: dup_x1
      // 86: swap
      // 87: bipush 1
      // 88: swap
      // 89: aastore
      // 8a: dup_x1
      // 8b: swap
      // 8c: bipush 0
      // 8d: swap
      // 8e: aastore
      // 8f: invokevirtual a/b6.d ([Ljava/lang/Object;)V
      // 92: return
      // try (8 -> 13): 14 a/Pl
      // try (12 -> 21): 22 a/Pl
   }

   void U(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast a/iC
      // 07: astore 7
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/util/List
      // 0f: astore 5
      // 11: dup
      // 12: bipush 4
      // 13: aaload
      // 14: checkcast a/pD
      // 17: astore 2
      // 18: dup
      // 19: bipush 0
      // 1a: aaload
      // 1b: checkcast java/lang/Long
      // 1e: invokevirtual java/lang/Long.longValue ()J
      // 21: lstore 3
      // 22: dup
      // 23: bipush 2
      // 24: aaload
      // 25: checkcast a/ls
      // 28: astore 6
      // 2a: pop
      // 2b: getstatic a/b6.a J
      // 2e: lload 3
      // 2f: lxor
      // 30: lstore 3
      // 31: ldc2_w -480026109585682828
      // 34: lload 3
      // 35: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 8
      // 3c: aload 5
      // 3e: invokeinterface java/util/List.isEmpty ()Z 1
      // 43: aload 8
      // 45: ifnonnull 6e
      // 48: ifne 71
      // 4b: goto 58
      // 4e: ldc2_w -480112268320481862
      // 51: lload 3
      // 52: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 2
      // 59: invokeinterface a/pD.properties ()La/m; 1
      // 5e: invokevirtual a/m.fJ ()Z
      // 61: goto 6e
      // 64: ldc2_w -480112268320481862
      // 67: lload 3
      // 68: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: ifne 72
      // 71: return
      // 72: aload 0
      // 73: aload 5
      // 75: aload 6
      // 77: aload 7
      // 79: getstatic a/od.T La/od;
      // 7c: getstatic a/n_.X La/n_;
      // 7f: aload 0
      // 80: aload 2
      // 81: aload 6
      // 83: bipush 2
      // 84: anewarray 4
      // 87: dup_x1
      // 88: swap
      // 89: bipush 1
      // 8a: swap
      // 8b: aastore
      // 8c: dup_x1
      // 8d: swap
      // 8e: bipush 0
      // 8f: swap
      // 90: aastore
      // 91: invokevirtual a/b6.K ([Ljava/lang/Object;)La/L8;
      // 94: bipush 6
      // 96: anewarray 4
      // 99: dup_x1
      // 9a: swap
      // 9b: bipush 5
      // 9c: swap
      // 9d: aastore
      // 9e: dup_x1
      // 9f: swap
      // a0: bipush 4
      // a1: swap
      // a2: aastore
      // a3: dup_x1
      // a4: swap
      // a5: bipush 3
      // a6: swap
      // a7: aastore
      // a8: dup_x1
      // a9: swap
      // aa: bipush 2
      // ab: swap
      // ac: aastore
      // ad: dup_x1
      // ae: swap
      // af: bipush 1
      // b0: swap
      // b1: aastore
      // b2: dup_x1
      // b3: swap
      // b4: bipush 0
      // b5: swap
      // b6: aastore
      // b7: invokevirtual a/b6.D ([Ljava/lang/Object;)V
      // ba: return
      // try (36 -> 41): 42 a/Pl
      // try (40 -> 49): 50 a/Pl
   }

   void x(Object[] param1) {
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
      // 004: checkcast a/ls
      // 007: astore 8
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 6
      // 014: dup
      // 015: bipush 3
      // 016: aaload
      // 017: checkcast a/iC
      // 01a: astore 5
      // 01c: dup
      // 01d: bipush 4
      // 01e: aaload
      // 01f: checkcast a/rq
      // 022: astore 2
      // 023: dup
      // 024: bipush 5
      // 025: aaload
      // 026: checkcast java/lang/Double
      // 029: invokevirtual java/lang/Double.doubleValue ()D
      // 02c: dstore 3
      // 02d: dup
      // 02e: bipush 0
      // 02f: aaload
      // 030: checkcast java/util/List
      // 033: astore 9
      // 035: pop
      // 036: getstatic a/b6.a J
      // 039: lload 6
      // 03b: lxor
      // 03c: lstore 6
      // 03e: ldc2_w -1221894175460583384
      // 041: lload 6
      // 043: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: astore 10
      // 04a: aload 9
      // 04c: invokeinterface java/util/List.isEmpty ()Z 1
      // 051: ifne 09c
      // 054: aload 2
      // 055: lconst_0
      // 056: lload 6
      // 058: lcmp
      // 059: ifgt 094
      // 05c: aload 10
      // 05e: ifnonnull 094
      // 061: goto 06f
      // 064: ldc2_w -1222125742427124762
      // 067: lload 6
      // 069: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: ifnull 09c
      // 072: goto 080
      // 075: ldc2_w -1222125742427124762
      // 078: lload 6
      // 07a: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: aload 2
      // 081: aload 10
      // 083: ifnonnull 0bc
      // 086: goto 094
      // 089: ldc2_w -1222125742427124762
      // 08c: lload 6
      // 08e: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: invokeinterface a/rq.T ()La/FR; 1
      // 099: ifnonnull 0a8
      // 09c: return
      // 09d: ldc2_w -1222125742427124762
      // 0a0: lload 6
      // 0a2: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 0
      // 0a9: getfield a/b6.A La/Pq;
      // 0ac: invokestatic a/ia.N ()La/ia;
      // 0af: invokeinterface a/ia.K ()La/pX; 1
      // 0b4: invokeinterface a/pX.M ()J 1
      // 0b9: invokevirtual a/Pq.K (J)Ljava/lang/Object;
      // 0bc: checkcast a/ji
      // 0bf: astore 11
      // 0c1: aload 11
      // 0c3: aload 2
      // 0c4: aload 0
      // 0c5: aload 8
      // 0c7: aload 5
      // 0c9: bipush 2
      // 0ca: anewarray 4
      // 0cd: dup_x1
      // 0ce: swap
      // 0cf: bipush 1
      // 0d0: swap
      // 0d1: aastore
      // 0d2: dup_x1
      // 0d3: swap
      // 0d4: bipush 0
      // 0d5: swap
      // 0d6: aastore
      // 0d7: invokevirtual a/b6.Y ([Ljava/lang/Object;)La/Gz;
      // 0da: aload 8
      // 0dc: dload 3
      // 0dd: dconst_0
      // 0de: dconst_1
      // 0df: invokestatic java/lang/Math.clamp (DDD)D
      // 0e2: d2f
      // 0e3: bipush 4
      // 0e4: anewarray 4
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ec: bipush 3
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: bipush 2
      // 0f2: swap
      // 0f3: aastore
      // 0f4: dup_x1
      // 0f5: swap
      // 0f6: bipush 1
      // 0f7: swap
      // 0f8: aastore
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: bipush 0
      // 0fc: swap
      // 0fd: aastore
      // 0fe: invokevirtual a/ji.Y ([Ljava/lang/Object;)V
      // 101: aload 0
      // 102: aload 9
      // 104: aload 8
      // 106: aload 5
      // 108: getstatic a/od.T La/od;
      // 10b: getstatic a/n_.X La/n_;
      // 10e: aload 11
      // 110: bipush 6
      // 112: anewarray 4
      // 115: dup_x1
      // 116: swap
      // 117: bipush 5
      // 118: swap
      // 119: aastore
      // 11a: dup_x1
      // 11b: swap
      // 11c: bipush 4
      // 11d: swap
      // 11e: aastore
      // 11f: dup_x1
      // 120: swap
      // 121: bipush 3
      // 122: swap
      // 123: aastore
      // 124: dup_x1
      // 125: swap
      // 126: bipush 2
      // 127: swap
      // 128: aastore
      // 129: dup_x1
      // 12a: swap
      // 12b: bipush 1
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x1
      // 12f: swap
      // 130: bipush 0
      // 131: swap
      // 132: aastore
      // 133: invokevirtual a/b6.D ([Ljava/lang/Object;)V
      // 136: return
      // try (42 -> 52): 53 a/Pl
      // try (45 -> 58): 59 a/Pl
      // try (57 -> 66): 67 a/Pl
      // try (71 -> 74): 74 a/Pl
   }

   void L(Object[] var1) {
      List var5 = (List)var1[0];
      long var3 = (Long)var1[3];
      iC var2 = (iC)var1[2];
      ls var6 = (ls)var1[1];
      var3 = a ^ var3;

      try {
         if (var5.isEmpty()) {
            return;
         }
      } catch (Pl var7) {
         throw a<"a">(var7, 6867996951144364988L, var3);
      }

      this.d(new Object[]{var5, var6, var2, od.T, n_.K, null});
   }

   void B(Object[] var1) {
      long var4 = (Long)var1[0];
      List var2 = (List)var1[1];
      iC var3 = (iC)var1[3];
      ls var6 = (ls)var1[2];
      var4 = a ^ var4;

      try {
         if (var2.isEmpty()) {
            return;
         }
      } catch (Pl var7) {
         throw a<"a">(var7, -3530203857872458770L, var4);
      }

      this.D(new Object[]{var2, var6, var3, od.T, n_.K, null});
   }

   private L8 K(Object[] var1) {
      pD var2 = (pD)var1[0];
      L8 var4 = this.Q.K(ia.N().K().M());
      var4.k.F(var2, this.D.q(var2), (ls)var1[1], Gz.G);
      return var4;
   }

   private void d(Object[] var1) {
      List var4 = (List)var1[0];
      iC var2 = (iC)var1[2];
      ls var6 = (ls)var1[1];
      ia.N().K().v((n_)var1[4], var4.size(), this.i.l(new Object[]{var4, var6, var2, ((od)var1[3]).m()}), (Consumer<So>)var1[5]);
   }

   private void D(Object[] var1) {
      List var6 = (List)var1[0];
      od var4 = (od)var1[3];
      iC var5 = (iC)var1[2];
      ls var7 = (ls)var1[1];
      ia.N().K().v((n_)var1[4], var6.size(), this.O.C(new Object[]{var6, var7, var5, var4}), (Consumer<So>)var1[5]);
   }

   private Gz Y(Object[] var1) {
      ls var3 = (ls)var1[0];
      iC var2 = (iC)var1[1];
      Gz var4 = new Gz(var2.S(), var2.o(), var2.q(), var2.O(), var2.J(), var2.z());
      nW var5 = G6.y();
      return ys.Q(var4, var3.UO(), var3.Ui(), var5.sY(), var5.s8()).H(Gz.J(var3.Y(), var3.U()));
   }

   private static float Y(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast a/ls
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: dup
      // 14: bipush 0
      // 15: aaload
      // 16: checkcast a/pL
      // 19: astore 1
      // 1a: pop
      // 1b: getstatic a/b6.a J
      // 1e: lload 2
      // 1f: lxor
      // 20: lstore 2
      // 21: ldc2_w 1414401375981495426
      // 24: lload 2
      // 25: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: astore 5
      // 2c: aload 4
      // 2e: invokevirtual a/ls.Y ()D
      // 31: aload 5
      // 33: ifnonnull 65
      // 36: dconst_0
      // 37: dcmpl
      // 38: ifle 69
      // 3b: goto 48
      // 3e: ldc2_w 1414165650514622284
      // 41: lload 2
      // 42: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 1
      // 49: invokevirtual a/pL.v5 ()D
      // 4c: aload 4
      // 4e: invokevirtual a/ls.UO ()D
      // 51: dsub
      // 52: aload 4
      // 54: invokevirtual a/ls.Y ()D
      // 57: ddiv
      // 58: goto 65
      // 5b: ldc2_w 1414165650514622284
      // 5e: lload 2
      // 5f: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: d2f
      // 66: goto 6a
      // 69: fconst_0
      // 6a: freturn
      // try (26 -> 33): 34 a/Pl
      // try (30 -> 46): 47 a/Pl
   }

   private static float K(Object[] param0) {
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
      // 0e: checkcast a/pL
      // 11: astore 4
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast a/ls
      // 19: astore 1
      // 1a: pop
      // 1b: getstatic a/b6.a J
      // 1e: lload 2
      // 1f: lxor
      // 20: lstore 2
      // 21: ldc2_w 3457586866573170905
      // 24: lload 2
      // 25: invokedynamic a (JJ)[Ljava/lang/String; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: astore 5
      // 2c: aload 1
      // 2d: invokevirtual a/ls.U ()D
      // 30: aload 5
      // 32: ifnonnull 63
      // 35: dconst_0
      // 36: dcmpl
      // 37: ifle 67
      // 3a: goto 47
      // 3d: ldc2_w 3457364061475212055
      // 40: lload 2
      // 41: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 4
      // 49: invokevirtual a/pL.vD ()D
      // 4c: aload 1
      // 4d: invokevirtual a/ls.Ui ()D
      // 50: dsub
      // 51: aload 1
      // 52: invokevirtual a/ls.U ()D
      // 55: ddiv
      // 56: goto 63
      // 59: ldc2_w 3457364061475212055
      // 5c: lload 2
      // 5d: invokedynamic a (Ljava/lang/Object;JJ)La/Pl; bsm=a/b6.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: d2f
      // 64: goto 68
      // 67: fconst_0
      // 68: freturn
      // try (26 -> 33): 34 a/Pl
      // try (30 -> 46): 47 a/Pl
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 52;
         case 1 -> 47;
         case 2 -> 2;
         case 3 -> 27;
         case 4 -> 21;
         case 5 -> 51;
         case 6 -> 35;
         case 7 -> 5;
         case 8 -> 50;
         case 9 -> 59;
         case 10 -> 43;
         case 11 -> 37;
         case 12 -> 22;
         case 13 -> 23;
         case 14 -> 19;
         case 15 -> 24;
         case 16 -> 61;
         case 17 -> 58;
         case 18 -> 1;
         case 19 -> 16;
         case 20 -> 29;
         case 21 -> 46;
         case 22 -> 34;
         case 23 -> 25;
         case 24 -> 18;
         case 25 -> 15;
         case 26 -> 0;
         case 27 -> 41;
         case 28 -> 12;
         case 29 -> 13;
         case 30 -> 56;
         case 31 -> 45;
         case 32 -> 54;
         case 33 -> 33;
         case 34 -> 39;
         case 35 -> 10;
         case 36 -> 31;
         case 37 -> 40;
         case 38 -> 8;
         case 39 -> 63;
         case 40 -> 6;
         case 41 -> 14;
         case 42 -> 3;
         case 43 -> 32;
         case 44 -> 26;
         case 45 -> 30;
         case 46 -> 11;
         case 47 -> 9;
         case 48 -> 55;
         case 49 -> 62;
         case 50 -> 28;
         case 51 -> 17;
         case 52 -> 49;
         case 53 -> 4;
         case 54 -> 53;
         case 55 -> 20;
         case 56 -> 7;
         case 57 -> 57;
         case 58 -> 42;
         case 59 -> 44;
         case 60 -> 48;
         case 61 -> 36;
         case 62 -> 60;
         default -> 38;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = " ^{3";
      b[1] = "\u0006~>$";
      b[2] = "ATS\u0000";
      b[3] = "??\u0005U\u00071J\u001f\u000eZ\u0016~7\u0007\u001d]\u001f7_";
      b[4] = "~7LEfdu8]\n\u0007j~3YP";
      b[5] = "g\u0005s \u000f9m\u0003/RXU2\u0012w(\u000e0yCq81lb\u001ehmT'3\u0018xR";
      b[6] = "\u000eE\u00199PyU\\J)nq7\u000fM8QwZL\u001f R\u0013";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, b6.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(291050732758282L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(291050732758282L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(291050732758282L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 223 && var8 != 255 && var8 != 216 && var8 != 162) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'a') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 223) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 216) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/b6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
