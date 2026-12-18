package net.minecraft.client.player;

import a.Sl;
import a._P;
import a.cR;
import a.su;
import a.xx;
import b.b;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.entity.ClientAvatarState;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.parrot.Parrot.Variant;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;

public abstract class AbstractClientPlayer extends Player implements ClientAvatarEntity {
   private PlayerInfo playerInfo;
   private final boolean showExtraEars;
   private final ClientAvatarState clientAvatarState = new ClientAvatarState();

   public AbstractClientPlayer(ClientLevel var1, GameProfile var2) {
      super(var1, var2);
      this.showExtraEars = "deadmau5".equals(this.getGameProfile().name());
   }

   @Override
   public void tick() {
      this.clientAvatarState.tick(this.position(), this.getDeltaMovement());
      super.tick();
   }

   @Override
   public GameType gameMode() {
      PlayerInfo var1 = this.getPlayerInfo();
      return var1 != null ? var1.getGameMode() : null;
   }

   @Override
   public void aiStep() {
      this.updateBob();
      super.aiStep();
   }

   public boolean showExtraEars() {
      return this.showExtraEars;
   }

   public ClientAvatarState avatarState() {
      return this.clientAvatarState;
   }

   public Variant getParrotVariantOnShoulder(boolean var1) {
      return (var1 ? this.getShoulderParrotLeft() : this.getShoulderParrotRight()).orElse(null);
   }

   @Override
   public void rideTick() {
      super.rideTick();
      this.avatarState().resetBob();
   }

   protected void updateBob() {
      float var1;
      if (this.onGround() && !this.isDeadOrDying() && !this.isSwimming()) {
         var1 = Math.min(0.1F, (float)this.getDeltaMovement().horizontalDistance());
      } else {
         var1 = 0.0F;
      }

      this.avatarState().updateBob(var1);
   }

   protected PlayerInfo getPlayerInfo() {
      if (this.playerInfo == null) {
         this.playerInfo = Minecraft.getInstance().getConnection().getPlayerInfo(this.getUUID());
      }

      return this.playerInfo;
   }

   public PlayerSkin getSkin() {
      PlayerInfo var1 = this.getPlayerInfo();
      PlayerSkin var6 = var1 == null ? DefaultPlayerSkin.get(this.getUUID()) : var1.getSkin();
      b var2 = new b(true, var6);
      xx var3 = _P.H(xx.class);
      if (var3 != null && var3.L()) {
         AbstractClientPlayer var4 = this;
         Sl var5 = var3.G(su.K(var4));
         if (var5 != null) {
            var2.d(cR.J(var5, (PlayerSkin)var2.b(), var4.getUUID()));
         }
      }

      return var2.a() ? (PlayerSkin)var2.b() : var6;
   }

   public float getFieldOfViewModifier(boolean var1, float var2) {
      float var3 = 1.0F;
      if (this.getAbilities().flying) {
         var3 *= 1.1F;
      }

      float var4 = this.getAbilities().getWalkingSpeed();
      if (var4 != 0.0F) {
         float var5 = (float)this.getAttributeValue(Attributes.MOVEMENT_SPEED) / var4;
         var3 *= (var5 + 1.0F) / 2.0F;
      }

      if (this.isUsingItem()) {
         if (this.getUseItem().is(Items.BOW)) {
            float var6 = Math.min(this.getTicksUsingItem() / 20.0F, 1.0F);
            var3 *= 1.0F - Mth.square(var6) * 0.15F;
         } else if (var1 && this.isScoping()) {
            return 0.1F;
         }
      }

      return Mth.lerp(var2, 1.0F, var3);
   }

   protected void addWalkedDistance(float var1) {
      this.clientAvatarState.addWalkDistance(var1);
   }
}
