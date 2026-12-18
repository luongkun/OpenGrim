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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum CPl {
   lJ,
   e,
   F,
   lZ,
   A,
   b,
   n,
   lC,
   lP,
   Q,
   U,
   lT,
   a,
   W,
   z,
   ly,
   Y,
   lv,
   R,
   Z,
   lz,
   M,
   X,
   B,
   H,
   lj,
   f,
   ls,
   E,
   lO,
   lA,
   i,
   o,
   C,
   k,
   I,
   u,
   O,
   lN,
   G,
   m,
   ln,
   S,
   lm,
   l4,
   v,
   P,
   c,
   j,
   r,
   q,
   h,
   l3,
   lW,
   lK,
   y,
   D,
   p,
   lw,
   w,
   t,
   L,
   g,
   N,
   x,
   T,
   J,
   l,
   lQ,
   K,
   l9,
   lf,
   s,
   V,
   lq;

   private static final long ab = odd.a(MethodHandles.lookup().lookupClass());
   private static final long[] bb;
   private static final ConcurrentMap cb;
   private static final Map db;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = ab ^ 136542584026832L;
      long var22 = var20 ^ 99989821966971L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var20 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[75];
      int var17 = 0;
      String var16 = "5:\u0093v|\fü\u0004ø>iôÔ¶6£\bû¦Ô\u009eô\u00056ú\u0018W\u00945\u008dY\u0016ÄÇÌ¦áÖ\u008bp¡¾R_EßÌ\u0000vh\b¤®ûôÜ£q¯\u0010ÌÖÂÕ|\nÀ!ÑÄ\t\\ë,ò%\b/²\u001a\u001e\u0003Üð{\b\u0014Ï«&Ü;QÈ\u0010yõ7ÁdØ\u0096¾\u009aH§ò\u00912´´\u0018³ä/?ê\u001fÌ0_í`Z6\u001ce\u001føïBÎ<ºsø\u0010k\u0012DT5zÒ\u0015¡?esF@à~\u0018\u000bµ\u0082\u0015ú\b\u0003y\u0090]\u00adY\u00adce±;ë,>\u001cãÌñ\bWÞk1èrûU\u0010\u0019\u008eAP\u008a\u009fs÷ø\u0093§\u007f\u001cG%\u0016\u0010\u0095\u001a³\n\u008cè´W\u009f\u0092\u0003ü\u0093X7_\u0010\u0013®7Í0çp,\u0014\u0091\u008bÄ5Äö-\u0010Âû\u0000\u008f;X+\u00805ÿ[\u001a\u001c§ü\u009d\b¼5²dÜÚ\u0019\u0098\u0010xFÂÉB\u0007Zwú\u009d\u008f$\u007fgÂ\u001f\u0010\u001bJC`#Úgú´\"\u007f\u0085c\"\u0004ô\b\u0012éÂÃM.úÏ\u0010Ê@ï%Zs\u0090Ù£Û)Ô\u0081{þ\u008f\u0010\u0090ê\u0011¡Õ2µ\u0014\u0017Í¢. ØnA\b\b!þE\u009c<¨L\u0010à\u009db=ðb·\tÐ°<sÁ2ßg\bMÉÅhL·\u0006Ë\b±§\u008c!Ýü'\u0012\u0010\u008d\u00ad\u009c|\nGÊ²µëê¼\u0013%Ý\u0085\bD\u00adS\u0086\u0099Å\u0005 \bE\u0089u\"ü$\u0095*\u0010\u0010ÓªîýÅO\u0007®Î\u008f#\u0099µ\u0092Ò\bSx\u008dÝð:\f\u0001\u0010Hñ?\u0000É5le0{\u009d\\¶UPÄ\b\u0081á\u0018\u007fH\u000fô!\u0018\u0087{\u00adÜoÙíÙ<Ç\u0097Ø\u0016\tä\u0010+S\u008cº\u008d\f{Å\u0010ÀØAÏûä\u0000\u00adâ7Ý\u0013\u0089\u009bÁ6\bñt\u0005êÔ\u008d/þ\u0010\u0086haS\u0095s1G\u0084Û¢#Ë\u0013S\u008e\bwÞ°\u0092S]½u\b\u000fó3Ú6¶Ì.\b\u001a\u000eáT£\u0001Ì\u001b\u0010Ò1³HÝ\u0090Ì¥\"Å%áû@¥b\u0010y_\nÍyÂxy;è}Yûm\u001b\u001a\b\u009e\u001dÐäJ\u009aI:\u0010MÚy\r:ï&\u009f\u00902\u000eÖ\u0017þnÿ\u0010{\u0096Ô/õ\u009br^Íó{ð\u0082³a\u008a\bÎ»\u0013\u0090½ØY)\b¶T{±T\u0088Ýa\u0010}ZÜ\u001c!\u0010\u007f\u008a©w\u009e\u0080\u0001fdº\b¬}äÒ\u0004¯-u\u0010\u001fGV=\u0096 CNy.í\u0010ñÄÞS\bg\r\u0015ÓLMY\\\u0010Þ\u001b!Ôä»1¾krss6FÎz\u0010°þ\u0085{\"\u008e¬n¹ÀÃc¸üK³\u0010±¤\u000fÒ¹\u0091ålc¥·f\u0094'Ö\b\u0010ØbÆi\u0019Úþ$Må\u009aò\u001aåð\u0093\u0010Oç Bì&·YôQöè\u0088±\u0084í\b|\u0095ÿ\u0014]Øý\u001b\b¥\u001cò¦4Hýc\b:Ã\u0012\u0016*Ú×\u0018\u0010ë\b¥Uy´9^üÁ\nâ9Ì^y\bpÞ\u0089É\u0089\u0091\u001b»\bä\u009e\u0017V3<â¥\bÜ¹Cù»Ü·æ\u0010\u0082d\u000eÅÜ÷¡å\u0096äì\r®®wç\u0010\u0014`8ïM£49\u009bC\u0010õôe\u001b\u0013\u0010\u0002¹\r\\I¼¦¥A\u0094<\u0083ª¡åM\bØ\u00adUU_¨BU\u0018\u008a«Z\u0092ìt\u0015K~\u0085#\f\u008cñl0ß\u001fj\rsL¾I\u0010ý0\u0087\u009e\u00020õ\u0097²}âÿ\u0006 §6\u0010a\u000f|À\\\u000eA>þ¾bL\u0014pýH\u0010¸û\b\u009bjöm\u0000ÐY±×\u0011ü·\b\u0010éôÁØ¶'ì*¯\u0093!G\u001cÅyo\bPûWï\u0092Ö\u0003\u0081";
      int var18 = "5:\u0093v|\fü\u0004ø>iôÔ¶6£\bû¦Ô\u009eô\u00056ú\u0018W\u00945\u008dY\u0016ÄÇÌ¦áÖ\u008bp¡¾R_EßÌ\u0000vh\b¤®ûôÜ£q¯\u0010ÌÖÂÕ|\nÀ!ÑÄ\t\\ë,ò%\b/²\u001a\u001e\u0003Üð{\b\u0014Ï«&Ü;QÈ\u0010yõ7ÁdØ\u0096¾\u009aH§ò\u00912´´\u0018³ä/?ê\u001fÌ0_í`Z6\u001ce\u001føïBÎ<ºsø\u0010k\u0012DT5zÒ\u0015¡?esF@à~\u0018\u000bµ\u0082\u0015ú\b\u0003y\u0090]\u00adY\u00adce±;ë,>\u001cãÌñ\bWÞk1èrûU\u0010\u0019\u008eAP\u008a\u009fs÷ø\u0093§\u007f\u001cG%\u0016\u0010\u0095\u001a³\n\u008cè´W\u009f\u0092\u0003ü\u0093X7_\u0010\u0013®7Í0çp,\u0014\u0091\u008bÄ5Äö-\u0010Âû\u0000\u008f;X+\u00805ÿ[\u001a\u001c§ü\u009d\b¼5²dÜÚ\u0019\u0098\u0010xFÂÉB\u0007Zwú\u009d\u008f$\u007fgÂ\u001f\u0010\u001bJC`#Úgú´\"\u007f\u0085c\"\u0004ô\b\u0012éÂÃM.úÏ\u0010Ê@ï%Zs\u0090Ù£Û)Ô\u0081{þ\u008f\u0010\u0090ê\u0011¡Õ2µ\u0014\u0017Í¢. ØnA\b\b!þE\u009c<¨L\u0010à\u009db=ðb·\tÐ°<sÁ2ßg\bMÉÅhL·\u0006Ë\b±§\u008c!Ýü'\u0012\u0010\u008d\u00ad\u009c|\nGÊ²µëê¼\u0013%Ý\u0085\bD\u00adS\u0086\u0099Å\u0005 \bE\u0089u\"ü$\u0095*\u0010\u0010ÓªîýÅO\u0007®Î\u008f#\u0099µ\u0092Ò\bSx\u008dÝð:\f\u0001\u0010Hñ?\u0000É5le0{\u009d\\¶UPÄ\b\u0081á\u0018\u007fH\u000fô!\u0018\u0087{\u00adÜoÙíÙ<Ç\u0097Ø\u0016\tä\u0010+S\u008cº\u008d\f{Å\u0010ÀØAÏûä\u0000\u00adâ7Ý\u0013\u0089\u009bÁ6\bñt\u0005êÔ\u008d/þ\u0010\u0086haS\u0095s1G\u0084Û¢#Ë\u0013S\u008e\bwÞ°\u0092S]½u\b\u000fó3Ú6¶Ì.\b\u001a\u000eáT£\u0001Ì\u001b\u0010Ò1³HÝ\u0090Ì¥\"Å%áû@¥b\u0010y_\nÍyÂxy;è}Yûm\u001b\u001a\b\u009e\u001dÐäJ\u009aI:\u0010MÚy\r:ï&\u009f\u00902\u000eÖ\u0017þnÿ\u0010{\u0096Ô/õ\u009br^Íó{ð\u0082³a\u008a\bÎ»\u0013\u0090½ØY)\b¶T{±T\u0088Ýa\u0010}ZÜ\u001c!\u0010\u007f\u008a©w\u009e\u0080\u0001fdº\b¬}äÒ\u0004¯-u\u0010\u001fGV=\u0096 CNy.í\u0010ñÄÞS\bg\r\u0015ÓLMY\\\u0010Þ\u001b!Ôä»1¾krss6FÎz\u0010°þ\u0085{\"\u008e¬n¹ÀÃc¸üK³\u0010±¤\u000fÒ¹\u0091ålc¥·f\u0094'Ö\b\u0010ØbÆi\u0019Úþ$Må\u009aò\u001aåð\u0093\u0010Oç Bì&·YôQöè\u0088±\u0084í\b|\u0095ÿ\u0014]Øý\u001b\b¥\u001cò¦4Hýc\b:Ã\u0012\u0016*Ú×\u0018\u0010ë\b¥Uy´9^üÁ\nâ9Ì^y\bpÞ\u0089É\u0089\u0091\u001b»\bä\u009e\u0017V3<â¥\bÜ¹Cù»Ü·æ\u0010\u0082d\u000eÅÜ÷¡å\u0096äì\r®®wç\u0010\u0014`8ïM£49\u009bC\u0010õôe\u001b\u0013\u0010\u0002¹\r\\I¼¦¥A\u0094<\u0083ª¡åM\bØ\u00adUU_¨BU\u0018\u008a«Z\u0092ìt\u0015K~\u0085#\f\u008cñl0ß\u001fj\rsL¾I\u0010ý0\u0087\u009e\u00020õ\u0097²}âÿ\u0006 §6\u0010a\u000f|À\\\u000eA>þ¾bL\u0014pýH\u0010¸û\b\u009bjöm\u0000ÐY±×\u0011ü·\b\u0010éôÁØ¶'ì*¯\u0093!G\u001cÅyo\bPûWï\u0092Ö\u0003\u0081"
         .length();
      char var15 = 16;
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
                     db = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[70];
                     int var3 = 0;
                     String var4 = "RbÔvÍr³\u001deÛîTû_S\u000eØdHüî\b'2\u00056Ð³$ùîýÕ7\u0011\u0085õÔóëÕº\u0011ú=\u0095\u0084Ó¯v\u0000l\u007f»X±§É\u00ad^¥eû0\u0095\u009f\u0019\u001aß]5âÆAãÜÕÑ\u00156¿pÙ§'Ý£×\u009dòªÍç>Nb¢e\u0093¬\u00ad\u0003ÚH.\u0012v¶pë]Ø@âõ¶ù\u0082E\u009d£KÇù\n\u0018|÷i4=ÜÚ\u008eÄÉïd\u0081\u009dsrË~\u0084\u0094\\äïg|sÇo\b{é¨3ûyû`Á\u000fæ\t)\u009a\u0012¶xï\u0005E\u0083ð\u0095\u00110D'×¬ãAú\u001dÇ=ð»CÒ!±õuK'\u0087PöÆY³ªyi(\u0001\b\u008avÃ)\u001cÜ/\u000e\u0083\u0015d©¬«å \u008c\bxfÎ¾\u001cm·\"\u0005rÂ9Ák-¡ã¢î¢ü£\u0007´E\u0018\t\u0007A%8ÛÌ\u008d\u0012\u0089\u008b4Ø¦\t|\u0087 \u000f\u0005y[-\u0017\u0086\u008cé=Ö\u0012«Y\u008fxç÷\u0010\u009f\u0085øS0\u00898Nw¾\t¿ª\u0084É\u0090³}v¯\u009cÝìGÛ4¸³³mÚÐ7þZöAêé\u0002]B²ÎWUKûrUÌéû\u001f\u009dä#9cF\u0097\u0016\u0000=¾ÓóÙZZF+Ë=\u009e\u0004\u00adÙ1\u009f$æÎm¨¶\r\u0000Dä\u0096ß¿\u0005\u0015\u008aA^\u0098ÌÅ\u000buIµx8\u00adÅD÷\u0092\u0097ÛüèÈ-£\u00117ÿÌ\u0017² Äa¤¢÷ö\u0080\u0012\u0087¾\tÍ·\u0010w½J¸,]\u00125÷6\u0084·\u008fÇaÉãr\u000f~nôºE1\u0013%D¸,»Öê\u000fÆk\u0082\u0097\u0080\u0018\rà\u0098\u0086;\u00ad÷9\u001c°3/\u0084\u0097k\u0089²NØ\u008eò\u0019ÈB1\u000b\u0098¸î³\t¯ê\u009cbÚí¦ÅI\u009fE\u008dDJÙ\u0006}/ËÚvE7¦®*\u0082\u0000t¹Wr\u0011¦a£{\u0011|V";
                     int var5 = "RbÔvÍr³\u001deÛîTû_S\u000eØdHüî\b'2\u00056Ð³$ùîýÕ7\u0011\u0085õÔóëÕº\u0011ú=\u0095\u0084Ó¯v\u0000l\u007f»X±§É\u00ad^¥eû0\u0095\u009f\u0019\u001aß]5âÆAãÜÕÑ\u00156¿pÙ§'Ý£×\u009dòªÍç>Nb¢e\u0093¬\u00ad\u0003ÚH.\u0012v¶pë]Ø@âõ¶ù\u0082E\u009d£KÇù\n\u0018|÷i4=ÜÚ\u008eÄÉïd\u0081\u009dsrË~\u0084\u0094\\äïg|sÇo\b{é¨3ûyû`Á\u000fæ\t)\u009a\u0012¶xï\u0005E\u0083ð\u0095\u00110D'×¬ãAú\u001dÇ=ð»CÒ!±õuK'\u0087PöÆY³ªyi(\u0001\b\u008avÃ)\u001cÜ/\u000e\u0083\u0015d©¬«å \u008c\bxfÎ¾\u001cm·\"\u0005rÂ9Ák-¡ã¢î¢ü£\u0007´E\u0018\t\u0007A%8ÛÌ\u008d\u0012\u0089\u008b4Ø¦\t|\u0087 \u000f\u0005y[-\u0017\u0086\u008cé=Ö\u0012«Y\u008fxç÷\u0010\u009f\u0085øS0\u00898Nw¾\t¿ª\u0084É\u0090³}v¯\u009cÝìGÛ4¸³³mÚÐ7þZöAêé\u0002]B²ÎWUKûrUÌéû\u001f\u009dä#9cF\u0097\u0016\u0000=¾ÓóÙZZF+Ë=\u009e\u0004\u00adÙ1\u009f$æÎm¨¶\r\u0000Dä\u0096ß¿\u0005\u0015\u008aA^\u0098ÌÅ\u000buIµx8\u00adÅD÷\u0092\u0097ÛüèÈ-£\u00117ÿÌ\u0017² Äa¤¢÷ö\u0080\u0012\u0087¾\tÍ·\u0010w½J¸,]\u00125÷6\u0084·\u008fÇaÉãr\u000f~nôºE1\u0013%D¸,»Öê\u000fÆk\u0082\u0097\u0080\u0018\rà\u0098\u0086;\u00ad÷9\u001c°3/\u0084\u0097k\u0089²NØ\u008eò\u0019ÈB1\u000b\u0098¸î³\t¯ê\u009cbÚí¦ÅI\u009fE\u008dDJÙ\u0006}/ËÚvE7¦®*\u0082\u0000t¹Wr\u0011¦a£{\u0011|V"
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
                                    bb = var6;
                                    cb = new ConcurrentHashMap();
                                    lJ = new CPl();
                                    e = new CPl();
                                    F = new CPl();
                                    lZ = new CPl();
                                    A = new CPl();
                                    b = new CPl();
                                    n = new CPl();
                                    lC = new CPl();
                                    lP = new CPl();
                                    Q = new CPl();
                                    U = new CPl();
                                    lT = new CPl();
                                    a = new CPl();
                                    W = new CPl();
                                    z = new CPl();
                                    ly = new CPl();
                                    Y = new CPl();
                                    lv = new CPl();
                                    R = new CPl();
                                    Z = new CPl();
                                    lz = new CPl();
                                    M = new CPl();
                                    X = new CPl();
                                    B = new CPl();
                                    H = new CPl();
                                    lj = new CPl();
                                    f = new CPl();
                                    ls = new CPl();
                                    E = new CPl();
                                    lO = new CPl();
                                    lA = new CPl();
                                    i = new CPl();
                                    o = new CPl();
                                    C = new CPl();
                                    k = new CPl();
                                    I = new CPl();
                                    u = new CPl();
                                    O = new CPl();
                                    lN = new CPl();
                                    G = new CPl();
                                    m = new CPl();
                                    ln = new CPl();
                                    S = new CPl();
                                    lm = new CPl();
                                    l4 = new CPl();
                                    v = new CPl();
                                    P = new CPl();
                                    c = new CPl();
                                    j = new CPl();
                                    r = new CPl();
                                    q = new CPl();
                                    h = new CPl();
                                    l3 = new CPl();
                                    lW = new CPl();
                                    lK = new CPl();
                                    y = new CPl();
                                    D = new CPl();
                                    p = new CPl();
                                    lw = new CPl();
                                    w = new CPl();
                                    t = new CPl();
                                    L = new CPl();
                                    g = new CPl();
                                    N = new CPl();
                                    x = new CPl();
                                    T = new CPl();
                                    J = new CPl();
                                    l = new CPl();
                                    lQ = new CPl();
                                    K = new CPl();
                                    l9 = new CPl();
                                    lf = new CPl();
                                    s = new CPl();
                                    V = new CPl();
                                    lq = new CPl();
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "n³\u0082ÜjÖ\u009ez8\u0010:\u008b;F\u0017â";
                                 var5 = "n³\u0082ÜjÖ\u009ez8\u0010:\u008b;F\u0017â".length();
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

                  var16 = "¢Ð\u00ad!\u0081\u001fß\u0010\u0010Q\u009eQÓæu-\u0098k¬ß\u0088Ãû\u001a+";
                  var18 = "¢Ð\u00ad!\u0081\u001fß\u0010\u0010Q\u009eQÓæu-\u0098k¬ß\u0088Ãû\u001a+".length();
                  var15 = '\b';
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27977;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = cb.get(var14);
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
      Object[] var9 = (Object[])db.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            db.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/CPl", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = cb.putIfAbsent(var14, var17);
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
         throw new RuntimeException("a/CPl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
