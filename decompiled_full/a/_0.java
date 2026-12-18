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
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class _0 {
   private final il b;
   private final SI r;
   private mz g;
   private mz H;
   private int J;
   private double L;
   private double j;
   private double G;
   private double d;
   private boolean y;
   private Ls B;
   private double D;
   private Ov N;
   private boolean U;
   private int e;
   private boolean v;
   private E3 k;
   private gA O;
   private boolean n;
   private boolean m;
   private double R;
   private Predicate<SI> q;
   private static boolean V;
   private static final long a = odd.op(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap f;
   private static final Map h = new HashMap(13);
   private static final Object[] i = new Object[10];
   private static final String[] l = new String[10];

   private _0(il var1, SI var2, mz var3, mz var4, long var5) {
      var5 = a ^ var5;
      super();
      this.J = a<"i">(24210, 1657484861953603394L ^ var5);
      this.L = -128.0;
      this.j = 0.99F;
      this.G = 0.8F;
      this.d = 0.03;
      this.B = Ls.x;
      this.N = pN.g.Dy();
      this.k = E3.Z;
      this.O = gA.a;
      this.n = (boolean)a<"i">(3546, 7317889403917673483L ^ var5);
      this.R = 1.0;
      this.q = SI::m;
      this.b = var1;
      this.r = var2;
      this.g = var3;
      this.H = var4;
   }

   public static _0 E(il var0, SI var1, mz var2, mz var3) {
      long var4 = a ^ 68846357422119L;
      long var6 = var4 ^ 114391840483270L;
      return new _0(var0, var1, var2, var3, var6);
   }

   public static _0 x(il var0, SI var1, DB var2) {
      return E(var0, var1, var2.il(), var2.i0()).J(var2.uM());
   }

   public static _0 B(ff param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_0.a J
      // 03: ldc2_w 37402147454150
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4649529164169850006
      // 0b: lload 1
      // 0c: invokedynamic Ó (JJ)Z bsm=a/_0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokeinterface a/ff.s ()La/il; 1
      // 17: aload 0
      // 18: aload 0
      // 19: invokeinterface a/ff.f ()La/mz; 1
      // 1e: aload 0
      // 1f: invokeinterface a/ff.O ()La/mz; 1
      // 24: invokestatic a/_0.E (La/il;La/SI;La/mz;La/mz;)La/_0;
      // 27: aload 0
      // 28: invokeinterface a/ff.d ()Z 1
      // 2d: invokevirtual a/_0.e (Z)La/_0;
      // 30: astore 4
      // 32: istore 3
      // 33: aload 4
      // 35: aload 0
      // 36: invokeinterface a/ff.I ()I 1
      // 3b: putfield a/_0.e I
      // 3e: aload 4
      // 40: aload 0
      // 41: invokeinterface a/ff.P ()Z 1
      // 46: putfield a/_0.v Z
      // 49: aload 4
      // 4b: aload 0
      // 4c: invokeinterface a/ff.e ()D 1
      // 51: putfield a/_0.D D
      // 54: aload 4
      // 56: new a/Ov
      // 59: dup
      // 5a: aload 0
      // 5b: invokeinterface a/ff.m ()F 1
      // 60: aload 0
      // 61: invokeinterface a/ff.T ()F 1
      // 66: aload 0
      // 67: invokeinterface a/ff.r ()La/W5; 1
      // 6c: getfield a/W5.p D
      // 6f: aload 0
      // 70: invokeinterface a/ff.f ()La/mz; 1
      // 75: getfield a/mz.W D
      // 78: dsub
      // 79: d2f
      // 7a: invokespecial a/Ov.<init> (FFF)V
      // 7d: putfield a/_0.N La/Ov;
      // 80: aload 4
      // 82: sipush 3546
      // 85: ldc2_w 7317909747189144722
      // 88: lload 1
      // 89: lxor
      // 8a: invokedynamic i (IJ)I bsm=a/_0.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: putfield a/_0.U Z
      // 92: aload 4
      // 94: ldc2_w -4649277918014735439
      // 97: lload 1
      // 98: invokedynamic Ó (JJ)Z bsm=a/_0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: ifeq c9
      // a0: iload 3
      // a1: ifeq bf
      // a4: goto b1
      // a7: ldc2_w -4649410341746361990
      // aa: lload 1
      // ab: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/_0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: athrow
      // b1: bipush 0
      // b2: goto c0
      // b5: ldc2_w -4649410341746361990
      // b8: lload 1
      // b9: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/_0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: bipush 1
      // c0: ldc2_w -4649388656239109606
      // c3: lload 1
      // c4: invokedynamic Ó (ZJJ)V bsm=a/_0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: areturn
      // try (20 -> 63): 64 a/Pl
      // try (61 -> 70): 70 a/Pl
   }

   public il S() {
      return this.b;
   }

   public SI K() {
      return this.r;
   }

   public mz y() {
      return this.g;
   }

   public mz n() {
      return this.H;
   }

   public int r() {
      return this.J;
   }

   public double y() {
      return this.L;
   }

   public double h() {
      return this.j;
   }

   public double D() {
      return this.G;
   }

   public double Z() {
      return this.d;
   }

   public boolean c() {
      return this.y;
   }

   public Ls v() {
      return this.B;
   }

   public double x() {
      return this.D;
   }

   public Ov q() {
      return this.N;
   }

   public int A() {
      return this.e;
   }

   public boolean P() {
      return this.v;
   }

   public E3 u() {
      return this.k;
   }

   public gA t() {
      return this.O;
   }

   public boolean i() {
      return this.n;
   }

   public boolean E() {
      return this.m;
   }

   public double M() {
      return this.R;
   }

   public Predicate<SI> k() {
      return this.q;
   }

   public _0 f(mz var1) {
      this.g = var1;
      return this;
   }

   public _0 R(mz var1) {
      this.H = var1;
      return this;
   }

   public _0 r(int var1) {
      this.J = Math.max(1, var1);
      return this;
   }

   public _0 K(double var1) {
      this.L = var1;
      return this;
   }

   public _0 Q(double var1) {
      this.j = var1;
      return this;
   }

   public _0 W(double var1) {
      this.G = var1;
      return this;
   }

   public _0 a(double var1) {
      this.d = var1;
      return this;
   }

   public _0 J(eT param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/_0.a J
      // 03: ldc2_w 103489394798850
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5567027723702018386
      // 0b: lload 2
      // 0c: invokedynamic Ó (JJ)Z bsm=a/_0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 1
      // 14: ifnonnull 23
      // 17: aload 0
      // 18: areturn
      // 19: ldc2_w -5567146271274879810
      // 1c: lload 2
      // 1d: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/_0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: athrow
      // 23: aload 0
      // 24: aload 1
      // 25: invokevirtual a/eT.WT ()D
      // 28: putfield a/_0.j D
      // 2b: aload 0
      // 2c: iload 4
      // 2e: ifeq 7a
      // 31: aload 1
      // 32: invokevirtual a/eT.Wo ()D
      // 35: putfield a/_0.G D
      // 38: aload 0
      // 39: aload 1
      // 3a: invokevirtual a/eT.Wy ()D
      // 3d: putfield a/_0.d D
      // 40: aload 0
      // 41: aload 1
      // 42: invokevirtual a/eT.G_ ()La/Ls;
      // 45: putfield a/_0.B La/Ls;
      // 48: aload 0
      // 49: getfield a/_0.U Z
      // 4c: ifne 79
      // 4f: goto 5c
      // 52: ldc2_w -5567146271274879810
      // 55: lload 2
      // 56: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/_0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 0
      // 5d: aload 1
      // 5e: invokevirtual a/eT.qw ()Z
      // 61: putfield a/_0.y Z
      // 64: aload 0
      // 65: aload 1
      // 66: invokevirtual a/eT.Dy ()La/Ov;
      // 69: putfield a/_0.N La/Ov;
      // 6c: goto 79
      // 6f: ldc2_w -5567146271274879810
      // 72: lload 2
      // 73: invokedynamic Ó (Ljava/lang/Object;JJ)La/Pl; bsm=a/_0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aload 0
      // 7a: areturn
      // try (8 -> 12): 12 a/Pl
      // try (16 -> 37): 38 a/Pl
      // try (23 -> 50): 51 a/Pl
   }

   public _0 e(boolean var1) {
      this.y = var1;
      return this;
   }

   public _0 d(double var1) {
      this.D = var1;
      return this;
   }

   public _0 C(E3 var1) {
      this.k = var1;
      return this;
   }

   public _0 y(gA var1) {
      this.O = var1;
      return this;
   }

   public _0 R(boolean var1) {
      this.n = var1;
      return this;
   }

   public _0 L(boolean var1) {
      this.m = var1;
      return this;
   }

   public _0 U(Predicate<SI> var1) {
      long var2 = a ^ 24772371401273L;
      boolean var10000 = b<"Ó">(686439813528020373L, var2);
      this.m = (boolean)a<"i">(3546, 7317861929551161965L ^ var2);
      boolean var4 = var10000;

      Predicate var10001;
      label22: {
         label21: {
            try {
               var6 = this;
               var10001 = var1;
               if (!var4) {
                  break label22;
               }

               if (var1 == null) {
                  break label21;
               }
            } catch (Pl var5) {
               throw b<"Ó">(var5, 686461866037055365L, var2);
            }

            var10001 = var1;
            break label22;
         }

         var10001 = SI::m;
      }

      var6.q = var10001;
      return this;
   }

   public _0 Z(double var1) {
      this.R = Math.max(0.0, var1);
      return this;
   }

   public static void O(boolean var0) {
      V = var0;
   }

   public static boolean w() {
      return V;
   }

   public static boolean V() {
      boolean var0 = w();
      return !var0;
   }

   static {
      long var11 = a ^ 14514443132929L;
      a();
      b<"Ó">(false, -2036433447522711843L, var11);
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
      String var4 = "_\u008dkµÂ©s&\u0001ï{AãkÛÏ";
      int var5 = "_\u008dkµÂ©s&\u0001ï{AãkÛÏ".length();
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

      c = var6;
      f = new ConcurrentHashMap();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28208;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = f.get(var14);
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
      Object[] var9 = (Object[])h.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            h.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/_0", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = f.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/_0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 11;
         case 1 -> 9;
         case 2 -> 21;
         case 3 -> 55;
         case 4 -> 61;
         case 5 -> 31;
         case 6 -> 5;
         case 7 -> 50;
         case 8 -> 13;
         case 9 -> 46;
         case 10 -> 37;
         case 11 -> 40;
         case 12 -> 56;
         case 13 -> 2;
         case 14 -> 52;
         case 15 -> 25;
         case 16 -> 48;
         case 17 -> 12;
         case 18 -> 30;
         case 19 -> 59;
         case 20 -> 58;
         case 21 -> 14;
         case 22 -> 33;
         case 23 -> 7;
         case 24 -> 16;
         case 25 -> 38;
         case 26 -> 43;
         case 27 -> 44;
         case 28 -> 6;
         case 29 -> 8;
         case 30 -> 51;
         case 31 -> 22;
         case 32 -> 24;
         case 33 -> 29;
         case 34 -> 62;
         case 35 -> 63;
         case 36 -> 19;
         case 37 -> 3;
         case 38 -> 53;
         case 39 -> 1;
         case 40 -> 23;
         case 41 -> 15;
         case 42 -> 17;
         case 43 -> 10;
         case 44 -> 41;
         case 45 -> 42;
         case 46 -> 27;
         case 47 -> 49;
         case 48 -> 36;
         case 49 -> 20;
         case 50 -> 35;
         case 51 -> 57;
         case 52 -> 28;
         case 53 -> 26;
         case 54 -> 18;
         case 55 -> 0;
         case 56 -> 54;
         case 57 -> 34;
         case 58 -> 47;
         case 59 -> 45;
         case 60 -> 4;
         case 61 -> 39;
         case 62 -> 32;
         default -> 60;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      i[0] = "5I}Z";
      i[1] = "\r);H";
      i[2] = boolean.class;
      l[2] = "java/lang/Boolean";
      i[3] = "E\u0002E\u0015";
      i[4] = void.class;
      l[4] = "java/lang/Void";
      i[5] = "0j_J8);eN\u0005Y'0nJ_";
      i[6] = "/O\"SA[2M).\u0015bv\u001fuN\u001e\u0004?\u0015%\u0013|[%H(L\u001a\u0012/\u0018u.";
      i[7] = "ZTRM\u0004ZGVY0gc\u0003\b\u0006Y\u0003\u0004\\\u0000\u0006S9";
      i[8] = "&\u00105?L\u0000-\u0010&`|\\\u001cJ!:\u0015\u0006{\u0015):\u001f<";
      i[9] = "&.:wwk;,1\n\rR\u007frncp5 zniJiz%-c*<$j1\n";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, _0.class.getClassLoader());
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            i[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  i[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(377414193402451L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            i[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(377414193402451L, 0L);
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
                  i[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(377414193402451L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 162 && var8 != 231 && var8 != 224 && var8 != 'u') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 211) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)i[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 224) {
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
         throw new RuntimeException("a/_0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
