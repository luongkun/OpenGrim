package a;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.lang.invoke.MethodHandles;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.WalkAnimationState;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.phys.Vec3;

class E7 implements mr {
   private final RemotePlayer C;
   private final PlayerModel O;
   private final Identifier e;
   private static final long a = odd.qo(MethodHandles.lookup().lookupClass());
   private static final long b;

   E7(Player var1, Function<PlayerModelType, PlayerModel> var2) {
      this.C = new RemotePlayer(V3.p.level, new GameProfile(var1.getUUID(), var1.getName().getString()));
      PlayerSkin var3 = this.C.getSkin();
      this.O = (PlayerModel)var2.apply(var3.model());
      this.e = var3.body().texturePath();
      this.C.setId(-1);
      this.C.copyPosition(var1);
      this.C.yBodyRot = var1.yBodyRot;
      this.C.yHeadRot = var1.yHeadRot;
      this.C.yBodyRotO = this.C.yBodyRot;
      this.C.yHeadRotO = this.C.yHeadRot;
      this.C.setShiftKeyDown(var1.isShiftKeyDown());
      WalkAnimationState var4 = var1.walkAnimation;
      this.C.walkAnimation.setSpeed(Math.min(var4.speedOld, 1.0F));
      this.C.walkAnimation.position = var4.position;
   }

   @Override
   public void G(od var1, float var2) {
      long var3 = a ^ 1849698119471L;
      long var5 = var3 ^ 92304612674831L;
      this.O.leftPants.visible = true;
      this.O.rightPants.visible = true;
      this.O.leftSleeve.visible = true;
      this.O.rightSleeve.visible = true;
      this.O.jacket.visible = true;
      this.O.hat.visible = true;
      Vec3 var7 = this.C.position().subtract(V3.p.gameRenderer.mainCamera().position());
      this.C.yBodyRotO = this.C.yBodyRot;
      this.C.yHeadRotO = this.C.yHeadRot;
      this.C.yRotO = this.C.getYRot();
      this.C.xRotO = this.C.getXRot();
      PoseStack var8 = C02.h();
      var8.pushPose();
      var8.translate(var7.x, var7.y, var7.z);
      float var9 = Mth.lerp(var2, this.C.yBodyRotO, this.C.yBodyRot);
      var8.mulPose(Axis.YP.rotationDegrees(180.0F - var9));
      je.M(var8.last().pose(), this::lambda$draw$0);
      var8.popPose();
   }

   @Override
   public void Z(double var1) {
      this.C.setPos(this.C.position().add(0.0, var1, 0.0));
      this.C.xo = this.C.getX();
      this.C.yo = this.C.getY();
      this.C.zo = this.C.getZ();
   }

   @Override
   public void q() {
      this.C.setRemoved(RemovalReason.DISCARDED);
      this.C.onClientRemoval();
   }

   private void lambda$draw$0(PoseStack var1, float var2, long var3, od var5) {
      var3 = a ^ var3;
      var1.scale(-1.0F, -1.0F, 1.0F);
      var1.scale(1.6F, 1.8F, 1.6F);
      var1.translate(0.0F, -1.501F, 0.0F);
      AvatarRenderState var6 = NW.L(this.O, this.C, var2);
      NW.h(QD.J(n_.gu), this.O, var1, V3.p.getTextureManager().getTexture(this.e), (int)b, LivingEntityRenderer.getOverlayCoords(var6, 0.0F), var5.m());
   }

   static {
      long var0 = a ^ 5951730593947L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -8029773154593935596L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }
}
