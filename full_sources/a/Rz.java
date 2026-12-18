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
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;

public class Rz implements C0e {
   private static final long a = odd.Qn(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   @Override
   public Kr R() {
      return new RI(Shapes.empty());
   }

   @Override
   public Kr o() {
      return new RI(Shapes.block());
   }

   @Override
   public Kr W(double var1, double var3, double var5, double var7, double var9, double var11) {
      return new RI(Shapes.box(var1, var3, var5, var7, var9, var11));
   }

   @Override
   public boolean T(Kr var1, Kr var2) {
      return Shapes.joinIsNotEmpty(((RI)var1).r0(), ((RI)var2).r0(), BooleanOp.AND);
   }

   public static CollisionContext c(nC param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/Rz.a J
      // 03: ldc2_w 122012495052479
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -8220586432003288757
      // 0b: lload 1
      // 0c: invokedynamic Ï (JJ)I bsm=a/Rz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 39
      // 17: invokevirtual a/nC.W ()La/SI;
      // 1a: ifnonnull 38
      // 1d: goto 2a
      // 20: ldc2_w -8220665430372707322
      // 23: lload 1
      // 24: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: invokestatic net/minecraft/world/phys/shapes/CollisionContext.empty ()Lnet/minecraft/world/phys/shapes/CollisionContext;
      // 2d: areturn
      // 2e: ldc2_w -8220665430372707322
      // 31: lload 1
      // 32: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 0
      // 39: iload 3
      // 3a: ifne 80
      // 3d: invokevirtual a/nC.k ()Z
      // 40: ifeq 7f
      // 43: goto 50
      // 46: ldc2_w -8220665430372707322
      // 49: lload 1
      // 4a: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: aload 0
      // 51: invokevirtual a/nC.W ()La/SI;
      // 54: iload 3
      // 55: ifne 83
      // 58: goto 65
      // 5b: ldc2_w -8220665430372707322
      // 5e: lload 1
      // 5f: invokedynamic Ï (Ljava/lang/Object;JJ)La/Pl; bsm=a/Rz.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: astore 5
      // 67: aload 5
      // 69: instanceof a/CEs
      // 6c: ifeq 7f
      // 6f: aload 5
      // 71: checkcast a/CEs
      // 74: astore 4
      // 76: aload 4
      // 78: invokestatic a/su.H (La/CEs;)Lnet/minecraft/world/entity/player/Player;
      // 7b: invokestatic net/minecraft/world/phys/shapes/CollisionContext.placementContext (Lnet/minecraft/world/entity/player/Player;)Lnet/minecraft/world/phys/shapes/CollisionContext;
      // 7e: areturn
      // 7f: aload 0
      // 80: invokevirtual a/nC.W ()La/SI;
      // 83: invokestatic a/su.b (La/SI;)Lnet/minecraft/world/entity/Entity;
      // 86: invokestatic net/minecraft/world/phys/shapes/CollisionContext.of (Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/phys/shapes/CollisionContext;
      // 89: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 20): 20 a/Pl
      // try (25 -> 29): 30 a/Pl
      // try (27 -> 38): 39 a/Pl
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
         case 0 -> 59;
         case 1 -> 27;
         case 2 -> 48;
         case 3 -> 43;
         case 4 -> 51;
         case 5 -> 33;
         case 6 -> 10;
         case 7 -> 30;
         case 8 -> 39;
         case 9 -> 17;
         case 10 -> 14;
         case 11 -> 20;
         case 12 -> 9;
         case 13 -> 1;
         case 14 -> 22;
         case 15 -> 2;
         case 16 -> 13;
         case 17 -> 53;
         case 18 -> 4;
         case 19 -> 24;
         case 20 -> 40;
         case 21 -> 5;
         case 22 -> 19;
         case 23 -> 34;
         case 24 -> 62;
         case 25 -> 63;
         case 26 -> 21;
         case 27 -> 42;
         case 28 -> 16;
         case 29 -> 31;
         case 30 -> 28;
         case 31 -> 15;
         case 32 -> 32;
         case 33 -> 57;
         case 34 -> 38;
         case 35 -> 47;
         case 36 -> 49;
         case 37 -> 35;
         case 38 -> 0;
         case 39 -> 25;
         case 40 -> 44;
         case 41 -> 61;
         case 42 -> 18;
         case 43 -> 7;
         case 44 -> 58;
         case 45 -> 46;
         case 46 -> 6;
         case 47 -> 45;
         case 48 -> 41;
         case 49 -> 50;
         case 50 -> 23;
         case 51 -> 60;
         case 52 -> 26;
         case 53 -> 12;
         case 54 -> 52;
         case 55 -> 11;
         case 56 -> 55;
         case 57 -> 37;
         case 58 -> 36;
         case 59 -> 56;
         case 60 -> 3;
         case 61 -> 54;
         case 62 -> 29;
         default -> 8;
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
      b[0] = "y\u007f0\t";
      b[1] = "C\b\u000bH";
      b[2] = ",\u000e't";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "`Z\u0004UV*kU\u0015\u001a7$`^\u0011@";
      b[5] = "OR]_N\nS\nS!Gh\u0016\b\u0010@S\u0001\u0013\nT\u001b.Q\u0012\nN\\GT\u0010N\u0015!";
      b[6] = "!\n\u0012g}\u0013jP\tf\u001b\u0002\u001b\nX{\u007f\u001f{QT`*r";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Rz.class.getClassLoader());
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
            var12 = b(326299672413012L, 0L);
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
            var23 = b(326299672413012L, 0L);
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
            var23 = b(326299672413012L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'Q' && var8 != 'm' && var8 != 234 && var8 != 'X') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 207) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'm') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 234) {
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
         throw new RuntimeException("a/Rz" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
