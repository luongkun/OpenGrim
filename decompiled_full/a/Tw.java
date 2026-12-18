package a;

import com.mojang.blaze3d.systems.RenderSystem;

class Tw implements Hw {
   @Override
   public void Z(int var1, int var2, int var3, int var4) {
      RenderSystem.enableScissorForRenderTypeDraws(var1, var2, var3, var4);
   }

   @Override
   public void T() {
      RenderSystem.disableScissorForRenderTypeDraws();
   }
}
