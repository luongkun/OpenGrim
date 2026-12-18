package net.minecraft.client.gui;

import a.Li;
import a.Vt;
import a.YY;
import b.b;
import com.google.common.collect.Lists;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.BanDetails;
import com.mojang.authlib.yggdrasil.ProfileActionType;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.logging.LogUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterExtract;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterTick;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.BeforeExtract;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.BeforeTick;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.Remove;
import net.fabricmc.fabric.impl.client.screen.GuiExtensions;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.SharedConstants;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.GameLoadCookie;
import net.minecraft.client.InputType;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.Gui.1;
import net.minecraft.client.gui.components.LogoRenderer;
import net.minecraft.client.gui.components.ChatComponent.ChatMethod;
import net.minecraft.client.gui.components.toasts.ToastManager;
import net.minecraft.client.gui.components.toasts.TutorialToast;
import net.minecraft.client.gui.components.toasts.TutorialToast.Icons;
import net.minecraft.client.gui.screens.AccessibilityOnboardingScreen;
import net.minecraft.client.gui.screens.BanNoticeScreens;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.InBedChatScreen;
import net.minecraft.client.gui.screens.Overlay;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.advancements.AdvancementsScreen;
import net.minecraft.client.gui.screens.debug.DebugOptionsScreen;
import net.minecraft.client.gui.screens.social.SocialInteractionsScreen;
import net.minecraft.client.multiplayer.chat.ChatListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.quickplay.QuickPlay;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.client.resources.SplashManager;
import net.minecraft.client.tutorial.Tutorial;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import net.minecraft.util.CommonLinks;
import net.minecraft.util.Util;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.util.profiling.Zone;
import org.jetbrains.annotations.Contract;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class Gui implements GuiExtensions {
   private static final Logger LOGGER = LogUtils.getLogger();
   private static final Component SOCIAL_INTERACTIONS_NOT_AVAILABLE = Component.translatable("multiplayer.socialInteractions.not_available");
   public static final Component SAVING_LEVEL = Component.translatable("menu.savingLevel");
   private final Minecraft minecraft;
   public final Hud hud;
   private final GuiRenderState guiRenderState;
   private Screen screen;
   private Overlay overlay;
   private boolean clientLevelTeardownInProgress;
   private final SplashManager splashManager;
   private final ToastManager toastManager;
   private final ChatListener chatListener;
   private TutorialToast socialInteractionsToast;
   private static final Logger fd047630$fabric-screen-api-v1$LOGGER$0 = LoggerFactory.getLogger("fabric-screen-api-v1");
   private static final boolean DEBUG_SCREEN = FabricLoader.getInstance().isDevelopmentEnvironment() || Boolean.getBoolean("fabric.debugScreen");
   private Screen tickingScreen;

   public Gui(Minecraft var1, Hud var2, GuiRenderState var3) {
      this.minecraft = var1;
      this.hud = var2;
      this.splashManager = new SplashManager(var1.getUser());
      this.toastManager = new ToastManager(var1, var1.options);
      this.chatListener = new ChatListener(var1);
      this.chatListener.setMessageDelay((Double)var1.options.chatDelay().get());
      this.guiRenderState = var3;
   }

   public void update() {
      this.toastManager.update();

      try {
         if (this.screen != null) {
            this.screen.handleDelayedNarration();
         }
      } catch (Throwable var4) {
         CrashReport var2 = CrashReport.forThrowable(var4, "Narrating screen");
         CrashReportCategory var3 = var2.addCategory("Screen details");
         var3.setDetail("Screen name", () -> this.screen.getClass().getCanonicalName());
         throw new ReportedException(var2);
      }
   }

   public void tick() {
      ProfilerFiller var1 = Profiler.get();
      this.chatListener.tick();
      this.hud.tick(this.minecraft.isPaused());
      var1.push("screen");
      LocalPlayer var2 = this.minecraft.player;
      if (this.screen != null || var2 == null) {
         if (this.screen instanceof InBedChatScreen var3 && !var2.isSleeping()) {
            var3.onPlayerWokeUp();
         }
      } else if (var2.isDeadOrDying() && !(this.screen instanceof DeathScreen)) {
         this.setScreen(null);
      } else if (var2.isSleeping() && this.minecraft.level != null) {
         this.hud.getChat().openScreen(ChatMethod.MESSAGE, InBedChatScreen::new);
      }

      if (this.screen != null) {
         try {
            Screen var10000 = this.screen;
            this.handler$bda000$fabric_screen_api_v1$beforeScreenTick/* $VF was: handler$bda000$fabric-screen-api-v1$beforeScreenTick */(null);
            var10000.tick();
            this.handler$bda000$fabric_screen_api_v1$afterScreenTick/* $VF was: handler$bda000$fabric-screen-api-v1$afterScreenTick */(null);
         } catch (Throwable var5) {
            CrashReport var6 = CrashReport.forThrowable(var5, "Ticking screen");
            this.screen.fillCrashDetails(var6);
            throw new ReportedException(var6);
         }
      }

      var1.pop();
      if (this.overlay != null) {
         this.overlay.tick();
      }

      if (!this.minecraft.getDebugOverlay().showDebugScreen()) {
         this.hud.clearCache();
      }
   }

   @Contract(pure = true)
   public Overlay overlay() {
      return this.overlay;
   }

   @Contract(pure = true)
   public Screen screen() {
      return this.screen;
   }

   public boolean canInterruptScreen() {
      return (this.screen == null || this.screen.canInterruptWithAnotherScreen()) && !this.clientLevelTeardownInProgress;
   }

   public void extractRenderState(DeltaTracker var1, boolean var2, boolean var3) {
      ProfilerFiller var4 = Profiler.get();
      int var5 = (int)this.minecraft.mouseHandler.getScaledXPos(this.minecraft.getWindow());
      int var6 = (int)this.minecraft.mouseHandler.getScaledYPos(this.minecraft.getWindow());
      var4.push("gui");
      this.guiRenderState.reset();
      GuiGraphicsExtractor var7 = new GuiGraphicsExtractor(this.minecraft, this.guiRenderState, var5, var6);
      if (var2) {
         var4.push("hud");
         this.hud.extractRenderState(var7, var1);
         var4.pop();
      }

      if (this.overlay != null) {
         var4.push("overlay");

         try {
            this.overlay.extractRenderState(var7, var5, var6, var1.getGameTimeDeltaTicks());
         } catch (Throwable var18) {
            CrashReport var9 = CrashReport.forThrowable(var18, "Extracting overlay render state");
            CrashReportCategory var10 = var9.addCategory("Overlay details");
            var10.setDetail("Overlay name", () -> this.overlay.getClass().getCanonicalName());
            throw new ReportedException(var9);
         }

         var4.pop();
      } else if (var3 && this.screen != null) {
         var4.push("screen");

         try {
            Screen var10000 = this.screen;
            float var15 = var1.getGameTimeDeltaTicks();
            int var14 = var6;
            int var13 = var5;
            GuiGraphicsExtractor var12 = var7;
            Screen var11 = var10000;
            this.wrapOperation$bda000$fabric_screen_api_v1$onExtractGui/* $VF was: wrapOperation$bda000$fabric-screen-api-v1$onExtractGui */(
               var11,
               var12,
               var13,
               var14,
               var15,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0, 5, "[net.minecraft.client.gui.screens.Screen, net.minecraft.client.gui.GuiGraphicsExtractor, int, int, float]"
                  );
                  Screen var10000x = (Screen)var0[0];
                  GuiGraphicsExtractor var10001 = (GuiGraphicsExtractor)var0[1];
                  int var10002 = (Integer)var0[2];
                  int var10003 = (Integer)var0[3];
                  float var5x = (Float)var0[4];
                  int var4x = var10003;
                  int var3x = var10002;
                  GuiGraphicsExtractor var2x = var10001;
                  Screen var1x = var10000x;
                  Li.T(var1x, var2x, var3x, var4x, var5x);
                  return (Void)null;
               }
            );
         } catch (Throwable var17) {
            CrashReport var20 = CrashReport.forThrowable(var17, "Rendering screen");
            CrashReportCategory var21 = var20.addCategory("Screen render details");
            var21.setDetail("Screen name", () -> this.screen.getClass().getCanonicalName());
            this.minecraft.mouseHandler.fillMousePositionDetails(var21, this.minecraft.getWindow());
            throw new ReportedException(var20);
         }

         if (SharedConstants.DEBUG_CURSOR_POS) {
            this.minecraft.mouseHandler.drawDebugMouseInfo(this.minecraft.font, var7);
         }

         var4.pop();
      }

      if (var2) {
         this.hud.extractSavingIndicator(var7, var1);
      }

      if (var3) {
         Zone var8 = var4.zone("toasts");

         try {
            this.toastManager().extractRenderState(var7);
         } catch (Throwable var19) {
            if (var8 != null) {
               try {
                  var8.close();
               } catch (Throwable var16) {
                  var19.addSuppressed(var16);
               }
            }

            throw var19;
         }

         if (var8 != null) {
            var8.close();
         }
      }

      if (!(this.screen instanceof DebugOptionsScreen)) {
         this.hud.extractDebugOverlay(var7);
      }

      this.hud.extractDeferredSubtitles();
      if (SharedConstants.DEBUG_ACTIVE_TEXT_AREAS) {
         this.renderActiveTextDebug();
      }

      var4.pop();
      var7.applyCursor(this.minecraft.getWindow());
   }

   public void registerReloadListeners(ReloadableResourceManager var1) {
      var1.registerReloadListener(this.splashManager);
      this.hud.registerReloadListeners(var1);
   }

   public Runnable buildInitialScreens(GameLoadCookie var1) {
      ArrayList var2 = new ArrayList();
      boolean var3 = this.addInitialScreens(var2);
      Runnable var4 = () -> {
         if (var1 != null && var1.quickPlayData().isEnabled()) {
            QuickPlay.connect(this.minecraft, var1.quickPlayData().variant(), var1.realmsClient());
         } else {
            this.setScreen(new TitleScreen(true, new LogoRenderer(var3)));
         }
      };

      for (Function var6 : Lists.reverse(var2)) {
         Screen var7 = (Screen)var6.apply(var4);
         var4 = () -> this.setScreen(var7);
      }

      return var4;
   }

   public ToastManager toastManager() {
      return this.toastManager;
   }

   public void handleKeybinds() {
      Options var1 = this.minecraft.options;

      while (var1.keyToggleGui.consumeClick()) {
         this.hud.toggle();
      }

      while (var1.keyAdvancements.consumeClick()) {
         this.setScreen(new AdvancementsScreen(this.minecraft.player.connection.getAdvancements()));
      }

      while (var1.keySocialInteractions.consumeClick()) {
         if (!this.minecraft.isMultiplayerServer() && !SharedConstants.DEBUG_SOCIAL_INTERACTIONS) {
            this.chatListener.handleOverlay(SOCIAL_INTERACTIONS_NOT_AVAILABLE);
            this.minecraft.getNarrator().saySystemNow(SOCIAL_INTERACTIONS_NOT_AVAILABLE);
         } else {
            if (this.socialInteractionsToast != null) {
               this.socialInteractionsToast.hide();
               this.socialInteractionsToast = null;
            }

            this.setScreen(new SocialInteractionsScreen());
         }
      }

      while (var1.keyChat.consumeClick()) {
         this.openChatScreen(ChatMethod.MESSAGE);
      }

      if (this.screen == null && this.overlay == null && var1.keyCommand.consumeClick()) {
         this.openChatScreen(ChatMethod.COMMAND);
      }
   }

   public void addSocialInteractionsToast() {
      MutableComponent var1 = Component.translatable("tutorial.socialInteractions.title");
      MutableComponent var2 = Component.translatable("tutorial.socialInteractions.description", new Object[]{Tutorial.key("socialInteractions")});
      this.socialInteractionsToast = new TutorialToast(this.minecraft.font, Icons.SOCIAL_INTERACTIONS, var1, var2, true, 8000);
      this.toastManager.addToast(this.socialInteractionsToast);
   }

   public void setPauseScreen(boolean var1, boolean var2) {
      if (this.screen == null) {
         if (var2) {
            this.setScreen(new PauseScreen(!var1));
         } else {
            this.setScreen(new PauseScreen(true));
         }
      }
   }

   public void setScreen(Screen var1) {
      b var2 = new b(true);
      var1 = var1;
      YY var3 = new YY(Vt.H(var1));
      var3.R();
      if (var3.w()) {
         var2.c(true);
      }

      if (!var2.a()) {
         this.handler$bda000$fabric_screen_api_v1$checkThreadOnDev/* $VF was: handler$bda000$fabric-screen-api-v1$checkThreadOnDev */(var1, null);
         if (SharedConstants.IS_RUNNING_IN_IDE && Thread.currentThread() != this.minecraft.getRunningThread()) {
            LOGGER.error("setScreen called from non-game thread");
         }

         if (this.screen != null) {
            this.screen.removed();
            this.handler$bda000$fabric_screen_api_v1$onScreenRemove/* $VF was: handler$bda000$fabric-screen-api-v1$onScreenRemove */(var1, null);
         } else {
            this.minecraft.setLastInputType(InputType.NONE);
         }

         if (var1 == null) {
            if (this.clientLevelTeardownInProgress) {
               throw new IllegalStateException("Trying to return to in-game GUI during disconnection");
            }

            if (this.minecraft.level == null) {
               var1 = new TitleScreen();
            } else if (this.minecraft.player.isDeadOrDying()) {
               if (this.minecraft.player.shouldShowDeathScreen()) {
                  var1 = new DeathScreen(null, this.minecraft.level.getLevelData().isHardcore(), this.minecraft.player);
               } else {
                  this.minecraft.player.respawn();
               }
            } else {
               var1 = this.hud.getChat().restoreChatScreen();
            }
         }

         this.screen = var1;
         if (this.screen != null) {
            this.screen.added();
         }

         if (var1 != null) {
            this.minecraft.mouseHandler.releaseMouse();
            KeyMapping.releaseAll();
            var1.init(this.minecraft.getWindow().getGuiScaledWidth(), this.minecraft.getWindow().getGuiScaledHeight());
         } else {
            this.minecraft.textInputManager().stopTextInput();
            if (this.minecraft.level != null) {
               KeyMapping.restoreToggleStatesOnScreenClosed();
            }

            this.minecraft.getSoundManager().resume();
            this.minecraft.mouseHandler.grabMouse();
         }

         this.minecraft.updateTitle();
      }
   }

   public void setClientLevelTeardownInProgress(boolean var1) {
      this.clientLevelTeardownInProgress = var1;
   }

   private void handler$bda000$fabric_screen_api_v1$onScreenRemove/* $VF was: handler$bda000$fabric-screen-api-v1$onScreenRemove */(
      Screen var1, CallbackInfo var2
   ) {
      ((Remove)ScreenEvents.remove(this.screen).invoker()).onRemove(this.screen);
   }

   private void handler$bda000$fabric_screen_api_v1$afterScreenTick/* $VF was: handler$bda000$fabric-screen-api-v1$afterScreenTick */(CallbackInfo var1) {
      ((AfterTick)ScreenEvents.afterTick(this.tickingScreen).invoker()).afterTick(this.tickingScreen);
      this.tickingScreen = null;
   }

   private void wrapOperation$bda000$fabric_screen_api_v1$onExtractGui/* $VF was: wrapOperation$bda000$fabric-screen-api-v1$onExtractGui */(
      Screen var1, GuiGraphicsExtractor var2, int var3, int var4, float var5, Operation var6
   ) {
      ((BeforeExtract)ScreenEvents.beforeExtract(var1).invoker()).beforeExtract(var1, var2, var3, var4, var5);
      var6.call(new Object[]{var1, var2, var3, var4, var5});
      ((AfterExtract)ScreenEvents.afterExtract(var1).invoker()).afterExtract(var1, var2, var3, var4, var5);
   }

   private void handler$bda000$fabric_screen_api_v1$beforeScreenTick/* $VF was: handler$bda000$fabric-screen-api-v1$beforeScreenTick */(CallbackInfo var1) {
      this.tickingScreen = this.screen;
      ((BeforeTick)ScreenEvents.beforeTick(this.tickingScreen).invoker()).beforeTick(this.tickingScreen);
   }

   private void handler$bda000$fabric_screen_api_v1$checkThreadOnDev/* $VF was: handler$bda000$fabric-screen-api-v1$checkThreadOnDev */(
      Screen var1, CallbackInfo var2
   ) {
      Thread var3 = Thread.currentThread();
      if (DEBUG_SCREEN && var3 != this.minecraft.getRunningThread()) {
         fd047630$fabric-screen-api-v1$LOGGER$0.error(
            "Attempted to set screen to \"{}\" outside the render thread (\"{}\"). This will likely follow a crash! Make sure to call setScreen on the render thread.",
            var1,
            var3.getName()
         );
      }
   }

   public void openChatAndAddText(ChatMethod var1, String var2) {
      this.openChatScreen(ChatMethod.COMMAND);
      if (this.screen instanceof ChatScreen var3) {
         var3.insertText(var2, false);
      }
   }

   public ChatListener chatListener() {
      return this.chatListener;
   }

   public void setOverlay(Overlay var1) {
      this.overlay = var1;
   }

   public boolean isPausing() {
      return this.screen != null && this.screen.isPauseScreen() || this.overlay != null && this.overlay.isPausing();
   }

   public void setTickingScreen(Screen var1) {
      this.tickingScreen = var1;
   }

   public Screen getTickingScreen() {
      return this.tickingScreen;
   }

   public void openChatScreen(ChatMethod var1) {
      if (this.minecraft.player != null) {
         this.hud.getChat().openScreen(var1, ChatScreen::new);
      }
   }

   private boolean addInitialScreens(List<Function<Runnable, Screen>> var1) {
      boolean var2 = false;
      if (this.minecraft.options.onboardAccessibility || SharedConstants.DEBUG_FORCE_ONBOARDING_SCREEN) {
         var1.add(var1x -> new AccessibilityOnboardingScreen(this.minecraft.options, var1x));
         var2 = true;
      }

      BanDetails var3 = this.minecraft.multiplayerBan();
      if (var3 != null) {
         var1.add(var1x -> BanNoticeScreens.create(var1xx -> {
            if (var1xx) {
               Util.getPlatform().openUri(CommonLinks.SUSPENSION_HELP);
            }

            var1x.run();
         }, var3));
      }

      ProfileResult var4 = this.minecraft.getProfileResult();
      if (var4 != null) {
         GameProfile var5 = var4.profile();
         Set var6 = var4.actions();
         if (var6.contains(ProfileActionType.FORCED_NAME_CHANGE)) {
            var1.add(var1x -> BanNoticeScreens.createNameBan(var5.name(), var1x));
         }

         if (var6.contains(ProfileActionType.USING_BANNED_SKIN)) {
            var1.add(BanNoticeScreens::createSkinBan);
         }
      }

      return var2;
   }

   public SplashManager splashManager() {
      return this.splashManager;
   }

   private void renderActiveTextDebug() {
      this.guiRenderState.nextStratum();
      this.guiRenderState.forEachText(var1 -> var1.ensurePrepared().visit(new 1(this, var1)));
   }
}
