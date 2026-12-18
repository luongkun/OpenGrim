package a;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class FJ {
   public static i9 I(BlockState var0) {
      return n9.i[Block.getId(var0)];
   }

   public static BlockState K(i9 var0) {
      return ((ii)var0).d();
   }

   public static i9 m(int var0) {
      return n9.i[var0];
   }

   public static int p() {
      return n9.i.length;
   }
}
