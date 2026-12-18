package a;

import net.minecraft.world.entity.player.Abilities;

public record D1(Abilities df) implements Ec {
   @Override
   public boolean N() {
      return this.df.flying;
   }

   @Override
   public void N(boolean var1) {
      this.df.flying = var1;
   }

   @Override
   public boolean I() {
      return this.df.mayfly;
   }

   @Override
   public void o(boolean var1) {
      this.df.mayfly = var1;
   }

   @Override
   public boolean L() {
      return this.df.instabuild;
   }

   @Override
   public boolean a() {
      return this.df.invulnerable;
   }

   @Override
   public void d(float var1) {
      this.df.setFlyingSpeed(var1);
   }
}
