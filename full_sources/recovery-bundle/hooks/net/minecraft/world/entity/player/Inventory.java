package net.minecraft.world.entity.player;

import a.V3;
import a._P;
import a.jE;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.core.Holder;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetPlayerInventoryPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.ItemStackWithSlot;
import net.minecraft.world.Nameable;
import net.minecraft.world.entity.EntityEquipment;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput.TypedInputList;
import net.minecraft.world.level.storage.ValueOutput.TypedOutputList;

public class Inventory implements Container, Nameable {
   public static final int POP_TIME_DURATION = 5;
   public static final int INVENTORY_SIZE = 36;
   public static final int SELECTION_SIZE = 9;
   public static final int SLOT_OFFHAND = 40;
   public static final int SLOT_BODY_ARMOR = 41;
   public static final int SLOT_SADDLE = 42;
   public static final int NOT_FOUND_INDEX = -1;
   public static final Int2ObjectMap<EquipmentSlot> EQUIPMENT_SLOT_MAPPING = new Int2ObjectArrayMap(
      Map.of(
         EquipmentSlot.FEET.getIndex(36),
         EquipmentSlot.FEET,
         EquipmentSlot.LEGS.getIndex(36),
         EquipmentSlot.LEGS,
         EquipmentSlot.CHEST.getIndex(36),
         EquipmentSlot.CHEST,
         EquipmentSlot.HEAD.getIndex(36),
         EquipmentSlot.HEAD,
         40,
         EquipmentSlot.OFFHAND,
         41,
         EquipmentSlot.BODY,
         42,
         EquipmentSlot.SADDLE
      )
   );
   private static final Component DEFAULT_NAME = Component.translatable("container.inventory");
   private final NonNullList<ItemStack> items = NonNullList.withSize(36, ItemStack.EMPTY);
   private int selected;
   public final Player player;
   private final EntityEquipment equipment;
   private int timesChanged;

   public Component getName() {
      return DEFAULT_NAME;
   }

   public Inventory(Player var1, EntityEquipment var2) {
      this.player = var1;
      this.equipment = var2;
   }

   public void load(TypedInputList<ItemStackWithSlot> var1) {
      this.items.clear();

      for (ItemStackWithSlot var3 : var1) {
         if (var3.isValidInContainer(this.items.size())) {
            this.setItem(var3.slot(), var3.stack());
         }
      }
   }

   public boolean isEmpty() {
      for (ItemStack var2 : this.items) {
         if (!var2.isEmpty()) {
            return false;
         }
      }

      ObjectIterator var3 = EQUIPMENT_SLOT_MAPPING.values().iterator();

      while (var3.hasNext()) {
         EquipmentSlot var4 = (EquipmentSlot)var3.next();
         if (!this.equipment.get(var4).isEmpty()) {
            return false;
         }
      }

      return true;
   }

   public boolean add(ItemStack var1) {
      return this.add(-1, var1);
   }

   public boolean add(int var1, ItemStack var2) {
      if (var2.isEmpty()) {
         return false;
      }

      try {
         if (var2.isDamaged()) {
            if (var1 == -1) {
               var1 = this.getFreeSlot();
            }

            if (var1 >= 0) {
               this.items.set(var1, var2.copyAndClear());
               ((ItemStack)this.items.get(var1)).setPopTime(5);
               return true;
            } else if (this.player.hasInfiniteMaterials()) {
               var2.setCount(0);
               return true;
            } else {
               return false;
            }
         } else {
            int var3;
            do {
               var3 = var2.getCount();
               if (var1 == -1) {
                  var2.setCount(this.addResource(var2));
               } else {
                  var2.setCount(this.addResource(var1, var2));
               }
            } while (!var2.isEmpty() && var2.getCount() < var3);

            if (var2.getCount() == var3 && this.player.hasInfiniteMaterials()) {
               var2.setCount(0);
               return true;
            } else {
               return var2.getCount() < var3;
            }
         }
      } catch (Throwable var6) {
         CrashReport var4 = CrashReport.forThrowable(var6, "Adding item to inventory");
         CrashReportCategory var5 = var4.addCategory("Item being added");
         var5.setDetail("Item ID", Item.getId(var2.getItem()));
         var5.setDetail("Item data", var2.getDamageValue());
         var5.setDetail("Item name", () -> var2.getHoverName().getString());
         throw new ReportedException(var4);
      }
   }

   public boolean contains(TagKey<Item> var1) {
      for (ItemStack var3 : this) {
         if (!var3.isEmpty() && var3.is(var1)) {
            return true;
         }
      }

      return false;
   }

   public boolean contains(Predicate<ItemStack> var1) {
      for (ItemStack var3 : this) {
         if (var1.test(var3)) {
            return true;
         }
      }

      return false;
   }

   public boolean contains(ItemStack var1) {
      for (ItemStack var3 : this) {
         if (!var3.isEmpty() && ItemStack.isSameItemSameComponents(var3, var1)) {
            return true;
         }
      }

      return false;
   }

   public void save(TypedOutputList<ItemStackWithSlot> var1) {
      for (int var2 = 0; var2 < this.items.size(); var2++) {
         ItemStack var3 = (ItemStack)this.items.get(var2);
         if (!var3.isEmpty()) {
            var1.add(new ItemStackWithSlot(var2, var3));
         }
      }
   }

   public void replaceWith(Inventory var1) {
      for (int var2 = 0; var2 < this.getContainerSize(); var2++) {
         this.setItem(var2, var1.getItem(var2));
      }

      this.setSelectedSlot(var1.getSelectedSlot());
   }

   public void tick() {
      for (int var1 = 0; var1 < this.items.size(); var1++) {
         ItemStack var2 = this.getItem(var1);
         if (!var2.isEmpty()) {
            Level var10001 = this.player.level();
            int var3 = this.selected;
            int var10004;
            if (this.player != V3.p.player) {
               var10004 = var3;
            } else {
               jE var4 = _P.P();
               var10004 = var4 != null ? var4.r() : var3;
            }

            var2.inventoryTick(var10001, this.player, var1 == var10004 ? EquipmentSlot.MAINHAND : null);
         }
      }
   }

   public ItemStack getItem(int var1) {
      if (var1 < this.items.size()) {
         return (ItemStack)this.items.get(var1);
      }

      EquipmentSlot var2 = (EquipmentSlot)EQUIPMENT_SLOT_MAPPING.get(var1);
      return var2 != null ? this.equipment.get(var2) : ItemStack.EMPTY;
   }

   public ItemStack removeItem(int var1, int var2) {
      if (var1 < this.items.size()) {
         return ContainerHelper.removeItem(this.items, var1, var2);
      }

      EquipmentSlot var3 = (EquipmentSlot)EQUIPMENT_SLOT_MAPPING.get(var1);
      if (var3 != null) {
         ItemStack var4 = this.equipment.get(var3);
         if (!var4.isEmpty()) {
            return var4.split(var2);
         }
      }

      return ItemStack.EMPTY;
   }

   public void removeItem(ItemStack var1) {
      for (int var2 = 0; var2 < this.items.size(); var2++) {
         if (this.items.get(var2) == var1) {
            this.items.set(var2, ItemStack.EMPTY);
            return;
         }
      }

      ObjectIterator var5 = EQUIPMENT_SLOT_MAPPING.values().iterator();

      while (var5.hasNext()) {
         EquipmentSlot var3 = (EquipmentSlot)var5.next();
         ItemStack var4 = this.equipment.get(var3);
         if (var4 == var1) {
            this.equipment.set(var3, ItemStack.EMPTY);
            return;
         }
      }
   }

   public void clearContent() {
      this.items.clear();
      this.equipment.clear();
   }

   public void setChanged() {
      this.timesChanged++;
   }

   public void pickSlot(int var1) {
      this.setSelectedSlot(this.getSuitableHotbarSlot());
      ItemStack var2 = (ItemStack)this.items.get(this.selected);
      this.items.set(this.selected, (ItemStack)this.items.get(var1));
      this.items.set(var1, var2);
   }

   public ItemStack removeItemNoUpdate(int var1) {
      if (var1 < this.items.size()) {
         ItemStack var3 = (ItemStack)this.items.get(var1);
         this.items.set(var1, ItemStack.EMPTY);
         return var3;
      } else {
         EquipmentSlot var2 = (EquipmentSlot)EQUIPMENT_SLOT_MAPPING.get(var1);
         return var2 != null ? this.equipment.set(var2, ItemStack.EMPTY) : ItemStack.EMPTY;
      }
   }

   public ItemStack getSelectedItem() {
      int var1 = this.selected;
      int var10001;
      if (this.player != V3.p.player) {
         var10001 = var1;
      } else {
         jE var2 = _P.P();
         var10001 = var2 != null ? var2.r() : var1;
      }

      return (ItemStack)this.items.get(var10001);
   }

   public int getSelectedSlot() {
      return this.selected;
   }

   public int getContainerSize() {
      return this.items.size() + EQUIPMENT_SLOT_MAPPING.size();
   }

   public void setItem(int var1, ItemStack var2) {
      if (var1 < this.items.size()) {
         this.items.set(var1, var2);
      }

      EquipmentSlot var3 = (EquipmentSlot)EQUIPMENT_SLOT_MAPPING.get(var1);
      if (var3 != null) {
         this.equipment.set(var3, var2);
      }
   }

   public void dropAll() {
      for (int var1 = 0; var1 < this.items.size(); var1++) {
         ItemStack var2 = (ItemStack)this.items.get(var1);
         if (!var2.isEmpty()) {
            this.player.drop(var2, true, false);
            this.items.set(var1, ItemStack.EMPTY);
         }
      }

      this.equipment.dropAll(this.player);
   }

   public void fillStackedContents(StackedItemContents var1) {
      for (ItemStack var3 : this.items) {
         var1.accountSimpleStack(var3);
      }
   }

   public void addAndPickItem(ItemStack var1) {
      this.setSelectedSlot(this.getSuitableHotbarSlot());
      if (!((ItemStack)this.items.get(this.selected)).isEmpty()) {
         int var2 = this.getFreeSlot();
         if (var2 != -1) {
            this.items.set(var2, (ItemStack)this.items.get(this.selected));
         }
      }

      this.items.set(this.selected, var1);
   }

   public int findSlotMatchingItem(ItemStack var1) {
      for (int var2 = 0; var2 < this.items.size(); var2++) {
         if (!((ItemStack)this.items.get(var2)).isEmpty() && ItemStack.isSameItemSameComponents(var1, (ItemStack)this.items.get(var2))) {
            return var2;
         }
      }

      return -1;
   }

   public int getSlotWithRemainingSpace(ItemStack var1) {
      if (this.hasRemainingSpaceForItem(this.getItem(this.selected), var1)) {
         return this.selected;
      }

      if (this.hasRemainingSpaceForItem(this.getItem(40), var1)) {
         return 40;
      }

      for (int var2 = 0; var2 < this.items.size(); var2++) {
         if (this.hasRemainingSpaceForItem((ItemStack)this.items.get(var2), var1)) {
            return var2;
         }
      }

      return -1;
   }

   public int clearOrCountMatchingItems(Predicate<ItemStack> var1, int var2, Container var3) {
      int var4 = 0;
      boolean var5 = var2 == 0;
      var4 += ContainerHelper.clearOrCountMatchingItems(this, var1, var2 - var4, var5);
      var4 += ContainerHelper.clearOrCountMatchingItems(var3, var1, var2 - var4, var5);
      ItemStack var6 = this.player.containerMenu.getCarried();
      var4 += ContainerHelper.clearOrCountMatchingItems(var6, var1, var2 - var4, var5);
      if (var6.isEmpty()) {
         this.player.containerMenu.setCarried(ItemStack.EMPTY);
      }

      return var4;
   }

   private boolean hasRemainingSpaceForItem(ItemStack var1, ItemStack var2) {
      return !var1.isEmpty() && ItemStack.isSameItemSameComponents(var1, var2) && var1.isStackable() && var1.getCount() < this.getMaxStackSize(var1);
   }

   public static boolean isUsableForCrafting(ItemStack var0) {
      return !var0.isDamaged() && !var0.isEnchanted() && !var0.has(DataComponents.CUSTOM_NAME);
   }

   public void placeItemBackInInventory(ItemStack var1, boolean var2) {
      while (!var1.isEmpty()) {
         int var3 = this.getSlotWithRemainingSpace(var1);
         if (var3 == -1) {
            var3 = this.getFreeSlot();
         }

         if (var3 == -1) {
            this.player.drop(var1, false);
            break;
         }

         int var4 = var1.getMaxStackSize() - this.getItem(var3).getCount();
         if (this.add(var3, var1.split(var4)) && var2 && this.player instanceof ServerPlayer var5) {
            var5.connection.send(this.createInventoryUpdatePacket(var3));
         }
      }
   }

   public void placeItemBackInInventory(ItemStack var1) {
      this.placeItemBackInInventory(var1, true);
   }

   public int getTimesChanged() {
      return this.timesChanged;
   }

   public ItemStack removeFromSelected(boolean var1) {
      ItemStack var2 = this.getSelectedItem();
      if (var2.isEmpty()) {
         return ItemStack.EMPTY;
      }

      int var3 = this.selected;
      int var10001;
      if (this.player != V3.p.player) {
         var10001 = var3;
      } else {
         jE var4 = _P.P();
         var10001 = var4 != null ? var4.r() : var3;
      }

      return this.removeItem(var10001, var1 ? var2.getCount() : 1);
   }

   public static boolean isHotbarSlot(int var0) {
      return var0 >= 0 && var0 < 9;
   }

   public int getFreeSlot() {
      for (int var1 = 0; var1 < this.items.size(); var1++) {
         if (((ItemStack)this.items.get(var1)).isEmpty()) {
            return var1;
         }
      }

      return -1;
   }

   public int getSuitableHotbarSlot() {
      for (int var1 = 0; var1 < 9; var1++) {
         int var2 = (this.selected + var1) % 9;
         if (((ItemStack)this.items.get(var2)).isEmpty()) {
            return var2;
         }
      }

      for (int var3 = 0; var3 < 9; var3++) {
         int var4 = (this.selected + var3) % 9;
         if (!((ItemStack)this.items.get(var4)).isEnchanted()) {
            return var4;
         }
      }

      return this.selected;
   }

   private int addResource(int var1, ItemStack var2) {
      int var3 = var2.getCount();
      ItemStack var4 = this.getItem(var1);
      if (var4.isEmpty()) {
         var4 = var2.copyWithCount(0);
         this.setItem(var1, var4);
      }

      int var5 = this.getMaxStackSize(var4) - var4.getCount();
      int var6 = Math.min(var3, var5);
      if (var6 == 0) {
         return var3;
      }

      var3 -= var6;
      var4.grow(var6);
      var4.setPopTime(5);
      return var3;
   }

   private int addResource(ItemStack var1) {
      int var2 = this.getSlotWithRemainingSpace(var1);
      if (var2 == -1) {
         var2 = this.getFreeSlot();
      }

      return var2 == -1 ? var1.getCount() : this.addResource(var2, var1);
   }

   public ItemStack setSelectedItem(ItemStack var1) {
      int var2 = this.selected;
      int var10001;
      if (this.player != V3.p.player) {
         var10001 = var2;
      } else {
         jE var3 = _P.P();
         var10001 = var3 != null ? var3.r() : var2;
      }

      return (ItemStack)this.items.set(var10001, var1);
   }

   public static int getSelectionSize() {
      return 9;
   }

   public boolean stillValid(Player var1) {
      return true;
   }

   public NonNullList<ItemStack> getNonEquipmentItems() {
      return this.items;
   }

   public void setSelectedSlot(int var1) {
      if (!isHotbarSlot(var1)) {
         throw new IllegalArgumentException("Invalid selected slot");
      }

      this.selected = var1;
   }

   public ClientboundSetPlayerInventoryPacket createInventoryUpdatePacket(int var1) {
      return new ClientboundSetPlayerInventoryPacket(var1, this.getItem(var1).copy());
   }

   public int findSlotMatchingCraftingIngredient(Holder<Item> var1, ItemStack var2) {
      for (int var3 = 0; var3 < this.items.size(); var3++) {
         ItemStack var4 = (ItemStack)this.items.get(var3);
         if (!var4.isEmpty() && var4.is(var1) && isUsableForCrafting(var4) && (var2.isEmpty() || ItemStack.isSameItemSameComponents(var2, var4))) {
            return var3;
         }
      }

      return -1;
   }
}
