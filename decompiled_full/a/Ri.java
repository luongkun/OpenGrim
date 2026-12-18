package a;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import org.joml.Vector4f;

record Ri(u6 HI, GpuBufferSlice Gp) implements Runnable {
   @Override
   public void run() {
      float[] var1 = C0b.k(this.HI.v().C()).u();
      RenderSystem.setShaderFog(this.Gp);
      if (V3.p.gameRenderer.mainRenderTarget().getColorTexture() != null) {
         CommandEncoder var2 = RenderSystem.getDevice().createCommandEncoder();
         var2.clearColorTexture(V3.p.gameRenderer.mainRenderTarget().getColorTexture(), new Vector4f(var1[0], var1[1], var1[2], var1[3]));
      }
   }
}
