package a;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.jspecify.annotations.Nullable;

public record zL(AbstractContainerScreen<?> bh) implements km {
   @Override
   public KR z() {
      return new lj(this.bh.getMenu());
   }

   @Override
   public Bd n() {
      return new CPv(this.bh.getTitle());
   }

   @Override
   public int C() {
      return this.b().leftPos;
   }

   @Override
   public int O() {
      return this.b().topPos;
   }

   @Override
   public @Nullable CuF v() {
      Slot var1 = this.b().hoveredSlot;
      return var1 == null ? null : new Oa(var1);
   }

   @Override
   public @Nullable CuF z(double var1, double var3) {
      Slot var5 = this.b().getHoveredSlot(var1, var3);
      return var5 == null ? null : new Oa(var5);
   }

   @Override
   public boolean x() {
      return this.b().isQuickCrafting;
   }

   @Override
   public void u(boolean var1) {
      this.b().isQuickCrafting = var1;
   }

   @Override
   public int M() {
      return this.b().quickCraftingButton;
   }

   @Override
   public void w(boolean var1) {
      this.b().skipNextRelease = var1;
   }

   private AbstractContainerScreen b() {
      return this.bh;
   }
}
