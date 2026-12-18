package net.minecraft.client.renderer.feature;

import a.F0;
import a.WO;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import net.caffeinemc.mods.sodium.client.render.frapi.render.ExtendedBlockModelFeatureRenderer;
import net.caffeinemc.mods.sodium.client.render.frapi.render.ExtendedItemFeatureRenderer;
import net.fabricmc.fabric.api.client.renderer.v1.render.submit.ExtendedBlockModelSubmit;
import net.fabricmc.fabric.api.client.renderer.v1.render.submit.ExtendedItemSubmit;
import net.fabricmc.fabric.impl.client.rendering.FeatureRendererRegistryImpl;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher.PhaseSubmitGrouper;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher.PreparedGroup;
import net.minecraft.client.renderer.feature.phase.FeatureRenderPhase;
import net.minecraft.client.renderer.feature.phase.SimpleFeatureRenderPhase;
import net.minecraft.client.renderer.feature.phase.TranslucentFeatureRenderPhase;
import net.minecraft.client.renderer.feature.submit.SubmitNode;
import net.minecraft.client.renderer.state.GameRenderState;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.sprite.AtlasManager;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class FeatureRenderDispatcher implements AutoCloseable {
   private final ModelManager modelManager;
   private final AtlasManager atlasManager;
   private final Font font;
   private final GameRenderState gameRenderState;
   private final StagedVertexBuffer stagedVertexBuffer;
   private final FeatureRendererMap featureRenderers = new FeatureRendererMap();
   private final FeatureRenderDispatcher.PreparedFrame preparedFrame = new FeatureRenderDispatcher.PreparedFrame();

   public FeatureRenderDispatcher(RenderBuffers var1, ModelManager var2, AtlasManager var3, Font var4, GameRenderState var5) {
      this.modelManager = var2;
      this.atlasManager = var3;
      this.font = var4;
      this.gameRenderState = var5;
      this.stagedVertexBuffer = var1.stagedVertexBuffer();
      this.featureRenderers.put(ShadowFeatureRenderer.TYPE, new ShadowFeatureRenderer());
      this.featureRenderers.put(FlameFeatureRenderer.TYPE, new FlameFeatureRenderer());
      this.featureRenderers.put(ModelFeatureRenderer.TYPE, new ModelFeatureRenderer());
      this.featureRenderers.put(NameTagFeatureRenderer.TYPE, new NameTagFeatureRenderer());
      this.featureRenderers.put(TextFeatureRenderer.TYPE, new TextFeatureRenderer());
      this.featureRenderers.put(LeashFeatureRenderer.TYPE, new LeashFeatureRenderer());
      this.featureRenderers.put(ItemFeatureRenderer.TYPE, new ItemFeatureRenderer());
      this.featureRenderers.put(CustomFeatureRenderer.TYPE, new CustomFeatureRenderer());
      this.featureRenderers.put(BlockModelFeatureRenderer.TYPE, new BlockModelFeatureRenderer());
      this.featureRenderers.put(MovingBlockFeatureRenderer.TYPE, new MovingBlockFeatureRenderer());
      this.featureRenderers.put(QuadParticleFeatureRenderer.TYPE, new QuadParticleFeatureRenderer());
      this.featureRenderers.put(ShapeOutlineFeatureRenderer.TYPE, new ShapeOutlineFeatureRenderer());
      this.featureRenderers.put(GizmoFeatureRenderer.TYPE, new GizmoFeatureRenderer());
      this.handler$zpg000$fabric_rendering_v1$registerExtendedFeatureRenderers/* $VF was: handler$zpg000$fabric-rendering-v1$registerExtendedFeatureRenderers */(
         null
      );
      this.handler$bhm001$sodium$registerExtendedFeatureRenderers(null);
   }

   @Override
   public void close() {
      this.featureRenderers.close();
   }

   private void handler$bhm001$sodium$registerExtendedFeatureRenderers(CallbackInfo var1) {
      this.featureRenderers.put(ExtendedBlockModelSubmit.TYPE, new ExtendedBlockModelFeatureRenderer());
      this.featureRenderers.put(ExtendedItemSubmit.TYPE, new ExtendedItemFeatureRenderer());
   }

   public void renderAllFeatures(SubmitNodeStorage var1) {
      try (FeatureRenderDispatcher.PreparedFrame var2 = this.prepareFrame(var1)) {
         var2.executeSolid();
         var2.executeTranslucent();
         var2.executeTranslucentAfterTerrain();
         var2.executeAlwaysOnTop();
      }
   }

   private void handler$zpg000$fabric_rendering_v1$registerExtendedFeatureRenderers/* $VF was: handler$zpg000$fabric-rendering-v1$registerExtendedFeatureRenderers */(
      CallbackInfo var1
   ) {
      FeatureRendererRegistryImpl.registerRenderers(this.featureRenderers);
   }

   public FeatureRenderDispatcher.PreparedFrame prepareFrame(SubmitNodeStorage var1) {
      Minecraft var2 = Minecraft.getInstance();
      FeatureFrameContext var10001 = new FeatureFrameContext(
         this.gameRenderState.optionsRenderState,
         this.font,
         this.modelManager.getBlockStateModelSet(),
         var2.getBlockColors(),
         var2.getTextureManager(),
         this.atlasManager,
         var2.gameRenderer.lightmap(),
         this.stagedVertexBuffer
      );
      Object var6 = null;
      SubmitNodeStorage var5 = var1;
      FeatureFrameContext var4 = var10001;
      FeatureRenderDispatcher var3 = this;
      FeatureRenderDispatcher.PreparedFrame var7 = this.preparedFrame;
      boolean var8 = var7.context != null;

      try {
         Object[] var10 = new Object[]{var3, var4, var5};
         return ((FeatureRenderDispatcher)var10[0]).prepareFrameWithContext((FeatureFrameContext)var10[1], (SubmitNodeStorage)var10[2]);
      } catch (Throwable var11) {
         WO.T(this.preparedFrame, var8, var7.context != null, var11);
         throw var11;
      }
   }

   private FeatureRenderDispatcher.PreparedFrame prepareFrameWithContext(FeatureFrameContext var1, SubmitNodeStorage var2) {
      FeatureRenderDispatcher.PreparedFrame var3 = this.preparedFrame.begin(var1, var2);
      ProfilerFiller var4 = Profiler.get();
      var4.push("sort");
      var2.drainPhases(var1x -> var1x.sortInto(new PhaseSubmitGrouper(var3, var1x)));
      var4.popPush("beginPrepare");

      for (FeatureRenderer var6 : this.featureRenderers.values()) {
         var6.beginPrepare(var1);
      }

      var4.popPush("prepare");

      for (Entry var11 : var3.groupsByFeature.entrySet()) {
         var4.push(((FeatureRendererType)var11.getKey()).toString());

         for (PreparedGroup var8 : (List)var11.getValue()) {
            var8.prepare(var1, this.featureRenderers, var3.allSubmits);
         }

         var4.pop();
      }

      var4.popPush("finishPrepare");

      for (FeatureRenderer var12 : this.featureRenderers.values()) {
         var12.finishPrepare(var1);
      }

      var4.popPush("uploadSharedVertexBuffer");
      this.stagedVertexBuffer.upload();
      var4.pop();
      return var3;
   }

   public class PreparedFrame implements AutoCloseable {
      public FeatureFrameContext context;
      private SubmitNodeStorage submitNodeStorage;
      private final List<SubmitNode> allSubmits = new ArrayList<>();
      private final Map<FeatureRenderPhase<?>, List<PreparedGroup<?>>> groupsByPhase = new IdentityHashMap<>();
      private final Map<FeatureRendererType<?>, List<PreparedGroup<?>>> groupsByFeature = new IdentityHashMap<>();

      private FeatureRenderDispatcher.PreparedFrame begin(FeatureFrameContext var1, SubmitNodeStorage var2) {
         if (this.context != null) {
            throw new IllegalStateException("PreparedFrame already in use");
         }

         this.context = var1;
         this.submitNodeStorage = var2;
         return this;
      }

      @Override
      public void close() {
         FeatureFrameContext var1 = Objects.requireNonNull(this.context, "Frame not in use");
         this.context = null;
         this.submitNodeStorage = null;

         for (FeatureRenderer var3 : FeatureRenderDispatcher.this.featureRenderers.values()) {
            var3.finishExecute(var1);
         }

         FeatureRenderDispatcher.this.stagedVertexBuffer.endDraw();
         this.allSubmits.clear();
         clearGroups(this.groupsByPhase.values());
         clearGroups(this.groupsByFeature.values());
      }

      public void executeTranslucentAfterTerrain() {
         FeatureFrameContext var1 = Objects.requireNonNull(this.context);
         SubmitNodeStorage var2 = Objects.requireNonNull(this.submitNodeStorage);
         ObjectIterator var3 = var2.getSubmitsPerOrder().values().iterator();

         while (var3.hasNext()) {
            SubmitNodeCollection var4 = (SubmitNodeCollection)var3.next();
            Object var8 = null;
            FeatureFrameContext var7 = var1;
            SimpleFeatureRenderPhase var6 = var4.afterTerrain;
            FeatureRenderDispatcher.PreparedFrame var5 = this;
            F0.r();

            try {
               Object[] var10 = new Object[]{var5, var6, var7};
               ((FeatureRenderDispatcher.PreparedFrame)var10[0]).executePhase((FeatureRenderPhase<?>)var10[1], (FeatureFrameContext)var10[2]);
               Object var10000 = null;
            } finally {
               F0.b();
            }
         }
      }

      private static void clearGroups(Collection<List<PreparedGroup<?>>> var0) {
         var0.removeIf(var0x -> {
            if (var0x.isEmpty()) {
               return true;
            }

            var0x.clear();
            return false;
         });
      }

      public void executeOutline() {
         FeatureFrameContext var1 = Objects.requireNonNull(this.context);
         SubmitNodeStorage var2 = Objects.requireNonNull(this.submitNodeStorage);
         ObjectIterator var3 = var2.getSubmitsPerOrder().values().iterator();

         while (var3.hasNext()) {
            SubmitNodeCollection var4 = (SubmitNodeCollection)var3.next();
            Object var8 = null;
            FeatureFrameContext var7 = var1;
            SimpleFeatureRenderPhase var6 = var4.outline;
            FeatureRenderDispatcher.PreparedFrame var5 = this;
            F0.r();

            try {
               Object[] var10 = new Object[]{var5, var6, var7};
               ((FeatureRenderDispatcher.PreparedFrame)var10[0]).executePhase((FeatureRenderPhase<?>)var10[1], (FeatureFrameContext)var10[2]);
               Object var10000 = null;
            } finally {
               F0.b();
            }
         }
      }

      public void executeTranslucent() {
         FeatureFrameContext var1 = Objects.requireNonNull(this.context);
         SubmitNodeStorage var2 = Objects.requireNonNull(this.submitNodeStorage);
         ObjectIterator var3 = var2.getSubmitsPerOrder().values().iterator();

         while (var3.hasNext()) {
            SubmitNodeCollection var4 = (SubmitNodeCollection)var3.next();
            Object var68 = null;
            FeatureFrameContext var67 = var1;
            SimpleFeatureRenderPhase var66 = var4.shadows;
            FeatureRenderDispatcher.PreparedFrame var65 = this;
            F0.r();

            try {
               Object[] var70 = new Object[]{var65, var66, var67};
               ((FeatureRenderDispatcher.PreparedFrame)var70[0]).executePhase((FeatureRenderPhase<?>)var70[1], (FeatureFrameContext)var70[2]);
               Object var10000 = null;
            } finally {
               F0.b();
            }

            Object var62 = null;
            FeatureFrameContext var61 = var1;
            TranslucentFeatureRenderPhase var60 = var4.translucentModels;
            FeatureRenderDispatcher.PreparedFrame var59 = this;
            F0.r();

            try {
               Object[] var64 = new Object[]{var59, var60, var61};
               ((FeatureRenderDispatcher.PreparedFrame)var64[0]).executePhase((FeatureRenderPhase<?>)var64[1], (FeatureFrameContext)var64[2]);
               Object var207 = null;
            } finally {
               F0.b();
            }

            Object var56 = null;
            FeatureFrameContext var55 = var1;
            TranslucentFeatureRenderPhase var54 = var4.seeThroughNameTags;
            FeatureRenderDispatcher.PreparedFrame var53 = this;
            F0.r();

            try {
               Object[] var58 = new Object[]{var53, var54, var55};
               ((FeatureRenderDispatcher.PreparedFrame)var58[0]).executePhase((FeatureRenderPhase<?>)var58[1], (FeatureFrameContext)var58[2]);
               Object var208 = null;
            } finally {
               F0.b();
            }

            Object var50 = null;
            FeatureFrameContext var49 = var1;
            SimpleFeatureRenderPhase var48 = var4.nameTags;
            FeatureRenderDispatcher.PreparedFrame var47 = this;
            F0.r();

            try {
               Object[] var52 = new Object[]{var47, var48, var49};
               ((FeatureRenderDispatcher.PreparedFrame)var52[0]).executePhase((FeatureRenderPhase<?>)var52[1], (FeatureFrameContext)var52[2]);
               Object var209 = null;
            } finally {
               F0.b();
            }

            Object var44 = null;
            FeatureFrameContext var43 = var1;
            SimpleFeatureRenderPhase var42 = var4.texts;
            FeatureRenderDispatcher.PreparedFrame var41 = this;
            F0.r();

            try {
               Object[] var46 = new Object[]{var41, var42, var43};
               ((FeatureRenderDispatcher.PreparedFrame)var46[0]).executePhase((FeatureRenderPhase<?>)var46[1], (FeatureFrameContext)var46[2]);
               Object var210 = null;
            } finally {
               F0.b();
            }

            Object var38 = null;
            FeatureFrameContext var37 = var1;
            SimpleFeatureRenderPhase var36 = var4.translucentCustomGeometry;
            FeatureRenderDispatcher.PreparedFrame var35 = this;
            F0.r();

            try {
               Object[] var40 = new Object[]{var35, var36, var37};
               ((FeatureRenderDispatcher.PreparedFrame)var40[0]).executePhase((FeatureRenderPhase<?>)var40[1], (FeatureFrameContext)var40[2]);
               Object var211 = null;
            } finally {
               F0.b();
            }
         }

         var3 = var2.getSubmitsPerOrder().values().iterator();

         while (var3.hasNext()) {
            SubmitNodeCollection var205 = (SubmitNodeCollection)var3.next();
            Object var32 = null;
            FeatureFrameContext var31 = var1;
            SimpleFeatureRenderPhase var30 = var205.shapeOutlines;
            FeatureRenderDispatcher.PreparedFrame var29 = this;
            F0.r();

            try {
               Object[] var34 = new Object[]{var29, var30, var31};
               ((FeatureRenderDispatcher.PreparedFrame)var34[0]).executePhase((FeatureRenderPhase<?>)var34[1], (FeatureFrameContext)var34[2]);
               Object var212 = null;
            } finally {
               F0.b();
            }

            Object var26 = null;
            FeatureFrameContext var25 = var1;
            SimpleFeatureRenderPhase var24 = var205.gizmos;
            FeatureRenderDispatcher.PreparedFrame var23 = this;
            F0.r();

            try {
               Object[] var28 = new Object[]{var23, var24, var25};
               ((FeatureRenderDispatcher.PreparedFrame)var28[0]).executePhase((FeatureRenderPhase<?>)var28[1], (FeatureFrameContext)var28[2]);
               Object var213 = null;
            } finally {
               F0.b();
            }
         }

         var3 = var2.getSubmitsPerOrder().values().iterator();

         while (var3.hasNext()) {
            SubmitNodeCollection var206 = (SubmitNodeCollection)var3.next();
            Object var20 = null;
            FeatureFrameContext var19 = var1;
            TranslucentFeatureRenderPhase var18 = var206.translucentBlocksAndItems;
            FeatureRenderDispatcher.PreparedFrame var17 = this;
            F0.r();

            try {
               Object[] var22 = new Object[]{var17, var18, var19};
               ((FeatureRenderDispatcher.PreparedFrame)var22[0]).executePhase((FeatureRenderPhase<?>)var22[1], (FeatureFrameContext)var22[2]);
               Object var214 = null;
            } finally {
               F0.b();
            }

            Object var14 = null;
            FeatureFrameContext var13 = var1;
            SimpleFeatureRenderPhase var12 = var206.breakingOverlay;
            FeatureRenderDispatcher.PreparedFrame var11 = this;
            F0.r();

            try {
               Object[] var16 = new Object[]{var11, var12, var13};
               ((FeatureRenderDispatcher.PreparedFrame)var16[0]).executePhase((FeatureRenderPhase<?>)var16[1], (FeatureFrameContext)var16[2]);
               Object var215 = null;
            } finally {
               F0.b();
            }

            Object var8 = null;
            FeatureFrameContext var7 = var1;
            SimpleFeatureRenderPhase var6 = var206.waterMask;
            FeatureRenderDispatcher.PreparedFrame var5 = this;
            F0.r();

            try {
               Object[] var10 = new Object[]{var5, var6, var7};
               ((FeatureRenderDispatcher.PreparedFrame)var10[0]).executePhase((FeatureRenderPhase<?>)var10[1], (FeatureFrameContext)var10[2]);
               Object var216 = null;
            } finally {
               F0.b();
            }
         }
      }

      public boolean hasAnyOutline() {
         SubmitNodeStorage var1 = Objects.requireNonNull(this.submitNodeStorage);
         ObjectIterator var2 = var1.getSubmitsPerOrder().values().iterator();

         while (var2.hasNext()) {
            SubmitNodeCollection var3 = (SubmitNodeCollection)var2.next();
            if (!this.groupsByPhase.getOrDefault(var3.outline, List.of()).isEmpty()) {
               return true;
            }
         }

         return false;
      }

      public void executeSolid() {
         FeatureFrameContext var1 = Objects.requireNonNull(this.context);
         SubmitNodeStorage var2 = Objects.requireNonNull(this.submitNodeStorage);
         ObjectIterator var3 = var2.getSubmitsPerOrder().values().iterator();

         while (var3.hasNext()) {
            SubmitNodeCollection var4 = (SubmitNodeCollection)var3.next();
            Object var8 = null;
            FeatureFrameContext var7 = var1;
            SimpleFeatureRenderPhase var6 = var4.solid;
            FeatureRenderDispatcher.PreparedFrame var5 = this;
            F0.r();

            try {
               Object[] var10 = new Object[]{var5, var6, var7};
               ((FeatureRenderDispatcher.PreparedFrame)var10[0]).executePhase((FeatureRenderPhase<?>)var10[1], (FeatureFrameContext)var10[2]);
               Object var10000 = null;
            } finally {
               F0.b();
            }
         }
      }

      private void executePhase(FeatureRenderPhase<?> var1, FeatureFrameContext var2) {
         ProfilerFiller var3 = Profiler.get();

         for (PreparedGroup var5 : this.groupsByPhase.getOrDefault(var1, List.of())) {
            var3.push(var5.featureType.toString());
            var5.execute(var2, FeatureRenderDispatcher.this.featureRenderers, this.allSubmits);
            var3.pop();
         }
      }

      public boolean hasAnyAlwaysOnTop() {
         SubmitNodeStorage var1 = Objects.requireNonNull(this.submitNodeStorage);
         ObjectIterator var2 = var1.getSubmitsPerOrder().values().iterator();

         while (var2.hasNext()) {
            SubmitNodeCollection var3 = (SubmitNodeCollection)var2.next();
            if (!this.groupsByPhase.getOrDefault(var3.alwaysOnTop, List.of()).isEmpty()) {
               return true;
            }
         }

         return false;
      }

      public void executeAlwaysOnTop() {
         FeatureFrameContext var1 = Objects.requireNonNull(this.context);
         SubmitNodeStorage var2 = Objects.requireNonNull(this.submitNodeStorage);
         ObjectIterator var3 = var2.getSubmitsPerOrder().values().iterator();

         while (var3.hasNext()) {
            SubmitNodeCollection var4 = (SubmitNodeCollection)var3.next();
            Object var8 = null;
            FeatureFrameContext var7 = var1;
            SimpleFeatureRenderPhase var6 = var4.alwaysOnTop;
            FeatureRenderDispatcher.PreparedFrame var5 = this;
            F0.r();

            try {
               Object[] var10 = new Object[]{var5, var6, var7};
               ((FeatureRenderDispatcher.PreparedFrame)var10[0]).executePhase((FeatureRenderPhase<?>)var10[1], (FeatureFrameContext)var10[2]);
               Object var10000 = null;
            } finally {
               F0.b();
            }
         }
      }
   }
}
