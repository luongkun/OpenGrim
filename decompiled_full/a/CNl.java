package a;

import com.mojang.blaze3d.vertex.VertexConsumer;

record CNl(VertexConsumer TP, jm Mh) implements VertexConsumer {
   public VertexConsumer addVertex(float var1, float var2, float var3) {
      this.TP.addVertex(var1, var2, var3);
      return this;
   }

   public VertexConsumer setColor(int var1, int var2, int var3, int var4) {
      this.TP.setColor(this.Mh.o(var1), this.Mh.P(var2), this.Mh.z(var3), this.Mh.j(var4));
      return this;
   }

   public VertexConsumer setColor(int var1) {
      this.TP.setColor(this.Mh.H(var1));
      return this;
   }

   public VertexConsumer setUv(float var1, float var2) {
      this.TP.setUv(var1, var2);
      return this;
   }

   public VertexConsumer setUv1(int var1, int var2) {
      this.TP.setUv1(var1, var2);
      return this;
   }

   public VertexConsumer setUv2(int var1, int var2) {
      this.TP.setUv2(var1, var2);
      return this;
   }

   public VertexConsumer setNormal(float var1, float var2, float var3) {
      this.TP.setNormal(var1, var2, var3);
      return this;
   }

   public VertexConsumer setLineWidth(float var1) {
      this.TP.setLineWidth(var1);
      return this;
   }
}
