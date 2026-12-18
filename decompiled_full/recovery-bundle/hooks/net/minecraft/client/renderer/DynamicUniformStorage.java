package net.minecraft.client.renderer;

import a.Li;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.GpuBufferSlice.MappedView;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;
import net.minecraft.util.Mth;
import org.slf4j.Logger;

public class DynamicUniformStorage<T extends DynamicUniform> implements AutoCloseable {
   private static final Logger LOGGER = LogUtils.getLogger();
   private final List<MappableRingBuffer> oldBuffers = new ArrayList<>();
   private final int blockSize;
   private MappableRingBuffer ringBuffer;
   private int nextBlock;
   private int capacity;
   private T lastUniform;
   private final String label;

   public DynamicUniformStorage(String var1, int var2, int var3) {
      GpuDevice var4 = RenderSystem.getDevice();
      this.blockSize = Mth.roundToward(var2, var4.getDeviceInfo().limits().minUniformOffsetAlignment());
      this.capacity = Mth.smallestEncompassingPowerOfTwo(var3);
      this.nextBlock = 0;
      this.ringBuffer = new MappableRingBuffer(() -> var1 + " x" + this.blockSize, 130, this.blockSize * this.capacity);
      this.label = var1;
   }

   @Override
   public void close() {
      for (MappableRingBuffer var2 : this.oldBuffers) {
         var2.close();
      }

      this.ringBuffer.close();
   }

   public GpuBufferSlice writeUniform(T var1) {
      if (this.lastUniform != null && this.lastUniform.equals(var1)) {
         return this.ringBuffer.currentBuffer().slice((this.nextBlock - 1) * this.blockSize, this.blockSize);
      }

      if (this.nextBlock >= this.capacity) {
         int var2 = this.capacity * 2;
         Logger var10000 = LOGGER;
         Object[] var8 = new Object[]{this.label, this.capacity, var2};
         String var7 = "Resizing {}, capacity limit of {} reached during a single frame. New capacity will be {}.";
         Logger var6 = var10000;
         Li.h(var6, var7, var8, this.label);
         this.resizeBuffers(var2);
      }

      int var11 = this.nextBlock * this.blockSize;
      MappedView var3 = this.ringBuffer.currentBuffer().slice(var11, this.blockSize).map(false, true);

      try {
         var1.write(var3.data());
      } catch (Throwable var10) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }
         }

         throw var10;
      }

      if (var3 != null) {
         var3.close();
      }

      this.nextBlock++;
      this.lastUniform = (T)var1;
      return this.ringBuffer.currentBuffer().slice(var11, this.blockSize);
   }

   public GpuBufferSlice[] writeUniforms(T[] var1) {
      if (var1.length == 0) {
         return new GpuBufferSlice[0];
      }

      if (this.nextBlock + var1.length > this.capacity) {
         int var2 = Mth.smallestEncompassingPowerOfTwo(Math.max(this.capacity + 1, var1.length));
         Logger var10000 = LOGGER;
         Object[] var10 = new Object[]{this.label, this.capacity, var2};
         String var9 = "Resizing {}, capacity limit of {} reached during a single frame. New capacity will be {}.";
         Logger var8 = var10000;
         Li.h(var8, var9, var10, this.label);
         this.resizeBuffers(var2);
      }

      int var13 = this.nextBlock * this.blockSize;
      GpuBufferSlice[] var3 = new GpuBufferSlice[var1.length];
      MappedView var4 = this.ringBuffer.currentBuffer().slice(var13, var1.length * this.blockSize).map(false, true);

      try {
         ByteBuffer var5 = var4.data();

         for (int var6 = 0; var6 < var1.length; var6++) {
            DynamicUniform var7 = var1[var6];
            var3[var6] = this.ringBuffer.currentBuffer().slice(var13 + var6 * this.blockSize, this.blockSize);
            var5.position(var6 * this.blockSize);
            var7.write(var5);
         }
      } catch (Throwable var12) {
         if (var4 != null) {
            try {
               var4.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (var4 != null) {
         var4.close();
      }

      this.nextBlock += var1.length;
      this.lastUniform = (T)var1[var1.length - 1];
      return var3;
   }

   private void resizeBuffers(int var1) {
      this.capacity = var1;
      this.nextBlock = 0;
      this.lastUniform = null;
      this.oldBuffers.add(this.ringBuffer);
      this.ringBuffer = new MappableRingBuffer(() -> this.label + " x" + this.blockSize, 130, this.blockSize * this.capacity);
   }

   public void endFrame() {
      this.nextBlock = 0;
      this.lastUniform = null;
      this.ringBuffer.rotate();
      if (!this.oldBuffers.isEmpty()) {
         for (MappableRingBuffer var2 : this.oldBuffers) {
            var2.close();
         }

         this.oldBuffers.clear();
      }
   }
}
