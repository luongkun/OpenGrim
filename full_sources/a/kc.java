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

public class kc extends Z2<qC> {
   public static final kc D;
   private static final long a = odd.IV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[33];
   private static final String[] g = new String[33];

   private kc(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"n">(7711, 3072998278642234156L ^ var1),
            List.of(
               new rr(a<"n">(21110, 3254916479494799169L ^ var1), new lR(b<"õ">(9066297118776587394L, var1), null, false), false),
               new rr(a<"n">(27821, 1739582719403655577L ^ var1), new lR(b<"õ">(9066591608217736699L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"n">(14314, 1753327397989702357L ^ var1), null),
               new Bn(a<"n">(6026, 1162432421198428858L ^ var1), null),
               new Bn(a<"n">(8526, 4223702985086880880L ^ var1), null),
               new Bn(a<"n">(20927, 6500620048256384131L ^ var1), null),
               new Bn(a<"n">(29734, 3886035406992349459L ^ var1), null),
               new Bn(a<"n">(6462, 8757806422660314115L ^ var1), null),
               new Bn(a<"n">(31482, 3504101617965275084L ^ var1), null),
               new Bn(a<"n">(28251, 5135021571134620521L ^ var1), new lR(b<"õ">(9066297118776587394L, var1), null, false)),
               new Bn(a<"n">(19084, 5258827524993329085L ^ var1), null)
            )
         ),
         qC.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My Q(qC var1, int var2) {
      long var3 = a ^ 18479034442750L;

      try {
         switch (var2) {
            case 0:
               return b<"ä">(var1, 3209074634715713515L, var3);
            case 1:
               return b<"ä">(var1, 3209584318013901469L, var3);
            default:
               throw b<"b">(this, var2, 3209391138022697696L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ù">(var5, 3209449451732342003L, var3);
      }
   }

   public f3 n(qC var1, int var2) {
      long var3 = a ^ 15723247016759L;

      try {
         switch (var2) {
            case 0:
               return b<"ä">(var1, 1459304230884446277L, var3);
            case 1:
               return b<"ä">(var1, 1460253752735851786L, var3);
            case 2:
               return b<"ä">(var1, 1461396718505392149L, var3);
            case 3:
               return b<"ä">(var1, 1459791902490960138L, var3);
            case 4:
               return b<"ä">(var1, 1459852422451313614L, var3);
            case 5:
               return b<"ä">(var1, 1459870723576684694L, var3);
            case 6:
               return b<"ä">(var1, 1459533694039420638L, var3);
            case 7:
               return b<"ä">(var1, 1459439616650163859L, var3);
            case 8:
               return b<"ä">(var1, 1459649951016897608L, var3);
            default:
               throw b<"b">(this, var2, 1459472695407521800L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ù">(var5, 1460116013471312954L, var3);
      }
   }

   public qC w() {
      return new qC();
   }

   static {
      long var9 = a ^ 2622520917115L;
      long var11 = var9 ^ 120088654905772L;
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
      String var4 = "\u009a\u0086{\u0014×G¢òåË\u001c¸@3mÿ\u0007ÑÓëm8\u0004f\n\u0013lïàúj\r g'³*ÍÐ¤Üã\u0081\u000er\u008fæ)\u001e\u0018í\u008a!IôÍ?µlT\u0010-,³Ô\u0010\u0094èM«U\u009a\u0091\u0089\u007f\u009fÅFáècv èK\u001eÂ\u009ctu\u008f\b\u008eÀ3\u009ckZ\u0091©Û¹ïD©¿P´)[Û\u0097ÚÔ^\u0010¸þ\"\u000fýlA\u009a\u000e3õU*\u001eB\t\u0018Ïªöóæ\u008bNUú\u0081ª0u\u0018ç\u0002Ùæ=nÍÖ¯5\u0010\u0080Ú\u0003xe9\u0085¤\u0017Ä`o¯6\u001d\u001e\u0010\u0000p\u001en½\u000e\u0083fâv\u0092ªVí\u0017\u008f\u0018¼\u001eYjÙÑUð_¬2c\u0007\u008aÚÕ;w¦C\u001cúT¯\u0018ã(è(ÙU\\ x¥\u0093Ô)í¿3ì\u0097\u009fV\u0001à®¬";
      int var6 = "\u009a\u0086{\u0014×G¢òåË\u001c¸@3mÿ\u0007ÑÓëm8\u0004f\n\u0013lïàúj\r g'³*ÍÐ¤Üã\u0081\u000er\u008fæ)\u001e\u0018í\u008a!IôÍ?µlT\u0010-,³Ô\u0010\u0094èM«U\u009a\u0091\u0089\u007f\u009fÅFáècv èK\u001eÂ\u009ctu\u008f\b\u008eÀ3\u009ckZ\u0091©Û¹ïD©¿P´)[Û\u0097ÚÔ^\u0010¸þ\"\u000fýlA\u009a\u000e3õU*\u001eB\t\u0018Ïªöóæ\u008bNUú\u0081ª0u\u0018ç\u0002Ùæ=nÍÖ¯5\u0010\u0080Ú\u0003xe9\u0085¤\u0017Ä`o¯6\u001d\u001e\u0010\u0000p\u001en½\u000e\u0083fâv\u0092ªVí\u0017\u008f\u0018¼\u001eYjÙÑUð_¬2c\u0007\u008aÚÕ;w¦C\u001cúT¯\u0018ã(è(ÙU\\ x¥\u0093Ô)í¿3ì\u0097\u009fV\u0001à®¬"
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
                     D = new kc(var11);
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

                  var4 = "\u0086\u009f,Ô\u0081\u0010'ù°ß\u0083ÛQÀÞ\u0003 \u0004\u009e\u0007áW¦\u000b~\u0089As»²;j\u0090\tHu{ä×\u009b\u0015´\u009cÁÑ.\u001c\u007fù";
                  var6 = "\u0086\u009f,Ô\u0081\u0010'ù°ß\u0083ÛQÀÞ\u0003 \u0004\u009e\u0007áW¦\u000b~\u0089As»²;j\u0090\tHu{ä×\u009b\u0015´\u009cÁÑ.\u001c\u007fù"
                     .length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4322;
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
         throw new RuntimeException("a/kc", var11);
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
         throw new RuntimeException("a/kc" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 8;
         case 1 -> 50;
         case 2 -> 10;
         case 3 -> 29;
         case 4 -> 17;
         case 5 -> 38;
         case 6 -> 56;
         case 7 -> 24;
         case 8 -> 9;
         case 9 -> 48;
         case 10 -> 14;
         case 11 -> 35;
         case 12 -> 30;
         case 13 -> 32;
         case 14 -> 57;
         case 15 -> 51;
         case 16 -> 11;
         case 17 -> 43;
         case 18 -> 22;
         case 19 -> 25;
         case 20 -> 19;
         case 21 -> 23;
         case 22 -> 44;
         case 23 -> 12;
         case 24 -> 4;
         case 25 -> 18;
         case 26 -> 20;
         case 27 -> 41;
         case 28 -> 59;
         case 29 -> 36;
         case 30 -> 52;
         case 31 -> 33;
         case 32 -> 2;
         case 33 -> 21;
         case 34 -> 55;
         case 35 -> 15;
         case 36 -> 27;
         case 37 -> 31;
         case 38 -> 28;
         case 39 -> 53;
         case 40 -> 1;
         case 41 -> 3;
         case 42 -> 39;
         case 43 -> 45;
         case 44 -> 49;
         case 45 -> 7;
         case 46 -> 54;
         case 47 -> 0;
         case 48 -> 60;
         case 49 -> 42;
         case 50 -> 34;
         case 51 -> 61;
         case 52 -> 47;
         case 53 -> 62;
         case 54 -> 5;
         case 55 -> 58;
         case 56 -> 63;
         case 57 -> 13;
         case 58 -> 16;
         case 59 -> 46;
         case 60 -> 37;
         case 61 -> 6;
         case 62 -> 26;
         default -> 40;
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
      f[0] = "gl\u0014^";
      f[1] = ")s\u00132";
      f[2] = "$Y\u001e'";
      f[3] = "3xI#";
      f[4] = "\u001b\\?K";
      f[5] = int.class;
      g[5] = "java/lang/Integer";
      f[6] = "\u001cP\u0010\u0005?\u0014\u0017_\u0001JX\u0016\u0012T\u001e+d\f9W$\u000bd\u0016\u0012B#\u001cr\u001d\u0006E\u000f\u000b\u007f";
      f[7] = "+\\TJ";
      f[8] = "Tt\u001fp";
      f[9] = "_\u001fi2";
      f[10] = "T,Y&";
      f[11] = "w/\u0019'";
      f[12] = "]g'\u000e";
      f[13] = "r\u000eK\u0006-9y\u0001ZIL7r\n^\u0013";
      f[14] = "65iuSDuk2v9|\f5<f\\\u001fsf>cI";
      f[15] = "\u0006X\u0004?.\u0019\\V8iI\u0004QO\u0000v.\u0003IH83s\u000bC\u0005\u0004pq\u0012\u00045\u0007qv\u0010UE[31J8";
      f[16] = "l\u000b2F-&/UiEG9V\u000bgU\"})XeP7";
      f[17] = "\u001aJ)\tQeD\u0018m\r/r*\u0011\u007fMVuDO-\tR";
      f[18] = "]s)v48Zk.N6b\"!:4=.N}*63";
      f[19] = "\u0018=\u001fR-\u0015B3#\u001dJ\bO*\u001b\u001b-\u000fW-#";
      f[20] = "@5BR\t~\u0003k\u0019QcXz5\u0017A\u0006%\u0005f\u0015D\u0013";
      f[21] = "o\u0006\u007fGZS5\bC\u0016=\rk\u001b8G\u0001Ni\u0002\u007fw\u0001_a\u00132\u0017VI*\bC";
      f[22] = ")~EbN0.fBZL\bV)U1\b*jk[>\n";
      f[23] = "\u0012\u000bh\u0013i\tQU3\u0010\u0003/W1n\u0015\u007f\n\u0015N=\u0017z\u001f";
      f[24] = "*'FS]\u0004iy\u001dP7\u001a\u0010'\u0013@R_ot\u0011EG";
      f[25] = "JP\u0003P+C\t\u000eXSAJpPVC$\u0018\u000f\u0003TF1";
      f[26] = "\txH\u0015\u0000_W*\f\u0011~r9#\u001eQ\u0007OW}L\u0015\u0003";
      f[27] = "7hS\u0016]Ft6\b\u00157q\rh\u0006\u0005R\u001dr;\u0004\u0000G";
      f[28] = "?YU0W,eWii0rqW\u0017eM>sR\u001b\u0000\f>bJ\f}@<gFi";
      f[29] = "a1uE\u001a<;?I*}be,2EA!g5uuA0o$8\u0015\u0016&$?I";
      f[30] = "N\u000bi\u000e$\\\rU2\rN[t\u000b<\u001d+\u0007\u000bX>\u0018>";
      f[31] = "g7k>o?$i0=\u0005\u001e]2:lkfd`o+t";
      f[32] = "GvT_#5\u001dxh6D(\u0010aP\u0016#/\bfhS~'\u0002+T\u0010|>E\u001bU\f-*\u001e*U\u000b'7y";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kc.class.getClassLoader());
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
            var12 = f(965412225554046L, 0L);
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
            var23 = f(965412225554046L, 0L);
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
            var23 = f(965412225554046L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 228 && var8 != 214 && var8 != 245 && var8 != 199) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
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
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/kc" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
