package a;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

record Ev(AbstractContainerScreen<?> IV, GuiGraphicsExtractor mi, float UC) implements Runnable {
   @Override
   public void run() {
      C0B var1 = G6.f();
      _F var2 = Vk.W(this.mi, var1.nk(), var1.nL(), this.UC);

      try {
         new Ym(var2, new zL(this.IV)).R();
         _P.N().L(var2);
      } finally {
         var2.y();
      }
   }
}
