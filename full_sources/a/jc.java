package a;

import com.mojang.blaze3d.textures.GpuTextureView;

class jc implements FR {
   private final GpuTextureView f;

   private jc(GpuTextureView var1) {
      this.f = var1;
   }

   @Override
   public int O() {
      return this.f.getWidth(0);
   }

   @Override
   public int T() {
      return this.f.getHeight(0);
   }
}
