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

public class ZQ extends Z2<qs> {
   public static final ZQ J;
   private static final long a = odd.US(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[41];
   private static final String[] g = new String[41];

   private ZQ(int var1, byte var2, int var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ a;
      super(
         new C7(
            a<"o">(18087, 2861903619111127606L ^ var4),
            List.of(
               new rr(a<"o">(9769, 4128495149026372262L ^ var4), new lR(b<"l">(1260513278530793848L, var4), null, false), false),
               new rr(a<"o">(14222, 7012202150937328414L ^ var4), new lR(b<"l">(1260513278530793848L, var4), null, false), false),
               new rr(a<"o">(4865, 7799054095777587102L ^ var4), new lR(b<"l">(1260554883397115824L, var4), null, false), false),
               new rr(a<"o">(8335, 6709576961322839060L ^ var4), new lR(b<"l">(1260513278530793848L, var4), null, false), false),
               new rr(a<"o">(30303, 8385461706455595723L ^ var4), new lR(b<"l">(1260823795005285474L, var4), null, false), false),
               new rr(a<"o">(21916, 6446649582406768910L ^ var4), new lR(b<"l">(1260513278530793848L, var4), null, false), false),
               new rr(a<"o">(13359, 7700815575398480056L ^ var4), new lR(b<"l">(1260823795005285474L, var4), null, false), false),
               new rr(a<"o">(17480, 2843577866506307782L ^ var4), new lR(b<"l">(1260513278530793848L, var4), null, false), false),
               new rr(a<"o">(30289, 3168563454958090973L ^ var4), new lR(b<"l">(1260823795005285474L, var4), null, false), false),
               new rr(a<"o">(21766, 5672015788231924123L ^ var4), new lR(b<"l">(1260823795005285474L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"o">(22193, 2666809783780153903L ^ var4), null),
               new Bn(a<"o">(6564, 2092427195159172408L ^ var4), null),
               new Bn(a<"o">(20094, 7546646588726575844L ^ var4), null),
               new Bn(a<"o">(25455, 2985451039622574070L ^ var4), null),
               new Bn(a<"o">(343, 841982752505417153L ^ var4), null),
               new Bn(a<"o">(11169, 1394419335360309042L ^ var4), null),
               new Bn(a<"o">(9609, 1256140189748324636L ^ var4), null),
               new Bn(a<"o">(7914, 5779126283458630258L ^ var4), null)
            )
         ),
         qs.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My Y(qs var1, int var2) {
      long var3 = a ^ 109699808321677L;

      try {
         switch (var2) {
            case 0:
               return b<"w">(var1, 2639384993112988978L, var3);
            case 1:
               return b<"w">(var1, 2643448207857149942L, var3);
            case 2:
               return b<"w">(var1, 2642552800388458897L, var3);
            case 3:
               return b<"w">(var1, 2639422686764584950L, var3);
            case 4:
               return b<"w">(var1, 2639776584155003944L, var3);
            case 5:
               return b<"w">(var1, 2643012833967282621L, var3);
            case 6:
               return b<"w">(var1, 2643207818871922270L, var3);
            case 7:
               return b<"w">(var1, 2639174783287114909L, var3);
            case 8:
               return b<"w">(var1, 2642937442803424829L, var3);
            case 9:
               return b<"w">(var1, 2642347035028378927L, var3);
            default:
               throw b<"O">(this, var2, 2643266321095031955L, var3);
         }
      } catch (Pl var5) {
         throw b<"æ">(var5, 2639201902057727124L, var3);
      }
   }

   public f3 u(qs var1, int var2) {
      long var3 = a ^ 73712018635113L;

      try {
         switch (var2) {
            case 0:
               return b<"w">(var1, -194805679866304566L, var3);
            case 1:
               return b<"w">(var1, -196593125508079641L, var3);
            case 2:
               return b<"w">(var1, -195832998671130001L, var3);
            case 3:
               return b<"w">(var1, -196656293625463451L, var3);
            case 4:
               return b<"w">(var1, -195565149698064286L, var3);
            case 5:
               return b<"w">(var1, -196495492792143988L, var3);
            case 6:
               return b<"w">(var1, -195697958657953741L, var3);
            case 7:
               return b<"w">(var1, -195540900581157325L, var3);
            default:
               throw b<"O">(this, var2, -195650023059154410L, var3);
         }
      } catch (Pl var5) {
         throw b<"æ">(var5, -196903933076341392L, var3);
      }
   }

   public qs s() {
      return new qs();
   }

   static {
      long var9 = a ^ 34388891733747L;
      long var10001 = var9 ^ 46410215530379L;
      int var11 = (int)((var9 ^ 46410215530379L) >>> 32);
      int var12 = (int)((var9 ^ 46410215530379L) << 32 >>> 56);
      int var13 = (int)(var10001 << 40 >>> 40);
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[19];
      int var5 = 0;
      String var4 = ")Z2©á£*µÞ\u009b©~Y.*å\u0010<Å!\u00867T5ñ\u008f5â\u001eÜû\u008c\u0016 Ij\\È\u0012\u0095êÒz]\u0015ùBFâë\u0090k½\u0098V%\u0012´P¸OÔ\u0091®\u008c\u0090\u0010@VõÃ±}Ó\u001eXw\u0090Ýñ\u000bÿ\u0003\u0018ÂNv1Àãe\u0014\r=\u008a\nVP{&\u0087\u001c)fw`5F\u0010\u001d>Àxº\u00ad ¤\bå¦\n»\u001dÞø\u0010°\u0010,]Ñ\u0014½ÎÈLÎ9ãâ\u0096T\u0018[\u00918*Z\u009fG\u008a\u0098¾Ë,·\u0012<(ÿ|@A6~aÊ\u0018B\u00adÁ\u0081Õ;×ÙÃ5ü\u0091=\u0099M\u000f\"µ\u00ad×¹\u0088Ve\u0018z4ã»Y3ýR~#~\u000fNFb[\u009eÌèl¥\u001cY©\u0010Í\u009bl\u007f\u0003\u0084\u001a5¥\u0099\u001bk¸»Ä\u0016\u0018¾ T2Pµ.]Db\u0012ò®\u001cÉ\u0088\u0096ÎÜývI+\u008f\u0010à\u0005\u0085\u0089fñ\u008bÛ%N?áÞØ«a jOÓá\u0006du]g\u0001¨¨3\u0013\u0084®!\u009fT4|\u009d\u007f£p\u0019\u0011ô å7G\u0010\u0096Qâ\u0019Ë-Í¯*m\u00818ºVJ\u0007\u0010¶R1¯\u0082\u009e\u001a\u0003Õßj9ÄP\u001d°\u0010\u009a`][À\u0083©\u008bC}e\u0004ü8Úy";
      int var6 = ")Z2©á£*µÞ\u009b©~Y.*å\u0010<Å!\u00867T5ñ\u008f5â\u001eÜû\u008c\u0016 Ij\\È\u0012\u0095êÒz]\u0015ùBFâë\u0090k½\u0098V%\u0012´P¸OÔ\u0091®\u008c\u0090\u0010@VõÃ±}Ó\u001eXw\u0090Ýñ\u000bÿ\u0003\u0018ÂNv1Àãe\u0014\r=\u008a\nVP{&\u0087\u001c)fw`5F\u0010\u001d>Àxº\u00ad ¤\bå¦\n»\u001dÞø\u0010°\u0010,]Ñ\u0014½ÎÈLÎ9ãâ\u0096T\u0018[\u00918*Z\u009fG\u008a\u0098¾Ë,·\u0012<(ÿ|@A6~aÊ\u0018B\u00adÁ\u0081Õ;×ÙÃ5ü\u0091=\u0099M\u000f\"µ\u00ad×¹\u0088Ve\u0018z4ã»Y3ýR~#~\u000fNFb[\u009eÌèl¥\u001cY©\u0010Í\u009bl\u007f\u0003\u0084\u001a5¥\u0099\u001bk¸»Ä\u0016\u0018¾ T2Pµ.]Db\u0012ò®\u001cÉ\u0088\u0096ÎÜývI+\u008f\u0010à\u0005\u0085\u0089fñ\u008bÛ%N?áÞØ«a jOÓá\u0006du]g\u0001¨¨3\u0013\u0084®!\u009fT4|\u009d\u007f£p\u0019\u0011ô å7G\u0010\u0096Qâ\u0019Ë-Í¯*m\u00818ºVJ\u0007\u0010¶R1¯\u0082\u009e\u001a\u0003Õßj9ÄP\u001d°\u0010\u009a`][À\u0083©\u008bC}e\u0004ü8Úy"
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
                     J = new ZQ(var11, (byte)var12, var13);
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

                  var4 = "Æ\"`zÙ\u009b\u008f²M\u007fÃ<ú\u0016©\u008c\u0010\u001a\tÔùº×\r\u008d\u008c±H\u007f\u0002u$Ó";
                  var6 = "Æ\"`zÙ\u009b\u008f²M\u007fÃ<ú\u0016©\u008c\u0010\u001a\tÔùº×\r\u008d\u008c±H\u007f\u0002u$Ó".length();
                  var3 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24038;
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
         throw new RuntimeException("a/ZQ", var11);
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
         throw new RuntimeException("a/ZQ" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 1 -> 13;
         case 2 -> 3;
         case 3 -> 39;
         case 4 -> 16;
         case 5 -> 63;
         case 6 -> 36;
         case 7 -> 44;
         case 8 -> 32;
         case 9 -> 1;
         case 10 -> 45;
         case 11 -> 31;
         case 12 -> 29;
         case 13 -> 51;
         case 14 -> 30;
         case 15 -> 21;
         case 16 -> 33;
         case 17 -> 37;
         case 18 -> 56;
         case 19 -> 55;
         case 20 -> 6;
         case 21 -> 52;
         case 22 -> 10;
         case 23 -> 61;
         case 24 -> 35;
         case 25 -> 34;
         case 26 -> 5;
         case 27 -> 20;
         case 28 -> 57;
         case 29 -> 22;
         case 30 -> 28;
         case 31 -> 60;
         case 32 -> 42;
         case 33 -> 25;
         case 34 -> 12;
         case 35 -> 14;
         case 36 -> 38;
         case 37 -> 15;
         case 38 -> 48;
         case 39 -> 0;
         case 40 -> 19;
         case 41 -> 7;
         case 42 -> 11;
         case 43 -> 41;
         case 44 -> 17;
         case 45 -> 50;
         case 46 -> 46;
         case 47 -> 53;
         case 48 -> 26;
         case 49 -> 59;
         case 50 -> 54;
         case 51 -> 40;
         case 52 -> 8;
         case 53 -> 27;
         case 54 -> 4;
         case 55 -> 23;
         case 56 -> 2;
         case 57 -> 43;
         case 58 -> 9;
         case 59 -> 49;
         case 60 -> 62;
         case 61 -> 47;
         case 62 -> 18;
         default -> 58;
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
      f[0] = "*\u0004{R";
      f[1] = "J\t\u0001g";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "uk\u0004:";
      f[4] = "l|O\u000b";
      f[5] = "\u001f\u001fOM";
      f[6] = "0/Te";
      f[7] = "Ax+o";
      f[8] = "1XG^";
      f[9] = "\u000f#\bBq\u0018\u0004,\u0019\r\u0016\u001a\u0001'\u0006l*\u0000*$<L*\u001a\u00011;[<\u0011\u00156\u0017L1";
      f[10] = "H\u0010g\u0010";
      f[11] = "JoB1";
      f[12] = "\u0012\u0007~D";
      f[13] = "Qu~\u001aE%ZzoU$+Qqk\u000f";
      f[14] = "z\u000ei2H\u001f|\u0015dX'u=\u0017s#FJ#TkXO\u000e8\bw6\u0013I|\u0010\u0016b\u0017\u000e|\ri$\u0011Nxk";
      f[15] = "X\u000f\u001d\b\u001d~FL\u0005sjp%OACB>\u0014\t\u0001\f\u001c";
      f[16] = "\u001c\u001aC\u000b\u001bvQBF\u000f&E#CJ\b^ \u001cOD\u0006J";
      f[17] = ":]PKZ6$\u001eH0-[G\u001d\n\r\u0015m9XV\t\u0010";
      f[18] = ",jUK\u0016N*qX!I$/tRBIJs3\u0016Z(\u001ay6G\u001f\u0016T\u007fs\u0014!";
      f[19] = "\u0017\u0013BX\\+ZKG\\a\u0006(JK[\u0019}\u0017FEU\r";
      f[20] = "\u007f\u0017v]\u001f62OsY\"\u001b?~ [H#{A,UF7";
      f[21] = "\"@L,mio\u0018I(P|\u001d\u0019E/(?\"\u0015K!<";
      f[22] = "d-v\bi[znns\u001e9\u0019lm\u0001eT!6/\u0017c";
      f[23] = "6kZrT;((B\t#8K+\u00069\u000b{zmFvU";
      f[24] = "U\u001c&\u0005Z\u001f\u0006\u0001v\r5\u001aoW;\u0007[\u001a\u0005\u0004&WS";
      f[25] = "/?P)\u000ev|\"\u0000!a_\u0015tM+\u000fs\u007f'P{\u0007";
      f[26] = "\u0005JV!Hk\u0003Q[K)\u0001\u0006TQ(\u0017oZ\u0013\u00150v?P\u0016DuHqVS\u0017K";
      f[27] = "b\u0010T\u0002\u000eY/HQ\u00063s]E\u000b[\\Kl\u0003K\u0014\u0002";
      f[28] = "b\u001c]@Z\r|_E;-Y\u001f]FIV\u0002'\u0007\u0004_P";
      f[29] = "\u0019AK\u00131dJ\\\u001b\u001b^w#\nV\u00110aIYKA8";
      f[30] = "\u00177\f82=Zo\t<\u000f)(n\u0005;wk\u0017b\u000b5c";
      f[31] = "\nyLLd\u0003\fbA&'iM`V]jVS#N&c\u0012H\u007fRH?U\fg3\u0016`\rA`R\\9\u000eR\u001c";
      f[32] = "H\u0000\u000eWIYN\u001b\u0003=\u001e3O\f\tW\u0007\u000fM\u0018AGw\u000e\u001b\u001d\u001bMK\f\u000fU\u000b=";
      f[33] = "-#eO@J3`}47OPb~FLEh8<PJ";
      f[34] = "k{i\u001b_9u8q`(I\u0016:r\u0012S6.`0\u0004U";
      f[35] = "\u001f\u00026K@\"\u0019\u0019;!\u0005HX\u001b,ZNwFX4!";
      f[36] = "\"c'FFyo;\"B{{\u001d:.E\u0003/\"6 K\u0017";
      f[37] = "8\u0007\u001b8z}&D\u0003C\r3EF\u00001vr}\u001cB'p";
      f[38] = "\u000b*s*BwFrv.\u007fK4sz)\u0007!\u000b\u007ft'\u0013";
      f[39] = "IN{+\u001bq\u0004\u0016~/&}v\u0017r(^'I\u001b|&J";
      f[40] = "sqD[*Vm2\\ ]\u0005\u000e1\u0018\u0010u\u0016?wX_+";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, ZQ.class.getClassLoader());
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
            var12 = f(931925089620224L, 0L);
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
            var23 = f(931925089620224L, 0L);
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
            var23 = f(931925089620224L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'w' && var8 != 'W' && var8 != 'l' && var8 != 229) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'O') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 230) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'w') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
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
         throw new RuntimeException("a/ZQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
