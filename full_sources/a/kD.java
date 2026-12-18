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

public class kD extends Z2<qb> {
   public static final kD Z;
   private static final long a = odd.tV(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[31];
   private static final String[] g = new String[31];

   private kD(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"o">(18079, 4578840421708689400L ^ var1),
            List.of(
               new rr(a<"o">(10391, 8433748107714920947L ^ var1), new lR(b<"Ú">(3943178950268156410L, var1), null, false), false),
               new rr(a<"o">(21377, 54254612617132781L ^ var1), new lR(b<"Ú">(3944479757786270353L, var1), null, false), false)
            ),
            List.of(
               new Bn(a<"o">(14000, 9100280372328898518L ^ var1), null),
               new Bn(a<"o">(20521, 4945743314431441225L ^ var1), null),
               new Bn(a<"o">(11963, 523206024239024089L ^ var1), null),
               new Bn(a<"o">(27608, 6438364975955591863L ^ var1), null),
               new Bn(a<"o">(31504, 7410509625146331761L ^ var1), null),
               new Bn(a<"o">(25706, 50615628680711433L ^ var1), null),
               new Bn(a<"o">(6901, 5231862414807413648L ^ var1), null),
               new Bn(a<"o">(16513, 6190997051364010476L ^ var1), null)
            )
         ),
         qb.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My G(qb var1, int var2) {
      long var3 = a ^ 69254119596196L;

      try {
         switch (var2) {
            case 0:
               return b<"Ø">(var1, -4899377421370780228L, var3);
            case 1:
               return b<"Ø">(var1, -4899204835002428228L, var3);
            default:
               throw b<"Ê">(this, var2, -4898827443744564920L, var3);
         }
      } catch (Pl var5) {
         throw b<"æ">(var5, -4899086884433429330L, var3);
      }
   }

   public f3 S(qb var1, int var2) {
      long var3 = a ^ 25801571922640L;

      try {
         switch (var2) {
            case 0:
               return b<"Ø">(var1, 7958358408647958701L, var3);
            case 1:
               return b<"Ø">(var1, 7959373026560256483L, var3);
            case 2:
               return b<"Ø">(var1, 7958192857508173935L, var3);
            case 3:
               return b<"Ø">(var1, 7959006032125601422L, var3);
            case 4:
               return b<"Ø">(var1, 7959100686095015074L, var3);
            case 5:
               return b<"Ø">(var1, 7959131823120927156L, var3);
            case 6:
               return b<"Ø">(var1, 7959566464214641653L, var3);
            case 7:
               return b<"Ø">(var1, 7960006813046849663L, var3);
            default:
               throw b<"Ê">(this, var2, 7959311919753417950L, var3);
         }
      } catch (Pl var5) {
         throw b<"æ">(var5, 7959791165856034522L, var3);
      }
   }

   public qb l() {
      return new qb();
   }

   static {
      long var9 = a ^ 6557780930784L;
      long var11 = var9 ^ 62678528607835L;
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
      String var4 = "\u0098ïë\u0006V*á\u0093£ÌÌ«qå|(\u0098-\u0098\u0089úâÌµ\u009c\u001d\u009d?W\u0017²Â\u0018e·ïæN¯-\u00925\u001e¹3¡Ï_*õ\u0001~\fýIÁÂ\u0010bi}Õ4Íõ\u0091\u0003WÏãÑÔ1ò\u0010a_RQHqÖ¦¤Ó\u0005\u0019uä#k òÝ6\u008dM0\u0094ªØrePw±«ü²\u0082wyNÁ\u0098T\u0007c\u0017\u009eqAt²\u0018$R?ñ\u0098\bë\u0086\u0096[¡¸7Ø)\u0018\u008a<~i<y \u0081\u0018®`\u008a\u0014QÓeu\u0001î\u000b\u007fm?\u001eãË(÷\u001c\u0085¢ªv\u0018\u0091ø{JqÔ¦\u00184©\u00ad[\u007f1åe\u0000\u0018þWëÖ[£\u0010]ÄÈ F×Ëk\u009b\u001a©\u0081\u0014è k";
      int var6 = "\u0098ïë\u0006V*á\u0093£ÌÌ«qå|(\u0098-\u0098\u0089úâÌµ\u009c\u001d\u009d?W\u0017²Â\u0018e·ïæN¯-\u00925\u001e¹3¡Ï_*õ\u0001~\fýIÁÂ\u0010bi}Õ4Íõ\u0091\u0003WÏãÑÔ1ò\u0010a_RQHqÖ¦¤Ó\u0005\u0019uä#k òÝ6\u008dM0\u0094ªØrePw±«ü²\u0082wyNÁ\u0098T\u0007c\u0017\u009eqAt²\u0018$R?ñ\u0098\bë\u0086\u0096[¡¸7Ø)\u0018\u008a<~i<y \u0081\u0018®`\u008a\u0014QÓeu\u0001î\u000b\u007fm?\u001eãË(÷\u001c\u0085¢ªv\u0018\u0091ø{JqÔ¦\u00184©\u00ad[\u007f1åe\u0000\u0018þWëÖ[£\u0010]ÄÈ F×Ëk\u009b\u001a©\u0081\u0014è k"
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
                     Z = new kD(var11);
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

                  var4 = "º;ÝgU\u0081\u009eCD\u0082]j\u0003\u0000§Q\u0018µ\u0011Äû·\u0002\u008b¿\u0010\u009e\u0088\u001d;Í<\u0015\u0012=>ÙÁ.\u00adê";
                  var6 = "º;ÝgU\u0081\u009eCD\u0082]j\u0003\u0000§Q\u0018µ\u0011Äû·\u0002\u008b¿\u0010\u009e\u0088\u001d;Í<\u0015\u0012=>ÙÁ.\u00adê".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8158;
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
         throw new RuntimeException("a/kD", var11);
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
         throw new RuntimeException("a/kD" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 4;
         case 1 -> 52;
         case 2 -> 50;
         case 3 -> 26;
         case 4 -> 25;
         case 5 -> 0;
         case 6 -> 47;
         case 7 -> 63;
         case 8 -> 2;
         case 9 -> 11;
         case 10 -> 20;
         case 11 -> 58;
         case 12 -> 6;
         case 13 -> 45;
         case 14 -> 37;
         case 15 -> 13;
         case 16 -> 30;
         case 17 -> 56;
         case 18 -> 7;
         case 19 -> 21;
         case 20 -> 9;
         case 21 -> 3;
         case 22 -> 53;
         case 23 -> 51;
         case 24 -> 61;
         case 25 -> 15;
         case 26 -> 8;
         case 27 -> 29;
         case 28 -> 27;
         case 29 -> 60;
         case 30 -> 5;
         case 31 -> 35;
         case 32 -> 33;
         case 33 -> 40;
         case 34 -> 43;
         case 35 -> 49;
         case 36 -> 23;
         case 37 -> 54;
         case 38 -> 59;
         case 39 -> 12;
         case 40 -> 62;
         case 41 -> 14;
         case 42 -> 1;
         case 43 -> 34;
         case 44 -> 48;
         case 45 -> 28;
         case 46 -> 57;
         case 47 -> 36;
         case 48 -> 31;
         case 49 -> 32;
         case 50 -> 16;
         case 51 -> 41;
         case 52 -> 19;
         case 53 -> 39;
         case 54 -> 44;
         case 55 -> 42;
         case 56 -> 24;
         case 57 -> 18;
         case 58 -> 55;
         case 59 -> 46;
         case 60 -> 38;
         case 61 -> 10;
         case 62 -> 17;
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
      f[0] = "\"W\\h";
      f[1] = "Z\u0013[_";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "dYJa";
      f[4] = "qll@";
      f[5] = "M\u0019\u0012?";
      f[6] = "<&mm";
      f[7] = "Q6\u000en}wZ9\u001f!\u001au_2\u0000@&ot1:`&u_$=w0~K#\u0011`=";
      f[8] = "jd\b\u001a";
      f[9] = "\u0013,*u";
      f[10] = "xJ,A";
      f[11] = "p9\rv";
      f[12] = "V\u0003\\'P\u001b]\fMh1\u0015V\u0007I2";
      f[13] = "MXA^!o\u0006\u001c_\n_^vZ^^;kK[PE>";
      f[14] = "\f\u00035+y6GG+\u007f\u0007 7\u0001*+c2\n\u0000$0f";
      f[15] = "AiV.HA\u0006}\u001d(wS~<M5\u001d\u0015\u0015{Y~\u001b";
      f[16] = "bSXEK\u001a:\u001bK juvGP\u001fZKlZS \b\bj[SEQ\u001cq\u001c(\u0010\u000b\brQVNSIg#";
      f[17] = "4\f<\u0005\u0018\r\u007fH\"Qf\"\u000f\u000e#\u0005\u0002\t2\u000f-\u001e\u0007";
      f[18] = "\u000eK\u001b1:\bV\u0003\bT)g[\u0004Tk9\u0000\f\u0000\u001bm@[X\u0004T-'\f\\KRT";
      f[19] = "\"\u00025\u000bK'8\u001f64_}_[+Z\u001ec-\u00071]\u0011";
      f[20] = "f1\b&,H>y\u001bC\u0019'r%\u0000|=\u0019h8\u0003CoZn9\u0003&6Nu~xyf\u001dlpF\"gFfA";
      f[21] = "9O(jV4a\u0007;\u000fH[-[ 0Ge7F#\u000f";
      f[22] = "\u0012mO+f\u007fJ%\\NC\u0010B`^6gu\u001btEq\u001c,\u000bt\u000fqc/\u0019vEN";
      f[23] = "\u0006iG*K\tM-Y~5&BP\u0003/P\u0002Vm\u0002!K\u0007";
      f[24] = "G,T7G{\fhJc9l|.K7]\u007fA/E,X";
      f[25] = "`\u0015\re\u0000\u0006+Q\u00131~\u0006[\u0017\u0012e\u001a\u0002f\u0016\u001c~\u001f";
      f[26] = "U\u0004iG]\u007f\u0012\u0010\"Ab{jQr\\\b+\u0001\u0016f\u0017\u000e";
      f[27] = "r\u001c\u0001\u0003KS9X\u001fW5mI\u001e\u001e\u0003QWt\u001f\u0010\u0018T";
      f[28] = ")(RQtcblL\u0005\nm\u0012*MQng/+CJk";
      f[29] = ",\u000f\u001f\\\u001cBtG\f9\u0007-|\u0002\u000eA\u001dH%\u0016\u0015\u0006f\u00115\u0016_\u0006\u0019\u0012'\u0014\u00159";
      f[30] = "V~pyc\u001b\u001d:n-\u001d3myf\u007f}I\u001cw1py";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kD.class.getClassLoader());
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
            var12 = f(881766542999673L, 0L);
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
            var23 = f(881766542999673L, 0L);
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
            var23 = f(881766542999673L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 216 && var8 != 181 && var8 != 218 && var8 != 'K') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 202) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 230) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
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
         throw new RuntimeException("a/kD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
