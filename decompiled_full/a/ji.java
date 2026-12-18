package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jspecify.annotations.Nullable;

class ji implements Consumer<So> {
   private final Consumer<RE> L;
   private @Nullable rq f;
   private Gz a;
   private ls j;
   private float t;
   private static final long b = odd.Eq(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);

   private ji(long var1) {
      var1 = b ^ var1;
      long var3 = var1 ^ 2525293034017L;
      super();
      this.L = this::D;
      this.a = Gz.G;
      this.j = ls.G(0.0, 0.0);
   }

   private void Y(Object[] var1) {
      this.f = (rq)var1[0];
      this.a = (Gz)var1[1];
      this.j = (ls)var1[2];
      this.t = (Float)var1[3];
   }

   public void H(So var1) {
      long var2 = b ^ 117997102275347L;
      var1.W(a<"d">(16877, 7059445198551752819L ^ var2), this.f.T(), CB.Y);
      var1.H(this.L);
   }

   private void D(long var1, RE var3) {
      var1 = b ^ var1;
      var3.N(a<"d">(1670, 9095709349154241744L ^ var1), w8.K.S());
      var3.O(a<"d">(11518, 2577443656227034798L ^ var1), this.t);
      var3.S(a<"d">(23186, 5262724564254810311L ^ var1), 1.0F, 1.0F, 1.0F, 1.0F);
      var3.N(a<"d">(11208, 71266221256511899L ^ var1), G5.N.e());
      var3.l(a<"d">(15476, 6752229087117411882L ^ var1), (float)this.j.Y(), (float)this.j.U());
      var3.C(a<"d">(6888, 4992683212619915445L ^ var1), Gz.G);
      var3.q(a<"d">(21333, 7976882497933273354L ^ var1), fo.d());
      var3.C(a<"d">(7818, 708292248807482584L ^ var1), this.a);
      var3.l(a<"d">(21081, 3124347289316026369L ^ var1), 1.0F, 1.0F);
      var3.N(a<"d">(14768, 7161273050139395050L ^ var1), 0);
      var3.N(a<"d">(22248, 6130002945392733361L ^ var1), 0);
      var3.N(a<"d">(4685, 8063360475181983766L ^ var1), 0);
      var3.N(a<"d">(1751, 3259459762508840070L ^ var1), 0);
      var3.S(a<"d">(30669, 8567383542739160474L ^ var1), 0.0F, 0.0F, 0.0F, 0.0F);
      var3.y(a<"d">(16006, 7848089982214407386L ^ var1), 0.0F, 0.0F, 0.0F);
   }

   static {
      long var0 = b ^ 23894597516851L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[16];
      int var7 = 0;
      String var6 = "YòüÑªÆõ£c#\u009fÔÑ\u00ad¡Û³eè´\u0081\u001fÝq,\u0095ªéLH»ß\u008aSòja\u00adû.8¬ÊIä§\fô7;7æp>\u0004è«®C4ä;î\u009buUï\u0089\u009b\f¿Ô\\\u0090b\u0012\u0097÷à\u0080~µí\u0081à\u0092\u0004*6\u0010d\"hEá¡ð\u0018\u000e\u0012Ñ*±\u007ft\u0093_²ö<©¸\u009e\u0083\u0018\u0019E¦+<©´ r¿põ\u009fZø\rS\u0011aj\u0019J+P%jÐùÜý9ÊP_M\u008f\u0013&iØ(\fë\b\u0094o¿H\u0005\u008f´\u00943{Bc/\u00812^´â\u008d\u009d\u0095êý\u008fTz\u0085\u0005%Í\u0012éiÚN\u0006. F\u000e\u0000\u0094ý4a=Ï\tô'v×\u008fÓW1ÆâïïÚ\u0092z;4âËÏ\u009fª(\u0007'ú\u008akñ\u0084\u0098/ÒJ*pï\u009bý£èZx\u000b{-7·¸\u001f\u009bNý \u0018Òæ\u0007A\u0089\u009bðû \u000eþ¤\u001e×\u0091?\u0017R\u000f W¿¼&;\u0017uáR9å\u0087%\u0016±n\u0011\u00933c¿ ³\u0091÷~Á\u0086©_nÛ`\u0085(Ê»»v«{\u0004%÷\u009dPU`q\u001a«¬4Ö\u0018×9£Öd£\u0083\u009bÊ\u009cÄBi\u009a\u001f\u009fm¥J'A§d\u0085 \u009dò\u009aôóæ\u0098^nýÅ\u0091Q½\u0006[@¹Ê\u00041\u008cQ\n\u000b?\u0004\u0007\u0013P7h(°¤j\u007f¡lVEïá(\u001b\u0013\u0001s2)¶1ìº\u0088Z«æ\u0086ÙÅ~\u0002UcÃÅü\u0089\u0004§\u0094!\u0018ÞâebheÙÕ4)\u0094\u000fÛÉ-îD\u009e\u0018[ø7\u0014l\u0018©´*u\u008f)Ñ\u009a#Æà¥ÂÃû=3\u0092Mù~h\u000e\b";
      int var8 = "YòüÑªÆõ£c#\u009fÔÑ\u00ad¡Û³eè´\u0081\u001fÝq,\u0095ªéLH»ß\u008aSòja\u00adû.8¬ÊIä§\fô7;7æp>\u0004è«®C4ä;î\u009buUï\u0089\u009b\f¿Ô\\\u0090b\u0012\u0097÷à\u0080~µí\u0081à\u0092\u0004*6\u0010d\"hEá¡ð\u0018\u000e\u0012Ñ*±\u007ft\u0093_²ö<©¸\u009e\u0083\u0018\u0019E¦+<©´ r¿põ\u009fZø\rS\u0011aj\u0019J+P%jÐùÜý9ÊP_M\u008f\u0013&iØ(\fë\b\u0094o¿H\u0005\u008f´\u00943{Bc/\u00812^´â\u008d\u009d\u0095êý\u008fTz\u0085\u0005%Í\u0012éiÚN\u0006. F\u000e\u0000\u0094ý4a=Ï\tô'v×\u008fÓW1ÆâïïÚ\u0092z;4âËÏ\u009fª(\u0007'ú\u008akñ\u0084\u0098/ÒJ*pï\u009bý£èZx\u000b{-7·¸\u001f\u009bNý \u0018Òæ\u0007A\u0089\u009bðû \u000eþ¤\u001e×\u0091?\u0017R\u000f W¿¼&;\u0017uáR9å\u0087%\u0016±n\u0011\u00933c¿ ³\u0091÷~Á\u0086©_nÛ`\u0085(Ê»»v«{\u0004%÷\u009dPU`q\u001a«¬4Ö\u0018×9£Öd£\u0083\u009bÊ\u009cÄBi\u009a\u001f\u009fm¥J'A§d\u0085 \u009dò\u009aôóæ\u0098^nýÅ\u0091Q½\u0006[@¹Ê\u00041\u008cQ\n\u000b?\u0004\u0007\u0013P7h(°¤j\u007f¡lVEïá(\u001b\u0013\u0001s2)¶1ìº\u0088Z«æ\u0086ÙÅ~\u0002UcÃÅü\u0089\u0004§\u0094!\u0018ÞâebheÙÕ4)\u0094\u000fÛÉ-îD\u009e\u0018[ø7\u0014l\u0018©´*u\u008f)Ñ\u009a#Æà¥ÂÃû=3\u0092Mù~h\u000e\b"
         .length();
      char var5 = '(';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new ConcurrentHashMap();
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u0087\u008c>TäÅ\u0004¡\u008d\u008b}\u0000¸J7S¯UZÝgp¯[J\u0004|³É(\u0097%+CæÜ¸må!ëBIqmßÖK\u0018ã\b\u000fz\u0095Ê?BÞpUÜQå%©ä]CÛR\u0010Èª";
                  var8 = "\u0087\u008c>TäÅ\u0004¡\u008d\u008b}\u0000¸J7S¯UZÝgp¯[J\u0004|³É(\u0097%+CæÜ¸må!ëBIqmßÖK\u0018ã\b\u000fz\u0095Ê?BÞpUÜQå%©ä]CÛR\u0010Èª"
                     .length();
                  var5 = '0';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29496;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = d.get(var10);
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
         throw new RuntimeException("a/ji", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = c[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = d.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/ji" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
