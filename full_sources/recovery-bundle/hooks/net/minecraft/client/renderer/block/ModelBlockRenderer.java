package net.minecraft.client.renderer.block;

import a.Li;
import com.mojang.blaze3d.vertex.QuadInstance;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import net.caffeinemc.mods.sodium.api.texture.SpriteUtil;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockTintsFactory;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class ModelBlockRenderer {
   private static final Direction[] DIRECTIONS = Direction.values();
   private final BlockModelLighter lighter;
   private final boolean ambientOcclusion;
   private final boolean cull;
   private final BlockColors blockColors;
   private final RandomSource random = RandomSource.createThreadLocalInstance(0L);
   private final List<BlockStateModelPart> parts = new ObjectArrayList();
   private final MutableBlockPos scratchPos = new MutableBlockPos();
   private final QuadInstance quadInstance = new QuadInstance();
   private int tintCacheIndex = -1;
   private int tintCacheValue;
   private boolean tintSourcesInitialized;
   private final List<BlockTintSource> tintSources = new ObjectArrayList();
   private final IntList computedTintValues = new IntArrayList();

   public ModelBlockRenderer(boolean var1, boolean var2, BlockColors var3) {
      this.lighter = new BlockModelLighter();
      this.ambientOcclusion = var1;
      this.cull = var2;
      this.blockColors = var3;
   }

   private boolean shouldRenderFace(BlockAndTintGetter var1, BlockState var2, Direction var3, BlockPos var4) {
      if (!this.cull) {
         return true;
      }

      BlockState var5 = var1.getBlockState(var4);
      return Block.shouldRenderFace(var2, var5, var3);
   }

   public static boolean forceOpaque(boolean var0, BlockState var1) {
      boolean var2 = !var0 && var1.getBlock() instanceof LeavesBlock;
      return Li.k(var2, var1);
   }

   public void tesselateBlock(
      BlockQuadOutput var1, float var2, float var3, float var4, BlockAndTintGetter var5, BlockPos var6, BlockState var7, BlockStateModel var8, long var9
   ) {
      this.random.setSeed(var9);
      var8.collectParts(this.random, this.parts);
      if (!this.parts.isEmpty()) {
         try {
            Vec3 var11 = var7.getOffset(var6);
            if (this.ambientOcclusion && var7.getLightEmission() == 0 && this.parts.getFirst().useAmbientOcclusion()) {
               this.tesselateAmbientOcclusion(var1, var2 + (float)var11.x, var3 + (float)var11.y, var4 + (float)var11.z, this.parts, var5, var7, var6);
            } else {
               this.tesselateFlat(var1, var2 + (float)var11.x, var3 + (float)var11.y, var4 + (float)var11.z, this.parts, var5, var7, var6);
            }
         } finally {
            this.parts.clear();
            this.resetTintCache();
         }
      }
   }

   private void handler$bhd000$sodium$preRenderQuad(
      BlockQuadOutput var1, float var2, float var3, float var4, BlockAndTintGetter var5, BlockState var6, BlockPos var7, BakedQuad var8, CallbackInfo var9
   ) {
      if (var8.materialInfo().sprite() != null) {
         SpriteUtil.INSTANCE.markSpriteActive(var8.materialInfo().sprite());
      }
   }

   private void tesselateAmbientOcclusion(
      BlockQuadOutput var1, float var2, float var3, float var4, List<BlockStateModelPart> var5, BlockAndTintGetter var6, BlockState var7, BlockPos var8
   ) {
      int var9 = 0;
      int var10 = 0;

      for (BlockStateModelPart var12 : var5) {
         for (Direction var16 : DIRECTIONS) {
            int var17 = 1 << var16.ordinal();
            boolean var18 = (var9 & var17) != 0;
            boolean var19 = (var10 & var17) != 0;
            if (!var18 || var19) {
               List var20 = var12.getQuads(var16);
               if (!var20.isEmpty()) {
                  if (!var18) {
                     var19 = this.shouldRenderFace(var6, var7, var16, this.scratchPos.setWithOffset(var8, var16));
                     var9 |= var17;
                     if (var19) {
                        var10 |= var17;
                     }
                  }

                  if (var19) {
                     for (BakedQuad var22 : var20) {
                        this.lighter.prepareQuadAmbientOcclusion(var6, var7, var8, var22, this.quadInstance);
                        this.putQuadWithTint(var1, var2, var3, var4, var6, var7, var8, var22);
                     }
                  }
               }
            }
         }

         for (BakedQuad var25 : var12.getQuads(null)) {
            this.lighter.prepareQuadAmbientOcclusion(var6, var7, var8, var25, this.quadInstance);
            this.putQuadWithTint(var1, var2, var3, var4, var6, var7, var8, var25);
         }
      }
   }

   private void tesselateFlat(
      BlockQuadOutput var1, float var2, float var3, float var4, List<BlockStateModelPart> var5, BlockAndTintGetter var6, BlockState var7, BlockPos var8
   ) {
      int var9 = 0;
      int var10 = 0;

      for (BlockStateModelPart var12 : var5) {
         for (Direction var16 : DIRECTIONS) {
            int var17 = 1 << var16.ordinal();
            boolean var18 = (var9 & var17) != 0;
            boolean var19 = (var10 & var17) != 0;
            if (!var18 || var19) {
               List var20 = var12.getQuads(var16);
               if (!var20.isEmpty()) {
                  MutableBlockPos var21 = this.scratchPos.setWithOffset(var8, var16);
                  if (!var18) {
                     var19 = this.shouldRenderFace(var6, var7, var16, var21);
                     var9 |= var17;
                     if (var19) {
                        var10 |= var17;
                     }
                  }

                  if (var19) {
                     int var22 = this.lighter.getLightCoords(var7, var6, var21);

                     for (BakedQuad var24 : var20) {
                        this.lighter.prepareQuadFlat(var6, var7, var8, var22, var24, this.quadInstance);
                        this.putQuadWithTint(var1, var2, var3, var4, var6, var7, var8, var24);
                     }
                  }
               }
            }
         }

         for (BakedQuad var27 : var12.getQuads(null)) {
            this.lighter.prepareQuadFlat(var6, var7, var8, -1, var27, this.quadInstance);
            this.putQuadWithTint(var1, var2, var3, var4, var6, var7, var8, var27);
         }
      }
   }

   private int getTintColor(BlockAndTintGetter var1, BlockState var2, BlockPos var3, int var4) {
      if (this.tintCacheIndex == var4) {
         return this.tintCacheValue;
      }

      int var5 = this.computeTintColor(var1, var2, var3, var4);
      this.tintCacheIndex = var4;
      this.tintCacheValue = var5;
      return var5;
   }

   private void putQuadWithTint(
      BlockQuadOutput var1, float var2, float var3, float var4, BlockAndTintGetter var5, BlockState var6, BlockPos var7, BakedQuad var8
   ) {
      this.handler$bhd000$sodium$preRenderQuad(var1, var2, var3, var4, var5, var6, var7, var8, null);
      int var9 = var8.materialInfo().tintIndex();
      if (var9 != -1) {
         this.quadInstance.multiplyColor(this.getTintColor(var5, var6, var7, var9));
      }

      Object var16 = null;
      QuadInstance var15 = this.quadInstance;
      BakedQuad var14 = var8;
      float var13 = var4;
      float var12 = var3;
      float var11 = var2;
      BlockQuadOutput var10 = var1;
      Object[] var17 = new Object[]{var10, var11, var12, var13, Li.I(var6, var14, var15), var15};
      ((BlockQuadOutput)var17[0]).put((Float)var17[1], (Float)var17[2], (Float)var17[3], (BakedQuad)var17[4], (QuadInstance)var17[5]);
      Object var10000 = null;
   }

   private void configureTintCache(BlockState var1) {
      List var2 = this.blockColors.getTintSources(var1);
      int var3 = var2.size();
      if (var3 > 0) {
         this.tintSources.addAll(var2);

         for (int var4 = 0; var4 < var3; var4++) {
            this.computedTintValues.add(-1);
         }
      }
   }

   private int computeTintColor(BlockAndTintGetter var1, BlockState var2, BlockPos var3, int var4) {
      if (!this.tintSourcesInitialized) {
         this.configureTintCache(var2);
         this.tintSourcesInitialized = true;
         this.handler$bab000$fabric_rendering_v1$injectFactoryTintCacheLoading/* $VF was: handler$bab000$fabric-rendering-v1$injectFactoryTintCacheLoading */(
            var1, var2, var3, var4, null
         );
      }

      if (var4 >= this.tintSources.size()) {
         return -1;
      } else {
         BlockTintSource var5 = this.tintSources.set(var4, null);
         if (var5 != null) {
            int var6 = var5.colorInWorld(var2, var1, var3);
            this.computedTintValues.set(var4, var6);
            return var6;
         } else {
            return this.computedTintValues.getInt(var4);
         }
      }
   }

   private void resetTintCache() {
      this.tintCacheIndex = -1;
      if (this.tintSourcesInitialized) {
         this.tintSources.clear();
         this.computedTintValues.clear();
         this.tintSourcesInitialized = false;
      }
   }

   private void handler$bab000$fabric_rendering_v1$injectFactoryTintCacheLoading/* $VF was: handler$bab000$fabric-rendering-v1$injectFactoryTintCacheLoading */(
      BlockAndTintGetter var1, BlockState var2, BlockPos var3, int var4, CallbackInfoReturnable var5
   ) {
      if (this.tintSources.isEmpty()) {
         BlockTintsFactory var6 = BlockColorRegistry.getFactory(var2);
         if (var6 != null) {
            var6.collect(var2, var1, var3, this.computedTintValues);
         }

         if (!this.computedTintValues.isEmpty()) {
            for (int var7 = 0; var7 < this.computedTintValues.size(); var7++) {
               this.tintSources.add(null);
            }
         }
      }
   }
}
