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

enum Pa {
   private static final Object[] c = new Object[13];
   private static final String[] d = new String[13];

   @Override
   double g(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/yj
      // 11: astore 2
      // 12: dup
      // 13: bipush 2
      // 14: aaload
      // 15: checkcast java/lang/Long
      // 18: invokevirtual java/lang/Long.longValue ()J
      // 1b: lstore 5
      // 1d: pop
      // 1e: ldc2_w 8013278068564619156
      // 21: lload 5
      // 23: invokedynamic Û (JJ)I bsm=a/Pa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: istore 7
      // 2a: dload 3
      // 2b: iload 7
      // 2d: ifeq 82
      // 30: ldc2_w 0.5
      // 33: lconst_1
      // 34: lload 5
      // 36: lcmp
      // 37: ifge 81
      // 3a: dcmpg
      // 3b: ifge 6e
      // 3e: goto 4c
      // 41: ldc2_w 8013080088546028055
      // 44: lload 5
      // 46: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 2
      // 4d: ldc2_w 2.0
      // 50: dload 3
      // 51: dmul
      // 52: ldc2_w 8013104424095386835
      // 55: lload 5
      // 57: invokedynamic Ï (Ljava/lang/Object;DJJ)D bsm=a/Pa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: ldc2_w 2.0
      // 5f: ddiv
      // 60: goto 86
      // 63: ldc2_w 8013080088546028055
      // 66: lload 5
      // 68: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: athrow
      // 6e: dconst_1
      // 6f: aload 2
      // 70: ldc2_w 2.0
      // 73: dload 3
      // 74: dmul
      // 75: dconst_1
      // 76: dsub
      // 77: ldc2_w 8013404410733419374
      // 7a: lload 5
      // 7c: invokedynamic Ï (Ljava/lang/Object;DJJ)D bsm=a/Pa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: dadd
      // 82: ldc2_w 2.0
      // 85: ddiv
      // 86: dreturn
      // try (23 -> 33): 34 a/Pl
      // try (26 -> 48): 48 a/Pl
   }

   @Override
   double p(Object[] param1) {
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
      // 04: checkcast a/yj
      // 07: astore 6
      // 09: dup
      // 0a: bipush 2
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 4
      // 14: dup
      // 15: bipush 1
      // 16: aaload
      // 17: checkcast java/lang/Double
      // 1a: invokevirtual java/lang/Double.doubleValue ()D
      // 1d: dstore 2
      // 1e: pop
      // 1f: ldc2_w -8035912955133161254
      // 22: lload 4
      // 24: invokedynamic Û (JJ)I bsm=a/Pa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: istore 7
      // 2b: dload 2
      // 2c: iload 7
      // 2e: ifeq 65
      // 31: ldc2_w 0.5
      // 34: dcmpg
      // 35: ifge 68
      // 38: goto 46
      // 3b: ldc2_w -8035970197122296487
      // 3e: lload 4
      // 40: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 6
      // 48: ldc2_w 2.0
      // 4b: dload 2
      // 4c: dmul
      // 4d: ldc2_w -8036158325067662190
      // 50: lload 4
      // 52: invokedynamic Ï (Ljava/lang/Object;DJJ)D bsm=a/Pa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: goto 65
      // 5a: ldc2_w -8035970197122296487
      // 5d: lload 4
      // 5f: invokedynamic Û (Ljava/lang/Object;JJ)La/Pl; bsm=a/Pa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: goto 7b
      // 68: aload 6
      // 6a: ldc2_w 2.0
      // 6d: dload 2
      // 6e: dmul
      // 6f: dconst_1
      // 70: dsub
      // 71: ldc2_w -8035879947560892386
      // 74: lload 4
      // 76: invokedynamic Ï (Ljava/lang/Object;DJJ)D bsm=a/Pa.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: dreturn
      // try (23 -> 29): 30 a/Pl
      // try (26 -> 41): 42 a/Pl
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   static {
      b();
   }

   private static int e(long var0, long var2) {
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
         case 0 -> 51;
         case 1 -> 10;
         case 2 -> 15;
         case 3 -> 45;
         case 4 -> 14;
         case 5 -> 37;
         case 6 -> 57;
         case 7 -> 60;
         case 8 -> 34;
         case 9 -> 31;
         case 10 -> 46;
         case 11 -> 53;
         case 12 -> 32;
         case 13 -> 25;
         case 14 -> 29;
         case 15 -> 43;
         case 16 -> 54;
         case 17 -> 28;
         case 18 -> 16;
         case 19 -> 11;
         case 20 -> 49;
         case 21 -> 3;
         case 22 -> 7;
         case 23 -> 41;
         case 24 -> 8;
         case 25 -> 27;
         case 26 -> 22;
         case 27 -> 50;
         case 28 -> 9;
         case 29 -> 44;
         case 30 -> 48;
         case 31 -> 30;
         case 32 -> 6;
         case 33 -> 39;
         case 34 -> 56;
         case 35 -> 38;
         case 36 -> 26;
         case 37 -> 0;
         case 38 -> 13;
         case 39 -> 20;
         case 40 -> 23;
         case 41 -> 61;
         case 42 -> 24;
         case 43 -> 62;
         case 44 -> 63;
         case 45 -> 2;
         case 46 -> 5;
         case 47 -> 35;
         case 48 -> 33;
         case 49 -> 52;
         case 50 -> 59;
         case 51 -> 1;
         case 52 -> 42;
         case 53 -> 21;
         case 54 -> 17;
         case 55 -> 40;
         case 56 -> 36;
         case 57 -> 47;
         case 58 -> 58;
         case 59 -> 4;
         case 60 -> 55;
         case 61 -> 19;
         case 62 -> 18;
         default -> 12;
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

   private static void b() {
      c[0] = "J2+&";
      c[1] = double.class;
      d[1] = "java/lang/Double";
      c[2] = "\"\u001cop";
      c[3] = "F-u:";
      c[4] = "7\u001d\u000bo";
      c[5] = int.class;
      d[5] = "java/lang/Integer";
      c[6] = "\u0003dYsd\u001d\bkH<\u0005\u0013\u0003`Lf";
      c[7] = "M\b\u0011z[%\u0018\u0014\u0004\u0019JA_\u0013\fgWyA\u0002\u0006\u0019K9G\u0015\b!U(Mk";
      c[8] = "\u0002x\u0004]w^Wd\u0011>y:\u0010c\u0019@{\u0002\u000er\u0013>gB\be\u001d\u0006yS\u0002\u001b";
      c[9] = "%|dB\u0002{dw=\t|j\u001c#jF\f9~dh\u001a\u0004\u0003&v:\tFaatf\u0001|";
      c[10] = "Y\u0018\u0018sr\r\u0012]\u0001!L\u0017c^\u0019)*\t\nX\u0017fum";
      c[11] = "R.!J\u001f^\u000724)\u0013:@5<W\u0013\u0002^$6)\u000fBX38\u0011\u0011SRM";
      c[12] = "\u001ex\t59&Kd\u001cV\u0010B\fc\u0014(5z\u0012r\u001eV):\u0014e\u0010n7+\u001e\u001b";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, Pa.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(488606389859988L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(488606389859988L, 0L);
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
            var23 = f(488606389859988L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 170 && var8 != 192 && var8 != 'U' && var8 != 223) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 207) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 219) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 170) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 192) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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
         throw new RuntimeException("a/Pa" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
