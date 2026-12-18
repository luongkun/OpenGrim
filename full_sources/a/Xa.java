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

public class Xa extends PC<MM> {
   public static final Xa q;
   private static final long a = odd.VJ(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[20];
   private static final String[] g = new String[20];

   private Xa(long var1) {
      var1 = a ^ var1;
      super(
         new ma(
            a<"v">(715, 1318753330921734564L ^ var1),
            List.of(
               new CNr(a<"v">(2920, 4853315520656148485L ^ var1), new lR(b<"k">(1201724044332659161L, var1), null, false), true),
               new CNr(a<"v">(4182, 4109917573210772287L ^ var1), new lR(b<"k">(1201724044332659161L, var1), null, false), true)
            ),
            List.of(new Fn(a<"v">(8795, 4338896268351971635L ^ var1), List.of()), new Fn(a<"v">(29919, 4556256090995718069L ^ var1), List.of())),
            List.of(new eg(a<"v">(12213, 2386097342370917593L ^ var1), a<"v">(13879, 5740860330510333276L ^ var1)))
         ),
         MM.class
      );
   }

   @Override
   public List<_A<?>> s() {
      return List.of();
   }

   public HQ u(MM var1, int var2) {
      long var3 = a ^ 117959537638063L;

      try {
         switch (var2) {
            case 0:
               return var1.E;
            case 1:
               return var1.y;
            default:
               throw b<"Ô">(this, var2, 2875011432805522023L, var3);
         }
      } catch (Pl var5) {
         throw b<"Q">(var5, 2873735750747259962L, var3);
      }
   }

   public void q(MM param1, int param2, DA param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Xa.a J
      // 03: ldc2_w 108203916116185
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 124123511450737
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w 6744115960207564567
      // 16: lload 4
      // 18: invokedynamic Q (JJ)I bsm=a/Xa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: istore 8
      // 1f: iload 2
      // 20: lookupswitch 93 2 0 28 1 55
      // 3c: aload 1
      // 3d: bipush 0
      // 3e: anewarray 136
      // 41: invokevirtual a/MM.D ([Ljava/lang/Object;)V
      // 44: iload 8
      // 46: ifeq 95
      // 49: goto 57
      // 4c: ldc2_w 6744006650502118988
      // 4f: lload 4
      // 51: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 1
      // 58: lload 6
      // 5a: bipush 1
      // 5b: anewarray 136
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: invokevirtual a/MM.R ([Ljava/lang/Object;)V
      // 6a: iload 8
      // 6c: ifeq 95
      // 6f: goto 7d
      // 72: ldc2_w 6744006650502118988
      // 75: lload 4
      // 77: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: aload 0
      // 7e: iload 2
      // 7f: ldc2_w 6743821925269083040
      // 82: lload 4
      // 84: invokedynamic Ô (Ljava/lang/Object;IJJ)Ljava/lang/IndexOutOfBoundsException; bsm=a/Xa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: athrow
      // 8a: ldc2_w 6744006650502118988
      // 8d: lload 4
      // 8f: invokedynamic Q (Ljava/lang/Object;JJ)La/Pl; bsm=a/Xa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: return
      // try (14 -> 22): 23 a/Pl
      // try (16 -> 41): 42 a/Pl
      // try (27 -> 52): 52 a/Pl
   }

   public Object G(MM var1, int var2) {
      long var3 = a ^ 91387648072379L;

      try {
         switch (var2) {
            case 0:
               return var1.z;
         }
      } catch (Pl var5) {
         throw b<"Q">(var5, 5185251918913201198L, var3);
      }

      throw b<"Ô">(this, var2, 5184316527128380839L, var3);
   }

   static {
      long var9 = a ^ 112600585327751L;
      long var11 = var9 ^ 40071306069033L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[7];
      int var5 = 0;
      String var4 = "»{ð\u009a\u0086A!õã\u0004\u0088ê©i(Ñ\u0010j(\r\r½Êª\u0003\u00ad4\u00adý\u0082\u0007\u009fý\u0018u\u0092¶ ¼hr¼X\n'Ñ_\u00945\nå\u007fãÞ^¢{=\u0010¬à5ú\nRV\u0094Ä´\u0002RCzÈ»\u0010(²øâ¥\u0001¯\u0098¸\u0085P.cÒÿ\u0091";
      int var6 = "»{ð\u009a\u0086A!õã\u0004\u0088ê©i(Ñ\u0010j(\r\r½Êª\u0003\u00ad4\u00adý\u0082\u0007\u009fý\u0018u\u0092¶ ¼hr¼X\n'Ñ_\u00945\nå\u007fãÞ^¢{=\u0010¬à5ú\nRV\u0094Ä´\u0002RCzÈ»\u0010(²øâ¥\u0001¯\u0098¸\u0085P.cÒÿ\u0091"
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
                     c = new ConcurrentHashMap();
                     q = new Xa(var11);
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

                  var4 = "r!ßtµI\u008eÑTØñæZ=tw0í\u0005¯Æ|W§t\bò¹çXÆB®W¡\u000e\u000b\u0013Bÿf2Áýµ8ÚÍ·\u0085ìÄK)nWJñ~wSºh\u0010°";
                  var6 = "r!ßtµI\u008eÑTØñæZ=tw0í\u0005¯Æ|W§t\bò¹çXÆB®W¡\u000e\u000b\u0013Bÿf2Áýµ8ÚÍ·\u0085ìÄK)nWJñ~wSºh\u0010°".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5063;
      UUID var10 = new UUID(var5, var1);
      Object var10000 = c.get(var10);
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
         throw new RuntimeException("a/Xa", var11);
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
         throw new RuntimeException("a/Xa" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 1 -> 58;
         case 2 -> 16;
         case 3 -> 43;
         case 4 -> 2;
         case 5 -> 54;
         case 6 -> 29;
         case 7 -> 19;
         case 8 -> 35;
         case 9 -> 37;
         case 10 -> 17;
         case 11 -> 30;
         case 12 -> 11;
         case 13 -> 33;
         case 14 -> 39;
         case 15 -> 18;
         case 16 -> 40;
         case 17 -> 49;
         case 18 -> 28;
         case 19 -> 47;
         case 20 -> 51;
         case 21 -> 1;
         case 22 -> 42;
         case 23 -> 8;
         case 24 -> 24;
         case 25 -> 26;
         case 26 -> 9;
         case 27 -> 59;
         case 28 -> 53;
         case 29 -> 45;
         case 30 -> 50;
         case 31 -> 34;
         case 32 -> 20;
         case 33 -> 46;
         case 34 -> 61;
         case 35 -> 4;
         case 36 -> 21;
         case 37 -> 56;
         case 38 -> 41;
         case 39 -> 13;
         case 40 -> 63;
         case 41 -> 12;
         case 42 -> 60;
         case 43 -> 22;
         case 44 -> 7;
         case 45 -> 55;
         case 46 -> 6;
         case 47 -> 44;
         case 48 -> 32;
         case 49 -> 38;
         case 50 -> 3;
         case 51 -> 23;
         case 52 -> 27;
         case 53 -> 5;
         case 54 -> 14;
         case 55 -> 62;
         case 56 -> 15;
         case 57 -> 48;
         case 58 -> 36;
         case 59 -> 25;
         case 60 -> 31;
         case 61 -> 0;
         case 62 -> 10;
         default -> 57;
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

   private static void b() {
      f[0] = "\tWdH";
      f[1] = "'\u0000'\u0004";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "Pi9\u0019cR[f(V\u0004P^m778Jun\r\u00178P^{\n\u0000.[J|&\u0017#";
      f[4] = "FXKT";
      f[5] = "\rthC";
      f[6] = "\u0001@|gAW\nOm( Y\u0001Dir";
      f[7] = "\\\u001a9A";
      f[8] = "BMbO";
      f[9] = "\b\u0004Hc";
      f[10] = void.class;
      g[10] = "java/lang/Void";
      f[11] = "\u000f3\n\u001bcg\u0015*]|C\u0015Q<^Lhk\u000f)^\u0019\r/\u0007s\u0014\u001et,P \u0002|";
      f[12] = "g;\b>i>63I`\u0017\u0001\\k\u0013r+\">:\u001b3u";
      f[13] = ";V\b\b6}!O_o\u0017\u000fgL\u001dT7c5\u0019ZSX6-\u0010T\n&h8\u0010\u0001od0>\u0016\u0007\u0016:d5\u0011d";
      f[14] = "S\t8\u0001iZI\u0010ofn(F\u0010h\f}V_GdfuO\b\u001d.\u0018l\u0018\u0004w";
      f[15] = "Kh_)\u0003\u001fMcI(s\u0015w!BtC\u0014\t\u007fWt\u0016q";
      f[16] = "+\u0018\u000e\u001d6 1\u0001Yz2Ru\u0017ZJ=,+\u0002Z\u001fXh#X\u0010\u0018!kt\u000b\u0006z";
      f[17] = "\u00032?%5Z\u0019+hB\u0003(]=kr>V\u0003(k'[\u0012\u000br! \"\u0011\\!7B";
      f[18] = "_A\u001cK2aEXK,!\u0013\u0003[\t\u00173\u007fQ\u000eN\u0010\\*I\u0007@I\"t\\\u0007\u0015,b,\\\u000e@F2tY\u000fp";
      f[19] = "\u001c\u007f\u0004\u0002i7\u0006fSe~E@e\u0011^h)\u00120VY\u0007|\n9X\u0000y\"\u001f9\re9)\u0014q\u0012\b|*\u0007\u007fhZc#\u0010mVZf.\u0006\u0001";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Xa.class.getClassLoader());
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
            var12 = f(427490829733609L, 0L);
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
            var23 = f(427490829733609L, 0L);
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
            var23 = f(427490829733609L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'B' && var8 != 237 && var8 != 'k' && var8 != 'N') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 212) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'B') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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
         throw new RuntimeException("a/Xa" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
