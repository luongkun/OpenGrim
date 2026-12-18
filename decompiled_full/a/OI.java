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

public class OI {
   private static final float E = 0.7F;
   private static final float l = 1.5F;
   private static final float S = 0.2F;
   private static boolean i;
   private static final long a = odd.Es(MethodHandles.lookup().lookupClass());
   private static final String[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[8];
   private static final String[] f = new String[8];

   public static void k(List<Eo> param0, float param1, CNw param2, f_ param3, float param4, boolean param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/OI.a J
      // 03: ldc2_w 81699092097234
      // 06: lxor
      // 07: lstore 6
      // 09: lload 6
      // 0b: dup2
      // 0c: ldc2_w 46240223191556
      // 0f: lxor
      // 10: lstore 8
      // 12: pop2
      // 13: ldc2_w -7723998510218317066
      // 16: lload 6
      // 18: invokedynamic ê (JJ)Z bsm=a/OI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: istore 10
      // 1f: aload 0
      // 20: invokeinterface java/util/List.isEmpty ()Z 1
      // 25: ifeq 34
      // 28: return
      // 29: ldc2_w -7724042496415273496
      // 2c: lload 6
      // 2e: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/OI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: athrow
      // 34: aload 2
      // 35: invokevirtual a/CNw.O ()La/pD;
      // 38: astore 11
      // 3a: aload 11
      // 3c: iload 10
      // 3e: ifne 6a
      // 41: instanceof a/MU
      // 44: ifeq 68
      // 47: goto 55
      // 4a: ldc2_w -7724042496415273496
      // 4d: lload 6
      // 4f: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/OI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 11
      // 57: invokestatic a/C0b.t (La/pD;)I
      // 5a: goto 70
      // 5d: ldc2_w -7724042496415273496
      // 60: lload 6
      // 62: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/OI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 11
      // 6a: invokestatic a/C0b.k (La/pD;)La/od;
      // 6d: invokevirtual a/od.m ()I
      // 70: istore 12
      // 72: invokestatic a/ia.N ()La/ia;
      // 75: invokeinterface a/ia.R ()La/nf; 1
      // 7a: astore 13
      // 7c: new a/EU
      // 7f: dup
      // 80: aload 13
      // 82: invokeinterface a/nf.v ()La/g8; 1
      // 87: aload 13
      // 89: invokeinterface a/nf.E ()La/mz; 1
      // 8e: aload 0
      // 8f: fload 1
      // 90: fload 1
      // 91: ldc 0.2
      // 93: fmul
      // 94: iload 12
      // 96: invokespecial a/EU.<init> (La/g8;La/mz;Ljava/util/List;FFI)V
      // 99: astore 14
      // 9b: new a/kB
      // 9e: dup
      // 9f: getstatic a/DV.q La/DV;
      // a2: iload 5
      // a4: ifeq b8
      // a7: getstatic a/n_.G La/n_;
      // aa: goto bb
      // ad: ldc2_w -7724042496415273496
      // b0: lload 6
      // b2: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/OI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: athrow
      // b8: getstatic a/n_.N La/n_;
      // bb: new a/RB
      // be: dup
      // bf: aload 11
      // c1: aload 3
      // c2: fload 4
      // c4: invokespecial a/RB.<init> (La/pD;La/f_;F)V
      // c7: fload 4
      // c9: aload 3
      // ca: lload 8
      // cc: aload 2
      // cd: invokedynamic accept (FLa/f_;JLa/CNw;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, a/OI.lambda$renderTrail$0 (FLa/f_;JLa/CNw;La/So;)V, (La/So;)V ]
      // d2: aload 14
      // d4: invokespecial a/kB.<init> (La/DV;La/n_;Ljava/lang/Object;Ljava/util/function/Consumer;La/r9;)V
      // d7: invokestatic a/Hm.q (La/C0J;)V
      // da: return
      // try (14 -> 18): 18 a/Pl
      // try (25 -> 30): 31 a/Pl
      // try (28 -> 38): 38 a/Pl
      // try (63 -> 70): 70 a/Pl
   }

   public static void e(boolean var0) {
      i = var0;
   }

   public static boolean q() {
      return i;
   }

   public static boolean U() {
      boolean var0 = q();
      return !var0;
   }

   static {
      long var9 = a ^ 108085171865787L;
      a();
      b<"ê">(true, 3794074020458079844L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "¼^ÁÇ\u000b´¢Æd\u001f\u0083ÿ¾¦a5\u000b\u0010¯|£á«Ø\u008d¢úîyW\u009aÌ \u0012i«ßëÿÎL\u001e0Ñ\u0019{Jà@\bë\u007f¢\u0013o\u0018àì\u000bð\"Ìû1Å";
      int var6 = "¼^ÁÇ\u000b´¢Æd\u001f\u0083ÿ¾¦a5\u000b\u0010¯|£á«Ø\u008d¢úîyW\u009aÌ \u0012i«ßëÿÎL\u001e0Ñ\u0019{Jà@\bë\u007f¢\u0013o\u0018àì\u000bð\"Ìû1Å"
         .length();
      char var3 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new ConcurrentHashMap();
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "Ç^\u0094ê2#<â\u001a\u0086v\u008e\u001biþ\u0087uB\bOÞ\u0012\u0080æi®ñ-\u0081\u0094¹\u009d ¬\"õô?ðÓ\u000f¥\"¬\u0080\u0015ó\u0019J\u001fÞÅ\u0082\u001fXí4Ía3\u00ad\u0083SÜ4";
                  var6 = "Ç^\u0094ê2#<â\u001a\u0086v\u008e\u001biþ\u0087uB\bOÞ\u0012\u0080æi®ñ-\u0081\u0094¹\u009d ¬\"õô?ðÓ\u000f¥\"¬\u0080\u0015ó\u0019J\u001fÞÅ\u0082\u001fXí4Ía3\u00ad\u0083SÜ4"
                     .length();
                  var3 = ' ';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3523;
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
         throw new RuntimeException("a/OI", var11);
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
         throw new RuntimeException("a/OI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 57;
         case 1 -> 23;
         case 2 -> 43;
         case 3 -> 16;
         case 4 -> 11;
         case 5 -> 52;
         case 6 -> 34;
         case 7 -> 28;
         case 8 -> 58;
         case 9 -> 22;
         case 10 -> 14;
         case 11 -> 25;
         case 12 -> 9;
         case 13 -> 45;
         case 14 -> 30;
         case 15 -> 35;
         case 16 -> 26;
         case 17 -> 54;
         case 18 -> 41;
         case 19 -> 6;
         case 20 -> 31;
         case 21 -> 15;
         case 22 -> 49;
         case 23 -> 13;
         case 24 -> 7;
         case 25 -> 62;
         case 26 -> 21;
         case 27 -> 63;
         case 28 -> 36;
         case 29 -> 56;
         case 30 -> 32;
         case 31 -> 47;
         case 32 -> 5;
         case 33 -> 17;
         case 34 -> 48;
         case 35 -> 20;
         case 36 -> 27;
         case 37 -> 4;
         case 38 -> 18;
         case 39 -> 0;
         case 40 -> 37;
         case 41 -> 8;
         case 42 -> 1;
         case 43 -> 19;
         case 44 -> 46;
         case 45 -> 39;
         case 46 -> 40;
         case 47 -> 3;
         case 48 -> 24;
         case 49 -> 33;
         case 50 -> 60;
         case 51 -> 38;
         case 52 -> 42;
         case 53 -> 59;
         case 54 -> 55;
         case 55 -> 2;
         case 56 -> 29;
         case 57 -> 44;
         case 58 -> 12;
         case 59 -> 51;
         case 60 -> 61;
         case 61 -> 50;
         case 62 -> 53;
         default -> 10;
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

   private static void a() {
      e[0] = "h\b\u0010k";
      e[1] = "\u001bXd\u000b";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = void.class;
      f[3] = "java/lang/Void";
      e[4] = "yK-\u0002\u001crrD<M}|yO8\u0017";
      e[5] = "\u0013!\u0011[\u007fAJ0Dec+O9J^u@\u001bq\u0013\u0002\u000e\u0011\u0013,Z\u0018~P\u001f6Re";
      e[6] = "O3\u00061;\u0015\u0016\"S\u000f#\u007f\u0013i\u0004wrFQ)CeJF\u001aaD7s\u0004Z&V\u000f";
      e[7] = "Xo,XV~\u0001~yfz\u0014\u0004ww]\\\u007fP?.\u0001'";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, OI.class.getClassLoader());
            e[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = b(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(295887502631214L, 0L);
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = b(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = a(var23, var10, var15, var13, var14);
         if (var26 != null) {
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(295887502631214L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = b(var27[var18], var10, var15, var13, var14);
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
            var23 = b(295887502631214L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 236 && var8 != 'r' && var8 != 244 && var8 != 165) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'S') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 234) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 236) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'r') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/OI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
