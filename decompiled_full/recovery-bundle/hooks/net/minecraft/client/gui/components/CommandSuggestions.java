package net.minecraft.client.gui.components;

import a.Li;
import b.b;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.context.CommandContextBuilder;
import com.mojang.brigadier.context.ParsedArgument;
import com.mojang.brigadier.context.SuggestionContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.CommandSuggestions.1Visitor;
import net.minecraft.client.gui.components.CommandSuggestions.SuggestionsList;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.commands.ArgumentVisitor;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;

public class CommandSuggestions {
   private static final Pattern WHITESPACE_PATTERN = Pattern.compile("(\\s+)");
   private static final Style UNPARSED_STYLE = Style.EMPTY.withColor(ChatFormatting.RED);
   private static final Style LITERAL_STYLE = Style.EMPTY.withColor(ChatFormatting.GRAY);
   public static final Style USAGE_FORMAT = Style.EMPTY.withColor(ChatFormatting.GRAY);
   private static final List<Style> ARGUMENT_STYLES = Stream.of(
         ChatFormatting.AQUA, ChatFormatting.YELLOW, ChatFormatting.GREEN, ChatFormatting.LIGHT_PURPLE, ChatFormatting.GOLD
      )
      .map(Style.EMPTY::withColor)
      .collect(ImmutableList.toImmutableList());
   public static final int LINE_HEIGHT = 12;
   public static final int USAGE_OFFSET_FROM_BOTTOM = 27;
   private static final Component COMMANDS_NOT_ALLOWED_TEXT = Component.translatable("chat_screen.commands_not_allowed").withStyle(ChatFormatting.RED);
   private static final Component MESSAGES_NOT_ALLOWED_TEXT = Component.translatable("chat_screen.messages_not_allowed").withStyle(ChatFormatting.RED);
   private final Minecraft minecraft;
   private final Screen screen;
   private final EditBox input;
   private final Font font;
   private final boolean commandsOnly;
   private final boolean onlyShowIfCursorPastError;
   private final int lineStartOffset;
   private final int suggestionLineLimit;
   private final boolean anchorToBottom;
   private final int fillColor;
   private final List<FormattedCharSequence> commandUsage = Lists.newArrayList();
   private int commandUsagePosition;
   private int commandUsageWidth;
   private ParseResults<ClientSuggestionProvider> currentParse;
   public CompletableFuture<Suggestions> pendingSuggestions;
   public SuggestionsList suggestions;
   private boolean currentParseIsCommand;
   private boolean currentParseIsMessage;
   private boolean allowSuggestions;
   private boolean keepSuggestions;
   private boolean allowHiding = true;
   private boolean messagesAllowed = true;
   private boolean commandsAllowed = true;

   public CommandSuggestions(Minecraft var1, Screen var2, EditBox var3, Font var4, boolean var5, boolean var6, int var7, int var8, boolean var9, int var10) {
      this.minecraft = var1;
      this.screen = var2;
      this.input = var3;
      this.font = var4;
      this.commandsOnly = var5;
      this.onlyShowIfCursorPastError = var6;
      this.lineStartOffset = var7;
      this.suggestionLineLimit = var8;
      this.anchorToBottom = var9;
      this.fillColor = var10;
      var3.addFormatter(this::formatChat);
   }

   private FormattedCharSequence formatChat(String var1, int var2) {
      return this.currentParse != null ? formatText(this.currentParse, var1, var2) : null;
   }

   public void updateCommandInfo() {
      String var1 = this.input.getValue();
      if (this.currentParse != null && !this.currentParse.getReader().getString().equals(var1)) {
         this.currentParse = null;
         this.currentParseIsCommand = false;
         this.currentParseIsMessage = false;
      }

      if (!this.keepSuggestions) {
         this.input.setSuggestion(null);
         this.suggestions = null;
      }

      this.commandUsage.clear();
      StringReader var2 = new StringReader(var1);
      boolean var3 = var2.canRead() && var2.peek() == '/';
      if (var3) {
         var2.skip();
      }

      boolean var4 = this.commandsOnly || var3;
      int var5 = this.input.getCursorPosition();
      if (var4) {
         CommandDispatcher var6 = this.minecraft.player.connection.getCommands();
         if (this.currentParse == null) {
            this.currentParse = var6.parse(var2, this.minecraft.player.connection.getSuggestionsProvider());
            this.currentParseIsCommand = true;
            this.currentParseIsMessage = hasMessageArguments(this.currentParse);
         }

         int var7 = this.onlyShowIfCursorPastError ? var2.getCursor() : 1;
         if (var5 >= var7 && (this.suggestions == null || !this.keepSuggestions)) {
            Object var13 = null;
            int var12 = var5;
            ParseResults var11 = this.currentParse;
            CommandDispatcher var10 = var6;
            Object[] var14 = new Object[]{var10, var11, var12};
            this.pendingSuggestions = Li.v(((CommandDispatcher)var14[0]).getCompletionSuggestions((ParseResults)var14[1], (Integer)var14[2]));
            this.pendingSuggestions.thenAccept(var1x -> {
               if (this.pendingSuggestions.isDone()) {
                  this.updateUsageInfo(this.currentParse, var1x);
               }
            });
         }
      } else if (!var1.isBlank()) {
         this.currentParseIsMessage = true;
         String var15 = var1.substring(0, var5);
         int var16 = getLastWordIndex(var15);
         Collection var8 = this.minecraft.player.connection.getSuggestionsProvider().getCustomTabSuggestions();
         this.pendingSuggestions = SharedSuggestionProvider.suggest(var8, new SuggestionsBuilder(var15, var16));
         if (this.currentParseIsMessage && !this.messagesAllowed) {
            this.commandUsage.add(MESSAGES_NOT_ALLOWED_TEXT.getVisualOrderText());
         }

         this.recomputeUsageBoxWidth();
         this.commandUsagePosition = 0;
      } else {
         this.pendingSuggestions = null;
      }

      b var9 = new b(false);
      Li.Q(this, this.input);
      if (!var9.a()) {
         ;
      }
   }

   public boolean hasAllowedInput() {
      return this.currentParseIsMessage && !this.messagesAllowed ? false : !this.currentParseIsCommand || this.commandsAllowed;
   }

   private static FormattedCharSequence getExceptionMessage(CommandSyntaxException var0) {
      Component var1 = ComponentUtils.fromMessage(var0.getRawMessage());
      String var2 = var0.getContext();
      return var2 == null
         ? var1.getVisualOrderText()
         : Component.translatable("command.context.parse_error", new Object[]{var1, var0.getCursor(), var2}).getVisualOrderText();
   }

   public boolean isVisible() {
      return this.suggestions != null;
   }

   public Component getNarrationMessage() {
      return this.suggestions != null ? CommonComponents.NEW_LINE.copy().append(this.suggestions.getNarrationMessage()) : CommonComponents.EMPTY;
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3) {
      if (!this.extractSuggestions(var1, var2, var3)) {
         this.extractUsage(var1);
      }
   }

   public Component getUsageNarration() {
      if (this.suggestions != null && this.suggestions.tabCycles) {
         return this.allowHiding
            ? Component.translatable("narration.suggestion.usage.cycle.hidable")
            : Component.translatable("narration.suggestion.usage.cycle.fixed");
      } else {
         return this.allowHiding
            ? Component.translatable("narration.suggestion.usage.fill.hidable")
            : Component.translatable("narration.suggestion.usage.fill.fixed");
      }
   }

   public boolean mouseClicked(MouseButtonEvent var1) {
      return this.suggestions != null && this.suggestions.mouseClicked((int)var1.x(), (int)var1.y());
   }

   public boolean mouseScrolled(double var1) {
      return this.suggestions != null && this.suggestions.mouseScrolled(Mth.clamp(var1, -1.0, 1.0));
   }

   public boolean keyPressed(KeyEvent var1) {
      boolean var2 = this.suggestions != null;
      if (var2 && this.suggestions.keyPressed(var1)) {
         return true;
      }

      if (this.screen.getFocused() != this.input || !var1.isCycleFocus() || this.allowHiding && !var2) {
         return false;
      }

      this.showSuggestions(true);
      return true;
   }

   public void hide() {
      this.suggestions = null;
   }

   private static FormattedCharSequence formatText(ParseResults<ClientSuggestionProvider> var0, String var1, int var2) {
      ArrayList var3 = Lists.newArrayList();
      int var4 = 0;
      int var5 = -1;
      CommandContextBuilder var6 = var0.getContext().getLastChild();

      for (ParsedArgument var8 : var6.getArguments().values()) {
         if (++var5 >= ARGUMENT_STYLES.size()) {
            var5 = 0;
         }

         int var9 = Math.max(var8.getRange().getStart() - var2, 0);
         if (var9 >= var1.length()) {
            break;
         }

         int var10 = Math.min(var8.getRange().getEnd() - var2, var1.length());
         if (var10 > 0) {
            var3.add(FormattedCharSequence.forward(var1.substring(var4, var9), LITERAL_STYLE));
            var3.add(FormattedCharSequence.forward(var1.substring(var9, var10), ARGUMENT_STYLES.get(var5)));
            var4 = var10;
         }
      }

      if (var0.getReader().canRead()) {
         int var11 = Math.max(var0.getReader().getCursor() - var2, 0);
         if (var11 < var1.length()) {
            int var12 = Math.min(var11 + var0.getReader().getRemainingLength(), var1.length());
            var3.add(FormattedCharSequence.forward(var1.substring(var4, var11), LITERAL_STYLE));
            var3.add(FormattedCharSequence.forward(var1.substring(var11, var12), UNPARSED_STYLE));
            var4 = var12;
         }
      }

      var3.add(FormattedCharSequence.forward(var1.substring(var4), LITERAL_STYLE));
      return FormattedCharSequence.composite(var3);
   }

   public void setAllowSuggestions(boolean var1) {
      this.allowSuggestions = var1;
      if (!var1) {
         this.suggestions = null;
      }
   }

   public void setRestrictions(boolean var1, boolean var2) {
      this.messagesAllowed = var1;
      this.commandsAllowed = var2;
   }

   public void setAllowHiding(boolean var1) {
      this.allowHiding = var1;
   }

   private static boolean hasMessageArguments(ParseResults<ClientSuggestionProvider> var0) {
      1Visitor var1 = new 1Visitor();
      ArgumentVisitor.visitArguments(var0, var1, false);
      return var1.foundMessageArgument;
   }

   private List<FormattedCharSequence> fillNodeUsage(SuggestionContext<ClientSuggestionProvider> var1, Style var2) {
      Map var3 = this.minecraft.player.connection.getCommands().getSmartUsage(var1.parent, this.minecraft.player.connection.getSuggestionsProvider());
      ArrayList var4 = new ArrayList();

      for (Entry var6 : var3.entrySet()) {
         if (!(var6.getKey() instanceof LiteralCommandNode)) {
            var4.add(FormattedCharSequence.forward((String)var6.getValue(), var2));
         }
      }

      return var4;
   }

   private List<Suggestion> sortSuggestions(Suggestions var1) {
      String var2 = this.input.getValue().substring(0, this.input.getCursorPosition());
      int var3 = getLastWordIndex(var2);
      String var4 = var2.substring(var3).toLowerCase(Locale.ROOT);
      ArrayList var5 = Lists.newArrayList();
      ArrayList var6 = Lists.newArrayList();

      for (Suggestion var8 : var1.getList()) {
         if (!var8.getText().startsWith(var4) && !var8.getText().startsWith("minecraft:" + var4)) {
            var6.add(var8);
         } else {
            var5.add(var8);
         }
      }

      var5.addAll(var6);
      return var5;
   }

   private static int getLastWordIndex(String var0) {
      if (Strings.isNullOrEmpty(var0)) {
         return 0;
      }

      int var1 = 0;
      Matcher var2 = WHITESPACE_PATTERN.matcher(var0);

      while (var2.find()) {
         var1 = var2.end();
      }

      return var1;
   }

   private void recomputeUsageBoxWidth() {
      int var1 = 0;

      for (FormattedCharSequence var3 : this.commandUsage) {
         var1 = Math.max(var1, this.font.width(var3));
      }

      this.commandUsageWidth = var1;
   }

   public boolean extractSuggestions(GuiGraphicsExtractor var1, int var2, int var3) {
      if (this.suggestions != null) {
         this.suggestions.extractRenderState(var1, var2, var3);
         return true;
      } else {
         return false;
      }
   }

   private void updateUsageInfo(ParseResults<ClientSuggestionProvider> var1, Suggestions var2) {
      boolean var3 = false;
      if (this.input.getCursorPosition() == this.input.getValue().length()) {
         if (var2.isEmpty() && !var1.getExceptions().isEmpty()) {
            int var4 = 0;

            for (Entry var6 : var1.getExceptions().entrySet()) {
               CommandSyntaxException var7 = (CommandSyntaxException)var6.getValue();
               if (var7.getType() == CommandSyntaxException.BUILT_IN_EXCEPTIONS.literalIncorrect()) {
                  var4++;
               } else {
                  this.commandUsage.add(getExceptionMessage(var7));
               }
            }

            if (var4 > 0) {
               this.commandUsage
                  .add(getExceptionMessage(CommandSyntaxException.BUILT_IN_EXCEPTIONS.dispatcherUnknownArgument().createWithContext(var1.getReader())));
            }
         } else if (var1.getReader().canRead()) {
            var3 = true;
         }
      }

      SuggestionContext var8 = var1.getContext().findSuggestionContext(this.input.getCursorPosition());
      if (this.commandUsage.isEmpty()) {
         List var9 = this.fillNodeUsage(var8, USAGE_FORMAT);
         if (var9.isEmpty() && var3) {
            this.commandUsage.add(getExceptionMessage(Commands.getParseException(var1)));
         }

         this.commandUsage.addAll(var9);
      }

      if (this.currentParseIsCommand && !this.commandsAllowed) {
         this.commandUsage.add(COMMANDS_NOT_ALLOWED_TEXT.getVisualOrderText());
      }

      if (this.currentParseIsMessage && !this.messagesAllowed) {
         this.commandUsage.add(MESSAGES_NOT_ALLOWED_TEXT.getVisualOrderText());
      }

      this.recomputeUsageBoxWidth();
      if (!this.commandUsage.isEmpty()) {
         this.commandUsagePosition = Mth.clamp(
            this.input.getScreenX(var8.startPos), 0, this.input.getScreenX(0) + this.input.getInnerWidth() - this.commandUsageWidth
         );
      } else {
         this.commandUsagePosition = 0;
      }

      this.suggestions = null;
      if (this.allowSuggestions && (Boolean)this.minecraft.options.autoSuggestions().get()) {
         this.showSuggestions(false);
      }
   }

   public void extractUsage(GuiGraphicsExtractor var1) {
      int var2 = 0;

      for (FormattedCharSequence var4 : this.commandUsage) {
         int var5 = this.anchorToBottom ? this.screen.height - 27 - 12 * var2 : 72 + 12 * var2;
         var1.fill(this.commandUsagePosition - 1, var5, this.commandUsagePosition + this.commandUsageWidth + 1, var5 + 12, this.fillColor);
         var1.text(this.font, var4, this.commandUsagePosition, var5 + 2, -1);
         var2++;
      }
   }

   public void showSuggestions(boolean var1) {
      if (this.pendingSuggestions != null && this.pendingSuggestions.isDone()) {
         Suggestions var2 = this.pendingSuggestions.join();
         if (!var2.isEmpty()) {
            int var3 = 0;

            for (Suggestion var5 : var2.getList()) {
               var3 = Math.max(var3, this.font.width(var5.getText()));
            }

            int var6 = Mth.clamp(this.input.getScreenX(var2.getRange().getStart()), 0, this.input.getScreenX(0) + this.input.getInnerWidth() - var3);
            int var7 = this.anchorToBottom ? this.screen.height - 12 : 72;
            this.suggestions = new SuggestionsList(this, var6, var7, var3, this.sortSuggestions(var2), var1);
         }
      }
   }

   private static String calculateSuggestionSuffix(String var0, String var1) {
      return var1.startsWith(var0) ? var1.substring(var0.length()) : null;
   }
}
