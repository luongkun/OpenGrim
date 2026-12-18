package a;

import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.ClientAsset.Texture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.WalkAnimationState;
import net.minecraft.world.entity.player.PlayerSkin;
import org.jspecify.annotations.Nullable;

record v3(Qy z6, mu fu, fw ZU, dM hs, P1 XK) {
   public static v3 o(AbstractClientPlayer var0) {
      PlayerSkin var1 = var0.getSkin();
      WalkAnimationState var2 = var0.walkAnimation;
      CJ6 var3 = new CJ6(var0.getYRot(), var0.getXRot(), var0.yBodyRot, var0.yHeadRot);
      return new v3(
         new Qy(var1, var1.body().texturePath(), T(var0), var1.model()),
         new mu(var3, var3),
         new fw(var0.getDeltaMovement(), var0.walkAnimation.speed(), var2.position, var0.getSwimAmount(1.0F), var0.onGround(), var0.isInWater()),
         new dM(
            var0.getMainHandItem().copy(),
            var0.getOffhandItem().copy(),
            var0.getItemBySlot(EquipmentSlot.CHEST).copy(),
            var0.isUsingItem() ? var0.getUsedItemHand() : null
         ),
         new P1(var0.getPose(), var0.hurtTime, var0.deathTime, var0.isShiftKeyDown(), var0.isSprinting(), var0.isFallFlying())
      );
   }

   private static @Nullable Identifier T(AbstractClientPlayer var0) {
      Identifier var1 = GC.G(var0);
      if (var1 != null) {
         return var1;
      }

      Texture var2 = var0.getSkin().cape();
      return var2 != null ? var2.texturePath() : null;
   }
}
