package net.minecraft.client;

import a.C;
import a.C0l;
import a.D6;
import a.Jf;
import a.L1;
import a.Li;
import a.NW;
import a.Y1;
import a.Y5;
import a.YF;
import a.Ya;
import a.Ye;
import a.Yn;
import a.Yr;
import a.Yw;
import a.Yy;
import a._M;
import a._P;
import a.aD;
import a.fR;
import a.k3;
import a.mR;
import a.mf;
import a.oR;
import b.b;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.minecraft.BanDetails;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.minecraft.UserApiService.UserFlag;
import com.mojang.authlib.minecraft.UserApiService.UserProperties;
import com.mojang.authlib.yggdrasil.FriendsService;
import com.mojang.authlib.yggdrasil.ProfileActionType;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.TracyFrameCapture;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.DisplayData;
import com.mojang.blaze3d.platform.FramerateLimitTracker;
import com.mojang.blaze3d.platform.GLX;
import com.mojang.blaze3d.platform.IconSet;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.MessageBox;
import com.mojang.blaze3d.platform.MonitorManager;
import com.mojang.blaze3d.platform.TextInputManager;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.platform.WindowEventHandler;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.Window.WindowInitFailed;
import com.mojang.blaze3d.shaders.GpuDebugOptions;
import com.mojang.blaze3d.systems.BackendCreationException;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.DeviceInfo;
import com.mojang.blaze3d.systems.GpuBackend;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuSurface;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.SurfaceException;
import com.mojang.blaze3d.systems.TimerQuery;
import com.mojang.blaze3d.systems.BackendCreationException.Reason;
import com.mojang.blaze3d.systems.GpuSurface.Configuration;
import com.mojang.blaze3d.systems.GpuSurface.PresentMode;
import com.mojang.blaze3d.systems.TimerQuery.Status;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vulkan.VulkanBackend;
import com.mojang.datafixers.DataFixer;
import com.mojang.jtracy.DiscontinuousFrame;
import com.mojang.jtracy.TracyClient;
import com.mojang.logging.LogUtils;
import com.mojang.realmsclient.RealmsMainScreen;
import com.mojang.realmsclient.client.RealmsClient;
import com.mojang.realmsclient.gui.RealmsDataFetcher;
import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.management.ManagementFactory;
import java.net.Proxy;
import java.net.SocketAddress;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import net.caffeinemc.mods.sodium.client.SodiumClientMod;
import net.caffeinemc.mods.sodium.client.checks.ResourcePackScanner;
import net.caffeinemc.mods.sodium.client.compatibility.environment.OsUtils;
import net.caffeinemc.mods.sodium.client.compatibility.environment.OsUtils.OperatingSystem;
import net.caffeinemc.mods.sodium.client.config.ConfigManager;
import net.caffeinemc.mods.sodium.client.gui.SodiumConfigBuilder;
import net.caffeinemc.mods.sodium.client.gui.SodiumOptions;
import net.caffeinemc.mods.sodium.client.platform.PlatformHelper;
import net.caffeinemc.mods.sodium.client.util.FrameTimeStatistics;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLevelEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLevelEvents.AfterClientLevelChange;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStarted;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterTick;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.BeforeTick;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.Remove;
import net.fabricmc.fabric.api.event.client.player.ClientPreAttackCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.impl.client.screen.GuiExtensions;
import net.fabricmc.fabric.impl.datagen.FabricDataGenHelper;
import net.fabricmc.fabric.impl.registry.sync.RemapException;
import net.fabricmc.fabric.impl.registry.sync.RemappableRegistry;
import net.fabricmc.fabric.impl.registry.sync.trackers.vanilla.BlockInitTracker;
import net.fabricmc.loader.impl.game.minecraft.Hooks;
import net.minecraft.ChatFormatting;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.Optionull;
import net.minecraft.ReportType;
import net.minecraft.ReportedException;
import net.minecraft.SharedConstants;
import net.minecraft.SystemReport;
import net.minecraft.client.Minecraft.1;
import net.minecraft.client.Minecraft.2;
import net.minecraft.client.ResourceLoadStateTracker.ReloadReason;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.entity.ClientMannequin;
import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntryList;
import net.minecraft.client.gui.components.debugchart.ProfilerPieChart;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.components.toasts.ToastManager;
import net.minecraft.client.gui.components.toasts.SystemToast.SystemToastId;
import net.minecraft.client.gui.font.FontManager;
import net.minecraft.client.gui.font.providers.FreeTypeUtil;
import net.minecraft.client.gui.screens.GenericMessageScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.LoadingOverlay;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.OutOfMemoryScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.friends.FriendsOverlayScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OnlineOptionsScreen;
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;
import net.minecraft.client.gui.screens.social.PlayerSocialManager;
import net.minecraft.client.gui.screens.social.RemoteFriendListUpdateHandler;
import net.minecraft.client.gui.screens.worldselection.WorldOpenFlows;
import net.minecraft.client.main.GameConfig;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.multiplayer.ClientHandshakePacketListenerImpl;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.LevelLoadTracker;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ProfileKeyPairManager;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.chat.ChatAbilities;
import net.minecraft.client.multiplayer.chat.ChatRestriction;
import net.minecraft.client.multiplayer.chat.ChatAbilities.Builder;
import net.minecraft.client.multiplayer.chat.report.ReportEnvironment;
import net.minecraft.client.multiplayer.chat.report.ReportingContext;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.LocalPlayerResolver;
import net.minecraft.client.profiling.ClientMetricsSamplersProvider;
import net.minecraft.client.quickplay.QuickPlayLog;
import net.minecraft.client.renderer.DynamicUniforms;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.GpuWarnlistManager;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MapRenderer;
import net.minecraft.client.renderer.PlayerSkinRenderCache;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.block.BlockStateModelSet;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.WindowRenderState;
import net.minecraft.client.renderer.texture.SkinTextureDownloader;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.ClientPackSource;
import net.minecraft.client.resources.DryFoliageColorReloadListener;
import net.minecraft.client.resources.FoliageColorReloadListener;
import net.minecraft.client.resources.GrassColorReloadListener;
import net.minecraft.client.resources.MapTextureManager;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.client.resources.language.LanguageManager;
import net.minecraft.client.resources.model.EquipmentAssetManager;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.sprite.AtlasManager;
import net.minecraft.client.resources.server.DownloadedPackSource;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.client.sounds.MusicManager;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.SoundBufferLibrary.DebugOutput.Counter;
import net.minecraft.client.telemetry.ClientTelemetryManager;
import net.minecraft.client.telemetry.TelemetryEventType;
import net.minecraft.client.telemetry.TelemetryProperty;
import net.minecraft.client.telemetry.events.GameLoadTimesEvent;
import net.minecraft.client.tutorial.Tutorial;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.gizmos.SimpleGizmoCollector;
import net.minecraft.gizmos.Gizmos.TemporaryCollection;
import net.minecraft.gizmos.SimpleGizmoCollector.GizmoInstance;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketProcessor;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ClickEvent.OpenFile;
import net.minecraft.network.chat.contents.KeybindResolver;
import net.minecraft.network.protocol.game.ServerboundClientTickEndPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.network.protocol.login.ServerboundHelloPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.Bootstrap;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.Services;
import net.minecraft.server.WorldStem;
import net.minecraft.server.dialog.Dialog;
import net.minecraft.server.dialog.Dialogs;
import net.minecraft.server.level.ChunkLevel;
import net.minecraft.server.level.progress.LevelLoadListener;
import net.minecraft.server.level.progress.LoggingLevelLoadListener;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.VanillaPackResources;
import net.minecraft.server.packs.repository.FolderRepositorySource;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.repository.RepositorySource;
import net.minecraft.server.packs.resources.ReloadInstance;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.sounds.Music;
import net.minecraft.sounds.Musics;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DialogTags;
import net.minecraft.util.FileUtil;
import net.minecraft.util.FileZipper;
import net.minecraft.util.MemoryReserve;
import net.minecraft.util.ModCheck;
import net.minecraft.util.NativeModuleLister;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.Unit;
import net.minecraft.util.Util;
import net.minecraft.util.datafix.DataFixers;
import net.minecraft.util.profiling.ContinuousProfiler;
import net.minecraft.util.profiling.EmptyProfileResults;
import net.minecraft.util.profiling.InactiveProfiler;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.util.profiling.SingleTickProfiler;
import net.minecraft.util.profiling.Zone;
import net.minecraft.util.profiling.Profiler.Scope;
import net.minecraft.util.profiling.metrics.profiling.ActiveMetricsRecorder;
import net.minecraft.util.profiling.metrics.profiling.InactiveMetricsRecorder;
import net.minecraft.util.profiling.metrics.profiling.MetricsRecorder;
import net.minecraft.util.profiling.metrics.storage.MetricsPersister;
import net.minecraft.util.thread.ReentrantBlockableEventLoop;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.TickRateManager;
import net.minecraft.world.InteractionResult.Fail;
import net.minecraft.world.InteractionResult.Success;
import net.minecraft.world.InteractionResult.SwingSource;
import net.minecraft.world.attribute.BackgroundMusic;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.ChatVisiblity;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.component.PiercingWeapon;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.LevelStorageSource;
import net.minecraft.world.level.storage.LevelStorageSource.LevelStorageAccess;
import net.minecraft.world.level.validation.DirectoryValidator;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.apache.commons.io.FileUtils;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class Minecraft extends ReentrantBlockableEventLoop<Runnable> implements WindowEventHandler,  {
   private static Minecraft instance;
   private static final Logger LOGGER = LogUtils.getLogger();
   private static final int MAX_TICKS_PER_UPDATE = 10;
   public static final Identifier DEFAULT_FONT = Identifier.withDefaultNamespace("default");
   private static final Identifier REGIONAL_COMPLIANCIES = Identifier.withDefaultNamespace("regional_compliancies.json");
   private static final CompletableFuture<Unit> RESOURCE_RELOAD_INITIAL_TASK = CompletableFuture.completedFuture(Unit.INSTANCE);
   public static final String UPDATE_DRIVERS_ADVICE = "Please make sure you have up-to-date drivers (see aka.ms/mcdriver for instructions).";
   private final long canary = Double.doubleToLongBits(Math.PI);
   private final Path resourcePackDirectory;
   private final CompletableFuture<ProfileResult> profileFuture;
   private final TextureManager textureManager;
   private final ShaderManager shaderManager;
   private final DataFixer fixerUpper;
   private final MonitorManager monitorManager;
   private final Window window;
   private final GpuSurface windowSurface;
   private final TextInputManager textInputManager;
   private final DeltaTracker$Timer deltaTracker = new DeltaTracker$Timer(20.0F, 0L, this::getTickTargetMillis);
   public final LevelExtractor levelExtractor;
   public final LevelRenderer levelRenderer;
   private final EntityRenderDispatcher entityRenderDispatcher;
   private final ItemModelResolver itemModelResolver;
   private final MapRenderer mapRenderer;
   public final ParticleEngine particleEngine;
   private final User user;
   public final Font font;
   public final Font fontFilterFishy;
   public final GameRenderer gameRenderer;
   public final Gui gui;
   public final Options options;
   public final DebugScreenEntryList debugEntries;
   private final HotbarManager hotbarManager;
   public final MouseHandler mouseHandler;
   public final KeyboardHandler keyboardHandler;
   private InputType lastInputType = InputType.NONE;
   public final File gameDirectory;
   private final String launchedVersion;
   private final Proxy proxy;
   private final boolean offlineDeveloperMode;
   private final LevelStorageSource levelSource;
   private final boolean demo;
   private final boolean allowsMultiplayer;
   private final boolean allowsChat;
   private final ReloadableResourceManager resourceManager;
   private final VanillaPackResources vanillaPackResources;
   private final DownloadedPackSource downloadedPackSource;
   private final PackRepository resourcePackRepository;
   private final LanguageManager languageManager;
   private final BlockColors blockColors;
   private final TracyFrameCapture tracyFrameCapture;
   private final SoundManager soundManager;
   private final MusicManager musicManager;
   private final FontManager fontManager;
   private final GpuWarnlistManager gpuWarnlistManager;
   private final PeriodicNotificationManager regionalCompliancies = new PeriodicNotificationManager(REGIONAL_COMPLIANCIES, Minecraft::countryEqualsISO3);
   private final UserApiService userApiService;
   private final CompletableFuture<UserProperties> userPropertiesFuture;
   private final SkinManager skinManager;
   private final AtlasManager atlasManager;
   private final ModelManager modelManager;
   private final MapTextureManager mapTextureManager;
   private final Tutorial tutorial;
   private final PlayerSocialManager playerSocialManager;
   private final RemoteFriendListUpdateHandler remoteFriendListUpdateHandler;
   private final BlockEntityRenderDispatcher blockEntityRenderDispatcher;
   private final ClientTelemetryManager telemetryManager;
   private final ProfileKeyPairManager profileKeyPairManager;
   private final RealmsDataFetcher realmsDataFetcher;
   private final QuickPlayLog quickPlayLog;
   private final Services services;
   private final PlayerSkinRenderCache playerSkinRenderCache;
   private final TimerQuery timerQuery;
   public MultiPlayerGameMode gameMode;
   public ClientLevel level;
   public LocalPlayer player;
   private IntegratedServer singleplayerServer;
   private Connection pendingConnection;
   private boolean isLocalServer;
   public Entity crosshairPickEntity;
   public HitResult hitResult;
   public int rightClickDelay;
   public int missTime;
   private volatile boolean pause;
   private long lastNanoTime = Util.getNanos();
   private long lastTime;
   private int frames;
   private Thread gameThread;
   private volatile boolean running;
   private static int fps;
   private long frameTimeNs;
   private final FramerateLimitTracker framerateLimitTracker;
   public boolean wireframe;
   public boolean smartCull = true;
   private long lastActiveTime = Util.getMillis();
   private CompletableFuture<Void> pendingReload;
   private int fpsPieRenderTicks;
   private final ContinuousProfiler fpsPieProfiler;
   private MetricsRecorder metricsRecorder = InactiveMetricsRecorder.INSTANCE;
   private final ResourceLoadStateTracker reloadStateTracker = new ResourceLoadStateTracker();
   private long savedCpuDuration;
   private double gpuUtilization;
   private final GameNarrator narrator;
   private ReportingContext reportingContext;
   private final DirectoryValidator directoryValidator;
   private boolean gameLoadFinished;
   private final long clientStartTimeMs;
   private long clientTickCount;
   private final PacketProcessor packetProcessor;
   private final SimpleGizmoCollector perTickGizmos = new SimpleGizmoCollector();
   private List<GizmoInstance> drainedLatestTickGizmos = new ArrayList<>();
   private boolean windowSurfaceNeedsReconfiguring = true;
   private boolean surfaceIsInvalid = true;
   private BackendCreationException backendCreationException;
   private boolean attackCancelled;
   private GuiExtensions guiExtensions;

   public Minecraft(GameConfig var1) {
      super("Client", true);
      instance = this;
      this.clientStartTimeMs = System.currentTimeMillis();
      this.gameDirectory = var1.location.gameDirectory;
      File var2 = var1.location.assetDirectory;
      this.resourcePackDirectory = var1.location.resourcePackDirectory.toPath();
      this.launchedVersion = var1.game.launchVersion;
      Path var3 = this.gameDirectory.toPath();
      this.directoryValidator = LevelStorageSource.parseValidator(var3.resolve("allowed_symlinks.txt"));
      ClientPackSource var4 = new ClientPackSource(var1.location.getExternalAssetSource(), this.directoryValidator);
      this.downloadedPackSource = new DownloadedPackSource(this, var3.resolve("downloads"), var1.user);
      FolderRepositorySource var5 = new FolderRepositorySource(
         this.resourcePackDirectory, PackType.CLIENT_RESOURCES, PackSource.DEFAULT, this.directoryValidator
      );
      this.resourcePackRepository = new PackRepository(new RepositorySource[]{var4, this.downloadedPackSource.createRepositorySource(), var5});
      this.vanillaPackResources = var4.getVanillaPack();
      this.proxy = var1.user.proxy;
      this.offlineDeveloperMode = var1.game.offlineDeveloperMode;
      YggdrasilAuthenticationService var6 = this.offlineDeveloperMode
         ? YggdrasilAuthenticationService.createOffline(this.proxy)
         : new YggdrasilAuthenticationService(this.proxy);
      this.services = Services.create(var6, this.gameDirectory);
      this.user = var1.user.user;
      this.profileFuture = this.offlineDeveloperMode
         ? CompletableFuture.completedFuture(null)
         : CompletableFuture.supplyAsync(() -> this.services.sessionService().fetchProfile(this.user.getProfileId(), true), Util.nonCriticalIoPool());
      this.userApiService = createUserApiService(var6, var1);
      this.userPropertiesFuture = CompletableFuture.supplyAsync(() -> {
         try {
            return this.userApiService.fetchProperties();
         } catch (AuthenticationException var2x) {
            LOGGER.error("Failed to fetch user properties", var2x);
            return UserApiService.OFFLINE_PROPERTIES;
         }
      }, Util.nonCriticalIoPool());
      LOGGER.info("Setting user: {}", this.user.getName());
      LOGGER.debug("(Session ID is {})", this.user.getSessionId());
      this.demo = var1.game.demo;
      this.allowsMultiplayer = !var1.game.disableMultiplayer;
      this.allowsChat = !var1.game.disableChat;
      this.singleplayerServer = null;
      KeybindResolver.setKeyResolver(KeyMapping::createNameSupplier);
      this.fixerUpper = DataFixers.getDataFixer();
      Hooks.startClient(this.gameDirectory, this);
      this.handler$znj001$fabric_registry_sync_v0$afterModInit/* $VF was: handler$znj001$fabric-registry-sync-v0$afterModInit */(null);
      this.gameThread = Thread.currentThread();
      this.options = new Options(this, this.gameDirectory);
      File var10003 = this.gameDirectory;
      DataFixer var10004 = this.fixerUpper;
      this.handler$beg000$sodium$setFullscreen(var1, null);
      this.debugEntries = new DebugScreenEntryList(var10003, var10004);
      boolean var7 = this.options.startedCleanly;
      this.options.startedCleanly = false;
      this.options.save();
      this.running = true;
      this.tutorial = new Tutorial(this, this.options);
      this.hotbarManager = new HotbarManager(var3, this.fixerUpper);
      Logger var10000 = LOGGER;
      this.handler$zeb000$fabric_data_generation_api_v1$main/* $VF was: handler$zeb000$fabric-data-generation-api-v1$main */(null);
      var10000.info("Backend library: {}", RenderSystem.getBackendDescription());
      DisplayData var8 = var1.display;
      if (this.options.overrideHeight > 0 && this.options.overrideWidth > 0) {
         var8 = var1.display.withSize(this.options.overrideWidth, this.options.overrideHeight);
      }

      if (!var7) {
         var8 = var8.withFullscreen(false);
         this.options.fullscreenVideoModeString = null;
         LOGGER.warn("Detected unexpected shutdown during last game startup: resetting fullscreen mode");
      }

      Util.setTimeSource(RenderSystem.initBackendSystem());
      this.monitorManager = new MonitorManager();
      StringBuilder var9 = new StringBuilder("No supported graphics backend was found.");
      Window var10 = null;
      GpuDevice var11 = null;
      PreferredGraphicsApi var12 = var1.game.forcedGraphicsApi;
      if (var12 != null) {
         LOGGER.warn("Graphics backend forced to {} by launch argument, in-game preferred graphics backend setting is ignored", var12.getSerializedName());
      } else if (!var7) {
         if (this.options.preferredGraphicsBackend().get() == PreferredGraphicsApi.VULKAN) {
            LOGGER.warn("Detected unexpected shutdown during last game startup: resetting preferred graphics API to Default");
            this.options.preferredGraphicsBackend().set(PreferredGraphicsApi.DEFAULT);
            this.options.save();
         } else if (this.options.preferredGraphicsBackend().get() == PreferredGraphicsApi.DEFAULT) {
            LOGGER.warn("Detected unexpected shutdown during last game startup: forcing preferred graphics API to OpenGL");
            this.options.preferredGraphicsBackend().set(PreferredGraphicsApi.OPENGL);
         }
      }

      PreferredGraphicsApi var13 = var12 == null ? (PreferredGraphicsApi)this.options.preferredGraphicsBackend().get() : var12;
      if (var13 == PreferredGraphicsApi.DEFAULT) {
         this.backendCreationException = VulkanBackend.checkBackendAvailable();
      }

      String var14 = this.createTitle();
      PreferredGraphicsApi var29 = var13;

      for (GpuBackend var18 : Li.F(var29)) {
         try {
            GLFW.glfwDefaultWindowHints();
            GLFW.glfwWindowHint(131088, GLX.glfwBool(!(Boolean)this.options.exclusiveFullscreen().get()));
            var10 = new Window(
               this, var8, this.options.fullscreenVideoModeString, (Boolean)this.options.exclusiveFullscreen().get(), var14, this.monitorManager, var18
            );
            var11 = var10.backend()
               .createDevice(
                  var10.handle(),
                  (var1x, var2x) -> this.getShaderManager().getShader(var1x, var2x),
                  new GpuDebugOptions(
                     this.options.glDebugVerbosity, SharedConstants.DEBUG_SYNCHRONOUS_GL_LOGS, var1.game.renderDebugLabels, var1.game.vulkanValidation
                  ),
                  this::loadCriticalShaders
               );
            DeviceInfo var19 = var11.getDeviceInfo();
            int var20 = var19.limits().maxTextureSizeForFormat(GpuFormat.RGBA8_UNORM);
            GLFW.glfwSetWindowSizeLimits(var10.handle(), -1, -1, var20, var20);
            RenderSystem.initRenderer(var11);
            LOGGER.info("Using graphics backend {}, using drivers: {}", var19.backendName(), var19.driverInfo());
            LOGGER.info("Using graphics device: {} ({})", var19.name(), var19.vendorName());
            LOGGER.info("Using graphics device extensions: {}", String.join(", ", var19.underlyingExtensions()));
            break;
         } catch (BackendCreationException var32) {
            LOGGER.error("Failed to create backend {}", var18.getName(), var32);
            var9.append("\n\n- Tried ").append(var18.getName()).append(": \n  ").append(var32.getMessage());
            if (this.backendCreationException == null || var32.getReason() != Reason.OPENGL_MISSING) {
               this.backendCreationException = var32;
            }

            if (var10 != null) {
               var10.close();
               var10 = null;
            }
         }
      }

      if (var10 == null) {
         String var34 = var9.toString();
         MessageBox.error(var34);
         throw new WindowInitFailed(var34);
      }

      this.window = var10;
      this.windowSurface = var11.createSurface(this.window.handle());
      this.textInputManager = new TextInputManager(this.window);
      this.window.setWindowCloseCallback(new 1(this, var1));
      GameLoadTimesEvent.INSTANCE.endStep(TelemetryProperty.LOAD_TIME_PRE_WINDOW_MS);

      try {
         this.window.setIcon(this.vanillaPackResources, SharedConstants.getCurrentVersion().stable() ? IconSet.RELEASE : IconSet.SNAPSHOT);
      } catch (IOException var31) {
         LOGGER.error("Couldn't set icon", var31);
      }

      this.mouseHandler = new MouseHandler(this);
      this.mouseHandler.setup(this.window);
      this.keyboardHandler = new KeyboardHandler(this);
      this.keyboardHandler.setup(this.window);
      this.options.applyGraphicsPreset((GraphicsPreset)this.options.graphicsPreset().get());
      this.resourceManager = new ReloadableResourceManager(PackType.CLIENT_RESOURCES);
      this.resourcePackRepository.reload();
      this.options.loadSelectedResourcePacks(this.resourcePackRepository);
      this.languageManager = new LanguageManager(this.options.languageCode, var1x -> {
         if (this.player != null) {
            this.player.connection.updateSearchTrees();
         }
      });
      this.resourceManager.registerReloadListener(this.languageManager);
      this.textureManager = new TextureManager(this.resourceManager);
      this.resourceManager.registerReloadListener(this.textureManager);
      this.shaderManager = new ShaderManager(this.textureManager, this::triggerResourcePackRecovery);
      this.resourceManager.registerReloadListener(this.shaderManager);
      SkinTextureDownloader var33 = new SkinTextureDownloader(this.proxy, this.textureManager, this);
      this.skinManager = new SkinManager(var2.toPath().resolve("skins"), this.services, var33, this);
      this.levelSource = new LevelStorageSource(var3.resolve("saves"), var3.resolve("backups"), this.directoryValidator, this.fixerUpper);
      this.musicManager = new MusicManager(this);
      this.soundManager = new SoundManager(this.options);
      this.resourceManager.registerReloadListener(this.soundManager);
      this.atlasManager = new AtlasManager(this.textureManager, (Integer)this.options.mipmapLevels().get());
      this.resourceManager.registerReloadListener(this.atlasManager);
      LocalPlayerResolver var35 = new LocalPlayerResolver(this, this.services.profileResolver());
      this.playerSkinRenderCache = new PlayerSkinRenderCache(this.textureManager, this.skinManager, var35);
      ClientMannequin.registerOverrides(this.playerSkinRenderCache);
      this.fontManager = new FontManager(this.textureManager, this.atlasManager, this.playerSkinRenderCache);
      this.font = this.fontManager.createFont();
      this.fontFilterFishy = this.fontManager.createFontFilterFishy();
      this.resourceManager.registerReloadListener(this.fontManager);
      this.updateFontOptions();
      this.resourceManager.registerReloadListener(new GrassColorReloadListener());
      this.resourceManager.registerReloadListener(new FoliageColorReloadListener());
      this.resourceManager.registerReloadListener(new DryFoliageColorReloadListener());
      this.window.setErrorSection("Startup");
      RenderSystem.setupDefaultState();
      this.window.setErrorSection("Post startup");
      this.blockColors = BlockColors.createDefault();
      this.modelManager = new ModelManager(this.blockColors, this.atlasManager, this.playerSkinRenderCache);
      this.resourceManager.registerReloadListener(this.modelManager);
      EquipmentAssetManager var36 = new EquipmentAssetManager();
      this.resourceManager.registerReloadListener(var36);
      BlockModelResolver var37 = new BlockModelResolver(this.modelManager);
      this.itemModelResolver = new ItemModelResolver(this.modelManager);
      this.mapTextureManager = new MapTextureManager(this.textureManager);
      this.mapRenderer = new MapRenderer(this.atlasManager, this.mapTextureManager);
      FriendsService var38 = var6.createFriendsService(this.user.getAccessToken());
      this.remoteFriendListUpdateHandler = new RemoteFriendListUpdateHandler(var38, this);
      this.playerSocialManager = new PlayerSocialManager(this, this.userApiService, var38, this.remoteFriendListUpdateHandler);
      if (this.playerSocialManager.isFriendListEnabled()) {
         this.remoteFriendListUpdateHandler.start();
      }

      this.entityRenderDispatcher = new EntityRenderDispatcher(
         this,
         this.textureManager,
         var37,
         this.itemModelResolver,
         this.mapRenderer,
         this.atlasManager,
         this.font,
         this.options,
         this.modelManager.entityModels(),
         var36,
         this.playerSkinRenderCache
      );
      this.resourceManager.registerReloadListener(this.entityRenderDispatcher);
      this.blockEntityRenderDispatcher = new BlockEntityRenderDispatcher(
         this.font, this.modelManager.entityModels(), var37, this.itemModelResolver, this.entityRenderDispatcher, this.atlasManager, this.playerSkinRenderCache
      );
      this.resourceManager.registerReloadListener(this.blockEntityRenderDispatcher);
      ParticleResources var39 = new ParticleResources();
      this.resourceManager.registerReloadListener(var39);
      this.particleEngine = new ParticleEngine(this.level, var39);
      var39.onReload(this.particleEngine::clearParticles);
      this.gameRenderer = new GameRenderer(this, this.entityRenderDispatcher.getItemInHandRenderer(), this.modelManager);
      WindowRenderState var21 = this.gameRenderer.gameRenderState().windowRenderState;
      var21.width = this.window.getWidth();
      var21.height = this.window.getHeight();
      this.levelRenderer = new LevelRenderer(
         this.entityRenderDispatcher,
         this.blockEntityRenderDispatcher,
         this.modelManager,
         this.textureManager,
         this.atlasManager,
         this.shaderManager,
         this.gameRenderer,
         this.window.getWidth(),
         this.window.getHeight()
      );
      this.levelExtractor = new LevelExtractor(this, this.gameRenderer.gameRenderState().levelRenderState, this.levelRenderer);
      this.resourceManager.registerReloadListener(this.levelExtractor);
      this.resourceManager.registerReloadListener(this.levelRenderer.cloudRenderer());
      this.gpuWarnlistManager = new GpuWarnlistManager();
      this.resourceManager.registerReloadListener(this.gpuWarnlistManager);
      this.resourceManager.registerReloadListener(this.regionalCompliancies);
      this.gui = new Gui(this, new Hud(this), this.gameRenderer.gameRenderState().guiRenderState);
      this.gui.registerReloadListeners(this.resourceManager);
      RealmsClient var22 = RealmsClient.getOrCreate(this);
      this.realmsDataFetcher = new RealmsDataFetcher(var22);
      RenderSystem.setErrorCallback(this::onFullscreenError);
      RenderTarget var23 = this.gameRenderer.mainRenderTarget();
      if (var23.width != this.window.getWidth() || var23.height != this.window.getHeight()) {
         StringBuilder var24 = new StringBuilder(
            "Recovering from unsupported resolution ("
               + this.window.getWidth()
               + "x"
               + this.window.getHeight()
               + ").\nPlease make sure you have up-to-date drivers (see aka.ms/mcdriver for instructions)."
         );

         try {
            List var25 = var11.getLastDebugMessages();
            if (!var25.isEmpty()) {
               var24.append("\n\nReported GL debug messages:\n").append(String.join("\n", var25));
            }
         } catch (Throwable var30) {
         }

         this.window.setWindowed(var23.width, var23.height);
         MessageBox.error(var24.toString());
      } else if ((Boolean)this.options.fullscreen().get() && !this.window.isFullscreen()) {
         if (var7) {
            this.window.toggleFullScreen();
            this.options.fullscreen().set(this.window.isFullscreen());
         } else {
            this.options.fullscreen().set(false);
         }
      }

      this.window.updateRawMouseInput((Boolean)this.options.rawMouseInput().get());
      this.window.setAllowCursorChanges((Boolean)this.options.allowCursorChanges().get());
      this.window.setDefaultErrorCallback();
      GLFW.glfwShowWindow(var10.handle());
      this.resizeGui();
      this.loadCriticalShaders();
      new b(false);
      mR.l();
      this.telemetryManager = new ClientTelemetryManager(this, this.userApiService, this.user);
      this.profileKeyPairManager = this.offlineDeveloperMode
         ? ProfileKeyPairManager.EMPTY_KEY_MANAGER
         : ProfileKeyPairManager.create(this.userApiService, this.user, var3);
      this.narrator = new GameNarrator(this);
      this.narrator.checkStatus(this.options.narrator().get() != NarratorStatus.OFF);
      this.reportingContext = ReportingContext.create(ReportEnvironment.local(), this.userApiService);
      TitleScreen.registerTextures(this.textureManager);
      TextureManager var27 = this.textureManager;
      this.wrapOperation$beg000$sodium$registerSodiumIcon(var27, var0 -> {
         WrapOperationRuntime.checkArgumentCount(var0, 1, "[net.minecraft.client.renderer.texture.TextureManager]");
         LoadingOverlay.registerTextures((TextureManager)var0[0]);
         return (Void)null;
      });
      this.gameRenderer.registerPanoramaTextures(this.textureManager);
      this.timerQuery = new TimerQuery();
      this.gui.setScreen(new GenericMessageScreen(Component.translatable("gui.loadingMinecraft")));
      List var40 = this.resourcePackRepository.openAllSelected();
      this.reloadStateTracker.startReload(ReloadReason.INITIAL, var40);
      ReloadInstance var41 = this.resourceManager.createReload(Util.backgroundExecutor().forName("resourceLoad"), this, RESOURCE_RELOAD_INITIAL_TASK, var40);
      GameLoadTimesEvent.INSTANCE.beginStep(TelemetryProperty.LOAD_TIME_LOADING_OVERLAY_MS);
      GameLoadCookie var26 = new GameLoadCookie(var22, var1.quickPlay);
      this.gui.setOverlay(new LoadingOverlay(this, var41, var2x -> Util.ifElse(var2x, var2xx -> this.rollbackResourcePacks(var2xx, var26), () -> {
         if (SharedConstants.IS_RUNNING_IN_IDE) {
            this.selfTest();
         }

         this.reloadStateTracker.finishReload();
         this.onResourceLoadFinished(var26);
      }), false));
      this.quickPlayLog = QuickPlayLog.of(var1.quickPlay.logPath());
      this.framerateLimitTracker = new FramerateLimitTracker(this.options, this);
      this.fpsPieProfiler = new ContinuousProfiler(Util.timeSource(), () -> this.fpsPieRenderTicks, this.framerateLimitTracker::isHeavilyThrottled);
      if (TracyClient.isAvailable() && var1.game.captureTracyImages) {
         this.tracyFrameCapture = new TracyFrameCapture();
      } else {
         this.tracyFrameCapture = null;
      }

      this.packetProcessor = new PacketProcessor(this.gameThread);
      this.telemetryManager.getOutsideSessionSender().send(TelemetryEventType.GRAPHICS_CAPABILITIES, var1x -> {
         var1x.putIfNotNull(TelemetryProperty.BACKEND_NAME, RenderSystem.getDevice().getDeviceInfo().backendName());
         if (this.backendCreationException != null) {
            var1x.put(TelemetryProperty.BACKEND_FAILURE_MESSAGE, this.backendCreationException.getMessage());
            var1x.put(TelemetryProperty.BACKEND_FAILURE_REASON, this.backendCreationException.getReason().displayName());
            var1x.put(TelemetryProperty.BACKEND_FAILURE_MISSING_CAPABILITIES, String.join(",", this.backendCreationException.getMissingCapabilities()));
         } else {
            var1x.put(TelemetryProperty.BACKEND_FAILURE_MESSAGE, "");
            var1x.put(TelemetryProperty.BACKEND_FAILURE_REASON, "");
            var1x.put(TelemetryProperty.BACKEND_FAILURE_MISSING_CAPABILITIES, "");
         }
      });
      this.handler$bdc001$fabric_screen_api_v1$onInit/* $VF was: handler$bdc001$fabric-screen-api-v1$onInit */(null);
   }

   public void run() {
      this.gameThread = Thread.currentThread();
      this.handler$zil000$fabric_lifecycle_events_v1$onStart/* $VF was: handler$zil000$fabric-lifecycle-events-v1$onStart */(null);
      if (Runtime.getRuntime().availableProcessors() > 4) {
         this.gameThread.setPriority(10);
      }

      DiscontinuousFrame var1 = TracyClient.createDiscontinuousFrame("Client Tick");

      try {
         boolean var2 = false;

         while (this.running) {
            try {
               SingleTickProfiler var3 = SingleTickProfiler.createTickProfiler("Renderer");
               boolean var4 = this.getDebugOverlay().showProfilerChart();
               Scope var5 = Profiler.use(this.constructProfiler(var4, var3));

               try {
                  this.metricsRecorder.startTick();
                  var1.start();
                  RenderSystem.pollEvents();
                  this.runTick(!var2);
                  var1.end();
                  this.metricsRecorder.endTick();
               } catch (Throwable var9) {
                  if (var5 != null) {
                     try {
                        var5.close();
                     } catch (Throwable var8) {
                        var9.addSuppressed(var8);
                     }
                  }

                  throw var9;
               }

               if (var5 != null) {
                  var5.close();
               }

               this.finishProfilers(var4, var3);
            } catch (OutOfMemoryError var10) {
               if (var2) {
                  throw var10;
               }

               this.emergencySave();
               this.gui.setScreen(new OutOfMemoryScreen());
               System.gc();
               LOGGER.error(LogUtils.FATAL_MARKER, "Out of memory", var10);
               var2 = true;
            }
         }
      } catch (ReportedException var11) {
         LOGGER.error(LogUtils.FATAL_MARKER, "Reported exception thrown!", var11);
         this.emergencySaveAndCrash(var11.getReport());
      } catch (Throwable var12) {
         LOGGER.error(LogUtils.FATAL_MARKER, "Unreported exception thrown!", var12);
         this.emergencySaveAndCrash(new CrashReport("Unexpected error", var12));
      }
   }

   public static Minecraft getInstance() {
      return instance;
   }

   public void stop() {
      this.running = false;
   }

   public void close() {
      Util.shutdownTimeSource();

      try {
         this.remoteFriendListUpdateHandler.close();
         this.timerQuery.close();
         this.telemetryManager.close();
         this.regionalCompliancies.close();
         this.atlasManager.close();
         this.fontManager.close();
         this.gameRenderer.close();
         this.shaderManager.close();
         this.levelRenderer.close();
         this.soundManager.destroy();
         this.mapTextureManager.close();
         this.textureManager.close();
         this.resourceManager.close();
         if (this.tracyFrameCapture != null) {
            this.tracyFrameCapture.close();
         }

         this.narrator.destroy();
         FreeTypeUtil.destroy();
         Util.shutdownExecutors();
         this.windowSurface.close();
         new b(false);
         C0l.i();
         RenderSystem.shutdownRenderer();
      } catch (Throwable var6) {
         LOGGER.error("Shutdown failure!", var6);
         throw var6;
      } finally {
         this.window.close();
         this.monitorManager.close();
         GLFW.glfwTerminate();
      }
   }

   private void pick(float var1) {
      b var5 = new b(true);
      Jf var6 = new Jf(var1);
      var6.R();
      if (var6.w()) {
         var5.c(true);
      }

      if (!var5.a()) {
         Entity var2 = this.getCameraEntity();
         if (var2 != null) {
            if (this.level != null && this.player != null) {
               Profiler.get().push("pick");
               this.hitResult = this.player.raycastHitResult(var1, var2);
               this.crosshairPickEntity = this.hitResult instanceof EntityHitResult var3 ? var3.getEntity() : null;
               Profiler.get().pop();
            }
         }
      }
   }

   public Services services() {
      return this.services;
   }

   public ClientPacketListener getConnection() {
      return this.player == null ? null : this.player.connection;
   }

   private static void unmap() throws RemapException {
      for (Identifier var1 : BuiltInRegistries.REGISTRY.keySet()) {
         Registry var2 = (Registry)BuiltInRegistries.REGISTRY.getValue(var1);
         if (var2 instanceof RemappableRegistry) {
            ((RemappableRegistry)var2).unmap();
         }
      }
   }

   public void tick() {
      new b(false);
      aD.V();
      D6.d();
      new Y5().R();
      this.handler$zil000$fabric_lifecycle_events_v1$onStartTick/* $VF was: handler$zil000$fabric-lifecycle-events-v1$onStartTick */(null);
      this.clientTickCount++;
      if (this.level != null && !this.pause) {
         this.level.tickRateManager().tick();
      }

      if (this.rightClickDelay > 0) {
         this.rightClickDelay--;
      }

      ProfilerFiller var1 = Profiler.get();
      var1.push("gameMode");
      if (!this.pause && this.level != null) {
         this.gameMode.tick();
      }

      var1.pop();
      this.pick(1.0F);
      new b(false);
      new Ye().R();
      this.tutorial.onLookAt(this.level, this.hitResult);
      var1.push("gui");
      this.textInputManager.tick();
      this.gui.tick();
      if (this.gui.screen() != null) {
         this.missTime = 10000;
      }

      if (this.gui.overlay() == null && this.gui.screen() == null) {
         var1.popPush("Keybindings");
         this.handleKeybinds();
         if (this.missTime > 0) {
            this.missTime--;
         }
      }

      if (this.level != null) {
         if (!this.pause) {
            var1.popPush("gameRenderer");
            this.gameRenderer.tick();
            var1.popPush("entities");
            this.level.tickEntities();
            var1.popPush("blockEntities");
            this.level.tickBlockEntities();
         }
      } else if (this.gameRenderer.currentPostEffect() != null) {
         this.gameRenderer.clearPostEffect();
      }

      this.musicManager.tick();
      this.soundManager.tick(this.pause);
      if (this.level != null) {
         if (!this.pause) {
            var1.popPush("level");
            if (!this.options.joinedFirstServer && this.isMultiplayerServer()) {
               this.gui.addSocialInteractionsToast();
               this.options.joinedFirstServer = true;
               this.options.save();
            }

            this.tutorial.tick();

            try {
               this.level.tick(() -> true);
            } catch (Throwable var8) {
               CrashReport var3 = CrashReport.forThrowable(var8, "Exception in world tick");
               if (this.level == null) {
                  CrashReportCategory var4 = var3.addCategory("Affected level");
                  var4.setDetail("Problem", "Level is null!");
               } else {
                  this.level.fillReportDetails(var3);
               }

               throw new ReportedException(var3);
            }
         }

         var1.popPush("animateTick");
         if (!this.pause && this.isLevelRunningNormally()) {
            this.level.animateTick(this.player.getBlockX(), this.player.getBlockY(), this.player.getBlockZ());
         }

         var1.popPush("particles");
         if (!this.pause && this.isLevelRunningNormally()) {
            this.particleEngine.tick();
         }

         ClientPacketListener var2 = this.getConnection();
         if (var2 != null && !this.pause) {
            var2.send(ServerboundClientTickEndPacket.INSTANCE);
         }
      } else if (this.pendingConnection != null) {
         var1.popPush("pendingConnection");
         this.pendingConnection.tick();
      }

      var1.popPush("keyboard");
      this.keyboardHandler.tick();
      var1.pop();
      this.handler$zil000$fabric_lifecycle_events_v1$onEndTick/* $VF was: handler$zil000$fabric-lifecycle-events-v1$onEndTick */(null);
      b var5 = new b(false);
      new Yw().R();
      if (!var5.a()) {
         ;
      }
   }

   public void setLevel(ClientLevel var1) {
      this.level = var1;
      this.updateLevelInEngines(var1);
   }

   public boolean isRunning() {
      return this.running;
   }

   public final boolean isDemo() {
      return this.demo;
   }

   public Proxy getProxy() {
      return this.proxy;
   }

   public static String getLauncherBrand() {
      return System.getProperty("minecraft.launcher.brand");
   }

   public static void fillReport(Minecraft var0, LanguageManager var1, String var2, Options var3, CrashReport var4) {
      SystemReport var5 = var4.getSystemReport();
      fillSystemReport(var5, var0, var1, var2, var3);
   }

   public CrashReport fillReport(CrashReport var1) {
      SystemReport var2 = var1.getSystemReport();

      try {
         fillSystemReport(var2, this, this.languageManager, this.launchedVersion, this.options);
         this.fillUptime(var1.addCategory("Uptime"));
         if (this.level != null) {
            this.level.fillReportDetails(var1);
         }

         if (this.singleplayerServer != null) {
            this.singleplayerServer.fillSystemReport(var2);
         }

         this.reloadStateTracker.fillCrashReport(var1);
      } catch (Throwable var4) {
         LOGGER.error("Failed to collect details", var4);
      }

      return var1;
   }

   public static void crash(Minecraft var0, File var1, CrashReport var2, int var3) {
      int var4 = saveReportAndShutdownSoundManager(var0, var1, var2, var3);
      System.exit(var4);
   }

   public void exitWorldAndClose() {
      try {
         LOGGER.info("Stopping!");
         this.handler$zil000$fabric_lifecycle_events_v1$onStopping/* $VF was: handler$zil000$fabric-lifecycle-events-v1$onStopping */(null);
         if (this.level != null) {
            this.level.disconnect(ClientLevel.DEFAULT_QUIT_MESSAGE);
         }

         this.disconnectWithProgressScreen();
         if (this.gui.screen() != null) {
            this.gui.screen().removed();
            this.handler$bdc000$fabric_screen_api_v1$onScreenRemoveBecauseStopping/* $VF was: handler$bdc000$fabric-screen-api-v1$onScreenRemoveBecauseStopping */(
               null
            );
         }
      } finally {
         this.close();
      }
   }

   public DataFixer getFixerUpper() {
      return this.fixerUpper;
   }

   private void handler$zfp000$fabric_events_interaction_v0$injectHandleInputEventsForPreAttackCallback/* $VF was: handler$zfp000$fabric-events-interaction-v0$injectHandleInputEventsForPreAttackCallback */(
      CallbackInfo var1
   ) {
      int var2 = this.options.keyAttack.fabric_getTimesPressed();
      if (!this.options.keyAttack.isDown() && var2 == 0) {
         this.attackCancelled = false;
      } else {
         this.attackCancelled = ((ClientPreAttackCallback)ClientPreAttackCallback.EVENT.invoker()).onClientPlayerPreAttack(this, this.player, var2);
      }
   }

   private void handler$zfp000$fabric_events_interaction_v0$injectHandleBlockBreakingForCancelling/* $VF was: handler$zfp000$fabric-events-interaction-v0$injectHandleBlockBreakingForCancelling */(
      boolean var1, CallbackInfo var2
   ) {
      if (this.attackCancelled) {
         if (this.gameMode != null) {
            this.gameMode.stopDestroyBlock();
         }

         var2.cancel();
      }
   }

   public User getUser() {
      return this.user;
   }

   public void disconnect(Screen var1, boolean var2) {
      this.disconnect(var1, var2, true);
   }

   public void disconnect(Screen var1, boolean var2, boolean var3) {
      ClientPacketListener var4 = this.getConnection();
      if (var4 != null) {
         this.dropAllTasks();
         var4.close();
         if (!var2) {
            this.clearDownloadedResourcePacks();
         }
      }

      this.playerSocialManager.stopOnlineMode();
      if (this.metricsRecorder.isRecording()) {
         this.debugClientMetricsCancel();
      }

      IntegratedServer var5 = this.singleplayerServer;
      this.singleplayerServer = null;
      this.gameRenderer.resetData();
      this.gameMode = null;
      this.narrator.clear();
      this.gui.setClientLevelTeardownInProgress(true);

      try {
         if (this.level != null) {
            this.gui.hud.onDisconnected();
         }

         this.level = null;
         if (var5 != null) {
            var5.halt(false);
            this.gui.setScreen(new GenericMessageScreen(Gui.SAVING_LEVEL));
            ProfilerFiller var6 = Profiler.get();
            var6.push("waitForServer");

            while (!var5.isShutdown()) {
               this.renderFrame(false);
            }

            var6.pop();
         }

         this.setScreenAndShow(var1);
         this.isLocalServer = false;
         this.updateLevelInEngines(null, var3);
         this.player = null;
      } finally {
         this.gui.setClientLevelTeardownInProgress(false);
      }

      this.handler$znj000$fabric_registry_sync_v0$disconnectAfter/* $VF was: handler$znj000$fabric-registry-sync-v0$disconnectAfter */(var1, var2, var3, null);
   }

   public boolean isBlocked(UUID var1) {
      return !this.isLocalOrUnknownPlayer(var1) && this.playerSocialManager.shouldHideMessageFrom(var1);
   }

   public boolean isTextFilteringEnabled() {
      return this.userProperties().flag(UserFlag.PROFANITY_FILTER_ENABLED);
   }

   public float getMusicVolume() {
      return this.gui.screen() != null && this.gui.screen().getBackgroundMusic() != null
         ? 1.0F
         : (Float)this.gameRenderer.mainCamera().attributeProbe().getValue(EnvironmentAttributes.MUSIC_VOLUME, 1.0F);
   }

   public FramerateLimitTracker getFramerateLimitTracker() {
      return this.framerateLimitTracker;
   }

   public SoundManager getSoundManager() {
      return this.soundManager;
   }

   public EntityRenderDispatcher getEntityRenderDispatcher() {
      return this.entityRenderDispatcher;
   }

   public boolean shouldEntityAppearGlowing(Entity var1) {
      b var2 = new b(true);
      var1 = var1;
      if (NW.K()) {
         var2.d(false);
      }

      return var2.a()
         ? (Boolean)var2.b()
         : var1.isCurrentlyGlowing()
            || this.player != null && this.player.isSpectator() && this.options.keySpectatorOutlines.isDown() && var1.is(EntityTypes.PLAYER);
   }

   public LanguageManager getLanguageManager() {
      return this.languageManager;
   }

   public boolean isWindowActive() {
      return this.window.isFocused();
   }

   public BlockColors getBlockColors() {
      return this.blockColors;
   }

   public MapRenderer getMapRenderer() {
      return this.mapRenderer;
   }

   public DeltaTracker getDeltaTracker() {
      return this.deltaTracker;
   }

   public void updateMaxMipLevel(int var1) {
      this.atlasManager.updateMaxMipLevel(var1);
   }

   public void prepareForMultiplayer() {
      this.playerSocialManager.startOnlineMode();
      this.getProfileKeyPairManager().prepareKeyPair();
   }

   public Component grabPanoramixScreenshot(File var1) {
      byte var2 = 4;
      short var3 = 4096;
      short var4 = 4096;
      int var5 = this.window.getWidth();
      int var6 = this.window.getHeight();
      RenderTarget var7 = this.gameRenderer.mainRenderTarget();
      float var8 = this.player.getXRot();
      float var9 = this.player.getYRot();
      float var10 = this.player.xRotO;
      float var11 = this.player.yRotO;
      this.gameRenderer.setRenderBlockOutline(false);
      Camera var12 = this.gameRenderer.mainCamera();

      try {
         var12.enablePanoramicMode();
         this.window.setWidth(4096);
         this.window.setHeight(4096);
         var7.resize(4096, 4096);

         for (int var13 = 0; var13 < 6; var13++) {
            switch (var13) {
               case 0:
                  this.player.setYRot(var9);
                  this.player.setXRot(0.0F);
                  break;
               case 1:
                  this.player.setYRot((var9 + 90.0F) % 360.0F);
                  this.player.setXRot(0.0F);
                  break;
               case 2:
                  this.player.setYRot((var9 + 180.0F) % 360.0F);
                  this.player.setXRot(0.0F);
                  break;
               case 3:
                  this.player.setYRot((var9 - 90.0F) % 360.0F);
                  this.player.setXRot(0.0F);
                  break;
               case 4:
                  this.player.setYRot(var9);
                  this.player.setXRot(-90.0F);
                  break;
               case 5:
               default:
                  this.player.setYRot(var9);
                  this.player.setXRot(90.0F);
            }

            this.player.yRotO = this.player.getYRot();
            this.player.xRotO = this.player.getXRot();
            this.gameRenderer.update(DeltaTracker.ONE);
            this.gameRenderer.extract(DeltaTracker.ONE, true);
            this.gameRenderer.renderLevel(DeltaTracker.ONE);

            try {
               Thread.sleep(10L);
            } catch (InterruptedException var19) {
            }

            Screenshot.grab(var1, "panorama_" + var13 + ".png", var7, 4, var0 -> {});
         }

         MutableComponent var22 = Component.literal(var1.getName())
            .withStyle(ChatFormatting.UNDERLINE)
            .withStyle(var1x -> var1x.withClickEvent(new OpenFile(var1.getAbsoluteFile())));
         return Component.translatable("screenshot.success", new Object[]{var22});
      } catch (Exception var20) {
         LOGGER.error("Couldn't save image", var20);
         return Component.translatable("screenshot.failure", new Object[]{var20.getMessage()});
      } finally {
         this.player.setXRot(var8);
         this.player.setYRot(var9);
         this.player.xRotO = var10;
         this.player.yRotO = var11;
         this.gameRenderer.setRenderBlockOutline(true);
         this.window.setWidth(var5);
         this.window.setHeight(var6);
         var7.resize(var5, var6);
         var12.disablePanoramicMode();
      }
   }

   public Music getSituationalMusic() {
      Music var1 = (Music)Optionull.map(this.gui.screen(), Screen::getBackgroundMusic);
      if (var1 != null) {
         return var1;
      }

      Camera var2 = this.gameRenderer.mainCamera();
      if (this.player != null) {
         Level var3 = this.player.level();
         if (var3.dimension() == Level.END && this.gui.hud.getBossOverlay().shouldPlayMusic()) {
            return Musics.END_BOSS;
         }

         BackgroundMusic var4 = (BackgroundMusic)var2.attributeProbe().getValue(EnvironmentAttributes.BACKGROUND_MUSIC, 1.0F);
         boolean var5 = this.player.getAbilities().instabuild && this.player.getAbilities().mayfly;
         boolean var6 = this.player.isUnderWater();
         return (Music)var4.select(var5, var6).orElse(null);
      } else {
         return Musics.MENU;
      }
   }

   public DownloadedPackSource getDownloadedPackSource() {
      return this.downloadedPackSource;
   }

   public EntityModelSet getEntityModels() {
      return (EntityModelSet)this.modelManager.entityModels().get();
   }

   public ReportingContext getReportingContext() {
      return this.reportingContext;
   }

   public Path getResourcePackDirectory() {
      return this.resourcePackDirectory;
   }

   public void showDebugChat(Component var1) {
      this.gui.hud.getChat().addClientSystemMessage(var1);
      this.getNarrator().saySystemQueued(var1);
   }

   public boolean showOnlyReducedInfo() {
      return this.player != null && this.player.isReducedDebugInfo() || (Boolean)this.options.reducedDebugInfo().get();
   }

   public AtlasManager getAtlasManager() {
      return this.atlasManager;
   }

   public void onTextInputFocusChange(GuiEventListener var1, boolean var2) {
      this.textInputManager.onTextInputFocusChange(var2);
      if (this.gui.screen() != null) {
         if (var2) {
            this.keyboardHandler.resubmitLastPreeditEvent(var1);
         } else {
            KeyboardHandler.submitPreeditEvent(var1, null);
         }
      }
   }

   public void setLastInputType(InputType var1) {
      this.lastInputType = var1;
   }

   public Thread getRunningThread() {
      return this.gameThread;
   }

   public Tutorial getTutorial() {
      return this.tutorial;
   }

   public SkinManager getSkinManager() {
      return this.skinManager;
   }

   public MapTextureManager getMapTextureManager() {
      return this.mapTextureManager;
   }

   public ItemModelResolver getItemModelResolver() {
      return this.itemModelResolver;
   }

   public boolean canInterruptScreen() {
      return this.gui.canInterruptScreen();
   }

   public Collection<GizmoInstance> getPerTickGizmos() {
      return this.drainedLatestTickGizmos;
   }

   public HotbarManager getHotbarManager() {
      return this.hotbarManager;
   }

   public InputType getLastInputType() {
      return this.lastInputType;
   }

   public GameNarrator getNarrator() {
      return this.narrator;
   }

   public IntegratedServer getSingleplayerServer() {
      return this.singleplayerServer;
   }

   private void onFullscreenError(int var1, long var2) {
      this.options.enableVsync().set(false);
      this.options.save();
   }

   public GpuSurface windowSurface() {
      return this.windowSurface;
   }

   public TextInputManager textInputManager() {
      return this.textInputManager;
   }

   public boolean allowsMultiplayer() {
      return this.allowsMultiplayer && this.userProperties().flag(UserFlag.SERVERS_ALLOWED) && this.multiplayerBan() == null && !this.isNameBanned();
   }

   private String createTitle() {
      StringBuilder var1 = new StringBuilder("Minecraft");
      if (checkModStatus().shouldReportAsModified()) {
         var1.append("*");
      }

      var1.append(" ");
      var1.append(SharedConstants.getCurrentVersion().name());
      ClientPacketListener var2 = this.getConnection();
      if (var2 != null && var2.getConnection().isConnected()) {
         var1.append(" - ");
         ServerData var3 = this.getCurrentServer();
         if (this.singleplayerServer != null && !this.singleplayerServer.isPublished()) {
            var1.append(I18n.get("title.singleplayer", new Object[0]));
         } else if (var3 != null && var3.isRealm()) {
            var1.append(I18n.get("title.multiplayer.realms", new Object[0]));
         } else if (this.singleplayerServer == null && (var3 == null || !var3.isLan())) {
            var1.append(I18n.get("title.multiplayer.other", new Object[0]));
         } else {
            var1.append(I18n.get("title.multiplayer.lan", new Object[0]));
         }
      }

      return var1.toString();
   }

   private void loadCriticalShaders() {
      this.gameRenderer.preloadUiShader(this.vanillaPackResources.asProvider());
   }

   private float getTickTargetMillis(float var1) {
      if (this.level != null) {
         TickRateManager var2 = this.level.tickRateManager();
         if (var2.runsNormally()) {
            return Math.max(var1, var2.millisecondsPerTick());
         }
      }

      return var1;
   }

   public DirectoryValidator directoryValidator() {
      return this.directoryValidator;
   }

   private static boolean countryEqualsISO3(Object var0) {
      try {
         return Locale.getDefault().getISO3Country().equals(var0);
      } catch (MissingResourceException var2) {
         return false;
      }
   }

   private static UserApiService createUserApiService(YggdrasilAuthenticationService var0, GameConfig var1) {
      return var1.game.offlineDeveloperMode ? UserApiService.OFFLINE : var0.createUserApiService(var1.user.user.getAccessToken());
   }

   public QuickPlayLog quickPlayLog() {
      return this.quickPlayLog;
   }

   public RealmsDataFetcher realmsDataFetcher() {
      return this.realmsDataFetcher;
   }

   public PacketProcessor packetProcessor() {
      return this.packetProcessor;
   }

   public boolean hasControlDown() {
      Window var1 = this.getWindow();
      return InputConstants.isKeyDown(var1, 341) || InputConstants.isKeyDown(var1, 345);
   }

   private void onResourceLoadFinished(GameLoadCookie var1) {
      if (!this.gameLoadFinished) {
         this.gameLoadFinished = true;
         this.onGameLoadFinished(var1);
      }
   }

   private void onGameLoadFinished(GameLoadCookie var1) {
      this.handler$beg000$sodium$postInit(var1, null);
      Runnable var2 = this.gui.buildInitialScreens(var1);
      GameLoadTimesEvent.INSTANCE.endStep(TelemetryProperty.LOAD_TIME_LOADING_OVERLAY_MS);
      GameLoadTimesEvent.INSTANCE.endStep(TelemetryProperty.LOAD_TIME_TOTAL_TIME_MS);
      GameLoadTimesEvent.INSTANCE.send(this.telemetryManager.getOutsideSessionSender());
      var2.run();
      this.options.startedCleanly = true;
      this.options.save();
   }

   void updateFontOptions() {
      this.fontManager.updateOptions(this.options);
   }

   public void clearResourcePacksOnError(Throwable var1, Component var2, GameLoadCookie var3) {
      LOGGER.info("Caught error loading resourcepacks, removing all selected resourcepacks", var1);
      this.reloadStateTracker.startRecovery(var1);
      this.downloadedPackSource.onRecovery();
      this.resourcePackRepository.setSelected(Collections.emptyList());
      this.options.resourcePacks.clear();
      this.options.incompatibleResourcePacks.clear();
      this.options.save();
      this.reloadResourcePacks(true, var3).thenRunAsync(() -> this.addResourcePackLoadFailToast(var2), this);
   }

   private void rollbackResourcePacks(Throwable var1, GameLoadCookie var2) {
      if (this.resourcePackRepository.getSelectedIds().size() > 1) {
         this.clearResourcePacksOnError(var1, null, var2);
      } else {
         Util.throwAsRuntime(var1);
      }
   }

   private void abortResourcePackRecovery() {
      this.gui.setOverlay(null);
      if (this.level != null) {
         this.level.disconnect(ClientLevel.DEFAULT_QUIT_MESSAGE);
         this.disconnectWithProgressScreen();
      }

      this.gui.setScreen(new TitleScreen());
      this.addResourcePackLoadFailToast(null);
   }

   public String getLaunchedVersion() {
      return this.launchedVersion;
   }

   public LevelStorageSource getLevelSource() {
      return this.levelSource;
   }

   public ServerData getCurrentServer() {
      return (ServerData)Optionull.map(this.getConnection(), ClientPacketListener::getServerData);
   }

   private void finishProfilers(boolean var1, SingleTickProfiler var2) {
      if (var2 != null) {
         var2.endTick();
      }

      ProfilerPieChart var3 = this.getDebugOverlay().getProfilerPieChart();
      if (var1) {
         var3.setPieChartResults(this.fpsPieProfiler.getResults());
      } else {
         var3.setPieChartResults(null);
      }
   }

   private void emergencySave() {
      MemoryReserve.release();

      try {
         if (this.isLocalServer && this.singleplayerServer != null) {
            this.singleplayerServer.halt(true);
         }

         this.disconnectWithSavingScreen();
      } catch (Throwable var2) {
      }

      System.gc();
   }

   public static ModCheck checkModStatus() {
      return ModCheck.identify("vanilla", ClientBrandRetriever::getClientModName, "Client", Minecraft.class);
   }

   public boolean isEnforceUnicode() {
      return (Boolean)this.options.forceUnicodeFont().get();
   }

   public ModelManager getModelManager() {
      return this.modelManager;
   }

   public void updateTitle() {
      this.window.setTitle(this.createTitle());
   }

   public boolean isOfflineDeveloperMode() {
      return this.offlineDeveloperMode;
   }

   public void emergencySaveAndCrash(CrashReport var1) {
      MemoryReserve.release();
      CrashReport var2 = this.fillReport(var1);
      int var3 = saveReportAndShutdownSoundManager(this, this.gameDirectory, var2, -1);
      this.emergencySave();
      System.exit(var3);
   }

   public DebugScreenOverlay getDebugOverlay() {
      return this.gui.hud.getDebugOverlay();
   }

   public CompletableFuture<Void> reloadResourcePacks() {
      CompletableFuture var10000 = this.reloadResourcePacks(false, null);
      this.handler$beg000$sodium$postResourceReload(null);
      return var10000;
   }

   private CompletableFuture<Void> reloadResourcePacks(boolean var1, GameLoadCookie var2) {
      if (this.pendingReload != null) {
         return this.pendingReload;
      }

      CompletableFuture var3 = new CompletableFuture();
      if (!var1 && this.gui.overlay() instanceof LoadingOverlay) {
         this.pendingReload = var3;
         return var3;
      }

      this.resourcePackRepository.reload();
      List var4 = this.resourcePackRepository.openAllSelected();
      if (!var1) {
         this.reloadStateTracker.startReload(ReloadReason.MANUAL, var4);
      }

      this.gui
         .setOverlay(
            new LoadingOverlay(
               this,
               this.resourceManager.createReload(Util.backgroundExecutor().forName("resourceLoad"), this, RESOURCE_RELOAD_INITIAL_TASK, var4),
               var4x -> Util.ifElse(var4x, var3xx -> {
                  if (var1) {
                     this.downloadedPackSource.onRecoveryFailure();
                     this.abortResourcePackRecovery();
                  } else {
                     this.rollbackResourcePacks(var3xx, var2);
                  }
               }, () -> {
                  this.levelExtractor.allChanged();
                  this.reloadStateTracker.finishReload();
                  this.downloadedPackSource.onReloadSuccess();
                  var3.complete(null);
                  this.onResourceLoadFinished(var2);
               }),
               !var1
            )
         );
      return var3;
   }

   private ProfilerFiller constructProfiler(boolean var1, SingleTickProfiler var2) {
      if (!var1) {
         this.fpsPieProfiler.disable();
         if (!this.metricsRecorder.isRecording() && var2 == null) {
            return InactiveProfiler.INSTANCE;
         }
      }

      Object var3;
      if (var1) {
         if (!this.fpsPieProfiler.isEnabled()) {
            this.fpsPieRenderTicks = 0;
            this.fpsPieProfiler.enable();
         }

         this.fpsPieRenderTicks++;
         var3 = this.fpsPieProfiler.getFiller();
      } else {
         var3 = InactiveProfiler.INSTANCE;
      }

      if (this.metricsRecorder.isRecording()) {
         var3 = ProfilerFiller.combine((ProfilerFiller)var3, this.metricsRecorder.getProfiler());
      }

      return SingleTickProfiler.decorateFiller((ProfilerFiller)var3, var2);
   }

   public boolean isGameLoadFinished() {
      return this.gameLoadFinished;
   }

   public TemporaryCollection collectPerTickGizmos() {
      return Gizmos.withCollector(this.perTickGizmos);
   }

   public void cursorEntered() {
      this.mouseHandler.cursorEntered();
   }

   public long getFrameTimeNs() {
      return this.frameTimeNs;
   }

   public void sendLowDiskSpaceWarning() {
      this.execute(() -> SystemToast.onLowDiskSpace(this));
   }

   public void disconnectWithSavingScreen() {
      this.disconnect(new GenericMessageScreen(Gui.SAVING_LEVEL), false);
   }

   private boolean isLevelRunningNormally() {
      return this.level == null || this.level.tickRateManager().runsNormally();
   }

   public boolean hasSingleplayerServer() {
      return this.isLocalServer && this.singleplayerServer != null;
   }

   private void pauseIfInactive() {
      if (!this.window.isFocused() && this.options.pauseOnLostFocus) {
         if (Util.getMillis() - this.lastActiveTime > 500L) {
            this.pauseGame(false);
         }
      } else {
         this.lastActiveTime = Util.getMillis();
      }
   }

   public void renderFrame(boolean var1) {
      FrameProbe.frame();
      new b(false);
      oR.P();
      k3.s.c();
      k3.M.c();
      C0l.Y();
      _P.M().L(System.nanoTime());
      _P.y().C();
      if (!this.windowSurface.isAcquired()) {
         ProfilerFiller var2 = Profiler.get();
         TemporaryCollection var6 = this.levelExtractor.collectPerFrameMainThreadGizmos();

         long var3;
         boolean var5;
         try {
            var2.push("update window");
            this.window.updateFullscreenIfChanged();
            if (this.windowSurfaceNeedsReconfiguring || this.windowSurface.isSuboptimal() && !this.surfaceIsInvalid) {
               int[] var7 = new int[1];
               int[] var8 = new int[1];
               GLFW.glfwGetFramebufferSize(this.window.handle(), var7, var8);
               if (var7[0] != 0 || var8[0] != 0) {
                  PresentMode var9 = PresentMode.getSupportedVsyncMode(this.windowSurface.supportedPresentModes(), (Boolean)this.options.enableVsync().get());
                  Configuration var10 = new Configuration(var7[0], var8[0], var9);

                  try {
                     this.windowSurface.configure(var10);
                     this.surfaceIsInvalid = false;
                  } catch (SurfaceException var19) {
                     LOGGER.warn("Couldn't configure surface to {}: {}", var10, var19);
                     this.surfaceIsInvalid = true;
                  }
               }

               this.windowSurfaceNeedsReconfiguring = false;
            }

            if (!this.surfaceIsInvalid && !this.window.isMinimized()) {
               try {
                  this.windowSurface.acquireNextTexture();
               } catch (SurfaceException var18) {
                  LOGGER.warn("Couldn't acquire next surface texture with config {}: {}", this.windowSurface.currentConfiguration(), var18);
                  this.surfaceIsInvalid = true;
                  this.windowSurfaceNeedsReconfiguring = true;
               }
            }

            var2.popPush("update");
            this.deltaTracker.advanceRealTime(Util.getMillis());
            if (!this.debugEntries.isCurrentlyEnabled(DebugScreenEntries.GPU_UTILIZATION) && !this.metricsRecorder.isRecording()) {
               var5 = false;
               this.gpuUtilization = 0.0;
            } else {
               var5 = this.timerQuery.getStatus() == Status.NOT_RECORDING;
               if (var5) {
                  this.timerQuery.beginProfile();
               }
            }

            var3 = Util.getNanos();
            this.pauseIfInactive();
            this.gui.update();
            if (this.isGameLoadFinished() && var1 && this.level != null) {
               this.level.update();
            }

            this.gameRenderer.update(this.deltaTracker);
            float var25 = this.deltaTracker.getGameTimeDeltaPartialTick(false);
            this.pick(var25);
            var2.popPush("extract");
            this.gameRenderer.gameRenderState().framerateLimit = this.framerateLimitTracker.getFramerateLimit();
            this.gameRenderer.extract(this.deltaTracker, var1);
         } catch (Throwable var21) {
            if (var6 != null) {
               try {
                  var6.close();
               } catch (Throwable var17) {
                  var21.addSuppressed(var17);
               }
            }

            throw var21;
         }

         if (var6 != null) {
            var6.close();
         }

         var6 = this.levelRenderer.collectPerFrameRenderThreadGizmos();

         try {
            var2.popPush("gpuAsync");
            RenderSystem.executePendingTasks();
            var2.pop();
            this.gameRenderer.render(this.deltaTracker, var1);
         } catch (Throwable var20) {
            if (var6 != null) {
               try {
                  var6.close();
               } catch (Throwable var16) {
                  var20.addSuppressed(var16);
               }
            }

            throw var20;
         }

         if (var6 != null) {
            var6.close();
         }

         var2.push("present");
         if (this.windowSurface.isAcquired()) {
            GpuTextureView var23 = this.gameRenderer.mainRenderTarget().getColorTextureView();
            if (var23 == null) {
               throw new IllegalStateException("Can't blit to screen, color texture doesn't exist yet");
            }

            this.windowSurface.blitFromTexture(RenderSystem.getDevice().createCommandEncoder(), var23);
         }

         this.frameTimeNs = Util.getNanos() - var3;
         if (var5) {
            this.timerQuery.endProfile();
         }

         var2.popPush("swapBuffers");
         if (this.tracyFrameCapture != null) {
            this.tracyFrameCapture.upload();
            this.tracyFrameCapture.capture(this.gameRenderer.mainRenderTarget());
         }

         CommandEncoder var10000 = RenderSystem.getDevice().createCommandEncoder();
         new b(false);
         C0l.y(this.windowSurface);
         oR.Y();
         var10000.submit();
         if (this.windowSurface.isAcquired()) {
            GpuSurface var14 = this.windowSurface;
            Li.C(var14);
         }

         if (this.tracyFrameCapture != null) {
            this.tracyFrameCapture.endFrame();
         }

         DynamicUniforms var28 = RenderSystem.getDynamicUniforms();
         new b(false);
         C.U();
         fR.G();
         mf.m();
         var28.reset();
         this.levelRenderer.endFrame();
         var2.popPush("frameLimiter");
         int var24 = this.gameRenderer.gameRenderState().framerateLimit;
         if (var24 < 260) {
            FramerateLimiter.limitDisplayFPS(var24);
         }

         var2.popPush("fpsUpdate");
         this.frames++;
         long var26 = Util.getNanos();
         long var27 = var26 - this.lastNanoTime;
         if (var5) {
            this.savedCpuDuration = var27;
         }

         this.getDebugOverlay().logFrameDuration(var27);
         this.lastNanoTime = var26;

         for (this.gpuUtilization = this.timerQuery.get() * 100.0 / this.savedCpuDuration; Util.getMillis() >= this.lastTime + 1000L; this.frames = 0) {
            fps = this.frames;
            this.handler$bgd000$sodium$updatePercentileCache(var1, null);
            this.lastTime += 1000L;
         }

         var2.pop();
      }
   }

   public void framebufferSizeChanged() {
      this.invalidateSurfaceConfiguration();
      this.resizeGui();
   }

   private void handleKeybinds() {
      while (this.options.keyTogglePerspective.consumeClick()) {
         CameraType var1 = this.options.getCameraType();
         this.options.setCameraType(this.options.getCameraType().cycle());
         if (var1.isFirstPerson() != this.options.getCameraType().isFirstPerson()) {
            this.gameRenderer.checkEntityPostEffect(this.options.getCameraType().isFirstPerson() ? this.getCameraEntity() : null);
         }
      }

      while (this.options.keySmoothCamera.consumeClick()) {
         this.options.smoothCamera = !this.options.smoothCamera;
      }

      this.gui.handleKeybinds();

      while (this.options.keyToggleSpectatorShaderEffects.consumeClick()) {
         this.gameRenderer.togglePostEffect();
      }

      for (int var4 = 0; var4 < 9; var4++) {
         boolean var2 = this.options.keySaveHotbarActivator.isDown();
         boolean var3 = this.options.keyLoadHotbarActivator.isDown();
         if (this.options.keyHotbarSlots[var4].consumeClick()) {
            if (this.player.isSpectator()) {
               this.gui.hud.getSpectatorGui().onHotbarSelected(var4);
            } else if (!this.player.hasInfiniteMaterials() || this.gui.screen() != null || !var3 && !var2) {
               this.player.getInventory().setSelectedSlot(var4);
            } else {
               CreativeModeInventoryScreen.handleHotbarLoadOrSave(this, var4, var3, var2);
            }
         }
      }

      while (this.options.keyInventory.consumeClick()) {
         if (this.gameMode.isServerControlledInventory()) {
            this.player.sendOpenInventory();
         } else {
            this.tutorial.onOpenInventory();
            this.gui.setScreen(new InventoryScreen(this.player));
         }
      }

      while (this.options.keyQuickActions.consumeClick()) {
         this.getQuickActionsDialog().ifPresent(var1x -> this.player.connection.showDialog((Holder<Dialog>)var1x, this.gui.screen()));
      }

      while (this.options.keySwapOffhand.consumeClick()) {
         if (!this.player.isSpectator()) {
            this.getConnection().send(new ServerboundPlayerActionPacket(Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN));
         }
      }

      while (this.options.keyDrop.consumeClick()) {
         if (!this.player.isSpectator() && this.player.drop(this.hasControlDown())) {
            this.player.swing(InteractionHand.MAIN_HAND);
         }
      }

      boolean var5 = false;
      LocalPlayer var10000 = this.player;
      this.handler$zfp000$fabric_events_interaction_v0$injectHandleInputEventsForPreAttackCallback/* $VF was: handler$zfp000$fabric-events-interaction-v0$injectHandleInputEventsForPreAttackCallback */(
         null
      );
      if (var10000.isUsingItem()) {
         if (!this.options.keyUse.isDown()) {
            this.gameMode.releaseUsingItem(this.player);
         }

         while (this.options.keyAttack.consumeClick()) {
         }

         while (this.options.keyUse.consumeClick()) {
         }

         while (this.options.keyPickItem.consumeClick()) {
         }
      } else {
         while (this.options.keyAttack.consumeClick()) {
            var5 |= this.startAttack();
         }

         while (this.options.keyUse.consumeClick()) {
            this.startUseItem();
         }

         while (this.options.keyPickItem.consumeClick()) {
            this.pickBlockOrEntity();
         }

         if (this.player.isSpectator()) {
            while (this.options.keySpectatorHotbar.consumeClick()) {
               this.gui.hud.getSpectatorGui().onHotbarActionKeyPressed();
            }
         }
      }

      if (this.options.keyUse.isDown() && this.rightClickDelay == 0 && !this.player.isUsingItem()) {
         this.startUseItem();
      }

      this.continueAttack(this.gui.screen() == null && !var5 && this.options.keyAttack.isDown() && this.mouseHandler.isMouseGrabbed());
   }

   public boolean isMultiplayerServer() {
      return !this.isLocalServer || this.singleplayerServer != null && this.singleplayerServer.isPublished();
   }

   private Path archiveProfilingReport(SystemReport var1, List<Path> var2) {
      String var4;
      if (this.isLocalServer()) {
         var4 = this.getSingleplayerServer().getWorldData().getLevelName();
      } else {
         ServerData var5 = this.getCurrentServer();
         var4 = var5 != null ? var5.name : "unknown";
      }

      Path var3;
      try {
         String var23 = String.format(Locale.ROOT, "%s-%s-%s", Util.getFilenameFormattedDateTime(), var4, SharedConstants.getCurrentVersion().id());
         String var6 = FileUtil.findAvailableName(MetricsPersister.PROFILING_RESULTS_DIR, var23, ".zip");
         var3 = MetricsPersister.PROFILING_RESULTS_DIR.resolve(var6);
      } catch (IOException var21) {
         throw new UncheckedIOException(var21);
      }

      try {
         FileZipper var24 = new FileZipper(var3);

         try {
            var24.add(Paths.get("system.txt"), var1.toLineSeparatedString());
            var24.add(Paths.get("client").resolve(this.options.getFile().getName()), this.options.dumpOptionsForReport());
            var2.forEach(var24::add);
         } catch (Throwable var20) {
            try {
               var24.close();
            } catch (Throwable var19) {
               var20.addSuppressed(var19);
            }

            throw var20;
         }

         var24.close();
      } finally {
         for (Path var10 : var2) {
            try {
               FileUtils.forceDelete(var10.toFile());
            } catch (IOException var18) {
               LOGGER.warn("Failed to delete temporary profiling result {}", var10, var18);
            }
         }
      }

      return var3;
   }

   private static SystemReport fillSystemReport(SystemReport var0, Minecraft var1, LanguageManager var2, String var3, Options var4) {
      var0.setDetail("Launched Version", () -> var3);
      String var5 = getLauncherBrand();
      if (var5 != null) {
         var0.setDetail("Launcher name", var5);
      }

      var0.setDetail("Backend library", RenderSystem::getBackendDescription);
      var0.setDetail("Window size", () -> var1 != null ? var1.window.getWidth() + "x" + var1.window.getHeight() : "<not initialized>");
      var0.setDetail("Surface Info", () -> {
         if (var1 != null && var1.windowSurface != null) {
            StringBuilder var1x = new StringBuilder();
            if (var1.windowSurface.isAcquired()) {
               var1x.append("acquired, ");
            }

            if (var1.windowSurface.isSuboptimal()) {
               var1x.append("suboptimal, ");
            }

            if (var1.windowSurface.currentConfiguration().isEmpty()) {
               var1x.append("unconfigured");
            } else {
               Configuration var2x = (Configuration)var1.windowSurface.currentConfiguration().get();
               var1x.append(var2x.presentMode()).append(", ");
               var1x.append(var2x.width()).append(" x ").append(var2x.height());
            }

            return var1x.toString();
         } else {
            return "<no surface>";
         }
      });
      var0.setDetail("GFLW Platform", Window::getPlatform);
      GpuDevice var6 = RenderSystem.tryGetDevice();
      DeviceInfo var7 = var6 == null ? null : var6.getDeviceInfo();
      if (var7 != null) {
         var0.setDetail("Graphics Device", var7.name());
         var0.setDetail("Graphics Backend", var7.backendName());
         var0.setDetail("Graphics Vendor", var7.vendorName());
         var0.setDetail("Graphics Drivers", var7.driverInfo());
         var0.setDetail("Graphics Device Extensions", String.join(", ", var7.underlyingExtensions()));
         var0.setDetail("Graphics Device Type", var7.type().toString());
         var0.setDetail("Graphics Device Features", var7.features().toString());
      } else {
         var0.setDetail("Graphics Device", "<none>");
      }

      if (var1 != null && var1.backendCreationException != null) {
         BackendCreationException var8 = var1.backendCreationException;
         var0.setDetail("Backend failure message", var8.getMessage());
         var0.setDetail("Backend failure reason", var8.getReason().displayName());
         var0.setDetail("Backend failure missing capabilities", String.join(", ", var8.getMissingCapabilities()));
      }

      var0.setDetail("GL debug messages", () -> {
         if (var6 == null) {
            return "<no renderer available>";
         } else {
            return var6.isDebuggingEnabled() ? String.join("\n", var6.getLastDebugMessages()) : "<debugging unavailable>";
         }
      });
      var0.setDetail("Is Modded", () -> checkModStatus().fullDescription());
      var0.setDetail("Universe", () -> var1 != null ? Long.toHexString(var1.canary) : "404");
      var0.setDetail("Type", "Client");
      if (var4 != null) {
         if (var1 != null) {
            String var9 = var1.getGpuWarnlistManager().getAllWarnings();
            if (var9 != null) {
               var0.setDetail("GPU Warnings", var9);
            }
         }

         var0.setDetail("Transparency", var4.improvedTransparency().get() ? "shader" : "regular");
         var0.setDetail("Render Distance", var4.getEffectiveRenderDistance() + "/" + var4.renderDistance().get() + " chunks");
         var0.setDetail("Narrator config", ((NarratorStatus)var4.narrator().get()).toString());
      }

      if (var1 != null) {
         var0.setDetail("Narrator status", () -> var1.narrator.isActive());
         var0.setDetail("Resource Packs", () -> PackRepository.displayPackList(var1.getResourcePackRepository().getSelectedPacks()));
         var0.setDetail("Sound Cache", () -> {
            Counter var1x = new Counter();
            var1.getSoundManager().getSoundCacheDebugStats(var1x);
            return String.format(Locale.ROOT, "%d bytes in %d buffers", var1x.totalSize(), var1x.totalCount());
         });
      }

      if (var2 != null) {
         var0.setDetail("Current Language", () -> var2.getSelected());
      }

      var0.setDetail("Locale", String.valueOf(Locale.getDefault()));
      var0.setDetail("System encoding", () -> System.getProperty("sun.jnu.encoding", "<not set>"));
      var0.setDetail("File encoding", () -> System.getProperty("file.encoding", "<not set>"));
      var0.setDetail("CPU", GLX::_getCpuInfo);
      return var0;
   }

   private void debugClientMetricsCancel() {
      this.metricsRecorder.cancel();
      if (this.singleplayerServer != null) {
         this.singleplayerServer.cancelRecordingMetrics();
      }
   }

   private void continueAttack(boolean var1) {
      b var7 = new b(true);
      L1 var8 = _P.j();
      if (var8 != null && var8.T().c()) {
         var7.c(true);
      }

      if (!var7.a()) {
         CallbackInfo var6 = new CallbackInfo("continueAttack", true);
         this.handler$zfp000$fabric_events_interaction_v0$injectHandleBlockBreakingForCancelling/* $VF was: handler$zfp000$fabric-events-interaction-v0$injectHandleBlockBreakingForCancelling */(
            var1, var6
         );
         if (!var6.isCancelled()) {
            if (!var1) {
               this.missTime = 0;
            }

            if (this.missTime <= 0 && !this.player.isUsingItem()) {
               ItemStack var2 = this.player.getItemInHand(InteractionHand.MAIN_HAND);
               if (!var2.has(DataComponents.PIERCING_WEAPON)) {
                  if (var1 && this.hitResult != null && this.hitResult.getType() == Type.BLOCK) {
                     BlockHitResult var3 = (BlockHitResult)this.hitResult;
                     BlockPos var4 = var3.getBlockPos();
                     if (!this.level.getBlockState(var4).isAir()) {
                        Direction var5 = var3.getDirection();
                        if (this.gameMode.continueDestroyBlock(var4, var5)) {
                           this.level.addBreakingBlockEffect(var4, var5);
                           this.player.swing(InteractionHand.MAIN_HAND);
                        }
                     }
                  } else {
                     this.gameMode.stopDestroyBlock();
                  }
               }
            }
         }
      }
   }

   public boolean debugClientMetricsStart(Consumer<Component> var1) {
      if (this.metricsRecorder.isRecording()) {
         this.debugClientMetricsStop();
         return false;
      }

      Consumer var2 = var2x -> {
         if (var2x != EmptyProfileResults.EMPTY) {
            int var3x = var2x.getTickDuration();
            double var4x = (double)var2x.getNanoDuration() / TimeUtil.NANOSECONDS_PER_SECOND;
            this.execute(
               () -> var1.accept(
                  Component.translatable(
                     "commands.debug.stopped",
                     new Object[]{String.format(Locale.ROOT, "%.2f", var4x), var3x, String.format(Locale.ROOT, "%.2f", var3x / var4x)}
                  )
               )
            );
         }
      };
      Consumer var3 = var2x -> {
         MutableComponent var3x = Component.literal(var2x.toString())
            .withStyle(ChatFormatting.UNDERLINE)
            .withStyle(var1xx -> var1xx.withClickEvent(new OpenFile(var2x.getParent())));
         this.execute(() -> var1.accept(Component.translatable("debug.profiling.stop", new Object[]{var3x})));
      };
      SystemReport var4 = fillSystemReport(new SystemReport(), this, this.languageManager, this.launchedVersion, this.options);
      Consumer var5 = var3x -> {
         Path var4x = this.archiveProfilingReport(var4, var3x);
         var3.accept(var4x);
      };
      Consumer var6;
      if (this.singleplayerServer == null) {
         var6 = var1x -> var5.accept(ImmutableList.of(var1x));
      } else {
         this.singleplayerServer.fillSystemReport(var4);
         CompletableFuture var7 = new CompletableFuture();
         CompletableFuture var8 = new CompletableFuture();
         CompletableFuture.allOf(var7, var8).thenRunAsync(() -> var5.accept(ImmutableList.of((Path)var7.join(), (Path)var8.join())), Util.ioPool());
         this.singleplayerServer.startRecordingMetrics(var0 -> {}, var8::complete);
         var6 = var7::complete;
      }

      this.metricsRecorder = ActiveMetricsRecorder.createStarted(
         new ClientMetricsSamplersProvider(Util.timeSource(), this.levelRenderer, this.levelExtractor),
         Util.timeSource(),
         Util.ioPool(),
         new MetricsPersister("client"),
         var2x -> {
            this.metricsRecorder = InactiveMetricsRecorder.INSTANCE;
            var2.accept(var2x);
         },
         var6
      );
      return true;
   }

   private void debugClientMetricsStop() {
      this.metricsRecorder.end();
      if (this.singleplayerServer != null) {
         this.singleplayerServer.finishRecordingMetrics();
      }
   }

   public MusicManager getMusicManager() {
      return this.musicManager;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean startAttack() {
      b var12 = new b(true);
      _M.F();
      YF var13 = new YF();
      var13.R();
      if (var13.w()) {
         var12.d(false);
      }

      if (var12.a()) {
         return (Boolean)var12.b();
      }

      CallbackInfoReturnable var7 = new CallbackInfoReturnable("startAttack", true);
      this.handler$zfp000$fabric_events_interaction_v0$injectDoAttackForCancelling/* $VF was: handler$zfp000$fabric-events-interaction-v0$injectDoAttackForCancelling */(
         var7
      );
      if (var7.isCancelled()) {
         return var7.getReturnValueZ();
      }

      if (this.missTime > 0) {
         return false;
      }

      if (this.hitResult == null) {
         LOGGER.error("Null returned as 'hitResult', this shouldn't happen!");
         if (this.gameMode.hasMissTime()) {
            this.missTime = 10;
         }

         return false;
      } else {
         if (this.player.isHandsBusy()) {
            return false;
         }

         if (this.gameMode.isSpectator()) {
            if (this.hitResult instanceof EntityHitResult var14) {
               this.gameMode.spectate(var14.getEntity());
            } else {
               this.gameMode.spectatorNoAction();
            }

            return true;
         } else {
            ItemStack var1 = this.player.getItemInHand(InteractionHand.MAIN_HAND);
            if (!var1.isItemEnabled(this.level.enabledFeatures())) {
               return false;
            }

            if (this.player.cannotAttackWithItem(var1, 0)) {
               return false;
            }

            boolean var2 = false;
            PiercingWeapon var3 = (PiercingWeapon)var1.get(DataComponents.PIERCING_WEAPON);
            if (var3 != null) {
               PiercingWeapon var11 = var3;
               MultiPlayerGameMode var10 = this.gameMode;
               Li.U(var10, var11);
               InteractionHand var17 = InteractionHand.MAIN_HAND;
               LocalPlayer var16 = this.player;
               Li.f(var16, var17);
               return true;
            }

            switch (2.$SwitchMap$net$minecraft$world$phys$HitResult$Type[this.hitResult.getType().ordinal()]) {
               case 1:
                  AttackRange var4 = (AttackRange)var1.get(DataComponents.ATTACK_RANGE);
                  if (var4 == null || var4.isInRange(this.player, this.hitResult.getLocation())) {
                     this.gameMode.attack(this.player, ((EntityHitResult)this.hitResult).getEntity());
                  }
                  break;
               case 2:
                  BlockHitResult var5 = (BlockHitResult)this.hitResult;
                  BlockPos var6 = var5.getBlockPos();
                  if (!this.level.getBlockState(var6).isAir()) {
                     this.gameMode.startDestroyBlock(var6, var5.getDirection());
                     if (this.level.getBlockState(var6).isAir()) {
                        var2 = true;
                     }
                     break;
                  }
               case 3:
                  if (this.gameMode.hasMissTime()) {
                     this.missTime = 10;
                  }

                  this.player.resetAttackStrengthTicker();
            }

            InteractionHand var9 = InteractionHand.MAIN_HAND;
            LocalPlayer var8 = this.player;
            Li.f(var8, var9);
            return var2;
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void startUseItem() {
      b var25 = new b(true);
      Yy var26 = new Yy();
      var26.R();
      if (var26.w()) {
         var25.c(true);
      }

      if (!var25.a()) {
         if (!this.gameMode.isDestroying()) {
            this.rightClickDelay = 4;
            if (!this.player.isHandsBusy()) {
               if (this.hitResult == null) {
                  LOGGER.warn("Null returned as 'hitResult', this shouldn't happen!");
               }

               for (InteractionHand var4 : InteractionHand.values()) {
                  ItemStack var5 = this.player.getItemInHand(var4);
                  if (!var5.isItemEnabled(this.level.enabledFeatures())) {
                     return;
                  }

                  if (this.hitResult != null) {
                     switch (2.$SwitchMap$net$minecraft$world$phys$HitResult$Type[this.hitResult.getType().ordinal()]) {
                        case 1:
                           EntityHitResult var27 = (EntityHitResult)this.hitResult;
                           Entity var29 = var27.getEntity();
                           if (!this.level.getWorldBorder().isWithinBounds(var29.blockPosition())) {
                              return;
                           }

                           if (this.player.isWithinEntityInteractionRange(var29, 0.0)) {
                              MultiPlayerGameMode var10000 = this.gameMode;
                              LocalPlayer var10001 = this.player;
                              CallbackInfo var10 = new CallbackInfo("startUseItem", true);
                              this.handler$zfp000$fabric_events_interaction_v0$injectUseEntityCallback/* $VF was: handler$zfp000$fabric-events-interaction-v0$injectUseEntityCallback */(
                                 var10, var4, var27, var29
                              );
                              if (var10.isCancelled()) {
                                 return;
                              }

                              InteractionHand var17 = var4;
                              EntityHitResult var16 = var27;
                              Entity var15 = var29;
                              LocalPlayer var14 = var10001;
                              MultiPlayerGameMode var13 = var10000;
                              if (Li.J(var13, var14, var15, var16, var17) instanceof Success var32) {
                                 if (var32.swingSource() == SwingSource.CLIENT) {
                                    this.player.swing(var4);
                                 }

                                 return;
                              }
                           }
                           break;
                        case 2:
                           BlockHitResult var6 = (BlockHitResult)this.hitResult;
                           int var7 = var5.getCount();
                           BlockHitResult var21 = var6;
                           InteractionHand var20 = var4;
                           LocalPlayer var19 = this.player;
                           MultiPlayerGameMode var18 = this.gameMode;
                           InteractionResult var8 = Li.C(var18, var19, var20, var21);
                           if (var8 instanceof Success var9) {
                              if (var9.swingSource() == SwingSource.CLIENT) {
                                 this.player.swing(var4);
                                 if (!var5.isEmpty() && (var5.getCount() != var7 || this.player.hasInfiniteMaterials())) {
                                    this.gameRenderer.itemInHandRenderer.itemUsed(var4);
                                 }
                              }

                              return;
                           }

                           if (var8 instanceof Fail) {
                              return;
                           }
                     }
                  }

                  if (!var5.isEmpty()) {
                     InteractionHand var24 = var4;
                     LocalPlayer var23 = this.player;
                     MultiPlayerGameMode var22 = this.gameMode;
                     if (Li.m(var22, var23, var24) instanceof Success var30) {
                        if (var30.swingSource() == SwingSource.CLIENT) {
                           this.player.swing(var4);
                        }

                        this.gameRenderer.itemInHandRenderer.itemUsed(var4);
                        return;
                     }
                  }
               }

               b var11 = new b(true);
               Y1 var12 = new Y1();
               var12.R();
               if (var12.w()) {
                  var11.c(true);
               }

               if (!var11.a()) {
                  ;
               }
            }
         }
      }
   }

   public void setScreenAndShow(Screen var1) {
      Zone var2 = Profiler.get().zone("forcedTick");

      try {
         this.gui.setScreen(var1);
         this.renderFrame(false);
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }
   }

   public void clearClientLevel(Screen var1) {
      new b(false);
      new Yr().R();
      ClientPacketListener var2 = this.getConnection();
      if (var2 != null) {
         var2.clearLevel();
      }

      if (this.metricsRecorder.isRecording()) {
         this.debugClientMetricsCancel();
      }

      this.gameRenderer.resetData();
      this.gameMode = null;
      this.narrator.clear();
      this.gui.setClientLevelTeardownInProgress(true);

      try {
         this.setScreenAndShow(var1);
         this.gui.hud.onDisconnected();
         this.level = null;
         this.updateLevelInEngines(null);
         this.player = null;
      } finally {
         this.gui.setClientLevelTeardownInProgress(false);
      }
   }

   public void setCameraEntity(Entity var1) {
      this.gameRenderer.mainCamera().setEntity(var1);
      this.gameRenderer.checkEntityPostEffect(var1);
   }

   private UserProperties userProperties() {
      return this.userPropertiesFuture.join();
   }

   public WorldOpenFlows createWorldOpenFlows() {
      return new WorldOpenFlows(this, this.levelSource);
   }

   private Optional<Holder<Dialog>> getQuickActionsDialog() {
      Registry var1 = this.player.connection.registryAccess().lookupOrThrow(Registries.DIALOG);
      return var1.get(DialogTags.QUICK_ACTIONS).flatMap(var1x -> {
         if (var1x.size() == 0) {
            return Optional.empty();
         } else {
            return var1x.size() == 1 ? Optional.of(var1x.get(0)) : var1.get(Dialogs.QUICK_ACTIONS);
         }
      });
   }

   private void pickBlockOrEntity() {
      if (this.hitResult != null && this.hitResult.getType() != Type.MISS) {
         boolean var1 = this.hasControlDown();
         switch (this.hitResult) {
            case BlockHitResult var4:
               this.gameMode.handlePickItemFromBlock(var4.getBlockPos(), var1);
               break;
            case EntityHitResult var5:
               this.gameMode.handlePickItemFromEntity(var5.getEntity(), var1);
               break;
            default:
         }
      }
   }

   public void doWorldLoad(LevelStorageAccess var1, PackRepository var2, WorldStem var3, Optional<GameRules> var4, boolean var5) {
      this.disconnectWithProgressScreen();
      Instant var6 = Instant.now();
      LevelLoadTracker var7 = new LevelLoadTracker(var5 ? 500L : 0L);
      LevelLoadingScreen var8 = new LevelLoadingScreen(var7, net.minecraft.client.gui.screens.LevelLoadingScreen.Reason.OTHER);
      this.gui.setScreen(var8);
      int var9 = Math.max(5, 3) + ChunkLevel.RADIUS_AROUND_FULL_CHUNK + 1;

      try {
         var1.saveDataTag(var3.worldDataAndGenSettings().data());
         LevelLoadListener var10 = LevelLoadListener.compose(var7, LoggingLevelLoadListener.forSingleplayer());
         this.singleplayerServer = (IntegratedServer)MinecraftServer.spin(
            var6x -> new IntegratedServer(var6x, this, var1, var2, var3, var4, this.services, var10)
         );
         var7.setServerChunkStatusView(this.singleplayerServer.createChunkLoadStatusView(var9));
         this.isLocalServer = true;
         this.updateReportEnvironment(ReportEnvironment.local());
         this.quickPlayLog
            .setWorldData(
               net.minecraft.client.quickplay.QuickPlayLog.Type.SINGLEPLAYER, var1.getLevelId(), var3.worldDataAndGenSettings().data().getLevelName()
            );
      } catch (Throwable var16) {
         CrashReport var11 = CrashReport.forThrowable(var16, "Starting integrated server");
         CrashReportCategory var12 = var11.addCategory("Starting integrated server");
         var12.setDetail("Level ID", var1.getLevelId());
         var12.setDetail("Level Name", () -> var3.worldDataAndGenSettings().data().getLevelName());
         throw new ReportedException(var11);
      }

      ProfilerFiller var17 = Profiler.get();
      var17.push("waitForServer");
      long var18 = TimeUnit.SECONDS.toNanos(1L) / 60L;

      while (!this.singleplayerServer.isReady() || this.gui.overlay() != null) {
         long var13 = Util.getNanos() + var18;
         this.handler$bdc000$fabric_screen_api_v1$beforeLoadingScreenTick/* $VF was: handler$bdc000$fabric-screen-api-v1$beforeLoadingScreenTick */(null);
         var8.tick();
         if (this.gui.overlay() != null) {
            this.gui.overlay().tick();
         }

         this.handler$bdc000$fabric_screen_api_v1$afterLoadingScreenTick/* $VF was: handler$bdc000$fabric-screen-api-v1$afterLoadingScreenTick */(null);
         this.renderFrame(false);
         this.runAllTasks();
         this.managedBlock(() -> Util.getNanos() > var13);
      }

      var17.pop();
      Duration var19 = Duration.between(var6, Instant.now());
      SocketAddress var14 = this.singleplayerServer.getConnection().startMemoryChannel();
      Connection var15 = Connection.connectToLocalServer(var14);
      var15.initiateServerboundPlayConnection(
         var14.toString(), 0, new ClientHandshakePacketListenerImpl(var15, this, null, null, var5, var19, var0 -> {}, var7, null)
      );
      var15.send(new ServerboundHelloPacket(this.getUser().getName(), this.getUser().getProfileId()));
      this.pendingConnection = var15;
      this.getPlayerSocialManager().getPresenceHandler().tryUpdatePresence();
   }

   public MetricsRecorder getMetricsRecorder() {
      return this.metricsRecorder;
   }

   public ClientTelemetryManager getTelemetryManager() {
      return this.telemetryManager;
   }

   public void disconnectFromWorld(Component var1) {
      boolean var2 = this.isLocalServer();
      ServerData var3 = this.getCurrentServer();
      if (this.level != null) {
         this.level.disconnect(var1);
      }

      if (var2) {
         this.disconnectWithSavingScreen();
      } else {
         this.disconnectWithProgressScreen();
      }

      TitleScreen var4 = new TitleScreen();
      if (var2) {
         this.gui.setScreen(var4);
      } else if (var3 != null && var3.isRealm()) {
         this.gui.setScreen(new RealmsMainScreen(var4));
      } else {
         this.gui.setScreen(new JoinMultiplayerScreen(var4));
      }
   }

   public void updateReportEnvironment(ReportEnvironment var1) {
      if (!this.reportingContext.matches(var1)) {
         this.reportingContext = ReportingContext.create(var1, this.userApiService);
      }
   }

   public double getGpuUtilization() {
      return this.gpuUtilization;
   }

   public ProfileKeyPairManager getProfileKeyPairManager() {
      return this.profileKeyPairManager;
   }

   public PlayerSocialManager getPlayerSocialManager() {
      return this.playerSocialManager;
   }

   private void updateLevelInEngines(ClientLevel var1, boolean var2) {
      new b(false);
      NW.y();
      new Ya().R();
      if (var2) {
         this.soundManager.stop();
      }

      this.setCameraEntity(null);
      this.pendingConnection = null;
      this.levelExtractor.setLevel(var1);
      this.particleEngine.setLevel(var1);
      this.gameRenderer.setLevel(var1);
      this.updateTitle();
      this.handler$zil000$fabric_lifecycle_events_v1$afterClientLevelChange/* $VF was: handler$zil000$fabric-lifecycle-events-v1$afterClientLevelChange */(
         var1, var2, null
      );
   }

   private void updateLevelInEngines(ClientLevel var1) {
      this.updateLevelInEngines(var1, true);
   }

   public boolean allowsTelemetry() {
      return SharedConstants.IS_RUNNING_IN_IDE && !SharedConstants.DEBUG_FORCE_TELEMETRY ? false : this.userProperties().flag(UserFlag.TELEMETRY_ENABLED);
   }

   public ChatAbilities computeChatAbilities() {
      Builder var1 = new Builder();
      ChatVisiblity var2 = (ChatVisiblity)this.options.chatVisibility().get();
      if (var2 == ChatVisiblity.HIDDEN) {
         var1.addRestriction(ChatRestriction.CHAT_AND_COMMANDS_DISABLED_BY_OPTIONS);
      } else if (var2 == ChatVisiblity.SYSTEM) {
         var1.addRestriction(ChatRestriction.CHAT_DISABLED_BY_OPTIONS);
      }

      if (this.isMultiplayerServer()) {
         if (!this.allowsChat) {
            var1.addRestriction(ChatRestriction.DISABLED_BY_LAUNCHER);
         }

         if (SharedConstants.DEBUG_CHAT_DISABLED || !this.userProperties().flag(UserFlag.CHAT_ALLOWED)) {
            var1.addRestriction(ChatRestriction.DISABLED_BY_PROFILE);
         }
      }

      return var1.build();
   }

   public boolean friendsEnabled() {
      return this.userProperties().flag(UserFlag.FRIENDS_ENABLED);
   }

   public final boolean canSwitchGameMode() {
      return this.player != null && this.gameMode != null;
   }

   public boolean handleGlobalKeyPress(Key var1, boolean var2) {
      if (this.options.keyDebugModifier.isDown()) {
         return false;
      } else if (this.options.keyFullscreen.matches(var1)) {
         this.toggleFullscreen();
         return true;
      } else if (this.options.keyScreenshot.matches(var1)) {
         Screenshot.grab(this, var2);
         return true;
      } else {
         return this.options.keyFriends.matches(var1) ? this.toggleFriendsScreen() : false;
      }
   }

   private boolean isLocalOrUnknownPlayer(UUID var1) {
      return var1.equals(Util.NIL_UUID) ? true : this.player != null && var1.equals(this.player.getUUID());
   }

   private void toggleFullscreen() {
      Window var1 = this.getWindow();
      var1.toggleFullScreen();
      boolean var2 = var1.isFullscreen();
      this.options.fullscreen().set(var2);
      this.options.save();
      if (this.gui.screen() instanceof VideoSettingsScreen var3) {
         var3.updateFullscreenButton(var2);
      }
   }

   public boolean isNameBanned() {
      ProfileResult var1 = this.profileFuture.getNow(null);
      return var1 != null && var1.actions().contains(ProfileActionType.FORCED_NAME_CHANGE);
   }

   public boolean allowsRealms() {
      return this.userProperties().flag(UserFlag.REALMS_ALLOWED) && this.multiplayerBan() == null;
   }

   public BanDetails multiplayerBan() {
      return (BanDetails)this.userProperties().bannedScopes().get("MULTIPLAYER");
   }

   public boolean allowFriendRequests() {
      return this.userProperties().flag(UserFlag.ACCEPT_FRIEND_INVITES);
   }

   private boolean toggleFriendsScreen() {
      if (this.isDemo()) {
         return false;
      }

      Screen var1 = this.gui.screen();
      if (var1 instanceof FriendsOverlayScreen var2) {
         ComponentPath var3 = var1.getCurrentFocusPath();
         if (var3 == null || !(var3.leafComponent() instanceof EditBox)) {
            var2.onClose();
            return true;
         }
      }

      if (var1 != null && !(var1 instanceof TitleScreen) && !(var1 instanceof PauseScreen)) {
         return false;
      }

      OnlineOptionsScreen.confirmFriendsListEnabled(this, () -> this.gui.setScreen(new FriendsOverlayScreen(var1)), var1);
      return true;
   }

   public boolean isFriendOnlyRestricted(UUID var1) {
      if (!this.allowChatOnlyWithFriend()) {
         return false;
      }

      ClientPacketListener var2 = this.getConnection();
      return var2 != null && var2.getLocalGameProfile().id().equals(var1)
         ? false
         : !this.getPlayerSocialManager().isFriendListEnabled() || !this.getPlayerSocialManager().isFriend(var1);
   }

   public boolean telemetryOptInExtra() {
      return this.extraTelemetryAvailable() && (Boolean)this.options.telemetryOptInExtra().get();
   }

   public boolean extraTelemetryAvailable() {
      return this.allowsTelemetry() && this.userProperties().flag(UserFlag.OPTIONAL_TELEMETRY_AVAILABLE);
   }

   public boolean allowChatOnlyWithFriend() {
      return SharedConstants.DEBUG_CHAT_FRIENDS_ONLY || this.userProperties().flag(UserFlag.CHAT_FRIENDS_ONLY);
   }

   private static String formatSeconds(double var0) {
      return String.format(Locale.ROOT, "%.3fs", var0);
   }

   public ProfileResult getProfileResult() {
      return this.profileFuture.join();
   }

   public PackRepository getResourcePackRepository() {
      return this.resourcePackRepository;
   }

   public VanillaPackResources getVanillaPackResources() {
      return this.vanillaPackResources;
   }

   public TextureManager getTextureManager() {
      return this.textureManager;
   }

   public ShaderManager getShaderManager() {
      return this.shaderManager;
   }

   public GpuWarnlistManager getGpuWarnlistManager() {
      return this.gpuWarnlistManager;
   }

   public CompletableFuture<Void> delayTextureReload() {
      return this.submit(this::reloadResourcePacks).thenCompose(var0 -> (CompletionStage<Void>)var0);
   }

   public Window getWindow() {
      return this.window;
   }

   private void handler$znj001$fabric_registry_sync_v0$afterModInit/* $VF was: handler$znj001$fabric-registry-sync-v0$afterModInit */(CallbackInfo var1) {
      LOGGER.debug("Freezing registries");
      BuiltInRegistries.bootStrap();
      BlockInitTracker.postFreeze();
      CreativeModeTabs.validate();
   }

   private void handler$zeb000$fabric_data_generation_api_v1$main/* $VF was: handler$zeb000$fabric-data-generation-api-v1$main */(CallbackInfo var1) {
      if (FabricDataGenHelper.ENABLED) {
         FabricDataGenHelper.run();
         System.exit(0);
      }
   }

   private void handler$zil000$fabric_lifecycle_events_v1$onStart/* $VF was: handler$zil000$fabric-lifecycle-events-v1$onStart */(CallbackInfo var1) {
      ((ClientStarted)ClientLifecycleEvents.CLIENT_STARTED.invoker()).onClientStarted(this);
   }

   private void wrapOperation$beg000$sodium$registerSodiumIcon(TextureManager var1, Operation var2) {
      SodiumConfigBuilder.registerIcon(var1);
      var2.call(new Object[]{var1});
   }

   private void handler$zil000$fabric_lifecycle_events_v1$onStartTick/* $VF was: handler$zil000$fabric-lifecycle-events-v1$onStartTick */(CallbackInfo var1) {
      ((StartTick)ClientTickEvents.START_CLIENT_TICK.invoker()).onStartTick(this);
   }

   private void handler$bgd000$sodium$updatePercentileCache(boolean var1, CallbackInfo var2) {
      FrameTimeStatistics.INSTANCE.invalidate();
   }

   private void handler$bdc000$fabric_screen_api_v1$afterLoadingScreenTick/* $VF was: handler$bdc000$fabric-screen-api-v1$afterLoadingScreenTick */(
      CallbackInfo var1
   ) {
      ((AfterTick)ScreenEvents.afterTick(this.guiExtensions.getTickingScreen()).invoker()).afterTick(this.guiExtensions.getTickingScreen());
      this.guiExtensions.setTickingScreen(null);
   }

   private void handler$zil000$fabric_lifecycle_events_v1$onEndTick/* $VF was: handler$zil000$fabric-lifecycle-events-v1$onEndTick */(CallbackInfo var1) {
      ((EndTick)ClientTickEvents.END_CLIENT_TICK.invoker()).onEndTick(this);
   }

   private void handler$zil000$fabric_lifecycle_events_v1$onStopping/* $VF was: handler$zil000$fabric-lifecycle-events-v1$onStopping */(CallbackInfo var1) {
      ((ClientStopping)ClientLifecycleEvents.CLIENT_STOPPING.invoker()).onClientStopping(this);
   }

   public void handler$znj000$fabric_registry_sync_v0$disconnectAfter/* $VF was: handler$znj000$fabric-registry-sync-v0$disconnectAfter */(
      Screen var1, boolean var2, boolean var3, CallbackInfo var4
   ) {
      try {
         unmap();
      } catch (RemapException var6) {
         LOGGER.warn("Failed to unmap Fabric registries!", var6);
      }
   }

   public Runnable wrapRunnable(Runnable var1) {
      return var1;
   }

   private void handler$beg000$sodium$setFullscreen(GameConfig var1, CallbackInfo var2) {
      if (!SodiumClientMod.options().notifications.hasEditedFullscreenOption) {
         SodiumClientMod.options().notifications.hasEditedFullscreenOption = true;

         try {
            SodiumOptions.writeToDisk(SodiumClientMod.options());
         } catch (IOException var4) {
            SodiumClientMod.logger().error("Failed to update config file", var4);
            return;
         }

         boolean var3 = PlatformHelper.isUsingIME();
         getInstance().options.exclusiveFullscreen().set(!var3);
         if (var3) {
            SodiumClientMod.logger()
               .info("Setting exclusive fullscreen to false by default, as the user is using Japanese/Chinese/Korean and likely needs IME support.");
         } else if (OsUtils.getOs() != OperatingSystem.WIN) {
            SodiumClientMod.logger().info("Setting exclusive fullscreen to true by default, as the user is not on Windows and the language cannot be guessed.");
         } else {
            SodiumClientMod.logger().info("Setting exclusive fullscreen to true by default, as the user is using a language that likely does not need an IME.");
         }
      }
   }

   private void handler$beg000$sodium$postResourceReload(CallbackInfoReturnable var1) {
      ResourcePackScanner.checkIfCoreShaderLoaded(this.resourceManager);
   }

   private void handler$beg000$sodium$postInit(GameLoadCookie var1, CallbackInfo var2) {
      ResourcePackScanner.checkIfCoreShaderLoaded(this.resourceManager);
      ConfigManager.registerConfigsLate();
   }

   private void handler$bdc001$fabric_screen_api_v1$onInit/* $VF was: handler$bdc001$fabric-screen-api-v1$onInit */(CallbackInfo var1) {
      this.guiExtensions = this.gui;
   }

   private void addResourcePackLoadFailToast(Component var1) {
      ToastManager var2 = this.gui.toastManager();
      SystemToast.addOrUpdate(var2, SystemToastId.PACK_LOAD_FAILURE, Component.translatable("resourcePack.load_fail"), var1);
   }

   public static int saveReportAndShutdownSoundManager(Minecraft var0, File var1, CrashReport var2, int var3) {
      int var4 = saveReport(var1, var2, var3);
      if (var0 != null) {
         var0.soundManager.emergencyShutdown();
      }

      return var4;
   }

   public void invalidateSurfaceConfiguration() {
      this.windowSurfaceNeedsReconfiguring = true;
   }

   public void triggerResourcePackRecovery(Exception var1) {
      if (!this.resourcePackRepository.isAbleToClearAnyPack()) {
         if (this.resourcePackRepository.getSelectedIds().size() <= 1) {
            LOGGER.error(LogUtils.FATAL_MARKER, var1.getMessage(), var1);
            this.emergencySaveAndCrash(new CrashReport(var1.getMessage(), var1));
         } else {
            this.schedule(this::abortResourcePackRecovery);
         }
      } else {
         this.clearResourcePacksOnError(var1, Component.translatable("resourcePack.runtime_failure"), null);
      }
   }

   public void disconnectWithProgressScreen() {
      this.disconnectWithProgressScreen(true);
   }

   public void disconnectWithProgressScreen(boolean var1) {
      this.disconnect(new ProgressScreen(true), false, var1);
   }

   public BlockEntityRenderDispatcher getBlockEntityRenderDispatcher() {
      return this.blockEntityRenderDispatcher;
   }

   public void clearDownloadedResourcePacks() {
      this.downloadedPackSource.cleanupAfterDisconnect();
      this.runAllTasks();
   }

   public Entity getCameraEntity() {
      return this.gameRenderer.mainCamera().entity();
   }

   public boolean hasShiftDown() {
      Window var1 = this.getWindow();
      return InputConstants.isKeyDown(var1, 340) || InputConstants.isKeyDown(var1, 344);
   }

   public boolean isLocalServer() {
      return this.isLocalServer;
   }

   public PlayerSkinRenderCache playerSkinRenderCache() {
      return this.playerSkinRenderCache;
   }

   public ResourceManager getResourceManager() {
      return this.resourceManager;
   }

   public boolean isLocalPlayer(UUID var1) {
      return var1.equals(this.getUser().getProfileId());
   }

   public GameProfile getGameProfile() {
      ProfileResult var1 = this.profileFuture.join();
      return var1 != null ? var1.profile() : new GameProfile(this.user.getProfileId(), this.user.getName());
   }

   private void runTick(boolean var1) {
      this.window.setErrorSection("Pre render");
      if (this.window.shouldClose()) {
         this.stop();
      }

      if (this.pendingReload != null && !(this.gui.overlay() instanceof LoadingOverlay)) {
         CompletableFuture var2 = this.pendingReload;
         this.pendingReload = null;
         this.reloadResourcePacks().thenRun(() -> var2.complete(null));
      }

      this.playerSocialManager.getPresenceHandler().tick();
      int var26 = var1 ? this.deltaTracker.advanceGameTime(Util.getMillis()) : 0;
      ProfilerFiller var3 = Profiler.get();
      if (var1) {
         TemporaryCollection var4 = this.collectPerTickGizmos();

         try {
            var3.push("scheduledPacketProcessing");
            this.packetProcessor.processQueuedPackets();
            var3.popPush("scheduledExecutables");
            new b(false);
            new Yn().R();
            this.runAllTasks();
            var3.pop();
         } catch (Throwable var25) {
            if (var4 != null) {
               try {
                  var4.close();
               } catch (Throwable var20) {
                  var25.addSuppressed(var20);
               }
            }

            throw var25;
         }

         if (var4 != null) {
            var4.close();
         }

         var3.push("tick");
         if (var26 > 0 && this.isLevelRunningNormally()) {
            var3.push("textures");
            this.textureManager.tick();
            var3.pop();
         }

         for (int var27 = 0; var27 < Math.min(10, var26); var27++) {
            var3.incrementCounter("clientTick");
            TemporaryCollection var5 = this.collectPerTickGizmos();

            try {
               this.tick();
            } catch (Throwable var24) {
               if (var5 != null) {
                  try {
                     var5.close();
                  } catch (Throwable var19) {
                     var24.addSuppressed(var19);
                  }
               }

               throw var24;
            }

            if (var5 != null) {
               var5.close();
            }
         }

         if (var26 > 0 && (this.level == null || this.level.tickRateManager().runsNormally())) {
            this.drainedLatestTickGizmos = this.perTickGizmos.drainGizmos();
         }

         var3.pop();
      }

      this.window.setErrorSection("Render");
      TemporaryCollection var28 = this.levelExtractor.collectPerFrameMainThreadGizmos();

      try {
         var3.push("sound");
         this.soundManager.updateSource(this.gameRenderer.mainCamera());
         var3.popPush("mouse");
         this.mouseHandler.handleAccumulatedMovement();
      } catch (Throwable var23) {
         if (var28 != null) {
            try {
               var28.close();
            } catch (Throwable var18) {
               var23.addSuppressed(var18);
            }
         }

         throw var23;
      }

      if (var28 != null) {
         var28.close();
      }

      try {
         var3.popPush("frame");
         this.renderFrame(var1);
      } catch (Exception var21) {
         CrashReport var30 = CrashReport.forThrowable(var21, "Render Frame");
         CrashReportCategory var6 = var30.addCategory("Render Frame Details");
         NativeModuleLister.addCrashSection(var6);
         throw new ReportedException(var30);
      } finally {
         var3.pop();
      }

      this.window.setErrorSection("Post render");
      boolean var29 = this.pause;
      this.pause = this.hasSingleplayerServer() && this.gui.isPausing() && !this.singleplayerServer.isPublished();
      if (!var29 && this.pause) {
         this.soundManager.pauseAllExcept(new SoundSource[]{SoundSource.MUSIC, SoundSource.UI});
      }

      this.deltaTracker.updatePauseState(this.pause);
      this.deltaTracker.updateFrozenState(!this.isLevelRunningNormally());
   }

   public void resizeGui() {
      int var1 = this.window.calculateScale((Integer)this.options.guiScale().get(), this.isEnforceUnicode());
      this.window.setGuiScale(var1);
      if (this.gui.screen() != null) {
         this.gui.screen().resize(this.window.getGuiScaledWidth(), this.window.getGuiScaledHeight());
      }

      this.mouseHandler.setIgnoreFirstMove();
   }

   public boolean hasAltDown() {
      Window var1 = this.getWindow();
      return InputConstants.isKeyDown(var1, 342) || InputConstants.isKeyDown(var1, 346);
   }

   public void delayCrash(CrashReport var1) {
      super.delayCrash(this.fillReport(var1));
   }

   public static void saveReport(File var0, CrashReport var1) {
      saveReport(var0, var1, -1);
   }

   public static int saveReport(File var0, CrashReport var1, int var2) {
      Path var3 = var0.toPath().resolve("crash-reports");
      Path var4 = var3.resolve("crash-" + Util.getFilenameFormattedDateTime() + "-client.txt");

      try {
         Bootstrap.realStdoutPrintln(var1.getFriendlyReport(ReportType.CRASH));
      } catch (Throwable var10) {
         LOGGER.error("Failed to print exception", var10);
      }

      LOGGER.debug("Disabling console - remaining logs will be available only in log file");

      try {
         if (var1.getSaveFile() != null) {
            Bootstrap.realStdoutPrintln("#@!@# Game crashed! Crash report saved to: #@!@# " + var1.getSaveFile().toAbsolutePath());
            return var2;
         } else if (var1.saveToFile(var4, ReportType.CRASH)) {
            Bootstrap.realStdoutPrintln("#@!@# Game crashed! Crash report saved to: #@!@# " + var4.toAbsolutePath());
            return var2;
         } else {
            Bootstrap.realStdoutPrintln("#@?@# Game crashed! Crash report could not be saved. #@?@#");
            return -2;
         }
      } finally {
         Bootstrap.shutdownStdout();
      }
   }

   private void selfTest() {
      boolean var1 = false;
      BlockStateModelSet var2 = this.getModelManager().getBlockStateModelSet();
      BlockStateModel var3 = var2.missingModel();

      for (Block var5 : BuiltInRegistries.BLOCK) {
         UnmodifiableIterator var6 = var5.getStateDefinition().getPossibleStates().iterator();

         while (var6.hasNext()) {
            BlockState var7 = (BlockState)var6.next();
            if (var7.getRenderShape() == RenderShape.MODEL) {
               BlockStateModel var8 = var2.get(var7);
               if (var8 == var3) {
                  LOGGER.debug("Missing model for: {}", var7);
                  var1 = true;
               }
            }
         }
      }

      TextureAtlasSprite var13 = var3.particleMaterial().sprite();

      for (Block var15 : BuiltInRegistries.BLOCK) {
         UnmodifiableIterator var16 = var15.getStateDefinition().getPossibleStates().iterator();

         while (var16.hasNext()) {
            BlockState var17 = (BlockState)var16.next();
            TextureAtlasSprite var9 = var2.getParticleMaterial(var17).sprite();
            if (!var17.isAir() && var9 == var13) {
               LOGGER.debug("Missing particle icon for: {}", var17);
            }
         }
      }

      var1 |= TelemetryEventType.selfTest();
      var1 |= MenuScreens.selfTest();
      var1 |= EntityRenderers.validateRegistrations();
      if (var1) {
         throw new IllegalStateException("Your game data is foobar, fix the errors above!");
      }
   }

   public void pauseGame(boolean var1) {
      boolean var2 = this.hasSingleplayerServer() && !this.singleplayerServer.isPublished();
      this.gui.setPauseScreen(var1, var2);
   }

   private void fillUptime(CrashReportCategory var1) {
      var1.setDetail("JVM uptime", () -> formatSeconds(ManagementFactory.getRuntimeMXBean().getUptime() / 1000.0));
      var1.setDetail("Wall uptime", () -> formatSeconds((System.currentTimeMillis() - this.clientStartTimeMs) / 1000.0));
      var1.setDetail("High-res time", () -> formatSeconds(Util.getMillis() / 1000.0));
      var1.setDetail("Client ticks", () -> String.format(Locale.ROOT, "%d ticks / %.3fs", this.clientTickCount, this.clientTickCount / 20.0));
   }

   public boolean isPaused() {
      return this.pause;
   }

   protected boolean shouldRun(Runnable var1) {
      return true;
   }

   public int getFps() {
      return fps;
   }

   public Connection getPendingConnection() {
      return this.pendingConnection;
   }

   private void handler$bdc000$fabric_screen_api_v1$onScreenRemoveBecauseStopping/* $VF was: handler$bdc000$fabric-screen-api-v1$onScreenRemoveBecauseStopping */(
      CallbackInfo var1
   ) {
      ((Remove)ScreenEvents.remove(this.gui.screen()).invoker()).onRemove(this.gui.screen());
   }

   private void handler$zfp000$fabric_events_interaction_v0$injectUseEntityCallback/* $VF was: handler$zfp000$fabric-events-interaction-v0$injectUseEntityCallback */(
      CallbackInfo var1, InteractionHand var2, EntityHitResult var3, Entity var4
   ) {
      InteractionResult var5 = ((UseEntityCallback)UseEntityCallback.EVENT.invoker()).interact(this.player, this.player.level(), var2, var4, var3);
      if (var5 != InteractionResult.PASS) {
         if (var5.consumesAction()) {
            Vec3 var6 = var3.getLocation().subtract(var4.getX(), var4.getY(), var4.getZ());
            this.getConnection().send(new ServerboundInteractPacket(var4.getId(), var2, var6, this.player.isShiftKeyDown()));
         }

         if (var5 instanceof Success var7 && var7.swingSource() == SwingSource.CLIENT) {
            this.player.swing(var2);
         }

         var1.cancel();
      }
   }

   private void handler$zfp000$fabric_events_interaction_v0$injectDoAttackForCancelling/* $VF was: handler$zfp000$fabric-events-interaction-v0$injectDoAttackForCancelling */(
      CallbackInfoReturnable var1
   ) {
      if (this.attackCancelled) {
         var1.setReturnValue(false);
      }
   }

   private void handler$bdc000$fabric_screen_api_v1$beforeLoadingScreenTick/* $VF was: handler$bdc000$fabric-screen-api-v1$beforeLoadingScreenTick */(
      CallbackInfo var1
   ) {
      Screen var2 = this.gui.screen();
      this.guiExtensions.setTickingScreen(var2);
      ((BeforeTick)ScreenEvents.beforeTick(this.guiExtensions.getTickingScreen()).invoker()).beforeTick(this.guiExtensions.getTickingScreen());
   }

   private void handler$zil000$fabric_lifecycle_events_v1$afterClientLevelChange/* $VF was: handler$zil000$fabric-lifecycle-events-v1$afterClientLevelChange */(
      ClientLevel var1, boolean var2, CallbackInfo var3
   ) {
      if (var1 != null) {
         Minecraft var4 = this;
         ((AfterClientLevelChange)ClientLevelEvents.AFTER_CLIENT_LEVEL_CHANGE.invoker()).afterLevelChange(var4, var1);
      }
   }
}
