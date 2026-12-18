package net.minecraft.client.player;

import a.BJ;
import a.Dr;
import a.ER;
import a.Ji;
import a.Jp;
import a.Li;
import a.P2;
import a.TU;
import a.V3;
import a.YE;
import a._P;
import a.su;
import a.uC;
import a.uD;
import a.uM;
import b.b;
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.stream.StreamSupport;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.fabricmc.fabric.api.networking.v1.context.PacketContextProvider;
import net.fabricmc.fabric.impl.content.registry.fluid.EntityFluidInteractionRegistryImpl;
import net.fabricmc.fabric.impl.content.registry.fluid.InternalEntityFluidExtension;
import net.minecraft.client.ClientRecipeBook;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.BookEditScreen;
import net.minecraft.client.gui.screens.inventory.CommandBlockEditScreen;
import net.minecraft.client.gui.screens.inventory.HangingSignEditScreen;
import net.minecraft.client.gui.screens.inventory.JigsawBlockEditScreen;
import net.minecraft.client.gui.screens.inventory.MinecartCommandBlockEditScreen;
import net.minecraft.client.gui.screens.inventory.SignEditScreen;
import net.minecraft.client.gui.screens.inventory.StructureBlockEditScreen;
import net.minecraft.client.gui.screens.inventory.TestBlockEditScreen;
import net.minecraft.client.gui.screens.inventory.TestInstanceBlockEditScreen;
import net.minecraft.client.gui.screens.options.HasGamemasterPermissionReaction;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.chat.ChatAbilities;
import net.minecraft.client.resources.sounds.AmbientSoundHandler;
import net.minecraft.client.resources.sounds.BiomeAmbientSoundsHandler;
import net.minecraft.client.resources.sounds.BubbleColumnAmbientSoundHandler;
import net.minecraft.client.resources.sounds.ElytraOnPlayerSoundInstance;
import net.minecraft.client.resources.sounds.RidingEntitySoundInstance;
import net.minecraft.client.resources.sounds.RidingMinecartSoundInstance;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.UnderwaterAmbientSoundHandler;
import net.minecraft.client.resources.sounds.UnderwaterAmbientSoundInstances.UnderwaterAmbientSoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ServerboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.network.protocol.game.ServerboundRecipeBookSeenRecipePacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.dialog.Dialog;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.permissions.PermissionSet;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.StatsCounter;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.TickThrottler;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.PlayerRideableJumping;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.happyghast.HappyGhast;
import net.minecraft.world.entity.animal.nautilus.AbstractNautilus;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.entity.vehicle.minecart.MinecartCommandBlock;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.component.UseEffects;
import net.minecraft.world.item.component.WritableBookContent;
import net.minecraft.world.item.crafting.display.RecipeDisplayId;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Portal.Transition;
import net.minecraft.world.level.block.entity.CommandBlockEntity;
import net.minecraft.world.level.block.entity.HangingSignBlockEntity;
import net.minecraft.world.level.block.entity.JigsawBlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.StructureBlockEntity;
import net.minecraft.world.level.block.entity.TestBlockEntity;
import net.minecraft.world.level.block.entity.TestInstanceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.slf4j.Logger;

public class LocalPlayer extends AbstractClientPlayer implements PacketContextProvider {
   public static final Logger LOGGER = LogUtils.getLogger();
   private static final int POSITION_REMINDER_INTERVAL = 20;
   private static final int WATER_VISION_MAX_TIME = 600;
   private static final int WATER_VISION_QUICK_TIME = 100;
   private static final float WATER_VISION_QUICK_PERCENT = 0.6F;
   private static final double SUFFOCATING_COLLISION_CHECK_SCALE = 0.35;
   private static final double MINOR_COLLISION_ANGLE_THRESHOLD_RADIAN = 0.13962634F;
   public final ClientPacketListener connection;
   private final StatsCounter stats;
   private final ClientRecipeBook recipeBook;
   private final TickThrottler dropSpamThrottler = new TickThrottler(20, 1280);
   private final List<AmbientSoundHandler> ambientSoundHandlers = Lists.newArrayList();
   private PermissionSet permissions = PermissionSet.NO_PERMISSIONS;
   private ChatAbilities chatAbilities;
   private double xLast;
   private double yLast;
   private double zLast;
   public float yRotLast;
   public float xRotLast;
   private boolean lastOnGround;
   private boolean lastHorizontalCollision;
   private boolean crouching;
   public boolean wasSprinting;
   public int positionReminder;
   private boolean flashOnSetHealth;
   public ClientInput input = new ClientInput();
   private Input lastSentInput;
   protected final Minecraft minecraft;
   protected int sprintTriggerTime;
   private static final int EXPERIENCE_DISPLAY_UNREADY_TO_SET = Integer.MIN_VALUE;
   private static final int EXPERIENCE_DISPLAY_READY_TO_SET = -2147483647;
   public int experienceDisplayStartTick = Integer.MIN_VALUE;
   public float yBob;
   public float xBob;
   public float yBobO;
   public float xBobO;
   private int jumpRidingTicks;
   private float jumpRidingScale;
   public float portalEffectIntensity;
   public float oPortalEffectIntensity;
   private boolean startedUsingItem;
   private InteractionHand usingItemHand;
   private boolean handsBusy;
   private boolean autoJumpEnabled = true;
   private int autoJumpTime;
   private boolean wasFallFlying;
   private int waterVisionTime;
   private boolean showDeathScreen = true;
   private boolean doLimitedCrafting = false;

   public LocalPlayer(
      Minecraft var1, ClientLevel var2, ClientPacketListener var3, StatsCounter var4, ClientRecipeBook var5, Input var6, boolean var7, ChatAbilities var8
   ) {
      super(var2, var3.getLocalGameProfile());
      this.minecraft = var1;
      this.connection = var3;
      this.stats = var4;
      this.recipeBook = var5;
      this.lastSentInput = var6;
      this.wasSprinting = var7;
      this.ambientSoundHandlers.add(new UnderwaterAmbientSoundHandler(this, var1.getSoundManager()));
      this.ambientSoundHandlers.add(new BubbleColumnAmbientSoundHandler(this));
      this.ambientSoundHandlers.add(new BiomeAmbientSoundsHandler(this, var1.getSoundManager()));
      this.chatAbilities = var8;
   }

   @Override
   public PermissionSet permissions() {
      return this.permissions;
   }

   private static HitResult pick(Entity var0, double var1, double var3, float var5) {
      double var6 = Math.max(var1, var3);
      double var8 = Mth.square(var6);
      Vec3 var10 = var0.getEyePosition(var5);
      boolean var23 = false;
      float var22 = var5;
      double var20 = var6;
      Entity var19 = var0;
      HitResult var11 = P2.Z(var19, var20, var22, var23);
      double var12 = var11.getLocation().distanceToSqr(var10);
      if (var11.getType() != Type.MISS) {
         var8 = var12;
         var6 = Math.sqrt(var8);
      }

      float var25 = var5;
      Entity var24 = var0;
      Vec3 var14 = P2.c(var24, var25);
      Vec3 var15 = var10.add(var14.x * var6, var14.y * var6, var14.z * var6);
      float var16 = 1.0F;
      AABB var17 = var0.getBoundingBox().expandTowards(var14.scale(var6)).inflate(1.0, 1.0, 1.0);
      EntityHitResult var18 = ProjectileUtil.getEntityHitResult(var0, var10, var15, var17, EntitySelector.CAN_BE_PICKED, var8);
      return var18 != null && var18.getLocation().distanceToSqr(var10) < var12 ? filterHitResult(var18, var10, var3) : filterHitResult(var11, var10, var1);
   }

   public void move(MoverType var1, Vec3 var2) {
      double var3 = this.getX();
      double var5 = this.getZ();
      super.move(var1, var2);
      float var7 = (float)(this.getX() - var3);
      float var8 = (float)(this.getZ() - var5);
      this.updateAutoJump(var7, var8);
      this.addWalkedDistance(Mth.length(var7, var8) * 0.6F);
      b var9 = new b(false);
      var1 = var1;
      var2 = var2;
      Dr.h(this, this.onGround());
      if (!var9.a()) {
         ;
      }
   }

   public void setPermissions(PermissionSet var1) {
      boolean var2 = this.permissions.hasPermission(Permissions.COMMANDS_GAMEMASTER);
      boolean var3 = var1.hasPermission(Permissions.COMMANDS_GAMEMASTER);
      this.permissions = var1;
      if (var2 != var3 && this.minecraft.gui.screen() instanceof HasGamemasterPermissionReaction var4) {
         var4.onGamemasterPermissionChanged(var3);
      }
   }

   @Override
   public void tick() {
      b var9 = new b(true);
      if (this == V3.p.player) {
         YE var10 = new YE();
         var10.R();
         if (var10.w()) {
            var9.c(true);
         }
      }

      if (!var9.a()) {
         if (this.connection.hasClientLoaded()) {
            this.dropSpamThrottler.tick();
            super.tick();
            if (!this.lastSentInput.equals(this.input.keyPresses)) {
               this.connection.send(new ServerboundPlayerInputPacket(this.input.keyPresses));
               this.lastSentInput = this.input.keyPresses;
            }

            if (this.isPassenger()) {
               ClientPacketListener var10000 = this.connection;
               Rot var10001 = new Rot;
               float var3 = this.getYRot();
               float var10003;
               if (this != V3.p.player) {
                  var10003 = var3;
               } else {
                  ER var4 = _P.n();
                  if (var4 == null) {
                     var10003 = var3;
                  } else {
                     TU var5 = var4.Y();
                     var10003 = var5 == null ? var3 : var5.b();
                  }
               }

               float var6 = this.getXRot();
               float var10004;
               if (this != V3.p.player) {
                  var10004 = var6;
               } else {
                  ER var7 = _P.n();
                  if (var7 == null) {
                     var10004 = var6;
                  } else {
                     TU var8 = var7.Y();
                     var10004 = var8 == null ? var6 : var8.i();
                  }
               }

               var10001./* $VF: Unable to resugar constructor */<init>(var10003, var10004, this.onGround(), this.horizontalCollision);
               var10000.send(var10001);
               Entity var1 = this.getRootVehicle();
               if (var1 != this && var1.isLocalInstanceAuthoritative()) {
                  this.connection.send(ServerboundMoveVehiclePacket.fromEntity(var1));
                  this.sendIsSprintingIfNeeded();
               }
            } else {
               this.sendPosition();
            }

            for (AmbientSoundHandler var2 : this.ambientSoundHandlers) {
               var2.tick();
            }
         }
      }
   }

   private boolean modifyExpressionValue$zcf000$fabric_content_registries_v0$handleCustomSwimming/* $VF was: modifyExpressionValue$zcf000$fabric-content-registries-v0$handleCustomSwimming */(
      boolean var1
   ) {
      if (var1) {
         return true;
      }

      for (TagKey var3 : ((InternalEntityFluidExtension)this).fabric_api$getTouchedCustomFluids()) {
         if (EntityFluidInteractionRegistryImpl.getFluidBehavior(var3).canSwimInFluid(var3, (Entity)this)) {
            return true;
         }
      }

      return false;
   }

   private boolean modifyExpressionValue$zcf000$fabric_content_registries_v0$handleCustomDownSwimmableFluids/* $VF was: modifyExpressionValue$zcf000$fabric-content-registries-v0$handleCustomDownSwimmableFluids */(
      boolean var1
   ) {
      if (var1) {
         return true;
      }

      for (TagKey var3 : ((InternalEntityFluidExtension)this).fabric_api$getTouchedCustomFluids()) {
         if (EntityFluidInteractionRegistryImpl.getFluidBehavior(var3).canMoveDownInFluid(var3, (Entity)this)) {
            return true;
         }
      }

      return false;
   }

   private boolean modifyExpressionValue$zcf000$fabric_content_registries_v0$preventSprintingInFluid/* $VF was: modifyExpressionValue$zcf000$fabric-content-registries-v0$preventSprintingInFluid */(
      boolean var1
   ) {
      if (var1) {
         return true;
      }

      for (TagKey var3 : ((InternalEntityFluidExtension)this).fabric_api$getTouchedCustomFluids()) {
         if (!EntityFluidInteractionRegistryImpl.getFluidBehavior(var3).canSprintInFluid(var3, (LivingEntity)this)) {
            return true;
         }
      }

      return false;
   }

   public boolean drop(boolean var1) {
      Action var2 = var1 ? Action.DROP_ALL_ITEMS : Action.DROP_ITEM;
      ItemStack var3 = this.getInventory().removeFromSelected(var1);
      this.connection.send(new ServerboundPlayerActionPacket(var2, BlockPos.ZERO, Direction.DOWN));
      return !var3.isEmpty();
   }

   private static Vec2 modifyInputSpeedForSquareMovement(Vec2 var0) {
      float var1 = var0.length();
      if (var1 <= 0.0F) {
         return var0;
      }

      Vec2 var2 = var0.scale(1.0F / var1);
      float var3 = distanceToUnitSquare(var2);
      float var4 = Math.min(var1 * var3, 1.0F);
      return var2.scale(var4);
   }

   private void setExperienceDisplayStartTickToTickCount() {
      if (this.experienceDisplayStartTick == Integer.MIN_VALUE) {
         this.experienceDisplayStartTick = -2147483647;
      } else {
         this.experienceDisplayStartTick = this.tickCount;
      }
   }

   private void handlePortalTransitionEffect(boolean var1) {
      this.oPortalEffectIntensity = this.portalEffectIntensity;
      float var2 = 0.0F;
      if (var1 && this.portalProcess != null && this.portalProcess.isInsidePortalThisTick()) {
         if (this.minecraft.gui.screen() != null && !this.minecraft.gui.screen().isAllowedInPortal()) {
            if (this.minecraft.gui.screen() instanceof AbstractContainerScreen) {
               this.closeContainer();
            }

            this.minecraft.gui.setScreen(null);
         }

         if (this.portalEffectIntensity == 0.0F) {
            this.minecraft
               .getSoundManager()
               .play(SimpleSoundInstance.forLocalAmbience(SoundEvents.PORTAL_TRIGGER, this.random.nextFloat() * 0.4F + 0.8F, 0.25F));
         }

         var2 = 0.0125F;
         this.portalProcess.setAsInsidePortalThisTick(false);
      } else if (this.portalEffectIntensity > 0.0F) {
         var2 = -0.05F;
      }

      this.portalEffectIntensity = Mth.clamp(this.portalEffectIntensity + var2, 0.0F, 1.0F);
   }

   public Transition getActivePortalLocalTransition() {
      return this.portalProcess == null ? Transition.NONE : this.portalProcess.getPortalLocalTransition();
   }

   @Override
   public void openCommandBlock(CommandBlockEntity var1) {
      this.minecraft.gui.setScreen(new CommandBlockEditScreen(var1));
   }

   @Override
   public void sendOverlayMessage(Component var1) {
      this.minecraft.gui.chatListener().handleOverlay(var1);
   }

   @Override
   public void openMinecartCommandBlock(MinecartCommandBlock var1) {
      this.minecraft.gui.setScreen(new MinecartCommandBlockEditScreen(var1));
   }

   public TickThrottler getDropSpamThrottler() {
      return this.dropSpamThrottler;
   }

   private boolean suffocatesAt(BlockPos var1) {
      AABB var2 = this.getBoundingBox();
      AABB var3 = new AABB(var1.getX(), var2.minY, var1.getZ(), var1.getX() + 1.0, var2.maxY, var1.getZ() + 1.0).deflate(1.0E-7);
      return this.level().collidesWithSuffocatingBlock(this, var3);
   }

   private boolean canStartSprinting() {
      if (!this.isSprinting()) {
         boolean var1 = this.input.hasForwardImpulse();
         boolean var10000;
         if (!Dr.a(false, BJ.r)) {
            var10000 = var1;
         } else {
            float var2 = this.input.getMoveVector().y;
            float var3 = this.input.getMoveVector().x;
            boolean var4 = Math.abs(var2) > 1.0E-5F || Math.abs(var3) > 1.0E-5F;
            boolean var5 = Math.abs(var2) >= 0.8F || Math.abs(var3) >= 0.8F;
            var10000 = this.isUnderWater() ? var4 : var5;
         }

         if (var10000
            && this.isSprintingPossible(this.getAbilities().flying)
            && !this.isSlowDueToUsingItem()
            && (!this.isFallFlying() || this.isUnderWater())
            && (!this.isMovingSlowly() || this.isUnderWater())) {
            return true;
         }
      }

      return false;
   }

   private boolean isSlowDueToUsingItem() {
      return this.isUsingItem() && !((UseEffects)this.useItem.getOrDefault(DataComponents.USE_EFFECTS, UseEffects.DEFAULT)).canSprint();
   }

   private boolean shouldStopSwimSprinting() {
      return !this.isSprintingPossible(true)
         || !this.modifyExpressionValue$zcf000$fabric_content_registries_v0$handleCustomSwimming/* $VF was: modifyExpressionValue$zcf000$fabric-content-registries-v0$handleCustomSwimming */(
            this.isInWater()
         )
         || !this.input.hasForwardImpulse() && !this.onGround() && !this.input.keyPresses.shift();
   }

   public boolean isMovingSlowly() {
      b var1 = new b(true);
      uM var2 = _P.H(uM.class);
      if (var2 != null && var2.L()) {
         if (this.isVisuallyCrawling()) {
            if (var2.L().P()) {
               var1.d(false);
            }
         } else if (var2.D().P()) {
            var1.d(false);
         }
      }

      return var1.a() ? (Boolean)var1.b() : this.isCrouching() || this.isVisuallyCrawling();
   }

   private boolean isSprintingPossible(boolean var1) {
      if (!this.isMobilityRestricted()) {
         if (this.isPassenger()) {
            if (!this.vehicleCanSprint(this.getVehicle())) {
               return false;
            }
         } else {
            boolean var2 = this.hasEnoughFoodToDoExhaustiveManoeuvres();
            uD var3 = _P.H(uD.class);
            if (var3 != null && var3.e() ? false : !var2) {
               return false;
            }
         }

         if (var1
            || !this.modifyExpressionValue$zcf000$fabric_content_registries_v0$preventSprintingInFluid/* $VF was: modifyExpressionValue$zcf000$fabric-content-registries-v0$preventSprintingInFluid */(
               this.isInShallowWater()
            )) {
            return true;
         }
      }

      return false;
   }

   private void sendIsSprintingIfNeeded() {
      boolean var3 = this.isSprinting();
      boolean var1 = Dr.a(var3, BJ.I);
      if (var1 != this.wasSprinting) {
         net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action var2 = var1
            ? net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action.START_SPRINTING
            : net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action.STOP_SPRINTING;
         this.connection.send(new ServerboundPlayerCommandPacket(this, var2));
         this.wasSprinting = var1;
      }
   }

   public boolean getDoLimitedCrafting() {
      return this.doLimitedCrafting;
   }

   public final void sendPosition() {
      this.sendIsSprintingIfNeeded();
      if (this.isControlledCamera()) {
         double var1 = this.getX() - this.xLast;
         double var3 = this.getY() - this.yLast;
         double var5 = this.getZ() - this.zLast;
         float var13 = this.getYRot();
         float var10000;
         if (this != V3.p.player) {
            var10000 = var13;
         } else {
            ER var14 = _P.n();
            if (var14 == null) {
               var10000 = var13;
            } else {
               TU var15 = var14.Y();
               var10000 = var15 == null ? var13 : var15.b();
            }
         }

         double var7 = var10000 - this.yRotLast;
         float var16 = this.getXRot();
         if (this != V3.p.player) {
            var10000 = var16;
         } else {
            ER var17 = _P.n();
            if (var17 == null) {
               var10000 = var16;
            } else {
               TU var18 = var17.Y();
               var10000 = var18 == null ? var16 : var18.i();
            }
         }

         double var9 = var10000 - this.xRotLast;
         this.positionReminder++;
         boolean var11 = Mth.lengthSquared(var1, var3, var5) > Mth.square(2.0E-4) || this.positionReminder >= 20;
         boolean var12 = var7 != 0.0 || var9 != 0.0;
         if (var11 && var12) {
            ClientPacketListener var39 = this.connection;
            PosRot var40 = new PosRot;
            Vec3 var43 = this.position();
            var13 = this.getYRot();
            float var44;
            if (this != V3.p.player) {
               var44 = var13;
            } else {
               ER var23 = _P.n();
               if (var23 == null) {
                  var44 = var13;
               } else {
                  TU var26 = var23.Y();
                  var44 = var26 == null ? var13 : var26.b();
               }
            }

            var16 = this.getXRot();
            float var10005;
            if (this != V3.p.player) {
               var10005 = var16;
            } else {
               ER var32 = _P.n();
               if (var32 == null) {
                  var10005 = var16;
               } else {
                  TU var35 = var32.Y();
                  var10005 = var35 == null ? var16 : var35.i();
               }
            }

            var40./* $VF: Unable to resugar constructor */<init>(var43, var44, var10005, this.onGround(), this.horizontalCollision);
            var39.send(var40);
         } else if (var11) {
            this.connection.send(new Pos(this.position(), this.onGround(), this.horizontalCollision));
         } else if (var12) {
            ClientPacketListener var38 = this.connection;
            Rot var10001 = new Rot;
            var13 = this.getYRot();
            float var10003;
            if (this != V3.p.player) {
               var10003 = var13;
            } else {
               ER var22 = _P.n();
               if (var22 == null) {
                  var10003 = var13;
               } else {
                  TU var25 = var22.Y();
                  var10003 = var25 == null ? var13 : var25.b();
               }
            }

            var16 = this.getXRot();
            float var10004;
            if (this != V3.p.player) {
               var10004 = var16;
            } else {
               ER var31 = _P.n();
               if (var31 == null) {
                  var10004 = var16;
               } else {
                  TU var34 = var31.Y();
                  var10004 = var34 == null ? var16 : var34.i();
               }
            }

            var10001./* $VF: Unable to resugar constructor */<init>(var10003, var10004, this.onGround(), this.horizontalCollision);
            var38.send(var10001);
         } else if (this.lastOnGround != this.onGround() || this.lastHorizontalCollision != this.horizontalCollision) {
            this.connection.send(new StatusOnly(this.onGround(), this.horizontalCollision));
         }

         if (var11) {
            this.xLast = this.getX();
            this.yLast = this.getY();
            this.zLast = this.getZ();
            this.positionReminder = 0;
         }

         if (var12) {
            var13 = this.getYRot();
            float var41;
            if (this != V3.p.player) {
               var41 = var13;
            } else {
               ER var24 = _P.n();
               if (var24 == null) {
                  var41 = var13;
               } else {
                  TU var27 = var24.Y();
                  var41 = var27 == null ? var13 : var27.b();
               }
            }

            this.yRotLast = var41;
            var16 = this.getXRot();
            if (this != V3.p.player) {
               var41 = var16;
            } else {
               ER var33 = _P.n();
               if (var33 == null) {
                  var41 = var16;
               } else {
                  TU var36 = var33.Y();
                  var41 = var36 == null ? var16 : var36.i();
               }
            }

            this.xRotLast = var41;
         }

         this.lastOnGround = this.onGround();
         this.lastHorizontalCollision = this.horizontalCollision;
         this.autoJumpEnabled = (Boolean)this.minecraft.options.autoJump().get();
      }
   }

   private Vec2 modifyInput(Vec2 var1) {
      if (var1.lengthSquared() == 0.0F) {
         return var1;
      }

      Vec2 var2 = var1.scale(0.98F);
      LocalPlayer var4 = this;
      if (Li.m(var4) && !this.isPassenger()) {
         var2 = var2.scale(this.itemUseSpeedMultiplier());
      }

      if (this.isMovingSlowly()) {
         float var3 = (float)this.getAttributeValue(Attributes.SNEAKING_SPEED);
         var2 = var2.scale(var3);
      }

      return modifyInputSpeedForSquareMovement(var2);
   }

   public void removeRecipeHighlight(RecipeDisplayId var1) {
      if (this.recipeBook.willHighlight(var1)) {
         this.recipeBook.removeHighlight(var1);
         this.connection.send(new ServerboundRecipeBookSeenRecipePacket(var1));
      }
   }

   private static float distanceToUnitSquare(Vec2 var0) {
      float var1 = Math.abs(var0.x);
      float var2 = Math.abs(var0.y);
      float var3 = var2 > var1 ? var1 / var2 : var2 / var1;
      return Mth.sqrt(1.0F + Mth.square(var3));
   }

   protected boolean isControlledCamera() {
      return this.minecraft.getCameraEntity() == this;
   }

   private boolean shouldStopRunSprinting() {
      boolean var10000;
      label44: {
         if (this.isSprintingPossible(this.getAbilities().flying) && this.input.hasForwardImpulse()) {
            boolean var1 = this.horizontalCollision;
            uD var2 = _P.H(uD.class);
            if ((var2 != null && var2.m() ? true : !var1) || this.minorHorizontalCollision) {
               var10000 = false;
               break label44;
            }
         }

         var10000 = true;
      }

      boolean var3 = var10000;
      return var3 || !Dr.a(true, BJ.r);
   }

   private float itemUseSpeedMultiplier() {
      return ((UseEffects)this.useItem.getOrDefault(DataComponents.USE_EFFECTS, UseEffects.DEFAULT)).speedMultiplier();
   }

   protected void sendRidingJump() {
      this.connection
         .send(
            new ServerboundPlayerCommandPacket(
               this, net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action.START_RIDING_JUMP, Mth.floor(this.getJumpRidingScale() * 100.0F)
            )
         );
   }

   protected void updateAutoJump(float var1, float var2) {
      if (this.canAutoJump()) {
         Vec3 var3 = this.position();
         Vec3 var4 = var3.add(var1, 0.0, var2);
         Vec3 var5 = new Vec3(var1, 0.0, var2);
         float var6 = this.getSpeed();
         float var7 = (float)var5.lengthSqr();
         if (var7 <= 0.001F) {
            Vec2 var8 = this.input.getMoveVector();
            float var9 = var6 * var8.x;
            float var10 = var6 * var8.y;
            float var11 = Mth.sin(this.getYRot() * (float) (Math.PI / 180.0));
            float var12 = Mth.cos(this.getYRot() * (float) (Math.PI / 180.0));
            var5 = new Vec3(var9 * var12 - var10 * var11, var5.y, var10 * var12 + var9 * var11);
            var7 = (float)var5.lengthSqr();
            if (var7 <= 0.001F) {
               return;
            }
         }

         float var41 = Mth.invSqrt(var7);
         Vec3 var42 = var5.scale(var41);
         Vec3 var43 = this.getForward();
         float var44 = (float)(var43.x * var42.x + var43.z * var42.z);
         if (!(var44 < -0.15F)) {
            CollisionContext var45 = CollisionContext.of(this);
            BlockPos var13 = BlockPos.containing(this.getX(), this.getBoundingBox().maxY, this.getZ());
            BlockState var14 = this.level().getBlockState(var13);
            if (var14.getCollisionShape(this.level(), var13, var45).isEmpty()) {
               var13 = var13.above();
               BlockState var15 = this.level().getBlockState(var13);
               if (var15.getCollisionShape(this.level(), var13, var45).isEmpty()) {
                  float var16 = 7.0F;
                  float var17 = 1.2F;
                  if (this.hasEffect(MobEffects.JUMP_BOOST)) {
                     var17 += (this.getEffect(MobEffects.JUMP_BOOST).getAmplifier() + 1) * 0.75F;
                  }

                  float var18 = Math.max(var6 * 7.0F, 1.0F / var41);
                  Vec3 var19 = var3;
                  Vec3 var20 = var4.add(var42.scale(var18));
                  float var21 = this.getBbWidth();
                  float var22 = this.getBbHeight();
                  AABB var23 = new AABB(var19, var20.add(0.0, var22, 0.0)).inflate(var21, 0.0, var21);
                  var19 = var19.add(0.0, 0.51F, 0.0);
                  var20 = var20.add(0.0, 0.51F, 0.0);
                  Vec3 var24 = var42.cross(new Vec3(0.0, 1.0, 0.0));
                  Vec3 var25 = var24.scale(var21 * 0.5F);
                  Vec3 var26 = var19.subtract(var25);
                  Vec3 var27 = var20.subtract(var25);
                  Vec3 var28 = var19.add(var25);
                  Vec3 var29 = var20.add(var25);
                  Iterable var30 = this.level().getCollisions(this, var23);
                  Iterator var31 = StreamSupport.<VoxelShape>stream(var30.spliterator(), false).flatMap(var0 -> var0.toAabbs().stream()).iterator();
                  float var33 = Float.MIN_VALUE;

                  while (var31.hasNext()) {
                     AABB var35 = (AABB)var31.next();
                     if (var35.intersects(var26, var27) || var35.intersects(var28, var29)) {
                        var33 = (float)var35.maxY;
                        Vec3 var32 = var35.getCenter();
                        BlockPos var36 = BlockPos.containing(var32);

                        for (int var37 = 1; var37 < var17; var37++) {
                           BlockPos var38 = var36.above(var37);
                           BlockState var39 = this.level().getBlockState(var38);
                           VoxelShape var34;
                           if (!(var34 = var39.getCollisionShape(this.level(), var38, var45)).isEmpty()) {
                              var33 = (float)var34.max(Axis.Y) + var38.getY();
                              if (var33 - this.getY() > var17) {
                                 return;
                              }
                           }

                           if (var37 > 1) {
                              var13 = var13.above();
                              BlockState var40 = this.level().getBlockState(var13);
                              if (!var40.getCollisionShape(this.level(), var13, var45).isEmpty()) {
                                 return;
                              }
                           }
                        }
                        break;
                     }
                  }

                  if (var33 != Float.MIN_VALUE) {
                     float var49 = (float)(var33 - this.getY());
                     if (!(var49 <= 0.5F) && !(var49 > var17)) {
                        this.autoJumpTime = 1;
                     }
                  }
               }
            }
         }
      }
   }

   private static HitResult filterHitResult(HitResult var0, Vec3 var1, double var2) {
      Vec3 var4 = var0.getLocation();
      if (!var4.closerThan(var1, var2)) {
         Vec3 var5 = var0.getLocation();
         Direction var6 = Direction.getApproximateNearest(var5.x - var1.x, var5.y - var1.y, var5.z - var1.z);
         return BlockHitResult.miss(var5, var6, BlockPos.containing(var5));
      } else {
         return var0;
      }
   }

   public boolean isAutoJumpEnabled() {
      return this.autoJumpEnabled;
   }

   private boolean canAutoJump() {
      return this.isAutoJumpEnabled()
         && this.autoJumpTime <= 0
         && this.onGround()
         && !this.isStayingOnGroundSurface()
         && !this.isPassenger()
         && this.isMoving()
         && this.getBlockJumpFactor() >= 1.0;
   }

   private boolean vehicleCanSprint(Entity var1) {
      return var1.canSprint() && var1.isLocalInstanceAuthoritative();
   }

   @Override
   public boolean shouldRotateWithMinecart() {
      return (Boolean)this.minecraft.options.rotateWithMinecart().get();
   }

   public void respawn() {
      this.connection.send(new ServerboundClientCommandPacket(net.minecraft.network.protocol.game.ServerboundClientCommandPacket.Action.PERFORM_RESPAWN));
      KeyMapping.resetToggleKeys();
   }

   public float getVisualRotationYInDegrees() {
      return this.getYRot();
   }

   public void refreshChatAbilities() {
      this.chatAbilities = this.minecraft.computeChatAbilities();
      this.minecraft.gui.hud.getChat().setVisibleMessageFilter(this.chatAbilities.visibleMessagesFilter());
   }

   public void heal(float var1) {
   }

   public float getViewYRot(float var1) {
      return this.isPassenger() ? super.getViewYRot(var1) : this.getYRot();
   }

   public float getViewXRot(float var1) {
      return this.getXRot();
   }

   public boolean canSpawnSprintParticle() {
      return !this.getAbilities().flying && super.canSpawnSprintParticle();
   }

   protected boolean isHorizontalCollisionMinor(Vec3 var1) {
      float var2 = this.getYRot() * (float) (Math.PI / 180.0);
      double var3 = Mth.sin(var2);
      double var5 = Mth.cos(var2);
      double var7 = this.xxa * var5 - this.zza * var3;
      double var9 = this.zza * var5 + this.xxa * var3;
      double var11 = Mth.square(var7) + Mth.square(var9);
      double var13 = Mth.square(var1.x) + Mth.square(var1.z);
      if (!(var11 < 1.0E-5F) && !(var13 < 1.0E-5F)) {
         double var15 = var7 * var1.x + var9 * var1.z;
         double var17 = Math.acos(var15 / Math.sqrt(var11 * var13));
         return var17 < 0.13962634F;
      } else {
         return false;
      }
   }

   public boolean isCrouching() {
      return this.crouching;
   }

   public boolean isUnderWater() {
      return this.wasUnderwater;
   }

   public boolean startRiding(Entity var1, boolean var2, boolean var3) {
      if (!super.startRiding(var1, var2, var3)) {
         return false;
      }

      if (var1 instanceof AbstractMinecart var4) {
         this.minecraft.getSoundManager().play(new RidingMinecartSoundInstance(this, var4, true, SoundEvents.MINECART_INSIDE_UNDERWATER, 0.0F, 0.75F, 1.0F));
         this.minecraft.getSoundManager().play(new RidingMinecartSoundInstance(this, var4, false, SoundEvents.MINECART_INSIDE, 0.0F, 0.75F, 1.0F));
      } else if (var1 instanceof HappyGhast var5) {
         this.minecraft
            .getSoundManager()
            .play(new RidingEntitySoundInstance(this, var5, false, SoundEvents.HAPPY_GHAST_RIDING, var5.getSoundSource(), 0.0F, 1.0F, 5.0F));
      } else if (var1 instanceof AbstractNautilus var6) {
         this.minecraft
            .getSoundManager()
            .play(new RidingEntitySoundInstance(this, var6, true, SoundEvents.NAUTILUS_RIDING, var6.getSoundSource(), 0.0F, 1.0F, 5.0F));
      }

      return true;
   }

   @Override
   public void handleEntityEvent(byte var1) {
      switch (var1) {
         case 24:
            this.setPermissions(PermissionSet.NO_PERMISSIONS);
            break;
         case 25:
            this.setPermissions(LevelBasedPermissionSet.MODERATOR);
            break;
         case 26:
            this.setPermissions(LevelBasedPermissionSet.GAMEMASTER);
            break;
         case 27:
            this.setPermissions(LevelBasedPermissionSet.ADMIN);
            break;
         case 28:
            this.setPermissions(LevelBasedPermissionSet.OWNER);
            break;
         default:
            super.handleEntityEvent(var1);
      }
   }

   @Override
   public void removeVehicle() {
      super.removeVehicle();
      this.handsBusy = false;
   }

   public boolean isShiftKeyDown() {
      return this.input.keyPresses.shift();
   }

   private void moveTowardsClosestSpace(double var1, double var3) {
      BlockPos var5 = BlockPos.containing(var1, this.getY(), var3);
      if (this.suffocatesAt(var5)) {
         double var6 = var1 - var5.getX();
         double var8 = var3 - var5.getZ();
         Direction var10 = null;
         double var11 = Double.MAX_VALUE;
         Direction[] var13 = new Direction[]{Direction.WEST, Direction.EAST, Direction.NORTH, Direction.SOUTH};

         for (Direction var17 : var13) {
            double var18 = var17.getAxis().choose(var6, 0.0, var8);
            double var20 = var17.getAxisDirection() == AxisDirection.POSITIVE ? 1.0 - var18 : var18;
            if (var20 < var11 && !this.suffocatesAt(var5.relative(var17))) {
               var11 = var20;
               var10 = var17;
            }
         }

         if (var10 != null) {
            Vec3 var48 = this.getDeltaMovement();
            if (var10.getAxis() == Axis.X) {
               double var10001 = 0.1 * var10.getStepX();
               Object var42 = null;
               double var40 = var48.z;
               double var38 = var48.y;
               double var36 = var10001;
               LocalPlayer var35 = this;
               Jp var43 = new Jp();
               var43.R();
               double var44 = var43.b();
               Vec3 var46 = var35.getDeltaMovement();
               Object[] var47 = new Object[]{var35, Mth.lerp(var44, var46.x, var36), Mth.lerp(var44, var46.y, var38), Mth.lerp(var44, var46.z, var40)};
               ((LocalPlayer)var47[0]).setDeltaMovement((Double)var47[1], (Double)var47[2], (Double)var47[3]);
               Object var10000 = null;
            } else {
               double var50 = var48.x;
               double var10002 = var48.y;
               double var10003 = 0.1 * var10.getStepZ();
               Object var29 = null;
               double var27 = var10003;
               double var25 = var10002;
               double var23 = var50;
               LocalPlayer var22 = this;
               Jp var30 = new Jp();
               var30.R();
               double var31 = var30.b();
               Vec3 var33 = var22.getDeltaMovement();
               Object[] var34 = new Object[]{var22, Mth.lerp(var31, var33.x, var23), Mth.lerp(var31, var33.y, var25), Mth.lerp(var31, var33.z, var27)};
               ((LocalPlayer)var34[0]).setDeltaMovement((Double)var34[1], (Double)var34[2], (Double)var34[3]);
               Object var49 = null;
            }
         }
      }
   }

   public void onSyncedDataUpdated(EntityDataAccessor<?> var1) {
      super.onSyncedDataUpdated(var1);
      if (DATA_LIVING_ENTITY_FLAGS.equals(var1)) {
         boolean var2 = ((Byte)this.entityData.get(DATA_LIVING_ENTITY_FLAGS) & 1) > 0;
         InteractionHand var3 = (this.entityData.get(DATA_LIVING_ENTITY_FLAGS) & 2) > 0 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
         if (var2 && !this.startedUsingItem) {
            this.startUsingItem(var3);
         } else if (!var2 && this.startedUsingItem) {
            this.stopUsingItem();
         }
      }

      if (DATA_SHARED_FLAGS_ID.equals(var1) && this.isFallFlying() && !this.wasFallFlying) {
         this.minecraft.getSoundManager().play(new ElytraOnPlayerSoundInstance(this));
      }
   }

   @Override
   public Vec3 getRopeHoldPosition(float var1) {
      if (this.minecraft.options.getCameraType().isFirstPerson()) {
         float var2 = Mth.lerp(var1 * 0.5F, this.getYRot(), this.yRotO) * (float) (Math.PI / 180.0);
         float var3 = Mth.lerp(var1 * 0.5F, this.getXRot(), this.xRotO) * (float) (Math.PI / 180.0);
         double var4 = this.getMainArm() == HumanoidArm.RIGHT ? -1.0 : 1.0;
         Vec3 var6 = new Vec3(0.39 * var4, -0.6, 0.3);
         return var6.xRot(-var3).yRot(-var2).add(this.getEyePosition(var1));
      } else {
         return super.getRopeHoldPosition(var1);
      }
   }

   @Override
   public void openTextEdit(SignBlockEntity var1, boolean var2) {
      if (var1 instanceof HangingSignBlockEntity var3) {
         this.minecraft.gui.setScreen(new HangingSignEditScreen(var3, var2, this.minecraft.isTextFilteringEnabled()));
      } else {
         this.minecraft.gui.setScreen(new SignEditScreen(var1, var2, this.minecraft.isTextFilteringEnabled()));
      }
   }

   @Override
   public boolean isTextFilteringEnabled() {
      return this.minecraft.isTextFilteringEnabled();
   }

   private boolean isMoving() {
      return this.input.getMoveVector().lengthSquared() > 0.0F;
   }

   protected void tickDeath() {
      this.deathTime++;
      if (this.deathTime == 20) {
         this.remove(RemovalReason.KILLED);
      }
   }

   public void swing(InteractionHand var1) {
      b var2 = new b(true);
      var1 = var1;
      uC var3 = _P.H(uC.class);
      if (var3 != null && var3.L()) {
         if (var3.Q().f()) {
            this.connection.send(new ServerboundSwingPacket(var1));
            var2.c(true);
         }

         if (var3.Z().f()) {
            var2.c(true);
         }
      }

      if (!var2.a()) {
         super.swing(var1);
         this.connection.send(new ServerboundSwingPacket(var1));
      }
   }

   public void applyInput() {
      if (this.isControlledCamera()) {
         Vec2 var1 = this.modifyInput(this.input.getMoveVector());
         this.xxa = var1.x;
         this.zza = var1.y;
         this.jumping = this.input.keyPresses.jump();
         this.yBobO = this.yBob;
         this.xBobO = this.xBob;
         this.xBob = this.xBob + (this.getXRot() - this.xBob) * 0.5F;
         this.yBob = this.yBob + (this.getYRot() - this.yBob) * 0.5F;
      } else {
         super.applyInput();
      }
   }

   @Override
   public void aiStep() {
      if (this.sprintTriggerTime > 0) {
         this.sprintTriggerTime--;
      }

      if (!(this.minecraft.gui.screen() instanceof LevelLoadingScreen)) {
         this.handlePortalTransitionEffect(this.getActivePortalLocalTransition() == Transition.CONFUSION);
         this.processPortalCooldown();
      }

      boolean var1 = this.input.keyPresses.jump();
      boolean var2 = this.input.keyPresses.shift();
      boolean var3 = this.input.hasForwardImpulse();
      Abilities var4 = this.getAbilities();
      this.crouching = !var4.flying
         && !this.isSwimming()
         && !this.isPassenger()
         && this.canPlayerFitWithinBlocksAndEntitiesWhen(Pose.CROUCHING)
         && (this.isShiftKeyDown() || !this.isSleeping() && !this.canPlayerFitWithinBlocksAndEntitiesWhen(Pose.STANDING));
      this.input.tick();
      this.minecraft.getTutorial().onInput(this.input);
      boolean var5 = false;
      if (this.autoJumpTime > 0) {
         this.autoJumpTime--;
         var5 = true;
         this.input.makeJump();
      }

      if (!this.noPhysics) {
         this.moveTowardsClosestSpace(this.getX() - this.getBbWidth() * 0.35, this.getZ() + this.getBbWidth() * 0.35);
         this.moveTowardsClosestSpace(this.getX() - this.getBbWidth() * 0.35, this.getZ() - this.getBbWidth() * 0.35);
         this.moveTowardsClosestSpace(this.getX() + this.getBbWidth() * 0.35, this.getZ() - this.getBbWidth() * 0.35);
         this.moveTowardsClosestSpace(this.getX() + this.getBbWidth() * 0.35, this.getZ() + this.getBbWidth() * 0.35);
      }

      label212: {
         if (!var2) {
            Object var14 = null;
            LocalPlayer var13 = this;
            uM var15 = _P.H(uM.class);
            boolean var10000;
            if (var15 != null && var15.L() && var15.S()) {
               var10000 = false;
            } else {
               Object[] var16 = new Object[]{var13};
               var10000 = ((LocalPlayer)var16[0]).isSlowDueToUsingItem();
            }

            if ((!var10000 || this.isPassenger()) && !this.input.keyPresses.backward()) {
               break label212;
            }
         }

         this.sprintTriggerTime = 0;
      }

      boolean var10 = this.canStartSprinting();
      if (Dr.a(var10, BJ.r)) {
         if (!var3) {
            if (this.sprintTriggerTime > 0) {
               boolean var9 = true;
               LocalPlayer var8 = this;
               Li.g(var8, var9);
            } else {
               this.sprintTriggerTime = (Integer)this.minecraft.options.sprintWindow().get();
            }
         }

         boolean var11 = this.input.keyPresses.sprint();
         if (Dr.a(var11, BJ.r)) {
            boolean var22 = true;
            LocalPlayer var19 = this;
            Li.g(var19, var22);
         }
      }

      if (this.isSprinting()) {
         if (this.isSwimming()) {
            if (this.shouldStopSwimSprinting()) {
               boolean var23 = false;
               LocalPlayer var20 = this;
               Li.g(var20, var23);
            }
         } else {
            boolean var12 = this.shouldStopRunSprinting();
            if (var12 || !Dr.a(true, BJ.r)) {
               boolean var24 = false;
               LocalPlayer var21 = this;
               Li.g(var21, var24);
            }
         }
      }

      boolean var6 = false;
      if (var4.mayfly) {
         if (this.minecraft.gameMode.isSpectator()) {
            if (!var4.flying) {
               var4.flying = true;
               var6 = true;
               this.onUpdateAbilities();
            }
         } else if (!var1 && this.input.keyPresses.jump() && !var5) {
            if (this.jumpTriggerTime == 0) {
               this.jumpTriggerTime = 7;
            } else if (!this.isSwimming() && (this.getVehicle() == null || this.jumpableVehicle() != null)) {
               var4.flying = !var4.flying;
               if (var4.flying && this.onGround()) {
                  this.jumpFromGround();
               }

               var6 = true;
               this.onUpdateAbilities();
               this.jumpTriggerTime = 0;
            }
         }
      }

      if (this.input.keyPresses.jump() && !var6 && !var1 && !this.onClimbable() && this.tryToStartFallFlying()) {
         this.connection
            .send(new ServerboundPlayerCommandPacket(this, net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action.START_FALL_FLYING));
      }

      this.wasFallFlying = this.isFallFlying();
      if (this.modifyExpressionValue$zcf000$fabric_content_registries_v0$handleCustomDownSwimmableFluids/* $VF was: modifyExpressionValue$zcf000$fabric-content-registries-v0$handleCustomDownSwimmableFluids */(
            this.isInWater()
         )
         && this.input.keyPresses.shift()
         && this.isAffectedByFluids()) {
         this.goDownInWater();
      }

      if (this.isEyeInFluid(FluidTags.WATER)) {
         int var7 = this.isSpectator() ? 10 : 1;
         this.waterVisionTime = Mth.clamp(this.waterVisionTime + var7, 0, 600);
      } else if (this.waterVisionTime > 0) {
         this.isEyeInFluid(FluidTags.WATER);
         this.waterVisionTime = Mth.clamp(this.waterVisionTime - 10, 0, 600);
      }

      if (var4.flying && this.isControlledCamera()) {
         int var17 = 0;
         if (this.input.keyPresses.shift()) {
            var17--;
         }

         if (this.input.keyPresses.jump()) {
            var17++;
         }

         if (var17 != 0) {
            this.setDeltaMovement(this.getDeltaMovement().add(0.0, var17 * var4.getFlyingSpeed() * 3.0F, 0.0));
         }
      }

      PlayerRideableJumping var18 = this.jumpableVehicle();
      if (var18 != null && var18.getJumpCooldown() == 0) {
         if (this.jumpRidingTicks < 0) {
            this.jumpRidingTicks++;
            if (this.jumpRidingTicks == 0) {
               this.jumpRidingScale = 0.0F;
            }
         }

         if (var1 && !this.input.keyPresses.jump()) {
            this.jumpRidingTicks = -10;
            var18.onPlayerJump(Mth.floor(this.getJumpRidingScale() * 100.0F));
            this.sendRidingJump();
         } else if (!var1 && this.input.keyPresses.jump()) {
            this.jumpRidingTicks = 0;
            this.jumpRidingScale = 0.0F;
         } else if (var1) {
            this.jumpRidingTicks++;
            if (this.jumpRidingTicks < 10) {
               this.jumpRidingScale = this.jumpRidingTicks * 0.1F;
            } else {
               this.jumpRidingScale = 0.8F + 2.0F / (this.jumpRidingTicks - 9) * 0.1F;
            }
         }
      } else {
         this.jumpRidingScale = 0.0F;
      }

      super.aiStep();
      if (this.onGround() && var4.flying && !this.minecraft.gameMode.isSpectator()) {
         var4.flying = false;
         this.onUpdateAbilities();
      }
   }

   public HitResult raycastHitResult(float var1, Entity var2) {
      ItemStack var3 = this.getActiveItem();
      AttackRange var4 = (AttackRange)var3.get(DataComponents.ATTACK_RANGE);
      double var5 = this.blockInteractionRange();
      HitResult var7 = null;
      if (var4 != null) {
         var7 = var4.getClosesetHit(var2, var1, EntitySelector.CAN_BE_PICKED);
         if (var7 instanceof BlockHitResult) {
            var7 = filterHitResult(var7, var2.getEyePosition(var1), var5);
         }
      }

      if (var7 == null || var7.getType() == Type.MISS) {
         double var8 = this.entityInteractionRange();
         var7 = pick(var2, var5, var8, var1);
      }

      return var7;
   }

   public boolean isHandsBusy() {
      return this.handsBusy;
   }

   public void sendOpenInventory() {
      this.connection.send(new ServerboundPlayerCommandPacket(this, net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action.OPEN_INVENTORY));
   }

   @Override
   public void openTestBlock(TestBlockEntity var1) {
      this.minecraft.gui.setScreen(new TestBlockEditScreen(var1));
   }

   @Override
   public void openTestInstanceBlock(TestInstanceBlockEntity var1) {
      this.minecraft.gui.setScreen(new TestInstanceBlockEditScreen(var1));
   }

   @Override
   public void openJigsawBlock(JigsawBlockEntity var1) {
      this.minecraft.gui.setScreen(new JigsawBlockEditScreen(var1));
   }

   public boolean isUsingItem() {
      return this.startedUsingItem;
   }

   public void startUsingItem(InteractionHand var1) {
      ItemStack var2 = this.getItemInHand(var1);
      if (!var2.isEmpty() && !this.isUsingItem()) {
         super.startUsingItem(var1);
         this.startedUsingItem = true;
         this.usingItemHand = var1;
      }
   }

   public void stopUsingItem() {
      super.stopUsingItem();
      this.startedUsingItem = false;
   }

   @Override
   public void sendSystemMessage(Component var1) {
      this.minecraft.gui.chatListener().handleSystemMessage(var1, true);
   }

   @Override
   public void playSound(SoundEvent var1, float var2, float var3) {
      this.level().playLocalSound(this.getX(), this.getY(), this.getZ(), var1, this.getSoundSource(), var2, var3, false);
   }

   @Override
   public void rideTick() {
      super.rideTick();
      this.handsBusy = false;
      if (this.getControlledVehicle() instanceof AbstractBoat var1) {
         var1.setInput(this.input.keyPresses.left(), this.input.keyPresses.right(), this.input.keyPresses.forward(), this.input.keyPresses.backward());
         this.handsBusy = this.handsBusy
            | (this.input.keyPresses.left() || this.input.keyPresses.right() || this.input.keyPresses.forward() || this.input.keyPresses.backward());
      }
   }

   @Override
   public void magicCrit(Entity var1) {
      this.minecraft.particleEngine.createTrackingEmitter(var1, ParticleTypes.ENCHANTED_HIT);
   }

   @Override
   public void openDialog(Holder<Dialog> var1) {
      this.connection.showDialog(var1, this.minecraft.gui.screen());
   }

   public ClientRecipeBook getRecipeBook() {
      return this.recipeBook;
   }

   public PacketContext getPacketContext() {
      return this.connection.getPacketContext();
   }

   @Override
   public void crit(Entity var1) {
      this.minecraft.particleEngine.createTrackingEmitter(var1, ParticleTypes.CRIT);
   }

   public void hurtTo(float var1) {
      new b(false);
      Ji var4 = new Ji(su.K(this), var1);
      var4.R();
      if (this.flashOnSetHealth) {
         float var2 = this.getHealth() - var1;
         if (var2 <= 0.0F) {
            this.setHealth(var1);
            if (var2 < 0.0F) {
               this.invulnerableTime = 10;
            }
         } else {
            this.lastHurt = var2;
            this.invulnerableTime = 20;
            this.setHealth(var1);
            this.hurtDuration = 10;
            this.hurtTime = this.hurtDuration;
         }
      } else {
         this.setHealth(var1);
         this.flashOnSetHealth = true;
      }
   }

   public void resetPos() {
      this.setPose(Pose.STANDING);
      if (this.level() != null) {
         for (double var1 = this.getY(); var1 > this.level().getMinY() && var1 <= this.level().getMaxY(); var1++) {
            this.setPos(this.getX(), var1, this.getZ());
            if (this.level().noCollision(this)) {
               break;
            }
         }

         this.setDeltaMovement(Vec3.ZERO);
         this.setXRot(0.0F);
      }

      this.setHealth(this.getMaxHealth());
      this.deathTime = 0;
   }

   public float getWaterVision() {
      if (!this.isEyeInFluid(FluidTags.WATER)) {
         return 0.0F;
      }

      float var1 = 600.0F;
      float var2 = 100.0F;
      if (this.waterVisionTime >= 600.0F) {
         return 1.0F;
      }

      float var3 = Mth.clamp(this.waterVisionTime / 100.0F, 0.0F, 1.0F);
      float var4 = this.waterVisionTime < 100.0F ? 0.0F : Mth.clamp((this.waterVisionTime - 100.0F) / 500.0F, 0.0F, 1.0F);
      return var3 * 0.6F + var4 * 0.39999998F;
   }

   public ChatAbilities chatAbilities() {
      return this.chatAbilities;
   }

   public void setShowDeathScreen(boolean var1) {
      this.showDeathScreen = var1;
   }

   public void setDoLimitedCrafting(boolean var1) {
      this.doLimitedCrafting = var1;
   }

   public Input getLastSentInput() {
      return this.lastSentInput;
   }

   public boolean shouldShowDeathScreen() {
      return this.showDeathScreen;
   }

   public void setExperienceValues(float var1, int var2, int var3) {
      if (var1 != this.experienceProgress) {
         this.setExperienceDisplayStartTickToTickCount();
      }

      this.experienceProgress = var1;
      this.totalExperience = var2;
      this.experienceLevel = var3;
   }

   public void clientSideCloseContainer() {
      super.closeContainer();
      this.minecraft.gui.setScreen(null);
   }

   public void onGameModeChanged(GameType var1) {
      if (var1 == GameType.SPECTATOR) {
         this.setDeltaMovement(this.getDeltaMovement().with(Axis.Y, 0.0));
      }
   }

   @Override
   public void onUpdateAbilities() {
      this.connection.send(new ServerboundPlayerAbilitiesPacket(this.getAbilities()));
   }

   @Override
   public boolean isLocalPlayer() {
      return true;
   }

   @Override
   public void openItemGui(ItemStack var1, InteractionHand var2) {
      WritableBookContent var3 = (WritableBookContent)var1.get(DataComponents.WRITABLE_BOOK_CONTENT);
      if (var3 != null) {
         this.minecraft.gui.setScreen(new BookEditScreen(this, var1, var2, var3));
      }
   }

   @Override
   public void setReducedDebugInfo(boolean var1) {
      super.setReducedDebugInfo(var1);
      this.minecraft.debugEntries.rebuildCurrentList();
   }

   @Override
   public void closeContainer() {
      this.connection.send(new ServerboundContainerClosePacket(this.containerMenu.containerId));
      this.clientSideCloseContainer();
   }

   @Override
   protected boolean updateIsUnderwater() {
      boolean var1 = this.wasUnderwater;
      boolean var2 = super.updateIsUnderwater();
      if (this.isSpectator()) {
         return this.wasUnderwater;
      }

      if (!var1 && var2) {
         this.level().playLocalSound(this.getX(), this.getY(), this.getZ(), SoundEvents.AMBIENT_UNDERWATER_ENTER, SoundSource.AMBIENT, 1.0F, 1.0F, false);
         this.minecraft.getSoundManager().play(new UnderwaterAmbientSoundInstance(this));
      }

      if (var1 && !var2) {
         this.level().playLocalSound(this.getX(), this.getY(), this.getZ(), SoundEvents.AMBIENT_UNDERWATER_EXIT, SoundSource.AMBIENT, 1.0F, 1.0F, false);
      }

      return this.wasUnderwater;
   }

   @Override
   public void handleCreativeModeItemDrop(ItemStack var1) {
      this.minecraft.gameMode.handleCreativeModeItemDrop(var1);
   }

   @Override
   public boolean canDropItems() {
      return this.dropSpamThrottler.isUnderThreshold();
   }

   @Override
   public void openStructureBlock(StructureBlockEntity var1) {
      this.minecraft.gui.setScreen(new StructureBlockEditScreen(var1));
   }

   public InteractionHand getUsedItemHand() {
      return Objects.requireNonNullElse(this.usingItemHand, InteractionHand.MAIN_HAND);
   }

   public StatsCounter getStats() {
      return this.stats;
   }

   public boolean isSuppressingSlidingDownLadder() {
      return !this.getAbilities().flying && super.isSuppressingSlidingDownLadder();
   }

   @Override
   public void updateTutorialInventoryAction(ItemStack var1, ItemStack var2, ClickAction var3) {
      this.minecraft.getTutorial().onInventoryAction(var1, var2, var3);
   }

   public float getCurrentMood() {
      for (AmbientSoundHandler var2 : this.ambientSoundHandlers) {
         if (var2 instanceof BiomeAmbientSoundsHandler var3) {
            return var3.getMoodiness();
         }
      }

      return 0.0F;
   }

   public PlayerRideableJumping jumpableVehicle() {
      return this.getControlledVehicle() instanceof PlayerRideableJumping var1 && var1.canJump() ? var1 : null;
   }

   public float getJumpRidingScale() {
      return this.jumpRidingScale;
   }
}
