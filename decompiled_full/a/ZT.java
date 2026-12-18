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

public class ZT extends Z2<q0> {
   public static final ZT N;
   private static final long a = odd.lK(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[36];
   private static final String[] g = new String[36];

   private ZT(short var1, char var2, int var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      super(
         new C7(
            a<"n">(28328, 7867585803457294427L ^ var4),
            List.of(
               new rr(
                  a<"n">(22557, 7222654567234225888L ^ var4),
                  new lR(b<"l">(6101993007540479113L, var4), a<"n">(30204, 7649533140560866060L ^ var4), true),
                  false
               ),
               new rr(a<"n">(27783, 7782476134119142005L ^ var4), new lR(b<"l">(6098618197591158117L, var4), null, false), false),
               new rr(a<"n">(29622, 4511565507710184770L ^ var4), new lR(b<"l">(6098618197591158117L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"n">(13336, 2629509731963087585L ^ var4), null),
               new Bn(a<"n">(26609, 8285916972813383950L ^ var4), null),
               new Bn(a<"n">(31118, 3354594889376491378L ^ var4), null),
               new Bn(a<"n">(27281, 2175339124666463337L ^ var4), null),
               new Bn(a<"n">(29467, 4292129261910224362L ^ var4), null),
               new Bn(a<"n">(24631, 3069374542531755713L ^ var4), null),
               new Bn(a<"n">(25041, 3644027116871614255L ^ var4), null),
               new Bn(a<"n">(8029, 4604894542132871592L ^ var4), null),
               new Bn(a<"n">(15316, 7922923082588955939L ^ var4), null)
            )
         ),
         q0.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 123074801331118L;
      return List.of(b<"l">(8627952647263419319L, var1));
   }

   public My Z(q0 var1, int var2) {
      long var3 = a ^ 17905567297614L;

      try {
         switch (var2) {
            case 0:
               return b<"ä">(var1, 7808426381866339737L, var3);
            case 1:
               return b<"ä">(var1, 7808081959755965200L, var3);
            case 2:
               return b<"ä">(var1, 7805001432736487234L, var3);
            default:
               throw b<"c">(this, var2, 7809229272657889420L, var3);
         }
      } catch (Pl var5) {
         throw b<"n">(var5, 7808944290288294345L, var3);
      }
   }

   public f3 n(q0 var1, int var2) {
      long var3 = a ^ 133058287191605L;

      try {
         switch (var2) {
            case 0:
               return b<"ä">(var1, 6496175033045523519L, var3);
            case 1:
               return b<"ä">(var1, 6495902458496576661L, var3);
            case 2:
               return b<"ä">(var1, 6497368915483620859L, var3);
            case 3:
               return b<"ä">(var1, 6496297008733552400L, var3);
            case 4:
               return b<"ä">(var1, 6495325852060093811L, var3);
            case 5:
               return b<"ä">(var1, 6495427650481615633L, var3);
            case 6:
               return b<"ä">(var1, 6495594633375482652L, var3);
            case 7:
               return b<"ä">(var1, 6495714927656348018L, var3);
            case 8:
               return b<"ä">(var1, 6495851766612599319L, var3);
            default:
               throw b<"c">(this, var2, 6495633498330791073L, var3);
         }
      } catch (Pl var5) {
         throw b<"n">(var5, 6495765410824712114L, var3);
      }
   }

   public q0 X() {
      return new q0();
   }

   static {
      long var9 = a ^ 57434765852149L;
      long var10001 = var9 ^ 21036385347923L;
      int var11 = (int)((var9 ^ 21036385347923L) >>> 48);
      int var12 = (int)((var9 ^ 21036385347923L) << 16 >>> 48);
      int var13 = (int)(var10001 << 32 >>> 32);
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
      String var4 = "\u008ci\u008bB\u0085Ù:Á=\u0086\bâzßOYÝø\u009b\u001cÝÁÏÊ \u009fMùÝ6[ºS5\u000bº\u000fXÍq\f£\u0015\u0013Ùâö\u0003l%ö¡;UÍÐW ´keµâÎõ{ÌIV$Ò\u0097vZ\u0017¾%Öó<uÄº/t\u008f\u0097ëäÍ\u0010ç\u009aâÞSC\u0002b¦¨°_\u0085àí  !¹%\u0000æµèX\u0099\u009bW§~W¶Ò(£\u0097\u008d+\u009cq5¹É\u0015\"\u009a¬U\u0099 z\u0013%ý{öã\t~DoB\u0092\u0098ê¨üÐ\u0091\u008e¹\f\u008a\u0082Ú\u0085éþ³\u0001<\u0084\u0010<^3èT\u0083+\u009e+\u0081\u001a¸Rmµ]\u0018BÊ\u0089èÞÇ\u0081\u0012\u0003\u0010õÂµWNê£t\u0086À×L\u0017ó !hÚ°Y!«¨ÛZ\u001bã¤D$Æ?\u00adúI_}%T\u009dAhÉqÔ|à\u0010ª\u001fÜ\u009aù\u009eQu\u009f¯\u009cä\u0091²9\u0085 ^E¬Zé(½âÑýÑÔØlè\u0014ôÆ\nÅ·\u009f¯ôÀø¼\u0083ó/}Ê\u0010'\u008b#¯ù\u001c@þw}\u0088è³\u0010Þ\u0086";
      int var6 = "\u008ci\u008bB\u0085Ù:Á=\u0086\bâzßOYÝø\u009b\u001cÝÁÏÊ \u009fMùÝ6[ºS5\u000bº\u000fXÍq\f£\u0015\u0013Ùâö\u0003l%ö¡;UÍÐW ´keµâÎõ{ÌIV$Ò\u0097vZ\u0017¾%Öó<uÄº/t\u008f\u0097ëäÍ\u0010ç\u009aâÞSC\u0002b¦¨°_\u0085àí  !¹%\u0000æµèX\u0099\u009bW§~W¶Ò(£\u0097\u008d+\u009cq5¹É\u0015\"\u009a¬U\u0099 z\u0013%ý{öã\t~DoB\u0092\u0098ê¨üÐ\u0091\u008e¹\f\u008a\u0082Ú\u0085éþ³\u0001<\u0084\u0010<^3èT\u0083+\u009e+\u0081\u001a¸Rmµ]\u0018BÊ\u0089èÞÇ\u0081\u0012\u0003\u0010õÂµWNê£t\u0086À×L\u0017ó !hÚ°Y!«¨ÛZ\u001bã¤D$Æ?\u00adúI_}%T\u009dAhÉqÔ|à\u0010ª\u001fÜ\u009aù\u009eQu\u009f¯\u009cä\u0091²9\u0085 ^E¬Zé(½âÑýÑÔØlè\u0014ôÆ\nÅ·\u009f¯ôÀø¼\u0083ó/}Ê\u0010'\u008b#¯ù\u001c@þw}\u0088è³\u0010Þ\u0086"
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
                     N = new ZT((short)var11, (char)var12, var13);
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

                  var4 = "ºûÛ½öûÉ\u0006å@qïEO«Ç´\u008b!¦úá°\u008eÃ¼ãÂâ_´T\u0010\u008b¦¨s}W§vªÏÕ\u0007yO3Z";
                  var6 = "ºûÛ½öûÉ\u0006å@qïEO«Ç´\u008b!¦úá°\u008eÃ¼ãÂâ_´T\u0010\u008b¦¨s}W§vªÏÕ\u0007yO3Z".length();
                  var3 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19026;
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
         throw new RuntimeException("a/ZT", var11);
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
         throw new RuntimeException("a/ZT" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 1 -> 49;
         case 2 -> 30;
         case 3 -> 21;
         case 4 -> 23;
         case 5 -> 2;
         case 6 -> 47;
         case 7 -> 9;
         case 8 -> 29;
         case 9 -> 35;
         case 10 -> 34;
         case 11 -> 37;
         case 12 -> 39;
         case 13 -> 41;
         case 14 -> 20;
         case 15 -> 8;
         case 16 -> 13;
         case 17 -> 40;
         case 18 -> 57;
         case 19 -> 43;
         case 20 -> 14;
         case 21 -> 62;
         case 22 -> 15;
         case 23 -> 18;
         case 24 -> 0;
         case 25 -> 44;
         case 26 -> 6;
         case 27 -> 17;
         case 28 -> 63;
         case 29 -> 25;
         case 30 -> 11;
         case 31 -> 50;
         case 32 -> 60;
         case 33 -> 55;
         case 34 -> 56;
         case 35 -> 46;
         case 36 -> 19;
         case 37 -> 61;
         case 38 -> 3;
         case 39 -> 10;
         case 40 -> 4;
         case 41 -> 51;
         case 42 -> 58;
         case 43 -> 53;
         case 44 -> 31;
         case 45 -> 1;
         case 46 -> 26;
         case 47 -> 36;
         case 48 -> 24;
         case 49 -> 5;
         case 50 -> 16;
         case 51 -> 32;
         case 52 -> 38;
         case 53 -> 28;
         case 54 -> 22;
         case 55 -> 33;
         case 56 -> 59;
         case 57 -> 52;
         case 58 -> 27;
         case 59 -> 42;
         case 60 -> 48;
         case 61 -> 7;
         case 62 -> 12;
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
      f[0] = "d;8h";
      f[1] = ":\u001e\u007f>";
      f[2] = "s\u001a\u000fQ";
      f[3] = "I]\u000b(";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "_~\u0018\u0012CDTq\t]$FQz\u0016<\u0018\\zy,\u001c\u0018FQl+\u000b\u000eMEk\u0007\u001c\u0003";
      f[6] = "\u0013F:&";
      f[7] = "?uhS";
      f[8] = "1EL#";
      f[9] = "M^<_";
      f[10] = "b%\u0005y";
      f[11] = "G>R\u001a";
      f[12] = "G{j[";
      f[13] = "TiR9";
      f[14] = "\u000e&J+0I\u0005)[dQG\u000e\"_>";
      f[15] = "Yz\u0019\fq\u001e['@G\n}\u001b\u001cGJhC\u0004y\u001a\u00065]";
      f[16] = "9wn.\u0010\"6 ,Wq\u0018js8(M(l!m=";
      f[17] = "`\u007f=\\I<o(\u007f%\u000f\u00063{kZ\u001465)>O";
      f[18] = "wt{z@br#&c?vI +:Ep$%|g\\";
      f[19] = "}6PZ\n\u000f/2\u0015_f.@o\b\b\b\u0001\"=\fM\r";
      f[20] = "\u007foC2d%7hT~\u0016Z\u000b\u0003\u0002sys.r_$}f";
      f[21] = "kvU\u0015GOi+\f^<,.\u0010\r\u0010Q\n0 \u000bB\u0004\u001f";
      f[22] = "'j\u000b\u001d6\u0015o4\u0012OY\u007f\u001d6\bGcT'4U\u001e(/";
      f[23] = "\u0016w\u0010l\f[^)\t>c\u0007,+\u00136Y\u001a\u0016)No\u0012a\u0017#O&\r\u001fT,\u0016:c^B#\bi\u001bY\u0017bMW";
      f[24] = "z$VC\n\u001aus\u0014:u ) \u0000EW\u0010/rUP";
      f[25] = "|g\u0001\r|b49\u0018_\u00139F9U\fb68zZU~X}g\u0007Uq(<=\u0001\\\u0013";
      f[26] = "T^j4a([\t(M\u001em>\\n !p\u000eZ<u4";
      f[27] = "8sR*\u0001>p-Kxnm\u0002*^h\u0007zgwOz\u0004\u0004>\u007fNx\u0010acn\\{n";
      f[28] = "w,9g\t,x{{\u001eN\u0016$(oaT&\"z:t";
      f[29] = "*j5\u001aG %=wc\u0017\u001aync\u001c\u001a*\u007f<6\t";
      f[30] = "rxJ\u0012\u0019\t}/\bkw3!|\u001c\u0014D\u0003'.I\u0001";
      f[31] = "/|(\u0012V\u000eg\"1@9k\u0015\"|\u0013HZkasJT4.|.J[Do&(C9";
      f[32] = ";\"FIjd4u\u000404^h&\u0010O7nntEZ";
      f[33] = "\u001dZW\\*bU\u0004N\u000eE\n'\u0006T\u0006\u007f#\u001d\u0004\t_4X\u001c\u000e\b\u0016+&_\u0001Q\nEeH\u0003\n\u001f b\u0019\u0000\\g";
      f[34] = "E\u001a\u001d\u0018^\u001d@M@\u0001!:{NMX[\u000f\u0016K\u001a\u0005B";
      f[35] = "[\u001f\u001f?W6TH]F/\f\u000eXF!\fiS\u0014\u001b?";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, ZT.class.getClassLoader());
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
            var12 = f(1030174191725663L, 0L);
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
            var23 = f(1030174191725663L, 0L);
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
            var23 = f(1030174191725663L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 228 && var8 != 240 && var8 != 'l' && var8 != 'L') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'c') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 240) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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
         throw new RuntimeException("a/ZT" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
