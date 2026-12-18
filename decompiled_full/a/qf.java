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

public class qf extends q6 {
   public final M8 Lg;
   private static final long ab = odd.QW(MethodHandles.lookup().lookupClass());
   private static final Object[] gb = new Object[21];
   private static final String[] tb = new String[21];

   public qf() {
      long var1 = ab ^ 93846017280903L;
      super();
      this.Lg = new M8(this, true, e<"w">(-3096422494601736450L, var1));
   }

   @Override
   protected void I(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/qf.ab J
      // 03: ldc2_w 80741087075473
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w -9072544812808557074
      // 0c: lload 5
      // 0e: invokedynamic ÿ (JJ)[Ljava/lang/String; bsm=a/qf.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: fload 1
      // 15: fload 2
      // 16: fload 3
      // 17: fload 4
      // 19: invokespecial a/q6.I (FFFF)V
      // 1c: astore 7
      // 1e: aload 0
      // 1f: aload 7
      // 21: ifnull 51
      // 24: getfield a/qf.Lg La/M8;
      // 27: ldc2_w -9074546699771779664
      // 2a: lload 5
      // 2c: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=a/qf.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: ifne b1
      // 34: goto 42
      // 37: ldc2_w -9074629822207126262
      // 3a: lload 5
      // 3c: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qf.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 0
      // 43: goto 51
      // 46: ldc2_w -9074629822207126262
      // 49: lload 5
      // 4b: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qf.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: aload 7
      // 53: ifnull 80
      // 56: ldc2_w -9072733189122722856
      // 59: lload 5
      // 5b: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=a/qf.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: ifle b1
      // 63: goto 71
      // 66: ldc2_w -9074629822207126262
      // 69: lload 5
      // 6b: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qf.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: aload 0
      // 72: goto 80
      // 75: ldc2_w -9074629822207126262
      // 78: lload 5
      // 7a: invokedynamic ÿ (Ljava/lang/Object;JJ)La/Pl; bsm=a/qf.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: aload 0
      // 81: ldc2_w -9072627493250011712
      // 84: lload 5
      // 86: invokedynamic Ò (Ljava/lang/Object;JJ)F bsm=a/qf.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: aload 0
      // 8c: bipush 0
      // 8d: ldc2_w -9074709548105125765
      // 90: lload 5
      // 92: invokedynamic Ò (Ljava/lang/Object;IJJ)La/OB; bsm=a/qf.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: ldc2_w -9074497006454294967
      // 9a: lload 5
      // 9c: invokedynamic Ò (Ljava/lang/Object;JJ)F bsm=a/qf.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: fload 3
      // a2: fload 4
      // a4: invokestatic java/lang/Math.clamp (FFF)F
      // a7: ldc2_w -9072667356824879984
      // aa: lload 5
      // ac: invokedynamic Ò (Ljava/lang/Object;FFJJ)V bsm=a/qf.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: return
      // try (14 -> 22): 23 a/Pl
      // try (17 -> 28): 29 a/Pl
      // try (33 -> 39): 40 a/Pl
      // try (35 -> 45): 46 a/Pl
   }

   static {
      n();
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (tb[var4] != null) {
         return var4;
      }

      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 58;
         case 1 -> 52;
         case 2 -> 34;
         case 3 -> 56;
         case 4 -> 13;
         case 5 -> 35;
         case 6 -> 46;
         case 7 -> 17;
         case 8 -> 0;
         case 9 -> 3;
         case 10 -> 39;
         case 11 -> 23;
         case 12 -> 28;
         case 13 -> 62;
         case 14 -> 44;
         case 15 -> 11;
         case 16 -> 61;
         case 17 -> 22;
         case 18 -> 1;
         case 19 -> 51;
         case 20 -> 37;
         case 21 -> 31;
         case 22 -> 36;
         case 23 -> 24;
         case 24 -> 38;
         case 25 -> 19;
         case 26 -> 6;
         case 27 -> 43;
         case 28 -> 18;
         case 29 -> 4;
         case 30 -> 45;
         case 31 -> 32;
         case 32 -> 40;
         case 33 -> 5;
         case 34 -> 16;
         case 35 -> 47;
         case 36 -> 55;
         case 37 -> 57;
         case 38 -> 27;
         case 39 -> 2;
         case 40 -> 49;
         case 41 -> 21;
         case 42 -> 30;
         case 43 -> 48;
         case 44 -> 59;
         case 45 -> 41;
         case 46 -> 54;
         case 47 -> 60;
         case 48 -> 29;
         case 49 -> 33;
         case 50 -> 25;
         case 51 -> 8;
         case 52 -> 53;
         case 53 -> 9;
         case 54 -> 50;
         case 55 -> 7;
         case 56 -> 42;
         case 57 -> 14;
         case 58 -> 10;
         case 59 -> 63;
         case 60 -> 12;
         case 61 -> 20;
         case 62 -> 15;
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

      tb[var4] = new String(var13);
      return var4;
   }

   private static void n() {
      gb[0] = "o_@P";
      gb[1] = float.class;
      tb[1] = "java/lang/Float";
      gb[2] = "G=hE";
      gb[3] = int.class;
      tb[3] = "java/lang/Integer";
      gb[4] = "srR>";
      gb[5] = void.class;
      tb[5] = "java/lang/Void";
      gb[6] = "g\u001dhm";
      gb[7] = "\u0001nh[ \u0016tNcT1Y\tVpS8\u0010a";
      gb[8] = " \nn|";
      gb[9] = boolean.class;
      tb[9] = "java/lang/Boolean";
      gb[10] = "SAZ\u000b";
      gb[11] = "2_G2O\u00189PV}.\u00162[R'";
      gb[12] = "\u0004U\"\u0014\u0017\f\fJi%;qX\u000ewW@\u001e]\u0006k^zHXSa\u001f\u0015MPOh%A\tXN\u007f@\n\r\u0019M\u0013";
      gb[13] = ".KV\u001fSj&T\u001d.N\u0017qD\u0016VE{4\u0012\u001e\u0016>";
      gb[14] = "#>K/@:/m\u0015}88\u001fnE9R<\u007fmB&UC";
      gb[15] = "'\u0005{^HW/\u001a0o}*{^.\u001d\u001fE~V2\u0014%";
      gb[16] = "1\f:$Nn9\u0013q\u0015J\u0013m\n:z^jjV5g#*0_dhZ-lPy\u0015";
      gb[17] = "cg:Y7(kxqh\u0019U<hz\u0010!9y>rPZn6?7\u0002 io9oh";
      gb[18] = "\t^^\u0016NS\u000e\u0007XN$R2W]NV\u0013]RUR_)";
      gb[19] = "Xm_Fd\u001c\u0007pU\u0001\u00180e7\u000f\u0013'S\u0000mX\u001d`m";
      gb[20] = "\u0016\u0006fol#[\u00008=\u000b-)\u0007:ag'JJ<?5";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = gb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(tb[var4], false, qf.class.getClassLoader());
            gb[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = j(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = tb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = i(var12, var10, var11);
         if (var13 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = j(var14[var15], var10, var11);
               if (var13 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = r(808125327651963L, 0L);
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = j(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = gb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = tb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = i(var23, var10, var15, var13, var14);
         if (var26 != null) {
            gb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = r(808125327651963L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = j(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  gb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = r(808125327651963L, 0L);
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'K' && var8 != 'E' && var8 != 'w' && var8 != 163) {
            var11 = t(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)gb[q(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 255) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)gb[q(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'E') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'w') {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/qf" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
