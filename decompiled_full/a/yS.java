package a;

import com.mojang.blaze3d.systems.RenderPass;
import java.util.function.Consumer;
import org.jspecify.annotations.Nullable;

class yS extends y4 implements Consumer<RenderPass> {
   private @Nullable Consumer<So> T;

   private yS() {
   }

   private yS l(Object @Nullable [] var1) {
      this.g = (dv)var1[0];
      this.T = (Consumer<So>)var1[1];
      return this;
   }

   public void c(RenderPass var1) {
      this.f = var1;

      try {
         this.T.accept(this);
      } finally {
         this.f = null;
      }
   }
}
