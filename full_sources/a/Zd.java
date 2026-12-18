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

public class Zd extends Z2<qr> {
   public static final Zd X;
   private static final long a = odd.zM(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[36];
   private static final String[] g = new String[36];

   private Zd(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"c">(26271, 3258758833177030490L ^ var1),
            List.of(
               new rr(a<"c">(11908, 3590256529194985287L ^ var1), new lR(b<"ê">(-5700389232486138931L, var1), null, false), false),
               new rr(
                  a<"c">(13484, 2963560365502086497L ^ var1),
                  new lR(b<"ê">(-5698220449586873996L, var1), a<"c">(20499, 5415173918723332561L ^ var1), false),
                  false
               ),
               new rr(a<"c">(268, 5945912574009018568L ^ var1), new lR(b<"ê">(-5699755888583039634L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"c">(32009, 8384563804918117573L ^ var1), null),
               new Bn(a<"c">(26228, 4146581559887523764L ^ var1), null),
               new Bn(a<"c">(1524, 1572434077090548786L ^ var1), null),
               new Bn(a<"c">(5635, 5687889779424567236L ^ var1), null),
               new Bn(a<"c">(26227, 6071779780310462397L ^ var1), null),
               new Bn(a<"c">(15933, 2239172208676190204L ^ var1), null),
               new Bn(a<"c">(2419, 7301228358033834172L ^ var1), null),
               new Bn(a<"c">(2306, 3789921118537941192L ^ var1), null)
            )
         ),
         qr.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 10026248794059L;
      return List.of(b<"ê">(8628116345474585327L, var1));
   }

   public My c(qr var1, int var2) {
      long var3 = a ^ 41283559682945L;

      try {
         switch (var2) {
            case 0:
               return b<"O">(var1, -1443538382968675053L, var3);
            case 1:
               return b<"O">(var1, -1443961690972773866L, var3);
            case 2:
               return b<"O">(var1, -1442638844380825982L, var3);
            default:
               throw b<"X">(this, var2, -1443890488674864562L, var3);
         }
      } catch (Pl var5) {
         throw b<"g">(var5, -1444448293389750371L, var3);
      }
   }

   public f3 k(qr var1, int var2) {
      long var3 = a ^ 65289556435868L;

      try {
         switch (var2) {
            case 0:
               return b<"O">(var1, -4905575974681658405L, var3);
            case 1:
               return b<"O">(var1, -4906929896391984327L, var3);
            case 2:
               return b<"O">(var1, -4905338952130692445L, var3);
            case 3:
               return b<"O">(var1, -4906585365606073263L, var3);
            case 4:
               return b<"O">(var1, -4906205502072826255L, var3);
            case 5:
               return b<"O">(var1, -4906465145630593287L, var3);
            case 6:
               return b<"O">(var1, -4906349218016556726L, var3);
            case 7:
               return b<"O">(var1, -4906168323973549972L, var3);
            default:
               throw b<"X">(this, var2, -4906859612815404755L, var3);
         }
      } catch (Pl var5) {
         throw b<"g">(var5, -4906294647117250688L, var3);
      }
   }

   public qr s() {
      return new qr();
   }

   static {
      long var9 = a ^ 93478165430956L;
      long var11 = var9 ^ 40535675105871L;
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
      String var4 = "=E\"N\u0010\tÕ¢µâSF2\u0003$n 'Z¶¦\u000b\u0094\n ëEtc\u0089<q?©údcö£ª\u001a(¿í{è|á<TÙ\\bvQ\u0015\u0001\u0018X\u0006}øÉÒÕ»Ö\u0091\"»\u0016èý¢»#ÃÖ\bû\u0015½\u0018º+|qËj\u0092\u001fé\u0089\u0086í\u0016£mq\u0017Îa\rJLR\u0001 1A\u0096ño!ãðõ\rÖ½R.b¯õ²\u0093~ \u001ag\\yM>\u009cæÎ§3\u00188\u008a²«\u001e¼ð{F\u009b\u000bkzº[¨M\u0003\u0017\u0012\u0006\u0019¸s tþ#(±\u000e¯k\u0015Ød\u0011kb`\u000e\u00ad@õ]GîC\f\u008e)\u0013#ù\u000fB\u009a\u00186|ê¬ÊèßÂcØïØ/w\u009c¯Üó;h\u008b\u0088uÉ È§f¬Q\u0018}Ãwr\f\u0092r«ô<Ãú×+¹²\u0083\u0098Kè\u0015\u0086¾xÓ\u001a\u00189*Ûî&ãìû|ºÓÐ\u009d^,®\u0018¡<Û(ËãÑ\u0010[\u001d)\u0092¼ó\u0010\u0096ÉÚ\u001b\u0088Ë\"æ*";
      int var6 = "=E\"N\u0010\tÕ¢µâSF2\u0003$n 'Z¶¦\u000b\u0094\n ëEtc\u0089<q?©údcö£ª\u001a(¿í{è|á<TÙ\\bvQ\u0015\u0001\u0018X\u0006}øÉÒÕ»Ö\u0091\"»\u0016èý¢»#ÃÖ\bû\u0015½\u0018º+|qËj\u0092\u001fé\u0089\u0086í\u0016£mq\u0017Îa\rJLR\u0001 1A\u0096ño!ãðõ\rÖ½R.b¯õ²\u0093~ \u001ag\\yM>\u009cæÎ§3\u00188\u008a²«\u001e¼ð{F\u009b\u000bkzº[¨M\u0003\u0017\u0012\u0006\u0019¸s tþ#(±\u000e¯k\u0015Ød\u0011kb`\u000e\u00ad@õ]GîC\f\u008e)\u0013#ù\u000fB\u009a\u00186|ê¬ÊèßÂcØïØ/w\u009c¯Üó;h\u008b\u0088uÉ È§f¬Q\u0018}Ãwr\f\u0092r«ô<Ãú×+¹²\u0083\u0098Kè\u0015\u0086¾xÓ\u001a\u00189*Ûî&ãìû|ºÓÐ\u009d^,®\u0018¡<Û(ËãÑ\u0010[\u001d)\u0092¼ó\u0010\u0096ÉÚ\u001b\u0088Ë\"æ*"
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
                     X = new Zd(var11);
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

                  var4 = "½\u009d#$\u000e©.\u0004î;¥Ù\u0085ç÷ \u0010{\u0005P¦\u008b\u0099¿\u0099ßæ\u009fìé³\u00adI";
                  var6 = "½\u009d#$\u000e©.\u0004î;¥Ù\u0085ç÷ \u0010{\u0005P¦\u008b\u0099¿\u0099ßæ\u009fìé³\u00adI".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14629;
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
         throw new RuntimeException("a/Zd", var11);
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
         throw new RuntimeException("a/Zd" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 55;
         case 1 -> 12;
         case 2 -> 11;
         case 3 -> 7;
         case 4 -> 52;
         case 5 -> 60;
         case 6 -> 9;
         case 7 -> 62;
         case 8 -> 56;
         case 9 -> 17;
         case 10 -> 1;
         case 11 -> 36;
         case 12 -> 47;
         case 13 -> 0;
         case 14 -> 31;
         case 15 -> 61;
         case 16 -> 34;
         case 17 -> 40;
         case 18 -> 26;
         case 19 -> 63;
         case 20 -> 54;
         case 21 -> 5;
         case 22 -> 33;
         case 23 -> 22;
         case 24 -> 16;
         case 25 -> 2;
         case 26 -> 32;
         case 27 -> 24;
         case 28 -> 21;
         case 29 -> 15;
         case 30 -> 18;
         case 31 -> 57;
         case 32 -> 19;
         case 33 -> 25;
         case 34 -> 44;
         case 35 -> 59;
         case 36 -> 41;
         case 37 -> 14;
         case 38 -> 48;
         case 39 -> 39;
         case 40 -> 8;
         case 41 -> 20;
         case 42 -> 4;
         case 43 -> 13;
         case 44 -> 10;
         case 45 -> 37;
         case 46 -> 6;
         case 47 -> 42;
         case 48 -> 23;
         case 49 -> 58;
         case 50 -> 45;
         case 51 -> 35;
         case 52 -> 49;
         case 53 -> 29;
         case 54 -> 46;
         case 55 -> 53;
         case 56 -> 51;
         case 57 -> 28;
         case 58 -> 3;
         case 59 -> 43;
         case 60 -> 50;
         case 61 -> 38;
         case 62 -> 30;
         default -> 27;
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
      f[0] = "\t\bR\u0015";
      f[1] = "\b5Du";
      f[2] = "/\f=-";
      f[3] = ",\u0017AG";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "zA^L\u0012cqNO\u0003uatEPbI{_FjBIatSmU_j`TABR";
      f[6] = "GaX.";
      f[7] = "C\u000e0.";
      f[8] = "\u000f8Cq";
      f[9] = "U-B ";
      f[10] = "jHye";
      f[11] = "?M\u0019\u001a";
      f[12] = "tcDb";
      f[13] = "?\brv";
      f[14] = "29\u001ag!\u000f96\u000b(@\u00012=\u000fr";
      f[15] = "\f)F\u000e!&\u0001.Ds\u001e\u001a\u0017h\u0015\u000e}{\u001a7I";
      f[16] = "\u0006\u0004arN2\u000f\u00068xsS?^9r\u000e4O\n\u007f|\b\f\u0004\u0005j;LpR\u000em\u007fs";
      f[17] = "\f\u000f?\u001a5 \nN~\u001c\u000b\u0013W>y\u0018`0AB6\u001fg=";
      f[18] = "\t{hH09\u0004|j5(\u0005\u0012:;Hld\u001feg";
      f[19] = "\u001c6W3d.\u00154\u000e9Ys%k\u000696.YmGx0\u0010\u001eoF?a`J)H9Y.W8\u000e3c)\u001a=IB";
      f[20] = "xEN\u001fY7,O^\u0003g I\u0017A\n\u001eg'CK\u001a\u0002";
      f[21] = "9tK\fX1u}K\u001e=\u0006\t6A\u0014]/rzH\u0014O";
      f[22] = "(F\u001aE$A!DCO\u0019\u0014\u0011\u001bKOvAm\u001d\n\u000ep\u007f*\u001f\u000bI!\u000f~Y\u0005O\u0019O _\u0001\b)O)C\u00044";
      f[23] = "\u0001{|\u0011\\Z\u0007:=\u0017bi|J9F\u0002_M(cBRA";
      f[24] = "gH2(Q}nJk\"l*^\u00138)\u0005>,\u0013\"d\u0017CdC\"0\u00111dYo\"l";
      f[25] = "N&\u0014g&;C!\u0016\u001a\u0007\u0007UgGgzfX8\u001b";
      f[26] = "r\u000fF(dM\u007f\bDUE\u000e\u0014\u000f\u0017kxLu\u0002H7";
      f[27] = "\t:reCY\u0004=p\u0018Ze\u0012{!e\u001f\u0004\u001f$}";
      f[28] = "'75\u001ef\n*07ch6<vf\u001e:W1):";
      f[29] = "Ah*j'O\u0015b:v\u0019Np:%\u007f`\u001f\u001en/o|";
      f[30] = "K\u0003\u001b'\"7B\u0001B-\u001frr^J-p7\u000eX\u000blv\t";
      f[31] = "#OGmzK.HE\u0010Jw8\u000e\u0014m&\u00165QH";
      f[32] = "*\u0005\u00106\u0004(#\u0007I<9w\u0013_H6D.c\u000b\u000e8B\u0016(\u0004\u001b\u007f\u0006j~\u000f\u001c;9";
      f[33] = "t \u0004\u0015\u0000\ny'\u0006h\u00006oaW\u0015\\Wb>\u000b";
      f[34] = "Pi\u0006\u00149u\u0004c\u0016\b\u0007Qa;\t\u0001~%\u000fo\u0003\u0011b";
      f[35] = "m7\u0004\u0007`\u000b`0\u0006zF75:V\u001e:Ht/\u0012\u001b";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Zd.class.getClassLoader());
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
            var12 = f(1049990357256937L, 0L);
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
            var23 = f(1049990357256937L, 0L);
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
            var23 = f(1049990357256937L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'O' && var8 != 250 && var8 != 234 && var8 != 197) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'X') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'g') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 234) {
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
         throw new RuntimeException("a/Zd" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
