package a;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.vertex.MeshData;
import java.util.function.Consumer;

record sK(DV o1, RenderPipeline fW, MeshData QE, Integer tl, Consumer<RenderPass> l_) implements C0J {
   public sK(DV var1, RenderPipeline var2, MeshData var3, Consumer<RenderPass> var4) {
      this(var1, var2, var3, null, var4);
   }

   @Override
   public vn a() {
      return vn.F;
   }

   @Override
   public void k() {
      if (this.tl == null) {
         C.a(this.o1, this.fW, this.QE, this.l_);
      } else {
         C.Z(this.o1, this.fW, this.QE, this.tl, this.l_);
      }
   }
}
