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
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class pi {
   private static final lI<iq, Direction> k;
   private static final lI<CU, Axis> E;
   private static final long a = odd.to(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   public static mz x(Vec3 var0) {
      try {
         if (var0 == Vec3.ZERO) {
            return mz.g;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return new mz(var0.x, var0.y, var0.z);
   }

   public static Vec3 m(mz var0) {
      try {
         if (var0 == mz.g) {
            return Vec3.ZERO;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return new Vec3(var0.l, var0.W, var0.T);
   }

   public static eX h(Vec2 var0) {
      try {
         if (var0 == Vec2.ZERO) {
            return eX.a;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return new eX(var0.x, var0.y);
   }

   public static Vec2 r(eX var0) {
      try {
         if (var0 == eX.a) {
            return Vec2.ZERO;
         }
      } catch (Pl var1) {
         throw a(var1);
      }

      return new Vec2(var0.R, var0.b);
   }

   public static wX B(BlockPos param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/pi.a J
      // 03: ldc2_w 107549387141985
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1606681702646609399
      // 0b: lload 1
      // 0c: invokedynamic h (JJ)I bsm=a/pi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 49
      // 17: instanceof net/minecraft/core/BlockPos$MutableBlockPos
      // 1a: ifeq 48
      // 1d: goto 2a
      // 20: ldc2_w -1606756525940258492
      // 23: lload 1
      // 24: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/pi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: new a/wg
      // 2d: dup
      // 2e: aload 0
      // 2f: invokevirtual net/minecraft/core/BlockPos.getX ()I
      // 32: aload 0
      // 33: invokevirtual net/minecraft/core/BlockPos.getY ()I
      // 36: aload 0
      // 37: invokevirtual net/minecraft/core/BlockPos.getZ ()I
      // 3a: invokespecial a/wg.<init> (III)V
      // 3d: areturn
      // 3e: ldc2_w -1606756525940258492
      // 41: lload 1
      // 42: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/pi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 0
      // 49: getstatic net/minecraft/core/BlockPos.ZERO Lnet/minecraft/core/BlockPos;
      // 4c: if_acmpne 5f
      // 4f: getstatic a/wX.e La/wX;
      // 52: goto 72
      // 55: ldc2_w -1606756525940258492
      // 58: lload 1
      // 59: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/pi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: new a/wX
      // 62: dup
      // 63: aload 0
      // 64: invokevirtual net/minecraft/core/BlockPos.getX ()I
      // 67: aload 0
      // 68: invokevirtual net/minecraft/core/BlockPos.getY ()I
      // 6b: aload 0
      // 6c: invokevirtual net/minecraft/core/BlockPos.getZ ()I
      // 6f: invokespecial a/wX.<init> (III)V
      // 72: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 28): 28 a/Pl
      // try (33 -> 37): 37 a/Pl
   }

   public static BlockPos u(wX param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/pi.a J
      // 03: ldc2_w 120969634931328
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5165014823810013984
      // 0b: lload 1
      // 0c: invokedynamic h (JJ)I bsm=a/pi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 49
      // 17: instanceof a/wg
      // 1a: ifeq 48
      // 1d: goto 2a
      // 20: ldc2_w -5164880390014363483
      // 23: lload 1
      // 24: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/pi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: athrow
      // 2a: new net/minecraft/core/BlockPos$MutableBlockPos
      // 2d: dup
      // 2e: aload 0
      // 2f: invokevirtual a/wX.W ()I
      // 32: aload 0
      // 33: invokevirtual a/wX.O ()I
      // 36: aload 0
      // 37: invokevirtual a/wX.S ()I
      // 3a: invokespecial net/minecraft/core/BlockPos$MutableBlockPos.<init> (III)V
      // 3d: areturn
      // 3e: ldc2_w -5164880390014363483
      // 41: lload 1
      // 42: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/pi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 0
      // 49: getstatic a/wX.e La/wX;
      // 4c: if_acmpne 5f
      // 4f: getstatic net/minecraft/core/BlockPos.ZERO Lnet/minecraft/core/BlockPos;
      // 52: goto 72
      // 55: ldc2_w -5164880390014363483
      // 58: lload 1
      // 59: invokedynamic h (Ljava/lang/Object;JJ)La/Pl; bsm=a/pi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: new net/minecraft/core/BlockPos
      // 62: dup
      // 63: aload 0
      // 64: invokevirtual a/wX.W ()I
      // 67: aload 0
      // 68: invokevirtual a/wX.O ()I
      // 6b: aload 0
      // 6c: invokevirtual a/wX.S ()I
      // 6f: invokespecial net/minecraft/core/BlockPos.<init> (III)V
      // 72: areturn
      // try (8 -> 13): 14 a/Pl
      // try (11 -> 28): 28 a/Pl
      // try (33 -> 37): 37 a/Pl
   }

   public static W5 F(AABB var0) {
      return new W5(var0.minX, var0.minY, var0.minZ, var0.maxX, var0.maxY, var0.maxZ);
   }

   public static AABB n(W5 var0) {
      return new AABB(var0.Z, var0.p, var0.c, var0.U, var0.I, var0.D);
   }

   public static M l(ChunkPos var0) {
      return new M(var0.x(), var0.z());
   }

   public static ChunkPos O(M var0) {
      return new ChunkPos(var0.X7(), var0.XA());
   }

   public static iq S(Direction var0) {
      return (iq)k.R(new Object[]{var0});
   }

   public static Direction D(iq var0) {
      return (Direction)k.P(new Object[]{var0});
   }

   public static CU J(Axis var0) {
      return (CU)E.R(new Object[]{var0});
   }

   public static Axis F(CU var0) {
      return (Axis)E.P(new Object[]{var0});
   }

   static {
      long var0 = a ^ 85494410539443L;
      long var2 = var0 ^ 112274131574526L;
      a();
      k = new lI<>(var2, iq.class, Direction.class);
      E = new lI<>(var2, CU.class, Axis.class);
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
         case 0 -> 5;
         case 1 -> 25;
         case 2 -> 19;
         case 3 -> 56;
         case 4 -> 21;
         case 5 -> 34;
         case 6 -> 46;
         case 7 -> 52;
         case 8 -> 2;
         case 9 -> 24;
         case 10 -> 23;
         case 11 -> 47;
         case 12 -> 20;
         case 13 -> 22;
         case 14 -> 0;
         case 15 -> 8;
         case 16 -> 50;
         case 17 -> 63;
         case 18 -> 49;
         case 19 -> 30;
         case 20 -> 3;
         case 21 -> 39;
         case 22 -> 54;
         case 23 -> 57;
         case 24 -> 13;
         case 25 -> 58;
         case 26 -> 36;
         case 27 -> 26;
         case 28 -> 27;
         case 29 -> 11;
         case 30 -> 4;
         case 31 -> 12;
         case 32 -> 29;
         case 33 -> 7;
         case 34 -> 41;
         case 35 -> 28;
         case 36 -> 62;
         case 37 -> 61;
         case 38 -> 15;
         case 39 -> 42;
         case 40 -> 17;
         case 41 -> 51;
         case 42 -> 33;
         case 43 -> 1;
         case 44 -> 35;
         case 45 -> 59;
         case 46 -> 16;
         case 47 -> 10;
         case 48 -> 60;
         case 49 -> 31;
         case 50 -> 18;
         case 51 -> 38;
         case 52 -> 40;
         case 53 -> 43;
         case 54 -> 44;
         case 55 -> 9;
         case 56 -> 45;
         case 57 -> 32;
         case 58 -> 48;
         case 59 -> 37;
         case 60 -> 14;
         case 61 -> 6;
         case 62 -> 55;
         default -> 53;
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
      b[0] = "\u000e1\u0000/";
      b[1] = "}_\u001a1";
      b[2] = "cW$t";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "(8|R,\u0006#7m\u001dM\b(<iG";
      b[5] = "B2TP`}Dy@\u0004\u001d^{y\u0010^$f\u00071PDw\u0007";
      b[6] = "q\ru\u0015CXwFaA>RHF1\u001b\u0007C4\u000eq\u0001T\"";
      b[7] = "H`C{ecDvY\u0001}Y\u001ba\u001d=r8\u001dv\u001f`\u0014`H5\u001fguf_7B\u0001";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, pi.class.getClassLoader());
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
            var12 = b(293220700490493L, 0L);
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
            var23 = b(293220700490493L, 0L);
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
            var23 = b(293220700490493L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 196 && var8 != 'Y' && var8 != 202 && var8 != 238) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 196) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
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
         throw new RuntimeException("a/pi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
