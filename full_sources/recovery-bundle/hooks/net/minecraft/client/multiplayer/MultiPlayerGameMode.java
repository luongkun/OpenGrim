package net.minecraft.client.multiplayer;

import a.ER;
import a.Ms;
import a.TU;
import a.Yz;
import a._M;
import a._P;
import a.g2;
import a.jE;
import a.su;
import a.vv;
import b.b;
import com.google.common.collect.Lists;
import com.google.common.primitives.Shorts;
import com.google.common.primitives.SignedBytes;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Objects;
import java.util.OptionalInt;
import net.fabricmc.fabric.api.event.client.player.ClientPlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.client.player.ClientPlayerBlockBreakEvents.After;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.SharedConstants;
import net.minecraft.client.ClientRecipeBook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.client.multiplayer.prediction.PredictiveAction;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.network.HashedStack;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundContainerButtonClickPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundContainerSlotStateChangedPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundPickItemFromBlockPacket;
import net.minecraft.network.protocol.game.ServerboundPickItemFromEntityPacket;
import net.minecraft.network.protocol.game.ServerboundPlaceRecipePacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundSetCreativeModeSlotPacket;
import net.minecraft.network.protocol.game.ServerboundSpectatorActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.StatsCounter;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResult.Success;
import net.minecraft.world.InteractionResult.TryEmptyHandInteraction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HasCustomInventoryScreen;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.PiercingWeapon;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.crafting.display.RecipeDisplayId;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.GameMasterBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.apache.commons.lang3.mutable.MutableObject;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class MultiPlayerGameMode {
   private static final Logger LOGGER = LogUtils.getLogger();
   private final Minecraft minecraft;
   private final ClientPacketListener connection;
   private BlockPos destroyBlockPos = new BlockPos(-1, -1, -1);
   private ItemStack destroyingItem = ItemStack.EMPTY;
   public float destroyProgress;
   private float destroyTicks;
   public int destroyDelay;
   private boolean isDestroying;
   private GameType localPlayerMode = GameType.DEFAULT_MODE;
   private GameType previousLocalPlayerMode;
   private int carriedIndex;

   public MultiPlayerGameMode(Minecraft var1, ClientPacketListener var2) {
      this.minecraft = var1;
      this.connection = var2;
   }

   public void handleSlotStateChanged(int var1, int var2, boolean var3) {
      this.connection.send(new ServerboundContainerSlotStateChangedPacket(var1, var2, var3));
   }

   public void handleContainerInput(int var1, int var2, int var3, ContainerInput var4, Player var5) {
      b var14 = new b(true);
      var4 = var4;
      var5 = var5;
      Yz var15 = new Yz(vv.R(var4), var2, var3, var1);
      var15.R();
      if (var15.w()) {
         var14.c(true);
      }

      if (!var14.a()) {
         AbstractContainerMenu var6 = var5.containerMenu;
         if (var1 != var6.containerId) {
            LOGGER.warn("Ignoring click in mismatching container. Click in {}, player has {}.", var1, var6.containerId);
         } else {
            NonNullList var7 = var6.slots;
            int var8 = var7.size();
            ArrayList var9 = Lists.newArrayListWithCapacity(var8);

            for (Slot var11 : var7) {
               var9.add(var11.getItem().copy());
            }

            var6.clicked(var2, var3, var4, var5);
            Int2ObjectOpenHashMap var18 = new Int2ObjectOpenHashMap();

            for (int var19 = 0; var19 < var8; var19++) {
               ItemStack var12 = (ItemStack)var9.get(var19);
               ItemStack var13 = ((Slot)var7.get(var19)).getItem();
               if (!ItemStack.matches(var12, var13)) {
                  var18.put(var19, HashedStack.create(var13, this.connection.decoratedHashOpsGenenerator()));
               }
            }

            HashedStack var20 = HashedStack.create(var6.getCarried(), this.connection.decoratedHashOpsGenenerator());
            this.connection
               .send(new ServerboundContainerClickPacket(var1, var6.getStateId(), Shorts.checkedCast(var2), SignedBytes.checkedCast(var3), var4, var18, var20));
         }
      }
   }

   public void tick() {
      this.ensureHasSentCarriedItem();
      if (this.connection.getConnection().isConnected()) {
         this.connection.getConnection().tick();
      } else {
         this.connection.getConnection().handleDisconnection();
      }
   }

   private void fabric_fireAttackBlockCallback(BlockPos var1, Direction var2, CallbackInfoReturnable var3) {
      InteractionResult var4 = ((AttackBlockCallback)AttackBlockCallback.EVENT.invoker())
         .interact(this.minecraft.player, this.minecraft.level, InteractionHand.MAIN_HAND, var1, var2);
      if (var4 != InteractionResult.PASS) {
         var3.setReturnValue(var4 == InteractionResult.SUCCESS);
         if (var4.consumesAction()) {
            this.startPrediction(this.minecraft.level, var2x -> new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var1, var2, var2x));
         }
      }
   }

   private void handler$zfo000$fabric_events_interaction_v0$fabric$onBlockBroken/* $VF was: handler$zfo000$fabric-events-interaction-v0$fabric$onBlockBroken */(
      BlockPos var1, CallbackInfoReturnable var2, BlockState var3
   ) {
      ((After)ClientPlayerBlockBreakEvents.AFTER.invoker()).afterBlockBreak(this.minecraft.level, this.minecraft.player, var1, var3);
   }

   private boolean redirect$zhg000$fabric_item_api_v1$fabricItemContinueBlockBreakingInject/* $VF was: redirect$zhg000$fabric-item-api-v1$fabricItemContinueBlockBreakingInject */(
      ItemStack var1, ItemStack var2
   ) {
      boolean var3 = ItemStack.isSameItemSameComponents(var1, this.destroyingItem);
      if (!var3) {
         ItemStack var4 = this.destroyingItem;
         ItemStack var5 = this.minecraft.player.getMainHandItem();
         if (var4.is(var5.getItem()) && var4.getItem().allowContinuingBlockBreaking(this.minecraft.player, var4, var5)) {
            var3 = true;
         }
      }

      return var3;
   }

   public void handler$zfo000$fabric_events_interaction_v0$interactItem/* $VF was: handler$zfo000$fabric-events-interaction-v0$interactItem */(
      Player var1, InteractionHand var2, CallbackInfoReturnable var3
   ) {
      InteractionResult var4 = ((UseItemCallback)UseItemCallback.EVENT.invoker()).interact(var1, var1.level(), var2);
      if (var4 != InteractionResult.PASS) {
         if (var4 == InteractionResult.SUCCESS) {
            this.startPrediction((ClientLevel)var1.level(), var2x -> new ServerboundUseItemPacket(var2, var2x, var1.getYRot(), var1.getXRot()));
         }

         var3.setReturnValue(var4);
      }
   }

   public void handler$zfo000$fabric_events_interaction_v0$interactBlock/* $VF was: handler$zfo000$fabric-events-interaction-v0$interactBlock */(
      LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable var4
   ) {
      if (!var1.isSpectator()) {
         InteractionResult var5 = ((UseBlockCallback)UseBlockCallback.EVENT.invoker()).interact(var1, var1.level(), var2, var3);
         if (var5 != InteractionResult.PASS) {
            if (var5.consumesAction()) {
               this.startPrediction((ClientLevel)var1.level(), var2x -> new ServerboundUseItemOnPacket(var2, var3, var2x));
            }

            var4.setReturnValue(var5);
         }
      }
   }

   public void handler$zfo000$fabric_events_interaction_v0$attackBlock/* $VF was: handler$zfo000$fabric-events-interaction-v0$attackBlock */(
      BlockPos var1, Direction var2, CallbackInfoReturnable var3
   ) {
      this.fabric_fireAttackBlockCallback(var1, var2, var3);
   }

   public void handler$zfo000$fabric_events_interaction_v0$method_2902/* $VF was: handler$zfo000$fabric-events-interaction-v0$method_2902 */(
      BlockPos var1, Direction var2, CallbackInfoReturnable var3
   ) {
      if (this.minecraft.player.getAbilities().instabuild) {
         this.fabric_fireAttackBlockCallback(var1, var2, var3);
      }
   }

   public void handler$zfo000$fabric_events_interaction_v0$attackEntity/* $VF was: handler$zfo000$fabric-events-interaction-v0$attackEntity */(
      Player var1, Entity var2, CallbackInfo var3
   ) {
      InteractionResult var4 = ((AttackEntityCallback)AttackEntityCallback.EVENT.invoker()).interact(var1, var1.level(), InteractionHand.MAIN_HAND, var2, null);
      if (var4 != InteractionResult.PASS) {
         if (var4 == InteractionResult.SUCCESS) {
            this.connection.send(new ServerboundAttackPacket(var2.getId()));
         }

         var3.cancel();
      }
   }

   public int getDestroyStage() {
      return this.destroyProgress > 0.0F ? (int)(this.destroyProgress * 10.0F) : -1;
   }

   private InteractionResult performUseItemOn(LocalPlayer var1, InteractionHand var2, BlockHitResult var3) {
      BlockPos var4 = var3.getBlockPos();
      ItemStack var5 = var1.getItemInHand(var2);
      if (this.localPlayerMode == GameType.SPECTATOR) {
         return InteractionResult.CONSUME;
      }

      boolean var6 = !var1.getMainHandItem().isEmpty() || !var1.getOffhandItem().isEmpty();
      boolean var7 = var1.isSecondaryUseActive() && var6;
      if (!var7) {
         BlockState var8 = this.minecraft.level.getBlockState(var4);
         if (!this.connection.isFeatureEnabled(var8.getBlock().requiredFeatures())) {
            return InteractionResult.FAIL;
         }

         InteractionResult var9 = var8.useItemOn(var1.getItemInHand(var2), this.minecraft.level, var1, var2, var3);
         if (var9.consumesAction()) {
            return var9;
         }

         if (var9 instanceof TryEmptyHandInteraction && var2 == InteractionHand.MAIN_HAND) {
            InteractionResult var10 = var8.useWithoutItem(this.minecraft.level, var1, var3);
            if (var10.consumesAction()) {
               return var10;
            }
         }
      }

      if (!var5.isEmpty() && !var1.getCooldowns().isOnCooldown(var5)) {
         UseOnContext var12 = new UseOnContext(var1, var2, var3);
         InteractionResult var11;
         if (var1.hasInfiniteMaterials()) {
            int var13 = var5.getCount();
            var11 = var5.useOn(var12);
            var5.setCount(var13);
         } else {
            var11 = var5.useOn(var12);
         }

         return var11;
      } else {
         return InteractionResult.PASS;
      }
   }

   private boolean sameDestroyTarget(BlockPos var1) {
      ItemStack var2 = this.minecraft.player.getMainHandItem();
      if (var1.equals(this.destroyBlockPos)) {
         ItemStack var4 = this.destroyingItem;
         ItemStack var3 = var2;
         if (this.redirect$zhg000$fabric_item_api_v1$fabricItemContinueBlockBreakingInject/* $VF was: redirect$zhg000$fabric-item-api-v1$fabricItemContinueBlockBreakingInject */(
            var3, var4
         )) {
            return true;
         }
      }

      return false;
   }

   private void startPrediction(ClientLevel var1, PredictiveAction var2) {
      BlockStatePredictionHandler var3 = var1.getBlockStatePredictionHandler().startPredicting();

      try {
         int var4 = var3.currentSequence();
         Packet var5 = var2.predict(var4);
         this.connection.send(var5);
      } catch (Throwable var7) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var3 != null) {
         var3.close();
      }
   }

   public void handleInventoryButtonClick(int var1, int var2) {
      this.connection.send(new ServerboundContainerButtonClickPacket(var1, var2));
   }

   public boolean destroyBlock(BlockPos var1) {
      if (this.minecraft.player.blockActionRestricted(this.minecraft.level, var1, this.localPlayerMode)) {
         return false;
      }

      ClientLevel var2 = this.minecraft.level;
      BlockState var3 = var2.getBlockState(var1);
      if (!this.minecraft.player.getMainHandItem().canDestroyBlock(var3, var2, var1, this.minecraft.player)) {
         return false;
      }

      Block var4 = var3.getBlock();
      if (var4 instanceof GameMasterBlock && !this.minecraft.player.canUseGameMasterBlocks()) {
         return false;
      }

      if (var3.isAir()) {
         return false;
      }

      var4.playerWillDestroy(var2, var1, var3, this.minecraft.player);
      FluidState var5 = var2.getFluidState(var1);
      boolean var6 = var2.setBlock(var1, var5.createLegacyBlock(), 11);
      if (var6) {
         this.handler$zfo000$fabric_events_interaction_v0$fabric$onBlockBroken/* $VF was: handler$zfo000$fabric-events-interaction-v0$fabric$onBlockBroken */(
            var1, null, var3
         );
         var4.destroy(var2, var1, var3);
      }

      if (SharedConstants.DEBUG_BLOCK_BREAK) {
         LOGGER.error("client broke {} {} -> {}", new Object[]{var1, var3, var2.getBlockState(var1)});
      }

      return var6;
   }

   public boolean isSpectator() {
      return this.localPlayerMode == GameType.SPECTATOR;
   }

   public InteractionResult useItem(Player var1, InteractionHand var2) {
      if (this.localPlayerMode == GameType.SPECTATOR) {
         return InteractionResult.PASS;
      }

      CallbackInfoReturnable var4 = new CallbackInfoReturnable("useItem", true);
      this.handler$zfo000$fabric_events_interaction_v0$interactItem/* $VF was: handler$zfo000$fabric-events-interaction-v0$interactItem */(var1, var2, var4);
      if (var4.isCancelled()) {
         return (InteractionResult)var4.getReturnValue();
      }

      this.ensureHasSentCarriedItem();
      MutableObject var3 = new MutableObject();
      this.startPrediction(this.minecraft.level, var4x -> {
         ServerboundUseItemPacket var10000 = new ServerboundUseItemPacket;
         float var16 = var1.getXRot();
         float var15 = var1.getYRot();
         int var14 = var4x;
         InteractionHand var13 = var2;
         Object[] var17 = new Object[]{var13, var14, var15, var16};
         Ms var10 = new Ms(var17);
         ER var11 = _P.n();
         if (var11 != null) {
            TU var12 = var11.Y();
            if (var12 != null) {
               var10.w(2, var12.b());
               var10.w(3, var12.i());
            }
         }

         var10000./* $VF: Unable to resugar constructor */<init>((InteractionHand)var17[0], (Integer)var17[1], (Float)var17[2], (Float)var17[3]);
         ServerboundUseItemPacket var5 = var10000;
         ItemStack var6 = var1.getItemInHand(var2);
         if (var1.getCooldowns().isOnCooldown(var6)) {
            var3.setValue(InteractionResult.PASS);
            return var5;
         }

         InteractionResult var7 = var6.use(this.minecraft.level, var1, var2);
         ItemStack var8;
         if (var7 instanceof Success var9) {
            var8 = Objects.requireNonNullElseGet(var9.heldItemTransformedTo(), () -> var1.getItemInHand(var2));
         } else {
            var8 = var1.getItemInHand(var2);
         }

         if (var8 != var6) {
            var1.setItemInHand(var2, var8);
         }

         var3.setValue(var7);
         return var5;
      });
      return (InteractionResult)var3.get();
   }

   public void stopDestroyBlock() {
      if (this.isDestroying) {
         BlockState var1 = this.minecraft.level.getBlockState(this.destroyBlockPos);
         this.minecraft.getTutorial().onDestroyBlock(this.minecraft.level, this.destroyBlockPos, var1, -1.0F);
         if (SharedConstants.DEBUG_BLOCK_BREAK) {
            LOGGER.info("Stop dest {} {}", this.destroyBlockPos, var1);
         }

         this.connection.send(new ServerboundPlayerActionPacket(Action.ABORT_DESTROY_BLOCK, this.destroyBlockPos, Direction.DOWN));
         this.isDestroying = false;
         this.destroyProgress = 0.0F;
         this.minecraft.level.destroyBlockProgress(this.minecraft.player.getId(), this.destroyBlockPos, -1);
         this.minecraft.player.resetAttackStrengthTicker();
      }
   }

   public boolean hasMissTime() {
      return !this.localPlayerMode.isCreative();
   }

   public void spectatorNoAction() {
      this.connection.send(new ServerboundSpectatorActionPacket(OptionalInt.empty()));
   }

   public boolean continueDestroyBlock(BlockPos var1, Direction var2) {
      this.ensureHasSentCarriedItem();
      if (this.destroyDelay > 0) {
         this.destroyDelay--;
         return true;
      }

      LocalPlayer var10000 = this.minecraft.player;
      CallbackInfoReturnable var5 = new CallbackInfoReturnable("continueDestroyBlock", true);
      this.handler$zfo000$fabric_events_interaction_v0$method_2902/* $VF was: handler$zfo000$fabric-events-interaction-v0$method_2902 */(var1, var2, var5);
      if (var5.isCancelled()) {
         return var5.getReturnValueZ();
      }

      if (var10000.getAbilities().instabuild && this.minecraft.level.getWorldBorder().isWithinBounds(var1)) {
         this.destroyDelay = 5;
         BlockState var6 = this.minecraft.level.getBlockState(var1);
         this.minecraft.getTutorial().onDestroyBlock(this.minecraft.level, var1, var6, 1.0F);
         if (SharedConstants.DEBUG_BLOCK_BREAK) {
            LOGGER.info("Creative cont {} {}", var1, var6);
         }

         this.startPrediction(this.minecraft.level, var3x -> {
            this.destroyBlock(var1);
            return new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var1, var2, var3x);
         });
         return true;
      } else if (this.sameDestroyTarget(var1)) {
         BlockState var3 = this.minecraft.level.getBlockState(var1);
         if (var3.isAir()) {
            this.isDestroying = false;
            return false;
         }

         this.destroyProgress = this.destroyProgress + var3.getDestroyProgress(this.minecraft.player, this.minecraft.player.level(), var1);
         if (this.destroyTicks % 4.0F == 0.0F) {
            SoundType var4 = var3.getSoundType();
            this.minecraft
               .getSoundManager()
               .play(
                  new SimpleSoundInstance(
                     var4.getHitSound(),
                     SoundSource.BLOCKS,
                     (var4.getVolume() + 1.0F) / 8.0F,
                     var4.getPitch() * 0.5F,
                     SoundInstance.createUnseededRandom(),
                     var1
                  )
               );
         }

         this.destroyTicks++;
         this.minecraft.getTutorial().onDestroyBlock(this.minecraft.level, var1, var3, Mth.clamp(this.destroyProgress, 0.0F, 1.0F));
         if (this.destroyProgress >= 1.0F) {
            this.isDestroying = false;
            if (SharedConstants.DEBUG_BLOCK_BREAK) {
               LOGGER.info("Finished breaking {} {}", var1, var3);
            }

            this.startPrediction(this.minecraft.level, var3x -> {
               this.destroyBlock(var1);
               return new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var1, var2, var3x);
            });
            this.destroyProgress = 0.0F;
            this.destroyTicks = 0.0F;
            this.destroyDelay = 5;
         }

         this.minecraft.level.destroyBlockProgress(this.minecraft.player.getId(), this.destroyBlockPos, this.getDestroyStage());
         return true;
      } else {
         return this.startDestroyBlock(var1, var2);
      }
   }

   public boolean startDestroyBlock(BlockPos var1, Direction var2) {
      if (this.minecraft.player.blockActionRestricted(this.minecraft.level, var1, this.localPlayerMode)) {
         return false;
      }

      if (!this.minecraft.level.getWorldBorder().isWithinBounds(var1)) {
         return false;
      }

      LocalPlayer var10000 = this.minecraft.player;
      CallbackInfoReturnable var4 = new CallbackInfoReturnable("startDestroyBlock", true);
      this.handler$zfo000$fabric_events_interaction_v0$attackBlock/* $VF was: handler$zfo000$fabric-events-interaction-v0$attackBlock */(var1, var2, var4);
      if (var4.isCancelled()) {
         return var4.getReturnValueZ();
      }

      if (var10000.getAbilities().instabuild) {
         BlockState var3 = this.minecraft.level.getBlockState(var1);
         this.minecraft.getTutorial().onDestroyBlock(this.minecraft.level, var1, var3, 1.0F);
         if (SharedConstants.DEBUG_BLOCK_BREAK) {
            LOGGER.info("Creative start {} {}", var1, var3);
         }

         this.startPrediction(this.minecraft.level, var3x -> {
            this.destroyBlock(var1);
            return new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var1, var2, var3x);
         });
         this.destroyDelay = 5;
      } else if (!this.isDestroying || !this.sameDestroyTarget(var1)) {
         if (this.isDestroying) {
            if (SharedConstants.DEBUG_BLOCK_BREAK) {
               LOGGER.info("Abort old break {} {}", var1, this.minecraft.level.getBlockState(var1));
            }

            this.connection.send(new ServerboundPlayerActionPacket(Action.ABORT_DESTROY_BLOCK, this.destroyBlockPos, var2));
         }

         BlockState var5 = this.minecraft.level.getBlockState(var1);
         this.minecraft.getTutorial().onDestroyBlock(this.minecraft.level, var1, var5, 0.0F);
         if (SharedConstants.DEBUG_BLOCK_BREAK) {
            LOGGER.info("Start break {} {}", var1, var5);
         }

         this.startPrediction(this.minecraft.level, var4x -> {
            boolean var5x = !var5.isAir();
            if (var5x && this.destroyProgress == 0.0F) {
               var5.attack(this.minecraft.level, var1, this.minecraft.player);
            }

            if (var5x && var5.getDestroyProgress(this.minecraft.player, this.minecraft.player.level(), var1) >= 1.0F) {
               this.destroyBlock(var1);
            } else {
               this.isDestroying = true;
               this.destroyBlockPos = var1;
               this.destroyingItem = this.minecraft.player.getMainHandItem();
               this.destroyProgress = 0.0F;
               this.destroyTicks = 0.0F;
               this.minecraft.level.destroyBlockProgress(this.minecraft.player.getId(), this.destroyBlockPos, this.getDestroyStage());
            }

            return new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var1, var2, var4x);
         });
      }

      return true;
   }

   public boolean isDestroying() {
      return this.isDestroying;
   }

   public void piercingAttack(PiercingWeapon var1) {
      this.ensureHasSentCarriedItem();
      this.connection.send(new ServerboundPlayerActionPacket(Action.STAB, BlockPos.ZERO, Direction.DOWN));
      this.minecraft.player.onAttack();
      this.minecraft.player.postPiercingAttack();
      var1.makeSound(this.minecraft.player);
   }

   public void handlePickItemFromEntity(Entity var1, boolean var2) {
      this.connection.send(new ServerboundPickItemFromEntityPacket(var1.getId(), var2));
   }

   public void handlePickItemFromBlock(BlockPos var1, boolean var2) {
      this.connection.send(new ServerboundPickItemFromBlockPacket(var1, var2));
   }

   public void releaseUsingItem(Player var1) {
      this.ensureHasSentCarriedItem();
      this.connection.send(new ServerboundPlayerActionPacket(Action.RELEASE_USE_ITEM, BlockPos.ZERO, Direction.DOWN));
      var1.releaseUsingItem();
   }

   public GameType getPreviousPlayerMode() {
      return this.previousLocalPlayerMode;
   }

   public boolean isServerControlledInventory() {
      return this.minecraft.player.isPassenger() && this.minecraft.player.getVehicle() instanceof HasCustomInventoryScreen;
   }

   public InteractionResult interact(Player var1, Entity var2, EntityHitResult var3, InteractionHand var4) {
      this.ensureHasSentCarriedItem();
      Vec3 var5 = var3.getLocation().subtract(var2.getX(), var2.getY(), var2.getZ());
      this.connection.send(new ServerboundInteractPacket(var2.getId(), var4, var5, var1.isShiftKeyDown()));
      return (InteractionResult)(this.localPlayerMode == GameType.SPECTATOR ? InteractionResult.PASS : var1.interactOn(var2, var4, var5));
   }

   public InteractionResult useItemOn(LocalPlayer var1, InteractionHand var2, BlockHitResult var3) {
      this.ensureHasSentCarriedItem();
      if (!this.minecraft.level.getWorldBorder().isWithinBounds(var3.getBlockPos())) {
         return InteractionResult.FAIL;
      }

      MutableObject var4 = new MutableObject();
      ClientLevel var10001 = this.minecraft.level;
      PredictiveAction var10002 = var5x -> {
         var4.setValue(this.performUseItemOn(var1, var2, var3));
         return new ServerboundUseItemOnPacket(var2, var3, var5x);
      };
      CallbackInfoReturnable var5 = new CallbackInfoReturnable("useItemOn", true);
      this.handler$zfo000$fabric_events_interaction_v0$interactBlock/* $VF was: handler$zfo000$fabric-events-interaction-v0$interactBlock */(
         var1, var2, var3, var5
      );
      if (var5.isCancelled()) {
         return (InteractionResult)var5.getReturnValue();
      }

      this.startPrediction(var10001, var10002);
      return (InteractionResult)var4.get();
   }

   public void attack(Player var1, Entity var2) {
      b var5 = new b(true);
      var1 = var1;
      var2 = var2;
      if (!g2.X() && !g2.s(su.f(var2))) {
         _M.L();
         var5.c(true);
      }

      if (!var5.a()) {
         this.ensureHasSentCarriedItem();
         ClientPacketListener var10000 = this.connection;
         ServerboundAttackPacket var10001 = new ServerboundAttackPacket(var2.getId());
         CallbackInfo var3 = new CallbackInfo("attack", true);
         this.handler$zfo000$fabric_events_interaction_v0$attackEntity/* $VF was: handler$zfo000$fabric-events-interaction-v0$attackEntity */(var1, var2, var3);
         if (!var3.isCancelled()) {
            var10000.send(var10001);
            var1.attack(var2);
            var1.resetAttackStrengthTicker();
            b var4 = new b(false);
            var1 = var1;
            var2 = var2;
            if (!g2.X()) {
               g2.a(su.f(var2));
            }

            if (!var4.a()) {
               ;
            }
         }
      }
   }

   public GameType getPlayerMode() {
      return this.localPlayerMode;
   }

   public LocalPlayer createPlayer(ClientLevel var1, StatsCounter var2, ClientRecipeBook var3, Input var4, boolean var5) {
      return new LocalPlayer(this.minecraft, var1, this.connection, var2, var3, var4, var5, this.minecraft.computeChatAbilities());
   }

   public LocalPlayer createPlayer(ClientLevel var1, StatsCounter var2, ClientRecipeBook var3) {
      return this.createPlayer(var1, var2, var3, Input.EMPTY, false);
   }

   public void setLocalMode(GameType var1) {
      if (var1 != this.localPlayerMode) {
         this.previousLocalPlayerMode = this.localPlayerMode;
      }

      this.localPlayerMode = var1;
      this.localPlayerMode.updatePlayerAbilities(this.minecraft.player.getAbilities());
   }

   public void setLocalMode(GameType var1, GameType var2) {
      this.localPlayerMode = var1;
      this.previousLocalPlayerMode = var2;
      this.localPlayerMode.updatePlayerAbilities(this.minecraft.player.getAbilities());
   }

   public void adjustPlayer(Player var1) {
      this.localPlayerMode.updatePlayerAbilities(var1.getAbilities());
   }

   public void handlePlaceRecipe(int var1, RecipeDisplayId var2, boolean var3) {
      this.connection.send(new ServerboundPlaceRecipePacket(var1, var2, var3));
   }

   public void handleCreativeModeItemDrop(ItemStack var1) {
      boolean var2 = this.minecraft.gui.screen() instanceof AbstractContainerScreen && !(this.minecraft.gui.screen() instanceof CreativeModeInventoryScreen);
      if (this.minecraft.player.hasInfiniteMaterials() && !var2 && !var1.isEmpty() && this.connection.isFeatureEnabled(var1.getItem().requiredFeatures())) {
         this.connection.send(new ServerboundSetCreativeModeSlotPacket(-1, var1));
         this.minecraft.player.getDropSpamThrottler().increment();
      }
   }

   public void spectate(Entity var1) {
      this.connection.send(new ServerboundSpectatorActionPacket(OptionalInt.of(var1.getId())));
   }

   public boolean hasExperience() {
      return this.localPlayerMode.isSurvival();
   }

   public boolean canHurtPlayer() {
      return this.localPlayerMode.isSurvival();
   }

   public void handleCreativeModeItemAdd(ItemStack var1, int var2) {
      if (this.minecraft.player.hasInfiniteMaterials() && this.connection.isFeatureEnabled(var1.getItem().requiredFeatures())) {
         this.connection.send(new ServerboundSetCreativeModeSlotPacket(var2, var1));
      }
   }

   public final void ensureHasSentCarriedItem() {
      int var2 = this.minecraft.player.getInventory().getSelectedSlot();
      jE var3 = _P.P();
      int var1 = var3 == null ? var2 : var3.r();
      if (var1 != this.carriedIndex) {
         this.carriedIndex = var1;
         this.connection.send(new ServerboundSetCarriedItemPacket(this.carriedIndex));
      }
   }
}
