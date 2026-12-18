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
import org.jspecify.annotations.Nullable;

public class sQ {
   private final kp r;
   private final gP t;
   private @Nullable String F;
   private long R;
   private @Nullable a1 h;
   private static int[] y;
   private static final long a = odd.bH(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final long c;
   private static final Object[] d = new Object[9];
   private static final String[] e = new String[9];

   public sQ() {
      long var1 = a ^ 134062902894622L;
      super();
      this.r = new kp((int)b);
      this.t = new gP();
      this.R = c;
   }

   public gP E(String param1, a1 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/sQ.a J
      // 03: ldc2_w 129099437574078
      // 06: lxor
      // 07: lstore 3
      // 08: aload 1
      // 09: aload 0
      // 0a: getfield a/sQ.F Ljava/lang/String;
      // 0d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 10: ifeq 28
      // 13: aload 2
      // 14: aload 0
      // 15: getfield a/sQ.h La/a1;
      // 18: if_acmpeq 55
      // 1b: goto 28
      // 1e: ldc2_w 2904777962795111580
      // 21: lload 3
      // 22: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/sQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: athrow
      // 28: aload 0
      // 29: aload 1
      // 2a: putfield a/sQ.F Ljava/lang/String;
      // 2d: aload 0
      // 2e: getstatic a/sQ.c J
      // 31: putfield a/sQ.R J
      // 34: aload 0
      // 35: aload 1
      // 36: aload 2
      // 37: bipush 2
      // 38: anewarray 4
      // 3b: dup_x1
      // 3c: swap
      // 3d: bipush 1
      // 3e: swap
      // 3f: aastore
      // 40: dup_x1
      // 41: swap
      // 42: bipush 0
      // 43: swap
      // 44: aastore
      // 45: invokevirtual a/sQ.d ([Ljava/lang/Object;)V
      // 48: goto 55
      // 4b: ldc2_w 2904777962795111580
      // 4e: lload 3
      // 4f: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/sQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: getfield a/sQ.t La/gP;
      // 59: areturn
      // try (4 -> 13): 14 a/Pl
      // try (9 -> 40): 41 a/Pl
   }

   public gP K(long param1, a1 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: lload 1
      // 01: aload 0
      // 02: getfield a/sQ.R J
      // 05: lcmp
      // 06: ifne 18
      // 09: aload 3
      // 0a: aload 0
      // 0b: getfield a/sQ.h La/a1;
      // 0e: if_acmpeq 40
      // 11: goto 18
      // 14: invokestatic a/sQ.a (La/Pl;)La/Pl;
      // 17: athrow
      // 18: aload 0
      // 19: lload 1
      // 1a: putfield a/sQ.R J
      // 1d: aload 0
      // 1e: aconst_null
      // 1f: putfield a/sQ.F Ljava/lang/String;
      // 22: aload 0
      // 23: lload 1
      // 24: invokestatic a/v_.X (J)Ljava/lang/String;
      // 27: aload 3
      // 28: bipush 2
      // 29: anewarray 4
      // 2c: dup_x1
      // 2d: swap
      // 2e: bipush 1
      // 2f: swap
      // 30: aastore
      // 31: dup_x1
      // 32: swap
      // 33: bipush 0
      // 34: swap
      // 35: aastore
      // 36: invokevirtual a/sQ.d ([Ljava/lang/Object;)V
      // 39: goto 40
      // 3c: invokestatic a/sQ.a (La/Pl;)La/Pl;
      // 3f: athrow
      // 40: aload 0
      // 41: getfield a/sQ.t La/gP;
      // 44: areturn
      // try (0 -> 9): 10 a/Pl
      // try (5 -> 35): 36 a/Pl
   }

   private void d(Object[] var1) {
      a1 var3 = (a1)var1[1];
      this.r.F((String)var1[0]);
      this.t.b(this.r, var3, Float.POSITIVE_INFINITY);
      this.h = var3;
   }

   public static void g(KN var0, gP var1, float var2, float var3, Is var4) {
      try {
         if (var1.z() > 0) {
            var0.T(var1, var2, var3 - y(new Object[]{var1}), var4);
         }
      } catch (Pl var5) {
         throw a(var5);
      }
   }

   public static void j(KN param0, gP param1, float param2, float param3, Is param4, float param5, float param6, float param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/sQ.a J
      // 03: ldc2_w 34609039650884
      // 06: lxor
      // 07: lstore 8
      // 09: ldc2_w -6938367265215275164
      // 0c: lload 8
      // 0e: invokedynamic Ê (JJ)[I bsm=a/sQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 10
      // 15: aload 1
      // 16: invokevirtual a/gP.z ()I
      // 19: aload 10
      // 1b: ifnonnull 41
      // 1e: ifle 75
      // 21: goto 2f
      // 24: ldc2_w -6938443684516682906
      // 27: lload 8
      // 29: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/sQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: fload 5
      // 31: fconst_0
      // 32: fcmpl
      // 33: goto 41
      // 36: ldc2_w -6938443684516682906
      // 39: lload 8
      // 3b: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/sQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: athrow
      // 41: ifle 75
      // 44: aload 0
      // 45: aload 1
      // 46: fload 2
      // 47: fload 3
      // 48: aload 1
      // 49: bipush 1
      // 4a: anewarray 4
      // 4d: dup_x1
      // 4e: swap
      // 4f: bipush 0
      // 50: swap
      // 51: aastore
      // 52: invokestatic a/sQ.y ([Ljava/lang/Object;)F
      // 55: fsub
      // 56: aload 4
      // 58: fload 6
      // 5a: fload 5
      // 5c: fmul
      // 5d: fload 7
      // 5f: fload 5
      // 61: fmul
      // 62: invokeinterface a/KN.d (La/gP;FFLa/Is;FF)V 7
      // 67: goto 75
      // 6a: ldc2_w -6938443684516682906
      // 6d: lload 8
      // 6f: invokedynamic Ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/sQ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: return
      // try (8 -> 13): 14 a/Pl
      // try (12 -> 21): 22 a/Pl
      // try (26 -> 49): 50 a/Pl
   }

   public static float n(gP var0) {
      return var0.B() - y(new Object[]{var0});
   }

   private static float y(Object[] var0) {
      gP var1 = (gP)var0[0];
      return var1.i() / var1.I() - var1.B();
   }

   public static void I(int[] var0) {
      y = var0;
   }

   public static int[] t() {
      return y;
   }

   static {
      long var10 = a ^ 39568067439784L;
      a();
      if (a<"Ê">(-8981924518545325176L, var10) != null) {
         a<"Ê">(new int[5], -8981819772651890178L, var10);
      }

      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var10 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var7 = 2628337941941728761L;
      byte[] var9 = var5.doFinal(
         new byte[]{
            (byte)(var7 >>> 56),
            (byte)(var7 >>> 48),
            (byte)(var7 >>> 40),
            (byte)(var7 >>> 32),
            (byte)(var7 >>> 24),
            (byte)(var7 >>> 16),
            (byte)(var7 >>> 8),
            (byte)var7
         }
      );
      long var14 = (var9[0] & 255L) << 56
         | (var9[1] & 255L) << 48
         | (var9[2] & 255L) << 40
         | (var9[3] & 255L) << 32
         | (var9[4] & 255L) << 24
         | (var9[5] & 255L) << 16
         | (var9[6] & 255L) << 8
         | var9[7] & 255L;
      byte var10001 = -1;
      b = var14;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var10 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 9061537052052753037L;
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
         case 0 -> 30;
         case 1 -> 23;
         case 2 -> 45;
         case 3 -> 48;
         case 4 -> 55;
         case 5 -> 52;
         case 6 -> 54;
         case 7 -> 63;
         case 8 -> 17;
         case 9 -> 41;
         case 10 -> 39;
         case 11 -> 2;
         case 12 -> 50;
         case 13 -> 11;
         case 14 -> 44;
         case 15 -> 1;
         case 16 -> 13;
         case 17 -> 6;
         case 18 -> 61;
         case 19 -> 29;
         case 20 -> 49;
         case 21 -> 31;
         case 22 -> 57;
         case 23 -> 8;
         case 24 -> 0;
         case 25 -> 43;
         case 26 -> 5;
         case 27 -> 10;
         case 28 -> 37;
         case 29 -> 47;
         case 30 -> 18;
         case 31 -> 22;
         case 32 -> 19;
         case 33 -> 40;
         case 34 -> 27;
         case 35 -> 32;
         case 36 -> 12;
         case 37 -> 20;
         case 38 -> 28;
         case 39 -> 21;
         case 40 -> 46;
         case 41 -> 4;
         case 42 -> 15;
         case 43 -> 53;
         case 44 -> 7;
         case 45 -> 3;
         case 46 -> 24;
         case 47 -> 36;
         case 48 -> 42;
         case 49 -> 16;
         case 50 -> 56;
         case 51 -> 35;
         case 52 -> 34;
         case 53 -> 38;
         case 54 -> 26;
         case 55 -> 51;
         case 56 -> 14;
         case 57 -> 59;
         case 58 -> 62;
         case 59 -> 60;
         case 60 -> 9;
         case 61 -> 58;
         case 62 -> 25;
         default -> 33;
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
      d[0] = "KNI?";
      d[1] = " G";
      d[2] = void.class;
      e[2] = "java/lang/Void";
      d[3] = "\f\u0006";
      d[4] = ".\u0007Nr";
      d[5] = "{c\u007f&{dplni\u001aj{gj3";
      d[6] = "f)\u0016wSN=._\u0018\u00046<3\u0007i]]<%\u0016um\f{-\u0015(\u0006\fm<\t\u0018";
      d[7] = "\u0018C\u0017'i^CD^H+&B]\\s/H\u001eD\u001e$W";
      d[8] = "\u001b46\u00035\u0004@3\u007flJ|A*}Ws\u0012\u001d3?\u0000\u000bE\u0014+z\u0014l\u0001\u001a,~l";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, sQ.class.getClassLoader());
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
            var12 = b(419160957351326L, 0L);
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
            var23 = b(419160957351326L, 0L);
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
            var23 = b(419160957351326L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'm' && var8 != 220 && var8 != 253 && var8 != 228) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 202) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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
         throw new RuntimeException("a/sQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
