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

public class kk extends Z2<qf> {
   public static final kk U;
   private static final long a = odd.RW(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[29];
   private static final String[] g = new String[29];

   private kk(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"p">(9869, 8962869420786660689L ^ var1),
            List.of(
               new rr(a<"p">(11610, 3316401927180729989L ^ var1), new lR(b<"µ">(-3657303284517083218L, var1), null, false), false),
               new rr(a<"p">(28802, 1692547454278984543L ^ var1), new lR(b<"µ">(-3657303284517083218L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"p">(30106, 1479920444742821443L ^ var1), null),
               new Bn(a<"p">(19081, 6023111641832708440L ^ var1), null),
               new Bn(a<"p">(12772, 4542445677105095231L ^ var1), null),
               new Bn(a<"p">(3449, 2854002123252506273L ^ var1), null),
               new Bn(a<"p">(23276, 8915520534501542198L ^ var1), null),
               new Bn(a<"p">(30648, 7547582204197528680L ^ var1), null),
               new Bn(a<"p">(24560, 2462233563029425198L ^ var1), null),
               new Bn(a<"p">(18926, 4066318542551865916L ^ var1), null)
            )
         ),
         qf.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My w(qf var1, int var2) {
      long var3 = a ^ 86349801443109L;

      try {
         switch (var2) {
            case 0:
               return b<"u">(var1, -2336463351396157705L, var3);
            case 1:
               return b<"u">(var1, -2337364662939840099L, var3);
            default:
               throw b<"Á">(this, var2, -2336347617031748016L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ú">(var5, -2336018422413220232L, var3);
      }
   }

   public f3 k(qf var1, int var2) {
      long var3 = a ^ 99614228196728L;

      try {
         switch (var2) {
            case 0:
               return b<"u">(var1, -4771143752013713512L, var3);
            case 1:
               return b<"u">(var1, -4770345926660957720L, var3);
            case 2:
               return b<"u">(var1, -4771266082620913357L, var3);
            case 3:
               return b<"u">(var1, -4769348286905332036L, var3);
            case 4:
               return b<"u">(var1, -4769490780230760128L, var3);
            case 5:
               return b<"u">(var1, -4770379998730803647L, var3);
            case 6:
               return b<"u">(var1, -4769771428938286290L, var3);
            case 7:
               return b<"u">(var1, -4769569000081226606L, var3);
            default:
               throw b<"Á">(this, var2, -4770260068023285681L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ú">(var5, -4771036526008548315L, var3);
      }
   }

   public qf g() {
      return new qf();
   }

   static {
      long var9 = a ^ 128643208383475L;
      long var11 = var9 ^ 94700521834190L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[11];
      int var5 = 0;
      String var4 = ";_<:\u0003pð\u000fÏn;£ö\u0010ÂÀ\u001a.\u0088z<*Æ ¢+ÀáØ\u0080|¦\u0010\u008d¹¸©¾\u001dÅÒ]®'ëØ\u0091õ\u009d\u0018üiIM¶ 6\u0010Ì\u0080cðZ\u009fdÈn\u0018}\u009f\u0005÷Îz D¯®\u0005D$>ø\u00972:\r\u0087\u009bèCÐ,RBZ\u0001\u009d-g\u008eÊ$\u001b\u0010#M\u0010¨\u0084\u0014D²×$Ãïºü .8\u001aS WÜ¿\u000eeø\u000e«öw\u009dDÌOM|\u0083+\u0084\u0016\u001c=§á\u009fA9=¶î·¤\u0018\u0006X6\u00adóÆº\u008b®öc¹S5{\u0096gÁË\u0016U!«\u001e\u0010\u007f+Ã_U\u000e.¢\u001a\u009cß^-\u001e\u0082þ\u0018'\u0098\u000b@\u0013 &/ñ4Í\n¨\u0014\u009b$÷¤\f\u0012,RÕÓ";
      int var6 = ";_<:\u0003pð\u000fÏn;£ö\u0010ÂÀ\u001a.\u0088z<*Æ ¢+ÀáØ\u0080|¦\u0010\u008d¹¸©¾\u001dÅÒ]®'ëØ\u0091õ\u009d\u0018üiIM¶ 6\u0010Ì\u0080cðZ\u009fdÈn\u0018}\u009f\u0005÷Îz D¯®\u0005D$>ø\u00972:\r\u0087\u009bèCÐ,RBZ\u0001\u009d-g\u008eÊ$\u001b\u0010#M\u0010¨\u0084\u0014D²×$Ãïºü .8\u001aS WÜ¿\u000eeø\u000e«öw\u009dDÌOM|\u0083+\u0084\u0016\u001c=§á\u009fA9=¶î·¤\u0018\u0006X6\u00adóÆº\u008b®öc¹S5{\u0096gÁË\u0016U!«\u001e\u0010\u007f+Ã_U\u000e.¢\u001a\u009cß^-\u001e\u0082þ\u0018'\u0098\u000b@\u0013 &/ñ4Í\n¨\u0014\u009b$÷¤\f\u0012,RÕÓ"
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
                     U = new kk(var11);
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

                  var4 = "ê¶4u\u001d5q\u000eâ,@è£\u0080J\u00adTs%\u009c«\u0089ný®wÛ'ê4\u0014¯\u0010Ò\u0015\u0014\u009alr\u0081§ØB.\u0019×¿Ö\u00ad";
                  var6 = "ê¶4u\u001d5q\u000eâ,@è£\u0080J\u00adTs%\u009c«\u0089ný®wÛ'ê4\u0014¯\u0010Ò\u0015\u0014\u009alr\u0081§ØB.\u0019×¿Ö\u00ad".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24293;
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
         throw new RuntimeException("a/kk", var11);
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
         throw new RuntimeException("a/kk" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 47;
         case 1 -> 25;
         case 2 -> 28;
         case 3 -> 16;
         case 4 -> 7;
         case 5 -> 63;
         case 6 -> 9;
         case 7 -> 60;
         case 8 -> 39;
         case 9 -> 26;
         case 10 -> 38;
         case 11 -> 1;
         case 12 -> 30;
         case 13 -> 43;
         case 14 -> 35;
         case 15 -> 53;
         case 16 -> 54;
         case 17 -> 44;
         case 18 -> 31;
         case 19 -> 14;
         case 20 -> 50;
         case 21 -> 0;
         case 22 -> 56;
         case 23 -> 12;
         case 24 -> 4;
         case 25 -> 18;
         case 26 -> 32;
         case 27 -> 3;
         case 28 -> 62;
         case 29 -> 55;
         case 30 -> 48;
         case 31 -> 58;
         case 32 -> 34;
         case 33 -> 13;
         case 34 -> 20;
         case 35 -> 36;
         case 36 -> 22;
         case 37 -> 51;
         case 38 -> 40;
         case 39 -> 27;
         case 40 -> 17;
         case 41 -> 52;
         case 42 -> 41;
         case 43 -> 45;
         case 44 -> 46;
         case 45 -> 15;
         case 46 -> 33;
         case 47 -> 24;
         case 48 -> 11;
         case 49 -> 23;
         case 50 -> 29;
         case 51 -> 6;
         case 52 -> 5;
         case 53 -> 10;
         case 54 -> 42;
         case 55 -> 57;
         case 56 -> 21;
         case 57 -> 61;
         case 58 -> 19;
         case 59 -> 59;
         case 60 -> 49;
         case 61 -> 2;
         case 62 -> 8;
         default -> 37;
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
      f[0] = "P2\u0001\u007f";
      f[1] = "&\u007f$\"";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "I>\u0003c";
      f[4] = "_\b\u000eC";
      f[5] = "iJ[+";
      f[6] = ".dn'";
      f[7] = "8+\u00033";
      f[8] = "\tb`V\u001fe\u0002mq\u0019xg\u0007fnxD},eTXDg\u0007pSORl\u0013w\u007fX_";
      f[9] = "%pS}";
      f[10] = "`jG\u0005";
      f[11] = "\tR\u0012\u001a:.\u0002]\u0003U[ \tV\u0007\u000f";
      f[12] = "(\u0003f^I=l\u001c%U6\u0018\u0013N2\u000eF\"*J4^P";
      f[13] = "\u0000Kf)\u000fUDT%\"pW;\u00062y\u0000J\u0002\u00024)\u0016";
      f[14] = ".H\u0011|\"l(I\u0000)@w\u0010\u0015\u001f(ylr\u0013\u001e9,";
      f[15] = "\u0006[qg\u0003EJ\u00056XW:\u0007\u000b/7BE@_$&>\u0007P\u0000!$A@\u0004\u000b0X";
      f[16] = "\b\u0019:109\tT2)A\u001b^&}f9a[\u0016%70>";
      f[17] = "z@Uu\f!>_\u0016~s\u001aA\r\u0001%\u0003>x\t\u0007u\u0015";
      f[18] = "C\t\u001d\f:T\u000fWZ3X+F\\Z]cQB\rFL\u0007\u0015B\\\u0013\r7L@\u000e\u00123";
      f[19] = "\u0001Bk/sBM\u001c,\u0010!=\u0004G,w?[\u0005\n$oN";
      f[20] = "f\f%C\u0006$\"\u0013fHy\u001f\"}!CE/9D%E\u00159";
      f[21] = "\u0013fa\u0019 \u000bWy\"\u0012_\b(+5I/\u0014\u0011/3\u00199";
      f[22] = "1\u000f\n{\u0012H}QMDP74\nM#^Q5GE;/\u000ebM[ U\n3QJD\u0014\u000e6SWx@]5M5";
      f[23] = "r|\u0015@^J6cVK!^I1A\u0010QUp5G@G";
      f[24] = "H%e\fP\b\f:&\u0007/\"sh1\\_\u0017Jl7\fI";
      f[25] = "ydX;_q={\u001b0 kB)\fkPn{-\n;F";
      f[26] = "5_#Fv*y\u0001dy*U0\nd\u0017//4[x\u0006Kk4\n-G{26X,y";
      f[27] = "T^eaJH\u0018\u0000\"^\u00147Q[\"9\u0006QP\u0016*!w\u000e\u0007\u001c4:\r\nV\u0000%^M\nU\u001f<\"JW\u0003\u0016Z";
      f[28] = "I<]llz\r#\u001eg\u0013FrrUx-kB*\u0004qr";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kk.class.getClassLoader());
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
            var12 = f(799808235327308L, 0L);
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
            var23 = f(799808235327308L, 0L);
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
            var23 = f(799808235327308L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'u' && var8 != 'g' && var8 != 181 && var8 != 196) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 218) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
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
         throw new RuntimeException("a/kk" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
