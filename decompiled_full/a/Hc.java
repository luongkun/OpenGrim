package a;

import net.minecraft.world.damagesource.DamageSources;

record Hc(DamageSources JD) implements yL {
   @Override
   public CEK o() {
      return Av.n(this.JD.explosion(null));
   }

   @Override
   public CEK l(mz var1) {
      return Av.n(this.JD.badRespawnPointExplosion(pi.m(var1)));
   }

   @Override
   public CEK y() {
      return Av.n(this.JD.fall());
   }
}
