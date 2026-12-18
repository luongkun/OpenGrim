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

class zu {
   private static final long a = odd.St(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[14];
   private static final String[] c = new String[14];

   static od Y(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      a<"L">(177983326029815793L, var1);
      float[] var4 = fo.d();

      try {
         od var10000 = od.Z(var4[0] * 255.0F, var4[1] * 255.0F, var4[2] * 255.0F, var4[3] * 255.0F);
         if (!a<"L">(178308711776488251L, var1)) {
            a<"L">("evvkRb", 178179677110606833L, var1);
         }

         return var10000;
      } catch (Pl var5) {
         throw a<"L">(var5, 178363546492906582L, var1);
      }
   }

   static od a(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast a/od
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 1
      // 13: dup
      // 14: bipush 0
      // 15: aaload
      // 16: checkcast a/od
      // 19: astore 3
      // 1a: pop
      // 1b: getstatic a/zu.a J
      // 1e: lload 1
      // 1f: lxor
      // 20: lstore 1
      // 21: ldc2_w 1632379692320033582
      // 24: lload 1
      // 25: invokedynamic L (JJ)Ljava/lang/String; bsm=a/zu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: astore 5
      // 2c: aload 3
      // 2d: invokevirtual a/od.W ()F
      // 30: aload 4
      // 32: invokevirtual a/od.W ()F
      // 35: fmul
      // 36: ldc 255.0
      // 38: fdiv
      // 39: aload 3
      // 3a: invokevirtual a/od.Z ()F
      // 3d: aload 4
      // 3f: invokevirtual a/od.Z ()F
      // 42: fmul
      // 43: ldc 255.0
      // 45: fdiv
      // 46: aload 3
      // 47: invokevirtual a/od.e ()F
      // 4a: aload 4
      // 4c: invokevirtual a/od.e ()F
      // 4f: fmul
      // 50: ldc 255.0
      // 52: fdiv
      // 53: aload 3
      // 54: invokevirtual a/od.S ()F
      // 57: aload 4
      // 59: invokevirtual a/od.S ()F
      // 5c: fmul
      // 5d: ldc 255.0
      // 5f: fdiv
      // 60: invokestatic a/od.Z (FFFF)La/od;
      // 63: aload 5
      // 65: ifnull 99
      // 68: ldc2_w 1632281635880789236
      // 6b: lload 1
      // 6c: invokedynamic L (JJ)Z bsm=a/zu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: ifeq 8f
      // 74: goto 81
      // 77: ldc2_w 1632166709352315017
      // 7a: lload 1
      // 7b: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/zu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: athrow
      // 81: bipush 0
      // 82: goto 90
      // 85: ldc2_w 1632166709352315017
      // 88: lload 1
      // 89: invokedynamic L (Ljava/lang/Object;JJ)La/Pl; bsm=a/zu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: bipush 1
      // 90: ldc2_w 1632255560731617942
      // 93: lload 1
      // 94: invokedynamic L (ZJJ)V bsm=a/zu.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: areturn
      // try (26 -> 61): 62 a/Pl
      // try (57 -> 68): 68 a/Pl
   }

   static void Y(Object[] var0) {
      fo.q(1.0F, 1.0F, 1.0F, 1.0F);

      try {
         ((Runnable)var0[0]).run();
      } finally {
         fo.Q();
      }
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
      if (c[var4] != null) {
         return var4;
      }

      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 45;
         case 1 -> 10;
         case 2 -> 9;
         case 3 -> 15;
         case 4 -> 42;
         case 5 -> 25;
         case 6 -> 47;
         case 7 -> 60;
         case 8 -> 31;
         case 9 -> 35;
         case 10 -> 52;
         case 11 -> 56;
         case 12 -> 37;
         case 13 -> 62;
         case 14 -> 41;
         case 15 -> 43;
         case 16 -> 22;
         case 17 -> 57;
         case 18 -> 30;
         case 19 -> 13;
         case 20 -> 16;
         case 21 -> 53;
         case 22 -> 49;
         case 23 -> 24;
         case 24 -> 7;
         case 25 -> 40;
         case 26 -> 28;
         case 27 -> 63;
         case 28 -> 50;
         case 29 -> 17;
         case 30 -> 5;
         case 31 -> 26;
         case 32 -> 0;
         case 33 -> 59;
         case 34 -> 18;
         case 35 -> 36;
         case 36 -> 51;
         case 37 -> 11;
         case 38 -> 2;
         case 39 -> 39;
         case 40 -> 46;
         case 41 -> 3;
         case 42 -> 14;
         case 43 -> 55;
         case 44 -> 12;
         case 45 -> 61;
         case 46 -> 38;
         case 47 -> 48;
         case 48 -> 58;
         case 49 -> 32;
         case 50 -> 44;
         case 51 -> 34;
         case 52 -> 27;
         case 53 -> 1;
         case 54 -> 6;
         case 55 -> 20;
         case 56 -> 23;
         case 57 -> 54;
         case 58 -> 21;
         case 59 -> 4;
         case 60 -> 8;
         case 61 -> 29;
         case 62 -> 33;
         default -> 19;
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
      b[0] = "5X2^";
      b[1] = "eY\\\\f*nVM\u0013\u001b2}QDZ";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "\u000fL%*";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "[\u00102v";
      b[6] = "j!\u0006\u001b";
      b[7] = "\u007f\u0018I.)5t\u0017XaH;\u007f\u001c\\;";
      b[8] = "\u0004L~\u000f<\u0001\u0007\u001f\u007fN\u0001v>\u001auQ}S\u0005@iZg?";
      b[9] = "\u0000X.m[\u001f\u000b\n(\u000bFqK\txt[I\u000b\u0015'\u000b\u0013\u001fM\r,nGM\u000bTA";
      b[10] = ",AU,tM/\u0012TmI\u000b\u0016\u0017^r5\u001f-MBy/s/CR\u007f$\u0016{\u0011\u0014&I";
      b[11] = "lYX.|nkBWi@xW\u0006Ikx~8J\u0014w8\u0011k[U./~'\u0006In@";
      b[12] = "##Oke\r(qI\rUchr\u0019re[(nF\r";
      b[13] = "8\u0012\u0017*\u001e!;A\u0016k#\u007f\u0002D\u001ct_s9\u001e\u0000\u007fE\u001f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, zu.class.getClassLoader());
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            b[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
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
            var12 = b(534753470144143L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = c[var4];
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
            b[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(534753470144143L, 0L);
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
            var23 = b(534753470144143L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 164 && var8 != 'I' && var8 != 244) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("a/zu" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
