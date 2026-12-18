package net.minecraft.world.item;

import a.Li;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.end.EnderDragonFight;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;

public class EndCrystalItem extends Item {
   public EndCrystalItem(Properties var1) {
      super(var1);
   }

   @Override
   public InteractionResult useOn(UseOnContext var1) {
      Level var2 = var1.getLevel();
      BlockPos var3 = var1.getClickedPos();
      BlockState var4 = var2.getBlockState(var3);
      if (!var4.is(Blocks.OBSIDIAN) && !var4.is(Blocks.BEDROCK)) {
         return InteractionResult.FAIL;
      }

      BlockPos var5 = var3.above();
      if (!var2.isEmptyBlock(var5)) {
         return InteractionResult.FAIL;
      }

      double var6 = var5.getX();
      double var8 = var5.getY();
      double var10 = var5.getZ();
      List var12 = var2.getEntities(null, new AABB(var6, var8, var10, var6 + 1.0, var8 + 2.0, var10 + 1.0));
      if (!var12.isEmpty()) {
         return InteractionResult.FAIL;
      }

      if (var2 instanceof ServerLevel var13) {
         EndCrystal var14 = new EndCrystal(var2, var6 + 0.5, var8, var10 + 0.5);
         var14.setShowBottom(false);
         var2.addFreshEntity(var14);
         var2.gameEvent(var1.getPlayer(), GameEvent.ENTITY_PLACE, var5);
         EnderDragonFight var15 = var13.getDragonFight();
         if (var15 != null) {
            var15.tryRespawn();
         }
      }

      ItemStack var10000 = var1.getItemInHand();
      byte var17 = 1;
      ItemStack var16 = var10000;
      Li.M(var16, var17);
      return InteractionResult.SUCCESS;
   }
}
