package a;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;

public class t7 extends tp implements z1 {
   private final LocalPlayer V;

   t7(LocalPlayer var1) {
      super(var1);
      this.V = var1;
   }

   public LocalPlayer l() {
      return this.V;
   }

   @Override
   public CE_ P() {
      return A(this.V.input.keyPresses);
   }

   @Override
   public eX w() {
      return pi.h(this.V.input.getMoveVector());
   }

   @Override
   public void z(eX var1) {
      this.V.input.moveVector = pi.r(var1);
   }

   @Override
   public boolean X() {
      return this.V.wasSprinting;
   }

   @Override
   public void P() {
      this.V.closeContainer();
   }

   @Override
   public void y() {
      this.V.sendPosition();
   }

   @Override
   public void d(int var1) {
      this.V.positionReminder = var1;
   }

   @Override
   public float b() {
      return this.V.yRotLast;
   }

   @Override
   public float r() {
      return this.V.xRotLast;
   }

   @Override
   public void q() {
      this.V.yBob = this.V.getYRot();
      this.V.yBobO = this.V.getYRot();
   }

   @Override
   public boolean f() {
      return this.V.isHandsBusy();
   }

   public static CE_ A(Input var0) {
      return new CE_(var0.forward(), var0.backward(), var0.left(), var0.right(), var0.jump(), var0.shift(), var0.sprint());
   }

   public static Input h(CE_ var0) {
      return new Input(var0.a(), var0.g(), var0.O(), var0.x(), var0.b(), var0.Q(), var0.w());
   }
}
