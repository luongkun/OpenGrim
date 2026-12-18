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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

public class CPU {
   static final float h = 250.0F;
   static final float S = 160.0F;
   private static final CFO u;
   private static final float W = 110.0F;
   private static final float L = 14.0F;
   private static final int R;
   private static final float o = 20.0F;
   private static final float n = 2.0F;
   private static final float r = 0.01F;
   private final sA V;
   private final Le B;
   private final sQ[] g;
   private @Nullable sh e;
   private boolean D;
   private boolean H;
   private boolean Y;
   private int w;
   private static final long a = odd.RF(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] i = new String[7];

   CPU(long param1, ZE param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Could not find destination nodes for stat id {Do}:16 from source 13_tail
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.setEdges(FlattenStatementsHelper.java:563)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.buildDirectGraph(FlattenStatementsHelper.java:50)
      //   at org.jetbrains.java.decompiler.modules.decompiler.sforms.SFormsConstructor.splitVariables(SFormsConstructor.java:74)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:54)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:43)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:317)
      //
      // Bytecode:
      // 00: getstatic a/CPU.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: ldc2_w -7357396727309034449
      // 09: lload 1
      // 0a: invokedynamic D (JJ)[La/AY; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f: aload 0
      // 10: invokespecial java/lang/Object.<init> ()V
      // 13: astore 4
      // 15: aload 0
      // 16: sipush 25482
      // 19: ldc2_w 8370840462255706516
      // 1c: lload 1
      // 1d: lxor
      // 1e: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: anewarray 75
      // 26: putfield a/CPU.g [La/sQ;
      // 29: aload 0
      // 2a: new a/sA
      // 2d: dup
      // 2e: aload 3
      // 2f: invokespecial a/sA.<init> (La/ZE;)V
      // 32: putfield a/CPU.V La/sA;
      // 35: aload 0
      // 36: aload 3
      // 37: fconst_0
      // 38: invokevirtual a/ZE.s (F)La/Le;
      // 3b: putfield a/CPU.B La/Le;
      // 3e: bipush 0
      // 3f: istore 5
      // 41: iload 5
      // 43: aload 0
      // 44: getfield a/CPU.g [La/sQ;
      // 47: arraylength
      // 48: if_icmpge 61
      // 4b: aload 0
      // 4c: getfield a/CPU.g [La/sQ;
      // 4f: iload 5
      // 51: new a/sQ
      // 54: dup
      // 55: invokespecial a/sQ.<init> ()V
      // 58: aastore
      // 59: aload 4
      // 5b: iinc 5 1
      // 5e: ifnonnull 41
      // 61: lload 1
      // 62: lconst_1
      // 63: lcmp
      // 64: iflt 59
      // 67: return
   }

   boolean d(Object[] param1) {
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
      // 004: checkcast a/sh
      // 007: astore 2
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 1
      // 014: aaload
      // 015: checkcast a/Kb
      // 018: astore 5
      // 01a: pop
      // 01b: getstatic a/CPU.a J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: ldc2_w 3028992564370943939
      // 024: lload 3
      // 025: invokedynamic D (JJ)[La/AY; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: astore 6
      // 02c: aload 2
      // 02d: aload 0
      // 02e: getfield a/CPU.e La/sh;
      // 031: invokevirtual a/sh.equals (Ljava/lang/Object;)Z
      // 034: aload 6
      // 036: ifnull 04a
      // 039: ifne 04d
      // 03c: goto 049
      // 03f: ldc2_w 3029169336841100485
      // 042: lload 3
      // 043: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: bipush 1
      // 04a: goto 04e
      // 04d: bipush 0
      // 04e: istore 7
      // 050: lload 3
      // 051: lconst_1
      // 052: lcmp
      // 053: ifle 05b
      // 056: aload 6
      // 058: ifnull 0c3
      // 05b: iload 7
      // 05d: ifeq 0cb
      // 060: goto 06d
      // 063: ldc2_w 3029169336841100485
      // 066: lload 3
      // 067: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: aload 0
      // 06e: aload 2
      // 06f: putfield a/CPU.e La/sh;
      // 072: aload 0
      // 073: sipush 26468
      // 076: ldc2_w 8978163333013300885
      // 079: lload 3
      // 07a: lxor
      // 07b: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: putfield a/CPU.D Z
      // 083: aload 0
      // 084: sipush 26468
      // 087: ldc2_w 8978163333013300885
      // 08a: lload 3
      // 08b: lxor
      // 08c: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: putfield a/CPU.H Z
      // 094: aload 0
      // 095: sipush 26468
      // 098: ldc2_w 8978163333013300885
      // 09b: lload 3
      // 09c: lxor
      // 09d: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: putfield a/CPU.w I
      // 0a5: aload 0
      // 0a6: sipush 26468
      // 0a9: ldc2_w 8978163333013300885
      // 0ac: lload 3
      // 0ad: lxor
      // 0ae: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: putfield a/CPU.Y Z
      // 0b6: goto 0c3
      // 0b9: ldc2_w 3029169336841100485
      // 0bc: lload 3
      // 0bd: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 0
      // 0c4: getfield a/CPU.B La/Le;
      // 0c7: fconst_0
      // 0c8: invokevirtual a/Le.I (F)V
      // 0cb: aload 5
      // 0cd: invokevirtual a/Kb.Y ()Ljava/util/List;
      // 0d0: astore 8
      // 0d2: aload 0
      // 0d3: lload 3
      // 0d4: lconst_1
      // 0d5: lcmp
      // 0d6: ifle 16c
      // 0d9: aload 6
      // 0db: ifnull 16c
      // 0de: getfield a/CPU.H Z
      // 0e1: ifeq 16b
      // 0e4: goto 0f1
      // 0e7: ldc2_w 3029169336841100485
      // 0ea: lload 3
      // 0eb: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aload 5
      // 0f3: invokevirtual a/Kb.u ()Z
      // 0f6: ifne 16b
      // 0f9: goto 106
      // 0fc: ldc2_w 3029169336841100485
      // 0ff: lload 3
      // 100: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 0
      // 107: aload 8
      // 109: invokeinterface java/util/List.isEmpty ()Z 1
      // 10e: aload 6
      // 110: ifnull 131
      // 113: goto 120
      // 116: ldc2_w 3029169336841100485
      // 119: lload 3
      // 11a: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: ifne 134
      // 123: goto 130
      // 126: ldc2_w 3029169336841100485
      // 129: lload 3
      // 12a: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: bipush 1
      // 131: goto 135
      // 134: bipush 0
      // 135: putfield a/CPU.D Z
      // 138: aload 0
      // 139: sipush 26468
      // 13c: ldc2_w 8978163333013300885
      // 13f: lload 3
      // 140: lxor
      // 141: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: putfield a/CPU.H Z
      // 149: aload 0
      // 14a: sipush 26468
      // 14d: ldc2_w 8978163333013300885
      // 150: lload 3
      // 151: lxor
      // 152: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: putfield a/CPU.w I
      // 15a: aload 0
      // 15b: sipush 26468
      // 15e: ldc2_w 8978163333013300885
      // 161: lload 3
      // 162: lxor
      // 163: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: putfield a/CPU.Y Z
      // 16b: aload 0
      // 16c: getfield a/CPU.B La/Le;
      // 16f: aload 0
      // 170: getfield a/CPU.D Z
      // 173: lload 3
      // 174: lconst_0
      // 175: lcmp
      // 176: ifle 1a2
      // 179: aload 6
      // 17b: ifnull 1a2
      // 17e: ifeq 1b3
      // 181: goto 18e
      // 184: ldc2_w 3029169336841100485
      // 187: lload 3
      // 188: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: aload 8
      // 190: invokeinterface java/util/List.isEmpty ()Z 1
      // 195: goto 1a2
      // 198: ldc2_w 3029169336841100485
      // 19b: lload 3
      // 19c: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: ifne 1b3
      // 1a5: fconst_1
      // 1a6: goto 1b4
      // 1a9: ldc2_w 3029169336841100485
      // 1ac: lload 3
      // 1ad: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: athrow
      // 1b3: fconst_0
      // 1b4: getstatic a/CPU.u La/CFO;
      // 1b7: invokevirtual a/Le.s (FLa/t;)V
      // 1ba: iload 7
      // 1bc: ireturn
      // try (26 -> 33): 34 a/Pl
      // try (46 -> 50): 51 a/Pl
      // try (48 -> 86): 87 a/Pl
      // try (98 -> 107): 108 a/Pl
      // try (105 -> 115): 116 a/Pl
      // try (112 -> 125): 126 a/Pl
      // try (120 -> 131): 132 a/Pl
      // try (162 -> 172): 173 a/Pl
      // try (171 -> 179): 180 a/Pl
      // try (184 -> 187): 187 a/Pl
   }

   boolean E(Object[] param1) {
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
      // 0c: getstatic a/CPU.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -6151860585825849494
      // 15: lload 2
      // 16: invokedynamic D (JJ)[La/AY; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: getfield a/CPU.D Z
      // 21: aload 4
      // 23: ifnull 63
      // 26: ifne 62
      // 29: goto 36
      // 2c: ldc2_w -6151685496984183700
      // 2f: lload 2
      // 30: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 0
      // 37: getfield a/CPU.B La/Le;
      // 3a: invokevirtual a/Le.D ()F
      // 3d: ldc 0.01
      // 3f: fcmpl
      // 40: aload 4
      // 42: ifnull 63
      // 45: goto 52
      // 48: ldc2_w -6151685496984183700
      // 4b: lload 2
      // 4c: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: ifle 66
      // 55: goto 62
      // 58: ldc2_w -6151685496984183700
      // 5b: lload 2
      // 5c: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: bipush 1
      // 63: goto 67
      // 66: bipush 0
      // 67: ireturn
      // try (16 -> 21): 22 a/Pl
      // try (20 -> 33): 34 a/Pl
      // try (26 -> 39): 40 a/Pl
   }

   boolean F(Object[] var1) {
      return this.H;
   }

   void M(Object[] param1) {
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
      // 004: checkcast a/Kb
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic a/CPU.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: ldc2_w -5110449758064886562
      // 01d: lload 2
      // 01e: invokedynamic D (JJ)[La/AY; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: astore 5
      // 025: aload 0
      // 026: aload 5
      // 028: ifnull 095
      // 02b: getfield a/CPU.D Z
      // 02e: ifeq 06b
      // 031: goto 03e
      // 034: ldc2_w -5110203750991671336
      // 037: lload 2
      // 038: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: aload 0
      // 03f: sipush 26468
      // 042: ldc2_w 8978201073250432392
      // 045: lload 2
      // 046: lxor
      // 047: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: putfield a/CPU.D Z
      // 04f: aload 0
      // 050: sipush 26468
      // 053: ldc2_w 8978201073250432392
      // 056: lload 2
      // 057: lxor
      // 058: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: putfield a/CPU.H Z
      // 060: return
      // 061: ldc2_w -5110203750991671336
      // 064: lload 2
      // 065: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: aload 0
      // 06c: lload 2
      // 06d: lconst_0
      // 06e: lcmp
      // 06f: iflt 088
      // 072: sipush 26468
      // 075: ldc2_w 8978201073250432392
      // 078: lload 2
      // 079: lxor
      // 07a: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: putfield a/CPU.w I
      // 082: aload 5
      // 084: ifnull 10a
      // 087: aload 0
      // 088: goto 095
      // 08b: ldc2_w -5110203750991671336
      // 08e: lload 2
      // 08f: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: sipush 26468
      // 098: ldc2_w 8978201073250432392
      // 09b: lload 2
      // 09c: lload 2
      // 09d: lconst_0
      // 09e: lcmp
      // 09f: iflt 0f4
      // 0a2: lxor
      // 0a3: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: putfield a/CPU.Y Z
      // 0ab: aload 4
      // 0ad: invokevirtual a/Kb.Y ()Ljava/util/List;
      // 0b0: invokeinterface java/util/List.isEmpty ()Z 1
      // 0b5: ifne 0ec
      // 0b8: aload 0
      // 0b9: sipush 8480
      // 0bc: ldc2_w 6700936042736235456
      // 0bf: lload 2
      // 0c0: lxor
      // 0c1: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: putfield a/CPU.D Z
      // 0c9: aload 5
      // 0cb: aload 0
      // 0cc: sipush 26468
      // 0cf: ldc2_w 8978201073250432392
      // 0d2: lload 2
      // 0d3: lxor
      // 0d4: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: putfield a/CPU.H Z
      // 0dc: ifnonnull 10f
      // 0df: goto 0ec
      // 0e2: ldc2_w -5110203750991671336
      // 0e5: lload 2
      // 0e6: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 0
      // 0ed: sipush 8480
      // 0f0: ldc2_w 6700936042736235456
      // 0f3: lload 2
      // 0f4: lxor
      // 0f5: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: putfield a/CPU.H Z
      // 0fd: goto 10a
      // 100: ldc2_w -5110203750991671336
      // 103: lload 2
      // 104: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: aload 4
      // 10c: invokevirtual a/Kb.e ()V
      // 10f: return
      // try (21 -> 26): 27 a/Pl
      // try (24 -> 46): 46 a/Pl
      // try (50 -> 64): 65 a/Pl
      // try (69 -> 99): 100 a/Pl
      // try (83 -> 111): 112 a/Pl
   }

   boolean X(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Float
      // 11: invokevirtual java/lang/Float.floatValue ()F
      // 14: fstore 5
      // 16: pop
      // 17: getstatic a/CPU.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: aload 1
      // 1e: bipush 0
      // 1f: aaload
      // 20: checkcast a/Kb
      // 23: invokevirtual a/Kb.Y ()Ljava/util/List;
      // 26: astore 7
      // 28: ldc2_w -1262970975140582477
      // 2b: lload 2
      // 2c: invokedynamic D (JJ)[La/AY; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: bipush 0
      // 32: aload 7
      // 34: invokeinterface java/util/List.size ()I 1
      // 39: sipush 17746
      // 3c: ldc2_w 1264558387884556498
      // 3f: lload 2
      // 40: lxor
      // 41: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: isub
      // 47: invokestatic java/lang/Math.max (II)I
      // 4a: istore 8
      // 4c: astore 6
      // 4e: aload 0
      // 4f: getfield a/CPU.D Z
      // 52: aload 6
      // 54: ifnull db
      // 57: ifeq da
      // 5a: goto 67
      // 5d: ldc2_w -1262723885466937163
      // 60: lload 2
      // 61: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 7
      // 69: invokeinterface java/util/List.isEmpty ()Z 1
      // 6e: aload 6
      // 70: ifnull db
      // 73: goto 80
      // 76: ldc2_w -1262723885466937163
      // 79: lload 2
      // 7a: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: ifne da
      // 83: goto 90
      // 86: ldc2_w -1262723885466937163
      // 89: lload 2
      // 8a: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: fload 5
      // 92: fconst_0
      // 93: fcmpl
      // 94: aload 6
      // 96: ifnull db
      // 99: goto a6
      // 9c: ldc2_w -1262723885466937163
      // 9f: lload 2
      // a0: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: ifeq da
      // a9: goto b6
      // ac: ldc2_w -1262723885466937163
      // af: lload 2
      // b0: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: iload 8
      // b8: aload 6
      // ba: ifnull f3
      // bd: goto ca
      // c0: ldc2_w -1262723885466937163
      // c3: lload 2
      // c4: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: athrow
      // ca: ifne dc
      // cd: goto da
      // d0: ldc2_w -1262723885466937163
      // d3: lload 2
      // d4: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: athrow
      // da: bipush 0
      // db: ireturn
      // dc: aload 0
      // dd: aload 0
      // de: getfield a/CPU.w I
      // e1: fload 5
      // e3: invokestatic java/lang/Math.signum (F)F
      // e6: f2i
      // e7: isub
      // e8: i2l
      // e9: bipush 0
      // ea: iload 8
      // ec: invokestatic java/lang/Math.clamp (JII)I
      // ef: putfield a/CPU.w I
      // f2: bipush 1
      // f3: ireturn
      // try (39 -> 44): 45 a/Pl
      // try (43 -> 53): 54 a/Pl
      // try (49 -> 59): 60 a/Pl
      // try (58 -> 69): 70 a/Pl
      // try (64 -> 75): 76 a/Pl
      // try (74 -> 83): 84 a/Pl
      // try (80 -> 89): 90 a/Pl
   }

   void l(Object[] param1) {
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
      // 004: checkcast a/Kb
      // 007: astore 9
      // 009: dup
      // 00a: bipush 6
      // 00c: aaload
      // 00d: checkcast java/lang/Float
      // 010: invokevirtual java/lang/Float.floatValue ()F
      // 013: fstore 7
      // 015: dup
      // 016: bipush 1
      // 017: aaload
      // 018: checkcast java/lang/Long
      // 01b: invokevirtual java/lang/Long.longValue ()J
      // 01e: lstore 5
      // 020: dup
      // 021: bipush 0
      // 022: aaload
      // 023: checkcast a/KN
      // 026: astore 4
      // 028: pop
      // 029: getstatic a/CPU.a J
      // 02c: lload 5
      // 02e: lxor
      // 02f: lstore 5
      // 031: ldc2_w -9153165737864035021
      // 034: lload 5
      // 036: invokedynamic D (JJ)[La/AY; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: aload 9
      // 03d: invokevirtual a/Kb.Y ()Ljava/util/List;
      // 040: astore 11
      // 042: aload 0
      // 043: getfield a/CPU.B La/Le;
      // 046: invokevirtual a/Le.D ()F
      // 049: fstore 12
      // 04b: astore 10
      // 04d: fload 12
      // 04f: ldc 0.01
      // 051: fcmpg
      // 052: dup
      // 053: istore 29
      // 055: aload 10
      // 057: ifnull 0a9
      // 05a: ifle 08a
      // 05d: goto 06b
      // 060: ldc2_w -9153129153403488715
      // 063: lload 5
      // 065: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: iload 29
      // 06d: sipush 10765
      // 070: lload 5
      // 072: lconst_0
      // 073: lcmp
      // 074: ifle 09a
      // 077: ldc2_w 700576876665045256
      // 07a: lload 5
      // 07c: lxor
      // 07d: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ixor
      // 083: istore 30
      // 085: aload 10
      // 087: ifnonnull 3df
      // 08a: iload 29
      // 08c: sipush 2910
      // 08f: ldc2_w 5184328927483338840
      // 092: lload 5
      // 094: lxor
      // 095: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ixor
      // 09b: goto 0a9
      // 09e: ldc2_w -9153129153403488715
      // 0a1: lload 5
      // 0a3: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: istore 30
      // 0ab: aload 10
      // 0ad: ifnonnull 3df
      // 0b0: aload 11
      // 0b2: invokeinterface java/util/List.isEmpty ()Z 1
      // 0b7: dup
      // 0b8: aload 10
      // 0ba: ifnull 11b
      // 0bd: lload 5
      // 0bf: lconst_0
      // 0c0: lcmp
      // 0c1: iflt 3f2
      // 0c4: goto 0d2
      // 0c7: ldc2_w -9153129153403488715
      // 0ca: lload 5
      // 0cc: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: istore 29
      // 0d4: lload 5
      // 0d6: lconst_1
      // 0d7: lcmp
      // 0d8: iflt 0ff
      // 0db: ifeq 0fd
      // 0de: iload 29
      // 0e0: sipush 8405
      // 0e3: ldc2_w 2081416577323043798
      // 0e6: lconst_0
      // 0e7: lload 5
      // 0e9: lcmp
      // 0ea: ifge 3ed
      // 0ed: lload 5
      // 0ef: lxor
      // 0f0: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ixor
      // 0f6: istore 30
      // 0f8: aload 10
      // 0fa: ifnonnull 3df
      // 0fd: iload 29
      // 0ff: sipush 10922
      // 102: ldc2_w 188864334003077550
      // 105: lload 5
      // 107: lxor
      // 108: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: goto 11b
      // 110: ldc2_w -9153129153403488715
      // 113: lload 5
      // 115: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: ixor
      // 11c: lload 5
      // 11e: lconst_1
      // 11f: lcmp
      // 120: ifle 3f3
      // 123: istore 30
      // 125: aload 10
      // 127: ifnonnull 3df
      // 12a: return
      // 12b: aload 9
      // 12d: invokevirtual a/Kb.j ()I
      // 130: istore 13
      // 132: iload 13
      // 134: aload 10
      // 136: ifnull 14b
      // 139: iflt 14e
      // 13c: goto 14a
      // 13f: ldc2_w -9153129153403488715
      // 142: lload 5
      // 144: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: bipush 1
      // 14b: goto 14f
      // 14e: bipush 0
      // 14f: istore 14
      // 151: bipush 0
      // 152: aload 11
      // 154: invokeinterface java/util/List.size ()I 1
      // 159: sipush 17746
      // 15c: ldc2_w 1264658207072251474
      // 15f: lload 5
      // 161: lxor
      // 162: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: isub
      // 168: invokestatic java/lang/Math.max (II)I
      // 16b: istore 15
      // 16d: iload 14
      // 16f: aload 10
      // 171: ifnull 19c
      // 174: ifeq 198
      // 177: goto 185
      // 17a: ldc2_w -9153129153403488715
      // 17d: lload 5
      // 17f: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: iload 13
      // 187: bipush 2
      // 188: isub
      // 189: i2l
      // 18a: goto 19d
      // 18d: ldc2_w -9153129153403488715
      // 190: lload 5
      // 192: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: aload 0
      // 199: getfield a/CPU.w I
      // 19c: i2l
      // 19d: bipush 0
      // 19e: iload 15
      // 1a0: invokestatic java/lang/Math.clamp (JII)I
      // 1a3: istore 16
      // 1a5: iload 14
      // 1a7: aload 10
      // 1a9: ifnull 1de
      // 1ac: ifeq 1d1
      // 1af: goto 1bd
      // 1b2: ldc2_w -9153129153403488715
      // 1b5: lload 5
      // 1b7: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: aload 0
      // 1be: iload 16
      // 1c0: putfield a/CPU.w I
      // 1c3: goto 1d1
      // 1c6: ldc2_w -9153129153403488715
      // 1c9: lload 5
      // 1cb: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: athrow
      // 1d1: aload 11
      // 1d3: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 1d8: checkcast a/Q_
      // 1db: invokevirtual a/Q_.b ()Z
      // 1de: istore 17
      // 1e0: lload 5
      // 1e2: lconst_0
      // 1e3: lcmp
      // 1e4: iflt 1ec
      // 1e7: aload 10
      // 1e9: ifnull 243
      // 1ec: aload 0
      // 1ed: lload 5
      // 1ef: lconst_1
      // 1f0: lcmp
      // 1f1: ifle 229
      // 1f4: getfield a/CPU.Y Z
      // 1f7: ifeq 228
      // 1fa: goto 208
      // 1fd: ldc2_w -9153129153403488715
      // 200: lload 5
      // 202: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: athrow
      // 208: aload 0
      // 209: getfield a/CPU.V La/sA;
      // 20c: iload 16
      // 20e: iload 13
      // 210: iload 17
      // 212: invokevirtual a/sA.a (IIZ)V
      // 215: aload 10
      // 217: ifnonnull 255
      // 21a: goto 228
      // 21d: ldc2_w -9153129153403488715
      // 220: lload 5
      // 222: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: athrow
      // 228: aload 0
      // 229: getfield a/CPU.V La/sA;
      // 22c: iload 16
      // 22e: iload 13
      // 230: iload 17
      // 232: invokevirtual a/sA.F (IIZ)V
      // 235: goto 243
      // 238: ldc2_w -9153129153403488715
      // 23b: lload 5
      // 23d: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: athrow
      // 243: aload 0
      // 244: sipush 8480
      // 247: ldc2_w 6701044634270730797
      // 24a: lload 5
      // 24c: lxor
      // 24d: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: putfield a/CPU.Y Z
      // 255: fload 7
      // 257: fload 12
      // 259: fconst_0
      // 25a: fconst_1
      // 25b: invokestatic java/lang/Math.clamp (FFF)F
      // 25e: fmul
      // 25f: fstore 18
      // 261: aload 0
      // 262: getfield a/CPU.D Z
      // 265: ifeq 27a
      // 268: fconst_1
      // 269: fload 12
      // 26b: fsub
      // 26c: goto 27e
      // 26f: ldc2_w -9153129153403488715
      // 272: lload 5
      // 274: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: athrow
      // 27a: fload 12
      // 27c: fconst_1
      // 27d: fsub
      // 27e: ldc 8.0
      // 280: fmul
      // 281: fstore 19
      // 283: aload 4
      // 285: invokeinterface a/KN.R ()V 1
      // 28a: aload 4
      // 28c: ldc 16.0
      // 28e: ldc 108.0
      // 290: ldc 296.0
      // 292: ldc 88.0
      // 294: invokeinterface a/KN.v (FFFF)V 5
      // 299: aload 0
      // 29a: getfield a/CPU.V La/sA;
      // 29d: invokevirtual a/sA.O ()F
      // 2a0: fstore 20
      // 2a2: bipush 0
      // 2a3: fload 20
      // 2a5: f2d
      // 2a6: invokestatic java/lang/Math.floor (D)D
      // 2a9: d2i
      // 2aa: bipush 1
      // 2ab: isub
      // 2ac: invokestatic java/lang/Math.max (II)I
      // 2af: istore 21
      // 2b1: aload 11
      // 2b3: invokeinterface java/util/List.size ()I 1
      // 2b8: fload 20
      // 2ba: f2d
      // 2bb: invokestatic java/lang/Math.ceil (D)D
      // 2be: d2i
      // 2bf: sipush 17746
      // 2c2: ldc2_w 1264658207072251474
      // 2c5: lload 5
      // 2c7: lxor
      // 2c8: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: iadd
      // 2ce: bipush 1
      // 2cf: iadd
      // 2d0: invokestatic java/lang/Math.min (II)I
      // 2d3: istore 22
      // 2d5: iload 21
      // 2d7: istore 23
      // 2d9: iload 23
      // 2db: iload 22
      // 2dd: if_icmpge 3d0
      // 2e0: aload 10
      // 2e2: ifnull 3de
      // 2e5: aload 0
      // 2e6: getfield a/CPU.V La/sA;
      // 2e9: iload 23
      // 2eb: invokevirtual a/sA.k (I)F
      // 2ee: fstore 24
      // 2f0: fload 24
      // 2f2: fconst_0
      // 2f3: fcmpg
      // 2f4: ifgt 311
      // 2f7: aload 10
      // 2f9: lconst_0
      // 2fa: lload 5
      // 2fc: lcmp
      // 2fd: ifgt 3cd
      // 300: ifnonnull 3c8
      // 303: goto 311
      // 306: ldc2_w -9153129153403488715
      // 309: lload 5
      // 30b: invokedynamic D (Ljava/lang/Object;JJ)La/Pl; bsm=a/CPU.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 310: athrow
      // 311: aload 0
      // 312: getfield a/CPU.g [La/sQ;
      // 315: iload 23
      // 317: iload 21
      // 319: isub
      // 31a: aaload
      // 31b: aload 11
      // 31d: iload 23
      // 31f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 324: checkcast a/Q_
      // 327: invokevirtual a/Q_.fU ()Ljava/lang/String;
      // 32a: aload 1
      // 32b: bipush 5
      // 32c: aaload
      // 32d: checkcast a/a1
      // 330: invokevirtual a/sQ.E (Ljava/lang/String;La/a1;)La/gP;
      // 333: astore 25
      // 335: ldc 110.0
      // 337: fload 19
      // 339: fadd
      // 33a: iload 23
      // 33c: i2f
      // 33d: fload 20
      // 33f: fsub
      // 340: ldc 14.0
      // 342: fmul
      // 343: fadd
      // 344: fstore 26
      // 346: fload 26
      // 348: aload 25
      // 34a: invokestatic a/sQ.n (La/gP;)F
      // 34d: fconst_2
      // 34e: fdiv
      // 34f: fadd
      // 350: fstore 27
      // 352: aload 0
      // 353: getfield a/CPU.V La/sA;
      // 356: iload 23
      // 358: invokevirtual a/sA.i (I)F
      // 35b: fstore 28
      // 35d: aload 4
      // 35f: fconst_1
      // 360: aload 0
      // 361: getfield a/CPU.V La/sA;
      // 364: iload 23
      // 366: invokevirtual a/sA.K (I)F
      // 369: invokeinterface a/KN.l (FF)V 3
      // 36e: aload 4
      // 370: ldc 20.0
      // 372: fload 27
      // 374: invokeinterface a/KN.j (FF)V 3
      // 379: aload 4
      // 37b: fload 28
      // 37d: fload 28
      // 37f: invokeinterface a/KN.V (FF)V 3
      // 384: aload 4
      // 386: ldc_w -20.0
      // 389: fload 27
      // 38b: fneg
      // 38c: invokeinterface a/KN.j (FF)V 3
      // 391: aload 4
      // 393: aload 25
      // 395: ldc 20.0
      // 397: fload 26
      // 399: aload 1
      // 39a: bipush 2
      // 39b: aaload
      // 39c: checkcast a/Po
      // 39f: aload 1
      // 3a0: bipush 4
      // 3a1: aaload
      // 3a2: checkcast a/pD
      // 3a5: ldc_w 255.0
      // 3a8: fload 24
      // 3aa: fmul
      // 3ab: fload 18
      // 3ad: fmul
      // 3ae: f2d
      // 3af: invokeinterface a/pD.B (D)La/pD; 3
      // 3b4: invokevirtual a/Po.q (La/pD;)La/Is;
      // 3b7: ldc_w 288.0
      // 3ba: ldc_w 0.91
      // 3bd: fconst_1
      // 3be: invokestatic a/sQ.j (La/KN;La/gP;FFLa/Is;FFF)V
      // 3c1: aload 4
      // 3c3: invokeinterface a/KN.p ()V 1
      // 3c8: iinc 23 1
      // 3cb: aload 10
      // 3cd: ifnonnull 2d9
      // 3d0: lload 5
      // 3d2: lconst_0
      // 3d3: lcmp
      // 3d4: ifle 3de
      // 3d7: aload 4
      // 3d9: invokeinterface a/KN.p ()V 1
      // 3de: return
      // 3df: iload 30
      // 3e1: iload 29
      // 3e3: ixor
      // 3e4: sipush 10922
      // 3e7: ldc2_w 188864334003077550
      // 3ea: lload 5
      // 3ec: lxor
      // 3ed: invokedynamic g (IJ)I bsm=a/CPU.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f2: ixor
      // 3f3: tableswitch 29 0 3 -712 -713 -713 -835
      // 410: aconst_null
      // 411: athrow
      // try (44 -> 47): 48 a/Pl
      // try (64 -> 73): 74 a/Pl
      // try (79 -> 86): 91 a/Pl
      // try (113 -> 121): 122 a/Pl
      // try (138 -> 142): 143 a/Pl
      // try (162 -> 166): 167 a/Pl
      // try (165 -> 176): 176 a/Pl
      // try (187 -> 191): 192 a/Pl
      // try (190 -> 199): 200 a/Pl
      // try (213 -> 222): 223 a/Pl
      // try (215 -> 235): 236 a/Pl
      // try (227 -> 246): 247 a/Pl
      // try (265 -> 272): 272 a/Pl
      // try (331 -> 341): 342 a/Pl
   }

   static {
      a();
      long var0 = a ^ 61869728744596L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[9];
      int var5 = 0;
      String var6 = "RÅ\r`Í/¢¥,\u0092ªxaD\u0080\u0080s)OXï<îÕ cFê\u007f7ê0ÇÁQ,0rO\u009d{¨\u0093\u009aÜ·ï\u00836\u0095E)ë\"\u0095§";
      int var7 = "RÅ\r`Í/¢¥,\u0092ªxaD\u0080\u0080s)OXï<îÕ cFê\u007f7ê0ÇÁQ,0rO\u009d{¨\u0093\u009aÜ·ï\u00836\u0095E)ë\"\u0095§".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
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
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new ConcurrentHashMap();
                     R = a<"g">(128, var0 ^ 1196754831960372186L);
                     u = CFO.H(0.47, 0.76);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "VURO@\"/Yª5fZ\u008có\u0097Ì";
                  var7 = "VURO@\"/Yª5fZ\u008có\u0097Ì".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11261;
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
         throw new RuntimeException("a/CPU", var15);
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
         throw new RuntimeException("a/CPU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 1;
         case 1 -> 49;
         case 2 -> 36;
         case 3 -> 20;
         case 4 -> 10;
         case 5 -> 48;
         case 6 -> 21;
         case 7 -> 19;
         case 8 -> 13;
         case 9 -> 59;
         case 10 -> 4;
         case 11 -> 18;
         case 12 -> 9;
         case 13 -> 33;
         case 14 -> 39;
         case 15 -> 30;
         case 16 -> 3;
         case 17 -> 47;
         case 18 -> 2;
         case 19 -> 16;
         case 20 -> 42;
         case 21 -> 50;
         case 22 -> 63;
         case 23 -> 58;
         case 24 -> 43;
         case 25 -> 28;
         case 26 -> 27;
         case 27 -> 62;
         case 28 -> 38;
         case 29 -> 61;
         case 30 -> 55;
         case 31 -> 26;
         case 32 -> 29;
         case 33 -> 6;
         case 34 -> 0;
         case 35 -> 17;
         case 36 -> 44;
         case 37 -> 60;
         case 38 -> 57;
         case 39 -> 32;
         case 40 -> 37;
         case 41 -> 12;
         case 42 -> 23;
         case 43 -> 22;
         case 44 -> 46;
         case 45 -> 40;
         case 46 -> 31;
         case 47 -> 14;
         case 48 -> 34;
         case 49 -> 45;
         case 50 -> 35;
         case 51 -> 54;
         case 52 -> 15;
         case 53 -> 7;
         case 54 -> 51;
         case 55 -> 56;
         case 56 -> 52;
         case 57 -> 53;
         case 58 -> 41;
         case 59 -> 5;
         case 60 -> 24;
         case 61 -> 25;
         case 62 -> 11;
         default -> 8;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "ATaY\\";
      f[1] = "BVY\"LM\"";
      f[2] = "\"t2\u0010\u0003";
      f[3] = "\u001c}B[";
      f[4] = "\u0015S2eI\u001d\u001e\\#*(\u0013\u0015W'p";
      f[5] = "^C\u001aU:iT\u0001C%\u0002\u0004\tEADzuJFH^D";
      f[6] = "\u0001GZK!T[T\u001aOFO8\u0004S\u001e~\u001aG[SB-&\u0002\u000fR\u0016zY]\u000f\u000eEF";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, CPU.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(334542412150906L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(334542412150906L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(334542412150906L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 232 && var8 != 222 && var8 != 'S' && var8 != 235) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'D') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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
         throw new RuntimeException("a/CPU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
