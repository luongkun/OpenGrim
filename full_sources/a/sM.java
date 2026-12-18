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

public enum sM {
   private static final double E = 1.0E-18;
   private static final double e = 1.0E-9;
   private static final long a = odd.OQ(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[45];
   private static final String[] g = new String[45];

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static double n(Object[] var0) {
      List var1 = (List)var0[1];
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      double var5 = 0.0;
      int[] var10000 = b<"È">(-4294728818647149735L, var2);
      int var7 = 0;
      int[] var4 = var10000;

      label28:
      while (true) {
         if (var7 < var1.size()) {
            var9 = var5;
            if (var2 <= 6197098172857142960L) {
               if (var4 != null) {
                  break;
               }

               var9 = var5 + b<"l">((pL)var1.get(var7), (pL)var1.get((var7 + 1) % var1.size()), -4294947740464426521L, var2);
            }

            var5 = var9;
            var7++;
            if (var4 == null) {
               continue;
            }
         }

         while (var2 < 0L) {
            var7++;
            if (var4 == null) {
               continue label28;
            }
         }

         var9 = var5 * 0.5;
         break;
      }

      return var9;
   }

   static boolean N(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast a/pL
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast java/util/List
      // 019: astore 1
      // 01a: pop
      // 01b: getstatic a/sM.a J
      // 01e: lload 2
      // 01f: lxor
      // 020: lstore 2
      // 021: ldc2_w -1448382693965726503
      // 024: lload 2
      // 025: invokedynamic È (JJ)[I bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: bipush 0
      // 02b: istore 6
      // 02d: astore 5
      // 02f: bipush 0
      // 030: istore 7
      // 032: aload 1
      // 033: invokeinterface java/util/List.size ()I 1
      // 038: bipush 1
      // 039: isub
      // 03a: istore 8
      // 03c: iload 7
      // 03e: aload 1
      // 03f: invokeinterface java/util/List.size ()I 1
      // 044: if_icmpge 196
      // 047: aload 1
      // 048: iload 7
      // 04a: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 04f: checkcast a/pL
      // 052: astore 9
      // 054: aload 1
      // 055: iload 8
      // 057: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 05c: checkcast a/pL
      // 05f: astore 10
      // 061: aload 9
      // 063: ldc2_w -1448453425214012844
      // 066: lload 2
      // 067: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: aload 4
      // 06e: ldc2_w -1448453425214012844
      // 071: lload 2
      // 072: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: dcmpl
      // 078: aload 5
      // 07a: lload 2
      // 07b: lconst_0
      // 07c: lcmp
      // 07d: ifle 085
      // 080: ifnonnull 198
      // 083: aload 5
      // 085: ifnonnull 0a6
      // 088: goto 095
      // 08b: ldc2_w -1448847037007864321
      // 08e: lload 2
      // 08f: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: ifle 0a9
      // 098: goto 0a5
      // 09b: ldc2_w -1448847037007864321
      // 09e: lload 2
      // 09f: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: bipush 1
      // 0a6: goto 0aa
      // 0a9: bipush 0
      // 0aa: aload 10
      // 0ac: ldc2_w -1448453425214012844
      // 0af: lload 2
      // 0b0: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: aload 4
      // 0b7: ldc2_w -1448453425214012844
      // 0ba: lload 2
      // 0bb: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: dcmpl
      // 0c1: aload 5
      // 0c3: ifnonnull 0d7
      // 0c6: ifle 0da
      // 0c9: goto 0d6
      // 0cc: ldc2_w -1448847037007864321
      // 0cf: lload 2
      // 0d0: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: bipush 1
      // 0d7: goto 0db
      // 0da: bipush 0
      // 0db: if_icmpeq 18a
      // 0de: aload 4
      // 0e0: ldc2_w -1448769199554917400
      // 0e3: lload 2
      // 0e4: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: aload 10
      // 0eb: ldc2_w -1448769199554917400
      // 0ee: lload 2
      // 0ef: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: aload 9
      // 0f6: ldc2_w -1448769199554917400
      // 0f9: lload 2
      // 0fa: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: dsub
      // 100: aload 4
      // 102: ldc2_w -1448453425214012844
      // 105: lload 2
      // 106: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: aload 9
      // 10d: ldc2_w -1448453425214012844
      // 110: lload 2
      // 111: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: dsub
      // 117: dmul
      // 118: aload 10
      // 11a: ldc2_w -1448453425214012844
      // 11d: lload 2
      // 11e: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: aload 9
      // 125: ldc2_w -1448453425214012844
      // 128: lload 2
      // 129: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: dsub
      // 12f: ddiv
      // 130: aload 9
      // 132: ldc2_w -1448769199554917400
      // 135: lload 2
      // 136: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: dadd
      // 13c: dcmpg
      // 13d: aload 5
      // 13f: ifnonnull 18f
      // 142: goto 14f
      // 145: ldc2_w -1448847037007864321
      // 148: lload 2
      // 149: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: athrow
      // 14f: ifge 18a
      // 152: goto 15f
      // 155: ldc2_w -1448847037007864321
      // 158: lload 2
      // 159: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: iload 6
      // 161: aload 5
      // 163: ifnonnull 184
      // 166: goto 173
      // 169: ldc2_w -1448847037007864321
      // 16c: lload 2
      // 16d: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: ifne 187
      // 176: goto 183
      // 179: ldc2_w -1448847037007864321
      // 17c: lload 2
      // 17d: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: bipush 1
      // 184: goto 188
      // 187: bipush 0
      // 188: istore 6
      // 18a: iload 7
      // 18c: iinc 7 1
      // 18f: istore 8
      // 191: aload 5
      // 193: ifnull 03c
      // 196: iload 6
      // 198: ireturn
      // try (49 -> 66): 67 a/Pl
      // try (64 -> 72): 73 a/Pl
      // try (80 -> 92): 93 a/Pl
      // try (100 -> 142): 143 a/Pl
      // try (101 -> 148): 149 a/Pl
      // try (147 -> 156): 157 a/Pl
      // try (153 -> 162): 163 a/Pl
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static double[] I(Object[] var0) {
      List var3 = (List)var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      double var5 = Double.POSITIVE_INFINITY;
      int[] var10000 = b<"È">(-8338377674640581769L, var1);
      Object var7 = Double.POSITIVE_INFINITY;
      Object var9 = Double.NEGATIVE_INFINITY;
      Object var11 = Double.NEGATIVE_INFINITY;
      int var13 = 0;
      int[] var4 = var10000;

      label20:
      while (true) {
         Object var16;
         if (var13 < var3.size()) {
            var16 = var3.get(var13);
         } else {
            var16 = new double[]{var5, 0.0, 0.0, 0.0};
            if (var1 >= 1L) {
               ((Object[])var16)[1] = var7;
               ((Object[])var16)[2] = var9;
               ((Object[])var16)[3] = var11;
               return (double[])var16;
            }
         }

         do {
            pL var14 = (pL)var16;
            var5 = Math.min(var5, b<"l">(var14, -8337677877762200506L, var1));
            var7 = Math.min((double)var7, b<"l">(var14, -8338307527771773446L, var1));
            var9 = Math.max((double)var9, b<"l">(var14, -8337677877762200506L, var1));
            var11 = Math.max((double)var11, b<"l">(var14, -8338307527771773446L, var1));
            var13++;
            if (var4 == null) {
               continue label20;
            }

            var16 = new double[]{var5, 0.0, 0.0, 0.0};
         } while (var1 < 1L);

         ((Object[])var16)[1] = var7;
         ((Object[])var16)[2] = var9;
         ((Object[])var16)[3] = var11;
         return (double[])var16;
      }
   }

   static boolean Q(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast a/pL
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 1
      // 13: dup
      // 14: bipush 0
      // 15: aaload
      // 16: checkcast [D
      // 19: astore 3
      // 1a: pop
      // 1b: getstatic a/sM.a J
      // 1e: lload 1
      // 1f: lxor
      // 20: lstore 1
      // 21: ldc2_w -2296447640232823010
      // 24: lload 1
      // 25: invokedynamic È (JJ)[I bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: astore 5
      // 2c: aload 4
      // 2e: ldc2_w -2295746734716190673
      // 31: lload 1
      // 32: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: aload 3
      // 38: bipush 0
      // 39: aload 5
      // 3b: ifnonnull 82
      // 3e: daload
      // 3f: dcmpl
      // 40: iflt f5
      // 43: goto 50
      // 46: ldc2_w -2295841993101748680
      // 49: lload 1
      // 4a: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 4
      // 52: lload 1
      // 53: lconst_1
      // 54: lcmp
      // 55: iflt 96
      // 58: aload 5
      // 5a: ifnonnull 96
      // 5d: goto 6a
      // 60: ldc2_w -2295841993101748680
      // 63: lload 1
      // 64: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: ldc2_w -2296517104568776301
      // 6d: lload 1
      // 6e: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: aload 3
      // 74: bipush 1
      // 75: goto 82
      // 78: ldc2_w -2295841993101748680
      // 7b: lload 1
      // 7c: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: daload
      // 83: dcmpl
      // 84: iflt f5
      // 87: aload 4
      // 89: goto 96
      // 8c: ldc2_w -2295841993101748680
      // 8f: lload 1
      // 90: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: athrow
      // 96: ldc2_w -2295746734716190673
      // 99: lload 1
      // 9a: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: ldc2_w 2740479480284569535
      // a2: lload 1
      // a3: lcmp
      // a4: iflt d8
      // a7: aload 5
      // a9: ifnonnull d8
      // ac: aload 3
      // ad: bipush 2
      // ae: daload
      // af: dcmpg
      // b0: ifgt f5
      // b3: goto c0
      // b6: ldc2_w -2295841993101748680
      // b9: lload 1
      // ba: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: aload 4
      // c2: ldc2_w -2296517104568776301
      // c5: lload 1
      // c6: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: goto d8
      // ce: ldc2_w -2295841993101748680
      // d1: lload 1
      // d2: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: athrow
      // d8: aload 3
      // d9: bipush 3
      // da: daload
      // db: dcmpg
      // dc: aload 5
      // de: ifnonnull f2
      // e1: ifgt f5
      // e4: goto f1
      // e7: ldc2_w -2295841993101748680
      // ea: lload 1
      // eb: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f0: athrow
      // f1: bipush 1
      // f2: goto f6
      // f5: bipush 0
      // f6: ireturn
      // try (26 -> 37): 38 a/Pl
      // try (34 -> 49): 50 a/Pl
      // try (42 -> 59): 60 a/Pl
      // try (64 -> 68): 69 a/Pl
      // try (73 -> 87): 88 a/Pl
      // try (82 -> 96): 97 a/Pl
      // try (101 -> 108): 109 a/Pl
   }

   static boolean J(Object[] var0) {
      pL var1 = (pL)var0[0];
      long var3 = (Long)var0[2];
      var3 = a ^ var3;
      int[] var5 = b<"È">(3625759616479765870L, var3);

      try {
         double var8;
         int var10000 = (var8 = b<"l">(var1, (pL)var0[1], 3628873586327565499L, var3) - 1.0E-18) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
         if (var5 != null) {
            return (boolean)var10000;
         }

         if (var10000 <= 0) {
            return true;
         }
      } catch (Pl var6) {
         throw b<"È">(var6, 3626435638861366344L, var3);
      }

      return false;
   }

   static List B(long param0, List param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/sM.a J
      // 003: lload 0
      // 004: lxor
      // 005: lstore 0
      // 006: lload 0
      // 007: dup2
      // 008: ldc2_w 22542700571164
      // 00b: lxor
      // 00c: lstore 3
      // 00d: pop2
      // 00e: ldc2_w 8623605521996046482
      // 011: lload 0
      // 012: invokedynamic È (JJ)[I bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: new java/util/ArrayList
      // 01a: dup
      // 01b: aload 2
      // 01c: invokeinterface java/util/List.size ()I 1
      // 021: invokespecial java/util/ArrayList.<init> (I)V
      // 024: astore 6
      // 026: astore 5
      // 028: aload 2
      // 029: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 02e: astore 7
      // 030: aload 7
      // 032: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 037: ifeq 0e5
      // 03a: aload 7
      // 03c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 041: checkcast a/pL
      // 044: astore 8
      // 046: aload 6
      // 048: aload 5
      // 04a: lconst_1
      // 04b: lload 0
      // 04c: lcmp
      // 04d: ifgt 055
      // 050: ifnonnull 0e7
      // 053: aload 5
      // 055: ifnonnull 0d8
      // 058: goto 065
      // 05b: ldc2_w 8624346413418299828
      // 05e: lload 0
      // 05f: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: invokeinterface java/util/List.isEmpty ()Z 1
      // 06a: ifne 0c9
      // 06d: goto 07a
      // 070: ldc2_w 8624346413418299828
      // 073: lload 0
      // 074: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 6
      // 07c: aload 5
      // 07e: ifnonnull 0d8
      // 081: goto 08e
      // 084: ldc2_w 8624346413418299828
      // 087: lload 0
      // 088: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 093: checkcast a/pL
      // 096: aload 8
      // 098: lload 3
      // 099: bipush 3
      // 09a: anewarray 133
      // 09d: dup_x2
      // 09e: dup_x2
      // 09f: pop
      // 0a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a3: bipush 2
      // 0a4: swap
      // 0a5: aastore
      // 0a6: dup_x1
      // 0a7: swap
      // 0a8: bipush 1
      // 0a9: swap
      // 0aa: aastore
      // 0ab: dup_x1
      // 0ac: swap
      // 0ad: bipush 0
      // 0ae: swap
      // 0af: aastore
      // 0b0: ldc2_w 8624050894330954123
      // 0b3: lload 0
      // 0b4: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: ifne 0e0
      // 0bc: goto 0c9
      // 0bf: ldc2_w 8624346413418299828
      // 0c2: lload 0
      // 0c3: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 6
      // 0cb: goto 0d8
      // 0ce: ldc2_w 8624346413418299828
      // 0d1: lload 0
      // 0d2: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 8
      // 0da: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0df: pop
      // 0e0: aload 5
      // 0e2: ifnull 030
      // 0e5: aload 6
      // 0e7: invokeinterface java/util/List.size ()I 1
      // 0ec: bipush 2
      // 0ed: swap
      // 0ee: dup_x1
      // 0ef: istore 9
      // 0f1: aload 5
      // 0f3: ifnonnull 13f
      // 0f6: if_icmple 123
      // 0f9: goto 106
      // 0fc: ldc2_w 8624346413418299828
      // 0ff: lload 0
      // 100: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: iload 9
      // 108: sipush 30858
      // 10b: ldc2_w 7887727364063464545
      // 10e: lload 0
      // 10f: lxor
      // 110: invokedynamic t (IJ)I bsm=a/sM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: lconst_1
      // 116: lload 0
      // 117: lcmp
      // 118: ifge 132
      // 11b: ixor
      // 11c: istore 10
      // 11e: aload 5
      // 120: ifnull 205
      // 123: iload 9
      // 125: sipush 6746
      // 128: ldc2_w 7639307694072753840
      // 12b: lload 0
      // 12c: lxor
      // 12d: invokedynamic t (IJ)I bsm=a/sM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: goto 13f
      // 135: ldc2_w 8624346413418299828
      // 138: lload 0
      // 139: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: athrow
      // 13f: ixor
      // 140: istore 10
      // 142: aload 5
      // 144: lconst_0
      // 145: lload 0
      // 146: lcmp
      // 147: ifgt 154
      // 14a: ifnull 205
      // 14d: aload 6
      // 14f: invokeinterface java/util/List.getFirst ()Ljava/lang/Object; 1
      // 154: checkcast a/pL
      // 157: aload 6
      // 159: invokeinterface java/util/List.getLast ()Ljava/lang/Object; 1
      // 15e: checkcast a/pL
      // 161: lload 3
      // 162: bipush 3
      // 163: anewarray 133
      // 166: dup_x2
      // 167: dup_x2
      // 168: pop
      // 169: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16c: bipush 2
      // 16d: swap
      // 16e: aastore
      // 16f: dup_x1
      // 170: swap
      // 171: bipush 1
      // 172: swap
      // 173: aastore
      // 174: dup_x1
      // 175: swap
      // 176: bipush 0
      // 177: swap
      // 178: aastore
      // 179: ldc2_w 8624050894330954123
      // 17c: lload 0
      // 17d: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: dup
      // 183: aload 5
      // 185: ifnonnull 1df
      // 188: lconst_1
      // 189: lload 0
      // 18a: lcmp
      // 18b: ifgt 217
      // 18e: goto 19b
      // 191: ldc2_w 8624346413418299828
      // 194: lload 0
      // 195: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: istore 9
      // 19d: lconst_1
      // 19e: lload 0
      // 19f: lcmp
      // 1a0: ifge 1c5
      // 1a3: ifeq 1c3
      // 1a6: iload 9
      // 1a8: sipush 5341
      // 1ab: ldc2_w 6932670531758350388
      // 1ae: lload 0
      // 1af: lconst_0
      // 1b0: lload 0
      // 1b1: lcmp
      // 1b2: ifge 211
      // 1b5: lxor
      // 1b6: invokedynamic t (IJ)I bsm=a/sM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: ixor
      // 1bc: istore 10
      // 1be: aload 5
      // 1c0: ifnull 205
      // 1c3: iload 9
      // 1c5: sipush 24177
      // 1c8: ldc2_w 8669097673734793881
      // 1cb: lload 0
      // 1cc: lxor
      // 1cd: invokedynamic t (IJ)I bsm=a/sM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: goto 1df
      // 1d5: ldc2_w 8624346413418299828
      // 1d8: lload 0
      // 1d9: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: athrow
      // 1df: ixor
      // 1e0: lconst_0
      // 1e1: lload 0
      // 1e2: lcmp
      // 1e3: ifgt 218
      // 1e6: istore 10
      // 1e8: aload 5
      // 1ea: ifnull 205
      // 1ed: aload 6
      // 1ef: invokeinterface java/util/List.removeLast ()Ljava/lang/Object; 1
      // 1f4: pop
      // 1f5: goto 202
      // 1f8: ldc2_w 8624346413418299828
      // 1fb: lload 0
      // 1fc: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: athrow
      // 202: aload 6
      // 204: areturn
      // 205: iload 10
      // 207: iload 9
      // 209: ixor
      // 20a: sipush 6746
      // 20d: ldc2_w 7639307694072753840
      // 210: lload 0
      // 211: lxor
      // 212: invokedynamic t (IJ)I bsm=a/sM.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: ixor
      // 218: tableswitch 32 0 3 -22 -43 -203 -22
      // 238: aconst_null
      // 239: athrow
      // try (30 -> 39): 40 a/Pl
      // try (37 -> 46): 47 a/Pl
      // try (44 -> 54): 55 a/Pl
      // try (51 -> 86): 87 a/Pl
      // try (59 -> 92): 93 a/Pl
      // try (108 -> 111): 112 a/Pl
      // try (128 -> 136): 137 a/Pl
      // try (143 -> 181): 186 a/Pl
      // try (208 -> 216): 217 a/Pl
      // try (227 -> 232): 233 a/Pl
   }

   static boolean S(Object[] param0) {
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
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/util/List
      // 011: astore 3
      // 012: pop
      // 013: getstatic a/sM.a J
      // 016: lload 1
      // 017: lxor
      // 018: lstore 1
      // 019: lload 1
      // 01a: dup2
      // 01b: ldc2_w 61123355405212
      // 01e: lxor
      // 01f: lstore 4
      // 021: dup2
      // 022: ldc2_w 52691242790076
      // 025: lxor
      // 026: lstore 6
      // 028: pop2
      // 029: ldc2_w -4020456521537528053
      // 02c: lload 1
      // 02d: invokedynamic È (JJ)[I bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: new java/util/ArrayList
      // 035: dup
      // 036: invokespecial java/util/ArrayList.<init> ()V
      // 039: astore 9
      // 03b: new java/util/ArrayList
      // 03e: dup
      // 03f: invokespecial java/util/ArrayList.<init> ()V
      // 042: astore 10
      // 044: astore 8
      // 046: new java/util/ArrayList
      // 049: dup
      // 04a: invokespecial java/util/ArrayList.<init> ()V
      // 04d: astore 11
      // 04f: new java/util/ArrayList
      // 052: dup
      // 053: invokespecial java/util/ArrayList.<init> ()V
      // 056: astore 12
      // 058: bipush 0
      // 059: istore 13
      // 05b: iload 13
      // 05d: aload 3
      // 05e: invokeinterface java/util/List.size ()I 1
      // 063: if_icmpge 11a
      // 066: aload 3
      // 067: iload 13
      // 069: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 06e: checkcast java/util/List
      // 071: astore 14
      // 073: aload 14
      // 075: invokeinterface java/util/List.size ()I 1
      // 07a: aload 8
      // 07c: ifnonnull 09d
      // 07f: bipush 3
      // 080: if_icmpge 09c
      // 083: goto 090
      // 086: ldc2_w -4019851007553438163
      // 089: lload 1
      // 08a: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: bipush 0
      // 091: ireturn
      // 092: ldc2_w -4019851007553438163
      // 095: lload 1
      // 096: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: bipush 0
      // 09d: istore 15
      // 09f: iload 15
      // 0a1: aload 14
      // 0a3: invokeinterface java/util/List.size ()I 1
      // 0a8: if_icmpge 10a
      // 0ab: aload 9
      // 0ad: aload 14
      // 0af: iload 15
      // 0b1: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0b6: checkcast a/pL
      // 0b9: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0be: pop
      // 0bf: aload 10
      // 0c1: aload 14
      // 0c3: iload 15
      // 0c5: bipush 1
      // 0c6: iadd
      // 0c7: aload 14
      // 0c9: invokeinterface java/util/List.size ()I 1
      // 0ce: irem
      // 0cf: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0d4: checkcast a/pL
      // 0d7: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0dc: pop
      // 0dd: aload 11
      // 0df: iload 13
      // 0e1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e4: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0e9: pop
      // 0ea: aload 12
      // 0ec: iload 15
      // 0ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0f6: aload 8
      // 0f8: ifnonnull 05d
      // 0fb: pop
      // 0fc: aload 8
      // 0fe: lconst_0
      // 0ff: lload 1
      // 100: lcmp
      // 101: ifge 06e
      // 104: iinc 15 1
      // 107: ifnull 09f
      // 10a: iinc 13 1
      // 10d: lload 1
      // 10e: ldc2_w 8723715857706827517
      // 111: lcmp
      // 112: ifgt 0ea
      // 115: aload 8
      // 117: ifnull 05b
      // 11a: lconst_0
      // 11b: lload 1
      // 11c: lcmp
      // 11d: ifgt 066
      // 120: new a/H1
      // 123: dup
      // 124: aload 9
      // 126: aload 10
      // 128: aload 11
      // 12a: aload 12
      // 12c: aload 3
      // 12d: invokespecial a/H1.<init> (Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
      // 130: astore 13
      // 132: aload 9
      // 134: invokeinterface java/util/List.size ()I 1
      // 139: istore 14
      // 13b: lload 4
      // 13d: aload 9
      // 13f: bipush 2
      // 140: anewarray 133
      // 143: dup_x1
      // 144: swap
      // 145: bipush 1
      // 146: swap
      // 147: aastore
      // 148: dup_x2
      // 149: dup_x2
      // 14a: pop
      // 14b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14e: bipush 0
      // 14f: swap
      // 150: aastore
      // 151: ldc2_w -4019454833874529053
      // 154: lload 1
      // 155: invokedynamic È (Ljava/lang/Object;JJ)[D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: astore 15
      // 15c: bipush 1
      // 15d: iload 14
      // 15f: i2d
      // 160: invokestatic java/lang/Math.sqrt (D)D
      // 163: invokestatic java/lang/Math.ceil (D)D
      // 166: d2i
      // 167: invokestatic java/lang/Math.max (II)I
      // 16a: istore 16
      // 16c: aload 15
      // 16e: bipush 2
      // 16f: daload
      // 170: aload 15
      // 172: bipush 0
      // 173: daload
      // 174: dsub
      // 175: iload 16
      // 177: i2d
      // 178: ddiv
      // 179: ldc2_w 1.0E-9
      // 17c: invokestatic java/lang/Math.max (DD)D
      // 17f: dstore 17
      // 181: aload 15
      // 183: bipush 3
      // 184: daload
      // 185: aload 15
      // 187: bipush 1
      // 188: daload
      // 189: dsub
      // 18a: iload 16
      // 18c: i2d
      // 18d: ddiv
      // 18e: ldc2_w 1.0E-9
      // 191: invokestatic java/lang/Math.max (DD)D
      // 194: dstore 19
      // 196: new java/util/ArrayList
      // 199: dup
      // 19a: iload 16
      // 19c: iload 16
      // 19e: imul
      // 19f: invokespecial java/util/ArrayList.<init> (I)V
      // 1a2: astore 21
      // 1a4: bipush 0
      // 1a5: istore 22
      // 1a7: iload 22
      // 1a9: iload 16
      // 1ab: iload 16
      // 1ad: imul
      // 1ae: if_icmpge 1e6
      // 1b1: aload 8
      // 1b3: lconst_1
      // 1b4: lload 1
      // 1b5: lcmp
      // 1b6: ifge 1d0
      // 1b9: ifnonnull 1e9
      // 1bc: aload 21
      // 1be: new java/util/ArrayList
      // 1c1: dup
      // 1c2: invokespecial java/util/ArrayList.<init> ()V
      // 1c5: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1ca: pop
      // 1cb: aload 8
      // 1cd: iinc 22 1
      // 1d0: ifnull 1a7
      // 1d3: lconst_1
      // 1d4: lload 1
      // 1d5: lcmp
      // 1d6: ifgt 1b1
      // 1d9: goto 1e6
      // 1dc: ldc2_w -4019851007553438163
      // 1df: lload 1
      // 1e0: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: athrow
      // 1e6: bipush 0
      // 1e7: istore 22
      // 1e9: iload 22
      // 1eb: iload 14
      // 1ed: if_icmpge 468
      // 1f0: aload 9
      // 1f2: iload 22
      // 1f4: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1f9: checkcast a/pL
      // 1fc: astore 23
      // 1fe: aload 10
      // 200: iload 22
      // 202: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 207: checkcast a/pL
      // 20a: astore 24
      // 20c: aload 23
      // 20e: ldc2_w -4019806180682258374
      // 211: lload 1
      // 212: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: aload 24
      // 219: ldc2_w -4019806180682258374
      // 21c: lload 1
      // 21d: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: invokestatic java/lang/Math.min (DD)D
      // 225: aload 15
      // 227: dload 17
      // 229: iload 16
      // 22b: bipush 4
      // 22c: anewarray 133
      // 22f: dup_x1
      // 230: swap
      // 231: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 234: bipush 3
      // 235: swap
      // 236: aastore
      // 237: dup_x2
      // 238: dup_x2
      // 239: pop
      // 23a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 23d: bipush 2
      // 23e: swap
      // 23f: aastore
      // 240: dup_x1
      // 241: swap
      // 242: bipush 1
      // 243: swap
      // 244: aastore
      // 245: dup_x2
      // 246: dup_x2
      // 247: pop
      // 248: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 24b: bipush 0
      // 24c: swap
      // 24d: aastore
      // 24e: ldc2_w -4019668701176429103
      // 251: lload 1
      // 252: invokedynamic È (Ljava/lang/Object;JJ)I bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: aload 8
      // 259: ifnonnull 46f
      // 25c: istore 25
      // 25e: aload 23
      // 260: ldc2_w -4019806180682258374
      // 263: lload 1
      // 264: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: aload 24
      // 26b: ldc2_w -4019806180682258374
      // 26e: lload 1
      // 26f: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: invokestatic java/lang/Math.max (DD)D
      // 277: aload 15
      // 279: dload 17
      // 27b: iload 16
      // 27d: bipush 4
      // 27e: anewarray 133
      // 281: dup_x1
      // 282: swap
      // 283: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 286: bipush 3
      // 287: swap
      // 288: aastore
      // 289: dup_x2
      // 28a: dup_x2
      // 28b: pop
      // 28c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 28f: bipush 2
      // 290: swap
      // 291: aastore
      // 292: dup_x1
      // 293: swap
      // 294: bipush 1
      // 295: swap
      // 296: aastore
      // 297: dup_x2
      // 298: dup_x2
      // 299: pop
      // 29a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 29d: bipush 0
      // 29e: swap
      // 29f: aastore
      // 2a0: ldc2_w -4019668701176429103
      // 2a3: lload 1
      // 2a4: invokedynamic È (Ljava/lang/Object;JJ)I bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: istore 26
      // 2ab: aload 23
      // 2ad: ldc2_w -4020526110425423482
      // 2b0: lload 1
      // 2b1: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: aload 24
      // 2b8: ldc2_w -4020526110425423482
      // 2bb: lload 1
      // 2bc: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: invokestatic java/lang/Math.min (DD)D
      // 2c4: aload 15
      // 2c6: dload 19
      // 2c8: iload 16
      // 2ca: bipush 4
      // 2cb: anewarray 133
      // 2ce: dup_x1
      // 2cf: swap
      // 2d0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d3: bipush 3
      // 2d4: swap
      // 2d5: aastore
      // 2d6: dup_x2
      // 2d7: dup_x2
      // 2d8: pop
      // 2d9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2dc: bipush 2
      // 2dd: swap
      // 2de: aastore
      // 2df: dup_x1
      // 2e0: swap
      // 2e1: bipush 1
      // 2e2: swap
      // 2e3: aastore
      // 2e4: dup_x2
      // 2e5: dup_x2
      // 2e6: pop
      // 2e7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ea: bipush 0
      // 2eb: swap
      // 2ec: aastore
      // 2ed: ldc2_w -4019308676138392129
      // 2f0: lload 1
      // 2f1: invokedynamic È (Ljava/lang/Object;JJ)I bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: istore 27
      // 2f8: aload 23
      // 2fa: ldc2_w -4020526110425423482
      // 2fd: lload 1
      // 2fe: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: aload 24
      // 305: ldc2_w -4020526110425423482
      // 308: lload 1
      // 309: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: invokestatic java/lang/Math.max (DD)D
      // 311: aload 15
      // 313: dload 19
      // 315: iload 16
      // 317: bipush 4
      // 318: anewarray 133
      // 31b: dup_x1
      // 31c: swap
      // 31d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 320: bipush 3
      // 321: swap
      // 322: aastore
      // 323: dup_x2
      // 324: dup_x2
      // 325: pop
      // 326: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 329: bipush 2
      // 32a: swap
      // 32b: aastore
      // 32c: dup_x1
      // 32d: swap
      // 32e: bipush 1
      // 32f: swap
      // 330: aastore
      // 331: dup_x2
      // 332: dup_x2
      // 333: pop
      // 334: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 337: bipush 0
      // 338: swap
      // 339: aastore
      // 33a: ldc2_w -4019308676138392129
      // 33d: lload 1
      // 33e: invokedynamic È (Ljava/lang/Object;JJ)I bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: istore 28
      // 345: iload 27
      // 347: istore 29
      // 349: iload 29
      // 34b: iload 28
      // 34d: if_icmpgt 458
      // 350: aload 8
      // 352: lload 1
      // 353: lconst_1
      // 354: lcmp
      // 355: ifle 465
      // 358: ifnonnull 463
      // 35b: iload 25
      // 35d: istore 30
      // 35f: iload 30
      // 361: iload 26
      // 363: if_icmpgt 44a
      // 366: aload 21
      // 368: iload 29
      // 36a: iload 16
      // 36c: imul
      // 36d: aload 8
      // 36f: ifnonnull 202
      // 372: iload 30
      // 374: iadd
      // 375: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 37a: checkcast java/util/List
      // 37d: astore 31
      // 37f: lconst_0
      // 380: lload 1
      // 381: lcmp
      // 382: ifge 20c
      // 385: aload 31
      // 387: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 38c: astore 32
      // 38e: aload 32
      // 390: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 395: ifeq 42f
      // 398: aload 32
      // 39a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 39f: checkcast java/lang/Integer
      // 3a2: aload 8
      // 3a4: ifnonnull 207
      // 3a7: invokevirtual java/lang/Integer.intValue ()I
      // 3aa: istore 33
      // 3ac: lload 1
      // 3ad: ldc2_w 3799157296151955605
      // 3b0: lcmp
      // 3b1: ifgt 345
      // 3b4: iload 33
      // 3b6: lload 1
      // 3b7: lconst_0
      // 3b8: lcmp
      // 3b9: iflt 413
      // 3bc: aload 8
      // 3be: ifnonnull 413
      // 3c1: iload 22
      // 3c3: if_icmpge 42a
      // 3c6: goto 3d3
      // 3c9: ldc2_w -4019851007553438163
      // 3cc: lload 1
      // 3cd: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: athrow
      // 3d3: aload 13
      // 3d5: iload 33
      // 3d7: lload 6
      // 3d9: iload 22
      // 3db: bipush 4
      // 3dc: anewarray 133
      // 3df: dup_x1
      // 3e0: swap
      // 3e1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3e4: bipush 3
      // 3e5: swap
      // 3e6: aastore
      // 3e7: dup_x2
      // 3e8: dup_x2
      // 3e9: pop
      // 3ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ed: bipush 2
      // 3ee: swap
      // 3ef: aastore
      // 3f0: dup_x1
      // 3f1: swap
      // 3f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3f5: bipush 1
      // 3f6: swap
      // 3f7: aastore
      // 3f8: dup_x1
      // 3f9: swap
      // 3fa: bipush 0
      // 3fb: swap
      // 3fc: aastore
      // 3fd: ldc2_w -4019228798296973748
      // 400: lload 1
      // 401: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 406: goto 413
      // 409: ldc2_w -4019851007553438163
      // 40c: lload 1
      // 40d: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 412: athrow
      // 413: aload 8
      // 415: ifnonnull 429
      // 418: ifeq 42a
      // 41b: goto 428
      // 41e: ldc2_w -4019851007553438163
      // 421: lload 1
      // 422: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 427: athrow
      // 428: bipush 0
      // 429: ireturn
      // 42a: aload 8
      // 42c: ifnull 38e
      // 42f: aload 31
      // 431: lload 1
      // 432: lconst_0
      // 433: lcmp
      // 434: iflt 39f
      // 437: iload 22
      // 439: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 43c: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 441: pop
      // 442: aload 8
      // 444: iinc 30 1
      // 447: ifnull 35f
      // 44a: lconst_0
      // 44b: lload 1
      // 44c: lcmp
      // 44d: ifgt 20c
      // 450: iinc 29 1
      // 453: aload 8
      // 455: ifnull 349
      // 458: ldc2_w 4565164111265554771
      // 45b: lload 1
      // 45c: lcmp
      // 45d: ifle 463
      // 460: iinc 22 1
      // 463: aload 8
      // 465: ifnull 1e9
      // 468: lload 1
      // 469: lconst_0
      // 46a: lcmp
      // 46b: ifle 1f0
      // 46e: bipush 1
      // 46f: ireturn
      // try (58 -> 64): 65 a/Pl
      // try (62 -> 71): 71 a/Pl
      // try (210 -> 225): 230 a/Pl
      // try (468 -> 480): 481 a/Pl
      // try (478 -> 518): 519 a/Pl
      // try (523 -> 526): 527 a/Pl
   }

   private static int S(Object[] var0) {
      double var3 = (Double)var0[2];
      double[] var5 = (double[])var0[1];
      double var1 = (Double)var0[0];
      int var6 = (Integer)var0[3];
      return Math.clamp((int)((var1 - var5[0]) / var3), 0, var6 - 1);
   }

   private static int q(Object[] var0) {
      int var4 = (Integer)var0[3];
      double[] var3 = (double[])var0[1];
      double var5 = (Double)var0[0];
      double var1 = (Double)var0[2];
      return Math.clamp((int)((var5 - var3[1]) / var1), 0, var4 - 1);
   }

   private static boolean E(Object[] param0) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast a/H1
      // 012: astore 4
      // 014: dup
      // 015: bipush 3
      // 016: aaload
      // 017: checkcast java/lang/Integer
      // 01a: invokevirtual java/lang/Integer.intValue ()I
      // 01d: istore 3
      // 01e: dup
      // 01f: bipush 2
      // 020: aaload
      // 021: checkcast java/lang/Long
      // 024: invokevirtual java/lang/Long.longValue ()J
      // 027: lstore 1
      // 028: pop
      // 029: getstatic a/sM.a J
      // 02c: lload 1
      // 02d: lxor
      // 02e: lstore 1
      // 02f: lload 1
      // 030: dup2
      // 031: ldc2_w 84578242815603
      // 034: lxor
      // 035: lstore 6
      // 037: pop2
      // 038: ldc2_w 5433656540587220055
      // 03b: lload 1
      // 03c: invokedynamic È (JJ)[I bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: astore 8
      // 043: aload 4
      // 045: aload 8
      // 047: ifnonnull 151
      // 04a: ldc2_w 5432495940900261891
      // 04d: lload 1
      // 04e: lconst_0
      // 04f: lload 1
      // 050: lcmp
      // 051: ifgt 145
      // 054: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: iload 5
      // 05b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 060: checkcast java/lang/Integer
      // 063: aload 4
      // 065: ldc2_w 5432495940900261891
      // 068: lload 1
      // 069: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: iload 3
      // 06f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 074: invokevirtual java/lang/Integer.equals (Ljava/lang/Object;)Z
      // 077: ifeq 13f
      // 07a: goto 087
      // 07d: ldc2_w 5434401106353487217
      // 080: lload 1
      // 081: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: aload 4
      // 089: ldc2_w 5433743813394193188
      // 08c: lload 1
      // 08d: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: aload 4
      // 094: ldc2_w 5432495940900261891
      // 097: lload 1
      // 098: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: iload 5
      // 09f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0a4: checkcast java/lang/Integer
      // 0a7: invokevirtual java/lang/Integer.intValue ()I
      // 0aa: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0af: checkcast java/util/List
      // 0b2: invokeinterface java/util/List.size ()I 1
      // 0b7: istore 9
      // 0b9: aload 4
      // 0bb: ldc2_w 5433923265046749801
      // 0be: lload 1
      // 0bf: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: iload 3
      // 0c5: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0ca: checkcast java/lang/Integer
      // 0cd: invokevirtual java/lang/Integer.intValue ()I
      // 0d0: aload 4
      // 0d2: ldc2_w 5433923265046749801
      // 0d5: lload 1
      // 0d6: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: iload 5
      // 0dd: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0e2: checkcast java/lang/Integer
      // 0e5: invokevirtual java/lang/Integer.intValue ()I
      // 0e8: isub
      // 0e9: iload 9
      // 0eb: invokestatic java/lang/Math.floorMod (II)I
      // 0ee: istore 10
      // 0f0: iload 10
      // 0f2: aload 8
      // 0f4: ifnonnull 13e
      // 0f7: bipush 1
      // 0f8: if_icmpeq 130
      // 0fb: goto 108
      // 0fe: ldc2_w 5434401106353487217
      // 101: lload 1
      // 102: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: iload 10
      // 10a: aload 8
      // 10c: ifnonnull 1bd
      // 10f: goto 11c
      // 112: ldc2_w 5434401106353487217
      // 115: lload 1
      // 116: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: iload 9
      // 11e: bipush 1
      // 11f: isub
      // 120: if_icmpne 13f
      // 123: goto 130
      // 126: ldc2_w 5434401106353487217
      // 129: lload 1
      // 12a: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: bipush 0
      // 131: goto 13e
      // 134: ldc2_w 5434401106353487217
      // 137: lload 1
      // 138: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: ireturn
      // 13f: aload 4
      // 141: ldc2_w 5434162149728598800
      // 144: lload 1
      // 145: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: iload 5
      // 14c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 151: checkcast a/pL
      // 154: aload 4
      // 156: ldc2_w 5433556953714656777
      // 159: lload 1
      // 15a: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: iload 5
      // 161: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 166: checkcast a/pL
      // 169: aload 4
      // 16b: ldc2_w 5434162149728598800
      // 16e: lload 1
      // 16f: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: iload 3
      // 175: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 17a: checkcast a/pL
      // 17d: aload 4
      // 17f: ldc2_w 5433556953714656777
      // 182: lload 1
      // 183: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: iload 3
      // 189: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 18e: checkcast a/pL
      // 191: lload 6
      // 193: bipush 5
      // 194: anewarray 133
      // 197: dup_x2
      // 198: dup_x2
      // 199: pop
      // 19a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19d: bipush 4
      // 19e: swap
      // 19f: aastore
      // 1a0: dup_x1
      // 1a1: swap
      // 1a2: bipush 3
      // 1a3: swap
      // 1a4: aastore
      // 1a5: dup_x1
      // 1a6: swap
      // 1a7: bipush 2
      // 1a8: swap
      // 1a9: aastore
      // 1aa: dup_x1
      // 1ab: swap
      // 1ac: bipush 1
      // 1ad: swap
      // 1ae: aastore
      // 1af: dup_x1
      // 1b0: swap
      // 1b1: bipush 0
      // 1b2: swap
      // 1b3: aastore
      // 1b4: ldc2_w 5432848184321252943
      // 1b7: lload 1
      // 1b8: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: ireturn
      // try (39 -> 60): 61 a/Pl
      // try (101 -> 106): 107 a/Pl
      // try (104 -> 114): 115 a/Pl
      // try (111 -> 123): 124 a/Pl
      // try (119 -> 129): 130 a/Pl
   }

   private static boolean c(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast a/pL
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast a/pL
      // 00e: astore 1
      // 00f: dup
      // 010: bipush 0
      // 011: aaload
      // 012: checkcast a/pL
      // 015: astore 6
      // 017: dup
      // 018: bipush 2
      // 019: aaload
      // 01a: checkcast a/pL
      // 01d: astore 5
      // 01f: dup
      // 020: bipush 4
      // 021: aaload
      // 022: checkcast java/lang/Long
      // 025: invokevirtual java/lang/Long.longValue ()J
      // 028: lstore 3
      // 029: pop
      // 02a: getstatic a/sM.a J
      // 02d: lload 3
      // 02e: lxor
      // 02f: lstore 3
      // 030: lload 3
      // 031: dup2
      // 032: ldc2_w 135012710636994
      // 035: lxor
      // 036: lstore 7
      // 038: dup2
      // 039: ldc2_w 90927869746329
      // 03c: lxor
      // 03d: lstore 9
      // 03f: pop2
      // 040: ldc2_w -9008576839663544892
      // 043: lload 3
      // 044: invokedynamic È (JJ)[I bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: aload 6
      // 04b: aload 1
      // 04c: lload 9
      // 04e: aload 5
      // 050: bipush 4
      // 051: anewarray 133
      // 054: dup_x1
      // 055: swap
      // 056: bipush 3
      // 057: swap
      // 058: aastore
      // 059: dup_x2
      // 05a: dup_x2
      // 05b: pop
      // 05c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05f: bipush 2
      // 060: swap
      // 061: aastore
      // 062: dup_x1
      // 063: swap
      // 064: bipush 1
      // 065: swap
      // 066: aastore
      // 067: dup_x1
      // 068: swap
      // 069: bipush 0
      // 06a: swap
      // 06b: aastore
      // 06c: ldc2_w -9010423400036973916
      // 06f: lload 3
      // 070: invokedynamic È (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: dstore 12
      // 077: aload 6
      // 079: aload 1
      // 07a: lload 9
      // 07c: aload 2
      // 07d: bipush 4
      // 07e: anewarray 133
      // 081: dup_x1
      // 082: swap
      // 083: bipush 3
      // 084: swap
      // 085: aastore
      // 086: dup_x2
      // 087: dup_x2
      // 088: pop
      // 089: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08c: bipush 2
      // 08d: swap
      // 08e: aastore
      // 08f: dup_x1
      // 090: swap
      // 091: bipush 1
      // 092: swap
      // 093: aastore
      // 094: dup_x1
      // 095: swap
      // 096: bipush 0
      // 097: swap
      // 098: aastore
      // 099: ldc2_w -9010423400036973916
      // 09c: lload 3
      // 09d: invokedynamic È (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: dstore 14
      // 0a4: aload 5
      // 0a6: aload 2
      // 0a7: lload 9
      // 0a9: aload 6
      // 0ab: bipush 4
      // 0ac: anewarray 133
      // 0af: dup_x1
      // 0b0: swap
      // 0b1: bipush 3
      // 0b2: swap
      // 0b3: aastore
      // 0b4: dup_x2
      // 0b5: dup_x2
      // 0b6: pop
      // 0b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ba: bipush 2
      // 0bb: swap
      // 0bc: aastore
      // 0bd: dup_x1
      // 0be: swap
      // 0bf: bipush 1
      // 0c0: swap
      // 0c1: aastore
      // 0c2: dup_x1
      // 0c3: swap
      // 0c4: bipush 0
      // 0c5: swap
      // 0c6: aastore
      // 0c7: ldc2_w -9010423400036973916
      // 0ca: lload 3
      // 0cb: invokedynamic È (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: dstore 16
      // 0d2: aload 5
      // 0d4: aload 2
      // 0d5: lload 9
      // 0d7: aload 1
      // 0d8: bipush 4
      // 0d9: anewarray 133
      // 0dc: dup_x1
      // 0dd: swap
      // 0de: bipush 3
      // 0df: swap
      // 0e0: aastore
      // 0e1: dup_x2
      // 0e2: dup_x2
      // 0e3: pop
      // 0e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e7: bipush 2
      // 0e8: swap
      // 0e9: aastore
      // 0ea: dup_x1
      // 0eb: swap
      // 0ec: bipush 1
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: bipush 0
      // 0f2: swap
      // 0f3: aastore
      // 0f4: ldc2_w -9010423400036973916
      // 0f7: lload 3
      // 0f8: invokedynamic È (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: dstore 18
      // 0ff: astore 11
      // 101: dload 12
      // 103: dload 14
      // 105: dmul
      // 106: dconst_0
      // 107: dcmpg
      // 108: aload 11
      // 10a: ifnonnull 18f
      // 10d: ifge 158
      // 110: goto 11d
      // 113: ldc2_w -9008890514915281694
      // 116: lload 3
      // 117: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: dload 16
      // 11f: dload 18
      // 121: dmul
      // 122: dconst_0
      // 123: dcmpg
      // 124: lconst_1
      // 125: lload 3
      // 126: lcmp
      // 127: ifgt 18f
      // 12a: aload 11
      // 12c: ifnonnull 18f
      // 12f: goto 13c
      // 132: ldc2_w -9008890514915281694
      // 135: lload 3
      // 136: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: ifge 158
      // 13f: goto 14c
      // 142: ldc2_w -9008890514915281694
      // 145: lload 3
      // 146: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: bipush 1
      // 14d: ireturn
      // 14e: ldc2_w -9008890514915281694
      // 151: lload 3
      // 152: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: aload 6
      // 15a: lload 7
      // 15c: aload 1
      // 15d: aload 5
      // 15f: dload 12
      // 161: bipush 5
      // 162: anewarray 133
      // 165: dup_x2
      // 166: dup_x2
      // 167: pop
      // 168: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 16b: bipush 4
      // 16c: swap
      // 16d: aastore
      // 16e: dup_x1
      // 16f: swap
      // 170: bipush 3
      // 171: swap
      // 172: aastore
      // 173: dup_x1
      // 174: swap
      // 175: bipush 2
      // 176: swap
      // 177: aastore
      // 178: dup_x2
      // 179: dup_x2
      // 17a: pop
      // 17b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17e: bipush 1
      // 17f: swap
      // 180: aastore
      // 181: dup_x1
      // 182: swap
      // 183: bipush 0
      // 184: swap
      // 185: aastore
      // 186: ldc2_w -9009743245807086861
      // 189: lload 3
      // 18a: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: aload 11
      // 191: ifnonnull 2ae
      // 194: ifne 2ad
      // 197: goto 1a4
      // 19a: ldc2_w -9008890514915281694
      // 19d: lload 3
      // 19e: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: athrow
      // 1a4: aload 6
      // 1a6: lload 7
      // 1a8: aload 1
      // 1a9: aload 2
      // 1aa: dload 14
      // 1ac: bipush 5
      // 1ad: anewarray 133
      // 1b0: dup_x2
      // 1b1: dup_x2
      // 1b2: pop
      // 1b3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b6: bipush 4
      // 1b7: swap
      // 1b8: aastore
      // 1b9: dup_x1
      // 1ba: swap
      // 1bb: bipush 3
      // 1bc: swap
      // 1bd: aastore
      // 1be: dup_x1
      // 1bf: swap
      // 1c0: bipush 2
      // 1c1: swap
      // 1c2: aastore
      // 1c3: dup_x2
      // 1c4: dup_x2
      // 1c5: pop
      // 1c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c9: bipush 1
      // 1ca: swap
      // 1cb: aastore
      // 1cc: dup_x1
      // 1cd: swap
      // 1ce: bipush 0
      // 1cf: swap
      // 1d0: aastore
      // 1d1: ldc2_w -9009743245807086861
      // 1d4: lload 3
      // 1d5: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: aload 11
      // 1dc: ifnonnull 2ae
      // 1df: goto 1ec
      // 1e2: ldc2_w -9008890514915281694
      // 1e5: lload 3
      // 1e6: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: athrow
      // 1ec: ifne 2ad
      // 1ef: goto 1fc
      // 1f2: ldc2_w -9008890514915281694
      // 1f5: lload 3
      // 1f6: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: athrow
      // 1fc: aload 5
      // 1fe: lload 7
      // 200: aload 2
      // 201: aload 6
      // 203: dload 16
      // 205: bipush 5
      // 206: anewarray 133
      // 209: dup_x2
      // 20a: dup_x2
      // 20b: pop
      // 20c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 20f: bipush 4
      // 210: swap
      // 211: aastore
      // 212: dup_x1
      // 213: swap
      // 214: bipush 3
      // 215: swap
      // 216: aastore
      // 217: dup_x1
      // 218: swap
      // 219: bipush 2
      // 21a: swap
      // 21b: aastore
      // 21c: dup_x2
      // 21d: dup_x2
      // 21e: pop
      // 21f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 222: bipush 1
      // 223: swap
      // 224: aastore
      // 225: dup_x1
      // 226: swap
      // 227: bipush 0
      // 228: swap
      // 229: aastore
      // 22a: ldc2_w -9009743245807086861
      // 22d: lload 3
      // 22e: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: aload 11
      // 235: ifnonnull 2ae
      // 238: goto 245
      // 23b: ldc2_w -9008890514915281694
      // 23e: lload 3
      // 23f: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: athrow
      // 245: ifne 2ad
      // 248: goto 255
      // 24b: ldc2_w -9008890514915281694
      // 24e: lload 3
      // 24f: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: athrow
      // 255: aload 5
      // 257: lload 7
      // 259: aload 2
      // 25a: aload 1
      // 25b: dload 18
      // 25d: bipush 5
      // 25e: anewarray 133
      // 261: dup_x2
      // 262: dup_x2
      // 263: pop
      // 264: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 267: bipush 4
      // 268: swap
      // 269: aastore
      // 26a: dup_x1
      // 26b: swap
      // 26c: bipush 3
      // 26d: swap
      // 26e: aastore
      // 26f: dup_x1
      // 270: swap
      // 271: bipush 2
      // 272: swap
      // 273: aastore
      // 274: dup_x2
      // 275: dup_x2
      // 276: pop
      // 277: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27a: bipush 1
      // 27b: swap
      // 27c: aastore
      // 27d: dup_x1
      // 27e: swap
      // 27f: bipush 0
      // 280: swap
      // 281: aastore
      // 282: ldc2_w -9009743245807086861
      // 285: lload 3
      // 286: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: aload 11
      // 28d: ifnonnull 2ae
      // 290: goto 29d
      // 293: ldc2_w -9008890514915281694
      // 296: lload 3
      // 297: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: athrow
      // 29d: ifeq 2b1
      // 2a0: goto 2ad
      // 2a3: ldc2_w -9008890514915281694
      // 2a6: lload 3
      // 2a7: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: athrow
      // 2ad: bipush 1
      // 2ae: goto 2b2
      // 2b1: bipush 0
      // 2b2: ireturn
      // try (174 -> 182): 183 a/Pl
      // try (181 -> 198): 199 a/Pl
      // try (187 -> 204): 205 a/Pl
      // try (203 -> 211): 211 a/Pl
      // try (254 -> 257): 258 a/Pl
      // try (256 -> 303): 304 a/Pl
      // try (262 -> 309): 310 a/Pl
      // try (308 -> 355): 356 a/Pl
      // try (314 -> 361): 362 a/Pl
      // try (360 -> 407): 408 a/Pl
      // try (366 -> 413): 414 a/Pl
   }

   private static boolean h(Object[] param0) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast a/pL
      // 011: astore 1
      // 012: dup
      // 013: bipush 0
      // 014: aaload
      // 015: checkcast a/pL
      // 018: astore 2
      // 019: dup
      // 01a: bipush 4
      // 01b: aaload
      // 01c: checkcast java/lang/Double
      // 01f: invokevirtual java/lang/Double.doubleValue ()D
      // 022: dstore 5
      // 024: pop
      // 025: getstatic a/sM.a J
      // 028: lload 3
      // 029: lxor
      // 02a: lstore 3
      // 02b: ldc2_w 8131548137700190182
      // 02e: lload 3
      // 02f: invokedynamic È (JJ)[I bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: aload 1
      // 035: aload 2
      // 036: ldc2_w 8130324252559003113
      // 039: lload 3
      // 03a: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ldc2_w 8131799903042368011
      // 042: lload 3
      // 043: invokedynamic l (Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: dstore 9
      // 04a: astore 8
      // 04c: dload 9
      // 04e: ldc2_w 1.0E-9
      // 051: dcmpg
      // 052: aload 8
      // 054: ifnonnull 0af
      // 057: ifle 0a1
      // 05a: goto 067
      // 05d: ldc2_w 8132349893101897408
      // 060: lload 3
      // 061: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: dload 5
      // 069: lconst_1
      // 06a: lload 3
      // 06b: lcmp
      // 06c: ifgt 0da
      // 06f: invokestatic java/lang/Math.abs (D)D
      // 072: ldc2_w 1.0E-9
      // 075: dload 9
      // 077: aload 8
      // 079: ifnonnull 0d8
      // 07c: goto 089
      // 07f: ldc2_w 8132349893101897408
      // 082: lload 3
      // 083: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: dmul
      // 08a: lload 3
      // 08b: lconst_0
      // 08c: lcmp
      // 08d: ifle 0d6
      // 090: dcmpl
      // 091: ifle 0b0
      // 094: goto 0a1
      // 097: ldc2_w 8132349893101897408
      // 09a: lload 3
      // 09b: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: bipush 0
      // 0a2: goto 0af
      // 0a5: ldc2_w 8132349893101897408
      // 0a8: lload 3
      // 0a9: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: ireturn
      // 0b0: aload 0
      // 0b1: bipush 3
      // 0b2: aaload
      // 0b3: checkcast a/pL
      // 0b6: aload 2
      // 0b7: ldc2_w 8130324252559003113
      // 0ba: lload 3
      // 0bb: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: aload 1
      // 0c1: aload 2
      // 0c2: ldc2_w 8130324252559003113
      // 0c5: lload 3
      // 0c6: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pL; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ldc2_w 8132189240511936995
      // 0ce: lload 3
      // 0cf: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: dload 9
      // 0d6: dload 9
      // 0d8: dmul
      // 0d9: ddiv
      // 0da: dstore 11
      // 0dc: dload 11
      // 0de: lload 3
      // 0df: lconst_1
      // 0e0: lcmp
      // 0e1: iflt 10c
      // 0e4: aload 8
      // 0e6: ifnonnull 10c
      // 0e9: ldc2_w -1.0E-9
      // 0ec: dcmpl
      // 0ed: ifle 129
      // 0f0: goto 0fd
      // 0f3: ldc2_w 8132349893101897408
      // 0f6: lload 3
      // 0f7: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: dload 11
      // 0ff: goto 10c
      // 102: ldc2_w 8132349893101897408
      // 105: lload 3
      // 106: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: ldc2_w 1.000000001
      // 10f: dcmpg
      // 110: aload 8
      // 112: ifnonnull 126
      // 115: ifge 129
      // 118: goto 125
      // 11b: ldc2_w 8132349893101897408
      // 11e: lload 3
      // 11f: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/sM.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: bipush 1
      // 126: goto 12a
      // 129: bipush 0
      // 12a: ireturn
      // try (41 -> 47): 48 a/Pl
      // try (46 -> 62): 63 a/Pl
      // try (52 -> 74): 75 a/Pl
      // try (67 -> 80): 81 a/Pl
      // try (107 -> 117): 118 a/Pl
      // try (114 -> 123): 124 a/Pl
      // try (128 -> 133): 134 a/Pl
   }

   private static double E(Object[] var0) {
      long var1 = (Long)var0[2];
      pL var4 = (pL)var0[0];
      var1 = a ^ var1;
      return b<"l">(b<"l">((pL)var0[1], var4, 8182933513910996146L, var1), b<"l">((pL)var0[3], var4, 8182933513910996146L, var1), 8178940061475464195L, var1);
   }

   static {
      long var11 = a ^ 127523577084882L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "äö[]\u000f¨u\u0091Ø\\|sý*L\r";
      int var5 = "äö[]\u000f¨u\u0091Ø\\|sý*L\r".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     b = var6;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "çE\u000f\u0011\u00ad~\u0007 çÚ)\u0098ç÷\u0016s";
                  var5 = "çE\u000f\u0011\u00ad~\u0007 çÚ)\u0098ç÷\u0016s".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 845;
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
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/sM", var15);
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
         throw new RuntimeException("a/sM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 19;
         case 1 -> 15;
         case 2 -> 31;
         case 3 -> 11;
         case 4 -> 38;
         case 5 -> 1;
         case 6 -> 28;
         case 7 -> 56;
         case 8 -> 41;
         case 9 -> 57;
         case 10 -> 37;
         case 11 -> 58;
         case 12 -> 48;
         case 13 -> 52;
         case 14 -> 4;
         case 15 -> 6;
         case 16 -> 54;
         case 17 -> 36;
         case 18 -> 29;
         case 19 -> 32;
         case 20 -> 20;
         case 21 -> 23;
         case 22 -> 40;
         case 23 -> 35;
         case 24 -> 39;
         case 25 -> 22;
         case 26 -> 24;
         case 27 -> 30;
         case 28 -> 61;
         case 29 -> 60;
         case 30 -> 55;
         case 31 -> 13;
         case 32 -> 27;
         case 33 -> 51;
         case 34 -> 17;
         case 35 -> 46;
         case 36 -> 16;
         case 37 -> 12;
         case 38 -> 2;
         case 39 -> 21;
         case 40 -> 59;
         case 41 -> 33;
         case 42 -> 8;
         case 43 -> 18;
         case 44 -> 53;
         case 45 -> 34;
         case 46 -> 63;
         case 47 -> 44;
         case 48 -> 45;
         case 49 -> 5;
         case 50 -> 42;
         case 51 -> 47;
         case 52 -> 9;
         case 53 -> 62;
         case 54 -> 50;
         case 55 -> 43;
         case 56 -> 10;
         case 57 -> 0;
         case 58 -> 14;
         case 59 -> 7;
         case 60 -> 26;
         case 61 -> 49;
         case 62 -> 25;
         default -> 3;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "B@j3";
      f[1] = "SO(\nR}MG2E0aJZ";
      f[2] = "D\u0017;t";
      f[3] = "Bz4\u007f\u0005A7Z?p\u0014\u000eVT4{\u0010T\"";
      f[4] = boolean.class;
      g[4] = "java/lang/Boolean";
      f[5] = "gb} ";
      f[6] = "x\u0000V\u0011";
      f[7] = "_<";
      f[8] = "Df@~\\r1FKqM=PH@zIg$";
      f[9] = "\u0019\u0011kb3$y";
      f[10] = "W@\u0013\u00008\u007f\"`\u0018\u000f)0Cn\u0013\u0004-j7";
      f[11] = "ph";
      f[12] = "\u001fD*\fcgjd!\u0003r(\u000bj*\bvr\u007f";
      f[13] = "+\u001d{1!M^=p>0\u0002?3{54XK";
      f[14] = int.class;
      g[14] = "java/lang/Integer";
      f[15] = ">6/\u0003";
      f[16] = double.class;
      g[16] = "java/lang/Double";
      f[17] = "-\u0012\u000fR\u0007{X2\u0004]\u001649<\u000fV\u0012nM";
      f[18] = "\u0002\u0018Tj>\tw8_e/F\u00166Tn+\u001cb";
      f[19] = "xX`\u0014t\u0013\rxk\u001be\\lv`\u0010a\u0006\u0018";
      f[20] = ":;JAu\u0018O\u001bANdW.\u0015JE`\rZ";
      f[21] = "In35\u0005vBa\"zdxIj& ";
      f[22] = "<6\u001f\n'F<xD\nCe\u0005)\u001eGyYt9\u0016\u0012x(o(F\u0000x\u0011}}ZIC";
      f[23] = "`Dxw%\u0016dBe\u001cw6\tAy\"e\u00153\u001fd',n";
      f[24] = "r*J\u000b\u0013>v,W`A6\u001b/K^S=!qV[\u001aF";
      f[25] = " ,a0z\\ b:0\u001es\u00193`}$Ch#h(%2&/2 e_t1c \u001e";
      f[26] = "\"q\b\u000f\u0012\"\"?S\u000fv\u0001\u001bn\tBL=j~\u0001\u0017ML ;\u000b\u0002\u000f-+;\u0001\u0014v";
      f[27] = ")a\u0006cq%)/]c\u00152\u0010~\u0007./:an\u000f{.Kyy\u0002)q/ic^o\u0015";
      f[28] = "I_3x5SMCsoUV L6\u007f-XKH*?:8JI-xn\u0001X\u001c11U";
      f[29] = "5V<I\u0018\u00115\u0018gI|\u0014\fI=\u0004F\u000e}Y5QG\u007f7\u001c?D\u0005\u001e<\u001c5R|";
      f[30] = "\u000f\u0012\u000e4\u0010[\u000b\u000eN#psf\u0001\u000b3\bP\r\u0005\u0017s\u001f0\u000f\u0012\u000e4\u0010[\u000b\u000eN#p";
      f[31] = "a$\u0003_\u001d5ajX_y;X;\u0002\u0012C*)+\nGB[cn\u0000R\u0000:hn\nDy";
      f[32] = "BD\u0004j\u0018JFB\u0019\u0001J\u007f+A\u0005?XI\u0011\u001f\u0018:\u00112";
      f[33] = "rTv(3\u001avH6?S\u0015\u001bGs/+\u0011pCoo<qqBh(hHc\u0017taS";
      f[34] = "q[;4C\fuG{##\u0019%!. B\u001f#\u0018<u^V\u0018";
      f[35] = "8\u0010^9\u000bh8^\u00059oo\u0001Y\u00025^om[\u0018,\u001f\u0006:\u0006\u0018z\u0006j8\u001c\u0001;o";
      f[36] = "=e\u0001\u000b\u000fQ=+Z\u000bkd\u0004z\u0000FQNuj\b\u0013P?m}\u0005A\u000f[}gY\u0007k";
      f[37] = "86\u0005z{\u0010<*Em\u001b<Q%\u0000}c\u001b:!\u001c=t{; \u001bz B)u\u00073\u001b";
      f[38] = "I\u0016_\r\u001eoIX\u0004\rz{p\t^@@p\u0001\u0019V\u0015A\u0001N\u001cY\u0002By\u0012\u001e\u001f\u0013z";
      f[39] = "5!#KV\u001c5oxK20\f>\"\u0006\b\u0003}.*S\tr7k FK\u0013<k*P2";
      f[40] = "\u001fc\u001befjXiH$\rt#o\u001bp}f]h\u0012,j\u0004";
      f[41] = "F@D=DrB\\\u0004*$gc:Q)Ea\u0014\u0003C|Y(/";
      f[42] = "YD1# F]B,Hrp0A0v`E\n\u001f-s)>";
      f[43] = "d4\u0005b;E`(Eu[P\r$\u0016{#\u001546Cgj.";
      f[44] = "N\r\u0015@.'J\u000b\b+|\u0006'\b\u0014\u0015n$\u001dV\t\u0010'_";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, sM.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  f[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(1497235182985134L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(1497235182985134L, 0L);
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
                  f[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(1497235182985134L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != '$' && var8 != 217 && var8 != 'u' && var8 != 208) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 200) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == '$') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'u') {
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
         throw new RuntimeException("a/sM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
