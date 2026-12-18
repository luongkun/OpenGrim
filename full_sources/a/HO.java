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

public non-sealed class HO extends HG {
   private boolean T;
   private static final long a = odd.uY(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[16];
   private static final String[] d = new String[16];

   HO(yT var1, boolean var2) {
      super(var1);
      this.T = var2;
   }

   @Override
   public boolean H() {
      long var1 = a ^ 16043540069098L;
      long var3 = var1 ^ 139473320737287L;
      a<"ì">(this, new Object[]{var3}, -2774473226881109470L, var1);
      return this.T;
   }

   public void B(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/HO.a J
      // 03: ldc2_w 34128995619165
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 30947267611991
      // 0d: lxor
      // 0e: lstore 4
      // 10: dup2
      // 11: ldc2_w 110198403900400
      // 14: lxor
      // 15: lstore 6
      // 17: pop2
      // 18: ldc2_w 8271300822571499083
      // 1b: lload 2
      // 1c: invokedynamic O (JJ)Z bsm=a/HO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: istore 8
      // 23: aload 0
      // 24: iload 8
      // 26: ifeq 70
      // 29: ldc2_w 8270995720974718260
      // 2c: lload 2
      // 2d: invokedynamic x (Ljava/lang/Object;JJ)La/yT; bsm=a/HO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: lload 4
      // 34: bipush 1
      // 35: anewarray 29
      // 38: dup_x2
      // 39: dup_x2
      // 3a: pop
      // 3b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e: bipush 0
      // 3f: swap
      // 40: aastore
      // 41: ldc2_w 8271026303427902577
      // 44: lload 2
      // 45: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/HO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: iload 1
      // 4b: aload 0
      // 4c: getfield a/HO.T Z
      // 4f: if_icmpne 6a
      // 52: goto 5f
      // 55: ldc2_w 8271097208745972387
      // 58: lload 2
      // 59: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/HO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: return
      // 60: ldc2_w 8271097208745972387
      // 63: lload 2
      // 64: invokedynamic O (Ljava/lang/Object;JJ)La/Pl; bsm=a/HO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 0
      // 6b: iload 1
      // 6c: putfield a/HO.T Z
      // 6f: aload 0
      // 70: lload 6
      // 72: bipush 1
      // 73: anewarray 29
      // 76: dup_x2
      // 77: dup_x2
      // 78: pop
      // 79: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c: bipush 0
      // 7d: swap
      // 7e: aastore
      // 7f: ldc2_w 8271355873848928352
      // 82: lload 2
      // 83: invokedynamic ì (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=a/HO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: return
      // try (18 -> 41): 42 a/Pl
      // try (21 -> 47): 47 a/Pl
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
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 13;
         case 1 -> 44;
         case 2 -> 57;
         case 3 -> 42;
         case 4 -> 43;
         case 5 -> 19;
         case 6 -> 10;
         case 7 -> 1;
         case 8 -> 61;
         case 9 -> 22;
         case 10 -> 51;
         case 11 -> 15;
         case 12 -> 45;
         case 13 -> 52;
         case 14 -> 60;
         case 15 -> 55;
         case 16 -> 41;
         case 17 -> 8;
         case 18 -> 54;
         case 19 -> 12;
         case 20 -> 5;
         case 21 -> 16;
         case 22 -> 37;
         case 23 -> 9;
         case 24 -> 11;
         case 25 -> 24;
         case 26 -> 47;
         case 27 -> 30;
         case 28 -> 56;
         case 29 -> 6;
         case 30 -> 53;
         case 31 -> 28;
         case 32 -> 63;
         case 33 -> 62;
         case 34 -> 46;
         case 35 -> 34;
         case 36 -> 38;
         case 37 -> 31;
         case 38 -> 58;
         case 39 -> 29;
         case 40 -> 48;
         case 41 -> 3;
         case 42 -> 21;
         case 43 -> 59;
         case 44 -> 32;
         case 45 -> 49;
         case 46 -> 4;
         case 47 -> 14;
         case 48 -> 20;
         case 49 -> 33;
         case 50 -> 35;
         case 51 -> 0;
         case 52 -> 17;
         case 53 -> 50;
         case 54 -> 25;
         case 55 -> 39;
         case 56 -> 27;
         case 57 -> 36;
         case 58 -> 7;
         case 59 -> 23;
         case 60 -> 2;
         case 61 -> 18;
         case 62 -> 40;
         default -> 26;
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
      c[0] = "lZ\r\u0002";
      c[1] = "fDD7p~\u0013dO8a1rjD3ek\u0006";
      c[2] = void.class;
      d[2] = "java/lang/Void";
      c[3] = "#@'4";
      c[4] = "\u0017\u0005\u0017\u0017";
      c[5] = boolean.class;
      d[5] = "java/lang/Boolean";
      c[6] = "\u0010\u0016\u0005U\u0004xe6\u000eZ\u00157\u00048\u0005Q\u0011mp";
      c[7] = "M\b&\b";
      c[8] = "\u0011\u0007uN<{d'~A-4\u0005)uJ)nq";
      c[9] = "f3%zh%m<45\t+f70o";
      c[10] = "hB \u0013N;+O%J\u007f;SE:NCi#\u0013/\u001e\u0001V";
      c[11] = "zh6[x5{l::M\f-+=Wioko?U\u00065l0?\u000270{)<:";
      c[12] = "GjkY:eFng8\u000e\\\u0010)`U+?VmbWDeQ2b\u0000u`F+a8";
      c[13] = "vc\u0000QAVwg\f0\u007fo!f\u000fZT\u0017dh\n[";
      c[14] = "M\u0003gH\f|\b\rbIgcp\u0000}D\nk\u0013F9F\b\u0004IAfF_5LV\u007fEg";
      c[15] = "\u0016^vlkt\u0017Zz\r|MF\u000e\"l,,\u000e\u0001vc\u0015w\u0017\\z4t?\u0018\bu\r";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, HO.class.getClassLoader());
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
            var12 = f(664851198846930L, 0L);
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
            var23 = f(664851198846930L, 0L);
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
            var23 = f(664851198846930L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'x' && var8 != 223 && var8 != 'z' && var8 != 208) {
            var11 = h(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'O') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[e(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'x') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'z') {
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
         throw new RuntimeException("a/HO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
