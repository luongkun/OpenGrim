package net.minecraft.world.item;

import a.YM;
import a.YZ;
import a._P;
import a.ho;
import a.vv;
import b.b;
import com.google.common.collect.Lists;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.llamalad7.mixinextras.sugar.impl.ref.generated.LocalIntRefImpl;
import com.llamalad7.mixinextras.sugar.impl.ref.generated.LocalRefImpl;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.DataResult.Error;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.event.player.ItemEvents;
import net.fabricmc.fabric.api.event.player.ItemEvents.UseCallback;
import net.fabricmc.fabric.api.event.player.ItemEvents.UseOnCallback;
import net.fabricmc.fabric.api.item.v1.CustomDamageHandler;
import net.fabricmc.fabric.api.item.v1.FabricItemStack;
import net.fabricmc.fabric.impl.item.ItemComponentTooltipProviderRegistryImpl;
import net.fabricmc.fabric.impl.item.VanillaTooltipProviderOrder;
import net.fabricmc.fabric.mixin.transfer.ItemStackAccessor;
import net.minecraft.ChatFormatting;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.PatchedDataComponentMap;
import net.minecraft.core.component.TypedDataComponent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.HoverEvent.ShowItem;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.Mth;
import net.minecraft.util.StringUtil;
import net.minecraft.util.Unit;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResult.Pass;
import net.minecraft.world.InteractionResult.Success;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.ItemStack.1;
import net.minecraft.world.item.ItemStack.2;
import net.minecraft.world.item.ItemStack.3;
import net.minecraft.world.item.ItemStack.4;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.DamageResistant;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.component.TooltipProvider;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.item.component.UseCooldown;
import net.minecraft.world.item.component.UseEffects;
import net.minecraft.world.item.component.UseRemainder;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.item.component.WrittenBookContent;
import net.minecraft.world.item.component.ItemAttributeModifiers.Display;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.enchantment.Repairable;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.Spawner;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;
import net.minecraft.world.level.gameevent.GameEvent;
import org.apache.commons.lang3.function.TriConsumer;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class ItemStack implements DataComponentHolder, ItemInstance, FabricItemStack, ItemStackAccessor {
   private static final List<Component> OP_NBT_WARNING = List.of(
      Component.translatable("item.op_warning.line1").withStyle(ChatFormatting.RED, ChatFormatting.BOLD),
      Component.translatable("item.op_warning.line2").withStyle(ChatFormatting.RED),
      Component.translatable("item.op_warning.line3").withStyle(ChatFormatting.RED)
   );
   private static final Component UNBREAKABLE_TOOLTIP = Component.translatable("item.unbreakable").withStyle(ChatFormatting.BLUE);
   private static final Component INTANGIBLE_TOOLTIP = Component.translatable("item.intangible").withStyle(ChatFormatting.GRAY);
   public static final MapCodec<ItemStack> MAP_CODEC = MapCodec.recursive(
      "ItemStack",
      var0 -> RecordCodecBuilder.mapCodec(
         var0x -> var0x.group(
               Item.CODEC_WITH_BOUND_COMPONENTS.fieldOf("id").forGetter(ItemStack::typeHolder),
               ExtraCodecs.optionalAlwaysPresentFieldOf(ExtraCodecs.intRange(1, 99), "count", 1).forGetter(ItemStack::getCount),
               DataComponentPatch.CODEC.optionalFieldOf("components", DataComponentPatch.EMPTY).forGetter(var0xx -> var0xx.components.asPatch())
            )
            .apply(var0x, ItemStack::new)
      )
   );
   public static final Codec<ItemStack> CODEC = Codec.lazyInitialized(MAP_CODEC::codec);
   public static final Codec<ItemStack> OPTIONAL_CODEC = ExtraCodecs.optionalEmptyMap(CODEC)
      .xmap(var0 -> var0.orElse(ItemStack.EMPTY), var0 -> var0.isEmpty() ? Optional.empty() : Optional.of(var0));
   public static final StreamCodec<RegistryFriendlyByteBuf, ItemStack> OPTIONAL_STREAM_CODEC = createOptionalStreamCodec(DataComponentPatch.STREAM_CODEC);
   public static final StreamCodec<RegistryFriendlyByteBuf, ItemStack> OPTIONAL_UNTRUSTED_STREAM_CODEC = createOptionalStreamCodec(
      DataComponentPatch.DELIMITED_STREAM_CODEC
   );
   public static final StreamCodec<RegistryFriendlyByteBuf, ItemStack> STREAM_CODEC = new 2();
   public static final StreamCodec<RegistryFriendlyByteBuf, List<ItemStack>> OPTIONAL_LIST_STREAM_CODEC = OPTIONAL_STREAM_CODEC.apply(
      ByteBufCodecs.collection(NonNullList::createWithCapacity)
   );
   private static final Logger LOGGER = LogUtils.getLogger();
   public static final ItemStack EMPTY = new ItemStack((Void)null);
   private static final Component DISABLED_ITEM_TOOLTIP = Component.translatable("item.disabled").withStyle(ChatFormatting.RED);
   private int count;
   private int popTime;
   @Deprecated
   private final Holder<Item> item;
   private final PatchedDataComponentMap components;

   private ItemStack(Void var1) {
      this.item = null;
      this.components = new PatchedDataComponentMap(DataComponentMap.EMPTY);
   }

   private ItemStack(Holder<Item> var1, int var2, PatchedDataComponentMap var3) {
      this.item = var1;
      this.count = var2;
      this.components = var3;
   }

   public ItemStack(Holder<Item> var1, int var2, DataComponentPatch var3) {
      this(var1, var2, PatchedDataComponentMap.fromPatch(var1.components(), var3));
   }

   public ItemStack(ItemLike var1, int var2) {
      this(var1.asItem().builtInRegistryHolder(), var2);
   }

   public ItemStack(ItemLike var1) {
      this(var1.asItem().builtInRegistryHolder(), 1);
   }

   public ItemStack(Holder<Item> var1, int var2) {
      this(var1, var2, new PatchedDataComponentMap(var1.components()));
   }

   public ItemStack(Holder<Item> var1) {
      this(var1, 1);
   }

   public <T> T remove(DataComponentType<? extends T> var1) {
      return (T)this.components.remove(var1);
   }

   @Override
   public String toString() {
      return this.getCount() + " " + this.getItem();
   }

   public <T> T update(DataComponentType<T> var1, T var2, UnaryOperator<T> var3) {
      Object var4 = this.getOrDefault(var1, var2);
      return this.set(var1, (T)var3.apply(var4));
   }

   public <T, U> T update(DataComponentType<T> var1, T var2, U var3, BiFunction<T, U, T> var4) {
      return this.set(var1, (T)var4.apply(this.getOrDefault(var1, var2), var3));
   }

   public ItemStack copy() {
      if (this.isEmpty()) {
         return EMPTY;
      }

      ItemStack var1 = new ItemStack(this.typeHolder(), this.count, this.components.copy());
      var1.setPopTime(this.getPopTime());
      return var1;
   }

   public boolean isEmpty() {
      return this == EMPTY || this.item.value() == Items.AIR || this.count <= 0;
   }

   public static boolean matches(ItemStack var0, ItemStack var1) {
      if (var0 == var1) {
         return true;
      } else {
         return var0.getCount() != var1.getCount() ? false : isSameItemSameComponents(var0, var1);
      }
   }

   public ItemStack split(int var1) {
      int var2 = Math.min(var1, this.getCount());
      ItemStack var3 = this.copyWithCount(var2);
      this.shrink(var2);
      return var3;
   }

   public int count() {
      return this.getCount();
   }

   public boolean is(Predicate<Holder<Item>> var1) {
      return var1.test(this.typeHolder());
   }

   public <T> T set(DataComponentType<T> var1, T var2) {
      return (T)this.components.set(var1, var2);
   }

   public <T> T set(TypedDataComponent<T> var1) {
      return (T)this.components.set(var1);
   }

   public int getCount() {
      return this.isEmpty() ? 0 : this.count;
   }

   public InteractionResult use(Level var1, Player var2, InteractionHand var3) {
      ItemStack var4 = this.copy();
      boolean var5 = this.getUseDuration(var2) <= 0;
      Item var10000 = this.getItem();
      InteractionHand var11 = var3;
      Player var10 = var2;
      Level var9 = var1;
      Item var8 = var10000;
      InteractionResult var6 = this.wrapOperation$zfi000$fabric_events_interaction_v0$handleUseEvent/* $VF was: wrapOperation$zfi000$fabric-events-interaction-v0$handleUseEvent */(
         var8,
         var9,
         var10,
         var11,
         var0 -> {
            WrapOperationRuntime.checkArgumentCount(
               var0,
               4,
               "[net.minecraft.world.item.Item, net.minecraft.world.level.Level, net.minecraft.world.entity.player.Player, net.minecraft.world.InteractionHand]"
            );
            return ((Item)var0[0]).use((Level)var0[1], (Player)var0[2], (InteractionHand)var0[3]);
         }
      );
      return (InteractionResult)(var5 && var6 instanceof Success var7
         ? var7.heldItemTransformedTo(
            var7.heldItemTransformedTo() == null
               ? this.applyAfterUseComponentSideEffects(var2, var4)
               : var7.heldItemTransformedTo().applyAfterUseComponentSideEffects(var2, var4)
         )
         : var6);
   }

   public void grow(int var1) {
      this.setCount(this.getCount() + var1);
   }

   public void onCraftedBySystem(Level var1) {
      this.getItem().onCraftedPostProcess(this, var1);
   }

   public Component getDisplayName() {
      MutableComponent var1 = Component.empty().append(this.getHoverName());
      if (this.has(DataComponents.CUSTOM_NAME)) {
         var1.withStyle(ChatFormatting.ITALIC);
      }

      MutableComponent var2 = ComponentUtils.wrapInSquareBrackets(var1);
      if (!this.isEmpty()) {
         var2.withStyle(this.getRarity().color()).withStyle(var1x -> var1x.withHoverEvent(new ShowItem(ItemStackTemplate.fromNonEmptyStack(this))));
      }

      return var2;
   }

   public <T> void copyFrom(DataComponentType<T> var1, DataComponentGetter var2) {
      this.set(var1, var2.get(var1));
   }

   public boolean canPlaceOnBlockInAdventureMode(BlockInWorld var1) {
      AdventureModePredicate var2 = (AdventureModePredicate)this.get(DataComponents.CAN_PLACE_ON);
      return var2 != null && var2.test(var1);
   }

   private ItemStack applyAfterUseComponentSideEffects(LivingEntity var1, ItemStack var2) {
      UseRemainder var3 = (UseRemainder)var2.get(DataComponents.USE_REMAINDER);
      UseCooldown var4 = (UseCooldown)var2.get(DataComponents.USE_COOLDOWN);
      int var5 = var2.getCount();
      ItemStack var6 = this;
      if (var3 != null) {
         var6 = var3.convertIntoRemainder(var6, var5, var1.hasInfiniteMaterials(), var1::handleExtraItemsCreatedOnUse);
      }

      if (var4 != null) {
         var4.apply(var2, var1);
      }

      return var6;
   }

   public boolean canBreakBlockInAdventureMode(BlockInWorld var1) {
      AdventureModePredicate var2 = (AdventureModePredicate)this.get(DataComponents.CAN_BREAK);
      return var2 != null && var2.test(var1);
   }

   private DataComponentType modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
      DataComponentType var1, TooltipContext var2, TooltipDisplay var3, TooltipFlag var4, Consumer var5, LocalIntRef var6
   ) {
      this.preAppendTooltip(var1, var2, var3, var5, var4, var6);
      return var1;
   }

   private void handler$zhi000$fabric_item_api_v1$getTooltip/* $VF was: handler$zhi000$fabric-item-api-v1$getTooltip */(
      TooltipContext var1, Player var2, TooltipFlag var3, CallbackInfoReturnable var4
   ) {
      ((ItemTooltipCallback)ItemTooltipCallback.EVENT.invoker()).getTooltip(this, var1, var3, (List)var4.getReturnValue());
   }

   private DataComponentType modify$zhd000$fabric_item_api_v1$preShouldDisplay/* $VF was: modify$zhd000$fabric-item-api-v1$preShouldDisplay */(
      DataComponentType var1, TooltipContext var2, TooltipDisplay var3, TooltipFlag var4, Consumer var5, LocalIntRef var6
   ) {
      this.preAppendTooltip(var1, var2, var3, var5, var4, var6);
      return var1;
   }

   private void handler$zhd000$fabric_item_api_v1$postTooltipsAdvanced/* $VF was: handler$zhd000$fabric-item-api-v1$postTooltipsAdvanced */(
      TooltipContext var1, TooltipDisplay var2, Player var3, TooltipFlag var4, Consumer var5, CallbackInfo var6, LocalIntRef var7
   ) {
      this.preAppendTooltip(null, var1, var2, var5, var4, var7);
   }

   private void handler$zhd000$fabric_item_api_v1$preAttributeModifiers/* $VF was: handler$zhd000$fabric-item-api-v1$preAttributeModifiers */(
      TooltipContext var1, TooltipDisplay var2, Player var3, TooltipFlag var4, Consumer var5, CallbackInfo var6, LocalIntRef var7
   ) {
      this.preAppendTooltip(DataComponents.ATTRIBUTE_MODIFIERS, var1, var2, var5, var4, var7);
   }

   public void consume(int var1, LivingEntity var2) {
      if (var2 == null || !var2.hasInfiniteMaterials()) {
         this.shrink(var1);
      }
   }

   private void wrapOperation$zhd000$fabric_item_api_v1$hookDamage/* $VF was: wrapOperation$zhd000$fabric-item-api-v1$hookDamage */(
      ItemStack var1, int var2, ServerLevel var3, ServerPlayer var4, Consumer var5, Operation var6, LivingEntity var7, EquipmentSlot var8
   ) {
      CustomDamageHandler var9 = this.getItem().fabric_getCustomDamageHandler();
      if (var9 != null && !var7.hasInfiniteMaterials()) {
         MutableBoolean var10 = new MutableBoolean(false);
         var2 = var9.hurtAndBreak(this, var2, var7, var8, () -> {
            var10.setTrue();
            this.shrink(1);
            var5.accept(this.getItem());
         });
         if (var10.booleanValue()) {
            return;
         }
      }

      var6.call(new Object[]{var1, var2, var3, var4, var5});
   }

   public Item getItem() {
      return (Item)this.typeHolder().value();
   }

   public static boolean isSameItemSameComponents(ItemStack var0, ItemStack var1) {
      if (!var0.is(var1.getItem())) {
         return false;
      } else {
         return var0.isEmpty() && var1.isEmpty() ? true : Objects.equals(var0.components, var1.components);
      }
   }

   public void shrink(int var1) {
      this.grow(-var1);
   }

   private boolean modifyExpressionValue$zhd000$fabric_item_api_v1$postTooltipsNonAdvanced/* $VF was: modifyExpressionValue$zhd000$fabric-item-api-v1$postTooltipsNonAdvanced */(
      boolean var1, TooltipContext var2, TooltipDisplay var3, Player var4, TooltipFlag var5, Consumer var6, LocalIntRef var7
   ) {
      if (!var1) {
         this.preAppendTooltip(null, var2, var3, var6, var5, var7);
      }

      return var1;
   }

   private void wrapOperation$zhd000$fabric_item_api_v1$hookDamage$mixinextras$bridge$154/* $VF was: wrapOperation$zhd000$fabric-item-api-v1$hookDamage$mixinextras$bridge$154 */(
      ItemStack var1, int var2, ServerLevel var3, ServerPlayer var4, Consumer var5, Operation var6, LocalRef var7, LocalRef var8
   ) {
      this.wrapOperation$zhd000$fabric_item_api_v1$hookDamage/* $VF was: wrapOperation$zhd000$fabric-item-api-v1$hookDamage */(
         var1, var2, var3, var4, var5, var6, (LivingEntity)var7.get(), (EquipmentSlot)var8.get()
      );
   }

   private InteractionResult wrapOperation$zfi000$fabric_events_interaction_v0$handleUseOnEvent/* $VF was: wrapOperation$zfi000$fabric-events-interaction-v0$handleUseOnEvent */(
      Item var1, UseOnContext var2, Operation var3
   ) {
      InteractionResult var4 = ((UseOnCallback)ItemEvents.USE_ON.invoker()).useOn(var2);
      return var4 != null ? var4 : (InteractionResult)var3.call(new Object[]{var1, var2});
   }

   private InteractionResult wrapOperation$zfi000$fabric_events_interaction_v0$handleUseEvent/* $VF was: wrapOperation$zfi000$fabric-events-interaction-v0$handleUseEvent */(
      Item var1, Level var2, Player var3, InteractionHand var4, Operation var5
   ) {
      InteractionResult var6 = ((UseCallback)ItemEvents.USE.invoker()).use(var2, var3, var4);
      return var6 != null ? var6 : (InteractionResult)var5.call(new Object[]{var1, var2, var3, var4});
   }

   public void limitSize(int var1) {
      if (!this.isEmpty() && this.getCount() > var1) {
         this.setCount(var1);
      }
   }

   public void applyComponents(DataComponentPatch var1) {
      this.components.applyPatch(var1);
   }

   public void applyComponents(DataComponentMap var1) {
      this.components.setAll(var1);
   }

   public ItemStack copyWithCount(int var1) {
      if (this.isEmpty()) {
         return EMPTY;
      }

      ItemStack var2 = this.copy();
      var2.setCount(var1);
      return var2;
   }

   public ItemStack transmuteCopy(ItemLike var1, int var2) {
      return this.isEmpty() ? EMPTY : this.transmuteCopyIgnoreEmpty(var1, var2);
   }

   public ItemStack transmuteCopy(ItemLike var1) {
      return this.transmuteCopy(var1, this.getCount());
   }

   public void enchant(Holder<Enchantment> var1, int var2) {
      EnchantmentHelper.updateEnchantments(this, var2x -> var2x.upgrade(var1, var2));
   }

   public static MapCodec<ItemStack> lenientOptionalFieldOf(String var0) {
      return CODEC.lenientOptionalFieldOf(var0).xmap(var0x -> var0x.orElse(EMPTY), var0x -> var0x.isEmpty() ? Optional.empty() : Optional.of(var0x));
   }

   public boolean hurtEnemy(LivingEntity var1, LivingEntity var2) {
      Item var3 = this.getItem();
      var3.hurtEnemy(this, var1, var2);
      if (this.has(DataComponents.WEAPON)) {
         if (var2 instanceof Player var4) {
            var4.awardStat(Stats.ITEM_USED.get(var3));
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean isDamaged() {
      return this.isDamageableItem() && this.getDamageValue() > 0;
   }

   public InteractionResult useOn(UseOnContext var1) {
      b var12 = new b(true);
      var1 = var1;
      YZ var13 = new YZ(vv.T(var1));
      var13.R();
      if (var13.w()) {
         var12.d(InteractionResult.FAIL);
      }

      if (var12.a()) {
         return (InteractionResult)var12.b();
      }

      Player var2 = var1.getPlayer();
      BlockPos var3 = var1.getClickedPos();
      if (var2 != null && !var2.getAbilities().mayBuild && !this.canPlaceOnBlockInAdventureMode(new BlockInWorld(var1.getLevel(), var3, false))) {
         Pass var19 = InteractionResult.PASS;
         b var17 = new b(true, var19);
         var1 = var1;
         YM var18 = new YM(vv.T(var1), vv.H((InteractionResult)var17.b()));
         var18.R();
         if (var18.w()) {
            var17.d(InteractionResult.FAIL);
         }

         return (InteractionResult)(var17.a() ? (InteractionResult)var17.b() : var19);
      } else {
         Item var4 = this.getItem();
         UseOnContext var8 = var1;
         Item var7 = var4;
         InteractionResult var5 = this.wrapOperation$zfi000$fabric_events_interaction_v0$handleUseOnEvent/* $VF was: wrapOperation$zfi000$fabric-events-interaction-v0$handleUseOnEvent */(
            var7, var8, var0 -> {
               WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.world.item.Item, net.minecraft.world.item.context.UseOnContext]");
               return ((Item)var0[0]).useOn((UseOnContext)var0[1]);
            }
         );
         if (var2 != null && var5 instanceof Success var6 && var6.wasItemInteraction()) {
            var2.awardStat(Stats.ITEM_USED.get(var4));
         }

         InteractionResult var11 = var5;
         b var9 = new b(true, var11);
         var1 = var1;
         YM var10 = new YM(vv.T(var1), vv.H((InteractionResult)var9.b()));
         var10.R();
         if (var10.w()) {
            var9.d(InteractionResult.FAIL);
         }

         return var9.a() ? (InteractionResult)var9.b() : var11;
      }
   }

   public void setCount(int var1) {
      this.count = var1;
   }

   public boolean isBroken() {
      return this.isDamageableItem() && this.getDamageValue() >= this.getMaxDamage();
   }

   public void mineBlock(Level var1, BlockState var2, BlockPos var3, Player var4) {
      Item var5 = this.getItem();
      if (var5.mineBlock(this, var1, var2, var3, var4)) {
         var4.awardStat(Stats.ITEM_USED.get(var5));
      }
   }

   public int getPopTime() {
      b var1 = new b(true);
      if (this.getItem() == Items.END_CRYSTAL) {
         ho var2 = _P.H(ho.class);
         if (var2 != null && var2.L() && var2.Z().f()) {
            var1.d(0);
         }
      }

      return var1.a() ? (Integer)var1.b() : this.popTime;
   }

   public void setPopTime(int var1) {
      this.popTime = var1;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Rarity getRarity() {
      Rarity var1 = (Rarity)this.getOrDefault(DataComponents.RARITY, Rarity.COMMON);
      if (!this.isEnchanted()) {
         return var1;
      }

      return switch (4.$SwitchMap$net$minecraft$world$item$Rarity[var1.ordinal()]) {
         case 1, 2 -> Rarity.RARE;
         case 3 -> Rarity.EPIC;
         default -> var1;
      };
   }

   public void onUseTick(Level var1, LivingEntity var2, int var3) {
      Consumable var4 = (Consumable)this.get(DataComponents.CONSUMABLE);
      if (var4 != null && var4.shouldEmitParticlesAndSounds(var3)) {
         var4.emitParticlesAndSounds(var2.getRandom(), var2, this, 5);
      }

      KineticWeapon var5 = (KineticWeapon)this.get(DataComponents.KINETIC_WEAPON);
      if (var5 != null && !var1.isClientSide()) {
         var5.damageEntities(this, var3, var2, var2.getUsedItemHand().asEquipmentSlot());
      } else {
         this.getItem().onUseTick(var1, var2, this, var3);
      }
   }

   public boolean hasFoil() {
      Boolean var1 = (Boolean)this.get(DataComponents.ENCHANTMENT_GLINT_OVERRIDE);
      return var1 != null ? var1 : this.getItem().isFoil(this);
   }

   public static boolean isSameItem(ItemStack var0, ItemStack var1) {
      return var0.is(var1.getItem());
   }

   public float getDestroySpeed(BlockState var1) {
      return this.getItem().getDestroySpeed(this, var1);
   }

   public Component getCustomName() {
      Component var1 = (Component)this.get(DataComponents.CUSTOM_NAME);
      if (var1 != null) {
         return var1;
      }

      WrittenBookContent var2 = (WrittenBookContent)this.get(DataComponents.WRITTEN_BOOK_CONTENT);
      if (var2 != null) {
         String var3 = (String)var2.title().raw();
         if (!StringUtil.isBlank(var3)) {
            return Component.literal(var3);
         }
      }

      return null;
   }

   public void hurtAndBreak(int var1, LivingEntity var2, InteractionHand var3) {
      this.hurtAndBreak(var1, var2, var3.asEquipmentSlot());
   }

   public void hurtAndBreak(int var1, LivingEntity var2, EquipmentSlot var3) {
      if (var2.level() instanceof ServerLevel var4) {
         ServerPlayer var10003 = var2 instanceof ServerPlayer var15 ? var15 : null;
         Consumer var10 = var2x -> var2.onEquippedItemBroken(var2x, var3);
         ServerPlayer var9 = var10003;
         ServerLevel var8 = var4;
         int var7 = var1;
         ItemStack var6 = this;
         Operation var10006 = var0 -> {
            WrapOperationRuntime.checkArgumentCount(
               var0,
               5,
               "[net.minecraft.world.item.ItemStack, int, net.minecraft.server.level.ServerLevel, net.minecraft.server.level.ServerPlayer, java.util.function.Consumer]"
            );
            ((ItemStack)var0[0]).hurtAndBreak((Integer)var0[1], (ServerLevel)var0[2], (ServerPlayer)var0[3], (Consumer<Item>)var0[4]);
            return (Void)null;
         };
         LocalRefImpl var11 = new LocalRefImpl();
         LocalRefImpl var12 = new LocalRefImpl();
         var11.init(var2);
         var12.init(var3);
         this.wrapOperation$zhd000$fabric_item_api_v1$hookDamage$mixinextras$bridge$154/* $VF was: wrapOperation$zhd000$fabric-item-api-v1$hookDamage$mixinextras$bridge$154 */(
            var6, var7, var8, var9, var10, var10006, var11, var12
         );
         var3 = (EquipmentSlot)var12.dispose();
         var2 = (LivingEntity)var11.dispose();
      }
   }

   public void hurtAndBreak(int var1, ServerLevel var2, ServerPlayer var3, Consumer<Item> var4) {
      int var5 = this.processDurabilityChange(var1, var2, var3);
      if (var5 != 0) {
         this.applyDamage(this.getDamageValue() + var5, var3, var4);
      }
   }

   public DataComponentMap getComponents() {
      return (DataComponentMap)(!this.isEmpty() ? this.components : DataComponentMap.EMPTY);
   }

   public DamageSource getDamageSource(LivingEntity var1) {
      return Optional.ofNullable((Holder)this.get(DataComponents.DAMAGE_TYPE))
         .map(var1x -> new DamageSource((Holder)var1x, var1))
         .or(() -> Optional.ofNullable(this.getItem().getItemDamageSource(var1)))
         .orElseGet(var1::createDamageSource);
   }

   public boolean isItemEnabled(FeatureFlagSet var1) {
      return this.isEmpty() || this.getItem().isEnabled(var1);
   }

   public DataComponentPatch getComponentsPatch() {
      return !this.isEmpty() ? this.components.asPatch() : DataComponentPatch.EMPTY;
   }

   private static DataResult<?> validateComponents(DataComponentMap var0) {
      if (var0.has(DataComponents.MAX_DAMAGE) && (Integer)var0.getOrDefault(DataComponents.MAX_STACK_SIZE, 1) > 1) {
         return DataResult.error(() -> "Item cannot be both damageable and stackable");
      }

      ItemContainerContents var1 = (ItemContainerContents)var0.get(DataComponents.CONTAINER);
      if (var1 != null) {
         DataResult var2 = validateContainedItemSizes(var1.nonEmptyItems());
         if (var2.isError()) {
            return var2;
         }
      }

      BundleContents var5 = (BundleContents)var0.get(DataComponents.BUNDLE_CONTENTS);
      if (var5 != null) {
         DataResult var3 = validateContainedItemSizes(var5.items());
         if (var3.isError()) {
            return var3;
         }

         var3 = var5.weight();
         if (var3.isError()) {
            return var3;
         }
      }

      ChargedProjectiles var7 = (ChargedProjectiles)var0.get(DataComponents.CHARGED_PROJECTILES);
      if (var7 != null) {
         DataResult var4 = validateContainedItemSizes(var7.items());
         if (var4.isError()) {
            return var4;
         }
      }

      return DataResult.success(Unit.INSTANCE);
   }

   public ItemStack consumeAndReturn(int var1, LivingEntity var2) {
      ItemStack var3 = this.copyWithCount(var1);
      this.consume(var1, var2);
      return var3;
   }

   public <T extends TooltipProvider> void addToTooltip(
      DataComponentType<T> var1, TooltipContext var2, TooltipDisplay var3, Consumer<Component> var4, TooltipFlag var5
   ) {
      TooltipProvider var6 = (TooltipProvider)this.get(var1);
      if (var6 != null && var3.shows(var1)) {
         var6.addToTooltip(var2, var4, var5, this.components);
      }
   }

   public Holder<Item> typeHolder() {
      return (Holder<Item>)(this.isEmpty() ? Items.AIR.builtInRegistryHolder() : this.item);
   }

   public ItemEnchantments getEnchantments() {
      return (ItemEnchantments)this.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
   }

   public boolean isEnchantable() {
      if (!this.has(DataComponents.ENCHANTABLE)) {
         return false;
      }

      ItemEnchantments var1 = (ItemEnchantments)this.get(DataComponents.ENCHANTMENTS);
      return var1 != null && var1.isEmpty();
   }

   public SwingAnimation getSwingAnimation() {
      return (SwingAnimation)this.getOrDefault(DataComponents.SWING_ANIMATION, SwingAnimation.DEFAULT);
   }

   public void forEachModifier(EquipmentSlotGroup var1, TriConsumer<Holder<Attribute>, AttributeModifier, Display> var2) {
      ItemAttributeModifiers var3 = (ItemAttributeModifiers)this.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
      var3.forEach(var1, var2);
      EnchantmentHelper.forEachModifier(this, var1, (var1x, var2x) -> var2.accept(var1x, var2x, Display.attributeModifiers()));
   }

   public void forEachModifier(EquipmentSlot var1, BiConsumer<Holder<Attribute>, AttributeModifier> var2) {
      ItemAttributeModifiers var3 = (ItemAttributeModifiers)this.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
      var3.forEach(var1, var2);
      EnchantmentHelper.forEachModifier(this, var1, var2);
   }

   public boolean canBeHurtBy(DamageSource var1) {
      DamageResistant var2 = (DamageResistant)this.get(DataComponents.DAMAGE_RESISTANT);
      return var2 == null || !var2.isResistantTo(var1);
   }

   private void preAppendTooltip(DataComponentType var1, TooltipContext var2, TooltipDisplay var3, Consumer var4, TooltipFlag var5, LocalIntRef var6) {
      if (ItemComponentTooltipProviderRegistryImpl.hasModdedEntries()) {
         if (var6.get() == 0) {
            ItemComponentTooltipProviderRegistryImpl.onFirst(this, var2, var3, var4, var5);
         }

         List var7 = VanillaTooltipProviderOrder.getVanillaOrder();
         if (var6.get() <= var7.size()) {
            DataComponentType var10;
            do {
               if (var6.get() > 0) {
                  var10 = (DataComponentType)var7.get(var6.get() - 1);
                  HashSet var9 = new HashSet();
                  var9.add(var10);
                  ItemComponentTooltipProviderRegistryImpl.onAfter(this, var10, var2, var3, var4, var5, var9);
               }

               if (var6.get() == var7.size()) {
                  var6.set(var6.get() + 1);
                  break;
               }

               var10 = (DataComponentType)var7.get(var6.get());
               HashSet var11 = new HashSet();
               var11.add(var10);
               ItemComponentTooltipProviderRegistryImpl.onBefore(this, var10, var2, var3, var4, var5, var11);
               var6.set(var6.get() + 1);
            } while (var10 != var1);

            if (var1 == null) {
               ItemComponentTooltipProviderRegistryImpl.onLast(this, var2, var3, var4, var5);
            }
         }
      }
   }

   public boolean isEnchanted() {
      return !((ItemEnchantments)this.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY)).isEmpty();
   }

   public boolean isValidRepairItem(ItemStack var1) {
      Repairable var2 = (Repairable)this.get(DataComponents.REPAIRABLE);
      return var2 != null && var2.isValidRepairItem(var1);
   }

   public void onDestroyed(ItemEntity var1) {
      this.getItem().onDestroyed(var1);
   }

   public boolean canDestroyBlock(BlockState var1, Level var2, BlockPos var3, Player var4) {
      return this.getItem().canDestroyBlock(this, var1, var2, var3, var4);
   }

   public int getDamageValue() {
      return Mth.clamp((Integer)this.getOrDefault(DataComponents.DAMAGE, 0), 0, this.getMaxDamage());
   }

   public int getMaxDamage() {
      return (Integer)this.getOrDefault(DataComponents.MAX_DAMAGE, 0);
   }

   public void inventoryTick(Level var1, Entity var2, EquipmentSlot var3) {
      if (this.popTime > 0) {
         this.popTime--;
      }

      if (var1 instanceof ServerLevel var4) {
         this.getItem().inventoryTick(this, var4, var2, var3);
      }
   }

   public void onCraftedBy(Player var1, int var2) {
      var1.awardStat(Stats.ITEM_CRAFTED.get(this.getItem()), var2);
      this.getItem().onCraftedBy(this, var1);
   }

   public int getUseDuration(LivingEntity var1) {
      return this.getItem().getUseDuration(this, var1);
   }

   public ItemUseAnimation getUseAnimation() {
      return this.getItem().getUseAnimation(this);
   }

   public void releaseUsing(Level var1, LivingEntity var2, int var3) {
      ItemStack var4 = this.copy();
      if (this.getItem().releaseUsing(this, var1, var2, var3)) {
         ItemStack var5 = this.applyAfterUseComponentSideEffects(var2, var4);
         if (var5 != this) {
            var2.setItemInHand(var2.getUsedItemHand(), var5);
         }
      }
   }

   public ItemStack hurtAndConvertOnBreak(int var1, ItemLike var2, LivingEntity var3, EquipmentSlot var4) {
      this.hurtAndBreak(var1, var3, var4);
      if (this.isEmpty()) {
         ItemStack var5 = this.transmuteCopyIgnoreEmpty(var2, 1);
         if (var5.isDamageableItem()) {
            var5.setDamageValue(0);
         }

         return var5;
      } else {
         return this;
      }
   }

   public boolean nextDamageWillBreak() {
      return this.isDamageableItem() && this.getDamageValue() >= this.getMaxDamage() - 1;
   }

   public boolean isCorrectToolForDrops(BlockState var1) {
      return this.getItem().isCorrectToolForDrops(this, var1);
   }

   private static DataResult<?> validateContainedItemSizes(Iterable<? extends ItemInstance> var0) {
      for (ItemInstance var2 : var0) {
         int var3 = var2.count();
         int var4 = var2.getMaxStackSize();
         if (var3 > var4) {
            return DataResult.error(() -> "Item stack with count of " + var3 + " was larger than maximum: " + var4);
         }
      }

      return DataResult.success(Unit.INSTANCE);
   }

   public boolean isBarVisible() {
      return this.getItem().isBarVisible(this);
   }

   public ItemStack finishUsingItem(Level var1, LivingEntity var2) {
      ItemStack var3 = this.copy();
      ItemStack var4 = this.getItem().finishUsingItem(this, var1, var2);
      return var4.applyAfterUseComponentSideEffects(var2, var3);
   }

   public void hurtWithoutBreaking(int var1, Player var2) {
      if (var2 instanceof ServerPlayer var3) {
         int var4 = this.processDurabilityChange(var1, var3.level(), var3);
         if (var4 == 0) {
            return;
         }

         int var5 = Math.min(this.getDamageValue() + var4, this.getMaxDamage() - 1);
         this.applyDamage(var5, var3, var0 -> {});
      }
   }

   public boolean overrideStackedOnOther(Slot var1, ClickAction var2, Player var3) {
      return this.getItem().overrideStackedOnOther(this, var1, var2, var3);
   }

   public InteractionResult interactLivingEntity(Player var1, LivingEntity var2, InteractionHand var3) {
      Equippable var4 = (Equippable)this.get(DataComponents.EQUIPPABLE);
      if (var4 != null && var4.equipOnInteract()) {
         InteractionResult var5 = var4.equipOnTarget(var1, var2, this);
         if (var5 != InteractionResult.PASS) {
            return var5;
         }
      }

      return this.getItem().interactLivingEntity(this, var1, var2, var3);
   }

   public static StreamCodec<RegistryFriendlyByteBuf, ItemStack> validatedStreamCodec(StreamCodec<RegistryFriendlyByteBuf, ItemStack> var0) {
      return new 3(var0);
   }

   public static int hashItemAndComponents(ItemStack var0) {
      if (var0 != null) {
         int var1 = 31 + var0.getItem().hashCode();
         return 31 * var1 + var0.getComponents().hashCode();
      } else {
         return 0;
      }
   }

   private static StreamCodec<RegistryFriendlyByteBuf, ItemStack> createOptionalStreamCodec(StreamCodec<RegistryFriendlyByteBuf, DataComponentPatch> var0) {
      return new 1(var0);
   }

   public int getBarColor() {
      return this.getItem().getBarColor(this);
   }

   public int getBarWidth() {
      return this.getItem().getBarWidth(this);
   }

   @Deprecated
   public static int hashStackList(List<ItemStack> var0) {
      int var1 = 0;

      for (ItemStack var3 : var0) {
         var1 = var1 * 31 + hashItemAndComponents(var3);
      }

      return var1;
   }

   private int processDurabilityChange(int var1, ServerLevel var2, ServerPlayer var3) {
      if (!this.isDamageableItem()) {
         return 0;
      } else if (var3 != null && var3.hasInfiniteMaterials()) {
         return 0;
      } else {
         return var1 > 0 ? EnchantmentHelper.processDurabilityChange(var2, this, var1) : var1;
      }
   }

   private void applyDamage(int var1, ServerPlayer var2, Consumer<Item> var3) {
      if (var2 != null) {
         CriteriaTriggers.ITEM_DURABILITY_CHANGED.trigger(var2, this, var1);
      }

      this.setDamageValue(var1);
      if (this.isBroken()) {
         Item var4 = this.getItem();
         this.shrink(1);
         var3.accept(var4);
      }
   }

   private ItemStack transmuteCopyIgnoreEmpty(ItemLike var1, int var2) {
      return new ItemStack(var1.asItem().builtInRegistryHolder(), var2, this.components.asPatch());
   }

   public void setDamageValue(int var1) {
      this.set(DataComponents.DAMAGE, Mth.clamp(var1, 0, this.getMaxDamage()));
   }

   public static DataResult<ItemStack> validateStrict(ItemStack var0) {
      DataResult var1 = validateComponents(var0.getComponents());
      if (var1.isError()) {
         return var1.map(var1x -> var0);
      } else {
         return var0.getCount() > var0.getMaxStackSize()
            ? DataResult.error(() -> "Item stack with stack size of " + var0.getCount() + " was larger than maximum: " + var0.getMaxStackSize())
            : DataResult.success(var0);
      }
   }

   public boolean hasNonDefault(DataComponentType<?> var1) {
      return !this.isEmpty() && this.components.hasNonDefault(var1);
   }

   public boolean overrideOtherStackedOnMe(ItemStack var1, Slot var2, ClickAction var3, Player var4, SlotAccess var5) {
      return this.getItem().overrideOtherStackedOnMe(this, var1, var2, var3, var4, var5);
   }

   @Deprecated
   public static boolean listMatches(List<ItemStack> var0, List<ItemStack> var1) {
      if (var0.size() != var1.size()) {
         return false;
      }

      for (int var2 = 0; var2 < var0.size(); var2++) {
         if (!matches((ItemStack)var0.get(var2), (ItemStack)var1.get(var2))) {
            return false;
         }
      }

      return true;
   }

   public DataComponentMap getPrototype() {
      return !this.isEmpty() ? this.typeHolder().components() : DataComponentMap.EMPTY;
   }

   public Optional<TooltipComponent> getTooltipImage() {
      return this.getItem().getTooltipImage(this);
   }

   public boolean isDamageableItem() {
      return this.has(DataComponents.MAX_DAMAGE) && !this.has(DataComponents.UNBREAKABLE) && this.has(DataComponents.DAMAGE);
   }

   public void postHurtEnemy(LivingEntity var1, LivingEntity var2) {
      this.getItem().postHurtEnemy(this, var1, var2);
      Weapon var3 = (Weapon)this.get(DataComponents.WEAPON);
      if (var3 != null) {
         this.hurtAndBreak(var3.itemDamagePerAttack(), var2, EquipmentSlot.MAINHAND);
      }
   }

   public static boolean matchesIgnoringComponents(ItemStack var0, ItemStack var1, Predicate<DataComponentType<?>> var2) {
      if (var0 == var1) {
         return true;
      }

      if (var0.getCount() != var1.getCount()) {
         return false;
      }

      if (!var0.is(var1.getItem())) {
         return false;
      }

      if (var0.isEmpty() && var1.isEmpty()) {
         return true;
      }

      if (var0.components.size() != var1.components.size()) {
         return false;
      }

      for (DataComponentType var4 : var0.components.keySet()) {
         Object var5 = var0.components.get(var4);
         Object var6 = var1.components.get(var4);
         if (var5 == null || var6 == null) {
            return false;
         }

         if (!Objects.equals(var5, var6) && !var2.test(var4)) {
            return false;
         }
      }

      return true;
   }

   public boolean isStackable() {
      return this.getMaxStackSize() > 1 && (!this.isDamageableItem() || !this.isDamaged());
   }

   public DataComponentMap immutableComponents() {
      return !this.isEmpty() ? this.components.toImmutableMap() : DataComponentMap.EMPTY;
   }

   public ItemStack copyAndClear() {
      if (this.isEmpty()) {
         return EMPTY;
      }

      ItemStack var1 = this.copy();
      this.setCount(0);
      return var1;
   }

   public boolean useOnRelease() {
      return this.getItem().useOnRelease(this);
   }

   public Component getItemName() {
      return this.getItem().getName(this);
   }

   public Component getStyledHoverName() {
      MutableComponent var1 = Component.empty().append(this.getHoverName()).withStyle(this.getRarity().color());
      if (this.has(DataComponents.CUSTOM_NAME)) {
         var1.withStyle(ChatFormatting.ITALIC);
      }

      return var1;
   }

   public void applyComponentsAndValidate(DataComponentPatch var1) {
      DataComponentPatch var2 = this.components.asPatch();
      this.components.applyPatch(var1);
      Optional var3 = validateStrict(this).error();
      if (var3.isPresent()) {
         LOGGER.error("Failed to apply component patch '{}' to item: '{}'", var1, ((Error)var3.get()).message());
         this.components.restorePatch(var2);
      }
   }

   public Component getHoverName() {
      Component var1 = this.getCustomName();
      return var1 != null ? var1 : this.getItemName();
   }

   public void causeUseVibration(Entity var1, Reference<GameEvent> var2) {
      UseEffects var3 = (UseEffects)this.get(DataComponents.USE_EFFECTS);
      if (var3 != null && var3.interactVibrations()) {
         var1.gameEvent(var2);
      }
   }

   public void addDetailsToTooltip(TooltipContext var1, TooltipDisplay var2, Player var3, TooltipFlag var4, Consumer<Component> var5) {
      LocalIntRefImpl var14 = new LocalIntRefImpl();
      var14.init(0);
      this.getItem().appendHoverText(this, var1, var2, var5, var4);
      TooltipFlag var13 = var4;
      Consumer var12 = var5;
      TooltipDisplay var11 = var2;
      TooltipContext var10 = var1;
      DataComponentType var9 = DataComponents.TROPICAL_FISH_PATTERN;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.INSTRUMENT;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.MAP_ID;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.BEES;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.CONTAINER_LOOT;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.CONTAINER;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.BANNER_PATTERNS;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.POT_DECORATIONS;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.WRITTEN_BOOK_CONTENT;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.CHARGED_PROJECTILES;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.FIREWORKS;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.FIREWORK_EXPLOSION;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.POTION_CONTENTS;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.JUKEBOX_PLAYABLE;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.TRIM;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.STORED_ENCHANTMENTS;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.ENCHANTMENTS;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.DYED_COLOR;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.PROFILE;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.LORE;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.SULFUR_CUBE_CONTENT;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      this.handler$zhd000$fabric_item_api_v1$preAttributeModifiers/* $VF was: handler$zhd000$fabric-item-api-v1$preAttributeModifiers */(
         var1, var2, var3, var4, var5, null, var14
      );
      this.addAttributeTooltips(var5, var2, var3);
      this.addUnitComponentToTooltip(DataComponents.INTANGIBLE_PROJECTILE, INTANGIBLE_TOOLTIP, var2, var5);
      this.addUnitComponentToTooltip(DataComponents.UNBREAKABLE, UNBREAKABLE_TOOLTIP, var2, var5);
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.OMINOUS_BOTTLE_AMPLIFIER;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.SUSPICIOUS_STEW_EFFECTS;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.BLOCK_STATE;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      var13 = var4;
      var12 = var5;
      var11 = var2;
      var10 = var1;
      var9 = DataComponents.ENTITY_DATA;
      this.addToTooltip(
         this.modify$zhd000$fabric_item_api_v1$preAppendComponentTooltip/* $VF was: modify$zhd000$fabric-item-api-v1$preAppendComponentTooltip */(
            var9, var1, var2, var4, var5, var14
         ),
         var10,
         var11,
         var12,
         var13
      );
      if (this.is(Items.SPAWNER) || this.is(Items.TRIAL_SPAWNER)) {
         var9 = DataComponents.BLOCK_ENTITY_DATA;
         if (var2.shows(
            this.modify$zhd000$fabric_item_api_v1$preShouldDisplay/* $VF was: modify$zhd000$fabric-item-api-v1$preShouldDisplay */(
               var9, var1, var2, var4, var5, var14
            )
         )) {
            TypedEntityData var6 = (TypedEntityData)this.get(DataComponents.BLOCK_ENTITY_DATA);
            Spawner.appendHoverText(var6, var5, "SpawnData");
         }
      }

      AdventureModePredicate var15 = (AdventureModePredicate)this.get(DataComponents.CAN_BREAK);
      if (var15 != null) {
         var9 = DataComponents.CAN_BREAK;
         if (var2.shows(
            this.modify$zhd000$fabric_item_api_v1$preShouldDisplay/* $VF was: modify$zhd000$fabric-item-api-v1$preShouldDisplay */(
               var9, var1, var2, var4, var5, var14
            )
         )) {
            var5.accept(CommonComponents.EMPTY);
            var5.accept(AdventureModePredicate.CAN_BREAK_HEADER);
            var15.addToTooltip(var5);
         }
      }

      AdventureModePredicate var7 = (AdventureModePredicate)this.get(DataComponents.CAN_PLACE_ON);
      if (var7 != null) {
         var9 = DataComponents.CAN_PLACE_ON;
         if (var2.shows(
            this.modify$zhd000$fabric_item_api_v1$preShouldDisplay/* $VF was: modify$zhd000$fabric-item-api-v1$preShouldDisplay */(
               var9, var1, var2, var4, var5, var14
            )
         )) {
            var5.accept(CommonComponents.EMPTY);
            var5.accept(AdventureModePredicate.CAN_PLACE_HEADER);
            var7.addToTooltip(var5);
         }
      }

      if (this.modifyExpressionValue$zhd000$fabric_item_api_v1$postTooltipsNonAdvanced/* $VF was: modifyExpressionValue$zhd000$fabric-item-api-v1$postTooltipsNonAdvanced */(
         var4.isAdvanced(), var1, var2, var3, var4, var5, var14
      )) {
         if (this.isDamaged()) {
            var9 = DataComponents.DAMAGE;
            if (var2.shows(
               this.modify$zhd000$fabric_item_api_v1$preShouldDisplay/* $VF was: modify$zhd000$fabric-item-api-v1$preShouldDisplay */(
                  var9, var1, var2, var4, var5, var14
               )
            )) {
               var5.accept(Component.translatable("item.durability", new Object[]{this.getMaxDamage() - this.getDamageValue(), this.getMaxDamage()}));
            }
         }

         DefaultedRegistry var10001 = BuiltInRegistries.ITEM;
         Item var10002 = this.getItem();
         this.handler$zhd000$fabric_item_api_v1$postTooltipsAdvanced/* $VF was: handler$zhd000$fabric-item-api-v1$postTooltipsAdvanced */(
            var1, var2, var3, var4, var5, null, var14
         );
         var5.accept(Component.literal(var10001.getKey(var10002).toString()).withStyle(ChatFormatting.DARK_GRAY));
         int var8 = this.components.size();
         if (var8 > 0) {
            var5.accept(Component.translatable("item.components", new Object[]{var8}).withStyle(ChatFormatting.DARK_GRAY));
         }
      }

      if (var3 != null && !this.getItem().isEnabled(var3.level().enabledFeatures())) {
         var5.accept(DISABLED_ITEM_TOOLTIP);
      }

      boolean var16 = this.getItem().shouldPrintOpWarning(this, var3);
      if (var16) {
         OP_NBT_WARNING.forEach(var5);
      }
   }

   public List<Component> getTooltipLines(TooltipContext var1, Player var2, TooltipFlag var3) {
      TooltipDisplay var4 = (TooltipDisplay)this.getOrDefault(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT);
      if (!var3.isCreative() && var4.hideTooltip()) {
         boolean var7 = this.getItem().shouldPrintOpWarning(this, var2);
         return var7 ? OP_NBT_WARNING : List.of();
      } else {
         ArrayList var5 = Lists.newArrayList();
         var5.add(this.getStyledHoverName());
         this.addDetailsToTooltip(var1, var4, var2, var3, var5::add);
         ArrayList var6 = var5;
         this.handler$zhi000$fabric_item_api_v1$getTooltip/* $VF was: handler$zhi000$fabric-item-api-v1$getTooltip */(
            var1, var2, var3, new CallbackInfoReturnable("getTooltipLines", false, var6)
         );
         return var5;
      }
   }

   private void addUnitComponentToTooltip(DataComponentType<?> var1, Component var2, TooltipDisplay var3, Consumer<Component> var4) {
      if (this.has(var1) && var3.shows(var1)) {
         var4.accept(var2);
      }
   }

   private void addAttributeTooltips(Consumer<Component> var1, TooltipDisplay var2, Player var3) {
      if (var2.shows(DataComponents.ATTRIBUTE_MODIFIERS)) {
         for (EquipmentSlotGroup var7 : EquipmentSlotGroup.values()) {
            MutableBoolean var8 = new MutableBoolean(true);
            this.forEachModifier(var7, (var4, var5, var6) -> {
               if (var6 != Display.hidden()) {
                  if (var8.isTrue()) {
                     var1.accept(CommonComponents.EMPTY);
                     var1.accept(Component.translatable("item.modifiers." + var7.getSerializedName()).withStyle(ChatFormatting.GRAY));
                     var8.setFalse();
                  }

                  var6.apply(var1, var3, var4, var5);
               }
            });
         }
      }
   }
}
