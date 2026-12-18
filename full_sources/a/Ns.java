package a;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.joml.Quaternionf;

public class Ns implements dQ<Ns> {
   private final _F s;
   private final Matrix3x2fc J;
   private final EntityRenderState I;
   private final float R;
   private final float W;
   private final float E;
   private final float F;
   private float g = 1.0F;
   private Vec3 N = Vec3.ZERO;
   private Quaternionf h = new Quaternionf();
   private Quaternionf V;

   private Ns(_F var1, Matrix3x2fc var2, EntityRenderState var3, float var4, float var5, float var6, float var7) {
      this.s = var1;
      this.J = new Matrix3x2f(var2);
      this.I = var3;
      this.R = var4;
      this.W = var5;
      this.E = var6;
      this.F = var7;
   }

   public static Ns D(_F var0, EntityRenderState var1, float var2, float var3, float var4, float var5) {
      return new Ns(var0, Vk.p(var0), var1, var2, var3, var4, var5);
   }

   public Ns b(float var1) {
      this.g = var1;
      return this;
   }

   public Ns L(Vec3 var1) {
      this.N = var1;
      return this;
   }

   public Ns b(float var1, float var2, float var3) {
      this.N = new Vec3(var1, var2, var3);
      return this;
   }

   public Ns W(Quaternionf var1) {
      this.h = new Quaternionf(var1);
      return this;
   }

   public Ns f(Quaternionf var1) {
      this.V = new Quaternionf(var1);
      return this;
   }

   public Ns A() {
      _F var10000;
      In var10001;
      In var10002;
      Matrix3x2fc var10003;
      EntityRenderState var10004;
      float var10005;
      Vec3 var10006;
      Quaternionf var10007;
      Quaternionf var10008;
      label16: {
         try {
            var10000 = this.s;
            var10001 = new In;
            var10002 = var10001;
            var10003 = this.J;
            var10004 = this.I;
            var10005 = this.g;
            var10006 = this.N;
            var10007 = new Quaternionf(this.h);
            if (this.V == null) {
               var10008 = null;
               break label16;
            }
         } catch (Pl var1) {
            throw a(var1);
         }

         var10008 = new Quaternionf(this.V);
      }

      var10002./* $VF: Unable to resugar constructor */<init>(var10003, var10004, var10005, var10006, var10007, var10008, this.R, this.W, this.E, this.F);
      var10000.c(var10001);
      return this;
   }

   private static Pl a(Pl var0) {
      return var0;
   }
}
