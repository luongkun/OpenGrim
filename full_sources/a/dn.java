package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;

public class dn {
   private static final float[] i = new float[]{1.0F, 1.0F, 1.0F, 1.0F};
   private final Pq<EW> S;
   private final N5 D;
   private static final long a = odd.sq(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public dn() {
      long var1 = a ^ 117575833191153L;
      long var3 = var1 ^ 69606947109896L;
      super();
      this.S = new Pq<>(var3::new);
      this.D = new N5();
   }

   public boolean T(By param1, iC param2, Ag param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/dn.a J
      // 003: ldc2_w 293056235499
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 133804683191937
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 25971731360567
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: ldc2_w 1826692289894983833
      // 01d: lload 4
      // 01f: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 10
      // 026: aload 0
      // 027: lload 6
      // 029: aload 3
      // 02a: bipush 2
      // 02b: anewarray 4
      // 02e: dup_x1
      // 02f: swap
      // 030: bipush 1
      // 031: swap
      // 032: aastore
      // 033: dup_x2
      // 034: dup_x2
      // 035: pop
      // 036: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 039: bipush 0
      // 03a: swap
      // 03b: aastore
      // 03c: invokevirtual a/dn.h ([Ljava/lang/Object;)Z
      // 03f: aload 10
      // 041: ifnonnull 091
      // 044: ifeq 082
      // 047: goto 055
      // 04a: ldc2_w 1826608961471174424
      // 04d: lload 4
      // 04f: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 3
      // 056: invokevirtual a/Ag.jP ()La/pD;
      // 059: astore 12
      // 05b: aload 12
      // 05d: instanceof a/sz
      // 060: aload 10
      // 062: ifnonnull 091
      // 065: ifeq 082
      // 068: goto 076
      // 06b: ldc2_w 1826608961471174424
      // 06e: lload 4
      // 070: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 12
      // 078: checkcast a/sz
      // 07b: astore 11
      // 07d: aload 10
      // 07f: ifnull 092
      // 082: bipush 0
      // 083: goto 091
      // 086: ldc2_w 1826608961471174424
      // 089: lload 4
      // 08b: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: ireturn
      // 092: aload 3
      // 093: invokevirtual a/Ag.jP ()La/pD;
      // 096: invokeinterface a/pD.properties ()La/m; 1
      // 09b: invokevirtual a/m.fJ ()Z
      // 09e: aload 10
      // 0a0: ifnonnull 137
      // 0a3: ifeq 136
      // 0a6: goto 0b4
      // 0a9: ldc2_w 1826608961471174424
      // 0ac: lload 4
      // 0ae: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 11
      // 0b6: invokestatic a/C0b.i (La/pD;)D
      // 0b9: dconst_0
      // 0ba: dcmpl
      // 0bb: aload 10
      // 0bd: ifnonnull 137
      // 0c0: goto 0ce
      // 0c3: ldc2_w 1826608961471174424
      // 0c6: lload 4
      // 0c8: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: ifle 136
      // 0d1: goto 0df
      // 0d4: ldc2_w 1826608961471174424
      // 0d7: lload 4
      // 0d9: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: athrow
      // 0df: aload 0
      // 0e0: aload 1
      // 0e1: aload 2
      // 0e2: aload 3
      // 0e3: invokevirtual a/Ag.jo ()La/dL;
      // 0e6: invokevirtual a/dL.Nk ()La/CJF;
      // 0e9: invokevirtual a/CJF.T ()D
      // 0ec: aload 11
      // 0ee: invokestatic a/C0b.t (La/pD;)I
      // 0f1: lload 8
      // 0f3: bipush 0
      // 0f4: bipush 6
      // 0f6: anewarray 4
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0fe: bipush 5
      // 0ff: swap
      // 100: aastore
      // 101: dup_x2
      // 102: dup_x2
      // 103: pop
      // 104: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 107: bipush 4
      // 108: swap
      // 109: aastore
      // 10a: dup_x1
      // 10b: swap
      // 10c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10f: bipush 3
      // 110: swap
      // 111: aastore
      // 112: dup_x2
      // 113: dup_x2
      // 114: pop
      // 115: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 118: bipush 2
      // 119: swap
      // 11a: aastore
      // 11b: dup_x1
      // 11c: swap
      // 11d: bipush 1
      // 11e: swap
      // 11f: aastore
      // 120: dup_x1
      // 121: swap
      // 122: bipush 0
      // 123: swap
      // 124: aastore
      // 125: invokevirtual a/dn.Q ([Ljava/lang/Object;)V
      // 128: goto 136
      // 12b: ldc2_w 1826608961471174424
      // 12e: lload 4
      // 130: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: bipush 1
      // 137: ireturn
      // try (18 -> 39): 40 a/Pl
      // try (47 -> 52): 53 a/Pl
      // try (60 -> 63): 64 a/Pl
      // try (69 -> 76): 77 a/Pl
      // try (75 -> 87): 88 a/Pl
      // try (81 -> 93): 94 a/Pl
      // try (92 -> 148): 149 a/Pl
   }

   boolean J(Object[] param1) {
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
      // 04: checkcast a/Ag
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast a/iC
      // 0f: astore 6
      // 11: dup
      // 12: bipush 0
      // 13: aaload
      // 14: checkcast a/By
      // 17: astore 5
      // 19: dup
      // 1a: bipush 2
      // 1b: aaload
      // 1c: checkcast java/lang/Long
      // 1f: invokevirtual java/lang/Long.longValue ()J
      // 22: lstore 2
      // 23: pop
      // 24: getstatic a/dn.a J
      // 27: lload 2
      // 28: lxor
      // 29: lstore 2
      // 2a: lload 2
      // 2b: dup2
      // 2c: ldc2_w 108124012129262
      // 2f: lxor
      // 30: lstore 7
      // 32: dup2
      // 33: ldc2_w 13710644717144
      // 36: lxor
      // 37: lstore 9
      // 39: pop2
      // 3a: ldc2_w -3155144192399022602
      // 3d: lload 2
      // 3e: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: astore 11
      // 45: aload 0
      // 46: aload 11
      // 48: ifnonnull 81
      // 4b: lload 7
      // 4d: aload 4
      // 4f: bipush 2
      // 50: anewarray 4
      // 53: dup_x1
      // 54: swap
      // 55: bipush 1
      // 56: swap
      // 57: aastore
      // 58: dup_x2
      // 59: dup_x2
      // 5a: pop
      // 5b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5e: bipush 0
      // 5f: swap
      // 60: aastore
      // 61: invokevirtual a/dn.h ([Ljava/lang/Object;)Z
      // 64: ifne 80
      // 67: goto 74
      // 6a: ldc2_w -3155210469770192265
      // 6d: lload 2
      // 6e: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: bipush 0
      // 75: ireturn
      // 76: ldc2_w -3155210469770192265
      // 79: lload 2
      // 7a: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 0
      // 81: aload 5
      // 83: aload 6
      // 85: aload 4
      // 87: invokevirtual a/Ag.jo ()La/dL;
      // 8a: invokevirtual a/dL.Nk ()La/CJF;
      // 8d: invokevirtual a/CJF.T ()D
      // 90: getstatic a/od.T La/od;
      // 93: invokevirtual a/od.m ()I
      // 96: lload 9
      // 98: bipush 1
      // 99: bipush 6
      // 9b: anewarray 4
      // 9e: dup_x1
      // 9f: swap
      // a0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a3: bipush 5
      // a4: swap
      // a5: aastore
      // a6: dup_x2
      // a7: dup_x2
      // a8: pop
      // a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ac: bipush 4
      // ad: swap
      // ae: aastore
      // af: dup_x1
      // b0: swap
      // b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // b4: bipush 3
      // b5: swap
      // b6: aastore
      // b7: dup_x2
      // b8: dup_x2
      // b9: pop
      // ba: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // bd: bipush 2
      // be: swap
      // bf: aastore
      // c0: dup_x1
      // c1: swap
      // c2: bipush 1
      // c3: swap
      // c4: aastore
      // c5: dup_x1
      // c6: swap
      // c7: bipush 0
      // c8: swap
      // c9: aastore
      // ca: invokevirtual a/dn.Q ([Ljava/lang/Object;)V
      // cd: bipush 1
      // ce: ireturn
      // try (41 -> 62): 63 a/Pl
      // try (44 -> 69): 69 a/Pl
   }

   private boolean h(Object[] param1) {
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
      // 04: checkcast a/Ag
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic a/dn.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w 2408260618586394795
      // 1d: lload 2
      // 1e: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 5
      // 25: aload 4
      // 27: aload 5
      // 29: ifnonnull 5f
      // 2c: invokevirtual a/Ag.jo ()La/dL;
      // 2f: invokevirtual a/dL.DU ()La/CEO;
      // 32: getstatic a/CEO.J La/CEO;
      // 35: if_acmpne fe
      // 38: goto 45
      // 3b: ldc2_w 2408020196365037354
      // 3e: lload 2
      // 3f: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 4
      // 47: lload 2
      // 48: lconst_0
      // 49: lcmp
      // 4a: iflt 7a
      // 4d: aload 5
      // 4f: ifnonnull 7a
      // 52: goto 5f
      // 55: ldc2_w 2408020196365037354
      // 58: lload 2
      // 59: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: invokevirtual a/Ag.jo ()La/dL;
      // 62: invokevirtual a/dL.ME ()La/sE;
      // 65: getstatic a/sE.i La/sE;
      // 68: if_acmpne fe
      // 6b: aload 4
      // 6d: goto 7a
      // 70: ldc2_w 2408020196365037354
      // 73: lload 2
      // 74: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: invokevirtual a/Ag.jo ()La/dL;
      // 7d: lload 2
      // 7e: lconst_1
      // 7f: lcmp
      // 80: ifle b0
      // 83: aload 5
      // 85: ifnonnull b0
      // 88: invokevirtual a/dL.Nk ()La/CJF;
      // 8b: invokevirtual a/CJF.v ()Z
      // 8e: ifeq fe
      // 91: goto 9e
      // 94: ldc2_w 2408020196365037354
      // 97: lload 2
      // 98: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: aload 4
      // a0: invokevirtual a/Ag.jo ()La/dL;
      // a3: goto b0
      // a6: ldc2_w 2408020196365037354
      // a9: lload 2
      // aa: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: athrow
      // b0: aload 5
      // b2: ifnonnull dd
      // b5: invokevirtual a/dL.p4 ()La/ek;
      // b8: invokevirtual a/ek.v ()Z
      // bb: ifeq fe
      // be: goto cb
      // c1: ldc2_w 2408020196365037354
      // c4: lload 2
      // c5: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: athrow
      // cb: aload 4
      // cd: invokevirtual a/Ag.jo ()La/dL;
      // d0: goto dd
      // d3: ldc2_w 2408020196365037354
      // d6: lload 2
      // d7: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: athrow
      // dd: invokevirtual a/dL.vk ()Ljava/util/List;
      // e0: invokeinterface java/util/List.isEmpty ()Z 1
      // e5: aload 5
      // e7: ifnonnull fb
      // ea: ifeq fe
      // ed: goto fa
      // f0: ldc2_w 2408020196365037354
      // f3: lload 2
      // f4: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f9: athrow
      // fa: bipush 1
      // fb: goto ff
      // fe: bipush 0
      // ff: ireturn
      // try (21 -> 28): 29 a/Pl
      // try (24 -> 40): 41 a/Pl
      // try (45 -> 50): 51 a/Pl
      // try (55 -> 65): 66 a/Pl
      // try (62 -> 72): 73 a/Pl
      // try (77 -> 82): 83 a/Pl
      // try (79 -> 89): 90 a/Pl
      // try (94 -> 99): 100 a/Pl
   }

   private void Q(Object[] param1) {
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
      // 004: checkcast a/iC
      // 007: astore 9
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast a/By
      // 00f: astore 2
      // 010: dup
      // 011: bipush 4
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 7
      // 01b: dup
      // 01c: bipush 5
      // 01d: aaload
      // 01e: checkcast java/lang/Boolean
      // 021: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 024: istore 6
      // 026: dup
      // 027: bipush 3
      // 028: aaload
      // 029: checkcast java/lang/Integer
      // 02c: invokevirtual java/lang/Integer.intValue ()I
      // 02f: istore 5
      // 031: dup
      // 032: bipush 2
      // 033: aaload
      // 034: checkcast java/lang/Double
      // 037: invokevirtual java/lang/Double.doubleValue ()D
      // 03a: dstore 3
      // 03b: pop
      // 03c: getstatic a/dn.a J
      // 03f: lload 7
      // 041: lxor
      // 042: lstore 7
      // 044: lload 7
      // 046: dup2
      // 047: ldc2_w 121700542897165
      // 04a: lxor
      // 04b: lstore 10
      // 04d: pop2
      // 04e: ldc2_w 3232936281196043549
      // 051: lload 7
      // 053: invokedynamic Ï (JJ)[Ljava/lang/String; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: astore 12
      // 05a: dload 3
      // 05b: aload 12
      // 05d: ifnonnull 090
      // 060: dconst_0
      // 061: lload 7
      // 063: lconst_1
      // 064: lcmp
      // 065: ifle 08f
      // 068: dcmpg
      // 069: ifgt 086
      // 06c: goto 07a
      // 06f: ldc2_w 3232862920350360220
      // 072: lload 7
      // 074: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: return
      // 07b: ldc2_w 3232862920350360220
      // 07e: lload 7
      // 080: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: dload 3
      // 087: ldc2_w 0.5
      // 08a: dmul
      // 08b: aload 2
      // 08c: invokevirtual a/By.pP ()D
      // 08f: dadd
      // 090: dstore 13
      // 092: aload 2
      // 093: invokevirtual a/By.p ()D
      // 096: dload 13
      // 098: dsub
      // 099: dstore 15
      // 09b: aload 2
      // 09c: invokevirtual a/By.p_ ()D
      // 09f: dload 13
      // 0a1: dsub
      // 0a2: dstore 17
      // 0a4: aload 2
      // 0a5: invokevirtual a/By.pF ()D
      // 0a8: aload 2
      // 0a9: invokevirtual a/By.p ()D
      // 0ac: dsub
      // 0ad: dload 13
      // 0af: ldc2_w 2.0
      // 0b2: dmul
      // 0b3: dadd
      // 0b4: dconst_1
      // 0b5: invokestatic java/lang/Math.max (DD)D
      // 0b8: dstore 19
      // 0ba: aload 2
      // 0bb: invokevirtual a/By.P ()D
      // 0be: aload 2
      // 0bf: invokevirtual a/By.p_ ()D
      // 0c2: dsub
      // 0c3: dload 13
      // 0c5: ldc2_w 2.0
      // 0c8: dmul
      // 0c9: dadd
      // 0ca: dconst_1
      // 0cb: invokestatic java/lang/Math.max (DD)D
      // 0ce: dstore 21
      // 0d0: aload 0
      // 0d1: getfield a/dn.D La/N5;
      // 0d4: aload 9
      // 0d6: dload 15
      // 0d8: dload 17
      // 0da: dload 19
      // 0dc: dload 21
      // 0de: iload 5
      // 0e0: bipush 6
      // 0e2: anewarray 4
      // 0e5: dup_x1
      // 0e6: swap
      // 0e7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ea: bipush 5
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x2
      // 0ee: dup_x2
      // 0ef: pop
      // 0f0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f3: bipush 4
      // 0f4: swap
      // 0f5: aastore
      // 0f6: dup_x2
      // 0f7: dup_x2
      // 0f8: pop
      // 0f9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0fc: bipush 3
      // 0fd: swap
      // 0fe: aastore
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 105: bipush 2
      // 106: swap
      // 107: aastore
      // 108: dup_x2
      // 109: dup_x2
      // 10a: pop
      // 10b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 10e: bipush 1
      // 10f: swap
      // 110: aastore
      // 111: dup_x1
      // 112: swap
      // 113: bipush 0
      // 114: swap
      // 115: aastore
      // 116: invokevirtual a/N5.T ([Ljava/lang/Object;)V
      // 119: aload 0
      // 11a: getfield a/dn.S La/Pq;
      // 11d: invokestatic a/ia.N ()La/ia;
      // 120: invokeinterface a/ia.K ()La/pX; 1
      // 125: invokeinterface a/pX.M ()J 1
      // 12a: invokevirtual a/Pq.K (J)Ljava/lang/Object;
      // 12d: checkcast a/EW
      // 130: astore 23
      // 132: aload 23
      // 134: aload 2
      // 135: dload 15
      // 137: dload 17
      // 139: dload 19
      // 13b: dload 21
      // 13d: dload 3
      // 13e: iload 6
      // 140: ifeq 154
      // 143: getstatic a/dn.i [F
      // 146: goto 157
      // 149: ldc2_w 3232862920350360220
      // 14c: lload 7
      // 14e: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/dn.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: invokestatic a/fo.d ()[F
      // 157: lload 10
      // 159: bipush 8
      // 15b: anewarray 4
      // 15e: dup_x2
      // 15f: dup_x2
      // 160: pop
      // 161: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 164: bipush 7
      // 166: swap
      // 167: aastore
      // 168: dup_x1
      // 169: swap
      // 16a: bipush 6
      // 16c: swap
      // 16d: aastore
      // 16e: dup_x2
      // 16f: dup_x2
      // 170: pop
      // 171: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 174: bipush 5
      // 175: swap
      // 176: aastore
      // 177: dup_x2
      // 178: dup_x2
      // 179: pop
      // 17a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 17d: bipush 4
      // 17e: swap
      // 17f: aastore
      // 180: dup_x2
      // 181: dup_x2
      // 182: pop
      // 183: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 186: bipush 3
      // 187: swap
      // 188: aastore
      // 189: dup_x2
      // 18a: dup_x2
      // 18b: pop
      // 18c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 18f: bipush 2
      // 190: swap
      // 191: aastore
      // 192: dup_x2
      // 193: dup_x2
      // 194: pop
      // 195: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 198: bipush 1
      // 199: swap
      // 19a: aastore
      // 19b: dup_x1
      // 19c: swap
      // 19d: bipush 0
      // 19e: swap
      // 19f: aastore
      // 1a0: invokevirtual a/EW.V ([Ljava/lang/Object;)V
      // 1a3: invokestatic a/ia.N ()La/ia;
      // 1a6: invokeinterface a/ia.K ()La/pX; 1
      // 1ab: getstatic a/n_.gv La/n_;
      // 1ae: bipush 4
      // 1af: aload 0
      // 1b0: getfield a/dn.D La/N5;
      // 1b3: aload 23
      // 1b5: invokeinterface a/pX.v (La/n_;ILjava/util/function/Consumer;Ljava/util/function/Consumer;)V 5
      // 1ba: return
      // try (50 -> 60): 61 a/Pl
      // try (53 -> 66): 66 a/Pl
      // try (169 -> 180): 180 a/Pl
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
         case 0 -> 28;
         case 1 -> 59;
         case 2 -> 41;
         case 3 -> 25;
         case 4 -> 48;
         case 5 -> 60;
         case 6 -> 23;
         case 7 -> 31;
         case 8 -> 53;
         case 9 -> 3;
         case 10 -> 57;
         case 11 -> 55;
         case 12 -> 44;
         case 13 -> 43;
         case 14 -> 1;
         case 15 -> 54;
         case 16 -> 19;
         case 17 -> 30;
         case 18 -> 4;
         case 19 -> 16;
         case 20 -> 18;
         case 21 -> 5;
         case 22 -> 13;
         case 23 -> 12;
         case 24 -> 32;
         case 25 -> 21;
         case 26 -> 56;
         case 27 -> 42;
         case 28 -> 37;
         case 29 -> 34;
         case 30 -> 11;
         case 31 -> 20;
         case 32 -> 58;
         case 33 -> 51;
         case 34 -> 46;
         case 35 -> 15;
         case 36 -> 17;
         case 37 -> 33;
         case 38 -> 26;
         case 39 -> 40;
         case 40 -> 49;
         case 41 -> 29;
         case 42 -> 10;
         case 43 -> 63;
         case 44 -> 7;
         case 45 -> 47;
         case 46 -> 27;
         case 47 -> 62;
         case 48 -> 22;
         case 49 -> 8;
         case 50 -> 24;
         case 51 -> 39;
         case 52 -> 50;
         case 53 -> 38;
         case 54 -> 2;
         case 55 -> 36;
         case 56 -> 6;
         case 57 -> 0;
         case 58 -> 52;
         case 59 -> 9;
         case 60 -> 45;
         case 61 -> 35;
         case 62 -> 14;
         default -> 61;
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
      b[0] = "c\u001fC\u001f";
      b[1] = "5%kr";
      b[2] = "iy\u0007g";
      b[3] = "D; T(\u00121\u001b+[9]L\u00038\\0\u0014$";
      b[4] = "S#.8@\u001bX,?w!\u0015S';-";
      b[5] = "7?\b/rO{>\u0015Hp=ui\u000e$|\u00077i\u000bHfSck\u0002r$Sf\u0007";
      b[6] = "(\nc4?\u001do\u0017o<NN\u0011Q ($Q)\u0014s1(,";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, dn.class.getClassLoader());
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
            var12 = b(310636160221838L, 0L);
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
            var23 = b(310636160221838L, 0L);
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
            var23 = b(310636160221838L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 200 && var8 != 't' && var8 != 229) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 207) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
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
         throw new RuntimeException("a/dn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
