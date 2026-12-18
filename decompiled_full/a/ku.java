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

public class ku extends Z2<q9> {
   public static final ku x;
   private static final long a = odd.bV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[36];
   private static final String[] g = new String[36];

   private ku(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"a">(32179, 1274710046426566355L ^ var1),
            List.of(
               new rr(a<"a">(16133, 9133701718849801314L ^ var1), new lR(b<"W">(-4978490117988587299L, var1), null, false), false),
               new rr(
                  a<"a">(10430, 828289694027045850L ^ var1),
                  new lR(b<"W">(-4980038731296016485L, var1), a<"a">(12711, 2073040803145892553L ^ var1), true),
                  false
               ),
               new rr(a<"a">(993, 4340439348781117575L ^ var1), new lR(b<"W">(-4976596922571616349L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"a">(22282, 982332544615621743L ^ var1), null),
               new Bn(a<"a">(5080, 4461426864801112249L ^ var1), null),
               new Bn(a<"a">(27295, 8692862900209949171L ^ var1), null),
               new Bn(a<"a">(26683, 2615887434336410456L ^ var1), null),
               new Bn(a<"a">(4952, 6092606263249887290L ^ var1), null),
               new Bn(a<"a">(10221, 1072867774213936261L ^ var1), null),
               new Bn(a<"a">(27650, 8968308609321672559L ^ var1), null),
               new Bn(a<"a">(2453, 3143284448721926906L ^ var1), null)
            )
         ),
         q9.class
      );
   }

   @Override
   public List<_A<?>> d() {
      long var1 = a ^ 103890305390539L;
      return List.of(b<"W">(8628215345655411091L, var1));
   }

   public My y(q9 var1, int var2) {
      long var3 = a ^ 6350823081200L;

      try {
         switch (var2) {
            case 0:
               return b<"Ô">(var1, 2631612216975490503L, var3);
            case 1:
               return b<"Ô">(var1, 2631883912816381813L, var3);
            case 2:
               return b<"Ô">(var1, 2633416802927113226L, var3);
            default:
               throw b<"t">(this, var2, 2631547206925595021L, var3);
         }
      } catch (Pl var5) {
         throw b<"à">(var5, 2631260461291970069L, var3);
      }
   }

   public f3 A(q9 var1, int var2) {
      long var3 = a ^ 6567681968639L;

      try {
         switch (var2) {
            case 0:
               return b<"Ô">(var1, 2992913195813629907L, var3);
            case 1:
               return b<"Ô">(var1, 2991523319533878502L, var3);
            case 2:
               return b<"Ô">(var1, 2992679362114457623L, var3);
            case 3:
               return b<"Ô">(var1, 2993558830376236751L, var3);
            case 4:
               return b<"Ô">(var1, 2993425981495691205L, var3);
            case 5:
               return b<"Ô">(var1, 2993639199529335128L, var3);
            case 6:
               return b<"Ô">(var1, 2993105967996746747L, var3);
            case 7:
               return b<"Ô">(var1, 2993378607163974746L, var3);
            default:
               throw b<"t">(this, var2, 2993764866064688902L, var3);
         }
      } catch (Pl var5) {
         throw b<"à">(var5, 2993518595209859866L, var3);
      }
   }

   public q9 s() {
      return new q9();
   }

   static {
      long var9 = a ^ 3403508315158L;
      long var11 = var9 ^ 53376090492669L;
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
      String var4 = "\u0001î)\b\u0099\u0003\u001f\u0080g«;\u008cë\u00929w\u0010]]\u0014A\u001d\u007fª\u0093ÿ1\u0012'\u001bÜ\"i .@0J\bò\u001b¿_\u0091è`(\u0086Ü_p¿ªn«y»øB\u0090\u001a¥4\u0098\u0011Ì\u0010\u0082ª_ä\u0095o[_\u0087*§¥\u0090ecz\u0010(\u001aô£4y\u0006tVéÊ\u001ad\u009fÑA Ö²*:Ö^³Àá6\u0095;\u0013\u0087Þ\u001aßB£[\bt\u008aU\u00adÞMæ\\jòt mI.øl\u001e@£¹\u00117\u0093\u009bæ8\u0093\u008c\u008bØ\u001du\u000e\tR\u0007GT\u0091j\u0003Âó \"\u009cJìÀý°±c¨\u008f/»\u009c\u001fÐ\u0004%Ü=\\^-X{æ\u008f&¥½ð;\u0018µVí\u0087\u0086¦äÉ_+b\u000e\u0087½\r\u001d¹¸â\u009b|\u008e\u009c\u0091 ¾Vµ®0ñ\u0015};HI\u0097y×\u0013A\u0012áÑ\u0099ªub\t\u0081;GÕ.f)w\u0010£\u0004\"S#ÿ\u0097¤Köt¤,Á\u0092©";
      int var6 = "\u0001î)\b\u0099\u0003\u001f\u0080g«;\u008cë\u00929w\u0010]]\u0014A\u001d\u007fª\u0093ÿ1\u0012'\u001bÜ\"i .@0J\bò\u001b¿_\u0091è`(\u0086Ü_p¿ªn«y»øB\u0090\u001a¥4\u0098\u0011Ì\u0010\u0082ª_ä\u0095o[_\u0087*§¥\u0090ecz\u0010(\u001aô£4y\u0006tVéÊ\u001ad\u009fÑA Ö²*:Ö^³Àá6\u0095;\u0013\u0087Þ\u001aßB£[\bt\u008aU\u00adÞMæ\\jòt mI.øl\u001e@£¹\u00117\u0093\u009bæ8\u0093\u008c\u008bØ\u001du\u000e\tR\u0007GT\u0091j\u0003Âó \"\u009cJìÀý°±c¨\u008f/»\u009c\u001fÐ\u0004%Ü=\\^-X{æ\u008f&¥½ð;\u0018µVí\u0087\u0086¦äÉ_+b\u000e\u0087½\r\u001d¹¸â\u009b|\u008e\u009c\u0091 ¾Vµ®0ñ\u0015};HI\u0097y×\u0013A\u0012áÑ\u0099ªub\t\u0081;GÕ.f)w\u0010£\u0004\"S#ÿ\u0097¤Köt¤,Á\u0092©"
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
                     x = new ku(var11);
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

                  var4 = "n\u0018,.Lùn\u008f\u0086\u000e£¾/[7K L×?3Ã\u009e]·\u0092iNïù«sc´Þ#¸\u0097\u0082\nàúÎfË\u0003M¨\u0086";
                  var6 = "n\u0018,.Lùn\u008f\u0086\u000e£¾/[7K L×?3Ã\u009e]·\u0092iNïù«sc´Þ#¸\u0097\u0082\nàúÎfË\u0003M¨\u0086".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18831;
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
         throw new RuntimeException("a/ku", var11);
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
         throw new RuntimeException("a/ku" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 35;
         case 1 -> 13;
         case 2 -> 52;
         case 3 -> 20;
         case 4 -> 32;
         case 5 -> 41;
         case 6 -> 50;
         case 7 -> 44;
         case 8 -> 51;
         case 9 -> 0;
         case 10 -> 12;
         case 11 -> 15;
         case 12 -> 56;
         case 13 -> 61;
         case 14 -> 29;
         case 15 -> 10;
         case 16 -> 17;
         case 17 -> 58;
         case 18 -> 46;
         case 19 -> 38;
         case 20 -> 16;
         case 21 -> 60;
         case 22 -> 7;
         case 23 -> 48;
         case 24 -> 49;
         case 25 -> 6;
         case 26 -> 1;
         case 27 -> 11;
         case 28 -> 54;
         case 29 -> 47;
         case 30 -> 18;
         case 31 -> 34;
         case 32 -> 21;
         case 33 -> 63;
         case 34 -> 14;
         case 35 -> 24;
         case 36 -> 9;
         case 37 -> 23;
         case 38 -> 57;
         case 39 -> 19;
         case 40 -> 2;
         case 41 -> 33;
         case 42 -> 42;
         case 43 -> 55;
         case 44 -> 8;
         case 45 -> 40;
         case 46 -> 37;
         case 47 -> 26;
         case 48 -> 53;
         case 49 -> 59;
         case 50 -> 31;
         case 51 -> 30;
         case 52 -> 27;
         case 53 -> 28;
         case 54 -> 25;
         case 55 -> 36;
         case 56 -> 5;
         case 57 -> 4;
         case 58 -> 45;
         case 59 -> 62;
         case 60 -> 39;
         case 61 -> 3;
         case 62 -> 43;
         default -> 22;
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
      f[0] = "\u000bz)5";
      f[1] = "G7,1";
      f[2] = "2SGD";
      f[3] = int.class;
      g[3] = "java/lang/Integer";
      f[4] = "CC&2";
      f[5] = "1\fk\u001b";
      f[6] = "\u000boAM\u001f:\u0000`P\u0002x8\u0005kOcD\".huCD8\u0005}rTR3\u0011z^C_";
      f[7] = "#[d6";
      f[8] = ")h`N";
      f[9] = "1M\u007f&";
      f[10] = "c\u0000\u0001`";
      f[11] = "\u0012AR0";
      f[12] = "S\u0012\u0005p";
      f[13] = ":daY";
      f[14] = "\u0019RP@QR\u0012]A\u000f0\\\u0019VEU";
      f[15] = "%Q({\u0003jaJ*i\u007f\\\u001c\n4l\u0016}wN/n\u0004";
      f[16] = "\u001b<m%\t\u000fDqv835%2r:M\u0002[ph,V";
      f[17] = "\u0015\n}\u0013Ex\bQlnW\u0019LY{\u0003K \rRp\t&#\u0015So\u0015\u0016}LIqn\u0016a\u0004L.\f\u0017u\u000bS\u0014";
      f[18] = "+\":\u001d\u001c%o98\u000f`7\u0012y&\n\t2y==\b\u001b";
      f[19] = "Y\u0006\u0002<:7\u0006K\u0019!\u0000*g\b\u001d#~:\u0019J\u00075e";
      f[20] = "K\u0007tL{!V\\e1c@\u0012Tr\\uyS_yV\u0018";
      f[21] = "B\u0014\u0015nx\r\u0003\u001f\u001ed\u0015RK~Aqt\u0005\u001e\f\u0019m,M";
      f[22] = "\u000b^ZCN#T\u0013A^t\u00075PE\\\n.K\u0012_J\u0011";
      f[23] = "\u0014\u001ck\u0007\u0000>L\u0012?W`R%\u001d0\u0007\u000bo\u0014E>S[";
      f[24] = "Eq}k\u0019?X*l\u0016%^\u001f(tm\u0001nAqnszbIvjt\u00168L%+\u0016";
      f[25] = "R~qli/\u0013uzf\u0004p0\u0014#c>'\f(&a8-";
      f[26] = "4rD?1Rk?_\"\u000bvuC\u001c sHc=^:eS";
      f[27] = "X_v\u0005q\\\u0007\u0012m\u0018K@fQi\u001a5Q\u0018\u0013s\f.";
      f[28] = "\u0010G|/\nk\r\u001cmR\u0000\nM\u0004/m\fu\u0012G\u007fji7\nD*7\u0016hI\u0014-R";
      f[29] = "?B8'\u001c_`\u000f#:&T\u0001L'8XR\u007f\u000e=.C";
      f[30] = "wrlGZw(?wZ`BI|sX\u001ez7>iN\u0005";
      f[31] = "&'(\r4%;|9p6D|~!\u000b,t\"';\u0015Wx* ?\u0012;\"/s~p";
      f[32] = "{\u000ew\b3-$Cl\u0015\t(E\u0000h\u0017w ;Br\u0001l";
      f[33] = "g[l}m\f#@no\u0011-^\u0000pjx\u001b5Dkhj";
      f[34] = "-%e>>\n0~tC\u0014ktvc.0R5}h$]Q-|w8m\u000ftfiCfZ/!a2,\fp!\f";
      f[35] = "l!Dp7\u00013l_m\r\"R/Anq\u0006,|F~|";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, ku.class.getClassLoader());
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
            var12 = f(994010429376204L, 0L);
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
            var23 = f(994010429376204L, 0L);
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
            var23 = f(994010429376204L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 212 && var8 != 241 && var8 != 'W' && var8 != 216) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 224) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'W') {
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
         throw new RuntimeException("a/ku" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
