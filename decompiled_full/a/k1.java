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

public class k1 extends Z2<I2> {
   public static final k1 R;
   private static final long a = odd.TV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private k1(int var1, short var2, int var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new C7(
            a<"g">(21345, 7045891323649767834L ^ var4),
            List.of(new rr(a<"g">(8569, 4861750270376856451L ^ var4), new lR(b<"Å">(6797232760646184534L, var4), null, false), false)),
            List.of(
               new Bn(a<"g">(7735, 440922294787699919L ^ var4), null),
               new Bn(a<"g">(26259, 4360918317179964519L ^ var4), null),
               new Bn(a<"g">(20426, 6785148466304853301L ^ var4), null),
               new Bn(a<"g">(22117, 5580588723964132507L ^ var4), null),
               new Bn(a<"g">(27925, 4207193561559369705L ^ var4), null),
               new Bn(a<"g">(31717, 7962118687288430864L ^ var4), null),
               new Bn(a<"g">(13954, 167126126720310399L ^ var4), null),
               new Bn(a<"g">(32721, 6894842490283955496L ^ var4), null)
            )
         ),
         I2.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My e(I2 var1, int var2) {
      long var3 = a ^ 99910460736878L;

      try {
         switch (var2) {
            case 0:
               return b<"Õ">(var1, -6185182534495500059L, var3);
         }
      } catch (Pl var5) {
         throw b<"U">(var5, -6184629789577751245L, var3);
      }

      throw b<"i">(this, var2, -6185202257675681859L, var3);
   }

   public f3 K(I2 var1, int var2) {
      long var3 = a ^ 84815312021615L;

      try {
         switch (var2) {
            case 0:
               return b<"Õ">(var1, 5128957770810490241L, var3);
            case 1:
               return b<"Õ">(var1, 5127420426234386972L, var3);
            case 2:
               return b<"Õ">(var1, 5128791856480863811L, var3);
            case 3:
               return b<"Õ">(var1, 5128437667547493772L, var3);
            case 4:
               return b<"Õ">(var1, 5128259310087601223L, var3);
            case 5:
               return b<"Õ">(var1, 5128357870788108443L, var3);
            case 6:
               return b<"Õ">(var1, 5128020741517921059L, var3);
            case 7:
               return b<"Õ">(var1, 5128332478748761855L, var3);
            default:
               throw b<"i">(this, var2, 5127954167411179141L, var3);
         }
      } catch (Pl var5) {
         throw b<"U">(var5, 5128139845505759282L, var3);
      }
   }

   public I2 p() {
      return new I2();
   }

   static {
      long var9 = a ^ 136402866263607L;
      long var10001 = var9 ^ 137837934708832L;
      int var11 = (int)((var9 ^ 137837934708832L) >>> 32);
      int var12 = (int)((var9 ^ 137837934708832L) << 32 >>> 48);
      int var13 = (int)(var10001 << 48 >>> 48);
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[10];
      int var5 = 0;
      String var4 = "¤\u0082Üøb\u0018\u0098Ò;Qfö°\u009eEêÚ\u008c¦\u0010=§·\u001f I!1òÆ(8'\u0004½[\u0081ø\u008e)Ö¿\\Dp§\rv\u0002e\u001d¿.Óf\b\u0003\u0018\u0098\u0000ÚC)Sº{\u008e'¿\u000bU×Q\\?p\u0095\u0097\u0082\u0087\u001b\u008b\u0018)\ncâO]bsQ&h\u0001ªiù½Ó'§RP\u009e\u0080E\u0010/\r\u009bõßÒ:¶ûÇà¡BÑ{«\u0010·B\u009cêX¦ÈâÅ¸ô(\"\u0092¸å\u0018\u0006\u009f\u0094{\u0017I$-Üà\u0087\u0086\\Þ\u008e\u008f¬àÓUì³ck ¢³W\u0084k\u0098ÚC\u0014æYm\u009eÈ\u008fC\u0001\u0087u\u0001b»\u008d¯ø\u0099L{0aØo";
      int var6 = "¤\u0082Üøb\u0018\u0098Ò;Qfö°\u009eEêÚ\u008c¦\u0010=§·\u001f I!1òÆ(8'\u0004½[\u0081ø\u008e)Ö¿\\Dp§\rv\u0002e\u001d¿.Óf\b\u0003\u0018\u0098\u0000ÚC)Sº{\u008e'¿\u000bU×Q\\?p\u0095\u0097\u0082\u0087\u001b\u008b\u0018)\ncâO]bsQ&h\u0001ªiù½Ó'§RP\u009e\u0080E\u0010/\r\u009bõßÒ:¶ûÇà¡BÑ{«\u0010·B\u009cêX¦ÈâÅ¸ô(\"\u0092¸å\u0018\u0006\u009f\u0094{\u0017I$-Üà\u0087\u0086\\Þ\u008e\u008f¬àÓUì³ck ¢³W\u0084k\u0098ÚC\u0014æYm\u009eÈ\u008fC\u0001\u0087u\u0001b»\u008d¯ø\u0099L{0aØo"
         .length();
      char var3 = 24;
      int var15 = -1;

      label27:
      while (true) {
         String var16 = var4.substring(++var15, var15 + var3);
         byte var18 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var16.getBytes("ISO-8859-1"));
            String var23 = a(var8).intern();
            switch (var18) {
               case 0:
                  var7[var5++] = var23;
                  if ((var15 += var3) >= var6) {
                     c = var7;
                     d = new ConcurrentHashMap();
                     R = new k1(var11, (short)var12, var13);
                     return;
                  }

                  var3 = var4.charAt(var15);
                  break;
               default:
                  var7[var5++] = var23;
                  if ((var15 += var3) < var6) {
                     var3 = var4.charAt(var15);
                     continue label27;
                  }

                  var4 = "\u0086\u008dë.u\u0000'²\t\u0000ó_*m8\u0097Tç\u0017ôr¾¶¶ \u0002$\u000eÁÚ\u0006\u001cp\u009fÛ\u0096Ð3\tÁ\u001b\u0006ßÎ\u0006@ÀpJ7a>Þ\u000b?#Ø";
                  var6 = "\u0086\u008dë.u\u0000'²\t\u0000ó_*m8\u0097Tç\u0017ôr¾¶¶ \u0002$\u000eÁÚ\u0006\u001cp\u009fÛ\u0096Ð3\tÁ\u001b\u0006ßÎ\u0006@ÀpJ7a>Þ\u000b?#Ø"
                     .length();
                  var3 = 24;
                  var15 = -1;
            }

            var16 = var4.substring(++var15, var15 + var3);
            var18 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13482;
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
         throw new RuntimeException("a/k1", var11);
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
         throw new RuntimeException("a/k1" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 63;
         case 1 -> 30;
         case 2 -> 59;
         case 3 -> 16;
         case 4 -> 17;
         case 5 -> 20;
         case 6 -> 15;
         case 7 -> 3;
         case 8 -> 28;
         case 9 -> 22;
         case 10 -> 5;
         case 11 -> 42;
         case 12 -> 11;
         case 13 -> 4;
         case 14 -> 39;
         case 15 -> 19;
         case 16 -> 13;
         case 17 -> 51;
         case 18 -> 8;
         case 19 -> 34;
         case 20 -> 12;
         case 21 -> 52;
         case 22 -> 48;
         case 23 -> 47;
         case 24 -> 62;
         case 25 -> 21;
         case 26 -> 26;
         case 27 -> 33;
         case 28 -> 1;
         case 29 -> 24;
         case 30 -> 41;
         case 31 -> 6;
         case 32 -> 27;
         case 33 -> 57;
         case 34 -> 44;
         case 35 -> 53;
         case 36 -> 29;
         case 37 -> 61;
         case 38 -> 9;
         case 39 -> 18;
         case 40 -> 36;
         case 41 -> 55;
         case 42 -> 14;
         case 43 -> 54;
         case 44 -> 49;
         case 45 -> 2;
         case 46 -> 56;
         case 47 -> 50;
         case 48 -> 38;
         case 49 -> 10;
         case 50 -> 46;
         case 51 -> 7;
         case 52 -> 60;
         case 53 -> 23;
         case 54 -> 35;
         case 55 -> 43;
         case 56 -> 31;
         case 57 -> 40;
         case 58 -> 25;
         case 59 -> 0;
         case 60 -> 58;
         case 61 -> 37;
         case 62 -> 32;
         default -> 45;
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
      f[0] = "\u001c`\u0017t";
      f[1] = "\u000f\u00167\u001e";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "B\u0011\u001bj";
      f[4] = ">c\f-";
      f[5] = "N\bk\u0014";
      f[6] = "\u001d&D_";
      f[7] = ">W L";
      f[8] = "A2\u0005r";
      f[9] = "#g\u001d0\f\u001e(h\f\u007fk\u001c-c\u0013\u001eW\u0006\u0006`)>W\u001c-u.)A\u00179r\u0002>L";
      f[10] = "FU0\"";
      f[11] = "\u0004rb\u00048\u001d\u000f}sKY\u0013\u0004vw\u0011";
      f[12] = "HW\u007fwI\u000f\u0004EtLNlM@(p\rP\u000bEp,6";
      f[13] = "36F[fKbr\u0019\u001eZk\u000e1G\u001b*\u0005skF\u0019=";
      f[14] = "\u000e\u0002Ax<\b\nAV*F\u001e5\u0004\u0006?{\u001dZ\u0000E()";
      f[15] = "Q`'\nZ^\u0000$xOfYlg&J\u0016\u0010\u0011='H\u0001";
      f[16] = "dZ<\u0004=\b5\u001ecA\u00016Y]=DqF$\u0007<Ff";
      f[17] = "ww@P3\u0017;eKk-trw\u0010\t'\u0011uxS\u0013LJ)`U\u00170\u000f+nPk";
      f[18] = "<o\u0000\"\u0007ep}\u000b\u0019\u0011\u0006<{\u001dfB`|o]'x:ib\u0012#\u001ez}\"S\u0019";
      f[19] = "]\u000b\u0013p\\D\u0011\u0019\u0018KN'X\u001cDw\u0018\u001b\u001e\u0019\u001c+#\u001e\u001cK\u001c F\u0019\u0013\b\u0006K\u0018_\u0018H\u0002zMU\u001b\u000f~";
      f[20] = "gK\u001cp!E6\u000fC5\u001d{%sBo\"Kj\u000e\u0018n \\";
      f[21] = "e\u0015v2w@4Q)wKFX\u0012wr;\u000e%Hvp,";
      f[22] = "&/\u001d+\u001a\u001dwkBn&\f\u001b(\u001ckVSfr\u001diA";
      f[23] = "j(^c{C;l\u0001&GlW/_#7\r*u^! ";
      f[24] = "Lorv'}\u001d+-3\u001bbqhs6k3\f2r4|";
      f[25] = "\t3*\u0015`$E!!.\\G\f$}\u0012${J!%N\u001f~Hs%EzyG0?.%?U%vLz~S3G";
      f[26] = ":IL?'nk\r\u0013z\u001bW\u0007L\\pb.i\u001bByp";
      f[27] = "s\u0007WR\u0018=?\u0015\\i8^v\u0007\u0007\u000b\f;q\bD\u0011g`-\u0010B\u0015\u001b%/\u001eGi";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, k1.class.getClassLoader());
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
            var12 = f(831898777722262L, 0L);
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
            var23 = f(831898777722262L, 0L);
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
            var23 = f(831898777722262L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 213 && var8 != 'v' && var8 != 197 && var8 != 'X') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 213) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 197) {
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
         throw new RuntimeException("a/k1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
