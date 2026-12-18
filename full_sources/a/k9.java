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

public class k9 extends Z2<Ir> {
   public static final k9 s;
   private static final long a = odd.wX(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private k9(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"r">(4903, 3891385562748876416L ^ var1),
            List.of(new rr(a<"r">(1984, 7166480730388587118L ^ var1), new lR(b<"P">(-2740821796891918340L, var1), null, false), false)),
            List.of(
               new Bn(a<"r">(12789, 7480819321702831199L ^ var1), null),
               new Bn(a<"r">(9020, 4011051049932441239L ^ var1), null),
               new Bn(a<"r">(3510, 1109319706672064528L ^ var1), null),
               new Bn(a<"r">(16665, 670211238850176182L ^ var1), null),
               new Bn(a<"r">(23233, 8408705633946615657L ^ var1), null),
               new Bn(a<"r">(14298, 6002361744939373174L ^ var1), null),
               new Bn(a<"r">(30197, 6730904532920668252L ^ var1), null),
               new Bn(a<"r">(2944, 366158962991754797L ^ var1), null)
            )
         ),
         Ir.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My P(Ir var1, int var2) {
      long var3 = a ^ 132746780660403L;

      try {
         switch (var2) {
            case 0:
               return b<"q">(var1, -1543746996267367215L, var3);
         }
      } catch (Pl var5) {
         throw b<"M">(var5, -1542929188813370899L, var3);
      }

      throw b<"L">(this, var2, -1544276194665949811L, var3);
   }

   public f3 r(Ir var1, int var2) {
      long var3 = a ^ 136726352445993L;

      try {
         switch (var2) {
            case 0:
               return b<"q">(var1, 8794546890990075759L, var3);
            case 1:
               return b<"q">(var1, 8793605766322527192L, var3);
            case 2:
               return b<"q">(var1, 8794467043099296547L, var3);
            case 3:
               return b<"q">(var1, 8794039837375781535L, var3);
            case 4:
               return b<"q">(var1, 8793912718667433178L, var3);
            case 5:
               return b<"q">(var1, 8794108642461065064L, var3);
            case 6:
               return b<"q">(var1, 8794398176042267955L, var3);
            case 7:
               return b<"q">(var1, 8793911195807860784L, var3);
            default:
               throw b<"L">(this, var2, 8793810440573351049L, var3);
         }
      } catch (Pl var5) {
         throw b<"M">(var5, 8794526159253346679L, var3);
      }
   }

   public Ir t() {
      return new Ir();
   }

   static {
      long var9 = a ^ 42956732957476L;
      long var11 = var9 ^ 138343635933905L;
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
      String var4 = "Ø\u0092V\n<H¥)ßðÈ<È\u0004Ç\u001bÒÁÍ\u0004\u008dB\u009e5 |\u0099\u008aÌ5Ì\u0018/b!\u0084FUi\u0002lj\u001dC\u0099\u0016L·}R`)ÚKC^¾\u0010hÕÀ\u0016M¯\u001e0p½\u009c'ô9§\u0013\u0018øÆ}\u008d¤d6WJ»íJ5Ò\u0016\u001b=Qv\u0086\u0097Ñ¸z ¶\u0007Ö\u008ek\u0087\u0001È\u008bÒlë\u000eàÔ(ö\u0089¯ejHwIè°¡e\u0003\u0002^«\u0010ëM+-ÃÙ´\u0001ö\u001bÑ¿DÚ\u0018è\u0018\u008fãëòí²v\u008aT`z\u0002·\u0006Õ)\u008c¤h\u009b,\u001b\u001d\u008a \u0006NøÙL?B\u008aw\u009dtÎÑ\u0011J7\u0011©=y²ä\u0095Ã«\r{'Ö\f\u009f#";
      int var6 = "Ø\u0092V\n<H¥)ßðÈ<È\u0004Ç\u001bÒÁÍ\u0004\u008dB\u009e5 |\u0099\u008aÌ5Ì\u0018/b!\u0084FUi\u0002lj\u001dC\u0099\u0016L·}R`)ÚKC^¾\u0010hÕÀ\u0016M¯\u001e0p½\u009c'ô9§\u0013\u0018øÆ}\u008d¤d6WJ»íJ5Ò\u0016\u001b=Qv\u0086\u0097Ñ¸z ¶\u0007Ö\u008ek\u0087\u0001È\u008bÒlë\u000eàÔ(ö\u0089¯ejHwIè°¡e\u0003\u0002^«\u0010ëM+-ÃÙ´\u0001ö\u001bÑ¿DÚ\u0018è\u0018\u008fãëòí²v\u008aT`z\u0002·\u0006Õ)\u008c¤h\u009b,\u001b\u001d\u008a \u0006NøÙL?B\u008aw\u009dtÎÑ\u0011J7\u0011©=y²ä\u0095Ã«\r{'Ö\f\u009f#"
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
                     s = new k9(var11);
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

                  var4 = "1/å{u\tùßi\rÝ=¥\fM\u0005\u0010<NÅ7\u001c\b\u0086¨í|\u0004fòã\u0012\u0018\u0004\u0000[ï¹!&Þûîö\b\u0014ç\u009d\u0012Ý+nG»Ê?\"";
                  var6 = "1/å{u\tùßi\rÝ=¥\fM\u0005\u0010<NÅ7\u001c\b\u0086¨í|\u0004fòã\u0012\u0018\u0004\u0000[ï¹!&Þûîö\b\u0014ç\u009d\u0012Ý+nG»Ê?\"".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15450;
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
         throw new RuntimeException("a/k9", var11);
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
         throw new RuntimeException("a/k9" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 52;
         case 1 -> 29;
         case 2 -> 42;
         case 3 -> 45;
         case 4 -> 21;
         case 5 -> 46;
         case 6 -> 37;
         case 7 -> 49;
         case 8 -> 58;
         case 9 -> 0;
         case 10 -> 30;
         case 11 -> 26;
         case 12 -> 4;
         case 13 -> 24;
         case 14 -> 59;
         case 15 -> 33;
         case 16 -> 6;
         case 17 -> 60;
         case 18 -> 17;
         case 19 -> 25;
         case 20 -> 54;
         case 21 -> 43;
         case 22 -> 63;
         case 23 -> 11;
         case 24 -> 7;
         case 25 -> 5;
         case 26 -> 31;
         case 27 -> 16;
         case 28 -> 15;
         case 29 -> 35;
         case 30 -> 50;
         case 31 -> 27;
         case 32 -> 18;
         case 33 -> 10;
         case 34 -> 28;
         case 35 -> 62;
         case 36 -> 22;
         case 37 -> 44;
         case 38 -> 39;
         case 39 -> 47;
         case 40 -> 3;
         case 41 -> 57;
         case 42 -> 14;
         case 43 -> 8;
         case 44 -> 1;
         case 45 -> 32;
         case 46 -> 9;
         case 47 -> 51;
         case 48 -> 19;
         case 49 -> 41;
         case 50 -> 55;
         case 51 -> 12;
         case 52 -> 23;
         case 53 -> 2;
         case 54 -> 48;
         case 55 -> 53;
         case 56 -> 40;
         case 57 -> 36;
         case 58 -> 34;
         case 59 -> 20;
         case 60 -> 61;
         case 61 -> 56;
         case 62 -> 38;
         default -> 13;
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
      f[0] = "\u0002uvX";
      f[1] = "\u0012\u007f>\u0000";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\u0012:R(";
      f[4] = "X\u0013\\B";
      f[5] = "\u0011&*\u001b\u0005O\u001a);TbM\u001f\"$5^W4!\u001e\u0015^M\u001f4\u0019\u0002HF\u000b35\u0015E";
      f[6] = "|?'\u007f";
      f[7] = "*l\u00175";
      f[8] = "|&\u0013*";
      f[9] = "\rR~\"";
      f[10] = "c}\\2";
      f[11] = ">\b?(\tc5\u0007.ghm>\f*=";
      f[12] = "\u001fffv<M@#mrM)#\".s&\f\u001d#pe3";
      f[13] = "\u0006rS\u0013`J\u000f-Szf1W%\u0004\u0010\u007fQ\u0002+R\u001f\u000f\n\u0006\u007f^\no_\b)Qz";
      f[14] = "\u0010$\u001c.\u0013rOa\u0017*b1,`T+\t3\u0012a\n=\u001c";
      f[15] = "XU+_X\u0014X\u0002 \\7\rf\u0007w\u0003[\u001b\u0006\u0007 \bX";
      f[16] = "(\u0017bN_\u0003!Hb'hx{\u0010z]\f\u0003%L8X0A$\u0014`_Y\u0002.Ao'\n\u001d~RyEA\u001d;\u0010\u0005";
      f[17] = "\u0012a\u001ag/~\u001b>\u001a\u000e<\u0005Af\u0002t|~\u001f:@q@";
      f[18] = "\nYYd\u000fq\u0003\u0006Y\r?\nY\u0002\u0000h\u0018c\u001a\bUg`1\u0007\u0016_q\u001dh\u001b\u0015\u0000\r";
      f[19] = "\u0014be.k\u0002K'n*\u001ax(&-+qC\u0016's=d";
      f[20] = "k\u0001&GC'4D-C2]({i\u0017^v,EhIHc";
      f[21] = "\u000eU\u001bX#\u0000Q\u0010\u0010\\RB2\u0011S]9A\f\u0010\rK,";
      f[22] = "ct\u0006}VL<1\ry'\u0019_0NxL\ra1\u0010nY";
      f[23] = "F@\bKX\f\u0019\u0005\u0003O)gz\u0004@NBMD\u0005\u001eXW";
      f[24] = "!(aYk\u0014~mj]\u001aO\u001dl)\\qU#mwJd";
      f[25] = "4@\u00066Nl=\u001f\u0006_[\u0017gG\u001e%\u001dl9\u001b\\ !.8C\u0004'Hm2\u0016\u000b_\u001e/.\u001d\u0018`@&8\u001ea";
      f[26] = "\u0013U\u00198\"qL\u0010\u0012<S\f/\u0012Y##&\u0014C\u0013o#";
      f[27] = "\u0004.]\u0006a\u001c\rq]oogWu\u0004\nv\u000e\u0014\u007fQ\u0005\u000e\\\ta[\u0013s\u0005\u0015b\u0004o";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, k9.class.getClassLoader());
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
            var12 = f(831651967954887L, 0L);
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
            var23 = f(831651967954887L, 0L);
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
            var23 = f(831651967954887L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'q' && var8 != 164 && var8 != 'P' && var8 != 209) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'P') {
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
         throw new RuntimeException("a/k9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
