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

public class _j extends _A<HC> {
   public static final _j F;
   public static final long v;
   private static final long a = odd.SJ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[24];
   private static final String[] f = new String[24];

   private _j(long var1) {
      var1 = a ^ var1;
      super(
         new QR(
            a<"b">(2190, 8514385863381588039L ^ var1),
            List.of(
               new FC(a<"b">(12266, 108633528181047074L ^ var1), new lR(b<"È">(6109874101566122215L, var1), a<"b">(11895, 7299555412878048957L ^ var1), false))
            ),
            List.of()
         ),
         HC.class
      );
   }

   @Override
   public List<_A<?>> y() {
      long var1 = a ^ 113592431639147L;
      return List.of(b<"È">(-3013768072721995695L, var1));
   }

   public boolean r(HC var1, int var2) {
      long var3 = a ^ 1102555217054L;
      throw b<"D">(this, var2, b<"È">(-3397937317841183893L, var3), -3396059263065136329L, var3);
   }

   public int J(HC var1, int var2) {
      long var3 = a ^ 21929358187658L;
      throw b<"D">(this, var2, b<"È">(8127771491416579339L, var3), 8127542564034200355L, var3);
   }

   public float l(HC var1, int var2) {
      long var3 = a ^ 22375535808861L;
      throw b<"D">(this, var2, b<"È">(-4819602993016467027L, var3), -4819463690423660812L, var3);
   }

   public CharSequence w(HC var1, int var2) {
      long var3 = a ^ 17731047954946L;
      throw b<"D">(this, var2, b<"È">(3910373981970776760L, var3), 3909924057825019307L, var3);
   }

   public Object v(HC var1, int var2) {
      long var3 = a ^ 72793701417675L;

      try {
         switch (var2) {
            case 0:
               return var1.wS();
         }
      } catch (Pl var5) {
         throw b<"Ó">(var5, -5868789890133328270L, var3);
      }

      throw b<"D">(this, var2, b<"È">(-5869316753710853466L, var3), -5869451300570292894L, var3);
   }

   static {
      long var16 = a ^ 83592632623160L;
      long var18 = var16 ^ 13205622633719L;
      b();
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var16 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[3];
      int var12 = 0;
      String var11 = "z6Átí®\u0012X7\t\u0095Â\u008bë\u009c:(ôkzy\u0090d\u0086\u0005\u0004u*\u007fzn\u0097d\u008eX\u0086\u0099\u0081\u0083ÿk¾º¼¯é·¡Ôî\u0014\u001bg\u0093UÚÚ\u0010HpJ\u0082Q\u0002\u0095\u0006Ûø&\u0012\u0099á)\t";
      int var13 = "z6Átí®\u0012X7\t\u0095Â\u008bë\u009c:(ôkzy\u0090d\u0086\u0005\u0004u*\u007fzn\u0097d\u008eX\u0086\u0099\u0081\u0083ÿk¾º¼¯é·¡Ôî\u0014\u001bg\u0093UÚÚ\u0010HpJ\u0082Q\u0002\u0095\u0006Ûø&\u0012\u0099á)\t"
         .length();
      char var10 = 16;
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var24 = a(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var24;
         if ((var9 += var10) >= var13) {
            b = var14;
            c = new ConcurrentHashMap();
            Cipher var2;
            var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var3 = 1; var3 < 8; var3++) {
               var10003[var3] = (byte)(var16 << var3 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var4 = 8264839858276232621L;
            byte[] var6 = var2.doFinal(
               new byte[]{
                  (byte)(var4 >>> 56),
                  (byte)(var4 >>> 48),
                  (byte)(var4 >>> 40),
                  (byte)(var4 >>> 32),
                  (byte)(var4 >>> 24),
                  (byte)(var4 >>> 16),
                  (byte)(var4 >>> 8),
                  (byte)var4
               }
            );
            long var27 = (var6[0] & 255L) << 56
               | (var6[1] & 255L) << 48
               | (var6[2] & 255L) << 40
               | (var6[3] & 255L) << 32
               | (var6[4] & 255L) << 24
               | (var6[5] & 255L) << 16
               | (var6[6] & 255L) << 8
               | var6[7] & 255L;
            var10001 = -1;
            long var0 = var27;
            v = var0;
            F = new _j(var18);
            return;
         }

         var10 = var11.charAt(var9);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17415;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
      if (var10000 != null) {
         return (String)var10000;
      }

      Object[] var4;
      try {
         Long var3 = Thread.currentThread().threadId();
         var4 = (Object[])d.get(var3);
         if (var4 == null) {
            var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var3, var4);
         }
      } catch (Exception var11) {
         throw new RuntimeException("a/_j", var11);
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
      var10000 = c.putIfAbsent(var10, var13);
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
         throw new RuntimeException("a/_j" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 8;
         case 1 -> 5;
         case 2 -> 2;
         case 3 -> 35;
         case 4 -> 27;
         case 5 -> 15;
         case 6 -> 55;
         case 7 -> 36;
         case 8 -> 9;
         case 9 -> 3;
         case 10 -> 14;
         case 11 -> 52;
         case 12 -> 48;
         case 13 -> 40;
         case 14 -> 54;
         case 15 -> 4;
         case 16 -> 37;
         case 17 -> 13;
         case 18 -> 18;
         case 19 -> 60;
         case 20 -> 43;
         case 21 -> 49;
         case 22 -> 20;
         case 23 -> 6;
         case 24 -> 59;
         case 25 -> 11;
         case 26 -> 44;
         case 27 -> 39;
         case 28 -> 19;
         case 29 -> 25;
         case 30 -> 23;
         case 31 -> 46;
         case 32 -> 0;
         case 33 -> 58;
         case 34 -> 51;
         case 35 -> 21;
         case 36 -> 34;
         case 37 -> 12;
         case 38 -> 24;
         case 39 -> 38;
         case 40 -> 57;
         case 41 -> 7;
         case 42 -> 30;
         case 43 -> 56;
         case 44 -> 45;
         case 45 -> 29;
         case 46 -> 10;
         case 47 -> 26;
         case 48 -> 41;
         case 49 -> 28;
         case 50 -> 33;
         case 51 -> 63;
         case 52 -> 32;
         case 53 -> 61;
         case 54 -> 50;
         case 55 -> 22;
         case 56 -> 42;
         case 57 -> 47;
         case 58 -> 17;
         case 59 -> 31;
         case 60 -> 53;
         case 61 -> 16;
         case 62 -> 1;
         default -> 62;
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

      f[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      e[0] = "Ig\"\u0002";
      e[1] = "\u0017mS1";
      e[2] = int.class;
      f[2] = "java/lang/Integer";
      e[3] = float.class;
      f[3] = "java/lang/Float";
      e[4] = "k?n\u0006\rt`0\u007fI`p`,K\u0002Rmd0{\u0002";
      e[5] = boolean.class;
      f[5] = "java/lang/Boolean";
      e[6] = "9wgl";
      e[7] = "+\u0015Gi*} \u001aV&Vd/\u0000XeaT9\u0017Txpx.\u001a";
      e[8] = "\u007f\u0006'\u001c\rEt\t6SlK\u007f\u00022\t";
      e[9] = ">sg:";
      e[10] = "|\u001c\u001c\f";
      e[11] = "IW\u0011S13\u0010\u001cT\fS<w\u0019\u001aL74\u0012@Q\th";
      e[12] = "L\u0016\u007f\f\u0012\u0015\u001b\nyZm.pWmZT\f\u0016\u0000q\\\u0002";
      e[13] = "<.y\u0018}Mk2\u007fN\u0002R\u0000okN;Tf8wHm";
      e[14] = "&?Fpq\u0000yn\u001b\u0016{ghk\u0014(e\u0006);\u0014\u00168\nze\u000bwm\fiuy-sXzhDwe\u000bw\u0005";
      e[15] = "\u000bD\\\u0012\u0000<T\u0015\u0001t\u0019[\n\u0019\\\b\n*\u000eB\\EpeSA\u001f\u000e\u0001a\bARt";
      e[16] = "+}|`Jft,!\u0006E\u0001e).8^`$y.\u0006\u0003lw'1gVjd7C<@~*'$kBy\u007fG";
      e[17] = "\u00003Y5\u0011\u0006_b\u0004S\u001faNg\u000bm\u0005\u0000\u000f7\u000bSX\f\\i\u00142\r\nOyfn\u0011\u001fEkV)\b\u001b\u0007\t";
      e[18] = ")O|\u0019p3v\u001e!\u007fBTg\u001b.Ad5&K.\u007f99u\u00151\u001el?f\u0005CFm7v\u0007\"\u0013k$fu";
      e[19] = "#*ic=]t6o5Bx\u001fk{5{Dy<g3-";
      e[20] = "}\u0015+3B\u007f*\t-e=vAT9e\u0004f'\u0003%cR";
      e[21] = "\u0007g0b6\u0007X6m\u0004\"`I3b:\"\u0001\bcb\u0004\u007f\r[=}e*\u000bH-\u000f>([S9u~:\u0010[]";
      e[22] = "H?Z.7;\u0017n\u0007H$\\Nh\u0006(5=\u001bn\u00158G`\nj\\7!7\u0016l\nHza\u001b>\u000fr8`H:e";
      e[23] = "-`v29\u0010z|pdF<\u0011!dd\u007f\twvxb)";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, _j.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  e[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(603385636066092L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(603385636066092L, 0L);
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
                  e[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(603385636066092L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'g' && var8 != 'k' && var8 != 200 && var8 != 216) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'D') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 211) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 200) {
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
         throw new RuntimeException("a/_j" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
