package net.minecraft.world.item;

import a.V3;
import a.YK;
import a._P;
import a.ug;
import b.b;
import java.util.List;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Position;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow.Pickup;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class TridentItem extends Item implements ProjectileItem {
   public static final int THROW_THRESHOLD_TIME = 10;
   public static final float BASE_DAMAGE = 8.0F;
   public static final float PROJECTILE_SHOOT_POWER = 2.5F;

   public TridentItem(Properties var1) {
      super(var1);
   }

   @Override
   public InteractionResult use(Level var1, Player var2, InteractionHand var3) {
      b var5 = new b(true);
      var1 = var1;
      var2 = var2;
      var3 = var3;
      ug var6 = _P.H(ug.class);
      ItemStack var7 = var2.getItemInHand(var3);
      if (EnchantmentHelper.getTridentSpinAttackStrength(var7, var2) > 0.0F && !var2.isInWaterOrRain() && var6 != null && var6.L() && var6.c().f()) {
         var2.startUsingItem(var3);
         var5.d(InteractionResult.CONSUME);
      }

      if (var5.a()) {
         return (InteractionResult)var5.b();
      }

      ItemStack var4 = var2.getItemInHand(var3);
      if (var4.nextDamageWillBreak()) {
         return InteractionResult.FAIL;
      }

      if (EnchantmentHelper.getTridentSpinAttackStrength(var4, var2) > 0.0F && !var2.isInWaterOrRain()) {
         return InteractionResult.FAIL;
      }

      var2.startUsingItem(var3);
      return InteractionResult.CONSUME;
   }

   public Projectile asProjectile(Level var1, Position var2, ItemStack var3, Direction var4) {
      ThrownTrident var5 = new ThrownTrident(var1, var2.x(), var2.y(), var2.z(), var3.copyWithCount(1));
      var5.pickup = Pickup.ALLOWED;
      return var5;
   }

   public static ItemAttributeModifiers createAttributes() {
      return ItemAttributeModifiers.builder()
         .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(BASE_ATTACK_DAMAGE_ID, 8.0, Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
         .add(Attributes.ATTACK_SPEED, new AttributeModifier(BASE_ATTACK_SPEED_ID, -2.9F, Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
         .build();
   }

   public static Tool createToolProperties() {
      return new Tool(List.of(), 1.0F, 2, false);
   }

   @Override
   public int getUseDuration(ItemStack var1, LivingEntity var2) {
      return 72000;
   }

   @Override
   public ItemUseAnimation getUseAnimation(ItemStack var1) {
      return ItemUseAnimation.TRIDENT;
   }

   @Override
   public boolean releaseUsing(ItemStack var1, Level var2, LivingEntity var3, int var4) {
      b var16 = new b(true);
      var1 = var1;
      var2 = var2;
      var3 = var3;
      if (var3 == V3.p.player && EnchantmentHelper.getTridentSpinAttackStrength(var1, var3) > 0.0F) {
         YK var17 = new YK();
         var17.R();
         if (var17.w()) {
            var16.d(false);
         }
      }

      if (var16.a()) {
         return (Boolean)var16.b();
      }

      if (var3 instanceof Player var5) {
         int var6 = this.getUseDuration(var1, var3) - var4;
         if (var6 < 10) {
            return false;
         }

         float var7 = EnchantmentHelper.getTridentSpinAttackStrength(var1, var5);
         if (!(var7 > 0.0F) || var5.isInWaterOrRain() && !var5.isPassenger()) {
            if (var1.nextDamageWillBreak()) {
               return false;
            }

            Holder var8 = EnchantmentHelper.pickHighestLevel(var1, EnchantmentEffectComponents.TRIDENT_SOUND).orElse(SoundEvents.TRIDENT_THROW);
            var5.awardStat(Stats.ITEM_USED.get(this));
            if (var2 instanceof ServerLevel var9) {
               var1.hurtWithoutBreaking(1, var5);
               if (var7 == 0.0F) {
                  ItemStack var22 = var1.consumeAndReturn(1, var5);
                  ThrownTrident var24 = (ThrownTrident)Projectile.spawnProjectileFromRotation(ThrownTrident::new, var9, var22, var5, 0.0F, 2.5F, 1.0F);
                  if (var5.hasInfiniteMaterials()) {
                     var24.pickup = Pickup.CREATIVE_ONLY;
                  }

                  var2.playSound(null, var24, (SoundEvent)var8.value(), SoundSource.PLAYERS, 1.0F, 1.0F);
                  return true;
               }
            }

            if (var7 > 0.0F) {
               float var21 = var5.getYRot();
               float var10 = var5.getXRot();
               float var11 = -Mth.sin(var21 * (float) (Math.PI / 180.0)) * Mth.cos(var10 * (float) (Math.PI / 180.0));
               float var12 = -Mth.sin(var10 * (float) (Math.PI / 180.0));
               float var13 = Mth.cos(var21 * (float) (Math.PI / 180.0)) * Mth.cos(var10 * (float) (Math.PI / 180.0));
               float var14 = Mth.sqrt(var11 * var11 + var12 * var12 + var13 * var13);
               var11 *= var7 / var14;
               var12 *= var7 / var14;
               var13 *= var7 / var14;
               var5.push(var11, var12, var13);
               var5.startAutoSpinAttack(20, 8.0F, var1);
               if (var5.onGround()) {
                  float var15 = 1.1999999F;
                  var5.move(MoverType.SELF, new Vec3(0.0, 1.1999999F, 0.0));
               }

               var2.playSound(null, var5, (SoundEvent)var8.value(), SoundSource.PLAYERS, 1.0F, 1.0F);
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
