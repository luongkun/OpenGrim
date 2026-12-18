package a;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuFence;
import com.mojang.blaze3d.buffers.GpuBufferSlice.MappedView;
import java.nio.ByteBuffer;
import java.util.function.Consumer;

record RJ(GpuBuffer TI, GpuFence u6, int wh, Consumer<ByteBuffer> QD) {
   boolean X() {
      if (!this.u6.awaitCompletion(0L)) {
         return false;
      }

      try {
         MappedView var1 = this.TI.map(true, false);

         try {
            ByteBuffer var2 = var1.data().duplicate();
            var2.limit(Math.min(this.wh, var2.remaining()));
            this.QD.accept(var2);
         } catch (Throwable var9) {
            if (var1 != null) {
               try {
                  var1.close();
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }
            }

            throw var9;
         }

         if (var1 != null) {
            var1.close();
         }
      } finally {
         this.B();
      }

      return true;
   }

   void B() {
      this.u6.close();
      if (!this.TI.isClosed()) {
         this.TI.close();
      }
   }
}
