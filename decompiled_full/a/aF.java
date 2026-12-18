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

public non-sealed class aF implements yj {
   private static final double U = 7.5625;
   private static final double R = 2.75;
   private static final long b = odd.LN(MethodHandles.lookup().lookupClass());
   private static final Object[] e = new Object[17];
   private static final String[] f = new String[17];

   @Override
   public double m(double var1) {
      long var3 = b ^ 55206379551792L;
      return 1.0 - b<"G">(this, 1.0 - var1, -3143994857809192544L, var3);
   }

   @Override
   public double r(double var1) {
      long var3 = b ^ 134224277941300L;
      return b<"G">(this, 1.0 - var1, -8908887799411025673L, var3);
   }

   @Override
   public double J(double var1) {
      long var3 = b ^ 62663107197126L;
      long var5 = var3 ^ 105780431741859L;
      Object[] var10003 = new Object[]{null, var1};
      var10003[0] = var5;
      CFW var7 = b<"ê">(var10003, 1201977110206497370L, var3);
      double var8 = var1 - b<"Þ">(var7, 1202376087148729060L, var3);
      return 7.5625 * var8 * var8 + b<"Þ">(var7, 1202455309522929652L, var3);
   }

   @Override
   public double o(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/aF.b J
      // 03: ldc2_w 86538731284700
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 24729740522425
      // 0d: lxor
      // 0e: lstore 5
      // 10: pop2
      // 11: ldc2_w -4560731864144656088
      // 14: lload 3
      // 15: invokedynamic ê (JJ)I bsm=a/aF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: lload 5
      // 1c: dload 1
      // 1d: bipush 2
      // 1e: anewarray 4
      // 21: dup_x2
      // 22: dup_x2
      // 23: pop
      // 24: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 27: bipush 1
      // 28: swap
      // 29: aastore
      // 2a: dup_x2
      // 2b: dup_x2
      // 2c: pop
      // 2d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30: bipush 0
      // 31: swap
      // 32: aastore
      // 33: ldc2_w -4560965989412728256
      // 36: lload 3
      // 37: invokedynamic ê (Ljava/lang/Object;JJ)La/CFW; bsm=a/aF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: astore 8
      // 3e: istore 7
      // 40: aload 8
      // 42: ldc2_w -4560936877499614597
      // 45: lload 3
      // 46: invokedynamic w (JJ)La/CFW; bsm=a/aF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: if_acmpeq 8b
      // 4e: dload 1
      // 4f: iload 7
      // 51: ifeq 9c
      // 54: goto 61
      // 57: ldc2_w -4560752283229465323
      // 5a: lload 3
      // 5b: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/aF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 8
      // 63: ldc2_w -4560849999187422184
      // 66: lload 3
      // 67: invokedynamic Þ (Ljava/lang/Object;JJ)D bsm=a/aF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: dcmpl
      // 6d: ifne 8b
      // 70: goto 7d
      // 73: ldc2_w -4560752283229465323
      // 76: lload 3
      // 77: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/aF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: ldc2_w NaN
      // 80: dreturn
      // 81: ldc2_w -4560752283229465323
      // 84: lload 3
      // 85: invokedynamic ê (Ljava/lang/Object;JJ)La/Pl; bsm=a/aF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: athrow
      // 8b: ldc2_w 15.125
      // 8e: dload 1
      // 8f: aload 8
      // 91: ldc2_w -4560522549304999170
      // 94: lload 3
      // 95: invokedynamic Þ (Ljava/lang/Object;JJ)D bsm=a/aF.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: dsub
      // 9b: dmul
      // 9c: dreturn
      // try (36 -> 44): 45 a/Pl
      // try (41 -> 55): 56 a/Pl
      // try (49 -> 62): 62 a/Pl
   }

   static {
      b();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 54;
         case 1 -> 42;
         case 2 -> 49;
         case 3 -> 48;
         case 4 -> 31;
         case 5 -> 0;
         case 6 -> 45;
         case 7 -> 32;
         case 8 -> 55;
         case 9 -> 23;
         case 10 -> 35;
         case 11 -> 10;
         case 12 -> 53;
         case 13 -> 9;
         case 14 -> 26;
         case 15 -> 38;
         case 16 -> 41;
         case 17 -> 27;
         case 18 -> 18;
         case 19 -> 56;
         case 20 -> 11;
         case 21 -> 43;
         case 22 -> 50;
         case 23 -> 46;
         case 24 -> 1;
         case 25 -> 40;
         case 26 -> 5;
         case 27 -> 29;
         case 28 -> 25;
         case 29 -> 58;
         case 30 -> 21;
         case 31 -> 63;
         case 32 -> 12;
         case 33 -> 19;
         case 34 -> 34;
         case 35 -> 13;
         case 36 -> 60;
         case 37 -> 59;
         case 38 -> 52;
         case 39 -> 30;
         case 40 -> 8;
         case 41 -> 14;
         case 42 -> 61;
         case 43 -> 15;
         case 44 -> 62;
         case 45 -> 37;
         case 46 -> 57;
         case 47 -> 3;
         case 48 -> 6;
         case 49 -> 2;
         case 50 -> 20;
         case 51 -> 7;
         case 52 -> 36;
         case 53 -> 33;
         case 54 -> 28;
         case 55 -> 47;
         case 56 -> 24;
         case 57 -> 44;
         case 58 -> 17;
         case 59 -> 4;
         case 60 -> 51;
         case 61 -> 16;
         case 62 -> 39;
         default -> 22;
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

   private static void b() {
      e[0] = "J\td\u000b";
      e[1] = "`\u001d',";
      e[2] = "=>x-n";
      e[3] = double.class;
      f[3] = "java/lang/Double";
      e[4] = "\u0018.]\r\u0004Om\u000eV\u0002\u0015\u0000\f\u0000]\t\u0011Zx";
      e[5] = "\u000b\u0003y\b";
      e[6] = int.class;
      f[6] = "java/lang/Integer";
      e[7] = "F/\u0018\nE=M \tE$3F+\r\u001f";
      e[8] = "0\u0015\u001f|\u0001?i\b\u0016j}(\t@\u0019g\u0000%p\u0016\u001b>\u0006N0\u0015\u001f|\u0001?i\b\u0016j}";
      e[9] = "V\u0000j\u0006(M\u000f\u001dc\u0010TWoV~\u0000)@\u001e\u000fc\t?";
      e[10] = "cR^KoY:OW]\u0013fZ\u0007ADiU5YARu";
      e[11] = "@#'KNl\u0018(&+E\u0014\u00057<BFrG\".+T{\u00051.M\u0016n\u0017X";
      e[12] = "\nQQWO4\fPM\u0016qv1\u0014Y\u0014\u0011~SD\\\u0003\t\f";
      e[13] = "\\\nogk\u0001\u0004\u0001n\u0007ny[\u0015~}t\u0016\u0005\u0015ha\tC\u0005\u0003vzf\u001d\u0005\u0015j\u0007";
      e[14] = "o:r\u001d\u0004c6'{\u000bx|Vom\u0012\u0002o91m\u0004\u001e";
      e[15] = "Fy\u0017.)X\u001fd\u001e8Uv\u007f,\b!/T\u0010r\b73";
      e[16] = "2?WO\u00009j4V/ A5 FU\u001f.k PIb{k6NR\r%k R/";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4], false, aF.class.getClassLoader());
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            e[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(548622280658692L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = f[var4];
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
            e[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(548622280658692L, 0L);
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
            var23 = f(548622280658692L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 222 && var8 != 210 && var8 != 'w' && var8 != 213) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 234) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)e[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 222) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 210) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'w') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/aF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
