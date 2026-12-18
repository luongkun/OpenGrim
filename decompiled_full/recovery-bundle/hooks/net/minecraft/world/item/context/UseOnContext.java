package net.minecraft.world.item.context;

import a.P2;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class UseOnContext {
   private final Player player;
   private final InteractionHand hand;
   private final BlockHitResult hitResult;
   private final Level level;
   private final ItemStack itemStack;

   public UseOnContext(Player var1, InteractionHand var2, BlockHitResult var3) {
      this(var1.level(), var1, var2, var1.getItemInHand(var2), var3);
   }

   public UseOnContext(Level var1, Player var2, InteractionHand var3, ItemStack var4, BlockHitResult var5) {
      this.player = var2;
      this.hand = var3;
      this.hitResult = var5;
      this.itemStack = var4;
      this.level = var1;
   }

   public boolean isInside() {
      return this.hitResult.isInside();
   }

   public Player getPlayer() {
      return this.player;
   }

   public Level getLevel() {
      return this.level;
   }

   public float getRotation() {
      float var10000;
      if (this.player == null) {
         var10000 = 0.0F;
      } else {
         Player var1 = this.player;
         var10000 = P2.Z(var1);
      }

      return var10000;
   }

   public BlockPos getClickedPos() {
      return this.hitResult.getBlockPos();
   }

   public ItemStack getItemInHand() {
      return this.itemStack;
   }

   public boolean isSecondaryUseActive() {
      return this.player != null && this.player.isSecondaryUseActive();
   }

   public Vec3 getClickLocation() {
      return this.hitResult.getLocation();
   }

   public InteractionHand getHand() {
      return this.hand;
   }

   public Direction getHorizontalDirection() {
      return this.player == null ? Direction.NORTH : this.player.getDirection();
   }

   public Direction getClickedFace() {
      return this.hitResult.getDirection();
   }

   public final BlockHitResult getHitResult() {
      return this.hitResult;
   }
}
