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

public non-sealed class wo implements aA {
   private static final double d = 0.15;
   private final iO G;
   private final double[] P;
   private final double[] Y;
   private final double[] L;
   private double[] n;
   private double[] u;
   private long M;
   private static final long a = odd.YN(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final long c;
   private static final Object[] e = new Object[44];
   private static final String[] f = new String[44];

   public wo(iO var1) {
      long var2 = a ^ 63468170280252L;
      super();
      this.L = new double[2];
      this.n = new double[(int)c];
      this.u = new double[(int)c];
      this.G = var1;
      this.P = new double[a<"z">(var1, -717139943748035017L, var2)];
      this.Y = new double[a<"z">(var1, -717139943748035017L, var2)];
   }

   public void O(CFO var1, double[] var2) {
      long var3 = a ^ 69459781705468L;
      long var5 = var3 ^ 5682560589054L;
      a<"z">(var1, this.u, -3040534094707627771L, var3);
      Object[] var10005 = new Object[]{null, null, false};
      var10005[1] = var5;
      var10005[0] = var2;
      a<"z">(this, var10005, -3043607353962065028L, var3);
   }

   public void b(CFO var1, double[] var2, double[] var3) {
      long var4 = a ^ 52911845679210L;
      long var6 = var4 ^ 58627671931010L;
      String[] var10000 = a<"u">(-6099241879076366473L, var4);
      a<"z">(var1, this.u, -6099046616698349677L, var4);
      String[] var8 = var10000;
      int var9 = 0;

      while (var9 < a<"z">(this.G, -6099496072850324639L, var4)) {
         double var10002 = var2[var9];
         double var10003 = a<"z">(this.G, var9, var3[var9], -6101143631502657901L, var4);
         Object[] var10006 = new Object[]{null, null, null, var6};
         var10006[2] = var10003;
         var10006[1] = var10002;
         var10006[0] = var9;
         a<"z">(this, var10006, -6100251667649874901L, var4);
         var9++;
         if (var8 == null) {
            break;
         }
      }
   }

   public void t(CFO var1, double[] var2) {
      long var3 = a ^ 121439700750972L;
      long var5 = var3 ^ 92864384438398L;
      a<"z">(var1, this.u, 1823266286652106117L, var3);
      Object[] var10005 = new Object[]{null, null, true};
      var10005[1] = var5;
      var10005[0] = var2;
      a<"z">(this, var10005, 1820226527543418876L, var3);
   }

   public void w(double param1, double[] param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/wo.a J
      // 03: ldc2_w 53489925557970
      // 06: lxor
      // 07: lstore 4
      // 09: lload 4
      // 0b: dup2
      // 0c: ldc2_w 11688059276496
      // 0f: lxor
      // 10: lstore 6
      // 12: pop2
      // 13: ldc2_w 6.283185307179586
      // 16: dload 1
      // 17: ldc2_w 0.15
      // 1a: invokestatic java/lang/Math.max (DD)D
      // 1d: ddiv
      // 1e: dconst_1
      // 1f: aload 0
      // 20: getfield a/wo.u [D
      // 23: ldc2_w -8795758988936375291
      // 26: lload 4
      // 28: invokedynamic u (DDLjava/lang/Object;JJ)Z bsm=a/wo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: istore 8
      // 2f: getstatic a/wo.K Z
      // 32: ifne 5e
      // 35: iload 8
      // 37: ifne 5e
      // 3a: goto 48
      // 3d: ldc2_w -8796371762137635747
      // 40: lload 4
      // 42: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: new java/lang/AssertionError
      // 4b: dup
      // 4c: getstatic a/wo.b Ljava/lang/String;
      // 4f: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 52: athrow
      // 53: ldc2_w -8796371762137635747
      // 56: lload 4
      // 58: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 0
      // 5f: aload 3
      // 60: lload 6
      // 62: bipush 0
      // 63: bipush 3
      // 64: anewarray 4
      // 67: dup_x1
      // 68: swap
      // 69: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 6c: bipush 2
      // 6d: swap
      // 6e: aastore
      // 6f: dup_x2
      // 70: dup_x2
      // 71: pop
      // 72: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 75: bipush 1
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: bipush 0
      // 7b: swap
      // 7c: aastore
      // 7d: ldc2_w -8796408895664995502
      // 80: lload 4
      // 82: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/wo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: return
      // try (22 -> 26): 27 java/lang/IllegalArgumentException
      // try (24 -> 36): 36 java/lang/IllegalArgumentException
   }

   public void K() {
      double[] var1 = this.n;
      this.n = this.u;
      this.u = var1;
   }

   public void U(long var1) {
      long var3 = a ^ 8726809513486L;
      a<"z">(this.G, 374867783176762122L, var3);

      for (int var5 = 0; var5 < a<"z">(this.G, 377751873168895237L, var3); var5++) {
         double var6 = a<"z">(this.G, var5, 374006908271788074L, var3) - a<"z">(this.G, var5, 373821541906645012L, var3);
         double var8 = a<"z">(this.G, var5, 377884946985757284L, var3);
         this.P[var5] = a<"u">(this.n, var6, var8, 378000145551974226L, var3);
         this.Y[var5] = a<"u">(this.n, var6, var8, 378201964288223455L, var3);
      }

      this.M = var1;
   }

   @Override
   public boolean l(long var1) {
      long var3 = a ^ 70461291263864L;
      a<"u">(this.n, (var1 - this.M) / 1.0E9, this.L, -268242137791423761L, var3);
      String[] var10000 = a<"u">(-267590509003816859L, var3);
      double var6 = this.L[0];
      double var8 = this.L[1];
      String[] var5 = var10000;
      boolean var10 = true;
      int var11 = 0;

      while (true) {
         if (var11 < a<"z">(this.G, -267879886559538061L, var3)) {
            double var12 = a<"z">(this.G, var11, -268435540206814878L, var3);
            double var14 = (a<"z">(this.G, var11, -268251461794072228L, var3) - var12) * var6 + this.P[var11] * var8;
            double var16 = a<"z">(this.G, var11, -267749080542719214L, var3) * var6 - this.Y[var11] * var8;
            a<"z">(this.G, var11, var12 + var14, var16, -267965110384075501L, var3);
            var19 = var10;
            if (var5 == null) {
               break;
            }

            var10 &= a<"z">(this.G, var11, var14, var16, -267935844564377168L, var3);
            var11++;
            if (var5 != null) {
               continue;
            }
         }

         var19 = var10;
         break;
      }

      try {
         if (!a<"u">(-268096332045666411L, var3)) {
            a<"u">(new String[1], -267142366265033272L, var3);
         }

         return var19;
      } catch (IllegalArgumentException var18) {
         throw a<"u">(var18, -268119417915892233L, var3);
      }
   }

   private void B(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast [D
      // 07: astore 2
      // 08: dup
      // 09: bipush 2
      // 0a: aaload
      // 0b: checkcast java/lang/Boolean
      // 0e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 11: istore 5
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast java/lang/Long
      // 19: invokevirtual java/lang/Long.longValue ()J
      // 1c: lstore 3
      // 1d: pop
      // 1e: getstatic a/wo.a J
      // 21: lload 3
      // 22: lxor
      // 23: lstore 3
      // 24: lload 3
      // 25: dup2
      // 26: ldc2_w 126445790990813
      // 29: lxor
      // 2a: lstore 6
      // 2c: pop2
      // 2d: bipush 0
      // 2e: istore 8
      // 30: iload 8
      // 32: aload 0
      // 33: getfield a/wo.G La/iO;
      // 36: ldc2_w 145657739558152766
      // 39: lload 3
      // 3a: invokedynamic z (Ljava/lang/Object;JJ)I bsm=a/wo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: if_icmpge b3
      // 42: aload 0
      // 43: iload 8
      // 45: aload 2
      // 46: iload 8
      // 48: daload
      // 49: iload 5
      // 4b: ifeq 69
      // 4e: goto 5b
      // 51: ldc2_w 147005355585364922
      // 54: lload 3
      // 55: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: dconst_0
      // 5c: goto 78
      // 5f: ldc2_w 147005355585364922
      // 62: lload 3
      // 63: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/wo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 0
      // 6a: getfield a/wo.G La/iO;
      // 6d: iload 8
      // 6f: ldc2_w 145242185462417064
      // 72: lload 3
      // 73: invokedynamic z (Ljava/lang/Object;IJJ)D bsm=a/wo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: lload 6
      // 7a: bipush 4
      // 7b: anewarray 4
      // 7e: dup_x2
      // 7f: dup_x2
      // 80: pop
      // 81: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 84: bipush 3
      // 85: swap
      // 86: aastore
      // 87: dup_x2
      // 88: dup_x2
      // 89: pop
      // 8a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8d: bipush 2
      // 8e: swap
      // 8f: aastore
      // 90: dup_x2
      // 91: dup_x2
      // 92: pop
      // 93: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 96: bipush 1
      // 97: swap
      // 98: aastore
      // 99: dup_x1
      // 9a: swap
      // 9b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9e: bipush 0
      // 9f: swap
      // a0: aastore
      // a1: ldc2_w 146590463103933812
      // a4: lload 3
      // a5: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/wo.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: lconst_0
      // ab: iinc 8 1
      // ae: lload 3
      // af: lcmp
      // b0: iflt 30
      // b3: return
      // try (31 -> 45): 46 java/lang/IllegalArgumentException
      // try (38 -> 52): 52 java/lang/IllegalArgumentException
   }

   private void t(Object[] var1) {
      double var2 = (Double)var1[1];
      int var8 = (Integer)var1[0];
      long var6 = (Long)var1[3];
      double var4 = (Double)var1[2];
      var6 = a ^ var6;

      try {
         if (!a<"u">(this.u, a<"z">(this.G, var8, 1796301047333095265L, var6) - var2, var4, 1793030491517157672L, var6)) {
            a<"z">(this.G, var8, 1796301047333095265L, var6);
            throw new IllegalArgumentException((String)null);
         }
      } catch (IllegalArgumentException var9) {
         throw a<"u">(var9, 1792568844828146000L, var6);
      }
   }

   static {
      a();
      long var5 = a ^ 97857922998204L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var9 = var7.doFinal(
         "\u000e'\u008a½\u008d\u008aÿç£\u009a\u0004A\u0084\u0007\u0098ýs\u000fï\u0099lé\u0094G8'óäz+ûÖ1>&çä!øP~Óú\u008aº6\u0099R".getBytes("ISO-8859-1")
      );
      String var14 = a(var9).intern();
      byte var10001 = -1;
      b = var14;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -5865660365024788502L;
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
      long var16 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      var10001 = -1;
      c = var16;

      label28: {
         try {
            if (!wo.class.desiredAssertionStatus()) {
               var12 = true;
               break label28;
            }
         } catch (IllegalArgumentException var10) {
            throw a(var10);
         }

         var12 = false;
      }

      K = var12;
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      if (f[var4] != null) {
         return var4;
      }

      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 44;
         case 1 -> 39;
         case 2 -> 13;
         case 3 -> 35;
         case 4 -> 26;
         case 5 -> 61;
         case 6 -> 59;
         case 7 -> 42;
         case 8 -> 28;
         case 9 -> 56;
         case 10 -> 21;
         case 11 -> 52;
         case 12 -> 54;
         case 13 -> 10;
         case 14 -> 60;
         case 15 -> 0;
         case 16 -> 34;
         case 17 -> 11;
         case 18 -> 51;
         case 19 -> 9;
         case 20 -> 63;
         case 21 -> 6;
         case 22 -> 23;
         case 23 -> 46;
         case 24 -> 18;
         case 25 -> 20;
         case 26 -> 4;
         case 27 -> 29;
         case 28 -> 17;
         case 29 -> 36;
         case 30 -> 25;
         case 31 -> 30;
         case 32 -> 37;
         case 33 -> 5;
         case 34 -> 62;
         case 35 -> 2;
         case 36 -> 45;
         case 37 -> 15;
         case 38 -> 47;
         case 39 -> 19;
         case 40 -> 48;
         case 41 -> 58;
         case 42 -> 27;
         case 43 -> 57;
         case 44 -> 38;
         case 45 -> 49;
         case 46 -> 33;
         case 47 -> 14;
         case 48 -> 22;
         case 49 -> 53;
         case 50 -> 8;
         case 51 -> 43;
         case 52 -> 3;
         case 53 -> 1;
         case 54 -> 12;
         case 55 -> 50;
         case 56 -> 31;
         case 57 -> 16;
         case 58 -> 32;
         case 59 -> 24;
         case 60 -> 41;
         case 61 -> 55;
         case 62 -> 7;
         default -> 40;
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
      e[0] = ".l\u0010w";
      e[1] = "\u0013hpNL\u0013\u0018ga\u0001+\u0013\u0015laN\u000e>\u000bnsB\u0007\u0011\rL~L\u0007\u000f\r`iA";
      e[2] = "iE>TL8\u001ce5[]w}k>PY-\t";
      e[3] = void.class;
      f[3] = "java/lang/Void";
      e[4] = "on3_\u000e";
      e[5] = double.class;
      f[5] = "java/lang/Double";
      e[6] = "\u001a\t";
      e[7] = boolean.class;
      f[7] = "java/lang/Boolean";
      e[8] = "qD1R";
      e[9] = int.class;
      f[9] = "java/lang/Integer";
      e[10] = "\u001a6";
      e[11] = "vIgq57\u0003il~$xbggu \"\u0016";
      e[12] = "aJ";
      e[13] = "\u0010)zb";
      e[14] = "_\fkO'f*,`@6)W4sG?`?";
      e[15] = ":J\u0004\u0002 \u0015Oj\u000f\r1Z2r\u001c\n8\u0013Z";
      e[16] = "1G";
      e[17] = ";@";
      e[18] = "o\u0015y)";
      e[19] = "`\n";
      e[20] = ")\u000f";
      e[21] = "HI\u0003b\u0010aCF\u0012-qoHM\u0016w";
      e[22] = "\nM\u007fsy\\ZIn\"\u0016,7\u0017}4d\u001e\u000eN>-r`\fSg*/\u001bYGxv\u0016";
      e[23] = "oog\u001b\nA2dc_{\u001d^fjA\u000b\u0006\"1?T\u0005\u007fdvk\u001cD\u001a,cn\u0019{";
      e[24] = "\u0016<tp*ZF8e!E;+fv77\u0018\u0012?5.!f\u0010\"l)|\u001dE6suE";
      e[25] = "{[\u001b$3J&P\u001f`B\u0018JR\u0016~2\r6\u0005Ck<t";
      e[26] = "?Q6\\)I\u007f\fmXVa\u0004\u0006>\b'TmVh\u0017,;>\u0012j\\i^v\u0007oYV";
      e[27] = "z*yE44:w\"AK;A}q\u0011:)(-'\u000e1Fzj#\u001fr=/~<CK};s#E0(/l\u007f|p<\"sy\u0007%(=/@";
      e[28] = "C\u001b+\u001f\u0019v\u0013\u001f:Nv6~A)X\u00044G\u0018jA\u0012JE\u00053FO1\u0010\u0011,\u001avq\u0004\u001c3\u001c\r$\u0010\u0003o%K*\u001fA4BIuB\u0010P";
      e[29] = "IR(uI.\u0019V9$&~t\b*2TlMQi+B\u0012";
      e[30] = "%'(\\\rKezsXr]\u001ep \b\u0003Vw v\u0017\b9%gr\u0006KBpsmZr\u0002d~r\\\tWpa.eIC}~(\u001e\u001cWb\"\u0011";
      e[31] = "aSp!T\u00061Wap;H\\\trfIDeP1\u007f_:gMhx\u0002A2Yw$;";
      e[32] = "y\u000eks]\u00079S0w\"4BYc'S\u001a+\t58XuyN1)\u001b\u000e,Z.u\"\u0018sY#%KH%F(J\u0018\f'\rm/P\u0019\"\bR";
      e[33] = "S\u001a\u000f\u0003W(\u0000\u0001\u001ceD\u0012\u0005^\bYCpA[\u001d\\-+\u0004\r_\u000bOo\u0001\u0018Ze";
      e[34] = "W\u0018&\u0017<,\u0005\u000fs\bQ]<U|\u0004op[W#Y>\u0014";
      e[35] = "s\u0007fU~\u0007#\u0003w\u0004\u0011{N]d\u0012cEw\u0004'\u000bu;u\u0019~\f(@ \raP\u0011\u00004\u0000~VjU \u001f\"o+B+Z\"\ncW._\u001d";
      e[36] = "\u0017tGlv\u0010GpV=\u0019B*.E+kR\u0013w\u00062},\u0011j_5 WD~@i\u0019\u0017Ps_obBDl\u0003V";
      e[37] = "\u0001}Fx;KQyW)T3<'D?&\t\u0005~\u0007&0w\u0007c^!m\fRwA}T";
      e[38] = "\u001fhDJ\b\u0016LsW,8,Oo\u0014W\u000eQ\tx\u0014\\r\u0016\tq\u0011\u0013\u0017^\u001ct\u0014,";
      e[39] = "\u0013;\u0004\u00174hC?\u0015F[;.a\u0006P)*\u00178EI?T\u0015%\u001cNb/@1\u0003\u0012[";
      e[40] = "\u0010\u001bt\u0014\u000f\u007fPF/\u0010pw+L|@\u0001bB\u001c*_\n\r\u0010[.NIvEO1\u0012p6QB.\u0014\u000bcE]r-MmJ\u001f)JO2\u0017NM";
      e[41] = "\u0016af\f\u0013[V<=\blt-`%V\u000f\u0010V51IS)\u0016!<VURC5#\nlD\u001c6.Z\u0005\u0014J)%5QILe;RS\u0016\u00114_";
      e[42] = "B\u0006GE\u0000\u001a\u0012\u0002V\u0014ot\u007fXE\u001aV\u0019\u001a\u0010P\u001fS&";
      e[43] = "\u0019\u0015-Ug\u007fJ\u000e>3aEI\u0012}Ha8\u000f\u0005}C\u001d\u007f\u000f\fx\fx7\u001a\t}3";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, wo.class.getClassLoader());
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
            var12 = b(1492428653798294L, 0L);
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
            var23 = b(1492428653798294L, 0L);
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
            var23 = b(1492428653798294L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 253 && var8 != 254 && var8 != 193 && var8 != 'M') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 193) {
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
         throw new RuntimeException("a/wo" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
