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

public class ys {
   private static final long a = odd.Sq(MethodHandles.lookup().lookupClass());
   private static final String b;
   private static final Object[] c = new Object[12];
   private static final String[] d = new String[12];

   public static Gz Q(Gz var0, double var1, double var3, double var5, double var7) {
      return Gz.X(R(var0, var1, var3, var5, var7, new by()));
   }

   public static by R(CNk param0, double param1, double param3, double param5, double param7, by param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ys.a J
      // 03: ldc2_w 63659015867217
      // 06: lxor
      // 07: lstore 10
      // 09: ldc2_w -3868595357853452021
      // 0c: lload 10
      // 0e: invokedynamic á (JJ)I bsm=a/ys.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 12
      // 15: getstatic a/ys.Z Z
      // 18: ifne 45
      // 1b: aload 9
      // 1d: aload 0
      // 1e: if_acmpne 45
      // 21: goto 2f
      // 24: ldc2_w -3868662618431381386
      // 27: lload 10
      // 29: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/ys.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: new java/lang/AssertionError
      // 32: dup
      // 33: getstatic a/ys.b Ljava/lang/String;
      // 36: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 39: athrow
      // 3a: ldc2_w -3868662618431381386
      // 3d: lload 10
      // 3f: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/ys.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: dload 5
      // 47: dconst_1
      // 48: invokestatic java/lang/Math.max (DD)D
      // 4b: dstore 13
      // 4d: dload 7
      // 4f: dconst_1
      // 50: invokestatic java/lang/Math.max (DD)D
      // 53: dstore 15
      // 55: aload 9
      // 57: dconst_1
      // 58: dload 13
      // 5a: ddiv
      // 5b: dconst_0
      // 5c: dconst_0
      // 5d: dconst_0
      // 5e: ldc2_w -1.0
      // 61: dload 15
      // 63: ddiv
      // 64: dconst_1
      // 65: invokevirtual a/by.j (DDDDDD)La/by;
      // 68: aload 0
      // 69: invokevirtual a/by.H (La/CNk;)La/by;
      // 6c: dconst_1
      // 6d: dconst_0
      // 6e: dload 1
      // 6f: dconst_0
      // 70: dconst_1
      // 71: dload 3
      // 72: invokevirtual a/by.s (DDDDDD)La/by;
      // 75: iload 12
      // 77: ifne af
      // 7a: ldc2_w -3868820067503804631
      // 7d: lload 10
      // 7f: invokedynamic á (JJ)Z bsm=a/ys.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: ifeq a4
      // 87: goto 95
      // 8a: ldc2_w -3868662618431381386
      // 8d: lload 10
      // 8f: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/ys.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: bipush 0
      // 96: goto a5
      // 99: ldc2_w -3868662618431381386
      // 9c: lload 10
      // 9e: invokedynamic á (Ljava/lang/Object;JJ)La/Pl; bsm=a/ys.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: bipush 1
      // a5: ldc2_w -3868767563409682400
      // a8: lload 10
      // aa: invokedynamic á (ZJJ)V bsm=a/ys.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: areturn
      // try (8 -> 13): 14 a/Pl
      // try (10 -> 23): 23 a/Pl
      // try (35 -> 62): 63 a/Pl
      // try (58 -> 69): 69 a/Pl
   }

   static {
      a();
      long var0 = a ^ 63742933213136L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal(
         "©¦>Í4\u00103cDÓk\u0094Î\u0002\t\u001a\n0ºÃþ·.ù\u009b\u0083m[Å<ÕUpº¨Y\u0098\u0084\u000fc¢\u0006l]Þ\u001dvûN¯Ú½}Ý¼\u008f".getBytes("ISO-8859-1")
      );
      String var7 = a(var4).intern();
      byte var10001 = -1;
      b = var7;

      label22: {
         try {
            if (!ys.class.desiredAssertionStatus()) {
               var6 = true;
               break label22;
            }
         } catch (Pl var5) {
            throw a(var5);
         }

         var6 = false;
      }

      Z = var6;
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
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 45;
         case 1 -> 30;
         case 2 -> 43;
         case 3 -> 21;
         case 4 -> 25;
         case 5 -> 58;
         case 6 -> 60;
         case 7 -> 63;
         case 8 -> 10;
         case 9 -> 8;
         case 10 -> 40;
         case 11 -> 13;
         case 12 -> 27;
         case 13 -> 55;
         case 14 -> 47;
         case 15 -> 31;
         case 16 -> 23;
         case 17 -> 9;
         case 18 -> 28;
         case 19 -> 42;
         case 20 -> 16;
         case 21 -> 17;
         case 22 -> 26;
         case 23 -> 62;
         case 24 -> 35;
         case 25 -> 22;
         case 26 -> 59;
         case 27 -> 53;
         case 28 -> 5;
         case 29 -> 48;
         case 30 -> 7;
         case 31 -> 41;
         case 32 -> 54;
         case 33 -> 39;
         case 34 -> 15;
         case 35 -> 34;
         case 36 -> 46;
         case 37 -> 51;
         case 38 -> 24;
         case 39 -> 6;
         case 40 -> 50;
         case 41 -> 3;
         case 42 -> 2;
         case 43 -> 44;
         case 44 -> 18;
         case 45 -> 56;
         case 46 -> 57;
         case 47 -> 36;
         case 48 -> 32;
         case 49 -> 11;
         case 50 -> 12;
         case 51 -> 19;
         case 52 -> 37;
         case 53 -> 49;
         case 54 -> 4;
         case 55 -> 52;
         case 56 -> 61;
         case 57 -> 33;
         case 58 -> 29;
         case 59 -> 1;
         case 60 -> 0;
         case 61 -> 38;
         case 62 -> 20;
         default -> 14;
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
      c[0] = "#{sV";
      c[1] = boolean.class;
      d[1] = "java/lang/Boolean";
      c[2] = void.class;
      d[2] = "java/lang/Void";
      c[3] = "5^`d";
      c[4] = "%\u0010\u0019c";
      c[5] = "\u001d\u0006$5";
      c[6] = int.class;
      d[6] = "java/lang/Integer";
      c[7] = "\u000e\u0004\u0019Rip\u0005\u000b\b\u001d\b~\u000e\u0000\fG";
      c[8] = "ROgfRZYD{^c4Q\f=?I^\u0001\\b1*";
      c[9] = ";)CB]\u00000\"_z]n8j\u0019\u001bF\u0004h:F\u0015%Wy3O\u001cN\rx6Vz";
      c[10] = "V_\u000e~ \\\tZ]xYYl\u0005Z-3_\f\\\u0000#f0W\u0003Xx6P\u000eYV-Y";
      c[11] = "(?\u007f\"<Bj#y0MK\u0013e$3=F}8?&)-";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, ys.class.getClassLoader());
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
            var12 = b(510485360686657L, 0L);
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
            var23 = b(510485360686657L, 0L);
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
            var23 = b(510485360686657L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 237 && var8 != 'r' && var8 != 'x' && var8 != 228) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 225) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'r') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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
         throw new RuntimeException("a/ys" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
