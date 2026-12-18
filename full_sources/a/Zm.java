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

public class Zm extends Z2<qq> {
   public static final Zm j;
   private static final long a = odd.VL(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[36];
   private static final String[] g = new String[36];

   private Zm(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"z">(14956, 3490895738923897252L ^ var1),
            List.of(
               new rr(a<"z">(11440, 6341808154458998641L ^ var1), new lR(b<"ö">(6189904499832170305L, var1), null, false), false),
               new rr(a<"z">(24880, 9000250433569950454L ^ var1), new lR(b<"ö">(6189738872939415824L, var1), null, false), false),
               new rr(
                  a<"z">(13537, 6023897434119855910L ^ var1),
                  new lR(b<"ö">(6190942297004259796L, var1), a<"z">(18182, 3828079589415038157L ^ var1), true),
                  false
               )
            ),
            List.of(
               new Bn(a<"z">(11826, 7822421007069103607L ^ var1), null),
               new Bn(a<"z">(27691, 6722509926909282281L ^ var1), null),
               new Bn(a<"z">(6553, 8916669361788580435L ^ var1), null),
               new Bn(a<"z">(29516, 8982860764939589775L ^ var1), null),
               new Bn(a<"z">(9711, 3642608421114629670L ^ var1), null),
               new Bn(a<"z">(20455, 763039004863112227L ^ var1), null),
               new Bn(a<"z">(12550, 4654832180774001350L ^ var1), null),
               new Bn(a<"z">(25947, 4678630129777839767L ^ var1), null)
            )
         ),
         qq.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 92175765922958L;
      return List.of(b<"ö">(8628106027047726357L, var1));
   }

   public My s(qq var1, int var2) {
      long var3 = a ^ 96558557255239L;

      try {
         switch (var2) {
            case 0:
               return b<"K">(var1, -4217195634423299589L, var3);
            case 1:
               return b<"K">(var1, -4218153588620127081L, var3);
            case 2:
               return b<"K">(var1, -4217857748300850291L, var3);
            default:
               throw b<"ë">(this, var2, -4217307137759546848L, var3);
         }
      } catch (Pl var5) {
         throw b<"Â">(var5, -4218497054189850758L, var3);
      }
   }

   public f3 R(qq var1, int var2) {
      long var3 = a ^ 92713020132960L;

      try {
         switch (var2) {
            case 0:
               return b<"K">(var1, 2112981090172415255L, var3);
            case 1:
               return b<"K">(var1, 2116228176295571227L, var3);
            case 2:
               return b<"K">(var1, 2112821747996477351L, var3);
            case 3:
               return b<"K">(var1, 2112720794405248011L, var3);
            case 4:
               return b<"K">(var1, 2112604402478209154L, var3);
            case 5:
               return b<"K">(var1, 2112679710064344955L, var3);
            case 6:
               return b<"K">(var1, 2112312279606037752L, var3);
            case 7:
               return b<"K">(var1, 2112375799757199415L, var3);
            default:
               throw b<"ë">(this, var2, 2112426283873810933L, var3);
         }
      } catch (Pl var5) {
         throw b<"Â">(var5, 2113279783572584285L, var3);
      }
   }

   public qq y() {
      return new qq();
   }

   static {
      long var9 = a ^ 101424285913487L;
      long var11 = var9 ^ 138378332914797L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[13];
      int var5 = 0;
      String var4 = "¦\u0015X9R«áfG\u0090lVßMhm¥\u0080\u0094él¶Öÿ\u0018{\bEö£\u0088¶\u009få{+=Ò(ý÷üë½\u0017ÑM#h ÐR,ü¢·O÷(*i\u0092U\u008fïÇÄkòË\u008aãÆ/6jñ!\u0090µ\u000bä ]\t\u001e \u00adÌ_\u0099\u0004ßö~\"\u000f?\u001f)´©\u0087É¸¦Ûo;×¢TM\u00912 \u0090¦÷çJú0\u009aÑQö[nvûÙH\u00ad_ÕÎöf\u0013b\\ª\f\u0098ð®~\u0010\u0016C ÷Þd^Ù´Ï\u0012¥·'{(\u0010¶\u008e\u0096e\u008a\u0002GÕüx¶è}8\u009eU\u0010´[Ü\u0091¦\u009c\u0015Âqö3lªñ\u0092g \u0017\u0097/\u0005¿þ\u0002q\u000e s\u000eê\u009b¨µÐ\u0010\u0088«\tçþ:Î\u0099OÓ\\ú\\ä fS+øß \u009bÞ¬\u0003\u000bL\u001d@\ftÅ\u0083Ë$îïgSÅêÅ\u001eräâ\u0087 Æ/\u0017â\u0018í¶5ù¢sÊ5½rÜåtù\u009eð\u0007\u0083\u009c\u0007ÒQlc\u0091aa";
      int var6 = "¦\u0015X9R«áfG\u0090lVßMhm¥\u0080\u0094él¶Öÿ\u0018{\bEö£\u0088¶\u009få{+=Ò(ý÷üë½\u0017ÑM#h ÐR,ü¢·O÷(*i\u0092U\u008fïÇÄkòË\u008aãÆ/6jñ!\u0090µ\u000bä ]\t\u001e \u00adÌ_\u0099\u0004ßö~\"\u000f?\u001f)´©\u0087É¸¦Ûo;×¢TM\u00912 \u0090¦÷çJú0\u009aÑQö[nvûÙH\u00ad_ÕÎöf\u0013b\\ª\f\u0098ð®~\u0010\u0016C ÷Þd^Ù´Ï\u0012¥·'{(\u0010¶\u008e\u0096e\u008a\u0002GÕüx¶è}8\u009eU\u0010´[Ü\u0091¦\u009c\u0015Âqö3lªñ\u0092g \u0017\u0097/\u0005¿þ\u0002q\u000e s\u000eê\u009b¨µÐ\u0010\u0088«\tçþ:Î\u0099OÓ\\ú\\ä fS+øß \u009bÞ¬\u0003\u000bL\u001d@\ftÅ\u0083Ë$îïgSÅêÅ\u001eräâ\u0087 Æ/\u0017â\u0018í¶5ù¢sÊ5½rÜåtù\u009eð\u0007\u0083\u009c\u0007ÒQlc\u0091aa"
         .length();
      char var3 = 24;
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
                     c = var7;
                     d = new ConcurrentHashMap();
                     j = new Zm(var11);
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

                  var4 = "t\u0015ÿ¸Eh´\u0014\u0087ü\u0087 ±Â®J\u0010+\u00891Û¾\u0084@¡\u001bB\u0007¤\\\r++";
                  var6 = "t\u0015ÿ¸Eh´\u0014\u0087ü\u0087 ±Â®J\u0010+\u00891Û¾\u0084@¡\u001bB\u0007¤\\\r++".length();
                  var3 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15906;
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
         throw new RuntimeException("a/Zm", var11);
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
         throw new RuntimeException("a/Zm" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 6;
         case 1 -> 17;
         case 2 -> 18;
         case 3 -> 7;
         case 4 -> 2;
         case 5 -> 27;
         case 6 -> 32;
         case 7 -> 40;
         case 8 -> 43;
         case 9 -> 45;
         case 10 -> 46;
         case 11 -> 41;
         case 12 -> 19;
         case 13 -> 4;
         case 14 -> 25;
         case 15 -> 56;
         case 16 -> 61;
         case 17 -> 57;
         case 18 -> 1;
         case 19 -> 23;
         case 20 -> 13;
         case 21 -> 47;
         case 22 -> 11;
         case 23 -> 36;
         case 24 -> 54;
         case 25 -> 38;
         case 26 -> 39;
         case 27 -> 12;
         case 28 -> 55;
         case 29 -> 44;
         case 30 -> 0;
         case 31 -> 15;
         case 32 -> 63;
         case 33 -> 51;
         case 34 -> 31;
         case 35 -> 14;
         case 36 -> 53;
         case 37 -> 59;
         case 38 -> 29;
         case 39 -> 8;
         case 40 -> 28;
         case 41 -> 35;
         case 42 -> 5;
         case 43 -> 10;
         case 44 -> 21;
         case 45 -> 33;
         case 46 -> 9;
         case 47 -> 30;
         case 48 -> 48;
         case 49 -> 62;
         case 50 -> 34;
         case 51 -> 42;
         case 52 -> 24;
         case 53 -> 26;
         case 54 -> 49;
         case 55 -> 60;
         case 56 -> 37;
         case 57 -> 22;
         case 58 -> 3;
         case 59 -> 16;
         case 60 -> 20;
         case 61 -> 58;
         case 62 -> 50;
         default -> 52;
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
      f[0] = "p\u0000C\u0015";
      f[1] = "y$\"[";
      f[2] = "u\u001d-N";
      f[3] = "j}.\u0015";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "eW,\u0019dRnX=V\u0003PkS\"7?J@P\u0018\u0017?PkE\u001f\u0000)[\u007fB3\u0017$";
      f[6] = " \tI2";
      f[7] = "+~\u000fX";
      f[8] = "?V7Z";
      f[9] = "lE\u0016s";
      f[10] = "rP\u001a\u0003";
      f[11] = "%\\\u001f\u0002";
      f[12] = "\nQr(";
      f[13] = "{V\u0010\u007f";
      f[14] = "M(_|\u00152F'N3t<M,Ji";
      f[15] = "Q^MX\u000fC\u0004W\u001bL1Ah\u0013\u0014_N_P\u0013\u001bN]:SG\u000e\u0005\u000e\u0004\u0004P\u001fT1\u0004YC\u001c[\u000bD\u0006K\u0012>";
      f[16] = " }6\u0014[]ie)lxb(<3\u0006O\u0000 q8\b";
      f[17] = "n|(L^\u0017(j\"G\"6S8 GX\u0017/~6MS";
      f[18] = "GF\u001b@-\u000e\u000e^\u00048)1O\u0007\u001eR9SGJ\u0015\\";
      f[19] = "HC|\u0013?}\u000eUv\u0018Cxu\u0007t\u00189}\tAb\u00122";
      f[20] = "$pV:\\eqy\u0000.bm\u001d=\u000f=\u001dy%=\u0000,\u000e\u001c";
      f[21] = "w\u000eVK\u0002F9\u000f\u001aQ=[KH\u0010\u0011[\u001a(\u0006\u0011]A";
      f[22] = "\u0002^\u0012B|pWWDVB`;\u0014D@3hGRO@x\t\u0001CMU#uGHM\u001eB";
      f[23] = "~z@v`>+s\u0016b^\u001dG7\u0019q!\"\u007f7\u0016`2G|c\u0003+ay+t\u0012z^v't\u001dqn\u007f%j\u0012\u0010";
      f[24] = ">hi\u0004\u001eAwpv|#~6)l\u0016\n\u001c>dg\u0018";
      f[25] = ")@hjzf)Oyy\u001f\u001bi\"6xo\")Rmj`e";
      f[26] = "Ks0\u00078\u0019\u001ezf\u0013\u0006\u0001r8b\u0019=_Lou\bl`I{bY<]Kcs\u0019\u0006";
      f[27] = "Y5J\u0015\u0001|\u0010-Um<<h}\u001a\b\u0016*\nuW\u0003\u0018";
      f[28] = "H#\u001c#rg\u0001;\u0003[wX@b\u00191f:H/\u0012?";
      f[29] = "Dr\u0016S\u0019\u0007D}\u0007@|z'\u0010HR\u0016\\Au\fR\u001eS";
      f[30] = "\u0010ip_\boYqo'\u001aP\u0018(uM\u001c2\u0010e~C";
      f[31] = "\b\u001d}!E.A\u0005bYi\u0011\u0000\\x3Qs\b\u0011s=";
      f[32] = "m#@A<\u0005$;_9 :ebES(Xm/N]";
      f[33] = "iNtwW5<G\"ci\u0013P\u0005&iRsnR1x\u0003LkF&)Sqi^7ii";
      f[34] = "RxT\u0000Qw\u0014n^\u000b-Ao<\\\u000bWw\u0013zJ\u0001\\";
      f[35] = "gF \r*W.^?u\u0010hfMpMm\u00106J=\u0014";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Zm.class.getClassLoader());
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
            var12 = f(988669478911261L, 0L);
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
            var23 = f(988669478911261L, 0L);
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
            var23 = f(988669478911261L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'K' && var8 != 201 && var8 != 246 && var8 != 'S') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 194) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 246) {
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
         throw new RuntimeException("a/Zm" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
