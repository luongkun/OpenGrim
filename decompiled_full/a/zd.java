package a;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.BlocksAttacks;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.equipment.Equippable;
import org.jspecify.annotations.Nullable;

public record zd(ItemStack MM) implements Pg {
   public static ItemStack U(Pg var0) {
      return var0 instanceof zd(ItemStack var1) ? var1 : ItemStack.EMPTY;
   }

   @Override
   public boolean W() {
      return this.MM.isEmpty();
   }

   @Override
   public CNH Q() {
      return CuZ.U(this.MM.getItem());
   }

   @Override
   public boolean x(CNc var1) {
      return this.MM.is(CuZ.z(var1));
   }

   @Override
   public boolean k(E5 var1) {
      return CuZ.k(this.MM.getItem(), var1);
   }

   @Override
   public boolean H(QA var1) {
      return this.MM.has(B(var1));
   }

   @Override
   public int s() {
      return this.MM.getCount();
   }

   @Override
   public void v(int var1) {
      this.MM.setCount(var1);
   }

   @Override
   public int m() {
      return this.MM.getMaxStackSize();
   }

   @Override
   public Bd J() {
      return new CPv(this.MM.getHoverName());
   }

   @Override
   public List<Bd> c() {
      ArrayList var1 = new ArrayList();

      for (Component var3 : ((ItemLore)this.MM.getOrDefault(DataComponents.LORE, ItemLore.EMPTY)).lines()) {
         var1.add(new CPv(var3));
      }

      return var1;
   }

   @Override
   public Pg Q() {
      return new zd(this.MM.copy());
   }

   @Override
   public boolean x() {
      return this.MM.isDamageableItem();
   }

   @Override
   public int l() {
      return this.MM.getDamageValue();
   }

   @Override
   public void P(int var1) {
      this.MM.setDamageValue(var1);
   }

   @Override
   public int r() {
      return this.MM.getMaxDamage();
   }

   @Override
   public int A() {
      return this.MM.getPopTime();
   }

   @Override
   public mX z() {
      return mX.valueOf(this.MM.getUseAnimation().name());
   }

   @Override
   public int o(CNg var1) {
      for (Entry var3 : this.MM.getEnchantments().entrySet()) {
         if (S5.M((Holder<Enchantment>)var3.getKey()) == var1) {
            return var3.getIntValue();
         }
      }

      return 0;
   }

   @Override
   public List<bR> q() {
      return M(this.MM.getEnchantments());
   }

   @Override
   public List<bR> e() {
      return M((ItemEnchantments)this.MM.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY));
   }

   @Override
   public List<rE> t() {
      ArrayList var1 = new ArrayList();
      ((PotionContents)this.MM.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY)).getAllEffects().forEach(var1x -> var1.add(q.f(var1x)));
      return var1;
   }

   @Override
   public @Nullable TE g() {
      Equippable var1 = (Equippable)this.MM.get(DataComponents.EQUIPPABLE);
      return var1 == null ? null : new TE(Zu.valueOf(var1.slot().name()), var1.swappable(), var1.equipOnInteract());
   }

   @Override
   public boolean T(CNH var1) {
      return ((ChargedProjectiles)this.MM.getOrDefault(DataComponents.CHARGED_PROJECTILES, ChargedProjectiles.EMPTY)).contains(CuZ.g(var1));
   }

   @Override
   public float R() {
      Weapon var1 = (Weapon)this.MM.get(DataComponents.WEAPON);
      return var1 == null ? 0.0F : var1.disableBlockingForSeconds();
   }

   @Override
   public int k() {
      BlocksAttacks var1 = (BlocksAttacks)this.MM.get(DataComponents.BLOCKS_ATTACKS);
      return var1 == null ? 0 : var1.blockDelayTicks();
   }

   @Override
   public List<p7> S() {
      ArrayList var1 = new ArrayList();

      for (net.minecraft.world.item.component.ItemAttributeModifiers.Entry var3 : ((ItemAttributeModifiers)this.MM
            .getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY))
         .modifiers()) {
         var1.add(Qd.U(var3.attribute(), var3.modifier()));
      }

      return var1;
   }

   @Override
   public List<p7> L(Zu var1) {
      ArrayList var2 = new ArrayList();
      this.MM.forEachModifier(EquipmentSlot.valueOf(var1.name()), (var1x, var2x) -> var2.add(Qd.U(var1x, var2x)));
      return var2;
   }

   @Override
   public boolean K(Pg var1) {
      return ItemStack.isSameItem(this.MM, U(var1));
   }

   @Override
   public boolean V(Pg var1) {
      return ItemStack.isSameItemSameComponents(this.MM, U(var1));
   }

   @Override
   public boolean t(Pg var1) {
      return ItemStack.matches(this.MM, U(var1));
   }

   @Override
   public String toString() {
      return this.MM.toString();
   }

   private static List<bR> M(ItemEnchantments var0) {
      ArrayList var1 = new ArrayList(var0.size());

      for (Entry var3 : var0.entrySet()) {
         var1.add(new bR(S5.M((Holder<Enchantment>)var3.getKey()), var3.getIntValue()));
      }

      return var1;
   }

   private static DataComponentType<?> B(QA var0) {
      return switch (Ju.v[var0.ordinal()]) {
         case 1 -> DataComponents.ATTACK_RANGE;
         case 2 -> DataComponents.BLOCKS_ATTACKS;
         case 3 -> DataComponents.CONSUMABLE;
         case 4 -> DataComponents.CUSTOM_NAME;
         case 5 -> DataComponents.EQUIPPABLE;
         case 6 -> DataComponents.FOOD;
         case 7 -> DataComponents.KINETIC_WEAPON;
         case 8 -> DataComponents.PIERCING_WEAPON;
         case 9 -> DataComponents.TOOL;
         case 10 -> DataComponents.WEAPON;
         default -> throw new MatchException(null, null);
      };
   }
}
