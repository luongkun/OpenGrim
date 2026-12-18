package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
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

public class Rv {
   private static final float l = 0.48F;
   private static final float C = 1.21F;
   private static final float F = 0.97F;
   private static final float p = 2.9F;
   private static final float w = 0.025F;
   private static final float b = 0.015F;
   private static final float o = 1000.0F;
   private final double Y;
   private final double r;
   private final double n;
   private final float O;
   private final float R;
   private final float D;
   private final float c;
   private final float J;
   private final float d;
   private final float e;
   private final int v;
   private final long g;
   private final long z;
   private final long A;
   private final long N;
   private final long a;
   private final float f;
   private final float M;
   private final float W;
   private final float k;
   private final float V;
   private final float T;
   private final float K;
   private final float j;
   private final float h;
   private final int u;
   private double y;
   private double I;
   private double Z;
   private double m;
   private double q;
   private double E;
   private long P;
   private static int X;
   private static final long i = odd.Tr(MethodHandles.lookup().lookupClass());
   private static final long[] s;
   private static final ConcurrentMap t;
   private static final Map x = new HashMap(13);
   private static final Object[] B = new Object[13];
   private static final String[] G = new String[13];

   public Rv(mz param1, mz param2, float param3, float param4, long param5, long param7, long param9, long param11, float param13, float param14, od param15) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Rv.i J
      // 003: ldc2_w 2232821508292
      // 006: lxor
      // 007: lstore 16
      // 009: lload 16
      // 00b: dup2
      // 00c: ldc2_w 102671585276858
      // 00f: lxor
      // 010: lstore 18
      // 012: dup2
      // 013: ldc2_w 43559306785880
      // 016: lxor
      // 017: lstore 20
      // 019: pop2
      // 01a: aload 0
      // 01b: invokespecial java/lang/Object.<init> ()V
      // 01e: aload 0
      // 01f: aload 1
      // 020: getfield a/mz.l D
      // 023: putfield a/Rv.Y D
      // 026: aload 0
      // 027: aload 1
      // 028: getfield a/mz.W D
      // 02b: putfield a/Rv.r D
      // 02e: aload 0
      // 02f: aload 1
      // 030: getfield a/mz.T D
      // 033: putfield a/Rv.n D
      // 036: aload 0
      // 037: aload 1
      // 038: getfield a/mz.l D
      // 03b: putfield a/Rv.y D
      // 03e: aload 0
      // 03f: aload 1
      // 040: getfield a/mz.W D
      // 043: putfield a/Rv.I D
      // 046: aload 0
      // 047: aload 1
      // 048: getfield a/mz.T D
      // 04b: putfield a/Rv.Z D
      // 04e: aload 0
      // 04f: aload 1
      // 050: getfield a/mz.l D
      // 053: putfield a/Rv.m D
      // 056: aload 0
      // 057: aload 1
      // 058: getfield a/mz.W D
      // 05b: putfield a/Rv.q D
      // 05e: aload 0
      // 05f: aload 1
      // 060: getfield a/mz.T D
      // 063: putfield a/Rv.E D
      // 066: aload 0
      // 067: aload 2
      // 068: getfield a/mz.l D
      // 06b: d2f
      // 06c: putfield a/Rv.O F
      // 06f: aload 0
      // 070: aload 2
      // 071: getfield a/mz.W D
      // 074: d2f
      // 075: putfield a/Rv.R F
      // 078: aload 0
      // 079: aload 2
      // 07a: getfield a/mz.T D
      // 07d: d2f
      // 07e: putfield a/Rv.D F
      // 081: aload 0
      // 082: fload 3
      // 083: putfield a/Rv.c F
      // 086: aload 0
      // 087: fload 4
      // 089: putfield a/Rv.J F
      // 08c: aload 0
      // 08d: fload 13
      // 08f: putfield a/Rv.d F
      // 092: aload 0
      // 093: fload 14
      // 095: putfield a/Rv.e F
      // 098: aload 0
      // 099: lload 5
      // 09b: putfield a/Rv.g J
      // 09e: aload 0
      // 09f: lload 7
      // 0a1: putfield a/Rv.z J
      // 0a4: ldc2_w 3023518942668351998
      // 0a7: lload 16
      // 0a9: invokedynamic G (JJ)I bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: aload 0
      // 0af: lload 9
      // 0b1: putfield a/Rv.A J
      // 0b4: aload 0
      // 0b5: lload 11
      // 0b7: putfield a/Rv.N J
      // 0ba: aload 0
      // 0bb: aload 15
      // 0bd: invokevirtual a/od.m ()I
      // 0c0: sipush 14263
      // 0c3: ldc2_w 5694155590281074549
      // 0c6: lload 16
      // 0c8: lxor
      // 0c9: invokedynamic k (IJ)I bsm=a/Rv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: iand
      // 0cf: putfield a/Rv.v I
      // 0d2: aload 0
      // 0d3: invokestatic java/lang/System.currentTimeMillis ()J
      // 0d6: putfield a/Rv.a J
      // 0d9: aload 0
      // 0da: ldc 0.48
      // 0dc: ldc 1.21
      // 0de: lload 18
      // 0e0: bipush 3
      // 0e1: anewarray 4
      // 0e4: dup_x2
      // 0e5: dup_x2
      // 0e6: pop
      // 0e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ea: bipush 2
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f2: bipush 1
      // 0f3: swap
      // 0f4: aastore
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0fa: bipush 0
      // 0fb: swap
      // 0fc: aastore
      // 0fd: invokestatic a/Rv.r ([Ljava/lang/Object;)F
      // 100: putfield a/Rv.f F
      // 103: aload 0
      // 104: ldc 0.48
      // 106: ldc 1.21
      // 108: lload 18
      // 10a: bipush 3
      // 10b: anewarray 4
      // 10e: dup_x2
      // 10f: dup_x2
      // 110: pop
      // 111: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 114: bipush 2
      // 115: swap
      // 116: aastore
      // 117: dup_x1
      // 118: swap
      // 119: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 11c: bipush 1
      // 11d: swap
      // 11e: aastore
      // 11f: dup_x1
      // 120: swap
      // 121: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 124: bipush 0
      // 125: swap
      // 126: aastore
      // 127: invokestatic a/Rv.r ([Ljava/lang/Object;)F
      // 12a: putfield a/Rv.M F
      // 12d: aload 0
      // 12e: ldc 0.48
      // 130: ldc 1.21
      // 132: lload 18
      // 134: bipush 3
      // 135: anewarray 4
      // 138: dup_x2
      // 139: dup_x2
      // 13a: pop
      // 13b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13e: bipush 2
      // 13f: swap
      // 140: aastore
      // 141: dup_x1
      // 142: swap
      // 143: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 146: bipush 1
      // 147: swap
      // 148: aastore
      // 149: dup_x1
      // 14a: swap
      // 14b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 14e: bipush 0
      // 14f: swap
      // 150: aastore
      // 151: invokestatic a/Rv.r ([Ljava/lang/Object;)F
      // 154: putfield a/Rv.W F
      // 157: istore 22
      // 159: aload 0
      // 15a: ldc 0.97
      // 15c: ldc 2.9
      // 15e: lload 18
      // 160: bipush 3
      // 161: anewarray 4
      // 164: dup_x2
      // 165: dup_x2
      // 166: pop
      // 167: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16a: bipush 2
      // 16b: swap
      // 16c: aastore
      // 16d: dup_x1
      // 16e: swap
      // 16f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 172: bipush 1
      // 173: swap
      // 174: aastore
      // 175: dup_x1
      // 176: swap
      // 177: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17a: bipush 0
      // 17b: swap
      // 17c: aastore
      // 17d: invokestatic a/Rv.r ([Ljava/lang/Object;)F
      // 180: putfield a/Rv.k F
      // 183: aload 0
      // 184: ldc 0.97
      // 186: ldc 2.9
      // 188: lload 18
      // 18a: bipush 3
      // 18b: anewarray 4
      // 18e: dup_x2
      // 18f: dup_x2
      // 190: pop
      // 191: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 194: bipush 2
      // 195: swap
      // 196: aastore
      // 197: dup_x1
      // 198: swap
      // 199: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 19c: bipush 1
      // 19d: swap
      // 19e: aastore
      // 19f: dup_x1
      // 1a0: swap
      // 1a1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1a4: bipush 0
      // 1a5: swap
      // 1a6: aastore
      // 1a7: invokestatic a/Rv.r ([Ljava/lang/Object;)F
      // 1aa: putfield a/Rv.V F
      // 1ad: aload 0
      // 1ae: ldc 0.97
      // 1b0: ldc 2.9
      // 1b2: lload 18
      // 1b4: bipush 3
      // 1b5: anewarray 4
      // 1b8: dup_x2
      // 1b9: dup_x2
      // 1ba: pop
      // 1bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1be: bipush 2
      // 1bf: swap
      // 1c0: aastore
      // 1c1: dup_x1
      // 1c2: swap
      // 1c3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1c6: bipush 1
      // 1c7: swap
      // 1c8: aastore
      // 1c9: dup_x1
      // 1ca: swap
      // 1cb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1ce: bipush 0
      // 1cf: swap
      // 1d0: aastore
      // 1d1: invokestatic a/Rv.r ([Ljava/lang/Object;)F
      // 1d4: putfield a/Rv.T F
      // 1d7: aload 0
      // 1d8: fconst_0
      // 1d9: ldc 6.2831855
      // 1db: lload 20
      // 1dd: bipush 3
      // 1de: anewarray 4
      // 1e1: dup_x2
      // 1e2: dup_x2
      // 1e3: pop
      // 1e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e7: bipush 2
      // 1e8: swap
      // 1e9: aastore
      // 1ea: dup_x1
      // 1eb: swap
      // 1ec: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1ef: bipush 1
      // 1f0: swap
      // 1f1: aastore
      // 1f2: dup_x1
      // 1f3: swap
      // 1f4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1f7: bipush 0
      // 1f8: swap
      // 1f9: aastore
      // 1fa: invokestatic a/Rv.q ([Ljava/lang/Object;)F
      // 1fd: putfield a/Rv.K F
      // 200: aload 0
      // 201: fconst_0
      // 202: ldc 6.2831855
      // 204: lload 20
      // 206: bipush 3
      // 207: anewarray 4
      // 20a: dup_x2
      // 20b: dup_x2
      // 20c: pop
      // 20d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 210: bipush 2
      // 211: swap
      // 212: aastore
      // 213: dup_x1
      // 214: swap
      // 215: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 218: bipush 1
      // 219: swap
      // 21a: aastore
      // 21b: dup_x1
      // 21c: swap
      // 21d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 220: bipush 0
      // 221: swap
      // 222: aastore
      // 223: invokestatic a/Rv.q ([Ljava/lang/Object;)F
      // 226: putfield a/Rv.j F
      // 229: aload 0
      // 22a: fconst_0
      // 22b: ldc 6.2831855
      // 22d: lload 20
      // 22f: bipush 3
      // 230: anewarray 4
      // 233: dup_x2
      // 234: dup_x2
      // 235: pop
      // 236: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 239: bipush 2
      // 23a: swap
      // 23b: aastore
      // 23c: dup_x1
      // 23d: swap
      // 23e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 241: bipush 1
      // 242: swap
      // 243: aastore
      // 244: dup_x1
      // 245: swap
      // 246: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 249: bipush 0
      // 24a: swap
      // 24b: aastore
      // 24c: invokestatic a/Rv.q ([Ljava/lang/Object;)F
      // 24f: putfield a/Rv.h F
      // 252: aload 0
      // 253: invokestatic a/sO.b ()I
      // 256: putfield a/Rv.u I
      // 259: iload 22
      // 25b: ifeq 293
      // 25e: ldc2_w 3023975326831517144
      // 261: lload 16
      // 263: invokedynamic G (JJ)Z bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: ifeq 288
      // 26b: goto 279
      // 26e: ldc2_w 3023747832087735082
      // 271: lload 16
      // 273: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: athrow
      // 279: bipush 0
      // 27a: goto 289
      // 27d: ldc2_w 3023747832087735082
      // 280: lload 16
      // 282: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: athrow
      // 288: bipush 1
      // 289: ldc2_w 3023819971739868428
      // 28c: lload 16
      // 28e: invokedynamic G (ZJJ)V bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: return
      // try (189 -> 360): 361 a/Pl
      // try (356 -> 367): 367 a/Pl
   }

   private static float r(Object[] var0) {
      long var1 = (Long)var0[2];
      float var4 = (Float)var0[1];
      float var3 = (Float)var0[0];
      var1 = i ^ var1;
      long var5 = var1 ^ 67394380285650L;
      Object[] var10005 = new Object[]{null, null, var5};
      var10005[1] = var4;
      var10005[0] = var3;
      return (float) (Math.PI * 2) / q(var10005);
   }

   public static float a(double param0, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Rv.i J
      // 03: ldc2_w 77210178955313
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 7566973815593356575
      // 0c: lload 4
      // 0e: invokedynamic G (JJ)I bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 6
      // 15: dload 2
      // 16: iload 6
      // 18: ifeq 46
      // 1b: ldc2_w 1.0E-4
      // 1e: dcmpl
      // 1f: ifle 4a
      // 22: goto 30
      // 25: ldc2_w 7567110184144743391
      // 28: lload 4
      // 2a: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: dload 0
      // 31: dload 2
      // 32: ddiv
      // 33: dconst_0
      // 34: dconst_1
      // 35: invokestatic java/lang/Math.clamp (DDD)D
      // 38: goto 46
      // 3b: ldc2_w 7567110184144743391
      // 3e: lload 4
      // 40: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: d2f
      // 47: goto 4c
      // 4a: ldc 0.5
      // 4c: freturn
      // try (8 -> 14): 15 a/Pl
      // try (11 -> 25): 26 a/Pl
   }

   public static void n(List<Rv> param0, long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Rv.i J
      // 03: ldc2_w 45429242653900
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 127208944666156
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: aload 0
      // 12: invokeinterface java/util/List.size ()I 1
      // 17: istore 8
      // 19: ldc2_w -5909243886944187934
      // 1c: lload 3
      // 1d: invokedynamic G (JJ)I bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: bipush 0
      // 23: istore 9
      // 25: bipush 0
      // 26: istore 10
      // 28: istore 7
      // 2a: iload 10
      // 2c: iload 8
      // 2e: if_icmpge a6
      // 31: aload 0
      // 32: iload 10
      // 34: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 39: checkcast a/Rv
      // 3c: astore 11
      // 3e: iload 7
      // 40: ifeq c9
      // 43: iload 7
      // 45: ifeq a1
      // 48: goto 55
      // 4b: ldc2_w -5909098780818084062
      // 4e: lload 3
      // 4f: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 11
      // 57: lload 1
      // 58: lload 5
      // 5a: bipush 2
      // 5b: anewarray 4
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 1
      // 65: swap
      // 66: aastore
      // 67: dup_x2
      // 68: dup_x2
      // 69: pop
      // 6a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6d: bipush 0
      // 6e: swap
      // 6f: aastore
      // 70: invokevirtual a/Rv.m ([Ljava/lang/Object;)Z
      // 73: ifne 9e
      // 76: goto 83
      // 79: ldc2_w -5909098780818084062
      // 7c: lload 3
      // 7d: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: aload 0
      // 84: iload 9
      // 86: iinc 9 1
      // 89: aload 11
      // 8b: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
      // 90: pop
      // 91: goto 9e
      // 94: ldc2_w -5909098780818084062
      // 97: lload 3
      // 98: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: athrow
      // 9e: iinc 10 1
      // a1: iload 7
      // a3: ifne 2a
      // a6: iload 9
      // a8: iload 8
      // aa: if_icmpge c9
      // ad: aload 0
      // ae: iload 9
      // b0: iload 8
      // b2: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
      // b7: invokeinterface java/util/List.clear ()V 1
      // bc: goto c9
      // bf: ldc2_w -5909098780818084062
      // c2: lload 3
      // c3: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: athrow
      // c9: return
      // try (29 -> 33): 34 a/Pl
      // try (31 -> 59): 60 a/Pl
      // try (38 -> 70): 71 a/Pl
      // try (78 -> 86): 87 a/Pl
   }

   private boolean m(Object[] param1) {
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
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: pop
      // 017: getstatic a/Rv.i J
      // 01a: lload 4
      // 01c: lxor
      // 01d: lstore 4
      // 01f: aload 0
      // 020: aload 0
      // 021: getfield a/Rv.y D
      // 024: putfield a/Rv.m D
      // 027: ldc2_w 7701627219546548970
      // 02a: lload 4
      // 02c: invokedynamic G (JJ)I bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: aload 0
      // 032: aload 0
      // 033: getfield a/Rv.I D
      // 036: putfield a/Rv.q D
      // 039: aload 0
      // 03a: aload 0
      // 03b: getfield a/Rv.Z D
      // 03e: putfield a/Rv.E D
      // 041: istore 6
      // 043: aload 0
      // 044: lload 2
      // 045: aload 0
      // 046: getfield a/Rv.a J
      // 049: lsub
      // 04a: putfield a/Rv.P J
      // 04d: aload 0
      // 04e: getfield a/Rv.P J
      // 051: l2f
      // 052: ldc 1000.0
      // 054: fdiv
      // 055: fstore 7
      // 057: aload 0
      // 058: iload 6
      // 05a: ifne 085
      // 05d: getfield a/Rv.P J
      // 060: aload 0
      // 061: getfield a/Rv.g J
      // 064: lcmp
      // 065: ifge 099
      // 068: goto 076
      // 06b: ldc2_w 7701891978905397310
      // 06e: lload 4
      // 070: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: aload 0
      // 077: goto 085
      // 07a: ldc2_w 7701891978905397310
      // 07d: lload 4
      // 07f: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: getfield a/Rv.u I
      // 088: aload 0
      // 089: getfield a/Rv.P J
      // 08c: l2f
      // 08d: aload 0
      // 08e: getfield a/Rv.g J
      // 091: l2f
      // 092: fdiv
      // 093: invokestatic a/sO.Q (IF)F
      // 096: goto 09a
      // 099: fconst_0
      // 09a: fstore 8
      // 09c: fload 8
      // 09e: aload 0
      // 09f: getfield a/Rv.c F
      // 0a2: fmul
      // 0a3: fstore 9
      // 0a5: fload 8
      // 0a7: ldc_w 0.15
      // 0aa: fmul
      // 0ab: fstore 10
      // 0ad: aload 0
      // 0ae: fload 7
      // 0b0: aload 0
      // 0b1: getfield a/Rv.f F
      // 0b4: aload 0
      // 0b5: getfield a/Rv.k F
      // 0b8: aload 0
      // 0b9: getfield a/Rv.K F
      // 0bc: bipush 4
      // 0bd: anewarray 4
      // 0c0: dup_x1
      // 0c1: swap
      // 0c2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c5: bipush 3
      // 0c6: swap
      // 0c7: aastore
      // 0c8: dup_x1
      // 0c9: swap
      // 0ca: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0cd: bipush 2
      // 0ce: swap
      // 0cf: aastore
      // 0d0: dup_x1
      // 0d1: swap
      // 0d2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d5: bipush 1
      // 0d6: swap
      // 0d7: aastore
      // 0d8: dup_x1
      // 0d9: swap
      // 0da: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0dd: bipush 0
      // 0de: swap
      // 0df: aastore
      // 0e0: invokevirtual a/Rv.x ([Ljava/lang/Object;)F
      // 0e3: fstore 11
      // 0e5: aload 0
      // 0e6: fload 7
      // 0e8: aload 0
      // 0e9: getfield a/Rv.M F
      // 0ec: aload 0
      // 0ed: getfield a/Rv.V F
      // 0f0: aload 0
      // 0f1: getfield a/Rv.j F
      // 0f4: bipush 4
      // 0f5: anewarray 4
      // 0f8: dup_x1
      // 0f9: swap
      // 0fa: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0fd: bipush 3
      // 0fe: swap
      // 0ff: aastore
      // 100: dup_x1
      // 101: swap
      // 102: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 105: bipush 2
      // 106: swap
      // 107: aastore
      // 108: dup_x1
      // 109: swap
      // 10a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 10d: bipush 1
      // 10e: swap
      // 10f: aastore
      // 110: dup_x1
      // 111: swap
      // 112: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 115: bipush 0
      // 116: swap
      // 117: aastore
      // 118: invokevirtual a/Rv.x ([Ljava/lang/Object;)F
      // 11b: fstore 12
      // 11d: aload 0
      // 11e: fload 7
      // 120: aload 0
      // 121: getfield a/Rv.W F
      // 124: aload 0
      // 125: getfield a/Rv.T F
      // 128: aload 0
      // 129: getfield a/Rv.h F
      // 12c: bipush 4
      // 12d: anewarray 4
      // 130: dup_x1
      // 131: swap
      // 132: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 135: bipush 3
      // 136: swap
      // 137: aastore
      // 138: dup_x1
      // 139: swap
      // 13a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 13d: bipush 2
      // 13e: swap
      // 13f: aastore
      // 140: dup_x1
      // 141: swap
      // 142: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 145: bipush 1
      // 146: swap
      // 147: aastore
      // 148: dup_x1
      // 149: swap
      // 14a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 14d: bipush 0
      // 14e: swap
      // 14f: aastore
      // 150: invokevirtual a/Rv.x ([Ljava/lang/Object;)F
      // 153: fstore 13
      // 155: aload 0
      // 156: aload 0
      // 157: getfield a/Rv.Y D
      // 15a: aload 0
      // 15b: getfield a/Rv.O F
      // 15e: fload 9
      // 160: fmul
      // 161: f2d
      // 162: dadd
      // 163: fload 11
      // 165: f2d
      // 166: dadd
      // 167: putfield a/Rv.y D
      // 16a: aload 0
      // 16b: aload 0
      // 16c: getfield a/Rv.r D
      // 16f: aload 0
      // 170: getfield a/Rv.R F
      // 173: fload 9
      // 175: fmul
      // 176: f2d
      // 177: dadd
      // 178: fload 10
      // 17a: f2d
      // 17b: dadd
      // 17c: fload 12
      // 17e: f2d
      // 17f: dadd
      // 180: putfield a/Rv.I D
      // 183: aload 0
      // 184: aload 0
      // 185: getfield a/Rv.n D
      // 188: aload 0
      // 189: getfield a/Rv.D F
      // 18c: fload 9
      // 18e: fmul
      // 18f: f2d
      // 190: dadd
      // 191: fload 13
      // 193: f2d
      // 194: dadd
      // 195: putfield a/Rv.Z D
      // 198: aload 0
      // 199: getfield a/Rv.P J
      // 19c: aload 0
      // 19d: getfield a/Rv.N J
      // 1a0: lcmp
      // 1a1: iload 6
      // 1a3: ifne 1b8
      // 1a6: iflt 1bb
      // 1a9: goto 1b7
      // 1ac: ldc2_w 7701891978905397310
      // 1af: lload 4
      // 1b1: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: athrow
      // 1b7: bipush 1
      // 1b8: goto 1bc
      // 1bb: bipush 0
      // 1bc: ireturn
      // try (46 -> 54): 55 a/Pl
      // try (49 -> 60): 61 a/Pl
      // try (194 -> 244): 245 a/Pl
   }

   private float x(Object[] var1) {
      float var5 = (Float)var1[3];
      float var4 = (Float)var1[0];
      float var3 = (Float)var1[2];
      float var2 = (Float)var1[1];
      return sO.l(var4 * var2 + var5) * 0.025F + sO.l(var4 * var3 + var5 * 1.7F) * 0.015F;
   }

   public boolean h(eo param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Rv.i J
      // 03: ldc2_w 108512018627488
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 129050876614279
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w -5002985977284396390
      // 16: lload 4
      // 18: invokedynamic G (JJ)I bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: aload 0
      // 1e: lload 2
      // 1f: aload 0
      // 20: getfield a/Rv.a J
      // 23: lsub
      // 24: lload 6
      // 26: bipush 2
      // 27: anewarray 4
      // 2a: dup_x2
      // 2b: dup_x2
      // 2c: pop
      // 2d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30: bipush 1
      // 31: swap
      // 32: aastore
      // 33: dup_x2
      // 34: dup_x2
      // 35: pop
      // 36: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39: bipush 0
      // 3a: swap
      // 3b: aastore
      // 3c: invokevirtual a/Rv.Q ([Ljava/lang/Object;)F
      // 3f: fstore 9
      // 41: istore 8
      // 43: fload 9
      // 45: iload 8
      // 47: ifne 72
      // 4a: ldc_w 0.005
      // 4d: fcmpg
      // 4e: ifge 6c
      // 51: goto 5f
      // 54: ldc2_w -5002687648462473138
      // 57: lload 4
      // 59: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: bipush 0
      // 60: ireturn
      // 61: ldc2_w -5002687648462473138
      // 64: lload 4
      // 66: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 1
      // 6d: invokeinterface a/eo.u ()F 1
      // 72: fstore 10
      // 74: fload 10
      // 76: f2d
      // 77: aload 0
      // 78: getfield a/Rv.m D
      // 7b: aload 0
      // 7c: getfield a/Rv.y D
      // 7f: invokestatic a/wK.v (DDD)D
      // 82: dstore 11
      // 84: fload 10
      // 86: f2d
      // 87: aload 0
      // 88: getfield a/Rv.q D
      // 8b: aload 0
      // 8c: getfield a/Rv.I D
      // 8f: invokestatic a/wK.v (DDD)D
      // 92: dstore 13
      // 94: fload 10
      // 96: f2d
      // 97: aload 0
      // 98: getfield a/Rv.E D
      // 9b: aload 0
      // 9c: getfield a/Rv.Z D
      // 9f: invokestatic a/wK.v (DDD)D
      // a2: dstore 15
      // a4: aload 1
      // a5: dload 11
      // a7: dload 13
      // a9: dload 15
      // ab: aload 0
      // ac: getfield a/Rv.J F
      // af: invokeinterface a/eo.M (DDDF)Z 8
      // b4: iload 8
      // b6: ifne cb
      // b9: ifne ce
      // bc: goto ca
      // bf: ldc2_w -5002687648462473138
      // c2: lload 4
      // c4: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: athrow
      // ca: bipush 1
      // cb: goto cf
      // ce: bipush 0
      // cf: ireturn
      // try (38 -> 44): 45 a/Pl
      // try (41 -> 51): 51 a/Pl
      // try (82 -> 92): 93 a/Pl
   }

   public boolean c(ByteBuffer param1, eo param2, long param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/Rv.i J
      // 003: ldc2_w 75027889751081
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 92165053999374
      // 00f: lxor
      // 010: lstore 7
      // 012: pop2
      // 013: ldc2_w -4243718424164671225
      // 016: lload 5
      // 018: invokedynamic G (JJ)I bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: aload 0
      // 01e: lload 3
      // 01f: aload 0
      // 020: getfield a/Rv.a J
      // 023: lsub
      // 024: lload 7
      // 026: bipush 2
      // 027: anewarray 4
      // 02a: dup_x2
      // 02b: dup_x2
      // 02c: pop
      // 02d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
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
      // 03c: invokevirtual a/Rv.Q ([Ljava/lang/Object;)F
      // 03f: fstore 10
      // 041: istore 9
      // 043: fload 10
      // 045: iload 9
      // 047: ifeq 072
      // 04a: ldc_w 0.005
      // 04d: fcmpg
      // 04e: ifge 06c
      // 051: goto 05f
      // 054: ldc2_w -4243582054239991865
      // 057: lload 5
      // 059: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: bipush 0
      // 060: ireturn
      // 061: ldc2_w -4243582054239991865
      // 064: lload 5
      // 066: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 2
      // 06d: invokeinterface a/eo.u ()F 1
      // 072: fstore 11
      // 074: fload 11
      // 076: f2d
      // 077: aload 0
      // 078: getfield a/Rv.m D
      // 07b: aload 0
      // 07c: getfield a/Rv.y D
      // 07f: invokestatic a/wK.v (DDD)D
      // 082: dstore 12
      // 084: fload 11
      // 086: f2d
      // 087: aload 0
      // 088: getfield a/Rv.q D
      // 08b: aload 0
      // 08c: getfield a/Rv.I D
      // 08f: invokestatic a/wK.v (DDD)D
      // 092: dstore 14
      // 094: fload 11
      // 096: f2d
      // 097: aload 0
      // 098: getfield a/Rv.E D
      // 09b: aload 0
      // 09c: getfield a/Rv.Z D
      // 09f: invokestatic a/wK.v (DDD)D
      // 0a2: dstore 16
      // 0a4: aload 2
      // 0a5: dload 12
      // 0a7: dload 14
      // 0a9: dload 16
      // 0ab: aload 0
      // 0ac: getfield a/Rv.J F
      // 0af: invokeinterface a/eo.M (DDDF)Z 8
      // 0b4: iload 9
      // 0b6: ifeq 0f7
      // 0b9: ifeq 0d7
      // 0bc: goto 0ca
      // 0bf: ldc2_w -4243582054239991865
      // 0c2: lload 5
      // 0c4: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: bipush 0
      // 0cb: ireturn
      // 0cc: ldc2_w -4243582054239991865
      // 0cf: lload 5
      // 0d1: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: ldc_w 255.0
      // 0da: fload 10
      // 0dc: fmul
      // 0dd: invokestatic java/lang/Math.round (F)I
      // 0e0: sipush 14277
      // 0e3: ldc2_w 2156635088199154667
      // 0e6: lload 5
      // 0e8: lxor
      // 0e9: invokedynamic k (IJ)I bsm=a/Rv.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ishl
      // 0ef: aload 0
      // 0f0: getfield a/Rv.v I
      // 0f3: ior
      // 0f4: invokestatic a/Kf.w (I)I
      // 0f7: istore 18
      // 0f9: aload 2
      // 0fa: aload 1
      // 0fb: dload 12
      // 0fd: dload 14
      // 0ff: dload 16
      // 101: aload 0
      // 102: getfield a/Rv.J F
      // 105: ldc 0.5
      // 107: fmul
      // 108: aload 0
      // 109: getfield a/Rv.d F
      // 10c: aload 0
      // 10d: getfield a/Rv.e F
      // 110: iload 18
      // 112: invokeinterface a/eo.m (Ljava/nio/ByteBuffer;DDDFFFI)V 12
      // 117: bipush 1
      // 118: ireturn
      // try (38 -> 44): 45 a/Pl
      // try (41 -> 51): 51 a/Pl
      // try (82 -> 92): 93 a/Pl
      // try (91 -> 99): 99 a/Pl
   }

   private float Q(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: pop
      // 17: getstatic a/Rv.i J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: ldc2_w 7865220278100176173
      // 22: lload 4
      // 24: invokedynamic G (JJ)I bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: istore 6
      // 2b: lload 2
      // 2c: aload 0
      // 2d: iload 6
      // 2f: ifne 65
      // 32: getfield a/Rv.z J
      // 35: lcmp
      // 36: ifge 60
      // 39: goto 47
      // 3c: ldc2_w 7864922120806412281
      // 3f: lload 4
      // 41: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: lload 2
      // 48: l2f
      // 49: aload 0
      // 4a: getfield a/Rv.z J
      // 4d: l2f
      // 4e: fdiv
      // 4f: fstore 7
      // 51: fload 7
      // 53: fload 7
      // 55: fmul
      // 56: ldc_w 3.0
      // 59: fconst_2
      // 5a: fload 7
      // 5c: fmul
      // 5d: fsub
      // 5e: fmul
      // 5f: freturn
      // 60: aload 0
      // 61: getfield a/Rv.N J
      // 64: aload 0
      // 65: getfield a/Rv.A J
      // 68: lsub
      // 69: lstore 7
      // 6b: lload 2
      // 6c: aload 0
      // 6d: getfield a/Rv.A J
      // 70: iload 6
      // 72: ifne 97
      // 75: lcmp
      // 76: ifge 94
      // 79: goto 87
      // 7c: ldc2_w 7864922120806412281
      // 7f: lload 4
      // 81: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: fconst_1
      // 88: freturn
      // 89: ldc2_w 7864922120806412281
      // 8c: lload 4
      // 8e: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: lload 7
      // 96: lconst_0
      // 97: lcmp
      // 98: ifle c1
      // 9b: fconst_1
      // 9c: lload 2
      // 9d: aload 0
      // 9e: getfield a/Rv.A J
      // a1: lsub
      // a2: l2f
      // a3: lload 7
      // a5: l2f
      // a6: fdiv
      // a7: invokestatic java/lang/Math.min (FF)F
      // aa: fstore 9
      // ac: fconst_1
      // ad: fload 9
      // af: fsub
      // b0: fstore 10
      // b2: fload 10
      // b4: fload 10
      // b6: fmul
      // b7: ldc_w 3.0
      // ba: fconst_2
      // bb: fload 10
      // bd: fmul
      // be: fsub
      // bf: fmul
      // c0: freturn
      // c1: fconst_0
      // c2: freturn
      // try (22 -> 29): 30 a/Pl
      // try (57 -> 64): 65 a/Pl
      // try (62 -> 71): 71 a/Pl
   }

   private static float q(Object[] param0) {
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
      // 04: checkcast java/lang/Float
      // 07: invokevirtual java/lang/Float.floatValue ()F
      // 0a: fstore 3
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 1
      // 15: dup
      // 16: bipush 1
      // 17: aaload
      // 18: checkcast java/lang/Float
      // 1b: invokevirtual java/lang/Float.floatValue ()F
      // 1e: fstore 4
      // 20: pop
      // 21: getstatic a/Rv.i J
      // 24: lload 1
      // 25: lxor
      // 26: lstore 1
      // 27: ldc2_w -7161164850002184062
      // 2a: lload 1
      // 2b: invokedynamic G (JJ)I bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: istore 5
      // 32: fload 4
      // 34: iload 5
      // 36: ifeq 60
      // 39: fload 3
      // 3a: fcmpg
      // 3b: ifgt 57
      // 3e: goto 4b
      // 41: ldc2_w -7161037268416405950
      // 44: lload 1
      // 45: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: fload 3
      // 4c: freturn
      // 4d: ldc2_w -7161037268416405950
      // 50: lload 1
      // 51: invokedynamic G (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rv.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: fload 3
      // 58: f2d
      // 59: fload 4
      // 5b: f2d
      // 5c: invokestatic a/J1.P (DD)D
      // 5f: d2f
      // 60: freturn
      // try (28 -> 34): 35 a/Pl
      // try (31 -> 41): 41 a/Pl
   }

   public static void g(int var0) {
      X = var0;
   }

   public static int l() {
      return X;
   }

   public static int f() {
      int var0 = l();
      return var0 == 0 ? 114 : 0;
   }

   static {
      long var11 = i ^ 121608253582043L;
      a();
      b<"G">(0, -1447608810974149934L, var11);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "wjãàIï\u00878¶\u001cª¸\n¥N\u0006";
      int var5 = "wjãàIï\u00878¶\u001cª¸\n¥N\u0006".length();
      byte var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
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
         long var10004 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var14 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      s = var6;
      t = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2359;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = t.get(var14);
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
      long var5 = s[var3];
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
      Object[] var9 = (Object[])x.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            x.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Rv", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = t.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/Rv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (G[var4] != null) {
         return var4;
      }

      Object var5 = B[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 41;
         case 1 -> 47;
         case 2 -> 62;
         case 3 -> 46;
         case 4 -> 23;
         case 5 -> 18;
         case 6 -> 63;
         case 7 -> 15;
         case 8 -> 37;
         case 9 -> 28;
         case 10 -> 14;
         case 11 -> 44;
         case 12 -> 4;
         case 13 -> 33;
         case 14 -> 25;
         case 15 -> 59;
         case 16 -> 32;
         case 17 -> 31;
         case 18 -> 39;
         case 19 -> 11;
         case 20 -> 60;
         case 21 -> 5;
         case 22 -> 57;
         case 23 -> 49;
         case 24 -> 29;
         case 25 -> 45;
         case 26 -> 6;
         case 27 -> 19;
         case 28 -> 21;
         case 29 -> 17;
         case 30 -> 20;
         case 31 -> 10;
         case 32 -> 55;
         case 33 -> 36;
         case 34 -> 40;
         case 35 -> 9;
         case 36 -> 51;
         case 37 -> 38;
         case 38 -> 34;
         case 39 -> 42;
         case 40 -> 54;
         case 41 -> 7;
         case 42 -> 22;
         case 43 -> 30;
         case 44 -> 61;
         case 45 -> 3;
         case 46 -> 52;
         case 47 -> 27;
         case 48 -> 12;
         case 49 -> 50;
         case 50 -> 48;
         case 51 -> 56;
         case 52 -> 8;
         case 53 -> 35;
         case 54 -> 13;
         case 55 -> 0;
         case 56 -> 43;
         case 57 -> 1;
         case 58 -> 24;
         case 59 -> 58;
         case 60 -> 53;
         case 61 -> 2;
         case 62 -> 16;
         default -> 26;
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

      G[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      B[0] = "@\u00192\u000f";
      B[1] = "$\u000fnV";
      B[2] = int.class;
      G[2] = "java/lang/Integer";
      B[3] = void.class;
      G[3] = "java/lang/Void";
      B[4] = ":u@2";
      B[5] = boolean.class;
      G[5] = "java/lang/Boolean";
      B[6] = "r}\u007f\u0000\u0015\u001eyrnOt\u0010ryj\u0015";
      B[7] = "\u0011l\tbFxN>\f\u001f\u0012\u0000Dk^uM<C9N v";
      B[8] = "HM;V\u000em\u0017\u001f>+Q\u0015\u001dJlA\u0005)\u001a\u0018|\u0014>/I\t1PWjE\u0002}+";
      B[9] = "[W;V\u0019\u0007\u0004\u0005>+G\u007f\u000ePlA\u0012C\t\u0002|\u0014)";
      B[10] = "IN6\u0003\u0001y\u0000S<\u0000:1r\u0019%[\u0000.\u0000Zo\n\u0005IHL/ZA \r@$\u0016:";
      B[11] = "W_u6k\\\b\rpK2$J\u001c~-gK\u0003\f*K)Y\t\u0007s$`I]a";
      B[12] = "Fi\u00015e\"\u000ft\u000b6^r}>\u0012mdu\u000f}X<a\u0012";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = B[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(G[var4], false, Rv.class.getClassLoader());
            B[var4] = var5;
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
      Object var5 = B[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = G[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            B[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  B[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(480323130957685L, 0L);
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
      Object var5 = B[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = G[var4];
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
            B[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(480323130957685L, 0L);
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
                  B[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(480323130957685L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 217 && var8 != 'W' && var8 != 's' && var8 != 238) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)B[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'J') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)B[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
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
         throw new RuntimeException("a/Rv" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
