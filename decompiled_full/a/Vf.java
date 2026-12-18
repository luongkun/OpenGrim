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

class Vf extends Vb {
   final Iq this$0;
   private static final long a = odd.TI(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[20];
   private static final String[] c = new String[20];

   private Vf(Iq var1) {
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
      // 00: getstatic a/Vf.a J
      // 03: ldc2_w 5104528141861
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 40544272887711
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 4968250578330848409
      // 13: lload 1
      // 14: invokedynamic S (JJ)Z bsm=a/Vf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: getfield a/Vf.this$0 La/Iq;
      // 1d: ldc2_w 4968127104883991624
      // 20: lload 1
      // 21: invokedynamic À (Ljava/lang/Object;JJ)La/Le; bsm=a/Vf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: astore 6
      // 28: istore 5
      // 2a: aload 0
      // 2b: iload 5
      // 2d: ifeq 71
      // 30: getfield a/Vf.this$0 La/Iq;
      // 33: ldc2_w 4968958667998892617
      // 36: lload 1
      // 37: invokedynamic U (Ljava/lang/Object;JJ)La/f; bsm=a/Vf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ifnull 70
      // 3f: goto 4c
      // 42: ldc2_w 4968500912073913916
      // 45: lload 1
      // 46: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: aload 6
      // 4e: iload 5
      // 50: ifeq 8f
      // 53: goto 60
      // 56: ldc2_w 4968500912073913916
      // 59: lload 1
      // 5a: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: ifnonnull 8d
      // 63: goto 70
      // 66: ldc2_w 4968500912073913916
      // 69: lload 1
      // 6a: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: athrow
      // 70: aload 0
      // 71: getfield a/Vf.this$0 La/Iq;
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
      // 82: ldc2_w 4969057216230273885
      // 85: lload 1
      // 86: invokedynamic U (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/Vf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: bipush 0
      // 8c: ireturn
      // 8d: aload 6
      // 8f: iload 5
      // 91: ifeq d7
      // 94: ldc2_w 4969110676128170393
      // 97: lload 1
      // 98: invokedynamic U (Ljava/lang/Object;JJ)F bsm=a/Vf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: aload 0
      // 9e: getfield a/Vf.this$0 La/Iq;
      // a1: ldc2_w 4968182654583948389
      // a4: lload 1
      // a5: invokedynamic À (Ljava/lang/Object;JJ)F bsm=a/Vf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: fcmpl
      // ab: ifeq d5
      // ae: goto bb
      // b1: ldc2_w 4968500912073913916
      // b4: lload 1
      // b5: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: athrow
      // bb: aload 0
      // bc: getfield a/Vf.this$0 La/Iq;
      // bf: ldc2_w 4968877989790789727
      // c2: lload 1
      // c3: invokedynamic S (Ljava/lang/Object;JJ)V bsm=a/Vf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: goto d5
      // cb: ldc2_w 4968500912073913916
      // ce: lload 1
      // cf: invokedynamic S (Ljava/lang/Object;JJ)La/Pl; bsm=a/Vf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d4: athrow
      // d5: aload 6
      // d7: ldc2_w 4968100169122250528
      // da: lload 1
      // db: invokedynamic U (Ljava/lang/Object;JJ)Z bsm=a/Vf.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0: ireturn
      // try (20 -> 28): 29 a/Pl
      // try (23 -> 36): 37 a/Pl
      // try (33 -> 42): 43 a/Pl
      // try (65 -> 77): 78 a/Pl
      // try (67 -> 87): 88 a/Pl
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
         case 0 -> 11;
         case 1 -> 8;
         case 2 -> 59;
         case 3 -> 57;
         case 4 -> 28;
         case 5 -> 39;
         case 6 -> 24;
         case 7 -> 55;
         case 8 -> 51;
         case 9 -> 33;
         case 10 -> 15;
         case 11 -> 5;
         case 12 -> 19;
         case 13 -> 54;
         case 14 -> 18;
         case 15 -> 27;
         case 16 -> 36;
         case 17 -> 47;
         case 18 -> 4;
         case 19 -> 37;
         case 20 -> 9;
         case 21 -> 23;
         case 22 -> 43;
         case 23 -> 22;
         case 24 -> 30;
         case 25 -> 10;
         case 26 -> 53;
         case 27 -> 40;
         case 28 -> 52;
         case 29 -> 58;
         case 30 -> 1;
         case 31 -> 50;
         case 32 -> 25;
         case 33 -> 6;
         case 34 -> 21;
         case 35 -> 0;
         case 36 -> 17;
         case 37 -> 56;
         case 38 -> 12;
         case 39 -> 34;
         case 40 -> 46;
         case 41 -> 45;
         case 42 -> 20;
         case 43 -> 49;
         case 44 -> 38;
         case 45 -> 48;
         case 46 -> 61;
         case 47 -> 60;
         case 48 -> 32;
         case 49 -> 44;
         case 50 -> 35;
         case 51 -> 42;
         case 52 -> 29;
         case 53 -> 13;
         case 54 -> 62;
         case 55 -> 16;
         case 56 -> 7;
         case 57 -> 31;
         case 58 -> 41;
         case 59 -> 63;
         case 60 -> 2;
         case 61 -> 3;
         case 62 -> 26;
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

      c[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      b[0] = "`]]\u000e";
      b[1] = boolean.class;
      c[1] = "java/lang/Boolean";
      b[2] = "@wiY";
      b[3] = "NUG^";
      b[4] = ">'l";
      b[5] = void.class;
      c[5] = "java/lang/Void";
      b[6] = "(\u0011&\u0001";
      b[7] = "8Cny";
      b[8] = float.class;
      c[8] = "java/lang/Float";
      b[9] = "\u0002D\\hTkwdWgE$\u0016j\\lA~b";
      b[10] = "\u000bdL>!r\u0000k]q@|\u000b`Y+";
      b[11] = "I\u0019wE8GK\u0019\u007fL@Qu\u0015;\u0016:B\u0018JcT\"8H\u00147\\:U\u0017LuD@";
      b[12] = "'=48XB-($b4DTDu3\u0004@|yx$H";
      b[13] = "D\u001b_O!\u0017I\f\u00133\u0003*\n\u001f\u0017C?LN\f\u000e3";
      b[14] = "u#9'>K1.<l\\xL-;-,[*i(4\\";
      b[15] = "\u000f\u001f\u001c:\u0017p\u0005\n\f`{vrfSeBlZ^T6\u001c3";
      b[16] = "_%9\u0004~SU0)^\u0012Tef6YhO\u00049t\u0001/-";
      b[17] = "\u0001\u0011K(\f[\u000b\u0004[r`~;RC;\u0002IEXV+X%\u0000\u000f_/\u001eW@SJ#`";
      b[18] = "\f\u00043K\u001fa\u0001\u0013\u007f72\\\u0002P:U\u0011d\u0005\u0003d\n~";
      b[19] = "${JeU\u0018.nZ?9<\u001e<\\6S\u0004bs\u0006u\u0002f%e^bG\u0014e9Kn9";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Vf.class.getClassLoader());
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
            var12 = f(770672268076506L, 0L);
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
            var23 = f(770672268076506L, 0L);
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
            var23 = f(770672268076506L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 192 && var8 != 204 && var8 != 'h' && var8 != 232) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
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
         throw new RuntimeException("a/Vf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
