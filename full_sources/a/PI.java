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
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jspecify.annotations.Nullable;

public class PI {
   private static final long a = odd.uo(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   public static @Nullable la Y(@Nullable HitResult var0) {
      Object var1 = var0;

      label34: {
         label35: {
            try {
               switch (var1) {
                  case null:
                     return null;
                  case BlockHitResult var6:
                     break label35;
                  case EntityHitResult var7:
                     break;
                  default:
                     break label34;
               }
            } catch (IllegalArgumentException var5) {
               throw a(var5);
            }

            EntityHitResult var4 = (EntityHitResult)var1;
            return new lh(su.f(var4.getEntity()), pi.x(var4.getLocation()));
         }

         BlockHitResult var3 = (BlockHitResult)var1;
         return Q(var3);
      }

      String.valueOf(var0.getClass());
      throw new IllegalArgumentException((String)null);
   }

   public static lz Q(BlockHitResult param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/PI.a J
      // 03: ldc2_w 120258465776668
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2098587750613562063
      // 0b: lload 1
      // 0c: invokedynamic m (JJ)I bsm=a/PI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 3b
      // 17: invokevirtual net/minecraft/world/phys/BlockHitResult.getType ()Lnet/minecraft/world/phys/HitResult$Type;
      // 1a: getstatic net/minecraft/world/phys/HitResult$Type.MISS Lnet/minecraft/world/phys/HitResult$Type;
      // 1d: if_acmpne 55
      // 20: goto 2d
      // 23: ldc2_w -2098410669455718708
      // 26: lload 1
      // 27: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/PI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 0
      // 2e: goto 3b
      // 31: ldc2_w -2098410669455718708
      // 34: lload 1
      // 35: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/PI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: invokevirtual net/minecraft/world/phys/BlockHitResult.getLocation ()Lnet/minecraft/world/phys/Vec3;
      // 3e: invokestatic a/pi.x (Lnet/minecraft/world/phys/Vec3;)La/mz;
      // 41: aload 0
      // 42: invokevirtual net/minecraft/world/phys/BlockHitResult.getDirection ()Lnet/minecraft/core/Direction;
      // 45: invokestatic a/pi.S (Lnet/minecraft/core/Direction;)La/iq;
      // 48: aload 0
      // 49: invokevirtual net/minecraft/world/phys/BlockHitResult.getBlockPos ()Lnet/minecraft/core/BlockPos;
      // 4c: invokestatic a/pi.B (Lnet/minecraft/core/BlockPos;)La/wX;
      // 4f: invokestatic a/lz.n (La/mz;La/iq;La/wX;)La/lz;
      // 52: goto 79
      // 55: new a/lz
      // 58: dup
      // 59: aload 0
      // 5a: invokevirtual net/minecraft/world/phys/BlockHitResult.getLocation ()Lnet/minecraft/world/phys/Vec3;
      // 5d: invokestatic a/pi.x (Lnet/minecraft/world/phys/Vec3;)La/mz;
      // 60: aload 0
      // 61: invokevirtual net/minecraft/world/phys/BlockHitResult.getDirection ()Lnet/minecraft/core/Direction;
      // 64: invokestatic a/pi.S (Lnet/minecraft/core/Direction;)La/iq;
      // 67: aload 0
      // 68: invokevirtual net/minecraft/world/phys/BlockHitResult.getBlockPos ()Lnet/minecraft/core/BlockPos;
      // 6b: invokestatic a/pi.B (Lnet/minecraft/core/BlockPos;)La/wX;
      // 6e: aload 0
      // 6f: invokevirtual net/minecraft/world/phys/BlockHitResult.isInside ()Z
      // 72: aload 0
      // 73: invokevirtual net/minecraft/world/phys/BlockHitResult.isWorldBorderHit ()Z
      // 76: invokespecial a/lz.<init> (La/mz;La/iq;La/wX;ZZ)V
      // 79: areturn
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (11 -> 20): 21 java/lang/IllegalArgumentException
   }

   public static @Nullable HitResult b(@Nullable la var0) {
      la var1 = var0;

      label34: {
         label35: {
            try {
               switch (var1) {
                  case null:
                     return null;
                  case lz var6:
                     break label35;
                  case lh var7:
                     break;
                  default:
                     break label34;
               }
            } catch (IllegalArgumentException var5) {
               throw a(var5);
            }

            lh var4 = (lh)var1;
            return new EntityHitResult(su.b(var4.L()), pi.m(var4.D()));
         }

         lz var3 = (lz)var1;
         return L(var3);
      }

      String.valueOf(var0.getClass());
      throw new IllegalArgumentException((String)null);
   }

   public static BlockHitResult L(lz param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/PI.a J
      // 03: ldc2_w 140395948197523
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6948953693862651577
      // 0b: lload 1
      // 0c: invokedynamic m (JJ)I bsm=a/PI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 3b
      // 17: invokevirtual a/lz.z ()La/IC;
      // 1a: getstatic a/IC.d La/IC;
      // 1d: if_acmpne 55
      // 20: goto 2d
      // 23: ldc2_w 6949019532695389251
      // 26: lload 1
      // 27: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/PI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: aload 0
      // 2e: goto 3b
      // 31: ldc2_w 6949019532695389251
      // 34: lload 1
      // 35: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/IllegalArgumentException; bsm=a/PI.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: athrow
      // 3b: invokevirtual a/lz.D ()La/mz;
      // 3e: invokestatic a/pi.m (La/mz;)Lnet/minecraft/world/phys/Vec3;
      // 41: aload 0
      // 42: invokevirtual a/lz.w ()La/iq;
      // 45: invokestatic a/pi.D (La/iq;)Lnet/minecraft/core/Direction;
      // 48: aload 0
      // 49: invokevirtual a/lz.b ()La/wX;
      // 4c: invokestatic a/pi.u (La/wX;)Lnet/minecraft/core/BlockPos;
      // 4f: invokestatic net/minecraft/world/phys/BlockHitResult.miss (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/core/Direction;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/BlockHitResult;
      // 52: goto 79
      // 55: new net/minecraft/world/phys/BlockHitResult
      // 58: dup
      // 59: aload 0
      // 5a: invokevirtual a/lz.D ()La/mz;
      // 5d: invokestatic a/pi.m (La/mz;)Lnet/minecraft/world/phys/Vec3;
      // 60: aload 0
      // 61: invokevirtual a/lz.w ()La/iq;
      // 64: invokestatic a/pi.D (La/iq;)Lnet/minecraft/core/Direction;
      // 67: aload 0
      // 68: invokevirtual a/lz.b ()La/wX;
      // 6b: invokestatic a/pi.u (La/wX;)Lnet/minecraft/core/BlockPos;
      // 6e: aload 0
      // 6f: invokevirtual a/lz.I ()Z
      // 72: aload 0
      // 73: invokevirtual a/lz.s ()Z
      // 76: invokespecial net/minecraft/world/phys/BlockHitResult.<init> (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/core/Direction;Lnet/minecraft/core/BlockPos;ZZ)V
      // 79: areturn
      // try (8 -> 14): 15 java/lang/IllegalArgumentException
      // try (11 -> 20): 21 java/lang/IllegalArgumentException
   }

   static {
      a();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
         case 0 -> 38;
         case 1 -> 44;
         case 2 -> 45;
         case 3 -> 63;
         case 4 -> 3;
         case 5 -> 31;
         case 6 -> 18;
         case 7 -> 20;
         case 8 -> 59;
         case 9 -> 14;
         case 10 -> 54;
         case 11 -> 58;
         case 12 -> 61;
         case 13 -> 53;
         case 14 -> 46;
         case 15 -> 43;
         case 16 -> 40;
         case 17 -> 50;
         case 18 -> 32;
         case 19 -> 57;
         case 20 -> 13;
         case 21 -> 9;
         case 22 -> 15;
         case 23 -> 4;
         case 24 -> 41;
         case 25 -> 29;
         case 26 -> 27;
         case 27 -> 30;
         case 28 -> 22;
         case 29 -> 8;
         case 30 -> 51;
         case 31 -> 24;
         case 32 -> 37;
         case 33 -> 36;
         case 34 -> 16;
         case 35 -> 52;
         case 36 -> 5;
         case 37 -> 1;
         case 38 -> 48;
         case 39 -> 17;
         case 40 -> 21;
         case 41 -> 2;
         case 42 -> 12;
         case 43 -> 56;
         case 44 -> 11;
         case 45 -> 55;
         case 46 -> 35;
         case 47 -> 39;
         case 48 -> 62;
         case 49 -> 25;
         case 50 -> 28;
         case 51 -> 26;
         case 52 -> 60;
         case 53 -> 42;
         case 54 -> 34;
         case 55 -> 0;
         case 56 -> 47;
         case 57 -> 7;
         case 58 -> 49;
         case 59 -> 23;
         case 60 -> 10;
         case 61 -> 6;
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
      b[0] = "8X*[";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "@\u0012\u0016{";
      b[3] = "ah\r\u001d18jg\u001cRV8gl\u001c\u001ds\u0015yn\u000e\u0011z:\u007fL\u0003\u001fz$\u007f`\u0014\u0012";
      b[4] = "9s\u0006?[K2|\u0017p:E9w\u0013*";
      b[5] = "eiu\nf. qdi\u0007Oee+\u0017,+dgd\r^";
      b[6] = ")aub2%lyd\u0001zD)m+\u007fx (ode\n";
      b[7] = "\u000b\u0017G*zLO_DlJF1\u0017\u0010c:^\u000f\u0017\u001a,+/\u000bGK\";\u0011\u000bM\u00043J";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, PI.class.getClassLoader());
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
            var12 = b(285647583645133L, 0L);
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
            var23 = b(285647583645133L, 0L);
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
            var23 = b(285647583645133L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'w' && var8 != 'D' && var8 != 225 && var8 != 232) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'm') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'w') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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
         throw new RuntimeException("a/PI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
