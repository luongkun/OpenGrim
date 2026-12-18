package net.minecraft.client.gui.screens.inventory;

import a.V3;
import a._P;
import a.po;
import a.uh;
import a.zL;
import b.b;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterForeground;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.BundleMouseActions;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.ItemSlotMouseAction;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public abstract class AbstractContainerScreen<T extends AbstractContainerMenu> extends Screen implements MenuAccess<T> {
   public static final Identifier INVENTORY_LOCATION = Identifier.withDefaultNamespace("textures/gui/container/inventory.png");
   private static final Identifier SLOT_HIGHLIGHT_BACK_SPRITE = Identifier.withDefaultNamespace("container/slot_highlight_back");
   private static final Identifier SLOT_HIGHLIGHT_FRONT_SPRITE = Identifier.withDefaultNamespace("container/slot_highlight_front");
   protected static final int BACKGROUND_TEXTURE_WIDTH = 256;
   protected static final int BACKGROUND_TEXTURE_HEIGHT = 256;
   protected static final int DEFAULT_IMAGE_WIDTH = 176;
   protected static final int DEFAULT_IMAGE_HEIGHT = 166;
   protected final int imageWidth;
   protected final int imageHeight;
   protected int titleLabelX;
   protected int titleLabelY;
   protected int inventoryLabelX;
   protected int inventoryLabelY;
   private final List<ItemSlotMouseAction> itemSlotMouseActions;
   protected final T menu;
   protected final Component playerInventoryTitle;
   public Slot hoveredSlot;
   private Slot lastClickSlot;
   public int leftPos;
   public int topPos;
   protected final Set<Slot> quickCraftSlots = Sets.newHashSet();
   public boolean isQuickCrafting;
   private int quickCraftingType;
   public int quickCraftingButton;
   public boolean skipNextRelease;
   private int quickCraftingRemainder;
   private boolean doubleclick;
   private ItemStack lastQuickMoved = ItemStack.EMPTY;

   public AbstractContainerScreen(T var1, Inventory var2, Component var3) {
      this((T)var1, var2, var3, 176, 166);
   }

   public AbstractContainerScreen(T var1, Inventory var2, Component var3, int var4, int var5) {
      super(var3);
      this.menu = (T)var1;
      this.playerInventoryTitle = var2.getDisplayName();
      this.imageWidth = var4;
      this.imageHeight = var5;
      this.skipNextRelease = true;
      this.titleLabelX = 8;
      this.titleLabelY = 6;
      this.inventoryLabelX = 8;
      this.inventoryLabelY = var5 - 94;
      this.itemSlotMouseActions = new ArrayList<>();
   }

   protected void init() {
      this.leftPos = (this.width - this.imageWidth) / 2;
      this.topPos = (this.height - this.imageHeight) / 2;
      this.itemSlotMouseActions.clear();
      this.addItemSlotMouseAction(new BundleMouseActions(this.minecraft));
   }

   public void removed() {
      if (this.minecraft.player != null) {
         this.menu.removed(this.minecraft.player);
      }
   }

   public void onClose() {
      this.minecraft.player.closeContainer();
      if (this.hoveredSlot != null) {
         this.onStopHovering(this.hoveredSlot);
      }

      super.onClose();
   }

   public void handler$bco000$fabric_screen_api_v1$extractRenderState/* $VF was: handler$bco000$fabric-screen-api-v1$extractRenderState */(
      GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5
   ) {
      ((AfterForeground)ScreenEvents.afterForeground(this).invoker()).afterForeground(this, var1, var2, var3, var4);
   }

   private void handler$bco000$fabric_screen_api_v1$callSuperMouseReleased/* $VF was: handler$bco000$fabric-screen-api-v1$callSuperMouseReleased */(
      MouseButtonEvent var1, CallbackInfoReturnable var2
   ) {
      if (super.mouseReleased(var1)) {
         var2.setReturnValue(true);
      }
   }

   private void handler$bco000$fabric_screen_api_v1$callSuperMouseReleased/* $VF was: handler$bco000$fabric-screen-api-v1$callSuperMouseReleased */(
      MouseButtonEvent var1, double var2, double var4, CallbackInfoReturnable var6
   ) {
      if (super.mouseDragged(var1, var2, var4)) {
         var6.setReturnValue(true);
      }
   }

   protected List<Component> getTooltipFromContainerItem(ItemStack var1) {
      return getTooltipFromItem(this.minecraft, var1);
   }

   private void recalculateQuickCraftRemaining() {
      ItemStack var1 = this.menu.getCarried();
      if (!var1.isEmpty() && this.isQuickCrafting) {
         if (this.quickCraftingType == 2) {
            this.quickCraftingRemainder = var1.getMaxStackSize();
         } else {
            this.quickCraftingRemainder = var1.getCount();

            for (Slot var3 : this.quickCraftSlots) {
               ItemStack var4 = var3.getItem();
               int var5 = var4.isEmpty() ? 0 : var4.getCount();
               int var6 = Math.min(var1.getMaxStackSize(), var3.getMaxStackSize(var1));
               int var7 = Math.min(AbstractContainerMenu.getQuickCraftPlaceCount(this.quickCraftSlots.size(), this.quickCraftingType, var1) + var5, var6);
               this.quickCraftingRemainder -= var7 - var5;
            }
         }
      }
   }

   private void checkHotbarMouseClicked(MouseButtonEvent var1) {
      if (this.hoveredSlot != null && this.menu.getCarried().isEmpty()) {
         if (this.minecraft.options.keySwapOffhand.matchesMouse(var1)) {
            this.slotClicked(this.hoveredSlot, this.hoveredSlot.index, 40, ContainerInput.SWAP);
            return;
         }

         for (int var2 = 0; var2 < 9; var2++) {
            if (this.minecraft.options.keyHotbarSlots[var2].matchesMouse(var1)) {
               this.slotClicked(this.hoveredSlot, this.hoveredSlot.index, var2, ContainerInput.SWAP);
            }
         }
      }
   }

   protected void extractLabels(GuiGraphicsExtractor var1, int var2, int var3) {
      var1.text(this.font, this.title, this.titleLabelX, this.titleLabelY, -12566464, false);
      var1.text(this.font, this.playerInventoryTitle, this.inventoryLabelX, this.inventoryLabelY, -12566464, false);
   }

   private void extractFloatingItem(GuiGraphicsExtractor var1, ItemStack var2, int var3, int var4, String var5) {
      var1.item(var2, var3, var4);
      var1.itemDecorations(this.font, var2, var3, var4, var5);
   }

   protected void addItemSlotMouseAction(ItemSlotMouseAction var1) {
      this.itemSlotMouseActions.add(var1);
   }

   protected boolean checkHotbarKeyPressed(KeyEvent var1) {
      if (this.menu.getCarried().isEmpty() && this.hoveredSlot != null) {
         if (this.minecraft.options.keySwapOffhand.matches(var1)) {
            this.slotClicked(this.hoveredSlot, this.hoveredSlot.index, 40, ContainerInput.SWAP);
            return true;
         }

         for (int var2 = 0; var2 < 9; var2++) {
            if (this.minecraft.options.keyHotbarSlots[var2].matches(var1)) {
               this.slotClicked(this.hoveredSlot, this.hoveredSlot.index, var2, ContainerInput.SWAP);
               return true;
            }
         }
      }

      return false;
   }

   protected void containerTick() {
   }

   public final Slot getHoveredSlot(double var1, double var3) {
      for (Slot var6 : this.menu.slots) {
         if (var6.isActive() && this.isHovering(var6, var1, var3)) {
            return var6;
         }
      }

      return null;
   }

   protected boolean hasClickedOutside(double var1, double var3, int var5, int var6) {
      return var1 < var5 || var3 < var6 || var1 >= var5 + this.imageWidth || var3 >= var6 + this.imageHeight;
   }

   protected void extractTooltip(GuiGraphicsExtractor var1, int var2, int var3) {
      if (this.hoveredSlot != null && this.hoveredSlot.hasItem()) {
         ItemStack var4 = this.hoveredSlot.getItem();
         if (this.menu.getCarried().isEmpty() || this.showTooltipWithItemInHand(var4)) {
            var1.setTooltipForNextFrame(
               this.font, this.getTooltipFromContainerItem(var4), var4.getTooltipImage(), var2, var3, (Identifier)var4.get(DataComponents.TOOLTIP_STYLE)
            );
         }
      }
   }

   protected void handleSlotStateChanged(int var1, int var2, boolean var3) {
      this.minecraft.gameMode.handleSlotStateChanged(var1, var2, var3);
   }

   private boolean showTooltipWithItemInHand(ItemStack var1) {
      return var1.getTooltipImage().map(ClientTooltipComponent::create).<Boolean>map(ClientTooltipComponent::showTooltipWithItemInHand).orElse(false);
   }

   private void quickCraftToSlots() {
      this.slotClicked(null, -999, AbstractContainerMenu.getQuickcraftMask(0, this.quickCraftingType), ContainerInput.QUICK_CRAFT);

      for (Slot var2 : this.quickCraftSlots) {
         this.slotClicked(var2, var2.index, AbstractContainerMenu.getQuickcraftMask(1, this.quickCraftingType), ContainerInput.QUICK_CRAFT);
      }

      this.slotClicked(null, -999, AbstractContainerMenu.getQuickcraftMask(2, this.quickCraftingType), ContainerInput.QUICK_CRAFT);
   }

   protected void onMouseClickAction(Slot var1, ContainerInput var2) {
      if (var1 != null && var1.hasItem()) {
         for (ItemSlotMouseAction var4 : this.itemSlotMouseActions) {
            if (var4.matches(var1)) {
               var4.onSlotClicked(var1, var2);
            }
         }
      }
   }

   protected void extractSlots(GuiGraphicsExtractor var1, int var2, int var3) {
      for (Slot var5 : this.menu.slots) {
         if (var5.isActive()) {
            this.extractSlot(var1, var5, var2, var3);
         }
      }
   }

   private void extractSlotHighlightFront(GuiGraphicsExtractor var1) {
      if (this.hoveredSlot != null && this.hoveredSlot.isHighlightable()) {
         var1.blitSprite(RenderPipelines.GUI_TEXTURED, SLOT_HIGHLIGHT_FRONT_SPRITE, this.hoveredSlot.x - 4, this.hoveredSlot.y - 4, 24, 24);
      }
   }

   private boolean shouldAddSlotToQuickCraft(Slot var1, ItemStack var2) {
      return this.isQuickCrafting
         && !var2.isEmpty()
         && (var2.getCount() > this.quickCraftSlots.size() || this.quickCraftingType == 2)
         && AbstractContainerMenu.canItemQuickReplace(var1, var2, true)
         && var1.mayPlace(var2)
         && this.menu.canDragTo(var1);
   }

   public void extractCarriedItem(GuiGraphicsExtractor var1, int var2, int var3) {
      ItemStack var4 = this.menu.getCarried();
      if (!var4.isEmpty()) {
         byte var5 = 8;
         byte var6 = 8;
         String var7 = null;
         if (this.isQuickCrafting && this.quickCraftSlots.size() > 1) {
            var4 = var4.copyWithCount(this.quickCraftingRemainder);
            if (var4.isEmpty()) {
               var7 = ChatFormatting.YELLOW + "0";
            }
         }

         var1.nextStratum();
         this.extractFloatingItem(var1, var4, var2 - 8, var3 - 8, var7);
      }
   }

   private void extractSlotHighlightBack(GuiGraphicsExtractor var1) {
      if (this.hoveredSlot != null && this.hoveredSlot.isHighlightable()) {
         var1.blitSprite(RenderPipelines.GUI_TEXTURED, SLOT_HIGHLIGHT_BACK_SPRITE, this.hoveredSlot.x - 4, this.hoveredSlot.y - 4, 24, 24);
      }
   }

   private void onStopHovering(Slot var1) {
      if (var1.hasItem()) {
         for (ItemSlotMouseAction var3 : this.itemSlotMouseActions) {
            if (var3.matches(var1)) {
               var3.onStopHovering(var1);
            }
         }
      }
   }

   public final void tick() {
      super.tick();
      if (this.minecraft.player.isAlive() && !this.minecraft.player.isRemoved()) {
         this.containerTick();
      } else {
         this.minecraft.player.closeContainer();
      }
   }

   protected void slotClicked(Slot var1, int var2, int var3, ContainerInput var4) {
      if (var1 != null) {
         var2 = var1.index;
      }

      this.onMouseClickAction(var1, var4);
      this.minecraft.gameMode.handleContainerInput(this.menu.containerId, var2, var3, var4, this.minecraft.player);
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      this.extractContents(var1, var2, var3, var4);
      this.handler$bco000$fabric_screen_api_v1$extractRenderState/* $VF was: handler$bco000$fabric-screen-api-v1$extractRenderState */(
         var1, var2, var3, var4, null
      );
      this.extractCarriedItem(var1, var2, var3);
      this.extractTooltip(var1, var2, var3);
   }

   public boolean isPauseScreen() {
      return false;
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      b var11 = new b(true);
      var1 = var1;
      AbstractContainerScreen var12 = this;
      uh var13 = _P.H(uh.class);
      if (var13 != null && var13.L()) {
         var13.D(new zL(var12), var1.x(), var1.y(), var1.button());
      }

      po var14 = _P.U();
      if (var14 != null && V3.p.options.keyPickItem.matchesMouse(var1) && var14.g().x(new zL(var12), var1.x(), var1.y())) {
         var11.d(true);
      }

      if (var11.a()) {
         return (Boolean)var11.b();
      }

      if (super.mouseClicked(var1, var2)) {
         return true;
      }

      boolean var3 = this.minecraft.options.keyPickItem.matchesMouse(var1) && this.minecraft.player.hasInfiniteMaterials();
      Slot var4 = this.getHoveredSlot(var1.x(), var1.y());
      this.doubleclick = this.lastClickSlot == var4 && var2;
      this.skipNextRelease = false;
      if (var1.button() != 0 && var1.button() != 1 && !var3) {
         this.checkHotbarMouseClicked(var1);
      } else {
         int var5 = this.leftPos;
         int var6 = this.topPos;
         boolean var7 = this.hasClickedOutside(var1.x(), var1.y(), var5, var6);
         int var8 = -1;
         if (var4 != null) {
            var8 = var4.index;
         }

         if (var7) {
            var8 = -999;
         }

         if (var8 != -1 && !this.isQuickCrafting) {
            if (this.menu.getCarried().isEmpty()) {
               if (var3) {
                  this.slotClicked(var4, var8, var1.button(), ContainerInput.CLONE);
               } else {
                  boolean var9 = var8 != -999 && var1.hasShiftDown();
                  ContainerInput var10 = ContainerInput.PICKUP;
                  if (var9) {
                     this.lastQuickMoved = var4 != null && var4.hasItem() ? var4.getItem().copy() : ItemStack.EMPTY;
                     var10 = ContainerInput.QUICK_MOVE;
                  } else if (var8 == -999) {
                     var10 = ContainerInput.THROW;
                  }

                  this.slotClicked(var4, var8, var1.button(), var10);
               }

               this.skipNextRelease = true;
            } else {
               this.isQuickCrafting = true;
               this.quickCraftingButton = var1.button();
               this.quickCraftSlots.clear();
               if (var1.button() == 0) {
                  this.quickCraftingType = 0;
               } else if (var1.button() == 1) {
                  this.quickCraftingType = 1;
               } else if (var3) {
                  this.quickCraftingType = 2;
               }
            }
         }
      }

      this.lastClickSlot = var4;
      return true;
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      new b(false);
      var1 = var1;
      uh var11 = _P.H(uh.class);
      if (var11 != null && var11.L()) {
         AbstractContainerScreen var12 = this;
         var11.l(new zL(var12), var1.x(), var1.y(), var1.button());
      }

      CallbackInfoReturnable var9 = new CallbackInfoReturnable("mouseReleased", true);
      this.handler$bco000$fabric_screen_api_v1$callSuperMouseReleased/* $VF was: handler$bco000$fabric-screen-api-v1$callSuperMouseReleased */(var1, var9);
      if (var9.isCancelled()) {
         return var9.getReturnValueZ();
      }

      Slot var2 = this.getHoveredSlot(var1.x(), var1.y());
      int var3 = this.leftPos;
      int var4 = this.topPos;
      boolean var5 = this.hasClickedOutside(var1.x(), var1.y(), var3, var4);
      int var6 = -1;
      if (var2 != null) {
         var6 = var2.index;
      }

      if (var5) {
         var6 = -999;
      }

      if (this.doubleclick && var2 != null && var1.button() == 0 && this.menu.canTakeItemForPickAll(ItemStack.EMPTY, var2)) {
         if (var1.hasShiftDown()) {
            if (!this.lastQuickMoved.isEmpty()) {
               for (Slot var8 : this.menu.slots) {
                  if (var8 != null
                     && var8.mayPickup(this.minecraft.player)
                     && var8.hasItem()
                     && var8.container == var2.container
                     && AbstractContainerMenu.canItemQuickReplace(var8, this.lastQuickMoved, true)) {
                     this.slotClicked(var8, var8.index, var1.button(), ContainerInput.QUICK_MOVE);
                  }
               }
            }
         } else {
            this.slotClicked(var2, var6, var1.button(), ContainerInput.PICKUP_ALL);
         }

         this.doubleclick = false;
      } else {
         if (this.isQuickCrafting && this.quickCraftingButton != var1.button()) {
            this.isQuickCrafting = false;
            this.quickCraftSlots.clear();
            this.skipNextRelease = true;
            return true;
         }

         if (this.skipNextRelease) {
            this.skipNextRelease = false;
            return true;
         }

         if (this.isQuickCrafting && !this.quickCraftSlots.isEmpty()) {
            this.quickCraftToSlots();
         } else if (!this.menu.getCarried().isEmpty()) {
            if (this.minecraft.options.keyPickItem.matchesMouse(var1)) {
               this.slotClicked(var2, var6, var1.button(), ContainerInput.CLONE);
            } else {
               boolean var7 = var6 != -999 && var1.hasShiftDown();
               if (var7) {
                  this.lastQuickMoved = var2 != null && var2.hasItem() ? var2.getItem().copy() : ItemStack.EMPTY;
               }

               this.slotClicked(var2, var6, var1.button(), var7 ? ContainerInput.QUICK_MOVE : ContainerInput.PICKUP);
            }
         }
      }

      this.isQuickCrafting = false;
      return super.mouseReleased(var1);
   }

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      new b(false);
      var1 = var1;
      uh var10 = _P.H(uh.class);
      if (var10 != null && var10.L()) {
         AbstractContainerScreen var11 = this;
         var10.I(new zL(var11), var1.x(), var1.y(), var1.button());
      }

      CallbackInfoReturnable var8 = new CallbackInfoReturnable("mouseDragged", true);
      this.handler$bco000$fabric_screen_api_v1$callSuperMouseReleased/* $VF was: handler$bco000$fabric-screen-api-v1$callSuperMouseReleased */(
         var1, var2, var4, var8
      );
      if (var8.isCancelled()) {
         return var8.getReturnValueZ();
      } else {
         Slot var6 = this.getHoveredSlot(var1.x(), var1.y());
         ItemStack var7 = this.menu.getCarried();
         if (var6 != null && this.shouldAddSlotToQuickCraft(var6, var7) && this.quickCraftSlots.add(var6)) {
            this.recalculateQuickCraftRemaining();
            return true;
         } else {
            return var6 == null && this.menu.getCarried().isEmpty() ? super.mouseDragged(var1, var2, var4) : true;
         }
      }
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      b var11 = new b(true);
      uh var12 = _P.H(uh.class);
      AbstractContainerScreen var13 = this;
      if (var12 != null && var12.L() && var12.p(new zL(var13), var1, var3, var7)) {
         var11.d(true);
      }

      if (var11.a()) {
         return (Boolean)var11.b();
      }

      if (this.hoveredSlot != null && this.hoveredSlot.hasItem()) {
         for (ItemSlotMouseAction var10 : this.itemSlotMouseActions) {
            if (var10.matches(this.hoveredSlot) && var10.onMouseScrolled(var5, var7, this.hoveredSlot.index, this.hoveredSlot.getItem())) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean isInGameUi() {
      return true;
   }

   public boolean keyPressed(KeyEvent var1) {
      if (super.keyPressed(var1)) {
         return true;
      }

      if (this.minecraft.options.keyInventory.matches(var1)) {
         this.onClose();
         return true;
      }

      this.checkHotbarKeyPressed(var1);
      if (this.hoveredSlot != null && this.hoveredSlot.hasItem()) {
         if (this.minecraft.options.keyPickItem.matches(var1)) {
            this.slotClicked(this.hoveredSlot, this.hoveredSlot.index, 0, ContainerInput.CLONE);
         } else if (this.minecraft.options.keyDrop.matches(var1)) {
            this.slotClicked(this.hoveredSlot, this.hoveredSlot.index, var1.hasControlDown() ? 1 : 0, ContainerInput.THROW);
         }
      }

      return false;
   }

   public T getMenu() {
      return this.menu;
   }

   public void extractContents(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      int var5 = this.leftPos;
      int var6 = this.topPos;
      super.extractRenderState(var1, var2, var3, var4);
      var1.pose().pushMatrix();
      var1.pose().translate(var5, var6);
      this.extractLabels(var1, var2, var3);
      Slot var7 = this.hoveredSlot;
      this.hoveredSlot = this.getHoveredSlot(var2, var3);
      this.extractSlotHighlightBack(var1);
      this.extractSlots(var1, var2, var3);
      this.extractSlotHighlightFront(var1);
      if (var7 != null && var7 != this.hoveredSlot) {
         this.onStopHovering(var7);
      }

      var1.pose().popMatrix();
   }

   protected void extractSlot(GuiGraphicsExtractor var1, Slot var2, int var3, int var4) {
      int var5 = var2.x;
      int var6 = var2.y;
      ItemStack var7 = var2.getItem();
      boolean var8 = false;
      boolean var9 = false;
      ItemStack var10 = this.menu.getCarried();
      String var11 = null;
      if (this.isQuickCrafting && this.quickCraftSlots.contains(var2) && !var10.isEmpty()) {
         if (this.quickCraftSlots.size() == 1) {
            return;
         }

         if (AbstractContainerMenu.canItemQuickReplace(var2, var10, true) && this.menu.canDragTo(var2)) {
            var8 = true;
            int var12 = Math.min(var10.getMaxStackSize(), var2.getMaxStackSize(var10));
            int var13 = var2.getItem().isEmpty() ? 0 : var2.getItem().getCount();
            int var14 = AbstractContainerMenu.getQuickCraftPlaceCount(this.quickCraftSlots.size(), this.quickCraftingType, var10) + var13;
            if (var14 > var12) {
               var14 = var12;
               var11 = ChatFormatting.YELLOW.toString() + var12;
            }

            var7 = var10.copyWithCount(var14);
         } else {
            this.quickCraftSlots.remove(var2);
            this.recalculateQuickCraftRemaining();
         }
      }

      if (var7.isEmpty() && var2.isActive()) {
         Identifier var15 = var2.getNoItemIcon();
         if (var15 != null) {
            var1.blitSprite(RenderPipelines.GUI_TEXTURED, var15, var5, var6, 16, 16);
            var9 = true;
         }
      }

      if (!var9) {
         if (var8) {
            var1.fill(var5, var6, var5 + 16, var6 + 16, -2130706433);
         }

         int var16 = var2.x + var2.y * this.imageWidth;
         if (var2.isFake()) {
            var1.fakeItem(var7, var5, var6, var16);
         } else {
            var1.item(var7, var5, var6, var16);
         }

         var1.itemDecorations(this.font, var7, var5, var6, var11);
      }
   }

   protected boolean isHovering(int var1, int var2, int var3, int var4, double var5, double var7) {
      int var9 = this.leftPos;
      int var10 = this.topPos;
      var5 -= var9;
      var7 -= var10;
      return var5 >= var1 - 1 && var5 < var1 + var3 + 1 && var7 >= var2 - 1 && var7 < var2 + var4 + 1;
   }

   private boolean isHovering(Slot var1, double var2, double var4) {
      return this.isHovering(var1.x, var1.y, 16, 16, var2, var4);
   }
}
