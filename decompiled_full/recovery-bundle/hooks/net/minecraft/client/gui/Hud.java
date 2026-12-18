package net.minecraft.client.gui;

import a.C0l;
import a.Cq;
import a.Li;
import a.M7;
import a.Ms;
import a.Q8;
import a.TV;
import a.U5;
import a.UR;
import a.Ue;
import a.Uw;
import a._P;
import a.u_;
import b.b;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Ordering;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.llamalad7.mixinextras.sugar.impl.ref.generated.LocalRefImpl;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.platform.Window;
import com.mojang.datafixers.util.Pair;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.impl.client.rendering.hud.HudElementRegistryImpl;
import net.fabricmc.fabric.impl.content.registry.fluid.EntityFluidInteractionRegistryImpl;
import net.fabricmc.fabric.mixin.client.rendering.HudAccessor;
import net.minecraft.ChatFormatting;
import net.minecraft.Optionull;
import net.minecraft.client.AttackIndicatorStatus;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.Hud.1DisplayEntry;
import net.minecraft.client.gui.Hud.ContextualInfo;
import net.minecraft.client.gui.Hud.HeartType;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.gui.components.SubtitleOverlay;
import net.minecraft.client.gui.components.ChatComponent.DisplayMode;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.spectator.SpectatorGui;
import net.minecraft.client.gui.contextualbar.ContextualBar;
import net.minecraft.client.gui.contextualbar.ExperienceBar;
import net.minecraft.client.gui.contextualbar.JumpableVehicleBar;
import net.minecraft.client.gui.contextualbar.LocatorBar;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.Lightmap;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.WaypointStyleManager;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.numbers.NumberFormat;
import net.minecraft.network.chat.numbers.StyledFormat;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringUtil;
import net.minecraft.util.Util;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PlayerRideableJumping;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.TeamColor;

public class Hud implements HudAccessor {
   private static final Identifier CROSSHAIR_SPRITE = Identifier.withDefaultNamespace("hud/crosshair");
   private static final Identifier CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE = Identifier.withDefaultNamespace("hud/crosshair_attack_indicator_full");
   private static final Identifier CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE = Identifier.withDefaultNamespace("hud/crosshair_attack_indicator_background");
   private static final Identifier CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE = Identifier.withDefaultNamespace("hud/crosshair_attack_indicator_progress");
   private static final Identifier EFFECT_BACKGROUND_AMBIENT_SPRITE = Identifier.withDefaultNamespace("hud/effect_background_ambient");
   private static final Identifier EFFECT_BACKGROUND_SPRITE = Identifier.withDefaultNamespace("hud/effect_background");
   private static final Identifier HOTBAR_SPRITE = Identifier.withDefaultNamespace("hud/hotbar");
   private static final Identifier HOTBAR_SELECTION_SPRITE = Identifier.withDefaultNamespace("hud/hotbar_selection");
   private static final Identifier HOTBAR_OFFHAND_LEFT_SPRITE = Identifier.withDefaultNamespace("hud/hotbar_offhand_left");
   private static final Identifier HOTBAR_OFFHAND_RIGHT_SPRITE = Identifier.withDefaultNamespace("hud/hotbar_offhand_right");
   private static final Identifier HOTBAR_ATTACK_INDICATOR_BACKGROUND_SPRITE = Identifier.withDefaultNamespace("hud/hotbar_attack_indicator_background");
   private static final Identifier HOTBAR_ATTACK_INDICATOR_PROGRESS_SPRITE = Identifier.withDefaultNamespace("hud/hotbar_attack_indicator_progress");
   private static final Identifier ARMOR_EMPTY_SPRITE = Identifier.withDefaultNamespace("hud/armor_empty");
   private static final Identifier ARMOR_HALF_SPRITE = Identifier.withDefaultNamespace("hud/armor_half");
   private static final Identifier ARMOR_FULL_SPRITE = Identifier.withDefaultNamespace("hud/armor_full");
   private static final Identifier FOOD_EMPTY_HUNGER_SPRITE = Identifier.withDefaultNamespace("hud/food_empty_hunger");
   private static final Identifier FOOD_HALF_HUNGER_SPRITE = Identifier.withDefaultNamespace("hud/food_half_hunger");
   private static final Identifier FOOD_FULL_HUNGER_SPRITE = Identifier.withDefaultNamespace("hud/food_full_hunger");
   private static final Identifier FOOD_EMPTY_SPRITE = Identifier.withDefaultNamespace("hud/food_empty");
   private static final Identifier FOOD_HALF_SPRITE = Identifier.withDefaultNamespace("hud/food_half");
   private static final Identifier FOOD_FULL_SPRITE = Identifier.withDefaultNamespace("hud/food_full");
   private static final Identifier AIR_SPRITE = Identifier.withDefaultNamespace("hud/air");
   private static final Identifier AIR_POPPING_SPRITE = Identifier.withDefaultNamespace("hud/air_bursting");
   private static final Identifier AIR_EMPTY_SPRITE = Identifier.withDefaultNamespace("hud/air_empty");
   private static final Identifier HEART_VEHICLE_CONTAINER_SPRITE = Identifier.withDefaultNamespace("hud/heart/vehicle_container");
   private static final Identifier HEART_VEHICLE_FULL_SPRITE = Identifier.withDefaultNamespace("hud/heart/vehicle_full");
   private static final Identifier HEART_VEHICLE_HALF_SPRITE = Identifier.withDefaultNamespace("hud/heart/vehicle_half");
   private static final Identifier VIGNETTE_LOCATION = Identifier.withDefaultNamespace("textures/misc/vignette.png");
   public static final Identifier NAUSEA_LOCATION = Identifier.withDefaultNamespace("textures/misc/nausea.png");
   private static final Identifier SPYGLASS_SCOPE_LOCATION = Identifier.withDefaultNamespace("textures/misc/spyglass_scope.png");
   private static final Identifier POWDER_SNOW_OUTLINE_LOCATION = Identifier.withDefaultNamespace("textures/misc/powder_snow_outline.png");
   private static final Comparator<PlayerScoreEntry> SCORE_DISPLAY_ORDER = Comparator.comparing(PlayerScoreEntry::value)
      .reversed()
      .thenComparing(PlayerScoreEntry::owner, String.CASE_INSENSITIVE_ORDER);
   private static final Component DEMO_EXPIRED_TEXT = Component.translatable("demo.demoExpired");
   private static final Component SAVING_TEXT = Component.translatable("menu.savingLevel");
   private static final float MIN_CROSSHAIR_ATTACK_SPEED = 5.0F;
   private static final int EXPERIENCE_BAR_DISPLAY_TICKS = 100;
   private static final int NUM_HEARTS_PER_ROW = 10;
   private static final int LINE_HEIGHT = 10;
   private static final String SPACER = ": ";
   private static final float PORTAL_OVERLAY_ALPHA_MIN = 0.2F;
   private static final int HEART_SIZE = 9;
   private static final int HEART_SEPARATION = 8;
   private static final int NUM_AIR_BUBBLES = 10;
   private static final int AIR_BUBBLE_SIZE = 9;
   private static final int AIR_BUBBLE_SEPERATION = 8;
   private static final int AIR_BUBBLE_POPPING_DURATION = 2;
   private static final int EMPTY_AIR_BUBBLE_DELAY_DURATION = 1;
   private static final float AIR_BUBBLE_POP_SOUND_VOLUME_BASE = 0.5F;
   private static final float AIR_BUBBLE_POP_SOUND_VOLUME_INCREMENT = 0.1F;
   private static final float AIR_BUBBLE_POP_SOUND_PITCH_BASE = 1.0F;
   private static final float AIR_BUBBLE_POP_SOUND_PITCH_INCREMENT = 0.1F;
   private static final int NUM_AIR_BUBBLE_POPPED_BEFORE_SOUND_VOLUME_INCREASE = 3;
   private static final int NUM_AIR_BUBBLE_POPPED_BEFORE_SOUND_PITCH_INCREASE = 5;
   private static final float AUTOSAVE_FADE_SPEED_FACTOR = 0.2F;
   private static final int SAVING_INDICATOR_WIDTH_PADDING_RIGHT = 5;
   private static final int SAVING_INDICATOR_HEIGHT_PADDING_BOTTOM = 5;
   private final RandomSource random = RandomSource.create();
   private final Minecraft minecraft;
   private final ChatComponent chat;
   private final WaypointStyleManager waypointStyles = new WaypointStyleManager();
   private boolean isHidden;
   private int tickCount;
   private Component overlayMessageString;
   private int overlayMessageTime;
   private boolean animateOverlayMessageColor;
   public float vignetteBrightness = 1.0F;
   private int toolHighlightTimer;
   private ItemStack lastToolHighlight = ItemStack.EMPTY;
   private final DebugScreenOverlay debugOverlay;
   private final SubtitleOverlay subtitleOverlay;
   private final SpectatorGui spectatorGui;
   private final PlayerTabOverlay tabList;
   private final BossHealthOverlay bossOverlay;
   private int titleTime;
   private Component title;
   private Component subtitle;
   private int titleFadeInTime;
   private int titleStayTime;
   private int titleFadeOutTime;
   private int lastHealth;
   private int displayHealth;
   private long lastHealthTime;
   private long healthBlinkTime;
   private int lastBubblePopSoundPlayed;
   private Runnable deferredSubtitles;
   private float autosaveIndicatorValue;
   private float lastAutosaveIndicatorValue;
   private Pair<ContextualInfo, ContextualBar> contextualInfoBar = Pair.of(ContextualInfo.EMPTY, ContextualBar.EMPTY);
   private final Map<ContextualInfo, Supplier<ContextualBar>> contextualInfoBars;
   private float scopeScale;

   public Hud(Minecraft var1) {
      this.minecraft = var1;
      this.debugOverlay = new DebugScreenOverlay(var1);
      this.spectatorGui = new SpectatorGui(var1);
      this.chat = new ChatComponent(var1);
      this.tabList = new PlayerTabOverlay(var1, this);
      this.bossOverlay = new BossHealthOverlay(var1);
      this.subtitleOverlay = new SubtitleOverlay(var1);
      this.contextualInfoBars = ImmutableMap.of(
         ContextualInfo.EMPTY,
         (Supplier<ContextualBar>)() -> ContextualBar.EMPTY,
         ContextualInfo.EXPERIENCE,
         (Supplier<ContextualBar>)() -> new ExperienceBar(var1),
         ContextualInfo.LOCATOR,
         (Supplier<ContextualBar>)() -> new LocatorBar(var1),
         ContextualInfo.JUMPABLE_VEHICLE,
         (Supplier<ContextualBar>)() -> new JumpableVehicleBar(var1)
      );
      this.resetTitleTimes();
   }

   public boolean isHidden() {
      return this.isHidden;
   }

   public void setTimes(int var1, int var2, int var3) {
      if (var1 >= 0) {
         this.titleFadeInTime = var1;
      }

      if (var2 >= 0) {
         this.titleStayTime = var2;
      }

      if (var3 >= 0) {
         this.titleFadeOutTime = var3;
      }

      if (this.titleTime > 0) {
         this.titleTime = this.titleFadeInTime + this.titleStayTime + this.titleFadeOutTime;
      }
   }

   public void clearCache() {
      this.debugOverlay.clearChunkCache();
   }

   private void tick() {
      if (this.overlayMessageTime > 0) {
         this.overlayMessageTime--;
      }

      if (this.titleTime > 0) {
         this.titleTime--;
         if (this.titleTime <= 0) {
            this.title = null;
            this.subtitle = null;
         }
      }

      this.tickCount++;
      Entity var1 = this.minecraft.getCameraEntity();
      if (var1 != null) {
         this.updateVignetteBrightness(var1);
      }

      if (this.minecraft.player != null) {
         Inventory var3 = this.minecraft.player.getInventory();
         ItemStack var2 = Li.K(var3);
         if (var2.isEmpty()) {
            this.toolHighlightTimer = 0;
         } else if (this.lastToolHighlight.isEmpty()
            || !var2.is(this.lastToolHighlight.getItem())
            || !var2.getHoverName().equals(this.lastToolHighlight.getHoverName())) {
            this.toolHighlightTimer = (int)(40.0 * (Double)this.minecraft.options.notificationDisplayTime().get());
         } else if (this.toolHighlightTimer > 0) {
            this.toolHighlightTimer--;
         }

         this.lastToolHighlight = var2;
      }

      this.chat.tick();
   }

   public void tick(boolean var1) {
      this.tickAutosaveIndicator();
      if (!var1) {
         this.tick();
      }
   }

   public void setTitle(Component var1) {
      this.title = var1;
      this.titleTime = this.titleFadeInTime + this.titleStayTime + this.titleFadeOutTime;
   }

   public void toggle() {
      this.isHidden = !this.isHidden;
   }

   public int fabric$getRenderHealthValue() {
      return this.displayHealth;
   }

   public Font getFont() {
      return this.minecraft.font;
   }

   public BossHealthOverlay getBossOverlay() {
      return this.bossOverlay;
   }

   public void extractRenderState(GuiGraphicsExtractor var1, DeltaTracker var2) {
      this.minecraft.gameRenderer.gameRenderState().guiRenderState.isHudHidden = this.isHidden;
      if (!(this.minecraft.gui.screen() instanceof LevelLoadingScreen)) {
         if (!this.isHidden) {
            DeltaTracker var5 = var2;
            GuiGraphicsExtractor var4 = var1;
            Hud var3 = this;
            this.wrapOperation$zpj000$fabric_rendering_v1$wrapMiscOverlays/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapMiscOverlays */(
               var3,
               var4,
               var5,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0, 3, "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.client.DeltaTracker]"
                  );
                  ((Hud)var0[0]).extractCameraOverlays((GuiGraphicsExtractor)var0[1], (DeltaTracker)var0[2]);
                  return (Void)null;
               }
            );
            var5 = var2;
            var4 = var1;
            var3 = this;
            this.wrapOperation$zpj000$fabric_rendering_v1$wrapCrosshair/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapCrosshair */(
               var3,
               var4,
               var5,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0, 3, "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.client.DeltaTracker]"
                  );
                  ((Hud)var0[0]).extractCrosshair((GuiGraphicsExtractor)var0[1], (DeltaTracker)var0[2]);
                  return (Void)null;
               }
            );
            var1.nextStratum();
            this.extractHotbarAndDecorations(var1, var2);
            var5 = var2;
            var4 = var1;
            var3 = this;
            this.wrapOperation$zpj000$fabric_rendering_v1$wrapMobEffectOverlay/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapMobEffectOverlay */(
               var3,
               var4,
               var5,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0, 3, "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.client.DeltaTracker]"
                  );
                  ((Hud)var0[0]).extractEffects((GuiGraphicsExtractor)var0[1], (DeltaTracker)var0[2]);
                  return (Void)null;
               }
            );
            var5 = var2;
            var4 = var1;
            var3 = this;
            this.wrapOperation$zpj000$fabric_rendering_v1$wrapBossHealthOverlay/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapBossHealthOverlay */(
               var3,
               var4,
               var5,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0, 3, "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.client.DeltaTracker]"
                  );
                  ((Hud)var0[0]).extractBossOverlay((GuiGraphicsExtractor)var0[1], (DeltaTracker)var0[2]);
                  return (Void)null;
               }
            );
         }

         DeltaTracker var29 = var2;
         GuiGraphicsExtractor var19 = var1;
         Hud var9 = this;
         this.wrapOperation$zpj000$fabric_rendering_v1$wrapSleepOverlay/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapSleepOverlay */(
            var9,
            var19,
            var29,
            var0 -> {
               WrapOperationRuntime.checkArgumentCount(
                  var0, 3, "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.client.DeltaTracker]"
               );
               ((Hud)var0[0]).extractSleepOverlay((GuiGraphicsExtractor)var0[1], (DeltaTracker)var0[2]);
               return (Void)null;
            }
         );
         if (!this.isHidden) {
            var29 = var2;
            var19 = var1;
            var9 = this;
            this.wrapOperation$zpj000$fabric_rendering_v1$wrapDemoTimer/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapDemoTimer */(
               var9,
               var19,
               var29,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0, 3, "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.client.DeltaTracker]"
                  );
                  ((Hud)var0[0]).extractDemoOverlay((GuiGraphicsExtractor)var0[1], (DeltaTracker)var0[2]);
                  return (Void)null;
               }
            );
            var29 = var2;
            var19 = var1;
            var9 = this;
            this.wrapOperation$zpj000$fabric_rendering_v1$wrapScoreboardSidebar/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapScoreboardSidebar */(
               var9,
               var19,
               var29,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0, 3, "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.client.DeltaTracker]"
                  );
                  ((Hud)var0[0]).extractScoreboardSidebar((GuiGraphicsExtractor)var0[1], (DeltaTracker)var0[2]);
                  return (Void)null;
               }
            );
            var29 = var2;
            var19 = var1;
            var9 = this;
            this.wrapOperation$zpj000$fabric_rendering_v1$wrapOverlayMessage/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapOverlayMessage */(
               var9,
               var19,
               var29,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0, 3, "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.client.DeltaTracker]"
                  );
                  ((Hud)var0[0]).extractOverlayMessage((GuiGraphicsExtractor)var0[1], (DeltaTracker)var0[2]);
                  return (Void)null;
               }
            );
            var29 = var2;
            var19 = var1;
            var9 = this;
            this.wrapOperation$zpj000$fabric_rendering_v1$wrapTitleAndSubtitle/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapTitleAndSubtitle */(
               var9,
               var19,
               var29,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0, 3, "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.client.DeltaTracker]"
                  );
                  ((Hud)var0[0]).extractTitle((GuiGraphicsExtractor)var0[1], (DeltaTracker)var0[2]);
                  return (Void)null;
               }
            );
            var29 = var2;
            var19 = var1;
            var9 = this;
            this.wrapOperation$zpj000$fabric_rendering_v1$wrapChat/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapChat */(
               var9,
               var19,
               var29,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0, 3, "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.client.DeltaTracker]"
                  );
                  ((Hud)var0[0]).extractChat((GuiGraphicsExtractor)var0[1], (DeltaTracker)var0[2]);
                  return (Void)null;
               }
            );
            var29 = var2;
            var19 = var1;
            var9 = this;
            this.wrapOperation$zpj000$fabric_rendering_v1$wrapPlayerList/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapPlayerList */(
               var9,
               var19,
               var29,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0, 3, "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.client.DeltaTracker]"
                  );
                  ((Hud)var0[0]).extractTabList((GuiGraphicsExtractor)var0[1], (DeltaTracker)var0[2]);
                  return (Void)null;
               }
            );
            this.extractSubtitleOverlay(var1, this.minecraft.gui.screen() == null || this.minecraft.gui.screen().isInGameUi());
         } else if (this.minecraft.gui.screen() != null && this.minecraft.gui.screen().isInGameUi()) {
            this.extractSubtitleOverlay(var1, true);
         }
      }
   }

   public void extractDeferredSubtitles() {
      if (this.deferredSubtitles != null) {
         this.deferredSubtitles.run();
         this.deferredSubtitles = null;
      }
   }

   public void registerReloadListeners(ReloadableResourceManager var1) {
      var1.registerReloadListener(this.waypointStyles);
   }

   public DebugScreenOverlay getDebugOverlay() {
      return this.debugOverlay;
   }

   public SpectatorGui getSpectatorGui() {
      return this.spectatorGui;
   }

   public void onDisconnected() {
      this.tabList.reset();
      this.bossOverlay.reset();
      this.minecraft.gui.toastManager().clear();
      this.debugOverlay.reset();
      this.chat.clearMessages(true);
      this.clearTitles();
      this.resetTitleTimes();
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapArmorBar/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapArmorBar */(
      GuiGraphicsExtractor var1, Player var2, int var3, int var4, int var5, int var6, Operation var7
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.ARMOR_BAR)
         .extractRenderState(var1, this.minecraft.getDeltaTracker(), (var6x, var7x) -> var7.call(new Object[]{var6x, var2, var3, var4, var5, var6}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapFoodBar/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapFoodBar */(
      Hud var1, GuiGraphicsExtractor var2, Player var3, int var4, int var5, Operation var6
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.FOOD_BAR)
         .extractRenderState(var2, this.minecraft.getDeltaTracker(), (var5x, var6x) -> var6.call(new Object[]{var1, var5x, var3, var4, var5}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapPlayerList/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapPlayerList */(
      Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.PLAYER_LIST)
         .extractRenderState(var2, var3, (var2x, var3x) -> var4.call(new Object[]{var1, var2x, var3x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapAirBar/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapAirBar */(
      Hud var1, GuiGraphicsExtractor var2, Player var3, int var4, int var5, int var6, Operation var7
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.AIR_BAR)
         .extractRenderState(var2, this.minecraft.getDeltaTracker(), (var6x, var7x) -> var7.call(new Object[]{var1, var6x, var3, var4, var5, var6}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapHealthBar/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapHealthBar */(
      Hud var1,
      GuiGraphicsExtractor var2,
      Player var3,
      int var4,
      int var5,
      int var6,
      int var7,
      float var8,
      int var9,
      int var10,
      int var11,
      boolean var12,
      Operation var13
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.HEALTH_BAR)
         .extractRenderState(
            var2,
            this.minecraft.getDeltaTracker(),
            (var12x, var13x) -> var13.call(new Object[]{var1, var12x, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12})
         );
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapChat/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapChat */(
      Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.CHAT).extractRenderState(var2, var3, (var2x, var3x) -> var4.call(new Object[]{var1, var2x, var3x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapMiscOverlays/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapMiscOverlays */(
      Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.MISC_OVERLAYS)
         .extractRenderState(var2, var3, (var2x, var3x) -> var4.call(new Object[]{var1, var2x, var3x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapDemoTimer/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapDemoTimer */(
      Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.DEMO_TIMER)
         .extractRenderState(var2, var3, (var2x, var3x) -> var4.call(new Object[]{var1, var2x, var3x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapSleepOverlay/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapSleepOverlay */(
      Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.SLEEP).extractRenderState(var2, var3, (var2x, var3x) -> var4.call(new Object[]{var1, var2x, var3x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapHotbar/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapHotbar */(
      Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.HOTBAR).extractRenderState(var2, var3, (var2x, var3x) -> var4.call(new Object[]{var1, var2x, var3x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapCrosshair/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapCrosshair */(
      Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.CROSSHAIR)
         .extractRenderState(var2, var3, (var2x, var3x) -> var4.call(new Object[]{var1, var2x, var3x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapSpectatorMenu/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapSpectatorMenu */(
      SpectatorGui var1, GuiGraphicsExtractor var2, Operation var3, DeltaTracker var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.SPECTATOR_MENU).extractRenderState(var2, var4, (var2x, var3x) -> var3.call(new Object[]{var1, var2x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapMountHealth/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapMountHealth */(
      Hud var1, GuiGraphicsExtractor var2, Operation var3, DeltaTracker var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.MOUNT_HEALTH).extractRenderState(var2, var4, (var2x, var3x) -> var3.call(new Object[]{var1, var2x}));
   }

   public int getGuiTicks() {
      return this.tickCount;
   }

   public PlayerTabOverlay getTabList() {
      return this.tabList;
   }

   public void setOverlayMessage(Component var1, boolean var2) {
      b var3 = new b(true);
      var1 = var1;
      if (TV.B(var1.getString())) {
         M7 var4 = _P.P();
         UR var5 = var4 == null ? null : var4.l(UR.class);
         if (var5 != null && var5.M()) {
            var3.c(true);
         }
      }

      if (!var3.a()) {
         this.overlayMessageString = var1;
         this.overlayMessageTime = 60;
         this.animateOverlayMessageColor = var2;
      }
   }

   public void clearTitles() {
      this.title = null;
      this.subtitle = null;
      this.titleTime = 0;
   }

   public void resetTitleTimes() {
      this.titleFadeInTime = 10;
      this.titleStayTime = 70;
      this.titleFadeOutTime = 20;
   }

   public void setSubtitle(Component var1) {
      this.subtitle = var1;
   }

   public ChatComponent getChat() {
      return this.chat;
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapHeldItemTooltip/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapHeldItemTooltip */(
      Hud var1, GuiGraphicsExtractor var2, Operation var3, DeltaTracker var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.HELD_ITEM_TOOLTIP)
         .extractRenderState(var2, var4, (var2x, var3x) -> var3.call(new Object[]{var1, var2x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapOverlayMessage/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapOverlayMessage */(
      Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.OVERLAY_MESSAGE)
         .extractRenderState(var2, var3, (var2x, var3x) -> var4.call(new Object[]{var1, var2x, var3x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapMobEffectOverlay/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapMobEffectOverlay */(
      Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.MOB_EFFECTS)
         .extractRenderState(var2, var3, (var2x, var3x) -> var4.call(new Object[]{var1, var2x, var3x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapExperienceLevel/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapExperienceLevel */(
      GuiGraphicsExtractor var1, Font var2, int var3, Operation var4, DeltaTracker var5
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.EXPERIENCE_LEVEL)
         .extractRenderState(var1, var5, (var3x, var4x) -> var4.call(new Object[]{var3x, var2, var3}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapTitleAndSubtitle/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapTitleAndSubtitle */(
      Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.TITLE_AND_SUBTITLE)
         .extractRenderState(var2, var3, (var2x, var3x) -> var4.call(new Object[]{var1, var2x, var3x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapExtractInfoBar/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapExtractInfoBar */(
      ContextualBar var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.INFO_BAR).extractRenderState(var2, var3, (var2x, var3x) -> var4.call(new Object[]{var1, var2x, var3x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapExtractSpectatorGui/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapExtractSpectatorGui */(
      SpectatorGui var1, GuiGraphicsExtractor var2, Operation var3, DeltaTracker var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.SPECTATOR_TOOLTIP)
         .extractRenderState(var2, var4, (var2x, var3x) -> var3.call(new Object[]{var1, var2x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapBossHealthOverlay/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapBossHealthOverlay */(
      Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.BOSS_BAR).extractRenderState(var2, var3, (var2x, var3x) -> var4.call(new Object[]{var1, var2x, var3x}));
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapScoreboardSidebar/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapScoreboardSidebar */(
      Hud var1, GuiGraphicsExtractor var2, DeltaTracker var3, Operation var4
   ) {
      HudElementRegistryImpl.getRoot(VanillaHudElements.SCOREBOARD)
         .extractRenderState(var2, var3, (var2x, var3x) -> var4.call(new Object[]{var1, var2x, var3x}));
   }

   private boolean willPrioritizeExperienceInfo() {
      return this.minecraft.player.experienceDisplayStartTick + 100 > this.minecraft.player.tickCount;
   }

   private void extractHotbarAndDecorations(GuiGraphicsExtractor var1, DeltaTracker var2) {
      if (this.minecraft.gameMode.getPlayerMode() == GameType.SPECTATOR) {
         GuiGraphicsExtractor var5 = var1;
         SpectatorGui var4 = this.spectatorGui;
         Operation var10003 = var0 -> {
            WrapOperationRuntime.checkArgumentCount(
               var0, 2, "[net.minecraft.client.gui.components.spectator.SpectatorGui, net.minecraft.client.gui.GuiGraphicsExtractor]"
            );
            ((SpectatorGui)var0[0]).extractHotbar((GuiGraphicsExtractor)var0[1]);
            return (Void)null;
         };
         LocalRefImpl var6 = new LocalRefImpl();
         var6.init(var2);
         this.wrapOperation$zpj000$fabric_rendering_v1$wrapSpectatorMenu$mixinextras$bridge$127/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapSpectatorMenu$mixinextras$bridge$127 */(
            var4, var5, var10003, var6
         );
         var2 = (DeltaTracker)var6.dispose();
      } else {
         DeltaTracker var7 = var2;
         GuiGraphicsExtractor var21 = var1;
         Hud var15 = this;
         this.wrapOperation$zpj000$fabric_rendering_v1$wrapHotbar/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapHotbar */(
            var15,
            var21,
            var7,
            var0 -> {
               WrapOperationRuntime.checkArgumentCount(
                  var0, 3, "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.client.DeltaTracker]"
               );
               ((Hud)var0[0]).extractItemHotbar((GuiGraphicsExtractor)var0[1], (DeltaTracker)var0[2]);
               return (Void)null;
            }
         );
      }

      if (this.minecraft.gameMode.canHurtPlayer()) {
         this.extractPlayerHealth(var1);
      }

      GuiGraphicsExtractor var22 = var1;
      Hud var16 = this;
      Operation var29 = var0 -> {
         WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor]");
         ((Hud)var0[0]).extractVehicleHealth((GuiGraphicsExtractor)var0[1]);
         return (Void)null;
      };
      LocalRefImpl var8 = new LocalRefImpl();
      var8.init(var2);
      this.wrapOperation$zpj000$fabric_rendering_v1$wrapMountHealth$mixinextras$bridge$128/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapMountHealth$mixinextras$bridge$128 */(
         var16, var22, var29, var8
      );
      var2 = (DeltaTracker)var8.dispose();
      ContextualInfo var3 = this.nextContextualInfoState();
      if (var3 != this.contextualInfoBar.getFirst()) {
         this.contextualInfoBar = Pair.of(var3, this.contextualInfoBars.get(var3).get());
      }

      ContextualBar var10000 = (ContextualBar)this.contextualInfoBar.getSecond();
      DeltaTracker var27 = var2;
      var22 = var1;
      ContextualBar var17 = var10000;
      this.wrapOperation$zpj000$fabric_rendering_v1$wrapExtractInfoBar/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapExtractInfoBar */(
         var17,
         var22,
         var27,
         var0 -> {
            WrapOperationRuntime.checkArgumentCount(
               var0,
               3,
               "[net.minecraft.client.gui.contextualbar.ContextualBar, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.client.DeltaTracker]"
            );
            ((ContextualBar)var0[0]).extractBackground((GuiGraphicsExtractor)var0[1], (DeltaTracker)var0[2]);
            return (Void)null;
         }
      );
      if (this.minecraft.gameMode.hasExperience() && this.minecraft.player.experienceLevel > 0) {
         int var28 = this.minecraft.player.experienceLevel;
         Font var24 = this.minecraft.font;
         GuiGraphicsExtractor var18 = var1;
         Operation var10004 = var0 -> {
            WrapOperationRuntime.checkArgumentCount(var0, 3, "[net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.client.gui.Font, int]");
            ContextualBar.extractExperienceLevel((GuiGraphicsExtractor)var0[0], (Font)var0[1], (Integer)var0[2]);
            return (Void)null;
         };
         LocalRefImpl var9 = new LocalRefImpl();
         var9.init(var2);
         this.wrapOperation$zpj000$fabric_rendering_v1$wrapExperienceLevel$mixinextras$bridge$129/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapExperienceLevel$mixinextras$bridge$129 */(
            var18, var24, var28, var10004, var9
         );
         var2 = (DeltaTracker)var9.dispose();
      }

      ((ContextualBar)this.contextualInfoBar.getSecond()).extractRenderState(var1, var2);
      if (this.minecraft.gameMode.getPlayerMode() != GameType.SPECTATOR) {
         var22 = var1;
         var16 = this;
         var29 = var0 -> {
            WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor]");
            ((Hud)var0[0]).extractSelectedItemName((GuiGraphicsExtractor)var0[1]);
            return (Void)null;
         };
         LocalRefImpl var10 = new LocalRefImpl();
         var10.init(var2);
         this.wrapOperation$zpj000$fabric_rendering_v1$wrapHeldItemTooltip$mixinextras$bridge$130/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapHeldItemTooltip$mixinextras$bridge$130 */(
            var16, var22, var29, var10
         );
         var2 = (DeltaTracker)var10.dispose();
      } else if (this.minecraft.player.isSpectator()) {
         var22 = var1;
         SpectatorGui var20 = this.spectatorGui;
         var29 = var0 -> {
            WrapOperationRuntime.checkArgumentCount(
               var0, 2, "[net.minecraft.client.gui.components.spectator.SpectatorGui, net.minecraft.client.gui.GuiGraphicsExtractor]"
            );
            ((SpectatorGui)var0[0]).extractAction((GuiGraphicsExtractor)var0[1]);
            return (Void)null;
         };
         LocalRefImpl var11 = new LocalRefImpl();
         var11.init(var2);
         this.wrapOperation$zpj000$fabric_rendering_v1$wrapExtractSpectatorGui$mixinextras$bridge$131/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapExtractSpectatorGui$mixinextras$bridge$131 */(
            var20, var22, var29, var11
         );
         var2 = (DeltaTracker)var11.dispose();
      }
   }

   private static int getEmptyBubbleDelayDuration(int var0, boolean var1) {
      return var0 != 0 && var1 ? 1 : 0;
   }

   private boolean canRenderCrosshairForSpectator(HitResult var1) {
      if (var1 == null) {
         return false;
      } else if (var1.getType() == Type.ENTITY) {
         return ((EntityHitResult)var1).getEntity() instanceof MenuProvider;
      } else if (var1.getType() == Type.BLOCK) {
         BlockPos var2 = ((BlockHitResult)var1).getBlockPos();
         ClientLevel var3 = this.minecraft.level;
         return var3.getBlockState(var2).getMenuProvider(var3, var2) != null;
      } else {
         return false;
      }
   }

   public LivingEntity fabric$callGetRiddenEntity() {
      return this.getPlayerVehicleWithHealth();
   }

   public int fabric$callGetHeartRows(int var1) {
      return this.getVisibleVehicleHeartRows(var1);
   }

   public Player fabric$callGetCameraPlayer() {
      return this.getCameraPlayer();
   }

   public int fabric$callGetHeartCount(LivingEntity var1) {
      return this.getVehicleMaxHearts(var1);
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapSpectatorMenu$mixinextras$bridge$127/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapSpectatorMenu$mixinextras$bridge$127 */(
      SpectatorGui var1, GuiGraphicsExtractor var2, Operation var3, LocalRef var4
   ) {
      this.wrapOperation$zpj000$fabric_rendering_v1$wrapSpectatorMenu/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapSpectatorMenu */(
         var1, var2, var3, (DeltaTracker)var4.get()
      );
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapMountHealth$mixinextras$bridge$128/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapMountHealth$mixinextras$bridge$128 */(
      Hud var1, GuiGraphicsExtractor var2, Operation var3, LocalRef var4
   ) {
      this.wrapOperation$zpj000$fabric_rendering_v1$wrapMountHealth/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapMountHealth */(
         var1, var2, var3, (DeltaTracker)var4.get()
      );
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapExtractSpectatorGui$mixinextras$bridge$131/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapExtractSpectatorGui$mixinextras$bridge$131 */(
      SpectatorGui var1, GuiGraphicsExtractor var2, Operation var3, LocalRef var4
   ) {
      this.wrapOperation$zpj000$fabric_rendering_v1$wrapExtractSpectatorGui/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapExtractSpectatorGui */(
         var1, var2, var3, (DeltaTracker)var4.get()
      );
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapExperienceLevel$mixinextras$bridge$129/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapExperienceLevel$mixinextras$bridge$129 */(
      GuiGraphicsExtractor var1, Font var2, int var3, Operation var4, LocalRef var5
   ) {
      this.wrapOperation$zpj000$fabric_rendering_v1$wrapExperienceLevel/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapExperienceLevel */(
         var1, var2, var3, var4, (DeltaTracker)var5.get()
      );
   }

   private void wrapOperation$zpj000$fabric_rendering_v1$wrapHeldItemTooltip$mixinextras$bridge$130/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapHeldItemTooltip$mixinextras$bridge$130 */(
      Hud var1, GuiGraphicsExtractor var2, Operation var3, LocalRef var4
   ) {
      this.wrapOperation$zpj000$fabric_rendering_v1$wrapHeldItemTooltip/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapHeldItemTooltip */(
         var1, var2, var3, (DeltaTracker)var4.get()
      );
   }

   private boolean modifyExpressionValue$zce000$fabric_content_registries_v0$popTheBubbleForCustomFluids/* $VF was: modifyExpressionValue$zce000$fabric-content-registries-v0$popTheBubbleForCustomFluids */(
      boolean var1, Player var2
   ) {
      if (var1) {
         return true;
      }

      for (TagKey var4 : EntityFluidInteractionRegistryImpl.getTrackedFluids()) {
         boolean var5 = var2.isEyeInFluid(var4);
         if (var5 && EntityFluidInteractionRegistryImpl.getFluidBehavior(var4).canDrownInFluid(var4, var2)) {
            return true;
         }
      }

      return false;
   }

   public void extractSavingIndicator(GuiGraphicsExtractor var1, DeltaTracker var2) {
      if ((Boolean)this.minecraft.options.showAutosaveIndicator().get() && (this.autosaveIndicatorValue > 0.0F || this.lastAutosaveIndicatorValue > 0.0F)) {
         int var3 = Mth.floor(
            255.0F * Mth.clamp(Mth.lerp(var2.getRealtimeDeltaTicks(), this.lastAutosaveIndicatorValue, this.autosaveIndicatorValue), 0.0F, 1.0F)
         );
         if (var3 > 0) {
            Font var4 = this.getFont();
            int var5 = var4.width(SAVING_TEXT);
            int var6 = ARGB.color(var3, -1);
            int var7 = var1.guiWidth() - var5 - 5;
            int var8 = var1.guiHeight() - 9 - 5;
            var1.nextStratum();
            var1.textWithBackdrop(var4, SAVING_TEXT, var7, var8, var5, var6);
         }
      }
   }

   public void extractDebugOverlay(GuiGraphicsExtractor var1) {
      this.debugOverlay.extractRenderState(var1);
   }

   private void extractSleepOverlay(GuiGraphicsExtractor var1, DeltaTracker var2) {
      if (this.minecraft.player.getSleepTimer() > 0) {
         Profiler.get().push("sleep");
         var1.nextStratum();
         float var3 = this.minecraft.player.getSleepTimer();
         float var4 = var3 / 100.0F;
         if (var4 > 1.0F) {
            var4 = 1.0F - (var3 - 100.0F) / 10.0F;
         }

         int var5 = (int)(220.0F * var4) << 24 | 1052704;
         var1.fill(0, 0, var1.guiWidth(), var1.guiHeight(), var5);
         Profiler.get().pop();
      }
   }

   private void extractOverlayMessage(GuiGraphicsExtractor var1, DeltaTracker var2) {
      Font var3 = this.getFont();
      if (this.overlayMessageString != null && this.overlayMessageTime > 0) {
         Profiler.get().push("overlayMessage");
         float var4 = this.overlayMessageTime - var2.getGameTimeDeltaPartialTick(false);
         int var5 = (int)(var4 * 255.0F / 20.0F);
         if (var5 > 255) {
            var5 = 255;
         }

         if (var5 > 0) {
            var1.nextStratum();
            var1.pose().pushMatrix();
            var1.pose().translate(var1.guiWidth() / 2, var1.guiHeight() - 68);
            int var6;
            if (this.animateOverlayMessageColor) {
               var6 = Mth.hsvToArgb(var4 / 50.0F, 0.7F, 0.6F, var5);
            } else {
               var6 = ARGB.white(var5);
            }

            int var7 = var3.width(this.overlayMessageString);
            var1.textWithBackdrop(var3, this.overlayMessageString, -var7 / 2, -4, var7, var6);
            var1.pose().popMatrix();
         }

         Profiler.get().pop();
      }
   }

   private void extractBossOverlay(GuiGraphicsExtractor var1, DeltaTracker var2) {
      this.bossOverlay.extractRenderState(var1);
   }

   private void extractCameraOverlays(GuiGraphicsExtractor var1, DeltaTracker var2) {
      if ((Boolean)this.minecraft.options.vignette().get()) {
         this.extractVignette(var1, this.minecraft.getCameraEntity());
      }

      LocalPlayer var3 = this.minecraft.player;
      float var4 = var2.getGameTimeDeltaTicks();
      this.scopeScale = Mth.lerp(0.5F * var4, this.scopeScale, 1.125F);
      if (this.minecraft.options.getCameraType().isFirstPerson()) {
         if (var3.isScoping()) {
            this.extractSpyglassOverlay(var1, this.scopeScale);
         } else {
            this.scopeScale = 0.5F;

            for (EquipmentSlot var8 : EquipmentSlot.values()) {
               ItemStack var9 = var3.getItemBySlot(var8);
               Equippable var10 = (Equippable)var9.get(DataComponents.EQUIPPABLE);
               if (var10 != null && var10.slot() == var8 && var10.cameraOverlay().isPresent()) {
                  Identifier var10002 = ((Identifier)var10.cameraOverlay().get()).withPath(var0 -> "textures/" + var0 + ".png");
                  float var15 = 1.0F;
                  Identifier var14 = var10002;
                  GuiGraphicsExtractor var13 = var1;
                  Object[] var16 = new Object[]{var13, var14, var15};
                  Ms var11 = new Ms(var16);
                  u_ var12 = _P.H(u_.class);
                  if (var12 != null && var12.L() && var12.n().P()) {
                     var11.w(2, 0.0F);
                  }

                  this.extractTextureOverlay((GuiGraphicsExtractor)var16[0], (Identifier)var16[1], (Float)var16[2]);
               }
            }
         }
      }

      if (var3.getTicksFrozen() > 0) {
         Identifier var28 = POWDER_SNOW_OUTLINE_LOCATION;
         float var21 = var3.getPercentFrozen();
         Identifier var20 = var28;
         GuiGraphicsExtractor var19 = var1;
         Object[] var22 = new Object[]{var19, var20, var21};
         Ms var17 = new Ms(var22);
         u_ var18 = _P.H(u_.class);
         if (var18 != null && var18.L() && var18.Q().P()) {
            var17.w(2, 0.0F);
         }

         this.extractTextureOverlay((GuiGraphicsExtractor)var22[0], (Identifier)var22[1], (Float)var22[2]);
      }

      float var23 = var2.getGameTimeDeltaPartialTick(false);
      float var24 = Mth.lerp(var23, var3.oPortalEffectIntensity, var3.portalEffectIntensity);
      float var25 = var3.getEffectBlendFactor(MobEffects.NAUSEA, var23);
      if (var24 > 0.0F) {
         this.extractPortalOverlay(var1, var24);
      } else if (var25 > 0.0F) {
         float var26 = ((Double)this.minecraft.options.screenEffectScale().get()).floatValue();
         if (var26 < 1.0F) {
            float var27 = var25 * (1.0F - var26);
            this.extractConfusionOverlay(var1, var27);
         }
      }
   }

   private void extractVignette(GuiGraphicsExtractor var1, Entity var2) {
      WorldBorder var3 = this.minecraft.level.getWorldBorder();
      float var4 = 0.0F;
      if (var2 != null) {
         float var5 = (float)var3.getDistanceToBorder(var2);
         double var6 = Math.min(var3.getLerpSpeed() * var3.getWarningTime(), Math.abs(var3.getLerpTarget() - var3.getSize()));
         double var8 = Math.max(var3.getWarningBlocks(), var6);
         if (var5 < var8) {
            var4 = 1.0F - (float)(var5 / var8);
         }
      }

      float var12 = Mth.clamp(this.vignetteBrightness, 0.0F, 1.0F);
      int var11;
      if (var4 > 0.0F) {
         var4 = Mth.clamp(var4, 0.0F, 1.0F);
         float var7 = var12 * (1.0F - var4);
         float var13 = var12 + (1.0F - var12) * var4;
         var11 = ARGB.colorFromFloat(1.0F, var7, var13, var13);
      } else {
         var11 = ARGB.colorFromFloat(1.0F, var12, var12, var12);
      }

      var1.blit(RenderPipelines.VIGNETTE, VIGNETTE_LOCATION, 0, 0, 0.0F, 0.0F, var1.guiWidth(), var1.guiHeight(), var1.guiWidth(), var1.guiHeight(), var11);
   }

   private void extractTitle(GuiGraphicsExtractor var1, DeltaTracker var2) {
      if (this.title != null && this.titleTime > 0) {
         Font var3 = this.getFont();
         Profiler.get().push("titleAndSubtitle");
         float var4 = this.titleTime - var2.getGameTimeDeltaPartialTick(false);
         int var5 = 255;
         if (this.titleTime > this.titleFadeOutTime + this.titleStayTime) {
            float var6 = this.titleFadeInTime + this.titleStayTime + this.titleFadeOutTime - var4;
            var5 = (int)(var6 * 255.0F / this.titleFadeInTime);
         }

         if (this.titleTime <= this.titleFadeOutTime) {
            var5 = (int)(var4 * 255.0F / this.titleFadeOutTime);
         }

         var5 = Mth.clamp(var5, 0, 255);
         if (var5 > 0) {
            var1.nextStratum();
            var1.pose().pushMatrix();
            var1.pose().translate(var1.guiWidth() / 2, var1.guiHeight() / 2);
            var1.pose().pushMatrix();
            var1.pose().scale(4.0F, 4.0F);
            int var10 = var3.width(this.title);
            int var7 = ARGB.white(var5);
            var1.textWithBackdrop(var3, this.title, -var10 / 2, -10, var10, var7);
            var1.pose().popMatrix();
            if (this.subtitle != null) {
               var1.pose().pushMatrix();
               var1.pose().scale(2.0F, 2.0F);
               int var8 = var3.width(this.subtitle);
               var1.textWithBackdrop(var3, this.subtitle, -var8 / 2, 5, var8, var7);
               var1.pose().popMatrix();
            }

            var1.pose().popMatrix();
         }

         Profiler.get().pop();
      }
   }

   private void extractSpyglassOverlay(GuiGraphicsExtractor var1, float var2) {
      float var3 = Math.min(var1.guiWidth(), var1.guiHeight());
      float var4 = var3;
      float var5 = Math.min(var1.guiWidth() / var3, var1.guiHeight() / var4) * var2;
      int var6 = Mth.floor(var3 * var5);
      int var7 = Mth.floor(var4 * var5);
      int var8 = (var1.guiWidth() - var6) / 2;
      int var9 = (var1.guiHeight() - var7) / 2;
      int var10 = var8 + var6;
      int var11 = var9 + var7;
      var1.blit(RenderPipelines.GUI_TEXTURED, SPYGLASS_SCOPE_LOCATION, var8, var9, 0.0F, 0.0F, var6, var7, var6, var7);
      var1.fill(RenderPipelines.GUI, 0, var11, var1.guiWidth(), var1.guiHeight(), -16777216);
      var1.fill(RenderPipelines.GUI, 0, 0, var1.guiWidth(), var9, -16777216);
      var1.fill(RenderPipelines.GUI, 0, var9, var8, var11, -16777216);
      var1.fill(RenderPipelines.GUI, var10, var9, var1.guiWidth(), var11, -16777216);
   }

   private void extractConfusionOverlay(GuiGraphicsExtractor var1, float var2) {
      int var3 = var1.guiWidth();
      int var4 = var1.guiHeight();
      var1.pose().pushMatrix();
      float var5 = Mth.lerp(var2, 2.0F, 1.0F);
      var1.pose().translate(var3 / 2.0F, var4 / 2.0F);
      var1.pose().scale(var5, var5);
      var1.pose().translate(-var3 / 2.0F, -var4 / 2.0F);
      float var6 = 0.2F * var2;
      float var7 = 0.4F * var2;
      float var8 = 0.2F * var2;
      var1.blit(RenderPipelines.GUI_NAUSEA_OVERLAY, NAUSEA_LOCATION, 0, 0, 0.0F, 0.0F, var3, var4, var3, var4, ARGB.colorFromFloat(1.0F, var6, var7, var8));
      var1.pose().popMatrix();
   }

   private void extractChat(GuiGraphicsExtractor var1, DeltaTracker var2) {
      if (this.minecraft.player != null && !this.chat.isChatFocused()) {
         Window var3 = this.minecraft.getWindow();
         int var4 = Mth.floor(this.minecraft.mouseHandler.getScaledXPos(var3));
         int var5 = Mth.floor(this.minecraft.mouseHandler.getScaledYPos(var3));
         var1.nextStratum();
         this.chat.extractRenderState(var1, this.getFont(), this.tickCount, var4, var5, DisplayMode.BACKGROUND, false);
      }
   }

   private void extractSubtitleOverlay(GuiGraphicsExtractor var1, boolean var2) {
      if (var2) {
         this.deferredSubtitles = () -> this.subtitleOverlay.extractRenderState(var1);
      } else {
         this.deferredSubtitles = null;
         this.subtitleOverlay.extractRenderState(var1);
      }
   }

   private void extractTextureOverlay(GuiGraphicsExtractor var1, Identifier var2, float var3) {
      int var4 = ARGB.white(var3);
      var1.blit(RenderPipelines.GUI_TEXTURED, var2, 0, 0, 0.0F, 0.0F, var1.guiWidth(), var1.guiHeight(), var1.guiWidth(), var1.guiHeight(), var4);
   }

   private void extractPortalOverlay(GuiGraphicsExtractor var1, float var2) {
      if (var2 < 1.0F) {
         var2 *= var2;
         var2 *= var2;
         var2 = var2 * 0.8F + 0.2F;
      }

      int var3 = ARGB.white(var2);
      TextureAtlasSprite var4 = this.minecraft.getModelManager().getBlockStateModelSet().getParticleMaterial(Blocks.NETHER_PORTAL.defaultBlockState()).sprite();
      var1.blitSprite(RenderPipelines.GUI_TEXTURED, var4, 0, 0, var1.guiWidth(), var1.guiHeight(), var3);
   }

   private void extractCrosshair(GuiGraphicsExtractor var1, DeltaTracker var2) {
      b var10 = new b(true);
      var1 = var1;
      var2 = var2;
      if (Cq.N() || this.minecraft.gui.screen() instanceof Q8 && !C0l.X()) {
         var10.c(true);
      }

      if (!var10.a()) {
         Options var3 = this.minecraft.options;
         if (var3.getCameraType().isFirstPerson()) {
            if (this.minecraft.gameMode.getPlayerMode() != GameType.SPECTATOR || this.canRenderCrosshairForSpectator(this.minecraft.hitResult)) {
               if (!this.minecraft.debugEntries.isCurrentlyEnabled(DebugScreenEntries.THREE_DIMENSIONAL_CROSSHAIR)) {
                  var1.nextStratum();
                  byte var4 = 15;
                  var1.blitSprite(RenderPipelines.CROSSHAIR, CROSSHAIR_SPRITE, (var1.guiWidth() - 15) / 2, (var1.guiHeight() - 15) / 2, 15, 15);
                  if (this.minecraft.options.attackIndicator().get() == AttackIndicatorStatus.CROSSHAIR) {
                     float var5 = this.minecraft.player.getAttackStrengthScale(0.0F);
                     boolean var6 = false;
                     if (this.minecraft.crosshairPickEntity != null && this.minecraft.crosshairPickEntity instanceof LivingEntity && var5 >= 1.0F) {
                        var6 = this.minecraft.player.getCurrentItemAttackStrengthDelay() > 5.0F;
                        var6 &= this.minecraft.crosshairPickEntity.isAlive();
                        AttackRange var7 = (AttackRange)this.minecraft.player.getActiveItem().get(DataComponents.ATTACK_RANGE);
                        var6 &= var7 == null || var7.isInRange(this.minecraft.player, this.minecraft.hitResult.getLocation());
                     }

                     int var15 = var1.guiHeight() / 2 - 7 + 16;
                     int var8 = var1.guiWidth() / 2 - 8;
                     if (var6) {
                        var1.blitSprite(RenderPipelines.CROSSHAIR, CROSSHAIR_ATTACK_INDICATOR_FULL_SPRITE, var8, var15, 16, 16);
                     } else if (var5 < 1.0F) {
                        int var9 = (int)(var5 * 17.0F);
                        var1.blitSprite(RenderPipelines.CROSSHAIR, CROSSHAIR_ATTACK_INDICATOR_BACKGROUND_SPRITE, var8, var15, 16, 4);
                        var1.blitSprite(RenderPipelines.CROSSHAIR, CROSSHAIR_ATTACK_INDICATOR_PROGRESS_SPRITE, 16, 4, 0, 0, var8, var15, var9, 4);
                     }
                  }
               }
            }
         }
      }
   }

   private void playAirBubblePoppedSound(int var1, Player var2, int var3) {
      if (this.lastBubblePopSoundPlayed != var1) {
         float var4 = 0.5F + 0.1F * Math.max(0, var3 - 3 + 1);
         float var5 = 1.0F + 0.1F * Math.max(0, var3 - 5 + 1);
         var2.playSound(SoundEvents.BUBBLE_POP, var4, var5);
         this.lastBubblePopSoundPlayed = var1;
      }
   }

   private void extractSelectedItemName(GuiGraphicsExtractor var1) {
      if (this.toolHighlightTimer > 0 && !this.lastToolHighlight.isEmpty()) {
         MutableComponent var2 = Component.empty().append(this.lastToolHighlight.getHoverName()).withStyle(this.lastToolHighlight.getRarity().color());
         if (this.lastToolHighlight.has(DataComponents.CUSTOM_NAME)) {
            var2.withStyle(ChatFormatting.ITALIC);
         }

         int var3 = this.getFont().width(var2);
         int var4 = (var1.guiWidth() - var3) / 2;
         int var5 = var1.guiHeight() - 59;
         if (!this.minecraft.gameMode.canHurtPlayer()) {
            var5 += 14;
         }

         int var6 = (int)(this.toolHighlightTimer * 256.0F / 10.0F);
         if (var6 > 255) {
            var6 = 255;
         }

         if (var6 > 0) {
            var1.textWithBackdrop(this.getFont(), var2, var4, var5, var3, ARGB.white(var6));
         }
      }
   }

   private void extractDemoOverlay(GuiGraphicsExtractor var1, DeltaTracker var2) {
      if (this.minecraft.isDemo()) {
         Profiler.get().push("demo");
         var1.nextStratum();
         Component var3;
         if (this.minecraft.level.getGameTime() >= 120500L) {
            var3 = DEMO_EXPIRED_TEXT;
         } else {
            var3 = Component.translatable(
               "demo.remainingTime",
               new Object[]{
                  StringUtil.formatTickDuration((int)(120500L - this.minecraft.level.getGameTime()), this.minecraft.level.tickRateManager().tickrate())
               }
            );
         }

         int var4 = this.getFont().width(var3);
         int var5 = var1.guiWidth() - var4 - 10;
         byte var6 = 5;
         var1.textWithBackdrop(this.getFont(), var3, var5, 5, var4, -1);
         Profiler.get().pop();
      }
   }

   private static void extractArmor(GuiGraphicsExtractor var0, Player var1, int var2, int var3, int var4, int var5) {
      int var6 = var1.getArmorValue();
      if (var6 > 0) {
         int var7 = var2 - (var3 - 1) * var4 - 10;

         for (int var8 = 0; var8 < 10; var8++) {
            int var9 = var5 + var8 * 8;
            if (var8 * 2 + 1 < var6) {
               var0.blitSprite(RenderPipelines.GUI_TEXTURED, ARMOR_FULL_SPRITE, var9, var7, 9, 9);
            }

            if (var8 * 2 + 1 == var6) {
               var0.blitSprite(RenderPipelines.GUI_TEXTURED, ARMOR_HALF_SPRITE, var9, var7, 9, 9);
            }

            if (var8 * 2 + 1 > var6) {
               var0.blitSprite(RenderPipelines.GUI_TEXTURED, ARMOR_EMPTY_SPRITE, var9, var7, 9, 9);
            }
         }
      }
   }

   private void extractHeart(GuiGraphicsExtractor var1, HeartType var2, int var3, int var4, boolean var5, boolean var6, boolean var7) {
      var1.blitSprite(RenderPipelines.GUI_TEXTURED, var2.getSprite(var5, var7, var6), var3, var4, 9, 9);
   }

   private int getVehicleMaxHearts(LivingEntity var1) {
      if (var1 != null && var1.showVehicleHealth()) {
         float var2 = var1.getMaxHealth();
         int var3 = (int)(var2 + 0.5F) / 2;
         if (var3 > 30) {
            var3 = 30;
         }

         return var3;
      } else {
         return 0;
      }
   }

   private int getAirBubbleYLine(int var1, int var2) {
      int var3 = this.getVisibleVehicleHeartRows(var1) - 1;
      return var2 - var3 * 10;
   }

   private void extractEffects(GuiGraphicsExtractor var1, DeltaTracker var2) {
      b var14 = new b(true);
      var1 = var1;
      var2 = var2;
      M7 var15 = _P.P();
      if (var15 != null && var15.l(Ue.class) instanceof Ue var16 && var16.a()) {
         var14.c(true);
      }

      if (!var14.a()) {
         Collection var3 = this.minecraft.player.getActiveEffects();
         if (!var3.isEmpty() && (this.minecraft.gui.screen() == null || !this.minecraft.gui.screen().showsActiveEffects())) {
            int var4 = 0;
            int var5 = 0;

            for (MobEffectInstance var7 : Ordering.natural().reverse().sortedCopy(var3)) {
               Holder var8 = var7.getEffect();
               if (var7.showIcon()) {
                  int var9 = var1.guiWidth();
                  byte var10 = 1;
                  if (this.minecraft.isDemo()) {
                     var10 += 15;
                  }

                  if (((MobEffect)var8.value()).isBeneficial()) {
                     var4++;
                     var9 -= 25 * var4;
                  } else {
                     var5++;
                     var9 -= 25 * var5;
                     var10 += 26;
                  }

                  float var11 = 1.0F;
                  if (var7.isAmbient()) {
                     var1.blitSprite(RenderPipelines.GUI_TEXTURED, EFFECT_BACKGROUND_AMBIENT_SPRITE, var9, var10, 24, 24);
                  } else {
                     var1.blitSprite(RenderPipelines.GUI_TEXTURED, EFFECT_BACKGROUND_SPRITE, var9, var10, 24, 24);
                     if (var7.endsWithin(200)) {
                        int var12 = var7.getDuration();
                        int var13 = 10 - var12 / 20;
                        var11 = Mth.clamp(var12 / 10.0F / 5.0F * 0.5F, 0.0F, 0.5F)
                           + Mth.cos(var12 * (float) Math.PI / 5.0F) * Mth.clamp(var13 / 10.0F * 0.25F, 0.0F, 0.25F);
                        var11 = Mth.clamp(var11, 0.0F, 1.0F);
                     }
                  }

                  var1.blitSprite(RenderPipelines.GUI_TEXTURED, getMobEffectSprite(var8), var9 + 3, var10 + 3, 18, 18, ARGB.white(var11));
               }
            }
         }
      }
   }

   private ContextualInfo nextContextualInfoState() {
      boolean var1 = this.minecraft.player.connection.getWaypointManager().hasWaypoints();
      boolean var2 = this.minecraft.player.jumpableVehicle() != null;
      boolean var3 = this.minecraft.gameMode.hasExperience();
      if (var1) {
         if (var2 && this.willPrioritizeJumpInfo()) {
            return ContextualInfo.JUMPABLE_VEHICLE;
         } else {
            return var3 && this.willPrioritizeExperienceInfo() ? ContextualInfo.EXPERIENCE : ContextualInfo.LOCATOR;
         }
      } else if (var2) {
         return ContextualInfo.JUMPABLE_VEHICLE;
      } else {
         return var3 ? ContextualInfo.EXPERIENCE : ContextualInfo.EMPTY;
      }
   }

   private static int getCurrentAirSupplyBubble(int var0, int var1, int var2) {
      return Mth.ceil((float)((var0 + var2) * 10) / var1);
   }

   private void extractScoreboardSidebar(GuiGraphicsExtractor var1, DeltaTracker var2) {
      b var7 = new b(true);
      var1 = var1;
      var2 = var2;
      M7 var8 = _P.P();
      if (var8 != null && var8.l(U5.class) instanceof U5 var9 && var9.E()) {
         var7.c(true);
      }

      if (!var7.a()) {
         Scoreboard var3 = this.minecraft.level.getScoreboard();
         Objective var4 = null;
         PlayerTeam var5 = var3.getPlayersTeam(this.minecraft.player.getScoreboardName());
         if (var5 != null) {
            Optional var6 = var5.getColor();
            if (var6.isPresent()) {
               var4 = var3.getDisplayObjective(((TeamColor)var6.get()).displaySlot());
            }
         }

         Objective var13 = var4 != null ? var4 : var3.getDisplayObjective(DisplaySlot.SIDEBAR);
         if (var13 != null) {
            var1.nextStratum();
            this.displayScoreboardSidebar(var1, var13);
         }
      }
   }

   private void extractSlot(GuiGraphicsExtractor var1, int var2, int var3, DeltaTracker var4, Player var5, ItemStack var6, int var7) {
      if (!var6.isEmpty()) {
         float var8 = var6.getPopTime() - var4.getGameTimeDeltaPartialTick(false);
         if (var8 > 0.0F) {
            float var9 = 1.0F + var8 / 5.0F;
            var1.pose().pushMatrix();
            var1.pose().translate(var2 + 8, var3 + 12);
            var1.pose().scale(1.0F / var9, (var9 + 1.0F) / 2.0F);
            var1.pose().translate(-(var2 + 8), -(var3 + 12));
         }

         var1.item(var5, var6, var2, var3, var7);
         if (var8 > 0.0F) {
            var1.pose().popMatrix();
         }

         var1.itemDecorations(this.minecraft.font, var6, var2, var3);
      }
   }

   private Player getCameraPlayer() {
      return this.minecraft.getCameraEntity() instanceof Player var1 ? var1 : null;
   }

   private void displayScoreboardSidebar(GuiGraphicsExtractor var1, Objective var2) {
      Scoreboard var3 = var2.getScoreboard();
      NumberFormat var4 = var2.numberFormatOrDefault(StyledFormat.SIDEBAR_DEFAULT);
      1DisplayEntry[] var5 = var3.listPlayerScores(var2).stream().filter(var0 -> !var0.isHidden()).sorted(SCORE_DISPLAY_ORDER).limit(15L).map(var3x -> {
         PlayerTeam var4x = var3.getPlayersTeam(var3x.owner());
         Component var5x = var3x.ownerName();
         MutableComponent var6x = PlayerTeam.formatNameForTeam(var4x, var5x);
         MutableComponent var7x = var3x.formatValue(var4);
         int var8x = this.getFont().width(var7x);
         return new 1DisplayEntry(var6x, var7x, var8x);
      }).toArray(1DisplayEntry[]::new);
      Component var6 = var2.getDisplayName();
      int var7 = this.getFont().width(var6);
      int var8 = var7;
      int var9 = this.getFont().width(": ");

      for (1DisplayEntry var13 : var5) {
         var8 = Math.max(var8, this.getFont().width(var13.name) + (var13.scoreWidth > 0 ? var9 + var13.scoreWidth : 0));
      }

      int var23 = var8;
      int var24 = var5.length;
      int var25 = var24 * 9;
      int var26 = var1.guiHeight() / 2 + var25 / 3;
      byte var14 = 3;
      int var15 = var1.guiWidth() - var23 - 3;
      int var16 = var1.guiWidth() - 3 + 2;
      int var17 = this.minecraft.options.getBackgroundColor(0.3F);
      int var18 = this.minecraft.options.getBackgroundColor(0.4F);
      int var19 = var26 - var24 * 9;
      var1.fill(var15 - 2, var19 - 9 - 1, var16, var19 - 1, var18);
      var1.fill(var15 - 2, var19 - 1, var16, var26, var17);
      var1.text(this.getFont(), var6, var15 + var23 / 2 - var7 / 2, var19 - 9, -1, false);

      for (int var20 = 0; var20 < var24; var20++) {
         1DisplayEntry var21 = var5[var20];
         int var22 = var26 - (var24 - var20) * 9;
         var1.text(this.getFont(), var21.name, var15, var22, -1, false);
         var1.text(this.getFont(), var21.score, var16 - var21.scoreWidth, var22, -1, false);
      }
   }

   private void extractTabList(GuiGraphicsExtractor var1, DeltaTracker var2) {
      Scoreboard var3 = this.minecraft.level.getScoreboard();
      Objective var4 = var3.getDisplayObjective(DisplaySlot.LIST);
      if (!this.minecraft.options.keyPlayerList.isDown()
         || this.minecraft.isLocalServer() && this.minecraft.player.connection.getListedOnlinePlayers().size() <= 1 && var4 == null) {
         this.tabList.setVisible(false);
      } else {
         this.tabList.setVisible(true);
         var1.nextStratum();
         this.tabList.extractRenderState(var1, var1.guiWidth(), var3, var4);
      }
   }

   private LivingEntity getPlayerVehicleWithHealth() {
      Player var1 = this.getCameraPlayer();
      if (var1 != null) {
         Entity var2 = var1.getVehicle();
         if (var2 == null) {
            return null;
         }

         if (var2 instanceof LivingEntity var3) {
            return var3;
         }
      }

      return null;
   }

   private void extractPlayerHealth(GuiGraphicsExtractor var1) {
      Player var2 = this.getCameraPlayer();
      if (var2 != null) {
         int var3 = Mth.ceil(var2.getHealth());
         boolean var4 = this.healthBlinkTime > this.tickCount && (this.healthBlinkTime - this.tickCount) / 3L % 2L == 1L;
         long var5 = Util.getMillis();
         if (var3 < this.lastHealth && var2.invulnerableTime > 0) {
            this.lastHealthTime = var5;
            this.healthBlinkTime = this.tickCount + 20;
         } else if (var3 > this.lastHealth && var2.invulnerableTime > 0) {
            this.lastHealthTime = var5;
            this.healthBlinkTime = this.tickCount + 10;
         }

         if (var5 - this.lastHealthTime > 1000L) {
            this.displayHealth = var3;
            this.lastHealthTime = var5;
         }

         this.lastHealth = var3;
         int var7 = this.displayHealth;
         this.random.setSeed(this.tickCount * 312871);
         int var8 = var1.guiWidth() / 2 - 91;
         int var9 = var1.guiWidth() / 2 + 91;
         int var10 = var1.guiHeight() - 39;
         float var11 = Math.max((float)var2.getAttributeValue(Attributes.MAX_HEALTH), Math.max(var7, var3));
         int var12 = Mth.ceil(var2.getAbsorptionAmount());
         int var13 = Mth.ceil((var11 + var12) / 2.0F / 10.0F);
         int var14 = Math.max(10 - (var13 - 2), 3);
         int var15 = var10 - 10;
         int var16 = -1;
         if (var2.hasEffect(MobEffects.REGENERATION)) {
            var16 = this.tickCount % Mth.ceil(var11 + 5.0F);
         }

         Profiler.get().push("armor");
         int var24 = var8;
         int var23 = var14;
         int var22 = var13;
         int var21 = var10;
         Player var20 = var2;
         GuiGraphicsExtractor var19 = var1;
         this.wrapOperation$zpj000$fabric_rendering_v1$wrapArmorBar/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapArmorBar */(
            var19,
            var20,
            var21,
            var22,
            var23,
            var24,
            var0 -> {
               WrapOperationRuntime.checkArgumentCount(
                  var0, 6, "[net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.world.entity.player.Player, int, int, int, int]"
               );
               extractArmor((GuiGraphicsExtractor)var0[0], (Player)var0[1], (Integer)var0[2], (Integer)var0[3], (Integer)var0[4], (Integer)var0[5]);
               return (Void)null;
            }
         );
         Profiler.get().popPush("health");
         boolean var30 = var4;
         int var29 = var12;
         int var28 = var7;
         int var27 = var3;
         float var26 = var11;
         int var25 = var16;
         var24 = var14;
         var23 = var10;
         var22 = var8;
         Player var37 = var2;
         GuiGraphicsExtractor var34 = var1;
         Hud var31 = this;
         this.wrapOperation$zpj000$fabric_rendering_v1$wrapHealthBar/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapHealthBar */(
            var31,
            var34,
            var37,
            var22,
            var23,
            var24,
            var25,
            var26,
            var27,
            var28,
            var29,
            var30,
            var0 -> {
               WrapOperationRuntime.checkArgumentCount(
                  var0,
                  12,
                  "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.world.entity.player.Player, int, int, int, int, float, int, int, int, boolean]"
               );
               ((Hud)var0[0])
                  .extractHearts(
                     (GuiGraphicsExtractor)var0[1],
                     (Player)var0[2],
                     (Integer)var0[3],
                     (Integer)var0[4],
                     (Integer)var0[5],
                     (Integer)var0[6],
                     (Float)var0[7],
                     (Integer)var0[8],
                     (Integer)var0[9],
                     (Integer)var0[10],
                     (Boolean)var0[11]
                  );
               return (Void)null;
            }
         );
         LivingEntity var17 = this.getPlayerVehicleWithHealth();
         int var18 = this.getVehicleMaxHearts(var17);
         if (var18 == 0) {
            Profiler.get().popPush("food");
            var23 = var9;
            var22 = var10;
            Player var38 = var2;
            GuiGraphicsExtractor var35 = var1;
            Hud var32 = this;
            this.wrapOperation$zpj000$fabric_rendering_v1$wrapFoodBar/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapFoodBar */(
               var32,
               var35,
               var38,
               var22,
               var23,
               var0 -> {
                  WrapOperationRuntime.checkArgumentCount(
                     var0,
                     5,
                     "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.world.entity.player.Player, int, int]"
                  );
                  ((Hud)var0[0]).extractFood((GuiGraphicsExtractor)var0[1], (Player)var0[2], (Integer)var0[3], (Integer)var0[4]);
                  return (Void)null;
               }
            );
            var15 -= 10;
         }

         Profiler.get().popPush("air");
         var24 = var9;
         var23 = var15;
         var22 = var18;
         Player var39 = var2;
         GuiGraphicsExtractor var36 = var1;
         Hud var33 = this;
         this.wrapOperation$zpj000$fabric_rendering_v1$wrapAirBar/* $VF was: wrapOperation$zpj000$fabric-rendering-v1$wrapAirBar */(
            var33,
            var36,
            var39,
            var22,
            var23,
            var24,
            var0 -> {
               WrapOperationRuntime.checkArgumentCount(
                  var0,
                  6,
                  "[net.minecraft.client.gui.Hud, net.minecraft.client.gui.GuiGraphicsExtractor, net.minecraft.world.entity.player.Player, int, int, int]"
               );
               ((Hud)var0[0]).extractAirBubbles((GuiGraphicsExtractor)var0[1], (Player)var0[2], (Integer)var0[3], (Integer)var0[4], (Integer)var0[5]);
               return (Void)null;
            }
         );
         Profiler.get().pop();
      }
   }

   private int getVisibleVehicleHeartRows(int var1) {
      return (int)Math.ceil(var1 / 10.0);
   }

   public static Identifier getMobEffectSprite(Holder<MobEffect> var0) {
      return var0.unwrapKey()
         .<Identifier>map(ResourceKey::identifier)
         .map(var0x -> var0x.withPrefix("mob_effect/"))
         .orElseGet(MissingTextureAtlasSprite::getLocation);
   }

   private void extractAirBubbles(GuiGraphicsExtractor var1, Player var2, int var3, int var4, int var5) {
      int var6 = var2.getMaxAirSupply();
      int var7 = Math.clamp(var2.getAirSupply(), 0, var6);
      boolean var8 = this.modifyExpressionValue$zce000$fabric_content_registries_v0$popTheBubbleForCustomFluids/* $VF was: modifyExpressionValue$zce000$fabric-content-registries-v0$popTheBubbleForCustomFluids */(
         var2.isEyeInFluid(FluidTags.WATER), var2
      );
      if (var8 || var7 < var6) {
         var4 = this.getAirBubbleYLine(var3, var4);
         int var9 = getCurrentAirSupplyBubble(var7, var6, -2);
         int var10 = getCurrentAirSupplyBubble(var7, var6, 0);
         int var11 = 10 - getCurrentAirSupplyBubble(var7, var6, getEmptyBubbleDelayDuration(var7, var8));
         boolean var12 = var9 != var10;
         if (!var8) {
            this.lastBubblePopSoundPlayed = 0;
         }

         for (int var13 = 1; var13 <= 10; var13++) {
            int var14 = var5 - (var13 - 1) * 8 - 9;
            if (var13 <= var9) {
               var1.blitSprite(RenderPipelines.GUI_TEXTURED, AIR_SPRITE, var14, var4, 9, 9);
            } else if (var12 && var13 == var10 && var8) {
               var1.blitSprite(RenderPipelines.GUI_TEXTURED, AIR_POPPING_SPRITE, var14, var4, 9, 9);
               this.playAirBubblePoppedSound(var13, var2, var11);
            } else if (var13 > 10 - var11) {
               int var15 = var11 == 10 && this.tickCount % 2 == 0 ? this.random.nextInt(2) : 0;
               var1.blitSprite(RenderPipelines.GUI_TEXTURED, AIR_EMPTY_SPRITE, var14, var4 + var15, 9, 9);
            }
         }
      }
   }

   private void extractHearts(
      GuiGraphicsExtractor var1, Player var2, int var3, int var4, int var5, int var6, float var7, int var8, int var9, int var10, boolean var11
   ) {
      HeartType var12 = HeartType.forPlayer(var2);
      boolean var13 = var2.level().getLevelData().isHardcore();
      int var14 = Mth.ceil(var7 / 2.0);
      int var15 = Mth.ceil(var10 / 2.0);
      int var16 = var14 * 2;

      for (int var17 = var14 + var15 - 1; var17 >= 0; var17--) {
         int var18 = var17 / 10;
         int var19 = var17 % 10;
         int var20 = var3 + var19 * 8;
         int var21 = var4 - var18 * var5;
         if (var8 + var10 <= 4) {
            var21 += this.random.nextInt(2);
         }

         if (var17 < var14 && var17 == var6) {
            var21 -= 2;
         }

         this.extractHeart(var1, HeartType.CONTAINER, var20, var21, var13, var11, false);
         int var22 = var17 * 2;
         boolean var23 = var17 >= var14;
         if (var23) {
            int var24 = var22 - var16;
            if (var24 < var10) {
               boolean var25 = var24 + 1 == var10;
               this.extractHeart(var1, var12 == HeartType.WITHERED ? var12 : HeartType.ABSORBING, var20, var21, var13, false, var25);
            }
         }

         if (var11 && var22 < var9) {
            boolean var26 = var22 + 1 == var9;
            this.extractHeart(var1, var12, var20, var21, var13, true, var26);
         }

         if (var22 < var8) {
            boolean var27 = var22 + 1 == var8;
            this.extractHeart(var1, var12, var20, var21, var13, false, var27);
         }
      }
   }

   private void extractItemHotbar(GuiGraphicsExtractor var1, DeltaTracker var2) {
      b var21 = new b(true);
      var1 = var1;
      var2 = var2;
      M7 var22 = _P.P();
      if (var22 != null && var22.l(Uw.class) instanceof Uw var23 && var23.N()) {
         var21.c(true);
      }

      if (!var21.a()) {
         Player var3 = this.getCameraPlayer();
         if (var3 != null) {
            ItemStack var4 = var3.getOffhandItem();
            HumanoidArm var5 = var3.getMainArm().getOpposite();
            int var6 = var1.guiWidth() / 2;
            short var7 = 182;
            byte var8 = 91;
            var1.blitSprite(RenderPipelines.GUI_TEXTURED, HOTBAR_SPRITE, var6 - 91, var1.guiHeight() - 22, 182, 22);
            int var10003 = var6 - 91 - 1 + var3.getInventory().getSelectedSlot() * 20;
            int var10004 = var1.guiHeight() - 22 - 1;
            byte var20 = 23;
            byte var19 = 24;
            GuiGraphicsExtractor var14 = var1;
            Li.W(var14, this.minecraft.player, HOTBAR_SELECTION_SPRITE);
            if (!var4.isEmpty()) {
               if (var5 == HumanoidArm.LEFT) {
                  var1.blitSprite(RenderPipelines.GUI_TEXTURED, HOTBAR_OFFHAND_LEFT_SPRITE, var6 - 91 - 29, var1.guiHeight() - 23, 29, 24);
               } else {
                  var1.blitSprite(RenderPipelines.GUI_TEXTURED, HOTBAR_OFFHAND_RIGHT_SPRITE, var6 + 91, var1.guiHeight() - 23, 29, 24);
               }
            }

            int var9 = 1;

            for (int var10 = 0; var10 < 9; var10++) {
               int var11 = var6 - 90 + var10 * 20 + 2;
               int var12 = var1.guiHeight() - 16 - 3;
               this.extractSlot(var1, var11, var12, var2, var3, var3.getInventory().getItem(var10), var9++);
            }

            if (!var4.isEmpty()) {
               int var29 = var1.guiHeight() - 16 - 3;
               if (var5 == HumanoidArm.LEFT) {
                  this.extractSlot(var1, var6 - 91 - 26, var29, var2, var3, var4, var9++);
               } else {
                  this.extractSlot(var1, var6 + 91 + 10, var29, var2, var3, var4, var9++);
               }
            }

            if (this.minecraft.options.attackIndicator().get() == AttackIndicatorStatus.HOTBAR) {
               float var30 = this.minecraft.player.getAttackStrengthScale(0.0F);
               if (var30 < 1.0F) {
                  int var31 = var1.guiHeight() - 20;
                  int var32 = var6 + 91 + 6;
                  if (var5 == HumanoidArm.RIGHT) {
                     var32 = var6 - 91 - 22;
                  }

                  int var13 = (int)(var30 * 19.0F);
                  var1.blitSprite(RenderPipelines.GUI_TEXTURED, HOTBAR_ATTACK_INDICATOR_BACKGROUND_SPRITE, var32, var31, 18, 18);
                  var1.blitSprite(
                     RenderPipelines.GUI_TEXTURED, HOTBAR_ATTACK_INDICATOR_PROGRESS_SPRITE, 18, 18, 0, 18 - var13, var32, var31 + 18 - var13, 18, var13
                  );
               }
            }
         }
      }
   }

   private void tickAutosaveIndicator() {
      IntegratedServer var1 = this.minecraft.getSingleplayerServer();
      boolean var2 = var1 != null && var1.isCurrentlySaving();
      this.lastAutosaveIndicatorValue = this.autosaveIndicatorValue;
      this.autosaveIndicatorValue = Mth.lerp(0.2F, this.autosaveIndicatorValue, var2 ? 1.0F : 0.0F);
   }

   private void updateVignetteBrightness(Entity var1) {
      BlockPos var2 = BlockPos.containing(var1.getX(), var1.getEyeY(), var1.getZ());
      float var3 = Lightmap.getBrightness(var1.level().dimensionType(), var1.level().getMaxLocalRawBrightness(var2));
      float var4 = Mth.clamp(1.0F - var3, 0.0F, 1.0F);
      this.vignetteBrightness = this.vignetteBrightness + (var4 - this.vignetteBrightness) * 0.01F;
   }

   public WaypointStyleManager getWaypointStyles() {
      return this.waypointStyles;
   }

   private void extractVehicleHealth(GuiGraphicsExtractor var1) {
      LivingEntity var2 = this.getPlayerVehicleWithHealth();
      if (var2 != null) {
         int var3 = this.getVehicleMaxHearts(var2);
         if (var3 != 0) {
            int var4 = (int)Math.ceil(var2.getHealth());
            Profiler.get().popPush("mountHealth");
            int var5 = var1.guiHeight() - 39;
            int var6 = var1.guiWidth() / 2 + 91;
            int var7 = var5;

            for (byte var8 = 0; var3 > 0; var8 += 20) {
               int var9 = Math.min(var3, 10);
               var3 -= var9;

               for (int var10 = 0; var10 < var9; var10++) {
                  int var11 = var6 - var10 * 8 - 9;
                  var1.blitSprite(RenderPipelines.GUI_TEXTURED, HEART_VEHICLE_CONTAINER_SPRITE, var11, var7, 9, 9);
                  if (var10 * 2 + 1 + var8 < var4) {
                     var1.blitSprite(RenderPipelines.GUI_TEXTURED, HEART_VEHICLE_FULL_SPRITE, var11, var7, 9, 9);
                  }

                  if (var10 * 2 + 1 + var8 == var4) {
                     var1.blitSprite(RenderPipelines.GUI_TEXTURED, HEART_VEHICLE_HALF_SPRITE, var11, var7, 9, 9);
                  }
               }

               var7 -= 10;
            }
         }
      }
   }

   private void extractFood(GuiGraphicsExtractor var1, Player var2, int var3, int var4) {
      FoodData var5 = var2.getFoodData();
      int var6 = var5.getFoodLevel();

      for (int var7 = 0; var7 < 10; var7++) {
         int var8 = var3;
         Identifier var9;
         Identifier var10;
         Identifier var11;
         if (var2.hasEffect(MobEffects.HUNGER)) {
            var9 = FOOD_EMPTY_HUNGER_SPRITE;
            var10 = FOOD_HALF_HUNGER_SPRITE;
            var11 = FOOD_FULL_HUNGER_SPRITE;
         } else {
            var9 = FOOD_EMPTY_SPRITE;
            var10 = FOOD_HALF_SPRITE;
            var11 = FOOD_FULL_SPRITE;
         }

         if (var2.getFoodData().getSaturationLevel() <= 0.0F && this.tickCount % (var6 * 3 + 1) == 0) {
            var8 += this.random.nextInt(3) - 1;
         }

         int var12 = var4 - var7 * 8 - 9;
         var1.blitSprite(RenderPipelines.GUI_TEXTURED, var9, var12, var8, 9, 9);
         if (var7 * 2 + 1 < var6) {
            var1.blitSprite(RenderPipelines.GUI_TEXTURED, var11, var12, var8, 9, 9);
         }

         if (var7 * 2 + 1 == var6) {
            var1.blitSprite(RenderPipelines.GUI_TEXTURED, var10, var12, var8, 9, 9);
         }
      }
   }

   public void setNowPlaying(Component var1) {
      MutableComponent var2 = Component.translatable("record.nowPlaying", new Object[]{var1});
      this.setOverlayMessage(var2, true);
      this.minecraft.getNarrator().saySystemNow(var2);
   }

   private boolean willPrioritizeJumpInfo() {
      return this.minecraft.player.getJumpRidingScale() > 0.0F
         || (Integer)Optionull.mapOrDefault(this.minecraft.player.jumpableVehicle(), PlayerRideableJumping::getJumpCooldown, 0) > 0;
   }
}
