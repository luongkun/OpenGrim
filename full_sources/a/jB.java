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
import java.util.function.LongConsumer;

public class jB extends jb {
   private static final long a = odd.Fc(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   public jB() {
      long var1 = a ^ 19429052946313L;
      long var3 = var1 ^ 127296470876147L;
      super(var3);
   }

   public boolean V(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jB.a J
      // 03: ldc2_w 43451964868542
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 135182296181655
      // 0d: lxor
      // 0e: lstore 5
      // 10: dup2
      // 11: ldc2_w 19467601139308
      // 14: lxor
      // 15: lstore 7
      // 17: dup2
      // 18: ldc2_w 13577986413413
      // 1b: lxor
      // 1c: lstore 9
      // 1e: pop2
      // 1f: ldc2_w 685584590460873072
      // 22: lload 3
      // 23: invokedynamic ù (JJ)I bsm=a/jB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: istore 11
      // 2a: iload 11
      // 2c: aload 0
      // 2d: lload 1
      // 2e: lload 7
      // 30: bipush 2
      // 31: anewarray 45
      // 34: dup_x2
      // 35: dup_x2
      // 36: pop
      // 37: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a: bipush 1
      // 3b: swap
      // 3c: aastore
      // 3d: dup_x2
      // 3e: dup_x2
      // 3f: pop
      // 40: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 43: bipush 0
      // 44: swap
      // 45: aastore
      // 46: invokevirtual a/jB.W ([Ljava/lang/Object;)I
      // 49: istore 12
      // 4b: ifeq aa
      // 4e: iload 12
      // 50: iflt 6c
      // 53: goto 60
      // 56: ldc2_w 685480052044049638
      // 59: lload 3
      // 5a: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/jB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: athrow
      // 60: bipush 0
      // 61: ireturn
      // 62: ldc2_w 685480052044049638
      // 65: lload 3
      // 66: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/jB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 0
      // 6d: iload 12
      // 6f: bipush -1
      // 70: ixor
      // 71: lload 5
      // 73: dup2_x1
      // 74: pop2
      // 75: lload 1
      // 76: bipush 3
      // 77: anewarray 45
      // 7a: dup_x2
      // 7b: dup_x2
      // 7c: pop
      // 7d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 80: bipush 2
      // 81: swap
      // 82: aastore
      // 83: dup_x1
      // 84: swap
      // 85: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 88: bipush 1
      // 89: swap
      // 8a: aastore
      // 8b: dup_x2
      // 8c: dup_x2
      // 8d: pop
      // 8e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 91: bipush 0
      // 92: swap
      // 93: aastore
      // 94: invokevirtual a/jB.P ([Ljava/lang/Object;)V
      // 97: aload 0
      // 98: lload 9
      // 9a: bipush 1
      // 9b: anewarray 45
      // 9e: dup_x2
      // 9f: dup_x2
      // a0: pop
      // a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a4: bipush 0
      // a5: swap
      // a6: aastore
      // a7: invokevirtual a/jB.S ([Ljava/lang/Object;)V
      // aa: bipush 1
      // ab: ireturn
      // try (44 -> 47): 48 a/Pl
      // try (45 -> 54): 54 a/Pl
   }

   public boolean D(long var1) {
      long var3 = a ^ 80001220558464L;
      long var5 = var3 ^ 139581769396050L;
      int var7 = b<"ù">(8123837731319322628L, var3);

      try {
         Object[] var10004 = new Object[]{null, var5};
         var10004[0] = var1;
         int var10000 = this.W(var10004);
         if (var7 != 0) {
            return (boolean)var10000;
         }

         if (var10000 >= 0) {
            return true;
         }
      } catch (Pl var8) {
         throw b<"ù">(var8, 8123718846755952088L, var3);
      }

      return false;
   }

   public boolean w(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/jB.a J
      // 03: ldc2_w 29653013405294
      // 06: lxor
      // 07: lstore 3
      // 08: lload 3
      // 09: dup2
      // 0a: ldc2_w 49239464447932
      // 0d: lxor
      // 0e: lstore 5
      // 10: dup2
      // 11: ldc2_w 23506044713451
      // 14: lxor
      // 15: lstore 7
      // 17: pop2
      // 18: ldc2_w -3435127876667197206
      // 1b: lload 3
      // 1c: invokedynamic ù (JJ)I bsm=a/jB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: istore 9
      // 23: iload 9
      // 25: aload 0
      // 26: lload 1
      // 27: lload 5
      // 29: bipush 2
      // 2a: anewarray 45
      // 2d: dup_x2
      // 2e: dup_x2
      // 2f: pop
      // 30: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33: bipush 1
      // 34: swap
      // 35: aastore
      // 36: dup_x2
      // 37: dup_x2
      // 38: pop
      // 39: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c: bipush 0
      // 3d: swap
      // 3e: aastore
      // 3f: invokevirtual a/jB.W ([Ljava/lang/Object;)I
      // 42: istore 10
      // 44: ifne 82
      // 47: iload 10
      // 49: ifge 65
      // 4c: goto 59
      // 4f: ldc2_w -3435282220749064906
      // 52: lload 3
      // 53: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/jB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: athrow
      // 59: bipush 0
      // 5a: ireturn
      // 5b: ldc2_w -3435282220749064906
      // 5e: lload 3
      // 5f: invokedynamic ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/jB.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: aload 0
      // 66: lload 7
      // 68: iload 10
      // 6a: bipush 2
      // 6b: anewarray 45
      // 6e: dup_x1
      // 6f: swap
      // 70: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 73: bipush 1
      // 74: swap
      // 75: aastore
      // 76: dup_x2
      // 77: dup_x2
      // 78: pop
      // 79: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c: bipush 0
      // 7d: swap
      // 7e: aastore
      // 7f: invokevirtual a/jB.w ([Ljava/lang/Object;)V
      // 82: bipush 1
      // 83: ireturn
      // try (40 -> 43): 44 a/Pl
      // try (41 -> 50): 50 a/Pl
   }

   public void W(LongConsumer var1) {
      long var2 = a ^ 42023259909706L;
      long var4 = var2 ^ 12106606815578L;
      long var6 = var2 ^ 21313586283079L;
      int var10000 = b<"ù">(-2272130174036506418L, var2);
      Object[] var10005 = new Object[]{null, var4};
      var10005[0] = -1;
      int var9 = this.o(var10005);
      int var8 = var10000;

      while (var9 >= 0) {
         var10005 = new Object[]{null, var9};
         var10005[0] = var6;
         var1.accept(this.b(var10005));
         var10005 = new Object[]{null, var4};
         var10005[0] = var9;
         var9 = this.o(var10005);
         if (var8 != 0) {
            break;
         }
      }
   }

   public void x() {
      long var1 = a ^ 98148778174673L;
      long var3 = var1 ^ 60583521919470L;
      this.a(new Object[]{var3});
   }

   @Override
   void x(Object[] var1) {
   }

   @Override
   void s(Object[] var1) {
   }

   @Override
   void C(Object[] var1) {
   }

   static {
      a();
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
         case 0 -> 37;
         case 1 -> 34;
         case 2 -> 60;
         case 3 -> 54;
         case 4 -> 4;
         case 5 -> 17;
         case 6 -> 32;
         case 7 -> 39;
         case 8 -> 40;
         case 9 -> 10;
         case 10 -> 25;
         case 11 -> 36;
         case 12 -> 3;
         case 13 -> 61;
         case 14 -> 9;
         case 15 -> 56;
         case 16 -> 12;
         case 17 -> 1;
         case 18 -> 16;
         case 19 -> 0;
         case 20 -> 26;
         case 21 -> 41;
         case 22 -> 43;
         case 23 -> 51;
         case 24 -> 8;
         case 25 -> 28;
         case 26 -> 48;
         case 27 -> 45;
         case 28 -> 49;
         case 29 -> 47;
         case 30 -> 50;
         case 31 -> 58;
         case 32 -> 31;
         case 33 -> 55;
         case 34 -> 52;
         case 35 -> 5;
         case 36 -> 13;
         case 37 -> 29;
         case 38 -> 20;
         case 39 -> 38;
         case 40 -> 2;
         case 41 -> 23;
         case 42 -> 14;
         case 43 -> 21;
         case 44 -> 6;
         case 45 -> 33;
         case 46 -> 19;
         case 47 -> 44;
         case 48 -> 7;
         case 49 -> 46;
         case 50 -> 27;
         case 51 -> 24;
         case 52 -> 11;
         case 53 -> 15;
         case 54 -> 22;
         case 55 -> 42;
         case 56 -> 35;
         case 57 -> 53;
         case 58 -> 59;
         case 59 -> 62;
         case 60 -> 18;
         case 61 -> 57;
         case 62 -> 63;
         default -> 30;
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
      b[0] = ".|Ec";
      b[1] = "N4_U";
      b[2] = "$W+<";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "zif\u007fqgqfw0\u0010izmsj";
      b[5] = "\u0016\u0000\u0003fm@IB\u001f\u000b~1\u000b\u0019\u0017zr\rNN\u0000\u000boW\u0002\u000e\u00037*\u0000\u0015\u007f";
      b[6] = "p8\u000e\u0016\u001b98%\bT\"6Ie\u000b\u0010O1 >^\u001d\u0019S";
      b[7] = "#d\"7\bBky$u1U\u001a9'1\\Jsbr<\n(";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, jB.class.getClassLoader());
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
            var12 = f(297091089107649L, 0L);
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
            var23 = f(297091089107649L, 0L);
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
            var23 = f(297091089107649L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 234 && var8 != 186 && var8 != 229 && var8 != 195) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 237) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 249) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 186) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("a/jB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
