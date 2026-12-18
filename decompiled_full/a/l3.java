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

public class l3 {
   private static final double O;
   private double K;
   private double W;
   private double S;
   private double R;
   private lx u = lx.T;
   private double B;
   private double j;
   private double L;
   private double d;
   private @Nullable G4 r = G4.H;
   private double z;
   private double Q;
   private double Z;
   private @Nullable RA s;
   private double e;
   private boolean I;
   private @Nullable RA l;
   private @Nullable RA a;
   private double q;
   private static final long b = odd.Fq(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap f;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final ConcurrentMap i;
   private static final Map k;
   private static final Object[] m = new Object[7];
   private static final String[] n = new String[7];

   l3 Z(Object[] var1) {
      long var2 = (Long)var1[0];
      BU var4 = (BU)var1[1];
      var2 = b ^ var2;
      this.K = var4.s(new Object[0]);
      this.W = var4.a(new Object[0]);
      this.S = var4.D(new Object[0]);
      this.R = var4.N(new Object[0]);
      this.u = lx.T;
      this.T(new Object[]{G4.H});
      this.z = 0.0;
      this.Q = 1.5;
      this.Z = O;
      this.s = null;
      this.e = 0.0;
      this.I = (boolean)b<"t">(2516, 1725785758641878779L ^ var2);
      return this;
   }

   l3 k(Object[] var1) {
      l3 var2 = (l3)var1[0];
      this.K = var2.K;
      this.W = var2.W;
      this.S = var2.S;
      this.R = var2.R;
      this.u = var2.u;
      this.r = var2.r;
      this.B = var2.B;
      this.j = var2.j;
      this.L = var2.L;
      this.d = var2.d;
      this.z = var2.z;
      this.Q = var2.Q;
      this.Z = var2.Z;
      this.s = var2.s;
      this.e = var2.e;
      this.I = var2.I;
      this.l = var2.l;
      this.a = var2.a;
      this.q = var2.q;
      return this;
   }

   l3 t(Object[] var1) {
      long var2 = (Long)var1[0];
      yG var4 = (yG)var1[1];
      var2 = b ^ var2;
      this.K = var4.jL();
      this.W = var4.j8();
      this.S = var4.jw();
      this.R = var4.jC();
      this.u = var4.wf();
      this.T(new Object[]{var4._w()});
      this.z = var4.j4();
      this.Q = var4.jY();
      this.Z = var4.j7();
      this.s = var4._z();
      this.e = 0.0;
      this.I = (boolean)b<"t">(2516, 1725805582029663588L ^ var2);
      return this;
   }

   boolean U(Object[] var1) {
      long var2 = (Long)var1[1];
      FO var6 = (FO)var1[0];
      double var4 = (Double)var1[2];
      var2 = b ^ var2;
      long var7 = var2 ^ 29475563884085L;
      long var9 = var2 ^ 108473277482124L;
      String[] var11 = c<"C">(8418071555609280544L, var2);

      label43: {
         FO var10000;
         label38: {
            try {
               var10000 = var6;
               if (var11 != null) {
                  break label38;
               }

               if (var6 instanceof fI) {
                  break label43;
               }
            } catch (Pl var14) {
               throw c<"C">(var14, 8417850539731288196L, var2);
            }

            var10000 = var6;
         }

         label45: {
            try {
               boolean var17 = var10000 instanceof CEG;
               if (var11 != null) {
                  return var17;
               }

               if (var17) {
                  break label45;
               }
            } catch (Pl var13) {
               throw c<"C">(var13, 8417850539731288196L, var2);
            }

            return false;
         }

         CEG var16 = (CEG)var6;
         Object[] var18 = new Object[]{null, var16, var4};
         var18[0] = var9;
         this.c(var18);
         return true;
      }

      fI var12 = (fI)var6;
      Object[] var10005 = new Object[]{null, var12, var4};
      var10005[0] = var7;
      this.S(var10005);
      return true;
   }

   private void S(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 5
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 3
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast a/fI
      // 01c: astore 2
      // 01d: pop
      // 01e: getstatic a/l3.b J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: ldc2_w -3246653862891952637
      // 027: lload 3
      // 028: invokedynamic C (JJ)[Ljava/lang/String; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: aload 0
      // 02e: dload 5
      // 030: dneg
      // 031: putfield a/l3.K D
      // 034: astore 7
      // 036: aload 0
      // 037: dload 5
      // 039: dneg
      // 03a: putfield a/l3.W D
      // 03d: aload 0
      // 03e: aload 2
      // 03f: invokevirtual a/fI.Be ()D
      // 042: dload 5
      // 044: ldc2_w 2.0
      // 047: dmul
      // 048: dadd
      // 049: putfield a/l3.S D
      // 04c: aload 0
      // 04d: aload 2
      // 04e: invokevirtual a/fI.B4 ()D
      // 051: dload 5
      // 053: ldc2_w 2.0
      // 056: dmul
      // 057: dadd
      // 058: putfield a/l3.R D
      // 05b: aload 0
      // 05c: aload 2
      // 05d: invokevirtual a/fI.BV ()D
      // 060: dconst_0
      // 061: dcmpl
      // 062: ifle 075
      // 065: getstatic a/lx.Y La/lx;
      // 068: goto 078
      // 06b: ldc2_w -3246716486675978585
      // 06e: lload 3
      // 06f: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: getstatic a/lx.T La/lx;
      // 078: putfield a/l3.u La/lx;
      // 07b: lconst_0
      // 07c: lload 3
      // 07d: lcmp
      // 07e: ifge 0b8
      // 081: aload 7
      // 083: ifnonnull 0b8
      // 086: dload 5
      // 088: dconst_0
      // 089: dcmpl
      // 08a: ifne 0bd
      // 08d: goto 09a
      // 090: ldc2_w -3246716486675978585
      // 093: lload 3
      // 094: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: aload 0
      // 09b: aload 2
      // 09c: invokevirtual a/fI.m1 ()La/G4;
      // 09f: bipush 1
      // 0a0: anewarray 4
      // 0a3: dup_x1
      // 0a4: swap
      // 0a5: bipush 0
      // 0a6: swap
      // 0a7: aastore
      // 0a8: invokevirtual a/l3.T ([Ljava/lang/Object;)V
      // 0ab: goto 0b8
      // 0ae: ldc2_w -3246716486675978585
      // 0b1: lload 3
      // 0b2: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: aload 7
      // 0ba: ifnull 0e6
      // 0bd: aload 0
      // 0be: aload 2
      // 0bf: invokevirtual a/fI.m1 ()La/G4;
      // 0c2: dload 5
      // 0c4: bipush 2
      // 0c5: anewarray 4
      // 0c8: dup_x2
      // 0c9: dup_x2
      // 0ca: pop
      // 0cb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ce: bipush 1
      // 0cf: swap
      // 0d0: aastore
      // 0d1: dup_x1
      // 0d2: swap
      // 0d3: bipush 0
      // 0d4: swap
      // 0d5: aastore
      // 0d6: invokevirtual a/l3.p ([Ljava/lang/Object;)V
      // 0d9: goto 0e6
      // 0dc: ldc2_w -3246716486675978585
      // 0df: lload 3
      // 0e0: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: aload 0
      // 0e7: aload 2
      // 0e8: invokevirtual a/fI.BV ()D
      // 0eb: putfield a/l3.z D
      // 0ee: aload 0
      // 0ef: aload 2
      // 0f0: invokevirtual a/fI.Bo ()D
      // 0f3: putfield a/l3.Q D
      // 0f6: aload 0
      // 0f7: aload 2
      // 0f8: dload 5
      // 0fa: invokevirtual a/fI.e (D)D
      // 0fd: putfield a/l3.Z D
      // 100: aload 0
      // 101: aload 2
      // 102: invokevirtual a/fI.hU ()La/RA;
      // 105: putfield a/l3.s La/RA;
      // 108: aload 0
      // 109: dload 5
      // 10b: putfield a/l3.e D
      // 10e: aload 0
      // 10f: dload 5
      // 111: dconst_0
      // 112: dcmpl
      // 113: aload 7
      // 115: ifnonnull 129
      // 118: ifeq 12c
      // 11b: goto 128
      // 11e: ldc2_w -3246716486675978585
      // 121: lload 3
      // 122: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: bipush 1
      // 129: goto 12d
      // 12c: bipush 0
      // 12d: putfield a/l3.I Z
      // 130: return
      // try (31 -> 59): 59 a/Pl
      // try (64 -> 75): 76 a/Pl
      // try (71 -> 91): 92 a/Pl
      // try (96 -> 117): 118 a/Pl
      // try (122 -> 149): 150 a/Pl
   }

   private void c(Object[] var1) {
      long var5 = (Long)var1[0];
      CEG var2 = (CEG)var1[1];
      double var3 = (Double)var1[2];
      var5 = b ^ var5;
      this.K = -var3;
      this.W = -var3;
      this.S = var2.n6() + var3 * 2.0;
      this.R = var2.n5() + var3 * 2.0;
      this.u = lx.s;
      this.T(new Object[]{G4.H});
      this.z = 0.0;
      this.Q = 1.5;
      this.Z = fI.q(G4.H, this.Q);
      this.s = null;
      this.e = 0.0;
      this.I = (boolean)b<"t">(2516, 1725847982313815315L ^ var5);
   }

   private void T(Object[] var1) {
      G4 var2 = (G4)var1[0];
      this.r = var2;
      this.B = var2.ga();
      this.j = var2.gJ();
      this.L = var2.gC();
      this.d = var2.gl();
   }

   private void p(Object[] var1) {
      G4 var4 = (G4)var1[0];
      double var2 = (Double)var1[1];
      double var5 = var4.ga() + var2;
      double var7 = var4.gJ() + var2;
      double var9 = var4.gC() + var2;
      double var11 = var4.gl() + var2;
      double var13 = G4.V(var5, var7, var9, var11, this.S, this.R);
      this.r = null;
      this.B = var5 * var13;
      this.j = var7 * var13;
      this.L = var9 * var13;
      this.d = var11 * var13;
   }

   l3 W(Object[] param1) {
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
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 4
      // 016: pop
      // 017: getstatic a/l3.b J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: ldc2_w 3809470590603755567
      // 020: lload 2
      // 021: invokedynamic C (JJ)[Ljava/lang/String; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: astore 6
      // 028: getstatic a/l3.U Z
      // 02b: aload 6
      // 02d: ifnonnull 063
      // 030: ifne 09d
      // 033: goto 040
      // 036: ldc2_w 3809267227066548363
      // 039: lload 2
      // 03a: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: aload 0
      // 041: aload 6
      // 043: ifnonnull 09e
      // 046: goto 053
      // 049: ldc2_w 3809267227066548363
      // 04c: lload 2
      // 04d: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: getfield a/l3.I Z
      // 056: goto 063
      // 059: ldc2_w 3809267227066548363
      // 05c: lload 2
      // 05d: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: ifeq 09d
      // 066: new java/lang/AssertionError
      // 069: dup
      // 06a: aload 0
      // 06b: getfield a/l3.e D
      // 06e: sipush 27768
      // 071: ldc2_w 4302446965541484284
      // 074: lload 2
      // 075: lxor
      // 076: invokedynamic k (IJ)Ljava/lang/String; bsm=a/l3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: dup_x2
      // 07c: pop
      // 07d: sipush 841
      // 080: ldc2_w 3748458815894804940
      // 083: lload 2
      // 084: lxor
      // 085: invokedynamic k (IJ)Ljava/lang/String; bsm=a/l3.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: invokedynamic makeConcatWithConstants (Ljava/lang/String;DLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 08f: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 092: athrow
      // 093: ldc2_w 3809267227066548363
      // 096: lload 2
      // 097: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 0
      // 09e: getfield a/l3.S D
      // 0a1: dload 4
      // 0a3: ldc2_w 2.0
      // 0a6: dmul
      // 0a7: dadd
      // 0a8: dconst_0
      // 0a9: invokestatic java/lang/Math.max (DD)D
      // 0ac: dstore 7
      // 0ae: aload 0
      // 0af: getfield a/l3.R D
      // 0b2: dload 4
      // 0b4: ldc2_w 2.0
      // 0b7: dmul
      // 0b8: dadd
      // 0b9: dconst_0
      // 0ba: invokestatic java/lang/Math.max (DD)D
      // 0bd: dstore 9
      // 0bf: aload 0
      // 0c0: getfield a/l3.B D
      // 0c3: dload 4
      // 0c5: dadd
      // 0c6: dconst_0
      // 0c7: invokestatic java/lang/Math.max (DD)D
      // 0ca: dstore 11
      // 0cc: aload 0
      // 0cd: getfield a/l3.j D
      // 0d0: dload 4
      // 0d2: dadd
      // 0d3: dconst_0
      // 0d4: invokestatic java/lang/Math.max (DD)D
      // 0d7: dstore 13
      // 0d9: aload 0
      // 0da: getfield a/l3.L D
      // 0dd: dload 4
      // 0df: dadd
      // 0e0: dconst_0
      // 0e1: invokestatic java/lang/Math.max (DD)D
      // 0e4: dstore 15
      // 0e6: aload 0
      // 0e7: getfield a/l3.d D
      // 0ea: dload 4
      // 0ec: dadd
      // 0ed: dconst_0
      // 0ee: invokestatic java/lang/Math.max (DD)D
      // 0f1: dstore 17
      // 0f3: dload 11
      // 0f5: dload 13
      // 0f7: dload 15
      // 0f9: dload 17
      // 0fb: dload 7
      // 0fd: dload 9
      // 0ff: invokestatic a/G4.V (DDDDDD)D
      // 102: dstore 19
      // 104: aload 0
      // 105: dup
      // 106: getfield a/l3.K D
      // 109: dload 4
      // 10b: dsub
      // 10c: putfield a/l3.K D
      // 10f: aload 0
      // 110: dup
      // 111: getfield a/l3.W D
      // 114: dload 4
      // 116: dsub
      // 117: putfield a/l3.W D
      // 11a: aload 0
      // 11b: dload 7
      // 11d: putfield a/l3.S D
      // 120: aload 0
      // 121: dload 9
      // 123: putfield a/l3.R D
      // 126: aload 0
      // 127: aconst_null
      // 128: putfield a/l3.r La/G4;
      // 12b: aload 0
      // 12c: dload 11
      // 12e: dload 19
      // 130: dmul
      // 131: putfield a/l3.B D
      // 134: aload 0
      // 135: dload 13
      // 137: dload 19
      // 139: dmul
      // 13a: putfield a/l3.j D
      // 13d: aload 0
      // 13e: dload 15
      // 140: dload 19
      // 142: dmul
      // 143: putfield a/l3.L D
      // 146: aload 0
      // 147: dload 17
      // 149: dload 19
      // 14b: dmul
      // 14c: putfield a/l3.d D
      // 14f: aload 0
      // 150: aload 0
      // 151: getfield a/l3.B D
      // 154: aload 0
      // 155: getfield a/l3.j D
      // 158: aload 0
      // 159: getfield a/l3.L D
      // 15c: aload 0
      // 15d: getfield a/l3.d D
      // 160: aload 0
      // 161: getfield a/l3.Q D
      // 164: invokestatic a/fI.K (DDDDD)D
      // 167: putfield a/l3.Z D
      // 16a: aload 0
      // 16b: dload 4
      // 16d: putfield a/l3.e D
      // 170: aload 0
      // 171: sipush 31020
      // 174: ldc2_w 6649320864430023039
      // 177: lload 2
      // 178: lxor
      // 179: invokedynamic t (IJ)I bsm=a/l3.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: putfield a/l3.I Z
      // 181: aload 0
      // 182: areturn
      // try (22 -> 26): 27 a/Pl
      // try (25 -> 34): 35 a/Pl
      // try (31 -> 40): 41 a/Pl
      // try (45 -> 65): 65 a/Pl
   }

   l3 a(Object[] var1) {
      double var4 = (Double)var1[1];
      double var2 = (Double)var1[0];
      this.K += var2;
      this.W += var4;
      return this;
   }

   yG j(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 82292549462985L;

      yG var10000;
      yG var10001;
      double var10002;
      double var10003;
      double var10004;
      double var10005;
      lx var10006;
      G4 var10007;
      label17: {
         try {
            var10000 = new yG;
            var10001 = var10000;
            var10002 = this.K;
            var10003 = this.W;
            var10004 = this.S;
            var10005 = this.R;
            var10006 = this.u;
            if (this.r != null) {
               var10007 = this.r;
               break label17;
            }
         } catch (Pl var6) {
            throw c<"C">(var6, 5890810208034465174L, var2);
         }

         var10007 = new G4(this.B, this.j, this.L, this.d);
      }

      var10001./* $VF: Unable to resugar constructor */<init>(
         var10002, var10003, var10004, var10005, var10006, var10007, this.z, this.Q, this.r(new Object[]{var4})
      );
      return var10000;
   }

   @Nullable RA r(Object[] param1) {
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
      // 0c: getstatic a/l3.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -7917421265392851219
      // 15: lload 2
      // 16: invokedynamic C (JJ)[Ljava/lang/String; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: getfield a/l3.s La/RA;
      // 1f: astore 5
      // 21: astore 4
      // 23: aload 5
      // 25: aload 4
      // 27: ifnonnull 5d
      // 2a: ifnull 4e
      // 2d: goto 3a
      // 30: ldc2_w -7917501577982089655
      // 33: lload 2
      // 34: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 0
      // 3b: getfield a/l3.I Z
      // 3e: ifne 5e
      // 41: goto 4e
      // 44: ldc2_w -7917501577982089655
      // 47: lload 2
      // 48: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 5
      // 50: goto 5d
      // 53: ldc2_w -7917501577982089655
      // 56: lload 2
      // 57: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: areturn
      // 5e: aload 5
      // 60: aload 0
      // 61: getfield a/l3.a La/RA;
      // 64: if_acmpne 94
      // 67: aload 0
      // 68: aload 4
      // 6a: ifnonnull bd
      // 6d: goto 7a
      // 70: ldc2_w -7917501577982089655
      // 73: lload 2
      // 74: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: getfield a/l3.e D
      // 7d: aload 0
      // 7e: getfield a/l3.q D
      // 81: invokestatic java/lang/Double.compare (DD)I
      // 84: ifeq bc
      // 87: goto 94
      // 8a: ldc2_w -7917501577982089655
      // 8d: lload 2
      // 8e: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: aload 0
      // 95: aload 5
      // 97: aload 0
      // 98: getfield a/l3.e D
      // 9b: invokevirtual a/RA.T (D)La/RA;
      // 9e: putfield a/l3.l La/RA;
      // a1: aload 0
      // a2: aload 5
      // a4: putfield a/l3.a La/RA;
      // a7: aload 0
      // a8: aload 0
      // a9: getfield a/l3.e D
      // ac: putfield a/l3.q D
      // af: goto bc
      // b2: ldc2_w -7917501577982089655
      // b5: lload 2
      // b6: invokedynamic C (Ljava/lang/Object;JJ)La/Pl; bsm=a/l3.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: athrow
      // bc: aload 0
      // bd: getfield a/l3.l La/RA;
      // c0: areturn
      // try (19 -> 23): 24 a/Pl
      // try (22 -> 31): 32 a/Pl
      // try (28 -> 37): 38 a/Pl
      // try (43 -> 50): 51 a/Pl
      // try (47 -> 60): 61 a/Pl
      // try (55 -> 78): 79 a/Pl
   }

   double C(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 69229197046208L;
      RA var6 = this.r(new Object[]{var4});

      try {
         if (var6 == null) {
            return 0.0;
         }
      } catch (Pl var7) {
         throw c<"C">(var7, 5460940566113861535L, var2);
      }

      return yG.l(this.K, this.S, var6._5(), var6._p());
   }

   double A(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 30960832858825L;
      RA var6 = this.r(new Object[]{var4});

      try {
         if (var6 == null) {
            return 0.0;
         }
      } catch (Pl var7) {
         throw c<"C">(var7, 3512819103804933270L, var2);
      }

      return yG.l(this.W, this.R, var6._S(), var6._y());
   }

   double n(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 10766452849363L;
      long var6 = var2 ^ 73715663250181L;
      RA var8 = this.r(new Object[]{var4});

      try {
         if (var8 == null) {
            return this.S;
         }
      } catch (Pl var9) {
         throw c<"C">(var9, 61396448403977356L, var2);
      }

      return yG.Y(this.S, this.C(new Object[]{var6}), var8._p());
   }

   double b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 111251349308663L;
      long var6 = var2 ^ 14504987436584L;
      RA var8 = this.r(new Object[]{var4});

      try {
         if (var8 == null) {
            return this.R;
         }
      } catch (Pl var9) {
         throw c<"C">(var9, -72493709812954456L, var2);
      }

      return yG.Y(this.R, this.A(new Object[]{var6}), var8._y());
   }

   double B(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 130652068392646L;
      return yG.S(this.K, this.S, this.n(new Object[]{var4}));
   }

   double E(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 33841403218938L;
      return yG.S(this.W, this.R, this.b(new Object[]{var4}));
   }

   double S(Object[] var1) {
      return this.K;
   }

   double U(Object[] var1) {
      return this.W;
   }

   double k(Object[] var1) {
      return this.S;
   }

   double X(Object[] var1) {
      return this.R;
   }

   lx c(Object[] var1) {
      return this.u;
   }

   double P(Object[] var1) {
      return this.B;
   }

   double M(Object[] var1) {
      return this.j;
   }

   double w(Object[] var1) {
      return this.L;
   }

   double O(Object[] var1) {
      return this.d;
   }

   double J(Object[] var1) {
      return this.z;
   }

   double v(Object[] var1) {
      return this.Q;
   }

   boolean i(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;

      try {
         if (this.s != null) {
            return true;
         }
      } catch (Pl var4) {
         throw c<"C">(var4, 7944758314148534807L, var2);
      }

      return false;
   }

   double u(Object[] var1) {
      return this.Z;
   }

   double j(Object[] var1) {
      return this.u.h(this.z);
   }

   static {
      a();
      long var11 = b ^ 59745228339540L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "±ÆU\u0006Ç`\u0006ÏøúÔ9Æõ²²Ö>\u0091~ \u0015Ñ$8\u0080w\u0083à8\u0091á\t¯jdÚópwJ\n\u009d±*Ý\u009fø\u0088\rõycJâ\u009d\u008e0åÙ¦ Ë|\u001dËC4\u0013\u0087l;Ã\u008ag]WâAE\u0011";
      int var19 = "±ÆU\u0006Ç`\u0006ÏøúÔ9Æõ²²Ö>\u0091~ \u0015Ñ$8\u0080w\u0083à8\u0091á\t¯jdÚópwJ\n\u009d±*Ý\u009fø\u0088\rõycJâ\u009d\u008e0åÙ¦ Ë|\u001dËC4\u0013\u0087l;Ã\u008ag]WâAE\u0011"
         .length();
      char var16 = 24;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var29 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var29;
         if ((var15 += var16) >= var19) {
            c = var20;
            f = new ConcurrentHashMap();
            k = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "\u0007BÞaAêãÕ¿ª¨ç«\u0013yp";
            int var5 = "\u0007BÞaAêãÕ¿ª¨ç«\u0013yp".length();
            byte var2 = 0;

            do {
               var10001 = var2;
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
               byte var33 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            h = var6;
            i = new ConcurrentHashMap();

            label33: {
               try {
                  if (!l3.class.desiredAssertionStatus()) {
                     var25 = true;
                     break label33;
                  }
               } catch (Pl var22) {
                  throw a(var22);
               }

               var25 = false;
            }

            U = var25;
            O = fI.q(G4.H, 1.5);
            return;
         }

         var16 = var17.charAt(var15);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28249;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = f.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])g.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/l3", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = f.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/l3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11406;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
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
      long var5 = h[var3];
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
      Object[] var9 = (Object[])k.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            k.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/l3", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/l3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (n[var4] != null) {
         return var4;
      }

      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 34;
         case 1 -> 7;
         case 2 -> 24;
         case 3 -> 45;
         case 4 -> 31;
         case 5 -> 53;
         case 6 -> 25;
         case 7 -> 23;
         case 8 -> 21;
         case 9 -> 35;
         case 10 -> 4;
         case 11 -> 50;
         case 12 -> 0;
         case 13 -> 33;
         case 14 -> 8;
         case 15 -> 39;
         case 16 -> 17;
         case 17 -> 60;
         case 18 -> 46;
         case 19 -> 59;
         case 20 -> 13;
         case 21 -> 11;
         case 22 -> 12;
         case 23 -> 37;
         case 24 -> 36;
         case 25 -> 58;
         case 26 -> 55;
         case 27 -> 1;
         case 28 -> 18;
         case 29 -> 28;
         case 30 -> 49;
         case 31 -> 43;
         case 32 -> 26;
         case 33 -> 40;
         case 34 -> 20;
         case 35 -> 61;
         case 36 -> 10;
         case 37 -> 30;
         case 38 -> 54;
         case 39 -> 29;
         case 40 -> 14;
         case 41 -> 3;
         case 42 -> 52;
         case 43 -> 38;
         case 44 -> 56;
         case 45 -> 22;
         case 46 -> 63;
         case 47 -> 19;
         case 48 -> 44;
         case 49 -> 62;
         case 50 -> 41;
         case 51 -> 42;
         case 52 -> 27;
         case 53 -> 9;
         case 54 -> 51;
         case 55 -> 47;
         case 56 -> 57;
         case 57 -> 5;
         case 58 -> 6;
         case 59 -> 16;
         case 60 -> 32;
         case 61 -> 15;
         case 62 -> 48;
         default -> 2;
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

      n[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      m[0] = "TG=\u000f";
      m[1] = "\\2p\u0003";
      m[2] = "\u0001gqO";
      m[3] = "r\rE\u001fn5\u0007-N\u0010\u007fzz5]\u0017v3\u0012";
      m[4] = "FP.vGJM_?9&DFT;c";
      m[5] = "Hi\u000bK%A\u00048V*\":MmNN9@N(BGK\u0003J.WX1\u0000\u000f\"^*";
      m[6] = "SOK7%9W\u0006@%C?j\f\u001c &#\u0017\b\u001b/*]";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4], false, l3.class.getClassLoader());
            m[var4] = var5;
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = n[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            m[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  m[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(335776701609126L, 0L);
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = n[var4];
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
            m[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(335776701609126L, 0L);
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
                  m[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(335776701609126L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'b' && var8 != 'y' && var8 != 'R' && var8 != 219) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)m[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)m[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'b') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'R') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/l3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
