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

public abstract sealed class LN extends HQ permits L0, LJ {
   private static final long d = odd.JY(MethodHandles.lookup().lookupClass());
   private static final Object[] f = new Object[11];
   private static final String[] g = new String[11];

   LN(yT var1) {
      super(var1);
   }

   public abstract float j();

   static float W(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Float
      // 07: invokevirtual java/lang/Float.floatValue ()F
      // 0a: fstore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 2
      // 15: pop
      // 16: getstatic a/LN.d J
      // 19: lload 2
      // 1a: lxor
      // 1b: lstore 2
      // 1c: ldc2_w -5789146635133663400
      // 1f: lload 2
      // 20: invokedynamic õ (JJ)Z bsm=a/LN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: istore 4
      // 27: fload 1
      // 28: iload 4
      // 2a: ifne 4d
      // 2d: fconst_0
      // 2e: fcmpl
      // 2f: ifne 50
      // 32: goto 3f
      // 35: ldc2_w -5788350461747041368
      // 38: lload 2
      // 39: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: fconst_0
      // 40: goto 4d
      // 43: ldc2_w -5788350461747041368
      // 46: lload 2
      // 47: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: goto 51
      // 50: fload 1
      // 51: freturn
      // try (22 -> 28): 29 java/lang/IllegalArgumentException
      // try (25 -> 34): 35 java/lang/IllegalArgumentException
   }

   static float H(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Float
      // 11: invokevirtual java/lang/Float.floatValue ()F
      // 14: fstore 3
      // 15: pop
      // 16: getstatic a/LN.d J
      // 19: lload 1
      // 1a: lxor
      // 1b: lstore 1
      // 1c: lload 1
      // 1d: dup2
      // 1e: ldc2_w 135188689047733
      // 21: lxor
      // 22: lstore 4
      // 24: pop2
      // 25: ldc2_w 7200545645607688894
      // 28: lload 1
      // 29: invokedynamic õ (JJ)Z bsm=a/LN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: istore 6
      // 30: fload 3
      // 31: iload 6
      // 33: ifeq 7f
      // 36: invokestatic java/lang/Float.isFinite (F)Z
      // 39: ifne 5e
      // 3c: goto 49
      // 3f: ldc2_w 7200654393724348398
      // 42: lload 1
      // 43: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: new java/lang/IllegalArgumentException
      // 4c: dup
      // 4d: fload 3
      // 4e: pop
      // 4f: aconst_null
      // 50: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 53: athrow
      // 54: ldc2_w 7200654393724348398
      // 57: lload 1
      // 58: invokedynamic õ (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/LN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: lload 4
      // 60: fload 3
      // 61: bipush 2
      // 62: anewarray 75
      // 65: dup_x1
      // 66: swap
      // 67: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 6a: bipush 1
      // 6b: swap
      // 6c: aastore
      // 6d: dup_x2
      // 6e: dup_x2
      // 6f: pop
      // 70: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 73: bipush 0
      // 74: swap
      // 75: aastore
      // 76: ldc2_w 7200424950675414946
      // 79: lload 1
      // 7a: invokedynamic õ (Ljava/lang/Object;JJ)F bsm=a/LN.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: freturn
      // try (28 -> 33): 34 java/lang/IllegalArgumentException
      // try (31 -> 45): 45 java/lang/IllegalArgumentException
   }

   static {
      b();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 57;
         case 1 -> 46;
         case 2 -> 54;
         case 3 -> 40;
         case 4 -> 4;
         case 5 -> 49;
         case 6 -> 9;
         case 7 -> 10;
         case 8 -> 60;
         case 9 -> 15;
         case 10 -> 17;
         case 11 -> 14;
         case 12 -> 29;
         case 13 -> 18;
         case 14 -> 50;
         case 15 -> 19;
         case 16 -> 20;
         case 17 -> 61;
         case 18 -> 27;
         case 19 -> 62;
         case 20 -> 53;
         case 21 -> 5;
         case 22 -> 6;
         case 23 -> 28;
         case 24 -> 2;
         case 25 -> 3;
         case 26 -> 33;
         case 27 -> 16;
         case 28 -> 13;
         case 29 -> 30;
         case 30 -> 55;
         case 31 -> 35;
         case 32 -> 51;
         case 33 -> 23;
         case 34 -> 0;
         case 35 -> 41;
         case 36 -> 37;
         case 37 -> 8;
         case 38 -> 44;
         case 39 -> 32;
         case 40 -> 38;
         case 41 -> 36;
         case 42 -> 48;
         case 43 -> 42;
         case 44 -> 31;
         case 45 -> 59;
         case 46 -> 22;
         case 47 -> 12;
         case 48 -> 26;
         case 49 -> 1;
         case 50 -> 24;
         case 51 -> 39;
         case 52 -> 11;
         case 53 -> 25;
         case 54 -> 52;
         case 55 -> 7;
         case 56 -> 45;
         case 57 -> 21;
         case 58 -> 34;
         case 59 -> 56;
         case 60 -> 47;
         case 61 -> 43;
         case 62 -> 58;
         default -> 63;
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

   private static void b() {
      f[0] = "^96H";
      f[1] = "\u0007:p,\u007f\u0005r\u001a{#nJ\u0013\u0014p(j\u0010g";
      f[2] = float.class;
      g[2] = "java/lang/Float";
      f[3] = "Hyc\u0001trCvrN\u0013rN}r\u00016_P\u007f`\r?pV]m\u0003?nVqz\u000e";
      f[4] = "JW`N";
      f[5] = boolean.class;
      g[5] = "java/lang/Boolean";
      f[6] = "ov\u001b^c*dy\n\u0011\u0002$or\u000eK";
      f[7] = "\u001c\u001fn(cHE\u00138h\u0011W&Y\u007fkn\\\u0016\u000fzvr1";
      f[8] = "\\\rcU%O\u0005\u00015\u0015W[fKr\u0016([V\u001dw\u000b46";
      f[9] = "Ir\u001d/$_Yc\u0012\u001e\n:\u001c>\u0018%dK\u001c9[rU\u0003Y=_.j\u0005Nd\u001c\u001e";
      f[10] = "R\u001b\"\u0002%8B\n-3=]\u0004YpRe#X\u000eb\u000eTg\u000e\u0004|\u0002*;Y\u0016 3";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, LN.class.getClassLoader());
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = d(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            f[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(481608190559233L, 0L);
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = d(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = g[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = c(var23, var10, var15, var13, var14);
         if (var26 != null) {
            f[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(481608190559233L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = d(var27[var18], var10, var15, var13, var14);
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
            var23 = f(481608190559233L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'U' && var8 != 248 && var8 != 255 && var8 != 'r') {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 245) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)f[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/LN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
