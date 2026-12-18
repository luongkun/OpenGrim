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

public class kR extends Z2<Ik> {
   public static final kR B;
   private static final long a = odd.GX(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[35];
   private static final String[] g = new String[35];

   private kR(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"f">(13724, 707087003942885771L ^ var1),
            List.of(
               new rr(a<"f">(24088, 5222353369600389635L ^ var1), new lR(b<"Ü">(-5071278038663018003L, var1), null, false), false),
               new rr(a<"f">(32519, 3941391433366065939L ^ var1), new lR(b<"Ü">(-5071745450200102324L, var1), null, false), false),
               new rr(a<"f">(25558, 5587999492669001678L ^ var1), new lR(b<"Ü">(-5071278038663018003L, var1), null, false), false),
               new rr(a<"f">(14376, 1988786675934008381L ^ var1), new lR(b<"Ü">(-5071795317120998351L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"f">(14613, 7434782370333627658L ^ var1), null),
               new Bn(a<"f">(4092, 115839215086445542L ^ var1), null),
               new Bn(a<"f">(31919, 2092874911866998963L ^ var1), null),
               new Bn(a<"f">(687, 7657380914429865662L ^ var1), null),
               new Bn(a<"f">(21907, 5714347195804678533L ^ var1), null),
               new Bn(a<"f">(13609, 7566221852122061104L ^ var1), null),
               new Bn(a<"f">(2729, 2095268235542275767L ^ var1), null),
               new Bn(a<"f">(30102, 5843942695959026059L ^ var1), null)
            )
         ),
         Ik.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My s(Ik var1, int var2) {
      long var3 = a ^ 748450721317L;

      try {
         switch (var2) {
            case 0:
               return b<"æ">(var1, 4114772881813790244L, var3);
            case 1:
               return b<"æ">(var1, 4114716536792454143L, var3);
            case 2:
               return b<"c">(var1, 4112936250120340452L, var3);
            case 3:
               return b<"æ">(var1, 4114894693934772330L, var3);
            default:
               throw b<"æ">(this, var2, 4113139451287183452L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ï">(var5, 4114564929315782104L, var3);
      }
   }

   public f3 y(Ik var1, int var2) {
      long var3 = a ^ 95171298332825L;

      try {
         switch (var2) {
            case 0:
               return b<"c">(var1, -8672841831760500260L, var3);
            case 1:
               return b<"c">(var1, -8671812060201947690L, var3);
            case 2:
               return b<"c">(var1, -8672917112870241232L, var3);
            case 3:
               return b<"c">(var1, -8672292698058669093L, var3);
            case 4:
               return b<"c">(var1, -8672453259199674944L, var3);
            case 5:
               return b<"c">(var1, -8671933792011343695L, var3);
            case 6:
               return b<"c">(var1, -8672727131439534845L, var3);
            case 7:
               return b<"c">(var1, -8672490812142845324L, var3);
            default:
               throw b<"æ">(this, var2, -8672599408759355444L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ï">(var5, -8672374735534292124L, var3);
      }
   }

   public Ik A() {
      return new Ik();
   }

   static {
      long var9 = a ^ 69803396955869L;
      long var11 = var9 ^ 12714818619206L;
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
      String var4 = "y1\u0088S\u001eöiÄ%\u0083\u0005^S\u001d;# \u0018\u0018\u0087î\u0018\u001dT-ÆPõÔC»b\\±3|òÅ\u000fÝlþ<a\u0002\u009cÏ\u000f¤\u0010-wp\u0003\u000b\u0080§\u0002>ïe\u009f\u0092ÎFz Y$ NHä\u0088\u009azÍbXSR\níó\u0010^¼Ì*áslÕó{GÝ\u0084£ É%\u0011\u0006b\u0096±\"\rºX\u0002Ô\u0015X\u008cÌúìÂçûöZB g\u0099å7·\\\u0018@(ÄÄ\u009d\u009a\u007fÈÆ\u0005*[ôådµ2UîÓ¬9As\u0010\u001f\u009cJZq|\u0086ð¥¯r\u0091-¹XI\u0018Ö\u008b§7é$B\u009a)oWkÂKâÝ¶ \u0084ÚQ½Ýø\u0010\"\u00902ö9Å\u0099o=Ðª¦p\u0097 ÿ\u0010\u0012½\\ÿÁHÑxüz³ª4IÂ\u0099\u0010\u009d\u0089\"5\u0010s°j\\¤\u008a\u009aØt\\\u001f";
      int var6 = "y1\u0088S\u001eöiÄ%\u0083\u0005^S\u001d;# \u0018\u0018\u0087î\u0018\u001dT-ÆPõÔC»b\\±3|òÅ\u000fÝlþ<a\u0002\u009cÏ\u000f¤\u0010-wp\u0003\u000b\u0080§\u0002>ïe\u009f\u0092ÎFz Y$ NHä\u0088\u009azÍbXSR\níó\u0010^¼Ì*áslÕó{GÝ\u0084£ É%\u0011\u0006b\u0096±\"\rºX\u0002Ô\u0015X\u008cÌúìÂçûöZB g\u0099å7·\\\u0018@(ÄÄ\u009d\u009a\u007fÈÆ\u0005*[ôådµ2UîÓ¬9As\u0010\u001f\u009cJZq|\u0086ð¥¯r\u0091-¹XI\u0018Ö\u008b§7é$B\u009a)oWkÂKâÝ¶ \u0084ÚQ½Ýø\u0010\"\u00902ö9Å\u0099o=Ðª¦p\u0097 ÿ\u0010\u0012½\\ÿÁHÑxüz³ª4IÂ\u0099\u0010\u009d\u0089\"5\u0010s°j\\¤\u008a\u009aØt\\\u001f"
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
                     B = new kR(var11);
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

                  var4 = "\tLóTæ\u0001ûU\u0013\u0001.P\u000e\u0086\t\u0094§9\u0002³\u009fr´¤\u0085´èí\u000evÜÏ\u0018WÛ©f¿ú\u0017\n³\u000f\u0093ä i\u0006S:¸¹-)üù\u0083";
                  var6 = "\tLóTæ\u0001ûU\u0013\u0001.P\u000e\u0086\t\u0094§9\u0002³\u009fr´¤\u0085´èí\u000evÜÏ\u0018WÛ©f¿ú\u0017\n³\u000f\u0093ä i\u0006S:¸¹-)üù\u0083"
                     .length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5510;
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
         throw new RuntimeException("a/kR", var11);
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
         throw new RuntimeException("a/kR" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 54;
         case 1 -> 31;
         case 2 -> 37;
         case 3 -> 53;
         case 4 -> 9;
         case 5 -> 21;
         case 6 -> 40;
         case 7 -> 41;
         case 8 -> 3;
         case 9 -> 16;
         case 10 -> 56;
         case 11 -> 1;
         case 12 -> 27;
         case 13 -> 61;
         case 14 -> 35;
         case 15 -> 2;
         case 16 -> 0;
         case 17 -> 33;
         case 18 -> 25;
         case 19 -> 10;
         case 20 -> 59;
         case 21 -> 49;
         case 22 -> 34;
         case 23 -> 23;
         case 24 -> 57;
         case 25 -> 62;
         case 26 -> 24;
         case 27 -> 13;
         case 28 -> 52;
         case 29 -> 48;
         case 30 -> 63;
         case 31 -> 38;
         case 32 -> 18;
         case 33 -> 4;
         case 34 -> 30;
         case 35 -> 32;
         case 36 -> 55;
         case 37 -> 39;
         case 38 -> 5;
         case 39 -> 7;
         case 40 -> 8;
         case 41 -> 43;
         case 42 -> 47;
         case 43 -> 60;
         case 44 -> 12;
         case 45 -> 50;
         case 46 -> 58;
         case 47 -> 22;
         case 48 -> 17;
         case 49 -> 42;
         case 50 -> 28;
         case 51 -> 19;
         case 52 -> 36;
         case 53 -> 11;
         case 54 -> 46;
         case 55 -> 15;
         case 56 -> 29;
         case 57 -> 6;
         case 58 -> 20;
         case 59 -> 45;
         case 60 -> 26;
         case 61 -> 44;
         case 62 -> 51;
         default -> 14;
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
      f[0] = "y\tKo";
      f[1] = "\u0011~^\u000e";
      f[2] = "\u0019h8i";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = "[\f~i*)P\u0003o&M+U\bpGq1~\u000bJgq+U\u001eMpg A\u0019agj";
      f[5] = "e\\]]";
      f[6] = "<I Q";
      f[7] = "_+^d";
      f[8] = "n_m}";
      f[9] = "\u0000\u0010\r/";
      f[10] = "c\u007fF4";
      f[11] = "\u007ftvs";
      f[12] = "kJ=,";
      f[13] = "\u000f\u001fb<Zb\u0004\u0010ss;l\u000f\u001bw)";
      f[14] = "\u0016b(\f2\u001dDrcq\u000fz\u0004a)\b#\u0000\f~e";
      f[15] = "%b-0)\rwrfM3j7a,48\u0010?~`";
      f[16] = "f16I&9a;aZI&[65\u001d$0=1?J7";
      f[17] = ";f2DXnivy9{\t)e3@Is!z\u007f";
      f[18] = "\u0005x[x<[Se@nLY<%F0vU\u0006r\u001c~#8\u0007!Eqr\u0005LtNeL";
      f[19] = "x1vBPH.,mT ZAjj\u0007\u0011Kq-3Q\u0011+{1=\u0001M\u0011,ksT \u001b.,uRC\u0011 -i;";
      f[20] = "\u0000\u0007Ox=pR\u0017\u0004\u0005\u001ehk\u0005Fu'e\u0011\rY9";
      f[21] = "G$\u0007\u0018\"J\u00154Le9-U'\u0006\u001c3W]8J";
      f[22] = "y&,\u0018|T/;7\u000e\f^@}m\r0U8*i\r37|z:]nO+~:^\f";
      f[23] = "n{?U\u001c\u0005<kt(\u0010b|x>Q\r\u0018tgr";
      f[24] = "\u0004\u0019(\u0000<ZC@~\u0000\\\u00048A,N>PR\u0016q\n7j";
      f[25] = "\u0010\u0014aJD|\u0017\u001e6Y+u-\u0013b\u001eFuK\u0014hIU";
      f[26] = "\u000e}\u0003\u007f6/\twTlY\n3z\u0000+4&U}\n|'";
      f[27] = "OS\u0013\u0010H2\b\nE\u0010([s\u000bKHJ3\u0013\u0004UEX\u0002";
      f[28] = "dDw\u0000R\u00036T<}`dvGv\u0004C\u001e~X:";
      f[29] = "R\u0019TC`T\u0015@\u0002C\u0000.n@\t\u0019<\n\u0001@\u0014\u001ccd";
      f[30] = "\u0013;\u0011e$\u001eA+Z\u0018&y\u00018\u0010a5\u0003\t'\\";
      f[31] = "\u001eW7;\u0007HHJ,-wb'\f+~FK\u0017Kr(F+";
      f[32] = "hisZ%J>thLURQ2o\u001fdIau6Id)ki8\u00198\u0013<3vLU\u0019lu5\u001a3O6lk#";
      f[33] = "<YtHQRnI?5u5iFlW\u0003UfXaE";
      f[34] = "oPz\u0013lI9Ma\u0005\u001cuV\rg[&GlZ=\u0015s*m\td\u001a\"\u0017&\\o\u000e\u001c";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kR.class.getClassLoader());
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
            var12 = f(941431176809264L, 0L);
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
            var23 = f(941431176809264L, 0L);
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
            var23 = f(941431176809264L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'c' && var8 != 162 && var8 != 220 && var8 != 231) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 207) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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
         throw new RuntimeException("a/kR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
