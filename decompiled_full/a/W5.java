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
import java.util.Optional;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class W5 {
   public final double Z;
   public final double p;
   public final double c;
   public final double U;
   public final double I;
   public final double D;
   private static AY[] F;
   private static final long a = odd.rb(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[13];
   private static final String[] h = new String[13];

   public W5(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.Z = Math.min(var1, var7);
      this.p = Math.min(var3, var9);
      this.c = Math.min(var5, var11);
      this.U = Math.max(var1, var7);
      this.I = Math.max(var3, var9);
      this.D = Math.max(var5, var11);
   }

   public W5(wX var1) {
      this(var1.W(), var1.O(), var1.S(), var1.W() + 1, var1.O() + 1, var1.S() + 1);
   }

   public W5(mz var1, mz var2) {
      this(var1.l, var1.W, var1.T, var2.l, var2.W, var2.T);
   }

   public static W5 u(mz var0, double var1, double var3, double var5) {
      return new W5(var0.l - var1 / 2.0, var0.W - var3 / 2.0, var0.T - var5 / 2.0, var0.l + var1 / 2.0, var0.W + var3 / 2.0, var0.T + var5 / 2.0);
   }

   public double z(CU var1) {
      return var1.T(this.Z, this.p, this.c);
   }

   public double u(CU var1) {
      return var1.T(this.U, this.I, this.D);
   }

   public W5 g(mz var1) {
      return this.B(var1.l, var1.W, var1.T);
   }

   public W5 B(double param1, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/W5.a J
      // 003: ldc2_w 30586611816128
      // 006: lxor
      // 007: lstore 7
      // 009: aload 0
      // 00a: getfield a/W5.Z D
      // 00d: dstore 10
      // 00f: aload 0
      // 010: getfield a/W5.p D
      // 013: dstore 12
      // 015: aload 0
      // 016: getfield a/W5.c D
      // 019: dstore 14
      // 01b: aload 0
      // 01c: getfield a/W5.U D
      // 01f: dstore 16
      // 021: aload 0
      // 022: getfield a/W5.I D
      // 025: dstore 18
      // 027: ldc2_w -4060478319935886998
      // 02a: lload 7
      // 02c: invokedynamic A (JJ)[La/AY; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: aload 0
      // 032: getfield a/W5.D D
      // 035: dstore 20
      // 037: astore 9
      // 039: dload 1
      // 03a: aload 9
      // 03c: ifnonnull 093
      // 03f: dconst_0
      // 040: dcmpg
      // 041: ifge 092
      // 044: goto 052
      // 047: ldc2_w -4060401769420775882
      // 04a: lload 7
      // 04c: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: dload 10
      // 054: dload 1
      // 055: dadd
      // 056: dstore 10
      // 058: aload 9
      // 05a: ifnull 0b1
      // 05d: ldc2_w -4060496798200929619
      // 060: lload 7
      // 062: invokedynamic A (JJ)Z bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ifeq 087
      // 06a: goto 078
      // 06d: ldc2_w -4060401769420775882
      // 070: lload 7
      // 072: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: bipush 0
      // 079: goto 088
      // 07c: ldc2_w -4060401769420775882
      // 07f: lload 7
      // 081: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: bipush 1
      // 088: ldc2_w -4060340702324649178
      // 08b: lload 7
      // 08d: invokedynamic A (ZJJ)V bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: dload 1
      // 093: dconst_0
      // 094: aload 9
      // 096: ifnonnull 0c6
      // 099: dcmpl
      // 09a: ifle 0b1
      // 09d: goto 0ab
      // 0a0: ldc2_w -4060401769420775882
      // 0a3: lload 7
      // 0a5: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: dload 16
      // 0ad: dload 1
      // 0ae: dadd
      // 0af: dstore 16
      // 0b1: dload 3
      // 0b2: aload 9
      // 0b4: ifnonnull 0e4
      // 0b7: dconst_0
      // 0b8: goto 0c6
      // 0bb: ldc2_w -4060401769420775882
      // 0be: lload 7
      // 0c0: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: dcmpg
      // 0c7: ifge 0d5
      // 0ca: dload 12
      // 0cc: dload 3
      // 0cd: dadd
      // 0ce: dstore 12
      // 0d0: aload 9
      // 0d2: ifnull 102
      // 0d5: dload 3
      // 0d6: goto 0e4
      // 0d9: ldc2_w -4060401769420775882
      // 0dc: lload 7
      // 0de: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: dconst_0
      // 0e5: aload 9
      // 0e7: ifnonnull 118
      // 0ea: dcmpl
      // 0eb: ifle 102
      // 0ee: goto 0fc
      // 0f1: ldc2_w -4060401769420775882
      // 0f4: lload 7
      // 0f6: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: dload 18
      // 0fe: dload 3
      // 0ff: dadd
      // 100: dstore 18
      // 102: dload 5
      // 104: aload 9
      // 106: ifnonnull 138
      // 109: dconst_0
      // 10a: goto 118
      // 10d: ldc2_w -4060401769420775882
      // 110: lload 7
      // 112: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: dcmpg
      // 119: ifge 128
      // 11c: dload 14
      // 11e: dload 5
      // 120: dadd
      // 121: dstore 14
      // 123: aload 9
      // 125: ifnull 165
      // 128: dload 5
      // 12a: goto 138
      // 12d: ldc2_w -4060401769420775882
      // 130: lload 7
      // 132: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: athrow
      // 138: aload 9
      // 13a: ifnonnull 163
      // 13d: dconst_0
      // 13e: dcmpl
      // 13f: ifle 165
      // 142: goto 150
      // 145: ldc2_w -4060401769420775882
      // 148: lload 7
      // 14a: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: dload 20
      // 152: dload 5
      // 154: dadd
      // 155: goto 163
      // 158: ldc2_w -4060401769420775882
      // 15b: lload 7
      // 15d: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: dstore 20
      // 165: new a/W5
      // 168: dup
      // 169: dload 10
      // 16b: dload 12
      // 16d: dload 14
      // 16f: dload 16
      // 171: dload 18
      // 173: dload 20
      // 175: invokespecial a/W5.<init> (DDDDDD)V
      // 178: areturn
      // try (26 -> 32): 33 a/Pl
      // try (41 -> 47): 48 a/Pl
      // try (43 -> 54): 54 a/Pl
      // try (63 -> 68): 69 a/Pl
      // try (77 -> 81): 82 a/Pl
      // try (92 -> 95): 96 a/Pl
      // try (100 -> 105): 106 a/Pl
      // try (114 -> 118): 119 a/Pl
      // try (129 -> 132): 133 a/Pl
      // try (137 -> 142): 143 a/Pl
      // try (139 -> 150): 151 a/Pl
   }

   public W5 p(double var1, double var3, double var5) {
      return new W5(this.Z - var1, this.p - var3, this.c - var5, this.U + var1, this.I + var3, this.D + var5);
   }

   public W5 Y(double var1) {
      return this.p(var1, var1, var1);
   }

   public W5 X(double var1) {
      return this.Y(-var1);
   }

   public W5 a(W5 var1) {
      return new W5(
         Math.max(this.Z, var1.Z),
         Math.max(this.p, var1.p),
         Math.max(this.c, var1.c),
         Math.min(this.U, var1.U),
         Math.min(this.I, var1.I),
         Math.min(this.D, var1.D)
      );
   }

   public W5 Y(W5 var1) {
      return new W5(
         Math.min(this.Z, var1.Z),
         Math.min(this.p, var1.p),
         Math.min(this.c, var1.c),
         Math.max(this.U, var1.U),
         Math.max(this.I, var1.I),
         Math.max(this.D, var1.D)
      );
   }

   public W5 N(double var1, double var3, double var5) {
      return new W5(this.Z + var1, this.p + var3, this.c + var5, this.U + var1, this.I + var3, this.D + var5);
   }

   public W5 t(wX var1) {
      return new W5(this.Z + var1.W(), this.p + var1.O(), this.c + var1.S(), this.U + var1.W(), this.I + var1.O(), this.D + var1.S());
   }

   public W5 o(mz var1) {
      return this.N(var1.l, var1.W, var1.T);
   }

   public boolean r(W5 var1) {
      long var2 = a ^ 100886556849552L;
      long var4 = var2 ^ 8751658848987L;
      double var10001 = var1.Z;
      double var10002 = var1.p;
      double var10003 = var1.c;
      double var10004 = var1.U;
      double var10006 = var1.I;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var1.D};
      var10009[5] = var10006;
      var10009[4] = var4;
      var10009[3] = var10004;
      var10009[2] = var10003;
      var10009[1] = var10002;
      var10009[0] = var10001;
      return this.i(var10009);
   }

   public boolean m(wX var1) {
      long var2 = a ^ 112142838148297L;
      long var4 = var2 ^ 63542278376322L;
      double var10001 = var1.W();
      double var10002 = var1.O();
      double var10003 = var1.S();
      double var10004 = var1.W() + 1;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, (double)(var1.S() + 1)};
      var10009[5] = (double)(var1.O() + 1);
      var10009[4] = var4;
      var10009[3] = var10004;
      var10009[2] = var10003;
      var10009[1] = var10002;
      var10009[0] = var10001;
      return this.i(var10009);
   }

   private boolean i(Object[] param1) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 8
      // 00c: dup
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 10
      // 017: dup
      // 018: bipush 0
      // 019: aaload
      // 01a: checkcast java/lang/Double
      // 01d: invokevirtual java/lang/Double.doubleValue ()D
      // 020: dstore 2
      // 021: dup
      // 022: bipush 5
      // 023: aaload
      // 024: checkcast java/lang/Double
      // 027: invokevirtual java/lang/Double.doubleValue ()D
      // 02a: dstore 12
      // 02c: dup
      // 02d: bipush 1
      // 02e: aaload
      // 02f: checkcast java/lang/Double
      // 032: invokevirtual java/lang/Double.doubleValue ()D
      // 035: dstore 4
      // 037: dup
      // 038: bipush 2
      // 039: aaload
      // 03a: checkcast java/lang/Double
      // 03d: invokevirtual java/lang/Double.doubleValue ()D
      // 040: dstore 6
      // 042: dup
      // 043: bipush 6
      // 045: aaload
      // 046: checkcast java/lang/Double
      // 049: invokevirtual java/lang/Double.doubleValue ()D
      // 04c: dstore 14
      // 04e: pop
      // 04f: getstatic a/W5.a J
      // 052: lload 10
      // 054: lxor
      // 055: lstore 10
      // 057: ldc2_w 7442557205786020229
      // 05a: lload 10
      // 05c: invokedynamic A (JJ)[La/AY; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: astore 16
      // 063: aload 0
      // 064: aload 16
      // 066: ifnonnull 08f
      // 069: getfield a/W5.Z D
      // 06c: dload 8
      // 06e: dcmpg
      // 06f: ifge 173
      // 072: goto 080
      // 075: ldc2_w 7442620841862577881
      // 078: lload 10
      // 07a: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: aload 0
      // 081: goto 08f
      // 084: ldc2_w 7442620841862577881
      // 087: lload 10
      // 089: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 16
      // 091: ifnonnull 0b9
      // 094: getfield a/W5.U D
      // 097: dload 2
      // 098: dcmpl
      // 099: ifle 173
      // 09c: goto 0aa
      // 09f: ldc2_w 7442620841862577881
      // 0a2: lload 10
      // 0a4: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 0
      // 0ab: goto 0b9
      // 0ae: ldc2_w 7442620841862577881
      // 0b1: lload 10
      // 0b3: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: getfield a/W5.p D
      // 0bc: lload 10
      // 0be: ldc2_w 1401460334161124459
      // 0c1: lcmp
      // 0c2: ifge 0f0
      // 0c5: aload 16
      // 0c7: ifnonnull 0f0
      // 0ca: dload 12
      // 0cc: dcmpg
      // 0cd: ifge 173
      // 0d0: goto 0de
      // 0d3: ldc2_w 7442620841862577881
      // 0d6: lload 10
      // 0d8: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 0
      // 0df: getfield a/W5.I D
      // 0e2: goto 0f0
      // 0e5: ldc2_w 7442620841862577881
      // 0e8: lload 10
      // 0ea: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: dload 4
      // 0f2: lload 10
      // 0f4: ldc2_w 7056920167010994487
      // 0f7: lcmp
      // 0f8: ifgt 140
      // 0fb: aload 16
      // 0fd: ifnonnull 140
      // 100: dcmpl
      // 101: ifle 173
      // 104: goto 112
      // 107: ldc2_w 7442620841862577881
      // 10a: lload 10
      // 10c: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: aload 0
      // 113: lload 10
      // 115: lconst_1
      // 116: lcmp
      // 117: iflt 153
      // 11a: aload 16
      // 11c: ifnonnull 153
      // 11f: goto 12d
      // 122: ldc2_w 7442620841862577881
      // 125: lload 10
      // 127: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: getfield a/W5.c D
      // 130: dload 14
      // 132: goto 140
      // 135: ldc2_w 7442620841862577881
      // 138: lload 10
      // 13a: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: dcmpg
      // 141: ifge 173
      // 144: aload 0
      // 145: goto 153
      // 148: ldc2_w 7442620841862577881
      // 14b: lload 10
      // 14d: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: athrow
      // 153: getfield a/W5.D D
      // 156: dload 6
      // 158: dcmpl
      // 159: aload 16
      // 15b: ifnonnull 170
      // 15e: ifle 173
      // 161: goto 16f
      // 164: ldc2_w 7442620841862577881
      // 167: lload 10
      // 169: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: bipush 1
      // 170: goto 174
      // 173: bipush 0
      // 174: ireturn
      // try (52 -> 59): 60 a/Pl
      // try (55 -> 65): 66 a/Pl
      // try (70 -> 76): 77 a/Pl
      // try (72 -> 82): 83 a/Pl
      // try (87 -> 97): 98 a/Pl
      // try (94 -> 104): 105 a/Pl
      // try (109 -> 118): 119 a/Pl
      // try (116 -> 130): 131 a/Pl
      // try (123 -> 137): 138 a/Pl
      // try (142 -> 145): 146 a/Pl
      // try (150 -> 156): 157 a/Pl
   }

   public boolean r(mz var1) {
      return this.b(var1.l, var1.W, var1.T);
   }

   public boolean b(double param1, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/W5.a J
      // 003: ldc2_w 30792453121944
      // 006: lxor
      // 007: lstore 7
      // 009: ldc2_w -648993696828565454
      // 00c: lload 7
      // 00e: invokedynamic A (JJ)[La/AY; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 9
      // 015: dload 1
      // 016: aload 0
      // 017: getfield a/W5.Z D
      // 01a: aload 9
      // 01c: ifnonnull 057
      // 01f: dcmpl
      // 020: iflt 109
      // 023: goto 031
      // 026: ldc2_w -648929793918259346
      // 029: lload 7
      // 02b: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: athrow
      // 031: dload 1
      // 032: aload 9
      // 034: ifnonnull 06a
      // 037: goto 045
      // 03a: ldc2_w -648929793918259346
      // 03d: lload 7
      // 03f: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: athrow
      // 045: aload 0
      // 046: getfield a/W5.U D
      // 049: goto 057
      // 04c: ldc2_w -648929793918259346
      // 04f: lload 7
      // 051: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: dcmpg
      // 058: ifge 109
      // 05b: dload 3
      // 05c: goto 06a
      // 05f: ldc2_w -648929793918259346
      // 062: lload 7
      // 064: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: aload 0
      // 06b: getfield a/W5.p D
      // 06e: aload 9
      // 070: ifnonnull 098
      // 073: dcmpl
      // 074: iflt 109
      // 077: goto 085
      // 07a: ldc2_w -648929793918259346
      // 07d: lload 7
      // 07f: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: dload 3
      // 086: aload 0
      // 087: getfield a/W5.I D
      // 08a: goto 098
      // 08d: ldc2_w -648929793918259346
      // 090: lload 7
      // 092: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 9
      // 09a: ifnonnull 0c3
      // 09d: dcmpg
      // 09e: ifge 109
      // 0a1: goto 0af
      // 0a4: ldc2_w -648929793918259346
      // 0a7: lload 7
      // 0a9: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: dload 5
      // 0b1: aload 0
      // 0b2: getfield a/W5.c D
      // 0b5: goto 0c3
      // 0b8: ldc2_w -648929793918259346
      // 0bb: lload 7
      // 0bd: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 9
      // 0c5: ifnonnull 0ee
      // 0c8: dcmpl
      // 0c9: iflt 109
      // 0cc: goto 0da
      // 0cf: ldc2_w -648929793918259346
      // 0d2: lload 7
      // 0d4: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: dload 5
      // 0dc: aload 0
      // 0dd: getfield a/W5.D D
      // 0e0: goto 0ee
      // 0e3: ldc2_w -648929793918259346
      // 0e6: lload 7
      // 0e8: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: dcmpg
      // 0ef: aload 9
      // 0f1: ifnonnull 106
      // 0f4: ifge 109
      // 0f7: goto 105
      // 0fa: ldc2_w -648929793918259346
      // 0fd: lload 7
      // 0ff: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: bipush 1
      // 106: goto 10a
      // 109: bipush 0
      // 10a: ireturn
      // try (8 -> 15): 16 a/Pl
      // try (13 -> 23): 24 a/Pl
      // try (20 -> 30): 31 a/Pl
      // try (35 -> 38): 39 a/Pl
      // try (43 -> 49): 50 a/Pl
      // try (47 -> 57): 58 a/Pl
      // try (62 -> 66): 67 a/Pl
      // try (64 -> 74): 75 a/Pl
      // try (79 -> 83): 84 a/Pl
      // try (81 -> 91): 92 a/Pl
      // try (96 -> 100): 101 a/Pl
   }

   public double E() {
      return (this.r() + this.X() + this.w()) / 3.0;
   }

   public double r() {
      return this.U - this.Z;
   }

   public double X() {
      return this.I - this.p;
   }

   public double w() {
      return this.D - this.c;
   }

   public mz G() {
      return new mz(wK.v(0.5, this.Z, this.U), wK.v(0.5, this.p, this.I), wK.v(0.5, this.c, this.D));
   }

   public double h(mz var1) {
      double var2 = Math.max(Math.max(this.Z - var1.l, var1.l - this.U), 0.0);
      double var4 = Math.max(Math.max(this.p - var1.W, var1.W - this.I), 0.0);
      double var6 = Math.max(Math.max(this.c - var1.T, var1.T - this.D), 0.0);
      return wK.M(var2, var4, var6);
   }

   public Optional<mz> r(mz var1, mz var2) {
      long var3 = a ^ 38850917341794L;
      long var5 = var3 ^ 19502162762767L;
      Object[] var10006 = new Object[]{null, null, var1, var2, false};
      var10006[1] = var5;
      var10006[0] = this;
      double var7 = CFH.d(var10006);

      try {
         if (var7 >= 1.0) {
            return Optional.empty();
         }
      } catch (Pl var9) {
         throw b<"A">(var9, -8429411810002611564L, var3);
      }

      return Optional.of(var1.x(var7 * (var2.l - var1.l), var7 * (var2.W - var1.W), var7 * (var2.T - var1.T)));
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/W5.a J
      // 003: ldc2_w 24796374575436
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4047123252730074854
      // 00b: lload 2
      // 00c: invokedynamic A (JJ)[La/AY; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 4
      // 016: ifnonnull 037
      // 019: aload 1
      // 01a: if_acmpne 036
      // 01d: goto 02a
      // 020: ldc2_w 4047191553217028538
      // 023: lload 2
      // 024: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: athrow
      // 02a: bipush 1
      // 02b: ireturn
      // 02c: ldc2_w 4047191553217028538
      // 02f: lload 2
      // 030: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 1
      // 037: aload 4
      // 039: ifnonnull 05d
      // 03c: instanceof a/W5
      // 03f: ifeq 16d
      // 042: goto 04f
      // 045: ldc2_w 4047191553217028538
      // 048: lload 2
      // 049: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: aload 1
      // 050: goto 05d
      // 053: ldc2_w 4047191553217028538
      // 056: lload 2
      // 057: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: checkcast a/W5
      // 060: astore 5
      // 062: aload 5
      // 064: getfield a/W5.Z D
      // 067: aload 0
      // 068: aload 4
      // 06a: ifnonnull 096
      // 06d: getfield a/W5.Z D
      // 070: invokestatic java/lang/Double.compare (DD)I
      // 073: ifne 16d
      // 076: goto 083
      // 079: ldc2_w 4047191553217028538
      // 07c: lload 2
      // 07d: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 5
      // 085: getfield a/W5.p D
      // 088: aload 0
      // 089: goto 096
      // 08c: ldc2_w 4047191553217028538
      // 08f: lload 2
      // 090: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: getfield a/W5.p D
      // 099: aload 4
      // 09b: ifnonnull 0d9
      // 09e: invokestatic java/lang/Double.compare (DD)I
      // 0a1: ifne 16d
      // 0a4: goto 0b1
      // 0a7: ldc2_w 4047191553217028538
      // 0aa: lload 2
      // 0ab: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 5
      // 0b3: getfield a/W5.c D
      // 0b6: aload 0
      // 0b7: aload 4
      // 0b9: ifnonnull 104
      // 0bc: goto 0c9
      // 0bf: ldc2_w 4047191553217028538
      // 0c2: lload 2
      // 0c3: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: getfield a/W5.c D
      // 0cc: goto 0d9
      // 0cf: ldc2_w 4047191553217028538
      // 0d2: lload 2
      // 0d3: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: invokestatic java/lang/Double.compare (DD)I
      // 0dc: ifne 16d
      // 0df: aload 5
      // 0e1: aload 4
      // 0e3: ifnonnull 11c
      // 0e6: goto 0f3
      // 0e9: ldc2_w 4047191553217028538
      // 0ec: lload 2
      // 0ed: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: getfield a/W5.U D
      // 0f6: aload 0
      // 0f7: goto 104
      // 0fa: ldc2_w 4047191553217028538
      // 0fd: lload 2
      // 0fe: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: getfield a/W5.U D
      // 107: invokestatic java/lang/Double.compare (DD)I
      // 10a: ifne 16d
      // 10d: aload 5
      // 10f: goto 11c
      // 112: ldc2_w 4047191553217028538
      // 115: lload 2
      // 116: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: getfield a/W5.I D
      // 11f: aload 4
      // 121: ifnonnull 14d
      // 124: aload 0
      // 125: getfield a/W5.I D
      // 128: invokestatic java/lang/Double.compare (DD)I
      // 12b: ifne 16d
      // 12e: goto 13b
      // 131: ldc2_w 4047191553217028538
      // 134: lload 2
      // 135: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 5
      // 13d: getfield a/W5.D D
      // 140: goto 14d
      // 143: ldc2_w 4047191553217028538
      // 146: lload 2
      // 147: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: aload 0
      // 14e: getfield a/W5.D D
      // 151: invokestatic java/lang/Double.compare (DD)I
      // 154: aload 4
      // 156: ifnonnull 16a
      // 159: ifne 16d
      // 15c: goto 169
      // 15f: ldc2_w 4047191553217028538
      // 162: lload 2
      // 163: invokedynamic A (Ljava/lang/Object;JJ)La/Pl; bsm=a/W5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: athrow
      // 169: bipush 1
      // 16a: goto 16e
      // 16d: bipush 0
      // 16e: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
      // try (25 -> 29): 30 a/Pl
      // try (27 -> 35): 36 a/Pl
      // try (42 -> 50): 51 a/Pl
      // try (47 -> 58): 59 a/Pl
      // try (63 -> 68): 69 a/Pl
      // try (66 -> 78): 79 a/Pl
      // try (73 -> 84): 85 a/Pl
      // try (89 -> 94): 95 a/Pl
      // try (91 -> 101): 102 a/Pl
      // try (106 -> 110): 111 a/Pl
      // try (115 -> 122): 123 a/Pl
      // try (118 -> 129): 130 a/Pl
      // try (134 -> 140): 141 a/Pl
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 129627346584266L;
      int var3 = Double.hashCode(this.Z);
      var3 = (int)f * var3 + Double.hashCode(this.p);
      var3 = (int)f * var3 + Double.hashCode(this.c);
      var3 = (int)f * var3 + Double.hashCode(this.U);
      var3 = (int)f * var3 + Double.hashCode(this.I);
      return (int)f * var3 + Double.hashCode(this.D);
   }

   @Override
   public String toString() {
      long var1 = a ^ 66543379834676L;
      double var3 = this.D;
      double var5 = this.I;
      double var7 = this.U;
      double var9 = this.c;
      double var11 = this.p;
      double var13 = this.Z;
      return a<"s">(31949, 7267929511755065855L ^ var1)
         + var13
         + a<"s">(6791, 2231269063112314804L ^ var1)
         + var11
         + a<"s">(6791, 2231269063112314804L ^ var1)
         + var9
         + a<"s">(11102, 2477689657079201390L ^ var1)
         + var7
         + a<"s">(6791, 2231269063112314804L ^ var1)
         + var5
         + a<"s">(6791, 2231269063112314804L ^ var1)
         + var3
         + "]";
   }

   public static void x(AY[] var0) {
      F = var0;
   }

   public static AY[] v() {
      return F;
   }

   static {
      long var14 = a ^ 34089951987250L;
      a();
      b<"A">(null, -7542010726049625560L, var14);
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var14 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[3];
      int var10 = 0;
      String var9 = "y&,\u0082ñ)@=ö»6ÁBÞ°\u001d\u0010>\u0015øSèõêè÷Â[$ý¤\u00adB\u0010¬\u0094ð9yõ\u00ad8³Ì(\u0013/\u0090Óo";
      int var11 = "y&,\u0082ñ)@=ö»6ÁBÞ°\u001d\u0010>\u0015øSèõêè÷Â[$ý¤\u00adB\u0010¬\u0094ð9yõ\u00ad8³Ì(\u0013/\u0090Óo".length();
      char var8 = 16;
      int var7 = -1;

      while (true) {
         byte[] var13 = var5.doFinal(var9.substring(++var7, var7 + var8).getBytes("ISO-8859-1"));
         String var20 = a(var13).intern();
         byte var10001 = -1;
         var12[var10++] = var20;
         if ((var7 += var8) >= var11) {
            b = var12;
            d = new ConcurrentHashMap();
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -1917831512289198062L;
            byte[] var4 = var0.doFinal(
               new byte[]{
                  (byte)(var2 >>> 56),
                  (byte)(var2 >>> 48),
                  (byte)(var2 >>> 40),
                  (byte)(var2 >>> 32),
                  (byte)(var2 >>> 24),
                  (byte)(var2 >>> 16),
                  (byte)(var2 >>> 8),
                  (byte)var2
               }
            );
            long var23 = (var4[0] & 255L) << 56
               | (var4[1] & 255L) << 48
               | (var4[2] & 255L) << 40
               | (var4[3] & 255L) << 32
               | (var4[4] & 255L) << 24
               | (var4[5] & 255L) << 16
               | (var4[6] & 255L) << 8
               | var4[7] & 255L;
            var10001 = -1;
            f = var23;
            return;
         }

         var8 = var9.charAt(var7);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9058;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/W5", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
      if (var10000 == null) {
         var10000 = var13;
      }

      return (String)var10000;
   }

   private static String a(int var0, long var1, String var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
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
         throw new RuntimeException("a/W5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 10;
         case 1 -> 31;
         case 2 -> 45;
         case 3 -> 63;
         case 4 -> 36;
         case 5 -> 56;
         case 6 -> 15;
         case 7 -> 51;
         case 8 -> 61;
         case 9 -> 35;
         case 10 -> 37;
         case 11 -> 16;
         case 12 -> 9;
         case 13 -> 21;
         case 14 -> 32;
         case 15 -> 55;
         case 16 -> 59;
         case 17 -> 6;
         case 18 -> 26;
         case 19 -> 17;
         case 20 -> 3;
         case 21 -> 41;
         case 22 -> 27;
         case 23 -> 23;
         case 24 -> 57;
         case 25 -> 49;
         case 26 -> 22;
         case 27 -> 33;
         case 28 -> 20;
         case 29 -> 60;
         case 30 -> 11;
         case 31 -> 29;
         case 32 -> 42;
         case 33 -> 40;
         case 34 -> 25;
         case 35 -> 12;
         case 36 -> 50;
         case 37 -> 34;
         case 38 -> 39;
         case 39 -> 7;
         case 40 -> 28;
         case 41 -> 5;
         case 42 -> 62;
         case 43 -> 43;
         case 44 -> 19;
         case 45 -> 24;
         case 46 -> 14;
         case 47 -> 48;
         case 48 -> 8;
         case 49 -> 54;
         case 50 -> 52;
         case 51 -> 30;
         case 52 -> 4;
         case 53 -> 18;
         case 54 -> 38;
         case 55 -> 53;
         case 56 -> 46;
         case 57 -> 0;
         case 58 -> 47;
         case 59 -> 2;
         case 60 -> 58;
         case 61 -> 13;
         case 62 -> 1;
         default -> 44;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "\\$,\u0017";
      g[1] = "\u0010vQO";
      g[2] = "wNLN\u001bv\u0017";
      g[3] = "{j\u0015!";
      g[4] = boolean.class;
      h[4] = "java/lang/Boolean";
      g[5] = void.class;
      h[5] = "java/lang/Void";
      g[6] = "3\u00165\u0017g\u0000S";
      g[7] = "<\u0000B\"\u0019<7\u000fSmx2<\u0004W7";
      g[8] = "QK5\u001d?\t\\V%y87\n\r;\u0000)J_]:\u000bF";
      g[9] = "4dtOs2>fv\u0019\u0011\u0019\u000e:.L*!7b*\u0013zP";
      g[10] = "fz\u0012gm\nlx\u00101\u000f\u0010\\$Hd4\u0019e|L;dhg`I{d\u0014fgO~\u000f";
      g[11] = "#Ta\f\u000fk.Iqh\u001fU}Dx\u0005\u0015l+J,Xvl/F|\u000bO:!\u0012!h";
      g[12] = "\u001aG*V@C\u0017Z:2I}A\u0001$KV\u0000\u0014Q%@9F\u0002\u0004 YEG\u0005\u0002%2";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, W5.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(495839337439192L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = h[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(495839337439192L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(495839337439192L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 220 && var8 != 199 && var8 != 'n' && var8 != 'f') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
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
         throw new RuntimeException("a/W5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
