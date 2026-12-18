package com.mojang.blaze3d.opengl;

import a.ve;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.GpuFence;
import com.mojang.blaze3d.opengl.GlRenderPass.TextureViewAndSampler;
import com.mojang.blaze3d.opengl.GlTransientMemory.Fallback;
import com.mojang.blaze3d.opengl.GlTransientMemory.PersistentMapping;
import com.mojang.blaze3d.opengl.Uniform.Sampler;
import com.mojang.blaze3d.opengl.Uniform.Ubo;
import com.mojang.blaze3d.opengl.Uniform.Utb;
import com.mojang.blaze3d.opengl.VertexArrayCache.VertexArray;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.DepthStencilState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.BindGroupLayout.UniformDescription;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoderBackend;
import com.mojang.blaze3d.systems.GpuQueryPool;
import com.mojang.blaze3d.systems.RenderPassBackend;
import com.mojang.blaze3d.systems.RenderPassDescriptor;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.ScissorState;
import com.mojang.blaze3d.systems.TransientMemory;
import com.mojang.blaze3d.systems.RenderPass.Draw;
import com.mojang.blaze3d.systems.RenderPassDescriptor.Attachment;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.logging.LogUtils;
import java.lang.runtime.SwitchBootstraps;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import org.joml.Vector4fc;
import org.lwjgl.PointerBuffer;
import org.lwjgl.opengl.ARBBaseInstance;
import org.lwjgl.opengl.ARBDrawIndirect;
import org.lwjgl.opengl.ARBMultiDrawIndirect;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;

class GlCommandEncoder implements CommandEncoderBackend, AutoCloseable {
   private static final Logger LOGGER = LogUtils.getLogger();
   public static final int MAX_SUBMITS_IN_FLIGHT = 2;
   private static final long NO_FENCE = 0L;
   private final GlDevice device;
   private final GlTransientMemory transientMemory;
   private final long[] fences = new long[2];
   private long currentSubmitIndex = 2L;
   private final int readFbo;
   private final int drawFbo;
   private RenderPipeline lastPipeline;
   private GlProgram lastProgram;
   private VertexArray lastVertexArray;
   private final List<FrameBufferAttachment> renderPassColorTextures = new ArrayList<>();

   protected GlCommandEncoder(GlDevice var1) {
      this.device = var1;
      this.transientMemory = (GlTransientMemory)(var1.getDeviceInfo().features().persistentMapping()
         ? new PersistentMapping(var1, this)
         : new Fallback(var1, this));
      this.readFbo = var1.directStateAccess().createFrameBufferObject();
      this.drawFbo = var1.directStateAccess().createFrameBufferObject();
   }

   @Override
   public void close() {
      this.transientMemory.close();
   }

   public void submit() {
      this.fences[this.currentSubmitSlot()] = GL33C.glFenceSync(37143, 0);
      this.currentSubmitIndex++;
      if (!this.awaitSubmit(this.currentSubmitIndex - 2L, Long.MAX_VALUE)) {
         throw new IllegalStateException("Failed to wait for frame completion");
      }

      this.transientMemory.rotate();
   }

   public void clearColorAndDepthTextures(GpuTexture var1, Vector4fc var2, GpuTexture var3, double var4, int var6, int var7, int var8, int var9) {
      int var10 = this.device.frameBufferCache().getFbo(this.device.directStateAccess(), Collections.singletonList((GlTexture)var1), (GlTexture)var3);
      GlStateManager._glBindFramebuffer(36160, var10);
      GlStateManager._scissorBox(var6, var7, var8, var9);
      GlStateManager._enableScissorTest();
      GL33C.glClearDepth(var4);
      GL33C.glClearColor(var2.x(), var2.y(), var2.z(), var2.w());
      GlStateManager._depthMask(true);
      GlStateManager._colorMask(15);
      GlStateManager._clear(16640);
      GlStateManager._glBindFramebuffer(36160, 0);
   }

   public void clearColorAndDepthTextures(GpuTexture var1, Vector4fc var2, GpuTexture var3, double var4) {
      int var6 = this.device.frameBufferCache().getFbo(this.device.directStateAccess(), Collections.singletonList((GlTexture)var1), (GlTexture)var3);
      GlStateManager._glBindFramebuffer(36160, var6);
      GlStateManager._disableScissorTest();
      GL33C.glClearDepth(var4);
      GL33C.glClearColor(var2.x(), var2.y(), var2.z(), var2.w());
      GlStateManager._depthMask(true);
      GlStateManager._colorMask(15);
      GlStateManager._clear(16640);
      GlStateManager._glBindFramebuffer(36160, 0);
   }

   public GpuFence createFence() {
      return new GlFence(this);
   }

   private void drawFromBuffers(GlRenderPass var1, int var2, int var3, int var4, IndexType var5, GlRenderPipeline var6, int var7, int var8) {
      if (var5 != null) {
         GlStateManager._glBindBuffer(34963, ((GlBuffer)var1.indexBuffer).handle());
         if (var8 > 0) {
            ARBBaseInstance.glDrawElementsInstancedBaseVertexBaseInstance(
               GlConst.toGl(var6.info().getPrimitiveTopology()), var4, GlConst.toGl(var5), (long)var3 * var5.bytes, var7, var2, var8
            );
         } else {
            GL33C.glDrawElementsInstancedBaseVertex(
               GlConst.toGl(var6.info().getPrimitiveTopology()), var4, GlConst.toGl(var5), (long)var3 * var5.bytes, var7, var2
            );
         }
      } else if (var8 > 0) {
         ARBBaseInstance.glDrawArraysInstancedBaseInstance(GlConst.toGl(var6.info().getPrimitiveTopology()), var2, var4, var7, var8);
      } else {
         GL33C.glDrawArraysInstanced(GlConst.toGl(var6.info().getPrimitiveTopology()), var2, var4, var7);
      }
   }

   public TransientMemory transientMemory() {
      return this.transientMemory;
   }

   public int currentSubmitSlot() {
      return (int)(this.currentSubmitIndex % 2L);
   }

   public void copyTextureToBuffer(GpuTexture var1, GpuBuffer var2, long var3, Runnable var5, int var6) {
      this.copyTextureToBuffer(var1, var2, var3, var5, var6, 0, 0, var1.getWidth(var6), var1.getHeight(var6));
   }

   public void copyTextureToBuffer(GpuTexture var1, GpuBuffer var2, long var3, Runnable var5, int var6, int var7, int var8, int var9, int var10) {
      ((GlBuffer)var2).checkCanBeUsed();
      GlStateManager.clearGlErrors();
      this.device.directStateAccess().bindFrameBufferTextures(this.readFbo, ((GlTexture)var1).glId(), 0, var6, 36008);
      GlStateManager._glBindBuffer(35051, ((GlBuffer)var2).handle());
      GlStateManager._pixelStore(3330, var9);
      GlStateManager._readPixels(var7, var8, var9, var10, GlConst.toGlExternalId(var1.getFormat()), GlConst.toGlType(var1.getFormat()), var3);
      RenderSystem.queueFencedTask(var5);
      GlStateManager._glFramebufferTexture2D(36008, 36064, 3553, 0, var6);
      GlStateManager._glBindFramebuffer(36008, 0);
      GlStateManager._glBindBuffer(35051, 0);
      int var11 = GlStateManager._getError();
      if (var11 != 0) {
         throw new IllegalStateException("Couldn't perform copyTobuffer for texture " + var1.getLabel() + ": GL error " + var11);
      }
   }

   public boolean awaitSubmit(long var1, long var3) {
      if (this.currentSubmitIndex > var1 + 2L) {
         return true;
      }

      if (var1 == this.currentSubmitIndex) {
         if (var3 == 0L) {
            return false;
         } else {
            throw new IllegalStateException("Cannot wait on a fence for the current submit");
         }
      } else {
         int var5 = (int)(var1 % 2L);
         long var6 = this.fences[var5];
         if (var6 == 0L) {
            return true;
         }

         int var8 = GlStateManager._glClientWaitSync(var6, 1, var3);
         if (var8 == 37147) {
            return false;
         }

         if (var8 == 37149) {
            throw new IllegalStateException("Failed to complete GPU fence: " + GlStateManager._getError());
         }

         GL33C.glDeleteSync(this.fences[var5]);
         this.fences[var5] = 0L;
         return true;
      }
   }

   public long currentSubmitIndex() {
      return this.currentSubmitIndex;
   }

   public void writeTimestamp(GpuQueryPool var1, int var2) {
      ((GlQueryPool)var1).writeTimestamp(var2);
   }

   private void applyPipelineState(RenderPipeline var1) {
      if (this.lastPipeline != var1) {
         this.lastPipeline = var1;
         DepthStencilState var2 = var1.getDepthStencilState();
         if (var2 != null) {
            GlStateManager._enableDepthTest();
            GlStateManager._depthFunc(GlConst.toGl(var2.depthTest()));
            GlStateManager._depthMask(var2.writeDepth());
            if (var2.depthBiasConstant() == 0.0F && var2.depthBiasScaleFactor() == 0.0F) {
               GlStateManager._disablePolygonOffset();
            } else {
               GlStateManager._polygonOffset(var2.depthBiasScaleFactor(), var2.depthBiasConstant());
               GlStateManager._enablePolygonOffset();
            }
         } else {
            GlStateManager._disableDepthTest();
            GlStateManager._depthMask(false);
            GlStateManager._disablePolygonOffset();
         }

         if (var1.isCull()) {
            GlStateManager._enableCull();
         } else {
            GlStateManager._disableCull();
         }

         ColorTargetState[] var3 = var1.getColorTargetStates();

         for (int var4 = 0; var4 < var3.length; var4++) {
            ColorTargetState var5 = var3[var4];
            if (var5 != null) {
               if (var5.blendFunction().isPresent()) {
                  GlStateManager._enableBlend(var4);
                  BlendFunction var6 = (BlendFunction)var5.blendFunction().get();
                  GlStateManager._blendFuncSeparate(
                     GlConst.toGl(var6.color().sourceFactor()),
                     GlConst.toGl(var6.color().destFactor()),
                     GlConst.toGl(var6.alpha().sourceFactor()),
                     GlConst.toGl(var6.alpha().destFactor())
                  );
                  GlStateManager._blendEquationSeparate(GlConst.toGl(var6.color().op()), GlConst.toGl(var6.alpha().op()));
               } else {
                  GlStateManager._disableBlend(var4);
               }
            }
         }

         GlStateManager._polygonMode(1032, GlConst.toGl(var1.getPolygonMode()));

         for (int var7 = 0; var7 < var3.length; var7++) {
            ColorTargetState var8 = var3[var7];
            if (var8 != null) {
               GlStateManager._colorMask(var7, var8.writeMask());
            }
         }
      }
   }

   private void validateDraw(GlRenderPass var1, IndexType var2) {
      if (GlRenderPass.VALIDATION) {
         if (var2 != null) {
            if (var1.indexBuffer == null) {
               throw new IllegalStateException("Missing index buffer");
            }

            ((GlBuffer)var1.indexBuffer).checkCanBeUsed();
            if (var1.indexBuffer.isClosed()) {
               throw new IllegalStateException("Index buffer has been closed!");
            }

            if ((var1.indexBuffer.usage() & 64) == 0) {
               throw new IllegalStateException("Index buffer must have GpuBuffer.USAGE_INDEX!");
            }
         }

         GlRenderPipeline var3 = var1.pipeline;

         for (int var4 = 0; var4 < 16; var4++) {
            if (var1.vertexBuffers[var4] == null && var3 != null && var3.info().getVertexFormatBindings()[var4] != null) {
               throw new IllegalStateException("Vertex format contains elements but vertex buffer at slot " + var4 + " is null");
            }

            if (var1.vertexBuffers[var4] != null) {
               ((GlBuffer)var1.vertexBuffers[var4].buffer()).checkCanBeUsed();
            }
         }
      }
   }

   public void writeToBuffer(GpuBufferSlice var1, ByteBuffer var2) {
      GlBuffer var3 = (GlBuffer)var1.buffer();
      var3.checkCanBeUsed();
      this.device.directStateAccess().bufferSubData(var3.handle(), var1.offset(), var2, var3.usage());
   }

   public void writeToTexture(GpuTexture var1, ByteBuffer var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int var9;
      if ((var1.usage() & 16) != 0) {
         var9 = GlConst.CUBEMAP_TARGETS[var4 % 6];
         GL33C.glBindTexture(34067, ((GlTexture)var1).id);
      } else {
         var9 = 3553;
         GlStateManager._bindTexture(((GlTexture)var1).id);
      }

      GlStateManager._pixelStore(3314, var7);
      GlStateManager._pixelStore(3316, 0);
      GlStateManager._pixelStore(3315, 0);
      GpuFormat var10 = var1.getFormat();
      GlStateManager._pixelStore(3317, ve.g(var10));
      GlStateManager._texSubImage2D(var9, var3, var5, var6, var7, var8, GlConst.toGlExternalId(var1.getFormat()), 5121, var2);
   }

   public void presentTexture(GpuTextureView var1, int var2, int var3) {
      int var4 = Math.max(0, var3 - var1.getHeight(0));
      int var5 = Math.min(var2, var1.getWidth(0));
      int var6 = Math.min(var3, var1.getHeight(0));
      GlStateManager._disableScissorTest();
      GlStateManager._viewport(0, 0, var1.getWidth(0), var1.getHeight(0));
      GlStateManager._depthMask(true);
      GlStateManager._colorMask(15);
      this.device.directStateAccess().bindFrameBufferTextures(this.drawFbo, ((GlTexture)var1.texture()).glId(), 0, 0, 0);
      this.device.directStateAccess().blitFrameBuffers(this.drawFbo, 0, 0, 0, var5, var6, 0, var4, var5, var6 + var4, 16384, 9728);
   }

   protected <T> void executeDrawMultiple(GlRenderPass var1, Collection<Draw<T>> var2, GpuBuffer var3, IndexType var4, Collection<String> var5, T var6) {
      if (this.trySetup(var1, var5)) {
         if (var4 == null) {
            var4 = IndexType.SHORT;
         }

         for (Draw var8 : var2) {
            IndexType var9 = var8.indexType() == null ? var4 : var8.indexType();
            var1.setIndexBuffer(var8.indexBuffer() == null ? var3 : var8.indexBuffer(), var9);
            var1.setVertexBuffer(var8.slot(), var8.vertexBuffer().slice());
            if (GlRenderPass.VALIDATION) {
               if (var1.indexBuffer == null) {
                  throw new IllegalStateException("Missing index buffer");
               }

               ((GlBuffer)var1.indexBuffer).checkCanBeUsed();
               if (var1.indexBuffer.isClosed()) {
                  throw new IllegalStateException("Index buffer has been closed!");
               }

               if (var8.slot() < 0 || var8.slot() >= 16) {
                  throw new IllegalStateException("Vertex buffer slot must be between 0 and 16");
               }

               if (var1.vertexBuffers[var8.slot()] != null) {
                  ((GlBuffer)var1.vertexBuffers[var8.slot()].buffer()).checkCanBeUsed();
               }

               if (var1.vertexBuffers[var8.slot()] == null) {
                  throw new IllegalStateException("Missing vertex buffer at slot " + var8.slot());
               }

               if (var1.vertexBuffers[var8.slot()].buffer().isClosed()) {
                  throw new IllegalStateException("Vertex buffer at slot " + var8.slot() + " has been closed!");
               }
            }

            BiConsumer var10 = var8.uniformUploaderConsumer();
            if (var10 != null) {
               var10.accept(var6, (var1x, var2x) -> {
                  ((GlBuffer)var2x.buffer()).checkCanBeUsed();
                  if (var1.pipeline.program().getUniform(var1x) instanceof Ubo var3x) {
                     Ubo var10000 = var3x;

                     try {
                        var9x = var10000.blockBinding();
                     } catch (Throwable var8x) {
                        throw new MatchException(var8x.toString(), var8x);
                     }

                     int var6x = var9x;
                     if (true) {
                        int var4x = var6x;
                        GL33C.glBindBufferRange(35345, var4x, ((GlBuffer)var2x.buffer()).handle(), var2x.offset(), var2x.length());
                     }
                  }
               });
            }

            if (var1.vertexBufferDirty) {
               this.lastVertexArray = this.device.vertexArrayCache().bindVertexArray(var1.pipeline.info().getVertexFormatBindings(), var1.vertexBuffers, null);
               var1.vertexBufferDirty = false;
            }

            this.drawFromBuffers(var1, var8.baseVertex(), var8.firstIndex(), var8.indexCount(), var9, var1.pipeline, 1, 0);
         }
      }
   }

   public void clearColorTexture(GpuTexture var1, Vector4fc var2) {
      this.device.directStateAccess().bindFrameBufferTextures(this.drawFbo, ((GlTexture)var1).id, 0, 0, 36160);
      GL33C.glClearColor(var2.x(), var2.y(), var2.z(), var2.w());
      GlStateManager._disableScissorTest();
      GlStateManager._colorMask(15);
      GlStateManager._clear(16384);
      GlStateManager._glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
      GlStateManager._glBindFramebuffer(36160, 0);
   }

   public void copyBufferToTexture(
      GpuBufferSlice var1, int var2, int var3, int var4, int var5, GpuTexture var6, int var7, int var8, int var9, int var10, int var11, int var12
   ) {
      int var13;
      if ((var6.usage() & 16) != 0) {
         var13 = GlConst.CUBEMAP_TARGETS[var12 % 6];
         GL33C.glBindTexture(34067, ((GlTexture)var6).id);
      } else {
         var13 = 3553;
         GlStateManager._bindTexture(((GlTexture)var6).id);
      }

      int var14 = var6.getFormat().blockSize();
      long var15 = var2 + (long)var3 * var4;
      long var17 = var15 * var14;
      GlBuffer var19 = (GlBuffer)var1.buffer();
      GlStateManager._glBindBuffer(35052, var19.handle());
      GlStateManager._pixelStore(3314, var4);
      GlStateManager._pixelStore(32878, var5);
      GlStateManager._pixelStore(3316, 0);
      GlStateManager._pixelStore(3315, 0);
      GlStateManager._pixelStore(3317, var6.getFormat().byteAlignment());
      GlStateManager._texSubImage2D(
         var13, var11, var7, var8, var9, var10, GlConst.toGlExternalId(var6.getFormat()), GlConst.toGlType(var6.getFormat()), var1.offset() + var17
      );
      GlStateManager._glBindBuffer(35052, 0);
   }

   protected void executeDraw(GlRenderPass var1, int var2, int var3, int var4, IndexType var5, int var6, int var7) {
      if (this.trySetup(var1, Collections.emptyList())) {
         this.validateDraw(var1, var5);
         this.lastVertexArray = this.device
            .vertexArrayCache()
            .bindVertexArray(var1.pipeline.info().getVertexFormatBindings(), var1.vertexBuffers, var1.vertexBufferDirty ? null : this.lastVertexArray);
         var1.vertexBufferDirty = false;
         this.drawFromBuffers(var1, var2, var3, var4, var5, var1.pipeline, var6, var7);
      }
   }

   public void clearDepthTexture(GpuTexture var1, double var2) {
      this.device.directStateAccess().bindFrameBufferTextures(this.drawFbo, 0, ((GlTexture)var1).id, 0, 36160);
      GL33C.glDrawBuffer(0);
      GL33C.glClearDepth(var2);
      GlStateManager._depthMask(true);
      GlStateManager._disableScissorTest();
      GlStateManager._clear(256);
      GL33C.glDrawBuffer(36064);
      GlStateManager._glFramebufferTexture2D(36160, 36096, 3553, 0, 0);
      GlStateManager._glBindFramebuffer(36160, 0);
   }

   public void copyTextureToTexture(GpuTexture var1, GpuTexture var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      GlStateManager.clearGlErrors();
      GlStateManager._disableScissorTest();
      boolean var10 = var1.getFormat().hasDepthAspect();
      int var11 = ((GlTexture)var1).glId();
      int var12 = ((GlTexture)var2).glId();
      this.device.directStateAccess().bindFrameBufferTextures(this.readFbo, var10 ? 0 : var11, var10 ? var11 : 0, 0, 0);
      this.device.directStateAccess().bindFrameBufferTextures(this.drawFbo, var10 ? 0 : var12, var10 ? var12 : 0, 0, 0);
      this.device.directStateAccess().blitFrameBuffers(this.readFbo, this.drawFbo, var6, var7, var8, var9, var4, var5, var8, var9, var10 ? 256 : 16384, 9728);
      int var13 = GlStateManager._getError();
      if (var13 != 0) {
         throw new IllegalStateException("Couldn't perform copyToTexture for texture " + var1.getLabel() + " to " + var2.getLabel() + ": GL error " + var13);
      }
   }

   protected void executeDrawIndirect(GlRenderPass var1, IndexType var2, GlBuffer var3, long var4, int var6) {
      if (this.trySetup(var1, Collections.emptyList())) {
         this.validateDraw(var1, var2);
         this.lastVertexArray = this.device
            .vertexArrayCache()
            .bindVertexArray(var1.pipeline.info().getVertexFormatBindings(), var1.vertexBuffers, var1.vertexBufferDirty ? null : this.lastVertexArray);
         var1.vertexBufferDirty = false;
         GlStateManager._glBindBuffer(36671, var3.handle());
         if (var2 == null) {
            if (var6 > 1) {
               ARBMultiDrawIndirect.glMultiDrawArraysIndirect(GlConst.toGl(var1.pipeline.info().getPrimitiveTopology()), var4, var6, 0);
            } else {
               ARBDrawIndirect.glDrawArraysIndirect(GlConst.toGl(var1.pipeline.info().getPrimitiveTopology()), var4);
            }
         } else {
            GlStateManager._glBindBuffer(34963, ((GlBuffer)var1.indexBuffer).handle());
            if (var6 > 1) {
               ARBMultiDrawIndirect.glMultiDrawElementsIndirect(GlConst.toGl(var1.pipeline.info().getPrimitiveTopology()), GlConst.toGl(var2), var4, var6, 0);
            } else {
               ARBDrawIndirect.glDrawElementsIndirect(GlConst.toGl(var1.pipeline.info().getPrimitiveTopology()), GlConst.toGl(var2), var4);
            }
         }
      }
   }

   public RenderPassBackend createRenderPass(RenderPassDescriptor var1) {
      this.device.debugLabels().pushDebugGroup(var1.label());
      List var2 = var1.colorAttachments();
      this.renderPassColorTextures.clear();

      for (Attachment var4 : var2) {
         this.renderPassColorTextures.add(var4 != null ? (GlTextureView)var4.textureView() : null);
      }

      Attachment var10 = var1.depthAttachment();
      int var11 = this.device
         .frameBufferCache()
         .getFbo(this.device.directStateAccess(), this.renderPassColorTextures, var10 == null ? null : (GlTextureView)var10.textureView());
      GlStateManager._glBindFramebuffer(36160, var11);
      assert var1.renderArea != null;
      GlStateManager._enableScissorTest();
      GlStateManager._scissorBox(var1.renderArea.x(), var1.renderArea.y(), var1.renderArea.width(), var1.renderArea.height());

      for (int var5 = 0; var5 < var2.size(); var5++) {
         Attachment var6 = (Attachment)var2.get(var5);
         if (var6 != null) {
            Optional var7 = (Optional)var6.clearValue();
            if (var7.isPresent()) {
               GlStateManager._colorMask(var5, 15);
               GlStateManager._clearBuffer(var5, (Vector4fc)var7.get());
            }
         }
      }

      if (var10 != null) {
         OptionalDouble var12 = (OptionalDouble)var10.clearValue();
         if (var12.isPresent()) {
            GlStateManager._depthMask(true);
            GlStateManager._clearBuffer(var12.getAsDouble());
         }
      }

      int var13 = 0;
      int var14 = 0;
      if (!var2.isEmpty()) {
         for (Attachment var8 : var2) {
            if (var8 != null) {
               GpuTextureView var9 = var8.textureView();
               var13 = var9.getWidth(0);
               var14 = var9.getHeight(0);
            }
         }
      } else if (var10 != null) {
         var13 = var10.textureView().getWidth(0);
         var14 = var10.textureView().getHeight(0);
      }

      GlStateManager._viewport(0, 0, var13, var14);
      this.lastPipeline = null;
      ScissorState var16 = new ScissorState();
      var16.enable(var1.renderArea.x(), var1.renderArea.y(), var1.renderArea.width(), var1.renderArea.height());
      return new GlRenderPass(this, this.device, var10 != null, this.renderPassColorTextures.size(), var16);
   }

   public void executeDraws(GlRenderPass var1, IndexType var2, PointerBuffer var3, IntBuffer var4, IntBuffer var5, int var6) {
      if (this.trySetup(var1, Collections.emptyList())) {
         this.validateDraw(var1, var2);
         this.lastVertexArray = this.device
            .vertexArrayCache()
            .bindVertexArray(var1.pipeline.info().getVertexFormatBindings(), var1.vertexBuffers, var1.vertexBufferDirty ? null : this.lastVertexArray);
         var1.vertexBufferDirty = false;
         if (var2 == null) {
            GL33C.nglMultiDrawArrays(GlConst.toGl(var1.pipeline.info().getPrimitiveTopology()), MemoryUtil.memAddress(var5), MemoryUtil.memAddress(var4), var6);
         } else {
            GlStateManager._glBindBuffer(34963, ((GlBuffer)var1.indexBuffer).handle());
            assert var3 != null;
            GL33C.nglMultiDrawElementsBaseVertex(
               GlConst.toGl(var1.pipeline.info().getPrimitiveTopology()),
               MemoryUtil.memAddress(var4),
               GlConst.toGl(var2),
               MemoryUtil.memAddress(var3),
               var6,
               MemoryUtil.memAddress(var5)
            );
         }
      }
   }

   public void copyToBuffer(GpuBufferSlice var1, GpuBufferSlice var2) {
      GlBuffer var3 = (GlBuffer)var1.buffer();
      GlBuffer var4 = (GlBuffer)var2.buffer();
      var3.checkCanBeUsed();
      var4.checkCanBeUsed();
      this.device.directStateAccess().copyBufferSubData(var3.handle(), var4.handle(), var1.offset(), var2.offset(), var1.length());
   }

   public void submitRenderPass() {
      GlStateManager._glBindFramebuffer(36160, 0);
      this.device.debugLabels().popDebugGroup();
   }

   private boolean trySetup(GlRenderPass var1, Collection<String> var2) {
      if (GlRenderPass.VALIDATION) {
         if (var1.pipeline == null) {
            throw new IllegalStateException("Can't draw without a render pipeline");
         }

         if (var1.pipeline.program() == GlProgram.INVALID_PROGRAM) {
            throw new IllegalStateException("Pipeline contains invalid shader program");
         }

         for (UniformDescription var4 : BindGroupLayout.flattenUniforms(var1.pipeline.info().getBindGroupLayouts())) {
            GpuBufferSlice var5 = (GpuBufferSlice)var1.uniforms.get(var4.name());
            if (!var2.contains(var4.name())) {
               if (var5 == null) {
                  throw new IllegalStateException("Missing uniform " + var4.name() + " (should be " + var4.type() + ")");
               }

               ((GlBuffer)var5.buffer()).checkCanBeUsed();
               if (var4.type() == UniformType.UNIFORM_BUFFER) {
                  if (var5.buffer().isClosed()) {
                     throw new IllegalStateException("Uniform buffer " + var4.name() + " is already closed");
                  }

                  if ((var5.buffer().usage() & 128) == 0) {
                     throw new IllegalStateException("Uniform buffer " + var4.name() + " must have GpuBuffer.USAGE_UNIFORM");
                  }
               }

               if (var4.type() == UniformType.TEXEL_BUFFER) {
                  if (var5.offset() != 0L || var5.length() != var5.buffer().size()) {
                     throw new IllegalStateException("Uniform texel buffers do not support a slice of a buffer, must be entire buffer");
                  }

                  if ((var5.buffer().usage() & 256) == 0) {
                     throw new IllegalStateException("Uniform texel buffer " + var4.name() + " must have GpuBuffer.USAGE_UNIFORM_TEXEL_BUFFER");
                  }

                  if (var4.gpuFormat() == null) {
                     throw new IllegalStateException("Invalid uniform texel buffer " + var4.name() + " (missing a texture format)");
                  }
               }
            }
         }

         for (Entry var35 : var1.pipeline.program().getUniforms().entrySet()) {
            if (var35.getValue() instanceof Sampler) {
               String var37 = (String)var35.getKey();
               TextureViewAndSampler var6 = (TextureViewAndSampler)var1.samplers.get(var37);
               if (var6 == null) {
                  throw new IllegalStateException("Missing sampler " + var37);
               }

               GlTextureView var7 = var6.view();
               if (var7.isClosed()) {
                  throw new IllegalStateException("Texture view " + var37 + " (" + var7.texture().getLabel() + ") has been closed!");
               }

               if ((var7.texture().usage() & 4) == 0) {
                  throw new IllegalStateException("Texture view " + var37 + " (" + var7.texture().getLabel() + ") must have USAGE_TEXTURE_BINDING!");
               }

               if (var6.sampler().isClosed()) {
                  throw new IllegalStateException("Sampler for " + var37 + " (" + var7.texture().getLabel() + ") has been closed!");
               }
            }
         }

         if (var1.pipeline.info().wantsDepthTexture() && !var1.hasDepthTexture()) {
            LOGGER.warn("Render pipeline {} wants a depth texture but none was provided - this is probably a bug", var1.pipeline.info().getLocation());
         }
      } else if (var1.pipeline == null || var1.pipeline.program() == GlProgram.INVALID_PROGRAM) {
         return false;
      }

      RenderPipeline var34 = var1.pipeline.info();
      GlProgram var36 = var1.pipeline.program();
      this.applyPipelineState(var34);
      boolean var38 = this.lastProgram != var36;
      if (var38) {
         GlStateManager._glUseProgram(var36.getProgramId());
         this.lastProgram = var36;
      }

      label213:
      for (Entry var41 : var36.getUniforms().entrySet()) {
         String var8 = (String)var41.getKey();
         boolean var9 = var1.dirtyUniforms.contains(var8);
         Uniform var10 = (Uniform)var41.getValue();
         byte var11 = 0;

         while (true) {
            switch (SwitchBootstraps.typeSwitch<"typeSwitch",Ubo,Utb,Sampler>(var10, var11)) {
               case 0:
                  Ubo var12 = (Ubo)var10;
                  Ubo var63 = var12;

                  try {
                     var64 = var63.blockBinding();
                  } catch (Throwable var32) {
                     throw new MatchException(var32.toString(), var32);
                  }

                  int var43 = var64;
                  if (true) {
                     int var13 = var43;
                     if (var9) {
                        GpuBufferSlice var44 = (GpuBufferSlice)var1.uniforms.get(var8);
                        GL33C.glBindBufferRange(35345, var13, ((GlBuffer)var44.buffer()).handle(), var44.offset(), var44.length());
                     }
                     continue label213;
                  }

                  var11 = 1;
                  break;
               case 1:
                  Utb var14 = (Utb)var10;
                  Utb var55 = var14;

                  try {
                     var56 = var55.location();
                  } catch (Throwable var31) {
                     throw new MatchException(var31.toString(), var31);
                  }

                  int var45 = var56;
                  if (true) {
                     int var15 = var45;
                     var55 = var14;

                     try {
                        var58 = var55.samplerIndex();
                     } catch (Throwable var30) {
                        throw new MatchException(var30.toString(), var30);
                     }

                     var45 = var58;
                     if (true) {
                        int var16 = var45;
                        var55 = var14;

                        try {
                           var60 = var55.format();
                        } catch (Throwable var29) {
                           throw new MatchException(var29.toString(), var29);
                        }

                        GpuFormat var47 = var60;
                        GpuFormat var17 = var47;
                        var55 = var14;

                        try {
                           var62 = var55.texture();
                        } catch (Throwable var28) {
                           throw new MatchException(var28.toString(), var28);
                        }

                        var45 = var62;
                        if (true) {
                           int var18 = var45;
                           if (var38 || var9) {
                              GlStateManager._glUniform1i(var15, var16);
                           }

                           GlStateManager._activeTexture(33984 + var16);
                           GL33C.glBindTexture(35882, var18);
                           if (var9) {
                              GpuBufferSlice var49 = (GpuBufferSlice)var1.uniforms.get(var8);
                              GL33C.glTexBuffer(35882, GlConst.toGlInternalId(var17), ((GlBuffer)var49.buffer()).handle());
                           }
                           continue label213;
                        }
                     }
                  }

                  var11 = 2;
                  break;
               case 2:
                  Sampler var19 = (Sampler)var10;
                  Sampler var10000 = var19;

                  try {
                     var52 = var10000.location();
                  } catch (Throwable var27) {
                     throw new MatchException(var27.toString(), var27);
                  }

                  int var22 = var52;
                  if (true) {
                     int var20 = var22;
                     var10000 = var19;

                     try {
                        var54 = var10000.samplerIndex();
                     } catch (Throwable var26) {
                        throw new MatchException(var26.toString(), var26);
                     }

                     var22 = var54;
                     if (true) {
                        int var21 = var22;
                        TextureViewAndSampler var51 = (TextureViewAndSampler)var1.samplers.get(var8);
                        if (var51 == null) {
                           continue label213;
                        }

                        GlTextureView var23 = var51.view();
                        if (var38 || var9) {
                           GlStateManager._glUniform1i(var20, var21);
                        }

                        GlStateManager._activeTexture(33984 + var21);
                        GlTexture var24 = var23.texture();
                        char var25;
                        if ((var24.usage() & 16) != 0) {
                           var25 = '蔓';
                           GL33C.glBindTexture(34067, var24.id);
                        } else {
                           var25 = 3553;
                           GlStateManager._bindTexture(var24.id);
                        }

                        GL33C.glBindSampler(var21, var51.sampler().getId());
                        GlStateManager._texParameter(var25, 33084, var23.baseMipLevel());
                        GlStateManager._texParameter(var25, 33085, var23.baseMipLevel() + var23.mipLevels() - 1);
                        continue label213;
                     }
                  }

                  var11 = 3;
                  break;
               default:
                  throw new MatchException(null, null);
            }
         }
      }

      var1.dirtyUniforms.clear();
      int[] var40 = new int[var1.colorAttachmentCount];

      for (int var42 = 0; var42 < var1.colorAttachmentCount; var42++) {
         var40[var42] = 36064 + var42;
      }

      GL33C.glDrawBuffers(var40);
      if (var1.isScissorEnabled()) {
         GlStateManager._enableScissorTest();
         GlStateManager._scissorBox(var1.getScissorX(), var1.getScissorY(), var1.getScissorWidth(), var1.getScissorHeight());
      } else {
         GlStateManager._disableScissorTest();
      }

      return true;
   }
}
