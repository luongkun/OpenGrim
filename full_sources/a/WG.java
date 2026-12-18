package a;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

public record WG(Inventory zr) implements CJT {
   @Override
   public int j() {
      return this.zr.getContainerSize();
   }

   @Override
   public Pg s(int var1) {
      return new zd(this.zr.getItem(var1));
   }

   @Override
   public void v(int var1, Pg var2) {
      this.zr.setItem(var1, zd.U(var2));
   }

   @Override
   public int d() {
      return this.zr.getSelectedSlot();
   }

   @Override
   public void H(int var1) {
      this.zr.setSelectedSlot(var1);
   }

   @Override
   public int H() {
      return this.zr.getFreeSlot();
   }

   @Override
   public List<Pg> t() {
      ArrayList var1 = new ArrayList(this.zr.getNonEquipmentItems().size());

      for (ItemStack var3 : this.zr.getNonEquipmentItems()) {
         var1.add(new zd(var3));
      }

      return var1;
   }
}
