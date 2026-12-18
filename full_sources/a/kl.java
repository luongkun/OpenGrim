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

public class kl extends Z2<Iv> {
   public static final kl A;
   private static final long a = odd.MW(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[33];
   private static final String[] g = new String[33];

   private kl(int var1, int var2, char var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new C7(
            a<"m">(12025, 3785527749010213633L ^ var4),
            List.of(
               new rr(
                  a<"m">(462, 3656288433662387263L ^ var4),
                  new lR(b<"ß">(-1088792103819355288L, var4), a<"m">(18180, 6793536767132869363L ^ var4), true),
                  false
               ),
               new rr(a<"m">(24988, 6957362196754072678L ^ var4), new lR(b<"ß">(-1089740291567014220L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"m">(25207, 6975718382983284610L ^ var4), null),
               new Bn(a<"m">(28893, 1946146146393888038L ^ var4), null),
               new Bn(a<"m">(7963, 4186991795193707247L ^ var4), null),
               new Bn(a<"m">(22180, 5249390079224099668L ^ var4), null),
               new Bn(a<"m">(8883, 3136839111023314753L ^ var4), null),
               new Bn(a<"m">(13498, 9041303998676357443L ^ var4), null),
               new Bn(a<"m">(22455, 2296804509804573249L ^ var4), null),
               new Bn(a<"m">(24330, 1534689155351427833L ^ var4), null)
            )
         ),
         Iv.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 99652021588945L;
      return List.of(b<"ß">(8628119495373264829L, var1));
   }

   public My m(Iv var1, int var2) {
      long var3 = a ^ 108308585166442L;

      try {
         switch (var2) {
            case 0:
               return b<"U">(var1, -3312492602342950201L, var3);
            case 1:
               return b<"U">(var1, -3311454006601566706L, var3);
            default:
               throw b<"X">(this, var2, -3312715996988186656L, var3);
         }
      } catch (Pl var5) {
         throw b<"ä">(var5, -3314473741412639904L, var3);
      }
   }

   public f3 k(Iv var1, int var2) {
      long var3 = a ^ 27098712451682L;

      try {
         switch (var2) {
            case 0:
               return b<"U">(var1, 5624816398696260972L, var3);
            case 1:
               return b<"U">(var1, 5624392300961262296L, var3);
            case 2:
               return b<"U">(var1, 5622947417315076354L, var3);
            case 3:
               return b<"U">(var1, 5624260907167252859L, var3);
            case 4:
               return b<"U">(var1, 5624217153795680653L, var3);
            case 5:
               return b<"U">(var1, 5624319645922216164L, var3);
            case 6:
               return b<"U">(var1, 5624500274521780696L, var3);
            case 7:
               return b<"U">(var1, 5624660311507288634L, var3);
            default:
               throw b<"X">(this, var2, 5623941457664102880L, var3);
         }
      } catch (Pl var5) {
         throw b<"ä">(var5, 5622996565269596008L, var3);
      }
   }

   public Iv Q() {
      return new Iv();
   }

   static {
      long var9 = a ^ 43378174637557L;
      long var10001 = var9 ^ 121667939091729L;
      int var11 = (int)((var9 ^ 121667939091729L) >>> 32);
      int var12 = (int)((var9 ^ 121667939091729L) << 32 >>> 48);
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
      String[] var7 = new String[12];
      int var5 = 0;
      String var4 = "\u0085Á$K\u0013ÄÔµø\u001e¿$cÉpÒä\u0003j\rQµ£+\u0010D5YÎ/\u001b\\lÄãeü\bÐå»\u0018\u009a>¨$,Ûöv4Ç\u0013âA\u0011e\u0089\u009ce\u001e]ë&\u0017ò\u0010ß\u0092ãYfë»ñï¢ª)þ-KÍ\u0018§vã\u0007¼\rý§\u0006xaè2VB\u0082Ä$\u0019\u0016\u009aI>Ä\u0010\u0013\u000b&m9\u0017zÛQ³Ï§ív\u0006Õ\u0018î\u0000é\u0085BSjÜääjQU\u0015Ðâ»}x/·«cÄ\u0010dY¢\u0016Ü(6G\u009e,\u0099\u000bÝ\u0006Ð×\u0010.\u001c\u0084ÄÜ\f\u00adñ\r\u000f!Mie\u009f¸ \u0093\t¾\u0084 ß\u000e¥\u007f½çwDuóùSS\u001a<\u0099£\u001añ\u008fù \u000fì\u0091\u000fn";
      int var6 = "\u0085Á$K\u0013ÄÔµø\u001e¿$cÉpÒä\u0003j\rQµ£+\u0010D5YÎ/\u001b\\lÄãeü\bÐå»\u0018\u009a>¨$,Ûöv4Ç\u0013âA\u0011e\u0089\u009ce\u001e]ë&\u0017ò\u0010ß\u0092ãYfë»ñï¢ª)þ-KÍ\u0018§vã\u0007¼\rý§\u0006xaè2VB\u0082Ä$\u0019\u0016\u009aI>Ä\u0010\u0013\u000b&m9\u0017zÛQ³Ï§ív\u0006Õ\u0018î\u0000é\u0085BSjÜääjQU\u0015Ðâ»}x/·«cÄ\u0010dY¢\u0016Ü(6G\u009e,\u0099\u000bÝ\u0006Ð×\u0010.\u001c\u0084ÄÜ\f\u00adñ\r\u000f!Mie\u009f¸ \u0093\t¾\u0084 ß\u000e¥\u007f½çwDuóùSS\u001a<\u0099£\u001añ\u008fù \u000fì\u0091\u000fn"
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
                     A = new kl(var11, var12, (char)var13);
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

                  var4 = "bé+ÔÀ\u008bR\u000b·\u0017¡Ã\u001b\u0001y\u0003\u00113X\u000f\u0098sËA SðHm\u001dæmÅX¹Zd\u009e\u001buº0%5c\u0093qhä ø\nÈ\u0080è>\u0000";
                  var6 = "bé+ÔÀ\u008bR\u000b·\u0017¡Ã\u001b\u0001y\u0003\u00113X\u000f\u0098sËA SðHm\u001dæmÅX¹Zd\u009e\u001buº0%5c\u0093qhä ø\nÈ\u0080è>\u0000"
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5396;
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
         throw new RuntimeException("a/kl", var11);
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
         throw new RuntimeException("a/kl" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 21;
         case 1 -> 10;
         case 2 -> 15;
         case 3 -> 41;
         case 4 -> 40;
         case 5 -> 32;
         case 6 -> 7;
         case 7 -> 42;
         case 8 -> 9;
         case 9 -> 0;
         case 10 -> 62;
         case 11 -> 4;
         case 12 -> 46;
         case 13 -> 31;
         case 14 -> 45;
         case 15 -> 48;
         case 16 -> 61;
         case 17 -> 39;
         case 18 -> 44;
         case 19 -> 26;
         case 20 -> 13;
         case 21 -> 58;
         case 22 -> 63;
         case 23 -> 35;
         case 24 -> 56;
         case 25 -> 36;
         case 26 -> 5;
         case 27 -> 14;
         case 28 -> 53;
         case 29 -> 57;
         case 30 -> 49;
         case 31 -> 60;
         case 32 -> 24;
         case 33 -> 28;
         case 34 -> 22;
         case 35 -> 33;
         case 36 -> 25;
         case 37 -> 11;
         case 38 -> 23;
         case 39 -> 19;
         case 40 -> 3;
         case 41 -> 38;
         case 42 -> 1;
         case 43 -> 30;
         case 44 -> 6;
         case 45 -> 27;
         case 46 -> 54;
         case 47 -> 17;
         case 48 -> 8;
         case 49 -> 18;
         case 50 -> 43;
         case 51 -> 50;
         case 52 -> 16;
         case 53 -> 12;
         case 54 -> 47;
         case 55 -> 51;
         case 56 -> 59;
         case 57 -> 34;
         case 58 -> 20;
         case 59 -> 37;
         case 60 -> 29;
         case 61 -> 52;
         case 62 -> 2;
         default -> 55;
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
      f[0] = "H-n\u0015";
      f[1] = "\\u\u0001I";
      f[2] = "f\u001a\u00168";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = "=\u001cbD";
      f[5] = "~y\u0017\u0013";
      f[6] = "\u0001[K=";
      f[7] = "u}\u0016\u0000";
      f[8] = "\u001ed)\n x\u0015k8EGz\u0010`'${`;c\u001d\u0004{z\u0010v\u001a\u0013mq\u0004q6\u0004`";
      f[9] = "\u0006A}l";
      f[10] = "z\u0014Ca";
      f[11] = "#&}g";
      f[12] = "ID\u0013(";
      f[13] = "PsS\u001fQP[|BP0^PwF\n";
      f[14] = "7zr;-7z:tc@U\u000b~to8owz{b!";
      f[15] = "30\u001e\u0019\u0000Yud\u001a\u0002e_\n<\u001b\u0003\u0015\u00062k\u0019B\u000f67=]\tU\u000e`?\u001c\u0013e";
      f[16] = "PYC2jCW\f\u000f\r}(PYC2jCW\f\u000f";
      f[17] = "}T$8y\u00190\u0014\"`\u0014\\AP\"llA=T-au";
      f[18] = "\\fMQ'S\u001a2IJBYen\u001aO%G\u0005)\u0005\u0001/<_kLN~\u0005\u001chHPB\fY,\u001fH,GZ9\u00051";
      f[19] = "\u0003{?\u0007Q}Ddq\r*FT\u0015\u007f\f\u0014~D.p\u0005\u0012{";
      f[20] = " \u0015\f\u001d\u0005\u0000mU\nEh|\u001c\u0011\nI\u0010X`\u0015\u0005D\t";
      f[21] = "*-:\u0002~xztp\u0011\u000f\u0019\u001ayo_c5&)6\u0015p";
      f[22] = "MEh&\u0010\"\u000b\u0011l=u\u0012tNm~\nqM\rnz\u0014MI\rm!\n,\rM;9u";
      f[23] = "\u000fZ11c+B\u001a7i\u000eWLbbgeoW\u001efhhv";
      f[24] = "\u0001+\raDlLk\u000b9)(=/\u000b5Q4A+\u00048H";
      f[25] = "A2qg|_\frw?\u0011\f}6w3i\u0007\u00012x>p";
      f[26] = "[\u0019\u001av\u0011b\u0016Y\u001c.|\u000fg\u001d\u001c\"\u0004:\u001b\u0019\u0013/\u001d";
      f[27] = "\u000eO3i\\wC\u000f511*2K5=I/NO:0P";
      f[28] = "olD\u000e\u0015L)8@\u0015p@Vd\u0013\u0010\u0017X6#\f^\u001d#laE\u0011L\u001a/bA\u000fp\u0018of@\u0000\u0017Clf\u0000n";
      f[29] = "nLmd~X(\u0018i\u007f\u001bVWGh<d\u000bn\u0004k8z7j\u0004hcdV.D>{\u001b";
      f[30] = "\u0019!1B\"\u001a\u001et}}\u0006q\u0019!1B\"\u001a\u001et}";
      f[31] = "\u000eV{e4BH\u0002\u007f~Qt7^,{6VW\u001935<-";
      f[32] = "cM\u000bro{.\r\r*\u0002\u0000_J\u0000!992N\u0003!y";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kl.class.getClassLoader());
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
            var12 = f(922540076258147L, 0L);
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
            var23 = f(922540076258147L, 0L);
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
            var23 = f(922540076258147L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'U' && var8 != 251 && var8 != 223 && var8 != 245) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'X') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 228) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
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
         throw new RuntimeException("a/kl" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
