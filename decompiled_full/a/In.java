package a;

import java.lang.invoke.MethodHandles;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2fc;
import org.joml.Quaternionf;

record In(Matrix3x2fc zc, EntityRenderState LD, float D4, Vec3 U5, Quaternionf HV, Quaternionf Hy, float Dv, float DW, float DJ, float Di) implements C0J {
   private static final long a = odd.Zt(MethodHandles.lookup().lookupClass());

   @Override
   public vn a() {
      return vn.F;
   }

   @Override
   public void k() {
      long var1 = a ^ 14364116417207L;
      long var3 = var1 ^ 36160804906458L;
      Matrix3x2fc var10000 = this.zc;
      EntityRenderState var10001 = this.LD;
      float var10002 = this.D4;
      Vec3 var10003 = this.U5;
      Quaternionf var10004 = this.HV;
      Quaternionf var10005 = this.Hy;
      float var10006 = this.Dv;
      float var10008 = this.DW;
      float var10009 = this.DJ;
      Object[] var10012 = new Object[]{null, null, null, null, null, null, null, null, null, null, this.Di};
      var10012[9] = var10009;
      var10012[8] = var10008;
      var10012[7] = var3;
      var10012[6] = var10006;
      var10012[5] = var10005;
      var10012[4] = var10004;
      var10012[3] = var10003;
      var10012[2] = var10002;
      var10012[1] = var10001;
      var10012[0] = var10000;
      CFk.m(var10012);
   }
}
