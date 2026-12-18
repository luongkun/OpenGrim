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

public class _K extends _A<CPw> {
   public static final _K k;
   public static final long O;
   public static final long i;
   public static final long H;
   public static final long q;
   private static final long a = odd.ZH(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[22];
   private static final String[] f = new String[22];

   private _K(short var1, int var2, char var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      super(
         new QR(
            a<"j">(18253, 8857718799879380536L ^ var4),
            List.of(
               new FC(a<"j">(16037, 4305026127552931793L ^ var4), new lR(b<"Í">(-7749484724044986338L, var4), null, false)),
               new FC(a<"j">(20148, 4365482598388963267L ^ var4), new lR(b<"Í">(-7749484724044986338L, var4), null, false)),
               new FC("x", new lR(b<"Í">(-7749484724044986338L, var4), null, false)),
               new FC("y", new lR(b<"Í">(-7749484724044986338L, var4), null, false))
            ),
            List.of()
         ),
         CPw.class
      );
   }

   @Override
   public List<_A<?>> y() {
      return List.of();
   }

   public boolean x(CPw var1, int var2) {
      long var3 = a ^ 99504985191911L;
      throw b<"z">(this, var2, b<"Í">(-2044637843322855852L, var3), -2046565704213877214L, var3);
   }

   public int M(CPw var1, int var2) {
      long var3 = a ^ 16325686521850L;
      throw b<"z">(this, var2, b<"Í">(-5079200488267643740L, var3), -5078802593684065217L, var3);
   }

   public float V(CPw var1, int var2) {
      long var3 = a ^ 127084553589181L;

      try {
         switch (var2) {
            case 0:
               return var1.WG();
            case 1:
               return var1.W4();
            case 2:
               return var1.W7();
            case 3:
               return var1.Wf();
            default:
               throw b<"z">(this, var2, b<"Í">(559622524751322030L, var3), 559302594920598136L, var3);
         }
      } catch (Pl var5) {
         throw b<"Ì">(var5, 559775927297893751L, var3);
      }
   }

   public CharSequence R(CPw var1, int var2) {
      long var3 = a ^ 109485222877963L;
      throw b<"z">(this, var2, b<"Í">(969294789460107068L, var3), 969710678825713870L, var3);
   }

   public Object O(CPw var1, int var2) {
      long var3 = a ^ 54977437211175L;
      throw b<"z">(this, var2, b<"Í">(-3721674525739285716L, var3), -3721860971421793822L, var3);
   }

   static {
      long var20 = a ^ 101261286500819L;
      long var10001 = var20 ^ 4335007464868L;
      int var22 = (int)((var20 ^ 4335007464868L) >>> 48);
      int var23 = (int)((var20 ^ 4335007464868L) << 16 >>> 32);
      int var24 = (int)(var10001 << 48 >>> 48);
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[3];
      int var16 = 0;
      String var15 = "ßXvC\u009e)g\u0085¡§nèÊT\u0001\u009a\u0010å\u0097O/>ÝúR~MYß§Ý>¬\u0010å\u00adäÏ\u0006×\nZs\u0007-^ÃÎeP";
      int var17 = "ßXvC\u009e)g\u0085¡§nèÊT\u0001\u009a\u0010å\u0097O/>ÝúR~MYß§Ý>¬\u0010å\u00adäÏ\u0006×\nZs\u0007-^ÃÎeP".length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var34 = a(var19).intern();
         byte var29 = -1;
         var18[var16++] = var34;
         if ((var13 += var14) >= var17) {
            b = var18;
            c = new ConcurrentHashMap();
            Cipher var1;
            var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var2 = 1; var2 < 8; var2++) {
               var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var0 = new long[4];
            int var4 = 0;
            String var5 = "\u008dþ!Sø\u007fF¦aH\u0091ý=\u007f\u0087O";
            int var6 = "\u008dþ!Sø\u007fF¦aH\u0091ý=\u007f\u0087O".length();
            byte var3 = 0;

            label32:
            while (true) {
               byte var31 = var3;
               var3 += 8;
               byte[] var7 = var5.substring(var31, var3).getBytes("ISO-8859-1");
               long[] var28 = var0;
               int var32 = var4++;
               long var37 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var40 = -1;

               while (true) {
                  long var8 = var37;
                  byte[] var10 = var1.doFinal(
                     new byte[]{
                        (byte)(var8 >>> 56),
                        (byte)(var8 >>> 48),
                        (byte)(var8 >>> 40),
                        (byte)(var8 >>> 32),
                        (byte)(var8 >>> 24),
                        (byte)(var8 >>> 16),
                        (byte)(var8 >>> 8),
                        (byte)var8
                     }
                  );
                  long var42 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var40) {
                     case 0:
                        var28[var32] = var42;
                        if (var3 >= var6) {
                           i = var0[0];
                           O = var0[2];
                           q = var0[1];
                           H = var0[3];
                           k = new _K((short)var22, var23, (char)var24);
                           return;
                        }
                        break;
                     default:
                        var28[var32] = var42;
                        if (var3 < var6) {
                           continue label32;
                        }

                        var5 = "Ò\u001e\rïsW¿\u000eµ\u0010\u0082ÿøßj\u001a";
                        var6 = "Ò\u001e\rïsW¿\u000eµ\u0010\u0082ÿøßj\u001a".length();
                        var3 = 0;
                  }

                  byte var33 = var3;
                  var3 += 8;
                  var7 = var5.substring(var33, var3).getBytes("ISO-8859-1");
                  var28 = var0;
                  var32 = var4++;
                  var37 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var40 = 0;
               }
            }
         }

         var14 = var15.charAt(var13);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19714;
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
         throw new RuntimeException("a/_K", var11);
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
         throw new RuntimeException("a/_K" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 46;
         case 1 -> 11;
         case 2 -> 21;
         case 3 -> 43;
         case 4 -> 55;
         case 5 -> 15;
         case 6 -> 24;
         case 7 -> 52;
         case 8 -> 39;
         case 9 -> 3;
         case 10 -> 8;
         case 11 -> 6;
         case 12 -> 9;
         case 13 -> 62;
         case 14 -> 14;
         case 15 -> 5;
         case 16 -> 28;
         case 17 -> 50;
         case 18 -> 35;
         case 19 -> 61;
         case 20 -> 1;
         case 21 -> 45;
         case 22 -> 2;
         case 23 -> 18;
         case 24 -> 16;
         case 25 -> 49;
         case 26 -> 63;
         case 27 -> 33;
         case 28 -> 10;
         case 29 -> 54;
         case 30 -> 31;
         case 31 -> 40;
         case 32 -> 53;
         case 33 -> 41;
         case 34 -> 12;
         case 35 -> 30;
         case 36 -> 22;
         case 37 -> 36;
         case 38 -> 42;
         case 39 -> 38;
         case 40 -> 47;
         case 41 -> 0;
         case 42 -> 51;
         case 43 -> 19;
         case 44 -> 44;
         case 45 -> 32;
         case 46 -> 56;
         case 47 -> 60;
         case 48 -> 26;
         case 49 -> 27;
         case 50 -> 13;
         case 51 -> 7;
         case 52 -> 23;
         case 53 -> 17;
         case 54 -> 4;
         case 55 -> 58;
         case 56 -> 37;
         case 57 -> 29;
         case 58 -> 20;
         case 59 -> 34;
         case 60 -> 57;
         case 61 -> 48;
         case 62 -> 25;
         default -> 59;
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
      e[0] = " W.Y";
      e[1] = "G\"\u0006\u0017o";
      e[2] = int.class;
      f[2] = "java/lang/Integer";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = "\u0000\u0018R{";
      e[5] = "Tq]tW^_~L;+GPdBx\u001cwFsNe\r[Q~";
      e[6] = float.class;
      f[6] = "java/lang/Float";
      e[7] = "e>A\u0014`Qn1P[\u0001_e:T\u0001";
      e[8] = "w\u0004UG";
      e[9] = "\f0Y\t\u0006<\u0007?HFk8\u0007#|\rY%\u0003?L\r";
      e[10] = "\u00077!\u0007jLZ\"'\u0013\u000ez=r:\u001esCV//\u0018g";
      e[11] = "Q,\u0007\u0014\u000bV\f9\u0001\u0000oDki\u001c\r\u0012Y\u00004\t\u000b\u0006";
      e[12] = "\u0006\u0019(\bmQ[\f.\u001c\tU<\\3\u0011t^W\u0001&\u0017`";
      e[13] = "H7|xQ\u0004\u0015\"zl5,rrgaH\u000b\u0019/rg\\";
      e[14] = "6>?\u0003h115|:}\u000fd}!\u0002tdf{%\u0000\u00141`!\u007fZ\u007f3f%}:";
      e[15] = "f3\u0000&aVa8C\u001fGhw6\nolPc'\b\u001f$\u0017p Dq%\u0007s,x!x\u0013z5C.f\u000fzJ";
      e[16] = ")n\f~)7.eOG6\t|h\u000e-ig}x\r!U3:s\t#>n/u\u001dGnp8o\n~$c:+t";
      e[17] = "Twhh;~S|+Q7@Erb!6xQc`Q~?Bd,?\u007f/Ah\u0010kz8]3q(8yC\u000e";
      e[18] = "_S?@~\u0006\u0002F9T\u001a'e\u0016$Yg\t\u000eK1_s";
      e[19] = "Z7G\u0011\fK]<\u0004(.uK2MX\u0001M_#O(I\nL$\u0003FH\u001aO(?\u0014\u0013O\b4\u0007H\u001f\n_N";
      e[20] = "N&h!xQI-+\u0018Co_#bhuWK2`\u0018=\u0010X5,v<\u0000[9\u0010%=\u0005I!-a5\u0004A_";
      e[21] = "\"\u001fq\u0017o4%\u00142.V\n3\u001a{^b2'\u000by.*u4\f5@+e7\u0000\t\u0017lp$Zg\u0016|s(f";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, _K.class.getClassLoader());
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
            var12 = f(511510904517332L, 0L);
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
            var23 = f(511510904517332L, 0L);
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
            var23 = f(511510904517332L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 210 && var8 != 'Z' && var8 != 205 && var8 != 'p') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 204) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 210) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 205) {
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
         throw new RuntimeException("a/_K" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
