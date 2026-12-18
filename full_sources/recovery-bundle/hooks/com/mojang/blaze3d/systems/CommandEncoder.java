package com.mojang.blaze3d.systems;

import a.F0;
import a.oR;
import b.b;
import com.mojang.blaze3d.GpuFormat.ComponentType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.GpuFence;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderPass.RenderArea;
import com.mojang.blaze3d.systems.RenderPassDescriptor.Attachment;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.logging.LogUtils;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Supplier;
import org.joml.Vector4fc;
import org.slf4j.Logger;

public class CommandEncoder {
   private static final Logger LOGGER = LogUtils.getLogger();
   private final GpuDeviceBackend device;
   private final CommandEncoderBackend backend;
   private boolean isInRenderPass;
   private final TracyGpuProfiler profiler;

   public CommandEncoder(TracyGpuProfiler var1, GpuDeviceBackend var2, CommandEncoderBackend var3) {
      this.profiler = var1;
      this.device = var2;
      this.backend = var3;
   }

   protected CommandEncoderBackend backend() {
      return this.backend;
   }

   public void submit() {
      new b(false);
      F0.w();
      new b(false);
      oR.p();
      this.backend.submit();
      if (this.profiler != null) {
         this.profiler.endFrame();
      }

      b var1 = new b(false);
      oR.K();
      if (!var1.a()) {
         ;
      }
   }

   public void clearColorAndDepthTextures(GpuTexture var1, Vector4fc var2, GpuTexture var3, double var4, int var6, int var7, int var8, int var9) {
      new b(false);
      F0.w();
      if (this.isInRenderPass) {
         throw new IllegalStateException("Close the existing render pass before creating a new one!");
      }

      this.verifyColorTexture(var1);
      this.verifyDepthTexture(var3);
      this.verifyRegion(var1, var6, var7, var8, var9);
      this.backend.clearColorAndDepthTextures(var1, var2, var3, var4, var6, var7, var8, var9);
   }

   public void clearColorAndDepthTextures(GpuTexture var1, Vector4fc var2, GpuTexture var3, double var4) {
      new b(false);
      F0.w();
      if (this.isInRenderPass) {
         throw new IllegalStateException("Close the existing render pass before creating a new one!");
      }

      this.verifyColorTexture(var1);
      this.verifyDepthTexture(var3);
      this.backend.clearColorAndDepthTextures(var1, var2, var3, var4);
   }

   public GpuFence createFence() {
      new b(false);
      F0.w();
      if (this.isInRenderPass) {
         throw new IllegalStateException("Close the existing render pass before performing additional commands");
      } else {
         return this.backend.createFence();
      }
   }

   public TransientMemory transientMemory() {
      return this.backend.transientMemory();
   }

   public void copyTextureToBuffer(GpuTexture var1, GpuBuffer var2, long var3, Runnable var5, int var6) {
      new b(false);
      F0.w();
      if (this.isInRenderPass) {
         throw new IllegalStateException("Close the existing render pass before performing additional commands");
      }

      this.backend.copyTextureToBuffer(var1, var2, var3, var5, var6);
   }

   public void copyTextureToBuffer(GpuTexture var1, GpuBuffer var2, long var3, Runnable var5, int var6, int var7, int var8, int var9, int var10) {
      new b(false);
      F0.w();
      if (this.isInRenderPass) {
         throw new IllegalStateException("Close the existing render pass before performing additional commands");
      }

      if (var6 >= 0 && var6 < var1.getMipLevels()) {
         if ((long)var9 * var10 * var1.getFormat().blockSize() + var3 > var2.size()) {
            throw new IllegalArgumentException(
               "Buffer of size "
                  + var2.size()
                  + " is not large enough to hold "
                  + var9
                  + "x"
                  + var10
                  + " pixels ("
                  + var1.getFormat().blockSize()
                  + " bytes each) starting from offset "
                  + var3
            );
         }

         if ((var1.usage() & 2) == 0) {
            throw new IllegalArgumentException("Texture needs USAGE_COPY_SRC to be a source for a copy");
         }

         if ((var2.usage() & 8) == 0) {
            throw new IllegalArgumentException("Buffer needs USAGE_COPY_DST to be a destination for a copy");
         }

         if (var7 + var9 > var1.getWidth(var6) || var8 + var10 > var1.getHeight(var6)) {
            throw new IllegalArgumentException(
               "Copy source texture ("
                  + var1.getWidth(var6)
                  + "x"
                  + var1.getHeight(var6)
                  + ") is not large enough to read a rectangle of "
                  + var9
                  + "x"
                  + var10
                  + " from "
                  + var7
                  + ","
                  + var8
            );
         }

         if (var1.isClosed()) {
            throw new IllegalStateException("Source texture is closed");
         }

         if (var2.isClosed()) {
            throw new IllegalStateException("Destination buffer is closed");
         }

         if (var1.getDepthOrLayers() > 1) {
            throw new UnsupportedOperationException("Textures with multiple depths or layers are not yet supported for copying");
         }

         this.backend.copyTextureToBuffer(var1, var2, var3, var5, var6, var7, var8, var9, var10);
      } else {
         throw new IllegalArgumentException("Invalid mipLevel " + var6 + ", must be >= 0 and < " + var1.getMipLevels());
      }
   }

   public void writeTimestamp(GpuQueryPool var1, int var2) {
      new b(false);
      F0.w();
      if (var2 >= 0 && var2 <= var1.size()) {
         this.backend.writeTimestamp(var1, var2);
      } else {
         throw new IllegalStateException("Index " + var2 + " is out of range for query pool of size " + var1.size());
      }
   }

   public void writeToBuffer(GpuBufferSlice var1, ByteBuffer var2) {
      new b(false);
      F0.w();
      if (this.isInRenderPass) {
         throw new IllegalStateException("Close the existing render pass before performing additional commands");
      }

      GpuBuffer var3 = var1.buffer();
      if (var3.isClosed()) {
         throw new IllegalStateException("Buffer already closed");
      }

      if ((var3.usage() & 8) == 0) {
         throw new IllegalStateException("Buffer needs USAGE_COPY_DST to be a destination for a copy");
      }

      int var4 = var2.remaining();
      if (var4 > var1.length()) {
         throw new IllegalArgumentException(
            "Cannot write more data than the slice allows (attempting to write " + var4 + " bytes into a slice of length " + var1.length() + ")"
         );
      }

      if (var1.length() + var1.offset() > var3.size()) {
         throw new IllegalArgumentException(
            "Cannot write more data than this buffer can hold (attempting to write "
               + var4
               + " bytes at offset "
               + var1.offset()
               + " to "
               + var3.size()
               + " size buffer)"
         );
      }

      this.backend.writeToBuffer(var1, var2);
   }

   public void writeToTexture(GpuTexture var1, NativeImage var2, int var3, int var4, int var5, int var6) {
      if (this.isInRenderPass) {
         throw new IllegalStateException("Close the existing render pass before performing additional commands");
      }

      if (var1.getFormat().componentType() != ComponentType.UNORM_8) {
         throw new IllegalArgumentException("Destination texture for NativeImage writes must have component type of UNORM_8");
      }

      if (var1.getFormat().componentCount() != var2.format().components()) {
         throw new IllegalArgumentException(
            "Destination(" + var1.getFormat() + ") texture for NativeImage(" + var2.format() + ") write must have channel count matching source"
         );
      }

      if (var3 >= 0 && var3 < var1.getMipLevels()) {
         if (var5 + var2.getWidth() > var1.getWidth(var3) || var6 + var2.getHeight() > var1.getHeight(var3)) {
            throw new IllegalArgumentException(
               "Dest texture ("
                  + var2.getWidth()
                  + "x"
                  + var2.getHeight()
                  + ") is not large enough to write a rectangle of "
                  + var2.getWidth()
                  + "x"
                  + var2.getHeight()
                  + " at "
                  + var5
                  + "x"
                  + var6
                  + " (at mip level "
                  + var3
                  + ")"
            );
         }

         if (var1.isClosed()) {
            throw new IllegalStateException("Destination texture is closed");
         }

         if ((var1.usage() & 1) == 0) {
            throw new IllegalStateException("Color texture must have USAGE_COPY_DST to be a destination for a write");
         }

         if (var4 >= var1.getDepthOrLayers()) {
            throw new UnsupportedOperationException("Depth or layer is out of range, must be >= 0 and < " + var1.getDepthOrLayers());
         }

         this.writeToTexture(var1, var2.getPixelBytes(), var3, var4, var5, var6, var2.getWidth(), var2.getHeight());
      } else {
         throw new IllegalArgumentException("Invalid mipLevel " + var3 + ", must be >= 0 and < " + var1.getMipLevels());
      }
   }

   public void writeToTexture(GpuTexture var1, ByteBuffer var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      new b(false);
      F0.w();
      if (this.isInRenderPass) {
         throw new IllegalStateException("Close the existing render pass before performing additional commands");
      }

      if (var3 >= 0 && var3 < var1.getMipLevels()) {
         if (var7 * var8 * var1.getFormat().blockSize() > var2.remaining()) {
            throw new IllegalArgumentException(
               "Copy would overrun the source buffer (remaining length of "
                  + var2.remaining()
                  + ", but copy is "
                  + var7
                  + "x"
                  + var8
                  + " of format "
                  + var1.getFormat()
                  + ")"
            );
         }

         if (var5 + var7 > var1.getWidth(var3) || var6 + var8 > var1.getHeight(var3)) {
            throw new IllegalArgumentException(
               "Dest texture ("
                  + var1.getWidth(var3)
                  + "x"
                  + var1.getHeight(var3)
                  + ") is not large enough to write a rectangle of "
                  + var7
                  + "x"
                  + var8
                  + " at "
                  + var5
                  + "x"
                  + var6
            );
         }

         if (var1.isClosed()) {
            throw new IllegalStateException("Destination texture is closed");
         }

         if ((var1.usage() & 1) == 0) {
            throw new IllegalStateException("Color texture must have USAGE_COPY_DST to be a destination for a write");
         }

         if (var4 >= var1.getDepthOrLayers()) {
            throw new UnsupportedOperationException("Depth or layer is out of range, must be >= 0 and < " + var1.getDepthOrLayers());
         }

         this.backend.writeToTexture(var1, var2, var3, var4, var5, var6, var7, var8);
      } else {
         throw new IllegalArgumentException("Invalid mipLevel, must be >= 0 and < " + var1.getMipLevels());
      }
   }

   public void writeToTexture(GpuTexture var1, NativeImage var2) {
      int var3 = var1.getWidth(0);
      int var4 = var1.getHeight(0);
      if (var2.getWidth() == var3 && var2.getHeight() == var4) {
         this.writeToTexture(var1, var2, 0, 0, 0, 0);
      } else {
         throw new IllegalArgumentException(
            "Cannot replace texture of size " + var3 + "x" + var4 + " with image of size " + var2.getWidth() + "x" + var2.getHeight()
         );
      }
   }

   public void clearColorTexture(GpuTexture var1, Vector4fc var2) {
      new b(false);
      F0.w();
      if (this.isInRenderPass) {
         throw new IllegalStateException("Close the existing render pass before creating a new one!");
      }

      this.verifyColorTexture(var1);
      this.backend.clearColorTexture(var1, var2);
   }

   public void copyBufferToTexture(
      GpuBufferSlice var1, int var2, int var3, int var4, int var5, GpuTexture var6, int var7, int var8, int var9, int var10, int var11, int var12
   ) {
      new b(false);
      F0.w();
      if (this.isInRenderPass) {
         throw new IllegalStateException("Close the existing render pass before performing additional commands");
      }

      if (var11 >= 0 && var11 < var6.getMipLevels()) {
         if (var2 + var9 > var4 || var3 + var10 > var5) {
            throw new IllegalArgumentException(
               "Copy source (" + var4 + "x" + var5 + ") is not large enough to read a rectangle of " + var9 + "x" + var10 + " from " + var2 + "x" + var3
            );
         }

         if ((long)var4 * var10 * var6.getFormat().blockSize() > var1.length()) {
            throw new IllegalArgumentException(
               "Copy would overrun the source buffer (remaining length of "
                  + var1.length()
                  + ", but copy is "
                  + var9
                  + "x"
                  + var10
                  + " of format "
                  + var6.getFormat()
                  + ")"
            );
         }

         if (var7 + var9 > var6.getWidth(var11) || var8 + var10 > var6.getHeight(var11)) {
            throw new IllegalArgumentException(
               "Dest texture ("
                  + var6.getWidth(var11)
                  + "x"
                  + var6.getHeight(var11)
                  + ") is not large enough to write a rectangle of "
                  + var9
                  + "x"
                  + var10
                  + " at "
                  + var7
                  + "x"
                  + var8
            );
         }

         if (var1.buffer().isClosed()) {
            throw new IllegalStateException("Source buffer is closed");
         }

         if ((var1.buffer().usage() & 16) == 0) {
            throw new IllegalStateException("Source buffer must have USAGE_COPY_SRC to be a source for a read");
         }

         if (var6.isClosed()) {
            throw new IllegalStateException("Destination texture is closed");
         }

         if ((var6.usage() & 1) == 0) {
            throw new IllegalStateException("Color texture must have USAGE_COPY_DST to be a destination for a write");
         }

         if (var12 >= var6.getDepthOrLayers()) {
            throw new UnsupportedOperationException("Depth or layer is out of range, must be >= 0 and < " + var6.getDepthOrLayers());
         }

         this.backend.copyBufferToTexture(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
      } else {
         throw new IllegalArgumentException("Invalid mipLevel, must be >= 0 and < " + var6.getMipLevels());
      }
   }

   public void clearDepthTexture(GpuTexture var1, double var2) {
      new b(false);
      F0.w();
      if (this.isInRenderPass) {
         throw new IllegalStateException("Close the existing render pass before creating a new one!");
      }

      this.verifyDepthTexture(var1);
      this.backend.clearDepthTexture(var1, var2);
   }

   public void copyTextureToTexture(GpuTexture var1, GpuTexture var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      new b(false);
      F0.w();
      if (this.isInRenderPass) {
         throw new IllegalStateException("Close the existing render pass before performing additional commands");
      }

      if (var3 >= 0 && var3 < var1.getMipLevels() && var3 < var2.getMipLevels()) {
         if (var4 + var8 > var2.getWidth(var3) || var5 + var9 > var2.getHeight(var3)) {
            throw new IllegalArgumentException(
               "Dest texture ("
                  + var2.getWidth(var3)
                  + "x"
                  + var2.getHeight(var3)
                  + ") is not large enough to write a rectangle of "
                  + var8
                  + "x"
                  + var9
                  + " at "
                  + var4
                  + "x"
                  + var5
            );
         }

         if (var6 + var8 > var1.getWidth(var3) || var7 + var9 > var1.getHeight(var3)) {
            throw new IllegalArgumentException(
               "Source texture ("
                  + var1.getWidth(var3)
                  + "x"
                  + var1.getHeight(var3)
                  + ") is not large enough to read a rectangle of "
                  + var8
                  + "x"
                  + var9
                  + " at "
                  + var6
                  + "x"
                  + var7
            );
         }

         if (var1.isClosed()) {
            throw new IllegalStateException("Source texture is closed");
         }

         if (var2.isClosed()) {
            throw new IllegalStateException("Destination texture is closed");
         }

         if ((var1.usage() & 2) == 0) {
            throw new IllegalArgumentException("Texture needs USAGE_COPY_SRC to be a source for a copy");
         }

         if ((var2.usage() & 1) == 0) {
            throw new IllegalArgumentException("Texture needs USAGE_COPY_DST to be a destination for a copy");
         }

         if (var1.getDepthOrLayers() > 1) {
            throw new UnsupportedOperationException("Textures with multiple depths or layers are not yet supported for copying");
         }

         if (var2.getDepthOrLayers() > 1) {
            throw new UnsupportedOperationException("Textures with multiple depths or layers are not yet supported for copying");
         }

         this.backend.copyTextureToTexture(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      } else {
         throw new IllegalArgumentException("Invalid mipLevel " + var3 + ", must be >= 0 and < " + var1.getMipLevels() + " and < " + var2.getMipLevels());
      }
   }

   public RenderPass createRenderPass(Supplier<String> var1, GpuTextureView var2, Optional<Vector4fc> var3) {
      return this.createRenderPass(var1, var2, var3, null, OptionalDouble.empty());
   }

   public RenderPass createRenderPass(Supplier<String> var1, GpuTextureView var2, Optional<Vector4fc> var3, GpuTextureView var4, OptionalDouble var5) {
      return this.createRenderPass(var1, var2, var3, var4, var5, new RenderArea(0, 0, var2.getWidth(0), var2.getHeight(0)));
   }

   public RenderPass createRenderPass(
      Supplier<String> var1, GpuTextureView var2, Optional<Vector4fc> var3, GpuTextureView var4, OptionalDouble var5, RenderArea var6
   ) {
      RenderPassDescriptor var7 = RenderPassDescriptor.create(var1).withColorAttachment(var2, var3);
      if (var4 != null) {
         var7.withDepthAttachment(var4, var5);
      }

      var7.withRenderArea(var6);
      return this.createRenderPass(var7);
   }

   public RenderPass createRenderPass(RenderPassDescriptor var1) {
      new b(false);
      F0.w();
      if (this.isInRenderPass) {
         throw new IllegalStateException("Close the existing render pass before creating a new one!");
      }

      int var2 = RenderSystem.getDevice().getDeviceInfo().limits().maxColorAttachments();
      int var3 = var1.colorAttachments.size();
      if (var3 > var2) {
         throw new IllegalStateException("Render pass created with " + var3 + " color attachments but device only supports " + var2);
      }

      int var4 = var3 + (var1.depthAttachment != null ? 1 : 0);
      if (var4 == 0) {
         throw new IllegalArgumentException("At least one attachment (depth or color) must be specified");
      }

      int var5;
      int var6;
      if (var3 != 0) {
         Attachment var7 = (Attachment)var1.colorAttachments.getFirst();
         assert var7 != null;
         var5 = var7.textureView().getWidth(0);
         var6 = var7.textureView().getHeight(0);
      } else {
         var5 = var1.depthAttachment.textureView().getWidth(0);
         var6 = var1.depthAttachment.textureView().getHeight(0);
      }

      if (var1.renderArea == null) {
         throw new IllegalArgumentException("RenderPassDescriptor.renderArea must be provided");
      }

      if (var1.renderArea.x() >= 0
         && var1.renderArea.y() >= 0
         && var1.renderArea.x() + var1.renderArea.width() <= var5
         && var1.renderArea.y() + var1.renderArea.height() <= var6) {
         for (int var11 = 0; var11 < var3; var11++) {
            Attachment var8 = (Attachment)var1.colorAttachments.get(var11);
            if (var8 != null) {
               GpuTextureView var9 = var8.textureView();
               if (var9.isClosed()) {
                  throw new IllegalStateException("Color texture " + var11 + " is closed");
               }

               if ((var9.texture().usage() & 8) == 0) {
                  throw new IllegalStateException("Color texture " + var11 + " must have USAGE_RENDER_ATTACHMENT");
               }

               if (var9.texture().getDepthOrLayers() > 1) {
                  throw new UnsupportedOperationException(
                     "Color texture " + var11 + ": Textures with multiple depths or layers are not yet supported as an attachment"
                  );
               }

               if (var9.getWidth(0) != var5 || var9.getHeight(0) != var6) {
                  throw new IllegalArgumentException(
                     "Color texture "
                        + var11
                        + ": size does not match expected attachment size. Is "
                        + var9.getWidth(0)
                        + "x"
                        + var9.getHeight(0)
                        + " expected "
                        + var5
                        + "x"
                        + var6
                  );
               }
            }
         }

         if (var1.depthAttachment != null) {
            GpuTextureView var12 = var1.depthAttachment.textureView();
            if (var12.isClosed()) {
               throw new IllegalStateException("Depth texture is closed");
            }

            if ((var12.texture().usage() & 8) == 0) {
               throw new IllegalStateException("Depth texture must have USAGE_RENDER_ATTACHMENT");
            }

            if (var12.texture().getDepthOrLayers() > 1) {
               throw new UnsupportedOperationException("Depth texture: Textures with multiple depths or layers are not yet supported as an attachment");
            }

            if (var12.getWidth(0) != var5 || var12.getHeight(0) != var6) {
               throw new IllegalArgumentException(
                  "Depth texture: size does not match expected attachment size. Is "
                     + var12.getWidth(0)
                     + "x"
                     + var12.getHeight(0)
                     + " expected "
                     + var5
                     + "x"
                     + var6
               );
            }
         }

         this.isInRenderPass = true;
         if (this.profiler != null) {
            this.profiler.pushZone(this, (String)var1.label().get());
         }

         return new RenderPass(this.backend.createRenderPass(var1), this.device, var1.colorAttachments, this::submitRenderPass, var1.renderArea);
      } else {
         throw new IllegalArgumentException("RenderPass render area " + var1.renderArea + " is out of bounds for texture of " + var5 + "x" + var6);
      }
   }

   public void copyToBuffer(GpuBufferSlice var1, GpuBufferSlice var2) {
      new b(false);
      F0.w();
      if (this.isInRenderPass) {
         throw new IllegalStateException("Close the existing render pass before performing additional commands");
      }

      GpuBuffer var3 = var1.buffer();
      if (var3.isClosed()) {
         throw new IllegalStateException("Source buffer already closed");
      }

      if ((var3.usage() & 16) == 0) {
         throw new IllegalStateException("Source buffer needs USAGE_COPY_SRC to be a source for a copy");
      }

      GpuBuffer var4 = var2.buffer();
      if (var4.isClosed()) {
         throw new IllegalStateException("Target buffer already closed");
      }

      if ((var4.usage() & 8) == 0) {
         throw new IllegalStateException("Target buffer needs USAGE_COPY_DST to be a destination for a copy");
      }

      if (var1.length() != var2.length()) {
         throw new IllegalArgumentException("Cannot copy from slice of size " + var1.length() + " to slice of size " + var2.length() + ", they must be equal");
      }

      if (var1.offset() + var1.length() > var3.size()) {
         throw new IllegalArgumentException(
            "Cannot copy more data than the source buffer holds (attempting to copy "
               + var1.length()
               + " bytes at offset "
               + var1.offset()
               + " from "
               + var3.size()
               + " size buffer)"
         );
      }

      if (var2.offset() + var2.length() > var4.size()) {
         throw new IllegalArgumentException(
            "Cannot copy more data than the target buffer can hold (attempting to copy "
               + var2.length()
               + " bytes at offset "
               + var2.offset()
               + " to "
               + var4.size()
               + " size buffer)"
         );
      }

      this.backend.copyToBuffer(var1, var2);
   }

   protected void submitRenderPass() {
      if (!this.isInRenderPass) {
         throw new IllegalStateException("Can't submit a render pass if one isn't open");
      }

      this.isInRenderPass = false;
      this.backend.submitRenderPass();
      if (this.profiler != null) {
         this.profiler.popZone(this);
      }
   }

   protected boolean isInRenderPass() {
      return this.isInRenderPass;
   }

   private void verifyColorTexture(GpuTexture var1) {
      if (!var1.getFormat().hasColorAspect()) {
         throw new IllegalStateException("Trying to clear a non-color texture as color");
      }

      if (var1.isClosed()) {
         throw new IllegalStateException("Color texture is closed");
      }

      if ((var1.usage() & 8) == 0) {
         throw new IllegalStateException("Color texture must have USAGE_RENDER_ATTACHMENT");
      }

      if ((var1.usage() & 1) == 0) {
         throw new IllegalStateException("Color texture must have USAGE_COPY_DST");
      }

      if (var1.getDepthOrLayers() > 1) {
         throw new UnsupportedOperationException("Clearing a texture with multiple layers or depths is not yet supported");
      }
   }

   private void verifyRegion(GpuTexture var1, int var2, int var3, int var4, int var5) {
      if (var2 < 0 || var2 >= var1.getWidth(0)) {
         throw new IllegalArgumentException("regionX should not be outside of the texture");
      }

      if (var3 < 0 || var3 >= var1.getHeight(0)) {
         throw new IllegalArgumentException("regionY should not be outside of the texture");
      }

      if (var4 <= 0) {
         throw new IllegalArgumentException("regionWidth should be greater than 0");
      }

      if (var2 + var4 > var1.getWidth(0)) {
         throw new IllegalArgumentException("regionWidth + regionX should be less than the texture width");
      }

      if (var5 <= 0) {
         throw new IllegalArgumentException("regionHeight should be greater than 0");
      }

      if (var3 + var5 > var1.getHeight(0)) {
         throw new IllegalArgumentException("regionWidth + regionX should be less than the texture height");
      }
   }

   private void verifyDepthTexture(GpuTexture var1) {
      if (!var1.getFormat().hasDepthAspect()) {
         throw new IllegalStateException("Trying to clear a non-depth texture as depth");
      }

      if (var1.isClosed()) {
         throw new IllegalStateException("Depth texture is closed");
      }

      if ((var1.usage() & 8) == 0) {
         throw new IllegalStateException("Depth texture must have USAGE_RENDER_ATTACHMENT");
      }

      if ((var1.usage() & 1) == 0) {
         throw new IllegalStateException("Depth texture must have USAGE_COPY_DST");
      }

      if (var1.getDepthOrLayers() > 1) {
         throw new UnsupportedOperationException("Clearing a texture with multiple layers or depths is not yet supported");
      }
   }
}
