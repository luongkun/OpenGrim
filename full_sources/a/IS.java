package a;

import net.minecraft.client.player.AbstractClientPlayer;
import org.jspecify.annotations.Nullable;

class IS implements EY {
   private final Wb E;

   IS(O9 var1) {
      this.E = new Wb(var1);
   }

   @Override
   public EY A(@Nullable br var1) {
      this.E.I(var1);
      return this;
   }

   @Override
   public void R(mz var1, CEs var2) {
      this.E.W(pi.m(var1), (AbstractClientPlayer)su.H(var2));
   }

   @Override
   public void m(mz var1, CEs var2) {
      this.E.G(pi.m(var1), (AbstractClientPlayer)su.H(var2));
   }

   @Override
   public void m(float var1, CEs var2) {
      this.E.G(var1, (AbstractClientPlayer)su.H(var2));
   }
}
