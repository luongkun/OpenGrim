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

public sealed interface FO permits fI, CEG, Wr, gH, By, IB, CPA, NU, GA, yY, gQ, y1 {
   long b = odd.yQ(MethodHandles.lookup().lookupClass());
   Object[] d = new Object[11];
   String[] e = new String[11];

   ls l();

   default boolean K() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/FO.b J
      // 03: ldc2_w 13471699793561
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5010137095893605634
      // 0b: lload 1
      // 0c: invokedynamic M (JJ)I bsm=a/FO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: instanceof a/fI
      // 16: iload 3
      // 17: ifeq 50
      // 1a: ifne 4f
      // 1d: goto 2a
      // 20: ldc2_w -5010240317816275376
      // 23: lload 1
      // 24: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/FO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: aload 0
      // 2b: instanceof a/CEG
      // 2e: iload 3
      // 2f: ifeq 50
      // 32: goto 3f
      // 35: ldc2_w -5010240317816275376
      // 38: lload 1
      // 39: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/FO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: ifeq 53
      // 42: goto 4f
      // 45: ldc2_w -5010240317816275376
      // 48: lload 1
      // 49: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/FO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: bipush 1
      // 50: goto 54
      // 53: bipush 0
      // 54: ireturn
      // try (8 -> 13): 14 a/Pl
      // try (12 -> 22): 23 a/Pl
      // try (18 -> 28): 29 a/Pl
   }

   default boolean U() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/FO.b J
      // 03: ldc2_w 126044585453839
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2733357577567058530
      // 0b: lload 1
      // 0c: invokedynamic M (JJ)I bsm=a/FO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: astore 5
      // 14: istore 3
      // 15: aload 5
      // 17: iload 3
      // 18: ifne 3d
      // 1b: instanceof a/fI
      // 1e: ifeq 5e
      // 21: goto 2e
      // 24: ldc2_w 2733247481539518918
      // 27: lload 1
      // 28: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/FO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: athrow
      // 2e: aload 5
      // 30: goto 3d
      // 33: ldc2_w 2733247481539518918
      // 36: lload 1
      // 37: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/FO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: checkcast a/fI
      // 40: astore 4
      // 42: aload 4
      // 44: ldc2_w 2733030170510955434
      // 47: lload 1
      // 48: invokedynamic Á (Ljava/lang/Object;JJ)La/RA; bsm=a/FO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: ifnull 5e
      // 50: bipush 1
      // 51: goto 5f
      // 54: ldc2_w 2733247481539518918
      // 57: lload 1
      // 58: invokedynamic M (Ljava/lang/Object;JJ)La/Pl; bsm=a/FO.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: bipush 0
      // 5f: ireturn
      // try (10 -> 15): 16 a/Pl
      // try (13 -> 21): 22 a/Pl
      // try (28 -> 35): 35 a/Pl
   }

   static {
      a();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      }

      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 42;
         case 1 -> 3;
         case 2 -> 40;
         case 3 -> 50;
         case 4 -> 63;
         case 5 -> 11;
         case 6 -> 31;
         case 7 -> 4;
         case 8 -> 18;
         case 9 -> 17;
         case 10 -> 54;
         case 11 -> 57;
         case 12 -> 13;
         case 13 -> 37;
         case 14 -> 52;
         case 15 -> 45;
         case 16 -> 48;
         case 17 -> 60;
         case 18 -> 43;
         case 19 -> 32;
         case 20 -> 28;
         case 21 -> 49;
         case 22 -> 62;
         case 23 -> 14;
         case 24 -> 53;
         case 25 -> 25;
         case 26 -> 12;
         case 27 -> 21;
         case 28 -> 29;
         case 29 -> 27;
         case 30 -> 2;
         case 31 -> 5;
         case 32 -> 24;
         case 33 -> 47;
         case 34 -> 41;
         case 35 -> 51;
         case 36 -> 59;
         case 37 -> 35;
         case 38 -> 39;
         case 39 -> 26;
         case 40 -> 16;
         case 41 -> 33;
         case 42 -> 8;
         case 43 -> 61;
         case 44 -> 46;
         case 45 -> 55;
         case 46 -> 56;
         case 47 -> 6;
         case 48 -> 9;
         case 49 -> 20;
         case 50 -> 38;
         case 51 -> 30;
         case 52 -> 0;
         case 53 -> 7;
         case 54 -> 19;
         case 55 -> 58;
         case 56 -> 23;
         case 57 -> 1;
         case 58 -> 34;
         case 59 -> 15;
         case 60 -> 36;
         case 61 -> 22;
         case 62 -> 44;
         default -> 10;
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

      e[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      d[0] = "6XdI";
      d[1] = "':\u0000O";
      d[2] = "\u0001\u001a2/";
      d[3] = "B\u0006)l";
      d[4] = "nm+_U";
      d[5] = int.class;
      e[5] = "java/lang/Integer";
      d[6] = "DK,ws:OD=8\u00124DO9b";
      d[7] = "ve~{\u007f\u001a+pw}@J\u0012\u001f4k=Hsdc19@O";
      d[8] = "\t\u007f:m'@\u0001kb\u0012.y\\?s.6I\u001bt>|G@_u?cw\u0007\u00148m\u0012";
      d[9] = "\u0005:\u001b=2?Y)\u0004c\u000e0?s\u001fnd`\u0005+]xoQ";
      d[10] = "K\u0002\u0001+\"\u0003\u0017\u0011\u001eu\u001e5qK\u0005xt\\K\u0013Gn\u007fm";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4], false, FO.class.getClassLoader());
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            d[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(478173759341956L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = e[var4];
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
            d[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(478173759341956L, 0L);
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
            var23 = b(478173759341956L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'C' && var8 != 192 && var8 != 211 && var8 != 'U') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)d[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 192) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("a/FO" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
