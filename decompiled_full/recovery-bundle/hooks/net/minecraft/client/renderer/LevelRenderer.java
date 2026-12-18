package net.minecraft.client.renderer;

import a.C02;
import a.GE;
import a.Li;
import a.NW;
import b.b;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.llamalad7.mixinextras.sugar.impl.ref.generated.LocalRefImpl;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import com.mojang.blaze3d.framegraph.FramePass;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.resource.RenderTargetDescriptor;
import com.mojang.blaze3d.resource.ResourceHandle;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import it.unimi.dsi.fastutil.longs.LongCollection;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.OptionalDouble;
import net.caffeinemc.mods.sodium.client.SodiumClientMod;
import net.caffeinemc.mods.sodium.client.render.SodiumWorldRenderer;
import net.caffeinemc.mods.sodium.client.render.chunk.ChunkRenderMatrices;
import net.caffeinemc.mods.sodium.client.util.IgnoringSectionRenderDispatcher;
import net.caffeinemc.mods.sodium.client.util.IgnoringViewArea;
import net.caffeinemc.mods.sodium.client.util.SodiumChunkSection;
import net.caffeinemc.mods.sodium.client.world.LevelRendererExtension;
import net.fabricmc.fabric.api.client.renderer.v1.Renderer;
import net.fabricmc.fabric.api.client.renderer.v1.mesh.MutableMesh;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.AfterOpaqueTerrain;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.AfterSolidFeatures;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.AfterTranslucentFeatures;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.AfterTranslucentTerrain;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeBlockOutline;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeGizmos;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.BeforeTranslucentTerrain;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.CollectSubmits;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.EndMain;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents.StartMain;
import net.fabricmc.fabric.api.resource.v1.reloader.ResourceReloaderKeys.Client;
import net.fabricmc.fabric.impl.client.rendering.level.LevelRenderContextImpl;
import net.fabricmc.fabric.impl.resource.FabricResourceReloader;
import net.minecraft.SharedConstants;
import net.minecraft.client.Camera;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.PrioritizeChunkUpdates;
import net.minecraft.client.TextureFilteringMethod;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.gui.font.FontManager;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.renderer.LevelRenderer.1;
import net.minecraft.client.renderer.LevelRenderer.FinalizedGizmos;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.client.renderer.chunk.ChunkSectionLayerGroup;
import net.minecraft.client.renderer.chunk.ChunkSectionsToRender;
import net.minecraft.client.renderer.chunk.SectionCompiler;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher;
import net.minecraft.client.renderer.chunk.TranslucencyPointOfView;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.gizmos.DrawableGizmoPrimitives;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.OptionsRenderState;
import net.minecraft.client.renderer.state.level.BlockBreakingRenderState;
import net.minecraft.client.renderer.state.level.BlockOutlineRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.state.level.SectionUpdateRenderState;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.DryFoliageColorReloadListener;
import net.minecraft.client.resources.FoliageColorReloadListener;
import net.minecraft.client.resources.GrassColorReloadListener;
import net.minecraft.client.resources.SplashManager;
import net.minecraft.client.resources.WaypointStyleManager;
import net.minecraft.client.resources.language.LanguageManager;
import net.minecraft.client.resources.model.EquipmentAssetManager;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.sprite.AtlasManager;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.gizmos.SimpleGizmoCollector;
import net.minecraft.gizmos.Gizmos.TemporaryCollection;
import net.minecraft.gizmos.SimpleGizmoCollector.GizmoInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.dimension.DimensionType.Skybox;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class LevelRenderer implements AutoCloseable, FabricResourceReloader, LevelRendererExtension {
   private static final Identifier TRANSPARENCY_POST_CHAIN_ID = Identifier.withDefaultNamespace("transparency");
   private static final Identifier ENTITY_OUTLINE_POST_CHAIN_ID = Identifier.withDefaultNamespace("entity_outline");
   private static final int MINIMUM_TRANSPARENT_SORT_COUNT = 15;
   private static final float CHUNK_VISIBILITY_THRESHOLD = 0.3F;
   private static final Vector4fc SCREEN_SIZE_TARGET_CLEAR_COLOR = new Vector4f(0.0F);
   private static final Vector4fc ENTITY_OUTLINE_CLEAR_COLOR = new Vector4f(0.0F);
   private final GameRenderer gameRenderer;
   private final EntityRenderDispatcher entityRenderDispatcher;
   private final BlockEntityRenderDispatcher blockEntityRenderDispatcher;
   private final RenderBuffers renderBuffers;
   public FeatureRenderDispatcher featureRenderDispatcher;
   public SubmitNodeStorage submitNodeStorage;
   private final ModelManager modelManager;
   private final TextureManager textureManager;
   private final AtlasManager atlasManager;
   private final ShaderManager shaderManager;
   public LevelRenderState levelRenderState;
   private final OptionsRenderState optionsRenderState;
   private SkyRenderer skyRenderer;
   private final CloudRenderer cloudRenderer;
   private final WorldBorderRenderer worldBorderRenderer;
   private final WeatherEffectRenderer weatherEffectRenderer;
   private final SectionOcclusionGraph sectionOcclusionGraph;
   private final ObjectArrayList<RenderSection> visibleSections;
   private final ObjectArrayList<RenderSection> nearbyVisibleSections;
   private ViewArea viewArea;
   private final RenderTarget entityOutlineTarget;
   private final LevelTargetBundle targets;
   private SectionRenderDispatcher sectionRenderDispatcher;
   private BlockPos lastTranslucentSortBlockPos;
   private int translucencyResortIterationIndex;
   private GpuSampler chunkLayerSampler;
   private final SimpleGizmoCollector renderThreadGizmos;
   private FinalizedGizmos finalizedGizmos;
   private final LevelRenderContextImpl renderContext = new LevelRenderContextImpl();
   private Identifier fabric$id;
   private static final EnumMap STATIC_MAP = new EnumMap(ChunkSectionLayer.class);
   private SodiumWorldRenderer renderer;
   private ChunkRenderMatrices matrices;

   public LevelRenderer(
      EntityRenderDispatcher var1,
      BlockEntityRenderDispatcher var2,
      ModelManager var3,
      TextureManager var4,
      AtlasManager var5,
      ShaderManager var6,
      GameRenderer var7,
      int var8,
      int var9
   ) {
      this.submitNodeStorage = new SubmitNodeStorage();
      this.cloudRenderer = new CloudRenderer();
      this.worldBorderRenderer = new WorldBorderRenderer();
      this.weatherEffectRenderer = new WeatherEffectRenderer();
      this.sectionOcclusionGraph = new SectionOcclusionGraph();
      this.visibleSections = new ObjectArrayList(10000);
      this.nearbyVisibleSections = new ObjectArrayList(50);
      this.targets = new LevelTargetBundle();
      this.renderThreadGizmos = new SimpleGizmoCollector();
      this.finalizedGizmos = new FinalizedGizmos(new DrawableGizmoPrimitives(), new DrawableGizmoPrimitives());
      this.gameRenderer = var7;
      this.entityRenderDispatcher = var1;
      this.blockEntityRenderDispatcher = var2;
      this.renderBuffers = var7.renderBuffers();
      this.featureRenderDispatcher = var7.featureRenderDispatcher();
      this.modelManager = var3;
      this.textureManager = var4;
      this.atlasManager = var5;
      this.shaderManager = var6;
      this.levelRenderState = var7.gameRenderState().levelRenderState;
      this.optionsRenderState = var7.gameRenderState().optionsRenderState;
      this.entityOutlineTarget = new TextureTarget("Entity Outline", var8, var9, true, GpuFormat.RGBA8_UNORM);
      this.handler$bff000$sodium$init(var1, var2, var3, var4, var5, var6, var7, var8, var9, null);
   }

   @Override
   public void close() {
      this.resetLevelRenderData();
      this.entityOutlineTarget.destroyBuffers();
      if (this.skyRenderer != null) {
         this.skyRenderer.close();
      }

      if (this.chunkLayerSampler != null) {
         this.chunkLayerSampler.close();
      }

      this.worldBorderRenderer.close();
      this.cloudRenderer.close();
      this.weatherEffectRenderer.close();
   }

   public void resize(int var1, int var2) {
      this.sectionOcclusionGraph.invalidate();
      this.entityOutlineTarget.resize(var1, var2);
   }

   public void render(
      GraphicsResourceAllocator var1, DeltaTracker var2, boolean var3, CameraRenderState var4, Matrix4fc var5, GpuBufferSlice var6, Vector4f var7, boolean var8
   ) {
      new b(false);
      var1 = var1;
      var2 = var2;
      var4 = var4;
      var5 = var5;
      var6 = var6;
      var7 = var7;
      C02.b(new Matrix4f(var5), var4.projectionMatrix, new PoseStack());
      this.handler$zpp000$fabric_rendering_v1$beforeRender/* $VF was: handler$zpp000$fabric-rendering-v1$beforeRender */(
         var1, var2, var3, var4, var5, var6, var7, var8, null
      );
      float var9 = var2.getGameTimeDeltaPartialTick(false);
      ProfilerFiller var10 = Profiler.get();
      var10.push("repositionCamera");
      this.repositionCamera(var4);
      Matrix4fStack var11 = RenderSystem.getModelViewStack();
      var11.pushMatrix();
      var11.mul(var5);
      var10.popPush("submitFeatures");
      this.submitFeatures(this.levelRenderState, this.submitNodeStorage, var3);
      var10.popPush("prepareFeatures");
      FeatureRenderDispatcher.PreparedFrame var12 = this.featureRenderDispatcher.prepareFrame(this.submitNodeStorage);
      var10.popPush("setupFrameGraph");
      FrameGraphBuilder var13 = new FrameGraphBuilder();
      this.targets.main = var13.importExternal("main", this.gameRenderer.mainRenderTarget());
      int var14 = this.gameRenderer.mainRenderTarget().width;
      int var15 = this.gameRenderer.mainRenderTarget().height;
      RenderTargetDescriptor var16 = new RenderTargetDescriptor(var14, var15, true, SCREEN_SIZE_TARGET_CLEAR_COLOR, GpuFormat.RGBA8_UNORM);
      PostChain var17 = this.getTransparencyChain();
      if (var17 != null) {
         this.targets.translucent = var13.createInternal("translucent", var16);
         this.targets.itemEntity = var13.createInternal("item_entity", var16);
         this.targets.particles = var13.createInternal("particles", var16);
         this.targets.weather = var13.createInternal("weather", var16);
         this.targets.clouds = var13.createInternal("clouds", var16);
      }

      this.targets.entityOutline = var13.importExternal("entity_outline", this.entityOutlineTarget);
      FramePass var18 = var13.addPass("clear");
      this.targets.main = var18.readsAndWrites(this.targets.main);
      var18.executes(
         () -> {
            RenderTarget var2x = this.gameRenderer.mainRenderTarget();
            RenderSystem.getDevice()
               .createCommandEncoder()
               .clearColorAndDepthTextures(var2x.getColorTexture(), new Vector4f(var7.x, var7.y, var7.z, 0.0F), var2x.getDepthTexture(), 0.0);
         }
      );
      if (var8) {
         this.addSkyPass(var13, var4, var6);
      }

      Matrix4f var24 = this.levelRenderState.cameraRenderState.viewRotationMatrix;
      LevelRenderer var23 = this;
      Operation var10003 = var0 -> {
         WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.client.renderer.LevelRenderer, org.joml.Matrix4fc]");
         return ((LevelRenderer)var0[0]).prepareChunkRenders((Matrix4fc)var0[1]);
      };
      LocalRefImpl var25 = new LocalRefImpl();
      var25.init(var7);
      ChunkSectionsToRender var10000 = this.wrapOperation$bff000$sodium$getRenderState$mixinextras$bridge$86(var23, var24, var10003, var25);
      var7 = (Vector4f)var25.dispose();
      ChunkSectionsToRender var19 = var10000;
      this.addMainPass(var13, var12, var6, this.levelRenderState, var10, var19);
      PostChain var20 = this.shaderManager.getPostChain(ENTITY_OUTLINE_POST_CHAIN_ID, LevelTargetBundle.OUTLINE_TARGETS);
      if (var12.hasAnyOutline() && var20 != null) {
         var20.addToFrame(var13, var14, var15, this.targets);
      }

      CloudStatus var21 = this.optionsRenderState.cloudStatus;
      if (var21 != CloudStatus.OFF && ARGB.alpha(this.levelRenderState.cloudColor) > 0) {
         this.addCloudsPass(
            var13,
            var21,
            this.levelRenderState.cameraRenderState.pos,
            this.levelRenderState.gameTime,
            var9,
            this.levelRenderState.cloudColor,
            this.levelRenderState.cloudHeight,
            this.optionsRenderState.cloudRange
         );
      }

      this.addWeatherPass(var13, var6);
      if (var17 != null) {
         var17.addToFrame(var13, var14, var15, this.targets);
      }

      this.addAlwaysOnTopPass(var13, var12, var6);
      var10.popPush("executeFrameGraph");
      var13.execute(var1, new 1(this, var10));
      var10.pop();
      this.targets.clear();
      var11.popMatrix();
      var12.close();
      var10.push("compileSections");
      this.compileSections(var4);
      var10.pop();
      if (this.sectionRenderDispatcher != null) {
         this.sectionRenderDispatcher.lock();
         var10.push("uploadTerrainBuffers");

         try {
            this.sectionRenderDispatcher.uploadTerrainBuffersToGpu();
         } finally {
            this.sectionRenderDispatcher.unlock();
         }

         var10.pop();
      }

      var10.push("updateSectionOcclusion");
      this.sectionOcclusionGraph.update(var4, this.optionsRenderState.fov, this.levelRenderState.chunkLoadingRenderState);
      var10.pop();
      Runnable var22 = this.levelRenderState.playerCompiledSectionCallback;
      if (var22 != null && this.isSectionCompiledAndVisible(this.levelRenderState.cameraRenderState.blockPos)) {
         var22.run();
      }

      b var26 = new b(false);
      var1 = var1;
      var2 = var2;
      var4 = var4;
      var5 = var5;
      var6 = var6;
      var7 = var7;
      Li.W(var5, var4, var2);
      if (!var26.a()) {
         ;
      }
   }

   public ViewArea viewArea() {
      return this.viewArea;
   }

   public RenderTarget cloudsTarget() {
      return this.targets.clouds != null ? (RenderTarget)this.targets.clouds.get() : null;
   }

   public void clearVisibleSections() {
      this.visibleSections.clear();
      this.nearbyVisibleSections.clear();
   }

   public EntityRenderDispatcher entityRenderDispatcher() {
      return this.entityRenderDispatcher;
   }

   public CloudRenderer cloudRenderer() {
      return this.cloudRenderer;
   }

   public RenderTarget itemEntityTarget() {
      return this.targets.itemEntity != null ? (RenderTarget)this.targets.itemEntity.get() : null;
   }

   public RenderTarget weatherTarget() {
      return this.targets.weather != null ? (RenderTarget)this.targets.weather.get() : null;
   }

   public RenderTarget entityOutlineTarget() {
      return this.targets.entityOutline != null ? (RenderTarget)this.targets.entityOutline.get() : null;
   }

   public BlockEntityRenderDispatcher blockEntityRenderDispatcher() {
      return this.blockEntityRenderDispatcher;
   }

   public TemporaryCollection collectPerFrameRenderThreadGizmos() {
      return Gizmos.withCollector(this.renderThreadGizmos);
   }

   private void handler$zpp000$fabric_rendering_v1$afterCollectSubmits/* $VF was: handler$zpp000$fabric-rendering-v1$afterCollectSubmits */(CallbackInfo var1) {
      ((CollectSubmits)LevelRenderEvents.COLLECT_SUBMITS.invoker()).collectSubmits(this.renderContext);
   }

   private void handler$zpp000$fabric_rendering_v1$beforeCollectGizmos/* $VF was: handler$zpp000$fabric-rendering-v1$beforeCollectGizmos */(CallbackInfo var1) {
      ((BeforeGizmos)LevelRenderEvents.BEFORE_GIZMOS.invoker()).beforeGizmos(this.renderContext);
   }

   private void handler$zob000$fabric_renderer_api_v1$beforeCreateRandom/* $VF was: handler$zob000$fabric-renderer-api-v1$beforeCreateRandom */(
      CallbackInfo var1, LocalRef var2
   ) {
      var2.set(Renderer.get().mutableMesh());
   }

   private void handler$zpp000$fabric_rendering_v1$endMainRender/* $VF was: handler$zpp000$fabric-rendering-v1$endMainRender */(CallbackInfo var1) {
      ((EndMain)LevelRenderEvents.END_MAIN.invoker()).endMain(this.renderContext);
   }

   private void handler$zpp000$fabric_rendering_v1$beforeRender/* $VF was: handler$zpp000$fabric-rendering-v1$beforeRender */(
      GraphicsResourceAllocator var1,
      DeltaTracker var2,
      boolean var3,
      CameraRenderState var4,
      Matrix4fc var5,
      GpuBufferSlice var6,
      Vector4f var7,
      boolean var8,
      CallbackInfo var9
   ) {
      this.renderContext.prepare(Minecraft.getInstance().gameRenderer, this, this.levelRenderState, this.submitNodeStorage);
   }

   private void handler$bff000$sodium$onTerrainUpdateScheduled(CallbackInfo var1) {
      this.renderer.scheduleTerrainUpdate();
   }

   private void redirect$zob000$fabric_renderer_api_v1$cancelCollectParts/* $VF was: redirect$zob000$fabric-renderer-api-v1$cancelCollectParts */(
      BlockStateModel var1, RandomSource var2, List var3
   ) {
   }

   private int redirect$bff000$sodium$nullifyBuiltChunkStorage(Options var1) {
      return 0;
   }

   private void handler$zpp000$fabric_rendering_v1$prepareChunkRenders/* $VF was: handler$zpp000$fabric-rendering-v1$prepareChunkRenders */(
      CallbackInfoReturnable var1
   ) {
      this.renderContext.setSectionsToRender((ChunkSectionsToRender)var1.getReturnValue());
   }

   public boolean hasRenderedAllSections() {
      return this.renderer.isTerrainRenderComplete();
   }

   public void doEntityOutline() {
      if (this.levelRenderState.shouldShowEntityOutlines) {
         this.entityOutlineTarget
            .blitAndBlendToTexture(this.gameRenderer.mainRenderTarget().getColorTextureView(), this.gameRenderer.mainRenderTarget().getDepthTextureView());
      }
   }

   public void endFrame() {
      this.cloudRenderer.endFrame();
      this.handler$bff000$sodium$endFrame(null);
   }

   private void wrapOperation$zpp000$fabric_rendering_v1$wrapRenderOpaqueTerrain/* $VF was: wrapOperation$zpp000$fabric-rendering-v1$wrapRenderOpaqueTerrain */(
      ChunkSectionsToRender var1, ChunkSectionLayerGroup var2, GpuSampler var3, Operation var4
   ) {
      ((StartMain)LevelRenderEvents.START_MAIN.invoker()).startMain(this.renderContext);
      var4.call(new Object[]{var1, var2, var3});
      ((AfterOpaqueTerrain)LevelRenderEvents.AFTER_OPAQUE_TERRAIN.invoker()).afterOpaqueTerrain(this.renderContext);
   }

   private void handler$zpp000$fabric_rendering_v1$beforeRenderBlockOutline/* $VF was: handler$zpp000$fabric-rendering-v1$beforeRenderBlockOutline */(
      PoseStack var1, SubmitNodeCollector var2, LevelRenderState var3, CallbackInfo var4
   ) {
      if (!((BeforeBlockOutline)LevelRenderEvents.BEFORE_BLOCK_OUTLINE.invoker())
         .beforeBlockOutline(this.renderContext, this.renderContext.levelState().blockOutlineRenderState)) {
         var4.cancel();
      }
   }

   private ChunkSectionsToRender wrapOperation$bff000$sodium$getRenderState$mixinextras$bridge$86(
      LevelRenderer var1, Matrix4fc var2, Operation var3, LocalRef var4
   ) {
      return this.wrapOperation$bff000$sodium$getRenderState(var1, var2, var3, (Vector4f)var4.get());
   }

   private void redirect$zob000$fabric_renderer_api_v1$submitBreakingBlockModelProxy/* $VF was: redirect$zob000$fabric-renderer-api-v1$submitBreakingBlockModelProxy */(
      SubmitNodeCollector var1, PoseStack var2, List var3, int var4, RandomSource var5, BlockBreakingRenderState var6, BlockStateModel var7, LocalRef var8
   ) {
      MutableMesh var9 = (MutableMesh)var8.get();
      var9.clear();
      var7.emitQuads(var9.emitter(), BlockAndTintGetter.EMPTY, var6.blockPos(), var6.blockState(), var5, var0 -> false);
      var1.submitBreakingBlockModel(var2, var3, var9.immutableCopy(), var4);
   }

   private void handler$zpp000$fabric_rendering_v1$afterRenderSolidFeatures/* $VF was: handler$zpp000$fabric-rendering-v1$afterRenderSolidFeatures */(
      CallbackInfo var1
   ) {
      ((AfterSolidFeatures)LevelRenderEvents.AFTER_SOLID_FEATURES.invoker()).afterSolidFeatures(this.renderContext);
   }

   private void wrapOperation$zpp000$fabric_rendering_v1$wrapRenderTranslucentTerrain/* $VF was: wrapOperation$zpp000$fabric-rendering-v1$wrapRenderTranslucentTerrain */(
      ChunkSectionsToRender var1, ChunkSectionLayerGroup var2, GpuSampler var3, Operation var4
   ) {
      ((BeforeTranslucentTerrain)LevelRenderEvents.BEFORE_TRANSLUCENT_TERRAIN.invoker()).beforeTranslucentTerrain(this.renderContext);
      var4.call(new Object[]{var1, var2, var3});
      ((AfterTranslucentTerrain)LevelRenderEvents.AFTER_TRANSLUCENT_TERRAIN.invoker()).afterTranslucentTerrain(this.renderContext);
   }

   private void handler$zpp000$fabric_rendering_v1$afterRenderTranslucentFeatures/* $VF was: handler$zpp000$fabric-rendering-v1$afterRenderTranslucentFeatures */(
      CallbackInfo var1
   ) {
      ((AfterTranslucentFeatures)LevelRenderEvents.AFTER_TRANSLUCENT_FEATURES.invoker()).afterTranslucentFeatures(this.renderContext);
   }

   private PoseStack modifyExpressionValue$zpp000$fabric_rendering_v1$onCreatePoseStack/* $VF was: modifyExpressionValue$zpp000$fabric-rendering-v1$onCreatePoseStack */(
      PoseStack var1
   ) {
      this.renderContext.setPoseStack(var1);
      return var1;
   }

   private void submitBlockDestroyAnimation(PoseStack var1, SubmitNodeCollector var2, LevelRenderState var3) {
      LocalRefImpl var17 = new LocalRefImpl();
      var17.init(null);
      if (!var3.blockBreakingRenderStates.isEmpty()) {
         Vec3 var4 = var3.cameraRenderState.pos;
         double var5 = var4.x();
         double var7 = var4.y();
         double var9 = var4.z();
         ArrayList var11 = new ArrayList();
         this.handler$zob000$fabric_renderer_api_v1$beforeCreateRandom/* $VF was: handler$zob000$fabric-renderer-api-v1$beforeCreateRandom */(null, var17);
         RandomSource var12 = RandomSource.createThreadLocalInstance();

         for (BlockBreakingRenderState var14 : var3.blockBreakingRenderStates) {
            if (var14.blockState().getRenderShape() == RenderShape.MODEL) {
               BlockPos var15 = var14.blockPos();
               var1.pushPose();
               var1.translate(var15.getX() - var5, var15.getY() - var7, var15.getZ() - var9);
               var1.translate(var14.blockState().getOffset(var15));
               BlockStateModel var16 = this.modelManager.getBlockStateModelSet().get(var14.blockState());
               var12.setSeed(var14.blockState().getSeed(var15));
               List var20 = var11;
               RandomSource var19 = var12;
               BlockStateModel var18 = var16;
               this.redirect$zob000$fabric_renderer_api_v1$cancelCollectParts/* $VF was: redirect$zob000$fabric-renderer-api-v1$cancelCollectParts */(
                  var18, var19, var20
               );
               List var10002 = List.copyOf(var11);
               int var21 = var14.progress();
               var20 = var10002;
               PoseStack var28 = var1;
               SubmitNodeCollector var27 = var2;
               LocalRefImpl var22 = new LocalRefImpl();
               LocalRefImpl var23 = new LocalRefImpl();
               LocalRefImpl var24 = new LocalRefImpl();
               var22.init(var12);
               var23.init(var14);
               var24.init(var16);
               this.redirect$zob000$fabric_renderer_api_v1$submitBreakingBlockModelProxy$mixinextras$bridge$85/* $VF was: redirect$zob000$fabric-renderer-api-v1$submitBreakingBlockModelProxy$mixinextras$bridge$85 */(
                  var27, var28, var20, var21, var22, var23, var24, var17
               );
               var16 = (BlockStateModel)var24.dispose();
               var14 = (BlockBreakingRenderState)var23.dispose();
               var12 = (RandomSource)var22.dispose();
               var11.clear();
               var1.popPose();
            }
         }
      }
   }

   public boolean isSectionCompiledAndVisible(BlockPos var1) {
      return this.renderer.isSectionReady(var1.getX() >> 4, var1.getY() >> 4, var1.getZ() >> 4);
   }

   private void scheduleTranslucentSectionResort(Vec3 var1) {
      if (!this.visibleSections.isEmpty()) {
         BlockPos var2 = BlockPos.containing(var1);
         boolean var3 = !var2.equals(this.lastTranslucentSortBlockPos);
         TranslucencyPointOfView var4 = new TranslucencyPointOfView();
         ObjectListIterator var5 = this.nearbyVisibleSections.iterator();

         while (var5.hasNext()) {
            RenderSection var6 = (RenderSection)var5.next();
            this.scheduleResort(var6, var4, var1, var3, true);
         }

         this.translucencyResortIterationIndex = this.translucencyResortIterationIndex % this.visibleSections.size();
         int var7 = Math.max(this.visibleSections.size() / 8, 15);

         while (var7-- > 0) {
            int var8 = this.translucencyResortIterationIndex++ % this.visibleSections.size();
            this.scheduleResort((RenderSection)this.visibleSections.get(var8), var4, var1, var3, false);
         }

         this.lastTranslucentSortBlockPos = var2;
      }
   }

   private void handler$bff000$sodium$replace(ClientLevel var1, Options var2, Camera var3, BlockColors var4, CallbackInfo var5) {
      var5.cancel();
      this.cloudRenderer.markForRebuild();
      LeavesBlock.setCutoutLeaves((Boolean)var2.cutoutLeaves().get());
      this.renderer.reload();
      this.sectionRenderDispatcher = new IgnoringSectionRenderDispatcher(
         Util.backgroundExecutor(), this.renderBuffers, null, this.sectionOcclusionGraph::schedulePropagationFrom
      );
      this.viewArea = new IgnoringViewArea(this.sectionRenderDispatcher);
      this.sectionOcclusionGraph.waitAndReset(this.viewArea);
      this.clearVisibleSections();
   }

   private ChunkSectionsToRender wrapOperation$bff000$sodium$getRenderState(LevelRenderer var1, Matrix4fc var2, Operation var3, Vector4f var4) {
      Matrix4fc var5 = Minecraft.getInstance().gameRenderer.sodium$getProjectionMatrix();
      this.matrices = new ChunkRenderMatrices(var5, var2);
      Vec3 var6 = this.levelRenderState.cameraRenderState.pos;
      ChunkSectionsToRender var7 = (ChunkSectionsToRender)var3.call(new Object[]{var1, var2});
      ((SodiumChunkSection)var7).sodium$setRendering(this.renderer, this.matrices, var6.x, var6.y, var6.z);
      this.renderer.updateFogColor(var4);
      return var7;
   }

   private void handler$bff000$sodium$endFrame(CallbackInfo var1) {
      this.renderer.endFrame();
   }

   private FilterMode redirect$bff000$sodium$setFilterMode() {
      return SodiumClientMod.options().quality.pixelFilteringMode;
   }

   private void redirect$zob000$fabric_renderer_api_v1$submitBreakingBlockModelProxy$mixinextras$bridge$85/* $VF was: redirect$zob000$fabric-renderer-api-v1$submitBreakingBlockModelProxy$mixinextras$bridge$85 */(
      SubmitNodeCollector var1, PoseStack var2, List var3, int var4, LocalRef var5, LocalRef var6, LocalRef var7, LocalRef var8
   ) {
      this.redirect$zob000$fabric_renderer_api_v1$submitBreakingBlockModelProxy/* $VF was: redirect$zob000$fabric-renderer-api-v1$submitBreakingBlockModelProxy */(
         var1, var2, var3, var4, (RandomSource)var5.get(), (BlockBreakingRenderState)var6.get(), (BlockStateModel)var7.get(), var8
      );
   }

   public Identifier fabric$getId() {
      if (this.fabric$id == null) {
         LevelRenderer var1 = this;
         if (var1 instanceof AtlasManager) {
            this.fabric$id = Client.ATLAS;
         } else if (var1 instanceof ModelManager) {
            this.fabric$id = Client.MODELS;
         } else if (var1 instanceof BlockEntityRenderDispatcher) {
            this.fabric$id = Client.BLOCK_ENTITY_RENDER_DISPATCHER;
         } else if (var1 instanceof CloudRenderer) {
            this.fabric$id = Client.CLOUD_RENDERER;
         } else if (var1 instanceof DryFoliageColorReloadListener) {
            this.fabric$id = Client.DRY_FOLIAGE_COLOR;
         } else if (var1 instanceof EquipmentAssetManager) {
            this.fabric$id = Client.EQUIPMENT_ASSETS;
         } else if (var1 instanceof EntityRenderDispatcher) {
            this.fabric$id = Client.ENTITY_RENDER_DISPATCHER;
         } else if (var1 instanceof FontManager) {
            this.fabric$id = Client.FONTS;
         } else if (var1 instanceof FoliageColorReloadListener) {
            this.fabric$id = Client.FOLIAGE_COLOR;
         } else if (var1 instanceof GrassColorReloadListener) {
            this.fabric$id = Client.GRASS_COLOR;
         } else if (var1 instanceof LanguageManager) {
            this.fabric$id = Client.LANGUAGES;
         } else if (var1 instanceof ParticleResources) {
            this.fabric$id = Client.PARTICLES;
         } else if (var1 instanceof ShaderManager) {
            this.fabric$id = Client.SHADERS;
         } else if (var1 instanceof SplashManager) {
            this.fabric$id = Client.SPLASH_TEXTS;
         } else if (var1 instanceof SoundManager) {
            this.fabric$id = Client.SOUNDS;
         } else if (var1 instanceof TextureManager) {
            this.fabric$id = Client.TEXTURES;
         } else if (var1 instanceof WaypointStyleManager) {
            this.fabric$id = Client.WAYPOINT_STYLE;
         } else {
            this.fabric$id = Identifier.withDefaultNamespace("private/" + var1.getClass().getSimpleName().toLowerCase(Locale.ROOT));
         }
      }

      return this.fabric$id;
   }

   public RenderTarget particlesTarget() {
      return this.targets.particles != null ? (RenderTarget)this.targets.particles.get() : null;
   }

   private void addSkyPass(FrameGraphBuilder var1, CameraRenderState var2, GpuBufferSlice var3) {
      b var7 = new b(true);
      var1 = var1;
      var2 = var2;
      var3 = var3;
      if (Li.k(var1, this.targets, var3)) {
         var7.c(true);
      }

      if (!var7.a()) {
         FogType var4 = var2.fogType;
         if (var4 != FogType.POWDER_SNOW && var4 != FogType.LAVA && !var2.entityRenderState.doesMobEffectBlockSky) {
            if (this.levelRenderState.shouldResetSkyRenderer || this.skyRenderer == null) {
               if (this.skyRenderer != null) {
                  this.skyRenderer.close();
               }

               this.skyRenderer = new SkyRenderer(this.textureManager, this.atlasManager, this.gameRenderer.mainRenderTarget());
            }

            SkyRenderState var5 = this.levelRenderState.skyRenderState;
            if (var5.skybox != Skybox.NONE) {
               FramePass var6 = var1.addPass("sky");
               this.targets.main = var6.readsAndWrites(this.targets.main);
               var6.executes(
                  () -> {
                     RenderSystem.setShaderFog(var3);
                     if (var5.skybox == Skybox.END) {
                        this.skyRenderer.renderEndSky();
                        if (var5.endFlashIntensity > 1.0E-5F) {
                           PoseStack var4x = new PoseStack();
                           this.skyRenderer.renderEndFlash(var4x, var5.endFlashIntensity, var5.endFlashXAngle, var5.endFlashYAngle);
                        }
                     } else {
                        PoseStack var3x = new PoseStack();
                        this.skyRenderer.renderSkyDisc(var5.skyColor);
                        this.skyRenderer.renderSunriseAndSunset(var3x, var5.sunAngle, var5.sunriseAndSunsetColor);
                        this.skyRenderer
                           .renderSunMoonAndStars(
                              var3x, var5.sunAngle, var5.moonAngle, var5.starAngle, var5.moonPhase, var5.rainBrightness, var5.starBrightness
                           );
                        if (var5.shouldRenderDarkDisc) {
                           this.skyRenderer.renderDarkDisc();
                        }
                     }
                  }
               );
            }
         }
      }
   }

   private void submitBlockEntities(PoseStack var1, LevelRenderState var2, SubmitNodeCollector var3) {
      Vec3 var4 = var2.cameraRenderState.pos;
      double var5 = var4.x();
      double var7 = var4.y();
      double var9 = var4.z();

      for (BlockEntityRenderState var12 : var2.blockEntityRenderStates) {
         BlockPos var13 = var12.blockPos;
         var1.pushPose();
         var1.translate(var13.getX() - var5, var13.getY() - var7, var13.getZ() - var9);
         this.blockEntityRenderDispatcher.submit(var12, var1, var3, var2.cameraRenderState);
         var1.popPose();
      }
   }

   private PostChain getTransparencyChain() {
      return !this.gameRenderer.gameRenderState().useShaderTransparency()
         ? null
         : this.shaderManager.getPostChain(TRANSPARENCY_POST_CHAIN_ID, LevelTargetBundle.SORTING_TARGETS);
   }

   public ObjectArrayList<RenderSection> visibleSections() {
      return this.visibleSections;
   }

   private void addCloudsPass(FrameGraphBuilder var1, CloudStatus var2, Vec3 var3, long var4, float var6, int var7, float var8, int var9) {
      FramePass var10 = var1.addPass("clouds");
      if (this.targets.clouds != null) {
         this.targets.clouds = var10.readsAndWrites(this.targets.clouds);
      } else {
         this.targets.main = var10.readsAndWrites(this.targets.main);
      }

      var10.executes(() -> this.cloudRenderer.render(var7, var2, var8, var9, var3, var4, var6));
   }

   public SectionRenderDispatcher sectionRenderDispatcher() {
      return this.sectionRenderDispatcher;
   }

   public WorldBorderRenderer worldBorderRenderer() {
      return this.worldBorderRenderer;
   }

   public ObjectArrayList<RenderSection> nearbyVisibleSections() {
      return this.nearbyVisibleSections;
   }

   private void addMainPass(
      FrameGraphBuilder var1,
      FeatureRenderDispatcher.PreparedFrame var2,
      GpuBufferSlice var3,
      LevelRenderState var4,
      ProfilerFiller var5,
      ChunkSectionsToRender var6
   ) {
      FramePass var7 = var1.addPass("main");
      this.targets.main = var7.readsAndWrites(this.targets.main);
      if (this.targets.translucent != null) {
         this.targets.translucent = var7.readsAndWrites(this.targets.translucent);
      }

      if (this.targets.itemEntity != null) {
         this.targets.itemEntity = var7.readsAndWrites(this.targets.itemEntity);
      }

      if (this.targets.weather != null) {
         this.targets.weather = var7.readsAndWrites(this.targets.weather);
      }

      if (this.targets.particles != null) {
         this.targets.particles = var7.readsAndWrites(this.targets.particles);
      }

      if (var2.hasAnyOutline() && this.targets.entityOutline != null) {
         this.targets.entityOutline = var7.readsAndWrites(this.targets.entityOutline);
      }

      ResourceHandle var8 = this.targets.main;
      ResourceHandle var9 = this.targets.translucent;
      ResourceHandle var10 = this.targets.itemEntity;
      ResourceHandle var11 = this.targets.entityOutline;
      ResourceHandle var12 = this.targets.particles;
      var7.executes(
         () -> {
            RenderSystem.setShaderFog(var3);
            if (var4.shouldResetChunkLayerSampler || this.chunkLayerSampler == null) {
               if (this.chunkLayerSampler != null) {
                  this.chunkLayerSampler.close();
               }

               int var11x = this.optionsRenderState.textureFiltering == TextureFilteringMethod.ANISOTROPIC ? this.optionsRenderState.maxAnisotropyValue : 1;
               this.chunkLayerSampler = RenderSystem.getDevice()
                  .createSampler(
                     AddressMode.CLAMP_TO_EDGE,
                     AddressMode.CLAMP_TO_EDGE,
                     this.redirect$bff000$sodium$setFilterMode(),
                     this.redirect$bff000$sodium$setFilterMode(),
                     var11x,
                     OptionalDouble.empty()
                  );
            }

            var5.push("solidTerrain");
            GpuSampler var14 = this.chunkLayerSampler;
            ChunkSectionLayerGroup var13 = ChunkSectionLayerGroup.OPAQUE;
            ChunkSectionsToRender var12x = var6;
            this.wrapOperation$zpp000$fabric_rendering_v1$wrapRenderOpaqueTerrain/* $VF was: wrapOperation$zpp000$fabric-rendering-v1$wrapRenderOpaqueTerrain */(
               var12x,
               var13,
               var14,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0,
                     3,
                     "[net.minecraft.client.renderer.chunk.ChunkSectionsToRender, net.minecraft.client.renderer.chunk.ChunkSectionLayerGroup, com.mojang.blaze3d.textures.GpuSampler]"
                  );
                  ((ChunkSectionsToRender)var0[0]).renderGroup((ChunkSectionLayerGroup)var0[1], (GpuSampler)var0[2]);
                  return (Void)null;
               }
            );
            this.gameRenderer.lighting().setupFor(Entry.LEVEL);
            if (var4.shouldShowEntityOutlines && var11 != null) {
               RenderTarget var15 = (RenderTarget)var11.get();
               RenderSystem.getDevice()
                  .createCommandEncoder()
                  .clearColorAndDepthTextures(var15.getColorTexture(), ENTITY_OUTLINE_CLEAR_COLOR, var15.getDepthTexture(), 0.0);
            }

            var5.popPush("renderSolidFeatures");
            var2.executeSolid();
            this.handler$zpp000$fabric_rendering_v1$afterRenderSolidFeatures/* $VF was: handler$zpp000$fabric-rendering-v1$afterRenderSolidFeatures */(null);
            var5.pop();
            if (var9 != null) {
               ((RenderTarget)var9.get()).copyDepthFrom((RenderTarget)var8.get());
            }

            if (var10 != null) {
               ((RenderTarget)var10.get()).copyDepthFrom((RenderTarget)var8.get());
            }

            if (var12 != null) {
               ((RenderTarget)var12.get()).copyDepthFrom((RenderTarget)var8.get());
            }

            var5.push("renderTranslucentFeatures");
            var2.executeTranslucent();
            this.handler$zpp000$fabric_rendering_v1$afterRenderTranslucentFeatures/* $VF was: handler$zpp000$fabric-rendering-v1$afterRenderTranslucentFeatures */(
               null
            );
            var5.pop();
            var2.executeOutline();
            var5.push("translucentTerrain");
            var14 = this.chunkLayerSampler;
            var13 = ChunkSectionLayerGroup.TRANSLUCENT;
            var12x = var6;
            this.wrapOperation$zpp000$fabric_rendering_v1$wrapRenderTranslucentTerrain/* $VF was: wrapOperation$zpp000$fabric-rendering-v1$wrapRenderTranslucentTerrain */(
               var12x,
               var13,
               var14,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0,
                     3,
                     "[net.minecraft.client.renderer.chunk.ChunkSectionsToRender, net.minecraft.client.renderer.chunk.ChunkSectionLayerGroup, com.mojang.blaze3d.textures.GpuSampler]"
                  );
                  ((ChunkSectionsToRender)var0[0]).renderGroup((ChunkSectionLayerGroup)var0[1], (GpuSampler)var0[2]);
                  return (Void)null;
               }
            );
            var5.pop();
            var2.executeTranslucentAfterTerrain();
            this.handler$zpp000$fabric_rendering_v1$endMainRender/* $VF was: handler$zpp000$fabric-rendering-v1$endMainRender */(null);
         }
      );
   }

   private void compileSections(CameraRenderState var1) {
      ProfilerFiller var2 = Profiler.get();
      var2.push("populateSectionsToCompile");
      BlockPos var3 = var1.blockPos;
      long var4 = Mth.floor(this.optionsRenderState.chunkSectionFadeInTime * 1000.0);

      for (SectionUpdateRenderState var7 : this.levelRenderState.sectionUpdateRenderStates) {
         BlockPos var8 = SectionPos.of(var7.sectionNode()).center();
         double var9 = var8.distSqr(var3);
         boolean var11 = var9 < 768.0;
         boolean var12 = false;
         if (this.optionsRenderState.prioritizeChunkUpdates == PrioritizeChunkUpdates.NEARBY) {
            var12 = var11 || var7.playerChanged();
         } else if (this.optionsRenderState.prioritizeChunkUpdates == PrioritizeChunkUpdates.PLAYER_AFFECTED) {
            var12 = var7.playerChanged();
         }

         RenderSection var13 = this.viewArea.getRenderSection(var7.sectionNode());
         if (!var11 && !var13.wasPreviouslyEmpty()) {
            var13.setFadeDuration(var4);
         } else {
            var13.setFadeDuration(0L);
         }

         var13.setWasPreviouslyEmpty(false);
         if (var12) {
            var2.push("compileSectionSynchronously");
            var13.compileSync(var7.region());
            var2.pop();
         } else {
            var13.compileAsync(var7.region());
         }
      }

      var2.popPush("scheduleTranslucentResort");
      this.scheduleTranslucentSectionResort(var1.pos);
      var2.pop();
   }

   private void submitBlockOutline(PoseStack var1, SubmitNodeCollector var2, LevelRenderState var3) {
      BlockOutlineRenderState var4 = var3.blockOutlineRenderState;
      if (var4 != null) {
         CameraRenderState var10000 = var3.cameraRenderState;
         CallbackInfo var8 = new CallbackInfo("submitBlockOutline", true);
         this.handler$zpp000$fabric_rendering_v1$beforeRenderBlockOutline/* $VF was: handler$zpp000$fabric-rendering-v1$beforeRenderBlockOutline */(
            var1, var2, var3, var8
         );
         if (!var8.isCancelled()) {
            Vec3 var5 = var10000.pos;
            BlockPos var6 = var4.pos();
            var1.pushPose();
            var1.translate(var6.getX() - var5.x, var6.getY() - var5.y, var6.getZ() - var5.z);
            if (var4.highContrast()) {
               this.submitHitOutline(var1, var2, RenderTypes.secondaryBlockOutline(), var4, -16777216, 7.0F, var4.isTranslucent());
            }

            int var7 = var4.highContrast() ? -11010079 : ARGB.black(102);
            this.submitHitOutline(
               var1, var2, RenderTypes.lines(), var4, var7, this.gameRenderer.gameRenderState().windowRenderState.appropriateLineWidth, var4.isTranslucent()
            );
            var1.popPose();
         }
      }
   }

   private void finalizeGizmoCollection() {
      DrawableGizmoPrimitives var1 = new DrawableGizmoPrimitives();
      DrawableGizmoPrimitives var2 = new DrawableGizmoPrimitives();
      long var3 = Util.getMillis();

      for (GizmoInstance var6 : this.renderThreadGizmos.drainGizmos()) {
         var6.gizmo().emit(var6.isAlwaysOnTop() ? var2 : var1, var6.getAlphaMultiplier(var3));
      }

      this.finalizedGizmos = new FinalizedGizmos(var1, var2);
   }

   private void handler$bff000$sodium$init(
      EntityRenderDispatcher var1,
      BlockEntityRenderDispatcher var2,
      ModelManager var3,
      TextureManager var4,
      AtlasManager var5,
      ShaderManager var6,
      GameRenderer var7,
      int var8,
      int var9,
      CallbackInfo var10
   ) {
      this.renderer = new SodiumWorldRenderer(Minecraft.getInstance());
   }

   private void submitFeatures(LevelRenderState var1, SubmitNodeCollector var2, boolean var3) {
      new b(false);
      var1 = var1;
      var2 = var2;
      GE.b.H(var1, var2);
      new b(false);
      var1 = var1;
      var2 = var2;
      NW.m(var1.entityRenderStates);
      PoseStack var4 = this.modifyExpressionValue$zpp000$fabric_rendering_v1$onCreatePoseStack/* $VF was: modifyExpressionValue$zpp000$fabric-rendering-v1$onCreatePoseStack */(
         new PoseStack()
      );
      this.submitEntities(var4, var1, var2);
      var1.entityRenderStates.clear();
      this.submitBlockEntities(var4, var1, var2);
      var1.blockEntityRenderStates.clear();
      this.submitBlockDestroyAnimation(var4, var2, var1);
      var1.blockBreakingRenderStates.clear();
      var1.particlesRenderState.submit(var2, var1.cameraRenderState);
      if (var3) {
         this.submitBlockOutline(var4, this.submitNodeStorage, var1);
      }

      this.handler$zpp000$fabric_rendering_v1$beforeCollectGizmos/* $VF was: handler$zpp000$fabric-rendering-v1$beforeCollectGizmos */(null);
      this.finalizeGizmoCollection();
      this.finalizedGizmos.standardPrimitives().submit(var2, var1.cameraRenderState, false);
      this.finalizedGizmos.alwaysOnTopPrimitives().submit(var2, var1.cameraRenderState, true);
      if (!var1.shouldShowEntityOutlines) {
         ObjectIterator var5 = this.submitNodeStorage.getSubmitsPerOrder().values().iterator();

         while (var5.hasNext()) {
            SubmitNodeCollection var6 = (SubmitNodeCollection)var5.next();
            var6.outline.clear();
         }
      }

      this.checkPoseStack(var4);
      this.handler$zpp000$fabric_rendering_v1$afterCollectSubmits/* $VF was: handler$zpp000$fabric-rendering-v1$afterCollectSubmits */(null);
   }

   public SectionOcclusionGraph sectionOcclusionGraph() {
      return this.sectionOcclusionGraph;
   }

   private void addAlwaysOnTopPass(FrameGraphBuilder var1, FeatureRenderDispatcher.PreparedFrame var2, GpuBufferSlice var3) {
      if (var2.hasAnyAlwaysOnTop()) {
         FramePass var4 = var1.addPass("always_on_top");
         this.targets.main = var4.readsAndWrites(this.targets.main);
         if (this.targets.itemEntity != null) {
            this.targets.itemEntity = var4.readsAndWrites(this.targets.itemEntity);
         }

         ResourceHandle var5 = this.targets.main;
         var4.executes(() -> {
            RenderSystem.setShaderFog(var3);
            PoseStack var4x = new PoseStack();
            RenderTarget var5x = (RenderTarget)var5.get();
            RenderSystem.outputColorTextureOverride = var5x.getColorTextureView();
            RenderSystem.outputDepthTextureOverride = var5x.getDepthTextureView();
            RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(var5x.getDepthTexture(), 0.0);
            var2.executeAlwaysOnTop();
            RenderSystem.outputColorTextureOverride = null;
            RenderSystem.outputDepthTextureOverride = null;
            this.checkPoseStack(var4x);
         });
      }
   }

   public WeatherEffectRenderer weatherEffectRenderer() {
      return this.weatherEffectRenderer;
   }

   private void submitEntities(PoseStack var1, LevelRenderState var2, SubmitNodeCollector var3) {
      Vec3 var4 = var2.cameraRenderState.pos;
      double var5 = var4.x();
      double var7 = var4.y();
      double var9 = var4.z();

      for (EntityRenderState var12 : var2.entityRenderStates) {
         this.entityRenderDispatcher.submit(var12, var2.cameraRenderState, var12.x - var5, var12.y - var7, var12.z - var9, var1, var3);
      }
   }

   public SkyRenderer skyRenderer() {
      return this.skyRenderer;
   }

   private void addWeatherPass(FrameGraphBuilder var1, GpuBufferSlice var2) {
      int var3 = this.optionsRenderState.renderDistance * 16;
      FramePass var4 = var1.addPass("weather");
      if (this.targets.weather != null) {
         this.targets.weather = var4.readsAndWrites(this.targets.weather);
      } else {
         this.targets.main = var4.readsAndWrites(this.targets.main);
      }

      var4.executes(() -> {
         RenderSystem.setShaderFog(var2);
         CameraRenderState var3x = this.levelRenderState.cameraRenderState;
         this.weatherEffectRenderer.render(var3x.pos, this.levelRenderState.weatherRenderState);
         this.worldBorderRenderer.render(this.levelRenderState.worldBorderRenderState, var3x.pos, var3, this.levelRenderState.cameraRenderState.depthFar);
      });
   }

   private void checkPoseStack(PoseStack var1) {
      if (!var1.isEmpty()) {
         throw new IllegalStateException("Pose stack not empty");
      }
   }

   private void repositionCamera(CameraRenderState var1) {
      Vec3 var2 = var1.pos;
      SectionPos var3 = SectionPos.of(var2);
      if (this.viewArea.repositionCamera(var3)) {
         this.worldBorderRenderer.invalidate();
      }

      this.sectionRenderDispatcher.setCameraPosition(var2);
   }

   public RenderTarget translucentTarget() {
      return this.targets.translucent != null ? (RenderTarget)this.targets.translucent.get() : null;
   }

   private void scheduleResort(RenderSection var1, TranslucencyPointOfView var2, Vec3 var3, boolean var4, boolean var5) {
      var2.set(var3, var1.getSectionNode());
      boolean var6 = var1.getSectionMesh().isDifferentPointOfView(var2);
      boolean var7 = var4 && (var2.isAxisAligned() || var5);
      if ((var7 || var6) && !var1.transparencyResortingScheduled() && var1.hasTranslucentGeometry()) {
         var1.resortTransparency();
      }
   }

   private void submitHitOutline(PoseStack var1, SubmitNodeCollector var2, RenderType var3, BlockOutlineRenderState var4, int var5, float var6, boolean var7) {
      if (SharedConstants.DEBUG_SHAPES) {
         var2.submitShapeOutline(var1, var4.shape(), var3, -1, var6, var7);
         if (var4.collisionShape() != null) {
            var2.submitShapeOutline(var1, var4.collisionShape(), var3, ARGB.colorFromFloat(0.4F, 0.0F, 0.0F, 0.0F), var6, var7);
         }

         if (var4.occlusionShape() != null) {
            var2.submitShapeOutline(var1, var4.occlusionShape(), var3, ARGB.colorFromFloat(0.4F, 0.0F, 1.0F, 0.0F), var6, var7);
         }

         if (var4.interactionShape() != null) {
            var2.submitShapeOutline(var1, var4.interactionShape(), var3, ARGB.colorFromFloat(0.4F, 0.0F, 0.0F, 1.0F), var6, var7);
         }
      } else {
         var2.submitShapeOutline(var1, var4.shape(), var3, var5, var6, var7);
      }
   }

   public void invalidateCompiledGeometry(ClientLevel var1, Options var2, Camera var3, BlockColors var4) {
      CallbackInfo var7 = new CallbackInfo("invalidateCompiledGeometry", true);
      this.handler$bff000$sodium$replace(var1, var2, var3, var4, var7);
      if (!var7.isCancelled()) {
         SectionCompiler var5 = new SectionCompiler(
            (Boolean)var2.ambientOcclusion().get(),
            (Boolean)var2.cutoutLeaves().get(),
            this.modelManager.getBlockStateModelSet(),
            this.modelManager.getFluidStateModelSet(),
            var4
         );
         if (this.sectionRenderDispatcher == null) {
            this.sectionRenderDispatcher = new SectionRenderDispatcher(
               Util.backgroundExecutor(), this.renderBuffers, var5, this.sectionOcclusionGraph::schedulePropagationFrom
            );
         } else {
            this.sectionRenderDispatcher.setCompiler(var5);
         }

         this.cloudRenderer().markForRebuild();
         LeavesBlock.setCutoutLeaves((Boolean)var2.cutoutLeaves().get());
         if (this.viewArea != null) {
            this.viewArea.releaseAllBuffers();
         }

         this.sectionRenderDispatcher.clearCompileQueue();
         SectionRenderDispatcher var10003 = this.sectionRenderDispatcher;
         int var10004 = var1.getMinY();
         int var10005 = var1.getMaxY();
         int var10006 = var1.getMinSectionY();
         int var10007 = var1.getMaxSectionY();
         Options var8 = var2;
         this.viewArea = new ViewArea(
            var10003, var10004, var10005, var10006, var10007, this.redirect$bff000$sodium$nullifyBuiltChunkStorage(var8), this.sectionOcclusionGraph
         );
         this.sectionOcclusionGraph().waitAndReset(this.viewArea);
         this.clearVisibleSections();
         SectionPos var6 = SectionPos.of(var3.position());
         this.viewArea.repositionCamera(var6);
      }
   }

   public LongCollection expectedChunks() {
      return this.sectionOcclusionGraph.expectedChunks();
   }

   public void addMainThreadGizmos(List<GizmoInstance> var1) {
      this.renderThreadGizmos.addTemporaryGizmos(var1);
   }

   public void resetLevelRenderData() {
      if (this.viewArea != null) {
         this.viewArea.releaseAllBuffers();
         this.viewArea = null;
      }

      if (this.sectionRenderDispatcher != null) {
         this.sectionRenderDispatcher.dispose();
      }

      this.sectionRenderDispatcher = null;
      this.sectionOcclusionGraph.waitAndReset(null);
      this.clearVisibleSections();
      this.handler$bff000$sodium$onTerrainUpdateScheduled(null);
   }

   public SodiumWorldRenderer sodium$getWorldRenderer() {
      return this.renderer;
   }

   public ChunkRenderMatrices sodium$getMatrices() {
      return this.matrices;
   }

   public ChunkSectionsToRender prepareChunkRenders(Matrix4fc var1) {
      GpuTextureView var2 = Minecraft.getInstance().getTextureManager().getTexture(TextureAtlas.LOCATION_BLOCKS).getTextureView();
      ChunkSectionsToRender var3;
      ChunkSectionsToRender var10000 = var3 = new ChunkSectionsToRender(var2, STATIC_MAP, -1, new GpuBufferSlice[0]);
      this.handler$zpp000$fabric_rendering_v1$prepareChunkRenders/* $VF was: handler$zpp000$fabric-rendering-v1$prepareChunkRenders */(
         new CallbackInfoReturnable("prepareChunkRenders", false, var3)
      );
      return var10000;
   }

   public void sodium$setMatrices(ChunkRenderMatrices var1) {
      this.matrices = var1;
   }
}
