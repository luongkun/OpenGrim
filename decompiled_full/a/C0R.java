package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class C0R {
   private long[] p;
   private long[] O;
   private Object[] v;
   private int S;
   private static final long a = odd.wY(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[12];
   private static final String[] d = new String[12];

   C0R(int var1) {
      this.p = new long[var1];
      this.O = new long[var1];
      this.v = new Object[var1];
   }

   int u(Object[] var1) {
      return this.S;
   }

   boolean N(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic a/C0R.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w -7051455577158214721
      // 15: lload 2
      // 16: invokedynamic ç (JJ)Z bsm=a/C0R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: getfield a/C0R.S I
      // 21: iload 4
      // 23: ifeq 49
      // 26: aload 0
      // 27: getfield a/C0R.p [J
      // 2a: arraylength
      // 2b: if_icmpne 4c
      // 2e: goto 3b
      // 31: ldc2_w -7051339751507553790
      // 34: lload 2
      // 35: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: bipush 1
      // 3c: goto 49
      // 3f: ldc2_w -7051339751507553790
      // 42: lload 2
      // 43: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: goto 4d
      // 4c: bipush 0
      // 4d: ireturn
      // try (16 -> 24): 25 a/Pl
      // try (20 -> 30): 31 a/Pl
   }

   int r(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: astore 4
      // 10: dup
      // 11: bipush 1
      // 12: aaload
      // 13: checkcast java/lang/Long
      // 16: invokevirtual java/lang/Long.longValue ()J
      // 19: lstore 7
      // 1b: dup
      // 1c: bipush 0
      // 1d: aaload
      // 1e: checkcast java/lang/Long
      // 21: invokevirtual java/lang/Long.longValue ()J
      // 24: lstore 5
      // 26: pop
      // 27: getstatic a/C0R.a J
      // 2a: lload 2
      // 2b: lxor
      // 2c: lstore 2
      // 2d: lload 2
      // 2e: dup2
      // 2f: ldc2_w 79862419063994
      // 32: lxor
      // 33: lstore 9
      // 35: pop2
      // 36: ldc2_w 4403757134709930118
      // 39: lload 2
      // 3a: invokedynamic ç (JJ)Z bsm=a/C0R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: istore 11
      // 41: getstatic a/C0R.T Z
      // 44: iload 11
      // 46: ifeq d8
      // 49: ifne ac
      // 4c: goto 59
      // 4f: ldc2_w 4403922921425121595
      // 52: lload 2
      // 53: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: aload 0
      // 5a: iload 11
      // 5c: lload 2
      // 5d: lconst_1
      // 5e: lcmp
      // 5f: ifle d2
      // 62: ifeq ce
      // 65: goto 72
      // 68: ldc2_w 4403922921425121595
      // 6b: lload 2
      // 6c: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: lload 9
      // 74: bipush 1
      // 75: anewarray 4
      // 78: dup_x2
      // 79: dup_x2
      // 7a: pop
      // 7b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7e: bipush 0
      // 7f: swap
      // 80: aastore
      // 81: ldc2_w 4403738370369213004
      // 84: lload 2
      // 85: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/C0R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: ifeq ac
      // 8d: goto 9a
      // 90: ldc2_w 4403922921425121595
      // 93: lload 2
      // 94: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: new java/lang/AssertionError
      // 9d: dup
      // 9e: invokespecial java/lang/AssertionError.<init> ()V
      // a1: athrow
      // a2: ldc2_w 4403922921425121595
      // a5: lload 2
      // a6: invokedynamic ç (Ljava/lang/Object;JJ)La/Pl; bsm=a/C0R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: athrow
      // ac: aload 0
      // ad: getfield a/C0R.p [J
      // b0: aload 0
      // b1: getfield a/C0R.S I
      // b4: lload 5
      // b6: lastore
      // b7: aload 0
      // b8: getfield a/C0R.O [J
      // bb: aload 0
      // bc: getfield a/C0R.S I
      // bf: lload 7
      // c1: lastore
      // c2: aload 0
      // c3: getfield a/C0R.v [Ljava/lang/Object;
      // c6: aload 0
      // c7: getfield a/C0R.S I
      // ca: aload 4
      // cc: aastore
      // cd: aload 0
      // ce: dup
      // cf: getfield a/C0R.S I
      // d2: dup_x1
      // d3: bipush 1
      // d4: iadd
      // d5: putfield a/C0R.S I
      // d8: ireturn
      // try (38 -> 42): 43 a/Pl
      // try (41 -> 54): 55 a/Pl
      // try (47 -> 73): 74 a/Pl
      // try (59 -> 82): 82 a/Pl
   }

   void h(Object[] var1) {
      Object var2 = var1[3];
      long var5 = (Long)var1[0];
      long var3 = (Long)var1[2];
      int var7 = (Integer)var1[1];
      var5 = a ^ var5;
      this.O[a<"Ô">(this, new Object[]{var7}, 1189442239781446186L, var5)] |= var3;
      this.v[var7] = var2;
   }

   long Q(Object[] var1) {
      int var2 = (Integer)var1[1];
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      return this.p[a<"Ô">(this, new Object[]{var2}, 7217482353792964226L, var3)];
   }

   long M(Object[] var1) {
      long var2 = (Long)var1[1];
      int var4 = (Integer)var1[0];
      var2 = a ^ var2;
      return this.O[a<"Ô">(this, new Object[]{var4}, 84925405436228486L, var2)];
   }

   Object i(Object[] var1) {
      int var4 = (Integer)var1[0];
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      return this.v[a<"Ô">(this, new Object[]{var4}, -3406229052468403695L, var2)];
   }

   void T(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      Arrays.fill(this.v, 0, this.S, null);
      this.S = (int)b;
   }

   void x(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.p = Arrays.copyOf(this.p, var2);
      this.O = Arrays.copyOf(this.O, var2);
      this.v = Arrays.copyOf(this.v, var2);
   }

   private int P(Object[] var1) {
      return Objects.checkIndex((Integer)var1[0], this.S);
   }

   static {
      a();
      long var0 = a ^ 62854003980005L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 2798368434516206346L;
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
      long var9 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var9;

      label22: {
         try {
            if (!C0R.class.desiredAssertionStatus()) {
               var8 = true;
               break label22;
            }
         } catch (Pl var7) {
            throw a(var7);
         }

         var8 = false;
      }

      T = var8;
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 40;
         case 1 -> 2;
         case 2 -> 21;
         case 3 -> 17;
         case 4 -> 60;
         case 5 -> 41;
         case 6 -> 50;
         case 7 -> 15;
         case 8 -> 19;
         case 9 -> 35;
         case 10 -> 28;
         case 11 -> 47;
         case 12 -> 3;
         case 13 -> 5;
         case 14 -> 49;
         case 15 -> 56;
         case 16 -> 51;
         case 17 -> 32;
         case 18 -> 9;
         case 19 -> 59;
         case 20 -> 10;
         case 21 -> 33;
         case 22 -> 52;
         case 23 -> 58;
         case 24 -> 30;
         case 25 -> 63;
         case 26 -> 31;
         case 27 -> 25;
         case 28 -> 8;
         case 29 -> 54;
         case 30 -> 23;
         case 31 -> 43;
         case 32 -> 62;
         case 33 -> 44;
         case 34 -> 1;
         case 35 -> 26;
         case 36 -> 13;
         case 37 -> 61;
         case 38 -> 27;
         case 39 -> 11;
         case 40 -> 14;
         case 41 -> 53;
         case 42 -> 22;
         case 43 -> 48;
         case 44 -> 20;
         case 45 -> 4;
         case 46 -> 7;
         case 47 -> 36;
         case 48 -> 0;
         case 49 -> 6;
         case 50 -> 16;
         case 51 -> 55;
         case 52 -> 34;
         case 53 -> 38;
         case 54 -> 46;
         case 55 -> 18;
         case 56 -> 57;
         case 57 -> 24;
         case 58 -> 39;
         case 59 -> 37;
         case 60 -> 29;
         case 61 -> 12;
         case 62 -> 42;
         default -> 45;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "MA[\u0018 ";
      c[1] = "j5Jz\"4\u001f\u0015Au3{~\u001bJ~7!\n";
      c[2] = int.class;
      d[2] = "java/lang/Integer";
      c[3] = "r:SkPi\u0007\u001aXdA&f\u0014SoE|\u0012";
      c[4] = boolean.class;
      d[4] = "java/lang/Boolean";
      c[5] = "\u0013%OH";
      c[6] = "\fA>/";
      c[7] = "\u0000\u0017\u0006/i$\u000b\u0018\u0017`\b*\u0000\u0013\u0013:";
      c[8] = "t\n\u0017<\u0000\u0017=\u0005\u0005/k\u0014OOL!\f\u00186\u0011\u0016}\ry";
      c[9] = "U3.S98\u000e=3i\u0018C\n'&T0!IzrP^x\u0000',\b'&Z{-i";
      c[10] = "Cs9bm}\u0018}$Xc\u0006\u001a=>`6x\u001fb;h\n:\u0019`ddt?FelX";
      c[11] = "X\u000f+c/w\u0003\u00016Y\u0010\f\u0007\u001b#d&nDFw`H5[\u0000)e4`\u0005O Y";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, C0R.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(510592194196714L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(510592194196714L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(510592194196714L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 254 && var8 != 'i' && var8 != 'u' && var8 != 251) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 212) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 231) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'u') {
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
         throw new RuntimeException("a/C0R" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
