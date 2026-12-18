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

public class rD {
   private static final double H = 1.0E-6;
   private static final float[] w = new float[0];
   private final kp Z;
   private final gP f;
   private float[] c;
   private ls h;
   private static final long a = odd.mS(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[44];
   private static final String[] d = new String[44];

   rD(long var1) {
      var1 = a ^ var1;
      super();
      this.Z = new kp(0);
      this.f = new gP();
      this.c = w;
      this.h = a<"e">(1.0E-6, 1.0E-6, -1723357964724018871L, var1);
   }

   public gP p() {
      return this.f;
   }

   public float Y(int var1) {
      long var2 = a ^ 57685444111746L;
      return this.c[a<"F">(this.f, var1, 3297307785477715020L, var2)];
   }

   public ls f() {
      return this.h;
   }

   void E(Object[] param1) {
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast a/a1
      // 012: astore 3
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast a/CEP
      // 019: astore 2
      // 01a: pop
      // 01b: getstatic a/rD.a J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w 107254290687204
      // 029: lxor
      // 02a: lstore 6
      // 02c: dup2
      // 02d: ldc2_w 81403049530748
      // 030: lxor
      // 031: lstore 8
      // 033: dup2
      // 034: ldc2_w 84991406256848
      // 037: lxor
      // 038: lstore 10
      // 03a: pop2
      // 03b: aload 0
      // 03c: getfield a/rD.Z La/kp;
      // 03f: aload 2
      // 040: ldc2_w -6361982751047124950
      // 043: lload 4
      // 045: invokedynamic F (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: lload 8
      // 04c: bipush 2
      // 04d: anewarray 4
      // 050: dup_x2
      // 051: dup_x2
      // 052: pop
      // 053: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 056: bipush 1
      // 057: swap
      // 058: aastore
      // 059: dup_x1
      // 05a: swap
      // 05b: bipush 0
      // 05c: swap
      // 05d: aastore
      // 05e: ldc2_w -6360326994113184269
      // 061: lload 4
      // 063: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: ldc2_w -6360591886312219249
      // 06b: lload 4
      // 06d: invokedynamic e (JJ)[La/AY; bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: aload 0
      // 073: getfield a/rD.f La/gP;
      // 076: aload 0
      // 077: getfield a/rD.Z La/kp;
      // 07a: aload 3
      // 07b: ldc Infinity
      // 07d: ldc2_w -6362386358830452928
      // 080: lload 4
      // 082: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FJJ)Z bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: pop
      // 088: aload 2
      // 089: ldc2_w -6361072447950291095
      // 08c: lload 4
      // 08e: invokedynamic F (Ljava/lang/Object;JJ)D bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: dstore 13
      // 095: astore 12
      // 097: aload 3
      // 098: ldc2_w -6361295184403565576
      // 09b: lload 4
      // 09d: invokedynamic F (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: astore 15
      // 0a4: dconst_0
      // 0a5: dstore 16
      // 0a7: bipush 0
      // 0a8: istore 18
      // 0aa: iload 18
      // 0ac: aload 15
      // 0ae: invokeinterface java/util/List.size ()I 1
      // 0b3: if_icmpge 174
      // 0b6: aload 2
      // 0b7: ldc2_w -6361982751047124950
      // 0ba: lload 4
      // 0bc: lconst_1
      // 0bd: lcmp
      // 0be: ifle 19b
      // 0c1: lload 4
      // 0c3: invokedynamic F (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: iload 18
      // 0ca: aload 12
      // 0cc: ifnull 194
      // 0cf: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0d4: checkcast a/Cj
      // 0d7: ldc2_w -6360263247152430424
      // 0da: lload 4
      // 0dc: invokedynamic F (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: invokeinterface java/lang/CharSequence.isEmpty ()Z 1
      // 0e6: ifne 135
      // 0e9: goto 0f7
      // 0ec: ldc2_w -6360402625090291954
      // 0ef: lload 4
      // 0f1: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: dload 16
      // 0f9: aload 15
      // 0fb: iload 18
      // 0fd: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 102: lload 6
      // 104: dup2_x1
      // 105: pop2
      // 106: checkcast a/eS
      // 109: dload 13
      // 10b: bipush 3
      // 10c: anewarray 4
      // 10f: dup_x2
      // 110: dup_x2
      // 111: pop
      // 112: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 115: bipush 2
      // 116: swap
      // 117: aastore
      // 118: dup_x1
      // 119: swap
      // 11a: bipush 1
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: bipush 0
      // 124: swap
      // 125: aastore
      // 126: ldc2_w -6361951441314217406
      // 129: lload 4
      // 12b: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: invokestatic java/lang/Math.max (DD)D
      // 133: dstore 16
      // 135: iinc 18 1
      // 138: aload 12
      // 13a: ifnonnull 0aa
      // 13d: lload 4
      // 13f: ldc2_w 375550535268186909
      // 142: lcmp
      // 143: ifgt 0b6
      // 146: ldc2_w -6360733652796998747
      // 149: lload 4
      // 14b: invokedynamic e (JJ)Z bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: lconst_0
      // 151: lload 4
      // 153: lcmp
      // 154: ifge 15b
      // 157: ifeq 169
      // 15a: bipush 0
      // 15b: goto 16a
      // 15e: ldc2_w -6360402625090291954
      // 161: lload 4
      // 163: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: athrow
      // 169: bipush 1
      // 16a: ldc2_w -6362060763834504255
      // 16d: lload 4
      // 16f: invokedynamic e (ZJJ)V bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: aload 0
      // 175: aload 15
      // 177: invokeinterface java/util/List.size ()I 1
      // 17c: newarray 6
      // 17e: putfield a/rD.c [F
      // 181: bipush 0
      // 182: istore 18
      // 184: iload 18
      // 186: aload 15
      // 188: invokeinterface java/util/List.size ()I 1
      // 18d: if_icmpge 206
      // 190: aload 15
      // 192: iload 18
      // 194: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 199: lload 6
      // 19b: dup2_x1
      // 19c: pop2
      // 19d: checkcast a/eS
      // 1a0: dload 13
      // 1a2: bipush 3
      // 1a3: anewarray 4
      // 1a6: dup_x2
      // 1a7: dup_x2
      // 1a8: pop
      // 1a9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ac: bipush 2
      // 1ad: swap
      // 1ae: aastore
      // 1af: dup_x1
      // 1b0: swap
      // 1b1: bipush 1
      // 1b2: swap
      // 1b3: aastore
      // 1b4: dup_x2
      // 1b5: dup_x2
      // 1b6: pop
      // 1b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ba: bipush 0
      // 1bb: swap
      // 1bc: aastore
      // 1bd: ldc2_w -6361951441314217406
      // 1c0: lload 4
      // 1c2: invokedynamic e (Ljava/lang/Object;JJ)D bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: dstore 19
      // 1c9: aload 12
      // 1cb: lconst_0
      // 1cc: lload 4
      // 1ce: lcmp
      // 1cf: ifge 1ee
      // 1d2: aload 0
      // 1d3: getfield a/rD.c [F
      // 1d6: iload 18
      // 1d8: dload 16
      // 1da: dload 19
      // 1dc: dsub
      // 1dd: ldc2_w 0.5
      // 1e0: dmul
      // 1e1: dload 19
      // 1e3: dadd
      // 1e4: d2f
      // 1e5: fastore
      // 1e6: ifnull 24a
      // 1e9: iinc 18 1
      // 1ec: aload 12
      // 1ee: ifnonnull 184
      // 1f1: lload 4
      // 1f3: lconst_1
      // 1f4: lcmp
      // 1f5: ifle 1c9
      // 1f8: goto 206
      // 1fb: ldc2_w -6360402625090291954
      // 1fe: lload 4
      // 200: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: athrow
      // 206: aload 0
      // 207: aload 2
      // 208: aload 0
      // 209: getfield a/rD.f La/gP;
      // 20c: bipush 0
      // 20d: ldc2_w -6362267063557066790
      // 210: lload 4
      // 212: invokedynamic F (Ljava/lang/Object;IJJ)F bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: f2d
      // 218: lload 10
      // 21a: dload 16
      // 21c: bipush 4
      // 21d: anewarray 4
      // 220: dup_x2
      // 221: dup_x2
      // 222: pop
      // 223: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 226: bipush 3
      // 227: swap
      // 228: aastore
      // 229: dup_x2
      // 22a: dup_x2
      // 22b: pop
      // 22c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22f: bipush 2
      // 230: swap
      // 231: aastore
      // 232: dup_x2
      // 233: dup_x2
      // 234: pop
      // 235: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 238: bipush 1
      // 239: swap
      // 23a: aastore
      // 23b: dup_x1
      // 23c: swap
      // 23d: bipush 0
      // 23e: swap
      // 23f: aastore
      // 240: ldc2_w -6362222191789422283
      // 243: lload 4
      // 245: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: return
      // try (92 -> 110): 111 a/Pl
      // try (153 -> 167): 167 a/Pl
      // try (219 -> 240): 245 a/Pl
   }

   void O(Object[] var1) {
      long var2 = (Long)var1[0];
      CEP var4 = (CEP)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 50594975213493L;
      Object[] var10006 = new Object[]{null, null, null, 0.0};
      var10006[2] = var5;
      var10006[1] = 0.0;
      var10006[0] = var4;
      a<"F">(this, var10006, -949771438853022640L, var2);
   }

   private static double S(Object[] var0) {
      long var4 = (Long)var0[0];
      double var1 = (Double)var0[2];
      var4 = a ^ var4;
      return a<"F">(a<"F">(a<"F">((eS)var0[1], -9000138303463069640L, var4), -9001373439876827450L, var4), -9000743282092640039L, var4) * var1;
   }

   private void U(Object[] param1) {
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
      // 04: checkcast a/CEP
      // 07: astore 8
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Double
      // 0f: invokevirtual java/lang/Double.doubleValue ()D
      // 12: dstore 2
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast java/lang/Long
      // 19: invokevirtual java/lang/Long.longValue ()J
      // 1c: lstore 4
      // 1e: dup
      // 1f: bipush 3
      // 20: aaload
      // 21: checkcast java/lang/Double
      // 24: invokevirtual java/lang/Double.doubleValue ()D
      // 27: dstore 6
      // 29: pop
      // 2a: getstatic a/rD.a J
      // 2d: lload 4
      // 2f: lxor
      // 30: lstore 4
      // 32: ldc2_w 1522944666093121303
      // 35: lload 4
      // 37: invokedynamic e (JJ)[La/AY; bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: astore 9
      // 3e: aload 8
      // 40: aload 9
      // 42: ifnull 72
      // 45: ldc2_w 1523065549619571658
      // 48: lload 4
      // 4a: invokedynamic F (Ljava/lang/Object;JJ)D bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: dconst_0
      // 50: dcmpl
      // 51: ifle 7f
      // 54: goto 62
      // 57: ldc2_w 1523196309570930070
      // 5a: lload 4
      // 5c: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 8
      // 64: goto 72
      // 67: ldc2_w 1523196309570930070
      // 6a: lload 4
      // 6c: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: ldc2_w 1523065549619571658
      // 75: lload 4
      // 77: invokedynamic F (Ljava/lang/Object;JJ)D bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: goto 80
      // 7f: dload 2
      // 80: dstore 10
      // 82: aload 8
      // 84: aload 9
      // 86: ifnull b6
      // 89: ldc2_w 1525628780386487013
      // 8c: lload 4
      // 8e: invokedynamic F (Ljava/lang/Object;JJ)D bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: dconst_0
      // 94: dcmpl
      // 95: ifle c3
      // 98: goto a6
      // 9b: ldc2_w 1523196309570930070
      // 9e: lload 4
      // a0: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: athrow
      // a6: aload 8
      // a8: goto b6
      // ab: ldc2_w 1523196309570930070
      // ae: lload 4
      // b0: invokedynamic e (Ljava/lang/Object;JJ)La/Pl; bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: ldc2_w 1525628780386487013
      // b9: lload 4
      // bb: invokedynamic F (Ljava/lang/Object;JJ)D bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: goto c5
      // c3: dload 6
      // c5: dstore 12
      // c7: aload 0
      // c8: dload 10
      // ca: ldc2_w 1.0E-6
      // cd: invokestatic java/lang/Math.max (DD)D
      // d0: dload 12
      // d2: ldc2_w 1.0E-6
      // d5: invokestatic java/lang/Math.max (DD)D
      // d8: ldc2_w 1522339615595175036
      // db: lload 4
      // dd: invokedynamic e (DDJJ)La/ls; bsm=a/rD.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: putfield a/rD.h La/ls;
      // e5: return
      // try (33 -> 42): 43 a/Pl
      // try (36 -> 48): 49 a/Pl
      // try (59 -> 68): 69 a/Pl
      // try (62 -> 74): 75 a/Pl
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
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 52;
         case 1 -> 60;
         case 2 -> 19;
         case 3 -> 25;
         case 4 -> 32;
         case 5 -> 37;
         case 6 -> 56;
         case 7 -> 53;
         case 8 -> 54;
         case 9 -> 47;
         case 10 -> 27;
         case 11 -> 26;
         case 12 -> 8;
         case 13 -> 5;
         case 14 -> 16;
         case 15 -> 58;
         case 16 -> 0;
         case 17 -> 55;
         case 18 -> 61;
         case 19 -> 31;
         case 20 -> 17;
         case 21 -> 14;
         case 22 -> 44;
         case 23 -> 43;
         case 24 -> 33;
         case 25 -> 11;
         case 26 -> 49;
         case 27 -> 39;
         case 28 -> 21;
         case 29 -> 40;
         case 30 -> 46;
         case 31 -> 18;
         case 32 -> 10;
         case 33 -> 45;
         case 34 -> 1;
         case 35 -> 3;
         case 36 -> 9;
         case 37 -> 15;
         case 38 -> 57;
         case 39 -> 4;
         case 40 -> 6;
         case 41 -> 34;
         case 42 -> 63;
         case 43 -> 51;
         case 44 -> 35;
         case 45 -> 23;
         case 46 -> 24;
         case 47 -> 28;
         case 48 -> 38;
         case 49 -> 42;
         case 50 -> 22;
         case 51 -> 2;
         case 52 -> 59;
         case 53 -> 36;
         case 54 -> 30;
         case 55 -> 12;
         case 56 -> 7;
         case 57 -> 13;
         case 58 -> 62;
         case 59 -> 41;
         case 60 -> 20;
         case 61 -> 29;
         case 62 -> 48;
         default -> 50;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "h\f\f~";
      b[1] = "ko[\u000f";
      b[2] = "Iz\u0003\u001f";
      b[3] = float.class;
      d[3] = "java/lang/Float";
      b[4] = boolean.class;
      d[4] = "java/lang/Boolean";
      b[5] = "\u001f\u0010\"E";
      b[6] = "\u001cz\u000eB.\u001fiZ\u0005M?P\bT\u000eF;\n|";
      b[7] = void.class;
      d[7] = "java/lang/Void";
      b[8] = int.class;
      d[8] = "java/lang/Integer";
      b[9] = "\u0012/\u00113";
      b[10] = "Hz\u0001<P\u000b=Z\n3AD\\T\u00018E\u001e(";
      b[11] = double.class;
      d[11] = "java/lang/Double";
      b[12] = "ktOrv";
      b[13] = "/\u0017<i\r=1\u001f&&o!6\u0002";
      b[14] = "2\u0018#\u000b8\u0003R";
      b[15] = "\u0002Ycc";
      b[16] = "sDpF";
      b[17] = "A+\u001aBE7J$\u000b\r(3J8?F\u001a.N$\u000fF";
      b[18] = "7)&k\u0005\u0002B\t-d\u0014M#\u0007&o\u0010\u0017W";
      b[19] = "\u000e>\u001b?";
      b[20] = "\f3+L";
      b[21] = "QB}_";
      b[22] = "3=M\u007f";
      b[23] = "\u0012kQfIB\u0019d@)(L\u0012oDs";
      b[24] = "I\u001cbnEc]A\u0002vy!C^<qA<T\\\u0002%\u0016:X\u001bo#\u00167\u000e%8w\u0013<\\@hu\u001b53\u001fpgFj\rIlvEZ";
      b[25] = "qD\u001bjwV:\u0013\u0005a\u0019{\u0007+E!tG1S\rawSA";
      b[26] = "\u0017.EU9vG,\u000f_TS,!CU(2Q4\u000f\u001c&\u000e\u0011r\u0004\u001c:aU{\u000e\u0018T";
      b[27] = "k#Tkj\u0007\u007f~4WV\u0003asU!nEr~V\u0019lU{|[|<Wsu4";
      b[28] = "y7J\u000b\u007f\u0001*-G\f\u0000\u0013GwQ\u000b?[y!M\u001a<kzu\u0018\bn\u0004>|\u0012\f\u0000";
      b[29] = "k\fN*C\u0011~\rJ##6Vw\u001e(Q\u000fuM\u0015;D\t\u0007";
      b[30] = "UCUI\"\u001c\u0005A\u001fCO?nLSI3X\u0013Y\u001f\u0000=d^\u0016B\u0016?\u001c\u0016VA\u0002O";
      b[31] = "Nm>\n^f\u0005: \u00010|\u0011\u0002a\u0011Iw\u001bi*\r\rc~";
      b[32] = ".Q\u00105-]:\fp6\u0011Y$\u0001\u0011\u007f)\u001f7\f\u0012G,\u0014=\tH\u007fj\u00070\np";
      b[33] = "\\4\u0017%T`\u000f.\u001a\"+jbt\f%\u0014:\\\"\u00104\u0017\n";
      b[34] = "7'r\u007fcS2fqx]uY)8|3]!ax\u007f'-";
      b[35] = ":F|\u000f\u0005\u0019'Q~1$!(\\=\r\u000e\u001d0\n>\\h";
      b[36] = "?T\u001f%\twoVU/df\u0004Y\u001cz_p?\b\u0019}\u0007\u000fmI\u000b/\u001b4<L\fwd";
      b[37] = "F|\u000bs:H\r+\u0015xTe$\u0013U89Y\u0006k\u001dx:Mv";
      b[38] = "\u0017\u0017.?6~DK(tNt9* =+y\u001e\u0016u$+$}";
      b[39] = "} 'zo'`7%Dm\u001fm,m8>bx`$6\u0002\">k$*mf7a D";
      b[40] = "7\u0007\u0007\u000b\u00179=\u0002\u001ePw\u0004Y\\I\\\u0019;!\u0014\t_\rKi]\u0015_\u00073!\u001d\u0016Kw%2\u0013BQ\u0005/7\n\u00191";
      b[41] = "\u0000\u0004>{%P\u0006\u00043-\u001brrkoqbS\\\u0000$m&G9";
      b[42] = "dy3OsH/.-D\u001de,\u0016m\u0004pY$n%DsMT";
      b[43] = "C|fsA\u001aHosu3@/b*t]\u001eQgkwZ ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, rD.class.getClassLoader());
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

      String var6 = d[var4];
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
            var12 = b(1641445927339474L, 0L);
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

      String var6 = d[var4];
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
            var23 = b(1641445927339474L, 0L);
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
            var23 = b(1641445927339474L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 206 && var8 != 'w' && var8 != 'q' && var8 != 203) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("a/rD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
