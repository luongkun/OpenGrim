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

public class ZK extends Z2<qM> {
   public static final ZK V;
   private static final long a = odd.LI(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[43];
   private static final String[] g = new String[43];

   private ZK(int var1, char var2, char var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new C7(
            a<"z">(3868, 8145935074235364731L ^ var4),
            List.of(
               new rr(a<"z">(29723, 5786052984653368945L ^ var4), new lR(b<"$">(-474058321237530747L, var4), null, false), false),
               new rr(a<"z">(23413, 6929470694183166224L ^ var4), new lR(b<"$">(-475870730282376127L, var4), null, false), false),
               new rr(
                  a<"z">(2148, 1033007478377361933L ^ var4),
                  new lR(b<"$">(-474499308253299718L, var4), a<"z">(21258, 2831819800933558638L ^ var4), true),
                  false
               ),
               new rr(a<"z">(996, 5236825030456064399L ^ var4), new lR(b<"$">(-474058321237530747L, var4), null, false), false),
               new rr(a<"z">(1742, 5128496791386963135L ^ var4), new lR(b<"$">(-475870730282376127L, var4), null, false), false),
               new rr(a<"z">(21300, 2823932355479234905L ^ var4), new lR(b<"$">(-474058321237530747L, var4), null, false), false),
               new rr(a<"z">(26471, 864987025229077766L ^ var4), new lR(b<"$">(-474058321237530747L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"z">(11221, 8648722492590526902L ^ var4), null),
               new Bn(a<"z">(25557, 3650709999136102839L ^ var4), null),
               new Bn(a<"z">(1249, 8426005505173110417L ^ var4), null),
               new Bn(a<"z">(22073, 7829877367170362449L ^ var4), null),
               new Bn(a<"z">(26625, 7927720514948059757L ^ var4), null),
               new Bn(a<"z">(13042, 4399688172555798676L ^ var4), null),
               new Bn(a<"z">(13306, 7687342413342149018L ^ var4), null),
               new Bn(a<"z">(22033, 6858593376399322239L ^ var4), null),
               new Bn(a<"z">(18883, 1026459854953706412L ^ var4), new lR(b<"$">(-474272583066767039L, var4), null, false))
            )
         ),
         qM.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 38269520751340L;
      return List.of(b<"$">(8624957951669676403L, var1));
   }

   public My l(qM var1, int var2) {
      long var3 = a ^ 114283893349765L;

      try {
         switch (var2) {
            case 0:
               return b<"L">(var1, 59681730590567476L, var3);
            case 1:
               return b<"L">(var1, 60062615717219537L, var3);
            case 2:
               return b<"L">(var1, 61267302055492699L, var3);
            case 3:
               return b<"L">(var1, 60779389238229269L, var3);
            case 4:
               return b<"L">(var1, 60440840921737668L, var3);
            case 5:
               return b<"L">(var1, 61672914121417779L, var3);
            case 6:
               return b<"L">(var1, 60515588198450652L, var3);
            default:
               throw b<"Ó">(this, var2, 60123266815645498L, var3);
         }
      } catch (Pl var5) {
         throw b<"I">(var5, 61337299968023017L, var3);
      }
   }

   public f3 P(qM var1, int var2) {
      long var3 = a ^ 24268843250659L;

      try {
         switch (var2) {
            case 0:
               return b<"L">(var1, 3368429575131305623L, var3);
            case 1:
               return b<"L">(var1, 3368297067345274371L, var3);
            case 2:
               return b<"L">(var1, 3365143199897570436L, var3);
            case 3:
               return b<"L">(var1, 3368171624138742430L, var3);
            case 4:
               return b<"L">(var1, 3365018778832698128L, var3);
            case 5:
               return b<"L">(var1, 3368377231818323255L, var3);
            case 6:
               return b<"L">(var1, 3365196855784020847L, var3);
            case 7:
               return b<"L">(var1, 3364811889295078143L, var3);
            case 8:
               return b<"L">(var1, 3364908501316476659L, var3);
            default:
               throw b<"Ó">(this, var2, 3364583419522527421L, var3);
         }
      } catch (Pl var5) {
         throw b<"I">(var5, 3368578246236534671L, var3);
      }
   }

   public qM r() {
      return new qM();
   }

   static {
      long var9 = a ^ 4583824828872L;
      long var10001 = var9 ^ 117111739633829L;
      int var11 = (int)((var9 ^ 117111739633829L) >>> 32);
      int var12 = (int)((var9 ^ 117111739633829L) << 32 >>> 48);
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
      String[] var7 = new String[18];
      int var5 = 0;
      String var4 = "¿Î\u009a¶Ã£×Ç7|~i\r!¸X£ª?k)\u000f÷\u0083\u0010òÇ2Ç*Né\u009fßñmè\u008cà\u0096\u008e \f\u0080\u009cm\u001c{»õÊ\u0011üÐ~\u001eÐ¤JpN\u000ecJÈ²\u008ex\u0012Øi Rf\u0010\u0001âÒQ\u008fg\u0095\u0080«/³W\u008akD¥ \u0015n¸\u000fg\u001eK!Ã¬aKÚ\u009eMýû*yið\u001eü\u0004q\u0001gÒ\u009fµ}«\u0010o\u0005Ì\u0080*ðUÞ\fw\u0090ºJQ/ã «láç\u0018\u008eoN¸\u0080\u001a\u0093P/\u0003\u008f\u00ad\u001e\f\u008bm\u008779`\u0014ÙWµÊ¼Q\u0018\r\u0014\u00927¸\u0093>÷1FÓ\u000fË\u007fÆ\u001dÁ\u0013~æÝ>Üð Õ^\u0083\rã\u0019¼\u0093õ\u0090HÛ\u0099÷+ëº¯É¤]\r1Õ\u0098Ý\u008f\u00969úv<\u0010Ñn?ó7z6\u0017~\u0093K1Ó\u0013\u0003\u0000\u0010-¤\u009aA\u0092e\u00ad«ë+\u0085\u0091Ò3s^\u0010\u007f\u000bS(\u0001\u0006OªöÞ^LsÌ\u0017é VC\u0001ÏÞj&i42xm\u001cÈÍ[Ø4Ýz\u00adNDóE§\u0095K²ÿ³º\u0010\u0080½ÝñëäÏçh³ß:µ¥þ¾\u0010Mê\u0097E\u0096£7ÕÒdéú\u009f:|ì\u0010k¨aE.æÈG×0a\u009c1\u0086\u0002\u0013";
      int var6 = "¿Î\u009a¶Ã£×Ç7|~i\r!¸X£ª?k)\u000f÷\u0083\u0010òÇ2Ç*Né\u009fßñmè\u008cà\u0096\u008e \f\u0080\u009cm\u001c{»õÊ\u0011üÐ~\u001eÐ¤JpN\u000ecJÈ²\u008ex\u0012Øi Rf\u0010\u0001âÒQ\u008fg\u0095\u0080«/³W\u008akD¥ \u0015n¸\u000fg\u001eK!Ã¬aKÚ\u009eMýû*yið\u001eü\u0004q\u0001gÒ\u009fµ}«\u0010o\u0005Ì\u0080*ðUÞ\fw\u0090ºJQ/ã «láç\u0018\u008eoN¸\u0080\u001a\u0093P/\u0003\u008f\u00ad\u001e\f\u008bm\u008779`\u0014ÙWµÊ¼Q\u0018\r\u0014\u00927¸\u0093>÷1FÓ\u000fË\u007fÆ\u001dÁ\u0013~æÝ>Üð Õ^\u0083\rã\u0019¼\u0093õ\u0090HÛ\u0099÷+ëº¯É¤]\r1Õ\u0098Ý\u008f\u00969úv<\u0010Ñn?ó7z6\u0017~\u0093K1Ó\u0013\u0003\u0000\u0010-¤\u009aA\u0092e\u00ad«ë+\u0085\u0091Ò3s^\u0010\u007f\u000bS(\u0001\u0006OªöÞ^LsÌ\u0017é VC\u0001ÏÞj&i42xm\u001cÈÍ[Ø4Ýz\u00adNDóE§\u0095K²ÿ³º\u0010\u0080½ÝñëäÏçh³ß:µ¥þ¾\u0010Mê\u0097E\u0096£7ÕÒdéú\u009f:|ì\u0010k¨aE.æÈG×0a\u009c1\u0086\u0002\u0013"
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
                     V = new ZK(var11, (char)var12, (char)var13);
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

                  var4 = "\u001fbDF\u001f\u0012Úêg#|lâkóÃ\u001d\u001c\u0082(ækè' (\u0080\u000bMëQx%ÔP\u008dþÓ\u0096EÚáJ±\u0087 x\u0086ÅÎVÍaõe©Þ";
                  var6 = "\u001fbDF\u001f\u0012Úêg#|lâkóÃ\u001d\u001c\u0082(ækè' (\u0080\u000bMëQx%ÔP\u008dþÓ\u0096EÚáJ±\u0087 x\u0086ÅÎVÍaõe©Þ".length();
                  var3 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17165;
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
         throw new RuntimeException("a/ZK", var11);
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
         throw new RuntimeException("a/ZK" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 37;
         case 1 -> 52;
         case 2 -> 36;
         case 3 -> 58;
         case 4 -> 47;
         case 5 -> 31;
         case 6 -> 55;
         case 7 -> 16;
         case 8 -> 18;
         case 9 -> 6;
         case 10 -> 53;
         case 11 -> 27;
         case 12 -> 22;
         case 13 -> 13;
         case 14 -> 57;
         case 15 -> 34;
         case 16 -> 32;
         case 17 -> 15;
         case 18 -> 46;
         case 19 -> 60;
         case 20 -> 39;
         case 21 -> 51;
         case 22 -> 4;
         case 23 -> 44;
         case 24 -> 21;
         case 25 -> 56;
         case 26 -> 0;
         case 27 -> 20;
         case 28 -> 14;
         case 29 -> 43;
         case 30 -> 19;
         case 31 -> 7;
         case 32 -> 8;
         case 33 -> 24;
         case 34 -> 5;
         case 35 -> 17;
         case 36 -> 45;
         case 37 -> 42;
         case 38 -> 26;
         case 39 -> 59;
         case 40 -> 30;
         case 41 -> 61;
         case 42 -> 25;
         case 43 -> 2;
         case 44 -> 48;
         case 45 -> 62;
         case 46 -> 3;
         case 47 -> 40;
         case 48 -> 28;
         case 49 -> 41;
         case 50 -> 23;
         case 51 -> 50;
         case 52 -> 10;
         case 53 -> 63;
         case 54 -> 49;
         case 55 -> 11;
         case 56 -> 9;
         case 57 -> 33;
         case 58 -> 12;
         case 59 -> 38;
         case 60 -> 29;
         case 61 -> 35;
         case 62 -> 54;
         default -> 1;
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
      f[0] = "{K\u0004Z";
      f[1] = ":UC\u001b";
      f[2] = "o^\u0014\n";
      f[3] = "'DS\\";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "}\u001bm.&tv\u0014|aAvs\u001fc\u0000}lX\u001cY }vs\t^7k}g\u000er f";
      f[6] = ":Oiv";
      f[7] = "jU?G";
      f[8] = "4dP>";
      f[9] = "_\n\u007f.";
      f[10] = "=O!?";
      f[11] = "ACcF";
      f[12] = "UEg[";
      f[13] = "jZ\u0001^";
      f[14] = "$\u0016\u0003g";
      f[15] = "9{p5 z2tazAt9\u007fe ";
      f[16] = "\u0015{\u0000\u0000MFGv[\u001d<u+wZ\f\u0006OQ\u007fV\u0001\u0003";
      f[17] = "}^\u0013xcY~\u001f\u0017\u0018|\u0015\u001a[Lhs\u001ez\u0007\u0016(c";
      f[18] = "\u0013x\bPr2Re\u0000]\r\u0016)/\rMd*Q.\f\noI\u0015.K\u000eb/QrOU\r";
      f[19] = "z3'K&)(>|VW\u0004D?}Gm >7qJh";
      f[20] = "/jhUB\u0004,+l5]nHo=\u000e_\u00029ol\u0005P";
      f[21] = "XQLUs\u007f\n\\\u0017H\u0002R\u0019lERk(\u0002\u0016M^f-";
      f[22] = "3\u000bV\u0001csa\u0006\r\u001c\u0012f\r\u0007\f\r(zw\u000f\u0000\u0000-";
      f[23] = "\fEA\u000f$\u0012\u000f\u0004Eo;Wk\u0010GS6J\u0005H\u0013\u0000{";
      f[24] = "R\")\nr \u0013?!\u0007\r:hu,\u0017d8\u0010t-Po[TtjTb=\u0010(n\u000f\r";
      f[25] = "X5\u001dY!A\u0007d\t_P\u0013fj\u001a]2\r[5KI4";
      f[26] = "K2%Af\u007f\u0014c1G\u0017\u0001um\"Eu3H2sQs";
      f[27] = "uWa}\r\u000ev\u0016e\u001d\u0012n\u0012R4&\u0010\bcRe-\u001f";
      f[28] = "\u0019uNpmvXhF}\u0012U#\u007f\u000b)rb\u001e|J-\u00127_b^tj6^%U\u0017-v\u0019$\u000fjb}\u001b~7";
      f[29] = "dO{\u001c'E;\u001eo\u001aV2Z\u0010|\u00184\tgO-\f2";
      f[30] = "Ul3 m2\u0007ah=\u001c\u0018khj5c%\u000b40us";
      f[31] = "k\u000b?\u0018\nEhJ;x\u0015?\f\u000ejC\u0017C}\u000e;H\u0018";
      f[32] = "7\u0001\u0003\u0006]#hP\u0017\u0000,g\t^\u0004\u0002No4\u0001U\u0016H";
      f[33] = "wm!%%i%`z8T}Ia{)n`3iw$k";
      f[34] = "\u0011\u000b`\u0017[x\u0012JdwD8v\u000b\"L\f>\u001c\u0006?\u001b^";
      f[35] = "\u0019]y\u000bfdX@q\u0006\u0019v#\r1Rp{\u001c\u0001~\u0017v\u001f\u001e\u0001>\u0005} \u0012N{\u0003\u0019";
      f[36] = "3V\u0019U*\u0019rK\u0011XU\u0006\t\\\\\f5\r4_\u001d\bUXuA\tQ-Yt\u0006\u00022j\u0001gU\u0005\t/\u00016^`";
      f[37] = "3\u000eG\u0015\u001d@a\u0003\u001c\blB\r\u0002\u001d\u0019VIw\n\u0011\u0014S";
      f[38] = "\u0018RV?\u0005 J_\r\"t\u001c&^\f3N)\\V\u0000>K";
      f[39] = "\u001588G\tvG5cZxz+4bKB\u007fQ<nFG";
      f[40] = "\u001az-bMv\u0019;)\u0002R(}\u007fx9Pp\f\u007f)2_";
      f[41] = "\u000e+acmpN(yf\u0007M>\u007fw\u007fi\u007f[?tgl";
      f[42] = "\u001a\nU/]\"[\u0017]\"\"# \u0000\u0010vB6\u001d\u0003Qr\"";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, ZK.class.getClassLoader());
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
            var12 = f(1108084476779068L, 0L);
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
            var23 = f(1108084476779068L, 0L);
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
            var23 = f(1108084476779068L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'L' && var8 != 'E' && var8 != '$' && var8 != 213) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 211) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'I') {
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
            } else if (var8 == 'E') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == '$') {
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
         throw new RuntimeException("a/ZK" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
