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

public class kg extends Z2<qV> {
   public static final kg O;
   private static final long a = odd.FV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[29];
   private static final String[] g = new String[29];

   private kg(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"b">(13916, 5523083148470227811L ^ var1),
            List.of(
               new rr(a<"b">(424, 7903250972540576917L ^ var1), new lR(b<"Û">(3396796981993507204L, var1), null, false), false),
               new rr(a<"b">(18990, 8209525873262522128L ^ var1), new lR(b<"Û">(3396796981993507204L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"b">(18471, 5864685610550586644L ^ var1), null),
               new Bn(a<"b">(14396, 330730026069335301L ^ var1), null),
               new Bn(a<"b">(31301, 4513199559983718271L ^ var1), null),
               new Bn(a<"b">(28630, 8652633927771769575L ^ var1), null),
               new Bn(a<"b">(14501, 7099371922608332181L ^ var1), null),
               new Bn(a<"b">(8834, 6547753191197870014L ^ var1), null),
               new Bn(a<"b">(12739, 7413984266114897144L ^ var1), null),
               new Bn(a<"b">(22487, 8203073164243727087L ^ var1), null)
            )
         ),
         qV.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My D(qV var1, int var2) {
      long var3 = a ^ 408676609168L;

      try {
         switch (var2) {
            case 0:
               return b<"S">(var1, -3798802156813538791L, var3);
            case 1:
               return b<"S">(var1, -3799471657566240955L, var3);
            default:
               throw b<"æ">(this, var2, -3801021056716081201L, var3);
         }
      } catch (Pl var5) {
         throw b<"M">(var5, -3798938651381182715L, var3);
      }
   }

   public f3 i(qV var1, int var2) {
      long var3 = a ^ 77386372784472L;

      try {
         switch (var2) {
            case 0:
               return b<"S">(var1, 5082476789007787037L, var3);
            case 1:
               return b<"S">(var1, 5083842428011303758L, var3);
            case 2:
               return b<"S">(var1, 5082351869191235249L, var3);
            case 3:
               return b<"S">(var1, 5084182973023639581L, var3);
            case 4:
               return b<"S">(var1, 5084113898104736625L, var3);
            case 5:
               return b<"S">(var1, 5084256767622793988L, var3);
            case 6:
               return b<"S">(var1, 5084529169756564624L, var3);
            case 7:
               return b<"S">(var1, 5084058154262177570L, var3);
            default:
               throw b<"æ">(this, var2, 5083788546883036978L, var3);
         }
      } catch (Pl var5) {
         throw b<"M">(var5, 5084338933025260237L, var3);
      }
   }

   public qV h() {
      return new qV();
   }

   static {
      long var9 = a ^ 69029133056363L;
      long var11 = var9 ^ 7041487361611L;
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
      String var4 = "ù?\u001cä7Öºe?-\u007fY\u0019\u0090ò\u0000¥Êª¨ÁÂ\u001dAx\u0092ÝÞ\u0085\u0090Ãy\u0010gP°\u0093¥Á3Íu\u008dïÚoÝ±i\u0018uóC(þ¦\u009d&xôÓ¤í|\u0007ÀæÃ\u0019·Ý\u0093Î: ¨väÕú&/H\u0091ä\u0083Òß]ð&%;\u0004º\u0000¥Úîö¡_\u0018î\u0007\u0099ñ\u0010¡êù7¼Ï+\u009b\u0093f À\n£l\u0010 ]Í¢CLÀÚAe%X¡Åít8Ù{ìxqSóÈ1\u0089!cû-ep\u0010d#>zHßz<yA|Á{Øk\u0094 ^ö-\u001fH¨zÇ\\É\u00139ê¤\u008dï\u0084Áq\u0093-ÐB\u0014M\u0014i\u0088ð¶9Ø \"Ò\u008dbÛ\u0082\u0081ôþÄ\u001b¤@ßZñá©\u0086©~Ë\u0085NÑÅi[Þ\u0018&é";
      int var6 = "ù?\u001cä7Öºe?-\u007fY\u0019\u0090ò\u0000¥Êª¨ÁÂ\u001dAx\u0092ÝÞ\u0085\u0090Ãy\u0010gP°\u0093¥Á3Íu\u008dïÚoÝ±i\u0018uóC(þ¦\u009d&xôÓ¤í|\u0007ÀæÃ\u0019·Ý\u0093Î: ¨väÕú&/H\u0091ä\u0083Òß]ð&%;\u0004º\u0000¥Úîö¡_\u0018î\u0007\u0099ñ\u0010¡êù7¼Ï+\u009b\u0093f À\n£l\u0010 ]Í¢CLÀÚAe%X¡Åít8Ù{ìxqSóÈ1\u0089!cû-ep\u0010d#>zHßz<yA|Á{Øk\u0094 ^ö-\u001fH¨zÇ\\É\u00139ê¤\u008dï\u0084Áq\u0093-ÐB\u0014M\u0014i\u0088ð¶9Ø \"Ò\u008dbÛ\u0082\u0081ôþÄ\u001b¤@ßZñá©\u0086©~Ë\u0085NÑÅi[Þ\u0018&é"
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
                     O = new kg(var11);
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

                  var4 = "\u008c\u0017õ\u001b\u0085Ò²ÿ\u0097³Í\u0005!L°ïÞ\u000f1»=\u001f\fk\u0010ó7FÂ[\u00044ªb±\f#*\u0012L{";
                  var6 = "\u008c\u0017õ\u001b\u0085Ò²ÿ\u0097³Í\u0005!L°ïÞ\u000f1»=\u001f\fk\u0010ó7FÂ[\u00044ªb±\f#*\u0012L{".length();
                  var3 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2585;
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
         throw new RuntimeException("a/kg", var11);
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
         throw new RuntimeException("a/kg" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 14;
         case 1 -> 6;
         case 2 -> 13;
         case 3 -> 39;
         case 4 -> 53;
         case 5 -> 5;
         case 6 -> 44;
         case 7 -> 35;
         case 8 -> 49;
         case 9 -> 36;
         case 10 -> 47;
         case 11 -> 17;
         case 12 -> 2;
         case 13 -> 4;
         case 14 -> 8;
         case 15 -> 29;
         case 16 -> 11;
         case 17 -> 55;
         case 18 -> 22;
         case 19 -> 25;
         case 20 -> 56;
         case 21 -> 21;
         case 22 -> 41;
         case 23 -> 61;
         case 24 -> 62;
         case 25 -> 43;
         case 26 -> 0;
         case 27 -> 60;
         case 28 -> 18;
         case 29 -> 9;
         case 30 -> 37;
         case 31 -> 58;
         case 32 -> 23;
         case 33 -> 52;
         case 34 -> 57;
         case 35 -> 63;
         case 36 -> 45;
         case 37 -> 30;
         case 38 -> 32;
         case 39 -> 27;
         case 40 -> 48;
         case 41 -> 28;
         case 42 -> 31;
         case 43 -> 12;
         case 44 -> 19;
         case 45 -> 24;
         case 46 -> 40;
         case 47 -> 59;
         case 48 -> 1;
         case 49 -> 20;
         case 50 -> 26;
         case 51 -> 3;
         case 52 -> 38;
         case 53 -> 15;
         case 54 -> 16;
         case 55 -> 34;
         case 56 -> 54;
         case 57 -> 46;
         case 58 -> 51;
         case 59 -> 42;
         case 60 -> 7;
         case 61 -> 50;
         case 62 -> 33;
         default -> 10;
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
      f[0] = "Bsf\u0011";
      f[1] = "\u00067!q";
      f[2] = "R(5H";
      f[3] = "U<\u001a|";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "'\u0015#o}\u001f,\u001a2 \u001a\u001d)\u0011-A&\u0007\u0002\u0012\u0017a&\u001d)\u0007\u0010v0\u0016=\u0000<a=";
      f[6] = "FW\u0010\u0000";
      f[7] = "\u0019Iz9";
      f[8] = "~Pa\u0006";
      f[9] = "6\nRy";
      f[10] = "w=@\u0001";
      f[11] = "I_\u0014\u0006\u0006rBP\u0005Ig|I[\u0001\u0013";
      f[12] = "\r`ce_\u0001\u000fqjZm=T >eS\\\u0017~;6";
      f[13] = "-gtO3U,u2\f\\0\u0014\"a@,Ujuo\\3o/aw]e\u001d)}hZ\\";
      f[14] = "+*BRMN);KmXrrj\u001fRA\u001314\u001a\u0001";
      f[15] = "nw\u0015RtYi|X\u0000\u001f\u001fP L\bu\ro'GE'";
      f[16] = "DR\u0003F\u001d\nE@E\u0005rY}\u0016FK\u0013_\u001cN\u001eN\u00190G\u0012\u0007U\u001dQ\u001fJ\u0002_r";
      f[17] = "=\u0001\u0015?N%<\u0013S|!\u007f\u0004C\b#B/v\u0015\u00144\u0018\u001f";
      f[18] = "\\R*\\6\\\nN=\u0006\u0006`/4z\u0002{K\\\t=\\w\u001e";
      f[19] = "UN 6JAW_)\tf}\f\u000e}6F\u001cOPxe";
      f[20] = "a0v6Q/c!\u007f\t}l\u0001r/6\u0002s`1q3Q";
      f[21] = "@=\u007f\u0002bQB,v=vm\u0019}\"\u0002n\fZ#'Q";
      f[22] = "@kV\u0007{LBz_8xp\u0019+\u000b\u0007w\u0011Zu\u000eT";
      f[23] = "\u0003/\t\u000foK\u0001>\u00000RwZoT\u000fc\u0016\u00191Q\\";
      f[24] = "&1PR{ '#\u0016\u0011\u0014{\u001ftE]d a#KA{\u001a$7S@-h\"+LG\u0014";
      f[25] = "<,\u0003,\n<>=\n\u0013\u0007\u0000el^,\u0006a&2[\u007f";
      f[26] = "(!\u0007S\r+)3A\u0010b]\u0011c\u001aO\u0001!c5\u0006X[\u0011*1\u0001QXo}?\u001dNb.~9\u0015G\r}vaC!";
      f[27] = "e<EG^lg-LxuP;zZ\u001d\u000em|$VH";
      f[28] = "iX\u0006<98hJ@\u007fVcP\u001a\u001b 52\"L\u00077o\u0002kH\u0000>l|<F\u001c!V?i\u0019\u001d+3\u007fkE\u0014N";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kg.class.getClassLoader());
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
            var12 = f(788573657404833L, 0L);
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
            var23 = f(788573657404833L, 0L);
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
            var23 = f(788573657404833L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'S' && var8 != 'T' && var8 != 219 && var8 != 'i') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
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
         throw new RuntimeException("a/kg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
