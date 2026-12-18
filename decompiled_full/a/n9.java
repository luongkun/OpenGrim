package a;

import java.lang.invoke.MethodHandles;
import java.util.Iterator;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

class n9 {
   static final ii[] i;
   private static final long a = odd.Sn(MethodHandles.lookup().lookupClass());

   private n9() {
   }

   private static ii[] B(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      ii[] var3 = new ii[Block.BLOCK_STATE_REGISTRY.size()];
      Iterator var4 = Block.BLOCK_STATE_REGISTRY.iterator();

      ii[] var10000;
      while (true) {
         if (var4.hasNext()) {
            BlockState var5 = (BlockState)var4.next();
            int var6 = Block.getId(var5);
            var10000 = var3;
            if (var1 < 1L) {
               break;
            }

            var3[var6] = new ii(var5, var6);
            if (var1 >= 1L) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   static {
      long var0 = a ^ 55935163812363L;
      long var2 = var0 ^ 5280487571385L;
      i = B(new Object[]{var2});
   }
}
