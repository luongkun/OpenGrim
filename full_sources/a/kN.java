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

public class kN extends Z2<qw> {
   public static final kN S;
   private static final long a = odd.QU(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private kN(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"t">(8275, 3751193996928856529L ^ var1),
            List.of(new rr(a<"t">(19539, 8888022994115386846L ^ var1), new lR(b<"i">(3219985826713941442L, var1), null, false), false)),
            List.of(
               new Bn(a<"t">(17734, 3177496516887172295L ^ var1), null),
               new Bn(a<"t">(9770, 2583880464700159918L ^ var1), null),
               new Bn(a<"t">(6277, 2304046118801017090L ^ var1), null),
               new Bn(a<"t">(31121, 8979238323759704081L ^ var1), null),
               new Bn(a<"t">(23916, 3208876216803314912L ^ var1), null),
               new Bn(a<"t">(11971, 3066665466586349382L ^ var1), null),
               new Bn(a<"t">(6575, 3337476046656768044L ^ var1), null),
               new Bn(a<"t">(19617, 4150218332766264615L ^ var1), null)
            )
         ),
         qw.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My J(qw var1, int var2) {
      long var3 = a ^ 45508152971022L;

      try {
         switch (var2) {
            case 0:
               return b<"ø">(var1, -2218395348594460298L, var3);
         }
      } catch (Pl var5) {
         throw b<"A">(var5, -2218479605934044242L, var3);
      }

      throw b<"Ú">(this, var2, -2218366242105193112L, var3);
   }

   public f3 C(qw var1, int var2) {
      long var3 = a ^ 20576362591514L;

      try {
         switch (var2) {
            case 0:
               return b<"ø">(var1, 6568446407601505209L, var3);
            case 1:
               return b<"ø">(var1, 6566872289157019300L, var3);
            case 2:
               return b<"ø">(var1, 6568256286797226641L, var3);
            case 3:
               return b<"ø">(var1, 6566758979277114845L, var3);
            case 4:
               return b<"ø">(var1, 6566575860695473817L, var3);
            case 5:
               return b<"ø">(var1, 6566671435302579739L, var3);
            case 6:
               return b<"ø">(var1, 6566392502854005473L, var3);
            case 7:
               return b<"ø">(var1, 6566643892438482565L, var3);
            default:
               throw b<"Ú">(this, var2, 6566256387222542927L, var3);
         }
      } catch (Pl var5) {
         throw b<"A">(var5, 6566911640533004730L, var3);
      }
   }

   public qw b() {
      return new qw();
   }

   static {
      long var9 = a ^ 8000620349750L;
      long var11 = var9 ^ 120888950351258L;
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
      String var4 = "¢0ª\u0097}ÍÚZ¾&Êò\u008cZ\u0080\r5?Mèæ\u0099ðpÐ18¢ý(çå ±î¤ý~ó|K¿\u00029ºI©\u0007\u008f\u0019ëç\u0003á\u008aËf&´K\u0084ü\u00ad4K êT~l{îé\u0006ß\"\u0006Û\u000e¬î\u008fO\u0089ýÇ,ïÐ\u0096-ùÝW\\<\u0094ã\u0010ßí\u0084µD¢çn8Æ\u0096v\u001c\"\u0091µ\u0010»ÆÓÿ\b<mJ\u0089\u0090\u0099\u00ad\u009d\u0082Ì] ¹)a\bâ£K\u0006B\u0003\u0017f\u008f7l\u009e\u0085¶¸\u0014\u0094\u007fÏ[kJÍnü\u009d!n ^Épí§\u001f+tÛê%òæ@\u0002º^Ñ\u0017\u008de|³`È%\u009céS\u0084[* Â\u0001OÒöN\u0097HÃY\t\u009eêf\u009eÀÂ\u0090TîZ+½ÓWy¬À\u009d$\u001dª";
      int var6 = "¢0ª\u0097}ÍÚZ¾&Êò\u008cZ\u0080\r5?Mèæ\u0099ðpÐ18¢ý(çå ±î¤ý~ó|K¿\u00029ºI©\u0007\u008f\u0019ëç\u0003á\u008aËf&´K\u0084ü\u00ad4K êT~l{îé\u0006ß\"\u0006Û\u000e¬î\u008fO\u0089ýÇ,ïÐ\u0096-ùÝW\\<\u0094ã\u0010ßí\u0084µD¢çn8Æ\u0096v\u001c\"\u0091µ\u0010»ÆÓÿ\b<mJ\u0089\u0090\u0099\u00ad\u009d\u0082Ì] ¹)a\bâ£K\u0006B\u0003\u0017f\u008f7l\u009e\u0085¶¸\u0014\u0094\u007fÏ[kJÍnü\u009d!n ^Épí§\u001f+tÛê%òæ@\u0002º^Ñ\u0017\u008de|³`È%\u009céS\u0084[* Â\u0001OÒöN\u0097HÃY\t\u009eêf\u009eÀÂ\u0090TîZ+½ÓWy¬À\u009d$\u001dª"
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
                     S = new kN(var11);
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

                  var4 = "MÙ{ÅÇÅ¤A}¡P o»·\u0087ÍO0\u00ad\u001dÒ âÐ\u001fõÑ±ð\u0007\u0004\u0018\u0091_Î\u0092^h\u0085çB\u0007éc\u0015:p]b\u00963[}\u009c,\u0083";
                  var6 = "MÙ{ÅÇÅ¤A}¡P o»·\u0087ÍO0\u00ad\u001dÒ âÐ\u001fõÑ±ð\u0007\u0004\u0018\u0091_Î\u0092^h\u0085çB\u0007éc\u0015:p]b\u00963[}\u009c,\u0083"
                     .length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15657;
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
         throw new RuntimeException("a/kN", var11);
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
         throw new RuntimeException("a/kN" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 41;
         case 1 -> 16;
         case 2 -> 15;
         case 3 -> 3;
         case 4 -> 19;
         case 5 -> 56;
         case 6 -> 24;
         case 7 -> 14;
         case 8 -> 12;
         case 9 -> 60;
         case 10 -> 10;
         case 11 -> 11;
         case 12 -> 39;
         case 13 -> 62;
         case 14 -> 34;
         case 15 -> 43;
         case 16 -> 46;
         case 17 -> 26;
         case 18 -> 53;
         case 19 -> 27;
         case 20 -> 4;
         case 21 -> 25;
         case 22 -> 47;
         case 23 -> 50;
         case 24 -> 42;
         case 25 -> 20;
         case 26 -> 57;
         case 27 -> 29;
         case 28 -> 49;
         case 29 -> 5;
         case 30 -> 22;
         case 31 -> 23;
         case 32 -> 38;
         case 33 -> 48;
         case 34 -> 36;
         case 35 -> 54;
         case 36 -> 37;
         case 37 -> 55;
         case 38 -> 51;
         case 39 -> 9;
         case 40 -> 40;
         case 41 -> 30;
         case 42 -> 59;
         case 43 -> 35;
         case 44 -> 6;
         case 45 -> 52;
         case 46 -> 2;
         case 47 -> 21;
         case 48 -> 7;
         case 49 -> 17;
         case 50 -> 58;
         case 51 -> 1;
         case 52 -> 45;
         case 53 -> 44;
         case 54 -> 13;
         case 55 -> 31;
         case 56 -> 61;
         case 57 -> 8;
         case 58 -> 18;
         case 59 -> 28;
         case 60 -> 63;
         case 61 -> 33;
         case 62 -> 32;
         default -> 0;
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
      f[0] = "\bbg\u0018";
      f[1] = "s\u0003&N";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "\f_2.";
      f[4] = "|_>c";
      f[5] = " =D^[\u0011+2U\u0011<\u0013.9Jp\u0000\t\u0005:pP\u0000\u0013./wG\u0016\u0018:([P\u001b";
      f[6] = "(W`1";
      f[7] = "*}pB";
      f[8] = "\u0013\u0018d8";
      f[9] = "L\\5'";
      f[10] = "\u0017[B>";
      f[11] = "1'9\u00122\u001a:((]S\u00141#,\u0007";
      f[12] = "tN'\u001c\n4%\u0013%e3MvG'X\u0013'0\u000b#\u0003xt6\u000b:TE'>\u0013xeB!(\u0014;\u0015@s(KG";
      f[13] = "?M|\u001e;CbObEWw\u0003\u0013pO)\u0013r@nZ>";
      f[14] = "8\\$\"i\u001be^:y\u0005\b\u0004\u0002(s{KuQ6fl";
      f[15] = "}0?\u001cW\r{gh\f-\u0010B5c\u001bL\u0013&34L\\";
      f[16] = "ETK\u001eca\u0014\tIgS\u0018G]KZzr\u0001\u0011O\u0001\u0011!\u0007\u0011VV,r\u000f\t\u0014g/q\u000eT\u001b\u0007szB\u000f+";
      f[17] = "?&Y..Ln{[W=5=fE*m\bnn]h\\\t<oShl^?mXW";
      f[18] = "fn{T\u0014C73y-\f:dg{\u0010\rP\"+\u007fKf";
      f[19] = "+a\u001e\u0018&Vvc\u0000CJ|\u0017?\u0012I4\u0006fl\f\\#";
      f[20] = "\u0014#,M[wI!2\u00167]W@`\u000eXc\u001213\u0010Mt";
      f[21] = "\u007fR:\\\nB\"P$\u0007fPC\f6\r\u0018\u00122_(\u0018\u000f";
      f[22] = "\u0016Z@g\u0012 KX^<~%*\u0004L6\u0000p[WR#\u0017";
      f[23] = "\rbzJ=LP`d\u0011Qw1<v\u001b/\u001c@oh\u000e8";
      f[24] = "\u001c7KI=aMjI0&\u0018\u001c5\u001b\t#bU6\u0013]O#\u001c>\u0012\\5j\u001f6F0";
      f[25] = "Bq\u0017QN-\u001fs\t\n\"&~/\u001b\u0000\\}\u000f|\u0005\u0015K";
      f[26] = "e\na4,'4WcM\u0001^gJ}0oc4Ber^bfCkrn5eA`M";
      f[27] = "hmt=g{5ojf\u000bVT34en)?o>ff";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, kN.class.getClassLoader());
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
            var12 = f(810066023034035L, 0L);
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
            var23 = f(810066023034035L, 0L);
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
            var23 = f(810066023034035L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 248 && var8 != 196 && var8 != 'i' && var8 != 'J') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 248) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'i') {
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
         throw new RuntimeException("a/kN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
