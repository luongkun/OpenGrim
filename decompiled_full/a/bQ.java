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

public class bQ {
   private final B_ J;
   private int W;
   private static final long a = odd.vd(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[8];
   private static final String[] f = new String[8];

   public bQ() {
      long var1 = a ^ 4771473626885L;
      super();
      this.J = new B_();
      this.W = a<"d">(6055, 2830764098287479758L ^ var1);
   }

   B_ W(Object[] param1) {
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
      // 04: checkcast a/CEs
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Float
      // 0f: invokevirtual java/lang/Float.floatValue ()F
      // 12: fstore 5
      // 14: dup
      // 15: bipush 2
      // 16: aaload
      // 17: checkcast java/lang/Long
      // 1a: invokevirtual java/lang/Long.longValue ()J
      // 1d: lstore 2
      // 1e: pop
      // 1f: getstatic a/bQ.a J
      // 22: lload 2
      // 23: lxor
      // 24: lstore 2
      // 25: lload 2
      // 26: dup2
      // 27: ldc2_w 44761871951360
      // 2a: lxor
      // 2b: lstore 6
      // 2d: dup2
      // 2e: ldc2_w 108076880689799
      // 31: lxor
      // 32: lstore 8
      // 34: pop2
      // 35: ldc2_w 990866429833380973
      // 38: lload 2
      // 39: invokedynamic B (JJ)I bsm=a/bQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: istore 10
      // 40: aload 0
      // 41: getfield a/bQ.J La/B_;
      // 44: iload 10
      // 46: ifeq be
      // 49: lload 6
      // 4b: bipush 1
      // 4c: anewarray 4
      // 4f: dup_x2
      // 50: dup_x2
      // 51: pop
      // 52: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 55: bipush 0
      // 56: swap
      // 57: aastore
      // 58: invokevirtual a/B_.d ([Ljava/lang/Object;)V
      // 5b: lconst_0
      // 5c: lload 2
      // 5d: lcmp
      // 5e: ifgt ba
      // 61: aload 0
      // 62: getfield a/bQ.W I
      // 65: aload 4
      // 67: invokeinterface a/CEs.I ()I 1
      // 6c: if_icmpne 8b
      // 6f: goto 7c
      // 72: ldc2_w 991069472778492985
      // 75: lload 2
      // 76: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/bQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: athrow
      // 7c: aload 0
      // 7d: getfield a/bQ.J La/B_;
      // 80: areturn
      // 81: ldc2_w 991069472778492985
      // 84: lload 2
      // 85: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/bQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: aload 0
      // 8c: aload 4
      // 8e: invokeinterface a/CEs.I ()I 1
      // 93: putfield a/bQ.W I
      // 96: aload 0
      // 97: lload 8
      // 99: aload 4
      // 9b: fload 5
      // 9d: bipush 3
      // 9e: anewarray 4
      // a1: dup_x1
      // a2: swap
      // a3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // a6: bipush 2
      // a7: swap
      // a8: aastore
      // a9: dup_x1
      // aa: swap
      // ab: bipush 1
      // ac: swap
      // ad: aastore
      // ae: dup_x2
      // af: dup_x2
      // b0: pop
      // b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b4: bipush 0
      // b5: swap
      // b6: aastore
      // b7: invokevirtual a/bQ.m ([Ljava/lang/Object;)V
      // ba: aload 0
      // bb: getfield a/bQ.J La/B_;
      // be: areturn
      // try (37 -> 61): 62 a/Pl
      // try (41 -> 69): 69 a/Pl
   }

   private void m(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 5
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast a/CEs
      // 01c: astore 2
      // 01d: pop
      // 01e: getstatic a/bQ.a J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: lload 3
      // 025: dup2
      // 026: ldc2_w 127744033432855
      // 029: lxor
      // 02a: lstore 6
      // 02c: pop2
      // 02d: aload 2
      // 02e: fload 5
      // 030: invokeinterface a/CEs.U (F)La/mz; 2
      // 035: astore 9
      // 037: aload 2
      // 038: invokeinterface a/CEs.j ()La/mz; 1
      // 03d: astore 10
      // 03f: ldc2_w -4210640069898415039
      // 042: lload 3
      // 043: invokedynamic B (JJ)I bsm=a/bQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: aload 9
      // 04a: getfield a/mz.l D
      // 04d: aload 2
      // 04e: invokeinterface a/CEs.v ()D 1
      // 053: dsub
      // 054: dstore 11
      // 056: aload 9
      // 058: getfield a/mz.T D
      // 05b: aload 2
      // 05c: invokeinterface a/CEs.I ()D 1
      // 061: dsub
      // 062: dstore 13
      // 064: istore 8
      // 066: fload 5
      // 068: aload 2
      // 069: invokeinterface a/CEs.o ()F 1
      // 06e: aload 2
      // 06f: invokeinterface a/CEs.q ()F 1
      // 074: invokestatic a/wK.Q (FFF)F
      // 077: fstore 15
      // 079: fload 15
      // 07b: ldc 0.017453292
      // 07d: fmul
      // 07e: f2d
      // 07f: invokestatic a/wK.s (D)F
      // 082: f2d
      // 083: dstore 16
      // 085: fload 15
      // 087: ldc 0.017453292
      // 089: fmul
      // 08a: f2d
      // 08b: invokestatic a/wK.m (D)F
      // 08e: fneg
      // 08f: f2d
      // 090: dstore 18
      // 092: aload 2
      // 093: invokeinterface a/CEs.R ()Z 1
      // 098: ifeq 0aa
      // 09b: ldc 12.0
      // 09d: goto 0ac
      // 0a0: ldc2_w -4210669208167263127
      // 0a3: lload 3
      // 0a4: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/bQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: ldc 6.0
      // 0ac: fstore 20
      // 0ae: aload 2
      // 0af: invokeinterface a/CEs.R ()Z 1
      // 0b4: ifeq 0c6
      // 0b7: ldc 2.5
      // 0b9: goto 0c8
      // 0bc: ldc2_w -4210669208167263127
      // 0bf: lload 3
      // 0c0: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/bQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: ldc 25.0
      // 0c8: fstore 21
      // 0ca: aload 10
      // 0cc: getfield a/mz.W D
      // 0cf: aload 2
      // 0d0: invokeinterface a/CEs.a ()D 1
      // 0d5: dsub
      // 0d6: ldc2_w 10.0
      // 0d9: dmul
      // 0da: dconst_0
      // 0db: dconst_1
      // 0dc: invokestatic a/wK.o (DDD)D
      // 0df: dstore 22
      // 0e1: new a/vE
      // 0e4: dup
      // 0e5: aload 2
      // 0e6: invokeinterface a/CEs.v ()D 1
      // 0eb: aload 10
      // 0ed: getfield a/mz.l D
      // 0f0: dsub
      // 0f1: d2f
      // 0f2: aload 2
      // 0f3: invokeinterface a/CEs.I ()D 1
      // 0f8: aload 10
      // 0fa: getfield a/mz.T D
      // 0fd: dsub
      // 0fe: d2f
      // 0ff: invokespecial a/vE.<init> (FF)V
      // 102: astore 24
      // 104: aload 24
      // 106: aload 2
      // 107: invokeinterface a/CEs.a ()F 1
      // 10c: fneg
      // 10d: bipush 1
      // 10e: anewarray 4
      // 111: dup_x1
      // 112: swap
      // 113: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 116: bipush 0
      // 117: swap
      // 118: aastore
      // 119: invokevirtual a/vE.t ([Ljava/lang/Object;)La/vE;
      // 11c: pop
      // 11d: aload 2
      // 11e: invokeinterface a/CEs.Q ()Z 1
      // 123: dup
      // 124: istore 29
      // 126: iload 8
      // 128: ifne 175
      // 12b: ifeq 158
      // 12e: goto 13b
      // 131: ldc2_w -4210669208167263127
      // 134: lload 3
      // 135: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/bQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: iload 29
      // 13d: sipush 829
      // 140: ldc2_w 3643157865378307860
      // 143: lload 3
      // 144: lxor
      // 145: invokedynamic d (IJ)I bsm=a/bQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: ixor
      // 14b: istore 30
      // 14d: iload 8
      // 14f: lconst_1
      // 150: lload 3
      // 151: lcmp
      // 152: ifgt 33e
      // 155: ifeq 32b
      // 158: iload 29
      // 15a: sipush 13557
      // 15d: ldc2_w 5640012057915648217
      // 160: lload 3
      // 161: lxor
      // 162: invokedynamic d (IJ)I bsm=a/bQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ixor
      // 168: goto 175
      // 16b: ldc2_w -4210669208167263127
      // 16e: lload 3
      // 16f: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/bQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: istore 30
      // 177: iload 8
      // 179: lload 3
      // 17a: ldc2_w -4886161088726680422
      // 17d: lcmp
      // 17e: iflt 33e
      // 181: ifeq 32b
      // 184: aload 0
      // 185: getfield a/bQ.J La/B_;
      // 188: bipush 0
      // 189: anewarray 4
      // 18c: invokevirtual a/B_.i ([Ljava/lang/Object;)Z
      // 18f: dup
      // 190: iload 8
      // 192: ifne 1f0
      // 195: ldc2_w -5087852841991539667
      // 198: lload 3
      // 199: lcmp
      // 19a: ifge 33d
      // 19d: goto 1aa
      // 1a0: ldc2_w -4210669208167263127
      // 1a3: lload 3
      // 1a4: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/bQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: istore 29
      // 1ac: lload 3
      // 1ad: lconst_1
      // 1ae: lcmp
      // 1af: iflt 1d6
      // 1b2: ifne 1d4
      // 1b5: iload 29
      // 1b7: ldc2_w 7878169955326319898
      // 1ba: lload 3
      // 1bb: lcmp
      // 1bc: ifle 33e
      // 1bf: sipush 31910
      // 1c2: ldc2_w 5375579579351769229
      // 1c5: lload 3
      // 1c6: lxor
      // 1c7: invokedynamic d (IJ)I bsm=a/bQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: ixor
      // 1cd: istore 30
      // 1cf: iload 8
      // 1d1: ifeq 32b
      // 1d4: iload 29
      // 1d6: sipush 6327
      // 1d9: ldc2_w 5935189587214681247
      // 1dc: lload 3
      // 1dd: lxor
      // 1de: invokedynamic d (IJ)I bsm=a/bQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: goto 1f0
      // 1e6: ldc2_w -4210669208167263127
      // 1e9: lload 3
      // 1ea: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/bQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: athrow
      // 1f0: ixor
      // 1f1: lconst_0
      // 1f2: lload 3
      // 1f3: lcmp
      // 1f4: ifgt 33e
      // 1f7: istore 30
      // 1f9: iload 8
      // 1fb: ifeq 32b
      // 1fe: bipush 1
      // 1ff: goto 20d
      // 202: ldc2_w -4210669208167263127
      // 205: lload 3
      // 206: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/bQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: athrow
      // 20c: bipush 0
      // 20d: istore 25
      // 20f: new a/vE
      // 212: dup
      // 213: dload 11
      // 215: dload 16
      // 217: dmul
      // 218: dload 13
      // 21a: dload 18
      // 21c: dmul
      // 21d: dadd
      // 21e: dload 22
      // 220: dadd
      // 221: iload 25
      // 223: ifeq 236
      // 226: ldc2_w 3.0
      // 229: goto 237
      // 22c: ldc2_w -4210669208167263127
      // 22f: lload 3
      // 230: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/bQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: athrow
      // 236: dconst_0
      // 237: dadd
      // 238: d2f
      // 239: aload 2
      // 23a: invokeinterface a/CEs.a ()D 1
      // 23f: aload 10
      // 241: getfield a/mz.W D
      // 244: dsub
      // 245: fload 20
      // 247: f2d
      // 248: dmul
      // 249: iload 25
      // 24b: ifeq 252
      // 24e: dconst_1
      // 24f: goto 253
      // 252: dconst_0
      // 253: dadd
      // 254: d2f
      // 255: aload 24
      // 257: getfield a/vE.z F
      // 25a: fneg
      // 25b: fconst_2
      // 25c: fmul
      // 25d: invokespecial a/vE.<init> (FFF)V
      // 260: astore 26
      // 262: iload 8
      // 264: new a/vE
      // 267: dup
      // 268: fconst_0
      // 269: ldc -1.0
      // 26b: invokespecial a/vE.<init> (FF)V
      // 26e: astore 27
      // 270: lconst_1
      // 271: lload 3
      // 272: lcmp
      // 273: ifge 27f
      // 276: ifne 32a
      // 279: aload 2
      // 27a: invokeinterface a/CEs.V ()Z 1
      // 27f: ifeq 2c2
      // 282: goto 28f
      // 285: ldc2_w -4210669208167263127
      // 288: lload 3
      // 289: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/bQ.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: athrow
      // 28f: aload 2
      // 290: invokeinterface a/CEs.J ()F 1
      // 295: ldc 90.0
      // 297: fadd
      // 298: fstore 28
      // 29a: aload 27
      // 29c: fload 28
      // 29e: bipush 1
      // 29f: anewarray 4
      // 2a2: dup_x1
      // 2a3: swap
      // 2a4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2a7: bipush 0
      // 2a8: swap
      // 2a9: aastore
      // 2aa: invokevirtual a/vE.t ([Ljava/lang/Object;)La/vE;
      // 2ad: pop
      // 2ae: aload 26
      // 2b0: fload 28
      // 2b2: bipush 1
      // 2b3: anewarray 4
      // 2b6: dup_x1
      // 2b7: swap
      // 2b8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2bb: bipush 0
      // 2bc: swap
      // 2bd: aastore
      // 2be: invokevirtual a/vE.t ([Ljava/lang/Object;)La/vE;
      // 2c1: pop
      // 2c2: aload 0
      // 2c3: getfield a/bQ.J La/B_;
      // 2c6: fload 21
      // 2c8: bipush 1
      // 2c9: anewarray 4
      // 2cc: dup_x1
      // 2cd: swap
      // 2ce: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2d1: bipush 0
      // 2d2: swap
      // 2d3: aastore
      // 2d4: invokevirtual a/B_.q ([Ljava/lang/Object;)V
      // 2d7: aload 0
      // 2d8: getfield a/bQ.J La/B_;
      // 2db: aload 27
      // 2dd: bipush 1
      // 2de: anewarray 4
      // 2e1: dup_x1
      // 2e2: swap
      // 2e3: bipush 0
      // 2e4: swap
      // 2e5: aastore
      // 2e6: invokevirtual a/B_.A ([Ljava/lang/Object;)V
      // 2e9: aload 0
      // 2ea: getfield a/bQ.J La/B_;
      // 2ed: aload 2
      // 2ee: invokeinterface a/CEs.Q ()Z 1
      // 2f3: bipush 1
      // 2f4: anewarray 4
      // 2f7: dup_x1
      // 2f8: swap
      // 2f9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2fc: bipush 0
      // 2fd: swap
      // 2fe: aastore
      // 2ff: invokevirtual a/B_.R ([Ljava/lang/Object;)V
      // 302: aload 0
      // 303: getfield a/bQ.J La/B_;
      // 306: aload 26
      // 308: bipush 1
      // 309: anewarray 4
      // 30c: dup_x1
      // 30d: swap
      // 30e: bipush 0
      // 30f: swap
      // 310: aastore
      // 311: invokevirtual a/B_.W ([Ljava/lang/Object;)V
      // 314: aload 0
      // 315: getfield a/bQ.J La/B_;
      // 318: lload 6
      // 31a: bipush 1
      // 31b: anewarray 4
      // 31e: dup_x2
      // 31f: dup_x2
      // 320: pop
      // 321: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 324: bipush 0
      // 325: swap
      // 326: aastore
      // 327: invokevirtual a/B_.e ([Ljava/lang/Object;)V
      // 32a: return
      // 32b: iload 30
      // 32d: iload 29
      // 32f: ixor
      // 330: sipush 13557
      // 333: ldc2_w 5640012057915648217
      // 336: lload 3
      // 337: lxor
      // 338: invokedynamic d (IJ)I bsm=a/bQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: ixor
      // 33e: tableswitch 30 0 3 -306 -442 -320 -306
      // 35c: aconst_null
      // 35d: athrow
      // try (74 -> 79): 79 a/Pl
      // try (85 -> 90): 90 a/Pl
      // try (141 -> 144): 145 a/Pl
      // try (157 -> 170): 171 a/Pl
      // try (176 -> 190): 195 a/Pl
      // try (217 -> 225): 226 a/Pl
      // try (236 -> 240): 240 a/Pl
      // try (246 -> 261): 261 a/Pl
      // try (301 -> 305): 306 a/Pl
   }

   static {
      a();
      long var0 = a ^ 89546677703698L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[5];
      int var5 = 0;
      String var6 = "Îx\\_D5\u008dÈ\u0093ñ×\u0085\u0000ïó(Ý\u00adÀ\u00ad¿¶$±";
      int var7 = "Îx\\_D5\u008dÈ\u0093ñ×\u0085\u0000ïó(Ý\u00adÀ\u00ad¿¶$±".length();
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
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "¯X§yã¡\u001d0\u0092ú\u009d´Ú¹ª\u0002";
                  var7 = "¯X§yã¡\u001d0\u0092ú\u009d´Ú¹ª\u0002".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6585;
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
         throw new RuntimeException("a/bQ", var15);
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
         throw new RuntimeException("a/bQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 52;
         case 1 -> 23;
         case 2 -> 11;
         case 3 -> 24;
         case 4 -> 42;
         case 5 -> 36;
         case 6 -> 48;
         case 7 -> 38;
         case 8 -> 45;
         case 9 -> 61;
         case 10 -> 47;
         case 11 -> 50;
         case 12 -> 39;
         case 13 -> 14;
         case 14 -> 18;
         case 15 -> 59;
         case 16 -> 60;
         case 17 -> 5;
         case 18 -> 15;
         case 19 -> 51;
         case 20 -> 57;
         case 21 -> 9;
         case 22 -> 30;
         case 23 -> 28;
         case 24 -> 62;
         case 25 -> 1;
         case 26 -> 41;
         case 27 -> 53;
         case 28 -> 8;
         case 29 -> 46;
         case 30 -> 27;
         case 31 -> 4;
         case 32 -> 58;
         case 33 -> 40;
         case 34 -> 2;
         case 35 -> 16;
         case 36 -> 63;
         case 37 -> 32;
         case 38 -> 12;
         case 39 -> 33;
         case 40 -> 20;
         case 41 -> 19;
         case 42 -> 7;
         case 43 -> 21;
         case 44 -> 54;
         case 45 -> 31;
         case 46 -> 34;
         case 47 -> 56;
         case 48 -> 37;
         case 49 -> 49;
         case 50 -> 25;
         case 51 -> 13;
         case 52 -> 22;
         case 53 -> 6;
         case 54 -> 26;
         case 55 -> 0;
         case 56 -> 55;
         case 57 -> 44;
         case 58 -> 43;
         case 59 -> 3;
         case 60 -> 29;
         case 61 -> 35;
         case 62 -> 10;
         default -> 17;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = ".SG\u0005";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "!\u0006W<";
      e[3] = "\u0001\u001f\u000fs";
      e[4] = "VQ\u0015\u001du\u001a]^\u0004R\u0014\u0014VU\u0000\b";
      e[5] = "\"pPG2F-!^+\u001b\u007f<~OH;Gx+\u0003+";
      e[6] = "\u0001\tL\u0007b\n\u000eXBk[3\u001f\u0007S\bk\u000b[R\u001fk";
      e[7] = "o=\u0018Rz\n-j\u0018L\u0005\u0003Vh\fEh\t=8\u000f^?jl>\u0007Of\u0001<=\u001c\u0018\u0005";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, bQ.class.getClassLoader());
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

      String var6 = f[var4];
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
            var12 = b(320292120052771L, 0L);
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

      String var6 = f[var4];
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
            var23 = b(320292120052771L, 0L);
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
            var23 = b(320292120052771L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != '$' && var8 != 'q' && var8 != 'n' && var8 != 251) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 238) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == '$') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'n') {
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
         throw new RuntimeException("a/bQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
