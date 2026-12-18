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

public enum pw {
   p,
   D,
   R,
   J,
   t,
   N;

   private final String I;
   private static final long a = odd.qd(MethodHandles.lookup().lookupClass());
   private static final long b;
   private static final Object[] c = new Object[7];
   private static final String[] d = new String[7];

   pw(String var3) {
      this.I = var3;
   }

   bk M(Object[] var1) {
      long var3 = (Long)var1[0];
      LU var2 = (LU)var1[1];
      var3 = a ^ var3;

      try {
         switch (this) {
            case p:
               return var2.G();
            case D:
               return var2.M();
            case R:
               return var2.r();
            case J:
               return var2.F();
            case t:
               return var2.C();
            case N:
               return var2.P();
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var5) {
         throw a<"j">(var5, 1446453652478462014L, var3);
      }
   }

   static pw U(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic a/pw.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: ldc2_w 5341347561757716333
      // 15: lload 1
      // 16: invokedynamic j (JJ)I bsm=a/pw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: invokestatic a/pw.values ()[La/pw;
      // 1e: astore 5
      // 20: istore 4
      // 22: aload 5
      // 24: arraylength
      // 25: istore 6
      // 27: bipush 0
      // 28: istore 7
      // 2a: iload 7
      // 2c: iload 6
      // 2e: if_icmpge 73
      // 31: aload 5
      // 33: iload 7
      // 35: aaload
      // 36: astore 8
      // 38: iload 4
      // 3a: lload 1
      // 3b: lconst_1
      // 3c: lcmp
      // 3d: ifle 70
      // 40: ifeq 6e
      // 43: aload 8
      // 45: getfield a/pw.I Ljava/lang/String;
      // 48: aload 0
      // 49: bipush 1
      // 4a: aaload
      // 4b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 4e: ifeq 6b
      // 51: goto 5e
      // 54: ldc2_w 5341410658603947532
      // 57: lload 1
      // 58: invokedynamic j (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 8
      // 60: areturn
      // 61: ldc2_w 5341410658603947532
      // 64: lload 1
      // 65: invokedynamic j (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=a/pw.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: iinc 7 1
      // 6e: iload 4
      // 70: ifne 2a
      // 73: aconst_null
      // 74: areturn
      // try (30 -> 43): 44 java/lang/MatchException
      // try (36 -> 50): 50 java/lang/MatchException
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 66574035586101L;
      long var16 = var14 ^ 82408146867121L;
      a();
      Cipher var6;
      Cipher var10000 = var6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var7 = 1; var7 < 8; var7++) {
         var10003[var7] = (byte)(var14 << var7 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var5 = new String[12];
      int var11 = 0;
      String var10 = "\u009c~Yj5R\u0082\u008c4-\tB£v¾\"\b\u0003|ýÝ_£\u008f§\u0010wØxéc\u009abÔÄ-@·\\T)V\u0010^\r\u0082í\u000e\u0084¢WÓöx©A\u0093ã§\u0010\u008f\u001b±\u001f³È\u0091\u0000\u0018ÒÛ=\u009e\u0013Ôì\bê<qxrÏ¯è\b9¢ØîD_\u008bá\bõ\u009a`¥)ôjö\bxfübÐs'¸\b¡y_GY\u0013\u0084ð";
      int var12 = "\u009c~Yj5R\u0082\u008c4-\tB£v¾\"\b\u0003|ýÝ_£\u008f§\u0010wØxéc\u009abÔÄ-@·\\T)V\u0010^\r\u0082í\u000e\u0084¢WÓöx©A\u0093ã§\u0010\u008f\u001b±\u001f³È\u0091\u0000\u0018ÒÛ=\u009e\u0013Ôì\bê<qxrÏ¯è\b9¢ØîD_\u008bá\bõ\u009a`¥)ôjö\bxfübÐs'¸\b¡y_GY\u0013\u0084ð"
         .length();
      char var9 = 16;
      int var19 = -1;

      label37:
      while (true) {
         String var20 = var10.substring(++var19, var19 + var9);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var6.doFinal(var20.getBytes("ISO-8859-1"));
            String var28 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var5[var11++] = var28;
                  if ((var19 += var9) >= var12) {
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -7007905252891779420L;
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
                     long var32 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     b = var32;
                     p = new pw(var5[9]);
                     D = new pw(var5[5]);
                     R = new pw(var5[2]);
                     J = new pw(var5[6]);
                     t = new pw(var5[11]);
                     N = new pw(var5[1]);
                     return;
                  }

                  var9 = var10.charAt(var19);
                  break;
               default:
                  var5[var11++] = var28;
                  if ((var19 += var9) < var12) {
                     var9 = var10.charAt(var19);
                     continue label37;
                  }

                  var10 = ".Íi\u0002\u0087wÅ\u0088J(>Uê;8Q\u0010U2\u0013ÕØµñÇ$¯ \u0016\u000eø?\u0007";
                  var12 = ".Íi\u0002\u0087wÅ\u0088J(>Uê;8Q\u0010U2\u0013ÕØµñÇ$¯ \u0016\u000eø?\u0007".length();
                  var9 = 16;
                  var19 = -1;
            }

            var20 = var10.substring(++var19, var19 + var9);
            var10001 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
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
         case 0 -> 18;
         case 1 -> 47;
         case 2 -> 37;
         case 3 -> 12;
         case 4 -> 33;
         case 5 -> 4;
         case 6 -> 59;
         case 7 -> 35;
         case 8 -> 50;
         case 9 -> 8;
         case 10 -> 38;
         case 11 -> 22;
         case 12 -> 5;
         case 13 -> 13;
         case 14 -> 41;
         case 15 -> 9;
         case 16 -> 27;
         case 17 -> 60;
         case 18 -> 55;
         case 19 -> 52;
         case 20 -> 57;
         case 21 -> 36;
         case 22 -> 30;
         case 23 -> 17;
         case 24 -> 32;
         case 25 -> 63;
         case 26 -> 40;
         case 27 -> 2;
         case 28 -> 11;
         case 29 -> 62;
         case 30 -> 23;
         case 31 -> 34;
         case 32 -> 6;
         case 33 -> 19;
         case 34 -> 49;
         case 35 -> 10;
         case 36 -> 26;
         case 37 -> 58;
         case 38 -> 45;
         case 39 -> 43;
         case 40 -> 15;
         case 41 -> 44;
         case 42 -> 53;
         case 43 -> 16;
         case 44 -> 1;
         case 45 -> 42;
         case 46 -> 51;
         case 47 -> 48;
         case 48 -> 29;
         case 49 -> 21;
         case 50 -> 54;
         case 51 -> 46;
         case 52 -> 24;
         case 53 -> 61;
         case 54 -> 7;
         case 55 -> 14;
         case 56 -> 56;
         case 57 -> 31;
         case 58 -> 25;
         case 59 -> 39;
         case 60 -> 20;
         case 61 -> 0;
         case 62 -> 3;
         default -> 28;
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
      c[0] = "\u001aWW\u007f";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = "Y\u001c\tb";
      c[3] = "2\u001a\u001b5 \u00139\u0015\nzC\u001e,\u0018\u0005\u0011v\u001c=\u000b\u0019=a\u0011";
      c[4] = "U\u0007\u0018_\u0019\u0016^\b\t\u0010x\u0018U\u0003\rJ";
      c[5] = "\u0018}][T\u0017\u0004*\r#s,Bx\u001eIXL\u0000(\u0005\\*";
      c[6] = "eV>\\\u001cjc\u001fj] |\\\u0015dEZ~?Be]\u0010\u0015fM}DKv1Le\u000e ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, pw.class.getClassLoader());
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
            var12 = b(320548510643372L, 0L);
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
            var23 = b(320548510643372L, 0L);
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
            var23 = b(320548510643372L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != '$' && var8 != 254 && var8 != 241 && var8 != 200) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'j') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == '$') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 241) {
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
         throw new RuntimeException("a/pw" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
