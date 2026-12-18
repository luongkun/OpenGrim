package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import org.jspecify.annotations.Nullable;

public class Om extends OB {
   private static final od VW = od.Y.m(120.0);
   public final MW<@Nullable CEA> VI = new MW<>(this, null, Kw.e);
   private final VL Ve = new VL(this);
   private final Map<wy, v0> VX = new IdentityHashMap<>();
   private @Nullable Po V6;
   private @Nullable a1 Vi;
   private @Nullable f VP;
   private static final long ab = odd.WE(MethodHandles.lookup().lookupClass());
   private static final Object[] bb = new Object[7];
   private static final String[] db = new String[7];

   @Override
   protected void l(MQ param1, long param2, Po param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Om.ab J
      // 03: ldc2_w 21265240615245
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 4018208177626844506
      // 0c: lload 5
      // 0e: invokedynamic t (JJ)Ljava/lang/String; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 7
      // 15: aload 0
      // 16: aload 7
      // 18: ifnonnull 66
      // 1b: getfield a/Om.V6 La/Po;
      // 1e: aload 4
      // 20: if_acmpeq 69
      // 23: goto 31
      // 26: ldc2_w 4018173119720354135
      // 29: lload 5
      // 2b: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 0
      // 32: aload 4
      // 34: putfield a/Om.V6 La/Po;
      // 37: aload 0
      // 38: aload 4
      // 3a: getstatic a/tG.R La/tG;
      // 3d: aload 4
      // 3f: getstatic a/tG.R La/tG;
      // 42: invokevirtual a/Po.j (La/tG;)F
      // 45: getstatic a/fQ.I La/fQ;
      // 48: invokevirtual a/Po.Z (La/tG;FLa/fQ;)La/a1;
      // 4b: putfield a/Om.Vi La/a1;
      // 4e: aload 0
      // 4f: getfield a/Om.VX Ljava/util/Map;
      // 52: invokeinterface java/util/Map.clear ()V 1
      // 57: aload 0
      // 58: goto 66
      // 5b: ldc2_w 4018173119720354135
      // 5e: lload 5
      // 60: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: invokevirtual a/Om.h ()V
      // 69: return
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 35): 36 a/Pl
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Om.ab J
      // 03: ldc2_w 98144007904411
      // 06: lxor
      // 07: lstore 5
      // 09: lload 5
      // 0b: dup2
      // 0c: ldc2_w 31062196133655
      // 0f: lxor
      // 10: lstore 7
      // 12: dup2
      // 13: ldc2_w 52703848468933
      // 16: lxor
      // 17: lstore 9
      // 19: pop2
      // 1a: ldc2_w -9073133558857320308
      // 1d: lload 5
      // 1f: invokedynamic t (JJ)Ljava/lang/String; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 0
      // 25: lload 9
      // 27: bipush 1
      // 28: anewarray 136
      // 2b: dup_x2
      // 2c: dup_x2
      // 2d: pop
      // 2e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31: bipush 0
      // 32: swap
      // 33: aastore
      // 34: invokevirtual a/Om.X ([Ljava/lang/Object;)V
      // 37: astore 11
      // 39: aload 0
      // 3a: getfield a/Om.VI La/MW;
      // 3d: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 40: checkcast a/CEA
      // 43: astore 12
      // 45: aload 11
      // 47: ifnonnull a1
      // 4a: aload 12
      // 4c: ifnonnull 7a
      // 4f: goto 5d
      // 52: ldc2_w -9073309332227832703
      // 55: lload 5
      // 57: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 0
      // 5e: fconst_0
      // 5f: fload 1
      // 60: fload 2
      // 61: invokestatic java/lang/Math.clamp (FFF)F
      // 64: fconst_0
      // 65: fload 3
      // 66: fload 4
      // 68: invokestatic java/lang/Math.clamp (FFF)F
      // 6b: invokevirtual a/Om.I (FF)V
      // 6e: return
      // 6f: ldc2_w -9073309332227832703
      // 72: lload 5
      // 74: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: aload 12
      // 7c: aload 11
      // 7e: ifnonnull be
      // 81: lload 7
      // 83: bipush 1
      // 84: anewarray 136
      // 87: dup_x2
      // 88: dup_x2
      // 89: pop
      // 8a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8d: bipush 0
      // 8e: swap
      // 8f: aastore
      // 90: invokevirtual a/CEA.j ([Ljava/lang/Object;)V
      // 93: goto a1
      // 96: ldc2_w -9073309332227832703
      // 99: lload 5
      // 9b: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: aload 12
      // a3: bipush 0
      // a4: anewarray 136
      // a7: invokevirtual a/CEA.U ([Ljava/lang/Object;)Z
      // aa: ifeq bc
      // ad: fconst_0
      // ae: goto c5
      // b1: ldc2_w -9073309332227832703
      // b4: lload 5
      // b6: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: athrow
      // bc: aload 12
      // be: bipush 0
      // bf: anewarray 136
      // c2: invokevirtual a/CEA.o ([Ljava/lang/Object;)F
      // c5: fstore 13
      // c7: aload 0
      // c8: aload 12
      // ca: bipush 0
      // cb: anewarray 136
      // ce: invokevirtual a/CEA.W ([Ljava/lang/Object;)F
      // d1: fload 1
      // d2: fload 2
      // d3: invokestatic java/lang/Math.clamp (FFF)F
      // d6: fload 13
      // d8: fload 3
      // d9: fload 4
      // db: invokestatic java/lang/Math.clamp (FFF)F
      // de: invokevirtual a/Om.I (FF)V
      // e1: return
      // try (35 -> 39): 40 a/Pl
      // try (37 -> 55): 55 a/Pl
      // try (59 -> 73): 74 a/Pl
      // try (78 -> 85): 85 a/Pl
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Om.ab J
      // 003: ldc2_w 138244579164026
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 95666052787968
      // 00d: lxor
      // 00e: lstore 4
      // 010: dup2
      // 011: ldc2_w 82723876835051
      // 014: lxor
      // 015: dup2
      // 016: bipush 32
      // 018: lushr
      // 019: l2i
      // 01a: istore 6
      // 01c: dup2
      // 01d: bipush 32
      // 01f: lshl
      // 020: bipush 48
      // 022: lushr
      // 023: l2i
      // 024: istore 7
      // 026: dup2
      // 027: bipush 48
      // 029: lshl
      // 02a: bipush 48
      // 02c: lushr
      // 02d: l2i
      // 02e: istore 8
      // 030: pop2
      // 031: dup2
      // 032: ldc2_w 138436362455295
      // 035: lxor
      // 036: lstore 9
      // 038: dup2
      // 039: ldc2_w 137444435634972
      // 03c: lxor
      // 03d: lstore 11
      // 03f: dup2
      // 040: ldc2_w 45036694501328
      // 043: lxor
      // 044: lstore 13
      // 046: dup2
      // 047: ldc2_w 104035381108823
      // 04a: lxor
      // 04b: lstore 15
      // 04d: dup2
      // 04e: ldc2_w 45728012706454
      // 051: lxor
      // 052: lstore 17
      // 054: pop2
      // 055: ldc2_w -6776538784938845331
      // 058: lload 2
      // 059: invokedynamic t (JJ)Ljava/lang/String; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: aload 0
      // 05f: getfield a/Om.VI La/MW;
      // 062: invokevirtual a/MW.a ()Ljava/lang/Object;
      // 065: checkcast a/CEA
      // 068: astore 20
      // 06a: aload 0
      // 06b: getfield a/Om.V6 La/Po;
      // 06e: astore 21
      // 070: aload 0
      // 071: getfield a/Om.Vi La/a1;
      // 074: astore 22
      // 076: astore 19
      // 078: aload 20
      // 07a: aload 19
      // 07c: ifnonnull 09f
      // 07f: ifnonnull 09d
      // 082: goto 08f
      // 085: ldc2_w -6776785193893042336
      // 088: lload 2
      // 089: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aconst_null
      // 090: goto 0a6
      // 093: ldc2_w -6776785193893042336
      // 096: lload 2
      // 097: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 20
      // 09f: bipush 0
      // 0a0: anewarray 136
      // 0a3: invokevirtual a/CEA.K ([Ljava/lang/Object;)La/PL;
      // 0a6: astore 23
      // 0a8: aload 20
      // 0aa: aload 19
      // 0ac: ifnonnull 0c1
      // 0af: ifnull 101
      // 0b2: goto 0bf
      // 0b5: ldc2_w -6776785193893042336
      // 0b8: lload 2
      // 0b9: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 20
      // 0c1: bipush 0
      // 0c2: anewarray 136
      // 0c5: invokevirtual a/CEA.U ([Ljava/lang/Object;)Z
      // 0c8: ifne 101
      // 0cb: aload 21
      // 0cd: ifnull 101
      // 0d0: goto 0dd
      // 0d3: ldc2_w -6776785193893042336
      // 0d6: lload 2
      // 0d7: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: aload 22
      // 0df: ifnull 101
      // 0e2: goto 0ef
      // 0e5: ldc2_w -6776785193893042336
      // 0e8: lload 2
      // 0e9: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: aload 23
      // 0f1: ifnonnull 10c
      // 0f4: goto 101
      // 0f7: ldc2_w -6776785193893042336
      // 0fa: lload 2
      // 0fb: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: return
      // 102: ldc2_w -6776785193893042336
      // 105: lload 2
      // 106: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: aload 20
      // 10e: fconst_0
      // 10f: fconst_0
      // 110: aload 0
      // 111: invokevirtual a/Om.P ()F
      // 114: aload 20
      // 116: bipush 0
      // 117: anewarray 136
      // 11a: invokevirtual a/CEA.G ([Ljava/lang/Object;)Z
      // 11d: lload 11
      // 11f: dup2_x1
      // 120: pop2
      // 121: bipush 5
      // 122: anewarray 136
      // 125: dup_x1
      // 126: swap
      // 127: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 12a: bipush 4
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x2
      // 12e: dup_x2
      // 12f: pop
      // 130: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 133: bipush 3
      // 134: swap
      // 135: aastore
      // 136: dup_x1
      // 137: swap
      // 138: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 13b: bipush 2
      // 13c: swap
      // 13d: aastore
      // 13e: dup_x1
      // 13f: swap
      // 140: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 143: bipush 1
      // 144: swap
      // 145: aastore
      // 146: dup_x1
      // 147: swap
      // 148: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 14b: bipush 0
      // 14c: swap
      // 14d: aastore
      // 14e: invokevirtual a/CEA.d ([Ljava/lang/Object;)V
      // 151: aload 20
      // 153: bipush 0
      // 154: anewarray 136
      // 157: invokevirtual a/CEA.e ([Ljava/lang/Object;)Ljava/util/List;
      // 15a: astore 24
      // 15c: aload 20
      // 15e: bipush 0
      // 15f: anewarray 136
      // 162: invokevirtual a/CEA.u ([Ljava/lang/Object;)D
      // 165: bipush 1
      // 166: anewarray 136
      // 169: dup_x2
      // 16a: dup_x2
      // 16b: pop
      // 16c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 16f: bipush 0
      // 170: swap
      // 171: aastore
      // 172: invokestatic a/Vc.T ([Ljava/lang/Object;)J
      // 175: lstore 25
      // 177: invokestatic java/lang/System.nanoTime ()J
      // 17a: l2d
      // 17b: ldc2_w 1000000.0
      // 17e: ddiv
      // 17f: lload 25
      // 181: l2d
      // 182: drem
      // 183: lload 25
      // 185: l2d
      // 186: ddiv
      // 187: bipush 1
      // 188: anewarray 136
      // 18b: dup_x2
      // 18c: dup_x2
      // 18d: pop
      // 18e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 191: bipush 0
      // 192: swap
      // 193: aastore
      // 194: invokestatic a/Vc.S ([Ljava/lang/Object;)D
      // 197: dstore 27
      // 199: aload 1
      // 19a: lload 13
      // 19c: aload 21
      // 19e: aload 24
      // 1a0: aload 23
      // 1a2: bipush 5
      // 1a3: anewarray 136
      // 1a6: dup_x1
      // 1a7: swap
      // 1a8: bipush 4
      // 1a9: swap
      // 1aa: aastore
      // 1ab: dup_x1
      // 1ac: swap
      // 1ad: bipush 3
      // 1ae: swap
      // 1af: aastore
      // 1b0: dup_x1
      // 1b1: swap
      // 1b2: bipush 2
      // 1b3: swap
      // 1b4: aastore
      // 1b5: dup_x2
      // 1b6: dup_x2
      // 1b7: pop
      // 1b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bb: bipush 1
      // 1bc: swap
      // 1bd: aastore
      // 1be: dup_x1
      // 1bf: swap
      // 1c0: bipush 0
      // 1c1: swap
      // 1c2: aastore
      // 1c3: invokestatic a/Om.n ([Ljava/lang/Object;)V
      // 1c6: aload 1
      // 1c7: lload 9
      // 1c9: aload 21
      // 1cb: aload 24
      // 1cd: bipush 4
      // 1ce: anewarray 136
      // 1d1: dup_x1
      // 1d2: swap
      // 1d3: bipush 3
      // 1d4: swap
      // 1d5: aastore
      // 1d6: dup_x1
      // 1d7: swap
      // 1d8: bipush 2
      // 1d9: swap
      // 1da: aastore
      // 1db: dup_x2
      // 1dc: dup_x2
      // 1dd: pop
      // 1de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e1: bipush 1
      // 1e2: swap
      // 1e3: aastore
      // 1e4: dup_x1
      // 1e5: swap
      // 1e6: bipush 0
      // 1e7: swap
      // 1e8: aastore
      // 1e9: invokestatic a/Om.V ([Ljava/lang/Object;)V
      // 1ec: aload 24
      // 1ee: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1f3: astore 29
      // 1f5: aload 29
      // 1f7: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1fc: ifeq 337
      // 1ff: aload 29
      // 201: aload 19
      // 203: ifnonnull 33e
      // 206: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 20b: checkcast a/wy
      // 20e: astore 30
      // 210: aload 30
      // 212: aload 20
      // 214: bipush 0
      // 215: anewarray 136
      // 218: invokevirtual a/CEA.Y ([Ljava/lang/Object;)La/pD;
      // 21b: dload 27
      // 21d: aload 30
      // 21f: getfield a/wy.o F
      // 222: aload 23
      // 224: invokevirtual a/PL.W3 ()F
      // 227: fconst_2
      // 228: fdiv
      // 229: fadd
      // 22a: bipush 3
      // 22b: anewarray 136
      // 22e: dup_x1
      // 22f: swap
      // 230: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 233: bipush 2
      // 234: swap
      // 235: aastore
      // 236: dup_x2
      // 237: dup_x2
      // 238: pop
      // 239: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 23c: bipush 1
      // 23d: swap
      // 23e: aastore
      // 23f: dup_x1
      // 240: swap
      // 241: bipush 0
      // 242: swap
      // 243: aastore
      // 244: invokestatic a/Vc.h ([Ljava/lang/Object;)La/od;
      // 247: aload 30
      // 249: getfield a/wy.K F
      // 24c: lload 4
      // 24e: dup2_x1
      // 24f: pop2
      // 250: bipush 3
      // 251: anewarray 136
      // 254: dup_x1
      // 255: swap
      // 256: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 259: bipush 2
      // 25a: swap
      // 25b: aastore
      // 25c: dup_x2
      // 25d: dup_x2
      // 25e: pop
      // 25f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 262: bipush 1
      // 263: swap
      // 264: aastore
      // 265: dup_x1
      // 266: swap
      // 267: bipush 0
      // 268: swap
      // 269: aastore
      // 26a: invokevirtual a/wy.c ([Ljava/lang/Object;)V
      // 26d: aload 1
      // 26e: aload 30
      // 270: getfield a/wy.n F
      // 273: aload 30
      // 275: getfield a/wy.W F
      // 278: aload 30
      // 27a: getfield a/wy.U La/CJC;
      // 27d: bipush 0
      // 27e: anewarray 136
      // 281: invokevirtual a/CJC.x ([Ljava/lang/Object;)F
      // 284: aload 23
      // 286: invokevirtual a/PL.Ww ()F
      // 289: fconst_0
      // 28a: aload 23
      // 28c: aload 19
      // 28e: ifnonnull 2fb
      // 291: invokevirtual a/PL.WI ()F
      // 294: aload 21
      // 296: aload 30
      // 298: getfield a/wy.A La/od;
      // 29b: invokestatic a/Km.s (La/od;)La/Wi;
      // 29e: invokevirtual a/Po.q (La/pD;)La/Is;
      // 2a1: invokeinterface a/KN.K (FFFFFFLa/Is;)V 8
      // 2a6: aload 30
      // 2a8: getfield a/wy.i La/CJC;
      // 2ab: bipush 0
      // 2ac: anewarray 136
      // 2af: invokevirtual a/CJC.x ([Ljava/lang/Object;)F
      // 2b2: fconst_0
      // 2b3: fcmpl
      // 2b4: ifle 332
      // 2b7: goto 2c4
      // 2ba: ldc2_w -6776785193893042336
      // 2bd: lload 2
      // 2be: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: athrow
      // 2c4: aload 1
      // 2c5: aload 20
      // 2c7: aload 30
      // 2c9: bipush 1
      // 2ca: anewarray 136
      // 2cd: dup_x1
      // 2ce: swap
      // 2cf: bipush 0
      // 2d0: swap
      // 2d1: aastore
      // 2d2: invokevirtual a/CEA.L ([Ljava/lang/Object;)F
      // 2d5: aload 30
      // 2d7: getfield a/wy.W F
      // 2da: aload 30
      // 2dc: getfield a/wy.i La/CJC;
      // 2df: bipush 0
      // 2e0: anewarray 136
      // 2e3: invokevirtual a/CJC.x ([Ljava/lang/Object;)F
      // 2e6: aload 23
      // 2e8: invokevirtual a/PL.Ww ()F
      // 2eb: fconst_0
      // 2ec: aload 23
      // 2ee: goto 2fb
      // 2f1: ldc2_w -6776785193893042336
      // 2f4: lload 2
      // 2f5: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: athrow
      // 2fb: invokevirtual a/PL.WI ()F
      // 2fe: aload 21
      // 300: lload 17
      // 302: getstatic a/CEA.g La/od;
      // 305: aload 30
      // 307: getfield a/wy.K F
      // 30a: bipush 3
      // 30b: anewarray 136
      // 30e: dup_x1
      // 30f: swap
      // 310: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 313: bipush 2
      // 314: swap
      // 315: aastore
      // 316: dup_x1
      // 317: swap
      // 318: bipush 1
      // 319: swap
      // 31a: aastore
      // 31b: dup_x2
      // 31c: dup_x2
      // 31d: pop
      // 31e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 321: bipush 0
      // 322: swap
      // 323: aastore
      // 324: invokestatic a/CEA.s ([Ljava/lang/Object;)La/od;
      // 327: invokestatic a/Km.s (La/od;)La/Wi;
      // 32a: invokevirtual a/Po.q (La/pD;)La/Is;
      // 32d: invokeinterface a/KN.K (FFFFFFLa/Is;)V 8
      // 332: aload 19
      // 334: ifnull 1f5
      // 337: aload 24
      // 339: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 33e: astore 29
      // 340: aload 29
      // 342: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 347: ifeq 4dd
      // 34a: aload 29
      // 34c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 351: checkcast a/wy
      // 354: astore 30
      // 356: aload 19
      // 358: aload 0
      // 359: getfield a/Om.VX Ljava/util/Map;
      // 35c: aload 30
      // 35e: iload 6
      // 360: iload 7
      // 362: i2s
      // 363: iload 8
      // 365: i2c
      // 366: invokedynamic apply (ISC)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, a/Om.lambda$paint$0 (ISCLa/wy;)La/v0;, (La/wy;)La/v0; ]
      // 36b: invokeinterface java/util/Map.computeIfAbsent (Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object; 3
      // 370: checkcast a/v0
      // 373: astore 31
      // 375: aload 31
      // 377: lload 15
      // 379: aload 30
      // 37b: aload 22
      // 37d: bipush 3
      // 37e: anewarray 136
      // 381: dup_x1
      // 382: swap
      // 383: bipush 2
      // 384: swap
      // 385: aastore
      // 386: dup_x1
      // 387: swap
      // 388: bipush 1
      // 389: swap
      // 38a: aastore
      // 38b: dup_x2
      // 38c: dup_x2
      // 38d: pop
      // 38e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 391: bipush 0
      // 392: swap
      // 393: aastore
      // 394: invokevirtual a/v0.m ([Ljava/lang/Object;)V
      // 397: aload 31
      // 399: getfield a/v0.L La/gP;
      // 39c: invokevirtual a/gP.B ()F
      // 39f: aload 23
      // 3a1: invokevirtual a/PL.Ww ()F
      // 3a4: fsub
      // 3a5: fstore 32
      // 3a7: ifnonnull 4ee
      // 3aa: aload 1
      // 3ab: aload 21
      // 3ad: aload 31
      // 3af: getfield a/v0.L La/gP;
      // 3b2: aload 30
      // 3b4: getfield a/wy.n F
      // 3b7: aload 30
      // 3b9: getfield a/wy.W F
      // 3bc: fload 32
      // 3be: aload 19
      // 3c0: ifnonnull 457
      // 3c3: goto 3d0
      // 3c6: ldc2_w -6776785193893042336
      // 3c9: lload 2
      // 3ca: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cf: athrow
      // 3d0: fsub
      // 3d1: aload 30
      // 3d3: getfield a/wy.e La/od;
      // 3d6: aload 30
      // 3d8: getfield a/wy.u La/od;
      // 3db: bipush 7
      // 3dd: anewarray 136
      // 3e0: dup_x1
      // 3e1: swap
      // 3e2: bipush 6
      // 3e4: swap
      // 3e5: aastore
      // 3e6: dup_x1
      // 3e7: swap
      // 3e8: bipush 5
      // 3e9: swap
      // 3ea: aastore
      // 3eb: dup_x1
      // 3ec: swap
      // 3ed: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3f0: bipush 4
      // 3f1: swap
      // 3f2: aastore
      // 3f3: dup_x1
      // 3f4: swap
      // 3f5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3f8: bipush 3
      // 3f9: swap
      // 3fa: aastore
      // 3fb: dup_x1
      // 3fc: swap
      // 3fd: bipush 2
      // 3fe: swap
      // 3ff: aastore
      // 400: dup_x1
      // 401: swap
      // 402: bipush 1
      // 403: swap
      // 404: aastore
      // 405: dup_x1
      // 406: swap
      // 407: bipush 0
      // 408: swap
      // 409: aastore
      // 40a: invokestatic a/Om.s ([Ljava/lang/Object;)V
      // 40d: aload 30
      // 40f: getfield a/wy.i La/CJC;
      // 412: bipush 0
      // 413: anewarray 136
      // 416: invokevirtual a/CJC.x ([Ljava/lang/Object;)F
      // 419: fconst_0
      // 41a: fcmpl
      // 41b: ifle 4d8
      // 41e: goto 42b
      // 421: ldc2_w -6776785193893042336
      // 424: lload 2
      // 425: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42a: athrow
      // 42b: aload 1
      // 42c: aload 21
      // 42e: aload 31
      // 430: getfield a/v0.B La/gP;
      // 433: aload 20
      // 435: aload 30
      // 437: bipush 1
      // 438: anewarray 136
      // 43b: dup_x1
      // 43c: swap
      // 43d: bipush 0
      // 43e: swap
      // 43f: aastore
      // 440: invokevirtual a/CEA.L ([Ljava/lang/Object;)F
      // 443: aload 30
      // 445: getfield a/wy.W F
      // 448: fload 32
      // 44a: goto 457
      // 44d: ldc2_w -6776785193893042336
      // 450: lload 2
      // 451: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 456: athrow
      // 457: fsub
      // 458: lload 17
      // 45a: getstatic a/CEA.G La/od;
      // 45d: aload 30
      // 45f: getfield a/wy.K F
      // 462: bipush 3
      // 463: anewarray 136
      // 466: dup_x1
      // 467: swap
      // 468: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 46b: bipush 2
      // 46c: swap
      // 46d: aastore
      // 46e: dup_x1
      // 46f: swap
      // 470: bipush 1
      // 471: swap
      // 472: aastore
      // 473: dup_x2
      // 474: dup_x2
      // 475: pop
      // 476: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 479: bipush 0
      // 47a: swap
      // 47b: aastore
      // 47c: invokestatic a/CEA.s ([Ljava/lang/Object;)La/od;
      // 47f: lload 17
      // 481: getstatic a/CEA.L La/od;
      // 484: aload 30
      // 486: getfield a/wy.K F
      // 489: bipush 3
      // 48a: anewarray 136
      // 48d: dup_x1
      // 48e: swap
      // 48f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 492: bipush 2
      // 493: swap
      // 494: aastore
      // 495: dup_x1
      // 496: swap
      // 497: bipush 1
      // 498: swap
      // 499: aastore
      // 49a: dup_x2
      // 49b: dup_x2
      // 49c: pop
      // 49d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a0: bipush 0
      // 4a1: swap
      // 4a2: aastore
      // 4a3: invokestatic a/CEA.s ([Ljava/lang/Object;)La/od;
      // 4a6: bipush 7
      // 4a8: anewarray 136
      // 4ab: dup_x1
      // 4ac: swap
      // 4ad: bipush 6
      // 4af: swap
      // 4b0: aastore
      // 4b1: dup_x1
      // 4b2: swap
      // 4b3: bipush 5
      // 4b4: swap
      // 4b5: aastore
      // 4b6: dup_x1
      // 4b7: swap
      // 4b8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4bb: bipush 4
      // 4bc: swap
      // 4bd: aastore
      // 4be: dup_x1
      // 4bf: swap
      // 4c0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4c3: bipush 3
      // 4c4: swap
      // 4c5: aastore
      // 4c6: dup_x1
      // 4c7: swap
      // 4c8: bipush 2
      // 4c9: swap
      // 4ca: aastore
      // 4cb: dup_x1
      // 4cc: swap
      // 4cd: bipush 1
      // 4ce: swap
      // 4cf: aastore
      // 4d0: dup_x1
      // 4d1: swap
      // 4d2: bipush 0
      // 4d3: swap
      // 4d4: aastore
      // 4d5: invokestatic a/Om.s ([Ljava/lang/Object;)V
      // 4d8: aload 19
      // 4da: ifnull 340
      // 4dd: aload 0
      // 4de: getfield a/Om.VX Ljava/util/Map;
      // 4e1: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
      // 4e6: aload 24
      // 4e8: invokeinterface java/util/Set.retainAll (Ljava/util/Collection;)Z 2
      // 4ed: pop
      // 4ee: return
      // try (68 -> 72): 73 a/Pl
      // try (71 -> 79): 79 a/Pl
      // try (88 -> 92): 93 a/Pl
      // try (98 -> 104): 105 a/Pl
      // try (102 -> 111): 112 a/Pl
      // try (109 -> 118): 119 a/Pl
      // try (116 -> 124): 124 a/Pl
      // try (291 -> 382): 383 a/Pl
      // try (367 -> 409): 410 a/Pl
      // try (500 -> 512): 513 a/Pl
      // try (501 -> 570): 571 a/Pl
      // try (517 -> 592): 593 a/Pl
   }

   private static void n(Object[] var0) {
      long var1 = (Long)var0[1];
      PL var5 = (PL)var0[4];
      var1 = ab ^ var1;
      long var7 = var1 ^ 16075534535625L;
      float var10 = var5.WM();
      String var10000 = b<"t">(624807279109255730L, var1);
      float var11 = var5.WC() + var10;
      String var9 = var10000;

      for (wy var13 : (List)var0[3]) {
         Po var10001 = (Po)var0[2];
         Object[] var10006 = new Object[]{null, VW, var13.K};
         var10006[0] = var7;
         Is var14 = var10001.q(Km.s(CEA.s(var10006)));
         ((KN)var0[0])
            .K(
               var13.y - var10,
               var13.o - var13.r - var10 + var5.W9(),
               var13.f + 2.0F * var10,
               var13.x + var13.r + var13.H + 2.0F * var10,
               var11,
               var5.WH(),
               var14
            );
         if (var9 != null) {
            break;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static void V(Object[] var0) {
      long var1 = (Long)var0[1];
      List var4 = (List)var0[3];
      KN var5 = (KN)var0[0];
      var1 = ab ^ var1;
      String var10000 = b<"t">(4000489448113081629L, var1);
      Iterator var7 = var4.iterator();
      String var6 = var10000;

      while (true) {
         if (var7.hasNext()) {
            wy var8 = (wy)var7.next();
            var5.l(CJr.Z, var8.y, var8.o - var8.r, var8.f, var8.x + var8.r + var8.H, E(new Object[]{var8.n(new Object[0])}));
            if (var6 == null) {
               continue;
            }
         }

         do {
            Wf var19 = _P.y();
            if (1L <= var1) {
               pD var16 = var19.u();
               od var18 = C0b.S(var16);
               Is var9 = ((Po)var0[2]).q(Km.s(var18.m(255.0)));
               var5.h(Math.clamp((float)var18.iW(), 0.0F, 1.0F));

               label45:
               for (wy var11 : var4) {
                  if (var1 < 1L) {
                     try {
                        if (var6 == null) {
                           continue;
                        }
                     } catch (Pl var14) {
                        throw b<"t">(var14, 4000454107227386128L, var1);
                     }

                     if (var1 >= 1L) {
                        break;
                     }
                  }

                  do {
                     try {
                        if (var6 != null) {
                           return;
                        }

                        var5.R(var11.y, var11.o - var11.r, var11.f, var11.x + var11.r + var11.H, E(new Object[]{var11.n(new Object[0])}), var9);
                     } catch (Pl var13) {
                        throw b<"t">(var13, 4000454107227386128L, var1);
                     }

                     try {
                        if (var6 == null) {
                           continue label45;
                        }
                     } catch (Pl var12) {
                        throw b<"t">(var12, 4000454107227386128L, var1);
                     }
                  } while (var1 < 1L);
                  break;
               }

               var5.p();
               return;
            }

            wy var17 = (wy)var19;
            var5.l(CJr.Z, var17.y, var17.o - var17.r, var17.f, var17.x + var17.r + var17.H, E(new Object[]{var17.n(new Object[0])}));
         } while (var6 != null);
      }
   }

   private static void s(Object[] var0) {
      float var6 = (Float)var0[3];
      KN var2 = (KN)var0[0];
      Po var3 = (Po)var0[1];
      gP var5 = (gP)var0[2];
      float var1 = (Float)var0[4];
      var2.T(var5, var6 + 1.0F, var1 + 1.0F, var3.q(Km.s((od)var0[6])));
      var2.T(var5, var6, var1, var3.q(Km.s((od)var0[5])));
   }

   private static G4 E(Object[] var0) {
      N8 var1 = (N8)var0[0];
      return new G4(var1.BH(), var1.Bp(), var1.BP(), var1.BR());
   }

   private void X(Object[] param1) {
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
      // 0c: getstatic a/Om.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -3647949733775312954
      // 15: lload 2
      // 16: invokedynamic t (JJ)Ljava/lang/String; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: invokevirtual a/Om.q ()La/f;
      // 1f: astore 5
      // 21: astore 4
      // 23: aload 5
      // 25: aload 4
      // 27: ifnonnull 3c
      // 2a: ifnull 98
      // 2d: goto 3a
      // 30: ldc2_w -3648195872238892085
      // 33: lload 2
      // 34: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 5
      // 3c: aload 4
      // 3e: ifnonnull 77
      // 41: invokevirtual a/f.E ()Z
      // 44: ifne 98
      // 47: goto 54
      // 4a: ldc2_w -3648195872238892085
      // 4d: lload 2
      // 4e: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 0
      // 55: aload 4
      // 57: ifnonnull 8a
      // 5a: goto 67
      // 5d: ldc2_w -3648195872238892085
      // 60: lload 2
      // 61: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: getfield a/Om.VP La/f;
      // 6a: goto 77
      // 6d: ldc2_w -3648195872238892085
      // 70: lload 2
      // 71: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: aload 5
      // 79: if_acmpeq 98
      // 7c: aload 0
      // 7d: goto 8a
      // 80: ldc2_w -3648195872238892085
      // 83: lload 2
      // 84: invokedynamic t (Ljava/lang/Object;JJ)La/Pl; bsm=a/Om.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: aload 5
      // 8c: putfield a/Om.VP La/f;
      // 8f: aload 5
      // 91: aload 0
      // 92: getfield a/Om.Ve La/VL;
      // 95: invokevirtual a/f.F (La/Vb;)V
      // 98: return
      // try (19 -> 23): 24 a/Pl
      // try (29 -> 33): 34 a/Pl
      // try (31 -> 41): 42 a/Pl
      // try (38 -> 47): 48 a/Pl
      // try (52 -> 55): 56 a/Pl
   }

   static {
      c();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (db[var4] != null) {
         return var4;
      }

      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 6;
         case 1 -> 63;
         case 2 -> 39;
         case 3 -> 38;
         case 4 -> 35;
         case 5 -> 12;
         case 6 -> 11;
         case 7 -> 37;
         case 8 -> 2;
         case 9 -> 44;
         case 10 -> 14;
         case 11 -> 45;
         case 12 -> 49;
         case 13 -> 59;
         case 14 -> 42;
         case 15 -> 41;
         case 16 -> 1;
         case 17 -> 31;
         case 18 -> 13;
         case 19 -> 32;
         case 20 -> 40;
         case 21 -> 43;
         case 22 -> 10;
         case 23 -> 30;
         case 24 -> 46;
         case 25 -> 7;
         case 26 -> 57;
         case 27 -> 27;
         case 28 -> 53;
         case 29 -> 36;
         case 30 -> 61;
         case 31 -> 15;
         case 32 -> 23;
         case 33 -> 62;
         case 34 -> 52;
         case 35 -> 48;
         case 36 -> 19;
         case 37 -> 3;
         case 38 -> 16;
         case 39 -> 28;
         case 40 -> 58;
         case 41 -> 25;
         case 42 -> 4;
         case 43 -> 47;
         case 44 -> 26;
         case 45 -> 17;
         case 46 -> 51;
         case 47 -> 18;
         case 48 -> 20;
         case 49 -> 9;
         case 50 -> 21;
         case 51 -> 8;
         case 52 -> 34;
         case 53 -> 33;
         case 54 -> 5;
         case 55 -> 0;
         case 56 -> 55;
         case 57 -> 29;
         case 58 -> 50;
         case 59 -> 56;
         case 60 -> 60;
         case 61 -> 24;
         case 62 -> 22;
         default -> 54;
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

      db[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      bb[0] = "zq\u001b\f";
      bb[1] = "+~np";
      bb[2] = "\t\fvf";
      bb[3] = "s\u00113\u000bZMx\u001e\"D'Uk\u0019+\r";
      bb[4] = "e);P,Fn&*\u001fMHe-.E";
      bb[5] = ")z\u0018CQGxo\u00121\by<{\u0015L\u0019\u00138;I1\u0019\u0007xxQ[\u001dG$\u0005";
      bb[6] = "@\u0017/t\nd\u001d\u0002>.zpyW'#K{\u001d\u0013:w\b\u001d";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = bb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(db[var4], false, Om.class.getClassLoader());
            bb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            bb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  bb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(345036985652820L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = bb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = db[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            bb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(345036985652820L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  bb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(345036985652820L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 239 && var8 != 'd' && var8 != 253 && var8 != 241) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 't') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)bb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'd') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/Om" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
