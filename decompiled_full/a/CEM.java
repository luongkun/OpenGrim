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
import java.util.Locale;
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

public enum CEM implements cX {
   F,
   n,
   Z,
   f,
   G,
   R,
   X,
   u,
   E,
   r,
   L,
   o,
   m,
   d,
   c,
   g,
   y,
   Y,
   w,
   j,
   U,
   x,
   s,
   I,
   W,
   P,
   S,
   q,
   N,
   i,
   z,
   V,
   K,
   a,
   l,
   b,
   v,
   e,
   T,
   k,
   C,
   t;

   private final String h = this.name().toLowerCase(Locale.ROOT);
   private static final long p = odd.dR(MethodHandles.lookup().lookupClass());
   private static final long[] A;
   private static final ConcurrentMap B;
   private static final Map D;
   private static final Object[] H = new Object[5];
   private static final String[] J = new String[5];

   public String f() {
      return this.h;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = p ^ 30925732004570L;
      long var22 = var20 ^ 79651372081249L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[42];
      int var17 = 0;
      String var16 = "n6Ñ\u009b».\u007fd)ýÈ0ÆõJ\u0004\nÿ\u0091\u007fÂ\u0080\u0082Q¤apC)\u0086ÏF\b,úvc\u0091\u0080L+\u0010\b¦mbð¤{\u0095\u0015TYEô]l0\u0010\u0019^kÙ\t®Tô+ù\u0081gÈ\u0093½á\u0010Å»t\u0091\\¡°D¾\u001d/\u001dÉê\u0095Å ÏÑÓCÚËÈ\u009a¬, R\u0084\u0012\u0099dô4c\u0001UÎÐ`\u0082§è-3ëà=\u0010°\u0018\u0091!°ûU|×Ì\u009a¡÷\u0002\u000eO\u0018´\u0096â¥Xé\u001e|]W#Rn\u000e\u009dI\u0017ÖÀÑ\u0082°\u0093\t\u0018ÏÑÓCÚËÈ\u009a\u0014©.gÚ`OXÂôç ¾XZ\u00ad\u0010çÕÄi>v{F!\u0099\u0081²4\u0098\u001dÍ\u0010î¡h&S| Îü§£?ñ>&ö\u0018Å»t\u0091\\¡°Dc,C¡bÕ\u0092e¥c\u0006/Á·Ú\f\u0018Tìþ!ñ\u00813²\u0088¼A\u0089\u0010_#\u0083èüBHÆªr×\u0018Tìþ!ñ\u00813²\u009d\u008fU\u009c²7.{9{¶\u0007ÜÙ«\u0098\u0010ÂÞZ$±\u0000h\u0098\u008d\u0081¦ÒC\u0000kl\u0010¤B~8ðOý\u009cö\u008e\u001d³\u0010\u001a@G\bP\u000bT35Ï²\r ÏÑÓCÚËÈ\u009a\u001al£\u0001kj¥°Î÷m&úCáw\u001c¿2Ã\fÎÒW ÏÑÓCÚËÈ\u009aµÒ\u009e\u0094bFã©s\u009d¸9=$æH\u000b\u009cDÛ\nº\u009cä\u0010\u0004\u000e91ë^\u0012¾FÐVÂÜ\u000b\u0015K\u0018Ó¸ñ(\u0097m\u0004ikQ¡b\u0005THxÂº\u0098QL\u0016>,\u0010ï2|ã\u0089½¿\nB³Ö{\u0083\u0082wÃ ÂÞZ$±\u0000h\u0098óÑ\u008203ßgÏá\u0002Ghã3æJ|-Ù}P\u0090\u001ed\u0018\u00067\u008al8u\u008aââ\u0088d`¢½æ\u009a 75\u0085î`æÆ\u0010j£\\\u0001ÔØr²È*¥\u0099*BÐ°\u0018\u0004\u000e91ë^\u0012¾2á0¨éhPî®\b\u00003d\u0084ºv\u0010ºç`|Ùâä\u0082&¦î\u001e\u0099ðL®\u0010*[\u0088aÂé\u0002ï½Ìyé\u0018¨åå\u0018\u0004\u000e91ë^\u0012¾\tÛ\u008d¡5Oö\u0086:Û)\u009cr\u0080àÑ\u0018n6Ñ\u009b».\u007fdRübLðç¡ðØk# {Yàû\u0010q¨\u008d¿Ïÿ\u0014Î\u0017îU\u0010K5\u0007\b\u0018Ó¸ñ(\u0097m\u0004ikQ¡b\u0005THxºðRá\"LØ \u0018b\u0087\"°Gg\u001f\u0088\u0006\u0092üí[\n¶y¯^\u009cXÃp\u0019| \u0004\u000e91ë^\u0012¾HÕzýï\u0005\u0080\u0086Æoè\u0095À®æ\u0093²à\u0099\u0003;oÈá \u0004\u000e91ë^\u0012¾HÕzýï\u0005\u0080\u0086\nja9P \u0014^ç\u0013UýæTA_\u0010>\u009d<Í £Kí¡SWi\fFs°\u0018\u0000·{> çÝtÖÔÅX£)\u0089\u0081¤%\u009e$\u008d¼\u009fÒ ÏÑÓCÚËÈ\u009a\u001al£\u0001kj¥°XM{XA\b\\n%+\bT£\u009a¬Ñ\u0018¤B~8ðOý\u009cA)Ðª\u009f\u0080³W}xX\u0002!¨\u00ad± n6Ñ\u009b».\u007fd)ýÈ0ÆõJ\u0004À\u0099_s¿\u008f\u00135\u0087Y\u0015ýKõÞ.";
      int var18 = "n6Ñ\u009b».\u007fd)ýÈ0ÆõJ\u0004\nÿ\u0091\u007fÂ\u0080\u0082Q¤apC)\u0086ÏF\b,úvc\u0091\u0080L+\u0010\b¦mbð¤{\u0095\u0015TYEô]l0\u0010\u0019^kÙ\t®Tô+ù\u0081gÈ\u0093½á\u0010Å»t\u0091\\¡°D¾\u001d/\u001dÉê\u0095Å ÏÑÓCÚËÈ\u009a¬, R\u0084\u0012\u0099dô4c\u0001UÎÐ`\u0082§è-3ëà=\u0010°\u0018\u0091!°ûU|×Ì\u009a¡÷\u0002\u000eO\u0018´\u0096â¥Xé\u001e|]W#Rn\u000e\u009dI\u0017ÖÀÑ\u0082°\u0093\t\u0018ÏÑÓCÚËÈ\u009a\u0014©.gÚ`OXÂôç ¾XZ\u00ad\u0010çÕÄi>v{F!\u0099\u0081²4\u0098\u001dÍ\u0010î¡h&S| Îü§£?ñ>&ö\u0018Å»t\u0091\\¡°Dc,C¡bÕ\u0092e¥c\u0006/Á·Ú\f\u0018Tìþ!ñ\u00813²\u0088¼A\u0089\u0010_#\u0083èüBHÆªr×\u0018Tìþ!ñ\u00813²\u009d\u008fU\u009c²7.{9{¶\u0007ÜÙ«\u0098\u0010ÂÞZ$±\u0000h\u0098\u008d\u0081¦ÒC\u0000kl\u0010¤B~8ðOý\u009cö\u008e\u001d³\u0010\u001a@G\bP\u000bT35Ï²\r ÏÑÓCÚËÈ\u009a\u001al£\u0001kj¥°Î÷m&úCáw\u001c¿2Ã\fÎÒW ÏÑÓCÚËÈ\u009aµÒ\u009e\u0094bFã©s\u009d¸9=$æH\u000b\u009cDÛ\nº\u009cä\u0010\u0004\u000e91ë^\u0012¾FÐVÂÜ\u000b\u0015K\u0018Ó¸ñ(\u0097m\u0004ikQ¡b\u0005THxÂº\u0098QL\u0016>,\u0010ï2|ã\u0089½¿\nB³Ö{\u0083\u0082wÃ ÂÞZ$±\u0000h\u0098óÑ\u008203ßgÏá\u0002Ghã3æJ|-Ù}P\u0090\u001ed\u0018\u00067\u008al8u\u008aââ\u0088d`¢½æ\u009a 75\u0085î`æÆ\u0010j£\\\u0001ÔØr²È*¥\u0099*BÐ°\u0018\u0004\u000e91ë^\u0012¾2á0¨éhPî®\b\u00003d\u0084ºv\u0010ºç`|Ùâä\u0082&¦î\u001e\u0099ðL®\u0010*[\u0088aÂé\u0002ï½Ìyé\u0018¨åå\u0018\u0004\u000e91ë^\u0012¾\tÛ\u008d¡5Oö\u0086:Û)\u009cr\u0080àÑ\u0018n6Ñ\u009b».\u007fdRübLðç¡ðØk# {Yàû\u0010q¨\u008d¿Ïÿ\u0014Î\u0017îU\u0010K5\u0007\b\u0018Ó¸ñ(\u0097m\u0004ikQ¡b\u0005THxºðRá\"LØ \u0018b\u0087\"°Gg\u001f\u0088\u0006\u0092üí[\n¶y¯^\u009cXÃp\u0019| \u0004\u000e91ë^\u0012¾HÕzýï\u0005\u0080\u0086Æoè\u0095À®æ\u0093²à\u0099\u0003;oÈá \u0004\u000e91ë^\u0012¾HÕzýï\u0005\u0080\u0086\nja9P \u0014^ç\u0013UýæTA_\u0010>\u009d<Í £Kí¡SWi\fFs°\u0018\u0000·{> çÝtÖÔÅX£)\u0089\u0081¤%\u009e$\u008d¼\u009fÒ ÏÑÓCÚËÈ\u009a\u001al£\u0001kj¥°XM{XA\b\\n%+\bT£\u009a¬Ñ\u0018¤B~8ðOý\u009cA)Ðª\u009f\u0080³W}xX\u0002!¨\u00ad± n6Ñ\u009b».\u007fd)ýÈ0ÆõJ\u0004À\u0099_s¿\u008f\u00135\u0087Y\u0015ýKõÞ."
         .length();
      char var15 = ' ';
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var16.substring(++var26, var26 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var38;
                  if ((var26 += var15) >= var18) {
                     D = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[37];
                     int var3 = 0;
                     String var4 = "äæ\u0081¨\u0088\b\u0016çÓ\u0098ø¹ÄÍkvÛÉzU½ÉÓ\u007fd\nE\u008c¶e\u0003õ$¡üô\\`2xY\u0081 8äÒxroÆ<\u0089\u0007.[\u0084êT\u007fx\u0095M\u0016ÏPÑÀªúõ\f\u0015\u0089ôÑÙ!\u000f\u0099\u009fÌ5 àà0å\" \u0010ÎïÏ\u0090tá¨^É*Ïª\u0003\u001a5F\u0092\u009añ8«£\u0002Òb×Ï¡?!èM¸ð\bË$\u0016wú\u0084_\u0085À²39z\nÙ\n[áÂ\u0093\u008cÎW\u000eý\u0091·OÔ\u0014¦lIBsG7\u0004\u0099éÓç\u0081U¿\u0097\u0086\u001dêëg'åËp-Ód0h\u0002ÁÔOëuò~ú\"8aeù\u009b\b_òë¥0mUÙû¯EsiM'ïÏ+ü×ôv(\u0083À\u0086FÍ¾?Ö\u0091´e@Ò\u00161¾Þ\u008b¸Fµ<\u00ad\u008bª\u0016µ¡[Õ\u007f1ïN¡âIayªtÃàz\u001e/$\u0091\u00999\u0015\u001cRâ\u0015A";
                     int var5 = "äæ\u0081¨\u0088\b\u0016çÓ\u0098ø¹ÄÍkvÛÉzU½ÉÓ\u007fd\nE\u008c¶e\u0003õ$¡üô\\`2xY\u0081 8äÒxroÆ<\u0089\u0007.[\u0084êT\u007fx\u0095M\u0016ÏPÑÀªúõ\f\u0015\u0089ôÑÙ!\u000f\u0099\u009fÌ5 àà0å\" \u0010ÎïÏ\u0090tá¨^É*Ïª\u0003\u001a5F\u0092\u009añ8«£\u0002Òb×Ï¡?!èM¸ð\bË$\u0016wú\u0084_\u0085À²39z\nÙ\n[áÂ\u0093\u008cÎW\u000eý\u0091·OÔ\u0014¦lIBsG7\u0004\u0099éÓç\u0081U¿\u0097\u0086\u001dêëg'åËp-Ód0h\u0002ÁÔOëuò~ú\"8aeù\u009b\b_òë¥0mUÙû¯EsiM'ïÏ+ü×ôv(\u0083À\u0086FÍ¾?Ö\u0091´e@Ò\u00161¾Þ\u008b¸Fµ<\u00ad\u008bª\u0016µ¡[Õ\u007f1ïN¡âIayªtÃàz\u001e/$\u0091\u00999\u0015\u001cRâ\u0015A"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var30 = var6;
                        var10001 = var3++;
                        long var42 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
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
                           long var47 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var30[var10001] = var47;
                                 if (var2 >= var5) {
                                    A = var6;
                                    B = new ConcurrentHashMap();
                                    F = new CEM();
                                    n = new CEM();
                                    Z = new CEM();
                                    f = new CEM();
                                    G = new CEM();
                                    R = new CEM();
                                    X = new CEM();
                                    u = new CEM();
                                    E = new CEM();
                                    r = new CEM();
                                    L = new CEM();
                                    o = new CEM();
                                    m = new CEM();
                                    d = new CEM();
                                    c = new CEM();
                                    g = new CEM();
                                    y = new CEM();
                                    Y = new CEM();
                                    w = new CEM();
                                    j = new CEM();
                                    U = new CEM();
                                    x = new CEM();
                                    s = new CEM();
                                    I = new CEM();
                                    W = new CEM();
                                    P = new CEM();
                                    S = new CEM();
                                    q = new CEM();
                                    N = new CEM();
                                    i = new CEM();
                                    z = new CEM();
                                    V = new CEM();
                                    K = new CEM();
                                    a = new CEM();
                                    l = new CEM();
                                    b = new CEM();
                                    v = new CEM();
                                    e = new CEM();
                                    T = new CEM();
                                    k = new CEM();
                                    C = new CEM();
                                    t = new CEM();
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\"i_*×Å\u0000\u008b( Ó,\u001a&\u0086¼";
                                 var5 = "\"i_*×Å\u0000\u008b( Ó,\u001a&\u0086¼".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var30 = var6;
                           var10001 = var3++;
                           var42 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var26);
                  break;
               default:
                  var11[var17++] = var38;
                  if ((var26 += var15) < var18) {
                     var15 = var16.charAt(var26);
                     continue label54;
                  }

                  var16 = "n6Ñ\u009b».\u007fd\u008c½\fK0g\u0018\u001dy¸õ\u0017$\u001f}ôü\u0090\u0010\u001f|\u0011\u0010Ò\u0010\u0095V/H\f6ô8Ò/T .*¡I";
                  var18 = "n6Ñ\u009b».\u007fd\u008c½\fK0g\u0018\u001dy¸õ\u0017$\u001f}ôü\u0090\u0010\u001f|\u0011\u0010Ò\u0010\u0095V/H\f6ô8Ò/T .*¡I".length();
                  var15 = ' ';
                  var26 = -1;
            }

            var27 = var16.substring(++var26, var26 + var15);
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13363;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = B.get(var14);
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
      long var5 = A[var3];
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
      Object[] var9 = (Object[])D.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            D.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CEM", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = B.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/CEM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (J[var4] != null) {
         return var4;
      }

      Object var5 = H[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 57;
         case 1 -> 43;
         case 2 -> 17;
         case 3 -> 28;
         case 4 -> 21;
         case 5 -> 9;
         case 6 -> 2;
         case 7 -> 29;
         case 8 -> 48;
         case 9 -> 60;
         case 10 -> 59;
         case 11 -> 6;
         case 12 -> 52;
         case 13 -> 61;
         case 14 -> 31;
         case 15 -> 16;
         case 16 -> 33;
         case 17 -> 39;
         case 18 -> 62;
         case 19 -> 4;
         case 20 -> 30;
         case 21 -> 13;
         case 22 -> 12;
         case 23 -> 7;
         case 24 -> 10;
         case 25 -> 56;
         case 26 -> 54;
         case 27 -> 50;
         case 28 -> 37;
         case 29 -> 45;
         case 30 -> 14;
         case 31 -> 27;
         case 32 -> 23;
         case 33 -> 1;
         case 34 -> 3;
         case 35 -> 41;
         case 36 -> 49;
         case 37 -> 58;
         case 38 -> 20;
         case 39 -> 26;
         case 40 -> 8;
         case 41 -> 19;
         case 42 -> 32;
         case 43 -> 18;
         case 44 -> 34;
         case 45 -> 36;
         case 46 -> 44;
         case 47 -> 0;
         case 48 -> 63;
         case 49 -> 38;
         case 50 -> 46;
         case 51 -> 55;
         case 52 -> 35;
         case 53 -> 47;
         case 54 -> 53;
         case 55 -> 25;
         case 56 -> 24;
         case 57 -> 15;
         case 58 -> 22;
         case 59 -> 51;
         case 60 -> 11;
         case 61 -> 40;
         case 62 -> 42;
         default -> 5;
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

      J[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      H[0] = "V\u001b~\u0011\u000e";
      H[1] = "^T\u0018pr?+t\u0013\u007fcpJz\u0018tg*>";
      H[2] = "z\u0014\u001c\u0001\u0010{lc";
      H[3] = "\u001blSYR\u0014\u0010cB\u00163\u001a\u001bhFL";
      H[4] = "94hX\u0002\u0016.z e.o\"%s\n\u0004\u00112;seXW5*k_\b\n8=\u001a";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = H[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(J[var4], false, CEM.class.getClassLoader());
            H[var4] = var5;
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
      Object var5 = H[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = J[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            H[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  H[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(246609903618576L, 0L);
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
      Object var5 = H[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = J[var4];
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
            H[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(246609903618576L, 0L);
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
                  H[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(246609903618576L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 239 && var8 != 255 && var8 != 'a' && var8 != 'W') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)H[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)H[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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
         throw new RuntimeException("a/CEM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
