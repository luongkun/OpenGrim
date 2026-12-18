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

public class Zp extends Z2<q8> {
   public static final Zp m;
   private static final long a = odd.tM(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[33];
   private static final String[] g = new String[33];

   private Zp(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"o">(8473, 8760998365139337245L ^ var1),
            List.of(
               new rr(
                  a<"o">(26700, 5904958422936176960L ^ var1),
                  new lR(b<"Ý">(5680961405488257184L, var1), a<"o">(24934, 262426346147299432L ^ var1), true),
                  false
               ),
               new rr(a<"o">(5372, 7808599379255834099L ^ var1), new lR(b<"Ý">(5680545282188867597L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"o">(18618, 5640586718665173439L ^ var1), null),
               new Bn(a<"o">(19876, 2741879648001813673L ^ var1), null),
               new Bn(a<"o">(12501, 534432475811549653L ^ var1), null),
               new Bn(a<"o">(27849, 1242837506906770891L ^ var1), null),
               new Bn(a<"o">(10514, 5508715525067212821L ^ var1), null),
               new Bn(a<"o">(16092, 1020701289912180698L ^ var1), null),
               new Bn(a<"o">(8668, 6809572738388132061L ^ var1), null),
               new Bn(a<"o">(27092, 2946529571215591639L ^ var1), null)
            )
         ),
         q8.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 60249305430373L;
      return List.of(b<"Ý">(8627917508975350282L, var1));
   }

   public My x(q8 var1, int var2) {
      long var3 = a ^ 12528594484133L;

      try {
         switch (var2) {
            case 0:
               return b<"Q">(var1, -5368563341903345352L, var3);
            case 1:
               return b<"Q">(var1, -5372654366457261538L, var3);
            default:
               throw b<"e">(this, var2, -5368758510964684087L, var3);
         }
      } catch (Pl var5) {
         throw b<"Z">(var5, -5368684008522016571L, var3);
      }
   }

   public f3 v(q8 var1, int var2) {
      long var3 = a ^ 6089857399438L;

      try {
         switch (var2) {
            case 0:
               return b<"Q">(var1, -5451862069395582814L, var3);
            case 1:
               return b<"Q">(var1, -5452173064144288155L, var3);
            case 2:
               return b<"Q">(var1, -5453676252158944302L, var3);
            case 3:
               return b<"Q">(var1, -5451989120051852123L, var3);
            case 4:
               return b<"Q">(var1, -5451907236359942719L, var3);
            case 5:
               return b<"Q">(var1, -5452384079047435608L, var3);
            case 6:
               return b<"Q">(var1, -5452048411381617956L, var3);
            case 7:
               return b<"Q">(var1, -5452144111283257970L, var3);
            default:
               throw b<"e">(this, var2, -5453616947997751101L, var3);
         }
      } catch (Pl var5) {
         throw b<"Z">(var5, -5452288245849351698L, var3);
      }
   }

   public q8 O() {
      return new q8();
   }

   static {
      long var9 = a ^ 1090392214553L;
      long var11 = var9 ^ 74045689201352L;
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
      String var4 = "Ýÿ)\u008c\u00880Ð#Î9¯\u000eØ¿7v\u0098\u007f^°óa\u008d6\u0010·ªq\u000f{\u008f?~â\u00057(¤4ä\u001a\u0018\u001a\u0088^,¦\u0092 ~\u0092|\u0003Ö]ì:åæ§\n.ñÎq\u0004 \u009epTÃI\u0092û\u0097Çj\u0088¤\u000e)Ìáù\u00949²\u0094FÙÏ½¡\u008aýÏÊ7\u0007 ÆàO\u0088B\u0094>\u0001ÏÉUû»\u0002¦aJ\u0001(\u0010V|XÓ\\\u0007\u0004\u0097\u0080Ò\u0012h\u0018O,L'ó\u0089¸Ð»\u008e\u00adB\u009dìù ýÔö\u008c0\bÙÎ M<á\u0014\u0007{Ðä »\u0083@<]Wnby]3kD]&Ò\u0007À³¸\u0016Q\u0084\u0010µ¼\u0094Â«6\\\u001egN\u0012¦\u000fº_\u008c\u0010¿\u0098ÏxÐÕ \u0017êÅ\u0004Ñe\u0013FJ \b^Ä\u008a\u001c}á\u0082Ù\u0007\fn\u007f\u0086î¹\u0010P\u0002³}\u0096ÉÙ,\tuá\u0081Äzâ";
      int var6 = "Ýÿ)\u008c\u00880Ð#Î9¯\u000eØ¿7v\u0098\u007f^°óa\u008d6\u0010·ªq\u000f{\u008f?~â\u00057(¤4ä\u001a\u0018\u001a\u0088^,¦\u0092 ~\u0092|\u0003Ö]ì:åæ§\n.ñÎq\u0004 \u009epTÃI\u0092û\u0097Çj\u0088¤\u000e)Ìáù\u00949²\u0094FÙÏ½¡\u008aýÏÊ7\u0007 ÆàO\u0088B\u0094>\u0001ÏÉUû»\u0002¦aJ\u0001(\u0010V|XÓ\\\u0007\u0004\u0097\u0080Ò\u0012h\u0018O,L'ó\u0089¸Ð»\u008e\u00adB\u009dìù ýÔö\u008c0\bÙÎ M<á\u0014\u0007{Ðä »\u0083@<]Wnby]3kD]&Ò\u0007À³¸\u0016Q\u0084\u0010µ¼\u0094Â«6\\\u001egN\u0012¦\u000fº_\u008c\u0010¿\u0098ÏxÐÕ \u0017êÅ\u0004Ñe\u0013FJ \b^Ä\u008a\u001c}á\u0082Ù\u0007\fn\u007f\u0086î¹\u0010P\u0002³}\u0096ÉÙ,\tuá\u0081Äzâ"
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
                     m = new Zp(var11);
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

                  var4 = "\u0098\u0091·ÃÉ\b¦È×Ä\u0084!\u008f¶¯\u0002]Q6Þ\rî\u001fR ûÔ¯\u0013I\u0011*À\u0010ò+þ|\u008aúSE?=¥%±¤ÎLõyO=f\u0094F";
                  var6 = "\u0098\u0091·ÃÉ\b¦È×Ä\u0084!\u008f¶¯\u0002]Q6Þ\rî\u001fR ûÔ¯\u0013I\u0011*À\u0010ò+þ|\u008aúSE?=¥%±¤ÎLõyO=f\u0094F".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28629;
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
         throw new RuntimeException("a/Zp", var11);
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
         throw new RuntimeException("a/Zp" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 31;
         case 1 -> 41;
         case 2 -> 59;
         case 3 -> 21;
         case 4 -> 12;
         case 5 -> 29;
         case 6 -> 7;
         case 7 -> 5;
         case 8 -> 47;
         case 9 -> 1;
         case 10 -> 0;
         case 11 -> 23;
         case 12 -> 8;
         case 13 -> 62;
         case 14 -> 53;
         case 15 -> 6;
         case 16 -> 19;
         case 17 -> 48;
         case 18 -> 10;
         case 19 -> 51;
         case 20 -> 42;
         case 21 -> 11;
         case 22 -> 61;
         case 23 -> 34;
         case 24 -> 38;
         case 25 -> 2;
         case 26 -> 55;
         case 27 -> 54;
         case 28 -> 63;
         case 29 -> 60;
         case 30 -> 27;
         case 31 -> 18;
         case 32 -> 30;
         case 33 -> 37;
         case 34 -> 45;
         case 35 -> 58;
         case 36 -> 32;
         case 37 -> 4;
         case 38 -> 22;
         case 39 -> 14;
         case 40 -> 24;
         case 41 -> 9;
         case 42 -> 40;
         case 43 -> 3;
         case 44 -> 56;
         case 45 -> 26;
         case 46 -> 17;
         case 47 -> 28;
         case 48 -> 16;
         case 49 -> 39;
         case 50 -> 25;
         case 51 -> 36;
         case 52 -> 15;
         case 53 -> 50;
         case 54 -> 13;
         case 55 -> 44;
         case 56 -> 46;
         case 57 -> 33;
         case 58 -> 52;
         case 59 -> 43;
         case 60 -> 20;
         case 61 -> 35;
         case 62 -> 57;
         default -> 49;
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
      f[0] = ".frC";
      f[1] = "@u8\u000b";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\t\r\u00011";
      f[4] = "c?j&";
      f[5] = "g1` ";
      f[6] = "oG'$";
      f[7] = ";:[z \u001d05J5G\u001f5>UT{\u0005\u001e=ot{\u001f5(hcm\u0014!/Dt`";
      f[8] = "y\u0001\b\u000b";
      f[9] = "T[\b\u001c";
      f[10] = "Cuvr";
      f[11] = "$('\u0007";
      f[12] = ",>\u007fh";
      f[13] = "/\u0017re>g$\u0018c*_i/\u0013gp";
      f[14] = "K8:\u000fB7\\89>\u0019\u000f\u001d=eYE>M+kCx3Vcv\u0005\u001a4\u001c0\u007f>";
      f[15] = "|XH,\u00022.U\fh;\u0003C\nNx\u0003:1\u0001\r(J";
      f[16] = "tU@'\u0001-)\u000b\u0016*n$O\u0000\u001f|\u00042?]A*\t";
      f[17] = "&$|Z\u0012,t)8\u001e+:\u0019vz\u000e\u0013$k}9^Z";
      f[18] = "(%\u0010\u0002b`?%\u00133&X5)\u0014Z15?%\u00163a>$!\u0011\u00021(*;,\t>a6w^L&axF";
      f[19] = "m~b\u001f\u0011v1tu\u0019/xQ8f\u0002L8!dl\u0015J";
      f[20] = "~\u001fcq\u0011\u0015,\u0012'5(:AMe%\u0010\u001d3F&uY";
      f[21] = "&\u0014\u000fvl@t\u0019K2Uofv@1?\u0017~\u0004Kro^";
      f[22] = "fFC!^i4K\u0007eg~Y\u0014Eu_a+\u001f\u0006%\u0016";
      f[23] = "NY8Gt-\u001cT|\u0003M-q\u000b>\u0013u%\u0003\u0000}C<";
      f[24] = "d\u0010\u001b\u0001b2s\u0010\u00180\u0007\n2\u0015DWe;b\u0003JMX6yKW\u000b:13\u0018^0";
      f[25] = "hl7S\u001c,:as\u0017%\u0012W>1\u0007\u001d$%5rWT";
      f[26] = "ZWFc\u000ev\bZ\u0002'7xe\u0005@7\u000f~\u0017\u000e\u0003gF";
      f[27] = "\u00181<\f\u0002\"\u000f1?=Q\u001aJ nZ@&\u000e(pX8'\u0005<gE\u0004c\r\"e=";
      f[28] = "fO\u0014{TsqO\u0017J)K{C\u0010#\u0007&qO\u0012J";
      f[29] = "*B)z\u0007K N+\u00133@X\u0013\u007fm\u001c](Pu}V";
      f[30] = "Jt\u0000lO\u0015\u0017*Va /q!_7J\n\u0001|\u0001aG";
      f[31] = "\u000f\u007fz0\u0012A\u0018\u007fy\u0001Xy\u0012s~hA\u0014\u0018\u007f|\u0001\u0011\u001f\u0003{{0A\t\raF:K@Qv|lZ\u0014\r\u001c";
      f[32] = "xP\u001e\u0001\"L*]ZE\u001bdG\r\u0019\u000eq\u0013:Y\r_e";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Zp.class.getClassLoader());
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
            var12 = f(953662143372081L, 0L);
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
            var23 = f(953662143372081L, 0L);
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
            var23 = f(953662143372081L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Q' && var8 != 211 && var8 != 221 && var8 != 'F') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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
         throw new RuntimeException("a/Zp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
