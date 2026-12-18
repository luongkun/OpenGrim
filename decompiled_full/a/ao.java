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

enum ao {
   private static final Object[] a = new Object[12];
   private static final String[] d = new String[12];

   @Override
   void Q(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Float
      // 11: invokevirtual java/lang/Float.floatValue ()F
      // 14: fstore 2
      // 15: pop
      // 16: ldc2_w 6782150539395342716
      // 19: lload 3
      // 1a: invokedynamic Ô (JJ)[La/AY; bsm=a/ao.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: astore 5
      // 21: fload 2
      // 22: lconst_1
      // 23: lload 3
      // 24: lcmp
      // 25: ifge 4e
      // 28: aload 5
      // 2a: ifnull 4e
      // 2d: invokestatic java/lang/Float.isFinite (F)Z
      // 30: ifeq 53
      // 33: goto 40
      // 36: ldc2_w 6782330057037716967
      // 39: lload 3
      // 3a: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ao.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: fload 2
      // 41: goto 4e
      // 44: ldc2_w 6782330057037716967
      // 47: lload 3
      // 48: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ao.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: fconst_0
      // 4f: fcmpg
      // 50: ifgt 68
      // 53: new java/lang/IllegalArgumentException
      // 56: dup
      // 57: fload 2
      // 58: pop
      // 59: aconst_null
      // 5a: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 5d: athrow
      // 5e: ldc2_w 6782330057037716967
      // 61: lload 3
      // 62: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ao.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: aload 5
      // 6a: ifnonnull 9e
      // 6d: ldc2_w 6782243356307023507
      // 70: lload 3
      // 71: invokedynamic Ô (JJ)Z bsm=a/ao.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: ifeq 94
      // 79: goto 86
      // 7c: ldc2_w 6782330057037716967
      // 7f: lload 3
      // 80: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ao.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: bipush 0
      // 87: goto 95
      // 8a: ldc2_w 6782330057037716967
      // 8d: lload 3
      // 8e: invokedynamic Ô (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/ao.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: bipush 1
      // 95: ldc2_w 6782386842135542210
      // 98: lload 3
      // 99: invokedynamic Ô (ZJJ)V bsm=a/ao.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: return
      // try (18 -> 27): 28 java/lang/IllegalArgumentException
      // try (25 -> 33): 34 java/lang/IllegalArgumentException
      // try (38 -> 48): 48 java/lang/IllegalArgumentException
      // try (52 -> 58): 59 java/lang/IllegalArgumentException
      // try (54 -> 65): 65 java/lang/IllegalArgumentException
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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

      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 26;
         case 1 -> 22;
         case 2 -> 51;
         case 3 -> 58;
         case 4 -> 12;
         case 5 -> 9;
         case 6 -> 54;
         case 7 -> 25;
         case 8 -> 5;
         case 9 -> 32;
         case 10 -> 49;
         case 11 -> 18;
         case 12 -> 21;
         case 13 -> 24;
         case 14 -> 3;
         case 15 -> 57;
         case 16 -> 40;
         case 17 -> 38;
         case 18 -> 41;
         case 19 -> 14;
         case 20 -> 2;
         case 21 -> 4;
         case 22 -> 48;
         case 23 -> 13;
         case 24 -> 29;
         case 25 -> 31;
         case 26 -> 1;
         case 27 -> 20;
         case 28 -> 47;
         case 29 -> 11;
         case 30 -> 60;
         case 31 -> 0;
         case 32 -> 6;
         case 33 -> 28;
         case 34 -> 46;
         case 35 -> 53;
         case 36 -> 34;
         case 37 -> 52;
         case 38 -> 7;
         case 39 -> 44;
         case 40 -> 62;
         case 41 -> 15;
         case 42 -> 42;
         case 43 -> 19;
         case 44 -> 35;
         case 45 -> 23;
         case 46 -> 36;
         case 47 -> 16;
         case 48 -> 59;
         case 49 -> 39;
         case 50 -> 61;
         case 51 -> 56;
         case 52 -> 30;
         case 53 -> 43;
         case 54 -> 10;
         case 55 -> 33;
         case 56 -> 17;
         case 57 -> 50;
         case 58 -> 27;
         case 59 -> 55;
         case 60 -> 45;
         case 61 -> 63;
         case 62 -> 37;
         default -> 8;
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
      a[0] = "\u0019A]\n";
      a[1] = boolean.class;
      d[1] = "java/lang/Boolean";
      a[2] = void.class;
      d[2] = "java/lang/Void";
      a[3] = "yEy\u007f";
      a[4] = ".\"JjQeN";
      a[5] = "\r@R$";
      a[6] = "I3Z\u000f+GB<K@LGO7K\u000fijQ5Y\u0003`EW\u0017T\r`[W;C\u0000";
      a[7] = "S\u000fhHQ\u001fX\u0000y\u00070\u0011S\u000b}]";
      a[8] = "\u0000\u001ai5H>DV9qq&:\u001cm*\u0015,\n\u0016jq\fT";
      a[9] = "P!h\u0016\u000e:[5(g'\u000bN'=\u0005\u0011hI\"9g";
      a[10] = "7\u001c^\u001f^<u\u0000O\u000fc?\fYO\n\u000f;u\u0017T\u0013\u001dV0\u0019T\u0001\u000e/~\u0002M\u0013c";
      a[11] = ">i-cz\u001b5}m\u0012b* oxpeI'j|\u0012 \u0012bf.yy\u0017:}\u0013";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, ao.class.getClassLoader());
            a[var4] = var5;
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
      Object var5 = a[var4];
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
            a[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  a[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(560817045783547L, 0L);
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
      Object var5 = a[var4];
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
            a[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(560817045783547L, 0L);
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
                  a[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(560817045783547L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'I' && var8 != 235 && var8 != 201 && var8 != 217) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)a[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 212) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)a[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 201) {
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
         throw new RuntimeException("a/ao" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
