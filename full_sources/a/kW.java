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

public class kW extends Z2<IN> {
   public static final kW T;
   private static final long a = odd.ZW(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[33];
   private static final String[] g = new String[33];

   private kW(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"j">(10406, 8496363816537590535L ^ var1),
            List.of(
               new rr(a<"j">(11426, 1323501139821399810L ^ var1), new lR(b<"ð">(-5233537837050912331L, var1), null, false), false),
               new rr(a<"j">(27791, 3911232546376273708L ^ var1), new lR(b<"ð">(-5234455122265830762L, var1), null, false), false),
               new rr(a<"j">(12930, 1311080177992241440L ^ var1), new lR(b<"ð">(-5233537837050912331L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"j">(21113, 4365735258208825811L ^ var1), null),
               new Bn(a<"j">(10911, 6846916142158940465L ^ var1), null),
               new Bn(a<"j">(3929, 6974586728174038256L ^ var1), null),
               new Bn(a<"j">(28291, 6904301158240800040L ^ var1), null),
               new Bn(a<"j">(26656, 2966508033739017093L ^ var1), null),
               new Bn(a<"j">(12266, 5990426533931191372L ^ var1), null),
               new Bn(a<"j">(11481, 7340290672445493105L ^ var1), null),
               new Bn(a<"j">(8373, 6037026908242641682L ^ var1), null),
               new Bn(a<"j">(2409, 8547157633173727949L ^ var1), null)
            )
         ),
         IN.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My o(IN var1, int var2) {
      long var3 = a ^ 53175142156417L;

      try {
         switch (var2) {
            case 0:
               return b<"À">(var1, -5294538098783805531L, var3);
            case 1:
               return b<"À">(var1, -5294463008903478165L, var3);
            case 2:
               return b<"À">(var1, -5293599736417421845L, var3);
            default:
               throw b<"É">(this, var2, -5294752954419292374L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ý">(var5, -5294779083066425687L, var3);
      }
   }

   public f3 q(IN var1, int var2) {
      long var3 = a ^ 97543639194661L;

      try {
         switch (var2) {
            case 0:
               return b<"À">(var1, -2150818730721068690L, var3);
            case 1:
               return b<"À">(var1, -2151990432958421889L, var3);
            case 2:
               return b<"À">(var1, -2150954814188122919L, var3);
            case 3:
               return b<"À">(var1, -2151823179598861203L, var3);
            case 4:
               return b<"À">(var1, -2152559913690647226L, var3);
            case 5:
               return b<"À">(var1, -2151731789907085869L, var3);
            case 6:
               return b<"À">(var1, -2152271944381397918L, var3);
            case 7:
               return b<"À">(var1, -2152600218597776188L, var3);
            case 8:
               return b<"À">(var1, -2152169431535786457L, var3);
            default:
               throw b<"É">(this, var2, -2152487943937939069L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ý">(var5, -2152365952121214451L, var3);
      }
   }

   public IN U() {
      return new IN();
   }

   static {
      long var9 = a ^ 111399348762949L;
      long var11 = var9 ^ 124953020452376L;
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
      String var4 = "¬\u0014º\u008eTâR\u0095k\u0084\u0084FÇã\u0003#\u0005\u0084\u0006/ç.#\u0011\u0010Øs\u0090\"÷´ßDµ\u008bj\u008fÖi\u001aÔ \u0094iÔ_\u0092bÚ='`10 \u009bÓ´ý($k´§¿?\u0091\u001aË\u008bß\u0086\u001e;\u0010\u0086/\tÁª/bl\u001cer+\u008cÞÂä\u0018\u008b°tè\u0096ß÷\u0081Ïdó\u0085\u001dÐàí¸O\u0010ýå\u009fçÄ\u0010®í·{°-ïT\u009dt\u0000E\u0093BÇ\r\u0010ø\u0003\u001f\u0086#\t\rAFpÝ\u0007\u0011£\u0085\u001b\u0018«ÃD½fðÇ³×®9\u0088ð$\u0088e1ä*µ@õ«»\u0010(\u000b½±wÛ't\u008c,X\u0003Ú§a? Mèõ\râ¸B\u00adÝ3]\u009béA¤\u0019ÂN&Ä\u0084\u0089\u007fáùï>1;ç\u00ad\u0010\u0018Ð\u0094¿Éù¯ÀE\u0013ßü\u0005|\u0096\b×%§p¾=§ÛN";
      int var6 = "¬\u0014º\u008eTâR\u0095k\u0084\u0084FÇã\u0003#\u0005\u0084\u0006/ç.#\u0011\u0010Øs\u0090\"÷´ßDµ\u008bj\u008fÖi\u001aÔ \u0094iÔ_\u0092bÚ='`10 \u009bÓ´ý($k´§¿?\u0091\u001aË\u008bß\u0086\u001e;\u0010\u0086/\tÁª/bl\u001cer+\u008cÞÂä\u0018\u008b°tè\u0096ß÷\u0081Ïdó\u0085\u001dÐàí¸O\u0010ýå\u009fçÄ\u0010®í·{°-ïT\u009dt\u0000E\u0093BÇ\r\u0010ø\u0003\u001f\u0086#\t\rAFpÝ\u0007\u0011£\u0085\u001b\u0018«ÃD½fðÇ³×®9\u0088ð$\u0088e1ä*µ@õ«»\u0010(\u000b½±wÛ't\u008c,X\u0003Ú§a? Mèõ\râ¸B\u00adÝ3]\u009béA¤\u0019ÂN&Ä\u0084\u0089\u007fáùï>1;ç\u00ad\u0010\u0018Ð\u0094¿Éù¯ÀE\u0013ßü\u0005|\u0096\b×%§p¾=§ÛN"
         .length();
      char var3 = 24;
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
                     T = new kW(var11);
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

                  var4 = "]qíón\u007f)@QÏPb\u0096\u0092«ÌÄß(ÆéyÍ\u001e\u0018(&Øë\u0002÷o\u001a¹\u000e\u0085àr\n;Q1\u007fæ?Ág®¦";
                  var6 = "]qíón\u007f)@QÏPb\u0096\u0092«ÌÄß(ÆéyÍ\u001e\u0018(&Øë\u0002÷o\u001a¹\u000e\u0085àr\n;Q1\u007fæ?Ág®¦".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5375;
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
         throw new RuntimeException("a/kW", var11);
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
         throw new RuntimeException("a/kW" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 0;
         case 1 -> 37;
         case 2 -> 49;
         case 3 -> 27;
         case 4 -> 38;
         case 5 -> 16;
         case 6 -> 50;
         case 7 -> 8;
         case 8 -> 39;
         case 9 -> 6;
         case 10 -> 35;
         case 11 -> 60;
         case 12 -> 46;
         case 13 -> 40;
         case 14 -> 19;
         case 15 -> 12;
         case 16 -> 17;
         case 17 -> 56;
         case 18 -> 31;
         case 19 -> 41;
         case 20 -> 14;
         case 21 -> 28;
         case 22 -> 29;
         case 23 -> 59;
         case 24 -> 58;
         case 25 -> 22;
         case 26 -> 30;
         case 27 -> 43;
         case 28 -> 25;
         case 29 -> 20;
         case 30 -> 34;
         case 31 -> 2;
         case 32 -> 26;
         case 33 -> 44;
         case 34 -> 32;
         case 35 -> 1;
         case 36 -> 61;
         case 37 -> 51;
         case 38 -> 57;
         case 39 -> 52;
         case 40 -> 33;
         case 41 -> 4;
         case 42 -> 62;
         case 43 -> 36;
         case 44 -> 55;
         case 45 -> 42;
         case 46 -> 18;
         case 47 -> 11;
         case 48 -> 3;
         case 49 -> 54;
         case 50 -> 10;
         case 51 -> 45;
         case 52 -> 9;
         case 53 -> 24;
         case 54 -> 53;
         case 55 -> 15;
         case 56 -> 21;
         case 57 -> 7;
         case 58 -> 5;
         case 59 -> 63;
         case 60 -> 13;
         case 61 -> 48;
         case 62 -> 47;
         default -> 23;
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
      f[0] = "u0\u0006\u0019";
      f[1] = "KcmE";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "D\u00018\u0017GnO\u000e)X lJ\u000569\u001cva\u0006\f\u0019\u001clJ\u0013\u000b\u000e\ng^\u0014'\u0019\u0007";
      f[4] = "\t'\u007f,";
      f[5] = "^bQb";
      f[6] = "Yc#}";
      f[7] = "!1&j";
      f[8] = "+\u0018N\u0003";
      f[9] = "23c\u0005";
      f[10] = "/01(";
      f[11] = "B\u0011pX";
      f[12] = "N#\u000f9pHE,\u001ev\u0011FN'\u001a,";
      f[13] = "!Gy\u0005V2g\u001b)\u0007:\u0007\u001fD/\\Hf!\u0007{\u000f\u0003";
      f[14] = "\u0017'hE\bL\u001b*)\"\u001e\"\u0017'hE\bL\u001b*)";
      f[15] = "vgJ\u0019U%0;\u001a\u001b97Hd\u001c@Kqv'H\u0013\u0000";
      f[16] = "\u0016y}j&M\u0015~}aK|/*|lpBJcul\"#\u0015(k~/@Ra4gK";
      f[17] = "  ea\u0017l#'ejzk\u0019pl2\u001dl'#&<B\u0002#;#k\u0014<pq-4z";
      f[18] = "~\u001e\\Eqs8B\fG\u001dX@\u001d\n\u001co'~^^O$";
      f[19] = "q\"}c\u001f\u0019,~9'q\u0003\u0006\u0018{4O\tr&8`\u001cB";
      f[20] = "\u0011\u0000\u0006jrO\u0012\u0007\u0006a\u001fX(VD?!OJ\u000b\u0018{e!\u0011\u0013\u0015<~DX\u001a\u0015n\u001f\u0011\u0014\u0013\u0010|dO\u0011\u0011\u0010\u0007";
      f[21] = "#\u001b=l1JeGmn]ab&<bcS\"\u0018\u007f60\u0018";
      f[22] = "\u0010dJ6x2V8\u001a4\u0014!.g\u001coff\u0010$H<-";
      f[23] = "n\n\t\u000b\r\u0011m\r\t\u0000`\u001eWY\b\r[\u001e2\u0010\u0001\r\t\u007fm[\u001f\u001f\u0004\u001c*\u0012@\u0006`";
      f[24] = "~y\u001bm\u000eu8%Kobq@zM4\u0010!~9\u0019g[";
      f[25] = "uX9\u00007FyUxg\u001b(uX9\u00007FyUx";
      f[26] = "on&n\u0015[)2vlyaQmp7\u000b\u000fo.$d@";
      f[27] = "vS73cSuT78\u000eZO\u0005uf0S-X)\"t=v@$eoX?I$7\u000e\u0002#\u0007.&kW0\u00044^";
      f[28] = "\u0019\u0019OvRSDE\u000b2<I\u001b#K+RPYL\u00150\u0001Q";
      f[29] = "(Bw\u001c|\u0006u\u001e3X\u0012\u001cfxrO#Zi\tqNbU";
      f[30] = "q\u0016}\\1@7J-^]JO\u0015+\u0005/\u0014qV\u007fVd";
      f[31] = "\ts\u007f\u0013&\u0011\nt\u007f\u0018K\"0%=Fu\u0011Rxa\u00021\u007f";
      f[32] = "f[\u0006P0[ \u0007VR\\wX[T\u0006bM)XUGm";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kW.class.getClassLoader());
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
            var12 = f(900049133471314L, 0L);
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
            var23 = f(900049133471314L, 0L);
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
            var23 = f(900049133471314L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 192 && var8 != 238 && var8 != 240 && var8 != 205) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 221) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 240) {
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
         throw new RuntimeException("a/kW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
