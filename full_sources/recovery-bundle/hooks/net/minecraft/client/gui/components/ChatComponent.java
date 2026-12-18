package net.minecraft.client.gui.components;

import a.Dr;
import a._P;
import a.xi;
import b.b;
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.ChatFormatting;
import net.minecraft.Optionull;
import net.minecraft.client.CommandHistory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ActiveTextCollector;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ChatComponent.1;
import net.minecraft.client.gui.components.ChatComponent.AlphaCalculator;
import net.minecraft.client.gui.components.ChatComponent.ChatGraphicsAccess;
import net.minecraft.client.gui.components.ChatComponent.ChatMethod;
import net.minecraft.client.gui.components.ChatComponent.ClickableTextOnlyGraphicsAccess;
import net.minecraft.client.gui.components.ChatComponent.DelayedMessageDeletion;
import net.minecraft.client.gui.components.ChatComponent.DisplayMode;
import net.minecraft.client.gui.components.ChatComponent.Draft;
import net.minecraft.client.gui.components.ChatComponent.DrawingBackgroundGraphicsAccess;
import net.minecraft.client.gui.components.ChatComponent.DrawingFocusedGraphicsAccess;
import net.minecraft.client.gui.components.ChatComponent.LineConsumer;
import net.minecraft.client.gui.components.ChatComponent.State;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.ChatScreen.ChatConstructor;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.client.multiplayer.chat.GuiMessage.Line;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.ClickEvent.Custom;
import net.minecraft.network.chat.HoverEvent.ShowText;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.ArrayListDeque;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import org.slf4j.Logger;

public class ChatComponent {
   private static final Logger LOGGER = LogUtils.getLogger();
   private static final int MAX_CHAT_HISTORY = 100;
   private static final int MESSAGE_INDENT = 4;
   private static final int BOTTOM_MARGIN = 40;
   private static final int TOOLTIP_MAX_WIDTH = 210;
   private static final int TIME_BEFORE_MESSAGE_DELETION = 60;
   private static final Component DELETED_CHAT_MESSAGE = Component.translatable("chat.deleted_marker").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
   public static final int MESSAGE_BOTTOM_TO_MESSAGE_TOP = 8;
   public static final Identifier QUEUE_EXPAND_ID = Identifier.withDefaultNamespace("internal/expand_chat_queue");
   private static final Style QUEUE_EXPAND_TEXT_STYLE = Style.EMPTY
      .withClickEvent(new Custom(QUEUE_EXPAND_ID, Optional.empty()))
      .withHoverEvent(new ShowText(Component.translatable("chat.queue.tooltip")));
   public static final Identifier GO_TO_RESTRICTIONS_SCREEN = Identifier.withDefaultNamespace("internal/go_to_restrictions_screen");
   private static final Component RESTRICTED_CHAT_MESSAGE = Component.translatable("chat_screen.restricted")
      .withStyle(Style.EMPTY.withColor(ChatFormatting.RED).withUnderlined(true).withClickEvent(new Custom(GO_TO_RESTRICTIONS_SCREEN, Optional.empty())));
   private static final Component RESTRICTED_CHAT_MESSAGE_WITH_HOVER = ComponentUtils.mergeStyles(
      RESTRICTED_CHAT_MESSAGE, Style.EMPTY.withHoverEvent(new ShowText(Component.translatable("chat_screen.restricted")))
   );
   private final Minecraft minecraft;
   private final CommandHistory commandHistory;
   private final ArrayListDeque<String> recentChat = new ArrayListDeque(100);
   private final List<GuiMessage> allMessages = Lists.newArrayList();
   private final List<Line> trimmedMessages = Lists.newArrayList();
   private int chatScrollbarPos;
   private boolean newMessageSinceScroll;
   private Draft latestDraft;
   private ChatScreen preservedScreen;
   private final List<DelayedMessageDeletion> messageDeletionQueue = new ArrayList<>();
   private Predicate<GuiMessage> visibleMessageFilter = var0 -> true;

   public ChatComponent(Minecraft var1) {
      this.minecraft = var1;
      this.commandHistory = new CommandHistory(var1.gameDirectory.toPath());
      this.recentChat.addAll(this.commandHistory.history());
   }

   public void tick() {
      if (!this.messageDeletionQueue.isEmpty()) {
         this.processMessageDeletionQueue();
      }
   }

   private void addMessage(Component var1, MessageSignature var2, GuiMessageSource var3, GuiMessageTag var4) {
      GuiMessage var5 = new GuiMessage(this.minecraft.gui.hud.getGuiTicks(), var1, var2, var3, var4);
      if (this.visibleMessageFilter.test(var5)) {
         this.logChatMessage(var5);
         this.addMessageToDisplayQueue(var5);
         this.addMessageToQueue(var5);
      }
   }

   public void scrollChat(int var1) {
      this.chatScrollbarPos += var1;
      int var2 = this.trimmedMessages.size();
      if (this.chatScrollbarPos > var2 - this.getLinesPerPage()) {
         this.chatScrollbarPos = var2 - this.getLinesPerPage();
      }

      if (this.chatScrollbarPos <= 0) {
         this.chatScrollbarPos = 0;
         this.newMessageSinceScroll = false;
      }
   }

   private void processMessageDeletionQueue() {
      int var1 = this.minecraft.gui.hud.getGuiTicks();
      this.messageDeletionQueue.removeIf(var2 -> var1 >= var2.deletableAfter() ? this.deleteMessageOrDelay(var2.signature()) == null : false);
   }

   private double getScale() {
      return (Double)this.minecraft.options.chatScale().get();
   }

   public static double defaultUnfocusedPct() {
      short var0 = 180;
      byte var1 = 20;
      return 70.0 / (getHeight(1.0) - 20);
   }

   public void rescaleChat() {
      this.resetChatScroll();
      this.refreshTrimmedMessages();
   }

   public void addClientSystemMessage(Component var1) {
      this.addMessage(var1, null, GuiMessageSource.SYSTEM_CLIENT, GuiMessageTag.systemSinglePlayer());
   }

   public void extractRenderState(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, DisplayMode var6, boolean var7) {
      var1.pose().pushMatrix();
      this.extractRenderState(
         (ChatGraphicsAccess)(var6.foreground ? new DrawingFocusedGraphicsAccess(var1, var2, var4, var5, var7) : new DrawingBackgroundGraphicsAccess(var1)),
         var1.guiHeight(),
         var3,
         var6
      );
      var1.pose().popMatrix();
   }

   private void extractRenderState(ChatGraphicsAccess var1, int var2, int var3, DisplayMode var4) {
      boolean var5 = var4.foreground;
      boolean var6 = var4.showRestrictedPrompt;
      int var7 = this.trimmedMessages.size();
      if (var7 > 0 || var6) {
         ProfilerFiller var8 = Profiler.get();
         var8.push("chat");
         float var9 = (float)this.getScale();
         int var10 = Mth.ceil(this.getWidth() / var9);
         int var11 = Mth.floor((var2 - 40) / var9);
         float var12 = ((Double)this.minecraft.options.chatOpacity().get()).floatValue() * 0.9F + 0.1F;
         float var13 = ((Double)this.minecraft.options.textBackgroundOpacity().get()).floatValue();
         byte var14 = 9;
         byte var15 = 8;
         double var16 = (Double)this.minecraft.options.chatLineSpacing().get();
         int var18 = (int)(var14 * (var16 + 1.0));
         int var19 = (int)Math.round(8.0 * (var16 + 1.0) - 4.0 * var16);
         long var20 = this.minecraft.gui.chatListener().queueSize();
         AlphaCalculator var22 = var5 ? AlphaCalculator.FULLY_VISIBLE : AlphaCalculator.timeBased(var3);
         var1.updatePose(var1x -> {
            var1x.scale(var9, var9);
            var1x.translate(4.0F, 0.0F);
         });
         int var23 = this.forEachLine(var22, (var5x, var6x, var7x) -> {
            int var8x = var11 - var6x * var18;
            int var9x = var8x - var18;
            var1.fill(-4, var9x, var10 + 4 + 4, var8x, ARGB.black(var7x * var13));
         });
         int var24 = var11 - (var23 + 1) * var18;
         if (var20 > 0L) {
            var1.fill(-2, var11, var10 + 4, var11 + var14, ARGB.black(var13));
         }

         if (var6) {
            var1.fill(-2, var24, var10 + 4 + 4, var24 + var18, ARGB.black(var13));
         }

         this.forEachLine(var22, new 1(this, var11, var18, var19, var1, var12, var14));
         if (var20 > 0L) {
            int var25 = var11 + var14;
            MutableComponent var26 = Component.translatable("chat.queue", new Object[]{var20}).setStyle(QUEUE_EXPAND_TEXT_STYLE);
            var1.handleMessage(var25 - 8, 0.5F * var12, var26.getVisualOrderText());
         }

         if (var6) {
            int var32 = this.minecraft.font.width(RESTRICTED_CHAT_MESSAGE);
            FormattedCharSequence var34 = var32 > var10
               ? ComponentRenderUtils.clipText(RESTRICTED_CHAT_MESSAGE_WITH_HOVER, this.minecraft.font, var10)
               : RESTRICTED_CHAT_MESSAGE.getVisualOrderText();
            var1.handleMessage(var24 + var18 - var19 - 1, var12, var34);
         }

         if (var7 > 0 && var5) {
            int var33 = var23 * var18;
            int var35 = var7 * var18;
            int var27 = this.chatScrollbarPos * var33 / var7 - var11;
            int var28 = var33 * var33 / var35;
            if (var35 != var33) {
               int var29 = var27 > 0 ? 170 : 96;
               int var30 = this.newMessageSinceScroll ? 13382451 : 3355562;
               int var31 = var10 + 4;
               var1.fill(var31, -var27, var31 + 2, -var27 - var28, ARGB.color(var29, var30));
               var1.fill(var31 + 2, -var27, var31 + 1, -var27 - var28, ARGB.color(var29, 13421772));
            }
         }

         var8.pop();
      }
   }

   public static int getWidth(double var0) {
      short var2 = 320;
      byte var3 = 40;
      return Mth.floor(var0 * 280.0 + 40.0);
   }

   private int getWidth() {
      return getWidth((Double)this.minecraft.options.chatWidth().get());
   }

   public static int getHeight(double var0) {
      short var2 = 180;
      byte var3 = 20;
      return Mth.floor(var0 * 160.0 + 20.0);
   }

   private int getHeight() {
      return getHeight(
         this.isChatFocused() ? (Double)this.minecraft.options.chatHeightFocused().get() : (Double)this.minecraft.options.chatHeightUnfocused().get()
      );
   }

   private void logChatMessage(GuiMessage var1) {
      b var4 = new b(true);
      var1 = var1;
      xi var5 = _P.H(xi.class);
      if (var5 != null && var5.L()) {
         var4.c(true);
      }

      if (!var4.a()) {
         String var2 = var1.content().getString().replaceAll("\r", "\\\\r").replaceAll("\n", "\\\\n");
         String var3 = (String)Optionull.map(var1.tag(), GuiMessageTag::logTag);
         if (var3 != null) {
            LOGGER.info("[{}] [CHAT] {}", var3, var2);
         } else {
            LOGGER.info("[CHAT] {}", var2);
         }
      }
   }

   private int forEachLine(AlphaCalculator var1, LineConsumer var2) {
      int var3 = this.getLinesPerPage();
      int var4 = 0;

      for (int var5 = Math.min(this.trimmedMessages.size() - this.chatScrollbarPos, var3) - 1; var5 >= 0; var5--) {
         int var6 = var5 + this.chatScrollbarPos;
         Line var7 = this.trimmedMessages.get(var6);
         float var8 = var1.calculate(var7);
         if (var8 > 1.0E-5F) {
            var4++;
            var2.accept(var7, var5, var8);
         }
      }

      return var4;
   }

   private void addMessageToDisplayQueue(GuiMessage var1) {
      int var2 = Mth.floor(this.getWidth() / this.getScale());
      List var3 = var1.splitLines(this.minecraft.font, var2);
      boolean var4 = this.isChatFocused();

      for (int var5 = 0; var5 < var3.size(); var5++) {
         FormattedCharSequence var6 = (FormattedCharSequence)var3.get(var5);
         if (var4 && this.chatScrollbarPos > 0) {
            this.newMessageSinceScroll = true;
            this.scrollChat(1);
         }

         boolean var7 = var5 == var3.size() - 1;
         this.trimmedMessages.addFirst(new Line(var1, var6, var7));
      }

      while (this.trimmedMessages.size() > 100) {
         this.trimmedMessages.removeLast();
      }
   }

   private static GuiMessage createDeletedMarker(GuiMessage var0) {
      return new GuiMessage(var0.addedTime(), DELETED_CHAT_MESSAGE, null, GuiMessageSource.SYSTEM_SERVER, GuiMessageTag.system());
   }

   public void resetChatScroll() {
      this.chatScrollbarPos = 0;
      this.newMessageSinceScroll = false;
   }

   public int getLinesPerPage() {
      return this.getHeight() / this.getLineHeight();
   }

   private void refreshTrimmedMessages() {
      this.trimmedMessages.clear();

      for (GuiMessage var2 : Lists.reverse(this.allMessages)) {
         if (this.visibleMessageFilter.test(var2)) {
            this.addMessageToDisplayQueue(var2);
         }
      }
   }

   private void addMessageToQueue(GuiMessage var1) {
      this.allMessages.addFirst(var1);

      while (this.allMessages.size() > 100) {
         this.allMessages.removeLast();
      }
   }

   public boolean isChatFocused() {
      return this.minecraft.gui.screen() instanceof ChatScreen;
   }

   private DelayedMessageDeletion deleteMessageOrDelay(MessageSignature var1) {
      int var2 = this.minecraft.gui.hud.getGuiTicks();
      ListIterator var3 = this.allMessages.listIterator();

      while (var3.hasNext()) {
         GuiMessage var4 = (GuiMessage)var3.next();
         if (var1.equals(var4.signature())) {
            int var5 = var4.addedTime() + 60;
            if (var2 >= var5) {
               var3.set(createDeletedMarker(var4));
               this.refreshTrimmedMessages();
               return null;
            }

            return new DelayedMessageDeletion(var1, var5);
         }
      }

      return null;
   }

   private int getLineHeight() {
      return (int)(9.0 * ((Double)this.minecraft.options.chatLineSpacing().get() + 1.0));
   }

   public <T extends ChatScreen> T createScreen(ChatMethod var1, ChatConstructor<T> var2) {
      return (T)(this.latestDraft != null && var1.isDraftRestorable(this.latestDraft)
         ? var2.create(this.latestDraft.text(), true)
         : var2.create(var1.prefix(), false));
   }

   public void clearMessages(boolean var1) {
      this.minecraft.gui.chatListener().flushQueue();
      this.messageDeletionQueue.clear();
      this.trimmedMessages.clear();
      this.allMessages.clear();
      if (var1) {
         this.recentChat.clear();
         this.recentChat.addAll(this.commandHistory.history());
      }
   }

   public void addPlayerMessage(Component var1, MessageSignature var2, GuiMessageTag var3) {
      b var4 = new b(true);
      var1 = var1;
      var2 = var2;
      var3 = var3;
      Dr.J(var1);
      if (!var4.a()) {
         this.addMessage(var1, var2, GuiMessageSource.PLAYER, var3);
      }
   }

   public void addRecentChat(String var1) {
      if (!var1.equals(this.recentChat.peekLast())) {
         if (this.recentChat.size() >= 100) {
            this.recentChat.removeFirst();
         }

         this.recentChat.addLast(var1);
      }

      if (var1.startsWith("/")) {
         this.commandHistory.addCommand(var1);
      }
   }

   public ChatScreen restoreChatScreen() {
      ChatScreen var1 = this.preservedScreen;
      this.preservedScreen = null;
      return var1;
   }

   public ArrayListDeque<String> getRecentChat() {
      return this.recentChat;
   }

   public void discardDraft() {
      this.latestDraft = null;
   }

   public void addServerSystemMessage(Component var1) {
      this.addMessage(var1, null, GuiMessageSource.SYSTEM_SERVER, GuiMessageTag.systemSinglePlayer());
   }

   public void captureClickableText(ActiveTextCollector var1, int var2, int var3, DisplayMode var4) {
      this.extractRenderState(new ClickableTextOnlyGraphicsAccess(var1), var2, var3, var4);
   }

   public void setVisibleMessageFilter(Predicate<GuiMessage> var1) {
      this.visibleMessageFilter = var1;
      this.refreshTrimmedMessages();
   }

   public void saveAsDraft(String var1) {
      boolean var2 = var1.startsWith("/");
      this.latestDraft = new Draft(var1, var2 ? ChatMethod.COMMAND : ChatMethod.MESSAGE);
   }

   public State storeState() {
      return new State(List.copyOf(this.allMessages), List.copyOf(this.recentChat), List.copyOf(this.messageDeletionQueue));
   }

   public void openScreen(ChatMethod var1, ChatConstructor<?> var2) {
      this.minecraft.gui.setScreen(this.createScreen(var1, var2));
   }

   public void restoreState(State var1) {
      this.recentChat.clear();
      this.recentChat.addAll(var1.history);
      this.messageDeletionQueue.clear();
      this.messageDeletionQueue.addAll(var1.delayedMessageDeletions);
      this.allMessages.clear();
      this.allMessages.addAll(var1.messages);
      this.refreshTrimmedMessages();
   }

   public void deleteMessage(MessageSignature var1) {
      DelayedMessageDeletion var2 = this.deleteMessageOrDelay(var1);
      if (var2 != null) {
         this.messageDeletionQueue.add(var2);
      }
   }

   public void preserveCurrentChatScreen() {
      if (this.minecraft.gui.screen() instanceof ChatScreen var1) {
         this.preservedScreen = var1;
      }
   }
}
