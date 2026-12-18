package a;

import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.jspecify.annotations.NonNull;

class Dj extends ClientInput {
   final Cd val$resolvedInput;
   final LocalPlayer val$player;

   Dj(Cd var1, LocalPlayer var2) {
      this.val$resolvedInput = var1;
      this.val$player = var2;
   }

   @Override
   public @NonNull Vec2 getMoveVector() {
      return pi.r(this.val$resolvedInput.t());
   }

   @Override
   public void tick() {
      Dj var10000;
      Input var10001;
      Input var10002;
      boolean var10003;
      label31: {
         try {
            var10000 = this;
            var10001 = new Input;
            var10002 = var10001;
            if (this.val$resolvedInput.O > 0.0F) {
               var10003 = true;
               break label31;
            }
         } catch (Pl var1) {
            throw a(var1);
         }

         var10003 = false;
      }

      var10002./* $VF: Unable to resugar constructor */<init>(
         var10003,
         this.val$resolvedInput.O < 0.0F,
         this.val$resolvedInput.b > 0.0F,
         this.val$resolvedInput.b < 0.0F,
         this.val$resolvedInput.G,
         this.val$resolvedInput.E,
         this.val$player.isSprinting()
      );
      var10000.keyPresses = var10001;
      this.moveVector = pi.r(this.val$resolvedInput.t());
   }

   private static Pl a(Pl var0) {
      return var0;
   }
}
