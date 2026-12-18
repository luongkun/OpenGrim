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
import org.jspecify.annotations.Nullable;

public class Uy extends xC implements F5 {
   private final AB o;
   private final AG h;
   private final bN v;
   private static final long a = odd.xC(MethodHandles.lookup().lookupClass());
   private static final long[] b;
   private static final ConcurrentMap c;
   private static final Map d = new HashMap(13);
   private static final Object[] f = new Object[7];
   private static final String[] g = new String[7];

   public Uy() {
      long var1 = a ^ 58101793740752L;
      super(eu.B(a<"k">(32577, 5121725017334499946L ^ var1), false, zO.Z));
      this.o = new AB(this).G(true).p(true);
      this.h = new AG(
            this,
            N9.N(
               new int[]{
                  a<"k">(11204, 8454744141018046204L ^ var1),
                  a<"k">(23945, 8157774279209019562L ^ var1),
                  a<"k">(4797, 4421762312528832390L ^ var1),
                  a<"k">(23945, 8157774279209019562L ^ var1),
                  a<"k">(13677, 2869465796559241282L ^ var1)
               }
            )
         )
         .Y(_P.y().e().z());
      int[] var10004 = new int[a<"k">(22780, 527317047082413530L ^ var1)];
      var10004[0] = a<"k">(1071, 659764957000970507L ^ var1);
      var10004[1] = a<"k">(7039, 5219988553040244307L ^ var1);
      var10004[2] = a<"k">(24498, 6526153037918431883L ^ var1);
      var10004[3] = a<"k">(22453, 4785455919866208916L ^ var1);
      var10004[4] = a<"k">(2984, 5680973606894550657L ^ var1);
      var10004[5] = a<"k">(30427, 4050581953177011189L ^ var1);
      var10004[a<"k">(11631, 5118165648643758149L ^ var1)] = a<"k">(7039, 5219988553040244307L ^ var1);
      var10004[a<"k">(27476, 2467515073830903411L ^ var1)] = a<"k">(10296, 4846972701430586650L ^ var1);
      var10004[a<"k">(15147, 4908118568106266115L ^ var1)] = a<"k">(17450, 673743378468696330L ^ var1);
      var10004[a<"k">(13066, 675923414753314351L ^ var1)] = a<"k">(13499, 6444891971543138710L ^ var1);
      this.v = new bN(this, N9.N(var10004)).N(0.1).j(1.0).B(3.0).F(1.0);
   }

   @Override
   public @Nullable oD f(cC var1) {
      try {
         if (var1 == cC.A) {
            return oD.R;
         }
      } catch (Pl var2) {
         throw a(var2);
      }

      return null;
   }

   @Override
   public void x(cC param1, J param2, Dw param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Uy.a J
      // 03: ldc2_w 26081680656472
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -5051439649588571382
      // 0c: lload 4
      // 0e: invokedynamic Ï (JJ)[La/AY; bsm=a/Uy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: invokevirtual a/Uy.k ()Z
      // 19: ifne 28
      // 1c: return
      // 1d: ldc2_w -5051493414372321228
      // 20: lload 4
      // 22: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: athrow
      // 28: aload 2
      // 29: invokevirtual a/J.q ()F
      // 2c: fstore 7
      // 2e: aload 0
      // 2f: getfield a/Uy.v La/bN;
      // 32: invokevirtual a/bN.O ()F
      // 35: fstore 8
      // 37: aload 3
      // 38: invokevirtual a/Dw.U ()La/C0D;
      // 3b: astore 9
      // 3d: aload 9
      // 3f: getstatic a/a2.L La/CPq;
      // 42: aload 0
      // 43: getfield a/Uy.h La/AG;
      // 46: invokevirtual a/AG.C ()La/pD;
      // 49: invokestatic a/a2.r (La/pD;)La/Ey;
      // 4c: getstatic a/i3.Z La/i3;
      // 4f: invokevirtual a/C0D.x (La/CPq;La/Ey;La/i3;)La/bT;
      // 52: astore 10
      // 54: aload 2
      // 55: invokevirtual a/J.X ()Ljava/util/List;
      // 58: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 5d: astore 11
      // 5f: aload 11
      // 61: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 66: ifeq ca
      // 69: aload 11
      // 6b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 70: checkcast a/O3
      // 73: astore 12
      // 75: aload 6
      // 77: ifnull c5
      // 7a: aload 0
      // 7b: getfield a/Uy.o La/AB;
      // 7e: aload 12
      // 80: invokevirtual a/AB.f (La/O3;)Z
      // 83: ifne a7
      // 86: goto 94
      // 89: ldc2_w -5051493414372321228
      // 8c: lload 4
      // 8e: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: aload 6
      // 96: ifnonnull 5f
      // 99: goto a7
      // 9c: ldc2_w -5051493414372321228
      // 9f: lload 4
      // a1: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Uy.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: athrow
      // a7: invokestatic a/ia.N ()La/ia;
      // aa: invokeinterface a/ia.i ()La/Ky; 1
      // af: aload 12
      // b1: invokevirtual a/O3.S ()La/SI;
      // b4: checkcast a/CEs
      // b7: fload 7
      // b9: aload 10
      // bb: getstatic a/od.T La/od;
      // be: fload 8
      // c0: invokeinterface a/Ky.P (La/CEs;FLa/bT;La/od;F)V 6
      // c5: aload 6
      // c7: ifnonnull 5f
      // ca: return
      // try (8 -> 12): 12 a/Pl
      // try (46 -> 53): 54 a/Pl
      // try (48 -> 60): 61 a/Pl
   }

   static {
      a();
      long var0 = a ^ 85370549083050L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[19];
      int var5 = 0;
      String var6 = "6\u0096\u0000\u001fw+\u0082÷¼ã\u0000ù\u0096\t)É\u000eÔ¸,\u0002G1U\u001d_\u0083ö\u0013õTÒk¬Êlø\u0096\u0099ZxEºîß+\u0000\u001c\by42FêðE\\^\u0012øøt¢\\\rõE/Så')\u009a\"sï<Ù\u00adB\u008dÃ!±KÊ\u008bR\u00adQä\u001c0Wê~Ö!NÜFIP\u0091J à\u009a\u0093!ëA\u0010BjÅ\u0011\u001b8!},QÒ-!%Â\u0080¸»\u00823$<\u0011";
      int var7 = "6\u0096\u0000\u001fw+\u0082÷¼ã\u0000ù\u0096\t)É\u000eÔ¸,\u0002G1U\u001d_\u0083ö\u0013õTÒk¬Êlø\u0096\u0099ZxEºîß+\u0000\u001c\by42FêðE\\^\u0012øøt¢\\\rõE/Så')\u009a\"sï<Ù\u00adB\u008dÃ!±KÊ\u008bR\u00adQä\u001c0Wê~Ö!NÜFIP\u0091J à\u009a\u0093!ëA\u0010BjÅ\u0011\u001b8!},QÒ-!%Â\u0080¸»\u00823$<\u0011"
         .length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u000eÐ\bºë¼,^/¼ &ªf\u0003,";
                  var7 = "\u000eÐ\bºë¼,^/¼ &ªf\u0003,".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21317;
      UUID var14 = new UUID(var3, var1);
      Object var10000 = c.get(var14);
      if (var10000 != null) {
         return (Integer)var10000;
      }

      byte[] var4 = new byte[]{
         (byte)(var1 >>> 56),
         (byte)(var1 >>> 48),
         (byte)(var1 >>> 40),
         (byte)(var1 >>> 32),
         (byte)(var1 >>> 24),
         (byte)(var1 >>> 16),
         (byte)(var1 >>> 8),
         (byte)var1
      };
      long var5 = b[var3];
      byte[] var7 = new byte[]{
         (byte)(var5 >>> 56),
         (byte)(var5 >>> 48),
         (byte)(var5 >>> 40),
         (byte)(var5 >>> 32),
         (byte)(var5 >>> 24),
         (byte)(var5 >>> 16),
         (byte)(var5 >>> 8),
         (byte)var5
      };
      Long var8 = Thread.currentThread().threadId();
      Object[] var9 = (Object[])d.get(var8);

      byte[] var10;
      try {
         if (var9 == null) {
            var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
            d.put(var8, var9);
         }

         DESKeySpec var11 = new DESKeySpec(var4);
         SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
         Cipher var13 = (Cipher)var9[0];
         var13.init(2, var12, (IvParameterSpec)var9[2]);
         var10 = var13.doFinal(var7);
      } catch (Exception var15) {
         throw new RuntimeException("a/Uy", var15);
      }

      int var16 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
      Integer var17 = var16;
      var10000 = c.putIfAbsent(var14, var17);
      if (var10000 == null) {
         var10000 = var17;
      }

      return (Integer)var10000;
   }

   private static int a(int var0, long var1, int var3, int var4, long var5) {
      if (var0 == var4 && var1 == var5) {
         return var3;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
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
         throw new RuntimeException("a/Uy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
         case 0 -> 34;
         case 1 -> 49;
         case 2 -> 23;
         case 3 -> 32;
         case 4 -> 12;
         case 5 -> 20;
         case 6 -> 53;
         case 7 -> 27;
         case 8 -> 46;
         case 9 -> 52;
         case 10 -> 3;
         case 11 -> 41;
         case 12 -> 14;
         case 13 -> 39;
         case 14 -> 26;
         case 15 -> 61;
         case 16 -> 55;
         case 17 -> 43;
         case 18 -> 7;
         case 19 -> 10;
         case 20 -> 37;
         case 21 -> 47;
         case 22 -> 2;
         case 23 -> 9;
         case 24 -> 42;
         case 25 -> 1;
         case 26 -> 22;
         case 27 -> 33;
         case 28 -> 18;
         case 29 -> 0;
         case 30 -> 25;
         case 31 -> 48;
         case 32 -> 8;
         case 33 -> 36;
         case 34 -> 5;
         case 35 -> 11;
         case 36 -> 60;
         case 37 -> 44;
         case 38 -> 51;
         case 39 -> 17;
         case 40 -> 56;
         case 41 -> 4;
         case 42 -> 30;
         case 43 -> 63;
         case 44 -> 59;
         case 45 -> 40;
         case 46 -> 29;
         case 47 -> 50;
         case 48 -> 21;
         case 49 -> 15;
         case 50 -> 6;
         case 51 -> 45;
         case 52 -> 28;
         case 53 -> 57;
         case 54 -> 13;
         case 55 -> 24;
         case 56 -> 31;
         case 57 -> 62;
         case 58 -> 16;
         case 59 -> 58;
         case 60 -> 35;
         case 61 -> 38;
         case 62 -> 19;
         default -> 54;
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
      f[0] = "\u001eqn\u0006";
      f[1] = "M\f ,";
      f[2] = "\u001e\u000bPY";
      f[3] = "z<B\u0015 (\u001a";
      f[4] = "JMU%8AABDjYOJI@0";
      f[5] = "G:A&/BLvI\u0018\u007f#QxH'xO\\bO\u0018g]\u00189\u001etjG\u001f\u0006";
      f[6] = "\u00187;ku\t\u001b.:hE%!w,{<VK48{;n";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, Uy.class.getClassLoader());
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(341111559872212L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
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
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(341111559872212L, 0L);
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
            var23 = b(341111559872212L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'z' && var8 != 232 && var8 != 223 && var8 != 197) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 207) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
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
         throw new RuntimeException("a/Uy" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
