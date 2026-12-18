package net.minecraft.client.renderer.blockentity;

import a.CJo;
import a.FJ;
import a.UZ;
import a.V3;
import a.YB;
import a._P;
import b.b;
import com.google.common.collect.ImmutableMap;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.resource.v1.reloader.ResourceReloaderKeys.Client;
import net.fabricmc.fabric.impl.resource.FabricResourceReloader;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.font.FontManager;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.renderer.CloudRenderer;
import net.minecraft.client.renderer.PlayerSkinRenderCache;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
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
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.phys.Vec3;

public class BlockEntityRenderDispatcher implements ResourceManagerReloadListener, FabricResourceReloader {
   private Map<BlockEntityType<?>, BlockEntityRenderer<?, ?>> renderers = ImmutableMap.of();
   private final Font font;
   private final Supplier<EntityModelSet> entityModelSet;
   private Vec3 cameraPos;
   private final BlockModelResolver blockModelResolver;
   private final ItemModelResolver itemModelResolver;
   private final EntityRenderDispatcher entityRenderer;
   private final SpriteGetter sprites;
   private final PlayerSkinRenderCache playerSkinRenderCache;
   private Identifier fabric$id;

   public BlockEntityRenderDispatcher(
      Font var1,
      Supplier<EntityModelSet> var2,
      BlockModelResolver var3,
      ItemModelResolver var4,
      EntityRenderDispatcher var5,
      SpriteGetter var6,
      PlayerSkinRenderCache var7
   ) {
      this.blockModelResolver = var3;
      this.itemModelResolver = var4;
      this.entityRenderer = var5;
      this.font = var1;
      this.entityModelSet = var2;
      this.sprites = var6;
      this.playerSkinRenderCache = var7;
   }

   public void prepare(Vec3 var1) {
      this.cameraPos = var1;
   }

   public <S extends BlockEntityRenderState> void submit(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4) {
      b var18 = new b(true);
      var1 = var1;
      var2 = var2;
      var3 = var3;
      var4 = var4;
      YB var19 = new YB(FJ.I(V3.p.level.getBlockState(var1.blockPos)));
      var19.R();
      if (var19.w()) {
         var18.c(true);
      }

      if (!var18.a()) {
         BlockEntityRenderer var5 = this.getRenderer(var1);
         if (var5 != null) {
            try {
               Object var14 = null;
               CameraRenderState var13 = var4;
               SubmitNodeCollector var12 = var3;
               PoseStack var11 = var2;
               BlockEntityRenderState var10 = var1;
               BlockEntityRenderer var9 = var5;
               UZ var15 = _P.H(UZ.class);
               if (var15 != null && var15.L()) {
                  float var16 = var15.V(FJ.I(V3.p.level.getBlockState(var10.blockPos)));
                  if (var16 < 1.0F) {
                     var12 = new CJo(var12, var16);
                  }
               }

               Object[] var17 = new Object[]{var9, var10, var11, var12, var13};
               ((BlockEntityRenderer)var17[0]).submit((S)var17[1], (PoseStack)var17[2], (SubmitNodeCollector)var17[3], (CameraRenderState)var17[4]);
               Object var10000 = null;
            } catch (Throwable var20) {
               CrashReport var7 = CrashReport.forThrowable(var20, "Rendering Block Entity");
               CrashReportCategory var8 = var7.addCategory("Block Entity Details");
               var1.fillCrashReportCategory(var8);
               throw new ReportedException(var7);
            }
         }
      }
   }

   public void onResourceManagerReload(ResourceManager var1) {
      Context var2 = new Context(
         this,
         this.blockModelResolver,
         this.itemModelResolver,
         this.entityRenderer,
         this.entityModelSet.get(),
         this.font,
         this.sprites,
         this.playerSkinRenderCache
      );
      this.renderers = BlockEntityRenderers.createEntityRenderers(var2);
   }

   public <E extends BlockEntity, S extends BlockEntityRenderState> S tryExtractRenderState(E var1, float var2, CrumblingOverlay var3, boolean var4) {
      BlockEntityRenderer var5 = this.getRenderer(var1);
      if (var5 == null) {
         return null;
      }

      if (!var1.hasLevel() || !var1.getType().isValid(var1.getBlockState())) {
         return null;
      }

      if (var4 != var5.shouldRenderOffScreen()) {
         return null;
      }

      if (!var5.shouldRender(var1, this.cameraPos)) {
         return null;
      }

      Vec3 var6 = this.cameraPos;
      BlockEntityRenderState var7 = var5.createRenderState();
      var5.extractRenderState(var1, var7, var2, var6, var3);
      return (S)var7;
   }

   public <E extends BlockEntity, S extends BlockEntityRenderState> BlockEntityRenderer<E, S> getRenderer(S var1) {
      return (BlockEntityRenderer<E, S>)this.renderers.get(var1.blockEntityType);
   }

   public <E extends BlockEntity, S extends BlockEntityRenderState> BlockEntityRenderer<E, S> getRenderer(E var1) {
      return (BlockEntityRenderer<E, S>)this.renderers.get(var1.getType());
   }

   public Identifier fabric$getId() {
      if (this.fabric$id == null) {
         BlockEntityRenderDispatcher var1 = this;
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
}
