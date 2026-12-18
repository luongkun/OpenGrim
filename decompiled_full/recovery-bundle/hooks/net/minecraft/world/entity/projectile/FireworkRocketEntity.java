package net.minecraft.world.entity.projectile;

import a.ER;
import a.TU;
import a.V3;
import a._P;
import a.pi;
import a.uX;
import it.unimi.dsi.fastutil.doubles.DoubleDoubleImmutablePair;
import java.util.List;
import java.util.OptionalInt;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.SynchedEntityData.Builder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.item.component.Fireworks;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class FireworkRocketEntity extends Projectile implements ItemSupplier {
   private static final EntityDataAccessor<ItemStack> DATA_ID_FIREWORKS_ITEM = SynchedEntityData.defineId(
      FireworkRocketEntity.class, EntityDataSerializers.ITEM_STACK
   );
   private static final EntityDataAccessor<OptionalInt> DATA_ATTACHED_TO_TARGET = SynchedEntityData.defineId(
      FireworkRocketEntity.class, EntityDataSerializers.OPTIONAL_UNSIGNED_INT
   );
   private static final EntityDataAccessor<Boolean> DATA_SHOT_AT_ANGLE = SynchedEntityData.defineId(FireworkRocketEntity.class, EntityDataSerializers.BOOLEAN);
   private static final int DEFAULT_LIFE = 0;
   private static final int DEFAULT_LIFE_TIME = 0;
   private static final boolean DEFAULT_SHOT_AT_ANGLE = false;
   private int life = 0;
   private int lifetime = 0;
   private LivingEntity attachedToEntity;

   public FireworkRocketEntity(Level var1, ItemStack var2, Entity var3, double var4, double var6, double var8, boolean var10) {
      this(var1, var2, var4, var6, var8, var10);
      this.setOwner(var3);
   }

   public FireworkRocketEntity(Level var1, ItemStack var2, double var3, double var5, double var7, boolean var9) {
      this(var1, var3, var5, var7, var2);
      this.entityData.set(DATA_SHOT_AT_ANGLE, var9);
   }

   public FireworkRocketEntity(Level var1, ItemStack var2, LivingEntity var3) {
      this(var1, var3, var3.getX(), var3.getY(), var3.getZ(), var2);
      this.entityData.set(DATA_ATTACHED_TO_TARGET, OptionalInt.of(var3.getId()));
      this.attachedToEntity = var3;
   }

   public FireworkRocketEntity(EntityType<? extends FireworkRocketEntity> var1, Level var2) {
      super(var1, var2);
   }

   public FireworkRocketEntity(Level var1, double var2, double var4, double var6, ItemStack var8) {
      super(EntityTypes.FIREWORK_ROCKET, var1);
      this.life = 0;
      this.setPos(var2, var4, var6);
      this.entityData.set(DATA_ID_FIREWORKS_ITEM, var8.copy());
      int var9 = 1;
      Fireworks var10 = (Fireworks)var8.get(DataComponents.FIREWORKS);
      if (var10 != null) {
         var9 += var10.flightDuration();
      }

      this.setDeltaMovement(this.random.triangle(0.0, 0.002297), 0.05, this.random.triangle(0.0, 0.002297));
      this.lifetime = 10 * var9 + this.random.nextInt(6) + this.random.nextInt(7);
   }

   public FireworkRocketEntity(Level var1, Entity var2, double var3, double var5, double var7, ItemStack var9) {
      this(var1, var3, var5, var7, var9);
      this.setOwner(var2);
   }

   public void tick() {
      super.tick();
      HitResult var1;
      if (this.isAttachedToEntity()) {
         if (this.attachedToEntity == null) {
            ((OptionalInt)this.entityData.get(DATA_ATTACHED_TO_TARGET)).ifPresent(var1x -> {
               if (this.level().getEntity(var1x) instanceof LivingEntity var3x) {
                  this.attachedToEntity = var3x;
               }
            });
         }

         if (this.attachedToEntity != null) {
            Vec3 var2;
            if (this.attachedToEntity.isFallFlying()) {
               Vec3 var9 = this.attachedToEntity.getLookAngle();
               Vec3 var10000;
               if (this.attachedToEntity != V3.p.player) {
                  var10000 = var9;
               } else {
                  ER var10 = _P.n();
                  if (var10 == null) {
                     var10000 = var9;
                  } else {
                     TU var11 = var10.I();
                     var10000 = var11 == null ? var9 : pi.m(var11.s());
                  }
               }

               Vec3 var3 = var10000;
               double var12 = 1.5;
               uX var15 = _P.H(uX.class);
               if (var15 != null && var15.L()) {
                  var15.n().f();
               } else {
                  double var26 = 1.5;
               }

               double var6 = 0.1;
               Vec3 var8 = this.attachedToEntity.getDeltaMovement();
               LivingEntity var27 = this.attachedToEntity;
               double var10002 = var3.x * 0.1;
               double var10003 = var3.x;
               var12 = 1.5;
               var15 = _P.H(uX.class);
               var10002 += (var10003 * (var15 != null && var15.L() ? var15.n().f() : 1.5) - var8.x) * 0.5;
               var10003 = var3.y * 0.1;
               double var10004 = var3.y;
               var12 = 1.5;
               var15 = _P.H(uX.class);
               var10003 += (var10004 * (var15 != null && var15.L() ? var15.n().f() : 1.5) - var8.y) * 0.5;
               var10004 = var3.z * 0.1;
               double var10005 = var3.z;
               var12 = 1.5;
               var15 = _P.H(uX.class);
               var27.setDeltaMovement(var8.add(var10002, var10003, var10004 + (var10005 * (var15 != null && var15.L() ? var15.n().f() : 1.5) - var8.z) * 0.5));
               var2 = this.attachedToEntity.getHandHoldingItemAngle(Items.FIREWORK_ROCKET);
            } else {
               var2 = Vec3.ZERO;
            }

            this.setPos(this.attachedToEntity.getX() + var2.x, this.attachedToEntity.getY() + var2.y, this.attachedToEntity.getZ() + var2.z);
            this.setDeltaMovement(this.attachedToEntity.getDeltaMovement());
         }

         var1 = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
      } else {
         if (!this.isShotAtAngle()) {
            double var16 = this.horizontalCollision ? 1.0 : 1.15;
            this.setDeltaMovement(this.getDeltaMovement().multiply(var16, 1.0, var16).add(0.0, 0.04, 0.0));
         }

         Vec3 var17 = this.getDeltaMovement();
         var1 = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
         this.move(MoverType.SELF, var17);
         this.applyEffectsFromBlocks();
         this.setDeltaMovement(var17);
      }

      if (!this.noPhysics && this.isAlive() && var1.getType() != Type.MISS) {
         this.hitTargetOrDeflectSelf(var1);
         this.needsSync = true;
      }

      this.updateRotation();
      if (this.life == 0 && !this.isSilent()) {
         this.level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.FIREWORK_ROCKET_LAUNCH, SoundSource.AMBIENT, 3.0F, 1.0F);
      }

      this.life++;
      if (this.level().isClientSide() && this.life % 2 < 2) {
         this.level()
            .addParticle(
               ParticleTypes.FIREWORK,
               this.getX(),
               this.getY(),
               this.getZ(),
               this.random.nextGaussian() * 0.05,
               -this.getDeltaMovement().y * 0.5,
               this.random.nextGaussian() * 0.05
            );
      }

      if (this.life > this.lifetime && this.level() instanceof ServerLevel var18) {
         this.explode(var18);
      }
   }

   public ItemStack getItem() {
      return (ItemStack)this.entityData.get(DATA_ID_FIREWORKS_ITEM);
   }

   protected void onHitEntity(EntityHitResult var1) {
      super.onHitEntity(var1);
      if (this.level() instanceof ServerLevel var2) {
         this.explode(var2);
      }
   }

   private static ItemStack getDefaultItem() {
      return new ItemStack(Items.FIREWORK_ROCKET);
   }

   private boolean hasExplosion() {
      return !this.getExplosions().isEmpty();
   }

   private boolean isAttachedToEntity() {
      return ((OptionalInt)this.entityData.get(DATA_ATTACHED_TO_TARGET)).isPresent();
   }

   private void dealExplosionDamage(ServerLevel var1) {
      float var2 = 0.0F;
      List var3 = this.getExplosions();
      if (!var3.isEmpty()) {
         var2 = 5.0F + var3.size() * 2;
      }

      if (var2 > 0.0F) {
         if (this.attachedToEntity != null) {
            this.attachedToEntity.hurtServer(var1, this.damageSources().fireworks(this, this.getOwner()), 5.0F + var3.size() * 2);
         }

         double var4 = 5.0;
         Vec3 var6 = this.position();

         for (LivingEntity var9 : this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(5.0))) {
            if (var9 != this.attachedToEntity && !(this.distanceToSqr(var9) > 25.0)) {
               boolean var10 = false;

               for (int var11 = 0; var11 < 2; var11++) {
                  Vec3 var12 = new Vec3(var9.getX(), var9.getY(0.5 * var11), var9.getZ());
                  BlockHitResult var13 = this.level().clip(new ClipContext(var6, var12, Block.COLLIDER, Fluid.NONE, this));
                  if (var13.getType() == Type.MISS) {
                     var10 = true;
                     break;
                  }
               }

               if (var10) {
                  float var14 = var2 * (float)Math.sqrt((5.0 - this.distanceTo(var9)) / 5.0);
                  var9.hurtServer(var1, this.damageSources().fireworks(this, this.getOwner()), var14);
               }
            }
         }
      }
   }

   private List<FireworkExplosion> getExplosions() {
      ItemStack var1 = (ItemStack)this.entityData.get(DATA_ID_FIREWORKS_ITEM);
      Fireworks var2 = (Fireworks)var1.get(DataComponents.FIREWORKS);
      return var2 != null ? var2.explosions() : List.of();
   }

   public boolean isShotAtAngle() {
      return (Boolean)this.entityData.get(DATA_SHOT_AT_ANGLE);
   }

   private void explode(ServerLevel var1) {
      var1.broadcastEntityEvent(this, (byte)17);
      this.gameEvent(GameEvent.EXPLODE, this.getOwner());
      this.dealExplosionDamage(var1);
      this.discard();
   }

   protected void defineSynchedData(Builder var1) {
      var1.define(DATA_ID_FIREWORKS_ITEM, getDefaultItem());
      var1.define(DATA_ATTACHED_TO_TARGET, OptionalInt.empty());
      var1.define(DATA_SHOT_AT_ANGLE, false);
   }

   protected void addAdditionalSaveData(ValueOutput var1) {
      super.addAdditionalSaveData(var1);
      var1.putInt("Life", this.life);
      var1.putInt("LifeTime", this.lifetime);
      var1.store("FireworksItem", ItemStack.CODEC, this.getItem());
      var1.putBoolean("ShotAtAngle", (Boolean)this.entityData.get(DATA_SHOT_AT_ANGLE));
   }

   public boolean shouldRender(double var1, double var3, double var5) {
      return super.shouldRender(var1, var3, var5) && !this.isAttachedToEntity();
   }

   public boolean shouldRenderAtSqrDistance(double var1) {
      return var1 < 4096.0 && !this.isAttachedToEntity();
   }

   protected void readAdditionalSaveData(ValueInput var1) {
      super.readAdditionalSaveData(var1);
      this.life = var1.getIntOr("Life", 0);
      this.lifetime = var1.getIntOr("LifeTime", 0);
      this.entityData.set(DATA_ID_FIREWORKS_ITEM, var1.read("FireworksItem", ItemStack.CODEC).orElse(getDefaultItem()));
      this.entityData.set(DATA_SHOT_AT_ANGLE, var1.getBooleanOr("ShotAtAngle", false));
   }

   public void handleEntityEvent(byte var1) {
      if (var1 == 17 && this.level().isClientSide()) {
         Vec3 var2 = this.getDeltaMovement();
         this.level().createFireworks(this.getX(), this.getY(), this.getZ(), var2.x, var2.y, var2.z, this.getExplosions());
      }

      super.handleEntityEvent(var1);
   }

   public boolean isAttackable() {
      return false;
   }

   protected void onHitBlock(BlockHitResult var1) {
      BlockPos var2 = new BlockPos(var1.getBlockPos());
      this.level().getBlockState(var2).entityInside(this.level(), var2, this, InsideBlockEffectApplier.NOOP, true);
      if (this.level() instanceof ServerLevel var3 && this.hasExplosion()) {
         this.explode(var3);
      }

      super.onHitBlock(var1);
   }

   public DoubleDoubleImmutablePair calculateHorizontalHurtKnockbackDirection(LivingEntity var1, DamageSource var2) {
      double var3 = var1.position().x - this.position().x;
      double var5 = var1.position().z - this.position().z;
      return DoubleDoubleImmutablePair.of(var3, var5);
   }
}
