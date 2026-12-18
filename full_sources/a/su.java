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
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jspecify.annotations.Nullable;

public class su {
   private static final fe<Entity, tf> w;
   private static final long a = odd.co(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[8];
   private static final String[] c = new String[8];

   public static @Nullable SI f(@Nullable Entity var0) {
      long var1 = a ^ 24624348198634L;
      long var3 = var1 ^ 34238329650242L;
      return I(new Object[]{var3, var0});
   }

   public static @Nullable zr P(@Nullable LivingEntity var0) {
      long var1 = a ^ 36900807028601L;
      long var3 = var1 ^ 44845188097489L;
      return (zr)I(new Object[]{var3, var0});
   }

   public static @Nullable CEs K(@Nullable Player var0) {
      long var1 = a ^ 111302931500312L;
      long var3 = var1 ^ 119281128753072L;
      return (CEs)I(new Object[]{var3, var0});
   }

   public static @Nullable z1 q(@Nullable LocalPlayer var0) {
      long var1 = a ^ 101765701406278L;
      long var3 = var1 ^ 94321147938030L;
      return (z1)I(new Object[]{var3, var0});
   }

   public static @Nullable Entity b(@Nullable SI param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/su.a J
      // 03: ldc2_w 9963448801967
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7167322365024783931
      // 0b: lload 1
      // 0c: invokedynamic ò (JJ)I bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 36
      // 17: ifnonnull 35
      // 1a: goto 27
      // 1d: ldc2_w -7167407161196807010
      // 20: lload 1
      // 21: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: aconst_null
      // 28: goto 3c
      // 2b: ldc2_w -7167407161196807010
      // 2e: lload 1
      // 2f: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: checkcast a/tf
      // 39: invokevirtual a/tf.m ()Lnet/minecraft/world/entity/Entity;
      // 3c: areturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 19): 19 a/Pl
   }

   public static @Nullable LivingEntity U(@Nullable zr param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/su.a J
      // 03: ldc2_w 92692161979118
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7262567914573449604
      // 0b: lload 1
      // 0c: invokedynamic ò (JJ)I bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 36
      // 17: ifnonnull 35
      // 1a: goto 27
      // 1d: ldc2_w 7262367120216098015
      // 20: lload 1
      // 21: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: aconst_null
      // 28: goto 3c
      // 2b: ldc2_w 7262367120216098015
      // 2e: lload 1
      // 2f: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: checkcast a/tj
      // 39: invokevirtual a/tj.y ()Lnet/minecraft/world/entity/LivingEntity;
      // 3c: areturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 19): 19 a/Pl
   }

   public static @Nullable Player H(@Nullable CEs param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/su.a J
      // 03: ldc2_w 99654784405978
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6340467826061081264
      // 0b: lload 1
      // 0c: invokedynamic ò (JJ)I bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 36
      // 17: ifnonnull 35
      // 1a: goto 27
      // 1d: ldc2_w 6340244209350490091
      // 20: lload 1
      // 21: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: aconst_null
      // 28: goto 3c
      // 2b: ldc2_w 6340244209350490091
      // 2e: lload 1
      // 2f: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: checkcast a/tp
      // 39: invokevirtual a/tp.Q ()Lnet/minecraft/world/entity/player/Player;
      // 3c: areturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 19): 19 a/Pl
   }

   public static @Nullable LocalPlayer K(@Nullable z1 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/su.a J
      // 03: ldc2_w 100178184970250
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2751015394990734177
      // 0b: lload 1
      // 0c: invokedynamic ò (JJ)I bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 36
      // 17: ifnonnull 35
      // 1a: goto 27
      // 1d: ldc2_w 2750876087536272955
      // 20: lload 1
      // 21: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: athrow
      // 27: aconst_null
      // 28: goto 3c
      // 2b: ldc2_w 2750876087536272955
      // 2e: lload 1
      // 2f: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: athrow
      // 35: aload 0
      // 36: checkcast a/t7
      // 39: invokevirtual a/t7.l ()Lnet/minecraft/client/player/LocalPlayer;
      // 3c: areturn
      // try (8 -> 12): 13 a/Pl
      // try (11 -> 19): 19 a/Pl
   }

   private static @Nullable tf I(Object @Nullable [] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast net/minecraft/world/entity/Entity
      // 07: astore 3
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: pop
      // 13: getstatic a/su.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: lload 1
      // 1a: dup2
      // 1b: ldc2_w 7494410859529
      // 1e: lxor
      // 1f: lstore 4
      // 21: pop2
      // 22: ldc2_w 768353007529797604
      // 25: lload 1
      // 26: invokedynamic ò (JJ)I bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: istore 6
      // 2d: aload 3
      // 2e: iload 6
      // 30: ifeq 6c
      // 33: ifnonnull 51
      // 36: goto 43
      // 39: ldc2_w 768272327012215487
      // 3c: lload 1
      // 3d: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: athrow
      // 43: aconst_null
      // 44: goto 6f
      // 47: ldc2_w 768272327012215487
      // 4a: lload 1
      // 4b: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: athrow
      // 51: getstatic a/su.w La/fe;
      // 54: lload 4
      // 56: aload 3
      // 57: bipush 2
      // 58: anewarray 4
      // 5b: dup_x1
      // 5c: swap
      // 5d: bipush 1
      // 5e: swap
      // 5f: aastore
      // 60: dup_x2
      // 61: dup_x2
      // 62: pop
      // 63: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 66: bipush 0
      // 67: swap
      // 68: aastore
      // 69: invokevirtual a/fe.s ([Ljava/lang/Object;)Ljava/lang/Object;
      // 6c: checkcast a/tf
      // 6f: areturn
      // try (27 -> 31): 32 a/Pl
      // try (30 -> 38): 38 a/Pl
   }

   private static tf M(short param0, int param1, short param2, Entity param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: iload 0
      // 01: i2l
      // 02: bipush 48
      // 04: lshl
      // 05: iload 1
      // 06: i2l
      // 07: bipush 32
      // 09: lshl
      // 0a: bipush 16
      // 0c: lushr
      // 0d: lor
      // 0e: iload 2
      // 0f: i2l
      // 10: bipush 48
      // 12: lshl
      // 13: bipush 48
      // 15: lushr
      // 16: lor
      // 17: getstatic a/su.a J
      // 1a: lxor
      // 1b: lstore 4
      // 1d: aload 3
      // 1e: dup
      // 1f: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 22: pop
      // 23: astore 7
      // 25: ldc2_w -8578522808351255106
      // 28: lload 4
      // 2a: invokedynamic ò (JJ)I bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: bipush 0
      // 30: istore 8
      // 32: istore 6
      // 34: aload 7
      // 36: iload 6
      // 38: ifne 7b
      // 3b: iload 8
      // 3d: invokedynamic typeSwitch (Lnet/minecraft/world/entity/Entity;I)I bsm=java/lang/runtime/SwitchBootstraps.typeSwitch (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ net/minecraft/client/player/LocalPlayer, net/minecraft/world/entity/player/Player, net/minecraft/world/entity/LivingEntity, net/minecraft/world/entity/projectile/Projectile ]
      // 42: tableswitch 131 0 3 41 74 93 112
      // 60: ldc2_w -8578666642721347356
      // 63: lload 4
      // 65: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: aload 7
      // 6d: goto 7b
      // 70: ldc2_w -8578666642721347356
      // 73: lload 4
      // 75: invokedynamic ò (Ljava/lang/Object;JJ)La/Pl; bsm=a/su.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: checkcast net/minecraft/client/player/LocalPlayer
      // 7e: astore 9
      // 80: new a/t7
      // 83: dup
      // 84: aload 9
      // 86: invokespecial a/t7.<init> (Lnet/minecraft/client/player/LocalPlayer;)V
      // 89: goto cd
      // 8c: aload 7
      // 8e: checkcast net/minecraft/world/entity/player/Player
      // 91: astore 10
      // 93: new a/tp
      // 96: dup
      // 97: aload 10
      // 99: invokespecial a/tp.<init> (Lnet/minecraft/world/entity/player/Player;)V
      // 9c: goto cd
      // 9f: aload 7
      // a1: checkcast net/minecraft/world/entity/LivingEntity
      // a4: astore 11
      // a6: new a/tj
      // a9: dup
      // aa: aload 11
      // ac: invokespecial a/tj.<init> (Lnet/minecraft/world/entity/LivingEntity;)V
      // af: goto cd
      // b2: aload 7
      // b4: checkcast net/minecraft/world/entity/projectile/Projectile
      // b7: astore 12
      // b9: new a/td
      // bc: dup
      // bd: aload 12
      // bf: invokespecial a/td.<init> (Lnet/minecraft/world/entity/projectile/Projectile;)V
      // c2: goto cd
      // c5: new a/tf
      // c8: dup
      // c9: aload 3
      // ca: invokespecial a/tf.<init> (Lnet/minecraft/world/entity/Entity;)V
      // cd: areturn
      // try (32 -> 38): 38 a/Pl
      // try (35 -> 43): 44 a/Pl
   }

   static {
      long var0 = a ^ 74532719993580L;
      long var10001 = var0 ^ 84872630184479L;
      int var2 = (int)((var0 ^ 84872630184479L) >>> 48);
      int var3 = (int)((var0 ^ 84872630184479L) << 16 >>> 32);
      int var4 = (int)(var10001 << 48 >>> 48);
      long var5 = var0 ^ 24483208377820L;
      a();
      w = new fe<>(var5, su::M);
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
         case 0 -> 6;
         case 1 -> 8;
         case 2 -> 35;
         case 3 -> 63;
         case 4 -> 44;
         case 5 -> 21;
         case 6 -> 30;
         case 7 -> 10;
         case 8 -> 16;
         case 9 -> 1;
         case 10 -> 12;
         case 11 -> 18;
         case 12 -> 38;
         case 13 -> 14;
         case 14 -> 41;
         case 15 -> 62;
         case 16 -> 36;
         case 17 -> 26;
         case 18 -> 27;
         case 19 -> 5;
         case 20 -> 59;
         case 21 -> 19;
         case 22 -> 11;
         case 23 -> 50;
         case 24 -> 55;
         case 25 -> 60;
         case 26 -> 2;
         case 27 -> 20;
         case 28 -> 7;
         case 29 -> 37;
         case 30 -> 33;
         case 31 -> 22;
         case 32 -> 32;
         case 33 -> 31;
         case 34 -> 17;
         case 35 -> 54;
         case 36 -> 46;
         case 37 -> 23;
         case 38 -> 48;
         case 39 -> 24;
         case 40 -> 58;
         case 41 -> 28;
         case 42 -> 4;
         case 43 -> 34;
         case 44 -> 29;
         case 45 -> 0;
         case 46 -> 42;
         case 47 -> 3;
         case 48 -> 56;
         case 49 -> 25;
         case 50 -> 9;
         case 51 -> 47;
         case 52 -> 53;
         case 53 -> 57;
         case 54 -> 45;
         case 55 -> 15;
         case 56 -> 49;
         case 57 -> 52;
         case 58 -> 39;
         case 59 -> 51;
         case 60 -> 43;
         case 61 -> 61;
         case 62 -> 13;
         default -> 40;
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
      b[0] = "o#X\u0010";
      b[1] = "fWii";
      b[2] = "I\u0001~\b";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = "\u001bKUY*>\u0010DD\u0016K0\u001bO@L";
      b[5] = "\fqPt/BJcT\u0018~~Ca\t(jFSm\n\u0018f\u001fW0\u0011 v\u0013T\u0000";
      b[6] = "\u0006W^14%X\fXaR\u001d?\t\n59\"QPP5.D";
      b[7] = "E e*C)\u001b{cz%8|~1.N.\u0012'k.YH";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, su.class.getClassLoader());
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
            var12 = b(308398116934000L, 0L);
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
            var23 = b(308398116934000L, 0L);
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
            var23 = b(308398116934000L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 165 && var8 != 248 && var8 != 'e') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 242) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 165) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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
         throw new RuntimeException("a/su" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
