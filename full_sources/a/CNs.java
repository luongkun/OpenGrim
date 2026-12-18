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

public class CNs {
   private static final float x = 0.6F;
   private static final double P = 0.001;
   private static final double r = 1.0E-6;
   private static final long a = odd.Pr(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static mz G(mz var0, mz var1, float var2) {
      long var3 = a ^ 86711185077110L;
      long var5 = var3 ^ 17847676395407L;
      mz var7 = var0.b(var1);
      double var8 = var7.y();

      mz var10000;
      label17: {
         try {
            if (var8 > 0.001) {
               var10000 = var7.W(1.0 / var8);
               break label17;
            }
         } catch (Pl var11) {
            throw a<"Ñ">(var11, -2940118315298130172L, var3);
         }

         var10000 = G();
      }

      mz var10 = var10000;
      float var10001 = Math.min(0.6F, var2 * 0.5F);
      Object[] var10004 = new Object[]{null, null, var5};
      var10004[1] = var10001;
      var10004[0] = var10;
      return M(var10004);
   }

   public static float a(float var0, float var1) {
      return var0 * var1 * J1.P(0.6F, 1.4F);
   }

   public static mz G() {
      return new mz(J1.P(-1.0F, 1.0F), J1.P(-1.0F, 1.0F), J1.P(-1.0F, 1.0F)).C();
   }

   private static mz M(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast a/mz
      // 11: astore 4
      // 13: dup
      // 14: bipush 1
      // 15: aaload
      // 16: checkcast java/lang/Float
      // 19: invokevirtual java/lang/Float.floatValue ()F
      // 1c: fstore 1
      // 1d: pop
      // 1e: getstatic a/CNs.a J
      // 21: lload 2
      // 22: lxor
      // 23: lstore 2
      // 24: ldc2_w 3240372049731306674
      // 27: lload 2
      // 28: invokedynamic Ñ (JJ)[La/AY; bsm=a/CNs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: astore 5
      // 2f: fload 1
      // 30: ldc 0.001
      // 32: fcmpg
      // 33: ifgt 43
      // 36: aload 4
      // 38: areturn
      // 39: ldc2_w 3240596712493944014
      // 3c: lload 2
      // 3d: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: new a/mz
      // 46: dup
      // 47: ldc -1.0
      // 49: fconst_1
      // 4a: invokestatic a/J1.P (FF)F
      // 4d: f2d
      // 4e: ldc -1.0
      // 50: fconst_1
      // 51: invokestatic a/J1.P (FF)F
      // 54: f2d
      // 55: ldc -1.0
      // 57: fconst_1
      // 58: invokestatic a/J1.P (FF)F
      // 5b: f2d
      // 5c: invokespecial a/mz.<init> (DDD)V
      // 5f: astore 6
      // 61: aload 6
      // 63: aload 5
      // 65: ifnonnull a2
      // 68: invokevirtual a/mz.A ()D
      // 6b: ldc2_w 1.0E-6
      // 6e: dcmpg
      // 6f: ifge 8c
      // 72: goto 7f
      // 75: ldc2_w 3240596712493944014
      // 78: lload 2
      // 79: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: aload 4
      // 81: areturn
      // 82: ldc2_w 3240596712493944014
      // 85: lload 2
      // 86: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: aload 4
      // 8e: dconst_1
      // 8f: fload 1
      // 90: f2d
      // 91: dsub
      // 92: invokevirtual a/mz.W (D)La/mz;
      // 95: aload 6
      // 97: invokevirtual a/mz.C ()La/mz;
      // 9a: fload 1
      // 9b: f2d
      // 9c: invokevirtual a/mz.W (D)La/mz;
      // 9f: invokevirtual a/mz.u (La/mz;)La/mz;
      // a2: astore 7
      // a4: aload 7
      // a6: aload 5
      // a8: ifnonnull d3
      // ab: invokevirtual a/mz.A ()D
      // ae: ldc2_w 1.0E-6
      // b1: dcmpg
      // b2: ifge d1
      // b5: goto c2
      // b8: ldc2_w 3240596712493944014
      // bb: lload 2
      // bc: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: athrow
      // c2: aload 4
      // c4: goto d6
      // c7: ldc2_w 3240596712493944014
      // ca: lload 2
      // cb: invokedynamic Ñ (Ljava/lang/Object;JJ)La/Pl; bsm=a/CNs.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: athrow
      // d1: aload 7
      // d3: invokevirtual a/mz.C ()La/mz;
      // d6: areturn
      // try (27 -> 33): 33 a/Pl
      // try (53 -> 60): 61 a/Pl
      // try (56 -> 67): 67 a/Pl
      // try (84 -> 91): 92 a/Pl
      // try (87 -> 98): 98 a/Pl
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
         case 0 -> 43;
         case 1 -> 1;
         case 2 -> 9;
         case 3 -> 59;
         case 4 -> 19;
         case 5 -> 51;
         case 6 -> 39;
         case 7 -> 38;
         case 8 -> 34;
         case 9 -> 3;
         case 10 -> 42;
         case 11 -> 15;
         case 12 -> 48;
         case 13 -> 56;
         case 14 -> 54;
         case 15 -> 30;
         case 16 -> 2;
         case 17 -> 12;
         case 18 -> 27;
         case 19 -> 23;
         case 20 -> 11;
         case 21 -> 35;
         case 22 -> 62;
         case 23 -> 45;
         case 24 -> 25;
         case 25 -> 13;
         case 26 -> 8;
         case 27 -> 33;
         case 28 -> 37;
         case 29 -> 47;
         case 30 -> 4;
         case 31 -> 50;
         case 32 -> 29;
         case 33 -> 28;
         case 34 -> 14;
         case 35 -> 0;
         case 36 -> 31;
         case 37 -> 57;
         case 38 -> 21;
         case 39 -> 36;
         case 40 -> 46;
         case 41 -> 60;
         case 42 -> 41;
         case 43 -> 32;
         case 44 -> 5;
         case 45 -> 49;
         case 46 -> 18;
         case 47 -> 55;
         case 48 -> 24;
         case 49 -> 44;
         case 50 -> 22;
         case 51 -> 10;
         case 52 -> 17;
         case 53 -> 40;
         case 54 -> 63;
         case 55 -> 26;
         case 56 -> 58;
         case 57 -> 16;
         case 58 -> 7;
         case 59 -> 52;
         case 60 -> 53;
         case 61 -> 61;
         case 62 -> 20;
         default -> 6;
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
      b[0] = "YUf7";
      b[1] = "$\u0007/*\u0005/D";
      b[2] = "\"~cT\u0014";
      b[3] = "\u0015\u0000HO";
      b[4] = ";]\u000fx\u0006\f0R\u001e7g\u0002;Y\u001am";
      b[5] = "\u001b7^\u000249\u0000<[}\u0016A\u00000\u001e\u001d/-\u001fk\u001c}";
      b[6] = "\rz_\u0002`l\f \u000f\u0019\u0007g4\"\\\fujP%T\u0001?\u000e\u000ewL\u0001cj\t\u007fAK\u0007";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, CNs.class.getClassLoader());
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
            var12 = b(338990061613080L, 0L);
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
            var23 = b(338990061613080L, 0L);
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
            var23 = b(338990061613080L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 165 && var8 != 'h' && var8 != 245 && var8 != 252) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 245) {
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
         throw new RuntimeException("a/CNs" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
