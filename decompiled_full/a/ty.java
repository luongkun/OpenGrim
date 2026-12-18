package a;

import com.google.common.collect.Lists;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import org.jspecify.annotations.Nullable;

class ty implements il {
   private static final lI<vy, Difficulty> v;
   private static final lI<E3, Block> g;
   private static final lI<gA, Fluid> U;
   private static final lI<m0, LightLayer> x;
   private final Level m;
   private static final long b = odd.cp(MethodHandles.lookup().lookupClass());
   private static final Object[] c = new Object[8];
   private static final String[] d = new String[8];

   ty(Level var1) {
      this.m = var1;
   }

   Level J(Object[] var1) {
      return this.m;
   }

   @Override
   public i9 R(wX var1) {
      return FJ.I(this.m.getBlockState(pi.u(var1)));
   }

   @Override
   public n4 O(wX var1) {
      return Ro.G(this.m.getFluidState(pi.u(var1)));
   }

   @Override
   public D7 C() {
      return sU.F(this.m.dimension().identifier());
   }

   @Override
   public boolean i() {
      return this.m instanceof ServerLevel;
   }

   @Override
   public vy z() {
      return (vy)v.R(new Object[]{this.m.getDifficulty()});
   }

   @Override
   public long d() {
      return this.m.getGameTime();
   }

   @Override
   public yL h() {
      return Av.p(this.m.damageSources());
   }

   @Override
   public int c() {
      return this.m.getMinY();
   }

   @Override
   public int R() {
      return this.m.getMaxY();
   }

   @Override
   public int h() {
      return this.m.getMinSectionY();
   }

   @Override
   public int f() {
      return this.m.getSectionsCount();
   }

   @Override
   public boolean W(wX var1) {
      return this.m.isOutsideBuildHeight(pi.u(var1));
   }

   @Override
   public int z(int var1, int var2) {
      return this.m.getHeight(Types.MOTION_BLOCKING, var1, var2);
   }

   @Override
   public @Nullable g7 W(wX param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ty.b J
      // 03: ldc2_w 124782066223579
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2375384521838317946
      // 0b: lload 2
      // 0c: invokedynamic º (JJ)I bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: aload 0
      // 12: getfield a/ty.m Lnet/minecraft/world/level/Level;
      // 15: aload 1
      // 16: invokestatic a/pi.u (La/wX;)Lnet/minecraft/core/BlockPos;
      // 19: invokevirtual net/minecraft/world/level/Level.getBlockEntity (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;
      // 1c: astore 5
      // 1e: istore 4
      // 20: aload 5
      // 22: iload 4
      // 24: ifeq 47
      // 27: ifnonnull 45
      // 2a: goto 37
      // 2d: ldc2_w 2375540059790248746
      // 30: lload 2
      // 31: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: aconst_null
      // 38: goto 4a
      // 3b: ldc2_w 2375540059790248746
      // 3e: lload 2
      // 3f: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 5
      // 47: invokestatic a/C03.s (Lnet/minecraft/world/level/block/entity/BlockEntity;)La/g7;
      // 4a: areturn
      // try (14 -> 18): 19 a/Pl
      // try (17 -> 25): 25 a/Pl
   }

   @Override
   public boolean Z(wX var1) {
      return this.m.isEmptyBlock(pi.u(var1));
   }

   @Override
   public Stream<i9> N(W5 var1) {
      return this.m.getBlockStates(pi.n(var1)).map(FJ::I);
   }

   @Override
   public boolean A(i9 var1, wX var2, nC var3) {
      return this.m.isUnobstructed(FJ.K(var1), pi.u(var2), Rz.c(var3));
   }

   @Override
   public boolean X(@Nullable SI var1, W5 var2) {
      return this.m.noCollision(su.b(var1), pi.n(var2));
   }

   @Override
   public lz m(y_ var1) {
      return PI.Q(this.m.clip(o(new Object[]{var1})));
   }

   @Override
   public Kr v(y_ var1, i9 var2, wX var3) {
      return new RI(o(new Object[]{var1}).getBlockShape(FJ.K(var2), this.m, pi.u(var3)));
   }

   @Override
   public Kr u(y_ var1, n4 var2, wX var3) {
      return new RI(o(new Object[]{var1}).getFluidShape(Ro.T(var2), this.m, pi.u(var3)));
   }

   @Override
   public @Nullable lz Z(mz param1, mz param2, wX param3, Kr param4, i9 param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ty.b J
      // 03: ldc2_w 314166372292
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w 1074247698508382053
      // 0c: lload 6
      // 0e: invokedynamic º (JJ)I bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: getfield a/ty.m Lnet/minecraft/world/level/Level;
      // 17: aload 1
      // 18: invokestatic a/pi.m (La/mz;)Lnet/minecraft/world/phys/Vec3;
      // 1b: aload 2
      // 1c: invokestatic a/pi.m (La/mz;)Lnet/minecraft/world/phys/Vec3;
      // 1f: aload 3
      // 20: invokestatic a/pi.u (La/wX;)Lnet/minecraft/core/BlockPos;
      // 23: aload 4
      // 25: checkcast a/RI
      // 28: invokevirtual a/RI.r0 ()Lnet/minecraft/world/phys/shapes/VoxelShape;
      // 2b: aload 5
      // 2d: invokestatic a/FJ.K (La/i9;)Lnet/minecraft/world/level/block/state/BlockState;
      // 30: invokevirtual net/minecraft/world/level/Level.clipWithInteractionOverride (Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/phys/shapes/VoxelShape;Lnet/minecraft/world/level/block/state/BlockState;)Lnet/minecraft/world/phys/BlockHitResult;
      // 33: astore 9
      // 35: istore 8
      // 37: aload 9
      // 39: iload 8
      // 3b: ifeq 60
      // 3e: ifnonnull 5e
      // 41: goto 4f
      // 44: ldc2_w 1074368189531366709
      // 47: lload 6
      // 49: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aconst_null
      // 50: goto 63
      // 53: ldc2_w 1074368189531366709
      // 56: lload 6
      // 58: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 9
      // 60: invokestatic a/PI.Q (Lnet/minecraft/world/phys/BlockHitResult;)La/lz;
      // 63: areturn
      // try (23 -> 27): 28 a/Pl
      // try (26 -> 34): 34 a/Pl
   }

   @Override
   public @Nullable lh V(SI var1, mz var2, mz var3, W5 var4, Predicate<SI> var5, double var6) {
      return (lh)PI.Y(ProjectileUtil.getEntityHitResult(su.b(var1), pi.m(var2), pi.m(var3), pi.n(var4), var1x -> var5.test(su.f(var1x)), var6));
   }

   @Override
   public @Nullable lh D(SI var1, mz var2, mz var3, W5 var4, Predicate<SI> var5, float var6) {
      return (lh)PI.Y(ProjectileUtil.getEntityHitResult(this.m, su.b(var1), pi.m(var2), pi.m(var3), pi.n(var4), var1x -> var5.test(su.f(var1x)), var6));
   }

   @Override
   public CuP h(W5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic a/ty.b J
      // 003: ldc2_w 14312244376477
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w 38418069905440
      // 00d: lxor
      // 00e: lstore 4
      // 010: pop2
      // 011: aload 1
      // 012: invokestatic a/pi.n (La/W5;)Lnet/minecraft/world/phys/AABB;
      // 015: ldc2_w 0.001
      // 018: invokevirtual net/minecraft/world/phys/AABB.deflate (D)Lnet/minecraft/world/phys/AABB;
      // 01b: astore 7
      // 01d: ldc2_w -7299926139111937220
      // 020: lload 2
      // 021: invokedynamic º (JJ)I bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 7
      // 028: getfield net/minecraft/world/phys/AABB.minX D
      // 02b: invokestatic net/minecraft/util/Mth.floor (D)I
      // 02e: istore 8
      // 030: istore 6
      // 032: aload 7
      // 034: getfield net/minecraft/world/phys/AABB.minY D
      // 037: invokestatic net/minecraft/util/Mth.floor (D)I
      // 03a: istore 9
      // 03c: aload 7
      // 03e: getfield net/minecraft/world/phys/AABB.minZ D
      // 041: invokestatic net/minecraft/util/Mth.floor (D)I
      // 044: istore 10
      // 046: aload 7
      // 048: getfield net/minecraft/world/phys/AABB.maxX D
      // 04b: invokestatic net/minecraft/util/Mth.ceil (D)I
      // 04e: bipush 1
      // 04f: isub
      // 050: istore 11
      // 052: aload 7
      // 054: getfield net/minecraft/world/phys/AABB.maxY D
      // 057: invokestatic net/minecraft/util/Mth.ceil (D)I
      // 05a: bipush 1
      // 05b: isub
      // 05c: istore 12
      // 05e: aload 7
      // 060: getfield net/minecraft/world/phys/AABB.maxZ D
      // 063: invokestatic net/minecraft/util/Mth.ceil (D)I
      // 066: bipush 1
      // 067: isub
      // 068: istore 13
      // 06a: aload 0
      // 06b: iload 8
      // 06d: bipush 1
      // 06e: isub
      // 06f: iload 9
      // 071: iload 10
      // 073: bipush 1
      // 074: isub
      // 075: iload 11
      // 077: bipush 1
      // 078: iadd
      // 079: lload 4
      // 07b: dup2_x1
      // 07c: pop2
      // 07d: iload 12
      // 07f: iload 13
      // 081: bipush 1
      // 082: iadd
      // 083: bipush 7
      // 085: anewarray 4
      // 088: dup_x1
      // 089: swap
      // 08a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 08d: bipush 6
      // 08f: swap
      // 090: aastore
      // 091: dup_x1
      // 092: swap
      // 093: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 096: bipush 5
      // 097: swap
      // 098: aastore
      // 099: dup_x1
      // 09a: swap
      // 09b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09e: bipush 4
      // 09f: swap
      // 0a0: aastore
      // 0a1: dup_x2
      // 0a2: dup_x2
      // 0a3: pop
      // 0a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a7: bipush 3
      // 0a8: swap
      // 0a9: aastore
      // 0aa: dup_x1
      // 0ab: swap
      // 0ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0af: bipush 2
      // 0b0: swap
      // 0b1: aastore
      // 0b2: dup_x1
      // 0b3: swap
      // 0b4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b7: bipush 1
      // 0b8: swap
      // 0b9: aastore
      // 0ba: dup_x1
      // 0bb: swap
      // 0bc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bf: bipush 0
      // 0c0: swap
      // 0c1: aastore
      // 0c2: invokevirtual a/ty.X ([Ljava/lang/Object;)Z
      // 0c5: ifne 0d6
      // 0c8: getstatic a/CuP.K La/CuP;
      // 0cb: areturn
      // 0cc: ldc2_w -7299805716829392532
      // 0cf: lload 2
      // 0d0: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: athrow
      // 0d6: dconst_0
      // 0d7: dstore 14
      // 0d9: dconst_0
      // 0da: dstore 16
      // 0dc: dconst_0
      // 0dd: dstore 18
      // 0df: dconst_0
      // 0e0: dstore 20
      // 0e2: bipush 0
      // 0e3: istore 22
      // 0e5: new net/minecraft/core/BlockPos$MutableBlockPos
      // 0e8: dup
      // 0e9: invokespecial net/minecraft/core/BlockPos$MutableBlockPos.<init> ()V
      // 0ec: astore 23
      // 0ee: iload 8
      // 0f0: istore 24
      // 0f2: iload 24
      // 0f4: iload 11
      // 0f6: if_icmpgt 25c
      // 0f9: iload 9
      // 0fb: istore 25
      // 0fd: iload 25
      // 0ff: iload 12
      // 101: if_icmpgt 254
      // 104: iload 6
      // 106: ifeq 257
      // 109: iload 10
      // 10b: istore 26
      // 10d: iload 26
      // 10f: iload 13
      // 111: if_icmpgt 24c
      // 114: iload 6
      // 116: ifeq 24f
      // 119: aload 23
      // 11b: iload 24
      // 11d: iload 25
      // 11f: iload 26
      // 121: invokevirtual net/minecraft/core/BlockPos$MutableBlockPos.set (III)Lnet/minecraft/core/BlockPos$MutableBlockPos;
      // 124: pop
      // 125: iload 6
      // 127: aload 0
      // 128: getfield a/ty.m Lnet/minecraft/world/level/Level;
      // 12b: aload 23
      // 12d: invokevirtual net/minecraft/world/level/Level.getFluidState (Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/material/FluidState;
      // 130: astore 27
      // 132: ifeq 247
      // 135: aload 27
      // 137: invokevirtual net/minecraft/world/level/material/FluidState.isEmpty ()Z
      // 13a: ifne 244
      // 13d: goto 14a
      // 140: ldc2_w -7299805716829392532
      // 143: lload 2
      // 144: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: athrow
      // 14a: aload 27
      // 14c: getstatic net/minecraft/tags/FluidTags.WATER Lnet/minecraft/tags/TagKey;
      // 14f: invokevirtual net/minecraft/world/level/material/FluidState.is (Lnet/minecraft/tags/TagKey;)Z
      // 152: iload 6
      // 154: ifeq 198
      // 157: goto 164
      // 15a: ldc2_w -7299805716829392532
      // 15d: lload 2
      // 15e: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: ifne 186
      // 167: goto 174
      // 16a: ldc2_w -7299805716829392532
      // 16d: lload 2
      // 16e: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: iload 6
      // 176: ifne 244
      // 179: goto 186
      // 17c: ldc2_w -7299805716829392532
      // 17f: lload 2
      // 180: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: aload 23
      // 188: invokevirtual net/minecraft/core/BlockPos$MutableBlockPos.getY ()I
      // 18b: goto 198
      // 18e: ldc2_w -7299805716829392532
      // 191: lload 2
      // 192: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: i2f
      // 199: aload 27
      // 19b: aload 0
      // 19c: getfield a/ty.m Lnet/minecraft/world/level/Level;
      // 19f: aload 23
      // 1a1: invokevirtual net/minecraft/world/level/material/FluidState.getHeight (Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)F
      // 1a4: fadd
      // 1a5: f2d
      // 1a6: dstore 28
      // 1a8: dload 28
      // 1aa: iload 6
      // 1ac: ifeq 1f0
      // 1af: aload 7
      // 1b1: getfield net/minecraft/world/phys/AABB.minY D
      // 1b4: dcmpg
      // 1b5: ifge 1d7
      // 1b8: goto 1c5
      // 1bb: ldc2_w -7299805716829392532
      // 1be: lload 2
      // 1bf: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: athrow
      // 1c5: iload 6
      // 1c7: ifne 244
      // 1ca: goto 1d7
      // 1cd: ldc2_w -7299805716829392532
      // 1d0: lload 2
      // 1d1: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: athrow
      // 1d7: dload 28
      // 1d9: aload 1
      // 1da: getfield a/W5.p D
      // 1dd: dsub
      // 1de: dload 14
      // 1e0: invokestatic java/lang/Math.max (DD)D
      // 1e3: goto 1f0
      // 1e6: ldc2_w -7299805716829392532
      // 1e9: lload 2
      // 1ea: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: athrow
      // 1f0: dstore 14
      // 1f2: aload 27
      // 1f4: aload 0
      // 1f5: getfield a/ty.m Lnet/minecraft/world/level/Level;
      // 1f8: aload 23
      // 1fa: invokevirtual net/minecraft/world/level/material/FluidState.getFlow (Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/Vec3;
      // 1fd: astore 30
      // 1ff: dload 14
      // 201: iload 6
      // 203: ifeq 23f
      // 206: ldc2_w 0.4
      // 209: dcmpg
      // 20a: ifge 223
      // 20d: goto 21a
      // 210: ldc2_w -7299805716829392532
      // 213: lload 2
      // 214: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: athrow
      // 21a: aload 30
      // 21c: dload 14
      // 21e: invokevirtual net/minecraft/world/phys/Vec3.scale (D)Lnet/minecraft/world/phys/Vec3;
      // 221: astore 30
      // 223: dload 16
      // 225: aload 30
      // 227: getfield net/minecraft/world/phys/Vec3.x D
      // 22a: dadd
      // 22b: dstore 16
      // 22d: dload 18
      // 22f: aload 30
      // 231: getfield net/minecraft/world/phys/Vec3.y D
      // 234: dadd
      // 235: dstore 18
      // 237: dload 20
      // 239: aload 30
      // 23b: getfield net/minecraft/world/phys/Vec3.z D
      // 23e: dadd
      // 23f: dstore 20
      // 241: iinc 22 1
      // 244: iinc 26 1
      // 247: iload 6
      // 249: ifne 10d
      // 24c: iinc 25 1
      // 24f: iload 6
      // 251: ifne 0fd
      // 254: iinc 24 1
      // 257: iload 6
      // 259: ifne 0f2
      // 25c: new a/CuP
      // 25f: dup
      // 260: dload 14
      // 262: dload 16
      // 264: dload 18
      // 266: dload 20
      // 268: iload 22
      // 26a: invokespecial a/CuP.<init> (DDDDI)V
      // 26d: areturn
      // try (49 -> 116): 116 a/Pl
      // try (165 -> 169): 170 a/Pl
      // try (166 -> 179): 180 a/Pl
      // try (174 -> 185): 186 a/Pl
      // try (184 -> 192): 193 a/Pl
      // try (190 -> 199): 200 a/Pl
      // try (213 -> 220): 221 a/Pl
      // try (216 -> 227): 228 a/Pl
      // try (225 -> 238): 239 a/Pl
      // try (250 -> 256): 257 a/Pl
   }

   private boolean X(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 9
      // 017: pop
      // 018: getstatic a/ty.b J
      // 01b: lload 4
      // 01d: lxor
      // 01e: lstore 4
      // 020: ldc2_w 1422222396676948251
      // 023: lload 4
      // 025: invokedynamic º (JJ)I bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: bipush 0
      // 02b: istore 11
      // 02d: istore 10
      // 02f: aload 1
      // 030: bipush 2
      // 031: aaload
      // 032: checkcast java/lang/Integer
      // 035: invokevirtual java/lang/Integer.intValue ()I
      // 038: invokestatic net/minecraft/core/SectionPos.blockToSectionCoord (I)I
      // 03b: istore 12
      // 03d: iload 12
      // 03f: aload 1
      // 040: bipush 6
      // 042: aaload
      // 043: checkcast java/lang/Integer
      // 046: invokevirtual java/lang/Integer.intValue ()I
      // 049: invokestatic net/minecraft/core/SectionPos.blockToSectionCoord (I)I
      // 04c: if_icmpgt 174
      // 04f: iload 9
      // 051: lload 4
      // 053: ldc2_w 5188565075755274708
      // 056: lcmp
      // 057: ifge 062
      // 05a: iload 10
      // 05c: ifne 176
      // 05f: invokestatic net/minecraft/core/SectionPos.blockToSectionCoord (I)I
      // 062: istore 13
      // 064: iload 13
      // 066: aload 1
      // 067: bipush 4
      // 068: aaload
      // 069: checkcast java/lang/Integer
      // 06c: invokevirtual java/lang/Integer.intValue ()I
      // 06f: invokestatic net/minecraft/core/SectionPos.blockToSectionCoord (I)I
      // 072: if_icmpgt 165
      // 075: iload 10
      // 077: lload 4
      // 079: lconst_0
      // 07a: lcmp
      // 07b: ifle 171
      // 07e: ifne 16f
      // 081: aload 0
      // 082: getfield a/ty.m Lnet/minecraft/world/level/Level;
      // 085: iload 13
      // 087: iload 12
      // 089: getstatic net/minecraft/world/level/chunk/status/ChunkStatus.FULL Lnet/minecraft/world/level/chunk/status/ChunkStatus;
      // 08c: bipush 0
      // 08d: invokevirtual net/minecraft/world/level/Level.getChunk (IILnet/minecraft/world/level/chunk/status/ChunkStatus;Z)Lnet/minecraft/world/level/chunk/ChunkAccess;
      // 090: astore 14
      // 092: aload 14
      // 094: iload 10
      // 096: ifne 0ab
      // 099: ifnonnull 0a9
      // 09c: bipush 0
      // 09d: ireturn
      // 09e: ldc2_w 1422269237303785569
      // 0a1: lload 4
      // 0a3: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: athrow
      // 0a9: aload 14
      // 0ab: invokevirtual net/minecraft/world/level/chunk/ChunkAccess.getSections ()[Lnet/minecraft/world/level/chunk/LevelChunkSection;
      // 0ae: astore 15
      // 0b0: aload 1
      // 0b1: bipush 1
      // 0b2: aaload
      // 0b3: checkcast java/lang/Integer
      // 0b6: invokevirtual java/lang/Integer.intValue ()I
      // 0b9: invokestatic net/minecraft/core/SectionPos.blockToSectionCoord (I)I
      // 0bc: istore 16
      // 0be: iload 16
      // 0c0: aload 1
      // 0c1: bipush 5
      // 0c2: aaload
      // 0c3: checkcast java/lang/Integer
      // 0c6: invokevirtual java/lang/Integer.intValue ()I
      // 0c9: invokestatic net/minecraft/core/SectionPos.blockToSectionCoord (I)I
      // 0cc: if_icmpgt 156
      // 0cf: aload 14
      // 0d1: iload 10
      // 0d3: ifne 094
      // 0d6: iload 16
      // 0d8: invokevirtual net/minecraft/world/level/chunk/ChunkAccess.getSectionIndexFromSectionY (I)I
      // 0db: istore 17
      // 0dd: lload 4
      // 0df: lconst_0
      // 0e0: lcmp
      // 0e1: ifle 0a9
      // 0e4: iload 10
      // 0e6: lload 4
      // 0e8: lconst_1
      // 0e9: lcmp
      // 0ea: ifle 153
      // 0ed: ifne 151
      // 0f0: iload 17
      // 0f2: iflt 14e
      // 0f5: goto 103
      // 0f8: ldc2_w 1422269237303785569
      // 0fb: lload 4
      // 0fd: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: iload 17
      // 105: lload 4
      // 107: lconst_0
      // 108: lcmp
      // 109: iflt 14c
      // 10c: aload 15
      // 10e: iload 10
      // 110: ifne 145
      // 113: goto 121
      // 116: ldc2_w 1422269237303785569
      // 119: lload 4
      // 11b: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: arraylength
      // 122: if_icmpge 14e
      // 125: goto 133
      // 128: ldc2_w 1422269237303785569
      // 12b: lload 4
      // 12d: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: athrow
      // 133: iload 11
      // 135: aload 15
      // 137: goto 145
      // 13a: ldc2_w 1422269237303785569
      // 13d: lload 4
      // 13f: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: iload 17
      // 147: aaload
      // 148: invokevirtual net/minecraft/world/level/chunk/LevelChunkSection.hasFluid ()Z
      // 14b: ior
      // 14c: istore 11
      // 14e: iinc 16 1
      // 151: iload 10
      // 153: ifeq 0be
      // 156: lconst_0
      // 157: lload 4
      // 159: lcmp
      // 15a: ifgt 0b0
      // 15d: iinc 13 1
      // 160: iload 10
      // 162: ifeq 064
      // 165: lload 4
      // 167: lconst_0
      // 168: lcmp
      // 169: iflt 16f
      // 16c: iinc 12 1
      // 16f: iload 10
      // 171: ifeq 03d
      // 174: iload 11
      // 176: ireturn
      // try (73 -> 76): 76 a/Pl
      // try (108 -> 116): 117 a/Pl
      // try (114 -> 129): 130 a/Pl
      // try (121 -> 136): 137 a/Pl
      // try (134 -> 143): 144 a/Pl
   }

   @Override
   public boolean d(wX var1) {
      return this.m.canSeeSky(pi.u(var1));
   }

   @Override
   public int D(m0 var1, wX var2) {
      return this.m.getBrightness((LightLayer)x.P(new Object[]{var1}), pi.u(var2));
   }

   @Override
   public @Nullable rM X(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ty.b J
      // 03: ldc2_w 120471489272699
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -5595982780756671526
      // 0c: lload 4
      // 0e: invokedynamic º (JJ)I bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: aload 0
      // 14: getfield a/ty.m Lnet/minecraft/world/level/Level;
      // 17: invokevirtual net/minecraft/world/level/Level.getLightEngine ()Lnet/minecraft/world/level/lighting/LevelLightEngine;
      // 1a: getstatic net/minecraft/world/level/LightLayer.BLOCK Lnet/minecraft/world/level/LightLayer;
      // 1d: invokevirtual net/minecraft/world/level/lighting/LevelLightEngine.getLayerListener (Lnet/minecraft/world/level/LightLayer;)Lnet/minecraft/world/level/lighting/LayerLightEventListener;
      // 20: iload 1
      // 21: iload 2
      // 22: iload 3
      // 23: invokestatic net/minecraft/core/SectionPos.of (III)Lnet/minecraft/core/SectionPos;
      // 26: invokeinterface net/minecraft/world/level/lighting/LayerLightEventListener.getDataLayerData (Lnet/minecraft/core/SectionPos;)Lnet/minecraft/world/level/chunk/DataLayer; 2
      // 2b: astore 7
      // 2d: istore 6
      // 2f: aload 7
      // 31: iload 6
      // 33: ifeq 49
      // 36: ifnull 62
      // 39: goto 47
      // 3c: ldc2_w -5595861121519347318
      // 3f: lload 4
      // 41: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: athrow
      // 47: aload 7
      // 49: iload 6
      // 4b: ifeq 76
      // 4e: invokevirtual net/minecraft/world/level/chunk/DataLayer.isEmpty ()Z
      // 51: ifeq 71
      // 54: goto 62
      // 57: ldc2_w -5595861121519347318
      // 5a: lload 4
      // 5c: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aconst_null
      // 63: goto 7c
      // 66: ldc2_w -5595861121519347318
      // 69: lload 4
      // 6b: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: aload 7
      // 73: invokevirtual net/minecraft/world/level/chunk/DataLayer.copy ()Lnet/minecraft/world/level/chunk/DataLayer;
      // 76: invokevirtual net/minecraft/world/level/chunk/DataLayer.getData ()[B
      // 79: invokestatic a/rM.V ([B)La/rM;
      // 7c: areturn
      // try (19 -> 23): 24 a/Pl
      // try (29 -> 33): 34 a/Pl
      // try (31 -> 40): 40 a/Pl
   }

   @Override
   public boolean B(wX var1) {
      return (Boolean)this.m.environmentAttributes().getValue(EnvironmentAttributes.RESPAWN_ANCHOR_WORKS, pi.u(var1));
   }

   @Override
   public boolean q(int var1, int var2) {
      return this.m.hasChunk(var1, var2);
   }

   @Override
   public boolean s(wX var1) {
      return this.m.hasChunkAt(pi.u(var1));
   }

   @Override
   public oH m(int var1, int var2) {
      return ph.r(this.m.getChunk(var1, var2));
   }

   @Override
   public List<CEs> d() {
      return Lists.transform(this.m.players(), su::K);
   }

   @Override
   public @Nullable SI C(int var1) {
      return su.f(this.m.getEntity(var1));
   }

   @Override
   public @Nullable CEs B(UUID var1) {
      return su.K(this.m.getPlayerByUUID(var1));
   }

   @Override
   public List<SI> H(@Nullable SI var1, W5 var2, Predicate<? super SI> var3) {
      long var4 = b ^ 26360507626771L;
      int var10000 = a<"º">(2035537371083427480L, var4);
      ArrayList var7 = new ArrayList();
      Iterator var8 = this.m.getEntities(su.b(var1), pi.n(var2), var1x -> var3.test(su.f(var1x))).iterator();
      int var6 = var10000;

      while (true) {
         if (var8.hasNext()) {
            Entity var9 = (Entity)var8.next();

            try {
               var11 = var7;
               if (var6 != 0) {
                  break;
               }

               var7.add(su.f(var9));
               if (var6 == 0) {
                  continue;
               }
            } catch (Pl var10) {
               throw a<"º">(var10, 2035622211469457378L, var4);
            }
         }

         var11 = var7;
         break;
      }

      return var11;
   }

   @Override
   public <T extends SI> List<T> X(Class<T> param1, W5 param2, Predicate<? super T> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic a/ty.b J
      // 03: ldc2_w 96545494606974
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 5571560840063106271
      // 0c: lload 4
      // 0e: invokedynamic º (JJ)I bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: new java/util/ArrayList
      // 16: dup
      // 17: invokespecial java/util/ArrayList.<init> ()V
      // 1a: astore 7
      // 1c: aload 0
      // 1d: getfield a/ty.m Lnet/minecraft/world/level/Level;
      // 20: aconst_null
      // 21: checkcast net/minecraft/world/entity/Entity
      // 24: aload 2
      // 25: invokestatic a/pi.n (La/W5;)Lnet/minecraft/world/phys/AABB;
      // 28: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, a/ty.lambda$entities$1 (Lnet/minecraft/world/entity/Entity;)Z, (Lnet/minecraft/world/entity/Entity;)Z ]
      // 2d: invokevirtual net/minecraft/world/level/Level.getEntities (Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;
      // 30: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 35: astore 8
      // 37: istore 6
      // 39: aload 8
      // 3b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 40: ifeq c6
      // 43: aload 8
      // 45: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4a: checkcast net/minecraft/world/entity/Entity
      // 4d: astore 9
      // 4f: aload 9
      // 51: invokestatic a/su.f (Lnet/minecraft/world/entity/Entity;)La/SI;
      // 54: astore 10
      // 56: aload 1
      // 57: aload 10
      // 59: invokevirtual java/lang/Class.isInstance (Ljava/lang/Object;)Z
      // 5c: iload 6
      // 5e: ifeq 8c
      // 61: ifeq c1
      // 64: goto 72
      // 67: ldc2_w 5571722030192027279
      // 6a: lload 4
      // 6c: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: aload 3
      // 73: aload 1
      // 74: aload 10
      // 76: invokevirtual java/lang/Class.cast (Ljava/lang/Object;)Ljava/lang/Object;
      // 79: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 7e: goto 8c
      // 81: ldc2_w 5571722030192027279
      // 84: lload 4
      // 86: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: iload 6
      // 8e: ifeq c0
      // 91: ifeq c1
      // 94: goto a2
      // 97: ldc2_w 5571722030192027279
      // 9a: lload 4
      // 9c: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: athrow
      // a2: aload 7
      // a4: aload 1
      // a5: aload 10
      // a7: invokevirtual java/lang/Class.cast (Ljava/lang/Object;)Ljava/lang/Object;
      // aa: checkcast a/SI
      // ad: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // b2: goto c0
      // b5: ldc2_w 5571722030192027279
      // b8: lload 4
      // ba: invokedynamic º (Ljava/lang/Object;JJ)La/Pl; bsm=a/ty.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: pop
      // c1: iload 6
      // c3: ifne 39
      // c6: aload 7
      // c8: areturn
      // try (32 -> 38): 39 a/Pl
      // try (37 -> 48): 49 a/Pl
      // try (53 -> 56): 57 a/Pl
      // try (55 -> 67): 68 a/Pl
   }

   @Override
   public String toString() {
      return this.m.toString();
   }

   private static ClipContext o(Object[] var0) {
      y_ var1 = (y_)var0[0];
      return new ClipContext(pi.m(var1.xp()), pi.m(var1.x3()), (Block)g.P(new Object[]{var1.Q1()}), (Fluid)U.P(new Object[]{var1.PC()}), Rz.c(var1.Qp()));
   }

   static {
      long var0 = b ^ 92925241503559L;
      long var2 = var0 ^ 138823335719924L;
      a();
      v = new lI<>(var2, vy.class, Difficulty.class);
      g = new lI<>(var2, E3.class, Block.class);
      U = new lI<>(var2, gA.class, Fluid.class);
      x = new lI<>(var2, m0.class, LightLayer.class);
   }

   private static Pl a(Pl var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      byte var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 55;
         case 1 -> 36;
         case 2 -> 39;
         case 3 -> 15;
         case 4 -> 54;
         case 5 -> 60;
         case 6 -> 1;
         case 7 -> 58;
         case 8 -> 21;
         case 9 -> 4;
         case 10 -> 47;
         case 11 -> 52;
         case 12 -> 56;
         case 13 -> 17;
         case 14 -> 23;
         case 15 -> 44;
         case 16 -> 6;
         case 17 -> 18;
         case 18 -> 43;
         case 19 -> 26;
         case 20 -> 38;
         case 21 -> 8;
         case 22 -> 7;
         case 23 -> 33;
         case 24 -> 0;
         case 25 -> 34;
         case 26 -> 41;
         case 27 -> 53;
         case 28 -> 27;
         case 29 -> 57;
         case 30 -> 42;
         case 31 -> 48;
         case 32 -> 46;
         case 33 -> 63;
         case 34 -> 28;
         case 35 -> 40;
         case 36 -> 30;
         case 37 -> 45;
         case 38 -> 49;
         case 39 -> 51;
         case 40 -> 16;
         case 41 -> 59;
         case 42 -> 14;
         case 43 -> 5;
         case 44 -> 25;
         case 45 -> 11;
         case 46 -> 62;
         case 47 -> 31;
         case 48 -> 19;
         case 49 -> 3;
         case 50 -> 32;
         case 51 -> 50;
         case 52 -> 12;
         case 53 -> 61;
         case 54 -> 20;
         case 55 -> 37;
         case 56 -> 35;
         case 57 -> 24;
         case 58 -> 13;
         case 59 -> 29;
         case 60 -> 10;
         case 61 -> 9;
         case 62 -> 22;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void a() {
      c[0] = "b\u00035]";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = "usGl";
      c[3] = "'\u0016\u0000c";
      c[4] = "\u0006~\u0007Y\u001fG\rq\u0016\u0016~I\u0006z\u0012L";
      c[5] = "cG8\u0012jk9U5q\n\fj\u001bm\u000e-n*ZbMS";
      c[6] = "S\u0006T26g\t\u0014YQ\u007f\u0000ZZ\u0001.qb\u001a\u001b\u000em\u000f";
      c[7] = "\u0000|>N1*E!#N\\89#<\u001b&!^u0\tdQ\u0003{0\u000f,6Uw\"M\\";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4], false, ty.class.getClassLoader());
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = a(var12, var10, var11);
         if (var13 != null) {
            c[var4] = new SimpleImmutableEntry<>(var13, var8);
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = b(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = new SimpleImmutableEntry<>(var13, var8);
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
            var12 = b(313590955161061L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)((SimpleImmutableEntry)var5).getKey();
      }

      String var6 = d[var4];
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
            c[var4] = new SimpleImmutableEntry<>(var26, var8);
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = b(313590955161061L, 0L);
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
                  c[var4] = new SimpleImmutableEntry<>(var19, var8);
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
            var23 = b(313590955161061L, 0L);
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'w' && var8 != 237 && var8 != 206 && var8 != 212) {
            var11 = d(var4, var6);
            Class var17 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Q') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 186) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = (Class)((SimpleImmutableEntry)c[a(var4, var6)]).getValue();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'w') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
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
         throw new RuntimeException("a/ty" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
