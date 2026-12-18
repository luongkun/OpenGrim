package a;

import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

public class aM implements dQ<aM> {
   private final _F f;
   private final Matrix3x2fc I;
   private final PlayerModel u;
   private final Identifier i;
   private final float G;
   private final float T;
   private final float e;
   private final float r;
   private float Q = 1.0F;
   private float j;
   private float v;

   private aM(_F var1, Matrix3x2fc var2, PlayerModel var3, Identifier var4, float var5, float var6, float var7, float var8) {
      this.f = var1;
      this.I = new Matrix3x2f(var2);
      this.u = var3;
      this.i = var4;
      this.G = var5;
      this.T = var6;
      this.e = var7;
      this.r = var8;
   }

   public static aM N(_F var0, PlayerModel var1, Identifier var2, float var3, float var4, float var5, float var6) {
      return new aM(var0, Vk.p(var0), var1, var2, var3, var4, var5, var6);
   }

   public aM y(float var1) {
      this.Q = var1;
      return this;
   }

   public aM E(float var1, float var2) {
      this.j = var1;
      this.v = var2;
      return this;
   }

   public aM K(float var1) {
      this.j = var1;
      return this;
   }

   public aM h(float var1) {
      this.v = var1;
      return this;
   }

   public aM O() {
      this.f.c(new Ew(this.I, this.u, this.i, this.Q, this.j, this.v, this.G, this.T, this.e, this.r));
      return this;
   }
}
