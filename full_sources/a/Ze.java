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

public class Ze extends Z2<IM> {
   public static final Ze q;
   private static final long a = odd.pI(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[36];
   private static final String[] g = new String[36];

   private Ze(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"n">(3076, 3956855524411459318L ^ var1),
            List.of(
               new rr(a<"n">(18726, 9098213309980279763L ^ var1), new lR(b<"i">(4414016616058102071L, var1), null, false), false),
               new rr(a<"n">(29624, 1195354856217164103L ^ var1), new lR(b<"i">(4414470824522664793L, var1), null, false), false),
               new rr(a<"n">(19966, 5908379174502106895L ^ var1), new lR(b<"i">(4414470824522664793L, var1), null, false), false),
               new rr(a<"n">(14753, 7404681337056981841L ^ var1), new lR(b<"i">(4414470824522664793L, var1), null, false), false),
               new rr(a<"n">(7364, 8346848524911695415L ^ var1), new lR(b<"i">(4414470824522664793L, var1), null, false), false),
               new rr(a<"n">(32735, 9162939236774688040L ^ var1), new lR(b<"i">(4414016616058102071L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"n">(12656, 8820178997480192904L ^ var1), null),
               new Bn(a<"n">(11002, 2484364572328812544L ^ var1), null),
               new Bn(a<"n">(2211, 8457212362602431063L ^ var1), null),
               new Bn(a<"n">(3577, 5838134180093708047L ^ var1), null),
               new Bn(a<"n">(7739, 6036605781144261830L ^ var1), null),
               new Bn(a<"n">(15001, 5008152958521176162L ^ var1), null),
               new Bn(a<"n">(26808, 3947412665117123140L ^ var1), null),
               new Bn(a<"n">(188, 2999907816091634245L ^ var1), null),
               new Bn(a<"n">(20126, 8916796990207820896L ^ var1), null)
            )
         ),
         IM.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My G(IM var1, int var2) {
      long var3 = a ^ 61293405908842L;

      try {
         switch (var2) {
            case 0:
               return b<"o">(var1, 4862752419467996728L, var3);
            case 1:
               return b<"o">(var1, 4862069982663604068L, var3);
            case 2:
               return b<"o">(var1, 4862520755676584145L, var3);
            case 3:
               return b<"o">(var1, 4860682494350695447L, var3);
            case 4:
               return b<"o">(var1, 4860759329776884855L, var3);
            case 5:
               return b<"o">(var1, 4862450732552048233L, var3);
            default:
               throw b<"d">(this, var2, 4860539940445336797L, var3);
         }
      } catch (Pl var5) {
         throw b<"Å">(var5, 4862282817234133933L, var3);
      }
   }

   public f3 L(IM var1, int var2) {
      long var3 = a ^ 129221408204307L;

      try {
         switch (var2) {
            case 0:
               return b<"o">(var1, -3889273082136645974L, var3);
            case 1:
               return b<"o">(var1, -3890326650121449660L, var3);
            case 2:
               return b<"o">(var1, -3889326405550678876L, var3);
            case 3:
               return b<"o">(var1, -3890151578523679730L, var3);
            case 4:
               return b<"o">(var1, -3890952934225078868L, var3);
            case 5:
               return b<"o">(var1, -3890485350593217109L, var3);
            case 6:
               return b<"o">(var1, -3890718137050668858L, var3);
            case 7:
               return b<"o">(var1, -3890561896476136034L, var3);
            case 8:
               return b<"o">(var1, -3891026892077280526L, var3);
            default:
               throw b<"d">(this, var2, -3891057483224732170L, var3);
         }
      } catch (Pl var5) {
         throw b<"Å">(var5, -3890249926135485740L, var3);
      }
   }

   public IM s() {
      return new IM();
   }

   static {
      long var9 = a ^ 82451229806348L;
      long var11 = var9 ^ 61214091293259L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[16];
      int var5 = 0;
      String var4 = ",°ê7&´ÜE_\bÆÀKÀ\u0096M$ªá\u008aÝv \u0082XïûéQ@tm\u0018íU·\u0085(!6Ña¾Vb\u0082\u0086\u008b\u0019Á\u0004FÎ¢Ü%\u0018\u0018[ãS\u0096\u0094¢\u00adI\u0019\u0086åQÑÊ:¢Lå\u001bY\u0007\u008c\u009a\u008c\u0010\u001a\tJ<\bNcºÝb$-Y\u0097\u0097¿\u0010JKé>\u0018\u00074D¤\u000fÓ0 ©Lß\u0010,\u0014ÖÂúÌÖv©½é\u001a\u0090Æ}\t\u0018É\u008b¿Þ\u009avLIûM\b±Ú×·ã\u000e{\\¬\u0002§«;\u0010[\u0080×3k`\f: Ö¡s2ê\u008e\u0087 \u0003º@\u009a\u0082\u0093ßëÀå\u001b?Ýà¢D\u0093\u001eR{Ô<\u0097s~÷INJ®ï> q®å79W£G!~V-\u0012ÀÏC½S4Û\u000enëTC|Àx0\u0090º\u0015\u0010M-®D;\u008fFN¦ü\u0088(,\u00adt\u009a\u0010ÄøÚ¡bË¥ó,úÐ\u001f<µ\u0006Ø\u0010ò;\u0094\u0086¥ÀÎ\u0003kÏðk£áü\r\u0018\u0003\u0014\u001bó¼\u001aVS3\u0099ÇkÑbÚÅ!½Á|B±ö*";
      int var6 = ",°ê7&´ÜE_\bÆÀKÀ\u0096M$ªá\u008aÝv \u0082XïûéQ@tm\u0018íU·\u0085(!6Ña¾Vb\u0082\u0086\u008b\u0019Á\u0004FÎ¢Ü%\u0018\u0018[ãS\u0096\u0094¢\u00adI\u0019\u0086åQÑÊ:¢Lå\u001bY\u0007\u008c\u009a\u008c\u0010\u001a\tJ<\bNcºÝb$-Y\u0097\u0097¿\u0010JKé>\u0018\u00074D¤\u000fÓ0 ©Lß\u0010,\u0014ÖÂúÌÖv©½é\u001a\u0090Æ}\t\u0018É\u008b¿Þ\u009avLIûM\b±Ú×·ã\u000e{\\¬\u0002§«;\u0010[\u0080×3k`\f: Ö¡s2ê\u008e\u0087 \u0003º@\u009a\u0082\u0093ßëÀå\u001b?Ýà¢D\u0093\u001eR{Ô<\u0097s~÷INJ®ï> q®å79W£G!~V-\u0012ÀÏC½S4Û\u000enëTC|Àx0\u0090º\u0015\u0010M-®D;\u008fFN¦ü\u0088(,\u00adt\u009a\u0010ÄøÚ¡bË¥ó,úÐ\u001f<µ\u0006Ø\u0010ò;\u0094\u0086¥ÀÎ\u0003kÏðk£áü\r\u0018\u0003\u0014\u001bó¼\u001aVS3\u0099ÇkÑbÚÅ!½Á|B±ö*"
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
                     q = new Ze(var11);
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

                  var4 = "ákÉ>\tÙ°\u001fCÃ_Å\u0097\u0098\"ß\u0018ú\u0015j\u008eM\u0086µzöå©(fCF%VÌ¶\u0093ùh\u0013$";
                  var6 = "ákÉ>\tÙ°\u001fCÃ_Å\u0097\u0098\"ß\u0018ú\u0015j\u008eM\u0086µzöå©(fCF%VÌ¶\u0093ùh\u0013$".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30652;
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
         throw new RuntimeException("a/Ze", var11);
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
         throw new RuntimeException("a/Ze" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 27;
         case 1 -> 47;
         case 2 -> 55;
         case 3 -> 63;
         case 4 -> 10;
         case 5 -> 39;
         case 6 -> 51;
         case 7 -> 61;
         case 8 -> 29;
         case 9 -> 12;
         case 10 -> 26;
         case 11 -> 37;
         case 12 -> 45;
         case 13 -> 14;
         case 14 -> 7;
         case 15 -> 19;
         case 16 -> 9;
         case 17 -> 52;
         case 18 -> 42;
         case 19 -> 59;
         case 20 -> 54;
         case 21 -> 31;
         case 22 -> 40;
         case 23 -> 49;
         case 24 -> 24;
         case 25 -> 20;
         case 26 -> 60;
         case 27 -> 2;
         case 28 -> 28;
         case 29 -> 30;
         case 30 -> 16;
         case 31 -> 62;
         case 32 -> 4;
         case 33 -> 8;
         case 34 -> 23;
         case 35 -> 17;
         case 36 -> 15;
         case 37 -> 22;
         case 38 -> 53;
         case 39 -> 35;
         case 40 -> 6;
         case 41 -> 34;
         case 42 -> 1;
         case 43 -> 11;
         case 44 -> 48;
         case 45 -> 43;
         case 46 -> 3;
         case 47 -> 58;
         case 48 -> 50;
         case 49 -> 56;
         case 50 -> 32;
         case 51 -> 36;
         case 52 -> 38;
         case 53 -> 18;
         case 54 -> 25;
         case 55 -> 5;
         case 56 -> 0;
         case 57 -> 46;
         case 58 -> 33;
         case 59 -> 44;
         case 60 -> 13;
         case 61 -> 41;
         case 62 -> 21;
         default -> 57;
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
      f[0] = "_6\u007fg";
      f[1] = "'6\u0015|";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\u0007\u007f\b\r";
      f[4] = "ON\r\\";
      f[5] = "mm\u000ej";
      f[6] = "\u0011m$Q+[\u001ab5\u001eLY\u001fi*\u007fpC4j\u0010_pY\u001f\u007f\u0017HfR\u000bx;_k";
      f[7] = "\u0003-K\u000f";
      f[8] = "\u0012\u001c9R";
      f[9] = "MN_;";
      f[10] = "p#:e";
      f[11] = "> a\u000e";
      f[12] = "S\rsSS\u007fX\u0002b\u001c2qS\tfF";
      f[13] = "c2#h`7<<;=\u0006TYx\"y|gf.=\u007f:";
      f[14] = "j\r`\\/\u00125\u0003x\tIVPGaM3Bo\u0011~Ku";
      f[15] = "i\\I\u0007`rjSUbB\u0016?QW\u001c=j:[IR\r/}ZW\u0004hp8\u0001]b0d:@F\u00020kcJ;";
      f[16] = "<@Z.\u000f%lC\u001d*hc\f\u0019\t}\u0001}3I\n:\u0005";
      f[17] = "\u0014Y)*y[\u0011S7dIJ\u00132~-1]@\r(27\u001b";
      f[18] = "R'\u001f!\u007f\u0016Q(\u0003DVr\u0004*\u0001:\"\u000e\u0001 \u001ft\u0012KF!\u0001\"w\u0014\u0003z\u000bD(\u0017L|U4{\u001e\u0004;m";
      f[19] = "jncM,;5`{\u0018JFP$b\\0kor}Zv";
      f[20] = "O*AEO\"L%] CF\u00197SLD#Fr\bF\"z\u0011t\b\u001d\u001a8@,J ";
      f[21] = "*\u007f5kixuq->\u000f\u0005o\u000ev{w?}1 dqy";
      f[22] = "k\u0005oS@-4\u000bw\u0006&hQOnB\\}n\u0019qD\u001a";
      f[23] = "=\f\b p\f8\u0006\u0016n@\u001dGgZ&+\u0017>\u0004\u001f$.O";
      f[24] = "XGb>g~[H~[c\u001a\n\u001fj&i+RMlc\n'\t[m8;\u007f[]([";
      f[25] = "\tf?9fBVh'l\u0000\u00103,>(z\u0012\fz!.<";
      f[26] = "\u0002*x\f@\u0007\u0007 fBp\u0016WA*\u0000\u0019\u0005Q\u007ff\u0016\u0016\n";
      f[27] = "34!Ui\tc7fQ\u000eu\u0003mr\u0006gQ<=qAc";
      f[28] = "\u00198w7\u0006\u0012F6ob`~#rv&\u001aB\u001c$i \\";
      f[29] = "f-\u0002k\u001bmc'\u001c%+|5FPm@ve%\u0015oE.";
      f[30] = "gC[V\u0017mbIE\u0018'|5(\tZNo4\u0016ELA`";
      f[31] = "5JtX\u0004\u0014jDl\rbH\u000f\u0000uI\u0018D0VjO^";
      f[32] = "V%B\u0003o9U*^fy]\u0000(\\\u00182!\u0005\"BV\u0002";
      f[33] = "\u0015\u001cVn\"\u0015\u0016\u0013J\u000b\u0010qC\u0001Dg)\u0014\u001cD\u001fmOMKB\u001f6w\u000f\u001a\u001a]\u000b";
      f[34] = "\u0017\u0002<?V0H\f$j0J-M<=W7N\b>8\u000f";
      f[35] = "[E\u000e`\u0001\u0012^O\u0010.1\u0003;.\\fZ\tXM\u0019d_Q";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Ze.class.getClassLoader());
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
            var12 = f(904071866221985L, 0L);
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
            var23 = f(904071866221985L, 0L);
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
            var23 = f(904071866221985L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'o' && var8 != 'u' && var8 != 'i' && var8 != 'L') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 197) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'o') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'i') {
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
         throw new RuntimeException("a/Ze" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
