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
import org.jspecify.annotations.Nullable;

public interface zC {
   long ab = odd.Pf(MethodHandles.lookup().lookupClass());
   Object[] lb = new Object[11];
   String[] mb = new String[11];

   zr N();

   dy l();

   boolean O();

   float J();

   default boolean n() {
      return false;
   }

   default boolean S() {
      return true;
   }

   default RL j() {
      return RL.c;
   }

   default @Nullable dy V(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/zC.ab J
      // 03: ldc2_w 122673402835757
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 4057141869902586142
      // 0b: lload 3
      // 0c: invokedynamic Ð (JJ)Ljava/lang/String; bsm=a/zC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: ldc2_w 4056942180748079768
      // 15: lload 3
      // 16: invokedynamic c (Ljava/lang/Object;JJ)La/zr; bsm=a/zC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: astore 6
      // 1d: astore 5
      // 1f: aload 6
      // 21: ifnull 7d
      // 24: invokestatic a/nd.D ()Z
      // 27: aload 5
      // 29: ifnonnull 63
      // 2c: goto 39
      // 2f: ldc2_w 4057334697834529924
      // 32: lload 3
      // 33: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/zC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: athrow
      // 39: ifeq 7d
      // 3c: goto 49
      // 3f: ldc2_w 4057334697834529924
      // 42: lload 3
      // 43: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/zC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 6
      // 4b: aload 0
      // 4c: invokeinterface a/zC.J ()F 1
      // 51: f2d
      // 52: dload 1
      // 53: invokestatic a/nd.x (La/zr;DD)Z
      // 56: goto 63
      // 59: ldc2_w 4057334697834529924
      // 5c: lload 3
      // 5d: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/zC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: ifeq 7d
      // 66: aload 0
      // 67: ldc2_w 4056982185979993631
      // 6a: lload 3
      // 6b: invokedynamic c (Ljava/lang/Object;JJ)La/dy; bsm=a/zC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: goto 7e
      // 73: ldc2_w 4057334697834529924
      // 76: lload 3
      // 77: invokedynamic Ð (Ljava/lang/Object;JJ)La/Pl; bsm=a/zC.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: aconst_null
      // 7e: areturn
      // try (13 -> 18): 19 a/Pl
      // try (15 -> 24): 25 a/Pl
      // try (23 -> 35): 36 a/Pl
      // try (40 -> 46): 46 a/Pl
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
      if (mb[var4] != null) {
         return var4;
      }

      Object var5 = lb[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 20;
         case 1 -> 55;
         case 2 -> 59;
         case 3 -> 13;
         case 4 -> 11;
         case 5 -> 38;
         case 6 -> 10;
         case 7 -> 39;
         case 8 -> 6;
         case 9 -> 54;
         case 10 -> 58;
         case 11 -> 47;
         case 12 -> 17;
         case 13 -> 14;
         case 14 -> 23;
         case 15 -> 9;
         case 16 -> 35;
         case 17 -> 8;
         case 18 -> 63;
         case 19 -> 32;
         case 20 -> 1;
         case 21 -> 43;
         case 22 -> 18;
         case 23 -> 7;
         case 24 -> 30;
         case 25 -> 56;
         case 26 -> 48;
         case 27 -> 61;
         case 28 -> 42;
         case 29 -> 44;
         case 30 -> 37;
         case 31 -> 52;
         case 32 -> 3;
         case 33 -> 50;
         case 34 -> 0;
         case 35 -> 60;
         case 36 -> 57;
         case 37 -> 26;
         case 38 -> 5;
         case 39 -> 62;
         case 40 -> 29;
         case 41 -> 4;
         case 42 -> 34;
         case 43 -> 28;
         case 44 -> 51;
         case 45 -> 22;
         case 46 -> 12;
         case 47 -> 33;
         case 48 -> 53;
         case 49 -> 25;
         case 50 -> 19;
         case 51 -> 16;
         case 52 -> 15;
         case 53 -> 46;
         case 54 -> 36;
         case 55 -> 2;
         case 56 -> 27;
         case 57 -> 41;
         case 58 -> 31;
         case 59 -> 21;
         case 60 -> 24;
         case 61 -> 49;
         case 62 -> 40;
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

      mb[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      lb[0] = "\u001a)!H";
      lb[1] = "bRXC";
      lb[2] = "\u000bn\u007f@";
      lb[3] = "H-4[";
      lb[4] = "\bGgH";
      lb[5] = "hq'\u0012\u00128c~6]o py?\u0014";
      lb[6] = "\u0002[\r=\u000ba\tT\u001crjo\u0002_\u0018(";
      lb[7] = "(5\u0016/\u0000Sb3FB\u00070nwP}\tV+,UB\u0013\thqL$VRmN";
      lb[8] = "~p\u001fSY(4vO>SK|w\u0013_U1|0\u001bG7";
      lb[9] = "\u0003(1]\u0011RI.a091\u0002mkR\u001aXAhw\u0001\u007f";
      lb[10] = "NuZ4\u001eu\u001a9\u0002 %#us^z\u0014{\u001ayN4\u001eD";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = lb[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(mb[var4], false, zC.class.getClassLoader());
            lb[var4] = var5;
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
      Object var5 = lb[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = mb[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            lb[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  lb[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(470751551299753L, 0L);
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
      Object var5 = lb[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = mb[var4];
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
            lb[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(470751551299753L, 0L);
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
                  lb[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(470751551299753L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'y' && var8 != 'b' && var8 != 224 && var8 != 233) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)lb[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'c') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 208) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)lb[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 224) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a/zC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
