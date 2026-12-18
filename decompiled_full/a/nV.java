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
import org.jspecify.annotations.Nullable;

public class nV {
   private eU[] X;
   private int[] O;
   private int[] I;
   private long[] m;
   private long[] c;
   private @Nullable Object[] w;
   private int y;
   private static final long a = odd.QY(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] d = new Object[12];
   private static final String[] e = new String[12];

   nV(int var1) {
      this.X = new eU[var1];
      this.O = new int[var1];
      this.I = new int[var1];
      this.m = new long[var1];
      this.c = new long[var1];
      this.w = new Object[var1];
   }

   int A(Object[] var1) {
      return this.y;
   }

   boolean j(Object[] param1) {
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
      // 0c: getstatic a/nV.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: ldc2_w 6106281859242990629
      // 15: lload 2
      // 16: invokedynamic ÿ (JJ)Z bsm=a/nV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: istore 4
      // 1d: aload 0
      // 1e: getfield a/nV.y I
      // 21: iload 4
      // 23: ifeq 49
      // 26: aload 0
      // 27: getfield a/nV.X [La/eU;
      // 2a: arraylength
      // 2b: if_icmpne 4c
      // 2e: goto 3b
      // 31: ldc2_w 6106081223953206260
      // 34: lload 2
      // 35: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: bipush 1
      // 3c: goto 49
      // 3f: ldc2_w 6106081223953206260
      // 42: lload 2
      // 43: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: goto 4d
      // 4c: bipush 0
      // 4d: ireturn
      // try (16 -> 24): 25 a/Pl
      // try (20 -> 30): 31 a/Pl
   }

   void e(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast a/eU
      // 011: astore 10
      // 013: dup
      // 014: bipush 4
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 5
      // 01e: dup
      // 01f: bipush 6
      // 021: aaload
      // 022: astore 2
      // 023: dup
      // 024: bipush 5
      // 025: aaload
      // 026: checkcast java/lang/Long
      // 029: invokevirtual java/lang/Long.longValue ()J
      // 02c: lstore 7
      // 02e: dup
      // 02f: bipush 1
      // 030: aaload
      // 031: checkcast java/lang/Integer
      // 034: invokevirtual java/lang/Integer.intValue ()I
      // 037: istore 11
      // 039: dup
      // 03a: bipush 2
      // 03b: aaload
      // 03c: checkcast java/lang/Integer
      // 03f: invokevirtual java/lang/Integer.intValue ()I
      // 042: istore 9
      // 044: pop
      // 045: getstatic a/nV.a J
      // 048: lload 7
      // 04a: lxor
      // 04b: lstore 7
      // 04d: lload 7
      // 04f: dup2
      // 050: ldc2_w 25467285828951
      // 053: lxor
      // 054: lstore 12
      // 056: pop2
      // 057: ldc2_w -6745310663318967557
      // 05a: lload 7
      // 05c: invokedynamic ÿ (JJ)Z bsm=a/nV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: istore 14
      // 063: getstatic a/nV.H Z
      // 066: iload 14
      // 068: ifeq 0be
      // 06b: ifne 0d4
      // 06e: goto 07c
      // 071: ldc2_w -6745510662974653142
      // 074: lload 7
      // 076: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: aload 0
      // 07d: iload 14
      // 07f: lload 7
      // 081: lconst_1
      // 082: lcmp
      // 083: ifle 11b
      // 086: ifeq 115
      // 089: goto 097
      // 08c: ldc2_w -6745510662974653142
      // 08f: lload 7
      // 091: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: lload 12
      // 099: bipush 1
      // 09a: anewarray 4
      // 09d: dup_x2
      // 09e: dup_x2
      // 09f: pop
      // 0a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a3: bipush 0
      // 0a4: swap
      // 0a5: aastore
      // 0a6: ldc2_w -6745396839007859699
      // 0a9: lload 7
      // 0ab: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=a/nV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: goto 0be
      // 0b3: ldc2_w -6745510662974653142
      // 0b6: lload 7
      // 0b8: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: ifeq 0d4
      // 0c1: new java/lang/AssertionError
      // 0c4: dup
      // 0c5: invokespecial java/lang/AssertionError.<init> ()V
      // 0c8: athrow
      // 0c9: ldc2_w -6745510662974653142
      // 0cc: lload 7
      // 0ce: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/nV.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: getfield a/nV.X [La/eU;
      // 0d8: aload 0
      // 0d9: getfield a/nV.y I
      // 0dc: aload 10
      // 0de: aastore
      // 0df: aload 0
      // 0e0: getfield a/nV.O [I
      // 0e3: aload 0
      // 0e4: getfield a/nV.y I
      // 0e7: iload 11
      // 0e9: iastore
      // 0ea: aload 0
      // 0eb: getfield a/nV.I [I
      // 0ee: aload 0
      // 0ef: getfield a/nV.y I
      // 0f2: iload 9
      // 0f4: iastore
      // 0f5: aload 0
      // 0f6: getfield a/nV.m [J
      // 0f9: aload 0
      // 0fa: getfield a/nV.y I
      // 0fd: lload 3
      // 0fe: lastore
      // 0ff: aload 0
      // 100: getfield a/nV.c [J
      // 103: aload 0
      // 104: getfield a/nV.y I
      // 107: lload 5
      // 109: lastore
      // 10a: aload 0
      // 10b: getfield a/nV.w [Ljava/lang/Object;
      // 10e: aload 0
      // 10f: getfield a/nV.y I
      // 112: aload 2
      // 113: aastore
      // 114: aload 0
      // 115: dup
      // 116: getfield a/nV.y I
      // 119: bipush 1
      // 11a: iadd
      // 11b: putfield a/nV.y I
      // 11e: return
      // try (55 -> 59): 60 a/Pl
      // try (58 -> 71): 72 a/Pl
      // try (64 -> 89): 90 a/Pl
      // try (94 -> 99): 99 a/Pl
   }

   eU c(Object[] var1) {
      long var2 = (Long)var1[1];
      int var4 = (Integer)var1[0];
      var2 = a ^ var2;
      return this.X[a<"z">(this, new Object[]{var4}, -7426095943820955323L, var2)];
   }

   int t(Object[] var1) {
      int var2 = (Integer)var1[0];
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      return this.O[a<"z">(this, new Object[]{var2}, -1072123008789227349L, var3)];
   }

   int r(Object[] var1) {
      long var2 = (Long)var1[0];
      int var4 = (Integer)var1[1];
      var2 = a ^ var2;
      return this.I[a<"z">(this, new Object[]{var4}, -2322632291108751760L, var2)];
   }

   long c(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      var3 = a ^ var3;
      return this.m[a<"z">(this, new Object[]{var2}, 1666464285078699668L, var3)];
   }

   long T(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      var3 = a ^ var3;
      return this.c[a<"z">(this, new Object[]{var2}, 6580971847426306784L, var3)];
   }

   @Nullable Object z(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      var3 = a ^ var3;
      return this.w[a<"z">(this, new Object[]{var2}, -5944623727487286220L, var3)];
   }

   void w(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      Arrays.fill(this.w, 0, this.y, null);
      this.y = (int)b;
   }

   void R(Object[] var1) {
      int var2 = (Integer)var1[0];
      this.X = Arrays.copyOf(this.X, var2);
      this.O = Arrays.copyOf(this.O, var2);
      this.I = Arrays.copyOf(this.I, var2);
      this.m = Arrays.copyOf(this.m, var2);
      this.c = Arrays.copyOf(this.c, var2);
      this.w = Arrays.copyOf(this.w, var2);
   }

   private int a(Object[] var1) {
      return Objects.checkIndex((Integer)var1[0], this.y);
   }

   static {
      a();
      long var0 = a ^ 4533708899857L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -191966485873746255L;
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
            if (!nV.class.desiredAssertionStatus()) {
               var8 = true;
               break label22;
            }
         } catch (Pl var7) {
            throw a(var7);
         }

         var8 = false;
      }

      H = var8;
   }

   private static Pl a(Pl var0) {
      return var0;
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
         case 0 -> 16;
         case 1 -> 60;
         case 2 -> 63;
         case 3 -> 22;
         case 4 -> 57;
         case 5 -> 30;
         case 6 -> 23;
         case 7 -> 26;
         case 8 -> 20;
         case 9 -> 59;
         case 10 -> 8;
         case 11 -> 49;
         case 12 -> 48;
         case 13 -> 9;
         case 14 -> 19;
         case 15 -> 55;
         case 16 -> 61;
         case 17 -> 38;
         case 18 -> 4;
         case 19 -> 62;
         case 20 -> 52;
         case 21 -> 32;
         case 22 -> 27;
         case 23 -> 18;
         case 24 -> 29;
         case 25 -> 14;
         case 26 -> 12;
         case 27 -> 51;
         case 28 -> 46;
         case 29 -> 25;
         case 30 -> 2;
         case 31 -> 17;
         case 32 -> 45;
         case 33 -> 33;
         case 34 -> 28;
         case 35 -> 56;
         case 36 -> 7;
         case 37 -> 21;
         case 38 -> 13;
         case 39 -> 3;
         case 40 -> 44;
         case 41 -> 34;
         case 42 -> 35;
         case 43 -> 39;
         case 44 -> 54;
         case 45 -> 40;
         case 46 -> 15;
         case 47 -> 6;
         case 48 -> 24;
         case 49 -> 10;
         case 50 -> 47;
         case 51 -> 31;
         case 52 -> 5;
         case 53 -> 42;
         case 54 -> 43;
         case 55 -> 1;
         case 56 -> 58;
         case 57 -> 41;
         case 58 -> 0;
         case 59 -> 50;
         case 60 -> 11;
         case 61 -> 37;
         case 62 -> 53;
         default -> 36;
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
      d[0] = "=UT/";
      d[1] = "mI\u0016\u000fa.\u0018i\u001d\u0000payg\u0016\u000bt;\r";
      d[2] = int.class;
      e[2] = "java/lang/Integer";
      d[3] = "(L!g";
      d[4] = "i\u000e\bd";
      d[5] = boolean.class;
      e[5] = "java/lang/Boolean";
      d[6] = "(1R\u0000w\u0011]\u0011Y\u000ff^<\u001fR\u0004b\u0004H";
      d[7] = "&1dW0\u0005->u\u0018Q\u000b&5qB";
      d[8] = "+ZCi`x4\u0000O\u001bb\u0018w\nFq5e<\u0015M#\u000b\"#\u000fG%vi<\u0004\u0015\u001b";
      d[9] = "9\u001cd\u0018$B&Fhj&\"cNf\u00166S&Ah\u0000O\u001b$GsQ#H4_sj";
      d[10] = "5dw;G\\*>{IN<o6u5UM*9{#,\u00077>(\"N]h(xI";
      d[11] = "yfr]d\u007f:6:^\u0004pB1f\\5v k9Je\u001d";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, nV.class.getClassLoader());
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
            var12 = b(526035018698730L, 0L);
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
            var23 = b(526035018698730L, 0L);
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
            var23 = b(526035018698730L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 209 && var8 != 'k' && var8 != 'I' && var8 != 'i') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 255) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 209) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("a/nV" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
