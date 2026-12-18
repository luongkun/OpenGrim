package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum b9 {
   public static final int G;
   public static final int w;
   private static final long a = odd.Dp(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   public static void M(ByteBuffer param0, em param1, int param2, cI param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/b9.a J
      // 03: ldc2_w 26072018410008
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: aload 1
      // 0b: iload 2
      // 0c: invokevirtual a/em.r (I)D
      // 0f: d2f
      // 10: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 13: pop
      // 14: aload 0
      // 15: aload 1
      // 16: iload 2
      // 17: invokevirtual a/em.H (I)D
      // 1a: d2f
      // 1b: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 1e: pop
      // 1f: ldc2_w 8713022214192445761
      // 22: lload 4
      // 24: invokedynamic B (JJ)[La/AY; bsm=a/b9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: aload 0
      // 2a: aload 1
      // 2b: iload 2
      // 2c: invokevirtual a/em.W (I)D
      // 2f: d2f
      // 30: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 33: pop
      // 34: aload 0
      // 35: aload 1
      // 36: iload 2
      // 37: invokevirtual a/em.u (I)D
      // 3a: aload 3
      // 3b: invokevirtual a/cI.Cf ()D
      // 3e: dsub
      // 3f: d2f
      // 40: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 43: pop
      // 44: aload 0
      // 45: aload 1
      // 46: iload 2
      // 47: invokevirtual a/em.s (I)D
      // 4a: d2f
      // 4b: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 4e: pop
      // 4f: aload 0
      // 50: aload 1
      // 51: iload 2
      // 52: invokevirtual a/em.V (I)D
      // 55: d2f
      // 56: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 59: pop
      // 5a: aload 0
      // 5b: aload 1
      // 5c: iload 2
      // 5d: invokevirtual a/em.J (I)D
      // 60: d2f
      // 61: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 64: pop
      // 65: aload 0
      // 66: aload 1
      // 67: iload 2
      // 68: invokevirtual a/em.z (I)D
      // 6b: aload 3
      // 6c: invokevirtual a/cI.CF ()D
      // 6f: dsub
      // 70: d2f
      // 71: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 74: pop
      // 75: astore 6
      // 77: aload 0
      // 78: aload 1
      // 79: iload 2
      // 7a: invokevirtual a/em.m (I)D
      // 7d: d2f
      // 7e: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 81: pop
      // 82: aload 0
      // 83: aload 1
      // 84: iload 2
      // 85: invokevirtual a/em.v (I)D
      // 88: d2f
      // 89: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 8c: pop
      // 8d: aload 0
      // 8e: aload 1
      // 8f: iload 2
      // 90: invokevirtual a/em.C (I)D
      // 93: d2f
      // 94: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // 97: pop
      // 98: aload 0
      // 99: aload 1
      // 9a: iload 2
      // 9b: invokevirtual a/em.Z (I)D
      // 9e: aload 3
      // 9f: invokevirtual a/cI.CV ()D
      // a2: dsub
      // a3: d2f
      // a4: invokevirtual java/nio/ByteBuffer.putFloat (F)Ljava/nio/ByteBuffer;
      // a7: pop
      // a8: aload 6
      // aa: ifnonnull e2
      // ad: ldc2_w 8712934161482539688
      // b0: lload 4
      // b2: invokedynamic B (JJ)Z bsm=a/b9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: ifeq d7
      // ba: goto c8
      // bd: ldc2_w 8712859961395850333
      // c0: lload 4
      // c2: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/b9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: athrow
      // c8: bipush 0
      // c9: goto d8
      // cc: ldc2_w 8712859961395850333
      // cf: lload 4
      // d1: invokedynamic B (Ljava/lang/Object;JJ)La/Pl; bsm=a/b9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: athrow
      // d7: bipush 1
      // d8: ldc2_w 8712818567521325339
      // db: lload 4
      // dd: invokedynamic B (ZJJ)V bsm=a/b9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: return
      // try (70 -> 107): 108 a/Pl
      // try (103 -> 114): 114 a/Pl
   }

   public static void c(ByteBuffer var0, em var1, int var2) {
      var0.put(J(new Object[]{var1.B(var2)}));
      var0.put(J(new Object[]{var1.k(var2)}));
      var0.put(J(new Object[]{var1.K(var2)}));
      var0.put(J(new Object[]{var1.R(var2)}));
   }

   public static void U(ByteBuffer var0, em var1, int var2) {
      var0.putFloat(var1.O(var2));
      var0.putFloat(var1.u(var2));
      var0.putFloat(var1.G(var2));
      var0.putFloat(var1.o(var2));
   }

   private static byte J(Object[] var0) {
      double var1 = (Double)var0[0];
      return (byte)Math.round(Math.clamp(var1, 0.0, 1.0) * 255.0);
   }

   static {
      a();
      long var1 = a ^ 49911827448847L;
      Cipher var3;
      Cipher var10000 = var3 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var4 = 1; var4 < 8; var4++) {
         var10003[var4] = (byte)(var1 << var4 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[2];
      int var6 = 0;
      String var7 = "\u0004¬k\u0096þ<¬\u00ad:Üú\u007f'#¢!";
      int var8 = "\u0004¬k\u0096þ<¬\u00ad:Üú\u007f'#¢!".length();
      byte var5 = 0;

      do {
         int var10001 = var5;
         var5 += 8;
         byte[] var9 = var7.substring(var10001, var5).getBytes("ISO-8859-1");
         var10001 = var6++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte[] var12 = var3.doFinal(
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var0[var10001] = var10004;
      } while (var5 < var8);

      w = (int)var0[1];
      G = (int)var0[0];
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 45;
         case 1 -> 63;
         case 2 -> 8;
         case 3 -> 44;
         case 4 -> 23;
         case 5 -> 19;
         case 6 -> 47;
         case 7 -> 26;
         case 8 -> 46;
         case 9 -> 42;
         case 10 -> 10;
         case 11 -> 40;
         case 12 -> 60;
         case 13 -> 15;
         case 14 -> 48;
         case 15 -> 14;
         case 16 -> 38;
         case 17 -> 17;
         case 18 -> 55;
         case 19 -> 29;
         case 20 -> 30;
         case 21 -> 31;
         case 22 -> 1;
         case 23 -> 2;
         case 24 -> 56;
         case 25 -> 28;
         case 26 -> 61;
         case 27 -> 4;
         case 28 -> 43;
         case 29 -> 20;
         case 30 -> 41;
         case 31 -> 13;
         case 32 -> 5;
         case 33 -> 3;
         case 34 -> 49;
         case 35 -> 0;
         case 36 -> 36;
         case 37 -> 25;
         case 38 -> 22;
         case 39 -> 51;
         case 40 -> 32;
         case 41 -> 16;
         case 42 -> 11;
         case 43 -> 57;
         case 44 -> 58;
         case 45 -> 18;
         case 46 -> 59;
         case 47 -> 21;
         case 48 -> 35;
         case 49 -> 39;
         case 50 -> 33;
         case 51 -> 7;
         case 52 -> 9;
         case 53 -> 62;
         case 54 -> 50;
         case 55 -> 24;
         case 56 -> 53;
         case 57 -> 54;
         case 58 -> 12;
         case 59 -> 27;
         case 60 -> 52;
         case 61 -> 6;
         case 62 -> 34;
         default -> 37;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      b[0] = "/\u0011$Q";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "\u001eR=x";
      b[4] = "\u0010 K4T\tp";
      b[5] = "oF\\\u0007";
      b[6] = "0uY=";
      b[7] = "\r6y \u001b@\u00069hozN\r2l5";
      b[8] = "*J/6!I*\u0002k|\u001eC\u0011\u000ewge\u0010o\u000eoap*-Pt}$T-Hrh\u001e";
      b[9] = "A QBC)F~J?ZBA{SG\u001cyE'@E\"{\n<@ZF/\u0003!F?";
      b[10] = "/\u0012jc\u0015\u0012{\u0015afvw\u0015P,3\u0014M+Z:3\b,";
      b[11] = "\u0005mY.BT\u00023BSC?\u00056[+\u001d\u0004\u0001jH)#";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, b9.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  b[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(519831035900894L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(519831035900894L, 0L);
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
                  b[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(519831035900894L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 194 && var8 != 225 && var8 != 222) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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
         throw new RuntimeException("a/b9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
