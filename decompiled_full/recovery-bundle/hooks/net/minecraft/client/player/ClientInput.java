package net.minecraft.client.player;

import a.BJ;
import a.JO;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;

public class ClientInput {
   public Input keyPresses = Input.EMPTY;
   public Vec2 moveVector = Vec2.ZERO;

   public void tick() {
   }

   public void makeJump() {
      this.keyPresses = new Input(
         this.keyPresses.forward(),
         this.keyPresses.backward(),
         this.keyPresses.left(),
         this.keyPresses.right(),
         true,
         this.keyPresses.shift(),
         this.keyPresses.sprint()
      );
   }

   public boolean hasForwardImpulse() {
      boolean var1 = this.moveVector.y > 1.0E-5F;
      JO var2 = new JO(BJ.r, false);
      var2.R();
      return var2.O() ? Math.abs(this.moveVector.x) > 1.0E-5F || Math.abs(this.moveVector.y) > 1.0E-5F : var1;
   }

   public Vec2 getMoveVector() {
      return this.moveVector;
   }
}
