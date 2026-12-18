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

public class PS extends PC<l> {
   public static final PS c;
   private static final long a = odd.xn(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap e;
   private static final Map f = new HashMap(13);
   private static final Object[] g = new Object[25];
   private static final String[] h = new String[25];

   private PS(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"p">(10663, 9081340327910553801L ^ var1),
            List.of(
               new CNr(a<"p">(9565, 8289081693250696247L ^ var1), new lR(b<"g">(-3984019034574440043L, var1), null, false), true),
               new CNr(a<"p">(27700, 5875215016574811484L ^ var1), new lR(b<"g">(-3984019034574440043L, var1), null, false), true),
               new CNr(a<"p">(3308, 1359657291274755463L ^ var1), new lR(b<"g">(-3985007280100482527L, var1), null, false), true),
               new CNr(a<"p">(29144, 2865896118457884849L ^ var1), new lR(b<"g">(-3984019034574440043L, var1), null, false), true)
            ),
            List.of(),
            List.of()
         ),
         l.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of();
   }

   public HQ D(l var1, int var2) {
      long var3 = a ^ 50872395744117L;

      try {
         switch (var2) {
            case 0:
               return b<"ù">(var1, 1207952726193582322L, var3);
            case 1:
               return b<"ù">(var1, 1208249249344566045L, var3);
            case 2:
               return b<"ù">(var1, 1207335402881461776L, var3);
            case 3:
               return b<"ù">(var1, 1207528633326213832L, var3);
            default:
               throw b<"Û">(this, var2, 1207846020246431013L, var3);
         }
      } catch (Pl var5) {
         throw b<"S">(var5, 1207601108530505752L, var3);
      }
   }

   public void k(l var1, int var2, DA var3) {
      long var4 = a ^ 52535387306507L;
      switch (var2) {
         default:
            throw b<"Û">(this, var2, -1604038124444515962L, var4);
      }
   }

   public Object h(l var1, int var2) {
      long var3 = a ^ 85624013412028L;
      throw b<"Û">(this, var2, -8859320263276116540L, var3);
   }

   static {
      long var9 = a ^ 139937850689984L;
      long var11 = var9 ^ 17325032358257L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[5];
      int var5 = 0;
      String var4 = "f\u0017\u009c\r-\u001f\u009aD^ÀÝ\u0095¿\u009bza\u0010ÀòNÖ½Î÷k\u008fSïÓ°ëd¥ \u00005º\u0094\u008et³ç-~Pí3ö/r$R*\u0013sp2\u00195-¿\u009dù¨Ñ\u0019";
      int var6 = "f\u0017\u009c\r-\u001f\u009aD^ÀÝ\u0095¿\u009bza\u0010ÀòNÖ½Î÷k\u008fSïÓ°ëd¥ \u00005º\u0094\u008et³ç-~Pí3ö/r$R*\u0013sp2\u00195-¿\u009dù¨Ñ\u0019"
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
                     b = var7;
                     e = new ConcurrentHashMap();
                     c = new PS(var11);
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

                  var4 = "\u001fÕû¬÷°\u0083-øÁr<\u0089oÔ\u0088â\u0099²Ò\u0095¬@' +\t \u008as\u009dè[Q½`\u0017&Àè\u009dÖ\u0088våÚ\u0098)U@©ªL ³ïÍ";
                  var6 = "\u001fÕû¬÷°\u0083-øÁr<\u0089oÔ\u0088â\u0099²Ò\u0095¬@' +\t \u008as\u009dè[Q½`\u0017&Àè\u009dÖ\u0088våÚ\u0098)U@©ªL ³ïÍ".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23003;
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
         throw new RuntimeException("a/PS", var11);
      }

      byte[] var6 = new byte[8];
      var6[0] = (byte)(var1 >>> 56);

      for (int var7 = 1; var7 < 8; var7++) {
         var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
      }

      DESKeySpec var12 = new DESKeySpec(var6);
      SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var12);
      ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
      byte[] var9 = b[var5].getBytes("ISO-8859-1");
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
         throw new RuntimeException("a/PS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      }

      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 56;
         case 1 -> 8;
         case 2 -> 29;
         case 3 -> 15;
         case 4 -> 26;
         case 5 -> 10;
         case 6 -> 63;
         case 7 -> 16;
         case 8 -> 49;
         case 9 -> 61;
         case 10 -> 36;
         case 11 -> 5;
         case 12 -> 4;
         case 13 -> 37;
         case 14 -> 22;
         case 15 -> 42;
         case 16 -> 60;
         case 17 -> 43;
         case 18 -> 30;
         case 19 -> 17;
         case 20 -> 40;
         case 21 -> 13;
         case 22 -> 0;
         case 23 -> 32;
         case 24 -> 45;
         case 25 -> 12;
         case 26 -> 20;
         case 27 -> 41;
         case 28 -> 31;
         case 29 -> 44;
         case 30 -> 27;
         case 31 -> 51;
         case 32 -> 18;
         case 33 -> 24;
         case 34 -> 57;
         case 35 -> 62;
         case 36 -> 1;
         case 37 -> 7;
         case 38 -> 53;
         case 39 -> 28;
         case 40 -> 50;
         case 41 -> 34;
         case 42 -> 9;
         case 43 -> 35;
         case 44 -> 48;
         case 45 -> 21;
         case 46 -> 2;
         case 47 -> 6;
         case 48 -> 39;
         case 49 -> 47;
         case 50 -> 46;
         case 51 -> 59;
         case 52 -> 25;
         case 53 -> 58;
         case 54 -> 33;
         case 55 -> 19;
         case 56 -> 38;
         case 57 -> 14;
         case 58 -> 54;
         case 59 -> 52;
         case 60 -> 55;
         case 61 -> 3;
         case 62 -> 11;
         default -> 23;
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

      h[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      g[0] = "w[>Z";
      g[1] = "\u0010H@\u001e";
      g[2] = int.class;
      h[2] = "java/lang/Integer";
      g[3] = "\r\u001c&\rZ\u0006\u0006\u00137B=\u0004\u0003\u0018(#\u0001\u001e(\u001b\u0012\u0003\u0001\u0004\u0003\u000e\u0015\u0014\u0017\u000f\u0017\t9\u0003\u001a";
      g[4] = "\u001dXf";
      g[5] = "\u0000_\u001e\u007f";
      g[6] = void.class;
      h[6] = "java/lang/Void";
      g[7] = "j\u001dXg";
      g[8] = "J\u0016M\u0018";
      g[9] = "\u001b\u000b\u0013)";
      g[10] = "\rQ?G";
      g[11] = "k\u00051}\u0000(`\n 2a&k\u0001$h";
      g[12] = "8\nRbyg4\u0004]YCY8\nRbyg4\u0004]";
      g[13] = "u!t|\u001cUkwj\u0000 1>>|o\u001aTh7jqx\u000b<~.m\u001a\rw&l\u0000";
      g[14] = "[\n=%-\u0019E\\#Y*}\u0013\u0012=b$MCU&8IDQ\u00016;,\u0012X\u0017(Yr\u001b\u0013\u0001?#(\u000f\u0014\u001dYe+CE\u000e9)u\u0007[m";
      g[15] = "+lJ[D\f{+Q\u0001)Q\u0011-\u0014\u001d\u0013\u0000awD\u0010X";
      g[16] = "(Yf]Jy6\u000fx!`\u001dcFnNLx5OxP.'a\u0006<LL!*^~!";
      g[17] = "%5c1/V;c}M!2n*k\")W8#}<K\blj9 )\u000e'2{M";
      g[18] = "\\/\u0000OBYP!\u000ftJg\\/\u0000OBYP!\u000f";
      g[19] = "\u001cb\\XlFL%G\u0002\u00011&#\u0002\u001e;JVyR\u0013p";
      g[20] = "\u0011b|l\u00017\u000f4b\u0010\fS]b)z\\?\u0012jy|em\u00044r)\t\"\fdt\u0010";
      g[21] = "9}7\b\u0010Hi:,R}#\u0003<iNGDsf9C\f";
      g[22] = "cw\u0013\u0007rT}!\r{Z0+o\u0013@{\u0000{(\b\u001a\u0016\ti|\u0018\u0019s_`j\u0006{+\u000fvs\u0012\u000b/R.hw";
      g[23] = "X\u0005=.\u0007YFS#R\u0003=\u0010\u001d=i\u000e\r@Z&3c\u0004R\u000e60\u0006R[\u0018(R\\B\u0017\t8m\u0018G\u001a\u0006Y";
      g[24] = "S e.)\u001e\u0003g~tDoi`lo>D\u0000b8z(";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4], false, PS.class.getClassLoader());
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

      String var6 = h[var4];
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
            var12 = f(801614257416165L, 0L);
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

      String var6 = h[var4];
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
            var23 = f(801614257416165L, 0L);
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
            var23 = f(801614257416165L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 249 && var8 != 'q' && var8 != 'g' && var8 != 'J') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)g[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'g') {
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
         throw new RuntimeException("a/PS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
