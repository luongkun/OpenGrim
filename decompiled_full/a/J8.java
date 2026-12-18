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
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class J8 {
   public static final List<String> G;
   public static final String r;
   public static final String U;
   public static final String N;
   private static final Pattern g;
   private static final Pattern E;
   private static final Pattern J;
   private static final String m;
   private static final long a = odd.lY(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[12];
   private static final String[] h = new String[12];

   public static String E(String var0) {
      long var1 = a ^ 90939952267360L;
      long var3 = var1 ^ 48687519720687L;
      return b<"Ã">(
         new Object[]{g, var0, var3, a<"u">(18002, 5955845321008865685L ^ var1), a<"u">(27255, 6607736189909257624L ^ var1)}, -2901476050176644741L, var1
      );
   }

   public static String u(String var0) {
      long var1 = a ^ 101089124722270L;
      long var3 = var1 ^ 40693951283921L;
      return b<"Ã">(
         new Object[]{g, var0, var3, a<"u">(11082, 3409869677918464642L ^ var1), a<"u">(19505, 5647243607216279019L ^ var1)}, 8180203381591723845L, var1
      );
   }

   public static String y(String var0) {
      long var1 = a ^ 101449415860742L;
      long var3 = var1 ^ 38168866408073L;
      return b<"Ã">(
         new Object[]{g, var0, var3, a<"u">(10320, 7727749109623434705L ^ var1), a<"u">(15484, 56859208792226276L ^ var1)}, -730167982595847395L, var1
      );
   }

   public static String n(String var0) {
      long var1 = a ^ 39695160323592L;
      long var3 = var1 ^ 99953925048967L;
      return b<"Ã">(
         new Object[]{g, var0, var3, a<"u">(18897, 4695400167295565949L ^ var1), a<"u">(17440, 5766630857774386612L ^ var1)}, -444848900876417261L, var1
      );
   }

   public static String B(String var0) {
      long var1 = a ^ 115359661036948L;
      long var3 = var1 ^ 24297338990875L;
      return b<"Ã">(
         new Object[]{g, var0, var3, a<"u">(8277, 3510102241537495629L ^ var1), a<"u">(23870, 1760850574094823210L ^ var1)}, -4445096016349627249L, var1
      );
   }

   public static String Q(String var0) {
      long var1 = a ^ 70012699980898L;
      long var3 = var1 ^ 71878219714797L;
      return b<"Ã">(
         new Object[]{E, var0, var3, a<"u">(10884, 2194765999168338301L ^ var1), a<"u">(24744, 7300759092216460097L ^ var1)}, 7185933006655937913L, var1
      );
   }

   public static String q(String var0) {
      long var1 = a ^ 105977335221996L;
      long var3 = var1 ^ 33606721858147L;
      return b<"Ã">(
         new Object[]{J, var0, var3, a<"u">(28198, 8424016907745347411L ^ var1), a<"u">(24189, 7712364614561003269L ^ var1)}, 6428835901665470455L, var1
      );
   }

   public static String b(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/J8.a J
      // 03: ldc2_w 74056006189247
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: ldc2_w -7536996162305881692
      // 0c: lload 1
      // 0d: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/J8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12: pop
      // 13: aload 0
      // 14: sipush 22495
      // 17: ldc2_w 8433392444204626146
      // 1a: lload 1
      // 1b: lxor
      // 1c: invokedynamic u (IJ)Ljava/lang/String; bsm=a/J8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 24: ifne 48
      // 27: aload 0
      // 28: sipush 219
      // 2b: ldc2_w 9011409894889875425
      // 2e: lload 1
      // 2f: lxor
      // 30: invokedynamic u (IJ)Ljava/lang/String; bsm=a/J8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 38: ifeq 5d
      // 3b: goto 48
      // 3e: ldc2_w -7536900806188777504
      // 41: lload 1
      // 42: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/J8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: new java/lang/IllegalArgumentException
      // 4b: dup
      // 4c: aconst_null
      // 4d: pop
      // 4e: aconst_null
      // 4f: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 52: athrow
      // 53: ldc2_w -7536900806188777504
      // 56: lload 1
      // 57: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/J8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: aload 0
      // 5e: areturn
      // try (4 -> 25): 26 java/lang/IllegalArgumentException
      // try (17 -> 37): 37 java/lang/IllegalArgumentException
   }

   public static String T(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/J8.a J
      // 03: ldc2_w 106926728104701
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 34968423706226
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -7123183664444430896
      // 13: lload 1
      // 14: invokedynamic Ã (JJ)Z bsm=a/J8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: istore 5
      // 1b: getstatic a/J8.J Ljava/util/regex/Pattern;
      // 1e: aload 0
      // 1f: lload 3
      // 20: sipush 6526
      // 23: ldc2_w 8063326658824926235
      // 26: lload 1
      // 27: lxor
      // 28: invokedynamic u (IJ)Ljava/lang/String; bsm=a/J8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: sipush 28928
      // 30: ldc2_w 2906065472242457711
      // 33: lload 1
      // 34: lxor
      // 35: invokedynamic u (IJ)Ljava/lang/String; bsm=a/J8.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: bipush 5
      // 3b: anewarray 4
      // 3e: dup_x1
      // 3f: swap
      // 40: bipush 4
      // 41: swap
      // 42: aastore
      // 43: dup_x1
      // 44: swap
      // 45: bipush 3
      // 46: swap
      // 47: aastore
      // 48: dup_x2
      // 49: dup_x2
      // 4a: pop
      // 4b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e: bipush 2
      // 4f: swap
      // 50: aastore
      // 51: dup_x1
      // 52: swap
      // 53: bipush 1
      // 54: swap
      // 55: aastore
      // 56: dup_x1
      // 57: swap
      // 58: bipush 0
      // 59: swap
      // 5a: aastore
      // 5b: ldc2_w -7122775490351160346
      // 5e: lload 1
      // 5f: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=a/J8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: iload 5
      // 66: ifeq 99
      // 69: pop
      // 6a: getstatic a/J8.G Ljava/util/List;
      // 6d: aload 0
      // 6e: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 73: ifeq 98
      // 76: goto 83
      // 79: ldc2_w -7123095081135426142
      // 7c: lload 1
      // 7d: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/J8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: new java/lang/IllegalArgumentException
      // 86: dup
      // 87: aconst_null
      // 88: pop
      // 89: aconst_null
      // 8a: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 8d: athrow
      // 8e: ldc2_w -7123095081135426142
      // 91: lload 1
      // 92: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/J8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: aload 0
      // 99: areturn
      // try (14 -> 66): 67 java/lang/IllegalArgumentException
      // try (61 -> 78): 78 java/lang/IllegalArgumentException
   }

   public static String C(String var0) {
      long var1 = a ^ 98574991500817L;
      long var3 = var1 ^ 43246806254238L;

      try {
         b<"Ã">(new Object[]{J, var0, var3, a<"u">(25141, 7635554695044031397L ^ var1), a<"u">(23278, 386024729266838361L ^ var1)}, -1023748724981117174L, var1);
         if (var0.equals(a<"u">(7356, 7740267174138191165L ^ var1))) {
            b<"Ã">(a<"u">(7356, 7740267174138191165L ^ var1), -1024021956746658190L, var1);
            throw new IllegalArgumentException((String)null);
         } else {
            return var0;
         }
      } catch (IllegalArgumentException var5) {
         throw b<"Ã">(var5, -1024122118815065778L, var1);
      }
   }

   public static String d(String var0) {
      long var1 = a ^ 110266289037263L;
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < var0.length(); var4++) {
         char var5 = var0.charAt(var4);

         try {
            if (Character.isUpperCase(var5)) {
               var3.append((char)((int)e));
            }
         } catch (IllegalArgumentException var6) {
            throw b<"Ã">(var6, -4028562543540739952L, var1);
         }

         var3.append(Character.toUpperCase(var5));
      }

      return var3.toString();
   }

   private static String O(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/String
      // 11: astore 4
      // 13: pop
      // 14: getstatic a/J8.a J
      // 17: lload 1
      // 18: lxor
      // 19: lstore 1
      // 1a: aload 4
      // 1c: ifnull 3d
      // 1f: aload 0
      // 20: bipush 0
      // 21: aaload
      // 22: checkcast java/util/regex/Pattern
      // 25: aload 4
      // 27: invokevirtual java/util/regex/Pattern.matcher (Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;
      // 2a: invokevirtual java/util/regex/Matcher.matches ()Z
      // 2d: ifne 56
      // 30: goto 3d
      // 33: ldc2_w 7245701977269980170
      // 36: lload 1
      // 37: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/J8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: new java/lang/IllegalArgumentException
      // 40: dup
      // 41: aconst_null
      // 42: aconst_null
      // 43: aconst_null
      // 44: pop
      // 45: pop
      // 46: pop
      // 47: aconst_null
      // 48: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 4b: athrow
      // 4c: ldc2_w 7245701977269980170
      // 4f: lload 1
      // 50: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/J8.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aload 4
      // 58: areturn
      // try (17 -> 27): 28 java/lang/IllegalArgumentException
      // try (19 -> 43): 43 java/lang/IllegalArgumentException
   }

   static {
      long var14 = a ^ 111297300501732L;
      a();
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var14 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[35];
      int var10 = 0;
      String var9 = "\u0091ld\u000b°\u0089µzzt³Ùè·8\u0010\u008bó\u0003\u001d\u001fÈæ\u009bÆ\u0007\u001chI°qØ-¦Û¡\u008aIyð\u0010\tyO\u0088XO¿ÊÏ\u008dK\u0006#Ö\u009c3PXl\u009e©Ñô\u000b\u0092=\u001b\u0096\u008f\u0015ËK\u000b: \u009as`²D\u0083\u0098\u008b\u008af\u0000¡\u001bÓÑ»\u008d'7(E \bÃ\u0084\b5pS-£\u000b\u001eæÚ\u009dÑz\u0090%ÞÚy_\u0082§\u0015s2ô\u001c\u0089\u0002©\u0080ÔqzLx³\u0003\u0010É½àü\u0088E\u008cqÕ£/\u0014×\u0005m\n I\u0010ÙaÈh®J\u008dâºW¥N×NZsQ7y*\b\u008f\u0083(ë\u0081£<wÀ\u0018°?nQ'\u0092\n%9\u0095û\u009cî^ r|W\u0010µ\u0092\bÞ;XDä!Ü1ký¤\u001fë~£\f\u0000\u0085ö\u0015\u009c=\u008e\\\u0090b\u0002ú»ÙñÜ!\u000e¯äû²]\u000bCX7\u007f¾Êgà\u009f*ü\u0099m\u001dw\u0010\u0013\u0001;YÚbUñ\u001e\u008f\u0000¼M\u0004.qþ\t£Ìü ~©Hë<è¹i¹Pl-À\u0010Ü±\b©y\u0001s\u0006E\u0018Ã\u0092\f\u009ddd\u0010@òg\u0006Ä)ÀÉÄ'\u00ad¬ë4Ø¢`/esÉáú¤3pÓý§\u008c%QóØ¡\u0012\u0011hö7ô/½ÊX~c\u0012Þ¥f\u0096ê\u009b ?L2XÜ\u0006a\f\u0094¤rp\u001cïÜuµ\rSÜ*æ\u000b\u0003e \u00037ÏC\u0001\u007fÉ±;x#\u000bB\u00049\u0094\u008dú\\\u0001©Í{\\\tH\rÍ3$z\u000b H©}\u0084¤§\u0093ãð§ñs¦Jí¸\bÿ\u0082ÎhQWÄ\u00ad°;-\u009eEN¦\u0010ëãÝ\u0086×W8ÙØçe\u0011H¸o!\u0010c¯X\u008b!J³!Ó$Ñ\u0089Ü¼u¥0ø\u0003êxíÆ\u009e¼ã\u009c;Ùh\u0012ï\u0085\rÖ\bìÞùIÂÒmñ?ÞÆ\f\u0015Ù\u001c]ÝLàcb\u0097Ü(yAx.v\u0010ú\u008b'9+¢\u009bÆ¯\u0007\u0014¶\u0083/sØ8¢Y¶\u001e\u0092\u0080×\u009bh\u001d\bª?\u0090ö<\u0085c~±\u0082\u0092üÌÿ\u009fÓ÷ËkðÞ}\u001e\"`r0´\u0097mí¬2æT\u008e^,\u0099×ÇWmô,\u0010\u0006¦Þ\u009dB\u0093>¶ËA_V>!\u00997 ~¶\u0012s¿¬¬K5óB¾\u001e\u0098ª\u0005t%¾ÎPm\u008aÑb¹½W£Ø6\u0001P¡w,\u001d¿§ä\u0016ù\u0084Ów*\u009d@SCEH\u0003xá¨\u0019\fÆ\u0001\u0087\u00ad]g3ÜÚÔ?D\b-&\u0002\u008e\u008dZÖ\u008e\u0094I¡ß\rBN\u0005Æ(DÌM±µig\u001aWtÖ*âv¶D<w×måü{¤\u0010\u001fò\u000fLÌ¿¸|þ\u009d©Ð±\u00992]HT×hô\u0089\u0089®hº\u009a\u000e\n\u0095÷\u0086q\u0088\u0085Ú\u001a)\u009b1\u0005Æý\u0098\u008f\u001f\u0094¸\u009e¦Ä®i`©Fñ\u0092|`\u0000NØý\u0093Dj\u0082H\u0015\u007fØ\u008e\u0084Fi\u0092 O@=ë\u009f+K)KSÍ\u0010O£\"Y5\u009dÆ\u0001Úð\u0096)\u001da\u0099ÿ\u0010¾ õ5þ´ù·î\u0080\u0011gn\u0000\u0099½ q^ñzXý@zÃ~¬\u0002¨\u0083/¾yæÈÎðÌüb\\ò\u0091÷öv\u0085½X8b\u0092\u007f\u0010Ä4vö\u0012\u0088bo\u0080áTPñÏûW<\\&j*ð\u00174µÎ¿¾.Aø\u0000\u0010´<·\u007f\u0098ï\u0004ü©V¸}T°\u009aDµ\u0089èo\u000f\u001eÒ'7Ös(\u0091×ÿ\u0098m\u0004ÊfÁ\u0014\rå\u0090MZ\u0017\u00908´vÎu\u0010ZìÉg=ç\u0014\u0018¬V\u001fÄDp;\u000bX\u0002\u0091rñÝ\u009a\u0098\"êé\u000eiÕ¼ÿ\u0016\u00ado=\u008cë\u0080ÕÑ\u0001\r¥×\u0090C\u0098\u0011ñG\u00942\u001f¿Ú\u009c´À<1\u008d\u0016gmÞ¡`àâÉüÅ\u0082ë\u0013]hÅkrÜ\u0005ô±@Ì\\Ú\u0084#Í¬8:c\u0092Þa±^ö U¦\u0010\\n\u009d\r¦Ò·\u000bØ\u001d<:Z¤C>\u0010r\u0097\u0002\u0001O3âÐß1H1\u0082RÄ\u001f îÍ½\u0016EV%ÝP0º)èt5í\u008fÒ W¼È|<\u0094Í®«Ãb´,\u0010Í\u0091ìÞHpU(&\u0003\u0081¥]\u0007>\u00818}ÆÜ¡\u001bA\u0084Ï5Ìûåþa\u0082ù4\t:NIø\u00002mä\u0092bM\u008e\u0091XO~ó¥é'\u007f³ê\u000e\u001d´/A¤\u00980m\u0019\u0015É\u0006.ÓHpD\u0083;JW6ÌªýÝ%¦b%Ï*Ë§ÏÐv\u0005I@mt~\u0092nÈ\u0090\u009cI¯îÇÐ ae<³7$Æ\u0002\u0086´~øúS\u0016x»X1\u0006A³<Ú1\u001a\u0099\u000fÇé´Ç\u000e";
      int var11 = "\u0091ld\u000b°\u0089µzzt³Ùè·8\u0010\u008bó\u0003\u001d\u001fÈæ\u009bÆ\u0007\u001chI°qØ-¦Û¡\u008aIyð\u0010\tyO\u0088XO¿ÊÏ\u008dK\u0006#Ö\u009c3PXl\u009e©Ñô\u000b\u0092=\u001b\u0096\u008f\u0015ËK\u000b: \u009as`²D\u0083\u0098\u008b\u008af\u0000¡\u001bÓÑ»\u008d'7(E \bÃ\u0084\b5pS-£\u000b\u001eæÚ\u009dÑz\u0090%ÞÚy_\u0082§\u0015s2ô\u001c\u0089\u0002©\u0080ÔqzLx³\u0003\u0010É½àü\u0088E\u008cqÕ£/\u0014×\u0005m\n I\u0010ÙaÈh®J\u008dâºW¥N×NZsQ7y*\b\u008f\u0083(ë\u0081£<wÀ\u0018°?nQ'\u0092\n%9\u0095û\u009cî^ r|W\u0010µ\u0092\bÞ;XDä!Ü1ký¤\u001fë~£\f\u0000\u0085ö\u0015\u009c=\u008e\\\u0090b\u0002ú»ÙñÜ!\u000e¯äû²]\u000bCX7\u007f¾Êgà\u009f*ü\u0099m\u001dw\u0010\u0013\u0001;YÚbUñ\u001e\u008f\u0000¼M\u0004.qþ\t£Ìü ~©Hë<è¹i¹Pl-À\u0010Ü±\b©y\u0001s\u0006E\u0018Ã\u0092\f\u009ddd\u0010@òg\u0006Ä)ÀÉÄ'\u00ad¬ë4Ø¢`/esÉáú¤3pÓý§\u008c%QóØ¡\u0012\u0011hö7ô/½ÊX~c\u0012Þ¥f\u0096ê\u009b ?L2XÜ\u0006a\f\u0094¤rp\u001cïÜuµ\rSÜ*æ\u000b\u0003e \u00037ÏC\u0001\u007fÉ±;x#\u000bB\u00049\u0094\u008dú\\\u0001©Í{\\\tH\rÍ3$z\u000b H©}\u0084¤§\u0093ãð§ñs¦Jí¸\bÿ\u0082ÎhQWÄ\u00ad°;-\u009eEN¦\u0010ëãÝ\u0086×W8ÙØçe\u0011H¸o!\u0010c¯X\u008b!J³!Ó$Ñ\u0089Ü¼u¥0ø\u0003êxíÆ\u009e¼ã\u009c;Ùh\u0012ï\u0085\rÖ\bìÞùIÂÒmñ?ÞÆ\f\u0015Ù\u001c]ÝLàcb\u0097Ü(yAx.v\u0010ú\u008b'9+¢\u009bÆ¯\u0007\u0014¶\u0083/sØ8¢Y¶\u001e\u0092\u0080×\u009bh\u001d\bª?\u0090ö<\u0085c~±\u0082\u0092üÌÿ\u009fÓ÷ËkðÞ}\u001e\"`r0´\u0097mí¬2æT\u008e^,\u0099×ÇWmô,\u0010\u0006¦Þ\u009dB\u0093>¶ËA_V>!\u00997 ~¶\u0012s¿¬¬K5óB¾\u001e\u0098ª\u0005t%¾ÎPm\u008aÑb¹½W£Ø6\u0001P¡w,\u001d¿§ä\u0016ù\u0084Ów*\u009d@SCEH\u0003xá¨\u0019\fÆ\u0001\u0087\u00ad]g3ÜÚÔ?D\b-&\u0002\u008e\u008dZÖ\u008e\u0094I¡ß\rBN\u0005Æ(DÌM±µig\u001aWtÖ*âv¶D<w×måü{¤\u0010\u001fò\u000fLÌ¿¸|þ\u009d©Ð±\u00992]HT×hô\u0089\u0089®hº\u009a\u000e\n\u0095÷\u0086q\u0088\u0085Ú\u001a)\u009b1\u0005Æý\u0098\u008f\u001f\u0094¸\u009e¦Ä®i`©Fñ\u0092|`\u0000NØý\u0093Dj\u0082H\u0015\u007fØ\u008e\u0084Fi\u0092 O@=ë\u009f+K)KSÍ\u0010O£\"Y5\u009dÆ\u0001Úð\u0096)\u001da\u0099ÿ\u0010¾ õ5þ´ù·î\u0080\u0011gn\u0000\u0099½ q^ñzXý@zÃ~¬\u0002¨\u0083/¾yæÈÎðÌüb\\ò\u0091÷öv\u0085½X8b\u0092\u007f\u0010Ä4vö\u0012\u0088bo\u0080áTPñÏûW<\\&j*ð\u00174µÎ¿¾.Aø\u0000\u0010´<·\u007f\u0098ï\u0004ü©V¸}T°\u009aDµ\u0089èo\u000f\u001eÒ'7Ös(\u0091×ÿ\u0098m\u0004ÊfÁ\u0014\rå\u0090MZ\u0017\u00908´vÎu\u0010ZìÉg=ç\u0014\u0018¬V\u001fÄDp;\u000bX\u0002\u0091rñÝ\u009a\u0098\"êé\u000eiÕ¼ÿ\u0016\u00ado=\u008cë\u0080ÕÑ\u0001\r¥×\u0090C\u0098\u0011ñG\u00942\u001f¿Ú\u009c´À<1\u008d\u0016gmÞ¡`àâÉüÅ\u0082ë\u0013]hÅkrÜ\u0005ô±@Ì\\Ú\u0084#Í¬8:c\u0092Þa±^ö U¦\u0010\\n\u009d\r¦Ò·\u000bØ\u001d<:Z¤C>\u0010r\u0097\u0002\u0001O3âÐß1H1\u0082RÄ\u001f îÍ½\u0016EV%ÝP0º)èt5í\u008fÒ W¼È|<\u0094Í®«Ãb´,\u0010Í\u0091ìÞHpU(&\u0003\u0081¥]\u0007>\u00818}ÆÜ¡\u001bA\u0084Ï5Ìûåþa\u0082ù4\t:NIø\u00002mä\u0092bM\u008e\u0091XO~ó¥é'\u007f³ê\u000e\u001d´/A¤\u00980m\u0019\u0015É\u0006.ÓHpD\u0083;JW6ÌªýÝ%¦b%Ï*Ë§ÏÐv\u0005I@mt~\u0092nÈ\u0090\u009cI¯îÇÐ ae<³7$Æ\u0002\u0086´~øúS\u0016x»X1\u0006A³<Ú1\u001a\u0099\u000fÇé´Ç\u000e"
         .length();
      char var8 = '(';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var9.substring(++var17, var17 + var8);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var12[var10++] = var26;
                  if ((var17 += var8) >= var11) {
                     b = var12;
                     c = new ConcurrentHashMap();
                     r = a<"u">(8349, 148395059823219706L ^ var14);
                     m = a<"u">(12587, 6914291095908123205L ^ var14);
                     N = a<"u">(22707, 2586584912401296326L ^ var14);
                     U = a<"u">(16728, 1346559037541642802L ^ var14);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -5201251239413563196L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var30 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     e = var30;
                     G = List.of(
                        a<"u">(7140, 5651790214848882829L ^ var14),
                        a<"u">(29930, 5480311947919509405L ^ var14),
                        a<"u">(28915, 2676784261460607880L ^ var14),
                        a<"u">(23122, 3217709985859594539L ^ var14),
                        a<"u">(25302, 7943777188497117626L ^ var14),
                        a<"u">(13872, 229542458600490318L ^ var14),
                        a<"u">(300, 534211673054130781L ^ var14)
                     );
                     g = Pattern.compile(a<"u">(6069, 2993991447445513432L ^ var14));
                     E = Pattern.compile(a<"u">(11921, 6162695423679962611L ^ var14));
                     J = Pattern.compile(a<"u">(6407, 8015509764355369588L ^ var14));
                     return;
                  }

                  var8 = var9.charAt(var17);
                  break;
               default:
                  var12[var10++] = var26;
                  if ((var17 += var8) < var11) {
                     var8 = var9.charAt(var17);
                     continue label37;
                  }

                  var9 = "Ä?°\u009bk\u0093Á½`\u0084øÏ¾xGs\u0010\u008f]k$$I>l¹þjÙ\u0096³\u008cq";
                  var11 = "Ä?°\u009bk\u0093Á½`\u0084øÏ¾xGs\u0010\u008f]k$$I>l¹þjÙ\u0096³\u008cq".length();
                  var8 = 16;
                  var17 = -1;
            }

            var18 = var9.substring(++var17, var17 + var8);
            var10001 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28764;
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
         throw new RuntimeException("a/J8", var11);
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
         throw new RuntimeException("a/J8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 20;
         case 1 -> 59;
         case 2 -> 57;
         case 3 -> 25;
         case 4 -> 28;
         case 5 -> 23;
         case 6 -> 52;
         case 7 -> 42;
         case 8 -> 51;
         case 9 -> 30;
         case 10 -> 36;
         case 11 -> 34;
         case 12 -> 33;
         case 13 -> 38;
         case 14 -> 11;
         case 15 -> 3;
         case 16 -> 0;
         case 17 -> 12;
         case 18 -> 16;
         case 19 -> 49;
         case 20 -> 45;
         case 21 -> 4;
         case 22 -> 7;
         case 23 -> 27;
         case 24 -> 32;
         case 25 -> 63;
         case 26 -> 43;
         case 27 -> 1;
         case 28 -> 47;
         case 29 -> 8;
         case 30 -> 31;
         case 31 -> 50;
         case 32 -> 2;
         case 33 -> 14;
         case 34 -> 29;
         case 35 -> 56;
         case 36 -> 17;
         case 37 -> 13;
         case 38 -> 15;
         case 39 -> 54;
         case 40 -> 37;
         case 41 -> 44;
         case 42 -> 46;
         case 43 -> 22;
         case 44 -> 40;
         case 45 -> 62;
         case 46 -> 53;
         case 47 -> 6;
         case 48 -> 55;
         case 49 -> 48;
         case 50 -> 24;
         case 51 -> 35;
         case 52 -> 5;
         case 53 -> 9;
         case 54 -> 39;
         case 55 -> 10;
         case 56 -> 18;
         case 57 -> 58;
         case 58 -> 21;
         case 59 -> 61;
         case 60 -> 60;
         case 61 -> 19;
         case 62 -> 26;
         default -> 41;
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
      f[0] = ",R\ns";
      f[1] = "C\u001801Jp68;>[?W605_e#";
      f[2] = "./wdU\u000e% f+(\u00166'ob";
      f[3] = "\u0006=`zAr\r2q5&r\u00009qz\u0003_\u001e;cv\np\u0018\u0019nx\nn\u00185yu";
      f[4] = "\u0001)S5";
      f[5] = boolean.class;
      h[5] = "java/lang/Boolean";
      f[6] = "oXPBEndWA\r$`o\\EW";
      f[7] = "LjK@'dRhF~\f\u000f\u00117M\u00010i\u0012p\u0015GK6W0M\u00185k\u0018c\r~";
      f[8] = "?R\u000e\u000bnm!P\u00035{\u0006bJ\u000e\u000edx?\u0005]N\u0002?$\b\bS|bk[H5";
      f[9] = "5~:d5#2x~0N\u001b\u000e):)\"$mvx3vD";
      f[10] = "L'Va&\u0015R%[_#~\u0012'\u00128{AJ<RcJDO9\fnu\u001cTyW_";
      f[11] = "M\u0016\u0018p\u0012sS\u0014\u0015N\u0012\u0018\u0010\u000e\u0018u\u0018fMAK5~!VL\u001e(\u0000|\u0019\u001f^N";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, J8.class.getClassLoader());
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
            var12 = b(444840071150607L, 0L);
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(444840071150607L, 0L);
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
            var23 = b(444840071150607L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 193 && var8 != 211 && var8 != 233 && var8 != 't') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 195) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 233) {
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
         throw new RuntimeException("a/J8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
