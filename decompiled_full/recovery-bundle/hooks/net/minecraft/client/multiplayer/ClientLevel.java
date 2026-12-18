package net.minecraft.client.multiplayer;

import a.JC;
import a.Jm;
import a.Yr;
import a.Yv;
import a.pi;
import a.su;
import a.tf;
import b.b;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.function.BooleanSupplier;
import net.caffeinemc.mods.sodium.client.render.chunk.map.ChunkTracker;
import net.fabricmc.fabric.api.attachment.v1.GlobalAttachments;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndLevelTick;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartLevelTick;
import net.fabricmc.fabric.impl.client.rendering.ColorResolverRegistryImpl;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.SharedConstants;
import net.minecraft.client.Camera;
import net.minecraft.client.ClientClockManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockTintCache;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.gui.screens.WinScreen;
import net.minecraft.client.multiplayer.CacheSlot.Cleaner;
import net.minecraft.client.multiplayer.ClientLevel.ClientLevelData;
import net.minecraft.client.multiplayer.ClientLevel.EntityCallbacks;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.client.particle.TerrainParticle;
import net.minecraft.client.particle.FireworkParticles.Starter;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.EndFlashState;
import net.minecraft.client.renderer.LevelEventHandler;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.client.resources.sounds.DirectionalSoundInstance;
import net.minecraft.client.resources.sounds.EntityBoundSoundInstance;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Cursor3D;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.SectionPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ExplosionParticleInfo;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.BlockDestructionProgress;
import net.minecraft.server.level.ParticleStatus;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.util.profiling.Zone;
import net.minecraft.util.profiling.jfr.JvmProfiler;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.TickRateManager;
import net.minecraft.world.attribute.AmbientParticle;
import net.minecraft.world.attribute.EnvironmentAttributeSystem;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.attribute.EnvironmentAttributeSystem.Builder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.boss.enderdragon.EnderDragonPart;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.item.crafting.RecipeAccess;
import net.minecraft.world.level.CardinalLighting;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ColorResolver;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.Level.ExplosionInteraction;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.Biome.Precipitation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.FuelValues;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.entity.EntityTickList;
import net.minecraft.world.level.entity.LevelEntityGetter;
import net.minecraft.world.level.entity.TransientEntitySectionManager;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.GameEvent.Context;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import net.minecraft.world.level.storage.LevelData.RespawnData;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.ticks.BlackholeTickAccess;
import net.minecraft.world.ticks.LevelTickAccess;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class ClientLevel extends Level implements BlockAndTintGetter, Cleaner<ClientLevel>, ,  {
   private static final Logger LOGGER = LogUtils.getLogger();
   public static final Component DEFAULT_QUIT_MESSAGE = Component.translatable("multiplayer.status.quitting");
   private static final double FLUID_PARTICLE_SPAWN_OFFSET = 0.05;
   private static final int NORMAL_LIGHT_UPDATES_PER_FRAME = 10;
   private static final int LIGHT_UPDATE_QUEUE_SIZE_THRESHOLD = 1000;
   private static final float RAIN_PARTICLES_PER_BLOCK = 0.225F;
   private static final int RAIN_RADIUS = 10;
   private final EntityTickList tickingEntities;
   private final TransientEntitySectionManager<Entity> entityStorage;
   private final ClientPacketListener connection;
   private final LevelExtractor levelExtractor;
   private final LevelEventHandler levelEventHandler;
   private final ClientLevelData clientLevelData;
   private final TickRateManager tickRateManager;
   private final EndFlashState endFlashState;
   private final Minecraft minecraft;
   private final List<AbstractClientPlayer> players;
   private final List<EnderDragonPart> dragonParts;
   private final Map<MapId, MapItemSavedData> mapData;
   private int skyFlashTime;
   private int rainSoundTime;
   private final Object2ObjectArrayMap<ColorResolver, BlockTintCache> tintCaches;
   private final ClientChunkCache chunkSource;
   private final Deque<Runnable> lightUpdateQueue;
   private int serverSimulationDistance;
   public BlockStatePredictionHandler blockStatePredictionHandler;
   private final Set<BlockEntity> globallyRenderedBlockEntities;
   private final ClientExplosionTracker explosionTracker;
   private final WorldBorder worldBorder;
   private final EnvironmentAttributeSystem environmentAttributes;
   private final Int2ObjectMap<BlockDestructionProgress> destroyingBlocks;
   private final Long2ObjectMap<SortedSet<BlockDestructionProgress>> destructionProgress;
   private final int seaLevel;
   private static final Set<Item> MARKER_PARTICLE_ITEMS = Set.of(Items.BARRIER, Items.LIGHT);
   private final Reference2ReferenceMap customColorCache = ColorResolverRegistryImpl.createCustomCacheMap(
      var1x -> new BlockTintCache(var2x -> this.calculateBlockTint(var2x, var1x))
   );
   private long biomeZoomSeed;
   private final ChunkTracker chunkTracker = new ChunkTracker();

   public ClientLevel(
      ClientPacketListener var1,
      ClientLevelData var2,
      ResourceKey<Level> var3,
      Holder<DimensionType> var4,
      int var5,
      int var6,
      LevelExtractor var7,
      boolean var8,
      long var9,
      int var11
   ) {
      super(var2, var3, var1.registryAccess(), var4, true, var8, var9, 1000000);
      this.tickingEntities = new EntityTickList();
      this.entityStorage = new TransientEntitySectionManager(Entity.class, new EntityCallbacks(this));
      this.minecraft = Minecraft.getInstance();
      this.players = Lists.newArrayList();
      this.dragonParts = Lists.newArrayList();
      this.mapData = Maps.newHashMap();
      this.tintCaches = (Object2ObjectArrayMap<ColorResolver, BlockTintCache>)Util.make(
         new Object2ObjectArrayMap(3),
         var1x -> {
            var1x.put(BiomeColors.GRASS_COLOR_RESOLVER, new BlockTintCache(var1xx -> this.calculateBlockTint(var1xx, BiomeColors.GRASS_COLOR_RESOLVER)));
            var1x.put(BiomeColors.FOLIAGE_COLOR_RESOLVER, new BlockTintCache(var1xx -> this.calculateBlockTint(var1xx, BiomeColors.FOLIAGE_COLOR_RESOLVER)));
            var1x.put(
               BiomeColors.DRY_FOLIAGE_COLOR_RESOLVER, new BlockTintCache(var1xx -> this.calculateBlockTint(var1xx, BiomeColors.DRY_FOLIAGE_COLOR_RESOLVER))
            );
            var1x.put(BiomeColors.WATER_COLOR_RESOLVER, new BlockTintCache(var1xx -> this.calculateBlockTint(var1xx, BiomeColors.WATER_COLOR_RESOLVER)));
         }
      );
      this.lightUpdateQueue = Queues.newArrayDeque();
      this.blockStatePredictionHandler = new BlockStatePredictionHandler();
      this.globallyRenderedBlockEntities = new ReferenceOpenHashSet();
      this.explosionTracker = new ClientExplosionTracker();
      this.worldBorder = new WorldBorder();
      this.destroyingBlocks = new Int2ObjectOpenHashMap();
      this.destructionProgress = new Long2ObjectOpenHashMap();
      this.connection = var1;
      this.chunkSource = new ClientChunkCache(this, var5);
      this.tickRateManager = new TickRateManager();
      this.clientLevelData = var2;
      this.levelExtractor = var7;
      this.seaLevel = var11;
      this.levelEventHandler = new LevelEventHandler(this.minecraft, this);
      this.endFlashState = ((DimensionType)var4.value()).hasEndFlashes() ? new EndFlashState() : null;
      this.setRespawnData(RespawnData.of(var3, new BlockPos(8, 64, 8), 0.0F, 0.0F));
      this.serverSimulationDistance = var6;
      this.environmentAttributes = this.addEnvironmentAttributeLayers(EnvironmentAttributeSystem.builder()).build();
      this.updateSkyBrightness();
      this.handler$bfj000$sodium$captureSeed(var1, var2, var3, var4, var5, var6, var7, var8, var9, var11, null);
   }

   public String toString() {
      return "ClientLevel";
   }

   public void update() {
      ProfilerFiller var1 = Profiler.get();
      var1.push("populateLightUpdates");
      this.pollLightUpdates();
      var1.popPush("runLightUpdates");
      this.getChunkSource().getLightEngine().runLightUpdates();
      var1.pop();
   }

   public void unload(LevelChunk var1) {
      this.handler$bfl000$sodium$trackChunkUnload(var1, null);
      var1.clearAllBlockEntities();
      this.chunkSource.getLightEngine().setLightEnabled(var1.getPos(), false);
      this.entityStorage.stopTicking(var1.getPos());
   }

   public void tick(BooleanSupplier var1) {
      this.updateSkyBrightness();
      if (this.tickRateManager().runsNormally()) {
         this.getWorldBorder().tick();
         this.tickTime();
         this.tickWeatherEffects();
         this.removeBlockBreakingProgress();
      }

      if (this.skyFlashTime > 0) {
         this.setSkyFlashTime(this.skyFlashTime - 1);
      }

      if (this.endFlashState != null) {
         this.endFlashState.tick(this.getDefaultClockTime());
         if (this.endFlashState.flashStartedThisTick() && !(this.minecraft.gui.screen() instanceof WinScreen)) {
            this.minecraft
               .getSoundManager()
               .playDelayed(
                  new DirectionalSoundInstance(
                     SoundEvents.WEATHER_END_FLASH,
                     SoundSource.WEATHER,
                     this.random,
                     this.minecraft.gameRenderer.mainCamera(),
                     this.endFlashState.getXAngle(),
                     this.endFlashState.getYAngle()
                  ),
                  30
               );
         }
      }

      this.explosionTracker.tick(this);
      Zone var2 = Profiler.get().zone("blocks");

      try {
         this.chunkSource.tick(var1, true);
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }

      JvmProfiler.INSTANCE.onClientTick(this.minecraft.getFps());
      this.environmentAttributes().invalidateTickCache();
      this.handler$zij000$fabric_lifecycle_events_v1$endLevelTick/* $VF was: handler$zij000$fabric-lifecycle-events-v1$endLevelTick */(null);
   }

   protected LevelEntityGetter<Entity> getEntities() {
      return this.entityStorage.getEntityGetter();
   }

   public Entity getEntity(int var1) {
      return (Entity)this.getEntities().get(var1);
   }

   public void handler$zij000$fabric_lifecycle_events_v1$endLevelTick/* $VF was: handler$zij000$fabric-lifecycle-events-v1$endLevelTick */(CallbackInfo var1) {
      ((EndLevelTick)ClientTickEvents.END_LEVEL_TICK.invoker()).onEndTick(this);
   }

   private void handler$zpa000$fabric_rendering_v1$onReloadColor/* $VF was: handler$zpa000$fabric-rendering-v1$onReloadColor */(CallbackInfo var1) {
      ObjectIterator var2 = this.customColorCache.values().iterator();

      while (var2.hasNext()) {
         BlockTintCache var3 = (BlockTintCache)var2.next();
         var3.invalidateAll();
      }
   }

   private void handler$zpa000$fabric_rendering_v1$onResetChunkColor/* $VF was: handler$zpa000$fabric-rendering-v1$onResetChunkColor */(
      ChunkPos var1, CallbackInfo var2
   ) {
      ObjectIterator var3 = this.customColorCache.values().iterator();

      while (var3.hasNext()) {
         BlockTintCache var4 = (BlockTintCache)var3.next();
         var4.invalidateForChunk(var1.x(), var1.z());
      }
   }

   private void handler$zij000$fabric_lifecycle_events_v1$startLevelTick/* $VF was: handler$zij000$fabric-lifecycle-events-v1$startLevelTick */(
      CallbackInfo var1
   ) {
      ((StartLevelTick)ClientTickEvents.START_LEVEL_TICK.invoker()).onStartTick(this);
   }

   public List<AbstractClientPlayer> players() {
      return this.players;
   }

   public FeatureFlagSet enabledFeatures() {
      return this.connection.enabledFeatures();
   }

   public LevelTickAccess<Fluid> getFluidTicks() {
      return BlackholeTickAccess.emptyLevelList();
   }

   public LevelTickAccess<Block> getBlockTicks() {
      return BlackholeTickAccess.emptyLevelList();
   }

   public GlobalAttachments globalAttachments() {
      return this.connection.globalAttachments();
   }

   private Object modifyExpressionValue$zpa000$fabric_rendering_v1$modifyNullCache/* $VF was: modifyExpressionValue$zpa000$fabric-rendering-v1$modifyNullCache */(
      Object var1, BlockPos var2, ColorResolver var3
   ) {
      if (var1 == null) {
         var1 = this.customColorCache.get(var3);
         if (var1 == null) {
            throw new UnsupportedOperationException("ClientLevel.getColor called with unregistered ColorResolver " + var3);
         }
      }

      return var1;
   }

   public void explode(
      Entity var1,
      DamageSource var2,
      ExplosionDamageCalculator var3,
      double var4,
      double var6,
      double var8,
      float var10,
      boolean var11,
      ExplosionInteraction var12,
      ParticleOptions var13,
      ParticleOptions var14,
      WeightedList<ExplosionParticleInfo> var15,
      Holder<SoundEvent> var16
   ) {
   }

   public void setServerVerifiedBlockState(BlockPos var1, BlockState var2, int var3) {
      if (!this.blockStatePredictionHandler.updateKnownServerState(var1, var2)) {
         super.setBlock(var1, var2, var3, 512);
      }
   }

   BlockStatePredictionHandler getBlockStatePredictionHandler() {
      return this.blockStatePredictionHandler;
   }

   private Builder addEnvironmentAttributeLayers(Builder var1) {
      var1.addDefaultLayers(this);
      int var2 = ARGB.color(204, 204, 255);
      var1.addTimeBasedLayer(EnvironmentAttributes.SKY_COLOR, (var2x, var3) -> this.getSkyFlashTime() > 0 ? ARGB.srgbLerp(0.22F, var2x, var2) : var2x);
      var1.addTimeBasedLayer(EnvironmentAttributes.SKY_LIGHT_FACTOR, (var1x, var2x) -> this.getSkyFlashTime() > 0 ? 1.0F : var1x);
      return var1;
   }

   private void handler$bfj000$sodium$captureSeed(
      ClientPacketListener var1,
      ClientLevelData var2,
      ResourceKey var3,
      Holder var4,
      int var5,
      int var6,
      LevelExtractor var7,
      boolean var8,
      long var9,
      int var11,
      CallbackInfo var12
   ) {
      this.biomeZoomSeed = var9;
   }

   public Set<BlockEntity> getGloballyRenderedBlockEntities() {
      return this.globallyRenderedBlockEntities;
   }

   public int getServerSimulationDistance() {
      return this.serverSimulationDistance;
   }

   private void removeBlockBreakingProgress() {
      long var1 = this.getGameTime();
      if (var1 % 20L == 0L) {
         ObjectIterator var3 = this.destroyingBlocks.values().iterator();

         while (var3.hasNext()) {
            BlockDestructionProgress var4 = (BlockDestructionProgress)var3.next();
            long var5 = var4.getUpdatedRenderTick();
            if (var1 - var5 > 400L) {
               var3.remove();
               this.removeProgress(var4);
            }
         }
      }
   }

   private void handler$bfl000$sodium$trackChunkUnload(LevelChunk var1, CallbackInfo var2) {
      ChunkPos var3 = var1.getPos();
      this.chunkTracker.onChunkStatusRemoved(var3.x(), var3.z(), 3);
   }

   public void setServerSimulationDistance(int var1) {
      this.serverSimulationDistance = var1;
   }

   public void setSectionDirtyWithNeighbors(int var1, int var2, int var3) {
      this.levelExtractor.setSectionDirtyWithNeighbors(var1, var2, var3);
   }

   public void disconnect(Component var1) {
      new b(false);
      Yr var3 = new Yr();
      var3.R();
      this.connection.getConnection().disconnect(var1);
      this.minecraft.getPlayerSocialManager().getPresenceHandler().tryUpdatePresence();
   }

   public Holder<Biome> getUncachedNoiseBiome(int var1, int var2, int var3) {
      return this.registryAccess().lookupOrThrow(Registries.BIOME).getOrThrow(Biomes.PLAINS);
   }

   public void addParticle(ParticleOptions var1, boolean var2, boolean var3, double var4, double var6, double var8, double var10, double var12, double var14) {
      this.doAddParticle(var1, var1.getType().getOverrideLimiter() || var2, var3, var4, var6, var8, var10, var12, var14);
   }

   public void addParticle(ParticleOptions var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this.doAddParticle(var1, var1.getType().getOverrideLimiter(), false, var2, var4, var6, var8, var10, var12);
   }

   public void playLocalSound(double var1, double var3, double var5, SoundEvent var7, SoundSource var8, float var9, float var10, boolean var11) {
      this.playSound(var1, var3, var5, var7, var8, var9, var10, var11, this.random.nextLong());
   }

   public void playLocalSound(Entity var1, SoundEvent var2, SoundSource var3, float var4, float var5) {
      this.minecraft.getSoundManager().play(new EntityBoundSoundInstance(var2, var3, var4, var5, var1, this.random.nextLong()));
   }

   public EnvironmentAttributeSystem environmentAttributes() {
      return this.environmentAttributes;
   }

   public void animateTick(int var1, int var2, int var3) {
      byte var4 = 32;
      RandomSource var5 = RandomSource.createThreadLocalInstance();
      Block var6 = this.getMarkerParticleTarget();
      MutableBlockPos var7 = new MutableBlockPos();

      for (int var8 = 0; var8 < 667; var8++) {
         this.doAnimateTick(var1, var2, var3, 16, var5, var6, var7);
         this.doAnimateTick(var1, var2, var3, 32, var5, var6, var7);
      }
   }

   public RespawnData getRespawnData() {
      return this.levelData.getRespawnData();
   }

   public WorldBorder getWorldBorder() {
      return this.worldBorder;
   }

   public Scoreboard getScoreboard() {
      return this.connection.scoreboard();
   }

   public ClientChunkCache getChunkSource() {
      return this.chunkSource;
   }

   public int getEntityCount() {
      return this.entityStorage.count();
   }

   public void tickEntities() {
      this.handler$zij000$fabric_lifecycle_events_v1$startLevelTick/* $VF was: handler$zij000$fabric-lifecycle-events-v1$startLevelTick */(null);
      this.tickingEntities.forEach(var1 -> {
         if (!var1.isRemoved() && !var1.isPassenger() && !this.tickRateManager.isEntityFrozen(var1)) {
            this.guardEntityTick(this::tickNonPassenger, var1);
         }
      });
   }

   public void addBreakingBlockEffect(BlockPos var1, Direction var2) {
      BlockState var3 = this.getBlockState(var1);
      if (var3.getRenderShape() != RenderShape.INVISIBLE && var3.shouldSpawnTerrainParticles()) {
         int var4 = var1.getX();
         int var5 = var1.getY();
         int var6 = var1.getZ();
         float var7 = 0.1F;
         AABB var8 = var3.getShape(this, var1).bounds();
         double var9 = var4 + this.random.nextDouble() * (var8.maxX - var8.minX - 0.2F) + 0.1F + var8.minX;
         double var11 = var5 + this.random.nextDouble() * (var8.maxY - var8.minY - 0.2F) + 0.1F + var8.minY;
         double var13 = var6 + this.random.nextDouble() * (var8.maxZ - var8.minZ - 0.2F) + 0.1F + var8.minZ;
         if (var2 == Direction.DOWN) {
            var11 = var5 + var8.minY - 0.1F;
         }

         if (var2 == Direction.UP) {
            var11 = var5 + var8.maxY + 0.1F;
         }

         if (var2 == Direction.NORTH) {
            var13 = var6 + var8.minZ - 0.1F;
         }

         if (var2 == Direction.SOUTH) {
            var13 = var6 + var8.maxZ + 0.1F;
         }

         if (var2 == Direction.WEST) {
            var9 = var4 + var8.minX - 0.1F;
         }

         if (var2 == Direction.EAST) {
            var9 = var4 + var8.maxX + 0.1F;
         }

         this.minecraft.particleEngine.add(new TerrainParticle(this, var9, var11, var13, 0.0, 0.0, 0.0, var3, var1).setPower(0.2F).scale(0.6F));
      }
   }

   private void spawnFluidParticle(double var1, double var3, double var5, double var7, double var9, ParticleOptions var11) {
      this.addParticle(var11, Mth.lerp(this.random.nextDouble(), var1, var3), var9, Mth.lerp(this.random.nextDouble(), var5, var7), 0.0, 0.0, 0.0);
   }

   private void trySpawnDripParticles(BlockPos var1, BlockState var2, ParticleOptions var3, boolean var4) {
      if (var2.getFluidState().isEmpty()) {
         VoxelShape var5 = var2.getCollisionShape(this, var1);
         double var6 = var5.max(Axis.Y);
         if (var6 < 1.0) {
            if (var4) {
               this.spawnFluidParticle(var1.getX(), var1.getX() + 1, var1.getZ(), var1.getZ() + 1, var1.getY() + 1 - 0.05, var3);
            }
         } else if (!var2.is(BlockTags.IMPERMEABLE)) {
            double var8 = var5.min(Axis.Y);
            if (var8 > 0.0) {
               this.spawnParticle(var1, var3, var5, var1.getY() + var8 - 0.05);
            } else {
               BlockPos var10 = var1.below();
               BlockState var11 = this.getBlockState(var10);
               VoxelShape var12 = var11.getCollisionShape(this, var10);
               double var13 = var12.max(Axis.Y);
               if (var13 < 1.0 && var11.getFluidState().isEmpty()) {
                  this.spawnParticle(var1, var3, var5, var1.getY() - 0.05);
               }
            }
         }
      }
   }

   private void spawnParticle(BlockPos var1, ParticleOptions var2, VoxelShape var3, double var4) {
      this.spawnFluidParticle(
         var1.getX() + var3.min(Axis.X), var1.getX() + var3.max(Axis.X), var1.getZ() + var3.min(Axis.Z), var1.getZ() + var3.max(Axis.Z), var4, var2
      );
   }

   public int getSeaLevel() {
      return this.seaLevel;
   }

   public void playSeededSound(
      Entity var1, double var2, double var4, double var6, Holder<SoundEvent> var8, SoundSource var9, float var10, float var11, long var12
   ) {
      if (var1 == this.minecraft.player) {
         this.playSound(var2, var4, var6, (SoundEvent)var8.value(), var9, var10, var11, false, var12);
      }
   }

   public void playSeededSound(Entity var1, Entity var2, Holder<SoundEvent> var3, SoundSource var4, float var5, float var6, long var7) {
      if (var1 == this.minecraft.player) {
         this.minecraft.getSoundManager().play(new EntityBoundSoundInstance((SoundEvent)var3.value(), var4, var5, var6, var2, var7));
      }
   }

   public void playPlayerSound(SoundEvent var1, SoundSource var2, float var3, float var4) {
      if (this.minecraft.player != null) {
         this.minecraft.getSoundManager().play(new EntityBoundSoundInstance(var1, var2, var3, var4, this.minecraft.player, this.random.nextLong()));
      }
   }

   public void addDestroyBlockEffect(BlockPos var1, BlockState var2) {
      if (!var2.isAir() && var2.shouldSpawnTerrainParticles()) {
         VoxelShape var3 = var2.getShape(this, var1);
         double var4 = 0.25;
         var3.forAllBoxes(
            (var3x, var5, var7, var9, var11, var13) -> {
               double var15 = Math.min(1.0, var9 - var3x);
               double var17 = Math.min(1.0, var11 - var5);
               double var19 = Math.min(1.0, var13 - var7);
               int var21 = Math.max(2, Mth.ceil(var15 / 0.25));
               int var22 = Math.max(2, Mth.ceil(var17 / 0.25));
               int var23 = Math.max(2, Mth.ceil(var19 / 0.25));

               for (int var24 = 0; var24 < var21; var24++) {
                  for (int var25 = 0; var25 < var22; var25++) {
                     for (int var26 = 0; var26 < var23; var26++) {
                        double var27 = (var24 + 0.5) / var21;
                        double var29 = (var25 + 0.5) / var22;
                        double var31 = (var26 + 0.5) / var23;
                        double var33 = var27 * var15 + var3x;
                        double var35 = var29 * var17 + var5;
                        double var37 = var31 * var19 + var7;
                        this.minecraft
                           .particleEngine
                           .add(
                              new TerrainParticle(
                                 this, var1.getX() + var33, var1.getY() + var35, var1.getZ() + var37, var27 - 0.5, var29 - 0.5, var31 - 0.5, var2, var1
                              )
                           );
                     }
                  }
               }
            }
         );
      }
   }

   public void setBlocksDirty(BlockPos var1, BlockState var2, BlockState var3) {
      this.levelExtractor.setBlockDirty(var1, var2, var3);
   }

   public void sendBlockUpdated(BlockPos var1, BlockState var2, BlockState var3, int var4) {
      this.levelExtractor.blockChanged(var1, var4);
   }

   public ClientLevelData getLevelData() {
      return this.clientLevelData;
   }

   public boolean shouldTickDeath(Entity var1) {
      return var1.chunkPosition().getChessboardDistance(this.minecraft.player.chunkPosition()) <= this.serverSimulationDistance;
   }

   public List<EnderDragonPart> dragonParts() {
      return this.dragonParts;
   }

   public void setRespawnData(RespawnData var1) {
      this.levelData.setSpawn(this.getWorldBorderAdjustedRespawnData(var1));
   }

   public void onBlockEntityAdded(BlockEntity var1) {
      BlockEntityRenderer var2 = this.minecraft.getBlockEntityRenderDispatcher().getRenderer(var1);
      if (var2 != null && var2.shouldRenderOffScreen()) {
         this.globallyRenderedBlockEntities.add(var1);
      }
   }

   public void addAlwaysVisibleParticle(ParticleOptions var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this.doAddParticle(var1, false, true, var2, var4, var6, var8, var10, var12);
   }

   public void addAlwaysVisibleParticle(ParticleOptions var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13) {
      this.doAddParticle(var1, var1.getType().getOverrideLimiter() || var2, true, var3, var5, var7, var9, var11, var13);
   }

   public TickRateManager tickRateManager() {
      return this.tickRateManager;
   }

   public String gatherChunkSourceStats() {
      return "Chunks[C] W: " + this.chunkSource.gatherStats() + " E: " + this.entityStorage.gatherStats();
   }

   public List<Entity> getPushableEntities(Entity var1, AABB var2) {
      LocalPlayer var3 = this.minecraft.player;
      return var3 != null && var3 != var1 && var3.getBoundingBox().intersects(var2) && EntitySelector.pushableBy(var1).test(var3) ? List.of(var3) : List.of();
   }

   public void destroyBlockProgress(int var1, BlockPos var2, int var3) {
      if (var3 >= 0 && var3 < 10) {
         BlockDestructionProgress var5 = (BlockDestructionProgress)this.destroyingBlocks.get(var1);
         if (var5 != null) {
            this.removeProgress(var5);
         }

         if (var5 == null || var5.getPos().getX() != var2.getX() || var5.getPos().getY() != var2.getY() || var5.getPos().getZ() != var2.getZ()) {
            var5 = new BlockDestructionProgress(var1, var2);
            this.destroyingBlocks.put(var1, var5);
         }

         var5.setProgress(var3);
         var5.updateTick(this.getGameTime());
         ((SortedSet)this.destructionProgress.computeIfAbsent(var5.getPos().asLong(), var0 -> Sets.newTreeSet())).add(var5);
      } else {
         BlockDestructionProgress var4 = (BlockDestructionProgress)this.destroyingBlocks.remove(var1);
         if (var4 != null) {
            this.removeProgress(var4);
         }
      }
   }

   public void setSkyFlashTime(int var1) {
      this.skyFlashTime = var1;
   }

   public CrashReportCategory fillReportDetails(CrashReport var1) {
      CrashReportCategory var2 = super.fillReportDetails(var1);
      var2.setDetail("Server brand", () -> this.minecraft.player.connection.serverBrand());
      var2.setDetail(
         "Server type", () -> this.minecraft.getSingleplayerServer() == null ? "Non-integrated multiplayer server" : "Integrated singleplayer server"
      );
      var2.setDetail("Tracked entity count", () -> String.valueOf(this.getEntityCount()));
      var2.setDetail("Client weather", () -> String.format(Locale.ROOT, "Raining: %b, thundering: %b", this.isRaining(), this.isThundering()));
      return var2;
   }

   public void createFireworks(double var1, double var3, double var5, double var7, double var9, double var11, List<FireworkExplosion> var13) {
      if (var13.isEmpty()) {
         for (int var14 = 0; var14 < this.random.nextInt(3) + 2; var14++) {
            this.addParticle(ParticleTypes.POOF, var1, var3, var5, this.random.nextGaussian() * 0.05, 0.005, this.random.nextGaussian() * 0.05);
         }
      } else {
         this.minecraft.particleEngine.add(new Starter(this, var1, var3, var5, var7, var9, var11, this.minecraft.particleEngine, var13));
      }
   }

   public void globalLevelEvent(int var1, BlockPos var2, int var3) {
      this.levelEventHandler.globalLevelEvent(var1, var2, var3);
   }

   public Precipitation getPrecipitationAt(BlockPos var1) {
      if (!this.chunkSource.hasChunk(SectionPos.blockToSectionCoord(var1.getX()), SectionPos.blockToSectionCoord(var1.getZ()))) {
         return Precipitation.NONE;
      }

      Biome var2 = (Biome)this.getBiome(var1).value();
      return var2.getPrecipitationAt(var1, this.getSeaLevel());
   }

   public int getClientLeafTintColor(BlockPos var1) {
      BlockState var2 = this.getBlockState(var1);
      BlockTintSource var3 = Minecraft.getInstance().getBlockColors().getTintSource(var2, 0);
      return var3 != null ? var3.colorInWorld(var2, this, var1) : -1;
   }

   public PotionBrewing potionBrewing() {
      return this.connection.potionBrewing();
   }

   public ClientClockManager clockManager() {
      return this.connection.clockManager();
   }

   public void sendPacketToServer(Packet<?> var1) {
      this.connection.send(var1);
   }

   public RecipeAccess recipeAccess() {
      return this.connection.recipes();
   }

   public MapItemSavedData getMapData(MapId var1) {
      return this.mapData.get(var1);
   }

   public FuelValues fuelValues() {
      return this.connection.fuelValues();
   }

   public boolean hasChunk(int var1, int var2) {
      return true;
   }

   public void tickNonPassenger(Entity var1) {
      var1.setOldPosAndRot();
      var1.tickCount++;
      Profiler.get().push(var1.typeHolder()::getRegisteredName);
      var1.tick();
      Profiler.get().pop();

      for (Entity var3 : var1.getPassengers()) {
         this.tickPassenger(var1, var3);
      }
   }

   private void tickPassenger(Entity var1, Entity var2) {
      if (var2.isRemoved() || var2.getVehicle() != var1) {
         var2.stopRiding();
      } else if (var2 instanceof Player || this.tickingEntities.contains(var2)) {
         var2.setOldPosAndRot();
         var2.tickCount++;
         var2.rideTick();

         for (Entity var4 : var2.getPassengers()) {
            this.tickPassenger(var2, var4);
         }
      }
   }

   private void playSound(double var1, double var3, double var5, SoundEvent var7, SoundSource var8, float var9, float var10, boolean var11, long var12) {
      double var14 = this.minecraft.gameRenderer.mainCamera().position().distanceToSqr(var1, var3, var5);
      SimpleSoundInstance var16 = new SimpleSoundInstance(var7, var8, var9, var10, RandomSource.create(var12), var1, var3, var5);
      if (var11 && var14 > 100.0) {
         double var17 = Math.sqrt(var14) / 40.0;
         this.minecraft.getSoundManager().playDelayed(var16, (int)(var17 * 20.0));
      } else {
         this.minecraft.getSoundManager().play(var16);
      }
   }

   public boolean setBlock(BlockPos var1, BlockState var2, int var3, int var4) {
      if (this.blockStatePredictionHandler.isPredicting()) {
         BlockState var5 = this.getBlockState(var1);
         boolean var6 = super.setBlock(var1, var2, var3, var4);
         if (var6) {
            this.blockStatePredictionHandler.retainKnownServerState(var1, var5, this.minecraft.player);
         }

         return var6;
      } else {
         return super.setBlock(var1, var2, var3, var4);
      }
   }

   public void levelEvent(Entity var1, int var2, BlockPos var3, int var4) {
      try {
         this.levelEventHandler.levelEvent(var2, var3, var4);
      } catch (Throwable var8) {
         CrashReport var6 = CrashReport.forThrowable(var8, "Playing level event");
         CrashReportCategory var7 = var6.addCategory("Level event being played");
         var7.setDetail("Block coordinates", CrashReportCategory.formatLocation(this, var3));
         var7.setDetail("Event source", var1);
         var7.setDetail("Event type", var2);
         var7.setDetail("Event data", var4);
         throw new ReportedException(var6);
      }
   }

   public void gameEvent(Holder<GameEvent> var1, Vec3 var2, Context var3) {
   }

   private void tickTime() {
      long var1 = this.clientLevelData.getGameTime() + 1L;
      this.clientLevelData.setGameTime(var1);
      this.clockManager().tick(var1);
   }

   public void addEntity(Entity var1) {
      new b(false);
      var1 = var1;
      JC var3 = new JC(su.f(var1));
      var3.R();
      this.removeEntity(var1.getId(), RemovalReason.DISCARDED);
      this.entityStorage.addEntity(var1);
   }

   protected void addMapData(Map<MapId, MapItemSavedData> var1) {
      this.mapData.putAll(var1);
   }

   public void handleBlockChangedAck(int var1) {
      if (SharedConstants.DEBUG_BLOCK_BREAK) {
         LOGGER.debug("ACK {}", var1);
      }

      this.blockStatePredictionHandler.endPredictionsUpTo(var1, this);
   }

   public void syncBlockState(BlockPos var1, BlockState var2, Vec3 var3) {
      BlockState var4 = this.getBlockState(var1);
      if (var4 != var2) {
         this.setBlock(var1, var2, 19);
         LocalPlayer var5 = this.minecraft.player;
         if (var3 != null && this == var5.level() && var5.isColliding(var1, var2)) {
            var5.absSnapTo(var3.x, var3.y, var3.z);
         }
      }
   }

   public EndFlashState endFlashState() {
      return this.endFlashState;
   }

   public Long2ObjectMap<SortedSet<BlockDestructionProgress>> destructionProgress() {
      return this.destructionProgress;
   }

   private void removeProgress(BlockDestructionProgress var1) {
      long var2 = var1.getPos().asLong();
      Set var4 = (Set)this.destructionProgress.get(var2);
      var4.remove(var1);
      if (var4.isEmpty()) {
         this.destructionProgress.remove(var2);
      }
   }

   private void doAddParticle(ParticleOptions var1, boolean var2, boolean var3, double var4, double var6, double var8, double var10, double var12, double var14) {
      try {
         Camera var16 = this.minecraft.gameRenderer.mainCamera();
         ParticleStatus var20 = this.calculateParticleLevel(var3);
         if (var2) {
            this.minecraft.particleEngine.createParticle(var1, var4, var6, var8, var10, var12, var14);
         } else if (!(var16.position().distanceToSqr(var4, var6, var8) > 1024.0)) {
            if (var20 != ParticleStatus.MINIMAL) {
               this.minecraft.particleEngine.createParticle(var1, var4, var6, var8, var10, var12, var14);
            }
         }
      } catch (Throwable var19) {
         CrashReport var17 = CrashReport.forThrowable(var19, "Exception while adding particle");
         CrashReportCategory var18 = var17.addCategory("Particle being added");
         var18.setDetail("ID", BuiltInRegistries.PARTICLE_TYPE.getKey(var1.getType()));
         var18.setDetail(
            "Parameters", () -> ParticleTypes.CODEC.encodeStart(this.registryAccess().createSerializationContext(NbtOps.INSTANCE), var1).toString()
         );
         var18.setDetail("Position", () -> CrashReportCategory.formatLocation(this, var4, var6, var8));
         throw new ReportedException(var17);
      }
   }

   public void overrideMapData(MapId var1, MapItemSavedData var2) {
      this.mapData.put(var1, var2);
   }

   public void onChunkLoaded(ChunkPos var1) {
      new b(false);
      var1 = var1;
      Yv var3 = new Yv(pi.l(var1));
      var3.R();
      this.tintCaches.forEach((var1x, var2) -> var2.invalidateForChunk(var1.x(), var1.z()));
      this.entityStorage.startTicking(var1);
      this.handler$zpa000$fabric_rendering_v1$onResetChunkColor/* $VF was: handler$zpa000$fabric-rendering-v1$onResetChunkColor */(var1, null);
   }

   public void clearTintCaches() {
      this.tintCaches.forEach((var0, var1) -> var1.invalidateAll());
      this.handler$zpa000$fabric_rendering_v1$onReloadColor/* $VF was: handler$zpa000$fabric-rendering-v1$onReloadColor */(null);
   }

   public boolean isTickingEntity(Entity var1) {
      return this.tickingEntities.contains(var1);
   }

   public void doAnimateTick(int var1, int var2, int var3, int var4, RandomSource var5, Block var6, MutableBlockPos var7) {
      int var8 = var1 + this.random.nextInt(var4) - this.random.nextInt(var4);
      int var9 = var2 + this.random.nextInt(var4) - this.random.nextInt(var4);
      int var10 = var3 + this.random.nextInt(var4) - this.random.nextInt(var4);
      var7.set(var8, var9, var10);
      BlockState var11 = this.getBlockState(var7);
      var11.getBlock().animateTick(var11, this, var7, var5);
      FluidState var12 = this.getFluidState(var7);
      if (!var12.isEmpty()) {
         var12.animateTick(this, var7, var5);
         ParticleOptions var13 = var12.getDripParticle();
         if (var13 != null && this.random.nextInt(10) == 0) {
            boolean var14 = var11.isFaceSturdy(this, var7, Direction.DOWN);
            BlockPos var15 = var7.below();
            this.trySpawnDripParticles(var15, this.getBlockState(var15), var13, var14);
         }
      }

      if (var6 == var11.getBlock()) {
         this.addParticle(new BlockParticleOption(ParticleTypes.BLOCK_MARKER, var11), var8 + 0.5, var9 + 0.5, var10 + 0.5, 0.0, 0.0, 0.0);
      }

      if (!var11.isCollisionShapeFullBlock(this, var7)) {
         for (AmbientParticle var17 : (List)this.environmentAttributes().getValue(EnvironmentAttributes.AMBIENT_PARTICLES, var7)) {
            if (var17.canSpawn(this.random)) {
               this.addParticle(
                  var17.particle(),
                  var7.getX() + this.random.nextDouble(),
                  var7.getY() + this.random.nextDouble(),
                  var7.getZ() + this.random.nextDouble(),
                  0.0,
                  0.0,
                  0.0
               );
            }
         }
      }
   }

   public void setTimeFromServer(long var1) {
      this.clientLevelData.setGameTime(var1);
   }

   public void pollLightUpdates() {
      int var1 = this.lightUpdateQueue.size();
      int var2 = var1 < 1000 ? Math.max(10, var1 / 10) : var1;

      for (int var3 = 0; var3 < var2; var3++) {
         Runnable var4 = this.lightUpdateQueue.poll();
         if (var4 == null) {
            break;
         }

         var4.run();
      }
   }

   private Block getMarkerParticleTarget() {
      if (this.minecraft.gameMode.getPlayerMode() == GameType.CREATIVE) {
         ItemStack var1 = this.minecraft.player.getMainHandItem();
         Item var2 = var1.getItem();
         if (MARKER_PARTICLE_ITEMS.contains(var2) && var2 instanceof BlockItem var3) {
            return var3.getBlock();
         }
      }

      return null;
   }

   public Iterable<Entity> entitiesForRendering() {
      return this.getEntities().getAll();
   }

   public void setSectionRangeDirty(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.levelExtractor.setSectionRangeDirty(var1, var2, var3, var4, var5, var6);
   }

   public void tickWeatherEffects() {
      ParticleStatus var1 = (ParticleStatus)this.minecraft.options.particles().get();
      int var2 = (Integer)this.minecraft.options.weatherRadius().get();
      float var3 = this.getRainLevel(1.0F);
      if (!(var3 <= 0.0F)) {
         RandomSource var4 = RandomSource.createThreadLocalInstance(this.getGameTime() * 312987231L);
         BlockPos var5 = BlockPos.containing(this.minecraft.gameRenderer.mainCamera().position());
         BlockPos var6 = null;
         int var7 = 2 * var2 + 1;
         int var8 = var7 * var7;
         int var9 = (int)(0.225F * var8 * var3 * var3) / (var1 == ParticleStatus.DECREASED ? 2 : 1);

         for (int var10 = 0; var10 < var9; var10++) {
            int var11 = var4.nextInt(var7) - var2;
            int var12 = var4.nextInt(var7) - var2;
            BlockPos var13 = this.getHeightmapPos(Types.MOTION_BLOCKING, var5.offset(var11, 0, var12));
            if (var13.getY() > this.getMinY()
               && var13.getY() <= var5.getY() + 10
               && var13.getY() >= var5.getY() - 10
               && this.getPrecipitationAt(var13) == Precipitation.RAIN) {
               var6 = var13.below();
               if (var1 == ParticleStatus.MINIMAL) {
                  break;
               }

               double var14 = var4.nextDouble();
               double var16 = var4.nextDouble();
               BlockState var18 = this.getBlockState(var6);
               FluidState var19 = this.getFluidState(var6);
               VoxelShape var20 = var18.getCollisionShape(this, var6);
               double var21 = var20.max(Axis.Y, var14, var16);
               double var23 = var19.getHeight(this, var6);
               double var25 = Math.max(var21, var23);
               SimpleParticleType var27 = !var19.is(FluidTags.LAVA) && !var18.is(Blocks.MAGMA_BLOCK) && !CampfireBlock.isLitCampfire(var18)
                  ? ParticleTypes.RAIN
                  : ParticleTypes.SMOKE;
               this.addParticle(var27, var6.getX() + var14, var6.getY() + var25, var6.getZ() + var16, 0.0, 0.0, 0.0);
            }
         }

         if (var6 != null && var4.nextInt(3) < this.rainSoundTime++) {
            this.rainSoundTime = 0;
            if (var6.getY() > var5.getY() + 1 && this.getHeightmapPos(Types.MOTION_BLOCKING, var5).getY() > Mth.floor(var5.getY())) {
               this.playLocalSound(var6, SoundEvents.WEATHER_RAIN_ABOVE, SoundSource.WEATHER, 0.1F, 0.5F, false);
            } else {
               this.playLocalSound(var6, SoundEvents.WEATHER_RAIN, SoundSource.WEATHER, 0.2F, 1.0F, false);
            }
         }
      }
   }

   private ParticleStatus calculateParticleLevel(boolean var1) {
      ParticleStatus var2 = (ParticleStatus)this.minecraft.options.particles().get();
      if (var1 && var2 == ParticleStatus.MINIMAL && this.random.nextInt(10) == 0) {
         var2 = ParticleStatus.DECREASED;
      }

      if (var2 == ParticleStatus.DECREASED && this.random.nextInt(3) == 0) {
         var2 = ParticleStatus.MINIMAL;
      }

      return var2;
   }

   public void queueLightUpdate(Runnable var1) {
      this.lightUpdateQueue.add(var1);
   }

   public void removeEntity(int var1, RemovalReason var2) {
      new b(false);
      var2 = var2;
      Entity var5 = this.getEntity(var1);
      Jm var6 = new Jm(su.f(var5), tf.n(var2));
      var6.R();
      Entity var3 = (Entity)this.getEntities().get(var1);
      if (var3 != null) {
         var3.setRemoved(var2);
         var3.onClientRemoval();
      }
   }

   public int calculateBlockTint(BlockPos var1, ColorResolver var2) {
      int var3 = (Integer)Minecraft.getInstance().options.biomeBlendRadius().get();
      if (var3 == 0) {
         return var2.getColor((Biome)this.getBiome(var1).value(), var1.getX(), var1.getZ());
      }

      int var4 = (var3 * 2 + 1) * (var3 * 2 + 1);
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;
      Cursor3D var8 = new Cursor3D(var1.getX() - var3, var1.getY(), var1.getZ() - var3, var1.getX() + var3, var1.getY(), var1.getZ() + var3);
      MutableBlockPos var9 = new MutableBlockPos();

      while (var8.advance()) {
         var9.set(var8.nextX(), var8.nextY(), var8.nextZ());
         int var10 = var2.getColor((Biome)this.getBiome(var9).value(), var9.getX(), var9.getZ());
         var5 += ARGB.red(var10);
         var6 += ARGB.green(var10);
         var7 += ARGB.blue(var10);
      }

      return ARGB.color(var5 / var4, var6 / var4, var7 / var4);
   }

   public void trackExplosionEffects(Vec3 var1, float var2, int var3, WeightedList<ExplosionParticleInfo> var4) {
      this.explosionTracker.track(var1, var2, var3, var4);
   }

   protected Map<MapId, MapItemSavedData> getAllMapData() {
      return ImmutableMap.copyOf(this.mapData);
   }

   public void registerForCleaning(CacheSlot<ClientLevel, ?> var1) {
      this.connection.registerForCleaning(var1);
   }

   public ChunkTracker sodium$getTracker() {
      return Objects.requireNonNull(this.chunkTracker);
   }

   public int getBlockTint(BlockPos var1, ColorResolver var2) {
      BlockTintCache var3 = (BlockTintCache)this.modifyExpressionValue$zpa000$fabric_rendering_v1$modifyNullCache/* $VF was: modifyExpressionValue$zpa000$fabric-rendering-v1$modifyNullCache */(
         this.tintCaches.get(var2), var1, var2
      );
      return var3.getColor(var1);
   }

   public CardinalLighting cardinalLighting() {
      return this.dimensionType().cardinalLightType().get();
   }

   private int getSkyFlashTime() {
      return this.minecraft.options.hideLightningFlash().get() ? 0 : this.skyFlashTime;
   }

   public long sodium$getBiomeZoomSeed() {
      return this.biomeZoomSeed;
   }
}
