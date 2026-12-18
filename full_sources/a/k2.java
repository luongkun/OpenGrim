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

public class k2 extends Z2<qz> {
   public static final k2 o;
   private static final long a = odd.kV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[38];
   private static final String[] g = new String[38];

   private k2(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"a">(30733, 6890293027815178165L ^ var1),
            List.of(
               new rr(a<"a">(8772, 3583801383379592690L ^ var1), new lR(b<"ÿ">(-4684581896645245074L, var1), null, false), false),
               new rr(a<"a">(4213, 643601132101621708L ^ var1), new lR(b<"ÿ">(-4688026371235549629L, var1), null, false), false),
               new rr(a<"a">(11485, 4263601216194112364L ^ var1), new lR(b<"ÿ">(-4684581896645245074L, var1), null, false), false),
               new rr(a<"a">(27193, 7517959970228546954L ^ var1), new lR(b<"ÿ">(-4684474154257797082L, var1), null, false), false),
               new rr(a<"a">(21216, 5457710216495633744L ^ var1), new lR(b<"ÿ">(-4687742759324508407L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"a">(12525, 4063641198996485969L ^ var1), null),
               new Bn(a<"a">(26625, 5361701404183113662L ^ var1), null),
               new Bn(a<"a">(13605, 4243302741213835927L ^ var1), null),
               new Bn(a<"a">(20717, 326834462547777363L ^ var1), null),
               new Bn(a<"a">(18518, 4816011988460507105L ^ var1), null),
               new Bn(a<"a">(20542, 8577923339912583043L ^ var1), null),
               new Bn(a<"a">(2264, 7585213112473210723L ^ var1), null),
               new Bn(a<"a">(11412, 1563406708847274798L ^ var1), null)
            )
         ),
         qz.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My o(qz var1, int var2) {
      long var3 = a ^ 43800018587519L;

      try {
         switch (var2) {
            case 0:
               return b<"Ì">(var1, 3275373780165734263L, var3);
            case 1:
               return b<"Ì">(var1, 3276490901893409554L, var3);
            case 2:
               return b<"Ì">(var1, 3276296066060268129L, var3);
            case 3:
               return b<"Ì">(var1, 3276021125732247573L, var3);
            case 4:
               return b<"Ì">(var1, 3275640751222763406L, var3);
            default:
               throw b<"ö">(this, var2, 3276365805944584136L, var3);
         }
      } catch (Pl var5) {
         throw b<"µ">(var5, 3275564890223717368L, var3);
      }
   }

   public f3 F(qz var1, int var2) {
      long var3 = a ^ 12643798305784L;

      try {
         switch (var2) {
            case 0:
               return b<"Ì">(var1, -1588907517580456035L, var3);
            case 1:
               return b<"Ì">(var1, -1585607871557274843L, var3);
            case 2:
               return b<"Ì">(var1, -1589040049002518064L, var3);
            case 3:
               return b<"Ì">(var1, -1589346853460616032L, var3);
            case 4:
               return b<"Ì">(var1, -1589417160505577760L, var3);
            case 5:
               return b<"Ì">(var1, -1585618921906415138L, var3);
            case 6:
               return b<"Ì">(var1, -1589718471985352647L, var3);
            case 7:
               return b<"Ì">(var1, -1589436327598715286L, var3);
            default:
               throw b<"ö">(this, var2, -1585488346447273868L, var3);
         }
      } catch (Pl var5) {
         throw b<"µ">(var5, -1589198632084476033L, var3);
      }
   }

   public qz c() {
      return new qz();
   }

   static {
      long var9 = a ^ 78768763395053L;
      long var11 = var9 ^ 90837778294040L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[14];
      int var5 = 0;
      String var4 = "\u001d\u008b\u0083g@Ù¬\u000f®\u000040x\u008dfó\u0095J\u001d\u001c\u0016dµ8V~²È[À7y\u0010@\u0006ØE\u009a¢\u0099g\fsILp\u0002z\u0001 ,å\u009eÆ\u0097SÝG\"]ÍêµQ¬@ês¼Üõ=\u0095\u0014}þáîÞ\u000b\u001d\u001d\u0018\rnÔC\u0017\u0019TW\u0000òk&@é\u0099\u0096\u0093\u009aS\u0098g\u0083¨õ\u0018îø\u0002äÊ0}Í@tõ¶Éj\u001dhjm\u008eÐ¯eEX \u0017¿\u0098[âåÛôSk\u0096\u0018Dæ$\u0094÷²ý\u0004Yìx¡\u008dæ-XU;\u0003° £>Fs Õlqãö§Ö\u00ad\u0096«ñ<$ü-ÍFkØ4ïYxÀýßm\u0010÷ìNörV(\u0014\u008cjúZ¬ä*¬\u0010çì\u0018÷\u0012¨¨\"vØÏcK\u0010Í\u009a\u0018+\u0004y nPVÆª~=\u008d`!à\u0091 \u009a\u001a\u009be\u0013C\u0092\u0010³\\D}\u0085\u007f¨ã\u0085Z^íßß\u000e½\u0010;\u009e&\u00065L)\u0098ë\u009c¸¿²s6º";
      int var6 = "\u001d\u008b\u0083g@Ù¬\u000f®\u000040x\u008dfó\u0095J\u001d\u001c\u0016dµ8V~²È[À7y\u0010@\u0006ØE\u009a¢\u0099g\fsILp\u0002z\u0001 ,å\u009eÆ\u0097SÝG\"]ÍêµQ¬@ês¼Üõ=\u0095\u0014}þáîÞ\u000b\u001d\u001d\u0018\rnÔC\u0017\u0019TW\u0000òk&@é\u0099\u0096\u0093\u009aS\u0098g\u0083¨õ\u0018îø\u0002äÊ0}Í@tõ¶Éj\u001dhjm\u008eÐ¯eEX \u0017¿\u0098[âåÛôSk\u0096\u0018Dæ$\u0094÷²ý\u0004Yìx¡\u008dæ-XU;\u0003° £>Fs Õlqãö§Ö\u00ad\u0096«ñ<$ü-ÍFkØ4ïYxÀýßm\u0010÷ìNörV(\u0014\u008cjúZ¬ä*¬\u0010çì\u0018÷\u0012¨¨\"vØÏcK\u0010Í\u009a\u0018+\u0004y nPVÆª~=\u008d`!à\u0091 \u009a\u001a\u009be\u0013C\u0092\u0010³\\D}\u0085\u007f¨ã\u0085Z^íßß\u000e½\u0010;\u009e&\u00065L)\u0098ë\u009c¸¿²s6º"
         .length();
      char var3 = ' ';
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
                     o = new k2(var11);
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

                  var4 = "]y\u0018T©0\u008e¼\u0091Öªõ¤¯\u0014÷\u0014nZq©*Á¡¡\u009d'b\u0094\u0087á?\u0010\u0016\u0003ÞHéß\u0093¹\u0018\t2\u0017(%\u007f¦";
                  var6 = "]y\u0018T©0\u008e¼\u0091Öªõ¤¯\u0014÷\u0014nZq©*Á¡¡\u009d'b\u0094\u0087á?\u0010\u0016\u0003ÞHéß\u0093¹\u0018\t2\u0017(%\u007f¦"
                     .length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31054;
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
         throw new RuntimeException("a/k2", var11);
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
         throw new RuntimeException("a/k2" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 23;
         case 1 -> 42;
         case 2 -> 38;
         case 3 -> 7;
         case 4 -> 50;
         case 5 -> 25;
         case 6 -> 37;
         case 7 -> 6;
         case 8 -> 53;
         case 9 -> 2;
         case 10 -> 44;
         case 11 -> 55;
         case 12 -> 21;
         case 13 -> 54;
         case 14 -> 31;
         case 15 -> 15;
         case 16 -> 4;
         case 17 -> 10;
         case 18 -> 29;
         case 19 -> 33;
         case 20 -> 41;
         case 21 -> 5;
         case 22 -> 28;
         case 23 -> 36;
         case 24 -> 56;
         case 25 -> 49;
         case 26 -> 27;
         case 27 -> 58;
         case 28 -> 34;
         case 29 -> 59;
         case 30 -> 19;
         case 31 -> 62;
         case 32 -> 18;
         case 33 -> 40;
         case 34 -> 48;
         case 35 -> 11;
         case 36 -> 46;
         case 37 -> 9;
         case 38 -> 3;
         case 39 -> 24;
         case 40 -> 16;
         case 41 -> 47;
         case 42 -> 45;
         case 43 -> 13;
         case 44 -> 8;
         case 45 -> 30;
         case 46 -> 61;
         case 47 -> 52;
         case 48 -> 0;
         case 49 -> 35;
         case 50 -> 32;
         case 51 -> 60;
         case 52 -> 51;
         case 53 -> 17;
         case 54 -> 20;
         case 55 -> 26;
         case 56 -> 63;
         case 57 -> 14;
         case 58 -> 39;
         case 59 -> 43;
         case 60 -> 1;
         case 61 -> 57;
         case 62 -> 12;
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

      g[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      f[0] = "\"\u0017lE";
      f[1] = "A\u001c?+";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "S-m/";
      f[4] = "Ig*\u0018";
      f[5] = "\u0000@%}";
      f[6] = "*\u00059K";
      f[7] = "'mM$t\u001d,b\\k\u0013\u001f)iC\n/\u0005\u0002jy*/\u001f)\u007f~=9\u0014=xR*4";
      f[8] = "\u000fX\u0002\n";
      f[9] = "0`Oz";
      f[10] = "<aH\\";
      f[11] = "(yG\f";
      f[12] = "d4x\u0017";
      f[13] = "\u001eG*/";
      f[14] = ",p&G6\u0005'\u007f7\bW\u000b,t3R";
      f[15] = "\u007f5lfI!q.6\r6\u0019\"%8d\u001ecas$wx a%jj\u0000{p\u007fe\rB\"u253\u0002gxrU";
      f[16] = "NYNvM@@B\u0014\u001d\u0015x\u0011\u001b\u001bvG\u001a\u0011E\u0007w|C\u0012O\u001c&\u001eCLS\u001d\u001d";
      f[17] = "N^F\u0005\u0007\u0011\r\bZ\u0016a2\u00154\u0015\f\n\u0000\u0017P\u0010U\u001c\u0016";
      f[18] = " ]\u0010b0\u0014d\u0000KcP(\u001cX\u0007x7\u0013gZGw=";
      f[19] = "]5BL\u001a\u0001\u0011cX\t!7l?\u0000\u000b\u001fQ\u0007sV\u0011Z";
      f[20] = "8JtI-\u000e|\u0017/HM\u0015\u0004OcS*\t\u007fM#\\ ";
      f[21] = "\n\\(k\u0014\u000eI\n4xr-d6zb\u001e\u000eI\b)x\u0011\u0015";
      f[22] = "UK_7^X[P\u0005\\\u0004`\b[\u000b5\t\u001aK\r\u0017&o";
      f[23] = "\u001b\u001c S4\u007fWJ:\u0016\u000fm*\u0016b\u00141/AZ4\u000et";
      f[24] = "sl\\6vP71\u00077\u0016rOiK,qW4k\u000b#{";
      f[25] = "?N!`(K1U{\u000b~sb^ub\u007f\t!\biq\u0019J!^'la\u00110\u0004(\u000b$\u0011>\f)dhC6V\u0018";
      f[26] = "!UHh]wb\u0003T{;T)?\u001aaWwb\u0001I{Xl";
      f[27] = "<\u001e%[@M2\u0005\u007f0.ua\u001ev\u000f\u0016\r:\u000f,\u0000qH`\u0019}Y\b\u0018)[,0";
      f[28] = "NK\u001eDp\u000f\n\u0016EE\u0010-\rrHGt\n\u0017\tJ\u0007{\u0000";
      f[29] = "k\u0017o'\u0002\u0018/J4&b\u0002W\u0012x=\u0005\u001f,\u001082\u000f";
      f[30] = "1%n\u0004:Tux5\u0005ZY\r y\u001e=Sv\"9\u00117";
      f[31] = "m\u000b'\u001ag\u0011.];\t\u000128au\u00150\u00195\u001bvB1\u0006";
      f[32] = "Z8c\u0016r\n\u0016nySI\u000ek2!QwZ\u0000~wK2";
      f[33] = "\n\u0007\u0001jHRFQ\u001b/sz;\rC-M\u0002PA\u00157\b";
      f[34] = "\b!W(8rL|\f)XA4$@2?uO&\u0000=5";
      f[35] = "Uww%L(\u0011*,$,+ir`?K/\u0012p 0A";
      f[36] = "T'f\u0010^fZ<<{\u000e^\t'5D\b&R6oKoc\b >\u0012\u00163Abo{";
      f[37] = "\u0015Ssq\u0000UQ\u000e(p`p)Z|c\u000f\u000bT\rcp\u0007";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, k2.class.getClassLoader());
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
            var12 = f(1028782374085528L, 0L);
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
            var23 = f(1028782374085528L, 0L);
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
            var23 = f(1028782374085528L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 204 && var8 != 219 && var8 != 255 && var8 != 249) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 181) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 219) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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
         throw new RuntimeException("a/k2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
