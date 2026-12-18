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

public class k5 extends Z2<ID> {
   public static final k5 H;
   private static final long a = odd.jX(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[38];
   private static final String[] g = new String[38];

   private k5(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"m">(27001, 4919702803196659185L ^ var1),
            List.of(
               new rr(a<"m">(25324, 2691710061034622565L ^ var1), new lR(b<"Z">(1881756648775083512L, var1), null, false), false),
               new rr(a<"m">(31655, 7780625083183126311L ^ var1), new lR(b<"Z">(1881756648775083512L, var1), null, false), false),
               new rr(a<"m">(32628, 4851457892516123630L ^ var1), new lR(b<"Z">(1881756648775083512L, var1), null, false), false),
               new rr(a<"m">(21581, 1737838645285320896L ^ var1), new lR(b<"Z">(1881756648775083512L, var1), null, false), false),
               new rr(a<"m">(17741, 5301651948943174081L ^ var1), new lR(b<"Z">(1881756648775083512L, var1), null, false), false),
               new rr(a<"m">(1573, 1520754435225922222L ^ var1), new lR(b<"Z">(1881756648775083512L, var1), null, false), false),
               new rr(a<"m">(17857, 5293833831799023941L ^ var1), new lR(b<"Z">(1881756648775083512L, var1), null, false), false),
               new rr(a<"m">(21748, 764186114014115957L ^ var1), new lR(b<"Z">(1881756648775083512L, var1), null, false), false),
               new rr(a<"m">(18676, 2323879348852450413L ^ var1), new lR(b<"Z">(1881756648775083512L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"m">(13921, 3187783127778237177L ^ var1), null),
               new Bn(a<"m">(1041, 7779012298076104859L ^ var1), null),
               new Bn(a<"m">(17111, 6833977959748103760L ^ var1), null),
               new Bn(a<"m">(20453, 1023091859013624682L ^ var1), null),
               new Bn(a<"m">(15925, 6345519759936230070L ^ var1), null),
               new Bn(a<"m">(28325, 1828843078359597600L ^ var1), null),
               new Bn(a<"m">(4058, 4470918964733453140L ^ var1), null),
               new Bn(a<"m">(17675, 6417681087165753737L ^ var1), null),
               new Bn(a<"m">(11236, 3975319118936639330L ^ var1), null)
            )
         ),
         ID.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My J(ID var1, int var2) {
      long var3 = a ^ 99249693502899L;

      try {
         switch (var2) {
            case 0:
               return b<"a">(var1, 5602042813830580127L, var3);
            case 1:
               return b<"a">(var1, 5598814398610367996L, var3);
            case 2:
               return b<"a">(var1, 5599320001205147974L, var3);
            case 3:
               return b<"a">(var1, 5598741577288984388L, var3);
            case 4:
               return b<"a">(var1, 5598935575327000246L, var3);
            case 5:
               return b<"a">(var1, 5601981429241186214L, var3);
            case 6:
               return b<"a">(var1, 5598600714919533707L, var3);
            case 7:
               return b<"a">(var1, 5598384275122264918L, var3);
            case 8:
               return b<"a">(var1, 5598320475440247204L, var3);
            default:
               throw b<"o">(this, var2, 5599183975257376826L, var3);
         }
      } catch (Pl var5) {
         throw b<"ù">(var5, 5602252488092886229L, var3);
      }
   }

   public f3 y(ID var1, int var2) {
      long var3 = a ^ 74520740556245L;

      try {
         switch (var2) {
            case 0:
               return b<"a">(var1, 997520248642712182L, var3);
            case 1:
               return b<"a">(var1, 998110153588670110L, var3);
            case 2:
               return b<"a">(var1, 996051099771188158L, var3);
            case 3:
               return b<"a">(var1, 997236866034330729L, var3);
            case 4:
               return b<"a">(var1, 997909594694789988L, var3);
            case 5:
               return b<"a">(var1, 996971061580966420L, var3);
            case 6:
               return b<"a">(var1, 998036622827324927L, var3);
            case 7:
               return b<"a">(var1, 996771304858321986L, var3);
            case 8:
               return b<"a">(var1, 996906198606147905L, var3);
            default:
               throw b<"o">(this, var2, 996557176394405376L, var3);
         }
      } catch (Pl var5) {
         throw b<"ù">(var5, 997876579825509555L, var3);
      }
   }

   public ID x() {
      return new ID();
   }

   static {
      long var9 = a ^ 124246416546886L;
      long var11 = var9 ^ 63473823041116L;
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
      String var4 = "cëô~\u009aD_\u0089'QN\fùZ\u009f\u0085 íÍ-\u0091©Î¸ÇL\u000fÂ»TÈ·\n\u001b|ØÖ\u0014a\u0015Ó3&É\u0085Y\u0085H¤ Yò\u0014\u001fê¹Ú~ø\u0017ÖMù\u008b\u0098Üÿ\u008eé!_\u0081\u0004B9\u0018Éð:¾\u008a¼\u0010Ef\u0014U4áé&\\\u0018\u001a®¥`KL S\u0017\u001bì<ÁÙú\u008flÜk>'®I\u00182Ðg¸`ÀÝEÊÉ¡¡\u009aÃ¦\u0010Ü\u000b£\u009dª#Ö{À\u007f\u0085\\#¿\u0012ë\u0018Û:\u0086\u0099KyH)¦\u0093üàà9\u0006 ?\u000eLÅ\u009c1ïX\u0010%\u0006¡\u0086½jt\rä\u0019¶öDÈ\u0094ú\u0010ìB\u000b!ú\u0011uû¼M\f\u009fÂj»\u0091 9\"\u0007Í[Ri»Ý\u0002t>ñÙ\u0005yF77\u0004«\u0086w¨<4\u009cÚ\u0081ûÏÎ\u0018\r\u0007 T\u0019y\u0000\u00ad\u0002éox7\n\u0017/4àY£>\u009a}\u009d ]Í\u0007@ \u0088ùý\u0099rÓhN/US´\u007fzà!\u0081`J+c\u0089rP\u0010\u001aÎ\u0010\u0016aûT@\u009a\u0094qP©\u0001\b\u00109³\n ;S#`°±\u008f\n¬E\"imð#\u0090\u009aMÛû g£Y|¡1\\Düî{\u0010/%½\u009dÆ \u0016weè4\u008a\u0093(´¦ \u0091ÎÏ\u001bfüµ4øö\u0080~ÜÓï\\I2ünG\u000e°YÃVÍÊ1.\u009ej\u0010ÓElHoÔ¦!Âd2\u0090Ï\b®µ";
      int var6 = "cëô~\u009aD_\u0089'QN\fùZ\u009f\u0085 íÍ-\u0091©Î¸ÇL\u000fÂ»TÈ·\n\u001b|ØÖ\u0014a\u0015Ó3&É\u0085Y\u0085H¤ Yò\u0014\u001fê¹Ú~ø\u0017ÖMù\u008b\u0098Üÿ\u008eé!_\u0081\u0004B9\u0018Éð:¾\u008a¼\u0010Ef\u0014U4áé&\\\u0018\u001a®¥`KL S\u0017\u001bì<ÁÙú\u008flÜk>'®I\u00182Ðg¸`ÀÝEÊÉ¡¡\u009aÃ¦\u0010Ü\u000b£\u009dª#Ö{À\u007f\u0085\\#¿\u0012ë\u0018Û:\u0086\u0099KyH)¦\u0093üàà9\u0006 ?\u000eLÅ\u009c1ïX\u0010%\u0006¡\u0086½jt\rä\u0019¶öDÈ\u0094ú\u0010ìB\u000b!ú\u0011uû¼M\f\u009fÂj»\u0091 9\"\u0007Í[Ri»Ý\u0002t>ñÙ\u0005yF77\u0004«\u0086w¨<4\u009cÚ\u0081ûÏÎ\u0018\r\u0007 T\u0019y\u0000\u00ad\u0002éox7\n\u0017/4àY£>\u009a}\u009d ]Í\u0007@ \u0088ùý\u0099rÓhN/US´\u007fzà!\u0081`J+c\u0089rP\u0010\u001aÎ\u0010\u0016aûT@\u009a\u0094qP©\u0001\b\u00109³\n ;S#`°±\u008f\n¬E\"imð#\u0090\u009aMÛû g£Y|¡1\\Düî{\u0010/%½\u009dÆ \u0016weè4\u008a\u0093(´¦ \u0091ÎÏ\u001bfüµ4øö\u0080~ÜÓï\\I2ünG\u000e°YÃVÍÊ1.\u009ej\u0010ÓElHoÔ¦!Âd2\u0090Ï\b®µ"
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
                     H = new k5(var11);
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

                  var4 = "kç\u0003\u0094mÔÕVw\u0086m¥Å\u0000HD \u0098¥lþ8)\u0091U\u008a<¬6½\u0010ì\u0014C{vZ\u009fÂõ\u0016:ÄÆ°r\u0002\u008cÑ";
                  var6 = "kç\u0003\u0094mÔÕVw\u0086m¥Å\u0000HD \u0098¥lþ8)\u0091U\u008a<¬6½\u0010ì\u0014C{vZ\u009fÂõ\u0016:ÄÆ°r\u0002\u008cÑ".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13970;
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
         throw new RuntimeException("a/k5", var11);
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
         throw new RuntimeException("a/k5" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 1 -> 27;
         case 2 -> 44;
         case 3 -> 35;
         case 4 -> 8;
         case 5 -> 54;
         case 6 -> 58;
         case 7 -> 13;
         case 8 -> 41;
         case 9 -> 11;
         case 10 -> 63;
         case 11 -> 43;
         case 12 -> 53;
         case 13 -> 52;
         case 14 -> 5;
         case 15 -> 59;
         case 16 -> 22;
         case 17 -> 30;
         case 18 -> 57;
         case 19 -> 47;
         case 20 -> 60;
         case 21 -> 2;
         case 22 -> 51;
         case 23 -> 56;
         case 24 -> 55;
         case 25 -> 0;
         case 26 -> 3;
         case 27 -> 4;
         case 28 -> 15;
         case 29 -> 39;
         case 30 -> 21;
         case 31 -> 31;
         case 32 -> 28;
         case 33 -> 7;
         case 34 -> 9;
         case 35 -> 6;
         case 36 -> 10;
         case 37 -> 26;
         case 38 -> 14;
         case 39 -> 23;
         case 40 -> 34;
         case 41 -> 12;
         case 42 -> 49;
         case 43 -> 62;
         case 44 -> 61;
         case 45 -> 16;
         case 46 -> 40;
         case 47 -> 19;
         case 48 -> 33;
         case 49 -> 20;
         case 50 -> 50;
         case 51 -> 45;
         case 52 -> 46;
         case 53 -> 32;
         case 54 -> 38;
         case 55 -> 1;
         case 56 -> 48;
         case 57 -> 29;
         case 58 -> 18;
         case 59 -> 17;
         case 60 -> 36;
         case 61 -> 25;
         case 62 -> 37;
         default -> 42;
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
      f[0] = ":\u0000\u0013\u007f";
      f[1] = "_z!\u0003";
      f[2] = "<av\u0001";
      f[3] = "c\twE";
      f[4] = "qujn";
      f[5] = int.class;
      g[5] = "java/lang/Integer";
      f[6] = "\b}1:\u007f\u001d\u0003r u\u0018\u001f\u0006y?\u0014$\u0005-z\u00054$\u001f\u0006o\u0002#2\u0014\u0012h.4?";
      f[7] = "pdZw";
      f[8] = "`7Uw";
      f[9] = "|\u0001=;";
      f[10] = "\u0011d\u001bV";
      f[11] = "LIP\f";
      f[12] = "c>Zu>th1K:_zc:O`";
      f[13] = "\u000baWQ]\f\r8\u001dKl11a\u001a\\\u0003\u000e_c^^\nn\r;_@W\u0003\u000f8\u001bOl";
      f[14] = "EU@/\f\u001d[\u000eY@ aX\u0014\u0014q\u0006\u0006\u001a\u0019\u0012";
      f[15] = "E)=S\u0013*\u00015`\u0011w\u0016\fWn\u0002\u0010?\r;7\u0016M=";
      f[16] = "mioL|rs2v#N\u000ep(;\u0012vi2%=";
      f[17] = "W\u0019\"\u00106(\u0013\u0005\u007fRR\u0014\u001fgqA5=\u001f\u000b(Uh?";
      f[18] = "S!=\u001e\u0011vMz$q#u3l%LRrT.(J";
      f[19] = "\u0013`pc[c\r;i\fQ\u001f\u000e!$=QxL,\"";
      f[20] = "\n)cpfIN5>2\u0002uRW0!e\\B;i58^";
      f[21] = "5\u0012\u0006A=t3KL[\fw\u000f\u0012KLcva\u0010\u000fNj\u00163H\u000eP7{1KJ_\f";
      f[22] = "q|\u0003\u0003U:5`^A1\u0006\n\u0002PRV/9n\tF\u000b-";
      f[23] = "a\u0017C\u0002PZ%\u000b\u001e@4f&i\u0010SSO)\u0005IG\u000eM";
      f[24] = "\u0015\u0003X~\f\u0016Q\u001f\u0005<h*v}\u000b/\u000f\u0003]\u0011R;R\u0001";
      f[25] = "8]\u001b[\u0004F&\u0006\u000241:g\u0002\u0015D\u0007V>\u0016HF";
      f[26] = "yhj\u001a\u000e\n\u007f1 \u0000?\u0018Cnb\u001eU\u001083\"\u0004\u0006h";
      f[27] = "M\u0015i-\u0011gSNpB\u001a\u001bPT=s\u001b|\u0012Y;";
      f[28] = "chx\u001fD21m9\u0019z$\\0f\u001f\u0003c3bc^\u0005";
      f[29] = "\u0006H[|12\u0000\u0011\u0011f\u0000!<NSxj(G\u0013\u0013b9P\u0007\u000f\u0006r`>\u0005K\u0004{\u0000mL\n[rz._\f\u0001\u001d";
      f[30] = "P-\u001aw^'VtPmo\u0007j+\u0012s\u0005=\u0011vRiVEQjGy\u000f+S.Epo{\u0003lYj\u001f?\u001bzA\u0016";
      f[31] = "|\r/#CI8\u0011ra'u=s>l\u001a\u001d=\u0014|a\u001c";
      f[32] = "=#d4\u001f\\;z...W\u0007#:oV\u0006f!d7N><wo-\u0016_>)75.";
      f[33] = "\u001f?sX0F\u0001dj7-:\u0002~'\u0006:]@s!";
      f[34] = "6NE.\u0003c(\u0015\\A \u001f+\u000f\u0011p\txi\u0002\u0017";
      f[35] = "@5`%\u001f:^nyJ\fF]t4{\u0015!\u001fy2";
      f[36] = "x?\u000fJ\t\u0005%\u007f\u0015\u0019q\u00149\u0006UO\u0016\u000e4j\f[K\f";
      f[37] = "\u000fQ}\u0019\t\u0014KM [m(S/.H\n\u0001GCw\\W\u0003";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, k5.class.getClassLoader());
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
            var12 = f(868585670091598L, 0L);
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
            var23 = f(868585670091598L, 0L);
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
            var23 = f(868585670091598L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'a' && var8 != 248 && var8 != 'Z' && var8 != 'i') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 249) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Z') {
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
         throw new RuntimeException("a/k5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
