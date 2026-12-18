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

public class k8 extends Z2<IE> {
   public static final k8 z;
   private static final long a = odd.KW(MethodHandles.lookup().lookupClass());
   private static final String[] c;
   private static final ConcurrentMap d;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[28];
   private static final String[] g = new String[28];

   private k8(long var1) {
      var1 = a ^ var1;
      super(
         new C7(
            a<"i">(27570, 7926155314641392852L ^ var1),
            List.of(new rr(a<"i">(27848, 2274314419419501482L ^ var1), new lR(b<"õ">(-2233338743668787069L, var1), null, false), false)),
            List.of(
               new Bn(a<"i">(1881, 8651286404207228979L ^ var1), null),
               new Bn(a<"i">(28153, 1330029636118696594L ^ var1), null),
               new Bn(a<"i">(21309, 2076574245236010074L ^ var1), null),
               new Bn(a<"i">(10375, 5246624358099818467L ^ var1), null),
               new Bn(a<"i">(21392, 1149711130988539120L ^ var1), null),
               new Bn(a<"i">(8426, 6399522381821222799L ^ var1), null),
               new Bn(a<"i">(16879, 884636255289212558L ^ var1), null),
               new Bn(a<"i">(27072, 2698424826900108963L ^ var1), null)
            )
         ),
         IE.class
      );
   }

   @Override
   public List<_A<?>> d() {
      return List.of();
   }

   public My O(IE var1, int var2) {
      long var3 = a ^ 74867231135870L;

      try {
         switch (var2) {
            case 0:
               return b<"ñ">(var1, -4567024739951801579L, var3);
         }
      } catch (Pl var5) {
         throw b<"ª">(var5, -4567626814225485291L, var3);
      }

      throw b<"ý">(this, var2, -4567440498246325750L, var3);
   }

   public f3 k(IE var1, int var2) {
      long var3 = a ^ 95975808647162L;

      try {
         switch (var2) {
            case 0:
               return b<"ñ">(var1, 7430912124827990829L, var3);
            case 1:
               return b<"ñ">(var1, 7429331332382499632L, var3);
            case 2:
               return b<"ñ">(var1, 7430735968234482240L, var3);
            case 3:
               return b<"ñ">(var1, 7429069355254124751L, var3);
            case 4:
               return b<"ñ">(var1, 7428910236083750047L, var3);
            case 5:
               return b<"ñ">(var1, 7429241619577251829L, var3);
            case 6:
               return b<"ñ">(var1, 7428822388368937162L, var3);
            case 7:
               return b<"ñ">(var1, 7428737747424122741L, var3);
            default:
               throw b<"ý">(this, var2, 7430672918149967163L, var3);
         }
      } catch (Pl var5) {
         throw b<"ª">(var5, 7428851144795280785L, var3);
      }
   }

   public IE G() {
      return new IE();
   }

   static {
      long var9 = a ^ 37490728407317L;
      long var11 = var9 ^ 117670844395543L;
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
      String var4 = "\u0007«\u0000÷õj-5l<\rÃ]!Íè \u0001«ÀbØ6ÒOoÒ\u000fP»;ß\u0010e\u008aÕõ®t/%xhíìm±\u0012ß áËAl\u009dÃ n\u008f\u008a\u00adWÄX»\u0004\u001e\u000e²¤ìÞ1§\r\"y»\u007f 'E Uñdz\u00035\u009d¿üÅV0{4\u0099k,\u009eö¡ÿ\u001eîx\u0081ËæhkNkO\u0010º{\u007f7¶áö«'d¸XåI{G\u0018»¡º+\u0007ýe\u0081\u0018ùÆ\u008a©ý'4\u0001haÎ\u001aTO\u008b\u0018Q£\u000b\u0013\u0086\u0097ìCZrØ\u0004Å\u0096LºÁ\tEîÔÎå\u0013\u0018\u001d²\\\u0097Å¡»lÂ0\u0087,\u0083Ï°Ê×)\u0092¢÷ßÍ\u0091";
      int var6 = "\u0007«\u0000÷õj-5l<\rÃ]!Íè \u0001«ÀbØ6ÒOoÒ\u000fP»;ß\u0010e\u008aÕõ®t/%xhíìm±\u0012ß áËAl\u009dÃ n\u008f\u008a\u00adWÄX»\u0004\u001e\u000e²¤ìÞ1§\r\"y»\u007f 'E Uñdz\u00035\u009d¿üÅV0{4\u0099k,\u009eö¡ÿ\u001eîx\u0081ËæhkNkO\u0010º{\u007f7¶áö«'d¸XåI{G\u0018»¡º+\u0007ýe\u0081\u0018ùÆ\u008a©ý'4\u0001haÎ\u001aTO\u008b\u0018Q£\u000b\u0013\u0086\u0097ìCZrØ\u0004Å\u0096LºÁ\tEîÔÎå\u0013\u0018\u001d²\\\u0097Å¡»lÂ0\u0087,\u0083Ï°Ê×)\u0092¢÷ßÍ\u0091"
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
                     z = new k8(var11);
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

                  var4 = "Å)HÚ\u0091\u0097yºý¯qÛ\u00817î´ L\n]\u008d«\u0098CæLþ$¼9ý\u0096Eê6\u0095\u0090ÕðôÂÚÙC×´\u0018\u0006a";
                  var6 = "Å)HÚ\u0091\u0097yºý¯qÛ\u00817î´ L\n]\u008d«\u0098CæLþ$¼9ý\u0096Eê6\u0095\u0090ÕðôÂÚÙC×´\u0018\u0006a".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24160;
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
         throw new RuntimeException("a/k8", var11);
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
         throw new RuntimeException("a/k8" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 56;
         case 1 -> 7;
         case 2 -> 19;
         case 3 -> 51;
         case 4 -> 46;
         case 5 -> 27;
         case 6 -> 39;
         case 7 -> 12;
         case 8 -> 3;
         case 9 -> 17;
         case 10 -> 20;
         case 11 -> 43;
         case 12 -> 14;
         case 13 -> 10;
         case 14 -> 47;
         case 15 -> 16;
         case 16 -> 53;
         case 17 -> 61;
         case 18 -> 2;
         case 19 -> 57;
         case 20 -> 42;
         case 21 -> 48;
         case 22 -> 0;
         case 23 -> 36;
         case 24 -> 9;
         case 25 -> 1;
         case 26 -> 35;
         case 27 -> 44;
         case 28 -> 4;
         case 29 -> 5;
         case 30 -> 24;
         case 31 -> 34;
         case 32 -> 26;
         case 33 -> 49;
         case 34 -> 55;
         case 35 -> 18;
         case 36 -> 45;
         case 37 -> 37;
         case 38 -> 32;
         case 39 -> 54;
         case 40 -> 62;
         case 41 -> 15;
         case 42 -> 25;
         case 43 -> 31;
         case 44 -> 41;
         case 45 -> 28;
         case 46 -> 11;
         case 47 -> 23;
         case 48 -> 38;
         case 49 -> 60;
         case 50 -> 52;
         case 51 -> 8;
         case 52 -> 58;
         case 53 -> 21;
         case 54 -> 29;
         case 55 -> 22;
         case 56 -> 13;
         case 57 -> 40;
         case 58 -> 63;
         case 59 -> 33;
         case 60 -> 59;
         case 61 -> 6;
         case 62 -> 50;
         default -> 30;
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
      f[0] = "+px@";
      f[1] = "G\u0004Yn";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "H:\u00193";
      f[4] = "/KiC";
      f[5] = "\u001d+\u0016~\nm\u0016$\u00071mo\u0013/\u0018PQu8,\"pQo\u00139%gGd\u0007>\tpJ";
      f[6] = "\u0015:dw";
      f[7] = "\u001e'\u0017]";
      f[8] = "\"? K";
      f[9] = "k\b\fj";
      f[10] = "&\u0015\u007fg";
      f[11] = "!oh\u000eK`*`yA*n!k}\u001b";
      f[12] = "+(HKdq++\u0017A\u000f\u001f\u0017i\u0015\u0019~pj$\u0012B2";
      f[13] = "MR'\u0004i\u0013\u001dU+~6z\u0016\t0AjDH@zGWAP\u000e|\u001ai\u0010\u0015S-~";
      f[14] = "F_\b*| F\\W \u0017iz\u001eUxf!\u0007SR#*";
      f[15] = "xo;,k\u0004\u007fw?)\u0015\u001aF((\u007f,\u001d!/0{)";
      f[16] = "\u0000Qtt\u0006t\u0000R+~m\u0004<\u0010)&\u001cuA].}P";
      f[17] = "a\u0002~\u00074Xa\u0001!\r_(\"~z\bf\u0019l\u00037\u000f=U";
      f[18] = "E0L{ujE3\u0013q\u001e\"yq\u0011)ok\u0004<\u0016r#";
      f[19] = "1\u001fD+~\u0011a\u0018HQ)xk\u0010\u001f>q\u00032\u0000\u001a+@C<@L`;\u001a,EYQ";
      f[20] = "D!9S7\u0000D\"fY\\_x`d\u0001-\u0001\u0005-cZa";
      f[21] = "\u0011L}4\u001f\u0007AKqN~nJ\u0017jq\u001cP\u0014^ w!U\f\u0010&*\u001f\u0004IMwN";
      f[22] = "2J{u\u0015f2I$\u007f~\u0007\u000e\u000b&'\u000fgsF!|C";
      f[23] = ",\u001a\u001d9&v|\u001d\u0011CW\u001ftB\u0015)ct,\u0012\u001d{\u0018";
      f[24] = "\u000f0\u001cSb\u001d\u000f3CY\tL3qA\u0001x\u001cN<FZ4";
      f[25] = "@w'/u]\u0010p+U(4\u0018//?0_@\u007f'mK\u000e\u0019d\u007fhuPP.yUuEDv~(9[^\u007f@";
      f[26] = "ZS>\\\u0016\u0003\nT2&oj\u0002\u000b6LS\u0001Z[>\u001e(P\u0003@f\u001b\u0016\u000eJ\n`&\u0012Q@JeKD\u0018ANY";
      f[27] = "n\rM4r?n\u000e\u0012>\u0019HRM\u00054|4.@\u001b`t";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, k8.class.getClassLoader());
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
            var12 = f(778714804310216L, 0L);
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
            var23 = f(778714804310216L, 0L);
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
            var23 = f(778714804310216L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 241 && var8 != 195 && var8 != 245 && var8 != 'a') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 253) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 170) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 195) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/k8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
