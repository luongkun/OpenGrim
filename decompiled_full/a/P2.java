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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class P2 {
   private static final long a = odd.uc(MethodHandles.lookup().lookupClass());
   private static final Object[] b = new Object[7];
   private static final String[] c = new String[7];

   public static float Y(Entity param0, float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/P2.a J
      // 03: ldc2_w 128426884622170
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3747413803166227033
      // 0b: lload 2
      // 0c: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokestatic a/su.f (Lnet/minecraft/world/entity/Entity;)La/SI;
      // 15: invokestatic a/F7.E (La/SI;)La/TU;
      // 18: astore 5
      // 1a: astore 4
      // 1c: aload 5
      // 1e: aload 4
      // 20: ifnull 47
      // 23: ifnonnull 45
      // 26: goto 33
      // 29: ldc2_w -3747480888842105306
      // 2c: lload 2
      // 2d: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 0
      // 34: fload 1
      // 35: invokevirtual net/minecraft/world/entity/Entity.getViewXRot (F)F
      // 38: goto 4a
      // 3b: ldc2_w -3747480888842105306
      // 3e: lload 2
      // 3f: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 5
      // 47: invokevirtual a/TU.i ()F
      // 4a: freturn
      // try (12 -> 16): 17 a/Pl
      // try (15 -> 25): 25 a/Pl
   }

   public static float d(Entity param0, float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/P2.a J
      // 03: ldc2_w 108520738520071
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5810652318695571194
      // 0b: lload 2
      // 0c: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokestatic a/su.f (Lnet/minecraft/world/entity/Entity;)La/SI;
      // 15: invokestatic a/F7.E (La/SI;)La/TU;
      // 18: astore 5
      // 1a: astore 4
      // 1c: aload 5
      // 1e: aload 4
      // 20: ifnull 47
      // 23: ifnonnull 45
      // 26: goto 33
      // 29: ldc2_w 5810579769846650235
      // 2c: lload 2
      // 2d: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 0
      // 34: fload 1
      // 35: invokevirtual net/minecraft/world/entity/Entity.getViewYRot (F)F
      // 38: goto 4a
      // 3b: ldc2_w 5810579769846650235
      // 3e: lload 2
      // 3f: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 5
      // 47: invokevirtual a/TU.b ()F
      // 4a: freturn
      // try (12 -> 16): 17 a/Pl
      // try (15 -> 25): 25 a/Pl
   }

   public static float Z(Entity param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/P2.a J
      // 03: ldc2_w 116570099497563
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7566155364317988698
      // 0b: lload 1
      // 0c: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: invokestatic a/su.f (Lnet/minecraft/world/entity/Entity;)La/SI;
      // 15: invokestatic a/F7.E (La/SI;)La/TU;
      // 18: astore 4
      // 1a: astore 3
      // 1b: aload 4
      // 1d: aload 3
      // 1e: ifnull 44
      // 21: ifnonnull 42
      // 24: goto 31
      // 27: ldc2_w -7566228569198095577
      // 2a: lload 1
      // 2b: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: aload 0
      // 32: invokevirtual net/minecraft/world/entity/Entity.getYRot ()F
      // 35: goto 47
      // 38: ldc2_w -7566228569198095577
      // 3b: lload 1
      // 3c: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: aload 4
      // 44: invokevirtual a/TU.b ()F
      // 47: freturn
      // try (12 -> 16): 17 a/Pl
      // try (15 -> 24): 24 a/Pl
   }

   public static float C(Player param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/P2.a J
      // 03: ldc2_w 123277836120484
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 12410159701131
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w -2521866449835347111
      // 13: lload 1
      // 14: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: lload 3
      // 1b: bipush 2
      // 1c: anewarray 4
      // 1f: dup_x2
      // 20: dup_x2
      // 21: pop
      // 22: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25: bipush 1
      // 26: swap
      // 27: aastore
      // 28: dup_x1
      // 29: swap
      // 2a: bipush 0
      // 2b: swap
      // 2c: aastore
      // 2d: invokestatic a/P2.G ([Ljava/lang/Object;)La/TU;
      // 30: astore 6
      // 32: astore 5
      // 34: aload 6
      // 36: aload 5
      // 38: ifnull 5e
      // 3b: ifnonnull 5c
      // 3e: goto 4b
      // 41: ldc2_w -2521944116922197800
      // 44: lload 1
      // 45: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 0
      // 4c: invokevirtual net/minecraft/world/entity/player/Player.getXRot ()F
      // 4f: goto 61
      // 52: ldc2_w -2521944116922197800
      // 55: lload 1
      // 56: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 6
      // 5e: invokevirtual a/TU.i ()F
      // 61: freturn
      // try (32 -> 36): 37 a/Pl
      // try (35 -> 44): 44 a/Pl
   }

   public static float g(Player param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/P2.a J
      // 03: ldc2_w 18438152175351
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 118280631800792
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 1320653143380687882
      // 13: lload 1
      // 14: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: aload 0
      // 1a: lload 3
      // 1b: bipush 2
      // 1c: anewarray 4
      // 1f: dup_x2
      // 20: dup_x2
      // 21: pop
      // 22: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25: bipush 1
      // 26: swap
      // 27: aastore
      // 28: dup_x1
      // 29: swap
      // 2a: bipush 0
      // 2b: swap
      // 2c: aastore
      // 2d: invokestatic a/P2.G ([Ljava/lang/Object;)La/TU;
      // 30: astore 6
      // 32: astore 5
      // 34: aload 6
      // 36: aload 5
      // 38: ifnull 5e
      // 3b: ifnonnull 5c
      // 3e: goto 4b
      // 41: ldc2_w 1320436455445927819
      // 44: lload 1
      // 45: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 0
      // 4c: invokevirtual net/minecraft/world/entity/player/Player.getYRot ()F
      // 4f: goto 61
      // 52: ldc2_w 1320436455445927819
      // 55: lload 1
      // 56: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 6
      // 5e: invokevirtual a/TU.b ()F
      // 61: freturn
      // try (32 -> 36): 37 a/Pl
      // try (35 -> 44): 44 a/Pl
   }

   public static float P(LivingEntity param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/P2.a J
      // 03: ldc2_w 32088405883742
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 32518712783329
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 1727951666507905443
      // 13: lload 1
      // 14: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: lload 3
      // 1a: aload 0
      // 1b: bipush 2
      // 1c: anewarray 4
      // 1f: dup_x1
      // 20: swap
      // 21: bipush 1
      // 22: swap
      // 23: aastore
      // 24: dup_x2
      // 25: dup_x2
      // 26: pop
      // 27: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a: bipush 0
      // 2b: swap
      // 2c: aastore
      // 2d: invokestatic a/P2.l ([Ljava/lang/Object;)La/TU;
      // 30: astore 6
      // 32: astore 5
      // 34: aload 6
      // 36: aload 5
      // 38: ifnull 5e
      // 3b: ifnonnull 5c
      // 3e: goto 4b
      // 41: ldc2_w 1727741914660114978
      // 44: lload 1
      // 45: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 0
      // 4c: invokevirtual net/minecraft/world/entity/LivingEntity.getXRot ()F
      // 4f: goto 61
      // 52: ldc2_w 1727741914660114978
      // 55: lload 1
      // 56: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 6
      // 5e: invokevirtual a/TU.i ()F
      // 61: freturn
      // try (32 -> 36): 37 a/Pl
      // try (35 -> 44): 44 a/Pl
   }

   public static Vec3 c(LivingEntity param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/P2.a J
      // 03: ldc2_w 68503660501356
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w 69207761081299
      // 0d: lxor
      // 0e: lstore 3
      // 0f: pop2
      // 10: ldc2_w 3875569032512822161
      // 13: lload 1
      // 14: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19: lload 3
      // 1a: aload 0
      // 1b: bipush 2
      // 1c: anewarray 4
      // 1f: dup_x1
      // 20: swap
      // 21: bipush 1
      // 22: swap
      // 23: aastore
      // 24: dup_x2
      // 25: dup_x2
      // 26: pop
      // 27: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a: bipush 0
      // 2b: swap
      // 2c: aastore
      // 2d: invokestatic a/P2.l ([Ljava/lang/Object;)La/TU;
      // 30: astore 6
      // 32: astore 5
      // 34: aload 6
      // 36: aload 5
      // 38: ifnull 5e
      // 3b: ifnonnull 5c
      // 3e: goto 4b
      // 41: ldc2_w 3875364508437295120
      // 44: lload 1
      // 45: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 0
      // 4c: invokevirtual net/minecraft/world/entity/LivingEntity.getLookAngle ()Lnet/minecraft/world/phys/Vec3;
      // 4f: goto 64
      // 52: ldc2_w 3875364508437295120
      // 55: lload 1
      // 56: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: aload 6
      // 5e: invokevirtual a/TU.s ()La/mz;
      // 61: invokestatic a/pi.m (La/mz;)Lnet/minecraft/world/phys/Vec3;
      // 64: areturn
      // try (32 -> 36): 37 a/Pl
      // try (35 -> 44): 44 a/Pl
   }

   public static Vec3 c(Entity param0, float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/P2.a J
      // 03: ldc2_w 21489463292352
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w 120833199659002
      // 0d: lxor
      // 0e: lstore 4
      // 10: pop2
      // 11: ldc2_w -2493617300148276419
      // 14: lload 2
      // 15: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: aload 0
      // 1b: lload 4
      // 1d: bipush 2
      // 1e: anewarray 4
      // 21: dup_x2
      // 22: dup_x2
      // 23: pop
      // 24: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27: bipush 1
      // 28: swap
      // 29: aastore
      // 2a: dup_x1
      // 2b: swap
      // 2c: bipush 0
      // 2d: swap
      // 2e: aastore
      // 2f: invokestatic a/P2.h ([Ljava/lang/Object;)La/TU;
      // 32: astore 7
      // 34: astore 6
      // 36: aload 7
      // 38: aload 6
      // 3a: ifnull 61
      // 3d: ifnonnull 5f
      // 40: goto 4d
      // 43: ldc2_w -2493830110272726852
      // 46: lload 2
      // 47: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: fload 1
      // 4f: invokevirtual net/minecraft/world/entity/Entity.getViewVector (F)Lnet/minecraft/world/phys/Vec3;
      // 52: goto 67
      // 55: ldc2_w -2493830110272726852
      // 58: lload 2
      // 59: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 7
      // 61: invokevirtual a/TU.s ()La/mz;
      // 64: invokestatic a/pi.m (La/mz;)Lnet/minecraft/world/phys/Vec3;
      // 67: areturn
      // try (32 -> 36): 37 a/Pl
      // try (35 -> 45): 45 a/Pl
   }

   public static HitResult Z(Entity var0, double var1, float var3, boolean var4) {
      long var5 = a ^ 4186577397022L;
      long var7 = var5 ^ 138126405616420L;
      TU var9 = h(new Object[]{var0, var7});

      try {
         if (var9 == null) {
            return var0.pick(var1, var3, var4);
         }
      } catch (Pl var10) {
         throw a<"È">(var10, -3910757251733566366L, var5);
      }

      F2 var10000;
      try {
         var10000 = F2.X().F(var9).n(var1);
         if (var4) {
            return PI.L(var10000.Y(gA.n).g(E3.t).X());
         }
      } catch (Pl var11) {
         throw a<"È">(var11, -3910757251733566366L, var5);
      }

      return PI.L(var10000.Y(gA.a).g(E3.t).X());
   }

   private static @Nullable TU G(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast net/minecraft/world/entity/player/Player
      // 11: astore 1
      // 12: pop
      // 13: getstatic a/P2.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: invokestatic a/_P.n ()La/ER;
      // 1c: astore 4
      // 1e: aload 4
      // 20: ifnull 3a
      // 23: aload 1
      // 24: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 27: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 2a: if_acmpeq 46
      // 2d: goto 3a
      // 30: ldc2_w 7867234987470219510
      // 33: lload 2
      // 34: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aconst_null
      // 3b: areturn
      // 3c: ldc2_w 7867234987470219510
      // 3f: lload 2
      // 40: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: athrow
      // 46: aload 4
      // 48: invokevirtual a/ER.Y ()La/TU;
      // 4b: areturn
      // try (19 -> 25): 26 a/Pl
      // try (21 -> 32): 32 a/Pl
   }

   private static @Nullable TU h(Object[] param0) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast net/minecraft/world/entity/Entity
      // 11: astore 1
      // 12: pop
      // 13: getstatic a/P2.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: ldc2_w 2755019125182187618
      // 1c: lload 2
      // 1d: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: ldc_w a/u9
      // 25: invokestatic a/_P.H (Ljava/lang/Class;)La/xC;
      // 28: checkcast a/u9
      // 2b: astore 5
      // 2d: astore 4
      // 2f: aload 1
      // 30: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 33: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 36: if_acmpne 6b
      // 39: aload 5
      // 3b: lload 2
      // 3c: lconst_1
      // 3d: lcmp
      // 3e: iflt 65
      // 41: aload 4
      // 43: ifnull 65
      // 46: goto 53
      // 49: ldc2_w 2754810648914666467
      // 4c: lload 2
      // 4d: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: ifnull 6b
      // 56: goto 63
      // 59: ldc2_w 2754810648914666467
      // 5c: lload 2
      // 5d: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: aload 5
      // 65: invokevirtual a/u9.L ()Z
      // 68: ifeq 77
      // 6b: aconst_null
      // 6c: areturn
      // 6d: ldc2_w 2754810648914666467
      // 70: lload 2
      // 71: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: invokestatic a/_P.n ()La/ER;
      // 7a: astore 6
      // 7c: aload 6
      // 7e: aload 4
      // 80: ifnull a3
      // 83: ifnonnull a1
      // 86: goto 93
      // 89: ldc2_w 2754810648914666467
      // 8c: lload 2
      // 8d: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: athrow
      // 93: aconst_null
      // 94: goto a6
      // 97: ldc2_w 2754810648914666467
      // 9a: lload 2
      // 9b: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: athrow
      // a1: aload 6
      // a3: invokevirtual a/ER.Y ()La/TU;
      // a6: areturn
      // try (25 -> 36): 37 a/Pl
      // try (29 -> 42): 43 a/Pl
      // try (48 -> 52): 52 a/Pl
      // try (58 -> 62): 63 a/Pl
      // try (61 -> 69): 69 a/Pl
   }

   private static @Nullable TU l(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast net/minecraft/world/entity/LivingEntity
      // 11: astore 3
      // 12: pop
      // 13: getstatic a/P2.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: ldc2_w 5385941896966972647
      // 1c: lload 1
      // 1d: invokedynamic È (JJ)[Ljava/lang/String; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: astore 4
      // 24: aload 3
      // 25: getstatic a/V3.p Lnet/minecraft/client/Minecraft;
      // 28: getfield net/minecraft/client/Minecraft.player Lnet/minecraft/client/player/LocalPlayer;
      // 2b: if_acmpeq 3a
      // 2e: aconst_null
      // 2f: areturn
      // 30: ldc2_w 5385869070006341478
      // 33: lload 1
      // 34: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: invokestatic a/_P.n ()La/ER;
      // 3d: astore 5
      // 3f: aload 5
      // 41: aload 4
      // 43: ifnull 66
      // 46: ifnonnull 64
      // 49: goto 56
      // 4c: ldc2_w 5385869070006341478
      // 4f: lload 1
      // 50: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: athrow
      // 56: aconst_null
      // 57: goto 69
      // 5a: ldc2_w 5385869070006341478
      // 5d: lload 1
      // 5e: invokedynamic È (Ljava/lang/Object;JJ)La/Pl; bsm=a/P2.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: aload 5
      // 66: invokevirtual a/ER.I ()La/TU;
      // 69: areturn
      // try (21 -> 27): 27 a/Pl
      // try (33 -> 37): 38 a/Pl
      // try (36 -> 44): 44 a/Pl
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
         case 1 -> 35;
         case 2 -> 42;
         case 3 -> 61;
         case 4 -> 24;
         case 5 -> 16;
         case 6 -> 0;
         case 7 -> 2;
         case 8 -> 1;
         case 9 -> 45;
         case 10 -> 18;
         case 11 -> 40;
         case 12 -> 50;
         case 13 -> 57;
         case 14 -> 28;
         case 15 -> 29;
         case 16 -> 17;
         case 17 -> 63;
         case 18 -> 5;
         case 19 -> 15;
         case 20 -> 30;
         case 21 -> 4;
         case 22 -> 58;
         case 23 -> 26;
         case 24 -> 11;
         case 25 -> 60;
         case 26 -> 56;
         case 27 -> 46;
         case 28 -> 62;
         case 29 -> 41;
         case 30 -> 34;
         case 31 -> 31;
         case 32 -> 36;
         case 33 -> 22;
         case 34 -> 20;
         case 35 -> 51;
         case 36 -> 37;
         case 37 -> 14;
         case 38 -> 8;
         case 39 -> 25;
         case 40 -> 32;
         case 41 -> 3;
         case 42 -> 12;
         case 43 -> 44;
         case 44 -> 19;
         case 45 -> 7;
         case 46 -> 39;
         case 47 -> 54;
         case 48 -> 9;
         case 49 -> 33;
         case 50 -> 27;
         case 51 -> 10;
         case 52 -> 23;
         case 53 -> 53;
         case 54 -> 52;
         case 55 -> 48;
         case 56 -> 55;
         case 57 -> 47;
         case 58 -> 49;
         case 59 -> 13;
         case 60 -> 38;
         case 61 -> 21;
         case 62 -> 43;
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
      b[0] = "`G2%";
      b[1] = ")%]z";
      b[2] = ":-/%>";
      b[3] = "\r4}\u001dMHx\u0014v\u0012\\\u0007\u0005\fe\u0015UNm";
      b[4] = "$b0\"\f\u0005/m!mm\u000b$f%7";
      b[5] = "WD\u001b\u000b4n\tHPh,\u0013\f\u0011\tY(hTHP\u0006E*\nLZ\u0005>rS\u0015\u0005h";
      b[6] = ",A\u0004j%<wA^{]\t\u0015\u001a\u000b$:++J\u000eu8Y";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4], false, P2.class.getClassLoader());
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
            var12 = b(310544268579177L, 0L);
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
            var23 = b(310544268579177L, 0L);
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
            var23 = b(310544268579177L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 222 && var8 != 'b' && var8 != 202 && var8 != 195) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 200) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)b[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 222) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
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
         throw new RuntimeException("a/P2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
