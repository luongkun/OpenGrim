package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.VarHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteOrder;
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

public class b {
   private static final float d = 1.5F;
   private static final VarHandle D;
   private static final VarHandle N;
   private static final int j;
   private static final int __;
   private static final int n;
   private static final int _X;
   private static final int b;
   private static final int A;
   private static final int v;
   private static final int J;
   private static final int a;
   private static final int i;
   private static final int M;
   private static final double U = 8.0;
   private static final int _q;
   private l3 f;
   private iC P;
   private r5 L;
   private double l;
   private double s;
   private double t;
   private double _o;
   private double _z;
   private double h;
   private double X;
   private double k;
   private boolean Q;
   private double G;
   private @Nullable yZ _J;
   private @Nullable rq c;
   private int u;
   private float x;
   private float R;
   private float _K;
   private float _a;
   private float Z;
   private float V;
   private float O;
   private float T;
   private float q;
   private @Nullable CNw _H;
   private double m;
   private double p;
   private double S;
   private double F;
   private double _b;
   private double E;
   private int Y;
   private int I;
   private int K;
   private float _4;
   private float _s;
   private float W;
   private float r;
   private float z;
   private float H;
   private float e;
   private float w;
   private boolean o;
   private @Nullable gD B;
   private CNk g = Gz.G;
   private float C;
   private float y;
   private static final long ab = odd.Kq(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap cb;
   private static final Map db = new HashMap(13);
   private static final long eb;
   private static final Object[] fb = new Object[12];
   private static final String[] gb = new String[12];

   b c(Object[] var1) {
      long var3 = (Long)var1[1];
      l3 var6 = (l3)var1[0];
      var3 = ab ^ var3;
      this.f = var6;
      this.P = (iC)var1[2];
      this.L = (r5)var1[3];
      this.l = var6.S(new Object[0]);
      this.s = var6.U(new Object[0]);
      this.t = var6.k(new Object[0]);
      this._o = var6.X(new Object[0]);
      this.Q = (boolean)a<"g">(19267, 4517504919871248354L ^ var3);
      this.G = 0.0;
      this._J = null;
      this.c = null;
      this.u = a<"g">(16580, 1571480005240839279L ^ var3);
      this.x = 0.0F;
      this.R = 0.0F;
      this._K = 1.0F;
      this._a = 1.0F;
      this.Z = 0.0F;
      this.V = Float.NaN;
      this.O = Float.NaN;
      this._H = null;
      this.B = null;
      return this;
   }

   b t(Object[] var1) {
      od var2 = (od)var1[0];
      double var10001 = var2.iR();
      double var10002 = var2.iT();
      Object[] var10006 = new Object[]{null, null, null, var2.iW()};
      var10006[2] = var2.ii();
      var10006[1] = var10002;
      var10006[0] = var10001;
      return this.G(var10006);
   }

   b G(Object[] var1) {
      this._z = (Double)var1[0];
      this.h = (Double)var1[1];
      this.X = (Double)var1[2];
      this.k = (Double)var1[3];
      return this;
   }

   b y(Object[] var1) {
      this.Q = (Boolean)var1[0];
      this.G = (Double)var1[1];
      return this;
   }

   b l(Object[] var1) {
      this._J = (yZ)var1[0];
      this.x = (Float)var1[1];
      this.R = (Float)var1[2];
      this._K = (Float)var1[3];
      this._a = (Float)var1[4];
      return this;
   }

   b w(Object[] var1) {
      this.c = (rq)var1[0];
      return this;
   }

   b u(Object[] var1) {
      this.c = (rq)var1[0];
      this.x = (Float)var1[1];
      this.R = (Float)var1[2];
      this._K = (Float)var1[3];
      this._a = (Float)var1[4];
      return this;
   }

   b p(Object[] var1) {
      this.Z = (Float)var1[0];
      return this;
   }

   b T(Object[] var1) {
      this.V = (Float)var1[0];
      this.O = (Float)var1[1];
      return this;
   }

   b S(Object[] var1) {
      this.T = (Float)var1[0];
      this.q = (Float)var1[1];
      return this;
   }

   b q(Object[] var1) {
      this._H = (CNw)var1[0];
      return this;
   }

   b V(Object[] var1) {
      CNw var2 = (CNw)var1[0];
      CNk var3 = var2.H();
      this.m = var3.p();
      this.p = var3.P();
      this.S = var3.A();
      this.F = var3.q();
      this._b = var3.D();
      this.E = var3.L();
      return this.M(new Object[]{var2});
   }

   b n(Object[] var1) {
      double var4 = (Double)var1[2];
      CNw var6 = (CNw)var1[0];
      double var2 = (Double)var1[1];
      double var7 = this.f.k(new Object[0]) / var2;
      double var9 = this.f.X(new Object[0]) / var4;
      double var11 = this.f.S(new Object[0]) / var2;
      double var13 = this.f.U(new Object[0]) / var4;
      CNk var15 = var6.H();
      this.m = var15.p() * var7;
      this.p = var15.P() * var9;
      this.S = var15.p() * var11 + var15.P() * var13 + var15.A();
      this.F = var15.q() * var7;
      this._b = var15.D() * var9;
      this.E = var15.q() * var11 + var15.D() * var13 + var15.L();
      return this.M(new Object[]{var6});
   }

   private b M(Object[] var1) {
      CNw var2 = (CNw)var1[0];
      this._H = var2;
      this.I = var2.y();
      this.K = G5.H(var2.g()).e();
      return this;
   }

   b e(Object[] param1) {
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
      // 00a: dstore 7
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Double
      // 012: invokevirtual java/lang/Double.doubleValue ()D
      // 015: dstore 9
      // 017: dup
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast java/lang/Double
      // 01d: invokevirtual java/lang/Double.doubleValue ()D
      // 020: dstore 5
      // 022: dup
      // 023: bipush 0
      // 024: aaload
      // 025: checkcast java/lang/Double
      // 028: invokevirtual java/lang/Double.doubleValue ()D
      // 02b: dstore 3
      // 02c: dup
      // 02d: bipush 4
      // 02e: aaload
      // 02f: checkcast java/lang/Long
      // 032: invokevirtual java/lang/Long.longValue ()J
      // 035: lstore 11
      // 037: pop
      // 038: getstatic a/b.ab J
      // 03b: lload 11
      // 03d: lxor
      // 03e: lstore 11
      // 040: ldc2_w 6753076415096966909
      // 043: lload 11
      // 045: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: aload 0
      // 04b: aload 0
      // 04c: getfield a/b.f La/l3;
      // 04f: bipush 0
      // 050: anewarray 4
      // 053: invokevirtual a/l3.S ([Ljava/lang/Object;)D
      // 056: dload 3
      // 057: dsub
      // 058: dload 7
      // 05a: dadd
      // 05b: dload 5
      // 05d: dsub
      // 05e: putfield a/b.l D
      // 061: aload 0
      // 062: aload 0
      // 063: getfield a/b.f La/l3;
      // 066: bipush 0
      // 067: anewarray 4
      // 06a: invokevirtual a/l3.U ([Ljava/lang/Object;)D
      // 06d: dload 3
      // 06e: dsub
      // 06f: dload 9
      // 071: dadd
      // 072: dload 5
      // 074: dsub
      // 075: putfield a/b.s D
      // 078: aload 0
      // 079: aload 0
      // 07a: getfield a/b.f La/l3;
      // 07d: bipush 0
      // 07e: anewarray 4
      // 081: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 084: dload 3
      // 085: ldc2_w 2.0
      // 088: dmul
      // 089: dadd
      // 08a: dconst_0
      // 08b: invokestatic java/lang/Math.max (DD)D
      // 08e: dload 5
      // 090: ldc2_w 2.0
      // 093: dmul
      // 094: dadd
      // 095: putfield a/b.t D
      // 098: aload 0
      // 099: aload 0
      // 09a: getfield a/b.f La/l3;
      // 09d: bipush 0
      // 09e: anewarray 4
      // 0a1: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 0a4: dload 3
      // 0a5: ldc2_w 2.0
      // 0a8: dmul
      // 0a9: dadd
      // 0aa: dconst_0
      // 0ab: invokestatic java/lang/Math.max (DD)D
      // 0ae: dload 5
      // 0b0: ldc2_w 2.0
      // 0b3: dmul
      // 0b4: dadd
      // 0b5: putfield a/b._o D
      // 0b8: astore 13
      // 0ba: aload 0
      // 0bb: getfield a/b.f La/l3;
      // 0be: bipush 0
      // 0bf: anewarray 4
      // 0c2: invokevirtual a/l3.k ([Ljava/lang/Object;)D
      // 0c5: ldc2_w 0.5
      // 0c8: dmul
      // 0c9: dstore 14
      // 0cb: aload 0
      // 0cc: getfield a/b.f La/l3;
      // 0cf: bipush 0
      // 0d0: anewarray 4
      // 0d3: invokevirtual a/l3.X ([Ljava/lang/Object;)D
      // 0d6: ldc2_w 0.5
      // 0d9: dmul
      // 0da: dstore 16
      // 0dc: aload 0
      // 0dd: getfield a/b.f La/l3;
      // 0e0: bipush 0
      // 0e1: anewarray 4
      // 0e4: invokevirtual a/l3.P ([Ljava/lang/Object;)D
      // 0e7: dconst_0
      // 0e8: dload 14
      // 0ea: dload 16
      // 0ec: invokestatic java/lang/Math.min (DD)D
      // 0ef: invokestatic java/lang/Math.clamp (DDD)D
      // 0f2: dstore 18
      // 0f4: dload 14
      // 0f6: dload 3
      // 0f7: dadd
      // 0f8: dstore 20
      // 0fa: dload 16
      // 0fc: dload 3
      // 0fd: dadd
      // 0fe: dstore 22
      // 100: dload 18
      // 102: dload 3
      // 103: dadd
      // 104: dconst_0
      // 105: dload 20
      // 107: dload 22
      // 109: invokestatic java/lang/Math.min (DD)D
      // 10c: invokestatic java/lang/Math.clamp (DDD)D
      // 10f: dstore 24
      // 111: aload 0
      // 112: dload 5
      // 114: d2f
      // 115: putfield a/b.Z F
      // 118: aload 0
      // 119: dload 20
      // 11b: dload 5
      // 11d: ddiv
      // 11e: d2f
      // 11f: putfield a/b._4 F
      // 122: aload 0
      // 123: dload 22
      // 125: dload 5
      // 127: ddiv
      // 128: d2f
      // 129: putfield a/b._s F
      // 12c: aload 0
      // 12d: dload 24
      // 12f: dload 5
      // 131: ddiv
      // 132: d2f
      // 133: putfield a/b.W F
      // 136: aload 0
      // 137: dload 18
      // 139: dload 5
      // 13b: ddiv
      // 13c: d2f
      // 13d: putfield a/b.r F
      // 140: aload 0
      // 141: dload 14
      // 143: dload 5
      // 145: ddiv
      // 146: d2f
      // 147: putfield a/b.z F
      // 14a: aload 0
      // 14b: dload 16
      // 14d: dload 5
      // 14f: ddiv
      // 150: d2f
      // 151: putfield a/b.H F
      // 154: aload 0
      // 155: dload 7
      // 157: dload 5
      // 159: ddiv
      // 15a: d2f
      // 15b: putfield a/b.e F
      // 15e: aload 0
      // 15f: dload 9
      // 161: dload 5
      // 163: ddiv
      // 164: d2f
      // 165: putfield a/b.w F
      // 168: aload 0
      // 169: aload 1
      // 16a: bipush 5
      // 16b: aaload
      // 16c: checkcast java/lang/Boolean
      // 16f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 172: putfield a/b.o Z
      // 175: aload 0
      // 176: aload 13
      // 178: ifnull 1b0
      // 17b: ldc2_w 6753145837581527800
      // 17e: lload 11
      // 180: invokedynamic ¢ (JJ)Z bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ifeq 1a5
      // 188: goto 196
      // 18b: ldc2_w 6752896733801262626
      // 18e: lload 11
      // 190: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: athrow
      // 196: bipush 0
      // 197: goto 1a6
      // 19a: ldc2_w 6752896733801262626
      // 19d: lload 11
      // 19f: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: athrow
      // 1a5: bipush 1
      // 1a6: ldc2_w 6752979239875982966
      // 1a9: lload 11
      // 1ab: invokedynamic ¢ (ZJJ)V bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: areturn
      // try (144 -> 210): 211 a/Pl
      // try (206 -> 217): 217 a/Pl
   }

   b a(Object[] var1) {
      this.B = (gD)var1[0];
      this.g = (CNk)var1[1];
      this.C = (Float)var1[2];
      this.y = (Float)var1[3];
      return this;
   }

   @Nullable yZ L(Object[] var1) {
      return this._J;
   }

   @Nullable rq l(Object[] var1) {
      return this.c;
   }

   @Nullable CNw W(Object[] param1) {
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
      // 0c: getstatic a/b.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 47345488567685
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w -4348906305259056913
      // 1e: lload 2
      // 1f: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 6
      // 26: aload 0
      // 27: aload 6
      // 29: ifnonnull 5f
      // 2c: getfield a/b.L La/r5;
      // 2f: lload 4
      // 31: bipush 1
      // 32: anewarray 4
      // 35: dup_x2
      // 36: dup_x2
      // 37: pop
      // 38: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b: bipush 0
      // 3c: swap
      // 3d: aastore
      // 3e: invokevirtual a/r5.G ([Ljava/lang/Object;)Z
      // 41: ifeq 65
      // 44: goto 51
      // 47: ldc2_w -4349016862837624784
      // 4a: lload 2
      // 4b: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 0
      // 52: goto 5f
      // 55: ldc2_w -4349016862837624784
      // 58: lload 2
      // 59: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: getfield a/b._H La/CNw;
      // 62: goto 66
      // 65: aconst_null
      // 66: areturn
      // try (22 -> 38): 39 a/Pl
      // try (25 -> 44): 45 a/Pl
   }

   void Z(Object[] var1) {
      this.Y = (Integer)var1[0];
   }

   void g(Object[] var1) {
      this.u = (Integer)var1[0];
   }

   b v(Object[] var1) {
      l3 var4 = (l3)var1[0];
      this.f = var4;
      this.l = var4.S(new Object[0]);
      this.s = var4.U(new Object[0]);
      this.t = var4.k(new Object[0]);
      this._o = var4.X(new Object[0]);
      this.x = (Float)var1[1];
      this.R = (Float)var1[2];
      this._K = (Float)var1[3];
      this._a = (Float)var1[4];
      return this;
   }

   void E(Object[] var1) {
      tQ var6 = (tQ)var1[2];
      int var3 = (Integer)var1[1];
      byte[] var2 = (byte[])var1[0];
      long var4 = (Long)var1[3];
      var4 = ab ^ var4;
      long var7 = (var4 ^ 117043441594552L) >>> 8;
      int var9 = (int)((var4 ^ 117043441594552L) << 56 >>> 56);
      long var10 = var4 ^ 112702624465686L;
      long var12 = var4 ^ 132517842092033L;
      long var14 = var4 ^ 96194583455593L;
      long var16 = var4 ^ 81419845977069L;
      long var18 = var4 ^ 21233889843278L;
      long var20 = var4 ^ 85560241062062L;
      long var22 = var4 ^ 105449609551791L;
      long var24 = var4 ^ 12007798059783L;
      long var26 = var4 ^ 21547165482899L;
      long var28 = var4 ^ 2730932178285L;
      long var30 = var4 ^ 127367413086791L;
      double var32 = this.r(new Object[]{var18});
      this.recovery$S(var7, var2, (byte)var9, var3 + 0, var32);
      Object[] var10005 = new Object[]{null, var2, var3 + a<"g">(10242, 6178847052482891800L ^ var4)};
      var10005[0] = var24;
      this.i(var10005);
      int var10002 = var3 + a<"g">(16678, 7898483219443726648L ^ var4);
      Object[] var10006 = new Object[]{null, null, null, var26};
      var10006[2] = var32;
      var10006[1] = var10002;
      var10006[0] = var2;
      this.U(var10006);
      var10006 = new Object[]{null, var2, var3 + a<"g">(6511, 3985174580221501810L ^ var4), var6};
      var10006[0] = var28;
      this.W(var10006);
      this.recovery$t(var2, var3 + a<"g">(12426, 5922885590435547267L ^ var4), var30);
      var10005 = new Object[]{null, var2, var3 + a<"g">(12112, 4424617553674393430L ^ var4)};
      var10005[0] = var20;
      this.k(var10005);
      int var10001 = var3 + a<"g">(21794, 5545202447418567975L ^ var4);
      var10005 = new Object[]{null, null, var6.Fx(), var22};
      var10005[1] = var10001;
      var10005[0] = var2;
      N(var10005);
      var10002 = var3 + a<"g">(21896, 4454060990980468120L ^ var4);
      var10005 = new Object[]{null, null, var14};
      var10005[1] = var10002;
      var10005[0] = var2;
      this.q(var10005);
      var10006 = new Object[]{null, var2, var3 + a<"g">(8490, 9194838451647535409L ^ var4), var6};
      var10006[0] = var10;
      this.e(var10006);
      var10005 = new Object[]{null, null, var3 + a<"g">(32327, 3898488866999633485L ^ var4)};
      var10005[1] = var12;
      var10005[0] = var2;
      this.H(var10005);
      var10001 = var3 + a<"g">(9209, 8202123006752185336L ^ var4);
      var10005 = new Object[]{null, null, var6.Fx(), var16};
      var10005[1] = var10001;
      var10005[0] = var2;
      T(var10005);
   }

   void G(Object[] var1) {
      int var5 = (Integer)var1[3];
      byte[] var2 = (byte[])var1[1];
      long var3 = (Long)var1[0];
      var3 = ab ^ var3;
      long var7 = (var3 ^ 37497515451556L) >>> 8;
      int var9 = (int)((var3 ^ 37497515451556L) << 56 >>> 56);
      long var10 = var3 ^ 53806950994973L;
      long var12 = var3 ^ 34174336316277L;
      long var14 = var3 ^ 100219717078098L;
      long var16 = var3 ^ 65690849341019L;
      String[] var10000 = b<"¢">(4144974547059616463L, var3);
      System.arraycopy(var2, (Integer)var1[2], var2, var5, CJ9.A);
      String[] var22 = var10000;
      b var25 = this;
      byte[] var10001 = var2;
      if (var22 == null) {
         int var10002 = var5 + 0;
         double var18 = this.r(new Object[]{var14});
         int var20 = var10002;
         byte[] var21 = var2;

         try {
            var25.recovery$S(var7, var21, (byte)var9, var20, var18);
            var25 = this;
            if (0L < var3) {
               this.recovery$t(var2, var5 + a<"g">(12426, 5922824469875006623L ^ var3), var16);
               if (this.L != r5.Z) {
                  return;
               }

               var10002 = var5 + a<"g">(21896, 4454139981103135108L ^ var3);
               Object[] var10005 = new Object[]{null, null, var12};
               var10005[1] = var10002;
               var10005[0] = var2;
               this.q(var10005);
               var25 = this;
            }

            var10001 = var2;
         } catch (Pl var23) {
            throw b<"¢">(var23, 4144803243109960208L, var3);
         }
      }

      Object[] var27 = new Object[]{null, null, var5 + a<"g">(32327, 3898567592712917585L ^ var3)};
      var27[1] = var10;
      var27[0] = var10001;
      var25.H(var27);
   }

   private double r(Object[] param1) {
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
      // 0c: getstatic a/b.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 7088533839517348117
      // 15: lload 2
      // 16: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 4
      // 1d: aload 0
      // 1e: aload 4
      // 20: ifnonnull 48
      // 23: getfield a/b.L La/r5;
      // 26: getstatic a/r5.E La/r5;
      // 29: if_acmpne 47
      // 2c: goto 39
      // 2f: ldc2_w 7088422878239429066
      // 32: lload 2
      // 33: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: dconst_0
      // 3a: goto 52
      // 3d: ldc2_w 7088422878239429066
      // 40: lload 2
      // 41: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 0
      // 48: getfield a/b.f La/l3;
      // 4b: bipush 0
      // 4c: anewarray 4
      // 4f: invokevirtual a/l3.u ([Ljava/lang/Object;)D
      // 52: dreturn
      // try (16 -> 22): 23 a/Pl
      // try (19 -> 29): 29 a/Pl
   }

   private void S(Object[] var1) {
      int var8 = (Integer)var1[3];
      double var3 = (Double)var1[4];
      int var2 = (Integer)var1[2];
      long var5 = (Long)var1[0];
      byte[] var7 = (byte[])var1[1];
      long var9 = (var5 << 8 | (long)var2 << 56 >>> 56) ^ ab;
      long var11 = var9 ^ 16291643828413L;
      float var13 = (float)(this.l - var3);
      float var14 = (float)(this.s - var3);
      float var15 = (float)(this.t + var3 * 2.0);
      float var16 = (float)(this._o + var3 * 2.0);
      float var10002 = this.P.S() * var15;
      float var10003 = this.P.o() * var16;
      float var10004 = this.P.S() * var13 + this.P.o() * var14 + this.P.q();
      float var10005 = this.P.O() * var15;
      Object[] var10008 = new Object[]{null, null, null, null, null, null, var11};
      var10008[5] = var10005;
      var10008[4] = var10004;
      var10008[3] = var10003;
      var10008[2] = var10002;
      var10008[1] = var8;
      var10008[0] = var7;
      m(var10008);
      int var10001 = var8 + a<"g">(841, 2404152599702838394L ^ var9);
      var10002 = this.P.J() * var16;
      var10003 = this.P.O() * var13 + this.P.J() * var14 + this.P.z();
      var10004 = (float)this.t;
      var10005 = (float)this._o;
      var10008 = new Object[]{null, null, null, null, null, null, var11};
      var10008[5] = var10005;
      var10008[4] = var10004;
      var10008[3] = var10003;
      var10008[2] = var10002;
      var10008[1] = var10001;
      var10008[0] = var7;
      m(var10008);
   }

   private void i(Object[] param1) {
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
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 2
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast [B
      // 01c: astore 3
      // 01d: pop
      // 01e: getstatic a/b.ab J
      // 021: lload 4
      // 023: lxor
      // 024: lstore 4
      // 026: lload 4
      // 028: dup2
      // 029: ldc2_w 140054567413215
      // 02c: lxor
      // 02d: lstore 6
      // 02f: dup2
      // 030: ldc2_w 121262864034562
      // 033: lxor
      // 034: lstore 8
      // 036: pop2
      // 037: ldc2_w -3956801103479448996
      // 03a: lload 4
      // 03c: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: astore 10
      // 043: aload 0
      // 044: aload 10
      // 046: ifnonnull 0c0
      // 049: getfield a/b.L La/r5;
      // 04c: getstatic a/r5.E La/r5;
      // 04f: if_acmpne 0bf
      // 052: goto 060
      // 055: ldc2_w -3956910724709008765
      // 058: lload 4
      // 05a: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: aload 3
      // 061: iload 2
      // 062: aload 0
      // 063: getfield a/b._4 F
      // 066: aload 0
      // 067: getfield a/b._s F
      // 06a: aload 0
      // 06b: getfield a/b.W F
      // 06e: aload 0
      // 06f: getfield a/b.r F
      // 072: lload 8
      // 074: bipush 7
      // 076: anewarray 4
      // 079: dup_x2
      // 07a: dup_x2
      // 07b: pop
      // 07c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07f: bipush 6
      // 081: swap
      // 082: aastore
      // 083: dup_x1
      // 084: swap
      // 085: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 088: bipush 5
      // 089: swap
      // 08a: aastore
      // 08b: dup_x1
      // 08c: swap
      // 08d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 090: bipush 4
      // 091: swap
      // 092: aastore
      // 093: dup_x1
      // 094: swap
      // 095: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 098: bipush 3
      // 099: swap
      // 09a: aastore
      // 09b: dup_x1
      // 09c: swap
      // 09d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0a0: bipush 2
      // 0a1: swap
      // 0a2: aastore
      // 0a3: dup_x1
      // 0a4: swap
      // 0a5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a8: bipush 1
      // 0a9: swap
      // 0aa: aastore
      // 0ab: dup_x1
      // 0ac: swap
      // 0ad: bipush 0
      // 0ae: swap
      // 0af: aastore
      // 0b0: invokestatic a/b.m ([Ljava/lang/Object;)V
      // 0b3: return
      // 0b4: ldc2_w -3956910724709008765
      // 0b7: lload 4
      // 0b9: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 0
      // 0c0: aload 10
      // 0c2: ifnonnull 114
      // 0c5: getfield a/b.L La/r5;
      // 0c8: getstatic a/r5.Z La/r5;
      // 0cb: if_acmpne 113
      // 0ce: goto 0dc
      // 0d1: ldc2_w -3956910724709008765
      // 0d4: lload 4
      // 0d6: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 0
      // 0dd: lload 6
      // 0df: aload 3
      // 0e0: iload 2
      // 0e1: fconst_0
      // 0e2: bipush 4
      // 0e3: anewarray 4
      // 0e6: dup_x1
      // 0e7: swap
      // 0e8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0eb: bipush 3
      // 0ec: swap
      // 0ed: aastore
      // 0ee: dup_x1
      // 0ef: swap
      // 0f0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f3: bipush 2
      // 0f4: swap
      // 0f5: aastore
      // 0f6: dup_x1
      // 0f7: swap
      // 0f8: bipush 1
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x2
      // 0fc: dup_x2
      // 0fd: pop
      // 0fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 101: bipush 0
      // 102: swap
      // 103: aastore
      // 104: invokevirtual a/b.z ([Ljava/lang/Object;)V
      // 107: return
      // 108: ldc2_w -3956910724709008765
      // 10b: lload 4
      // 10d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: aload 0
      // 114: getfield a/b.f La/l3;
      // 117: bipush 0
      // 118: anewarray 4
      // 11b: invokevirtual a/l3.j ([Ljava/lang/Object;)D
      // 11e: dstore 11
      // 120: aload 3
      // 121: iload 2
      // 122: aload 0
      // 123: getfield a/b.f La/l3;
      // 126: bipush 0
      // 127: anewarray 4
      // 12a: invokevirtual a/l3.P ([Ljava/lang/Object;)D
      // 12d: dload 11
      // 12f: dmul
      // 130: d2f
      // 131: aload 0
      // 132: getfield a/b.f La/l3;
      // 135: bipush 0
      // 136: anewarray 4
      // 139: invokevirtual a/l3.O ([Ljava/lang/Object;)D
      // 13c: dload 11
      // 13e: dmul
      // 13f: d2f
      // 140: aload 0
      // 141: getfield a/b.f La/l3;
      // 144: bipush 0
      // 145: anewarray 4
      // 148: invokevirtual a/l3.M ([Ljava/lang/Object;)D
      // 14b: dload 11
      // 14d: dmul
      // 14e: d2f
      // 14f: aload 0
      // 150: getfield a/b.f La/l3;
      // 153: bipush 0
      // 154: anewarray 4
      // 157: invokevirtual a/l3.w ([Ljava/lang/Object;)D
      // 15a: dload 11
      // 15c: dmul
      // 15d: d2f
      // 15e: lload 8
      // 160: bipush 7
      // 162: anewarray 4
      // 165: dup_x2
      // 166: dup_x2
      // 167: pop
      // 168: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16b: bipush 6
      // 16d: swap
      // 16e: aastore
      // 16f: dup_x1
      // 170: swap
      // 171: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 174: bipush 5
      // 175: swap
      // 176: aastore
      // 177: dup_x1
      // 178: swap
      // 179: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17c: bipush 4
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x1
      // 180: swap
      // 181: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 184: bipush 3
      // 185: swap
      // 186: aastore
      // 187: dup_x1
      // 188: swap
      // 189: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18c: bipush 2
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x1
      // 190: swap
      // 191: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 194: bipush 1
      // 195: swap
      // 196: aastore
      // 197: dup_x1
      // 198: swap
      // 199: bipush 0
      // 19a: swap
      // 19b: aastore
      // 19c: invokestatic a/b.m ([Ljava/lang/Object;)V
      // 19f: return
      // try (37 -> 43): 44 a/Pl
      // try (40 -> 105): 105 a/Pl
      // try (110 -> 115): 116 a/Pl
      // try (112 -> 153): 153 a/Pl
   }

   private void U(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 3
      // 015: dup
      // 016: bipush 3
      // 017: aaload
      // 018: checkcast java/lang/Long
      // 01b: invokevirtual java/lang/Long.longValue ()J
      // 01e: lstore 5
      // 020: dup
      // 021: bipush 0
      // 022: aaload
      // 023: checkcast [B
      // 026: astore 7
      // 028: pop
      // 029: getstatic a/b.ab J
      // 02c: lload 5
      // 02e: lxor
      // 02f: lstore 5
      // 031: lload 5
      // 033: dup2
      // 034: ldc2_w 27870389474796
      // 037: lxor
      // 038: lstore 8
      // 03a: pop2
      // 03b: ldc2_w -8826343682222942520
      // 03e: lload 5
      // 040: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: aload 0
      // 046: getfield a/b.L La/r5;
      // 049: lload 8
      // 04b: bipush 1
      // 04c: anewarray 4
      // 04f: dup_x2
      // 050: dup_x2
      // 051: pop
      // 052: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 055: bipush 0
      // 056: swap
      // 057: aastore
      // 058: invokevirtual a/r5.P ([Ljava/lang/Object;)Z
      // 05b: istore 11
      // 05d: astore 10
      // 05f: aload 7
      // 061: iload 2
      // 062: aload 0
      // 063: aload 10
      // 065: ifnonnull 08f
      // 068: getfield a/b.L La/r5;
      // 06b: getstatic a/r5.E La/r5;
      // 06e: if_acmpne 08e
      // 071: goto 07f
      // 074: ldc2_w -8826452900308552169
      // 077: lload 5
      // 079: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: fconst_0
      // 080: goto 09a
      // 083: ldc2_w -8826452900308552169
      // 086: lload 5
      // 088: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 0
      // 08f: getfield a/b.f La/l3;
      // 092: bipush 0
      // 093: anewarray 4
      // 096: invokevirtual a/l3.J ([Ljava/lang/Object;)D
      // 099: d2f
      // 09a: bipush 3
      // 09b: anewarray 4
      // 09e: dup_x1
      // 09f: swap
      // 0a0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0a3: bipush 2
      // 0a4: swap
      // 0a5: aastore
      // 0a6: dup_x1
      // 0a7: swap
      // 0a8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ab: bipush 1
      // 0ac: swap
      // 0ad: aastore
      // 0ae: dup_x1
      // 0af: swap
      // 0b0: bipush 0
      // 0b1: swap
      // 0b2: aastore
      // 0b3: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 0b6: aload 7
      // 0b8: iload 2
      // 0b9: bipush 4
      // 0ba: iadd
      // 0bb: iload 11
      // 0bd: ifeq 0d2
      // 0c0: aload 0
      // 0c1: getfield a/b.y F
      // 0c4: goto 0db
      // 0c7: ldc2_w -8826452900308552169
      // 0ca: lload 5
      // 0cc: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 0
      // 0d3: getfield a/b.G D
      // 0d6: dconst_0
      // 0d7: invokestatic java/lang/Math.max (DD)D
      // 0da: d2f
      // 0db: bipush 3
      // 0dc: anewarray 4
      // 0df: dup_x1
      // 0e0: swap
      // 0e1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e4: bipush 2
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ec: bipush 1
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: bipush 0
      // 0f2: swap
      // 0f3: aastore
      // 0f4: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 0f7: aload 7
      // 0f9: iload 2
      // 0fa: lload 5
      // 0fc: lconst_1
      // 0fd: lcmp
      // 0fe: ifle 1d9
      // 101: sipush 29648
      // 104: ldc2_w 4975895855576671168
      // 107: lload 5
      // 109: lxor
      // 10a: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: iadd
      // 110: aload 10
      // 112: ifnonnull 1d9
      // 115: aload 0
      // 116: getfield a/b.f La/l3;
      // 119: bipush 0
      // 11a: anewarray 4
      // 11d: invokevirtual a/l3.c ([Ljava/lang/Object;)La/lx;
      // 120: invokevirtual a/lx.f ()I
      // 123: lconst_0
      // 124: lload 5
      // 126: lcmp
      // 127: ifge 1b7
      // 12a: i2f
      // 12b: bipush 3
      // 12c: anewarray 4
      // 12f: dup_x1
      // 130: swap
      // 131: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 134: bipush 2
      // 135: swap
      // 136: aastore
      // 137: dup_x1
      // 138: swap
      // 139: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13c: bipush 1
      // 13d: swap
      // 13e: aastore
      // 13f: dup_x1
      // 140: swap
      // 141: bipush 0
      // 142: swap
      // 143: aastore
      // 144: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 147: iload 11
      // 149: ifeq 19d
      // 14c: goto 15a
      // 14f: ldc2_w -8826452900308552169
      // 152: lload 5
      // 154: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: aload 7
      // 15c: iload 2
      // 15d: sipush 3446
      // 160: ldc2_w 7972246404675902844
      // 163: lload 5
      // 165: lxor
      // 166: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: iadd
      // 16c: dload 3
      // 16d: d2f
      // 16e: bipush 3
      // 16f: anewarray 4
      // 172: dup_x1
      // 173: swap
      // 174: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 177: bipush 2
      // 178: swap
      // 179: aastore
      // 17a: dup_x1
      // 17b: swap
      // 17c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17f: bipush 1
      // 180: swap
      // 181: aastore
      // 182: dup_x1
      // 183: swap
      // 184: bipush 0
      // 185: swap
      // 186: aastore
      // 187: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 18a: aload 10
      // 18c: ifnull 240
      // 18f: goto 19d
      // 192: ldc2_w -8826452900308552169
      // 195: lload 5
      // 197: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: aload 7
      // 19f: iload 2
      // 1a0: sipush 3446
      // 1a3: ldc2_w 2485257706857101147
      // 1a6: lload 5
      // 1a8: lcmp
      // 1a9: ifle 211
      // 1ac: ldc2_w 7972246404675902844
      // 1af: lload 5
      // 1b1: lxor
      // 1b2: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: aload 10
      // 1b9: ifnonnull 211
      // 1bc: goto 1ca
      // 1bf: ldc2_w -8826452900308552169
      // 1c2: lload 5
      // 1c4: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: athrow
      // 1ca: iadd
      // 1cb: goto 1d9
      // 1ce: ldc2_w -8826452900308552169
      // 1d1: lload 5
      // 1d3: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: athrow
      // 1d9: aload 0
      // 1da: lload 5
      // 1dc: lconst_1
      // 1dd: lcmp
      // 1de: ifle 20e
      // 1e1: getfield a/b.L La/r5;
      // 1e4: getstatic a/r5.E La/r5;
      // 1e7: if_acmpne 20d
      // 1ea: aload 0
      // 1eb: getfield a/b.o Z
      // 1ee: ifeq 223
      // 1f1: goto 1ff
      // 1f4: ldc2_w -8826452900308552169
      // 1f7: lload 5
      // 1f9: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: athrow
      // 1ff: goto 214
      // 202: ldc2_w -8826452900308552169
      // 205: lload 5
      // 207: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: athrow
      // 20d: aload 0
      // 20e: getfield a/b.Q Z
      // 211: ifeq 223
      // 214: fconst_1
      // 215: goto 224
      // 218: ldc2_w -8826452900308552169
      // 21b: lload 5
      // 21d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: athrow
      // 223: fconst_0
      // 224: bipush 3
      // 225: anewarray 4
      // 228: dup_x1
      // 229: swap
      // 22a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 22d: bipush 2
      // 22e: swap
      // 22f: aastore
      // 230: dup_x1
      // 231: swap
      // 232: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 235: bipush 1
      // 236: swap
      // 237: aastore
      // 238: dup_x1
      // 239: swap
      // 23a: bipush 0
      // 23b: swap
      // 23c: aastore
      // 23d: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 240: return
      // try (53 -> 61): 62 a/Pl
      // try (58 -> 68): 68 a/Pl
      // try (78 -> 107): 107 a/Pl
      // try (116 -> 183): 184 a/Pl
      // try (150 -> 220): 221 a/Pl
      // try (188 -> 238): 239 a/Pl
      // try (225 -> 244): 245 a/Pl
      // try (249 -> 260): 261 a/Pl
      // try (257 -> 266): 266 a/Pl
      // try (272 -> 275): 275 a/Pl
   }

   private void W(Object[] param1) {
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
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 2
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast [B
      // 01c: astore 6
      // 01e: pop
      // 01f: getstatic a/b.ab J
      // 022: lload 4
      // 024: lxor
      // 025: lstore 4
      // 027: lload 4
      // 029: dup2
      // 02a: ldc2_w 106953326619794
      // 02d: lxor
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w 113084967998824
      // 034: lxor
      // 035: lstore 9
      // 037: pop2
      // 038: ldc2_w 8609922391961527350
      // 03b: lload 4
      // 03d: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: astore 11
      // 044: aload 0
      // 045: aload 11
      // 047: ifnonnull 079
      // 04a: getfield a/b.L La/r5;
      // 04d: ldc2_w 8909680802267835910
      // 050: lload 4
      // 052: lcmp
      // 053: iflt 09f
      // 056: getstatic a/r5.S La/r5;
      // 059: if_acmpne 09c
      // 05c: goto 06a
      // 05f: ldc2_w 8609811808112248041
      // 062: lload 4
      // 064: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: aload 0
      // 06b: goto 079
      // 06e: ldc2_w 8609811808112248041
      // 071: lload 4
      // 073: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: aload 6
      // 07b: iload 2
      // 07c: lload 7
      // 07e: bipush 3
      // 07f: anewarray 4
      // 082: dup_x2
      // 083: dup_x2
      // 084: pop
      // 085: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 088: bipush 2
      // 089: swap
      // 08a: aastore
      // 08b: dup_x1
      // 08c: swap
      // 08d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 090: bipush 1
      // 091: swap
      // 092: aastore
      // 093: dup_x1
      // 094: swap
      // 095: bipush 0
      // 096: swap
      // 097: aastore
      // 098: invokevirtual a/b.J ([Ljava/lang/Object;)V
      // 09b: return
      // 09c: aload 1
      // 09d: bipush 3
      // 09e: aaload
      // 09f: checkcast a/tQ
      // 0a2: invokevirtual a/tQ.el ()La/AF;
      // 0a5: astore 12
      // 0a7: aload 6
      // 0a9: iload 2
      // 0aa: aload 0
      // 0ab: getfield a/b._z D
      // 0ae: d2f
      // 0af: aload 12
      // 0b1: invokevirtual a/AF.Xg ()F
      // 0b4: fmul
      // 0b5: aload 0
      // 0b6: getfield a/b.h D
      // 0b9: d2f
      // 0ba: aload 12
      // 0bc: invokevirtual a/AF.XL ()F
      // 0bf: fmul
      // 0c0: aload 0
      // 0c1: getfield a/b.X D
      // 0c4: d2f
      // 0c5: aload 12
      // 0c7: invokevirtual a/AF.XJ ()F
      // 0ca: fmul
      // 0cb: aload 0
      // 0cc: getfield a/b.k D
      // 0cf: d2f
      // 0d0: aload 12
      // 0d2: invokevirtual a/AF.Xe ()F
      // 0d5: fmul
      // 0d6: lload 9
      // 0d8: bipush 7
      // 0da: anewarray 4
      // 0dd: dup_x2
      // 0de: dup_x2
      // 0df: pop
      // 0e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e3: bipush 6
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ec: bipush 5
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f4: bipush 4
      // 0f5: swap
      // 0f6: aastore
      // 0f7: dup_x1
      // 0f8: swap
      // 0f9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0fc: bipush 3
      // 0fd: swap
      // 0fe: aastore
      // 0ff: dup_x1
      // 100: swap
      // 101: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 104: bipush 2
      // 105: swap
      // 106: aastore
      // 107: dup_x1
      // 108: swap
      // 109: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10c: bipush 1
      // 10d: swap
      // 10e: aastore
      // 10f: dup_x1
      // 110: swap
      // 111: bipush 0
      // 112: swap
      // 113: aastore
      // 114: invokestatic a/b.m ([Ljava/lang/Object;)V
      // 117: return
      // try (37 -> 47): 48 a/Pl
      // try (40 -> 53): 54 a/Pl
   }

   private void t(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast [B
      // 012: astore 2
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 3
      // 01d: pop
      // 01e: getstatic a/b.ab J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: lload 3
      // 025: dup2
      // 026: ldc2_w 18600737758136
      // 029: lxor
      // 02a: lstore 6
      // 02c: dup2
      // 02d: ldc2_w 60940867801081
      // 030: lxor
      // 031: lstore 8
      // 033: dup2
      // 034: ldc2_w 25793225777730
      // 037: lxor
      // 038: lstore 10
      // 03a: pop2
      // 03b: ldc2_w -4587224768681618660
      // 03e: lload 3
      // 03f: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: astore 12
      // 046: getstatic a/g1.Y [I
      // 049: aload 0
      // 04a: getfield a/b.L La/r5;
      // 04d: invokevirtual a/r5.ordinal ()I
      // 050: iaload
      // 051: tableswitch 145 1 4 31 31 92 92
      // 070: aload 2
      // 071: lload 8
      // 073: iload 5
      // 075: aload 0
      // 076: getfield a/b.g La/CNk;
      // 079: bipush 4
      // 07a: anewarray 4
      // 07d: dup_x1
      // 07e: swap
      // 07f: bipush 3
      // 080: swap
      // 081: aastore
      // 082: dup_x1
      // 083: swap
      // 084: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 087: bipush 2
      // 088: swap
      // 089: aastore
      // 08a: dup_x2
      // 08b: dup_x2
      // 08c: pop
      // 08d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 090: bipush 1
      // 091: swap
      // 092: aastore
      // 093: dup_x1
      // 094: swap
      // 095: bipush 0
      // 096: swap
      // 097: aastore
      // 098: invokestatic a/b.l ([Ljava/lang/Object;)V
      // 09b: aload 12
      // 09d: ifnull 143
      // 0a0: goto 0ad
      // 0a3: ldc2_w -4587404859641613373
      // 0a6: lload 3
      // 0a7: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: aload 0
      // 0ae: aload 2
      // 0af: iload 5
      // 0b1: lload 6
      // 0b3: bipush 3
      // 0b4: anewarray 4
      // 0b7: dup_x2
      // 0b8: dup_x2
      // 0b9: pop
      // 0ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bd: bipush 2
      // 0be: swap
      // 0bf: aastore
      // 0c0: dup_x1
      // 0c1: swap
      // 0c2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c5: bipush 1
      // 0c6: swap
      // 0c7: aastore
      // 0c8: dup_x1
      // 0c9: swap
      // 0ca: bipush 0
      // 0cb: swap
      // 0cc: aastore
      // 0cd: invokevirtual a/b.J ([Ljava/lang/Object;)V
      // 0d0: aload 12
      // 0d2: ifnull 143
      // 0d5: goto 0e2
      // 0d8: ldc2_w -4587404859641613373
      // 0db: lload 3
      // 0dc: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: athrow
      // 0e2: aload 2
      // 0e3: iload 5
      // 0e5: aload 0
      // 0e6: getfield a/b.x F
      // 0e9: aload 0
      // 0ea: getfield a/b.R F
      // 0ed: aload 0
      // 0ee: getfield a/b._K F
      // 0f1: aload 0
      // 0f2: getfield a/b._a F
      // 0f5: lload 10
      // 0f7: bipush 7
      // 0f9: anewarray 4
      // 0fc: dup_x2
      // 0fd: dup_x2
      // 0fe: pop
      // 0ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 102: bipush 6
      // 104: swap
      // 105: aastore
      // 106: dup_x1
      // 107: swap
      // 108: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 10b: bipush 5
      // 10c: swap
      // 10d: aastore
      // 10e: dup_x1
      // 10f: swap
      // 110: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 113: bipush 4
      // 114: swap
      // 115: aastore
      // 116: dup_x1
      // 117: swap
      // 118: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 11b: bipush 3
      // 11c: swap
      // 11d: aastore
      // 11e: dup_x1
      // 11f: swap
      // 120: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 123: bipush 2
      // 124: swap
      // 125: aastore
      // 126: dup_x1
      // 127: swap
      // 128: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12b: bipush 1
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x1
      // 12f: swap
      // 130: bipush 0
      // 131: swap
      // 132: aastore
      // 133: invokestatic a/b.m ([Ljava/lang/Object;)V
      // 136: goto 143
      // 139: ldc2_w -4587404859641613373
      // 13c: lload 3
      // 13d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: return
      // try (41 -> 80): 81 a/Pl
      // try (47 -> 112): 113 a/Pl
      // try (85 -> 173): 174 a/Pl
   }

   private void k(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast [B
      // 012: astore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 3
      // 01d: pop
      // 01e: getstatic a/b.ab J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: ldc2_w -378344809293354507
      // 027: lload 3
      // 028: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: astore 6
      // 02f: aload 0
      // 030: aload 6
      // 032: ifnonnull 059
      // 035: getfield a/b.L La/r5;
      // 038: getstatic a/r5.s La/r5;
      // 03b: if_acmpeq 062
      // 03e: goto 04b
      // 041: ldc2_w -378445769763059414
      // 044: lload 3
      // 045: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 0
      // 04c: goto 059
      // 04f: ldc2_w -378445769763059414
      // 052: lload 3
      // 053: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: getfield a/b.L La/r5;
      // 05c: getstatic a/r5.T La/r5;
      // 05f: if_acmpne 070
      // 062: bipush 1
      // 063: goto 071
      // 066: ldc2_w -378445769763059414
      // 069: lload 3
      // 06a: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: bipush 0
      // 071: istore 7
      // 073: aload 2
      // 074: iload 5
      // 076: iload 7
      // 078: aload 6
      // 07a: ifnonnull 0a3
      // 07d: ifeq 09f
      // 080: goto 08d
      // 083: ldc2_w -378445769763059414
      // 086: lload 3
      // 087: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 0
      // 08e: getfield a/b.Y I
      // 091: i2f
      // 092: goto 0a4
      // 095: ldc2_w -378445769763059414
      // 098: lload 3
      // 099: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: aload 0
      // 0a0: getfield a/b.u I
      // 0a3: i2f
      // 0a4: bipush 3
      // 0a5: anewarray 4
      // 0a8: dup_x1
      // 0a9: swap
      // 0aa: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ad: bipush 2
      // 0ae: lconst_0
      // 0af: lload 3
      // 0b0: lcmp
      // 0b1: ifge 2f8
      // 0b4: swap
      // 0b5: aastore
      // 0b6: dup_x1
      // 0b7: swap
      // 0b8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bb: bipush 1
      // 0bc: swap
      // 0bd: aastore
      // 0be: dup_x1
      // 0bf: swap
      // 0c0: bipush 0
      // 0c1: swap
      // 0c2: aastore
      // 0c3: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 0c6: aload 2
      // 0c7: iload 5
      // 0c9: aload 6
      // 0cb: ifnonnull 2e2
      // 0ce: bipush 4
      // 0cf: iadd
      // 0d0: aload 0
      // 0d1: getfield a/b.L La/r5;
      // 0d4: bipush 0
      // 0d5: anewarray 4
      // 0d8: invokevirtual a/r5.k ([Ljava/lang/Object;)F
      // 0db: bipush 3
      // 0dc: anewarray 4
      // 0df: dup_x1
      // 0e0: swap
      // 0e1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e4: bipush 2
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ec: bipush 1
      // 0ed: swap
      // 0ee: aastore
      // 0ef: lload 3
      // 0f0: lconst_1
      // 0f1: lcmp
      // 0f2: ifle 2bc
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 0fd: getstatic a/g1.Y [I
      // 100: aload 0
      // 101: getfield a/b.L La/r5;
      // 104: invokevirtual a/r5.ordinal ()I
      // 107: iaload
      // 108: tableswitch 395 1 4 167 277 42 42
      // 128: ldc2_w -378445769763059414
      // 12b: lload 3
      // 12c: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: aload 2
      // 133: iload 5
      // 135: sipush 29648
      // 138: ldc2_w 4975827377744387325
      // 13b: lload 3
      // 13c: lxor
      // 13d: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: iadd
      // 143: aload 0
      // 144: getfield a/b.I I
      // 147: i2f
      // 148: bipush 3
      // 149: anewarray 4
      // 14c: dup_x1
      // 14d: swap
      // 14e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 151: bipush 2
      // 152: swap
      // 153: aastore
      // 154: dup_x1
      // 155: swap
      // 156: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 159: bipush 1
      // 15a: swap
      // 15b: aastore
      // 15c: dup_x1
      // 15d: swap
      // 15e: bipush 0
      // 15f: swap
      // 160: aastore
      // 161: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 164: aload 6
      // 166: aload 2
      // 167: iload 5
      // 169: sipush 3446
      // 16c: ldc2_w 7972292267743765057
      // 16f: lload 3
      // 170: lxor
      // 171: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: iadd
      // 177: aload 0
      // 178: getfield a/b.f La/l3;
      // 17b: bipush 0
      // 17c: anewarray 4
      // 17f: invokevirtual a/l3.v ([Ljava/lang/Object;)D
      // 182: d2f
      // 183: bipush 3
      // 184: anewarray 4
      // 187: dup_x1
      // 188: swap
      // 189: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18c: bipush 2
      // 18d: swap
      // 18e: aastore
      // 18f: dup_x1
      // 190: swap
      // 191: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 194: bipush 1
      // 195: swap
      // 196: aastore
      // 197: dup_x1
      // 198: swap
      // 199: bipush 0
      // 19a: swap
      // 19b: aastore
      // 19c: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 19f: ifnull 30a
      // 1a2: goto 1af
      // 1a5: ldc2_w -378445769763059414
      // 1a8: lload 3
      // 1a9: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: athrow
      // 1af: aload 2
      // 1b0: iload 5
      // 1b2: sipush 29648
      // 1b5: ldc2_w 4975827377744387325
      // 1b8: lload 3
      // 1b9: lxor
      // 1ba: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: iadd
      // 1c0: fconst_0
      // 1c1: bipush 3
      // 1c2: anewarray 4
      // 1c5: dup_x1
      // 1c6: swap
      // 1c7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1ca: bipush 2
      // 1cb: swap
      // 1cc: aastore
      // 1cd: dup_x1
      // 1ce: swap
      // 1cf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d2: bipush 1
      // 1d3: swap
      // 1d4: aastore
      // 1d5: dup_x1
      // 1d6: swap
      // 1d7: bipush 0
      // 1d8: swap
      // 1d9: aastore
      // 1da: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 1dd: aload 6
      // 1df: aload 2
      // 1e0: iload 5
      // 1e2: sipush 3446
      // 1e5: ldc2_w 7972292267743765057
      // 1e8: lload 3
      // 1e9: lxor
      // 1ea: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: iadd
      // 1f0: fconst_0
      // 1f1: bipush 3
      // 1f2: anewarray 4
      // 1f5: dup_x1
      // 1f6: swap
      // 1f7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1fa: bipush 2
      // 1fb: swap
      // 1fc: aastore
      // 1fd: dup_x1
      // 1fe: swap
      // 1ff: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 202: bipush 1
      // 203: swap
      // 204: aastore
      // 205: dup_x1
      // 206: swap
      // 207: bipush 0
      // 208: swap
      // 209: aastore
      // 20a: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 20d: ifnull 30a
      // 210: goto 21d
      // 213: ldc2_w -378445769763059414
      // 216: lload 3
      // 217: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: athrow
      // 21d: aload 2
      // 21e: iload 5
      // 220: sipush 29648
      // 223: ldc2_w 4975827377744387325
      // 226: lload 3
      // 227: lxor
      // 228: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: iadd
      // 22e: aload 0
      // 22f: getfield a/b.S D
      // 232: d2f
      // 233: bipush 3
      // 234: anewarray 4
      // 237: dup_x1
      // 238: swap
      // 239: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 23c: bipush 2
      // 23d: swap
      // 23e: aastore
      // 23f: dup_x1
      // 240: swap
      // 241: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 244: bipush 1
      // 245: swap
      // 246: aastore
      // 247: dup_x1
      // 248: swap
      // 249: bipush 0
      // 24a: swap
      // 24b: aastore
      // 24c: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 24f: aload 6
      // 251: aload 2
      // 252: iload 5
      // 254: sipush 3446
      // 257: ldc2_w 7972292267743765057
      // 25a: lload 3
      // 25b: lxor
      // 25c: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: iadd
      // 262: aload 0
      // 263: getfield a/b.E D
      // 266: d2f
      // 267: bipush 3
      // 268: anewarray 4
      // 26b: dup_x1
      // 26c: swap
      // 26d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 270: bipush 2
      // 271: swap
      // 272: aastore
      // 273: dup_x1
      // 274: swap
      // 275: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 278: bipush 1
      // 279: swap
      // 27a: aastore
      // 27b: dup_x1
      // 27c: swap
      // 27d: bipush 0
      // 27e: swap
      // 27f: aastore
      // 280: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 283: ifnull 30a
      // 286: goto 293
      // 289: ldc2_w -378445769763059414
      // 28c: lload 3
      // 28d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: athrow
      // 293: aload 2
      // 294: iload 5
      // 296: sipush 29648
      // 299: ldc2_w 4975827377744387325
      // 29c: lload 3
      // 29d: lxor
      // 29e: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: iadd
      // 2a4: aload 0
      // 2a5: getfield a/b.Z F
      // 2a8: bipush 3
      // 2a9: anewarray 4
      // 2ac: dup_x1
      // 2ad: swap
      // 2ae: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2b1: bipush 2
      // 2b2: swap
      // 2b3: aastore
      // 2b4: dup_x1
      // 2b5: swap
      // 2b6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b9: bipush 1
      // 2ba: swap
      // 2bb: aastore
      // 2bc: dup_x1
      // 2bd: swap
      // 2be: bipush 0
      // 2bf: swap
      // 2c0: aastore
      // 2c1: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 2c4: aload 2
      // 2c5: iload 5
      // 2c7: sipush 3446
      // 2ca: ldc2_w 7972292267743765057
      // 2cd: lload 3
      // 2ce: lxor
      // 2cf: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: iadd
      // 2d5: goto 2e2
      // 2d8: ldc2_w -378445769763059414
      // 2db: lload 3
      // 2dc: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: athrow
      // 2e2: aload 0
      // 2e3: getfield a/b.f La/l3;
      // 2e6: bipush 0
      // 2e7: anewarray 4
      // 2ea: invokevirtual a/l3.v ([Ljava/lang/Object;)D
      // 2ed: d2f
      // 2ee: bipush 3
      // 2ef: anewarray 4
      // 2f2: dup_x1
      // 2f3: swap
      // 2f4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2f7: bipush 2
      // 2f8: swap
      // 2f9: aastore
      // 2fa: dup_x1
      // 2fb: swap
      // 2fc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2ff: bipush 1
      // 300: swap
      // 301: aastore
      // 302: dup_x1
      // 303: swap
      // 304: bipush 0
      // 305: swap
      // 306: aastore
      // 307: invokestatic a/b.K ([Ljava/lang/Object;)V
      // 30a: return
      // try (27 -> 33): 34 a/Pl
      // try (30 -> 39): 40 a/Pl
      // try (44 -> 49): 49 a/Pl
      // try (55 -> 61): 62 a/Pl
      // try (60 -> 70): 70 a/Pl
      // try (77 -> 142): 142 a/Pl
      // try (105 -> 213): 214 a/Pl
      // try (146 -> 278): 279 a/Pl
      // try (218 -> 347): 348 a/Pl
      // try (283 -> 390): 391 a/Pl
   }

   private static void N(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast [B
      // 12: astore 2
      // 13: dup
      // 14: bipush 2
      // 15: aaload
      // 16: checkcast a/VX
      // 19: astore 3
      // 1a: dup
      // 1b: bipush 1
      // 1c: aaload
      // 1d: checkcast java/lang/Integer
      // 20: invokevirtual java/lang/Integer.intValue ()I
      // 23: istore 1
      // 24: pop
      // 25: getstatic a/b.ab J
      // 28: lload 4
      // 2a: lxor
      // 2b: lstore 4
      // 2d: lload 4
      // 2f: dup2
      // 30: ldc2_w 65170154063786
      // 33: lxor
      // 34: lstore 6
      // 36: pop2
      // 37: ldc2_w -6503537265636624652
      // 3a: lload 4
      // 3c: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: astore 8
      // 43: aload 2
      // 44: iload 1
      // 45: aload 3
      // 46: invokevirtual a/VX.rU ()F
      // 49: aload 3
      // 4a: invokevirtual a/VX.rM ()F
      // 4d: aload 3
      // 4e: aload 8
      // 50: ifnonnull 76
      // 53: invokevirtual a/VX.Qv ()Z
      // 56: ifeq 7c
      // 59: goto 67
      // 5c: ldc2_w -6503638056413407701
      // 5f: lload 4
      // 61: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 3
      // 68: goto 76
      // 6b: ldc2_w -6503638056413407701
      // 6e: lload 4
      // 70: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: invokevirtual a/VX.rN ()F
      // 79: goto 7f
      // 7c: ldc_w -1.0
      // 7f: aload 3
      // 80: aload 8
      // 82: ifnonnull a8
      // 85: invokevirtual a/VX.Qv ()Z
      // 88: ifeq ae
      // 8b: goto 99
      // 8e: ldc2_w -6503638056413407701
      // 91: lload 4
      // 93: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: aload 3
      // 9a: goto a8
      // 9d: ldc2_w -6503638056413407701
      // a0: lload 4
      // a2: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: invokevirtual a/VX.rT ()F
      // ab: goto b1
      // ae: ldc_w -1.0
      // b1: lload 6
      // b3: bipush 7
      // b5: anewarray 4
      // b8: dup_x2
      // b9: dup_x2
      // ba: pop
      // bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // be: bipush 6
      // c0: swap
      // c1: aastore
      // c2: dup_x1
      // c3: swap
      // c4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // c7: bipush 5
      // c8: swap
      // c9: aastore
      // ca: dup_x1
      // cb: swap
      // cc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // cf: bipush 4
      // d0: swap
      // d1: aastore
      // d2: dup_x1
      // d3: swap
      // d4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d7: bipush 3
      // d8: swap
      // d9: aastore
      // da: dup_x1
      // db: swap
      // dc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // df: bipush 2
      // e0: swap
      // e1: aastore
      // e2: dup_x1
      // e3: swap
      // e4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // e7: bipush 1
      // e8: swap
      // e9: aastore
      // ea: dup_x1
      // eb: swap
      // ec: bipush 0
      // ed: swap
      // ee: aastore
      // ef: invokestatic a/b.m ([Ljava/lang/Object;)V
      // f2: return
      // try (38 -> 49): 50 a/Pl
      // try (47 -> 55): 56 a/Pl
      // try (63 -> 68): 69 a/Pl
      // try (66 -> 74): 75 a/Pl
   }

   private static void T(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast [B
      // 007: astore 1
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast a/VX
      // 00e: astore 2
      // 00f: dup
      // 010: bipush 3
      // 011: aaload
      // 012: checkcast java/lang/Long
      // 015: invokevirtual java/lang/Long.longValue ()J
      // 018: lstore 4
      // 01a: dup
      // 01b: bipush 1
      // 01c: aaload
      // 01d: checkcast java/lang/Integer
      // 020: invokevirtual java/lang/Integer.intValue ()I
      // 023: istore 3
      // 024: pop
      // 025: getstatic a/b.ab J
      // 028: lload 4
      // 02a: lxor
      // 02b: lstore 4
      // 02d: lload 4
      // 02f: dup2
      // 030: ldc2_w 25967696008349
      // 033: lxor
      // 034: lstore 6
      // 036: dup2
      // 037: ldc2_w 22179294191481
      // 03a: lxor
      // 03b: lstore 8
      // 03d: pop2
      // 03e: ldc2_w 4178459446957910710
      // 041: lload 4
      // 043: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: aload 2
      // 049: invokevirtual a/VX.FZ ()La/lO;
      // 04c: astore 11
      // 04e: astore 10
      // 050: aload 11
      // 052: aload 10
      // 054: ifnonnull 0bd
      // 057: ifnonnull 0bb
      // 05a: goto 068
      // 05d: ldc2_w 4178349037600098921
      // 060: lload 4
      // 062: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: aload 1
      // 069: iload 3
      // 06a: bipush 0
      // 06b: bipush 0
      // 06c: bipush 0
      // 06d: lload 6
      // 06f: bipush 0
      // 070: bipush 7
      // 072: anewarray 4
      // 075: dup_x1
      // 076: swap
      // 077: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07a: bipush 6
      // 07c: swap
      // 07d: aastore
      // 07e: dup_x2
      // 07f: dup_x2
      // 080: pop
      // 081: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 084: bipush 5
      // 085: swap
      // 086: aastore
      // 087: dup_x1
      // 088: swap
      // 089: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08c: bipush 4
      // 08d: swap
      // 08e: aastore
      // 08f: dup_x1
      // 090: swap
      // 091: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 094: bipush 3
      // 095: swap
      // 096: aastore
      // 097: dup_x1
      // 098: swap
      // 099: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09c: bipush 2
      // 09d: swap
      // 09e: aastore
      // 09f: dup_x1
      // 0a0: swap
      // 0a1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a4: bipush 1
      // 0a5: swap
      // 0a6: aastore
      // 0a7: dup_x1
      // 0a8: swap
      // 0a9: bipush 0
      // 0aa: swap
      // 0ab: aastore
      // 0ac: invokestatic a/b.j ([Ljava/lang/Object;)V
      // 0af: return
      // 0b0: ldc2_w 4178349037600098921
      // 0b3: lload 4
      // 0b5: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: aload 11
      // 0bd: invokevirtual a/lO.uI ()La/G4;
      // 0c0: astore 12
      // 0c2: ldc2_w 2.0
      // 0c5: aload 12
      // 0c7: invokevirtual a/G4.gf ()D
      // 0ca: dmul
      // 0cb: dstore 13
      // 0cd: aload 1
      // 0ce: iload 3
      // 0cf: aload 12
      // 0d1: invokevirtual a/G4.ga ()D
      // 0d4: lload 8
      // 0d6: dup2_x2
      // 0d7: pop2
      // 0d8: aload 2
      // 0d9: invokevirtual a/VX.rU ()F
      // 0dc: aload 11
      // 0de: invokevirtual a/lO.YB ()F
      // 0e1: fsub
      // 0e2: f2d
      // 0e3: dload 13
      // 0e5: bipush 4
      // 0e6: anewarray 4
      // 0e9: dup_x2
      // 0ea: dup_x2
      // 0eb: pop
      // 0ec: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ef: bipush 3
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x2
      // 0f3: dup_x2
      // 0f4: pop
      // 0f5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f8: bipush 2
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x2
      // 0fc: dup_x2
      // 0fd: pop
      // 0fe: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 101: bipush 1
      // 102: swap
      // 103: aastore
      // 104: dup_x2
      // 105: dup_x2
      // 106: pop
      // 107: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10a: bipush 0
      // 10b: swap
      // 10c: aastore
      // 10d: invokestatic a/b.M ([Ljava/lang/Object;)I
      // 110: aload 12
      // 112: invokevirtual a/G4.gl ()D
      // 115: lload 8
      // 117: dup2_x2
      // 118: pop2
      // 119: aload 2
      // 11a: invokevirtual a/VX.rM ()F
      // 11d: aload 11
      // 11f: invokevirtual a/lO.YV ()F
      // 122: fsub
      // 123: f2d
      // 124: dload 13
      // 126: bipush 4
      // 127: anewarray 4
      // 12a: dup_x2
      // 12b: dup_x2
      // 12c: pop
      // 12d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 130: bipush 3
      // 131: swap
      // 132: aastore
      // 133: dup_x2
      // 134: dup_x2
      // 135: pop
      // 136: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 139: bipush 2
      // 13a: swap
      // 13b: aastore
      // 13c: dup_x2
      // 13d: dup_x2
      // 13e: pop
      // 13f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 142: bipush 1
      // 143: swap
      // 144: aastore
      // 145: dup_x2
      // 146: dup_x2
      // 147: pop
      // 148: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14b: bipush 0
      // 14c: swap
      // 14d: aastore
      // 14e: invokestatic a/b.M ([Ljava/lang/Object;)I
      // 151: aload 12
      // 153: invokevirtual a/G4.gJ ()D
      // 156: lload 8
      // 158: dup2_x2
      // 159: pop2
      // 15a: aload 11
      // 15c: invokevirtual a/lO.YB ()F
      // 15f: aload 11
      // 161: invokevirtual a/lO.Yu ()F
      // 164: fadd
      // 165: aload 2
      // 166: invokevirtual a/VX.rU ()F
      // 169: fsub
      // 16a: aload 2
      // 16b: invokevirtual a/VX.rN ()F
      // 16e: fsub
      // 16f: f2d
      // 170: dload 13
      // 172: bipush 4
      // 173: anewarray 4
      // 176: dup_x2
      // 177: dup_x2
      // 178: pop
      // 179: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 17c: bipush 3
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x2
      // 180: dup_x2
      // 181: pop
      // 182: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 185: bipush 2
      // 186: swap
      // 187: aastore
      // 188: dup_x2
      // 189: dup_x2
      // 18a: pop
      // 18b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 18e: bipush 1
      // 18f: swap
      // 190: aastore
      // 191: dup_x2
      // 192: dup_x2
      // 193: pop
      // 194: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 197: bipush 0
      // 198: swap
      // 199: aastore
      // 19a: invokestatic a/b.M ([Ljava/lang/Object;)I
      // 19d: aload 12
      // 19f: invokevirtual a/G4.gC ()D
      // 1a2: lload 8
      // 1a4: dup2_x2
      // 1a5: pop2
      // 1a6: aload 11
      // 1a8: invokevirtual a/lO.YV ()F
      // 1ab: aload 11
      // 1ad: invokevirtual a/lO.Ym ()F
      // 1b0: fadd
      // 1b1: aload 2
      // 1b2: invokevirtual a/VX.rM ()F
      // 1b5: fsub
      // 1b6: aload 2
      // 1b7: invokevirtual a/VX.rT ()F
      // 1ba: fsub
      // 1bb: f2d
      // 1bc: dload 13
      // 1be: bipush 4
      // 1bf: anewarray 4
      // 1c2: dup_x2
      // 1c3: dup_x2
      // 1c4: pop
      // 1c5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c8: bipush 3
      // 1c9: swap
      // 1ca: aastore
      // 1cb: dup_x2
      // 1cc: dup_x2
      // 1cd: pop
      // 1ce: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d1: bipush 2
      // 1d2: swap
      // 1d3: aastore
      // 1d4: dup_x2
      // 1d5: dup_x2
      // 1d6: pop
      // 1d7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1da: bipush 1
      // 1db: swap
      // 1dc: aastore
      // 1dd: dup_x2
      // 1de: dup_x2
      // 1df: pop
      // 1e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e3: bipush 0
      // 1e4: swap
      // 1e5: aastore
      // 1e6: invokestatic a/b.M ([Ljava/lang/Object;)I
      // 1e9: lload 6
      // 1eb: dup2_x1
      // 1ec: pop2
      // 1ed: bipush 7
      // 1ef: anewarray 4
      // 1f2: dup_x1
      // 1f3: swap
      // 1f4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f7: bipush 6
      // 1f9: swap
      // 1fa: aastore
      // 1fb: dup_x2
      // 1fc: dup_x2
      // 1fd: pop
      // 1fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 201: bipush 5
      // 202: swap
      // 203: aastore
      // 204: dup_x1
      // 205: swap
      // 206: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 209: bipush 4
      // 20a: swap
      // 20b: aastore
      // 20c: dup_x1
      // 20d: swap
      // 20e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 211: bipush 3
      // 212: swap
      // 213: aastore
      // 214: dup_x1
      // 215: swap
      // 216: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 219: bipush 2
      // 21a: swap
      // 21b: aastore
      // 21c: dup_x1
      // 21d: swap
      // 21e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 221: bipush 1
      // 222: swap
      // 223: aastore
      // 224: dup_x1
      // 225: swap
      // 226: bipush 0
      // 227: swap
      // 228: aastore
      // 229: invokestatic a/b.j ([Ljava/lang/Object;)V
      // 22c: return
      // try (45 -> 49): 50 a/Pl
      // try (48 -> 107): 107 a/Pl
   }

   private static int M(Object[] var0) {
      long var1 = (Long)var0[0];
      double var5 = (Double)var0[2];
      double var3 = (Double)var0[1];
      var1 = ab ^ var1;
      long var9 = var1 ^ 99429179217558L;
      Object[] var10003 = new Object[]{null, var3};
      var10003[0] = var9;
      int var10000 = w(var10003);
      Object[] var10004 = new Object[]{null, Math.clamp(var5, 0.0, (Double)var0[3])};
      var10004[0] = var9;
      return var10000 | w(var10004) << a<"g">(841, 2404153515974895582L ^ var1);
   }

   private static int w(Object[] var0) {
      double var3 = (Double)var0[1];
      long var1 = (Long)var0[0];
      var1 = ab ^ var1;
      return (int)Math.min(Math.round(var3 * 8.0), eb);
   }

   private void q(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 4
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast [B
      // 01c: astore 5
      // 01e: pop
      // 01f: getstatic a/b.ab J
      // 022: lload 2
      // 023: lxor
      // 024: lstore 2
      // 025: lload 2
      // 026: dup2
      // 027: ldc2_w 38440994156977
      // 02a: lxor
      // 02b: lstore 6
      // 02d: dup2
      // 02e: ldc2_w 57034860871532
      // 031: lxor
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w 10409504693014
      // 038: lxor
      // 039: lstore 10
      // 03b: pop2
      // 03c: ldc2_w -7099709537928901070
      // 03f: lload 2
      // 040: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: astore 12
      // 047: getstatic a/g1.Y [I
      // 04a: aload 0
      // 04b: getfield a/b.L La/r5;
      // 04e: invokevirtual a/r5.ordinal ()I
      // 051: iaload
      // 052: tableswitch 529 1 7 42 42 349 349 157 260 442
      // 07c: aload 5
      // 07e: iload 4
      // 080: aload 0
      // 081: getfield a/b.B La/gD;
      // 084: invokevirtual a/gD.Ta ()D
      // 087: d2f
      // 088: aload 0
      // 089: getfield a/b.C F
      // 08c: aload 0
      // 08d: getfield a/b.B La/gD;
      // 090: invokevirtual a/gD.TN ()D
      // 093: d2f
      // 094: aload 0
      // 095: getfield a/b.B La/gD;
      // 098: invokevirtual a/gD.TS ()D
      // 09b: d2f
      // 09c: lload 8
      // 09e: bipush 7
      // 0a0: anewarray 4
      // 0a3: dup_x2
      // 0a4: dup_x2
      // 0a5: pop
      // 0a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a9: bipush 6
      // 0ab: swap
      // 0ac: aastore
      // 0ad: dup_x1
      // 0ae: swap
      // 0af: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b2: bipush 5
      // 0b3: swap
      // 0b4: aastore
      // 0b5: dup_x1
      // 0b6: swap
      // 0b7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ba: bipush 4
      // 0bb: swap
      // 0bc: aastore
      // 0bd: dup_x1
      // 0be: swap
      // 0bf: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c2: bipush 3
      // 0c3: swap
      // 0c4: aastore
      // 0c5: dup_x1
      // 0c6: swap
      // 0c7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ca: bipush 2
      // 0cb: swap
      // 0cc: aastore
      // 0cd: dup_x1
      // 0ce: swap
      // 0cf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d2: bipush 1
      // 0d3: swap
      // 0d4: aastore
      // 0d5: dup_x1
      // 0d6: swap
      // 0d7: bipush 0
      // 0d8: swap
      // 0d9: aastore
      // 0da: invokestatic a/b.m ([Ljava/lang/Object;)V
      // 0dd: aload 12
      // 0df: ifnull 29e
      // 0e2: goto 0ef
      // 0e5: ldc2_w -7099811288666509587
      // 0e8: lload 2
      // 0e9: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: aload 5
      // 0f1: iload 4
      // 0f3: aload 0
      // 0f4: getfield a/b.z F
      // 0f7: aload 0
      // 0f8: getfield a/b.H F
      // 0fb: aload 0
      // 0fc: getfield a/b.e F
      // 0ff: aload 0
      // 100: getfield a/b.w F
      // 103: lload 8
      // 105: bipush 7
      // 107: anewarray 4
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 110: bipush 6
      // 112: swap
      // 113: aastore
      // 114: dup_x1
      // 115: swap
      // 116: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 119: bipush 5
      // 11a: swap
      // 11b: aastore
      // 11c: dup_x1
      // 11d: swap
      // 11e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 121: bipush 4
      // 122: swap
      // 123: aastore
      // 124: dup_x1
      // 125: swap
      // 126: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 129: bipush 3
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x1
      // 12d: swap
      // 12e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 131: bipush 2
      // 132: swap
      // 133: aastore
      // 134: dup_x1
      // 135: swap
      // 136: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 139: bipush 1
      // 13a: swap
      // 13b: aastore
      // 13c: dup_x1
      // 13d: swap
      // 13e: bipush 0
      // 13f: swap
      // 140: aastore
      // 141: invokestatic a/b.m ([Ljava/lang/Object;)V
      // 144: aload 12
      // 146: ifnull 29e
      // 149: goto 156
      // 14c: ldc2_w -7099811288666509587
      // 14f: lload 2
      // 150: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: aload 5
      // 158: iload 4
      // 15a: aload 0
      // 15b: getfield a/b.S D
      // 15e: d2f
      // 15f: aload 0
      // 160: getfield a/b.E D
      // 163: d2f
      // 164: fconst_0
      // 165: lload 10
      // 167: bipush 6
      // 169: anewarray 4
      // 16c: dup_x2
      // 16d: dup_x2
      // 16e: pop
      // 16f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 172: bipush 5
      // 173: swap
      // 174: aastore
      // 175: dup_x1
      // 176: swap
      // 177: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17a: bipush 4
      // 17b: swap
      // 17c: aastore
      // 17d: dup_x1
      // 17e: swap
      // 17f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 182: bipush 3
      // 183: swap
      // 184: aastore
      // 185: dup_x1
      // 186: swap
      // 187: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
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
      // 197: bipush 0
      // 198: swap
      // 199: aastore
      // 19a: invokestatic a/b.n ([Ljava/lang/Object;)V
      // 19d: aload 12
      // 19f: ifnull 29e
      // 1a2: goto 1af
      // 1a5: ldc2_w -7099811288666509587
      // 1a8: lload 2
      // 1a9: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: athrow
      // 1af: aload 5
      // 1b1: iload 4
      // 1b3: aload 0
      // 1b4: getfield a/b.S D
      // 1b7: d2f
      // 1b8: aload 0
      // 1b9: getfield a/b.E D
      // 1bc: d2f
      // 1bd: aload 0
      // 1be: getfield a/b.K I
      // 1c1: i2f
      // 1c2: lload 10
      // 1c4: bipush 6
      // 1c6: anewarray 4
      // 1c9: dup_x2
      // 1ca: dup_x2
      // 1cb: pop
      // 1cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cf: bipush 5
      // 1d0: swap
      // 1d1: aastore
      // 1d2: dup_x1
      // 1d3: swap
      // 1d4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1d7: bipush 4
      // 1d8: swap
      // 1d9: aastore
      // 1da: dup_x1
      // 1db: swap
      // 1dc: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1df: bipush 3
      // 1e0: swap
      // 1e1: aastore
      // 1e2: dup_x1
      // 1e3: swap
      // 1e4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1e7: bipush 2
      // 1e8: swap
      // 1e9: aastore
      // 1ea: dup_x1
      // 1eb: swap
      // 1ec: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ef: bipush 1
      // 1f0: swap
      // 1f1: aastore
      // 1f2: dup_x1
      // 1f3: swap
      // 1f4: bipush 0
      // 1f5: swap
      // 1f6: aastore
      // 1f7: invokestatic a/b.n ([Ljava/lang/Object;)V
      // 1fa: aload 12
      // 1fc: ifnull 29e
      // 1ff: goto 20c
      // 202: ldc2_w -7099811288666509587
      // 205: lload 2
      // 206: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: athrow
      // 20c: aload 5
      // 20e: iload 4
      // 210: aload 0
      // 211: getfield a/b.T F
      // 214: aload 0
      // 215: getfield a/b.q F
      // 218: fconst_0
      // 219: lload 10
      // 21b: bipush 6
      // 21d: anewarray 4
      // 220: dup_x2
      // 221: dup_x2
      // 222: pop
      // 223: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 226: bipush 5
      // 227: swap
      // 228: aastore
      // 229: dup_x1
      // 22a: swap
      // 22b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 22e: bipush 4
      // 22f: swap
      // 230: aastore
      // 231: dup_x1
      // 232: swap
      // 233: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 236: bipush 3
      // 237: swap
      // 238: aastore
      // 239: dup_x1
      // 23a: swap
      // 23b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 23e: bipush 2
      // 23f: swap
      // 240: aastore
      // 241: dup_x1
      // 242: swap
      // 243: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 246: bipush 1
      // 247: swap
      // 248: aastore
      // 249: dup_x1
      // 24a: swap
      // 24b: bipush 0
      // 24c: swap
      // 24d: aastore
      // 24e: invokestatic a/b.n ([Ljava/lang/Object;)V
      // 251: aload 12
      // 253: ifnull 29e
      // 256: goto 263
      // 259: ldc2_w -7099811288666509587
      // 25c: lload 2
      // 25d: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: athrow
      // 263: aload 0
      // 264: lload 6
      // 266: aload 5
      // 268: iload 4
      // 26a: ldc 1.5
      // 26c: bipush 4
      // 26d: anewarray 4
      // 270: dup_x1
      // 271: swap
      // 272: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 275: bipush 3
      // 276: swap
      // 277: aastore
      // 278: dup_x1
      // 279: swap
      // 27a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27d: bipush 2
      // 27e: swap
      // 27f: aastore
      // 280: dup_x1
      // 281: swap
      // 282: bipush 1
      // 283: swap
      // 284: aastore
      // 285: dup_x2
      // 286: dup_x2
      // 287: pop
      // 288: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28b: bipush 0
      // 28c: swap
      // 28d: aastore
      // 28e: invokevirtual a/b.z ([Ljava/lang/Object;)V
      // 291: goto 29e
      // 294: ldc2_w -7099811288666509587
      // 297: lload 2
      // 298: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: athrow
      // 29e: return
      // try (41 -> 111): 112 a/Pl
      // try (47 -> 174): 175 a/Pl
      // try (116 -> 230): 231 a/Pl
      // try (179 -> 288): 289 a/Pl
      // try (235 -> 342): 343 a/Pl
      // try (293 -> 379): 380 a/Pl
   }

   private static void n(Object[] var0) {
      float var5 = (Float)var0[3];
      byte[] var6 = (byte[])var0[0];
      int var2 = (Integer)var0[1];
      long var3 = (Long)var0[5];
      float var1 = (Float)var0[2];
      float var7 = (Float)var0[4];
      var3 = ab ^ var3;
      long var8 = var3 ^ 15484341449714L;
      Object[] var10008 = new Object[]{null, null, null, null, null, null, var8};
      var10008[5] = 1.5F;
      var10008[4] = var7;
      var10008[3] = var5;
      var10008[2] = var1;
      var10008[1] = var2;
      var10008[0] = var6;
      m(var10008);
   }

   private void z(Object[] param1) {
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
      // 004: checkcast [B
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 3
      // 014: aaload
      // 015: checkcast java/lang/Float
      // 018: invokevirtual java/lang/Float.floatValue ()F
      // 01b: fstore 5
      // 01d: dup
      // 01e: bipush 2
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 6
      // 028: pop
      // 029: getstatic a/b.ab J
      // 02c: lload 3
      // 02d: lxor
      // 02e: lstore 3
      // 02f: lload 3
      // 030: dup2
      // 031: ldc2_w 41320298223957
      // 034: lxor
      // 035: lstore 7
      // 037: pop2
      // 038: ldc2_w 4269928673100310539
      // 03b: lload 3
      // 03c: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: astore 9
      // 043: aload 0
      // 044: getfield a/b.V F
      // 047: aload 9
      // 049: ifnonnull 070
      // 04c: invokestatic java/lang/Float.isFinite (F)Z
      // 04f: ifeq 08c
      // 052: goto 05f
      // 055: ldc2_w 4269818664780613844
      // 058: lload 3
      // 059: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: aload 0
      // 060: getfield a/b.O F
      // 063: goto 070
      // 066: ldc2_w 4269818664780613844
      // 069: lload 3
      // 06a: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: athrow
      // 070: invokestatic java/lang/Float.isFinite (F)Z
      // 073: aload 9
      // 075: ifnonnull 089
      // 078: ifeq 08c
      // 07b: goto 088
      // 07e: ldc2_w 4269818664780613844
      // 081: lload 3
      // 082: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: bipush 1
      // 089: goto 08d
      // 08c: bipush 0
      // 08d: istore 10
      // 08f: aload 2
      // 090: iload 6
      // 092: iload 10
      // 094: ifeq 0a5
      // 097: fconst_1
      // 098: goto 0a6
      // 09b: ldc2_w 4269818664780613844
      // 09e: lload 3
      // 09f: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: fconst_0
      // 0a6: iload 10
      // 0a8: ifeq 0bc
      // 0ab: aload 0
      // 0ac: getfield a/b.V F
      // 0af: goto 0bd
      // 0b2: ldc2_w 4269818664780613844
      // 0b5: lload 3
      // 0b6: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: fconst_0
      // 0bd: iload 10
      // 0bf: ifeq 0d3
      // 0c2: aload 0
      // 0c3: getfield a/b.O F
      // 0c6: goto 0d4
      // 0c9: ldc2_w 4269818664780613844
      // 0cc: lload 3
      // 0cd: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: fconst_0
      // 0d4: fload 5
      // 0d6: lload 7
      // 0d8: bipush 7
      // 0da: anewarray 4
      // 0dd: dup_x2
      // 0de: dup_x2
      // 0df: pop
      // 0e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e3: bipush 6
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ec: bipush 5
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f4: bipush 4
      // 0f5: swap
      // 0f6: aastore
      // 0f7: dup_x1
      // 0f8: swap
      // 0f9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0fc: bipush 3
      // 0fd: swap
      // 0fe: aastore
      // 0ff: dup_x1
      // 100: swap
      // 101: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 104: bipush 2
      // 105: swap
      // 106: aastore
      // 107: dup_x1
      // 108: swap
      // 109: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10c: bipush 1
      // 10d: swap
      // 10e: aastore
      // 10f: dup_x1
      // 110: swap
      // 111: bipush 0
      // 112: swap
      // 113: aastore
      // 114: invokestatic a/b.m ([Ljava/lang/Object;)V
      // 117: return
      // try (39 -> 45): 46 a/Pl
      // try (43 -> 52): 53 a/Pl
      // try (57 -> 61): 62 a/Pl
      // try (70 -> 76): 76 a/Pl
      // try (81 -> 86): 86 a/Pl
      // try (91 -> 96): 96 a/Pl
   }

   private void e(Object[] param1) {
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
      // 004: checkcast [B
      // 007: astore 6
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 4
      // 01e: dup
      // 01f: bipush 3
      // 020: aaload
      // 021: checkcast a/tQ
      // 024: astore 3
      // 025: pop
      // 026: getstatic a/b.ab J
      // 029: lload 4
      // 02b: lxor
      // 02c: lstore 4
      // 02e: lload 4
      // 030: dup2
      // 031: ldc2_w 135786380326104
      // 034: lxor
      // 035: lstore 7
      // 037: dup2
      // 038: ldc2_w 83551878614443
      // 03b: lxor
      // 03c: lstore 9
      // 03e: pop2
      // 03f: ldc2_w -502166515066869171
      // 042: lload 4
      // 044: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: astore 11
      // 04b: getstatic a/g1.Y [I
      // 04e: aload 0
      // 04f: getfield a/b.L La/r5;
      // 052: invokevirtual a/r5.ordinal ()I
      // 055: iaload
      // 056: tableswitch 555 1 9 50 50 555 555 555 243 555 340 340
      // 088: aload 6
      // 08a: iload 2
      // 08b: aload 0
      // 08c: getfield a/b.B La/gD;
      // 08f: invokevirtual a/gD.Nw ()La/od;
      // 092: bipush 3
      // 093: anewarray 4
      // 096: dup_x1
      // 097: swap
      // 098: bipush 2
      // 099: swap
      // 09a: aastore
      // 09b: dup_x1
      // 09c: swap
      // 09d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a0: bipush 1
      // 0a1: swap
      // 0a2: aastore
      // 0a3: dup_x1
      // 0a4: swap
      // 0a5: bipush 0
      // 0a6: swap
      // 0a7: aastore
      // 0a8: invokestatic a/b.p ([Ljava/lang/Object;)V
      // 0ab: aload 11
      // 0ad: aload 6
      // 0af: iload 2
      // 0b0: bipush 4
      // 0b1: iadd
      // 0b2: aload 3
      // 0b3: bipush 3
      // 0b4: anewarray 4
      // 0b7: dup_x1
      // 0b8: swap
      // 0b9: bipush 2
      // 0ba: swap
      // 0bb: aastore
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c1: bipush 1
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: bipush 0
      // 0c7: swap
      // 0c8: aastore
      // 0c9: invokestatic a/b.o ([Ljava/lang/Object;)V
      // 0cc: aload 6
      // 0ce: iload 2
      // 0cf: sipush 29648
      // 0d2: ldc2_w 4975804629250809669
      // 0d5: lload 4
      // 0d7: lxor
      // 0d8: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: iadd
      // 0de: lload 9
      // 0e0: bipush 1
      // 0e1: bipush 4
      // 0e2: anewarray 4
      // 0e5: dup_x1
      // 0e6: swap
      // 0e7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ea: bipush 3
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x2
      // 0ee: dup_x2
      // 0ef: pop
      // 0f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f3: bipush 2
      // 0f4: swap
      // 0f5: aastore
      // 0f6: dup_x1
      // 0f7: swap
      // 0f8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fb: bipush 1
      // 0fc: swap
      // 0fd: aastore
      // 0fe: dup_x1
      // 0ff: swap
      // 100: bipush 0
      // 101: swap
      // 102: aastore
      // 103: invokestatic a/b.w ([Ljava/lang/Object;)V
      // 106: aload 0
      // 107: aload 6
      // 109: iload 2
      // 10a: sipush 3446
      // 10d: ldc2_w 7972337560118026745
      // 110: lload 4
      // 112: lxor
      // 113: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: iadd
      // 119: lload 7
      // 11b: bipush 3
      // 11c: anewarray 4
      // 11f: dup_x2
      // 120: dup_x2
      // 121: pop
      // 122: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 125: bipush 2
      // 126: swap
      // 127: aastore
      // 128: dup_x1
      // 129: swap
      // 12a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12d: bipush 1
      // 12e: swap
      // 12f: aastore
      // 130: dup_x1
      // 131: swap
      // 132: bipush 0
      // 133: swap
      // 134: aastore
      // 135: invokevirtual a/b.B ([Ljava/lang/Object;)V
      // 138: ifnull 2ba
      // 13b: goto 149
      // 13e: ldc2_w -502337441086764398
      // 141: lload 4
      // 143: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: aload 0
      // 14a: aload 6
      // 14c: iload 2
      // 14d: bipush 0
      // 14e: bipush 3
      // 14f: anewarray 4
      // 152: dup_x1
      // 153: swap
      // 154: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 157: bipush 2
      // 158: swap
      // 159: aastore
      // 15a: dup_x1
      // 15b: swap
      // 15c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15f: bipush 1
      // 160: swap
      // 161: aastore
      // 162: dup_x1
      // 163: swap
      // 164: bipush 0
      // 165: swap
      // 166: aastore
      // 167: invokevirtual a/b.d ([Ljava/lang/Object;)V
      // 16a: aload 11
      // 16c: aload 6
      // 16e: iload 2
      // 16f: bipush 4
      // 170: iadd
      // 171: lload 9
      // 173: bipush 3
      // 174: bipush 4
      // 175: anewarray 4
      // 178: dup_x1
      // 179: swap
      // 17a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17d: bipush 3
      // 17e: swap
      // 17f: aastore
      // 180: dup_x2
      // 181: dup_x2
      // 182: pop
      // 183: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 186: bipush 2
      // 187: swap
      // 188: aastore
      // 189: dup_x1
      // 18a: swap
      // 18b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18e: bipush 1
      // 18f: swap
      // 190: aastore
      // 191: dup_x1
      // 192: swap
      // 193: bipush 0
      // 194: swap
      // 195: aastore
      // 196: invokestatic a/b.w ([Ljava/lang/Object;)V
      // 199: ifnull 2ba
      // 19c: goto 1aa
      // 19f: ldc2_w -502337441086764398
      // 1a2: lload 4
      // 1a4: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: aload 6
      // 1ac: iload 2
      // 1ad: aload 0
      // 1ae: getfield a/b._H La/CNw;
      // 1b1: bipush 0
      // 1b2: bipush 4
      // 1b3: anewarray 4
      // 1b6: dup_x1
      // 1b7: swap
      // 1b8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1bb: bipush 3
      // 1bc: swap
      // 1bd: aastore
      // 1be: dup_x1
      // 1bf: swap
      // 1c0: bipush 2
      // 1c1: swap
      // 1c2: aastore
      // 1c3: dup_x1
      // 1c4: swap
      // 1c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c8: bipush 1
      // 1c9: swap
      // 1ca: aastore
      // 1cb: dup_x1
      // 1cc: swap
      // 1cd: bipush 0
      // 1ce: swap
      // 1cf: aastore
      // 1d0: invokestatic a/b.b ([Ljava/lang/Object;)V
      // 1d3: aload 11
      // 1d5: aload 6
      // 1d7: iload 2
      // 1d8: bipush 4
      // 1d9: iadd
      // 1da: aload 0
      // 1db: getfield a/b._H La/CNw;
      // 1de: bipush 3
      // 1df: bipush 4
      // 1e0: anewarray 4
      // 1e3: dup_x1
      // 1e4: swap
      // 1e5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e8: bipush 3
      // 1e9: swap
      // 1ea: aastore
      // 1eb: dup_x1
      // 1ec: swap
      // 1ed: bipush 2
      // 1ee: swap
      // 1ef: aastore
      // 1f0: dup_x1
      // 1f1: swap
      // 1f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f5: bipush 1
      // 1f6: swap
      // 1f7: aastore
      // 1f8: dup_x1
      // 1f9: swap
      // 1fa: bipush 0
      // 1fb: swap
      // 1fc: aastore
      // 1fd: invokestatic a/b.b ([Ljava/lang/Object;)V
      // 200: aload 6
      // 202: iload 2
      // 203: sipush 29648
      // 206: ldc2_w 4975804629250809669
      // 209: lload 4
      // 20b: lxor
      // 20c: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: iadd
      // 212: aload 0
      // 213: getfield a/b._H La/CNw;
      // 216: bipush 1
      // 217: bipush 4
      // 218: anewarray 4
      // 21b: dup_x1
      // 21c: swap
      // 21d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 220: bipush 3
      // 221: swap
      // 222: aastore
      // 223: dup_x1
      // 224: swap
      // 225: bipush 2
      // 226: swap
      // 227: aastore
      // 228: dup_x1
      // 229: swap
      // 22a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 22d: bipush 1
      // 22e: swap
      // 22f: aastore
      // 230: dup_x1
      // 231: swap
      // 232: bipush 0
      // 233: swap
      // 234: aastore
      // 235: invokestatic a/b.b ([Ljava/lang/Object;)V
      // 238: aload 6
      // 23a: iload 2
      // 23b: sipush 3446
      // 23e: ldc2_w 7972337560118026745
      // 241: lload 4
      // 243: lxor
      // 244: invokedynamic g (IJ)I bsm=a/b.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: iadd
      // 24a: aload 0
      // 24b: getfield a/b._H La/CNw;
      // 24e: bipush 2
      // 24f: bipush 4
      // 250: anewarray 4
      // 253: dup_x1
      // 254: swap
      // 255: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 258: bipush 3
      // 259: swap
      // 25a: aastore
      // 25b: dup_x1
      // 25c: swap
      // 25d: bipush 2
      // 25e: swap
      // 25f: aastore
      // 260: dup_x1
      // 261: swap
      // 262: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 265: bipush 1
      // 266: swap
      // 267: aastore
      // 268: dup_x1
      // 269: swap
      // 26a: bipush 0
      // 26b: swap
      // 26c: aastore
      // 26d: invokestatic a/b.b ([Ljava/lang/Object;)V
      // 270: ifnull 2ba
      // 273: goto 281
      // 276: ldc2_w -502337441086764398
      // 279: lload 4
      // 27b: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: athrow
      // 281: aload 6
      // 283: iload 2
      // 284: lload 9
      // 286: bipush 4
      // 287: bipush 4
      // 288: anewarray 4
      // 28b: dup_x1
      // 28c: swap
      // 28d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 290: bipush 3
      // 291: swap
      // 292: aastore
      // 293: dup_x2
      // 294: dup_x2
      // 295: pop
      // 296: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 299: bipush 2
      // 29a: swap
      // 29b: aastore
      // 29c: dup_x1
      // 29d: swap
      // 29e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2a1: bipush 1
      // 2a2: swap
      // 2a3: aastore
      // 2a4: dup_x1
      // 2a5: swap
      // 2a6: bipush 0
      // 2a7: swap
      // 2a8: aastore
      // 2a9: invokestatic a/b.w ([Ljava/lang/Object;)V
      // 2ac: goto 2ba
      // 2af: ldc2_w -502337441086764398
      // 2b2: lload 4
      // 2b4: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: athrow
      // 2ba: return
      // try (42 -> 166): 167 a/Pl
      // try (48 -> 230): 231 a/Pl
      // try (171 -> 371): 372 a/Pl
      // try (235 -> 407): 408 a/Pl
   }

   private void B(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast [B
      // 011: astore 5
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 4
      // 01e: pop
      // 01f: getstatic a/b.ab J
      // 022: lload 2
      // 023: lxor
      // 024: lstore 2
      // 025: ldc2_w -7325177405654333155
      // 028: lload 2
      // 029: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: aload 0
      // 02f: getfield a/b._H La/CNw;
      // 032: astore 7
      // 034: astore 6
      // 036: aload 7
      // 038: aload 6
      // 03a: ifnonnull 05f
      // 03d: invokevirtual a/CNw.e ()Z
      // 040: ifeq 066
      // 043: goto 050
      // 046: ldc2_w -7325358778642896446
      // 049: lload 2
      // 04a: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: aload 7
      // 052: goto 05f
      // 055: ldc2_w -7325358778642896446
      // 058: lload 2
      // 059: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: invokevirtual a/CNw.I ()D
      // 062: d2f
      // 063: goto 067
      // 066: fconst_0
      // 067: fstore 8
      // 069: ldc2_w -2272231926957883063
      // 06c: lload 2
      // 06d: lcmp
      // 06e: ifge 0cc
      // 071: aload 6
      // 073: ifnonnull 0cc
      // 076: aload 0
      // 077: getfield a/b.L La/r5;
      // 07a: getstatic a/r5.S La/r5;
      // 07d: if_acmpne 0d7
      // 080: goto 08d
      // 083: ldc2_w -7325358778642896446
      // 086: lload 2
      // 087: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: aload 0
      // 08e: aload 5
      // 090: iload 4
      // 092: fload 8
      // 094: bipush 1
      // 095: anewarray 4
      // 098: dup_x1
      // 099: swap
      // 09a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 09d: bipush 0
      // 09e: swap
      // 09f: aastore
      // 0a0: invokestatic a/b.H ([Ljava/lang/Object;)B
      // 0a3: bipush 3
      // 0a4: anewarray 4
      // 0a7: dup_x1
      // 0a8: swap
      // 0a9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ac: bipush 2
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x1
      // 0b0: swap
      // 0b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b4: bipush 1
      // 0b5: swap
      // 0b6: aastore
      // 0b7: dup_x1
      // 0b8: swap
      // 0b9: bipush 0
      // 0ba: swap
      // 0bb: aastore
      // 0bc: invokevirtual a/b.d ([Ljava/lang/Object;)V
      // 0bf: goto 0cc
      // 0c2: ldc2_w -7325358778642896446
      // 0c5: lload 2
      // 0c6: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: aload 6
      // 0ce: lconst_1
      // 0cf: lload 2
      // 0d0: lcmp
      // 0d1: ifge 12d
      // 0d4: ifnull 13d
      // 0d7: aload 5
      // 0d9: iload 4
      // 0db: aload 7
      // 0dd: bipush 0
      // 0de: invokevirtual a/CNw.T (I)D
      // 0e1: aload 7
      // 0e3: bipush 0
      // 0e4: invokevirtual a/CNw.K (I)D
      // 0e7: aload 7
      // 0e9: bipush 0
      // 0ea: invokevirtual a/CNw.m (I)D
      // 0ed: aload 7
      // 0ef: bipush 0
      // 0f0: invokevirtual a/CNw.F (I)D
      // 0f3: fload 8
      // 0f5: f2d
      // 0f6: dmul
      // 0f7: bipush 6
      // 0f9: anewarray 4
      // 0fc: dup_x2
      // 0fd: dup_x2
      // 0fe: pop
      // 0ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 102: bipush 5
      // 103: swap
      // 104: aastore
      // 105: dup_x2
      // 106: dup_x2
      // 107: pop
      // 108: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 10b: bipush 4
      // 10c: swap
      // 10d: aastore
      // 10e: dup_x2
      // 10f: dup_x2
      // 110: pop
      // 111: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 114: bipush 3
      // 115: swap
      // 116: aastore
      // 117: dup_x2
      // 118: dup_x2
      // 119: pop
      // 11a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 11d: bipush 2
      // 11e: swap
      // 11f: aastore
      // 120: dup_x1
      // 121: swap
      // 122: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 125: bipush 1
      // 126: swap
      // 127: aastore
      // 128: dup_x1
      // 129: swap
      // 12a: bipush 0
      // 12b: swap
      // 12c: aastore
      // 12d: invokestatic a/b.R ([Ljava/lang/Object;)V
      // 130: goto 13d
      // 133: ldc2_w -7325358778642896446
      // 136: lload 2
      // 137: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: return
      // try (30 -> 35): 36 a/Pl
      // try (33 -> 41): 42 a/Pl
      // try (55 -> 61): 62 a/Pl
      // try (57 -> 99): 100 a/Pl
      // try (104 -> 169): 170 a/Pl
   }

   private void d(Object[] var1) {
      int var4 = (Integer)var1[1];
      int var3 = (Integer)var1[2];
      byte[] var2 = (byte[])var1[0];
      var2[var4] = (byte)this.Y;
      var2[var4 + 1] = (byte)this.I;
      var2[var4 + 2] = (byte)this.K;
      var2[var4 + 3] = (byte)var3;
   }

   private void H(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 5
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast [B
      // 01c: astore 4
      // 01e: pop
      // 01f: getstatic a/b.ab J
      // 022: lload 2
      // 023: lxor
      // 024: lstore 2
      // 025: lload 2
      // 026: dup2
      // 027: ldc2_w 30493962920446
      // 02a: lxor
      // 02b: lstore 6
      // 02d: dup2
      // 02e: ldc2_w 30942211168260
      // 031: lxor
      // 032: lstore 8
      // 034: pop2
      // 035: ldc2_w -427582266276452006
      // 038: lload 2
      // 039: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: astore 10
      // 040: getstatic a/g1.Y [I
      // 043: aload 0
      // 044: getfield a/b.L La/r5;
      // 047: invokevirtual a/r5.ordinal ()I
      // 04a: iaload
      // 04b: lookupswitch 199 3 1 33 2 33 6 145
      // 06c: aload 4
      // 06e: iload 5
      // 070: aload 0
      // 071: getfield a/b.B La/gD;
      // 074: invokevirtual a/gD.Tb ()D
      // 077: d2f
      // 078: aload 0
      // 079: getfield a/b.B La/gD;
      // 07c: invokevirtual a/gD.TH ()D
      // 07f: d2f
      // 080: aload 0
      // 081: getfield a/b.B La/gD;
      // 084: invokevirtual a/gD.Tw ()D
      // 087: d2f
      // 088: fconst_0
      // 089: lload 8
      // 08b: bipush 7
      // 08d: anewarray 4
      // 090: dup_x2
      // 091: dup_x2
      // 092: pop
      // 093: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 096: bipush 6
      // 098: swap
      // 099: aastore
      // 09a: dup_x1
      // 09b: swap
      // 09c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 09f: bipush 5
      // 0a0: swap
      // 0a1: aastore
      // 0a2: dup_x1
      // 0a3: swap
      // 0a4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0a7: bipush 4
      // 0a8: swap
      // 0a9: aastore
      // 0aa: dup_x1
      // 0ab: swap
      // 0ac: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0af: bipush 3
      // 0b0: swap
      // 0b1: aastore
      // 0b2: dup_x1
      // 0b3: swap
      // 0b4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0b7: bipush 2
      // 0b8: swap
      // 0b9: aastore
      // 0ba: dup_x1
      // 0bb: swap
      // 0bc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bf: bipush 1
      // 0c0: swap
      // 0c1: aastore
      // 0c2: dup_x1
      // 0c3: swap
      // 0c4: bipush 0
      // 0c5: swap
      // 0c6: aastore
      // 0c7: invokestatic a/b.m ([Ljava/lang/Object;)V
      // 0ca: aload 10
      // 0cc: ifnull 168
      // 0cf: goto 0dc
      // 0d2: ldc2_w -427761953995814523
      // 0d5: lload 2
      // 0d6: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 0
      // 0dd: aload 4
      // 0df: iload 5
      // 0e1: lload 6
      // 0e3: bipush 3
      // 0e4: anewarray 4
      // 0e7: dup_x2
      // 0e8: dup_x2
      // 0e9: pop
      // 0ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ed: bipush 2
      // 0ee: swap
      // 0ef: aastore
      // 0f0: dup_x1
      // 0f1: swap
      // 0f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f5: bipush 1
      // 0f6: swap
      // 0f7: aastore
      // 0f8: dup_x1
      // 0f9: swap
      // 0fa: bipush 0
      // 0fb: swap
      // 0fc: aastore
      // 0fd: invokevirtual a/b.J ([Ljava/lang/Object;)V
      // 100: aload 10
      // 102: ifnull 168
      // 105: goto 112
      // 108: ldc2_w -427761953995814523
      // 10b: lload 2
      // 10c: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: aload 4
      // 114: iload 5
      // 116: fconst_0
      // 117: fconst_0
      // 118: fconst_0
      // 119: fconst_0
      // 11a: lload 8
      // 11c: bipush 7
      // 11e: anewarray 4
      // 121: dup_x2
      // 122: dup_x2
      // 123: pop
      // 124: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 127: bipush 6
      // 129: swap
      // 12a: aastore
      // 12b: dup_x1
      // 12c: swap
      // 12d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 130: bipush 5
      // 131: swap
      // 132: aastore
      // 133: dup_x1
      // 134: swap
      // 135: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 138: bipush 4
      // 139: swap
      // 13a: aastore
      // 13b: dup_x1
      // 13c: swap
      // 13d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 140: bipush 3
      // 141: swap
      // 142: aastore
      // 143: dup_x1
      // 144: swap
      // 145: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 148: bipush 2
      // 149: swap
      // 14a: aastore
      // 14b: dup_x1
      // 14c: swap
      // 14d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 150: bipush 1
      // 151: swap
      // 152: aastore
      // 153: dup_x1
      // 154: swap
      // 155: bipush 0
      // 156: swap
      // 157: aastore
      // 158: invokestatic a/b.m ([Ljava/lang/Object;)V
      // 15b: goto 168
      // 15e: ldc2_w -427761953995814523
      // 161: lload 2
      // 162: invokedynamic ¢ (Ljava/lang/Object;JJ)La/Pl; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: athrow
      // 168: return
      // try (37 -> 106): 107 a/Pl
      // try (43 -> 138): 139 a/Pl
      // try (111 -> 195): 196 a/Pl
   }

   private void J(Object[] var1) {
      long var3 = (Long)var1[2];
      int var2 = (Integer)var1[1];
      byte[] var5 = (byte[])var1[0];
      var3 = ab ^ var3;
      long var6 = var3 ^ 56222408650354L;
      float var10002 = (float)this.m;
      float var10003 = (float)this.F;
      float var10004 = (float)this.p;
      float var10005 = (float)this._b;
      Object[] var10008 = new Object[]{null, null, null, null, null, null, var6};
      var10008[5] = var10005;
      var10008[4] = var10004;
      var10008[3] = var10003;
      var10008[2] = var10002;
      var10008[1] = var2;
      var10008[0] = var5;
      m(var10008);
   }

   private static void l(Object[] var0) {
      CNk var3 = (CNk)var0[3];
      long var1 = (Long)var0[1];
      int var5 = (Integer)var0[2];
      byte[] var4 = (byte[])var0[0];
      var1 = ab ^ var1;
      long var6 = var1 ^ 22696623143475L;
      float var10002 = (float)var3.p();
      float var10003 = (float)var3.q();
      float var10004 = (float)var3.P();
      float var10005 = (float)var3.D();
      Object[] var10008 = new Object[]{null, null, null, null, null, null, var6};
      var10008[5] = var10005;
      var10008[4] = var10004;
      var10008[3] = var10003;
      var10008[2] = var10002;
      var10008[1] = var5;
      var10008[0] = var4;
      m(var10008);
   }

   private static void w(Object[] param0) {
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
      // 00: aload 0
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 1
      // 15: dup
      // 16: bipush 2
      // 17: aaload
      // 18: checkcast java/lang/Long
      // 1b: invokevirtual java/lang/Long.longValue ()J
      // 1e: lstore 4
      // 20: pop
      // 21: getstatic a/b.ab J
      // 24: lload 4
      // 26: lxor
      // 27: lstore 4
      // 29: ldc2_w -2079381583386840978
      // 2c: lload 4
      // 2e: invokedynamic ¢ (JJ)[Ljava/lang/String; bsm=a/b.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: bipush 0
      // 34: istore 7
      // 36: astore 6
      // 38: iload 7
      // 3a: iload 2
      // 3b: if_icmpge 59
      // 3e: getstatic a/b.N Ljava/lang/invoke/VarHandle;
      // 41: aload 0
      // 42: bipush 0
      // 43: aaload
      // 44: checkcast [B
      // 47: iload 1
      // 48: iload 7
      // 4a: bipush 4
      // 4b: imul
      // 4c: iadd
      // 4d: bipush 0
      // 4e: invokevirtual java/lang/invoke/VarHandle.set ([BII)V
      // 51: aload 6
      // 53: iinc 7 1
      // 56: ifnull 38
      // 59: lload 4
      // 5b: lconst_1
      // 5c: lcmp
      // 5d: ifle 51
      // 60: return
   }

   private static void p(Object[] var0) {
      int var1 = (Integer)var0[1];
      byte[] var2 = (byte[])var0[0];
      od var3 = (od)var0[2];
      double var10002 = var3.iR();
      double var10003 = var3.iT();
      Object[] var10007 = new Object[]{null, null, null, null, null, var3.iW()};
      var10007[4] = var3.ii();
      var10007[3] = var10003;
      var10007[2] = var10002;
      var10007[1] = var1;
      var10007[0] = var2;
      R(var10007);
   }

   private static void b(Object[] var0) {
      int var2 = (Integer)var0[3];
      byte[] var1 = (byte[])var0[0];
      int var4 = (Integer)var0[1];
      CNw var3 = (CNw)var0[2];
      double var10002 = var3.T(var2);
      double var10003 = var3.K(var2);
      Object[] var10007 = new Object[]{null, null, null, null, null, var3.F(var2)};
      var10007[4] = var3.m(var2);
      var10007[3] = var10003;
      var10007[2] = var10002;
      var10007[1] = var4;
      var10007[0] = var1;
      R(var10007);
   }

   private static void R(Object[] var0) {
      int var10 = (Integer)var0[1];
      byte[] var1 = (byte[])var0[0];
      double var4 = (Double)var0[3];
      double var6 = (Double)var0[4];
      double var2 = (Double)var0[2];
      double var8 = (Double)var0[5];
      var1[var10] = H(new Object[]{(float)var2});
      var1[var10 + 1] = H(new Object[]{(float)var4});
      var1[var10 + 2] = H(new Object[]{(float)var6});
      var1[var10 + 3] = H(new Object[]{(float)var8});
   }

   private static void o(Object[] var0) {
      int var1 = (Integer)var0[1];
      byte[] var3 = (byte[])var0[0];
      AF var4 = ((tQ)var0[2]).el();
      var3[var1] = H(new Object[]{var4.Xg()});
      var3[var1 + 1] = H(new Object[]{var4.XL()});
      var3[var1 + 2] = H(new Object[]{var4.XJ()});
      var3[var1 + 3] = H(new Object[]{var4.Xe()});
   }

   private static void m(Object[] var0) {
      float var4 = (Float)var0[4];
      long var1 = (Long)var0[6];
      float var8 = (Float)var0[5];
      int var6 = (Integer)var0[1];
      byte[] var3 = (byte[])var0[0];
      float var7 = (Float)var0[3];
      float var5 = (Float)var0[2];
      var1 = ab ^ var1;
      Object[] var10004 = new Object[]{null, null, var5};
      var10004[1] = var6;
      var10004[0] = var3;
      K(var10004);
      int var10001 = var6 + 4;
      var10004 = new Object[]{null, null, var7};
      var10004[1] = var10001;
      var10004[0] = var3;
      K(var10004);
      var10001 = var6 + a<"g">(29648, 4975823849365885918L ^ var1);
      var10004 = new Object[]{null, null, var4};
      var10004[1] = var10001;
      var10004[0] = var3;
      K(var10004);
      var10001 = var6 + a<"g">(3446, 7972312911164288354L ^ var1);
      var10004 = new Object[]{null, null, var8};
      var10004[1] = var10001;
      var10004[0] = var3;
      K(var10004);
   }

   private static void K(Object[] var0) {
      D.set((byte[])((byte[])var0[0]), (int)(Integer)var0[1], (float)(Float)var0[2]);
   }

   private static void j(Object[] var0) {
      byte[] var8 = (byte[])var0[0];
      int var5 = (Integer)var0[1];
      long var3 = (Long)var0[5];
      var3 = ab ^ var3;
      N.set((byte[])var8, (int)var5, (int)(Integer)var0[2]);
      N.set((byte[])var8, (int)(var5 + 4), (int)(Integer)var0[3]);
      N.set((byte[])var8, (int)(var5 + a<"g">(29648, 4975796290073697451L ^ var3)), (int)(Integer)var0[4]);
      N.set((byte[])var8, (int)(var5 + a<"g">(3446, 7972322881372119575L ^ var3)), (int)(Integer)var0[6]);
   }

   private static byte H(Object[] var0) {
      return (byte)Math.round(Math.clamp((Float)var0[0], 0.0F, 1.0F) * 255.0F);
   }

   static {
      a();
      long var5 = ab ^ 46901143447898L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[27];
      int var10 = 0;
      String var11 = "\u0088A÷ãCPvíA4ñò\u0018\u0083q\u009eÝÑ/ç8Ã\u009c¾y\u0087ï-±Ø¨B*Äx^¶s!d£\u0086\u0019\u0005£Ã\u0019Us\u001bc1\rªí\u0017î\u0092Aàº\u0012³_7¨Î\u0098ù^\u0084l\u0018yÿì\"Q\u0084j\u000b3\u0088ÐèX]\u0013n\u001c{è\u0003»<uRÊÉ\u0012øÆvë¿åßãó\u009em\u008eÃ«ì\u0017\u0085>\u0013UíÕí\u009f\f\u0094ûðÅÍ¸blNÏDë!»¿*a§%i\u0011Ê²e=c¼\u001b°t\u009e\u0096\t~\u0082\u008cñ±órk£\u0087³\u008bWL<\u0005Ô½Sý¦XéªM¥ßßä§{\u0082Èu%ÊNz\u000fü\u0080@";
      int var12 = "\u0088A÷ãCPvíA4ñò\u0018\u0083q\u009eÝÑ/ç8Ã\u009c¾y\u0087ï-±Ø¨B*Äx^¶s!d£\u0086\u0019\u0005£Ã\u0019Us\u001bc1\rªí\u0017î\u0092Aàº\u0012³_7¨Î\u0098ù^\u0084l\u0018yÿì\"Q\u0084j\u000b3\u0088ÐèX]\u0013n\u001c{è\u0003»<uRÊÉ\u0012øÆvë¿åßãó\u009em\u008eÃ«ì\u0017\u0085>\u0013UíÕí\u009f\f\u0094ûðÅÍ¸blNÏDë!»¿*a§%i\u0011Ê²e=c¼\u001b°t\u009e\u0096\t~\u0082\u008cñ±órk£\u0087³\u008bWL<\u0005Ô½Sý¦XéªM¥ßßä§{\u0082Èu%ÊNz\u000fü\u0080@"
         .length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var19 = var13;
         var10001 = var10++;
         long var24 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var15 = var24;
            byte[] var17 = var7.doFinal(
               new byte[]{
                  (byte)(var15 >>> 56),
                  (byte)(var15 >>> 48),
                  (byte)(var15 >>> 40),
                  (byte)(var15 >>> 32),
                  (byte)(var15 >>> 24),
                  (byte)(var15 >>> 16),
                  (byte)(var15 >>> 8),
                  (byte)var15
               }
            );
            long var31 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var31;
                  if (var9 >= var12) {
                     bb = var13;
                     cb = new ConcurrentHashMap();
                     n = a<"g">(30610, var5 ^ 6220539395409370318L);
                     M = a<"g">(10330, var5 ^ 5454952996263887617L);
                     a = a<"g">(5557, var5 ^ 4766586265857310459L);
                     _q = a<"g">(32222, var5 ^ 1908638923577120387L);
                     j = a<"g">(23976, var5 ^ 3447943600625055481L);
                     b = a<"g">(17242, var5 ^ 2048509883206232087L);
                     J = a<"g">(19812, var5 ^ 5908842084790822449L);
                     __ = a<"g">(15047, var5 ^ 4270887661685903769L);
                     _X = a<"g">(22229, var5 ^ 5677491083995708803L);
                     v = a<"g">(27852, var5 ^ 4255144565494433683L);
                     A = a<"g">(8211, var5 ^ 9114680316251605848L);
                     i = a<"g">(25612, var5 ^ 2279922183144722245L);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -9076110461446864765L;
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
                     long var27 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var23 = -1;
                     eb = var27;
                     D = MethodHandles.byteArrayViewVarHandle(float[].class, ByteOrder.nativeOrder());
                     N = MethodHandles.byteArrayViewVarHandle(int[].class, ByteOrder.nativeOrder());
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "ÁØ\u001b.O½lñE(\u001a\u0097Ü\u0007\u0080¤";
                  var12 = "ÁØ\u001b.O½lñE(\u001a\u0097Ü\u0007\u0080¤".length();
                  var9 = 0;
            }

            byte var22 = var9;
            var9 += 8;
            var14 = var11.substring(var22, var9).getBytes("ISO-8859-1");
            var19 = var13;
            var10001 = var10++;
            var24 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var28 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5512;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = cb.get(var14);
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
      long var5 = bb[var3];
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
      Object[] var9 = (Object[])db.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            db.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/b", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = cb.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/b" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (gb[var4] != null) {
         return var4;
      }

      Object var5 = fb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 28;
         case 1 -> 36;
         case 2 -> 60;
         case 3 -> 58;
         case 4 -> 26;
         case 5 -> 1;
         case 6 -> 31;
         case 7 -> 37;
         case 8 -> 45;
         case 9 -> 43;
         case 10 -> 40;
         case 11 -> 59;
         case 12 -> 52;
         case 13 -> 35;
         case 14 -> 0;
         case 15 -> 4;
         case 16 -> 19;
         case 17 -> 16;
         case 18 -> 24;
         case 19 -> 32;
         case 20 -> 5;
         case 21 -> 41;
         case 22 -> 18;
         case 23 -> 22;
         case 24 -> 38;
         case 25 -> 2;
         case 26 -> 15;
         case 27 -> 9;
         case 28 -> 53;
         case 29 -> 46;
         case 30 -> 42;
         case 31 -> 8;
         case 32 -> 48;
         case 33 -> 61;
         case 34 -> 29;
         case 35 -> 25;
         case 36 -> 33;
         case 37 -> 62;
         case 38 -> 7;
         case 39 -> 3;
         case 40 -> 23;
         case 41 -> 30;
         case 42 -> 20;
         case 43 -> 57;
         case 44 -> 55;
         case 45 -> 10;
         case 46 -> 12;
         case 47 -> 54;
         case 48 -> 44;
         case 49 -> 11;
         case 50 -> 6;
         case 51 -> 51;
         case 52 -> 34;
         case 53 -> 47;
         case 54 -> 13;
         case 55 -> 50;
         case 56 -> 39;
         case 57 -> 49;
         case 58 -> 17;
         case 59 -> 63;
         case 60 -> 56;
         case 61 -> 27;
         case 62 -> 14;
         default -> 21;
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

      gb[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      fb[0] = "f}<";
      fb[1] = "W\u0002EZ";
      fb[2] = "1R\u007fD";
      fb[3] = "\tDiw\u0018\r|dbx\tB\u0001|q\u007f\u0000\u000bi";
      fb[4] = "cD,v";
      fb[5] = boolean.class;
      gb[5] = "java/lang/Boolean";
      fb[6] = void.class;
      gb[6] = "java/lang/Void";
      fb[7] = ":\u0000`C\u0007}1\u000fq\ffs:\u0004uV";
      fb[8] = "@:%v\u000fYY'*\u0004]dZc2kZ^\u001ag%\u0004H\\@4:>\bXW[";
      fb[9] = "Z5\t(t\u0001\u0012&X*MA`xX tHQ R!\"9\\t\u0004$-@_{\u0018vM";
      fb[10] = "&\u0001a|\u000f\u007fp\f,z~r\u001fI(8\u0002( H/&\u0013\u0010";
      fb[11] = "\r;\u000b\u001fs\u0011E(Z\u001dJI7vZ\u0017sX\u0006.P\u0016%)";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = fb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(gb[var4], false, b.class.getClassLoader());
            fb[var4] = var5;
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
      Object var5 = fb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = gb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            fb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  fb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(505883951197764L, 0L);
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
      Object var5 = fb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = gb[var4];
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
            fb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(505883951197764L, 0L);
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
                  fb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(505883951197764L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 220 && var8 != 202 && var8 != 'A' && var8 != 'd') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)fb[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 162) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)fb[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'A') {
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
         throw new RuntimeException("a/b" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
