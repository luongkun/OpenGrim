package com.mojang.blaze3d.systems;

import a.je;
import b.b;
import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass.Draw;
import com.mojang.blaze3d.systems.RenderPass.RenderArea;
import com.mojang.blaze3d.systems.RenderPassDescriptor.Attachment;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.nio.IntBuffer;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import net.caffeinemc.mods.sodium.mixin.core.RenderPassAccessor;
import org.joml.Vector4fc;
import org.lwjgl.PointerBuffer;
import org.lwjgl.vulkan.VkDrawIndexedIndirectCommand;
import org.lwjgl.vulkan.VkDrawIndirectCommand;

public class RenderPass implements AutoCloseable, RenderPassAccessor {
   public static final int MAX_VERTEX_BUFFERS = 16;
   private final RenderPassBackend backend;
   private final GpuDeviceBackend device;
   private final DeviceFeatures deviceFeatures;
   private final DeviceLimits deviceLimits;
   private final Runnable onFinish;
   private final RenderArea renderArea;
   private boolean isClosed;
   private int pushedDebugGroups;
   private final List<Attachment<Optional<Vector4fc>>> colorAttachments;

   public RenderPass(RenderPassBackend var1, GpuDeviceBackend var2, List<Attachment<Optional<Vector4fc>>> var3, Runnable var4, RenderArea var5) {
      this.backend = var1;
      this.device = var2;
      this.deviceFeatures = var2.getDeviceInfo().features();
      this.deviceLimits = var2.getDeviceInfo().limits();
      this.colorAttachments = var3;
      this.onFinish = var4;
      this.renderArea = var5;
   }

   @Override
   public void close() {
      if (!this.isClosed) {
         this.isClosed = true;
         if (this.pushedDebugGroups > 0) {
            throw new IllegalStateException("Render pass had debug groups left open!");
         }

         this.onFinish.run();
      }
   }

   public void draw(int var1, int var2, int var3, int var4) {
      if (this.isClosed) {
         throw new IllegalStateException("Can't use a closed render pass");
      }

      if (var4 != 0 && !this.deviceFeatures.nonZeroFirstInstance()) {
         throw new UnsupportedOperationException("firstInstance must be zero on when device does not support nonZeroFirstInstance");
      }

      this.backend.draw(var1, var2, var3, var4);
   }

   public void bindTexture(String var1, GpuTextureView var2, GpuSampler var3) {
      this.backend.bindTexture(var1, var2, var3);
   }

   public void setPipeline(RenderPipeline var1) {
      RenderPipeline var7 = var1;
      var1 = je.c(var7);
      ColorTargetState[] var2 = var1.getColorTargetStates();
      if (var2.length != this.colorAttachments.size()) {
         throw new IllegalStateException("Render pass color attachment count must match pipeline color target state count.");
      }

      for (int var3 = 0; var3 < this.colorAttachments.size(); var3++) {
         Attachment var4 = this.colorAttachments.get(var3);
         if (var4 != null) {
            ColorTargetState var5 = var2[var3];
            if (var5 == null || var5.format() != var4.textureView().texture().getFormat()) {
               throw new IllegalStateException("Render pass color attachment " + var3 + " format doesn't match pipeline format.");
            }
         }
      }

      this.backend.setPipeline(var1);
      b var6 = new b(false);
      var1 = var1;
      je.d(this);
      if (!var6.a()) {
         ;
      }
   }

   public void pushDebugGroup(Supplier<String> var1) {
      if (this.isClosed) {
         throw new IllegalStateException("Can't use a closed render pass");
      }

      this.pushedDebugGroups++;
      this.backend.pushDebugGroup(var1);
   }

   public void popDebugGroup() {
      if (this.isClosed) {
         throw new IllegalStateException("Can't use a closed render pass");
      }

      if (this.pushedDebugGroups == 0) {
         throw new IllegalStateException("Can't pop more debug groups than was pushed!");
      }

      this.pushedDebugGroups--;
      this.backend.popDebugGroup();
   }

   public void drawIndirect(GpuBufferSlice var1, int var2) {
      if (this.isClosed) {
         throw new IllegalStateException("Can't use a closed render pass");
      }

      if (!this.deviceFeatures.drawIndirect()) {
         throw new UnsupportedOperationException("device does not support drawIndirect");
      }

      if (var2 > 1 && !this.deviceFeatures.multiDrawIndirect()) {
         throw new UnsupportedOperationException("drawCount must be one when device does not support multiDrawIndirect");
      }

      if ((var1.buffer().usage() & 512) == 0) {
         throw new IllegalArgumentException("Indirect commands buffer must have GpuBuffer.USAGE_INDIRECT_PARAMETERS flag");
      }

      if (var1.length() < (long)var2 * VkDrawIndirectCommand.SIZEOF) {
         throw new IllegalArgumentException("Commands buffer is not large enough to hold requested draw count at the given offset");
      }

      if (var1.offset() % 4L != 0L) {
         throw new IllegalArgumentException("Commands offset must be multiple of 4");
      }

      this.backend.drawIndirect(var1, var2);
   }

   public void setIndexBuffer(GpuBuffer var1, IndexType var2) {
      this.backend.setIndexBuffer(var1, var2);
   }

   public void setVertexBuffer(int var1, GpuBufferSlice var2) {
      if (var1 < 0 || var1 >= 16) {
         throw new IllegalArgumentException("Vertex buffer slot is out of range: " + var1);
      }

      if (var2 != null && var2.buffer().isClosed()) {
         throw new IllegalStateException("Vertex buffer at slot " + var1 + " has been closed!");
      }

      if (var2 != null && (var2.buffer().usage() & 32) == 0) {
         throw new IllegalStateException("Vertex buffer at slot " + var1 + " doesn't have GpuBuffer.USAGE_VERTEX flag!");
      }

      this.backend.setVertexBuffer(var1, var2);
   }

   public void writeTimestamp(GpuQueryPool var1, int var2) {
      if (var2 >= 0 && var2 <= var1.size()) {
         this.backend.writeTimestamp(var1, var2);
      } else {
         throw new IllegalStateException("Index " + var2 + " is out of range for query pool of size " + var1.size());
      }
   }

   public void multiDraw(IntBuffer var1, int var2, int var3, int var4) {
      if (this.isClosed) {
         throw new IllegalStateException("Can't use a closed render pass");
      }

      if (!this.deviceFeatures.multiDrawDirectInterleaved()) {
         throw new UnsupportedOperationException("device does not support multiDrawDirectInterleaved");
      }

      if (var3 != 0 && !this.deviceFeatures.nonZeroFirstInstance()) {
         throw new UnsupportedOperationException("firstInstance must be zero on when device does not support nonZeroFirstInstance");
      }

      if (var4 > this.deviceLimits.maxMultiDrawDirectInterleavedDrawCount()) {
         throw new IllegalArgumentException("May not exceed maxMultiDrawDirectInterleavedDrawCount draws in a single multiDrawDirectInterleaved call");
      }

      if (var1.remaining() < var4 * 2) {
         throw new IllegalArgumentException("Not enough elements in drawParameters for drawCount draws");
      }

      this.backend.multiDraw(var1, var2, var3, var4);
   }

   public void multiDraw(IntBuffer var1, IntBuffer var2, int var3) {
      if (this.isClosed) {
         throw new IllegalStateException("Can't use a closed render pass");
      }

      if (!this.deviceFeatures.multiDrawDirectSeparate()) {
         throw new UnsupportedOperationException("device does not support multiDrawDirectSeparate");
      }

      if (var1.remaining() < var3) {
         throw new IllegalArgumentException("firstVertices does not contain enough elements for drawCount draws");
      }

      if (var2.remaining() < var3) {
         throw new IllegalArgumentException("vertexCounts does not contain enough elements for drawCount draws");
      }

      this.backend.multiDraw(var1, var2, var3);
   }

   public void setUniform(String var1, GpuBufferSlice var2) {
      int var3 = this.device.getDeviceInfo().limits().minUniformOffsetAlignment();
      if (var2.offset() % var3 > 0L) {
         throw new IllegalArgumentException("Uniform buffer offset must be aligned to " + var3);
      }

      this.backend.setUniform(var1, var2);
   }

   public void setUniform(String var1, GpuBuffer var2) {
      this.backend.setUniform(var1, var2);
   }

   public void multiDrawIndexed(IntBuffer var1, int var2, int var3, int var4) {
      if (this.isClosed) {
         throw new IllegalStateException("Can't use a closed render pass");
      }

      if (!this.deviceFeatures.multiDrawDirectInterleaved()) {
         throw new UnsupportedOperationException("device does not support multiDrawDirectInterleaved");
      }

      if (var3 != 0 && !this.deviceFeatures.nonZeroFirstInstance()) {
         throw new UnsupportedOperationException("firstInstance must be zero on when device does not support nonZeroFirstInstance");
      }

      if (var4 > this.deviceLimits.maxMultiDrawDirectInterleavedDrawCount()) {
         throw new IllegalArgumentException("May not exceed maxMultiDrawDirectInterleavedDrawCount draws in a single multiDrawDirectInterleaved call");
      }

      if (var1.remaining() < var4 * 3) {
         throw new IllegalArgumentException("Not enough elements in drawParameters for drawCount draws");
      }

      this.backend.multiDrawIndexed(var1, var2, var3, var4);
   }

   public void multiDrawIndexed(PointerBuffer var1, IntBuffer var2, IntBuffer var3, int var4) {
      if (this.isClosed) {
         throw new IllegalStateException("Can't use a closed render pass");
      }

      if (!this.deviceFeatures.multiDrawDirectSeparate()) {
         throw new UnsupportedOperationException("device does not support multiDrawDirectSeparate");
      }

      if (var1.remaining() < var4) {
         throw new IllegalArgumentException("firstIndexOffsets does not contain enough elements for drawCount draws");
      }

      if (var2.remaining() < var4) {
         throw new IllegalArgumentException("indexCounts does not contain enough elements for drawCount draws");
      }

      if (var3.remaining() < var4) {
         throw new IllegalArgumentException("vertexOffsets does not contain enough elements for drawCount draws");
      }

      this.backend.multiDrawIndexed(var1, var2, var3, var4);
   }

   public void drawIndexedIndirect(GpuBufferSlice var1, int var2) {
      if (this.isClosed) {
         throw new IllegalStateException("Can't use a closed render pass");
      }

      if (!this.deviceFeatures.drawIndirect()) {
         throw new UnsupportedOperationException("device does not support drawIndirect");
      }

      if (var2 > 1 && !this.deviceFeatures.multiDrawIndirect()) {
         throw new UnsupportedOperationException("drawCount must be one when device does not support multiDrawIndirect");
      }

      if ((var1.buffer().usage() & 512) == 0) {
         throw new IllegalArgumentException("Indirect commands buffer must have GpuBuffer.USAGE_INDIRECT_PARAMETERS flag");
      }

      if (var1.length() < (long)var2 * VkDrawIndexedIndirectCommand.SIZEOF) {
         throw new IllegalArgumentException("Commands buffer is not large enough to hold requested draw count at the given offset");
      }

      if (var1.offset() % 4L != 0L) {
         throw new IllegalArgumentException("Commands offset must be multiple of 4");
      }

      this.backend.drawIndexedIndirect(var1, var2);
   }

   public RenderPassBackend getBackend() {
      return this.backend;
   }

   public void drawIndexed(int var1, int var2, int var3, int var4, int var5) {
      if (this.isClosed) {
         throw new IllegalStateException("Can't use a closed render pass");
      }

      if (var5 != 0 && !this.deviceFeatures.nonZeroFirstInstance()) {
         throw new UnsupportedOperationException("firstInstance must be zero on when device does not support nonZeroFirstInstance");
      }

      this.backend.drawIndexed(var1, var2, var3, var4, var5);
   }

   public void disableScissor() {
      this.backend.disableScissor();
   }

   public void enableScissor(int var1, int var2, int var3, int var4) {
      if (var3 > 0 && var4 > 0) {
         if (var1 >= this.renderArea.x()
            && var2 >= this.renderArea.y()
            && var1 + var3 <= this.renderArea.x() + this.renderArea.width()
            && var2 + var4 <= this.renderArea.height()) {
            this.backend.enableScissor(var1, var2, var3, var4);
         } else {
            throw new IllegalArgumentException(
               "Scissor at " + var1 + ", " + var2 + " with size " + var3 + "x" + var4 + " is out of bounds for render area " + this.renderArea
            );
         }
      } else {
         throw new IllegalArgumentException("Scissor size must be >0, was " + var3 + "x" + var4);
      }
   }

   public <T> void drawMultipleIndexed(Collection<Draw<T>> var1, GpuBuffer var2, IndexType var3, Collection<String> var4, T var5) {
      if (this.isClosed) {
         throw new IllegalStateException("Can't use a closed render pass");
      }

      this.backend.drawMultipleIndexed(var1, var2, var3, var4, var5);
   }
}
