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

public non-sealed class MW<T> extends My {
   private final T z;
   private T J;
   private static String n;
   private static final long a = odd.sU(MethodHandles.lookup().lookupClass());
   private static final Object[] d = new Object[15];
   private static final String[] g = new String[15];

   public MW(OB var1, T var2, Kw var3) {
      super(var1, var3);
      this.z = (T)var2;
      this.J = (T)var2;
   }

   @Override
   public void Z() {
      long var1 = a ^ 3853330956504L;
      b<"á">(this, this.z, 4203599323600703209L, var1);
   }

   public T a() {
      return this.J;
   }

   public void T(T param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/MW.a J
      // 03: ldc2_w 66793349864859
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 7886644602500
      // 0d: lxor
      // 0e: dup2
      // 0f: bipush 32
      // 11: lushr
      // 12: l2i
      // 13: istore 4
      // 15: dup2
      // 16: bipush 32
      // 18: lshl
      // 19: bipush 40
      // 1b: lushr
      // 1c: l2i
      // 1d: istore 5
      // 1f: dup2
      // 20: bipush 56
      // 22: lshl
      // 23: bipush 56
      // 25: lushr
      // 26: l2i
      // 27: istore 6
      // 29: pop2
      // 2a: pop2
      // 2b: ldc2_w 2816027882206253014
      // 2e: lload 2
      // 2f: invokedynamic ã (JJ)Ljava/lang/String; bsm=a/MW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: astore 7
      // 36: aload 0
      // 37: aload 7
      // 39: ifnonnull 66
      // 3c: getfield a/MW.J Ljava/lang/Object;
      // 3f: aload 1
      // 40: invokestatic java/util/Objects.equals (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 43: ifne 92
      // 46: goto 53
      // 49: ldc2_w 2816292014133184694
      // 4c: lload 2
      // 4d: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/MW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 0
      // 54: aload 1
      // 55: putfield a/MW.J Ljava/lang/Object;
      // 58: aload 0
      // 59: goto 66
      // 5c: ldc2_w 2816292014133184694
      // 5f: lload 2
      // 60: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/MW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: iload 4
      // 68: iload 5
      // 6a: iload 6
      // 6c: i2b
      // 6d: bipush 3
      // 6e: anewarray 74
      // 71: dup_x1
      // 72: swap
      // 73: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 76: bipush 2
      // 77: swap
      // 78: aastore
      // 79: dup_x1
      // 7a: swap
      // 7b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7e: bipush 1
      // 7f: swap
      // 80: aastore
      // 81: dup_x1
      // 82: swap
      // 83: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 86: bipush 0
      // 87: swap
      // 88: aastore
      // 89: ldc2_w 2815989128191414356
      // 8c: lload 2
      // 8d: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/MW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: return
      // try (33 -> 40): 41 a/Pl
      // try (36 -> 49): 50 a/Pl
   }

   public void Q(T param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/MW.a J
      // 03: ldc2_w 117261460840238
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 55249078228125
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w 7323376816270576995
      // 14: lload 2
      // 15: invokedynamic ã (JJ)Ljava/lang/String; bsm=a/MW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: astore 6
      // 1c: aload 0
      // 1d: aload 6
      // 1f: ifnonnull 4c
      // 22: getfield a/MW.J Ljava/lang/Object;
      // 25: aload 1
      // 26: invokestatic java/util/Objects.equals (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 29: ifne 64
      // 2c: goto 39
      // 2f: ldc2_w 7322902145046530563
      // 32: lload 2
      // 33: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/MW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: aload 0
      // 3a: aload 1
      // 3b: putfield a/MW.J Ljava/lang/Object;
      // 3e: aload 0
      // 3f: goto 4c
      // 42: ldc2_w 7322902145046530563
      // 45: lload 2
      // 46: invokedynamic ã (Ljava/lang/Object;JJ)La/Pl; bsm=a/MW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: lload 4
      // 4e: bipush 1
      // 4f: anewarray 74
      // 52: dup_x2
      // 53: dup_x2
      // 54: pop
      // 55: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 58: bipush 0
      // 59: swap
      // 5a: aastore
      // 5b: ldc2_w 7323247135635185611
      // 5e: lload 2
      // 5f: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/MW.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: return
      // try (14 -> 21): 22 a/Pl
      // try (17 -> 30): 31 a/Pl
   }

   public static void h(String var0) {
      n = var0;
   }

   public static String N() {
      return n;
   }

   static {
      long var0 = a ^ 84025262018183L;
      c();
      if (b<"ã">(8361115952738852221L, var0) == null) {
         b<"ã">("nipBMc", 8361436939713664022L, var0);
      }
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 35;
         case 1 -> 6;
         case 2 -> 36;
         case 3 -> 16;
         case 4 -> 54;
         case 5 -> 14;
         case 6 -> 25;
         case 7 -> 60;
         case 8 -> 26;
         case 9 -> 9;
         case 10 -> 13;
         case 11 -> 11;
         case 12 -> 44;
         case 13 -> 39;
         case 14 -> 7;
         case 15 -> 2;
         case 16 -> 63;
         case 17 -> 49;
         case 18 -> 22;
         case 19 -> 0;
         case 20 -> 20;
         case 21 -> 46;
         case 22 -> 37;
         case 23 -> 41;
         case 24 -> 48;
         case 25 -> 30;
         case 26 -> 62;
         case 27 -> 58;
         case 28 -> 55;
         case 29 -> 8;
         case 30 -> 28;
         case 31 -> 18;
         case 32 -> 50;
         case 33 -> 57;
         case 34 -> 4;
         case 35 -> 59;
         case 36 -> 38;
         case 37 -> 15;
         case 38 -> 33;
         case 39 -> 51;
         case 40 -> 24;
         case 41 -> 31;
         case 42 -> 61;
         case 43 -> 23;
         case 44 -> 27;
         case 45 -> 43;
         case 46 -> 29;
         case 47 -> 17;
         case 48 -> 34;
         case 49 -> 42;
         case 50 -> 52;
         case 51 -> 5;
         case 52 -> 19;
         case 53 -> 12;
         case 54 -> 53;
         case 55 -> 21;
         case 56 -> 1;
         case 57 -> 56;
         case 58 -> 10;
         case 59 -> 47;
         case 60 -> 3;
         case 61 -> 40;
         case 62 -> 32;
         default -> 45;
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

   private static void c() {
      d[0] = "\fCYm";
      d[1] = "t*v8k\u000e\u0001\n}7zA`\u0004v<~\u001b\u0014";
      d[2] = void.class;
      g[2] = "java/lang/Void";
      d[3] = "\"6\">";
      d[4] = "o\u0000Vz//d\u000fG5R7w\bN|";
      d[5] = "\\n\n;";
      d[6] = ">\u001ekm-|5\u0011z\"Lr>\u001a~x";
      d[7] = "kT]4eR\u001etV;t\u001d\u007fz]0pG\u000b";
      d[8] = "w,}C\rh*}%~\fW*{0\u0007\n(|+;@cnkw$G\b)v/\"~";
      d[9] = "cZ;\u0000Q<>\u000bc=Q\u0003>\rvDV|h]}\u0003?:\u007f\u0001b\u0004T}bYd=";
      d[10] = "\u00057.}\u007f:\u0006rw.\u0016b?0~*i8E7zt|\u0005";
      d[11] = "!o\r\u0001Vb|>U<~]z>\nC\u0005'}:TV8";
      d[12] = "KfQ\f\u0005\u0001\u00167\t17>\u0017?\u0003\u0001\u0016\u0004T0\u001d\tk\u0007W=\b\b\u0000@Je\u000e1";
      d[13] = "_o\u0016}CQ\u0002>N@Dn\u0004/U;V\u0010\u0002*\u00160-UD*P;SSAi[@";
      d[14] = ">QEdO2c\u0000\u001dYA\re\u0000B&\u001cwb\u0004\u001c3!4\"\n\u001c`Js?R\u001aY";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4], false, MW.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  d[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = f(461113974656424L, 0L);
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
      Object var5 = d[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(461113974656424L, 0L);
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
                  d[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = f(461113974656424L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'z' && var8 != 'd' && var8 != 'c' && var8 != 221) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 227) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'd') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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
         throw new RuntimeException("a/MW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
