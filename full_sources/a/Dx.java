package a;

import com.mojang.blaze3d.vertex.BufferBuilder;
import org.jspecify.annotations.Nullable;

class Dx implements B7 {
   private @Nullable BufferBuilder J;

   private Dx() {
   }

   private Dx T(Object[] var1) {
      this.J = (BufferBuilder)var1[0];
      return this;
   }

   @Override
   public B7 h(float var1, float var2, float var3) {
      this.J.addVertex(var1, var2, var3);
      return this;
   }

   @Override
   public B7 K(iC var1, float var2, float var3) {
      this.J.addVertex(var1.n(var2, var3), var1.g(var2, var3), 0.0F);
      return this;
   }

   @Override
   public B7 c(g8 var1, float var2, float var3, float var4) {
      this.J.addVertex(var1.L(var2, var3, var4), var1.d(var2, var3, var4), var1.o(var2, var3, var4));
      return this;
   }

   @Override
   public B7 P(float var1, float var2) {
      this.J.setUv(var1, var2);
      return this;
   }

   @Override
   public B7 v(int var1) {
      this.J.setColor(var1);
      return this;
   }

   @Override
   public B7 v(float var1, float var2, float var3, float var4) {
      this.J.setColor(var1, var2, var3, var4);
      return this;
   }

   @Override
   public B7 n(int var1, int var2) {
      this.J.setUv2(var1, var2);
      return this;
   }
}
