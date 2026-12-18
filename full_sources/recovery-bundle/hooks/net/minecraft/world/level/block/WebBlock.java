package net.minecraft.world.level.block;

import a.Li;
import b.b;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.phys.Vec3;

public class WebBlock extends Block {
   public static final MapCodec<WebBlock> CODEC = simpleCodec(WebBlock::new);

   public WebBlock(Properties var1) {
      super(var1);
   }

   @Override
   public MapCodec<WebBlock> codec() {
      return CODEC;
   }

   @Override
   protected void entityInside(BlockState var1, Level var2, BlockPos var3, Entity var4, InsideBlockEffectApplier var5, boolean var6) {
      b var9 = new b(true);
      var1 = var1;
      var2 = var2;
      var3 = var3;
      var4 = var4;
      var5 = var5;
      if (Li.F(var4, var3)) {
         var9.c(true);
      }

      if (!var9.a()) {
         Vec3 var7 = new Vec3(0.25, 0.05F, 0.25);
         if (var4 instanceof LivingEntity var8 && var8.hasEffect(MobEffects.WEAVING)) {
            var7 = new Vec3(0.5, 0.25, 0.5);
         }

         var4.makeStuckInBlock(var1, var7);
      }
   }
}
