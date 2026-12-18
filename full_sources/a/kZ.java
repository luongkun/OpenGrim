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

public class kZ extends Z2<qR> {
   public static final kZ q;
   private static final long a = odd.fV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private kZ(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"e">(17491, 5815371168572993973L ^ var1),
            List.of(new rr(a<"e">(21347, 1044443221062477442L ^ var1), new lR(b<"G">(1252191941843986378L, var1), null, false), false)),
            List.of(
               new Bn(a<"e">(9759, 802573256755844092L ^ var1), null),
               new Bn(a<"e">(10883, 551806075875467111L ^ var1), null),
               new Bn(a<"e">(29741, 4474138692956996036L ^ var1), null),
               new Bn(a<"e">(19114, 1948609927121993549L ^ var1), null),
               new Bn(a<"e">(13599, 2488214715022213367L ^ var1), null),
               new Bn(a<"e">(15962, 1357785774115916728L ^ var1), null),
               new Bn(a<"e">(7941, 7205761980489444069L ^ var1), null),
               new Bn(a<"e">(29108, 4637058466037351505L ^ var1), null)
            )
         ),
         qR.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My S(qR var1, int var2) {
      long var3 = a ^ 81813528515713L;

      try {
         switch (var2) {
            case 0:
               return b<"Ú">(var1, -3214017704755167386L, var3);
         }
      } catch (Pl var5) {
         throw b<"F">(var5, -3215432809172891817L, var3);
      }

      throw b<"S">(this, var2, -3214109205910810047L, var3);
   }

   public f3 F(qR var1, int var2) {
      long var3 = a ^ 52555810511080L;

      try {
         switch (var2) {
            case 0:
               return b<"Ú">(var1, 6848180192284748779L, var3);
            case 1:
               return b<"Ú">(var1, 6849025953060494560L, var3);
            case 2:
               return b<"Ú">(var1, 6848143605720552294L, var3);
            case 3:
               return b<"Ú">(var1, 6849788293919293508L, var3);
            case 4:
               return b<"Ú">(var1, 6849699873353155711L, var3);
            case 5:
               return b<"Ú">(var1, 6849918707864035853L, var3);
            case 6:
               return b<"Ú">(var1, 6849509273308048088L, var3);
            case 7:
               return b<"Ú">(var1, 6849679232481668023L, var3);
            default:
               throw b<"S">(this, var2, 6849590700353123528L, var3);
         }
      } catch (Pl var5) {
         throw b<"F">(var5, 6848032476468185918L, var3);
      }
   }

   public qR z() {
      return new qR();
   }

   static {
      long var9 = a ^ 77302270479858L;
      long var11 = var9 ^ 44514532088977L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[10];
      int var5 = 0;
      String var4 = "\b3\u0089ÓóNâ\u008dU\u0099Ï¾Å\u0001@÷\u0089ü<´\\¤Ti\u0018\u0004oòo¿¡\u000b\u0003(\u000bÌ\u008d8ßÊ\u007fW£$ÝëK\u0094.\u0010ÆÍ¸-?r@\u001bI\u0003%\u001c¤¢ôÚ \u00909v\u0019PÌ®Ëdß\u0090\u008eBÍ\u000f\u0093\u001c\u009e¥E\"\"çu5°Á©\u0097\u0003Cê\u0010´Ü¿\t\u0095\"\u0017È^¬\u0083Ò-\u0011\u009fÔ /\u00132\nù\u0017{B\u008aT»\u0098_\u0081£Ã{\u001bpC\u0080~¥&Ä\\\u0010\u001eS\u0083GÚ \u0082\u001a÷M\u009dMÔâòÅpÌVE\u001d\u009cñï[ì\u0091\u0016Áõÿ\u001eu£\u008cI\u0013Ý\u0018Îî\u0018cóV9û¶ và\u0091[\u0016ª°¦\u008eÔX0¹Ê";
      int var6 = "\b3\u0089ÓóNâ\u008dU\u0099Ï¾Å\u0001@÷\u0089ü<´\\¤Ti\u0018\u0004oòo¿¡\u000b\u0003(\u000bÌ\u008d8ßÊ\u007fW£$ÝëK\u0094.\u0010ÆÍ¸-?r@\u001bI\u0003%\u001c¤¢ôÚ \u00909v\u0019PÌ®Ëdß\u0090\u008eBÍ\u000f\u0093\u001c\u009e¥E\"\"çu5°Á©\u0097\u0003Cê\u0010´Ü¿\t\u0095\"\u0017È^¬\u0083Ò-\u0011\u009fÔ /\u00132\nù\u0017{B\u008aT»\u0098_\u0081£Ã{\u001bpC\u0080~¥&Ä\\\u0010\u001eS\u0083GÚ \u0082\u001a÷M\u009dMÔâòÅpÌVE\u001d\u009cñï[ì\u0091\u0016Áõÿ\u001eu£\u008cI\u0013Ý\u0018Îî\u0018cóV9û¶ và\u0091[\u0016ª°¦\u008eÔX0¹Ê"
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
                     q = new kZ(var11);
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

                  var4 = "¢Ï\u0090U\u001dM¹\u008eÔ\u0010Hv\bÐdMÆ!<;û|\u0001Y \u0003ºl\u008e\u0089,#Ò]\u0013\u009dÞð_¼\u009ag5}ö\u001d>®\u0016\u0089Àâ\u0005\u0019\u0087\u0019\u008c";
                  var6 = "¢Ï\u0090U\u001dM¹\u008eÔ\u0010Hv\bÐdMÆ!<;û|\u0001Y \u0003ºl\u008e\u0089,#Ò]\u0013\u009dÞð_¼\u009ag5}ö\u001d>®\u0016\u0089Àâ\u0005\u0019\u0087\u0019\u008c"
                     .length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9346;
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
         throw new RuntimeException("a/kZ", var11);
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
         throw new RuntimeException("a/kZ" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 33;
         case 1 -> 10;
         case 2 -> 2;
         case 3 -> 52;
         case 4 -> 35;
         case 5 -> 31;
         case 6 -> 60;
         case 7 -> 18;
         case 8 -> 59;
         case 9 -> 57;
         case 10 -> 17;
         case 11 -> 41;
         case 12 -> 5;
         case 13 -> 15;
         case 14 -> 1;
         case 15 -> 16;
         case 16 -> 23;
         case 17 -> 39;
         case 18 -> 27;
         case 19 -> 48;
         case 20 -> 9;
         case 21 -> 29;
         case 22 -> 50;
         case 23 -> 42;
         case 24 -> 36;
         case 25 -> 22;
         case 26 -> 6;
         case 27 -> 37;
         case 28 -> 44;
         case 29 -> 11;
         case 30 -> 49;
         case 31 -> 58;
         case 32 -> 61;
         case 33 -> 7;
         case 34 -> 53;
         case 35 -> 34;
         case 36 -> 38;
         case 37 -> 47;
         case 38 -> 63;
         case 39 -> 46;
         case 40 -> 21;
         case 41 -> 55;
         case 42 -> 43;
         case 43 -> 30;
         case 44 -> 28;
         case 45 -> 62;
         case 46 -> 56;
         case 47 -> 32;
         case 48 -> 3;
         case 49 -> 12;
         case 50 -> 14;
         case 51 -> 13;
         case 52 -> 26;
         case 53 -> 0;
         case 54 -> 19;
         case 55 -> 4;
         case 56 -> 20;
         case 57 -> 54;
         case 58 -> 8;
         case 59 -> 40;
         case 60 -> 25;
         case 61 -> 45;
         case 62 -> 24;
         default -> 51;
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
      f[0] = "(/&>";
      f[1] = "tv\u000ew";
      f[2] = "\u001eAV\"";
      f[3] = "\u0001FP)";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "{ W6r\np/Fy\u0015\bu$Y\u0018)\u0012^'c8)\bu2d/?\u0003a5H82";
      f[6] = "mf-\f";
      f[7] = "\u001ekK/";
      f[8] = "<`A\u0019";
      f[9] = "\u0015HI^";
      f[10] = "9A\u0019 ";
      f[11] = "=0\nv\u000e26?\u001b9o<=4\u001fc";
      f[12] = "hem\u001dZ]/e3rB'*jo\tB\u0018`41rPA7w`M\u001a\u001fi\f";
      f[13] = "-92B\u0015?}:,Os\u0019\u0017:7\u0016\u000f5v{3TN";
      f[14] = "uN\fOES%M\u0012B#ROM\t\u001b_Y.\f\rY\u001e";
      f[15] = "L6dm\u0018@\u00012j6bWpm}-\\T\u001e y#\u0007";
      f[16] = "T%\u0003L=Y\u0013%]#\u0002#P \u0002\u001f!B\r6\u001cFL\u0018Rs\u0003X\"_\u00156\u0015#qS\u0010.\u001dD6_\u001f4g";
      f[17] = "|\u0015\u001f\u0007QV,\u0016\u0001\n7nF\u0016\u001aSK\\'W\u001e\u0011\n";
      f[18] = "2\u0011\u0014^[\u007fu\u0011J1K\u00050GOUQkw\u0000\nC*93F\u001f]Cay\u0012\u00151";
      f[19] = "$3G.8Zt0Y#^ba\n\u001b#d^lkZ'&\u001f";
      f[20] = "*~Z\u0017c<z}D\u001a\u0005<\u0010}_Cy6q<[\u00018";
      f[21] = "K\u007f.xjd\u001b|0u\fsq|+,pn\u0010=/n1";
      f[22] = "\u0007enVP~@e09S\u0004\u0003`o\u0005Le^vq\\!";
      f[23] = "\n!cn*!Z\"}cL\b0\"f:0+Qcbxq";
      f[24] = "\u001f\u0010cP\u001d\u0011X\u0010=?7k\u001b\u0015b\u0003\u0001\nF\u0003|ZlP\u0019FcD\u0002\u0017^\u0003u?S\u0004\u001e\u0004bF\u0000Z\u0019\u0018\u0007";
      f[25] = "+9v\\1\u001al9(3\u001f`)o-W;\u000en(hA@\\*n}_)\u0004`:w3";
      f[26] = "\u0005i(Z<EUj6WZ\\?j-\u000e&O^+)Lg";
      f[27] = "\u000009\u001b%\bP3'\u0016C7:7'\u0004x\u001cJc2\u0013-";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kZ.class.getClassLoader());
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
            var12 = f(807992065184354L, 0L);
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
            var23 = f(807992065184354L, 0L);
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
            var23 = f(807992065184354L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 218 && var8 != 252 && var8 != 'G' && var8 != 'Y') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'S') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'F') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 218) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 252) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'G') {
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
         throw new RuntimeException("a/kZ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
