package a;

import net.minecraft.client.renderer.texture.AbstractTexture;

class xt implements yZ {
   private final AbstractTexture R;

   private xt(AbstractTexture var1) {
      this.R = var1;
   }

   @Override
   public FR B() {
      return La.a(this.R.getTextureView());
   }
}
