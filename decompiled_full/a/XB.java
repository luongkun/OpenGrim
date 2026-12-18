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

public class XB extends PC<cH> {
   public static final XB E;
   private static final long a = odd.VK(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[29];
   private static final String[] g = new String[29];

   private XB(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"p">(18737, 974826769171177367L ^ var1),
            List.of(
               new CNr(a<"p">(1762, 7802440553809514563L ^ var1), new lR(b<"ñ">(-992139789379597742L, var1), null, false), true),
               new CNr(
                  a<"p">(26163, 1578491544268304528L ^ var1),
                  new lR(b<"ñ">(-992125473936670611L, var1), a<"p">(26861, 4078556293801803341L ^ var1), false),
                  false
               )
            ),
            List.of(
               new Fn(a<"p">(22451, 2473497938298814737L ^ var1), List.of(new lR(b<"ñ">(-992139789379597742L, var1), null, false))),
               new Fn(
                  a<"p">(1761, 5970344107943006277L ^ var1),
                  List.of(new lR(b<"ñ">(-992635803308178135L, var1), a<"p">(6832, 1542517567654497303L ^ var1), false))
               ),
               new Fn(a<"p">(25969, 5571334671781360596L ^ var1), List.of(new lR(b<"ñ">(-992139789379597742L, var1), null, false)))
            ),
            List.of()
         ),
         cH.class
      );
   }

   @Override
   public List<_A<?>> s() {
      long var1 = a ^ 126699595662043L;
      return List.of(b<"ñ">(8393597794247397179L, var1), b<"ñ">(8393701996322203252L, var1));
   }

   public HQ P(cH var1, int var2) {
      long var3 = a ^ 123067895715791L;

      try {
         switch (var2) {
            case 0:
               return var1.t;
            case 1:
               return var1.A;
            default:
               throw b<"b">(this, var2, -2204304842068704061L, var3);
         }
      } catch (Pl var5) {
         throw b<"ã">(var5, -2202391227575536209L, var3);
      }
   }

   public void D(cH param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/XB.a J
      // 003: ldc2_w 126302785338378
      // 006: lxor
      // 007: lstore 4
      // 009: lload 4
      // 00b: dup2
      // 00c: ldc2_w 18840535596601
      // 00f: lxor
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w 71488119148609
      // 016: lxor
      // 017: lstore 8
      // 019: dup2
      // 01a: ldc2_w 30867069577891
      // 01d: lxor
      // 01e: lstore 10
      // 020: pop2
      // 021: ldc2_w -8453854469248256432
      // 024: lload 4
      // 026: invokedynamic ã (JJ)[La/AY; bsm=a/XB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 12
      // 02d: iload 2
      // 02e: tableswitch 206 0 2 26 86 146
      // 048: aload 1
      // 049: aload 3
      // 04a: bipush 0
      // 04b: ldc2_w -8454698339885398704
      // 04e: lload 4
      // 050: invokedynamic b (Ljava/lang/Object;IJJ)I bsm=a/XB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: lload 8
      // 057: dup2_x1
      // 058: pop2
      // 059: bipush 2
      // 05a: anewarray 162
      // 05d: dup_x1
      // 05e: swap
      // 05f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 062: bipush 1
      // 063: swap
      // 064: aastore
      // 065: dup_x2
      // 066: dup_x2
      // 067: pop
      // 068: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06b: bipush 0
      // 06c: swap
      // 06d: aastore
      // 06e: invokevirtual a/cH.b ([Ljava/lang/Object;)V
      // 071: aload 12
      // 073: ifnonnull 114
      // 076: goto 084
      // 079: ldc2_w -8454780517282341270
      // 07c: lload 4
      // 07e: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/XB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: aload 1
      // 085: aload 3
      // 086: bipush 0
      // 087: ldc2_w -8453482056732497437
      // 08a: lload 4
      // 08c: invokedynamic b (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=a/XB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: lload 10
      // 093: dup2_x1
      // 094: pop2
      // 095: checkcast a/KU
      // 098: bipush 2
      // 099: anewarray 162
      // 09c: dup_x1
      // 09d: swap
      // 09e: bipush 1
      // 09f: swap
      // 0a0: aastore
      // 0a1: dup_x2
      // 0a2: dup_x2
      // 0a3: pop
      // 0a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a7: bipush 0
      // 0a8: swap
      // 0a9: aastore
      // 0aa: invokevirtual a/cH.n ([Ljava/lang/Object;)V
      // 0ad: aload 12
      // 0af: ifnonnull 114
      // 0b2: goto 0c0
      // 0b5: ldc2_w -8454780517282341270
      // 0b8: lload 4
      // 0ba: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/XB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: athrow
      // 0c0: aload 1
      // 0c1: aload 3
      // 0c2: bipush 0
      // 0c3: ldc2_w -8454698339885398704
      // 0c6: lload 4
      // 0c8: invokedynamic b (Ljava/lang/Object;IJJ)I bsm=a/XB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: lload 6
      // 0cf: dup2_x1
      // 0d0: pop2
      // 0d1: bipush 2
      // 0d2: anewarray 162
      // 0d5: dup_x1
      // 0d6: swap
      // 0d7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0da: bipush 1
      // 0db: swap
      // 0dc: aastore
      // 0dd: dup_x2
      // 0de: dup_x2
      // 0df: pop
      // 0e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e3: bipush 0
      // 0e4: swap
      // 0e5: aastore
      // 0e6: invokevirtual a/cH.p ([Ljava/lang/Object;)V
      // 0e9: aload 12
      // 0eb: ifnonnull 114
      // 0ee: goto 0fc
      // 0f1: ldc2_w -8454780517282341270
      // 0f4: lload 4
      // 0f6: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/XB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: athrow
      // 0fc: aload 0
      // 0fd: iload 2
      // 0fe: ldc2_w -8454130698939290373
      // 101: lload 4
      // 103: invokedynamic b (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/XB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: ldc2_w -8454780517282341270
      // 10c: lload 4
      // 10e: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/XB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: return
      // try (22 -> 51): 52 a/Pl
      // try (24 -> 83): 84 a/Pl
      // try (56 -> 115): 116 a/Pl
      // try (88 -> 126): 126 a/Pl
   }

   public Object m(cH var1, int var2) {
      long var3 = a ^ 41639212434650L;
      throw b<"b">(this, var2, -5584469724499154564L, var3);
   }

   static {
      long var9 = a ^ 50689502772805L;
      long var11 = var9 ^ 101506242153595L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[8];
      int var5 = 0;
      String var4 = "½å\u0085räXlHÇ°V°\u0099ºuP\u0010ôýw°ÓÙ49\u0006\u0099¸à¸h\u0004à ËÜ\u001eÖÜ\\n\u0081\u0087ù@lØ¬ß\u0012ô´ \u009f2úè¯ú1\u0091ñL¬\u00841\u0010\u0006j8JpÕ\u000e\u001aèÚÚ¿\u009d¢Çð ?kÞ\rÿé\u0095^\u008evaþÝ|¹1I\u008få<\u0014\u0082Q\u0006V\bj\u009c\"[Åé\u0010'aß\u001e\u0094Æ\u000fI»)\u009bzJ=\u008bF";
      int var6 = "½å\u0085räXlHÇ°V°\u0099ºuP\u0010ôýw°ÓÙ49\u0006\u0099¸à¸h\u0004à ËÜ\u001eÖÜ\\n\u0081\u0087ù@lØ¬ß\u0012ô´ \u009f2úè¯ú1\u0091ñL¬\u00841\u0010\u0006j8JpÕ\u000e\u001aèÚÚ¿\u009d¢Çð ?kÞ\rÿé\u0095^\u008evaþÝ|¹1I\u008få<\u0014\u0082Q\u0006V\bj\u009c\"[Åé\u0010'aß\u001e\u0094Æ\u000fI»)\u009bzJ=\u008bF"
         .length();
      char var3 = 16;
      int var14 = -1;

      label27:
      while (true) {
         String var15 = var4.substring(++var14, var14 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var15.getBytes("ISO-8859-1"));
            String var21 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var21;
                  if ((var14 += var3) >= var6) {
                     b = var7;
                     c = new ConcurrentHashMap();
                     E = new XB(var11);
                     return;
                  }

                  var3 = var4.charAt(var14);
                  break;
               default:
                  var7[var5++] = var21;
                  if ((var14 += var3) < var6) {
                     var3 = var4.charAt(var14);
                     continue label27;
                  }

                  var4 = "RdtÏshM\u000b\u009a ýK\u0006¤\"Õôã7}|)0\u0082½Á\u0095ë\u000e4Úp\u0010.³Ñ¯x\u001fò\u001dV\u0005\u0004f\u0089©1R";
                  var6 = "RdtÏshM\u000b\u009a ýK\u0006¤\"Õôã7}|)0\u0082½Á\u0095ë\u000e4Úp\u0010.³Ñ¯x\u001fò\u001dV\u0005\u0004f\u0089©1R".length();
                  var3 = ' ';
                  var14 = -1;
            }

            var15 = var4.substring(++var14, var14 + var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25754;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])e.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            e.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/XB", var11);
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
         throw new RuntimeException("a/XB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 52;
         case 1 -> 17;
         case 2 -> 62;
         case 3 -> 46;
         case 4 -> 18;
         case 5 -> 54;
         case 6 -> 5;
         case 7 -> 23;
         case 8 -> 15;
         case 9 -> 56;
         case 10 -> 7;
         case 11 -> 35;
         case 12 -> 61;
         case 13 -> 11;
         case 14 -> 59;
         case 15 -> 13;
         case 16 -> 2;
         case 17 -> 37;
         case 18 -> 51;
         case 19 -> 4;
         case 20 -> 0;
         case 21 -> 58;
         case 22 -> 38;
         case 23 -> 28;
         case 24 -> 34;
         case 25 -> 44;
         case 26 -> 40;
         case 27 -> 31;
         case 28 -> 45;
         case 29 -> 12;
         case 30 -> 6;
         case 31 -> 27;
         case 32 -> 8;
         case 33 -> 14;
         case 34 -> 21;
         case 35 -> 29;
         case 36 -> 43;
         case 37 -> 19;
         case 38 -> 41;
         case 39 -> 57;
         case 40 -> 16;
         case 41 -> 53;
         case 42 -> 3;
         case 43 -> 36;
         case 44 -> 30;
         case 45 -> 10;
         case 46 -> 50;
         case 47 -> 9;
         case 48 -> 60;
         case 49 -> 22;
         case 50 -> 26;
         case 51 -> 20;
         case 52 -> 49;
         case 53 -> 42;
         case 54 -> 24;
         case 55 -> 25;
         case 56 -> 55;
         case 57 -> 32;
         case 58 -> 47;
         case 59 -> 33;
         case 60 -> 48;
         case 61 -> 63;
         case 62 -> 1;
         default -> 39;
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

   private static void b() {
      f[0] = "09F<";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "i(\u0002\u0011[\u001fb'\u0013^<\u001dg,\f?\u0000\u0007L/6\u001f\u0000\u001dg:1\b\u0016\u0016s=\u001d\u001f\u001b";
      f[3] = "|@4J";
      f[4] = "R\u0002#R";
      f[5] = "\u0016yM\u001f";
      f[6] = "`S5M";
      f[7] = "\u000f2\u000b$";
      f[8] = "\u000ek9M";
      f[9] = "`7z\u000f?p\u0000";
      f[10] = "5)!Jpj>&0\u0005\u0011d5-4_";
      f[11] = "pm\u0011o";
      f[12] = "QFG7";
      f[13] = void.class;
      g[13] = "java/lang/Void";
      f[14] = "\u0000\u001at^\u000b}\u0002\u0004E\u000ev,COt\u0015\u001csT\u000e>gJi\u0000D7\r\u0015~A\u000eE";
      f[15] = "acC\u001b\u0019( (WNw8\\`\u0001N\u0018`6>\u0003J\u0015QecPJF;;aTGw";
      f[16] = ":d\u0003&T<>eSo0R\u0005$LnHi4 M>\u0001";
      f[17] = ",p\u00025hYs7\u0006:\r\b\u001c?\u0017>l\u0000 `P:c";
      f[18] = "$R=\u001cc\u001f&L\fO\u001eK$Vc\u0014t\u0015&Rn%'\u001cxAaU\u007f\u0011|Y\f";
      f[19] = "rzXT744s\u000b\u0003Q;LtR^56!7^\u00197Q";
      f[20] = "B -\u001d\u001e#\bz?\u0015/uxy7\u0005N/E3m\u0017F";
      f[21] = "WRMurr\u001d\b_}C\fm\u000bWm\"~PA\r\u007f*";
      f[22] = "\u001f#\u001c|\u007f8\u001d=- \u0002nH=\u0012|h>L=\u001cE;oN#\u001c/emJ.-z:?UsH;nnBL";
      f[23] = "t\u0018\u0004T`~v\u00065#\u001d*t\u001cZ\\wtv\u0018Wm$}(\u000bX\u001d|p,\u00135";
      f[24] = "\u0005\u0015^)]ND^J|3j8\u0016\u001c|\\\u0006RH\u001exQ7\u0007\u0017Lg\fRFC\u001dp3";
      f[25] = "z|,pW@xb\u001d\u0005*\u0016-b\"p@F)b,I\u0013\u0017+|,#M\u0015/q\u001dt\u0010U~}d5[A+\u0013,&SAza$sZ\u0015@";
      f[26] = "z\f\u001d#Fgx\u0012,B;3z\bC+Qmx\fN\u001a\u0002d&\u001fAjZi\"\u0007,";
      f[27] = "`I(;(^bW\u0019ZU\b7W&;?X3W(\u0002l\t1I(h2\u000b5D\u00199,]#Buc;L=&";
      f[28] = "Pr,w\u0003V\u001a(>\u007f2!j+6oSZWal}[";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, XB.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(711853997979156L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(711853997979156L, 0L);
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
            var23 = f(711853997979156L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 250 && var8 != '$' && var8 != 241 && var8 != 'R') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 227) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 241) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/XB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
