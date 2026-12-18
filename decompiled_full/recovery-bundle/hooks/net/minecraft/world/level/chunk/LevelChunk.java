package net.minecraft.world.level.chunk;

import a.FJ;
import a.Yt;
import a.pi;
import b.b;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.google.common.collect.UnmodifiableIterator;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.shorts.ShortList;
import it.unimi.dsi.fastutil.shorts.ShortListIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientBlockEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerBlockEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerBlockEntityEvents.Load;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerBlockEntityEvents.Unload;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.impl.attachment.AttachmentTargetImpl;
import net.fabricmc.fabric.impl.attachment.AttachmentTypeImpl;
import net.fabricmc.fabric.impl.attachment.sync.AttachmentChange;
import net.fabricmc.fabric.impl.attachment.sync.AttachmentSync;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.SectionPos;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundLevelChunkPacketData.BlockEntityTagOutput;
import net.minecraft.server.level.FullChunkStatus;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.ProblemReporter.ScopedCollector;
import net.minecraft.util.debug.DebugStructureInfo;
import net.minecraft.util.debug.DebugSubscriptions;
import net.minecraft.util.debug.DebugValueSource;
import net.minecraft.util.debug.DebugStructureInfo.Piece;
import net.minecraft.util.debug.DebugValueSource.Registration;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.TickingBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess.PackedTicks;
import net.minecraft.world.level.chunk.LevelChunk.1;
import net.minecraft.world.level.chunk.LevelChunk.BoundTickingBlockEntity;
import net.minecraft.world.level.chunk.LevelChunk.EntityCreationType;
import net.minecraft.world.level.chunk.LevelChunk.PostLoadProcessor;
import net.minecraft.world.level.chunk.LevelChunk.RebindableTickingBlockEntityWrapper;
import net.minecraft.world.level.chunk.LevelChunk.UnsavedListener;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.gameevent.EuclideanGameEventListenerRegistry;
import net.minecraft.world.level.gameevent.GameEventListener;
import net.minecraft.world.level.gameevent.GameEventListenerRegistry;
import net.minecraft.world.level.levelgen.DebugLevelSource;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.levelgen.blending.BlendingData;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.lighting.LightEngine;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.ticks.LevelChunkTicks;
import net.minecraft.world.ticks.TickContainerAccess;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class LevelChunk extends ChunkAccess implements DebugValueSource, AttachmentTargetImpl {
   private static final Logger LOGGER = LogUtils.getLogger();
   private static final TickingBlockEntity NULL_TICKER = new 1();
   private final Map<BlockPos, RebindableTickingBlockEntityWrapper> tickersInLevel = Maps.newHashMap();
   private boolean loaded;
   private final Level level;
   private Supplier<FullChunkStatus> fullStatus;
   private PostLoadProcessor postLoad;
   private final Int2ObjectMap<GameEventListenerRegistry> gameEventListenerRegistrySections;
   private final LevelChunkTicks<Block> blockTicks;
   private final LevelChunkTicks<Fluid> fluidTicks;
   private UnsavedListener unsavedListener = var0 -> {};

   public LevelChunk(ServerLevel var1, ProtoChunk var2, PostLoadProcessor var3) {
      this(
         var1,
         var2.getPos(),
         var2.getUpgradeData(),
         var2.unpackBlockTicks(),
         var2.unpackFluidTicks(),
         var2.getInhabitedTime(),
         var2.getSections(),
         var3,
         var2.getBlendingData()
      );
      if (!Collections.disjoint(var2.pendingBlockEntities.keySet(), var2.blockEntities.keySet())) {
         LOGGER.error("Chunk at {} contains duplicated block entities", var2.getPos());
      }

      for (BlockEntity var5 : var2.getBlockEntities().values()) {
         this.setBlockEntity(var5);
      }

      this.pendingBlockEntities.putAll(var2.getBlockEntityNbts());

      for (int var6 = 0; var6 < var2.getPostProcessing().length; var6++) {
         this.postProcessing[var6] = var2.getPostProcessing()[var6];
      }

      this.setAllStarts(var2.getAllStarts());
      this.setAllReferences(var2.getAllReferences());

      for (Entry var8 : var2.getHeightmaps()) {
         if (ChunkStatus.FULL.heightmapsAfter().contains(var8.getKey())) {
            this.setHeightmap((Types)var8.getKey(), ((Heightmap)var8.getValue()).getRawData());
         }
      }

      this.skyLightSources = var2.skyLightSources;
      this.setLightCorrect(var2.isLightCorrect());
      this.markUnsaved();
      this.handler$zdc000$fabric_data_attachment_api_v1$transferProtoChunkAttachment/* $VF was: handler$zdc000$fabric-data-attachment-api-v1$transferProtoChunkAttachment */(
         var1, var2, var3, null
      );
   }

   public LevelChunk(
      Level var1,
      ChunkPos var2,
      UpgradeData var3,
      LevelChunkTicks<Block> var4,
      LevelChunkTicks<Fluid> var5,
      long var6,
      LevelChunkSection[] var8,
      PostLoadProcessor var9,
      BlendingData var10
   ) {
      super(var2, var3, var1, var1.palettedContainerFactory(), var6, var8, var10);
      this.level = var1;
      this.gameEventListenerRegistrySections = new Int2ObjectOpenHashMap();

      for (Types var14 : Types.values()) {
         if (ChunkStatus.FULL.heightmapsAfter().contains(var14)) {
            this.heightmaps.put(var14, new Heightmap(this, var14));
         }
      }

      this.postLoad = var9;
      this.blockTicks = var4;
      this.fluidTicks = var5;
   }

   public LevelChunk(Level var1, ChunkPos var2) {
      this(var1, var2, UpgradeData.EMPTY, new LevelChunkTicks(), new LevelChunkTicks(), 0L, null, null, null);
   }

   public boolean isEmpty() {
      return false;
   }

   private boolean isTicking(BlockPos var1) {
      if (!this.level.getWorldBorder().isWithinBounds(var1)) {
         return false;
      } else {
         return !(this.level instanceof ServerLevel var2)
            ? true
            : this.getFullStatus().isOrAfter(FullChunkStatus.BLOCK_TICKING) && var2.areEntitiesLoaded(ChunkPos.pack(var1));
      }
   }

   public Level getLevel() {
      return this.level;
   }

   public void removeBlockEntity(BlockPos var1) {
      if (this.isInLevel()) {
         BlockEntity var2 = (BlockEntity)this.blockEntities.remove(var1);
         if (var2 != null) {
            if (this.level instanceof ServerLevel var3) {
               this.removeGameEventListener(var2, var3);
               var3.debugSynchronizers().dropBlockEntity(var1);
            }

            this.handler$zim000$fabric_lifecycle_events_v1$onRemoveBlockEntity/* $VF was: handler$zim000$fabric-lifecycle-events-v1$onRemoveBlockEntity */(
               var1, null, var2
            );
            var2.setRemoved();
         }
      }

      this.removeBlockEntityTicker(var1);
   }

   public TickContainerAccess<Fluid> getFluidTicks() {
      return this.fluidTicks;
   }

   public TickContainerAccess<Block> getBlockTicks() {
      return this.blockTicks;
   }

   private void handler$zim000$fabric_lifecycle_events_v1$onRemoveBlockEntity/* $VF was: handler$zim000$fabric-lifecycle-events-v1$onRemoveBlockEntity */(
      BlockPos var1, CallbackInfo var2, BlockEntity var3
   ) {
      if (var3 != null) {
         if (this.getLevel() instanceof ServerLevel) {
            ((Unload)ServerBlockEntityEvents.BLOCK_ENTITY_UNLOAD.invoker()).onUnload(var3, (ServerLevel)this.getLevel());
         } else if (this.getLevel() instanceof ClientLevel) {
            ((net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientBlockEntityEvents.Unload)ClientBlockEntityEvents.BLOCK_ENTITY_UNLOAD.invoker())
               .onUnload(var3, (ClientLevel)this.getLevel());
         }
      }
   }

   private void handler$zim000$fabric_lifecycle_events_v1$onRemoveBlockEntity/* $VF was: handler$zim000$fabric-lifecycle-events-v1$onRemoveBlockEntity */(
      BlockEntity var1, CallbackInfo var2, BlockEntity var3
   ) {
      if (var3 != null) {
         if (this.getLevel() instanceof ServerLevel) {
            ((Unload)ServerBlockEntityEvents.BLOCK_ENTITY_UNLOAD.invoker()).onUnload(var3, (ServerLevel)this.getLevel());
         } else if (this.getLevel() instanceof ClientLevel) {
            ((net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientBlockEntityEvents.Unload)ClientBlockEntityEvents.BLOCK_ENTITY_UNLOAD.invoker())
               .onUnload(var3, (ClientLevel)this.getLevel());
         }
      }
   }

   private void handler$zdc000$fabric_data_attachment_api_v1$transferProtoChunkAttachment/* $VF was: handler$zdc000$fabric-data-attachment-api-v1$transferProtoChunkAttachment */(
      ServerLevel var1, ProtoChunk var2, PostLoadProcessor var3, CallbackInfo var4
   ) {
      AttachmentTargetImpl.transfer(var2, this, false);
   }

   private Object modifyExpressionValue$zim000$fabric_lifecycle_events_v1$onLoadBlockEntity/* $VF was: modifyExpressionValue$zim000$fabric-lifecycle-events-v1$onLoadBlockEntity */(
      Object var1, BlockEntity var2
   ) {
      if (var2 != null && var2 != var1) {
         if (this.getLevel() instanceof ServerLevel) {
            ((Load)ServerBlockEntityEvents.BLOCK_ENTITY_LOAD.invoker()).onLoad(var2, (ServerLevel)this.getLevel());
         } else if (this.getLevel() instanceof ClientLevel) {
            ((net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientBlockEntityEvents.Load)ClientBlockEntityEvents.BLOCK_ENTITY_LOAD.invoker())
               .onLoad(var2, (ClientLevel)this.getLevel());
         }
      }

      return var1;
   }

   private Object redirect$zim000$fabric_lifecycle_events_v1$onRemoveBlockEntity/* $VF was: redirect$zim000$fabric-lifecycle-events-v1$onRemoveBlockEntity */(
      Map var1, Object var2
   ) {
      Object var3 = var1.remove(var2);
      if (var3 != null) {
         if (this.getLevel() instanceof ServerLevel) {
            ((Unload)ServerBlockEntityEvents.BLOCK_ENTITY_UNLOAD.invoker()).onUnload((BlockEntity)var3, (ServerLevel)this.getLevel());
         } else if (this.getLevel() instanceof ClientLevel) {
            ((net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientBlockEntityEvents.Unload)ClientBlockEntityEvents.BLOCK_ENTITY_UNLOAD.invoker())
               .onUnload((BlockEntity)var3, (ClientLevel)this.getLevel());
         }
      }

      return var3;
   }

   private <T extends BlockEntity> TickingBlockEntity createTicker(T var1, BlockEntityTicker<T> var2) {
      return new BoundTickingBlockEntity(this, var1, var2);
   }

   public void registerTickContainerInLevel(ServerLevel var1) {
      var1.getBlockTicks().addContainer(this.chunkPos, this.blockTicks);
      var1.getFluidTicks().addContainer(this.chunkPos, this.fluidTicks);
   }

   public void registerAllBlockEntitiesAfterLevelLoad() {
      this.blockEntities.values().forEach(var1 -> {
         if (this.level instanceof ServerLevel var2) {
            this.addGameEventListener(var1, var2);
         }

         this.level.onBlockEntityAdded(var1);
         this.updateBlockEntityTicker(var1);
      });
   }

   private void removeGameEventListenerRegistry(int var1) {
      this.gameEventListenerRegistrySections.remove(var1);
   }

   public void fabric_computeInitialSyncChanges(ServerPlayer var1, Consumer var2) {
      super.fabric_computeInitialSyncChanges(var1, var2);

      for (BlockEntity var4 : this.getBlockEntities().values()) {
         ((AttachmentTargetImpl)var4).fabric_computeInitialSyncChanges(var1, var2);
      }
   }

   public void unpackTicks(long var1) {
      this.blockTicks.unpack(var1);
      this.fluidTicks.unpack(var1);
   }

   public BlockState getBlockState(BlockPos var1) {
      int var2 = var1.getX();
      int var3 = var1.getY();
      int var4 = var1.getZ();
      if (this.level.isDebug()) {
         BlockState var9 = null;
         if (var3 == 60) {
            var9 = Blocks.BARRIER.defaultBlockState();
         }

         if (var3 == 70) {
            var9 = DebugLevelSource.getBlockStateFor(var2, var4);
         }

         return var9 == null ? Blocks.AIR.defaultBlockState() : var9;
      } else {
         try {
            int var5 = this.getSectionIndex(var3);
            if (var5 >= 0 && var5 < this.sections.length) {
               LevelChunkSection var10 = this.sections[var5];
               if (!var10.hasOnlyAir()) {
                  return var10.getBlockState(var2 & 15, var3 & 15, var4 & 15);
               }
            }

            return Blocks.AIR.defaultBlockState();
         } catch (Throwable var8) {
            CrashReport var6 = CrashReport.forThrowable(var8, "Getting block state");
            CrashReportCategory var7 = var6.addCategory("Block being got");
            var7.setDetail("Location", () -> CrashReportCategory.formatLocation(this, var2, var3, var4));
            throw new ReportedException(var6);
         }
      }
   }

   public FluidState getFluidState(BlockPos var1) {
      return this.getFluidState(var1.getX(), var1.getY(), var1.getZ());
   }

   public FluidState getFluidState(int var1, int var2, int var3) {
      try {
         int var4 = this.getSectionIndex(var2);
         if (var4 >= 0 && var4 < this.sections.length) {
            LevelChunkSection var8 = this.sections[var4];
            if (!var8.hasOnlyAir()) {
               return var8.getFluidState(var1 & 15, var2 & 15, var3 & 15);
            }
         }

         return Fluids.EMPTY.defaultFluidState();
      } catch (Throwable var7) {
         CrashReport var5 = CrashReport.forThrowable(var7, "Getting fluid state");
         CrashReportCategory var6 = var5.addCategory("Block being got");
         var6.setDetail("Location", () -> CrashReportCategory.formatLocation(this, var1, var2, var3));
         throw new ReportedException(var5);
      }
   }

   public BlockEntity getBlockEntity(BlockPos var1, EntityCreationType var2) {
      BlockEntity var3 = (BlockEntity)this.blockEntities.get(var1);
      if (var3 == null) {
         CompoundTag var4 = (CompoundTag)this.pendingBlockEntities.remove(var1);
         if (var4 != null) {
            BlockEntity var5 = this.promotePendingBlockEntity(var1, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      if (var3 == null) {
         if (var2 == EntityCreationType.IMMEDIATE) {
            var3 = this.createBlockEntity(var1);
            if (var3 != null) {
               this.addAndRegisterBlockEntity(var3);
            }
         }
      } else if (var3.isRemoved()) {
         BlockPos var7 = var1;
         Map var6 = this.blockEntities;
         this.redirect$zim000$fabric_lifecycle_events_v1$onRemoveBlockEntity/* $VF was: redirect$zim000$fabric-lifecycle-events-v1$onRemoveBlockEntity */(
            var6, var7
         );
         return null;
      }

      return var3;
   }

   public BlockEntity getBlockEntity(BlockPos var1) {
      return this.getBlockEntity(var1, EntityCreationType.CHECK);
   }

   public boolean fabric_shouldTryToSync() {
      return !this.level.isClientSide();
   }

   public void fabric_syncChange(AttachmentType var1, AttachmentChange var2) {
      if (this.level instanceof ServerLevel var3) {
         PlayerLookup.tracking(var3, this.getPos()).forEach(var3x -> {
            if (((AttachmentTypeImpl)var1).syncPredicate().test(this, var3x)) {
               AttachmentSync.trySync(var2, var3x);
            }
         });
      }
   }

   public void registerDebugValues(ServerLevel var1, Registration var2) {
      if (!this.getAllStarts().isEmpty()) {
         var2.register(DebugSubscriptions.STRUCTURES, () -> {
            ArrayList var1x = new ArrayList();

            for (StructureStart var3 : this.getAllStarts().values()) {
               BoundingBox var4 = var3.getBoundingBox();
               List var5 = var3.getPieces();
               ArrayList var6 = new ArrayList(var5.size());

               for (int var7 = 0; var7 < var5.size(); var7++) {
                  boolean var8 = var7 == 0;
                  var6.add(new Piece(((StructurePiece)var5.get(var7)).getBoundingBox(), var8));
               }

               var1x.add(new DebugStructureInfo(var4, var6));
            }

            return var1x;
         });
      }

      var2.register(DebugSubscriptions.RAIDS, () -> var1.getRaids().getRaidCentersInChunk(this.chunkPos));
   }

   public RegistryAccess fabric_getRegistryAccess() {
      return this.level.registryAccess();
   }

   public FullChunkStatus getFullStatus() {
      return this.fullStatus == null ? FullChunkStatus.FULL : this.fullStatus.get();
   }

   public BlockState setBlockState(BlockPos var1, BlockState var2, int var3) {
      new b(false);
      var1 = var1;
      var2 = var2;
      Yt var19 = new Yt(pi.B(var1), FJ.I(var2));
      var19.R();
      int var4 = var1.getY();
      LevelChunkSection var5 = this.getSection(this.getSectionIndex(var4));
      boolean var6 = var5.hasOnlyAir();
      if (var6 && var2.isAir()) {
         return null;
      }

      int var7 = var1.getX() & 15;
      int var8 = var4 & 15;
      int var9 = var1.getZ() & 15;
      BlockState var10 = var5.setBlockState(var7, var8, var9, var2);
      if (var10 == var2) {
         return null;
      }

      Block var11 = var2.getBlock();
      ((Heightmap)this.heightmaps.get(Types.MOTION_BLOCKING)).update(var7, var4, var9, var2);
      ((Heightmap)this.heightmaps.get(Types.MOTION_BLOCKING_NO_LEAVES)).update(var7, var4, var9, var2);
      ((Heightmap)this.heightmaps.get(Types.OCEAN_FLOOR)).update(var7, var4, var9, var2);
      ((Heightmap)this.heightmaps.get(Types.WORLD_SURFACE)).update(var7, var4, var9, var2);
      boolean var12 = var5.hasOnlyAir();
      if (var6 != var12) {
         this.level.getChunkSource().getLightEngine().updateSectionStatus(var1, var12);
         this.level.getChunkSource().onSectionEmptinessChanged(this.chunkPos.x(), SectionPos.blockToSectionCoord(var4), this.chunkPos.z(), var12);
      }

      if (LightEngine.hasDifferentLightProperties(var10, var2)) {
         ProfilerFiller var13 = Profiler.get();
         var13.push("updateSkyLightSources");
         this.skyLightSources.update(this, var7, var4, var9);
         var13.popPush("queueCheckLight");
         this.level.getChunkSource().getLightEngine().checkBlock(var1);
         var13.pop();
      }

      boolean var22 = !var10.is(var11);
      boolean var14 = (var3 & 64) != 0;
      boolean var15 = (var3 & 256) == 0;
      if (var22 && var10.hasBlockEntity() && !var2.shouldChangedStateKeepBlockEntity(var10)) {
         if (!this.level.isClientSide() && var15) {
            BlockEntity var16 = this.level.getBlockEntity(var1);
            if (var16 != null) {
               var16.preRemoveSideEffects(var1, var10);
            }
         }

         this.removeBlockEntity(var1);
      }

      if ((var22 || var11 instanceof BaseRailBlock) && this.level instanceof ServerLevel var23 && ((var3 & 1) != 0 || var14)) {
         var10.affectNeighborsAfterRemoval(var23, var1, var14);
      }

      if (!var5.getBlockState(var7, var8, var9).is(var11)) {
         return null;
      }

      if (!this.level.isClientSide() && (var3 & 512) == 0) {
         var2.onPlace(this.level, var1, var10, var14);
      }

      if (var2.hasBlockEntity() && var5.getBlockState(var7, var8, var9).is(var11)) {
         BlockEntity var24 = this.getBlockEntity(var1, EntityCreationType.CHECK);
         if (var24 != null && !var24.isValidBlockState(var2)) {
            LOGGER.warn("Found mismatched block entity @ {}: type = {}, state = {}", new Object[]{var1, var24.typeHolder().getRegisteredName(), var2});
            this.removeBlockEntity(var1);
            var24 = null;
         }

         if (var24 == null) {
            var24 = ((EntityBlock)var11).newBlockEntity(var1, var2);
            if (var24 != null) {
               this.addAndRegisterBlockEntity(var24);
            }
         } else {
            var24.setBlockState(var2);
            this.updateBlockEntityTicker(var24);
         }
      }

      this.markUnsaved();
      return var10;
   }

   public void addAndRegisterBlockEntity(BlockEntity var1) {
      this.setBlockEntity(var1);
      if (this.isInLevel()) {
         if (this.level instanceof ServerLevel var2) {
            this.addGameEventListener(var1, var2);
         }

         this.level.onBlockEntityAdded(var1);
         this.updateBlockEntityTicker(var1);
      }
   }

   public void setBlockEntity(BlockEntity var1) {
      BlockPos var2 = var1.getBlockPos();
      BlockState var3 = this.getBlockState(var2);
      if (!var3.hasBlockEntity()) {
         LOGGER.warn("Trying to set block entity {} at position {}, but state {} does not allow it", new Object[]{var1, var2, var3});
      } else {
         BlockState var4 = var1.getBlockState();
         if (var3 != var4) {
            if (!var1.getType().isValid(var3)) {
               LOGGER.warn("Trying to set block entity {} at position {}, but state {} does not allow it", new Object[]{var1, var2, var3});
               return;
            }

            if (var3.getBlock() != var4.getBlock()) {
               LOGGER.warn("Block state mismatch on block entity {} in position {}, {} != {}, updating", new Object[]{var1, var2, var3, var4});
            }

            var1.setBlockState(var3);
         }

         var1.setLevel(this.level);
         var1.clearRemoved();
         BlockEntity var5 = (BlockEntity)this.modifyExpressionValue$zim000$fabric_lifecycle_events_v1$onLoadBlockEntity/* $VF was: modifyExpressionValue$zim000$fabric-lifecycle-events-v1$onLoadBlockEntity */(
            this.blockEntities.put(var2.immutable(), var1), var1
         );
         if (var5 != null && var5 != var1) {
            var5.setRemoved();
            this.handler$zim000$fabric_lifecycle_events_v1$onRemoveBlockEntity/* $VF was: handler$zim000$fabric-lifecycle-events-v1$onRemoveBlockEntity */(
               var1, null, var5
            );
         }
      }
   }

   public void markUnsaved() {
      boolean var1 = this.isUnsaved();
      super.markUnsaved();
      if (!var1) {
         this.unsavedListener.setUnsaved(this.chunkPos);
      }
   }

   public void unregisterTickContainerFromLevel(ServerLevel var1) {
      var1.getBlockTicks().removeContainer(this.chunkPos);
      var1.getFluidTicks().removeContainer(this.chunkPos);
   }

   public void clearAllBlockEntities() {
      this.blockEntities.values().forEach(BlockEntity::setRemoved);
      this.blockEntities.clear();
      this.tickersInLevel.values().forEach(var0 -> var0.rebind(NULL_TICKER));
      this.tickersInLevel.clear();
   }

   @Deprecated
   public void addEntity(Entity var1) {
   }

   private boolean isInLevel() {
      return this.loaded || this.level.isClientSide();
   }

   public void setLoaded(boolean var1) {
      this.loaded = var1;
   }

   public Map<BlockPos, BlockEntity> getBlockEntities() {
      return this.blockEntities;
   }

   private BlockEntity createBlockEntity(BlockPos var1) {
      BlockState var2 = this.getBlockState(var1);
      return !var2.hasBlockEntity() ? null : ((EntityBlock)var2.getBlock()).newBlockEntity(var1, var2);
   }

   public GameEventListenerRegistry getListenerRegistry(int var1) {
      return this.level instanceof ServerLevel var2
         ? (GameEventListenerRegistry)this.gameEventListenerRegistrySections
            .computeIfAbsent(var1, var3 -> new EuclideanGameEventListenerRegistry(var2, var1, this::removeGameEventListenerRegistry))
         : super.getListenerRegistry(var1);
   }

   private <T extends BlockEntity> void removeGameEventListener(T var1, ServerLevel var2) {
      if (var1.getBlockState().getBlock() instanceof EntityBlock var4) {
         GameEventListener var5 = var4.getListener(var2, var1);
         if (var5 != null) {
            int var6 = SectionPos.blockToSectionCoord(var1.getBlockPos().getY());
            GameEventListenerRegistry var7 = this.getListenerRegistry(var6);
            var7.unregister(var5);
         }
      }
   }

   public void runPostLoad() {
      if (this.postLoad != null) {
         this.postLoad.run(this);
         this.postLoad = null;
      }
   }

   public ChunkStatus getPersistedStatus() {
      return ChunkStatus.FULL;
   }

   public void setFullStatus(Supplier<FullChunkStatus> var1) {
      this.fullStatus = var1;
   }

   public void setUnsavedListener(UnsavedListener var1) {
      this.unsavedListener = var1;
      if (this.isUnsaved()) {
         var1.setUnsaved(this.chunkPos);
      }
   }

   private void removeBlockEntityTicker(BlockPos var1) {
      RebindableTickingBlockEntityWrapper var2 = this.tickersInLevel.remove(var1);
      if (var2 != null) {
         var2.rebind(NULL_TICKER);
      }
   }

   public PackedTicks getTicksForSerialization(long var1) {
      return new PackedTicks(this.blockTicks.pack(var1), this.fluidTicks.pack(var1));
   }

   public void replaceBiomes(FriendlyByteBuf var1) {
      for (LevelChunkSection var5 : this.sections) {
         var5.readBiomes(var1);
      }
   }

   public CompoundTag getBlockEntityNbtForSaving(BlockPos var1, Provider var2) {
      BlockEntity var3 = this.getBlockEntity(var1);
      if (var3 != null && !var3.isRemoved()) {
         CompoundTag var5 = var3.saveWithFullMetadata(this.level.registryAccess());
         var5.putBoolean("keepPacked", false);
         return var5;
      }

      CompoundTag var4 = (CompoundTag)this.pendingBlockEntities.get(var1);
      if (var4 != null) {
         var4 = var4.copy();
         var4.putBoolean("keepPacked", true);
      }

      return var4;
   }

   public void postProcessGeneration(ServerLevel var1) {
      ChunkPos var2 = this.getPos();

      for (int var3 = 0; var3 < this.postProcessing.length; var3++) {
         ShortList var4 = this.postProcessing[var3];
         if (var4 != null) {
            ShortListIterator var5 = var4.iterator();

            while (var5.hasNext()) {
               Short var6 = (Short)var5.next();
               BlockPos var7 = ProtoChunk.unpackOffsetCoordinates(var6, this.getSectionYFromSectionIndex(var3), var2);
               BlockState var8 = this.getBlockState(var7);
               FluidState var9 = var8.getFluidState();
               if (!var9.isEmpty()) {
                  var9.tick(var1, var7, var8);
               }

               if (var8.getBlock() instanceof LiquidBlock) {
                  var8.tick(var1, var7, var1.getRandom());
               } else {
                  BlockState var10 = Block.updateFromNeighbourShapes(var8, var1, var7);
                  if (var10 != var8) {
                     var1.setBlock(var7, var10, 276);
                  }
               }
            }

            var4.clear();
         }
      }

      UnmodifiableIterator var11 = ImmutableList.copyOf(this.pendingBlockEntities.keySet()).iterator();

      while (var11.hasNext()) {
         BlockPos var12 = (BlockPos)var11.next();
         this.getBlockEntity(var12);
      }

      this.pendingBlockEntities.clear();
      this.upgradeData.upgrade(this);
   }

   private BlockEntity promotePendingBlockEntity(BlockPos var1, CompoundTag var2) {
      BlockState var4 = this.getBlockState(var1);
      BlockEntity var3;
      if ("DUMMY".equals(var2.getStringOr("id", ""))) {
         if (var4.hasBlockEntity()) {
            var3 = ((EntityBlock)var4.getBlock()).newBlockEntity(var1, var4);
         } else {
            var3 = null;
            LOGGER.warn("Tried to load a DUMMY block entity @ {} but found not block entity block {} at location", var1, var4);
         }
      } else {
         var3 = BlockEntity.loadStatic(var1, var4, var2, this.level.registryAccess());
      }

      if (var3 != null) {
         var3.setLevel(this.level);
         this.addAndRegisterBlockEntity(var3);
      } else {
         LOGGER.warn("Tried to load a block entity for block {} but failed at location {}", var4, var1);
      }

      return var3;
   }

   private <T extends BlockEntity> void addGameEventListener(T var1, ServerLevel var2) {
      if (var1.getBlockState().getBlock() instanceof EntityBlock var4) {
         GameEventListener var5 = var4.getListener(var2, var1);
         if (var5 != null) {
            this.getListenerRegistry(SectionPos.blockToSectionCoord(var1.getBlockPos().getY())).register(var5);
         }
      }
   }

   public void replaceWithPacketData(FriendlyByteBuf var1, Map<Types, long[]> var2, Consumer<BlockEntityTagOutput> var3) {
      this.clearAllBlockEntities();

      for (LevelChunkSection var7 : this.sections) {
         var7.read(var1);
      }

      var2.forEach(this::setHeightmap);
      this.initializeLightSources();
      ScopedCollector var10 = new ScopedCollector(this.problemPath(), LOGGER);

      try {
         var3.accept((var2x, var3x, var4) -> {
            BlockEntity var5 = this.getBlockEntity(var2x, EntityCreationType.IMMEDIATE);
            if (var5 != null && var4 != null && var5.getType() == var3x) {
               var5.loadWithComponents(TagValueInput.create(var10.forChild(var5.problemPath()), this.level.registryAccess(), var4));
            }
         });
      } catch (Throwable var9) {
         try {
            var10.close();
         } catch (Throwable var8) {
            var9.addSuppressed(var8);
         }

         throw var9;
      }

      var10.close();
   }

   private <T extends BlockEntity> void updateBlockEntityTicker(T var1) {
      BlockState var2 = var1.getBlockState();
      BlockEntityTicker var3 = var2.getTicker(this.level, var1.getType());
      if (var3 == null) {
         this.removeBlockEntityTicker(var1.getBlockPos());
      } else {
         this.tickersInLevel.compute(var1.getBlockPos(), (var3x, var4) -> {
            TickingBlockEntity var5 = this.createTicker(var1, var3);
            if (var4 != null) {
               var4.rebind(var5);
               return (RebindableTickingBlockEntityWrapper)var4;
            } else if (this.isInLevel()) {
               RebindableTickingBlockEntityWrapper var6 = new RebindableTickingBlockEntityWrapper(var5);
               this.level.addBlockEntityTicker(var6);
               return var6;
            } else {
               return null;
            }
         });
      }
   }
}
