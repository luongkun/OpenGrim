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

public class kM extends Z2<qK> {
   public static final kM Z;
   private static final long a = odd.dV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[36];
   private static final String[] g = new String[36];

   private kM(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"y">(16814, 934694550957622534L ^ var1),
            List.of(
               new rr(
                  a<"y">(29275, 4330429749123331825L ^ var1),
                  new lR(b<"Õ">(3054617946651492543L, var1), a<"y">(12304, 7551995311504848048L ^ var1), true),
                  false
               ),
               new rr(a<"y">(9646, 3770635644888604943L ^ var1), new lR(b<"Õ">(3055786641555795431L, var1), null, false), false),
               new rr(a<"y">(11130, 7256833574159609822L ^ var1), new lR(b<"Õ">(3056558662677060294L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"y">(26203, 9182205858758075133L ^ var1), null),
               new Bn(a<"y">(12581, 7405693170087589260L ^ var1), null),
               new Bn(a<"y">(11007, 5512039295624506968L ^ var1), null),
               new Bn(a<"y">(5899, 4677405330316645294L ^ var1), null),
               new Bn(a<"y">(28930, 3067485262262023593L ^ var1), null),
               new Bn(a<"y">(15198, 4986563484932767741L ^ var1), null),
               new Bn(a<"y">(262, 4165043998250255784L ^ var1), null),
               new Bn(a<"y">(16987, 8046078148394813177L ^ var1), null)
            )
         ),
         qK.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 138527139573009L;
      return List.of(b<"Õ">(8628185372404320542L, var1));
   }

   public My k(qK var1, int var2) {
      long var3 = a ^ 31453496284028L;

      try {
         switch (var2) {
            case 0:
               return b<"l">(var1, 5318845495598391861L, var3);
            case 1:
               return b<"l">(var1, 5322605326992560983L, var3);
            case 2:
               return b<"l">(var1, 5318987926556083640L, var3);
            default:
               throw b<"R">(this, var2, 5319248485426794364L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ù">(var5, 5319196598615916724L, var3);
      }
   }

   public f3 y(qK var1, int var2) {
      long var3 = a ^ 97240846957081L;

      try {
         switch (var2) {
            case 0:
               return b<"l">(var1, -6866857693785036541L, var3);
            case 1:
               return b<"l">(var1, -6865608126231292197L, var3);
            case 2:
               return b<"l">(var1, -6866965903075114766L, var3);
            case 3:
               return b<"l">(var1, -6865910834681619632L, var3);
            case 4:
               return b<"l">(var1, -6866088870548986214L, var3);
            case 5:
               return b<"l">(var1, -6865804320681054586L, var3);
            case 6:
               return b<"l">(var1, -6866326860668809997L, var3);
            case 7:
               return b<"l">(var1, -6866233760342244897L, var3);
            default:
               throw b<"R">(this, var2, -6866101543783573265L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ù">(var5, -6866632685013620271L, var3);
      }
   }

   public qK j() {
      return new qK();
   }

   static {
      long var9 = a ^ 100924888070179L;
      long var11 = var9 ^ 39472444150351L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[13];
      int var5 = 0;
      String var4 = "\u0083\u000b>\u007f8(Z\t®\u009cBsÖ+þ*\u0018D\u0092ÊØTÒ!*n»pá°#&.`18R\u001b:ò%\u0010µ/6\u007fú0ê\u0086È\u0018ù\u0018ÃOÝô\u0018\u009dé´Ít\u00adØ¾cuI\u008cÌ,\u0096°Y°\u008d.º\u00adLO\u0010\u009ddwÑ\u008cÂ1\u009eo\u0004§\u0086\u001f»G\b 9ûqø\u001bzl°\u001bÀz\u0015è \u0091ï<W\u009bTG%x¾ëÚÕ\u0006\u0002°n© \u0097l\b\u0089WÌ6\u0017±·aÞº(¸Ý\u0003D¾,±Þ\r\u000bÝ]ÎÔÄÖn¤ óE³HÛÝ\u001c·\u009c$\u0080\u0015XC'-#jÕ41\u0089d\u0016óâ\f)7\u0096\u0096ã\u0010±rÝà\t0ì\u008b\bYØ¢\u0090æÚÁ Ì&#\u0088è\u0014b\u001578Á12¥\u008dpö0ËÂ\u0093ñ\u001aÆß³µK\u0004\u0087Ie\u0010;õTu<*Ö¡Ó\u0018\u0090{\u00887r¦";
      int var6 = "\u0083\u000b>\u007f8(Z\t®\u009cBsÖ+þ*\u0018D\u0092ÊØTÒ!*n»pá°#&.`18R\u001b:ò%\u0010µ/6\u007fú0ê\u0086È\u0018ù\u0018ÃOÝô\u0018\u009dé´Ít\u00adØ¾cuI\u008cÌ,\u0096°Y°\u008d.º\u00adLO\u0010\u009ddwÑ\u008cÂ1\u009eo\u0004§\u0086\u001f»G\b 9ûqø\u001bzl°\u001bÀz\u0015è \u0091ï<W\u009bTG%x¾ëÚÕ\u0006\u0002°n© \u0097l\b\u0089WÌ6\u0017±·aÞº(¸Ý\u0003D¾,±Þ\r\u000bÝ]ÎÔÄÖn¤ óE³HÛÝ\u001c·\u009c$\u0080\u0015XC'-#jÕ41\u0089d\u0016óâ\f)7\u0096\u0096ã\u0010±rÝà\t0ì\u008b\bYØ¢\u0090æÚÁ Ì&#\u0088è\u0014b\u001578Á12¥\u008dpö0ËÂ\u0093ñ\u001aÆß³µK\u0004\u0087Ie\u0010;õTu<*Ö¡Ó\u0018\u0090{\u00887r¦"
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
                     Z = new kM(var11);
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

                  var4 = "n\u0092\u008dãX~\b§NO±¼ú\u0089ö³,äª'Ñüf\u0097\u0018®79ñB@ïKw4\u00150!Ú\u0007h\u009dc<\u0084Ì;Áù";
                  var6 = "n\u0092\u008dãX~\b§NO±¼ú\u0089ö³,äª'Ñüf\u0097\u0018®79ñB@ïKw4\u00150!Ú\u0007h\u009dc<\u0084Ì;Áù".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28366;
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
         throw new RuntimeException("a/kM", var11);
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
         throw new RuntimeException("a/kM" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 47;
         case 1 -> 44;
         case 2 -> 46;
         case 3 -> 39;
         case 4 -> 36;
         case 5 -> 28;
         case 6 -> 9;
         case 7 -> 26;
         case 8 -> 24;
         case 9 -> 10;
         case 10 -> 63;
         case 11 -> 35;
         case 12 -> 51;
         case 13 -> 43;
         case 14 -> 58;
         case 15 -> 42;
         case 16 -> 34;
         case 17 -> 45;
         case 18 -> 6;
         case 19 -> 33;
         case 20 -> 25;
         case 21 -> 15;
         case 22 -> 0;
         case 23 -> 20;
         case 24 -> 13;
         case 25 -> 8;
         case 26 -> 37;
         case 27 -> 40;
         case 28 -> 48;
         case 29 -> 4;
         case 30 -> 31;
         case 31 -> 55;
         case 32 -> 61;
         case 33 -> 49;
         case 34 -> 57;
         case 35 -> 27;
         case 36 -> 7;
         case 37 -> 3;
         case 38 -> 30;
         case 39 -> 38;
         case 40 -> 29;
         case 41 -> 5;
         case 42 -> 52;
         case 43 -> 22;
         case 44 -> 11;
         case 45 -> 60;
         case 46 -> 16;
         case 47 -> 21;
         case 48 -> 50;
         case 49 -> 41;
         case 50 -> 19;
         case 51 -> 17;
         case 52 -> 53;
         case 53 -> 14;
         case 54 -> 1;
         case 55 -> 59;
         case 56 -> 23;
         case 57 -> 56;
         case 58 -> 62;
         case 59 -> 32;
         case 60 -> 54;
         case 61 -> 2;
         case 62 -> 18;
         default -> 12;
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
      f[0] = "\u0019P\fR";
      f[1] = "K\u0005+\u000e";
      f[2] = "\u001e*#m";
      f[3] = "JP!#";
      f[4] = "jE$q";
      f[5] = int.class;
      g[5] = "java/lang/Integer";
      f[6] = "\u0019r6-\u001b~\u0012}'b||\u0017v8\u0003@f<u\u0002#@|\u0017`\u00054Vw\u0003g)#[";
      f[7] = "wiwA";
      f[8] = "60;~";
      f[9] = "}c@G";
      f[10] = "U?\u00027";
      f[11] = "fO,\u0017";
      f[12] = "\b+>n";
      f[13] = "3\u0005oB";
      f[14] = "El!i\b/Nc0&i!Eh4|";
      f[15] = "\u0011f6TYA\u001fh I'g/9%\n\u0019G\u0013s8\t\u001e";
      f[16] = "#\"X\u0019T\r+.\u0004u\u001d`#\"X\u0019T\r+.\u0004";
      f[17] = "\u001eaE\u001d\u0018~\u0010oS\u0000f\u007f >VCXx\u001ctK@_";
      f[18] = "tu9\fH{!f3Iu-M59\u0015L.p>0\u001cODw~,H\u001fy|w%Ku";
      f[19] = "b;\u0014\\X>7(\u001e\u0019e^[z\u001b\u0018]h=*\u001b]Z\u0001g%XD\u0019y2.Y\u001ee";
      f[20] = "'_\u001b||\u0019a\u000b@%B&\u001e[G!~E|\u001d\u0013z'";
      f[21] = ";\t3%ZKk\u001c~y(L\\d|}M\\<]:+SF";
      f[22] = "\u0000p+qQb\u000e~=l/Z>/8/\u0011d\u0002e%,\u0016";
      f[23] = "5\u00193lv\u0003e\f~0\u0004\u0004rt|z~\u000bk\u0018?4<\r";
      f[24] = "{|\u007f#l&.oufQzB<c,6k(lvaj\u0019yx7f8\u007f)xraQ($f357\u007f:6e^";
      f[25] = "UBcJ_&[LuW!\u001e\u0014-/D\u001e`\u0015\u0011eY\u001dg";
      f[26] = "i\u001c+\u0015\u0000dg\u0012=\b~dWC8K@bk\t%HG";
      f[27] = "rNN]Zi']D\u0018g7K\u000fA\u0019_?-_A\\XVwP\u0002E\u001b.\"[\u0003\u001fg";
      f[28] = "2@G\u0007&I<NQ\u001aX^\f\u001fTYfO0UIZa";
      f[29] = "jCT,\u0004`bO\b@[\rjCT,\u0004`bO\b";
      f[30] = "O[9#pPAU/>\u000eyq\u0004*}0VMN7~7";
      f[31] = "\t\\a\u0013Dm\\OkVy#0\u001c}\u001c\u001e ZLhQBR\u000bX)V\u00104[XlQymB\u0016 \u0003\u00059@Cwn";
      f[32] = "b/J\u0001\u0015\u0012l!\\\u001ck\u000b\\pY_U\u0014`:D\\R";
      f[33] = "i\u007fYy~!as\u0005\u0015\u0004Li\u007fYy~!as\u0005";
      f[34] = "\u0002\"#ca\u0014\f,5~\u001f+<rnm/WF'el\u007f";
      f[35] = "R\fuQ%(\u0007\u001f\u007f\u0014\u0018ukLi^\u007fe\u0001\u001c|\u0013#\u0017";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kM.class.getClassLoader());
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
            var12 = f(988893177540992L, 0L);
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
            var23 = f(988893177540992L, 0L);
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
            var23 = f(988893177540992L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'l' && var8 != 219 && var8 != 213 && var8 != 'z') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 217) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 219) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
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
         throw new RuntimeException("a/kM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
