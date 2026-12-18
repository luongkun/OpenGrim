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

public class s5 {
   private static final jI J;
   private final aV q;
   private final Hx E;
   private static final long a = odd.eq(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final Object[] h = new Object[7];
   private static final String[] i = new String[7];

   public s5(aV var1, Hx var2) {
      this.q = var1;
      this.E = var2;
   }

   public void R(rq var1, rq var2) {
      long var3 = a ^ 118425743907695L;
      long var5 = (var3 ^ 95892656081183L) >>> 32;
      int var7 = (int)((var3 ^ 95892656081183L) << 32 >>> 32);
      ia.N().K().h(n_.L, var2, var4 -> {
         long var5x = (var5 << 32 | (long)var7 << 32 >>> 32) ^ a;
         var4.W(a<"a">(10728, 9025384713292876609L ^ var5x), var1.T(), CB.Y);
      });
   }

   public void v(rq var1, rq var2, y var3, Gz var4) {
      long var5 = a ^ 110091830012639L;
      long var7 = var5 ^ 109153228871019L;
      double var10003 = var3.yc();
      double var10004 = var3.bX().v5();
      Object[] var10009 = new Object[]{null, null, null, null, null, var3.bX().vD(), var4};
      var10009[4] = var7;
      var10009[3] = var10004;
      var10009[2] = var10003;
      var10009[1] = var2;
      var10009[0] = var1;
      this.J(var10009);
   }

   public void W(rq var1, Vz var2, Gz var3, rq var4) {
      long var5 = a ^ 30839151933352L;
      long var7 = var5 ^ 30145229834268L;
      double var10003 = var2.Cb();
      double var10004 = var2.KU().v5();
      Object[] var10009 = new Object[]{null, null, null, null, null, var2.KU().vD(), var3};
      var10009[4] = var7;
      var10009[3] = var10004;
      var10009[2] = var10003;
      var10009[1] = var4;
      var10009[0] = var1;
      this.J(var10009);
   }

   private void J(Object[] var1) {
      double var2 = (Double)var1[2];
      Gz var12 = (Gz)var1[6];
      long var6 = (Long)var1[4];
      rq var10 = (rq)var1[1];
      double var4 = (Double)var1[3];
      rq var11 = (rq)var1[0];
      double var8 = (Double)var1[5];
      var6 = a ^ var6;
      long var13 = var6 ^ 29502592784219L;
      double var15 = G6.B();
      double var17 = (var12.p() * var4 + var12.P() * var8) * var15;
      double var19 = (var12.q() * var4 + var12.D() * var8) * var15;
      double var21 = Math.hypot(var12.p(), var12.q());
      double var23 = Math.hypot(var12.P(), var12.D());
      double var25 = var2 * (var21 + var23) * 0.5 * var15;
      ia.N().K().h(n_.U, var10, var9 -> {
         var13 = a ^ var13;
         long var10x = var13 ^ 70985193606796L;
         var9.W(a<"a">(10728, 9025419662868894602L ^ var13), var11.T(), CB.Y);
         var9.H(var9x -> {
            var10x = a ^ var10x;
            var9x.l(a<"a">(7382, 5286634949544938094L ^ var10x), 1.0F / var11.T(), 1.0F / var11.n());
            var9x.l(a<"a">(5313, 9182693606945522302L ^ var10x), (float)var17, (float)var19);
            var9x.O(a<"a">(22010, 1469699176364032840L ^ var10x), (float)var25);
         });
      });
   }

   public void D(rq var1, rq var2, rq var3, boolean var4, boolean var5, boolean var6) {
      long var7 = a ^ 78624570172127L;
      long var10001 = var7 ^ 123409987750701L;
      int var9 = (int)((var7 ^ 123409987750701L) >>> 48);
      int var10 = (int)((var7 ^ 123409987750701L) << 16 >>> 32);
      int var11 = (int)(var10001 << 48 >>> 48);
      ia.N().K().h(n_.Y, var3, var8 -> {
         long var9x = ((long)var0 << 48 | (long)var10 << 32 >>> 16 | (long)var4x << 48 >>> 48) ^ a;
         long var11x = (var9x ^ 117110819761948L) >>> 8;
         int var13 = (int)((var9x ^ 117110819761948L) << 56 >>> 56);
         var8.W(a<"a">(14410, 4504734765570400615L ^ var9x), var1.T(), CB.Y);
         var8.W(a<"a">(11800, 444819295147341616L ^ var9x), var2.T(), CB.Y);
         var8.H(var6xx -> {
            long var7xx = (var11x << 8 | (long)var5xx << 56 >>> 56) ^ a;
            AY[] var9xx = c<"É">(-6576649700332141841L, var7xx);

            RE var10000;
            String var10001x;
            byte var10002;
            label56: {
               label55: {
                  try {
                     var10000 = var6xx;
                     var10001x = a<"a">(7566, 6209751349923908076L ^ var7xx);
                     var10002 = var4;
                     if (var9xx != null) {
                        break label56;
                     }

                     if (var4 != 0) {
                        break label55;
                     }
                  } catch (Pl var12) {
                     throw c<"É">(var12, -6576434626156984632L, var7xx);
                  }

                  var10002 = 0;
                  break label56;
               }

               var10002 = 1;
            }

            label47: {
               label46: {
                  try {
                     var10000.N(var10001x, var10002);
                     var10000 = var6xx;
                     var10001x = a<"a">(1098, 4893604867666776109L ^ var7xx);
                     var10002 = var5;
                     if (var9xx != null) {
                        break label47;
                     }

                     if (var5 != 0) {
                        break label46;
                     }
                  } catch (Pl var11xx) {
                     throw c<"É">(var11xx, -6576434626156984632L, var7xx);
                  }

                  var10002 = 0;
                  break label47;
               }

               var10002 = 1;
            }

            label38: {
               label37: {
                  try {
                     var10000.N(var10001x, var10002);
                     var10000 = var6xx;
                     var10001x = a<"a">(17300, 373415645716109310L ^ var7xx);
                     var10002 = var6;
                     if (var9xx != null) {
                        break label38;
                     }

                     if (var6 != 0) {
                        break label37;
                     }
                  } catch (Pl var10x) {
                     throw c<"É">(var10x, -6576434626156984632L, var7xx);
                  }

                  var10002 = 0;
                  break label38;
               }

               var10002 = 1;
            }

            var10000.N(var10001x, var10002);
         });
      });
   }

   public void p(rq var1, rq var2, KO var3, Runnable var4) {
      J.f(var1);
      J.r();
      ia.N().K().S(J, var4);
      this.E.j(Ts.q(J), var1, var2, var3);
   }

   public void g(rq param1, rq param2, rq param3, g0 param4, TD param5, Gz param6, boolean param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/s5.a J
      // 003: ldc2_w 27885735855967
      // 006: lxor
      // 007: lstore 8
      // 009: ldc2_w 7280719231279219550
      // 00c: lload 8
      // 00e: invokedynamic É (JJ)[La/AY; bsm=a/s5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 10
      // 015: aload 4
      // 017: instanceof a/y
      // 01a: dup
      // 01b: istore 16
      // 01d: aload 10
      // 01f: ifnonnull 06a
      // 022: ifeq 04b
      // 025: goto 033
      // 028: ldc2_w 7280785596632745849
      // 02b: lload 8
      // 02d: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/s5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: iload 16
      // 035: sipush 17691
      // 038: ldc2_w 6844060717078938025
      // 03b: lload 8
      // 03d: lxor
      // 03e: invokedynamic e (IJ)I bsm=a/s5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ixor
      // 044: istore 17
      // 046: aload 10
      // 048: ifnull 258
      // 04b: iload 16
      // 04d: sipush 27840
      // 050: ldc2_w 8426042592702998641
      // 053: lload 8
      // 055: lxor
      // 056: invokedynamic e (IJ)I bsm=a/s5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ixor
      // 05c: goto 06a
      // 05f: ldc2_w 7280785596632745849
      // 062: lload 8
      // 064: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/s5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: istore 17
      // 06c: aload 10
      // 06e: ifnull 258
      // 071: aload 4
      // 073: checkcast a/y
      // 076: astore 13
      // 078: aload 10
      // 07a: aload 13
      // 07c: invokevirtual a/y.q6 ()La/pD;
      // 07f: astore 11
      // 081: ifnull 0f4
      // 084: aload 4
      // 086: instanceof a/Vz
      // 089: aload 10
      // 08b: ifnonnull 0d9
      // 08e: goto 09c
      // 091: ldc2_w 7280785596632745849
      // 094: lload 8
      // 096: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/s5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: dup
      // 09d: istore 16
      // 09f: ifeq 0ba
      // 0a2: iload 16
      // 0a4: sipush 8400
      // 0a7: ldc2_w 8310446549617075296
      // 0aa: lload 8
      // 0ac: lxor
      // 0ad: invokedynamic e (IJ)I bsm=a/s5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ixor
      // 0b3: istore 17
      // 0b5: aload 10
      // 0b7: ifnull 258
      // 0ba: iload 16
      // 0bc: sipush 6389
      // 0bf: ldc2_w 2864799619669220422
      // 0c2: lload 8
      // 0c4: lxor
      // 0c5: invokedynamic e (IJ)I bsm=a/s5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ixor
      // 0cb: goto 0d9
      // 0ce: ldc2_w 7280785596632745849
      // 0d1: lload 8
      // 0d3: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/s5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: istore 17
      // 0db: aload 10
      // 0dd: ifnull 258
      // 0e0: aload 4
      // 0e2: checkcast a/Vz
      // 0e5: astore 12
      // 0e7: aload 10
      // 0e9: aload 12
      // 0eb: invokevirtual a/Vz.jH ()La/pD;
      // 0ee: astore 11
      // 0f0: ifnull 0f4
      // 0f3: return
      // 0f4: aload 4
      // 0f6: aload 10
      // 0f8: ifnonnull 11f
      // 0fb: instanceof a/Vz
      // 0fe: ifeq 135
      // 101: goto 10f
      // 104: ldc2_w 7280785596632745849
      // 107: lload 8
      // 109: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/s5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: aload 4
      // 111: goto 11f
      // 114: ldc2_w 7280785596632745849
      // 117: lload 8
      // 119: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/s5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: checkcast a/Vz
      // 122: astore 14
      // 124: new a/MD
      // 127: dup
      // 128: invokespecial a/MD.<init> ()V
      // 12b: aload 5
      // 12d: aload 14
      // 12f: invokevirtual a/MD.W (La/TD;La/Vz;)La/ls;
      // 132: goto 141
      // 135: new a/MD
      // 138: dup
      // 139: invokespecial a/MD.<init> ()V
      // 13c: aload 5
      // 13e: invokevirtual a/MD.Q (La/TD;)La/ls;
      // 141: astore 13
      // 143: aload 13
      // 145: aload 10
      // 147: ifnonnull 170
      // 14a: invokevirtual a/ls.Y ()D
      // 14d: dconst_0
      // 14e: dcmpg
      // 14f: ifle 178
      // 152: goto 160
      // 155: ldc2_w 7280785596632745849
      // 158: lload 8
      // 15a: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/s5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: athrow
      // 160: aload 13
      // 162: goto 170
      // 165: ldc2_w 7280785596632745849
      // 168: lload 8
      // 16a: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/s5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: athrow
      // 170: invokevirtual a/ls.U ()D
      // 173: dconst_0
      // 174: dcmpg
      // 175: ifgt 184
      // 178: return
      // 179: ldc2_w 7280785596632745849
      // 17c: lload 8
      // 17e: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/s5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: athrow
      // 184: getstatic a/s5.J La/jI;
      // 187: aload 2
      // 188: invokeinterface a/jI.f (La/rq;)V 2
      // 18d: aload 10
      // 18f: getstatic a/s5.J La/jI;
      // 192: invokeinterface a/jI.r ()V 1
      // 197: new a/e_
      // 19a: dup
      // 19b: new a/Lr
      // 19e: dup
      // 19f: sipush 1807
      // 1a2: ldc2_w 5790658098110649050
      // 1a5: lload 8
      // 1a7: lxor
      // 1a8: invokedynamic a (IJ)Ljava/lang/String; bsm=a/s5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: getstatic a/Gz.G La/Gz;
      // 1b0: getstatic a/oI.a La/oI;
      // 1b3: invokespecial a/Lr.<init> (Ljava/lang/String;La/Gz;La/oI;)V
      // 1b6: new a/fI
      // 1b9: dup
      // 1ba: aload 13
      // 1bc: invokevirtual a/ls.Y ()D
      // 1bf: aload 13
      // 1c1: invokevirtual a/ls.U ()D
      // 1c4: getstatic a/G4.H La/G4;
      // 1c7: dconst_0
      // 1c8: ldc2_w 1.5
      // 1cb: invokespecial a/fI.<init> (DDLa/G4;DD)V
      // 1ce: invokespecial a/e_.<init> (La/Lr;La/FO;)V
      // 1d1: astore 14
      // 1d3: invokestatic a/ia.N ()La/ia;
      // 1d6: invokeinterface a/ia.K ()La/pX; 1
      // 1db: getstatic a/s5.J La/jI;
      // 1de: aload 0
      // 1df: aload 14
      // 1e1: aload 11
      // 1e3: aload 6
      // 1e5: aload 13
      // 1e7: invokedynamic run (La/s5;La/e_;La/pD;La/Gz;La/ls;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/s5.lambda$composite$0 (La/e_;La/pD;La/Gz;La/ls;)V, ()V ]
      // 1ec: invokeinterface a/pX.S (La/rq;Ljava/lang/Runnable;)V 3
      // 1f1: getstatic a/s5.J La/jI;
      // 1f4: aload 1
      // 1f5: bipush 0
      // 1f6: invokestatic a/Ts.l (La/rq;La/rq;Z)La/Ts;
      // 1f9: astore 15
      // 1fb: ifnonnull 231
      // 1fe: iload 7
      // 200: ifeq 236
      // 203: goto 211
      // 206: ldc2_w 7280785596632745849
      // 209: lload 8
      // 20b: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/s5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: athrow
      // 211: aload 0
      // 212: getfield a/s5.E La/Hx;
      // 215: aload 15
      // 217: aload 2
      // 218: aload 3
      // 219: aload 4
      // 21b: invokeinterface a/g0.blendMode ()La/KO; 1
      // 220: invokevirtual a/Hx.j (La/Ts;La/rq;La/rq;La/KO;)V
      // 223: goto 231
      // 226: ldc2_w 7280785596632745849
      // 229: lload 8
      // 22b: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/s5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: athrow
      // 231: aload 10
      // 233: ifnull 257
      // 236: aload 0
      // 237: getfield a/s5.E La/Hx;
      // 23a: aload 15
      // 23c: aload 2
      // 23d: aload 3
      // 23e: aload 4
      // 240: invokeinterface a/g0.blendMode ()La/KO; 1
      // 245: dconst_1
      // 246: invokevirtual a/Hx.S (La/Ts;La/rq;La/rq;La/KO;D)V
      // 249: goto 257
      // 24c: ldc2_w 7280785596632745849
      // 24f: lload 8
      // 251: invokedynamic É (Ljava/lang/Object;JJ)La/Pl; bsm=a/s5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: athrow
      // 257: return
      // 258: iload 17
      // 25a: iload 16
      // 25c: ixor
      // 25d: sipush 6389
      // 260: ldc2_w 2864799619669220422
      // 263: lload 8
      // 265: lxor
      // 266: invokedynamic e (IJ)I bsm=a/s5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: ixor
      // 26c: tableswitch 32 0 3 -377 -488 -507 -396
      // 28c: aconst_null
      // 28d: athrow
      // try (12 -> 15): 16 a/Pl
      // try (28 -> 37): 38 a/Pl
      // try (52 -> 57): 58 a/Pl
      // try (73 -> 82): 83 a/Pl
      // try (99 -> 104): 105 a/Pl
      // try (102 -> 110): 111 a/Pl
      // try (130 -> 137): 138 a/Pl
      // try (133 -> 143): 144 a/Pl
      // try (148 -> 153): 153 a/Pl
      // try (202 -> 205): 206 a/Pl
      // try (203 -> 218): 219 a/Pl
      // try (223 -> 234): 235 a/Pl
   }

   public static void m() {
      J.Q();
   }

   static {
      a();
      long var11 = a ^ 76525023120276L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[10];
      int var18 = 0;
      String var17 = "sâÁm\u00901Winÿó\u0010d\u0010Zb\u0010 µZ¬ßHóÚ¬_)²¿\u0006U [dA\u001anpb\u0094\r\u0092ìojøQü_\u0015i\u001f\u0088\u0019#(±[\u009f/CÁ\u0017³ \u0016¦Ö{\u0087Ùd\u009fü§ò®Ú+Ê.À\u0083\u009b\u0085ï\u00148yµ\u0096_J\u0010ÆÊt0\u0017È\u0014¿\u0004.RÏ»µ¯_\u0087¡-\u00adq|\u0082Ô¹à{Ökn¢\u00905.·\u0085ïR´Å\u0006¶\u0099\u008f\u0095\u001aÄÁ\u0005K~*(\u000bV#Ôô\u009biI\u008eÝ>&ôDèí+Ê0QC\"êÔTvã*<\u0096Ù\u0088k\u0011Ìü\u008bÕ\u0081S \bC4\u000eUº©Cåÿ×_Ý\u0017Oì4¬\u0089\u0085\u0092\u001fìs\u008eiÅd\u0015bË\u00820\u009cY\\Æ\u0002HÕòKÜ¨ñA#ªí\u008e\u0014h×ú\u0094î¬\u00ad¸³/B]\\$1\n\u009dìÏz\r\u000b\"c\u000e\u0010Ôýó\u0085 \u009f\u009dË\u0088\u00154\u008d\u008f\u009c\u0096\u0003\u0084]iB¿bU7m\u009e´\u009bê¼zBeôÅ\u008b;";
      int var19 = "sâÁm\u00901Winÿó\u0010d\u0010Zb\u0010 µZ¬ßHóÚ¬_)²¿\u0006U [dA\u001anpb\u0094\r\u0092ìojøQü_\u0015i\u001f\u0088\u0019#(±[\u009f/CÁ\u0017³ \u0016¦Ö{\u0087Ùd\u009fü§ò®Ú+Ê.À\u0083\u009b\u0085ï\u00148yµ\u0096_J\u0010ÆÊt0\u0017È\u0014¿\u0004.RÏ»µ¯_\u0087¡-\u00adq|\u0082Ô¹à{Ökn¢\u00905.·\u0085ïR´Å\u0006¶\u0099\u008f\u0095\u001aÄÁ\u0005K~*(\u000bV#Ôô\u009biI\u008eÝ>&ôDèí+Ê0QC\"êÔTvã*<\u0096Ù\u0088k\u0011Ìü\u008bÕ\u0081S \bC4\u000eUº©Cåÿ×_Ý\u0017Oì4¬\u0089\u0085\u0092\u001fìs\u008eiÅd\u0015bË\u00820\u009cY\\Æ\u0002HÕòKÜ¨ñA#ªí\u008e\u0014h×ú\u0094î¬\u00ad¸³/B]\\$1\n\u009dìÏz\r\u000b\"c\u000e\u0010Ôýó\u0085 \u009f\u009dË\u0088\u00154\u008d\u008f\u009c\u0096\u0003\u0084]iB¿bU7m\u009e´\u009bê¼zBeôÅ\u008b;"
         .length();
      char var16 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new ConcurrentHashMap();
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "\u001d¡\u0019\u0090\u0092pOb\u0013å#Á~\u0012ð\u0007";
                     int var5 = "\u001d¡\u0019\u0090\u0092pOb\u0013å#Á~\u0012ð\u0007".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new ConcurrentHashMap();
                                    J = ia.N().K().A(ef.U, false);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "ü\u000eÊEÕUérî¶³ª\\ÀÔ\u00ad";
                                 var5 = "ü\u000eÊEÕUérî¶³ª\\ÀÔ\u00ad".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "aäÜ\u0087õ\u0095F>3âD,ä\u0084\u008c\b+Å{+tÀ³<0\u0010©286xW~íRÌf\u008d3MuG\u008eã\u0015=¹Ûhs\u0082*8à£Îá\u0001 \u009b_\u0088Q38\u009dNÙñ9tîz";
                  var19 = "aäÜ\u0087õ\u0095F>3âD,ä\u0084\u008c\b+Å{+tÀ³<0\u0010©286xW~íRÌf\u008d3MuG\u008eã\u0015=¹Ûhs\u0082*8à£Îá\u0001 \u009b_\u0088Q38\u009dNÙñ9tîz"
                     .length();
                  var16 = 24;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12505;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/s5", var11);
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
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/s5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8634;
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
      long var5 = e[var3];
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
      Object[] var9 = (Object[])g.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            g.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/s5", var15);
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
         throw new RuntimeException("a/s5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 62;
         case 1 -> 5;
         case 2 -> 22;
         case 3 -> 14;
         case 4 -> 20;
         case 5 -> 16;
         case 6 -> 17;
         case 7 -> 27;
         case 8 -> 11;
         case 9 -> 37;
         case 10 -> 46;
         case 11 -> 8;
         case 12 -> 49;
         case 13 -> 28;
         case 14 -> 31;
         case 15 -> 55;
         case 16 -> 45;
         case 17 -> 21;
         case 18 -> 19;
         case 19 -> 1;
         case 20 -> 3;
         case 21 -> 36;
         case 22 -> 52;
         case 23 -> 7;
         case 24 -> 59;
         case 25 -> 58;
         case 26 -> 9;
         case 27 -> 42;
         case 28 -> 12;
         case 29 -> 57;
         case 30 -> 0;
         case 31 -> 29;
         case 32 -> 54;
         case 33 -> 33;
         case 34 -> 10;
         case 35 -> 51;
         case 36 -> 26;
         case 37 -> 18;
         case 38 -> 4;
         case 39 -> 6;
         case 40 -> 15;
         case 41 -> 61;
         case 42 -> 13;
         case 43 -> 63;
         case 44 -> 23;
         case 45 -> 44;
         case 46 -> 30;
         case 47 -> 43;
         case 48 -> 56;
         case 49 -> 39;
         case 50 -> 2;
         case 51 -> 60;
         case 52 -> 40;
         case 53 -> 38;
         case 54 -> 50;
         case 55 -> 47;
         case 56 -> 25;
         case 57 -> 24;
         case 58 -> 41;
         case 59 -> 48;
         case 60 -> 35;
         case 61 -> 53;
         case 62 -> 32;
         default -> 34;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "\\W\\z";
      h[1] = "\u0017eg<m6w";
      h[2] = " \u0007B\u007f";
      h[3] = "GLcM";
      h[4] = "tVko_w\u007fYz >ytR~z";
      h[5] = "zC7W\u0011\u0001uF(.|93T0L^\tt\n!.";
      h[6] = "~\u0000^\u0007D)+\tP\u0007\"9GHDYI?+CA\u001dEP}\b\u0005\tM<v\rA\u0005\"";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, s5.class.getClassLoader());
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            h[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  h[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(328094052192201L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            h[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(328094052192201L, 0L);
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
                  h[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(328094052192201L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 't' && var8 != 236 && var8 != 213 && var8 != 230) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 195) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 201) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 236) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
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
         throw new RuntimeException("a/s5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
