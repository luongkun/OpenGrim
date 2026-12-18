package net.minecraft.client.renderer.block;

import a.Ro;
import a.Yf;
import b.b;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandler;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderingRegistry;
import net.fabricmc.fabric.impl.client.rendering.fluid.FluidRenderingImpl;
import net.minecraft.client.renderer.block.FluidRenderer.1;
import net.minecraft.client.renderer.block.FluidRenderer.Output;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.Plane;
import net.minecraft.util.ARGB;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.level.CardinalLighting;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HalfTransparentBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class FluidRenderer {
   private static final float MAX_FLUID_HEIGHT = 0.8888889F;
   public final FluidStateModelSet fluidModels;

   public FluidRenderer(FluidStateModelSet var1) {
      this.fluidModels = var1;
   }

   private void vertex(VertexConsumer var1, float var2, float var3, float var4, int var5, float var6, float var7, int var8) {
      var1.addVertex(var2, var3, var4, var5, var6, var7, OverlayTexture.NO_OVERLAY, var8, 0.0F, 1.0F, 0.0F);
   }

   public static boolean shouldRenderFace(FluidState var0, BlockState var1, Direction var2, FluidState var3) {
      return !isNeighborSameFluid(var0, var3) && !isFaceOccludedBySelf(var1, var2);
   }

   private float getHeight(BlockAndTintGetter var1, Fluid var2, BlockPos var3) {
      BlockState var4 = var1.getBlockState(var3);
      return this.getHeight(var1, var2, var3, var4, var4.getFluidState());
   }

   private float getHeight(BlockAndTintGetter var1, Fluid var2, BlockPos var3, BlockState var4, FluidState var5) {
      if (var2.isSame(var5.getType())) {
         BlockState var6 = var1.getBlockState(var3.above());
         return var2.isSame(var6.getFluidState().getType()) ? 1.0F : var5.getOwnHeight();
      } else {
         return !var4.isSolid() ? 0.0F : -1.0F;
      }
   }

   private int getLightCoords(BlockAndTintGetter var1, BlockPos var2) {
      return LightCoordsUtil.max(LightCoordsUtil.getLightCoords(var1, var2), LightCoordsUtil.getLightCoords(var1, var2.above()));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void tesselate(BlockAndTintGetter var1, BlockPos var2, Output var3, BlockState var4, FluidState var5) {
      b var60 = new b(true);
      var1 = var1;
      var2 = var2;
      var3 = var3;
      var4 = var4;
      var5 = var5;
      Yf var61 = new Yf(Ro.G(var5));
      var61.R();
      if (var61.w()) {
         var60.c(true);
      }

      if (!var60.a()) {
         CallbackInfo var59 = new CallbackInfo("tesselate", true);
         this.handler$zok000$fabric_rendering_fluids_v1$onHeadRender/* $VF was: handler$zok000$fabric-rendering-fluids-v1$onHeadRender */(
            var1, var2, var3, var4, var5, var59
         );
         if (!var59.isCancelled()) {
            BlockState var6 = var1.getBlockState(var2.relative(Direction.DOWN));
            FluidState var7 = var6.getFluidState();
            BlockState var8 = var1.getBlockState(var2.relative(Direction.UP));
            FluidState var9 = var8.getFluidState();
            BlockState var10 = var1.getBlockState(var2.relative(Direction.NORTH));
            FluidState var11 = var10.getFluidState();
            BlockState var12 = var1.getBlockState(var2.relative(Direction.SOUTH));
            FluidState var13 = var12.getFluidState();
            BlockState var14 = var1.getBlockState(var2.relative(Direction.WEST));
            FluidState var15 = var14.getFluidState();
            BlockState var16 = var1.getBlockState(var2.relative(Direction.EAST));
            FluidState var17 = var16.getFluidState();
            boolean var18 = !isNeighborSameFluid(var5, var9);
            boolean var19 = shouldRenderFace(var5, var4, Direction.DOWN, var7) && !isFaceOccludedByNeighbor(Direction.DOWN, 0.8888889F, var6);
            boolean var20 = shouldRenderFace(var5, var4, Direction.NORTH, var11);
            boolean var21 = shouldRenderFace(var5, var4, Direction.SOUTH, var13);
            boolean var22 = shouldRenderFace(var5, var4, Direction.WEST, var15);
            boolean var23 = shouldRenderFace(var5, var4, Direction.EAST, var17);
            if (var18 || var19 || var23 || var22 || var20 || var21) {
               FluidModel var24 = this.fluidModels.get(var5);
               VertexConsumer var25 = var3.getBuilder(var24.layer());
               int var26 = var24.tintSource() != null ? var24.tintSource().colorInWorld(var4, var1, var2) : -1;
               CardinalLighting var27 = var1.cardinalLighting();
               Fluid var28 = var5.getType();
               float var33 = this.getHeight(var1, var28, var2, var4, var5);
               float var29;
               float var30;
               float var31;
               float var32;
               if (var33 >= 1.0F) {
                  var29 = 1.0F;
                  var30 = 1.0F;
                  var31 = 1.0F;
                  var32 = 1.0F;
               } else {
                  float var34 = this.getHeight(var1, var28, var2.north(), var10, var11);
                  float var35 = this.getHeight(var1, var28, var2.south(), var12, var13);
                  float var36 = this.getHeight(var1, var28, var2.east(), var16, var17);
                  float var37 = this.getHeight(var1, var28, var2.west(), var14, var15);
                  var29 = this.calculateAverageHeight(var1, var28, var33, var34, var36, var2.relative(Direction.NORTH).relative(Direction.EAST));
                  var30 = this.calculateAverageHeight(var1, var28, var33, var34, var37, var2.relative(Direction.NORTH).relative(Direction.WEST));
                  var31 = this.calculateAverageHeight(var1, var28, var33, var35, var36, var2.relative(Direction.SOUTH).relative(Direction.EAST));
                  var32 = this.calculateAverageHeight(var1, var28, var33, var35, var37, var2.relative(Direction.SOUTH).relative(Direction.WEST));
               }

               float var67 = var2.getX() & 15;
               float var68 = var2.getY() & 15;
               float var69 = var2.getZ() & 15;
               float var70 = 0.001F;
               float var38 = var19 ? 0.001F : 0.0F;
               if (var18 && !isFaceOccludedByNeighbor(Direction.UP, Math.min(Math.min(var30, var32), Math.min(var31, var29)), var8)) {
                  var30 -= 0.001F;
                  var32 -= 0.001F;
                  var31 -= 0.001F;
                  var29 -= 0.001F;
                  Vec3 var47 = var5.getFlow(var1, var2);
                  float var39;
                  float var40;
                  float var41;
                  float var42;
                  float var43;
                  float var44;
                  float var45;
                  float var46;
                  if (var47.x == 0.0 && var47.z == 0.0) {
                     TextureAtlasSprite var87 = var24.stillMaterial().sprite();
                     var39 = var87.getU0();
                     var43 = var87.getV0();
                     var40 = var39;
                     var44 = var87.getV1();
                     var41 = var87.getU1();
                     var45 = var44;
                     var42 = var41;
                     var46 = var43;
                  } else {
                     float var48 = (float)Mth.atan2(var47.z, var47.x) - (float) (Math.PI / 2);
                     float var49 = Mth.sin(var48) * 0.25F;
                     float var50 = Mth.cos(var48) * 0.25F;
                     float var51 = 0.5F;
                     TextureAtlasSprite var52 = var24.flowingMaterial().sprite();
                     var39 = var52.getU(0.5F + (-var50 - var49));
                     var43 = var52.getV(0.5F + (-var50 + var49));
                     var40 = var52.getU(0.5F + (-var50 + var49));
                     var44 = var52.getV(0.5F + (var50 + var49));
                     var41 = var52.getU(0.5F + (var50 + var49));
                     var45 = var52.getV(0.5F + (var50 - var49));
                     var42 = var52.getU(0.5F + (var50 - var49));
                     var46 = var52.getV(0.5F + (-var50 - var49));
                  }

                  int var88 = this.getLightCoords(var1, var2);
                  int var90 = ARGB.scaleRGB(var26, var27.up());
                  this.addFace(
                     var25,
                     var67 + 0.0F,
                     var68 + var30,
                     var69 + 0.0F,
                     var39,
                     var43,
                     var67 + 0.0F,
                     var68 + var32,
                     var69 + 1.0F,
                     var40,
                     var44,
                     var67 + 1.0F,
                     var68 + var31,
                     var69 + 1.0F,
                     var41,
                     var45,
                     var67 + 1.0F,
                     var68 + var29,
                     var69 + 0.0F,
                     var42,
                     var46,
                     var90,
                     var88,
                     var5.shouldRenderBackwardUpFace(var1, var2.above())
                  );
               }

               if (var19) {
                  TextureAtlasSprite var71 = var24.stillMaterial().sprite();
                  float var73 = var71.getU0();
                  float var75 = var71.getU1();
                  float var77 = var71.getV0();
                  float var79 = var71.getV1();
                  int var81 = this.getLightCoords(var1, var2.below());
                  int var83 = ARGB.scaleRGB(var26, var27.down());
                  this.addFace(
                     var25,
                     var67,
                     var68 + var38,
                     var69,
                     var73,
                     var77,
                     var67 + 1.0F,
                     var68 + var38,
                     var69,
                     var75,
                     var77,
                     var67 + 1.0F,
                     var68 + var38,
                     var69 + 1.0F,
                     var75,
                     var79,
                     var67,
                     var68 + var38,
                     var69 + 1.0F,
                     var73,
                     var79,
                     var83,
                     var81,
                     false
                  );
               }

               int var72 = this.getLightCoords(var1, var2);

               for (Direction var76 : Plane.HORIZONTAL) {
                  float var78;
                  float var80;
                  float var82;
                  float var84;
                  float var85;
                  float var86;
                  boolean var89;
                  BlockState var91;
                  switch (1.$SwitchMap$net$minecraft$core$Direction[var76.ordinal()]) {
                     case 1:
                        var78 = var30;
                        var80 = var29;
                        var82 = var67;
                        var85 = var67 + 1.0F;
                        var84 = var69 + 0.001F;
                        var86 = var69 + 0.001F;
                        var89 = var20;
                        var91 = var10;
                        break;
                     case 2:
                        var78 = var31;
                        var80 = var32;
                        var82 = var67 + 1.0F;
                        var85 = var67;
                        var84 = var69 + 1.0F - 0.001F;
                        var86 = var69 + 1.0F - 0.001F;
                        var89 = var21;
                        var91 = var12;
                        break;
                     case 3:
                        var78 = var32;
                        var80 = var30;
                        var82 = var67 + 0.001F;
                        var85 = var67 + 0.001F;
                        var84 = var69 + 1.0F;
                        var86 = var69;
                        var89 = var22;
                        var91 = var14;
                        break;
                     case 4:
                        var78 = var29;
                        var80 = var31;
                        var82 = var67 + 1.0F - 0.001F;
                        var85 = var67 + 1.0F - 0.001F;
                        var84 = var69;
                        var86 = var69 + 1.0F;
                        var89 = var23;
                        var91 = var16;
                        break;
                     default:
                        throw new UnsupportedOperationException();
                  }

                  if (var89 && !isFaceOccludedByNeighbor(var76, Math.max(var78, var80), var91)) {
                     TextureAtlasSprite var92 = var24.flowingMaterial().sprite();
                     boolean var93 = false;
                     if (var24.overlayMaterial() != null) {
                        Block var94 = var91.getBlock();
                        if (this.modifyExpressionValue$zok000$fabric_rendering_fluids_v1$modifyNonOverlayCheck/* $VF was: modifyExpressionValue$zok000$fabric-rendering-fluids-v1$modifyNonOverlayCheck */(
                              var94 instanceof HalfTransparentBlock, var94
                           )
                           || var94 instanceof LeavesBlock) {
                           var92 = var24.overlayMaterial().sprite();
                           var93 = true;
                        }
                     }

                     float var95 = var92.getU(0.0F);
                     float var53 = var92.getU(0.5F);
                     float var54 = var92.getV((1.0F - var78) * 0.5F);
                     float var55 = var92.getV((1.0F - var80) * 0.5F);
                     float var56 = var92.getV(0.5F);
                     float var57 = var76.getAxis() == Axis.Z ? var27.north() : var27.west();
                     int var58 = ARGB.scaleRGB(var26, var27.up() * var57);
                     this.addFace(
                        var25,
                        var82,
                        var68 + var78,
                        var84,
                        var95,
                        var54,
                        var85,
                        var68 + var80,
                        var86,
                        var53,
                        var55,
                        var85,
                        var68 + var38,
                        var86,
                        var53,
                        var56,
                        var82,
                        var68 + var38,
                        var84,
                        var95,
                        var56,
                        var58,
                        var72,
                        !var93
                     );
                  }
               }
            }
         }
      }
   }

   private void addFace(
      VertexConsumer var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18,
      float var19,
      float var20,
      float var21,
      int var22,
      int var23,
      boolean var24
   ) {
      this.vertex(var1, var2, var3, var4, var22, var5, var6, var23);
      this.vertex(var1, var7, var8, var9, var22, var10, var11, var23);
      this.vertex(var1, var12, var13, var14, var22, var15, var16, var23);
      this.vertex(var1, var17, var18, var19, var22, var20, var21, var23);
      if (var24) {
         this.vertex(var1, var2, var3, var4, var22, var5, var6, var23);
         this.vertex(var1, var17, var18, var19, var22, var20, var21, var23);
         this.vertex(var1, var12, var13, var14, var22, var15, var16, var23);
         this.vertex(var1, var7, var8, var9, var22, var10, var11, var23);
      }
   }

   public void handler$zok000$fabric_rendering_fluids_v1$onHeadRender/* $VF was: handler$zok000$fabric-rendering-fluids-v1$onHeadRender */(
      BlockAndTintGetter var1, BlockPos var2, Output var3, BlockState var4, FluidState var5, CallbackInfo var6
   ) {
      if (!FluidRenderingImpl.IS_RENDERING_VANILLA_DEFAULT.isBound()) {
         FluidRenderHandler var7 = FluidRenderingRegistry.get(var5.getType());
         if (var7 != null) {
            var7.renderFluid(this, var2, var1, var3, var4, var5);
            var6.cancel();
         }
      }
   }

   private static boolean isFaceOccludedByNeighbor(Direction var0, float var1, BlockState var2) {
      return isFaceOccludedByState(var0, var1, var2);
   }

   private void addWeightedHeight(float[] var1, float var2) {
      if (var2 >= 0.8F) {
         var1[0] += var2 * 10.0F;
         var1[1] += 10.0F;
      } else if (var2 >= 0.0F) {
         var1[0] += var2;
         var1[1]++;
      }
   }

   private static boolean isNeighborSameFluid(FluidState var0, FluidState var1) {
      return var1.getType().isSame(var0.getType());
   }

   private static boolean isFaceOccludedByState(Direction var0, float var1, BlockState var2) {
      VoxelShape var3 = var2.getFaceOcclusionShape(var0.getOpposite());
      if (var3 == Shapes.empty()) {
         return false;
      } else if (var3 == Shapes.block()) {
         boolean var5 = var1 == 1.0F;
         return var0 != Direction.UP || var5;
      } else {
         VoxelShape var4 = Shapes.box(0.0, 0.0, 0.0, 1.0, var1, 1.0);
         return Shapes.blockOccludes(var4, var3, var0);
      }
   }

   private float calculateAverageHeight(BlockAndTintGetter var1, Fluid var2, float var3, float var4, float var5, BlockPos var6) {
      if (!(var5 >= 1.0F) && !(var4 >= 1.0F)) {
         float[] var7 = new float[2];
         if (var5 > 0.0F || var4 > 0.0F) {
            float var8 = this.getHeight(var1, var2, var6);
            if (var8 >= 1.0F) {
               return 1.0F;
            }

            this.addWeightedHeight(var7, var8);
         }

         this.addWeightedHeight(var7, var3);
         this.addWeightedHeight(var7, var5);
         this.addWeightedHeight(var7, var4);
         return var7[0] / var7[1];
      } else {
         return 1.0F;
      }
   }

   private static boolean isFaceOccludedBySelf(BlockState var0, Direction var1) {
      return isFaceOccludedByState(var1.getOpposite(), 1.0F, var0);
   }

   private boolean modifyExpressionValue$zok000$fabric_rendering_fluids_v1$modifyNonOverlayCheck/* $VF was: modifyExpressionValue$zok000$fabric-rendering-fluids-v1$modifyNonOverlayCheck */(
      boolean var1, Block var2
   ) {
      return FluidRenderingRegistry.isBlockTransparent(var2);
   }
}
