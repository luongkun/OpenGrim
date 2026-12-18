package net.minecraft.world.item;

import a.P2;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.item.v1.CustomDamageHandler;
import net.fabricmc.fabric.api.item.v1.EquipmentSlotProvider;
import net.fabricmc.fabric.api.item.v1.FabricItem;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.impl.item.FabricItemInternals;
import net.fabricmc.fabric.impl.item.ItemExtensions;
import net.fabricmc.fabric.impl.transfer.item.ItemVariantCache;
import net.fabricmc.fabric.impl.transfer.item.ItemVariantImpl;
import net.minecraft.SharedConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.DataComponentInitializers.Initializer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.flag.FeatureElement;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class Item implements ItemLike, FeatureElement, FabricItem, ItemExtensions, ItemVariantCache {
   public static final Codec<Holder<Item>> CODEC = BuiltInRegistries.ITEM
      .holderByNameCodec()
      .validate(var0 -> var0.is(Items.AIR.builtInRegistryHolder()) ? DataResult.error(() -> "Item must not be minecraft:air") : DataResult.success(var0));
   public static final StreamCodec<RegistryFriendlyByteBuf, Holder<Item>> STREAM_CODEC = ByteBufCodecs.holderRegistry(Registries.ITEM);
   public static final Codec<Holder<Item>> CODEC_WITH_BOUND_COMPONENTS = CODEC.validate(
      var0 -> !var0.areComponentsBound()
         ? DataResult.error(() -> "Item " + var0.getRegisteredName() + " does not have components yet")
         : DataResult.success(var0)
   );
   private static final Logger LOGGER = LogUtils.getLogger();
   public static final Map<Block, Item> BY_BLOCK = Maps.newHashMap();
   public static final Identifier BASE_ATTACK_DAMAGE_ID = Identifier.withDefaultNamespace("base_attack_damage");
   public static final Identifier BASE_ATTACK_SPEED_ID = Identifier.withDefaultNamespace("base_attack_speed");
   public static final int DEFAULT_MAX_STACK_SIZE = 64;
   public static final int ABSOLUTE_MAX_STACK_SIZE = 99;
   public static final int MAX_BAR_WIDTH = 13;
   protected static final int APPROXIMATELY_INFINITE_USE_DURATION = 72000;
   private final Reference<Item> builtInRegistryHolder;
   private final ItemStackTemplate craftingRemainingItem;
   protected final String descriptionId;
   private final FeatureFlagSet requiredFeatures;
   private EquipmentSlotProvider equipmentSlotProvider;
   private CustomDamageHandler customDamageHandler;
   private final ItemVariant cachedItemVariant = new ItemVariantImpl(this, DataComponentPatch.EMPTY);

   public Component getName(ItemStack var1) {
      return (Component)var1.getComponents().getOrDefault(DataComponents.ITEM_NAME, CommonComponents.EMPTY);
   }

   public Item(Properties var1) {
      this.builtInRegistryHolder = BuiltInRegistries.ITEM.createIntrusiveHolder(this);
      this.descriptionId = var1.effectiveDescriptionId();
      Initializer var2 = var1.finalizeInitializer(Component.translatable(this.descriptionId), var1.effectiveModel());
      BuiltInRegistries.DATA_COMPONENT_INITIALIZERS.add(var1.itemIdOrThrow(), var2);
      this.craftingRemainingItem = var1.craftingRemainingItem;
      this.requiredFeatures = var1.requiredFeatures;
      if (SharedConstants.IS_RUNNING_IN_IDE) {
         String var3 = this.getClass().getSimpleName();
         if (!var3.endsWith("Item")) {
            LOGGER.error("Item classes should end with Item and {} doesn't.", var3);
         }
      }

      this.handler$zhc000$fabric_item_api_v1$onConstruct/* $VF was: handler$zhc000$fabric-item-api-v1$onConstruct */(var1, null);
   }

   @Override
   public String toString() {
      return BuiltInRegistries.ITEM.wrapAsHolder(this).getRegisteredName();
   }

   public static int getId(Item var0) {
      return var0 == null ? 0 : BuiltInRegistries.ITEM.getId(var0);
   }

   public InteractionResult use(Level var1, Player var2, InteractionHand var3) {
      ItemStack var4 = var2.getItemInHand(var3);
      Consumable var5 = (Consumable)var4.get(DataComponents.CONSUMABLE);
      if (var5 != null) {
         return var5.startConsuming(var2, var4, var3);
      } else {
         Equippable var6 = (Equippable)var4.get(DataComponents.EQUIPPABLE);
         if (var6 != null && var6.swappable()) {
            return var6.swapWithEquipmentSlot(var4, var2);
         } else if (var4.has(DataComponents.BLOCKS_ATTACKS)) {
            var2.startUsingItem(var3);
            return InteractionResult.CONSUME;
         } else {
            KineticWeapon var7 = (KineticWeapon)var4.get(DataComponents.KINETIC_WEAPON);
            if (var7 != null) {
               var2.startUsingItem(var3);
               var7.makeSound(var2);
               return InteractionResult.CONSUME;
            } else {
               return InteractionResult.PASS;
            }
         }
      }
   }

   public DataComponentMap components() {
      return this.builtInRegistryHolder.components();
   }

   public CustomDamageHandler fabric_getCustomDamageHandler() {
      return this.customDamageHandler;
   }

   public final FeatureFlagSet requiredFeatures() {
      return this.requiredFeatures;
   }

   @VisibleForTesting
   public final String getDescriptionId() {
      return this.descriptionId;
   }

   public static Item byId(int var0) {
      return (Item)BuiltInRegistries.ITEM.byId(var0);
   }

   public void hurtEnemy(ItemStack var1, LivingEntity var2, LivingEntity var3) {
   }

   public InteractionResult useOn(UseOnContext var1) {
      return InteractionResult.PASS;
   }

   public boolean mineBlock(ItemStack var1, Level var2, BlockState var3, BlockPos var4, LivingEntity var5) {
      Tool var6 = (Tool)var1.get(DataComponents.TOOL);
      if (var6 == null) {
         return false;
      }

      if (!var2.isClientSide() && var3.getDestroySpeed(var2, var4) != 0.0F && var6.damagePerBlock() > 0) {
         var1.hurtAndBreak(var6.damagePerBlock(), var5, EquipmentSlot.MAINHAND);
      }

      return true;
   }

   public boolean isFoil(ItemStack var1) {
      return var1.isEnchanted();
   }

   public void onUseTick(Level var1, LivingEntity var2, ItemStack var3, int var4) {
   }

   @Deprecated
   public Reference<Item> builtInRegistryHolder() {
      return this.builtInRegistryHolder;
   }

   public float getDestroySpeed(ItemStack var1, BlockState var2) {
      Tool var3 = (Tool)var1.get(DataComponents.TOOL);
      return var3 != null ? var3.getMiningSpeed(var2) : 1.0F;
   }

   private void handler$zhc000$fabric_item_api_v1$onConstruct/* $VF was: handler$zhc000$fabric-item-api-v1$onConstruct */(Properties var1, CallbackInfo var2) {
      FabricItemInternals.onBuild(var1, this);
   }

   protected static BlockHitResult getPlayerPOVHitResult(Level var0, Player var1, Fluid var2) {
      Vec3 var3 = var1.getEyePosition();
      Player var6 = var1;
      float var10002 = P2.C(var6);
      Player var5 = var1;
      Vec3 var4 = var3.add(var1.calculateViewVector(var10002, P2.g(var5)).scale(var1.blockInteractionRange()));
      return var0.clip(new ClipContext(var3, var4, net.minecraft.world.level.ClipContext.Block.OUTLINE, var2, var1));
   }

   public boolean canFitInsideContainerItems() {
      return true;
   }

   public float getAttackDamageBonus(Entity var1, float var2, DamageSource var3) {
      return 0.0F;
   }

   public void fabric_setCustomDamageHandler(CustomDamageHandler var1) {
      this.customDamageHandler = var1;
   }

   public void fabric_setEquipmentSlotProvider(EquipmentSlotProvider var1) {
      this.equipmentSlotProvider = var1;
   }

   public ItemVariant fabric_getCachedItemVariant() {
      return this.cachedItemVariant;
   }

   public ItemStack getDefaultInstance() {
      return new ItemStack(this);
   }

   @Deprecated
   public static Item byBlock(Block var0) {
      return BY_BLOCK.getOrDefault(var0, Items.AIR);
   }

   public Item asItem() {
      return this;
   }

   public int getDefaultMaxStackSize() {
      return (Integer)this.components().getOrDefault(DataComponents.MAX_STACK_SIZE, 1);
   }

   @Deprecated
   public DamageSource getItemDamageSource(LivingEntity var1) {
      return null;
   }

   public final ItemStackTemplate getCraftingRemainder() {
      return this.craftingRemainingItem;
   }

   public void onDestroyed(ItemEntity var1) {
   }

   public boolean canDestroyBlock(ItemStack var1, BlockState var2, Level var3, BlockPos var4, LivingEntity var5) {
      Tool var6 = (Tool)var1.get(DataComponents.TOOL);
      return var6 != null && !var6.canDestroyBlocksInCreative() ? !(var5 instanceof Player var7 && var7.getAbilities().instabuild) : true;
   }

   public void inventoryTick(ItemStack var1, ServerLevel var2, Entity var3, EquipmentSlot var4) {
   }

   public void onCraftedBy(ItemStack var1, Player var2) {
      this.onCraftedPostProcess(var1, var2.level());
   }

   public void onCraftedPostProcess(ItemStack var1, Level var2) {
   }

   public int getUseDuration(ItemStack var1, LivingEntity var2) {
      Consumable var3 = (Consumable)var1.get(DataComponents.CONSUMABLE);
      if (var3 != null) {
         return var3.consumeTicks();
      } else {
         return !var1.has(DataComponents.BLOCKS_ATTACKS) && !var1.has(DataComponents.KINETIC_WEAPON) ? 0 : 72000;
      }
   }

   public ItemUseAnimation getUseAnimation(ItemStack var1) {
      Consumable var2 = (Consumable)var1.get(DataComponents.CONSUMABLE);
      if (var2 != null) {
         return var2.animation();
      } else if (var1.has(DataComponents.BLOCKS_ATTACKS)) {
         return ItemUseAnimation.BLOCK;
      } else {
         return var1.has(DataComponents.KINETIC_WEAPON) ? ItemUseAnimation.SPEAR : ItemUseAnimation.NONE;
      }
   }

   public boolean releaseUsing(ItemStack var1, Level var2, LivingEntity var3, int var4) {
      return false;
   }

   public boolean isCorrectToolForDrops(ItemStack var1, BlockState var2) {
      Tool var3 = (Tool)var1.get(DataComponents.TOOL);
      return var3 != null && var3.isCorrectForDrops(var2);
   }

   public boolean isBarVisible(ItemStack var1) {
      return var1.isDamaged();
   }

   public ItemStack finishUsingItem(ItemStack var1, Level var2, LivingEntity var3) {
      Consumable var4 = (Consumable)var1.get(DataComponents.CONSUMABLE);
      return var4 != null ? var4.onConsume(var2, var3, var1) : var1;
   }

   public boolean overrideStackedOnOther(ItemStack var1, Slot var2, ClickAction var3, Player var4) {
      return false;
   }

   public InteractionResult interactLivingEntity(ItemStack var1, Player var2, LivingEntity var3, InteractionHand var4) {
      return InteractionResult.PASS;
   }

   public int getBarColor(ItemStack var1) {
      int var2 = var1.getMaxDamage();
      float var3 = Math.max(0.0F, ((float)var2 - var1.getDamageValue()) / var2);
      return Mth.hsvToRgb(var3 / 3.0F, 1.0F, 1.0F);
   }

   public int getBarWidth(ItemStack var1) {
      return Mth.clamp(Math.round(13.0F - var1.getDamageValue() * 13.0F / var1.getMaxDamage()), 0, 13);
   }

   public boolean overrideOtherStackedOnMe(ItemStack var1, ItemStack var2, Slot var3, ClickAction var4, Player var5, SlotAccess var6) {
      return false;
   }

   public Optional<TooltipComponent> getTooltipImage(ItemStack var1) {
      return Optional.empty();
   }

   public void postHurtEnemy(ItemStack var1, LivingEntity var2, LivingEntity var3) {
   }

   public boolean useOnRelease(ItemStack var1) {
      return false;
   }

   public boolean shouldPrintOpWarning(ItemStack var1, Player var2) {
      return false;
   }

   @Deprecated
   public void appendHoverText(ItemStack var1, TooltipContext var2, TooltipDisplay var3, Consumer<Component> var4, TooltipFlag var5) {
   }

   public EquipmentSlotProvider fabric_getEquipmentSlotProvider() {
      return this.equipmentSlotProvider;
   }
}
