package net.minecraft.world.entity;

import a.Av;
import a.Dr;
import a.ER;
import a.J4;
import a.JS;
import a.JV;
import a.Li;
import a.OM;
import a.P2;
import a.TU;
import a.UP;
import a.V3;
import a._P;
import a.su;
import a.uC;
import a.u_;
import a.xB;
import a.zd;
import b.b;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.llamalad7.mixinextras.sugar.impl.ref.generated.LocalRefImpl;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.doubles.DoubleDoubleImmutablePair;
import it.unimi.dsi.fastutil.objects.Object2LongMap;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.block.v1.BlockFunctionalityTags;
import net.fabricmc.fabric.api.entity.event.v1.EntityElytraEvents;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityCombatEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.EntityElytraEvents.Allow;
import net.fabricmc.fabric.api.entity.event.v1.EntityElytraEvents.Custom;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents.AllowBed;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents.ModifySleepingDirection;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents.ModifyWakeUpPosition;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents.SetBedOccupationState;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents.StartSleeping;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents.StopSleeping;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityCombatEvents.AfterKilledOtherEntity;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AfterDamage;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AfterDeath;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AllowDamage;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AllowDeath;
import net.fabricmc.fabric.api.entity.event.v1.effect.ServerMobEffectEvents;
import net.fabricmc.fabric.api.entity.event.v1.effect.ServerMobEffectEvents.AfterAdd;
import net.fabricmc.fabric.api.entity.event.v1.effect.ServerMobEffectEvents.AfterRemove;
import net.fabricmc.fabric.api.entity.event.v1.effect.ServerMobEffectEvents.AllowAdd;
import net.fabricmc.fabric.api.entity.event.v1.effect.ServerMobEffectEvents.AllowEarlyRemove;
import net.fabricmc.fabric.api.entity.event.v1.effect.ServerMobEffectEvents.BeforeAdd;
import net.fabricmc.fabric.api.entity.event.v1.effect.ServerMobEffectEvents.BeforeRemove;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents.EquipmentChange;
import net.fabricmc.fabric.api.item.v1.EquipmentSlotProvider;
import net.fabricmc.fabric.api.util.EventResult;
import net.fabricmc.fabric.impl.content.registry.fluid.EntityFluidInteractionRegistryImpl;
import net.fabricmc.fabric.impl.entity.event.effect.MobEffectUtil;
import net.fabricmc.fabric.impl.particle.BlockParticleOptionExtension;
import net.fabricmc.fabric.mixin.content.registry.fluid.LivingEntityAccessor;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.commands.arguments.EntityAnchorArgument.Anchor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundRemoveMobEffectPacket;
import net.minecraft.network.protocol.game.ClientboundSetEquipmentPacket;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.waypoints.ServerWaypointManager;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.util.BlockUtil.FoundRectangle;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.CombatTracker;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.EquipmentSlot.Type;
import net.minecraft.world.entity.LivingEntity.1;
import net.minecraft.world.entity.LivingEntity.Fallsounds;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.Brain.Packed;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.item.component.DeathProtection;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.effects.EnchantmentLocationBasedEffect;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HoneyBlock;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.PowderSnowBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.LootParams.Builder;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.waypoints.WaypointTransmitter;
import net.minecraft.world.waypoints.Waypoint.Icon;
import net.minecraft.world.waypoints.WaypointTransmitter.Connection;
import net.minecraft.world.waypoints.WaypointTransmitter.EntityAzimuthConnection;
import net.minecraft.world.waypoints.WaypointTransmitter.EntityBlockConnection;
import net.minecraft.world.waypoints.WaypointTransmitter.EntityChunkConnection;
import org.jetbrains.annotations.Contract;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public abstract class LivingEntity extends Entity implements Attackable, WaypointTransmitter, LivingEntityAccessor {
   private static final Logger LOGGER = LogUtils.getLogger();
   private static final String TAG_ACTIVE_EFFECTS = "active_effects";
   public static final String TAG_ATTRIBUTES = "attributes";
   public static final String TAG_SLEEPING_POS = "sleeping_pos";
   public static final String TAG_EQUIPMENT = "equipment";
   public static final String TAG_BRAIN = "Brain";
   public static final String TAG_FALL_FLYING = "FallFlying";
   public static final String TAG_HURT_TIME = "HurtTime";
   public static final String TAG_DEATH_TIME = "DeathTime";
   public static final String TAG_HEALTH = "Health";
   private static final Identifier SPEED_MODIFIER_POWDER_SNOW_ID = Identifier.withDefaultNamespace("powder_snow");
   private static final Identifier SPRINTING_MODIFIER_ID = Identifier.withDefaultNamespace("sprinting");
   private static final AttributeModifier SPEED_MODIFIER_SPRINTING = new AttributeModifier(SPRINTING_MODIFIER_ID, 0.3F, Operation.ADD_MULTIPLIED_TOTAL);
   public static final int EQUIPMENT_SLOT_OFFSET = 98;
   public static final int ARMOR_SLOT_OFFSET = 100;
   public static final int BODY_ARMOR_OFFSET = 105;
   public static final int SADDLE_OFFSET = 106;
   public static final int PLAYER_HURT_EXPERIENCE_TIME = 100;
   private static final int DAMAGE_SOURCE_TIMEOUT = 40;
   public static final double MIN_MOVEMENT_DISTANCE = 0.003;
   public static final double DEFAULT_BASE_GRAVITY = 0.08;
   public static final int DEATH_DURATION = 20;
   protected static final float INPUT_FRICTION = 0.98F;
   private static final int TICKS_PER_ELYTRA_FREE_FALL_EVENT = 10;
   private static final int FREE_FALL_EVENTS_PER_ELYTRA_BREAK = 2;
   public static final float BASE_JUMP_POWER = 0.42F;
   protected static final float DEFAULT_KNOCKBACK = 0.4F;
   protected static final int INVULNERABLE_DURATION = 20;
   protected static final int HURT_DURATION_TICKS = 10;
   private static final double CLIMBING_VERTICAL_SPEED = 0.2;
   private static final float SWIM_AMOUNT_PER_TICK = 0.09F;
   private static final double MAX_LINE_OF_SIGHT_TEST_RANGE = 128.0;
   protected static final int LIVING_ENTITY_FLAG_IS_USING = 1;
   protected static final int LIVING_ENTITY_FLAG_OFF_HAND = 2;
   protected static final int LIVING_ENTITY_FLAG_SPIN_ATTACK = 4;
   protected static final EntityDataAccessor<Byte> DATA_LIVING_ENTITY_FLAGS = SynchedEntityData.defineId(LivingEntity.class, EntityDataSerializers.BYTE);
   public static EntityDataAccessor<Float> DATA_HEALTH_ID = SynchedEntityData.defineId(LivingEntity.class, EntityDataSerializers.FLOAT);
   private static final EntityDataAccessor<List<ParticleOptions>> DATA_EFFECT_PARTICLES = SynchedEntityData.defineId(
      LivingEntity.class, EntityDataSerializers.PARTICLES
   );
   private static final EntityDataAccessor<Boolean> DATA_EFFECT_AMBIENCE_ID = SynchedEntityData.defineId(LivingEntity.class, EntityDataSerializers.BOOLEAN);
   private static final EntityDataAccessor<Integer> DATA_ARROW_COUNT_ID = SynchedEntityData.defineId(LivingEntity.class, EntityDataSerializers.INT);
   private static final EntityDataAccessor<Integer> DATA_STINGER_COUNT_ID = SynchedEntityData.defineId(LivingEntity.class, EntityDataSerializers.INT);
   private static final EntityDataAccessor<Optional<BlockPos>> SLEEPING_POS_ID = SynchedEntityData.defineId(
      LivingEntity.class, EntityDataSerializers.OPTIONAL_BLOCK_POS
   );
   private static final int PARTICLE_FREQUENCY_WHEN_INVISIBLE = 15;
   protected static final EntityDimensions SLEEPING_DIMENSIONS = EntityDimensions.fixed(0.2F, 0.2F).withEyeHeight(0.2F);
   public static final float EXTRA_RENDER_CULLING_SIZE_WITH_BIG_HAT = 0.5F;
   public static final float DEFAULT_BABY_SCALE = 0.5F;
   protected static final float SWIMMING_VERTICAL_SPEED = 0.04F;
   private static final int CURRENT_IMPULSE_CONTEXT_RESET_GRACE_TIME_TICKS = 40;
   private static final int DEFAULT_CURRENT_IMPULSE_CONTEXT_RESET_GRACE_TIME = 0;
   public static final float BASE_HORIZONTAL_AIR_DRAG = 0.91F;
   public static final float BASE_VERTICAL_AIR_DRAG = 0.98F;
   public static final float WATER_DRAG = 0.8F;
   public static final float SPRINTING_WATER_DRAG = 0.9F;
   public static final float LAVA_DRAG = 0.5F;
   public static final float LAVA_SHALLOW_VERTICAL_DRAG = 0.8F;
   public static final float DOLPHINS_GRACE_WATER_DRAG = 0.96F;
   public static final float FLYING_AIR_DRAG = 0.91F;
   public static final float FLYING_VERTICAL_AIR_DRAG = 0.91F;
   public static final float FLYING_LAVA_DRAG = 0.5F;
   public static final float FLYING_WATER_DRAG = 0.8F;
   public static final float ELYTRA_HORIZONTAL_AIR_DRAG = 0.99F;
   public static final float ELYTRA_VERTICAL_AIR_DRAG = 0.98F;
   public static final float BASE_SWIM_SPEED = 0.02F;
   private int currentImpulseContextResetGraceTime = 0;
   public static final Predicate<LivingEntity> PLAYER_NOT_WEARING_DISGUISE_ITEM = var0 -> {
      if (var0 instanceof Player var1) {
         ItemStack var2 = var1.getItemBySlot(EquipmentSlot.HEAD);
         return !var2.is(ItemTags.GAZE_DISGUISE_EQUIPMENT);
      } else {
         return true;
      }
   };
   private final AttributeMap attributes;
   private final CombatTracker combatTracker = new CombatTracker(this);
   private final Map<Holder<MobEffect>, MobEffectInstance> activeEffects = Maps.newHashMap();
   private final Map<EquipmentSlot, ItemStack> lastEquipmentItems = Util.makeEnumMap(EquipmentSlot.class, var0 -> ItemStack.EMPTY);
   public boolean swinging;
   private boolean discardFriction = false;
   public InteractionHand swingingArm;
   public int swingTime;
   public int removeArrowTime;
   public int removeStingerTime;
   public int hurtTime;
   public int hurtDuration;
   public int deathTime;
   public float oAttackAnim;
   public float attackAnim;
   public int attackStrengthTicker;
   protected int itemSwapTicker;
   public final WalkAnimationState walkAnimation = new WalkAnimationState();
   public float yBodyRot;
   public float yBodyRotO;
   public float yHeadRot;
   public float yHeadRotO;
   public final ElytraAnimationState elytraAnimationState = new ElytraAnimationState(this);
   protected EntityReference<Player> lastHurtByPlayer;
   protected int lastHurtByPlayerMemoryTime;
   protected boolean dead;
   protected int noActionTime;
   protected float lastHurt;
   protected boolean jumping;
   public float xxa;
   public float yya;
   public float zza;
   protected final InterpolationHandler interpolation = new InterpolationHandler(this);
   protected double lerpYHeadRot;
   protected int lerpHeadSteps;
   private boolean effectsDirty = true;
   private EntityReference<LivingEntity> lastHurtByMob;
   private int lastHurtByMobTimestamp;
   private LivingEntity lastHurtMob;
   private int lastHurtMobTimestamp;
   private float speed;
   public int noJumpDelay;
   private float absorptionAmount;
   protected ItemStack useItem = ItemStack.EMPTY;
   protected int useItemRemaining;
   protected int fallFlyTicks;
   private long lastKineticHitFeedbackTime = -2147483648L;
   private BlockPos lastPos;
   private Optional<BlockPos> lastClimbablePos = Optional.empty();
   private DamageSource lastDamageSource;
   private long lastDamageStamp;
   protected int autoSpinAttackTicks;
   protected float autoSpinAttackDmg;
   protected ItemStack autoSpinAttackItemStack;
   protected Object2LongMap<Entity> recentKineticEnemies;
   private float swimAmount;
   private float swimAmountO;
   protected Brain<?> brain;
   private boolean skipDropExperience;
   private final EnumMap<EquipmentSlot, Reference2ObjectMap<Enchantment, Set<EnchantmentLocationBasedEffect>>> activeLocationDependentEnchantments = new EnumMap<>(
      EquipmentSlot.class
   );
   protected final EntityEquipment equipment;
   private Icon locatorBarIcon = new Icon();
   public Vec3 currentImpulseImpactPos;

   protected LivingEntity(EntityType<? extends LivingEntity> var1, Level var2) {
      super(var1, var2);
      this.attributes = new AttributeMap(DefaultAttributes.getSupplier(var1));
      this.setHealth(this.getMaxHealth());
      this.equipment = this.createEquipment();
      this.blocksBuilding = true;
      this.reapplyPosition();
      this.setYRot(this.random.nextFloat() * (float) (Math.PI * 2));
      this.yHeadRot = this.getYRot();
      this.brain = this.makeBrain(Packed.EMPTY);
   }

   @Override
   public void remove(RemovalReason var1) {
      if ((var1 == RemovalReason.KILLED || var1 == RemovalReason.DISCARDED) && this.level() instanceof ServerLevel var2) {
         this.triggerOnDeathMobEffects(var2, var1);
      }

      super.remove(var1);
      this.brain.clearMemories();
   }

   @Override
   public boolean isAlive() {
      return !this.isRemoved() && this.getHealth() > 0.0F;
   }

   @Override
   public SlotAccess getSlot(int var1) {
      EquipmentSlot var2 = getEquipmentSlot(var1);
      return var2 != null ? createEquipmentSlotAccess(this, var2) : super.getSlot(var1);
   }

   private LivingEntity self() {
      return this;
   }

   public AttributeMap getAttributes() {
      return this.attributes;
   }

   public AttributeInstance getAttribute(Holder<Attribute> var1) {
      return this.getAttributes().getInstance(var1);
   }

   @Override
   public void push(Entity var1) {
      if (!this.isSleeping()) {
         super.push(var1);
      }
   }

   @Override
   public void kill(ServerLevel var1) {
      this.hurtServer(var1, this.damageSources().genericKill(), Float.MAX_VALUE);
   }

   public void handleExtraItemsCreatedOnUse(ItemStack var1) {
   }

   public boolean isBlocking() {
      return this.getItemBlockingWith() != null;
   }

   public void take(Entity var1, int var2) {
      if (!var1.isRemoved() && !this.level().isClientSide() && (var1 instanceof ItemEntity || var1 instanceof AbstractArrow || var1 instanceof ExperienceOrb)) {
         ((ServerLevel)this.level()).getChunkSource().sendToTrackingPlayers(var1, new ClientboundTakeItemEntityPacket(var1.getId(), this.getId(), var2));
      }
   }

   public double getAttributeValue(Holder<Attribute> var1) {
      return this.getAttributes().getValue(var1);
   }

   @Override
   public void tick() {
      super.tick();
      this.updatingUsingItem();
      this.updateSwimAmount();
      if (!this.level().isClientSide()) {
         int var1 = this.getArrowCount();
         if (var1 > 0) {
            if (this.removeArrowTime <= 0) {
               this.removeArrowTime = 20 * (30 - var1);
            }

            this.removeArrowTime--;
            if (this.removeArrowTime <= 0) {
               this.setArrowCount(var1 - 1);
            }
         }

         int var2 = this.getStingerCount();
         if (var2 > 0) {
            if (this.removeStingerTime <= 0) {
               this.removeStingerTime = 20 * (30 - var2);
            }

            this.removeStingerTime--;
            if (this.removeStingerTime <= 0) {
               this.setStingerCount(var2 - 1);
            }
         }

         this.detectEquipmentUpdates();
         if (this.tickCount % 20 == 0) {
            this.getCombatTracker().recheckStatus();
         }

         if (this.isSleeping() && (!this.canInteractWithLevel() || !this.checkBedExists())) {
            this.stopSleeping();
         }
      }

      if (!this.isRemoved()) {
         this.aiStep();
      }

      double var10 = this.getX() - this.xo;
      double var3 = this.getZ() - this.zo;
      float var5 = (float)(var10 * var10 + var3 * var3);
      float var6 = this.yBodyRot;
      if (var5 > 0.0025000002F) {
         float var7 = (float)Mth.atan2(var3, var10) * (180.0F / (float)Math.PI) - 90.0F;
         float var9 = this.getYRot();
         float var8 = Mth.abs(Mth.wrapDegrees(Dr.i(this, var9)) - var7);
         if (95.0F < var8 && var8 < 265.0F) {
            var6 = var7 - 180.0F;
         } else {
            var6 = var7;
         }
      }

      if (this.attackAnim > 0.0F) {
         float var12 = this.getYRot();
         var6 = Dr.i(this, var12);
      }

      ProfilerFiller var11 = Profiler.get();
      var11.push("headTurn");
      this.tickHeadTurn(var6);
      var11.pop();
      var11.push("rangeChecks");

      while (true) {
         float var13 = this.getYRot();
         if (!(Dr.i(this, var13) - this.yRotO < -180.0F)) {
            while (true) {
               var13 = this.getYRot();
               if (!(Dr.i(this, var13) - this.yRotO >= 180.0F)) {
                  while (this.yBodyRot - this.yBodyRotO < -180.0F) {
                     this.yBodyRotO -= 360.0F;
                  }

                  while (this.yBodyRot - this.yBodyRotO >= 180.0F) {
                     this.yBodyRotO += 360.0F;
                  }

                  while (this.getXRot() - this.xRotO < -180.0F) {
                     this.xRotO -= 360.0F;
                  }

                  while (this.getXRot() - this.xRotO >= 180.0F) {
                     this.xRotO += 360.0F;
                  }

                  while (this.yHeadRot - this.yHeadRotO < -180.0F) {
                     this.yHeadRotO -= 360.0F;
                  }

                  while (this.yHeadRot - this.yHeadRotO >= 180.0F) {
                     this.yHeadRotO += 360.0F;
                  }

                  var11.pop();
                  if (this.isFallFlying()) {
                     this.fallFlyTicks++;
                  } else {
                     this.fallFlyTicks = 0;
                  }

                  if (this.isSleeping()) {
                     this.setXRot(0.0F);
                  }

                  this.refreshDirtyAttributes();
                  this.elytraAnimationState.tick();
                  if (this.currentImpulseContextResetGraceTime > 0) {
                     this.currentImpulseContextResetGraceTime--;
                  }

                  return;
               }

               this.yRotO += 360.0F;
            }
         }

         this.yRotO -= 360.0F;
      }
   }

   public ItemEntity drop(ItemStack var1, boolean var2, boolean var3) {
      if (var1.isEmpty()) {
         return null;
      }

      if (this.level().isClientSide()) {
         this.swing(InteractionHand.MAIN_HAND);
         return null;
      }

      ItemEntity var4 = this.createItemStackToDrop(var1, var2, var3);
      if (var4 != null) {
         this.level().addFreshEntity(var4);
      }

      return var4;
   }

   @Override
   public final EntityDimensions getDimensions(Pose var1) {
      EntityDimensions var10000;
      if (var1 == Pose.SLEEPING) {
         var10000 = SLEEPING_DIMENSIONS;
      } else {
         EntityDimensions var2 = this.getDefaultDimensions(var1);
         if (var2 != null) {
            var10000 = var2;
         } else {
            label24: {
               if (_P.e(xB.class)) {
                  EntityDimensions var3 = this.getType().getDimensions();
                  if (var3 != null) {
                     var10000 = var3.scale(this.getAgeScale());
                     break label24;
                  }
               }

               var10000 = EntityDimensions.fixed(0.6F, 1.8F);
            }
         }

         var10000 = var10000.scale(this.getScale());
      }

      return var10000;
   }

   public void setItemInHand(InteractionHand var1, ItemStack var2) {
      if (var1 == InteractionHand.MAIN_HAND) {
         this.setItemSlot(EquipmentSlot.MAINHAND, var2);
      } else {
         if (var1 != InteractionHand.OFF_HAND) {
            throw new IllegalArgumentException("Invalid hand " + var1);
         }

         this.setItemSlot(EquipmentSlot.OFFHAND, var2);
      }
   }

   protected EntityDimensions getDefaultDimensions(Pose var1) {
      return this.getType().getDimensions().scale(this.getAgeScale());
   }

   public void travel(Vec3 var1) {
      if (this.shouldTravelInFluid(this.level().getFluidState(this.blockPosition()))) {
         this.travelInFluid(var1);
      } else if (this.isFallFlying()) {
         this.travelFallFlying(var1);
      } else {
         this.travelInAir(var1);
      }
   }

   public final float getScale() {
      AttributeMap var1 = this.getAttributes();
      return var1 == null ? 1.0F : this.sanitizeScale((float)var1.getValue(Attributes.SCALE));
   }

   @Override
   public void lookAt(Anchor var1, Vec3 var2) {
      super.lookAt(var1, var2);
      this.yHeadRotO = this.yHeadRot;
      this.yBodyRot = this.yHeadRot;
      this.yBodyRotO = this.yBodyRot;
   }

   @Override
   public float getVisualRotationYInDegrees() {
      return this.yBodyRot;
   }

   public boolean hasEffect(Holder<MobEffect> var1) {
      b var2 = new b(true);
      var1 = var1;
      u_ var3 = _P.H(u_.class);
      if (var3 != null && var3.L()) {
         if (var1 == MobEffects.NAUSEA && var3.A().P()) {
            var2.d(false);
            var2.c(true);
         } else if (var1 == MobEffects.BLINDNESS && var3.z().P()) {
            var2.d(false);
            var2.c(true);
         } else if (var1 == MobEffects.DARKNESS && var3.N().P()) {
            var2.d(false);
            var2.c(true);
         }
      }

      return var2.a() ? (Boolean)var2.b() : this.activeEffects.containsKey(var1);
   }

   public boolean addEffect(MobEffectInstance var1, Entity var2) {
      if (!this.canBeAffected(var1)) {
         return false;
      }

      Map var10000 = this.activeEffects;
      Holder var10001 = var1.getEffect();
      this.handler$zff000$fabric_entity_events_v1$beforeAddEffect/* $VF was: handler$zff000$fabric-entity-events-v1$beforeAddEffect */(var1, var2, null);
      MobEffectInstance var3 = (MobEffectInstance)var10000.get(var10001);
      boolean var4 = false;
      if (var3 == null) {
         this.activeEffects.put(var1.getEffect(), var1);
         this.onEffectAdded(var1, var2);
         var4 = true;
         var1.onEffectAdded(this);
      } else if (var3.update(var1)) {
         this.onEffectUpdated(var3, true, var2);
         var4 = true;
      }

      var1.onEffectStarted(this);
      return var4;
   }

   public final boolean addEffect(MobEffectInstance var1) {
      return this.addEffect(var1, null);
   }

   public MobEffectInstance getEffect(Holder<MobEffect> var1) {
      return this.activeEffects.get(var1);
   }

   public void heal(float var1) {
      float var2 = this.getHealth();
      if (var2 > 0.0F) {
         this.setHealth(var2 + var1);
      }
   }

   public float getHealth() {
      return (Float)this.entityData.get(DATA_HEALTH_ID);
   }

   @Override
   public boolean causeFallDamage(double var1, float var3, DamageSource var4) {
      double var5;
      if (this.isIgnoringFallDamageFromCurrentImpulse()) {
         var5 = Math.min(var1, this.currentImpulseImpactPos.y - this.getY());
         boolean var7 = var5 <= 0.0;
         if (var7) {
            this.resetCurrentImpulseContext();
         } else {
            this.tryResetCurrentImpulseContext();
         }
      } else {
         var5 = var1;
      }

      boolean var9 = super.causeFallDamage(var5, var3, var4);
      int var8 = this.calculateFallDamage(var5, var3);
      if (var8 > 0) {
         this.resetCurrentImpulseContext();
         this.playSound(this.getFallDamageSound(var8), 1.0F, 1.0F);
         this.playBlockFallSound();
         this.hurt(var4, var8);
         return true;
      } else {
         return var9;
      }
   }

   protected boolean dropFromLootTable(
      ServerLevel var1, ResourceKey<LootTable> var2, Function<Builder, LootParams> var3, BiConsumer<ServerLevel, ItemStack> var4
   ) {
      LootTable var5 = var1.getServer().reloadableRegistries().getLootTable(var2);
      LootParams var6 = (LootParams)var3.apply(new Builder(var1));
      ObjectArrayList var7 = var5.getRandomItems(var6);
      if (!var7.isEmpty()) {
         var7.forEach(var2x -> var4.accept(var1, var2x));
         return true;
      } else {
         return false;
      }
   }

   protected void dropFromLootTable(ServerLevel var1, DamageSource var2, boolean var3) {
      Optional var4 = this.getLootTable();
      if (!var4.isEmpty()) {
         this.dropFromLootTable(var1, var2, var3, (ResourceKey<LootTable>)var4.get());
      }
   }

   public void dropFromLootTable(ServerLevel var1, DamageSource var2, boolean var3, ResourceKey<LootTable> var4) {
      this.dropFromLootTable(var1, var2, var3, var4, var2x -> this.spawnAtLocation(var1, var2x));
   }

   public void dropFromLootTable(ServerLevel var1, DamageSource var2, boolean var3, ResourceKey<LootTable> var4, Consumer<ItemStack> var5) {
      LootTable var6 = var1.getServer().reloadableRegistries().getLootTable(var4);
      Builder var7 = new Builder(var1)
         .withParameter(LootContextParams.THIS_ENTITY, this)
         .withParameter(LootContextParams.ORIGIN, this.position())
         .withParameter(LootContextParams.DAMAGE_SOURCE, var2)
         .withOptionalParameter(LootContextParams.ATTACKING_ENTITY, var2.getEntity())
         .withOptionalParameter(LootContextParams.DIRECT_ATTACKING_ENTITY, var2.getDirectEntity());
      Player var8 = this.getLastHurtByPlayer();
      if (var3 && var8 != null) {
         var7 = var7.withParameter(LootContextParams.LAST_DAMAGE_PLAYER, var8).withLuck(var8.getLuck());
      }

      LootParams var9 = var7.create(LootContextParamSets.ENTITY);
      var6.getRandomItems(var9, this.getLootTableSeed(), var5);
   }

   public ItemStack getItemInHand(InteractionHand var1) {
      if (var1 == InteractionHand.MAIN_HAND) {
         return this.getItemBySlot(EquipmentSlot.MAINHAND);
      } else if (var1 == InteractionHand.OFF_HAND) {
         return this.getItemBySlot(EquipmentSlot.OFFHAND);
      } else {
         throw new IllegalArgumentException("Invalid hand " + var1);
      }
   }

   protected void dropExperience(ServerLevel var1, Entity var2) {
      if (!this.wasExperienceConsumed()
         && (
            this.isAlwaysExperienceDropper()
               || this.lastHurtByPlayerMemoryTime > 0 && this.shouldDropExperience() && (Boolean)var1.getGameRules().get(GameRules.MOB_DROPS)
         )) {
         ExperienceOrb.award(var1, this.position(), this.getExperienceReward(var1, var2));
      }
   }

   @Override
   public float getViewYRot(float var1) {
      return var1 == 1.0F ? this.yHeadRot : Mth.rotLerp(var1, this.yHeadRotO, this.yHeadRot);
   }

   private boolean wrapMethod$zff000$fabric_entity_events_v1$allowAddEffect/* $VF was: wrapMethod$zff000$fabric-entity-events-v1$allowAddEffect */(
      MobEffectInstance var1, com.llamalad7.mixinextras.injector.wrapoperation.Operation var2
   ) {
      if (this.isClient()) {
         return (Boolean)var2.call(new Object[]{var1});
      } else {
         return !((AllowAdd)ServerMobEffectEvents.ALLOW_ADD.invoker()).allowAdd(var1, this.self(), MobEffectUtil.getCommandContext())
            ? false
            : (Boolean)var2.call(new Object[]{var1});
      }
   }

   private TagKey modify$zcc000$fabric_content_registries_v0$swapFluidTag/* $VF was: modify$zcc000$fabric-content-registries-v0$swapFluidTag */(
      TagKey var1, LocalRef var2
   ) {
      TagKey var3 = (TagKey)var2.get();
      return var3 != null ? var3 : var1;
   }

   void handler$zfg000$fabric_entity_events_v1$injectElytraCheck/* $VF was: handler$zfg000$fabric-entity-events-v1$injectElytraCheck */(
      CallbackInfoReturnable var1
   ) {
      LivingEntity var2 = this;
      if (!((Allow)EntityElytraEvents.ALLOW.invoker()).allowElytraFlight(var2)) {
         var1.setReturnValue(false);
      } else {
         if (((Custom)EntityElytraEvents.CUSTOM.invoker()).useCustomElytra(var2, false)) {
            var1.setReturnValue(true);
         }
      }
   }

   private boolean redirect$zeo000$fabric_entity_events_v1$setOccupiedState/* $VF was: redirect$zeo000$fabric-entity-events-v1$setOccupiedState */(
      Level var1, BlockPos var2, BlockState var3, int var4
   ) {
      BlockState var5 = var1.getBlockState(var2);
      boolean var6 = (Boolean)var3.getValue(BedBlock.OCCUPIED);
      if (((SetBedOccupationState)EntitySleepEvents.SET_BED_OCCUPATION_STATE.invoker()).setBedOccupationState(this, var2, var5, var6)) {
         return true;
      } else {
         return var5.hasProperty(BedBlock.OCCUPIED) ? var1.setBlock(var2, (BlockState)var5.setValue(BedBlock.OCCUPIED, var6), var4) : false;
      }
   }

   private void handler$zeo000$fabric_entity_events_v1$notifyDeath/* $VF was: handler$zeo000$fabric-entity-events-v1$notifyDeath */(
      DamageSource var1, CallbackInfo var2
   ) {
      ((AfterDeath)ServerLivingEntityEvents.AFTER_DEATH.invoker()).afterDeath(this, var1);
   }

   private void handler$zeo000$fabric_entity_events_v1$onWakeUp/* $VF was: handler$zeo000$fabric-entity-events-v1$onWakeUp */(CallbackInfo var1) {
      BlockPos var2 = this.getSleepingPos().orElse(null);
      if (var2 != null) {
         ((StopSleeping)EntitySleepEvents.STOP_SLEEPING.invoker()).onStopSleeping(this, var2);
      }
   }

   public static Vec3 resetForwardDirectionOfRelativePortalPosition(Vec3 var0) {
      return new Vec3(var0.x, var0.y, 0.0);
   }

   void handler$zfg000$fabric_entity_events_v1$injectElytraTick/* $VF was: handler$zfg000$fabric-entity-events-v1$injectElytraTick */(CallbackInfo var1) {
      LivingEntity var2 = this;
      if (!((Allow)EntityElytraEvents.ALLOW.invoker()).allowElytraFlight(var2)) {
         if (!this.level().isClientSide()) {
            this.setSharedFlag(7, false);
         }

         var1.cancel();
      }

      if (((Custom)EntityElytraEvents.CUSTOM.invoker()).useCustomElytra(var2, true)) {
         var1.cancel();
      }
   }

   private void handler$zff000$fabric_entity_events_v1$afterAddEffect/* $VF was: handler$zff000$fabric-entity-events-v1$afterAddEffect */(
      MobEffectInstance var1, Entity var2, CallbackInfo var3
   ) {
      if (!this.isClient()) {
         ((AfterAdd)ServerMobEffectEvents.AFTER_ADD.invoker()).afterAdd(var1, this.self(), MobEffectUtil.getCommandContext());
      }
   }

   private void handler$zff000$fabric_entity_events_v1$beforeAddEffect/* $VF was: handler$zff000$fabric-entity-events-v1$beforeAddEffect */(
      MobEffectInstance var1, Entity var2, CallbackInfoReturnable var3
   ) {
      if (!this.isClient()) {
         ((BeforeAdd)ServerMobEffectEvents.BEFORE_ADD.invoker()).beforeAdd(var1, this.self(), MobEffectUtil.getCommandContext());
      }
   }

   private void handler$zeo000$fabric_entity_events_v1$onIsSleepingInBed/* $VF was: handler$zeo000$fabric-entity-events-v1$onIsSleepingInBed */(
      BlockPos var1, CallbackInfoReturnable var2
   ) {
      BlockState var3 = this.level().getBlockState(var1);
      EventResult var4 = ((AllowBed)EntitySleepEvents.ALLOW_BED.invoker()).allowBed(this, var1, var3, var2.getReturnValueZ());
      if (var4 != EventResult.PASS) {
         var2.setReturnValue(var4.allowAction());
      }
   }

   private void handler$zeo000$fabric_entity_events_v1$onSleep/* $VF was: handler$zeo000$fabric-entity-events-v1$onSleep */(BlockPos var1, CallbackInfo var2) {
      ((StartSleeping)EntitySleepEvents.START_SLEEPING.invoker()).onStartSleeping(this, var1);
   }

   private void handler$zeo000$fabric_entity_events_v1$beforeDamage/* $VF was: handler$zeo000$fabric-entity-events-v1$beforeDamage */(
      ServerLevel var1, DamageSource var2, float var3, CallbackInfoReturnable var4
   ) {
      if (!((AllowDamage)ServerLivingEntityEvents.ALLOW_DAMAGE.invoker()).allowDamage(this, var2, var3)) {
         var4.setReturnValue(false);
      }
   }

   boolean redirect$zeo000$fabric_entity_events_v1$beforeEntityKilled/* $VF was: redirect$zeo000$fabric-entity-events-v1$beforeEntityKilled */(
      LivingEntity var1, ServerLevel var2, DamageSource var3, float var4
   ) {
      return this.isDeadOrDying() && ((AllowDeath)ServerLivingEntityEvents.ALLOW_DEATH.invoker()).allowDeath(var1, var3, var4);
   }

   private void handler$zeo000$fabric_entity_events_v1$afterDamage/* $VF was: handler$zeo000$fabric-entity-events-v1$afterDamage */(
      ServerLevel var1, DamageSource var2, float var3, CallbackInfoReturnable var4, float var5, boolean var6
   ) {
      if (!this.isDeadOrDying()) {
         ((AfterDamage)ServerLivingEntityEvents.AFTER_DAMAGE.invoker()).afterDamage(this, var2, var5, var3, var6);
      }
   }

   private void handler$zff000$fabric_entity_events_v1$afterRemoveEffect/* $VF was: handler$zff000$fabric-entity-events-v1$afterRemoveEffect */(
      Collection var1, CallbackInfo var2
   ) {
      if (!this.isClient()) {
         for (MobEffectInstance var4 : var1) {
            ((AfterRemove)ServerMobEffectEvents.AFTER_REMOVE.invoker()).afterRemove(var4, this.self(), MobEffectUtil.getCommandContext());
         }
      }
   }

   private void handler$zff000$fabric_entity_events_v1$beforeRemoveEffect/* $VF was: handler$zff000$fabric-entity-events-v1$beforeRemoveEffect */(
      Holder var1, CallbackInfoReturnable var2
   ) {
      if (!this.isClient()) {
         MobEffectInstance var3 = this.self().getEffect(var1);
         if (var3 != null) {
            ((BeforeRemove)ServerMobEffectEvents.BEFORE_REMOVE.invoker()).beforeRemove(var3, this, MobEffectUtil.getCommandContext());
         }
      }
   }

   public void callJumpOutOfFluid(double var1) {
      this.jumpOutOfFluid(var1);
   }

   public float callGetWaterSlowDown() {
      return this.getWaterSlowDown();
   }

   @Override
   protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder var1) {
      var1.define(DATA_LIVING_ENTITY_FLAGS, (byte)0);
      var1.define(DATA_EFFECT_PARTICLES, List.of());
      var1.define(DATA_EFFECT_AMBIENCE_ID, false);
      var1.define(DATA_ARROW_COUNT_ID, 0);
      var1.define(DATA_STINGER_COUNT_ID, 0);
      var1.define(DATA_HEALTH_ID, 1.0F);
      var1.define(SLEEPING_POS_ID, Optional.empty());
   }

   @Override
   public void updateDataBeforeSync() {
      super.updateDataBeforeSync();
      this.updateDirtyEffects();
   }

   @Override
   protected void onBelowWorld() {
      this.hurt(this.damageSources().fellOutOfWorld(), 4.0F);
   }

   @Override
   public void igniteForTicks(int var1) {
      super.igniteForTicks(Mth.ceil(var1 * this.getAttributeValue(Attributes.BURNING_TIME)));
   }

   @Override
   protected void checkFallDamage(double var1, boolean var3, BlockState var4, BlockPos var5) {
      if (!this.modifyExpressionValue$zcc000$fabric_content_registries_v0$fixDoubleUpdateForCustomFluids/* $VF was: modifyExpressionValue$zcc000$fabric-content-registries-v0$fixDoubleUpdateForCustomFluids */(
         this.isInWater()
      )) {
         this.updateFluidInteraction();
      }

      if (this.level() instanceof ServerLevel var6 && var3 && this.fallDistance > 0.0) {
         this.onChangedBlock(var6, var5);
         double var22 = Math.max(0, Mth.floor(this.calculateFallPower(this.fallDistance)));
         if (var22 > 0.0 && !var4.isAir()) {
            double var9 = this.getX();
            double var11 = this.getY();
            double var13 = this.getZ();
            BlockPos var15 = this.blockPosition();
            if (var5.getX() != var15.getX() || var5.getZ() != var15.getZ()) {
               double var16 = var9 - var5.getX() - 0.5;
               double var18 = var13 - var5.getZ() - 0.5;
               double var20 = Math.max(Math.abs(var16), Math.abs(var18));
               var9 = var5.getX() + 0.5 + var16 / var20 * 0.5;
               var13 = var5.getZ() + 0.5 + var18 / var20 * 0.5;
            }

            double var23 = Math.min(0.2F + var22 / 15.0, 2.5);
            int var24 = (int)(150.0 * var23);
            var6.sendParticles(
               this.modifyExpressionValue$zlo000$fabric_particles_v1$modifyBlockStateParticleOption/* $VF was: modifyExpressionValue$zlo000$fabric-particles-v1$modifyBlockStateParticleOption */(
                  new BlockParticleOption(ParticleTypes.BLOCK, var4), var1, var3, var4, var5
               ),
               var9,
               var11,
               var13,
               var24,
               0.0,
               0.0,
               0.0,
               0.15F
            );
         }
      }

      super.checkFallDamage(var1, var3, var4, var5);
      if (var3) {
         this.lastClimbablePos = Optional.empty();
      }
   }

   @Override
   protected float getBlockSpeedFactor() {
      return Mth.lerp((float)this.getAttributeValue(Attributes.MOVEMENT_EFFICIENCY), super.getBlockSpeedFactor(), 1.0F);
   }

   @Override
   protected double getEffectiveGravity() {
      boolean var1 = this.getDeltaMovement().y <= 0.0;
      return var1 && this.hasEffect(MobEffects.SLOW_FALLING) ? Math.min(this.getGravity(), 0.01) : this.getGravity();
   }

   @Override
   protected double getEntityBounciness() {
      return this.getAttributeValue(Attributes.BOUNCINESS);
   }

   @Override
   protected double getDefaultGravity() {
      return this.getAttributeValue(Attributes.GRAVITY);
   }

   @Override
   protected void addAdditionalSaveData(ValueOutput var1) {
      var1.putFloat("Health", this.getHealth());
      var1.putShort("HurtTime", (short)this.hurtTime);
      var1.putShort("DeathTime", (short)this.deathTime);
      var1.putFloat("AbsorptionAmount", this.getAbsorptionAmount());
      var1.putInt("current_impulse_context_reset_grace_time", this.currentImpulseContextResetGraceTime);
      var1.storeNullable("current_explosion_impact_pos", Vec3.CODEC, this.currentImpulseImpactPos);
      var1.store("attributes", net.minecraft.world.entity.ai.attributes.AttributeInstance.Packed.LIST_CODEC, this.getAttributes().pack());
      if (!this.activeEffects.isEmpty()) {
         var1.store("active_effects", MobEffectInstance.CODEC.listOf(), List.copyOf(this.activeEffects.values()));
      }

      var1.putBoolean("FallFlying", this.isFallFlying());
      this.getSleepingPos().ifPresent(var1x -> var1.store("sleeping_pos", BlockPos.CODEC, var1x));
      var1.store("Brain", Packed.CODEC, this.brain.pack());
      if (this.lastHurtByPlayer != null) {
         this.lastHurtByPlayer.store(var1, "last_hurt_by_player");
         var1.putInt("last_hurt_by_player_memory_time", this.lastHurtByPlayerMemoryTime);
      }

      if (this.lastHurtByMob != null) {
         this.lastHurtByMob.store(var1, "last_hurt_by_mob");
         var1.putInt("ticks_since_last_hurt_by_mob", this.tickCount - this.lastHurtByMobTimestamp);
      }

      if (!this.equipment.isEmpty()) {
         var1.store("equipment", EntityEquipment.CODEC, this.equipment);
      }

      if (this.locatorBarIcon.hasData()) {
         var1.store("locator_bar_icon", Icon.CODEC, this.locatorBarIcon);
      }
   }

   @Override
   public void setYBodyRot(float var1) {
      this.yBodyRot = var1;
   }

   @Override
   public void setYHeadRot(float var1) {
      this.yHeadRot = var1;
   }

   public boolean hasInfiniteMaterials() {
      return false;
   }

   @Override
   public Vec3 getPassengerRidingPosition(Entity var1) {
      return this.position().add(this.getPassengerAttachmentPoint(var1, this.getDimensions(this.getPose()), this.getScale() * this.getAgeScale()));
   }

   @Override
   protected void readAdditionalSaveData(ValueInput var1) {
      this.internalSetAbsorptionAmount(var1.getFloatOr("AbsorptionAmount", 0.0F));
      if (this.level() != null && !this.level().isClientSide()) {
         var1.read("attributes", net.minecraft.world.entity.ai.attributes.AttributeInstance.Packed.LIST_CODEC).ifPresent(this.getAttributes()::apply);
      }

      List var2 = var1.read("active_effects", MobEffectInstance.CODEC.listOf()).orElse(List.of());
      this.activeEffects.clear();

      for (MobEffectInstance var4 : var2) {
         this.activeEffects.put(var4.getEffect(), var4);
         this.effectsDirty = true;
      }

      this.setHealth(var1.getFloatOr("Health", this.getMaxHealth()));
      this.hurtTime = var1.getShortOr("HurtTime", (short)0);
      this.deathTime = var1.getShortOr("DeathTime", (short)0);
      var1.getString("Team").ifPresent(var1x -> {
         Scoreboard var2x = this.level().getScoreboard();
         PlayerTeam var3 = var2x.getPlayerTeam(var1x);
         boolean var4x = var3 != null && var2x.addPlayerToTeam(this.getStringUUID(), var3);
         if (!var4x) {
            LOGGER.warn("Unable to add mob to team \"{}\" (that team probably doesn't exist)", var1x);
         }
      });
      this.setSharedFlag(7, var1.getBooleanOr("FallFlying", false));
      var1.read("sleeping_pos", BlockPos.CODEC).ifPresentOrElse(var1x -> {
         this.setSleepingPos(var1x);
         this.entityData.set(DATA_POSE, Pose.SLEEPING);
         if (!this.firstTick) {
            this.setPosToBed(var1x);
         }
      }, this::clearSleepingPos);
      var1.read("Brain", Packed.CODEC).ifPresent(var1x -> this.brain = this.makeBrain(var1x));
      this.lastHurtByPlayer = EntityReference.read(var1, "last_hurt_by_player");
      this.lastHurtByPlayerMemoryTime = var1.getIntOr("last_hurt_by_player_memory_time", 0);
      this.lastHurtByMob = EntityReference.read(var1, "last_hurt_by_mob");
      this.lastHurtByMobTimestamp = this.tickCount - var1.getIntOr("ticks_since_last_hurt_by_mob", 0);
      this.equipment.setAll((EntityEquipment)var1.read("equipment", EntityEquipment.CODEC).orElseGet(EntityEquipment::new));
      this.locatorBarIcon = (Icon)var1.read("locator_bar_icon", Icon.CODEC).orElseGet(Icon::new);
      this.currentImpulseContextResetGraceTime = var1.getIntOr("current_impulse_context_reset_grace_time", 0);
      this.currentImpulseImpactPos = (Vec3)var1.read("current_explosion_impact_pos", Vec3.CODEC).orElse(null);
   }

   @Override
   public void handleDamageEvent(DamageSource var1) {
      this.walkAnimation.setSpeed(1.5F);
      this.invulnerableTime = 20;
      this.hurtDuration = 10;
      this.hurtTime = this.hurtDuration;
      SoundEvent var2 = this.getHurtSound(var1);
      if (var2 != null) {
         this.playSound(var2, this.getSoundVolume(), (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
      }

      this.lastDamageSource = var1;
      this.lastDamageStamp = this.level().getGameTime();
   }

   @Override
   public void handleEntityEvent(byte var1) {
      switch (var1) {
         case 2:
            this.onKineticHit();
            break;
         case 3:
            SoundEvent var15 = this.getDeathSound();
            if (var15 != null) {
               this.playSound(var15, this.getSoundVolume(), (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
            }

            if (!(this instanceof Player)) {
               this.setHealth(0.0F);
               this.die(this.damageSources().generic());
            }
            break;
         case 46:
            short var2 = 128;

            for (int var3 = 0; var3 < 128; var3++) {
               double var4 = var3 / 127.0;
               float var6 = (this.random.nextFloat() - 0.5F) * 0.2F;
               float var7 = (this.random.nextFloat() - 0.5F) * 0.2F;
               float var8 = (this.random.nextFloat() - 0.5F) * 0.2F;
               double var9 = Mth.lerp(var4, this.xo, this.getX()) + (this.random.nextDouble() - 0.5) * this.getBbWidth() * 2.0;
               double var11 = Mth.lerp(var4, this.yo, this.getY()) + this.random.nextDouble() * this.getBbHeight();
               double var13 = Mth.lerp(var4, this.zo, this.getZ()) + (this.random.nextDouble() - 0.5) * this.getBbWidth() * 2.0;
               this.level().addParticle(ParticleTypes.PORTAL, var9, var11, var13, var6, var7, var8);
            }
            break;
         case 47:
            this.breakItem(this.getItemBySlot(EquipmentSlot.MAINHAND));
            break;
         case 48:
            this.breakItem(this.getItemBySlot(EquipmentSlot.OFFHAND));
            break;
         case 49:
            this.breakItem(this.getItemBySlot(EquipmentSlot.HEAD));
            break;
         case 50:
            this.breakItem(this.getItemBySlot(EquipmentSlot.CHEST));
            break;
         case 51:
            this.breakItem(this.getItemBySlot(EquipmentSlot.LEGS));
            break;
         case 52:
            this.breakItem(this.getItemBySlot(EquipmentSlot.FEET));
            break;
         case 54:
            HoneyBlock.showJumpParticles(this);
            break;
         case 55:
            this.swapHandItems();
            break;
         case 60:
            this.makePoofParticles();
            break;
         case 65:
            this.breakItem(this.getItemBySlot(EquipmentSlot.BODY));
            break;
         case 67:
            this.makeDrownParticles();
            break;
         case 68:
            this.breakItem(this.getItemBySlot(EquipmentSlot.SADDLE));
            break;
         default:
            super.handleEntityEvent(var1);
      }
   }

   @Override
   public void animateHurt(float var1) {
      this.hurtDuration = 10;
      this.hurtTime = this.hurtDuration;
   }

   @Override
   public boolean isVisuallySwimming() {
      return super.isVisuallySwimming() || !this.isFallFlying() && this.hasPose(Pose.FALL_FLYING);
   }

   public ItemStack getOffhandItem() {
      return this.getItemBySlot(EquipmentSlot.OFFHAND);
   }

   public ItemStack getMainHandItem() {
      return this.getItemBySlot(EquipmentSlot.MAINHAND);
   }

   @Override
   public float getYHeadRot() {
      return this.yHeadRot;
   }

   @Override
   public boolean isCurrentlyGlowing() {
      return !this.level().isClientSide() && this.hasEffect(MobEffects.GLOWING) || super.isCurrentlyGlowing();
   }

   @Override
   public void setSprinting(boolean var1) {
      super.setSprinting(var1);
      AttributeInstance var2 = this.getAttribute(Attributes.MOVEMENT_SPEED);
      var2.removeModifier(SPEED_MODIFIER_SPRINTING.id());
      if (var1) {
         var2.addTransientModifier(SPEED_MODIFIER_SPRINTING);
      }
   }

   @Override
   public boolean canUsePortal(boolean var1) {
      return super.canUsePortal(var1) && !this.isSleeping();
   }

   @Override
   public InterpolationHandler getInterpolation() {
      return this.interpolation;
   }

   @Override
   public Vec3 getRelativePortalPosition(Axis var1, FoundRectangle var2) {
      return resetForwardDirectionOfRelativePortalPosition(super.getRelativePortalPosition(var1, var2));
   }

   @Override
   public int getMaxFallDistance() {
      return this.getComfortableFallDistance(0.0F);
   }

   @Override
   public boolean shouldShowName() {
      return this.isCustomNameVisible();
   }

   @Override
   public void onSyncedDataUpdated(EntityDataAccessor<?> var1) {
      super.onSyncedDataUpdated(var1);
      if (SLEEPING_POS_ID.equals(var1)) {
         if (this.level().isClientSide()) {
            this.getSleepingPos().ifPresent(this::setPosToBed);
         }
      } else if (DATA_LIVING_ENTITY_FLAGS.equals(var1) && this.level().isClientSide()) {
         if (this.isUsingItem() && this.useItem.isEmpty()) {
            this.useItem = this.getItemInHand(this.getUsedItemHand());
            if (!this.useItem.isEmpty()) {
               this.useItemRemaining = this.useItem.getUseDuration(this);
            }
         } else if (!this.isUsingItem() && !this.useItem.isEmpty()) {
            this.useItem = ItemStack.EMPTY;
            this.useItemRemaining = 0;
         }
      }
   }

   @Override
   public float getPreciseBodyRotation(float var1) {
      return Mth.lerp(var1, this.yBodyRotO, this.yBodyRot);
   }

   @Override
   public ItemStack getWeaponItem() {
      return this.getMainHandItem();
   }

   @Override
   public void recreateFromPacket(ClientboundAddEntityPacket var1) {
      double var2 = var1.getX();
      double var4 = var1.getY();
      double var6 = var1.getZ();
      float var8 = var1.getYRot();
      float var9 = var1.getXRot();
      this.syncPacketPositionCodec(var2, var4, var6);
      this.yBodyRot = var1.getYHeadRot();
      this.yHeadRot = var1.getYHeadRot();
      this.yBodyRotO = this.yBodyRot;
      this.yHeadRotO = this.yHeadRot;
      this.setId(var1.getId());
      this.setUUID(var1.getUUID());
      this.absSnapTo(var2, var4, var6, var8, var9);
      this.setDeltaMovement(var1.getMovement());
   }

   public boolean isTransmittingWaypoint() {
      return this.getAttributeValue(Attributes.WAYPOINT_TRANSMIT_RANGE) > 0.0;
   }

   public LivingEntity asLivingEntity() {
      return this;
   }

   public Direction getBedOrientation() {
      BlockPos var1 = this.getSleepingPos().orElse(null);
      Direction var4;
      if (var1 != null) {
         Level var10000 = this.level();
         BlockPos var3 = var1;
         Level var2 = var10000;
         var4 = this.wrapOperation$zeo000$fabric_entity_events_v1$onGetSleepingDirection/* $VF was: wrapOperation$zeo000$fabric-entity-events-v1$onGetSleepingDirection */(
            var2, var3, var0 -> {
               WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.world.level.BlockGetter, net.minecraft.core.BlockPos]");
               return BedBlock.getBedOrientation((BlockGetter)var0[0], (BlockPos)var0[1]);
            }
         );
      } else {
         var4 = null;
      }

      return var4;
   }

   public void stopSleeping() {
      this.handler$zeo000$fabric_entity_events_v1$onWakeUp/* $VF was: handler$zeo000$fabric-entity-events-v1$onWakeUp */(null);
      this.getSleepingPos()
         .filter(this.level()::hasChunkAt)
         .ifPresent(
            var1x -> {
               BlockState var2 = this.level().getBlockState(var1x);
               var2 = this.localvar$zeo000$fabric_entity_events_v1$modifyBedForOccupiedState/* $VF was: localvar$zeo000$fabric-entity-events-v1$modifyBedForOccupiedState */(
                  var2, var1x
               );
               if (var2.getBlock() instanceof BedBlock) {
                  Direction var3 = (Direction)var2.getValue(BedBlock.FACING);
                  Level var10000 = this.level();
                  BlockState var10002 = (BlockState)var2.setValue(BedBlock.OCCUPIED, false);
                  byte var10 = 3;
                  BlockState var9 = var10002;
                  BlockPos var8 = var1x;
                  Level var7 = var10000;
                  this.redirect$zeo000$fabric_entity_events_v1$setOccupiedState/* $VF was: redirect$zeo000$fabric-entity-events-v1$setOccupiedState */(
                     var7, var8, var9, var10
                  );
                  EntityType var18 = this.getType();
                  Level var10001 = this.level();
                  float var12 = this.getYRot();
                  Direction var17 = var3;
                  BlockPos var16 = var1x;
                  Level var15 = var10001;
                  EntityType var14 = var18;
                  Vec3 var4 = this.redirect$zeo000$fabric_entity_events_v1$modifyWakeUpPosition/* $VF was: redirect$zeo000$fabric-entity-events-v1$modifyWakeUpPosition */(
                        var14, var15, var16, var17, var12
                     )
                     .orElseGet(() -> {
                        BlockPos var1xx = var1x.above();
                        return new Vec3(var1xx.getX() + 0.5, var1xx.getY() + 0.1, var1xx.getZ() + 0.5);
                     });
                  Vec3 var5 = Vec3.atBottomCenterOf(var1x).subtract(var4).normalize();
                  float var6 = (float)Mth.wrapDegrees(Mth.atan2(var5.z, var5.x) * 180.0F / (float)Math.PI - 90.0);
                  this.setPos(var4.x, var4.y, var4.z);
                  this.setYRot(var6);
                  this.setXRot(0.0F);
               }
            }
         );
      Vec3 var1 = this.position();
      this.setPose(Pose.STANDING);
      this.setPos(var1.x, var1.y, var1.z);
      this.clearSleepingPos();
   }

   public boolean canStandOnFluid(FluidState var1) {
      return false;
   }

   public VoxelShape getLiquidCollisionShape() {
      return Shapes.empty();
   }

   public void setHealth(float var1) {
      this.entityData.set(DATA_HEALTH_ID, Mth.clamp(var1, 0.0F, this.getMaxHealth()));
   }

   public ItemStack getUseItem() {
      return this.useItem;
   }

   public void hurtHelmet(DamageSource var1, float var2) {
   }

   public void hurtArmor(DamageSource var1, float var2) {
   }

   public Brain<? extends LivingEntity> getBrain() {
      return (Brain<? extends LivingEntity>)this.brain;
   }

   protected void tickDeath() {
      this.deathTime++;
      if (this.deathTime >= 20 && !this.level().isClientSide() && !this.isRemoved()) {
         this.level().broadcastEntityEvent(this, (byte)60);
         this.remove(RemovalReason.KILLED);
      }
   }

   public float getLuck() {
      return 0.0F;
   }

   public boolean canAttack(LivingEntity var1) {
      return var1 instanceof Player && this.level().getDifficulty() == Difficulty.PEACEFUL ? false : var1.canBeSeenAsEnemy();
   }

   public void swing(InteractionHand var1, boolean var2) {
      if (!this.swinging || this.swingTime >= this.getCurrentSwingDuration() / 2 || this.swingTime < 0) {
         this.swingTime = -1;
         this.swinging = true;
         this.swingingArm = var1;
         if (this.level() instanceof ServerLevel) {
            ClientboundAnimatePacket var3 = new ClientboundAnimatePacket(this, var1 == InteractionHand.MAIN_HAND ? 0 : 3);
            ServerChunkCache var4 = ((ServerLevel)this.level()).getChunkSource();
            if (var2) {
               var4.sendToTrackingPlayersAndSelf(this, var3);
            } else {
               var4.sendToTrackingPlayers(this, var3);
            }
         }
      }
   }

   public void swing(InteractionHand var1) {
      this.swing(var1, false);
   }

   protected AABB getHitbox() {
      AABB var1 = this.getBoundingBox();
      Entity var2 = this.getVehicle();
      if (var2 != null) {
         Vec3 var3 = var2.getPassengerRidingPosition(this);
         return var1.setMinY(Math.max(var3.y, var1.minY));
      } else {
         return var1;
      }
   }

   public float getHurtDir() {
      return 0.0F;
   }

   protected Brain<? extends LivingEntity> makeBrain(Packed var1) {
      return new Brain();
   }

   public void makeSound(SoundEvent var1) {
      if (var1 != null) {
         this.playSound(var1, this.getSoundVolume(), this.getVoicePitch());
      }
   }

   public void die(DamageSource var1) {
      if (!this.isRemoved() && !this.dead) {
         Entity var2 = var1.getEntity();
         LivingEntity var3 = this.getKillCredit();
         if (var3 != null) {
            var3.awardKillScore(this, var1);
         }

         if (this.isSleeping()) {
            this.stopSleeping();
         }

         this.stopUsingItem();
         if (!this.level().isClientSide() && this.hasCustomName()) {
            LOGGER.info("Named entity {} died: {}", this, this.getCombatTracker().getDeathMessage().getString());
         }

         this.handleKillingBlow();
         this.getCombatTracker().recheckStatus();
         if (this.level() instanceof ServerLevel var4) {
            label30: {
               if (var2 != null) {
                  DamageSource var9 = var1;
                  LivingEntity var8 = this;
                  ServerLevel var7 = var4;
                  Entity var6 = var2;
                  if (!this.wrapOperation$zeo000$fabric_entity_events_v1$onEntityKilledOther/* $VF was: wrapOperation$zeo000$fabric-entity-events-v1$onEntityKilledOther */(
                     var6,
                     var7,
                     var8,
                     var9,
                     var0 -> {
                        WrapOperationRuntime.checkArgumentCount(
                           var0,
                           4,
                           "[net.minecraft.world.entity.Entity, net.minecraft.server.level.ServerLevel, net.minecraft.world.entity.LivingEntity, net.minecraft.world.damagesource.DamageSource]"
                        );
                        return ((Entity)var0[0]).killedEntity((ServerLevel)var0[1], (LivingEntity)var0[2], (DamageSource)var0[3]);
                     }
                  )) {
                     break label30;
                  }
               }

               this.gameEvent(GameEvent.ENTITY_DIE);
               this.dropAllDeathLoot(var4, var1);
               this.createWitherRose(var3);
            }

            Level var10000 = this.level();
            this.handler$zeo000$fabric_entity_events_v1$notifyDeath/* $VF was: handler$zeo000$fabric-entity-events-v1$notifyDeath */(var1, null);
            var10000.broadcastEntityEvent(this, (byte)3);
         }

         this.setPose(Pose.DYING);
         b var10 = new b(false);
         var1 = var1;
         JV var11 = new JV(su.P(this), Av.n(var1));
         var11.R();
         if (!var10.a()) {
            ;
         }
      }
   }

   private void breakItem(ItemStack var1) {
      if (!var1.isEmpty()) {
         Holder var2 = (Holder)var1.get(DataComponents.BREAK_SOUND);
         if (var2 != null && !this.isSilent()) {
            this.level()
               .playLocalSound(
                  this.getX(), this.getY(), this.getZ(), (SoundEvent)var2.value(), this.getSoundSource(), 0.8F, 0.8F + this.random.nextFloat() * 0.4F, false
               );
         }

         this.spawnItemParticles(var1, 5);
      }
   }

   public void setSpeed(float var1) {
      this.speed = var1;
   }

   public boolean attackable() {
      return true;
   }

   protected boolean isImmobile() {
      return this.isDeadOrDying();
   }

   protected void applyInput() {
      this.xxa *= 0.98F;
      this.zza *= 0.98F;
   }

   public void setJumping(boolean var1) {
      this.jumping = var1;
   }

   public boolean isHolding(Item var1) {
      return this.isHolding(var1x -> var1x.is(var1));
   }

   public boolean isHolding(Predicate<ItemStack> var1) {
      return var1.test(this.getMainHandItem()) || var1.test(this.getOffhandItem());
   }

   public boolean isJumping() {
      return this.jumping;
   }

   public float getSpeed() {
      return this.speed;
   }

   public void onAttack() {
   }

   public boolean canUseSlot(EquipmentSlot var1) {
      return true;
   }

   protected void tickRidden(Player var1, Vec3 var2) {
   }

   public boolean stabAttack(EquipmentSlot var1, Entity var2, float var3, boolean var4, boolean var5, boolean var6) {
      if (!(this.level() instanceof ServerLevel var7)) {
         return false;
      } else {
         ItemStack var15 = this.getItemBySlot(var1);
         DamageSource var9 = var15.getDamageSource(this);
         float var10 = EnchantmentHelper.modifyDamage(var7, var15, var2, var9, var3);
         Vec3 var11 = var2.getDeltaMovement();
         boolean var12 = var5;
         boolean var13 = var4 && var2.hurtServer(var7, var9, var10);
         var12 |= var13;
         if (var5) {
            this.causeExtraKnockback(var2, 0.4F, var11, var9, var10, false);
            this.causeExtraKnockback(var2, this.getKnockback(var2, var9), var11, var9, var10, true);
         }

         if (var6 && var2.isPassenger()) {
            var12 = true;
            var2.stopRiding();
         }

         if (var2 instanceof LivingEntity var14) {
            var15.hurtEnemy(var14, this);
         }

         if (var13) {
            EnchantmentHelper.doPostAttackEffects(var7, var2, var9);
         }

         if (!var12) {
            return false;
         }

         this.setLastHurtMob(var2);
         this.playAttackSound();
         return true;
      }
   }

   public void aiStep() {
      LocalRefImpl var15 = new LocalRefImpl();
      var15.init(null);
      if (this.noJumpDelay > 0) {
         this.noJumpDelay--;
      }

      if (this.isInterpolating()) {
         this.getInterpolation().interpolate();
      } else if (!this.canSimulateMovement()) {
         this.setDeltaMovement(this.getDeltaMovement().scale(0.98));
      }

      if (this.lerpHeadSteps > 0) {
         this.lerpHeadRotationStep(this.lerpHeadSteps, this.lerpYHeadRot);
         this.lerpHeadSteps--;
      }

      this.equipment.tick(this);
      Vec3 var1 = this.getDeltaMovement();
      double var2 = var1.x;
      double var4 = var1.y;
      double var6 = var1.z;
      if (this.is(EntityTypes.PLAYER)) {
         if (var1.horizontalDistanceSqr() < 9.0E-6) {
            var2 = 0.0;
            var6 = 0.0;
         }
      } else {
         if (Math.abs(var1.x) < 0.003) {
            var2 = 0.0;
         }

         if (Math.abs(var1.z) < 0.003) {
            var6 = 0.0;
         }
      }

      if (Math.abs(var1.y) < 0.003) {
         var4 = 0.0;
      }

      this.setDeltaMovement(var2, var4, var6);
      ProfilerFiller var8 = Profiler.get();
      var8.push("ai");
      this.applyInput();
      if (this.isImmobile()) {
         this.jumping = false;
         this.xxa = 0.0F;
         this.zza = 0.0F;
      } else if (this.isEffectiveAi() && !this.level().isClientSide()) {
         var8.push("newAi");
         this.serverAiStep();
         var8.pop();
      }

      var8.pop();
      var8.push("jump");
      if (this.jumping && this.isAffectedByFluids()) {
         double var9;
         if (this.isInLava()) {
            var9 = this.getFluidHeight(FluidTags.LAVA);
         } else {
            var9 = this.modifyExpressionValue$zcc000$fabric_content_registries_v0$tryOtherFluidsForFluidJumping/* $VF was: modifyExpressionValue$zcc000$fabric-content-registries-v0$tryOtherFluidsForFluidJumping */(
               this.getFluidHeight(FluidTags.WATER), var15
            );
         }

         boolean var11 = this.isInWater() && var9 > 0.0;
         double var12 = this.getFluidJumpThreshold();
         label151:
         if (!var11 || this.onGround() && !(var9 > var12)) {
            label177: {
               if (this.modifyExpressionValue$zcc000$fabric_content_registries_v0$jumpInCustomFluid/* $VF was: modifyExpressionValue$zcc000$fabric-content-registries-v0$jumpInCustomFluid */(
                  this.isInLava(), var15
               )) {
                  if (!this.onGround()) {
                     break label177;
                  }

                  TagKey var14 = FluidTags.LAVA;
                  if (!this.isInShallowFluid(
                     this.modify$zcc000$fabric_content_registries_v0$swapFluidForShallowCheck/* $VF was: modify$zcc000$fabric-content-registries-v0$swapFluidForShallowCheck */(
                        var14, var15
                     )
                  )) {
                     break label177;
                  }
               }

               if ((this.onGround() || var11 && var9 <= var12) && this.noJumpDelay == 0) {
                  this.jumpFromGround();
                  this.noJumpDelay = 10;
               }
               break label151;
            }

            TagKey var23 = FluidTags.LAVA;
            this.jumpInLiquid(
               this.modify$zcc000$fabric_content_registries_v0$swapFluidTag/* $VF was: modify$zcc000$fabric-content-registries-v0$swapFluidTag */(var23, var15)
            );
         } else {
            this.jumpInLiquid(FluidTags.WATER);
         }
      } else {
         this.noJumpDelay = 0;
      }

      var8.pop();
      var8.push("travel");
      if (this.isFallFlying()) {
         this.updateFallFlying();
      }

      AABB var16 = this.getBoundingBox();
      Vec3 var10 = new Vec3(this.xxa, this.yya, this.zza);
      if (this.hasEffect(MobEffects.SLOW_FALLING) || this.hasEffect(MobEffects.LEVITATION)) {
         this.resetFallDistance();
      }

      if (this.getControllingPassenger() instanceof Player var17 && this.isAlive()) {
         this.travelRidden(var17, var10);
      } else if (this.canSimulateMovement() && this.isEffectiveAi()) {
         this.travel(var10);
      }

      if (!this.level().isClientSide() || this.isLocalInstanceAuthoritative()) {
         this.applyEffectsFromBlocks();
      }

      if (this.level().isClientSide()) {
         this.calculateEntityAnimation(this.omnidirectionalAirMover());
      }

      var8.pop();
      if (this.level() instanceof ServerLevel var18) {
         var8.push("freezing");
         if (!this.isInPowderSnow || !this.canFreeze()) {
            this.setTicksFrozen(Math.max(0, this.getTicksFrozen() - 2));
         }

         this.removeFrost();
         this.tryAddFrost();
         if (this.tickCount % 40 == 0 && this.isFullyFrozen() && this.canFreeze()) {
            this.hurtServer(var18, this.damageSources().freeze(), 1.0F);
         }

         var8.pop();
      }

      var8.push("push");
      if (this.autoSpinAttackTicks > 0) {
         this.autoSpinAttackTicks--;
         this.checkAutoSpinAttack(var16, this.getBoundingBox());
      }

      this.pushEntities();
      var8.pop();
      if (this.level() instanceof ServerLevel var19 && this.isSensitiveToWater() && this.isInWaterOrRain()) {
         this.hurtServer(var19, this.damageSources().drown(), 1.0F);
      }
   }

   protected boolean canGlide() {
      if (!this.onGround() && !this.isPassenger() && !this.hasEffect(MobEffects.LEVITATION)) {
         CallbackInfoReturnable var3 = new CallbackInfoReturnable("canGlide", true);
         this.handler$zfg000$fabric_entity_events_v1$injectElytraCheck/* $VF was: handler$zfg000$fabric-entity-events-v1$injectElytraCheck */(var3);
         if (var3.isCancelled()) {
            return var3.getReturnValueZ();
         }

         for (EquipmentSlot var2 : EquipmentSlot.VALUES) {
            if (canGlideUsing(this.getItemBySlot(var2), var2)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   protected void doPush(Entity var1) {
      var1.push(this);
   }

   private boolean isClient() {
      return this.level().isClientSide();
   }

   private double modifyExpressionValue$zcc000$fabric_content_registries_v0$tryOtherFluidsForFluidJumping/* $VF was: modifyExpressionValue$zcc000$fabric-content-registries-v0$tryOtherFluidsForFluidJumping */(
      double var1, LocalRef var3
   ) {
      if (var1 != 0.0) {
         return var1;
      } else {
         Iterator var4 = this.fabric_api$getTouchedCustomFluids().iterator();
         if (var4.hasNext()) {
            TagKey var5 = (TagKey)var4.next();
            var3.set(var5);
            return this.getFluidHeight(var5);
         } else {
            return 0.0;
         }
      }
   }

   private boolean modifyExpressionValue$zcc000$fabric_content_registries_v0$jumpInCustomFluid/* $VF was: modifyExpressionValue$zcc000$fabric-content-registries-v0$jumpInCustomFluid */(
      boolean var1, LocalRef var2
   ) {
      return var1 || var2.get() != null;
   }

   public boolean isInvertedHealAndHarm() {
      return this.is(EntityTypeTags.INVERTED_HEALING_AND_HARM);
   }

   public final float getMaxHealth() {
      return (float)this.getAttributeValue(Attributes.MAX_HEALTH);
   }

   public float getAbsorptionAmount() {
      return this.absorptionAmount;
   }

   public final void setAbsorptionAmount(float var1) {
      this.internalSetAbsorptionAmount(Mth.clamp(var1, 0.0F, this.getMaxAbsorption()));
   }

   public boolean isInvulnerableTo(ServerLevel var1, DamageSource var2) {
      return this.isInvulnerableToBase(var2) || EnchantmentHelper.isImmuneToDamage(var1, this, var2);
   }

   protected void onEffectAdded(MobEffectInstance var1, Entity var2) {
      if (!this.level().isClientSide()) {
         this.effectsDirty = true;
         ((MobEffect)var1.getEffect().value()).addAttributeModifiers(this.getAttributes(), var1.getAmplifier());
         this.sendEffectToPassengers(var1);
      }

      this.handler$zff000$fabric_entity_events_v1$afterAddEffect/* $VF was: handler$zff000$fabric-entity-events-v1$afterAddEffect */(var1, var2, null);
   }

   private void handler$zff000$fabric_entity_events_v1$beforeForceAddEffect/* $VF was: handler$zff000$fabric-entity-events-v1$beforeForceAddEffect */(
      MobEffectInstance var1, Entity var2, CallbackInfo var3
   ) {
      if (!this.isClient()) {
         ((BeforeAdd)ServerMobEffectEvents.BEFORE_ADD.invoker()).beforeAdd(var1, this.self(), MobEffectUtil.getCommandContext());
      }
   }

   private boolean wrapMethod$zff000$fabric_entity_events_v1$allowRemoveEffect/* $VF was: wrapMethod$zff000$fabric-entity-events-v1$allowRemoveEffect */(
      Holder var1, com.llamalad7.mixinextras.injector.wrapoperation.Operation var2
   ) {
      if (this.isClient()) {
         return (Boolean)var2.call(new Object[]{var1});
      }

      MobEffectInstance var3 = this.self().getEffect(var1);
      if (var3 == null) {
         return (Boolean)var2.call(new Object[]{var1});
      }

      boolean var4 = !((AllowEarlyRemove)ServerMobEffectEvents.ALLOW_EARLY_REMOVE.invoker())
         .allowEarlyRemove(var3, this.self(), MobEffectUtil.getCommandContext());
      return var4 ? false : (Boolean)var2.call(new Object[]{var1});
   }

   private void handler$zff000$fabric_entity_events_v1$beforeExpireRemoveEffect/* $VF was: handler$zff000$fabric-entity-events-v1$beforeExpireRemoveEffect */(
      CallbackInfo var1, MobEffectInstance var2
   ) {
      if (!this.isClient()) {
         ((BeforeRemove)ServerMobEffectEvents.BEFORE_REMOVE.invoker()).beforeRemove(var2, this.self(), MobEffectUtil.getCommandContext());
      }
   }

   private void handler$zff000$fabric_entity_events_v1$beforeRemoveAllEffects/* $VF was: handler$zff000$fabric-entity-events-v1$beforeRemoveAllEffects */(
      CallbackInfoReturnable var1
   ) {
      if (!this.isClient()) {
         for (MobEffectInstance var3 : this.self().getActiveEffects()) {
            ((BeforeRemove)ServerMobEffectEvents.BEFORE_REMOVE.invoker()).beforeRemove(var3, this.self(), MobEffectUtil.getCommandContext());
         }
      }
   }

   private void wrapOperation$zff000$fabric_entity_events_v1$allowRemoveAllEffects/* $VF was: wrapOperation$zff000$fabric-entity-events-v1$allowRemoveAllEffects */(
      Map var1, com.llamalad7.mixinextras.injector.wrapoperation.Operation var2
   ) {
      if (!this.isClient()) {
         Set var3 = Set.copyOf(var1.entrySet());
         var2.call(new Object[]{var1});

         for (Entry var5 : var3) {
            Holder var6 = (Holder)var5.getKey();
            MobEffectInstance var7 = (MobEffectInstance)var5.getValue();
            boolean var8 = !((AllowEarlyRemove)ServerMobEffectEvents.ALLOW_EARLY_REMOVE.invoker())
               .allowEarlyRemove(var7, this.self(), MobEffectUtil.getCommandContext());
            if (var8) {
               var1.put(var6, var7);
            }
         }
      }
   }

   private void handler$zba000$fabric_block_api_v1$allowTaggedBlocksForTrapdoorClimbing/* $VF was: handler$zba000$fabric-block-api-v1$allowTaggedBlocksForTrapdoorClimbing */(
      BlockPos var1, BlockState var2, CallbackInfoReturnable var3, BlockState var4
   ) {
      if (var4.is(BlockFunctionalityTags.CAN_CLIMB_TRAPDOOR_ABOVE)) {
         if (var4.getBlock() instanceof LadderBlock) {
            if (var4.getValue(LadderBlock.FACING) == var2.getValue(TrapDoorBlock.FACING)) {
               var3.setReturnValue(true);
            }
         } else {
            var3.setReturnValue(true);
         }
      }
   }

   private boolean wrapOperation$zeo000$fabric_entity_events_v1$onEntityKilledOther/* $VF was: wrapOperation$zeo000$fabric-entity-events-v1$onEntityKilledOther */(
      Entity var1, ServerLevel var2, LivingEntity var3, DamageSource var4, com.llamalad7.mixinextras.injector.wrapoperation.Operation var5
   ) {
      boolean var6 = (Boolean)var5.call(new Object[]{var1, var2, var3, var4});
      ((AfterKilledOtherEntity)ServerEntityCombatEvents.AFTER_KILLED_OTHER_ENTITY.invoker()).afterKilledOtherEntity(var2, var1, var3, var4);
      return var6;
   }

   private Direction wrapOperation$zeo000$fabric_entity_events_v1$onGetSleepingDirection/* $VF was: wrapOperation$zeo000$fabric-entity-events-v1$onGetSleepingDirection */(
      BlockGetter var1, BlockPos var2, com.llamalad7.mixinextras.injector.wrapoperation.Operation var3
   ) {
      Direction var4 = (Direction)var3.call(new Object[]{var1, var2});
      return ((ModifySleepingDirection)EntitySleepEvents.MODIFY_SLEEPING_DIRECTION.invoker()).modifySleepDirection(this, var2, var4);
   }

   private void handler$zhe000$fabric_item_api_v1$onGetPreferredEquipmentSlot/* $VF was: handler$zhe000$fabric-item-api-v1$onGetPreferredEquipmentSlot */(
      ItemStack var1, CallbackInfoReturnable var2
   ) {
      EquipmentSlotProvider var3 = var1.getItem().fabric_getEquipmentSlotProvider();
      if (var3 != null) {
         var2.setReturnValue(var3.getEquipmentSlotForItem(this, var1));
      }
   }

   private Optional redirect$zeo000$fabric_entity_events_v1$modifyWakeUpPosition/* $VF was: redirect$zeo000$fabric-entity-events-v1$modifyWakeUpPosition */(
      EntityType var1, CollisionGetter var2, BlockPos var3, Direction var4, float var5
   ) {
      Optional var6 = Optional.empty();
      BlockState var7 = var2.getBlockState(var3);
      if (var7.getBlock() instanceof BedBlock) {
         var6 = BedBlock.findStandUpPosition(var1, var2, var3, var4, var5);
      }

      Vec3 var8 = ((ModifyWakeUpPosition)EntitySleepEvents.MODIFY_WAKE_UP_POSITION.invoker()).modifyWakeUpPosition(this, var3, var7, (Vec3)var6.orElse(null));
      return Optional.ofNullable(var8);
   }

   private void handler$zcc000$fabric_content_registries_v0$travelFlyingInCustomFluid/* $VF was: handler$zcc000$fabric-content-registries-v0$travelFlyingInCustomFluid */(
      Vec3 var1, float var2, float var3, float var4, CallbackInfo var5
   ) {
      for (TagKey var7 : this.fabric_api$getTouchedCustomFluids()) {
         EntityFluidInteractionRegistryImpl.getFluidBehavior(var7).travelFlyingInFluid(var7, this, var1, var2, var3, var4);
         var5.cancel();
      }
   }

   private boolean wrapWithCondition$zcc000$fabric_content_registries_v0$travelInCustomFluid/* $VF was: wrapWithCondition$zcc000$fabric-content-registries-v0$travelInCustomFluid */(
      LivingEntity var1, Vec3 var2, double var3, boolean var5, double var6
   ) {
      Iterator var8 = this.fabric_api$getTouchedCustomFluids().iterator();
      if (var8.hasNext()) {
         TagKey var9 = (TagKey)var8.next();
         EntityFluidInteractionRegistryImpl.getFluidBehavior(var9).travelInFluid(var9, this, var2, var3, var5, var6);
         return false;
      } else {
         return true;
      }
   }

   private void handler$zhp000$fabric_lifecycle_events_v1$getEquipmentChanges/* $VF was: handler$zhp000$fabric-lifecycle-events-v1$getEquipmentChanges */(
      CallbackInfoReturnable var1, EquipmentSlot var2, ItemStack var3, ItemStack var4
   ) {
      ((EquipmentChange)ServerEntityEvents.EQUIPMENT_CHANGE.invoker()).onChange(this, var2, var3, var4);
   }

   private BlockState localvar$zeo000$fabric_entity_events_v1$modifyBedForOccupiedState/* $VF was: localvar$zeo000$fabric-entity-events-v1$modifyBedForOccupiedState */(
      BlockState var1, BlockPos var2
   ) {
      EventResult var3 = ((AllowBed)EntitySleepEvents.ALLOW_BED.invoker()).allowBed(this, var2, var1, var1.getBlock() instanceof BedBlock);
      return var3.allowAction(false) ? ((Block)Blocks.BED.red()).defaultBlockState() : var1;
   }

   private boolean modifyExpressionValue$zcc000$fabric_content_registries_v0$isInCustomFluid/* $VF was: modifyExpressionValue$zcc000$fabric-content-registries-v0$isInCustomFluid */(
      boolean var1
   ) {
      return var1 ? true : !this.fabric_api$getTouchedCustomFluids().isEmpty();
   }

   private TagKey modify$zcc000$fabric_content_registries_v0$swapFluidForShallowCheck/* $VF was: modify$zcc000$fabric-content-registries-v0$swapFluidForShallowCheck */(
      TagKey var1, LocalRef var2
   ) {
      TagKey var3 = (TagKey)var2.get();
      return var3 != null ? var3 : var1;
   }

   public Fallsounds getFallSounds() {
      return new Fallsounds(SoundEvents.GENERIC_SMALL_FALL, SoundEvents.GENERIC_BIG_FALL);
   }

   public ItemStack getItemBySlot(EquipmentSlot var1) {
      return this.equipment.get(var1);
   }

   private void handleFallFlyingCollisions(double var1, double var3) {
      if (this.horizontalCollision) {
         double var5 = var1 - var3;
         float var7 = (float)(var5 * 10.0 - 3.0);
         if (var7 > 0.0F) {
            this.playSound(this.getFallDamageSound((int)var7), 1.0F, 1.0F);
            this.hurt(this.damageSources().flyIntoWall(), var7);
         }
      }
   }

   private void travelRidden(Player var1, Vec3 var2) {
      Vec3 var3 = this.getRiddenInput(var1, var2);
      this.tickRidden(var1, var3);
      if (this.canSimulateMovement()) {
         this.setSpeed(this.getRiddenSpeed(var1));
         this.travel(var3);
      } else {
         this.setDeltaMovement(Vec3.ZERO);
      }
   }

   protected Vec3 getRiddenInput(Player var1, Vec3 var2) {
      return var2;
   }

   private void swapHandItems() {
      ItemStack var1 = this.getItemBySlot(EquipmentSlot.OFFHAND);
      this.setItemSlot(EquipmentSlot.OFFHAND, this.getItemBySlot(EquipmentSlot.MAINHAND));
      this.setItemSlot(EquipmentSlot.MAINHAND, var1);
   }

   public ItemStack getActiveItem() {
      if (this.isSpectator()) {
         return ItemStack.EMPTY;
      } else {
         return this.isUsingItem() ? this.getUseItem() : this.getMainHandItem();
      }
   }

   public boolean isUsingItem() {
      return ((Byte)this.entityData.get(DATA_LIVING_ENTITY_FLAGS) & 1) > 0;
   }

   protected void travelFlying(Vec3 var1, float var2, float var3, float var4) {
      CallbackInfo var5 = new CallbackInfo("travelFlying", true);
      this.handler$zcc000$fabric_content_registries_v0$travelFlyingInCustomFluid/* $VF was: handler$zcc000$fabric-content-registries-v0$travelFlyingInCustomFluid */(
         var1, var2, var3, var4, var5
      );
      if (!var5.isCancelled()) {
         if (this.isInWater()) {
            this.moveRelative(var2, var1);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.8F));
         } else if (this.isInLava()) {
            this.moveRelative(var3, var1);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.5));
         } else {
            this.moveRelative(var4, var1);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.91F));
         }
      }
   }

   protected void travelFlying(Vec3 var1, float var2) {
      this.travelFlying(var1, 0.02F, 0.02F, var2);
   }

   public void stopFallFlying() {
      this.setSharedFlag(7, true);
      this.setSharedFlag(7, false);
   }

   public float getJumpBoostPower() {
      return this.hasEffect(MobEffects.JUMP_BOOST) ? 0.1F * (this.getEffect(MobEffects.JUMP_BOOST).getAmplifier() + 1.0F) : 0.0F;
   }

   private Vec3 updateFallFlyingMovement(Vec3 var1) {
      LivingEntity var15 = this;
      Vec3 var2 = P2.c(var15);
      LivingEntity var14 = this;
      float var3 = P2.P(var14) * (float) (Math.PI / 180.0);
      double var4 = Math.sqrt(var2.x * var2.x + var2.z * var2.z);
      double var6 = var1.horizontalDistance();
      double var8 = this.getEffectiveGravity();
      double var10 = Mth.square(Math.cos(var3));
      var1 = var1.add(0.0, var8 * (-1.0 + var10 * 0.75), 0.0);
      if (var1.y < 0.0 && var4 > 0.0) {
         double var12 = var1.y * -0.1 * var10;
         var1 = var1.add(var2.x * var12 / var4, var12, var2.z * var12 / var4);
      }

      if (var3 < 0.0F && var4 > 0.0) {
         double var17 = var6 * -Mth.sin(var3) * 0.04;
         var1 = var1.add(-var2.x * var17 / var4, var17 * 3.2, -var2.z * var17 / var4);
      }

      if (var4 > 0.0) {
         var1 = var1.add((var2.x / var4 * var6 - var1.x) * 0.1, 0.0, (var2.z / var4 * var6 - var1.z) * 0.1);
      }

      return var1.multiply(0.99F, 0.98F, 0.99F);
   }

   private void jumpOutOfFluid(double var1) {
      Vec3 var3 = this.getDeltaMovement();
      if (this.horizontalCollision && this.isFree(var3.x, var3.y + 0.6F - this.getY() + var1, var3.z)) {
         this.setDeltaMovement(var3.x, 0.3F, var3.z);
      }
   }

   public ItemStack getItemHeldByArm(HumanoidArm var1) {
      return this.getMainArm() == var1 ? this.getMainHandItem() : this.getOffhandItem();
   }

   protected void goDownInWater() {
      this.setDeltaMovement(this.getDeltaMovement().add(0.0, -0.04F, 0.0));
   }

   public boolean hasItemInSlot(EquipmentSlot var1) {
      return !this.getItemBySlot(var1).isEmpty();
   }

   protected float getRiddenSpeed(Player var1) {
      return this.getSpeed();
   }

   protected void jumpInLiquid(TagKey<Fluid> var1) {
      this.setDeltaMovement(this.getDeltaMovement().add(0.0, 0.04F, 0.0));
   }

   private void makeDrownParticles() {
      Vec3 var1 = this.getDeltaMovement();

      for (int var2 = 0; var2 < 8; var2++) {
         double var3 = this.random.triangle(0.0, 1.0);
         double var5 = this.random.triangle(0.0, 1.0);
         double var7 = this.random.triangle(0.0, 1.0);
         this.level().addParticle(ParticleTypes.BUBBLE, this.getX() + var3, this.getY() + var5, this.getZ() + var7, var1.x, var1.y, var1.z);
      }
   }

   public AttackRange getAttackRangeWith(ItemStack var1) {
      AttackRange var2 = (AttackRange)var1.get(DataComponents.ATTACK_RANGE);
      return var2 != null ? var2 : AttackRange.defaultFor(this);
   }

   protected void travelInFluid(Vec3 var1) {
      boolean var2 = this.getDeltaMovement().y <= 0.0;
      double var3 = this.getY();
      double var5 = this.getEffectiveGravity();
      if (this.isInWater()) {
         this.travelInWater(var1, var5, var2, var3);
         this.floatInWaterWhileRidden();
      } else {
         double var12 = var3;
         boolean var11 = var2;
         double var9 = var5;
         Vec3 var8 = var1;
         LivingEntity var7 = this;
         if (this.wrapWithCondition$zcc000$fabric_content_registries_v0$travelInCustomFluid/* $VF was: wrapWithCondition$zcc000$fabric-content-registries-v0$travelInCustomFluid */(
            var7, var8, var9, var11, var12
         )) {
            var7.travelInLava(var8, var9, var11, var12);
         }
      }
   }

   private void travelFallFlying(Vec3 var1) {
      if (this.onClimbable()) {
         this.travelInAir(var1);
         this.stopFallFlying();
      } else {
         Vec3 var2 = this.getDeltaMovement();
         double var3 = var2.horizontalDistance();
         this.setDeltaMovement(this.updateFallFlyingMovement(var2));
         this.move(MoverType.SELF, this.getDeltaMovement());
         if (!this.level().isClientSide()) {
            double var5 = this.getDeltaMovement().horizontalDistance();
            this.handleFallFlyingCollisions(var3, var5);
         }
      }
   }

   protected void travelInWater(Vec3 var1, double var2, boolean var4, double var5) {
      float var7 = this.isSprinting() ? 0.9F : this.getWaterSlowDown();
      float var8 = 0.02F;
      float var9 = (float)this.getAttributeValue(Attributes.WATER_MOVEMENT_EFFICIENCY);
      if (!this.onGround()) {
         var9 *= 0.5F;
      }

      if (var9 > 0.0F) {
         var7 += (0.54600006F - var7) * var9;
         var8 += (this.getSpeed() - var8) * var9;
      }

      if (this.hasEffect(MobEffects.DOLPHINS_GRACE)) {
         var7 = 0.96F;
      }

      this.moveRelative(var8, var1);
      this.move(MoverType.SELF, this.getDeltaMovement());
      Vec3 var10 = this.getDeltaMovement();
      if (this.horizontalCollision && this.onClimbable()) {
         var10 = new Vec3(var10.x, 0.2, var10.z);
      }

      var10 = var10.multiply(var7, 0.8F, var7);
      this.setDeltaMovement(this.getFluidFallingAdjustedMovement(var2, var4, var10));
      this.jumpOutOfFluid(var5);
   }

   protected void updateSwingTime() {
      int var1 = this.getCurrentSwingDuration();
      if (this.swinging) {
         this.swingTime++;
         if (this.swingTime >= var1) {
            this.swingTime = 0;
            this.swinging = false;
         }
      } else {
         this.swingTime = 0;
      }

      this.attackAnim = (float)this.swingTime / var1;
   }

   private void dismountVehicle(Entity var1) {
      Vec3 var2;
      if (this.isRemoved()) {
         var2 = this.position();
      } else if (!var1.isRemoved() && !this.level().getBlockState(var1.blockPosition()).is(BlockTags.PORTALS)) {
         var2 = var1.getDismountLocationForPassenger(this);
      } else {
         double var3 = Math.max(this.getY(), var1.getY());
         var2 = new Vec3(this.getX(), var3, this.getZ());
         boolean var5 = this.getBbWidth() <= 4.0F && this.getBbHeight() <= 4.0F;
         if (var5) {
            double var6 = this.getBbHeight() / 2.0;
            Vec3 var8 = var2.add(0.0, var6, 0.0);
            VoxelShape var9 = Shapes.create(AABB.ofSize(var8, this.getBbWidth(), this.getBbHeight(), this.getBbWidth()));
            var2 = this.level()
               .findFreePosition(this, var9, var8, this.getBbWidth(), this.getBbHeight(), this.getBbWidth())
               .map(var2x -> var2x.add(0.0, -var6, 0.0))
               .orElse(var2);
         }
      }

      this.dismountTo(var2.x, var2.y, var2.z);
   }

   private void travelInLava(Vec3 var1, double var2, boolean var4, double var5) {
      this.moveRelative(0.02F, var1);
      this.move(MoverType.SELF, this.getDeltaMovement());
      if (this.isInShallowFluid(FluidTags.LAVA)) {
         this.setDeltaMovement(this.getDeltaMovement().multiply(0.5, 0.8F, 0.5));
         Vec3 var7 = this.getFluidFallingAdjustedMovement(var2, var4, this.getDeltaMovement());
         this.setDeltaMovement(var7);
      } else {
         this.setDeltaMovement(this.getDeltaMovement().scale(0.5));
      }

      if (var2 != 0.0) {
         this.setDeltaMovement(this.getDeltaMovement().add(0.0, -var2 / 4.0, 0.0));
      }

      this.jumpOutOfFluid(var5);
   }

   private void travelInAir(Vec3 var1) {
      BlockPos var2 = this.getBlockPosBelowThatAffectsMyMovement();
      float var3 = this.onGround()
         ? computeModifiedFriction(this.level().getBlockState(var2).getBlock().getFriction(), (float)this.getAttributeValue(Attributes.FRICTION_MODIFIER))
         : 1.0F;
      Vec3 var4 = this.handleRelativeFrictionAndCalculateMovement(var1, var3);
      double var5 = var4.y;
      MobEffectInstance var7 = this.getEffect(MobEffects.LEVITATION);
      if (var7 != null) {
         var5 += (0.05 * (var7.getAmplifier() + 1) - var4.y) * 0.2;
      } else if (!this.level().isClientSide() || this.level().hasChunkAt(var2)) {
         var5 -= this.getEffectiveGravity();
      } else if (this.getY() > this.level().getMinY()) {
         var5 = -0.1;
      } else {
         var5 = 0.0;
      }

      if (this.shouldDiscardFriction()) {
         this.setDeltaMovement(var4.x, var5, var4.z);
      } else {
         float var8 = (float)this.getAttributeValue(Attributes.AIR_DRAG_MODIFIER);
         float var9 = computeModifiedFriction(0.91F, var8);
         float var10 = var3 * var9;
         float var11 = this.omnidirectionalAirMover() ? var9 : computeModifiedFriction(0.98F, var8);
         this.setDeltaMovement(var4.x * var10, var5 * var11, var4.z * var10);
      }
   }

   protected boolean isInShallowFluid(TagKey<Fluid> var1) {
      return this.getFluidHeight(var1) <= this.getFluidJumpThreshold();
   }

   private void onKineticHit() {
      if (this.level().getGameTime() - this.lastKineticHitFeedbackTime > 10L) {
         this.lastKineticHitFeedbackTime = this.level().getGameTime();
         KineticWeapon var1 = (KineticWeapon)this.useItem.get(DataComponents.KINETIC_WEAPON);
         if (var1 != null) {
            var1.makeLocalHitSound(this);
         }
      }
   }

   public void setItemSlot(EquipmentSlot var1, ItemStack var2) {
      this.onEquipItem(var1, this.equipment.set(var1, var2), var2);
   }

   protected float getWaterSlowDown() {
      return 0.8F;
   }

   @VisibleForTesting
   public void jumpFromGround() {
      b var13 = new b(true);
      LivingEntity var14 = this;
      JS var15 = new JS(su.P(var14), this.getJumpPower(), this.getYRot());
      Dr.u(this, var15);
      var15.R();
      if (var15.w()) {
         Dr.e(this);
         var13.c(true);
      }

      if (!var13.a()) {
         float var5 = this.getJumpPower();
         JS var6 = Dr.Z(this);
         float var1 = var6 != null ? var6.W() : var5;
         if (var1 <= 1.0E-5F) {
            b var16 = new b(false);
            new J4(su.P(this)).R();
            Dr.e(this);
            if (!var16.a()) {
               ;
            }
         } else {
            Vec3 var2 = this.getDeltaMovement();
            this.setDeltaMovement(var2.x, Math.max(var1, var2.y), var2.z);
            if (this.isSprinting()) {
               float var7 = this.getYRot();
               JS var8 = Dr.Z(this);
               float var3 = (var8 != null ? var8.T() : var7) * (float) (Math.PI / 180.0);
               Vec3 var9 = new Vec3(-Mth.sin(var3) * 0.2, 0.0, Mth.cos(var3) * 0.2);
               ER var10 = _P.n();
               Vec3 var10001;
               if (var10 == null) {
                  var10001 = var9;
               } else if (this != V3.p.player) {
                  var10001 = var9;
               } else {
                  TU var11 = var10.I();
                  if (var11 == null) {
                     var10001 = var9;
                  } else {
                     float var12 = var11.b() * (float) (Math.PI / 180.0);
                     var10001 = new Vec3(-Mth.sin(var12) * 0.2F, 0.0, Mth.cos(var12) * 0.2F);
                  }
               }

               this.addDeltaMovement(var10001);
            }

            this.needsSync = true;
            b var4 = new b(false);
            new J4(su.P(this)).R();
            Dr.e(this);
            if (!var4.a()) {
               ;
            }
         }
      }
   }

   protected boolean shouldTravelInFluid(FluidState var1) {
      return (
            this.isInWater()
               || this.modifyExpressionValue$zcc000$fabric_content_registries_v0$isInCustomFluid/* $VF was: modifyExpressionValue$zcc000$fabric-content-registries-v0$isInCustomFluid */(
                  this.isInLava()
               )
         )
         && this.isAffectedByFluids()
         && !this.canStandOnFluid(var1);
   }

   public double getAttributeBaseValue(Holder<Attribute> var1) {
      return this.getAttributes().getBaseValue(var1);
   }

   public void makePoofParticles() {
      for (int var1 = 0; var1 < 20; var1++) {
         double var2 = this.random.nextGaussian() * 0.02;
         double var4 = this.random.nextGaussian() * 0.02;
         double var6 = this.random.nextGaussian() * 0.02;
         double var8 = 10.0;
         this.level()
            .addParticle(
               ParticleTypes.POOF, this.getRandomX(1.0) - var2 * 10.0, this.getRandomY() - var4 * 10.0, this.getRandomZ(1.0) - var6 * 10.0, var2, var4, var6
            );
      }
   }

   public float getJumpPower() {
      return this.getJumpPower(1.0F);
   }

   protected float getJumpPower(float var1) {
      return (float)this.getAttributeValue(Attributes.JUMP_STRENGTH) * var1 * this.getBlockJumpFactor() + this.getJumpBoostPower();
   }

   private void floatInWaterWhileRidden() {
      boolean var1 = this.is(EntityTypeTags.CAN_FLOAT_WHILE_RIDDEN);
      if (var1 && this.isVehicle() && this.getFluidHeight(FluidTags.WATER) > this.getFluidJumpThreshold()) {
         this.setDeltaMovement(this.getDeltaMovement().add(0.0, 0.04F, 0.0));
      }
   }

   public void calculateEntityAnimation(boolean var1) {
      float var2 = (float)Mth.length(this.getX() - this.xo, var1 ? this.getY() - this.yo : 0.0, this.getZ() - this.zo);
      if (!this.isPassenger() && this.isAlive()) {
         this.updateWalkAnimation(var2);
      } else {
         this.walkAnimation.stop();
      }
   }

   protected Map<EquipmentSlot, ItemStack> collectEquipmentChanges(Map<EquipmentSlot, ItemStack> var1) {
      EnumMap var2 = null;

      for (EquipmentSlot var4 : EquipmentSlot.VALUES) {
         ItemStack var5 = (ItemStack)var1.get(var4);
         ItemStack var6 = this.getItemBySlot(var4);
         if (this.equipmentHasChanged(var5, var6)) {
            if (var2 == null) {
               var2 = Maps.newEnumMap(EquipmentSlot.class);
            }

            this.handler$zhp000$fabric_lifecycle_events_v1$getEquipmentChanges/* $VF was: handler$zhp000$fabric-lifecycle-events-v1$getEquipmentChanges */(
               null, var4, var5, var6
            );
            var2.put(var4, var6);
            AttributeMap var7 = this.getAttributes();
            if (!var5.isEmpty()) {
               this.stopLocationBasedEffects(var5, var4, var7);
            }
         }
      }

      if (var2 != null) {
         for (Entry var10 : var2.entrySet()) {
            EquipmentSlot var11 = (EquipmentSlot)var10.getKey();
            ItemStack var12 = (ItemStack)var10.getValue();
            if (!var12.isEmpty() && !var12.isBroken()) {
               var12.forEachModifier(var11, (var1x, var2x) -> {
                  AttributeInstance var3 = this.attributes.getInstance(var1x);
                  if (var3 != null) {
                     var3.removeModifier(var2x.id());
                     var3.addTransientModifier(var2x);
                  }
               });
               if (this.level() instanceof ServerLevel var13) {
                  EnchantmentHelper.runLocationChangedEffects(var13, var12, this, var11);
               }
            }
         }
      }

      return var2;
   }

   public boolean doHurtTarget(ServerLevel var1, Entity var2) {
      this.setLastHurtMob(var2);
      return false;
   }

   private void handleEquipmentChanges(Map<EquipmentSlot, ItemStack> var1) {
      ArrayList var2 = Lists.newArrayListWithCapacity(var1.size());
      var1.forEach((var2x, var3) -> {
         ItemStack var4 = var3.copy();
         var2.add(Pair.of(var2x, var4));
         this.lastEquipmentItems.put(var2x, var4);
      });
      ((ServerLevel)this.level()).getChunkSource().sendToTrackingPlayers(this, new ClientboundSetEquipmentPacket(this.getId(), var2));
   }

   public boolean wasRecentlyStabbed(Entity var1, int var2) {
      if (this.recentKineticEnemies == null) {
         return false;
      } else {
         return this.recentKineticEnemies.containsKey(var1) ? this.level().getGameTime() - this.recentKineticEnemies.getLong(var1) < var2 : false;
      }
   }

   protected void playAttackSound() {
   }

   public int stabbedEntities(Predicate<Entity> var1) {
      return this.recentKineticEnemies == null ? 0 : (int)this.recentKineticEnemies.keySet().stream().filter(var1).count();
   }

   private boolean checkBedExists() {
      return this.getSleepingPos().map(var1 -> {
         Boolean var2;
         Boolean var10000 = var2 = this.level().getBlockState(var1).getBlock() instanceof BedBlock;
         CallbackInfoReturnable var3 = new CallbackInfoReturnable("lambda$checkBedExists$0", true, var2);
         this.handler$zeo000$fabric_entity_events_v1$onIsSleepingInBed/* $VF was: handler$zeo000$fabric-entity-events-v1$onIsSleepingInBed */(var1, var3);
         return var3.isCancelled() ? (Boolean)var3.getReturnValue() : var10000;
      }).orElse(false);
   }

   protected void checkAutoSpinAttack(AABB var1, AABB var2) {
      AABB var3 = var1.minmax(var2);
      List var4 = this.level().getEntities(this, var3);
      if (!var4.isEmpty()) {
         for (Entity var6 : var4) {
            if (var6 instanceof LivingEntity var7) {
               this.doAutoAttackOnTouch(var7);
               this.autoSpinAttackTicks = 0;
               this.setDeltaMovement(this.getDeltaMovement().scale(-0.2));
               break;
            }
         }
      } else if (this.horizontalCollision) {
         this.autoSpinAttackTicks = 0;
      }

      if (!this.level().isClientSide() && this.autoSpinAttackTicks <= 0) {
         this.setLivingEntityFlag(4, false);
         this.autoSpinAttackDmg = 0.0F;
         this.autoSpinAttackItemStack = null;
      }
   }

   private void updatingUsingItem() {
      if (this.isUsingItem()) {
         if (ItemStack.isSameItem(this.getItemInHand(this.getUsedItemHand()), this.useItem)) {
            this.useItem = this.getItemInHand(this.getUsedItemHand());
            this.updateUsingItem(this.useItem);
         } else {
            Object var2 = null;
            LivingEntity var1 = this;
            ItemStack var3 = Li.m(var1);
            if (var3 == null) {
               Object[] var4 = new Object[]{var1};
               ((LivingEntity)var4[0]).stopUsingItem();
               Object var10000 = null;
            } else {
               this.useItem = var3;
               this.useItemRemaining = var3.getUseDuration(var1);
            }
         }
      }
   }

   private void stopLocationBasedEffects(ItemStack var1, EquipmentSlot var2, AttributeMap var3) {
      var1.forEachModifier(var2, (var1x, var2x) -> {
         AttributeInstance var3x = var3.getInstance(var1x);
         if (var3x != null) {
            var3x.removeModifier(var2x);
         }
      });
      EnchantmentHelper.stopLocationBasedEffects(var1, this, var2);
   }

   private void detectEquipmentUpdates() {
      Map var1 = this.collectEquipmentChanges(this.lastEquipmentItems);
      if (var1 != null) {
         this.handleHandSwap(var1);
         if (!var1.isEmpty()) {
            this.handleEquipmentChanges(var1);
         }
      }
   }

   private float getFrictionInfluencedSpeed(float var1) {
      if (this.onGround()) {
         return var1 > 0.6 ? this.getSpeed() * (0.21600002F / (var1 * var1 * var1)) : this.getSpeed();
      } else {
         return this.getFlyingSpeed();
      }
   }

   private Vec3 handleOnClimbable(Vec3 var1) {
      if (this.onClimbable()) {
         this.resetFallDistance();
         float var2 = 0.15F;
         double var3 = Mth.clamp(var1.x, -0.15F, 0.15F);
         double var5 = Mth.clamp(var1.z, -0.15F, 0.15F);
         double var7 = Math.max(var1.y, -0.15F);
         if (var7 < 0.0 && !this.getInBlockState().is(Blocks.SCAFFOLDING) && this.isSuppressingSlidingDownLadder() && this instanceof Player) {
            var7 = 0.0;
         }

         var1 = new Vec3(var3, var7, var5);
      }

      return var1;
   }

   public void causeExtraKnockback(Entity var1, float var2, Vec3 var3, DamageSource var4, float var5, boolean var6) {
      if (var2 > 0.0F && var1 instanceof LivingEntity var7) {
         var7.knockback(var2, Mth.sin(this.getYRot() * (float) (Math.PI / 180.0)), -Mth.cos(this.getYRot() * (float) (Math.PI / 180.0)), var4, var5, var6);
         this.setDeltaMovement(this.getDeltaMovement().multiply(0.6, 1.0, 0.6));
      }
   }

   private void handleHandSwap(Map<EquipmentSlot, ItemStack> var1) {
      ItemStack var2 = (ItemStack)var1.get(EquipmentSlot.MAINHAND);
      ItemStack var3 = (ItemStack)var1.get(EquipmentSlot.OFFHAND);
      if (var2 != null
         && var3 != null
         && ItemStack.matches(var2, this.lastEquipmentItems.get(EquipmentSlot.OFFHAND))
         && ItemStack.matches(var3, this.lastEquipmentItems.get(EquipmentSlot.MAINHAND))) {
         ((ServerLevel)this.level()).getChunkSource().sendToTrackingPlayers(this, new ClientboundEntityEventPacket(this, (byte)55));
         var1.remove(EquipmentSlot.MAINHAND);
         var1.remove(EquipmentSlot.OFFHAND);
         this.lastEquipmentItems.put(EquipmentSlot.MAINHAND, var2.copy());
         this.lastEquipmentItems.put(EquipmentSlot.OFFHAND, var3.copy());
      }
   }

   public static boolean canGlideUsing(ItemStack var0, EquipmentSlot var1) {
      if (!var0.has(DataComponents.GLIDER)) {
         return false;
      }

      Equippable var2 = (Equippable)var0.get(DataComponents.EQUIPPABLE);
      return var2 != null && var1 == var2.slot() && !var0.nextDamageWillBreak();
   }

   public boolean isAutoSpinAttack() {
      return ((Byte)this.entityData.get(DATA_LIVING_ENTITY_FLAGS) & 4) != 0;
   }

   protected void pushEntities() {
      List var1 = this.level().getPushableEntities(this, this.getBoundingBox());
      if (!var1.isEmpty()) {
         if (this.level() instanceof ServerLevel var2) {
            int var8 = (Integer)var2.getGameRules().get(GameRules.MAX_ENTITY_CRAMMING);
            if (var8 > 0 && var1.size() > var8 - 1 && this.random.nextInt(4) == 0) {
               int var4 = 0;

               for (Entity var6 : var1) {
                  if (!var6.isPassenger()) {
                     var4++;
                  }
               }

               if (var4 > var8 - 1) {
                  this.hurtServer(var2, this.damageSources().cramming(), 6.0F);
               }
            }
         }

         for (Entity var9 : var1) {
            this.doPush(var9);
         }
      }
   }

   protected float getFlyingSpeed() {
      return this.getControllingPassenger() instanceof Player ? this.getSpeed() * 0.1F : 0.02F;
   }

   public void onItemPickup(ItemEntity var1) {
      if (var1.getOwner() instanceof ServerPlayer var3) {
         CriteriaTriggers.THROWN_ITEM_PICKED_UP_BY_ENTITY.trigger(var3, var1.getItem(), this);
      }
   }

   public void setLivingEntityFlag(int var1, boolean var2) {
      int var3 = (Byte)this.entityData.get(DATA_LIVING_ENTITY_FLAGS);
      if (var2) {
         var3 |= var1;
      } else {
         var3 &= ~var1;
      }

      this.entityData.set(DATA_LIVING_ENTITY_FLAGS, (byte)var3);
   }

   protected void serverAiStep() {
   }

   public float getAttackAnim(float var1) {
      float var2 = this.attackAnim - this.oAttackAnim;
      if (var2 < 0.0F) {
         var2++;
      }

      return this.oAttackAnim + var2 * var1;
   }

   public boolean isSensitiveToWater() {
      return false;
   }

   public void rememberStabbedEntity(Entity var1) {
      if (this.recentKineticEnemies != null) {
         this.recentKineticEnemies.put(var1, this.level().getGameTime());
      }
   }

   protected void updateFallFlying() {
      this.checkFallDistanceAccumulation();
      if (!this.level().isClientSide()) {
         if (!this.canGlide()) {
            this.setSharedFlag(7, false);
            return;
         }

         int var1 = this.fallFlyTicks + 1;
         if (var1 % 10 == 0) {
            int var2 = var1 / 10;
            if (var2 % 2 == 0) {
               List var3 = EquipmentSlot.VALUES.stream().filter(var1x -> canGlideUsing(this.getItemBySlot(var1x), var1x)).toList();
               RandomSource var10001 = this.random;
               CallbackInfo var5 = new CallbackInfo("updateFallFlying", true);
               this.handler$zfg000$fabric_entity_events_v1$injectElytraTick/* $VF was: handler$zfg000$fabric-entity-events-v1$injectElytraTick */(var5);
               if (var5.isCancelled()) {
                  return;
               }

               EquipmentSlot var4 = (EquipmentSlot)Util.getRandom(var3, var10001);
               this.getItemBySlot(var4).hurtAndBreak(1, this, var4);
            }

            this.gameEvent(GameEvent.ELYTRA_GLIDE);
         }
      }
   }

   private void updateSwimAmount() {
      this.swimAmountO = this.swimAmount;
      if (this.isVisuallySwimming()) {
         this.swimAmount = Math.min(1.0F, this.swimAmount + 0.09F);
      } else {
         this.swimAmount = Math.max(0.0F, this.swimAmount - 0.09F);
      }
   }

   protected void updateWalkAnimation(float var1) {
      float var2 = Math.min(var1 * 4.0F, 1.0F);
      this.walkAnimation.update(var2, 0.4F, this.isBaby() ? 3.0F : 1.0F);
   }

   public boolean equipmentHasChanged(ItemStack var1, ItemStack var2) {
      return !ItemStack.matches(var2, var1);
   }

   protected void lerpHeadRotationStep(int var1, double var2) {
      this.yHeadRot = (float)Mth.rotLerp(1.0 / var1, this.yHeadRot, var2);
   }

   protected void doAutoAttackOnTouch(LivingEntity var1) {
   }

   protected void tickHeadTurn(float var1) {
      float var2 = Mth.wrapDegrees(var1 - this.yBodyRot);
      this.yBodyRot += var2 * 0.3F;
      float var5 = this.getYRot();
      float var3 = Mth.wrapDegrees(Dr.i(this, var5) - this.yBodyRot);
      float var4 = this.getMaxHeadRotationRelativeToBody();
      if (Math.abs(var3) > var4) {
         this.yBodyRot = this.yBodyRot + (var3 - Mth.sign(var3) * var4);
      }
   }

   public boolean isAffectedByPotions() {
      return !this.isDeadOrDying();
   }

   public void startSleeping(BlockPos var1) {
      if (this.isPassenger()) {
         this.stopRiding();
      }

      BlockState var2 = this.level().getBlockState(var1);
      var2 = this.localvar$zeo000$fabric_entity_events_v1$modifyBedForOccupiedState/* $VF was: localvar$zeo000$fabric-entity-events-v1$modifyBedForOccupiedState */(
         var2, var1
      );
      if (var2.getBlock() instanceof BedBlock) {
         Level var10000 = this.level();
         BlockState var10002 = (BlockState)var2.setValue(BedBlock.OCCUPIED, true);
         byte var6 = 3;
         BlockState var5 = var10002;
         BlockPos var4 = var1;
         Level var3 = var10000;
         this.redirect$zeo000$fabric_entity_events_v1$setOccupiedState/* $VF was: redirect$zeo000$fabric-entity-events-v1$setOccupiedState */(
            var3, var4, var5, var6
         );
      }

      this.setPose(Pose.SLEEPING);
      this.setPosToBed(var1);
      this.setSleepingPos(var1);
      this.setDeltaMovement(Vec3.ZERO);
      this.needsSync = true;
      this.handler$zeo000$fabric_entity_events_v1$onSleep/* $VF was: handler$zeo000$fabric-entity-events-v1$onSleep */(var1, null);
   }

   protected void updateUsingItem(ItemStack var1) {
      var1.onUseTick(this.level(), this, this.getUseItemRemainingTicks());
      if (--this.useItemRemaining == 0 && !this.level().isClientSide() && !var1.useOnRelease()) {
         this.completeUsingItem();
      }
   }

   public int getUseItemRemainingTicks() {
      return this.useItemRemaining;
   }

   protected void updateEffectVisibility() {
      this.effectsDirty = true;
   }

   public Icon waypointIcon() {
      return this.locatorBarIcon;
   }

   public boolean canPickUpLoot() {
      return false;
   }

   public void onEnterCombat() {
   }

   public int getTicksUsingItem() {
      return this.isUsingItem() ? this.useItem.getUseDuration(this) - this.getUseItemRemainingTicks() : 0;
   }

   public float getTicksUsingItem(float var1) {
      return !this.isUsingItem() ? 0.0F : this.getTicksUsingItem() + var1;
   }

   protected boolean canDispenserEquipIntoSlot(EquipmentSlot var1) {
      return true;
   }

   public int getFallFlyingTicks() {
      return this.fallFlyTicks;
   }

   public ItemStack getProjectile(ItemStack var1) {
      return ItemStack.EMPTY;
   }

   public final boolean canEquipWithDispenser(ItemStack var1) {
      if (this.isAlive() && !this.isSpectator()) {
         Equippable var2 = (Equippable)var1.get(DataComponents.EQUIPPABLE);
         if (var2 != null && var2.dispensable()) {
            EquipmentSlot var3 = var2.slot();
            return this.canUseSlot(var3) && var2.canBeEquippedBy(this.typeHolder())
               ? this.getItemBySlot(var3).isEmpty() && this.canDispenserEquipIntoSlot(var3)
               : false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public Optional<Connection> makeWaypointConnectionWith(ServerPlayer var1) {
      if (this.firstTick || var1 == this) {
         return Optional.empty();
      } else if (WaypointTransmitter.doesSourceIgnoreReceiver(this, var1)) {
         return Optional.empty();
      } else {
         Icon var2 = this.locatorBarIcon.cloneAndAssignStyle(this);
         if (WaypointTransmitter.isReallyFar(this, var1)) {
            return Optional.of(new EntityAzimuthConnection(this, var2, var1));
         } else {
            return !WaypointTransmitter.isChunkVisible(this.chunkPosition(), var1)
               ? Optional.of(new EntityChunkConnection(this, var2, var1))
               : Optional.of(new EntityBlockConnection(this, var2, var1));
         }
      }
   }

   public AABB getLocalBoundsForPose(Pose var1) {
      EntityDimensions var2 = this.getDimensions(var1);
      return new AABB(-var2.width() / 2.0F, 0.0, -var2.width() / 2.0F, var2.width() / 2.0F, var2.height(), var2.width() / 2.0F);
   }

   public void setRecordPlayingNearby(BlockPos var1, boolean var2) {
   }

   public EquipmentSlot getEquipmentSlotForItem(ItemStack var1) {
      CallbackInfoReturnable var3 = new CallbackInfoReturnable("getEquipmentSlotForItem", true);
      this.handler$zhe000$fabric_item_api_v1$onGetPreferredEquipmentSlot/* $VF was: handler$zhe000$fabric-item-api-v1$onGetPreferredEquipmentSlot */(var1, var3);
      if (var3.isCancelled()) {
         return (EquipmentSlot)var3.getReturnValue();
      }

      Equippable var2 = (Equippable)var1.get(DataComponents.EQUIPPABLE);
      return var2 != null && this.canUseSlot(var2.slot()) ? var2.slot() : EquipmentSlot.MAINHAND;
   }

   public boolean isEquippableInSlot(ItemStack var1, EquipmentSlot var2) {
      Equippable var3 = (Equippable)var1.get(DataComponents.EQUIPPABLE);
      return var3 == null
         ? var2 == EquipmentSlot.MAINHAND && this.canUseSlot(EquipmentSlot.MAINHAND)
         : var2 == var3.slot() && this.canUseSlot(var3.slot()) && var3.canBeEquippedBy(this.typeHolder());
   }

   private static SlotAccess createEquipmentSlotAccess(LivingEntity var0, EquipmentSlot var1) {
      return var1 != EquipmentSlot.HEAD && var1 != EquipmentSlot.MAINHAND && var1 != EquipmentSlot.OFFHAND
         ? SlotAccess.forEquipmentSlot(var0, var1, var2 -> var2.isEmpty() || var0.getEquipmentSlotForItem(var2) == var1)
         : SlotAccess.forEquipmentSlot(var0, var1);
   }

   public void onLeaveCombat() {
   }

   public void releaseUsingItem() {
      ItemStack var1 = this.getItemInHand(this.getUsedItemHand());
      if (!this.useItem.isEmpty() && ItemStack.isSameItem(var1, this.useItem)) {
         this.useItem = var1;
         this.useItem.releaseUsing(this.level(), this, this.getUseItemRemainingTicks());
         if (this.useItem.useOnRelease()) {
            this.updatingUsingItem();
         }
      }

      this.stopUsingItem();
   }

   private static EquipmentSlot getEquipmentSlot(int var0) {
      if (var0 == 100 + EquipmentSlot.HEAD.getIndex()) {
         return EquipmentSlot.HEAD;
      } else if (var0 == 100 + EquipmentSlot.CHEST.getIndex()) {
         return EquipmentSlot.CHEST;
      } else if (var0 == 100 + EquipmentSlot.LEGS.getIndex()) {
         return EquipmentSlot.LEGS;
      } else if (var0 == 100 + EquipmentSlot.FEET.getIndex()) {
         return EquipmentSlot.FEET;
      } else if (var0 == 98) {
         return EquipmentSlot.MAINHAND;
      } else if (var0 == 99) {
         return EquipmentSlot.OFFHAND;
      } else if (var0 == 105) {
         return EquipmentSlot.BODY;
      } else {
         return var0 == 106 ? EquipmentSlot.SADDLE : null;
      }
   }

   protected void completeUsingItem() {
      if (!this.level().isClientSide() || this.isUsingItem()) {
         InteractionHand var1 = this.getUsedItemHand();
         if (!this.useItem.equals(this.getItemInHand(var1))) {
            this.releaseUsingItem();
         } else {
            if (!this.useItem.isEmpty() && this.isUsingItem()) {
               ItemStack var2 = this.useItem.finishUsingItem(this.level(), this);
               if (var2 != this.useItem) {
                  this.setItemInHand(var1, var2);
               }

               this.stopUsingItem();
            }
         }
      }
   }

   public boolean randomTeleport(double var1, double var3, double var5, boolean var7) {
      double var8 = this.getX();
      double var10 = this.getY();
      double var12 = this.getZ();
      double var14 = var3;
      boolean var16 = false;
      BlockPos var17 = BlockPos.containing(var1, var14, var5);
      Level var18 = this.level();
      if (var18.hasChunkAt(var17)) {
         boolean var19 = false;

         while (!var19 && var17.getY() > var18.getMinY()) {
            BlockPos var20 = var17.below();
            BlockState var21 = var18.getBlockState(var20);
            if (var21.blocksMotion()) {
               var19 = true;
            } else {
               var14--;
               var17 = var20;
            }
         }

         if (var19) {
            this.teleportTo(var1, var14, var5);
            if (var18.noCollision(this) && !var18.containsAnyLiquid(this.getBoundingBox())) {
               var16 = true;
            }
         }
      }

      if (!var16) {
         this.teleportTo(var8, var10, var12);
         return false;
      }

      if (var7) {
         var18.broadcastEntityEvent(this, (byte)46);
      }

      if (this instanceof PathfinderMob var22) {
         var22.getNavigation().stop();
      }

      return true;
   }

   public ImmutableList<Pose> getDismountPoses() {
      return ImmutableList.of(Pose.STANDING);
   }

   public void setSleepingPos(BlockPos var1) {
      this.entityData.set(SLEEPING_POS_ID, Optional.of(var1));
   }

   public void startUsingItem(InteractionHand var1) {
      ItemStack var2 = this.getItemInHand(var1);
      if (!var2.isEmpty() && !this.isUsingItem()) {
         this.useItem = var2;
         this.useItemRemaining = var2.getUseDuration(this);
         if (!this.level().isClientSide()) {
            this.setLivingEntityFlag(1, true);
            this.setLivingEntityFlag(2, var1 == InteractionHand.OFF_HAND);
            this.useItem.causeUseVibration(this, GameEvent.ITEM_INTERACT_START);
            if (this.useItem.has(DataComponents.KINETIC_WEAPON)) {
               this.recentKineticEnemies = new Object2LongOpenHashMap();
            }
         }
      }
   }

   public void skipDropExperience() {
      this.skipDropExperience = true;
   }

   protected void triggerOnDeathMobEffects(ServerLevel var1, RemovalReason var2) {
      for (MobEffectInstance var4 : this.getActiveEffects()) {
         var4.onMobRemoved(var1, this, var2);
      }

      this.activeEffects.clear();
   }

   public Collection<MobEffectInstance> getActiveEffects() {
      return this.activeEffects.values();
   }

   public boolean canBreatheUnderwater() {
      return this.is(EntityTypeTags.CAN_BREATHE_UNDER_WATER);
   }

   public boolean isDeadOrDying() {
      return this.getHealth() <= 0.0F || this.dead;
   }

   public void setLastHurtByMob(LivingEntity var1) {
      this.lastHurtByMob = EntityReference.of(var1);
      this.lastHurtByMobTimestamp = this.tickCount;
   }

   protected int increaseAirSupply(int var1) {
      return Math.min(var1 + 4, this.getMaxAirSupply());
   }

   public Player getLastHurtByPlayer() {
      return EntityReference.getPlayer(this.lastHurtByPlayer, this.level());
   }

   public float getAgeScale() {
      return this.isBaby() ? 0.5F : 1.0F;
   }

   private double calculateFallPower(double var1) {
      return var1 + 1.0E-6 - this.getAttributeValue(Attributes.SAFE_FALL_DISTANCE);
   }

   public LivingEntity getLastHurtMob() {
      return this.lastHurtMob;
   }

   public static net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder createLivingAttributes() {
      return AttributeSupplier.builder()
         .add(Attributes.MAX_HEALTH)
         .add(Attributes.KNOCKBACK_RESISTANCE)
         .add(Attributes.MOVEMENT_SPEED)
         .add(Attributes.ARMOR)
         .add(Attributes.ARMOR_TOUGHNESS)
         .add(Attributes.MAX_ABSORPTION)
         .add(Attributes.STEP_HEIGHT)
         .add(Attributes.SCALE)
         .add(Attributes.GRAVITY)
         .add(Attributes.SAFE_FALL_DISTANCE)
         .add(Attributes.FALL_DAMAGE_MULTIPLIER)
         .add(Attributes.JUMP_STRENGTH)
         .add(Attributes.ENTITY_INTERACTION_RANGE)
         .add(Attributes.OXYGEN_BONUS)
         .add(Attributes.BURNING_TIME)
         .add(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE)
         .add(Attributes.WATER_MOVEMENT_EFFICIENCY)
         .add(Attributes.MOVEMENT_EFFICIENCY)
         .add(Attributes.ATTACK_KNOCKBACK)
         .add(Attributes.CAMERA_DISTANCE)
         .add(Attributes.WAYPOINT_TRANSMIT_RANGE)
         .add(Attributes.BOUNCINESS)
         .add(Attributes.AIR_DRAG_MODIFIER)
         .add(Attributes.FRICTION_MODIFIER)
         .add(Attributes.NAME_TAG_DISTANCE)
         .add(Attributes.BELOW_NAME_DISTANCE);
   }

   public boolean shouldDropExperience() {
      return !this.isBaby();
   }

   protected boolean shouldDropLoot(ServerLevel var1) {
      return !this.isBaby() && (Boolean)var1.getGameRules().get(GameRules.MOB_DROPS);
   }

   public int getNoActionTime() {
      return this.noActionTime;
   }

   public LivingEntity getLastHurtByMob() {
      return EntityReference.getLivingEntity(this.lastHurtByMob, this.level());
   }

   public void setLastHurtByPlayer(UUID var1, int var2) {
      this.setLastHurtByPlayer(EntityReference.of(var1), var2);
   }

   private void setLastHurtByPlayer(EntityReference<Player> var1, int var2) {
      this.lastHurtByPlayer = var1;
      this.lastHurtByPlayerMemoryTime = var2;
   }

   public void setLastHurtByPlayer(Player var1, int var2) {
      this.setLastHurtByPlayer(EntityReference.of(var1), var2);
   }

   public boolean isAffectedByFluids() {
      return true;
   }

   public void onEquipItem(EquipmentSlot var1, ItemStack var2, ItemStack var3) {
      if (!this.level().isClientSide() && !this.isSpectator()) {
         if (!ItemStack.isSameItemSameComponents(var2, var3) && !this.firstTick) {
            Equippable var4 = (Equippable)var3.get(DataComponents.EQUIPPABLE);
            if (!this.isSilent() && var4 != null && var1 == var4.slot()) {
               this.level()
                  .playSeededSound(
                     null,
                     this.getX(),
                     this.getY(),
                     this.getZ(),
                     this.getEquipSound(var1, var3, var4),
                     this.getSoundSource(),
                     1.0F,
                     1.0F,
                     this.random.nextLong()
                  );
            }

            if (this.doesEmitEquipEvent(var1)) {
               this.gameEvent(var4 != null ? GameEvent.EQUIP : GameEvent.UNEQUIP);
            }
         }
      }
   }

   private void setPosToBed(BlockPos var1) {
      this.setPos(var1.getX() + 0.5, var1.getY() + 0.6875, var1.getZ() + 0.5);
   }

   protected void removeFrost() {
      AttributeInstance var1 = this.getAttribute(Attributes.MOVEMENT_SPEED);
      if (var1 != null) {
         if (var1.getModifier(SPEED_MODIFIER_POWDER_SNOW_ID) != null) {
            var1.removeModifier(SPEED_MODIFIER_POWDER_SNOW_ID);
         }
      }
   }

   protected float sanitizeScale(float var1) {
      return var1;
   }

   protected boolean shouldTakeDrowningDamage() {
      return this.getAirSupply() <= -20;
   }

   protected int decreaseAirSupply(int var1) {
      AttributeInstance var2 = this.getAttribute(Attributes.OXYGEN_BONUS);
      double var3;
      if (var2 != null) {
         var3 = var2.getValue();
      } else {
         var3 = 0.0;
      }

      return var3 > 0.0 && this.random.nextDouble() >= 1.0 / (var3 + 1.0) ? var1 : var1 - 1;
   }

   private static float computeModifiedFriction(float var0, float var1) {
      return Mth.clamp(1.0F - (1.0F - var0) * var1, 0.0F, 1.0F);
   }

   public final int getExperienceReward(ServerLevel var1, Entity var2) {
      return EnchantmentHelper.processMobExperience(var1, var2, this, this.getBaseExperienceReward(var1));
   }

   protected int getBaseExperienceReward(ServerLevel var1) {
      return 0;
   }

   public void setLastHurtMob(Entity var1) {
      if (var1 instanceof LivingEntity var2) {
         this.lastHurtMob = var2;
      } else {
         this.lastHurtMob = null;
      }

      this.lastHurtMobTimestamp = this.tickCount;
   }

   public boolean shouldDiscardFriction() {
      return this.discardFriction;
   }

   public int getLastHurtByMobTimestamp() {
      return this.lastHurtByMobTimestamp;
   }

   public float getSwimAmount(float var1) {
      return Mth.lerp(var1, this.swimAmountO, this.swimAmount);
   }

   protected boolean isAlwaysExperienceDropper() {
      return false;
   }

   public Optional<BlockPos> getSleepingPos() {
      return (Optional<BlockPos>)this.entityData.get(SLEEPING_POS_ID);
   }

   public LivingEntity getLastAttacker() {
      return this.getLastHurtByMob();
   }

   protected void tryAddFrost() {
      if (!this.getBlockStateOnLegacy().isAir()) {
         int var1 = this.getTicksFrozen();
         if (var1 > 0) {
            AttributeInstance var2 = this.getAttribute(Attributes.MOVEMENT_SPEED);
            if (var2 == null) {
               return;
            }

            float var3 = -0.05F * this.getPercentFrozen();
            var2.addTransientModifier(new AttributeModifier(SPEED_MODIFIER_POWDER_SNOW_ID, var3, Operation.ADD_VALUE));
         }
      }
   }

   @Contract(pure = true)
   protected EntityEquipment createEquipment() {
      return new EntityEquipment();
   }

   protected void tickEffects() {
      if (this.level() instanceof ServerLevel var1) {
         Iterator var7 = this.activeEffects.keySet().iterator();

         try {
            while (var7.hasNext()) {
               Holder var3 = (Holder)var7.next();
               MobEffectInstance var4 = this.activeEffects.get(var3);
               if (!var4.tickServer(var1, this, () -> this.onEffectUpdated(var4, true, null))) {
                  this.handler$zff000$fabric_entity_events_v1$beforeExpireRemoveEffect/* $VF was: handler$zff000$fabric-entity-events-v1$beforeExpireRemoveEffect */(
                     null, var4
                  );
                  var7.remove();
                  this.onEffectsRemoved(List.of(var4));
               } else if (var4.getDuration() % 600 == 0) {
                  this.onEffectUpdated(var4, false, null);
               }
            }
         } catch (ConcurrentModificationException var6) {
         }
      } else {
         for (MobEffectInstance var10 : this.activeEffects.values()) {
            var10.tickClient();
         }

         List var9 = (List)this.entityData.get(DATA_EFFECT_PARTICLES);
         if (!var9.isEmpty()) {
            boolean var11 = (Boolean)this.entityData.get(DATA_EFFECT_AMBIENCE_ID);
            int var12 = this.isInvisible() ? 15 : 4;
            int var5 = var11 ? 5 : 1;
            if (this.random.nextInt(var12 * var5) == 0) {
               this.level()
                  .addParticle((ParticleOptions)Util.getRandom(var9, this.random), this.getRandomX(0.5), this.getRandomY(), this.getRandomZ(0.5), 1.0, 1.0, 1.0);
            }
         }
      }
   }

   public int getLastHurtMobTimestamp() {
      return this.lastHurtMobTimestamp;
   }

   public boolean hasLandedInLiquid() {
      return this.getDeltaMovement().y() < 1.0E-5F && this.isInLiquid();
   }

   public void setDiscardFriction(boolean var1) {
      this.discardFriction = var1;
   }

   public void setNoActionTime(int var1) {
      this.noActionTime = var1;
   }

   protected boolean doesEmitEquipEvent(EquipmentSlot var1) {
      return true;
   }

   protected Holder<SoundEvent> getEquipSound(EquipmentSlot var1, ItemStack var2, Equippable var3) {
      return var3.equipSound();
   }

   public boolean canBeSeenByAnyone() {
      return !this.isSpectator() && this.isAlive();
   }

   protected void removeEffectParticles() {
      this.entityData.set(DATA_EFFECT_PARTICLES, List.of());
   }

   public static boolean areAllEffectsAmbient(Collection<MobEffectInstance> var0) {
      for (MobEffectInstance var2 : var0) {
         if (var2.isVisible() && !var2.isAmbient()) {
            return false;
         }
      }

      return true;
   }

   private void updateDirtyEffects() {
      if (this.effectsDirty) {
         this.updateInvisibilityStatus();
         this.updateGlowingStatus();
         this.effectsDirty = false;
      }
   }

   public void dealDefaultKnockback(DamageSource var1, float var2, boolean var3) {
      double var4 = 0.0;
      double var6 = 0.0;
      if (var1.getDirectEntity() instanceof Projectile var8) {
         DoubleDoubleImmutablePair var10 = var8.calculateHorizontalHurtKnockbackDirection(this, var1);
         var4 = -var10.leftDouble();
         var6 = -var10.rightDouble();
      } else if (var1.getSourcePosition() != null) {
         var4 = var1.getSourcePosition().x() - this.getX();
         var6 = var1.getSourcePosition().z() - this.getZ();
      }

      this.knockback(0.4F, var4, var6, var1, var2);
      if (!var3) {
         this.indicateDamage(var4, var6);
      }
   }

   private void refreshDirtyAttributes() {
      Set var1 = this.getAttributes().getAttributesToUpdate();

      for (AttributeInstance var3 : var1) {
         this.onAttributeUpdated(var3.getAttribute());
      }

      var1.clear();
   }

   public boolean removeEffect(Holder<MobEffect> var1) {
      return this.wrapMethod$zff000$fabric_entity_events_v1$allowRemoveEffect/* $VF was: wrapMethod$zff000$fabric-entity-events-v1$allowRemoveEffect */(
         var1, var1x -> {
            WrapOperationRuntime.checkArgumentCount(var1x, 1, "[net.minecraft.core.Holder]");
            return this.removeEffect$mixinextras$wrapped$445((Holder)var1x[0]);
         }
      );
   }

   private void playSecondaryHurtSound(DamageSource var1) {
      if (var1.is(DamageTypes.THORNS)) {
         SoundSource var2 = this instanceof Player ? SoundSource.PLAYERS : SoundSource.HOSTILE;
         this.level().playSound(null, this.position().x, this.position().y, this.position().z, SoundEvents.THORNS_HIT, var2);
      }
   }

   public double getVisibilityPercent(Entity var1) {
      double var2 = 1.0;
      if (this.isDiscrete()) {
         var2 *= 0.8;
      }

      if (this.isInvisible()) {
         float var4 = this.getArmorCoverPercentage();
         if (var4 < 0.1F) {
            var4 = 0.1F;
         }

         var2 *= 0.7 * var4;
      }

      if (var1 != null) {
         ItemStack var5 = this.getItemBySlot(EquipmentSlot.HEAD);
         if (var1.is(EntityTypes.SKELETON) && var5.is(Items.SKELETON_SKULL)
            || var1.is(EntityTypes.ZOMBIE) && var5.is(Items.ZOMBIE_HEAD)
            || var1.is(EntityTypes.PIGLIN) && var5.is(Items.PIGLIN_HEAD)
            || var1.is(EntityTypes.PIGLIN_BRUTE) && var5.is(Items.PIGLIN_HEAD)
            || var1.is(EntityTypes.CREEPER) && var5.is(Items.CREEPER_HEAD)) {
            var2 *= 0.5;
         }
      }

      return var2;
   }

   protected void onEffectsRemoved(Collection<MobEffectInstance> var1) {
      if (this.level().isClientSide()) {
         this.handler$zff000$fabric_entity_events_v1$afterRemoveEffect/* $VF was: handler$zff000$fabric-entity-events-v1$afterRemoveEffect */(var1, null);
      } else {
         this.effectsDirty = true;

         for (MobEffectInstance var3 : var1) {
            ((MobEffect)var3.getEffect().value()).removeAttributeModifiers(this.getAttributes());

            for (Entity var5 : this.getPassengers()) {
               if (var5 instanceof ServerPlayer var6) {
                  var6.connection.send(new ClientboundRemoveMobEffectPacket(this.getId(), var3.getEffect()));
               }
            }
         }

         this.refreshDirtyAttributes();
         this.handler$zff000$fabric_entity_events_v1$afterRemoveEffect/* $VF was: handler$zff000$fabric-entity-events-v1$afterRemoveEffect */(var1, null);
      }
   }

   public Map<Holder<MobEffect>, MobEffectInstance> getActiveEffectsMap() {
      return this.activeEffects;
   }

   protected SoundEvent getDeathSound() {
      return SoundEvents.GENERIC_DEATH;
   }

   public float applyItemBlocking(ServerLevel var1, DamageSource var2, float var3) {
      if (var3 <= 0.0F) {
         return 0.0F;
      }

      ItemStack var4 = this.getItemBlockingWith();
      if (var4 == null) {
         return 0.0F;
      }

      BlocksAttacks var5 = (BlocksAttacks)var4.get(DataComponents.BLOCKS_ATTACKS);
      if (var5 != null && !var5.bypassedBy().map(var1x -> var1x.contains(var2.typeHolder())).orElse(false)) {
         if (var2.getDirectEntity() instanceof AbstractArrow var6 && var6.getPierceLevel() > 0) {
            return 0.0F;
         } else {
            Vec3 var8 = var2.getSourcePosition();
            double var12;
            if (var8 != null) {
               Vec3 var9 = this.calculateViewVector(0.0F, this.getYHeadRot());
               Vec3 var10 = var8.subtract(this.position());
               var10 = new Vec3(var10.x, 0.0, var10.z).normalize();
               var12 = Math.acos(var10.dot(var9));
            } else {
               var12 = (float) Math.PI;
            }

            float var13 = var5.resolveBlockedDamage(var2, var3, var12);
            var5.hurtBlockingItem(this.level(), var4, this, this.getUsedItemHand(), var13);
            if (var13 > 0.0F && !var2.is(DamageTypeTags.IS_PROJECTILE) && var2.getDirectEntity() instanceof LivingEntity var11) {
               this.blockUsingItem(var1, var11, var2, var3);
            }

            return var13;
         }
      } else {
         return 0.0F;
      }
   }

   public void clearSleepingPos() {
      this.entityData.set(SLEEPING_POS_ID, Optional.empty());
   }

   public boolean isFallFlying() {
      return this.getSharedFlag(7);
   }

   public boolean removeAllEffects() {
      if (this.level().isClientSide()) {
         return false;
      }

      if (this.activeEffects.isEmpty()) {
         return false;
      }

      Map var10000 = this.activeEffects;
      this.handler$zff000$fabric_entity_events_v1$beforeRemoveAllEffects/* $VF was: handler$zff000$fabric-entity-events-v1$beforeRemoveAllEffects */(null);
      HashMap var1 = Maps.newHashMap(var10000);
      Map var2 = this.activeEffects;
      this.wrapOperation$zff000$fabric_entity_events_v1$allowRemoveAllEffects/* $VF was: wrapOperation$zff000$fabric-entity-events-v1$allowRemoveAllEffects */(
         var2, var0 -> {
            WrapOperationRuntime.checkArgumentCount(var0, 1, "[java.util.Map]");
            ((Map)var0[0]).clear();
            return (Void)null;
         }
      );
      this.onEffectsRemoved(var1.values());
      return true;
   }

   public void forceAddEffect(MobEffectInstance var1, Entity var2) {
      boolean var10000 = this.canBeAffected(var1);
      this.handler$zff000$fabric_entity_events_v1$beforeForceAddEffect/* $VF was: handler$zff000$fabric-entity-events-v1$beforeForceAddEffect */(
         var1, var2, null
      );
      if (var10000) {
         MobEffectInstance var3 = this.activeEffects.put(var1.getEffect(), var1);
         if (var3 == null) {
            this.onEffectAdded(var1, var2);
         } else {
            var1.copyBlendState(var3);
            this.onEffectUpdated(var1, true, var2);
         }
      }
   }

   private ItemEntity createItemStackToDrop(ItemStack var1, boolean var2, boolean var3) {
      if (var1.isEmpty()) {
         return null;
      }

      double var4 = this.getEyeY() - 0.3F;
      ItemEntity var6 = new ItemEntity(this.level(), this.getX(), var4, this.getZ(), var1);
      var6.setPickUpDelay(40);
      if (var3) {
         var6.setThrower(this);
      }

      if (var2) {
         float var7 = this.random.nextFloat() * 0.5F;
         float var8 = this.random.nextFloat() * (float) (Math.PI * 2);
         var6.setDeltaMovement(-Mth.sin(var8) * var7, 0.2F, Mth.cos(var8) * var7);
      } else {
         float var14 = 0.3F;
         float var15 = Mth.sin(this.getXRot() * (float) (Math.PI / 180.0));
         float var9 = Mth.cos(this.getXRot() * (float) (Math.PI / 180.0));
         float var10 = Mth.sin(this.getYRot() * (float) (Math.PI / 180.0));
         float var11 = Mth.cos(this.getYRot() * (float) (Math.PI / 180.0));
         float var12 = this.random.nextFloat() * (float) (Math.PI * 2);
         float var13 = 0.02F * this.random.nextFloat();
         var6.setDeltaMovement(
            -var10 * var9 * 0.3F + Math.cos(var12) * var13,
            -var15 * 0.3F + 0.1F + (this.random.nextFloat() - this.random.nextFloat()) * 0.1F,
            var11 * var9 * 0.3F + Math.sin(var12) * var13
         );
      }

      return var6;
   }

   protected void onAttributeUpdated(Holder<Attribute> var1) {
      if (var1.is(Attributes.MAX_HEALTH)) {
         float var2 = this.getMaxHealth();
         if (this.getHealth() > var2) {
            this.setHealth(var2);
         }
      } else if (var1.is(Attributes.MAX_ABSORPTION)) {
         float var4 = this.getMaxAbsorption();
         if (this.getAbsorptionAmount() > var4) {
            this.setAbsorptionAmount(var4);
         }
      } else if (var1.is(Attributes.SCALE)) {
         this.refreshDimensions();
      } else if (var1.is(Attributes.WAYPOINT_TRANSMIT_RANGE) && this.level() instanceof ServerLevel var5) {
         ServerWaypointManager var6 = var5.getWaypointManager();
         if (this.attributes.getValue(var1) > 0.0) {
            var6.trackWaypoint(this);
         } else {
            var6.untrackWaypoint(this);
         }
      }
   }

   private boolean checkTotemDeathProtection(DamageSource var1) {
      if (var1.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
         return false;
      }

      ItemStack var2 = null;
      DeathProtection var3 = null;

      for (InteractionHand var8 : InteractionHand.values()) {
         ItemStack var4 = this.getItemInHand(var8);
         var3 = (DeathProtection)var4.get(DataComponents.DEATH_PROTECTION);
         if (var3 != null) {
            var2 = var4.copy();
            var4.shrink(1);
            break;
         }
      }

      if (var2 != null) {
         if (this instanceof ServerPlayer var9) {
            var9.awardStat(Stats.ITEM_USED.get(var2.getItem()));
            CriteriaTriggers.USED_TOTEM.trigger(var9, var2);
            var2.causeUseVibration(this, GameEvent.ITEM_INTERACT_FINISH);
         }

         this.setHealth(1.0F);
         var3.applyEffects(var2, this);
         this.level().broadcastEntityEvent(this, (byte)35);
      }

      return var3 != null;
   }

   protected void playHurtSound(DamageSource var1) {
      this.makeSound(this.getHurtSound(var1));
   }

   protected void updateInvisibilityStatus() {
      if (this.activeEffects.isEmpty()) {
         this.removeEffectParticles();
         this.setInvisible(false);
      } else {
         this.setInvisible(this.hasEffect(MobEffects.INVISIBILITY));
         this.updateSynchronizedMobEffectParticles();
      }
   }

   public float getEffectBlendFactor(Holder<MobEffect> var1, float var2) {
      MobEffectInstance var3 = this.getEffect(var1);
      return var3 != null ? var3.getBlendFactor(this, var2) : 0.0F;
   }

   public boolean canBeAffected(MobEffectInstance var1) {
      return this.wrapMethod$zff000$fabric_entity_events_v1$allowAddEffect/* $VF was: wrapMethod$zff000$fabric-entity-events-v1$allowAddEffect */(
         var1, var1x -> {
            WrapOperationRuntime.checkArgumentCount(var1x, 1, "[net.minecraft.world.effect.MobEffectInstance]");
            return this.canBeAffected$mixinextras$wrapped$443((MobEffectInstance)var1x[0]);
         }
      );
   }

   protected void onEffectUpdated(MobEffectInstance var1, boolean var2, Entity var3) {
      if (!this.level().isClientSide()) {
         this.effectsDirty = true;
         if (var2) {
            MobEffect var4 = (MobEffect)var1.getEffect().value();
            var4.removeAttributeModifiers(this.getAttributes());
            var4.addAttributeModifiers(this.getAttributes(), var1.getAmplifier());
            this.refreshDirtyAttributes();
         }

         this.sendEffectToPassengers(var1);
      }
   }

   public void sendEffectToPassengers(MobEffectInstance var1) {
      for (Entity var3 : this.getPassengers()) {
         if (var3 instanceof ServerPlayer var4) {
            var4.connection.send(new ClientboundUpdateMobEffectPacket(this.getId(), var1, false));
         }
      }
   }

   private void updateGlowingStatus() {
      boolean var1 = this.isCurrentlyGlowing();
      if (this.getSharedFlag(6) != var1) {
         this.setSharedFlag(6, var1);
      }
   }

   public final MobEffectInstance removeEffectNoUpdate(Holder<MobEffect> var1) {
      return this.activeEffects.remove(var1);
   }

   public float getArmorCoverPercentage() {
      int var1 = 0;
      int var2 = 0;

      for (EquipmentSlot var4 : EquipmentSlotGroup.ARMOR) {
         if (var4.getType() == Type.HUMANOID_ARMOR) {
            ItemStack var5 = this.getItemBySlot(var4);
            if (!var5.isEmpty()) {
               var2++;
            }

            var1++;
         }
      }

      return var1 > 0 ? (float)var2 / var1 : 0.0F;
   }

   protected void actuallyHurt(ServerLevel var1, DamageSource var2, float var3) {
      if (!this.isInvulnerableTo(var1, var2)) {
         var3 = this.getDamageAfterArmorAbsorb(var2, var3);
         var3 = this.getDamageAfterMagicAbsorb(var2, var3);
         float var4 = var3;
         var3 = Math.max(var3 - this.getAbsorptionAmount(), 0.0F);
         this.setAbsorptionAmount(this.getAbsorptionAmount() - (var4 - var3));
         float var5 = var4 - var3;
         if (var5 > 0.0F && var5 < 3.4028235E37F && var2.getEntity() instanceof ServerPlayer var6) {
            var6.awardStat(Stats.DAMAGE_DEALT_ABSORBED, Math.round(var5 * 10.0F));
         }

         if (var3 != 0.0F) {
            this.getCombatTracker().recordDamage(var2, var3);
            this.setHealth(this.getHealth() - var3);
            this.setAbsorptionAmount(this.getAbsorptionAmount() - var3);
            this.gameEvent(GameEvent.ENTITY_DAMAGE);
         }
      }
   }

   public boolean canBeSeenAsEnemy() {
      return !this.isInvulnerable() && this.canBeSeenByAnyone();
   }

   public final float getMaxAbsorption() {
      return (float)this.getAttributeValue(Attributes.MAX_ABSORPTION);
   }

   protected float getSoundVolume() {
      return 1.0F;
   }

   public boolean dropFromGiftLootTable(ServerLevel var1, ResourceKey<LootTable> var2, BiConsumer<ServerLevel, ItemStack> var3) {
      return this.dropFromLootTable(
         var1,
         var2,
         var1x -> var1x.withParameter(LootContextParams.ORIGIN, this.position())
            .withParameter(LootContextParams.THIS_ENTITY, this)
            .create(LootContextParamSets.GIFT),
         var3
      );
   }

   public LivingEntity getKillCredit() {
      if (this.lastHurtByPlayer != null) {
         return (LivingEntity)this.lastHurtByPlayer.getEntity(this.level(), Player.class);
      } else {
         return this.lastHurtByMob != null ? (LivingEntity)this.lastHurtByMob.getEntity(this.level(), LivingEntity.class) : null;
      }
   }

   protected void dropEquipment(ServerLevel var1) {
   }

   protected void createWitherRose(LivingEntity var1) {
      if (this.level() instanceof ServerLevel var2) {
         boolean var6 = false;
         if (var1 instanceof WitherBoss) {
            if ((Boolean)var2.getGameRules().get(GameRules.MOB_GRIEFING)) {
               BlockPos var4 = this.blockPosition();
               BlockState var5 = Blocks.WITHER_ROSE.defaultBlockState();
               if (this.level().getBlockState(var4).isAir() && var5.canSurvive(this.level(), var4)) {
                  this.level().setBlock(var4, var5, 3);
                  var6 = true;
               }
            }

            if (!var6) {
               ItemEntity var7 = new ItemEntity(this.level(), this.getX(), this.getY(), this.getZ(), new ItemStack(Items.WITHER_ROSE));
               this.level().addFreshEntity(var7);
            }
         }
      }
   }

   private SoundEvent getFallDamageSound(int var1) {
      return var1 > 4 ? this.getFallSounds().big() : this.getFallSounds().small();
   }

   public Optional<BlockPos> getLastClimbablePos() {
      return this.lastClimbablePos;
   }

   private boolean trapdoorUsableAsLadder(BlockPos var1, BlockState var2) {
      if ((Boolean)var2.getValue(TrapDoorBlock.OPEN)) {
         BlockState var3 = this.level().getBlockState(var1.below());
         CallbackInfoReturnable var4 = new CallbackInfoReturnable("trapdoorUsableAsLadder", true);
         this.handler$zba000$fabric_block_api_v1$allowTaggedBlocksForTrapdoorClimbing/* $VF was: handler$zba000$fabric-block-api-v1$allowTaggedBlocksForTrapdoorClimbing */(
            var1, var2, var4, var3
         );
         return var4.isCancelled()
            ? var4.getReturnValueZ()
            : var3.is(Blocks.LADDER) && var3.getValue(LadderBlock.FACING) == var2.getValue(TrapDoorBlock.FACING);
      } else {
         return false;
      }
   }

   protected void blockUsingItem(ServerLevel var1, LivingEntity var2, DamageSource var3, float var4) {
      var2.blockedByItem(this, var3, var4);
   }

   public DamageSource getLastDamageSource() {
      if (this.level().getGameTime() - this.lastDamageStamp > 40L) {
         this.lastDamageSource = null;
      }

      return this.lastDamageSource;
   }

   protected SoundEvent getHurtSound(DamageSource var1) {
      return SoundEvents.GENERIC_HURT;
   }

   public float getVoicePitch() {
      return this.isBaby()
         ? (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.5F
         : (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F;
   }

   public void stopUsingItem() {
      if (!this.level().isClientSide()) {
         boolean var1 = this.isUsingItem();
         this.recentKineticEnemies = null;
         this.setLivingEntityFlag(1, false);
         if (var1) {
            this.useItem.causeUseVibration(this, GameEvent.ITEM_INTERACT_FINISH);
         }
      }

      this.useItem = ItemStack.EMPTY;
      this.useItemRemaining = 0;
   }

   public CombatTracker getCombatTracker() {
      return this.combatTracker;
   }

   protected float getKnockback(Entity var1, DamageSource var2) {
      float var3 = (float)this.getAttributeValue(Attributes.ATTACK_KNOCKBACK);
      return this.level() instanceof ServerLevel var4 ? EnchantmentHelper.modifyKnockback(var4, this.getWeaponItem(), var1, var2, var3) / 2.0F : var3 / 2.0F;
   }

   public ItemStack getItemBlockingWith() {
      if (!this.isUsingItem()) {
         return null;
      }

      BlocksAttacks var1 = (BlocksAttacks)this.useItem.get(DataComponents.BLOCKS_ATTACKS);
      if (var1 != null) {
         int var2 = this.useItem.getItem().getUseDuration(this.useItem, this) - this.useItemRemaining;
         if (var2 >= var1.blockDelayTicks()) {
            return this.useItem;
         }
      }

      return null;
   }

   public boolean wasExperienceConsumed() {
      return this.skipDropExperience;
   }

   public void indicateDamage(double var1, double var3) {
   }

   protected void blockedByItem(LivingEntity var1, DamageSource var2, float var3) {
      var1.knockback(0.5, var1.getX() - this.getX(), var1.getZ() - this.getZ(), var2, var3);
   }

   protected void handleKillingBlow() {
      this.dead = true;
   }

   public void postPiercingAttack() {
      if (this.level() instanceof ServerLevel var1) {
         EnchantmentHelper.doPostPiercingAttackEffects(var1, this);
      }
   }

   public boolean onClimbable() {
      if (this.isSpectator()) {
         return false;
      } else {
         BlockPos var1 = this.blockPosition();
         BlockState var2 = this.getInBlockState();
         if (this.isFallFlying() && var2.is(BlockTags.CAN_GLIDE_THROUGH)) {
            return false;
         } else if (var2.is(BlockTags.CLIMBABLE)) {
            this.lastClimbablePos = Optional.of(var1);
            return true;
         } else if (var2.getBlock() instanceof TrapDoorBlock && this.trapdoorUsableAsLadder(var1, var2)) {
            this.lastClimbablePos = Optional.of(var1);
            return true;
         } else {
            return false;
         }
      }
   }

   protected void dropCustomDeathLoot(ServerLevel var1, DamageSource var2, boolean var3) {
   }

   public void spawnItemParticles(ItemStack var1, int var2) {
      if (!var1.isEmpty()) {
         ItemParticleOption var3 = new ItemParticleOption(ParticleTypes.ITEM, ItemStackTemplate.fromNonEmptyStack(var1));

         for (int var4 = 0; var4 < var2; var4++) {
            Vec3 var5 = new Vec3((this.random.nextFloat() - 0.5) * 0.1, this.random.nextFloat() * 0.1 + 0.1, 0.0);
            var5 = var5.xRot(-this.getXRot() * (float) (Math.PI / 180.0));
            var5 = var5.yRot(-this.getYRot() * (float) (Math.PI / 180.0));
            double var6 = -this.random.nextFloat() * 0.6 - 0.3;
            Vec3 var8 = new Vec3((this.random.nextFloat() - 0.5) * 0.3, var6, 0.6);
            var8 = var8.xRot(-this.getXRot() * (float) (Math.PI / 180.0));
            var8 = var8.yRot(-this.getYRot() * (float) (Math.PI / 180.0));
            var8 = var8.add(this.getX(), this.getEyeY(), this.getZ());
            this.level().addParticle(var3, var8.x, var8.y, var8.z, var5.x, var5.y + 0.05, var5.z);
         }
      }
   }

   protected void dropFromShearingLootTable(ServerLevel var1, ResourceKey<LootTable> var2, ItemInstance var3, BiConsumer<ServerLevel, ItemStack> var4) {
      this.dropFromLootTable(
         var1,
         var2,
         var2x -> var2x.withParameter(LootContextParams.ORIGIN, this.position())
            .withParameter(LootContextParams.THIS_ENTITY, this)
            .withParameter(LootContextParams.TOOL, var3)
            .create(LootContextParamSets.SHEARING),
         var4
      );
   }

   protected void dropAllDeathLoot(ServerLevel var1, DamageSource var2) {
      boolean var3 = this.lastHurtByPlayerMemoryTime > 0;
      if (this.shouldDropLoot(var1)) {
         this.dropFromLootTable(var1, var2, var3);
         this.dropCustomDeathLoot(var1, var2, var3);
      }

      this.dropEquipment(var1);
      this.dropExperience(var1, var2.getEntity());
   }

   public long getLootTableSeed() {
      return 0L;
   }

   public final int getArrowCount() {
      return (Integer)this.entityData.get(DATA_ARROW_COUNT_ID);
   }

   public final void setArrowCount(int var1) {
      this.entityData.set(DATA_ARROW_COUNT_ID, var1);
   }

   public boolean isInPostImpulseGraceTime() {
      return this.currentImpulseContextResetGraceTime > 0;
   }

   public final int getStingerCount() {
      return (Integer)this.entityData.get(DATA_STINGER_COUNT_ID);
   }

   public int getArmorValue() {
      return Mth.floor(this.getAttributeValue(Attributes.ARMOR));
   }

   private int getCurrentSwingDuration() {
      InteractionHand var1 = this.swingingArm != null ? this.swingingArm : InteractionHand.MAIN_HAND;
      ItemStack var2 = this.getItemInHand(var1);
      int var3 = var2.getSwingAnimation().duration();
      if (net.minecraft.world.effect.MobEffectUtil.hasDigSpeed(this)) {
         int var11 = var3 - (1 + net.minecraft.world.effect.MobEffectUtil.getDigSpeedAmplification(this));
         uC var13 = _P.H(uC.class);
         UP var15 = _P.H(UP.class);
         InteractionHand var17 = this.swingingArm != null ? this.swingingArm : InteractionHand.MAIN_HAND;
         ItemStack var19 = this.getItemInHand(var17);
         OM var21 = _P.q();
         return (var13 == null || !var13.L()) && var15 != null && var15.L() && var15.C(new zd(var19)) && var21 != null ? (int)(var11 * var21.X().L()) : var11;
      } else if (this.hasEffect(MobEffects.MINING_FATIGUE)) {
         int var10 = var3 + (1 + this.getEffect(MobEffects.MINING_FATIGUE).getAmplifier()) * 2;
         uC var12 = _P.H(uC.class);
         UP var14 = _P.H(UP.class);
         InteractionHand var16 = this.swingingArm != null ? this.swingingArm : InteractionHand.MAIN_HAND;
         ItemStack var18 = this.getItemInHand(var16);
         OM var20 = _P.q();
         return (var12 == null || !var12.L()) && var14 != null && var14.L() && var14.C(new zd(var18)) && var20 != null ? (int)(var10 * var20.X().L()) : var10;
      } else {
         int var4 = var3;
         uC var5 = _P.H(uC.class);
         UP var6 = _P.H(UP.class);
         InteractionHand var7 = this.swingingArm != null ? this.swingingArm : InteractionHand.MAIN_HAND;
         ItemStack var8 = this.getItemInHand(var7);
         OM var9 = _P.q();
         return (var5 == null || !var5.L()) && var6 != null && var6.L() && var6.C(new zd(var8)) && var9 != null ? (int)(var4 * var9.X().L()) : var4;
      }
   }

   protected int calculateFallDamage(double var1, float var3) {
      if (this.is(EntityTypeTags.FALL_DAMAGE_IMMUNE)) {
         return 0;
      }

      double var4 = this.calculateFallPower(var1);
      return Mth.floor(var4 * var3 * this.getAttributeValue(Attributes.FALL_DAMAGE_MULTIPLIER));
   }

   public final void setStingerCount(int var1) {
      this.entityData.set(DATA_STINGER_COUNT_ID, var1);
   }

   public void applyPostImpulseGraceTime(int var1) {
      this.currentImpulseContextResetGraceTime = Math.max(this.currentImpulseContextResetGraceTime, var1);
   }

   public boolean isLookingAtMe(LivingEntity var1, double var2, boolean var4, boolean var5, double... var6) {
      Vec3 var7 = var1.getViewVector(1.0F).normalize();

      for (double var11 : var6) {
         Vec3 var13 = new Vec3(this.getX() - var1.getX(), var11 - var1.getEyeY(), this.getZ() - var1.getZ());
         double var14 = var13.length();
         var13 = var13.normalize();
         double var16 = var7.dot(var13);
         if (var16 > 1.0 - var2 / (var4 ? var14 : 1.0)
            && var1.hasLineOfSight(
               this,
               var5 ? net.minecraft.world.level.ClipContext.Block.VISUAL : net.minecraft.world.level.ClipContext.Block.COLLIDER,
               net.minecraft.world.level.ClipContext.Fluid.NONE,
               var11
            )) {
            return true;
         }
      }

      return false;
   }

   public boolean hasLineOfSight(Entity var1, net.minecraft.world.level.ClipContext.Block var2, net.minecraft.world.level.ClipContext.Fluid var3, double var4) {
      if (var1.level() != this.level()) {
         return false;
      }

      Vec3 var6 = new Vec3(this.getX(), this.getEyeY(), this.getZ());
      Vec3 var7 = new Vec3(var1.getX(), var4, var1.getZ());
      return var7.distanceTo(var6) > 128.0
         ? false
         : this.level().clip(new ClipContext(var6, var7, var2, var3, this)).getType() == net.minecraft.world.phys.HitResult.Type.MISS;
   }

   public boolean hasLineOfSight(Entity var1) {
      return this.hasLineOfSight(var1, net.minecraft.world.level.ClipContext.Block.COLLIDER, net.minecraft.world.level.ClipContext.Fluid.NONE, var1.getEyeY());
   }

   protected final int getComfortableFallDistance(float var1) {
      return Mth.floor(var1 + 3.0F);
   }

   protected void playBlockFallSound() {
      if (!this.isSilent()) {
         int var1 = Mth.floor(this.getX());
         int var2 = Mth.floor(this.getY() - 0.2F);
         int var3 = Mth.floor(this.getZ());
         BlockState var4 = this.level().getBlockState(new BlockPos(var1, var2, var3));
         if (!var4.isAir()) {
            SoundType var5 = var4.getSoundType();
            this.playSound(var5.getFallSound(), var5.getVolume() * 0.5F, var5.getPitch() * 0.75F);
         }
      }
   }

   public void resetCurrentImpulseContext() {
      this.currentImpulseContextResetGraceTime = 0;
      this.currentImpulseImpactPos = null;
   }

   protected void doHurtEquipment(DamageSource var1, float var2, EquipmentSlot... var3) {
      if (!(var2 <= 0.0F)) {
         int var4 = (int)Math.max(1.0F, var2 / 4.0F);

         for (EquipmentSlot var8 : var3) {
            ItemStack var9 = this.getItemBySlot(var8);
            Equippable var10 = (Equippable)var9.get(DataComponents.EQUIPPABLE);
            if (var10 != null && var10.damageOnHurt() && var9.isDamageableItem() && var9.canBeHurtBy(var1)) {
               var9.hurtAndBreak(var4, this, var8);
            }
         }
      }
   }

   protected float getDamageAfterArmorAbsorb(DamageSource var1, float var2) {
      if (!var1.is(DamageTypeTags.BYPASSES_ARMOR)) {
         this.hurtArmor(var1, var2);
         var2 = CombatRules.getDamageAfterAbsorb(this, var2, var1, this.getArmorValue(), (float)this.getAttributeValue(Attributes.ARMOR_TOUGHNESS));
      }

      return var2;
   }

   protected float getDamageAfterMagicAbsorb(DamageSource var1, float var2) {
      if (var1.is(DamageTypeTags.BYPASSES_EFFECTS)) {
         return var2;
      }

      if (this.hasEffect(MobEffects.RESISTANCE) && !var1.is(DamageTypeTags.BYPASSES_RESISTANCE)) {
         int var3 = (this.getEffect(MobEffects.RESISTANCE).getAmplifier() + 1) * 5;
         int var4 = 25 - var3;
         float var5 = var2 * var4;
         float var6 = var2;
         var2 = Math.max(var5 / 25.0F, 0.0F);
         float var7 = var6 - var2;
         if (var7 > 0.0F && var7 < 3.4028235E37F) {
            if (this instanceof ServerPlayer var8) {
               var8.awardStat(Stats.DAMAGE_RESISTED, Math.round(var7 * 10.0F));
            } else if (var1.getEntity() instanceof ServerPlayer) {
               ((ServerPlayer)var1.getEntity()).awardStat(Stats.DAMAGE_DEALT_RESISTED, Math.round(var7 * 10.0F));
            }
         }
      }

      if (var2 <= 0.0F) {
         return 0.0F;
      }

      if (var1.is(DamageTypeTags.BYPASSES_ENCHANTMENTS)) {
         return var2;
      }

      float var10;
      if (this.level() instanceof ServerLevel var11) {
         var10 = EnchantmentHelper.getDamageProtection(var11, this, var1);
      } else {
         var10 = 0.0F;
      }

      if (var10 > 0.0F) {
         var2 = CombatRules.getDamageAfterMagicAbsorb(var2, var10);
      }

      return var2;
   }

   @Override
   public boolean hurtServer(ServerLevel var1, DamageSource var2, float var3) {
      if (this.isInvulnerableTo(var1, var2)) {
         return false;
      }

      if (this.isDeadOrDying()) {
         return false;
      }

      if (var2.is(DamageTypeTags.IS_FIRE) && this.hasEffect(MobEffects.FIRE_RESISTANCE)) {
         return false;
      }

      CallbackInfoReturnable var12 = new CallbackInfoReturnable("hurtServer", true);
      this.handler$zeo000$fabric_entity_events_v1$beforeDamage/* $VF was: handler$zeo000$fabric-entity-events-v1$beforeDamage */(var1, var2, var3, var12);
      if (var12.isCancelled()) {
         return var12.getReturnValueZ();
      }

      if (this.isSleeping()) {
         this.stopSleeping();
      }

      this.noActionTime = 0;
      if (var3 < 0.0F) {
         var3 = 0.0F;
      }

      float var4 = var3;
      ItemStack var5 = this.getUseItem();
      float var6 = this.applyItemBlocking(var1, var2, var3);
      var3 -= var6;
      boolean var7 = var6 > 0.0F;
      if (var2.is(DamageTypeTags.IS_FREEZING) && this.is(EntityTypeTags.FREEZE_HURTS_EXTRA_TYPES)) {
         var3 *= 5.0F;
      }

      if (var2.is(DamageTypeTags.DAMAGES_HELMET) && !this.getItemBySlot(EquipmentSlot.HEAD).isEmpty()) {
         this.hurtHelmet(var2, var3);
         var3 *= 0.75F;
      }

      if (Float.isNaN(var3) || Float.isInfinite(var3)) {
         var3 = Float.MAX_VALUE;
      }

      boolean var8 = true;
      if (this.invulnerableTime > 10.0F && !var2.is(DamageTypeTags.BYPASSES_COOLDOWN)) {
         if (var3 <= this.lastHurt) {
            return false;
         }

         this.actuallyHurt(var1, var2, var3 - this.lastHurt);
         this.lastHurt = var3;
         var8 = false;
      } else {
         this.lastHurt = var3;
         this.invulnerableTime = 20;
         this.actuallyHurt(var1, var2, var3);
         this.hurtDuration = 10;
         this.hurtTime = this.hurtDuration;
      }

      this.resolveMobResponsibleForDamage(var2);
      this.resolvePlayerResponsibleForDamage(var2);
      if (var8) {
         BlocksAttacks var9 = (BlocksAttacks)var5.get(DataComponents.BLOCKS_ATTACKS);
         if (var7 && var9 != null) {
            var9.onBlocked(var1, this);
         } else {
            var1.broadcastDamageEvent(this, var2);
         }

         if (!var2.is(DamageTypeTags.NO_IMPACT) && (!var7 || var3 > 0.0F)) {
            this.markHurt();
         }

         if (!var2.is(DamageTypeTags.NO_KNOCKBACK)) {
            this.dealDefaultKnockback(var2, var3, var7);
         }
      }

      LivingEntity var13 = this;
      if (this.redirect$zeo000$fabric_entity_events_v1$beforeEntityKilled/* $VF was: redirect$zeo000$fabric-entity-events-v1$beforeEntityKilled */(
         var13, var1, var2, var3
      )) {
         if (!this.checkTotemDeathProtection(var2)) {
            if (var8) {
               this.makeSound(this.getDeathSound());
               this.playSecondaryHurtSound(var2);
            }

            this.die(var2);
         }
      } else if (var8) {
         this.playHurtSound(var2);
         this.playSecondaryHurtSound(var2);
      }

      boolean var15 = !var7 || var3 > 0.0F;
      if (var15) {
         this.lastDamageSource = var2;
         this.lastDamageStamp = this.level().getGameTime();

         for (MobEffectInstance var11 : this.getActiveEffects()) {
            var11.onMobHurt(var1, this, var2, var3);
         }
      }

      if (this instanceof ServerPlayer var16) {
         CriteriaTriggers.ENTITY_HURT_PLAYER.trigger(var16, var2, var4, var3, var7);
         if (var6 > 0.0F && var6 < 3.4028235E37F) {
            var16.awardStat(Stats.DAMAGE_BLOCKED_BY_SHIELD, Math.round(var6 * 10.0F));
         }
      }

      if (var2.getEntity() instanceof ServerPlayer var17) {
         CriteriaTriggers.PLAYER_HURT_ENTITY.trigger(var17, this, var2, var4, var3, var7);
      }

      this.handler$zeo000$fabric_entity_events_v1$afterDamage/* $VF was: handler$zeo000$fabric-entity-events-v1$afterDamage */(
         var1, var2, var3, null, var4, var7
      );
      return var15;
   }

   @Override
   public void baseTick() {
      this.oAttackAnim = this.attackAnim;
      if (this.firstTick) {
         this.getSleepingPos().ifPresent(this::setPosToBed);
      }

      if (this.level() instanceof ServerLevel var1) {
         EnchantmentHelper.tickEffects(var1, this);
      }

      super.baseTick();
      ProfilerFiller var8 = Profiler.get();
      var8.push("livingEntityBaseTick");
      if (this.isAlive() && this.level() instanceof ServerLevel var9) {
         boolean var11 = this instanceof Player;
         if (this.isInWall()) {
            this.hurtServer(var9, this.damageSources().inWall(), 1.0F);
         } else if (var11 && !var9.getWorldBorder().isWithinBounds(this.getBoundingBox())) {
            double var4 = var9.getWorldBorder().getDistanceToBorder(this) + var9.getWorldBorder().getSafeZone();
            if (var4 < 0.0) {
               double var6 = var9.getWorldBorder().getDamagePerBlock();
               if (var6 > 0.0) {
                  this.hurtServer(var9, this.damageSources().outOfBorder(), Math.max(1, Mth.floor(-var4 * var6)));
               }
            }
         }

         if (this.modifyExpressionValue$zcc000$fabric_content_registries_v0$customFluidDrowning/* $VF was: modifyExpressionValue$zcc000$fabric-content-registries-v0$customFluidDrowning */(
               this.isEyeInFluid(FluidTags.WATER)
            )
            && !var9.getBlockState(BlockPos.containing(this.getX(), this.getEyeY(), this.getZ())).is(Blocks.BUBBLE_COLUMN)) {
            boolean var12 = !this.canBreatheUnderwater()
               && !net.minecraft.world.effect.MobEffectUtil.hasWaterBreathing(this)
               && (!var11 || !((Player)this).getAbilities().invulnerable);
            if (var12) {
               this.setAirSupply(this.decreaseAirSupply(this.getAirSupply()));
               if (this.shouldTakeDrowningDamage()) {
                  this.setAirSupply(0);
                  var9.broadcastEntityEvent(this, (byte)67);
                  this.hurtServer(var9, this.damageSources().drown(), 2.0F);
               }
            } else if (this.getAirSupply() < this.getMaxAirSupply() && net.minecraft.world.effect.MobEffectUtil.shouldEffectsRefillAirsupply(this)) {
               this.setAirSupply(this.increaseAirSupply(this.getAirSupply()));
            }

            if (this.isPassenger() && this.getVehicle() != null && this.getVehicle().dismountsUnderwater()) {
               this.stopRiding();
            }
         } else if (this.getAirSupply() < this.getMaxAirSupply()) {
            this.setAirSupply(this.increaseAirSupply(this.getAirSupply()));
         }

         BlockPos var13 = this.blockPosition();
         if (!Objects.equal(this.lastPos, var13)) {
            this.lastPos = var13;
            this.onChangedBlock(var9, var13);
         }
      }

      if (this.hurtTime > 0) {
         this.hurtTime--;
      }

      if (this.invulnerableTime > 0 && !(this instanceof ServerPlayer)) {
         this.invulnerableTime--;
      }

      if (this.isDeadOrDying() && this.level().shouldTickDeath(this)) {
         this.tickDeath();
      }

      if (this.lastHurtByPlayerMemoryTime > 0) {
         this.lastHurtByPlayerMemoryTime--;
      } else {
         this.lastHurtByPlayer = null;
      }

      if (this.lastHurtMob != null && !this.lastHurtMob.isAlive()) {
         this.lastHurtMob = null;
      }

      LivingEntity var10 = this.getLastHurtByMob();
      if (var10 != null) {
         if (!var10.isAlive()) {
            this.setLastHurtByMob(null);
         } else if (this.tickCount - this.lastHurtByMobTimestamp > 100) {
            this.setLastHurtByMob(null);
         }
      }

      this.tickEffects();
      this.yHeadRotO = this.yHeadRot;
      this.yBodyRotO = this.yBodyRot;
      this.yRotO = this.getYRot();
      this.xRotO = this.getXRot();
      var8.pop();
   }

   @Override
   protected float getAirDrag() {
      return computeModifiedFriction(this.omnidirectionalAirMover() ? 0.91F : 0.98F, (float)this.getAttributeValue(Attributes.AIR_DRAG_MODIFIER));
   }

   @Override
   public void stopRiding() {
      Entity var1 = this.getVehicle();
      super.stopRiding();
      if (var1 != null && var1 != this.getVehicle() && !this.level().isClientSide()) {
         this.dismountVehicle(var1);
      }
   }

   @Override
   public boolean isPushable() {
      return this.isAlive() && !this.isSpectator() && !this.onClimbable();
   }

   @Override
   public float maxUpStep() {
      float var1 = (float)this.getAttributeValue(Attributes.STEP_HEIGHT);
      return this.getControllingPassenger() instanceof Player ? Math.max(var1, 1.0F) : var1;
   }

   public abstract HumanoidArm getMainArm();

   @Override
   public boolean isInWall() {
      return !this.isSleeping() && super.isInWall();
   }

   public boolean isBaby() {
      return false;
   }

   @Override
   public void lerpHeadTo(float var1, int var2) {
      this.lerpYHeadRot = var1;
      this.lerpHeadSteps = var2;
   }

   @Override
   public boolean isPickable() {
      return !this.isRemoved();
   }

   @Override
   public void rideTick() {
      super.rideTick();
      this.resetFallDistance();
   }

   @Override
   public boolean canFreeze() {
      if (this.isSpectator()) {
         return false;
      }

      for (EquipmentSlot var2 : EquipmentSlotGroup.ARMOR) {
         if (this.getItemBySlot(var2).is(ItemTags.FREEZE_IMMUNE_WEARABLES)) {
            return false;
         }
      }

      return super.canFreeze();
   }

   @Override
   public void onRemoval(RemovalReason var1) {
      super.onRemoval(var1);
      if (this.level() instanceof ServerLevel var2) {
         var2.getWaypointManager().untrackWaypoint(this);
      }
   }

   public void knockback(double var1, double var3, double var5, DamageSource var7, float var8, boolean var9) {
      var1 *= 1.0 - this.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE);
      if (!(var1 <= 0.0)) {
         this.needsSync = true;
         Vec3 var10 = this.getDeltaMovement();

         while (var3 * var3 + var5 * var5 < 1.0E-5F) {
            var3 = (this.random.nextDouble() - this.random.nextDouble()) * 0.01;
            var5 = (this.random.nextDouble() - this.random.nextDouble()) * 0.01;
         }

         Vec3 var11 = new Vec3(var3, 0.0, var5).normalize().scale(var1);
         this.setDeltaMovement(var10.x / 2.0 - var11.x, this.onGround() ? Math.min(0.4, var10.y / 2.0 + var1) : var10.y, var10.z / 2.0 - var11.z);
      }
   }

   public void knockback(double var1, double var3, double var5, DamageSource var7, float var8) {
      this.knockback(var1, var3, var5, var7, var8, false);
   }

   public boolean isSleeping() {
      return this.getSleepingPos().isPresent();
   }

   protected void onChangedBlock(ServerLevel var1, BlockPos var2) {
      EnchantmentHelper.runLocationChangedEffects(var1, this);
   }

   private boolean modifyExpressionValue$zcc000$fabric_content_registries_v0$customFluidDrowning/* $VF was: modifyExpressionValue$zcc000$fabric-content-registries-v0$customFluidDrowning */(
      boolean var1
   ) {
      if (var1) {
         return true;
      }

      for (TagKey var3 : this.fabric_api$getTouchedCustomFluids()) {
         boolean var4 = this.isEyeInFluid(var3);
         if (var4 && EntityFluidInteractionRegistryImpl.getFluidBehavior(var3).canDrownInFluid(var3, this)) {
            return true;
         }
      }

      return false;
   }

   private boolean modifyExpressionValue$zcc000$fabric_content_registries_v0$fixDoubleUpdateForCustomFluids/* $VF was: modifyExpressionValue$zcc000$fabric-content-registries-v0$fixDoubleUpdateForCustomFluids */(
      boolean var1
   ) {
      return var1 ? true : !this.fabric_api$getTouchedCustomFluids().isEmpty();
   }

   private BlockParticleOption modifyExpressionValue$zlo000$fabric_particles_v1$modifyBlockStateParticleOption/* $VF was: modifyExpressionValue$zlo000$fabric-particles-v1$modifyBlockStateParticleOption */(
      BlockParticleOption var1, double var2, boolean var4, BlockState var5, BlockPos var6
   ) {
      ((BlockParticleOptionExtension)var1).fabric_setBlockPos(var6);
      return var1;
   }

   public void onEquippedItemBroken(Item var1, EquipmentSlot var2) {
      this.level().broadcastEntityEvent(this, entityEventForEquipmentBreak(var2));
      this.stopLocationBasedEffects(this.getItemBySlot(var2), var2, this.attributes);
   }

   public DamageSource createDamageSource() {
      return this.damageSources().mobAttack(this);
   }

   public InteractionHand getUsedItemHand() {
      return (this.entityData.get(DATA_LIVING_ENTITY_FLAGS) & 2) > 0 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
   }

   protected void resolveMobResponsibleForDamage(DamageSource var1) {
      if (var1.getEntity() instanceof LivingEntity var2
         && !var1.is(DamageTypeTags.NO_ANGER)
         && (!var1.is(DamageTypes.WIND_CHARGE) || !this.is(EntityTypeTags.NO_ANGER_FROM_WIND_CHARGE))) {
         this.setLastHurtByMob(var2);
      }
   }

   public Map<Enchantment, Set<EnchantmentLocationBasedEffect>> activeLocationDependentEnchantments(EquipmentSlot var1) {
      return (Map<Enchantment, Set<EnchantmentLocationBasedEffect>>)this.activeLocationDependentEnchantments
         .computeIfAbsent(var1, var0 -> new Reference2ObjectArrayMap());
   }

   protected void internalSetAbsorptionAmount(float var1) {
      this.absorptionAmount = var1;
   }

   public boolean dropFromEntityInteractLootTable(
      ServerLevel var1, ResourceKey<LootTable> var2, Entity var3, ItemInstance var4, BiConsumer<ServerLevel, ItemStack> var5
   ) {
      return this.dropFromLootTable(
         var1,
         var2,
         var3x -> var3x.withParameter(LootContextParams.TARGET_ENTITY, this)
            .withOptionalParameter(LootContextParams.INTERACTING_ENTITY, var3)
            .withParameter(LootContextParams.TOOL, var4)
            .create(LootContextParamSets.ENTITY_INTERACT),
         var5
      );
   }

   protected Player resolvePlayerResponsibleForDamage(DamageSource var1) {
      Entity var2 = var1.getEntity();
      if (var2 instanceof Player var3) {
         this.setLastHurtByPlayer(var3, 100);
      } else if (var2 instanceof Wolf var4 && var4.isTame()) {
         if (var4.getOwnerReference() != null) {
            this.setLastHurtByPlayer(var4.getOwnerReference().getUUID(), 100);
         } else {
            this.lastHurtByPlayer = null;
            this.lastHurtByPlayerMemoryTime = 0;
         }
      }

      return EntityReference.getPlayer(this.lastHurtByPlayer, this.level());
   }

   private void updateSynchronizedMobEffectParticles() {
      List var1 = this.activeEffects.values().stream().filter(MobEffectInstance::isVisible).map(MobEffectInstance::getParticleOptions).toList();
      this.entityData.set(DATA_EFFECT_PARTICLES, var1);
      this.entityData.set(DATA_EFFECT_AMBIENCE_ID, areAllEffectsAmbient(this.activeEffects.values()));
   }

   public Vec3 getFluidFallingAdjustedMovement(double var1, boolean var3, Vec3 var4) {
      if (var1 != 0.0 && !this.isSprinting()) {
         double var5;
         if (var3 && Math.abs(var4.y - 0.005) >= 0.003 && Math.abs(var4.y - var1 / 16.0) < 0.003) {
            var5 = -0.003;
         } else {
            var5 = var4.y - var1 / 16.0;
         }

         return new Vec3(var4.x, var5, var4.z);
      } else {
         return var4;
      }
   }

   public void setIgnoreFallDamageFromCurrentImpulse(boolean var1, Vec3 var2) {
      if (var1) {
         this.applyPostImpulseGraceTime(40);
         this.currentImpulseImpactPos = var2;
      } else {
         this.currentImpulseContextResetGraceTime = 0;
      }
   }

   public boolean isSuppressingSlidingDownLadder() {
      return this.isShiftKeyDown();
   }

   private boolean canBeAffected$mixinextras$wrapped$443(MobEffectInstance var1) {
      if (this.is(EntityTypeTags.IMMUNE_TO_INFESTED)) {
         return !var1.is(MobEffects.INFESTED);
      } else if (this.is(EntityTypeTags.IMMUNE_TO_OOZING)) {
         return !var1.is(MobEffects.OOZING);
      } else {
         return !this.is(EntityTypeTags.IGNORES_POISON_AND_REGEN) ? true : !var1.is(MobEffects.REGENERATION) && !var1.is(MobEffects.POISON);
      }
   }

   public boolean isIgnoringFallDamageFromCurrentImpulse() {
      return this.currentImpulseImpactPos != null;
   }

   protected boolean wouldNotSuffocateAtTargetPose(Pose var1) {
      AABB var2 = this.getDimensions(var1).makeBoundingBox(this.position());
      return this.level().noBlockCollision(this, var2);
   }

   public void tryResetCurrentImpulseContext() {
      if (this.currentImpulseContextResetGraceTime == 0) {
         this.resetCurrentImpulseContext();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static byte entityEventForEquipmentBreak(EquipmentSlot var0) {
      return switch (1.$SwitchMap$net$minecraft$world$entity$EquipmentSlot[var0.ordinal()]) {
         case 1 -> 47;
         case 2 -> 48;
         case 3 -> 49;
         case 4 -> 50;
         case 5 -> 52;
         case 6 -> 51;
         case 7 -> 65;
         case 8 -> 68;
         default -> throw new MatchException(null, null);
      };
   }

   @VisibleForTesting
   public int getLastHurtByPlayerMemoryTime() {
      return this.lastHurtByPlayerMemoryTime;
   }

   public float getTicksSinceLastKineticHitFeedback(float var1) {
      return this.lastKineticHitFeedbackTime < 0L ? 0.0F : (float)(this.level().getGameTime() - this.lastKineticHitFeedbackTime) + var1;
   }

   private boolean removeEffect$mixinextras$wrapped$445(Holder var1) {
      this.handler$zff000$fabric_entity_events_v1$beforeRemoveEffect/* $VF was: handler$zff000$fabric-entity-events-v1$beforeRemoveEffect */(var1, null);
      MobEffectInstance var2 = this.removeEffectNoUpdate(var1);
      if (var2 != null) {
         this.onEffectsRemoved(List.of(var2));
         return true;
      } else {
         return false;
      }
   }

   public float getSecondsToDisableBlocking() {
      ItemStack var1 = this.getWeaponItem();
      Weapon var2 = (Weapon)var1.get(DataComponents.WEAPON);
      return var2 != null && var1 == this.getActiveItem() ? var2.disableBlockingForSeconds() : 0.0F;
   }

   private Vec3 handleRelativeFrictionAndCalculateMovement(Vec3 var1, float var2) {
      this.moveRelative(this.getFrictionInfluencedSpeed(var2), var1);
      this.setDeltaMovement(this.handleOnClimbable(this.getDeltaMovement()));
      this.move(MoverType.SELF, this.getDeltaMovement());
      Vec3 var3 = this.getDeltaMovement();
      if ((this.horizontalCollision || this.jumping) && (this.onClimbable() || this.wasInPowderSnow && PowderSnowBlock.canEntityWalkOnPowderSnow(this))) {
         var3 = new Vec3(var3.x, 0.2, var3.z);
      }

      return var3;
   }

   protected float getMaxHeadRotationRelativeToBody() {
      return 50.0F;
   }
}
