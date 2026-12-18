package a;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Predicate;
import net.minecraft.client.player.LocalPlayer;
import org.jspecify.annotations.Nullable;

public class Hi implements Np {
   private static final Cd[] S;
   private static final long a = odd.Go(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   @Override
   public z1 j(int var1, CEs var2, @Nullable Cd var3, Predicate<? super z1> var4, boolean var5) {
      long var6 = a ^ 97087440720799L;
      long var8 = var6 ^ 84107462180343L;
      Object[] var10007 = new Object[]{null, null, su.H(var2), var3, var4, var5};
      var10007[1] = var8;
      var10007[0] = var1;
      return su.q(h(var10007));
   }

   private static LocalPlayer h(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast net/minecraft/world/entity/player/Player
      // 011: astore 3
      // 012: dup
      // 013: bipush 5
      // 014: aaload
      // 015: checkcast java/lang/Boolean
      // 018: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01b: istore 4
      // 01d: dup
      // 01e: bipush 0
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 6
      // 028: dup
      // 029: bipush 3
      // 02a: aaload
      // 02b: checkcast a/Cd
      // 02e: astore 7
      // 030: pop
      // 031: getstatic a/Hi.a J
      // 034: lload 1
      // 035: lxor
      // 036: lstore 1
      // 037: lload 1
      // 038: dup2
      // 039: ldc2_w 107276510212138
      // 03c: lxor
      // 03d: lstore 8
      // 03f: pop2
      // 040: ldc2_w 7955966513042125730
      // 043: lload 1
      // 044: invokedynamic ª (JJ)I bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: aload 3
      // 04a: invokevirtual net/minecraft/world/entity/player/Player.getDeltaMovement ()Lnet/minecraft/world/phys/Vec3;
      // 04d: astore 11
      // 04f: new net/minecraft/world/phys/Vec3
      // 052: dup
      // 053: aload 11
      // 055: getfield net/minecraft/world/phys/Vec3.x D
      // 058: aload 11
      // 05a: getfield net/minecraft/world/phys/Vec3.y D
      // 05d: aload 11
      // 05f: getfield net/minecraft/world/phys/Vec3.z D
      // 062: invokespecial net/minecraft/world/phys/Vec3.<init> (DDD)V
      // 065: astore 12
      // 067: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 06a: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 06d: invokevirtual net/minecraft/client/player/LocalPlayer.getDeltaMovement ()Lnet/minecraft/world/phys/Vec3;
      // 070: astore 13
      // 072: istore 10
      // 074: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 077: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 07a: ifnull 0a0
      // 07d: new net/minecraft/world/phys/Vec3
      // 080: dup
      // 081: aload 13
      // 083: getfield net/minecraft/world/phys/Vec3.x D
      // 086: aload 13
      // 088: getfield net/minecraft/world/phys/Vec3.y D
      // 08b: aload 13
      // 08d: getfield net/minecraft/world/phys/Vec3.z D
      // 090: invokespecial net/minecraft/world/phys/Vec3.<init> (DDD)V
      // 093: goto 0a1
      // 096: ldc2_w 7956031369614245053
      // 099: lload 1
      // 09a: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: aconst_null
      // 0a1: astore 14
      // 0a3: bipush 1
      // 0a4: invokestatic a/Dr.y (Z)V
      // 0a7: aload 7
      // 0a9: astore 15
      // 0ab: new a/MJ
      // 0ae: dup
      // 0af: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 0b2: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 0b5: getfield net/minecraft/client/Minecraft.level Lnet/minecraft/client/multiplayer/ClientLevel;
      // 0b8: invokestatic a/Ge.D ()La/Ge;
      // 0bb: new net/minecraft/stats/StatsCounter
      // 0be: dup
      // 0bf: invokespecial net/minecraft/stats/StatsCounter.<init> ()V
      // 0c2: new net/minecraft/client/ClientRecipeBook
      // 0c5: dup
      // 0c6: invokespecial net/minecraft/client/ClientRecipeBook.<init> ()V
      // 0c9: getstatic net/minecraft/world/entity/player/Input.EMPTY Lnet/minecraft/world/entity/player/Input;
      // 0cc: bipush 0
      // 0cd: getstatic net/minecraft/client/multiplayer/chat/ChatAbilities.NO_RESTRICTIONS Lnet/minecraft/client/multiplayer/chat/ChatAbilities;
      // 0d0: aload 15
      // 0d2: invokespecial a/MJ.<init> (Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/client/multiplayer/ClientPacketListener;Lnet/minecraft/stats/StatsCounter;Lnet/minecraft/client/ClientRecipeBook;Lnet/minecraft/world/entity/player/Input;ZLnet/minecraft/client/multiplayer/chat/ChatAbilities;La/Cd;)V
      // 0d5: astore 16
      // 0d7: aload 7
      // 0d9: iload 10
      // 0db: ifne 0f0
      // 0de: ifnull 0ff
      // 0e1: goto 0ee
      // 0e4: ldc2_w 7956031369614245053
      // 0e7: lload 1
      // 0e8: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 7
      // 0f0: astore 17
      // 0f2: ldc2_w 5169883885776338163
      // 0f5: lload 1
      // 0f6: lcmp
      // 0f7: iflt 1b0
      // 0fa: iload 10
      // 0fc: ifeq 198
      // 0ff: aload 3
      // 100: iload 10
      // 102: ifne 17f
      // 105: goto 112
      // 108: ldc2_w 7956031369614245053
      // 10b: lload 1
      // 10c: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 115: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 118: if_acmpne 171
      // 11b: goto 128
      // 11e: ldc2_w 7956031369614245053
      // 121: lload 1
      // 122: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: aload 3
      // 129: checkcast net/minecraft/client/player/LocalPlayer
      // 12c: astore 18
      // 12e: iload 10
      // 130: aload 18
      // 132: getfield net/minecraft/client/player/LocalPlayer.input Lnet/minecraft/client/player/ClientInput;
      // 135: astore 19
      // 137: aload 19
      // 139: invokevirtual net/minecraft/client/player/ClientInput.getMoveVector ()Lnet/minecraft/world/phys/Vec2;
      // 13c: astore 20
      // 13e: new a/Cd
      // 141: dup
      // 142: aload 20
      // 144: getfield net/minecraft/world/phys/Vec2.y F
      // 147: aload 20
      // 149: getfield net/minecraft/world/phys/Vec2.x F
      // 14c: invokespecial a/Cd.<init> (FF)V
      // 14f: astore 17
      // 151: aload 17
      // 153: aload 19
      // 155: getfield net/minecraft/client/player/ClientInput.keyPresses Lnet/minecraft/world/entity/player/Input;
      // 158: invokevirtual net/minecraft/world/entity/player/Input.jump ()Z
      // 15b: putfield a/Cd.G Z
      // 15e: lload 1
      // 15f: lconst_1
      // 160: lcmp
      // 161: ifle 1b7
      // 164: aload 17
      // 166: aload 18
      // 168: invokevirtual net/minecraft/client/player/LocalPlayer.isShiftKeyDown ()Z
      // 16b: putfield a/Cd.E Z
      // 16e: ifeq 198
      // 171: aload 3
      // 172: goto 17f
      // 175: ldc2_w 7956031369614245053
      // 178: lload 1
      // 179: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: athrow
      // 17f: lload 8
      // 181: bipush 2
      // 182: anewarray 4
      // 185: dup_x2
      // 186: dup_x2
      // 187: pop
      // 188: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18b: bipush 1
      // 18c: swap
      // 18d: aastore
      // 18e: dup_x1
      // 18f: swap
      // 190: bipush 0
      // 191: swap
      // 192: aastore
      // 193: invokestatic a/Hi.j ([Ljava/lang/Object;)La/Cd;
      // 196: astore 17
      // 198: aload 16
      // 19a: lload 1
      // 19b: ldc2_w 1820090586887073603
      // 19e: lcmp
      // 19f: ifge 24d
      // 1a2: new a/Dj
      // 1a5: dup
      // 1a6: aload 17
      // 1a8: aload 16
      // 1aa: invokespecial a/Dj.<init> (La/Cd;Lnet/minecraft/client/player/LocalPlayer;)V
      // 1ad: putfield net/minecraft/client/player/LocalPlayer.input Lnet/minecraft/client/player/ClientInput;
      // 1b0: iload 10
      // 1b2: aload 16
      // 1b4: invokevirtual net/minecraft/client/player/LocalPlayer.resetPos ()V
      // 1b7: ifne 24b
      // 1ba: aload 16
      // 1bc: ldc2_w 5676948969478288543
      // 1bf: lload 1
      // 1c0: lcmp
      // 1c1: ifle 232
      // 1c4: aload 3
      // 1c5: invokevirtual net/minecraft/client/player/LocalPlayer.copyPosition (Lnet/minecraft/world/entity/Entity;)V
      // 1c8: aload 16
      // 1ca: aload 3
      // 1cb: invokevirtual net/minecraft/client/player/LocalPlayer.restoreFrom (Lnet/minecraft/world/entity/Entity;)V
      // 1ce: aload 16
      // 1d0: aload 3
      // 1d1: invokevirtual net/minecraft/world/entity/player/Player.getId ()I
      // 1d4: invokevirtual net/minecraft/client/player/LocalPlayer.setId (I)V
      // 1d7: aload 3
      // 1d8: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 1db: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 1de: if_acmpne 230
      // 1e1: goto 1ee
      // 1e4: ldc2_w 7956031369614245053
      // 1e7: lload 1
      // 1e8: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: iload 4
      // 1f0: ifeq 214
      // 1f3: goto 200
      // 1f6: ldc2_w 7956031369614245053
      // 1f9: lload 1
      // 1fa: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: athrow
      // 200: aload 3
      // 201: invokestatic a/su.K (Lnet/minecraft/world/entity/player/Player;)La/CEs;
      // 204: invokestatic a/TU.S (La/SI;)La/TU;
      // 207: goto 21a
      // 20a: ldc2_w 7956031369614245053
      // 20d: lload 1
      // 20e: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: athrow
      // 214: invokestatic a/_P.n ()La/ER;
      // 217: invokevirtual a/ER.y ()La/TU;
      // 21a: astore 18
      // 21c: aload 16
      // 21e: aload 18
      // 220: invokevirtual a/TU.b ()F
      // 223: invokevirtual net/minecraft/client/player/LocalPlayer.setYRot (F)V
      // 226: aload 16
      // 228: aload 18
      // 22a: invokevirtual a/TU.i ()F
      // 22d: invokevirtual net/minecraft/client/player/LocalPlayer.setXRot (F)V
      // 230: aload 16
      // 232: aload 3
      // 233: iload 10
      // 235: ifne 26b
      // 238: invokevirtual net/minecraft/world/entity/player/Player.onGround ()Z
      // 23b: invokevirtual net/minecraft/client/player/LocalPlayer.setOnGround (Z)V
      // 23e: goto 24b
      // 241: ldc2_w 7956031369614245053
      // 244: lload 1
      // 245: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: athrow
      // 24b: aload 16
      // 24d: aload 3
      // 24e: lconst_0
      // 24f: lload 1
      // 250: lcmp
      // 251: ifge 25e
      // 254: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 257: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 25a: if_acmpne 271
      // 25d: aload 3
      // 25e: goto 26b
      // 261: ldc2_w 7956031369614245053
      // 264: lload 1
      // 265: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: athrow
      // 26b: invokevirtual net/minecraft/world/entity/player/Player.getDeltaMovement ()Lnet/minecraft/world/phys/Vec3;
      // 26e: goto 274
      // 271: getstatic net/minecraft/world/phys/Vec3.ZERO Lnet/minecraft/world/phys/Vec3;
      // 274: invokevirtual net/minecraft/client/player/LocalPlayer.setDeltaMovement (Lnet/minecraft/world/phys/Vec3;)V
      // 277: aload 16
      // 279: aload 3
      // 27a: invokevirtual net/minecraft/world/entity/player/Player.getPose ()Lnet/minecraft/world/entity/Pose;
      // 27d: invokevirtual net/minecraft/client/player/LocalPlayer.setPose (Lnet/minecraft/world/entity/Pose;)V
      // 280: aload 16
      // 282: checkcast net/minecraft/world/entity/LivingEntity
      // 285: aload 3
      // 286: checkcast net/minecraft/world/entity/LivingEntity
      // 289: getfield net/minecraft/world/entity/LivingEntity.noJumpDelay I
      // 28c: putfield net/minecraft/world/entity/LivingEntity.noJumpDelay I
      // 28f: aload 16
      // 291: checkcast net/minecraft/world/entity/Entity
      // 294: aload 3
      // 295: invokevirtual net/minecraft/world/entity/player/Player.isUnderWater ()Z
      // 298: putfield net/minecraft/world/entity/Entity.wasEyeInWater Z
      // 29b: aload 16
      // 29d: checkcast net/minecraft/world/entity/Entity
      // 2a0: aload 3
      // 2a1: invokevirtual net/minecraft/world/entity/player/Player.isInWater ()Z
      // 2a4: putfield net/minecraft/world/entity/Entity.wasTouchingWater Z
      // 2a7: aload 16
      // 2a9: aload 3
      // 2aa: invokevirtual net/minecraft/world/entity/player/Player.isSprinting ()Z
      // 2ad: invokevirtual net/minecraft/client/player/LocalPlayer.setSprinting (Z)V
      // 2b0: aload 16
      // 2b2: aload 3
      // 2b3: invokevirtual net/minecraft/world/entity/player/Player.isShiftKeyDown ()Z
      // 2b6: invokevirtual net/minecraft/client/player/LocalPlayer.setShiftKeyDown (Z)V
      // 2b9: aload 16
      // 2bb: aload 3
      // 2bc: getfield net/minecraft/world/entity/player/Player.verticalCollision Z
      // 2bf: putfield net/minecraft/client/player/LocalPlayer.verticalCollision Z
      // 2c2: aload 16
      // 2c4: aload 3
      // 2c5: getfield net/minecraft/world/entity/player/Player.horizontalCollision Z
      // 2c8: putfield net/minecraft/client/player/LocalPlayer.horizontalCollision Z
      // 2cb: aload 16
      // 2cd: aload 3
      // 2ce: getfield net/minecraft/world/entity/player/Player.minorHorizontalCollision Z
      // 2d1: putfield net/minecraft/client/player/LocalPlayer.minorHorizontalCollision Z
      // 2d4: bipush 1
      // 2d5: invokestatic a/Dr.M (Z)V
      // 2d8: aload 16
      // 2da: invokestatic a/su.q (Lnet/minecraft/client/player/LocalPlayer;)La/z1;
      // 2dd: astore 18
      // 2df: bipush 0
      // 2e0: istore 19
      // 2e2: iload 19
      // 2e4: iload 6
      // 2e6: if_icmpge 373
      // 2e9: aload 16
      // 2eb: invokevirtual net/minecraft/client/player/LocalPlayer.setOldPosAndRot ()V
      // 2ee: iload 10
      // 2f0: ldc2_w 7140327950520109309
      // 2f3: lload 1
      // 2f4: lcmp
      // 2f5: iflt 370
      // 2f8: ifne 36e
      // 2fb: aload 16
      // 2fd: lconst_0
      // 2fe: lload 1
      // 2ff: lcmp
      // 300: ifgt 38f
      // 303: dup
      // 304: getfield net/minecraft/client/player/LocalPlayer.tickCount I
      // 307: bipush 1
      // 308: iadd
      // 309: putfield net/minecraft/client/player/LocalPlayer.tickCount I
      // 30c: aload 16
      // 30e: iload 10
      // 310: ifne 38f
      // 313: goto 320
      // 316: ldc2_w 7956031369614245053
      // 319: lload 1
      // 31a: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31f: athrow
      // 320: invokevirtual net/minecraft/client/player/LocalPlayer.tick ()V
      // 323: lload 1
      // 324: lconst_1
      // 325: lcmp
      // 326: ifle 361
      // 329: aload 0
      // 32a: bipush 4
      // 32b: aaload
      // 32c: checkcast java/util/function/Predicate
      // 32f: aload 18
      // 331: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 336: ifeq 35e
      // 339: goto 346
      // 33c: ldc2_w 7956031369614245053
      // 33f: lload 1
      // 340: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: athrow
      // 346: iload 10
      // 348: lconst_0
      // 349: lload 1
      // 34a: lcmp
      // 34b: ifgt 380
      // 34e: ifeq 373
      // 351: goto 35e
      // 354: ldc2_w 7956031369614245053
      // 357: lload 1
      // 358: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: athrow
      // 35e: iinc 19 1
      // 361: goto 36e
      // 364: ldc2_w 7956031369614245053
      // 367: lload 1
      // 368: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36d: athrow
      // 36e: iload 10
      // 370: ifeq 2e2
      // 373: ldc2_w 8017801855969882269
      // 376: lload 1
      // 377: lcmp
      // 378: ifle 2ee
      // 37b: bipush 0
      // 37c: invokestatic a/Dr.y (Z)V
      // 37f: bipush 0
      // 380: invokestatic a/Dr.M (Z)V
      // 383: aload 3
      // 384: aload 12
      // 386: invokevirtual net/minecraft/world/entity/player/Player.setDeltaMovement (Lnet/minecraft/world/phys/Vec3;)V
      // 389: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 38c: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 38f: ifnull 3bc
      // 392: aload 14
      // 394: ifnull 3bc
      // 397: goto 3a4
      // 39a: ldc2_w 7956031369614245053
      // 39d: lload 1
      // 39e: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: athrow
      // 3a4: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 3a7: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 3aa: aload 14
      // 3ac: invokevirtual net/minecraft/client/player/LocalPlayer.setDeltaMovement (Lnet/minecraft/world/phys/Vec3;)V
      // 3af: goto 3bc
      // 3b2: ldc2_w 7956031369614245053
      // 3b5: lload 1
      // 3b6: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bb: athrow
      // 3bc: aload 16
      // 3be: areturn
      // try (61 -> 74): 74 a/Pl
      // try (102 -> 106): 107 a/Pl
      // try (117 -> 122): 123 a/Pl
      // try (119 -> 130): 131 a/Pl
      // try (153 -> 168): 169 a/Pl
      // try (190 -> 223): 224 a/Pl
      // try (205 -> 230): 231 a/Pl
      // try (228 -> 239): 239 a/Pl
      // try (254 -> 260): 261 a/Pl
      // try (265 -> 275): 276 a/Pl
      // try (334 -> 355): 356 a/Pl
      // try (342 -> 372): 373 a/Pl
      // try (360 -> 383): 384 a/Pl
      // try (377 -> 389): 390 a/Pl
      // try (409 -> 412): 413 a/Pl
      // try (410 -> 421): 422 a/Pl
   }

   private static Cd j(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast net/minecraft/world/entity/player/Player
      // 007: astore 1
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 2
      // 012: pop
      // 013: getstatic a/Hi.a J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: ldc2_w -5306592521207501936
      // 01c: lload 2
      // 01d: invokedynamic ª (JJ)I bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: aload 1
      // 023: invokevirtual net/minecraft/world/entity/player/Player.getInterpolation ()Lnet/minecraft/world/entity/InterpolationHandler;
      // 026: checkcast net/minecraft/world/entity/InterpolationHandler
      // 029: getfield net/minecraft/world/entity/InterpolationHandler.previousTickPosition Lnet/minecraft/world/phys/Vec3;
      // 02c: astore 5
      // 02e: istore 4
      // 030: aload 5
      // 032: ifnonnull 059
      // 035: fconst_0
      // 036: fconst_0
      // 037: bipush 2
      // 038: anewarray 4
      // 03b: dup_x1
      // 03c: swap
      // 03d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 040: bipush 1
      // 041: swap
      // 042: aastore
      // 043: dup_x1
      // 044: swap
      // 045: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 048: bipush 0
      // 049: swap
      // 04a: aastore
      // 04b: invokestatic a/Hi.x ([Ljava/lang/Object;)La/Cd;
      // 04e: areturn
      // 04f: ldc2_w -5306375937429773169
      // 052: lload 2
      // 053: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: aload 1
      // 05a: invokevirtual net/minecraft/world/entity/player/Player.getInterpolation ()Lnet/minecraft/world/entity/InterpolationHandler;
      // 05d: astore 6
      // 05f: aload 6
      // 061: invokevirtual net/minecraft/world/entity/InterpolationHandler.position ()Lnet/minecraft/world/phys/Vec3;
      // 064: astore 7
      // 066: aload 7
      // 068: aload 5
      // 06a: invokevirtual net/minecraft/world/phys/Vec3.subtract (Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;
      // 06d: astore 8
      // 06f: aconst_null
      // 070: astore 9
      // 072: ldc2_w 1.7976931348623157E308
      // 075: dstore 10
      // 077: getstatic a/Hi.S [La/Cd;
      // 07a: astore 12
      // 07c: aload 12
      // 07e: arraylength
      // 07f: istore 13
      // 081: bipush 0
      // 082: istore 14
      // 084: iload 14
      // 086: iload 13
      // 088: if_icmpge 209
      // 08b: aload 12
      // 08d: iload 14
      // 08f: aaload
      // 090: iload 4
      // 092: ifne 20b
      // 095: astore 15
      // 097: aload 15
      // 099: aload 1
      // 09a: invokevirtual net/minecraft/world/entity/player/Player.onGround ()Z
      // 09d: iload 4
      // 09f: ifne 0b3
      // 0a2: ifne 0b6
      // 0a5: goto 0b2
      // 0a8: ldc2_w -5306375937429773169
      // 0ab: lload 2
      // 0ac: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: bipush 1
      // 0b3: goto 0b7
      // 0b6: bipush 0
      // 0b7: aload 1
      // 0b8: invokevirtual net/minecraft/world/entity/player/Player.isShiftKeyDown ()Z
      // 0bb: bipush 3
      // 0bc: anewarray 4
      // 0bf: dup_x1
      // 0c0: swap
      // 0c1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0c4: bipush 2
      // 0c5: swap
      // 0c6: aastore
      // 0c7: dup_x1
      // 0c8: swap
      // 0c9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0cc: bipush 1
      // 0cd: swap
      // 0ce: aastore
      // 0cf: dup_x1
      // 0d0: swap
      // 0d1: bipush 0
      // 0d2: swap
      // 0d3: aastore
      // 0d4: invokestatic a/Hi.r ([Ljava/lang/Object;)La/Cd;
      // 0d7: astore 16
      // 0d9: aload 16
      // 0db: getfield a/Cd.O F
      // 0de: lload 2
      // 0df: ldc2_w -8203905174898033786
      // 0e2: lcmp
      // 0e3: iflt 10f
      // 0e6: iload 4
      // 0e8: ifne 10f
      // 0eb: fconst_0
      // 0ec: fcmpl
      // 0ed: ifne 12a
      // 0f0: goto 0fd
      // 0f3: ldc2_w -5306375937429773169
      // 0f6: lload 2
      // 0f7: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: aload 16
      // 0ff: getfield a/Cd.b F
      // 102: goto 10f
      // 105: ldc2_w -5306375937429773169
      // 108: lload 2
      // 109: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: athrow
      // 10f: fconst_0
      // 110: fcmpl
      // 111: iload 4
      // 113: ifne 127
      // 116: ifne 12a
      // 119: goto 126
      // 11c: ldc2_w -5306375937429773169
      // 11f: lload 2
      // 120: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: bipush 1
      // 127: goto 12b
      // 12a: bipush 0
      // 12b: istore 17
      // 12d: aload 8
      // 12f: invokevirtual net/minecraft/world/phys/Vec3.horizontalDistanceSqr ()D
      // 132: dconst_0
      // 133: dcmpl
      // 134: iload 4
      // 136: ifne 18e
      // 139: ifle 17f
      // 13c: goto 149
      // 13f: ldc2_w -5306375937429773169
      // 142: lload 2
      // 143: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: iload 17
      // 14b: iload 4
      // 14d: ifne 18e
      // 150: goto 15d
      // 153: ldc2_w -5306375937429773169
      // 156: lload 2
      // 157: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: ifeq 17f
      // 160: goto 16d
      // 163: ldc2_w -5306375937429773169
      // 166: lload 2
      // 167: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: iload 4
      // 16f: ifeq 201
      // 172: goto 17f
      // 175: ldc2_w -5306375937429773169
      // 178: lload 2
      // 179: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: athrow
      // 17f: iload 17
      // 181: goto 18e
      // 184: ldc2_w -5306375937429773169
      // 187: lload 2
      // 188: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: ifeq 19b
      // 191: getstatic net/minecraft/world/phys/Vec3.ZERO Lnet/minecraft/world/phys/Vec3;
      // 194: astore 18
      // 196: iload 4
      // 198: ifeq 1ce
      // 19b: aload 16
      // 19d: invokevirtual a/Cd.t ()La/eX;
      // 1a0: invokestatic a/pi.r (La/eX;)Lnet/minecraft/world/phys/Vec2;
      // 1a3: astore 19
      // 1a5: new net/minecraft/world/phys/Vec3
      // 1a8: dup
      // 1a9: aload 19
      // 1ab: getfield net/minecraft/world/phys/Vec2.x F
      // 1ae: f2d
      // 1af: dconst_0
      // 1b0: aload 19
      // 1b2: getfield net/minecraft/world/phys/Vec2.y F
      // 1b5: f2d
      // 1b6: invokespecial net/minecraft/world/phys/Vec3.<init> (DDD)V
      // 1b9: astore 20
      // 1bb: aload 20
      // 1bd: invokestatic a/pi.x (Lnet/minecraft/world/phys/Vec3;)La/mz;
      // 1c0: fconst_1
      // 1c1: aload 6
      // 1c3: invokevirtual net/minecraft/world/entity/InterpolationHandler.yRot ()F
      // 1c6: invokestatic a/E.P (La/mz;FF)La/mz;
      // 1c9: invokestatic a/pi.m (La/mz;)Lnet/minecraft/world/phys/Vec3;
      // 1cc: astore 18
      // 1ce: aload 8
      // 1d0: aload 18
      // 1d2: invokevirtual net/minecraft/world/phys/Vec3.distanceTo (Lnet/minecraft/world/phys/Vec3;)D
      // 1d5: dstore 19
      // 1d7: iload 4
      // 1d9: ldc2_w 7555083597968318959
      // 1dc: lload 2
      // 1dd: lcmp
      // 1de: ifle 206
      // 1e1: ifne 204
      // 1e4: dload 19
      // 1e6: dload 10
      // 1e8: dcmpg
      // 1e9: ifge 201
      // 1ec: goto 1f9
      // 1ef: ldc2_w -5306375937429773169
      // 1f2: lload 2
      // 1f3: invokedynamic ª (Ljava/lang/Object;JJ)La/Pl; bsm=a/Hi.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: athrow
      // 1f9: dload 19
      // 1fb: dstore 10
      // 1fd: aload 16
      // 1ff: astore 9
      // 201: iinc 14 1
      // 204: iload 4
      // 206: ifeq 084
      // 209: aload 9
      // 20b: areturn
      // try (26 -> 46): 46 a/Pl
      // try (80 -> 86): 87 a/Pl
      // try (117 -> 128): 129 a/Pl
      // try (125 -> 135): 136 a/Pl
      // try (140 -> 145): 146 a/Pl
      // try (154 -> 161): 162 a/Pl
      // try (160 -> 169): 170 a/Pl
      // try (166 -> 175): 176 a/Pl
      // try (174 -> 182): 183 a/Pl
      // try (180 -> 188): 189 a/Pl
      // try (225 -> 235): 236 a/Pl
   }

   private static Cd x(Object[] var0) {
      return new Cd((Float)var0[0], (Float)var0[1]);
   }

   private static Cd r(Object[] var0) {
      Cd var2 = (Cd)var0[0];
      float var10000 = var2.O;
      Object[] var10003 = new Object[]{null, var2.b};
      var10003[0] = var10000;
      Cd var4 = x(var10003);
      var4.G = (Boolean)var0[1];
      var4.E = (Boolean)var0[2];
      var4.T = var2.T;
      var4.I = var2.I;
      return var4;
   }

   static {
      a();
      ArrayList var0 = new ArrayList();

      for (int var1 = -1; var1 <= 1; var1++) {
         int var2 = -1;

         try {
            while (var2 <= 1) {
               float var10001 = var1;
               Object[] var10004 = new Object[]{null, (float)var2};
               var10004[0] = var10001;
               var0.add(x(var10004));
               var2++;
            }
         } catch (Pl var3) {
            throw a(var3);
         }
      }

      S = var0.toArray(new Cd[0]);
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
         case 0 -> 54;
         case 1 -> 57;
         case 2 -> 27;
         case 3 -> 37;
         case 4 -> 36;
         case 5 -> 58;
         case 6 -> 6;
         case 7 -> 10;
         case 8 -> 19;
         case 9 -> 2;
         case 10 -> 15;
         case 11 -> 41;
         case 12 -> 48;
         case 13 -> 60;
         case 14 -> 55;
         case 15 -> 46;
         case 16 -> 49;
         case 17 -> 40;
         case 18 -> 29;
         case 19 -> 47;
         case 20 -> 51;
         case 21 -> 11;
         case 22 -> 3;
         case 23 -> 14;
         case 24 -> 25;
         case 25 -> 17;
         case 26 -> 50;
         case 27 -> 45;
         case 28 -> 52;
         case 29 -> 61;
         case 30 -> 62;
         case 31 -> 30;
         case 32 -> 35;
         case 33 -> 53;
         case 34 -> 18;
         case 35 -> 21;
         case 36 -> 4;
         case 37 -> 59;
         case 38 -> 38;
         case 39 -> 9;
         case 40 -> 13;
         case 41 -> 24;
         case 42 -> 39;
         case 43 -> 23;
         case 44 -> 22;
         case 45 -> 63;
         case 46 -> 0;
         case 47 -> 32;
         case 48 -> 31;
         case 49 -> 1;
         case 50 -> 20;
         case 51 -> 42;
         case 52 -> 26;
         case 53 -> 44;
         case 54 -> 12;
         case 55 -> 16;
         case 56 -> 28;
         case 57 -> 43;
         case 58 -> 5;
         case 59 -> 56;
         case 60 -> 8;
         case 61 -> 7;
         case 62 -> 33;
         default -> 34;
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
      b[0] = "Hyx\u000e";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "*(%c";
      b[3] = "l&i\u0005";
      b[4] = "\u0013=\u0000K#W\u00182\u0011\u0004BY\u00139\u0015^";
      b[5] = "F\u0005[Bo{AC\u0019}p\u001f\u0006^F\u0014i{\u0018^J}";
      b[6] = "~\u0019bx_`6V0/b{G\\9t\u0005w*\u0006/o\u0006\u0012}\r2s\u0007\u007f'\u001b)pb";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, Hi.class.getClassLoader());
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
            var12 = b(312391762774981L, 0L);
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
            var23 = b(312391762774981L, 0L);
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
            var23 = b(312391762774981L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'C' && var8 != 'L' && var8 != 252 && var8 != 'D') {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 170) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 252) {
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
         throw new RuntimeException("a/Hi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
