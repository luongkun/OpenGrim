package a;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;

public record lj(AbstractContainerMenu rv) implements KR {
   @Override
   public int y() {
      return this.rv.containerId;
   }

   @Override
   public List<CuF> S() {
      ArrayList var1 = new ArrayList(this.rv.slots.size());

      for (Slot var3 : this.rv.slots) {
         var1.add(new Oa(var3));
      }

      return var1;
   }

   @Override
   public CuF U(int var1) {
      return new Oa(this.rv.getSlot(var1));
   }

   @Override
   public Pg T() {
      return new zd(this.rv.getCarried());
   }
}
