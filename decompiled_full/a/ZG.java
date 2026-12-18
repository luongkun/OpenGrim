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

public class ZG extends Z2<qY> {
   public static final ZG i;
   private static final long a = odd.GU(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[39];
   private static final String[] g = new String[39];

   private ZG(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"e">(21156, 4314112450411956103L ^ var1),
            List.of(
               new rr(
                  a<"e">(26500, 7362892852492677804L ^ var1),
                  new lR(b<"D">(3308817825754238559L, var1), a<"e">(4928, 4570903431401883247L ^ var1), false),
                  false
               ),
               new rr(a<"e">(2951, 4181441076831674023L ^ var1), new lR(b<"D">(3307540314919838346L, var1), null, false), false),
               new rr(a<"e">(14371, 3260976556213824777L ^ var1), new lR(b<"D">(3307314880503841422L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"e">(32190, 3559425133981804695L ^ var1), new lR(b<"D">(3307314880503841422L, var1), null, false)),
               new Bn(a<"e">(19993, 6558876672045390652L ^ var1), null),
               new Bn(a<"e">(4376, 557633285820892222L ^ var1), null),
               new Bn(a<"e">(25763, 9161802005706977666L ^ var1), null),
               new Bn(a<"e">(5485, 5668031667142606922L ^ var1), null),
               new Bn(a<"e">(29217, 1297362396000495365L ^ var1), null),
               new Bn(a<"e">(27315, 2445909160468856728L ^ var1), null),
               new Bn(a<"e">(12032, 298500708404099618L ^ var1), null),
               new Bn(a<"e">(4495, 1282157858948138145L ^ var1), null)
            )
         ),
         qY.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 110516946018255L;
      return List.of(b<"D">(8628157876120613887L, var1));
   }

   public My X(qY var1, int var2) {
      long var3 = a ^ 19271713301138L;

      try {
         switch (var2) {
            case 0:
               return b<"B">(var1, 5398749671427856339L, var3);
            case 1:
               return b<"B">(var1, 5398879870729641661L, var3);
            case 2:
               return b<"B">(var1, 5396175000242192982L, var3);
            default:
               throw b<"¥">(this, var2, 5399187029590418201L, var3);
         }
      } catch (Pl var5) {
         throw b<"i">(var5, 5399066985566892622L, var3);
      }
   }

   public f3 F(qY var1, int var2) {
      long var3 = a ^ 75355846796102L;

      try {
         switch (var2) {
            case 0:
               return b<"B">(var1, -8415484350715516919L, var3);
            case 1:
               return b<"B">(var1, -8415678297557943093L, var3);
            case 2:
               return b<"B">(var1, -8414435224873392485L, var3);
            case 3:
               return b<"B">(var1, -8415811046819773365L, var3);
            case 4:
               return b<"B">(var1, -8415265000838556530L, var3);
            case 5:
               return b<"B">(var1, -8415399259186785474L, var3);
            case 6:
               return b<"B">(var1, -8414579477329169268L, var3);
            case 7:
               return b<"B">(var1, -8415838075853327893L, var3);
            case 8:
               return b<"B">(var1, -8415102612154819002L, var3);
            default:
               throw b<"¥">(this, var2, -8415025387711467704L, var3);
         }
      } catch (Pl var5) {
         throw b<"i">(var5, -8414690171167296614L, var3);
      }
   }

   public qY w() {
      return new qY();
   }

   static {
      long var9 = a ^ 97551425697565L;
      long var11 = var9 ^ 97513367755519L;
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
      String var4 = "HU´¼)\u001f¾ìô\u0097\u0002\u0091ñð#¤7\bçs£ìP\u0093\u0018÷l\u009b, Í\u0002Y\u0012ÈM_æ\f\u009a\u0013R4Qö¹0.B ¸Ñ\nQ*¢ñÎXª1\u001c½%1\u00ad\u0017Ãv(\u009d`eÙY×1íÞ;\u00169 þ>gmÇ9å×uIº¥%ø\u0004Ó\u009eÇµgµUî\u009eDÙ\u0093)>\u0083ø\u009d\u0018Ý)\u001b5ø`Úäj1g¼@c\u0092~\u0099\u0005\u0006\u001eÍö\u0017@ ªôô\u001dýÑbHz[\u009cblÆgà^\u001cbX\u0086Cë£\u0080þó_ \u008b9\u0097\u0010\u001dlSä0\u0094S,ÿHë¸\u0080?\u00066\u0018\u00143\u008bé\b5\u008f\u000f3¦å.\fÍUw\u0017\u000e\n4¿Òúù \\\u0001Q²ÊÑ\b\u0000ºiqJ*î\u008eL\u0080W@±\u009buj-\u008cßç(ãâ\u0087#\u0010?\u0013U\u0000Pç\u0080û(x»å K\u0083A\u0010I$V\u0092P²>½:À\u009bõ\u0087-áM\u0010Líj²ÝZNÑe\u0002ÒÐ«¹¢o";
      int var6 = "HU´¼)\u001f¾ìô\u0097\u0002\u0091ñð#¤7\bçs£ìP\u0093\u0018÷l\u009b, Í\u0002Y\u0012ÈM_æ\f\u009a\u0013R4Qö¹0.B ¸Ñ\nQ*¢ñÎXª1\u001c½%1\u00ad\u0017Ãv(\u009d`eÙY×1íÞ;\u00169 þ>gmÇ9å×uIº¥%ø\u0004Ó\u009eÇµgµUî\u009eDÙ\u0093)>\u0083ø\u009d\u0018Ý)\u001b5ø`Úäj1g¼@c\u0092~\u0099\u0005\u0006\u001eÍö\u0017@ ªôô\u001dýÑbHz[\u009cblÆgà^\u001cbX\u0086Cë£\u0080þó_ \u008b9\u0097\u0010\u001dlSä0\u0094S,ÿHë¸\u0080?\u00066\u0018\u00143\u008bé\b5\u008f\u000f3¦å.\fÍUw\u0017\u000e\n4¿Òúù \\\u0001Q²ÊÑ\b\u0000ºiqJ*î\u008eL\u0080W@±\u009buj-\u008cßç(ãâ\u0087#\u0010?\u0013U\u0000Pç\u0080û(x»å K\u0083A\u0010I$V\u0092P²>½:À\u009bõ\u0087-áM\u0010Líj²ÝZNÑe\u0002ÒÐ«¹¢o"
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
                     i = new ZG(var11);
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

                  var4 = "\u0094öX\nv×7c¹ö\u0094\ræuhð\u0010KD\u0013$É\u008c\\h]\u0004QF`}mR";
                  var6 = "\u0094öX\nv×7c¹ö\u0094\ræuhð\u0010KD\u0013$É\u008c\\h]\u0004QF`}mR".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30913;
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
         throw new RuntimeException("a/ZG", var11);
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
         throw new RuntimeException("a/ZG" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 54;
         case 1 -> 58;
         case 2 -> 29;
         case 3 -> 37;
         case 4 -> 23;
         case 5 -> 18;
         case 6 -> 45;
         case 7 -> 14;
         case 8 -> 44;
         case 9 -> 9;
         case 10 -> 47;
         case 11 -> 55;
         case 12 -> 21;
         case 13 -> 57;
         case 14 -> 59;
         case 15 -> 34;
         case 16 -> 3;
         case 17 -> 6;
         case 18 -> 36;
         case 19 -> 43;
         case 20 -> 26;
         case 21 -> 42;
         case 22 -> 52;
         case 23 -> 33;
         case 24 -> 49;
         case 25 -> 16;
         case 26 -> 2;
         case 27 -> 17;
         case 28 -> 53;
         case 29 -> 60;
         case 30 -> 8;
         case 31 -> 48;
         case 32 -> 30;
         case 33 -> 31;
         case 34 -> 51;
         case 35 -> 25;
         case 36 -> 61;
         case 37 -> 5;
         case 38 -> 22;
         case 39 -> 12;
         case 40 -> 15;
         case 41 -> 41;
         case 42 -> 56;
         case 43 -> 38;
         case 44 -> 62;
         case 45 -> 10;
         case 46 -> 0;
         case 47 -> 24;
         case 48 -> 28;
         case 49 -> 35;
         case 50 -> 32;
         case 51 -> 19;
         case 52 -> 39;
         case 53 -> 46;
         case 54 -> 7;
         case 55 -> 4;
         case 56 -> 40;
         case 57 -> 63;
         case 58 -> 20;
         case 59 -> 11;
         case 60 -> 27;
         case 61 -> 1;
         case 62 -> 50;
         default -> 13;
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
      f[0] = "\u001b\u0006 X";
      f[1] = "!\u001a\"V";
      f[2] = "U\t[0";
      f[3] = "\t\u001cD\u0012";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = ":sPc*11|A,M34w^Mq)\u001ftdmq34aczg8 fOmj";
      f[6] = "\u0010r\u0013^";
      f[7] = "[9\f ";
      f[8] = "rG[J";
      f[9] = "\u0014\u0000V!";
      f[10] = "\"New";
      f[11] = "P\u0005\u0002f";
      f[12] = "#$0r";
      f[13] = "}R5\u0006";
      f[14] = "g\u001d(w";
      f[15] = "2;@\u001f";
      f[16] = "UjU{x<^eD4\u00192Un@n";
      f[17] = "\u001f1\u0001P\u000b1\u001cl\u0001\u0012e\u001f!0\u0014BX+C3\f\\\u0003";
      f[18] = "\u0002\\\u0015\u0004g>T[Y\u0002\u000e!=\u0007\u0001\np1[Q\u0006Fv";
      f[19] = "kPYB=\u001eh\rY\u0000S\u0017UQLPn\u00047RTN5";
      f[20] = "%^\u0011sO\u0007s\u0002\u0010&~C\u0014RP>O\f.\u0004\f?\u001a";
      f[21] = ";U\u0002cu6l\n\\9\f7\u0002\b^zm*\u007fMQbgH";
      f[22] = "&N\u0016\u00070C%\u0013\u0016E^s\u0018O\u0003\u0015cYzL\u001b\u000b8";
      f[23] = "{\u001dy8FB,B'b?lB@%!^^?\u0005*9T<y\u0010$/NZ.\u001f+,?U)\r5%YA'\u0010y^";
      f[24] = "Y\\MD/\u001dQN\u0011 \n\b8REL\"LF]\fA";
      f[25] = "\u0016@\u0011\u001b\u0013MA\u001fOAj}/\u001dM\u0002\u000bQRXB\u001a\u00013\u0014ML\f\u001bUCBC\u000fjZK_ZL\u0007UUQE}";
      f[26] = ":)\n\u00059\u000fmvT_@\u0010\u0003sW\u000f1\u0000e$X\u00002q8-D\u000f~\fbp\u0004\b@";
      f[27] = ";fR.\r@8;RlcpzX\u0007-\r\ro:\u00045\u0013V";
      f[28] = "NS'\u0014x\u0005M\u000e'V\u0016\rpR2\u0006+\u001f\u0012Q*\u0018p";
      f[29] = "[u\u000frgeSgS\u0016B]::^'qlFf\u0006lq";
      f[30] = "\u000fISkdz\f\u0014S)\ne1HFy7`SK^gl";
      f[31] = "8A8-\"?nFt+K6\u0007\u001a,#50aL+o3";
      f[32] = "9\u0002O\u0006/\u007f:_ODA^\u0007\u0003Z\u0014|ee\u0000B\n'";
      f[33] = "\u001c2\u0000.\u001e_Km^tgH%iU+\u0016S\u0019jO-\u0019!\u001f7R9\u0015\u001d\u001c-T6g";
      f[34] = "3\u0014\u0000|[t0I\u0000>5e\r\u0015\u0015n\bno\u0016\rpS";
      f[35] = "L[\u000eR7\u0019\u001b\u0004P\bN8u\u0001SX?\u0016\u0013V\\W<gN_@Xp\u001a\u0014\u0002\u0000_N";
      f[36] = "!M@\u0014wldBX\u001e\u0015F[ \u0002\u001c)  \u001e\u0007I+o";
      f[37] = "S\u0007}5Bw\u0005\u000013+[l\\i;Ux\n\nnwS";
      f[38] = "\u0012tp\u0011\rc\u0011)pScT,tp\u000f\u0012aBst\u0016\u0019";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, ZG.class.getClassLoader());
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
            var12 = f(1164775701709180L, 0L);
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
            var23 = f(1164775701709180L, 0L);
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
            var23 = f(1164775701709180L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'B' && var8 != 232 && var8 != 'D' && var8 != 'm') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 165) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'i') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'B') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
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
         throw new RuntimeException("a/ZG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
