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

public class Z5 extends Z2<Iu> {
   public static final Z5 U;
   private static final long a = odd.jI(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[38];
   private static final String[] g = new String[38];

   private Z5(char var1, short var2, int var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      super(
         new C7(
            a<"e">(32472, 7021192309359813807L ^ var4),
            List.of(
               new rr(a<"e">(8768, 3232234570318575678L ^ var4), new lR(b<"ì">(-4881911020058593217L, var4), null, false), false),
               new rr(a<"e">(26862, 3477275762672382610L ^ var4), new lR(b<"ì">(-4881911020058593217L, var4), null, false), false),
               new rr(a<"e">(710, 6924407496466356406L ^ var4), new lR(b<"ì">(-4881911020058593217L, var4), null, false), false),
               new rr(a<"e">(10685, 3633634823273706438L ^ var4), new lR(b<"ì">(-4881911020058593217L, var4), null, false), false),
               new rr(a<"e">(17025, 7919020725630114040L ^ var4), new lR(b<"ì">(-4881911020058593217L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"e">(15515, 4761196455219619567L ^ var4), null),
               new Bn(a<"e">(27720, 1182706417847187005L ^ var4), null),
               new Bn(a<"e">(24317, 3451943545000592512L ^ var4), null),
               new Bn(a<"e">(8426, 4985177446732593808L ^ var4), null),
               new Bn(a<"e">(31188, 1669757883933074347L ^ var4), null),
               new Bn(a<"e">(29141, 6433445131307363235L ^ var4), null),
               new Bn(a<"e">(31025, 2183370279107044160L ^ var4), null),
               new Bn(a<"e">(22777, 5945257097741861515L ^ var4), null),
               new Bn(a<"e">(537, 1774712025801250922L ^ var4), new lR(b<"ì">(-4885730724411090093L, var4), a<"e">(21348, 6195747682359281920L ^ var4), false)),
               new Bn(a<"e">(15359, 4019182169253962119L ^ var4), null)
            )
         ),
         Iu.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 79256033559116L;
      return List.of(b<"ì">(8628497564356521065L, var1));
   }

   public My N(Iu var1, int var2) {
      long var3 = a ^ 117797961685707L;

      try {
         switch (var2) {
            case 0:
               return b<"g">(var1, 3403108713459004821L, var3);
            case 1:
               return b<"g">(var1, 3403780728332761656L, var3);
            case 2:
               return b<"g">(var1, 3402484934596582555L, var3);
            case 3:
               return b<"g">(var1, 3401908238862902275L, var3);
            case 4:
               return b<"g">(var1, 3402351071796617749L, var3);
            default:
               throw b<"î">(this, var2, 3403441440854600560L, var3);
         }
      } catch (Pl var5) {
         throw b<"ø">(var5, 3402245714758049893L, var3);
      }
   }

   public f3 q(Iu var1, int var2) {
      long var3 = a ^ 89700536287718L;

      try {
         switch (var2) {
            case 0:
               return b<"g">(var1, 8364928639157450328L, var3);
            case 1:
               return b<"g">(var1, 8364773787457663061L, var3);
            case 2:
               return b<"g">(var1, 8363743884317854728L, var3);
            case 3:
               return b<"g">(var1, 8364444578949667635L, var3);
            case 4:
               return b<"g">(var1, 8365362898027257751L, var3);
            case 5:
               return b<"g">(var1, 8364521765191395482L, var3);
            case 6:
               return b<"g">(var1, 8365078427582776622L, var3);
            case 7:
               return b<"g">(var1, 8365165079708321841L, var3);
            case 8:
               return b<"g">(var1, 8364675016960740266L, var3);
            case 9:
               return b<"g">(var1, 8365398440912724796L, var3);
            default:
               throw b<"î">(this, var2, 8364367340671375637L, var3);
         }
      } catch (Pl var5) {
         throw b<"ø">(var5, 8366015494172244808L, var3);
      }
   }

   public Iu L() {
      return new Iu();
   }

   static {
      long var9 = a ^ 51038441856428L;
      long var10001 = var9 ^ 96943664587159L;
      int var11 = (int)((var9 ^ 96943664587159L) >>> 48);
      int var12 = (int)((var9 ^ 96943664587159L) << 16 >>> 48);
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
      String[] var7 = new String[17];
      int var5 = 0;
      String var4 = "\u0089pëá°>FA\u0098l¶E±\u007fsP\u0018@Ô¯\u0094v«\bÂå\u0011\u00806\u0081S_3ý\u0091T«rÙõm\u0018ü\u009f\u0019\u001fmÚn\u0094\u0081<\u009dô\u007f¢\tI\u0095Pzè)8U\u0083\u0018_uH×d£ñW.ñ\\i;äj\u009b\u0011;§K\f\u0007³X\u0010\u008c\u0085*\u0082Xlaw\u001e ÝJ\u008aÇø;\u0010\u0080\u009e\u0087ÅÍ\u008d?g>å\u0099Ï\u0095*\u0095#\u0018\u0081.\u008b3\u008d\u009d½X\u001dÛ@a5d\u0097ÂÀ¼Æüú]ën\u0010ÁfÅ_møâ`\u0086Z\u0090¤\u0092CË\u001e\u0010\u0092·\u0095iö£_Í\u0087HÓd\u009a|/Ö \u0086f\u0017\u0014à\u009b\u009bîÚ\u0011 õÀ9>,öÒÒ:ýÓX\u009cEüóQ÷¾lÀ\u0010ükk¡Æý\u0081¬!ÇLÄ\u0012\u0092\u0007\f P\u0018ÍPZ\u0011:´,ÁON\u009bØ³÷`Q\u001c\u0019\u0018ÓN|â\u0018ï\u000fô\u0092ºå\u0010¿f\u00077\u008d\u0014µb\u0098ÍZq}$~\u001c\u0010Ý^\u0015\u0006¥P\u009d\u0088Bvå^à\u0086ý\u008b \u0092c,v(\b,í\u0010\u001eâò\nÏ J\u0093®\bõ7CÝvò¢ÝLè·?\u0018";
      int var6 = "\u0089pëá°>FA\u0098l¶E±\u007fsP\u0018@Ô¯\u0094v«\bÂå\u0011\u00806\u0081S_3ý\u0091T«rÙõm\u0018ü\u009f\u0019\u001fmÚn\u0094\u0081<\u009dô\u007f¢\tI\u0095Pzè)8U\u0083\u0018_uH×d£ñW.ñ\\i;äj\u009b\u0011;§K\f\u0007³X\u0010\u008c\u0085*\u0082Xlaw\u001e ÝJ\u008aÇø;\u0010\u0080\u009e\u0087ÅÍ\u008d?g>å\u0099Ï\u0095*\u0095#\u0018\u0081.\u008b3\u008d\u009d½X\u001dÛ@a5d\u0097ÂÀ¼Æüú]ën\u0010ÁfÅ_møâ`\u0086Z\u0090¤\u0092CË\u001e\u0010\u0092·\u0095iö£_Í\u0087HÓd\u009a|/Ö \u0086f\u0017\u0014à\u009b\u009bîÚ\u0011 õÀ9>,öÒÒ:ýÓX\u009cEüóQ÷¾lÀ\u0010ükk¡Æý\u0081¬!ÇLÄ\u0012\u0092\u0007\f P\u0018ÍPZ\u0011:´,ÁON\u009bØ³÷`Q\u001c\u0019\u0018ÓN|â\u0018ï\u000fô\u0092ºå\u0010¿f\u00077\u008d\u0014µb\u0098ÍZq}$~\u001c\u0010Ý^\u0015\u0006¥P\u009d\u0088Bvå^à\u0086ý\u008b \u0092c,v(\b,í\u0010\u001eâò\nÏ J\u0093®\bõ7CÝvò¢ÝLè·?\u0018"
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
                     U = new Z5((char)var11, (short)var12, var13);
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

                  var4 = "¾2¿Û\u0006<ª;_\u00ad\u0001ñ¼ Ð!\u0006)\u0094Æ0\u0018\n\n\u0082¡ÑÞÂ÷H\u001e\u0010ÉA]ù\rýÅ\u0097³\u0080E@«Uîª";
                  var6 = "¾2¿Û\u0006<ª;_\u00ad\u0001ñ¼ Ð!\u0006)\u0094Æ0\u0018\n\n\u0082¡ÑÞÂ÷H\u001e\u0010ÉA]ù\rýÅ\u0097³\u0080E@«Uîª".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26191;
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
         throw new RuntimeException("a/Z5", var11);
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
         throw new RuntimeException("a/Z5" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 44;
         case 1 -> 61;
         case 2 -> 2;
         case 3 -> 22;
         case 4 -> 7;
         case 5 -> 36;
         case 6 -> 26;
         case 7 -> 9;
         case 8 -> 21;
         case 9 -> 18;
         case 10 -> 38;
         case 11 -> 11;
         case 12 -> 50;
         case 13 -> 1;
         case 14 -> 63;
         case 15 -> 49;
         case 16 -> 47;
         case 17 -> 43;
         case 18 -> 57;
         case 19 -> 56;
         case 20 -> 5;
         case 21 -> 10;
         case 22 -> 48;
         case 23 -> 13;
         case 24 -> 32;
         case 25 -> 51;
         case 26 -> 54;
         case 27 -> 52;
         case 28 -> 25;
         case 29 -> 55;
         case 30 -> 19;
         case 31 -> 6;
         case 32 -> 15;
         case 33 -> 3;
         case 34 -> 58;
         case 35 -> 45;
         case 36 -> 17;
         case 37 -> 62;
         case 38 -> 12;
         case 39 -> 35;
         case 40 -> 30;
         case 41 -> 31;
         case 42 -> 16;
         case 43 -> 4;
         case 44 -> 42;
         case 45 -> 24;
         case 46 -> 29;
         case 47 -> 0;
         case 48 -> 28;
         case 49 -> 41;
         case 50 -> 53;
         case 51 -> 59;
         case 52 -> 23;
         case 53 -> 37;
         case 54 -> 60;
         case 55 -> 14;
         case 56 -> 34;
         case 57 -> 27;
         case 58 -> 8;
         case 59 -> 46;
         case 60 -> 39;
         case 61 -> 40;
         case 62 -> 33;
         default -> 20;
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
      f[0] = "^aIa";
      f[1] = "\u0019 \u0013\u0013";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "O1n{";
      f[4] = "=^9\u0003";
      f[5] = "R\u001bRq";
      f[6] = "GEo\u0012\\PLJ~];RIAa<\u0007HbB[\u001c\u0007RIW\\\u000b\u0011Y]Pp\u001c\u001c";
      f[7] = "Gm\b\u0000";
      f[8] = "O\u000f\t\u0007";
      f[9] = "m\t4/";
      f[10] = "$;T8";
      f[11] = "@]\u0013\u001a";
      f[12] = "RpQE";
      f[13] = "\rp`[Tg\u0006\u007fq\u00145i\rtuN";
      f[14] = "]\u0019MfU%\u000fLH9d@fL\u0017x\u001bu\u0003\u0001\u0016z\u0006";
      f[15] = "7|\u001dR>\b>p\fZ\u00063\u007fMV\r>\u000e\u007f5\u000bY8\\";
      f[16] = "X=\u000eq\u0004M\n:JK9=\u0001>\u00079\u0002\u0001\u0007bL2f\u0001]kL;]_\u000btTK";
      f[17] = ">0B\u0012]\u0019leGMl[\u0005e\u0018\f\u0013I`(\u0019\u000e\u000e";
      f[18] = "\u001ado \u001cAPqysq\u0004*&m=\u001c\u0010\u0016lx+O";
      f[19] = "\u001c\u001aFhjW\u0015\u0016W`RlW+\u0001:)CNNL;+^";
      f[20] = "<JNI\u001a|5F_A\"G^{\u0005\u0016\u001azt\u0003XB\u001c(";
      f[21] = ",\u000e\rQq@~[\b\u000e@;\u0017[WO?\u0010r\u0016VM\"";
      f[22] = "\u0014)'\u001382F|\"L\tIP@}JrvD%0Kpk";
      f[23] = "'o~P\u0010du:{\u000f!'\u001c:$N^4yw%LC";
      f[24] = "L-B\u0004\u0001H\u001exG[0\u001cwx\u0018\u001aO\u0018\u00125\u0019\u0018R";
      f[25] = "\u0016j\u0002MP\u001fDmFwSoOi\u000b\u0005VSI5@\u000e2S\u0013<@\u0007\t\rE#Xw";
      f[26] = "brB\u0007\u0011D0'GX .Y'\u0018\u0019_\u0014<j\u0019\u001bB";
      f[27] = "wk)u\u001f-->')!(I:%(\u001fu/`p&C";
      f[28] = "M\u001e\n/U}D\u0012\u001b'mF\f/Lp\u0003oK\u0011I?\u0000r";
      f[29] = "qOG|\u0004\u0012xCVt<)\u0003~\f#\u0004\u00149\u0006Qw\u0002F";
      f[30] = "L\u000fdi\u00179\u001e\b S3I\u0016\u0005&=M\"\u001f\t75us\u0017\u0004/7IuKO$SO)U\u0004l5\u001fqN\t]";
      f[31] = "\u0010\u0005f^Y,BPc\u0001hv+P<@\u0017|N\u001d=B\n";
      f[32] = "\u0016\u001b\fYQ\u0007D\u001cHcwwL\u0011N\r\u000b\u001cE\u001d_\u00053";
      f[33] = "[\n\u0017s{5\t\rSIpE\u0005RH)ct\u0000\tR%\u0019x[WN3(}\u0000MBI";
      f[34] = "Q0\u00123%R\u00037V\t>\"\u000b:Pg\u007fI\u00026AoG\u0018\n;Ym{\u001eVpR\tyPLkKj+\u0012\tz+";
      f[35] = "\u00166\u0015/6u\u001f:\u0004'\u000eNu\u0007^p6s^\u007f\u0003$0!";
      f[36] = "RXo\u001b\"U\u0018MyHO#b\u001am\u0006\"\u0004^Px\u0010q";
      f[37] = "~\u001d\r\u001cY5,H\bChIEDZA\u0005\u007f=\u0019\u000eGW";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Z5.class.getClassLoader());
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
            var12 = f(955287854601918L, 0L);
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
            var23 = f(955287854601918L, 0L);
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
            var23 = f(955287854601918L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'g' && var8 != 'e' && var8 != 236 && var8 != 'G') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 238) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 248) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 236) {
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
         throw new RuntimeException("a/Z5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
