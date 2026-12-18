package net.minecraft.client.renderer.item;

import a.Dr;
import a.RW;
import b.b;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.renderer.v1.Renderer;
import net.fabricmc.fabric.api.client.renderer.v1.mesh.MutableMesh;
import net.fabricmc.fabric.api.client.renderer.v1.mesh.QuadEmitter;
import net.fabricmc.fabric.api.client.renderer.v1.render.FabricLayerRenderState;
import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderState;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.fabricmc.fabric.impl.client.renderer.LayerRenderStateExtension;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState.FoilType;
import net.minecraft.client.renderer.special.ShieldSpecialRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.sprite.Material.Baked;
import net.minecraft.world.item.ItemDisplayContext;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class ItemStackRenderState$LayerRenderState implements FabricLayerRenderState, FabricRenderState, LayerRenderStateExtension {
   private static final Vector3fc[] NO_EXTENTS = new Vector3fc[0];
   public static final Supplier<Vector3fc[]> NO_EXTENTS_SUPPLIER = () -> NO_EXTENTS;
   public static final int[] EMPTY_TINTS = new int[0];
   private final List<BakedQuad> quads;
   private boolean usesBlockLight;
   private Baked particleMaterial;
   private ItemTransform itemTransform;
   private final Matrix4f localTransform;
   private FoilType foilType;
   private IntList tintLayers;
   private SpecialModelRenderer<Object> specialRenderer;
   private Object argumentForSpecialRendering;
   private Supplier<Vector3fc[]> extents;
   private MutableMesh mutableMesh;
   private Map renderStateData;

   public ItemStackRenderState$LayerRenderState(ItemStackRenderState var1) {
      Objects.requireNonNull(var1);
      this.this$0 = var1;
      super();
      this.quads = new ArrayList<>();
      this.itemTransform = ItemTransform.NO_TRANSFORM;
      this.localTransform = new Matrix4f();
      this.foilType = FoilType.NONE;
      this.extents = NO_EXTENTS_SUPPLIER;
   }

   public void clear() {
      this.quads.clear();
      this.foilType = FoilType.NONE;
      this.specialRenderer = null;
      this.argumentForSpecialRendering = null;
      if (this.tintLayers != null) {
         this.tintLayers.clear();
      }

      this.usesBlockLight = false;
      this.particleMaterial = null;
      this.itemTransform = ItemTransform.NO_TRANSFORM;
      this.localTransform.identity();
      this.extents = NO_EXTENTS_SUPPLIER;
      this.handler$zof001$fabric_renderer_api_v1$onReturnClear/* $VF was: handler$zof001$fabric-renderer-api-v1$onReturnClear */(null);
      this.handler$ban002$fabric_rendering_v1$clearExtraRenderData/* $VF was: handler$ban002$fabric-rendering-v1$clearExtraRenderData */(null);
   }

   public Object getData(RenderStateDataKey var1) {
      return this.renderStateData == null ? null : this.renderStateData.get(var1);
   }

   private void submit(PoseStack var1, SubmitNodeCollector var2, int var3, int var4, int var5) {
      var1.pushPose();
      this.applyTransform(var1.last());
      if (this.specialRenderer != null) {
         SpecialModelRenderer var10000 = this.specialRenderer;
         Object var10001 = this.argumentForSpecialRendering;
         boolean var10006 = this.foilType != FoilType.NONE;
         new b(false);
         var1 = var1;
         var2 = var2;
         if (this.specialRenderer instanceof ShieldSpecialRenderer) {
            ItemDisplayContext var17 = this.this$0.displayContext;
            RW.o(var17);
            Dr.u(this, true);
         }

         var10000.submit(var10001, var1, var2, var3, var4, var10006, var5);
         new b(false);
         var1 = var1;
         var2 = var2;
         if (Dr.Y(this)) {
            Dr.u(this, false);
            RW.k();
         }
      } else {
         int[] var6 = this.tintLayers != null ? this.tintLayers.toArray(EMPTY_TINTS) : EMPTY_TINTS;
         FoilType var15 = this.foilType;
         List var14 = this.quads;
         int[] var13 = var6;
         int var12 = var5;
         int var11 = var4;
         int var10 = var3;
         ItemDisplayContext var9 = this.this$0.displayContext;
         PoseStack var8 = var1;
         SubmitNodeCollector var7 = var2;
         this.redirect$zof000$fabric_renderer_api_v1$submitItemProxy/* $VF was: redirect$zof000$fabric-renderer-api-v1$submitItemProxy */(
            var7, var8, var9, var10, var11, var12, var13, var14, var15
         );
      }

      var1.popPose();
   }

   public QuadEmitter emitter() {
      if (this.mutableMesh == null) {
         this.mutableMesh = Renderer.get().mutableMesh();
      }

      return this.mutableMesh.emitter();
   }

   public void setData(RenderStateDataKey var1, Object var2) {
      if (this.renderStateData == null) {
         this.renderStateData = new Reference2ObjectOpenHashMap();
      }

      this.renderStateData.put(var1, var2);
   }

   public IntList tintLayers() {
      if (this.tintLayers == null) {
         this.tintLayers = new IntArrayList();
      }

      return this.tintLayers;
   }

   public void setExtents(Supplier<Vector3fc[]> var1) {
      this.extents = var1;
   }

   public void setItemTransform(ItemTransform var1) {
      this.itemTransform = var1;
   }

   public void setFoilType(FoilType var1) {
      this.foilType = var1;
   }

   public void setLocalTransform(Matrix4fc var1) {
      this.localTransform.set(var1);
   }

   public List<BakedQuad> prepareQuadList() {
      return this.quads;
   }

   public <T> void setupSpecialModel(SpecialModelRenderer<T> var1, T var2) {
      this.specialRenderer = eraseSpecialRenderer(var1);
      this.argumentForSpecialRendering = var2;
   }

   public Object getDataOrDefault(RenderStateDataKey var1, Object var2) {
      return this.renderStateData == null ? var2 : this.renderStateData.getOrDefault(var1, var2);
   }

   public void clearExtraData() {
      if (this.renderStateData != null) {
         this.renderStateData.clear();
      }
   }

   private void applyTransform(Pose var1) {
      this.itemTransform.apply(this.this$0.displayContext.leftHand(), var1);
      var1.mulPose(this.localTransform);
   }

   public MutableMesh fabric_getMutableMesh() {
      return this.mutableMesh;
   }

   public void setUsesBlockLight(boolean var1) {
      this.usesBlockLight = var1;
   }

   private static SpecialModelRenderer<Object> eraseSpecialRenderer(SpecialModelRenderer<?> var0) {
      return var0;
   }

   public void setParticleMaterial(Baked var1) {
      this.particleMaterial = var1;
   }

   private void redirect$zof000$fabric_renderer_api_v1$submitItemProxy/* $VF was: redirect$zof000$fabric-renderer-api-v1$submitItemProxy */(
      SubmitNodeCollector var1, PoseStack var2, ItemDisplayContext var3, int var4, int var5, int var6, int[] var7, List var8, FoilType var9
   ) {
      if (this.mutableMesh != null && this.mutableMesh.size() > 0) {
         var1.submitItem(var2, var3, var4, var5, var6, var7, var8, this.mutableMesh, var9);
      } else {
         var1.submitItem(var2, var3, var4, var5, var6, var7, var8, var9);
      }
   }

   private void handler$zof001$fabric_renderer_api_v1$onReturnClear/* $VF was: handler$zof001$fabric-renderer-api-v1$onReturnClear */(CallbackInfo var1) {
      if (this.mutableMesh != null) {
         this.mutableMesh.clear();
      }
   }

   private void handler$ban002$fabric_rendering_v1$clearExtraRenderData/* $VF was: handler$ban002$fabric-rendering-v1$clearExtraRenderData */(CallbackInfo var1) {
      this.clearExtraData();
   }
}
