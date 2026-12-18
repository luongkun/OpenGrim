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

public class ge {
   private static final int k;
   private final Sj B = new Sj();
   private final Sj e = new Sj();
   private final Hp V = new Hp();
   private static final long a = odd.OG(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   public void v(KN param1, Po param2, RN param3, float param4, float param5, float param6, float param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ge.a J
      // 003: ldc2_w 4199047192679
      // 006: lxor
      // 007: lstore 8
      // 009: lload 8
      // 00b: dup2
      // 00c: ldc2_w 19728699881510
      // 00f: lxor
      // 010: lstore 10
      // 012: pop2
      // 013: aload 3
      // 014: invokevirtual a/RN.J ()La/yR;
      // 017: astore 13
      // 019: ldc2_w -5229752661829526673
      // 01c: lload 8
      // 01e: invokedynamic R (JJ)[I bsm=a/ge.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: aload 3
      // 024: fload 4
      // 026: fload 5
      // 028: fload 6
      // 02a: invokevirtual a/RN.J (FFF)La/Ra;
      // 02d: astore 14
      // 02f: astore 12
      // 031: aload 13
      // 033: ifnull 04f
      // 036: aload 14
      // 038: invokevirtual a/Ra.c ()F
      // 03b: invokestatic a/RN.h (F)Z
      // 03e: ifne 05b
      // 041: goto 04f
      // 044: ldc2_w -5229574440467427389
      // 047: lload 8
      // 049: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/ge.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: return
      // 050: ldc2_w -5229574440467427389
      // 053: lload 8
      // 055: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/ge.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: aload 0
      // 05c: getfield a/ge.V La/Hp;
      // 05f: fload 7
      // 061: aload 3
      // 062: invokevirtual a/RN.P ()F
      // 065: fmul
      // 066: f2d
      // 067: invokevirtual a/Hp.d (D)La/G4;
      // 06a: astore 15
      // 06c: aload 12
      // 06e: aload 3
      // 06f: invokevirtual a/RN.n ()D
      // 072: dstore 16
      // 074: aload 3
      // 075: invokevirtual a/RN.L ()D
      // 078: dstore 18
      // 07a: aload 3
      // 07b: invokevirtual a/RN.B ()D
      // 07e: dstore 20
      // 080: aload 3
      // 081: invokevirtual a/RN.e ()La/yR;
      // 084: astore 22
      // 086: ifnonnull 1cf
      // 089: aload 0
      // 08a: getfield a/ge.B La/Sj;
      // 08d: aload 13
      // 08f: aload 3
      // 090: invokevirtual a/RN.p ()D
      // 093: lload 10
      // 095: dload 16
      // 097: bipush 3
      // 098: anewarray 4
      // 09b: dup_x2
      // 09c: dup_x2
      // 09d: pop
      // 09e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a1: bipush 2
      // 0a2: swap
      // 0a3: aastore
      // 0a4: dup_x2
      // 0a5: dup_x2
      // 0a6: pop
      // 0a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0aa: bipush 1
      // 0ab: swap
      // 0ac: aastore
      // 0ad: dup_x2
      // 0ae: dup_x2
      // 0af: pop
      // 0b0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b3: bipush 0
      // 0b4: swap
      // 0b5: aastore
      // 0b6: invokestatic a/ge.n ([Ljava/lang/Object;)I
      // 0b9: invokevirtual a/Sj.o (La/yR;I)La/Sj;
      // 0bc: pop
      // 0bd: aload 22
      // 0bf: ifnonnull 1b2
      // 0c2: goto 0d0
      // 0c5: ldc2_w -5229574440467427389
      // 0c8: lload 8
      // 0ca: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/ge.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: dload 18
      // 0d2: dconst_0
      // 0d3: dcmpg
      // 0d4: dup
      // 0d5: istore 23
      // 0d7: aload 12
      // 0d9: ifnonnull 124
      // 0dc: ifgt 105
      // 0df: goto 0ed
      // 0e2: ldc2_w -5229574440467427389
      // 0e5: lload 8
      // 0e7: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/ge.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: iload 23
      // 0ef: sipush 14485
      // 0f2: ldc2_w 7743674311157594927
      // 0f5: lload 8
      // 0f7: lxor
      // 0f8: invokedynamic l (IJ)I bsm=a/ge.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ixor
      // 0fe: istore 24
      // 100: aload 12
      // 102: ifnull 2e7
      // 105: iload 23
      // 107: sipush 22416
      // 10a: ldc2_w 8084235602321921069
      // 10d: lload 8
      // 10f: lxor
      // 110: invokedynamic l (IJ)I bsm=a/ge.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ixor
      // 116: goto 124
      // 119: ldc2_w -5229574440467427389
      // 11c: lload 8
      // 11e: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/ge.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: istore 24
      // 126: aload 12
      // 128: ifnull 2e7
      // 12b: dload 20
      // 12d: dconst_0
      // 12e: dcmpg
      // 12f: dup
      // 130: aload 12
      // 132: ifnonnull 17e
      // 135: goto 143
      // 138: ldc2_w -5229574440467427389
      // 13b: lload 8
      // 13d: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/ge.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: istore 23
      // 145: ifgt 160
      // 148: iload 23
      // 14a: sipush 8906
      // 14d: ldc2_w 921183210860913014
      // 150: lload 8
      // 152: lxor
      // 153: invokedynamic l (IJ)I bsm=a/ge.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: ixor
      // 159: istore 24
      // 15b: aload 12
      // 15d: ifnull 2e7
      // 160: iload 23
      // 162: sipush 31091
      // 165: ldc2_w 9038158669645314752
      // 168: lload 8
      // 16a: lxor
      // 16b: invokedynamic l (IJ)I bsm=a/ge.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: goto 17e
      // 173: ldc2_w -5229574440467427389
      // 176: lload 8
      // 178: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/ge.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: ixor
      // 17f: istore 24
      // 181: aload 12
      // 183: ifnull 2e7
      // 186: aload 1
      // 187: aload 0
      // 188: getfield a/ge.B La/Sj;
      // 18b: aload 14
      // 18d: invokevirtual a/Ra.v ()F
      // 190: aload 14
      // 192: invokevirtual a/Ra.l ()F
      // 195: aload 14
      // 197: invokevirtual a/Ra.c ()F
      // 19a: aload 14
      // 19c: invokevirtual a/Ra.n ()F
      // 19f: aload 15
      // 1a1: invokeinterface a/KN.L (La/wD;FFFFLa/G4;)V 7
      // 1a6: return
      // 1a7: ldc2_w -5229574440467427389
      // 1aa: lload 8
      // 1ac: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/ge.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: aload 1
      // 1b3: aload 12
      // 1b5: ifnonnull 23b
      // 1b8: fconst_1
      // 1b9: dload 18
      // 1bb: d2f
      // 1bc: invokeinterface a/KN.l (FF)V 3
      // 1c1: goto 1cf
      // 1c4: ldc2_w -5229574440467427389
      // 1c7: lload 8
      // 1c9: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/ge.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: athrow
      // 1cf: aload 22
      // 1d1: ifnull 23a
      // 1d4: aload 0
      // 1d5: getfield a/ge.e La/Sj;
      // 1d8: aload 22
      // 1da: aload 3
      // 1db: invokevirtual a/RN.p ()D
      // 1de: dconst_1
      // 1df: dload 16
      // 1e1: dsub
      // 1e2: lload 10
      // 1e4: dup2_x2
      // 1e5: pop2
      // 1e6: bipush 3
      // 1e7: anewarray 4
      // 1ea: dup_x2
      // 1eb: dup_x2
      // 1ec: pop
      // 1ed: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f0: bipush 2
      // 1f1: swap
      // 1f2: aastore
      // 1f3: dup_x2
      // 1f4: dup_x2
      // 1f5: pop
      // 1f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f9: bipush 1
      // 1fa: swap
      // 1fb: aastore
      // 1fc: dup_x2
      // 1fd: dup_x2
      // 1fe: pop
      // 1ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 202: bipush 0
      // 203: swap
      // 204: aastore
      // 205: invokestatic a/ge.n ([Ljava/lang/Object;)I
      // 208: invokevirtual a/Sj.o (La/yR;I)La/Sj;
      // 20b: pop
      // 20c: aload 1
      // 20d: aload 0
      // 20e: getfield a/ge.e La/Sj;
      // 211: aload 14
      // 213: invokevirtual a/Ra.v ()F
      // 216: aload 14
      // 218: invokevirtual a/Ra.l ()F
      // 21b: aload 14
      // 21d: invokevirtual a/Ra.c ()F
      // 220: aload 14
      // 222: invokevirtual a/Ra.n ()F
      // 225: aload 15
      // 227: invokeinterface a/KN.L (La/wD;FFFFLa/G4;)V 7
      // 22c: goto 23a
      // 22f: ldc2_w -5229574440467427389
      // 232: lload 8
      // 234: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/ge.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: athrow
      // 23a: aload 1
      // 23b: aload 0
      // 23c: getfield a/ge.B La/Sj;
      // 23f: aload 14
      // 241: invokevirtual a/Ra.v ()F
      // 244: aload 14
      // 246: invokevirtual a/Ra.l ()F
      // 249: aload 14
      // 24b: invokevirtual a/Ra.c ()F
      // 24e: aload 14
      // 250: invokevirtual a/Ra.n ()F
      // 253: aload 15
      // 255: invokeinterface a/KN.L (La/wD;FFFFLa/G4;)V 7
      // 25a: dload 20
      // 25c: dconst_0
      // 25d: dcmpl
      // 25e: dup
      // 25f: istore 23
      // 261: aload 12
      // 263: ifnonnull 2ae
      // 266: ifle 28f
      // 269: goto 277
      // 26c: ldc2_w -5229574440467427389
      // 26f: lload 8
      // 271: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/ge.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: athrow
      // 277: iload 23
      // 279: sipush 16876
      // 27c: ldc2_w 1996637025065452116
      // 27f: lload 8
      // 281: lxor
      // 282: invokedynamic l (IJ)I bsm=a/ge.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: ixor
      // 288: istore 24
      // 28a: aload 12
      // 28c: ifnull 2e7
      // 28f: iload 23
      // 291: sipush 30009
      // 294: ldc2_w 2102127200412137094
      // 297: lload 8
      // 299: lxor
      // 29a: invokedynamic l (IJ)I bsm=a/ge.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: ixor
      // 2a0: goto 2ae
      // 2a3: ldc2_w -5229574440467427389
      // 2a6: lload 8
      // 2a8: invokedynamic R (Ljava/lang/Object;JJ)La/Pl; bsm=a/ge.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: athrow
      // 2ae: istore 24
      // 2b0: aload 12
      // 2b2: ifnull 2e7
      // 2b5: aload 1
      // 2b6: aload 14
      // 2b8: invokevirtual a/Ra.v ()F
      // 2bb: aload 14
      // 2bd: invokevirtual a/Ra.l ()F
      // 2c0: aload 14
      // 2c2: invokevirtual a/Ra.c ()F
      // 2c5: aload 14
      // 2c7: invokevirtual a/Ra.n ()F
      // 2ca: aload 15
      // 2cc: aload 2
      // 2cd: getstatic a/od.T La/od;
      // 2d0: dload 20
      // 2d2: invokevirtual a/od.k (D)La/od;
      // 2d5: invokestatic a/Km.s (La/od;)La/Wi;
      // 2d8: invokevirtual a/Po.q (La/pD;)La/Is;
      // 2db: invokeinterface a/KN.R (FFFFLa/G4;La/Is;)V 7
      // 2e0: aload 1
      // 2e1: invokeinterface a/KN.p ()V 1
      // 2e6: return
      // 2e7: iload 24
      // 2e9: iload 23
      // 2eb: ixor
      // 2ec: sipush 16876
      // 2ef: ldc2_w 1996637025065452116
      // 2f2: lload 8
      // 2f4: lxor
      // 2f5: invokedynamic l (IJ)I bsm=a/ge.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: ixor
      // 2fb: tableswitch 37 0 5 -70 -27 -329 -373 -329 -464
      // 320: aconst_null
      // 321: athrow
      // try (23 -> 29): 30 a/Pl
      // try (25 -> 35): 35 a/Pl
      // try (61 -> 97): 98 a/Pl
      // try (107 -> 110): 111 a/Pl
      // try (123 -> 132): 133 a/Pl
      // try (138 -> 146): 147 a/Pl
      // try (161 -> 169): 170 a/Pl
      // try (176 -> 192): 192 a/Pl
      // try (196 -> 203): 204 a/Pl
      // try (208 -> 260): 261 a/Pl
      // try (283 -> 286): 287 a/Pl
      // try (299 -> 308): 309 a/Pl
   }

   private static int n(Object[] var0) {
      double var5 = (Double)var0[2];
      double var1 = (Double)var0[0];
      long var3 = (Long)var0[1];
      var3 = a ^ var3;
      int var7 = (int)Math.round(Math.clamp(var1, 0.0, 1.0) * 255.0);
      int var8 = (int)Math.round(Math.clamp(var5, 0.0, 1.0) * 255.0);
      return var8 << a<"l">(2349, 1659728207952881080L ^ var3)
         | var7 << a<"l">(28147, 7000006753297613165L ^ var3)
         | var7 << a<"l">(9537, 946540325381900755L ^ var3)
         | var7;
   }

   static {
      a();
      long var0 = a ^ 32856062332322L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[10];
      int var5 = 0;
      String var6 = "\u0002ÊnÍtð(G\u009eMÛk³ñ\u009a\u009fË°\u00ad\u0088k0¤\u009d½_?\u0091'Í\u001fw\u0003±õ}Ö^Ýcâ1¶\u0007uÇMÄûÓ©XüO\u0012\u0097\u0094\bé[wº\u000en";
      int var7 = "\u0002ÊnÍtð(G\u009eMÛk³ñ\u009a\u009fË°\u00ad\u0088k0¤\u009d½_?\u0091'Í\u001fw\u0003±õ}Ö^Ýcâ1¶\u0007uÇMÄûÓ©XüO\u0012\u0097\u0094\bé[wº\u000en"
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
                     k = a<"l">(21302, var0 ^ 4590764662626401608L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u0087r\\gùW2l#>@- µ©\u001c";
                  var7 = "\u0087r\\gùW2l#>@- µ©\u001c".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13526;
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
         throw new RuntimeException("a/ge", var15);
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
         throw new RuntimeException("a/ge" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 23;
         case 1 -> 31;
         case 2 -> 30;
         case 3 -> 39;
         case 4 -> 7;
         case 5 -> 0;
         case 6 -> 35;
         case 7 -> 13;
         case 8 -> 3;
         case 9 -> 24;
         case 10 -> 36;
         case 11 -> 59;
         case 12 -> 33;
         case 13 -> 26;
         case 14 -> 34;
         case 15 -> 48;
         case 16 -> 2;
         case 17 -> 49;
         case 18 -> 27;
         case 19 -> 19;
         case 20 -> 9;
         case 21 -> 63;
         case 22 -> 17;
         case 23 -> 1;
         case 24 -> 40;
         case 25 -> 43;
         case 26 -> 37;
         case 27 -> 38;
         case 28 -> 47;
         case 29 -> 21;
         case 30 -> 58;
         case 31 -> 28;
         case 32 -> 62;
         case 33 -> 8;
         case 34 -> 42;
         case 35 -> 25;
         case 36 -> 60;
         case 37 -> 4;
         case 38 -> 5;
         case 39 -> 11;
         case 40 -> 12;
         case 41 -> 20;
         case 42 -> 45;
         case 43 -> 46;
         case 44 -> 32;
         case 45 -> 53;
         case 46 -> 16;
         case 47 -> 61;
         case 48 -> 29;
         case 49 -> 52;
         case 50 -> 6;
         case 51 -> 57;
         case 52 -> 55;
         case 53 -> 44;
         case 54 -> 51;
         case 55 -> 15;
         case 56 -> 50;
         case 57 -> 56;
         case 58 -> 54;
         case 59 -> 22;
         case 60 -> 18;
         case 61 -> 41;
         case 62 -> 10;
         default -> 14;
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
      f[0] = "\u0013T \u000e";
      f[1] = "o(";
      f[2] = "WpQP";
      f[3] = "nlG\u0004";
      f[4] = "R)&>\u0019|Y&7qxrR-3+";
      f[5] = "\br\u001c(od\u001ef\rF#\t_3R< p\u0006kPv_";
      f[6] = "'g,#\u0000\u0012&x.!mC\u001e /7PFp+0,U*$~:{\u0001D/a!~m";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, ge.class.getClassLoader());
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
            var12 = b(293253620394670L, 0L);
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
            var23 = b(293253620394670L, 0L);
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
            var23 = b(293253620394670L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'C' && var8 != 'e' && var8 != 199 && var8 != 'i') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'R') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 199) {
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
         throw new RuntimeException("a/ge" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
