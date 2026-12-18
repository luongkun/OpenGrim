package net.minecraft.client.multiplayer;

import a.FI;
import a.Jx;
import a.Li;
import a.Rq;
import a.Y2;
import a.YD;
import a.Yc;
import a.su;
import b.b;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.hash.HashCode;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.llamalad7.mixinextras.sugar.impl.ref.generated.LocalRefImpl;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.lang.ref.WeakReference;
import java.time.Instant;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.caffeinemc.mods.sodium.client.render.chunk.map.ChunkTrackerHolder;
import net.fabricmc.fabric.api.attachment.v1.GlobalAttachments;
import net.fabricmc.fabric.api.attachment.v1.GlobalAttachmentsProvider;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientBlockEntityEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents.Unload;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents.AllowChat;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents.AllowCommand;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents.Chat;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents.ChatCanceled;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents.Command;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents.CommandCanceled;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents.ModifyChat;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents.ModifyCommand;
import net.fabricmc.fabric.api.event.lifecycle.v1.CommonLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.CommonLifecycleEvents.TagsLoaded;
import net.fabricmc.fabric.impl.attachment.AttachmentTargetImpl;
import net.fabricmc.fabric.impl.attachment.GlobalAttachmentsImpl;
import net.fabricmc.fabric.impl.command.client.ClientCommandInternals;
import net.fabricmc.fabric.impl.command.client.ClientSuggestionProviderExtensions;
import net.fabricmc.fabric.impl.command.client.ClientCommandInternals.LastReceivedCommandsPacketAccessor;
import net.fabricmc.fabric.impl.event.lifecycle.LoadedChunksCache;
import net.fabricmc.fabric.impl.networking.PacketListenerExtensions;
import net.fabricmc.fabric.impl.networking.client.ClientNetworkingImpl;
import net.fabricmc.fabric.impl.networking.client.ClientPlayNetworkAddon;
import net.fabricmc.fabric.impl.recipe.sync.client.SynchronizedClientRecipesSetter;
import net.fabricmc.fabric.mixin.command.client.ClientPacketListenerAccessor;
import net.minecraft.ChatFormatting;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.client.ClientClockManager;
import net.minecraft.client.ClientRecipeBook;
import net.minecraft.client.DebugQueryHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.ChatComponent.ChatMethod;
import net.minecraft.client.gui.components.ChatComponent.State;
import net.minecraft.client.gui.components.PopupScreen.Builder;
import net.minecraft.client.gui.components.toasts.RecipeToast;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.components.toasts.SystemToast.SystemToastId;
import net.minecraft.client.gui.screens.ConfirmLinkScreen;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.WinScreen;
import net.minecraft.client.gui.screens.DeathScreen.TitleConfirmScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen.Reason;
import net.minecraft.client.gui.screens.achievement.StatsScreen;
import net.minecraft.client.gui.screens.dialog.DialogConnectionAccess;
import net.minecraft.client.gui.screens.inventory.BookViewScreen;
import net.minecraft.client.gui.screens.inventory.CommandBlockEditScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.HorseInventoryScreen;
import net.minecraft.client.gui.screens.inventory.NautilusInventoryScreen;
import net.minecraft.client.gui.screens.inventory.TestInstanceBlockEditScreen;
import net.minecraft.client.gui.screens.inventory.BookViewScreen.BookAccess;
import net.minecraft.client.gui.screens.multiplayer.ServerReconfigScreen;
import net.minecraft.client.gui.screens.options.HasDifficultyReaction;
import net.minecraft.client.gui.screens.options.InWorldGameRulesScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeUpdateListener;
import net.minecraft.client.multiplayer.ClientLevel.ClientLevelData;
import net.minecraft.client.multiplayer.ClientPacketListener.1;
import net.minecraft.client.multiplayer.ClientPacketListener.2;
import net.minecraft.client.multiplayer.ClientPacketListener.3;
import net.minecraft.client.multiplayer.ClientPacketListener.CommandCheckResult;
import net.minecraft.client.particle.ItemPickupParticle;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.resources.sounds.BeeAggressiveSoundInstance;
import net.minecraft.client.resources.sounds.BeeFlyingSoundInstance;
import net.minecraft.client.resources.sounds.GuardianAttackSoundInstance;
import net.minecraft.client.resources.sounds.MinecartSoundInstance;
import net.minecraft.client.resources.sounds.SnifferSoundInstance;
import net.minecraft.client.resources.sounds.TickableSoundInstance;
import net.minecraft.client.waypoints.ClientWaypointManager;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.arguments.ArgumentSignatures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.SectionPos;
import net.minecraft.core.Registry.PendingTags;
import net.minecraft.core.RegistryAccess.Frozen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.TickablePacketListener;
import net.minecraft.network.HashedPatchMap.HashGenerator;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.LastSeenMessagesTracker;
import net.minecraft.network.chat.LocalChatSession;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.network.chat.MessageSignatureCache;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.PlayerChatMessage;
import net.minecraft.network.chat.RemoteChatSession;
import net.minecraft.network.chat.SignableCommand;
import net.minecraft.network.chat.SignedMessageBody;
import net.minecraft.network.chat.SignedMessageLink;
import net.minecraft.network.chat.LastSeenMessagesTracker.Update;
import net.minecraft.network.chat.RemoteChatSession.Data;
import net.minecraft.network.chat.SignedMessageChain.Encoder;
import net.minecraft.network.chat.numbers.NumberFormat;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketUtils;
import net.minecraft.network.protocol.common.ClientboundUpdateTagsPacket;
import net.minecraft.network.protocol.common.ServerboundClientInformationPacket;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.configuration.ConfigurationProtocols;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundAnimatePacket;
import net.minecraft.network.protocol.game.ClientboundAwardStatsPacket;
import net.minecraft.network.protocol.game.ClientboundBlockChangedAckPacket;
import net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.network.protocol.game.ClientboundBlockEventPacket;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.game.ClientboundChangeDifficultyPacket;
import net.minecraft.network.protocol.game.ClientboundChunkBatchFinishedPacket;
import net.minecraft.network.protocol.game.ClientboundChunkBatchStartPacket;
import net.minecraft.network.protocol.game.ClientboundChunksBiomesPacket;
import net.minecraft.network.protocol.game.ClientboundClearTitlesPacket;
import net.minecraft.network.protocol.game.ClientboundCommandSuggestionsPacket;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import net.minecraft.network.protocol.game.ClientboundContainerClosePacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetDataPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundCooldownPacket;
import net.minecraft.network.protocol.game.ClientboundCustomChatCompletionsPacket;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundDebugBlockValuePacket;
import net.minecraft.network.protocol.game.ClientboundDebugChunkValuePacket;
import net.minecraft.network.protocol.game.ClientboundDebugEntityValuePacket;
import net.minecraft.network.protocol.game.ClientboundDebugEventPacket;
import net.minecraft.network.protocol.game.ClientboundDebugSamplePacket;
import net.minecraft.network.protocol.game.ClientboundDeleteChatPacket;
import net.minecraft.network.protocol.game.ClientboundDisguisedChatPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityPositionSyncPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundForgetLevelChunkPacket;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.protocol.game.ClientboundGameRuleValuesPacket;
import net.minecraft.network.protocol.game.ClientboundGameTestHighlightPosPacket;
import net.minecraft.network.protocol.game.ClientboundHurtAnimationPacket;
import net.minecraft.network.protocol.game.ClientboundInitializeBorderPacket;
import net.minecraft.network.protocol.game.ClientboundLevelChunkPacketData;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.network.protocol.game.ClientboundLightUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundLightUpdatePacketData;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundLowDiskSpaceWarningPacket;
import net.minecraft.network.protocol.game.ClientboundMapItemDataPacket;
import net.minecraft.network.protocol.game.ClientboundMerchantOffersPacket;
import net.minecraft.network.protocol.game.ClientboundMountScreenOpenPacket;
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket;
import net.minecraft.network.protocol.game.ClientboundMoveMinecartPacket;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ClientboundOpenBookPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ClientboundOpenSignEditorPacket;
import net.minecraft.network.protocol.game.ClientboundPlaceGhostRecipePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerChatPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatEndPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatEnterPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatKillPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerLookAtPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerRotationPacket;
import net.minecraft.network.protocol.game.ClientboundProjectilePowerPacket;
import net.minecraft.network.protocol.game.ClientboundRecipeBookAddPacket;
import net.minecraft.network.protocol.game.ClientboundRecipeBookRemovePacket;
import net.minecraft.network.protocol.game.ClientboundRecipeBookSettingsPacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.network.protocol.game.ClientboundRemoveMobEffectPacket;
import net.minecraft.network.protocol.game.ClientboundResetScorePacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ClientboundRotateHeadPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSelectAdvancementsTabPacket;
import net.minecraft.network.protocol.game.ClientboundServerDataPacket;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetBorderCenterPacket;
import net.minecraft.network.protocol.game.ClientboundSetBorderLerpSizePacket;
import net.minecraft.network.protocol.game.ClientboundSetBorderSizePacket;
import net.minecraft.network.protocol.game.ClientboundSetBorderWarningDelayPacket;
import net.minecraft.network.protocol.game.ClientboundSetBorderWarningDistancePacket;
import net.minecraft.network.protocol.game.ClientboundSetCameraPacket;
import net.minecraft.network.protocol.game.ClientboundSetChunkCacheCenterPacket;
import net.minecraft.network.protocol.game.ClientboundSetChunkCacheRadiusPacket;
import net.minecraft.network.protocol.game.ClientboundSetCursorItemPacket;
import net.minecraft.network.protocol.game.ClientboundSetDefaultSpawnPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetDisplayObjectivePacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityLinkPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEquipmentPacket;
import net.minecraft.network.protocol.game.ClientboundSetExperiencePacket;
import net.minecraft.network.protocol.game.ClientboundSetHealthPacket;
import net.minecraft.network.protocol.game.ClientboundSetHeldSlotPacket;
import net.minecraft.network.protocol.game.ClientboundSetObjectivePacket;
import net.minecraft.network.protocol.game.ClientboundSetPassengersPacket;
import net.minecraft.network.protocol.game.ClientboundSetPlayerInventoryPacket;
import net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket;
import net.minecraft.network.protocol.game.ClientboundSetScorePacket;
import net.minecraft.network.protocol.game.ClientboundSetSimulationDistancePacket;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.network.protocol.game.ClientboundSoundEntityPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundStartConfigurationPacket;
import net.minecraft.network.protocol.game.ClientboundStopSoundPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.network.protocol.game.ClientboundTabListPacket;
import net.minecraft.network.protocol.game.ClientboundTagQueryPacket;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;
import net.minecraft.network.protocol.game.ClientboundTestInstanceBlockStatus;
import net.minecraft.network.protocol.game.ClientboundTickingStatePacket;
import net.minecraft.network.protocol.game.ClientboundTickingStepPacket;
import net.minecraft.network.protocol.game.ClientboundTrackedWaypointPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateAdvancementsPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateAttributesPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.network.protocol.game.ClientboundUpdateRecipesPacket;
import net.minecraft.network.protocol.game.CommonPlayerSpawnInfo;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundChatAckPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import net.minecraft.network.protocol.game.ServerboundChatSessionUpdatePacket;
import net.minecraft.network.protocol.game.ServerboundChunkBatchReceivedPacket;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket;
import net.minecraft.network.protocol.game.ServerboundConfigurationAcknowledgedPacket;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ServerboundPlayerLoadedPacket;
import net.minecraft.network.protocol.game.VecDeltaCodec;
import net.minecraft.network.protocol.game.ClientboundChunksBiomesPacket.ChunkBiomeData;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket.NodeBuilder;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket.Type;
import net.minecraft.network.protocol.game.ClientboundRecipeBookAddPacket.Entry;
import net.minecraft.network.protocol.game.ClientboundUpdateAttributesPacket.AttributeSnapshot;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket.Action;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.network.protocol.ping.ClientboundPongResponsePacket;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.PermissionSet;
import net.minecraft.server.permissions.Permission.Atom;
import net.minecraft.server.permissions.PermissionCheck.Require;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stat;
import net.minecraft.stats.StatsCounter;
import net.minecraft.tags.TagNetworkSerialization.NetworkPayload;
import net.minecraft.util.CommonLinks;
import net.minecraft.util.HashOps;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.SignatureValidator;
import net.minecraft.util.Crypt.SaltSupplier;
import net.minecraft.util.ProblemReporter.ScopedCollector;
import net.minecraft.util.debug.DebugValueAccess;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.TickRateManager;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.Leashable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.animal.bee.Bee;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.animal.nautilus.AbstractNautilus;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Guardian;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.ProfileKeyPair;
import net.minecraft.world.entity.player.ProfilePublicKey.ValidationException;
import net.minecraft.world.entity.projectile.hurtingprojectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.entity.vehicle.minecart.NewMinecartBehavior;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AbstractMountInventoryMenu;
import net.minecraft.world.inventory.HorseInventoryMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.world.inventory.NautilusInventoryMenu;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.crafting.RecipeAccess;
import net.minecraft.world.item.crafting.SelectableRecipe.SingleInputSet;
import net.minecraft.world.item.crafting.display.RecipeDisplayId;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.CommandBlockEntity;
import net.minecraft.world.level.block.entity.FuelValues;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.level.chunk.DataLayer;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.lighting.LevelLightEngine;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.ScoreAccess;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.criteria.ObjectiveCriteria;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class ClientPacketListener
   extends ClientCommonPacketListenerImpl
   implements ClientGamePacketListener,
   TickablePacketListener,
   PacketListenerExtensions,
   ClientPacketListenerAccessor,
   LastReceivedCommandsPacketAccessor,
   GlobalAttachmentsProvider {
   private static final Logger LOGGER = LogUtils.getLogger();
   private static final Component UNSECURE_SERVER_TOAST_TITLE = Component.translatable("multiplayer.unsecureserver.toast.title");
   private static final Component UNSERURE_SERVER_TOAST = Component.translatable("multiplayer.unsecureserver.toast");
   private static final Component INVALID_PACKET = Component.translatable("multiplayer.disconnect.invalid_packet");
   private static final Component RECONFIGURE_SCREEN_MESSAGE = Component.translatable("connect.reconfiguring");
   private static final Component BAD_CHAT_INDEX = Component.translatable("multiplayer.disconnect.bad_chat_index");
   private static final Component COMMAND_SEND_CONFIRM_TITLE = Component.translatable("multiplayer.confirm_command.title");
   private static final Component BUTTON_RUN_COMMAND = Component.translatable("multiplayer.confirm_command.run_command");
   private static final Component BUTTON_SUGGEST_COMMAND = Component.translatable("multiplayer.confirm_command.suggest_command");
   private static final int PENDING_OFFSET_THRESHOLD = 64;
   public static final int TELEPORT_INTERPOLATION_THRESHOLD = 64;
   private static final Permission RESTRICTED_COMMAND = Atom.create("client/commands/restricted");
   private static final PermissionCheck RESTRICTED_COMMAND_CHECK = new Require(RESTRICTED_COMMAND);
   private static final PermissionSet ALLOW_RESTRICTED_COMMANDS = var0 -> var0.equals(RESTRICTED_COMMAND);
   private static final NodeBuilder<ClientSuggestionProvider> COMMAND_NODE_BUILDER = new 1();
   private final GameProfile localGameProfile;
   private ClientLevel level;
   private ClientLevelData levelData;
   private final Map<UUID, PlayerInfo> playerInfoMap;
   private final Set<PlayerInfo> listedPlayers;
   private final ClientAdvancements advancements;
   private final ClientSuggestionProvider suggestionsProvider;
   private final ClientSuggestionProvider restrictedSuggestionsProvider;
   private final DebugQueryHandler debugQueryHandler;
   private int serverChunkRadius;
   private int serverSimulationDistance;
   private final RandomSource random;
   private CommandDispatcher<ClientSuggestionProvider> commands;
   private ClientRecipeContainer recipes;
   private Set<ResourceKey<Level>> levels;
   private final Frozen registryAccess;
   private final FeatureFlagSet enabledFeatures;
   private final PotionBrewing potionBrewing;
   private FuelValues fuelValues;
   private final HashGenerator decoratedHashOpsGenerator;
   private OptionalInt removedPlayerVehicleId;
   private LocalChatSession chatSession;
   private Encoder signedMessageEncoder;
   private int nextChatIndex;
   private LastSeenMessagesTracker lastSeenMessages;
   private MessageSignatureCache messageSignatureCache;
   private CompletableFuture<Optional<ProfileKeyPair>> keyPairFuture;
   private ClientInformation remoteClientInformation;
   private final ChunkBatchSizeCalculator chunkBatchSizeCalculator;
   private final PingDebugMonitor pingDebugMonitor;
   private final ClientDebugSubscriber debugSubscriber;
   private LevelLoadTracker levelLoadTracker;
   private boolean serverEnforcesSecureChat;
   private boolean onlineMode;
   private volatile boolean closed;
   private final Scoreboard scoreboard;
   private final ClientWaypointManager waypointManager;
   private final ClientClockManager clockManager;
   private final SessionSearchTrees searchTrees;
   private final List<WeakReference<CacheSlot<?, ?>>> cacheSlots;
   private boolean clientLoaded;
   private ClientPlayNetworkAddon addon;
   private ClientboundCommandsPacket lastReceivedCommandsPacket = null;
   private GlobalAttachmentsImpl globalAttachments;

   public ClientPacketListener(Minecraft var1, Connection var2, CommonListenerCookie var3) {
      super(var1, var2, var3);
      this.playerInfoMap = Maps.newHashMap();
      this.listedPlayers = new ReferenceOpenHashSet();
      this.debugQueryHandler = new DebugQueryHandler(this);
      this.serverChunkRadius = 3;
      this.serverSimulationDistance = 3;
      this.random = RandomSource.createThreadSafe();
      this.commands = new CommandDispatcher();
      this.recipes = new ClientRecipeContainer(Map.of(), SingleInputSet.empty());
      this.removedPlayerVehicleId = OptionalInt.empty();
      this.signedMessageEncoder = Encoder.UNSIGNED;
      this.lastSeenMessages = new LastSeenMessagesTracker(20);
      this.messageSignatureCache = MessageSignatureCache.createDefault();
      this.chunkBatchSizeCalculator = new ChunkBatchSizeCalculator();
      this.scoreboard = new Scoreboard();
      this.waypointManager = new ClientWaypointManager();
      this.searchTrees = new SessionSearchTrees();
      this.cacheSlots = new ArrayList<>();
      this.localGameProfile = var3.localGameProfile();
      this.registryAccess = var3.receivedRegistries();
      RegistryOps var4 = this.registryAccess.createSerializationContext(HashOps.CRC32C_INSTANCE);
      this.decoratedHashOpsGenerator = var1x -> ((HashCode)var1x.encodeValue(var4)
            .getOrThrow(var1xx -> new IllegalArgumentException("Failed to hash " + var1x + ": " + var1xx)))
         .asInt();
      this.enabledFeatures = var3.enabledFeatures();
      this.advancements = new ClientAdvancements(var1, this.telemetryManager);
      PermissionSet var5 = var1x -> {
         LocalPlayer var2x = var1.player;
         return var2x != null && var2x.permissions().hasPermission(var1x);
      };
      this.suggestionsProvider = new ClientSuggestionProvider(this, var1, var5.union(ALLOW_RESTRICTED_COMMANDS));
      this.restrictedSuggestionsProvider = new ClientSuggestionProvider(this, var1, PermissionSet.NO_PERMISSIONS);
      this.pingDebugMonitor = new PingDebugMonitor(this, var1.getDebugOverlay().getPingLogger());
      this.debugSubscriber = new ClientDebugSubscriber(this, var1.getDebugOverlay());
      if (var3.chatState() != null) {
         var1.gui.hud.getChat().restoreState(var3.chatState());
      }

      this.potionBrewing = PotionBrewing.bootstrap(this.enabledFeatures);
      this.fuelValues = FuelValues.vanillaBurnTimes(var3.receivedRegistries(), this.enabledFeatures);
      this.levelLoadTracker = var3.levelLoadTracker();
      this.clockManager = new ClientClockManager();
      this.handler$zkp004$fabric_networking_api_v1$initAddon/* $VF was: handler$zkp004$fabric-networking-api-v1$initAddon */(null);
      this.handler$zbd000$fabric_command_api_v2$init/* $VF was: handler$zbd000$fabric-command-api-v2$init */(var1, var2, var3, null);
      this.handler$zdh001$fabric_data_attachment_api_v1$initGlobalAttachments/* $VF was: handler$zdh001$fabric-data-attachment-api-v1$initGlobalAttachments */(
         null
      );
   }

   public void close() {
      this.closed = true;
      this.clearLevel();
      this.telemetryManager.onDisconnect();
   }

   public ServerData getServerData() {
      return this.serverData;
   }

   @Override
   public Connection getConnection() {
      return this.connection;
   }

   public void tick() {
      if (this.chatSession != null && this.minecraft.getProfileKeyPairManager().shouldRefreshKeyPair()) {
         this.prepareKeyPair();
      }

      if (this.keyPairFuture != null && this.keyPairFuture.isDone()) {
         this.keyPairFuture.join().ifPresent(this::setKeyPair);
         this.keyPairFuture = null;
      }

      this.sendDeferredPackets();
      if (this.minecraft.getDebugOverlay().showNetworkCharts()) {
         this.pingDebugMonitor.tick();
      }

      if (this.level != null) {
         this.debugSubscriber.tick(this.level.getGameTime());
      }

      this.telemetryManager.tick();
      if (this.levelLoadTracker != null) {
         this.levelLoadTracker.tickClientLoad();
         if (this.levelLoadTracker.isLevelReady()) {
            this.notifyPlayerLoaded();
            this.levelLoadTracker = null;
         }
      }
   }

   public Set<ResourceKey<Level>> levels() {
      return this.levels;
   }

   public ClientLevel getLevel() {
      return this.level;
   }

   private void handler$zbd000$fabric_command_api_v2$onGameJoin/* $VF was: handler$zbd000$fabric-command-api-v2$onGameJoin */(
      ClientboundLoginPacket var1, CallbackInfo var2
   ) {
      CommandDispatcher var3 = new CommandDispatcher();
      ClientCommandInternals.setActiveDispatcher(var3);
      ((ClientCommandRegistrationCallback)ClientCommandRegistrationCallback.EVENT.invoker())
         .register(var3, CommandBuildContext.simple(this.registryAccess, this.enabledFeatures));
      ClientCommandInternals.finalizeInit();
   }

   private void handler$zih001$fabric_lifecycle_events_v1$onGameJoin/* $VF was: handler$zih001$fabric-lifecycle-events-v1$onGameJoin */(
      ClientboundLoginPacket var1, CallbackInfo var2
   ) {
      if (this.level != null) {
         for (Entity var4 : this.level.entitiesForRendering()) {
            ((Unload)ClientEntityEvents.ENTITY_UNLOAD.invoker()).onUnload(var4, this.level);
         }

         for (LevelChunk var8 : ((LoadedChunksCache)this.level).fabric_getLoadedChunks()) {
            for (BlockEntity var6 : var8.getBlockEntities().values()) {
               ((net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientBlockEntityEvents.Unload)ClientBlockEntityEvents.BLOCK_ENTITY_UNLOAD.invoker())
                  .onUnload(var6, this.level);
            }
         }
      }
   }

   private void handler$zkp004$fabric_networking_api_v1$initAddon/* $VF was: handler$zkp004$fabric-networking-api-v1$initAddon */(CallbackInfo var1) {
      this.addon = new ClientPlayNetworkAddon(this, this.minecraft);
      ClientNetworkingImpl.setClientPlayAddon(this.addon);
      this.addon.lateInit();
   }

   private void handler$zih000$fabric_lifecycle_events_v1$onClearLevel/* $VF was: handler$zih000$fabric-lifecycle-events-v1$onClearLevel */(CallbackInfo var1) {
      if (this.level != null) {
         for (Entity var3 : this.level.entitiesForRendering()) {
            ((Unload)ClientEntityEvents.ENTITY_UNLOAD.invoker()).onUnload(var3, this.level);
         }

         for (LevelChunk var7 : ((LoadedChunksCache)this.level).fabric_getLoadedChunks()) {
            for (BlockEntity var5 : var7.getBlockEntities().values()) {
               ((net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientBlockEntityEvents.Unload)ClientBlockEntityEvents.BLOCK_ENTITY_UNLOAD.invoker())
                  .onUnload(var5, this.level);
            }
         }
      }
   }

   private void handler$zbd000$fabric_command_api_v2$onSendCommand/* $VF was: handler$zbd000$fabric-command-api-v2$onSendCommand */(
      String var1, CallbackInfo var2
   ) {
      if (ClientCommandInternals.executeCommand(var1, (FabricClientCommandSource)this.suggestionsProvider, null)) {
         var2.cancel();
      }
   }

   private void handler$zbd000$fabric_command_api_v2$onSendCommand/* $VF was: handler$zbd000$fabric-command-api-v2$onSendCommand */(
      String var1, Screen var2, CallbackInfo var3
   ) {
      if (ClientCommandInternals.executeCommand(
         var1, (FabricClientCommandSource)this.suggestionsProvider, (FabricClientCommandSource)this.restrictedSuggestionsProvider
      )) {
         var3.cancel();
      }
   }

   private void handler$zbd000$fabric_command_api_v2$onOnCommandTree/* $VF was: handler$zbd000$fabric-command-api-v2$onOnCommandTree */(
      ClientboundCommandsPacket var1, CallbackInfo var2
   ) {
      ClientCommandInternals.addCommands(this.commands, (FabricClientCommandSource)this.suggestionsProvider);
   }

   private void handler$zih000$fabric_lifecycle_events_v1$invokeTagsLoaded/* $VF was: handler$zih000$fabric-lifecycle-events-v1$invokeTagsLoaded */(
      ClientboundUpdateTagsPacket var1, CallbackInfo var2
   ) {
      ((TagsLoaded)CommonLifecycleEvents.TAGS_LOADED.invoker()).onTagsLoaded(this.registryAccess, true);
   }

   private void handler$zih000$fabric_lifecycle_events_v1$onPlayerRespawn/* $VF was: handler$zih000$fabric-lifecycle-events-v1$onPlayerRespawn */(
      ClientboundRespawnPacket var1, CallbackInfo var2
   ) {
      if (this.level != null) {
         for (Entity var4 : this.level.entitiesForRendering()) {
            ((Unload)ClientEntityEvents.ENTITY_UNLOAD.invoker()).onUnload(var4, this.level);
         }

         for (LevelChunk var8 : ((LoadedChunksCache)this.level).fabric_getLoadedChunks()) {
            for (BlockEntity var6 : var8.getBlockEntities().values()) {
               ((net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientBlockEntityEvents.Unload)ClientBlockEntityEvents.BLOCK_ENTITY_UNLOAD.invoker())
                  .onUnload(var6, this.level);
            }
         }
      }
   }

   public boolean isAcceptingMessages() {
      return this.connection.isConnected() && !this.closed;
   }

   public boolean onlineMode() {
      return this.onlineMode;
   }

   public FeatureFlagSet enabledFeatures() {
      return this.enabledFeatures;
   }

   public GlobalAttachments globalAttachments() {
      return this.globalAttachments;
   }

   public RecipeAccess recipes() {
      return this.recipes;
   }

   private void handler$zdh001$fabric_data_attachment_api_v1$initGlobalAttachments/* $VF was: handler$zdh001$fabric-data-attachment-api-v1$initGlobalAttachments */(
      CallbackInfo var1
   ) {
      this.globalAttachments = new GlobalAttachmentsImpl(null);
   }

   private void handler$zkp000$fabric_networking_api_v1$handleServerPlayReady/* $VF was: handler$zkp000$fabric-networking-api-v1$handleServerPlayReady */(
      ClientboundLoginPacket var1, CallbackInfo var2
   ) {
      this.addon.onServerReady();
   }

   private void wrapOperation$zmm000$fabric_recipe_api_v1$copyPreviousRecipes/* $VF was: wrapOperation$zmm000$fabric-recipe-api-v1$copyPreviousRecipes */(
      ClientPacketListener var1, ClientRecipeContainer var2, Operation var3
   ) {
      ((SynchronizedClientRecipesSetter)var2).fabric_setSynchronizedClientRecipes(this.recipes.getSynchronizedRecipes());
      var3.call(new Object[]{var1, var2});
   }

   private void handler$zbd000$fabric_command_api_v2$setLastReceivedCommandsPacket/* $VF was: handler$zbd000$fabric-command-api-v2$setLastReceivedCommandsPacket */(
      ClientboundCommandsPacket var1, CallbackInfo var2
   ) {
      this.lastReceivedCommandsPacket = var1;
   }

   private void handler$zjd000$fabric_message_api_v1$fabric_allowSendCommandMessage/* $VF was: handler$zjd000$fabric-message-api-v1$fabric_allowSendCommandMessage */(
      String var1, CallbackInfo var2, LocalRef var3
   ) {
      if (((AllowCommand)ClientSendMessageEvents.ALLOW_COMMAND.invoker()).allowSendCommandMessage((String)var3.get())) {
         var3.set(((ModifyCommand)ClientSendMessageEvents.MODIFY_COMMAND.invoker()).modifySendCommandMessage((String)var3.get()));
         ((Command)ClientSendMessageEvents.COMMAND.invoker()).onSendCommandMessage((String)var3.get());
      } else {
         ((CommandCanceled)ClientSendMessageEvents.COMMAND_CANCELED.invoker()).onSendCommandMessageCanceled((String)var3.get());
         var2.cancel();
      }
   }

   private void handler$zjd000$fabric_message_api_v1$fabric_allowSendChatMessage/* $VF was: handler$zjd000$fabric-message-api-v1$fabric_allowSendChatMessage */(
      String var1, CallbackInfo var2, LocalRef var3
   ) {
      if (((AllowChat)ClientSendMessageEvents.ALLOW_CHAT.invoker()).allowSendChatMessage((String)var3.get())) {
         var3.set(((ModifyChat)ClientSendMessageEvents.MODIFY_CHAT.invoker()).modifySendChatMessage((String)var3.get()));
         ((Chat)ClientSendMessageEvents.CHAT.invoker()).onSendChatMessage((String)var3.get());
      } else {
         ((ChatCanceled)ClientSendMessageEvents.CHAT_CANCELED.invoker()).onSendChatMessageCanceled((String)var3.get());
         var2.cancel();
      }
   }

   public ClientPlayNetworkAddon getAddon() {
      return this.addon;
   }

   private void handler$zbd000$fabric_command_api_v2$init/* $VF was: handler$zbd000$fabric-command-api-v2$init */(
      Minecraft var1, Connection var2, CommonListenerCookie var3, CallbackInfo var4
   ) {
      ((ClientSuggestionProviderExtensions)this.suggestionsProvider).fabric_markAttended();
   }

   public void handleProjectilePowerPacket(ClientboundProjectilePowerPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (this.level.getEntity(var1.getId()) instanceof AbstractHurtingProjectile var3) {
         var3.accelerationPower = var1.getAccelerationPower();
      }
   }

   private Reason determineLevelLoadingReason(boolean var1, ResourceKey<Level> var2, ResourceKey<Level> var3) {
      Reason var4 = Reason.OTHER;
      if (!var1) {
         if (var2 == Level.NETHER || var3 == Level.NETHER) {
            var4 = Reason.NETHER_PORTAL;
         } else if (var2 == Level.END || var3 == Level.END) {
            var4 = Reason.END_PORTAL;
         }
      }

      return var4;
   }

   public void handleCustomChatCompletions(ClientboundCustomChatCompletionsPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.suggestionsProvider.modifyCustomCompletions(var1.action(), var1.entries());
   }

   private void handler$bfm000$sodium$onChunkUnloadPacket(ClientboundForgetLevelChunkPacket var1, CallbackInfo var2) {
      ChunkTrackerHolder.get(this.level).onChunkStatusRemoved(var1.pos().x(), var1.pos().z(), 3);
   }

   public void handleSetEntityPassengersPacket(ClientboundSetPassengersPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.level.getEntity(var1.getVehicle());
      if (var2 == null) {
         LOGGER.warn("Received passengers for unknown entity");
      } else {
         boolean var3 = var2.hasIndirectPassenger(this.minecraft.player);
         var2.ejectPassengers();

         for (int var7 : var1.getPassengers()) {
            Entity var8 = this.level.getEntity(var7);
            if (var8 != null) {
               var8.startRiding(var2, true, false);
               if (var8 == this.minecraft.player) {
                  this.removedPlayerVehicleId = OptionalInt.empty();
                  if (!var3) {
                     if (var2 instanceof AbstractBoat) {
                        this.minecraft.player.yRotO = var2.getYRot();
                        this.minecraft.player.setYRot(var2.getYRot());
                        this.minecraft.player.setYHeadRot(var2.getYRot());
                     }

                     MutableComponent var9 = Component.translatable("mount.onboard", new Object[]{this.minecraft.options.keyShift.getTranslatedKeyMessage()});
                     this.minecraft.gui.hud.setOverlayMessage(var9, false);
                     this.minecraft.getNarrator().saySystemNow(var9);
                  }
               }
            }
         }
      }
   }

   public void handleSetBorderWarningDistance(ClientboundSetBorderWarningDistancePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.level.getWorldBorder().setWarningBlocks(var1.getWarningBlocks());
   }

   private void openSignedCommandSendConfirmationWindow(String var1, String var2, Screen var3) {
      boolean var4 = var3 == null && this.minecraft.player != null && this.minecraft.player.chatAbilities().canSendCommands();
      if (var4) {
         this.openSendConfirmationWindow(var1, var2, BUTTON_SUGGEST_COMMAND, () -> this.minecraft.gui.openChatAndAddText(ChatMethod.COMMAND, var1));
      } else {
         this.openSendConfirmationWindow(var1, var2, CommonComponents.GUI_COPY_TO_CLIPBOARD, () -> {
            this.minecraft.keyboardHandler.setClipboard("/" + var1);
            this.minecraft.gui.setScreen(var3);
         });
      }
   }

   private static boolean setValuesFromPositionPacket(PositionMoveRotation var0, Set<Relative> var1, Entity var2, boolean var3) {
      PositionMoveRotation var4 = PositionMoveRotation.of(var2);
      PositionMoveRotation var5 = PositionMoveRotation.calculateAbsolute(var4, var0, var1);
      boolean var6 = var4.position().distanceToSqr(var5.position()) > 4096.0;
      if (var3 && !var6) {
         var2.moveOrInterpolateTo(var5.position(), var5.yRot(), var5.xRot());
         var2.setDeltaMovement(var5.deltaMovement());
         return true;
      } else {
         var2.setPos(var5.position());
         var2.setDeltaMovement(var5.deltaMovement());
         var2.setYRot(var5.yRot());
         var2.setXRot(var5.xRot());
         PositionMoveRotation var7 = new PositionMoveRotation(var2.oldPosition(), Vec3.ZERO, var2.yRotO, var2.xRotO);
         PositionMoveRotation var8 = PositionMoveRotation.calculateAbsolute(var7, var0, var1);
         var2.setOldPosAndRot(var8.position(), var8.yRot(), var8.xRot());
         return false;
      }
   }

   public void handleSelectAdvancementsTab(ClientboundSelectAdvancementsTabPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Identifier var2 = var1.getTab();
      if (var2 == null) {
         this.advancements.setSelectedTab(null, false);
      } else {
         AdvancementHolder var3 = this.advancements.get(var2);
         this.advancements.setSelectedTab(var3, false);
      }
   }

   public void handleSetBorderWarningDelay(ClientboundSetBorderWarningDelayPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.level.getWorldBorder().setWarningTime(var1.getWarningDelay());
   }

   public void handleUpdateAdvancementsPacket(ClientboundUpdateAdvancementsPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.advancements.update(var1);
   }

   public void handleSetSimulationDistance(ClientboundSetSimulationDistancePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.serverSimulationDistance = var1.simulationDistance();
      this.level.setServerSimulationDistance(this.serverSimulationDistance);
   }

   public void handleTestInstanceBlockStatus(ClientboundTestInstanceBlockStatus var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (this.minecraft.gui.screen() instanceof TestInstanceBlockEditScreen var2) {
         var2.setStatus(var1.status(), var1.size());
      }
   }

   private void handler$bfm000$sodium$onLightDataReceived(int var1, int var2, ClientboundLightUpdatePacketData var3, boolean var4, CallbackInfo var5) {
      ChunkTrackerHolder.get(this.level).onChunkStatusAdded(var1, var2, 2);
   }

   private void openCommandSendConfirmationWindow(String var1, String var2, Screen var3) {
      this.openSendConfirmationWindow(var1, var2, BUTTON_RUN_COMMAND, () -> {
         this.send(new ServerboundChatCommandPacket(var1));
         this.minecraft.gui.setScreen(var3);
      });
   }

   public ClientboundCommandsPacket fabric_api$getLastReceivedCommandsPacket() {
      return this.lastReceivedCommandsPacket;
   }

   public HashGenerator decoratedHashOpsGenenerator() {
      return this.decoratedHashOpsGenerator;
   }

   public Runnable getPlayerCompiledSectionCallback() {
      return this.levelLoadTracker != null ? this.levelLoadTracker.getPlayerCompiledSectionCallback() : null;
   }

   public Frozen registryAccess() {
      return this.registryAccess;
   }

   public void handleDamageEvent(ClientboundDamageEventPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.level.getEntity(var1.entityId());
      if (var2 != null) {
         var2.handleDamageEvent(var1.getSource(this.level));
      }
   }

   public void handleEntityEvent(ClientboundEntityEventPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = var1.getEntity(this.level);
      if (var2 != null) {
         switch (var1.getEventId()) {
            case 21:
               this.minecraft.getSoundManager().play(new GuardianAttackSoundInstance((Guardian)var2));
               break;
            case 35:
               byte var3 = 40;
               this.minecraft.particleEngine.createTrackingEmitter(var2, ParticleTypes.TOTEM_OF_UNDYING, 30);
               this.level.playLocalSound(var2.getX(), var2.getY(), var2.getZ(), SoundEvents.TOTEM_USE, var2.getSoundSource(), 1.0F, 1.0F, false);
               if (var2 == this.minecraft.player) {
                  this.minecraft.gameRenderer.displayItemActivation(findTotem(this.minecraft.player));
               }
               break;
            case 63:
               this.minecraft.getSoundManager().play(new SnifferSoundInstance((Sniffer)var2));
               break;
            default:
               var2.handleEntityEvent(var1.getEventId());
         }
      }
   }

   public ClientWaypointManager getWaypointManager() {
      return this.waypointManager;
   }

   public void prepareKeyPair() {
      this.keyPairFuture = this.minecraft.getProfileKeyPairManager().prepareKeyPair();
   }

   // $VF: Unable to simplify switch-on-enum, as the enum class was not able to be found.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void sendUnattendedCommand(String var1, Screen var2) {
      CallbackInfo var3 = new CallbackInfo("sendUnattendedCommand", true);
      this.handler$zbd000$fabric_command_api_v2$onSendCommand/* $VF was: handler$zbd000$fabric-command-api-v2$onSendCommand */(var1, var2, var3);
      if (!var3.isCancelled()) {
         switch (this.verifyCommand(var1).ordinal()) {
            case 0:
               this.send(new ServerboundChatCommandPacket(var1));
               this.minecraft.gui.setScreen(var2);
               break;
            case 1:
               this.openCommandSendConfirmationWindow(var1, "multiplayer.confirm_command.parse_errors", var2);
               break;
            case 2:
               this.openSignedCommandSendConfirmationWindow(var1, "multiplayer.confirm_command.signature_required", var2);
               break;
            case 3:
               this.openCommandSendConfirmationWindow(var1, "multiplayer.confirm_command.permissions_required", var2);
         }
      }
   }

   public GameProfile getLocalGameProfile() {
      return this.localGameProfile;
   }

   public PotionBrewing potionBrewing() {
      return this.potionBrewing;
   }

   public ClientClockManager clockManager() {
      return this.clockManager;
   }

   public FuelValues fuelValues() {
      return this.fuelValues;
   }

   public Scoreboard scoreboard() {
      return this.scoreboard;
   }

   private boolean enforcesSecureChat() {
      return this.minecraft.services().canValidateProfileKeys() && this.serverEnforcesSecureChat;
   }

   public CommandDispatcher<ClientSuggestionProvider> getCommands() {
      return this.commands;
   }

   public boolean hasClientLoaded() {
      return this.clientLoaded;
   }

   private <T> PendingTags<T> updateTags(ResourceKey<? extends Registry<? extends T>> var1, NetworkPayload var2) {
      Registry var3 = this.registryAccess.lookupOrThrow(var1);
      return var3.prepareTagReload(var2.resolve(var3));
   }

   private static ItemStack findTotem(Player var0) {
      for (InteractionHand var4 : InteractionHand.values()) {
         ItemStack var5 = var0.getItemInHand(var4);
         if (var5.has(DataComponents.DEATH_PROTECTION)) {
            return var5;
         }
      }

      return new ItemStack(Items.TOTEM_OF_UNDYING);
   }

   private void setKeyPair(ProfileKeyPair var1) {
      if (this.minecraft.isLocalPlayer(this.localGameProfile.id())) {
         if (this.chatSession == null || !this.chatSession.keyPair().equals(var1)) {
            this.chatSession = LocalChatSession.create(var1);
            this.signedMessageEncoder = this.chatSession.createMessageEncoder(this.localGameProfile.id());
            this.send(new ServerboundChatSessionUpdatePacket(this.chatSession.asRemote().asData()));
         }
      }
   }

   public void sendChat(String var1) {
      b var9 = new b(true);
      var1 = var1;
      Y2 var10 = new Y2(var1);
      var10.R();
      if (var10.w()) {
         var9.c(true);
      }

      if (!var9.a()) {
         CallbackInfo var7 = new CallbackInfo("sendChat", true);
         LocalRefImpl var8 = new LocalRefImpl();
         var8.init(var1);
         this.handler$zjd000$fabric_message_api_v1$fabric_allowSendChatMessage/* $VF was: handler$zjd000$fabric-message-api-v1$fabric_allowSendChatMessage */(
            var1, var7, var8
         );
         var1 = (String)var8.dispose();
         if (!var7.isCancelled()) {
            Instant var2 = Instant.now();
            long var3 = SaltSupplier.getLong();
            Update var5 = this.lastSeenMessages.generateAndApplyUpdate();
            MessageSignature var6 = this.signedMessageEncoder.pack(new SignedMessageBody(var1, var2, var3, var5.lastSeen()));
            this.send(new ServerboundChatPacket(var1, var2, var3, var6, var5.update()));
         }
      }
   }

   public void sendCommand(String var1) {
      CallbackInfo var8 = new CallbackInfo("sendCommand", true);
      LocalRefImpl var9 = new LocalRefImpl();
      var9.init(var1);
      this.handler$zjd000$fabric_message_api_v1$fabric_allowSendCommandMessage/* $VF was: handler$zjd000$fabric-message-api-v1$fabric_allowSendCommandMessage */(
         var1, var8, var9
      );
      var1 = (String)var9.dispose();
      if (!var8.isCancelled()) {
         CallbackInfo var10 = new CallbackInfo("sendCommand", true);
         this.handler$zbd000$fabric_command_api_v2$onSendCommand/* $VF was: handler$zbd000$fabric-command-api-v2$onSendCommand */(var1, var10);
         if (!var10.isCancelled()) {
            SignableCommand var2 = SignableCommand.of(this.commands.parse(var1, this.suggestionsProvider));
            if (var2.arguments().isEmpty()) {
               this.send(new ServerboundChatCommandPacket(var1));
            } else {
               Instant var3 = Instant.now();
               long var4 = SaltSupplier.getLong();
               Update var6 = this.lastSeenMessages.generateAndApplyUpdate();
               ArgumentSignatures var7 = ArgumentSignatures.signCommand(var2, var5 -> {
                  SignedMessageBody var6x = new SignedMessageBody(var5, var3, var4, var6.lastSeen());
                  return this.signedMessageEncoder.pack(var6x);
               });
               this.send(new ServerboundChatCommandSignedPacket(var1, var3, var4, var7, var6.update()));
            }
         }
      }
   }

   public void broadcastClientInformation(ClientInformation var1) {
      if (!var1.equals(this.remoteClientInformation)) {
         this.send(new ServerboundClientInformationPacket(var1));
         this.remoteClientInformation = var1;
      }
   }

   public void markMessageAsProcessed(MessageSignature var1, boolean var2) {
      if (this.lastSeenMessages.addPending(var1, var2) && this.lastSeenMessages.offset() > 64) {
         this.sendChatAcknowledgement();
      }
   }

   private static boolean isValidCommand(ParseResults<?> var0) {
      return !var0.getReader().canRead() && var0.getExceptions().isEmpty() && var0.getContext().getLastChild().getCommand() != null;
   }

   private void notifyPlayerLoaded() {
      if (!this.hasClientLoaded()) {
         this.connection.send(new ServerboundPlayerLoadedPacket());
         this.setClientLoaded(true);
      }
   }

   private CommandCheckResult verifyCommand(String var1) {
      ParseResults var2 = this.commands.parse(var1, this.suggestionsProvider);
      if (!isValidCommand(var2)) {
         return CommandCheckResult.PARSE_ERRORS;
      }

      if (SignableCommand.hasSignableArguments(var2)) {
         return CommandCheckResult.SIGNATURE_REQUIRED;
      }

      ParseResults var3 = this.commands.parse(var1, this.restrictedSuggestionsProvider);
      return !isValidCommand(var3) ? CommandCheckResult.PERMISSIONS_REQUIRED : CommandCheckResult.NO_ISSUES;
   }

   @Override
   protected DialogConnectionAccess createDialogAccess() {
      return new 2(this);
   }

   public boolean isFeatureEnabled(FeatureFlagSet var1) {
      return var1.isSubsetOf(this.enabledFeatures());
   }

   private void openSendConfirmationWindow(String var1, String var2, Component var3, Runnable var4) {
      Screen var5 = this.minecraft.gui.screen();
      this.minecraft
         .gui
         .setScreen(
            new ConfirmScreen(
               var3x -> {
                  if (var3x) {
                     var4.run();
                  } else {
                     this.minecraft.gui.setScreen(var5);
                  }
               },
               COMMAND_SEND_CONFIRM_TITLE,
               Component.translatable(var2, new Object[]{Component.literal(var1).withStyle(ChatFormatting.YELLOW)}),
               var3,
               var5 != null ? CommonComponents.GUI_BACK : CommonComponents.GUI_CANCEL
            )
         );
   }

   public PlayerInfo getPlayerInfoIgnoreCase(String var1) {
      for (PlayerInfo var3 : this.playerInfoMap.values()) {
         if (var3.getProfile().name().equalsIgnoreCase(var1)) {
            return var3;
         }
      }

      return null;
   }

   public DebugQueryHandler getDebugQueryHandler() {
      return this.debugQueryHandler;
   }

   public DebugValueAccess createDebugValueAccess() {
      return this.debugSubscriber.createDebugValueAccess(this.level);
   }

   @Override
   public void handleCustomPayload(CustomPacketPayload var1) {
      this.handleUnknownCustomPayload(var1);
   }

   public void handleBlockChangedAck(ClientboundBlockChangedAckPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.level.handleBlockChangedAck(var1.sequence());
   }

   public void registerForCleaning(CacheSlot<?, ?> var1) {
      this.cacheSlots.add(new WeakReference<>(var1));
   }

   public void handleTickingStep(ClientboundTickingStepPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (this.minecraft.level != null) {
         TickRateManager var2 = this.minecraft.level.tickRateManager();
         var2.setFrozenTicksToRun(var1.tickSteps());
      }
   }

   public ClientSuggestionProvider getSuggestionsProvider() {
      return this.suggestionsProvider;
   }

   private void startWaitingForNewLevel(LocalPlayer var1, ClientLevel var2, Reason var3) {
      if (this.levelLoadTracker == null) {
         this.levelLoadTracker = new LevelLoadTracker();
      }

      this.levelLoadTracker.startClientLoad(var1, var2);
      if (this.minecraft.gui.screen() instanceof LevelLoadingScreen var4) {
         var4.update(this.levelLoadTracker, var3);
      } else {
         this.minecraft.gui.hud.getChat().preserveCurrentChatScreen();
         this.minecraft.setScreenAndShow(new LevelLoadingScreen(this.levelLoadTracker, var3));
      }
   }

   public void handleTickingState(ClientboundTickingStatePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (this.minecraft.level != null) {
         TickRateManager var2 = this.minecraft.level.tickRateManager();
         var2.setTickRate(var1.tickRate());
         var2.setFrozen(var1.isFrozen());
      }
   }

   public void handleRotateMob(ClientboundRotateHeadPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = var1.getEntity(this.level);
      if (var2 != null) {
         var2.lerpHeadTo(var1.getYHeadRot(), 3);
      }
   }

   private Entity createEntityFromPacket(ClientboundAddEntityPacket var1) {
      EntityType var2 = var1.getType();
      if (var2 == EntityTypes.PLAYER) {
         PlayerInfo var3 = this.getPlayerInfo(var1.getUUID());
         if (var3 == null) {
            LOGGER.warn("Server attempted to add player prior to sending player info (Player id {})", var1.getUUID());
            return null;
         } else {
            return new RemotePlayer(this.level, var3.getProfile());
         }
      } else {
         return var2.create(this.level, EntitySpawnReason.LOAD);
      }
   }

   public void handleRemoveEntities(ClientboundRemoveEntitiesPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      var1.getEntityIds().forEach(var1x -> {
         Entity var2 = this.level.getEntity(var1x);
         if (var2 != null) {
            if (var2.hasIndirectPassenger(this.minecraft.player)) {
               LOGGER.debug("Remove entity {}:{} that has player as passenger", var2.typeHolder().getRegisteredName(), var1x);
               this.removedPlayerVehicleId = OptionalInt.of(var1x);
            }

            this.level.removeEntity(var1x, RemovalReason.DISCARDED);
            this.debugSubscriber.dropEntity(var2);
         }
      });
   }

   private void setClientLoaded(boolean var1) {
      this.clientLoaded = var1;
   }

   public void handleMovePlayer(ClientboundPlayerPositionPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      LocalPlayer var2 = this.minecraft.player;
      if (!var2.isPassenger()) {
         setValuesFromPositionPacket(var1.change(), var1.relatives(), var2, false);
      }

      this.connection.send(new ServerboundAcceptTeleportationPacket(var1.id()));
      this.connection.send(new PosRot(var2.getX(), var2.getY(), var2.getZ(), var2.getYRot(), var2.getXRot(), false, false));
      this.minecraft.level.getBlockStatePredictionHandler().onTeleport();
   }

   public SessionSearchTrees searchTrees() {
      return this.searchTrees;
   }

   private void clearCacheSlots() {
      for (WeakReference var2 : this.cacheSlots) {
         CacheSlot var3 = (CacheSlot)var2.get();
         if (var3 != null) {
            var3.clear();
         }
      }

      this.cacheSlots.clear();
   }

   public void handleAddEntity(ClientboundAddEntityPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (this.removedPlayerVehicleId.isPresent() && this.removedPlayerVehicleId.getAsInt() == var1.getId()) {
         this.removedPlayerVehicleId = OptionalInt.empty();
      }

      Entity var2 = this.createEntityFromPacket(var1);
      if (var2 != null) {
         var2.recreateFromPacket(var1);
         this.level.addEntity(var2);
         this.postAddEntitySoundInstance(var2);
      } else {
         LOGGER.warn("Skipping Entity with id {}", var1.getType());
      }

      if (var2 instanceof Player var3) {
         UUID var4 = var3.getUUID();
         PlayerInfo var5 = this.playerInfoMap.get(var4);
         if (var5 != null) {
            this.seenPlayers.put(var4, var5);
         }
      }
   }

   public void handleSetEntityMotion(ClientboundSetEntityMotionPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.level.getEntity(var1.id());
      if (var2 != null) {
         Vec3 var10001 = var1.movement();
         Object var5 = null;
         Vec3 var4 = var10001;
         Entity var3 = var2;
         Object[] var6 = new Object[]{var3, var4};
         ((Entity)var6[0]).lerpMotion((Vec3)var6[1]);
         Object var10000 = null;
         new Jx(su.f(var3)).R();
      }
   }

   public void handleChunkBlocksUpdate(ClientboundSectionBlocksUpdatePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      var1.runUpdates((var1x, var2) -> this.level.setServerVerifiedBlockState(var1x, var2, 19));
   }

   public void handleLogin(ClientboundLoginPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.gameMode = new MultiPlayerGameMode(this.minecraft, this);
      CommonPlayerSpawnInfo var2 = var1.commonPlayerSpawnInfo();
      ArrayList var3 = Lists.newArrayList(var1.levels());
      Collections.shuffle(var3);
      this.levels = Sets.newLinkedHashSet(var3);
      ResourceKey var4 = var2.dimension();
      Holder var5 = var2.dimensionType();
      this.serverChunkRadius = var1.chunkRadius();
      this.serverSimulationDistance = var1.simulationDistance();
      boolean var6 = var2.isDebug();
      boolean var7 = var2.isFlat();
      int var8 = var2.seaLevel();
      ClientLevelData var9 = new ClientLevelData(Difficulty.NORMAL, var1.hardcore(), var7);
      this.levelData = var9;
      this.handler$zih001$fabric_lifecycle_events_v1$onGameJoin/* $VF was: handler$zih001$fabric-lifecycle-events-v1$onGameJoin */(var1, null);
      this.level = new ClientLevel(
         this, var9, var4, var5, this.serverChunkRadius, this.serverSimulationDistance, this.minecraft.levelExtractor, var6, var2.seed(), var8
      );
      this.minecraft.setLevel(this.level);
      if (this.minecraft.player == null) {
         this.minecraft.player = this.minecraft.gameMode.createPlayer(this.level, new StatsCounter(), new ClientRecipeBook());
         this.minecraft.player.setYRot(-180.0F);
         if (this.minecraft.getSingleplayerServer() != null) {
            this.minecraft.getSingleplayerServer().setUUID(this.minecraft.player.getUUID());
         }
      }

      this.setClientLoaded(false);
      this.debugSubscriber.clear();
      this.minecraft.levelExtractor.debugRenderer.refreshRendererList();
      this.minecraft.player.resetPos();
      this.minecraft.player.setId(var1.playerId());
      this.level.addEntity(this.minecraft.player);
      this.minecraft.player.input = new KeyboardInput(this.minecraft.options);
      this.minecraft.gameMode.adjustPlayer(this.minecraft.player);
      this.minecraft.setCameraEntity(this.minecraft.player);
      this.startWaitingForNewLevel(this.minecraft.player, this.level, Reason.OTHER);
      this.minecraft.player.setReducedDebugInfo(var1.reducedDebugInfo());
      this.minecraft.player.setShowDeathScreen(var1.showDeathScreen());
      this.minecraft.player.setDoLimitedCrafting(var1.doLimitedCrafting());
      this.minecraft.player.setLastDeathLocation(var2.lastDeathLocation());
      this.minecraft.player.setPortalCooldown(var2.portalCooldown());
      this.minecraft.gameMode.setLocalMode(var2.gameType(), var2.previousGameType());
      this.minecraft.options.setServerRenderDistance(var1.chunkRadius());
      this.chatSession = null;
      this.signedMessageEncoder = Encoder.UNSIGNED;
      this.nextChatIndex = 0;
      this.lastSeenMessages = new LastSeenMessagesTracker(20);
      this.messageSignatureCache = MessageSignatureCache.createDefault();
      this.onlineMode = var1.onlineMode();
      if (var1.onlineMode()) {
         this.prepareKeyPair();
      }

      this.telemetryManager.onPlayerInfoReceived(var2.gameType(), var1.hardcore());
      this.minecraft.quickPlayLog().log(this.minecraft);
      this.serverEnforcesSecureChat = var1.enforcesSecureChat();
      if (this.serverData != null && !this.seenInsecureChatWarning && !this.enforcesSecureChat()) {
         SystemToast var10 = new SystemToast(SystemToastId.UNSECURE_SERVER_WARNING, UNSECURE_SERVER_TOAST_TITLE, UNSERURE_SERVER_TOAST);
         this.minecraft.gui.toastManager().addToast(var10);
         this.seenInsecureChatWarning = true;
      }

      this.handler$zkp000$fabric_networking_api_v1$handleServerPlayReady/* $VF was: handler$zkp000$fabric-networking-api-v1$handleServerPlayReady */(var1, null);
      this.handler$zbd000$fabric_command_api_v2$onGameJoin/* $VF was: handler$zbd000$fabric-command-api-v2$onGameJoin */(var1, null);
      b var11 = new b(false);
      var1 = var1;
      Li.K();
      if (!var11.a()) {
         ;
      }
   }

   public void handleSetEntityData(ClientboundSetEntityDataPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.level.getEntity(var1.id());
      if (var2 != null) {
         var2.getEntityData().assignValues(var1.packedItems());
      }
   }

   public void handleMoveEntity(ClientboundMoveEntityPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = var1.getEntity(this.level);
      if (var2 != null) {
         if (var2.isLocalInstanceAuthoritative()) {
            VecDeltaCodec var5 = var2.getPositionCodec();
            Vec3 var6 = var5.decode(var1.getXa(), var1.getYa(), var1.getZa());
            var5.setBase(var6);
         } else {
            if (var1.hasPosition()) {
               VecDeltaCodec var3 = var2.getPositionCodec();
               Vec3 var4 = var3.decode(var1.getXa(), var1.getYa(), var1.getZa());
               var3.setBase(var4);
               if (var1.hasRotation()) {
                  var2.moveOrInterpolateTo(var4, var1.getYRot(), var1.getXRot());
               } else {
                  var2.moveOrInterpolateTo(var4);
               }
            } else if (var1.hasRotation()) {
               var2.moveOrInterpolateTo(var1.getYRot(), var1.getXRot());
            }

            var2.setOnGround(var1.isOnGround());
         }
      }
   }

   public void handleRotatePlayer(ClientboundPlayerRotationPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      LocalPlayer var2 = this.minecraft.player;
      Set var3 = Relative.rotation(var1.relativeY(), var1.relativeX());
      PositionMoveRotation var4 = PositionMoveRotation.of(var2);
      PositionMoveRotation var5 = PositionMoveRotation.calculateAbsolute(var4, var4.withRotation(var1.yRot(), var1.xRot()), var3);
      var2.setYRot(var5.yRot());
      var2.setXRot(var5.xRot());
      var2.setOldRot();
      this.connection.send(new Rot(var2.getYRot(), var2.getXRot(), false, false));
   }

   public void handleLevelChunkWithLight(ClientboundLevelChunkWithLightPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      int var2 = var1.getX();
      int var3 = var1.getZ();
      this.updateLevelChunk(var2, var3, var1.getChunkData());
      ClientboundLightUpdatePacketData var4 = var1.getLightData();
      this.level.queueLightUpdate(() -> {
         this.applyLightData(var2, var3, var4, false);
         LevelChunk var4x = this.level.getChunkSource().getChunk(var2, var3, false);
         if (var4x != null) {
            this.enableChunkLight(var4x, var2, var3);
         }
      });
      b var5 = new b(false);
      var1 = var1;
      YD var6 = new YD((Rq)FI.z(var1, (PacketListener)this));
      var6.R();
      if (!var5.a()) {
         ;
      }
   }

   public void handleEntityPositionSync(ClientboundEntityPositionSyncPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.level.getEntity(var1.id());
      if (var2 != null) {
         Vec3 var3 = var1.values().position();
         var2.getPositionCodec().setBase(var3);
         if (!var2.isLocalInstanceAuthoritative()) {
            float var4 = var1.values().yRot();
            float var5 = var1.values().xRot();
            boolean var6 = var2.position().distanceToSqr(var3) > 4096.0;
            if (this.level.isTickingEntity(var2) && !var6) {
               var2.moveOrInterpolateTo(var3, var4, var5);
            } else {
               var2.snapTo(var3, var4, var5);
            }

            if (!var2.isInterpolating() && var2.hasIndirectPassenger(this.minecraft.player)) {
               var2.positionRider(this.minecraft.player);
               this.minecraft.player.setOldPosAndRot();
            }

            var2.setOnGround(var1.onGround());
         }
      }
   }

   public PlayerInfo getPlayerInfo(String var1) {
      for (PlayerInfo var3 : this.playerInfoMap.values()) {
         if (var3.getProfile().name().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public PlayerInfo getPlayerInfo(UUID var1) {
      return this.playerInfoMap.get(var1);
   }

   public void handleTeleportEntity(ClientboundTeleportEntityPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.level.getEntity(var1.id());
      if (var2 == null) {
         if (this.removedPlayerVehicleId.isPresent() && this.removedPlayerVehicleId.getAsInt() == var1.id()) {
            LOGGER.debug("Trying to teleport entity with id {}, that was formerly player vehicle, applying teleport to player instead", var1.id());
            setValuesFromPositionPacket(var1.change(), var1.relatives(), this.minecraft.player, false);
            this.connection
               .send(
                  new PosRot(
                     this.minecraft.player.getX(),
                     this.minecraft.player.getY(),
                     this.minecraft.player.getZ(),
                     this.minecraft.player.getYRot(),
                     this.minecraft.player.getXRot(),
                     false,
                     false
                  )
               );
         }
      } else {
         boolean var3 = var1.relatives().contains(Relative.X) || var1.relatives().contains(Relative.Y) || var1.relatives().contains(Relative.Z);
         boolean var4 = this.level.isTickingEntity(var2) || !var2.isLocalInstanceAuthoritative() || var3;
         boolean var5 = setValuesFromPositionPacket(var1.change(), var1.relatives(), var2, var4);
         var2.setOnGround(var1.onGround());
         if (!var5 && var2.hasIndirectPassenger(this.minecraft.player)) {
            var2.positionRider(this.minecraft.player);
            this.minecraft.player.setOldPosAndRot();
            if (var2.isLocalInstanceAuthoritative()) {
               this.connection.send(ServerboundMoveVehiclePacket.fromEntity(var2));
            }
         }
      }
   }

   public void handleSetHeldSlot(ClientboundSetHeldSlotPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (Inventory.isHotbarSlot(var1.slot())) {
         this.minecraft.player.getInventory().setSelectedSlot(var1.slot());
      }
   }

   public void handleMinecartAlongTrack(ClientboundMoveMinecartPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (var1.getEntity(this.level) instanceof AbstractMinecart var3) {
         if (var3.getBehavior() instanceof NewMinecartBehavior var4) {
            var4.lerpSteps.addAll(var1.lerpSteps());
         }
      }
   }

   private void postAddEntitySoundInstance(Entity var1) {
      if (var1 instanceof AbstractMinecart var2) {
         this.minecraft.getSoundManager().play(new MinecartSoundInstance(var2));
      } else if (var1 instanceof Bee var3) {
         boolean var4 = var3.isAngry();
         Object var5;
         if (var4) {
            var5 = new BeeAggressiveSoundInstance(var3);
         } else {
            var5 = new BeeFlyingSoundInstance(var3);
         }

         this.minecraft.getSoundManager().queueTickingSound((TickableSoundInstance)var5);
      }
   }

   private void queueLightRemoval(ClientboundForgetLevelChunkPacket var1) {
      ChunkPos var2 = var1.pos();
      this.level.queueLightUpdate(() -> {
         LevelLightEngine var2x = this.level.getLightEngine();
         var2x.setLightEnabled(var2, false);

         for (int var3 = var2x.getMinLightSection(); var3 < var2x.getMaxLightSection(); var3++) {
            SectionPos var4 = SectionPos.of(var2, var3);
            var2x.queueSectionData(LightLayer.BLOCK, var4, null);
            var2x.queueSectionData(LightLayer.SKY, var4, null);
         }

         for (int var5 = this.level.getMinSectionY(); var5 <= this.level.getMaxSectionY(); var5++) {
            var2x.updateSectionStatus(SectionPos.of(var2, var5), true);
         }
      });
   }

   public void handleHurtAnimation(ClientboundHurtAnimationPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.level.getEntity(var1.id());
      if (var2 != null) {
         var2.animateHurt(var1.yaw());
      }
   }

   public void handleDisguisedChat(ClientboundDisguisedChatPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.gui.chatListener().handleDisguisedChatMessage(var1.message(), var1.chatType());
   }

   public void handlePlayerChat(ClientboundPlayerChatPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      int var2 = this.nextChatIndex++;
      if (var1.globalIndex() != var2) {
         LOGGER.error("Missing or out-of-order chat message from server, expected index {} but got {}", var2, var1.globalIndex());
         this.connection.disconnect(BAD_CHAT_INDEX);
      } else {
         Optional var3 = var1.body().unpack(this.messageSignatureCache);
         if (var3.isEmpty()) {
            LOGGER.error("Message from player with ID {} referenced unrecognized signature id", var1.sender());
            this.connection.disconnect(INVALID_PACKET);
         } else {
            this.messageSignatureCache.push((SignedMessageBody)var3.get(), var1.signature());
            UUID var4 = var1.sender();
            PlayerInfo var5 = this.getPlayerInfo(var4);
            if (var5 == null) {
               LOGGER.error("Received player chat packet for unknown player with ID: {}", var4);
               this.minecraft.gui.chatListener().handleChatMessageError(var4, var1.signature(), var1.chatType());
            } else {
               RemoteChatSession var6 = var5.getChatSession();
               SignedMessageLink var7;
               if (var6 != null) {
                  var7 = new SignedMessageLink(var1.index(), var4, var6.sessionId());
               } else {
                  var7 = SignedMessageLink.unsigned(var4);
               }

               PlayerChatMessage var8 = new PlayerChatMessage(var7, var1.signature(), (SignedMessageBody)var3.get(), var1.unsignedContent(), var1.filterMask());
               var8 = var5.getMessageValidator().updateAndValidate(var8);
               if (var8 != null) {
                  this.minecraft.gui.chatListener().handlePlayerChatMessage(var8, var5.getProfile(), var1.chatType());
               } else {
                  this.minecraft.gui.chatListener().handleChatMessageError(var4, var1.signature(), var1.chatType());
               }
            }
         }
      }
   }

   public void handleDeleteChat(ClientboundDeleteChatPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Optional var2 = var1.messageSignature().unpack(this.messageSignatureCache);
      if (var2.isEmpty()) {
         this.connection.disconnect(INVALID_PACKET);
      } else {
         this.lastSeenMessages.ignorePending((MessageSignature)var2.get());
         if (!this.minecraft.gui.chatListener().removeFromDelayedMessageQueue((MessageSignature)var2.get())) {
            this.minecraft.gui.hud.getChat().deleteMessage((MessageSignature)var2.get());
         }
      }
   }

   public void handleAnimate(ClientboundAnimatePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.level.getEntity(var1.getId());
      if (var2 != null) {
         if (var1.getAction() == 0) {
            LivingEntity var3 = (LivingEntity)var2;
            var3.swing(InteractionHand.MAIN_HAND);
         } else if (var1.getAction() == 3) {
            LivingEntity var4 = (LivingEntity)var2;
            var4.swing(InteractionHand.OFF_HAND);
         } else if (var1.getAction() == 2) {
            Player var5 = (Player)var2;
            var5.stopSleepInBed(false, false);
         } else if (var1.getAction() == 4) {
            this.minecraft.particleEngine.createTrackingEmitter(var2, ParticleTypes.CRIT);
         } else if (var1.getAction() == 5) {
            this.minecraft.particleEngine.createTrackingEmitter(var2, ParticleTypes.ENCHANTED_HIT);
         }
      }
   }

   private void sendChatAcknowledgement() {
      int var1 = this.lastSeenMessages.getAndClearOffset();
      if (var1 > 0) {
         this.send(new ServerboundChatAckPacket(var1));
      }
   }

   private void enableChunkLight(LevelChunk var1, int var2, int var3) {
      LevelLightEngine var4 = this.level.getChunkSource().getLightEngine();
      LevelChunkSection[] var5 = var1.getSections();
      ChunkPos var6 = var1.getPos();

      for (int var7 = 0; var7 < var5.length; var7++) {
         LevelChunkSection var8 = var5[var7];
         int var9 = this.level.getSectionYFromSectionIndex(var7);
         var4.updateSectionStatus(SectionPos.of(var6, var9), var8.hasOnlyAir());
      }

      this.level.setSectionRangeDirty(var2 - 1, this.level.getMinSectionY(), var3 - 1, var2 + 1, this.level.getMaxSectionY(), var3 + 1);
   }

   public void handleRespawn(ClientboundRespawnPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      CommonPlayerSpawnInfo var2 = var1.commonPlayerSpawnInfo();
      ResourceKey var3 = var2.dimension();
      Holder var4 = var2.dimensionType();
      LocalPlayer var5 = this.minecraft.player;
      ResourceKey var6 = var5.level().dimension();
      boolean var7 = var3 != var6;
      Reason var8 = this.determineLevelLoadingReason(var5.isDeadOrDying(), var3, var6);
      if (var7) {
         Map var9 = this.level.getAllMapData();
         boolean var10 = var2.isDebug();
         boolean var11 = var2.isFlat();
         int var12 = var2.seaLevel();
         ClientLevelData var13 = new ClientLevelData(this.levelData.getDifficulty(), this.levelData.isHardcore(), var11);
         this.levelData = var13;
         this.handler$zih000$fabric_lifecycle_events_v1$onPlayerRespawn/* $VF was: handler$zih000$fabric-lifecycle-events-v1$onPlayerRespawn */(var1, null);
         this.level = new ClientLevel(
            this, var13, var3, var4, this.serverChunkRadius, this.serverSimulationDistance, this.minecraft.levelExtractor, var10, var2.seed(), var12
         );
         this.level.addMapData(var9);
         this.minecraft.setLevel(this.level);
         this.debugSubscriber.dropLevel();
      }

      this.minecraft.setCameraEntity(null);
      if (var5.hasContainerOpen()) {
         var5.closeContainer();
      }

      LocalPlayer var18;
      if (var1.shouldKeep((byte)2)) {
         var18 = this.minecraft.gameMode.createPlayer(this.level, var5.getStats(), var5.getRecipeBook(), var5.getLastSentInput(), var5.isSprinting());
      } else {
         var18 = this.minecraft.gameMode.createPlayer(this.level, var5.getStats(), var5.getRecipeBook());
      }

      this.setClientLoaded(false);
      this.startWaitingForNewLevel(var18, this.level, var8);
      var18.setId(var5.getId());
      LocalPlayer var15 = var18;
      Minecraft var14 = this.minecraft;
      Operation var10003 = var0 -> {
         WrapOperationRuntime.checkArgumentCount(var0, 2, "[net.minecraft.client.Minecraft, net.minecraft.client.player.LocalPlayer]");
         ((Minecraft)var0[0]).player = (LocalPlayer)var0[1];
         return (Void)null;
      };
      LocalRefImpl var16 = new LocalRefImpl();
      var16.init(var5);
      this.wrapOperation$zdh000$fabric_data_attachment_api_v1$copyAttachmentsOnClientRespawn$mixinextras$bridge$245/* $VF was: wrapOperation$zdh000$fabric-data-attachment-api-v1$copyAttachmentsOnClientRespawn$mixinextras$bridge$245 */(
         var14, var15, var10003, var1, var16
      );
      var5 = (LocalPlayer)var16.dispose();
      if (var7) {
         this.minecraft.getMusicManager().stopPlaying();
      }

      this.minecraft.setCameraEntity(var18);
      if (var1.shouldKeep((byte)2)) {
         List var19 = var5.getEntityData().getNonDefaultValues();
         if (var19 != null) {
            var18.getEntityData().assignValues(var19);
         }

         var18.setDeltaMovement(var5.getDeltaMovement());
         var18.setYRot(var5.getYRot());
         var18.setXRot(var5.getXRot());
      } else {
         var18.resetPos();
         var18.setYRot(-180.0F);
      }

      if (var1.shouldKeep((byte)1)) {
         var18.getAttributes().assignAllValues(var5.getAttributes());
      } else {
         var18.getAttributes().assignBaseValues(var5.getAttributes());
      }

      this.level.addEntity(var18);
      var18.input = new KeyboardInput(this.minecraft.options);
      this.minecraft.gameMode.adjustPlayer(var18);
      var18.setReducedDebugInfo(var5.isReducedDebugInfo());
      var18.setShowDeathScreen(var5.shouldShowDeathScreen());
      var18.setLastDeathLocation(var2.lastDeathLocation());
      var18.setPortalCooldown(var2.portalCooldown());
      var18.portalEffectIntensity = var5.portalEffectIntensity;
      var18.oPortalEffectIntensity = var5.oPortalEffectIntensity;
      if (this.minecraft.gui.screen() instanceof DeathScreen || this.minecraft.gui.screen() instanceof TitleConfirmScreen) {
         this.minecraft.gui.setScreen(null);
      }

      this.minecraft.gameMode.setLocalMode(var2.gameType(), var2.previousGameType());
   }

   public void handleSetTime(ClientboundSetTimePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      long var2 = var1.gameTime();
      this.level.setTimeFromServer(var2);
      this.telemetryManager.setTime(var2);
      this.clockManager.handleUpdates(var2, var1.clockUpdates());
      this.level.environmentAttributes().invalidateTickCache();
   }

   public void handleTakeItemEntity(ClientboundTakeItemEntityPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.level.getEntity(var1.getItemId());
      Object var3 = (LivingEntity)this.level.getEntity(var1.getPlayerId());
      if (var3 == null) {
         var3 = this.minecraft.player;
      }

      if (var2 != null) {
         if (var2 instanceof ExperienceOrb) {
            this.level
               .playLocalSound(
                  var2.getX(),
                  var2.getY(),
                  var2.getZ(),
                  SoundEvents.EXPERIENCE_ORB_PICKUP,
                  SoundSource.PLAYERS,
                  0.1F,
                  (this.random.nextFloat() - this.random.nextFloat()) * 0.35F + 0.9F,
                  false
               );
         } else {
            this.level
               .playLocalSound(
                  var2.getX(),
                  var2.getY(),
                  var2.getZ(),
                  SoundEvents.ITEM_PICKUP,
                  SoundSource.PLAYERS,
                  0.2F,
                  (this.random.nextFloat() - this.random.nextFloat()) * 1.4F + 2.0F,
                  false
               );
         }

         EntityRenderState var4 = this.minecraft.getEntityRenderDispatcher().extractEntity(var2, 1.0F);
         this.minecraft.particleEngine.add(new ItemPickupParticle(this.level, var4, (Entity)var3, var2.getDeltaMovement()));
         if (var2 instanceof ItemEntity var5) {
            ItemStack var6 = var5.getItem();
            if (!var6.isEmpty()) {
               var6.shrink(var1.getAmount());
            }

            if (var6.isEmpty()) {
               this.level.removeEntity(var1.getItemId(), RemovalReason.DISCARDED);
            }
         } else if (!(var2 instanceof ExperienceOrb)) {
            this.level.removeEntity(var1.getItemId(), RemovalReason.DISCARDED);
         }
      }
   }

   public void handleSetHealth(ClientboundSetHealthPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.player.hurtTo(var1.getHealth());
      this.minecraft.player.getFoodData().setFoodLevel(var1.getFood());
      this.minecraft.player.getFoodData().setSaturation(var1.getSaturation());
   }

   public void handleConfigurationStart(ClientboundStartConfigurationPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.gui.chatListener().flushQueue();
      this.sendChatAcknowledgement();
      State var2 = this.minecraft.gui.hud.getChat().storeState();
      this.minecraft.clearClientLevel(new ServerReconfigScreen(RECONFIGURE_SCREEN_MESSAGE, this.connection));
      this.connection
         .setupInboundProtocol(
            ConfigurationProtocols.CLIENTBOUND,
            new ClientConfigurationPacketListenerImpl(
               this.minecraft,
               this.connection,
               new CommonListenerCookie(
                  new LevelLoadTracker(),
                  this.localGameProfile,
                  this.telemetryManager,
                  this.registryAccess,
                  this.enabledFeatures,
                  this.serverBrand,
                  this.serverData,
                  this.postDisconnectScreen,
                  this.serverCookies,
                  var2,
                  this.customReportDetails,
                  this.serverLinks(),
                  this.seenPlayers,
                  this.seenInsecureChatWarning
               )
            )
         );
      this.send(ServerboundConfigurationAcknowledgedPacket.INSTANCE);
      this.connection.setupOutboundProtocol(ConfigurationProtocols.SERVERBOUND);
   }

   public void handleSetSpawn(ClientboundSetDefaultSpawnPositionPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.level.setRespawnData(var1.respawnData());
   }

   public void handleEntityLinkPacket(ClientboundSetEntityLinkPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (this.level.getEntity(var1.getSourceId()) instanceof Leashable var3) {
         var3.setDelayedLeashHolderId(var1.getDestId());
      }
   }

   public void handleSetExperience(ClientboundSetExperiencePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.player.setExperienceValues(var1.getExperienceProgress(), var1.getTotalExperience(), var1.getExperienceLevel());
   }

   public void handleSystemChat(ClientboundSystemChatPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (var1.overlay()) {
         this.minecraft.gui.chatListener().handleOverlay(var1.content());
      } else {
         this.minecraft.gui.chatListener().handleSystemMessage(var1.content(), true);
      }
   }

   public void handleChunksBiomes(ClientboundChunksBiomesPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());

      for (ChunkBiomeData var3 : var1.chunkBiomeData()) {
         this.level.getChunkSource().replaceBiomes(var3.pos().x(), var3.pos().z(), var3.getReadBuffer());
      }

      for (ChunkBiomeData var9 : var1.chunkBiomeData()) {
         this.level.onChunkLoaded(new ChunkPos(var9.pos().x(), var9.pos().z()));
      }

      for (ChunkBiomeData var10 : var1.chunkBiomeData()) {
         for (int var4 = -1; var4 <= 1; var4++) {
            for (int var5 = -1; var5 <= 1; var5++) {
               for (int var6 = this.level.getMinSectionY(); var6 <= this.level.getMaxSectionY(); var6++) {
                  this.minecraft.levelExtractor.setSectionDirty(var10.pos().x() + var4, var6, var10.pos().z() + var5);
               }
            }
         }
      }
   }

   public void handleForgetLevelChunk(ClientboundForgetLevelChunkPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.level.getChunkSource().drop(var1.pos());
      this.debugSubscriber.dropChunk(var1.pos());
      this.queueLightRemoval(var1);
      this.handler$bfm000$sodium$onChunkUnloadPacket(var1, null);
   }

   public void handleBlockUpdate(ClientboundBlockUpdatePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.level.setServerVerifiedBlockState(var1.getPos(), var1.getBlockState(), 19);
   }

   private void updateLevelChunk(int var1, int var2, ClientboundLevelChunkPacketData var3) {
      this.level.getChunkSource().replaceWithPacketData(var1, var2, var3.getReadBuffer(), var3.getHeightmaps(), var3.getBlockEntitiesTagsConsumer(var1, var2));
   }

   public void handleMapItemData(ClientboundMapItemDataPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      MapId var2 = var1.mapId();
      MapItemSavedData var3 = this.minecraft.level.getMapData(var2);
      if (var3 == null) {
         var3 = MapItemSavedData.createForClient(var1.scale(), var1.locked(), this.minecraft.level.dimension());
         this.minecraft.level.overrideMapData(var2, var3);
      }

      var1.applyToMap(var3);
      this.minecraft.getMapTextureManager().update(var2, var3);
   }

   public void handleLevelEvent(ClientboundLevelEventPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (var1.isGlobalEvent()) {
         this.minecraft.level.globalLevelEvent(var1.getType(), var1.getPos(), var1.getData());
      } else {
         this.minecraft.level.levelEvent(var1.getType(), var1.getPos(), var1.getData());
      }
   }

   public void handleSetEquipment(ClientboundSetEquipmentPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (this.level.getEntity(var1.getEntity()) instanceof LivingEntity var3) {
         var1.getSlots().forEach(var1x -> var3.setItemSlot((EquipmentSlot)var1x.getFirst(), (ItemStack)var1x.getSecond()));
      }
   }

   public void handleBlockDestruction(ClientboundBlockDestructionPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.level.destroyBlockProgress(var1.getId(), var1.getPos(), var1.getProgress());
   }

   private void openDemoIntroScreen(Options var1) {
      this.minecraft
         .gui
         .setScreen(
            new Builder(null, Component.translatable("demo.help.title"))
               .addMessage(
                  CommonComponents.joinLines(
                     new Component[]{
                        Component.translatable(
                           "demo.help.movementShort",
                           new Object[]{
                              var1.keyUp.getTranslatedKeyMessage(),
                              var1.keyLeft.getTranslatedKeyMessage(),
                              var1.keyDown.getTranslatedKeyMessage(),
                              var1.keyRight.getTranslatedKeyMessage()
                           }
                        ),
                        Component.translatable("demo.help.movementMouse"),
                        Component.translatable("demo.help.jump", new Object[]{var1.keyJump.getTranslatedKeyMessage()}),
                        Component.translatable("demo.help.inventory", new Object[]{var1.keyInventory.getTranslatedKeyMessage()})
                     }
                  )
               )
               .addMessage(Component.translatable("demo.help.fullWrapped"))
               .addButton(Component.translatable("demo.help.buy"), var0 -> ConfirmLinkScreen.confirmLinkNow(null, CommonLinks.BUY_MINECRAFT_JAVA))
               .addButton(Component.translatable("demo.help.later"), var1x -> {
                  this.minecraft.mouseHandler.grabMouse();
                  var1x.onClose();
               })
               .build()
         );
   }

   public void handleCommandSuggestions(ClientboundCommandSuggestionsPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.suggestionsProvider.completeCustomSuggestions(var1.id(), var1.toSuggestions());
   }

   public void handleContainerClose(ClientboundContainerClosePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.player.clientSideCloseContainer();
   }

   public void handleLookAt(ClientboundPlayerLookAtPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Vec3 var2 = var1.getPosition(this.level);
      if (var2 != null) {
         this.minecraft.player.lookAt(var1.getFromAnchor(), var2);
      }
   }

   public void handleMountScreenOpen(ClientboundMountScreenOpenPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.level.getEntity(var1.getEntityId());
      LocalPlayer var3 = this.minecraft.player;
      int var4 = var1.getInventoryColumns();
      SimpleContainer var5 = new SimpleContainer(AbstractMountInventoryMenu.getInventorySize(var4));
      if (var2 instanceof AbstractHorse var6) {
         HorseInventoryMenu var8 = new HorseInventoryMenu(var1.getContainerId(), var3.getInventory(), var5, var6, var4);
         var3.containerMenu = var8;
         this.minecraft.gui.setScreen(new HorseInventoryScreen(var8, var3.getInventory(), var6, var4));
      } else if (var2 instanceof AbstractNautilus var7) {
         NautilusInventoryMenu var9 = new NautilusInventoryMenu(var1.getContainerId(), var3.getInventory(), var5, var7, var4);
         var3.containerMenu = var9;
         this.minecraft.gui.setScreen(new NautilusInventoryScreen(var9, var3.getInventory(), var7, var4));
      }
   }

   public void handleTagQueryPacket(ClientboundTagQueryPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (!this.debugQueryHandler.handleResponse(var1.getTransactionId(), var1.getTag())) {
         LOGGER.debug("Got unhandled response to tag query {}", var1.getTransactionId());
      }
   }

   public void handleUpdateRecipes(ClientboundUpdateRecipesPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      ClientRecipeContainer var3 = new ClientRecipeContainer(var1.itemSets(), var1.stonecutterRecipes());
      ClientPacketListener var2 = this;
      this.wrapOperation$zmm000$fabric_recipe_api_v1$copyPreviousRecipes/* $VF was: wrapOperation$zmm000$fabric-recipe-api-v1$copyPreviousRecipes */(
         var2,
         var3,
         var0 -> {
            WrapOperationRuntime.checkArgumentCount(
               var0, 2, "[net.minecraft.client.multiplayer.ClientPacketListener, net.minecraft.client.multiplayer.ClientRecipeContainer]"
            );
            ((ClientPacketListener)var0[0]).recipes = (ClientRecipeContainer)var0[1];
            return (Void)null;
         }
      );
   }

   public void handleExplosion(ClientboundExplodePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Vec3 var2 = var1.center();
      this.minecraft
         .level
         .playLocalSound(
            var2.x(),
            var2.y(),
            var2.z(),
            (SoundEvent)var1.explosionSound().value(),
            SoundSource.BLOCKS,
            4.0F,
            (1.0F + (this.minecraft.level.getRandom().nextFloat() - this.minecraft.level.getRandom().nextFloat()) * 0.2F) * 0.7F,
            false
         );
      this.minecraft.level.addParticle(var1.explosionParticle(), var2.x(), var2.y(), var2.z(), 1.0, 0.0, 0.0);
      this.minecraft.level.trackExplosionEffects(var2, var1.radius(), var1.blockCount(), var1.blockParticles());
      var1.playerKnockback().ifPresent(this.minecraft.player::addDeltaMovement);
   }

   public void handleCommands(ClientboundCommandsPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.handler$zbd000$fabric_command_api_v2$setLastReceivedCommandsPacket/* $VF was: handler$zbd000$fabric-command-api-v2$setLastReceivedCommandsPacket */(
         var1, null
      );
      this.commands = new CommandDispatcher(var1.getRoot(CommandBuildContext.simple(this.registryAccess, this.enabledFeatures), COMMAND_NODE_BUILDER));
      this.handler$zbd000$fabric_command_api_v2$onOnCommandTree/* $VF was: handler$zbd000$fabric-command-api-v2$onOnCommandTree */(var1, null);
   }

   private void refreshRecipeBook(ClientRecipeBook var1) {
      var1.rebuildCollections();
      this.searchTrees.updateRecipes(var1, this.level);
      if (this.minecraft.gui.screen() instanceof RecipeUpdateListener var2) {
         var2.recipesUpdated();
      }
   }

   public void handleStopSoundEvent(ClientboundStopSoundPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.getSoundManager().stop(var1.getName(), var1.getSource());
   }

   public void handleContainerContent(ClientboundContainerSetContentPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      LocalPlayer var2 = this.minecraft.player;
      if (var1.containerId() == 0) {
         var2.inventoryMenu.initializeContents(var1.stateId(), var1.items(), var1.carriedItem());
      } else if (var1.containerId() == var2.containerMenu.containerId) {
         var2.containerMenu.initializeContents(var1.stateId(), var1.items(), var1.carriedItem());
      }

      b var3 = new b(false);
      var1 = var1;
      Yc var4 = new Yc();
      var4.R();
      if (!var3.a()) {
         ;
      }
   }

   public void handleRecipeBookAdd(ClientboundRecipeBookAddPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      ClientRecipeBook var2 = this.minecraft.player.getRecipeBook();
      if (var1.replace()) {
         var2.clear();
      }

      for (Entry var4 : var1.entries()) {
         var2.add(var4.contents());
         if (var4.highlight()) {
            var2.addHighlight(var4.contents().id());
         }

         if (var4.notification()) {
            RecipeToast.addOrUpdate(this.minecraft.gui.toastManager(), var4.contents().display());
         }
      }

      this.refreshRecipeBook(var2);
   }

   public void handleAwardStats(ClientboundAwardStatsPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      ObjectIterator var2 = var1.stats().object2IntEntrySet().iterator();

      while (var2.hasNext()) {
         it.unimi.dsi.fastutil.objects.Object2IntMap.Entry var3 = (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry)var2.next();
         Stat var4 = (Stat)var3.getKey();
         int var5 = var3.getIntValue();
         this.minecraft.player.getStats().setValue(this.minecraft.player, var4, var5);
      }

      if (this.minecraft.gui.screen() instanceof StatsScreen var6) {
         var6.onStatsUpdated();
      }
   }

   public void handleContainerSetSlot(ClientboundContainerSetSlotPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      LocalPlayer var2 = this.minecraft.player;
      ItemStack var3 = var1.getItem();
      int var4 = var1.getSlot();
      this.minecraft.getTutorial().onGetItem(var3);
      boolean var5;
      if (this.minecraft.gui.screen() instanceof CreativeModeInventoryScreen var6) {
         var5 = !var6.isInventoryOpen();
      } else {
         var5 = false;
      }

      if (var1.getContainerId() == 0) {
         if (InventoryMenu.isHotbarSlot(var4) && !var3.isEmpty()) {
            ItemStack var8 = var2.inventoryMenu.getSlot(var4).getItem();
            if (var8.isEmpty() || var8.getCount() < var3.getCount()) {
               var3.setPopTime(5);
            }
         }

         var2.inventoryMenu.setItem(var4, var1.getStateId(), var3);
      } else if (var1.getContainerId() == var2.containerMenu.containerId && (var1.getContainerId() != 0 || !var5)) {
         var2.containerMenu.setItem(var4, var1.getStateId(), var3);
      }

      if (this.minecraft.gui.screen() instanceof CreativeModeInventoryScreen) {
         var2.inventoryMenu.setRemoteSlot(var4, var3);
         var2.inventoryMenu.broadcastChanges();
      }
   }

   public void handleBlockEntityData(ClientboundBlockEntityDataPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      BlockPos var2 = var1.getPos();
      this.minecraft.level.getBlockEntity(var2, var1.getType()).ifPresent(var2x -> {
         ScopedCollector var3 = new ScopedCollector(var2x.problemPath(), LOGGER);

         try {
            var2x.loadWithComponents(TagValueInput.create(var3, this.registryAccess, var1.getTag()));
         } catch (Throwable var7) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }

            throw var7;
         }

         var3.close();
         if (var2x instanceof CommandBlockEntity && this.minecraft.gui.screen() instanceof CommandBlockEditScreen) {
            ((CommandBlockEditScreen)this.minecraft.gui.screen()).updateGui();
         }
      });
   }

   public void handleRecipeBookRemove(ClientboundRecipeBookRemovePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      ClientRecipeBook var2 = this.minecraft.player.getRecipeBook();

      for (RecipeDisplayId var4 : var1.recipes()) {
         var2.remove(var4);
      }

      this.refreshRecipeBook(var2);
   }

   public void handleBlockEvent(ClientboundBlockEventPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.level.blockEvent(var1.getPos(), var1.getBlock(), var1.getB0(), var1.getB1());
   }

   public void handleContainerSetData(ClientboundContainerSetDataPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      LocalPlayer var2 = this.minecraft.player;
      if (var2.containerMenu.containerId == var1.getContainerId()) {
         var2.containerMenu.setData(var1.getId(), var1.getValue());
      }
   }

   public void handleOpenScreen(ClientboundOpenScreenPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      MenuScreens.create(var1.getType(), this.minecraft, var1.getContainerId(), var1.getTitle());
   }

   public void handleSetPlayerInventory(ClientboundSetPlayerInventoryPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.getTutorial().onGetItem(var1.contents());
      this.minecraft.player.getInventory().setItem(var1.slot(), var1.contents());
   }

   public void handleOpenSignEditor(ClientboundOpenSignEditorPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      BlockPos var2 = var1.getPos();
      if (this.level.getBlockEntity(var2) instanceof SignBlockEntity var3) {
         this.minecraft.player.openTextEdit(var3, var1.isFrontText());
      } else {
         LOGGER.warn("Ignoring openTextEdit on an invalid entity: {} at pos {}", this.level.getBlockEntity(var2), var2);
      }
   }

   public void handleSetCursorItem(ClientboundSetCursorItemPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.getTutorial().onGetItem(var1.contents());
      if (!(this.minecraft.gui.screen() instanceof CreativeModeInventoryScreen)) {
         this.minecraft.player.containerMenu.setCarried(var1.contents());
      }
   }

   public void handleGameEvent(ClientboundGameEventPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      LocalPlayer var2 = Objects.requireNonNull(this.minecraft.player);
      Type var3 = var1.getEvent();
      float var4 = var1.getParam();
      int var5 = Mth.floor(var4 + 0.5F);
      if (var3 == ClientboundGameEventPacket.NO_RESPAWN_BLOCK_AVAILABLE) {
         var2.sendSystemMessage(Component.translatable("block.minecraft.spawn.not_valid"));
      } else if (var3 == ClientboundGameEventPacket.START_RAINING) {
         this.level.setRainLevel(0.0F);
      } else if (var3 == ClientboundGameEventPacket.STOP_RAINING) {
         this.level.setRainLevel(1.0F);
      } else if (var3 == ClientboundGameEventPacket.CHANGE_GAME_MODE) {
         this.minecraft.gameMode.setLocalMode(GameType.byId(var5));
      } else if (var3 == ClientboundGameEventPacket.WIN_GAME) {
         this.minecraft.gui.setScreen(new WinScreen(true, () -> {
            var2.connection.send(new ServerboundClientCommandPacket(Action.PERFORM_RESPAWN));
            this.minecraft.gui.setScreen(null);
         }));
      } else if (var3 == ClientboundGameEventPacket.DEMO_EVENT) {
         Options var6 = this.minecraft.options;
         MutableComponent var7 = null;
         if (var4 == 0.0F) {
            this.openDemoIntroScreen(var6);
         } else if (var4 == 101.0F) {
            var7 = Component.translatable(
               "demo.help.movement",
               new Object[]{
                  var6.keyUp.getTranslatedKeyMessage(),
                  var6.keyLeft.getTranslatedKeyMessage(),
                  var6.keyDown.getTranslatedKeyMessage(),
                  var6.keyRight.getTranslatedKeyMessage()
               }
            );
         } else if (var4 == 102.0F) {
            var7 = Component.translatable("demo.help.jump", new Object[]{var6.keyJump.getTranslatedKeyMessage()});
         } else if (var4 == 103.0F) {
            var7 = Component.translatable("demo.help.inventory", new Object[]{var6.keyInventory.getTranslatedKeyMessage()});
         } else if (var4 == 104.0F) {
            var7 = Component.translatable("demo.day.6", new Object[]{var6.keyScreenshot.getTranslatedKeyMessage()});
         }

         if (var7 != null) {
            this.minecraft.gui.hud.getChat().addClientSystemMessage(var7);
            this.minecraft.getNarrator().saySystemQueued(var7);
         }
      } else if (var3 == ClientboundGameEventPacket.PLAY_ARROW_HIT_SOUND) {
         this.level.playSound(var2, var2.getX(), var2.getEyeY(), var2.getZ(), SoundEvents.ARROW_HIT_PLAYER, SoundSource.PLAYERS, 0.18F, 0.45F);
      } else if (var3 == ClientboundGameEventPacket.RAIN_LEVEL_CHANGE) {
         this.level.setRainLevel(var4);
      } else if (var3 == ClientboundGameEventPacket.THUNDER_LEVEL_CHANGE) {
         this.level.setThunderLevel(var4);
      } else if (var3 == ClientboundGameEventPacket.PUFFER_FISH_STING) {
         this.level.playSound(var2, var2.getX(), var2.getY(), var2.getZ(), SoundEvents.PUFFER_FISH_STING, SoundSource.NEUTRAL, 1.0F, 1.0F);
      } else if (var3 == ClientboundGameEventPacket.GUARDIAN_ELDER_EFFECT) {
         this.level.addParticle(ParticleTypes.ELDER_GUARDIAN, var2.getX(), var2.getY(), var2.getZ(), 0.0, 0.0, 0.0);
         if (var5 == 1) {
            this.level.playSound(var2, var2.getX(), var2.getY(), var2.getZ(), SoundEvents.ELDER_GUARDIAN_CURSE, SoundSource.HOSTILE, 1.0F, 1.0F);
         }
      } else if (var3 == ClientboundGameEventPacket.IMMEDIATE_RESPAWN) {
         var2.setShowDeathScreen(var4 == 0.0F);
      } else if (var3 == ClientboundGameEventPacket.LIMITED_CRAFTING) {
         var2.setDoLimitedCrafting(var4 == 1.0F);
      } else if (var3 == ClientboundGameEventPacket.LEVEL_CHUNKS_LOAD_START && this.levelLoadTracker != null) {
         this.levelLoadTracker.loadingPacketsReceived();
      }
   }

   public void handlePlayerCombatKill(ClientboundPlayerCombatKillPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.level.getEntity(var1.playerId());
      if (var2 == this.minecraft.player) {
         if (this.minecraft.player.shouldShowDeathScreen()) {
            this.minecraft.gui.setScreen(new DeathScreen(var1.message(), this.level.getLevelData().isHardcore(), this.minecraft.player));
         } else {
            this.minecraft.player.respawn();
         }
      }
   }

   public void handleSetBorderSize(ClientboundSetBorderSizePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.level.getWorldBorder().setSize(var1.getSize());
   }

   public void handleUpdateMobEffect(ClientboundUpdateMobEffectPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (this.level.getEntity(var1.getEntityId()) instanceof LivingEntity var3) {
         Holder var4 = var1.getEffect();
         MobEffectInstance var5 = new MobEffectInstance(
            var4, var1.getEffectDurationTicks(), var1.getEffectAmplifier(), var1.isEffectAmbient(), var1.isEffectVisible(), var1.effectShowsIcon(), null
         );
         if (!var1.shouldBlend()) {
            var5.skipBlending();
         }

         var3.forceAddEffect(var5, null);
      }
   }

   public void handlePlayerCombatEnter(ClientboundPlayerCombatEnterPacket var1) {
   }

   public void handleUpdateTags(ClientboundUpdateTagsPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      ArrayList var2 = new ArrayList(var1.getTags().size());
      var1.getTags().forEach((var2x, var3x) -> var2.add(this.updateTags(var2x, var3x)));
      if (!this.connection.isMemoryConnection()) {
         var2.forEach(PendingTags::apply);
      }

      Frozen var10001 = this.registryAccess;
      FeatureFlagSet var10002 = this.enabledFeatures;
      this.handler$zih000$fabric_lifecycle_events_v1$invokeTagsLoaded/* $VF was: handler$zih000$fabric-lifecycle-events-v1$invokeTagsLoaded */(var1, null);
      this.fuelValues = FuelValues.vanillaBurnTimes(var10001, var10002);
      List var3 = List.copyOf(CreativeModeTabs.searchTab().getDisplayItems());
      this.searchTrees.updateCreativeTags(var3);
   }

   public void handleInitializeBorder(ClientboundInitializeBorderPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      WorldBorder var2 = this.level.getWorldBorder();
      var2.setCenter(var1.getNewCenterX(), var1.getNewCenterZ());
      long var3 = var1.getLerpTime();
      if (var3 > 0L) {
         var2.lerpSizeBetween(var1.getOldSize(), var1.getNewSize(), var3, this.level.getGameTime());
      } else {
         var2.setSize(var1.getNewSize());
      }

      var2.setAbsoluteMaxSize(var1.getNewAbsoluteMaxSize());
      var2.setWarningBlocks(var1.getWarningBlocks());
      var2.setWarningTime(var1.getWarningTime());
   }

   public void handleSetCamera(ClientboundSetCameraPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = var1.getEntity(this.level);
      if (var2 != null) {
         this.minecraft.setCameraEntity(var2);
      }
   }

   public void setActionBarText(ClientboundSetActionBarTextPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.gui.hud.setOverlayMessage(var1.text(), false);
   }

   public void handleSetBorderLerpSize(ClientboundSetBorderLerpSizePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.level.getWorldBorder().lerpSizeBetween(var1.getOldSize(), var1.getNewSize(), var1.getLerpTime(), this.level.getGameTime());
   }

   public void handleServerData(ClientboundServerDataPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (this.serverData != null) {
         this.serverData.motd = var1.motd();
         var1.iconBytes().map(ServerData::validateIcon).ifPresent(this.serverData::setIconBytes);
         ServerList.saveSingleServer(this.serverData);
      }
   }

   public void setTitleText(ClientboundSetTitleTextPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.gui.hud.setTitle(var1.text());
   }

   public void setSubtitleText(ClientboundSetSubtitleTextPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.gui.hud.setSubtitle(var1.text());
   }

   public void setTitlesAnimation(ClientboundSetTitlesAnimationPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.gui.hud.setTimes(var1.getFadeIn(), var1.getStay(), var1.getFadeOut());
   }

   public void handleTabListCustomisation(ClientboundTabListPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.gui.hud.getTabList().setHeader(var1.header().getString().isEmpty() ? null : var1.header());
      this.minecraft.gui.hud.getTabList().setFooter(var1.footer().getString().isEmpty() ? null : var1.footer());
   }

   public void handlePlayerInfoRemove(ClientboundPlayerInfoRemovePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());

      for (UUID var3 : var1.profileIds()) {
         this.minecraft.getPlayerSocialManager().removePlayer(var3);
         PlayerInfo var4 = this.playerInfoMap.remove(var3);
         if (var4 != null) {
            this.listedPlayers.remove(var4);
         }
      }
   }

   public void handlePlayerInfoUpdate(ClientboundPlayerInfoUpdatePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());

      for (net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Entry var3 : var1.newEntries()) {
         PlayerInfo var4 = new PlayerInfo(Objects.requireNonNull(var3.profile()), this.enforcesSecureChat());
         if (this.playerInfoMap.putIfAbsent(var3.profileId(), var4) == null) {
            this.minecraft.getPlayerSocialManager().addPlayer(var4);
         }
      }

      for (net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Entry var8 : var1.entries()) {
         PlayerInfo var9 = this.playerInfoMap.get(var8.profileId());
         if (var9 == null) {
            LOGGER.warn("Ignoring player info update for unknown player {} ({})", var8.profileId(), var1.actions());
         } else {
            for (net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action var6 : var1.actions()) {
               this.applyPlayerInfoUpdate(var6, var8, var9);
            }
         }
      }
   }

   private void initializeChatSession(net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Entry var1, PlayerInfo var2) {
      GameProfile var3 = var2.getProfile();
      SignatureValidator var4 = this.minecraft.services().profileKeySignatureValidator();
      if (var4 == null) {
         LOGGER.warn("Ignoring chat session from {} due to missing Services public key", var3.name());
         var2.clearChatSession(this.enforcesSecureChat());
      } else {
         Data var5 = var1.chatSession();
         if (var5 != null) {
            try {
               RemoteChatSession var6 = var5.validate(var3, var4);
               var2.setChatSession(var6);
            } catch (ValidationException var7) {
               LOGGER.error("Failed to validate profile key for player: '{}'", var3.name(), var7);
               var2.clearChatSession(this.enforcesSecureChat());
            }
         } else {
            var2.clearChatSession(this.enforcesSecureChat());
         }
      }
   }

   public void handleRemoveMobEffect(ClientboundRemoveMobEffectPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (var1.getEntity(this.level) instanceof LivingEntity var2) {
         var2.removeEffectNoUpdate(var1.effect());
      }
   }

   public void handleRecipeBookSettings(ClientboundRecipeBookSettingsPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      ClientRecipeBook var2 = this.minecraft.player.getRecipeBook();
      var2.setBookSettings(var1.bookSettings());
      this.refreshRecipeBook(var2);
   }

   public void handleTitlesClear(ClientboundClearTitlesPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.gui.hud.clearTitles();
      if (var1.shouldResetTimes()) {
         this.minecraft.gui.hud.resetTitleTimes();
      }
   }

   public void handleSetBorderCenter(ClientboundSetBorderCenterPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.level.getWorldBorder().setCenter(var1.getNewCenterX(), var1.getNewCenterZ());
   }

   public void handlePlayerCombatEnd(ClientboundPlayerCombatEndPacket var1) {
   }

   public void handleChangeDifficulty(ClientboundChangeDifficultyPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.levelData.setDifficulty(var1.difficulty());
      this.levelData.setDifficultyLocked(var1.locked());
      if (this.minecraft.gui.screen() instanceof HasDifficultyReaction var2) {
         var2.onDifficultyChanged();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void applyPlayerInfoUpdate(
      net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action var1,
      net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Entry var2,
      PlayerInfo var3
   ) {
      switch (3.$SwitchMap$net$minecraft$network$protocol$game$ClientboundPlayerInfoUpdatePacket$Action[var1.ordinal()]) {
         case 1:
            this.initializeChatSession(var2, var3);
            break;
         case 2:
            if (var3.getGameMode() != var2.gameMode() && this.minecraft.player != null && this.minecraft.player.getUUID().equals(var2.profileId())) {
               this.minecraft.player.onGameModeChanged(var2.gameMode());
            }

            var3.setGameMode(var2.gameMode());
            break;
         case 3:
            if (var2.listed()) {
               this.listedPlayers.add(var3);
            } else {
               this.listedPlayers.remove(var3);
            }
            break;
         case 4:
            var3.setLatency(var2.latency());
            break;
         case 5:
            var3.setTabListDisplayName(var2.displayName());
            break;
         case 6:
            var3.setShowHat(var2.showHat());
            break;
         case 7:
            var3.setTabListOrder(var2.listOrder());
      }
   }

   private void handleUnknownCustomPayload(CustomPacketPayload var1) {
      LOGGER.warn("Unknown custom packet payload: {}", var1.type().id());
   }

   public void handlePlaceRecipe(ClientboundPlaceGhostRecipePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      AbstractContainerMenu var2 = this.minecraft.player.containerMenu;
      if (var2.containerId == var1.containerId()) {
         if (this.minecraft.gui.screen() instanceof RecipeUpdateListener var3) {
            var3.fillGhostRecipe(var1.recipeDisplay());
         }
      }
   }

   public void handleMoveVehicle(ClientboundMoveVehiclePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.minecraft.player.getRootVehicle();
      if (var2 != this.minecraft.player && var2.isLocalInstanceAuthoritative()) {
         Vec3 var3 = var1.position();
         Vec3 var4;
         if (var2.isInterpolating()) {
            var4 = var2.getInterpolation().position();
         } else {
            var4 = var2.position();
         }

         if (var3.distanceTo(var4) > 1.0E-5F) {
            if (var2.isInterpolating()) {
               var2.getInterpolation().cancel();
            }

            var2.absSnapTo(var3.x(), var3.y(), var3.z(), var1.yRot(), var1.xRot());
         }

         this.connection.send(ServerboundMoveVehiclePacket.fromEntity(var2));
      }
   }

   public void handleSetScore(ClientboundSetScorePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      String var2 = var1.objectiveName();
      ScoreHolder var3 = ScoreHolder.forNameOnly(var1.owner());
      Objective var4 = this.scoreboard.getObjective(var2);
      if (var4 != null) {
         ScoreAccess var5 = this.scoreboard.getOrCreatePlayerScore(var3, var4, true);
         var5.set(var1.score());
         var5.display((Component)var1.display().orElse(null));
         var5.numberFormatOverride((NumberFormat)var1.numberFormat().orElse(null));
      } else {
         LOGGER.warn("Received packet for unknown scoreboard objective: {}", var2);
      }
   }

   public void handleLightUpdatePacket(ClientboundLightUpdatePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      int var2 = var1.getX();
      int var3 = var1.getZ();
      ClientboundLightUpdatePacketData var4 = var1.getLightData();
      this.level.queueLightUpdate(() -> this.applyLightData(var2, var3, var4, true));
   }

   private void applyLightData(int var1, int var2, ClientboundLightUpdatePacketData var3, boolean var4) {
      LevelLightEngine var5 = this.level.getChunkSource().getLightEngine();
      BitSet var6 = var3.getSkyYMask();
      BitSet var7 = var3.getEmptySkyYMask();
      Iterator var8 = var3.getSkyUpdates().iterator();
      this.readSectionList(var1, var2, var5, LightLayer.SKY, var6, var7, var8, var4);
      BitSet var9 = var3.getBlockYMask();
      BitSet var10 = var3.getEmptyBlockYMask();
      Iterator var11 = var3.getBlockUpdates().iterator();
      this.readSectionList(var1, var2, var5, LightLayer.BLOCK, var9, var10, var11, var4);
      var5.setLightEnabled(new ChunkPos(var1, var2), true);
      this.handler$bfm000$sodium$onLightDataReceived(var1, var2, var3, var4, null);
   }

   public void handleGameRuleValues(ClientboundGameRuleValuesPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (this.minecraft.gui.screen() instanceof InWorldGameRulesScreen var2) {
         var2.onGameRuleValuesUpdated(var1.values());
      }
   }

   public void handleItemCooldown(ClientboundCooldownPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (var1.duration() == 0) {
         this.minecraft.player.getCooldowns().removeCooldown(var1.cooldownGroup());
      } else {
         this.minecraft.player.getCooldowns().addCooldown(var1.cooldownGroup(), var1.duration());
      }
   }

   public void handleSetPlayerTeamPacket(ClientboundSetPlayerTeamPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket.Action var3 = var1.getTeamAction();
      PlayerTeam var2;
      if (var3 == net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket.Action.ADD) {
         var2 = this.scoreboard.addPlayerTeam(var1.getName());
      } else {
         var2 = this.scoreboard.getPlayerTeam(var1.getName());
         if (var2 == null) {
            LOGGER.warn(
               "Received packet for unknown team {}: team action: {}, player action: {}",
               new Object[]{var1.getName(), var1.getTeamAction(), var1.getPlayerAction()}
            );
            return;
         }
      }

      Optional var4 = var1.getParameters();
      var4.ifPresent(var1x -> {
         var2.setDisplayName(var1x.displayName());
         var2.setColor(var1x.color());
         var2.unpackOptions(var1x.options());
         var2.setNameTagVisibility(var1x.nameTagVisibility());
         var2.setCollisionRule(var1x.collisionRule());
         var2.setPlayerPrefix(var1x.playerPrefix());
         var2.setPlayerSuffix(var1x.playerSuffix());
      });
      net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket.Action var5 = var1.getPlayerAction();
      if (var5 == net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket.Action.ADD) {
         for (String var7 : var1.getPlayers()) {
            this.scoreboard.addPlayerToTeam(var7, var2);
         }
      } else if (var5 == net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket.Action.REMOVE) {
         for (String var9 : var1.getPlayers()) {
            this.scoreboard.removePlayerFromTeam(var9, var2);
         }
      }

      if (var3 == net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket.Action.REMOVE) {
         this.scoreboard.removePlayerTeam(var2);
      }
   }

   public void handleSetDisplayObjective(ClientboundSetDisplayObjectivePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      String var2 = var1.getObjectiveName();
      Objective var3 = var2 == null ? null : this.scoreboard.getObjective(var2);
      this.scoreboard.setDisplayObjective(var1.getSlot(), var3);
   }

   public void handleUpdateAttributes(ClientboundUpdateAttributesPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.level.getEntity(var1.getEntityId());
      if (var2 != null) {
         if (!(var2 instanceof LivingEntity var3)) {
            throw new IllegalStateException("Server tried to update attributes of a non-living entity (actually: " + var2 + ")");
         } else {
            AttributeMap var4 = var3.getAttributes();

            for (AttributeSnapshot var6 : var1.getValues()) {
               AttributeInstance var7 = var4.getInstance(var6.attribute());
               if (var7 == null) {
                  LOGGER.warn("Entity {} does not have attribute {}", var2, var6.attribute().getRegisteredName());
               } else {
                  var7.setBaseValue(var6.base());
                  var7.removeModifiers();

                  for (AttributeModifier var9 : var6.modifiers()) {
                     var7.addTransientModifier(var9);
                  }
               }
            }
         }
      }
   }

   public void handleMerchantOffers(ClientboundMerchantOffersPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      AbstractContainerMenu var2 = this.minecraft.player.containerMenu;
      if (var1.getContainerId() == var2.containerId && var2 instanceof MerchantMenu var3) {
         var3.setOffers(var1.getOffers());
         var3.setXp(var1.getVillagerXp());
         var3.setMerchantLevel(var1.getVillagerLevel());
         var3.setShowProgressBar(var1.showProgress());
         var3.setCanRestock(var1.canRestock());
      }
   }

   public void handleOpenBook(ClientboundOpenBookPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      ItemStack var2 = this.minecraft.player.getItemInHand(var1.getHand());
      BookAccess var3 = BookAccess.fromItem(var2);
      if (var3 != null) {
         this.minecraft.gui.setScreen(new BookViewScreen(var3));
      }
   }

   public void handleResetScore(ClientboundResetScorePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      String var2 = var1.objectiveName();
      ScoreHolder var3 = ScoreHolder.forNameOnly(var1.owner());
      if (var2 == null) {
         this.scoreboard.resetAllPlayerScores(var3);
      } else {
         Objective var4 = this.scoreboard.getObjective(var2);
         if (var4 != null) {
            this.scoreboard.resetSinglePlayerScore(var3, var4);
         } else {
            LOGGER.warn("Received packet for unknown scoreboard objective: {}", var2);
         }
      }
   }

   private void readSectionList(int var1, int var2, LevelLightEngine var3, LightLayer var4, BitSet var5, BitSet var6, Iterator<byte[]> var7, boolean var8) {
      for (int var9 = 0; var9 < var3.getLightSectionCount(); var9++) {
         int var10 = var3.getMinLightSection() + var9;
         boolean var11 = var5.get(var9);
         boolean var12 = var6.get(var9);
         if (var11 || var12) {
            var3.queueSectionData(var4, SectionPos.of(var1, var10, var2), var11 ? new DataLayer((byte[])((byte[])var7.next()).clone()) : new DataLayer());
            if (var8) {
               this.level.setSectionDirtyWithNeighbors(var1, var10, var2);
            }
         }
      }
   }

   public void handleSetChunkCacheRadius(ClientboundSetChunkCacheRadiusPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.serverChunkRadius = var1.getRadius();
      this.minecraft.options.setServerRenderDistance(this.serverChunkRadius);
      this.level.getChunkSource().updateViewRadius(var1.getRadius());
   }

   public void handleSoundEntityEvent(ClientboundSoundEntityPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.level.getEntity(var1.getId());
      if (var2 != null) {
         this.minecraft
            .level
            .playSeededSound(this.minecraft.player, var2, var1.getSound(), var1.getSource(), var1.getVolume(), var1.getPitch(), var1.getSeed());
      }
   }

   public void handleParticleEvent(ClientboundLevelParticlesPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (var1.getCount() == 0) {
         double var2 = var1.getMaxSpeed() * var1.getXDist();
         double var4 = var1.getMaxSpeed() * var1.getYDist();
         double var6 = var1.getMaxSpeed() * var1.getZDist();

         try {
            this.level.addParticle(var1.getParticle(), var1.isOverrideLimiter(), var1.alwaysShow(), var1.getX(), var1.getY(), var1.getZ(), var2, var4, var6);
         } catch (Throwable var17) {
            LOGGER.warn("Could not spawn particle effect {}", var1.getParticle());
         }
      } else {
         for (int var18 = 0; var18 < var1.getCount(); var18++) {
            double var3 = this.random.nextGaussian() * var1.getXDist();
            double var5 = this.random.nextGaussian() * var1.getYDist();
            double var7 = this.random.nextGaussian() * var1.getZDist();
            double var9 = this.random.nextGaussian() * var1.getMaxSpeed();
            double var11 = this.random.nextGaussian() * var1.getMaxSpeed();
            double var13 = this.random.nextGaussian() * var1.getMaxSpeed();

            try {
               this.level
                  .addParticle(
                     var1.getParticle(),
                     var1.isOverrideLimiter(),
                     var1.alwaysShow(),
                     var1.getX() + var3,
                     var1.getY() + var5,
                     var1.getZ() + var7,
                     var9,
                     var11,
                     var13
                  );
            } catch (Throwable var16) {
               LOGGER.warn("Could not spawn particle effect {}", var1.getParticle());
               return;
            }
         }
      }
   }

   public void handleSoundEvent(ClientboundSoundPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft
         .level
         .playSeededSound(
            this.minecraft.player, var1.getX(), var1.getY(), var1.getZ(), var1.getSound(), var1.getSource(), var1.getVolume(), var1.getPitch(), var1.getSeed()
         );
   }

   public void handlePlayerAbilities(ClientboundPlayerAbilitiesPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      LocalPlayer var2 = this.minecraft.player;
      var2.getAbilities().flying = var1.isFlying();
      var2.getAbilities().instabuild = var1.canInstabuild();
      var2.getAbilities().invulnerable = var1.isInvulnerable();
      var2.getAbilities().mayfly = var1.canFly();
      var2.getAbilities().setFlyingSpeed(var1.getFlyingSpeed());
      var2.getAbilities().setWalkingSpeed(var1.getWalkingSpeed());
   }

   public void handleBossUpdate(ClientboundBossEventPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.gui.hud.getBossOverlay().update(var1);
   }

   public void handleAddObjective(ClientboundSetObjectivePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      String var2 = var1.getObjectiveName();
      if (var1.getMethod() == 0) {
         this.scoreboard
            .addObjective(var2, ObjectiveCriteria.DUMMY, var1.getDisplayName(), var1.getRenderType(), false, (NumberFormat)var1.getNumberFormat().orElse(null));
      } else {
         Objective var3 = this.scoreboard.getObjective(var2);
         if (var3 != null) {
            if (var1.getMethod() == 1) {
               this.scoreboard.removeObjective(var3);
            } else if (var1.getMethod() == 2) {
               var3.setRenderType(var1.getRenderType());
               var3.setDisplayName(var1.getDisplayName());
               var3.setNumberFormat((NumberFormat)var1.getNumberFormat().orElse(null));
            }
         }
      }
   }

   public void handleGameTestHighlightPos(ClientboundGameTestHighlightPosPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.minecraft.levelExtractor.gameTestBlockHighlightRenderer.highlightPos(var1.absolutePos(), var1.relativePos());
   }

   public void handlePongResponse(ClientboundPongResponsePacket var1) {
      this.pingDebugMonitor.onPongReceived(var1);
   }

   public void handleSetChunkCacheCenter(ClientboundSetChunkCacheCenterPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.level.getChunkSource().updateViewCenter(var1.getX(), var1.getZ());
   }

   public void handleDebugSample(ClientboundDebugSamplePacket var1) {
      this.minecraft.getDebugOverlay().logRemoteSample(var1.sample(), var1.debugSampleType());
   }

   public void handleDebugBlockValue(ClientboundDebugBlockValuePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.debugSubscriber.updateBlock(this.level.getGameTime(), var1.blockPos(), var1.update());
   }

   public void handleDebugEvent(ClientboundDebugEventPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.debugSubscriber.pushEvent(this.level.getGameTime(), var1.event());
   }

   public Collection<PlayerInfo> getOnlinePlayers() {
      return this.playerInfoMap.values();
   }

   public void handleChunkBatchFinished(ClientboundChunkBatchFinishedPacket var1) {
      this.chunkBatchSizeCalculator.onBatchFinished(var1.batchSize());
      this.send(new ServerboundChunkBatchReceivedPacket(this.chunkBatchSizeCalculator.getDesiredChunksPerTick()));
   }

   public void handleDebugChunkValue(ClientboundDebugChunkValuePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.debugSubscriber.updateChunk(this.level.getGameTime(), var1.chunkPos(), var1.update());
   }

   public void handleDebugEntityValue(ClientboundDebugEntityValuePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      Entity var2 = this.level.getEntity(var1.entityId());
      if (var2 != null) {
         this.debugSubscriber.updateEntity(this.level.getGameTime(), var2, var1.update());
      }
   }

   public void handleLowDiskSpaceWarning(ClientboundLowDiskSpaceWarningPacket var1) {
      this.minecraft.sendLowDiskSpaceWarning();
   }

   public Collection<PlayerInfo> getListedOnlinePlayers() {
      return this.listedPlayers;
   }

   public Collection<UUID> getOnlinePlayerIds() {
      return this.playerInfoMap.keySet();
   }

   public Map<UUID, PlayerInfo> getSeenPlayers() {
      return this.seenPlayers;
   }

   public void handleWaypoint(ClientboundTrackedWaypointPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      var1.apply(this.waypointManager);
   }

   public void handleBundlePacket(ClientboundBundlePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());

      for (Packet var3 : var1.subPackets()) {
         var3.handle(this);
      }
   }

   public void handleChunkBatchStart(ClientboundChunkBatchStartPacket var1) {
      this.chunkBatchSizeCalculator.onBatchStart();
   }

   public ClientAdvancements getAdvancements() {
      return this.advancements;
   }

   private void wrapOperation$zdh000$fabric_data_attachment_api_v1$copyAttachmentsOnClientRespawn$mixinextras$bridge$245/* $VF was: wrapOperation$zdh000$fabric-data-attachment-api-v1$copyAttachmentsOnClientRespawn$mixinextras$bridge$245 */(
      Minecraft var1, LocalPlayer var2, Operation var3, ClientboundRespawnPacket var4, LocalRef var5
   ) {
      this.wrapOperation$zdh000$fabric_data_attachment_api_v1$copyAttachmentsOnClientRespawn/* $VF was: wrapOperation$zdh000$fabric-data-attachment-api-v1$copyAttachmentsOnClientRespawn */(
         var1, var2, var3, var4, (LocalPlayer)var5.get()
      );
   }

   public void clearLevel() {
      this.handler$zih000$fabric_lifecycle_events_v1$onClearLevel/* $VF was: handler$zih000$fabric-lifecycle-events-v1$onClearLevel */(null);
      this.clearCacheSlots();
      this.level = null;
      this.levelLoadTracker = null;
   }

   private void wrapOperation$zdh000$fabric_data_attachment_api_v1$copyAttachmentsOnClientRespawn/* $VF was: wrapOperation$zdh000$fabric-data-attachment-api-v1$copyAttachmentsOnClientRespawn */(
      Minecraft var1, LocalPlayer var2, Operation var3, ClientboundRespawnPacket var4, LocalPlayer var5
   ) {
      AttachmentTargetImpl.transfer(var5, var2, !var4.shouldKeep((byte)1));
      var3.call(new Object[]{var1, var2});
   }

   public void updateSearchTrees() {
      this.searchTrees.rebuildAfterLanguageChange();
   }
}
