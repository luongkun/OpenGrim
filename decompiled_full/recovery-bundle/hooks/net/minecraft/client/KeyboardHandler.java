package net.minecraft.client;

import a.Ar;
import a.CNx;
import a.Cq;
import a.LD;
import a.Yh;
import a._P;
import a.fS;
import b.b;
import com.google.common.base.MoreObjects;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.mojang.blaze3d.Blaze3D;
import com.mojang.blaze3d.platform.ClipboardManager;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.logging.LogUtils;
import java.nio.file.Path;
import java.util.Locale;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents.AfterCharType;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents.AfterKeyPress;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents.AfterKeyRelease;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents.AllowCharType;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents.AllowKeyPress;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents.AllowKeyRelease;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents.BeforeCharType;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents.BeforeKeyPress;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents.BeforeKeyRelease;
import net.minecraft.ChatFormatting;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.SharedConstants;
import net.minecraft.client.KeyboardHandler.1;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.debug.DebugOptionsScreen;
import net.minecraft.client.gui.screens.debug.GameModeSwitcherScreen;
import net.minecraft.client.gui.screens.debug.DebugOptionsScreen.AbstractOptionEntry;
import net.minecraft.client.gui.screens.debug.DebugOptionsScreen.OptionList;
import net.minecraft.client.gui.screens.options.controls.KeyBindsScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.PreeditEvent;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.commands.arguments.blocks.BlockStateParser;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ClickEvent.OpenFile;
import net.minecraft.network.protocol.game.ServerboundChangeGameModePacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.commands.GameModeCommand;
import net.minecraft.server.commands.VersionCommand;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.util.Mth;
import net.minecraft.util.NativeModuleLister;
import net.minecraft.util.Util;
import net.minecraft.util.ProblemReporter.ScopedCollector;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.FeatureCountTracker;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.slf4j.Logger;

public class KeyboardHandler {
   private static final Logger LOGGER = LogUtils.getLogger();
   public static final int DEBUG_CRASH_TIME = 10000;
   private final Minecraft minecraft;
   private final ClipboardManager clipboardManager = new ClipboardManager();
   private long debugCrashKeyTime = -1L;
   private long debugCrashKeyReportedTime = -1L;
   private long debugCrashKeyReportedCount = -1L;
   private boolean usedDebugKeyAsModifier;
   private PreeditEvent lastPreeditEvent;

   public KeyboardHandler(Minecraft var1) {
      this.minecraft = var1;
   }

   public void setup(Window var1) {
      InputConstants.setupKeyboardCallbacks(var1, (var1x, var3, var4, var5, var6) -> {
         KeyEvent var7 = new KeyEvent(var3, var4, var6);
         this.minecraft.execute(() -> this.keyPress(var1x, var5, var7));
      }, (var1x, var3) -> {
         CharacterEvent var4 = new CharacterEvent(var3);
         this.minecraft.execute(() -> this.charTyped(var1x, var4));
      }, (var1x, var3, var4, var6, var7, var9, var10) -> {
         PreeditEvent var11 = PreeditEvent.createFromCallback(var3, var4, var6, var7, var9, var10);
         this.minecraft.execute(() -> this.preeditCallback(var1x, var11));
      }, var1x -> this.minecraft.textInputManager().notifyIMEChanged());
   }

   public void tick() {
      if (this.debugCrashKeyTime > 0L) {
         long var1 = Util.getMillis();
         long var3 = 10000L - (var1 - this.debugCrashKeyTime);
         long var5 = var1 - this.debugCrashKeyReportedTime;
         if (var3 < 0L) {
            if (this.minecraft.hasControlDown()) {
               Blaze3D.youJustLostTheGame();
            }

            String var7 = "Manually triggered debug crash";
            CrashReport var8 = new CrashReport("Manually triggered debug crash", new Throwable("Manually triggered debug crash"));
            CrashReportCategory var9 = var8.addCategory("Manual crash details");
            NativeModuleLister.addCrashSection(var9);
            throw new ReportedException(var8);
         }

         if (var5 >= 1000L) {
            if (this.debugCrashKeyReportedCount == 0L) {
               this.debugFeedbackComponent(
                  Component.translatable(
                     "debug.crash.message",
                     new Object[]{
                        this.minecraft.options.keyDebugModifier.getTranslatedKeyMessage(), this.minecraft.options.keyDebugCrash.getTranslatedKeyMessage()
                     }
                  )
               );
            } else {
               this.debugWarningComponent(Component.translatable("debug.crash.warning", new Object[]{Mth.ceil((float)var3 / 1000.0F)}));
            }

            this.debugCrashKeyReportedTime = var1;
            this.debugCrashKeyReportedCount++;
         }
      }
   }

   public static void submitPreeditEvent(GuiEventListener var0, PreeditEvent var1) {
      try {
         var0.preeditUpdated(var1);
      } catch (Throwable var5) {
         CrashReport var3 = CrashReport.forThrowable(var5, "IME pre-edit event handler");
         if (var0 instanceof Screen var4) {
            var4.fillCrashDetails(var3);
         }

         CrashReportCategory var6 = var3.addCategory("Event");
         var6.setDetail("Contents", () -> String.valueOf(var1));
         throw new ReportedException(var3);
      }
   }

   public void resubmitLastPreeditEvent(GuiEventListener var1) {
      submitPreeditEvent(var1, this.lastPreeditEvent);
   }

   public void setClipboard(String var1) {
      if (!var1.isEmpty()) {
         this.clipboardManager.setClipboard(this.minecraft.getWindow(), var1);
      }
   }

   private void debugFeedback(String var1) {
      this.debugFeedbackComponent(Component.literal(var1));
   }

   private void charTyped(long var1, CharacterEvent var3) {
      if (var1 == this.minecraft.getWindow().handle()) {
         Screen var4 = this.minecraft.gui.screen();
         if (var4 != null && this.minecraft.gui.overlay() == null) {
            try {
               CharacterEvent var9 = var3;
               Screen var8 = var4;
               this.wrapOperation$bdb000$fabric_screen_api_v1$invokeCharTypedEvents/* $VF was: wrapOperation$bdb000$fabric-screen-api-v1$invokeCharTypedEvents */(
                  var8, var9, var0 -> {
                     WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.client.gui.screens.Screen, net.minecraft.client.input.CharacterEvent]");
                     return ((Screen)var0[0]).charTyped((CharacterEvent)var0[1]);
                  }
               );
            } catch (Throwable var10) {
               CrashReport var6 = CrashReport.forThrowable(var10, "charTyped event handler");
               var4.fillCrashDetails(var6);
               CrashReportCategory var7 = var6.addCategory("Key");
               var7.setDetail("Codepoint", var3.codepoint());
               throw new ReportedException(var6);
            }
         }
      }
   }

   private void debugFeedbackEnabledStatus(String var1, boolean var2) {
      this.debugFeedback(var1 + (var2 ? "enabled" : "disabled"));
   }

   private boolean handleChunkDebugKeys(KeyEvent var1) {
      return switch (var1.key()) {
         case 69 -> {
            if (this.minecraft.player == null) {
               yield false;
            } else {
               boolean var5 = this.minecraft.debugEntries.toggleStatus(DebugScreenEntries.CHUNK_SECTION_PATHS);
               this.debugFeedback("SectionPath: " + (var5 ? "shown" : "hidden"));
               yield true;
            }
         }
         case 70 -> {
            boolean var4 = FogRenderer.toggleFog();
            this.debugFeedbackEnabledStatus("Fog: ", var4);
            yield true;
         }
         default -> false;
         case 76 -> {
            this.minecraft.smartCull = !this.minecraft.smartCull;
            this.debugFeedbackEnabledStatus("SmartCull: ", this.minecraft.smartCull);
            yield true;
         }
         case 79 -> {
            if (this.minecraft.player == null) {
               yield false;
            } else {
               boolean var3 = this.minecraft.debugEntries.toggleStatus(DebugScreenEntries.CHUNK_SECTION_OCTREE);
               this.debugFeedbackEnabledStatus("Frustum culling Octree: ", var3);
               yield true;
            }
         }
         case 85 -> {
            if (var1.hasShiftDown()) {
               this.minecraft.gameRenderer.mainCamera().killFrustum();
               this.debugFeedback("Killed frustum");
            } else {
               this.minecraft.gameRenderer.mainCamera().captureFrustum();
               this.debugFeedback("Captured frustum");
            }

            yield true;
         }
         case 86 -> {
            if (this.minecraft.player == null) {
               yield false;
            } else {
               boolean var2 = this.minecraft.debugEntries.toggleStatus(DebugScreenEntries.CHUNK_SECTION_VISIBILITY);
               this.debugFeedbackEnabledStatus("SectionVisibility: ", var2);
               yield true;
            }
         }
         case 87 -> {
            this.minecraft.wireframe = !this.minecraft.wireframe;
            this.debugFeedbackEnabledStatus("WireFrame: ", this.minecraft.wireframe);
            yield true;
         }
      };
   }

   private static Component decorateDebugComponent(ChatFormatting var0, Component var1) {
      return Component.empty().append(Component.translatable("debug.prefix").withStyle(var0, ChatFormatting.BOLD)).append(CommonComponents.SPACE).append(var1);
   }

   private void copyCreateBlockCommand(BlockState var1, BlockPos var2, CompoundTag var3) {
      StringBuilder var4 = new StringBuilder(BlockStateParser.serialize(var1));
      if (var3 != null) {
         var4.append(var3);
      }

      String var5 = String.format(Locale.ROOT, "/setblock %d %d %d %s", var2.getX(), var2.getY(), var2.getZ(), var4);
      this.setClipboard(var5);
   }

   private void debugWarningComponent(Component var1) {
      this.minecraft.showDebugChat(decorateDebugComponent(ChatFormatting.RED, var1));
   }

   private void debugFeedbackComponent(Component var1) {
      this.minecraft.showDebugChat(decorateDebugComponent(ChatFormatting.YELLOW, var1));
   }

   private void copyCreateEntityCommand(Identifier var1, Vec3 var2, CompoundTag var3) {
      String var4;
      if (var3 != null) {
         var3.remove("UUID");
         var3.remove("Pos");
         String var5 = NbtUtils.toPrettyComponent(var3).getString();
         var4 = String.format(Locale.ROOT, "/summon %s %.2f %.2f %.2f %s", var1, var2.x, var2.y, var2.z, var5);
      } else {
         var4 = String.format(Locale.ROOT, "/summon %s %.2f %.2f %.2f", var1, var2.x, var2.y, var2.z);
      }

      this.setClipboard(var4);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void copyRecreateCommand(boolean var1, boolean var2) {
      HitResult var3 = this.minecraft.hitResult;
      if (var3 != null) {
         switch (1.$SwitchMap$net$minecraft$world$phys$HitResult$Type[var3.getType().ordinal()]) {
            case 1:
               BlockPos var11 = ((BlockHitResult)var3).getBlockPos();
               Level var12 = this.minecraft.player.level();
               BlockState var13 = var12.getBlockState(var11);
               if (var1) {
                  if (var2) {
                     this.minecraft.player.connection.getDebugQueryHandler().queryBlockEntityTag(var11, var3x -> {
                        this.copyCreateBlockCommand(var13, var11, var3x);
                        this.debugFeedbackTranslated("debug.inspect.server.block");
                     });
                  } else {
                     BlockEntity var14 = var12.getBlockEntity(var11);
                     CompoundTag var8 = var14 != null ? var14.saveWithoutMetadata(var12.registryAccess()) : null;
                     this.copyCreateBlockCommand(var13, var11, var8);
                     this.debugFeedbackTranslated("debug.inspect.client.block");
                  }
               } else {
                  this.copyCreateBlockCommand(var13, var11, null);
                  this.debugFeedbackTranslated("debug.inspect.client.block");
               }
               break;
            case 2:
               Entity var4 = ((EntityHitResult)var3).getEntity();
               Identifier var5 = BuiltInRegistries.ENTITY_TYPE.getKey(var4.getType());
               if (var1) {
                  if (var2) {
                     this.minecraft.player.connection.getDebugQueryHandler().queryEntityTag(var4.getId(), var3x -> {
                        this.copyCreateEntityCommand(var5, var4.position(), var3x);
                        this.debugFeedbackTranslated("debug.inspect.server.entity");
                     });
                  } else {
                     ScopedCollector var6 = new ScopedCollector(var4.problemPath(), LOGGER);

                     try {
                        TagValueOutput var7 = TagValueOutput.createWithContext(var6, var4.registryAccess());
                        var4.saveWithoutId(var7);
                        this.copyCreateEntityCommand(var5, var4.position(), var7.buildResult());
                     } catch (Throwable var10) {
                        try {
                           var6.close();
                        } catch (Throwable var9) {
                           var10.addSuppressed(var9);
                        }

                        throw var10;
                     }

                     var6.close();
                     this.debugFeedbackTranslated("debug.inspect.client.entity");
                  }
               } else {
                  this.copyCreateEntityCommand(var5, var4.position(), null);
                  this.debugFeedbackTranslated("debug.inspect.client.entity");
               }
         }
      }
   }

   private void debugFeedbackTranslated(String var1) {
      this.debugFeedbackComponent(Component.translatable(var1));
   }

   private boolean handleDebugKeys(KeyEvent var1) {
      if (this.debugCrashKeyTime > 0L && this.debugCrashKeyTime < Util.getMillis() - 100L) {
         return true;
      }

      if (SharedConstants.DEBUG_HOTKEYS && this.handleChunkDebugKeys(var1)) {
         return true;
      }

      if (SharedConstants.DEBUG_FEATURE_COUNT) {
         switch (var1.key()) {
            case 76:
               FeatureCountTracker.logCounts();
               return true;
            case 82:
               FeatureCountTracker.clearCounts();
               return true;
         }
      }

      Options var2 = this.minecraft.options;
      boolean var3 = false;
      if (var2.keyDebugReloadChunk.matches(var1)) {
         this.minecraft.levelExtractor.allChanged();
         this.debugFeedbackTranslated("debug.reload_chunks.message");
         var3 = true;
      }

      if (var2.keyDebugShowHitboxes.matches(var1) && this.minecraft.player != null && !this.minecraft.player.isReducedDebugInfo()) {
         boolean var4 = this.minecraft.debugEntries.toggleStatus(DebugScreenEntries.ENTITY_HITBOXES);
         this.debugFeedbackTranslated(var4 ? "debug.show_hitboxes.on" : "debug.show_hitboxes.off");
         var3 = true;
      }

      if (var2.keyDebugClearChat.matches(var1)) {
         this.minecraft.gui.hud.getChat().clearMessages(false);
         var3 = true;
      }

      if (var2.keyDebugShowChunkBorders.matches(var1) && this.minecraft.player != null && !this.minecraft.player.isReducedDebugInfo()) {
         boolean var7 = this.minecraft.debugEntries.toggleStatus(DebugScreenEntries.CHUNK_BORDERS);
         this.debugFeedbackTranslated(var7 ? "debug.chunk_boundaries.on" : "debug.chunk_boundaries.off");
         var3 = true;
      }

      if (var2.keyDebugShowAdvancedTooltips.matches(var1)) {
         var2.advancedItemTooltips = !var2.advancedItemTooltips;
         this.debugFeedbackTranslated(var2.advancedItemTooltips ? "debug.advanced_tooltips.on" : "debug.advanced_tooltips.off");
         var2.save();
         var3 = true;
      }

      if (var2.keyDebugCopyRecreateCommand.matches(var1)) {
         if (this.minecraft.player != null && !this.minecraft.player.isReducedDebugInfo()) {
            this.copyRecreateCommand(this.minecraft.player.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER), !var1.hasShiftDown());
         }

         var3 = true;
      }

      if (var2.keyDebugSpectate.matches(var1)) {
         if (this.minecraft.player == null || !GameModeCommand.PERMISSION_CHECK.check(this.minecraft.player.permissions())) {
            this.debugFeedbackTranslated("debug.creative_spectator.error");
         } else if (!this.minecraft.player.isSpectator()) {
            this.minecraft.player.connection.send(new ServerboundChangeGameModePacket(GameType.SPECTATOR));
         } else {
            GameType var8 = (GameType)MoreObjects.firstNonNull(this.minecraft.gameMode.getPreviousPlayerMode(), GameType.CREATIVE);
            this.minecraft.player.connection.send(new ServerboundChangeGameModePacket(var8));
         }

         var3 = true;
      }

      if (var2.keyDebugSwitchGameMode.matches(var1) && this.minecraft.level != null && this.minecraft.gui.screen() == null) {
         if (this.minecraft.canSwitchGameMode() && GameModeCommand.PERMISSION_CHECK.check(this.minecraft.player.permissions())) {
            this.minecraft.gui.setScreen(new GameModeSwitcherScreen());
         } else {
            this.debugFeedbackTranslated("debug.gamemodes.error");
         }

         var3 = true;
      }

      if (var2.keyDebugDebugOptions.matches(var1)) {
         if (this.minecraft.gui.screen() instanceof DebugOptionsScreen) {
            this.minecraft.gui.screen().onClose();
         } else if (this.minecraft.canInterruptScreen()) {
            if (this.minecraft.gui.screen() != null) {
               this.minecraft.gui.screen().onClose();
            }

            this.minecraft.gui.setScreen(new DebugOptionsScreen());
         }

         var3 = true;
      }

      if (var2.keyDebugFocusPause.matches(var1)) {
         var2.pauseOnLostFocus = !var2.pauseOnLostFocus;
         var2.save();
         this.debugFeedbackTranslated(var2.pauseOnLostFocus ? "debug.pause_focus.on" : "debug.pause_focus.off");
         var3 = true;
      }

      if (var2.keyDebugDumpDynamicTextures.matches(var1)) {
         Path var9 = this.minecraft.gameDirectory.toPath().toAbsolutePath();
         Path var5 = TextureUtil.getDebugTexturePath(var9);
         this.minecraft.getTextureManager().dumpAllSheets(var5);
         MutableComponent var6 = Component.literal(var9.relativize(var5).toString())
            .withStyle(ChatFormatting.UNDERLINE)
            .withStyle(var1x -> var1x.withClickEvent(new OpenFile(var5)));
         this.debugFeedbackComponent(Component.translatable("debug.dump_dynamic_textures", new Object[]{var6}));
         var3 = true;
      }

      if (var2.keyDebugReloadResourcePacks.matches(var1)) {
         this.debugFeedbackTranslated("debug.reload_resourcepacks.message");
         this.minecraft.reloadResourcePacks();
         var3 = true;
      }

      if (var2.keyDebugProfiling.matches(var1)) {
         if (this.minecraft.debugClientMetricsStart(this::debugFeedbackComponent)) {
            this.debugFeedbackComponent(
               Component.translatable(
                  "debug.profiling.start", new Object[]{10, var2.keyDebugModifier.getTranslatedKeyMessage(), var2.keyDebugProfiling.getTranslatedKeyMessage()}
               )
            );
         }

         var3 = true;
      }

      if (var2.keyDebugCopyLocation.matches(var1) && this.minecraft.player != null && !this.minecraft.player.isReducedDebugInfo()) {
         this.debugFeedbackTranslated("debug.copy_location.message");
         this.setClipboard(
            String.format(
               Locale.ROOT,
               "/execute in %s run tp @s %.2f %.2f %.2f %.2f %.2f",
               this.minecraft.player.level().dimension().identifier(),
               this.minecraft.player.getX(),
               this.minecraft.player.getY(),
               this.minecraft.player.getZ(),
               this.minecraft.player.getYRot(),
               this.minecraft.player.getXRot()
            )
         );
         var3 = true;
      }

      if (var2.keyDebugDumpVersion.matches(var1)) {
         this.debugFeedbackTranslated("debug.version.header");
         VersionCommand.dumpVersion(this.minecraft::showDebugChat);
         var3 = true;
      }

      if (var2.keyDebugPofilingChart.matches(var1)) {
         this.minecraft.getDebugOverlay().toggleProfilerChart();
         var3 = true;
      }

      if (var2.keyDebugFpsCharts.matches(var1)) {
         this.minecraft.getDebugOverlay().toggleFpsCharts();
         var3 = true;
      }

      if (var2.keyDebugNetworkCharts.matches(var1)) {
         this.minecraft.getDebugOverlay().toggleNetworkCharts();
         var3 = true;
      }

      if (var2.keyDebugLightmapTexture.matches(var1)) {
         this.minecraft.getDebugOverlay().toggleLightmapTexture();
         var3 = true;
      }

      return var3;
   }

   public String getClipboard() {
      return this.clipboardManager.getClipboard(this.minecraft.getWindow(), (var1, var2) -> {
         if (var1 != 65545) {
            this.minecraft.getWindow().defaultErrorCallback(var1, var2);
         }
      });
   }

   private boolean wrapOperation$bdb000$fabric_screen_api_v1$invokeKeyReleasedEvents/* $VF was: wrapOperation$bdb000$fabric-screen-api-v1$invokeKeyReleasedEvents */(
      Screen var1, KeyEvent var2, Operation var3
   ) {
      if (var1 != null) {
         if (!((AllowKeyRelease)ScreenKeyboardEvents.allowKeyRelease(var1).invoker()).allowKeyRelease(var1, var2)) {
            return true;
         }

         ((BeforeKeyRelease)ScreenKeyboardEvents.beforeKeyRelease(var1).invoker()).beforeKeyRelease(var1, var2);
      }

      boolean var4 = (Boolean)var3.call(new Object[]{var1, var2});
      if (var1 != null) {
         ((AfterKeyRelease)ScreenKeyboardEvents.afterKeyRelease(var1).invoker()).afterKeyRelease(var1, var2);
      }

      return var4;
   }

   private boolean wrapOperation$bdb000$fabric_screen_api_v1$invokeCharTypedEvents/* $VF was: wrapOperation$bdb000$fabric-screen-api-v1$invokeCharTypedEvents */(
      Screen var1, CharacterEvent var2, Operation var3
   ) {
      if (var1 != null) {
         if (!((AllowCharType)ScreenKeyboardEvents.allowCharType(var1).invoker()).allowCharType(var1, var2)) {
            return true;
         }

         ((BeforeCharType)ScreenKeyboardEvents.beforeCharType(var1).invoker()).beforeCharType(var1, var2);
      }

      boolean var4 = (Boolean)var3.call(new Object[]{var1, var2});
      if (var1 != null) {
         ((AfterCharType)ScreenKeyboardEvents.afterCharType(var1).invoker()).afterCharType(var1, var2);
      }

      return var4;
   }

   private boolean wrapOperation$bdb000$fabric_screen_api_v1$invokeKeyPressedEvents/* $VF was: wrapOperation$bdb000$fabric-screen-api-v1$invokeKeyPressedEvents */(
      Screen var1, KeyEvent var2, Operation var3
   ) {
      if (var1 != null) {
         if (!((AllowKeyPress)ScreenKeyboardEvents.allowKeyPress(var1).invoker()).allowKeyPress(var1, var2)) {
            return true;
         }

         ((BeforeKeyPress)ScreenKeyboardEvents.beforeKeyPress(var1).invoker()).beforeKeyPress(var1, var2);
      }

      boolean var4 = (Boolean)var3.call(new Object[]{var1, var2});
      if (var1 != null) {
         ((AfterKeyPress)ScreenKeyboardEvents.afterKeyPress(var1).invoker()).afterKeyPress(var1, var2);
      }

      return var4;
   }

   private void keyPress(long var1, int var3, KeyEvent var4) {
      b var19 = new b(true);
      var4 = var4;
      if (Cq.W()) {
         var19.c(true);
      } else {
         fS var20 = fS.O(var4.key());
         Yh var21 = new Yh(var20, LD.k(var3), var4.scancode(), var4.modifiers());
         CNx var22 = _P.N();
         if (var22 != null && var22.m(var21)) {
            var19.c(true);
         } else if (!Ar.K(var20)) {
            var21.R();
            if (var21.w()) {
               var19.c(true);
            }
         }
      }

      if (!var19.a()) {
         Window var5 = this.minecraft.getWindow();
         if (var1 == var5.handle()) {
            this.minecraft.getFramerateLimitTracker().onInputReceived();
            Options var6 = this.minecraft.options;
            boolean var7 = var6.keyDebugModifier.key.getValue() == var6.keyDebugOverlay.key.getValue();
            boolean var8 = var6.keyDebugModifier.isDown();
            boolean var9 = !var6.keyDebugCrash.isUnbound() && InputConstants.isKeyDown(this.minecraft.getWindow(), var6.keyDebugCrash.key.getValue());
            if (this.debugCrashKeyTime > 0L) {
               if (!var9 || !var8) {
                  this.debugCrashKeyTime = -1L;
               }
            } else if (var9 && var8) {
               this.usedDebugKeyAsModifier = var7;
               this.debugCrashKeyTime = Util.getMillis();
               this.debugCrashKeyReportedTime = Util.getMillis();
               this.debugCrashKeyReportedCount = 0L;
            }

            Screen var10 = this.minecraft.gui.screen();
            if (var10 != null) {
               switch (var4.key()) {
                  case 258:
                     this.minecraft.setLastInputType(InputType.KEYBOARD_TAB);
                  case 259:
                  case 260:
                  case 261:
                  default:
                     break;
                  case 262:
                  case 263:
                  case 264:
                  case 265:
                     this.minecraft.setLastInputType(InputType.KEYBOARD_ARROW);
               }
            }

            if (var3 != 1
               || var10 instanceof KeyBindsScreen var11 && var11.lastKeySelection > Util.getMillis() - 20L
               || !this.minecraft.handleGlobalKeyPress(InputConstants.getKey(var4), var4.hasControlDownWithQuirk())) {
               if (var3 != 0) {
                  boolean var25 = var10 == null || !(var10.getFocused() instanceof EditBox) || !((EditBox)var10.getFocused()).canConsumeInput();
                  if (var25) {
                     if (var4.hasControlDownWithQuirk() && var4.key() == 66 && this.minecraft.getNarrator().isActive() && (Boolean)var6.narratorHotkey().get()) {
                        boolean var12 = var6.narrator().get() == NarratorStatus.OFF;
                        var6.narrator().set(NarratorStatus.byId(((NarratorStatus)var6.narrator().get()).getId() + 1));
                        var6.save();
                        if (var10 != null) {
                           var10.updateNarratorStatus(var12);
                        }
                     }

                     LocalPlayer var28 = this.minecraft.player;
                  }
               }

               if (var10 != null) {
                  try {
                     if (var3 == 1 || var3 == 2) {
                        var10.afterKeyboardAction();
                        KeyEvent var36 = var4;
                        Screen var35 = var10;
                        if (this.wrapOperation$bdb000$fabric_screen_api_v1$invokeKeyPressedEvents/* $VF was: wrapOperation$bdb000$fabric-screen-api-v1$invokeKeyPressedEvents */(
                           var35, var36, var0 -> {
                              WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.client.gui.screens.Screen, net.minecraft.client.input.KeyEvent]");
                              return ((Screen)var0[0]).keyPressed((KeyEvent)var0[1]);
                           }
                        )) {
                           if (this.minecraft.gui.screen() == null) {
                              Key var27 = InputConstants.getKey(var4);
                              KeyMapping.set(var27, false);
                           }

                           return;
                        }
                     } else if (var3 == 0) {
                        KeyEvent var18 = var4;
                        Screen var17 = var10;
                        if (this.wrapOperation$bdb000$fabric_screen_api_v1$invokeKeyReleasedEvents/* $VF was: wrapOperation$bdb000$fabric-screen-api-v1$invokeKeyReleasedEvents */(
                           var17, var18, var0 -> {
                              WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.client.gui.screens.Screen, net.minecraft.client.input.KeyEvent]");
                              return ((Screen)var0[0]).keyReleased((KeyEvent)var0[1]);
                           }
                        )) {
                           if (var6.keyDebugModifier.matches(var4)) {
                              this.usedDebugKeyAsModifier = false;
                           }

                           return;
                        }
                     }
                  } catch (Throwable var23) {
                     CrashReport var29 = CrashReport.forThrowable(var23, "keyPressed event handler");
                     var10.fillCrashDetails(var29);
                     CrashReportCategory var13 = var29.addCategory("Key");
                     var13.setDetail("Key", var4.key());
                     var13.setDetail("Scancode", var4.scancode());
                     var13.setDetail("Mods", var4.modifiers());
                     throw new ReportedException(var29);
                  }
               }

               Key var26 = InputConstants.getKey(var4);
               boolean var30 = this.minecraft.gui.screen() == null;
               boolean var31 = var30
                  || this.minecraft.gui.screen() instanceof PauseScreen var14 && !var14.showsPauseMenu()
                  || this.minecraft.gui.screen() instanceof GameModeSwitcherScreen;
               if (var7 && var6.keyDebugModifier.matches(var4) && var3 == 0) {
                  if (this.usedDebugKeyAsModifier) {
                     this.usedDebugKeyAsModifier = false;
                  } else {
                     this.minecraft.debugEntries.toggleDebugOverlay();
                  }
               } else if (!var7 && var6.keyDebugOverlay.matches(var4) && var3 == 1) {
                  this.minecraft.debugEntries.toggleDebugOverlay();
               }

               if (var3 == 0) {
                  KeyMapping.set(var26, false);
               } else {
                  boolean var32 = false;
                  if (var31 && var4.isEscape()) {
                     this.minecraft.pauseGame(var8);
                     var32 = var8;
                  } else if (var8) {
                     var32 = this.handleDebugKeys(var4);
                     if (var32 && var10 instanceof DebugOptionsScreen var33) {
                        OptionList var16 = var33.getOptionList();
                        if (var16 != null) {
                           var16.children().forEach(AbstractOptionEntry::refreshEntry);
                        }
                     }
                  }

                  if (var7) {
                     this.usedDebugKeyAsModifier |= var32;
                  }

                  if (this.minecraft.getDebugOverlay().showProfilerChart() && !var8) {
                     int var34 = var4.getDigit();
                     if (var34 != -1) {
                        this.minecraft.getDebugOverlay().getProfilerPieChart().profilerPieChartKeyPress(var34);
                     }
                  }

                  if (var30) {
                     if (var32) {
                        KeyMapping.set(var26, false);
                     } else {
                        KeyMapping.set(var26, true);
                        KeyMapping.click(var26);
                     }
                  } else if (var26 == var6.keyDebugModifier.key) {
                     var6.keyDebugModifier.setDown(!var32);
                  }
               }
            }
         }
      }
   }

   private void preeditCallback(long var1, PreeditEvent var3) {
      if (var1 == this.minecraft.getWindow().handle()) {
         this.lastPreeditEvent = var3;
         Screen var4 = this.minecraft.gui.screen();
         if (var4 != null && this.minecraft.gui.overlay() == null) {
            submitPreeditEvent(var4, var3);
         }
      }
   }
}
