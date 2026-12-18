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

public class ZL extends Z2<q2> {
   public static final ZL c;
   private static final long a = odd.KJ(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[37];
   private static final String[] i = new String[37];

   private ZL(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"n">(14449, 6430736365278668176L ^ var1),
            List.of(
               new rr(a<"n">(24442, 2207141768277639830L ^ var1), new lR(b<"Ï">(-5251842811773565411L, var1), null, false), false),
               new rr(
                  a<"n">(30860, 8668678943356118374L ^ var1),
                  new lR(b<"Ï">(-5255156027590981459L, var1), a<"n">(11845, 6391748051775533997L ^ var1), false),
                  false
               )
            ),
            List.of(
               new Bn(a<"n">(18347, 1740883412112071244L ^ var1), null),
               new Bn(a<"n">(19296, 2326617947360908934L ^ var1), null),
               new Bn(a<"n">(9408, 385259784973531437L ^ var1), null),
               new Bn(a<"n">(7638, 566273048301043768L ^ var1), null),
               new Bn(a<"n">(16355, 5191515528593515020L ^ var1), null),
               new Bn(a<"n">(20794, 7483874750616489171L ^ var1), null),
               new Bn(a<"n">(475, 3681615730023373883L ^ var1), new lR(b<"Ï">(-5251583881554136997L, var1), null, false)),
               new Bn(a<"n">(4995, 8975799910180851303L ^ var1), null),
               new Bn(a<"n">(7324, 8642939046316605815L ^ var1), new lR(b<"Ï">(-5251583881554136997L, var1), null, false)),
               new Bn(a<"n">(23341, 1671424396322883272L ^ var1), null)
            )
         ),
         q2.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 49505629672328L;
      return List.of(b<"Ï">(8628727225536572191L, var1));
   }

   public My I(q2 var1, int var2) {
      long var3 = a ^ 45265100460564L;

      try {
         switch (var2) {
            case 0:
               return b<"U">(var1, 3903865568862440538L, var3);
            case 1:
               return b<"U">(var1, 3900203014286324387L, var3);
            default:
               throw b<"µ">(this, var2, 3900315086623215570L, var3);
         }
      } catch (Pl var5) {
         throw b<"õ">(var5, 3900880579362303636L, var3);
      }
   }

   public f3 I(q2 var1, int var2) {
      long var3 = a ^ 9921737512137L;

      try {
         switch (var2) {
            case 0:
               return b<"U">(var1, 3530032909011974515L, var3);
            case 1:
               return b<"U">(var1, 3526681361654496107L, var3);
            case 2:
               return b<"U">(var1, 3529341051337020395L, var3);
            case 3:
               return b<"U">(var1, 3530271799196354007L, var3);
            case 4:
               return b<"U">(var1, 3530571017747020201L, var3);
            case 5:
               return b<"U">(var1, 3530405501487630008L, var3);
            case 6:
               return b<"U">(var1, 3529916862348476961L, var3);
            case 7:
               return b<"U">(var1, 3529741786939124024L, var3);
            case 8:
               return b<"U">(var1, 3529887602910678946L, var3);
            case 9:
               return b<"U">(var1, 3530642708834695732L, var3);
            default:
               throw b<"µ">(this, var2, 3530791426315332182L, var3);
         }
      } catch (Pl var5) {
         throw b<"õ">(var5, 3530705650147665993L, var3);
      }
   }

   public q2 n() {
      return new q2();
   }

   static {
      long var9 = a ^ 22436664909693L;
      long var11 = var9 ^ 13723486562404L;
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
      String var4 = "=_y\">úàH\u008e\u0088\u00ad[<×`\u000bÕi:G\u000eÖF2:TôEÃN 7\u0018\u0007|W¦¡Ù\u0096\bU=Ð\u0004tÐ\u00adíÄ-\u001d¨÷\u00849R\u0018ÌG\u007f(@\bpDn¸\u008dNîÇ\u0000\u009e=mº\u0004£6?:\u0018è[Ý¦Éª\u0082ÇÞ§\u0004\r\u008cl\u0087ß\u008f¨(\u0090åíN@\u0018\b\u008ak\u0092.À¡ãõ\u001a-ª6%\u0084o\u0016\u0000])Ï+\u0092í\u0018åÂ\u000fûChÀ£Ê3eqÜ\u0004\u0086AüQÜôF\u008d¶Ý\u0010¶ànÙ\u008d·*\u007f$¬=0ã\u009fC\u0084\u0010\u0082ÉuÝ\u009ad¬\u0099\u009eR<5Vút?\u0010×\u001fâÊ\u0085,ã\u0013ö\nK\u0018Ë\u00808ß F#,{X\u001f¨\u009fÅã'\u0091a\u009eýÌßw7{\u000f\t\"Y7@9+ÅõÙ\u008b\u0010Ôa!>\nVÇs\u0091²\b××ÈE¸ ±U[¼Ó\u0011\t\u0095\u0014þ Ó\u0007Ý\u0004¾ð\u0094\u0095\u00050è\u0012\u0083\u0083b5\u0003Ñý\u0014^";
      int var6 = "=_y\">úàH\u008e\u0088\u00ad[<×`\u000bÕi:G\u000eÖF2:TôEÃN 7\u0018\u0007|W¦¡Ù\u0096\bU=Ð\u0004tÐ\u00adíÄ-\u001d¨÷\u00849R\u0018ÌG\u007f(@\bpDn¸\u008dNîÇ\u0000\u009e=mº\u0004£6?:\u0018è[Ý¦Éª\u0082ÇÞ§\u0004\r\u008cl\u0087ß\u008f¨(\u0090åíN@\u0018\b\u008ak\u0092.À¡ãõ\u001a-ª6%\u0084o\u0016\u0000])Ï+\u0092í\u0018åÂ\u000fûChÀ£Ê3eqÜ\u0004\u0086AüQÜôF\u008d¶Ý\u0010¶ànÙ\u008d·*\u007f$¬=0ã\u009fC\u0084\u0010\u0082ÉuÝ\u009ad¬\u0099\u009eR<5Vút?\u0010×\u001fâÊ\u0085,ã\u0013ö\nK\u0018Ë\u00808ß F#,{X\u001f¨\u009fÅã'\u0091a\u009eýÌßw7{\u000f\t\"Y7@9+ÅõÙ\u008b\u0010Ôa!>\nVÇs\u0091²\b××ÈE¸ ±U[¼Ó\u0011\t\u0095\u0014þ Ó\u0007Ý\u0004¾ð\u0094\u0095\u00050è\u0012\u0083\u0083b5\u0003Ñý\u0014^"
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
                     d = var7;
                     e = new ConcurrentHashMap();
                     c = new ZL(var11);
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

                  var4 = "fI\u008ae\u001ev÷\u0013+ÜÙô8-®\u0090\u0089\u0007¨ÒP\f\u009f.VÝ\u0082\u001bõfD<\u0010®¥\u009dí\u0093?ºð}9âÿ\u0089×ûû";
                  var6 = "fI\u008ae\u001ev÷\u0013+ÜÙô8-®\u0090\u0089\u0007¨ÒP\f\u009f.VÝ\u0082\u001bõfD<\u0010®¥\u009dí\u0093?ºð}9âÿ\u0089×ûû".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10996;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = e.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])f.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            f.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/ZL", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = d[var5].getBytes("ISO-8859-1");
      String var13 = a(((Cipher)var4[0]).doFinal(var9));
      var10000 = e.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/ZL" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 48;
         case 1 -> 33;
         case 2 -> 17;
         case 3 -> 18;
         case 4 -> 0;
         case 5 -> 13;
         case 6 -> 21;
         case 7 -> 54;
         case 8 -> 7;
         case 9 -> 47;
         case 10 -> 31;
         case 11 -> 49;
         case 12 -> 63;
         case 13 -> 27;
         case 14 -> 1;
         case 15 -> 22;
         case 16 -> 2;
         case 17 -> 24;
         case 18 -> 25;
         case 19 -> 60;
         case 20 -> 34;
         case 21 -> 61;
         case 22 -> 30;
         case 23 -> 23;
         case 24 -> 15;
         case 25 -> 32;
         case 26 -> 43;
         case 27 -> 40;
         case 28 -> 28;
         case 29 -> 12;
         case 30 -> 58;
         case 31 -> 52;
         case 32 -> 56;
         case 33 -> 20;
         case 34 -> 29;
         case 35 -> 11;
         case 36 -> 4;
         case 37 -> 50;
         case 38 -> 39;
         case 39 -> 16;
         case 40 -> 42;
         case 41 -> 10;
         case 42 -> 26;
         case 43 -> 59;
         case 44 -> 6;
         case 45 -> 57;
         case 46 -> 62;
         case 47 -> 51;
         case 48 -> 14;
         case 49 -> 5;
         case 50 -> 8;
         case 51 -> 9;
         case 52 -> 53;
         case 53 -> 36;
         case 54 -> 55;
         case 55 -> 38;
         case 56 -> 19;
         case 57 -> 3;
         case 58 -> 35;
         case 59 -> 44;
         case 60 -> 41;
         case 61 -> 37;
         case 62 -> 45;
         default -> 46;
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

      i[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      g[0] = "(0pq";
      g[1] = "\u0003ZO\u0010";
      g[2] = "\n\u0016Xw";
      g[3] = "L\u0006G\u0019";
      g[4] = "hj\u0004:";
      g[5] = int.class;
      i[5] = "java/lang/Integer";
      g[6] = "\\\u000f+\u0014;gW\u0000:[\\eR\u000b%:`\u007fy\b\u001f\u001a`eR\u001d\u0018\rvnF\u001a4\u001a{";
      g[7] = "6V\b\u0015";
      g[8] = "3\f\u00199";
      g[9] = "\u0011\u00101K";
      g[10] = "\u0014\u001av(";
      g[11] = "o\u0017\u00197";
      g[12] = ":1\u0004P";
      g[13] = "kOP`";
      g[14] = "1M\u0018\u001e\\O:B\tQ=A1I\r\u000b";
      g[15] = "-m\u0014` $!aKYGUly\u000e$~l\u007fqH";
      g[16] = "\u000e5\u0002nhdW2\u001bjQ2RLX><-F>\u0004d.?";
      g[17] = "C~9mM\nOrfT\r{\u0002j#)\u0013B\u0011be";
      g[18] = "f\u007f{\u0012_=0ye@/8W,vC\u00111+zp]C";
      g[19] = "LN\u001aW3/\u001a\u0011\nXM\u001fw\u001b\u001dO!q\u0014Q\u001cO=@K\u001f@\f4>\u0019\u0011\u0006TM";
      g[20] = ")\u001b\u0000R\f9\u007fD\u0010]r\u0017\u0012L\u001bR\u0012o)\u0015\u001cK\u0016V)\u0010\u001f[C5c\u0011\u001fGrfr\u001f\u0010Y\u0003:{\u001f\\7";
      g[21] = "[X\u001aV*PWTEoS!\u001aL\u0000\u0012t\u0018\tDF";
      g[22] = "\u0007\u001dp#j}^\u001ai'S+Od/'i%A\u0019{>><";
      g[23] = "8QkYA~aVr]x(k(4]B&~U`D\u0015?";
      g[24] = "(W\u0010Hgw$[Oq\u001ey\u0018[\u0019\u000b#a!H\u0011M";
      g[25] = "-VT[7=!Z\u000bbvLlBN\u001fiu\u007fJ\b";
      g[26] = "\n\u0002U\nnu\\]E\u0005\u0010{1WR\u0012|+R\u001dS\u0012`\u001a\rS\u000fQid_]I\t\u0010";
      g[27] = "YOU>rd\u000f\u0010E1\fbb\u001c\f$b{\u001cAF!}\u000b_\u001aH5|u\u0002PM*\f";
      g[28] = "\u0007\u0014\u000b\u000bn\u0006D\u001aT\u000f\u00009:Y\u001f\u000bd\u0010B\u001a\u0011T`";
      g[29] = "\"&E7{w.*\u001a\u000e-\u0006c2_s%?p:\u0019";
      g[30] = "ubl\u0017(p#drEXOD1aFf|8ggX4";
      g[31] = "k\u0005_Cxgg\t\u0000z\u0010\u0016*\u0011E\u0007&/9\u0019\u0003";
      g[32] = "^wD0Y\u001aR{\u001b\t\u0001k\u001fc^t\u0007R\fk\u0018";
      g[33] = "\u00151HX\u0010\u0000CnXWn\t.fSX\u000eV\u0015?TA\no";
      g[34] = "\u0007\u007fpk\u0017PQ `di~<(kk\t\u0006\u0007qlr\r?\u0007tobX\\Muo~i\u0001U,t~\tPApj\u000e";
      g[35] = "pzv\u001a\"{&|hHRMA){Klw=\u007f}U>";
      g[36] = "\u0003:\r=\u000f1\u000f6R\u0004q@\u0003z\u0017a\f?\u000ex\u00069";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, ZL.class.getClassLoader());
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            g[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  g[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(1011641741839562L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = i[var4];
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
            g[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(1011641741839562L, 0L);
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
                  g[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(1011641741839562L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'U' && var8 != 205 && var8 != 207 && var8 != 246) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 207) {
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
         throw new RuntimeException("a/ZL" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
