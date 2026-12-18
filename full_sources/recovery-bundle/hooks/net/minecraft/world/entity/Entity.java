package net.minecraft.world.entity;

import a.J7;
import a.JB;
import a.JG;
import a.Li;
import a.P2;
import a.V3;
import a._P;
import a.su;
import a.u9;
import a.uE;
import a.uH;
import a.uM;
import a.ud;
import b.b;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.llamalad7.mixinextras.sugar.impl.ref.generated.LocalRefImpl;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.doubles.DoubleListIterator;
import it.unimi.dsi.fastutil.floats.FloatArraySet;
import it.unimi.dsi.fastutil.floats.FloatArrays;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget.OnAttachedSet;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityLevelChangeEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityLevelChangeEvents.AfterEntityChange;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.permission.v1.PermissionContext;
import net.fabricmc.fabric.api.registry.fluid.FluidBehavior;
import net.fabricmc.fabric.impl.attachment.AttachmentSerializingImpl;
import net.fabricmc.fabric.impl.attachment.AttachmentTypeImpl;
import net.fabricmc.fabric.impl.attachment.DataAccessorHandler;
import net.fabricmc.fabric.impl.attachment.sync.AttachmentChange;
import net.fabricmc.fabric.impl.attachment.sync.AttachmentSync;
import net.fabricmc.fabric.impl.attachment.sync.AttachmentTargetInfo;
import net.fabricmc.fabric.impl.attachment.sync.AttachmentTargetInfo.EntityTarget;
import net.fabricmc.fabric.impl.content.registry.fluid.EntityFluidInteractionRegistryImpl;
import net.fabricmc.fabric.impl.debug.EntityDebugSubscriptionRegistryImpl;
import net.fabricmc.fabric.impl.particle.BlockParticleOptionExtension;
import net.fabricmc.fabric.impl.permission.EntityPermissionContext;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.EntityAnchorArgument.Anchor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.SectionPos;
import net.minecraft.core.TypedInstance;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.HoverEvent.EntityTooltipInfo;
import net.minecraft.network.chat.HoverEvent.ShowEntity;
import net.minecraft.network.chat.numbers.StyledFormat;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;
import net.minecraft.network.protocol.game.VecDeltaCodec;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SyncedDataHolder;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.SynchedEntityData.Builder;
import net.minecraft.network.syncher.SynchedEntityData.DataValue;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.TicketType;
import net.minecraft.server.permissions.PermissionSet;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.util.BlockUtil.FoundRectangle;
import net.minecraft.util.ProblemReporter.PathElement;
import net.minecraft.util.ProblemReporter.ScopedCollector;
import net.minecraft.util.debug.DebugEntityBlockIntersection;
import net.minecraft.util.debug.DebugSubscriptions;
import net.minecraft.util.debug.DebugValueSource;
import net.minecraft.util.debug.DebugValueSource.Registration;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.Nameable;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.entity.Entity.1;
import net.minecraft.world.entity.Entity.EntityPathElement;
import net.minecraft.world.entity.Entity.MoveFunction;
import net.minecraft.world.entity.Entity.Movement;
import net.minecraft.world.entity.Entity.MovementEmission;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.InsideBlockEffectApplier.StepBasedCollector;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.HoneyBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Portal;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.entity.EntityAccess;
import net.minecraft.world.level.entity.EntityInLevelCallback;
import net.minecraft.world.level.gameevent.DynamicGameEventListener;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.GameEvent.Context;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.portal.PortalShape;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.level.storage.ValueOutput.ValueOutputList;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.ReadOnlyScoreInfo;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.Team;
import net.minecraft.world.scores.TeamColor;
import net.minecraft.world.waypoints.WaypointTransmitter;
import org.jetbrains.annotations.Contract;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public abstract class Entity
   implements Nameable,
   EntityAccess,
   ScoreHolder,
   SyncedDataHolder,
   DataComponentGetter,
   ItemOwner,
   SlotProvider,
   DebugValueSource,
   TypedInstance<EntityType<?>>,
   ,
   ,
   ,
   ,
   ,
   ,
   ,
    {
   private static final Logger LOGGER = LogUtils.getLogger();
   public static final String TAG_ID = "id";
   public static final String TAG_UUID = "UUID";
   public static final String TAG_PASSENGERS = "Passengers";
   public static final String TAG_DATA = "data";
   public static final String TAG_POS = "Pos";
   public static final String TAG_MOTION = "Motion";
   public static final String TAG_ROTATION = "Rotation";
   public static final String TAG_PORTAL_COOLDOWN = "PortalCooldown";
   public static final String TAG_NO_GRAVITY = "NoGravity";
   public static final String TAG_AIR = "Air";
   public static final String TAG_ON_GROUND = "OnGround";
   public static final String TAG_FALL_DISTANCE = "fall_distance";
   public static final String TAG_FIRE = "Fire";
   public static final String TAG_SILENT = "Silent";
   public static final String TAG_GLOWING = "Glowing";
   public static final String TAG_INVULNERABLE = "Invulnerable";
   public static final String TAG_CUSTOM_NAME = "CustomName";
   public static final int INVALID_ENTITY_ID = 0;
   public static final int CONTENTS_SLOT_INDEX = 0;
   public static final int BOARDING_COOLDOWN = 60;
   public static final int TOTAL_AIR_SUPPLY = 300;
   public static final int MAX_ENTITY_TAG_COUNT = 1024;
   private static final Codec<List<String>> TAG_LIST_CODEC = Codec.STRING.sizeLimitedListOf(1024);
   public static final double DEFAULT_NAME_TAG_DISTANCE = 64.0;
   public static final double DEFAULT_BELOW_NAME_DISTANCE = 10.0;
   public static final double MAX_NAME_TAG_DISTANCE = 512.0;
   public static final float DELTA_AFFECTED_BY_BLOCKS_BELOW_0_2 = 0.2F;
   public static final double DELTA_AFFECTED_BY_BLOCKS_BELOW_0_5 = 0.500001;
   public static final double DELTA_AFFECTED_BY_BLOCKS_BELOW_1_0 = 0.999999;
   public static final int BASE_TICKS_REQUIRED_TO_FREEZE = 140;
   public static final int FREEZE_HURT_FREQUENCY = 40;
   public static final int BASE_SAFE_FALL_DISTANCE = 3;
   private static final AABB INITIAL_AABB = new AABB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
   private static final double WATER_FLOW_SCALE = 0.014;
   private static final double LAVA_FAST_FLOW_SCALE = 0.007;
   private static final double LAVA_SLOW_FLOW_SCALE = 0.0023333333333333335;
   private static final int MAX_BLOCK_ITERATIONS_ALONG_TRAVEL_PER_TICK = 16;
   private static final double MAX_MOVEMENT_RESETTING_TRACE_DISTANCE = 8.0;
   private static double viewScale = 1.0;
   private final EntityType<?> type;
   private boolean requiresPrecisePosition;
   public int id;
   public boolean blocksBuilding;
   private ImmutableList<Entity> passengers;
   protected int boardingCooldown;
   private Entity vehicle;
   private Level level;
   public double xo;
   public double yo;
   public double zo;
   private Vec3 position;
   private BlockPos blockPosition;
   private ChunkPos chunkPosition;
   private Vec3 deltaMovement;
   private float yRot;
   private float xRot;
   public float yRotO;
   public float xRotO;
   private AABB bb;
   private boolean onGround;
   public boolean horizontalCollision;
   public boolean verticalCollision;
   public boolean verticalCollisionBelow;
   public boolean minorHorizontalCollision;
   public boolean hurtMarked;
   public Vec3 stuckSpeedMultiplier;
   private RemovalReason removalReason;
   public static final float DEFAULT_BB_WIDTH = 0.6F;
   public static final float DEFAULT_BB_HEIGHT = 1.8F;
   public float moveDist;
   public float flyDist;
   public double fallDistance;
   private float nextStep;
   public double xOld;
   public double yOld;
   public double zOld;
   public boolean noPhysics;
   protected final RandomSource random;
   public int tickCount;
   private int remainingFireTicks;
   private final EntityFluidInteraction fluidInteraction;
   public boolean wasTouchingWater;
   public boolean wasEyeInWater;
   public int invulnerableTime;
   protected boolean firstTick;
   protected final SynchedEntityData entityData;
   public static EntityDataAccessor<Byte> DATA_SHARED_FLAGS_ID = SynchedEntityData.defineId(Entity.class, EntityDataSerializers.BYTE);
   protected static final int FLAG_ONFIRE = 0;
   private static final int FLAG_SHIFT_KEY_DOWN = 1;
   private static final int FLAG_SPRINTING = 3;
   private static final int FLAG_SWIMMING = 4;
   private static final int FLAG_INVISIBLE = 5;
   protected static final int FLAG_GLOWING = 6;
   protected static final int FLAG_FALL_FLYING = 7;
   private static final EntityDataAccessor<Integer> DATA_AIR_SUPPLY_ID = SynchedEntityData.defineId(Entity.class, EntityDataSerializers.INT);
   private static final EntityDataAccessor<Optional<Component>> DATA_CUSTOM_NAME = SynchedEntityData.defineId(
      Entity.class, EntityDataSerializers.OPTIONAL_COMPONENT
   );
   private static final EntityDataAccessor<Boolean> DATA_CUSTOM_NAME_VISIBLE = SynchedEntityData.defineId(Entity.class, EntityDataSerializers.BOOLEAN);
   private static final EntityDataAccessor<Boolean> DATA_SILENT = SynchedEntityData.defineId(Entity.class, EntityDataSerializers.BOOLEAN);
   private static final EntityDataAccessor<Boolean> DATA_NO_GRAVITY = SynchedEntityData.defineId(Entity.class, EntityDataSerializers.BOOLEAN);
   protected static final EntityDataAccessor<Pose> DATA_POSE = SynchedEntityData.defineId(Entity.class, EntityDataSerializers.POSE);
   private static final EntityDataAccessor<Integer> DATA_TICKS_FROZEN = SynchedEntityData.defineId(Entity.class, EntityDataSerializers.INT);
   private EntityInLevelCallback levelCallback;
   private final VecDeltaCodec packetPositionCodec;
   public boolean needsSync;
   public boolean syncPosition;
   public PortalProcessor portalProcess;
   private int portalCooldown;
   private boolean invulnerable;
   protected UUID uuid;
   protected String stringUUID;
   private boolean hasGlowingTag;
   private final Set<String> tags;
   private final double[] pistonDeltas;
   private long pistonDeltasGameTime;
   private EntityDimensions dimensions;
   private float eyeHeight;
   public boolean isInPowderSnow;
   public boolean wasInPowderSnow;
   public Optional<BlockPos> mainSupportingBlockPos;
   private boolean onGroundNoBlocks;
   private float crystalSoundIntensity;
   private int lastCrystalSoundPlayTick;
   private boolean hasVisualFire;
   private Vec3 lastKnownSpeed;
   private Vec3 lastKnownPosition;
   private BlockState inBlockState;
   public static final int MAX_MOVEMENTS_HANDELED_PER_TICK = 100;
   private final ArrayDeque<Movement> movementThisTick;
   private final List<Movement> finalMovementsThisTick;
   private final LongSet visitedBlocks;
   private final StepBasedCollector insideEffectCollector;
   private CustomData customData;
   private final Set wasTouchingCustomFluid = new HashSet();
   private IdentityHashMap dataAttachments = null;
   private IdentityHashMap syncedAttachments = null;
   private Set deferredSyncedAttachments = null;
   private IdentityHashMap attachedChangedListeners = null;
   private EntitySpawnReason fabric_spawnReason = null;
   private boolean fabric_isLoadedFromDisk = false;
   private PermissionContext context;

   public Component getName() {
      Component var1 = this.getCustomName();
      return var1 != null ? removeAction(var1) : this.getTypeName();
   }

   public Entity(EntityType<?> var1, Level var2) {
      this.id = 0;
      this.passengers = ImmutableList.of();
      this.deltaMovement = Vec3.ZERO;
      this.bb = INITIAL_AABB;
      this.stuckSpeedMultiplier = Vec3.ZERO;
      this.nextStep = 1.0F;
      this.random = RandomSource.create();
      Set var4 = Set.of(FluidTags.WATER, FluidTags.LAVA);
      this.fluidInteraction = new EntityFluidInteraction(
         this.modify$zca000$fabric_content_registries_v0$addCustomTags/* $VF was: modify$zca000$fabric-content-registries-v0$addCustomTags */(var4)
      );
      this.firstTick = true;
      this.levelCallback = EntityInLevelCallback.NULL;
      this.packetPositionCodec = new VecDeltaCodec();
      this.uuid = Mth.createInsecureUUID(this.random);
      this.stringUUID = this.uuid.toString();
      this.tags = Sets.newHashSet();
      this.pistonDeltas = new double[]{0.0, 0.0, 0.0};
      this.mainSupportingBlockPos = Optional.empty();
      this.onGroundNoBlocks = false;
      this.lastKnownSpeed = Vec3.ZERO;
      this.inBlockState = null;
      this.movementThisTick = new ArrayDeque<>(100);
      this.finalMovementsThisTick = new ObjectArrayList();
      this.visitedBlocks = new LongOpenHashSet();
      this.insideEffectCollector = new StepBasedCollector();
      this.customData = CustomData.EMPTY;
      this.type = var1;
      this.level = var2;
      this.id = var2.getNextEntityId();
      this.dimensions = var1.getDimensions();
      this.position = Vec3.ZERO;
      this.blockPosition = BlockPos.ZERO;
      this.chunkPosition = ChunkPos.ZERO;
      Builder var3 = new Builder(this);
      var3.define(DATA_SHARED_FLAGS_ID, (byte)0);
      var3.define(DATA_AIR_SUPPLY_ID, this.getMaxAirSupply());
      var3.define(DATA_CUSTOM_NAME_VISIBLE, false);
      var3.define(DATA_CUSTOM_NAME, Optional.empty());
      var3.define(DATA_SILENT, false);
      var3.define(DATA_NO_GRAVITY, false);
      var3.define(DATA_POSE, Pose.STANDING);
      var3.define(DATA_TICKS_FROZEN, 0);
      this.defineSynchedData(var3);
      this.entityData = var3.build();
      this.setPos(0.0, 0.0, 0.0);
      this.eyeHeight = this.dimensions.eyeHeight();
      this.handler$zmg000$fabric_permission_api_v1$createPermissionContext/* $VF was: handler$zmg000$fabric-permission-api-v1$createPermissionContext */(
         var1, var2, null
      );
   }

   public void remove(RemovalReason var1) {
      this.setRemoved(var1);
   }

   public <T> T get(DataComponentType<? extends T> var1) {
      if (var1 == DataComponents.CUSTOM_NAME) {
         return castComponentValue(var1, this.getCustomName());
      } else {
         return (T)(var1 == DataComponents.CUSTOM_DATA ? castComponentValue(var1, this.customData) : this.typeHolder().components().get(var1));
      }
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof Entity var2 ? var2.getId() == this.getId() : false;
   }

   @Override
   public String toString() {
      String var1 = this.level() == null ? "~NULL~" : this.level().toString();
      return this.removalReason != null
         ? String.format(
            Locale.ROOT,
            "%s['%s'/%d, l='%s', x=%.2f, y=%.2f, z=%.2f, removed=%s]",
            this.getClass().getSimpleName(),
            this.getPlainTextName(),
            this.id,
            var1,
            this.getX(),
            this.getY(),
            this.getZ(),
            this.removalReason
         )
         : String.format(
            Locale.ROOT,
            "%s['%s'/%d, l='%s', x=%.2f, y=%.2f, z=%.2f]",
            this.getClass().getSimpleName(),
            this.getPlainTextName(),
            this.id,
            var1,
            this.getX(),
            this.getY(),
            this.getZ()
         );
   }

   @Override
   public int hashCode() {
      return this.getId();
   }

   public void load(ValueInput var1) {
      try {
         Vec3 var2 = var1.read("Pos", Vec3.CODEC).orElse(Vec3.ZERO);
         Vec3 var8 = var1.read("Motion", Vec3.CODEC).orElse(Vec3.ZERO);
         Vec2 var9 = var1.read("Rotation", Vec2.CODEC).orElse(Vec2.ZERO);
         this.setDeltaMovement(Math.abs(var8.x) > 10.0 ? 0.0 : var8.x, Math.abs(var8.y) > 10.0 ? 0.0 : var8.y, Math.abs(var8.z) > 10.0 ? 0.0 : var8.z);
         this.needsSync = true;
         double var5 = 3.0000512E7;
         this.setPosRaw(Mth.clamp(var2.x, -3.0000512E7, 3.0000512E7), Mth.clamp(var2.y, -2.0E7, 2.0E7), Mth.clamp(var2.z, -3.0000512E7, 3.0000512E7));
         this.setYRot(var9.x);
         this.setXRot(var9.y);
         this.setOldPosAndRot();
         this.setYHeadRot(this.getYRot());
         this.setYBodyRot(this.getYRot());
         this.fallDistance = var1.getDoubleOr("fall_distance", 0.0);
         this.remainingFireTicks = var1.getShortOr("Fire", (short)0);
         this.setAirSupply(var1.getIntOr("Air", this.getMaxAirSupply()));
         this.onGround = var1.getBooleanOr("OnGround", false);
         this.invulnerable = var1.getBooleanOr("Invulnerable", false);
         this.portalCooldown = var1.getIntOr("PortalCooldown", 0);
         var1.read("UUID", UUIDUtil.CODEC).ifPresent(var1x -> {
            this.uuid = var1x;
            this.stringUUID = this.uuid.toString();
         });
         if (!Double.isFinite(this.getX()) || !Double.isFinite(this.getY()) || !Double.isFinite(this.getZ())) {
            throw new IllegalStateException("Entity has invalid position");
         }

         if (Double.isFinite(this.getYRot()) && Double.isFinite(this.getXRot())) {
            this.reapplyPosition();
            this.setRot(this.getYRot(), this.getXRot());
            this.setCustomName((Component)var1.read("CustomName", ComponentSerialization.CODEC).orElse(null));
            this.setCustomNameVisible(var1.getBooleanOr("CustomNameVisible", false));
            this.setSilent(var1.getBooleanOr("Silent", false));
            this.setNoGravity(var1.getBooleanOr("NoGravity", false));
            this.setGlowingTag(var1.getBooleanOr("Glowing", false));
            this.setTicksFrozen(var1.getIntOr("TicksFrozen", 0));
            this.hasVisualFire = var1.getBooleanOr("HasVisualFire", false);
            this.customData = var1.read("data", CustomData.CODEC).orElse(CustomData.EMPTY);
            this.tags.clear();
            var1.read("Tags", TAG_LIST_CODEC).ifPresent(this.tags::addAll);
            this.handler$zdb000$fabric_data_attachment_api_v1$readEntityAttachments/* $VF was: handler$zdb000$fabric-data-attachment-api-v1$readEntityAttachments */(
               var1, null
            );
            this.readAdditionalSaveData(var1);
            if (this.repositionEntityAfterLoad()) {
               this.reapplyPosition();
            }
         } else {
            throw new IllegalStateException("Entity has invalid rotation");
         }
      } catch (Throwable var7) {
         CrashReport var3 = CrashReport.forThrowable(var7, "Loading entity NBT");
         CrashReportCategory var4 = var3.addCategory("Entity being loaded");
         this.fillCrashReportCategory(var4);
         throw new ReportedException(var3);
      }
   }

   public Vec3 position() {
      return this.position;
   }

   protected Component getTypeName() {
      return this.type.getDescription();
   }

   public boolean is(Entity var1) {
      return this == var1;
   }

   public boolean isAlive() {
      return !this.isRemoved();
   }

   public int getId() {
      if (this.id == 0) {
         throw new IllegalStateException("Tried to access entity ID before ID assignment");
      } else {
         return this.id;
      }
   }

   public boolean save(ValueOutput var1) {
      return this.isPassenger() ? false : this.saveAsPassenger(var1);
   }

   public EntityType<?> getType() {
      return this.type;
   }

   public SlotAccess getSlot(int var1) {
      return null;
   }

   public HitResult pick(double var1, float var3, boolean var4) {
      Vec3 var5 = this.getEyePosition(var3);
      Vec3 var6 = this.getViewVector(var3);
      Vec3 var7 = var5.add(var6.x * var1, var6.y * var1, var6.z * var1);
      return this.level().clip(new ClipContext(var5, var7, Block.OUTLINE, var4 ? Fluid.ANY : Fluid.NONE, this));
   }

   private Vec3 collide(Vec3 var1) {
      AABB var2 = this.getBoundingBox();
      List var3 = this.level().getEntityCollisions(this, var2.expandTowards(var1));
      Vec3 var4 = var1.lengthSqr() == 0.0 ? var1 : collideBoundingBox(this, var1, var2, this.level(), var3);
      boolean var5 = var1.x != var4.x;
      boolean var6 = var1.y != var4.y;
      boolean var7 = var1.z != var4.z;
      boolean var8 = var6 && var1.y < 0.0;
      if (this.maxUpStep() > 0.0F && (var8 || this.onGround()) && (var5 || var7)) {
         AABB var9 = var8 ? var2.move(0.0, var4.y, 0.0) : var2;
         AABB var10 = var9.expandTowards(var1.x, this.maxUpStep(), var1.z);
         if (!var8) {
            var10 = var10.expandTowards(0.0, -1.0E-5F, 0.0);
         }

         List var11 = collectCollidersIgnoringWorldBorder(this, this.level, var3, var10);
         float var12 = (float)var4.y;
         float[] var13 = collectCandidateStepUpHeights(var9, var11, this.maxUpStep(), var12);

         for (float var17 : var13) {
            Vec3 var18 = collideWithShapes(new Vec3(var1.x, var17, var1.z), var9, var11);
            if (var18.horizontalDistanceSqr() > var4.horizontalDistanceSqr()) {
               double var19 = var2.minY - var9.minY;
               return var18.subtract(0.0, var19, 0.0);
            }
         }
      }

      return var4;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public float rotate(Rotation var1) {
      float var2 = Mth.wrapDegrees(this.getYRot());

      return switch (1.$SwitchMap$net$minecraft$world$level$block$Rotation[var1.ordinal()]) {
         case 1 -> var2 + 180.0F;
         case 2 -> var2 + 270.0F;
         case 3 -> var2 + 90.0F;
         default -> var2;
      };
   }

   public void move(MoverType var1, Vec3 var2) {
      if (this.noPhysics) {
         this.setPos(this.getX() + var2.x, this.getY() + var2.y, this.getZ() + var2.z);
         this.horizontalCollision = false;
         this.verticalCollision = false;
         this.verticalCollisionBelow = false;
         this.minorHorizontalCollision = false;
      } else {
         if (var1 == MoverType.PISTON) {
            var2 = this.limitPistonMovement(var2);
            if (var2.equals(Vec3.ZERO)) {
               return;
            }
         }

         ProfilerFiller var3 = Profiler.get();
         var3.push("move");
         if (this.stuckSpeedMultiplier.lengthSqr() > 1.0E-7) {
            if (var1 != MoverType.PISTON) {
               var2 = var2.multiply(this.stuckSpeedMultiplier);
            }

            this.stuckSpeedMultiplier = Vec3.ZERO;
            this.setDeltaMovement(Vec3.ZERO);
         }

         var2 = this.maybeBackOffFromEdge(var2, var1);
         Vec3 var4 = this.collide(var2);
         double var5 = var4.lengthSqr();
         if (var5 > 1.0E-7 || var2.lengthSqr() - var5 < 1.0E-7) {
            if (this.fallDistance != 0.0 && var5 >= 1.0) {
               double var7 = Math.min(var4.length(), 8.0);
               Vec3 var9 = this.position().add(var4.normalize().scale(var7));
               BlockHitResult var10 = this.level().clip(new ClipContext(this.position(), var9, Block.FALLDAMAGE_RESETTING, Fluid.WATER, this));
               if (var10.getType() != Type.MISS) {
                  this.resetFallDistance();
               }
            }

            Vec3 var14 = this.position();
            Vec3 var8 = var14.add(var4);
            this.addMovementThisTick(new Movement(var14, var8, var2));
            this.setPos(var8);
         }

         var3.pop();
         var3.push("rest");
         boolean var15 = !Mth.equal(var2.x, var4.x);
         boolean var16 = !Mth.equal(var2.z, var4.z);
         this.horizontalCollision = var15 || var16;
         boolean var17 = Math.abs(var2.y) > 0.0;
         if (var17 || this.isLocalInstanceAuthoritative()) {
            this.verticalCollision = var2.y != var4.y;
            this.verticalCollisionBelow = this.verticalCollision && var2.y < 0.0;
            this.setOnGroundWithMovement(this.verticalCollisionBelow, this.horizontalCollision, var4);
         }

         if (this.horizontalCollision) {
            this.minorHorizontalCollision = this.isHorizontalCollisionMinor(var4);
         } else {
            this.minorHorizontalCollision = false;
         }

         BlockPos var18 = this.getOnPosLegacy();
         BlockState var11 = this.level().getBlockState(var18);
         if (this.isLocalInstanceAuthoritative()) {
            this.checkFallDamage(var4.y, this.onGround(), var11, var18);
         }

         if (this.isRemoved()) {
            var3.pop();
         } else {
            if (this.canSimulateMovement() && (var17 && this.verticalCollision || this.horizontalCollision)) {
               this.restituteMovementAfterCollisions(var11, var15, var16, var4);
            }

            if (!this.level().isClientSide() || this.isLocalInstanceAuthoritative()) {
               MovementEmission var12 = this.getMovementEmission();
               if (var12.emitsAnything() && !this.isPassenger()) {
                  this.applyMovementEmissionAndPlaySound(var12, var4, var18, var11);
               }
            }

            float var19 = this.getBlockSpeedFactor();
            this.setDeltaMovement(this.getDeltaMovement().multiply(var19, 1.0, var19));
            var3.pop();
         }
      }
   }

   public void push(Entity var1) {
      if (!this.isPassengerOfSameVehicle(var1)) {
         if (!var1.noPhysics && !this.noPhysics) {
            double var2 = var1.getX() - this.getX();
            double var4 = var1.getZ() - this.getZ();
            double var6 = Mth.absMax(var2, var4);
            if (var6 >= 0.01F) {
               var6 = Math.sqrt(var6);
               var2 /= var6;
               var4 /= var6;
               double var8 = 1.0 / var6;
               if (var8 > 1.0) {
                  var8 = 1.0;
               }

               var2 *= var8;
               var4 *= var8;
               var2 *= 0.05F;
               var4 *= 0.05F;
               if (!this.isVehicle() && this.isPushable()) {
                  double var10001 = -var2;
                  double var10003 = -var4;
                  Object var29 = null;
                  double var27 = var10003;
                  double var25 = 0.0;
                  double var23 = var10001;
                  Entity var22 = this;
                  J7 var30 = new J7(su.f(var22));
                  var30.R();
                  double var31 = var30.b();
                  if (var31 > 0.0) {
                     Object[] var33 = new Object[]{var22, var23 * var31, var25 * var31, var27 * var31};
                     ((Entity)var33[0]).push((Double)var33[1], (Double)var33[2], (Double)var33[3]);
                     Object var10000 = null;
                  }
               }

               if (!var1.isVehicle() && var1.isPushable()) {
                  Object var17 = null;
                  double var15 = var4;
                  double var13 = 0.0;
                  double var11 = var2;
                  Entity var10 = var1;
                  J7 var18 = new J7(su.f(var10));
                  var18.R();
                  double var19 = var18.b();
                  if (var19 > 0.0) {
                     Object[] var21 = new Object[]{var10, var11 * var19, var13 * var19, var15 * var19};
                     ((Entity)var21[0]).push((Double)var21[1], (Double)var21[2], (Double)var21[3]);
                     Object var41 = null;
                  }
               }
            }
         }
      }
   }

   public void push(double var1, double var3, double var5) {
      if (Double.isFinite(var1) && Double.isFinite(var3) && Double.isFinite(var5)) {
         this.setDeltaMovement(this.getDeltaMovement().add(var1, var3, var5));
         this.needsSync = true;
      }
   }

   public void push(Vec3 var1) {
      if (var1.isFinite()) {
         this.push(var1.x, var1.y, var1.z);
      }
   }

   public Level level() {
      return this.level;
   }

   public Component getDisplayName() {
      return PlayerTeam.formatNameForTeam(this.getTeam(), this.getName())
         .withStyle(var1 -> var1.withHoverEvent(this.createHoverEvent()).withInsertion(this.getStringUUID()));
   }

   public void kill(ServerLevel var1) {
      this.remove(RemovalReason.KILLED);
      this.gameEvent(GameEvent.ENTITY_DIE);
   }

   public final Vec3 getPosition(float var1) {
      double var2 = Mth.lerp(var1, this.xo, this.getX());
      double var4 = Mth.lerp(var1, this.yo, this.getY());
      double var6 = Mth.lerp(var1, this.zo, this.getZ());
      return new Vec3(var2, var4, var6);
   }

   public boolean isSupportedBy(BlockPos var1) {
      return this.mainSupportingBlockPos.isPresent() && this.mainSupportingBlockPos.get().equals(var1);
   }

   public void tick() {
      this.baseTick();
   }

   protected void setLevel(Level var1) {
      this.level = var1;
   }

   public double getY(double var1) {
      return this.position.y + this.getBbHeight() * var1;
   }

   public final double getY() {
      return this.position.y;
   }

   public EntityDimensions getDimensions(Pose var1) {
      return this.type.getDimensions();
   }

   public void setId(int var1) {
      this.handler$zdb000$fabric_data_attachment_api_v1$setId/* $VF was: handler$zdb000$fabric-data-attachment-api-v1$setId */(var1, null);
      this.id = var1;
   }

   public final void discard() {
      this.remove(RemovalReason.DISCARDED);
   }

   public void setInvisible(boolean var1) {
      this.setSharedFlag(5, var1);
   }

   public final boolean isRemoved() {
      return this.removalReason != null;
   }

   private boolean modifyReturnValue$zca000$fabric_content_registries_v0$checkForCustomFluids/* $VF was: modifyReturnValue$zca000$fabric-content-registries-v0$checkForCustomFluids */(
      boolean var1
   ) {
      return var1 || !this.wasTouchingCustomFluid.isEmpty();
   }

   private void handler$zmg000$fabric_permission_api_v1$createPermissionContext/* $VF was: handler$zmg000$fabric-permission-api-v1$createPermissionContext */(
      EntityType var1, Level var2, CallbackInfo var3
   ) {
      this.context = new EntityPermissionContext(this);
   }

   public <T> void setComponent(DataComponentType<T> var1, T var2) {
      this.applyImplicitComponent(var1, var2);
   }

   public void setUUID(UUID var1) {
      this.uuid = var1;
      this.stringUUID = this.uuid.toString();
   }

   public RandomSource getRandom() {
      return this.random;
   }

   public Entity teleport(TeleportTransition var1) {
      if (this.level() instanceof ServerLevel var2 && !this.isRemoved()) {
         ServerLevel var9 = var1.newLevel();
         boolean var4 = var9.dimension() != var2.dimension();
         if (!var1.asPassenger()) {
            this.stopRiding();
         }

         if (var4) {
            TeleportTransition var8 = var1;
            ServerLevel var7 = var9;
            ServerLevel var6 = var2;
            Entity var5 = this;
            return this.wrapOperation$zen000$fabric_entity_events_v1$afterDimensionChanged/* $VF was: wrapOperation$zen000$fabric-entity-events-v1$afterDimensionChanged */(
               var5,
               var6,
               var7,
               var8,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0,
                     4,
                     "[net.minecraft.world.entity.Entity, net.minecraft.server.level.ServerLevel, net.minecraft.server.level.ServerLevel, net.minecraft.world.level.portal.TeleportTransition]"
                  );
                  return ((Entity)var0[0]).teleportCrossDimension((ServerLevel)var0[1], (ServerLevel)var0[2], (TeleportTransition)var0[3]);
               }
            );
         } else {
            return this.teleportSameDimension(var2, var1);
         }
      } else {
         return null;
      }
   }

   public boolean removeTag(String var1) {
      return this.tags.remove(var1);
   }

   public RegistryAccess registryAccess() {
      return this.level().registryAccess();
   }

   private BlockParticleOption modifyExpressionValue$zln000$fabric_particles_v1$modifyBlockStateParticleOption/* $VF was: modifyExpressionValue$zln000$fabric-particles-v1$modifyBlockStateParticleOption */(
      BlockParticleOption var1, BlockPos var2
   ) {
      ((BlockParticleOptionExtension)var1).fabric_setBlockPos(var2);
      return var1;
   }

   private boolean modifyReturnValue$zca000$fabric_content_registries_v0$preventParticlesInFluids/* $VF was: modifyReturnValue$zca000$fabric-content-registries-v0$preventParticlesInFluids */(
      boolean var1
   ) {
      return !var1 ? false : this.wasTouchingCustomFluid.isEmpty();
   }

   private boolean wrapOperation$zca000$fabric_content_registries_v0$checkIfStandingInSwimmableFluid/* $VF was: wrapOperation$zca000$fabric-content-registries-v0$checkIfStandingInSwimmableFluid */(
      FluidState var1, TagKey var2, Operation var3, LocalRef var4
   ) {
      if ((Boolean)var3.call(new Object[]{var1, var2})) {
         return true;
      }

      for (TagKey var6 : (Set)var4.get()) {
         if (var1.is(var6)) {
            return true;
         }
      }

      return false;
   }

   private boolean modifyExpressionValue$zca000$fabric_content_registries_v0$checkIfUnderSwimmableFluid/* $VF was: modifyExpressionValue$zca000$fabric-content-registries-v0$checkIfUnderSwimmableFluid */(
      boolean var1, LocalRef var2
   ) {
      HashSet var3 = new HashSet();
      var2.set(var3);

      for (TagKey var5 : this.wasTouchingCustomFluid) {
         boolean var6 = this.fluidInteraction.isEyeInFluid(var5);
         if (var6 && EntityFluidInteractionRegistryImpl.getFluidBehavior(var5).canSwimInFluid(var5, this)) {
            var1 = true;
            var3.add(var5);
         }
      }

      return var1;
   }

   private boolean modifyReturnValue$zca000$fabric_content_registries_v0$handleCustomFluidInteractionUpdates/* $VF was: modifyReturnValue$zca000$fabric-content-registries-v0$handleCustomFluidInteractionUpdates */(
      boolean var1
   ) {
      boolean var2 = this.isPushedByFluid();

      for (TagKey var4 : EntityFluidInteractionRegistryImpl.getTrackedFluids()) {
         boolean var5 = this.fluidInteraction.isInFluid(var4);
         boolean var6 = this.wasTouchingCustomFluid.contains(var4);
         if (var5) {
            FluidBehavior var7 = EntityFluidInteractionRegistryImpl.getFluidBehavior(var4);
            if (!var6) {
               var7.onFluidEntered(var4, this, this.firstTick);
               this.wasTouchingCustomFluid.add(var4);
            }

            var1 = true;
            var7.handleFluidInteractionUpdate(var4, this, this.fluidInteraction, var2);
         } else if (var6) {
            this.wasTouchingCustomFluid.remove(var4);
            EntityFluidInteractionRegistryImpl.getFluidBehavior(var4).onFluidExited(var4, this);
         }
      }

      return var1;
   }

   private boolean modifyExpressionValue$zca000$fabric_content_registries_v0$checkCustomFluids/* $VF was: modifyExpressionValue$zca000$fabric-content-registries-v0$checkCustomFluids */(
      boolean var1
   ) {
      if (var1) {
         return true;
      }

      for (TagKey var3 : this.wasTouchingCustomFluid) {
         boolean var4 = this.fluidInteraction.isInFluid(var3);
         if (var4 && EntityFluidInteractionRegistryImpl.getFluidBehavior(var3).canSwimInFluid(var3, this)) {
            return true;
         }
      }

      return false;
   }

   private boolean modifyExpressionValue$zca000$fabric_content_registries_v0$checkIfInSwimmableFluid/* $VF was: modifyExpressionValue$zca000$fabric-content-registries-v0$checkIfInSwimmableFluid */(
      boolean var1
   ) {
      if (var1) {
         return true;
      }

      for (TagKey var3 : this.wasTouchingCustomFluid) {
         boolean var4 = this.fluidInteraction.isInFluid(var3);
         if (var4 && EntityFluidInteractionRegistryImpl.getFluidBehavior(var3).canSwimInFluid(var3, this)) {
            return true;
         }
      }

      return false;
   }

   public void lookAt(Anchor var1, Vec3 var2) {
      Vec3 var3 = var1.apply(this);
      double var4 = var2.x - var3.x;
      double var6 = var2.y - var3.y;
      double var8 = var2.z - var3.z;
      double var10 = Math.sqrt(var4 * var4 + var8 * var8);
      this.setXRot(Mth.wrapDegrees((float)(-(Mth.atan2(var6, var10) * 180.0F / (float)Math.PI))));
      this.setYRot(Mth.wrapDegrees((float)(Mth.atan2(var8, var4) * 180.0F / (float)Math.PI) - 90.0F));
      this.setYHeadRot(this.getYRot());
      this.xRotO = this.getXRot();
      this.yRotO = this.getYRot();
   }

   public final double getZ() {
      return this.position.z;
   }

   public double getZ(double var1) {
      return this.position.z + this.getBbWidth() * var1;
   }

   public double getX(double var1) {
      return this.position.x + this.getBbWidth() * var1;
   }

   public final double getX() {
      return this.position.x;
   }

   private void handler$zdb000$fabric_data_attachment_api_v1$writeEntityAttachments/* $VF was: handler$zdb000$fabric-data-attachment-api-v1$writeEntityAttachments */(
      ValueOutput var1, CallbackInfo var2
   ) {
      this.fabric_writeAttachmentsToNbt(var1);
   }

   private void handler$zdb000$fabric_data_attachment_api_v1$readEntityAttachments/* $VF was: handler$zdb000$fabric-data-attachment-api-v1$readEntityAttachments */(
      ValueInput var1, CallbackInfo var2
   ) {
      this.fabric_readAttachmentsFromNbt(var1);
   }

   private Entity wrapOperation$zen000$fabric_entity_events_v1$afterDimensionChanged/* $VF was: wrapOperation$zen000$fabric-entity-events-v1$afterDimensionChanged */(
      Entity var1, ServerLevel var2, ServerLevel var3, TeleportTransition var4, Operation var5
   ) {
      Entity var6 = (Entity)var5.call(new Object[]{var1, var2, var3, var4});
      if (var6 != null) {
         ((AfterEntityChange)ServerEntityLevelChangeEvents.AFTER_ENTITY_CHANGE_LEVEL.invoker())
            .afterChangeLevel(this, var6, (ServerLevel)this.level, (ServerLevel)var6.level());
      }

      return var6;
   }

   private boolean shouldPlayAmethystStepSound(BlockState var1) {
      return var1.is(BlockTags.CRYSTAL_SOUND_BLOCKS) && this.tickCount >= this.lastCrystalSoundPlayTick + 20;
   }

   protected Vec3 getPassengerAttachmentPoint(Entity var1, EntityDimensions var2, float var3) {
      return getDefaultPassengerAttachmentPoint(this, var1, var2.attachments());
   }

   private Stream<Entity> getIndirectPassengersStream() {
      return this.passengers.stream().flatMap(Entity::getSelfAndPassengers);
   }

   protected static Vec3 getDefaultPassengerAttachmentPoint(Entity var0, Entity var1, EntityAttachments var2) {
      int var3 = var0.getPassengers().indexOf(var1);
      return var2.getClamped(EntityAttachment.PASSENGER, var3, var0.yRot);
   }

   public boolean shearOffAllLeashConnections(Player var1) {
      boolean var2 = this.dropAllLeashConnections(var1);
      if (var2 && this.level() instanceof ServerLevel var3) {
         var3.playSound(null, this.blockPosition(), SoundEvents.SHEARS_SNIP, var1 != null ? var1.getSoundSource() : this.getSoundSource());
      }

      return var2;
   }

   protected SoundEvent getSwimHighSpeedSplashSound() {
      return SoundEvents.GENERIC_SPLASH;
   }

   public void checkFallDistanceAccumulation() {
      if (this.getDeltaMovement().y() > -0.5 && this.fallDistance > 1.0) {
         this.fallDistance = 1.0;
      }
   }

   public boolean isInvulnerableToPiercingWeapon() {
      return this.isInvulnerable();
   }

   protected BlockPos getPrimaryStepSoundBlockPos(BlockPos var1) {
      BlockPos var2 = var1.above();
      BlockState var3 = this.level().getBlockState(var2);
      return !var3.is(BlockTags.INSIDE_STEP_SOUND_BLOCKS) && !var3.is(BlockTags.COMBINATION_STEP_SOUND_BLOCKS) ? var1 : var2;
   }

   @Deprecated
   public float getLightLevelDependentMagicValue() {
      return this.level().hasChunkAt(this.getBlockX(), this.getBlockZ())
         ? this.level().getLightLevelDependentMagicValue(BlockPos.containing(this.getX(), this.getEyeY(), this.getZ()))
         : 0.0F;
   }

   public void updateDynamicGameEventListener(BiConsumer<DynamicGameEventListener<?>, ServerLevel> var1) {
   }

   public boolean collidedWithShapeMovingFrom(Vec3 var1, Vec3 var2, List<AABB> var3) {
      AABB var4 = this.makeBoundingBox(var1);
      Vec3 var5 = var2.subtract(var1);
      return var4.collidedAlongVector(var5, var3);
   }

   public boolean fabric_hasPersistentAttachments() {
      return AttachmentSerializingImpl.hasPersistentAttachments(this.dataAttachments);
   }

   public boolean fudgePositionAfterSizeChange(EntityDimensions var1) {
      EntityDimensions var2 = this.getDimensions(this.getPose());
      Vec3 var3 = this.position().add(0.0, var1.height() / 2.0, 0.0);
      double var4 = Math.max(0.0F, var2.width() - var1.width()) + 1.0E-6;
      double var6 = Math.max(0.0F, var2.height() - var1.height()) + 1.0E-6;
      VoxelShape var8 = Shapes.create(AABB.ofSize(var3, var4, var6, var4));
      Optional var9 = this.level.findFreePosition(this, var8, var3, var2.width(), var2.height(), var2.width());
      if (var9.isPresent()) {
         this.setPos(((Vec3)var9.get()).add(0.0, -var2.height() / 2.0, 0.0));
         return true;
      }

      if (var2.width() > var1.width() && var2.height() > var1.height()) {
         VoxelShape var10 = Shapes.create(AABB.ofSize(var3, var4, 1.0E-6, var4));
         Optional var11 = this.level.findFreePosition(this, var10, var3, var2.width(), var1.height(), var2.width());
         if (var11.isPresent()) {
            this.setPos(((Vec3)var11.get()).add(0.0, -var1.height() / 2.0 + 1.0E-6, 0.0));
            return true;
         }
      }

      return false;
   }

   protected static Vec3 getCollisionHorizontalEscapeVector(double var0, double var2, float var4) {
      double var5 = (var0 + var2 + 1.0E-5F) / 2.0;
      float var7 = -Mth.sin(var4 * (float) (Math.PI / 180.0));
      float var8 = Mth.cos(var4 * (float) (Math.PI / 180.0));
      float var9 = Math.max(Math.abs(var7), Math.abs(var8));
      return new Vec3(var7 * var5 / var9, 0.0, var8 * var5 / var9);
   }

   protected void lerpPositionAndRotationStep(int var1, double var2, double var4, double var6, double var8, double var10) {
      double var12 = 1.0 / var1;
      double var14 = Mth.lerp(var12, this.getX(), var2);
      double var16 = Mth.lerp(var12, this.getY(), var4);
      double var18 = Mth.lerp(var12, this.getZ(), var6);
      float var20 = (float)Mth.rotLerp(var12, this.getYRot(), var8);
      float var21 = (float)Mth.lerp(var12, this.getXRot(), var10);
      this.setPos(var14, var16, var18);
      this.setRot(var20, var21);
   }

   public CommandSourceStack createCommandSourceStackForNameResolution(ServerLevel var1) {
      return new CommandSourceStack(
         CommandSource.NULL,
         this.position(),
         this.getRotationVector(),
         var1,
         PermissionSet.NO_PERMISSIONS,
         this.getPlainTextName(),
         this.getDisplayName(),
         var1.getServer(),
         this
      );
   }

   protected AABB modifyPassengerFluidInteractionBox(AABB var1) {
      return var1;
   }

   public Set fabric_api$getTouchedCustomFluids() {
      return this.wasTouchingCustomFluid;
   }

   public Vec3 getDismountLocationForPassenger(LivingEntity var1) {
      return new Vec3(this.getX(), this.getBoundingBox().maxY, this.getZ());
   }

   public void fabric_computeInitialSyncChanges(ServerPlayer var1, Consumer var2) {
      if (this.syncedAttachments != null) {
         for (Entry var4 : this.syncedAttachments.entrySet()) {
            if (((AttachmentTypeImpl)var4.getKey()).syncPredicate().test(this, var1)) {
               var2.accept((AttachmentChange)var4.getValue());
            }
         }
      }
   }

   public void fabric_readAttachmentsFromNbt(ValueInput var1) {
      if (!DataAccessorHandler.APPLYING_DATA_CHANGE.isBound()) {
         IdentityHashMap var2 = AttachmentSerializingImpl.deserializeAttachmentData(var1);
         if (var2 != null) {
            this.dataAttachments = var2;
            if (this.fabric_shouldTryToSync() && this.dataAttachments != null) {
               this.dataAttachments.forEach((var1x, var2x) -> {
                  if (var1x.isSynced()) {
                     this.acknowledgeSynced(var1x, var2x);
                  }
               });
               this.fabric_clearDeferredSyncChanges();
            }
         }
      }
   }

   protected void removeAfterChangingDimensions() {
      this.setRemoved(RemovalReason.CHANGED_DIMENSION);
      if (this instanceof Leashable var1) {
         var1.removeLeash();
      }

      if (this instanceof WaypointTransmitter var4 && this.level instanceof ServerLevel var5) {
         var5.getWaypointManager().untrackWaypoint(var4);
      }
   }

   private TeleportTransition calculatePassengerTransition(TeleportTransition var1, Entity var2) {
      float var3 = var1.yRot() + (var1.relatives().contains(Relative.Y_ROT) ? 0.0F : var2.getYRot() - this.getYRot());
      float var4 = var1.xRot() + (var1.relatives().contains(Relative.X_ROT) ? 0.0F : var2.getXRot() - this.getXRot());
      Vec3 var5 = var2.position().subtract(this.position());
      Vec3 var6 = var1.position()
         .add(
            var1.relatives().contains(Relative.X) ? 0.0 : var5.x(),
            var1.relatives().contains(Relative.Y) ? 0.0 : var5.y(),
            var1.relatives().contains(Relative.Z) ? 0.0 : var5.z()
         );
      return var1.withPosition(var6).withRotation(var3, var4).transitionAsPassenger();
   }

   public float getVisualRotationYInDegrees() {
      return this.getYRot();
   }

   public void fabric_sendAndClearDeferredSyncChanges(List var1) {
      if (this.syncedAttachments != null && this.deferredSyncedAttachments != null && !this.deferredSyncedAttachments.isEmpty()) {
         List var2 = this.deferredSyncedAttachments.stream().map(var1x -> {
            AttachmentChange var2x = (AttachmentChange)this.syncedAttachments.get(var1x);
            if (var2x == null) {
               var2x = new AttachmentChange(this.fabric_getSyncTargetInfo(), var1x, null);
            }

            return var2x;
         }).toList();

         for (ServerPlayer var4 : var1) {
            ArrayList var5 = new ArrayList();

            for (AttachmentChange var7 : var2) {
               if (((AttachmentTypeImpl)var7.type()).syncPredicate().test(this, var4)) {
                  var5.add(var7);
               }
            }

            if (!var5.isEmpty()) {
               AttachmentSync.trySync(var5, var4);
            }
         }

         this.deferredSyncedAttachments.clear();
      }
   }

   private void sendTeleportTransitionToRidingPlayers(TeleportTransition var1) {
      LivingEntity var2 = this.getControllingPassenger();

      for (Entity var4 : this.getIndirectPassengers()) {
         if (var4 instanceof ServerPlayer var5) {
            if (var2 != null && var5.getId() == var2.getId()) {
               var5.connection.send(ClientboundTeleportEntityPacket.teleport(this.getId(), PositionMoveRotation.of(var1), var1.relatives(), this.onGround));
            } else {
               var5.connection.send(ClientboundTeleportEntityPacket.teleport(this.getId(), PositionMoveRotation.of(this), Set.of(), this.onGround));
            }
         }
      }
   }

   public final void applyComponentsFromItemStack(ItemStack var1) {
      this.applyImplicitComponents(var1.getComponents());
   }

   public boolean hasExactlyOnePlayerPassenger() {
      return this.countPlayerPassengers() == 1;
   }

   public void fabric_clearDeferredSyncChanges() {
      if (this.deferredSyncedAttachments != null) {
         this.deferredSyncedAttachments.clear();
      }
   }

   protected <T> boolean applyImplicitComponentIfPresent(DataComponentGetter var1, DataComponentType<T> var2) {
      Object var3 = var1.get(var2);
      return var3 != null ? this.applyImplicitComponent(var2, var3) : false;
   }

   public void fabric_writeAttachmentsToNbt(ValueOutput var1) {
      AttachmentSerializingImpl.serializeAttachmentData(var1, this.dataAttachments);
   }

   public float getBlockExplosionResistance(Explosion var1, BlockGetter var2, BlockPos var3, BlockState var4, FluidState var5, float var6) {
      return var6;
   }

   public int getRemainingFireTicks() {
      return this.remainingFireTicks;
   }

   public final void igniteForSeconds(float var1) {
      this.igniteForTicks(Mth.floor(var1 * 20.0F));
   }

   public final AABB getBoundingBox() {
      return this.bb;
   }

   public void teleportRelative(double var1, double var3, double var5) {
      this.teleportTo(this.getX() + var1, this.getY() + var3, this.getZ() + var5);
   }

   public void setRemainingFireTicks(int var1) {
      this.remainingFireTicks = var1;
   }

   public DamageSources damageSources() {
      return this.level().damageSources();
   }

   public boolean causeFallDamage(double var1, float var3, DamageSource var4) {
      if (this.is(EntityTypeTags.FALL_DAMAGE_IMMUNE)) {
         return false;
      }

      this.propagateFallToPassengers(var1, var3, var4);
      return false;
   }

   public Optional<ResourceKey<LootTable>> getLootTable() {
      return this.type.getDefaultLootTable();
   }

   public void onExplosionHit(Entity var1) {
   }

   public double distanceToSqr(Entity var1) {
      return this.distanceToSqr(var1.position());
   }

   public double distanceToSqr(double var1, double var3, double var5) {
      double var7 = this.getX() - var1;
      double var9 = this.getY() - var3;
      double var11 = this.getZ() - var5;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public double distanceToSqr(Vec3 var1) {
      double var2 = this.getX() - var1.x;
      double var4 = this.getY() - var1.y;
      double var6 = this.getZ() - var1.z;
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   public float getViewYRot(float var1) {
      return this.getYRot(var1);
   }

   public float getViewXRot(float var1) {
      return this.getXRot(var1);
   }

   private void handler$zef000$fabric_debug_api_v1$addDebugValues/* $VF was: handler$zef000$fabric-debug-api-v1$addDebugValues */(
      ServerLevel var1, Registration var2, CallbackInfo var3
   ) {
      EntityDebugSubscriptionRegistryImpl.addDebugValues(this, var2);
   }

   private Set modify$zca000$fabric_content_registries_v0$addCustomTags/* $VF was: modify$zca000$fabric-content-registries-v0$addCustomTags */(Set var1) {
      HashSet var2 = new HashSet(var1);
      var2.addAll(EntityFluidInteractionRegistryImpl.getTrackedFluids());
      return var2;
   }

   private void handler$zdb000$fabric_data_attachment_api_v1$setId/* $VF was: handler$zdb000$fabric-data-attachment-api-v1$setId */(int var1, CallbackInfo var2) {
      EntityTarget var3 = new EntityTarget(this.id);
      EntityTarget var4 = new EntityTarget(var1);
      this.fabric_updateSyncTarget(var3, var4);
   }

   public BlockPos blockPosition() {
      return this.blockPosition;
   }

   public final boolean hasGlowingTag() {
      return this.hasGlowingTag;
   }

   public int getMaxAirSupply() {
      return 300;
   }

   protected abstract void defineSynchedData(Builder var1);

   public ChunkPos chunkPosition() {
      return this.chunkPosition;
   }

   public boolean isColliding(BlockPos var1, BlockState var2) {
      VoxelShape var3 = var2.getCollisionShape(this.level(), var1, CollisionContext.of(this)).move(var1);
      return Shapes.joinIsNotEmpty(var3, Shapes.create(this.getBoundingBox()), BooleanOp.AND);
   }

   @Deprecated
   public BlockPos getOnPosLegacy() {
      return this.getOnPos(0.2F);
   }

   public void setDeltaMovement(Vec3 var1) {
      if (var1.isFinite()) {
         this.deltaMovement = var1;
      }
   }

   public void setDeltaMovement(double var1, double var3, double var5) {
      this.setDeltaMovement(new Vec3(var1, var3, var5));
   }

   private void addMovementThisTick(Movement var1) {
      if (this.movementThisTick.size() >= 100) {
         Movement var2 = this.movementThisTick.removeFirst();
         Movement var3 = this.movementThisTick.removeFirst();
         Movement var4 = new Movement(var2.from(), var3.to());
         this.movementThisTick.addFirst(var4);
      }

      this.movementThisTick.add(var1);
   }

   protected Vec3 limitPistonMovement(Vec3 var1) {
      if (var1.lengthSqr() <= 1.0E-7) {
         return var1;
      }

      long var2 = this.level().getGameTime();
      if (var2 != this.pistonDeltasGameTime) {
         Arrays.fill(this.pistonDeltas, 0.0);
         this.pistonDeltasGameTime = var2;
      }

      if (var1.x != 0.0) {
         double var7 = this.applyPistonMovementRestriction(Axis.X, var1.x);
         return Math.abs(var7) <= 1.0E-5F ? Vec3.ZERO : new Vec3(var7, 0.0, 0.0);
      } else if (var1.y != 0.0) {
         double var6 = this.applyPistonMovementRestriction(Axis.Y, var1.y);
         return Math.abs(var6) <= 1.0E-5F ? Vec3.ZERO : new Vec3(0.0, var6, 0.0);
      } else if (var1.z != 0.0) {
         double var4 = this.applyPistonMovementRestriction(Axis.Z, var1.z);
         return Math.abs(var4) <= 1.0E-5F ? Vec3.ZERO : new Vec3(0.0, 0.0, var4);
      } else {
         return Vec3.ZERO;
      }
   }

   public void setPortalCooldown() {
      this.portalCooldown = this.getDimensionChangingDelay();
   }

   public void setPortalCooldown(int var1) {
      this.portalCooldown = var1;
   }

   protected AABB makeBoundingBox(Vec3 var1) {
      return this.dimensions.makeBoundingBox(var1);
   }

   protected final AABB makeBoundingBox() {
      return this.makeBoundingBox(this.position);
   }

   protected void handlePortal() {
      if (this.level() instanceof ServerLevel var1) {
         this.processPortalCooldown();
         if (this.portalProcess != null) {
            if (this.portalProcess.processPortalTeleportation(var1, this, this.canUsePortal(false))) {
               ProfilerFiller var5 = Profiler.get();
               var5.push("portal");
               this.setPortalCooldown();
               TeleportTransition var3 = this.portalProcess.getPortalDestination(var1, this);
               if (var3 != null) {
                  ServerLevel var4 = var3.newLevel();
                  if (var1.isAllowedToEnterPortal(var4) && (var4.dimension() == var1.dimension() || this.canTeleport(var1, var4))) {
                     this.teleport(var3);
                  }
               }

               var5.pop();
            } else if (this.portalProcess.hasExpired()) {
               this.portalProcess = null;
            }
         }
      }
   }

   public boolean isEyeInFluid(TagKey<net.minecraft.world.level.material.Fluid> var1) {
      return this.fluidInteraction.isEyeInFluid(var1);
   }

   public void updateDataBeforeSync() {
   }

   protected void checkSupportingBlock(boolean var1, Vec3 var2) {
      if (var1) {
         AABB var3 = this.getBoundingBox();
         AABB var4 = new AABB(var3.minX, var3.minY - 1.0E-6, var3.minZ, var3.maxX, var3.minY, var3.maxZ);
         Optional var5 = this.level.findSupportingBlock(this, var4);
         if (var5.isPresent() || this.onGroundNoBlocks) {
            this.mainSupportingBlockPos = var5;
         } else if (var2 != null) {
            AABB var6 = var4.move(-var2.x, 0.0, -var2.z);
            var5 = this.level.findSupportingBlock(this, var6);
            this.mainSupportingBlockPos = var5;
         }

         this.onGroundNoBlocks = var5.isEmpty();
      } else {
         this.onGroundNoBlocks = false;
         if (this.mainSupportingBlockPos.isPresent()) {
            this.mainSupportingBlockPos = Optional.empty();
         }
      }
   }

   protected boolean updateFluidInteraction() {
      this.fluidInteraction.update(this, !this.isPushedByFluid());
      boolean var1 = this.fluidInteraction.isInFluid(FluidTags.WATER);
      boolean var2 = this.fluidInteraction.isInFluid(FluidTags.LAVA);
      if (var1) {
         this.resetFallDistance();
         if (!this.wasTouchingWater && !this.firstTick) {
            this.doWaterSplashEffect();
         }
      }

      this.wasTouchingWater = var1;
      if (this.isPushedByFluid()) {
         if (var1) {
            this.fluidInteraction.applyCurrentTo(FluidTags.WATER, this, 0.014);
         }

         if (var2) {
            double var3 = this.level.environmentAttributes().getDimensionValue(EnvironmentAttributes.FAST_LAVA) ? 0.007 : 0.0023333333333333335;
            this.fluidInteraction.applyCurrentTo(FluidTags.LAVA, this, var3);
         }
      }

      return this.modifyReturnValue$zca000$fabric_content_registries_v0$handleCustomFluidInteractionUpdates/* $VF was: modifyReturnValue$zca000$fabric-content-registries-v0$handleCustomFluidInteractionUpdates */(
         var1 || var2
      );
   }

   public SoundSource getSoundSource() {
      return SoundSource.NEUTRAL;
   }

   protected Vec3 maybeBackOffFromEdge(Vec3 var1, MoverType var2) {
      return var1;
   }

   protected void onBelowWorld() {
      this.discard();
   }

   protected void setSharedFlag(int var1, boolean var2) {
      byte var3 = (Byte)this.entityData.get(DATA_SHARED_FLAGS_ID);
      if (var2) {
         this.entityData.set(DATA_SHARED_FLAGS_ID, (byte)(var3 | 1 << var1));
      } else {
         this.entityData.set(DATA_SHARED_FLAGS_ID, (byte)(var3 & ~(1 << var1)));
      }
   }

   public boolean getRequiresPrecisePosition() {
      return this.requiresPrecisePosition;
   }

   protected void computeSpeed() {
      if (this.lastKnownPosition == null) {
         this.lastKnownPosition = this.position();
      }

      this.lastKnownSpeed = this.position().subtract(this.lastKnownPosition);
      this.lastKnownPosition = this.position();
   }

   public void onPassengerTurned(Entity var1) {
   }

   protected void reapplyPosition() {
      this.lastKnownPosition = null;
      this.setPos(this.position.x, this.position.y, this.position.z);
   }

   public int getPortalCooldown() {
      return this.portalCooldown;
   }

   protected boolean shouldPlayLavaHurtSound() {
      return true;
   }

   public void clearFreeze() {
      this.setTicksFrozen(0);
   }

   public boolean canSpawnSprintParticle() {
      return this.modifyReturnValue$zca000$fabric_content_registries_v0$preventParticlesInFluids/* $VF was: modifyReturnValue$zca000$fabric-content-registries-v0$preventParticlesInFluids */(
         this.isSprinting() && !this.isInWater() && !this.isSpectator() && !this.isCrouching() && !this.isInLava() && this.isAlive()
      );
   }

   public Vec3 getDeltaMovement() {
      return this.deltaMovement;
   }

   public final void setBoundingBox(AABB var1) {
      this.bb = var1;
   }

   public VecDeltaCodec getPositionCodec() {
      return this.packetPositionCodec;
   }

   protected void spawnSprintParticle() {
      BlockPos var1 = this.getOnPosLegacy();
      BlockState var2 = this.level().getBlockState(var1);
      if (var2.getRenderShape() != RenderShape.INVISIBLE) {
         Vec3 var3 = this.getDeltaMovement();
         BlockPos var4 = this.blockPosition();
         double var5 = this.getX() + (this.random.nextDouble() - 0.5) * this.dimensions.width();
         double var7 = this.getZ() + (this.random.nextDouble() - 0.5) * this.dimensions.width();
         if (var4.getX() != var1.getX()) {
            var5 = Mth.clamp(var5, var1.getX(), var1.getX() + 1.0);
         }

         if (var4.getZ() != var1.getZ()) {
            var7 = Mth.clamp(var7, var1.getZ(), var1.getZ() + 1.0);
         }

         this.level()
            .addParticle(
               this.modifyExpressionValue$zln000$fabric_particles_v1$modifyBlockStateParticleOption/* $VF was: modifyExpressionValue$zln000$fabric-particles-v1$modifyBlockStateParticleOption */(
                  new BlockParticleOption(ParticleTypes.BLOCK, var2), var1
               ),
               var5,
               this.getY() + 0.1,
               var7,
               var3.x * -4.0,
               1.5,
               var3.z * -4.0
            );
      }
   }

   public int getTeamColor() {
      PlayerTeam var1 = this.getTeam();
      return var1 != null && var1.getColor().isPresent() ? ((TeamColor)var1.getColor().get()).rgb() : 16777215;
   }

   public void updateSwimming() {
      LocalRefImpl var1 = new LocalRefImpl();
      var1.init(null);
      if (this.isSwimming()) {
         this.setSwimming(
            this.isSprinting()
               && this.modifyExpressionValue$zca000$fabric_content_registries_v0$checkIfInSwimmableFluid/* $VF was: modifyExpressionValue$zca000$fabric-content-registries-v0$checkIfInSwimmableFluid */(
                  this.isInWater()
               )
               && !this.isPassenger()
         );
      } else {
         boolean var4;
         label24: {
            if (this.isSprinting()
               && this.modifyExpressionValue$zca000$fabric_content_registries_v0$checkIfUnderSwimmableFluid/* $VF was: modifyExpressionValue$zca000$fabric-content-registries-v0$checkIfUnderSwimmableFluid */(
                  this.isUnderWater(), var1
               )
               && !this.isPassenger()) {
               FluidState var10001 = this.level().getFluidState(this.blockPosition);
               TagKey var3 = FluidTags.WATER;
               FluidState var2 = var10001;
               if (this.wrapOperation$zca000$fabric_content_registries_v0$checkIfStandingInSwimmableFluid/* $VF was: wrapOperation$zca000$fabric-content-registries-v0$checkIfStandingInSwimmableFluid */(
                  var2, var3, var0 -> {
                     WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.world.level.material.FluidState, net.minecraft.tags.TagKey]");
                     return ((FluidState)var0[0]).is((TagKey)var0[1]);
                  }, var1
               )) {
                  var4 = true;
                  break label24;
               }
            }

            var4 = false;
         }

         this.setSwimming(var4);
      }
   }

   public void igniteForTicks(int var1) {
      if (this.remainingFireTicks < var1) {
         this.setRemainingFireTicks(var1);
      }

      this.clearFreeze();
   }

   public void ejectPassengers() {
      for (int var1 = this.passengers.size() - 1; var1 >= 0; var1--) {
         ((Entity)this.passengers.get(var1)).stopRiding();
      }
   }

   public SynchedEntityData getEntityData() {
      return this.entityData;
   }

   public boolean isSpectator() {
      return false;
   }

   public void onClientRemoval() {
   }

   public void setOnGroundWithMovement(boolean var1, Vec3 var2) {
      this.setOnGroundWithMovement(var1, this.horizontalCollision, var2);
   }

   public void setOnGroundWithMovement(boolean var1, boolean var2, Vec3 var3) {
      this.onGround = var1;
      this.horizontalCollision = var2;
      this.checkSupportingBlock(var1, var3);
   }

   public void resetFallDistance() {
      this.fallDistance = 0.0;
   }

   protected boolean isHorizontalCollisionMinor(Vec3 var1) {
      return false;
   }

   protected void checkFallDamage(double var1, boolean var3, BlockState var4, BlockPos var5) {
      if (!this.isInWater() && var1 < 0.0) {
         this.fallDistance -= (float)var1;
      }

      if (var3) {
         if (this.fallDistance > 0.0) {
            var4.getBlock().fallOn(this.level(), var4, var5, this, this.fallDistance);
            this.level()
               .gameEvent(
                  GameEvent.HIT_GROUND,
                  this.position,
                  Context.of(this, this.mainSupportingBlockPos.<BlockState>map(var1x -> this.level().getBlockState(var1x)).orElse(var4))
               );
         }

         this.resetFallDistance();
      }
   }

   public boolean canSimulateMovement() {
      return this.isLocalInstanceAuthoritative();
   }

   protected MovementEmission getMovementEmission() {
      return MovementEmission.ALL;
   }

   public boolean canInteractWithLevel() {
      return this.isAlive() && !this.isRemoved() && !this.isSpectator();
   }

   public void setRequiresPrecisePosition(boolean var1) {
      this.requiresPrecisePosition = var1;
   }

   public boolean isOnPortalCooldown() {
      return this.portalCooldown > 0;
   }

   protected float getBlockSpeedFactor() {
      BlockState var1 = this.level().getBlockState(this.blockPosition());
      float var2 = var1.getBlock().getSpeedFactor();
      if (!var1.is(Blocks.WATER) && !var1.is(Blocks.BUBBLE_COLUMN)) {
         return var2 == 1.0 ? this.level().getBlockState(this.getBlockPosBelowThatAffectsMyMovement()).getBlock().getSpeedFactor() : var2;
      } else {
         return var2;
      }
   }

   public void setOnGround(boolean var1) {
      this.onGround = var1;
      this.checkSupportingBlock(var1, null);
   }

   public int getDimensionChangingDelay() {
      Entity var1 = this.getFirstPassenger();
      return var1 instanceof ServerPlayer ? var1.getDimensionChangingDelay() : 300;
   }

   protected void processPortalCooldown() {
      if (this.isOnPortalCooldown()) {
         this.portalCooldown--;
      }
   }

   public void syncPacketPositionCodec(double var1, double var3, double var5) {
      this.packetPositionCodec.setBase(new Vec3(var1, var3, var5));
   }

   public void checkBelowWorld() {
      if (this.getY() < this.level().getMinY() - 64) {
         this.onBelowWorld();
      }
   }

   public void setSharedFlagOnFire(boolean var1) {
      this.setSharedFlag(0, var1 || this.hasVisualFire);
   }

   public boolean isPassenger() {
      return this.getVehicle() != null;
   }

   protected void applyEffectsFromBlocks() {
      this.finalMovementsThisTick.clear();
      this.finalMovementsThisTick.addAll(this.movementThisTick);
      this.movementThisTick.clear();
      if (this.finalMovementsThisTick.isEmpty()) {
         this.finalMovementsThisTick.add(new Movement(this.oldPosition(), this.position()));
      } else if (this.finalMovementsThisTick.getLast().to.distanceToSqr(this.position()) > 9.9999994E-11F) {
         this.finalMovementsThisTick.add(new Movement(this.finalMovementsThisTick.getLast().to, this.position()));
      }

      this.applyEffectsFromBlocks(this.finalMovementsThisTick);
   }

   private void applyEffectsFromBlocks(List<Movement> var1) {
      if (this.isAffectedByBlocks()) {
         if (this.onGround()) {
            BlockPos var2 = this.getOnPosLegacy();
            BlockState var3 = this.level().getBlockState(var2);
            var3.getBlock().stepOn(this.level(), var2, var3, this);
         }

         boolean var6 = this.isOnFire();
         boolean var7 = this.isFreezing();
         int var4 = this.getRemainingFireTicks();
         this.checkInsideBlocks(var1, this.insideEffectCollector);
         this.insideEffectCollector.applyAndClear(this);
         if (this.isInRain()) {
            this.clearFire();
         }

         if (var6 && !this.isOnFire() || var7 && !this.isFreezing()) {
            this.playEntityOnFireExtinguishedSound();
         }

         boolean var5 = this.getRemainingFireTicks() > var4;
         if (!this.level().isClientSide() && !this.isOnFire() && !var5) {
            this.setRemainingFireTicks(-this.getFireImmuneTicks());
         }
      }
   }

   public void applyEffectsFromBlocks(Vec3 var1, Vec3 var2) {
      this.applyEffectsFromBlocks(List.of(new Movement(var1, var2)));
   }

   protected void clearMovementThisTick() {
      this.movementThisTick.clear();
   }

   private int checkInsideBlocks(Vec3 var1, Vec3 var2, StepBasedCollector var3, LongSet var4, int var5) {
      AABB var6 = this.makeBoundingBox(var2).deflate(1.0E-5F);
      boolean var7 = var1.distanceToSqr(var2) > Mth.square(0.9999900000002526);
      boolean var8 = this.level instanceof ServerLevel var9
         && var9.getServer().debugSubscribers().hasAnySubscriberFor(DebugSubscriptions.ENTITY_BLOCK_INTERSECTIONS);
      AtomicInteger var11 = new AtomicInteger();
      BlockGetter.forEachBlockIntersectedBetween(var1, var2, var6, (var10, var11x) -> {
         if (!this.isAlive()) {
            return false;
         }

         if (var11x >= var5) {
            return false;
         }

         var11.set(var11x);
         BlockState var12 = this.level().getBlockState(var10);
         if (var12.isAir()) {
            if (var8) {
               this.debugBlockIntersection((ServerLevel)this.level(), var10.immutable(), false, false);
            }

            return true;
         } else {
            VoxelShape var13 = var12.getEntityInsideCollisionShape(this.level(), var10, this);
            boolean var14 = var13 == Shapes.block() || this.collidedWithShapeMovingFrom(var1, var2, var13.move(new Vec3(var10)).toAabbs());
            boolean var15 = this.collidedWithFluid(var12.getFluidState(), var10, var1, var2);
            if ((var14 || var15) && var4.add(var10.asLong())) {
               if (var14) {
                  try {
                     boolean var16 = var7 || var6.intersects(var10);
                     var3.advanceStep(var11x);
                     var12.entityInside(this.level(), var10, this, var3, var16);
                     this.onInsideBlock(var12);
                  } catch (Throwable var20) {
                     CrashReport var17 = CrashReport.forThrowable(var20, "Colliding entity with block");
                     CrashReportCategory var18 = var17.addCategory("Block being collided with");
                     CrashReportCategory.populateBlockDetails(var18, this.level(), var10, var12);
                     CrashReportCategory var19 = var17.addCategory("Entity being checked for collision");
                     this.fillCrashReportCategory(var19);
                     throw new ReportedException(var17);
                  }
               }

               if (var15) {
                  var3.advanceStep(var11x);
                  var12.getFluidState().entityInside(this.level(), var10, this, var3);
               }

               if (var8) {
                  this.debugBlockIntersection((ServerLevel)this.level(), var10.immutable(), var14, var15);
               }

               return true;
            } else {
               return true;
            }
         }
      });
      return var11.get() + 1;
   }

   private void checkInsideBlocks(List<Movement> var1, StepBasedCollector var2) {
      if (this.isAffectedByBlocks()) {
         LongSet var3 = this.visitedBlocks;

         for (Movement var5 : var1) {
            Vec3 var6 = var5.from;
            Vec3 var7 = var5.to().subtract(var5.from());
            int var8 = 16;
            if (var5.axisDependentOriginalMovement().isPresent() && var7.lengthSqr() > 0.0) {
               UnmodifiableIterator var9 = Direction.axisStepOrder((Vec3)var5.axisDependentOriginalMovement().get()).iterator();

               while (var9.hasNext()) {
                  Axis var10 = (Axis)var9.next();
                  double var11 = var7.get(var10);
                  if (var11 != 0.0) {
                     Vec3 var13 = var6.relative(var10.getPositive(), var11);
                     var8 -= this.checkInsideBlocks(var6, var13, var2, var3, var8);
                     var6 = var13;
                  }
               }
            } else {
               var8 -= this.checkInsideBlocks(var5.from(), var5.to(), var2, var3, 16);
            }

            if (var8 <= 0) {
               this.checkInsideBlocks(var5.to(), var5.to(), var2, var3, 1);
            }
         }

         var3.clear();
      }
   }

   public void extinguishFire() {
      if (this.isOnFire()) {
         this.playEntityOnFireExtinguishedSound();
      }

      this.clearFire();
   }

   private boolean isStateClimbable(BlockState var1) {
      return var1.is(BlockTags.CLIMBABLE) || var1.is(Blocks.POWDER_SNOW);
   }

   private void walkingStepSound(BlockPos var1, BlockState var2) {
      this.playStepSound(var1, var2);
      if (this.shouldPlayAmethystStepSound(var2)) {
         this.playAmethystStepSound();
      }
   }

   protected boolean omnidirectionalAirMover() {
      return false;
   }

   protected void processFlappingMovement() {
      if (this.isFlapping()) {
         this.onFlap();
         if (this.getMovementEmission().emitsEvents()) {
            this.gameEvent(GameEvent.FLAP);
         }
      }
   }

   protected float getBlockJumpFactor() {
      float var1 = this.level().getBlockState(this.blockPosition()).getBlock().getJumpFactor();
      float var2 = this.level().getBlockState(this.getBlockPosBelowThatAffectsMyMovement()).getBlock().getJumpFactor();
      return var1 == 1.0 ? var2 : var1;
   }

   public double getAvailableSpaceBelow(double var1) {
      AABB var3 = this.getBoundingBox();
      AABB var4 = var3.setMinY(var3.minY - var1).setMaxY(var3.minY);
      List var5 = collectAllColliders(this, this.level, var4);
      return var5.isEmpty() ? var1 : -Shapes.collide(Axis.Y, var3, var5, -var1);
   }

   protected void waterSwimSound() {
      Entity var1 = Objects.requireNonNullElse(this.getControllingPassenger(), this);
      float var2 = var1 == this ? 0.35F : 0.4F;
      Vec3 var3 = var1.getDeltaMovement();
      float var4 = Math.min(1.0F, (float)Math.sqrt(var3.x * var3.x * 0.2F + var3.y * var3.y + var3.z * var3.z * 0.2F) * var2);
      this.playSwimSound(var4);
   }

   protected int getFireImmuneTicks() {
      return 0;
   }

   protected double getEffectiveGravity() {
      return this.getGravity();
   }

   public boolean isCrouching() {
      return this.hasPose(Pose.CROUCHING);
   }

   public boolean isSuppressingBounce() {
      return this.isShiftKeyDown();
   }

   protected double getEntityBounciness() {
      return 0.0;
   }

   private double getBlockBounciness(net.minecraft.world.level.block.Block var1) {
      float var2 = var1.getBounceRestitution();
      if (!(this instanceof LivingEntity)) {
         var2 *= 0.8F;
      }

      return var2;
   }

   protected boolean isAffectedByBlocks() {
      return !this.isRemoved() && !this.noPhysics;
   }

   public static List<VoxelShape> collectAllColliders(Entity var0, Level var1, AABB var2) {
      List var3 = var1.getEntityCollisions(var0, var2);
      return collectCollidersIgnoringWorldBorder(var0, var1, var3, var2);
   }

   public final Vec3 oldPosition() {
      return new Vec3(this.xOld, this.yOld, this.zOld);
   }

   public static Vec3 collideBoundingBox(CollisionContext var0, Vec3 var1, AABB var2, Level var3, List<VoxelShape> var4) {
      List var5 = collectCollidersIgnoringWorldBorder(var0, var3, var4, var2.expandTowards(var1));
      return collideWithShapes(var1, var2, var5);
   }

   public static Vec3 collideBoundingBox(Entity var0, Vec3 var1, AABB var2, Level var3, List<VoxelShape> var4) {
      List var5 = collectCollidersIgnoringWorldBorder(var0, var3, var4, var2.expandTowards(var1));
      return collideWithShapes(var1, var2, var5);
   }

   private static Vec3 collideWithShapes(Vec3 var0, AABB var1, List<VoxelShape> var2) {
      if (var2.isEmpty()) {
         return var0;
      }

      Vec3 var3 = Vec3.ZERO;
      UnmodifiableIterator var4 = Direction.axisStepOrder(var0).iterator();

      while (var4.hasNext()) {
         Axis var5 = (Axis)var4.next();
         double var6 = var0.get(var5);
         if (var6 != 0.0) {
            double var8 = Shapes.collide(var5, var1.move(var3), var2, var6);
            var3 = var3.with(var5, var8);
         }
      }

      return var3;
   }

   protected void playStepSound(BlockPos var1, BlockState var2) {
      SoundType var3 = var2.getSoundType();
      this.playSound(var3.getStepSound(), var3.getVolume() * 0.15F, var3.getPitch());
   }

   protected void playSwimSound(float var1) {
      this.playSound(this.getSwimSound(), var1, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.4F);
   }

   protected SoundEvent getSwimSound() {
      return SoundEvents.GENERIC_SWIM;
   }

   protected void playCombinationStepSounds(BlockState var1, BlockState var2) {
      SoundType var3 = var1.getSoundType();
      this.playSound(var3.getStepSound(), var3.getVolume() * 0.15F, var3.getPitch());
      this.playMuffledStepSound(var2);
   }

   protected void playMuffledStepSound(BlockState var1) {
      SoundType var2 = var1.getSoundType();
      this.playSound(var2.getStepSound(), var2.getVolume() * 0.05F, var2.getPitch() * 0.8F);
   }

   public boolean isNoGravity() {
      return (Boolean)this.entityData.get(DATA_NO_GRAVITY);
   }

   protected SoundEvent getSwimSplashSound() {
      return SoundEvents.GENERIC_SPLASH;
   }

   private void playAmethystStepSound() {
      this.crystalSoundIntensity = this.crystalSoundIntensity * (float)Math.pow(0.997, this.tickCount - this.lastCrystalSoundPlayTick);
      this.crystalSoundIntensity = Math.min(1.0F, this.crystalSoundIntensity + 0.07F);
      float var1 = 0.5F + this.crystalSoundIntensity * this.random.nextFloat() * 1.2F;
      float var2 = 0.1F + this.crystalSoundIntensity * 1.2F;
      this.playSound(SoundEvents.AMETHYST_BLOCK_CHIME, var2, var1);
      this.lastCrystalSoundPlayTick = this.tickCount;
   }

   public void setNoGravity(boolean var1) {
      this.entityData.set(DATA_NO_GRAVITY, var1);
   }

   protected double getDefaultGravity() {
      return 0.0;
   }

   protected void applyGravity() {
      double var1 = this.getGravity();
      if (var1 != 0.0) {
         this.setDeltaMovement(this.getDeltaMovement().add(0.0, -var1, 0.0));
      }
   }

   protected void onInsideBlock(BlockState var1) {
   }

   public LivingEntity getControllingPassenger() {
      return null;
   }

   private void debugBlockIntersection(ServerLevel var1, BlockPos var2, boolean var3, boolean var4) {
      DebugEntityBlockIntersection var5;
      if (var4) {
         var5 = DebugEntityBlockIntersection.IN_FLUID;
      } else if (var3) {
         var5 = DebugEntityBlockIntersection.IN_BLOCK;
      } else {
         var5 = DebugEntityBlockIntersection.IN_AIR;
      }

      var1.debugSynchronizers().sendBlockValue(var2, DebugSubscriptions.ENTITY_BLOCK_INTERSECTIONS, var5);
   }

   public BlockPos adjustSpawnLocation(ServerLevel var1, BlockPos var2) {
      BlockPos var3 = var1.getRespawnData().pos();
      Vec3 var4 = Vec3.atCenterOf(var3);
      int var5 = var1.getChunkAt(var3).getHeight(Types.MOTION_BLOCKING_NO_LEAVES, var3.getX(), var3.getZ()) + 1;
      return BlockPos.containing(var4.x, var5, var4.z);
   }

   public boolean collidedWithFluid(FluidState var1, BlockPos var2, Vec3 var3, Vec3 var4) {
      AABB var5 = var1.getAABB(this.level(), var2);
      return var5 != null && this.collidedWithShapeMovingFrom(var3, var4, List.of(var5));
   }

   public boolean isPassengerOfSameVehicle(Entity var1) {
      return this.getRootVehicle() == var1.getRootVehicle();
   }

   protected void doWaterSplashEffect() {
      Entity var1 = Objects.requireNonNullElse(this.getControllingPassenger(), this);
      float var2 = var1 == this ? 0.2F : 0.9F;
      Vec3 var3 = var1.getDeltaMovement();
      float var4 = Math.min(1.0F, (float)Math.sqrt(var3.x * var3.x * 0.2F + var3.y * var3.y + var3.z * var3.z * 0.2F) * var2);
      if (var4 < 0.25F) {
         this.playSound(this.getSwimSplashSound(), var4, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.4F);
      } else {
         this.playSound(this.getSwimHighSpeedSplashSound(), var4, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.4F);
      }

      float var5 = Mth.floor(this.getY());

      for (int var6 = 0; var6 < 1.0F + this.dimensions.width() * 20.0F; var6++) {
         double var7 = (this.random.nextDouble() * 2.0 - 1.0) * this.dimensions.width();
         double var9 = (this.random.nextDouble() * 2.0 - 1.0) * this.dimensions.width();
         this.level()
            .addParticle(ParticleTypes.BUBBLE, this.getX() + var7, var5 + 1.0F, this.getZ() + var9, var3.x, var3.y - this.random.nextDouble() * 0.2F, var3.z);
      }

      for (int var11 = 0; var11 < 1.0F + this.dimensions.width() * 20.0F; var11++) {
         double var12 = (this.random.nextDouble() * 2.0 - 1.0) * this.dimensions.width();
         double var13 = (this.random.nextDouble() * 2.0 - 1.0) * this.dimensions.width();
         this.level().addParticle(ParticleTypes.SPLASH, this.getX() + var12, var5 + 1.0F, this.getZ() + var13, var3.x, var3.y, var3.z);
      }

      this.gameEvent(GameEvent.SPLASH);
   }

   public final Vec3 getUpVector(float var1) {
      return this.calculateUpVector(this.getViewXRot(var1), this.getViewYRot(var1));
   }

   public boolean saveAsPassenger(ValueOutput var1) {
      if (this.removalReason != null && !this.removalReason.shouldSave()) {
         return false;
      }

      String var2 = this.getEncodeId();
      if (var2 == null) {
         return false;
      }

      var1.putString("id", var2);
      this.saveWithoutId(var1);
      return true;
   }

   public void absSnapRotationTo(float var1, float var2) {
      this.setYRot(var1 % 360.0F);
      this.setXRot(Mth.clamp(var2, -90.0F, 90.0F) % 360.0F);
      this.yRotO = this.getYRot();
      this.xRotO = this.getXRot();
   }

   public BlockState getBlockStateOn() {
      return this.level().getBlockState(this.getOnPos());
   }

   public boolean dampensVibrations() {
      return false;
   }

   public boolean isInShallowWater() {
      return this.isInWater() && !this.isUnderWater();
   }

   public Vec3 getLightProbePosition(float var1) {
      return this.getEyePosition(var1);
   }

   public boolean canBePickedFromInside() {
      return true;
   }

   protected final String getEncodeId() {
      if (!this.getType().canSerialize()) {
         return null;
      }

      ResourceKey var1 = (ResourceKey)this.typeHolder().unwrapKey().orElseThrow(() -> new IllegalStateException("Unregistered entity"));
      return var1.identifier().toString();
   }

   public Component getCustomName() {
      return (Component)((Optional)this.entityData.get(DATA_CUSTOM_NAME)).orElse(null);
   }

   public int getTicksFrozen() {
      return (Integer)this.entityData.get(DATA_TICKS_FROZEN);
   }

   protected abstract void addAdditionalSaveData(ValueOutput var1);

   public final void doCheckFallDamage(double var1, double var3, double var5, boolean var7) {
      if (!this.touchingUnloadedChunk()) {
         this.checkSupportingBlock(var7, new Vec3(var1, var3, var5));
         BlockPos var8 = this.getOnPosLegacy();
         BlockState var9 = this.level().getBlockState(var8);
         this.checkFallDamage(var3, var7, var9, var8);
      }
   }

   protected static Vec3 getInputVector(Vec3 var0, float var1, float var2) {
      double var3 = var0.lengthSqr();
      if (var3 < 1.0E-7) {
         return Vec3.ZERO;
      }

      Vec3 var5 = (var3 > 1.0 ? var0.normalize() : var0).scale(var1);
      float var6 = Mth.sin(var2 * (float) (Math.PI / 180.0));
      float var7 = Mth.cos(var2 * (float) (Math.PI / 180.0));
      return new Vec3(var5.x * var7 - var5.z * var6, var5.y, var5.z * var7 + var5.x * var6);
   }

   public void setSwimming(boolean var1) {
      this.setSharedFlag(4, var1);
   }

   public Direction getNearestViewDirection() {
      return Direction.getApproximateNearest(this.getViewVector(1.0F));
   }

   public final Vec3 getEyePosition() {
      return new Vec3(this.getX(), this.getEyeY(), this.getZ());
   }

   public final Vec3 getEyePosition(float var1) {
      double var2 = Mth.lerp(var1, this.xo, this.getX());
      double var4 = Mth.lerp(var1, this.yo, this.getY()) + this.getEyeHeight();
      double var6 = Mth.lerp(var1, this.zo, this.getZ());
      return new Vec3(var2, var4, var6);
   }

   protected void propagateFallToPassengers(double var1, float var3, DamageSource var4) {
      if (this.isVehicle()) {
         for (Entity var6 : this.getPassengers()) {
            var6.causeFallDamage(var1, var3, var4);
         }
      }
   }

   public boolean isPushedByFluid() {
      return true;
   }

   public final List<Entity> getPassengers() {
      return this.passengers;
   }

   public boolean isSprinting() {
      return this.getSharedFlag(3);
   }

   @Deprecated
   protected BlockState getBlockStateOnLegacy() {
      return this.level().getBlockState(this.getOnPosLegacy());
   }

   public void moveRelative(float var1, Vec3 var2) {
      float var6 = this.getYRot();
      float var5 = var1;
      Vec3 var4 = var2;
      Vec3 var3 = Li.v(this, var4, var5, var6, getInputVector(var4, var5, var6));
      this.setDeltaMovement(this.getDeltaMovement().add(var3));
   }

   @Deprecated
   public final boolean hurtOrSimulate(DamageSource var1, float var2) {
      return this.level instanceof ServerLevel var3 ? this.hurtServer(var3, var1, var2) : this.hurtClient(var1);
   }

   public boolean isUnderWater() {
      return this.wasEyeInWater && this.isInWater();
   }

   public void playerTouch(Player var1) {
   }

   public boolean canBeHitByProjectile() {
      return this.isAlive() && this.isPickable();
   }

   public boolean shouldRender(double var1, double var3, double var5) {
      b var15 = new b(true);
      JG var16 = new JG(su.f(this));
      var16.R();
      if (var16.w()) {
         var15.d(false);
      }

      if (var15.a()) {
         return (Boolean)var15.b();
      }

      double var7 = this.getX() - var1;
      double var9 = this.getY() - var3;
      double var11 = this.getZ() - var5;
      double var13 = var7 * var7 + var9 * var9 + var11 * var11;
      return this.shouldRenderAtSqrDistance(var13);
   }

   public void saveWithoutId(ValueOutput var1) {
      try {
         if (this.vehicle != null) {
            var1.store("Pos", Vec3.CODEC, new Vec3(this.vehicle.getX(), this.getY(), this.vehicle.getZ()));
         } else {
            var1.store("Pos", Vec3.CODEC, this.position());
         }

         var1.store("Motion", Vec3.CODEC, this.getDeltaMovement());
         var1.store("Rotation", Vec2.CODEC, new Vec2(this.getYRot(), this.getXRot()));
         var1.putDouble("fall_distance", this.fallDistance);
         var1.putShort("Fire", (short)this.remainingFireTicks);
         var1.putShort("Air", (short)this.getAirSupply());
         var1.putBoolean("OnGround", this.onGround());
         var1.putBoolean("Invulnerable", this.invulnerable);
         var1.putInt("PortalCooldown", this.portalCooldown);
         var1.store("UUID", UUIDUtil.CODEC, this.getUUID());
         var1.storeNullable("CustomName", ComponentSerialization.CODEC, this.getCustomName());
         if (this.isCustomNameVisible()) {
            var1.putBoolean("CustomNameVisible", this.isCustomNameVisible());
         }

         if (this.isSilent()) {
            var1.putBoolean("Silent", this.isSilent());
         }

         if (this.isNoGravity()) {
            var1.putBoolean("NoGravity", this.isNoGravity());
         }

         if (this.hasGlowingTag) {
            var1.putBoolean("Glowing", true);
         }

         int var2 = this.getTicksFrozen();
         if (var2 > 0) {
            var1.putInt("TicksFrozen", this.getTicksFrozen());
         }

         if (this.hasVisualFire) {
            var1.putBoolean("HasVisualFire", this.hasVisualFire);
         }

         if (!this.tags.isEmpty()) {
            var1.store("Tags", TAG_LIST_CODEC, List.copyOf(this.tags));
         }

         if (!this.customData.isEmpty()) {
            var1.store("data", CustomData.CODEC, this.customData);
         }

         this.handler$zdb000$fabric_data_attachment_api_v1$writeEntityAttachments/* $VF was: handler$zdb000$fabric-data-attachment-api-v1$writeEntityAttachments */(
            var1, null
         );
         this.addAdditionalSaveData(var1);
         if (this.isVehicle()) {
            ValueOutputList var8 = var1.childrenList("Passengers");

            for (Entity var5 : this.getPassengers()) {
               ValueOutput var6 = var8.addChild();
               if (!var5.saveAsPassenger(var6)) {
                  var8.discardLast();
               }
            }

            if (var8.isEmpty()) {
               var1.discard("Passengers");
            }
         }
      } catch (Throwable var7) {
         CrashReport var3 = CrashReport.forThrowable(var7, "Saving entity NBT");
         CrashReportCategory var4 = var3.addCategory("Entity being saved");
         this.fillCrashReportCategory(var4);
         throw new ReportedException(var3);
      }
   }

   public int getAirSupply() {
      return (Integer)this.entityData.get(DATA_AIR_SUPPLY_ID);
   }

   protected final Vec3 calculateUpVector(float var1, float var2) {
      return this.calculateViewVector(var1 - 90.0F, var2);
   }

   public boolean isCustomNameVisible() {
      return (Boolean)this.entityData.get(DATA_CUSTOM_NAME_VISIBLE);
   }

   public final void setOldPosAndRot() {
      this.setOldPos();
      this.setOldRot();
   }

   public final void setOldPosAndRot(Vec3 var1, float var2, float var3) {
      this.setOldPos(var1);
      this.setOldRot(var2, var3);
   }

   public final Vec3 getViewVector(float var1) {
      return this.calculateViewVector(this.getViewXRot(var1), this.getViewYRot(var1));
   }

   public final float getBbHeight() {
      return this.dimensions.height();
   }

   public boolean touchingUnloadedChunk() {
      AABB var1 = this.getBoundingBox().inflate(1.0);
      int var2 = Mth.floor(var1.minX);
      int var3 = Mth.ceil(var1.maxX);
      int var4 = Mth.floor(var1.minZ);
      int var5 = Mth.ceil(var1.maxZ);
      return !this.level().hasChunksAt(var2, var4, var3, var5);
   }

   public boolean isInWaterOrRain() {
      return this.isInWater() || this.isInRain();
   }

   public final float getEyeHeight() {
      return this.eyeHeight;
   }

   public final float getEyeHeight(Pose var1) {
      return this.getDimensions(var1).eyeHeight();
   }

   public void awardKillScore(Entity var1, DamageSource var2) {
      if (var1 instanceof ServerPlayer var3) {
         CriteriaTriggers.ENTITY_KILLED_PLAYER.trigger(var3, this, var2);
      }
   }

   public final Vec3 calculateViewVector(float var1, float var2) {
      float var3 = var1 * (float) (Math.PI / 180.0);
      float var4 = -var2 * (float) (Math.PI / 180.0);
      float var5 = Mth.cos(var4);
      float var6 = Mth.sin(var4);
      float var7 = Mth.cos(var3);
      float var8 = Mth.sin(var3);
      return new Vec3(var6 * var7, -var8, var5 * var7);
   }

   public boolean shouldRenderAtSqrDistance(double var1) {
      double var3 = this.getBoundingBox().getSize();
      if (Double.isNaN(var3)) {
         var3 = 1.0;
      }

      var3 *= 64.0 * viewScale;
      return var1 < var3 * var3;
   }

   public void setYBodyRot(float var1) {
   }

   public boolean canCollideWith(Entity var1) {
      return var1.canBeCollidedWith(this) && !this.isPassengerOfSameVehicle(var1);
   }

   public Vec3 getVehicleAttachmentPoint(Entity var1) {
      return this.getAttachments().get(EntityAttachment.VEHICLE, 0, this.yRot);
   }

   public final boolean startRiding(Entity var1) {
      return this.startRiding(var1, false, true);
   }

   public boolean startRiding(Entity var1, boolean var2, boolean var3) {
      if (var1 == this.vehicle) {
         return false;
      }

      if (!var1.couldAcceptPassenger()) {
         return false;
      }

      if (!this.level().isClientSide() && !var1.type.canSerialize()) {
         return false;
      }

      for (Entity var4 = var1; var4.vehicle != null; var4 = var4.vehicle) {
         if (var4.vehicle == this) {
            return false;
         }
      }

      if (var2 || this.canRide(var1) && var1.canAddPassenger(this)) {
         if (this.isPassenger()) {
            this.stopRiding();
         }

         this.setPose(Pose.STANDING);
         this.vehicle = var1;
         this.vehicle.addPassenger(this);
         if (var3) {
            this.level().gameEvent(this, GameEvent.ENTITY_MOUNT, this.vehicle.position);
            var1.getIndirectPassengersStream()
               .filter(var0 -> var0 instanceof ServerPlayer)
               .forEach(var0 -> CriteriaTriggers.START_RIDING_TRIGGER.trigger((ServerPlayer)var0));
         }

         return true;
      } else {
         return false;
      }
   }

   protected void addPassenger(Entity var1) {
      if (var1.getVehicle() != this) {
         throw new IllegalStateException("Use x.startRiding(y), not y.addPassenger(x)");
      }

      if (this.passengers.isEmpty()) {
         this.passengers = ImmutableList.of(var1);
      } else {
         ArrayList var2 = Lists.newArrayList(this.passengers);
         if (!this.level().isClientSide() && var1 instanceof Player && !(this.getFirstPassenger() instanceof Player)) {
            var2.add(0, var1);
         } else {
            var2.add(var1);
         }

         this.passengers = ImmutableList.copyOf(var2);
      }
   }

   protected void positionRider(Entity var1, MoveFunction var2) {
      Vec3 var3 = this.getPassengerRidingPosition(var1);
      Vec3 var4 = var1.getVehicleAttachmentPoint(this);
      var2.accept(var1, var3.x - var4.x, var3.y - var4.y, var3.z - var4.z);
   }

   public final void positionRider(Entity var1) {
      if (this.hasPassenger(var1)) {
         this.positionRider(var1, Entity::setPos);
      }
   }

   public void setCustomNameVisible(boolean var1) {
      this.entityData.set(DATA_CUSTOM_NAME_VISIBLE, var1);
   }

   public boolean hasPassenger(Entity var1) {
      return this.passengers.contains(var1);
   }

   public boolean hasPassenger(Predicate<Entity> var1) {
      UnmodifiableIterator var2 = this.passengers.iterator();

      while (var2.hasNext()) {
         Entity var3 = (Entity)var2.next();
         if (var1.test(var3)) {
            return true;
         }
      }

      return false;
   }

   protected boolean canAddPassenger(Entity var1) {
      return this.passengers.isEmpty();
   }

   public void setTicksFrozen(int var1) {
      this.entityData.set(DATA_TICKS_FROZEN, var1);
   }

   public final EntityAttachments getAttachments() {
      return this.dimensions.attachments();
   }

   public void setAirSupply(int var1) {
      this.entityData.set(DATA_AIR_SUPPLY_ID, var1);
   }

   public void setYHeadRot(float var1) {
   }

   public ItemEntity spawnAtLocation(ServerLevel var1, ItemStack var2, float var3) {
      return this.spawnAtLocation(var1, var2, new Vec3(0.0, var3, 0.0));
   }

   public ItemEntity spawnAtLocation(ServerLevel var1, ItemStack var2, Vec3 var3) {
      if (var2.isEmpty()) {
         return null;
      }

      ItemEntity var4 = new ItemEntity(var1, this.getX() + var3.x, this.getY() + var3.y, this.getZ() + var3.z, var2);
      var4.setDefaultPickUpDelay();
      var1.addFreshEntity(var4);
      return var4;
   }

   public ItemEntity spawnAtLocation(ServerLevel var1, ItemStack var2) {
      return this.spawnAtLocation(var1, var2, 0.0F);
   }

   public ItemEntity spawnAtLocation(ServerLevel var1, ItemLike var2) {
      return this.spawnAtLocation(var1, new ItemStack(var2), 0.0F);
   }

   public void setCustomName(Component var1) {
      this.entityData.set(DATA_CUSTOM_NAME, Optional.ofNullable(var1));
   }

   protected boolean repositionEntityAfterLoad() {
      return true;
   }

   public boolean dropAllLeashConnections(Player var1) {
      List var2 = Leashable.leashableLeashedTo(this);
      boolean var3 = !var2.isEmpty();
      if (this instanceof Leashable var4 && var4.isLeashed()) {
         var4.dropLeash();
         var3 = true;
      }

      for (Leashable var7 : var2) {
         var7.dropLeash();
      }

      if (var3) {
         this.gameEvent(GameEvent.SHEAR, var1);
         return true;
      } else {
         return false;
      }
   }

   public boolean canBeCollidedWith(Entity var1) {
      return false;
   }

   public boolean showVehicleHealth() {
      return this instanceof LivingEntity;
   }

   public void fillCrashReportCategory(CrashReportCategory var1) {
      var1.setDetail("Entity Type", () -> this.typeHolder().getRegisteredName() + " (" + this.getClass().getCanonicalName() + ")");
      var1.setDetail("Entity ID", this.id);
      var1.setDetail("Entity Name", () -> this.getPlainTextName());
      var1.setDetail("Entity's Exact location", String.format(Locale.ROOT, "%.2f, %.2f, %.2f", this.getX(), this.getY(), this.getZ()));
      var1.setDetail(
         "Entity's Block location", CrashReportCategory.formatLocation(this.level(), Mth.floor(this.getX()), Mth.floor(this.getY()), Mth.floor(this.getZ()))
      );
      Vec3 var2 = this.getDeltaMovement();
      var1.setDetail("Entity's Momentum", String.format(Locale.ROOT, "%.2f, %.2f, %.2f", var2.x, var2.y, var2.z));
      var1.setDetail("Entity's Passengers", () -> this.getPassengers().toString());
      var1.setDetail("Entity's Vehicle", () -> String.valueOf(this.getVehicle()));
   }

   public Vec3 getPassengerRidingPosition(Entity var1) {
      return this.position().add(this.getPassengerAttachmentPoint(var1, this.dimensions, 1.0F));
   }

   protected boolean couldAcceptPassenger() {
      return true;
   }

   protected abstract void readAdditionalSaveData(ValueInput var1);

   public final void setGlowingTag(boolean var1) {
      this.hasGlowingTag = var1;
      this.setSharedFlag(6, this.isCurrentlyGlowing());
   }

   public void setAsInsidePortal(Portal var1, BlockPos var2) {
      if (this.isOnPortalCooldown()) {
         this.setPortalCooldown();
      } else {
         if (this.portalProcess == null || !this.portalProcess.isSamePortal(var1)) {
            this.portalProcess = new PortalProcessor(var1, var2.immutable());
         } else if (!this.portalProcess.isInsidePortalThisTick()) {
            this.portalProcess.updateEntryPosition(var2.immutable());
            this.portalProcess.setAsInsidePortalThisTick(true);
         }
      }
   }

   public Vec3 getLookAngle() {
      return this.calculateViewVector(this.getXRot(), this.getYRot());
   }

   public Entity getFirstPassenger() {
      return this.passengers.isEmpty() ? null : (Entity)this.passengers.get(0);
   }

   public void handleDamageEvent(DamageSource var1) {
   }

   public void handleEntityEvent(byte var1) {
      switch (var1) {
         case 53:
            HoneyBlock.showSlideParticles(this);
      }
   }

   public boolean dismountsUnderwater() {
      return this.is(EntityTypeTags.DISMOUNTS_UNDERWATER);
   }

   public boolean isInvisible() {
      b var1 = new b(true);
      uH var2 = _P.H(uH.class);
      Entity var3 = this;
      if (var2 != null && var2.l(su.f(var3))) {
         var1.d(false);
      }

      return var1.a() ? (Boolean)var1.b() : this.getSharedFlag(5);
   }

   public void animateHurt(float var1) {
   }

   public Vec3 getHandHoldingItemAngle(Item var1) {
      if (!(this instanceof Player var2)) {
         return Vec3.ZERO;
      } else {
         boolean var5 = var2.getOffhandItem().is(var1) && !var2.getMainHandItem().is(var1);
         HumanoidArm var4 = var5 ? var2.getMainArm().getOpposite() : var2.getMainArm();
         return this.calculateViewVector(0.0F, this.getYRot() + (var4 == HumanoidArm.RIGHT ? 80 : -80)).scale(0.5);
      }
   }

   public boolean getSharedFlag(int var1) {
      return ((Byte)this.entityData.get(DATA_SHARED_FLAGS_ID) & 1 << var1) != 0;
   }

   public final boolean isInterpolating() {
      return this.getInterpolation() != null && this.getInterpolation().hasActiveInterpolation();
   }

   public boolean canTeleport(Level var1, Level var2) {
      if (var1.dimension() == Level.END && var2.dimension() == Level.OVERWORLD) {
         for (Entity var4 : this.getPassengers()) {
            if (var4 instanceof ServerPlayer var5 && !var5.seenCredits) {
               return false;
            }
         }
      }

      return true;
   }

   public boolean isVisuallySwimming() {
      return this.hasPose(Pose.SWIMMING);
   }

   public boolean canControlVehicle() {
      return !this.is(EntityTypeTags.NON_CONTROLLING_RIDER);
   }

   public boolean isSteppingCarefully() {
      return this.isShiftKeyDown();
   }

   public RemovalReason getRemovalReason() {
      return this.removalReason;
   }

   public void setShiftKeyDown(boolean var1) {
      this.setSharedFlag(1, var1);
   }

   public void removeVehicle() {
      if (this.vehicle != null) {
         Entity var1 = this.vehicle;
         this.vehicle = null;
         var1.removePassenger(this);
         RemovalReason var2 = this.getRemovalReason();
         if (var2 == null || var2.shouldDestroy()) {
            this.level().gameEvent(this, GameEvent.ENTITY_DISMOUNT, var1.position);
         }
      }
   }

   public float getYHeadRot() {
      return 0.0F;
   }

   public boolean isDescending() {
      return this.isShiftKeyDown();
   }

   public boolean isCurrentlyGlowing() {
      b var1 = new b(true);
      ud var2 = _P.H(ud.class);
      if (var2 != null && var2.L()) {
         var1.d(var2.P(su.f(this)));
      }

      if (var1.a()) {
         return (Boolean)var1.b();
      } else {
         return this.level().isClientSide() ? this.getSharedFlag(6) : this.hasGlowingTag;
      }
   }

   public Vec2 getRotationVector() {
      return new Vec2(this.getXRot(), this.getYRot());
   }

   public String getScoreboardName() {
      return this.stringUUID;
   }

   public float getPickRadius() {
      b var1 = new b(true);
      JB var2 = new JB(su.f(this));
      var2.R();
      if (var2.q()) {
         var1.d(var2.G());
      }

      return var1.a() ? (Float)var1.b() : 0.0F;
   }

   protected boolean considersEntityAsAlly(Entity var1) {
      return this.isAlliedTo(var1.getTeam());
   }

   public float getPercentFrozen() {
      int var1 = this.getTicksRequiredToFreeze();
      return (float)Math.min(this.getTicksFrozen(), var1) / var1;
   }

   public boolean isShiftKeyDown() {
      return this.getSharedFlag(1);
   }

   public final void moveOrInterpolateTo(Optional<Vec3> var1, Optional<Float> var2, Optional<Float> var3) {
      InterpolationHandler var4 = this.getInterpolation();
      if (var4 != null) {
         var4.interpolateTo(var1.orElse(var4.position()), var2.orElse(var4.yRot()), var3.orElse(var4.xRot()));
      } else {
         var1.ifPresent(this::setPos);
         var2.ifPresent(var1x -> this.setYRot(var1x % 360.0F));
         var3.ifPresent(var1x -> this.setXRot(var1x % 360.0F));
      }
   }

   public final void moveOrInterpolateTo(float var1, float var2) {
      this.moveOrInterpolateTo(Optional.empty(), Optional.of(var1), Optional.of(var2));
   }

   public final void moveOrInterpolateTo(Vec3 var1) {
      this.moveOrInterpolateTo(Optional.of(var1), Optional.empty(), Optional.empty());
   }

   public final void moveOrInterpolateTo(Vec3 var1, float var2, float var3) {
      this.moveOrInterpolateTo(Optional.of(var1), Optional.of(var2), Optional.of(var3));
   }

   public Vec3 getHeadLookAngle() {
      return this.calculateViewVector(this.getXRot(), this.getYHeadRot());
   }

   public void setSprinting(boolean var1) {
      this.setSharedFlag(3, var1);
   }

   public boolean canUsePortal(boolean var1) {
      return (var1 || !this.isPassenger()) && this.isAlive();
   }

   public boolean isVisuallyCrawling() {
      return this.isVisuallySwimming()
         && !this.modifyExpressionValue$zca000$fabric_content_registries_v0$checkCustomFluids/* $VF was: modifyExpressionValue$zca000$fabric-content-registries-v0$checkCustomFluids */(
            this.isInWater()
         );
   }

   public boolean isInvisibleTo(Player var1) {
      if (var1.isSpectator()) {
         return false;
      }

      PlayerTeam var2 = this.getTeam();
      return var2 != null && var1 != null && var1.getTeam() == var2 && var2.canSeeFriendlyInvisibles() ? false : this.isInvisible();
   }

   public int getTicksRequiredToFreeze() {
      return 140;
   }

   protected void removePassenger(Entity var1) {
      if (var1.getVehicle() == this) {
         throw new IllegalStateException("Use x.stopRiding(y), not y.removePassenger(x)");
      }

      if (this.passengers.size() == 1 && this.passengers.get(0) == var1) {
         this.passengers = ImmutableList.of();
      } else {
         this.passengers = this.passengers.stream().filter(var1x -> var1x != var1).collect(ImmutableList.toImmutableList());
      }

      var1.boardingCooldown = 60;
   }

   public boolean isFullyFrozen() {
      return this.getTicksFrozen() >= this.getTicksRequiredToFreeze();
   }

   public InterpolationHandler getInterpolation() {
      return null;
   }

   public void setInvulnerable(boolean var1) {
      this.invulnerable = var1;
   }

   protected static void sendBubbleColumnParticles(Level var0, BlockPos var1) {
      if (var0 instanceof ServerLevel var2) {
         RandomSource var3 = var0.getRandom();

         for (int var4 = 0; var4 < 2; var4++) {
            var2.sendParticles(ParticleTypes.SPLASH, var1.getX() + var3.nextDouble(), var1.getY() + 1, var1.getZ() + var3.nextDouble(), 1, 0.0, 0.0, 0.0, 1.0);
            var2.sendParticles(ParticleTypes.BUBBLE, var1.getX() + var3.nextDouble(), var1.getY() + 1, var1.getZ() + var3.nextDouble(), 1, 0.0, 0.01, 0.0, 0.2);
         }
      }
   }

   public void copyPosition(Entity var1) {
      this.snapTo(var1.getX(), var1.getY(), var1.getZ(), var1.getYRot(), var1.getXRot());
   }

   public void restoreFrom(Entity var1) {
      ScopedCollector var2 = new ScopedCollector(this.problemPath(), LOGGER);

      try {
         TagValueOutput var3 = TagValueOutput.createWithContext(var2, var1.registryAccess());
         var1.saveWithoutId(var3);
         this.load(TagValueInput.create(var2, this.registryAccess(), var3.buildResult()));
      } catch (Throwable var6) {
         try {
            var2.close();
         } catch (Throwable var5) {
            var6.addSuppressed(var5);
         }

         throw var6;
      }

      var2.close();
      this.portalCooldown = var1.portalCooldown;
      this.portalProcess = var1.portalProcess;
   }

   public PathElement problemPath() {
      return new EntityPathElement(this);
   }

   private static Component removeAction(Component var0) {
      MutableComponent var1 = var0.plainCopy().setStyle(var0.getStyle().withClickEvent(null));

      for (Component var3 : var0.getSiblings()) {
         var1.append(removeAction(var3));
      }

      return var1;
   }

   public Iterable<Entity> getIndirectPassengers() {
      return () -> this.getIndirectPassengersStream().iterator();
   }

   public Vec3 getRelativePortalPosition(Axis var1, FoundRectangle var2) {
      return PortalShape.getRelativePosition(var2, var1, this.position(), this.getDimensions(this.getPose()));
   }

   protected static void handleOnAboveBubbleColumn(Entity var0, boolean var1, BlockPos var2) {
      Vec3 var3 = var0.getDeltaMovement();
      double var4;
      if (var1) {
         var4 = Math.max(-0.9, var3.y - 0.03);
      } else {
         var4 = Math.min(1.8, var3.y + 0.1);
      }

      var0.setDeltaMovement(var3.x, var4, var3.z);
      sendBubbleColumnParticles(var0.level, var2);
   }

   public void teleportSetPosition(PositionMoveRotation var1, PositionMoveRotation var2, Set<Relative> var3) {
      PositionMoveRotation var4 = PositionMoveRotation.calculateAbsolute(var1, var2, var3);
      this.setPosRaw(var4.position().x, var4.position().y, var4.position().z);
      this.setYRot(var4.yRot());
      this.setYHeadRot(var4.yRot());
      this.setXRot(var4.xRot());
      this.reapplyPosition();
      this.setOldPosAndRot();
      this.setDeltaMovement(var4.deltaMovement());
      this.clearMovementThisTick();
   }

   public void teleportSetPosition(PositionMoveRotation var1, Set<Relative> var2) {
      this.teleportSetPosition(PositionMoveRotation.of(this), var1, var2);
   }

   public void forceSetRotation(float var1, boolean var2, float var3, boolean var4) {
      Set var5 = Relative.rotation(var2, var4);
      PositionMoveRotation var6 = PositionMoveRotation.of(this);
      PositionMoveRotation var7 = var6.withRotation(var1, var3);
      PositionMoveRotation var8 = PositionMoveRotation.calculateAbsolute(var6, var7, var5);
      this.setYRot(var8.yRot());
      this.setYHeadRot(var8.yRot());
      this.setXRot(var8.xRot());
      this.setOldRot();
   }

   public int getMaxFallDistance() {
      return 3;
   }

   public boolean shouldBlockExplode(Explosion var1, BlockGetter var2, BlockPos var3, BlockState var4, float var5) {
      return true;
   }

   protected void moveTowardsClosestSpace(double var1, double var3, double var5) {
      BlockPos var7 = BlockPos.containing(var1, var3, var5);
      Vec3 var8 = new Vec3(var1 - var7.getX(), var3 - var7.getY(), var5 - var7.getZ());
      MutableBlockPos var9 = new MutableBlockPos();
      Direction var10 = Direction.UP;
      double var11 = Double.MAX_VALUE;

      for (Direction var16 : new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.UP}) {
         var9.setWithOffset(var7, var16);
         if (!this.level().getBlockState(var9).isCollisionShapeFullBlock(this.level(), var9)) {
            double var17 = var8.get(var16.getAxis());
            double var19 = var16.getAxisDirection() == AxisDirection.POSITIVE ? 1.0 - var17 : var17;
            if (var19 < var11) {
               var11 = var19;
               var10 = var16;
            }
         }
      }

      float var21 = this.random.nextFloat() * 0.2F + 0.1F;
      float var22 = var10.getAxisDirection().getStep();
      Vec3 var23 = this.getDeltaMovement().scale(0.75);
      if (var10.getAxis() == Axis.X) {
         this.setDeltaMovement(var22 * var21, var23.y, var23.z);
      } else if (var10.getAxis() == Axis.Y) {
         this.setDeltaMovement(var23.x, var22 * var21, var23.z);
      } else if (var10.getAxis() == Axis.Z) {
         this.setDeltaMovement(var23.x, var23.y, var22 * var21);
      }
   }

   public boolean skipAttackInteraction(Entity var1) {
      return false;
   }

   protected static void handleOnInsideBubbleColumn(Entity var0, boolean var1) {
      Vec3 var2 = var0.getDeltaMovement();
      double var3;
      if (var1) {
         var3 = Math.max(-0.3, var2.y - 0.03);
      } else {
         var3 = Math.min(0.7, var2.y + 0.06);
      }

      var0.setDeltaMovement(var2.x, var3, var2.z);
      var0.resetFallDistance();
   }

   protected final boolean isInvulnerableToBase(DamageSource var1) {
      return this.isRemoved()
         || this.invulnerable && !var1.is(DamageTypeTags.BYPASSES_INVULNERABILITY) && !var1.isCreativePlayer()
         || var1.is(DamageTypeTags.IS_FIRE) && this.fireImmune()
         || var1.is(DamageTypeTags.IS_FALL) && this.is(EntityTypeTags.FALL_DAMAGE_IMMUNE);
   }

   private Entity teleportCrossDimension(ServerLevel var1, ServerLevel var2, TeleportTransition var3) {
      List var4 = this.getPassengers();
      ArrayList var5 = new ArrayList(var4.size());
      this.ejectPassengers();

      for (Entity var7 : var4) {
         Entity var8 = var7.teleport(this.calculatePassengerTransition(var3, var7));
         if (var8 != null) {
            var5.add(var8);
         }
      }

      ProfilerFiller var10 = Profiler.get();
      var10.push("teleportCrossDimension");
      Entity var11 = this.getType().create(var2, EntitySpawnReason.DIMENSION_TRAVEL);
      if (var11 == null) {
         var10.pop();
         return null;
      }

      var11.restoreFrom(this);
      this.removeAfterChangingDimensions();
      var11.teleportSetPosition(PositionMoveRotation.of(this), PositionMoveRotation.of(var3), var3.relatives());
      var2.addDuringTeleport(var11);

      for (Entity var9 : var5) {
         var9.startRiding(var11, true, false);
      }

      var2.resetEmptyTime();
      var3.postTeleportTransition().onTransition(var11);
      this.teleportSpectators(var3, var1);
      var10.pop();
      return var11;
   }

   public void makeStuckInBlock(BlockState var1, Vec3 var2) {
      b var3 = new b(true);
      var1 = var1;
      var2 = var2;
      if (this == V3.p.player && var1.is(Blocks.SWEET_BERRY_BUSH)) {
         uM var4 = _P.H(uM.class);
         if (var4 != null && var4.L() && var4.s().P()) {
            var3.c(true);
         }
      }

      if (!var3.a()) {
         this.resetFallDistance();
         this.stuckSpeedMultiplier = var2;
      }
   }

   private Entity teleportSameDimension(ServerLevel var1, TeleportTransition var2) {
      for (Entity var4 : this.getPassengers()) {
         var4.teleport(this.calculatePassengerTransition(var2, var4));
      }

      ProfilerFiller var5 = Profiler.get();
      var5.push("teleportSameDimension");
      this.teleportSetPosition(PositionMoveRotation.of(var2), var2.relatives());
      if (!var2.asPassenger()) {
         this.sendTeleportTransitionToRidingPlayers(var2);
      }

      var2.postTeleportTransition().onTransition(this);
      var5.pop();
      return this;
   }

   protected void teleportSpectators(TeleportTransition var1, ServerLevel var2) {
      for (ServerPlayer var5 : List.copyOf(var2.players())) {
         if (var5.getCamera() == this) {
            var5.teleport(var1);
            var5.setCamera(null);
         }
      }
   }

   public boolean killedEntity(ServerLevel var1, LivingEntity var2, DamageSource var3) {
      return true;
   }

   public boolean isAttackable() {
      return true;
   }

   public void placePortalTicket(BlockPos var1) {
      if (this.level() instanceof ServerLevel var2) {
         var2.getChunkSource().addTicketWithRadius(TicketType.PORTAL, ChunkPos.containing(var1), 3);
      }
   }

   public boolean isInvulnerable() {
      return this.invulnerable;
   }

   public void onInsideBubbleColumn(boolean var1) {
      handleOnInsideBubbleColumn(this, var1);
   }

   public void onAboveBubbleColumn(boolean var1, BlockPos var2) {
      handleOnAboveBubbleColumn(this, var1, var2);
   }

   public static double getViewScale() {
      return viewScale;
   }

   public Component belowNameDisplay() {
      Scoreboard var1 = this.level().getScoreboard();
      Objective var2 = var1.getDisplayObjective(DisplaySlot.BELOW_NAME);
      if (var2 != null) {
         ReadOnlyScoreInfo var3 = var1.getPlayerScoreInfo(this, var2);
         if (var3 != null) {
            MutableComponent var4 = var3.formatValue(var2.numberFormatOrDefault(StyledFormat.NO_STYLE));
            return Component.empty().append(var4).append(CommonComponents.SPACE).append(var2.getDisplayName());
         }
      }

      return null;
   }

   public boolean isIgnoringBlockTriggers() {
      return false;
   }

   public boolean displayFireAnimation() {
      return this.isOnFire() && !this.isSpectator();
   }

   public boolean shouldShowName() {
      return this.isCustomNameVisible();
   }

   public Direction getDirection() {
      Entity var1 = this;
      return Direction.fromYRot(P2.Z(var1));
   }

   public void startSeenByPlayer(ServerPlayer var1) {
   }

   public void refreshDimensions() {
      EntityDimensions var1 = this.dimensions;
      Pose var2 = this.getPose();
      EntityDimensions var3 = this.getDimensions(var2);
      this.dimensions = var3;
      this.eyeHeight = var3.eyeHeight();
      this.reapplyPosition();
      boolean var4 = var3.width() <= 4.0F && var3.height() <= 4.0F;
      if (!this.level.isClientSide()
         && !this.firstTick
         && !this.noPhysics
         && var4
         && (var3.width() > var1.width() || var3.height() > var1.height())
         && !(this instanceof Player)) {
         this.fudgePositionAfterSizeChange(var1);
      }
   }

   public final boolean hasControllingPassenger() {
      return this.getControllingPassenger() != null;
   }

   protected HoverEvent createHoverEvent() {
      return new ShowEntity(new EntityTooltipInfo(this.getType(), this.getUUID(), this.getName()));
   }

   public boolean broadcastToPlayer(ServerPlayer var1) {
      return true;
   }

   public void stopSeenByPlayer(ServerPlayer var1) {
   }

   public Entity getRootVehicle() {
      Entity var1 = this;

      while (var1.isPassenger()) {
         var1 = var1.getVehicle();
      }

      return var1;
   }

   @Deprecated
   protected void fixupDimensions() {
      Pose var1 = this.getPose();
      EntityDimensions var2 = this.getDimensions(var1);
      this.dimensions = var2;
      this.eyeHeight = var2.eyeHeight();
   }

   public boolean hasIndirectPassenger(Entity var1) {
      if (!var1.isPassenger()) {
         return false;
      }

      Entity var2 = var1.getVehicle();
      return var2 == this ? true : this.hasIndirectPassenger(var2);
   }

   protected boolean isLocalClientAuthoritative() {
      LivingEntity var1 = this.getControllingPassenger();
      return var1 != null && var1.isLocalClientAuthoritative();
   }

   public boolean isClientAuthoritative() {
      LivingEntity var1 = this.getControllingPassenger();
      return var1 != null && var1.isClientAuthoritative();
   }

   public int countPlayerPassengers() {
      return (int)this.getIndirectPassengersStream().filter(var0 -> var0 instanceof Player).count();
   }

   public Stream<Entity> getSelfAndPassengers() {
      return Stream.concat(Stream.of(this), this.getIndirectPassengersStream());
   }

   public String getStringUUID() {
      return this.stringUUID;
   }

   private void teleportPassengers() {
      this.getSelfAndPassengers().forEach(var0 -> {
         UnmodifiableIterator var1 = var0.passengers.iterator();

         while (var1.hasNext()) {
            Entity var2 = (Entity)var1.next();
            var0.positionRider(var2, Entity::snapTo);
         }
      });
   }

   public void onSyncedDataUpdated(EntityDataAccessor<?> var1) {
      if (DATA_POSE.equals(var1)) {
         this.refreshDimensions();
      }
   }

   public void onSyncedDataUpdated(List<DataValue<?>> var1) {
   }

   public Stream<Entity> getPassengersAndSelf() {
      return Stream.concat(this.passengers.stream().flatMap(Entity::getPassengersAndSelf), Stream.of(this));
   }

   public boolean isEffectiveAi() {
      return this.isLocalInstanceAuthoritative();
   }

   public Entity getControlledVehicle() {
      return this.vehicle != null && this.vehicle.getControllingPassenger() == this ? this.vehicle : null;
   }

   public PushReaction getPistonPushReaction() {
      return PushReaction.NORMAL;
   }

   public double getFluidHeight(TagKey<net.minecraft.world.level.material.Fluid> var1) {
      return this.fluidInteraction.getFluidHeight(var1);
   }

   public boolean ignoreExplosion(Explosion var1) {
      return false;
   }

   public static void setViewScale(double var0) {
      viewScale = var0;
   }

   public double getFluidJumpThreshold() {
      return this.getEyeHeight() < 0.4 ? 0.0 : 0.4;
   }

   public Packet<ClientGamePacketListener> getAddEntityPacket(ServerEntity var1) {
      return new ClientboundAddEntityPacket(this, var1);
   }

   public Direction getMotionDirection() {
      return this.getDirection();
   }

   public boolean hasCustomName() {
      return ((Optional)this.entityData.get(DATA_CUSTOM_NAME)).isPresent();
   }

   public float getPreciseBodyRotation(float var1) {
      return Mth.lerp(var1, this.yRotO, this.yRot);
   }

   public Event onAttachedSet(AttachmentType var1) {
      if (this.attachedChangedListeners == null) {
         this.attachedChangedListeners = new IdentityHashMap();
      }

      return this.attachedChangedListeners.computeIfAbsent(var1, var0 -> EventFactory.createArrayBacked(OnAttachedSet.class, var0x -> (var1x, var2) -> {
         for (OnAttachedSet var6 : var0x) {
            var6.onAttachedSet(var1x, var2);
         }
      }));
   }

   public boolean fabric_shouldTryToSync() {
      return !this.level().isClientSide();
   }

   public AttachmentTargetInfo fabric_getSyncTargetInfo() {
      return new EntityTarget(this.id);
   }

   private void acknowledgeSyncedEntry(AttachmentType var1, AttachmentChange var2) {
      if (var2 == null) {
         if (this.syncedAttachments == null) {
            return;
         }

         this.syncedAttachments.remove(var1);
         if (this.fabric_shouldDeferSync()) {
            if (this.deferredSyncedAttachments == null) {
               this.deferredSyncedAttachments = Collections.newSetFromMap(new IdentityHashMap());
            }

            this.deferredSyncedAttachments.add(var1);
         }
      } else {
         if (this.syncedAttachments == null) {
            this.syncedAttachments = new IdentityHashMap();
         }

         this.syncedAttachments.put(var1, var2);
         if (this.fabric_shouldDeferSync()) {
            if (this.deferredSyncedAttachments == null) {
               this.deferredSyncedAttachments = Collections.newSetFromMap(new IdentityHashMap());
            }

            this.deferredSyncedAttachments.add(var1);
         }
      }
   }

   public void fabric_syncChange(AttachmentType var1, AttachmentChange var2) {
      if (!this.level().isClientSide()) {
         AttachmentSyncPredicate var3 = ((AttachmentTypeImpl)var1).syncPredicate();
         if (this instanceof ServerPlayer var4 && var3.test(this, var4)) {
            AttachmentSync.trySync(var2, var4);
         }

         PlayerLookup.tracking(this).forEach(var3x -> {
            if (var3.test(this, var3x)) {
               AttachmentSync.trySync(var2, var3x);
            }
         });
      }
   }

   public Object setAttached(AttachmentType var1, Object var2) {
      Object var3;
      if (var2 == null) {
         var3 = this.dataAttachments == null ? null : this.dataAttachments.remove(var1);
      } else {
         if (this.dataAttachments == null) {
            this.dataAttachments = new IdentityHashMap();
         }

         var3 = this.dataAttachments.put(var1, var2);
      }

      if (this.attachedChangedListeners != null) {
         Event var4 = (Event)this.attachedChangedListeners.get(var1);
         if (var4 != null) {
            ((OnAttachedSet)var4.invoker()).onAttachedSet(var3, var2);
         }
      }

      if (!Objects.equals(var3, var2)) {
         this.fabric_markChanged(var1);
         if (this.fabric_shouldTryToSync() && var1.isSynced()) {
            AttachmentChange var5 = new AttachmentChange(this.fabric_getSyncTargetInfo(), var1, var2);
            this.acknowledgeSyncedEntry(var1, var2 == null ? null : var5);
            this.fabric_syncChange(var1, var5);
         }
      }

      return var3;
   }

   public Vec3 getRopeHoldPosition(float var1) {
      return this.getPosition(var1).add(0.0, this.eyeHeight * 0.7, 0.0);
   }

   public void notifyLeashHolder(Leashable var1) {
   }

   public Vec3[] getQuadLeashHolderOffsets() {
      return Leashable.createQuadLeashOffsets(this, 0.0, 0.5, 0.5, 0.0);
   }

   public ItemStack getWeaponItem() {
      return null;
   }

   public Vec3 trackingPosition() {
      return this.position();
   }

   public void recreateFromPacket(ClientboundAddEntityPacket var1) {
      int var2 = var1.getId();
      double var3 = var1.getX();
      double var5 = var1.getY();
      double var7 = var1.getZ();
      this.syncPacketPositionCodec(var3, var5, var7);
      this.snapTo(var3, var5, var7, var1.getYRot(), var1.getXRot());
      this.setId(var2);
      this.setUUID(var1.getUUID());
      this.setDeltaMovement(var1.getMovement());
   }

   protected void unsetRemoved() {
      this.removalReason = null;
   }

   public boolean mayInteract(ServerLevel var1, BlockPos var2) {
      return true;
   }

   public void setIsInPowderSnow(boolean var1) {
      this.isInPowderSnow = var1;
   }

   public boolean isFlyingVehicle() {
      return false;
   }

   public void notifyLeasheeRemoved(Leashable var1) {
   }

   public BlockState getInBlockState() {
      if (this.inBlockState == null) {
         this.inBlockState = this.level().getBlockState(this.blockPosition());
      }

      return this.inBlockState;
   }

   public boolean supportQuadLeashAsHolder() {
      return false;
   }

   public ItemStack getPickResult() {
      return null;
   }

   public void addDeltaMovement(Vec3 var1) {
      if (var1.isFinite()) {
         this.setDeltaMovement(this.getDeltaMovement().add(var1));
      }
   }

   public boolean isAlwaysTicking() {
      return false;
   }

   protected void applyImplicitComponents(DataComponentGetter var1) {
      this.applyImplicitComponentIfPresent(var1, DataComponents.CUSTOM_NAME);
      this.applyImplicitComponentIfPresent(var1, DataComponents.CUSTOM_DATA);
   }

   public void setLevelCallback(EntityInLevelCallback var1) {
      this.levelCallback = var1;
   }

   @Contract("_,!null->!null;_,_->_")
   protected static <T> T castComponentValue(DataComponentType<T> var0, Object var1) {
      return (T)var1;
   }

   public void registerDebugValues(ServerLevel var1, Registration var2) {
      this.handler$zef000$fabric_debug_api_v1$addDebugValues/* $VF was: handler$zef000$fabric-debug-api-v1$addDebugValues */(var1, var2, null);
   }

   protected <T> boolean applyImplicitComponent(DataComponentType<T> var1, T var2) {
      if (var1 == DataComponents.CUSTOM_NAME) {
         this.setCustomName(castComponentValue(DataComponents.CUSTOM_NAME, var2));
         return true;
      } else if (var1 == DataComponents.CUSTOM_DATA) {
         this.customData = castComponentValue(DataComponents.CUSTOM_DATA, var2);
         return true;
      } else {
         return false;
      }
   }

   public AABB getFluidInteractionBox() {
      double var1 = 0.001;
      AABB var3 = this.getBoundingBox().deflate(0.001);
      Entity var4 = this.getVehicle();
      if (var4 != null) {
         var3 = var4.modifyPassengerFluidInteractionBox(var3);
      }

      return var3;
   }

   public boolean shouldBeSaved() {
      if (this.removalReason != null && !this.removalReason.shouldSave()) {
         return false;
      } else {
         return this.isPassenger() ? false : !this.isVehicle() || !this.hasExactlyOnePlayerPassenger();
      }
   }

   public void checkDespawn() {
   }

   public Vec3 getKnownSpeed() {
      return this.getControllingPassenger() instanceof Player var1 && this.isAlive() ? var1.getKnownSpeed() : this.lastKnownSpeed;
   }

   public Object getAttached(AttachmentType var1) {
      return this.dataAttachments == null ? null : this.dataAttachments.get(var1);
   }

   public Vec3 getKnownMovement() {
      return this.getControllingPassenger() instanceof Player var1 && this.isAlive() ? var1.getKnownMovement() : this.getDeltaMovement();
   }

   public void fabric_setSpawnReason(EntitySpawnReason var1) {
      this.fabric_spawnReason = var1;
   }

   public Map fabric_getAttachments() {
      return this.dataAttachments;
   }

   public void fabric_setLoadedFromDisk(boolean var1) {
      this.fabric_isLoadedFromDisk = var1;
   }

   public EntitySpawnReason spawnReason() {
      return this.fabric_spawnReason;
   }

   private void acknowledgeSynced(AttachmentType var1, Object var2) {
      this.acknowledgeSyncedEntry(var1, new AttachmentChange(this.fabric_getSyncTargetInfo(), var1, var2));
   }

   public RegistryAccess fabric_getRegistryAccess() {
      return this.level().registryAccess();
   }

   public boolean hasAttached(AttachmentType var1) {
      return this.dataAttachments != null && this.dataAttachments.containsKey(var1);
   }

   public PermissionContext getPermissionContext() {
      return this.context;
   }

   public void fabric_updateSyncTarget(AttachmentTargetInfo var1, AttachmentTargetInfo var2) {
      if (this.syncedAttachments != null) {
         this.syncedAttachments.replaceAll((var2x, var3) -> var3.targetInfo().equals(var1) ? var3.withNewTarget(var2) : var3);
      }
   }

   public boolean isLoadedFromDisk() {
      return this.fabric_isLoadedFromDisk;
   }

   public void callDoWaterSplashEffect() {
      this.doWaterSplashEffect();
   }

   public boolean hasMovedHorizontallyRecently() {
      return Math.abs(this.lastKnownSpeed.horizontalDistance()) > 1.0E-5F;
   }

   private void applyMovementEmissionAndPlaySound(MovementEmission var1, Vec3 var2, BlockPos var3, BlockState var4) {
      float var5 = 0.6F;
      float var6 = (float)(var2.length() * 0.6F);
      float var7 = (float)(var2.horizontalDistance() * 0.6F);
      BlockPos var8 = this.getOnPos();
      BlockState var9 = this.level().getBlockState(var8);
      boolean var10 = this.isStateClimbable(var9);
      this.moveDist += var10 ? var6 : var7;
      this.flyDist += var6;
      if (this.moveDist > this.nextStep && !var9.isAir()) {
         boolean var11 = var8.equals(var3);
         boolean var12 = this.vibrationAndSoundEffectsFromBlock(var3, var4, var1.emitsSounds(), var11, var2);
         if (!var11) {
            var12 |= this.vibrationAndSoundEffectsFromBlock(var8, var9, false, var1.emitsEvents(), var2);
         }

         if (var12) {
            this.nextStep = this.nextStep();
         } else if (this.isInWater()) {
            this.nextStep = this.nextStep();
            if (var1.emitsSounds()) {
               this.waterSwimSound();
            }

            if (var1.emitsEvents()) {
               this.gameEvent(GameEvent.SWIM);
            }
         }
      } else if (var9.isAir()) {
         this.processFlappingMovement();
      }
   }

   protected void applyEffectsFromBlocksForLastMovements() {
      this.applyEffectsFromBlocks(this.finalMovementsThisTick);
   }

   public void removeLatestMovementRecording() {
      if (!this.movementThisTick.isEmpty()) {
         this.movementThisTick.removeLast();
      }
   }

   protected void playEntityOnFireExtinguishedSound() {
      if (!this.level.isClientSide()) {
         this.level()
            .playSound(
               null,
               this.getX(),
               this.getY(),
               this.getZ(),
               SoundEvents.GENERIC_EXTINGUISH_FIRE,
               this.getSoundSource(),
               0.7F,
               1.6F + (this.random.nextFloat() - this.random.nextFloat()) * 0.4F
            );
      }
   }

   public final boolean isLocalInstanceAuthoritative() {
      return this.level.isClientSide() ? this.isLocalClientAuthoritative() : !this.isClientAuthoritative();
   }

   public BlockPos getBlockPosBelowThatAffectsMyMovement() {
      return this.getOnPos(0.500001F);
   }

   private boolean vibrationAndSoundEffectsFromBlock(BlockPos var1, BlockState var2, boolean var3, boolean var4, Vec3 var5) {
      if (var2.isAir()) {
         return false;
      }

      boolean var6 = this.isStateClimbable(var2);
      if ((this.onGround() || var6 || this.isCrouching() && var5.y == 0.0 || this.isOnRails()) && !this.isSwimming()) {
         if (var3) {
            this.walkingStepSound(var1, var2);
         }

         if (var4) {
            this.level().gameEvent(GameEvent.STEP, this.position(), Context.of(this, var2));
         }

         return true;
      } else {
         return false;
      }
   }

   private double applyPistonMovementRestriction(Axis var1, double var2) {
      int var4 = var1.ordinal();
      double var5 = Mth.clamp(var2 + this.pistonDeltas[var4], -0.51, 0.51);
      var2 = var5 - this.pistonDeltas[var4];
      this.pistonDeltas[var4] = var5;
      return var2;
   }

   private static List<VoxelShape> collectCollidersIgnoringWorldBorder(CollisionContext var0, Level var1, List<VoxelShape> var2, AABB var3) {
      com.google.common.collect.ImmutableList.Builder var4 = ImmutableList.builderWithExpectedSize(var2.size() + 1);
      if (!var2.isEmpty()) {
         var4.addAll(var2);
      }

      var4.addAll(var1.getBlockCollisionsFromContext(var0, var3));
      return var4.build();
   }

   private static List<VoxelShape> collectCollidersIgnoringWorldBorder(Entity var0, Level var1, List<VoxelShape> var2, AABB var3) {
      com.google.common.collect.ImmutableList.Builder var4 = ImmutableList.builderWithExpectedSize(var2.size() + 1);
      if (!var2.isEmpty()) {
         var4.addAll(var2);
      }

      WorldBorder var5 = var1.getWorldBorder();
      boolean var6 = var0 != null && var5.isInsideCloseToBorder(var0, var3);
      if (var6) {
         var4.add(var5.getCollisionShape());
      }

      var4.addAll(var1.getBlockCollisions(var0, var3));
      return var4.build();
   }

   private static float[] collectCandidateStepUpHeights(AABB var0, List<VoxelShape> var1, float var2, float var3) {
      FloatArraySet var4 = new FloatArraySet(4);

      for (VoxelShape var6 : var1) {
         DoubleList var7 = var6.getCoords(Axis.Y);
         DoubleListIterator var8 = var7.iterator();

         while (var8.hasNext()) {
            double var9 = (Double)var8.next();
            float var11 = (float)(var9 - var0.minY);
            if (!(var11 < 0.0F) && var11 != var3) {
               if (var11 > var2) {
                  break;
               }

               var4.add(var11);
            }
         }
      }

      float[] var12 = var4.toFloatArray();
      FloatArrays.unstableSort(var12);
      return var12;
   }

   private void restituteMovementAfterCollisions(BlockState var1, boolean var2, boolean var3, Vec3 var4) {
      double var5 = this.isSuppressingBounce() ? 0.0 : this.getEntityBounciness();
      Vec3 var7 = this.getDeltaMovement();
      Vec3 var8 = var7;
      if (var2) {
         var8 = var8.with(Axis.X, -var7.x * var5);
      }

      if (var3) {
         var8 = var8.with(Axis.Z, -var7.z * var5);
      }

      boolean var9 = var5 > 0.0 && (var2 || var3);
      if (this.verticalCollision) {
         if (this.verticalCollisionBelow) {
            var5 = !(-var7.y < this.getEffectiveGravity()) && !this.isSuppressingBounce() && !var1.is(BlockTags.SUPPRESSES_BOUNCE)
               ? Math.max(var5, this.getBlockBounciness(var1.getBlock()))
               : 0.0;
         }

         double var10;
         double var12;
         if (var5 > 0.0) {
            double var14 = var4.y / var7.y;
            var10 = var14 * this.getEffectiveGravity();
            var12 = Mth.lerp(var14, 1.0, this.getAirDrag());
            var9 = true;
         } else {
            var10 = 0.0;
            var12 = 1.0;
         }

         var8 = var8.with(Axis.Y, (var10 - var7.y) * var12 * var5);
      }

      if (var9) {
         this.gameEvent(GameEvent.BOUNCE);
         this.syncPosition = true;
      }

      this.setDeltaMovement(var8);
   }

   public boolean onGround() {
      return this.onGround;
   }

   protected float nextStep() {
      return (int)this.moveDist + 1;
   }

   public boolean isOnRails() {
      return false;
   }

   public boolean isVehicle() {
      return !this.passengers.isEmpty();
   }

   public Pose getPose() {
      return (Pose)this.entityData.get(DATA_POSE);
   }

   public final void setRemoved(RemovalReason var1) {
      if (this.removalReason == null) {
         this.removalReason = var1;
      }

      if (this.removalReason.shouldDestroy()) {
         this.stopRiding();
      }

      this.getPassengers().forEach(Entity::stopRiding);
      this.levelCallback.onRemove(var1);
      this.onRemoval(var1);
   }

   public void turn(double var1, double var3) {
      b var7 = new b(true);
      if (this == V3.p.player) {
         u9 var8 = _P.H(u9.class);
         if (var8 != null && var8.L()) {
            var8.w(var1, var3);
            var7.c(true);
         }
      }

      if (!var7.a()) {
         float var5 = (float)var3 * 0.15F;
         float var6 = (float)var1 * 0.15F;
         this.setXRot(this.getXRot() + var5);
         this.setYRot(this.getYRot() + var6);
         this.setXRot(Mth.clamp(this.getXRot(), -90.0F, 90.0F));
         this.xRotO += var5;
         this.yRotO += var6;
         this.xRotO = Mth.clamp(this.xRotO, -90.0F, 90.0F);
         if (this.vehicle != null) {
            this.vehicle.onPassengerTurned(this);
         }
      }
   }

   public Set<String> entityTags() {
      return this.tags;
   }

   public BlockPos getOnPos() {
      return this.getOnPos(1.0E-5F);
   }

   protected BlockPos getOnPos(float var1) {
      if (this.mainSupportingBlockPos.isPresent()) {
         BlockPos var5 = this.mainSupportingBlockPos.get();
         if (!(var1 > 1.0E-5F)) {
            return var5;
         }

         BlockState var6 = this.level().getBlockState(var5);
         return (!(var1 <= 0.5) || !var6.is(BlockTags.FENCES)) && !var6.is(BlockTags.WALLS) && !(var6.getBlock() instanceof FenceGateBlock)
            ? var5.atY(Mth.floor(this.position.y - var1))
            : var5;
      } else {
         int var2 = Mth.floor(this.position.x);
         int var3 = Mth.floor(this.position.y - var1);
         int var4 = Mth.floor(this.position.z);
         return new BlockPos(var2, var3, var4);
      }
   }

   public boolean isOnFire() {
      boolean var1 = this.level() != null && this.level().isClientSide();
      return !this.fireImmune() && (this.remainingFireTicks > 0 || var1 && this.getSharedFlag(0));
   }

   protected void setRot(float var1, float var2) {
      this.setYRot(var1 % 360.0F);
      this.setXRot(var2 % 360.0F);
   }

   public PlayerTeam getTeam() {
      return this.level().getScoreboard().getPlayersTeam(this.getScoreboardName());
   }

   public boolean addTag(String var1) {
      return this.tags.size() >= 1024 ? false : this.tags.add(var1);
   }

   public boolean hasPose(Pose var1) {
      return this.getPose() == var1;
   }

   public void clearFire() {
      this.setRemainingFireTicks(Math.min(0, this.getRemainingFireTicks()));
   }

   public boolean isInLava() {
      b var1 = new b(true);
      uE var2 = _P.H(uE.class);
      if (this == V3.p.player && var2 != null && var2.L()) {
         var1.d(false);
      }

      return var1.a() ? (Boolean)var1.b() : !this.firstTick && this.fluidInteraction.isInFluid(FluidTags.LAVA);
   }

   public void setPos(double var1, double var3, double var5) {
      this.setPosRaw(var1, var3, var5);
      this.setBoundingBox(this.makeBoundingBox());
   }

   public final void setPos(Vec3 var1) {
      this.setPos(var1.x(), var1.y(), var1.z());
   }

   public final void setPosRaw(double var1, double var3, double var5) {
      if (this.position.x != var1 || this.position.y != var3 || this.position.z != var5) {
         this.position = new Vec3(var1, var3, var5);
         int var7 = Mth.floor(var1);
         int var8 = Mth.floor(var3);
         int var9 = Mth.floor(var5);
         if (var7 != this.blockPosition.getX() || var8 != this.blockPosition.getY() || var9 != this.blockPosition.getZ()) {
            this.blockPosition = new BlockPos(var7, var8, var9);
            this.inBlockState = null;
            if (SectionPos.blockToSectionCoord(var7) != this.chunkPosition.x() || SectionPos.blockToSectionCoord(var9) != this.chunkPosition.z()) {
               this.chunkPosition = ChunkPos.containing(this.blockPosition);
            }
         }

         this.levelCallback.onMove();
         if (!this.firstTick && this.level instanceof ServerLevel var10 && !this.isRemoved()) {
            if (this instanceof WaypointTransmitter var13 && var13.isTransmittingWaypoint()) {
               var10.getWaypointManager().updateWaypoint(var13);
            }

            if (this instanceof ServerPlayer var14 && var14.isReceivingWaypoints() && var14.connection != null) {
               var10.getWaypointManager().updatePlayer(var14);
            }
         }
      }
   }

   public Entity getVehicle() {
      return this.vehicle;
   }

   public void lavaHurt() {
      if (!this.fireImmune()) {
         if (this.level() instanceof ServerLevel var1
            && this.hurtServer(var1, this.damageSources().lava(), 4.0F)
            && this.shouldPlayLavaHurtSound()
            && !this.isSilent()) {
            var1.playSound(
               null, this.getX(), this.getY(), this.getZ(), SoundEvents.GENERIC_BURN, this.getSoundSource(), 0.4F, 2.0F + this.random.nextFloat() * 0.4F
            );
         }
      }
   }

   public final double getGravity() {
      return this.isNoGravity() ? 0.0 : this.getDefaultGravity();
   }

   public void setYRot(float var1) {
      if (!Float.isFinite(var1)) {
         Util.logAndPauseIfInIde("Invalid entity rotation: " + var1 + ", discarding.");
      } else {
         this.yRot = var1;
      }
   }

   public abstract boolean hurtServer(ServerLevel var1, DamageSource var2, float var3);

   public void playSound(SoundEvent var1) {
      if (!this.isSilent()) {
         this.playSound(var1, 1.0F, 1.0F);
      }
   }

   public void playSound(SoundEvent var1, float var2, float var3) {
      if (!this.isSilent()) {
         this.level().playSound(null, this.getX(), this.getY(), this.getZ(), var1, this.getSoundSource(), var2, var3);
      }
   }

   public boolean isInWater() {
      b var1 = new b(true);
      uE var2 = _P.H(uE.class);
      if (this == V3.p.player && var2 != null && var2.L()) {
         var1.d(false);
      }

      return var1.a() ? (Boolean)var1.b() : this.wasTouchingWater;
   }

   public boolean isFreezing() {
      return this.getTicksFrozen() > 0;
   }

   public boolean isSilent() {
      return (Boolean)this.entityData.get(DATA_SILENT);
   }

   public void lavaIgnite() {
      if (!this.fireImmune()) {
         this.igniteForSeconds(15.0F);
      }
   }

   public boolean isFree(double var1, double var3, double var5) {
      return this.isFree(this.getBoundingBox().move(var1, var3, var5));
   }

   private boolean isFree(AABB var1) {
      return this.level().noCollision(this, var1) && !this.level().containsAnyLiquid(var1);
   }

   public final void unRide() {
      if (this.isVehicle()) {
         this.ejectPassengers();
      }

      if (this.isPassenger()) {
         this.stopRiding();
      }
   }

   public float getXRot(float var1) {
      return var1 == 1.0F ? this.getXRot() : Mth.lerp(var1, this.xRotO, this.getXRot());
   }

   public float getXRot() {
      return this.xRot;
   }

   public void baseTick() {
      ProfilerFiller var1 = Profiler.get();
      var1.push("entityBaseTick");
      this.computeSpeed();
      this.inBlockState = null;
      if (this.isPassenger() && this.getVehicle().isRemoved()) {
         this.stopRiding();
      }

      if (this.boardingCooldown > 0) {
         this.boardingCooldown--;
      }

      this.handlePortal();
      if (this.canSpawnSprintParticle()) {
         this.spawnSprintParticle();
      }

      this.wasInPowderSnow = this.isInPowderSnow;
      this.isInPowderSnow = false;
      this.wasEyeInWater = this.isEyeInFluid(FluidTags.WATER);
      this.updateFluidInteraction();
      this.updateSwimming();
      if (this.level() instanceof ServerLevel var2) {
         if (this.remainingFireTicks > 0) {
            if (this.fireImmune()) {
               this.clearFire();
            } else {
               if (this.remainingFireTicks % 20 == 0 && !this.isInLava()) {
                  this.hurtServer(var2, this.damageSources().onFire(), 1.0F);
               }

               this.setRemainingFireTicks(this.remainingFireTicks - 1);
            }
         }
      } else {
         this.clearFire();
      }

      if (this.isInLava()) {
         this.fallDistance *= 0.5;
      }

      this.checkBelowWorld();
      if (!this.level().isClientSide()) {
         this.setSharedFlagOnFire(this.remainingFireTicks > 0);
      }

      this.firstTick = false;
      if (this.level() instanceof ServerLevel var4 && this instanceof Leashable) {
         Leashable.tickLeash(var4, (Entity & Leashable)this);
      }

      var1.pop();
   }

   public void setPose(Pose var1) {
      this.entityData.set(DATA_POSE, var1);
   }

   public void setXRot(float var1) {
      if (!Float.isFinite(var1)) {
         Util.logAndPauseIfInIde("Invalid entity rotation: " + var1 + ", discarding.");
      } else {
         this.xRot = Math.clamp(var1 % 360.0F, -90.0F, 90.0F);
      }
   }

   private boolean isInRain() {
      BlockPos var1 = this.blockPosition();
      return this.level().isRainingAt(var1) || this.level().isRainingAt(BlockPos.containing(var1.getX(), this.getBoundingBox().maxY, var1.getZ()));
   }

   public Holder<EntityType<?>> typeHolder() {
      return this.type.builtInRegistryHolder();
   }

   protected float getAirDrag() {
      return 0.98F;
   }

   public void stopRiding() {
      this.removeVehicle();
   }

   public boolean isInFluid(TagKey var1) {
      if (var1 == FluidTags.WATER) {
         return this.isInWater();
      } else {
         return var1 == FluidTags.LAVA ? this.isInLava() : this.wasTouchingCustomFluid.contains(var1);
      }
   }

   public void absSnapTo(double var1, double var3, double var5, float var7, float var8) {
      this.absSnapTo(var1, var3, var5);
      this.absSnapRotationTo(var7, var8);
   }

   public void absSnapTo(double var1, double var3, double var5) {
      double var7 = Mth.clamp(var1, -3.0E7, 3.0E7);
      double var9 = Mth.clamp(var5, -3.0E7, 3.0E7);
      this.xo = var7;
      this.yo = var3;
      this.zo = var9;
      this.setPos(var7, var3, var9);
   }

   private void setOldPos(Vec3 var1) {
      this.xo = this.xOld = var1.x;
      this.yo = this.yOld = var1.y;
      this.zo = this.zOld = var1.z;
   }

   protected void setOldPos() {
      this.setOldPos(this.position);
   }

   public boolean isSwimming() {
      return this.getSharedFlag(4);
   }

   public boolean isPushable() {
      return false;
   }

   protected void markHurt() {
      this.hurtMarked = true;
   }

   public boolean isInLiquid() {
      return this.modifyReturnValue$zca000$fabric_content_registries_v0$checkForCustomFluids/* $VF was: modifyReturnValue$zca000$fabric-content-registries-v0$checkForCustomFluids */(
         this.isInWater() || this.isInLava()
      );
   }

   public boolean hurtClient(DamageSource var1) {
      return false;
   }

   public float maxUpStep() {
      return 0.0F;
   }

   public double getEyeY() {
      return this.position.y + this.eyeHeight;
   }

   protected boolean isFlapping() {
      return false;
   }

   public final int getBlockZ() {
      return this.blockPosition.getZ();
   }

   public boolean isInClouds() {
      if (ARGB.alpha((Integer)this.level.environmentAttributes().getValue(EnvironmentAttributes.CLOUD_COLOR, this.position())) == 0) {
         return false;
      }

      float var1 = (Float)this.level.environmentAttributes().getValue(EnvironmentAttributes.CLOUD_HEIGHT, this.position());
      if (this.getY() + this.getBbHeight() < var1) {
         return false;
      }

      float var2 = var1 + 4.0F;
      return this.getY() <= var2;
   }

   public void snapTo(Vec3 var1) {
      this.snapTo(var1.x, var1.y, var1.z);
   }

   public void snapTo(Vec3 var1, float var2, float var3) {
      this.snapTo(var1.x, var1.y, var1.z, var2, var3);
   }

   public void snapTo(BlockPos var1, float var2, float var3) {
      this.snapTo(Vec3.atBottomCenterOf(var1), var2, var3);
   }

   public void snapTo(double var1, double var3, double var5) {
      this.snapTo(var1, var3, var5, this.getYRot(), this.getXRot());
   }

   public void snapTo(double var1, double var3, double var5, float var7, float var8) {
      this.setPosRaw(var1, var3, var5);
      this.setYRot(var7);
      this.setXRot(var8);
      this.setOldPosAndRot();
      this.reapplyPosition();
   }

   public void setOldRot() {
      this.setOldRot(this.getYRot(), this.getXRot());
   }

   private void setOldRot(float var1, float var2) {
      this.yRotO = var1;
      this.xRotO = var2;
   }

   public final int getBlockX() {
      return this.blockPosition.getX();
   }

   protected void onFlap() {
   }

   public void setSilent(boolean var1) {
      this.entityData.set(DATA_SILENT, var1);
   }

   protected boolean canRide(Entity var1) {
      return !this.isShiftKeyDown() && this.boardingCooldown <= 0;
   }

   public boolean isDiscrete() {
      return this.isShiftKeyDown();
   }

   public boolean isInWall() {
      if (this.noPhysics) {
         return false;
      }

      float var1 = this.dimensions.width() * 0.8F;
      AABB var2 = AABB.ofSize(this.getEyePosition(), var1, 1.0E-6, var1);
      return BlockPos.betweenClosedStream(var2)
         .anyMatch(
            var2x -> {
               BlockState var3 = this.level().getBlockState(var2x);
               return !var3.isAir()
                  && var3.isSuffocating(this.level(), var2x)
                  && Shapes.joinIsNotEmpty(var3.getCollisionShape(this.level(), var2x).move(var2x), Shapes.create(var2), BooleanOp.AND);
            }
         );
   }

   public boolean isAlliedTo(Team var1) {
      return this.getTeam() != null ? this.getTeam().isAlliedTo(var1) : false;
   }

   public final boolean isAlliedTo(Entity var1) {
      return var1 == null ? false : this == var1 || this.considersEntityAsAlly(var1) || var1.considersEntityAsAlly(this);
   }

   public void thunderHit(ServerLevel var1, LightningBolt var2) {
      this.setRemainingFireTicks(this.remainingFireTicks + 1);
      if (this.remainingFireTicks == 0) {
         this.igniteForSeconds(8.0F);
      }

      this.hurtServer(var1, this.damageSources().lightningBolt(), 5.0F);
   }

   public void lerpMotion(Vec3 var1) {
      this.setDeltaMovement(var1);
   }

   public void lerpHeadTo(float var1, int var2) {
      this.setYHeadRot(var1);
   }

   public UUID getUUID() {
      return this.uuid;
   }

   public InteractionResult interact(Player var1, InteractionHand var2, Vec3 var3) {
      if (!this.level().isClientSide()
         && var1.isSecondaryUseActive()
         && this instanceof Leashable var4
         && var4.canBeLeashed()
         && this.isAlive()
         && !(this instanceof LivingEntity var11 && var11.isBaby())) {
         List var14 = Leashable.leashableInArea(this, var1x -> var1x.getLeashHolder() == var1);
         if (!var14.isEmpty()) {
            boolean var7 = false;

            for (Leashable var9 : var14) {
               if (var9.canHaveALeashAttachedTo(this)) {
                  var9.setLeashedTo(this, true);
                  var7 = true;
               }
            }

            if (var7) {
               this.level().gameEvent(GameEvent.ENTITY_ACTION, this.blockPosition(), Context.of(var1));
               this.playSound(SoundEvents.LEAD_TIED);
               return InteractionResult.SUCCESS_SERVER.withoutItem();
            }
         }
      }

      ItemStack var10 = var1.getItemInHand(var2);
      if (var10.is(Items.SHEARS) && this.shearOffAllLeashConnections(var1)) {
         var10.hurtAndBreak(1, var1, var2);
         return InteractionResult.SUCCESS;
      } else if (this instanceof Mob var12
         && var10.is(Items.SHEARS)
         && var12.canShearEquipment(var1)
         && !var1.isSecondaryUseActive()
         && var12.attemptToShearEquipment(var1, var2, var10)) {
         return InteractionResult.SUCCESS;
      } else {
         if (this.isAlive() && this instanceof Leashable var13) {
            if (var13.getLeashHolder() == var1) {
               if (!this.level().isClientSide()) {
                  if (var1.hasInfiniteMaterials()) {
                     var13.removeLeash();
                  } else {
                     var13.dropLeash();
                  }

                  this.gameEvent(GameEvent.ENTITY_INTERACT, var1);
                  this.playSound(SoundEvents.LEAD_UNTIED);
               }

               return InteractionResult.SUCCESS.withoutItem();
            }

            ItemStack var17 = var1.getItemInHand(var2);
            if (var17.is(Items.LEAD) && !(var13.getLeashHolder() instanceof Player)) {
               if (this.level().isClientSide()) {
                  return InteractionResult.CONSUME;
               }

               if (var13.canHaveALeashAttachedTo(var1)) {
                  if (var13.isLeashed()) {
                     var13.dropLeash();
                  }

                  var13.setLeashedTo(var1, true);
                  this.playSound(SoundEvents.LEAD_TIED);
                  var17.shrink(1);
                  return InteractionResult.SUCCESS_SERVER;
               }
            }
         }

         return InteractionResult.PASS;
      }
   }

   public boolean isPickable() {
      return false;
   }

   public void rideTick() {
      this.setDeltaMovement(Vec3.ZERO);
      this.tick();
      if (this.isPassenger()) {
         this.getVehicle().positionRider(this);
      }
   }

   public Vec3 getForward() {
      return Vec3.directionFromRotation(this.getRotationVector());
   }

   public final float getBbWidth() {
      return this.dimensions.width();
   }

   public double getRandomX(double var1) {
      return this.getX((2.0 * this.random.nextDouble() - 1.0) * var1);
   }

   public double getRandomZ(double var1) {
      return this.getZ((2.0 * this.random.nextDouble() - 1.0) * var1);
   }

   public void dismountTo(double var1, double var3, double var5) {
      this.teleportTo(var1, var3, var5);
   }

   public ProjectileDeflection deflection(Projectile var1) {
      return this.is(EntityTypeTags.DEFLECTS_PROJECTILES) ? ProjectileDeflection.REVERSE : ProjectileDeflection.NONE;
   }

   public boolean canFreeze() {
      return !this.is(EntityTypeTags.FREEZE_IMMUNE_ENTITY_TYPES);
   }

   public final int getBlockY() {
      return this.blockPosition.getY();
   }

   public boolean canSprint() {
      return false;
   }

   public double getRandomY() {
      return this.getY(this.random.nextDouble());
   }

   public double getRandomY(double var1) {
      return this.getY((2.0 * this.random.nextDouble() - 1.0) * var1);
   }

   public void teleportTo(double var1, double var3, double var5) {
      if (this.level() instanceof ServerLevel) {
         this.snapTo(var1, var3, var5, this.getYRot(), this.getXRot());
         this.teleportPassengers();
      }
   }

   public boolean teleportTo(ServerLevel var1, double var2, double var4, double var6, Set<Relative> var8, float var9, float var10, boolean var11) {
      Entity var12 = this.teleport(new TeleportTransition(var1, new Vec3(var2, var4, var6), Vec3.ZERO, var9, var10, var8, TeleportTransition.DO_NOTHING));
      return var12 != null;
   }

   public void onRemoval(RemovalReason var1) {
   }

   public boolean fireImmune() {
      return this.getType().fireImmune();
   }

   @Deprecated
   public final void hurt(DamageSource var1, float var2) {
      if (this.level instanceof ServerLevel var3) {
         this.hurtServer(var3, var1, var2);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public float mirror(Mirror var1) {
      float var2 = Mth.wrapDegrees(this.getYRot());

      return switch (1.$SwitchMap$net$minecraft$world$level$block$Mirror[var1.ordinal()]) {
         case 1 -> -var2;
         case 2 -> 180.0F - var2;
         default -> var2;
      };
   }

   public void gameEvent(Holder<GameEvent> var1, Entity var2) {
      this.level().gameEvent(var2, var1, this.position);
   }

   public void gameEvent(Holder<GameEvent> var1) {
      this.gameEvent(var1, this);
   }

   public float getYRot(float var1) {
      return var1 == 1.0F ? this.getYRot() : Mth.rotLerp(var1, this.yRotO, this.getYRot());
   }

   public float getYRot() {
      return this.yRot;
   }

   public float distanceTo(Entity var1) {
      float var2 = (float)(this.getX() - var1.getX());
      float var3 = (float)(this.getY() - var1.getY());
      float var4 = (float)(this.getZ() - var1.getZ());
      return Mth.sqrt(var2 * var2 + var3 * var3 + var4 * var4);
   }

   public boolean closerThan(Entity var1, double var2) {
      return this.position().closerThan(var1.position(), var2);
   }

   public boolean closerThan(Entity var1, double var2, double var4) {
      double var6 = var1.getX() - this.getX();
      double var8 = var1.getY() - this.getY();
      double var10 = var1.getZ() - this.getZ();
      return Mth.lengthSquared(var6, var10) < Mth.square(var2) && Mth.square(var8) < Mth.square(var4);
   }
}
