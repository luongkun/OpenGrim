package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class TV {
   private static final Pattern W;
   private static final Pattern y;
   private static volatile long t;
   public static final iq[] j;
   public static final iq[] z;
   private static final long a = odd.Yl(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final ConcurrentMap f;
   private static final Map g;
   private static final long[] h;
   private static final ConcurrentMap i;
   private static final Map k;
   private static final Object[] l = new Object[7];
   private static final String[] m = new String[7];

   public static List<g7> J(oH var0) {
      return new ArrayList<>(var0.H());
   }

   public static List<wX> p(wX var0) {
      long var1 = a ^ 89737252198159L;
      String var10000 = d<"â">(-3597180073524397820L, var1);
      ArrayList var4 = new ArrayList();
      int var5 = var0.W() - 2;
      String var3 = var10000;

      while (var5 <= var0.W() + 2) {
         int var6 = var0.O() - 1;

         while (true) {
            if (var6 <= var0.O() + 4) {
               if (var3 != null) {
                  break;
               }

               int var7 = var0.S() - 2;

               label40: {
                  while (var7 <= var0.S() + 2) {
                     try {
                        var4.add(new wX(var5, var6, var7));
                        if (var3 != null) {
                           break label40;
                        }

                        var7++;
                        if (var3 != null) {
                           break;
                        }
                     } catch (NumberFormatException var8) {
                        throw d<"â">(var8, -3597028760317390986L, var1);
                     }
                  }

                  var6++;
               }

               if (var3 == null) {
                  continue;
               }
            }

            var5++;
            break;
         }

         if (var3 != null) {
            break;
         }
      }

      return var4;
   }

   public static mz d(wX param0, i9 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/TV.a J
      // 03: ldc2_w 25540142668779
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 43394854851073
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 211802701046822368
      // 14: lload 2
      // 15: invokedynamic â (JJ)Ljava/lang/String; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 1
      // 1d: getstatic a/C6.G1 La/RQ;
      // 20: aload 6
      // 22: ifnonnull 69
      // 25: invokeinterface a/i9.M (La/R7;)Z 2
      // 2a: ifeq 53
      // 2d: goto 3a
      // 30: ldc2_w 211827243394057106
      // 33: lload 2
      // 34: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 1
      // 3b: getstatic a/C6.G1 La/RQ;
      // 3e: invokeinterface a/i9.I (La/R7;)Ljava/lang/Comparable; 2
      // 43: checkcast a/gw
      // 46: goto 8e
      // 49: ldc2_w 211827243394057106
      // 4c: lload 2
      // 4d: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 1
      // 54: aload 6
      // 56: ifnonnull 7f
      // 59: getstatic a/C6.Gh La/RQ;
      // 5c: goto 69
      // 5f: ldc2_w 211827243394057106
      // 62: lload 2
      // 63: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: invokeinterface a/i9.M (La/R7;)Z 2
      // 6e: ifeq 8d
      // 71: aload 1
      // 72: goto 7f
      // 75: ldc2_w 211827243394057106
      // 78: lload 2
      // 79: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: getstatic a/C6.Gh La/RQ;
      // 82: invokeinterface a/i9.I (La/R7;)Ljava/lang/Comparable; 2
      // 87: checkcast a/gw
      // 8a: goto 8e
      // 8d: aconst_null
      // 8e: astore 7
      // 90: aload 0
      // 91: invokestatic a/mz.x (La/wq;)La/mz;
      // 94: dconst_0
      // 95: lload 4
      // 97: aload 7
      // 99: bipush 2
      // 9a: anewarray 4
      // 9d: dup_x1
      // 9e: swap
      // 9f: bipush 1
      // a0: swap
      // a1: aastore
      // a2: dup_x2
      // a3: dup_x2
      // a4: pop
      // a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a8: bipush 0
      // a9: swap
      // aa: aastore
      // ab: invokestatic a/TV.O ([Ljava/lang/Object;)D
      // ae: dconst_0
      // af: invokevirtual a/mz.x (DDD)La/mz;
      // b2: areturn
      // try (14 -> 20): 21 java/lang/NumberFormatException
      // try (18 -> 30): 30 java/lang/NumberFormatException
      // try (34 -> 38): 39 java/lang/NumberFormatException
      // try (43 -> 46): 47 java/lang/NumberFormatException
   }

   static double O(Object[] var0) {
      long var2 = (Long)var0[0];
      gw var1 = (gw)var0[1];
      var2 = a ^ var2;
      String var4 = d<"â">(714750603896766203L, var2);

      gw var10000;
      label27: {
         try {
            var10000 = var1;
            if (var4 != null) {
               break label27;
            }

            if (var1 == null) {
               return 0.0625;
            }
         } catch (NumberFormatException var6) {
            throw d<"â">(var6, 714870907174045833L, var2);
         }

         var10000 = var1;
      }

      try {
         if (var10000.O()) {
            return 0.5625;
         }
      } catch (NumberFormatException var5) {
         throw d<"â">(var5, 714870907174045833L, var2);
      }

      return 0.0625;
   }

   public static boolean Z(W5 param0, wX param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: new a/W5
      // 04: dup
      // 05: aload 1
      // 06: invokespecial a/W5.<init> (La/wX;)V
      // 09: invokevirtual a/W5.r (La/W5;)Z
      // 0c: ifeq 37
      // 0f: getstatic a/an.L La/mx;
      // 12: invokeinterface a/mx.j ()La/CE2; 1
      // 17: aload 1
      // 18: invokeinterface a/CE2.R (La/wX;)La/i9; 2
      // 1d: invokeinterface a/i9.O ()La/CNM; 1
      // 22: getstatic a/iY.O0 La/CNM;
      // 25: if_acmpne 37
      // 28: goto 2f
      // 2b: invokestatic a/TV.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 2e: athrow
      // 2f: bipush 1
      // 30: goto 38
      // 33: invokestatic a/TV.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // try (0 -> 14): 15 java/lang/NumberFormatException
      // try (7 -> 19): 19 java/lang/NumberFormatException
   }

   public static List<oH> J() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/TV.a J
      // 003: ldc2_w 117921749957464
      // 006: lxor
      // 007: lstore 0
      // 008: ldc2_w -2142863042768480941
      // 00b: lload 0
      // 00c: invokedynamic â (JJ)Ljava/lang/String; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: getstatic a/an.L La/mx;
      // 014: invokeinterface a/mx.j ()La/CE2; 1
      // 019: astore 3
      // 01a: astore 2
      // 01b: aload 3
      // 01c: ifnull 037
      // 01f: getstatic a/an.L La/mx;
      // 022: invokeinterface a/mx.B ()La/z1; 1
      // 027: ifnonnull 049
      // 02a: goto 037
      // 02d: ldc2_w -2142600973898144991
      // 030: lload 0
      // 031: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: athrow
      // 037: new java/util/ArrayList
      // 03a: dup
      // 03b: invokespecial java/util/ArrayList.<init> ()V
      // 03e: areturn
      // 03f: ldc2_w -2142600973898144991
      // 042: lload 0
      // 043: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: bipush 2
      // 04a: invokestatic a/ia.N ()La/ia;
      // 04d: invokeinterface a/ia.L ()La/QK; 1
      // 052: invokeinterface a/QK.f ()I 1
      // 057: invokestatic java/lang/Math.max (II)I
      // 05a: bipush 3
      // 05b: iadd
      // 05c: istore 4
      // 05e: getstatic a/an.L La/mx;
      // 061: invokeinterface a/mx.B ()La/z1; 1
      // 066: invokeinterface a/z1.b ()La/wX; 1
      // 06b: astore 5
      // 06d: aload 5
      // 06f: invokevirtual a/wX.W ()I
      // 072: bipush 4
      // 073: ishr
      // 074: istore 6
      // 076: aload 5
      // 078: invokevirtual a/wX.S ()I
      // 07b: bipush 4
      // 07c: ishr
      // 07d: istore 7
      // 07f: new java/util/ArrayList
      // 082: dup
      // 083: invokespecial java/util/ArrayList.<init> ()V
      // 086: astore 8
      // 088: iload 6
      // 08a: iload 4
      // 08c: isub
      // 08d: istore 9
      // 08f: iload 9
      // 091: iload 6
      // 093: iload 4
      // 095: iadd
      // 096: if_icmpgt 10a
      // 099: iload 7
      // 09b: iload 4
      // 09d: isub
      // 09e: istore 10
      // 0a0: iload 10
      // 0a2: iload 7
      // 0a4: iload 4
      // 0a6: iadd
      // 0a7: if_icmpgt 103
      // 0aa: aload 2
      // 0ab: ifnonnull 106
      // 0ae: aload 3
      // 0af: aload 2
      // 0b0: ifnonnull 0e7
      // 0b3: goto 0c0
      // 0b6: ldc2_w -2142600973898144991
      // 0b9: lload 0
      // 0ba: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: iload 9
      // 0c2: iload 10
      // 0c4: invokeinterface a/il.q (II)Z 3
      // 0c9: ifeq 0fc
      // 0cc: goto 0d9
      // 0cf: ldc2_w -2142600973898144991
      // 0d2: lload 0
      // 0d3: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 3
      // 0da: goto 0e7
      // 0dd: ldc2_w -2142600973898144991
      // 0e0: lload 0
      // 0e1: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: iload 9
      // 0e9: iload 10
      // 0eb: invokeinterface a/il.m (II)La/oH; 3
      // 0f0: astore 11
      // 0f2: aload 8
      // 0f4: aload 11
      // 0f6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0fb: pop
      // 0fc: iinc 10 1
      // 0ff: aload 2
      // 100: ifnull 0a0
      // 103: iinc 9 1
      // 106: aload 2
      // 107: ifnull 08f
      // 10a: aload 8
      // 10c: areturn
      // try (11 -> 16): 17 java/lang/NumberFormatException
      // try (13 -> 25): 25 java/lang/NumberFormatException
      // try (73 -> 78): 79 java/lang/NumberFormatException
      // try (75 -> 87): 88 java/lang/NumberFormatException
      // try (83 -> 93): 94 java/lang/NumberFormatException
   }

   public static boolean d(CNM var0) {
      return so.N(var0);
   }

   public static boolean o(wX param0, CNq param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/TV.a J
      // 03: ldc2_w 57627485049997
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 979069185977629318
      // 0b: lload 2
      // 0c: invokedynamic â (JJ)Ljava/lang/String; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: getstatic a/an.L La/mx;
      // 16: invokeinterface a/mx.j ()La/CE2; 1
      // 1b: aload 0
      // 1c: invokeinterface a/CE2.O (La/wX;)La/n4; 2
      // 21: aload 1
      // 22: invokeinterface a/n4.u (La/CNq;)Z 2
      // 27: aload 4
      // 29: ifnonnull 3d
      // 2c: ifeq 3e
      // 2f: goto 3c
      // 32: ldc2_w 979159714659552500
      // 35: lload 2
      // 36: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: bipush 1
      // 3d: ireturn
      // 3e: getstatic a/TV.z [La/iq;
      // 41: astore 5
      // 43: aload 5
      // 45: arraylength
      // 46: istore 6
      // 48: bipush 0
      // 49: istore 7
      // 4b: iload 7
      // 4d: iload 6
      // 4f: if_icmpge ad
      // 52: aload 5
      // 54: iload 7
      // 56: aaload
      // 57: astore 8
      // 59: aload 4
      // 5b: ifnonnull a8
      // 5e: getstatic a/an.L La/mx;
      // 61: invokeinterface a/mx.j ()La/CE2; 1
      // 66: aload 0
      // 67: aload 8
      // 69: invokevirtual a/wX.I (La/iq;)La/wX;
      // 6c: invokeinterface a/CE2.O (La/wX;)La/n4; 2
      // 71: aload 1
      // 72: invokeinterface a/n4.u (La/CNq;)Z 2
      // 77: aload 4
      // 79: ifnonnull ae
      // 7c: goto 89
      // 7f: ldc2_w 979159714659552500
      // 82: lload 2
      // 83: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: athrow
      // 89: ifeq a5
      // 8c: goto 99
      // 8f: ldc2_w 979159714659552500
      // 92: lload 2
      // 93: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: athrow
      // 99: bipush 1
      // 9a: ireturn
      // 9b: ldc2_w 979159714659552500
      // 9e: lload 2
      // 9f: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: iinc 7 1
      // a8: aload 4
      // aa: ifnull 4b
      // ad: bipush 0
      // ae: ireturn
      // try (8 -> 17): 18 java/lang/NumberFormatException
      // try (38 -> 50): 51 java/lang/NumberFormatException
      // try (40 -> 56): 57 java/lang/NumberFormatException
      // try (55 -> 63): 63 java/lang/NumberFormatException
   }

   public static void F() {
      ia.N().M().execute(ia.N().R()::b);
   }

   public static String M() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/TV.a J
      // 03: ldc2_w 54653886455585
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 5060462549800087850
      // 0b: lload 0
      // 0c: invokedynamic â (JJ)Ljava/lang/String; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: getstatic a/an.L La/mx;
      // 15: aload 2
      // 16: ifnonnull 41
      // 19: invokeinterface a/mx.j ()La/CE2; 1
      // 1e: ifnonnull 3e
      // 21: goto 2e
      // 24: ldc2_w 5060543287838738264
      // 27: lload 0
      // 28: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: ldc_w ""
      // 31: goto 49
      // 34: ldc2_w 5060543287838738264
      // 37: lload 0
      // 38: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: getstatic a/an.L La/mx;
      // 41: invokeinterface a/mx.j ()La/CE2; 1
      // 46: invokestatic a/TV.R (La/il;)Ljava/lang/String;
      // 49: areturn
      // try (8 -> 13): 14 java/lang/NumberFormatException
      // try (11 -> 20): 20 java/lang/NumberFormatException
   }

   public static String R(il param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/TV.a J
      // 03: ldc2_w 78421124160128
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 259846515261125771
      // 0b: lload 1
      // 0c: invokedynamic â (JJ)Ljava/lang/String; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 38
      // 17: ifnonnull 37
      // 1a: goto 27
      // 1d: ldc2_w 260047321459245817
      // 20: lload 1
      // 21: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: ldc_w ""
      // 2a: goto 40
      // 2d: ldc2_w 260047321459245817
      // 30: lload 1
      // 31: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aload 0
      // 38: invokeinterface a/il.C ()La/D7; 1
      // 3d: invokevirtual a/D7.toString ()Ljava/lang/String;
      // 40: areturn
      // try (8 -> 12): 13 java/lang/NumberFormatException
      // try (11 -> 19): 19 java/lang/NumberFormatException
   }

   public static String p(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/TV.a J
      // 03: ldc2_w 122124901212350
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8765413657860787893
      // 0b: lload 1
      // 0c: invokedynamic â (JJ)Ljava/lang/String; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 66
      // 17: ifnull 4c
      // 1a: goto 27
      // 1d: ldc2_w 8765684831997376711
      // 20: lload 1
      // 21: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: aload 0
      // 28: aload 3
      // 29: ifnonnull 6b
      // 2c: goto 39
      // 2f: ldc2_w 8765684831997376711
      // 32: lload 1
      // 33: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: invokevirtual java/lang/String.isBlank ()Z
      // 3c: ifeq 67
      // 3f: goto 4c
      // 42: ldc2_w 8765684831997376711
      // 45: lload 1
      // 46: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: sipush 4043
      // 4f: ldc2_w 4168252917791774935
      // 52: lload 1
      // 53: lxor
      // 54: invokedynamic t (IJ)Ljava/lang/String; bsm=a/TV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: goto 66
      // 5c: ldc2_w 8765684831997376711
      // 5f: lload 1
      // 60: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: areturn
      // 67: aload 0
      // 68: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 6b: areturn
      // try (8 -> 12): 13 java/lang/NumberFormatException
      // try (11 -> 20): 21 java/lang/NumberFormatException
      // try (17 -> 27): 28 java/lang/NumberFormatException
      // try (25 -> 37): 38 java/lang/NumberFormatException
   }

   public static boolean M(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/TV.a J
      // 03: ldc2_w 130682363418027
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 914257728604814240
      // 0b: lload 1
      // 0c: invokedynamic â (JJ)Ljava/lang/String; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: invokestatic a/TV.M ()Ljava/lang/String;
      // 14: astore 4
      // 16: astore 3
      // 17: aload 4
      // 19: aload 3
      // 1a: ifnonnull 3f
      // 1d: invokevirtual java/lang/String.isBlank ()Z
      // 20: ifne 5e
      // 23: goto 30
      // 26: ldc2_w 914492550674959826
      // 29: lload 1
      // 2a: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 4
      // 32: goto 3f
      // 35: ldc2_w 914492550674959826
      // 38: lload 1
      // 39: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 0
      // 40: invokestatic a/TV.p (Ljava/lang/String;)Ljava/lang/String;
      // 43: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 46: aload 3
      // 47: ifnonnull 5b
      // 4a: ifeq 5e
      // 4d: goto 5a
      // 50: ldc2_w 914492550674959826
      // 53: lload 1
      // 54: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: bipush 1
      // 5b: goto 5f
      // 5e: bipush 0
      // 5f: ireturn
      // try (10 -> 15): 16 java/lang/NumberFormatException
      // try (13 -> 21): 22 java/lang/NumberFormatException
      // try (26 -> 32): 33 java/lang/NumberFormatException
   }

   public static int r() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/TV.a J
      // 03: ldc2_w 47290570819062
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 6696084460947926013
      // 0b: lload 0
      // 0c: invokedynamic â (JJ)Ljava/lang/String; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: getstatic a/an.L La/mx;
      // 15: aload 2
      // 16: ifnonnull 3f
      // 19: invokeinterface a/mx.j ()La/CE2; 1
      // 1e: ifnonnull 3c
      // 21: goto 2e
      // 24: ldc2_w 6696206104521448847
      // 27: lload 0
      // 28: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: bipush 0
      // 2f: goto 49
      // 32: ldc2_w 6696206104521448847
      // 35: lload 0
      // 36: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: athrow
      // 3c: getstatic a/an.L La/mx;
      // 3f: invokeinterface a/mx.j ()La/CE2; 1
      // 44: invokeinterface a/CE2.S ()I 1
      // 49: istore 3
      // 4a: iload 3
      // 4b: aload 2
      // 4c: ifnonnull 60
      // 4f: ifle 63
      // 52: goto 5f
      // 55: ldc2_w 6696206104521448847
      // 58: lload 0
      // 59: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: iload 3
      // 60: goto 70
      // 63: sipush 20363
      // 66: ldc2_w 652847027281501962
      // 69: lload 0
      // 6a: lxor
      // 6b: invokedynamic o (IJ)I bsm=a/TV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: ireturn
      // try (8 -> 13): 14 java/lang/NumberFormatException
      // try (11 -> 20): 20 java/lang/NumberFormatException
      // try (28 -> 32): 33 java/lang/NumberFormatException
   }

   public static boolean B(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/TV.a J
      // 003: ldc2_w 50325216211102
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 2991871817269780117
      // 00b: lload 1
      // 00c: invokedynamic â (JJ)Ljava/lang/String; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: getstatic a/TV.y Ljava/util/regex/Pattern;
      // 015: aload 3
      // 016: ifnonnull 03f
      // 019: aload 0
      // 01a: invokevirtual java/util/regex/Pattern.matcher (Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;
      // 01d: invokevirtual java/util/regex/Matcher.find ()Z
      // 020: ifne 03c
      // 023: goto 030
      // 026: ldc2_w 2991996808231905511
      // 029: lload 1
      // 02a: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: bipush 0
      // 031: ireturn
      // 032: ldc2_w 2991996808231905511
      // 035: lload 1
      // 036: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: getstatic a/TV.W Ljava/util/regex/Pattern;
      // 03f: aload 0
      // 040: invokevirtual java/util/regex/Pattern.matcher (Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;
      // 043: astore 4
      // 045: aload 4
      // 047: aload 3
      // 048: ifnonnull 06c
      // 04b: invokevirtual java/util/regex/Matcher.find ()Z
      // 04e: ifne 06a
      // 051: goto 05e
      // 054: ldc2_w 2991996808231905511
      // 057: lload 1
      // 058: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: bipush 0
      // 05f: ireturn
      // 060: ldc2_w 2991996808231905511
      // 063: lload 1
      // 064: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: aload 4
      // 06c: bipush 1
      // 06d: invokevirtual java/util/regex/Matcher.group (I)Ljava/lang/String;
      // 070: sipush 29579
      // 073: ldc2_w 7545227916283237985
      // 076: lload 1
      // 077: lxor
      // 078: invokedynamic o (IJ)I bsm=a/TV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: sipush 30345
      // 080: ldc2_w 4288925711064585057
      // 083: lload 1
      // 084: lxor
      // 085: invokedynamic o (IJ)I bsm=a/TV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: invokevirtual java/lang/String.replace (CC)Ljava/lang/String;
      // 08d: invokestatic java/lang/Double.parseDouble (Ljava/lang/String;)D
      // 090: dstore 5
      // 092: dload 5
      // 094: aload 3
      // 095: ifnonnull 0b6
      // 098: invokestatic java/lang/Double.isFinite (D)Z
      // 09b: ifne 0ad
      // 09e: goto 0ab
      // 0a1: ldc2_w 2991996808231905511
      // 0a4: lload 1
      // 0a5: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: bipush 0
      // 0ac: ireturn
      // 0ad: dload 5
      // 0af: ldc2_w 1000.0
      // 0b2: dmul
      // 0b3: invokestatic java/lang/Math.ceil (D)D
      // 0b6: d2l
      // 0b7: lstore 7
      // 0b9: invokestatic java/lang/System.currentTimeMillis ()J
      // 0bc: lstore 9
      // 0be: lload 7
      // 0c0: sipush 24561
      // 0c3: ldc2_w 2935700060726488797
      // 0c6: lload 1
      // 0c7: lxor
      // 0c8: invokedynamic i (IJ)J bsm=a/TV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: aload 3
      // 0ce: ifnonnull 103
      // 0d1: lload 9
      // 0d3: lsub
      // 0d4: lcmp
      // 0d5: ifle 0ff
      // 0d8: goto 0e5
      // 0db: ldc2_w 2991996808231905511
      // 0de: lload 1
      // 0df: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: sipush 24561
      // 0e8: ldc2_w 2935700060726488797
      // 0eb: lload 1
      // 0ec: lxor
      // 0ed: invokedynamic i (IJ)J bsm=a/TV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: goto 104
      // 0f5: ldc2_w 2991996808231905511
      // 0f8: lload 1
      // 0f9: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: lload 9
      // 101: lload 7
      // 103: ladd
      // 104: putstatic a/TV.t J
      // 107: bipush 1
      // 108: ireturn
      // 109: astore 5
      // 10b: bipush 0
      // 10c: ireturn
      // try (62 -> 67): 68 java/lang/NumberFormatException
      // try (33 -> 42): 42 java/lang/NumberFormatException
      // try (30 -> 35): 36 java/lang/NumberFormatException
      // try (11 -> 22): 22 java/lang/NumberFormatException
      // try (8 -> 15): 16 java/lang/NumberFormatException
      // try (46 -> 73): 115 java/lang/NumberFormatException
      // try (90 -> 105): 105 java/lang/NumberFormatException
      // try (82 -> 94): 95 java/lang/NumberFormatException
      // try (74 -> 114): 115 java/lang/NumberFormatException
   }

   public static boolean I() {
      long var0 = a ^ 40816770209322L;
      String var2 = d<"â">(5706424987618539553L, var0);

      try {
         long var4;
         int var10000 = (var4 = t - System.currentTimeMillis()) == 0L ? 0 : (var4 < 0L ? -1 : 1);
         if (var2 != null) {
            return (boolean)var10000;
         }

         if (var10000 > 0) {
            return true;
         }
      } catch (NumberFormatException var3) {
         throw d<"â">(var3, 5706550992195522131L, var0);
      }

      return false;
   }

   public static void E() {
      long var0 = a ^ 138707548135260L;
      t = 0;
   }

   public static int f() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/TV.a J
      // 03: ldc2_w 118478842046501
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -5675092346418002386
      // 0b: lload 0
      // 0c: invokedynamic â (JJ)Ljava/lang/String; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: getstatic a/TV.t J
      // 14: invokestatic java/lang/System.currentTimeMillis ()J
      // 17: lsub
      // 18: lstore 3
      // 19: astore 2
      // 1a: lload 3
      // 1b: sipush 25103
      // 1e: ldc2_w 3897986874673286041
      // 21: lload 0
      // 22: lxor
      // 23: invokedynamic i (IJ)J bsm=a/TV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ldiv
      // 29: lload 3
      // 2a: aload 2
      // 2b: ifnonnull 5c
      // 2e: sipush 25103
      // 31: ldc2_w 3897986874673286041
      // 34: lload 0
      // 35: lxor
      // 36: invokedynamic i (IJ)J bsm=a/TV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: lrem
      // 3c: lconst_0
      // 3d: lcmp
      // 3e: ifne 5f
      // 41: goto 4e
      // 44: ldc2_w -5674831048225427364
      // 47: lload 0
      // 48: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: lconst_0
      // 4f: goto 5c
      // 52: ldc2_w -5674831048225427364
      // 55: lload 0
      // 56: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: goto 60
      // 5f: lconst_1
      // 60: ladd
      // 61: lstore 5
      // 63: lload 3
      // 64: aload 2
      // 65: ifnonnull 9a
      // 68: lconst_0
      // 69: lcmp
      // 6a: ifgt 88
      // 6d: goto 7a
      // 70: ldc2_w -5674831048225427364
      // 73: lload 0
      // 74: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: athrow
      // 7a: bipush 0
      // 7b: goto 9b
      // 7e: ldc2_w -5674831048225427364
      // 81: lload 0
      // 82: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/NumberFormatException; bsm=a/TV.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: lload 5
      // 8a: sipush 27657
      // 8d: ldc2_w 703905505349256604
      // 90: lload 0
      // 91: lxor
      // 92: invokedynamic i (IJ)J bsm=a/TV.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: invokestatic java/lang/Math.min (JJ)J
      // 9a: l2i
      // 9b: ireturn
      // try (12 -> 31): 32 java/lang/NumberFormatException
      // try (22 -> 37): 38 java/lang/NumberFormatException
      // try (46 -> 52): 53 java/lang/NumberFormatException
      // try (49 -> 59): 59 java/lang/NumberFormatException
   }

   static {
      long var31 = a ^ 132088934811719L;
      a();
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[3];
      int var27 = 0;
      String var26 = "0MÄX\u0001@Åd§\"b\u0013Zµ\u000fÁ#ë\u00adJLM\u0084é\u0081t³\u00adr\u0000\r\u0097È+\u0093\u0085\u0001.î\u001b\u001b³¸\u0088-\u009d\u0082\u008e\u0080ÌªZø±qä\u001cBÐ\u000fL\u0091m³à\u0080-\u0093\u001f\u008f>Ô?\u0013§\u009bé\u0089\u0081LX¿^wxÍaU?or\u0011\u0097ìÝºÏÈ×2ïRÞj\u008eÚ¿éFRÝÒ=\u0094j§;\fXÀU\u0019\u009euªº\u008f\u0013ðx\u008f.î\u0083Ë\u0085E:\u0000\u001a·Ñu\u0086\u0090¶üô-Ôõ\r\u0092\b¼\u009c¦¶Â¬(\fZløî\u001c\u0018@B¬ýj\u0017z\u008fx¤t\u0013\u0000Z\u0096f\u0090Ûh6l\u000eôl}ª\u0000mØfX\týĈ\u0004ZÎý)6OÊ63@\u0000³G°ÆEÒã\u009dÆ\u001c\u0089m\u0014\u0095ëÒÆ\tQÆîÆA®\u00178õù\u0095\u00ad»|¤\u000f½Ø\u008buÀOjé\u0096°dÁ\u001djÃ\u0086ð9\u009eù\u009a\u0017\u0082BàËZ@\u0015ßº£\u0097é.NÆ7}¬hBQµ\f\u009fjSÚÉ\u0086üÌºÀì¿FúÅü\u0010{»¾IÑ5ý\u0017w\u0080àÖ\u0001bÎ\u008eZ§ k\u0006\u0083*càþ²&¥gl\u009fâ1\f$èó¾®ù`Q\u001a\u0084öI:\u0081 Ã[kª\u008c$® °(4\u0084\u0019JþÅ\u000e\nÿ\u0002#\fHá\u001dY\u0014¢Ù§V¿3àæ)åöÃ³\r\u000b©\u0016-\u0096¢p.9\u0007ïì¥\u00947?\u0081y\u0083ñ\u007f\u0011að_¢\u0092\u0087{!ïÃo\u0002í\u009fP\u0007É2²,¶fé\u001c\u0099Þø_f\u000f\u0011´\u009eòÔF\u001aQ\u008dÌ\u0089\u0086`";
      int var28 = "0MÄX\u0001@Åd§\"b\u0013Zµ\u000fÁ#ë\u00adJLM\u0084é\u0081t³\u00adr\u0000\r\u0097È+\u0093\u0085\u0001.î\u001b\u001b³¸\u0088-\u009d\u0082\u008e\u0080ÌªZø±qä\u001cBÐ\u000fL\u0091m³à\u0080-\u0093\u001f\u008f>Ô?\u0013§\u009bé\u0089\u0081LX¿^wxÍaU?or\u0011\u0097ìÝºÏÈ×2ïRÞj\u008eÚ¿éFRÝÒ=\u0094j§;\fXÀU\u0019\u009euªº\u008f\u0013ðx\u008f.î\u0083Ë\u0085E:\u0000\u001a·Ñu\u0086\u0090¶üô-Ôõ\r\u0092\b¼\u009c¦¶Â¬(\fZløî\u001c\u0018@B¬ýj\u0017z\u008fx¤t\u0013\u0000Z\u0096f\u0090Ûh6l\u000eôl}ª\u0000mØfX\týĈ\u0004ZÎý)6OÊ63@\u0000³G°ÆEÒã\u009dÆ\u001c\u0089m\u0014\u0095ëÒÆ\tQÆîÆA®\u00178õù\u0095\u00ad»|¤\u000f½Ø\u008buÀOjé\u0096°dÁ\u001djÃ\u0086ð9\u009eù\u009a\u0017\u0082BàËZ@\u0015ßº£\u0097é.NÆ7}¬hBQµ\f\u009fjSÚÉ\u0086üÌºÀì¿FúÅü\u0010{»¾IÑ5ý\u0017w\u0080àÖ\u0001bÎ\u008eZ§ k\u0006\u0083*càþ²&¥gl\u009fâ1\f$èó¾®ù`Q\u001a\u0084öI:\u0081 Ã[kª\u008c$® °(4\u0084\u0019JþÅ\u000e\nÿ\u0002#\fHá\u001dY\u0014¢Ù§V¿3àæ)åöÃ³\r\u000b©\u0016-\u0096¢p.9\u0007ïì¥\u00947?\u0081y\u0083ñ\u007f\u0011að_¢\u0092\u0087{!ïÃo\u0002í\u009fP\u0007É2²,¶fé\u001c\u0099Þø_f\u000f\u0011´\u009eòÔF\u001aQ\u008dÌ\u0089\u0086`"
         .length();
      char var25 = 160;
      int var24 = -1;

      while (true) {
         byte[] var30 = var22.doFinal(var26.substring(++var24, var24 + var25).getBytes("ISO-8859-1"));
         String var48 = a(var30).intern();
         int var10001 = -1;
         var29[var27++] = var48;
         if ((var24 += var25) >= var28) {
            b = var29;
            c = new ConcurrentHashMap();
            g = new HashMap(13);
            Cipher var11;
            var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var12 = 1; var12 < 8; var12++) {
               var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var17 = new long[5];
            int var14 = 0;
            String var15 = "UO5ö±Û\u008bªrÕ\u00adx\niÜ^¶\u000e'µ\u008e\u009dIM";
            int var16 = "UO5ö±Û\u008bªrÕ\u00adx\niÜ^¶\u000e'µ\u008e\u009dIM".length();
            byte var13 = 0;

            label59:
            while (true) {
               var10001 = var13;
               var13 += 8;
               byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
               long[] var37 = var17;
               var10001 = var14++;
               long var51 = (var18[0] & 255L) << 56
                  | (var18[1] & 255L) << 48
                  | (var18[2] & 255L) << 40
                  | (var18[3] & 255L) << 32
                  | (var18[4] & 255L) << 24
                  | (var18[5] & 255L) << 16
                  | (var18[6] & 255L) << 8
                  | var18[7] & 255L;
               byte var57 = -1;

               while (true) {
                  long var19 = var51;
                  byte[] var21 = var11.doFinal(
                     new byte[]{
                        (byte)(var19 >>> 56),
                        (byte)(var19 >>> 48),
                        (byte)(var19 >>> 40),
                        (byte)(var19 >>> 32),
                        (byte)(var19 >>> 24),
                        (byte)(var19 >>> 16),
                        (byte)(var19 >>> 8),
                        (byte)var19
                     }
                  );
                  long var62 = (var21[0] & 255L) << 56
                     | (var21[1] & 255L) << 48
                     | (var21[2] & 255L) << 40
                     | (var21[3] & 255L) << 32
                     | (var21[4] & 255L) << 24
                     | (var21[5] & 255L) << 16
                     | (var21[6] & 255L) << 8
                     | var21[7] & 255L;
                  switch (var57) {
                     case 0:
                        var37[var10001] = var62;
                        if (var13 >= var16) {
                           e = var17;
                           f = new ConcurrentHashMap();
                           k = new HashMap(13);
                           Cipher var0;
                           var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var1 = 1; var1 < 8; var1++) {
                              var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long[] var6 = new long[4];
                           int var3 = 0;
                           String var4 = "Þ\u008a4\u009caX\u0080¥\u001aª\u000b\u001fò¨ÌÌ";
                           int var5 = "Þ\u008a4\u009caX\u0080¥\u001aª\u000b\u001fò¨ÌÌ".length();
                           byte var2 = 0;

                           label43:
                           while (true) {
                              int var45 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var45, var2).getBytes("ISO-8859-1");
                              long[] var39 = var6;
                              var45 = var3++;
                              long var54 = (var7[0] & 255L) << 56
                                 | (var7[1] & 255L) << 48
                                 | (var7[2] & 255L) << 40
                                 | (var7[3] & 255L) << 32
                                 | (var7[4] & 255L) << 24
                                 | (var7[5] & 255L) << 16
                                 | (var7[6] & 255L) << 8
                                 | var7[7] & 255L;
                              byte var60 = -1;

                              while (true) {
                                 long var8 = var54;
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
                                 var62 = (var10[0] & 255L) << 56
                                    | (var10[1] & 255L) << 48
                                    | (var10[2] & 255L) << 40
                                    | (var10[3] & 255L) << 32
                                    | (var10[4] & 255L) << 24
                                    | (var10[5] & 255L) << 16
                                    | (var10[6] & 255L) << 8
                                    | var10[7] & 255L;
                                 switch (var60) {
                                    case 0:
                                       var39[var45] = var62;
                                       if (var2 >= var5) {
                                          h = var6;
                                          i = new ConcurrentHashMap();
                                          W = Pattern.compile("(?<![\\p{L}\\p{N}.,])(\\d+(?:[.,]\\d+)?)\\s*(?:s(?:e[ck])?|[\\u0441c][\\u0435e][\\u043ak])(?=$|\\s|\\p{Punct})", 66);
                                          y = Pattern.compile("(?<![\\p{L}\\p{N}])(?:pvp|\\u043f\\u0432\\u043f|combat|ant[yi][\\s-]?logout|wal(?:ka|ce|ki|k[eę]|k[aą]|czysz|czyc|czyć)|\\u0431\\u043e[\\u0439\\u044f\\u044e\\u0435])(?![\\p{L}\\p{N}])", 66);
                                          j = new iq[]{iq.M, iq.Y, iq.D, iq.o};
                                          iq[] var40 = new iq[6];
                                          var40[0] = iq.w;
                                          var40[1] = iq.b;
                                          var40[2] = iq.Y;
                                          var40[3] = iq.o;
                                          var40[4] = iq.M;
                                          var40[5] = iq.D;
                                          z = var40;
                                          return;
                                       }
                                       break;
                                    default:
                                       var39[var45] = var62;
                                       if (var2 < var5) {
                                          continue label43;
                                       }

                                       var4 = "[Ôk\u008e«$\u0096\u00855\u0007iÎ+\u00114\u0015";
                                       var5 = "[Ôk\u008e«$\u0096\u00855\u0007iÎ+\u00114\u0015".length();
                                       var2 = 0;
                                 }

                                 byte var47 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var47, var2).getBytes("ISO-8859-1");
                                 var39 = var6;
                                 var45 = var3++;
                                 var54 = (var7[0] & 255L) << 56
                                    | (var7[1] & 255L) << 48
                                    | (var7[2] & 255L) << 40
                                    | (var7[3] & 255L) << 32
                                    | (var7[4] & 255L) << 24
                                    | (var7[5] & 255L) << 16
                                    | (var7[6] & 255L) << 8
                                    | var7[7] & 255L;
                                 var60 = 0;
                              }
                           }
                        }
                        break;
                     default:
                        var37[var10001] = var62;
                        if (var13 < var16) {
                           continue label59;
                        }

                        var15 = "\u0099QÎ\u008cÐE1\tY³¼´\tMÜÞ";
                        var16 = "\u0099QÎ\u008cÐE1\tY³¼´\tMÜÞ".length();
                        var13 = 0;
                  }

                  byte var44 = var13;
                  var13 += 8;
                  var18 = var15.substring(var44, var13).getBytes("ISO-8859-1");
                  var37 = var17;
                  var10001 = var14++;
                  var51 = (var18[0] & 255L) << 56
                     | (var18[1] & 255L) << 48
                     | (var18[2] & 255L) << 40
                     | (var18[3] & 255L) << 32
                     | (var18[4] & 255L) << 24
                     | (var18[5] & 255L) << 16
                     | (var18[6] & 255L) << 8
                     | var18[7] & 255L;
                  var57 = 0;
               }
            }
         }

         var25 = var26.charAt(var24);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11961;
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
         throw new RuntimeException("a/TV", var11);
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
         throw new RuntimeException("a/TV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3181;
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
         throw new RuntimeException("a/TV", var15);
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
         throw new RuntimeException("a/TV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6314;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = i.get(var14);
      if (var10000 != null) {
         return (Long)var10000;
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
         throw new RuntimeException("a/TV", var15);
      }

      long var16 = (var10[0] & 255L) << 56
         | (var10[1] & 255L) << 48
         | (var10[2] & 255L) << 40
         | (var10[3] & 255L) << 32
         | (var10[4] & 255L) << 24
         | (var10[5] & 255L) << 16
         | (var10[6] & 255L) << 8
         | var10[7] & 255L;
      Long var17 = var16;
      var10000 = i.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Long)var10000;
   }

   private static long a(int var0, long var1, long var3, int var5, long var6) {
      if (var0 == var5 && var1 == var6) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/TV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      }

      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 38;
         case 1 -> 32;
         case 2 -> 8;
         case 3 -> 27;
         case 4 -> 16;
         case 5 -> 0;
         case 6 -> 62;
         case 7 -> 15;
         case 8 -> 2;
         case 9 -> 56;
         case 10 -> 28;
         case 11 -> 31;
         case 12 -> 18;
         case 13 -> 12;
         case 14 -> 47;
         case 15 -> 7;
         case 16 -> 20;
         case 17 -> 3;
         case 18 -> 11;
         case 19 -> 9;
         case 20 -> 61;
         case 21 -> 35;
         case 22 -> 50;
         case 23 -> 60;
         case 24 -> 49;
         case 25 -> 36;
         case 26 -> 25;
         case 27 -> 55;
         case 28 -> 52;
         case 29 -> 51;
         case 30 -> 59;
         case 31 -> 45;
         case 32 -> 21;
         case 33 -> 44;
         case 34 -> 58;
         case 35 -> 26;
         case 36 -> 40;
         case 37 -> 14;
         case 38 -> 5;
         case 39 -> 54;
         case 40 -> 33;
         case 41 -> 1;
         case 42 -> 24;
         case 43 -> 48;
         case 44 -> 17;
         case 45 -> 39;
         case 46 -> 29;
         case 47 -> 42;
         case 48 -> 34;
         case 49 -> 22;
         case 50 -> 4;
         case 51 -> 10;
         case 52 -> 37;
         case 53 -> 23;
         case 54 -> 6;
         case 55 -> 13;
         case 56 -> 30;
         case 57 -> 41;
         case 58 -> 19;
         case 59 -> 43;
         case 60 -> 57;
         case 61 -> 63;
         case 62 -> 53;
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

      m[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      l[0] = "y](c";
      l[1] = "\u00158tr!t\u001e7e=\\l\r0lt";
      l[2] = "x{u\u000b";
      l[3] = ":\u0017\u0003^\u0007j1\u0018\u0012\u0011gs=\u0014\u0010Moi\"\u001b\u0014Kl~3\u0013\u0005K@i>";
      l[4] = "[\\u{\u000b_PSd4jQ[X`n";
      l[5] = "0\u0000u\u001a&\u001c`Ufs\u0002lyY~\u0019u\u0001~K(s";
      l[6] = "\u0017=\u001aG&QV~\u0003S@H.y\u000eM*\u0010G>\u0004]<!\u0014'\nGqHS-\u001aQ@";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4], false, TV.class.getClassLoader());
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            l[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  l[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(336574888483781L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = m[var4];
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
            l[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(336574888483781L, 0L);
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
                  l[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(336574888483781L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Z' && var8 != 214 && var8 != 249 && var8 != 'o') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'B') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 226) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)l[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/TV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
