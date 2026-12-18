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

public class kH extends Z2<q4> {
   public static final kH o;
   private static final long a = odd.NV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final ConcurrentMap g;
   private static final Map i;
   private static final Object[] j = new Object[45];
   private static final String[] l = new String[45];

   private kH(long var1) {
      var1 = a ^ var1;
      String var10003 = a<"j">(1490, 1696140942456640410L ^ var1);
      List var10004 = List.of(
         new rr(a<"j">(29607, 4961613375027160546L ^ var1), new lR(d<"Ö">(1387203513407831131L, var1), null, false), false),
         new rr(a<"j">(21727, 5103574656831062663L ^ var1), new lR(d<"Ö">(1387203513407831131L, var1), null, false), false),
         new rr(a<"j">(25533, 7033032764050454006L ^ var1), new lR(d<"Ö">(1391076980658139637L, var1), null, false), false),
         new rr(a<"j">(15299, 7872452657101630849L ^ var1), new lR(d<"Ö">(1391587508324842163L, var1), null, false), false),
         new rr(a<"j">(6282, 3431357442304134860L ^ var1), new lR(d<"Ö">(1390853572079756119L, var1), null, false), false),
         new rr(a<"j">(27824, 5339527219238091513L ^ var1), new lR(d<"Ö">(1387203513407831131L, var1), null, false), false),
         new rr(a<"j">(6211, 3737513984288673304L ^ var1), new lR(d<"Ö">(1390853572079756119L, var1), null, false), false),
         new rr(a<"j">(5811, 6941242142444863742L ^ var1), new lR(d<"Ö">(1390853572079756119L, var1), null, false), true)
      );
      Bn[] var10005 = new Bn[b<"q">(9181, 2633182732927650373L ^ var1)];
      var10005[0] = new Bn(a<"j">(25533, 4052851480551175677L ^ var1), null);
      var10005[1] = new Bn(a<"j">(19499, 4923690269000833640L ^ var1), new lR(d<"Ö">(1390853572079756119L, var1), null, false));
      var10005[2] = new Bn(a<"j">(26662, 6211846302440210025L ^ var1), null);
      var10005[3] = new Bn(a<"j">(16182, 4598779644635277679L ^ var1), null);
      var10005[4] = new Bn(a<"j">(10078, 5180814645053911327L ^ var1), null);
      var10005[5] = new Bn(a<"j">(9802, 4372946966866096142L ^ var1), null);
      var10005[b<"q">(7025, 8427917690392638184L ^ var1)] = new Bn(a<"j">(10744, 2672987420119957430L ^ var1), null);
      var10005[b<"q">(12356, 2487724390733306334L ^ var1)] = new Bn(a<"j">(12771, 9085548740031440809L ^ var1), null);
      var10005[b<"q">(22572, 1421247360205468080L ^ var1)] = new Bn(a<"j">(20628, 8227295747403384531L ^ var1), null);
      var10005[b<"q">(17642, 7314221210568207735L ^ var1)] = new Bn(a<"j">(14091, 350711971920175441L ^ var1), null);
      var10005[b<"q">(10102, 3779712603097485037L ^ var1)] = new Bn(a<"j">(28428, 3884665849797654848L ^ var1), null);
      super(new C7(var10003, var10004, List.of(var10005)), q4.class);
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My T(q4 var1, int var2) {
      long var3 = a ^ 35892319879313L;

      try {
         switch (var2) {
            case 0:
               return d<"ù">(var1, 5033619951891025927L, var3);
            case 1:
               return d<"ù">(var1, 5032210305474937932L, var3);
            case 2:
               return d<"ù">(var1, 5032772868926360813L, var3);
            case 3:
               return d<"ù">(var1, 5033397734959568046L, var3);
            case 4:
               return d<"ù">(var1, 5033454126550230167L, var3);
            case 5:
               return d<"ù">(var1, 5033535918798020660L, var3);
            case 6:
               return d<"ù">(var1, 5033601509788704623L, var3);
            case 7:
               return d<"ù">(var1, 5032576042267425799L, var3);
            default:
               throw d<"I">(this, var2, 5032159546835787148L, var3);
         }
      } catch (Pl var5) {
         throw d<"R">(var5, 5033108187388819323L, var3);
      }
   }

   public f3 l(q4 var1, int var2) {
      long var3 = a ^ 128205368196536L;

      try {
         switch (var2) {
            case 0:
               return d<"ù">(var1, -5116540258446736752L, var3);
            case 1:
               return d<"ù">(var1, -5117150523901598392L, var3);
            case 2:
               return d<"ù">(var1, -5119800277106878696L, var3);
            case 3:
               return d<"ù">(var1, -5120118237901895992L, var3);
            case 4:
               return d<"ù">(var1, -5116159904595763813L, var3);
            case 5:
               return d<"ù">(var1, -5120244085897209674L, var3);
            case 6:
               return d<"ù">(var1, -5116655345232915726L, var3);
            case 7:
               return d<"ù">(var1, -5120095977083409803L, var3);
            case 8:
               return d<"ù">(var1, -5116822469714258101L, var3);
            case 9:
               return d<"ù">(var1, -5116878413021919391L, var3);
            case 10:
               return d<"ù">(var1, -5116956064214380331L, var3);
            default:
               throw d<"I">(this, var2, -5116493020908561876L, var3);
         }
      } catch (Pl var5) {
         throw d<"R">(var5, -5120481707677693358L, var3);
      }
   }

   public q4 d() {
      return new q4();
   }

   static {
      long var20 = a ^ 63572196249237L;
      long var22 = var20 ^ 4889824714204L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[20];
      int var16 = 0;
      String var15 = "¤úÅ¶ñî~T4øÞ\u0002\u008f\u009af©ØöCéÔY\u000ebÆä\u008c\u0086}s\u0081\u0099 Y\u0012ê#wìAÆY3ÍX?Xª»\u0005uê\u0094¼p¾I\u0012öIæ0\u008aXÌ ne+F\u0082Ê|\u007f\u009f\u000bñ\u0099\f®\u009dé\u0085ºò±ô\u0017±\u000eæµßjói\u0085\u0094\u0010©îÍ\u00977*¢\u0095x\u0087Á#³Ôä[\u0010ÀfÈHfÍñ©üRv\u000bì©\u009bo\u0010º\u0005½·%\u0011ø\u0006ûÚÏý\u001fg±\u0015 8\u0085[ï\u0011ºL\u0096M§\u0082 Ý\u009b¶ÚXZå-.¶\u009dË\bâÌ(\u00890!%\u0010óÔQ>\u008e\u0013\u008b9\u0098\u0019åQúqâC\u0010\u0086Zª¯\u0089\u0092e\\\u00828ä\u0091Ú-Uë\u0018Q.\u0018¯Ú\u0094ÿ]ÚøÒããÄs\u001f-ç¯'£ÃlÁ ;\u001a\u0097\u008c\u001f:\u0085f¹Ö\f?Fs¾ãg±th}]R\u001d\u0097Ç±½Ãö³Ô\u0010~nø\u009cmøá(f\u001eØk>¾£u êÏgp\u008aK¦\u009f\u0010'O\u008bbRr\u000bL^0ßôÎQ\u001d4~|\u0018v=@s ,×Ò\rb}Ã5d²°~\u009dCj\u001c)\u009eÑd¸¤\u0090¡©\u0095\u000eQ¬Þ¦½ \u001bÃp\u0011~Ê6\u0095\u0081ô\u0080Ä7LÃ\u008f+$f'z\u0097ü}p¼¼ö+Øõg ¦¼\u0095Ûá`ã¸\u000b\u008c$DC¡4\u0084\u0092\u0082\u0087¯~ \u001aë¬\u000e\u0007³qI\u00876 `S:WZ\"\tt8Ô~ZÉþZ°Ö\u0012»\u0003\u00adg£ã\u0081hÉ_»ü<\u0093\u0018\u0005ÑóÃÝ\u0003ÿ.\b\u0087\t\u0003±\u000f\u0003Æ=¹Íï§îb{";
      int var17 = "¤úÅ¶ñî~T4øÞ\u0002\u008f\u009af©ØöCéÔY\u000ebÆä\u008c\u0086}s\u0081\u0099 Y\u0012ê#wìAÆY3ÍX?Xª»\u0005uê\u0094¼p¾I\u0012öIæ0\u008aXÌ ne+F\u0082Ê|\u007f\u009f\u000bñ\u0099\f®\u009dé\u0085ºò±ô\u0017±\u000eæµßjói\u0085\u0094\u0010©îÍ\u00977*¢\u0095x\u0087Á#³Ôä[\u0010ÀfÈHfÍñ©üRv\u000bì©\u009bo\u0010º\u0005½·%\u0011ø\u0006ûÚÏý\u001fg±\u0015 8\u0085[ï\u0011ºL\u0096M§\u0082 Ý\u009b¶ÚXZå-.¶\u009dË\bâÌ(\u00890!%\u0010óÔQ>\u008e\u0013\u008b9\u0098\u0019åQúqâC\u0010\u0086Zª¯\u0089\u0092e\\\u00828ä\u0091Ú-Uë\u0018Q.\u0018¯Ú\u0094ÿ]ÚøÒããÄs\u001f-ç¯'£ÃlÁ ;\u001a\u0097\u008c\u001f:\u0085f¹Ö\f?Fs¾ãg±th}]R\u001d\u0097Ç±½Ãö³Ô\u0010~nø\u009cmøá(f\u001eØk>¾£u êÏgp\u008aK¦\u009f\u0010'O\u008bbRr\u000bL^0ßôÎQ\u001d4~|\u0018v=@s ,×Ò\rb}Ã5d²°~\u009dCj\u001c)\u009eÑd¸¤\u0090¡©\u0095\u000eQ¬Þ¦½ \u001bÃp\u0011~Ê6\u0095\u0081ô\u0080Ä7LÃ\u008f+$f'z\u0097ü}p¼¼ö+Øõg ¦¼\u0095Ûá`ã¸\u000b\u008c$DC¡4\u0084\u0092\u0082\u0087¯~ \u001aë¬\u000e\u0007³qI\u00876 `S:WZ\"\tt8Ô~ZÉþZ°Ö\u0012»\u0003\u00adg£ã\u0081hÉ_»ü<\u0093\u0018\u0005ÑóÃÝ\u0003ÿ.\b\u0087\t\u0003±\u000f\u0003Æ=¹Íï§îb{"
         .length();
      char var14 = ' ';
      int var26 = -1;

      label54:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var38 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var38;
                  if ((var26 += var14) >= var17) {
                     c = var18;
                     d = new ConcurrentHashMap();
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "T\\o|êÐÞO\u0017\u0082õ\u0082+\u008fØQ\u001dtsT2¸é-ÑaÒ4Êkã\b";
                     int var5 = "T\\o|êÐÞO\u0017\u0082õ\u0082+\u008fØQ\u001dtsT2¸é-ÑaÒ4Êkã\b".length();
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
                                    f = var6;
                                    g = new ConcurrentHashMap();
                                    o = new kH(var22);
                                    return;
                                 }
                                 break;
                              default:
                                 var30[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "zwE\u009f=L¦a\\·°T«>z§";
                                 var5 = "zwE\u009f=L¦a\\·°T«>z§".length();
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

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var38;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label54;
                  }

                  var15 = "³\\\u009bA!Êà\u000e\u0088*|hºÝ>Ç\u0018\u0002\u009aÕ§u$\u0014\u0016\u0005B\u009d\u0092\u0018\u0082\u0090Í*\u007f\u007fÂw<4Z";
                  var17 = "³\\\u009bA!Êà\u000e\u0088*|hºÝ>Ç\u0018\u0002\u009aÕ§u$\u0014\u0016\u0005B\u009d\u0092\u0018\u0082\u0090Í*\u007f\u007fÂw<4Z".length();
                  var14 = 16;
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17665;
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
         throw new RuntimeException("a/kH", var11);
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
         throw new RuntimeException("a/kH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31440;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = g.get(var14);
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
      long var5 = f[var3];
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
      Object[] var9 = (Object[])i.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            i.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/kH", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = g.putIfAbsent(var14, var17);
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

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      var1.setTarget(MethodHandles.insertArguments("a", 0, var4, var5, var7));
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
         throw new RuntimeException("a/kH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 13;
         case 1 -> 60;
         case 2 -> 3;
         case 3 -> 42;
         case 4 -> 34;
         case 5 -> 18;
         case 6 -> 61;
         case 7 -> 41;
         case 8 -> 44;
         case 9 -> 45;
         case 10 -> 50;
         case 11 -> 37;
         case 12 -> 24;
         case 13 -> 7;
         case 14 -> 29;
         case 15 -> 27;
         case 16 -> 40;
         case 17 -> 15;
         case 18 -> 14;
         case 19 -> 38;
         case 20 -> 51;
         case 21 -> 28;
         case 22 -> 5;
         case 23 -> 1;
         case 24 -> 11;
         case 25 -> 59;
         case 26 -> 57;
         case 27 -> 35;
         case 28 -> 47;
         case 29 -> 62;
         case 30 -> 9;
         case 31 -> 22;
         case 32 -> 39;
         case 33 -> 26;
         case 34 -> 54;
         case 35 -> 17;
         case 36 -> 10;
         case 37 -> 25;
         case 38 -> 58;
         case 39 -> 46;
         case 40 -> 30;
         case 41 -> 36;
         case 42 -> 53;
         case 43 -> 63;
         case 44 -> 49;
         case 45 -> 32;
         case 46 -> 0;
         case 47 -> 4;
         case 48 -> 33;
         case 49 -> 55;
         case 50 -> 23;
         case 51 -> 52;
         case 52 -> 8;
         case 53 -> 16;
         case 54 -> 19;
         case 55 -> 21;
         case 56 -> 2;
         case 57 -> 43;
         case 58 -> 48;
         case 59 -> 20;
         case 60 -> 6;
         case 61 -> 31;
         case 62 -> 56;
         default -> 12;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      j[0] = "\u00108#}";
      j[1] = "9f&\r";
      j[2] = "ZvbO";
      j[3] = "4BxB";
      j[4] = "*3Mg";
      j[5] = "[[J+";
      j[6] = int.class;
      l[6] = "java/lang/Integer";
      j[7] = "f&l)Jjm)}f-hh\"b\u0007\u0011rC!X'\u0011hh4_0\u0007c|3s'\n";
      j[8] = "\fdE$";
      j[9] = "`QPv";
      j[10] = "E]\u000e:";
      j[11] = "bdQ\u001b";
      j[12] = ">:\ni";
      j[13] = "Q]\n\r";
      j[14] = "8\u000fna";
      j[15] = "?Q\u0010Xv_4^\u0001\u0017\u0017Q?U\u0005M";
      j[16] = "+f\t\u00022\u00103:\rm\u0010\rN$J\u000ew\u00183,U\u001d";
      j[17] = "crF\u001fA\u000b-\u007f\bI9:S\u007fDLU\u001f?1I\u0002\u0003";
      j[18] = "&Um}\u0012de\u0005l/h1\u001d\r--\u0007!d\u0015q)h";
      j[19] = "j\u0014Th24:\u0010TvL\fTNPqv1&\u0011D`-";
      j[20] = "\u0003\u001d\u000bK6H\u001bA\u000f$\u0014Qf\u0015MYpR\u0014JYH+";
      j[21] = "v;\u0004L#Hng\u0000#\u0001j\u0013:BB!ZabYGn";
      j[22] = "-/]\u001d\u007fFn\u007f\\O\u0005\u001b\u0016w\u001dMj\u0003ooAI\u0005Cr}\u0018\u000f9\u0001ooGt;\u000e}u@D4G|*%";
      j[23] = "_id\u0011Bs\u001c9eC8+dhx\u0017\u00051X*e\u0005ZJY?!\u0018E{\tob\u00158";
      j[24] = "5\u0000\\\u001b[\u0010e\u0004\\\u0005%6\u000bZX\u0002\u001f\u0015y\u0005L\u0013D";
      j[25] = "\ro s\u001fj]k maLL\u0005kh\u001c6Pw4|\rm";
      j[26] = "2\u0000`tU6b\u0004`j+(\fZdm\u00113~\u0005p|J";
      j[27] = "2\u0001h\u00023\u000e|\f&TK\r\u0002\fjQ'\u001anBg\u001fq";
      j[28] = "[z+Jhk\u0015we\u001c\u0010Dkw)\u0019|\u007f\u00079$W*";
      j[29] = "n\u0019\u001c'\t\u0004vE\u0018H+?\u000b\u0010@3\u000f\u0018oM\u001fq\t";
      j[30] = ",FR\u000fX{4\u001aV`zhIN\u0014\u001d\u001ea;\u0011\u0000\fE";
      j[31] = "to\u001cJkv7?\u001d\u0018\u0011\u0010On\u0000L,4s,\u001d^sOr9YCl~\"i\u001aN\u0011";
      j[32] = ";w#\u001f\u0002!#+'p !^q'\u0011N2e6fN\u0010";
      j[33] = "QU@eggI\tD\nE%4T\u0006keuF\f\u001dn*";
      j[34] = ".\u000b\u0007\u001ezI~\u000f\u0007\u0000\u0004h\u0010\u001b\u0006\u0019=^m\u0013\u0019\n";
      j[35] = "\u0011C-+q|\t\u001f)DSwtBk%sn\u0006\u001ap <";
      j[36] = "et\u00161\u001ai}(\u0012^8\\\u00006U=_a}>J.";
      j[37] = "\u0002\u0010#BU=L\u001dm\u0014-(2\u001d!\u0011A)^S,_\u0017";
      j[38] = "WO#0G[\u0007K#.9Di\u0015')\u0003^\u001bJ38X";
      j[39] = "@ZG:k\u0013\u0003\nFh\u0011v{\u0002\u0007j~V\u0002\u001a[n\u0011\u0016\u001f\b\u0002(-T\u0002\u001a]Sx\u0016\tVRkaP\u0015\u001f?";
      j[40] = "6\u0006\u0000D!s.Z\u0004+\u0003eS\u0004CF%a/EXN8";
      j[41] = "2\u001a\n@gpb\u001e\n^\u0019y\f@\u000eY#u~\u001f\u001aHx";
      j[42] = "j(~Vb\u0013:,~H\u001c$TrzO&\u0016&-n^}";
      j[43] = "U+\r\u0013\f_\u0005/\r\rrXkq\t\nHZ\u0019.\u001d\u001b\u0013";
      j[44] = "6sW\fAFu#V^;\u0016\ruM[\u0003Gw/@]\u0003\u007f6,\u0011]\u0003\u0005l!\u0017];";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4], false, kH.class.getClassLoader());
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            j[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  j[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1060369237542890L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = l[var4];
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
            j[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1060369237542890L, 0L);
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
                  j[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1060369237542890L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 249 && var8 != 'N' && var8 != 214 && var8 != 226) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)j[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'R') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)j[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/kH" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
