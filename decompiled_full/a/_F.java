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
import lombok.Generated;
import org.jspecify.annotations.Nullable;

public class _F implements p3 {
   private static final float[] B;
   private static final float[] X;
   private static final pD i;
   private static final double D = 4.0;
   private static final od[] d;
   private lf r;
   private v2 N;
   private double v;
   private double I;
   private float C;
   private final nl U;
   private @Nullable Dt l;
   private @Nullable gm s;
   private @Nullable g4 g;
   private @Nullable gV M;
   private @Nullable gB V;
   private @Nullable gC W;
   private long e;
   private long Y;
   private long K;
   private static final long a = odd.cr(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map f = new HashMap(13);
   private static final long h;
   private static final Object[] j = new Object[13];
   private static final String[] k = new String[13];

   private _F(lf var1, v2 var2, double var3, double var5, float var7) {
      this.r = var1;
      this.N = var2;
      this.v = var3;
      this.I = var5;
      this.C = var7;
      this.U = new nl(Hm.s());
   }

   public static _F f(lf var0, v2 var1, double var2, double var4, float var6) {
      return new _F(var0, var1, var2, var4, var6);
   }

   public _F a(@Nullable _F param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_F.a J
      // 03: ldc2_w 87734693797382
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 981469940756694767
      // 0b: lload 2
      // 0c: invokedynamic h (JJ)[La/AY; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 1
      // 14: aload 4
      // 16: ifnull 8d
      // 19: ifnonnull 4f
      // 1c: goto 29
      // 1f: ldc2_w 981507545414835943
      // 22: lload 2
      // 23: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: athrow
      // 29: new a/_F
      // 2c: dup
      // 2d: aload 0
      // 2e: getfield a/_F.r La/lf;
      // 31: aload 0
      // 32: getfield a/_F.N La/v2;
      // 35: aload 0
      // 36: getfield a/_F.v D
      // 39: aload 0
      // 3a: getfield a/_F.I D
      // 3d: aload 0
      // 3e: getfield a/_F.C F
      // 41: invokespecial a/_F.<init> (La/lf;La/v2;DDF)V
      // 44: areturn
      // 45: ldc2_w 981507545414835943
      // 48: lload 2
      // 49: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 1
      // 50: aload 0
      // 51: getfield a/_F.r La/lf;
      // 54: putfield a/_F.r La/lf;
      // 57: aload 1
      // 58: aload 0
      // 59: getfield a/_F.N La/v2;
      // 5c: putfield a/_F.N La/v2;
      // 5f: aload 1
      // 60: aload 0
      // 61: getfield a/_F.v D
      // 64: putfield a/_F.v D
      // 67: aload 1
      // 68: aload 0
      // 69: getfield a/_F.I D
      // 6c: putfield a/_F.I D
      // 6f: aload 1
      // 70: aload 0
      // 71: getfield a/_F.C F
      // 74: putfield a/_F.C F
      // 77: aload 1
      // 78: getfield a/_F.U La/nl;
      // 7b: invokevirtual a/nl.C ()V
      // 7e: aload 1
      // 7f: getstatic a/_F.h J
      // 82: putfield a/_F.e J
      // 85: aload 1
      // 86: getstatic a/_F.h J
      // 89: putfield a/_F.Y J
      // 8c: aload 1
      // 8d: areturn
      // try (8 -> 12): 13 java/lang/IllegalArgumentException
      // try (11 -> 31): 31 java/lang/IllegalArgumentException
   }

   public _F c(C0J var1) {
      this.U.u(var1);
      return this;
   }

   public _F E(CPD var1) {
      this.N.i(this, var1);
      return this;
   }

   @Override
   public String p(String var1) {
      return var1 + "-" + this.e++;
   }

   @Override
   public void I(TD var1) {
      this.N.o(this, var1, this.K);
   }

   public void g(Runnable var1) {
      long var2 = this.K;
      this.K = ++this.Y;

      try {
         var1.run();
      } finally {
         this.K = var2;
      }
   }

   public void y() {
      this.U.g();
   }

   public boolean g() {
      long var1 = a ^ 86524156223497L;
      AY[] var3 = b<"h">(-5507373701942970144L, var1);

      try {
         boolean var10000 = this.U.Y();
         if (var3 == null) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (IllegalArgumentException var4) {
         throw b<"h">(var4, -5507899511104888600L, var1);
      }

      return false;
   }

   public void f() {
      this.f(_P.y().X());
   }

   public void f(float var1) {
      this.y();
      this.N.j(var1);
   }

   public void Y(FQ param1, Ra param2, N8 param3, float param4, pD param5, float param6, od param7, float param8) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/_F.a J
      // 003: ldc2_w 46058613618049
      // 006: lxor
      // 007: lstore 9
      // 009: lload 9
      // 00b: dup2
      // 00c: ldc2_w 72102572946151
      // 00f: lxor
      // 010: lstore 11
      // 012: dup2
      // 013: ldc2_w 55860617776144
      // 016: lxor
      // 017: dup2
      // 018: bipush 48
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 13
      // 01e: dup2
      // 01f: bipush 16
      // 021: lshl
      // 022: bipush 32
      // 024: lushr
      // 025: l2i
      // 026: istore 14
      // 028: dup2
      // 029: bipush 48
      // 02b: lshl
      // 02c: bipush 48
      // 02e: lushr
      // 02f: l2i
      // 030: istore 15
      // 032: pop2
      // 033: pop2
      // 034: ldc2_w -6477997474164675224
      // 037: lload 9
      // 039: invokedynamic h (JJ)[La/AY; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: invokestatic a/D.q ()La/D;
      // 041: aload 5
      // 043: invokevirtual a/D.j (La/pD;)La/D;
      // 046: fload 6
      // 048: f2d
      // 049: invokevirtual a/D.O (D)La/D;
      // 04c: aload 7
      // 04e: invokevirtual a/D.b (La/od;)La/D;
      // 051: astore 17
      // 053: astore 16
      // 055: getstatic a/Rt.e [I
      // 058: aload 1
      // 059: invokevirtual a/FQ.ordinal ()I
      // 05c: iaload
      // 05d: tableswitch 320 1 4 31 31 195 300
      // 07c: aload 0
      // 07d: lload 11
      // 07f: bipush 1
      // 080: anewarray 4
      // 083: dup_x2
      // 084: dup_x2
      // 085: pop
      // 086: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 089: bipush 0
      // 08a: swap
      // 08b: aastore
      // 08c: invokevirtual a/_F.B ([Ljava/lang/Object;)La/gm;
      // 08f: aload 2
      // 090: invokevirtual a/Ra.v ()F
      // 093: aload 16
      // 095: ifnull 0f8
      // 098: goto 0a6
      // 09b: ldc2_w -6478316184287660704
      // 09e: lload 9
      // 0a0: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 2
      // 0a7: invokevirtual a/Ra.l ()F
      // 0aa: aload 2
      // 0ab: invokevirtual a/Ra.c ()F
      // 0ae: aload 2
      // 0af: invokevirtual a/Ra.n ()F
      // 0b2: invokevirtual a/gm.g (FFFF)La/gm;
      // 0b5: new a/G4
      // 0b8: dup
      // 0b9: aload 3
      // 0ba: invokevirtual a/N8.BH ()F
      // 0bd: f2d
      // 0be: aload 3
      // 0bf: invokevirtual a/N8.Bp ()F
      // 0c2: f2d
      // 0c3: aload 3
      // 0c4: invokevirtual a/N8.BP ()F
      // 0c7: f2d
      // 0c8: aload 3
      // 0c9: invokevirtual a/N8.BR ()F
      // 0cc: f2d
      // 0cd: invokespecial a/G4.<init> (DDDD)V
      // 0d0: invokevirtual a/gm.y (La/G4;)La/gm;
      // 0d3: aload 1
      // 0d4: getstatic a/FQ.a La/FQ;
      // 0d7: if_acmpne 0fc
      // 0da: goto 0e8
      // 0dd: ldc2_w -6478316184287660704
      // 0e0: lload 9
      // 0e2: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: fload 4
      // 0ea: goto 0f8
      // 0ed: ldc2_w -6478316184287660704
      // 0f0: lload 9
      // 0f2: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: f2d
      // 0f9: goto 0fd
      // 0fc: dconst_0
      // 0fd: invokevirtual a/gm.W (D)La/gm;
      // 100: invokestatic a/VM.R ()La/VM;
      // 103: fload 8
      // 105: f2d
      // 106: invokevirtual a/VM.m (D)La/VM;
      // 109: invokevirtual a/gm.C (La/VM;)La/gT;
      // 10c: checkcast a/gm
      // 10f: aload 17
      // 111: invokevirtual a/gm.a (La/KT;)La/gT;
      // 114: checkcast a/gm
      // 117: aload 0
      // 118: invokevirtual a/gm.k (La/p3;)V
      // 11b: aload 16
      // 11d: ifnonnull 19d
      // 120: aload 0
      // 121: iload 13
      // 123: i2s
      // 124: iload 14
      // 126: iload 15
      // 128: i2c
      // 129: bipush 3
      // 12a: anewarray 4
      // 12d: dup_x1
      // 12e: swap
      // 12f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 132: bipush 2
      // 133: swap
      // 134: aastore
      // 135: dup_x1
      // 136: swap
      // 137: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13a: bipush 1
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x1
      // 13e: swap
      // 13f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 142: bipush 0
      // 143: swap
      // 144: aastore
      // 145: invokevirtual a/_F.v ([Ljava/lang/Object;)La/g4;
      // 148: aload 2
      // 149: invokevirtual a/Ra.v ()F
      // 14c: aload 2
      // 14d: invokevirtual a/Ra.l ()F
      // 150: aload 2
      // 151: invokevirtual a/Ra.c ()F
      // 154: aload 2
      // 155: invokevirtual a/Ra.n ()F
      // 158: invokevirtual a/g4.Z (FFFF)La/g4;
      // 15b: invokestatic a/VM.R ()La/VM;
      // 15e: fload 8
      // 160: f2d
      // 161: invokevirtual a/VM.m (D)La/VM;
      // 164: invokevirtual a/g4.C (La/VM;)La/gT;
      // 167: checkcast a/g4
      // 16a: aload 17
      // 16c: invokevirtual a/g4.a (La/KT;)La/gT;
      // 16f: checkcast a/g4
      // 172: aload 0
      // 173: invokevirtual a/g4.k (La/p3;)V
      // 176: aload 16
      // 178: ifnonnull 19d
      // 17b: goto 189
      // 17e: ldc2_w -6478316184287660704
      // 181: lload 9
      // 183: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: new java/lang/IllegalArgumentException
      // 18c: dup
      // 18d: aconst_null
      // 18e: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 191: athrow
      // 192: ldc2_w -6478316184287660704
      // 195: lload 9
      // 197: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: return
      // try (46 -> 67): 68 java/lang/IllegalArgumentException
      // try (51 -> 98): 99 java/lang/IllegalArgumentException
      // try (72 -> 104): 105 java/lang/IllegalArgumentException
      // try (112 -> 175): 176 java/lang/IllegalArgumentException
      // try (126 -> 185): 185 java/lang/IllegalArgumentException
   }

   public void q(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.Q(var1, var2, var3, var4, var5, var6, N8.M(14.0F), 7.0F);
   }

   public void z(Ra var1, float var2, float var3) {
      this.Q(var1.v(), var1.l(), var1.c(), var1.n(), var2, var3, N8.M(14.0F), 7.0F);
   }

   public void Q(float var1, float var2, float var3, float var4, float var5, float var6, N8 var7, float var8) {
      this.p(var1, var2, var3, var4, var5, var6, var7, var8, null);
   }

   public void U(float var1, float var2, float var3, float var4, float var5, float var6, RA var7) {
      this.p(var1, var2, var3, var4, var5, var6, N8.M(14.0F), 7.0F, var7);
   }

   public void p(float param1, float param2, float param3, float param4, float param5, float param6, N8 param7, float param8, RA param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/_F.a J
      // 003: ldc2_w 118515929127726
      // 006: lxor
      // 007: lstore 10
      // 009: lload 10
      // 00b: dup2
      // 00c: ldc2_w 58477096830899
      // 00f: lxor
      // 010: lstore 12
      // 012: pop2
      // 013: ldc2_w 627906589849797575
      // 016: lload 10
      // 018: invokedynamic h (JJ)[La/AY; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: invokestatic a/_P.y ()La/Wf;
      // 020: astore 15
      // 022: astore 14
      // 024: invokestatic a/CN.V ()Z
      // 027: ifeq 0c6
      // 02a: aload 15
      // 02c: invokevirtual a/Wf.D ()F
      // 02f: fconst_1
      // 030: fload 6
      // 032: ldc_w 0.5
      // 035: fmul
      // 036: fsub
      // 037: fmul
      // 038: fstore 16
      // 03a: aload 0
      // 03b: getstatic a/FQ.a La/FQ;
      // 03e: new a/Ra
      // 041: dup
      // 042: fload 1
      // 043: fload 2
      // 044: fload 3
      // 045: fload 4
      // 047: invokespecial a/Ra.<init> (FFFF)V
      // 04a: aload 7
      // 04c: fload 8
      // 04e: aload 15
      // 050: aload 14
      // 052: ifnull 0b2
      // 055: invokevirtual a/Wf.U ()La/pD;
      // 058: fload 16
      // 05a: aload 15
      // 05c: invokevirtual a/Wf.d ()La/od;
      // 05f: fload 5
      // 061: invokevirtual a/_F.Y (La/FQ;La/Ra;La/N8;FLa/pD;FLa/od;F)V
      // 064: aload 9
      // 066: ifnull 0c1
      // 069: goto 077
      // 06c: ldc2_w 628014554659953615
      // 06f: lload 10
      // 071: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: aload 0
      // 078: getstatic a/FQ.a La/FQ;
      // 07b: new a/Ra
      // 07e: dup
      // 07f: fload 1
      // 080: aload 9
      // 082: invokevirtual a/RA._5 ()D
      // 085: d2f
      // 086: fadd
      // 087: fload 2
      // 088: aload 9
      // 08a: invokevirtual a/RA._S ()D
      // 08d: d2f
      // 08e: fadd
      // 08f: aload 9
      // 091: invokevirtual a/RA._p ()D
      // 094: d2f
      // 095: aload 9
      // 097: invokevirtual a/RA._y ()D
      // 09a: d2f
      // 09b: invokespecial a/Ra.<init> (FFFF)V
      // 09e: aload 7
      // 0a0: fload 8
      // 0a2: aload 15
      // 0a4: goto 0b2
      // 0a7: ldc2_w 628014554659953615
      // 0aa: lload 10
      // 0ac: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: invokevirtual a/Wf.U ()La/pD;
      // 0b5: fload 16
      // 0b7: aload 15
      // 0b9: invokevirtual a/Wf.d ()La/od;
      // 0bc: fload 5
      // 0be: invokevirtual a/_F.Y (La/FQ;La/Ra;La/N8;FLa/pD;FLa/od;F)V
      // 0c1: aload 14
      // 0c3: ifnonnull 13e
      // 0c6: aload 0
      // 0c7: fload 1
      // 0c8: fload 2
      // 0c9: fload 3
      // 0ca: fload 4
      // 0cc: fload 5
      // 0ce: aload 7
      // 0d0: lload 12
      // 0d2: fload 8
      // 0d4: aload 9
      // 0d6: invokestatic a/CN.Q ()Z
      // 0d9: bipush 10
      // 0db: anewarray 4
      // 0de: dup_x1
      // 0df: swap
      // 0e0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0e3: bipush 9
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: bipush 8
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f2: bipush 7
      // 0f4: swap
      // 0f5: aastore
      // 0f6: dup_x2
      // 0f7: dup_x2
      // 0f8: pop
      // 0f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fc: bipush 6
      // 0fe: swap
      // 0ff: aastore
      // 100: dup_x1
      // 101: swap
      // 102: bipush 5
      // 103: swap
      // 104: aastore
      // 105: dup_x1
      // 106: swap
      // 107: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 10a: bipush 4
      // 10b: swap
      // 10c: aastore
      // 10d: dup_x1
      // 10e: swap
      // 10f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 112: bipush 3
      // 113: swap
      // 114: aastore
      // 115: dup_x1
      // 116: swap
      // 117: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 11a: bipush 2
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x1
      // 11e: swap
      // 11f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 122: bipush 1
      // 123: swap
      // 124: aastore
      // 125: dup_x1
      // 126: swap
      // 127: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 12a: bipush 0
      // 12b: swap
      // 12c: aastore
      // 12d: invokevirtual a/_F.y ([Ljava/lang/Object;)V
      // 130: goto 13e
      // 133: ldc2_w 628014554659953615
      // 136: lload 10
      // 138: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: return
      // try (27 -> 49): 50 java/lang/IllegalArgumentException
      // try (41 -> 78): 79 java/lang/IllegalArgumentException
      // try (89 -> 164): 165 java/lang/IllegalArgumentException
   }

   public void P(float var1, float var2, float var3, float var4, float var5, N8 var6, float var7) {
      this.w(var1, var2, var3, var4, var5, var6, var7, null);
   }

   public void w(float var1, float var2, float var3, float var4, float var5, N8 var6, float var7, RA var8) {
      long var9 = a ^ 62068553438028L;
      long var11 = var9 ^ 112794822954961L;
      Object[] var10012 = new Object[]{null, null, null, null, null, null, null, null, var8, true};
      var10012[7] = var7;
      var10012[6] = var11;
      var10012[5] = var6;
      var10012[4] = var5;
      var10012[3] = var4;
      var10012[2] = var3;
      var10012[1] = var2;
      var10012[0] = var1;
      this.y(var10012);
   }

   private void y(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 6
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 9
      // 017: dup
      // 018: bipush 5
      // 019: aaload
      // 01a: checkcast a/N8
      // 01d: astore 5
      // 01f: dup
      // 020: bipush 3
      // 021: aaload
      // 022: checkcast java/lang/Float
      // 025: invokevirtual java/lang/Float.floatValue ()F
      // 028: fstore 11
      // 02a: dup
      // 02b: bipush 0
      // 02c: aaload
      // 02d: checkcast java/lang/Float
      // 030: invokevirtual java/lang/Float.floatValue ()F
      // 033: fstore 4
      // 035: dup
      // 036: bipush 7
      // 038: aaload
      // 039: checkcast java/lang/Float
      // 03c: invokevirtual java/lang/Float.floatValue ()F
      // 03f: fstore 12
      // 041: dup
      // 042: bipush 9
      // 044: aaload
      // 045: checkcast java/lang/Boolean
      // 048: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 04b: istore 3
      // 04c: dup
      // 04d: bipush 4
      // 04e: aaload
      // 04f: checkcast java/lang/Float
      // 052: invokevirtual java/lang/Float.floatValue ()F
      // 055: fstore 10
      // 057: dup
      // 058: bipush 8
      // 05a: aaload
      // 05b: checkcast a/RA
      // 05e: astore 2
      // 05f: dup
      // 060: bipush 6
      // 062: aaload
      // 063: checkcast java/lang/Long
      // 066: invokevirtual java/lang/Long.longValue ()J
      // 069: lstore 7
      // 06b: pop
      // 06c: getstatic a/_F.a J
      // 06f: lload 7
      // 071: lxor
      // 072: lstore 7
      // 074: lload 7
      // 076: dup2
      // 077: ldc2_w 82184625473633
      // 07a: lxor
      // 07b: lstore 13
      // 07d: dup2
      // 07e: ldc2_w 136520154747802
      // 081: lxor
      // 082: lstore 15
      // 084: pop2
      // 085: ldc2_w -7160850185661294610
      // 088: lload 7
      // 08a: invokedynamic h (JJ)[La/AY; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: astore 17
      // 091: aload 2
      // 092: aload 17
      // 094: ifnull 0a9
      // 097: ifnull 1b8
      // 09a: goto 0a8
      // 09d: ldc2_w -7161164390374731802
      // 0a0: lload 7
      // 0a2: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 2
      // 0a9: fload 9
      // 0ab: f2d
      // 0ac: fload 11
      // 0ae: f2d
      // 0af: ldc2_w 4.0
      // 0b2: invokevirtual a/RA.f (DDD)Z
      // 0b5: ifeq 1b8
      // 0b8: aload 0
      // 0b9: fload 4
      // 0bb: fload 6
      // 0bd: fload 9
      // 0bf: fload 11
      // 0c1: fload 10
      // 0c3: aload 5
      // 0c5: lload 15
      // 0c7: fload 12
      // 0c9: aconst_null
      // 0ca: iload 3
      // 0cb: bipush 10
      // 0cd: anewarray 4
      // 0d0: dup_x1
      // 0d1: swap
      // 0d2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0d5: bipush 9
      // 0d7: swap
      // 0d8: aastore
      // 0d9: dup_x1
      // 0da: swap
      // 0db: bipush 8
      // 0dd: swap
      // 0de: aastore
      // 0df: dup_x1
      // 0e0: swap
      // 0e1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e4: bipush 7
      // 0e6: swap
      // 0e7: aastore
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ee: bipush 6
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: bipush 5
      // 0f5: swap
      // 0f6: aastore
      // 0f7: dup_x1
      // 0f8: swap
      // 0f9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0fc: bipush 4
      // 0fd: swap
      // 0fe: aastore
      // 0ff: dup_x1
      // 100: swap
      // 101: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 104: bipush 3
      // 105: swap
      // 106: aastore
      // 107: dup_x1
      // 108: swap
      // 109: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 10c: bipush 2
      // 10d: swap
      // 10e: aastore
      // 10f: dup_x1
      // 110: swap
      // 111: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 114: bipush 1
      // 115: swap
      // 116: aastore
      // 117: dup_x1
      // 118: swap
      // 119: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 11c: bipush 0
      // 11d: swap
      // 11e: aastore
      // 11f: invokevirtual a/_F.y ([Ljava/lang/Object;)V
      // 122: aload 0
      // 123: fload 4
      // 125: aload 2
      // 126: invokevirtual a/RA._5 ()D
      // 129: d2f
      // 12a: fadd
      // 12b: fload 6
      // 12d: aload 2
      // 12e: invokevirtual a/RA._S ()D
      // 131: d2f
      // 132: fadd
      // 133: aload 2
      // 134: invokevirtual a/RA._p ()D
      // 137: d2f
      // 138: aload 2
      // 139: invokevirtual a/RA._y ()D
      // 13c: d2f
      // 13d: fload 10
      // 13f: aload 2
      // 140: invokevirtual a/RA.cX ()La/G4;
      // 143: bipush 1
      // 144: anewarray 4
      // 147: dup_x1
      // 148: swap
      // 149: bipush 0
      // 14a: swap
      // 14b: aastore
      // 14c: invokestatic a/_F.u ([Ljava/lang/Object;)La/N8;
      // 14f: lload 15
      // 151: fload 12
      // 153: aconst_null
      // 154: iload 3
      // 155: bipush 10
      // 157: anewarray 4
      // 15a: dup_x1
      // 15b: swap
      // 15c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 15f: bipush 9
      // 161: swap
      // 162: aastore
      // 163: dup_x1
      // 164: swap
      // 165: bipush 8
      // 167: swap
      // 168: aastore
      // 169: dup_x1
      // 16a: swap
      // 16b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 16e: bipush 7
      // 170: swap
      // 171: aastore
      // 172: dup_x2
      // 173: dup_x2
      // 174: pop
      // 175: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 178: bipush 6
      // 17a: swap
      // 17b: aastore
      // 17c: dup_x1
      // 17d: swap
      // 17e: bipush 5
      // 17f: swap
      // 180: aastore
      // 181: dup_x1
      // 182: swap
      // 183: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 186: bipush 4
      // 187: swap
      // 188: aastore
      // 189: dup_x1
      // 18a: swap
      // 18b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18e: bipush 3
      // 18f: swap
      // 190: aastore
      // 191: dup_x1
      // 192: swap
      // 193: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 196: bipush 2
      // 197: swap
      // 198: aastore
      // 199: dup_x1
      // 19a: swap
      // 19b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 19e: bipush 1
      // 19f: swap
      // 1a0: aastore
      // 1a1: dup_x1
      // 1a2: swap
      // 1a3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1a6: bipush 0
      // 1a7: swap
      // 1a8: aastore
      // 1a9: invokevirtual a/_F.y ([Ljava/lang/Object;)V
      // 1ac: return
      // 1ad: ldc2_w -7161164390374731802
      // 1b0: lload 7
      // 1b2: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: new a/G4
      // 1bb: dup
      // 1bc: aload 5
      // 1be: invokevirtual a/N8.BH ()F
      // 1c1: f2d
      // 1c2: aload 5
      // 1c4: invokevirtual a/N8.Bp ()F
      // 1c7: f2d
      // 1c8: aload 5
      // 1ca: invokevirtual a/N8.BP ()F
      // 1cd: f2d
      // 1ce: aload 5
      // 1d0: invokevirtual a/N8.BR ()F
      // 1d3: f2d
      // 1d4: invokespecial a/G4.<init> (DDDD)V
      // 1d7: astore 18
      // 1d9: iload 3
      // 1da: dup
      // 1db: istore 20
      // 1dd: aload 17
      // 1df: ifnull 231
      // 1e2: ifeq 212
      // 1e5: goto 1f3
      // 1e8: ldc2_w -7161164390374731802
      // 1eb: lload 7
      // 1ed: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: athrow
      // 1f3: iload 20
      // 1f5: lconst_0
      // 1f6: lload 7
      // 1f8: lcmp
      // 1f9: ifgt 223
      // 1fc: sipush 26160
      // 1ff: ldc2_w 1050928025342181710
      // 202: lload 7
      // 204: lxor
      // 205: invokedynamic a (IJ)I bsm=a/_F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: ixor
      // 20b: istore 21
      // 20d: aload 17
      // 20f: ifnonnull 362
      // 212: iload 20
      // 214: sipush 10932
      // 217: ldc2_w 8925321300033031629
      // 21a: lload 7
      // 21c: lxor
      // 21d: invokedynamic a (IJ)I bsm=a/_F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: ixor
      // 223: goto 231
      // 226: ldc2_w -7161164390374731802
      // 229: lload 7
      // 22b: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: athrow
      // 231: istore 21
      // 233: lload 7
      // 235: lconst_1
      // 236: lcmp
      // 237: ifle 288
      // 23a: aload 17
      // 23c: ifnonnull 362
      // 23f: aload 0
      // 240: lload 13
      // 242: bipush 1
      // 243: anewarray 4
      // 246: dup_x2
      // 247: dup_x2
      // 248: pop
      // 249: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24c: bipush 0
      // 24d: swap
      // 24e: aastore
      // 24f: invokevirtual a/_F.B ([Ljava/lang/Object;)La/gm;
      // 252: fload 4
      // 254: fload 6
      // 256: fload 9
      // 258: fload 11
      // 25a: invokevirtual a/gm.g (FFFF)La/gm;
      // 25d: aload 18
      // 25f: invokevirtual a/gm.y (La/G4;)La/gm;
      // 262: fload 12
      // 264: f2d
      // 265: invokevirtual a/gm.W (D)La/gm;
      // 268: aload 2
      // 269: invokevirtual a/gm.i (La/RA;)La/gm;
      // 26c: invokestatic a/VM.R ()La/VM;
      // 26f: fload 10
      // 271: f2d
      // 272: invokevirtual a/VM.m (D)La/VM;
      // 275: invokevirtual a/gm.C (La/VM;)La/gT;
      // 278: checkcast a/gm
      // 27b: invokestatic a/aN.m ()La/aN;
      // 27e: invokevirtual a/gm.a (La/KT;)La/gT;
      // 281: checkcast a/gm
      // 284: aload 0
      // 285: invokevirtual a/gm.k (La/p3;)V
      // 288: goto 296
      // 28b: ldc2_w -7161164390374731802
      // 28e: lload 7
      // 290: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: athrow
      // 296: iload 3
      // 297: dup
      // 298: aload 17
      // 29a: ifnull 2ef
      // 29d: istore 20
      // 29f: lload 7
      // 2a1: lconst_1
      // 2a2: lcmp
      // 2a3: ifle 2f0
      // 2a6: lconst_1
      // 2a7: lload 7
      // 2a9: lcmp
      // 2aa: ifgt 2d3
      // 2ad: ifeq 2d1
      // 2b0: iload 20
      // 2b2: lload 7
      // 2b4: ldc2_w -3464999974709749720
      // 2b7: lcmp
      // 2b8: iflt 376
      // 2bb: sipush 19597
      // 2be: ldc2_w 4114537745573719025
      // 2c1: lload 7
      // 2c3: lxor
      // 2c4: invokedynamic a (IJ)I bsm=a/_F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c9: ixor
      // 2ca: istore 21
      // 2cc: aload 17
      // 2ce: ifnonnull 362
      // 2d1: iload 20
      // 2d3: sipush 2115
      // 2d6: ldc2_w 6588196203887423292
      // 2d9: lload 7
      // 2db: lxor
      // 2dc: invokedynamic a (IJ)I bsm=a/_F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: goto 2ef
      // 2e4: ldc2_w -7161164390374731802
      // 2e7: lload 7
      // 2e9: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ee: athrow
      // 2ef: ixor
      // 2f0: lconst_1
      // 2f1: lload 7
      // 2f3: lcmp
      // 2f4: ifge 376
      // 2f7: istore 21
      // 2f9: aload 17
      // 2fb: ifnonnull 362
      // 2fe: aload 0
      // 2ff: fload 10
      // 301: invokevirtual a/_F.b (F)La/pD;
      // 304: goto 323
      // 307: ldc2_w -7161164390374731802
      // 30a: lload 7
      // 30c: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: athrow
      // 312: invokestatic a/_P.y ()La/Wf;
      // 315: invokevirtual a/Wf.u ()La/pD;
      // 318: invokestatic a/CN.j (La/pD;)La/pD;
      // 31b: fload 10
      // 31d: f2d
      // 31e: invokeinterface a/pD.c (D)La/pD; 3
      // 323: astore 19
      // 325: aload 0
      // 326: lload 13
      // 328: bipush 1
      // 329: anewarray 4
      // 32c: dup_x2
      // 32d: dup_x2
      // 32e: pop
      // 32f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 332: bipush 0
      // 333: swap
      // 334: aastore
      // 335: invokevirtual a/_F.B ([Ljava/lang/Object;)La/gm;
      // 338: fload 4
      // 33a: fload 6
      // 33c: fload 9
      // 33e: fload 11
      // 340: invokevirtual a/gm.g (FFFF)La/gm;
      // 343: aload 18
      // 345: invokevirtual a/gm.y (La/G4;)La/gm;
      // 348: fload 12
      // 34a: f2d
      // 34b: invokevirtual a/gm.W (D)La/gm;
      // 34e: aload 2
      // 34f: invokevirtual a/gm.i (La/RA;)La/gm;
      // 352: aload 19
      // 354: invokestatic a/VM.q (La/pD;)La/VM;
      // 357: invokevirtual a/gm.C (La/VM;)La/gT;
      // 35a: checkcast a/gm
      // 35d: aload 0
      // 35e: invokevirtual a/gm.k (La/p3;)V
      // 361: return
      // 362: iload 21
      // 364: iload 20
      // 366: ixor
      // 367: sipush 19597
      // 36a: ldc2_w 4114537745573719025
      // 36d: lload 7
      // 36f: lxor
      // 370: invokedynamic a (IJ)I bsm=a/_F.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: ixor
      // 376: tableswitch 30 0 3 -120 -311 -224 -100
      // 394: aconst_null
      // 395: athrow
      // try (78 -> 82): 83 java/lang/IllegalArgumentException
      // try (88 -> 263): 263 java/lang/IllegalArgumentException
      // try (286 -> 289): 290 java/lang/IllegalArgumentException
      // try (306 -> 315): 316 java/lang/IllegalArgumentException
      // try (325 -> 362): 363 java/lang/IllegalArgumentException
      // try (393 -> 401): 402 java/lang/IllegalArgumentException
      // try (412 -> 418): 418 java/lang/IllegalArgumentException
   }

   public pD b(float var1) {
      return _P.y().u().c(var1 * CN.M());
   }

   public void M(float var1, float var2, float var3, float var4, float var5, N8 var6, od var7) {
      try {
         if (var7.D()) {
            return;
         }
      } catch (IllegalArgumentException var8) {
         throw a(var8);
      }

      this.C(var1, var2, var3, var4, var6, QF.Z(var5, var7));
   }

   public void C(float var1, float var2, float var3, float var4, N8 var5, QF var6) {
      long var7 = a ^ 43910825875137L;
      long var9 = var7 ^ 87547042550183L;

      try {
         if (!var6.az()) {
            return;
         }
      } catch (IllegalArgumentException var11) {
         throw b<"h">(var11, -8838195740120541664L, var7);
      }

      this.B(new Object[]{var9}).g(var1, var2, var3, var4).y(new G4(var5.BH(), var5.Bp(), var5.BP(), var5.BR())).C(VM.R()).a(var6).k(this);
   }

   public void a(float var1, float var2, pD var3) {
      this.X(var1, var2, 4.0F, 4.0F, N8.M(2.0F), var3, 1.0F);
   }

   public void S(float var1, float var2, float var3, pD var4) {
      this.W(var1, var2, var3, var3, N8.M(var3 / 2.0F), var4);
   }

   public void y(float var1, float var2, float var3, pD var4, float var5) {
      this.X(var1, var2, var3, var3, N8.M(var3 / 2.0F), var4, var5);
   }

   public void z(Ra var1, N8 var2, pD var3) {
      long var4 = a ^ 21146090387051L;
      long var6 = var4 ^ 135562560696589L;
      this.B(new Object[]{var6}).g(var1.v(), var1.l(), var1.c(), var1.n()).y(new G4(var2.BH(), var2.Bp(), var2.BP(), var2.BR())).C(VM.q(var3)).k(this);
   }

   public void W(float var1, float var2, float var3, float var4, N8 var5, pD var6) {
      long var7 = a ^ 87446163668984L;
      long var9 = var7 ^ 43947430213790L;
      this.B(new Object[]{var9}).g(var1, var2, var3, var4).y(new G4(var5.BH(), var5.Bp(), var5.BP(), var5.BR())).C(VM.q(var6)).k(this);
   }

   public void X(float var1, float var2, float var3, float var4, N8 var5, pD var6, float var7) {
      long var8 = a ^ 83741330437805L;
      long var10 = var8 ^ 39968549515723L;
      this.B(new Object[]{var10}).g(var1, var2, var3, var4).y(new G4(var5.BH(), var5.Bp(), var5.BP(), var5.BR())).a(var7).C(VM.q(var6)).k(this);
   }

   public void S(float var1, float var2, float var3, float var4, pD var5) {
      long var6 = a ^ 100066644617187L;
      long var8 = var6 ^ 56569009840261L;
      this.B(new Object[]{var8}).g(var1, var2, var3, var4).C(VM.q(var5)).k(this);
   }

   public void f(Ra var1, pD var2) {
      long var3 = a ^ 47521771275756L;
      long var5 = var3 ^ 73980496642698L;
      this.B(new Object[]{var5}).g(var1.v(), var1.l(), var1.c(), var1.n()).C(VM.q(var2)).k(this);
   }

   public void S(FQ param1, float param2, float param3, float param4, float param5, N8 param6, float param7, pD param8) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/_F.a J
      // 003: ldc2_w 45167841147144
      // 006: lxor
      // 007: lstore 9
      // 009: lload 9
      // 00b: dup2
      // 00c: ldc2_w 71898261274222
      // 00f: lxor
      // 010: lstore 11
      // 012: dup2
      // 013: ldc2_w 55223584964761
      // 016: lxor
      // 017: dup2
      // 018: bipush 48
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 13
      // 01e: dup2
      // 01f: bipush 16
      // 021: lshl
      // 022: bipush 32
      // 024: lushr
      // 025: l2i
      // 026: istore 14
      // 028: dup2
      // 029: bipush 48
      // 02b: lshl
      // 02c: bipush 48
      // 02e: lushr
      // 02f: l2i
      // 030: istore 15
      // 032: pop2
      // 033: pop2
      // 034: ldc2_w 7678786250494747105
      // 037: lload 9
      // 039: invokedynamic h (JJ)[La/AY; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: astore 16
      // 040: getstatic a/Rt.e [I
      // 043: aload 1
      // 044: invokevirtual a/FQ.ordinal ()I
      // 047: iaload
      // 048: tableswitch 252 1 3 28 28 174
      // 064: aload 0
      // 065: lload 11
      // 067: bipush 1
      // 068: anewarray 4
      // 06b: dup_x2
      // 06c: dup_x2
      // 06d: pop
      // 06e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 071: bipush 0
      // 072: swap
      // 073: aastore
      // 074: invokevirtual a/_F.B ([Ljava/lang/Object;)La/gm;
      // 077: fload 2
      // 078: aload 16
      // 07a: ifnull 0da
      // 07d: goto 08b
      // 080: ldc2_w 7679030125109934569
      // 083: lload 9
      // 085: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: fload 3
      // 08c: fload 4
      // 08e: fload 5
      // 090: invokevirtual a/gm.g (FFFF)La/gm;
      // 093: new a/G4
      // 096: dup
      // 097: aload 6
      // 099: invokevirtual a/N8.BH ()F
      // 09c: f2d
      // 09d: aload 6
      // 09f: invokevirtual a/N8.Bp ()F
      // 0a2: f2d
      // 0a3: aload 6
      // 0a5: invokevirtual a/N8.BP ()F
      // 0a8: f2d
      // 0a9: aload 6
      // 0ab: invokevirtual a/N8.BR ()F
      // 0ae: f2d
      // 0af: invokespecial a/G4.<init> (DDDD)V
      // 0b2: invokevirtual a/gm.y (La/G4;)La/gm;
      // 0b5: aload 1
      // 0b6: getstatic a/FQ.a La/FQ;
      // 0b9: if_acmpne 0de
      // 0bc: goto 0ca
      // 0bf: ldc2_w 7679030125109934569
      // 0c2: lload 9
      // 0c4: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: fload 7
      // 0cc: goto 0da
      // 0cf: ldc2_w 7679030125109934569
      // 0d2: lload 9
      // 0d4: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: f2d
      // 0db: goto 0df
      // 0de: dconst_0
      // 0df: invokevirtual a/gm.W (D)La/gm;
      // 0e2: aload 8
      // 0e4: invokestatic a/VM.q (La/pD;)La/VM;
      // 0e7: invokevirtual a/gm.C (La/VM;)La/gT;
      // 0ea: checkcast a/gm
      // 0ed: aload 0
      // 0ee: invokevirtual a/gm.k (La/p3;)V
      // 0f1: aload 16
      // 0f3: ifnonnull 144
      // 0f6: aload 0
      // 0f7: iload 13
      // 0f9: i2s
      // 0fa: iload 14
      // 0fc: iload 15
      // 0fe: i2c
      // 0ff: bipush 3
      // 100: anewarray 4
      // 103: dup_x1
      // 104: swap
      // 105: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 108: bipush 2
      // 109: swap
      // 10a: aastore
      // 10b: dup_x1
      // 10c: swap
      // 10d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 110: bipush 1
      // 111: swap
      // 112: aastore
      // 113: dup_x1
      // 114: swap
      // 115: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 118: bipush 0
      // 119: swap
      // 11a: aastore
      // 11b: invokevirtual a/_F.v ([Ljava/lang/Object;)La/g4;
      // 11e: fload 2
      // 11f: fload 3
      // 120: fload 4
      // 122: fload 5
      // 124: invokevirtual a/g4.Z (FFFF)La/g4;
      // 127: aload 8
      // 129: invokestatic a/VM.q (La/pD;)La/VM;
      // 12c: invokevirtual a/g4.C (La/VM;)La/gT;
      // 12f: checkcast a/g4
      // 132: aload 0
      // 133: invokevirtual a/g4.k (La/p3;)V
      // 136: goto 144
      // 139: ldc2_w 7679030125109934569
      // 13c: lload 9
      // 13e: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: return
      // try (37 -> 57): 58 java/lang/IllegalArgumentException
      // try (42 -> 85): 86 java/lang/IllegalArgumentException
      // try (62 -> 91): 92 java/lang/IllegalArgumentException
      // try (99 -> 146): 147 java/lang/IllegalArgumentException
   }

   public void m(FQ var1, float var2, float var3, float var4, float var5, float var6, CEO var7, N8 var8, float var9, pD var10) {
      this.Q(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, null);
   }

   public void Q(FQ param1, float param2, float param3, float param4, float param5, float param6, CEO param7, N8 param8, float param9, pD param10, RA param11) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/_F.a J
      // 003: ldc2_w 25899500114212
      // 006: lxor
      // 007: lstore 12
      // 009: lload 12
      // 00b: dup2
      // 00c: ldc2_w 140730407573058
      // 00f: lxor
      // 010: lstore 14
      // 012: dup2
      // 013: ldc2_w 13898405849269
      // 016: lxor
      // 017: dup2
      // 018: bipush 48
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 16
      // 01e: dup2
      // 01f: bipush 16
      // 021: lshl
      // 022: bipush 32
      // 024: lushr
      // 025: l2i
      // 026: istore 17
      // 028: dup2
      // 029: bipush 48
      // 02b: lshl
      // 02c: bipush 48
      // 02e: lushr
      // 02f: l2i
      // 030: istore 18
      // 032: pop2
      // 033: pop2
      // 034: ldc2_w 197236938791832013
      // 037: lload 12
      // 039: invokedynamic h (JJ)[La/AY; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: astore 19
      // 040: aload 1
      // 041: getstatic a/FQ.v La/FQ;
      // 044: if_acmpeq 0e8
      // 047: aload 11
      // 049: aload 19
      // 04b: ifnull 06f
      // 04e: goto 05c
      // 051: ldc2_w 197414756944056773
      // 054: lload 12
      // 056: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: ifnull 0e8
      // 05f: goto 06d
      // 062: ldc2_w 197414756944056773
      // 065: lload 12
      // 067: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: aload 11
      // 06f: fload 4
      // 071: f2d
      // 072: fload 5
      // 074: f2d
      // 075: aload 7
      // 077: fload 6
      // 079: f2d
      // 07a: invokevirtual a/CEO.F (D)D
      // 07d: ldc2_w 2.0
      // 080: dmul
      // 081: ldc2_w 4.0
      // 084: dadd
      // 085: invokevirtual a/RA.f (DDD)Z
      // 088: ifeq 0e8
      // 08b: aload 0
      // 08c: aload 1
      // 08d: fload 2
      // 08e: fload 3
      // 08f: fload 4
      // 091: fload 5
      // 093: fload 6
      // 095: aload 7
      // 097: aload 8
      // 099: fload 9
      // 09b: aload 10
      // 09d: aconst_null
      // 09e: invokevirtual a/_F.Q (La/FQ;FFFFFLa/CEO;La/N8;FLa/pD;La/RA;)V
      // 0a1: aload 0
      // 0a2: aload 1
      // 0a3: fload 2
      // 0a4: aload 11
      // 0a6: invokevirtual a/RA._5 ()D
      // 0a9: d2f
      // 0aa: fadd
      // 0ab: fload 3
      // 0ac: aload 11
      // 0ae: invokevirtual a/RA._S ()D
      // 0b1: d2f
      // 0b2: fadd
      // 0b3: aload 11
      // 0b5: invokevirtual a/RA._p ()D
      // 0b8: d2f
      // 0b9: aload 11
      // 0bb: invokevirtual a/RA._y ()D
      // 0be: d2f
      // 0bf: fload 6
      // 0c1: aload 7
      // 0c3: aload 11
      // 0c5: invokevirtual a/RA.cX ()La/G4;
      // 0c8: bipush 1
      // 0c9: anewarray 4
      // 0cc: dup_x1
      // 0cd: swap
      // 0ce: bipush 0
      // 0cf: swap
      // 0d0: aastore
      // 0d1: invokestatic a/_F.u ([Ljava/lang/Object;)La/N8;
      // 0d4: fload 9
      // 0d6: aload 10
      // 0d8: aconst_null
      // 0d9: invokevirtual a/_F.Q (La/FQ;FFFFFLa/CEO;La/N8;FLa/pD;La/RA;)V
      // 0dc: return
      // 0dd: ldc2_w 197414756944056773
      // 0e0: lload 12
      // 0e2: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 10
      // 0ea: fload 6
      // 0ec: f2d
      // 0ed: invokestatic a/LG.e (La/pD;D)La/LG;
      // 0f0: aload 7
      // 0f2: invokevirtual a/LG.s (La/CEO;)La/LG;
      // 0f5: astore 20
      // 0f7: getstatic a/Rt.e [I
      // 0fa: aload 1
      // 0fb: invokevirtual a/FQ.ordinal ()I
      // 0fe: iaload
      // 0ff: tableswitch 266 1 3 25 25 182
      // 118: aload 0
      // 119: lload 14
      // 11b: bipush 1
      // 11c: anewarray 4
      // 11f: dup_x2
      // 120: dup_x2
      // 121: pop
      // 122: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 125: bipush 0
      // 126: swap
      // 127: aastore
      // 128: invokevirtual a/_F.B ([Ljava/lang/Object;)La/gm;
      // 12b: fload 2
      // 12c: aload 19
      // 12e: ifnull 18e
      // 131: goto 13f
      // 134: ldc2_w 197414756944056773
      // 137: lload 12
      // 139: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: athrow
      // 13f: fload 3
      // 140: fload 4
      // 142: fload 5
      // 144: invokevirtual a/gm.g (FFFF)La/gm;
      // 147: new a/G4
      // 14a: dup
      // 14b: aload 8
      // 14d: invokevirtual a/N8.BH ()F
      // 150: f2d
      // 151: aload 8
      // 153: invokevirtual a/N8.Bp ()F
      // 156: f2d
      // 157: aload 8
      // 159: invokevirtual a/N8.BP ()F
      // 15c: f2d
      // 15d: aload 8
      // 15f: invokevirtual a/N8.BR ()F
      // 162: f2d
      // 163: invokespecial a/G4.<init> (DDDD)V
      // 166: invokevirtual a/gm.y (La/G4;)La/gm;
      // 169: aload 1
      // 16a: getstatic a/FQ.a La/FQ;
      // 16d: if_acmpne 192
      // 170: goto 17e
      // 173: ldc2_w 197414756944056773
      // 176: lload 12
      // 178: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: fload 9
      // 180: goto 18e
      // 183: ldc2_w 197414756944056773
      // 186: lload 12
      // 188: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: f2d
      // 18f: goto 193
      // 192: dconst_0
      // 193: invokevirtual a/gm.W (D)La/gm;
      // 196: aload 11
      // 198: invokevirtual a/gm.i (La/RA;)La/gm;
      // 19b: invokestatic a/VM.R ()La/VM;
      // 19e: invokevirtual a/gm.C (La/VM;)La/gT;
      // 1a1: checkcast a/gm
      // 1a4: aload 20
      // 1a6: invokevirtual a/gm.I (La/LG;)La/gT;
      // 1a9: checkcast a/gm
      // 1ac: aload 0
      // 1ad: invokevirtual a/gm.k (La/p3;)V
      // 1b0: aload 19
      // 1b2: ifnonnull 209
      // 1b5: aload 0
      // 1b6: iload 16
      // 1b8: i2s
      // 1b9: iload 17
      // 1bb: iload 18
      // 1bd: i2c
      // 1be: bipush 3
      // 1bf: anewarray 4
      // 1c2: dup_x1
      // 1c3: swap
      // 1c4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c7: bipush 2
      // 1c8: swap
      // 1c9: aastore
      // 1ca: dup_x1
      // 1cb: swap
      // 1cc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1cf: bipush 1
      // 1d0: swap
      // 1d1: aastore
      // 1d2: dup_x1
      // 1d3: swap
      // 1d4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d7: bipush 0
      // 1d8: swap
      // 1d9: aastore
      // 1da: invokevirtual a/_F.v ([Ljava/lang/Object;)La/g4;
      // 1dd: fload 2
      // 1de: fload 3
      // 1df: fload 4
      // 1e1: fload 5
      // 1e3: invokevirtual a/g4.Z (FFFF)La/g4;
      // 1e6: invokestatic a/VM.R ()La/VM;
      // 1e9: invokevirtual a/g4.C (La/VM;)La/gT;
      // 1ec: checkcast a/g4
      // 1ef: aload 20
      // 1f1: invokevirtual a/g4.I (La/LG;)La/gT;
      // 1f4: checkcast a/g4
      // 1f7: aload 0
      // 1f8: invokevirtual a/g4.k (La/p3;)V
      // 1fb: goto 209
      // 1fe: ldc2_w 197414756944056773
      // 201: lload 12
      // 203: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: athrow
      // 209: return
      // try (37 -> 43): 44 java/lang/IllegalArgumentException
      // try (40 -> 49): 50 java/lang/IllegalArgumentException
      // try (55 -> 117): 117 java/lang/IllegalArgumentException
      // try (128 -> 148): 149 java/lang/IllegalArgumentException
      // try (133 -> 176): 177 java/lang/IllegalArgumentException
      // try (153 -> 182): 183 java/lang/IllegalArgumentException
      // try (190 -> 243): 244 java/lang/IllegalArgumentException
   }

   private static N8 u(Object[] var0) {
      G4 var1 = (G4)var0[0];
      return new N8((float)var1.ga(), (float)var1.gJ(), (float)var1.gl(), (float)var1.gC());
   }

   public void g(float var1, float var2, float var3, float var4, float var5, N8 var6, pD var7) {
      this.S(FQ.a, var1, var2, var3, var4, var6, var5, var7);
   }

   public void U(float var1, float var2, float var3, float var4, float var5, N8 var6, pD var7, RA var8) {
      long var9 = a ^ 43845389412975L;
      long var11 = var9 ^ 87483780869385L;
      this.B(new Object[]{var11}).g(var1, var2, var3, var4).y(new G4(var6.BH(), var6.Bp(), var6.BP(), var6.BR())).W(var5).i(var8).C(VM.q(var7)).k(this);
   }

   public void y(Ra var1, float var2, N8 var3, pD var4) {
      this.S(FQ.a, var1.v(), var1.l(), var1.c(), var1.n(), var3, var2, var4);
   }

   public void h(yR var1, float var2, float var3, float var4, float var5, float var6, N8 var7) {
      this.g(var1, var2, var3, var4, var5, var6, var7, od.T);
   }

   public void g(yR var1, float var2, float var3, float var4, float var5, float var6, N8 var7, pD var8) {
      this.w(FQ.a, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public void u(float var1, float var2, float var3, float var4, float var5, CEO var6, N8 var7, pD var8) {
      this.m(FQ.b, var1, var2, var3, var4, var5, var6, var7, 7.0F, var8);
   }

   public void O(FQ var1, float var2, float var3, float var4, float var5, float var6, CEO var7, N8 var8, float var9, pD var10) {
      this.m(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public void I(pL var1, pL var2, pL var3, pL var4, float var5, pD var6) {
      this.f(var1, var2, var3, var4, var5, 1.5F, var6);
   }

   public void f(pL var1, pL var2, pL var3, pL var4, float var5, float var6, pD var7) {
      long var8 = a ^ 90685582220918L;
      long var10 = var8 ^ 67126719279355L;
      this.S(new Object[]{var10}).j(var1, var2, var3, var4).O(var6).I(LG.e(var7, var5).T(sE.i)).k(this);
   }

   public void t(float var1, float var2, float var3, float var4, float var5, float var6, pD var7) {
      this.P(var1, var2, var3, var4, var5, var6, var7, 1.5F);
   }

   public void P(float var1, float var2, float var3, float var4, float var5, float var6, pD var7, float var8) {
      this.F(var1, var2, var3, var3, var4, (float)Math.toRadians(var5), (float)Math.toRadians(var6), var8, var7);
   }

   public void X(float var1, float var2, float var3, float var4, float var5, float var6, pD var7) {
      this.v(var1, var2, var3, var3, var4, var5, var6, var7);
   }

   public void z(Ra var1, float var2, float var3, float var4, pD var5) {
      this.v(var1.v(), var1.l(), var1.c(), var1.n(), var2, var3, var4, var5);
   }

   public void v(float var1, float var2, float var3, float var4, float var5, float var6, float var7, pD var8) {
      this.F(var1, var2, var3, var4, var5, var6, var7, 1.5F, var8);
   }

   public void F(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, pD var9) {
      long var10 = a ^ 136280439941697L;
      long var12 = var10 ^ 125339331960126L;
      float var14 = Math.max(Math.min(var3, var4) * 0.5F, 0.0F);
      this.J(new Object[]{var12}).P(var1, var2, var3, var4, var6, var7).L(Math.max(var14 - var5, 0.0F)).l(var14).q(var8).g(true).C(VM.q(var9)).k(this);
   }

   public void h(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, pD var9) {
      long var10 = a ^ 52517412655844L;
      long var12 = var10 ^ 41572008994203L;
      this.J(new Object[]{var12}).P(var1, var2, var3, var4, var7, var8).L(var5).l(var6).C(VM.q(var9)).k(this);
   }

   public void k(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, pD var9) {
      this.h(var1, var2, var3, var4, var5, var6, (float)Math.toRadians(var7), (float)Math.toRadians(var8), var9);
   }

   public void c(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, pD var9) {
      long var10 = a ^ 26693043735009L;
      long var12 = var10 ^ 20110648426142L;
      this.J(new Object[]{var12}).P(var1, var2, var3, var4, var7, var8).L(var5).l(var6).g(true).C(VM.q(var9)).k(this);
   }

   public void J(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, pD var9) {
      this.c(var1, var2, var3, var4, var5, var6, (float)Math.toRadians(var7), (float)Math.toRadians(var8), var9);
   }

   public void U(yR var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, pD var10) {
      long var11 = a ^ 21714750024245L;
      long var13 = var11 ^ 28257908677962L;
      long var15 = var11 ^ 52538414463682L;
      gV var10000 = this.J(new Object[]{var13}).P(var2, var3, var4, var5, var8, var9).L(var6).l(var7);
      Object[] var10009 = new Object[]{null, null, null, null, null, null, 1.0F};
      var10009[5] = 1.0F;
      var10009[4] = 0.0F;
      var10009[3] = var15;
      var10009[2] = 0.0F;
      var10009[1] = var10;
      var10009[0] = var1;
      var10000.C(VM.q(Ea.w(var10009))).k(this);
   }

   public void v(yR var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, pD var10) {
      this.U(var1, var2, var3, var4, var5, var6, var7, (float)Math.toRadians(var8), (float)Math.toRadians(var9), var10);
   }

   public void I(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, od var9) {
      long var10 = a ^ 54808458165499L;
      long var12 = var10 ^ 65788224473988L;
      this.J(new Object[]{var12}).P(var1, var2, var3, var4, var7, var8).L(var5).l(var6).C(VM.R().m(var9.S() / 255.0)).a(aN.m()).k(this);
   }

   public void r(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, od var9) {
      this.I(var1, var2, var3, var4, var5, var6, (float)Math.toRadians(var7), (float)Math.toRadians(var8), var9);
   }

   public void p(float param1, float param2, float param3, float param4, float param5, float param6, float param7, float param8, float param9, float param10) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_F.a J
      // 03: ldc2_w 102368731513418
      // 06: lxor
      // 07: lstore 11
      // 09: ldc2_w -3327329547608384861
      // 0c: lload 11
      // 0e: invokedynamic h (JJ)[La/AY; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: invokestatic a/_P.y ()La/Wf;
      // 16: astore 14
      // 18: astore 13
      // 1a: invokestatic a/CN.V ()Z
      // 1d: aload 13
      // 1f: ifnull 57
      // 22: ifeq 54
      // 25: goto 33
      // 28: ldc2_w -3327296766198168917
      // 2b: lload 11
      // 2d: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 0
      // 34: fload 1
      // 35: fload 2
      // 36: fload 3
      // 37: fload 4
      // 39: fload 5
      // 3b: fload 6
      // 3d: fload 7
      // 3f: fload 8
      // 41: fload 9
      // 43: fload 10
      // 45: invokevirtual a/_F.o (FFFFFFFFFF)V
      // 48: return
      // 49: ldc2_w -3327296766198168917
      // 4c: lload 11
      // 4e: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: invokestatic a/CN.Q ()Z
      // 57: ifeq 82
      // 5a: aload 0
      // 5b: fload 1
      // 5c: fload 2
      // 5d: fload 3
      // 5e: fload 4
      // 60: fload 5
      // 62: fload 6
      // 64: fload 7
      // 66: fload 8
      // 68: getstatic a/od.T La/od;
      // 6b: fload 9
      // 6d: f2d
      // 6e: invokevirtual a/od.k (D)La/od;
      // 71: invokevirtual a/_F.I (FFFFFFFFLa/od;)V
      // 74: goto 82
      // 77: ldc2_w -3327296766198168917
      // 7a: lload 11
      // 7c: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 14
      // 84: invokevirtual a/Wf.u ()La/pD;
      // 87: invokestatic a/CN.H ()F
      // 8a: fload 9
      // 8c: fmul
      // 8d: f2d
      // 8e: invokeinterface a/pD.c (D)La/pD; 3
      // 93: astore 15
      // 95: aload 0
      // 96: fload 1
      // 97: fload 2
      // 98: fload 3
      // 99: fload 4
      // 9b: fload 5
      // 9d: fload 6
      // 9f: fload 7
      // a1: fload 8
      // a3: aload 15
      // a5: invokevirtual a/_F.h (FFFFFFFFLa/pD;)V
      // a8: return
      // try (10 -> 14): 15 java/lang/IllegalArgumentException
      // try (13 -> 32): 32 java/lang/IllegalArgumentException
      // try (37 -> 52): 53 java/lang/IllegalArgumentException
   }

   public void o(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      long var11 = a ^ 117429328856854L;
      long var13 = var11 ^ 106384997953641L;
      b<"h">(-3130348428657549313L, var11);
      Wf var16 = _P.y();
      float var17 = var16.D() * (1.0F - var10 * 0.5F);

      try {
         this.J(new Object[]{var13}).P(var1, var2, var3, var4, var7, var8).L(var5).l(var6).C(VM.R().m(var9)).a(a.D.q().O(var17)).k(this);
         if (!b<"h">(-3130390622931447731L, var11)) {
            b<"h">(new AY[3], -3130466182613460226L, var11);
         }
      } catch (IllegalArgumentException var18) {
         throw b<"h">(var18, -3130240403849230345L, var11);
      }
   }

   public void M(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      this.p(var1, var2, var3, var4, var5, var6, (float)Math.toRadians(var7), (float)Math.toRadians(var8), var9, var10);
   }

   public void h(float var1, float var2, float var3, float var4, N8 var5, pD var6) {
      this.S(FQ.b, var1, var2, var3, var4, var5, 7.0F, var6);
   }

   public void D(float var1, float var2, float var3, float var4, N8 var5, pD var6, float var7) {
      long var8 = a ^ 112451657233596L;
      long var10 = var8 ^ 15626607768538L;
      this.B(new Object[]{var10}).g(var1, var2, var3, var4).y(new G4(var5.BH(), var5.Bp(), var5.BP(), var5.BR())).a(var7).C(VM.q(var6)).k(this);
   }

   public void Y(float var1, float var2, float var3, float var4, N8 var5) {
      long var6 = a ^ 97554018224L;
      long var8 = var6 ^ 114791018326230L;
      this.B(new Object[]{var8}).g(var1, var2, var3, var4).y(new G4(var5.BH(), var5.Bp(), var5.BP(), var5.BR())).C(VM.q(Ea.I(d, B))).k(this);
   }

   public void q(float param1, float param2, float param3, float param4, N8 param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_F.a J
      // 03: ldc2_w 413000782470
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -4530992733581014417
      // 0c: lload 6
      // 0e: invokedynamic h (JJ)[La/AY; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: fload 3
      // 16: fconst_0
      // 17: aload 8
      // 19: ifnull 3f
      // 1c: fcmpl
      // 1d: ifle 5f
      // 20: goto 2e
      // 23: ldc2_w -4530818849610608025
      // 26: lload 6
      // 28: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: fload 4
      // 30: fconst_0
      // 31: goto 3f
      // 34: ldc2_w -4530818849610608025
      // 37: lload 6
      // 39: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: fcmpl
      // 40: ifle 5f
      // 43: aload 0
      // 44: fload 1
      // 45: fload 2
      // 46: fload 3
      // 47: fload 4
      // 49: aload 5
      // 4b: getstatic a/_F.i La/pD;
      // 4e: invokevirtual a/_F.N (FFFFLa/N8;La/pD;)V
      // 51: goto 5f
      // 54: ldc2_w -4530818849610608025
      // 57: lload 6
      // 59: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: return
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (12 -> 21): 22 java/lang/IllegalArgumentException
      // try (26 -> 36): 37 java/lang/IllegalArgumentException
   }

   public void N(float var1, float var2, float var3, float var4, N8 var5, pD var6) {
      long var7 = a ^ 8361095585354L;
      long var9 = var7 ^ 123054358468908L;
      this.B(new Object[]{var9}).g(var1, var2, var3, var4).y(new G4(var5.BH(), var5.Bp(), var5.BP(), var5.BR())).C(VM.q(Ea.f(var6))).k(this);
   }

   public void Q(float var1, float var2, float var3, float var4, N8 var5, od var6) {
      Object[] var10009 = new Object[]{null, null, null, var4, var5, var6.m(0.0), var6.m(255.0)};
      var10009[2] = var3;
      var10009[1] = var2;
      var10009[0] = var1;
      this.H(var10009);
   }

   public void r(float var1, float var2, float var3, float var4, N8 var5, od var6) {
      try {
         if (var6.S() < 255.0F) {
            this.q(var1, var2, var3, var4, var5);
         }
      } catch (IllegalArgumentException var7) {
         throw a(var7);
      }

      this.W(var1, var2, var3, var4, var5, var6);
   }

   private void H(Object[] var1) {
      od var2 = (od)var1[5];
      float var8 = (Float)var1[1];
      od var4 = (od)var1[6];
      float var5 = (Float)var1[3];
      float var6 = (Float)var1[0];
      float var7 = (Float)var1[2];
      N8 var3 = (N8)var1[4];
      this.N(var6, var8, var7, var5, var3, Ea.I(new od[]{var2, var4}, X));
   }

   public void l(yR var1, Ra var2) {
      this.A(var1, var2.v(), var2.l(), var2.c(), var2.n(), od.T);
   }

   public void o(yR var1, Ra var2, pD var3) {
      this.A(var1, var2.v(), var2.l(), var2.c(), var2.n(), var3);
   }

   public void n(yR var1, float var2, float var3, float var4, float var5) {
      this.A(var1, var2, var3, var4, var5, od.T);
   }

   public void A(yR var1, float var2, float var3, float var4, float var5, pD var6) {
      long var7 = a ^ 21146540054569L;
      long var9 = var7 ^ 11930357038100L;
      this.l(new Object[]{var9}).c(var1, var2, var3, var4, var5).P(var6).k(this);
   }

   public void j(yR var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, pD var10) {
      long var11 = a ^ 2876385692973L;
      long var13 = var11 ^ 30236121098512L;
      this.l(new Object[]{var13}).c(var1, var2, var3, var4, var5).z(var6, var7, var8, var9).P(var10).k(this);
   }

   public void W(yR var1, float var2, float var3, float var4, float var5, N8 var6) {
      this.Z(var1, var2, var3, var4, var5, var6, od.T);
   }

   public void Z(yR var1, float var2, float var3, float var4, float var5, N8 var6, pD var7) {
      long var8 = a ^ 136574571725631L;
      long var10 = var8 ^ 111965207144194L;
      this.l(new Object[]{var10}).c(var1, var2, var3, var4, var5).L(new G4(var6.BH(), var6.Bp(), var6.BP(), var6.BR())).P(var7).k(this);
   }

   public void N(yR var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, pD var10) {
      long var11 = a ^ 82784780464470L;
      long var13 = var11 ^ 90883753891179L;
      this.l(new Object[]{var13}).c(var1, var2, var3, var4, var5).z(var6, var7, var8, var9).P(var10).k(this);
   }

   public void w(FQ param1, yR param2, float param3, float param4, float param5, float param6, float param7, N8 param8, pD param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/_F.a J
      // 003: ldc2_w 37887093858227
      // 006: lxor
      // 007: lstore 10
      // 009: lload 10
      // 00b: dup2
      // 00c: ldc2_w 65520102947726
      // 00f: lxor
      // 010: lstore 12
      // 012: dup2
      // 013: ldc2_w 63052499084834
      // 016: lxor
      // 017: dup2
      // 018: bipush 48
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 14
      // 01e: dup2
      // 01f: bipush 16
      // 021: lshl
      // 022: bipush 32
      // 024: lushr
      // 025: l2i
      // 026: istore 15
      // 028: dup2
      // 029: bipush 48
      // 02b: lshl
      // 02c: bipush 48
      // 02e: lushr
      // 02f: l2i
      // 030: istore 16
      // 032: pop2
      // 033: dup2
      // 034: ldc2_w 32994219036484
      // 037: lxor
      // 038: lstore 17
      // 03a: pop2
      // 03b: ldc2_w 5488634537355347802
      // 03e: lload 10
      // 040: invokedynamic h (JJ)[La/AY; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: astore 19
      // 047: getstatic a/Rt.e [I
      // 04a: aload 1
      // 04b: invokevirtual a/FQ.ordinal ()I
      // 04e: iaload
      // 04f: tableswitch 320 1 4 29 29 149 300
      // 06c: aload 0
      // 06d: lload 12
      // 06f: bipush 1
      // 070: anewarray 4
      // 073: dup_x2
      // 074: dup_x2
      // 075: pop
      // 076: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 079: bipush 0
      // 07a: swap
      // 07b: aastore
      // 07c: invokevirtual a/_F.l ([Ljava/lang/Object;)La/gB;
      // 07f: aload 2
      // 080: fload 3
      // 081: fload 4
      // 083: fload 5
      // 085: fload 6
      // 087: invokevirtual a/gB.c (La/yR;FFFF)La/gB;
      // 08a: new a/G4
      // 08d: dup
      // 08e: aload 8
      // 090: invokevirtual a/N8.BH ()F
      // 093: f2d
      // 094: aload 8
      // 096: invokevirtual a/N8.Bp ()F
      // 099: f2d
      // 09a: aload 8
      // 09c: invokevirtual a/N8.BP ()F
      // 09f: f2d
      // 0a0: aload 8
      // 0a2: invokevirtual a/N8.BR ()F
      // 0a5: f2d
      // 0a6: invokespecial a/G4.<init> (DDDD)V
      // 0a9: invokevirtual a/gB.L (La/G4;)La/gB;
      // 0ac: aload 1
      // 0ad: getstatic a/FQ.a La/FQ;
      // 0b0: if_acmpne 0d2
      // 0b3: goto 0c1
      // 0b6: ldc2_w 5488320418418155346
      // 0b9: lload 10
      // 0bb: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: fload 7
      // 0c3: f2d
      // 0c4: goto 0d3
      // 0c7: ldc2_w 5488320418418155346
      // 0ca: lload 10
      // 0cc: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: dconst_0
      // 0d3: invokevirtual a/gB.M (D)La/gB;
      // 0d6: aload 9
      // 0d8: invokevirtual a/gB.P (La/pD;)La/gB;
      // 0db: aload 0
      // 0dc: invokevirtual a/gB.k (La/p3;)V
      // 0df: aload 19
      // 0e1: ifnonnull 18f
      // 0e4: aload 0
      // 0e5: iload 14
      // 0e7: i2s
      // 0e8: iload 15
      // 0ea: iload 16
      // 0ec: i2c
      // 0ed: bipush 3
      // 0ee: anewarray 4
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f6: bipush 2
      // 0f7: swap
      // 0f8: aastore
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fe: bipush 1
      // 0ff: swap
      // 100: aastore
      // 101: dup_x1
      // 102: swap
      // 103: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 106: bipush 0
      // 107: swap
      // 108: aastore
      // 109: invokevirtual a/_F.v ([Ljava/lang/Object;)La/g4;
      // 10c: fload 3
      // 10d: fload 4
      // 10f: fload 5
      // 111: fload 6
      // 113: invokevirtual a/g4.Z (FFFF)La/g4;
      // 116: aload 2
      // 117: aload 9
      // 119: fconst_0
      // 11a: lload 17
      // 11c: fconst_0
      // 11d: fconst_1
      // 11e: fconst_1
      // 11f: bipush 7
      // 121: anewarray 4
      // 124: dup_x1
      // 125: swap
      // 126: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 129: bipush 6
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x1
      // 12e: swap
      // 12f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 132: bipush 5
      // 133: swap
      // 134: aastore
      // 135: dup_x1
      // 136: swap
      // 137: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 13a: bipush 4
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x2
      // 13e: dup_x2
      // 13f: pop
      // 140: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 143: bipush 3
      // 144: swap
      // 145: aastore
      // 146: dup_x1
      // 147: swap
      // 148: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 14b: bipush 2
      // 14c: swap
      // 14d: aastore
      // 14e: dup_x1
      // 14f: swap
      // 150: bipush 1
      // 151: swap
      // 152: aastore
      // 153: dup_x1
      // 154: swap
      // 155: bipush 0
      // 156: swap
      // 157: aastore
      // 158: invokestatic a/Ea.w ([Ljava/lang/Object;)La/pD;
      // 15b: invokestatic a/VM.q (La/pD;)La/VM;
      // 15e: invokevirtual a/g4.C (La/VM;)La/gT;
      // 161: checkcast a/g4
      // 164: aload 0
      // 165: invokevirtual a/g4.k (La/p3;)V
      // 168: aload 19
      // 16a: ifnonnull 18f
      // 16d: goto 17b
      // 170: ldc2_w 5488320418418155346
      // 173: lload 10
      // 175: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: athrow
      // 17b: new java/lang/IllegalArgumentException
      // 17e: dup
      // 17f: aconst_null
      // 180: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 183: athrow
      // 184: ldc2_w 5488320418418155346
      // 187: lload 10
      // 189: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: athrow
      // 18f: return
      // try (41 -> 83): 84 java/lang/IllegalArgumentException
      // try (46 -> 91): 91 java/lang/IllegalArgumentException
      // try (96 -> 193): 194 java/lang/IllegalArgumentException
      // try (103 -> 203): 203 java/lang/IllegalArgumentException
   }

   public void H(float var1, float var2, float var3, float var4, od var5, float var6, float var7, N8 var8) {
      this.E(FQ.a, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public void E(FQ param1, float param2, float param3, float param4, float param5, od param6, float param7, float param8, N8 param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/_F.a J
      // 003: ldc2_w 139848793441681
      // 006: lxor
      // 007: lstore 10
      // 009: lload 10
      // 00b: dup2
      // 00c: ldc2_w 25570068202231
      // 00f: lxor
      // 010: lstore 12
      // 012: dup2
      // 013: ldc2_w 110075157806080
      // 016: lxor
      // 017: dup2
      // 018: bipush 48
      // 01a: lushr
      // 01b: l2i
      // 01c: istore 14
      // 01e: dup2
      // 01f: bipush 16
      // 021: lshl
      // 022: bipush 32
      // 024: lushr
      // 025: l2i
      // 026: istore 15
      // 028: dup2
      // 029: bipush 48
      // 02b: lshl
      // 02c: bipush 48
      // 02e: lushr
      // 02f: l2i
      // 030: istore 16
      // 032: pop2
      // 033: pop2
      // 034: ldc2_w -3023655549139739272
      // 037: lload 10
      // 039: invokedynamic h (JJ)[La/AY; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: aload 6
      // 040: fload 7
      // 042: f2d
      // 043: dconst_0
      // 044: ldc2_w 0.5
      // 047: bipush 4
      // 048: anewarray 4
      // 04b: dup_x2
      // 04c: dup_x2
      // 04d: pop
      // 04e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 051: bipush 3
      // 052: swap
      // 053: aastore
      // 054: dup_x2
      // 055: dup_x2
      // 056: pop
      // 057: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 05a: bipush 2
      // 05b: swap
      // 05c: aastore
      // 05d: dup_x2
      // 05e: dup_x2
      // 05f: pop
      // 060: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 063: bipush 1
      // 064: swap
      // 065: aastore
      // 066: dup_x1
      // 067: swap
      // 068: bipush 0
      // 069: swap
      // 06a: aastore
      // 06b: invokestatic a/Ea.n ([Ljava/lang/Object;)La/pD;
      // 06e: astore 18
      // 070: astore 17
      // 072: getstatic a/Rt.e [I
      // 075: aload 1
      // 076: invokevirtual a/FQ.ordinal ()I
      // 079: iaload
      // 07a: tableswitch 279 1 4 30 30 176 259
      // 098: aload 0
      // 099: lload 12
      // 09b: bipush 1
      // 09c: anewarray 4
      // 09f: dup_x2
      // 0a0: dup_x2
      // 0a1: pop
      // 0a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a5: bipush 0
      // 0a6: swap
      // 0a7: aastore
      // 0a8: invokevirtual a/_F.B ([Ljava/lang/Object;)La/gm;
      // 0ab: fload 2
      // 0ac: aload 17
      // 0ae: ifnull 10e
      // 0b1: goto 0bf
      // 0b4: ldc2_w -3024110989689436816
      // 0b7: lload 10
      // 0b9: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: fload 3
      // 0c0: fload 4
      // 0c2: fload 5
      // 0c4: invokevirtual a/gm.g (FFFF)La/gm;
      // 0c7: new a/G4
      // 0ca: dup
      // 0cb: aload 9
      // 0cd: invokevirtual a/N8.BH ()F
      // 0d0: f2d
      // 0d1: aload 9
      // 0d3: invokevirtual a/N8.Bp ()F
      // 0d6: f2d
      // 0d7: aload 9
      // 0d9: invokevirtual a/N8.BP ()F
      // 0dc: f2d
      // 0dd: aload 9
      // 0df: invokevirtual a/N8.BR ()F
      // 0e2: f2d
      // 0e3: invokespecial a/G4.<init> (DDDD)V
      // 0e6: invokevirtual a/gm.y (La/G4;)La/gm;
      // 0e9: aload 1
      // 0ea: getstatic a/FQ.a La/FQ;
      // 0ed: if_acmpne 112
      // 0f0: goto 0fe
      // 0f3: ldc2_w -3024110989689436816
      // 0f6: lload 10
      // 0f8: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: fload 8
      // 100: goto 10e
      // 103: ldc2_w -3024110989689436816
      // 106: lload 10
      // 108: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: f2d
      // 10f: goto 113
      // 112: dconst_0
      // 113: invokevirtual a/gm.W (D)La/gm;
      // 116: aload 18
      // 118: invokestatic a/VM.q (La/pD;)La/VM;
      // 11b: invokevirtual a/gm.C (La/VM;)La/gT;
      // 11e: checkcast a/gm
      // 121: aload 0
      // 122: invokevirtual a/gm.k (La/p3;)V
      // 125: aload 17
      // 127: ifnonnull 191
      // 12a: aload 0
      // 12b: iload 14
      // 12d: i2s
      // 12e: iload 15
      // 130: iload 16
      // 132: i2c
      // 133: bipush 3
      // 134: anewarray 4
      // 137: dup_x1
      // 138: swap
      // 139: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13c: bipush 2
      // 13d: swap
      // 13e: aastore
      // 13f: dup_x1
      // 140: swap
      // 141: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 144: bipush 1
      // 145: swap
      // 146: aastore
      // 147: dup_x1
      // 148: swap
      // 149: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14c: bipush 0
      // 14d: swap
      // 14e: aastore
      // 14f: invokevirtual a/_F.v ([Ljava/lang/Object;)La/g4;
      // 152: fload 2
      // 153: fload 3
      // 154: fload 4
      // 156: fload 5
      // 158: invokevirtual a/g4.Z (FFFF)La/g4;
      // 15b: aload 18
      // 15d: invokestatic a/VM.q (La/pD;)La/VM;
      // 160: invokevirtual a/g4.C (La/VM;)La/gT;
      // 163: checkcast a/g4
      // 166: aload 0
      // 167: invokevirtual a/g4.k (La/p3;)V
      // 16a: aload 17
      // 16c: ifnonnull 191
      // 16f: goto 17d
      // 172: ldc2_w -3024110989689436816
      // 175: lload 10
      // 177: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: new java/lang/IllegalArgumentException
      // 180: dup
      // 181: aconst_null
      // 182: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 185: athrow
      // 186: ldc2_w -3024110989689436816
      // 189: lload 10
      // 18b: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: athrow
      // 191: return
      // try (72 -> 92): 93 java/lang/IllegalArgumentException
      // try (77 -> 120): 121 java/lang/IllegalArgumentException
      // try (97 -> 126): 127 java/lang/IllegalArgumentException
      // try (134 -> 183): 184 java/lang/IllegalArgumentException
      // try (143 -> 193): 193 java/lang/IllegalArgumentException
   }

   public void N(float var1, float var2, float var3, float var4, float var5, N8 var6, float var7) {
      this.P(FQ.a, var1, var2, var3, var4, var5, var6, var7);
   }

   public void x(float var1, float var2, float var3, float var4, float var5, N8 var6, float var7, float var8) {
      long var9 = a ^ 133507070881875L;
      long var11 = var9 ^ 95432647634811L;
      FQ var10001 = FQ.a;
      Object[] var10012 = new Object[]{null, null, null, null, null, null, null, var6, var8, aN.X(var7)};
      var10012[6] = var11;
      var10012[5] = var5;
      var10012[4] = var4;
      var10012[3] = var3;
      var10012[2] = var2;
      var10012[1] = var1;
      var10012[0] = var10001;
      this.v(var10012);
   }

   public void D(Ra var1, float var2, N8 var3, float var4) {
      this.P(FQ.a, var1.v(), var1.l(), var1.c(), var1.n(), var2, var3, var4);
   }

   public void P(FQ var1, float var2, float var3, float var4, float var5, float var6, N8 var7, float var8) {
      long var9 = a ^ 53551218311059L;
      long var11 = var9 ^ 34168375287995L;
      Object[] var10012 = new Object[]{null, null, null, null, null, null, null, var7, var8, aN.m()};
      var10012[6] = var11;
      var10012[5] = var6;
      var10012[4] = var5;
      var10012[3] = var4;
      var10012[2] = var3;
      var10012[1] = var2;
      var10012[0] = var1;
      this.v(var10012);
   }

   private void v(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 6
      // 004: aaload
      // 005: checkcast java/lang/Long
      // 008: invokevirtual java/lang/Long.longValue ()J
      // 00b: lstore 9
      // 00d: dup
      // 00e: bipush 2
      // 00f: aaload
      // 010: checkcast java/lang/Float
      // 013: invokevirtual java/lang/Float.floatValue ()F
      // 016: fstore 11
      // 018: dup
      // 019: bipush 8
      // 01b: aaload
      // 01c: checkcast java/lang/Float
      // 01f: invokevirtual java/lang/Float.floatValue ()F
      // 022: fstore 2
      // 023: dup
      // 024: bipush 4
      // 025: aaload
      // 026: checkcast java/lang/Float
      // 029: invokevirtual java/lang/Float.floatValue ()F
      // 02c: fstore 8
      // 02e: dup
      // 02f: bipush 3
      // 030: aaload
      // 031: checkcast java/lang/Float
      // 034: invokevirtual java/lang/Float.floatValue ()F
      // 037: fstore 6
      // 039: dup
      // 03a: bipush 5
      // 03b: aaload
      // 03c: checkcast java/lang/Float
      // 03f: invokevirtual java/lang/Float.floatValue ()F
      // 042: fstore 3
      // 043: dup
      // 044: bipush 1
      // 045: aaload
      // 046: checkcast java/lang/Float
      // 049: invokevirtual java/lang/Float.floatValue ()F
      // 04c: fstore 5
      // 04e: dup
      // 04f: bipush 7
      // 051: aaload
      // 052: checkcast a/N8
      // 055: astore 7
      // 057: dup
      // 058: bipush 0
      // 059: aaload
      // 05a: checkcast a/FQ
      // 05d: astore 4
      // 05f: dup
      // 060: bipush 9
      // 062: aaload
      // 063: checkcast a/aN
      // 066: astore 12
      // 068: pop
      // 069: getstatic a/_F.a J
      // 06c: lload 9
      // 06e: lxor
      // 06f: lstore 9
      // 071: lload 9
      // 073: dup2
      // 074: ldc2_w 65959232654292
      // 077: lxor
      // 078: lstore 13
      // 07a: dup2
      // 07b: ldc2_w 79856139842851
      // 07e: lxor
      // 07f: dup2
      // 080: bipush 48
      // 082: lushr
      // 083: l2i
      // 084: istore 15
      // 086: dup2
      // 087: bipush 16
      // 089: lshl
      // 08a: bipush 32
      // 08c: lushr
      // 08d: l2i
      // 08e: istore 16
      // 090: dup2
      // 091: bipush 48
      // 093: lshl
      // 094: bipush 48
      // 096: lushr
      // 097: l2i
      // 098: istore 17
      // 09a: pop2
      // 09b: pop2
      // 09c: ldc2_w 2245886573110875227
      // 09f: lload 9
      // 0a1: invokedynamic h (JJ)[La/AY; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: astore 18
      // 0a8: getstatic a/Rt.e [I
      // 0ab: aload 4
      // 0ad: invokevirtual a/FQ.ordinal ()I
      // 0b0: iaload
      // 0b1: tableswitch 315 1 4 31 31 199 295
      // 0d0: aload 0
      // 0d1: lload 13
      // 0d3: bipush 1
      // 0d4: anewarray 4
      // 0d7: dup_x2
      // 0d8: dup_x2
      // 0d9: pop
      // 0da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dd: bipush 0
      // 0de: swap
      // 0df: aastore
      // 0e0: invokevirtual a/_F.B ([Ljava/lang/Object;)La/gm;
      // 0e3: fload 5
      // 0e5: aload 18
      // 0e7: ifnull 148
      // 0ea: goto 0f8
      // 0ed: ldc2_w 2245923679416355923
      // 0f0: lload 9
      // 0f2: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: fload 11
      // 0fa: fload 6
      // 0fc: fload 8
      // 0fe: invokevirtual a/gm.g (FFFF)La/gm;
      // 101: new a/G4
      // 104: dup
      // 105: aload 7
      // 107: invokevirtual a/N8.BH ()F
      // 10a: f2d
      // 10b: aload 7
      // 10d: invokevirtual a/N8.Bp ()F
      // 110: f2d
      // 111: aload 7
      // 113: invokevirtual a/N8.BP ()F
      // 116: f2d
      // 117: aload 7
      // 119: invokevirtual a/N8.BR ()F
      // 11c: f2d
      // 11d: invokespecial a/G4.<init> (DDDD)V
      // 120: invokevirtual a/gm.y (La/G4;)La/gm;
      // 123: aload 4
      // 125: getstatic a/FQ.a La/FQ;
      // 128: if_acmpne 14c
      // 12b: goto 139
      // 12e: ldc2_w 2245923679416355923
      // 131: lload 9
      // 133: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: fload 3
      // 13a: goto 148
      // 13d: ldc2_w 2245923679416355923
      // 140: lload 9
      // 142: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: f2d
      // 149: goto 14d
      // 14c: dconst_0
      // 14d: invokevirtual a/gm.W (D)La/gm;
      // 150: invokestatic a/VM.R ()La/VM;
      // 153: fload 2
      // 154: f2d
      // 155: invokevirtual a/VM.m (D)La/VM;
      // 158: invokevirtual a/gm.C (La/VM;)La/gT;
      // 15b: checkcast a/gm
      // 15e: ldc2_w -4833553282611877529
      // 161: lload 9
      // 163: lcmp
      // 164: ifgt 1be
      // 167: aload 12
      // 169: invokevirtual a/gm.a (La/KT;)La/gT;
      // 16c: checkcast a/gm
      // 16f: aload 0
      // 170: invokevirtual a/gm.k (La/p3;)V
      // 173: aload 18
      // 175: ifnonnull 1ec
      // 178: aload 0
      // 179: iload 15
      // 17b: i2s
      // 17c: iload 16
      // 17e: iload 17
      // 180: i2c
      // 181: bipush 3
      // 182: anewarray 4
      // 185: dup_x1
      // 186: swap
      // 187: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18a: bipush 2
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x1
      // 18e: swap
      // 18f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 192: bipush 1
      // 193: swap
      // 194: aastore
      // 195: dup_x1
      // 196: swap
      // 197: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 19a: bipush 0
      // 19b: swap
      // 19c: aastore
      // 19d: invokevirtual a/_F.v ([Ljava/lang/Object;)La/g4;
      // 1a0: fload 5
      // 1a2: fload 11
      // 1a4: fload 6
      // 1a6: fload 8
      // 1a8: invokevirtual a/g4.Z (FFFF)La/g4;
      // 1ab: invokestatic a/VM.R ()La/VM;
      // 1ae: fload 2
      // 1af: f2d
      // 1b0: invokevirtual a/VM.m (D)La/VM;
      // 1b3: invokevirtual a/g4.C (La/VM;)La/gT;
      // 1b6: checkcast a/g4
      // 1b9: aload 12
      // 1bb: invokevirtual a/g4.a (La/KT;)La/gT;
      // 1be: checkcast a/g4
      // 1c1: aload 0
      // 1c2: invokevirtual a/g4.k (La/p3;)V
      // 1c5: aload 18
      // 1c7: ifnonnull 1ec
      // 1ca: goto 1d8
      // 1cd: ldc2_w 2245923679416355923
      // 1d0: lload 9
      // 1d2: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: athrow
      // 1d8: new java/lang/IllegalArgumentException
      // 1db: dup
      // 1dc: aconst_null
      // 1dd: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 1e0: athrow
      // 1e1: ldc2_w 2245923679416355923
      // 1e4: lload 9
      // 1e6: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/_F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: athrow
      // 1ec: return
      // try (96 -> 116): 117 java/lang/IllegalArgumentException
      // try (101 -> 144): 145 java/lang/IllegalArgumentException
      // try (121 -> 150): 151 java/lang/IllegalArgumentException
      // try (158 -> 221): 222 java/lang/IllegalArgumentException
      // try (176 -> 231): 231 java/lang/IllegalArgumentException
   }

   public void q(De var1, float var2, float var3, float var4) {
      this.z(var1, var2, var3, var4, var4, var4, od.T);
   }

   public void v(De var1, float var2, float var3, float var4, pD var5) {
      this.z(var1, var2, var3, var4, var4, var4, var5);
   }

   public void v(De var1, float var2, float var3, float var4, float var5, pD var6) {
      this.z(var1, var2, var3, var4, var4, var5, var6);
   }

   public void z(De var1, float var2, float var3, float var4, float var5, float var6, pD var7) {
      long var8 = a ^ 28016378446606L;
      long var10 = var8 ^ 92931851543622L;
      long var12 = var8 ^ 100453439300146L;
      Dt var10000 = this.J(new Object[]{var10});
      Object[] var10010 = new Object[]{null, null, null, null, null, null, var6, var7};
      var10010[5] = var5;
      var10010[4] = var4;
      var10010[3] = var3;
      var10010[2] = var2;
      var10010[1] = var12;
      var10010[0] = var1;
      var10000.S(var10010);
   }

   public void v(De var1, Ra var2) {
      this.z(var1, var2.v(), var2.l(), var2.c(), var2.n(), var2.c(), od.T);
   }

   public void V(De var1, Ra var2, pD var3) {
      this.z(var1, var2.v(), var2.l(), var2.c(), var2.n(), var2.c(), var3);
   }

   public void p(wi var1, String var2, float var3, float var4, pD var5) {
      long var6 = a ^ 118324248519622L;
      long var8 = var6 ^ 28704707327207L;
      long var10 = var6 ^ 42210695038094L;
      Dt var10000 = this.J(new Object[]{var10});
      Object[] var10008 = new Object[]{null, null, null, null, var4, var5};
      var10008[3] = var3;
      var10008[2] = var8;
      var10008[1] = var2;
      var10008[0] = var1;
      var10000.L(var10008);
   }

   public void c(wi var1, int[] var2, float var3, float var4, pD var5) {
      long var6 = a ^ 114134385770471L;
      long var8 = var6 ^ 31874223622765L;
      long var10 = var6 ^ 46400816797871L;
      Dt var10000 = this.J(new Object[]{var10});
      Object[] var10008 = new Object[]{null, null, null, null, var8, var5};
      var10008[3] = var4;
      var10008[2] = var3;
      var10008[1] = var2;
      var10008[0] = var1;
      var10000.l(var10008);
   }

   public void m(wi var1, String var2, float var3, float var4, pD var5, float var6) {
      long var7 = a ^ 138778597535074L;
      long var9 = var7 ^ 92982612687804L;
      long var11 = var7 ^ 56940976982570L;
      Dt var10000 = this.J(new Object[]{var11});
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var6};
      var10009[5] = var9;
      var10009[4] = var5;
      var10009[3] = var4;
      var10009[2] = var3;
      var10009[1] = var2;
      var10009[0] = var1;
      var10000.r(var10009);
   }

   public void w(wi var1, String var2, float var3, float var4) {
      this.L(var1, var2, var3, var4, od.T);
   }

   public void I(wi var1, int[] var2, float var3, float var4, od var5) {
      long var6 = a ^ 117469892866841L;
      long var8 = var6 ^ 114744238718965L;
      long var10 = var6 ^ 43056586462289L;
      Dt var10000 = this.J(new Object[]{var10});
      Object[] var10008 = new Object[]{null, null, null, null, var4, var5};
      var10008[3] = var3;
      var10008[2] = var8;
      var10008[1] = var2;
      var10008[0] = var1;
      var10000.G(var10008);
   }

   public void L(wi var1, int[] var2, float var3, float var4) {
      this.I(var1, var2, var3, var4, od.T);
   }

   public void L(wi var1, String var2, float var3, float var4, od var5) {
      long var6 = a ^ 11158457632367L;
      long var8 = var6 ^ 78994990014759L;
      long var10 = var6 ^ 124308114938475L;
      Dt var10000 = this.J(new Object[]{var8});
      Object[] var10008 = new Object[]{null, null, null, null, var10, var5};
      var10008[3] = var4;
      var10008[2] = var3;
      var10008[1] = var2;
      var10008[0] = var1;
      var10000.K(var10008);
   }

   public void U(wi var1, String var2, float var3, float var4, pD var5, float var6, float var7, float var8) {
      this.d(var1, var2, var3, var4, var5, var6, var7, var8, 0.0F);
   }

   public void d(wi var1, String var2, float var3, float var4, pD var5, float var6, float var7, float var8, float var9) {
      long var10 = a ^ 7815096755547L;
      long var12 = var10 ^ 38903057355069L;
      long var14 = var10 ^ 82351361491475L;
      Dt var10000 = this.J(new Object[]{var14});
      Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, null, null, var9};
      var10013[9] = false;
      var10013[8] = var8;
      var10013[7] = var7;
      var10013[6] = var6;
      var10013[5] = var5;
      var10013[4] = var12;
      var10013[3] = var4;
      var10013[2] = var3;
      var10013[1] = var2;
      var10013[0] = var1;
      var10000.y(var10013);
   }

   public void F(wi var1, String var2, float var3, float var4, pD var5, float var6, float var7, float var8) {
      this.e(var1, var2, var3, var4, var5, var6, var7, var8, 0.0F);
   }

   public void e(wi var1, String var2, float var3, float var4, pD var5, float var6, float var7, float var8, float var9) {
      long var10 = a ^ 108625729244024L;
      long var12 = var10 ^ 77726777851678L;
      long var14 = var10 ^ 51905044130864L;
      Dt var10000 = this.J(new Object[]{var14});
      Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, null, null, var9};
      var10013[9] = true;
      var10013[8] = var8;
      var10013[7] = var7;
      var10013[6] = var6;
      var10013[5] = var5;
      var10013[4] = var12;
      var10013[3] = var4;
      var10013[2] = var3;
      var10013[1] = var2;
      var10013[0] = var1;
      var10000.y(var10013);
   }

   public void K(wi var1, int[] var2, float var3, float var4, pD var5, float var6, float var7, float var8) {
      long var9 = a ^ 51069146244658L;
      long var10001 = var9 ^ 20259905448179L;
      int var11 = (int)((var9 ^ 20259905448179L) >>> 48);
      int var12 = (int)((var9 ^ 20259905448179L) << 16 >>> 48);
      int var13 = (int)(var10001 << 32 >>> 32);
      long var14 = var9 ^ 109453045449082L;
      Dt var10000 = this.J(new Object[]{var14});
      short var10002 = (short)var11;
      short var10004 = (short)var12;
      Object[] var10013 = new Object[]{null, null, null, null, null, null, null, null, null, null, var8};
      var10013[9] = var7;
      var10013[8] = var6;
      var10013[7] = var5;
      var10013[6] = var4;
      var10013[5] = var13;
      var10013[4] = var3;
      var10013[3] = Integer.valueOf(var10004);
      var10013[2] = var2;
      var10013[1] = Integer.valueOf(var10002);
      var10013[0] = var1;
      var10000.c(var10013);
   }

   public void U(wi var1, String var2, float var3, float var4, od var5, float var6, float var7, float var8) {
      long var9 = a ^ 95049815896460L;
      long var11 = var9 ^ 24214542288391L;
      long var13 = var9 ^ 30292156208836L;
      Dt var10000 = this.J(new Object[]{var13});
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, var8};
      var10011[7] = var7;
      var10011[6] = var6;
      var10011[5] = var5;
      var10011[4] = var4;
      var10011[3] = var3;
      var10011[2] = var2;
      var10011[1] = var1;
      var10011[0] = var11;
      var10000.D(var10011);
   }

   public void B(wi var1, int[] var2, float var3, float var4, od var5, float var6, float var7, float var8) {
      long var9 = a ^ 119406116215206L;
      int var11 = (int)((var9 ^ 116737005503936L) >>> 48);
      long var12 = (var9 ^ 116737005503936L) << 16 >>> 16;
      long var14 = var9 ^ 36726610525934L;
      Dt var10000 = this.J(new Object[]{var14});
      char var10003 = (char)var11;
      Object[] var10012 = new Object[]{null, null, null, null, null, null, null, null, null, var8};
      var10012[8] = var7;
      var10012[7] = var6;
      var10012[6] = var5;
      var10012[5] = var4;
      var10012[4] = var3;
      var10012[3] = var12;
      var10012[2] = Integer.valueOf(var10003);
      var10012[1] = var2;
      var10012[0] = var1;
      var10000.i(var10012);
   }

   public void N(wi var1, String var2, float var3, float var4, float var5, float var6, float var7) {
      this.U(var1, var2, var3, var4, od.T, var5, var6, var7);
   }

   public void V(wi var1, int[] var2, float var3, float var4, float var5, float var6, float var7) {
      this.B(var1, var2, var3, var4, od.T, var5, var6, var7);
   }

   public void U(wi var1, String var2, float var3, float var4, pD var5) {
      long var6 = a ^ 109801084814814L;
      long var8 = var6 ^ 136097828381373L;
      long var10 = var6 ^ 50729957909142L;
      Dt var10000 = this.J(new Object[]{var10});
      Object[] var10008 = new Object[]{null, null, null, null, var8, var5};
      var10008[3] = var4;
      var10008[2] = var3;
      var10008[1] = var2;
      var10008[0] = var1;
      var10000.J(var10008);
   }

   public void A(wi var1, int[] var2, float var3, float var4, pD var5) {
      long var6 = a ^ 113895882795617L;
      long var8 = var6 ^ 79040359738789L;
      long var10 = var6 ^ 46626166295849L;
      Dt var10000 = this.J(new Object[]{var10});
      Object[] var10008 = new Object[]{null, null, null, null, var4, var5};
      var10008[3] = var3;
      var10008[2] = var2;
      var10008[1] = var1;
      var10008[0] = var8;
      var10000.W(var10008);
   }

   public void A(wi var1, String var2, float var3, float var4, od var5) {
      long var6 = a ^ 41815127938102L;
      long var8 = var6 ^ 40022242890666L;
      long var10 = var6 ^ 118719949714302L;
      Dt var10000 = this.J(new Object[]{var10});
      Object[] var10008 = new Object[]{null, null, null, null, var4, var5};
      var10008[3] = var3;
      var10008[2] = var2;
      var10008[1] = var8;
      var10008[0] = var1;
      var10000.b(var10008);
   }

   public void y(wi var1, int[] var2, float var3, float var4, od var5) {
      long var6 = a ^ 72747356947019L;
      long var8 = var6 ^ 48693810524027L;
      long var10 = var6 ^ 17418842301699L;
      Dt var10000 = this.J(new Object[]{var10});
      Object[] var10008 = new Object[]{null, null, null, null, var4, var5};
      var10008[3] = var3;
      var10008[2] = var2;
      var10008[1] = var8;
      var10008[0] = var1;
      var10000.F(var10008);
   }

   public void N(wi var1, String var2, float var3, float var4) {
      this.A(var1, var2, var3, var4, od.T);
   }

   public void u(wi var1, int[] var2, float var3, float var4) {
      this.y(var1, var2, var3, var4, od.T);
   }

   public void l() {
      this.r.T();
   }

   public void k() {
      this.r.e();
   }

   public void x(float var1, float var2) {
      this.r.O(var1, var2);
   }

   public void g(float var1, float var2) {
      this.r.p(var1, var2);
   }

   public void t(float var1) {
      this.r.l(var1);
   }

   public void w(float var1, float var2, float var3) {
      this.r.e((float)Math.toRadians(var3), var1, var2);
   }

   public lf S() {
      return this.r;
   }

   private Dt J(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var10000 = b<"h">(-1780435153480963013L, var2);
      Dt var5 = this.l;
      AY[] var4 = var10000;

      try {
         if (var4 == null) {
            return var5;
         }

         if (var5 != null) {
            return var5;
         }
      } catch (IllegalArgumentException var6) {
         throw b<"h">(var6, -1780190728967556045L, var2);
      }

      var5 = new Dt(this);
      this.l = var5;
      return var5;
   }

   private gm B(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var10000 = b<"h">(-4078930685222319083L, var2);
      gm var5 = this.s;
      AY[] var4 = var10000;

      try {
         if (var4 == null) {
            return var5;
         }

         if (var5 != null) {
            return var5;
         }
      } catch (IllegalArgumentException var6) {
         throw b<"h">(var6, -4078756612281084899L, var2);
      }

      var5 = gm.o();
      this.s = var5;
      return var5;
   }

   private g4 v(Object[] var1) {
      int var3 = (Integer)var1[1];
      int var2 = (Integer)var1[2];
      int var4 = (Integer)var1[0];
      long var5 = ((long)var4 << 48 | (long)var3 << 32 >>> 16 | (long)var2 << 48 >>> 48) ^ a;
      AY[] var10000 = b<"h">(4148881209769521890L, var5);
      g4 var8 = this.g;
      AY[] var7 = var10000;

      try {
         if (var7 == null) {
            return var8;
         }

         if (var8 != null) {
            return var8;
         }
      } catch (IllegalArgumentException var9) {
         throw b<"h">(var9, 4148425644806318826L, var5);
      }

      var8 = g4.I();
      this.g = var8;
      return var8;
   }

   private gV J(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var10000 = b<"h">(-613096085174535156L, var2);
      gV var5 = this.M;
      AY[] var4 = var10000;

      try {
         if (var4 == null) {
            return var5;
         }

         if (var5 != null) {
            return var5;
         }
      } catch (IllegalArgumentException var6) {
         throw b<"h">(var6, -613551658870578172L, var2);
      }

      var5 = gV.a();
      this.M = var5;
      return var5;
   }

   private gB l(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var10000 = b<"h">(7223716305980075854L, var2);
      gB var5 = this.V;
      AY[] var4 = var10000;

      try {
         if (var4 == null) {
            return var5;
         }

         if (var5 != null) {
            return var5;
         }
      } catch (IllegalArgumentException var6) {
         throw b<"h">(var6, 7223256939972818758L, var2);
      }

      var5 = gB.R();
      this.V = var5;
      return var5;
   }

   private gC S(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      AY[] var10000 = b<"h">(-1256577825855822338L, var2);
      gC var5 = this.W;
      AY[] var4 = var10000;

      try {
         if (var4 == null) {
            return var5;
         }

         if (var5 != null) {
            return var5;
         }
      } catch (IllegalArgumentException var6) {
         throw b<"h">(var6, -1256962244685791754L, var2);
      }

      var5 = gC.d();
      this.W = var5;
      return var5;
   }

   @Generated
   public double O() {
      return this.v;
   }

   @Generated
   public double F() {
      return this.I;
   }

   @Generated
   public float i() {
      return this.C;
   }

   @Generated
   public nl J() {
      return this.U;
   }

   @Generated
   public long E() {
      return this.e;
   }

   @Generated
   public long H() {
      return this.Y;
   }

   @Generated
   public long B() {
      return this.K;
   }

   static {
      long var16 = a ^ 35783431104693L;
      a();
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[6];
      int var8 = 0;
      String var9 = "\u001déå-\u0089§ÔË\u0098¯qî\u0083gÌaja\u0014\u008c~NúáWI[\u000b\u0092{àÆ";
      int var10 = "\u001déå-\u0089§ÔË\u0098¯qî\u0083gÌaja\u0014\u008c~NúáWI[\u000b\u0092{àÆ".length();
      byte var7 = 0;

      label33:
      while (true) {
         int var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var19 = var11;
         var10001 = var8++;
         long var26 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var30 = -1;

         while (true) {
            long var13 = var26;
            byte[] var15 = var5.doFinal(
               new byte[]{
                  (byte)(var13 >>> 56),
                  (byte)(var13 >>> 48),
                  (byte)(var13 >>> 40),
                  (byte)(var13 >>> 32),
                  (byte)(var13 >>> 24),
                  (byte)(var13 >>> 16),
                  (byte)(var13 >>> 8),
                  (byte)var13
               }
            );
            long var33 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var30) {
               case 0:
                  var19[var10001] = var33;
                  if (var7 >= var10) {
                     b = var11;
                     c = new ConcurrentHashMap();
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -1522237542664459415L;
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
                     long var29 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var25 = -1;
                     h = var29;
                     float[] var21 = new float[a<"a">(10907, 5320742936074480209L ^ var16)];
                     var21[0] = 0.0F;
                     var21[1] = 0.16666667F;
                     var21[2] = 0.33333334F;
                     var21[3] = 0.5F;
                     var21[4] = 0.6666667F;
                     var21[5] = 0.8333333F;
                     var21[a<"a">(30645, 1022534729916299130L ^ var16)] = 1.0F;
                     B = var21;
                     X = new float[]{0.0F, 1.0F};
                     i = Ea.L(od.L, od.L);
                     od[] var22 = new od[a<"a">(10907, 5320742936074480209L ^ var16)];
                     var22[0] = od.g(255.0F, 0.0F, 0.0F);
                     var22[1] = od.g(255.0F, 255.0F, 0.0F);
                     var22[2] = od.g(0.0F, 255.0F, 0.0F);
                     var22[3] = od.g(0.0F, 255.0F, 255.0F);
                     var22[4] = od.g(0.0F, 0.0F, 255.0F);
                     var22[5] = od.g(255.0F, 0.0F, 255.0F);
                     var22[a<"a">(30645, 1022534729916299130L ^ var16)] = od.g(255.0F, 0.0F, 0.0F);
                     d = var22;
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var33;
                  if (var7 < var10) {
                     continue label33;
                  }

                  var9 = "g¦©\u000fÐøûÕ\u0019ÖvÔÔ\u007fHË";
                  var10 = "g¦©\u000fÐøûÕ\u0019ÖvÔÔ\u007fHË".length();
                  var7 = 0;
            }

            byte var24 = var7;
            var7 += 8;
            var12 = var9.substring(var24, var7).getBytes("ISO-8859-1");
            var19 = var11;
            var10001 = var8++;
            var26 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var30 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31712;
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
      Object[] var9 = (Object[])f.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/_F", var15);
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
         throw new RuntimeException("a/_F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 26;
         case 1 -> 48;
         case 2 -> 33;
         case 3 -> 8;
         case 4 -> 57;
         case 5 -> 63;
         case 6 -> 25;
         case 7 -> 59;
         case 8 -> 13;
         case 9 -> 39;
         case 10 -> 1;
         case 11 -> 62;
         case 12 -> 10;
         case 13 -> 14;
         case 14 -> 31;
         case 15 -> 3;
         case 16 -> 24;
         case 17 -> 42;
         case 18 -> 35;
         case 19 -> 53;
         case 20 -> 9;
         case 21 -> 45;
         case 22 -> 17;
         case 23 -> 43;
         case 24 -> 44;
         case 25 -> 46;
         case 26 -> 51;
         case 27 -> 7;
         case 28 -> 15;
         case 29 -> 6;
         case 30 -> 40;
         case 31 -> 16;
         case 32 -> 19;
         case 33 -> 32;
         case 34 -> 12;
         case 35 -> 2;
         case 36 -> 11;
         case 37 -> 0;
         case 38 -> 34;
         case 39 -> 49;
         case 40 -> 58;
         case 41 -> 4;
         case 42 -> 23;
         case 43 -> 30;
         case 44 -> 54;
         case 45 -> 20;
         case 46 -> 22;
         case 47 -> 36;
         case 48 -> 60;
         case 49 -> 29;
         case 50 -> 38;
         case 51 -> 56;
         case 52 -> 37;
         case 53 -> 47;
         case 54 -> 28;
         case 55 -> 5;
         case 56 -> 18;
         case 57 -> 55;
         case 58 -> 41;
         case 59 -> 50;
         case 60 -> 52;
         case 61 -> 21;
         case 62 -> 61;
         default -> 27;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      j[0] = "?\u001f\u001be";
      j[1] = "hX\u0006c\u0000x\b";
      j[2] = "sH\fe";
      j[3] = "8b\u000b\u0000\u000f13m\u001aOh1>f\u001a\u0000M\u001c d\b\fD3&F\u0005\u0002D-&j\u0012\u000f";
      j[4] = "2:!\u0019B\u0010R";
      j[5] = void.class;
      k[5] = "java/lang/Void";
      j[6] = ":V5%";
      j[7] = boolean.class;
      k[7] = "java/lang/Boolean";
      j[8] = "0l?\u0019\u00173;c.Vv=0h*\f";
      j[9] = "])MF\u0005GQ.Nx\u000e5\nlIC\u001eP_oK\u001fo\u000eO6\u0011\b\u0011^Vk\u0001x";
      j[10] = ">\u000ew\u0002\u0007G|\\#Jut\u0002_*XK\fo]/Z\u0018=";
      j[11] = "A<+(\u00134M;(\u00163F\u0016y/-\b#Cz-qy";
      j[12] = "Fen\"z\u0014\u0013t8|\u0014\u0010\u007f0=|)@DzobsyEc2'-B\u000f1,}\u0014";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, _F.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(567708226303119L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = k[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(567708226303119L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(567708226303119L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'y' && var8 != 'G' && var8 != 221 && var8 != 'Y') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 211) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'G') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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
         throw new RuntimeException("a/_F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
