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
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.BlockHitResult;

class nA extends BlockPlaceContext {
   private final yX e;
   private final boolean h;
   private static final long a = odd.Cn(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   nA(Player var1, BlockHitResult var2, ItemStack var3, yX var4, boolean var5) {
      super(var1, InteractionHand.MAIN_HAND, var3, var2);
      this.e = var4;
      this.h = var5;
      this.replaceClicked = true;
      this.replaceClicked = var1.level().getBlockState(var2.getBlockPos()).canBeReplaced(this);
   }

   public Direction getNearestLookingDirection() {
      return pi.D(this.e.v());
   }

   public Direction getNearestLookingVerticalDirection() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/nA.a J
      // 03: ldc2_w 49309127061941
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5938592870873736515
      // 0b: lload 1
      // 0c: invokedynamic Ù (JJ)I bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/nA.e La/yX;
      // 15: invokevirtual a/yX.v ()La/iq;
      // 18: invokestatic a/pi.D (La/iq;)Lnet/minecraft/core/Direction;
      // 1b: astore 4
      // 1d: istore 3
      // 1e: aload 4
      // 20: invokevirtual net/minecraft/core/Direction.getAxis ()Lnet/minecraft/core/Direction$Axis;
      // 23: invokevirtual net/minecraft/core/Direction$Axis.isVertical ()Z
      // 26: iload 3
      // 27: ifeq 52
      // 2a: ifeq 49
      // 2d: goto 3a
      // 30: ldc2_w -5938820601708672980
      // 33: lload 1
      // 34: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 4
      // 3c: goto 68
      // 3f: ldc2_w -5938820601708672980
      // 42: lload 1
      // 43: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: aload 0
      // 4a: getfield a/nA.e La/yX;
      // 4d: invokevirtual a/yX.z ()F
      // 50: fconst_0
      // 51: fcmpl
      // 52: ifle 65
      // 55: getstatic net/minecraft/core/Direction.DOWN Lnet/minecraft/core/Direction;
      // 58: goto 68
      // 5b: ldc2_w -5938820601708672980
      // 5e: lload 1
      // 5f: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: getstatic net/minecraft/core/Direction.UP Lnet/minecraft/core/Direction;
      // 68: areturn
      // try (13 -> 19): 20 a/Pl
      // try (18 -> 26): 26 a/Pl
      // try (35 -> 38): 38 a/Pl
   }

   public Direction[] getNearestLookingDirections() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/nA.a J
      // 03: ldc2_w 61225430551920
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 135510228976789
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 1247772288169666168
      // 13: lload 1
      // 14: invokedynamic Ù (JJ)I bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: lload 3
      // 1b: bipush 1
      // 1c: anewarray 126
      // 1f: dup_x2
      // 20: dup_x2
      // 21: pop
      // 22: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25: bipush 0
      // 26: swap
      // 27: aastore
      // 28: invokevirtual a/nA.B ([Ljava/lang/Object;)[Lnet/minecraft/core/Direction;
      // 2b: astore 6
      // 2d: istore 5
      // 2f: aload 0
      // 30: iload 5
      // 32: ifeq 56
      // 35: getfield a/nA.replaceClicked Z
      // 38: ifeq 55
      // 3b: goto 48
      // 3e: ldc2_w 1247507367246476521
      // 41: lload 1
      // 42: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 6
      // 4a: areturn
      // 4b: ldc2_w 1247507367246476521
      // 4e: lload 1
      // 4f: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: aload 0
      // 56: invokevirtual a/nA.getClickedFace ()Lnet/minecraft/core/Direction;
      // 59: invokevirtual net/minecraft/core/Direction.getOpposite ()Lnet/minecraft/core/Direction;
      // 5c: astore 7
      // 5e: bipush 1
      // 5f: istore 8
      // 61: iload 8
      // 63: aload 6
      // 65: arraylength
      // 66: if_icmpge e1
      // 69: aload 6
      // 6b: iload 5
      // 6d: ifeq e3
      // 70: iload 5
      // 72: ifeq c3
      // 75: goto 82
      // 78: ldc2_w 1247507367246476521
      // 7b: lload 1
      // 7c: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: iload 8
      // 84: aaload
      // 85: aload 7
      // 87: if_acmpeq a9
      // 8a: goto 97
      // 8d: ldc2_w 1247507367246476521
      // 90: lload 1
      // 91: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: athrow
      // 97: iload 5
      // 99: ifne cc
      // 9c: goto a9
      // 9f: ldc2_w 1247507367246476521
      // a2: lload 1
      // a3: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: aload 6
      // ab: bipush 0
      // ac: aload 6
      // ae: bipush 1
      // af: iload 8
      // b1: invokestatic java/lang/System.arraycopy (Ljava/lang/Object;ILjava/lang/Object;II)V
      // b4: aload 6
      // b6: goto c3
      // b9: ldc2_w 1247507367246476521
      // bc: lload 1
      // bd: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: athrow
      // c3: bipush 0
      // c4: aload 7
      // c6: aastore
      // c7: iload 5
      // c9: ifne e1
      // cc: iinc 8 1
      // cf: iload 5
      // d1: ifne 61
      // d4: goto e1
      // d7: ldc2_w 1247507367246476521
      // da: lload 1
      // db: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0: athrow
      // e1: aload 6
      // e3: areturn
      // try (27 -> 32): 33 a/Pl
      // try (30 -> 39): 39 a/Pl
      // try (53 -> 58): 59 a/Pl
      // try (56 -> 67): 68 a/Pl
      // try (63 -> 74): 75 a/Pl
      // try (72 -> 86): 87 a/Pl
      // try (91 -> 99): 100 a/Pl
   }

   private Direction[] B(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      iq[] var5 = this.e.G();
      int var10000 = a<"Ù">(-3898740096216842548L, var2);
      Direction[] var6 = new Direction[var5.length];
      int var4 = var10000;
      int var7 = 0;

      label33:
      while (var7 < var5.length) {
         do {
            try {
               int var10001 = var4;
               if (9021730479052010930L > var2) {
                  if (var4 == 0) {
                     return var6;
                  }

                  var10001 = var7;
               }

               var6[var10001] = pi.D(var5[var7]);
               var7++;
               if (var4 != 0) {
                  continue label33;
               }
            } catch (Pl var8) {
               throw a<"Ù">(var8, -3898965443059553187L, var2);
            }
         } while (1L >= var2);

         return var6;
      }

      return var6;
   }

   public Direction getHorizontalDirection() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/nA.a J
      // 03: ldc2_w 90348581151858
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -553122539779419242
      // 0b: lload 1
      // 0c: invokedynamic Ù (JJ)I bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/nA.e La/yX;
      // 15: invokevirtual a/yX.v ()La/iq;
      // 18: invokestatic a/pi.D (La/iq;)Lnet/minecraft/core/Direction;
      // 1b: astore 4
      // 1d: istore 3
      // 1e: aload 4
      // 20: iload 3
      // 21: ifne 49
      // 24: invokevirtual net/minecraft/core/Direction.getAxis ()Lnet/minecraft/core/Direction$Axis;
      // 27: invokevirtual net/minecraft/core/Direction$Axis.isHorizontal ()Z
      // 2a: ifeq 4c
      // 2d: goto 3a
      // 30: ldc2_w -553260148496835093
      // 33: lload 1
      // 34: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 4
      // 3c: goto 49
      // 3f: ldc2_w -553260148496835093
      // 42: lload 1
      // 43: invokedynamic Ù (Ljava/lang/Object;JJ)La/Pl; bsm=a/nA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: goto 57
      // 4c: aload 0
      // 4d: getfield a/nA.e La/yX;
      // 50: invokevirtual a/yX.X ()F
      // 53: f2d
      // 54: invokestatic net/minecraft/core/Direction.fromYRot (D)Lnet/minecraft/core/Direction;
      // 57: areturn
      // try (13 -> 19): 20 a/Pl
      // try (16 -> 25): 26 a/Pl
   }

   public boolean isSecondaryUseActive() {
      return this.h;
   }

   public float getRotation() {
      return this.e.X();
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
         case 1 -> 59;
         case 2 -> 8;
         case 3 -> 32;
         case 4 -> 24;
         case 5 -> 38;
         case 6 -> 33;
         case 7 -> 5;
         case 8 -> 31;
         case 9 -> 16;
         case 10 -> 55;
         case 11 -> 52;
         case 12 -> 9;
         case 13 -> 12;
         case 14 -> 3;
         case 15 -> 63;
         case 16 -> 48;
         case 17 -> 28;
         case 18 -> 56;
         case 19 -> 37;
         case 20 -> 29;
         case 21 -> 23;
         case 22 -> 17;
         case 23 -> 20;
         case 24 -> 53;
         case 25 -> 21;
         case 26 -> 30;
         case 27 -> 46;
         case 28 -> 22;
         case 29 -> 0;
         case 30 -> 4;
         case 31 -> 41;
         case 32 -> 26;
         case 33 -> 57;
         case 34 -> 35;
         case 35 -> 60;
         case 36 -> 43;
         case 37 -> 10;
         case 38 -> 15;
         case 39 -> 47;
         case 40 -> 49;
         case 41 -> 42;
         case 42 -> 11;
         case 43 -> 61;
         case 44 -> 58;
         case 45 -> 54;
         case 46 -> 18;
         case 47 -> 25;
         case 48 -> 14;
         case 49 -> 62;
         case 50 -> 44;
         case 51 -> 27;
         case 52 -> 19;
         case 53 -> 34;
         case 54 -> 13;
         case 55 -> 51;
         case 56 -> 36;
         case 57 -> 40;
         case 58 -> 50;
         case 59 -> 6;
         case 60 -> 7;
         case 61 -> 1;
         case 62 -> 39;
         default -> 2;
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
      b[0] = "`\u0016\u0014\u000f";
      b[1] = "lcO\\";
      b[2] = "#cwh";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "@\t2)/SK\u0006#fN]@\r'<";
      b[5] = "zT\u000b\u0013JB _K)[/6\b\bPU\u0014z\u001f\u0007)CHy\u0016Q\u0012\u000f_vo";
      b[6] = "I\u0013;pZ/\r\u0017pekOpJ0/S-\u0002Ort\u0015\u0016";
      b[7] = "#V1r\u001d#gRzg,j\u001a\u000f:-\u0014!h\nxvR\u001a";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, nA.class.getClassLoader());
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
            var12 = b(289353018433146L, 0L);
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
            var23 = b(289353018433146L, 0L);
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
            var23 = b(289353018433146L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 233 && var8 != 'C' && var8 != 240 && var8 != 'i') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 164) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 217) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 233) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 240) {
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
         throw new RuntimeException("a/nA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
