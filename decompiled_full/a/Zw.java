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

public class Zw extends Z2<qu> {
   public static final Zw c;
   private static final long a = odd.bI(MethodHandles.lookup().lookupClass());
   private static final String[] d;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[29];
   private static final String[] i = new String[29];

   private Zw(int var1, char var2, short var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new C7(
            a<"u">(13198, 7223066944816702545L ^ var4),
            List.of(
               new rr(a<"u">(19754, 7659150076628146932L ^ var4), new lR(b<"µ">(-306726547731100629L, var4), null, false), false),
               new rr(a<"u">(2480, 8884923297763974753L ^ var4), new lR(b<"µ">(-306535490063864067L, var4), null, false), false)
            ),
            List.of(
               new Bn(a<"u">(23944, 3042358580248218203L ^ var4), null),
               new Bn(a<"u">(2888, 4925892903613815952L ^ var4), null),
               new Bn(a<"u">(9737, 779949026500375003L ^ var4), null),
               new Bn(a<"u">(28677, 8365064866040981464L ^ var4), null),
               new Bn(a<"u">(1378, 4398977350008066750L ^ var4), null),
               new Bn(a<"u">(14253, 8192807175581360244L ^ var4), null),
               new Bn(a<"u">(2014, 7562477485172903940L ^ var4), null),
               new Bn(a<"u">(25311, 1403444280330433796L ^ var4), null)
            )
         ),
         qu.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My a(qu var1, int var2) {
      long var3 = a ^ 61294738040665L;

      try {
         switch (var2) {
            case 0:
               return var1.Kj;
            case 1:
               return b<"A">(var1, 3092939778065261821L, var3);
            default:
               throw b<"O">(this, var2, 3093710131539663136L, var3);
         }
      } catch (Pl var5) {
         throw b<"Q">(var5, 3093633475951594636L, var3);
      }
   }

   public f3 Y(qu var1, int var2) {
      long var3 = a ^ 139469412018490L;

      try {
         switch (var2) {
            case 0:
               return b<"A">(var1, -1978241519263098884L, var3);
            case 1:
               return b<"A">(var1, -1977539481027636249L, var3);
            case 2:
               return b<"A">(var1, -1978378576466648147L, var3);
            case 3:
               return b<"A">(var1, -1977806116451720654L, var3);
            case 4:
               return b<"A">(var1, -1977868543845831846L, var3);
            case 5:
               return b<"A">(var1, -1977584808176262300L, var3);
            case 6:
               return b<"A">(var1, -1978194697502946996L, var3);
            case 7:
               return b<"A">(var1, -1977982456034059082L, var3);
            default:
               throw b<"O">(this, var2, -1977441091716944543L, var3);
         }
      } catch (Pl var5) {
         throw b<"Q">(var5, -1977781557790850321L, var3);
      }
   }

   public qu M() {
      return new qu();
   }

   static {
      long var9 = a ^ 112821409003409L;
      long var10001 = var9 ^ 34894950911020L;
      int var11 = (int)((var9 ^ 34894950911020L) >>> 32);
      int var12 = (int)((var9 ^ 34894950911020L) << 32 >>> 48);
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
      String[] var7 = new String[11];
      int var5 = 0;
      String var4 = "L\u0086YH¼íª\u0002MëSÃ¦ñB@\u0018\u0083\u0091yÐG¨ß\u0099húV%röÆXã£_\u00adê³jU +|BÂ¯å\t»ë1\u008b\u009açnè~ç§|y×\u0005Aâi\u0012¾úå¸Ä^\u0018èZ5ê\u008cõã§Ýea\u0000p\n\u0085j3\u0083÷\u009aò´ô\u0007 \u0017º)#è(\u0081Ê¢õ£&,¿WKy÷_Q\u0004½\u0097æq¹\u000e\u0090°®Lú\u0010\u008bÏ!JËN\u0089\u0085\u0092\u008a¢\u0015hc\u0006m =\u00960H\u008f¯çÜM\n \u0001o]\u0002±\u0092¼¹\u0096k=(ù\u0005æÍ\u0016Jîá5\u0018\n\u0003\u00adákT\u007f\u0010\u001cD¡1DÐ$Äo^\u0011\u00ad\u0005÷\u000e~\u0010¸ÿ\u0084ÿÖ?Q\u0082ÝÞ\u0087\u0095æ\u001a¡`";
      int var6 = "L\u0086YH¼íª\u0002MëSÃ¦ñB@\u0018\u0083\u0091yÐG¨ß\u0099húV%röÆXã£_\u00adê³jU +|BÂ¯å\t»ë1\u008b\u009açnè~ç§|y×\u0005Aâi\u0012¾úå¸Ä^\u0018èZ5ê\u008cõã§Ýea\u0000p\n\u0085j3\u0083÷\u009aò´ô\u0007 \u0017º)#è(\u0081Ê¢õ£&,¿WKy÷_Q\u0004½\u0097æq¹\u000e\u0090°®Lú\u0010\u008bÏ!JËN\u0089\u0085\u0092\u008a¢\u0015hc\u0006m =\u00960H\u008f¯çÜM\n \u0001o]\u0002±\u0092¼¹\u0096k=(ù\u0005æÍ\u0016Jîá5\u0018\n\u0003\u00adákT\u007f\u0010\u001cD¡1DÐ$Äo^\u0011\u00ad\u0005÷\u000e~\u0010¸ÿ\u0084ÿÖ?Q\u0082ÝÞ\u0087\u0095æ\u001a¡`"
         .length();
      char var3 = 16;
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
                     d = var7;
                     e = new ConcurrentHashMap();
                     c = new Zw(var11, (char)var12, (short)var13);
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

                  var4 = ":kGÜ~76^é\\\u0083BãÈ;£ª¬¯ñæo~\u0093\u0018)ÜE\u0094\u009d5\u0089\u0002àáªÈBmj\u0093RÍd35\u007fvá";
                  var6 = ":kGÜ~76^é\\\u0083BãÈ;£ª¬¯ñæo~\u0093\u0018)ÜE\u0094\u009d5\u0089\u0002àáªÈBmj\u0093RÍd35\u007fvá".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11366;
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
         throw new RuntimeException("a/Zw", var11);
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
         throw new RuntimeException("a/Zw" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 46;
         case 1 -> 45;
         case 2 -> 8;
         case 3 -> 44;
         case 4 -> 1;
         case 5 -> 63;
         case 6 -> 42;
         case 7 -> 2;
         case 8 -> 28;
         case 9 -> 18;
         case 10 -> 47;
         case 11 -> 53;
         case 12 -> 58;
         case 13 -> 27;
         case 14 -> 7;
         case 15 -> 15;
         case 16 -> 13;
         case 17 -> 40;
         case 18 -> 41;
         case 19 -> 25;
         case 20 -> 19;
         case 21 -> 32;
         case 22 -> 61;
         case 23 -> 11;
         case 24 -> 37;
         case 25 -> 56;
         case 26 -> 26;
         case 27 -> 31;
         case 28 -> 49;
         case 29 -> 9;
         case 30 -> 21;
         case 31 -> 34;
         case 32 -> 36;
         case 33 -> 52;
         case 34 -> 50;
         case 35 -> 33;
         case 36 -> 14;
         case 37 -> 6;
         case 38 -> 59;
         case 39 -> 17;
         case 40 -> 54;
         case 41 -> 3;
         case 42 -> 43;
         case 43 -> 0;
         case 44 -> 10;
         case 45 -> 16;
         case 46 -> 55;
         case 47 -> 62;
         case 48 -> 57;
         case 49 -> 51;
         case 50 -> 38;
         case 51 -> 12;
         case 52 -> 48;
         case 53 -> 4;
         case 54 -> 22;
         case 55 -> 20;
         case 56 -> 23;
         case 57 -> 29;
         case 58 -> 39;
         case 59 -> 35;
         case 60 -> 60;
         case 61 -> 30;
         case 62 -> 5;
         default -> 24;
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
      g[0] = "A)UM";
      g[1] = "0>i\u0006";
      g[2] = int.class;
      i[2] = "java/lang/Integer";
      g[3] = "iCyX";
      g[4] = "\u001eIyfk\t\u0015Fh)\f\u000b\u0010MwH0\u0011;NMh0\u000b\u0010[J\u007f&\u0000\u0004\\fh+";
      g[5] = "WkwN";
      g[6] = "nDi[";
      g[7] = "M\u000fg\u0003";
      g[8] = "p\f \u001d";
      g[9] = "\r5\u0013z";
      g[10] = "*l}R";
      g[11] = "@\f/MN5K\u0003>\u0002/;@\b:X";
      g[12] = "Qd4\u0006\u0005.\u0001i+Z=\tl%-\u0005[l\u0016u \u001a\u0007";
      g[13] = "UI|{Tv\nA3\"dUi\u0014=$[1QVh=\u000f";
      g[14] = "\u0003\u0010>S9mS\u001d!\u000f\u0001n>Q'Pg/D\u0001*O;";
      g[15] = "WP\u0005\\\u0015N\bXJ\u0005%Jk\rD\u0003\u001a\tSO\u0011\u001aN";
      g[16] = "_6\\Y$p\u0000>\u0013\u0000\u0014Mck\u001d\u0006+7[)H\u001f\u007f";
      g[17] = "C%*2\rNZ,.\u000fh+\u001c-/i\u0007J\u001a01>7\u0010\u0014:*e\u000f\u0012_:%\u000f";
      g[18] = "4'/\u000f|>-.+2/[kmv\u00038&-m#\bFb+1+\u0002'd6/|2|>>=)W6\"34M";
      g[19] = "3{h\u000eTOls'Wdrp\u0019'\u0000\u0004\r5!eU\u001dY";
      g[20] = "fWKNRh9_\u0004\u0017bmZ\n\n\u0011]/bH_\b\t";
      g[21] = "'2\u0006L<Dx:I\u0015\fV\u001boG\u00133\u0003#-\u0012\ng";
      g[22] = "\u007f\tJN\t;f\u0000NsZ^\"\u0002HKB='BS\u00103ec\u0018\u0010\u0002P`#\u0003Ks";
      g[23] = "0_r\u0018;\u001b)Vv%D~o\u0015+\u0014\u007f\u0003)\u0015~\u001f\u0001";
      g[24] = "\"WgvXH}_(/hd\u001e\n&)W\u000f&Hs0\u0003";
      g[25] = "+\f03Y\u0017t\u0004\u007fji\u000b\u0017QqlVP/\u0013$u\u0002";
      g[26] = "\u001a~5zZS\u0003w1G\u00016Ev0!PWCk.v`\rMa5-X\u000f\u0006a:G";
      g[27] = "\u0002-\n.\u001b\u0000\u001b$\u000e\u0013pe]gS\"_\u0018\u001bg\u0006)!\\\u001d;\u000e#@Z\u0000%Y\u0013\u001f\u0001Z1\u0002h[\u0006\u001f8h";
      g[28] = "&_{\u0004V\u001dyW4]f'\u001a\u0000k\u0002Z\u0011'\fdV\f";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4], false, Zw.class.getClassLoader());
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
            var12 = f(811475250772976L, 0L);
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
            var23 = f(811475250772976L, 0L);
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
            var23 = f(811475250772976L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 'F' && var8 != 181 && var8 != 'g') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'O') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'F') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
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
         throw new RuntimeException("a/Zw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
