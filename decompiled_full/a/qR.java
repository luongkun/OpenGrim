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
import org.jspecify.annotations.Nullable;

public class qR extends OB {
   private static final long B9;
   private static final float Bl = 0.55F;
   private static final int BU;
   private static final IO Bt;
   private final @Nullable Is[] Bq;
   private @Nullable Po Bi;
   private long Br;
   private static final long ab = odd.eV(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap db;
   private static final Map eb = new HashMap(13);
   private static final long[] gb;
   private static final ConcurrentMap ib;
   private static final Map kb;
   private static final Object[] lb = new Object[41];
   private static final String[] mb = new String[41];

   public qR() {
      long var1 = ab ^ 33476845538357L;
      super();
      this.Bq = new Is[b<"d">(10872, 6750722036542971303L ^ var1)];
      this.Br = d<"e">(19535, 2574235753916516692L ^ var1);
   }

   @Override
   protected void l(MQ var1, long var2, Po var4) {
      this.Bi = var4;
   }

   @Override
   protected void I(float var1, float var2, float var3, float var4) {
      long var5 = ab ^ 123272462621480L;
      e<"ñ">(this, var1, var3, -9074171169798120960L, var5);
   }

   @Override
   protected int W() {
      return 0;
   }

   @Override
   public void A(KN param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/qR.ab J
      // 003: ldc2_w 93342103402697
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6774165082650323990
      // 00b: lload 2
      // 00c: invokedynamic Á (JJ)[I bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: getfield a/qR.Bi La/Po;
      // 015: astore 5
      // 017: astore 4
      // 019: aload 5
      // 01b: ifnull 07a
      // 01e: aload 0
      // 01f: ldc2_w -6773587859618370536
      // 022: lload 2
      // 023: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: aload 4
      // 02a: ifnull 075
      // 02d: goto 03a
      // 030: ldc2_w -6777227785699517948
      // 033: lload 2
      // 034: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: fconst_0
      // 03b: fcmpg
      // 03c: ifle 07a
      // 03f: goto 04c
      // 042: ldc2_w -6777227785699517948
      // 045: lload 2
      // 046: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: athrow
      // 04c: aload 0
      // 04d: aload 4
      // 04f: ifnull 086
      // 052: goto 05f
      // 055: ldc2_w -6777227785699517948
      // 058: lload 2
      // 059: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: ldc2_w -6774032330411403542
      // 062: lload 2
      // 063: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: goto 075
      // 06b: ldc2_w -6777227785699517948
      // 06e: lload 2
      // 06f: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: fconst_0
      // 076: fcmpg
      // 077: ifgt 085
      // 07a: return
      // 07b: ldc2_w -6777227785699517948
      // 07e: lload 2
      // 07f: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: aload 0
      // 086: aload 4
      // 088: ifnull 0cf
      // 08b: getfield a/qR.Br J
      // 08e: aload 5
      // 090: ldc2_w -6777319114023884939
      // 093: lload 2
      // 094: invokedynamic ñ (Ljava/lang/Object;JJ)J bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: lcmp
      // 09a: ifeq 0ce
      // 09d: goto 0aa
      // 0a0: ldc2_w -6777227785699517948
      // 0a3: lload 2
      // 0a4: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: aload 0
      // 0ab: getfield a/qR.Bq [La/Is;
      // 0ae: aconst_null
      // 0af: invokestatic java/util/Arrays.fill ([Ljava/lang/Object;Ljava/lang/Object;)V
      // 0b2: aload 0
      // 0b3: aload 5
      // 0b5: ldc2_w -6777319114023884939
      // 0b8: lload 2
      // 0b9: invokedynamic ñ (Ljava/lang/Object;JJ)J bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: putfield a/qR.Br J
      // 0c1: goto 0ce
      // 0c4: ldc2_w -6777227785699517948
      // 0c7: lload 2
      // 0c8: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: aload 0
      // 0cf: ldc2_w -6774358785684304143
      // 0d2: lload 2
      // 0d3: invokedynamic ñ (Ljava/lang/Object;JJ)La/f; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: astore 6
      // 0da: aload 6
      // 0dc: aload 4
      // 0de: ifnull 0f3
      // 0e1: ifnull 111
      // 0e4: goto 0f1
      // 0e7: ldc2_w -6777227785699517948
      // 0ea: lload 2
      // 0eb: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aload 6
      // 0f3: aload 4
      // 0f5: ifnull 121
      // 0f8: ldc2_w -6774418813140899965
      // 0fb: lload 2
      // 0fc: invokedynamic ñ (Ljava/lang/Object;JJ)Z bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ifeq 11f
      // 104: goto 111
      // 107: ldc2_w -6777227785699517948
      // 10a: lload 2
      // 10b: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: lconst_0
      // 112: goto 133
      // 115: ldc2_w -6777227785699517948
      // 118: lload 2
      // 119: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 6
      // 121: ldc2_w -6777736881443027191
      // 124: lload 2
      // 125: invokedynamic ñ (Ljava/lang/Object;JJ)La/A1; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: ldc2_w -6774488670803085254
      // 12d: lload 2
      // 12e: invokedynamic ñ (Ljava/lang/Object;JJ)J bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: lstore 7
      // 135: aload 4
      // 137: lload 7
      // 139: sipush 4609
      // 13c: ldc2_w 8719180392561370087
      // 13f: lload 2
      // 140: lxor
      // 141: invokedynamic e (IJ)J bsm=a/qR.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: invokestatic java/lang/Math.floorMod (JJ)J
      // 149: l2d
      // 14a: ldc2_w 1.3E9
      // 14d: ddiv
      // 14e: dstore 9
      // 150: dconst_1
      // 151: dload 9
      // 153: ldc2_w 3.141592653589793
      // 156: dmul
      // 157: ldc2_w 2.0
      // 15a: dmul
      // 15b: invokestatic java/lang/Math.cos (D)D
      // 15e: dsub
      // 15f: ldc2_w 2.0
      // 162: ddiv
      // 163: d2f
      // 164: fstore 11
      // 166: ldc 0.55
      // 168: ldc 0.45
      // 16a: fload 11
      // 16c: fmul
      // 16d: fadd
      // 16e: ldc 255.0
      // 170: fmul
      // 171: invokestatic java/lang/Math.round (F)I
      // 174: istore 12
      // 176: aload 0
      // 177: getfield a/qR.Bq [La/Is;
      // 17a: iload 12
      // 17c: aaload
      // 17d: astore 13
      // 17f: ifnull 232
      // 182: aload 13
      // 184: ifnonnull 1cc
      // 187: goto 194
      // 18a: ldc2_w -6777227785699517948
      // 18d: lload 2
      // 18e: invokedynamic Á (Ljava/lang/Object;JJ)La/Pl; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: aload 5
      // 196: getstatic a/qR.Bt La/IO;
      // 199: ldc2_w -6776849449413492247
      // 19c: lload 2
      // 19d: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/pD; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: astore 14
      // 1a4: aload 5
      // 1a6: aload 14
      // 1a8: iload 12
      // 1aa: i2f
      // 1ab: ldc 255.0
      // 1ad: fdiv
      // 1ae: f2d
      // 1af: ldc2_w -6774047286650602012
      // 1b2: lload 2
      // 1b3: invokedynamic ñ (Ljava/lang/Object;DJJ)La/pD; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: ldc2_w -6777077605861659764
      // 1bb: lload 2
      // 1bc: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)La/Is; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: astore 13
      // 1c3: aload 0
      // 1c4: getfield a/qR.Bq [La/Is;
      // 1c7: iload 12
      // 1c9: aload 13
      // 1cb: aastore
      // 1cc: aload 1
      // 1cd: ldc2_w -6777185294722138127
      // 1d0: lload 2
      // 1d1: invokedynamic ñ (Ljava/lang/Object;JJ)V bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: aload 1
      // 1d7: aload 0
      // 1d8: ldc2_w -6774235712482621465
      // 1db: lload 2
      // 1dc: invokedynamic ñ (Ljava/lang/Object;JJ)La/EJ; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: ldc2_w -6774294630722943320
      // 1e4: lload 2
      // 1e5: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: ldc2_w -6777835943432971382
      // 1ed: lload 2
      // 1ee: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: aload 1
      // 1f4: fconst_0
      // 1f5: fconst_0
      // 1f6: aload 0
      // 1f7: ldc2_w -6773587859618370536
      // 1fa: lload 2
      // 1fb: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: aload 0
      // 201: ldc2_w -6774032330411403542
      // 204: lload 2
      // 205: invokedynamic ñ (Ljava/lang/Object;JJ)F bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: aload 0
      // 20b: ldc2_w -6774235712482621465
      // 20e: lload 2
      // 20f: invokedynamic ñ (Ljava/lang/Object;JJ)La/EJ; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: ldc2_w -6777001234284215988
      // 217: lload 2
      // 218: invokedynamic ñ (Ljava/lang/Object;JJ)La/G4; bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: aload 13
      // 21f: ldc2_w -6776907384373793119
      // 222: lload 2
      // 223: invokedynamic ñ (Ljava/lang/Object;FFFFLjava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: aload 1
      // 229: ldc2_w -6777669667000091993
      // 22c: lload 2
      // 22d: invokedynamic ñ (Ljava/lang/Object;JJ)V bsm=a/qR.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: return
      // try (11 -> 19): 20 a/Pl
      // try (13 -> 27): 28 a/Pl
      // try (24 -> 35): 36 a/Pl
      // try (32 -> 43): 44 a/Pl
      // try (48 -> 52): 52 a/Pl
      // try (57 -> 66): 67 a/Pl
      // try (59 -> 81): 82 a/Pl
      // try (91 -> 95): 96 a/Pl
      // try (101 -> 107): 108 a/Pl
      // try (103 -> 114): 114 a/Pl
      // try (164 -> 167): 168 a/Pl
   }

   static {
      long var22 = ab ^ 98976219115461L;
      c();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var17 = new long[2];
      int var14 = 0;
      String var15 = "GÇ\u000eÝî-Q\u001d2\u0085'¾¡T]ì";
      int var16 = "GÇ\u000eÝî-Q\u001d2\u0085'¾¡T]ì".length();
      byte var13 = 0;

      do {
         int var10001 = var13;
         var13 += 8;
         byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
         var10001 = var14++;
         long var19 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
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
         long var10004 = (var21[0] & 255L) << 56
            | (var21[1] & 255L) << 48
            | (var21[2] & 255L) << 40
            | (var21[3] & 255L) << 32
            | (var21[4] & 255L) << 24
            | (var21[5] & 255L) << 16
            | (var21[6] & 255L) << 8
            | var21[7] & 255L;
         byte var29 = -1;
         var17[var10001] = var10004;
      } while (var13 < var16);

      bb = var17;
      db = new ConcurrentHashMap();
      BU = b<"d">(19741, var22 ^ 2698994482301360435L);
      kb = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "É¢\u001cÖíeÈ½Îy\tÙâúº¨<\t\u00114\u001eçÐ,";
      int var5 = "É¢\u001cÖíeÈ½Îy\tÙâúº¨<\t\u00114\u001eçÐ,".length();
      byte var2 = 0;

      do {
         int var26 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var26, var2).getBytes("ISO-8859-1");
         var26 = var3++;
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
         long var32 = (var10[0] & 255L) << 56
            | (var10[1] & 255L) << 48
            | (var10[2] & 255L) << 40
            | (var10[3] & 255L) << 32
            | (var10[4] & 255L) << 24
            | (var10[5] & 255L) << 16
            | (var10[6] & 255L) << 8
            | var10[7] & 255L;
         byte var31 = -1;
         var6[var26] = var32;
      } while (var2 < var5);

      gb = var6;
      ib = new ConcurrentHashMap();
      B9 = d<"e">(6368, var22 ^ 7585200889340542472L);
      Bt = new IO(e<"Ô">(8573732052838542408L, var22), 1.0F);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25302;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = db.get(var14);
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
      long var5 = bb[var3];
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
      Object[] var9 = (Object[])eb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            eb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/qR", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = db.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int b(int var0, long var1, int var3, int var4, long var5) {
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
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/qR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20499;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = ib.get(var14);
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
      long var5 = gb[var3];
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
      Object[] var9 = (Object[])kb.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            kb.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/qR", var15);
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
      var10000 = ib.putIfAbsent(var14, var17);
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

   private static long d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = d(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (mb[var4] != null) {
         return var4;
      }

      Object var5 = lb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 36;
         case 1 -> 30;
         case 2 -> 34;
         case 3 -> 50;
         case 4 -> 45;
         case 5 -> 10;
         case 6 -> 4;
         case 7 -> 58;
         case 8 -> 56;
         case 9 -> 2;
         case 10 -> 32;
         case 11 -> 5;
         case 12 -> 11;
         case 13 -> 42;
         case 14 -> 23;
         case 15 -> 22;
         case 16 -> 60;
         case 17 -> 12;
         case 18 -> 44;
         case 19 -> 6;
         case 20 -> 57;
         case 21 -> 1;
         case 22 -> 35;
         case 23 -> 28;
         case 24 -> 52;
         case 25 -> 26;
         case 26 -> 14;
         case 27 -> 63;
         case 28 -> 3;
         case 29 -> 17;
         case 30 -> 48;
         case 31 -> 25;
         case 32 -> 18;
         case 33 -> 38;
         case 34 -> 16;
         case 35 -> 19;
         case 36 -> 53;
         case 37 -> 59;
         case 38 -> 55;
         case 39 -> 15;
         case 40 -> 40;
         case 41 -> 31;
         case 42 -> 29;
         case 43 -> 24;
         case 44 -> 62;
         case 45 -> 41;
         case 46 -> 46;
         case 47 -> 51;
         case 48 -> 8;
         case 49 -> 0;
         case 50 -> 43;
         case 51 -> 39;
         case 52 -> 61;
         case 53 -> 21;
         case 54 -> 9;
         case 55 -> 37;
         case 56 -> 49;
         case 57 -> 54;
         case 58 -> 13;
         case 59 -> 7;
         case 60 -> 47;
         case 61 -> 20;
         case 62 -> 27;
         default -> 33;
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

      mb[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      lb[0] = "\u001e/9\r";
      lb[1] = float.class;
      mb[1] = "java/lang/Float";
      lb[2] = void.class;
      mb[2] = "java/lang/Void";
      lb[3] = "b\u0016\u0002\u0017";
      lb[4] = "{(2";
      lb[5] = "1?MD";
      lb[6] = "Q\u0010\u0019\u0017";
      lb[7] = "\u0018Q\u0016~";
      lb[8] = "+\u0010\t-";
      lb[9] = "r\u000e|\u0004";
      lb[10] = "l<Lb";
      lb[11] = "\u000es<\r";
      lb[12] = "<&\u00050";
      lb[13] = long.class;
      mb[13] = "java/lang/Long";
      lb[14] = "\u0005\u0001\bg";
      lb[15] = "dt";
      lb[16] = double.class;
      mb[16] = "java/lang/Double";
      lb[17] = boolean.class;
      mb[17] = "java/lang/Boolean";
      lb[18] = "&\bXV";
      lb[19] = "9Yhtd\\2Vy;\u0005R9]}a";
      lb[20] = "F\u001b!'m\u001e\u0001\u00101+U\u0003|\u0007.9(\u001f\u0018\u0000.=UY\u000e\u0010(g,\u0000\u0011\u0019qY";
      lb[21] = ",8N'~},(M,\u0014WG(Df$z*(Te/";
      lb[22] = "\u001c]Mn1k[V]b\tm&\u0002S}l+_[Lt5\u0015";
      lb[23] = "\nM\tFY^\tL\u0003U0\u00171O\u0016\u0003TP\r\u0014\u0006TNo";
      lb[24] = "b\u00065UEY'P&B>^^W>\u0012L\u001d:\u0005t\u001f\u0001&";
      lb[25] = "ZCz\tTo\u001a\u0010!4m\u0000\u001dI#ISd\u001aI'4Vc\u0007W<PQc\u0003*zFAeYS#YH<g";
      lb[26] = "A\u000b2\"\u007f\u0016\u0018J,=\u001a/|H:7~\u001b\u0015Mo&vfC\u001dk0&[\u0016\u0019o&\u001a";
      lb[27] = "THuDXh\u0013CeH`LnTzZ\u001di\nSz^`l\rNdE\u0004k\rJ\u0019@\u0003v\u0013Q}G\u0003rnTzZ\u001di\nSz^`*\u001f\u0013k\u0001\u0004xU\u001e&:P'\u001f\\%J\\)TC\u0019\u0003\u0012{\u000b\u0010`Z\rrR.";
      lb[28] = ">\u001d\u0014##*~NO\u001e2E3\u001a_gj>h\u001dJ|[um\u0006T/ .j\u0013O\u001e";
      lb[29] = "!\u001d;f9?x\\%y\\\u0015\u001cQ6-c$n\u001c(daO";
      lb[30] = "\u0017L\u0011li\u0011N\r\u000fs\f\u0018*\u000e\u001b/e]\u0017[\u001f+sa\u001a\u0000\u0001e0\u0011\u0016\u000eJz\f";
      lb[31] = "U\u001ey\n\u001f\u0001\u0012\u0015i\u0006'%oAg\u0019BA\u0016\u0018x\u0010\u001b\u007f";
      lb[32] = "<-(t\u0006$>\u007f/\"jsU})tR,,~ztZ\u0015";
      lb[33] = "\u000bPLDB\u001fK\u0003\u0017yap\nT\u000f\u0003A\u000fO\u0002\u001c\u0014:";
      lb[34] = "\u0001\u000fpRK\u000bA\\+oHdF\u0005)\u0012L\u0000A\u0005-o";
      lb[35] = ":|2c%_ox6u\u0019\t\u0005}eqpR8l6exb:|2c%_ox6u\u0019";
      lb[36] = "\u000e)\u0018m3\u0005\r(\u0012~Zy5{\u0017h8E\u000f-\u0017p?4";
      lb[37] = "YQ\u0011h \u0007\u0002AFr\u001fZb\u001fD< P\u0010RZu\";";
      lb[38] = "Iw'%E2\f!42>7u`>?C2\u0011g>;>";
      lb[39] = "p(\u001f&9\b0{D\u001b8gvxFg(VuyLtA";
      lb[40] = "g\u007fXw\u001e'',\u0003J>H u\u00017\u0019,'u\u0005J";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = lb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(mb[var4], false, qR.class.getClassLoader());
            lb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = lb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = mb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            lb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  lb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1388494016948407L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = lb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = mb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            lb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1388494016948407L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  lb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1388494016948407L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 197 && var8 != 'Y' && var8 != 212 && var8 != 249) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)lb[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 193) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)lb[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
