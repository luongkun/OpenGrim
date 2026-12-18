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

public class Zn extends Z2<qd> {
   public static final Zn p;
   private static final long a = odd.mI(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[30];
   private static final String[] g = new String[30];

   private Zn(int var1, int var2, short var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new C7(
            a<"z">(14426, 8057229037039309536L ^ var4),
            List.of(
               new rr(a<"z">(18445, 3417915910229172923L ^ var4), new lR(b<"B">(3003477972372581120L, var4), null, false), false),
               new rr(a<"z">(22157, 7663758198286564413L ^ var4), new lR(b<"B">(3003477972372581120L, var4), null, false), false),
               new rr(a<"z">(10897, 175059193410502698L ^ var4), new lR(b<"B">(3003477972372581120L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"z">(14195, 308626702387862977L ^ var4), null),
               new Bn(a<"z">(31944, 505172862036743792L ^ var4), null),
               new Bn(a<"z">(13144, 7387877467357534700L ^ var4), null),
               new Bn(a<"z">(17885, 552808868727205742L ^ var4), null),
               new Bn(a<"z">(5832, 1213711103734185087L ^ var4), null),
               new Bn(a<"z">(10064, 2623318216548896225L ^ var4), null),
               new Bn(a<"z">(27952, 320848702861477769L ^ var4), null),
               new Bn(a<"z">(17456, 2032823952093195909L ^ var4), null)
            )
         ),
         qd.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My r(qd var1, int var2) {
      long var3 = a ^ 8740687964569L;

      try {
         switch (var2) {
            case 0:
               return b<"È">(var1, 5120067787577193461L, var3);
            case 1:
               return b<"È">(var1, 5118853569310477596L, var3);
            case 2:
               return b<"È">(var1, 5119750683285453357L, var3);
            default:
               throw b<"r">(this, var2, 5118750440905842223L, var3);
         }
      } catch (Pl var5) {
         throw b<"ÿ">(var5, 5120390801513579553L, var3);
      }
   }

   public f3 w(qd var1, int var2) {
      long var3 = a ^ 32355359630955L;

      try {
         switch (var2) {
            case 0:
               return b<"È">(var1, 647287968116531731L, var3);
            case 1:
               return b<"È">(var1, 648346280892526029L, var3);
            case 2:
               return b<"È">(var1, 647126234256843498L, var3);
            case 3:
               return b<"È">(var1, 648067403569236221L, var3);
            case 4:
               return b<"È">(var1, 647892421163677216L, var3);
            case 5:
               return b<"È">(var1, 648216061835818350L, var3);
            case 6:
               return b<"È">(var1, 647663139786393800L, var3);
            case 7:
               return b<"È">(var1, 647709009462161116L, var3);
            default:
               throw b<"r">(this, var2, 647997390837576591L, var3);
         }
      } catch (Pl var5) {
         throw b<"ÿ">(var5, 647764976249555923L, var3);
      }
   }

   public qd e() {
      return new qd();
   }

   static {
      long var9 = a ^ 45350189666013L;
      long var10001 = var9 ^ 123646514046839L;
      int var11 = (int)((var9 ^ 123646514046839L) >>> 32);
      int var12 = (int)((var9 ^ 123646514046839L) << 32 >>> 48);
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
      String[] var7 = new String[12];
      int var5 = 0;
      String var4 = "Ùáó=!.ª8.RÇ}Va{3 ðù¯<·°7S\u0010óg¢tÖÿÃ#\u008fÈJ>\u00950\u001e\u0000]mÞU¡gÍ\u0010\u0001fÔ.\u001e½\u0016êgÁÚö\u008e>;,\u0018tCµRÎâZ\u0018\u0092\u0014\u0095\u0085·ÂeË\u0000N¤ð\u0084[T0\u0010QïO\\Wnÿ\u0005\u0016b#bÍ\u0006å\u0017 ©Áì°D2eØw_\\ÿ?5`ÒØMg#è\b[\u009b¸l¿\u009fÆ&×\u0004\u0018\u0091\u008a\u0000È¨\u009a\u000eÒ\u0016æ\u0002¿$\\Á\u0007\u0010y¸®sêÀæ\u0010\u008dë÷J\u001fªßÁû]Òè®ÞH\u0000\u0018\u001fÆ\u0091ìÃvmm\u009d^èï}94mtJ>6Ð7Fð\u0018æÔ7\u0088\u001d¿\u008b_,Ão)çÝ5,[×±>=Cc\f";
      int var6 = "Ùáó=!.ª8.RÇ}Va{3 ðù¯<·°7S\u0010óg¢tÖÿÃ#\u008fÈJ>\u00950\u001e\u0000]mÞU¡gÍ\u0010\u0001fÔ.\u001e½\u0016êgÁÚö\u008e>;,\u0018tCµRÎâZ\u0018\u0092\u0014\u0095\u0085·ÂeË\u0000N¤ð\u0084[T0\u0010QïO\\Wnÿ\u0005\u0016b#bÍ\u0006å\u0017 ©Áì°D2eØw_\\ÿ?5`ÒØMg#è\b[\u009b¸l¿\u009fÆ&×\u0004\u0018\u0091\u008a\u0000È¨\u009a\u000eÒ\u0016æ\u0002¿$\\Á\u0007\u0010y¸®sêÀæ\u0010\u008dë÷J\u001fªßÁû]Òè®ÞH\u0000\u0018\u001fÆ\u0091ìÃvmm\u009d^èï}94mtJ>6Ð7Fð\u0018æÔ7\u0088\u001d¿\u008b_,Ão)çÝ5,[×±>=Cc\f"
         .length();
      char var3 = 16;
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
                     p = new Zn(var11, var12, (short)var13);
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

                  var4 = "8)\u009c.J=>/\\\n`\u0092µÇ0ÉÜæ\u0014ôv\\w\u0099J]6T@zé;\u0018\u0097\tÈÓåá\u009cèvD«±\\\u0089R\u000b\u0017(\u0093 ·r·\u008e";
                  var6 = "8)\u009c.J=>/\\\n`\u0092µÇ0ÉÜæ\u0014ôv\\w\u0099J]6T@zé;\u0018\u0097\tÈÓåá\u009cèvD«±\\\u0089R\u000b\u0017(\u0093 ·r·\u008e".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17176;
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
         throw new RuntimeException("a/Zn", var11);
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
         throw new RuntimeException("a/Zn" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 2;
         case 1 -> 63;
         case 2 -> 15;
         case 3 -> 27;
         case 4 -> 5;
         case 5 -> 48;
         case 6 -> 23;
         case 7 -> 36;
         case 8 -> 47;
         case 9 -> 59;
         case 10 -> 41;
         case 11 -> 38;
         case 12 -> 61;
         case 13 -> 0;
         case 14 -> 60;
         case 15 -> 34;
         case 16 -> 55;
         case 17 -> 51;
         case 18 -> 11;
         case 19 -> 19;
         case 20 -> 29;
         case 21 -> 32;
         case 22 -> 53;
         case 23 -> 9;
         case 24 -> 62;
         case 25 -> 14;
         case 26 -> 50;
         case 27 -> 6;
         case 28 -> 45;
         case 29 -> 33;
         case 30 -> 26;
         case 31 -> 49;
         case 32 -> 21;
         case 33 -> 10;
         case 34 -> 7;
         case 35 -> 1;
         case 36 -> 12;
         case 37 -> 17;
         case 38 -> 13;
         case 39 -> 35;
         case 40 -> 8;
         case 41 -> 56;
         case 42 -> 57;
         case 43 -> 52;
         case 44 -> 18;
         case 45 -> 16;
         case 46 -> 42;
         case 47 -> 4;
         case 48 -> 44;
         case 49 -> 37;
         case 50 -> 22;
         case 51 -> 30;
         case 52 -> 46;
         case 53 -> 31;
         case 54 -> 25;
         case 55 -> 39;
         case 56 -> 43;
         case 57 -> 54;
         case 58 -> 20;
         case 59 -> 24;
         case 60 -> 3;
         case 61 -> 28;
         case 62 -> 58;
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

   private static void a() {
      f[0] = "\u001ca\u001bG";
      f[1] = "d7[m";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\u001b\t%2";
      f[4] = "3G\u001f\u000b";
      f[5] = "\u0017wIo";
      f[6] = "Q\u0001T}";
      f[7] = "\u0016|X{@y\u001dsI4'{\u0018xVU\u001ba3{lu\u001b{\u0018nkb\rp\fiGu\u0000";
      f[8] = "]_%L";
      f[9] = "\u0000Yr\u0003";
      f[10] = "o?*g";
      f[11] = "\u0019\u0011;\u0001ka\u0012\u001e*N\no\u0019\u0015.\u0014";
      f[12] = "<\u0010\u0012\rf\u001fl\r\u000e2T~h\u000fS\nh\u001fjP\b\u000f\u000bCl\u0019ZTm\u0014=X\u00012";
      f[13] = "\u0007aR{(\"Lm\u000fr\u0015\r<f\u0012'l7@>Pdz";
      f[14] = "\t_~\"88BLs5\u0002ky43bk|@D<<h;";
      f[15] = "\u0003)\u001b7\b*H%F>5\"8.[kL?Dv\u0019(Z";
      f[16] = "3,o<s^7*.7B\u001e\rtw  V4pqa+";
      f[17] = "\u0002\u001ak%zjI\tf2@9}q&e).K\u0001);*i";
      f[18] = "TWZ|c\u007f\u001f[\u0007u^NoP\u001a 'j\u0013\bXc1";
      f[19] = "4'h T_d:t\u001fC>`4be\u0003\u0002+'or9\u0007>f(|X\u0005a=-\u001f\u0003^63`f\t^# \u0010";
      f[20] = "\f\u001f6\"\u0007n\\\u0002*\u001d\u0003\u000f]X>~\u0012u\u0002Xwbj3^\u0017-e\u0010l^^1\u001d";
      f[21] = ">F=d\u001a~uJ`m'Ozz:z\u0019va\u0006b8Z`";
      f[22] = "JN\u001ezC(\u0001BCs~!qI^&\u0007=\r\u0011\u001ce\u0011";
      f[23] = "gbg8v\u00027\u007f{\u0007vc3qm}!_xb`j\u001b";
      f[24] = "p`]\rb%;l\u0000\u0004_;Kg\u001dQ&07?_\u00120";
      f[25] = ":-0R!,j0,m-Mn2qU/,lm*PLpj$x\u000b*';e#m";
      f[26] = "^\u00047rFw\u0015\bj{{We\u0003w.\u0002b\u0019[5m\u0014";
      f[27] = "JwT(kp\u001ajH\u0017y\u0011\u001ed^m<-UwSz\u0006(@6\u0014tg*\u001fm\u0011\u0017;oBtT-j-_4,";
      f[28] = "2V^y\u0011vyZ\u0003p,f\tQ\u001e%Ucu\t\\fC";
      f[29] = "\u0014H[\fo~_D\u0006\u0005RH/K]\u0007*\u007f_D\u0003\u0004m";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Zn.class.getClassLoader());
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
            var12 = f(805742282143284L, 0L);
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
            var23 = f(805742282143284L, 0L);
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
            var23 = f(805742282143284L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 200 && var8 != 162 && var8 != 'B' && var8 != 165) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'r') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 255) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 200) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'B') {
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
         throw new RuntimeException("a/Zn" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
