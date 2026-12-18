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
import java.util.List;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

class CEX implements CEv {
   private final List<H0> g = new ArrayList<>();
   private int G;
   private final List<mq> Z = new ArrayList<>();
   private int n;
   private final DS T = DS.t();
   private final QP b = new QP();
   private static final long a = odd.dp(MethodHandles.lookup().lookupClass());
   private static final long c;
   private static final Object[] d = new Object[7];
   private static final String[] e = new String[7];

   @Override
   public a9 A(List<SI> param1, boolean param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CEX.a J
      // 003: ldc2_w 125429577438407
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 136016519444139
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 104933936533989
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: ldc2_w 7587561227654394536
      // 01d: lload 4
      // 01f: invokedynamic Ô (JJ)I bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: bipush 0
      // 025: istore 11
      // 027: istore 10
      // 029: iload 11
      // 02b: aload 0
      // 02c: getfield a/CEX.G I
      // 02f: if_icmpge 0a7
      // 032: aload 0
      // 033: getfield a/CEX.g Ljava/util/List;
      // 036: iload 11
      // 038: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 03d: checkcast a/H0
      // 040: astore 12
      // 042: iload 10
      // 044: ifeq 0e9
      // 047: iload 10
      // 049: ifeq 0a2
      // 04c: goto 05a
      // 04f: ldc2_w 7587613271464967918
      // 052: lload 4
      // 054: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 12
      // 05c: aload 1
      // 05d: lload 6
      // 05f: iload 2
      // 060: bipush 3
      // 061: anewarray 4
      // 064: dup_x1
      // 065: swap
      // 066: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 069: bipush 2
      // 06a: swap
      // 06b: aastore
      // 06c: dup_x2
      // 06d: dup_x2
      // 06e: pop
      // 06f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 072: bipush 1
      // 073: swap
      // 074: aastore
      // 075: dup_x1
      // 076: swap
      // 077: bipush 0
      // 078: swap
      // 079: aastore
      // 07a: invokevirtual a/H0.P ([Ljava/lang/Object;)Z
      // 07d: ifeq 09f
      // 080: goto 08e
      // 083: ldc2_w 7587613271464967918
      // 086: lload 4
      // 088: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 12
      // 090: getfield a/H0.G La/BK;
      // 093: areturn
      // 094: ldc2_w 7587613271464967918
      // 097: lload 4
      // 099: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: iinc 11 1
      // 0a2: iload 10
      // 0a4: ifne 029
      // 0a7: aload 0
      // 0a8: iload 10
      // 0aa: ifeq 0fd
      // 0ad: getfield a/CEX.G I
      // 0b0: aload 0
      // 0b1: getfield a/CEX.g Ljava/util/List;
      // 0b4: invokeinterface java/util/List.size ()I 1
      // 0b9: if_icmpne 0e9
      // 0bc: goto 0ca
      // 0bf: ldc2_w 7587613271464967918
      // 0c2: lload 4
      // 0c4: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: aload 0
      // 0cb: getfield a/CEX.g Ljava/util/List;
      // 0ce: new a/H0
      // 0d1: dup
      // 0d2: invokespecial a/H0.<init> ()V
      // 0d5: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0da: pop
      // 0db: goto 0e9
      // 0de: ldc2_w 7587613271464967918
      // 0e1: lload 4
      // 0e3: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: aload 0
      // 0ea: getfield a/CEX.g Ljava/util/List;
      // 0ed: aload 0
      // 0ee: dup
      // 0ef: getfield a/CEX.G I
      // 0f2: dup_x1
      // 0f3: bipush 1
      // 0f4: iadd
      // 0f5: putfield a/CEX.G I
      // 0f8: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0fd: checkcast a/H0
      // 100: astore 11
      // 102: aload 11
      // 104: aload 1
      // 105: iload 2
      // 106: lload 8
      // 108: fload 3
      // 109: bipush 4
      // 10a: anewarray 4
      // 10d: dup_x1
      // 10e: swap
      // 10f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 112: bipush 3
      // 113: swap
      // 114: aastore
      // 115: dup_x2
      // 116: dup_x2
      // 117: pop
      // 118: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11b: bipush 2
      // 11c: swap
      // 11d: aastore
      // 11e: dup_x1
      // 11f: swap
      // 120: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 123: bipush 1
      // 124: swap
      // 125: aastore
      // 126: dup_x1
      // 127: swap
      // 128: bipush 0
      // 129: swap
      // 12a: aastore
      // 12b: invokevirtual a/H0.g ([Ljava/lang/Object;)V
      // 12e: aload 11
      // 130: getfield a/H0.G La/BK;
      // 133: areturn
      // try (30 -> 34): 35 a/Pl
      // try (32 -> 65): 66 a/Pl
      // try (39 -> 73): 73 a/Pl
      // try (80 -> 88): 89 a/Pl
      // try (83 -> 100): 101 a/Pl
   }

   @Override
   public C0D G(pD param1, float param2, float param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/CEX.a J
      // 003: ldc2_w 90384013798835
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 5774072947519
      // 00f: lxor
      // 010: lstore 7
      // 012: pop2
      // 013: ldc2_w 1168770533475257308
      // 016: lload 5
      // 018: invokedynamic Ô (JJ)I bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: bipush 0
      // 01e: istore 10
      // 020: istore 9
      // 022: iload 10
      // 024: aload 0
      // 025: getfield a/CEX.n I
      // 028: if_icmpge 0a5
      // 02b: aload 0
      // 02c: getfield a/CEX.Z Ljava/util/List;
      // 02f: iload 9
      // 031: ifeq 0fb
      // 034: iload 10
      // 036: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 03b: checkcast a/mq
      // 03e: astore 11
      // 040: iload 9
      // 042: ifeq 0a0
      // 045: aload 11
      // 047: aload 1
      // 048: fload 2
      // 049: fload 3
      // 04a: lload 7
      // 04c: iload 4
      // 04e: bipush 5
      // 04f: anewarray 4
      // 052: dup_x1
      // 053: swap
      // 054: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 057: bipush 4
      // 058: swap
      // 059: aastore
      // 05a: dup_x2
      // 05b: dup_x2
      // 05c: pop
      // 05d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 060: bipush 3
      // 061: swap
      // 062: aastore
      // 063: dup_x1
      // 064: swap
      // 065: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 068: bipush 2
      // 069: swap
      // 06a: aastore
      // 06b: dup_x1
      // 06c: swap
      // 06d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 070: bipush 1
      // 071: swap
      // 072: aastore
      // 073: dup_x1
      // 074: swap
      // 075: bipush 0
      // 076: swap
      // 077: aastore
      // 078: invokevirtual a/mq.b ([Ljava/lang/Object;)Z
      // 07b: ifeq 09d
      // 07e: goto 08c
      // 081: ldc2_w 1168893243393574810
      // 084: lload 5
      // 086: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 11
      // 08e: getfield a/mq.q La/C0D;
      // 091: areturn
      // 092: ldc2_w 1168893243393574810
      // 095: lload 5
      // 097: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: iinc 10 1
      // 0a0: iload 9
      // 0a2: ifne 022
      // 0a5: aload 0
      // 0a6: iload 9
      // 0a8: ifeq 0fb
      // 0ab: getfield a/CEX.n I
      // 0ae: aload 0
      // 0af: getfield a/CEX.Z Ljava/util/List;
      // 0b2: invokeinterface java/util/List.size ()I 1
      // 0b7: if_icmpne 0e7
      // 0ba: goto 0c8
      // 0bd: ldc2_w 1168893243393574810
      // 0c0: lload 5
      // 0c2: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: getfield a/CEX.Z Ljava/util/List;
      // 0cc: new a/mq
      // 0cf: dup
      // 0d0: invokespecial a/mq.<init> ()V
      // 0d3: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0d8: pop
      // 0d9: goto 0e7
      // 0dc: ldc2_w 1168893243393574810
      // 0df: lload 5
      // 0e1: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: aload 0
      // 0e8: getfield a/CEX.Z Ljava/util/List;
      // 0eb: aload 0
      // 0ec: dup
      // 0ed: getfield a/CEX.n I
      // 0f0: dup_x1
      // 0f1: bipush 1
      // 0f2: iadd
      // 0f3: putfield a/CEX.n I
      // 0f6: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0fb: checkcast a/mq
      // 0fe: astore 10
      // 100: aload 10
      // 102: aload 1
      // 103: fload 2
      // 104: fload 3
      // 105: iload 4
      // 107: bipush 4
      // 108: anewarray 4
      // 10b: dup_x1
      // 10c: swap
      // 10d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 110: bipush 3
      // 111: swap
      // 112: aastore
      // 113: dup_x1
      // 114: swap
      // 115: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 118: bipush 2
      // 119: swap
      // 11a: aastore
      // 11b: dup_x1
      // 11c: swap
      // 11d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 120: bipush 1
      // 121: swap
      // 122: aastore
      // 123: dup_x1
      // 124: swap
      // 125: bipush 0
      // 126: swap
      // 127: aastore
      // 128: invokevirtual a/mq.C ([Ljava/lang/Object;)V
      // 12b: aload 10
      // 12d: getfield a/mq.q La/C0D;
      // 130: areturn
      // try (28 -> 70): 71 a/Pl
      // try (30 -> 78): 78 a/Pl
      // try (85 -> 93): 94 a/Pl
      // try (88 -> 105): 106 a/Pl
   }

   @Override
   public a9 a() {
      return new BK();
   }

   @Override
   public void w(a9 var1, Runnable var2) {
      X(new Object[]{var1}).j(var2);
   }

   @Override
   public void t(a9 var1) {
      X(new Object[]{var1}).c();
   }

   @Override
   public void m() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CEX.a J
      // 03: ldc2_w 71011086573090
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2569686467410573389
      // 0b: lload 1
      // 0c: invokedynamic Ô (JJ)I bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: bipush 0
      // 12: istore 4
      // 14: istore 3
      // 15: iload 4
      // 17: aload 0
      // 18: getfield a/CEX.n I
      // 1b: if_icmpge e1
      // 1e: aload 0
      // 1f: getfield a/CEX.Z Ljava/util/List;
      // 22: iload 4
      // 24: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 29: checkcast a/mq
      // 2c: astore 5
      // 2e: iload 3
      // 2f: ifeq f1
      // 32: aload 5
      // 34: iload 3
      // 35: ifeq 7b
      // 38: goto 45
      // 3b: ldc2_w 2569774829570503691
      // 3e: lload 1
      // 3f: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: getfield a/mq.q La/C0D;
      // 48: invokevirtual a/C0D.Y ()Z
      // 4b: ifeq 6c
      // 4e: goto 5b
      // 51: ldc2_w 2569774829570503691
      // 54: lload 1
      // 55: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: iload 3
      // 5c: ifne da
      // 5f: goto 6c
      // 62: ldc2_w 2569774829570503691
      // 65: lload 1
      // 66: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 5
      // 6e: goto 7b
      // 71: ldc2_w 2569774829570503691
      // 74: lload 1
      // 75: invokedynamic Ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEX.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: getfield a/mq.q La/C0D;
      // 7e: astore 6
      // 80: aload 5
      // 82: getfield a/mq.V La/BK;
      // 85: aload 6
      // 87: invokedynamic run (La/C0D;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/CEX.lambda$flush$0 (La/C0D;)V, ()V ]
      // 8c: invokevirtual a/BK.j (Ljava/lang/Runnable;)La/jf;
      // 8f: pop
      // 90: new a/jO
      // 93: dup
      // 94: invokespecial a/jO.<init> ()V
      // 97: aload 5
      // 99: getfield a/mq.N F
      // 9c: invokevirtual a/jO.r (F)La/jO;
      // 9f: aload 5
      // a1: getfield a/mq.A La/pD;
      // a4: invokevirtual a/jO.I (La/pD;)La/jO;
      // a7: getstatic a/xJ.n La/xJ;
      // aa: invokevirtual a/jO.i (La/xJ;)La/jO;
      // ad: bipush 1
      // ae: invokevirtual a/jO.y (Z)La/jO;
      // b1: aload 5
      // b3: getfield a/mq.D F
      // b6: invokevirtual a/jO.x (F)La/jO;
      // b9: aload 5
      // bb: getfield a/mq.f I
      // be: invokevirtual a/jO.w (I)La/jO;
      // c1: astore 7
      // c3: aload 0
      // c4: getfield a/CEX.T La/DS;
      // c7: getstatic a/La.L La/La;
      // ca: invokevirtual a/La.Z ()La/rq;
      // cd: aload 7
      // cf: aload 5
      // d1: getfield a/mq.V La/BK;
      // d4: invokevirtual a/BK.C ()La/jf;
      // d7: invokestatic a/PU.l (La/DS;La/rq;La/jO;La/jI;)V
      // da: iinc 4 1
      // dd: iload 3
      // de: ifne 15
      // e1: aload 0
      // e2: getstatic a/CEX.c J
      // e5: l2i
      // e6: putfield a/CEX.n I
      // e9: aload 0
      // ea: getstatic a/CEX.c J
      // ed: l2i
      // ee: putfield a/CEX.G I
      // f1: return
      // try (20 -> 25): 26 a/Pl
      // try (22 -> 33): 34 a/Pl
      // try (30 -> 40): 41 a/Pl
      // try (38 -> 46): 47 a/Pl
   }

   @Override
   public void Y(jO var1, Runnable var2) {
      K1.v().q(var1, var2);
   }

   @Override
   public boolean B() {
      return NW.K();
   }

   @Override
   public void m(a9 var1, yl var2) {
      BY.W(var1, var2);
   }

   @Override
   public void a(a9 var1, boolean var2, fB var3) {
      BY.O(var1, var2, var3);
   }

   @Override
   public void G(a9 var1, boolean var2, JA var3) {
      BY.z(var1, var2, var3);
   }

   @Override
   public void O(a9 var1, boolean var2, oO var3) {
      BY.t(var1, var2, var3);
   }

   @Override
   public void I(a9 var1, eB var2) {
      BY.h(var1, var2);
   }

   @Override
   public void M(a9 var1, EO var2) {
      this.b.s(var1, var2);
   }

   @Override
   public void i(a9 var1, w6 var2) {
      e5.O(var1.W(), var2);
   }

   @Override
   public void S(a9 var1, pD var2, float var3, float var4, float var5, int var6) {
      rq var7 = La.L.Z();

      try {
         if (var7.T() == null) {
            return;
         }
      } catch (Pl var10) {
         throw a(var10);
      }

      jI var10000;
      label24: {
         try {
            if (var5 > 0.0F) {
               var10000 = var1.W();
               break label24;
            }
         } catch (Pl var11) {
            throw a(var11);
         }

         var10000 = var1.O();
      }

      jI var8 = var10000;
      jO var9 = new jO().r(var3).I(var2).i(xJ.n).v(true).y(true).x(var4).k(var5).w(var6);
      PU.l(this.T, var7, var9, var8);
   }

   @Override
   public void B(SI var1, float var2, bO var3, jO var4) {
      Runnable var5 = () -> NW.X(() -> {
         nl var2x = new nl(Hm.s());
         var2x.u(NW.A(su.b(var1), var2));
         var2x.g();
      });
      WM.Z(var5, this.T, var3, var4);
   }

   private static BK X(Object[] var0) {
      return (BK)var0[0];
   }

   static {
      b();
      long var0 = a ^ 57176460290700L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 1701991533854333612L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      c = var7;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 13;
         case 1 -> 53;
         case 2 -> 27;
         case 3 -> 6;
         case 4 -> 16;
         case 5 -> 1;
         case 6 -> 54;
         case 7 -> 11;
         case 8 -> 35;
         case 9 -> 8;
         case 10 -> 51;
         case 11 -> 58;
         case 12 -> 32;
         case 13 -> 34;
         case 14 -> 17;
         case 15 -> 56;
         case 16 -> 4;
         case 17 -> 29;
         case 18 -> 21;
         case 19 -> 57;
         case 20 -> 43;
         case 21 -> 24;
         case 22 -> 19;
         case 23 -> 28;
         case 24 -> 12;
         case 25 -> 62;
         case 26 -> 10;
         case 27 -> 42;
         case 28 -> 50;
         case 29 -> 59;
         case 30 -> 3;
         case 31 -> 26;
         case 32 -> 22;
         case 33 -> 23;
         case 34 -> 7;
         case 35 -> 39;
         case 36 -> 5;
         case 37 -> 48;
         case 38 -> 47;
         case 39 -> 61;
         case 40 -> 33;
         case 41 -> 46;
         case 42 -> 63;
         case 43 -> 37;
         case 44 -> 49;
         case 45 -> 25;
         case 46 -> 40;
         case 47 -> 30;
         case 48 -> 36;
         case 49 -> 9;
         case 50 -> 20;
         case 51 -> 38;
         case 52 -> 18;
         case 53 -> 60;
         case 54 -> 41;
         case 55 -> 45;
         case 56 -> 2;
         case 57 -> 15;
         case 58 -> 31;
         case 59 -> 14;
         case 60 -> 44;
         case 61 -> 0;
         case 62 -> 52;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      d[0] = "4\u001ce\u000e";
      d[1] = int.class;
      e[1] = "java/lang/Integer";
      d[2] = "*8\u0017}e";
      d[3] = "@d9 ";
      d[4] = ".c5\u001b\u0000\u0007%l$Ta\t.g \u000e";
      d[5] = "\u0006\u0001Pj9Y\r\u0006I\u0004\\3\u0012B\rme\u000e\u001eZO\u0004";
      d[6] = "{&f;\u0007U~#2>z\u0007Bxf8\u0018\r0=>f\nnxy:=\u0019\u001c=!d/z";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, CEX.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(329558725980318L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(329558725980318L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(329558725980318L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'a' && var8 != 240 && var8 != 'd' && var8 != 181) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'x') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 212) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 240) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("a/CEX" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
