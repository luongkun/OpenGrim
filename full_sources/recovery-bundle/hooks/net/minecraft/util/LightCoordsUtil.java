package net.minecraft.util;

import a.Li;
import a._P;
import a.uK;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil.BrightnessGetter;
import net.minecraft.world.level.BlockAndLightGetter;
import net.minecraft.world.level.block.state.BlockState;

public class LightCoordsUtil {
   public static final int FULL_BRIGHT = 15728880;
   public static final int FULL_SKY = 15728640;
   private static final int MAX_SMOOTH_LIGHT_LEVEL = 240;

   public static int block(int var0) {
      return var0 >> 4 & 15;
   }

   public static int max(int var0, int var1) {
      int var2 = block(var0);
      int var3 = block(var1);
      int var4 = sky(var0);
      int var5 = sky(var1);
      return pack(Math.max(var2, var3), Math.max(var4, var5));
   }

   public static int pack(int var0, int var1) {
      return var0 << 4 | var1 << 20;
   }

   public static int sky(int var0) {
      return var0 >> 20 & 15;
   }

   public static int getLightCoords(BlockAndLightGetter var0, BlockPos var1) {
      return getLightCoords(BrightnessGetter.DEFAULT, var0, var0.getBlockState(var1), var1);
   }

   public static int getLightCoords(BrightnessGetter var0, BlockAndLightGetter var1, BlockState var2, BlockPos var3) {
      if (var2.emissiveRendering()) {
         int var10 = 15728880;
         uK var12 = _P.H(uK.class);
         return var12 != null && var12.L() && var1 instanceof BlockAndTintGetter ? Li.u(var12, var3, var10) : var10;
      } else {
         int var4 = var0.packedBrightness(var1, var3);
         int var5 = block(var4);
         int var6 = var2.getLightEmission();
         if (var5 < var6) {
            int var9 = withBlock(var4, var6);
            uK var11 = _P.H(uK.class);
            return var11 != null && var11.L() && var1 instanceof BlockAndTintGetter ? Li.u(var11, var3, var9) : var9;
         } else {
            int var7 = var4;
            uK var8 = _P.H(uK.class);
            return var8 != null && var8.L() && var1 instanceof BlockAndTintGetter ? Li.u(var8, var3, var7) : var7;
         }
      }
   }

   public static int lightCoordsWithEmission(int var0, int var1) {
      if (var1 == 0) {
         return var0;
      }

      int var2 = Math.max(sky(var0), var1);
      int var3 = Math.max(block(var0), var1);
      return pack(var3, var2);
   }

   public static int withBlock(int var0, int var1) {
      return var0 & 0xFF0000 | var1 << 4;
   }

   public static int smoothSky(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public static int smoothPack(int var0, int var1) {
      return var0 & 0xFF | (var1 & 0xFF) << 16;
   }

   public static int smoothBlock(int var0) {
      return var0 & 0xFF;
   }

   public static int smoothBlend(int var0, int var1, int var2, int var3) {
      if (sky(var3) > 2 || block(var3) > 2) {
         if (var0 == 0) {
            var0 = var3;
         } else if (sky(var0) == 0) {
            var0 |= var3 & 0xFF0000;
         }

         if (var1 == 0) {
            var1 = var3;
         } else if (sky(var1) == 0) {
            var1 |= var3 & 0xFF0000;
         }

         if (var2 == 0) {
            var2 = var3;
         } else if (sky(var2) == 0) {
            var2 |= var3 & 0xFF0000;
         }
      }

      return var0 + var1 + var2 + var3 >> 2 & 16711935;
   }

   public static int smoothWeightedBlend(int var0, int var1, int var2, int var3, float var4, float var5, float var6, float var7) {
      int var8 = (int)(smoothSky(var0) * var4 + smoothSky(var1) * var5 + smoothSky(var2) * var6 + smoothSky(var3) * var7);
      int var9 = (int)(smoothBlock(var0) * var4 + smoothBlock(var1) * var5 + smoothBlock(var2) * var6 + smoothBlock(var3) * var7);
      return smoothPack(var9, var8);
   }

   public static int addSmoothBlockEmission(int var0, float var1) {
      var1 = Mth.clamp(var1, 0.0F, 1.0F);
      int var2 = (int)(Mth.clamp(var1, 0.0F, 1.0F) * 240.0F);
      int var3 = Math.min(smoothBlock(var0) + var2, 240);
      return smoothPack(var3, smoothSky(var0));
   }
}
