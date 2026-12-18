package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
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

public class nR implements CPG {
   private static final int Ll;
   private static final float m = 2.0F;
   private static final int W;
   private static final int La;
   private static final int Y;
   private static final int LP;
   private static final int LR;
   private static final int Z;
   private static final int L4;
   private static final int Ln;
   private static final int L9;
   private static final int Lm;
   private static final int n;
   private static final byte Lw;
   private static final byte L0;
   private static final byte r;
   private static final byte G;
   private static final byte d;
   private static final byte LV;
   private static final byte L5;
   private static final byte Lv;
   private static final byte LJ;
   private static final byte Lp;
   private static final byte LH;
   private static final byte a;
   private static final byte E;
   private static final Lr s;
   private static final int Lf;
   private static final int B;
   private static final int LE;
   private static final double U = 1.0E-6;
   private static final tQ P;
   private final aV LC;
   private final CJ9 Lq;
   private final pY J;
   private final iC L3;
   private final iC A;
   private final Gi L1;
   private final BU LK;
   private final CNw R;
   private final E4[] k;
   private final fc Lb;
   private final Bk Lx;
   private final o6 X;
   private final vc q;
   private final mT C;
   private final mW Lt;
   private final Q1 b;
   private final Ra K;
   private final Ra LW;
   private final float[] LU;
   private final Qr Ly;
   private float[] T;
   private byte[] Lj;
   private int[] V;
   private boolean[] Li;
   private @Nullable CNw[] Lo;
   private @Nullable tQ[] g;
   private @Nullable gP[] O;
   private int[] Lz;
   private int[] z;
   private float[] e;
   private @Nullable WF[] t;
   private @Nullable Tf[] l;
   private @Nullable _F LZ;
   private @Nullable yZ[] Lh;
   private float[] F;
   private float[] LL;
   private @Nullable VX[] LQ;
   private float[] h;
   private int[] o;
   private int Le;
   private int N;
   private double S;
   private boolean[] c;
   private @Nullable Gz[] LT;
   private @Nullable cV[] L;
   private int[] H;
   private @Nullable yG[] f;
   private @Nullable G4[] j;
   private float[] LD;
   private @Nullable tQ[] I;
   private @Nullable CNw[] Q;
   private int[] i;
   private final Fs LG;
   private final Fs LS;
   private float y;
   private float p;
   private float Lu;
   private float Lr;
   private tQ w;
   private LB M;
   private int Ld;
   private int Lk;
   private int v;
   private int D;
   private boolean u;
   private static final long ab = odd.gN(MethodHandles.lookup().lookupClass());
   private static final String[] bb;
   private static final ConcurrentMap cb;
   private static final Map db = new HashMap(13);
   private static final long[] eb;
   private static final ConcurrentMap fb;
   private static final Map gb;
   private static final Object[] hb = new Object[15];
   private static final String[] ib = new String[15];

   nR(aV var1, CJ9 var2, pY var3, long var4, Qr var6) {
      var4 = ab ^ var4;
      super();
      this.L3 = new iC();
      this.A = new iC();
      this.L1 = new Gi();
      this.LK = new BU();
      this.R = new CNw(od.T);
      AY[] var10000 = c<"é">(4634800729591349433L, var4);
      this.k = new E4[3];
      this.Lb = new fc(this);
      this.Lx = new Bk(this);
      this.X = new o6(this);
      this.q = new vc(this);
      AY[] var7 = var10000;
      this.C = new mT(this);
      this.Lt = new mW(this);
      this.b = new Q1(this);
      this.K = new Ra(0.0F, 0.0F, 0.0F, 0.0F);
      this.LW = new Ra(0.0F, 0.0F, 0.0F, 0.0F);
      this.LU = new float[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.T = new float[b<"i">(20125, 5371384446833021860L ^ var4)];
      this.Lj = new byte[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.V = new int[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.Li = new boolean[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.Lo = new CNw[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.g = new tQ[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.O = new gP[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.Lz = new int[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.z = new int[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.e = new float[b<"i">(22476, 2944870692382919403L ^ var4)];
      this.t = new WF[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.l = new Tf[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.Lh = new yZ[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.F = new float[b<"i">(22351, 6755892012501551726L ^ var4)];
      this.LL = new float[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.LQ = new VX[b<"i">(22351, 6755892012501551726L ^ var4)];
      this.h = new float[b<"i">(21395, 6354505757653257903L ^ var4)];
      this.o = new int[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.c = new boolean[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.LT = new Gz[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.L = new cV[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.H = new int[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.f = new yG[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.j = new G4[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.LD = new float[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.I = new tQ[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.Q = new CNw[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.i = new int[b<"i">(22424, 4819457429456702138L ^ var4)];
      this.LG = new Fs();
      this.LS = new Fs();
      this.w = P;
      this.M = LB.g;
      this.LC = var1;
      this.Lq = var2;
      this.J = var3;
      this.Ly = var6;
      int var8 = 0;

      label38:
      while (var8 < this.k.length) {
         this.k[var8] = new E4(this);

         while (true) {
            var8++;
            if (var7 == null) {
               continue label38;
            }

            try {
               if (var4 < 0L) {
                  continue;
               }

               var11 = c<"é">(4635277139854183933L, var4);
               if (var4 < 1L) {
                  break;
               }

               if (var11) {
                  var11 = false;
                  break;
               }
            } catch (IllegalStateException var9) {
               throw c<"é">(var9, 4635078439711400236L, var4);
            }

            var11 = true;
            break;
         }

         c<"é">(var11, 4634864752816963627L, var4);
         break;
      }
   }

   void G(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = ab ^ var3;
      long var6 = var3 ^ 9599641888267L;
      Arrays.fill(this.Lo, 0, this.Lk, null);
      Arrays.fill(this.g, 0, this.Lk, null);
      Arrays.fill(this.O, 0, this.Lk, null);
      Arrays.fill(this.t, 0, this.Lk, null);
      Arrays.fill(this.l, 0, this.Lk, null);
      Arrays.fill(this.Lh, 0, this.Lk, null);
      this.w = (tQ)var1[0];
      this.M = (LB)var1[2];
      this.U(new Object[]{var6});
      this.Lk = b<"i">(2298, 1810619380682660324L ^ var3);
      this.v = b<"i">(2298, 1810619380682660324L ^ var3);
      this.D = b<"i">(2298, 1810619380682660324L ^ var3);
      this.u = (boolean)b<"i">(2298, 1810619380682660324L ^ var3);
   }

   CNw i(Object[] param1) {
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
      // 0c: getstatic a/nR.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 2155945390164139264
      // 15: lload 2
      // 16: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 5
      // 1d: aload 0
      // 1e: aload 5
      // 20: ifnonnull 60
      // 23: getfield a/nR.v I
      // 26: aload 0
      // 27: getfield a/nR.Q [La/CNw;
      // 2a: arraylength
      // 2b: if_icmpne 5f
      // 2e: goto 3b
      // 31: ldc2_w 2155659707913452693
      // 34: lload 2
      // 35: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: aload 0
      // 3c: aload 0
      // 3d: getfield a/nR.Q [La/CNw;
      // 40: aload 0
      // 41: getfield a/nR.Q [La/CNw;
      // 44: arraylength
      // 45: bipush 2
      // 46: invokestatic java/lang/Math.multiplyExact (II)I
      // 49: invokestatic java/util/Arrays.copyOf ([Ljava/lang/Object;I)[Ljava/lang/Object;
      // 4c: checkcast [La/CNw;
      // 4f: putfield a/nR.Q [La/CNw;
      // 52: goto 5f
      // 55: ldc2_w 2155659707913452693
      // 58: lload 2
      // 59: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 0
      // 60: getfield a/nR.Q [La/CNw;
      // 63: aload 0
      // 64: getfield a/nR.v I
      // 67: aaload
      // 68: astore 6
      // 6a: aload 5
      // 6c: ifnonnull b3
      // 6f: aload 6
      // 71: lconst_1
      // 72: lload 2
      // 73: lcmp
      // 74: ifgt aa
      // 77: ifnonnull 9e
      // 7a: goto 87
      // 7d: ldc2_w 2155659707913452693
      // 80: lload 2
      // 81: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: new a/CNw
      // 8a: dup
      // 8b: getstatic a/od.L La/od;
      // 8e: invokespecial a/CNw.<init> (La/pD;)V
      // 91: astore 6
      // 93: aload 0
      // 94: getfield a/nR.Q [La/CNw;
      // 97: aload 0
      // 98: getfield a/nR.v I
      // 9b: aload 6
      // 9d: aastore
      // 9e: aload 0
      // 9f: dup
      // a0: getfield a/nR.v I
      // a3: bipush 1
      // a4: iadd
      // a5: putfield a/nR.v I
      // a8: aload 6
      // aa: aload 1
      // ab: bipush 1
      // ac: aaload
      // ad: checkcast a/CNw
      // b0: invokevirtual a/CNw.y (La/CNw;)V
      // b3: aload 6
      // b5: areturn
      // try (16 -> 24): 25 java/lang/IllegalStateException
      // try (19 -> 40): 41 java/lang/IllegalStateException
      // try (51 -> 59): 60 java/lang/IllegalStateException
   }

   void l(Object[] var1) {
      long var7 = (Long)var1[1];
      CNw var3 = (CNw)var1[5];
      float var2 = (Float)var1[4];
      WC var4 = (WC)var1[0];
      Ra var6 = (Ra)var1[2];
      G4 var5 = (G4)var1[3];
      var7 = ab ^ var7;
      long var9 = var7 ^ 80110571890845L;
      long var10001 = var7 ^ 77184942332194L;
      int var11 = (int)((var7 ^ 77184942332194L) >>> 48);
      int var12 = (int)((var7 ^ 77184942332194L) << 16 >>> 48);
      int var13 = (int)(var10001 << 32 >>> 32);
      short var16 = (short)var11;
      float var10003 = var6.v();
      short var10005 = (short)var12;
      float var20 = var6.l();
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, 0};
      var10011[7] = var13;
      var10011[6] = var3;
      var10011[5] = var2;
      var10011[4] = var20;
      var10011[3] = var10003;
      var10011[2] = Integer.valueOf(var10005);
      var10011[1] = var4;
      var10011[0] = Integer.valueOf(var16);
      int var14 = this.R(var10011);
      var10003 = Math.max(var6.c(), 0.0F);
      float var19 = Math.max(var6.n(), 0.0F);
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var4.z(new Object[0])};
      var10009[5] = var4.W(new Object[0]);
      var10009[4] = var5;
      var10009[3] = var19;
      var10009[2] = var10003;
      var10009[1] = var9;
      var10009[0] = var14;
      this.g(var10009);
   }

   void W(Object[] var1) {
      WC var8 = (WC)var1[0];
      long var2 = (Long)var1[4];
      G4 var5 = (G4)var1[2];
      Ra var6 = (Ra)var1[1];
      float var4 = (Float)var1[3];
      CNw var7 = (CNw)var1[5];
      var2 = ab ^ var2;
      long var9 = var2 ^ 11996175698653L;
      long var10001 = var2 ^ 23396814499833L;
      int var11 = (int)((var2 ^ 23396814499833L) >>> 48);
      int var12 = (int)((var2 ^ 23396814499833L) << 16 >>> 48);
      int var13 = (int)(var10001 << 32 >>> 32);
      long var14 = var2 ^ 81172924163374L;
      short var18 = (short)var11;
      float var10003 = var6.v();
      short var10005 = (short)var12;
      float var21 = var6.l();
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, b<"i">(4582, 2683135557516150460L ^ var2)};
      var10011[7] = var13;
      var10011[6] = var7;
      var10011[5] = var4;
      var10011[4] = var21;
      var10011[3] = var10003;
      var10011[2] = Integer.valueOf(var10005);
      var10011[1] = var8;
      var10011[0] = Integer.valueOf(var18);
      int var16 = this.R(var10011);
      Object[] var20 = new Object[]{null, var16};
      var20[0] = var14;
      this.B(var20).Q(new Object[]{var9, var8, var6, var5});
   }

   void y(Object[] var1) {
      float var6 = (Float)var1[3];
      double var11 = (Double)var1[6];
      WC var8 = (WC)var1[0];
      double var13 = (Double)var1[7];
      long var3 = (Long)var1[1];
      double var9 = (Double)var1[5];
      float var7 = (Float)var1[2];
      float var2 = (Float)var1[4];
      CNw var5 = (CNw)var1[8];
      var3 = ab ^ var3;
      long var10001 = var3 ^ 19946877905977L;
      int var15 = (int)((var3 ^ 19946877905977L) >>> 48);
      int var16 = (int)((var3 ^ 19946877905977L) << 16 >>> 48);
      int var17 = (int)(var10001 << 32 >>> 32);
      long var18 = var3 ^ 86521227781870L;
      long var20 = var3 ^ 116735568837046L;
      short var24 = (short)var15;
      short var10003 = (short)var16;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, b<"i">(4582, 2683141462018426236L ^ var3)};
      var10011[7] = var17;
      var10011[6] = var5;
      var10011[5] = 0.0F;
      var10011[4] = var6;
      var10011[3] = var7;
      var10011[2] = Integer.valueOf(var10003);
      var10011[1] = var8;
      var10011[0] = Integer.valueOf(var24);
      int var22 = this.R(var10011);
      Object[] var10004 = new Object[]{null, var22};
      var10004[0] = var18;
      cV var10000 = this.B(var10004);
      Object[] var10008 = new Object[]{null, null, null, null, null, var8.z(new Object[0])};
      var10008[4] = var13;
      var10008[3] = var11;
      var10008[2] = var9;
      var10008[1] = var2;
      var10008[0] = var20;
      var10000.c(var10008);
   }

   void X(Object[] var1) {
      float var5 = (Float)var1[6];
      float var8 = (Float)var1[2];
      WC var6 = (WC)var1[0];
      int var2 = (Integer)var1[5];
      CNw var9 = (CNw)var1[7];
      long var3 = (Long)var1[3];
      float var7 = (Float)var1[1];
      float var10 = (Float)var1[4];
      var3 = ab ^ var3;
      long var10001 = var3 ^ 113334460951419L;
      int var11 = (int)((var3 ^ 113334460951419L) >>> 48);
      int var12 = (int)((var3 ^ 113334460951419L) << 16 >>> 48);
      int var13 = (int)(var10001 << 32 >>> 32);
      long var14 = var3 ^ 79008586948852L;
      long var16 = var3 ^ 65452245475756L;
      short var20 = (short)var11;
      short var10003 = (short)var12;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, b<"i">(4582, 2683050015749849662L ^ var3)};
      var10011[7] = var13;
      var10011[6] = var9;
      var10011[5] = 0.0F;
      var10011[4] = var8;
      var10011[3] = var7;
      var10011[2] = Integer.valueOf(var10003);
      var10011[1] = var6;
      var10011[0] = Integer.valueOf(var20);
      int var18 = this.R(var10011);
      Object[] var10004 = new Object[]{null, var18};
      var10004[0] = var16;
      cV var10000 = this.B(var10004);
      Object[] var10006 = new Object[]{null, null, null, var5};
      var10006[2] = var2;
      var10006[1] = var10;
      var10006[0] = var14;
      var10000.T(var10006);
   }

   void Y(Object[] var1) {
      CNw var7 = (CNw)var1[4];
      float var6 = (Float)var1[3];
      float[] var5 = (float[])var1[2];
      long var2 = (Long)var1[0];
      WC var4 = (WC)var1[1];
      var2 = ab ^ var2;
      long var8 = var2 ^ 52551901886661L;
      long var10001 = var2 ^ 121848360708911L;
      int var10 = (int)((var2 ^ 121848360708911L) >>> 48);
      int var11 = (int)((var2 ^ 121848360708911L) << 16 >>> 48);
      int var12 = (int)(var10001 << 32 >>> 32);
      long var13 = var2 ^ 55280488407544L;
      short var17 = (short)var10;
      short var10003 = (short)var11;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, b<"i">(19510, 814630216427347896L ^ var2)};
      var10011[7] = var12;
      var10011[6] = var7;
      var10011[5] = var6;
      var10011[4] = 0.0F;
      var10011[3] = 0.0F;
      var10011[2] = Integer.valueOf(var10003);
      var10011[1] = var4;
      var10011[0] = Integer.valueOf(var17);
      int var15 = this.R(var10011);
      Object[] var10004 = new Object[]{null, var15};
      var10004[0] = var13;
      this.B(var10004).v(new Object[]{var5, var8});
   }

   private cV B(Object[] var1) {
      int var4 = (Integer)var1[1];
      long var2 = (Long)var1[0];
      var2 = ab ^ var2;
      AY[] var10000 = c<"é">(8635452972290979644L, var2);
      cV var6 = this.L[var4];
      AY[] var5 = var10000;

      try {
         if (var5 != null) {
            return var6;
         }

         if (var6 != null) {
            return var6;
         }
      } catch (IllegalStateException var7) {
         throw c<"é">(var7, 8635176490397128361L, var2);
      }

      var6 = new cV(s);
      this.L[var4] = var6;
      return var6;
   }

   void J(Object[] param1) {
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
      // 004: checkcast a/WC
      // 007: astore 3
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast a/Ra
      // 00e: astore 8
      // 010: dup
      // 011: bipush 3
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 4
      // 01b: dup
      // 01c: bipush 5
      // 01d: aaload
      // 01e: checkcast a/CNw
      // 021: astore 7
      // 023: dup
      // 024: bipush 2
      // 025: aaload
      // 026: checkcast java/lang/Float
      // 029: invokevirtual java/lang/Float.floatValue ()F
      // 02c: fstore 6
      // 02e: pop
      // 02f: getstatic a/nR.ab J
      // 032: lload 4
      // 034: lxor
      // 035: lstore 4
      // 037: lload 4
      // 039: dup2
      // 03a: ldc2_w 104544889962591
      // 03d: lxor
      // 03e: lstore 9
      // 040: dup2
      // 041: ldc2_w 90136167084512
      // 044: lxor
      // 045: dup2
      // 046: bipush 48
      // 048: lushr
      // 049: l2i
      // 04a: istore 11
      // 04c: dup2
      // 04d: bipush 16
      // 04f: lshl
      // 050: bipush 48
      // 052: lushr
      // 053: l2i
      // 054: istore 12
      // 056: dup2
      // 057: bipush 32
      // 059: lshl
      // 05a: bipush 32
      // 05c: lushr
      // 05d: l2i
      // 05e: istore 13
      // 060: pop2
      // 061: pop2
      // 062: ldc2_w 6069779191253931223
      // 065: lload 4
      // 067: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: aload 0
      // 06d: iload 11
      // 06f: i2s
      // 070: aload 3
      // 071: aload 8
      // 073: invokevirtual a/Ra.v ()F
      // 076: iload 12
      // 078: i2s
      // 079: swap
      // 07a: aload 8
      // 07c: invokevirtual a/Ra.l ()F
      // 07f: fconst_0
      // 080: aload 1
      // 081: bipush 4
      // 082: aaload
      // 083: checkcast java/lang/Float
      // 086: invokevirtual java/lang/Float.floatValue ()F
      // 089: invokestatic java/lang/Math.max (FF)F
      // 08c: aload 7
      // 08e: iload 13
      // 090: sipush 1792
      // 093: ldc2_w 4035579198655303254
      // 096: lload 4
      // 098: lxor
      // 099: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: bipush 9
      // 0a0: anewarray 4
      // 0a3: dup_x1
      // 0a4: swap
      // 0a5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a8: bipush 8
      // 0aa: swap
      // 0ab: aastore
      // 0ac: dup_x1
      // 0ad: swap
      // 0ae: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b1: bipush 7
      // 0b3: swap
      // 0b4: aastore
      // 0b5: dup_x1
      // 0b6: swap
      // 0b7: bipush 6
      // 0b9: swap
      // 0ba: aastore
      // 0bb: dup_x1
      // 0bc: swap
      // 0bd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c0: bipush 5
      // 0c1: swap
      // 0c2: aastore
      // 0c3: dup_x1
      // 0c4: swap
      // 0c5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c8: bipush 4
      // 0c9: swap
      // 0ca: aastore
      // 0cb: dup_x1
      // 0cc: swap
      // 0cd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d0: bipush 3
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x1
      // 0d4: swap
      // 0d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d8: bipush 2
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x1
      // 0dc: swap
      // 0dd: bipush 1
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x1
      // 0e1: swap
      // 0e2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e5: bipush 0
      // 0e6: swap
      // 0e7: aastore
      // 0e8: invokevirtual a/nR.R ([Ljava/lang/Object;)I
      // 0eb: istore 15
      // 0ed: aload 0
      // 0ee: getfield a/nR.j [La/G4;
      // 0f1: iload 15
      // 0f3: aaload
      // 0f4: astore 16
      // 0f6: astore 14
      // 0f8: aload 16
      // 0fa: aload 14
      // 0fc: ifnonnull 112
      // 0ff: ifnull 1c6
      // 102: goto 110
      // 105: ldc2_w 6070067239861482818
      // 108: lload 4
      // 10a: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 16
      // 112: invokevirtual a/G4.ga ()D
      // 115: aload 14
      // 117: ifnonnull 1c9
      // 11a: fload 6
      // 11c: f2d
      // 11d: dcmpl
      // 11e: ifne 1c6
      // 121: goto 12f
      // 124: ldc2_w 6070067239861482818
      // 127: lload 4
      // 129: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: aload 16
      // 131: invokevirtual a/G4.gJ ()D
      // 134: aload 14
      // 136: ifnonnull 1c9
      // 139: goto 147
      // 13c: ldc2_w 6070067239861482818
      // 13f: lload 4
      // 141: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: fload 6
      // 149: f2d
      // 14a: dcmpl
      // 14b: ifne 1c6
      // 14e: goto 15c
      // 151: ldc2_w 6070067239861482818
      // 154: lload 4
      // 156: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: athrow
      // 15c: aload 16
      // 15e: invokevirtual a/G4.gC ()D
      // 161: aload 14
      // 163: ifnonnull 1c9
      // 166: goto 174
      // 169: ldc2_w 6070067239861482818
      // 16c: lload 4
      // 16e: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: fload 6
      // 176: f2d
      // 177: dcmpl
      // 178: ifne 1c6
      // 17b: goto 189
      // 17e: ldc2_w 6070067239861482818
      // 181: lload 4
      // 183: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: aload 16
      // 18b: invokevirtual a/G4.gl ()D
      // 18e: aload 14
      // 190: ifnonnull 1c9
      // 193: goto 1a1
      // 196: ldc2_w 6070067239861482818
      // 199: lload 4
      // 19b: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: athrow
      // 1a1: fload 6
      // 1a3: f2d
      // 1a4: dcmpl
      // 1a5: ifne 1c6
      // 1a8: goto 1b6
      // 1ab: ldc2_w 6070067239861482818
      // 1ae: lload 4
      // 1b0: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: athrow
      // 1b6: aload 16
      // 1b8: goto 1cc
      // 1bb: ldc2_w 6070067239861482818
      // 1be: lload 4
      // 1c0: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: athrow
      // 1c6: fload 6
      // 1c8: f2d
      // 1c9: invokestatic a/G4.k (D)La/G4;
      // 1cc: astore 17
      // 1ce: aload 0
      // 1cf: iload 15
      // 1d1: aload 8
      // 1d3: invokevirtual a/Ra.c ()F
      // 1d6: lload 9
      // 1d8: dup2_x1
      // 1d9: pop2
      // 1da: aload 8
      // 1dc: invokevirtual a/Ra.n ()F
      // 1df: aload 17
      // 1e1: fconst_0
      // 1e2: ldc_w 1.5
      // 1e5: bipush 7
      // 1e7: anewarray 4
      // 1ea: dup_x1
      // 1eb: swap
      // 1ec: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1ef: bipush 6
      // 1f1: swap
      // 1f2: aastore
      // 1f3: dup_x1
      // 1f4: swap
      // 1f5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1f8: bipush 5
      // 1f9: swap
      // 1fa: aastore
      // 1fb: dup_x1
      // 1fc: swap
      // 1fd: bipush 4
      // 1fe: swap
      // 1ff: aastore
      // 200: dup_x1
      // 201: swap
      // 202: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 205: bipush 3
      // 206: swap
      // 207: aastore
      // 208: dup_x1
      // 209: swap
      // 20a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 20d: bipush 2
      // 20e: swap
      // 20f: aastore
      // 210: dup_x2
      // 211: dup_x2
      // 212: pop
      // 213: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 216: bipush 1
      // 217: swap
      // 218: aastore
      // 219: dup_x1
      // 21a: swap
      // 21b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 21e: bipush 0
      // 21f: swap
      // 220: aastore
      // 221: invokevirtual a/nR.g ([Ljava/lang/Object;)V
      // 224: return
      // try (152 -> 156): 157 java/lang/IllegalStateException
      // try (162 -> 169): 170 java/lang/IllegalStateException
      // try (165 -> 178): 179 java/lang/IllegalStateException
      // try (174 -> 187): 188 java/lang/IllegalStateException
      // try (183 -> 196): 197 java/lang/IllegalStateException
      // try (192 -> 205): 206 java/lang/IllegalStateException
      // try (201 -> 214): 215 java/lang/IllegalStateException
      // try (210 -> 223): 224 java/lang/IllegalStateException
      // try (219 -> 230): 230 java/lang/IllegalStateException
   }

   void V(Object[] var1) {
      float var10 = (Float)var1[9];
      float var9 = (Float)var1[6];
      float var11 = (Float)var1[5];
      float var3 = (Float)var1[8];
      gP var5 = (gP)var1[1];
      long var7 = (Long)var1[3];
      CNw var2 = (CNw)var1[7];
      int var6 = (Integer)var1[4];
      int var4 = (Integer)var1[2];
      WC var12 = (WC)var1[0];
      var7 = ab ^ var7;
      long var10001 = var7 ^ 95283555899888L;
      int var13 = (int)((var7 ^ 95283555899888L) >>> 48);
      int var14 = (int)((var7 ^ 95283555899888L) << 16 >>> 48);
      int var15 = (int)(var10001 << 32 >>> 32);
      short var18 = (short)var13;
      short var10003 = (short)var14;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, 1};
      var10011[7] = var15;
      var10011[6] = var2;
      var10011[5] = 0.0F;
      var10011[4] = var9;
      var10011[3] = var11;
      var10011[2] = Integer.valueOf(var10003);
      var10011[1] = var12;
      var10011[0] = Integer.valueOf(var18);
      int var16 = this.R(var10011);
      this.O[var16] = var5;
      this.Lz[var16] = var4;
      this.z[var16] = var6;
      this.e[var16 * 2] = var3;
      this.e[var16 * 2 + 1] = var10;
   }

   void L(Object[] var1) {
      WF var7 = (WF)var1[4];
      WC var6 = (WC)var1[0];
      Ra var4 = (Ra)var1[2];
      G4 var5 = (G4)var1[3];
      long var2 = (Long)var1[1];
      var2 = ab ^ var2;
      long var8 = var2 ^ 106795291393443L;
      long var10001 = var2 ^ 122930559699996L;
      int var10 = (int)((var2 ^ 122930559699996L) >>> 48);
      int var11 = (int)((var2 ^ 122930559699996L) << 16 >>> 48);
      int var12 = (int)(var10001 << 32 >>> 32);
      short var15 = (short)var10;
      float var10003 = var4.v();
      short var10005 = (short)var11;
      float var19 = var4.l();
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, 4};
      var10011[7] = var12;
      var10011[6] = null;
      var10011[5] = 1.0F;
      var10011[4] = var19;
      var10011[3] = var10003;
      var10011[2] = Integer.valueOf(var10005);
      var10011[1] = var6;
      var10011[0] = Integer.valueOf(var15);
      int var13 = this.R(var10011);
      this.t[var13] = var7;
      var10003 = Math.max(var4.c(), 0.0F);
      float var18 = Math.max(var4.n(), 0.0F);
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var6.z(new Object[0])};
      var10009[5] = var6.W(new Object[0]);
      var10009[4] = var5;
      var10009[3] = var18;
      var10009[2] = var10003;
      var10009[1] = var8;
      var10009[0] = var13;
      this.g(var10009);
   }

   void N(Object[] var1) {
      G4 var3 = (G4)var1[3];
      WC var5 = (WC)var1[0];
      Ra var8 = (Ra)var1[2];
      Tf var2 = (Tf)var1[4];
      long var6 = (Long)var1[1];
      var6 = ab ^ var6;
      long var9 = var6 ^ 137683600126849L;
      long var10001 = var6 ^ 127370496066110L;
      int var11 = (int)((var6 ^ 127370496066110L) >>> 48);
      int var12 = (int)((var6 ^ 127370496066110L) << 16 >>> 48);
      int var13 = (int)(var10001 << 32 >>> 32);
      short var16 = (short)var11;
      float var10003 = var8.v();
      short var10005 = (short)var12;
      float var20 = var8.l();
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, b<"i">(6669, 5047699021782786182L ^ var6)};
      var10011[7] = var13;
      var10011[6] = null;
      var10011[5] = 1.0F;
      var10011[4] = var20;
      var10011[3] = var10003;
      var10011[2] = Integer.valueOf(var10005);
      var10011[1] = var5;
      var10011[0] = Integer.valueOf(var16);
      int var14 = this.R(var10011);
      this.l[var14] = var2;
      this.LZ = ((_F)var1[5]).a(this.LZ);
      var10003 = Math.max(var8.c(), 0.0F);
      float var19 = Math.max(var8.n(), 0.0F);
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var5.z(new Object[0])};
      var10009[5] = var5.W(new Object[0]);
      var10009[4] = var3;
      var10009[3] = var19;
      var10009[2] = var10003;
      var10009[1] = var9;
      var10009[0] = var14;
      this.g(var10009);
   }

   void Q(Object[] var1) {
      long var5 = (Long)var1[4];
      Ra var4 = (Ra)var1[1];
      G4 var2 = (G4)var1[2];
      ME var3 = (ME)var1[3];
      WC var7 = (WC)var1[0];
      var5 = ab ^ var5;
      long var8 = var5 ^ 124448150587674L;
      long var10001 = var5 ^ 140464236853413L;
      int var10 = (int)((var5 ^ 140464236853413L) >>> 48);
      int var11 = (int)((var5 ^ 140464236853413L) << 16 >>> 48);
      int var12 = (int)(var10001 << 32 >>> 32);
      short var18 = (short)var10;
      float var10003 = var4.v();
      short var10005 = (short)var11;
      float var22 = var4.l();
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, 5};
      var10011[7] = var12;
      var10011[6] = null;
      var10011[5] = 1.0F;
      var10011[4] = var22;
      var10011[3] = var10003;
      var10011[2] = Integer.valueOf(var10005);
      var10011[1] = var7;
      var10011[0] = Integer.valueOf(var18);
      int var14 = this.R(var10011);
      this.Lh[var14] = var3.N();
      c<"é">(-2487924084798186094L, var5);
      int var15 = var14 * 4;
      this.F[var15] = var3.N();

      try {
         this.F[var15 + 1] = var3.s();
         this.F[var15 + 2] = var3.J();
         this.F[var15 + 3] = var3.A();
         this.H[var14] = var3.N();
         var10003 = Math.max(var4.c(), 0.0F);
         float var21 = Math.max(var4.n(), 0.0F);
         Object[] var10009 = new Object[]{null, null, null, null, null, null, var7.z(new Object[0])};
         var10009[5] = var7.W(new Object[0]);
         var10009[4] = var2;
         var10009[3] = var21;
         var10009[2] = var10003;
         var10009[1] = var8;
         var10009[0] = var14;
         this.g(var10009);
         if (c<"é">(-2487683026092518984L, var5)) {
            c<"é">(new AY[4], -2488029824331266512L, var5);
         }
      } catch (IllegalStateException var16) {
         throw c<"é">(var16, -2488208263676068857L, var5);
      }
   }

   void e(Object[] var1) {
      Ra var4 = (Ra)var1[1];
      boolean var5 = (Boolean)var1[5];
      long var6 = (Long)var1[4];
      byte var8 = (Boolean)var1[3];
      G4 var2 = (G4)var1[2];
      WC var3 = (WC)var1[0];
      var6 = ab ^ var6;
      long var9 = var6 ^ 84690855953310L;
      long var10001 = var6 ^ 74670545924641L;
      int var11 = (int)((var6 ^ 74670545924641L) >>> 48);
      int var12 = (int)((var6 ^ 74670545924641L) << 16 >>> 48);
      int var13 = (int)(var10001 << 32 >>> 32);
      AY[] var20 = c<"é">(6340261302771554070L, var6);

      nR var10000;
      float var10002;
      float var10003;
      float var10004;
      label34: {
         try {
            var10000 = this;
            var25 = var3;
            var10002 = var4.v();
            var10003 = var4.l();
            if (var5) {
               var10004 = 1.0F;
               break label34;
            }
         } catch (IllegalStateException var23) {
            throw c<"é">(var23, 6339986276905186947L, var6);
         }

         var10004 = 0.0F;
      }

      Object var10005;
      int var10006;
      label27: {
         label26: {
            try {
               var10005 = null;
               var10006 = var8;
               if (var20 != null) {
                  break label27;
               }

               if (var8 != 0) {
                  break label26;
               }
            } catch (IllegalStateException var22) {
               throw c<"é">(var22, 6339986276905186947L, var6);
            }

            var10006 = b<"i">(18440, 6263460925439591055L ^ var6);
            break label27;
         }

         var10006 = b<"i">(7886, 3493407877146645569L ^ var6);
      }

      int var14 = var10006;
      Object var15 = var10005;
      float var16 = var10004;
      float var17 = var10003;
      float var18 = var10002;
      WC var19 = var25;
      short var26 = (short)var11;
      short var27 = (short)var12;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, var14};
      var10011[7] = var13;
      var10011[6] = var15;
      var10011[5] = var16;
      var10011[4] = var17;
      var10011[3] = var18;
      var10011[2] = Integer.valueOf(var27);
      var10011[1] = var19;
      var10011[0] = Integer.valueOf(var26);
      int var21 = var10000.R(var10011);
      var10003 = Math.max(var4.c(), 0.0F);
      var10004 = Math.max(var4.n(), 0.0F);
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var3.z(new Object[0])};
      var10009[5] = var3.W(new Object[0]);
      var10009[4] = var2;
      var10009[3] = var10004;
      var10009[2] = var10003;
      var10009[1] = var9;
      var10009[0] = var21;
      this.g(var10009);
   }

   void B(Object[] var1) {
      long var3 = (Long)var1[0];
      G4 var5 = (G4)var1[3];
      Ra var2 = (Ra)var1[2];
      WC var6 = (WC)var1[1];
      var3 = ab ^ var3;
      long var7 = var3 ^ 31253957404730L;
      long var10001 = var3 ^ 20357444049285L;
      int var9 = (int)((var3 ^ 20357444049285L) >>> 48);
      int var10 = (int)((var3 ^ 20357444049285L) << 16 >>> 48);
      int var11 = (int)(var10001 << 32 >>> 32);
      short var14 = (short)var9;
      float var10003 = var2.v();
      short var10005 = (short)var10;
      float var18 = var2.l();
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, b<"i">(23046, 7651952474343750410L ^ var3)};
      var10011[7] = var11;
      var10011[6] = null;
      var10011[5] = 1.0F;
      var10011[4] = var18;
      var10011[3] = var10003;
      var10011[2] = Integer.valueOf(var10005);
      var10011[1] = var6;
      var10011[0] = Integer.valueOf(var14);
      int var12 = this.R(var10011);
      var10003 = Math.max(var2.c(), 0.0F);
      float var17 = Math.max(var2.n(), 0.0F);
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var6.z(new Object[0])};
      var10009[5] = var6.W(new Object[0]);
      var10009[4] = var5;
      var10009[3] = var17;
      var10009[2] = var10003;
      var10009[1] = var7;
      var10009[0] = var12;
      this.g(var10009);
   }

   void K(Object[] var1) {
      long var5 = (Long)var1[3];
      float var4 = (Float)var1[2];
      WC var2 = (WC)var1[0];
      float var3 = (Float)var1[1];
      var5 = ab ^ var5;
      long var10001 = var5 ^ 27482696774325L;
      int var7 = (int)((var5 ^ 27482696774325L) >>> 48);
      int var8 = (int)((var5 ^ 27482696774325L) << 16 >>> 48);
      int var9 = (int)(var10001 << 32 >>> 32);
      long var10 = var5 ^ 113528244236991L;
      short var14 = (short)var7;
      short var10003 = (short)var8;
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, 2};
      var10011[7] = var9;
      var10011[6] = null;
      var10011[5] = var3;
      var10011[4] = 0.0F;
      var10011[3] = 0.0F;
      var10011[2] = Integer.valueOf(var10003);
      var10011[1] = var2;
      var10011[0] = Integer.valueOf(var14);
      int var12 = this.R(var10011);
      this.Li[var12] = false;
      this.LL[var12] = var4;
      this.c[var12] = false;
      Object[] var10004 = new Object[]{null, var10};
      var10004[0] = var12;
      this.H(var10004);
   }

   void m(Object[] var1) {
      WC var6 = (WC)var1[0];
      G4 var5 = (G4)var1[2];
      Ra var2 = (Ra)var1[1];
      long var3 = (Long)var1[3];
      var3 = ab ^ var3;
      long var7 = var3 ^ 101537092217554L;
      long var10001 = var3 ^ 90949244935021L;
      int var9 = (int)((var3 ^ 90949244935021L) >>> 48);
      int var10 = (int)((var3 ^ 90949244935021L) << 16 >>> 48);
      int var11 = (int)(var10001 << 32 >>> 32);
      long var12 = var3 ^ 49520161610599L;
      short var16 = (short)var9;
      float var10003 = var2.v();
      short var10005 = (short)var10;
      float var21 = var2.l();
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, 2};
      var10011[7] = var11;
      var10011[6] = null;
      var10011[5] = 1.0F;
      var10011[4] = var21;
      var10011[3] = var10003;
      var10011[2] = Integer.valueOf(var10005);
      var10011[1] = var6;
      var10011[0] = Integer.valueOf(var16);
      int var14 = this.R(var10011);
      this.Li[var14] = true;
      this.LL[var14] = 0.0F;
      this.c[var14] = false;
      var10003 = Math.max(var2.c(), 0.0F);
      float var19 = Math.max(var2.n(), 0.0F);
      Object[] var10009 = new Object[]{null, null, null, null, null, null, 1.5F};
      var10009[5] = 0.0F;
      var10009[4] = var5;
      var10009[3] = var19;
      var10009[2] = var10003;
      var10009[1] = var7;
      var10009[0] = var14;
      this.g(var10009);
      Object[] var20 = new Object[]{null, var12};
      var20[0] = var14;
      this.H(var20);
   }

   void a(Object[] var1) {
      WC var2 = (WC)var1[0];
      G4 var6 = (G4)var1[2];
      Ra var3 = (Ra)var1[1];
      long var4 = (Long)var1[3];
      var4 = ab ^ var4;
      long var7 = var4 ^ 20990436686059L;
      long var10001 = var4 ^ 13990228794831L;
      int var9 = (int)((var4 ^ 13990228794831L) >>> 48);
      int var10 = (int)((var4 ^ 13990228794831L) << 16 >>> 48);
      int var11 = (int)(var10001 << 32 >>> 32);
      long var12 = var4 ^ 88157139785496L;
      long var14 = var4 ^ 126475249753541L;
      short var18 = (short)var9;
      float var10003 = var3.v();
      short var10005 = (short)var10;
      float var22 = var3.l();
      Object[] var10011 = new Object[]{null, null, null, null, null, null, null, null, 2};
      var10011[7] = var11;
      var10011[6] = null;
      var10011[5] = 1.0F;
      var10011[4] = var22;
      var10011[3] = var10003;
      var10011[2] = Integer.valueOf(var10005);
      var10011[1] = var2;
      var10011[0] = Integer.valueOf(var18);
      int var16 = this.R(var10011);
      this.Li[var16] = true;
      this.LL[var16] = 0.0F;
      this.c[var16] = true;
      Object[] var20 = new Object[]{null, var16};
      var20[0] = var12;
      this.B(var20).Q(new Object[]{var7, var2, var3, var6});
      var20 = new Object[]{null, var14};
      var20[0] = var16;
      this.H(var20);
   }

   void p(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = ab ^ var2;
      long var4 = var2 ^ 108520113336697L;
      int var6 = this.i[--this.D];
      int var7 = this.N(new Object[]{var4});
      this.Lj[var7] = 3;
      this.V[var6] = var7;
   }

   @Override
   public vn a() {
      return vn.F;
   }

   @Override
   public void k() {
      long var1 = ab ^ 46803377628146L;
      long var3 = var1 ^ 66993227480537L;
      long var5 = var1 ^ 131745621561668L;
      long var7 = var1 ^ 36083550547488L;
      this.u = (boolean)b<"i">(3101, 5571286574186850918L ^ var1);
      this.U(new Object[]{var5});
      this.LG.M(new Object[]{var7});
      this.LS.M(new Object[]{var7});
      this.w(new Object[]{0});
      int var10003 = this.Lk;
      Object[] var10007 = new Object[]{null, null, null, ia.N().K().t(n_.T), 0};
      var10007[2] = var10003;
      var10007[1] = var3;
      var10007[0] = 0;
      this.t(var10007);
      this.Lq.Y();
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
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast a/rq
      // 011: astore 2
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Integer
      // 018: invokevirtual java/lang/Integer.intValue ()I
      // 01b: istore 7
      // 01d: dup
      // 01e: bipush 4
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 6
      // 028: dup
      // 029: bipush 1
      // 02a: aaload
      // 02b: checkcast java/lang/Long
      // 02e: invokevirtual java/lang/Long.longValue ()J
      // 031: lstore 4
      // 033: pop
      // 034: getstatic a/nR.ab J
      // 037: lload 4
      // 039: lxor
      // 03a: lstore 4
      // 03c: lload 4
      // 03e: dup2
      // 03f: ldc2_w 11632925417133
      // 042: lxor
      // 043: lstore 8
      // 045: dup2
      // 046: ldc2_w 10473578743540
      // 049: lxor
      // 04a: lstore 10
      // 04c: dup2
      // 04d: ldc2_w 123046353868825
      // 050: lxor
      // 051: lstore 12
      // 053: dup2
      // 054: ldc2_w 65964722917405
      // 057: lxor
      // 058: lstore 14
      // 05a: dup2
      // 05b: ldc2_w 120194630681383
      // 05e: lxor
      // 05f: lstore 16
      // 061: dup2
      // 062: ldc2_w 25645553975070
      // 065: lxor
      // 066: lstore 18
      // 068: dup2
      // 069: ldc2_w 25450710037368
      // 06c: lxor
      // 06d: lstore 20
      // 06f: dup2
      // 070: ldc2_w 112238958767829
      // 073: lxor
      // 074: lstore 22
      // 076: dup2
      // 077: ldc2_w 135925108537172
      // 07a: lxor
      // 07b: lstore 24
      // 07d: dup2
      // 07e: ldc2_w 90825322113689
      // 081: lxor
      // 082: lstore 26
      // 084: dup2
      // 085: ldc2_w 21419656191105
      // 088: lxor
      // 089: lstore 28
      // 08b: dup2
      // 08c: ldc2_w 118375372574492
      // 08f: lxor
      // 090: lstore 30
      // 092: dup2
      // 093: ldc2_w 25973086800983
      // 096: lxor
      // 097: lstore 32
      // 099: dup2
      // 09a: ldc2_w 29807798090705
      // 09d: lxor
      // 09e: lstore 34
      // 0a0: dup2
      // 0a1: ldc2_w 60043422798813
      // 0a4: lxor
      // 0a5: lstore 36
      // 0a7: dup2
      // 0a8: ldc2_w 11942579167418
      // 0ab: lxor
      // 0ac: lstore 38
      // 0ae: dup2
      // 0af: ldc2_w 77294843895043
      // 0b2: lxor
      // 0b3: lstore 40
      // 0b5: pop2
      // 0b6: ldc2_w 2173122546584903363
      // 0b9: lload 4
      // 0bb: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: iload 3
      // 0c1: istore 43
      // 0c3: astore 42
      // 0c5: iload 43
      // 0c7: iload 7
      // 0c9: if_icmpge d79
      // 0cc: aload 0
      // 0cd: iload 6
      // 0cf: putfield a/nR.Ld I
      // 0d2: aload 0
      // 0d3: getfield a/nR.Lj [B
      // 0d6: iload 43
      // 0d8: baload
      // 0d9: istore 44
      // 0db: iload 44
      // 0dd: lload 4
      // 0df: lconst_0
      // 0e0: lcmp
      // 0e1: iflt 13f
      // 0e4: aload 42
      // 0e6: ifnonnull 13f
      // 0e9: bipush 2
      // 0ea: if_icmpne 13d
      // 0ed: goto 0fb
      // 0f0: ldc2_w 2173407438559493974
      // 0f3: lload 4
      // 0f5: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: iload 43
      // 0fe: lload 8
      // 100: aload 2
      // 101: iload 6
      // 103: bipush 4
      // 104: anewarray 4
      // 107: dup_x1
      // 108: swap
      // 109: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10c: bipush 3
      // 10d: swap
      // 10e: aastore
      // 10f: dup_x1
      // 110: swap
      // 111: bipush 2
      // 112: swap
      // 113: aastore
      // 114: dup_x2
      // 115: dup_x2
      // 116: pop
      // 117: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11a: bipush 1
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x1
      // 11e: swap
      // 11f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 122: bipush 0
      // 123: swap
      // 124: aastore
      // 125: invokevirtual a/nR.M ([Ljava/lang/Object;)V
      // 128: aload 42
      // 12a: lload 4
      // 12c: lconst_0
      // 12d: lcmp
      // 12e: ifle d76
      // 131: aload 0
      // 132: getfield a/nR.V [I
      // 135: iload 43
      // 137: iaload
      // 138: istore 43
      // 13a: ifnull d71
      // 13d: iload 44
      // 13f: aload 42
      // 141: lload 4
      // 143: ldc2_w 3775307853488504976
      // 146: lcmp
      // 147: ifgt 227
      // 14a: ifnonnull 225
      // 14d: bipush 1
      // 14e: if_icmpne 215
      // 151: goto 15f
      // 154: ldc2_w 2173407438559493974
      // 157: lload 4
      // 159: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: aload 0
      // 160: getfield a/nR.O [La/gP;
      // 163: iload 43
      // 165: aaload
      // 166: astore 45
      // 168: lconst_0
      // 169: lload 4
      // 16b: lcmp
      // 16c: ifge d74
      // 16f: aload 42
      // 171: aload 0
      // 172: iload 43
      // 174: aload 45
      // 176: aload 0
      // 177: getfield a/nR.Lz [I
      // 17a: iload 43
      // 17c: iaload
      // 17d: aload 0
      // 17e: getfield a/nR.z [I
      // 181: iload 43
      // 183: iaload
      // 184: lload 40
      // 186: dup2_x1
      // 187: pop2
      // 188: bipush 5
      // 189: anewarray 4
      // 18c: dup_x1
      // 18d: swap
      // 18e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 191: bipush 4
      // 192: swap
      // 193: aastore
      // 194: dup_x2
      // 195: dup_x2
      // 196: pop
      // 197: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19a: bipush 3
      // 19b: swap
      // 19c: aastore
      // 19d: dup_x1
      // 19e: swap
      // 19f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a2: bipush 2
      // 1a3: swap
      // 1a4: aastore
      // 1a5: dup_x1
      // 1a6: swap
      // 1a7: bipush 1
      // 1a8: swap
      // 1a9: aastore
      // 1aa: dup_x1
      // 1ab: swap
      // 1ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1af: bipush 0
      // 1b0: swap
      // 1b1: aastore
      // 1b2: invokevirtual a/nR.x ([Ljava/lang/Object;)V
      // 1b5: aload 0
      // 1b6: lload 16
      // 1b8: iload 43
      // 1ba: bipush 2
      // 1bb: anewarray 4
      // 1be: dup_x1
      // 1bf: swap
      // 1c0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c3: bipush 1
      // 1c4: swap
      // 1c5: aastore
      // 1c6: dup_x2
      // 1c7: dup_x2
      // 1c8: pop
      // 1c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cc: bipush 0
      // 1cd: swap
      // 1ce: aastore
      // 1cf: invokevirtual a/nR.i ([Ljava/lang/Object;)V
      // 1d2: aload 0
      // 1d3: lload 36
      // 1d5: iload 43
      // 1d7: aload 45
      // 1d9: invokevirtual a/gP.o ()F
      // 1dc: aload 45
      // 1de: invokevirtual a/gP.i ()F
      // 1e1: fconst_2
      // 1e2: bipush 5
      // 1e3: anewarray 4
      // 1e6: dup_x1
      // 1e7: swap
      // 1e8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1eb: bipush 4
      // 1ec: swap
      // 1ed: aastore
      // 1ee: dup_x1
      // 1ef: swap
      // 1f0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1f3: bipush 3
      // 1f4: swap
      // 1f5: aastore
      // 1f6: dup_x1
      // 1f7: swap
      // 1f8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1fb: bipush 2
      // 1fc: swap
      // 1fd: aastore
      // 1fe: dup_x1
      // 1ff: swap
      // 200: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 203: bipush 1
      // 204: swap
      // 205: aastore
      // 206: dup_x2
      // 207: dup_x2
      // 208: pop
      // 209: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20c: bipush 0
      // 20d: swap
      // 20e: aastore
      // 20f: invokevirtual a/nR.r ([Ljava/lang/Object;)V
      // 212: ifnull d71
      // 215: iload 44
      // 217: goto 225
      // 21a: ldc2_w 2173407438559493974
      // 21d: lload 4
      // 21f: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: athrow
      // 225: aload 42
      // 227: lload 4
      // 229: lconst_0
      // 22a: lcmp
      // 22b: ifle 346
      // 22e: ifnonnull 344
      // 231: ifne 334
      // 234: goto 242
      // 237: ldc2_w 2173407438559493974
      // 23a: lload 4
      // 23c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: athrow
      // 242: aload 0
      // 243: lload 16
      // 245: iload 43
      // 247: bipush 2
      // 248: anewarray 4
      // 24b: dup_x1
      // 24c: swap
      // 24d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 250: bipush 1
      // 251: swap
      // 252: aastore
      // 253: dup_x2
      // 254: dup_x2
      // 255: pop
      // 256: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 259: bipush 0
      // 25a: swap
      // 25b: aastore
      // 25c: invokevirtual a/nR.i ([Ljava/lang/Object;)V
      // 25f: aload 42
      // 261: aload 0
      // 262: getfield a/nR.LC La/aV;
      // 265: aload 0
      // 266: getfield a/nR.Lq La/CJ9;
      // 269: aload 0
      // 26a: getfield a/nR.f [La/yG;
      // 26d: iload 43
      // 26f: aaload
      // 270: aload 0
      // 271: getfield a/nR.Lo [La/CNw;
      // 274: iload 43
      // 276: aaload
      // 277: aload 0
      // 278: getfield a/nR.L3 La/iC;
      // 27b: aload 0
      // 27c: getfield a/nR.T [F
      // 27f: iload 43
      // 281: sipush 4582
      // 284: ldc2_w 2683132029641118385
      // 287: lload 4
      // 289: lxor
      // 28a: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: imul
      // 290: bipush 2
      // 291: iadd
      // 292: faload
      // 293: f2d
      // 294: aload 0
      // 295: getfield a/nR.g [La/tQ;
      // 298: iload 43
      // 29a: aaload
      // 29b: invokevirtual a/aV.J (La/CJ9;La/yG;La/CNw;La/iC;DLa/tQ;)Z
      // 29e: istore 45
      // 2a0: lconst_1
      // 2a1: lload 4
      // 2a3: lcmp
      // 2a4: ifgt 328
      // 2a7: ifnonnull 326
      // 2aa: getstatic a/nR.x Z
      // 2ad: ifne 2f2
      // 2b0: goto 2be
      // 2b3: ldc2_w 2173407438559493974
      // 2b6: lload 4
      // 2b8: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: athrow
      // 2be: iload 45
      // 2c0: ifne 2f2
      // 2c3: goto 2d1
      // 2c6: ldc2_w 2173407438559493974
      // 2c9: lload 4
      // 2cb: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: athrow
      // 2d1: new java/lang/AssertionError
      // 2d4: dup
      // 2d5: sipush 23655
      // 2d8: ldc2_w 8326735811738007482
      // 2db: lload 4
      // 2dd: lxor
      // 2de: invokedynamic b (IJ)Ljava/lang/String; bsm=a/nR.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 2e6: athrow
      // 2e7: ldc2_w 2173407438559493974
      // 2ea: lload 4
      // 2ec: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: athrow
      // 2f2: aload 0
      // 2f3: iload 43
      // 2f5: aload 0
      // 2f6: getfield a/nR.f [La/yG;
      // 2f9: iload 43
      // 2fb: aaload
      // 2fc: lload 18
      // 2fe: dup2_x1
      // 2ff: pop2
      // 300: fconst_0
      // 301: bipush 4
      // 302: anewarray 4
      // 305: dup_x1
      // 306: swap
      // 307: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 30a: bipush 3
      // 30b: swap
      // 30c: aastore
      // 30d: dup_x1
      // 30e: swap
      // 30f: bipush 2
      // 310: swap
      // 311: aastore
      // 312: dup_x2
      // 313: dup_x2
      // 314: pop
      // 315: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 318: bipush 1
      // 319: swap
      // 31a: aastore
      // 31b: dup_x1
      // 31c: swap
      // 31d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 320: bipush 0
      // 321: swap
      // 322: aastore
      // 323: invokevirtual a/nR.C ([Ljava/lang/Object;)V
      // 326: aload 42
      // 328: ldc2_w 275748113044887369
      // 32b: lload 4
      // 32d: lcmp
      // 32e: ifle d76
      // 331: ifnull d71
      // 334: iload 44
      // 336: goto 344
      // 339: ldc2_w 2173407438559493974
      // 33c: lload 4
      // 33e: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: athrow
      // 344: aload 42
      // 346: lconst_0
      // 347: lload 4
      // 349: lcmp
      // 34a: ifgt 420
      // 34d: ifnonnull 41e
      // 350: sipush 1792
      // 353: ldc2_w 4035518376098153538
      // 356: lload 4
      // 358: lxor
      // 359: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: if_icmpne 40e
      // 361: goto 36f
      // 364: ldc2_w 2173407438559493974
      // 367: lload 4
      // 369: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: athrow
      // 36f: aload 0
      // 370: lload 16
      // 372: iload 43
      // 374: bipush 2
      // 375: anewarray 4
      // 378: dup_x1
      // 379: swap
      // 37a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 37d: bipush 1
      // 37e: swap
      // 37f: aastore
      // 380: dup_x2
      // 381: dup_x2
      // 382: pop
      // 383: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 386: bipush 0
      // 387: swap
      // 388: aastore
      // 389: invokevirtual a/nR.i ([Ljava/lang/Object;)V
      // 38c: aload 42
      // 38e: lload 4
      // 390: lconst_1
      // 391: lcmp
      // 392: ifle d76
      // 395: aload 0
      // 396: getfield a/nR.T [F
      // 399: iload 43
      // 39b: sipush 4582
      // 39e: ldc2_w 2683132029641118385
      // 3a1: lload 4
      // 3a3: lxor
      // 3a4: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: imul
      // 3aa: bipush 2
      // 3ab: iadd
      // 3ac: faload
      // 3ad: fstore 45
      // 3af: aload 0
      // 3b0: getfield a/nR.LC La/aV;
      // 3b3: aload 0
      // 3b4: getfield a/nR.Lq La/CJ9;
      // 3b7: aload 0
      // 3b8: getfield a/nR.f [La/yG;
      // 3bb: iload 43
      // 3bd: aaload
      // 3be: aload 0
      // 3bf: getfield a/nR.Lo [La/CNw;
      // 3c2: iload 43
      // 3c4: aaload
      // 3c5: fload 45
      // 3c7: f2d
      // 3c8: aload 0
      // 3c9: getfield a/nR.L3 La/iC;
      // 3cc: aload 0
      // 3cd: getfield a/nR.g [La/tQ;
      // 3d0: iload 43
      // 3d2: aaload
      // 3d3: invokevirtual a/aV.S (La/CJ9;La/yG;La/CNw;DLa/iC;La/tQ;)V
      // 3d6: aload 0
      // 3d7: iload 43
      // 3d9: aload 0
      // 3da: getfield a/nR.f [La/yG;
      // 3dd: iload 43
      // 3df: aaload
      // 3e0: lload 18
      // 3e2: dup2_x1
      // 3e3: pop2
      // 3e4: fload 45
      // 3e6: bipush 4
      // 3e7: anewarray 4
      // 3ea: dup_x1
      // 3eb: swap
      // 3ec: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3ef: bipush 3
      // 3f0: swap
      // 3f1: aastore
      // 3f2: dup_x1
      // 3f3: swap
      // 3f4: bipush 2
      // 3f5: swap
      // 3f6: aastore
      // 3f7: dup_x2
      // 3f8: dup_x2
      // 3f9: pop
      // 3fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3fd: bipush 1
      // 3fe: swap
      // 3ff: aastore
      // 400: dup_x1
      // 401: swap
      // 402: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 405: bipush 0
      // 406: swap
      // 407: aastore
      // 408: invokevirtual a/nR.C ([Ljava/lang/Object;)V
      // 40b: ifnull d71
      // 40e: iload 44
      // 410: goto 41e
      // 413: ldc2_w 2173407438559493974
      // 416: lload 4
      // 418: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: athrow
      // 41e: aload 42
      // 420: lload 4
      // 422: lconst_0
      // 423: lcmp
      // 424: iflt 4b9
      // 427: ifnonnull 4b7
      // 42a: bipush 4
      // 42b: if_icmpne 4a7
      // 42e: goto 43c
      // 431: ldc2_w 2173407438559493974
      // 434: lload 4
      // 436: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43b: athrow
      // 43c: aload 0
      // 43d: lload 12
      // 43f: iload 43
      // 441: bipush 2
      // 442: anewarray 4
      // 445: dup_x1
      // 446: swap
      // 447: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 44a: bipush 1
      // 44b: swap
      // 44c: aastore
      // 44d: dup_x2
      // 44e: dup_x2
      // 44f: pop
      // 450: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 453: bipush 0
      // 454: swap
      // 455: aastore
      // 456: invokevirtual a/nR.S ([Ljava/lang/Object;)V
      // 459: lconst_0
      // 45a: lload 4
      // 45c: lcmp
      // 45d: ifgt d74
      // 460: aload 42
      // 462: aload 0
      // 463: iload 43
      // 465: aload 0
      // 466: getfield a/nR.f [La/yG;
      // 469: iload 43
      // 46b: aaload
      // 46c: lload 18
      // 46e: dup2_x1
      // 46f: pop2
      // 470: fconst_0
      // 471: bipush 4
      // 472: anewarray 4
      // 475: dup_x1
      // 476: swap
      // 477: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 47a: bipush 3
      // 47b: swap
      // 47c: aastore
      // 47d: dup_x1
      // 47e: swap
      // 47f: bipush 2
      // 480: swap
      // 481: aastore
      // 482: dup_x2
      // 483: dup_x2
      // 484: pop
      // 485: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 488: bipush 1
      // 489: swap
      // 48a: aastore
      // 48b: dup_x1
      // 48c: swap
      // 48d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 490: bipush 0
      // 491: swap
      // 492: aastore
      // 493: invokevirtual a/nR.C ([Ljava/lang/Object;)V
      // 496: ifnull d71
      // 499: goto 4a7
      // 49c: ldc2_w 2173407438559493974
      // 49f: lload 4
      // 4a1: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: athrow
      // 4a7: iload 44
      // 4a9: goto 4b7
      // 4ac: ldc2_w 2173407438559493974
      // 4af: lload 4
      // 4b1: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b6: athrow
      // 4b7: aload 42
      // 4b9: lload 4
      // 4bb: lconst_1
      // 4bc: lcmp
      // 4bd: iflt 77d
      // 4c0: ifnonnull 77b
      // 4c3: sipush 18440
      // 4c6: ldc2_w 6263400867900328794
      // 4c9: lload 4
      // 4cb: lxor
      // 4cc: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d1: if_icmpne 76b
      // 4d4: goto 4e2
      // 4d7: ldc2_w 2173407438559493974
      // 4da: lload 4
      // 4dc: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e1: athrow
      // 4e2: aload 0
      // 4e3: iload 43
      // 4e5: lload 32
      // 4e7: bipush 2
      // 4e8: anewarray 4
      // 4eb: dup_x2
      // 4ec: dup_x2
      // 4ed: pop
      // 4ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f1: bipush 1
      // 4f2: swap
      // 4f3: aastore
      // 4f4: dup_x1
      // 4f5: swap
      // 4f6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4f9: bipush 0
      // 4fa: swap
      // 4fb: aastore
      // 4fc: invokevirtual a/nR.S ([Ljava/lang/Object;)Z
      // 4ff: lload 4
      // 501: lconst_0
      // 502: lcmp
      // 503: iflt 586
      // 506: aload 42
      // 508: ifnonnull 586
      // 50b: goto 519
      // 50e: ldc2_w 2173407438559493974
      // 511: lload 4
      // 513: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 518: athrow
      // 519: ifne 576
      // 51c: goto 52a
      // 51f: ldc2_w 2173407438559493974
      // 522: lload 4
      // 524: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 529: athrow
      // 52a: aload 0
      // 52b: lload 14
      // 52d: iload 43
      // 52f: iload 43
      // 531: bipush 1
      // 532: iadd
      // 533: lconst_1
      // 534: lload 4
      // 536: lcmp
      // 537: ifge 649
      // 53a: bipush 0
      // 53b: bipush 4
      // 53c: anewarray 4
      // 53f: dup_x1
      // 540: swap
      // 541: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 544: bipush 3
      // 545: swap
      // 546: aastore
      // 547: dup_x1
      // 548: swap
      // 549: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 54c: bipush 2
      // 54d: swap
      // 54e: aastore
      // 54f: dup_x1
      // 550: swap
      // 551: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 554: bipush 1
      // 555: swap
      // 556: aastore
      // 557: dup_x2
      // 558: dup_x2
      // 559: pop
      // 55a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 55d: bipush 0
      // 55e: swap
      // 55f: aastore
      // 560: invokevirtual a/nR.v ([Ljava/lang/Object;)V
      // 563: aload 42
      // 565: ifnull 643
      // 568: goto 576
      // 56b: ldc2_w 2173407438559493974
      // 56e: lload 4
      // 570: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 575: athrow
      // 576: iload 43
      // 578: goto 586
      // 57b: ldc2_w 2173407438559493974
      // 57e: lload 4
      // 580: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 585: athrow
      // 586: aload 42
      // 588: ifnonnull 5dd
      // 58b: iload 3
      // 58c: if_icmpeq 5e0
      // 58f: goto 59d
      // 592: ldc2_w 2173407438559493974
      // 595: lload 4
      // 597: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59c: athrow
      // 59d: aload 0
      // 59e: aload 42
      // 5a0: ifnonnull 661
      // 5a3: goto 5b1
      // 5a6: ldc2_w 2173407438559493974
      // 5a9: lload 4
      // 5ab: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b0: athrow
      // 5b1: iload 43
      // 5b3: bipush 1
      // 5b4: isub
      // 5b5: lload 32
      // 5b7: bipush 2
      // 5b8: anewarray 4
      // 5bb: dup_x2
      // 5bc: dup_x2
      // 5bd: pop
      // 5be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5c1: bipush 1
      // 5c2: swap
      // 5c3: aastore
      // 5c4: dup_x1
      // 5c5: swap
      // 5c6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5c9: bipush 0
      // 5ca: swap
      // 5cb: aastore
      // 5cc: invokevirtual a/nR.S ([Ljava/lang/Object;)Z
      // 5cf: goto 5dd
      // 5d2: ldc2_w 2173407438559493974
      // 5d5: lload 4
      // 5d7: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5dc: athrow
      // 5dd: ifne 643
      // 5e0: aload 0
      // 5e1: lload 14
      // 5e3: iload 43
      // 5e5: aload 0
      // 5e6: lload 22
      // 5e8: iload 43
      // 5ea: iload 7
      // 5ec: bipush 3
      // 5ed: anewarray 4
      // 5f0: dup_x1
      // 5f1: swap
      // 5f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5f5: bipush 2
      // 5f6: swap
      // 5f7: aastore
      // 5f8: dup_x1
      // 5f9: swap
      // 5fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5fd: bipush 1
      // 5fe: swap
      // 5ff: aastore
      // 600: dup_x2
      // 601: dup_x2
      // 602: pop
      // 603: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 606: bipush 0
      // 607: swap
      // 608: aastore
      // 609: invokevirtual a/nR.b ([Ljava/lang/Object;)I
      // 60c: bipush 0
      // 60d: bipush 4
      // 60e: anewarray 4
      // 611: dup_x1
      // 612: swap
      // 613: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 616: bipush 3
      // 617: swap
      // 618: aastore
      // 619: dup_x1
      // 61a: swap
      // 61b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 61e: bipush 2
      // 61f: swap
      // 620: aastore
      // 621: dup_x1
      // 622: swap
      // 623: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 626: bipush 1
      // 627: swap
      // 628: aastore
      // 629: dup_x2
      // 62a: dup_x2
      // 62b: pop
      // 62c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 62f: bipush 0
      // 630: swap
      // 631: aastore
      // 632: invokevirtual a/nR.v ([Ljava/lang/Object;)V
      // 635: goto 643
      // 638: ldc2_w 2173407438559493974
      // 63b: lload 4
      // 63d: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 642: athrow
      // 643: aload 0
      // 644: lload 16
      // 646: iload 43
      // 648: bipush 2
      // 649: anewarray 4
      // 64c: dup_x1
      // 64d: swap
      // 64e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 651: bipush 1
      // 652: swap
      // 653: aastore
      // 654: dup_x2
      // 655: dup_x2
      // 656: pop
      // 657: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 65a: bipush 0
      // 65b: swap
      // 65c: aastore
      // 65d: invokevirtual a/nR.i ([Ljava/lang/Object;)V
      // 660: aload 0
      // 661: getfield a/nR.Ly La/Qr;
      // 664: lload 28
      // 666: bipush 1
      // 667: anewarray 4
      // 66a: dup_x2
      // 66b: dup_x2
      // 66c: pop
      // 66d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 670: bipush 0
      // 671: swap
      // 672: aastore
      // 673: invokevirtual a/Qr.I ([Ljava/lang/Object;)La/rq;
      // 676: astore 45
      // 678: lconst_0
      // 679: lload 4
      // 67b: lcmp
      // 67c: ifgt 6b1
      // 67f: aload 45
      // 681: ifnull 6b1
      // 684: aload 0
      // 685: getfield a/nR.LC La/aV;
      // 688: aload 0
      // 689: getfield a/nR.Lq La/CJ9;
      // 68c: aload 0
      // 68d: getfield a/nR.f [La/yG;
      // 690: iload 43
      // 692: aaload
      // 693: aload 45
      // 695: aload 0
      // 696: getfield a/nR.L3 La/iC;
      // 699: aload 0
      // 69a: getfield a/nR.g [La/tQ;
      // 69d: iload 43
      // 69f: aaload
      // 6a0: invokevirtual a/aV.R (La/CJ9;La/yG;La/rq;La/iC;La/tQ;)V
      // 6a3: goto 6b1
      // 6a6: ldc2_w 2173407438559493974
      // 6a9: lload 4
      // 6ab: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b0: athrow
      // 6b1: aload 0
      // 6b2: lload 4
      // 6b4: lconst_0
      // 6b5: lcmp
      // 6b6: ifle 72c
      // 6b9: aload 42
      // 6bb: ifnonnull 72c
      // 6be: getfield a/nR.T [F
      // 6c1: iload 43
      // 6c3: sipush 4582
      // 6c6: ldc2_w 2683132029641118385
      // 6c9: lload 4
      // 6cb: lxor
      // 6cc: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d1: imul
      // 6d2: bipush 2
      // 6d3: iadd
      // 6d4: faload
      // 6d5: fconst_0
      // 6d6: fcmpl
      // 6d7: ifle 72b
      // 6da: goto 6e8
      // 6dd: ldc2_w 2173407438559493974
      // 6e0: lload 4
      // 6e2: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e7: athrow
      // 6e8: aload 0
      // 6e9: getfield a/nR.LC La/aV;
      // 6ec: aload 0
      // 6ed: getfield a/nR.Lq La/CJ9;
      // 6f0: aload 0
      // 6f1: getfield a/nR.f [La/yG;
      // 6f4: iload 43
      // 6f6: aaload
      // 6f7: aload 0
      // 6f8: getfield a/nR.Ly La/Qr;
      // 6fb: lload 30
      // 6fd: bipush 1
      // 6fe: anewarray 4
      // 701: dup_x2
      // 702: dup_x2
      // 703: pop
      // 704: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 707: bipush 0
      // 708: swap
      // 709: aastore
      // 70a: invokevirtual a/Qr.O ([Ljava/lang/Object;)La/CNw;
      // 70d: aload 0
      // 70e: getfield a/nR.L3 La/iC;
      // 711: dconst_0
      // 712: aload 0
      // 713: getfield a/nR.g [La/tQ;
      // 716: iload 43
      // 718: aaload
      // 719: invokevirtual a/aV.J (La/CJ9;La/yG;La/CNw;La/iC;DLa/tQ;)Z
      // 71c: pop
      // 71d: goto 72b
      // 720: ldc2_w 2173407438559493974
      // 723: lload 4
      // 725: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72a: athrow
      // 72b: aload 0
      // 72c: iload 43
      // 72e: aload 0
      // 72f: getfield a/nR.f [La/yG;
      // 732: iload 43
      // 734: aaload
      // 735: lload 18
      // 737: dup2_x1
      // 738: pop2
      // 739: fconst_0
      // 73a: bipush 4
      // 73b: anewarray 4
      // 73e: dup_x1
      // 73f: swap
      // 740: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 743: bipush 3
      // 744: swap
      // 745: aastore
      // 746: dup_x1
      // 747: swap
      // 748: bipush 2
      // 749: swap
      // 74a: aastore
      // 74b: dup_x2
      // 74c: dup_x2
      // 74d: pop
      // 74e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 751: bipush 1
      // 752: swap
      // 753: aastore
      // 754: dup_x1
      // 755: swap
      // 756: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 759: bipush 0
      // 75a: swap
      // 75b: aastore
      // 75c: invokevirtual a/nR.C ([Ljava/lang/Object;)V
      // 75f: lload 4
      // 761: lconst_1
      // 762: lcmp
      // 763: iflt d74
      // 766: aload 42
      // 768: ifnull d71
      // 76b: iload 44
      // 76d: goto 77b
      // 770: ldc2_w 2173407438559493974
      // 773: lload 4
      // 775: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77a: athrow
      // 77b: aload 42
      // 77d: lconst_0
      // 77e: lload 4
      // 780: lcmp
      // 781: ifgt 85a
      // 784: ifnonnull 858
      // 787: sipush 23046
      // 78a: ldc2_w 7651961222971300219
      // 78d: lload 4
      // 78f: lxor
      // 790: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 795: if_icmpne 848
      // 798: goto 7a6
      // 79b: ldc2_w 2173407438559493974
      // 79e: lload 4
      // 7a0: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a5: athrow
      // 7a6: aload 0
      // 7a7: lload 16
      // 7a9: iload 43
      // 7ab: bipush 2
      // 7ac: anewarray 4
      // 7af: dup_x1
      // 7b0: swap
      // 7b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7b4: bipush 1
      // 7b5: swap
      // 7b6: aastore
      // 7b7: dup_x2
      // 7b8: dup_x2
      // 7b9: pop
      // 7ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7bd: bipush 0
      // 7be: swap
      // 7bf: aastore
      // 7c0: invokevirtual a/nR.i ([Ljava/lang/Object;)V
      // 7c3: aload 42
      // 7c5: aload 0
      // 7c6: getfield a/nR.LC La/aV;
      // 7c9: aload 0
      // 7ca: getfield a/nR.Lq La/CJ9;
      // 7cd: aload 0
      // 7ce: getfield a/nR.f [La/yG;
      // 7d1: iload 43
      // 7d3: aaload
      // 7d4: aload 0
      // 7d5: getfield a/nR.Ly La/Qr;
      // 7d8: lload 24
      // 7da: bipush 1
      // 7db: anewarray 4
      // 7de: dup_x2
      // 7df: dup_x2
      // 7e0: pop
      // 7e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7e4: bipush 0
      // 7e5: swap
      // 7e6: aastore
      // 7e7: invokevirtual a/Qr.l ([Ljava/lang/Object;)La/CNw;
      // 7ea: aload 0
      // 7eb: getfield a/nR.L3 La/iC;
      // 7ee: dconst_0
      // 7ef: aload 0
      // 7f0: getfield a/nR.g [La/tQ;
      // 7f3: iload 43
      // 7f5: aaload
      // 7f6: invokevirtual a/aV.J (La/CJ9;La/yG;La/CNw;La/iC;DLa/tQ;)Z
      // 7f9: pop
      // 7fa: ldc2_w -6507219498924867418
      // 7fd: lload 4
      // 7ff: lcmp
      // 800: ifgt d76
      // 803: aload 0
      // 804: iload 43
      // 806: aload 0
      // 807: getfield a/nR.f [La/yG;
      // 80a: iload 43
      // 80c: aaload
      // 80d: lload 18
      // 80f: dup2_x1
      // 810: pop2
      // 811: fconst_0
      // 812: bipush 4
      // 813: anewarray 4
      // 816: dup_x1
      // 817: swap
      // 818: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 81b: bipush 3
      // 81c: swap
      // 81d: aastore
      // 81e: dup_x1
      // 81f: swap
      // 820: bipush 2
      // 821: swap
      // 822: aastore
      // 823: dup_x2
      // 824: dup_x2
      // 825: pop
      // 826: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 829: bipush 1
      // 82a: swap
      // 82b: aastore
      // 82c: dup_x1
      // 82d: swap
      // 82e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 831: bipush 0
      // 832: swap
      // 833: aastore
      // 834: invokevirtual a/nR.C ([Ljava/lang/Object;)V
      // 837: ifnull d71
      // 83a: goto 848
      // 83d: ldc2_w 2173407438559493974
      // 840: lload 4
      // 842: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 847: athrow
      // 848: iload 44
      // 84a: goto 858
      // 84d: ldc2_w 2173407438559493974
      // 850: lload 4
      // 852: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 857: athrow
      // 858: aload 42
      // 85a: lconst_0
      // 85b: lload 4
      // 85d: lcmp
      // 85e: ifgt 99e
      // 861: ifnonnull 99c
      // 864: sipush 7886
      // 867: ldc2_w 3493467943401938324
      // 86a: lload 4
      // 86c: lxor
      // 86d: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 872: if_icmpne 98c
      // 875: goto 883
      // 878: ldc2_w 2173407438559493974
      // 87b: lload 4
      // 87d: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 882: athrow
      // 883: aload 0
      // 884: lload 14
      // 886: iload 43
      // 888: iload 43
      // 88a: bipush 1
      // 88b: iadd
      // 88c: bipush 1
      // 88d: bipush 4
      // 88e: anewarray 4
      // 891: dup_x1
      // 892: swap
      // 893: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 896: bipush 3
      // 897: swap
      // 898: aastore
      // 899: dup_x1
      // 89a: swap
      // 89b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 89e: bipush 2
      // 89f: swap
      // 8a0: aastore
      // 8a1: dup_x1
      // 8a2: swap
      // 8a3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8a6: bipush 1
      // 8a7: swap
      // 8a8: aastore
      // 8a9: dup_x2
      // 8aa: dup_x2
      // 8ab: pop
      // 8ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8af: bipush 0
      // 8b0: swap
      // 8b1: aastore
      // 8b2: invokevirtual a/nR.v ([Ljava/lang/Object;)V
      // 8b5: aload 42
      // 8b7: aload 0
      // 8b8: lload 16
      // 8ba: iload 43
      // 8bc: bipush 2
      // 8bd: anewarray 4
      // 8c0: dup_x1
      // 8c1: swap
      // 8c2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8c5: bipush 1
      // 8c6: swap
      // 8c7: aastore
      // 8c8: dup_x2
      // 8c9: dup_x2
      // 8ca: pop
      // 8cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8ce: bipush 0
      // 8cf: swap
      // 8d0: aastore
      // 8d1: invokevirtual a/nR.i ([Ljava/lang/Object;)V
      // 8d4: aload 0
      // 8d5: getfield a/nR.Ly La/Qr;
      // 8d8: lload 34
      // 8da: bipush 1
      // 8db: anewarray 4
      // 8de: dup_x2
      // 8df: dup_x2
      // 8e0: pop
      // 8e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8e4: bipush 0
      // 8e5: swap
      // 8e6: aastore
      // 8e7: invokevirtual a/Qr.d ([Ljava/lang/Object;)La/rq;
      // 8ea: astore 45
      // 8ec: lload 4
      // 8ee: lconst_0
      // 8ef: lcmp
      // 8f0: ifle 982
      // 8f3: ifnonnull 980
      // 8f6: aload 45
      // 8f8: ifnull 94c
      // 8fb: goto 909
      // 8fe: ldc2_w 2173407438559493974
      // 901: lload 4
      // 903: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 908: athrow
      // 909: aload 0
      // 90a: getfield a/nR.LC La/aV;
      // 90d: aload 0
      // 90e: getfield a/nR.Lq La/CJ9;
      // 911: aload 0
      // 912: getfield a/nR.f [La/yG;
      // 915: iload 43
      // 917: aaload
      // 918: aload 0
      // 919: getfield a/nR.Ly La/Qr;
      // 91c: lload 10
      // 91e: bipush 1
      // 91f: anewarray 4
      // 922: dup_x2
      // 923: dup_x2
      // 924: pop
      // 925: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 928: bipush 0
      // 929: swap
      // 92a: aastore
      // 92b: invokevirtual a/Qr.O ([Ljava/lang/Object;)La/gD;
      // 92e: aload 45
      // 930: aload 0
      // 931: getfield a/nR.L3 La/iC;
      // 934: aload 0
      // 935: getfield a/nR.g [La/tQ;
      // 938: iload 43
      // 93a: aaload
      // 93b: invokevirtual a/aV.E (La/CJ9;La/yG;La/gD;La/rq;La/iC;La/tQ;)V
      // 93e: goto 94c
      // 941: ldc2_w 2173407438559493974
      // 944: lload 4
      // 946: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94b: athrow
      // 94c: aload 0
      // 94d: iload 43
      // 94f: aload 0
      // 950: getfield a/nR.f [La/yG;
      // 953: iload 43
      // 955: aaload
      // 956: lload 18
      // 958: dup2_x1
      // 959: pop2
      // 95a: fconst_0
      // 95b: bipush 4
      // 95c: anewarray 4
      // 95f: dup_x1
      // 960: swap
      // 961: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 964: bipush 3
      // 965: swap
      // 966: aastore
      // 967: dup_x1
      // 968: swap
      // 969: bipush 2
      // 96a: swap
      // 96b: aastore
      // 96c: dup_x2
      // 96d: dup_x2
      // 96e: pop
      // 96f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 972: bipush 1
      // 973: swap
      // 974: aastore
      // 975: dup_x1
      // 976: swap
      // 977: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 97a: bipush 0
      // 97b: swap
      // 97c: aastore
      // 97d: invokevirtual a/nR.C ([Ljava/lang/Object;)V
      // 980: aload 42
      // 982: lconst_1
      // 983: lload 4
      // 985: lcmp
      // 986: ifgt d76
      // 989: ifnull d71
      // 98c: iload 44
      // 98e: goto 99c
      // 991: ldc2_w 2173407438559493974
      // 994: lload 4
      // 996: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99b: athrow
      // 99c: aload 42
      // 99e: lload 4
      // 9a0: lconst_0
      // 9a1: lcmp
      // 9a2: iflt a7c
      // 9a5: ifnonnull a7a
      // 9a8: bipush 5
      // 9a9: if_icmpne a6a
      // 9ac: goto 9ba
      // 9af: ldc2_w 2173407438559493974
      // 9b2: lload 4
      // 9b4: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b9: athrow
      // 9ba: aload 0
      // 9bb: lload 16
      // 9bd: iload 43
      // 9bf: bipush 2
      // 9c0: anewarray 4
      // 9c3: dup_x1
      // 9c4: swap
      // 9c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9c8: bipush 1
      // 9c9: swap
      // 9ca: aastore
      // 9cb: dup_x2
      // 9cc: dup_x2
      // 9cd: pop
      // 9ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9d1: bipush 0
      // 9d2: swap
      // 9d3: aastore
      // 9d4: invokevirtual a/nR.i ([Ljava/lang/Object;)V
      // 9d7: aload 42
      // 9d9: lload 4
      // 9db: lconst_0
      // 9dc: lcmp
      // 9dd: iflt d76
      // 9e0: iload 43
      // 9e2: bipush 4
      // 9e3: imul
      // 9e4: istore 45
      // 9e6: aload 0
      // 9e7: getfield a/nR.LC La/aV;
      // 9ea: aload 0
      // 9eb: getfield a/nR.Lq La/CJ9;
      // 9ee: aload 0
      // 9ef: getfield a/nR.f [La/yG;
      // 9f2: iload 43
      // 9f4: aaload
      // 9f5: aload 0
      // 9f6: getfield a/nR.Lh [La/yZ;
      // 9f9: iload 43
      // 9fb: aaload
      // 9fc: aload 0
      // 9fd: getfield a/nR.F [F
      // a00: iload 45
      // a02: faload
      // a03: aload 0
      // a04: getfield a/nR.F [F
      // a07: iload 45
      // a09: bipush 1
      // a0a: iadd
      // a0b: faload
      // a0c: aload 0
      // a0d: getfield a/nR.F [F
      // a10: iload 45
      // a12: bipush 2
      // a13: iadd
      // a14: faload
      // a15: aload 0
      // a16: getfield a/nR.F [F
      // a19: iload 45
      // a1b: bipush 3
      // a1c: iadd
      // a1d: faload
      // a1e: aload 0
      // a1f: getfield a/nR.H [I
      // a22: iload 43
      // a24: iaload
      // a25: aload 0
      // a26: getfield a/nR.L3 La/iC;
      // a29: aload 0
      // a2a: getfield a/nR.g [La/tQ;
      // a2d: iload 43
      // a2f: aaload
      // a30: invokevirtual a/aV.C (La/CJ9;La/yG;La/yZ;FFFFILa/iC;La/tQ;)V
      // a33: aload 0
      // a34: iload 43
      // a36: aload 0
      // a37: getfield a/nR.f [La/yG;
      // a3a: iload 43
      // a3c: aaload
      // a3d: lload 18
      // a3f: dup2_x1
      // a40: pop2
      // a41: fconst_0
      // a42: bipush 4
      // a43: anewarray 4
      // a46: dup_x1
      // a47: swap
      // a48: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // a4b: bipush 3
      // a4c: swap
      // a4d: aastore
      // a4e: dup_x1
      // a4f: swap
      // a50: bipush 2
      // a51: swap
      // a52: aastore
      // a53: dup_x2
      // a54: dup_x2
      // a55: pop
      // a56: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a59: bipush 1
      // a5a: swap
      // a5b: aastore
      // a5c: dup_x1
      // a5d: swap
      // a5e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a61: bipush 0
      // a62: swap
      // a63: aastore
      // a64: invokevirtual a/nR.C ([Ljava/lang/Object;)V
      // a67: ifnull d71
      // a6a: iload 44
      // a6c: goto a7a
      // a6f: ldc2_w 2173407438559493974
      // a72: lload 4
      // a74: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a79: athrow
      // a7a: aload 42
      // a7c: lconst_1
      // a7d: lload 4
      // a7f: lcmp
      // a80: ifge bb0
      // a83: ifnonnull bae
      // a86: sipush 6669
      // a89: ldc2_w 5047812644972353868
      // a8c: lload 4
      // a8e: lxor
      // a8f: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a94: if_icmpne b9e
      // a97: goto aa5
      // a9a: ldc2_w 2173407438559493974
      // a9d: lload 4
      // a9f: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa4: athrow
      // aa5: aload 0
      // aa6: getfield a/nR.Lq La/CJ9;
      // aa9: invokevirtual a/CJ9.Y ()V
      // aac: aload 42
      // aae: aload 0
      // aaf: lload 16
      // ab1: iload 43
      // ab3: bipush 2
      // ab4: anewarray 4
      // ab7: dup_x1
      // ab8: swap
      // ab9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // abc: bipush 1
      // abd: swap
      // abe: aastore
      // abf: dup_x2
      // ac0: dup_x2
      // ac1: pop
      // ac2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ac5: bipush 0
      // ac6: swap
      // ac7: aastore
      // ac8: invokevirtual a/nR.i ([Ljava/lang/Object;)V
      // acb: lload 4
      // acd: ldc2_w -6419616137774586480
      // ad0: lcmp
      // ad1: iflt d76
      // ad4: aload 0
      // ad5: getfield a/nR.f [La/yG;
      // ad8: iload 43
      // ada: aaload
      // adb: aconst_null
      // adc: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // adf: checkcast a/yG
      // ae2: astore 45
      // ae4: aload 0
      // ae5: getfield a/nR.l [La/Tf;
      // ae8: iload 43
      // aea: aaload
      // aeb: aconst_null
      // aec: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // aef: checkcast a/Tf
      // af2: astore 46
      // af4: aload 0
      // af5: getfield a/nR.b La/Q1;
      // af8: aload 46
      // afa: aload 45
      // afc: invokevirtual a/yG.jw ()D
      // aff: d2f
      // b00: aload 45
      // b02: invokevirtual a/yG.jC ()D
      // b05: d2f
      // b06: aload 0
      // b07: iload 43
      // b09: lload 26
      // b0b: bipush 2
      // b0c: anewarray 4
      // b0f: dup_x2
      // b10: dup_x2
      // b11: pop
      // b12: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b15: bipush 1
      // b16: swap
      // b17: aastore
      // b18: dup_x1
      // b19: swap
      // b1a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // b1d: bipush 0
      // b1e: swap
      // b1f: aastore
      // b20: invokevirtual a/nR.N ([Ljava/lang/Object;)La/Gz;
      // b23: bipush 4
      // b24: anewarray 4
      // b27: dup_x1
      // b28: swap
      // b29: bipush 3
      // b2a: swap
      // b2b: aastore
      // b2c: dup_x1
      // b2d: swap
      // b2e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // b31: bipush 2
      // b32: swap
      // b33: aastore
      // b34: dup_x1
      // b35: swap
      // b36: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // b39: bipush 1
      // b3a: swap
      // b3b: aastore
      // b3c: dup_x1
      // b3d: swap
      // b3e: bipush 0
      // b3f: swap
      // b40: aastore
      // b41: invokevirtual a/Q1.K ([Ljava/lang/Object;)V
      // b44: aload 0
      // b45: aload 0
      // b46: getfield a/nR.g [La/tQ;
      // b49: iload 43
      // b4b: aaload
      // b4c: lload 38
      // b4e: dup2_x1
      // b4f: pop2
      // b50: aload 0
      // b51: getfield a/nR.b La/Q1;
      // b54: bipush 3
      // b55: anewarray 4
      // b58: dup_x1
      // b59: swap
      // b5a: bipush 2
      // b5b: swap
      // b5c: aastore
      // b5d: dup_x1
      // b5e: swap
      // b5f: bipush 1
      // b60: swap
      // b61: aastore
      // b62: dup_x2
      // b63: dup_x2
      // b64: pop
      // b65: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b68: bipush 0
      // b69: swap
      // b6a: aastore
      // b6b: invokevirtual a/nR.c ([Ljava/lang/Object;)V
      // b6e: aload 0
      // b6f: iload 43
      // b71: lload 18
      // b73: aload 45
      // b75: fconst_0
      // b76: bipush 4
      // b77: anewarray 4
      // b7a: dup_x1
      // b7b: swap
      // b7c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // b7f: bipush 3
      // b80: swap
      // b81: aastore
      // b82: dup_x1
      // b83: swap
      // b84: bipush 2
      // b85: swap
      // b86: aastore
      // b87: dup_x2
      // b88: dup_x2
      // b89: pop
      // b8a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b8d: bipush 1
      // b8e: swap
      // b8f: aastore
      // b90: dup_x1
      // b91: swap
      // b92: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // b95: bipush 0
      // b96: swap
      // b97: aastore
      // b98: invokevirtual a/nR.C ([Ljava/lang/Object;)V
      // b9b: ifnull d71
      // b9e: iload 44
      // ba0: goto bae
      // ba3: ldc2_w 2173407438559493974
      // ba6: lload 4
      // ba8: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bad: athrow
      // bae: aload 42
      // bb0: ifnonnull be2
      // bb3: sipush 4582
      // bb6: ldc2_w 2683132029641118385
      // bb9: lload 4
      // bbb: lxor
      // bbc: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc1: if_icmpeq bf3
      // bc4: goto bd2
      // bc7: ldc2_w 2173407438559493974
      // bca: lload 4
      // bcc: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd1: athrow
      // bd2: iload 44
      // bd4: goto be2
      // bd7: ldc2_w 2173407438559493974
      // bda: lload 4
      // bdc: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be1: athrow
      // be2: sipush 19510
      // be5: ldc2_w 814678224777776995
      // be8: lload 4
      // bea: lxor
      // beb: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf0: if_icmpne d71
      // bf3: aload 0
      // bf4: getfield a/nR.Lq La/CJ9;
      // bf7: invokevirtual a/CJ9.Y ()V
      // bfa: aload 0
      // bfb: lload 16
      // bfd: iload 43
      // bff: bipush 2
      // c00: anewarray 4
      // c03: dup_x1
      // c04: swap
      // c05: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c08: bipush 1
      // c09: swap
      // c0a: aastore
      // c0b: dup_x2
      // c0c: dup_x2
      // c0d: pop
      // c0e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c11: bipush 0
      // c12: swap
      // c13: aastore
      // c14: invokevirtual a/nR.i ([Ljava/lang/Object;)V
      // c17: aload 0
      // c18: getfield a/nR.L [La/cV;
      // c1b: iload 43
      // c1d: aaload
      // c1e: aconst_null
      // c1f: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // c22: checkcast a/cV
      // c25: astore 45
      // c27: aload 0
      // c28: getfield a/nR.Lt La/mW;
      // c2b: aload 45
      // c2d: aload 0
      // c2e: getfield a/nR.Lo [La/CNw;
      // c31: iload 43
      // c33: aaload
      // c34: invokevirtual a/CNw.O ()La/pD;
      // c37: aload 0
      // c38: getfield a/nR.T [F
      // c3b: iload 43
      // c3d: sipush 4582
      // c40: ldc2_w 2683132029641118385
      // c43: lload 4
      // c45: lxor
      // c46: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4b: imul
      // c4c: bipush 2
      // c4d: iadd
      // c4e: faload
      // c4f: iload 44
      // c51: aload 42
      // c53: ifnonnull c84
      // c56: sipush 19510
      // c59: ldc2_w 814678224777776995
      // c5c: lload 4
      // c5e: lxor
      // c5f: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c64: if_icmpne c87
      // c67: goto c75
      // c6a: ldc2_w 2173407438559493974
      // c6d: lload 4
      // c6f: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c74: athrow
      // c75: bipush 1
      // c76: goto c84
      // c79: ldc2_w 2173407438559493974
      // c7c: lload 4
      // c7e: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c83: athrow
      // c84: goto c88
      // c87: bipush 0
      // c88: aload 0
      // c89: iload 43
      // c8b: lload 26
      // c8d: bipush 2
      // c8e: anewarray 4
      // c91: dup_x2
      // c92: dup_x2
      // c93: pop
      // c94: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c97: bipush 1
      // c98: swap
      // c99: aastore
      // c9a: dup_x1
      // c9b: swap
      // c9c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // c9f: bipush 0
      // ca0: swap
      // ca1: aastore
      // ca2: invokevirtual a/nR.N ([Ljava/lang/Object;)La/Gz;
      // ca5: bipush 5
      // ca6: anewarray 4
      // ca9: dup_x1
      // caa: swap
      // cab: bipush 4
      // cac: swap
      // cad: aastore
      // cae: dup_x1
      // caf: swap
      // cb0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // cb3: bipush 3
      // cb4: swap
      // cb5: aastore
      // cb6: dup_x1
      // cb7: swap
      // cb8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // cbb: bipush 2
      // cbc: swap
      // cbd: aastore
      // cbe: dup_x1
      // cbf: swap
      // cc0: bipush 1
      // cc1: swap
      // cc2: aastore
      // cc3: dup_x1
      // cc4: swap
      // cc5: bipush 0
      // cc6: swap
      // cc7: aastore
      // cc8: invokevirtual a/mW.C ([Ljava/lang/Object;)V
      // ccb: aload 0
      // ccc: aload 0
      // ccd: getfield a/nR.g [La/tQ;
      // cd0: iload 43
      // cd2: aaload
      // cd3: lload 38
      // cd5: dup2_x1
      // cd6: pop2
      // cd7: aload 0
      // cd8: getfield a/nR.Lt La/mW;
      // cdb: bipush 3
      // cdc: anewarray 4
      // cdf: dup_x1
      // ce0: swap
      // ce1: bipush 2
      // ce2: swap
      // ce3: aastore
      // ce4: dup_x1
      // ce5: swap
      // ce6: bipush 1
      // ce7: swap
      // ce8: aastore
      // ce9: dup_x2
      // cea: dup_x2
      // ceb: pop
      // cec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cef: bipush 0
      // cf0: swap
      // cf1: aastore
      // cf2: invokevirtual a/nR.c ([Ljava/lang/Object;)V
      // cf5: aload 45
      // cf7: lload 20
      // cf9: bipush 1
      // cfa: anewarray 4
      // cfd: dup_x2
      // cfe: dup_x2
      // cff: pop
      // d00: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d03: bipush 0
      // d04: swap
      // d05: aastore
      // d06: invokevirtual a/cV.e ([Ljava/lang/Object;)La/ls;
      // d09: astore 46
      // d0b: aload 0
      // d0c: getfield a/nR.A La/iC;
      // d0f: fconst_1
      // d10: fconst_0
      // d11: fconst_0
      // d12: fconst_1
      // d13: aload 46
      // d15: invokevirtual a/ls.UO ()D
      // d18: d2f
      // d19: aload 46
      // d1b: invokevirtual a/ls.Ui ()D
      // d1e: d2f
      // d1f: invokevirtual a/iC.t (FFFFFF)La/iC;
      // d22: pop
      // d23: aload 0
      // d24: getfield a/nR.L3 La/iC;
      // d27: aload 0
      // d28: getfield a/nR.A La/iC;
      // d2b: invokevirtual a/iC.u (La/iC;)La/iC;
      // d2e: pop
      // d2f: aload 0
      // d30: lload 36
      // d32: iload 43
      // d34: aload 46
      // d36: invokevirtual a/ls.Y ()D
      // d39: d2f
      // d3a: aload 46
      // d3c: invokevirtual a/ls.U ()D
      // d3f: d2f
      // d40: fconst_0
      // d41: bipush 5
      // d42: anewarray 4
      // d45: dup_x1
      // d46: swap
      // d47: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d4a: bipush 4
      // d4b: swap
      // d4c: aastore
      // d4d: dup_x1
      // d4e: swap
      // d4f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d52: bipush 3
      // d53: swap
      // d54: aastore
      // d55: dup_x1
      // d56: swap
      // d57: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d5a: bipush 2
      // d5b: swap
      // d5c: aastore
      // d5d: dup_x1
      // d5e: swap
      // d5f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // d62: bipush 1
      // d63: swap
      // d64: aastore
      // d65: dup_x2
      // d66: dup_x2
      // d67: pop
      // d68: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d6b: bipush 0
      // d6c: swap
      // d6d: aastore
      // d6e: invokevirtual a/nR.r ([Ljava/lang/Object;)V
      // d71: iinc 43 1
      // d74: aload 42
      // d76: ifnull 0c5
      // d79: lload 4
      // d7b: ldc2_w 267811430051866151
      // d7e: lcmp
      // d7f: ifge 0d2
      // d82: return
      // try (122 -> 131): 132 java/lang/IllegalStateException
      // try (180 -> 188): 189 java/lang/IllegalStateException
      // try (202 -> 313): 314 java/lang/IllegalStateException
      // try (318 -> 325): 326 java/lang/IllegalStateException
      // try (387 -> 390): 391 java/lang/IllegalStateException
      // try (388 -> 397): 398 java/lang/IllegalStateException
      // try (395 -> 411): 411 java/lang/IllegalStateException
      // try (452 -> 459): 460 java/lang/IllegalStateException
      // try (464 -> 476): 477 java/lang/IllegalStateException
      // try (518 -> 578): 579 java/lang/IllegalStateException
      // try (583 -> 591): 592 java/lang/IllegalStateException
      // try (589 -> 658): 659 java/lang/IllegalStateException
      // try (596 -> 664): 665 java/lang/IllegalStateException
      // try (669 -> 681): 682 java/lang/IllegalStateException
      // try (675 -> 711): 712 java/lang/IllegalStateException
      // try (686 -> 717): 718 java/lang/IllegalStateException
      // try (716 -> 763): 764 java/lang/IllegalStateException
      // try (722 -> 769): 770 java/lang/IllegalStateException
      // try (774 -> 778): 779 java/lang/IllegalStateException
      // try (776 -> 786): 787 java/lang/IllegalStateException
      // try (783 -> 811): 812 java/lang/IllegalStateException
      // try (816 -> 875): 876 java/lang/IllegalStateException
      // try (917 -> 935): 936 java/lang/IllegalStateException
      // try (940 -> 961): 962 java/lang/IllegalStateException
      // try (947 -> 996): 997 java/lang/IllegalStateException
      // try (1002 -> 1045): 1046 java/lang/IllegalStateException
      // try (1050 -> 1062): 1063 java/lang/IllegalStateException
      // try (1056 -> 1159): 1160 java/lang/IllegalStateException
      // try (1067 -> 1165): 1166 java/lang/IllegalStateException
      // try (1170 -> 1182): 1183 java/lang/IllegalStateException
      // try (1260 -> 1263): 1264 java/lang/IllegalStateException
      // try (1261 -> 1297): 1298 java/lang/IllegalStateException
      // try (1339 -> 1346): 1347 java/lang/IllegalStateException
      // try (1351 -> 1359): 1360 java/lang/IllegalStateException
      // try (1392 -> 1476): 1477 java/lang/IllegalStateException
      // try (1481 -> 1493): 1494 java/lang/IllegalStateException
      // try (1541 -> 1658): 1659 java/lang/IllegalStateException
      // try (1663 -> 1671): 1672 java/lang/IllegalStateException
      // try (1665 -> 1677): 1678 java/lang/IllegalStateException
      // try (1718 -> 1747): 1748 java/lang/IllegalStateException
      // try (1741 -> 1753): 1754 java/lang/IllegalStateException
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
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 6
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/lang/Boolean
      // 01c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01f: istore 5
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast java/lang/Long
      // 027: invokevirtual java/lang/Long.longValue ()J
      // 02a: lstore 3
      // 02b: pop
      // 02c: getstatic a/nR.ab J
      // 02f: lload 3
      // 030: lxor
      // 031: lstore 3
      // 032: lload 3
      // 033: dup2
      // 034: ldc2_w 104801882346560
      // 037: lxor
      // 038: lstore 7
      // 03a: dup2
      // 03b: ldc2_w 16311715071825
      // 03e: lxor
      // 03f: lstore 9
      // 041: dup2
      // 042: ldc2_w 120558009110994
      // 045: lxor
      // 046: lstore 11
      // 048: dup2
      // 049: ldc2_w 30105432503854
      // 04c: lxor
      // 04d: lstore 13
      // 04f: dup2
      // 050: ldc2_w 115760575167553
      // 053: lxor
      // 054: lstore 15
      // 056: dup2
      // 057: ldc2_w 95889896043280
      // 05a: lxor
      // 05b: lstore 17
      // 05d: dup2
      // 05e: ldc2_w 36811330259942
      // 061: lxor
      // 062: lstore 19
      // 064: dup2
      // 065: ldc2_w 462839071875
      // 068: lxor
      // 069: lstore 21
      // 06b: dup2
      // 06c: ldc2_w 2092532073288
      // 06f: lxor
      // 070: lstore 23
      // 072: pop2
      // 073: ldc2_w -7572460432543033854
      // 076: lload 3
      // 077: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: astore 25
      // 07e: iload 5
      // 080: ifeq 094
      // 083: aload 0
      // 084: getfield a/nR.LS La/Fs;
      // 087: goto 098
      // 08a: ldc2_w -7572747080993589353
      // 08d: lload 3
      // 08e: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: aload 0
      // 095: getfield a/nR.LG La/Fs;
      // 098: astore 26
      // 09a: aload 0
      // 09b: getfield a/nR.M La/LB;
      // 09e: getstatic a/LB.m La/LB;
      // 0a1: if_acmpeq 1c2
      // 0a4: aload 26
      // 0a6: lload 13
      // 0a8: bipush 1
      // 0a9: anewarray 4
      // 0ac: dup_x2
      // 0ad: dup_x2
      // 0ae: pop
      // 0af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b2: bipush 0
      // 0b3: swap
      // 0b4: aastore
      // 0b5: invokevirtual a/Fs.v ([Ljava/lang/Object;)Z
      // 0b8: dup
      // 0b9: istore 35
      // 0bb: aload 25
      // 0bd: ifnonnull 10a
      // 0c0: ifne 0ed
      // 0c3: goto 0d0
      // 0c6: ldc2_w -7572747080993589353
      // 0c9: lload 3
      // 0ca: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: iload 35
      // 0d2: sipush 17170
      // 0d5: ldc2_w 6001676038481447080
      // 0d8: lload 3
      // 0d9: lxor
      // 0da: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: lload 3
      // 0e0: lconst_0
      // 0e1: lcmp
      // 0e2: ifle 0fc
      // 0e5: ixor
      // 0e6: istore 36
      // 0e8: aload 25
      // 0ea: ifnull 4a0
      // 0ed: iload 35
      // 0ef: sipush 7448
      // 0f2: ldc2_w 2902245542934206080
      // 0f5: lload 3
      // 0f6: lxor
      // 0f7: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ixor
      // 0fd: goto 10a
      // 100: ldc2_w -7572747080993589353
      // 103: lload 3
      // 104: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: istore 36
      // 10c: lload 3
      // 10d: lconst_0
      // 10e: lcmp
      // 10f: iflt 117
      // 112: aload 25
      // 114: ifnull 4a0
      // 117: iload 5
      // 119: dup
      // 11a: aload 25
      // 11c: ifnonnull 178
      // 11f: lload 3
      // 120: ldc2_w 6305742659875565280
      // 123: lcmp
      // 124: ifge 4b2
      // 127: goto 134
      // 12a: ldc2_w -7572747080993589353
      // 12d: lload 3
      // 12e: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: istore 35
      // 136: lload 3
      // 137: lconst_1
      // 138: lcmp
      // 139: ifle 15e
      // 13c: ifeq 15c
      // 13f: iload 35
      // 141: sipush 20450
      // 144: ldc2_w 4599040570088391783
      // 147: lload 3
      // 148: lxor
      // 149: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: lconst_0
      // 14f: lload 3
      // 150: lcmp
      // 151: ifge 4b2
      // 154: ixor
      // 155: istore 36
      // 157: aload 25
      // 159: ifnull 4a0
      // 15c: iload 35
      // 15e: sipush 13906
      // 161: ldc2_w 7501869279445712342
      // 164: lload 3
      // 165: lxor
      // 166: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: goto 178
      // 16e: ldc2_w -7572747080993589353
      // 171: lload 3
      // 172: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: ixor
      // 179: lload 3
      // 17a: lconst_0
      // 17b: lcmp
      // 17c: ifle 4b3
      // 17f: istore 36
      // 181: aload 25
      // 183: ifnull 4a0
      // 186: aload 0
      // 187: getfield a/nR.Ly La/Qr;
      // 18a: lload 17
      // 18c: bipush 1
      // 18d: anewarray 4
      // 190: dup_x2
      // 191: dup_x2
      // 192: pop
      // 193: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 196: bipush 0
      // 197: swap
      // 198: aastore
      // 199: invokevirtual a/Qr.d ([Ljava/lang/Object;)La/rq;
      // 19c: goto 1bf
      // 19f: ldc2_w -7572747080993589353
      // 1a2: lload 3
      // 1a3: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: aload 0
      // 1aa: getfield a/nR.Ly La/Qr;
      // 1ad: lload 7
      // 1af: bipush 1
      // 1b0: anewarray 4
      // 1b3: dup_x2
      // 1b4: dup_x2
      // 1b5: pop
      // 1b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b9: bipush 0
      // 1ba: swap
      // 1bb: aastore
      // 1bc: invokevirtual a/Qr.I ([Ljava/lang/Object;)La/rq;
      // 1bf: ifnonnull 1c3
      // 1c2: return
      // 1c3: aload 0
      // 1c4: getfield a/nR.Ly La/Qr;
      // 1c7: lload 15
      // 1c9: bipush 1
      // 1ca: anewarray 4
      // 1cd: dup_x2
      // 1ce: dup_x2
      // 1cf: pop
      // 1d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d3: bipush 0
      // 1d4: swap
      // 1d5: aastore
      // 1d6: invokevirtual a/Qr.H ([Ljava/lang/Object;)F
      // 1d9: invokestatic a/G6.B ()D
      // 1dc: d2f
      // 1dd: fdiv
      // 1de: fstore 27
      // 1e0: ldc_w Infinity
      // 1e3: fstore 28
      // 1e5: ldc_w Infinity
      // 1e8: fstore 29
      // 1ea: ldc_w -Infinity
      // 1ed: fstore 30
      // 1ef: ldc_w -Infinity
      // 1f2: fstore 31
      // 1f4: bipush 0
      // 1f5: istore 32
      // 1f7: iload 6
      // 1f9: istore 33
      // 1fb: iload 33
      // 1fd: iload 2
      // 1fe: if_icmpge 3af
      // 201: aload 0
      // 202: aload 25
      // 204: lconst_0
      // 205: lload 3
      // 206: lcmp
      // 207: ifge 3fe
      // 20a: ifnonnull 3dc
      // 20d: getfield a/nR.f [La/yG;
      // 210: iload 33
      // 212: aaload
      // 213: astore 34
      // 215: lconst_0
      // 216: lload 3
      // 217: lcmp
      // 218: ifgt 2b9
      // 21b: aload 25
      // 21d: ifnonnull 2b9
      // 220: aload 34
      // 222: ifnonnull 24a
      // 225: goto 232
      // 228: ldc2_w -7572747080993589353
      // 22b: lload 3
      // 22c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: athrow
      // 232: aload 25
      // 234: lconst_1
      // 235: lload 3
      // 236: lcmp
      // 237: ifge 3ac
      // 23a: ifnull 3a7
      // 23d: goto 24a
      // 240: ldc2_w -7572747080993589353
      // 243: lload 3
      // 244: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: athrow
      // 24a: aload 0
      // 24b: lload 19
      // 24d: iload 33
      // 24f: bipush 2
      // 250: anewarray 4
      // 253: dup_x1
      // 254: swap
      // 255: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 258: bipush 1
      // 259: swap
      // 25a: aastore
      // 25b: dup_x2
      // 25c: dup_x2
      // 25d: pop
      // 25e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 261: bipush 0
      // 262: swap
      // 263: aastore
      // 264: invokevirtual a/nR.i ([Ljava/lang/Object;)V
      // 267: lconst_0
      // 268: lload 3
      // 269: lcmp
      // 26a: ifgt 39c
      // 26d: aload 0
      // 26e: aload 25
      // 270: ifnonnull 328
      // 273: goto 280
      // 276: ldc2_w -7572747080993589353
      // 279: lload 3
      // 27a: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: athrow
      // 280: aload 34
      // 282: invokevirtual a/yG.jw ()D
      // 285: aload 34
      // 287: invokevirtual a/yG.jC ()D
      // 28a: fconst_0
      // 28b: bipush 3
      // 28c: anewarray 4
      // 28f: dup_x1
      // 290: swap
      // 291: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 294: bipush 2
      // 295: swap
      // 296: aastore
      // 297: dup_x2
      // 298: dup_x2
      // 299: pop
      // 29a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 29d: bipush 1
      // 29e: swap
      // 29f: aastore
      // 2a0: dup_x2
      // 2a1: dup_x2
      // 2a2: pop
      // 2a3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a6: bipush 0
      // 2a7: swap
      // 2a8: aastore
      // 2a9: invokevirtual a/nR.n ([Ljava/lang/Object;)V
      // 2ac: goto 2b9
      // 2af: ldc2_w -7572747080993589353
      // 2b2: lload 3
      // 2b3: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: athrow
      // 2b9: aload 0
      // 2ba: lload 3
      // 2bb: ldc2_w 5072807251506948547
      // 2be: lcmp
      // 2bf: ifgt 31b
      // 2c2: lload 23
      // 2c4: iload 33
      // 2c6: bipush 2
      // 2c7: anewarray 4
      // 2ca: dup_x1
      // 2cb: swap
      // 2cc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2cf: bipush 1
      // 2d0: swap
      // 2d1: aastore
      // 2d2: dup_x2
      // 2d3: dup_x2
      // 2d4: pop
      // 2d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d8: bipush 0
      // 2d9: swap
      // 2da: aastore
      // 2db: invokevirtual a/nR.C ([Ljava/lang/Object;)Z
      // 2de: ifne 2f9
      // 2e1: aload 25
      // 2e3: lconst_0
      // 2e4: lload 3
      // 2e5: lcmp
      // 2e6: ifgt 3ac
      // 2e9: ifnull 3a7
      // 2ec: goto 2f9
      // 2ef: ldc2_w -7572747080993589353
      // 2f2: lload 3
      // 2f3: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: athrow
      // 2f9: aload 0
      // 2fa: dup
      // 2fb: getfield a/nR.y F
      // 2fe: fload 27
      // 300: fsub
      // 301: putfield a/nR.y F
      // 304: aload 0
      // 305: dup
      // 306: getfield a/nR.p F
      // 309: fload 27
      // 30b: fsub
      // 30c: putfield a/nR.p F
      // 30f: aload 0
      // 310: dup
      // 311: getfield a/nR.Lu F
      // 314: fload 27
      // 316: fadd
      // 317: putfield a/nR.Lu F
      // 31a: aload 0
      // 31b: goto 328
      // 31e: ldc2_w -7572747080993589353
      // 321: lload 3
      // 322: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 327: athrow
      // 328: dup
      // 329: getfield a/nR.Lr F
      // 32c: fload 27
      // 32e: fadd
      // 32f: putfield a/nR.Lr F
      // 332: iload 32
      // 334: aload 26
      // 336: aload 0
      // 337: getfield a/nR.y F
      // 33a: aload 0
      // 33b: getfield a/nR.p F
      // 33e: aload 0
      // 33f: getfield a/nR.Lu F
      // 342: aload 0
      // 343: getfield a/nR.Lr F
      // 346: lload 21
      // 348: bipush 5
      // 349: anewarray 4
      // 34c: dup_x2
      // 34d: dup_x2
      // 34e: pop
      // 34f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 352: bipush 4
      // 353: swap
      // 354: aastore
      // 355: dup_x1
      // 356: swap
      // 357: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 35a: bipush 3
      // 35b: swap
      // 35c: aastore
      // 35d: dup_x1
      // 35e: swap
      // 35f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 362: bipush 2
      // 363: swap
      // 364: aastore
      // 365: dup_x1
      // 366: swap
      // 367: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 36a: bipush 1
      // 36b: swap
      // 36c: aastore
      // 36d: dup_x1
      // 36e: swap
      // 36f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 372: bipush 0
      // 373: swap
      // 374: aastore
      // 375: invokevirtual a/Fs.M ([Ljava/lang/Object;)Z
      // 378: ior
      // 379: istore 32
      // 37b: fload 28
      // 37d: aload 0
      // 37e: getfield a/nR.y F
      // 381: invokestatic java/lang/Math.min (FF)F
      // 384: fstore 28
      // 386: fload 29
      // 388: aload 0
      // 389: getfield a/nR.p F
      // 38c: invokestatic java/lang/Math.min (FF)F
      // 38f: fstore 29
      // 391: fload 30
      // 393: aload 0
      // 394: getfield a/nR.Lu F
      // 397: invokestatic java/lang/Math.max (FF)F
      // 39a: fstore 30
      // 39c: fload 31
      // 39e: aload 0
      // 39f: getfield a/nR.Lr F
      // 3a2: invokestatic java/lang/Math.max (FF)F
      // 3a5: fstore 31
      // 3a7: iinc 33 1
      // 3aa: aload 25
      // 3ac: ifnull 1fb
      // 3af: iload 32
      // 3b1: ifne 3bf
      // 3b4: return
      // 3b5: ldc2_w -7572747080993589353
      // 3b8: lload 3
      // 3b9: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: athrow
      // 3bf: aload 0
      // 3c0: getfield a/nR.Lq La/CJ9;
      // 3c3: invokevirtual a/CJ9.Y ()V
      // 3c6: aload 0
      // 3c7: getfield a/nR.LW La/Ra;
      // 3ca: fload 28
      // 3cc: fload 29
      // 3ce: fload 30
      // 3d0: fload 28
      // 3d2: fsub
      // 3d3: fload 31
      // 3d5: fload 29
      // 3d7: fsub
      // 3d8: invokevirtual a/Ra.w (FFFF)V
      // 3db: aload 0
      // 3dc: lload 11
      // 3de: iload 6
      // 3e0: aload 0
      // 3e1: getfield a/nR.LW La/Ra;
      // 3e4: bipush 3
      // 3e5: anewarray 4
      // 3e8: dup_x1
      // 3e9: swap
      // 3ea: bipush 2
      // 3eb: swap
      // 3ec: aastore
      // 3ed: dup_x1
      // 3ee: swap
      // 3ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3f2: bipush 1
      // 3f3: swap
      // 3f4: aastore
      // 3f5: dup_x2
      // 3f6: dup_x2
      // 3f7: pop
      // 3f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3fb: bipush 0
      // 3fc: swap
      // 3fd: aastore
      // 3fe: invokevirtual a/nR.n ([Ljava/lang/Object;)La/VX;
      // 401: astore 33
      // 403: lload 3
      // 404: lconst_0
      // 405: lcmp
      // 406: ifle 43f
      // 409: aload 25
      // 40b: ifnonnull 43f
      // 40e: iload 5
      // 410: ifeq 444
      // 413: goto 420
      // 416: ldc2_w -7572747080993589353
      // 419: lload 3
      // 41a: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: athrow
      // 420: aload 0
      // 421: getfield a/nR.Ly La/Qr;
      // 424: aload 33
      // 426: bipush 1
      // 427: anewarray 4
      // 42a: dup_x1
      // 42b: swap
      // 42c: bipush 0
      // 42d: swap
      // 42e: aastore
      // 42f: invokevirtual a/Qr.L ([Ljava/lang/Object;)V
      // 432: goto 43f
      // 435: ldc2_w -7572747080993589353
      // 438: lload 3
      // 439: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43e: athrow
      // 43f: aload 25
      // 441: ifnull 463
      // 444: aload 0
      // 445: getfield a/nR.Ly La/Qr;
      // 448: aload 33
      // 44a: bipush 1
      // 44b: anewarray 4
      // 44e: dup_x1
      // 44f: swap
      // 450: bipush 0
      // 451: swap
      // 452: aastore
      // 453: invokevirtual a/Qr.J ([Ljava/lang/Object;)V
      // 456: goto 463
      // 459: ldc2_w -7572747080993589353
      // 45c: lload 3
      // 45d: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: athrow
      // 463: aload 26
      // 465: fload 28
      // 467: fload 29
      // 469: fload 30
      // 46b: lload 9
      // 46d: fload 31
      // 46f: bipush 5
      // 470: anewarray 4
      // 473: dup_x1
      // 474: swap
      // 475: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 478: bipush 4
      // 479: swap
      // 47a: aastore
      // 47b: dup_x2
      // 47c: dup_x2
      // 47d: pop
      // 47e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 481: bipush 3
      // 482: swap
      // 483: aastore
      // 484: dup_x1
      // 485: swap
      // 486: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 489: bipush 2
      // 48a: swap
      // 48b: aastore
      // 48c: dup_x1
      // 48d: swap
      // 48e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 491: bipush 1
      // 492: swap
      // 493: aastore
      // 494: dup_x1
      // 495: swap
      // 496: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 499: bipush 0
      // 49a: swap
      // 49b: aastore
      // 49c: invokevirtual a/Fs.Z ([Ljava/lang/Object;)V
      // 49f: return
      // 4a0: iload 36
      // 4a2: iload 35
      // 4a4: ixor
      // 4a5: sipush 17170
      // 4a8: ldc2_w 6001676038481447080
      // 4ab: lload 3
      // 4ac: lxor
      // 4ad: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b2: ixor
      // 4b3: tableswitch 29 0 3 -924 -778 -813 -753
      // 4d0: aconst_null
      // 4d1: athrow
      // try (72 -> 77): 77 java/lang/IllegalStateException
      // try (102 -> 105): 106 java/lang/IllegalStateException
      // try (122 -> 131): 132 java/lang/IllegalStateException
      // try (141 -> 147): 152 java/lang/IllegalStateException
      // try (174 -> 182): 183 java/lang/IllegalStateException
      // try (193 -> 209): 209 java/lang/IllegalStateException
      // try (275 -> 279): 280 java/lang/IllegalStateException
      // try (277 -> 290): 291 java/lang/IllegalStateException
      // try (284 -> 321): 322 java/lang/IllegalStateException
      // try (295 -> 354): 355 java/lang/IllegalStateException
      // try (359 -> 389): 390 java/lang/IllegalStateException
      // try (383 -> 413): 414 java/lang/IllegalStateException
      // try (493 -> 496): 496 java/lang/IllegalStateException
      // try (545 -> 549): 550 java/lang/IllegalStateException
      // try (547 -> 565): 566 java/lang/IllegalStateException
      // try (570 -> 583): 584 java/lang/IllegalStateException
   }

   private boolean S(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 4
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: pop
      // 17: getstatic a/nR.ab J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: ldc2_w -3845199717735724472
      // 20: lload 2
      // 21: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: astore 5
      // 28: aload 0
      // 29: aload 5
      // 2b: ifnonnull 5f
      // 2e: getfield a/nR.Lj [B
      // 31: iload 4
      // 33: baload
      // 34: sipush 18440
      // 37: ldc2_w 6263506167300448209
      // 3a: lload 2
      // 3b: lxor
      // 3c: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: if_icmpne 90
      // 44: goto 51
      // 47: ldc2_w -3845477291086025763
      // 4a: lload 2
      // 4b: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 0
      // 52: goto 5f
      // 55: ldc2_w -3845477291086025763
      // 58: lload 2
      // 59: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: getfield a/nR.T [F
      // 62: iload 4
      // 64: sipush 4582
      // 67: ldc2_w 2683026171834172986
      // 6a: lload 2
      // 6b: lxor
      // 6c: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: imul
      // 72: bipush 2
      // 73: iadd
      // 74: faload
      // 75: fconst_0
      // 76: fcmpg
      // 77: aload 5
      // 79: ifnonnull 8d
      // 7c: ifgt 90
      // 7f: goto 8c
      // 82: ldc2_w -3845477291086025763
      // 85: lload 2
      // 86: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: bipush 1
      // 8d: goto 91
      // 90: bipush 0
      // 91: ireturn
      // try (22 -> 34): 35 java/lang/IllegalStateException
      // try (25 -> 40): 41 java/lang/IllegalStateException
      // try (45 -> 61): 62 java/lang/IllegalStateException
   }

   private int b(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 5
      // 0c: dup
      // 0d: bipush 0
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 2
      // 16: dup
      // 17: bipush 2
      // 18: aaload
      // 19: checkcast java/lang/Integer
      // 1c: invokevirtual java/lang/Integer.intValue ()I
      // 1f: istore 4
      // 21: pop
      // 22: getstatic a/nR.ab J
      // 25: lload 2
      // 26: lxor
      // 27: lstore 2
      // 28: lload 2
      // 29: dup2
      // 2a: ldc2_w 7006505122398
      // 2d: lxor
      // 2e: lstore 6
      // 30: pop2
      // 31: ldc2_w 7503395763728591050
      // 34: lload 2
      // 35: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: iload 5
      // 3c: bipush 1
      // 3d: iadd
      // 3e: istore 9
      // 40: astore 8
      // 42: iload 9
      // 44: iload 4
      // 46: if_icmpge ae
      // 49: aload 0
      // 4a: iload 9
      // 4c: lload 6
      // 4e: bipush 2
      // 4f: anewarray 4
      // 52: dup_x2
      // 53: dup_x2
      // 54: pop
      // 55: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 58: bipush 1
      // 59: swap
      // 5a: aastore
      // 5b: dup_x1
      // 5c: swap
      // 5d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 60: bipush 0
      // 61: swap
      // 62: aastore
      // 63: invokevirtual a/nR.S ([Ljava/lang/Object;)Z
      // 66: aload 8
      // 68: lload 2
      // 69: lconst_1
      // 6a: lcmp
      // 6b: ifle 73
      // 6e: ifnonnull b0
      // 71: aload 8
      // 73: ifnonnull b0
      // 76: goto 83
      // 79: ldc2_w 7503119355016956255
      // 7c: lload 2
      // 7d: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: ifeq ae
      // 86: goto 93
      // 89: ldc2_w 7503119355016956255
      // 8c: lload 2
      // 8d: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: iinc 9 1
      // 96: aload 8
      // 98: ifnull 42
      // 9b: lconst_0
      // 9c: lload 2
      // 9d: lcmp
      // 9e: ifge ae
      // a1: goto ae
      // a4: ldc2_w 7503119355016956255
      // a7: lload 2
      // a8: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: athrow
      // ae: iload 9
      // b0: ireturn
      // try (41 -> 68): 69 java/lang/IllegalStateException
      // try (66 -> 74): 75 java/lang/IllegalStateException
      // try (73 -> 82): 87 java/lang/IllegalStateException
   }

   private void C(Object[] var1) {
      yG var5 = (yG)var1[2];
      int var6 = (Integer)var1[0];
      float var2 = (Float)var1[3];
      long var3 = (Long)var1[1];
      var3 = ab ^ var3;
      long var7 = var3 ^ 94679519884319L;

      try {
         if (var5 != null) {
            float var10003 = (float)var5.jw();
            float var10004 = (float)var5.jC();
            Object[] var10007 = new Object[]{null, null, null, null, var2};
            var10007[3] = var10004;
            var10007[2] = var10003;
            var10007[1] = var6;
            var10007[0] = var7;
            this.r(var10007);
         }
      } catch (IllegalStateException var9) {
         throw c<"é">(var9, 8785148532559632532L, var3);
      }
   }

   private void r(Object[] param1) {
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
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 3
      // 00b: dup
      // 00c: bipush 4
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 2
      // 015: dup
      // 016: bipush 3
      // 017: aaload
      // 018: checkcast java/lang/Float
      // 01b: invokevirtual java/lang/Float.floatValue ()F
      // 01e: fstore 5
      // 020: dup
      // 021: bipush 1
      // 022: aaload
      // 023: checkcast java/lang/Integer
      // 026: invokevirtual java/lang/Integer.intValue ()I
      // 029: istore 4
      // 02b: dup
      // 02c: bipush 0
      // 02d: aaload
      // 02e: checkcast java/lang/Long
      // 031: invokevirtual java/lang/Long.longValue ()J
      // 034: lstore 6
      // 036: pop
      // 037: getstatic a/nR.ab J
      // 03a: lload 6
      // 03c: lxor
      // 03d: lstore 6
      // 03f: lload 6
      // 041: dup2
      // 042: ldc2_w 58402435105068
      // 045: lxor
      // 046: lstore 8
      // 048: dup2
      // 049: ldc2_w 13754056179848
      // 04c: lxor
      // 04d: lstore 10
      // 04f: pop2
      // 050: ldc2_w 1524813987266549186
      // 053: lload 6
      // 055: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: astore 12
      // 05c: aload 12
      // 05e: aload 0
      // 05f: fload 3
      // 060: f2d
      // 061: fload 5
      // 063: f2d
      // 064: fload 2
      // 065: bipush 3
      // 066: anewarray 4
      // 069: dup_x1
      // 06a: swap
      // 06b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 06e: bipush 2
      // 06f: swap
      // 070: aastore
      // 071: dup_x2
      // 072: dup_x2
      // 073: pop
      // 074: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 077: bipush 1
      // 078: swap
      // 079: aastore
      // 07a: dup_x2
      // 07b: dup_x2
      // 07c: pop
      // 07d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 080: bipush 0
      // 081: swap
      // 082: aastore
      // 083: invokevirtual a/nR.n ([Ljava/lang/Object;)V
      // 086: ifnonnull 155
      // 089: aload 0
      // 08a: lload 10
      // 08c: iload 4
      // 08e: bipush 2
      // 08f: anewarray 4
      // 092: dup_x1
      // 093: swap
      // 094: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 097: bipush 1
      // 098: swap
      // 099: aastore
      // 09a: dup_x2
      // 09b: dup_x2
      // 09c: pop
      // 09d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a0: bipush 0
      // 0a1: swap
      // 0a2: aastore
      // 0a3: invokevirtual a/nR.C ([Ljava/lang/Object;)Z
      // 0a6: ifeq 199
      // 0a9: goto 0b7
      // 0ac: ldc2_w 1524538583007081559
      // 0af: lload 6
      // 0b1: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: getfield a/nR.LG La/Fs;
      // 0bb: aload 0
      // 0bc: getfield a/nR.y F
      // 0bf: lload 8
      // 0c1: dup2_x1
      // 0c2: pop2
      // 0c3: aload 0
      // 0c4: getfield a/nR.p F
      // 0c7: aload 0
      // 0c8: getfield a/nR.Lu F
      // 0cb: aload 0
      // 0cc: getfield a/nR.Lr F
      // 0cf: bipush 5
      // 0d0: anewarray 4
      // 0d3: dup_x1
      // 0d4: swap
      // 0d5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d8: bipush 4
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x1
      // 0dc: swap
      // 0dd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e0: bipush 3
      // 0e1: swap
      // 0e2: aastore
      // 0e3: dup_x1
      // 0e4: swap
      // 0e5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e8: bipush 2
      // 0e9: swap
      // 0ea: aastore
      // 0eb: dup_x1
      // 0ec: swap
      // 0ed: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f0: bipush 1
      // 0f1: swap
      // 0f2: aastore
      // 0f3: dup_x2
      // 0f4: dup_x2
      // 0f5: pop
      // 0f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f9: bipush 0
      // 0fa: swap
      // 0fb: aastore
      // 0fc: invokevirtual a/Fs.Y ([Ljava/lang/Object;)V
      // 0ff: aload 0
      // 100: getfield a/nR.LS La/Fs;
      // 103: aload 0
      // 104: getfield a/nR.y F
      // 107: lload 8
      // 109: dup2_x1
      // 10a: pop2
      // 10b: aload 0
      // 10c: getfield a/nR.p F
      // 10f: aload 0
      // 110: getfield a/nR.Lu F
      // 113: aload 0
      // 114: getfield a/nR.Lr F
      // 117: bipush 5
      // 118: anewarray 4
      // 11b: dup_x1
      // 11c: swap
      // 11d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 120: bipush 4
      // 121: swap
      // 122: aastore
      // 123: dup_x1
      // 124: swap
      // 125: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 128: bipush 3
      // 129: swap
      // 12a: aastore
      // 12b: dup_x1
      // 12c: swap
      // 12d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 130: bipush 2
      // 131: swap
      // 132: aastore
      // 133: dup_x1
      // 134: swap
      // 135: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 138: bipush 1
      // 139: swap
      // 13a: aastore
      // 13b: dup_x2
      // 13c: dup_x2
      // 13d: pop
      // 13e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 141: bipush 0
      // 142: swap
      // 143: aastore
      // 144: invokevirtual a/Fs.Y ([Ljava/lang/Object;)V
      // 147: goto 155
      // 14a: ldc2_w 1524538583007081559
      // 14d: lload 6
      // 14f: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: aload 0
      // 156: aload 0
      // 157: getfield a/nR.Ld I
      // 15a: aload 0
      // 15b: getfield a/nR.y F
      // 15e: aload 0
      // 15f: getfield a/nR.p F
      // 162: aload 0
      // 163: getfield a/nR.Lu F
      // 166: aload 0
      // 167: getfield a/nR.Lr F
      // 16a: bipush 5
      // 16b: anewarray 4
      // 16e: dup_x1
      // 16f: swap
      // 170: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 173: bipush 4
      // 174: swap
      // 175: aastore
      // 176: dup_x1
      // 177: swap
      // 178: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17b: bipush 3
      // 17c: swap
      // 17d: aastore
      // 17e: dup_x1
      // 17f: swap
      // 180: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 183: bipush 2
      // 184: swap
      // 185: aastore
      // 186: dup_x1
      // 187: swap
      // 188: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18b: bipush 1
      // 18c: swap
      // 18d: aastore
      // 18e: dup_x1
      // 18f: swap
      // 190: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 193: bipush 0
      // 194: swap
      // 195: aastore
      // 196: invokevirtual a/nR.q ([Ljava/lang/Object;)V
      // 199: return
      // try (50 -> 101): 102 java/lang/IllegalStateException
      // try (81 -> 200): 201 java/lang/IllegalStateException
   }

   private boolean C(Object[] param1) {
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
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 3
      // 015: pop
      // 016: getstatic a/nR.ab J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: aload 0
      // 01d: getfield a/nR.g [La/tQ;
      // 020: iload 2
      // 021: aaload
      // 022: aconst_null
      // 023: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 026: checkcast a/tQ
      // 029: invokevirtual a/tQ.Fx ()La/VX;
      // 02c: astore 6
      // 02e: ldc2_w 972005013504445846
      // 031: lload 3
      // 032: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: invokestatic a/G6.y ()La/nW;
      // 03a: astore 7
      // 03c: astore 5
      // 03e: aload 0
      // 03f: aload 0
      // 040: getfield a/nR.y F
      // 043: aload 6
      // 045: aload 5
      // 047: ifnonnull 06c
      // 04a: invokevirtual a/VX.Qv ()Z
      // 04d: ifeq 076
      // 050: goto 05d
      // 053: ldc2_w 971727028372286467
      // 056: lload 3
      // 057: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: aload 6
      // 05f: goto 06c
      // 062: ldc2_w 971727028372286467
      // 065: lload 3
      // 066: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: invokevirtual a/VX.rU ()F
      // 06f: fconst_0
      // 070: invokestatic java/lang/Math.max (FF)F
      // 073: goto 077
      // 076: fconst_0
      // 077: invokestatic java/lang/Math.max (FF)F
      // 07a: putfield a/nR.y F
      // 07d: aload 0
      // 07e: aload 0
      // 07f: getfield a/nR.p F
      // 082: aload 6
      // 084: aload 5
      // 086: ifnonnull 0ab
      // 089: invokevirtual a/VX.Qv ()Z
      // 08c: ifeq 0b5
      // 08f: goto 09c
      // 092: ldc2_w 971727028372286467
      // 095: lload 3
      // 096: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 6
      // 09e: goto 0ab
      // 0a1: ldc2_w 971727028372286467
      // 0a4: lload 3
      // 0a5: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: invokevirtual a/VX.rM ()F
      // 0ae: fconst_0
      // 0af: invokestatic java/lang/Math.max (FF)F
      // 0b2: goto 0b6
      // 0b5: fconst_0
      // 0b6: invokestatic java/lang/Math.max (FF)F
      // 0b9: putfield a/nR.p F
      // 0bc: aload 0
      // 0bd: aload 0
      // 0be: getfield a/nR.Lu F
      // 0c1: aload 6
      // 0c3: aload 5
      // 0c5: ifnonnull 0ea
      // 0c8: invokevirtual a/VX.Qv ()Z
      // 0cb: ifeq 0fe
      // 0ce: goto 0db
      // 0d1: ldc2_w 971727028372286467
      // 0d4: lload 3
      // 0d5: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: athrow
      // 0db: aload 6
      // 0dd: goto 0ea
      // 0e0: ldc2_w 971727028372286467
      // 0e3: lload 3
      // 0e4: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: invokevirtual a/VX.rU ()F
      // 0ed: aload 6
      // 0ef: invokevirtual a/VX.rN ()F
      // 0f2: fadd
      // 0f3: aload 7
      // 0f5: invokevirtual a/nW.sY ()F
      // 0f8: invokestatic java/lang/Math.min (FF)F
      // 0fb: goto 103
      // 0fe: aload 7
      // 100: invokevirtual a/nW.sY ()F
      // 103: invokestatic java/lang/Math.min (FF)F
      // 106: putfield a/nR.Lu F
      // 109: aload 0
      // 10a: aload 0
      // 10b: getfield a/nR.Lr F
      // 10e: aload 6
      // 110: aload 5
      // 112: ifnonnull 137
      // 115: invokevirtual a/VX.Qv ()Z
      // 118: ifeq 14b
      // 11b: goto 128
      // 11e: ldc2_w 971727028372286467
      // 121: lload 3
      // 122: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: aload 6
      // 12a: goto 137
      // 12d: ldc2_w 971727028372286467
      // 130: lload 3
      // 131: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: invokevirtual a/VX.rM ()F
      // 13a: aload 6
      // 13c: invokevirtual a/VX.rT ()F
      // 13f: fadd
      // 140: aload 7
      // 142: invokevirtual a/nW.s8 ()F
      // 145: invokestatic java/lang/Math.min (FF)F
      // 148: goto 150
      // 14b: aload 7
      // 14d: invokevirtual a/nW.s8 ()F
      // 150: invokestatic java/lang/Math.min (FF)F
      // 153: putfield a/nR.Lr F
      // 156: aload 0
      // 157: lload 3
      // 158: lconst_0
      // 159: lcmp
      // 15a: ifle 188
      // 15d: aload 5
      // 15f: ifnonnull 188
      // 162: getfield a/nR.y F
      // 165: aload 0
      // 166: getfield a/nR.Lu F
      // 169: fcmpg
      // 16a: ifge 1a9
      // 16d: goto 17a
      // 170: ldc2_w 971727028372286467
      // 173: lload 3
      // 174: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: athrow
      // 17a: aload 0
      // 17b: goto 188
      // 17e: ldc2_w 971727028372286467
      // 181: lload 3
      // 182: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: getfield a/nR.p F
      // 18b: aload 0
      // 18c: getfield a/nR.Lr F
      // 18f: fcmpg
      // 190: aload 5
      // 192: ifnonnull 1a6
      // 195: ifge 1a9
      // 198: goto 1a5
      // 19b: ldc2_w 971727028372286467
      // 19e: lload 3
      // 19f: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: athrow
      // 1a5: bipush 1
      // 1a6: goto 1aa
      // 1a9: bipush 0
      // 1aa: ireturn
      // try (33 -> 41): 42 java/lang/IllegalStateException
      // try (39 -> 47): 48 java/lang/IllegalStateException
      // try (57 -> 67): 68 java/lang/IllegalStateException
      // try (65 -> 73): 74 java/lang/IllegalStateException
      // try (83 -> 93): 94 java/lang/IllegalStateException
      // try (91 -> 99): 100 java/lang/IllegalStateException
      // try (114 -> 124): 125 java/lang/IllegalStateException
      // try (122 -> 130): 131 java/lang/IllegalStateException
      // try (145 -> 159): 160 java/lang/IllegalStateException
      // try (154 -> 165): 166 java/lang/IllegalStateException
      // try (170 -> 177): 178 java/lang/IllegalStateException
   }

   private void q(Object[] var1) {
      int var5 = (Integer)var1[0];
      int var7 = var5 * 4;
      this.LU[var7] = Math.min(this.LU[var7], (Float)var1[1]);
      this.LU[var7 + 1] = Math.min(this.LU[var7 + 1], (Float)var1[2]);
      this.LU[var7 + 2] = Math.max(this.LU[var7 + 2], (Float)var1[3]);
      this.LU[var7 + 3] = Math.max(this.LU[var7 + 3], (Float)var1[4]);
   }

   private void w(Object[] var1) {
      int var2 = (Integer)var1[0];
      int var3 = var2 * 4;
      this.LU[var3] = Float.POSITIVE_INFINITY;
      this.LU[var3 + 1] = Float.POSITIVE_INFINITY;
      this.LU[var3 + 2] = Float.NEGATIVE_INFINITY;
      this.LU[var3 + 3] = Float.NEGATIVE_INFINITY;
   }

   private void n(Object[] var1) {
      float var2 = (Float)var1[2];
      double var5 = (Double)var1[1];
      double var3 = (Double)var1[0];
      float var7 = (float)var3;
      float var8 = (float)var5;
      float var9 = this.L3.q();
      float var10 = this.L3.z();
      float var11 = this.L3.S() * var7 + var9;
      float var12 = this.L3.O() * var7 + var10;
      float var13 = this.L3.o() * var8 + var9;
      float var14 = this.L3.J() * var8 + var10;
      float var15 = this.L3.S() * var7 + this.L3.o() * var8 + var9;
      float var16 = this.L3.O() * var7 + this.L3.J() * var8 + var10;
      this.y = Math.min(Math.min(var9, var11), Math.min(var13, var15)) - var2;
      this.p = Math.min(Math.min(var10, var12), Math.min(var14, var16)) - var2;
      this.Lu = Math.max(Math.max(var9, var11), Math.max(var13, var15)) + var2;
      this.Lr = Math.max(Math.max(var10, var12), Math.max(var14, var16)) + var2;
   }

   private Gz N(Object[] param1) {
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
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 4
      // 016: pop
      // 017: getstatic a/nR.ab J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: ldc2_w -6022053502006760314
      // 020: lload 2
      // 021: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: astore 5
      // 028: aload 5
      // 02a: aload 0
      // 02b: getfield a/nR.LT [La/Gz;
      // 02e: iload 4
      // 030: aaload
      // 031: astore 6
      // 033: ifnonnull 1b4
      // 036: aload 6
      // 038: lload 2
      // 039: lconst_0
      // 03a: lcmp
      // 03b: ifle 1a5
      // 03e: ifnull 16e
      // 041: goto 04e
      // 044: ldc2_w -6022337710378775277
      // 047: lload 2
      // 048: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 6
      // 050: aload 5
      // 052: ifnonnull 1b2
      // 055: goto 062
      // 058: ldc2_w -6022337710378775277
      // 05b: lload 2
      // 05c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: invokevirtual a/Gz.p ()D
      // 065: aload 0
      // 066: getfield a/nR.L3 La/iC;
      // 069: invokevirtual a/iC.S ()F
      // 06c: f2d
      // 06d: dcmpl
      // 06e: ifne 16e
      // 071: goto 07e
      // 074: ldc2_w -6022337710378775277
      // 077: lload 2
      // 078: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: aload 6
      // 080: aload 5
      // 082: ifnonnull 1b2
      // 085: goto 092
      // 088: ldc2_w -6022337710378775277
      // 08b: lload 2
      // 08c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: invokevirtual a/Gz.P ()D
      // 095: aload 0
      // 096: getfield a/nR.L3 La/iC;
      // 099: invokevirtual a/iC.o ()F
      // 09c: f2d
      // 09d: dcmpl
      // 09e: ifne 16e
      // 0a1: goto 0ae
      // 0a4: ldc2_w -6022337710378775277
      // 0a7: lload 2
      // 0a8: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: athrow
      // 0ae: aload 6
      // 0b0: aload 5
      // 0b2: ifnonnull 1b2
      // 0b5: goto 0c2
      // 0b8: ldc2_w -6022337710378775277
      // 0bb: lload 2
      // 0bc: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: invokevirtual a/Gz.A ()D
      // 0c5: aload 0
      // 0c6: getfield a/nR.L3 La/iC;
      // 0c9: invokevirtual a/iC.q ()F
      // 0cc: f2d
      // 0cd: dcmpl
      // 0ce: ifne 16e
      // 0d1: goto 0de
      // 0d4: ldc2_w -6022337710378775277
      // 0d7: lload 2
      // 0d8: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 6
      // 0e0: aload 5
      // 0e2: ifnonnull 1b2
      // 0e5: goto 0f2
      // 0e8: ldc2_w -6022337710378775277
      // 0eb: lload 2
      // 0ec: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: invokevirtual a/Gz.q ()D
      // 0f5: aload 0
      // 0f6: getfield a/nR.L3 La/iC;
      // 0f9: invokevirtual a/iC.O ()F
      // 0fc: f2d
      // 0fd: dcmpl
      // 0fe: ifne 16e
      // 101: goto 10e
      // 104: ldc2_w -6022337710378775277
      // 107: lload 2
      // 108: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: aload 6
      // 110: aload 5
      // 112: ifnonnull 1b2
      // 115: goto 122
      // 118: ldc2_w -6022337710378775277
      // 11b: lload 2
      // 11c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: invokevirtual a/Gz.D ()D
      // 125: aload 0
      // 126: getfield a/nR.L3 La/iC;
      // 129: invokevirtual a/iC.J ()F
      // 12c: f2d
      // 12d: dcmpl
      // 12e: ifne 16e
      // 131: goto 13e
      // 134: ldc2_w -6022337710378775277
      // 137: lload 2
      // 138: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: aload 6
      // 140: aload 5
      // 142: ifnonnull 1bf
      // 145: goto 152
      // 148: ldc2_w -6022337710378775277
      // 14b: lload 2
      // 14c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: invokevirtual a/Gz.L ()D
      // 155: aload 0
      // 156: getfield a/nR.L3 La/iC;
      // 159: invokevirtual a/iC.z ()F
      // 15c: f2d
      // 15d: dcmpl
      // 15e: ifeq 1bd
      // 161: goto 16e
      // 164: ldc2_w -6022337710378775277
      // 167: lload 2
      // 168: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: new a/Gz
      // 171: dup
      // 172: aload 0
      // 173: getfield a/nR.L3 La/iC;
      // 176: invokevirtual a/iC.S ()F
      // 179: f2d
      // 17a: aload 0
      // 17b: getfield a/nR.L3 La/iC;
      // 17e: invokevirtual a/iC.o ()F
      // 181: f2d
      // 182: aload 0
      // 183: getfield a/nR.L3 La/iC;
      // 186: invokevirtual a/iC.q ()F
      // 189: f2d
      // 18a: aload 0
      // 18b: getfield a/nR.L3 La/iC;
      // 18e: invokevirtual a/iC.O ()F
      // 191: f2d
      // 192: aload 0
      // 193: getfield a/nR.L3 La/iC;
      // 196: invokevirtual a/iC.J ()F
      // 199: f2d
      // 19a: aload 0
      // 19b: getfield a/nR.L3 La/iC;
      // 19e: invokevirtual a/iC.z ()F
      // 1a1: f2d
      // 1a2: invokespecial a/Gz.<init> (DDDDDD)V
      // 1a5: goto 1b2
      // 1a8: ldc2_w -6022337710378775277
      // 1ab: lload 2
      // 1ac: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: astore 6
      // 1b4: aload 0
      // 1b5: getfield a/nR.LT [La/Gz;
      // 1b8: iload 4
      // 1ba: aload 6
      // 1bc: aastore
      // 1bd: aload 6
      // 1bf: areturn
      // try (28 -> 35): 36 java/lang/IllegalStateException
      // try (29 -> 43): 44 java/lang/IllegalStateException
      // try (40 -> 55): 56 java/lang/IllegalStateException
      // try (48 -> 63): 64 java/lang/IllegalStateException
      // try (60 -> 75): 76 java/lang/IllegalStateException
      // try (68 -> 83): 84 java/lang/IllegalStateException
      // try (80 -> 95): 96 java/lang/IllegalStateException
      // try (88 -> 103): 104 java/lang/IllegalStateException
      // try (100 -> 115): 116 java/lang/IllegalStateException
      // try (108 -> 123): 124 java/lang/IllegalStateException
      // try (120 -> 135): 136 java/lang/IllegalStateException
      // try (128 -> 143): 144 java/lang/IllegalStateException
      // try (140 -> 155): 156 java/lang/IllegalStateException
      // try (148 -> 187): 188 java/lang/IllegalStateException
   }

   private void c(Object @Nullable [] param1) {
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
      // 0e: checkcast a/tQ
      // 11: astore 5
      // 13: pop
      // 14: getstatic a/nR.ab J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: ldc2_w 7371836758696306341
      // 1d: lload 2
      // 1e: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: astore 6
      // 25: aload 5
      // 27: aload 6
      // 29: ifnonnull 4d
      // 2c: ifnonnull 50
      // 2f: goto 3c
      // 32: ldc2_w 7372114984346634032
      // 35: lload 2
      // 36: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: aload 0
      // 3d: getfield a/nR.w La/tQ;
      // 40: goto 4d
      // 43: ldc2_w 7372114984346634032
      // 46: lload 2
      // 47: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: goto 52
      // 50: aload 5
      // 52: astore 7
      // 54: invokestatic a/fo.I ()La/AF;
      // 57: astore 8
      // 59: aload 7
      // 5b: invokevirtual a/tQ.el ()La/AF;
      // 5e: invokestatic a/fo.t (La/AF;)V
      // 61: aload 7
      // 63: invokevirtual a/tQ.Fx ()La/VX;
      // 66: aload 1
      // 67: bipush 2
      // 68: aaload
      // 69: checkcast java/lang/Runnable
      // 6c: invokestatic a/CJB.M (La/VX;Ljava/lang/Runnable;)V
      // 6f: aload 8
      // 71: invokestatic a/fo.t (La/AF;)V
      // 74: return
      // try (21 -> 25): 26 java/lang/IllegalStateException
      // try (24 -> 32): 33 java/lang/IllegalStateException
   }

   private void M(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 6
      // 017: dup
      // 018: bipush 2
      // 019: aaload
      // 01a: checkcast a/rq
      // 01d: astore 2
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast java/lang/Long
      // 024: invokevirtual java/lang/Long.longValue ()J
      // 027: lstore 3
      // 028: pop
      // 029: getstatic a/nR.ab J
      // 02c: lload 3
      // 02d: lxor
      // 02e: lstore 3
      // 02f: lload 3
      // 030: dup2
      // 031: ldc2_w 11632925417133
      // 034: lxor
      // 035: lstore 7
      // 037: dup2
      // 038: ldc2_w 102608752379048
      // 03b: lxor
      // 03c: lstore 9
      // 03e: dup2
      // 03f: ldc2_w 113370018878708
      // 042: lxor
      // 043: lstore 11
      // 045: dup2
      // 046: ldc2_w 48160434536467
      // 049: lxor
      // 04a: lstore 13
      // 04c: dup2
      // 04d: ldc2_w 102046322483042
      // 050: lxor
      // 051: lstore 15
      // 053: dup2
      // 054: ldc2_w 17664491652438
      // 057: lxor
      // 058: lstore 17
      // 05a: pop2
      // 05b: aload 0
      // 05c: getfield a/nR.V [I
      // 05f: iload 5
      // 061: iaload
      // 062: istore 20
      // 064: ldc2_w 1754440339123460274
      // 067: lload 3
      // 068: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: aload 0
      // 06e: getfield a/nR.T [F
      // 071: iload 5
      // 073: sipush 4582
      // 076: ldc2_w 2683049290779022528
      // 079: lload 3
      // 07a: lxor
      // 07b: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: imul
      // 081: bipush 2
      // 082: iadd
      // 083: faload
      // 084: fstore 21
      // 086: astore 19
      // 088: fload 21
      // 08a: aload 19
      // 08c: ifnonnull 0b3
      // 08f: fconst_0
      // 090: fcmpg
      // 091: ifgt 0ac
      // 094: goto 0a1
      // 097: ldc2_w 1754156233797122343
      // 09a: lload 3
      // 09b: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: return
      // 0a2: ldc2_w 1754156233797122343
      // 0a5: lload 3
      // 0a6: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: aload 0
      // 0ad: getfield a/nR.LL [F
      // 0b0: iload 5
      // 0b2: faload
      // 0b3: fstore 22
      // 0b5: lload 3
      // 0b6: lconst_0
      // 0b7: lcmp
      // 0b8: iflt 0c0
      // 0bb: aload 19
      // 0bd: ifnonnull 201
      // 0c0: aload 2
      // 0c1: ifnull 1c8
      // 0c4: goto 0d1
      // 0c7: ldc2_w 1754156233797122343
      // 0ca: lload 3
      // 0cb: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: athrow
      // 0d1: fload 21
      // 0d3: fconst_1
      // 0d4: fcmpl
      // 0d5: aload 19
      // 0d7: ifnonnull 222
      // 0da: goto 0e7
      // 0dd: ldc2_w 1754156233797122343
      // 0e0: lload 3
      // 0e1: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: iflt 202
      // 0ea: goto 0f7
      // 0ed: ldc2_w 1754156233797122343
      // 0f0: lload 3
      // 0f1: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: aload 0
      // 0f8: getfield a/nR.Li [Z
      // 0fb: iload 5
      // 0fd: baload
      // 0fe: dup
      // 0ff: istore 30
      // 101: aload 19
      // 103: ifnonnull 152
      // 106: ifne 135
      // 109: goto 116
      // 10c: ldc2_w 1754156233797122343
      // 10f: lload 3
      // 110: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: iload 30
      // 118: lload 3
      // 119: ldc2_w 72234977006205906
      // 11c: lcmp
      // 11d: ifgt 145
      // 120: sipush 26134
      // 123: ldc2_w 7446417573322335019
      // 126: lload 3
      // 127: lxor
      // 128: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ixor
      // 12e: istore 31
      // 130: aload 19
      // 132: ifnull 5b0
      // 135: iload 30
      // 137: sipush 6668
      // 13a: ldc2_w 1754130138740481838
      // 13d: lload 3
      // 13e: lxor
      // 13f: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ixor
      // 145: goto 152
      // 148: ldc2_w 1754156233797122343
      // 14b: lload 3
      // 14c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: athrow
      // 152: istore 31
      // 154: aload 19
      // 156: ifnull 5b0
      // 159: fload 22
      // 15b: fconst_0
      // 15c: fcmpg
      // 15d: dup
      // 15e: aload 19
      // 160: ifnonnull 1ba
      // 163: lconst_0
      // 164: lload 3
      // 165: lcmp
      // 166: ifgt 5c2
      // 169: goto 176
      // 16c: ldc2_w 1754156233797122343
      // 16f: lload 3
      // 170: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: athrow
      // 176: istore 30
      // 178: lconst_1
      // 179: lload 3
      // 17a: lcmp
      // 17b: ifge 1a0
      // 17e: ifgt 19e
      // 181: iload 30
      // 183: lload 3
      // 184: lconst_0
      // 185: lcmp
      // 186: iflt 5c3
      // 189: sipush 24268
      // 18c: ldc2_w 7035970089421413366
      // 18f: lload 3
      // 190: lxor
      // 191: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ixor
      // 197: istore 31
      // 199: aload 19
      // 19b: ifnull 5b0
      // 19e: iload 30
      // 1a0: sipush 11451
      // 1a3: ldc2_w 4096849021845105072
      // 1a6: lload 3
      // 1a7: lxor
      // 1a8: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: goto 1ba
      // 1b0: ldc2_w 1754156233797122343
      // 1b3: lload 3
      // 1b4: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: athrow
      // 1ba: ixor
      // 1bb: lload 3
      // 1bc: lconst_0
      // 1bd: lcmp
      // 1be: iflt 5c3
      // 1c1: istore 31
      // 1c3: aload 19
      // 1c5: ifnull 5b0
      // 1c8: aload 0
      // 1c9: iload 5
      // 1cb: bipush 1
      // 1cc: iadd
      // 1cd: lload 7
      // 1cf: iload 20
      // 1d1: aload 2
      // 1d2: iload 6
      // 1d4: bipush 5
      // 1d5: anewarray 4
      // 1d8: dup_x1
      // 1d9: swap
      // 1da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1dd: bipush 4
      // 1de: swap
      // 1df: aastore
      // 1e0: dup_x1
      // 1e1: swap
      // 1e2: bipush 3
      // 1e3: swap
      // 1e4: aastore
      // 1e5: dup_x1
      // 1e6: swap
      // 1e7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ea: bipush 2
      // 1eb: swap
      // 1ec: aastore
      // 1ed: dup_x2
      // 1ee: dup_x2
      // 1ef: pop
      // 1f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f3: bipush 1
      // 1f4: swap
      // 1f5: aastore
      // 1f6: dup_x1
      // 1f7: swap
      // 1f8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fb: bipush 0
      // 1fc: swap
      // 1fd: aastore
      // 1fe: invokevirtual a/nR.t ([Ljava/lang/Object;)V
      // 201: return
      // 202: aload 0
      // 203: getfield a/nR.J La/pY;
      // 206: lload 13
      // 208: iload 6
      // 20a: bipush 2
      // 20b: anewarray 4
      // 20e: dup_x1
      // 20f: swap
      // 210: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 213: bipush 1
      // 214: swap
      // 215: aastore
      // 216: dup_x2
      // 217: dup_x2
      // 218: pop
      // 219: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21c: bipush 0
      // 21d: swap
      // 21e: aastore
      // 21f: invokevirtual a/pY.X ([Ljava/lang/Object;)Z
      // 222: dup
      // 223: istore 30
      // 225: aload 19
      // 227: ifnonnull 274
      // 22a: ifne 257
      // 22d: goto 23a
      // 230: ldc2_w 1754156233797122343
      // 233: lload 3
      // 234: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: athrow
      // 23a: iload 30
      // 23c: sipush 16316
      // 23f: ldc2_w 3535425752712477322
      // 242: lload 3
      // 243: lxor
      // 244: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: lload 3
      // 24a: lconst_1
      // 24b: lcmp
      // 24c: ifle 266
      // 24f: ixor
      // 250: istore 31
      // 252: aload 19
      // 254: ifnull 5b0
      // 257: iload 30
      // 259: sipush 17963
      // 25c: ldc2_w 342813438957421333
      // 25f: lload 3
      // 260: lxor
      // 261: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: ixor
      // 267: goto 274
      // 26a: ldc2_w 1754156233797122343
      // 26d: lload 3
      // 26e: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: athrow
      // 274: istore 31
      // 276: aload 19
      // 278: ifnull 5b0
      // 27b: aload 0
      // 27c: getfield a/nR.J La/pY;
      // 27f: bipush 0
      // 280: anewarray 4
      // 283: invokevirtual a/pY.r ([Ljava/lang/Object;)V
      // 286: aload 0
      // 287: iload 5
      // 289: bipush 1
      // 28a: iadd
      // 28b: lload 7
      // 28d: iload 20
      // 28f: aload 2
      // 290: iload 6
      // 292: bipush 5
      // 293: anewarray 4
      // 296: dup_x1
      // 297: swap
      // 298: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 29b: bipush 4
      // 29c: swap
      // 29d: aastore
      // 29e: dup_x1
      // 29f: swap
      // 2a0: bipush 3
      // 2a1: swap
      // 2a2: aastore
      // 2a3: dup_x1
      // 2a4: swap
      // 2a5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2a8: bipush 2
      // 2a9: swap
      // 2aa: aastore
      // 2ab: dup_x2
      // 2ac: dup_x2
      // 2ad: pop
      // 2ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b1: bipush 1
      // 2b2: swap
      // 2b3: aastore
      // 2b4: dup_x1
      // 2b5: swap
      // 2b6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b9: bipush 0
      // 2ba: swap
      // 2bb: aastore
      // 2bc: invokevirtual a/nR.t ([Ljava/lang/Object;)V
      // 2bf: return
      // 2c0: aload 0
      // 2c1: getfield a/nR.Lq La/CJ9;
      // 2c4: invokevirtual a/CJ9.Y ()V
      // 2c7: aload 0
      // 2c8: getfield a/nR.J La/pY;
      // 2cb: iload 6
      // 2cd: aload 2
      // 2ce: lload 11
      // 2d0: bipush 3
      // 2d1: anewarray 4
      // 2d4: dup_x2
      // 2d5: dup_x2
      // 2d6: pop
      // 2d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2da: bipush 2
      // 2db: swap
      // 2dc: aastore
      // 2dd: dup_x1
      // 2de: swap
      // 2df: bipush 1
      // 2e0: swap
      // 2e1: aastore
      // 2e2: dup_x1
      // 2e3: swap
      // 2e4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2e7: bipush 0
      // 2e8: swap
      // 2e9: aastore
      // 2ea: invokevirtual a/pY.A ([Ljava/lang/Object;)La/jI;
      // 2ed: astore 23
      // 2ef: aload 0
      // 2f0: getfield a/nR.k [La/E4;
      // 2f3: iload 6
      // 2f5: aaload
      // 2f6: astore 24
      // 2f8: aload 24
      // 2fa: iload 5
      // 2fc: bipush 1
      // 2fd: iadd
      // 2fe: iload 20
      // 300: aload 23
      // 302: iload 6
      // 304: bipush 1
      // 305: iadd
      // 306: bipush 4
      // 307: anewarray 4
      // 30a: dup_x1
      // 30b: swap
      // 30c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 30f: bipush 3
      // 310: swap
      // 311: aastore
      // 312: dup_x1
      // 313: swap
      // 314: bipush 2
      // 315: swap
      // 316: aastore
      // 317: dup_x1
      // 318: swap
      // 319: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 31c: bipush 1
      // 31d: swap
      // 31e: aastore
      // 31f: dup_x1
      // 320: swap
      // 321: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 324: bipush 0
      // 325: swap
      // 326: aastore
      // 327: invokevirtual a/E4.u ([Ljava/lang/Object;)V
      // 32a: aload 0
      // 32b: iload 6
      // 32d: bipush 1
      // 32e: iadd
      // 32f: bipush 1
      // 330: anewarray 4
      // 333: dup_x1
      // 334: swap
      // 335: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 338: bipush 0
      // 339: swap
      // 33a: aastore
      // 33b: invokevirtual a/nR.w ([Ljava/lang/Object;)V
      // 33e: invokestatic a/ia.N ()La/ia;
      // 341: invokeinterface a/ia.K ()La/pX; 1
      // 346: aload 23
      // 348: aload 24
      // 34a: invokeinterface a/pX.S (La/rq;Ljava/lang/Runnable;)V 3
      // 34f: iload 6
      // 351: bipush 1
      // 352: iadd
      // 353: bipush 4
      // 354: imul
      // 355: istore 25
      // 357: aload 0
      // 358: getfield a/nR.LU [F
      // 35b: iload 25
      // 35d: faload
      // 35e: aload 19
      // 360: ifnonnull 389
      // 363: aload 0
      // 364: getfield a/nR.LU [F
      // 367: iload 25
      // 369: bipush 2
      // 36a: iadd
      // 36b: faload
      // 36c: fcmpl
      // 36d: ifle 388
      // 370: goto 37d
      // 373: ldc2_w 1754156233797122343
      // 376: lload 3
      // 377: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: athrow
      // 37d: return
      // 37e: ldc2_w 1754156233797122343
      // 381: lload 3
      // 382: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 387: athrow
      // 388: fconst_0
      // 389: fstore 26
      // 38b: fload 22
      // 38d: aload 19
      // 38f: ifnonnull 3e4
      // 392: fconst_0
      // 393: lconst_0
      // 394: lload 3
      // 395: lcmp
      // 396: ifgt 3e3
      // 399: fcmpl
      // 39a: ifle 3e0
      // 39d: goto 3aa
      // 3a0: ldc2_w 1754156233797122343
      // 3a3: lload 3
      // 3a4: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: athrow
      // 3aa: aload 0
      // 3ab: lload 17
      // 3ad: iload 5
      // 3af: bipush 2
      // 3b0: anewarray 4
      // 3b3: dup_x1
      // 3b4: swap
      // 3b5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3b8: bipush 1
      // 3b9: swap
      // 3ba: aastore
      // 3bb: dup_x2
      // 3bc: dup_x2
      // 3bd: pop
      // 3be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c1: bipush 0
      // 3c2: swap
      // 3c3: aastore
      // 3c4: invokevirtual a/nR.i ([Ljava/lang/Object;)V
      // 3c7: fload 22
      // 3c9: aload 0
      // 3ca: getfield a/nR.L3 La/iC;
      // 3cd: invokevirtual a/iC.S ()F
      // 3d0: f2d
      // 3d1: aload 0
      // 3d2: getfield a/nR.L3 La/iC;
      // 3d5: invokevirtual a/iC.O ()F
      // 3d8: f2d
      // 3d9: invokestatic java/lang/Math.hypot (DD)D
      // 3dc: d2f
      // 3dd: fmul
      // 3de: fstore 26
      // 3e0: fload 26
      // 3e2: fconst_2
      // 3e3: fadd
      // 3e4: fstore 27
      // 3e6: aload 0
      // 3e7: getfield a/nR.K La/Ra;
      // 3ea: aload 0
      // 3eb: getfield a/nR.LU [F
      // 3ee: iload 25
      // 3f0: faload
      // 3f1: fload 27
      // 3f3: fsub
      // 3f4: aload 0
      // 3f5: getfield a/nR.LU [F
      // 3f8: iload 25
      // 3fa: bipush 1
      // 3fb: iadd
      // 3fc: faload
      // 3fd: fload 27
      // 3ff: fsub
      // 400: aload 0
      // 401: getfield a/nR.LU [F
      // 404: iload 25
      // 406: bipush 2
      // 407: iadd
      // 408: faload
      // 409: aload 0
      // 40a: getfield a/nR.LU [F
      // 40d: iload 25
      // 40f: faload
      // 410: fsub
      // 411: fconst_2
      // 412: fload 27
      // 414: fmul
      // 415: fadd
      // 416: aload 0
      // 417: getfield a/nR.LU [F
      // 41a: iload 25
      // 41c: bipush 3
      // 41d: iadd
      // 41e: faload
      // 41f: aload 0
      // 420: getfield a/nR.LU [F
      // 423: iload 25
      // 425: bipush 1
      // 426: iadd
      // 427: faload
      // 428: fsub
      // 429: fconst_2
      // 42a: fload 27
      // 42c: fmul
      // 42d: fadd
      // 42e: invokevirtual a/Ra.w (FFFF)V
      // 431: aload 0
      // 432: lload 15
      // 434: iload 5
      // 436: aload 0
      // 437: getfield a/nR.K La/Ra;
      // 43a: bipush 3
      // 43b: anewarray 4
      // 43e: dup_x1
      // 43f: swap
      // 440: bipush 2
      // 441: swap
      // 442: aastore
      // 443: dup_x1
      // 444: swap
      // 445: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 448: bipush 1
      // 449: swap
      // 44a: aastore
      // 44b: dup_x2
      // 44c: dup_x2
      // 44d: pop
      // 44e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 451: bipush 0
      // 452: swap
      // 453: aastore
      // 454: invokevirtual a/nR.n ([Ljava/lang/Object;)La/VX;
      // 457: astore 28
      // 459: aload 0
      // 45a: getfield a/nR.Li [Z
      // 45d: iload 5
      // 45f: baload
      // 460: lload 3
      // 461: ldc2_w -3485526791850053447
      // 464: lcmp
      // 465: ifle 4ea
      // 468: aload 19
      // 46a: ifnonnull 4ea
      // 46d: ifeq 4e6
      // 470: goto 47d
      // 473: ldc2_w 1754156233797122343
      // 476: lload 3
      // 477: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47c: athrow
      // 47d: aload 0
      // 47e: getfield a/nR.J La/pY;
      // 481: lload 9
      // 483: aload 23
      // 485: bipush 2
      // 486: anewarray 4
      // 489: dup_x1
      // 48a: swap
      // 48b: bipush 1
      // 48c: swap
      // 48d: aastore
      // 48e: dup_x2
      // 48f: dup_x2
      // 490: pop
      // 491: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 494: bipush 0
      // 495: swap
      // 496: aastore
      // 497: invokevirtual a/pY.f ([Ljava/lang/Object;)La/jI;
      // 49a: astore 29
      // 49c: aload 0
      // 49d: getfield a/nR.Lb La/fc;
      // 4a0: iload 5
      // 4a2: bipush 1
      // 4a3: anewarray 4
      // 4a6: dup_x1
      // 4a7: swap
      // 4a8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4ab: bipush 0
      // 4ac: swap
      // 4ad: aastore
      // 4ae: invokevirtual a/fc.h ([Ljava/lang/Object;)V
      // 4b1: invokestatic a/ia.N ()La/ia;
      // 4b4: invokeinterface a/ia.K ()La/pX; 1
      // 4b9: aload 29
      // 4bb: aload 0
      // 4bc: getfield a/nR.Lb La/fc;
      // 4bf: invokeinterface a/pX.S (La/rq;Ljava/lang/Runnable;)V 3
      // 4c4: aload 0
      // 4c5: getfield a/nR.X La/o6;
      // 4c8: aload 23
      // 4ca: aload 29
      // 4cc: bipush 2
      // 4cd: anewarray 4
      // 4d0: dup_x1
      // 4d1: swap
      // 4d2: bipush 1
      // 4d3: swap
      // 4d4: aastore
      // 4d5: dup_x1
      // 4d6: swap
      // 4d7: bipush 0
      // 4d8: swap
      // 4d9: aastore
      // 4da: invokevirtual a/o6.m ([Ljava/lang/Object;)V
      // 4dd: aload 28
      // 4df: aload 0
      // 4e0: getfield a/nR.X La/o6;
      // 4e3: invokestatic a/CJB.M (La/VX;Ljava/lang/Runnable;)V
      // 4e6: fload 22
      // 4e8: fconst_0
      // 4e9: fcmpl
      // 4ea: ifle 524
      // 4ed: aload 0
      // 4ee: getfield a/nR.q La/vc;
      // 4f1: aload 23
      // 4f3: fload 26
      // 4f5: invokestatic a/G6.B ()D
      // 4f8: d2f
      // 4f9: fmul
      // 4fa: bipush 2
      // 4fb: anewarray 4
      // 4fe: dup_x1
      // 4ff: swap
      // 500: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 503: bipush 1
      // 504: swap
      // 505: aastore
      // 506: dup_x1
      // 507: swap
      // 508: bipush 0
      // 509: swap
      // 50a: aastore
      // 50b: invokevirtual a/vc.F ([Ljava/lang/Object;)V
      // 50e: aload 28
      // 510: aload 0
      // 511: getfield a/nR.q La/vc;
      // 514: invokestatic a/CJB.M (La/VX;Ljava/lang/Runnable;)V
      // 517: goto 524
      // 51a: ldc2_w 1754156233797122343
      // 51d: lload 3
      // 51e: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 523: athrow
      // 524: aload 0
      // 525: getfield a/nR.C La/mT;
      // 528: aload 23
      // 52a: aload 2
      // 52b: fload 21
      // 52d: bipush 3
      // 52e: anewarray 4
      // 531: dup_x1
      // 532: swap
      // 533: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 536: bipush 2
      // 537: swap
      // 538: aastore
      // 539: dup_x1
      // 53a: swap
      // 53b: bipush 1
      // 53c: swap
      // 53d: aastore
      // 53e: dup_x1
      // 53f: swap
      // 540: bipush 0
      // 541: swap
      // 542: aastore
      // 543: invokevirtual a/mT.i ([Ljava/lang/Object;)V
      // 546: aload 28
      // 548: aload 0
      // 549: getfield a/nR.C La/mT;
      // 54c: invokestatic a/CJB.M (La/VX;Ljava/lang/Runnable;)V
      // 54f: aload 0
      // 550: iload 6
      // 552: aload 0
      // 553: getfield a/nR.LU [F
      // 556: iload 25
      // 558: faload
      // 559: fload 26
      // 55b: fsub
      // 55c: aload 0
      // 55d: getfield a/nR.LU [F
      // 560: iload 25
      // 562: bipush 1
      // 563: iadd
      // 564: faload
      // 565: fload 26
      // 567: fsub
      // 568: aload 0
      // 569: getfield a/nR.LU [F
      // 56c: iload 25
      // 56e: bipush 2
      // 56f: iadd
      // 570: faload
      // 571: fload 26
      // 573: fadd
      // 574: aload 0
      // 575: getfield a/nR.LU [F
      // 578: iload 25
      // 57a: bipush 3
      // 57b: iadd
      // 57c: faload
      // 57d: fload 26
      // 57f: fadd
      // 580: bipush 5
      // 581: anewarray 4
      // 584: dup_x1
      // 585: swap
      // 586: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 589: bipush 4
      // 58a: swap
      // 58b: aastore
      // 58c: dup_x1
      // 58d: swap
      // 58e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 591: bipush 3
      // 592: swap
      // 593: aastore
      // 594: dup_x1
      // 595: swap
      // 596: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 599: bipush 2
      // 59a: swap
      // 59b: aastore
      // 59c: dup_x1
      // 59d: swap
      // 59e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 5a1: bipush 1
      // 5a2: swap
      // 5a3: aastore
      // 5a4: dup_x1
      // 5a5: swap
      // 5a6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5a9: bipush 0
      // 5aa: swap
      // 5ab: aastore
      // 5ac: invokevirtual a/nR.q ([Ljava/lang/Object;)V
      // 5af: return
      // 5b0: iload 31
      // 5b2: iload 30
      // 5b4: ixor
      // 5b5: sipush 26134
      // 5b8: ldc2_w 7446417573322335019
      // 5bb: lload 3
      // 5bc: lxor
      // 5bd: invokedynamic i (IJ)I bsm=a/nR.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c2: ixor
      // 5c3: tableswitch 37 0 5 -1130 -840 -961 -1019 -771 -961
      // 5e8: aconst_null
      // 5e9: athrow
      // try (77 -> 83): 84 java/lang/IllegalStateException
      // try (80 -> 89): 89 java/lang/IllegalStateException
      // try (102 -> 106): 107 java/lang/IllegalStateException
      // try (104 -> 116): 117 java/lang/IllegalStateException
      // try (111 -> 122): 123 java/lang/IllegalStateException
      // try (133 -> 136): 137 java/lang/IllegalStateException
      // try (153 -> 162): 163 java/lang/IllegalStateException
      // try (168 -> 176): 181 java/lang/IllegalStateException
      // try (203 -> 211): 212 java/lang/IllegalStateException
      // try (288 -> 291): 292 java/lang/IllegalStateException
      // try (308 -> 317): 318 java/lang/IllegalStateException
      // try (466 -> 480): 481 java/lang/IllegalStateException
      // try (472 -> 486): 486 java/lang/IllegalStateException
      // try (492 -> 502): 503 java/lang/IllegalStateException
      // try (619 -> 630): 631 java/lang/IllegalStateException
      // try (697 -> 723): 724 java/lang/IllegalStateException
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/nR.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -957806237470543266
      // 15: lload 2
      // 16: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: invokestatic a/ia.N ()La/ia;
      // 1e: invokeinterface a/ia.J ()La/nQ; 1
      // 23: astore 5
      // 25: astore 4
      // 27: invokestatic a/G6.B ()D
      // 2a: dstore 6
      // 2c: aload 4
      // 2e: ifnonnull cb
      // 31: aload 5
      // 33: invokeinterface a/nQ.s ()I 1
      // 38: aload 0
      // 39: getfield a/nR.Le I
      // 3c: if_icmpne 98
      // 3f: goto 4c
      // 42: ldc2_w -958081787757046837
      // 45: lload 2
      // 46: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 5
      // 4e: invokeinterface a/nQ.T ()I 1
      // 53: lload 2
      // 54: ldc2_w 1991975070204182457
      // 57: lcmp
      // 58: ifgt 95
      // 5b: aload 4
      // 5d: ifnonnull 95
      // 60: goto 6d
      // 63: ldc2_w -958081787757046837
      // 66: lload 2
      // 67: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: athrow
      // 6d: aload 0
      // 6e: getfield a/nR.N I
      // 71: if_icmpne 98
      // 74: goto 81
      // 77: ldc2_w -958081787757046837
      // 7a: lload 2
      // 7b: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: dload 6
      // 83: aload 0
      // 84: getfield a/nR.S D
      // 87: dcmpl
      // 88: goto 95
      // 8b: ldc2_w -958081787757046837
      // 8e: lload 2
      // 8f: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: ifeq d1
      // 98: aload 0
      // 99: getfield a/nR.LQ [La/VX;
      // 9c: aconst_null
      // 9d: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;Ljava/lang/Object;)V
      // a0: aload 0
      // a1: getfield a/nR.I [La/tQ;
      // a4: aconst_null
      // a5: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;Ljava/lang/Object;)V
      // a8: aload 0
      // a9: aload 5
      // ab: invokeinterface a/nQ.s ()I 1
      // b0: putfield a/nR.Le I
      // b3: aload 0
      // b4: aload 5
      // b6: invokeinterface a/nQ.T ()I 1
      // bb: putfield a/nR.N I
      // be: goto cb
      // c1: ldc2_w -958081787757046837
      // c4: lload 2
      // c5: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: athrow
      // cb: aload 0
      // cc: dload 6
      // ce: putfield a/nR.S D
      // d1: return
      // try (21 -> 28): 29 java/lang/IllegalStateException
      // try (23 -> 41): 42 java/lang/IllegalStateException
      // try (33 -> 49): 50 java/lang/IllegalStateException
      // try (46 -> 58): 59 java/lang/IllegalStateException
      // try (63 -> 80): 81 java/lang/IllegalStateException
   }

   private VX n(Object[] param1) {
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
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: dup
      // 016: bipush 2
      // 017: aaload
      // 018: checkcast a/Ra
      // 01b: astore 5
      // 01d: pop
      // 01e: getstatic a/nR.ab J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: ldc2_w 6910541812712840972
      // 027: lload 3
      // 028: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: iload 2
      // 02e: bipush 4
      // 02f: imul
      // 030: istore 7
      // 032: astore 6
      // 034: iload 7
      // 036: istore 8
      // 038: iload 8
      // 03a: iload 7
      // 03c: bipush 4
      // 03d: iadd
      // 03e: if_icmpge 149
      // 041: iload 8
      // 043: lload 3
      // 044: lconst_1
      // 045: lcmp
      // 046: ifle 16e
      // 049: bipush 4
      // 04a: aload 6
      // 04c: ifnonnull 16d
      // 04f: imul
      // 050: istore 9
      // 052: aload 6
      // 054: aload 0
      // 055: getfield a/nR.LQ [La/VX;
      // 058: iload 8
      // 05a: aaload
      // 05b: astore 10
      // 05d: lconst_0
      // 05e: lload 3
      // 05f: lcmp
      // 060: ifgt 146
      // 063: ifnonnull 144
      // 066: aload 10
      // 068: ifnull 141
      // 06b: goto 078
      // 06e: ldc2_w 6910255585705983641
      // 071: lload 3
      // 072: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: aload 0
      // 079: getfield a/nR.h [F
      // 07c: iload 9
      // 07e: faload
      // 07f: lconst_0
      // 080: lload 3
      // 081: lcmp
      // 082: ifgt 0c3
      // 085: aload 6
      // 087: ifnonnull 0c3
      // 08a: goto 097
      // 08d: ldc2_w 6910255585705983641
      // 090: lload 3
      // 091: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 5
      // 099: invokevirtual a/Ra.v ()F
      // 09c: fcmpl
      // 09d: ifne 141
      // 0a0: goto 0ad
      // 0a3: ldc2_w 6910255585705983641
      // 0a6: lload 3
      // 0a7: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: aload 0
      // 0ae: getfield a/nR.h [F
      // 0b1: iload 9
      // 0b3: bipush 1
      // 0b4: iadd
      // 0b5: faload
      // 0b6: goto 0c3
      // 0b9: ldc2_w 6910255585705983641
      // 0bc: lload 3
      // 0bd: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 6
      // 0c5: ifnonnull 10c
      // 0c8: aload 5
      // 0ca: invokevirtual a/Ra.l ()F
      // 0cd: fcmpl
      // 0ce: ifne 141
      // 0d1: goto 0de
      // 0d4: ldc2_w 6910255585705983641
      // 0d7: lload 3
      // 0d8: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 0
      // 0df: getfield a/nR.h [F
      // 0e2: iload 9
      // 0e4: lconst_1
      // 0e5: lload 3
      // 0e6: lcmp
      // 0e7: ifge 12a
      // 0ea: bipush 2
      // 0eb: aload 6
      // 0ed: ifnonnull 129
      // 0f0: goto 0fd
      // 0f3: ldc2_w 6910255585705983641
      // 0f6: lload 3
      // 0f7: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: iadd
      // 0fe: faload
      // 0ff: goto 10c
      // 102: ldc2_w 6910255585705983641
      // 105: lload 3
      // 106: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: aload 5
      // 10e: invokevirtual a/Ra.c ()F
      // 111: fcmpl
      // 112: ifne 141
      // 115: aload 0
      // 116: getfield a/nR.h [F
      // 119: iload 9
      // 11b: bipush 3
      // 11c: goto 129
      // 11f: ldc2_w 6910255585705983641
      // 122: lload 3
      // 123: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: iadd
      // 12a: faload
      // 12b: aload 5
      // 12d: invokevirtual a/Ra.n ()F
      // 130: fcmpl
      // 131: ifne 141
      // 134: aload 10
      // 136: areturn
      // 137: ldc2_w 6910255585705983641
      // 13a: lload 3
      // 13b: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: iinc 8 1
      // 144: aload 6
      // 146: ifnull 038
      // 149: iload 7
      // 14b: aload 0
      // 14c: getfield a/nR.o [I
      // 14f: iload 2
      // 150: iaload
      // 151: lload 3
      // 152: lconst_1
      // 153: lcmp
      // 154: ifle 04a
      // 157: iadd
      // 158: istore 8
      // 15a: aload 0
      // 15b: getfield a/nR.o [I
      // 15e: iload 2
      // 15f: aload 0
      // 160: getfield a/nR.o [I
      // 163: iload 2
      // 164: iaload
      // 165: bipush 1
      // 166: iadd
      // 167: bipush 4
      // 168: irem
      // 169: iastore
      // 16a: iload 8
      // 16c: bipush 4
      // 16d: imul
      // 16e: istore 9
      // 170: aload 5
      // 172: invokestatic a/CJB.Y (La/Ra;)La/VX;
      // 175: astore 10
      // 177: aload 0
      // 178: getfield a/nR.LQ [La/VX;
      // 17b: iload 8
      // 17d: aload 10
      // 17f: aastore
      // 180: aload 0
      // 181: getfield a/nR.h [F
      // 184: iload 9
      // 186: aload 5
      // 188: invokevirtual a/Ra.v ()F
      // 18b: fastore
      // 18c: aload 0
      // 18d: getfield a/nR.h [F
      // 190: iload 9
      // 192: bipush 1
      // 193: iadd
      // 194: aload 5
      // 196: invokevirtual a/Ra.l ()F
      // 199: fastore
      // 19a: aload 0
      // 19b: getfield a/nR.h [F
      // 19e: iload 9
      // 1a0: bipush 2
      // 1a1: iadd
      // 1a2: aload 5
      // 1a4: invokevirtual a/Ra.c ()F
      // 1a7: fastore
      // 1a8: aload 0
      // 1a9: getfield a/nR.h [F
      // 1ac: iload 9
      // 1ae: bipush 3
      // 1af: iadd
      // 1b0: aload 5
      // 1b2: invokevirtual a/Ra.n ()F
      // 1b5: fastore
      // 1b6: aload 10
      // 1b8: areturn
      // try (58 -> 61): 62 java/lang/IllegalStateException
      // try (59 -> 76): 77 java/lang/IllegalStateException
      // try (66 -> 85): 86 java/lang/IllegalStateException
      // try (81 -> 96): 97 java/lang/IllegalStateException
      // try (101 -> 107): 108 java/lang/IllegalStateException
      // try (103 -> 122): 123 java/lang/IllegalStateException
      // try (112 -> 129): 130 java/lang/IllegalStateException
      // try (134 -> 142): 143 java/lang/IllegalStateException
      // try (147 -> 155): 155 java/lang/IllegalStateException
   }

   private void S(Object[] var1) {
      long var2 = (Long)var1[0];
      int var4 = (Integer)var1[1];
      var2 = ab ^ var2;
      long var5 = var2 ^ 101943359995680L;
      long var7 = var2 ^ 98418634302402L;
      long var9 = var2 ^ 129109461402594L;
      yG var12 = this.f[var4];
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = var9;
      this.i(var10004);
      double var13 = G6.B();
      nQ var15 = ia.N().J();
      int var16 = Math.max(var15.s(), var15.T());
      double var10001 = var12.jw() * Math.hypot(this.L3.S(), this.L3.O()) * var13;
      var10004 = new Object[]{null, null, var16};
      var10004[1] = var10001;
      var10004[0] = var5;
      int var17 = l(var10004);
      AY[] var10000 = c<"é">(-6994825463348306426L, var2);
      double var10002 = var12.jC() * Math.hypot(this.L3.o(), this.L3.J()) * var13;
      Object[] var10005 = new Object[]{null, null, var16};
      var10005[1] = var10002;
      var10005[0] = var5;
      int var18 = l(var10005);
      AY[] var11 = var10000;

      label22: {
         try {
            var22 = var17;
            if (var11 != null) {
               break label22;
            }

            if (var17 == 0) {
               return;
            }
         } catch (IllegalStateException var20) {
            throw c<"é">(var20, -6995103212792037485L, var2);
         }

         var22 = var18;
      }

      if (var22 != 0) {
         this.Lq.Y();
         jI var19 = this.J.r(new Object[]{var7});
         Bk var23 = this.Lx;
         WF var24 = this.t[var4];
         Object[] var10006 = new Object[]{null, null, null, var18};
         var10006[2] = var17;
         var10006[1] = var19;
         var10006[0] = var24;
         var23.s(var10006);
         ia.N().K().S(var19, this.Lx);
         this.LC.c(this.Lq, var12, var19, 0.0F, 1.0F, (float)var17 / var19.T(), 1.0F - (float)var18 / var19.n(), this.L3, this.g[var4]);
      }
   }

   private static int l(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Double
      // 11: invokevirtual java/lang/Double.doubleValue ()D
      // 14: dstore 3
      // 15: pop
      // 16: getstatic a/nR.ab J
      // 19: lload 1
      // 1a: lxor
      // 1b: lstore 1
      // 1c: ldc2_w -499538720225936902
      // 1f: lload 1
      // 20: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 6
      // 27: dload 3
      // 28: dconst_0
      // 29: aload 6
      // 2b: ifnonnull 62
      // 2e: dcmpl
      // 2f: ifle 69
      // 32: goto 3f
      // 35: ldc2_w -499813987178555281
      // 38: lload 1
      // 39: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: dload 3
      // 40: ldc2_w 0.001
      // 43: dsub
      // 44: invokestatic java/lang/Math.ceil (D)D
      // 47: aload 0
      // 48: bipush 2
      // 49: aaload
      // 4a: checkcast java/lang/Integer
      // 4d: invokevirtual java/lang/Integer.intValue ()I
      // 50: bipush 1
      // 51: invokestatic java/lang/Math.max (II)I
      // 54: i2d
      // 55: goto 62
      // 58: ldc2_w -499813987178555281
      // 5b: lload 1
      // 5c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: invokestatic java/lang/Math.min (DD)D
      // 65: d2i
      // 66: goto 6a
      // 69: bipush 0
      // 6a: ireturn
      // try (22 -> 28): 29 java/lang/IllegalStateException
      // try (26 -> 45): 46 java/lang/IllegalStateException
   }

   private int R(Object[] var1) {
      int var6 = (Integer)var1[7];
      WC var9 = (WC)var1[1];
      float var7 = (Float)var1[4];
      int var5 = (Integer)var1[2];
      float var4 = (Float)var1[5];
      int var2 = (Integer)var1[8];
      float var3 = (Float)var1[3];
      int var8 = (Integer)var1[0];
      CNw var10 = (CNw)var1[6];
      long var11 = ((long)var8 << 48 | (long)var5 << 48 >>> 16 | (long)var6 << 32 >>> 32) ^ ab;
      long var13 = var11 ^ 10429850217998L;
      long var15 = var11 ^ 42962863245385L;
      int var17 = this.N(new Object[]{var15});
      int var18 = var17 * b<"i">(4582, 2683031577076593049L ^ var11);
      iC var19 = var9.l(new Object[0]);
      this.T[var18 + 0] = var3;
      this.T[var18 + 1] = var7;
      this.T[var18 + 2] = var4;
      this.T[var18 + 3] = var19.S();
      this.T[var18 + 4] = var19.O();
      this.T[var18 + 5] = var19.o();
      this.T[var18 + b<"i">(18440, 6263518328558954610L ^ var11)] = var19.J();
      this.T[var18 + b<"i">(7886, 3493429683022397116L ^ var11)] = var19.q();
      this.T[var18 + b<"i">(1792, 4035620852124968810L ^ var11)] = var19.z();
      this.Lj[var17] = (byte)var2;
      this.Lo[var17] = var10;
      tQ[] var10000 = this.g;
      Object[] var10007 = new Object[]{null, var13, var9};
      var10007[0] = var17;
      var10000[var17] = this.u(var10007);
      return var17;
   }

   private int N(Object[] param1) {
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
      // 0c: getstatic a/nR.ab J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w 62456694023207
      // 17: lxor
      // 18: lstore 4
      // 1a: pop2
      // 1b: ldc2_w -1327076542010610306
      // 1e: lload 2
      // 1f: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: astore 6
      // 26: aload 0
      // 27: aload 6
      // 29: ifnonnull 53
      // 2c: getfield a/nR.u Z
      // 2f: ifeq 52
      // 32: goto 3f
      // 35: ldc2_w -1327362223589929749
      // 38: lload 2
      // 39: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: new java/lang/IllegalStateException
      // 42: dup
      // 43: aconst_null
      // 44: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 47: athrow
      // 48: ldc2_w -1327362223589929749
      // 4b: lload 2
      // 4c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: aload 6
      // 55: ifnonnull 91
      // 58: getfield a/nR.Lk I
      // 5b: aload 0
      // 5c: getfield a/nR.Lo [La/CNw;
      // 5f: arraylength
      // 60: if_icmpne 90
      // 63: goto 70
      // 66: ldc2_w -1327362223589929749
      // 69: lload 2
      // 6a: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: lload 4
      // 73: bipush 1
      // 74: anewarray 4
      // 77: dup_x2
      // 78: dup_x2
      // 79: pop
      // 7a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7d: bipush 0
      // 7e: swap
      // 7f: aastore
      // 80: invokevirtual a/nR.d ([Ljava/lang/Object;)V
      // 83: goto 90
      // 86: ldc2_w -1327362223589929749
      // 89: lload 2
      // 8a: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: aload 0
      // 91: dup
      // 92: getfield a/nR.Lk I
      // 95: dup_x1
      // 96: bipush 1
      // 97: iadd
      // 98: putfield a/nR.Lk I
      // 9b: ireturn
      // try (22 -> 27): 28 java/lang/IllegalStateException
      // try (25 -> 37): 37 java/lang/IllegalStateException
      // try (42 -> 49): 50 java/lang/IllegalStateException
      // try (44 -> 66): 67 java/lang/IllegalStateException
   }

   private void H(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 4
      // 16: pop
      // 17: getstatic a/nR.ab J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: ldc2_w -4824927969742193183
      // 20: lload 2
      // 21: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: astore 5
      // 28: aload 0
      // 29: aload 5
      // 2b: ifnonnull 68
      // 2e: getfield a/nR.D I
      // 31: aload 0
      // 32: getfield a/nR.i [I
      // 35: arraylength
      // 36: if_icmpne 67
      // 39: goto 46
      // 3c: ldc2_w -4824643353180562316
      // 3f: lload 2
      // 40: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 0
      // 47: aload 0
      // 48: getfield a/nR.i [I
      // 4b: aload 0
      // 4c: getfield a/nR.i [I
      // 4f: arraylength
      // 50: bipush 2
      // 51: invokestatic java/lang/Math.multiplyExact (II)I
      // 54: invokestatic java/util/Arrays.copyOf ([II)[I
      // 57: putfield a/nR.i [I
      // 5a: goto 67
      // 5d: ldc2_w -4824643353180562316
      // 60: lload 2
      // 61: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: athrow
      // 67: aload 0
      // 68: getfield a/nR.i [I
      // 6b: aload 0
      // 6c: dup
      // 6d: getfield a/nR.D I
      // 70: dup_x1
      // 71: bipush 1
      // 72: iadd
      // 73: putfield a/nR.D I
      // 76: iload 4
      // 78: iastore
      // 79: return
      // try (22 -> 30): 31 java/lang/IllegalStateException
      // try (25 -> 45): 46 java/lang/IllegalStateException
   }

   private void i(Object[] var1) {
      int var4 = (Integer)var1[1];
      long var2 = (Long)var1[0];
      var2 = ab ^ var2;
      int var5 = var4 * b<"i">(4582, 2683156750220675402L ^ var2);
      this.L3
         .t(
            this.T[var5 + 3],
            this.T[var5 + 4],
            this.T[var5 + 5],
            this.T[var5 + b<"i">(18440, 6263393705297809569L ^ var2)],
            this.T[var5 + b<"i">(7886, 3493473972267042415L ^ var2)],
            this.T[var5 + b<"i">(1792, 4035524404930109369L ^ var2)]
         );
      this.A.t(1.0F, 0.0F, 0.0F, 1.0F, this.T[var5 + 0], this.T[var5 + 1]);
      this.L3.u(this.A);
   }

   private void x(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast a/gP
      // 011: astore 7
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 6
      // 01e: dup
      // 01f: bipush 0
      // 020: aaload
      // 021: checkcast java/lang/Integer
      // 024: invokevirtual java/lang/Integer.intValue ()I
      // 027: istore 5
      // 029: pop
      // 02a: getstatic a/nR.ab J
      // 02d: lload 2
      // 02e: lxor
      // 02f: lstore 2
      // 030: lload 2
      // 031: dup2
      // 032: ldc2_w 102017520731896
      // 035: lxor
      // 036: lstore 8
      // 038: pop2
      // 039: ldc2_w -7208210312069883108
      // 03c: lload 2
      // 03d: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: astore 10
      // 044: aload 10
      // 046: aload 0
      // 047: getfield a/nR.Lo [La/CNw;
      // 04a: iload 5
      // 04c: aaload
      // 04d: astore 11
      // 04f: ifnonnull 08f
      // 052: aload 11
      // 054: invokevirtual a/CNw.e ()Z
      // 057: ifne 072
      // 05a: goto 067
      // 05d: ldc2_w -7208487202352383351
      // 060: lload 2
      // 061: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: return
      // 068: ldc2_w -7208487202352383351
      // 06b: lload 2
      // 06c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 0
      // 073: lload 8
      // 075: iload 5
      // 077: bipush 2
      // 078: anewarray 4
      // 07b: dup_x1
      // 07c: swap
      // 07d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 080: bipush 1
      // 081: swap
      // 082: aastore
      // 083: dup_x2
      // 084: dup_x2
      // 085: pop
      // 086: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 089: bipush 0
      // 08a: swap
      // 08b: aastore
      // 08c: invokevirtual a/nR.i ([Ljava/lang/Object;)V
      // 08f: ldc_w NaN
      // 092: fstore 12
      // 094: ldc_w NaN
      // 097: fstore 13
      // 099: aload 0
      // 09a: aload 10
      // 09c: ifnonnull 0c8
      // 09f: getfield a/nR.e [F
      // 0a2: iload 5
      // 0a4: bipush 2
      // 0a5: imul
      // 0a6: faload
      // 0a7: invokestatic java/lang/Float.isNaN (F)Z
      // 0aa: ifne 111
      // 0ad: goto 0ba
      // 0b0: ldc2_w -7208487202352383351
      // 0b3: lload 2
      // 0b4: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: aload 0
      // 0bb: goto 0c8
      // 0be: ldc2_w -7208487202352383351
      // 0c1: lload 2
      // 0c2: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: getfield a/nR.L3 La/iC;
      // 0cb: invokevirtual a/iC.S ()F
      // 0ce: f2d
      // 0cf: aload 0
      // 0d0: getfield a/nR.L3 La/iC;
      // 0d3: invokevirtual a/iC.O ()F
      // 0d6: f2d
      // 0d7: invokestatic java/lang/Math.hypot (DD)D
      // 0da: d2f
      // 0db: ldc_w 1.0E-6
      // 0de: invokestatic java/lang/Math.max (FF)F
      // 0e1: fstore 14
      // 0e3: aload 0
      // 0e4: getfield a/nR.L3 La/iC;
      // 0e7: invokevirtual a/iC.q ()F
      // 0ea: aload 0
      // 0eb: getfield a/nR.e [F
      // 0ee: iload 5
      // 0f0: bipush 2
      // 0f1: imul
      // 0f2: faload
      // 0f3: fload 14
      // 0f5: fmul
      // 0f6: fadd
      // 0f7: fstore 12
      // 0f9: aload 0
      // 0fa: getfield a/nR.L3 La/iC;
      // 0fd: invokevirtual a/iC.q ()F
      // 100: aload 0
      // 101: getfield a/nR.e [F
      // 104: iload 5
      // 106: bipush 2
      // 107: imul
      // 108: bipush 1
      // 109: iadd
      // 10a: faload
      // 10b: fload 14
      // 10d: fmul
      // 10e: fadd
      // 10f: fstore 13
      // 111: aload 11
      // 113: invokevirtual a/CNw.x ()La/ac;
      // 116: getstatic a/ac.z La/ac;
      // 119: if_acmpne 155
      // 11c: aload 0
      // 11d: getfield a/nR.L1 La/Gi;
      // 120: aload 0
      // 121: getfield a/nR.L3 La/iC;
      // 124: aload 11
      // 126: aload 7
      // 128: invokevirtual a/gP.o ()F
      // 12b: f2d
      // 12c: ldc2_w 1.0E-6
      // 12f: invokestatic java/lang/Math.max (DD)D
      // 132: aload 7
      // 134: invokevirtual a/gP.i ()F
      // 137: f2d
      // 138: ldc2_w 1.0E-6
      // 13b: invokestatic java/lang/Math.max (DD)D
      // 13e: aload 0
      // 13f: getfield a/nR.g [La/tQ;
      // 142: iload 5
      // 144: aaload
      // 145: invokevirtual a/Gi.X (La/iC;La/CNw;DDLa/tQ;)La/Gi;
      // 148: goto 169
      // 14b: ldc2_w -7208487202352383351
      // 14e: lload 2
      // 14f: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: aload 0
      // 156: getfield a/nR.L1 La/Gi;
      // 159: aload 0
      // 15a: getfield a/nR.L3 La/iC;
      // 15d: aload 11
      // 15f: aload 0
      // 160: getfield a/nR.g [La/tQ;
      // 163: iload 5
      // 165: aaload
      // 166: invokevirtual a/Gi.F (La/iC;La/CNw;La/tQ;)La/Gi;
      // 169: astore 14
      // 16b: aload 14
      // 16d: fload 12
      // 16f: fload 13
      // 171: invokevirtual a/Gi.Z (FF)La/Gi;
      // 174: pop
      // 175: iload 6
      // 177: istore 15
      // 179: iload 15
      // 17b: aload 1
      // 17c: bipush 4
      // 17d: aaload
      // 17e: checkcast java/lang/Integer
      // 181: invokevirtual java/lang/Integer.intValue ()I
      // 184: aload 7
      // 186: invokevirtual a/gP.z ()I
      // 189: invokestatic java/lang/Math.min (II)I
      // 18c: if_icmpge 207
      // 18f: aload 7
      // 191: iload 15
      // 193: invokevirtual a/gP.i (I)La/k_;
      // 196: astore 16
      // 198: aload 10
      // 19a: lload 2
      // 19b: lconst_1
      // 19c: lcmp
      // 19d: iflt 204
      // 1a0: ifnonnull 202
      // 1a3: aload 0
      // 1a4: getfield a/nR.LK La/BU;
      // 1a7: aload 16
      // 1a9: aload 7
      // 1ab: iload 15
      // 1ad: invokevirtual a/gP.H (I)F
      // 1b0: f2d
      // 1b1: aload 7
      // 1b3: aload 7
      // 1b5: iload 15
      // 1b7: invokevirtual a/gP.b (I)I
      // 1ba: invokevirtual a/gP.K (I)F
      // 1bd: f2d
      // 1be: aload 7
      // 1c0: invokevirtual a/gP.M ()F
      // 1c3: f2d
      // 1c4: invokevirtual a/BU.K (La/k_;DDD)Z
      // 1c7: ifeq 1ff
      // 1ca: goto 1d7
      // 1cd: ldc2_w -7208487202352383351
      // 1d0: lload 2
      // 1d1: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: athrow
      // 1d7: aload 7
      // 1d9: iload 15
      // 1db: invokevirtual a/gP.B (I)La/L4;
      // 1de: checkcast a/CNo
      // 1e1: astore 17
      // 1e3: aload 0
      // 1e4: getfield a/nR.Lq La/CJ9;
      // 1e7: aload 14
      // 1e9: aload 0
      // 1ea: getfield a/nR.LK La/BU;
      // 1ed: aload 17
      // 1ef: invokevirtual a/CNo.A ()La/yZ;
      // 1f2: aload 17
      // 1f4: invokevirtual a/CNo.t ()La/FZ;
      // 1f7: invokevirtual a/FZ.F ()F
      // 1fa: aload 16
      // 1fc: invokevirtual a/CJ9.h (La/Gi;La/BU;La/yZ;FLa/k_;)V
      // 1ff: iinc 15 1
      // 202: aload 10
      // 204: ifnull 179
      // 207: return
      // try (45 -> 49): 50 java/lang/IllegalStateException
      // try (46 -> 55): 55 java/lang/IllegalStateException
      // try (82 -> 92): 93 java/lang/IllegalStateException
      // try (85 -> 98): 99 java/lang/IllegalStateException
      // try (143 -> 168): 168 java/lang/IllegalStateException
      // try (204 -> 228): 229 java/lang/IllegalStateException
   }

   private tQ u(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast a/WC
      // 011: astore 2
      // 012: dup
      // 013: bipush 0
      // 014: aaload
      // 015: checkcast java/lang/Integer
      // 018: invokevirtual java/lang/Integer.intValue ()I
      // 01b: istore 5
      // 01d: pop
      // 01e: getstatic a/nR.ab J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: lload 3
      // 025: dup2
      // 026: ldc2_w 54352506099279
      // 029: lxor
      // 02a: lstore 6
      // 02c: pop2
      // 02d: ldc2_w 5463544222588308281
      // 030: lload 3
      // 031: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: astore 8
      // 038: aload 2
      // 039: bipush 0
      // 03a: anewarray 4
      // 03d: invokevirtual a/WC.E ([Ljava/lang/Object;)Z
      // 040: ifne 052
      // 043: aload 0
      // 044: getfield a/nR.w La/tQ;
      // 047: areturn
      // 048: ldc2_w 5463831136957491884
      // 04b: lload 3
      // 04c: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: aload 0
      // 053: getfield a/nR.I [La/tQ;
      // 056: iload 5
      // 058: aaload
      // 059: astore 9
      // 05b: aload 9
      // 05d: lload 3
      // 05e: lconst_1
      // 05f: lcmp
      // 060: iflt 07a
      // 063: aload 8
      // 065: ifnonnull 07a
      // 068: ifnull 0c1
      // 06b: goto 078
      // 06e: ldc2_w 5463831136957491884
      // 071: lload 3
      // 072: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: aload 9
      // 07a: invokevirtual a/tQ.el ()La/AF;
      // 07d: aload 0
      // 07e: getfield a/nR.w La/tQ;
      // 081: invokevirtual a/tQ.el ()La/AF;
      // 084: if_acmpne 0c1
      // 087: aload 2
      // 088: aload 9
      // 08a: invokevirtual a/tQ.Fx ()La/VX;
      // 08d: lload 6
      // 08f: bipush 2
      // 090: anewarray 4
      // 093: dup_x2
      // 094: dup_x2
      // 095: pop
      // 096: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 099: bipush 1
      // 09a: swap
      // 09b: aastore
      // 09c: dup_x1
      // 09d: swap
      // 09e: bipush 0
      // 09f: swap
      // 0a0: aastore
      // 0a1: invokevirtual a/WC.k ([Ljava/lang/Object;)Z
      // 0a4: ifeq 0c1
      // 0a7: goto 0b4
      // 0aa: ldc2_w 5463831136957491884
      // 0ad: lload 3
      // 0ae: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 9
      // 0b6: areturn
      // 0b7: ldc2_w 5463831136957491884
      // 0ba: lload 3
      // 0bb: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: new a/Ra
      // 0c4: dup
      // 0c5: aload 2
      // 0c6: bipush 0
      // 0c7: anewarray 4
      // 0ca: invokevirtual a/WC.E ([Ljava/lang/Object;)F
      // 0cd: aload 2
      // 0ce: bipush 0
      // 0cf: anewarray 4
      // 0d2: invokevirtual a/WC.Q ([Ljava/lang/Object;)F
      // 0d5: aload 2
      // 0d6: bipush 0
      // 0d7: anewarray 4
      // 0da: invokevirtual a/WC.B ([Ljava/lang/Object;)F
      // 0dd: aload 2
      // 0de: bipush 0
      // 0df: anewarray 4
      // 0e2: invokevirtual a/WC.E ([Ljava/lang/Object;)F
      // 0e5: fsub
      // 0e6: aload 2
      // 0e7: bipush 0
      // 0e8: anewarray 4
      // 0eb: invokevirtual a/WC.G ([Ljava/lang/Object;)F
      // 0ee: aload 2
      // 0ef: bipush 0
      // 0f0: anewarray 4
      // 0f3: invokevirtual a/WC.Q ([Ljava/lang/Object;)F
      // 0f6: fsub
      // 0f7: invokespecial a/Ra.<init> (FFFF)V
      // 0fa: invokestatic a/CJB.Y (La/Ra;)La/VX;
      // 0fd: astore 10
      // 0ff: aload 2
      // 100: bipush 0
      // 101: anewarray 4
      // 104: invokevirtual a/WC.v ([Ljava/lang/Object;)Z
      // 107: ifeq 119
      // 10a: aload 10
      // 10c: aload 2
      // 10d: bipush 0
      // 10e: anewarray 4
      // 111: invokevirtual a/WC.n ([Ljava/lang/Object;)La/lO;
      // 114: invokevirtual a/VX.I (La/lO;)La/VX;
      // 117: astore 10
      // 119: new a/tQ
      // 11c: dup
      // 11d: aload 10
      // 11f: aload 0
      // 120: getfield a/nR.w La/tQ;
      // 123: invokevirtual a/tQ.el ()La/AF;
      // 126: invokespecial a/tQ.<init> (La/VX;La/AF;)V
      // 129: astore 11
      // 12b: aload 0
      // 12c: getfield a/nR.I [La/tQ;
      // 12f: iload 5
      // 131: aload 11
      // 133: aastore
      // 134: aload 11
      // 136: areturn
      // try (33 -> 41): 41 java/lang/IllegalStateException
      // try (50 -> 58): 59 java/lang/IllegalStateException
      // try (64 -> 89): 90 java/lang/IllegalStateException
      // try (69 -> 96): 96 java/lang/IllegalStateException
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
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Float
      // 007: invokevirtual java/lang/Float.floatValue ()F
      // 00a: fstore 9
      // 00c: dup
      // 00d: bipush 6
      // 00f: aaload
      // 010: checkcast java/lang/Float
      // 013: invokevirtual java/lang/Float.floatValue ()F
      // 016: fstore 8
      // 018: dup
      // 019: bipush 2
      // 01a: aaload
      // 01b: checkcast java/lang/Float
      // 01e: invokevirtual java/lang/Float.floatValue ()F
      // 021: fstore 2
      // 022: dup
      // 023: bipush 5
      // 024: aaload
      // 025: checkcast java/lang/Float
      // 028: invokevirtual java/lang/Float.floatValue ()F
      // 02b: fstore 3
      // 02c: dup
      // 02d: bipush 4
      // 02e: aaload
      // 02f: checkcast a/G4
      // 032: astore 6
      // 034: dup
      // 035: bipush 0
      // 036: aaload
      // 037: checkcast java/lang/Integer
      // 03a: invokevirtual java/lang/Integer.intValue ()I
      // 03d: istore 7
      // 03f: dup
      // 040: bipush 1
      // 041: aaload
      // 042: checkcast java/lang/Long
      // 045: invokevirtual java/lang/Long.longValue ()J
      // 048: lstore 4
      // 04a: pop
      // 04b: getstatic a/nR.ab J
      // 04e: lload 4
      // 050: lxor
      // 051: lstore 4
      // 053: ldc2_w -3693205947827680172
      // 056: lload 4
      // 058: invokedynamic é (JJ)[La/AY; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: aload 0
      // 05e: getfield a/nR.f [La/yG;
      // 061: iload 7
      // 063: aaload
      // 064: astore 11
      // 066: astore 10
      // 068: aload 11
      // 06a: aload 10
      // 06c: ifnonnull 082
      // 06f: ifnull 15f
      // 072: goto 080
      // 075: ldc2_w -3693482485556089407
      // 078: lload 4
      // 07a: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: aload 11
      // 082: invokevirtual a/yG.jw ()D
      // 085: fload 2
      // 086: f2d
      // 087: dcmpl
      // 088: aload 10
      // 08a: ifnonnull 162
      // 08d: ifne 15f
      // 090: goto 09e
      // 093: ldc2_w -3693482485556089407
      // 096: lload 4
      // 098: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 11
      // 0a0: invokevirtual a/yG.jC ()D
      // 0a3: fload 9
      // 0a5: f2d
      // 0a6: dcmpl
      // 0a7: aload 10
      // 0a9: ifnonnull 162
      // 0ac: goto 0ba
      // 0af: ldc2_w -3693482485556089407
      // 0b2: lload 4
      // 0b4: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: athrow
      // 0ba: ifne 15f
      // 0bd: goto 0cb
      // 0c0: ldc2_w -3693482485556089407
      // 0c3: lload 4
      // 0c5: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: aload 6
      // 0cd: aload 0
      // 0ce: getfield a/nR.j [La/G4;
      // 0d1: iload 7
      // 0d3: aaload
      // 0d4: invokevirtual a/G4.equals (Ljava/lang/Object;)Z
      // 0d7: aload 10
      // 0d9: ifnonnull 162
      // 0dc: goto 0ea
      // 0df: ldc2_w -3693482485556089407
      // 0e2: lload 4
      // 0e4: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: ifeq 15f
      // 0ed: goto 0fb
      // 0f0: ldc2_w -3693482485556089407
      // 0f3: lload 4
      // 0f5: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: getfield a/nR.LD [F
      // 0ff: iload 7
      // 101: faload
      // 102: fload 3
      // 103: aload 10
      // 105: ifnonnull 161
      // 108: goto 116
      // 10b: ldc2_w -3693482485556089407
      // 10e: lload 4
      // 110: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: fcmpl
      // 117: ifne 15f
      // 11a: goto 128
      // 11d: ldc2_w -3693482485556089407
      // 120: lload 4
      // 122: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: aload 11
      // 12a: invokevirtual a/yG.jY ()D
      // 12d: fload 8
      // 12f: f2d
      // 130: dcmpl
      // 131: ldc2_w -596701425902324773
      // 134: lload 4
      // 136: lcmp
      // 137: ifgt 162
      // 13a: aload 10
      // 13c: ifnonnull 162
      // 13f: goto 14d
      // 142: ldc2_w -3693482485556089407
      // 145: lload 4
      // 147: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: ifne 15f
      // 150: goto 15e
      // 153: ldc2_w -3693482485556089407
      // 156: lload 4
      // 158: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: return
      // 15f: fload 3
      // 160: fconst_0
      // 161: fcmpl
      // 162: ifle 176
      // 165: getstatic a/lx.Y La/lx;
      // 168: goto 179
      // 16b: ldc2_w -3693482485556089407
      // 16e: lload 4
      // 170: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=a/nR.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: athrow
      // 176: getstatic a/lx.T La/lx;
      // 179: astore 12
      // 17b: aload 0
      // 17c: getfield a/nR.f [La/yG;
      // 17f: iload 7
      // 181: new a/yG
      // 184: dup
      // 185: dconst_0
      // 186: dconst_0
      // 187: fload 2
      // 188: f2d
      // 189: fload 9
      // 18b: f2d
      // 18c: aload 12
      // 18e: aload 6
      // 190: fload 2
      // 191: f2d
      // 192: fload 9
      // 194: f2d
      // 195: invokevirtual a/G4.M (DD)La/G4;
      // 198: fload 3
      // 199: f2d
      // 19a: fload 8
      // 19c: f2d
      // 19d: invokespecial a/yG.<init> (DDDDLa/lx;La/G4;DD)V
      // 1a0: aastore
      // 1a1: aload 0
      // 1a2: getfield a/nR.j [La/G4;
      // 1a5: iload 7
      // 1a7: aload 6
      // 1a9: aastore
      // 1aa: aload 0
      // 1ab: getfield a/nR.LD [F
      // 1ae: iload 7
      // 1b0: fload 3
      // 1b1: fastore
      // 1b2: return
      // try (56 -> 60): 61 java/lang/IllegalStateException
      // try (66 -> 73): 74 java/lang/IllegalStateException
      // try (72 -> 85): 86 java/lang/IllegalStateException
      // try (78 -> 91): 92 java/lang/IllegalStateException
      // try (90 -> 104): 105 java/lang/IllegalStateException
      // try (96 -> 110): 111 java/lang/IllegalStateException
      // try (109 -> 122): 123 java/lang/IllegalStateException
      // try (115 -> 129): 130 java/lang/IllegalStateException
      // try (127 -> 145): 146 java/lang/IllegalStateException
      // try (134 -> 151): 152 java/lang/IllegalStateException
      // try (160 -> 163): 163 java/lang/IllegalStateException
   }

   private void d(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = ab ^ var2;
      int var4 = Math.multiplyExact(this.Lo.length, 2);
      this.T = Arrays.copyOf(this.T, Math.multiplyExact(var4, b<"i">(4582, 2683042429504986615L ^ var2)));
      this.Lj = Arrays.copyOf(this.Lj, var4);
      this.V = Arrays.copyOf(this.V, var4);
      this.Li = Arrays.copyOf(this.Li, var4);
      this.Lo = Arrays.copyOf(this.Lo, var4);
      this.g = Arrays.copyOf(this.g, var4);
      this.O = Arrays.copyOf(this.O, var4);
      this.Lz = Arrays.copyOf(this.Lz, var4);
      this.z = Arrays.copyOf(this.z, var4);
      this.e = Arrays.copyOf(this.e, Math.multiplyExact(var4, 2));
      this.t = Arrays.copyOf(this.t, var4);
      this.l = Arrays.copyOf(this.l, var4);
      this.Lh = Arrays.copyOf(this.Lh, var4);
      this.F = Arrays.copyOf(this.F, Math.multiplyExact(var4, 4));
      this.LL = Arrays.copyOf(this.LL, var4);
      this.LQ = Arrays.copyOf(this.LQ, Math.multiplyExact(var4, 4));
      this.h = Arrays.copyOf(this.h, Math.multiplyExact(var4, b<"i">(22424, 4819469225061866374L ^ var2)));
      this.o = Arrays.copyOf(this.o, var4);
      this.c = Arrays.copyOf(this.c, var4);
      this.LT = Arrays.copyOf(this.LT, var4);
      this.L = Arrays.copyOf(this.L, var4);
      this.H = Arrays.copyOf(this.H, var4);
      this.f = Arrays.copyOf(this.f, var4);
      this.j = Arrays.copyOf(this.j, var4);
      this.LD = Arrays.copyOf(this.LD, var4);
      this.I = Arrays.copyOf(this.I, var4);
   }

   static {
      long var20 = ab ^ 103659661984053L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[2];
      int var16 = 0;
      String var15 = "\u009a\u0015\u009e\u00ad/\u0007%)zpýûN>Ö\u001fáì)\f\fM²\u0082l\u0000 ´l\u001fJf\u0080º\u0002&\u0082@>´|\u0096\u009dç&Á¶\u00950\u007få\u001cä¾\tÐhØ\u0089.è=Ï\u009bØ\u0014z1h§\u009f\u008fF8Ï\u0002áj®)û\u00914\u0011`\u001c_\"\u0084\u000e\u0087\u0003f.\u001a[\u009aØ\u001e\u0007\u0012xÞ|¥\u0010b\u0098rßºJ(óÎ:|\u0003\u0097\u000b¤°\u0014</R\u0095Å&ì¨ÁT\u0010DñÉ\u0097ß\u009b©\u0096\u0085\u009d\u0003\u0002·,êÕðÞ5ôº%\u0093\u0017]tZ";
      int var17 = "\u009a\u0015\u009e\u00ad/\u0007%)zpýûN>Ö\u001fáì)\f\fM²\u0082l\u0000 ´l\u001fJf\u0080º\u0002&\u0082@>´|\u0096\u009dç&Á¶\u00950\u007få\u001cä¾\tÐhØ\u0089.è=Ï\u009bØ\u0014z1h§\u009f\u008fF8Ï\u0002áj®)û\u00914\u0011`\u001c_\"\u0084\u000e\u0087\u0003f.\u001a[\u009aØ\u001e\u0007\u0012xÞ|¥\u0010b\u0098rßºJ(óÎ:|\u0003\u0097\u000b¤°\u0014</R\u0095Å&ì¨ÁT\u0010DñÉ\u0097ß\u009b©\u0096\u0085\u009d\u0003\u0002·,êÕðÞ5ôº%\u0093\u0017]tZ"
         .length();
      char var14 = ' ';
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var32 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var32;
         if ((var13 += var14) >= var17) {
            bb = var18;
            cb = new ConcurrentHashMap();
            gb = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[38];
            int var3 = 0;
            String var4 = "\näXá\u0002¯òª\b\u0093\u0016o\\\u000b*ÂéQIuæÌ¹ÜÑà\u0083ÜÃ\u001e\tæÔü»b\u008b\u001e@Z\u001eÃ\u0089\u009d\u0083èÂ\u0013e\u0081OT\u009f:S5\u0099¨z\u009e°\u00948\u0087É\u0098à¹,i\u0011°^M55uû0Äÿ¤?6à\u009a®ø5û\n\u0087'¢tcàcþ\në½Åö\u00adÿ\u001dS^\u0014¶p¿KÖÙ\u0018æ\u0098]\u0001D\u008d\u000by\u009auC¸\u0003Ï\u007fH#\u009f\u008f7cñÌ|Ë³SÇuí\u008a×zÒÑ4\u0094û\u0098ITc¸\u0092\u0095Ç#â³w\u0094:Z\u0011x/+\\\u0096®«ÇÄÃ\u0099¯ðOaÖ0Ì\u0004Ü\u0002\u008eþ\u0018\u0097yJP®kèi\u0090Hh\u009aJeÈ,\u0095\u0007£ÜÌå\u0003¨fµrõ¸Qw%6\u001eW»{\nô(\u0017\u0019Ë¢z?\u008c¼K¨\f¼\fD¦\b\u009a\u0088#ò\u0095¦añFâ7>\u0088w^©©%\u001b\\\u0090\u001fðôùR+Ê½>Zv£\u008d:ÜÐ";
            int var5 = "\näXá\u0002¯òª\b\u0093\u0016o\\\u000b*ÂéQIuæÌ¹ÜÑà\u0083ÜÃ\u001e\tæÔü»b\u008b\u001e@Z\u001eÃ\u0089\u009d\u0083èÂ\u0013e\u0081OT\u009f:S5\u0099¨z\u009e°\u00948\u0087É\u0098à¹,i\u0011°^M55uû0Äÿ¤?6à\u009a®ø5û\n\u0087'¢tcàcþ\në½Åö\u00adÿ\u001dS^\u0014¶p¿KÖÙ\u0018æ\u0098]\u0001D\u008d\u000by\u009auC¸\u0003Ï\u007fH#\u009f\u008f7cñÌ|Ë³SÇuí\u008a×zÒÑ4\u0094û\u0098ITc¸\u0092\u0095Ç#â³w\u0094:Z\u0011x/+\\\u0096®«ÇÄÃ\u0099¯ðOaÖ0Ì\u0004Ü\u0002\u008eþ\u0018\u0097yJP®kèi\u0090Hh\u009aJeÈ,\u0095\u0007£ÜÌå\u0003¨fµrõ¸Qw%6\u001eW»{\nô(\u0017\u0019Ë¢z?\u008c¼K¨\f¼\fD¦\b\u009a\u0088#ò\u0095¦añFâ7>\u0088w^©©%\u001b\\\u0090\u001fðôùR+Ê½>Zv£\u008d:ÜÐ"
               .length();
            byte var2 = 0;

            label47:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var26 = var6;
               var10001 = var3++;
               long var35 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var38 = -1;

               while (true) {
                  long var8 = var35;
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
                  long var40 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var38) {
                     case 0:
                        var26[var10001] = var40;
                        if (var2 >= var5) {
                           eb = var6;
                           fb = new ConcurrentHashMap();
                           LJ = (byte)b<"i">(13975, var20 ^ 3166275402821759498L);
                           Lm = b<"i">(27170, var20 ^ 3902125491944304296L);
                           a = (byte)b<"i">(19895, var20 ^ 3651587937881819402L);
                           B = b<"i">(19359, var20 ^ 1958986980601958173L);
                           d = (byte)b<"i">(19359, var20 ^ 1958986980601958173L);
                           La = b<"i">(10000, var20 ^ 7746852578753799071L);
                           Lv = (byte)b<"i">(28691, var20 ^ 4558128996098421912L);
                           Z = b<"i">(22841, var20 ^ 8182153396636360113L);
                           Ln = b<"i">(28691, var20 ^ 4558128996098421912L);
                           E = (byte)b<"i">(13222, var20 ^ 3660835622729774900L);
                           Lp = (byte)b<"i">(27170, var20 ^ 3902125491944304296L);
                           L9 = b<"i">(13975, var20 ^ 3166275402821759498L);
                           G = (byte)b<"i">(7446, var20 ^ 3154156088472590725L);
                           LV = (byte)b<"i">(22841, var20 ^ 8182153396636360113L);
                           Lw = (byte)b<"i">(385, var20 ^ 478681373276062997L);
                           LP = b<"i">(7446, var20 ^ 3154156088472590725L);
                           Lf = b<"i">(19359, var20 ^ 1958986980601958173L);
                           n = b<"i">(1154, var20 ^ 4710840609473478684L);
                           LR = b<"i">(19359, var20 ^ 1958986980601958173L);
                           r = (byte)b<"i">(27319, var20 ^ 8287504175576559113L);
                           L5 = (byte)b<"i">(558, var20 ^ 604674998681454258L);
                           Ll = b<"i">(19359, var20 ^ 1958986980601958173L);
                           L0 = (byte)b<"i">(10000, var20 ^ 7746852578753799071L);
                           W = b<"i">(385, var20 ^ 478681373276062997L);
                           LH = (byte)b<"i">(6137, var20 ^ 5761348367223247733L);
                           LE = b<"i">(27319, var20 ^ 8287504175576559113L);
                           L4 = b<"i">(558, var20 ^ 604674998681454258L);
                           Y = b<"i">(27319, var20 ^ 8287504175576559113L);

                           label36: {
                              try {
                                 if (!nR.class.desiredAssertionStatus()) {
                                    var27 = true;
                                    break label36;
                                 }
                              } catch (IllegalStateException var22) {
                                 throw c<"é">(var22, -7355713685672675180L, var20);
                              }

                              var27 = false;
                           }

                           x = var27;
                           s = new Lr(a<"b">(14957, 1183071992158230131L ^ var20), Gz.G, oI.a);
                           P = new tQ(VX.b(), new AF(1.0F, 1.0F, 1.0F, 1.0F));
                           return;
                        }
                        break;
                     default:
                        var26[var10001] = var40;
                        if (var2 < var5) {
                           continue label47;
                        }

                        var4 = "éwqµ9\u0080\u0018\u0089\u0002\u0087±\u00036³ 5";
                        var5 = "éwqµ9\u0080\u0018\u0089\u0002\u0087±\u00036³ 5".length();
                        var2 = 0;
                  }

                  byte var31 = var2;
                  var2 += 8;
                  var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                  var26 = var6;
                  var10001 = var3++;
                  var35 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var38 = 0;
               }
            }
         }

         var14 = var15.charAt(var13);
      }
   }

   private static IllegalStateException a(IllegalStateException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13815;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = cb.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])db.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            db.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/nR", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = bb[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = cb.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/nR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23925;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = fb.get(var14);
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
      long var5 = eb[var3];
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
      Object[] var9 = (Object[])gb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            gb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/nR", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = fb.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/nR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (ib[var4] != null) {
         return var4;
      }

      Object var5 = hb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 39;
         case 1 -> 8;
         case 2 -> 5;
         case 3 -> 19;
         case 4 -> 3;
         case 5 -> 31;
         case 6 -> 56;
         case 7 -> 20;
         case 8 -> 16;
         case 9 -> 44;
         case 10 -> 32;
         case 11 -> 12;
         case 12 -> 51;
         case 13 -> 18;
         case 14 -> 2;
         case 15 -> 61;
         case 16 -> 58;
         case 17 -> 35;
         case 18 -> 14;
         case 19 -> 34;
         case 20 -> 46;
         case 21 -> 55;
         case 22 -> 60;
         case 23 -> 43;
         case 24 -> 33;
         case 25 -> 57;
         case 26 -> 10;
         case 27 -> 53;
         case 28 -> 63;
         case 29 -> 27;
         case 30 -> 37;
         case 31 -> 49;
         case 32 -> 29;
         case 33 -> 30;
         case 34 -> 54;
         case 35 -> 6;
         case 36 -> 21;
         case 37 -> 24;
         case 38 -> 17;
         case 39 -> 52;
         case 40 -> 38;
         case 41 -> 15;
         case 42 -> 28;
         case 43 -> 41;
         case 44 -> 13;
         case 45 -> 48;
         case 46 -> 25;
         case 47 -> 47;
         case 48 -> 11;
         case 49 -> 9;
         case 50 -> 40;
         case 51 -> 45;
         case 52 -> 59;
         case 53 -> 50;
         case 54 -> 0;
         case 55 -> 23;
         case 56 -> 7;
         case 57 -> 36;
         case 58 -> 22;
         case 59 -> 4;
         case 60 -> 62;
         case 61 -> 26;
         case 62 -> 42;
         default -> 1;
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

      ib[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      hb[0] = "[|\u0000!";
      hb[1] = "bV\u001bp\u000eWiY\n?iWdR\npLh|V\u0019teCkR\u001deITf";
      hb[2] = "A&oq";
      hb[3] = "pp/lp\u0013\u0010";
      hb[4] = "\u0002 \nL";
      hb[5] = boolean.class;
      ib[5] = "java/lang/Boolean";
      hb[6] = "\"mF wgB";
      hb[7] = void.class;
      ib[7] = "java/lang/Void";
      hb[8] = "\u001cW)Xv_\u0017X8\u0017\u0017Q\u001cS<M";
      hb[9] = "'Y\u001dq\f\u001aw\u0016YLY{lGGqK\u001czOZL@\u001ax\u001bX+V\u0012e&";
      hb[10] = "kZ\u0016p\u001e\u00151L\\wd<Q\u0013_=\u001d\u001ca\u0015\u001fs_u";
      hb[11] = "K\u0012/u:x\u0003\tvy\u0001Kr^x:9w\u001b\u000bhzf\u0015O\u0003*|?m\u0003Zj&\u0001";
      hb[12] = "xPIU\u00122\"F\u0003Rh*B\u0019\u0000\u0018\u0011;r\u001f@VSR\u007fC@QV*3\u001a\u0000\u000bh";
      hb[13] = "]T]j\u007fV\u0015O\u0004fDfd\u0018\n%|Y\rM\u001ae#;";
      hb[14] = " 7*F\u0011dz!`Akd\u001a~c\u000b\u0012m*x#EP\u0004";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = hb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(ib[var4], false, nR.class.getClassLoader());
            hb[var4] = var5;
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
      Object var5 = hb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            hb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  hb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(571694187049019L, 0L);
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
      Object var5 = hb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = ib[var4];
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
            hb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(571694187049019L, 0L);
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
                  hb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(571694187049019L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'D' && var8 != 201 && var8 != 'y' && var8 != 230) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)hb[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 233) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)hb[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'D') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'y') {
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
         throw new RuntimeException("a/nR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
