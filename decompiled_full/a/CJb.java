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

public class CJb {
   private static final int B;
   private static final int W;
   private static final int Q;
   private static final int b;
   private static final int o;
   private static final int r;
   private float[] D;
   private float[] d;
   private float[] M;
   private float[] I;
   private int[] g;
   private int a;
   private int N;
   private boolean Z;
   private static final long c = odd.rP(MethodHandles.lookup().lookupClass());
   private static final String e;
   private static final long[] f;
   private static final ConcurrentMap h;
   private static final Map i;
   private static final Object[] j = new Object[85];
   private static final String[] k = new String[85];

   public CJb() {
      long var1 = c ^ 37830978728797L;
      super();
      this.D = new float[a<"a">(17933, 6763899025902525832L ^ var1)];
      this.d = new float[a<"a">(17933, 6763899025902525832L ^ var1)];
      this.M = new float[a<"a">(9681, 3261378097449221712L ^ var1)];
      this.I = new float[a<"a">(24477, 9107859966363649049L ^ var1)];
      this.g = new int[a<"a">(17933, 6763899025902525832L ^ var1)];
   }

   public int G(cI var1, cI var2, double var3, double var5) {
      long var7 = c ^ 26399542266477L;
      long var9 = var7 ^ 107547401129161L;
      int var11 = this.a;
      Object[] var10004 = new Object[]{null, var11 + 1};
      var10004[0] = var9;
      b<"Í">(this, var10004, -3983611017022728361L, var7);
      int var12 = var11 * 3;
      this.D[var12] = (float)b<"Í">(var1, -3984765521462328895L, var7);
      this.D[var12 + 1] = (float)b<"Í">(var1, -3986205985808431304L, var7);
      this.D[var12 + 2] = (float)b<"Í">(var1, -3986971948277282510L, var7);
      int var13 = var11 * 3;
      this.d[var13] = (float)b<"Í">(var2, -3984765521462328895L, var7);
      this.d[var13 + 1] = (float)b<"Í">(var2, -3986205985808431304L, var7);
      this.d[var13 + 2] = (float)b<"Í">(var2, -3986971948277282510L, var7);
      int var14 = var11 * 2;
      this.M[var14] = (float)var3;
      this.M[var14 + 1] = (float)var5;
      int var15 = var11 * 4;
      this.I[var15] = 1.0F;
      this.I[var15 + 1] = 1.0F;
      this.I[var15 + 2] = 1.0F;
      this.I[var15 + 3] = 1.0F;
      this.a = var11 + 1;
      return var11;
   }

   public int J(cI param1, cI param2, double param3, double param5, od param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJb.c J
      // 03: ldc2_w 129414120998835
      // 06: lxor
      // 07: lstore 8
      // 09: aload 0
      // 0a: aload 1
      // 0b: aload 2
      // 0c: dload 3
      // 0d: dload 5
      // 0f: ldc2_w 393913631812247242
      // 12: lload 8
      // 14: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DDJJ)I bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 11
      // 1b: iload 11
      // 1d: bipush 4
      // 1e: imul
      // 1f: istore 12
      // 21: aload 0
      // 22: getfield a/CJb.I [F
      // 25: iload 12
      // 27: aload 7
      // 29: ldc2_w 390196874960720753
      // 2c: lload 8
      // 2e: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: d2f
      // 34: fastore
      // 35: aload 0
      // 36: getfield a/CJb.I [F
      // 39: iload 12
      // 3b: bipush 1
      // 3c: iadd
      // 3d: aload 7
      // 3f: ldc2_w 389988608843838426
      // 42: lload 8
      // 44: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: d2f
      // 4a: fastore
      // 4b: ldc2_w 394033036319475939
      // 4e: lload 8
      // 50: invokedynamic ¢ (JJ)I bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: aload 0
      // 56: getfield a/CJb.I [F
      // 59: iload 12
      // 5b: bipush 2
      // 5c: iadd
      // 5d: aload 7
      // 5f: ldc2_w 393071138886351962
      // 62: lload 8
      // 64: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: d2f
      // 6a: fastore
      // 6b: aload 0
      // 6c: getfield a/CJb.I [F
      // 6f: iload 12
      // 71: bipush 3
      // 72: iadd
      // 73: aload 7
      // 75: ldc2_w 393438692166233802
      // 78: lload 8
      // 7a: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: d2f
      // 80: fastore
      // 81: istore 10
      // 83: aload 0
      // 84: sipush 21670
      // 87: ldc2_w 2981749252266671048
      // 8a: lload 8
      // 8c: lxor
      // 8d: invokedynamic a (IJ)I bsm=a/CJb.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: putfield a/CJb.Z Z
      // 95: iload 11
      // 97: iload 10
      // 99: ifeq d1
      // 9c: ldc2_w 390112299069012484
      // 9f: lload 8
      // a1: invokedynamic ¢ (JJ)Z bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: ifeq c6
      // a9: goto b7
      // ac: ldc2_w 391360602923600142
      // af: lload 8
      // b1: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: athrow
      // b7: bipush 0
      // b8: goto c7
      // bb: ldc2_w 391360602923600142
      // be: lload 8
      // c0: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5: athrow
      // c6: bipush 1
      // c7: ldc2_w 391461349786996193
      // ca: lload 8
      // cc: invokedynamic ¢ (ZJJ)V bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: ireturn
      // try (63 -> 77): 78 java/lang/IllegalArgumentException
      // try (73 -> 84): 84 java/lang/IllegalArgumentException
   }

   public CJb q(int var1, int var2, int var3) {
      long var4 = c ^ 66620985858427L;
      long var6 = var4 ^ 37517317155416L;
      int var10001 = this.N + 3;
      Object[] var10004 = new Object[]{null, var6};
      var10004[0] = var10001;
      b<"Í">(this, var10004, 6602484972748720213L, var4);
      this.g[this.N] = var1;
      this.g[this.N + 1] = var2;
      this.g[this.N + 2] = var3;
      this.N += 3;
      return this;
   }

   public CJb Q(int var1, int var2, int var3, int var4) {
      long var5 = c ^ 50676987423924L;
      b<"Í">(this, var1, var2, var3, 7958298947690440130L, var5);
      b<"Í">(this, var1, var3, var4, 7958298947690440130L, var5);
      return this;
   }

   public CJb i(List<cI> var1) {
      long var2 = c ^ 89032592672887L;
      long var4 = var2 ^ 138094066334255L;
      long var6 = var2 ^ 116818352659166L;
      long var8 = var2 ^ 38545427788440L;
      long var10 = var2 ^ 99507259594799L;
      long var12 = var2 ^ 40193171117664L;

      try {
         if (var1.size() < 3) {
            var1.size();
            throw new IllegalArgumentException((String)null);
         }
      } catch (IllegalArgumentException var31) {
         throw b<"¢">(var31, 5380184375015065290L, var2);
      }

      cI var14 = b<"¢">(new Object[]{var8, var1}, 5381854576686456659L, var2);
      int var15 = b<"¢">(new Object[]{var6, var14}, 5382558226149289652L, var2);
      double var16 = Double.POSITIVE_INFINITY;
      double var18 = Double.NEGATIVE_INFINITY;
      double var20 = Double.POSITIVE_INFINITY;
      double var22 = Double.NEGATIVE_INFINITY;

      for (cI var25 : var1) {
         Object[] var10004 = new Object[]{null, null, var4};
         var10004[1] = var15;
         var10004[0] = var25;
         double var26 = b<"¢">(var10004, 5383335957696691233L, var2);
         var10004 = new Object[]{null, var25, var15};
         var10004[0] = var12;
         double var28 = b<"¢">(var10004, 5380271079284023380L, var2);
         var16 = Math.min(var16, var26);
         var18 = Math.max(var18, var26);
         var20 = Math.min(var20, var28);
         var22 = Math.max(var22, var28);
      }

      int[] var32 = new int[var1.size()];

      for (int var33 = 0; var33 < var1.size(); var33++) {
         cI var35 = (cI)var1.get(var33);
         Object[] var10009 = new Object[]{null, null, var4};
         var10009[1] = var15;
         var10009[0] = var35;
         double var10005 = b<"¢">(var10009, 5383335957696691233L, var2);
         Object[] var10010 = new Object[]{null, null, null, var18};
         var10010[2] = var10;
         var10010[1] = var16;
         var10010[0] = var10005;
         var10005 = b<"¢">(var10010, 5382656416529427780L, var2);
         var10010 = new Object[]{null, var35, var15};
         var10010[0] = var12;
         double var10006 = b<"¢">(var10010, 5380271079284023380L, var2);
         Object[] var10011 = new Object[]{null, null, null, var22};
         var10011[2] = var10;
         var10011[1] = var20;
         var10011[0] = var10006;
         var32[var33] = b<"Í">(this, var35, var14, var10005, b<"¢">(var10011, 5382656416529427780L, var2), 5382737335318417678L, var2);
      }

      int var34 = 1;

      try {
         while (var34 < var1.size() - 1) {
            b<"Í">(this, var32[0], var32[var34], var32[var34 + 1], 5382628751495266561L, var2);
            var34++;
         }

         return this;
      } catch (IllegalArgumentException var30) {
         throw b<"¢">(var30, 5380184375015065290L, var2);
      }
   }

   public CJb I(CPq var1) {
      long var2 = c ^ 126780406901823L;
      return b<"Í">(this, var1, b<"K">(3378774202176121772L, var2), 3378905993098447087L, var2);
   }

   public CJb U(CPq var1, Cut var2) {
      long var3 = c ^ 57813903422017L;
      return b<"Í">(this, var1, b<"Í">(var2, 3502007180835415719L, var3), 3502127894071694993L, var3);
   }

   public CJb A(CPq var1, CJ5 var2) {
      long var3 = c ^ 96715911928287L;
      long var5 = var3 ^ 80806252767996L;
      long var7 = var3 ^ 50734945132411L;
      long var9 = var3 ^ 55118166953118L;

      try {
         if (b<"Í">(var1, 1947528568354253990L, var3) != b<"K">(1952904740753031637L, var3)) {
            String.valueOf(b<"Í">(var1, 1947528568354253990L, var3));
            throw new IllegalArgumentException((String)null);
         }
      } catch (IllegalArgumentException var23) {
         throw b<"¢">(var23, 1946195096181217122L, var3);
      }

      CPq var10000;
      label56: {
         try {
            if (b<"Í">(var2, b<"K">(1946669413125791308L, var3), 1946164313136224325L, var3)) {
               var10000 = var1;
               break label56;
            }
         } catch (IllegalArgumentException var25) {
            throw b<"¢">(var25, 1946195096181217122L, var3);
         }

         var10000 = b<"Í">(var1, var2, 1952723407424499107L, var3);
      }

      CPq var11 = var10000;
      int var12 = this.a;
      float[] var13 = b<"Í">(var11, 1953498623800835409L, var3);
      float[] var14 = b<"Í">(var11, 1946735678704913463L, var3);
      float[] var15 = b<"Í">(var11, 1946838465148225403L, var3);
      float[] var16 = b<"Í">(var11, 1947482552827215434L, var3);
      int var17 = b<"Í">(var11, 1953716947374681867L, var3);
      Object[] var10004 = new Object[]{null, var12 + var17};
      var10004[0] = var7;
      b<"Í">(this, var10004, 1946981200728081637L, var3);

      for (int var18 = 0; var18 < var17; var18++) {
         int var19 = var12 + var18;

         boolean var33;
         boolean var10001;
         label45: {
            try {
               float[] var10002 = this.D;
               Object[] var10008 = new Object[]{null, null, null, null, null, null, 0.0F};
               var10008[5] = 3;
               var10008[4] = var19;
               var10008[3] = var9;
               var10008[2] = var10002;
               var10008[1] = var18;
               var10008[0] = var13;
               b<"¢">(var10008, 1947427651793551969L, var3);
               float[] var30 = this.d;
               var10008 = new Object[]{null, null, null, null, null, null, 0.0F};
               var10008[5] = 3;
               var10008[4] = var19;
               var10008[3] = var9;
               var10008[2] = var30;
               var10008[1] = var18;
               var10008[0] = var14;
               b<"¢">(var10008, 1947427651793551969L, var3);
               float[] var31 = this.M;
               var10008 = new Object[]{null, null, null, null, null, null, 0.0F};
               var10008[5] = 2;
               var10008[4] = var19;
               var10008[3] = var9;
               var10008[2] = var31;
               var10008[1] = var18;
               var10008[0] = var15;
               b<"¢">(var10008, 1947427651793551969L, var3);
               float[] var32 = this.I;
               var10008 = new Object[]{null, null, null, null, null, null, 1.0F};
               var10008[5] = 4;
               var10008[4] = var19;
               var10008[3] = var9;
               var10008[2] = var32;
               var10008[1] = var18;
               var10008[0] = var16;
               b<"¢">(var10008, 1947427651793551969L, var3);
               var28 = this;
               var10001 = this.Z;
               if (var16 != null) {
                  var33 = true;
                  break label45;
               }
            } catch (IllegalArgumentException var24) {
               throw b<"¢">(var24, 1946195096181217122L, var3);
            }

            var33 = false;
         }

         var28.Z = var10001 | var33;
      }

      this.a = var12 + var17;
      int[] var26 = b<"Í">(var11, 1945992455445406454L, var3);
      int var29 = this.N + var26.length;
      var10004 = new Object[]{null, var5};
      var10004[0] = var29;
      b<"Í">(this, var10004, 1946916753811146993L, var3);

      for (int var22 : var26) {
         this.g[this.N] = var12 + var22;
         this.N++;
      }

      return this;
   }

   public CJb W(yU var1) {
      long var2 = c ^ 10570688736309L;
      long var4 = var2 ^ 2132447658307L;
      long var6 = var2 ^ 35280051169774L;

      try {
         if (var1 == b<"K">(-5839244553633358544L, var2)) {
            return b<"Í">(this, new Object[]{var4}, -5842868288394533030L, var2);
         }
      } catch (IllegalArgumentException var8) {
         throw b<"¢">(var8, -5843393803279687032L, var2);
      }

      return b<"Í">(this, new Object[]{var6}, -5840081903101503419L, var2);
   }

   public CJb p(float[] var1) {
      long var2 = c ^ 75919576674558L;
      long var4 = var2 ^ 81768973504023L;

      try {
         if (var1.length * 3 != this.N) {
            int var10002 = var1.length;
            int var10003 = this.N / 3;
            throw new IllegalArgumentException((String)null);
         }
      } catch (IllegalArgumentException var10) {
         throw b<"¢">(var10, 3612824625144675907L, var2);
      }

      b<"Í">(this, new Object[]{var4}, 3612499019901813884L, var2);

      for (int var6 = 0; var6 < var1.length; var6++) {
         float var7 = var1[var6];

         for (int var8 = 0; var8 < 3; var8++) {
            int var9 = this.g[var6 * 3 + var8] * 4;
            this.I[var9] = this.I[var9] * var7;
            this.I[var9 + 1] = this.I[var9 + 1] * var7;
            this.I[var9 + 2] = this.I[var9 + 2] * var7;
         }
      }

      this.Z = (boolean)a<"a">(21670, 2981802530477182085L ^ var2);
      return this;
   }

   public CJb D(CFc var1) {
      long var2 = c ^ 126948144906653L;

      for (int var4 = 0; var4 < this.a; var4++) {
         cI var5 = b<"Í">(this, new Object[]{var4}, 235764271146930221L, var2);

         double var10000;
         label44: {
            try {
               if (var1 == b<"K">(241374490588540077L, var2)) {
                  var10000 = 0.0;
                  break label44;
               }
            } catch (IllegalArgumentException var12) {
               throw b<"¢">(var12, 234295636835110688L, var2);
            }

            var10000 = b<"Í">(var5, 235084008990460465L, var2);
         }

         double var6 = var10000;

         label36: {
            label35: {
               label34: {
                  try {
                     switch (b<"K">(241694179094071812L, var2)[var1.ordinal()]) {
                        case 1:
                           break label35;
                        case 2:
                           break label34;
                        case 3:
                           break;
                        default:
                           throw new MatchException(null, null);
                     }
                  } catch (IllegalArgumentException var11) {
                     throw b<"¢">(var11, 234295636835110688L, var2);
                  }

                  var10000 = 0.0;
                  break label36;
               }

               var10000 = b<"Í">(var5, 241792867511534274L, var2);
               break label36;
            }

            var10000 = b<"Í">(var5, 242716854174977224L, var2);
         }

         double var8 = var10000;
         int var10 = var4 * 2;
         this.M[var10] = (float)var6;
         this.M[var10 + 1] = (float)var8;
      }

      return this;
   }

   public CPq L() {
      long var1 = c ^ 71584183065726L;
      return b<"Í">(this, b<"K">(-7015943583948324546L, var1), -7015366197393401143L, var1);
   }

   public CPq S(nG var1) {
      long var2 = c ^ 26842103111715L;
      long var4 = var2 ^ 91697107346056L;

      CPq var10000;
      CPq var10001;
      float[] var10002;
      int[] var10003;
      float[] var10004;
      float[] var10005;
      float[] var10006;
      label17: {
         try {
            var10000 = new CPq;
            var10001 = var10000;
            var10002 = Arrays.copyOf(this.D, this.a * 3);
            var10003 = Arrays.copyOf(this.g, this.N);
            var10004 = Arrays.copyOf(this.d, this.a * 3);
            var10005 = Arrays.copyOf(this.M, this.a * 2);
            if (this.Z) {
               var10006 = Arrays.copyOf(this.I, this.a * 4);
               break label17;
            }
         } catch (IllegalArgumentException var9) {
            throw b<"¢">(var9, 7133149576498474654L, var2);
         }

         var10006 = null;
      }

      CPh var10007 = b<"K">(7126474840341788713L, var2);
      nG var6 = var1;
      CPh var7 = var10007;
      float[] var8 = var10006;
      var10001./* $VF: Unable to resugar constructor */<init>(var10002, var10003, var10004, var10005, var4, var8, var7, var6);
      return var10000;
   }

   public int M() {
      return this.a;
   }

   private CJb e(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      long var4 = var2 ^ 25537656394056L;
      long var6 = var2 ^ 21123521125703L;
      int var10000 = b<"¢">(-5946653452706185667L, var2);
      b<"Í">(this, new Object[]{var4}, -5945470727768548573L, var2);
      int var8 = var10000;
      byte var9 = 0;

      label51:
      while (true) {
         if (var9 < this.N) {
            var16 = this;
            int var10001 = var8;
            if (1L < var2) {
               if (var8 == 0) {
                  break;
               }

               var10001 = this.g[var9];
            }

            cI var10 = b<"Í">(this, new Object[]{var10001}, -5946456551418184175L, var2);
            CJb var17 = this;
            var10001 = this.g[var9 + 1];
            Object[] var10003 = new Object[1];
            Object[] var19 = var10003;
            var10003[0] = var10001;
            long var21 = -5946456551418184175L;

            label46:
            while (true) {
               cI var11 = b<"Í">(var17, var19, var21, var2);
               var17 = this;
               int[] var20 = this.g;
               int var22 = var9 + 2;

               label44:
               while (true) {
                  cI var12 = b<"Í">(var17, new Object[]{var20[var22]}, -5946456551418184175L, var2);
                  cI var13 = b<"Í">(
                     b<"Í">(b<"Í">(var11, var10, -5951890661325002425L, var2), b<"Í">(var12, var10, -5951890661325002425L, var2), -5946905090422830964L, var2),
                     -5944871329140040392L,
                     var2
                  );

                  do {
                     int var14 = 0;

                     while (var14 < 3) {
                        var17 = this;
                        var20 = this.g;
                        var22 = var9 + var14;
                        if (var8 == 0) {
                           continue label44;
                        }

                        Object[] var10005 = new Object[]{null, this.g[var22], var13};
                        var19 = var10005;
                        var10005[0] = var6;
                        var21 = -5952572712470459245L;
                        if (var2 <= -8996614882889880835L) {
                           continue label46;
                        }

                        b<"Í">(this, var10005, -5952572712470459245L, var2);
                        var14++;
                        if (var8 == 0) {
                           break;
                        }
                     }
                  } while (var2 > 2901878097863165132L);

                  var9 += 3;
                  if (var8 != 0) {
                     continue label51;
                  }
                  break label46;
               }
            }
         }

         var16 = this;
         break;
      }

      return var16;
   }

   private CJb J(Object[] param1) {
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
      // 00c: getstatic a/CJb.c J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 55869116708330
      // 017: lxor
      // 018: lstore 4
      // 01a: pop2
      // 01b: ldc2_w 5031681692968621712
      // 01e: lload 2
      // 01f: invokedynamic ¢ (JJ)I bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: aload 0
      // 025: getfield a/CJb.a I
      // 028: bipush 3
      // 029: imul
      // 02a: newarray 7
      // 02c: astore 7
      // 02e: bipush 0
      // 02f: istore 8
      // 031: istore 6
      // 033: iload 8
      // 035: aload 0
      // 036: getfield a/CJb.N I
      // 039: if_icmpge 14f
      // 03c: aload 0
      // 03d: aload 0
      // 03e: getfield a/CJb.g [I
      // 041: iload 8
      // 043: iaload
      // 044: bipush 1
      // 045: anewarray 4
      // 048: dup_x1
      // 049: swap
      // 04a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 04d: bipush 0
      // 04e: swap
      // 04f: aastore
      // 050: ldc2_w 5031876084682938044
      // 053: lload 2
      // 054: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)La/cI; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: astore 9
      // 05b: iload 6
      // 05d: lload 2
      // 05e: lconst_1
      // 05f: lcmp
      // 060: ifle 15a
      // 063: aload 0
      // 064: aload 0
      // 065: getfield a/CJb.g [I
      // 068: iload 8
      // 06a: bipush 1
      // 06b: iadd
      // 06c: iaload
      // 06d: bipush 1
      // 06e: anewarray 4
      // 071: dup_x1
      // 072: swap
      // 073: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 076: bipush 0
      // 077: swap
      // 078: aastore
      // 079: ldc2_w 5031876084682938044
      // 07c: lload 2
      // 07d: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)La/cI; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: astore 10
      // 084: aload 0
      // 085: aload 0
      // 086: getfield a/CJb.g [I
      // 089: iload 8
      // 08b: bipush 2
      // 08c: iadd
      // 08d: iaload
      // 08e: bipush 1
      // 08f: anewarray 4
      // 092: dup_x1
      // 093: swap
      // 094: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 097: bipush 0
      // 098: swap
      // 099: aastore
      // 09a: ldc2_w 5031876084682938044
      // 09d: lload 2
      // 09e: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)La/cI; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: astore 11
      // 0a5: ifeq 158
      // 0a8: aload 10
      // 0aa: aload 9
      // 0ac: ldc2_w 5029257566864130538
      // 0af: lload 2
      // 0b0: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)La/cI; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: aload 11
      // 0b7: aload 9
      // 0b9: ldc2_w 5029257566864130538
      // 0bc: lload 2
      // 0bd: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)La/cI; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w 5032060865449386017
      // 0c5: lload 2
      // 0c6: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)La/cI; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: astore 12
      // 0cd: bipush 0
      // 0ce: istore 13
      // 0d0: iload 13
      // 0d2: bipush 3
      // 0d3: if_icmpge 147
      // 0d6: aload 0
      // 0d7: getfield a/CJb.g [I
      // 0da: iload 8
      // 0dc: iload 13
      // 0de: iadd
      // 0df: iaload
      // 0e0: bipush 3
      // 0e1: imul
      // 0e2: istore 14
      // 0e4: iload 6
      // 0e6: lload 2
      // 0e7: lconst_1
      // 0e8: lcmp
      // 0e9: iflt 14c
      // 0ec: aload 7
      // 0ee: iload 14
      // 0f0: dup2
      // 0f1: daload
      // 0f2: aload 12
      // 0f4: ldc2_w 5031195135337958560
      // 0f7: lload 2
      // 0f8: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: dadd
      // 0fe: dastore
      // 0ff: aload 7
      // 101: iload 14
      // 103: bipush 1
      // 104: iadd
      // 105: dup2
      // 106: daload
      // 107: aload 12
      // 109: ldc2_w 5030247323056720473
      // 10c: lload 2
      // 10d: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: dadd
      // 113: dastore
      // 114: ifeq 14a
      // 117: aload 7
      // 119: iload 14
      // 11b: bipush 2
      // 11c: iadd
      // 11d: dup2
      // 11e: daload
      // 11f: aload 12
      // 121: ldc2_w 5028919535877604435
      // 124: lload 2
      // 125: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: dadd
      // 12b: dastore
      // 12c: iload 6
      // 12e: iinc 13 1
      // 131: ifne 0d0
      // 134: lconst_1
      // 135: lload 2
      // 136: lcmp
      // 137: ifge 0e4
      // 13a: goto 147
      // 13d: ldc2_w 5030846632082885041
      // 140: lload 2
      // 141: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: iinc 8 3
      // 14a: iload 6
      // 14c: ifne 033
      // 14f: lconst_0
      // 150: lload 2
      // 151: lcmp
      // 152: ifge 158
      // 155: bipush 0
      // 156: istore 8
      // 158: iload 8
      // 15a: ldc2_w -7305871145627735921
      // 15d: lload 2
      // 15e: lcmp
      // 15f: ifgt 16d
      // 162: aload 0
      // 163: getfield a/CJb.a I
      // 166: if_icmpge 1e0
      // 169: iload 8
      // 16b: bipush 3
      // 16c: imul
      // 16d: istore 9
      // 16f: lload 2
      // 170: lconst_0
      // 171: lcmp
      // 172: iflt 1c5
      // 175: aload 0
      // 176: iload 6
      // 178: ifeq 1e1
      // 17b: lload 4
      // 17d: iload 8
      // 17f: new a/cI
      // 182: dup
      // 183: aload 7
      // 185: iload 9
      // 187: daload
      // 188: aload 7
      // 18a: iload 9
      // 18c: bipush 1
      // 18d: iadd
      // 18e: daload
      // 18f: aload 7
      // 191: iload 9
      // 193: bipush 2
      // 194: iadd
      // 195: daload
      // 196: invokespecial a/cI.<init> (DDD)V
      // 199: ldc2_w 5031280425077044629
      // 19c: lload 2
      // 19d: invokedynamic Í (Ljava/lang/Object;JJ)La/cI; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: bipush 3
      // 1a3: anewarray 4
      // 1a6: dup_x1
      // 1a7: swap
      // 1a8: bipush 2
      // 1a9: swap
      // 1aa: aastore
      // 1ab: dup_x1
      // 1ac: swap
      // 1ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b0: bipush 1
      // 1b1: swap
      // 1b2: aastore
      // 1b3: dup_x2
      // 1b4: dup_x2
      // 1b5: pop
      // 1b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b9: bipush 0
      // 1ba: swap
      // 1bb: aastore
      // 1bc: ldc2_w 5028576030309229630
      // 1bf: lload 2
      // 1c0: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: iload 6
      // 1c7: iinc 8 1
      // 1ca: ifne 158
      // 1cd: lload 2
      // 1ce: lconst_1
      // 1cf: lcmp
      // 1d0: ifle 1e0
      // 1d3: goto 1e0
      // 1d6: ldc2_w 5030846632082885041
      // 1d9: lload 2
      // 1da: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: athrow
      // 1e0: aload 0
      // 1e1: areturn
      // try (123 -> 166): 171 java/lang/IllegalArgumentException
      // try (200 -> 250): 255 java/lang/IllegalArgumentException
   }

   private void x(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      float[] var4 = new float[this.N * 3];
      float[] var5 = new float[this.N * 3];
      float[] var6 = new float[this.N * 2];
      float[] var7 = new float[this.N * 4];
      int[] var8 = new int[this.N];
      int var9 = 0;

      while (true) {
         if (var9 < this.N) {
            int var10 = this.g[var9];
            var8[var9] = var9;
            System.arraycopy(this.D, var10 * 3, var4, var9 * 3, 3);
            long var12;
            int var10000 = (var12 = var2 - 1L) == 0L ? 0 : (var12 < 0L ? -1 : 1);
            System.arraycopy(this.d, var10 * 3, var5, var9 * 3, 3);
            System.arraycopy(this.M, var10 * 2, var6, var9 * 2, 2);
            System.arraycopy(this.I, var10 * 4, var7, var9 * 4, 4);
            if (var10000 < 0) {
               break;
            }

            var9++;
            if (var2 > 1L) {
               continue;
            }
         }

         this.D = var4;
         this.d = var5;
         this.M = var6;
         this.I = var7;
         this.g = var8;
         this.a = this.N;
         break;
      }
   }

   private void h(Object[] var1) {
      cI var2 = (cI)var1[2];
      int var5 = (Integer)var1[1];
      long var3 = (Long)var1[0];
      var3 = c ^ var3;
      int var6 = var5 * 3;
      this.d[var6] = (float)b<"Í">(var2, -5553141169686250595L, var3);
      this.d[var6 + 1] = (float)b<"Í">(var2, -5552334023967556252L, var3);
      this.d[var6 + 2] = (float)b<"Í">(var2, -5550847640926735506L, var3);
   }

   private cI r(Object[] var1) {
      int var2 = (Integer)var1[0];
      int var3 = var2 * 3;
      return new cI(this.D[var3], this.D[var3 + 1], this.D[var3 + 2]);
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
      // 015: pop
      // 016: getstatic a/CJb.c J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: aload 0
      // 01d: getfield a/CJb.D [F
      // 020: arraylength
      // 021: bipush 3
      // 022: idiv
      // 023: bipush 1
      // 024: invokestatic java/lang/Math.max (II)I
      // 027: istore 5
      // 029: getstatic a/CJb.p Z
      // 02c: ifne 097
      // 02f: aload 0
      // 030: getfield a/CJb.d [F
      // 033: arraylength
      // 034: bipush 3
      // 035: idiv
      // 036: iload 5
      // 038: if_icmpne 082
      // 03b: goto 048
      // 03e: ldc2_w -4130231854576383282
      // 041: lload 3
      // 042: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: aload 0
      // 049: getfield a/CJb.M [F
      // 04c: arraylength
      // 04d: bipush 2
      // 04e: idiv
      // 04f: iload 5
      // 051: if_icmpne 082
      // 054: goto 061
      // 057: ldc2_w -4130231854576383282
      // 05a: lload 3
      // 05b: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: aload 0
      // 062: getfield a/CJb.I [F
      // 065: arraylength
      // 066: bipush 4
      // 067: idiv
      // 068: ldc2_w 6174234753045069403
      // 06b: lload 3
      // 06c: lcmp
      // 06d: iflt 098
      // 070: iload 5
      // 072: if_icmpeq 097
      // 075: goto 082
      // 078: ldc2_w -4130231854576383282
      // 07b: lload 3
      // 07c: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: new java/lang/AssertionError
      // 085: dup
      // 086: getstatic a/CJb.e Ljava/lang/String;
      // 089: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 08c: athrow
      // 08d: ldc2_w -4130231854576383282
      // 090: lload 3
      // 091: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: iload 2
      // 098: aload 0
      // 099: getfield a/CJb.D [F
      // 09c: arraylength
      // 09d: ldc2_w -2685627834626265746
      // 0a0: lload 3
      // 0a1: lcmp
      // 0a2: ifgt 0b8
      // 0a5: bipush 3
      // 0a6: idiv
      // 0a7: if_icmpgt 0b5
      // 0aa: return
      // 0ab: ldc2_w -4130231854576383282
      // 0ae: lload 3
      // 0af: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: iload 5
      // 0b7: iload 2
      // 0b8: if_icmpge 0cd
      // 0bb: lconst_0
      // 0bc: lload 3
      // 0bd: lcmp
      // 0be: ifge 109
      // 0c1: iload 5
      // 0c3: bipush 2
      // 0c4: imul
      // 0c5: istore 5
      // 0c7: lload 3
      // 0c8: lconst_0
      // 0c9: lcmp
      // 0ca: ifgt 0b5
      // 0cd: aload 0
      // 0ce: aload 0
      // 0cf: getfield a/CJb.D [F
      // 0d2: bipush 3
      // 0d3: iload 5
      // 0d5: imul
      // 0d6: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 0d9: putfield a/CJb.D [F
      // 0dc: aload 0
      // 0dd: aload 0
      // 0de: getfield a/CJb.d [F
      // 0e1: bipush 3
      // 0e2: iload 5
      // 0e4: imul
      // 0e5: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 0e8: putfield a/CJb.d [F
      // 0eb: aload 0
      // 0ec: aload 0
      // 0ed: getfield a/CJb.M [F
      // 0f0: bipush 2
      // 0f1: iload 5
      // 0f3: imul
      // 0f4: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 0f7: putfield a/CJb.M [F
      // 0fa: aload 0
      // 0fb: aload 0
      // 0fc: getfield a/CJb.I [F
      // 0ff: bipush 4
      // 100: iload 5
      // 102: imul
      // 103: invokestatic java/util/Arrays.copyOf ([FI)[F
      // 106: putfield a/CJb.I [F
      // 109: return
      // try (26 -> 35): 36 java/lang/IllegalArgumentException
      // try (28 -> 47): 48 java/lang/IllegalArgumentException
      // try (40 -> 63): 64 java/lang/IllegalArgumentException
      // try (52 -> 73): 73 java/lang/IllegalArgumentException
      // try (77 -> 89): 89 java/lang/IllegalArgumentException
   }

   private void W(Object[] var1) {
      long var2 = (Long)var1[1];
      int var4 = (Integer)var1[0];
      var2 = c ^ var2;

      try {
         if (var4 <= this.g.length) {
            return;
         }
      } catch (IllegalArgumentException var6) {
         throw b<"¢">(var6, -925173784180883639L, var2);
      }

      int var5 = Math.max(this.g.length, 1);

      while (true) {
         if (var5 < var4) {
            if (var2 < 1L) {
               break;
            }

            var5 *= 2;
            if (var2 <= 4934681800912610956L) {
               continue;
            }
         }

         this.g = Arrays.copyOf(this.g, var5);
         break;
      }
   }

   private static void z(Object[] var0) {
      float[] var8 = (float[])var0[2];
      int var5 = (Integer)var0[5];
      long var2 = (Long)var0[3];
      int var1 = (Integer)var0[4];
      float[] var4 = (float[])var0[0];
      int var7 = (Integer)var0[1];
      var2 = c ^ var2;

      try {
         if (var4 != null) {
            System.arraycopy(var4, var7 * var5, var8, var1 * var5, var5);
            return;
         }
      } catch (IllegalArgumentException var9) {
         throw b<"¢">(var9, 1534430080608639275L, var2);
      }

      Arrays.fill(var8, var1 * var5, (var1 + 1) * var5, ((Float)var0[6]).floatValue());
   }

   private static cI t(Object[] var0) {
      List var1 = (List)var0[1];
      long var2 = (Long)var0[0];
      var2 = c ^ var2;
      double var4 = 0.0;
      double var6 = 0.0;
      double var8 = 0.0;
      int var10 = 0;

      cI var10000;
      while (true) {
         if (var10 < var1.size()) {
            var10000 = (cI)var1.get(var10);
            if (var2 < 0L) {
               break;
            }

            cI var11 = var10000;
            cI var12 = (cI)var1.get((var10 + 1) % var1.size());
            var4 += (b<"Í">(var11, -4973278878779820691L, var2) - b<"Í">(var12, -4973278878779820691L, var2))
               * (b<"Í">(var11, -4972512955233584281L, var2) + b<"Í">(var12, -4972512955233584281L, var2));
            long var15;
            int var14 = (var15 = var2 - 1L) == 0L ? 0 : (var15 < 0L ? -1 : 1);
            var6 += (b<"Í">(var11, -4972512955233584281L, var2) - b<"Í">(var12, -4972512955233584281L, var2))
               * (b<"Í">(var11, -4979222871894527084L, var2) + b<"Í">(var12, -4979222871894527084L, var2));
            var8 += (b<"Í">(var11, -4979222871894527084L, var2) - b<"Í">(var12, -4979222871894527084L, var2))
               * (b<"Í">(var11, -4973278878779820691L, var2) + b<"Í">(var12, -4973278878779820691L, var2));
            var10++;
            if (var14 >= 0) {
               continue;
            }
         }

         var10000 = b<"Í">(new cI(var4, var6, var8), -4979036565657351519L, var2);
         break;
      }

      return var10000;
   }

   private static int i(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast a/cI
      // 07: astore 1
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: pop
      // 13: getstatic a/CJb.c J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: aload 1
      // 1a: ldc2_w -7881169477787198510
      // 1d: lload 2
      // 1e: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: invokestatic java/lang/Math.abs (D)D
      // 26: dstore 4
      // 28: aload 1
      // 29: ldc2_w -7873114557578863317
      // 2c: lload 2
      // 2d: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: invokestatic java/lang/Math.abs (D)D
      // 35: dstore 6
      // 37: aload 1
      // 38: ldc2_w -7874441829626146015
      // 3b: lload 2
      // 3c: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: invokestatic java/lang/Math.abs (D)D
      // 44: dstore 8
      // 46: dload 4
      // 48: dload 6
      // 4a: dcmpl
      // 4b: iflt 75
      // 4e: dload 4
      // 50: lload 2
      // 51: lconst_1
      // 52: lcmp
      // 53: iflt 77
      // 56: dload 8
      // 58: dcmpl
      // 59: iflt 75
      // 5c: goto 69
      // 5f: ldc2_w -7880389951111782717
      // 62: lload 2
      // 63: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: bipush 0
      // 6a: ireturn
      // 6b: ldc2_w -7880389951111782717
      // 6e: lload 2
      // 6f: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: dload 6
      // 77: dload 8
      // 79: dcmpl
      // 7a: lconst_0
      // 7b: lload 2
      // 7c: lcmp
      // 7d: ifge 84
      // 80: iflt 91
      // 83: bipush 1
      // 84: goto 92
      // 87: ldc2_w -7880389951111782717
      // 8a: lload 2
      // 8b: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/CJb.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: bipush 2
      // 92: ireturn
      // try (35 -> 47): 48 java/lang/IllegalArgumentException
      // try (39 -> 54): 54 java/lang/IllegalArgumentException
      // try (58 -> 68): 68 java/lang/IllegalArgumentException
   }

   private static double K(Object[] var0) {
      cI var2 = (cI)var0[0];
      long var3 = (Long)var0[2];
      int var1 = (Integer)var0[1];
      var3 = c ^ var3;

      try {
         if (var1 == 0) {
            return b<"Í">(var2, -5599861897520925744L, var3);
         }
      } catch (IllegalArgumentException var5) {
         throw b<"¢">(var5, -5597362247815807438L, var3);
      }

      return b<"Í">(var2, -5597585402325435613L, var3);
   }

   private static double A(Object[] var0) {
      long var1 = (Long)var0[0];
      cI var3 = (cI)var0[1];
      int var4 = (Integer)var0[2];
      var1 = c ^ var1;

      try {
         switch (var4) {
            case 0:
               return b<"Í">(var3, -7060700056675413611L, var1);
            case 1:
               return b<"Í">(var3, -7059935228039651425L, var1);
         }
      } catch (IllegalArgumentException var5) {
         throw b<"¢">(var5, -7053352078459366787L, var1);
      }

      return b<"Í">(var3, -7060700056675413611L, var1);
   }

   private static double F(Object[] var0) {
      long var5 = (Long)var0[2];
      double var3 = (Double)var0[1];
      double var1 = (Double)var0[0];
      double var7 = (Double)var0[3];
      var5 = c ^ var5;
      double var9 = var7 - var3;

      try {
         if (var9 > 1.0E-12) {
            return Math.clamp((var1 - var3) / var9, 0.0, 1.0);
         }
      } catch (IllegalArgumentException var11) {
         throw b<"¢">(var11, 1176015276443507762L, var5);
      }

      return 0.5;
   }

   static {
      a();
      long var11 = c ^ 6152171221363L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal(" Zé¼gw§z\\ë\u0007&ÖQîÆF¾[!¹;mX6ùÄ\u0092Ð¢új£\u0017´J\u0001\u0089~¯\u0090ÉeøÊÖ\u0004\u0018".getBytes("ISO-8859-1"));
      String var24 = a(var15).intern();
      int var10001 = -1;
      e = var24;
      i = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[8];
      int var3 = 0;
      String var4 = "´¬\u0001óüRý3½±¹ ´¦Ò\u0017ó\u0084\u0004÷\u0095¥tºnâ«ðÌw\u0016\u0018Íjr¯lôvt\u000bw~ß\u0010#&(";
      int var5 = "´¬\u0001óüRý3½±¹ ´¦Ò\u0017ó\u0084\u0004÷\u0095¥tºnâ«ðÌw\u0016\u0018Íjr¯lôvt\u000bw~ß\u0010#&(".length();
      byte var2 = 0;

      label44:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var19 = var6;
         var10001 = var3++;
         long var26 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var29 = -1;

         while (true) {
            long var8 = var26;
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
            long var31 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var29) {
               case 0:
                  var19[var10001] = var31;
                  if (var2 >= var5) {
                     f = var6;
                     h = new ConcurrentHashMap();
                     b = a<"a">(19181, var11 ^ 5119702757016490816L);
                     r = a<"a">(16465, var11 ^ 3105597153264884216L);
                     B = a<"a">(22991, var11 ^ 7855688218282442855L);
                     o = a<"a">(22991, var11 ^ 7855688218282442855L);
                     W = a<"a">(22991, var11 ^ 7855688218282442855L);
                     Q = a<"a">(30211, var11 ^ 4613292841361272751L);

                     label33: {
                        try {
                           if (!CJb.class.desiredAssertionStatus()) {
                              var20 = true;
                              break label33;
                           }
                        } catch (IllegalArgumentException var16) {
                           throw a(var16);
                        }

                        var20 = false;
                     }

                     p = var20;
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "¸;\u009fõ\u009bSølõ9Þæ·<ÏO";
                  var5 = "¸;\u009fõ\u009bSølõ9Þæ·<ÏO".length();
                  var2 = 0;
            }

            byte var23 = var2;
            var2 += 8;
            var7 = var4.substring(var23, var2).getBytes("ISO-8859-1");
            var19 = var6;
            var10001 = var3++;
            var26 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var29 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27150;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = h.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CJb", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = h.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/CJb" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 42;
         case 1 -> 5;
         case 2 -> 59;
         case 3 -> 21;
         case 4 -> 53;
         case 5 -> 19;
         case 6 -> 16;
         case 7 -> 13;
         case 8 -> 40;
         case 9 -> 58;
         case 10 -> 30;
         case 11 -> 61;
         case 12 -> 39;
         case 13 -> 6;
         case 14 -> 47;
         case 15 -> 46;
         case 16 -> 1;
         case 17 -> 12;
         case 18 -> 23;
         case 19 -> 17;
         case 20 -> 2;
         case 21 -> 28;
         case 22 -> 4;
         case 23 -> 45;
         case 24 -> 56;
         case 25 -> 35;
         case 26 -> 27;
         case 27 -> 38;
         case 28 -> 51;
         case 29 -> 11;
         case 30 -> 33;
         case 31 -> 26;
         case 32 -> 24;
         case 33 -> 14;
         case 34 -> 48;
         case 35 -> 55;
         case 36 -> 63;
         case 37 -> 9;
         case 38 -> 41;
         case 39 -> 43;
         case 40 -> 44;
         case 41 -> 36;
         case 42 -> 34;
         case 43 -> 22;
         case 44 -> 52;
         case 45 -> 37;
         case 46 -> 62;
         case 47 -> 25;
         case 48 -> 3;
         case 49 -> 54;
         case 50 -> 10;
         case 51 -> 31;
         case 52 -> 50;
         case 53 -> 60;
         case 54 -> 15;
         case 55 -> 7;
         case 56 -> 57;
         case 57 -> 49;
         case 58 -> 32;
         case 59 -> 20;
         case 60 -> 8;
         case 61 -> 29;
         case 62 -> 18;
         default -> 0;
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
      j[0] = "<B%@l";
      j[1] = "L\u00066n+8G\t'!L8J\u0002'ni\u0015T\u00005b`:R\"8l`$R\u000e/a";
      j[2] = "o\u0007nz";
      j[3] = boolean.class;
      k[3] = "java/lang/Boolean";
      j[4] = void.class;
      k[4] = "java/lang/Void";
      j[5] = "n5=s";
      j[6] = double.class;
      k[6] = "java/lang/Double";
      j[7] = "r\u0007\u0017\\";
      j[8] = int.class;
      k[8] = "java/lang/Integer";
      j[9] = "b#kIF";
      j[10] = ")\u0012\tR+q\\2\u0002]:>=<\tV>dI";
      j[11] = "?\u001e\u000e(";
      j[12] = "4g";
      j[13] = "P`<\"S";
      j[14] = "\u0013-C\u001ecRf\rH\u0011r\u001d\u0007\u0003C\u001avGs";
      j[15] = "\u007f6\u001d;B/\n\u0016\u00164S`k\u0018\u001d?W:\u001f";
      j[16] = "\\\b|vHu)(wyY:H&|r]`<";
      j[17] = ":4mk";
      j[18] = "\u0006\u0014G\u0014\u0010";
      j[19] = "a9\u0004pT8\u0014\u0019\u000f\u007fEwu\u0017\u0004tA-\u0001";
      j[20] = "eVI;{[\u0010vB4j\u0014qxI?nN\u0005";
      j[21] = " %)3\u0002\u000bU\u0005\"<\u0013D4\u000b)7\u0017\u001e@";
      j[22] = "\u000bZF)\u00058~zM&\u0014w\u001ftF-\u0010-k";
      j[23] = "3\u0006E+mbF&N$|-'(E/xwS";
      j[24] = "&</C;\u0013S\u001c$L*\\2\u0012/G.\u0006F";
      j[25] = "ZK$\u0010L";
      j[26] = "e\u0004";
      j[27] = "E\u0016V\u0004\u001dcN\u0019GK|mE\u0012C\u0011";
      j[28] = "P]";
      j[29] = ".{";
      j[30] = "e\u000e";
      j[31] = "XC`}N\u0003-ckr_LLm`y[\u00168";
      j[32] = "I]";
      j[33] = "=R;r\u000e=Hr0}\u001fr)|;v\u001b(]";
      j[34] = "=vIqauHVB~p:)XIut`]";
      j[35] = "2tq3";
      j[36] = "\nEw=d";
      j[37] = "?-3Au\u0006?jiW\t)l\u0014hXw\u0006n~h\u0003g\t\u0002";
      j[38] = "qP\"LCIq\u0017xZ?jLT|VBQ(T;\fT-";
      j[39] = "\fSL\u0014\u0006GYE\u0007\u0004a\u00112O]\u0000\u0002A@R\bI\u0013|";
      j[40] = "|-d\u000b\u0000'|58v\u000fH!b4\u000e\u0003:!;/\u0010fq%5&\u0013\u0014q|.8v";
      j[41] = "p^\u0018NP\u001eg\tDWhBe\u001a\u001cM\u0013/}\u0018\nE\u0012N#\u001dO\u0018h\u0015!\u0001D\u0014\u0004Bp_H)";
      j[42] = "#b<;\u001b\u0002*yp0e\u0011\u001a>qgTTvi 9Xi!> a\u001c\u0019y~ume";
      j[43] = "\u0000_w.M%\u0000G+SbJ\u0002Uq3I)\u0016\u001d6)+v\u0000S)?Av[C&S";
      j[44] = "t\b@\u0006P` \u001dI\u0014\"A\u001f\nY\u001aNxu^L\u0013\\";
      j[45] = "ytZ[%Syl\u0006&3<{~\\F!_o6\u001b\\C\u0007'j\u0000_3_g?\f&";
      j[46] = "~%A\u0013f)ir\u001d\n^]\u0012p\u0015\u00199 #gBE ";
      j[47] = "\fW\u001e:\u0011C\fOBG\u001a,\u000e]\u0018'\u0015O\u001a\u0015_=wH\u001a\u001fY!\u0018H\u0002C$";
      j[48] = "@{3v@\u000e@co\u000boa\u001atsfAZOb8v&\r\u001ddn3\u0017\u001aJ8w\u000bB\u0013\u001etodB\u000bB\t";
      j[49] = "\nf`\bL\u0007_p+\u0018+[4~z\u0005MBO+q\tP<";
      j[50] = "\u001e8YF\u0006]\u001e \u0005;?2\u001c2_[\u0002Q\bz\u0018A`\t@&\u0003B\u0010Q\u0000s\u000f;";
      j[51] = ":BROAZoT\u0019_&\u0001\u0004ZHB@\u001f\u007f\u000fCN]a";
      j[52] = "\r!`17V\r9<L\n9\u0002:* #SV/#2Q\u0007\u0014)7+jR\u0002b'L";
      j[53] = ",+kNM6,373FY.!mSI::i*I+br51J[:2`=3";
      j[54] = "db\u001f.IBmyS%7`]>Rr\u0006\u00141i\u0003,\n)";
      j[55] = "X(\u001e\u0003Dm\u00114\nQ<l?LY\nBi\u000f&YQRfc";
      j[56] = "|\"\u007fj\u000235>k8z2\u001dF8c\u00047+,88\u00148G";
      j[57] = "\u0010\"\u0005C=\u0014\u0010e_UA\u0002-&[Y<\fI&\u001c\u0003*p\u0010\"\u0005C=\u0014\u0010e_UA";
      j[58] = "\u0007\u0015N+p$R\u0003\u0005;\u0017P9\rT&qaBX_*l\u001f";
      j[59] = "\r&!D\u0017W\r>}9\u00038\u000f,'Y\u0013[\u001bd`Cq\u0003S8{@\u0001[\u0013mw9";
      j[60] = "sJS.Ov&\\\u0018>(\u0000M\t\u0014!H?1RW=CM";
      j[61] = "!Wp=\f\u0011tA;-kP\u001fJd(\u0014JePs>\n*";
      j[62] = "\u000fFH;+WGD\u001fz\u0016iwIMhq\u0013F^\u001a4h+";
      j[63] = "\u007f\u0007h\u001bz2\u007f\u001f4ff]}\rn\u0006~>iE)\u001c\u001c`\"\u0012/\u001ax`eH9f";
      j[64] = "\u001bK\u0004-\u0015YRW\u0010\u007fmXA/C$\u0013]LEC\u007f\u0003R ";
      j[65] = "\tJ1>\u0016'\tRmC\fH\u000b@7#\u0012+\u001f\bp9puT_v?\u0014u\u0013\u0005`C";
      j[66] = "\u0005\u007fPm\u0012c\u00058\n{nz8{\u000ew\u0013{\\{I-\u0005\u0007\u0005\u007fPm\u0012c\u00058\n{n";
      j[67] = "%y.\u0012`4qsi\u001e\u0000.\u001ah\u007f\u0005cqhu*Lr";
      j[68] = "S>!R)7\u0006(jBN]m/bR)4\\85\u000e0\fS>!R)7\u0006(jBN";
      j[69] = "\u0014|lb\u0014\t\u0014;6th&wE7{\u0016\tE/7 \u0006\u0006)";
      j[70] = "}n^\u0000[j4rJR#k\u0019\n\u0019\t]n*`\u0019RMaF";
      j[71] = "k7-cY\u0016k/q\u001e}yi=+~]\u001a}uld?\u001d}\u007fjxP\u001de#\u0017";
      j[72] = "G\u0006Gz{PG\u001e\u001b\u0007}?E\fAg\u007f\\QD\u0006}\u001d\u0004\u0019\u0018\u001d~m\\YM\u0011\u0007";
      j[73] = "\u0002Ii$Y+\u0018^\u007f:9>bG\u007f#F1\u0018]h5X";
      j[74] = "\rs|\u0014\r\n\rk i\u0012eW<$\t\u0019\u0019\f\u007f8\u0002k[Tc&\u001b\u0017\u0000\u0017\u007f-iUX\u000ba4\u0015\u000e\u001b\u0017jF\r\u0019_\u0014g)\r\u0001\u0003i";
      j[75] = "}\u0017^ .k}\u000f\u0002])\u0004\u007f\u001dX=*gkU\u001f'H:$\u0007\u0004/4ag\u001b\u000f]";
      j[76] = "$\u0018Y\u0019l\u001e$\u0000\u0005dEq}S\u0004\u0019v\u0015}\u0014^\u000f\nLy\r\u001e\u0018nL>W\bd6\u0015>\u000e\u000f\u000e6N.\u0001cXn\u000f$\u0006\tX5\u001f+j]Yh\u00112\u0016\u0006\u001at\u001a@";
      j[77] = "u\u0000%\u0015V*u\u0018yh~Ew\n#\bR&cBd\u00120yu\f{\u0004Zy.\u001cth";
      j[78] = "l\fbbbJ9\u001a)r\u0005\u001eRO%me\u0003.\u0014fqnq";
      j[79] = "mM.lK-6O\"r7=\\FwtL3>\u001duxR";
      j[80] = ".]-\u0010\u0016).\u001aw\u0006j\u0006]dv\t\u0014)\u007f\u000evR\u0004&\u0013";
      j[81] = "fC\u0011p]\f3UZ`:fX[\u000b}\\I#\u000e\u0000qA7";
      j[82] = "lY\u0014IEv9O_Y\"\u0001R\u001aSFB?.A\u0010ZIM";
      j[83] = ";\"A\u007f~\u0006b4S`@c\\5_s\"\u0005alIa=";
      j[84] = "+0\nW(=+(V*\rR):\fJ,1=rKPNn+<TF$np,[*";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4], false, CJb.class.getClassLoader());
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
            var12 = b(1920892351673025L, 0L);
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
            var23 = b(1920892351673025L, 0L);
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
            var23 = b(1920892351673025L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 240 && var8 != 165 && var8 != 'K' && var8 != 201) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 162) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 165) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'K') {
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
         throw new RuntimeException("a/CJb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
