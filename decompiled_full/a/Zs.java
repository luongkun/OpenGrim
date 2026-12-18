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

public class Zs extends Z2<qH> {
   public static final Zs l;
   private static final long a = odd.iM(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[36];
   private static final String[] g = new String[36];

   private Zs(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"z">(8431, 887487750384034706L ^ var1),
            List.of(
               new rr(a<"z">(27393, 4132804227038668923L ^ var1), new lR(b<"£">(-2799763267863100144L, var1), null, false), false),
               new rr(a<"z">(21976, 1214429521449670314L ^ var1), new lR(b<"£">(-2800038556614669433L, var1), null, false), false),
               new rr(
                  a<"z">(11524, 8442304055166316156L ^ var1),
                  new lR(b<"£">(-2798482027350792574L, var1), a<"z">(21879, 3736851185621849611L ^ var1), true),
                  false
               )
            ),
            List.of(
               new Bn(a<"z">(29242, 315241839446192452L ^ var1), null),
               new Bn(a<"z">(5278, 1201491684998125547L ^ var1), null),
               new Bn(a<"z">(15480, 9011583281171742476L ^ var1), null),
               new Bn(a<"z">(1701, 2894352714449520082L ^ var1), null),
               new Bn(a<"z">(4669, 9094636498046783814L ^ var1), null),
               new Bn(a<"z">(31290, 714464287084869955L ^ var1), null),
               new Bn(a<"z">(10720, 1603650722543708822L ^ var1), null),
               new Bn(a<"z">(22655, 4899150993357789952L ^ var1), null)
            )
         ),
         qH.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 65472554406251L;
      return List.of(b<"£">(8627650222393321719L, var1));
   }

   public My l(qH var1, int var2) {
      long var3 = a ^ 46664876503237L;

      try {
         switch (var2) {
            case 0:
               return b<"j">(var1, 6201568090753047566L, var3);
            case 1:
               return b<"j">(var1, 6205539809899386952L, var3);
            case 2:
               return b<"j">(var1, 6201691368580611364L, var3);
            default:
               throw b<"M">(this, var2, 6201993555607224544L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ã">(var5, 6202256829928854217L, var3);
      }
   }

   public f3 t(qH var1, int var2) {
      long var3 = a ^ 79313911670970L;

      try {
         switch (var2) {
            case 0:
               return b<"j">(var1, -8183628303250860257L, var3);
            case 1:
               return b<"j">(var1, -8187245649907751729L, var3);
            case 2:
               return b<"j">(var1, -8183828221253860178L, var3);
            case 3:
               return b<"j">(var1, -8183527955060462139L, var3);
            case 4:
               return b<"j">(var1, -8183580274238576517L, var3);
            case 5:
               return b<"j">(var1, -8183339682549138033L, var3);
            case 6:
               return b<"j">(var1, -8183205742985454005L, var3);
            case 7:
               return b<"j">(var1, -8183095888256027318L, var3);
            default:
               throw b<"M">(this, var2, -8183897849015118391L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ã">(var5, -8183684929502934346L, var3);
      }
   }

   public qH J() {
      return new qH();
   }

   static {
      long var9 = a ^ 90990471178645L;
      long var11 = var9 ^ 49129760469172L;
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
      String var4 = "é\u0013Ðm\u0089Åôxìnüó åñ\u0088\u0010E\u0096e\u0091-Úà&èÛOc4xe0\u0010\u0082\u0019Ýà¯x\u0013ãFnùãqÀ û ä«ÑÍÑ÷\fL\u008fñ>\u001fñJÆ+Qh¡Ýi³»\u0007ì3Ë3ñ\u0096î8\u0010xn¬\bÞÀ¢·\u009b¯D¡T\u0083h.\u0018gÌu\u001aR$RZ\u008d«\r!PnS¢e\u0007Ú\u0000=F\u0005(\u0010ô \u0080\u0016{\u0001,}×\u0091#j@`\u009f5\u0018ý°%\u0007t¾àH\fJ`êq;\u0019\u009a\u0081àÝ·¹ôªV\u0018Ã\u007féoD\u0095Ý,A\u0016(E\u0018\u008f9u\u0088hÏs¦´\u009e\u0087 îf\u0090\u008c\u0002j§·®]Oý¯is\u0094\u0099|Ä\u0092ÇYi\u000bö§Ê\r\u001c'ñ> cÁ\u001e\u0007 S\u008fÙ;\u008cþ\u0097\u00adr\u0081'\u0018\u0018¬#\\^<\u0095¥·ÍÓ\\\u0005\u001d]";
      int var6 = "é\u0013Ðm\u0089Åôxìnüó åñ\u0088\u0010E\u0096e\u0091-Úà&èÛOc4xe0\u0010\u0082\u0019Ýà¯x\u0013ãFnùãqÀ û ä«ÑÍÑ÷\fL\u008fñ>\u001fñJÆ+Qh¡Ýi³»\u0007ì3Ë3ñ\u0096î8\u0010xn¬\bÞÀ¢·\u009b¯D¡T\u0083h.\u0018gÌu\u001aR$RZ\u008d«\r!PnS¢e\u0007Ú\u0000=F\u0005(\u0010ô \u0080\u0016{\u0001,}×\u0091#j@`\u009f5\u0018ý°%\u0007t¾àH\fJ`êq;\u0019\u009a\u0081àÝ·¹ôªV\u0018Ã\u007féoD\u0095Ý,A\u0016(E\u0018\u008f9u\u0088hÏs¦´\u009e\u0087 îf\u0090\u008c\u0002j§·®]Oý¯is\u0094\u0099|Ä\u0092ÇYi\u000bö§Ê\r\u001c'ñ> cÁ\u001e\u0007 S\u008fÙ;\u008cþ\u0097\u00adr\u0081'\u0018\u0018¬#\\^<\u0095¥·ÍÓ\\\u0005\u001d]"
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
                     l = new Zs(var11);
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

                  var4 = "dð=±\u0012\u001979Of÷;\u0007hT+\u001bÃ÷ \u0015\\\u009cæ°ø¦ÄS©\u009fK Å&ÀÞ¸\u0006\u0084dp^o]\u0082â\u0016$\u0094)u²»x¯%\u0018ÞË\u0017~\u0080-ß";
                  var6 = "dð=±\u0012\u001979Of÷;\u0007hT+\u001bÃ÷ \u0015\\\u009cæ°ø¦ÄS©\u009fK Å&ÀÞ¸\u0006\u0084dp^o]\u0082â\u0016$\u0094)u²»x¯%\u0018ÞË\u0017~\u0080-ß"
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23135;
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
         throw new RuntimeException("a/Zs", var11);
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
         throw new RuntimeException("a/Zs" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 41;
         case 1 -> 50;
         case 2 -> 11;
         case 3 -> 52;
         case 4 -> 48;
         case 5 -> 29;
         case 6 -> 46;
         case 7 -> 32;
         case 8 -> 17;
         case 9 -> 30;
         case 10 -> 31;
         case 11 -> 37;
         case 12 -> 18;
         case 13 -> 0;
         case 14 -> 45;
         case 15 -> 22;
         case 16 -> 47;
         case 17 -> 40;
         case 18 -> 28;
         case 19 -> 61;
         case 20 -> 36;
         case 21 -> 38;
         case 22 -> 43;
         case 23 -> 58;
         case 24 -> 4;
         case 25 -> 35;
         case 26 -> 42;
         case 27 -> 49;
         case 28 -> 8;
         case 29 -> 27;
         case 30 -> 20;
         case 31 -> 34;
         case 32 -> 23;
         case 33 -> 3;
         case 34 -> 5;
         case 35 -> 53;
         case 36 -> 13;
         case 37 -> 1;
         case 38 -> 51;
         case 39 -> 56;
         case 40 -> 59;
         case 41 -> 19;
         case 42 -> 57;
         case 43 -> 55;
         case 44 -> 24;
         case 45 -> 12;
         case 46 -> 21;
         case 47 -> 2;
         case 48 -> 33;
         case 49 -> 14;
         case 50 -> 60;
         case 51 -> 10;
         case 52 -> 7;
         case 53 -> 44;
         case 54 -> 9;
         case 55 -> 26;
         case 56 -> 62;
         case 57 -> 15;
         case 58 -> 63;
         case 59 -> 6;
         case 60 -> 25;
         case 61 -> 39;
         case 62 -> 16;
         default -> 54;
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
      f[0] = "\u001df)l";
      f[1] = "\u001f/\\?";
      f[2] = ".\u0016tR";
      f[3] = "A{\u0010v";
      f[4] = "\u001dFSG";
      f[5] = int.class;
      g[5] = "java/lang/Integer";
      f[6] = "XK\"p\u0000\"SD3?g VO,^[:}L\u0016~[ VY\u0011iM+B^=~@";
      f[7] = "\u0002B$_";
      f[8] = "jUr\u001e";
      f[9] = "3($h";
      f[10] = "ME\u0015v";
      f[11] = "<Qqr";
      f[12] = "\u001739\u001e";
      f[13] = "J\u000b\u0010t";
      f[14] = "`E\u0014\u001d\u0014\u001akJ\u0005Ru\u0014`A\u0001\b";
      f[15] = "b|XZM4srX%WNb|XZM4srX";
      f[16] = "v5M6kX&1@.\u0002jO7\u0017\"xF6\u007fA8~";
      f[17] = "o%\u0014\u0012c:,z\u0007\u001b\u0001WR%@\u0012hhbf\u001f\u0001a";
      f[18] = "Zr&!l\u001d\u0002-''\\K`*4=&\u0019\to>a$\"Za'%gK\u001fk{'\\";
      f[19] = "7\t\u0002tJ\u000bg\r\u000fl#\u001e\u000e\u000bX`Y\u0015wC\u000ez_";
      f[20] = "*)1ke(iv\"b\u0007a\u0017)eknz'j:xg";
      f[21] = "3\u001b|[;\"kD}]\u000b_\tG&Lb'f\u001ez\u001dv\u001d";
      f[22] = "$KR\u00030\u0018|\u0014S\u0005\u0000[\u001e\u0017\b\u0014i\u001dqNTE}'%OPAaN/J\u000e\f\u0000\u0019fMPLk\u001caU@}";
      f[23] = ",t\u0013\u0005\u0015!t+\u0012\u0003%\u007f\u0016-\u0016\u001a\u0019\u007f\u007f'\u0013DT\u001e*(\u0013A\u0019}tv\u001d\u0007%";
      f[24] = "\u001cl]\u0004LeE0\f\u0010vV_U\u000bQ\u001an]3D\\G:";
      f[25] = "B\u001c\u0005g\u001d\u001a\u0012\u0018\b\u007ft6{\u001e_s\u000e\u0004\u0002V\ti\b";
      f[26] = "9=e&\u0013\u001a`a42))I\u0004<qH\u0007lg`,\u0015\n";
      f[27] = "\\(gk.\u0018\f,jsG4\u001a\u0010?77\u000e\u0017iwa-\b";
      f[28] = "oiQ'F\t?m\\?/\u001dVk\u000b3U\u0017/#])S";
      f[29] = "\"TE\u0019DnrPH\u0001-m\u001bV\u001f\rWpb\u001eI\u0017Q";
      f[30] = "xe%\u0017-i :$\u0011\u001d\tB< \b!7+6%VlV~9%S!5 g+\u0015\u001d";
      f[31] = "\u0000\u0010,eZ^P\u0014!}3c9\u0012vqI@@Z kO";
      f[32] = "\u007f\u0002qa4B/\u0006|y]OF\u0000+u'\\?H}o!";
      f[33] = "\u0007E^\u001b\u0014:_\u001a_\u001d$a=\u0019\u0004\fM?R@X]Y\u0005\u0006A\\YEl\fD\u0002\u0014$4QMV\u0015\u001dnG@Fe";
      f[34] = "!\u0007DI\u0019/bXW@{U\u001c\u0007\u0010I\u0012},DOZ\u001b";
      f[35] = "~9(\u0004r1.=%\u001c\u001b\u001aG1'\u000f{c\u007fl,\u0010w";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Zs.class.getClassLoader());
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
            var12 = f(1025756279072393L, 0L);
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
            var23 = f(1025756279072393L, 0L);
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
            var23 = f(1025756279072393L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'j' && var8 != 'V' && var8 != 163 && var8 != 212) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 195) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'j') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 163) {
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
         throw new RuntimeException("a/Zs" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
