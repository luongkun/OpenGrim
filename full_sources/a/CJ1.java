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

public class CJ1 {
   private static boolean o;
   private static final long a = odd.up(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[8];
   private static final String[] d = new String[8];

   public static int t(DB param0, mz param1, mz param2, int param3, boolean param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/CJ1.a J
      // 03: ldc2_w 10508070687912
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 8373098284825132164
      // 0c: lload 5
      // 0e: invokedynamic U (JJ)Z bsm=a/CJ1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: invokestatic a/GH.E ()La/GH;
      // 16: astore 8
      // 18: istore 7
      // 1a: aload 8
      // 1c: aload 0
      // 1d: invokevirtual a/DB.uM ()La/eT;
      // 20: invokevirtual a/GH.m (La/eT;)La/GH;
      // 23: aload 0
      // 24: invokevirtual a/DB.il ()La/mz;
      // 27: invokevirtual a/GH.f (La/mz;)La/GH;
      // 2a: aload 1
      // 2b: invokevirtual a/GH.f (La/mz;)La/GH;
      // 2e: aload 2
      // 2f: invokevirtual a/GH.f (La/mz;)La/GH;
      // 32: iload 4
      // 34: invokevirtual a/GH.N (Z)La/GH;
      // 37: iload 3
      // 38: i2d
      // 39: invokevirtual a/GH.r (D)La/GH;
      // 3c: pop
      // 3d: aload 8
      // 3f: invokevirtual a/GH.K ()Ljava/lang/foreign/MemorySegment;
      // 42: invokestatic a/vI.n (Ljava/lang/foreign/MemorySegment;)I
      // 45: istore 9
      // 47: iload 9
      // 49: iload 7
      // 4b: ifne 78
      // 4e: getstatic a/CJ1.b J
      // 51: l2i
      // 52: if_icmpne 7b
      // 55: goto 63
      // 58: ldc2_w 8373291492969846673
      // 5b: lload 5
      // 5d: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJ1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: aload 8
      // 65: iload 9
      // 67: invokevirtual a/GH.I (I)I
      // 6a: goto 78
      // 6d: ldc2_w 8373291492969846673
      // 70: lload 5
      // 72: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJ1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: goto 7d
      // 7b: iload 9
      // 7d: istore 10
      // 7f: aload 8
      // 81: iload 7
      // 83: ifne 99
      // 86: ifnull 9c
      // 89: goto 97
      // 8c: ldc2_w 8373291492969846673
      // 8f: lload 5
      // 91: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJ1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: aload 8
      // 99: invokevirtual a/GH.close ()V
      // 9c: iload 10
      // 9e: ireturn
      // 9f: astore 9
      // a1: iload 7
      // a3: ifne be
      // a6: aload 8
      // a8: ifnull ca
      // ab: goto b9
      // ae: ldc2_w 8373291492969846673
      // b1: lload 5
      // b3: invokedynamic U (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=a/CJ1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: athrow
      // b9: aload 8
      // bb: invokevirtual a/GH.close ()V
      // be: goto ca
      // c1: astore 10
      // c3: aload 9
      // c5: aload 10
      // c7: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // ca: aload 9
      // cc: athrow
      // try (34 -> 45): 46 java/lang/Throwable
      // try (31 -> 37): 38 java/lang/Throwable
      // try (10 -> 53): 66 java/lang/Throwable
      // try (67 -> 71): 72 java/lang/Throwable
      // try (53 -> 57): 58 java/lang/Throwable
      // try (76 -> 78): 79 java/lang/Throwable
   }

   public static void G(boolean var0) {
      o = var0;
   }

   public static boolean g() {
      return o;
   }

   public static boolean w() {
      boolean var0 = g();
      return !var0;
   }

   static {
      long var5 = a ^ 109588462214594L;
      a();
      if (a<"U">(-191030652963801618L, var5)) {
         a<"U">(true, -190903730233056807L, var5);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 3891674639473702995L;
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
      long var7 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static Throwable a(Throwable var0) {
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
         case 0 -> 20;
         case 1 -> 2;
         case 2 -> 36;
         case 3 -> 47;
         case 4 -> 56;
         case 5 -> 9;
         case 6 -> 1;
         case 7 -> 41;
         case 8 -> 33;
         case 9 -> 21;
         case 10 -> 39;
         case 11 -> 28;
         case 12 -> 6;
         case 13 -> 31;
         case 14 -> 58;
         case 15 -> 25;
         case 16 -> 48;
         case 17 -> 23;
         case 18 -> 24;
         case 19 -> 30;
         case 20 -> 34;
         case 21 -> 7;
         case 22 -> 5;
         case 23 -> 63;
         case 24 -> 49;
         case 25 -> 32;
         case 26 -> 37;
         case 27 -> 0;
         case 28 -> 59;
         case 29 -> 42;
         case 30 -> 52;
         case 31 -> 57;
         case 32 -> 40;
         case 33 -> 14;
         case 34 -> 60;
         case 35 -> 18;
         case 36 -> 22;
         case 37 -> 46;
         case 38 -> 27;
         case 39 -> 45;
         case 40 -> 43;
         case 41 -> 61;
         case 42 -> 50;
         case 43 -> 8;
         case 44 -> 15;
         case 45 -> 26;
         case 46 -> 10;
         case 47 -> 51;
         case 48 -> 29;
         case 49 -> 35;
         case 50 -> 62;
         case 51 -> 4;
         case 52 -> 17;
         case 53 -> 16;
         case 54 -> 13;
         case 55 -> 55;
         case 56 -> 12;
         case 57 -> 53;
         case 58 -> 11;
         case 59 -> 44;
         case 60 -> 19;
         case 61 -> 38;
         case 62 -> 54;
         default -> 3;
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
      c[0] = "`\u0018\u0018yH";
      c[1] = boolean.class;
      d[1] = "java/lang/Boolean";
      c[2] = "?X\rQ\u0015m4W\u001c\u001eoi'V\fQYm0";
      c[3] = void.class;
      d[3] = "java/lang/Void";
      c[4] = "qQo\n6Wz^~EWYqUz\u001f";
      c[5] = "c\u0001#7 \u00167T#\u000e5\u007f.\u000f14;D7\u001f$\u000e";
      c[6] = "ErihGp\u0011'iQT\u0019Myhh\u0000!\u001bp,(= \u0013c,l\u0005v\u001a'lQ";
      c[7] = "h:.\u0019\t\"<o. <K%4<\u001a\u0012p<$) I$?2?BI&90R";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, CJ1.class.getClassLoader());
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
            var12 = b(345996834466165L, 0L);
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
            var23 = b(345996834466165L, 0L);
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
            var23 = b(345996834466165L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'c' && var8 != 226 && var8 != 225 && var8 != 'R') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'c') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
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
         throw new RuntimeException("a/CJ1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
