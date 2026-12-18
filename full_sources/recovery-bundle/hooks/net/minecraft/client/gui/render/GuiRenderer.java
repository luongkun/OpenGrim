package net.minecraft.client.gui.render;

import a.C0l;
import a.U0;
import a._P;
import b.b;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.fabricmc.fabric.impl.client.rendering.GuiRendererExtensions;
import net.fabricmc.fabric.impl.client.rendering.PictureInPictureRendererPool;
import net.fabricmc.fabric.impl.client.rendering.PictureInPictureRendererRegistryImpl;
import net.fabricmc.fabric.mixin.client.rendering.GuiRendererDrawAccessor;
import net.fabricmc.fabric.mixin.client.rendering.StagedVertexBufferDrawAccessor;
import net.minecraft.SharedConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.GuiItemAtlas.SlotView;
import net.minecraft.client.gui.render.GuiRenderer.1;
import net.minecraft.client.gui.render.GuiRenderer.Draw;
import net.minecraft.client.gui.render.pip.OversizedItemRenderer;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.renderer.CubeMap;
import net.minecraft.client.renderer.Projection;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.client.renderer.state.WindowRenderState;
import net.minecraft.client.renderer.state.gui.BlitRenderState;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.client.renderer.state.gui.GuiItemRenderState;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.client.renderer.state.gui.GuiRenderState.TraverseRange;
import net.minecraft.client.renderer.state.gui.pip.OversizedItemRenderState;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.Identifier;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Matrix3x2fc;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class GuiRenderer implements AutoCloseable, GuiRendererExtensions {
   private static final Logger LOGGER = LogUtils.getLogger();
   private static final float MAX_GUI_Z = 10000.0F;
   public static final float MIN_GUI_Z = 0.0F;
   private static final float GUI_Z_NEAR = 1000.0F;
   public static final int GUI_3D_Z_FAR = 1000;
   public static final int GUI_3D_Z_NEAR = -1000;
   public static final int DEFAULT_ITEM_SIZE = 16;
   public static final Vector4fc CLEAR_COLOR = new Vector4f(0.0F);
   private static final Comparator<ScreenRectangle> SCISSOR_COMPARATOR = Comparator.nullsFirst(
      Comparator.comparing(ScreenRectangle::top)
         .thenComparing(ScreenRectangle::bottom)
         .thenComparing(ScreenRectangle::left)
         .thenComparing(ScreenRectangle::right)
   );
   private static final Comparator<TextureSetup> TEXTURE_COMPARATOR = Comparator.nullsFirst(Comparator.comparing(TextureSetup::getSortKey));
   private static final Comparator<GuiElementRenderState> ELEMENT_SORT_COMPARATOR = Comparator.<GuiElementRenderState, ScreenRectangle>comparing(
         GuiElementRenderState::scissorArea, SCISSOR_COMPARATOR
      )
      .thenComparing(GuiElementRenderState::pipeline, Comparator.comparing(RenderPipeline::getSortKey))
      .thenComparing(GuiElementRenderState::textureSetup, TEXTURE_COMPARATOR);
   private final Map<Object, OversizedItemRenderer> oversizedItemRenderers;
   public GuiRenderState renderState;
   private final List<Draw> draws;
   private final StagedVertexBuffer vertexBuffer;
   private int firstDrawIndexAfterBlur;
   private final Projection guiProjection;
   private final ProjectionMatrixBuffer guiProjectionMatrixBuffer;
   private final FeatureRenderDispatcher featureRenderDispatcher;
   private Map<Class<? extends PictureInPictureRenderState>, PictureInPictureRenderer<?>> pictureInPictureRenderers;
   private GuiItemAtlas itemAtlas;
   private int cachedGuiScale;
   private final CubeMap cubeMap;
   private ScreenRectangle previousScissorArea;
   private RenderPipeline previousPipeline;
   private TextureSetup previousTextureSetup;
   private net.minecraft.client.renderer.StagedVertexBuffer.Draw previousDraw;
   private boolean hasFabricInitialized = false;
   private final Map pipRendererPools = new HashMap();

   public GuiRenderer(GuiRenderState var1, FeatureRenderDispatcher var2, List<PictureInPictureRenderer<?>> var3) {
      this.oversizedItemRenderers = new Object2ObjectOpenHashMap();
      this.draws = new ArrayList<>();
      this.vertexBuffer = new StagedVertexBuffer(() -> "GUI Vertex Buffer", 786432);
      this.firstDrawIndexAfterBlur = Integer.MAX_VALUE;
      this.guiProjection = new Projection();
      this.guiProjectionMatrixBuffer = new ProjectionMatrixBuffer("gui");
      this.cubeMap = new CubeMap(Identifier.withDefaultNamespace("textures/gui/title/background/panorama"));
      this.previousScissorArea = null;
      this.previousPipeline = null;
      this.previousTextureSetup = null;
      this.renderState = var1;
      this.featureRenderDispatcher = var2;
      Builder var4 = ImmutableMap.builder();

      for (PictureInPictureRenderer var6 : var3) {
         var4.put(var6.getRenderStateClass(), var6);
      }

      this.pictureInPictureRenderers = var4.buildOrThrow();
      this.handler$zpk000$fabric_rendering_v1$mutableSpecialElementRenderers/* $VF was: handler$zpk000$fabric-rendering-v1$mutableSpecialElementRenderers */(
         var1, var2, var3, null
      );
   }

   @Override
   public void close() {
      this.vertexBuffer.close();
      if (this.itemAtlas != null) {
         this.itemAtlas.close();
         this.itemAtlas = null;
      }

      this.pictureInPictureRenderers.values().forEach(PictureInPictureRenderer::close);
      this.guiProjectionMatrixBuffer.close();
      this.oversizedItemRenderers.values().forEach(PictureInPictureRenderer::close);
      this.cubeMap.close();
      this.handler$zpk000$fabric_rendering_v1$closeRendererPools/* $VF was: handler$zpk000$fabric-rendering-v1$closeRendererPools */(null);
   }

   private void prepare() {
      this.preparePictureInPicture();
      this.prepareItemElements();
      this.prepareText();
      this.renderState.sortElements(ELEMENT_SORT_COMPARATOR);
      this.addElementsToMeshes(TraverseRange.BEFORE_BLUR);
      this.firstDrawIndexAfterBlur = this.draws.size();
      this.addElementsToMeshes(TraverseRange.AFTER_BLUR);
   }

   public void render() {
      ProfilerFiller var1 = Profiler.get();
      if (this.renderState.panoramaRenderState != null) {
         this.cubeMap.render(10.0F, this.renderState.panoramaRenderState.spin());
      }

      var1.push("prepare");
      this.prepare();
      var1.popPush("upload");
      this.vertexBuffer.upload();
      var1.popPush("draw");
      new b(false);
      C0l.X();
      this.draw();
      new b(false);
      C0l.v();
      var1.popPush("endFrame");
      this.vertexBuffer.endDraw();
      this.vertexBuffer.endFrame();
      this.draws.clear();
      this.renderState.reset();
      this.firstDrawIndexAfterBlur = Integer.MAX_VALUE;
      this.clearUnusedOversizedItemRenderers();
      if (SharedConstants.DEBUG_SHUFFLE_UI_RENDERING_ORDER) {
         RenderPipeline.updateSortKeySeed();
         TextureSetup.updateSortKeySeed();
      }

      var1.pop();
   }

   public final void draw() {
      if (!this.draws.isEmpty()) {
         Minecraft var1 = Minecraft.getInstance();
         WindowRenderState var2 = var1.gameRenderer.gameRenderState().windowRenderState;
         this.guiProjection.setupOrtho(1000.0F, 11000.0F, (float)var2.width / var2.guiScale, (float)var2.height / var2.guiScale, true);
         RenderSystem.setProjectionMatrix(this.guiProjectionMatrixBuffer.getBuffer(this.guiProjection), ProjectionType.ORTHOGRAPHIC);
         RenderTarget var3 = var1.gameRenderer.mainRenderTarget();
         GpuBufferSlice var4 = RenderSystem.getDynamicUniforms().writeTransform(new Matrix4f().setTranslation(0.0F, 0.0F, -11000.0F));
         if (this.firstDrawIndexAfterBlur > 0) {
            this.executeDrawRange(() -> "GUI before blur", var3, var4, 0, Math.min(this.firstDrawIndexAfterBlur, this.draws.size()));
         }

         if (this.draws.size() > this.firstDrawIndexAfterBlur) {
            RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(var3.getDepthTexture(), 0.0);
            var1.gameRenderer.processBlurEffect();
            this.executeDrawRange(() -> "GUI after blur", var3, var4, this.firstDrawIndexAfterBlur, this.draws.size());
         }
      }
   }

   private void handler$zpk000$fabric_rendering_v1$closeRendererPools/* $VF was: handler$zpk000$fabric-rendering-v1$closeRendererPools */(CallbackInfo var1) {
      this.pipRendererPools.values().forEach(PictureInPictureRendererPool::close);
   }

   public void registerPanoramaTextures(TextureManager var1) {
      this.cubeMap.registerTextures(var1);
   }

   private void prepareText() {
      this.renderState.forEachText(var1 -> {
         Matrix3x2fc var2 = var1.pose;
         ScreenRectangle var3 = var1.scissor;
         var1.ensurePrepared().visit(new 1(this, var2, var3));
      });
   }

   private void executeDraw(Draw var1, RenderPass var2) {
      ExecuteInfo var3 = this.vertexBuffer.getExecuteInfo(var1.draw);
      if (var3 != null) {
         RenderPipeline var4 = var1.pipeline();
         var2.setPipeline(var4);
         var2.setVertexBuffer(0, var3.vertexBuffer().slice());
         ScreenRectangle var5 = var1.scissorArea();
         if (var5 != null) {
            this.enableScissor(var5, var2);
         } else {
            var2.disableScissor();
         }

         if (var1.textureSetup.texure0() != null) {
            var2.bindTexture("Sampler0", var1.textureSetup.texure0(), var1.textureSetup.sampler0());
         }

         if (var1.textureSetup.texure1() != null) {
            var2.bindTexture("Sampler1", var1.textureSetup.texure1(), var1.textureSetup.sampler1());
         }

         if (var1.textureSetup.texure2() != null) {
            var2.bindTexture("Sampler2", var1.textureSetup.texure2(), var1.textureSetup.sampler2());
         }

         IndexType var8 = var3.indexType();
         GpuBuffer var7 = var3.indexBuffer();
         RenderPass var6 = var2;
         this.wrapOperation$zpk000$fabric_rendering_v1$fixNonQuadIndexing/* $VF was: wrapOperation$zpk000$fabric-rendering-v1$fixNonQuadIndexing */(
            var6,
            var7,
            var8,
            var0 -> {
               WrapOperationRuntime.checkArgumentCount(
                  var0, 3, "[com.mojang.blaze3d.systems.RenderPass, com.mojang.blaze3d.buffers.GpuBuffer, com.mojang.blaze3d.IndexType]"
               );
               ((RenderPass)var0[0]).setIndexBuffer((GpuBuffer)var0[1], (IndexType)var0[2]);
               return (Void)null;
            },
            var1
         );
         var2.drawIndexed(var3.indexCount(), 1, var3.firstIndex(), var3.baseVertex(), 0);
      }
   }

   public void fabric_onReady() {
      PictureInPictureRendererRegistryImpl.onReady(Minecraft.getInstance(), this.pictureInPictureRenderers);
      this.hasFabricInitialized = true;
   }

   public void endFrame() {
      if (this.itemAtlas != null) {
         this.itemAtlas.endFrame();
      }
   }

   private void handler$zpk000$fabric_rendering_v1$postPrepareSpecialElements/* $VF was: handler$zpk000$fabric-rendering-v1$postPrepareSpecialElements */(
      CallbackInfo var1
   ) {
      this.pipRendererPools.values().forEach(PictureInPictureRendererPool::cleanUpUnusedRenderers);
   }

   private PictureInPictureRenderer localvar$zpk000$fabric_rendering_v1$substituteSpecialElementRenderer/* $VF was: localvar$zpk000$fabric-rendering-v1$substituteSpecialElementRenderer */(
      PictureInPictureRenderer var1, PictureInPictureRenderState var2
   ) {
      if (var1 != null && this.hasFabricInitialized) {
         PictureInPictureRendererPool var3 = this.pipRendererPools.computeIfAbsent(var1.getRenderStateClass(), var0 -> new PictureInPictureRendererPool());
         return var3.substitute(var1, var2, Minecraft.getInstance());
      } else {
         return var1;
      }
   }

   private void wrapOperation$zpk000$fabric_rendering_v1$fixNonQuadIndexing/* $VF was: wrapOperation$zpk000$fabric-rendering-v1$fixNonQuadIndexing */(
      RenderPass var1, GpuBuffer var2, IndexType var3, Operation var4, GuiRendererDrawAccessor var5
   ) {
      RenderPipeline var6 = var5.fabric$pipeline();
      if (var6.usePipelineDrawModeForGui() && var6.getPrimitiveTopology() != PrimitiveTopology.QUADS) {
         AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var6.getPrimitiveTopology());
         var2 = var7.getBuffer(((StagedVertexBufferDrawAccessor)var5.fabric$Draw()).fabric$indexCount());
         var3 = var7.type();
      }

      var4.call(new Object[]{var1, var2, var3});
   }

   private void handler$zpk000$fabric_rendering_v1$mutableSpecialElementRenderers/* $VF was: handler$zpk000$fabric-rendering-v1$mutableSpecialElementRenderers */(
      GuiRenderState var1, FeatureRenderDispatcher var2, List var3, CallbackInfo var4
   ) {
      this.pictureInPictureRenderers = new IdentityHashMap<>(this.pictureInPictureRenderers);
   }

   private void handler$zpk000$fabric_rendering_v1$prePrepareSpecialElements/* $VF was: handler$zpk000$fabric-rendering-v1$prePrepareSpecialElements */(
      CallbackInfo var1
   ) {
      this.pipRendererPools.values().forEach(PictureInPictureRendererPool::newFrame);
   }

   private int getGuiScaleInvalidatingItemAtlasIfChanged() {
      int var1 = Minecraft.getInstance().gameRenderer.gameRenderState().windowRenderState.guiScale;
      if (var1 != this.cachedGuiScale) {
         this.invalidateItemAtlas();

         for (OversizedItemRenderer var3 : this.oversizedItemRenderers.values()) {
            var3.invalidateTexture();
         }

         this.cachedGuiScale = var1;
      }

      return var1;
   }

   private <T extends PictureInPictureRenderState> void preparePictureInPictureState(T var1, int var2) {
      PictureInPictureRenderer var3 = this.pictureInPictureRenderers.get(var1.getClass());
      var3 = this.localvar$zpk000$fabric_rendering_v1$substituteSpecialElementRenderer/* $VF was: localvar$zpk000$fabric-rendering-v1$substituteSpecialElementRenderer */(
         var3, var1
      );
      if (var3 != null) {
         var3.prepare(var1, this.renderState, this.featureRenderDispatcher, var2);
      }
   }

   private void clearUnusedOversizedItemRenderers() {
      Iterator var1 = this.oversizedItemRenderers.entrySet().iterator();

      while (var1.hasNext()) {
         Entry var2 = (Entry)var1.next();
         OversizedItemRenderer var3 = (OversizedItemRenderer)var2.getValue();
         if (!var3.usedOnThisFrame()) {
            var3.close();
            var1.remove();
         } else {
            var3.resetUsedOnThisFrame();
         }
      }
   }

   private boolean modifyExpressionValue$zpk000$fabric_rendering_v1$uploadPrimitivesIndividually/* $VF was: modifyExpressionValue$zpk000$fabric-rendering-v1$uploadPrimitivesIndividually */(
      boolean var1, RenderPipeline var2
   ) {
      return var1 || var2.getPrimitiveTopology().connectedPrimitives;
   }

   private void prepareItemElements() {
      Set var1 = this.renderState.getItemModelIdentities();
      if (!var1.isEmpty()) {
         int var2 = this.getGuiScaleInvalidatingItemAtlasIfChanged();
         GuiItemAtlas var3 = this.prepareItemAtlas(var1, 16 * var2);
         MutableBoolean var4 = new MutableBoolean(false);
         this.renderState.forEachItem(var3x -> {
            if (var3x.oversizedItemBounds() != null) {
               var4.setTrue();
            } else {
               TrackingItemStackRenderState var10001 = var3x.itemStackRenderState();
               new b(false);
               var4 = var4;
               var3 = var3;
               var3x = var3x;
               U0 var6 = _P.H(U0.class);
               if (var6 != null && var6.L() && var3x.itemStackRenderState().getModelIdentity().toString().contains("shield")) {
                  var3x.itemStackRenderState().setAnimated();
               }

               SlotView var4x = var3.getOrUpdate(var10001);
               if (var4x != null) {
                  this.submitBlitFromItemAtlas(var3x, var4x);
               }
            }
         });
         if (var4.booleanValue()) {
            this.renderState.forEachItem(var2x -> {
               if (var2x.oversizedItemBounds() != null) {
                  TrackingItemStackRenderState var3x = var2x.itemStackRenderState();
                  OversizedItemRenderer var4x = this.oversizedItemRenderers.computeIfAbsent(var3x.getModelIdentity(), var0 -> new OversizedItemRenderer());
                  ScreenRectangle var5 = var2x.oversizedItemBounds();
                  OversizedItemRenderState var6 = new OversizedItemRenderState(var2x, var5.left(), var5.top(), var5.right(), var5.bottom());
                  var4x.prepare(var6, this.renderState, this.featureRenderDispatcher, var2);
               }
            });
         }
      }
   }

   private GuiItemAtlas prepareItemAtlas(Set<Object> var1, int var2) {
      if (this.itemAtlas != null && this.itemAtlas.tryPrepareFor(var1)) {
         return this.itemAtlas;
      }

      int var3 = GuiItemAtlas.computeTextureSizeFor(var2, var1.size());
      if (this.itemAtlas != null && this.itemAtlas.textureSize() == var3) {
         LOGGER.warn("Too many items ({}) in UI, some will be skipped! (Reached maximum texture size {}x{})", new Object[]{var1.size(), var3, var3});
         return this.itemAtlas;
      }

      if (this.itemAtlas != null) {
         this.itemAtlas.close();
      }

      this.itemAtlas = new GuiItemAtlas(this.featureRenderDispatcher, var3, var2);
      return this.itemAtlas;
   }

   private void invalidateItemAtlas() {
      if (this.itemAtlas != null) {
         this.itemAtlas.close();
         this.itemAtlas = null;
      }
   }

   private void submitBlitFromItemAtlas(GuiItemRenderState var1, SlotView var2) {
      this.renderState
         .addBlitToCurrentLayer(
            new BlitRenderState(
               RenderPipelines.GUI_TEXTURED_PREMULTIPLIED_ALPHA,
               TextureSetup.singleTexture(var2.textureView(), RenderSystem.getSamplerCache().getRepeat(FilterMode.NEAREST)),
               var1.pose(),
               var1.x(),
               var1.y(),
               var1.x() + 16,
               var1.y() + 16,
               var2.u0(),
               var2.u1(),
               var2.v0(),
               var2.v1(),
               -1,
               var1.scissorArea(),
               null
            )
         );
   }

   private void enableScissor(ScreenRectangle var1, RenderPass var2) {
      WindowRenderState var3 = Minecraft.getInstance().gameRenderer.gameRenderState().windowRenderState;
      int var4 = var3.guiScale;
      double var5 = var1.left() * var4;
      double var7 = var1.top() * var4;
      double var9 = Math.min(var1.right() * var4, var3.width);
      double var11 = Math.min(var1.bottom() * var4, var3.height);
      var2.enableScissor((int)var5, var3.height - (int)var11, Math.max(0, (int)(var9 - var5)), Math.max(0, (int)(var11 - var7)));
   }

   private void addElementToMesh(GuiElementRenderState var1) {
      RenderPipeline var2 = var1.pipeline();
      TextureSetup var3 = var1.textureSetup();
      ScreenRectangle var4 = var1.scissorArea();
      if (this.previousDraw == null
         || var2 != this.previousPipeline
         || this.modifyExpressionValue$zpk000$fabric_rendering_v1$uploadPrimitivesIndividually/* $VF was: modifyExpressionValue$zpk000$fabric-rendering-v1$uploadPrimitivesIndividually */(
            this.scissorChanged(var4, this.previousScissorArea), var2
         )
         || !var3.equals(this.previousTextureSetup)) {
         this.previousPipeline = var2;
         this.previousTextureSetup = var3;
         this.previousScissorArea = var4;
         this.previousDraw = this.vertexBuffer.appendDraw(var2.getVertexFormatBinding(0), var2.getPrimitiveTopology());
         this.draws.add(new Draw(this.previousDraw, var2, var3, var4));
      }

      var1.buildVertices(this.vertexBuffer.getVertexBuilder(Objects.requireNonNull(this.previousDraw)));
   }

   private void executeDrawRange(Supplier<String> var1, RenderTarget var2, GpuBufferSlice var3, int var4, int var5) {
      try (RenderPass var6 = RenderSystem.getDevice()
            .createCommandEncoder()
            .createRenderPass(var1, var2.getColorTextureView(), Optional.empty(), var2.useDepth ? var2.getDepthTextureView() : null, OptionalDouble.empty())) {
         RenderSystem.bindDefaultUniforms(var6);
         var6.setUniform("DynamicTransforms", var3);

         for (int var7 = var4; var7 < var5; var7++) {
            Draw var8 = this.draws.get(var7);
            this.executeDraw(var8, var6);
         }
      }
   }

   private void preparePictureInPicture() {
      this.handler$zpk000$fabric_rendering_v1$prePrepareSpecialElements/* $VF was: handler$zpk000$fabric-rendering-v1$prePrepareSpecialElements */(null);
      int var1 = Minecraft.getInstance().gameRenderer.gameRenderState().windowRenderState.guiScale;
      this.renderState.forEachPictureInPicture(var2 -> this.preparePictureInPictureState(var2, var1));
      this.handler$zpk000$fabric_rendering_v1$postPrepareSpecialElements/* $VF was: handler$zpk000$fabric-rendering-v1$postPrepareSpecialElements */(null);
   }

   private void addElementsToMeshes(TraverseRange var1) {
      this.previousScissorArea = null;
      this.previousPipeline = null;
      this.previousTextureSetup = null;
      this.previousDraw = null;
      this.renderState.forEachElement(this::addElementToMesh, var1);
   }

   private boolean scissorChanged(ScreenRectangle var1, ScreenRectangle var2) {
      if (var1 == var2) {
         return false;
      } else {
         return var1 != null ? !var1.equals(var2) : true;
      }
   }
}
