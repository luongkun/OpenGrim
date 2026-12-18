package net.minecraft.client.renderer.rendertype;

import a.F0;
import b.b;
import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.ScissorState;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.PreparedRenderType.Texture;

public record PreparedRenderType(
   RenderPipeline pipeline, OutputTarget outputTarget, GpuBufferSlice dynamicTransforms, ScissorState scissorState, List<Texture> textures
) {
   public void drawFromBuffer(ExecuteInfo var1) {
      this.drawFromBuffer(var1.vertexBuffer(), var1.indexBuffer(), var1.indexType(), var1.baseVertex(), var1.firstIndex(), var1.indexCount());
   }

   public void drawFromBuffer(GpuBuffer var1, GpuBuffer var2, IndexType var3, int var4, int var5, int var6) {
      b var13 = new b(true);
      var1 = var1;
      var2 = var2;
      var3 = var3;
      if (F0.E(this, var1, var2, var3, var4, var5, var6)) {
         var13.c(true);
      }

      if (!var13.a()) {
         RenderTarget var7 = this.outputTarget.getRenderTarget();
         GpuTextureView var8 = RenderSystem.outputColorTextureOverride != null ? RenderSystem.outputColorTextureOverride : var7.getColorTextureView();
         GpuTextureView var9 = var7.useDepth
            ? (RenderSystem.outputDepthTextureOverride != null ? RenderSystem.outputDepthTextureOverride : var7.getDepthTextureView())
            : null;

         try (RenderPass var10 = RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(() -> "Immediate draw with " + this.pipeline, var8, Optional.empty(), var9, OptionalDouble.empty())) {
            var10.setPipeline(this.pipeline);
            if (this.scissorState.enabled()) {
               var10.enableScissor(this.scissorState.x(), this.scissorState.y(), this.scissorState.width(), this.scissorState.height());
            }

            RenderSystem.bindDefaultUniforms(var10);
            var10.setUniform("DynamicTransforms", this.dynamicTransforms);
            var10.setVertexBuffer(0, var1.slice());

            for (Texture var12 : this.textures) {
               var10.bindTexture(var12.name, var12.textureView, var12.sampler);
            }

            var10.setIndexBuffer(var2, var3);
            var10.drawIndexed(var6, 1, var5, var4, 0);
         }
      }
   }
}
