package net.minecraft.client.gui.screens;

import a.C0B;
import a.G6;
import a.J9;
import a.JK;
import a.JR;
import a.Jz;
import a.Li;
import a.aW;
import a.fS;
import b.b;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.ActiveTextCollector.ClickableStyleFinder;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.ChatComponent.DisplayMode;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.ChatScreen.1;
import net.minecraft.client.gui.screens.ChatScreen.ExitReason;
import net.minecraft.client.gui.screens.multiplayer.RestrictionsScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.multiplayer.chat.ChatAbilities;
import net.minecraft.client.multiplayer.chat.ChatListener;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.ClickEvent.Custom;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.util.StringUtil;
import org.apache.commons.lang3.StringUtils;

public class ChatScreen extends Screen {
   public static final double MOUSE_SCROLL_SPEED = 7.0;
   private static final Component USAGE_TEXT = Component.translatable("chat_screen.usage");
   private static final Component RESTRICTED_NARRATION_TEXT = Component.translatable("chat_screen.restricted.narration");
   public static final int USAGE_BACKGROUND_COLOR = -805306368;
   private final boolean closeOnSubmit;
   private String historyBuffer = "";
   private int historyPos = -1;
   protected EditBox input;
   protected String initial;
   protected boolean isDraft;
   private DisplayMode displayMode = DisplayMode.FOREGROUND;
   protected ExitReason exitReason = ExitReason.INTERRUPTED;
   private CommandSuggestions commandSuggestions;

   public ChatScreen(String var1, boolean var2) {
      this(var1, var2, true);
   }

   public ChatScreen(String var1, boolean var2, boolean var3) {
      super(Component.translatable("chat_screen.title"));
      this.closeOnSubmit = var3;
      this.initial = var1;
      this.isDraft = var2;
   }

   protected void init() {
      this.historyPos = this.minecraft.gui.hud.getChat().getRecentChat().size();
      this.input = new 1(this, this.minecraft.fontFilterFishy, 4, this.height - 12, this.width - 4, 12, Component.translatable("chat.editBox"));
      this.input.setMaxLength(256);
      this.input.setBordered(false);
      this.input.setValue(this.initial);
      this.input.setResponder(this::onEdited);
      this.input.addFormatter(this::formatChat);
      this.input.setCanLoseFocus(false);
      this.addRenderableWidget(this.input);
      this.commandSuggestions = new CommandSuggestions(this.minecraft, this, this.input, this.font, false, false, 1, 10, true, -805306368);
      this.commandSuggestions.setAllowHiding(false);
      this.commandSuggestions.setAllowSuggestions(false);
      ChatAbilities var1 = this.minecraft.player.chatAbilities();
      this.displayMode = var1.hasAnyRestrictions() ? DisplayMode.FOREGROUND_RESTRICTED : DisplayMode.FOREGROUND;
      this.commandSuggestions.setRestrictions(var1.canSendMessages(), var1.canSendCommands());
      this.commandSuggestions.updateCommandInfo();
   }

   public void removed() {
      new b(false);
      J9 var2 = new J9();
      var2.R();
      this.minecraft.gui.hud.getChat().resetChatScroll();
      this.initial = this.input.getValue();
      if (this.shouldDiscardDraft() || StringUtils.isBlank(this.initial)) {
         this.minecraft.gui.hud.getChat().discardDraft();
      } else if (!this.isDraft) {
         this.minecraft.gui.hud.getChat().saveAsDraft(this.initial);
      }
   }

   public void resize(int var1, int var2) {
      this.initial = this.input.getValue();
      this.init(var1, var2);
   }

   public void onClose() {
      this.exitReason = ExitReason.INTENTIONAL;
      super.onClose();
   }

   private FormattedCharSequence formatChat(String var1, int var2) {
      return this.isDraft ? FormattedCharSequence.forward(var1, Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true)) : null;
   }

   private void onEdited(String var1) {
      this.commandSuggestions.setAllowSuggestions(true);
      this.commandSuggestions.updateCommandInfo();
      this.isDraft = false;
   }

   protected boolean shouldDiscardDraft() {
      return this.exitReason != ExitReason.INTERRUPTED
         && (this.exitReason != ExitReason.INTENTIONAL || !(Boolean)this.minecraft.options.saveChatDrafts().get());
   }

   public void handleChatInput(String var1, boolean var2) {
      var1 = this.normalizeChatMessage(var1);
      if (!var1.isEmpty()) {
         if (var2) {
            this.minecraft.gui.hud.getChat().addRecentChat(var1);
         }

         if (var1.startsWith("/")) {
            this.minecraft.player.connection.sendCommand(var1.substring(1));
         } else {
            this.minecraft.player.connection.sendChat(var1);
         }
      }
   }

   public void moveInHistory(int var1) {
      int var2 = this.historyPos + var1;
      int var3 = this.minecraft.gui.hud.getChat().getRecentChat().size();
      var2 = Mth.clamp(var2, 0, var3);
      if (var2 != this.historyPos) {
         if (var2 == var3) {
            this.historyPos = var3;
            this.input.setValue(this.historyBuffer);
         } else {
            if (this.historyPos == var3) {
               this.historyBuffer = this.input.getValue();
            }

            this.input.setValue((String)this.minecraft.gui.hud.getChat().getRecentChat().get(var2));
            this.commandSuggestions.setAllowSuggestions(false);
            this.historyPos = var2;
         }
      }
   }

   private boolean insertionClickMode() {
      return this.minecraft.hasShiftDown();
   }

   public String normalizeChatMessage(String var1) {
      return StringUtil.trimChatMessage(StringUtils.normalizeSpace(var1.trim()));
   }

   private boolean handleComponentClicked(Style var1, boolean var2) {
      Object var3 = var1.getClickEvent();
      if (var2) {
         if (var1.getInsertion() != null) {
            this.insertText(var1.getInsertion(), false);
         }
      } else if (var3 != null) {
         switch (var3) {
            case Custom var6 when var6.id().equals(ChatComponent.QUEUE_EXPAND_ID):
               ChatListener var8 = this.minecraft.gui.chatListener();
               if (var8.queueSize() != 0L) {
                  var8.acceptNextDelayedMessage();
               }
               break;
            case Custom var7 when var7.id().equals(ChatComponent.GO_TO_RESTRICTIONS_SCREEN):
               this.minecraft.gui.setScreen(new RestrictionsScreen(this, this.minecraft.player.chatAbilities()));
               break;
            default:
               defaultHandleGameClickEvent((ClickEvent)var3, this.minecraft, this);
         }

         return true;
      }

      return false;
   }

   protected void setInitialFocus() {
      this.setInitialFocus(this.input);
   }

   public void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      var1.fill(2, this.height - 14, this.width - 2, this.height - 2, this.minecraft.options.getBackgroundColor(Integer.MIN_VALUE));
      this.minecraft
         .gui
         .hud
         .getChat()
         .extractRenderState(var1, this.font, this.minecraft.gui.hud.getGuiTicks(), var2, var3, this.displayMode, this.insertionClickMode());
      super.extractRenderState(var1, var2, var3, var4);
      this.commandSuggestions.extractRenderState(var1, var2, var3);
   }

   public boolean isAllowedInPortal() {
      return true;
   }

   public boolean isPauseScreen() {
      return false;
   }

   protected void updateNarrationState(NarrationElementOutput var1) {
      var1.add(NarratedElementType.TITLE, this.getTitle());
      if (this.displayMode.showRestrictedPrompt) {
         var1.add(NarratedElementType.USAGE, CommonComponents.joinForNarration(new Component[]{USAGE_TEXT, RESTRICTED_NARRATION_TEXT}));
      } else {
         var1.add(NarratedElementType.USAGE, USAGE_TEXT);
      }

      String var2 = this.input.getValue();
      if (!var2.isEmpty()) {
         var1.nest().add(NarratedElementType.TITLE, Component.translatable("chat_screen.message", new Object[]{var2}));
      }
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      b var6 = new b(true);
      var1 = var1;
      C0B var7 = G6.f(1.0);
      JR var8 = new JR(var7.nk(), var7.nL(), aW.s(var1.button()));
      var8.R();
      if (var8.w()) {
         var6.d(true);
      }

      if (var6.a()) {
         return (Boolean)var6.b();
      }

      if (this.commandSuggestions.mouseClicked(var1)) {
         return true;
      }

      if (var1.button() == 0) {
         int var3 = this.minecraft.getWindow().getGuiScaledHeight();
         ClickableStyleFinder var4 = new ClickableStyleFinder(this.getFont(), (int)var1.x(), (int)var1.y()).includeInsertions(this.insertionClickMode());
         this.minecraft.gui.hud.getChat().captureClickableText(var4, var3, this.minecraft.gui.hud.getGuiTicks(), this.displayMode);
         Style var5 = var4.result();
         if (var5 != null && this.handleComponentClicked(var5, this.insertionClickMode())) {
            this.initial = this.input.getValue();
            return true;
         }
      }

      return super.mouseClicked(var1, var2);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      b var9 = new b(true);
      C0B var10 = G6.f(1.0);
      Jz var11 = new Jz(var10.nk(), var10.nL(), var7);
      var11.R();
      if (var11.w()) {
         var9.d(true);
      }

      if (var9.a()) {
         return (Boolean)var9.b();
      }

      var7 = Mth.clamp(var7, -1.0, 1.0);
      if (this.commandSuggestions.mouseScrolled(var7)) {
         return true;
      }

      if (!this.minecraft.hasShiftDown()) {
         var7 *= 7.0;
      }

      this.minecraft.gui.hud.getChat().scrollChat((int)var7);
      return true;
   }

   public void insertText(String var1, boolean var2) {
      if (var2) {
         this.input.setValue(var1);
      } else {
         this.input.insertText(var1);
      }
   }

   public boolean keyPressed(KeyEvent var1) {
      b var4 = new b(true);
      var1 = var1;
      JK var5 = new JK(fS.O(var1.key()), var1.scancode(), var1.modifiers());
      var5.R();
      if (var5.w()) {
         var4.d(true);
      }

      if (var4.a()) {
         return (Boolean)var4.b();
      }

      if (this.commandSuggestions.keyPressed(var1)) {
         return true;
      }

      if (this.isDraft && var1.key() == 259) {
         this.input.setValue("");
         this.isDraft = false;
         return true;
      }

      if (super.keyPressed(var1)) {
         return true;
      }

      if (var1.isConfirmation()) {
         if (!this.commandSuggestions.hasAllowedInput()) {
            return true;
         }

         this.handleChatInput(this.input.getValue(), true);
         if (this.closeOnSubmit) {
            this.exitReason = ExitReason.DONE;
            Object var3 = null;
            Gui var2 = this.minecraft.gui;
            Li.f(var2, (Screen)var3, this);
         } else {
            this.input.setValue("");
            this.minecraft.gui.hud.getChat().resetChatScroll();
         }

         return true;
      } else {
         switch (var1.key()) {
            case 264:
               this.moveInHistory(1);
               break;
            case 265:
               this.moveInHistory(-1);
               break;
            case 266:
               this.minecraft.gui.hud.getChat().scrollChat(this.minecraft.gui.hud.getChat().getLinesPerPage() - 1);
               break;
            case 267:
               this.minecraft.gui.hud.getChat().scrollChat(-this.minecraft.gui.hud.getChat().getLinesPerPage() + 1);
               break;
            default:
               return false;
         }

         return true;
      }
   }
}
