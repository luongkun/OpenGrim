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

class CEV {
   private final List<Cj> S;
   private final double E;
   private final double A;
   private final double N;
   private final int Z;
   private static final long a = odd.pS(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[27];
   private static final String[] f = new String[27];

   private CEV(CEP var1, long var2, int var4) {
      var2 = a ^ var2;
      super();
      this.S = b<"B">(var1, 8786463151985268469L, var2);
      this.E = b<"B">(var1, 8785558137979103772L, var2);
      this.A = b<"B">(var1, 8786115183955513875L, var2);
      this.N = b<"B">(var1, 8784785166995143820L, var2);
      this.Z = var4;
   }

   private static int O(Object[] var0) {
      long var1 = (Long)var0[1];
      CEP var3 = (CEP)var0[0];
      var1 = a ^ var1;
      long var4 = var1 ^ 130041565058978L;
      AY[] var10000 = b<"ã">(608668919582024734L, var1);
      int var7 = 1;
      List var8 = b<"B">(var3, 608984471046809449L, var1);
      int var9 = 0;
      AY[] var6 = var10000;

      while (true) {
         if (var9 < var8.size()) {
            var10000 = var6;
            if (var1 >= 1L) {
               if (var6 == null) {
                  break;
               }

               var7 = a<"q">(16647, 5280825071393584697L ^ var1) * var7
                  + b<"ã">(new Object[]{var4, b<"B">((Cj)var8.get(var9), 608928960598037797L, var1)}, 608096169011126113L, var1);
               var10000 = var6;
               var7 = a<"q">(16647, 5280825071393584697L ^ var1) * var7
                  + b<"B">(b<"B">((Cj)var8.get(var9), 608022790680636987L, var1), 609078612934211117L, var1);
               var9++;
            }

            if (var10000 != null) {
               continue;
            }
         }

         int var14 = a<"q">(16647, 5280825071393584697L ^ var1) * var7;
         if (var1 < 1L) {
            return var14 + Double.hashCode(b<"B">(var3, 609558361020615952L, var1));
         }

         var7 = var14 + Double.hashCode(b<"B">(var3, 608222470852582272L, var1));
         var7 = a<"q">(16647, 5280825071393584697L ^ var1) * var7 + Double.hashCode(b<"B">(var3, 608769610485392271L, var1));
         break;
      }

      return a<"q">(16647, 5280825071393584697L ^ var1) * var7 + Double.hashCode(b<"B">(var3, 609558361020615952L, var1));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private static int J(Object[] var0) {
      CharSequence var3 = (CharSequence)var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      AY[] var4 = b<"ã">(-3190451132490432555L, var1);

      label52: {
         byte var10000;
         label47: {
            try {
               var10000 = var3 instanceof String;
               if (var4 == null) {
                  break label47;
               }

               if (var10000 != 0) {
                  break label52;
               }
            } catch (Pl var7) {
               throw b<"ã">(var7, -3190410426199721879L, var1);
            }

            var10000 = 0;
         }

         int var9 = var10000;
         int var6 = 0;

         label37:
         while (true) {
            if (var6 < var3.length()) {
               var10000 = 16647;
               if (var1 > 0L) {
                  var10000 = a<"q">(16647, 5280772780383530482L ^ var1);
                  if (var4 == null) {
                     break;
                  }

                  var10000 = var10000 * var9 + var3.charAt(var6);
               }

               var9 = var10000;
               var6++;
               if (var4 != null) {
                  continue;
               }
            }

            while (var1 < 0L) {
               var6++;
               if (var4 != null) {
                  continue label37;
               }
            }

            var10000 = var9;
            break;
         }

         return var10000;
      }

      String var5 = (String)var3;
      return var5.hashCode();
   }

   private static boolean K(Object[] param0) {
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
      // 004: checkcast java/lang/CharSequence
      // 007: astore 3
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 1
      // 012: dup
      // 013: bipush 1
      // 014: aaload
      // 015: checkcast java/lang/CharSequence
      // 018: astore 4
      // 01a: pop
      // 01b: getstatic a/CEV.a J
      // 01e: lload 1
      // 01f: lxor
      // 020: lstore 1
      // 021: ldc2_w -1175943936861797438
      // 024: lload 1
      // 025: invokedynamic ã (JJ)[La/AY; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: astore 5
      // 02c: aload 3
      // 02d: instanceof java/lang/String
      // 030: dup
      // 031: istore 8
      // 033: aload 5
      // 035: ifnull 084
      // 038: ifeq 067
      // 03b: goto 048
      // 03e: ldc2_w -1175885629794843522
      // 041: lload 1
      // 042: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: iload 8
      // 04a: sipush 814
      // 04d: ldc2_w 5054505984072356800
      // 050: lload 1
      // 051: ldc2_w 3077976562926337078
      // 054: lcmp
      // 055: ifgt 071
      // 058: lload 1
      // 059: lxor
      // 05a: invokedynamic q (IJ)I bsm=a/CEV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: ixor
      // 060: istore 9
      // 062: aload 5
      // 064: ifnonnull 1ab
      // 067: iload 8
      // 069: sipush 1184
      // 06c: ldc2_w 392473255219401807
      // 06f: lload 1
      // 070: lxor
      // 071: invokedynamic q (IJ)I bsm=a/CEV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ixor
      // 077: goto 084
      // 07a: ldc2_w -1175885629794843522
      // 07d: lload 1
      // 07e: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: istore 9
      // 086: aload 5
      // 088: ifnonnull 1ab
      // 08b: aload 4
      // 08d: instanceof java/lang/String
      // 090: aload 5
      // 092: ifnull 0f0
      // 095: lload 1
      // 096: ldc2_w -7579463436523117291
      // 099: lcmp
      // 09a: ifle 1be
      // 09d: goto 0aa
      // 0a0: ldc2_w -1175885629794843522
      // 0a3: lload 1
      // 0a4: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: dup
      // 0ab: lload 1
      // 0ac: lconst_1
      // 0ad: lcmp
      // 0ae: ifle 0e2
      // 0b1: istore 8
      // 0b3: ifeq 0d3
      // 0b6: iload 8
      // 0b8: sipush 3249
      // 0bb: ldc2_w 8295677675582987353
      // 0be: lload 1
      // 0bf: lxor
      // 0c0: invokedynamic q (IJ)I bsm=a/CEV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: lload 1
      // 0c6: lconst_1
      // 0c7: lcmp
      // 0c8: ifle 1bd
      // 0cb: ixor
      // 0cc: istore 9
      // 0ce: aload 5
      // 0d0: ifnonnull 1ab
      // 0d3: iload 8
      // 0d5: sipush 25623
      // 0d8: ldc2_w 8904632248657409275
      // 0db: lload 1
      // 0dc: lxor
      // 0dd: invokedynamic q (IJ)I bsm=a/CEV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ixor
      // 0e3: goto 0f0
      // 0e6: ldc2_w -1175885629794843522
      // 0e9: lload 1
      // 0ea: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: athrow
      // 0f0: istore 9
      // 0f2: lload 1
      // 0f3: lconst_1
      // 0f4: lcmp
      // 0f5: iflt 0fd
      // 0f8: aload 5
      // 0fa: ifnonnull 1ab
      // 0fd: aload 3
      // 0fe: aload 4
      // 100: invokeinterface java/lang/CharSequence.equals (Ljava/lang/Object;)Z 2
      // 105: ireturn
      // 106: ldc2_w -1175885629794843522
      // 109: lload 1
      // 10a: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 3
      // 111: invokeinterface java/lang/CharSequence.length ()I 1
      // 116: istore 6
      // 118: iload 6
      // 11a: aload 5
      // 11c: ifnull 143
      // 11f: aload 4
      // 121: invokeinterface java/lang/CharSequence.length ()I 1
      // 126: if_icmpeq 142
      // 129: goto 136
      // 12c: ldc2_w -1175885629794843522
      // 12f: lload 1
      // 130: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: bipush 0
      // 137: ireturn
      // 138: ldc2_w -1175885629794843522
      // 13b: lload 1
      // 13c: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: athrow
      // 142: bipush 0
      // 143: istore 7
      // 145: iload 7
      // 147: iload 6
      // 149: if_icmpge 1a1
      // 14c: aload 3
      // 14d: iload 7
      // 14f: invokeinterface java/lang/CharSequence.charAt (I)C 2
      // 154: aload 5
      // 156: lload 1
      // 157: lconst_1
      // 158: lcmp
      // 159: ifle 161
      // 15c: ifnull 1aa
      // 15f: aload 5
      // 161: ifnull 198
      // 164: goto 171
      // 167: ldc2_w -1175885629794843522
      // 16a: lload 1
      // 16b: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: aload 4
      // 173: iload 7
      // 175: invokeinterface java/lang/CharSequence.charAt (I)C 2
      // 17a: if_icmpeq 199
      // 17d: goto 18a
      // 180: ldc2_w -1175885629794843522
      // 183: lload 1
      // 184: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: bipush 0
      // 18b: goto 198
      // 18e: ldc2_w -1175885629794843522
      // 191: lload 1
      // 192: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: ireturn
      // 199: iinc 7 1
      // 19c: aload 5
      // 19e: ifnonnull 145
      // 1a1: lload 1
      // 1a2: ldc2_w -813621566028062632
      // 1a5: lcmp
      // 1a6: iflt 14c
      // 1a9: bipush 1
      // 1aa: ireturn
      // 1ab: iload 9
      // 1ad: iload 8
      // 1af: ixor
      // 1b0: sipush 3249
      // 1b3: ldc2_w 8295677675582987353
      // 1b6: lload 1
      // 1b7: lxor
      // 1b8: invokedynamic q (IJ)I bsm=a/CEV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: ixor
      // 1be: tableswitch 30 0 3 -193 -174 -174 -307
      // 1dc: aconst_null
      // 1dd: athrow
      // try (30 -> 33): 34 a/Pl
      // try (50 -> 59): 60 a/Pl
      // try (65 -> 71): 76 a/Pl
      // try (99 -> 108): 109 a/Pl
      // try (118 -> 124): 124 a/Pl
      // try (131 -> 137): 138 a/Pl
      // try (134 -> 144): 144 a/Pl
      // try (153 -> 164): 165 a/Pl
      // try (162 -> 173): 174 a/Pl
      // try (169 -> 179): 180 a/Pl
   }

   private boolean Q(Object[] param1) {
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
      // 00e: checkcast a/CEP
      // 011: astore 2
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Integer
      // 018: invokevirtual java/lang/Integer.intValue ()I
      // 01b: istore 5
      // 01d: pop
      // 01e: getstatic a/CEV.a J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: lload 3
      // 025: dup2
      // 026: ldc2_w 69372366258132
      // 029: lxor
      // 02a: lstore 6
      // 02c: pop2
      // 02d: ldc2_w -2588676067555659649
      // 030: lload 3
      // 031: invokedynamic ã (JJ)[La/AY; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: astore 8
      // 038: aload 0
      // 039: getfield a/CEV.Z I
      // 03c: iload 5
      // 03e: swap
      // 03f: dup_x1
      // 040: istore 12
      // 042: aload 8
      // 044: ifnull 090
      // 047: if_icmpne 074
      // 04a: goto 057
      // 04d: ldc2_w -2588598009410766909
      // 050: lload 3
      // 051: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: iload 12
      // 059: sipush 24799
      // 05c: ldc2_w 3883728688101999497
      // 05f: lload 3
      // 060: lconst_0
      // 061: lload 3
      // 062: lcmp
      // 063: ifgt 07d
      // 066: lxor
      // 067: invokedynamic q (IJ)I bsm=a/CEV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ixor
      // 06d: istore 13
      // 06f: aload 8
      // 071: ifnonnull 2f3
      // 074: iload 12
      // 076: sipush 15055
      // 079: ldc2_w 2012333226381613471
      // 07c: lload 3
      // 07d: lxor
      // 07e: invokedynamic q (IJ)I bsm=a/CEV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: goto 090
      // 086: ldc2_w -2588598009410766909
      // 089: lload 3
      // 08a: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: ixor
      // 091: istore 13
      // 093: aload 8
      // 095: ifnonnull 2f3
      // 098: aload 0
      // 099: getfield a/CEV.E D
      // 09c: aload 2
      // 09d: ldc2_w -2589122413541208095
      // 0a0: lload 3
      // 0a1: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: invokestatic java/lang/Double.compare (DD)I
      // 0a9: dup
      // 0aa: aload 8
      // 0ac: ifnull 106
      // 0af: lconst_0
      // 0b0: lload 3
      // 0b1: lcmp
      // 0b2: ifge 305
      // 0b5: goto 0c2
      // 0b8: ldc2_w -2588598009410766909
      // 0bb: lload 3
      // 0bc: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: istore 12
      // 0c4: lload 3
      // 0c5: lconst_0
      // 0c6: lcmp
      // 0c7: iflt 0ec
      // 0ca: ifne 0ea
      // 0cd: iload 12
      // 0cf: sipush 26726
      // 0d2: ldc2_w 6486333758965009201
      // 0d5: lload 3
      // 0d6: lxor
      // 0d7: lload 3
      // 0d8: lconst_0
      // 0d9: lcmp
      // 0da: iflt 300
      // 0dd: invokedynamic q (IJ)I bsm=a/CEV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ixor
      // 0e3: istore 13
      // 0e5: aload 8
      // 0e7: ifnonnull 2f3
      // 0ea: iload 12
      // 0ec: sipush 4798
      // 0ef: ldc2_w 633335516679844320
      // 0f2: lload 3
      // 0f3: lxor
      // 0f4: invokedynamic q (IJ)I bsm=a/CEV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: goto 106
      // 0fc: ldc2_w -2588598009410766909
      // 0ff: lload 3
      // 100: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: ixor
      // 107: lconst_0
      // 108: lload 3
      // 109: lcmp
      // 10a: ifge 306
      // 10d: istore 13
      // 10f: aload 8
      // 111: ifnonnull 2f3
      // 114: aload 0
      // 115: getfield a/CEV.A D
      // 118: aload 2
      // 119: ldc2_w -2588574450349557778
      // 11c: lload 3
      // 11d: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: invokestatic java/lang/Double.compare (DD)I
      // 125: aload 8
      // 127: ifnull 209
      // 12a: lload 3
      // 12b: lconst_1
      // 12c: lcmp
      // 12d: ifle 209
      // 130: goto 13d
      // 133: ldc2_w -2588598009410766909
      // 136: lload 3
      // 137: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: ifne 208
      // 140: goto 14d
      // 143: ldc2_w -2588598009410766909
      // 146: lload 3
      // 147: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: aload 0
      // 14e: getfield a/CEV.N D
      // 151: aload 2
      // 152: ldc2_w -2588206506716751503
      // 155: lload 3
      // 156: invokedynamic B (Ljava/lang/Object;JJ)D bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: invokestatic java/lang/Double.compare (DD)I
      // 15e: aload 8
      // 160: ifnull 209
      // 163: goto 170
      // 166: ldc2_w -2588598009410766909
      // 169: lload 3
      // 16a: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: athrow
      // 170: ifne 208
      // 173: goto 180
      // 176: ldc2_w -2588598009410766909
      // 179: lload 3
      // 17a: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: aload 0
      // 181: getfield a/CEV.S Ljava/util/List;
      // 184: invokeinterface java/util/List.size ()I 1
      // 189: lload 3
      // 18a: lconst_0
      // 18b: lcmp
      // 18c: iflt 1f9
      // 18f: aload 2
      // 190: ldc2_w -2588780495484308728
      // 193: lload 3
      // 194: invokedynamic B (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: invokeinterface java/util/List.size ()I 1
      // 19e: aload 8
      // 1a0: ifnull 1f8
      // 1a3: goto 1b0
      // 1a6: ldc2_w -2588598009410766909
      // 1a9: lload 3
      // 1aa: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: swap
      // 1b1: lconst_0
      // 1b2: lload 3
      // 1b3: lcmp
      // 1b4: ifgt 1eb
      // 1b7: dup_x1
      // 1b8: istore 12
      // 1ba: if_icmpeq 1dc
      // 1bd: iload 12
      // 1bf: sipush 2748
      // 1c2: ldc2_w 4606128186113599976
      // 1c5: lload 3
      // 1c6: lxor
      // 1c7: invokedynamic q (IJ)I bsm=a/CEV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: ldc2_w -3489207141383070557
      // 1cf: lload 3
      // 1d0: lcmp
      // 1d1: ifgt 305
      // 1d4: ixor
      // 1d5: istore 13
      // 1d7: aload 8
      // 1d9: ifnonnull 2f3
      // 1dc: iload 12
      // 1de: sipush 28295
      // 1e1: ldc2_w 3106197778864262618
      // 1e4: lload 3
      // 1e5: lxor
      // 1e6: invokedynamic q (IJ)I bsm=a/CEV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: goto 1f8
      // 1ee: ldc2_w -2588598009410766909
      // 1f1: lload 3
      // 1f2: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: ixor
      // 1f9: ldc2_w -6471002330310031793
      // 1fc: lload 3
      // 1fd: lcmp
      // 1fe: ifge 306
      // 201: istore 13
      // 203: aload 8
      // 205: ifnonnull 2f3
      // 208: bipush 0
      // 209: ireturn
      // 20a: bipush 0
      // 20b: istore 9
      // 20d: iload 9
      // 20f: aload 0
      // 210: getfield a/CEV.S Ljava/util/List;
      // 213: invokeinterface java/util/List.size ()I 1
      // 218: if_icmpge 2f1
      // 21b: aload 0
      // 21c: getfield a/CEV.S Ljava/util/List;
      // 21f: iload 9
      // 221: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 226: checkcast a/Cj
      // 229: astore 10
      // 22b: aload 2
      // 22c: ldc2_w -2588780495484308728
      // 22f: lload 3
      // 230: invokedynamic B (Ljava/lang/Object;JJ)Ljava/util/List; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: iload 9
      // 237: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 23c: checkcast a/Cj
      // 23f: astore 11
      // 241: aload 10
      // 243: ldc2_w -2588980080307928764
      // 246: lload 3
      // 247: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: aload 11
      // 24e: ldc2_w -2588980080307928764
      // 251: lload 3
      // 252: invokedynamic B (Ljava/lang/Object;JJ)Ljava/lang/CharSequence; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: lload 6
      // 259: bipush 3
      // 25a: anewarray 4
      // 25d: dup_x2
      // 25e: dup_x2
      // 25f: pop
      // 260: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 263: bipush 2
      // 264: swap
      // 265: aastore
      // 266: dup_x1
      // 267: swap
      // 268: bipush 1
      // 269: swap
      // 26a: aastore
      // 26b: dup_x1
      // 26c: swap
      // 26d: bipush 0
      // 26e: swap
      // 26f: aastore
      // 270: ldc2_w -2588893401891305074
      // 273: lload 3
      // 274: invokedynamic ã (Ljava/lang/Object;JJ)Z bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: aload 8
      // 27b: lload 3
      // 27c: lconst_1
      // 27d: lcmp
      // 27e: iflt 286
      // 281: ifnull 2f2
      // 284: aload 8
      // 286: ifnull 2e8
      // 289: goto 296
      // 28c: ldc2_w -2588598009410766909
      // 28f: lload 3
      // 290: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: athrow
      // 296: ifeq 2e7
      // 299: goto 2a6
      // 29c: ldc2_w -2588598009410766909
      // 29f: lload 3
      // 2a0: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: athrow
      // 2a6: aload 10
      // 2a8: ldc2_w -2589182220260885926
      // 2ab: lload 3
      // 2ac: invokedynamic B (Ljava/lang/Object;JJ)La/CFp; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: aload 11
      // 2b3: ldc2_w -2589182220260885926
      // 2b6: lload 3
      // 2b7: invokedynamic B (Ljava/lang/Object;JJ)La/CFp; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: ldc2_w -2588475527666782635
      // 2bf: lload 3
      // 2c0: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: aload 8
      // 2c7: ifnull 2e8
      // 2ca: goto 2d7
      // 2cd: ldc2_w -2588598009410766909
      // 2d0: lload 3
      // 2d1: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: athrow
      // 2d7: ifne 2e9
      // 2da: goto 2e7
      // 2dd: ldc2_w -2588598009410766909
      // 2e0: lload 3
      // 2e1: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/CEV.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: athrow
      // 2e7: bipush 0
      // 2e8: ireturn
      // 2e9: iinc 9 1
      // 2ec: aload 8
      // 2ee: ifnonnull 20d
      // 2f1: bipush 1
      // 2f2: ireturn
      // 2f3: iload 13
      // 2f5: iload 12
      // 2f7: ixor
      // 2f8: sipush 15055
      // 2fb: ldc2_w 2012333226381613471
      // 2fe: lload 3
      // 2ff: lxor
      // 300: invokedynamic q (IJ)I bsm=a/CEV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: ixor
      // 306: tableswitch 38 0 5 -254 -498 -254 -622 -252 -254
      // 32c: aconst_null
      // 32d: athrow
      // try (39 -> 42): 43 a/Pl
      // try (59 -> 67): 68 a/Pl
      // try (74 -> 86): 91 a/Pl
      // try (113 -> 121): 122 a/Pl
      // try (132 -> 143): 148 a/Pl
      // try (134 -> 153): 154 a/Pl
      // try (152 -> 167): 168 a/Pl
      // try (158 -> 173): 174 a/Pl
      // try (172 -> 192): 193 a/Pl
      // try (217 -> 225): 226 a/Pl
      // try (261 -> 300): 301 a/Pl
      // try (298 -> 306): 307 a/Pl
      // try (305 -> 324): 325 a/Pl
      // try (311 -> 330): 331 a/Pl
   }

   static {
      a();
      long var0 = a ^ 139041549478439L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[11];
      int var5 = 0;
      String var6 = "g\u009e?ÿ³µáËqÖ\\\téX\u001bÑ\r$öÌ¥\u00049¼ë\u0017ª.\u0000ç}ðüCX@\u009f\u009eíÐ\r\u0094\rï\u0094]\u0018Æk'P`æã\u0084®0¢ÿCªäö ´I²ó\u0001££ì";
      int var7 = "g\u009e?ÿ³µáËqÖ\\\téX\u001bÑ\r$öÌ¥\u00049¼ë\u0017ª.\u0000ç}ðüCX@\u009f\u009eíÐ\r\u0094\rï\u0094]\u0018Æk'P`æã\u0084®0¢ÿCªäö ´I²ó\u0001££ì"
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
                     b = var8;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u001bh\u0087Þ\u0088k\u0098³æ©\u0089Ã¹©þ:";
                  var7 = "\u001bh\u0087Þ\u0088k\u0098³æ©\u0089Ã¹©þ:".length();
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

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32576;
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
         throw new RuntimeException("a/CEV", var15);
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
         throw new RuntimeException("a/CEV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 19;
         case 1 -> 61;
         case 2 -> 2;
         case 3 -> 32;
         case 4 -> 7;
         case 5 -> 48;
         case 6 -> 54;
         case 7 -> 47;
         case 8 -> 17;
         case 9 -> 52;
         case 10 -> 58;
         case 11 -> 36;
         case 12 -> 45;
         case 13 -> 39;
         case 14 -> 50;
         case 15 -> 42;
         case 16 -> 12;
         case 17 -> 11;
         case 18 -> 30;
         case 19 -> 1;
         case 20 -> 0;
         case 21 -> 13;
         case 22 -> 9;
         case 23 -> 27;
         case 24 -> 40;
         case 25 -> 38;
         case 26 -> 46;
         case 27 -> 21;
         case 28 -> 18;
         case 29 -> 28;
         case 30 -> 56;
         case 31 -> 14;
         case 32 -> 10;
         case 33 -> 41;
         case 34 -> 33;
         case 35 -> 16;
         case 36 -> 57;
         case 37 -> 6;
         case 38 -> 5;
         case 39 -> 51;
         case 40 -> 63;
         case 41 -> 59;
         case 42 -> 20;
         case 43 -> 25;
         case 44 -> 29;
         case 45 -> 22;
         case 46 -> 8;
         case 47 -> 62;
         case 48 -> 23;
         case 49 -> 3;
         case 50 -> 37;
         case 51 -> 26;
         case 52 -> 24;
         case 53 -> 60;
         case 54 -> 44;
         case 55 -> 34;
         case 56 -> 4;
         case 57 -> 35;
         case 58 -> 31;
         case 59 -> 43;
         case 60 -> 55;
         case 61 -> 15;
         case 62 -> 53;
         default -> 49;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      e[0] = "+\u00182!a";
      e[1] = double.class;
      f[1] = "java/lang/Double";
      e[2] = "Fr*A\u00029Xz0\u000e`%_g";
      e[3] = "\u0018dbC";
      e[4] = "PxRb6~0";
      e[5] = "^\u0000\u0014\t";
      e[6] = "m\u0017\u0007:r1f\u0018\u0016u\u001f5f\u0004\">-(b\u0018\u0012>";
      e[7] = "&S}\u001f&";
      e[8] = int.class;
      f[8] = "java/lang/Integer";
      e[9] = "@\r4lm";
      e[10] = "_c]\u007f&B*CVp7\rKM]{3W?";
      e[11] = "5\u0012t\u0005";
      e[12] = "3\u0012tZ]\u0004F2\u007fULK'<t^H\u0011S";
      e[13] = boolean.class;
      f[13] = "java/lang/Boolean";
      e[14] = "\u0019|1Y\b3\u0012s \u0016i=\u0019x$L";
      e[15] = "`k]s\u0017 djNL!\u0019\u00012\u0013s\u0015 ~mL%\u001d_";
      e[16] = "l\u0001vUK ;\u001d B0\fV]8\u000fPx6\u001b4\u0000Q@";
      e[17] = "(\u001ftm39*\fv6_5\u0016Lx,d3i\u0002().\\&M4j0#h\u001d1 _";
      e[18] = "Q]vh/\u0012U\\eW\u0019?0\u00048h-\u0012O[g>%m";
      e[19] = "Y\u0002I\u000bz\u0018\u000fQRREN\u001d@R\b>#UAK\u0002#[\u001eV\u0005\nE\u0012[VDV*B\t^Xl";
      e[20] = "\u000f\u0014irz\u0013F\u0002(d\u0000Cpm$rgKU\u0017\u007frqD4";
      e[21] = "@\b ~DcB\u001b\"%(E~[c8UeNW}/\u0014\u0006OTv=\u0012i\u001f\u0006~!(";
      e[22] = "ldx]Eb:7c\u0004z98 jq\u001d5<[7BB>09o\u0005\u00193Q";
      e[23] = "],\u0004=_\u0003Y-\u0017\u0002^\u0013<u\u001ekX\u001cE7\n;V|";
      e[24] = ")Db\u001b\u00157+W`@y\u0010\u0017\u0017!]\u00041'\u001b?JER*_g@\u00180r\u0018<My";
      e[25] = "ltNv2s%b\u000f`H\u0003\u0013\r\u0002\":.h6Tq!wW";
      e[26] = "K!\f]}\u0017O \u001fbK\u0010*xB]\u007f\u0017U'\u001d\u000bwh";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, CEV.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(998471900470127L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(998471900470127L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(998471900470127L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'y' && var8 != 'z' && var8 != 206 && var8 != 'm') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'B') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 227) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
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
         throw new RuntimeException("a/CEV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
