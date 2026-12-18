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

public class Z4 extends Z2<q_> {
   public static final Z4 q;
   private static final long a = odd.RK(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[29];
   private static final String[] g = new String[29];

   private Z4(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"t">(7967, 4748317588618451834L ^ var1),
            List.of(
               new rr(a<"t">(12291, 360519409889522793L ^ var1), new lR(b<"f">(-3510259324405027812L, var1), null, false), false),
               new rr(a<"t">(18968, 697982018829241980L ^ var1), new lR(b<"f">(-3508397915264124225L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"t">(24193, 4598631396353006310L ^ var1), null),
               new Bn(a<"t">(7699, 9157361393974581877L ^ var1), null),
               new Bn(a<"t">(9536, 5395930659540640032L ^ var1), null),
               new Bn(a<"t">(30953, 1397813065938173057L ^ var1), null),
               new Bn(a<"t">(23146, 1605575310066376200L ^ var1), null),
               new Bn(a<"t">(14617, 147476398459174266L ^ var1), null),
               new Bn(a<"t">(8540, 4234153478101935421L ^ var1), null),
               new Bn(a<"t">(29208, 4091843549235836531L ^ var1), null)
            )
         ),
         q_.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My u(q_ var1, int var2) {
      long var3 = a ^ 69241135074328L;

      try {
         switch (var2) {
            case 0:
               return b<"V">(var1, -558470264397324511L, var3);
            case 1:
               return var1.VD;
            default:
               throw b<"Q">(this, var2, -559168105604368747L, var3);
         }
      } catch (Pl var5) {
         throw b<"Á">(var5, -559921562463748723L, var3);
      }
   }

   public f3 s(q_ var1, int var2) {
      long var3 = a ^ 105174506196635L;

      try {
         switch (var2) {
            case 0:
               return b<"V">(var1, -4991735700102170445L, var3);
            case 1:
               return b<"V">(var1, -4991067241011664014L, var3);
            case 2:
               return b<"V">(var1, -4991838441770630834L, var3);
            case 3:
               return b<"V">(var1, -4990054504468264112L, var3);
            case 4:
               return b<"V">(var1, -4990196056531231258L, var3);
            case 5:
               return b<"V">(var1, -4990992292029161462L, var3);
            case 6:
               return b<"V">(var1, -4990330504748027277L, var3);
            case 7:
               return b<"V">(var1, -4990396005769461788L, var3);
            default:
               throw b<"Q">(this, var2, -4990869586681270219L, var3);
         }
      } catch (Pl var5) {
         throw b<"Á">(var5, -4991779420246999282L, var3);
      }
   }

   public q_ Z() {
      return new q_();
   }

   static {
      long var9 = a ^ 120224721648349L;
      long var11 = var9 ^ 69904046716311L;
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
      String var4 = "\b^n?\u0083è\u0003\u0093¸ËÆG\u0088©\u0006\u0004hûÕ¼T\u001b¹I\u0018\r¬!ìÉY\u0088Ú\n\u0006[Ñ(\u001fuw1~6ÿWã¢P\u0018%Ô\u0017TN\u007f~´\u000fëæ\u00ad-\u0005\u0019D]ºR\u001a\u008fkÎº\u0018\u009aaâÝÂfD²ÆÒY`¥;\u001b®7ù\u0088 \u0087\u00075ù \u001bÌ@<t\u008d0Ó¥!<\u0092{ó?}\u009cÏ,\u0093\u0012\u009c\u0018\u00ad\u0018\u0017\u008cædã¬\u0080\u0010\u0000éïR\f\u0006¼\u008f²\u0003öüÁ\u0018áÄ\u0010\u009f/\u0082F\u008b\u0013£#¹w¥ë\u008b\ræ9\u0018Ï\u0016\u008a2]Æ|\u000f\u001d`\u0017ÆµÓ·ÍÜ\u0084Û\u0084¿Qú\u00ad \"¯úÌúïSÏ_{7Xùq\u009f\u008c\bg,¨ðª§Sÿ\u0014f-û©^\u0001";
      int var6 = "\b^n?\u0083è\u0003\u0093¸ËÆG\u0088©\u0006\u0004hûÕ¼T\u001b¹I\u0018\r¬!ìÉY\u0088Ú\n\u0006[Ñ(\u001fuw1~6ÿWã¢P\u0018%Ô\u0017TN\u007f~´\u000fëæ\u00ad-\u0005\u0019D]ºR\u001a\u008fkÎº\u0018\u009aaâÝÂfD²ÆÒY`¥;\u001b®7ù\u0088 \u0087\u00075ù \u001bÌ@<t\u008d0Ó¥!<\u0092{ó?}\u009cÏ,\u0093\u0012\u009c\u0018\u00ad\u0018\u0017\u008cædã¬\u0080\u0010\u0000éïR\f\u0006¼\u008f²\u0003öüÁ\u0018áÄ\u0010\u009f/\u0082F\u008b\u0013£#¹w¥ë\u008b\ræ9\u0018Ï\u0016\u008a2]Æ|\u000f\u001d`\u0017ÆµÓ·ÍÜ\u0084Û\u0084¿Qú\u00ad \"¯úÌúïSÏ_{7Xùq\u009f\u008c\bg,¨ðª§Sÿ\u0014f-û©^\u0001"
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
                     q = new Z4(var11);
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

                  var4 = "ÒÄì^ò\" 8Ò&¸ÛÚåâ& Ü%p\u009b\u0081¬õ¾\u0015«4iIqy %\u0005'\bÑQGWSÊ 8\u0006·±0";
                  var6 = "ÒÄì^ò\" 8Ò&¸ÛÚåâ& Ü%p\u009b\u0081¬õ¾\u0015«4iIqy %\u0005'\bÑQGWSÊ 8\u0006·±0".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19240;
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
         throw new RuntimeException("a/Z4", var11);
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
         throw new RuntimeException("a/Z4" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 50;
         case 1 -> 43;
         case 2 -> 34;
         case 3 -> 58;
         case 4 -> 19;
         case 5 -> 13;
         case 6 -> 23;
         case 7 -> 29;
         case 8 -> 27;
         case 9 -> 22;
         case 10 -> 31;
         case 11 -> 12;
         case 12 -> 3;
         case 13 -> 62;
         case 14 -> 1;
         case 15 -> 35;
         case 16 -> 11;
         case 17 -> 2;
         case 18 -> 61;
         case 19 -> 60;
         case 20 -> 5;
         case 21 -> 7;
         case 22 -> 63;
         case 23 -> 15;
         case 24 -> 10;
         case 25 -> 24;
         case 26 -> 37;
         case 27 -> 38;
         case 28 -> 33;
         case 29 -> 45;
         case 30 -> 46;
         case 31 -> 49;
         case 32 -> 18;
         case 33 -> 36;
         case 34 -> 47;
         case 35 -> 9;
         case 36 -> 14;
         case 37 -> 26;
         case 38 -> 6;
         case 39 -> 40;
         case 40 -> 48;
         case 41 -> 8;
         case 42 -> 56;
         case 43 -> 42;
         case 44 -> 4;
         case 45 -> 59;
         case 46 -> 30;
         case 47 -> 17;
         case 48 -> 32;
         case 49 -> 16;
         case 50 -> 21;
         case 51 -> 55;
         case 52 -> 0;
         case 53 -> 52;
         case 54 -> 41;
         case 55 -> 53;
         case 56 -> 57;
         case 57 -> 44;
         case 58 -> 54;
         case 59 -> 20;
         case 60 -> 51;
         case 61 -> 28;
         case 62 -> 25;
         default -> 39;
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
      f[0] = "\u0007`c\u0018";
      f[1] = "\u000434G";
      f[2] = "\"%4(";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = "\u001bK\t/B)\u0010D\u0018`%+\u0015O\u0007\u0001\u00191>L=!\u0019+\u0015Y:6\u000f \u0001^\u0016!\u0002";
      f[5] = "4?b{";
      f[6] = "6\u001c@b";
      f[7] = "g2Rj";
      f[8] = "HGX\u001e";
      f[9] = "H\u0010\u0017X";
      f[10] = "@0.j";
      f[11] = "Kd\r)sp@k\u001cf\u0012~K`\u0018<";
      f[12] = ";t8]\u000bX}p2[5l\u00007<GS\u000bqbh_\u000e";
      f[13] = "\u0001jQ8_3\u0015~B]FO\u0001jQ8_3\u0015~B";
      f[14] = "O\u0000x:z3\t\u0004r<D tC| \"`\u0005\u0016(8\u007f";
      f[15] = "]\u0019m^S']Jd\bcudJ%X\u0007g\r\nm]\u0006\u001c]\u0003:S\u0018u\u001dK?Rc";
      f[16] = "I\u0011}\rfwIBt[V7pG4^o1J\u00034\u001f<LJ\u001c'\u000e)-IG&\bVrJ\u0000:\u001e:r\u0011\u001a>d";
      f[17] = " P$dO5 \u0003-2\u007fQ\u0019\u0000{o\u0015qx\u0003 n\u0013\u000e\"Tqw\u001c1wS'v\u007f";
      f[18] = "\u000e\u0017KHosH\u0013ANQY5TOR7 D\u0001\u001bJj";
      f[19] = "\u0001MFB@(GILD~\u0002E0\u0013I\u0000$\u0003AF\u001d\u0018y";
      f[20] = "\\\u0003t\u001d\u0005#\u001a\u0007~\u001b;1g@p\u0007]p\u0016\u0015$\u001f\u0000";
      f[21] = "\u000e+\u007ffc#\u000exv0SJ7}65je\r96t9\u0018";
      f[22] = "Vj,y\u0005X\u0010n&\u007f;]m)(c]\u000b\u001c||{\u0000";
      f[23] = "\u0015nl&:(\u0001z\u007fC5T\u0015nl&:(\u0001z\u007f";
      f[24] = "Eck2M\u0014\u0003ga4s/~ o(\u0015G\u000fu;0H";
      f[25] = "I$\u0012\u0019Pi\u000f \u0018\u001fnbrg\u0016\u0003\b:\u00032B\u001bU";
      f[26] = "\u001fZ\by<M\u001f\t\u0001/\f\u0017&\nWrf\tG\t\fs`v\u001d^]joIHY\u000bk\f";
      f[27] = "d5i\u0003.\u0000\"1c\u0005\u0010-_tf\tb\u00182,g\bu";
      f[28] = "'2\u0001^cF'a\b\bS\u0000\u001edH\rj\u0000$ HL9}$?[],\u001c'dZ[SB\"hHOl\u0016q*Z7";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Z4.class.getClassLoader());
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
            var12 = f(816297541436616L, 0L);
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
            var23 = f(816297541436616L, 0L);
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
            var23 = f(816297541436616L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'V' && var8 != 195 && var8 != 'f' && var8 != 209) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 193) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 195) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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
         throw new RuntimeException("a/Z4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
