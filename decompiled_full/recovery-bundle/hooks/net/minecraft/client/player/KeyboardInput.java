package net.minecraft.client.player;

import a.F7;
import a.YC;
import a.YV;
import a.tS;
import a.yt;
import net.minecraft.client.Options;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;

public class KeyboardInput extends ClientInput {
   private final Options options;

   public KeyboardInput(Options var1) {
      this.options = var1;
   }

   @Override
   public void tick() {
      Input var3 = new Input(
         this.options.keyUp.isDown(),
         this.options.keyDown.isDown(),
         this.options.keyLeft.isDown(),
         this.options.keyRight.isDown(),
         this.options.keyJump.isDown(),
         this.options.keyShift.isDown(),
         this.options.keySprint.isDown()
      );
      boolean var4 = var3.forward();
      boolean var5 = var3.backward();
      boolean var6 = var3.left();
      boolean var7 = var3.right();
      boolean var8 = var3.jump();
      boolean var9 = var3.shift();
      boolean var10 = var3.sprint();
      YV var11 = new YV(new tS(var4, var5, var6, var7), var8, var9, var10);
      var11.R();
      tS var12 = var11.y();
      if (var12 != null) {
         var4 = var12.H();
         var5 = var12.g();
         var6 = var12.s();
         var7 = var12.u();
         var8 = var11.L();
         var9 = var11.O();
         var10 = var11.H();
      }

      float var13 = yt.i(var4, var5);
      float var14 = yt.i(var6, var7);
      float[] var15 = F7.E(var13, var14);
      var13 = var15[0];
      var14 = var15[1];
      yt.Q(var12);
      YC var16 = new YC(new tS(var4, var5, var6, var7), new tS(var13 > 0.0F, var13 < 0.0F, var14 > 0.0F, var14 < 0.0F), var8, var9, var10);
      var16.R();
      tS var17 = var16.U();
      this.keyPresses = new Input(var17.H(), var17.g(), var17.s(), var17.u(), var16.L(), var16.E(), var16.t());
      float var1 = calculateImpulse(this.keyPresses.forward(), this.keyPresses.backward());
      float var2 = calculateImpulse(this.keyPresses.left(), this.keyPresses.right());
      this.moveVector = new Vec2(var2, var1).normalized();
   }

   private static float calculateImpulse(boolean var0, boolean var1) {
      if (var0 == var1) {
         return 0.0F;
      } else {
         return var0 ? 1.0F : -1.0F;
      }
   }
}
