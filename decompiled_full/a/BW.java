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

public enum BW {
   private static final double f = 1.0;
   private static final od i;
   private static final int Y;
   private static final double V = 0.3;
   private static final double K = 2.0;
   private static final double U = 1.0E-6;
   private static final double Z = 0.02;
   private static final long a = odd.mu(MethodHandles.lookup().lookupClass());
   private static final String c;
   private static final long[] d;
   private static final ConcurrentMap e;
   private static final Map g;
   private static final Object[] h = new Object[13];
   private static final String[] j = new String[13];

   public static void v(List<mz> var0, pD var1) {
      E(var0, var1, true);
   }

   public static void E(List<mz> var0, pD var1, boolean var2) {
      E(var0, var1, var2, 1.0);
   }

   public static void E(List<mz> var0, pD var1, boolean var2, double var3) {
      C0D var5 = Rc.I();
      o(var5, var0, var1, var2, var3, od.T);
      Rc.e(var5);
   }

   public static void o(C0D param0, List<mz> param1, pD param2, boolean param3, double param4, od param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/BW.a J
      // 03: ldc2_w 97381960355554
      // 06: lxor
      // 07: lstore 7
      // 09: lload 7
      // 0b: dup2
      // 0c: ldc2_w 48385256538444
      // 0f: lxor
      // 10: lstore 9
      // 12: pop2
      // 13: ldc2_w 5749902646339836313
      // 16: lload 7
      // 18: invokedynamic ï (JJ)[La/AY; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: astore 11
      // 1f: aload 1
      // 20: invokeinterface java/util/List.size ()I 1
      // 25: aload 11
      // 27: ifnull 50
      // 2a: bipush 2
      // 2b: if_icmpge 48
      // 2e: goto 3c
      // 31: ldc2_w 5749886367690885415
      // 34: lload 7
      // 36: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: return
      // 3d: ldc2_w 5749886367690885415
      // 40: lload 7
      // 42: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 1
      // 49: invokeinterface java/util/List.size ()I 1
      // 4e: bipush 1
      // 4f: isub
      // 50: istore 12
      // 52: aload 0
      // 53: getstatic a/a2.L La/CPq;
      // 56: aload 2
      // 57: getstatic a/KO.Z La/KO;
      // 5a: invokeinterface a/pD.h (La/KO;)La/pD; 2
      // 5f: invokestatic a/a2.r (La/pD;)La/Ey;
      // 62: bipush 0
      // 63: invokevirtual a/Ey.g (Z)La/Ey;
      // 66: iload 3
      // 67: lload 9
      // 69: bipush 2
      // 6a: anewarray 146
      // 6d: dup_x2
      // 6e: dup_x2
      // 6f: pop
      // 70: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 73: bipush 1
      // 74: swap
      // 75: aastore
      // 76: dup_x1
      // 77: swap
      // 78: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 7b: bipush 0
      // 7c: swap
      // 7d: aastore
      // 7e: invokestatic a/BW.j ([Ljava/lang/Object;)La/i3;
      // 81: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 84: astore 13
      // 86: bipush 0
      // 87: istore 14
      // 89: iload 14
      // 8b: iload 12
      // 8d: if_icmpge fe
      // 90: aload 1
      // 91: iload 14
      // 93: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 98: checkcast a/mz
      // 9b: aload 1
      // 9c: iload 14
      // 9e: bipush 1
      // 9f: iadd
      // a0: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // a5: checkcast a/mz
      // a8: invokestatic a/a2.A (La/mz;La/mz;)La/Cut;
      // ab: astore 15
      // ad: aload 15
      // af: ifnonnull c5
      // b2: aload 11
      // b4: ifnonnull f6
      // b7: goto c5
      // ba: ldc2_w 5749886367690885415
      // bd: lload 7
      // bf: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: athrow
      // c5: aload 13
      // c7: aload 15
      // c9: aload 6
      // cb: new a/CFo
      // ce: dup
      // cf: dload 4
      // d1: iload 14
      // d3: i2d
      // d4: iload 12
      // d6: i2d
      // d7: ddiv
      // d8: iload 14
      // da: bipush 1
      // db: iadd
      // dc: i2d
      // dd: iload 12
      // df: i2d
      // e0: ddiv
      // e1: dconst_0
      // e2: invokespecial a/CFo.<init> (DDDD)V
      // e5: invokevirtual a/bT.f (La/Cut;La/od;La/CFo;)V
      // e8: goto f6
      // eb: ldc2_w 5749886367690885415
      // ee: lload 7
      // f0: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f5: athrow
      // f6: iinc 14 1
      // f9: aload 11
      // fb: ifnonnull 89
      // fe: return
      // try (14 -> 20): 21 a/Pl
      // try (18 -> 26): 26 a/Pl
      // try (80 -> 84): 85 a/Pl
      // try (82 -> 110): 111 a/Pl
   }

   public static void g(C0D param0, List<mz> param1, pD param2, boolean param3, double param4, od param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/BW.a J
      // 003: ldc2_w 109571623433698
      // 006: lxor
      // 007: lstore 7
      // 009: lload 7
      // 00b: dup2
      // 00c: ldc2_w 115655464698365
      // 00f: lxor
      // 010: lstore 9
      // 012: dup2
      // 013: ldc2_w 39743369769461
      // 016: lxor
      // 017: lstore 11
      // 019: pop2
      // 01a: ldc2_w -807275970330582375
      // 01d: lload 7
      // 01f: invokedynamic ï (JJ)[La/AY; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 13
      // 026: aload 1
      // 027: invokeinterface java/util/List.size ()I 1
      // 02c: bipush 2
      // 02d: if_icmpge 03c
      // 030: return
      // 031: ldc2_w -807402063779253721
      // 034: lload 7
      // 036: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: invokestatic a/ia.N ()La/ia;
      // 03f: invokeinterface a/ia.R ()La/nf; 1
      // 044: invokeinterface a/nf.S ()La/s1; 1
      // 049: astore 14
      // 04b: lload 9
      // 04d: aload 0
      // 04e: aload 2
      // 04f: iload 3
      // 050: bipush 4
      // 051: anewarray 146
      // 054: dup_x1
      // 055: swap
      // 056: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 059: bipush 3
      // 05a: swap
      // 05b: aastore
      // 05c: dup_x1
      // 05d: swap
      // 05e: bipush 2
      // 05f: swap
      // 060: aastore
      // 061: dup_x1
      // 062: swap
      // 063: bipush 1
      // 064: swap
      // 065: aastore
      // 066: dup_x2
      // 067: dup_x2
      // 068: pop
      // 069: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06c: bipush 0
      // 06d: swap
      // 06e: aastore
      // 06f: invokestatic a/BW.y ([Ljava/lang/Object;)La/bT;
      // 072: astore 15
      // 074: bipush 1
      // 075: istore 16
      // 077: iload 16
      // 079: aload 1
      // 07a: invokeinterface java/util/List.size ()I 1
      // 07f: if_icmpge 158
      // 082: aload 1
      // 083: iload 16
      // 085: bipush 1
      // 086: isub
      // 087: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 08c: checkcast a/mz
      // 08f: astore 17
      // 091: aload 1
      // 092: iload 16
      // 094: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 099: checkcast a/mz
      // 09c: astore 18
      // 09e: aload 17
      // 0a0: aload 18
      // 0a2: dload 4
      // 0a4: bipush 3
      // 0a5: anewarray 146
      // 0a8: dup_x2
      // 0a9: dup_x2
      // 0aa: pop
      // 0ab: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ae: bipush 2
      // 0af: swap
      // 0b0: aastore
      // 0b1: dup_x1
      // 0b2: swap
      // 0b3: bipush 1
      // 0b4: swap
      // 0b5: aastore
      // 0b6: dup_x1
      // 0b7: swap
      // 0b8: bipush 0
      // 0b9: swap
      // 0ba: aastore
      // 0bb: invokestatic a/BW.M ([Ljava/lang/Object;)D
      // 0be: dstore 19
      // 0c0: dload 19
      // 0c2: ldc2_w 1.0E-6
      // 0c5: dcmpg
      // 0c6: ifgt 0dc
      // 0c9: aload 13
      // 0cb: ifnonnull 150
      // 0ce: goto 0dc
      // 0d1: ldc2_w -807402063779253721
      // 0d4: lload 7
      // 0d6: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 15
      // 0de: aload 14
      // 0e0: dload 19
      // 0e2: bipush 2
      // 0e3: anewarray 146
      // 0e6: dup_x2
      // 0e7: dup_x2
      // 0e8: pop
      // 0e9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ec: bipush 1
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: bipush 0
      // 0f2: swap
      // 0f3: aastore
      // 0f4: invokestatic a/BW.R ([Ljava/lang/Object;)La/CP9;
      // 0f7: lload 11
      // 0f9: dup2_x1
      // 0fa: pop2
      // 0fb: aload 17
      // 0fd: aload 18
      // 0ff: sipush 12825
      // 102: ldc2_w 6542015551505437255
      // 105: lload 7
      // 107: lxor
      // 108: invokedynamic f (IJ)I bsm=a/BW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: aload 6
      // 10f: bipush 7
      // 111: anewarray 146
      // 114: dup_x1
      // 115: swap
      // 116: bipush 6
      // 118: swap
      // 119: aastore
      // 11a: dup_x1
      // 11b: swap
      // 11c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11f: bipush 5
      // 120: swap
      // 121: aastore
      // 122: dup_x1
      // 123: swap
      // 124: bipush 4
      // 125: swap
      // 126: aastore
      // 127: dup_x1
      // 128: swap
      // 129: bipush 3
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x1
      // 12d: swap
      // 12e: bipush 2
      // 12f: swap
      // 130: aastore
      // 131: dup_x2
      // 132: dup_x2
      // 133: pop
      // 134: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 137: bipush 1
      // 138: swap
      // 139: aastore
      // 13a: dup_x1
      // 13b: swap
      // 13c: bipush 0
      // 13d: swap
      // 13e: aastore
      // 13f: invokestatic a/BW.T ([Ljava/lang/Object;)V
      // 142: goto 150
      // 145: ldc2_w -807402063779253721
      // 148: lload 7
      // 14a: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: iinc 16 1
      // 153: aload 13
      // 155: ifnonnull 077
      // 158: return
      // try (18 -> 23): 23 a/Pl
      // try (104 -> 110): 111 a/Pl
      // try (108 -> 185): 186 a/Pl
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void y(C0D var0, List<mz> var1, pD var2, boolean var3, double var4, od var6) {
      long var7 = a ^ 74868253302098L;
      long var9 = var7 ^ 86312148691277L;
      long var11 = var7 ^ 3939684211013L;
      AY[] var13 = b<"ï">(6664163581202336297L, var7);
      int var10002 = var1.size();
      int var10001 = 2;
      int var20;
      int var10000 = var20 = var10002;

      label87: {
         int var21;
         label93: {
            label85: {
               label94: {
                  try {
                     if (var13 == null) {
                        break label85;
                     }

                     if (var10000 >= var10001) {
                        break label94;
                     }
                  } catch (Pl var28) {
                     throw b<"ï">(var28, 6664113218095454871L, var7);
                  }

                  var21 = var20 ^ a<"f">(32537, 1974212500244297721L ^ var7);

                  try {
                     if (var13 != null) {
                        break label93;
                     }
                  } catch (Pl var27) {
                     throw b<"ï">(var27, 6664113218095454871L, var7);
                  }
               }

               try {
                  var10000 = var20;
                  var10001 = a<"f">(16908, 4197970967496444648L ^ var7);
               } catch (Pl var24) {
                  throw b<"ï">(var24, 6664113218095454871L, var7);
               }
            }

            var21 = var10000 ^ var10001;

            try {
               if (var13 == null) {
                  break label87;
               }
            } catch (Pl var25) {
               throw b<"ï">(var25, 6664113218095454871L, var7);
            }
         }

         label73:
         while (true) {
            switch (var21 ^ var20 ^ a<"f">(7344, 1178005668073673809L ^ var7)) {
               case 0:
                  return;
               case 1:
                  double var30;
                  var10000 = (var30 = var4 - 1.0E-6) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
                  if (var13 != null) {
                     var20 = var10000;
                     if (var10000 <= 0) {
                        var21 = var20 ^ a<"f">(7344, 1178005668073673809L ^ var7);

                        try {
                           if (var13 != null) {
                              break;
                           }
                        } catch (Pl var26) {
                           throw b<"ï">(var26, 6664113218095454871L, var7);
                        }
                     }

                     try {
                        var10000 = var20 ^ a<"f">(16524, 2090446638350092398L ^ var7);
                     } catch (Pl var23) {
                        throw b<"ï">(var23, 6664113218095454871L, var7);
                     }
                  }

                  var21 = var10000;
                  if (var13 == null) {
                     return;
                  }
                  break;
               case 2:
                  break label73;
               case 3:
                  CP9 var14 = R(new Object[]{ia.N().R().S(), var4});
                  Object[] var10005 = new Object[]{null, var0, var2, var3};
                  var10005[0] = var9;
                  bT var15 = y(var10005);
                  int var16 = 1;

                  while (var16 < var1.size()) {
                     mz var17 = (mz)var1.get(var16 - 1);
                     mz var18 = (mz)var1.get(var16);
                     int var19 = (int)Math.ceil(var17.F(var18) / (var4 * 0.3));
                     Object[] var10009 = new Object[]{null, null, var14, var17, var18, var19, var6};
                     var10009[1] = var11;
                     var10009[0] = var15;
                     T(var10009);
                     var16++;
                     if (var13 == null) {
                        break;
                     }
                  }

                  return;
               default:
                  throw null;
            }
         }
      }

      try {
         ;
      } catch (Pl var22) {
         throw b<"ï">(var22, 6664113218095454871L, var7);
      }
   }

   private static bT y(Object[] var0) {
      boolean var3 = (Boolean)var0[3];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      long var6 = var1 ^ 37895751727770L;
      Ey var8 = a2.T(Fh.h(c), (pD)var0[2]).g(false);
      C0D var10000 = (C0D)var0[1];
      CPq var10001 = a2.C;
      Object[] var10006 = new Object[]{null, var6};
      var10006[0] = var3;
      return var10000.x(var10001, var8, j(var10006));
   }

   private static double M(Object[] var0) {
      double var3 = (Double)var0[2];
      mz var1 = (mz)var0[0];
      return var1.F((mz)var0[1]) / 3.0 * var3;
   }

   private static boolean Y(Object[] var0) {
      mz var3 = (mz)var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      AY[] var4 = b<"ï">(5621324477840693328L, var1);

      try {
         double var7;
         int var10000 = (var7 = var3.F(an.L.B().M()) - 2.0) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
         if (var4 == null) {
            return (boolean)var10000;
         }

         if (var10000 > 0) {
            return true;
         }
      } catch (Pl var5) {
         throw b<"ï">(var5, 5621202643794692334L, var1);
      }

      return false;
   }

   private static CP9 R(Object[] var0) {
      double var2 = (Double)var0[1];
      return a2.r((s1)var0[0], -var2 / 2.0, -var2 / 2.0, 0.0, var2, var2);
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
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 6
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast a/mz
      // 012: astore 4
      // 014: dup
      // 015: bipush 4
      // 016: aaload
      // 017: checkcast a/mz
      // 01a: astore 1
      // 01b: dup
      // 01c: bipush 5
      // 01d: aaload
      // 01e: checkcast java/lang/Integer
      // 021: invokevirtual java/lang/Integer.intValue ()I
      // 024: istore 3
      // 025: pop
      // 026: getstatic a/BW.a J
      // 029: lload 6
      // 02b: lxor
      // 02c: lstore 6
      // 02e: lload 6
      // 030: dup2
      // 031: ldc2_w 46424791468860
      // 034: lxor
      // 035: lstore 9
      // 037: pop2
      // 038: ldc2_w -4317401054335430073
      // 03b: lload 6
      // 03d: invokedynamic ï (JJ)[La/AY; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: astore 11
      // 044: iload 3
      // 045: bipush 1
      // 046: swap
      // 047: dup_x1
      // 048: istore 15
      // 04a: aload 11
      // 04c: ifnull 09d
      // 04f: if_icmplt 07f
      // 052: goto 060
      // 055: ldc2_w -4317280456706292999
      // 058: lload 6
      // 05a: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: athrow
      // 060: iload 15
      // 062: lconst_0
      // 063: lload 6
      // 065: lcmp
      // 066: ifge 081
      // 069: sipush 17441
      // 06c: ldc2_w 4969203296097752232
      // 06f: lload 6
      // 071: lxor
      // 072: invokedynamic f (IJ)I bsm=a/BW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ixor
      // 078: istore 16
      // 07a: aload 11
      // 07c: ifnonnull 19c
      // 07f: iload 15
      // 081: sipush 7775
      // 084: ldc2_w 6225293320131284695
      // 087: lload 6
      // 089: lxor
      // 08a: invokedynamic f (IJ)I bsm=a/BW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: goto 09d
      // 092: ldc2_w -4317280456706292999
      // 095: lload 6
      // 097: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: ixor
      // 09e: istore 16
      // 0a0: aload 11
      // 0a2: lload 6
      // 0a4: lconst_1
      // 0a5: lcmp
      // 0a6: iflt 0c1
      // 0a9: ifnonnull 19c
      // 0ac: lload 9
      // 0ae: aload 1
      // 0af: bipush 2
      // 0b0: anewarray 146
      // 0b3: dup_x1
      // 0b4: swap
      // 0b5: bipush 1
      // 0b6: swap
      // 0b7: aastore
      // 0b8: dup_x2
      // 0b9: dup_x2
      // 0ba: pop
      // 0bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0be: bipush 0
      // 0bf: swap
      // 0c0: aastore
      // 0c1: invokestatic a/BW.Y ([Ljava/lang/Object;)Z
      // 0c4: aload 11
      // 0c6: ifnull 12b
      // 0c9: lconst_1
      // 0ca: lload 6
      // 0cc: lcmp
      // 0cd: ifge 1b0
      // 0d0: goto 0de
      // 0d3: ldc2_w -4317280456706292999
      // 0d6: lload 6
      // 0d8: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: dup
      // 0df: ldc2_w 4397443824188167204
      // 0e2: lload 6
      // 0e4: lcmp
      // 0e5: iflt 11c
      // 0e8: istore 15
      // 0ea: ifne 10c
      // 0ed: iload 15
      // 0ef: sipush 12061
      // 0f2: ldc2_w 1253264365440286620
      // 0f5: lload 6
      // 0f7: lload 6
      // 0f9: lconst_1
      // 0fa: lcmp
      // 0fb: iflt 1a9
      // 0fe: lxor
      // 0ff: invokedynamic f (IJ)I bsm=a/BW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ixor
      // 105: istore 16
      // 107: aload 11
      // 109: ifnonnull 19c
      // 10c: iload 15
      // 10e: sipush 1662
      // 111: ldc2_w 3398249146008770293
      // 114: lload 6
      // 116: lxor
      // 117: invokedynamic f (IJ)I bsm=a/BW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: ixor
      // 11d: goto 12b
      // 120: ldc2_w -4317280456706292999
      // 123: lload 6
      // 125: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: istore 16
      // 12d: aload 11
      // 12f: ifnonnull 19c
      // 132: return
      // 133: bipush 0
      // 134: istore 12
      // 136: iload 12
      // 138: iload 3
      // 139: if_icmpge 19b
      // 13c: iload 12
      // 13e: i2d
      // 13f: iload 3
      // 140: i2d
      // 141: ddiv
      // 142: dstore 13
      // 144: aload 11
      // 146: aload 0
      // 147: bipush 2
      // 148: aaload
      // 149: checkcast a/CP9
      // 14c: aload 0
      // 14d: bipush 0
      // 14e: aaload
      // 14f: checkcast a/bT
      // 152: aload 4
      // 154: getfield a/mz.l D
      // 157: aload 1
      // 158: getfield a/mz.l D
      // 15b: aload 4
      // 15d: getfield a/mz.l D
      // 160: dsub
      // 161: dload 13
      // 163: dmul
      // 164: dadd
      // 165: aload 4
      // 167: getfield a/mz.W D
      // 16a: aload 1
      // 16b: getfield a/mz.W D
      // 16e: aload 4
      // 170: getfield a/mz.W D
      // 173: dsub
      // 174: dload 13
      // 176: dmul
      // 177: dadd
      // 178: aload 4
      // 17a: getfield a/mz.T D
      // 17d: aload 1
      // 17e: getfield a/mz.T D
      // 181: aload 4
      // 183: getfield a/mz.T D
      // 186: dsub
      // 187: dload 13
      // 189: dmul
      // 18a: dadd
      // 18b: aload 0
      // 18c: bipush 6
      // 18e: aaload
      // 18f: checkcast a/od
      // 192: invokevirtual a/CP9.a (La/bT;DDDLa/od;)V
      // 195: iinc 12 1
      // 198: ifnonnull 136
      // 19b: return
      // 19c: iload 16
      // 19e: iload 15
      // 1a0: ixor
      // 1a1: sipush 1662
      // 1a4: ldc2_w 3398249146008770293
      // 1a7: lload 6
      // 1a9: lxor
      // 1aa: invokedynamic f (IJ)I bsm=a/BW.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ixor
      // 1b0: tableswitch 32 0 3 -125 -126 -260 -126
      // 1d0: aconst_null
      // 1d1: athrow
      // try (43 -> 46): 47 a/Pl
      // try (63 -> 71): 72 a/Pl
      // try (78 -> 103): 108 a/Pl
      // try (131 -> 140): 141 a/Pl
   }

   public static void v(C0D var0, mz var1, pD var2, double var3, boolean var5, od var6) {
      long var7 = a ^ 101174766207386L;
      long var9 = var7 ^ 44618353790516L;
      s1 var12 = s1.Y(cI.n, cI.p);
      Cut var13 = a2.B(var1, var12, -var3 / 2.0, -var3 / 2.0, 0.0, var3, var3);
      b<"ï">(-4561084933991459103L, var7);
      Ey var14 = a2.T(Fh.h(c), var2).g(false);
      CPq var10002 = a2.C;
      Object[] var10007 = new Object[]{null, var9};
      var10007[0] = var5;
      var0.x(var10002, var14, j(var10007)).r(var13, var6);

      try {
         if (b<"ï">(-4561534755935125063L, var7)) {
            b<"ï">(new AY[5], -4561189074876431132L, var7);
         }
      } catch (Pl var15) {
         throw b<"ï">(var15, -4561099983906666913L, var7);
      }
   }

   public static void S(wX var0, pD var1, pD var2, boolean var3) {
      T(List.of(new W5(var0)), var1, var2, var3);
   }

   public static void Y(W5 var0, pD var1, pD var2, boolean var3) {
      T(List.of(var0), var1, var2, var3);
   }

   public static void T(List<W5> var0, pD var1, pD var2, boolean var3) {
      Y(var0, var1, var2, var3, true);
   }

   public static void Y(List<W5> param0, pD param1, pD param2, boolean param3, boolean param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/BW.a J
      // 003: ldc2_w 120711037446938
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w 27870741210292
      // 00f: lxor
      // 010: lstore 7
      // 012: pop2
      // 013: ldc2_w 3041043169950858337
      // 016: lload 5
      // 018: invokedynamic ï (JJ)[La/AY; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: astore 9
      // 01f: aload 0
      // 020: invokeinterface java/util/List.isEmpty ()Z 1
      // 025: ifeq 034
      // 028: return
      // 029: ldc2_w 3040922020519210207
      // 02c: lload 5
      // 02e: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: athrow
      // 034: invokestatic a/Rc.I ()La/C0D;
      // 037: astore 10
      // 039: aload 10
      // 03b: getstatic a/a2.s La/CPq;
      // 03e: aload 1
      // 03f: bipush 0
      // 040: invokestatic a/a2.O (La/pD;Z)La/Ey;
      // 043: iload 4
      // 045: lload 7
      // 047: bipush 2
      // 048: anewarray 146
      // 04b: dup_x2
      // 04c: dup_x2
      // 04d: pop
      // 04e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 051: bipush 1
      // 052: swap
      // 053: aastore
      // 054: dup_x1
      // 055: swap
      // 056: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 059: bipush 0
      // 05a: swap
      // 05b: aastore
      // 05c: invokestatic a/BW.j ([Ljava/lang/Object;)La/i3;
      // 05f: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 062: astore 11
      // 064: iload 3
      // 065: ifeq 09f
      // 068: aload 10
      // 06a: getstatic a/a2.j La/CPq;
      // 06d: aload 2
      // 06e: bipush 0
      // 06f: invokestatic a/a2.O (La/pD;Z)La/Ey;
      // 072: iload 4
      // 074: lload 7
      // 076: bipush 2
      // 077: anewarray 146
      // 07a: dup_x2
      // 07b: dup_x2
      // 07c: pop
      // 07d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 080: bipush 1
      // 081: swap
      // 082: aastore
      // 083: dup_x1
      // 084: swap
      // 085: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 088: bipush 0
      // 089: swap
      // 08a: aastore
      // 08b: invokestatic a/BW.j ([Ljava/lang/Object;)La/i3;
      // 08e: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 091: goto 0a0
      // 094: ldc2_w 3040922020519210207
      // 097: lload 5
      // 099: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: aconst_null
      // 0a0: astore 12
      // 0a2: aload 0
      // 0a3: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0a8: astore 13
      // 0aa: aload 13
      // 0ac: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0b1: ifeq 10b
      // 0b4: aload 13
      // 0b6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0bb: checkcast a/W5
      // 0be: astore 14
      // 0c0: aload 9
      // 0c2: ifnull 110
      // 0c5: aload 14
      // 0c7: invokestatic a/a2.e (La/W5;)La/Cut;
      // 0ca: astore 15
      // 0cc: aload 11
      // 0ce: aload 15
      // 0d0: aload 9
      // 0d2: ifnull 100
      // 0d5: getstatic a/od.T La/od;
      // 0d8: invokevirtual a/bT.r (La/Cut;La/od;)V
      // 0db: aload 12
      // 0dd: ifnull 106
      // 0e0: goto 0ee
      // 0e3: ldc2_w 3040922020519210207
      // 0e6: lload 5
      // 0e8: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 12
      // 0f0: aload 15
      // 0f2: goto 100
      // 0f5: ldc2_w 3040922020519210207
      // 0f8: lload 5
      // 0fa: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: getstatic a/BW.i La/od;
      // 103: invokevirtual a/bT.r (La/Cut;La/od;)V
      // 106: aload 9
      // 108: ifnonnull 0aa
      // 10b: aload 10
      // 10d: invokestatic a/Rc.e (La/C0D;)V
      // 110: return
      // try (14 -> 18): 18 a/Pl
      // try (49 -> 76): 76 a/Pl
      // try (97 -> 105): 106 a/Pl
      // try (101 -> 112): 113 a/Pl
   }

   public static void O(C0D var0, List<cY> var1, long var2, pD var4, boolean var5) {
      long var6 = a ^ 114129181277443L;
      long var8 = var6 ^ 16745871987747L;
      AY[] var10 = b<"ï">(4335557568878570104L, var6);

      try {
         if (var1.isEmpty()) {
            return;
         }
      } catch (Pl var31) {
         throw b<"ï">(var31, 4335432015395093190L, var6);
      }

      bT var11 = var0.x(a2.j, Ey.r(var4, JW.s).y(true).g(false), i3.Z);

      bT var10000;
      label49: {
         try {
            if (var5) {
               var10000 = var0.x(a2.L, a2.r(var4).g(false), i3.Z);
               break label49;
            }
         } catch (Pl var30) {
            throw b<"ï">(var30, 4335432015395093190L, var6);
         }

         var10000 = null;
      }

      bT var12 = var10000;
      CFo var13 = new CFo(1.5, 0.0, 1.0, 0.0);

      for (cY var15 : var1) {
         long var16 = var2 - var15.s0();

         try {
            if (var16 <= 0L && var10 != null) {
               continue;
            }
         } catch (Pl var29) {
            throw b<"ï">(var29, 4335432015395093190L, var6);
         }

         double var18 = Lx.F.G(Math.min(1.0, var16 / 5.0E8));
         double var20 = 8.0 * var18;
         double var22 = (var15.Rc() << 4) + 8.0 - var20;
         double var24 = (var15.Re() << 4) + 8.0 - var20;
         double var26 = var15.hT();
         var11.r(a2.e(new W5(var22, var26, var24, var22 + 2.0 * var20, var26 + 0.02, var24 + 2.0 * var20)), od.T.k((0.05 + 0.09 * var15.kE()) * var18));
         if (var12 != null) {
            od var28 = od.T.k((0.45 + 0.55 * var15.kE()) * var18);
            double var10004 = 2.0 * var20;
            Object[] var10009 = new Object[]{null, null, null, null, null, var26, var28, var13};
            var10009[4] = var10004;
            var10009[3] = var24;
            var10009[2] = var22;
            var10009[1] = var8;
            var10009[0] = var12;
            h(var10009);
         }

         if (var10 == null) {
            break;
         }
      }
   }

   public static void x(C0D param0, zY param1, float param2, pD param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/BW.a J
      // 003: ldc2_w 26123297004516
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 139863384404676
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 130248146895492
      // 016: lxor
      // 017: lstore 8
      // 019: pop2
      // 01a: ldc2_w 6543042710890810527
      // 01d: lload 4
      // 01f: invokedynamic ï (JJ)[La/AY; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 13
      // 026: fload 2
      // 027: fconst_0
      // 028: fcmpl
      // 029: ifgt 038
      // 02c: return
      // 02d: ldc2_w 6543163443713842209
      // 030: lload 4
      // 032: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: athrow
      // 038: aload 0
      // 039: getstatic a/a2.L La/CPq;
      // 03c: aload 3
      // 03d: invokestatic a/a2.r (La/pD;)La/Ey;
      // 040: bipush 0
      // 041: invokevirtual a/Ey.g (Z)La/Ey;
      // 044: getstatic a/i3.Z La/i3;
      // 047: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 04a: astore 14
      // 04c: new a/CFo
      // 04f: dup
      // 050: ldc2_w 1.5
      // 053: dconst_0
      // 054: dconst_1
      // 055: dconst_0
      // 056: invokespecial a/CFo.<init> (DDDD)V
      // 059: astore 15
      // 05b: getstatic a/od.T La/od;
      // 05e: ldc2_w 0.6
      // 061: fload 2
      // 062: fconst_1
      // 063: invokestatic java/lang/Math.min (FF)F
      // 066: f2d
      // 067: dmul
      // 068: invokevirtual a/od.k (D)La/od;
      // 06b: astore 16
      // 06d: aload 1
      // 06e: invokevirtual a/zY.g_ ()I
      // 071: bipush 4
      // 072: ishl
      // 073: i2d
      // 074: dstore 17
      // 076: aload 1
      // 077: invokevirtual a/zY.g2 ()I
      // 07a: bipush 4
      // 07b: ishl
      // 07c: i2d
      // 07d: dstore 19
      // 07f: aload 1
      // 080: invokevirtual a/zY.xC ()D
      // 083: dstore 21
      // 085: dload 21
      // 087: aload 1
      // 088: invokevirtual a/zY.xG ()D
      // 08b: dload 21
      // 08d: dsub
      // 08e: fload 2
      // 08f: f2d
      // 090: dmul
      // 091: dadd
      // 092: dstore 23
      // 094: dload 21
      // 096: aload 1
      // 097: invokevirtual a/zY.xt ()D
      // 09a: dload 21
      // 09c: dsub
      // 09d: fload 2
      // 09e: f2d
      // 09f: dmul
      // 0a0: dadd
      // 0a1: dstore 25
      // 0a3: aload 14
      // 0a5: lload 6
      // 0a7: dload 17
      // 0a9: dload 19
      // 0ab: ldc2_w 16.0
      // 0ae: dload 23
      // 0b0: aload 16
      // 0b2: aload 15
      // 0b4: bipush 8
      // 0b6: anewarray 146
      // 0b9: dup_x1
      // 0ba: swap
      // 0bb: bipush 7
      // 0bd: swap
      // 0be: aastore
      // 0bf: dup_x1
      // 0c0: swap
      // 0c1: bipush 6
      // 0c3: swap
      // 0c4: aastore
      // 0c5: dup_x2
      // 0c6: dup_x2
      // 0c7: pop
      // 0c8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0cb: bipush 5
      // 0cc: swap
      // 0cd: aastore
      // 0ce: dup_x2
      // 0cf: dup_x2
      // 0d0: pop
      // 0d1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d4: bipush 4
      // 0d5: swap
      // 0d6: aastore
      // 0d7: dup_x2
      // 0d8: dup_x2
      // 0d9: pop
      // 0da: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0dd: bipush 3
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x2
      // 0e1: dup_x2
      // 0e2: pop
      // 0e3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e6: bipush 2
      // 0e7: swap
      // 0e8: aastore
      // 0e9: dup_x2
      // 0ea: dup_x2
      // 0eb: pop
      // 0ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ef: bipush 1
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: bipush 0
      // 0f5: swap
      // 0f6: aastore
      // 0f7: invokestatic a/BW.h ([Ljava/lang/Object;)V
      // 0fa: aload 14
      // 0fc: lload 6
      // 0fe: dload 17
      // 100: dload 19
      // 102: ldc2_w 16.0
      // 105: dload 25
      // 107: aload 16
      // 109: aload 15
      // 10b: bipush 8
      // 10d: anewarray 146
      // 110: dup_x1
      // 111: swap
      // 112: bipush 7
      // 114: swap
      // 115: aastore
      // 116: dup_x1
      // 117: swap
      // 118: bipush 6
      // 11a: swap
      // 11b: aastore
      // 11c: dup_x2
      // 11d: dup_x2
      // 11e: pop
      // 11f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 122: bipush 5
      // 123: swap
      // 124: aastore
      // 125: dup_x2
      // 126: dup_x2
      // 127: pop
      // 128: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 12b: bipush 4
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x2
      // 12f: dup_x2
      // 130: pop
      // 131: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 134: bipush 3
      // 135: swap
      // 136: aastore
      // 137: dup_x2
      // 138: dup_x2
      // 139: pop
      // 13a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13d: bipush 2
      // 13e: swap
      // 13f: aastore
      // 140: dup_x2
      // 141: dup_x2
      // 142: pop
      // 143: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 146: bipush 1
      // 147: swap
      // 148: aastore
      // 149: dup_x1
      // 14a: swap
      // 14b: bipush 0
      // 14c: swap
      // 14d: aastore
      // 14e: invokestatic a/BW.h ([Ljava/lang/Object;)V
      // 151: bipush 0
      // 152: istore 27
      // 154: iload 27
      // 156: bipush 4
      // 157: if_icmpge 21b
      // 15a: dload 17
      // 15c: iload 27
      // 15e: aload 13
      // 160: ifnull 185
      // 163: bipush 1
      // 164: if_icmpeq 189
      // 167: goto 175
      // 16a: ldc2_w 6543163443713842209
      // 16d: lload 4
      // 16f: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: iload 27
      // 177: goto 185
      // 17a: ldc2_w 6543163443713842209
      // 17d: lload 4
      // 17f: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: bipush 2
      // 186: if_icmpne 19a
      // 189: ldc2_w 16.0
      // 18c: goto 19b
      // 18f: ldc2_w 6543163443713842209
      // 192: lload 4
      // 194: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: athrow
      // 19a: dconst_0
      // 19b: dadd
      // 19c: dstore 28
      // 19e: dload 19
      // 1a0: iload 27
      // 1a2: bipush 2
      // 1a3: if_icmplt 1b7
      // 1a6: ldc2_w 16.0
      // 1a9: goto 1b8
      // 1ac: ldc2_w 6543163443713842209
      // 1af: lload 4
      // 1b1: invokedynamic ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/BW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: athrow
      // 1b7: dconst_0
      // 1b8: dadd
      // 1b9: dstore 30
      // 1bb: aload 13
      // 1bd: aload 14
      // 1bf: new a/mz
      // 1c2: dup
      // 1c3: dload 28
      // 1c5: dload 23
      // 1c7: dload 30
      // 1c9: invokespecial a/mz.<init> (DDD)V
      // 1cc: new a/mz
      // 1cf: dup
      // 1d0: dload 28
      // 1d2: dload 25
      // 1d4: dload 30
      // 1d6: invokespecial a/mz.<init> (DDD)V
      // 1d9: aload 16
      // 1db: aload 15
      // 1dd: astore 10
      // 1df: astore 11
      // 1e1: astore 12
      // 1e3: lload 8
      // 1e5: aload 12
      // 1e7: aload 11
      // 1e9: aload 10
      // 1eb: bipush 6
      // 1ed: anewarray 146
      // 1f0: dup_x1
      // 1f1: swap
      // 1f2: bipush 5
      // 1f3: swap
      // 1f4: aastore
      // 1f5: dup_x1
      // 1f6: swap
      // 1f7: bipush 4
      // 1f8: swap
      // 1f9: aastore
      // 1fa: dup_x1
      // 1fb: swap
      // 1fc: bipush 3
      // 1fd: swap
      // 1fe: aastore
      // 1ff: dup_x2
      // 200: dup_x2
      // 201: pop
      // 202: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 205: bipush 2
      // 206: swap
      // 207: aastore
      // 208: dup_x1
      // 209: swap
      // 20a: bipush 1
      // 20b: swap
      // 20c: aastore
      // 20d: dup_x1
      // 20e: swap
      // 20f: bipush 0
      // 210: swap
      // 211: aastore
      // 212: invokestatic a/BW.F ([Ljava/lang/Object;)V
      // 215: iinc 27 1
      // 218: ifnonnull 154
      // 21b: return
      // try (18 -> 23): 23 a/Pl
      // try (215 -> 221): 222 a/Pl
      // try (219 -> 227): 228 a/Pl
      // try (232 -> 236): 236 a/Pl
      // try (243 -> 249): 249 a/Pl
   }

   private static void h(Object[] var0) {
      long var1 = (Long)var0[1];
      bT var13 = (bT)var0[0];
      double var7 = (Double)var0[4];
      double var5 = (Double)var0[3];
      double var9 = (Double)var0[5];
      double var3 = (Double)var0[2];
      CFo var12 = (CFo)var0[7];
      od var11 = (od)var0[6];
      var1 = a ^ var1;
      long var14 = var1 ^ 93670610874731L;
      mz var16 = new mz(var3, var9, var5);
      mz var17 = new mz(var3 + var7, var9, var5);
      mz var18 = new mz(var3 + var7, var9, var5 + var7);
      mz var19 = new mz(var3, var9, var5 + var7);
      F(new Object[]{var13, var16, var14, var17, var11, var12});
      F(new Object[]{var13, var17, var14, var18, var11, var12});
      F(new Object[]{var13, var18, var14, var19, var11, var12});
      F(new Object[]{var13, var19, var14, var16, var11, var12});
   }

   private static void F(Object[] var0) {
      long var2 = (Long)var0[2];
      var2 = a ^ var2;
      Cut var8 = a2.A((mz)var0[1], (mz)var0[3]);

      try {
         if (var8 != null) {
            ((bT)var0[0]).f(var8, (od)var0[4], (CFo)var0[5]);
         }
      } catch (Pl var9) {
         throw b<"ï">(var9, -2782425803612872818L, var2);
      }
   }

   public static mz b(float var0) {
      long var1 = a ^ 35737679307707L;
      AY[] var3 = b<"ï">(-2120428037137517376L, var1);

      label22: {
         ia var10000;
         label21: {
            try {
               var10000 = ia.N();
               if (var3 == null) {
                  break label21;
               }

               if (!var10000.L().e().e()) {
                  break label22;
               }
            } catch (Pl var5) {
               throw b<"ï">(var5, -2120409004175121282L, var1);
            }

            var10000 = ia.N();
         }

         nf var6 = var10000.R();
         return var6.E().u(var6.I().W(75.0));
      }

      mz var4 = an.L.Q().h(var0);
      return var4.x(0.0, an.L.Q().e(an.L.Q().b()), 0.0);
   }

   public static void R(C0D var0, mz var1, List<mz> var2, pD var3, double var4) {
      long var6 = a ^ 113922302974543L;
      AY[] var8 = b<"ï">(6586231824763784500L, var6);

      try {
         if (var2.isEmpty()) {
            return;
         }
      } catch (Pl var15) {
         throw b<"ï">(var15, 6586105586865315210L, var6);
      }

      bT var9 = var0.x(a2.L, a2.r(var3), i3.Z);
      CFo var10 = new CFo(var4, 0.0, 1.0, 0.0);

      for (mz var12 : var2) {
         Cut var13 = a2.A(var1, var12);

         try {
            if (var13 != null) {
               var9.f(var13, od.T, var10);
            }
         } catch (Pl var14) {
            throw b<"ï">(var14, 6586105586865315210L, var6);
         }

         if (var8 == null) {
            break;
         }
      }
   }

   private static i3 j(Object[] var0) {
      long var2 = (Long)var0[1];
      boolean var1 = (Boolean)var0[0];
      var2 = a ^ var2;

      try {
         if (var1) {
            return i3.Z;
         }
      } catch (Pl var4) {
         throw b<"ï">(var4, -3482193600589657792L, var2);
      }

      return i3.o;
   }

   static {
      a();
      long var11 = a ^ 62102501460819L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("\u0084|t%´\u008f£x".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      c = var22;
      g = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[10];
      int var3 = 0;
      String var4 = "wñ·\nöÆ½¬\u008f$ÆÑ`«\u009b¡sÍxn(ë\u001a'ìË¢\u0013#®õ-Ðh©\u0006w\u0081£\u0088¸¬sLu\u00011¿t%Ù²\u0013=y=äÔ\u008aF¯-ù\"";
      int var5 = "wñ·\nöÆ½¬\u008f$ÆÑ`«\u009b¡sÍxn(ë\u001a'ìË¢\u0013#®õ-Ðh©\u0006w\u0081£\u0088¸¬sLu\u00011¿t%Ù²\u0013=y=äÔ\u008aF¯-ù\"".length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     d = var6;
                     e = new ConcurrentHashMap();
                     Y = a<"f">(14334, var11 ^ 4882768993679026460L);
                     i = od.T.k(0.5);
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "p.rÛà\u0007mP^CÈÑdTg-";
                  var5 = "p.rÛà\u0007mP^CÈÑdTg-".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21663;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = e.get(var14);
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
      long var5 = d[var3];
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
         throw new RuntimeException("a/BW", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = e.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/BW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      }

      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 52;
         case 1 -> 26;
         case 2 -> 23;
         case 3 -> 12;
         case 4 -> 13;
         case 5 -> 4;
         case 6 -> 15;
         case 7 -> 32;
         case 8 -> 38;
         case 9 -> 2;
         case 10 -> 33;
         case 11 -> 3;
         case 12 -> 27;
         case 13 -> 35;
         case 14 -> 14;
         case 15 -> 44;
         case 16 -> 0;
         case 17 -> 63;
         case 18 -> 20;
         case 19 -> 56;
         case 20 -> 49;
         case 21 -> 8;
         case 22 -> 11;
         case 23 -> 6;
         case 24 -> 25;
         case 25 -> 53;
         case 26 -> 29;
         case 27 -> 30;
         case 28 -> 22;
         case 29 -> 21;
         case 30 -> 36;
         case 31 -> 51;
         case 32 -> 59;
         case 33 -> 28;
         case 34 -> 54;
         case 35 -> 16;
         case 36 -> 10;
         case 37 -> 61;
         case 38 -> 60;
         case 39 -> 18;
         case 40 -> 5;
         case 41 -> 62;
         case 42 -> 24;
         case 43 -> 43;
         case 44 -> 37;
         case 45 -> 31;
         case 46 -> 48;
         case 47 -> 50;
         case 48 -> 58;
         case 49 -> 45;
         case 50 -> 47;
         case 51 -> 1;
         case 52 -> 17;
         case 53 -> 39;
         case 54 -> 55;
         case 55 -> 7;
         case 56 -> 19;
         case 57 -> 40;
         case 58 -> 34;
         case 59 -> 57;
         case 60 -> 9;
         case 61 -> 41;
         case 62 -> 42;
         default -> 46;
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

      j[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      h[0] = "A&\u000eO";
      h[1] = "Dl\u0005\u0006";
      h[2] = "AXJ\u001e";
      h[3] = "\u0003\u000f-P\u0011Mc";
      h[4] = "\u0002\rE\u0017";
      h[5] = boolean.class;
      j[5] = "java/lang/Boolean";
      h[6] = "\u0013@\u0001{\u0018qs";
      h[7] = void.class;
      j[7] = "java/lang/Void";
      h[8] = "Q\u0017\u001di0QZ\u0018\f&Q_Q\u0013\b|";
      h[9] = "\u0012=$\u000e=\u0010P&8^[P+p.\u0000\"MD*(Ud(\u0016.h\u0002'ZJ5j\u0004[";
      h[10] = "bts:Y{/ztH\u000fGk.zr^&(~y,f~8#'p\u0007=h yH";
      h[11] = "G>\b4\u0011\u0013\u0005%\u0014dwL~s\u0002:\u000eN\u0011)\u0004oH+";
      h[12] = "7JD\u0015\bf0^_Nwm\f\u001fV\u001a\u0011kg\u0015\u0010\u0018\u0005\r";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4], false, BW.class.getClassLoader());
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

      String var6 = j[var4];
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
            var12 = b(574567039359700L, 0L);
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

      String var6 = j[var4];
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
            var23 = b(574567039359700L, 0L);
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
            var23 = b(574567039359700L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'k' && var8 != 'W' && var8 != 211 && var8 != 'i') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 239) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)h[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("a/BW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
