package a;

import net.minecraft.client.renderer.OrderedSubmitNodeCollector;

class M5 extends Mw {
   private final OrderedSubmitNodeCollector R;

   M5(OrderedSubmitNodeCollector var1, boolean var2) {
      super(var2);
      this.R = var1;
   }

   @Override
   OrderedSubmitNodeCollector A(Object[] var1) {
      return this.R;
   }
}
