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

public class rS extends r3 {
   private static final long c = odd.kG(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap g;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final ConcurrentMap k;
   private static final Map l;
   private static final Object[] m = new Object[11];
   private static final String[] q = new String[11];

   public rS(bu param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/rS.c J
      // 003: ldc2_w 23058161935851
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1693125499679176119
      // 00b: lload 2
      // 00c: invokedynamic q (JJ)Z bsm=a/rS.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: aload 1
      // 013: sipush 31260
      // 016: ldc2_w 7023171896932336626
      // 019: lload 2
      // 01a: lxor
      // 01b: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: newarray 10
      // 022: dup
      // 023: bipush 0
      // 024: sipush 6137
      // 027: ldc2_w 147302805158719003
      // 02a: lload 2
      // 02b: lxor
      // 02c: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: iastore
      // 032: dup
      // 033: bipush 1
      // 034: sipush 224
      // 037: ldc2_w 6983938296211601693
      // 03a: lload 2
      // 03b: lxor
      // 03c: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: iastore
      // 042: dup
      // 043: bipush 2
      // 044: sipush 23971
      // 047: ldc2_w 5409195162190259264
      // 04a: lload 2
      // 04b: lxor
      // 04c: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: iastore
      // 052: dup
      // 053: bipush 3
      // 054: sipush 8714
      // 057: ldc2_w 3949398302787361776
      // 05a: lload 2
      // 05b: lxor
      // 05c: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: iastore
      // 062: dup
      // 063: bipush 4
      // 064: sipush 3761
      // 067: ldc2_w 8997864263011039069
      // 06a: lload 2
      // 06b: lxor
      // 06c: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: iastore
      // 072: dup
      // 073: bipush 5
      // 074: sipush 9843
      // 077: ldc2_w 9119391244312698764
      // 07a: lload 2
      // 07b: lxor
      // 07c: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: iastore
      // 082: dup
      // 083: sipush 19363
      // 086: ldc2_w 8937408183965102670
      // 089: lload 2
      // 08a: lxor
      // 08b: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: sipush 224
      // 093: ldc2_w 6983938296211601693
      // 096: lload 2
      // 097: lxor
      // 098: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: iastore
      // 09e: dup
      // 09f: sipush 4872
      // 0a2: ldc2_w 4865838656825092840
      // 0a5: lload 2
      // 0a6: lxor
      // 0a7: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: sipush 23971
      // 0af: ldc2_w 5409195162190259264
      // 0b2: lload 2
      // 0b3: lxor
      // 0b4: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: iastore
      // 0ba: dup
      // 0bb: sipush 4851
      // 0be: ldc2_w 1548623700873702170
      // 0c1: lload 2
      // 0c2: lxor
      // 0c3: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: sipush 8714
      // 0cb: ldc2_w 3949398302787361776
      // 0ce: lload 2
      // 0cf: lxor
      // 0d0: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: iastore
      // 0d6: dup
      // 0d7: sipush 18507
      // 0da: ldc2_w 3254709284186403253
      // 0dd: lload 2
      // 0de: lxor
      // 0df: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: sipush 28367
      // 0e7: ldc2_w 1680120244263065376
      // 0ea: lload 2
      // 0eb: lxor
      // 0ec: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: iastore
      // 0f2: dup
      // 0f3: sipush 14187
      // 0f6: ldc2_w 1709617218428718739
      // 0f9: lload 2
      // 0fa: lxor
      // 0fb: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: sipush 11612
      // 103: ldc2_w 4692572147320247456
      // 106: lload 2
      // 107: lxor
      // 108: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: iastore
      // 10e: dup
      // 10f: sipush 3316
      // 112: ldc2_w 4456949137751864606
      // 115: lload 2
      // 116: lxor
      // 117: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: sipush 23971
      // 11f: ldc2_w 5409195162190259264
      // 122: lload 2
      // 123: lxor
      // 124: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: iastore
      // 12a: dup
      // 12b: sipush 6856
      // 12e: ldc2_w 4995564746737312558
      // 131: lload 2
      // 132: lxor
      // 133: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: sipush 3761
      // 13b: ldc2_w 8997864263011039069
      // 13e: lload 2
      // 13f: lxor
      // 140: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: iastore
      // 146: dup
      // 147: sipush 31781
      // 14a: ldc2_w 8889879318852601280
      // 14d: lload 2
      // 14e: lxor
      // 14f: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: sipush 30031
      // 157: ldc2_w 6511747661002542254
      // 15a: lload 2
      // 15b: lxor
      // 15c: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: iastore
      // 162: dup
      // 163: sipush 3314
      // 166: ldc2_w 5267576953245758731
      // 169: lload 2
      // 16a: lxor
      // 16b: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: sipush 6051
      // 173: ldc2_w 6850213064196025927
      // 176: lload 2
      // 177: lxor
      // 178: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: iastore
      // 17e: dup
      // 17f: sipush 22975
      // 182: ldc2_w 8122641526689505367
      // 185: lload 2
      // 186: lxor
      // 187: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: sipush 30031
      // 18f: ldc2_w 6511747661002542254
      // 192: lload 2
      // 193: lxor
      // 194: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: iastore
      // 19a: dup
      // 19b: sipush 11602
      // 19e: ldc2_w 1085571875335525561
      // 1a1: lload 2
      // 1a2: lxor
      // 1a3: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: sipush 3761
      // 1ab: ldc2_w 8997864263011039069
      // 1ae: lload 2
      // 1af: lxor
      // 1b0: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: iastore
      // 1b6: dup
      // 1b7: sipush 32187
      // 1ba: ldc2_w 2085499033335268416
      // 1bd: lload 2
      // 1be: lxor
      // 1bf: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: sipush 16483
      // 1c7: ldc2_w 5996802729929914756
      // 1ca: lload 2
      // 1cb: lxor
      // 1cc: invokedynamic q (IJ)I bsm=a/rS.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: iastore
      // 1d2: invokestatic a/N9.N ([I)La/N9;
      // 1d5: invokespecial a/r3.<init> (La/bu;La/N9;)V
      // 1d8: istore 4
      // 1da: ldc2_w -1692342706687763368
      // 1dd: lload 2
      // 1de: invokedynamic q (JJ)Z bsm=a/rS.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: ifeq 210
      // 1e6: iload 4
      // 1e8: ifeq 206
      // 1eb: goto 1f8
      // 1ee: ldc2_w -1692373253182455900
      // 1f1: lload 2
      // 1f2: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/rS.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: bipush 0
      // 1f9: goto 207
      // 1fc: ldc2_w -1692373253182455900
      // 1ff: lload 2
      // 200: invokedynamic q (Ljava/lang/Object;JJ)La/Pl; bsm=a/rS.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: athrow
      // 206: bipush 1
      // 207: ldc2_w -1692476809755182024
      // 20a: lload 2
      // 20b: invokedynamic q (ZJJ)V bsm=a/rS.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: return
      // try (210 -> 216): 217 a/Pl
      // try (214 -> 223): 223 a/Pl
   }

   @Override
   public CN5 n(cp var1) {
      return var1.e;
   }

   @Override
   public boolean z() {
      return _P.w().m(hJ.class).s();
   }

   @Override
   public void F(cp var1) {
      long var2 = c ^ 117457907169303L;
      int var4 = _P.w().m(hJ.class).F();
      var1.e.I(a<"u">(22417, 2725454856839466703L ^ var2), var4, a<"u">(11859, 5454345680585651980L ^ var2), U, false, v_.v(var4));
   }

   static {
      d();
      long var11 = c ^ 8725990657134L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "\u0096}ïbòTû¼íZ\u0090a]¥\nÍ\u00835\u0093õÚ\u0005xÈÁQÞûý\u0090\u00150\u0010~|\u0011B¬üVa(ù@Sn\u008c\u0004-";
      int var19 = "\u0096}ïbòTû¼íZ\u0090a]¥\nÍ\u00835\u0093õÚ\u0005xÈÁQÞûý\u0090\u00150\u0010~|\u0011B¬üVa(ù@Sn\u008c\u0004-".length();
      char var16 = ' ';
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var30 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var30;
         if ((var15 += var16) >= var19) {
            d = var20;
            g = new ConcurrentHashMap();
            l = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[24];
            int var3 = 0;
            String var4 = "{±bÃnü\nS×U\u0018usq\u0086\u0084Ë¥\u001b\u0003öN_Êo\u008d\u0088æq\u0001ü½3·ú¦ªø\u009a¤ó´\u0004S\u0096&:÷\u0091ö\u0004óöÍÖvZÚÓ0ëû\u0092\u008e\u008aË\u0098¥O\u0017\u007f\u0086\u009c®z1!Ï%\u009eý(\u0019Ï}ºòõ\u0014½\\¶0S0\u0094rhGBÙ©Uh2Ï\u0088\u0006\u0099N\u009d\u008bß%Ò\u009d¶üÄ{øÇN\u0096[ÈÖå0fí\u009dãW\u009e¶e(\u008b5Z\u008cÅÊ\u0012F¿\u008c\u0001EhàÇý\u0091v\u001b?ºÔ@\u008c=\u008e<Ú5ã_Öü<\u0089\u00077í";
            int var5 = "{±bÃnü\nS×U\u0018usq\u0086\u0084Ë¥\u001b\u0003öN_Êo\u008d\u0088æq\u0001ü½3·ú¦ªø\u009a¤ó´\u0004S\u0096&:÷\u0091ö\u0004óöÍÖvZÚÓ0ëû\u0092\u008e\u008aË\u0098¥O\u0017\u007f\u0086\u009c®z1!Ï%\u009eý(\u0019Ï}ºòõ\u0014½\\¶0S0\u0094rhGBÙ©Uh2Ï\u0088\u0006\u0099N\u009d\u008bß%Ò\u009d¶üÄ{øÇN\u0096[ÈÖå0fí\u009dãW\u009e¶e(\u008b5Z\u008cÅÊ\u0012F¿\u008c\u0001EhàÇý\u0091v\u001b?ºÔ@\u008c=\u008e<Ú5ã_Öü<\u0089\u00077í"
               .length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               var10001 = var3++;
               long var33 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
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
                  long var38 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var2 >= var5) {
                           j = var6;
                           k = new ConcurrentHashMap();
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "!T\"_\u0095 \u0087\u0002£\u0083\u008e\n:H`\\";
                        var5 = "!T\"_\u0095 \u0087\u0002£\u0083\u008e\n:H`\\".length();
                        var2 = 0;
                  }

                  byte var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var10001 = var3++;
                  var33 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11298;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = g.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])i.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/rS", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = d[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = g.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/rS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4463;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = k.get(var14);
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
      long var5 = j[var3];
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
      Object[] var9 = (Object[])l.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            l.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/rS", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = k.putIfAbsent(var14, var17);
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

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("b", 0, var4, var5, var7));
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
         throw new RuntimeException("a/rS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      }

      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 55;
         case 1 -> 58;
         case 2 -> 32;
         case 3 -> 49;
         case 4 -> 9;
         case 5 -> 51;
         case 6 -> 43;
         case 7 -> 61;
         case 8 -> 7;
         case 9 -> 46;
         case 10 -> 45;
         case 11 -> 35;
         case 12 -> 39;
         case 13 -> 59;
         case 14 -> 48;
         case 15 -> 25;
         case 16 -> 23;
         case 17 -> 60;
         case 18 -> 15;
         case 19 -> 44;
         case 20 -> 54;
         case 21 -> 40;
         case 22 -> 1;
         case 23 -> 2;
         case 24 -> 29;
         case 25 -> 20;
         case 26 -> 17;
         case 27 -> 62;
         case 28 -> 52;
         case 29 -> 16;
         case 30 -> 3;
         case 31 -> 0;
         case 32 -> 63;
         case 33 -> 14;
         case 34 -> 50;
         case 35 -> 47;
         case 36 -> 53;
         case 37 -> 36;
         case 38 -> 13;
         case 39 -> 41;
         case 40 -> 6;
         case 41 -> 42;
         case 42 -> 30;
         case 43 -> 57;
         case 44 -> 26;
         case 45 -> 8;
         case 46 -> 31;
         case 47 -> 18;
         case 48 -> 34;
         case 49 -> 56;
         case 50 -> 12;
         case 51 -> 4;
         case 52 -> 28;
         case 53 -> 38;
         case 54 -> 33;
         case 55 -> 27;
         case 56 -> 24;
         case 57 -> 10;
         case 58 -> 37;
         case 59 -> 11;
         case 60 -> 21;
         case 61 -> 5;
         case 62 -> 19;
         default -> 22;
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

      q[var4] = new String(var13);
      return var4;
   }

   private static void d() {
      m[0] = "k&2\u001bA";
      m[1] = boolean.class;
      q[1] = "java/lang/Boolean";
      m[2] = "0cP-";
      m[3] = void.class;
      q[3] = "java/lang/Void";
      m[4] = "3#\u0013D";
      m[5] = "&+)@";
      m[6] = "G<\u0012?!uL3\u0003p@{G8\u0007*";
      m[7] = "m6a\tL[~1,i|$6`c\u0013B\u0018e:7\u0000!";
      m[8] = "ChjR\u0017uPo'2\u0016\n\u0018>hH\u00196Kd<[z0E<8_\u001e`@l&2";
      m[9] = "!\nYqj\"!I\u0002a\u0012p\u001a\fHah#f\u000f\t8`\u0019!LRz(e\"\r\u000br\u0012";
      m[10] = "^W :[E\u001cM`h?Og\u0013a;EL[@;oV/";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4], false, rS.class.getClassLoader());
            m[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            m[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  m[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = j(464786089450691L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = q[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            m[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(464786089450691L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  m[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = j(464786089450691L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 210 && var8 != 'k' && var8 != 222) {
            var11 = l(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)m[i(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 202) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)m[i(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 210) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/rS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
