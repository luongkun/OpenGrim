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

public class kJ extends Z2<qI> {
   public static final kJ V;
   private static final long a = odd.SU(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[34];
   private static final String[] g = new String[34];

   private kJ(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"t">(20379, 621068384269291446L ^ var1),
            List.of(
               new rr(a<"t">(6084, 5350354273669879778L ^ var1), new lR(b<"Ò">(1811983857599272483L, var1), null, false), false),
               new rr(a<"t">(18398, 6727039271065372661L ^ var1), new lR(b<"Ò">(1812284696404598942L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"t">(13063, 2256523155475706665L ^ var1), new lR(b<"Ò">(1812284696404598942L, var1), null, false)),
               new Bn(a<"t">(12576, 5018208282971713796L ^ var1), null),
               new Bn(a<"t">(25267, 6004390846956266132L ^ var1), null),
               new Bn(a<"t">(29942, 109637647967843550L ^ var1), null),
               new Bn(a<"t">(24154, 5460919161240313461L ^ var1), null),
               new Bn(a<"t">(1666, 7408931281345709736L ^ var1), null),
               new Bn(a<"t">(4606, 8348327670911209938L ^ var1), null),
               new Bn(a<"t">(26822, 5717657692858595L ^ var1), null),
               new Bn(a<"t">(26416, 6425304363951974169L ^ var1), null)
            )
         ),
         qI.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My D(qI var1, int var2) {
      long var3 = a ^ 25468106315585L;

      try {
         switch (var2) {
            case 0:
               return b<"q">(var1, -3413337984555260668L, var3);
            case 1:
               return b<"q">(var1, -3410163721210937386L, var3);
            default:
               throw b<"º">(this, var2, -3409841022080212020L, var3);
         }
      } catch (Pl var5) {
         throw b<"ç">(var5, -3410641894933581507L, var3);
      }
   }

   public f3 n(qI var1, int var2) {
      long var3 = a ^ 136037615879546L;

      try {
         switch (var2) {
            case 0:
               return b<"q">(var1, -9037566144793925015L, var3);
            case 1:
               return b<"q">(var1, -9036814936669816910L, var3);
            case 2:
               return b<"q">(var1, -9035800136365047620L, var3);
            case 3:
               return b<"q">(var1, -9036912854806487398L, var3);
            case 4:
               return b<"q">(var1, -9037215199218230682L, var3);
            case 5:
               return b<"q">(var1, -9037493060700625438L, var3);
            case 6:
               return b<"q">(var1, -9037167626193646570L, var3);
            case 7:
               return b<"q">(var1, -9036711095900765762L, var3);
            case 8:
               return b<"q">(var1, -9036610747995867634L, var3);
            default:
               throw b<"º">(this, var2, -9037333678043239093L, var3);
         }
      } catch (Pl var5) {
         throw b<"ç">(var5, -9038271641569697018L, var3);
      }
   }

   public qI a() {
      return new qI();
   }

   static {
      long var9 = a ^ 83706475635428L;
      long var11 = var9 ^ 137626966621125L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[12];
      int var5 = 0;
      String var4 = "P;ÖÚ%ôÂj¼ÆÖë\u0081H\bÈv,çcé\n\u0018#\\\u0080\u008e:úÜC¿\u0010\u001a\u0083â×\u0002½\u001a&Ûù¡\u008dB¿\u0010Í\u0010OG¥É\u000fÏS\u008ee\u0083¡'æ\u008e|` \rió¨ð\u0016ñ¤ÖÜM\u0005«Ój\u00adúd(U+kÞ\"<&\u0001\u0085i+(q\u0018t\u008bôÑt»²\u0098\u0090\tH\u0001´\u0019ô Öææ8ÛI¸o\u0010\u001by7k8§\u0098ê2^\u009d\u007f¼Ò\u0010Ï \u0093×á6\u001dS?\u0093\u0019þºqVíC\u008b\u0002Æ;$J^Á&ä\u0092\u0084µÊèõà\u0010¹\\¡/Ë6:ÃS¼b7[µRS\u0010©êC\u008b ñ#\u001bEmMæ\u0098ü8Í\u0018¦\u0000\fæo\u0086\u00ad3í×ë{\u0003tÏ¤ ¶#`\u007fd¡\u0004";
      int var6 = "P;ÖÚ%ôÂj¼ÆÖë\u0081H\bÈv,çcé\n\u0018#\\\u0080\u008e:úÜC¿\u0010\u001a\u0083â×\u0002½\u001a&Ûù¡\u008dB¿\u0010Í\u0010OG¥É\u000fÏS\u008ee\u0083¡'æ\u008e|` \rió¨ð\u0016ñ¤ÖÜM\u0005«Ój\u00adúd(U+kÞ\"<&\u0001\u0085i+(q\u0018t\u008bôÑt»²\u0098\u0090\tH\u0001´\u0019ô Öææ8ÛI¸o\u0010\u001by7k8§\u0098ê2^\u009d\u007f¼Ò\u0010Ï \u0093×á6\u001dS?\u0093\u0019þºqVíC\u008b\u0002Æ;$J^Á&ä\u0092\u0084µÊèõà\u0010¹\\¡/Ë6:ÃS¼b7[µRS\u0010©êC\u008b ñ#\u001bEmMæ\u0098ü8Í\u0018¦\u0000\fæo\u0086\u00ad3í×ë{\u0003tÏ¤ ¶#`\u007fd¡\u0004"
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
                     V = new kJ(var11);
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

                  var4 = "\u0081{àaZr#ûO\u008fÎD\u0098â\u009b\u0012í¾\u001cëÌ\u008b\u0010f÷x10*ÛL½\u0018(ó\u0003²ûÖä¦«6rÞ^ÇÌgø\u001b\u0080 ²A¶¦";
                  var6 = "\u0081{àaZr#ûO\u008fÎD\u0098â\u009b\u0012í¾\u001cëÌ\u008b\u0010f÷x10*ÛL½\u0018(ó\u0003²ûÖä¦«6rÞ^ÇÌgø\u001b\u0080 ²A¶¦".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6413;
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
         throw new RuntimeException("a/kJ", var11);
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
         throw new RuntimeException("a/kJ" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 32;
         case 1 -> 24;
         case 2 -> 49;
         case 3 -> 30;
         case 4 -> 19;
         case 5 -> 9;
         case 6 -> 57;
         case 7 -> 63;
         case 8 -> 36;
         case 9 -> 18;
         case 10 -> 8;
         case 11 -> 37;
         case 12 -> 45;
         case 13 -> 55;
         case 14 -> 43;
         case 15 -> 10;
         case 16 -> 3;
         case 17 -> 34;
         case 18 -> 39;
         case 19 -> 7;
         case 20 -> 26;
         case 21 -> 0;
         case 22 -> 15;
         case 23 -> 5;
         case 24 -> 48;
         case 25 -> 12;
         case 26 -> 31;
         case 27 -> 25;
         case 28 -> 38;
         case 29 -> 21;
         case 30 -> 59;
         case 31 -> 51;
         case 32 -> 44;
         case 33 -> 41;
         case 34 -> 52;
         case 35 -> 56;
         case 36 -> 54;
         case 37 -> 35;
         case 38 -> 28;
         case 39 -> 61;
         case 40 -> 1;
         case 41 -> 60;
         case 42 -> 2;
         case 43 -> 29;
         case 44 -> 14;
         case 45 -> 33;
         case 46 -> 20;
         case 47 -> 16;
         case 48 -> 62;
         case 49 -> 17;
         case 50 -> 58;
         case 51 -> 50;
         case 52 -> 42;
         case 53 -> 11;
         case 54 -> 47;
         case 55 -> 23;
         case 56 -> 22;
         case 57 -> 6;
         case 58 -> 53;
         case 59 -> 27;
         case 60 -> 46;
         case 61 -> 13;
         case 62 -> 4;
         default -> 40;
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

   private static void b() {
      f[0] = "^\u0007Z4";
      f[1] = "si\u0017e";
      f[2] = "BgQq";
      f[3] = "A>C\u001b";
      f[4] = "\u000f\t\t_";
      f[5] = "~+|/";
      f[6] = "N_\u001f`";
      f[7] = int.class;
      g[7] = "java/lang/Integer";
      f[8] = "i,\u0000 C]b#\u0011o$_g(\u000e\u000e\u0018EL+4.\u0018_g>39\u000eTs9\u001f.\u0003";
      f[9] = "JZ\u0003:";
      f[10] = "\u001f\u0003D(";
      f[11] = "C-p\r";
      f[12] = "\"jdR";
      f[13] = "\tq\u0014\u0004";
      f[14] = "E<\u001f?WiN3\u000ep6gE8\n*";
      f[15] = "\u0014\u007ftz|W\u0015|h\u001dtnU%xxqV\u000b8cm\u001dW\t\"\u007fq%\t\u00149j\u001d";
      f[16] = "6\u000bsf\u0014\u001fm\u0002vi(&\fZ\u007f;T\u0007b\u000b/6X";
      f[17] = "\u001cQ\bF\u0015\u0004GF\u00197\rh\u001cQ\bF\u0015\u0004GF\u0019";
      f[18] = "OL:L]p\u0014E?Canu\u001d6\u0011\u001dh\u001bLf\u001c\u0011";
      f[19] = "%OQ$E\u001a$LMC{#`N\u00058\u001dMf@\u0004'$\u001e/\u0019\u0003|TI-\u001c[C";
      f[20] = "M\u0007\r\u001fXlL\u0004\u0011xPU\u000b\tY\u0012YnD^X\t9";
      f[21] = "7\u001f\"WKJl\u0016'Xwm\rN.\n\u000bRc\u001f~\u0007\u0007";
      f[22] = "\u0011in'xS\u0012'; I2V\u0019d/x\u0007Hv2(&\u000b";
      f[23] = "]r\u0007\u001b\u0000\b\u0006{\u0002\u0014</\u0018\u0018\u0001J\u0001\u0013\u0018vP\u001a\f\u001f";
      f[24] = "m\u0015\u001fe#V6\u001c\u001aj\u001fIWD\u00138cN9\u0015C5o";
      f[25] = "\u0001v*`\u0005W\u00028\u007fg46k\u0006,lM_\u0003cp=\n\u0004";
      f[26] = "(\nx2*\f)\tdU*5m\u000b,.r[k\u0005-1K\b\"\\*j;_ YrU";
      f[27] = "\u0010xR\u00132\u001d\u0011{Nt\u001f$Vv\u0006\u001e3\u001f\u0019!\u0007\u0005S\u0019V}GM=\u001fX|XtlC\u000bw\\\t+M\u0013:<";
      f[28] = "t\u00184\u000bNR/\u00111\u0004rZNI8V\u000eJ \u0018h[\u0002";
      f[29] = "`\u0000\u000bE\u00112a\u0003\u0017\"\u0016\u000b&\u000e_H\u00100iY^Sp6&\u0005\u001e\u001b\u001e0(\u0004\u0001\"Oj#\u0001ZL\u00172$\u0002e";
      f[30] = "C*\n8;z\u0018=\u001bI5\u0016C*\n8;z\u0018=\u001b";
      f[31] = "H?f\u00046\u0006\u00136c\u000b\n0rnjYv\u001e\u001c?:Tz";
      f[32] = "YB4]g\u0012\u0002K1R[\u0014c\u00138\u0000'\n\rBh\r+";
      f[33] = "\"ECzkNyLFuWn\u0018\u001eEy8RyO\u0002uj";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kJ.class.getClassLoader());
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
            var12 = f(1036185033952034L, 0L);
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
            var23 = f(1036185033952034L, 0L);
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
            var23 = f(1036185033952034L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'q' && var8 != 254 && var8 != 210 && var8 != 'f') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 231) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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
         throw new RuntimeException("a/kJ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
