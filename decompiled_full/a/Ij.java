package a;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import java.util.function.Consumer;
import org.jspecify.annotations.Nullable;

class Ij implements Rn {
   private @Nullable RenderPipeline S;
   private @Nullable Gg O;
   private int N;
   private @Nullable Consumer<RenderPass> A;

   private Ij() {
   }

   private Ij t(Object[] var1) {
      this.S = (RenderPipeline)var1[0];
      this.O = (Gg)var1[1];
      this.N = (Integer)var1[2];
      this.A = (Consumer<RenderPass>)var1[3];
      return this;
   }

   @Override
   public void k() {
      C.l(this.S, this.O, this.S.getPrimitiveTopology(), this.N, this.A);
   }
}
