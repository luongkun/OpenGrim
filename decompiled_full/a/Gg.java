package a;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;

public record Gg(GpuBuffer eS, long ts, int Kt, int KN) {
   public GpuBufferSlice K() {
      return this.eS.slice(this.ts, this.Kt);
   }
}
