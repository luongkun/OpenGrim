package net.minecraft.client.renderer;

import a.Dr;
import a.ER;
import a.Ki;
import a.Li;
import a.V3;
import a.Y_;
import a._P;
import a.cB;
import a.uU;
import a.uf;
import b.b;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.MainTarget;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.platform.MessageBox;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.resource.CrossFrameResourcePool;
import com.mojang.blaze3d.shaders.ShaderSource;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.jtracy.TracyClient;
import com.mojang.logging.LogUtils;
import com.mojang.math.Axis;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.IntBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import net.caffeinemc.mods.sodium.client.compatibility.workarounds.Workarounds;
import net.caffeinemc.mods.sodium.client.compatibility.workarounds.Workarounds.Reference;
import net.caffeinemc.mods.sodium.client.gui.console.ConsoleHooks;
import net.caffeinemc.mods.sodium.client.util.FogParameters;
import net.caffeinemc.mods.sodium.client.util.GameRendererStorage;
import net.caffeinemc.mods.sodium.mixin.core.render.frustum.GameRendererAccessor;
import net.fabricmc.fabric.impl.client.rendering.GuiRendererExtensions;
import net.fabricmc.fabric.impl.client.rendering.LevelRendererExtensions;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.PrioritizeChunkUpdates;
import net.minecraft.client.Screenshot;
import net.minecraft.client.TextureFilteringMethod;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.pip.GuiBannerResultRenderer;
import net.minecraft.client.gui.render.pip.GuiBookModelRenderer;
import net.minecraft.client.gui.render.pip.GuiEntityRenderer;
import net.minecraft.client.gui.render.pip.GuiProfilerChartRenderer;
import net.minecraft.client.gui.render.pip.GuiSkinRenderer;
import net.minecraft.client.main.SilentInitException;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.fog.FogRenderer.FogMode;
import net.minecraft.client.renderer.state.GameRenderState;
import net.minecraft.client.renderer.state.OptionsRenderState;
import net.minecraft.client.renderer.state.WindowRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.sprite.AtlasManager;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceProvider;
import net.minecraft.util.CommonLinks;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.waypoints.TrackedWaypoint.Projector;
import org.apache.commons.io.IOUtils;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.system.MemoryStack;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class GameRenderer implements AutoCloseable, Projector, GameRendererAccessor, GameRendererStorage {
   private static final Identifier BLUR_POST_CHAIN_ID = Identifier.withDefaultNamespace("blur");
   public static final int MAX_BLUR_RADIUS = 10;
   private static final Logger LOGGER = LogUtils.getLogger();
   public static final float PROJECTION_3D_HUD_Z_FAR = 100.0F;
   private static final float PORTAL_SPINNING_SPEED = 20.0F;
   private static final float NAUSEA_SPINNING_SPEED = 7.0F;
   private final Minecraft minecraft;
   private final GameRenderState gameRenderState;
   private final RandomSource random;
   public final ItemInHandRenderer itemInHandRenderer;
   private final ScreenEffectRenderer screenEffectRenderer;
   private final DebugCrosshairRenderer debugCrosshairRenderer;
   private final RenderBuffers renderBuffers;
   public RenderTarget mainRenderTarget;
   private float spinningEffectTime;
   private float spinningEffectSpeed;
   private float bossOverlayWorldDarkening;
   private float bossOverlayWorldDarkeningO;
   private boolean renderBlockOutline;
   private long lastScreenshotAttempt;
   private boolean hasWorldScreenshot;
   private final Lightmap lightmap;
   private final LightmapRenderStateExtractor lightmapRenderStateExtractor;
   private final UiLightmap uiLightmap;
   private boolean useUiLightmap;
   private final OverlayTexture overlayTexture;
   protected final Panorama panorama;
   private final CrossFrameResourcePool resourcePool;
   private final FogRenderer fogRenderer;
   public GuiRenderer guiRenderer;
   private final FeatureRenderDispatcher featureRenderDispatcher;
   private final SubmitNodeStorage handAndScreenSubmitNodeStorage;
   private Identifier postEffectId;
   private boolean effectActive;
   private final Camera mainCamera;
   public Projection hudProjection;
   private final Lighting lighting;
   private final GlobalSettingsUniform globalSettingsUniform;
   private final ProjectionMatrixBuffer levelProjectionMatrixBuffer;
   private final ProjectionMatrixBuffer hud3dProjectionMatrixBuffer;
   private final Matrix4f projection = new Matrix4f();
   private static boolean HAS_RENDERED_OVERLAY_ONCE = false;
   private final boolean sodium$redirectWindowMinimizedState = Workarounds.isWorkaroundEnabled(Reference.INTEL_FRAMEBUFFER_BLIT_CRASH_WHEN_UNFOCUSED);

   public GameRenderer(Minecraft var1, ItemInHandRenderer var2, ModelManager var3) {
      this.gameRenderState = new GameRenderState();
      this.random = RandomSource.create();
      this.renderBlockOutline = true;
      this.lightmap = new Lightmap();
      this.uiLightmap = new UiLightmap();
      this.overlayTexture = new OverlayTexture();
      this.panorama = new Panorama();
      this.resourcePool = new CrossFrameResourcePool(3);
      this.fogRenderer = new FogRenderer();
      this.handAndScreenSubmitNodeStorage = new SubmitNodeStorage();
      this.mainCamera = new Camera();
      this.hudProjection = new Projection();
      this.lighting = new Lighting();
      this.globalSettingsUniform = new GlobalSettingsUniform();
      this.levelProjectionMatrixBuffer = new ProjectionMatrixBuffer("level");
      this.hud3dProjectionMatrixBuffer = new ProjectionMatrixBuffer("3d hud");
      this.minecraft = var1;
      this.itemInHandRenderer = var2;
      this.lightmapRenderStateExtractor = new LightmapRenderStateExtractor(this, var1);

      try {
         int var4 = Runtime.getRuntime().availableProcessors();
         this.renderBuffers = new RenderBuffers(var4);
      } catch (OutOfMemoryError var5) {
         MessageBox.error(
            "Oh no! The game was unable to allocate memory off-heap while trying to start. You may try to free some memory by closing other applications on your computer, check that your system meets the minimum requirements, and try again. If the problem persists, please visit: "
               + CommonLinks.GENERAL_HELP
         );
         throw new SilentInitException("Unable to allocate render buffers", var5);
      }

      AtlasManager var6 = var1.getAtlasManager();
      this.featureRenderDispatcher = new FeatureRenderDispatcher(this.renderBuffers, var3, var6, var1.font, this.gameRenderState);
      this.guiRenderer = new GuiRenderer(
         this.gameRenderState.guiRenderState,
         this.featureRenderDispatcher,
         List.of(
            new GuiEntityRenderer(var1.getEntityRenderDispatcher()),
            new GuiSkinRenderer(),
            new GuiBookModelRenderer(),
            new GuiBannerResultRenderer(var6),
            new GuiProfilerChartRenderer()
         )
      );
      this.screenEffectRenderer = new ScreenEffectRenderer(var1, var6);
      this.debugCrosshairRenderer = new DebugCrosshairRenderer();
      this.mainRenderTarget = new MainTarget(var1.getWindow().getWidth(), var1.getWindow().getHeight());
      this.handler$zph000$fabric_rendering_v1$guiRendererReady/* $VF was: handler$zph000$fabric-rendering-v1$guiRendererReady */(var1, var2, var3, null);
   }

   public void update(DeltaTracker var1) {
      new b(false);
      var1 = var1;
      ER var4 = _P.n();
      if (var4 != null) {
         var4.H(var1.getGameTimeDeltaPartialTick(false));
      }

      uU var5 = _P.H(uU.class);
      if (var5 != null && var5.L()) {
         this.minecraft.options.fov().set(var5.r().c());
      }

      ProfilerFiller var2 = Profiler.get();
      var2.push("camera");
      this.mainCamera.update(var1);
      var2.pop();
   }

   public void extract(DeltaTracker var1, boolean var2) {
      new b(false);
      var1 = var1;
      Dr.s();
      cB.W();
      this.handler$zph000$fabric_rendering_v1$beforeExtract/* $VF was: handler$zph000$fabric-rendering-v1$beforeExtract */(var1, var2, null);
      boolean var3 = this.minecraft.isGameLoadFinished();
      boolean var4 = var3 && var2 && this.minecraft.level != null;
      float var5 = var1.getGameTimeDeltaPartialTick(false);
      this.extractWindow();
      this.extractOptions();
      if (var4) {
         this.lightmapRenderStateExtractor.extract(this.gameRenderState.lightmapRenderState, 1.0F);
         float var6 = this.mainCamera.getCameraEntityPartialTicks(var1);
         this.extractCamera(var1, var5, var6);
         this.minecraft.levelExtractor.extract(var1, this.mainCamera, var5);
      }

      this.minecraft.gui.extractRenderState(var1, var4, var3);
      this.minecraft.getMetricsRecorder().sampleDuringExtract();
   }

   @Override
   public void close() {
      this.debugCrosshairRenderer.close();
      this.globalSettingsUniform.close();
      this.lightmap.close();
      this.overlayTexture.close();
      this.uiLightmap.close();
      this.resourcePool.close();
      this.guiRenderer.close();
      this.levelProjectionMatrixBuffer.close();
      this.hud3dProjectionMatrixBuffer.close();
      this.lighting.close();
      this.fogRenderer.close();
      this.featureRenderDispatcher.close();
      this.mainRenderTarget.destroyBuffers();
      this.renderBuffers.close();
   }

   public void resize(int var1, int var2) {
      this.resourcePool.clear();
      this.mainRenderTarget.resize(var1, var2);
      this.minecraft.levelRenderer.resize(var1, var2);
   }

   public void tick() {
      this.lightmapRenderStateExtractor.tick();
      LocalPlayer var1 = this.minecraft.player;
      if (this.mainCamera.entity() == null) {
         this.mainCamera.setEntity(var1);
      }

      this.mainCamera.tick();
      this.itemInHandRenderer.tick();
      float var2 = var1.portalEffectIntensity;
      float var3 = var1.getEffectBlendFactor(MobEffects.NAUSEA, 1.0F);
      if (!(var2 > 0.0F) && !(var3 > 0.0F)) {
         this.spinningEffectSpeed = 0.0F;
      } else {
         this.spinningEffectSpeed = (var2 * 20.0F + var3 * 7.0F) / (var2 + var3);
         this.spinningEffectTime = this.spinningEffectTime + this.spinningEffectSpeed;
      }

      if (this.minecraft.level.tickRateManager().runsNormally()) {
         this.bossOverlayWorldDarkeningO = this.bossOverlayWorldDarkening;
         if (this.minecraft.gui.hud.getBossOverlay().shouldDarkenScreen()) {
            this.bossOverlayWorldDarkening += 0.05F;
            if (this.bossOverlayWorldDarkening > 1.0F) {
               this.bossOverlayWorldDarkening = 1.0F;
            }
         } else if (this.bossOverlayWorldDarkening > 0.0F) {
            this.bossOverlayWorldDarkening -= 0.0125F;
         }

         this.screenEffectRenderer.tick();
      }
   }

   public void setLevel(ClientLevel var1) {
      if (var1 != null) {
         this.lighting.updateLevel(var1.dimensionType().cardinalLightType());
      }

      this.mainCamera.setLevel(var1);
   }

   public void render(DeltaTracker var1, boolean var2) {
      ProfilerFiller var3 = Profiler.get();
      var3.push("render");
      WindowRenderState var4 = this.gameRenderState.windowRenderState;
      if (var4.width != this.mainRenderTarget.width || var4.height != this.mainRenderTarget.height) {
         this.resize(var4.width, var4.height);
      }

      RenderSystem.getDevice()
         .createCommandEncoder()
         .clearColorAndDepthTextures(
            this.mainRenderTarget.getColorTexture(), this.gameRenderState.guiRenderState.clearColorOverride, this.mainRenderTarget.getDepthTexture(), 0.0
         );
      boolean var5 = this.minecraft.isGameLoadFinished();
      boolean var6 = var5 && var2 && this.minecraft.level != null;
      this.globalSettingsUniform
         .update(
            var4.width,
            var4.height,
            this.gameRenderState.optionsRenderState.glintStrength,
            this.minecraft.level == null ? 0L : this.minecraft.level.getGameTime(),
            var1,
            this.gameRenderState.optionsRenderState.menuBackgroundBlurriness,
            this.gameRenderState.levelRenderState.cameraRenderState.pos,
            this.gameRenderState.optionsRenderState.textureFiltering == TextureFilteringMethod.RGSS
         );
      if (var6) {
         this.lightmap.render(this.gameRenderState.lightmapRenderState);
         var3.push("world");
         this.renderLevel(var1);
         this.tryTakeScreenshotIfNeeded();
         this.minecraft.levelRenderer.doEntityOutline();
         if (this.postEffectId != null && this.effectActive) {
            PostChain var7 = this.minecraft.getShaderManager().getPostChain(this.postEffectId, LevelTargetBundle.MAIN_TARGETS);
            if (var7 != null) {
               var7.process(this.mainRenderTarget, this.resourcePool);
            }
         }

         var3.pop();
      }

      this.fogRenderer.endFrame();
      RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(this.mainRenderTarget.getDepthTexture(), 0.0);
      this.lighting().setupFor(Entry.ITEMS_3D);
      this.useUiLightmap = true;
      var3.push("gui");
      GuiRenderer var10000 = this.guiRenderer;
      this.handler$bfn000$sodium$onRender(var1, var2, null);
      new b(false);
      Li.e(V3.p);
      var10000.render();
      this.guiRenderer.endFrame();
      new b(false);
      var1 = var1;
      Li.k(this.minecraft, var1);
      Li.v(this.minecraft, var1);
      Li.Z(this.minecraft, var1);
      var3.pop();
      this.useUiLightmap = false;
      RenderBuffers var13 = this.renderBuffers;
      new b(false);
      var1 = var1;
      Ki.E();
      var13.endFrame();
      this.resourcePool.endFrame();
      var3.pop();
   }

   private void extractOptions() {
      OptionsRenderState var1 = this.gameRenderState.optionsRenderState;
      Options var2 = this.minecraft.options;
      var1.cloudRange = (Integer)var2.cloudRange().get();
      var1.cutoutLeaves = (Boolean)var2.cutoutLeaves().get();
      var1.improvedTransparency = (Boolean)var2.improvedTransparency().get();
      var1.ambientOcclusion = (Boolean)var2.ambientOcclusion().get();
      var1.menuBackgroundBlurriness = var2.getMenuBackgroundBlurriness();
      var1.panoramaSpeed = (Double)var2.panoramaSpeed().get();
      var1.maxAnisotropyValue = var2.maxAnisotropyValue();
      var1.textureFiltering = (TextureFilteringMethod)var2.textureFiltering().get();
      var1.bobView = (Boolean)var2.bobView().get();
      var1.screenEffectScale = ((Double)var2.screenEffectScale().get()).floatValue();
      var1.glintSpeed = (Double)var2.glintSpeed().get();
      var1.glintStrength = (Double)var2.glintStrength().get();
      var1.damageTiltStrength = (Double)var2.damageTiltStrength().get();
      var1.backgroundForChatOnly = (Boolean)var2.backgroundForChatOnly().get();
      var1.textBackgroundOpacity = ((Double)var2.textBackgroundOpacity().get()).floatValue();
      var1.cloudStatus = var2.getCloudStatus();
      var1.cameraType = var2.getCameraType();
      var1.renderDistance = var2.getEffectiveRenderDistance();
      var1.chunkSectionFadeInTime = (Double)var2.chunkSectionFadeInTime().get();
      var1.prioritizeChunkUpdates = (PrioritizeChunkUpdates)var2.prioritizeChunkUpdates().get();
      var1.fov = (Integer)var2.fov().get();
   }

   public GpuTextureView lightmap() {
      return this.useUiLightmap ? this.uiLightmap.getTextureView() : this.lightmap.getTextureView();
   }

   public final void bobView(CameraRenderState var1, PoseStack var2) {
      if (var1.entityRenderState.isPlayer) {
         float var3 = var1.entityRenderState.backwardsInterpolatedWalkDistance;
         float var4 = var1.entityRenderState.bob;
         var2.translate(Mth.sin(var3 * (float) Math.PI) * var4 * 0.5F, -Math.abs(Mth.cos(var3 * (float) Math.PI) * var4), 0.0F);
         var2.mulPose(Axis.ZP.rotationDegrees(Mth.sin(var3 * (float) Math.PI) * var4 * 3.0F));
         var2.mulPose(Axis.XP.rotationDegrees(Math.abs(Mth.cos(var3 * (float) Math.PI - 0.2F) * var4) * 5.0F));
      }
   }

   public Panorama panorama() {
      return this.panorama;
   }

   private void handler$zph000$fabric_rendering_v1$guiRendererReady/* $VF was: handler$zph000$fabric-rendering-v1$guiRendererReady */(
      Minecraft var1, ItemInHandRenderer var2, ModelManager var3, CallbackInfo var4
   ) {
      GuiRendererExtensions var5 = this.guiRenderer;
      var5.fabric_onReady();
   }

   private void handler$zph000$fabric_rendering_v1$beforeExtract/* $VF was: handler$zph000$fabric-rendering-v1$beforeExtract */(
      DeltaTracker var1, boolean var2, CallbackInfo var3
   ) {
      ((LevelRendererExtensions)this.minecraft.levelExtractor).fabric_prepareLevelExtractionContext(var1);
   }

   private boolean redirect$bhl000$sodium$redirectWindowMinimized(Window var1) {
      if (!this.sodium$redirectWindowMinimizedState) {
         return var1.isMinimized();
      }

      MemoryStack var2 = MemoryStack.stackPush();

      boolean var5;
      try {
         IntBuffer var3 = var2.callocInt(1);
         IntBuffer var4 = var2.callocInt(1);
         GLFW.glfwGetFramebufferSize(var1.handle(), var3, var4);
         var5 = var3.get(0) == 0 || var4.get(0) == 0;
      } catch (Throwable var7) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var2 != null) {
         var2.close();
      }

      return var5;
   }

   public void renderLevel(DeltaTracker var1) {
      float var2 = var1.getGameTimeDeltaPartialTick(false);
      float var3 = this.mainCamera.getCameraEntityPartialTicks(var1);
      LocalPlayer var4 = this.minecraft.player;
      ProfilerFiller var5 = Profiler.get();
      boolean var6 = this.shouldRenderBlockOutline();
      OptionsRenderState var7 = this.gameRenderState.optionsRenderState;
      CameraRenderState var8 = this.gameRenderState.levelRenderState.cameraRenderState;
      Matrix4f var9 = var8.viewRotationMatrix;
      var5.push("matrices");
      Matrix4f var10 = new Matrix4f(var8.projectionMatrix);
      PoseStack var11 = new PoseStack();
      this.bobHurt(var8, var11);
      if (var7.bobView) {
         this.bobView(var8, var11);
      }

      var10.mul(var11.last().pose());
      float var12 = var7.screenEffectScale;
      float var13 = Mth.lerp(var2, var4.oPortalEffectIntensity, var4.portalEffectIntensity);
      float var14 = var4.getEffectBlendFactor(MobEffects.NAUSEA, var2);
      float var15 = Math.max(var13, var14) * (var12 * var12);
      if (var15 > 0.0F) {
         float var16 = 5.0F / (var15 * var15 + 5.0F) - var15 * 0.04F;
         var16 *= var16;
         Vector3f var17 = new Vector3f(0.0F, Mth.SQRT_OF_TWO / 2.0F, Mth.SQRT_OF_TWO / 2.0F);
         float var18 = (this.spinningEffectTime + var2 * this.spinningEffectSpeed) * (float) (Math.PI / 180.0);
         var10.rotate(var18, var17);
         var10.scale(1.0F / var16, 1.0F, 1.0F);
         var10.rotate(-var18, var17);
      }

      Matrix4f var20 = var10;
      ProjectionMatrixBuffer var19 = this.levelProjectionMatrixBuffer;
      RenderSystem.setProjectionMatrix(this.wrapOperation$bfd000$sodium$setProjection(var19, var20, var0 -> {
         WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.client.renderer.ProjectionMatrixBuffer, org.joml.Matrix4f]");
         return ((ProjectionMatrixBuffer)var0[0]).getBuffer((Matrix4f)var0[1]);
      }), ProjectionType.PERSPECTIVE);
      var5.popPush("fog");
      this.fogRenderer.updateBuffer(var8.fogData);
      GpuBufferSlice var25 = this.fogRenderer.getBuffer(FogMode.WORLD);
      var5.popPush("level");
      boolean var26 = this.minecraft.gui.hud.getBossOverlay().shouldCreateWorldFog();
      this.minecraft.levelRenderer.render(this.resourcePool, var1, var6, var8, var9, var25, var8.fogData.color, !var26);
      var5.popPush("hand");
      boolean var27 = var8.entityRenderState.isSleeping;
      this.hudProjection
         .setupPerspective(0.05F, 100.0F, var8.hudFov, this.gameRenderState.windowRenderState.width, this.gameRenderState.windowRenderState.height);
      RenderSystem.setProjectionMatrix(this.hud3dProjectionMatrixBuffer.getBuffer(this.hudProjection), ProjectionType.PERSPECTIVE);
      RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(this.mainRenderTarget.getDepthTexture(), 0.0);
      this.renderItemInHand(var8, var3, var9);
      var5.popPush("screenEffects");
      this.screenEffectRenderer
         .submit(var7.cameraType.isFirstPerson(), var27, var2, this.handAndScreenSubmitNodeStorage, this.gameRenderState.guiRenderState.isHudHidden);
      this.featureRenderDispatcher.renderAllFeatures(this.handAndScreenSubmitNodeStorage);
      var5.pop();
      RenderSystem.setShaderFog(this.fogRenderer.getBuffer(FogMode.NONE));
      if (this.gameRenderState.levelRenderState.render3dCrosshair && var7.cameraType.isFirstPerson() && !this.gameRenderState.guiRenderState.isHudHidden) {
         this.debugCrosshairRenderer.render(var8, this.gameRenderState.windowRenderState.guiScale);
      }

      b var21 = new b(true);
      var1 = var1;
      Y_ var22 = new Y_(var1.getGameTimeDeltaPartialTick(true));
      Li.X(var22);
      if (var22.w()) {
         var21.c(true);
      }

      if (!var21.a()) {
         ;
      }
   }

   public void setRenderBlockOutline(boolean var1) {
      this.renderBlockOutline = var1;
   }

   public GameRenderState gameRenderState() {
      return this.gameRenderState;
   }

   public void registerPanoramaTextures(TextureManager var1) {
      this.guiRenderer.registerPanoramaTextures(var1);
   }

   public RenderTarget mainRenderTarget() {
      return this.mainRenderTarget;
   }

   public void preloadUiShader(ResourceProvider var1) {
      GpuDevice var2 = RenderSystem.getDevice();
      ShaderSource var3 = (var1x, var2x) -> {
         Identifier var3x = var2x.idConverter().idToFile(var1x);

         try (BufferedReader var4 = var1.getResourceOrThrow(var3x).openAsReader()) {
            return IOUtils.toString(var4);
         } catch (IOException var9) {
            LOGGER.error("Coudln't preload {} shader {}: {}", new Object[]{var2x, var1x, var9});
            return null;
         }
      };
      var2.precompilePipeline(RenderPipelines.GUI, var3);
      var2.precompilePipeline(RenderPipelines.GUI_TEXTURED, var3);
      if (TracyClient.isAvailable()) {
         var2.precompilePipeline(RenderPipelines.TRACY_BLIT, var3);
      }
   }

   public Identifier currentPostEffect() {
      return this.postEffectId;
   }

   public void clearPostEffect() {
      this.postEffectId = null;
      this.effectActive = false;
   }

   public void togglePostEffect() {
      this.effectActive = !this.effectActive;
   }

   public void checkEntityPostEffect(Entity var1) {
      switch (var1) {
         case Creeper var4:
            this.setPostEffect(Identifier.withDefaultNamespace("creeper"));
            break;
         case Spider var5:
            this.setPostEffect(Identifier.withDefaultNamespace("spider"));
            break;
         case EnderMan var6:
            this.setPostEffect(Identifier.withDefaultNamespace("invert"));
            break;
         case null:
         default:
            this.clearPostEffect();
      }
   }

   public OverlayTexture overlayTexture() {
      return this.overlayTexture;
   }

   public Lighting lighting() {
      return this.lighting;
   }

   public RenderBuffers renderBuffers() {
      return this.renderBuffers;
   }

   public float bossOverlayWorldDarkening(float var1) {
      return Mth.lerp(var1, this.bossOverlayWorldDarkeningO, this.bossOverlayWorldDarkening);
   }

   private boolean shouldRenderBlockOutline() {
      if (!this.renderBlockOutline) {
         return false;
      }

      Entity var1 = this.minecraft.getCameraEntity();
      boolean var2 = var1 instanceof Player && !this.minecraft.gui.hud.isHidden();
      if (var2 && !((Player)var1).getAbilities().mayBuild) {
         ItemStack var3 = ((LivingEntity)var1).getMainHandItem();
         HitResult var4 = this.minecraft.hitResult;
         if (var4 != null && var4.getType() == Type.BLOCK) {
            BlockPos var5 = ((BlockHitResult)var4).getBlockPos();
            BlockState var6 = this.minecraft.level.getBlockState(var5);
            if (this.minecraft.gameMode.getPlayerMode() == GameType.SPECTATOR) {
               var2 = var6.getMenuProvider(this.minecraft.level, var5) != null;
            } else {
               BlockInWorld var7 = new BlockInWorld(this.minecraft.level, var5, false);
               Registry var8 = this.minecraft.level.registryAccess().lookupOrThrow(Registries.BLOCK);
               var2 = !var3.isEmpty() && (var3.canBreakBlockInAdventureMode(var7) || var3.canPlaceOnBlockInAdventureMode(var7));
            }
         }
      }

      return var2;
   }

   private void tryTakeScreenshotIfNeeded() {
      if (!this.hasWorldScreenshot && this.minecraft.isLocalServer()) {
         long var1 = Util.getMillis();
         if (var1 - this.lastScreenshotAttempt >= 1000L) {
            this.lastScreenshotAttempt = var1;
            IntegratedServer var3 = this.minecraft.getSingleplayerServer();
            if (var3 != null && !var3.isStopped()) {
               var3.getWorldScreenshotFile().ifPresent(var1x -> {
                  if (Files.isRegularFile(var1x)) {
                     this.hasWorldScreenshot = true;
                  } else {
                     this.takeAutoScreenshot(var1x);
                  }
               });
            }
         }
      }
   }

   private void setPostEffect(Identifier var1) {
      this.postEffectId = var1;
      this.effectActive = true;
   }

   public void processBlurEffect() {
      PostChain var1 = this.minecraft.getShaderManager().getPostChain(BLUR_POST_CHAIN_ID, LevelTargetBundle.MAIN_TARGETS);
      if (var1 != null) {
         var1.process(this.mainRenderTarget, this.resourcePool);
      }
   }

   private void extractCamera(DeltaTracker var1, float var2, float var3) {
      CameraRenderState var4 = this.gameRenderState.levelRenderState.cameraRenderState;
      this.mainCamera.extractRenderState(var4, var3);
      var4.fogType = this.mainCamera.getFluidInCamera();
      var4.fogData = this.fogRenderer
         .setupFog(this.mainCamera, this.minecraft.options.getEffectiveRenderDistance(), var1, this.bossOverlayWorldDarkening(var2), this.minecraft.level);
      b var5 = new b(false);
      var1 = var1;
      uf var6 = _P.H(uf.class);
      if (var6 != null && var6.L()) {
         CameraRenderState var7 = this.minecraft.gameRenderer.gameRenderState().levelRenderState.cameraRenderState;
         var7.projectionMatrix.m00(var7.projectionMatrix.m11() / var6.q());
      }

      if (!var5.a()) {
         ;
      }
   }

   private void extractWindow() {
      WindowRenderState var1 = this.gameRenderState.windowRenderState;
      Window var2 = this.minecraft.getWindow();
      var1.width = var2.getWidth();
      var1.height = var2.getHeight();
      var1.guiScale = var2.getGuiScale();
      var1.appropriateLineWidth = var2.getAppropriateLineWidth();
      Window var3 = var2;
      var1.isMinimized = this.redirect$bhl000$sodium$redirectWindowMinimized(var3);
   }

   public Vec3 projectPointToScreen(Vec3 var1) {
      Matrix4f var2 = this.mainCamera.getViewRotationProjectionMatrix(new Matrix4f());
      Vec3 var3 = this.mainCamera.position();
      Vec3 var4 = var1.subtract(var3);
      Vector3f var5 = var2.transformProject(var4.toVector3f());
      return new Vec3(var5);
   }

   public double projectHorizonToScreen() {
      float var1 = this.mainCamera.xRot();
      if (var1 <= -90.0F) {
         return Double.NEGATIVE_INFINITY;
      }

      if (var1 >= 90.0F) {
         return Double.POSITIVE_INFINITY;
      }

      float var2 = this.mainCamera.getFov();
      return Math.tan(var1 * (float) (Math.PI / 180.0)) / Math.tan(var2 / 2.0F * (float) (Math.PI / 180.0));
   }

   public GpuTextureView levelLightmap() {
      return this.lightmap.getTextureView();
   }

   private void renderItemInHand(CameraRenderState var1, float var2, Matrix4fc var3) {
      b var6 = new b(true);
      var1 = var1;
      var3 = var3;
      if (Li.r(var2, var3)) {
         var6.c(true);
      }

      if (!var6.a()) {
         if (!var1.isPanoramicMode) {
            if (this.gameRenderState.optionsRenderState.cameraType.isFirstPerson()
               && !var1.entityRenderState.isSleeping
               && !this.gameRenderState.guiRenderState.isHudHidden
               && this.minecraft.gameMode.getPlayerMode() != GameType.SPECTATOR) {
               PoseStack var4 = new PoseStack();
               var4.pushPose();
               var4.mulPose(var3.invert(new Matrix4f()));
               Matrix4fStack var5 = RenderSystem.getModelViewStack();
               var5.pushMatrix().mul(var3);
               this.bobHurt(var1, var4);
               if (this.gameRenderState.optionsRenderState.bobView) {
                  this.bobView(var1, var4);
               }

               this.itemInHandRenderer
                  .submitHandsWithItems(
                     var2,
                     var4,
                     this.handAndScreenSubmitNodeStorage,
                     this.minecraft.player,
                     this.minecraft.getEntityRenderDispatcher().getPackedLightCoords(this.minecraft.player, var2)
                  );
               this.featureRenderDispatcher.renderAllFeatures(this.handAndScreenSubmitNodeStorage);
               var5.popMatrix();
               var4.popPose();
            }
         }
      }
   }

   public FogParameters sodium$getFogParameters() {
      return this.fogRenderer.sodium$getFogParameters();
   }

   public FeatureRenderDispatcher featureRenderDispatcher() {
      return this.featureRenderDispatcher;
   }

   public static float nightVisionScale(LivingEntity var0, float var1) {
      MobEffectInstance var2 = var0.getEffect(MobEffects.NIGHT_VISION);
      return !var2.endsWithin(200) ? 1.0F : 0.7F + Mth.sin((var2.getDuration() - var1) * (float) Math.PI * 0.2F) * 0.3F;
   }

   private void takeAutoScreenshot(Path var1) {
      if (this.minecraft.levelExtractor.countRenderedSections() > 10 && this.minecraft.levelRenderer.hasRenderedAllSections()) {
         Screenshot.takeScreenshot(this.mainRenderTarget, var1x -> Util.ioPool().execute(() -> {
            int var2 = var1x.getWidth();
            int var3 = var1x.getHeight();
            int var4 = 0;
            int var5 = 0;
            if (var2 > var3) {
               var4 = (var2 - var3) / 2;
               var2 = var3;
            } else {
               var5 = (var3 - var2) / 2;
               var3 = var2;
            }

            try {
               NativeImage var6 = new NativeImage(64, 64, false);

               try {
                  var1x.resizeSubRectTo(var4, var5, var2, var3, var6);
                  var6.writeToFile(var1);
               } catch (Throwable var15) {
                  try {
                     var6.close();
                  } catch (Throwable var14) {
                     var15.addSuppressed(var14);
                  }

                  throw var15;
               }

               var6.close();
            } catch (IOException var16) {
               LOGGER.warn("Couldn't save auto screenshot", var16);
            } finally {
               var1x.close();
            }
         }));
      }
   }

   public Matrix4fc sodium$getProjectionMatrix() {
      return this.projection;
   }

   public float getSpinningEffectSpeed() {
      return this.spinningEffectSpeed;
   }

   public float getSpinningEffectTime() {
      return this.spinningEffectTime;
   }

   public void displayItemActivation(ItemStack var1) {
      this.screenEffectRenderer.displayItemActivation(var1, this.random);
   }

   public Camera mainCamera() {
      return this.mainCamera;
   }

   public void resetData() {
      this.screenEffectRenderer.resetItemActivation();
      this.minecraft.getMapTextureManager().resetData();
      this.mainCamera.reset();
      this.hasWorldScreenshot = false;
   }

   private void handler$bfn000$sodium$onRender(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      if (Minecraft.getInstance().gui.overlay() == null || HAS_RENDERED_OVERLAY_ONCE) {
         Profiler.get().push("sodium_console_overlay");
         int var4 = (int)this.minecraft.mouseHandler.getScaledXPos(this.minecraft.getWindow());
         int var5 = (int)this.minecraft.mouseHandler.getScaledYPos(this.minecraft.getWindow());
         GuiGraphicsExtractor var6 = new GuiGraphicsExtractor(this.minecraft, this.gameRenderState.guiRenderState, var4, var5);
         ConsoleHooks.render(var6, GLFW.glfwGetTime());
         Profiler.get().pop();
         HAS_RENDERED_OVERLAY_ONCE = true;
      }
   }

   private GpuBufferSlice wrapOperation$bfd000$sodium$setProjection(ProjectionMatrixBuffer var1, Matrix4f var2, Operation var3) {
      this.projection.set(var2);
      return (GpuBufferSlice)var3.call(new Object[]{var1, var2});
   }

   public final void bobHurt(CameraRenderState var1, PoseStack var2) {
      if (var1.entityRenderState.isLiving) {
         float var3 = var1.entityRenderState.hurtTime;
         if (var1.entityRenderState.isDeadOrDying) {
            float var4 = Math.min(var1.entityRenderState.deathTime, 20.0F);
            var2.mulPose(Axis.ZP.rotationDegrees(40.0F - 8000.0F / (var4 + 200.0F)));
         }

         if (var3 < 0.0F) {
            return;
         }

         var3 /= var1.entityRenderState.hurtDuration;
         var3 = Mth.sin(var3 * var3 * var3 * var3 * (float) Math.PI);
         float var8 = var1.entityRenderState.hurtDir;
         var2.mulPose(Axis.YP.rotationDegrees(-var8));
         float var5 = (float)(-var3 * 14.0 * this.gameRenderState.optionsRenderState.damageTiltStrength);
         var2.mulPose(Axis.ZP.rotationDegrees(var5));
         var2.mulPose(Axis.YP.rotationDegrees(var8));
      }
   }
}
