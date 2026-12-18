package a;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class li {
   public static final CND b;
   public static final CND M;
   public static final CND G;
   public static final CND I;
   public static final CND z;
   public static final CND d;
   public static final CND S;
   public static final CND t;
   public static final CND w;
   public static final CND g;
   public static final CND v;
   public static final CND j;
   public static final CND L;
   public static final CND V;
   public static final CND C;
   public static final CND m;
   public static final CND x;
   public static final CND c;
   public static final CND K;
   public static final CND h;
   public static final CND y;
   public static final CND Z;

   static {
      long var9 = odd.U(MethodHandles.lookup().lookupClass()) ^ 139422776053923L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var9 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[22];
      int var6 = 0;
      String var5 = "¶.ê/!\u0010\u0006\u0015Þnq.¹\u0090\u001fB\u0010õÊ»\u008eßî*¥\u001f%ìs\u0087\u001eA\u0081\u0010y\u0018\u0083ëÉúA*¹~ååÀ\u0099L¯\blGµîæ<De\u0018ê\u008fñÄØ\u009b\u0015ß¤QÏê\u0012¤çU¹±Øf\u000fµ\\\u009a\u0010\b\u0088g ßÂñAÄ\u0090©\u0091gÔ9f\bLøUz\u0086ëÅ$\u0010ê\u008fñÄØ\u009b\u0015ß\u0098Wü\u0013\u008bå\rù\bºÃ`Þ\u008d\u0090\u008b¡\u0010\u0083Gi6Ìp´i\u0004\u0019cCéM@\u0005\u0010<5þ5p¸W<¥\u00069ùØääñ\u0010\u0088UÊ\u0080í¶Iíýb\u0084`¿ EÑ\b5¼}ÚÞþ\u009a\u0093\u0010«E\u0083oÈrsWÇ«\u0098¯\u0002ïk\u0017\bLqÑ÷¯L\u009d&\u0010§\u0095æÿÄ¸|L>~\u0094´ì2iq\u0018Ü\u0097¿uÒÍnõÕ\\\u0007±SmÃÙ\u0096\u0081ù\u0088JÙi\u0081\b¬ Ä\u007få\u0097jÎ\b\u000f\u000f¬!Þvºf\u0010h\u0002\u0084\u0015Úÿ\u0006Y\u0016\u009d\u0001>Áé\u000eÉ";
      int var7 = "¶.ê/!\u0010\u0006\u0015Þnq.¹\u0090\u001fB\u0010õÊ»\u008eßî*¥\u001f%ìs\u0087\u001eA\u0081\u0010y\u0018\u0083ëÉúA*¹~ååÀ\u0099L¯\blGµîæ<De\u0018ê\u008fñÄØ\u009b\u0015ß¤QÏê\u0012¤çU¹±Øf\u000fµ\\\u009a\u0010\b\u0088g ßÂñAÄ\u0090©\u0091gÔ9f\bLøUz\u0086ëÅ$\u0010ê\u008fñÄØ\u009b\u0015ß\u0098Wü\u0013\u008bå\rù\bºÃ`Þ\u008d\u0090\u008b¡\u0010\u0083Gi6Ìp´i\u0004\u0019cCéM@\u0005\u0010<5þ5p¸W<¥\u00069ùØääñ\u0010\u0088UÊ\u0080í¶Iíýb\u0084`¿ EÑ\b5¼}ÚÞþ\u009a\u0093\u0010«E\u0083oÈrsWÇ«\u0098¯\u0002ïk\u0017\bLqÑ÷¯L\u009d&\u0010§\u0095æÿÄ¸|L>~\u0094´ì2iq\u0018Ü\u0097¿uÒÍnõÕ\\\u0007±SmÃÙ\u0096\u0081ù\u0088JÙi\u0081\b¬ Ä\u007få\u0097jÎ\b\u000f\u000f¬!Þvºf\u0010h\u0002\u0084\u0015Úÿ\u0006Y\u0016\u009d\u0001>Áé\u000eÉ"
         .length();
      char var4 = 16;
      int var12 = -1;

      label28:
      while (true) {
         String var13 = var5.substring(++var12, var12 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var19;
                  if ((var12 += var4) >= var7) {
                     b = CND.n(var0[10]);
                     M = CND.n(var0[18]);
                     G = CND.n(var0[19]);
                     I = CND.n(var0[14]);
                     z = CND.n(var0[6]);
                     d = CND.n(var0[9]);
                     S = CND.n(var0[20]);
                     t = CND.n(var0[4]);
                     w = CND.n(var0[7]);
                     g = CND.n(var0[21]);
                     v = CND.n(var0[1]);
                     j = CND.n(var0[15]);
                     L = CND.n(var0[17]);
                     V = CND.n(var0[3]);
                     C = CND.n(var0[5]);
                     m = CND.n(var0[13]);
                     x = CND.n(var0[11]);
                     c = CND.n(var0[2]);
                     K = CND.n(var0[12]);
                     h = CND.n(var0[16]);
                     y = CND.n(var0[0]);
                     Z = CND.n(var0[8]);
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var19;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label28;
                  }

                  var5 = "¾\u0097\u001e8ö\u0014\u0085ð\u0080Þ*|eBýf\u0010¼êF\rù\u008d\u001fÔ`=\u001e¹¶ú\u0010\u0092";
                  var7 = "¾\u0097\u001e8ö\u0014\u0085ð\u0080Þ*|eBýf\u0010¼êF\rù\u008d\u001fÔ`=\u001e¹¶ú\u0010\u0092".length();
                  var4 = 16;
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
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
}
