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

public class kE extends Z2<qU> {
   public static final kE H;
   private static final long a = odd.NU(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[39];
   private static final String[] g = new String[39];

   private kE(int var1, short var2, char var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new C7(
            a<"p">(30293, 1849584887339330056L ^ var4),
            List.of(
               new rr(
                  a<"p">(8475, 515484718621556046L ^ var4),
                  new lR(b<"B">(-7085448494576893293L, var4), a<"p">(25943, 8440079098359691525L ^ var4), false),
                  false
               ),
               new rr(a<"p">(1543, 1688562832259242583L ^ var4), new lR(b<"B">(-7087095759174481937L, var4), null, false), false),
               new rr(a<"p">(6091, 1166640706770226067L ^ var4), new lR(b<"B">(-7086760500537823770L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"p">(27544, 797426054136281028L ^ var4), null),
               new Bn(a<"p">(17965, 6561655715156892281L ^ var4), null),
               new Bn(a<"p">(8713, 8570811449205784152L ^ var4), null),
               new Bn(a<"p">(29021, 742990628590726410L ^ var4), null),
               new Bn(a<"p">(12906, 4244749041461063217L ^ var4), null),
               new Bn(a<"p">(13430, 3000096059225565224L ^ var4), null),
               new Bn(a<"p">(9042, 8088232255975587585L ^ var4), null),
               new Bn(a<"p">(6504, 7056628532847723825L ^ var4), null),
               new Bn(a<"p">(2278, 5621784476355876028L ^ var4), new lR(b<"B">(-7087095759174481937L, var4), null, false)),
               new Bn(a<"p">(11066, 330124075442370405L ^ var4), null)
            )
         ),
         qU.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 36260583450244L;
      return List.of(b<"B">(8628116253718641545L, var1));
   }

   public My x(qU var1, int var2) {
      long var3 = a ^ 14167327977412L;

      try {
         switch (var2) {
            case 0:
               return b<"ð">(var1, 9150851308809599322L, var3);
            case 1:
               return b<"ð">(var1, 9150745322457873384L, var3);
            case 2:
               return b<"ð">(var1, 9147317446764453499L, var3);
            default:
               throw b<"P">(this, var2, 9150294271563083373L, var3);
         }
      } catch (Pl var5) {
         throw b<"Î">(var5, 9146939146728215030L, var3);
      }
   }

   public f3 b(qU var1, int var2) {
      long var3 = a ^ 72343388316522L;

      try {
         switch (var2) {
            case 0:
               return b<"ð">(var1, 3626265870772186054L, var3);
            case 1:
               return b<"ð">(var1, 3629563177240427317L, var3);
            case 2:
               return b<"ð">(var1, 3626035211832493070L, var3);
            case 3:
               return b<"ð">(var1, 3625805716797738125L, var3);
            case 4:
               return b<"ð">(var1, 3625680824516099308L, var3);
            case 5:
               return b<"ð">(var1, 3629436721130875006L, var3);
            case 6:
               return b<"ð">(var1, 3629500780656332988L, var3);
            case 7:
               return b<"ð">(var1, 3625469907100428295L, var3);
            case 8:
               return b<"ð">(var1, 3626162539537800820L, var3);
            case 9:
               return b<"ð">(var1, 3625628646510232047L, var3);
            default:
               throw b<"P">(this, var2, 3625954881108847699L, var3);
         }
      } catch (Pl var5) {
         throw b<"Î">(var5, 3629401681846000984L, var3);
      }
   }

   public qU m() {
      return new qU();
   }

   static {
      long var9 = a ^ 119533123919823L;
      long var10001 = var9 ^ 125413609849453L;
      int var11 = (int)((var9 ^ 125413609849453L) >>> 32);
      int var12 = (int)((var9 ^ 125413609849453L) << 32 >>> 48);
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
      String[] var7 = new String[15];
      int var5 = 0;
      String var4 = "æ,²\u0083\u0098cA\nsnz«\u0013% ¼\u0080l\u0007\u0019%\u0082Î\u001f=ÿüÑR\u0014 æ\u0018Yc,\u009e\b\u001cX·í\u0096\u0087\u0007\u0082^\u0088k«\u00adîÍë\u009b\u0004z ½\u0087O\u008dà[Ñ\u0010\u0087¯\u009d\u00adÈ\u0094T\u009f\u008e\u0080\u007fZõN\u0082<Qo^ÂP\u0088\u008cæ\u0010C{H3®¤$/ãCIÞãI\u0092\u0084\u0018¹n¸Æs§K\u0095t;r¿\u0007kr\u0088\u009e;\u008e\u0011Á'×\u0013\u0010\u000b\u0016\u00adÿo\u0092Ï¦\u000e³\u0097\u0011C\u0098µ=\u0010C]n\rm\nÒÙã\u0091?ø\u009dV*ò\u0018òA\u0017°fÒp+Ä\u0016\u007f\u00adª\u008fñYÖúY\u001b\u0013,íÊ m\r÷ïC;\u001d\u0080\\£<\u0094\u001e\u009d©¶Úê\u0010»§`@ú\u008fw¡³ÖÿÓD\u0018±\u001e\u001ao\u0013%\u009fÑd×\u000bR`\u008f\u0010Rt%\u0093²ò$\u0097ð\u00108ï5Q\nüé\u0086?» H|\u0080»i\u0010\u001b^!\u001dÃ\u008c\u007f[ÂÐ§Ê]i;k\u0010Ïç[Æ\rCÁ»$õ´\u0097SÈqÓ";
      int var6 = "æ,²\u0083\u0098cA\nsnz«\u0013% ¼\u0080l\u0007\u0019%\u0082Î\u001f=ÿüÑR\u0014 æ\u0018Yc,\u009e\b\u001cX·í\u0096\u0087\u0007\u0082^\u0088k«\u00adîÍë\u009b\u0004z ½\u0087O\u008dà[Ñ\u0010\u0087¯\u009d\u00adÈ\u0094T\u009f\u008e\u0080\u007fZõN\u0082<Qo^ÂP\u0088\u008cæ\u0010C{H3®¤$/ãCIÞãI\u0092\u0084\u0018¹n¸Æs§K\u0095t;r¿\u0007kr\u0088\u009e;\u008e\u0011Á'×\u0013\u0010\u000b\u0016\u00adÿo\u0092Ï¦\u000e³\u0097\u0011C\u0098µ=\u0010C]n\rm\nÒÙã\u0091?ø\u009dV*ò\u0018òA\u0017°fÒp+Ä\u0016\u007f\u00adª\u008fñYÖúY\u001b\u0013,íÊ m\r÷ïC;\u001d\u0080\\£<\u0094\u001e\u009d©¶Úê\u0010»§`@ú\u008fw¡³ÖÿÓD\u0018±\u001e\u001ao\u0013%\u009fÑd×\u000bR`\u008f\u0010Rt%\u0093²ò$\u0097ð\u00108ï5Q\nüé\u0086?» H|\u0080»i\u0010\u001b^!\u001dÃ\u008c\u007f[ÂÐ§Ê]i;k\u0010Ïç[Æ\rCÁ»$õ´\u0097SÈqÓ"
         .length();
      char var3 = ' ';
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
                     H = new kE(var11, (short)var12, (char)var13);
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

                  var4 = "'\u001b¤ød\r¥ \u009dù\u008dà4Û1\u0089~\u001a[\u0087ðK\r² \u0094gy\u0082\u0012¦Ó\u0091`çj\u001aÅÌ®8\u007f±j\u0011U3×ñõr~\u0097\u009c\"Þ\\";
                  var6 = "'\u001b¤ød\r¥ \u009dù\u008dà4Û1\u0089~\u001a[\u0087ðK\r² \u0094gy\u0082\u0012¦Ó\u0091`çj\u001aÅÌ®8\u007f±j\u0011U3×ñõr~\u0097\u009c\"Þ\\"
                     .length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16891;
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
         throw new RuntimeException("a/kE", var11);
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
         throw new RuntimeException("a/kE" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 1 -> 51;
         case 2 -> 36;
         case 3 -> 26;
         case 4 -> 46;
         case 5 -> 63;
         case 6 -> 10;
         case 7 -> 29;
         case 8 -> 1;
         case 9 -> 54;
         case 10 -> 39;
         case 11 -> 52;
         case 12 -> 27;
         case 13 -> 30;
         case 14 -> 34;
         case 15 -> 48;
         case 16 -> 20;
         case 17 -> 59;
         case 18 -> 16;
         case 19 -> 47;
         case 20 -> 33;
         case 21 -> 53;
         case 22 -> 22;
         case 23 -> 23;
         case 24 -> 13;
         case 25 -> 35;
         case 26 -> 24;
         case 27 -> 58;
         case 28 -> 12;
         case 29 -> 57;
         case 30 -> 56;
         case 31 -> 8;
         case 32 -> 7;
         case 33 -> 49;
         case 34 -> 0;
         case 35 -> 44;
         case 36 -> 43;
         case 37 -> 11;
         case 38 -> 38;
         case 39 -> 28;
         case 40 -> 19;
         case 41 -> 32;
         case 42 -> 17;
         case 43 -> 50;
         case 44 -> 15;
         case 45 -> 2;
         case 46 -> 3;
         case 47 -> 21;
         case 48 -> 40;
         case 49 -> 62;
         case 50 -> 55;
         case 51 -> 41;
         case 52 -> 25;
         case 53 -> 45;
         case 54 -> 37;
         case 55 -> 5;
         case 56 -> 6;
         case 57 -> 60;
         case 58 -> 61;
         case 59 -> 9;
         case 60 -> 31;
         case 61 -> 4;
         case 62 -> 42;
         default -> 18;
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
      f[0] = "\u00139u}";
      f[1] = "J\u0005,*";
      f[2] = "{\u0015l\u0015";
      f[3] = "\n^Q\u0004";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "8]\u00006";
      f[6] = "U\u0006\u001b\u0012";
      f[7] = "_#?\f";
      f[8] = "\t'\u000b ";
      f[9] = "IV:\u001cK(BY+S,*GR42\u00100lQ\u000e\u0012\u0010*GD\t\u0005\u0006!SC%\u0012\u000b";
      f[10] = "\u0007<\u000bH";
      f[11] = "uC\u001c\u0012";
      f[12] = "\u001fFlg";
      f[13] = "1\u0011\f}";
      f[14] = "\u000b\u000f%s";
      f[15] = "3<x@dx83i\u000f\u0005v38mU";
      f[16] = "\u0012jVe[\u000bH,_\u00029j\u0013jU8\u0002\u0007Ao\\~fTO.\u000e8\u0003V\u00110M\u0002";
      f[17] = "E\u001cr\u001a$3H\u001d2S\\\u0016yL,M1\"C\u0010rDb";
      f[18] = "\u0016*-ZKu\u0014itbcelmp\u0010P0\u000fkw][";
      f[19] = "\u001b\b}\nX|_\u001eo\u001b3n\"H{\u0005C|I\fm\u0017R";
      f[20] = "$\fKZs\u0013)\r\u000b\u0013\u000b\u0011\u0018\\\u0015\rf\u0002\"\u0000K\u00045";
      f[21] = ";-Z*`Lls\n)\u0004S\u0001sS%fI`$\rue";
      f[22] = "\fk0!\u0019\u0007\u000e(i\u00191\u0011v.r$\u0016\u0011Jabf\u000f";
      f[23] = "\u001ec\u001b\u000biPD%\u0012l>1^!AT+J\\b\u0018lo\tCa\u001b\u0001=\fJ'\u007fPnK\u001a9D\u0002-HA[";
      f[24] = "-!Mo(\u0001/b\u0014W\u0000:Wk\u000b<0\u0019:g\u0011l+";
      f[25] = "\u001aXT'lJ\u0017Y\u0014n\u0014q&\b\npy[\u001cTTy*";
      f[26] = "hcM\n7\u001a2%Dmo{(!\u0017Uu\u0000*bNm";
      f[27] = "<\u001csfM|1\u001d3/5G\u007fq~8RjjK\"f[9";
      f[28] = "(\u000b\u0012e\u0006`%\nR,~c\u0014[L2\u0013q.\u0007\u0012;@";
      f[29] = "O\u0006\u0004\u0003\u00176B\u0007DJo\"sVZT\u0002'I\n\u0004]Q";
      f[30] = "O\u0004T[kB\u000b\u0012FJ\u0000FvDRTpB\u001d\u0000DFa";
      f[31] = " O\u000bt\u0016\u0005z\t\u0002\u0013Jd!O\b)O\tsJ\u0001o+Z}\u000bS)NX#\u0015\u0010\u0013";
      f[32] = " QSV\u0005\tz\u0017Z1Qh%RIO\u0005\u000b!VEK8W!\u0017I\f[S%\u001bM1";
      f[33] = "e:\u001anXoh;Z' EYjD9M~c6\u001a0\u001e";
      f[34] = "sJ#A5\u0014q\tzy\u001d\f\t\rs\u001e'\u00053Q-\u0017t";
      f[35] = "tg6\u000b&TyfvB^NH7h\\3Erk6U`";
      f[36] = "\u0001\u0011)!o6[W F\"WASs~-,C\u0010*Fio\\\u0013)+;jUUMw/jEFpw/.A)";
      f[37] = "5N^\u0006QFqXL\u0017:g\f\u000eX\tJFgJN\u001b[";
      f[38] = "\t\u0019!I@\u0001\u0004\u0018a\u00008=5Eq\u001bC@EHt\u001a\u0004";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kE.class.getClassLoader());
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
            var12 = f(1055566979037500L, 0L);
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
            var23 = f(1055566979037500L, 0L);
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
            var23 = f(1055566979037500L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 240 && var8 != 220 && var8 != 'B' && var8 != 'q') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'P') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 206) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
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
         throw new RuntimeException("a/kE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
