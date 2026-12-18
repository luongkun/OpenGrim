package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class mz implements CR {
   public static final mz g;
   public final double l;
   public final double W;
   public final double T;
   private static final long a = odd.Eb(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long c;
   private static final Object[] d = new Object[7];
   private static final String[] e = new String[7];

   public mz(double var1, double var3, double var5) {
      this.l = var1;
      this.W = var3;
      this.T = var5;
   }

   public static mz c(wq var0) {
      return new mz(var0.W(), var0.O(), var0.S());
   }

   public static mz o(wq var0) {
      return new mz(var0.W() + 0.5, var0.O() + 0.5, var0.S() + 0.5);
   }

   public static mz x(wq var0) {
      return new mz(var0.W() + 0.5, var0.O() + 0.0, var0.S() + 0.5);
   }

   public static mz D(float var0, float var1) {
      float var2 = wK.m(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var3 = wK.s(-var1 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var4 = -wK.m(-var0 * (float) (Math.PI / 180.0));
      float var5 = wK.s(-var0 * (float) (Math.PI / 180.0));
      return new mz(var3 * var4, var5, var2 * var4);
   }

   public mz G(mz var1) {
      return new mz(var1.l - this.l, var1.W - this.W, var1.T - this.T);
   }

   public mz C() {
      double var1 = Math.sqrt(this.l * this.l + this.W * this.W + this.T * this.T);

      try {
         if (var1 < 1.0E-5F) {
            return g;
         }
      } catch (Pl var3) {
         throw a(var3);
      }

      return new mz(this.l / var1, this.W / var1, this.T / var1);
   }

   public double J(mz var1) {
      return this.l * var1.l + this.W * var1.W + this.T * var1.T;
   }

   public mz T(mz var1) {
      return new mz(this.W * var1.T - this.T * var1.W, this.T * var1.l - this.l * var1.T, this.l * var1.W - this.W * var1.l);
   }

   public mz b(mz var1) {
      return this.T(var1.l, var1.W, var1.T);
   }

   public mz T(double var1, double var3, double var5) {
      return this.x(-var1, -var3, -var5);
   }

   public mz u(mz var1) {
      return this.x(var1.l, var1.W, var1.T);
   }

   public mz x(double var1, double var3, double var5) {
      return new mz(this.l + var1, this.W + var3, this.T + var5);
   }

   public double F(mz var1) {
      return Math.sqrt(this.t(var1.l, var1.W, var1.T));
   }

   public double Q(mz var1) {
      return this.t(var1.l, var1.W, var1.T);
   }

   public double t(double var1, double var3, double var5) {
      double var7 = var1 - this.l;
      double var9 = var3 - this.W;
      double var11 = var5 - this.T;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public mz W(double var1) {
      return this.g(var1, var1, var1);
   }

   public mz e() {
      return this.W(-1.0);
   }

   public mz p(mz var1) {
      return this.g(var1.l, var1.W, var1.T);
   }

   public mz g(double var1, double var3, double var5) {
      return new mz(this.l * var1, this.W * var3, this.T * var5);
   }

   public double y() {
      return Math.sqrt(this.l * this.l + this.W * this.W + this.T * this.T);
   }

   public double A() {
      return this.l * this.l + this.W * this.W + this.T * this.T;
   }

   public double R() {
      return Math.sqrt(this.l * this.l + this.T * this.T);
   }

   public double M() {
      return this.l * this.l + this.T * this.T;
   }

   public mz o(mz var1, double var2) {
      return new mz(wK.v(var2, this.l, var1.l), wK.v(var2, this.W, var1.W), wK.v(var2, this.T, var1.T));
   }

   public mz T(float var1) {
      float var2 = wK.m(var1);
      float var3 = wK.s(var1);
      return new mz(this.l, this.W * var2 + this.T * var3, this.T * var2 - this.W * var3);
   }

   public mz U(float var1) {
      float var2 = wK.m(var1);
      float var3 = wK.s(var1);
      return new mz(this.l * var2 + this.T * var3, this.W, this.T * var2 - this.l * var3);
   }

   public mz P(iq var1, double var2) {
      wq var4 = var1.f();
      return new mz(this.l + var2 * var4.W(), this.W + var2 * var4.O(), this.T + var2 * var4.S());
   }

   @Override
   public double E() {
      return this.l;
   }

   @Override
   public double F() {
      return this.W;
   }

   @Override
   public double b() {
      return this.T;
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/mz.a J
      // 03: ldc2_w 107847317345459
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3706122625124010574
      // 0b: lload 2
      // 0c: invokedynamic ô (JJ)[La/AY; bsm=a/mz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 4
      // 16: ifnonnull 37
      // 19: aload 1
      // 1a: if_acmpne 36
      // 1d: goto 2a
      // 20: ldc2_w -3705932296297791884
      // 23: lload 2
      // 24: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: bipush 1
      // 2b: ireturn
      // 2c: ldc2_w -3705932296297791884
      // 2f: lload 2
      // 30: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: aload 4
      // 39: ifnonnull 5d
      // 3c: instanceof a/mz
      // 3f: ifeq e3
      // 42: goto 4f
      // 45: ldc2_w -3705932296297791884
      // 48: lload 2
      // 49: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 1
      // 50: goto 5d
      // 53: ldc2_w -3705932296297791884
      // 56: lload 2
      // 57: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: athrow
      // 5d: checkcast a/mz
      // 60: astore 5
      // 62: aload 5
      // 64: getfield a/mz.l D
      // 67: aload 0
      // 68: aload 4
      // 6a: ifnonnull a8
      // 6d: getfield a/mz.l D
      // 70: invokestatic java/lang/Double.compare (DD)I
      // 73: ifne e3
      // 76: goto 83
      // 79: ldc2_w -3705932296297791884
      // 7c: lload 2
      // 7d: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: aload 5
      // 85: aload 4
      // 87: ifnonnull c0
      // 8a: goto 97
      // 8d: ldc2_w -3705932296297791884
      // 90: lload 2
      // 91: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: getfield a/mz.W D
      // 9a: aload 0
      // 9b: goto a8
      // 9e: ldc2_w -3705932296297791884
      // a1: lload 2
      // a2: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: getfield a/mz.W D
      // ab: invokestatic java/lang/Double.compare (DD)I
      // ae: ifne e3
      // b1: aload 5
      // b3: goto c0
      // b6: ldc2_w -3705932296297791884
      // b9: lload 2
      // ba: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: getfield a/mz.T D
      // c3: aload 0
      // c4: getfield a/mz.T D
      // c7: invokestatic java/lang/Double.compare (DD)I
      // ca: aload 4
      // cc: ifnonnull e0
      // cf: ifne e3
      // d2: goto df
      // d5: ldc2_w -3705932296297791884
      // d8: lload 2
      // d9: invokedynamic ô (Ljava/lang/Object;JJ)La/Pl; bsm=a/mz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de: athrow
      // df: bipush 1
      // e0: goto e4
      // e3: bipush 0
      // e4: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
      // try (25 -> 29): 30 a/Pl
      // try (27 -> 35): 36 a/Pl
      // try (42 -> 50): 51 a/Pl
      // try (47 -> 58): 59 a/Pl
      // try (55 -> 65): 66 a/Pl
      // try (70 -> 74): 75 a/Pl
      // try (79 -> 86): 87 a/Pl
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 46393531855950L;
      int var3 = Double.hashCode(this.l);
      var3 = (int)c * var3 + Double.hashCode(this.W);
      return (int)c * var3 + Double.hashCode(this.T);
   }

   @Override
   public String toString() {
      long var1 = a ^ 62305765416948L;
      double var3 = this.T;
      double var5 = this.W;
      double var7 = this.l;
      return "(" + var7 + b + var5 + b + var3 + ")";
   }

   static {
      a();
      long var5 = a ^ 31504856319430L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal("c\u000e?«ÿ0e\u001a".getBytes("ISO-8859-1"));
      String var12 = a(var9).intern();
      byte var10001 = -1;
      b = var12;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 13494005045841243L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)(var2 >>> 56),
            (byte)(var2 >>> 48),
            (byte)(var2 >>> 40),
            (byte)(var2 >>> 32),
            (byte)(var2 >>> 24),
            (byte)(var2 >>> 16),
            (byte)(var2 >>> 8),
            (byte)var2
         }
      );
      long var14 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      c = var14;
      g = new mz(0.0, 0.0, 0.0);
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 60;
         case 1 -> 41;
         case 2 -> 42;
         case 3 -> 8;
         case 4 -> 9;
         case 5 -> 61;
         case 6 -> 12;
         case 7 -> 53;
         case 8 -> 54;
         case 9 -> 29;
         case 10 -> 26;
         case 11 -> 30;
         case 12 -> 4;
         case 13 -> 33;
         case 14 -> 28;
         case 15 -> 2;
         case 16 -> 25;
         case 17 -> 43;
         case 18 -> 27;
         case 19 -> 13;
         case 20 -> 10;
         case 21 -> 16;
         case 22 -> 32;
         case 23 -> 20;
         case 24 -> 3;
         case 25 -> 44;
         case 26 -> 38;
         case 27 -> 31;
         case 28 -> 0;
         case 29 -> 6;
         case 30 -> 49;
         case 31 -> 24;
         case 32 -> 48;
         case 33 -> 45;
         case 34 -> 5;
         case 35 -> 62;
         case 36 -> 7;
         case 37 -> 11;
         case 38 -> 19;
         case 39 -> 35;
         case 40 -> 37;
         case 41 -> 22;
         case 42 -> 18;
         case 43 -> 63;
         case 44 -> 56;
         case 45 -> 50;
         case 46 -> 17;
         case 47 -> 58;
         case 48 -> 23;
         case 49 -> 14;
         case 50 -> 59;
         case 51 -> 15;
         case 52 -> 46;
         case 53 -> 34;
         case 54 -> 39;
         case 55 -> 21;
         case 56 -> 51;
         case 57 -> 55;
         case 58 -> 57;
         case 59 -> 47;
         case 60 -> 36;
         case 61 -> 52;
         case 62 -> 40;
         default -> 1;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "9sNl";
      d[1] = ";5K\rY|[";
      d[2] = "6}#Y";
      d[3] = "JctH";
      d[4] = "Q7O<z\u0006Z8^s\u001b\bQ3Z)";
      d[5] = "+\t~D?\u000esC9~:t<\u0003?@-\u001e*C{~";
      d[6] = "fcarOE'j1x#K\\`kxD\u001d96{$]\"f0b|\u001cG0 >e#";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, mz.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(328406260381444L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(328406260381444L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(328406260381444L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 229 && var8 != 250 && var8 != 206 && var8 != 'K') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 229) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/mz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
