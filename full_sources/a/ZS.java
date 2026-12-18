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

public class ZS extends Z2<qQ> {
   public static final ZS A;
   private static final long a = odd.dL(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[37];
   private static final String[] g = new String[37];

   private ZS(long var1, int var3) {
      long var4 = (var1 << 32 | (long)var3 << 32 >>> 32) ^ a;
      super(
         new C7(
            a<"e">(30621, 3092866377553835435L ^ var4),
            List.of(
               new rr(a<"e">(23362, 4092982339293698426L ^ var4), new lR(b<"ï">(-1308747190058823230L, var4), null, false), false),
               new rr(a<"e">(24122, 6669046750913190922L ^ var4), new lR(b<"ï">(-1308919222707300398L, var4), null, false), false),
               new rr(a<"e">(10862, 6239983039898593363L ^ var4), new lR(b<"ï">(-1308567759260881479L, var4), null, false), false),
               new rr(a<"e">(10294, 1657334007835666959L ^ var4), new lR(b<"ï">(-1308747190058823230L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"e">(24495, 5510443499049016728L ^ var4), null),
               new Bn(a<"e">(12857, 7535226090214797322L ^ var4), new lR(b<"ï">(-1308747190058823230L, var4), null, false)),
               new Bn(a<"e">(6795, 9125856964844329150L ^ var4), null),
               new Bn(a<"e">(27173, 7651583750914238489L ^ var4), null),
               new Bn(a<"e">(20035, 7943171307358997623L ^ var4), null),
               new Bn(a<"e">(20413, 4952642589832531340L ^ var4), null),
               new Bn(a<"e">(16457, 8434834758248219250L ^ var4), null),
               new Bn(a<"e">(10630, 1996863790052354996L ^ var4), null),
               new Bn(a<"e">(31350, 4371591220455045196L ^ var4), null)
            )
         ),
         qQ.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My Q(qQ var1, int var2) {
      long var3 = a ^ 4850930491837L;

      try {
         switch (var2) {
            case 0:
               return b<"x">(var1, 8105048033299468726L, var3);
            case 1:
               return b<"z">(var1, 8104025536849712518L, var3);
            case 2:
               return b<"z">(var1, 8103902515201542801L, var3);
            case 3:
               return b<"x">(var1, 8104862828215457333L, var3);
            default:
               throw b<"x">(this, var2, 8105305859531297849L, var3);
         }
      } catch (Pl var5) {
         throw b<"H">(var5, 8105106971912327643L, var3);
      }
   }

   public f3 a(qQ var1, int var2) {
      long var3 = a ^ 86054409117164L;

      try {
         switch (var2) {
            case 0:
               return b<"z">(var1, -3734611998925642882L, var3);
            case 1:
               return b<"z">(var1, -3735691034555298312L, var3);
            case 2:
               return b<"z">(var1, -3735929158781099892L, var3);
            case 3:
               return b<"z">(var1, -3734382982778547495L, var3);
            case 4:
               return b<"z">(var1, -3735627100169699532L, var3);
            case 5:
               return b<"z">(var1, -3735198335464729760L, var3);
            case 6:
               return b<"z">(var1, -3735952365875087049L, var3);
            case 7:
               return b<"z">(var1, -3735439624169152410L, var3);
            case 8:
               return b<"z">(var1, -3735256306965730437L, var3);
            default:
               throw b<"x">(this, var2, -3735539062710637491L, var3);
         }
      } catch (Pl var5) {
         throw b<"H">(var5, -3735078433200149110L, var3);
      }
   }

   public qQ n() {
      return new qQ();
   }

   static {
      long var9 = a ^ 127658663813427L;
      long var11 = (var9 ^ 135846688312545L) >>> 32;
      int var13 = (int)((var9 ^ 135846688312545L) << 32 >>> 32);
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[14];
      int var5 = 0;
      String var4 = "0\u000f1íË\u0019ô\u008fß\u0017|ò\u001c\tK\u0080 $õnE&~p\u007fØ|oDæ.°\u0003Èl§\u000b:ô6ÄÃ\u0095wüön^Ë\u0018µ\u0005\u008cðë\u008fk§Á\u000f\u001fe^?Ð>\u0085è\u0088*\u009b\u0088\u0003É\u0010\u0011ÌÔÛ3,s\u00196\u008bGAÙÕ+ã ¼f{Ë\u001aÕ8Îf ¬ü@at©$Ù\u001eÜKU2Ô§3\u008f\u0091Iùña Ëé\u001d\u0096zqm?µ¹XD-Ï\u008c¥^\u0087%á\u009fß\u001f6¿\\\u000f\\\u0006\u001e®\u001a b£®ï^ªa#6(\u001bDöRäQ\u0092P!½·\u0084\u000bSz\u0019Æ5Jtú¯\u0010k\u000b¿\nÓK: æ\u001f³\u0015öS\u008e^\u0010\u0002\u00164K¬\u0010Ý5'Q Ø(°\u0081¶\u0010Ø\u0083;9ñ\u0085cA\u0090ÛÑE\u008f\u008e`å\u0010eB³\u0093`¶\u0012öóoÿ½\u001d[\r¼\u0018SÉ7\u0007µGB\u008e\u009c¬$UE\u0098%\u0091¹ñÆØah\u008e®";
      int var6 = "0\u000f1íË\u0019ô\u008fß\u0017|ò\u001c\tK\u0080 $õnE&~p\u007fØ|oDæ.°\u0003Èl§\u000b:ô6ÄÃ\u0095wüön^Ë\u0018µ\u0005\u008cðë\u008fk§Á\u000f\u001fe^?Ð>\u0085è\u0088*\u009b\u0088\u0003É\u0010\u0011ÌÔÛ3,s\u00196\u008bGAÙÕ+ã ¼f{Ë\u001aÕ8Îf ¬ü@at©$Ù\u001eÜKU2Ô§3\u008f\u0091Iùña Ëé\u001d\u0096zqm?µ¹XD-Ï\u008c¥^\u0087%á\u009fß\u001f6¿\\\u000f\\\u0006\u001e®\u001a b£®ï^ªa#6(\u001bDöRäQ\u0092P!½·\u0084\u000bSz\u0019Æ5Jtú¯\u0010k\u000b¿\nÓK: æ\u001f³\u0015öS\u008e^\u0010\u0002\u00164K¬\u0010Ý5'Q Ø(°\u0081¶\u0010Ø\u0083;9ñ\u0085cA\u0090ÛÑE\u008f\u008e`å\u0010eB³\u0093`¶\u0012öóoÿ½\u001d[\r¼\u0018SÉ7\u0007µGB\u008e\u009c¬$UE\u0098%\u0091¹ñÆØah\u008e®"
         .length();
      char var3 = 16;
      int var15 = -1;

      label27:
      while (true) {
         String var16 = var4.substring(++var15, var15 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var16.getBytes("ISO-8859-1"));
            String var22 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var22;
                  if ((var15 += var3) >= var6) {
                     c = var7;
                     d = new ConcurrentHashMap();
                     A = new ZS(var11, var13);
                     return;
                  }

                  var3 = var4.charAt(var15);
                  break;
               default:
                  var7[var5++] = var22;
                  if ((var15 += var3) < var6) {
                     var3 = var4.charAt(var15);
                     continue label27;
                  }

                  var4 = "t\u009a±µ\u0085jÌ»è\"j\u0000û¹L\u0084MÐ¨T¯uñ\u000f )£]\u0004=å¬(\u0085æ\u001d\u008f\u0089!\u0015\u0082è\u0087`ØbEìå9Nzµ¬\u0014Õ\u009e";
                  var6 = "t\u009a±µ\u0085jÌ»è\"j\u0000û¹L\u0084MÐ¨T¯uñ\u000f )£]\u0004=å¬(\u0085æ\u001d\u008f\u0089!\u0015\u0082è\u0087`ØbEìå9Nzµ¬\u0014Õ\u009e"
                     .length();
                  var3 = 24;
                  var15 = -1;
            }

            var16 = var4.substring(++var15, var15 + var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28642;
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
         throw new RuntimeException("a/ZS", var11);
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
         throw new RuntimeException("a/ZS" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 49;
         case 1 -> 44;
         case 2 -> 22;
         case 3 -> 7;
         case 4 -> 55;
         case 5 -> 51;
         case 6 -> 43;
         case 7 -> 19;
         case 8 -> 18;
         case 9 -> 37;
         case 10 -> 25;
         case 11 -> 3;
         case 12 -> 34;
         case 13 -> 33;
         case 14 -> 59;
         case 15 -> 56;
         case 16 -> 52;
         case 17 -> 0;
         case 18 -> 57;
         case 19 -> 23;
         case 20 -> 41;
         case 21 -> 47;
         case 22 -> 45;
         case 23 -> 16;
         case 24 -> 31;
         case 25 -> 6;
         case 26 -> 62;
         case 27 -> 50;
         case 28 -> 48;
         case 29 -> 21;
         case 30 -> 2;
         case 31 -> 58;
         case 32 -> 29;
         case 33 -> 61;
         case 34 -> 14;
         case 35 -> 20;
         case 36 -> 13;
         case 37 -> 60;
         case 38 -> 30;
         case 39 -> 11;
         case 40 -> 26;
         case 41 -> 39;
         case 42 -> 4;
         case 43 -> 10;
         case 44 -> 38;
         case 45 -> 15;
         case 46 -> 40;
         case 47 -> 24;
         case 48 -> 46;
         case 49 -> 27;
         case 50 -> 53;
         case 51 -> 1;
         case 52 -> 36;
         case 53 -> 8;
         case 54 -> 35;
         case 55 -> 9;
         case 56 -> 42;
         case 57 -> 32;
         case 58 -> 12;
         case 59 -> 28;
         case 60 -> 54;
         case 61 -> 17;
         case 62 -> 63;
         default -> 5;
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
      f[0] = "Z\u0002\b^";
      f[1] = "\n!\u0017\u0018";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\u0001}_\"";
      f[4] = "CC09";
      f[5] = "]\u0019p\u0002";
      f[6] = "G8>\u0016";
      f[7] = ",ARn";
      f[8] = "\u0014<\u0013Gkn\u001f3\u0002\b\fl\u001a8\u001di0v1;'I0l\u001a. ^&g\u000e)\fI+";
      f[9] = "\u000b\u0019iX";
      f[10] = "5\u0014en";
      f[11] = "vd/V";
      f[12] = "\u0010\u0015hq";
      f[13] = "n4\rc";
      f[14] = "gkFP\"3ldW\u001fC=goSE";
      f[15] = "C\u0002\u00159^\u001c\u0014\u001f\u0012k9<yB\tkH\u0004\u0005\bS0[";
      f[16] = "}('M.zt/(SA\u001fD./H|{.k5L-@";
      f[17] = "\"\u0007MkV5y\u0004\u000e.2\u0007\u0013W\u0013-K>|\f\u0010n\u000e";
      f[18] = "E_S\u0012a9LX\\\f\u000ea|Y[\u001738\u0016\u001cA\u0013b\u0003";
      f[19] = "aIl\fTX6Tk^3_[\tp^B@'C*\u0005Q";
      f[20] = "\u000e\u0019@a8XU\u001a\u0003$\\N?I\u001e'%SP\u0012\u001dd`";
      f[21] = "jCP9~AiYKTr}iBV7p\u001c1X\u001dd\u001bA1\\O?z\u0019+\u0017\u001cT";
      f[22] = "\u000e\r\t\u0005M+\r\u0017\u0012hw\u0017\u000bPI\u0017U|VTER()\u000fR\u0016\u0006U/\bX\u0019h";
      f[23] = "\nd\u0011C&5\t~\n.*\t\f8\u0006P,3\u0005?\tNC3\r=\u0012S(n\t1W.yg[y\u0015\u0013'q\u0004om";
      f[24] = "6\u007f,,PFab+~7x\f?0~F^puj%U";
      f[25] = "R:!`\u0010\u001dQ :\r,!Tf6s\u001a\u001b]a9mu\u001bUc\"p\u001eFQog\rKG\u0012b,0\u0017\u0010\u00013]";
      f[26] = "\u001bI\u0007v.1LT\u0000$I\u000f^2G}w>GN\r',-";
      f[27] = "\u001c\u0018@\u0014R8K\u0005GF5>&X\\FD Z\u0012\u0006\u001dW";
      f[28] = "\u0012,\\\u0015\u001bb\u001b+S\u000bt%\u0015\u0015\n\u0004\u0017(ZkV\u0017\u0016?";
      f[29] = "_tHP\tm\biO\u0002n|e4T\u0002\u001fu\u0019~\u000eY\f";
      f[30] = " \t\u001f\u0017i\u0012#\u0013\u0004zm.%T_\u0005qExPS@\f\u0010!V\u0000\u0014q\u0016&\\\u000fz";
      f[31] = "j\u0015bP5\u00021\u0016!\u0015Q\u0002[E<\u0016(\t4\u001e?Um";
      f[32] = "\u000fA\\\f8sX\\[^_\\5\u0001@^.kIK\u001a\u0005=";
      f[33] = "-\tS\"+xz\u0014TpLg\u0017IOp=`k\u0003\u0015+.";
      f[34] = "Ykj0\t\u0016\u000evmbn/c/l?PW\u001ao`3\u0013";
      f[35] = "\u001cj\f?!\u001d\u001fp\u0017R\"!\u001a6\u001b,+\u001b\u00131\u00142D";
      f[36] = "k\u001c\u0015:Aab\u001b\u001a$.&b%N(\u001e&<I\u0006/L$";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, ZS.class.getClassLoader());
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
            var12 = f(994892797955437L, 0L);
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
            var23 = f(994892797955437L, 0L);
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
            var23 = f(994892797955437L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'z' && var8 != 217 && var8 != 239 && var8 != 'b') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'x') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 239) {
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
         throw new RuntimeException("a/ZS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
