package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;

class Vp extends Vb {
   final qt this$0;
   private static final long a = odd.oJ(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[20];
   private static final String[] c = new String[20];

   private Vp(qt var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
   }

   @Override
   protected boolean Z() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Vp.a J
      // 03: ldc2_w 114919362992256
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 101693653146509
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 4969064224115228128
      // 13: lload 1
      // 14: invokedynamic V (JJ)[Ljava/lang/String; bsm=a/Vp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: astore 5
      // 1b: aload 5
      // 1d: aload 0
      // 1e: getfield a/Vp.this$0 La/qt;
      // 21: ldc2_w 4968161874533076563
      // 24: lload 1
      // 25: invokedynamic ï (Ljava/lang/Object;JJ)La/Le; bsm=a/Vp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: astore 6
      // 2c: ifnull 98
      // 2f: aload 0
      // 30: getfield a/Vp.this$0 La/qt;
      // 33: ldc2_w 4968908145997054870
      // 36: lload 1
      // 37: invokedynamic ø (Ljava/lang/Object;JJ)La/f; bsm=a/Vp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ifnull 70
      // 3f: goto 4c
      // 42: ldc2_w 4968245015220941852
      // 45: lload 1
      // 46: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 6
      // 4e: aload 5
      // 50: ifnull b4
      // 53: goto 60
      // 56: ldc2_w 4968245015220941852
      // 59: lload 1
      // 5a: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: ifnonnull 9a
      // 63: goto 70
      // 66: ldc2_w 4968245015220941852
      // 69: lload 1
      // 6a: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: getfield a/Vp.this$0 La/qt;
      // 74: lload 3
      // 75: bipush 1
      // 76: anewarray 66
      // 79: dup_x2
      // 7a: dup_x2
      // 7b: pop
      // 7c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7f: bipush 0
      // 80: swap
      // 81: aastore
      // 82: ldc2_w 4969013107044371325
      // 85: lload 1
      // 86: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Vp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: goto 98
      // 8e: ldc2_w 4968245015220941852
      // 91: lload 1
      // 92: invokedynamic V (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: bipush 0
      // 99: ireturn
      // 9a: aload 0
      // 9b: getfield a/Vp.this$0 La/qt;
      // 9e: aload 6
      // a0: ldc2_w 4969095431544835820
      // a3: lload 1
      // a4: invokedynamic ø (Ljava/lang/Object;JJ)F bsm=a/Vp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: ldc2_w 4968193371030909276
      // ac: lload 1
      // ad: invokedynamic î (Ljava/lang/Object;FJJ)V bsm=a/Vp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: aload 6
      // b4: ldc2_w 4968099495702330769
      // b7: lload 1
      // b8: invokedynamic ø (Ljava/lang/Object;JJ)Z bsm=a/Vp.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: ireturn
      // try (21 -> 28): 29 a/Pl
      // try (22 -> 36): 37 a/Pl
      // try (33 -> 42): 43 a/Pl
      // try (41 -> 62): 63 a/Pl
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
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 18;
         case 1 -> 0;
         case 2 -> 52;
         case 3 -> 22;
         case 4 -> 6;
         case 5 -> 37;
         case 6 -> 40;
         case 7 -> 51;
         case 8 -> 26;
         case 9 -> 1;
         case 10 -> 7;
         case 11 -> 17;
         case 12 -> 44;
         case 13 -> 43;
         case 14 -> 19;
         case 15 -> 49;
         case 16 -> 57;
         case 17 -> 62;
         case 18 -> 60;
         case 19 -> 63;
         case 20 -> 33;
         case 21 -> 50;
         case 22 -> 30;
         case 23 -> 12;
         case 24 -> 48;
         case 25 -> 41;
         case 26 -> 32;
         case 27 -> 21;
         case 28 -> 9;
         case 29 -> 42;
         case 30 -> 29;
         case 31 -> 13;
         case 32 -> 3;
         case 33 -> 16;
         case 34 -> 54;
         case 35 -> 31;
         case 36 -> 34;
         case 37 -> 59;
         case 38 -> 23;
         case 39 -> 53;
         case 40 -> 36;
         case 41 -> 61;
         case 42 -> 8;
         case 43 -> 55;
         case 44 -> 58;
         case 45 -> 35;
         case 46 -> 46;
         case 47 -> 10;
         case 48 -> 27;
         case 49 -> 56;
         case 50 -> 47;
         case 51 -> 25;
         case 52 -> 20;
         case 53 -> 14;
         case 54 -> 2;
         case 55 -> 39;
         case 56 -> 45;
         case 57 -> 5;
         case 58 -> 28;
         case 59 -> 24;
         case 60 -> 38;
         case 61 -> 15;
         case 62 -> 4;
         default -> 11;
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

   private static void b() {
      b[0] = "\u0005\te5";
      b[1] = "B\u0012]/";
      b[2] = boolean.class;
      c[2] = "java/lang/Boolean";
      b[3] = "ru-\u001c";
      b[4] = "4@\u0010r";
      b[5] = "<\n]lh\u0005I*VcyJ($]h}\u0010\\";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = float.class;
      c[7] = "java/lang/Float";
      b[8] = "^Bl";
      b[9] = "=txJ";
      b[10] = "^Vvhu\f+v}gdCVnn`m\n>";
      b[11] = "^y%zW\u0001Uv456\u000f^}0o";
      b[12] = "v,Z\fOi++^|\be\u0010sXA\u0010bi.\\B\u000b";
      b[13] = "H>\u0004\u0015ZS\u0015:\u0007\u000e<iqnT\u0012DG@;I\u000f\f*";
      b[14] = "FVa\u0010YY\u001f\\1L;^|\u0006g\u0010V[\u0013OeBG7GT0CWX\u000eVbR;";
      b[15] = "\t?\u0004H\u007ftT8\u000088Fod\u0004\u0002vx\u00139QG<";
      b[16] = "QxBT=\u001f\f\u007fF$Hr\u000b$MCl\u0019Je\u0010X\u0005NWaT\u0014|\u0014YlG$";
      b[17] = "xhP5nR%oTE/?#mY=,S'gF4V";
      b[18] = "3(`,dbn,c7\u0002W\n|6q3zv!c4y\u001b";
      b[19] = "Z3E\u0001(\u001eY:[CV0dhQZ<\u001b\u0005'DRju";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Vp.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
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
            var12 = f(794134301099649L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(794134301099649L, 0L);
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
            var23 = f(794134301099649L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 239 && var8 != 238 && var8 != 'J' && var8 != 232) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'V') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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
         throw new RuntimeException("a/Vp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
