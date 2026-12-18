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
import java.util.Iterator;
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
import org.jspecify.annotations.Nullable;

public class Ur extends xC implements F5 {
   private final AB b;
   private final Aj N;
   private final bX o;
   private final QI I;
   private static final long a = odd.DC(MethodHandles.lookup().lookupClass());
   private static final long[] c;
   private static final ConcurrentMap d;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[7];
   private static final String[] h = new String[7];

   public Ur() {
      long var1 = a ^ 59158404249490L;
      super(eu.B(a<"f">(4649, 1807537833903920649L ^ var1), false, zO.Z));
      this.b = new AB(this).U(true).G(true).p(true);
      int[] var10004 = new int[a<"f">(29835, 5950483492711624891L ^ var1)];
      var10004[0] = a<"f">(14525, 7132829073072700567L ^ var1);
      var10004[1] = a<"f">(30025, 2639042359592350053L ^ var1);
      var10004[2] = a<"f">(32608, 6473748638344084312L ^ var1);
      var10004[3] = a<"f">(25354, 3922638914349819683L ^ var1);
      var10004[4] = a<"f">(16153, 3766072057998621494L ^ var1);
      var10004[5] = a<"f">(14525, 7132829073072700567L ^ var1);
      var10004[a<"f">(30928, 2641835158454009065L ^ var1)] = a<"f">(9518, 3194851617323131144L ^ var1);
      var10004[a<"f">(30142, 8096044302731964829L ^ var1)] = a<"f">(16830, 5789365230846068124L ^ var1);
      this.N = new Aj(this, N9.N(var10004));
      var10004 = new int[a<"f">(26553, 686367055465702292L ^ var1)];
      var10004[0] = a<"f">(14525, 7132829073072700567L ^ var1);
      var10004[1] = a<"f">(9518, 3194851617323131144L ^ var1);
      var10004[2] = a<"f">(16830, 5789365230846068124L ^ var1);
      var10004[3] = a<"f">(16153, 3766072057998621494L ^ var1);
      var10004[4] = a<"f">(16830, 5789365230846068124L ^ var1);
      var10004[5] = a<"f">(27565, 5220352408077627283L ^ var1);
      var10004[a<"f">(30928, 2641835158454009065L ^ var1)] = a<"f">(5950, 1906787609023091458L ^ var1);
      var10004[a<"f">(30142, 8096044302731964829L ^ var1)] = a<"f">(15283, 8925642173397581710L ^ var1);
      var10004[a<"f">(29835, 5950483492711624891L ^ var1)] = a<"f">(32608, 6473748638344084312L ^ var1);
      var10004[a<"f">(29449, 7771040321351677742L ^ var1)] = a<"f">(10690, 3408536350553222636L ^ var1);
      var10004[a<"f">(4303, 33851110839915765L ^ var1)] = a<"f">(11030, 3401719611706289971L ^ var1);
      var10004[a<"f">(4463, 2270907754136245584L ^ var1)] = a<"f">(27936, 307794444834433281L ^ var1);
      this.o = new bX(this, N9.N(var10004)).P(() -> false);
      this.I = new QI();
      this.N.x(this.o);
   }

   @EventHandler
   public void q(Yo param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ur.a J
      // 03: ldc2_w 121513741909267
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3372275117000080097
      // 0b: lload 2
      // 0c: invokedynamic $ (JJ)[La/AY; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: invokevirtual a/Ur.k ()Z
      // 17: ifeq 62
      // 1a: aload 1
      // 1b: invokevirtual a/Yo.i ()La/Di;
      // 1e: astore 6
      // 20: aload 6
      // 22: aload 4
      // 24: ifnull 49
      // 27: instanceof a/vx
      // 2a: ifeq 62
      // 2d: goto 3a
      // 30: ldc2_w 3372144741036724347
      // 33: lload 2
      // 34: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 6
      // 3c: goto 49
      // 3f: ldc2_w 3372144741036724347
      // 42: lload 2
      // 43: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: checkcast a/vx
      // 4c: astore 5
      // 4e: invokestatic a/ia.N ()La/ia;
      // 51: invokeinterface a/ia.M ()La/jp; 1
      // 56: aload 5
      // 58: invokedynamic run (La/vx;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, a/Ur.lambda$onPacket$0 (La/vx;)V, ()V ]
      // 5d: invokeinterface a/jp.execute (Ljava/lang/Runnable;)V 2
      // 62: return
      // try (14 -> 19): 20 a/Pl
      // try (17 -> 25): 26 a/Pl
   }

   @EventHandler
   public void y(Yr var1) {
      xe.M();
      x9.Q();
   }

   @EventHandler
   public void h(Yl var1) {
      xe.M();
      x9.Q();
   }

   @EventHandler
   public void j(YQ param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Ur.a J
      // 03: ldc2_w 104438794206730
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 37030880920971
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 7914383801021430264
      // 14: lload 2
      // 15: invokedynamic $ (JJ)[La/AY; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: invokevirtual a/Ur.k ()Z
      // 20: ifne 2e
      // 23: return
      // 24: ldc2_w 7914359180572709730
      // 27: lload 2
      // 28: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aload 1
      // 2f: invokevirtual a/YQ.A ()La/SI;
      // 32: astore 8
      // 34: aload 8
      // 36: aload 6
      // 38: ifnull 5d
      // 3b: instanceof a/CEs
      // 3e: ifeq 6f
      // 41: goto 4e
      // 44: ldc2_w 7914359180572709730
      // 47: lload 2
      // 48: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: aload 8
      // 50: goto 5d
      // 53: ldc2_w 7914359180572709730
      // 56: lload 2
      // 57: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: checkcast a/CEs
      // 60: astore 7
      // 62: aload 7
      // 64: getstatic a/an.L La/mx;
      // 67: invokeinterface a/mx.B ()La/z1; 1
      // 6c: if_acmpne 7a
      // 6f: return
      // 70: ldc2_w 7914359180572709730
      // 73: lload 2
      // 74: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: aload 0
      // 7b: aload 7
      // 7d: lload 4
      // 7f: bipush 2
      // 80: anewarray 273
      // 83: dup_x2
      // 84: dup_x2
      // 85: pop
      // 86: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 89: bipush 1
      // 8a: swap
      // 8b: aastore
      // 8c: dup_x1
      // 8d: swap
      // 8e: bipush 0
      // 8f: swap
      // 90: aastore
      // 91: invokevirtual a/Ur.r ([Ljava/lang/Object;)Z
      // 94: ifeq a8
      // 97: aload 1
      // 98: invokevirtual a/YQ.n ()V
      // 9b: goto a8
      // 9e: ldc2_w 7914359180572709730
      // a1: lload 2
      // a2: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: return
      // try (14 -> 18): 18 a/Pl
      // try (25 -> 30): 31 a/Pl
      // try (28 -> 36): 37 a/Pl
      // try (43 -> 48): 48 a/Pl
      // try (52 -> 73): 74 a/Pl
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.W) {
            return oD.r;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return null;
   }

   @Override
   public void x(cC var1, J var2, Dw var3) {
      long var4 = a ^ 110189187197498L;
      long var6 = var4 ^ 130899932341031L;
      long var8 = var4 ^ 40441169832668L;
      AY[] var10 = b<"$">(-5051436890547671608L, var4);

      try {
         if (!this.k()) {
            return;
         }
      } catch (Throwable var27) {
         throw b<"$">(var27, -5051550635996641454L, var4);
      }

      xe.a();
      _F var11 = var3.k();
      float var12 = var11.i();
      ea var13 = ea.W(var11);

      try {
         Iterator var14 = var2.X().iterator();

         label115:
         while (true) {
            Iterator var10000 = var14;

            do {
               if (!var10000.hasNext()) {
                  break label115;
               }

               var10000 = var14;
            } while (var10 == null);

            O3 var15 = (O3)var14.next();

            try {
               if (var10 == null) {
                  return;
               }

               if (!this.b.f(var15)) {
                  continue;
               }
            } catch (Throwable var22) {
               throw b<"$">(var22, -5051550635996641454L, var4);
            }

            SI var17 = var15.S();

            label108: {
               try {
                  var29 = var17;
                  if (var10 == null) {
                     break label108;
                  }

                  if (!(var17 instanceof CEs)) {
                     continue;
                  }
               } catch (Throwable var25) {
                  throw b<"$">(var25, -5051550635996641454L, var4);
               }

               var29 = var17;
            }

            CEs var16 = (CEs)var29;

            try {
               if (x9.K(var16) && var10 != null) {
                  continue;
               }
            } catch (Throwable var24) {
               throw b<"$">(var24, -5051550635996641454L, var4);
            }

            Object[] var10005 = new Object[]{null, var16, var12};
            var10005[0] = var8;
            Ra var28 = this.X(var10005);

            try {
               if (var28 == null && var10 != null) {
                  continue;
               }
            } catch (Throwable var23) {
               throw b<"$">(var23, -5051550635996641454L, var4);
            }

            db var30 = _P.x();
            boolean var10001 = var15.d();
            Object[] var10004 = new Object[]{null, var6};
            var10004[0] = var10001;
            List var18 = var30.n(F(var10004));
            fC.u(var11, var28, var16, var18, false);
            if (var10 == null) {
               break;
            }
         }
      } catch (Throwable var26) {
         try {
            if (var10 == null || var13 == null) {
               throw var26;
            }
         } catch (Throwable var20) {
            throw b<"$">(var20, -5051550635996641454L, var4);
         }

         try {
            var13.close();
         } catch (Throwable var19) {
            var26.addSuppressed(var19);
         }

         throw var26;
      }

      ea var31;
      label76: {
         try {
            var31 = var13;
            if (var10 == null) {
               break label76;
            }

            if (var13 == null) {
               return;
            }
         } catch (Throwable var21) {
            throw b<"$">(var21, -5051550635996641454L, var4);
         }

         var31 = var13;
      }

      var31.close();
   }

   private @Nullable Ra X(Object[] var1) {
      CEs var2 = (CEs)var1[1];
      float var3 = (Float)var1[2];
      long var4 = (Long)var1[0];
      var4 = a ^ var4;
      long var6 = var4 ^ 37282352958024L;
      AY[] var10000 = b<"$">(-9158105086088964918L, var4);
      Ra var9 = ia.N().i().K(var2, var3);
      AY[] var8 = var10000;

      try {
         if (var8 == null) {
            return var9;
         }

         if (var9 != null) {
            return var9;
         }
      } catch (Pl var10) {
         throw b<"$">(var10, -9158309060210606512L, var4);
      }

      Object[] var10005 = new Object[]{null, null, var3};
      var10005[1] = var6;
      var10005[0] = var2;
      return this.g(var10005);
   }

   private @Nullable Ra g(Object[] param1) {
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
      // 004: checkcast a/CEs
      // 007: astore 3
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 4
      // 013: pop
      // 014: getstatic a/Ur.a J
      // 017: lload 4
      // 019: lxor
      // 01a: lstore 4
      // 01c: ldc2_w -2778239629119042212
      // 01f: lload 4
      // 021: invokedynamic $ (JJ)[La/AY; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 3
      // 027: aload 3
      // 028: aload 1
      // 029: bipush 2
      // 02a: aaload
      // 02b: checkcast java/lang/Float
      // 02e: invokevirtual java/lang/Float.floatValue ()F
      // 031: invokeinterface a/CEs.h (F)La/mz; 2
      // 036: invokestatic a/E.u (La/SI;La/mz;)La/W5;
      // 039: astore 7
      // 03b: astore 6
      // 03d: invokestatic a/ia.N ()La/ia;
      // 040: invokeinterface a/ia.R ()La/nf; 1
      // 045: astore 8
      // 047: aload 0
      // 048: getfield a/Ur.I La/QI;
      // 04b: invokevirtual a/QI.W ()V
      // 04e: bipush 0
      // 04f: istore 9
      // 051: iload 9
      // 053: sipush 29835
      // 056: ldc2_w 5950391868175502727
      // 059: lload 4
      // 05b: lxor
      // 05c: invokedynamic f (IJ)I bsm=a/Ur.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: if_icmpge 100
      // 064: aload 8
      // 066: new a/mz
      // 069: dup
      // 06a: iload 9
      // 06c: bipush 1
      // 06d: iand
      // 06e: ifne 084
      // 071: aload 7
      // 073: getfield a/W5.Z D
      // 076: goto 089
      // 079: ldc2_w -2778355543793866810
      // 07c: lload 4
      // 07e: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: aload 7
      // 086: getfield a/W5.U D
      // 089: iload 9
      // 08b: bipush 2
      // 08c: iand
      // 08d: ifne 098
      // 090: aload 7
      // 092: getfield a/W5.p D
      // 095: goto 09d
      // 098: aload 7
      // 09a: getfield a/W5.I D
      // 09d: iload 9
      // 09f: bipush 4
      // 0a0: iand
      // 0a1: ifne 0ac
      // 0a4: aload 7
      // 0a6: getfield a/W5.c D
      // 0a9: goto 0b1
      // 0ac: aload 7
      // 0ae: getfield a/W5.D D
      // 0b1: invokespecial a/mz.<init> (DDD)V
      // 0b4: invokeinterface a/nf.f (La/mz;)La/eX; 2
      // 0b9: astore 10
      // 0bb: aload 6
      // 0bd: lload 4
      // 0bf: lconst_1
      // 0c0: lcmp
      // 0c1: ifle 0fd
      // 0c4: ifnull 0fb
      // 0c7: aload 10
      // 0c9: ifnonnull 0e7
      // 0cc: goto 0da
      // 0cf: ldc2_w -2778355543793866810
      // 0d2: lload 4
      // 0d4: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aconst_null
      // 0db: areturn
      // 0dc: ldc2_w -2778355543793866810
      // 0df: lload 4
      // 0e1: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: aload 0
      // 0e8: getfield a/Ur.I La/QI;
      // 0eb: aload 10
      // 0ed: getfield a/eX.R F
      // 0f0: aload 10
      // 0f2: getfield a/eX.b F
      // 0f5: invokevirtual a/QI.Z (FF)V
      // 0f8: iinc 9 1
      // 0fb: aload 6
      // 0fd: ifnonnull 051
      // 100: lconst_1
      // 101: lload 4
      // 103: lcmp
      // 104: ifge 064
      // 107: aload 0
      // 108: getfield a/Ur.I La/QI;
      // 10b: invokevirtual a/QI.z ()La/Ra;
      // 10e: areturn
      // try (46 -> 56): 56 a/Pl
      // try (83 -> 91): 92 a/Pl
      // try (89 -> 98): 98 a/Pl
   }

   private boolean r(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic a/Ur.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w 43667922100546
      // 017: lxor
      // 018: lstore 5
      // 01a: pop2
      // 01b: ldc2_w 8899359514471559085
      // 01e: lload 2
      // 01f: invokedynamic $ (JJ)[La/AY; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: invokestatic a/_P.l ()La/Gr;
      // 027: aload 1
      // 028: bipush 0
      // 029: aaload
      // 02a: checkcast a/CEs
      // 02d: invokevirtual a/Gr.V (La/CEs;)Z
      // 030: istore 8
      // 032: invokestatic a/_P.x ()La/db;
      // 035: iload 8
      // 037: lload 5
      // 039: bipush 2
      // 03a: anewarray 273
      // 03d: dup_x2
      // 03e: dup_x2
      // 03f: pop
      // 040: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 043: bipush 1
      // 044: swap
      // 045: aastore
      // 046: dup_x1
      // 047: swap
      // 048: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 04b: bipush 0
      // 04c: swap
      // 04d: aastore
      // 04e: invokestatic a/Ur.F ([Ljava/lang/Object;)La/nx;
      // 051: invokevirtual a/db.n (La/nx;)Ljava/util/List;
      // 054: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 059: astore 9
      // 05b: astore 7
      // 05d: aload 9
      // 05f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 064: ifeq 18b
      // 067: aload 9
      // 069: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 06e: checkcast a/x5
      // 071: astore 10
      // 073: aload 10
      // 075: aload 7
      // 077: ifnull 0a1
      // 07a: instanceof a/xz
      // 07d: aload 7
      // 07f: ifnull 18c
      // 082: goto 08f
      // 085: ldc2_w 8899141241632867639
      // 088: lload 2
      // 089: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: ifeq 186
      // 092: goto 09f
      // 095: ldc2_w 8899141241632867639
      // 098: lload 2
      // 099: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: aload 10
      // 0a1: checkcast a/xz
      // 0a4: astore 11
      // 0a6: aload 11
      // 0a8: invokevirtual a/xz.d ()Z
      // 0ab: dup
      // 0ac: istore 12
      // 0ae: aload 7
      // 0b0: ifnull 0fd
      // 0b3: ifeq 0e0
      // 0b6: goto 0c3
      // 0b9: ldc2_w 8899141241632867639
      // 0bc: lload 2
      // 0bd: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: iload 12
      // 0c5: sipush 18775
      // 0c8: ldc2_w 2260081403817743009
      // 0cb: lload 2
      // 0cc: lxor
      // 0cd: invokedynamic f (IJ)I bsm=a/Ur.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: lload 2
      // 0d3: lconst_1
      // 0d4: lcmp
      // 0d5: ifle 0ef
      // 0d8: ixor
      // 0d9: istore 13
      // 0db: aload 7
      // 0dd: ifnonnull 18d
      // 0e0: iload 12
      // 0e2: sipush 29128
      // 0e5: ldc2_w 8393284014994090542
      // 0e8: lload 2
      // 0e9: lxor
      // 0ea: invokedynamic f (IJ)I bsm=a/Ur.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ixor
      // 0f0: goto 0fd
      // 0f3: ldc2_w 8899141241632867639
      // 0f6: lload 2
      // 0f7: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: istore 13
      // 0ff: aload 7
      // 101: ifnonnull 18d
      // 104: aload 11
      // 106: invokevirtual a/xz.w ()Z
      // 109: dup
      // 10a: aload 7
      // 10c: ifnull 168
      // 10f: lconst_0
      // 110: lload 2
      // 111: lcmp
      // 112: ifge 19f
      // 115: goto 122
      // 118: ldc2_w 8899141241632867639
      // 11b: lload 2
      // 11c: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: istore 12
      // 124: lload 2
      // 125: ldc2_w -6016198839063895533
      // 128: lcmp
      // 129: iflt 14e
      // 12c: ifeq 14c
      // 12f: iload 12
      // 131: lload 2
      // 132: lconst_0
      // 133: lcmp
      // 134: ifle 1a0
      // 137: sipush 25940
      // 13a: ldc2_w 1030501041487249085
      // 13d: lload 2
      // 13e: lxor
      // 13f: invokedynamic f (IJ)I bsm=a/Ur.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ixor
      // 145: istore 13
      // 147: aload 7
      // 149: ifnonnull 18d
      // 14c: iload 12
      // 14e: sipush 21179
      // 151: ldc2_w 5592848554692036958
      // 154: lload 2
      // 155: lxor
      // 156: invokedynamic f (IJ)I bsm=a/Ur.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: goto 168
      // 15e: ldc2_w 8899141241632867639
      // 161: lload 2
      // 162: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: athrow
      // 168: ixor
      // 169: lconst_0
      // 16a: lload 2
      // 16b: lcmp
      // 16c: ifge 1a0
      // 16f: istore 13
      // 171: aload 7
      // 173: ifnonnull 18d
      // 176: bipush 1
      // 177: goto 185
      // 17a: ldc2_w 8899141241632867639
      // 17d: lload 2
      // 17e: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/Ur.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: athrow
      // 184: bipush 0
      // 185: ireturn
      // 186: aload 7
      // 188: ifnonnull 05d
      // 18b: bipush 0
      // 18c: ireturn
      // 18d: iload 13
      // 18f: iload 12
      // 191: ixor
      // 192: sipush 25940
      // 195: ldc2_w 1030501041487249085
      // 198: lload 2
      // 199: lxor
      // 19a: invokedynamic f (IJ)I bsm=a/Ur.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: ixor
      // 1a0: tableswitch 32 0 3 -42 -28 -28 -156
      // 1c0: aconst_null
      // 1c1: athrow
      // try (58 -> 64): 65 a/Pl
      // try (61 -> 70): 71 a/Pl
      // try (82 -> 85): 86 a/Pl
      // try (102 -> 111): 112 a/Pl
      // try (117 -> 124): 129 a/Pl
      // try (151 -> 159): 160 a/Pl
      // try (170 -> 174): 174 a/Pl
   }

   private static nx F(Object[] var0) {
      long var1 = (Long)var0[1];
      boolean var3 = (Boolean)var0[0];
      var1 = a ^ var1;

      try {
         if (var3) {
            return nx.W;
         }
      } catch (Pl var4) {
         throw b<"$">(var4, -8566843040564529237L, var1);
      }

      return nx.j;
   }

   static {
      a();
      long var0 = a ^ 91575164736555L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[25];
      int var5 = 0;
      String var6 = "%£\u008d'@jÿ«V¥ã§.jðÚ5ÍèH\u0005\u008eg\u008c@öWûbm\u0015\u0010>Ì\u001a¸¤ô\u001d\u0093\u0088àÒ¿3Ãæ\u0095I\u0097°4G;ì\u008b3\u001aä\u00adü\\DÍ\u0087Áj\"î\u0016)¨[k¥GãÌS¯N××&·i<1m\u0000\u008cÁ¾µXãz;mõîºÐ\u0012¢6>gÜd\u0093+f\u008fý\u0011\u0018Ì>å\u000b]\u0004z$o;\u0006Ð\u0015]è¹#y©Í\u00901\u0081\u0087z\u0082Ã\u0083Ñ9c\u0016ò2S\u000e «\u0091)ùý\u001b_#îjc{òÙ%\u0018>º¡\u000bM±\u001dÄ ×F!Ðf";
      int var7 = "%£\u008d'@jÿ«V¥ã§.jðÚ5ÍèH\u0005\u008eg\u008c@öWûbm\u0015\u0010>Ì\u001a¸¤ô\u001d\u0093\u0088àÒ¿3Ãæ\u0095I\u0097°4G;ì\u008b3\u001aä\u00adü\\DÍ\u0087Áj\"î\u0016)¨[k¥GãÌS¯N××&·i<1m\u0000\u008cÁ¾µXãz;mõîºÐ\u0012¢6>gÜd\u0093+f\u008fý\u0011\u0018Ì>å\u000b]\u0004z$o;\u0006Ð\u0015]è¹#y©Í\u00901\u0081\u0087z\u0082Ã\u0083Ñ9c\u0016ò2S\u000e «\u0091)ùý\u001b_#îjc{òÙ%\u0018>º¡\u000bM±\u001dÄ ×F!Ðf"
         .length();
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
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "ÀDÅS*¬\u0090¬h\b©üv·\u0017\u00ad";
                  var7 = "ÀDÅS*¬\u0090¬h\b©üv·\u0017\u00ad".length();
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

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24676;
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
         throw new RuntimeException("a/Ur", var15);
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
         throw new RuntimeException("a/Ur" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 42;
         case 1 -> 20;
         case 2 -> 25;
         case 3 -> 53;
         case 4 -> 32;
         case 5 -> 11;
         case 6 -> 52;
         case 7 -> 59;
         case 8 -> 41;
         case 9 -> 62;
         case 10 -> 46;
         case 11 -> 38;
         case 12 -> 49;
         case 13 -> 39;
         case 14 -> 63;
         case 15 -> 12;
         case 16 -> 56;
         case 17 -> 5;
         case 18 -> 28;
         case 19 -> 30;
         case 20 -> 14;
         case 21 -> 15;
         case 22 -> 29;
         case 23 -> 50;
         case 24 -> 18;
         case 25 -> 36;
         case 26 -> 34;
         case 27 -> 54;
         case 28 -> 22;
         case 29 -> 40;
         case 30 -> 17;
         case 31 -> 0;
         case 32 -> 7;
         case 33 -> 1;
         case 34 -> 58;
         case 35 -> 57;
         case 36 -> 44;
         case 37 -> 9;
         case 38 -> 51;
         case 39 -> 35;
         case 40 -> 19;
         case 41 -> 2;
         case 42 -> 23;
         case 43 -> 8;
         case 44 -> 48;
         case 45 -> 16;
         case 46 -> 43;
         case 47 -> 61;
         case 48 -> 37;
         case 49 -> 3;
         case 50 -> 27;
         case 51 -> 13;
         case 52 -> 31;
         case 53 -> 24;
         case 54 -> 6;
         case 55 -> 60;
         case 56 -> 45;
         case 57 -> 4;
         case 58 -> 10;
         case 59 -> 33;
         case 60 -> 47;
         case 61 -> 21;
         case 62 -> 55;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "\u0018C{n";
      g[1] = "sj[1\u001d\u001d\u0013";
      g[2] = "\u0015F\n\u0012";
      g[3] = "Y\u000e\u0019\b,nR\u0001\bGVjA\u0000\u0018\b`nV";
      g[4] = "%j,z\u000fx.e=5nv%n9o";
      g[5] = "\u001eTi\u00194'AL?KQs'\f-UagI[2T5\u001a\u001dN$\u0014,tJQ%@Q";
      g[6] = "Pa `7;\bq3\u0003F\u0001\f0#~ddEa#9\r";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, Ur.class.getClassLoader());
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
            var12 = b(342717455443003L, 0L);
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
            var23 = b(342717455443003L, 0L);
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
            var23 = b(342717455443003L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 196 && var8 != 'U' && var8 != 220 && var8 != 212) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == '$') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 196) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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
         throw new RuntimeException("a/Ur" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
