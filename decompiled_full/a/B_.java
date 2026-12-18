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

public class B_ {
   static final int E;
   private final O2[] F;
   private final aP[] S;
   private final vE b;
   private float m;
   private boolean q;
   private boolean T;
   private static final long a = odd.ud(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[13];
   private static final String[] g = new String[13];

   public B_() {
      long var1 = a ^ 31619181802696L;
      super();
      this.F = new O2[a<"o">(8992, 817992802836116050L ^ var1)];
      this.S = new aP[a<"o">(23417, 6524511280443492873L ^ var1)];
      this.b = new vE(0.0F, -1.0F);
   }

   void d(Object[] param1) {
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
      // 0c: getstatic a/B_.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 7333721795701557739
      // 15: lload 2
      // 16: invokedynamic þ (JJ)I bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: getfield a/B_.T Z
      // 21: iload 4
      // 23: ifne 38
      // 26: ifeq 37
      // 29: goto 36
      // 2c: ldc2_w 7333561622156452303
      // 2f: lload 2
      // 30: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: return
      // 37: bipush 0
      // 38: istore 5
      // 3a: iload 5
      // 3c: aload 0
      // 3d: getfield a/B_.F [La/O2;
      // 40: arraylength
      // 41: if_icmpge e1
      // 44: iload 4
      // 46: ifne f8
      // 49: new a/O2
      // 4c: dup
      // 4d: invokespecial a/O2.<init> ()V
      // 50: astore 6
      // 52: aload 6
      // 54: getfield a/O2.j La/vE;
      // 57: iload 5
      // 59: ineg
      // 5a: i2f
      // 5b: putfield a/vE.B F
      // 5e: aload 6
      // 60: getfield a/O2.u La/vE;
      // 63: iload 5
      // 65: ineg
      // 66: i2f
      // 67: putfield a/vE.B F
      // 6a: aload 6
      // 6c: iload 5
      // 6e: iload 4
      // 70: ifne 84
      // 73: ifne 87
      // 76: goto 83
      // 79: ldc2_w 7333561622156452303
      // 7c: lload 2
      // 7d: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: bipush 1
      // 84: goto 88
      // 87: bipush 0
      // 88: putfield a/O2.E Z
      // 8b: iload 4
      // 8d: lconst_1
      // 8e: lload 2
      // 8f: lcmp
      // 90: ifge de
      // 93: ifne dc
      // 96: aload 0
      // 97: getfield a/B_.F [La/O2;
      // 9a: iload 5
      // 9c: aload 6
      // 9e: aastore
      // 9f: iload 5
      // a1: ifle d9
      // a4: goto b1
      // a7: ldc2_w 7333561622156452303
      // aa: lload 2
      // ab: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: aload 0
      // b2: getfield a/B_.S [La/aP;
      // b5: iload 5
      // b7: bipush 1
      // b8: isub
      // b9: new a/aP
      // bc: dup
      // bd: aload 0
      // be: getfield a/B_.F [La/O2;
      // c1: iload 5
      // c3: bipush 1
      // c4: isub
      // c5: aaload
      // c6: aload 6
      // c8: invokespecial a/aP.<init> (La/O2;La/O2;)V
      // cb: aastore
      // cc: goto d9
      // cf: ldc2_w 7333561622156452303
      // d2: lload 2
      // d3: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8: athrow
      // d9: iinc 5 1
      // dc: iload 4
      // de: ifeq 3a
      // e1: lload 2
      // e2: lconst_1
      // e3: lcmp
      // e4: ifle f8
      // e7: aload 0
      // e8: sipush 14886
      // eb: ldc2_w 6227330167412405340
      // ee: lload 2
      // ef: lxor
      // f0: invokedynamic o (IJ)I bsm=a/B_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f5: putfield a/B_.T Z
      // f8: return
      // try (16 -> 21): 22 a/Pl
      // try (40 -> 57): 58 a/Pl
      // try (65 -> 79): 80 a/Pl
      // try (72 -> 100): 101 a/Pl
   }

   boolean o(Object[] var1) {
      return this.T;
   }

   O2 Q(Object[] var1) {
      int var2 = (Integer)var1[0];
      return this.F[var2];
   }

   boolean i(Object[] var1) {
      return this.q;
   }

   void R(Object[] var1) {
      this.q = (Boolean)var1[0];
   }

   void q(Object[] var1) {
      this.m = (Float)var1[0];
   }

   void A(Object[] var1) {
      vE var2 = (vE)var1[0];
      this.b.z = var2.z;
      this.b.B = var2.B;
   }

   void W(Object[] var1) {
      vE var2 = (vE)var1[0];
      O2 var3 = this.F[0];
      var3.u.O(new Object[]{var3.j});
      var3.j.z = var3.j.z + var2.z;
      var3.j.B = var3.j.B + var2.B;
   }

   void e(Object[] param1) {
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
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/B_.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 107690505425049
      // 017: lxor
      // 018: lstore 4
      // 01a: dup2
      // 01b: ldc2_w 99389555259205
      // 01e: lxor
      // 01f: lstore 6
      // 021: pop2
      // 022: ldc2_w -5872254933928836436
      // 025: lload 2
      // 026: invokedynamic þ (JJ)I bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: ldc 0.05
      // 02d: fstore 9
      // 02f: aload 0
      // 030: getfield a/B_.b La/vE;
      // 033: bipush 0
      // 034: anewarray 4
      // 037: invokevirtual a/vE.o ([Ljava/lang/Object;)La/vE;
      // 03a: aload 0
      // 03b: getfield a/B_.m F
      // 03e: fload 9
      // 040: fmul
      // 041: bipush 1
      // 042: anewarray 4
      // 045: dup_x1
      // 046: swap
      // 047: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 04a: bipush 0
      // 04b: swap
      // 04c: aastore
      // 04d: invokevirtual a/vE.b ([Ljava/lang/Object;)La/vE;
      // 050: astore 10
      // 052: aload 0
      // 053: getfield a/B_.F [La/O2;
      // 056: astore 11
      // 058: aload 11
      // 05a: arraylength
      // 05b: istore 12
      // 05d: istore 8
      // 05f: bipush 0
      // 060: istore 13
      // 062: iload 13
      // 064: iload 12
      // 066: if_icmpge 0f3
      // 069: aload 11
      // 06b: iload 13
      // 06d: iload 8
      // 06f: ifne 0fe
      // 072: aaload
      // 073: astore 14
      // 075: lload 2
      // 076: lconst_1
      // 077: lcmp
      // 078: ifle 080
      // 07b: iload 8
      // 07d: ifne 0d7
      // 080: aload 14
      // 082: lconst_0
      // 083: lload 2
      // 084: lcmp
      // 085: ifgt 0b5
      // 088: getfield a/O2.E Z
      // 08b: ifeq 0b3
      // 08e: goto 09b
      // 091: ldc2_w -5872384750099535224
      // 094: lload 2
      // 095: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: iload 8
      // 09d: lconst_0
      // 09e: lload 2
      // 09f: lcmp
      // 0a0: ifgt 0f0
      // 0a3: ifeq 0eb
      // 0a6: goto 0b3
      // 0a9: ldc2_w -5872384750099535224
      // 0ac: lload 2
      // 0ad: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: aload 14
      // 0b5: getfield a/O2.u La/vE;
      // 0b8: aload 14
      // 0ba: getfield a/O2.j La/vE;
      // 0bd: bipush 1
      // 0be: anewarray 4
      // 0c1: dup_x1
      // 0c2: swap
      // 0c3: bipush 0
      // 0c4: swap
      // 0c5: aastore
      // 0c6: invokevirtual a/vE.O ([Ljava/lang/Object;)La/vE;
      // 0c9: pop
      // 0ca: goto 0d7
      // 0cd: ldc2_w -5872384750099535224
      // 0d0: lload 2
      // 0d1: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: aload 14
      // 0d9: getfield a/O2.j La/vE;
      // 0dc: aload 10
      // 0de: bipush 1
      // 0df: anewarray 4
      // 0e2: dup_x1
      // 0e3: swap
      // 0e4: bipush 0
      // 0e5: swap
      // 0e6: aastore
      // 0e7: invokevirtual a/vE.A ([Ljava/lang/Object;)La/vE;
      // 0ea: pop
      // 0eb: iinc 13 1
      // 0ee: iload 8
      // 0f0: ifeq 062
      // 0f3: aload 0
      // 0f4: getfield a/B_.F [La/O2;
      // 0f7: lload 2
      // 0f8: lconst_0
      // 0f9: lcmp
      // 0fa: iflt 06b
      // 0fd: bipush 0
      // 0fe: aaload
      // 0ff: astore 11
      // 101: aload 0
      // 102: getfield a/B_.F [La/O2;
      // 105: astore 12
      // 107: aload 12
      // 109: arraylength
      // 10a: istore 13
      // 10c: bipush 0
      // 10d: istore 14
      // 10f: iload 14
      // 111: iload 13
      // 113: if_icmpge 1ae
      // 116: aload 12
      // 118: iload 14
      // 11a: aaload
      // 11b: astore 15
      // 11d: lconst_1
      // 11e: lload 2
      // 11f: lcmp
      // 120: ifge 1da
      // 123: iload 8
      // 125: ifne 1da
      // 128: iload 8
      // 12a: lconst_0
      // 12b: lload 2
      // 12c: lcmp
      // 12d: ifge 1ab
      // 130: ifne 1a9
      // 133: goto 140
      // 136: ldc2_w -5872384750099535224
      // 139: lload 2
      // 13a: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: aload 15
      // 142: aload 11
      // 144: if_acmpeq 1a6
      // 147: goto 154
      // 14a: ldc2_w -5872384750099535224
      // 14d: lload 2
      // 14e: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: aload 15
      // 156: iload 8
      // 158: ifne 198
      // 15b: goto 168
      // 15e: ldc2_w -5872384750099535224
      // 161: lload 2
      // 162: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: athrow
      // 168: getfield a/O2.j La/vE;
      // 16b: getfield a/vE.z F
      // 16e: aload 11
      // 170: getfield a/O2.j La/vE;
      // 173: getfield a/vE.z F
      // 176: fsub
      // 177: fconst_0
      // 178: fcmpl
      // 179: ifle 1a6
      // 17c: goto 189
      // 17f: ldc2_w -5872384750099535224
      // 182: lload 2
      // 183: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: aload 15
      // 18b: goto 198
      // 18e: ldc2_w -5872384750099535224
      // 191: lload 2
      // 192: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: getfield a/O2.j La/vE;
      // 19b: aload 11
      // 19d: getfield a/O2.j La/vE;
      // 1a0: getfield a/vE.z F
      // 1a3: putfield a/vE.z F
      // 1a6: iinc 14 1
      // 1a9: iload 8
      // 1ab: ifeq 10f
      // 1ae: aload 0
      // 1af: lload 6
      // 1b1: bipush 1
      // 1b2: anewarray 4
      // 1b5: dup_x2
      // 1b6: dup_x2
      // 1b7: pop
      // 1b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bb: bipush 0
      // 1bc: swap
      // 1bd: aastore
      // 1be: invokevirtual a/B_.g ([Ljava/lang/Object;)V
      // 1c1: lconst_0
      // 1c2: lload 2
      // 1c3: lcmp
      // 1c4: ifgt 1da
      // 1c7: aload 0
      // 1c8: lload 4
      // 1ca: bipush 1
      // 1cb: anewarray 4
      // 1ce: dup_x2
      // 1cf: dup_x2
      // 1d0: pop
      // 1d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d4: bipush 0
      // 1d5: swap
      // 1d6: aastore
      // 1d7: invokevirtual a/B_.Q ([Ljava/lang/Object;)V
      // 1da: ldc2_w -5872286971995671020
      // 1dd: lload 2
      // 1de: invokedynamic þ (JJ)Z bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: lload 2
      // 1e4: ldc2_w 6844797344981184537
      // 1e7: lcmp
      // 1e8: ifgt 1f3
      // 1eb: ifne 209
      // 1ee: iinc 8 1
      // 1f1: iload 8
      // 1f3: ldc2_w -5872565806685331671
      // 1f6: lload 2
      // 1f7: invokedynamic þ (IJJ)V bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: goto 209
      // 1ff: ldc2_w -5872384750099535224
      // 202: lload 2
      // 203: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: athrow
      // 209: return
      // try (68 -> 77): 78 a/Pl
      // try (70 -> 88): 89 a/Pl
      // try (82 -> 106): 107 a/Pl
      // try (154 -> 162): 163 a/Pl
      // try (156 -> 170): 171 a/Pl
      // try (167 -> 178): 179 a/Pl
      // try (175 -> 192): 193 a/Pl
      // try (183 -> 198): 199 a/Pl
      // try (239 -> 252): 253 a/Pl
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
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/B_.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 60015710691149
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w 6323513654279535596
      // 01e: lload 2
      // 01f: invokedynamic þ (JJ)I bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: ldc 5.0
      // 026: fstore 7
      // 028: istore 6
      // 02a: aload 0
      // 02b: getfield a/B_.F [La/O2;
      // 02e: arraylength
      // 02f: bipush 2
      // 030: isub
      // 031: istore 8
      // 033: iload 8
      // 035: bipush 1
      // 036: if_icmplt 1cd
      // 039: aload 0
      // 03a: getfield a/B_.F [La/O2;
      // 03d: iload 8
      // 03f: bipush 1
      // 040: isub
      // 041: aaload
      // 042: astore 9
      // 044: aload 0
      // 045: getfield a/B_.F [La/O2;
      // 048: iload 8
      // 04a: aaload
      // 04b: astore 10
      // 04d: aload 0
      // 04e: getfield a/B_.F [La/O2;
      // 051: iload 8
      // 053: bipush 1
      // 054: iadd
      // 055: aaload
      // 056: astore 11
      // 058: aload 0
      // 059: aload 10
      // 05b: getfield a/O2.j La/vE;
      // 05e: aload 9
      // 060: getfield a/O2.j La/vE;
      // 063: aload 11
      // 065: getfield a/O2.j La/vE;
      // 068: bipush 3
      // 069: anewarray 4
      // 06c: dup_x1
      // 06d: swap
      // 06e: bipush 2
      // 06f: swap
      // 070: aastore
      // 071: dup_x1
      // 072: swap
      // 073: bipush 1
      // 074: swap
      // 075: aastore
      // 076: dup_x1
      // 077: swap
      // 078: bipush 0
      // 079: swap
      // 07a: aastore
      // 07b: invokevirtual a/B_.M ([Ljava/lang/Object;)D
      // 07e: ldc2_w 57.2958
      // 081: dmul
      // 082: dstore 12
      // 084: dload 12
      // 086: lconst_0
      // 087: lload 2
      // 088: lcmp
      // 089: ifgt 0af
      // 08c: iload 6
      // 08e: ifne 0af
      // 091: ldc2_w 360.0
      // 094: dcmpl
      // 095: ifle 0ad
      // 098: goto 0a5
      // 09b: ldc2_w 6323392820999590856
      // 09e: lload 2
      // 09f: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: dload 12
      // 0a7: ldc2_w 360.0
      // 0aa: dsub
      // 0ab: dstore 12
      // 0ad: dload 12
      // 0af: iload 6
      // 0b1: ifne 0d5
      // 0b4: ldc2_w -360.0
      // 0b7: dcmpg
      // 0b8: ifge 0d0
      // 0bb: goto 0c8
      // 0be: ldc2_w 6323392820999590856
      // 0c1: lload 2
      // 0c2: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: dload 12
      // 0ca: ldc2_w 360.0
      // 0cd: dadd
      // 0ce: dstore 12
      // 0d0: dload 12
      // 0d2: invokestatic java/lang/Math.abs (D)D
      // 0d5: dstore 14
      // 0d7: dload 14
      // 0d9: ldc2_w 180.0
      // 0dc: lload 2
      // 0dd: lconst_1
      // 0de: lcmp
      // 0df: ifle 163
      // 0e2: fload 7
      // 0e4: f2d
      // 0e5: iload 6
      // 0e7: ifne 162
      // 0ea: dsub
      // 0eb: lload 2
      // 0ec: lconst_0
      // 0ed: lcmp
      // 0ee: ifle 15f
      // 0f1: dcmpg
      // 0f2: ifge 15a
      // 0f5: goto 102
      // 0f8: ldc2_w 6323392820999590856
      // 0fb: lload 2
      // 0fc: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: aload 11
      // 104: aload 0
      // 105: aload 10
      // 107: getfield a/O2.j La/vE;
      // 10a: lload 4
      // 10c: dup2_x1
      // 10d: pop2
      // 10e: aload 9
      // 110: getfield a/O2.j La/vE;
      // 113: dload 12
      // 115: ldc2_w 180.0
      // 118: fload 7
      // 11a: f2d
      // 11b: dsub
      // 11c: dconst_1
      // 11d: dadd
      // 11e: bipush 5
      // 11f: anewarray 4
      // 122: dup_x2
      // 123: dup_x2
      // 124: pop
      // 125: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 128: bipush 4
      // 129: swap
      // 12a: aastore
      // 12b: dup_x2
      // 12c: dup_x2
      // 12d: pop
      // 12e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 131: bipush 3
      // 132: swap
      // 133: aastore
      // 134: dup_x1
      // 135: swap
      // 136: bipush 2
      // 137: swap
      // 138: aastore
      // 139: dup_x1
      // 13a: swap
      // 13b: bipush 1
      // 13c: swap
      // 13d: aastore
      // 13e: dup_x2
      // 13f: dup_x2
      // 140: pop
      // 141: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 144: bipush 0
      // 145: swap
      // 146: aastore
      // 147: invokevirtual a/B_.Z ([Ljava/lang/Object;)La/vE;
      // 14a: putfield a/O2.j La/vE;
      // 14d: goto 15a
      // 150: ldc2_w 6323392820999590856
      // 153: lload 2
      // 154: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: dload 14
      // 15c: ldc2_w 180.0
      // 15f: fload 7
      // 161: f2d
      // 162: dadd
      // 163: dcmpl
      // 164: lconst_0
      // 165: lload 2
      // 166: lcmp
      // 167: ifge 1ca
      // 16a: ifle 1c5
      // 16d: aload 11
      // 16f: aload 0
      // 170: aload 10
      // 172: getfield a/O2.j La/vE;
      // 175: lload 4
      // 177: dup2_x1
      // 178: pop2
      // 179: aload 9
      // 17b: getfield a/O2.j La/vE;
      // 17e: dload 12
      // 180: ldc2_w 180.0
      // 183: fload 7
      // 185: f2d
      // 186: dadd
      // 187: dconst_1
      // 188: dsub
      // 189: bipush 5
      // 18a: anewarray 4
      // 18d: dup_x2
      // 18e: dup_x2
      // 18f: pop
      // 190: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 193: bipush 4
      // 194: swap
      // 195: aastore
      // 196: dup_x2
      // 197: dup_x2
      // 198: pop
      // 199: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 19c: bipush 3
      // 19d: swap
      // 19e: aastore
      // 19f: dup_x1
      // 1a0: swap
      // 1a1: bipush 2
      // 1a2: swap
      // 1a3: aastore
      // 1a4: dup_x1
      // 1a5: swap
      // 1a6: bipush 1
      // 1a7: swap
      // 1a8: aastore
      // 1a9: dup_x2
      // 1aa: dup_x2
      // 1ab: pop
      // 1ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1af: bipush 0
      // 1b0: swap
      // 1b1: aastore
      // 1b2: invokevirtual a/B_.Z ([Ljava/lang/Object;)La/vE;
      // 1b5: putfield a/O2.j La/vE;
      // 1b8: goto 1c5
      // 1bb: ldc2_w 6323392820999590856
      // 1be: lload 2
      // 1bf: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: athrow
      // 1c5: iinc 8 -1
      // 1c8: iload 6
      // 1ca: ifeq 033
      // 1cd: return
      // try (80 -> 90): 91 a/Pl
      // try (100 -> 105): 106 a/Pl
      // try (117 -> 134): 135 a/Pl
      // try (127 -> 190): 191 a/Pl
      // try (199 -> 257): 258 a/Pl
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
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic a/B_.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 109568201003235
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w -5756275702842713040
      // 01e: lload 2
      // 01f: invokedynamic þ (JJ)I bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: bipush 0
      // 025: istore 7
      // 027: istore 6
      // 029: iload 7
      // 02b: bipush 3
      // 02c: if_icmpge 1b3
      // 02f: aload 0
      // 030: iload 6
      // 032: ifne 1b4
      // 035: getfield a/B_.S [La/aP;
      // 038: arraylength
      // 039: bipush 1
      // 03a: isub
      // 03b: istore 8
      // 03d: iload 8
      // 03f: iflt 1a5
      // 042: aload 0
      // 043: getfield a/B_.S [La/aP;
      // 046: iload 8
      // 048: aaload
      // 049: astore 9
      // 04b: iload 6
      // 04d: lconst_1
      // 04e: lload 2
      // 04f: lcmp
      // 050: ifgt 1b0
      // 053: aload 9
      // 055: getfield a/aP.J0 La/O2;
      // 058: getfield a/O2.j La/vE;
      // 05b: bipush 0
      // 05c: anewarray 4
      // 05f: invokevirtual a/vE.o ([Ljava/lang/Object;)La/vE;
      // 062: aload 9
      // 064: getfield a/aP.J_ La/O2;
      // 067: getfield a/O2.j La/vE;
      // 06a: bipush 1
      // 06b: anewarray 4
      // 06e: dup_x1
      // 06f: swap
      // 070: bipush 0
      // 071: swap
      // 072: aastore
      // 073: invokevirtual a/vE.A ([Ljava/lang/Object;)La/vE;
      // 076: fconst_2
      // 077: bipush 1
      // 078: anewarray 4
      // 07b: dup_x1
      // 07c: swap
      // 07d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 080: bipush 0
      // 081: swap
      // 082: aastore
      // 083: invokevirtual a/vE.J ([Ljava/lang/Object;)La/vE;
      // 086: astore 10
      // 088: aload 9
      // 08a: getfield a/aP.J0 La/O2;
      // 08d: getfield a/O2.j La/vE;
      // 090: bipush 0
      // 091: anewarray 4
      // 094: invokevirtual a/vE.o ([Ljava/lang/Object;)La/vE;
      // 097: aload 9
      // 099: getfield a/aP.J_ La/O2;
      // 09c: getfield a/O2.j La/vE;
      // 09f: bipush 1
      // 0a0: anewarray 4
      // 0a3: dup_x1
      // 0a4: swap
      // 0a5: bipush 0
      // 0a6: swap
      // 0a7: aastore
      // 0a8: invokevirtual a/vE.e ([Ljava/lang/Object;)La/vE;
      // 0ab: lload 4
      // 0ad: bipush 1
      // 0ae: anewarray 4
      // 0b1: dup_x2
      // 0b2: dup_x2
      // 0b3: pop
      // 0b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b7: bipush 0
      // 0b8: swap
      // 0b9: aastore
      // 0ba: invokevirtual a/vE.z ([Ljava/lang/Object;)La/vE;
      // 0bd: astore 11
      // 0bf: ifne 1ae
      // 0c2: aload 9
      // 0c4: lconst_0
      // 0c5: lload 2
      // 0c6: lcmp
      // 0c7: ifgt 138
      // 0ca: iload 6
      // 0cc: ifne 138
      // 0cf: goto 0dc
      // 0d2: ldc2_w -5756427354635275244
      // 0d5: lload 2
      // 0d6: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: getfield a/aP.J0 La/O2;
      // 0df: getfield a/O2.E Z
      // 0e2: ifne 136
      // 0e5: goto 0f2
      // 0e8: ldc2_w -5756427354635275244
      // 0eb: lload 2
      // 0ec: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: aload 9
      // 0f4: getfield a/aP.J0 La/O2;
      // 0f7: aload 10
      // 0f9: bipush 0
      // 0fa: anewarray 4
      // 0fd: invokevirtual a/vE.o ([Ljava/lang/Object;)La/vE;
      // 100: aload 11
      // 102: bipush 0
      // 103: anewarray 4
      // 106: invokevirtual a/vE.o ([Ljava/lang/Object;)La/vE;
      // 109: ldc 0.5
      // 10b: bipush 1
      // 10c: anewarray 4
      // 10f: dup_x1
      // 110: swap
      // 111: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 114: bipush 0
      // 115: swap
      // 116: aastore
      // 117: invokevirtual a/vE.b ([Ljava/lang/Object;)La/vE;
      // 11a: bipush 1
      // 11b: anewarray 4
      // 11e: dup_x1
      // 11f: swap
      // 120: bipush 0
      // 121: swap
      // 122: aastore
      // 123: invokevirtual a/vE.A ([Ljava/lang/Object;)La/vE;
      // 126: putfield a/O2.j La/vE;
      // 129: goto 136
      // 12c: ldc2_w -5756427354635275244
      // 12f: lload 2
      // 130: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: aload 9
      // 138: iload 6
      // 13a: ifne 168
      // 13d: getfield a/aP.J_ La/O2;
      // 140: getfield a/O2.E Z
      // 143: lload 2
      // 144: lconst_0
      // 145: lcmp
      // 146: ifle 1a2
      // 149: ifne 19d
      // 14c: goto 159
      // 14f: ldc2_w -5756427354635275244
      // 152: lload 2
      // 153: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: aload 9
      // 15b: goto 168
      // 15e: ldc2_w -5756427354635275244
      // 161: lload 2
      // 162: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: athrow
      // 168: getfield a/aP.J_ La/O2;
      // 16b: aload 10
      // 16d: bipush 0
      // 16e: anewarray 4
      // 171: invokevirtual a/vE.o ([Ljava/lang/Object;)La/vE;
      // 174: aload 11
      // 176: bipush 0
      // 177: anewarray 4
      // 17a: invokevirtual a/vE.o ([Ljava/lang/Object;)La/vE;
      // 17d: ldc 0.5
      // 17f: bipush 1
      // 180: anewarray 4
      // 183: dup_x1
      // 184: swap
      // 185: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 188: bipush 0
      // 189: swap
      // 18a: aastore
      // 18b: invokevirtual a/vE.b ([Ljava/lang/Object;)La/vE;
      // 18e: bipush 1
      // 18f: anewarray 4
      // 192: dup_x1
      // 193: swap
      // 194: bipush 0
      // 195: swap
      // 196: aastore
      // 197: invokevirtual a/vE.e ([Ljava/lang/Object;)La/vE;
      // 19a: putfield a/O2.j La/vE;
      // 19d: iinc 8 -1
      // 1a0: iload 6
      // 1a2: ifeq 03d
      // 1a5: lconst_0
      // 1a6: lload 2
      // 1a7: lcmp
      // 1a8: ifgt 1ae
      // 1ab: iinc 7 1
      // 1ae: iload 6
      // 1b0: ifeq 029
      // 1b3: aload 0
      // 1b4: getfield a/B_.S [La/aP;
      // 1b7: astore 7
      // 1b9: aload 7
      // 1bb: arraylength
      // 1bc: istore 8
      // 1be: bipush 0
      // 1bf: istore 9
      // 1c1: iload 9
      // 1c3: iload 8
      // 1c5: if_icmpge 263
      // 1c8: aload 7
      // 1ca: iload 9
      // 1cc: aaload
      // 1cd: astore 10
      // 1cf: iload 6
      // 1d1: aload 10
      // 1d3: getfield a/aP.J0 La/O2;
      // 1d6: getfield a/O2.j La/vE;
      // 1d9: bipush 0
      // 1da: anewarray 4
      // 1dd: invokevirtual a/vE.o ([Ljava/lang/Object;)La/vE;
      // 1e0: aload 10
      // 1e2: getfield a/aP.J_ La/O2;
      // 1e5: getfield a/O2.j La/vE;
      // 1e8: bipush 1
      // 1e9: anewarray 4
      // 1ec: dup_x1
      // 1ed: swap
      // 1ee: bipush 0
      // 1ef: swap
      // 1f0: aastore
      // 1f1: invokevirtual a/vE.e ([Ljava/lang/Object;)La/vE;
      // 1f4: lload 4
      // 1f6: bipush 1
      // 1f7: anewarray 4
      // 1fa: dup_x2
      // 1fb: dup_x2
      // 1fc: pop
      // 1fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 200: bipush 0
      // 201: swap
      // 202: aastore
      // 203: invokevirtual a/vE.z ([Ljava/lang/Object;)La/vE;
      // 206: astore 11
      // 208: lconst_0
      // 209: lload 2
      // 20a: lcmp
      // 20b: ifgt 260
      // 20e: ifne 25e
      // 211: aload 10
      // 213: getfield a/aP.J_ La/O2;
      // 216: getfield a/O2.E Z
      // 219: ifne 25b
      // 21c: goto 229
      // 21f: ldc2_w -5756427354635275244
      // 222: lload 2
      // 223: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: athrow
      // 229: aload 10
      // 22b: getfield a/aP.J_ La/O2;
      // 22e: aload 10
      // 230: getfield a/aP.J0 La/O2;
      // 233: getfield a/O2.j La/vE;
      // 236: bipush 0
      // 237: anewarray 4
      // 23a: invokevirtual a/vE.o ([Ljava/lang/Object;)La/vE;
      // 23d: aload 11
      // 23f: bipush 1
      // 240: anewarray 4
      // 243: dup_x1
      // 244: swap
      // 245: bipush 0
      // 246: swap
      // 247: aastore
      // 248: invokevirtual a/vE.e ([Ljava/lang/Object;)La/vE;
      // 24b: putfield a/O2.j La/vE;
      // 24e: goto 25b
      // 251: ldc2_w -5756427354635275244
      // 254: lload 2
      // 255: invokedynamic þ (Ljava/lang/Object;JJ)La/Pl; bsm=a/B_.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: athrow
      // 25b: iinc 9 1
      // 25e: iload 6
      // 260: ifeq 1c1
      // 263: return
      // try (104 -> 112): 113 a/Pl
      // try (105 -> 120): 121 a/Pl
      // try (117 -> 154): 155 a/Pl
      // try (160 -> 169): 170 a/Pl
      // try (162 -> 175): 176 a/Pl
      // try (267 -> 272): 273 a/Pl
      // try (268 -> 295): 296 a/Pl
   }

   private vE Z(Object[] var1) {
      vE var8 = (vE)var1[2];
      long var6 = (Long)var1[0];
      double var2 = (Double)var1[3];
      double var4 = (Double)var1[4];
      vE var9 = (vE)var1[1];
      var6 = a ^ var6;
      double var11 = var4 / 57.2958;
      float var13 = var8.z - var9.z;
      int var10000 = b<"þ">(-4140605817986627892L, var6);
      float var14 = var8.B - var9.B;
      int var10 = var10000;

      label21: {
         label20: {
            try {
               var21 = var2;
               if (var10 == 0) {
                  break label21;
               }

               if (!(var2 < 0.0)) {
                  break label20;
               }
            } catch (Pl var19) {
               throw b<"þ">(var19, -4140648780513279360L, var6);
            }

            var11 *= -1.0;
         }

         var21 = Math.cos(var11);
      }

      double var15 = var21;
      double var17 = Math.sin(var11);
      return new vE((float)(var13 * var15 - var14 * var17 + var9.z), (float)(var13 * var17 + var14 * var15 + var9.B));
   }

   private double M(Object[] var1) {
      vE var4 = (vE)var1[1];
      vE var3 = (vE)var1[0];
      vE var2 = (vE)var1[2];
      return Math.atan2(var2.B - var3.B, var2.z - var3.z) - Math.atan2(var4.B - var3.B, var4.z - var3.z);
   }

   static {
      a();
      long var0 = a ^ 140309800503806L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "K\u0090\u009bmþ\u0013\u00148\u0002.\u0084ü):Fª";
      int var7 = "K\u0090\u009bmþ\u0013\u00148\u0002.\u0084ü):Fª".length();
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
                     c = var8;
                     d = new ConcurrentHashMap();
                     E = a<"o">(1374, var0 ^ 5534514194108999961L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "Ähà)\u0090\u009a(y,!â¢ÚNÝñ";
                  var7 = "Ähà)\u0090\u009a(y,!â¢ÚNÝñ".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27583;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = d.get(var14);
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
      long var5 = c[var3];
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
      Object[] var9 = (Object[])e.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/B_", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = d.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/B_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 41;
         case 1 -> 0;
         case 2 -> 62;
         case 3 -> 26;
         case 4 -> 36;
         case 5 -> 10;
         case 6 -> 32;
         case 7 -> 12;
         case 8 -> 58;
         case 9 -> 47;
         case 10 -> 23;
         case 11 -> 42;
         case 12 -> 8;
         case 13 -> 29;
         case 14 -> 4;
         case 15 -> 14;
         case 16 -> 6;
         case 17 -> 22;
         case 18 -> 17;
         case 19 -> 5;
         case 20 -> 60;
         case 21 -> 54;
         case 22 -> 35;
         case 23 -> 40;
         case 24 -> 3;
         case 25 -> 15;
         case 26 -> 19;
         case 27 -> 50;
         case 28 -> 31;
         case 29 -> 46;
         case 30 -> 59;
         case 31 -> 2;
         case 32 -> 33;
         case 33 -> 63;
         case 34 -> 53;
         case 35 -> 43;
         case 36 -> 61;
         case 37 -> 48;
         case 38 -> 52;
         case 39 -> 27;
         case 40 -> 21;
         case 41 -> 24;
         case 42 -> 30;
         case 43 -> 18;
         case 44 -> 55;
         case 45 -> 9;
         case 46 -> 39;
         case 47 -> 57;
         case 48 -> 44;
         case 49 -> 56;
         case 50 -> 20;
         case 51 -> 49;
         case 52 -> 7;
         case 53 -> 45;
         case 54 -> 13;
         case 55 -> 25;
         case 56 -> 11;
         case 57 -> 34;
         case 58 -> 38;
         case 59 -> 28;
         case 60 -> 51;
         case 61 -> 37;
         case 62 -> 1;
         default -> 16;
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
      f[0] = "m*\u001cL";
      f[1] = "c^ts";
      f[2] = "*4nA";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = "\u001f\u001b\t\u000e";
      f[5] = boolean.class;
      g[5] = "java/lang/Boolean";
      f[6] = void.class;
      g[6] = "java/lang/Void";
      f[7] = "\u0015;>/\u0002C\u001e4/`cM\u0015?+:";
      f[8] = "P\r,bo\u0017\f\u001c}a\u00052jG3{w\u0007R\u000e+kb{";
      f[9] = "\u00104j(=d\u00136&X,X\u001406:&?RlibEa\u0014i4;\"'H6lX";
      f[10] = "9D\u0013o2co^Y#KO\u0000\u001d\u001c.tedH]`w\u0002";
      f[11] = " ^ONMzvD\u0005\u00024F\u0019\u0007@\u000f\u000b|}R\u0001A\b\u001b";
      f[12] = "z1S\u0015(I,+\u0019YQkCh\\TnO'=\u001d\u001am(\u007f+\u001eL#\u0018;i\u0006\u0018Q";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, B_.class.getClassLoader());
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
            var12 = b(498873873314407L, 0L);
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(498873873314407L, 0L);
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
            var23 = b(498873873314407L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Z' && var8 != 250 && var8 != 'W' && var8 != 'U') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 254) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'W') {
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
         throw new RuntimeException("a/B_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
