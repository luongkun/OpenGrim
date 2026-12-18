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
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Supplier;

public enum gW {
   private static final yD f = new yD();
   private static final dC h = new dC();
   private static final Kl p = new Kl();
   private static final BM T = new BM();
   private static final iC c = new iC();
   private static Wq a;
   private static final long d = odd.Qp(MethodHandles.lookup().lookupClass());
   private static final Object[] e = new Object[13];
   private static final String[] g = new String[13];

   public static void R(_F var0, CPD var1) {
      TB var2 = f.N(var1, ia.N().K().w());
      var0.c(new Qv(var1, var2, G(new Object[]{var0}), p));
   }

   public static void x(_F var0, TD var1, long var2) {
      long var4 = d ^ 116647067452322L;
      nW var7 = G6.y();
      a<"Á">(-4003988949717119096L, var4);
      ls var8 = h.A(Math.max(var7.sY(), 1.0F), Math.max(var7.s8(), 1.0F));
      boolean var9 = Xd.C(var1);

      try {
         var0.c(new zU(var8, var1, G(new Object[]{var0}), p, tQ.k(), var9, var2, h.z(var9)));
         if (!a<"Á">(-4004239214286427112L, var4)) {
            a<"Á">(new String[5], -4004060661084962709L, var4);
         }
      } catch (MatchException var10) {
         throw a<"Á">(var10, -4003888141925900040L, var4);
      }
   }

   public static void e(ls param0, List<zU> param1, Kl param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/gW.d J
      // 003: ldc2_w 121534160697753
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 82941091704750
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 133786561270155
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 3786388854714
      // 01d: lxor
      // 01e: lstore 10
      // 020: dup2
      // 021: ldc2_w 56423926488444
      // 024: lxor
      // 025: lstore 12
      // 027: pop2
      // 028: ldc2_w 3627084197408634291
      // 02b: lload 4
      // 02d: invokedynamic Á (JJ)[Ljava/lang/String; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 14
      // 034: iload 3
      // 035: ifeq 0ac
      // 038: aload 2
      // 039: getstatic a/gW.p La/Kl;
      // 03c: if_acmpne 0ac
      // 03f: goto 04d
      // 042: ldc2_w 3626612029817051843
      // 045: lload 4
      // 047: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: aload 1
      // 04e: lload 10
      // 050: bipush 2
      // 051: anewarray 78
      // 054: dup_x2
      // 055: dup_x2
      // 056: pop
      // 057: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05a: bipush 1
      // 05b: swap
      // 05c: aastore
      // 05d: dup_x1
      // 05e: swap
      // 05f: bipush 0
      // 060: swap
      // 061: aastore
      // 062: invokestatic a/gW.b ([Ljava/lang/Object;)Z
      // 065: ifeq 0ac
      // 068: goto 076
      // 06b: ldc2_w 3626612029817051843
      // 06e: lload 4
      // 070: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: lload 12
      // 078: bipush 1
      // 079: anewarray 78
      // 07c: dup_x2
      // 07d: dup_x2
      // 07e: pop
      // 07f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 082: bipush 0
      // 083: swap
      // 084: aastore
      // 085: invokestatic a/gW.K ([Ljava/lang/Object;)La/Wq;
      // 088: aload 1
      // 089: lload 6
      // 08b: bipush 2
      // 08c: anewarray 78
      // 08f: dup_x2
      // 090: dup_x2
      // 091: pop
      // 092: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 095: bipush 1
      // 096: swap
      // 097: aastore
      // 098: dup_x1
      // 099: swap
      // 09a: bipush 0
      // 09b: swap
      // 09c: aastore
      // 09d: invokevirtual a/Wq.B ([Ljava/lang/Object;)V
      // 0a0: return
      // 0a1: ldc2_w 3626612029817051843
      // 0a4: lload 4
      // 0a6: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: new java/util/ArrayList
      // 0af: dup
      // 0b0: aload 1
      // 0b1: invokeinterface java/util/List.size ()I 1
      // 0b6: invokespecial java/util/ArrayList.<init> (I)V
      // 0b9: astore 15
      // 0bb: aload 1
      // 0bc: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0c1: astore 16
      // 0c3: aload 16
      // 0c5: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0ca: ifeq 10e
      // 0cd: aload 16
      // 0cf: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0d4: checkcast a/zU
      // 0d7: astore 17
      // 0d9: aload 14
      // 0db: aload 15
      // 0dd: aload 17
      // 0df: invokevirtual a/zU.A ()La/TD;
      // 0e2: aload 17
      // 0e4: invokevirtual a/zU.K ()La/iC;
      // 0e7: lload 8
      // 0e9: dup2_x1
      // 0ea: pop2
      // 0eb: bipush 3
      // 0ec: anewarray 78
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: bipush 2
      // 0f2: swap
      // 0f3: aastore
      // 0f4: dup_x2
      // 0f5: dup_x2
      // 0f6: pop
      // 0f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fa: bipush 1
      // 0fb: swap
      // 0fc: aastore
      // 0fd: dup_x1
      // 0fe: swap
      // 0ff: bipush 0
      // 100: swap
      // 101: aastore
      // 102: invokestatic a/gW.w ([Ljava/lang/Object;)La/TD;
      // 105: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 10a: pop
      // 10b: ifnull 0c3
      // 10e: new a/CPD
      // 111: dup
      // 112: aload 0
      // 113: getstatic a/od.L La/od;
      // 116: aload 15
      // 118: invokespecial a/CPD.<init> (La/ls;La/od;Ljava/util/List;)V
      // 11b: astore 16
      // 11d: getstatic a/gW.f La/yD;
      // 120: aload 16
      // 122: invokestatic a/ia.N ()La/ia;
      // 125: invokeinterface a/ia.K ()La/pX; 1
      // 12a: invokeinterface a/pX.w ()La/CEq; 1
      // 12f: invokevirtual a/yD.N (La/CPD;La/CEq;)La/TB;
      // 132: astore 17
      // 134: getstatic a/gW.T La/BM;
      // 137: aload 2
      // 138: invokevirtual a/BM.Y (La/Kl;)La/wC;
      // 13b: astore 18
      // 13d: aload 18
      // 13f: aload 16
      // 141: aload 17
      // 143: getstatic a/gW.c La/iC;
      // 146: getstatic a/cy.T La/cy;
      // 149: invokevirtual a/wC.e (La/CPD;La/TB;La/iC;La/cy;)V
      // 14c: bipush 0
      // 14d: istore 19
      // 14f: iload 19
      // 151: aload 15
      // 153: invokeinterface java/util/List.size ()I 1
      // 158: if_icmpge 1b1
      // 15b: aload 1
      // 15c: iload 19
      // 15e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 163: checkcast a/zU
      // 166: astore 20
      // 168: aload 14
      // 16a: ifnonnull 1bc
      // 16d: aload 18
      // 16f: aload 15
      // 171: iload 19
      // 173: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 178: checkcast a/TD
      // 17b: iload 3
      // 17c: ifeq 1a0
      // 17f: goto 18d
      // 182: ldc2_w 3626612029817051843
      // 185: lload 4
      // 187: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: aload 20
      // 18f: invokevirtual a/zU.c ()La/tQ;
      // 192: goto 1a1
      // 195: ldc2_w 3626612029817051843
      // 198: lload 4
      // 19a: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: aconst_null
      // 1a1: aload 20
      // 1a3: invokevirtual a/zU.R ()J
      // 1a6: invokevirtual a/wC.X (La/TD;La/tQ;J)V
      // 1a9: aload 14
      // 1ab: iinc 19 1
      // 1ae: ifnull 14f
      // 1b1: aload 18
      // 1b3: invokevirtual a/wC.r ()V
      // 1b6: getstatic a/gW.T La/BM;
      // 1b9: invokevirtual a/BM.t ()V
      // 1bc: goto 1ca
      // 1bf: astore 21
      // 1c1: getstatic a/gW.T La/BM;
      // 1c4: invokevirtual a/BM.t ()V
      // 1c7: aload 21
      // 1c9: athrow
      // 1ca: return
      // try (177 -> 192): 192 java/lang/MatchException
      // try (175 -> 184): 185 java/lang/MatchException
      // try (36 -> 88): 88 java/lang/MatchException
      // try (28 -> 54): 55 java/lang/MatchException
      // try (26 -> 31): 32 java/lang/MatchException
      // try (158 -> 205): 208 null
      // try (208 -> 209): 208 null
   }

   private static boolean b(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/util/List
      // 011: astore 3
      // 012: pop
      // 013: getstatic a/gW.d J
      // 016: lload 1
      // 017: lxor
      // 018: lstore 1
      // 019: ldc2_w 3324203848661363143
      // 01c: lload 1
      // 01d: invokedynamic Á (JJ)[Ljava/lang/String; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: astore 4
      // 024: invokestatic a/ia.N ()La/ia;
      // 027: invokeinterface a/ia.J ()La/DN; 1
      // 02c: invokeinterface a/DN.n ()Z 1
      // 031: aload 4
      // 033: ifnonnull 053
      // 036: ifne 052
      // 039: goto 046
      // 03c: ldc2_w 3323758199020734135
      // 03f: lload 1
      // 040: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: bipush 0
      // 047: ireturn
      // 048: ldc2_w 3323758199020734135
      // 04b: lload 1
      // 04c: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: bipush 0
      // 053: istore 5
      // 055: iload 5
      // 057: aload 3
      // 058: invokeinterface java/util/List.size ()I 1
      // 05d: if_icmpge 1e8
      // 060: aload 3
      // 061: iload 5
      // 063: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 068: checkcast a/zU
      // 06b: invokevirtual a/zU.A ()La/TD;
      // 06e: invokeinterface a/TD.properties ()La/Lr; 1
      // 073: invokevirtual a/Lr.UU ()La/oI;
      // 076: invokevirtual a/oI.oi ()Ljava/util/List;
      // 079: astore 6
      // 07b: bipush 0
      // 07c: aload 4
      // 07e: ifnonnull 1e9
      // 081: istore 7
      // 083: iload 7
      // 085: aload 6
      // 087: invokeinterface java/util/List.size ()I 1
      // 08c: if_icmpge 1d8
      // 08f: aload 4
      // 091: lload 1
      // 092: ldc2_w 9043269173269331939
      // 095: lcmp
      // 096: ifgt 1e5
      // 099: ifnonnull 1e3
      // 09c: aload 6
      // 09e: iload 7
      // 0a0: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0a5: checkcast a/g0
      // 0a8: astore 8
      // 0aa: aload 8
      // 0ac: ldc2_w 1772322285518334534
      // 0af: lload 1
      // 0b0: lcmp
      // 0b1: ifle 0f5
      // 0b4: aload 4
      // 0b6: ifnonnull 0f5
      // 0b9: invokeinterface a/g0.visible ()Z 1
      // 0be: ifne 0e6
      // 0c1: goto 0ce
      // 0c4: ldc2_w 3323758199020734135
      // 0c7: lload 1
      // 0c8: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: aload 4
      // 0d0: lload 1
      // 0d1: lconst_0
      // 0d2: lcmp
      // 0d3: iflt 1d5
      // 0d6: ifnull 1d0
      // 0d9: goto 0e6
      // 0dc: ldc2_w 3323758199020734135
      // 0df: lload 1
      // 0e0: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: aload 8
      // 0e8: goto 0f5
      // 0eb: ldc2_w 3323758199020734135
      // 0ee: lload 1
      // 0ef: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 4
      // 0f7: lconst_0
      // 0f8: lload 1
      // 0f9: lcmp
      // 0fa: ifgt 162
      // 0fd: ifnonnull 160
      // 100: instanceof a/Hf
      // 103: ifeq 15e
      // 106: goto 113
      // 109: ldc2_w 3323758199020734135
      // 10c: lload 1
      // 10d: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 8
      // 115: checkcast a/Hf
      // 118: astore 9
      // 11a: aload 9
      // 11c: invokevirtual a/Hf.uU ()D
      // 11f: invokestatic a/jX.H (D)Z
      // 122: aload 4
      // 124: ifnonnull 15d
      // 127: ifeq 14f
      // 12a: goto 137
      // 12d: ldc2_w 3323758199020734135
      // 130: lload 1
      // 131: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: invokestatic a/jX.o ()La/jI;
      // 13a: invokeinterface a/jI.T ()La/FR; 1
      // 13f: ifnonnull 15e
      // 142: goto 14f
      // 145: ldc2_w 3323758199020734135
      // 148: lload 1
      // 149: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: athrow
      // 14f: bipush 0
      // 150: goto 15d
      // 153: ldc2_w 3323758199020734135
      // 156: lload 1
      // 157: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: ireturn
      // 15e: aload 8
      // 160: aload 4
      // 162: ifnonnull 187
      // 165: instanceof a/gD
      // 168: ifeq 1d0
      // 16b: goto 178
      // 16e: ldc2_w 3323758199020734135
      // 171: lload 1
      // 172: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: aload 8
      // 17a: goto 187
      // 17d: ldc2_w 3323758199020734135
      // 180: lload 1
      // 181: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: athrow
      // 187: checkcast a/gD
      // 18a: astore 9
      // 18c: aload 9
      // 18e: invokevirtual a/gD.Tl ()D
      // 191: invokestatic a/jX.N (D)Z
      // 194: aload 4
      // 196: ifnonnull 1cf
      // 199: ifeq 1c1
      // 19c: goto 1a9
      // 19f: ldc2_w 3323758199020734135
      // 1a2: lload 1
      // 1a3: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: invokestatic a/jX.t ()La/jI;
      // 1ac: invokeinterface a/jI.T ()La/FR; 1
      // 1b1: ifnonnull 1d0
      // 1b4: goto 1c1
      // 1b7: ldc2_w 3323758199020734135
      // 1ba: lload 1
      // 1bb: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: athrow
      // 1c1: bipush 0
      // 1c2: goto 1cf
      // 1c5: ldc2_w 3323758199020734135
      // 1c8: lload 1
      // 1c9: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: athrow
      // 1cf: ireturn
      // 1d0: iinc 7 1
      // 1d3: aload 4
      // 1d5: ifnull 083
      // 1d8: lload 1
      // 1d9: ldc2_w 372322081983977574
      // 1dc: lcmp
      // 1dd: ifgt 1e3
      // 1e0: iinc 5 1
      // 1e3: aload 4
      // 1e5: ifnull 055
      // 1e8: bipush 1
      // 1e9: ireturn
      // try (21 -> 27): 28 java/lang/MatchException
      // try (26 -> 34): 34 java/lang/MatchException
      // try (72 -> 81): 82 java/lang/MatchException
      // try (79 -> 92): 93 java/lang/MatchException
      // try (86 -> 98): 99 java/lang/MatchException
      // try (103 -> 111): 112 java/lang/MatchException
      // try (119 -> 125): 126 java/lang/MatchException
      // try (124 -> 133): 134 java/lang/MatchException
      // try (130 -> 139): 140 java/lang/MatchException
      // try (146 -> 150): 151 java/lang/MatchException
      // try (148 -> 156): 157 java/lang/MatchException
      // try (163 -> 169): 170 java/lang/MatchException
      // try (168 -> 177): 178 java/lang/MatchException
      // try (174 -> 183): 184 java/lang/MatchException
   }

   private static TD w(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/TD
      // 011: astore 2
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast a/iC
      // 018: astore 1
      // 019: pop
      // 01a: getstatic a/gW.d J
      // 01d: lload 3
      // 01e: lxor
      // 01f: lstore 3
      // 020: aload 2
      // 021: invokeinterface a/TD.properties ()La/Lr; 1
      // 026: astore 6
      // 028: ldc2_w 2886960286447398902
      // 02b: lload 3
      // 02c: invokedynamic Á (JJ)[Ljava/lang/String; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: new a/Lr
      // 034: dup
      // 035: aload 6
      // 037: invokevirtual a/Lr.bt ()Ljava/lang/String;
      // 03a: aload 1
      // 03b: aload 6
      // 03d: invokevirtual a/Lr.yM ()La/Gz;
      // 040: new a/by
      // 043: dup
      // 044: invokespecial a/by.<init> ()V
      // 047: bipush 3
      // 048: anewarray 78
      // 04b: dup_x1
      // 04c: swap
      // 04d: bipush 2
      // 04e: swap
      // 04f: aastore
      // 050: dup_x1
      // 051: swap
      // 052: bipush 1
      // 053: swap
      // 054: aastore
      // 055: dup_x1
      // 056: swap
      // 057: bipush 0
      // 058: swap
      // 059: aastore
      // 05a: invokestatic a/gW.X ([Ljava/lang/Object;)La/by;
      // 05d: invokestatic a/Gz.X (La/CNk;)La/Gz;
      // 060: aload 6
      // 062: invokevirtual a/Lr.UU ()La/oI;
      // 065: invokespecial a/Lr.<init> (Ljava/lang/String;La/Gz;La/oI;)V
      // 068: astore 7
      // 06a: astore 5
      // 06c: aload 2
      // 06d: dup
      // 06e: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 071: pop
      // 072: astore 8
      // 074: bipush 0
      // 075: istore 9
      // 077: aload 8
      // 079: aload 5
      // 07b: ifnonnull 0f0
      // 07e: iload 9
      // 080: invokedynamic typeSwitch (La/TD;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ a/e_, a/re, a/cu ]
      // 085: tableswitch 37 0 2 57 81 105
      // 0a0: ldc2_w 2887131325591273606
      // 0a3: lload 3
      // 0a4: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: new java/lang/MatchException
      // 0ad: dup
      // 0ae: aconst_null
      // 0af: aconst_null
      // 0b0: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0b3: athrow
      // 0b4: ldc2_w 2887131325591273606
      // 0b7: lload 3
      // 0b8: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: aload 8
      // 0c0: checkcast a/e_
      // 0c3: astore 10
      // 0c5: new a/e_
      // 0c8: dup
      // 0c9: aload 7
      // 0cb: aload 10
      // 0cd: invokevirtual a/e_.jB ()La/FO;
      // 0d0: invokespecial a/e_.<init> (La/Lr;La/FO;)V
      // 0d3: goto 108
      // 0d6: aload 8
      // 0d8: checkcast a/re
      // 0db: astore 11
      // 0dd: new a/re
      // 0e0: dup
      // 0e1: aload 7
      // 0e3: aload 11
      // 0e5: invokevirtual a/re.l6 ()La/CEP;
      // 0e8: invokespecial a/re.<init> (La/Lr;La/CEP;)V
      // 0eb: goto 108
      // 0ee: aload 8
      // 0f0: checkcast a/cu
      // 0f3: astore 12
      // 0f5: new a/cu
      // 0f8: dup
      // 0f9: aload 7
      // 0fb: aload 12
      // 0fd: invokevirtual a/cu.m ()Ljava/util/List;
      // 100: aload 12
      // 102: invokevirtual a/cu.CI ()Z
      // 105: invokespecial a/cu.<init> (La/Lr;Ljava/util/List;Z)V
      // 108: areturn
      // try (69 -> 75): 75 java/lang/MatchException
      // try (72 -> 85): 85 java/lang/MatchException
   }

   static by X(Object[] var0) {
      return ((iC)var0[0]).U((by)var0[2]).H((CNk)var0[1]);
   }

   private static Wq K(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = d ^ var1;
      long var3 = var1 ^ 20558834712874L;
      String[] var10000 = a<"Á">(-6564064725024972031L, var1);
      Wq var6 = a;
      String[] var5 = var10000;

      try {
         if (var5 != null) {
            return var6;
         }

         if (var6 != null) {
            return var6;
         }
      } catch (MatchException var7) {
         throw a<"Á">(var7, -6564440279524782991L, var1);
      }

      var6 = new Wq(var3, p);
      a = var6;
      return var6;
   }

   public static mU U() {
      return t2.P();
   }

   public static yZ z(yR var0) {
      return p.j(Objects.requireNonNull(var0, null));
   }

   public static yZ z(pD var0) {
      return p.q(Objects.requireNonNull(var0, null));
   }

   public static yR J(yZ var0) {
      return p.B(Objects.requireNonNull(var0, null));
   }

   public static yR A(yZ var0, CPS var1) {
      return p.G(Objects.requireNonNull(var0, null), Objects.requireNonNull(var1, null));
   }

   public static yR o(Supplier<? extends yZ> var0) {
      Objects.requireNonNull(var0, null);
      return p.w(CPS.T, (var1, var3) -> Objects.requireNonNull((yZ)var0.get(), null));
   }

   public static yR A(CPS param0, TN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/gW.d J
      // 03: ldc2_w 133345268807552
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -266580912846554198
      // 0b: lload 2
      // 0c: invokedynamic Á (JJ)[Ljava/lang/String; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 3a
      // 19: getstatic a/CPS.L La/CPS;
      // 1c: if_acmpeq 53
      // 1f: goto 2c
      // 22: ldc2_w -266478037229398822
      // 25: lload 2
      // 26: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: athrow
      // 2c: aload 0
      // 2d: goto 3a
      // 30: ldc2_w -266478037229398822
      // 33: lload 2
      // 34: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: getstatic a/CPS.X La/CPS;
      // 3d: if_acmpeq 53
      // 40: new java/lang/IllegalArgumentException
      // 43: dup
      // 44: aconst_null
      // 45: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 48: athrow
      // 49: ldc2_w -266478037229398822
      // 4c: lload 2
      // 4d: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/gW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: getstatic a/gW.p La/Kl;
      // 56: aload 0
      // 57: aload 1
      // 58: aconst_null
      // 59: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 5c: checkcast a/TN
      // 5f: invokevirtual a/Kl.w (La/CPS;La/TN;)La/yR;
      // 62: areturn
      // try (8 -> 13): 14 java/lang/MatchException
      // try (11 -> 19): 20 java/lang/MatchException
      // try (24 -> 31): 31 java/lang/MatchException
   }

   private static iC G(Object[] var0) {
      Gz var2 = ((_F)var0[0]).S().k();
      return new iC((float)var2.p(), (float)var2.q(), (float)var2.P(), (float)var2.D(), (float)var2.A(), (float)var2.L());
   }

   public static void c() {
      Hx.R();
      aR.r();
      CER.X();
      Hu.M();
      GB.Q();
      s5.m();
      b8.q();
      CET.g();
      p.l();
      T.D();
      a = null;
   }

   static {
      a();
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 11;
         case 1 -> 2;
         case 2 -> 50;
         case 3 -> 4;
         case 4 -> 36;
         case 5 -> 23;
         case 6 -> 37;
         case 7 -> 9;
         case 8 -> 62;
         case 9 -> 29;
         case 10 -> 22;
         case 11 -> 33;
         case 12 -> 40;
         case 13 -> 17;
         case 14 -> 41;
         case 15 -> 49;
         case 16 -> 5;
         case 17 -> 28;
         case 18 -> 6;
         case 19 -> 46;
         case 20 -> 38;
         case 21 -> 32;
         case 22 -> 60;
         case 23 -> 25;
         case 24 -> 19;
         case 25 -> 13;
         case 26 -> 7;
         case 27 -> 3;
         case 28 -> 45;
         case 29 -> 14;
         case 30 -> 35;
         case 31 -> 12;
         case 32 -> 51;
         case 33 -> 15;
         case 34 -> 47;
         case 35 -> 34;
         case 36 -> 24;
         case 37 -> 54;
         case 38 -> 43;
         case 39 -> 59;
         case 40 -> 61;
         case 41 -> 48;
         case 42 -> 39;
         case 43 -> 8;
         case 44 -> 57;
         case 45 -> 21;
         case 46 -> 18;
         case 47 -> 31;
         case 48 -> 30;
         case 49 -> 0;
         case 50 -> 42;
         case 51 -> 53;
         case 52 -> 44;
         case 53 -> 58;
         case 54 -> 10;
         case 55 -> 52;
         case 56 -> 27;
         case 57 -> 55;
         case 58 -> 20;
         case 59 -> 26;
         case 60 -> 16;
         case 61 -> 56;
         case 62 -> 1;
         default -> 63;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "0D-7";
      e[1] = "+hUO2[^H^@#\u0014#PMG*]K";
      e[2] = ";\r)M";
      e[3] = "v.!\u0002Tz}!0M7wh,?&\u0002uy?#\n\u0015x";
      e[4] = "c#=\u001b";
      e[5] = boolean.class;
      g[5] = "java/lang/Boolean";
      e[6] = "eG\u0007h7\u0012\u0010g\fg&]m\u007f\u001f`/\u0014\u0005";
      e[7] = void.class;
      g[7] = "java/lang/Void";
      e[8] = "\u0002Kg\u0004l!\tDvK\r/\u0002Or\u0011";
      e[9] = "_ZS\u001b|r\t\u001bJ\u001c\u0013\u0006e\u0010RB|7\nNP@pO";
      e[10] = "%3V\u0014!\u00111'@*\u001c!\u007f?YZ#\u001a\u007f9\\P\\";
      e[11] = "\u00150\u0014\u0018)k\u0001$\u0002&\u0010[O<\u001bV+`O:\u001e\\Tf\u0018'L^2\"\bb\u001e&";
      e[12] = "9\u001cdH\u001f\b9\u00007\r!\r\u0000@e\u0013D\u000f\u007f\u001f~\u001f\u001dd:\u0011h\u0010J\u001be\ndI!";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, gW.class.getClassLoader());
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

      String var6 = g[var4];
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
            var12 = b(571001984901711L, 0L);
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

      String var6 = g[var4];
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
            var23 = b(571001984901711L, 0L);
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
            var23 = b(571001984901711L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'C' && var8 != 'g' && var8 != 201 && var8 != 222) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 193) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 201) {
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
         throw new RuntimeException("a/gW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
