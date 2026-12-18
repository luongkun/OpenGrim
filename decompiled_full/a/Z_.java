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

public class Z_ extends Z2<qc> {
   public static final Z_ B;
   private static final long a = odd.fM(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[43];
   private static final String[] g = new String[43];

   private Z_(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"v">(24015, 3187958750388032781L ^ var1),
            List.of(
               new rr(a<"v">(10394, 1298030263502430272L ^ var1), new lR(b<"ú">(8767429039393565999L, var1), null, false), false),
               new rr(a<"v">(6468, 7965930551906128276L ^ var1), new lR(b<"ú">(8767429039393565999L, var1), null, false), false),
               new rr(a<"v">(9117, 1674073984939649870L ^ var1), new lR(b<"ú">(8767991298318458258L, var1), null, false), false),
               new rr(a<"v">(1151, 5097447301248634044L ^ var1), new lR(b<"ú">(8764670833975653243L, var1), null, false), false),
               new rr(a<"v">(20671, 3318454268333856874L ^ var1), new lR(b<"ú">(8767429039393565999L, var1), null, false), false),
               new rr(a<"v">(9481, 9208743904394440149L ^ var1), new lR(b<"ú">(8767429039393565999L, var1), null, false), false),
               new rr(
                  a<"v">(19886, 1204253635093366135L ^ var1),
                  new lR(b<"ú">(8767795404684039818L, var1), a<"v">(27201, 7669847022305682074L ^ var1), true),
                  false
               ),
               new rr(a<"v">(6686, 6207448574156919494L ^ var1), new lR(b<"ú">(8767429039393565999L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"v">(10327, 1354647039206776960L ^ var1), null),
               new Bn(a<"v">(10750, 8784128879080530216L ^ var1), null),
               new Bn(a<"v">(8916, 6249347074075847177L ^ var1), null),
               new Bn(a<"v">(10299, 3836994936160837865L ^ var1), null),
               new Bn(a<"v">(12220, 5199100668599265123L ^ var1), null),
               new Bn(a<"v">(14378, 7138051049869963518L ^ var1), null),
               new Bn(a<"v">(25518, 1810879907442633584L ^ var1), null),
               new Bn(a<"v">(9411, 6290270879306542098L ^ var1), null)
            )
         ),
         qc.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 124094554177626L;
      return List.of(b<"ú">(8624623777633322819L, var1));
   }

   public My L(qc var1, int var2) {
      long var3 = a ^ 83469132719618L;

      try {
         switch (var2) {
            case 0:
               return b<"L">(var1, 1290345699878652605L, var3);
            case 1:
               return b<"L">(var1, 1290950010119207622L, var3);
            case 2:
               return b<"L">(var1, 1290816968682874117L, var3);
            case 3:
               return b<"L">(var1, 1290062985729222229L, var3);
            case 4:
               return b<"L">(var1, 1289367797684736752L, var3);
            case 5:
               return b<"L">(var1, 1290601539620343832L, var3);
            case 6:
               return b<"L">(var1, 1290463309142658814L, var3);
            case 7:
               return b<"L">(var1, 1289628503658313475L, var3);
            default:
               throw b<"O">(this, var2, 1290255203718546718L, var3);
         }
      } catch (Pl var5) {
         throw b<"c">(var5, 1289820154620767627L, var3);
      }
   }

   public f3 g(qc var1, int var2) {
      long var3 = a ^ 21940409339896L;

      try {
         switch (var2) {
            case 0:
               return b<"L">(var1, 8655318471889279327L, var3);
            case 1:
               return b<"L">(var1, 8651529094395317337L, var3);
            case 2:
               return b<"L">(var1, 8655406121519796882L, var3);
            case 3:
               return b<"L">(var1, 8652314464771444467L, var3);
            case 4:
               return b<"L">(var1, 8655837101072551802L, var3);
            case 5:
               return b<"L">(var1, 8652514580111905825L, var3);
            case 6:
               return b<"L">(var1, 8655629959168226296L, var3);
            case 7:
               return b<"L">(var1, 8655759934360778268L, var3);
            default:
               throw b<"O">(this, var2, 8655644810741925815L, var3);
         }
      } catch (Pl var5) {
         throw b<"c">(var5, 8654797559719527537L, var3);
      }
   }

   public qc O() {
      return new qc();
   }

   static {
      long var9 = a ^ 86974702951164L;
      long var11 = var9 ^ 62993945420630L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[18];
      int var5 = 0;
      String var4 = "Qó\u0014\u0001ùX\u0095â2°3¾¡\u0087ÀÞ\u0018\u0087\u0095\u0097ÿqú7\u001b\u009eOÑ]lkÈ±´\u001aõÖþ\u001aS#\u0010úÄ\u0013)²)\u0010/ú:L@'Ððß\u0010\u009aX9}\u0000É¯\u0007hú\u0098L\u001f¹\u008dÌ\u0010s«¡yHÂ\u0015\u0011ÒåXè` ÖÃ 5\u0013\u0087êâ\u008bøD\u001dÞh\u00ad\u0087Ì\u0016\u0016ð\u0002\"ÈÖÉô\bk°6÷\u0089x´\u0093\u0010Y\u0080\u0092k&?uJ\nj.eqcÃ\\ ÿÙppýäó\u0012ßîx§\u0011\u0081¥ÈëÆNwi\u001e\u009bp4\u000ewe\u009bñQ¿\u0018\t\u0084XYf\u0093\u0089ë\u0002Ý\u0090ÕÁéô\u0094\u009a:\u0019ì]ºÛì\u00103\u009eêlj?úHº\u0012Á\u0011ø\u0005xÓ\u0010Ü£\u0006tò\u0096M(t\u009bí\u0018NjÉ\n\u0010XF_\u0013³íþíàÿ\u0080½\u0003ögÓ ¯ø\u0099¼ç`~¹ôxl=R\u0014´Ì\u0004\u007f×Ò\u0091\u0018ï¬a\u001bfñ\u008db#, »+Çñ\u0092ÝB\f\u0000ÿ\u001d\u001dÀµI±ÂzP\u008ce³Í\u0012{ ªSæ(ü´ å4e\"\u008d-Ñ¾ÔAÛÔc[|\u008dk\u0004@ÈólýRø-\u0099«SþUo\u0010Í\u001f«C\u0094\u0093rôýìJú82\u000e1";
      int var6 = "Qó\u0014\u0001ùX\u0095â2°3¾¡\u0087ÀÞ\u0018\u0087\u0095\u0097ÿqú7\u001b\u009eOÑ]lkÈ±´\u001aõÖþ\u001aS#\u0010úÄ\u0013)²)\u0010/ú:L@'Ððß\u0010\u009aX9}\u0000É¯\u0007hú\u0098L\u001f¹\u008dÌ\u0010s«¡yHÂ\u0015\u0011ÒåXè` ÖÃ 5\u0013\u0087êâ\u008bøD\u001dÞh\u00ad\u0087Ì\u0016\u0016ð\u0002\"ÈÖÉô\bk°6÷\u0089x´\u0093\u0010Y\u0080\u0092k&?uJ\nj.eqcÃ\\ ÿÙppýäó\u0012ßîx§\u0011\u0081¥ÈëÆNwi\u001e\u009bp4\u000ewe\u009bñQ¿\u0018\t\u0084XYf\u0093\u0089ë\u0002Ý\u0090ÕÁéô\u0094\u009a:\u0019ì]ºÛì\u00103\u009eêlj?úHº\u0012Á\u0011ø\u0005xÓ\u0010Ü£\u0006tò\u0096M(t\u009bí\u0018NjÉ\n\u0010XF_\u0013³íþíàÿ\u0080½\u0003ögÓ ¯ø\u0099¼ç`~¹ôxl=R\u0014´Ì\u0004\u007f×Ò\u0091\u0018ï¬a\u001bfñ\u008db#, »+Çñ\u0092ÝB\f\u0000ÿ\u001d\u001dÀµI±ÂzP\u008ce³Í\u0012{ ªSæ(ü´ å4e\"\u008d-Ñ¾ÔAÛÔc[|\u008dk\u0004@ÈólýRø-\u0099«SþUo\u0010Í\u001f«C\u0094\u0093rôýìJú82\u000e1"
         .length();
      char var3 = 16;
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
                     B = new Z_(var11);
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

                  var4 = "f-¦¿Bj\u009f!\u0010s¦ß\u0090ðú\u0001ÄYÆ¥\u0082!Â4@Bñ\tºE¶U\u0018õF!Ö ÔÓâ;\u001b\u0017\u008cW>\u001c¹Õ@ÍXîîZÙ";
                  var6 = "f-¦¿Bj\u009f!\u0010s¦ß\u0090ðú\u0001ÄYÆ¥\u0082!Â4@Bñ\tºE¶U\u0018õF!Ö ÔÓâ;\u001b\u0017\u008cW>\u001c¹Õ@ÍXîîZÙ".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12665;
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
         throw new RuntimeException("a/Z_", var11);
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
         throw new RuntimeException("a/Z_" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 24;
         case 1 -> 44;
         case 2 -> 13;
         case 3 -> 2;
         case 4 -> 19;
         case 5 -> 6;
         case 6 -> 36;
         case 7 -> 25;
         case 8 -> 46;
         case 9 -> 42;
         case 10 -> 54;
         case 11 -> 7;
         case 12 -> 16;
         case 13 -> 15;
         case 14 -> 38;
         case 15 -> 1;
         case 16 -> 11;
         case 17 -> 35;
         case 18 -> 58;
         case 19 -> 40;
         case 20 -> 5;
         case 21 -> 39;
         case 22 -> 48;
         case 23 -> 49;
         case 24 -> 14;
         case 25 -> 18;
         case 26 -> 26;
         case 27 -> 41;
         case 28 -> 12;
         case 29 -> 27;
         case 30 -> 43;
         case 31 -> 31;
         case 32 -> 17;
         case 33 -> 62;
         case 34 -> 23;
         case 35 -> 21;
         case 36 -> 34;
         case 37 -> 50;
         case 38 -> 55;
         case 39 -> 28;
         case 40 -> 33;
         case 41 -> 9;
         case 42 -> 56;
         case 43 -> 3;
         case 44 -> 0;
         case 45 -> 37;
         case 46 -> 57;
         case 47 -> 53;
         case 48 -> 60;
         case 49 -> 30;
         case 50 -> 63;
         case 51 -> 51;
         case 52 -> 52;
         case 53 -> 45;
         case 54 -> 29;
         case 55 -> 20;
         case 56 -> 47;
         case 57 -> 8;
         case 58 -> 59;
         case 59 -> 61;
         case 60 -> 10;
         case 61 -> 4;
         case 62 -> 22;
         default -> 32;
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
      f[0] = "\f-ST";
      f[1] = "puR\r";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\u001c\n!@";
      f[4] = "/e\u0015j";
      f[5] = "oRW\u001b";
      f[6] = "\u0017\u0007\u0005\u0007";
      f[7] = "WA)V";
      f[8] = "wtWZ";
      f[9] = "V\u0010gv";
      f[10] = "'_c?XI,Prp?K)[m\u0011\u0003Q\u0002XW1\u0003K)MP&\u0015@=J|1\u0018";
      f[11] = "\u0018-(f";
      f[12] = "f\u0019gT";
      f[13] = "p|(\u001d";
      f[14] = "Ta(v";
      f[15] = "\u000ex{7\"]\u0005wjxCS\u000e|n\"";
      f[16] = "q~zwK, kiv!\nL>xk_9u}~`L";
      f[17] = "t*,\u001f\"q\u007f>+T\u001fREf*\u001ee2;m>\u0019.";
      f[18] = "''U\fr(ec\u0010H\u000eTp\u0019\u0014\u00041(r\"\u001f\u0018`q";
      f[19] = "{2Nu\u0001^*']tkfFrLi\u0015K\u007f1Jb\u0006";
      f[20] = "+'V\u0014\u001c^!q\u0014k\u0011.}xT\u0019\u001fK=xP\u0017p\u0011&tLP\u0019Au%\u0012k";
      f[21] = "\u0013A\u007f\u001e\u001b\u0013BTl\u001fq+Q0%\u0006\u001c\u0015C\tf\u0000\u0017\u0006";
      f[22] = "FjE^04\u0017\u007fV_Z4{*GB$!BiAI7";
      f[23] = "Wq)`Mw\u00155l$1\u000b\u000fOhh\u000ew\u0002tct_.";
      f[24] = "~GQq\u0015\u001ct\u0011\u0013\u000e\u0010l-\u0007W0\u001eRw\u0000L\u007fyPi\u0003\u0015iG\nn\u0018Z\u000e";
      f[25] = "h\b\b-M\"c\u001c\u000ffp3YD\u000e,\na'O\u001a+A";
      f[26] = "\u007fUa-C\u0016u\u0003#Rkf)S`(SVk\u0017%l/_w\u0015i=J\u001fw\u0011gR\u001f\nq\r$bH\tq\r\u001b";
      f[27] = "q=,\u0019as{knfJ\u0003';-\u001cq3e\u007fhX\r";
      f[28] = "5\u0012\u007f\rs~>\u0006xFNJ\u0004^y\f4=zUm\u000b\u007f";
      f[29] = "VtC\u0013W\u000b\u0007aP\u0012=4k;C\u0010LK\u0010g\u0016\u001c[";
      f[30] = "cC\be\u0016?i\u0015J\u001a%O5\u001c\nh\u0015*u\u001c\u000efzpn\u0010\u0012!\u0013 =AL\u001a";
      f[31] = "@NK)\\1\u0011[X(60}\u000eI5H$DMO>[";
      f[32] = "pHT$jm{\\SoWjA\u0004R%-.?\u000fF\"f";
      f[33] = "\u0016#0e\b\u001bTgu!tgI\u001dqmK\u001bC&zq\u001aB";
      f[34] = "\u001d'_\u0005F,X1\u0000\u0005\"4\"h@\u0000H(B-V_H";
      f[35] = "d\u0019`SeI&]%\u0017\u00195\u0014' Rt\u0019#KjTb\u0010";
      f[36] = "d\u001d0l+55\b#mA\"Y]2p? `\u001e4{,";
      f[37] = "g\rco\nK%I&+v7\u001a3\"gIK2\b){\u0018\u0012";
      f[38] = "\u0012\u0000*~C\u000bPDo:?wy>mzMKDB2eO\u0002";
      f[39] = "L\u0005ve~\u000f\u001d\u0010ed\u0014&qEtyj\u001aH\u0006rry";
      f[40] = "\u0013m\u0017\u00137+Q)RWKWwSV\u001bt+Fh]\u0007%r";
      f[41] = "\u0016=:#\"kG()\"Hr+}8?6~\u0012>>4%";
      f[42] = ">LiHiP4\u001a+7j hJhMy\u0010*\u000e-\t\u0005\u00196\faX`Y6\bo7?Y2\fvXwN>\u0018\u0013";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Z_.class.getClassLoader());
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
            var12 = f(1091387823054304L, 0L);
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
            var23 = f(1091387823054304L, 0L);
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
            var23 = f(1091387823054304L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'L' && var8 != 'b' && var8 != 250 && var8 != 'v') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'O') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'c') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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
         throw new RuntimeException("a/Z_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
