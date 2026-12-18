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

public class ZV extends Z2<qv> {
   public static final ZV y;
   private static final long a = odd.pK(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private ZV(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"d">(2916, 8362295795845849587L ^ var1),
            List.of(new rr(a<"d">(17433, 852637199924866693L ^ var1), new lR(b<"K">(3778801230487531475L, var1), null, false), false)),
            List.of(
               new Bn(a<"d">(17465, 5250958813925060264L ^ var1), null),
               new Bn(a<"d">(17277, 605618779241392617L ^ var1), null),
               new Bn(a<"d">(10732, 5954135060239238009L ^ var1), null),
               new Bn(a<"d">(31038, 741059569868313516L ^ var1), null),
               new Bn(a<"d">(20908, 8823982290150341425L ^ var1), null),
               new Bn(a<"d">(5540, 5189636023105814324L ^ var1), null),
               new Bn(a<"d">(1171, 5161081222908669440L ^ var1), null),
               new Bn(a<"d">(14872, 8468219658577825934L ^ var1), null)
            )
         ),
         qv.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My R(qv var1, int var2) {
      long var3 = a ^ 133288312323516L;

      try {
         switch (var2) {
            case 0:
               return b<"õ">(var1, -1923648364625170133L, var3);
         }
      } catch (Pl var5) {
         throw b<"o">(var5, -1923725138717882004L, var3);
      }

      throw b<"Ú">(this, var2, -1923194151593024732L, var3);
   }

   public f3 f(qv var1, int var2) {
      long var3 = a ^ 132875543687524L;

      try {
         switch (var2) {
            case 0:
               return b<"õ">(var1, 7606717506340493712L, var3);
            case 1:
               return b<"õ">(var1, 7608025360107750933L, var3);
            case 2:
               return b<"õ">(var1, 7606591009601000244L, var3);
            case 3:
               return b<"õ">(var1, 7608346684332016103L, var3);
            case 4:
               return b<"õ">(var1, 7608809216658198552L, var3);
            case 5:
               return b<"õ">(var1, 7608511712920287403L, var3);
            case 6:
               return b<"õ">(var1, 7608563237166313003L, var3);
            case 7:
               return b<"õ">(var1, 7608758103144413089L, var3);
            default:
               throw b<"Ú">(this, var2, 7608073571474875602L, var3);
         }
      } catch (Pl var5) {
         throw b<"o">(var5, 7608145257622783412L, var3);
      }
   }

   public qv H() {
      return new qv();
   }

   static {
      long var9 = a ^ 15936945294272L;
      long var11 = var9 ^ 135775490654131L;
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
      String var4 = "T\ràzË1¥\u0091\u0004í\u0091¨\u0090_\u0013òSÒ\u0086ñãÖ\u009dzÈø×rkLõ-\u0018ÊÁåm\u0089üÐ\u0004?°\u009fªÞü\u0099üÙâbü\u001f\u0082\u009fÄ\u0018Ë/yç\u009f\u0091Ô/gRê\u0082îF×g¹û\u001aL9\u001e\u00000\u0010£ðO\u0015\\mB{ì·Ð%\u001eº½'\u0010&Æâ\u009c\u0097\u000eÜ\u00949íâ¹¿0x\u0099 ø\u0081öK!-TÓ9Úò\u001aÛR$Î\t}\u0017\u008dÕ\u001aÁ¸\u0004³K\u0007tNQ\u0096\u00189n\u0018\u0098\u007f\u0080±u\u0002N±µ¬qBwhöAÄ\u0088ås\u009b ÷\u001cÐ]_à\u008c,!³CKÖ©¡»D\u00880°\u001b©k\u000bÝ\u0093vh\u0080Vùï";
      int var6 = "T\ràzË1¥\u0091\u0004í\u0091¨\u0090_\u0013òSÒ\u0086ñãÖ\u009dzÈø×rkLõ-\u0018ÊÁåm\u0089üÐ\u0004?°\u009fªÞü\u0099üÙâbü\u001f\u0082\u009fÄ\u0018Ë/yç\u009f\u0091Ô/gRê\u0082îF×g¹û\u001aL9\u001e\u00000\u0010£ðO\u0015\\mB{ì·Ð%\u001eº½'\u0010&Æâ\u009c\u0097\u000eÜ\u00949íâ¹¿0x\u0099 ø\u0081öK!-TÓ9Úò\u001aÛR$Î\t}\u0017\u008dÕ\u001aÁ¸\u0004³K\u0007tNQ\u0096\u00189n\u0018\u0098\u007f\u0080±u\u0002N±µ¬qBwhöAÄ\u0088ås\u009b ÷\u001cÐ]_à\u008c,!³CKÖ©¡»D\u00880°\u001b©k\u000bÝ\u0093vh\u0080Vùï"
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
                     y = new ZV(var11);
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

                  var4 = "Ãç\u008fÅ\u0006J\u0093?ïo\u0091+¤\u009c}\u000ba9NË\u0091T\tü \u0085\"qÖ£à®{fÝ¦- \u000e¿%Àê\u0090 s\u0088\u0082%3ä»uØ¨=¼";
                  var6 = "Ãç\u008fÅ\u0006J\u0093?ïo\u0091+¤\u009c}\u000ba9NË\u0091T\tü \u0085\"qÖ£à®{fÝ¦- \u000e¿%Àê\u0090 s\u0088\u0082%3ä»uØ¨=¼".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24294;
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
         throw new RuntimeException("a/ZV", var11);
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
         throw new RuntimeException("a/ZV" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 1 -> 47;
         case 2 -> 1;
         case 3 -> 27;
         case 4 -> 62;
         case 5 -> 38;
         case 6 -> 15;
         case 7 -> 44;
         case 8 -> 42;
         case 9 -> 57;
         case 10 -> 61;
         case 11 -> 34;
         case 12 -> 20;
         case 13 -> 4;
         case 14 -> 24;
         case 15 -> 41;
         case 16 -> 56;
         case 17 -> 25;
         case 18 -> 51;
         case 19 -> 0;
         case 20 -> 22;
         case 21 -> 9;
         case 22 -> 49;
         case 23 -> 12;
         case 24 -> 31;
         case 25 -> 29;
         case 26 -> 35;
         case 27 -> 30;
         case 28 -> 7;
         case 29 -> 6;
         case 30 -> 40;
         case 31 -> 46;
         case 32 -> 43;
         case 33 -> 14;
         case 34 -> 36;
         case 35 -> 26;
         case 36 -> 13;
         case 37 -> 45;
         case 38 -> 59;
         case 39 -> 55;
         case 40 -> 32;
         case 41 -> 5;
         case 42 -> 48;
         case 43 -> 53;
         case 44 -> 39;
         case 45 -> 21;
         case 46 -> 52;
         case 47 -> 50;
         case 48 -> 28;
         case 49 -> 19;
         case 50 -> 23;
         case 51 -> 16;
         case 52 -> 10;
         case 53 -> 8;
         case 54 -> 54;
         case 55 -> 2;
         case 56 -> 60;
         case 57 -> 11;
         case 58 -> 37;
         case 59 -> 3;
         case 60 -> 18;
         case 61 -> 17;
         case 62 -> 58;
         default -> 63;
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
      f[0] = "\u0019 \u007fu";
      f[1] = "\u0012'Kz";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "wrp|l\u0015|}a3\u000b\u0017yv~R7\rRuDr7\u0017y`Ce!\u001cmgor,";
      f[4] = "z\u0012];";
      f[5] = "\u001c\u001ab\u007f";
      f[6] = "\u0017\u0010H\u000f";
      f[7] = "\u0003vd{";
      f[8] = "HHe\u001f";
      f[9] = "\u0004=z\u0010";
      f[10] = "\u0019,eM";
      f[11] = "\u0013%y0w)\u0018*h\u007f\u0016'\u0013!l%";
      f[12] = ",S\u001cl/vsQ\u001c8UY\u0017\r@~-`z]\u001ee/";
      f[13] = "kf\u0002 \u0012z4d\u0002thrP8^2\u0010l=h\u0000)\u0012";
      f[14] = "\u0005\u00038X{OGUnX\u001b\r:Rj\u0016i\u0014\u0001\u0010<@i";
      f[15] = ">c;:!5=~2\u0004GIg2\"{l6&u3>\u001dsd2;4rs?h.\u0004 q9m!j--\"=K";
      f[16] = "E#8\u0005\u0005Y\u001a!8Q\u007fh~}d\u0017\u0007O\u0013-:\f\u0005";
      f[17] = "_S.\f`C\\N'2\u0003?\u0005\u0006`BlP\u0005]:W\\\u0005PQ`@7\u0001]U\"2";
      f[18] = "\bu[XPaWw[\f*PL\u0015\t\u0007WhTxYYLj";
      f[19] = "|\\XQO,#^X\u00055%G\u0002\u0004CM:*RZXO";
      f[20] = "DFQ3\n@G[X\rX<\u001d\u0017HrGC\\PY76\u0006\u001e\u0017Q=Y\u0006EMD\r\b\u0000HFFa]M@\u0012!";
      f[21] = "\u001awp\u000e8\u0017EupZB\t!),\u001c:\u0001Lyr\u00078";
      f[22] = "uuN\u0004i\u001fvhG:\u0015c,$WE$\u001cmcF\u0000U";
      f[23] = "|O0\u0005mL#M0Q\u0017lG\u0011l\u0017oZ*A2\fm";
      f[24] = "Ya:CS1\u0006c:\u0017)!b?fQQ'\u000fo8JS";
      f[25] = "\u001d/k\u001dXg\u001e2b#\u0005\u001bGz%STtG!\u007fFd!\u0012-%Q\u000f%\u001f)g#";
      f[26] = "??L\u001a\u0012\u0001<\"E$G}e \u0000\u0014\u001f\u0013'i]@.G/l\f\u0015@\u0005f1X$";
      f[27] = "r]RLo,-_R\u0018\u0015\u001aI\u0001WAt26_B\u001dd";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, ZV.class.getClassLoader());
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
            var12 = f(837415159908863L, 0L);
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
            var23 = f(837415159908863L, 0L);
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
            var23 = f(837415159908863L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 249 && var8 != 'K' && var8 != 'c') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'o') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'K') {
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
         throw new RuntimeException("a/ZV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
