package a;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix4f;
import org.joml.Vector4f;

record CN0(bT eg, mz gD, od Jk, CFo ua) {
   void t(PoseStack var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      Matrix4f var8 = var1.last().pose();
      Vector4f var9 = var8.transform(new Vector4f(var2, var3, var4, 1.0F));
      Vector4f var10 = var8.transform(new Vector4f(var5, var6, var7, 1.0F));
      Cut var11 = a2.A(this.gD.x(var9.x(), var9.y(), var9.z()), this.gD.x(var10.x(), var10.y(), var10.z()));
      if (var11 != null) {
         this.eg.f(var11, this.Jk, this.ua);
      }
   }
}
