package net.minecraft.client.multiplayer;

import a.s7;
import b.b;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BooleanSupplier;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.fabricmc.fabric.api.networking.v1.context.PacketContextProvider;
import net.fabricmc.fabric.impl.networking.PacketListenerExtensions;
import net.fabricmc.fabric.impl.networking.client.ClientConfigurationNetworkAddon;
import net.fabricmc.fabric.impl.networking.client.ClientPlayNetworkAddon;
import net.fabricmc.fabric.mixin.networking.client.accessor.ClientCommonPacketListenerImplAccessor;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.dialog.DialogConnectionAccess;
import net.minecraft.client.gui.screens.dialog.DialogScreen;
import net.minecraft.client.gui.screens.dialog.DialogScreens;
import net.minecraft.client.gui.screens.dialog.WaitingForResponseScreen;
import net.minecraft.client.gui.screens.dialog.DialogScreen.WarningScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl.DeferredPacket;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl.PackConfirmScreen;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl.PackConfirmScreen.PendingRequest;
import net.minecraft.client.multiplayer.ServerData.ServerPackStatus;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.telemetry.WorldSessionTelemetryManager;
import net.minecraft.core.Holder;
import net.minecraft.network.Connection;
import net.minecraft.network.DisconnectionDetails;
import net.minecraft.network.PacketListener;
import net.minecraft.network.ServerboundPacketListener;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketUtils;
import net.minecraft.network.protocol.common.ClientCommonPacketListener;
import net.minecraft.network.protocol.common.ClientboundClearDialogPacket;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.network.protocol.common.ClientboundCustomReportDetailsPacket;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.common.ClientboundKeepAlivePacket;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.common.ClientboundResourcePackPopPacket;
import net.minecraft.network.protocol.common.ClientboundResourcePackPushPacket;
import net.minecraft.network.protocol.common.ClientboundServerLinksPacket;
import net.minecraft.network.protocol.common.ClientboundShowDialogPacket;
import net.minecraft.network.protocol.common.ClientboundStoreCookiePacket;
import net.minecraft.network.protocol.common.ClientboundTransferPacket;
import net.minecraft.network.protocol.common.ServerboundKeepAlivePacket;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket.Action;
import net.minecraft.network.protocol.common.custom.BrandPayload;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.DiscardedPayload;
import net.minecraft.network.protocol.cookie.ClientboundCookieRequestPacket;
import net.minecraft.network.protocol.cookie.ServerboundCookieResponsePacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.RunningOnDifferentThreadException;
import net.minecraft.server.ServerLinks;
import net.minecraft.server.ServerLinks.Entry;
import net.minecraft.server.ServerLinks.KnownLinkType;
import net.minecraft.server.ServerLinks.UntrustedEntry;
import net.minecraft.server.dialog.Dialog;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public abstract class ClientCommonPacketListenerImpl
   implements ClientCommonPacketListener,
   PacketContextProvider,
   ClientCommonPacketListenerImplAccessor,
   PacketListenerExtensions {
   private static final Component GENERIC_DISCONNECT_MESSAGE = Component.translatable("disconnect.lost");
   private static final Logger LOGGER = LogUtils.getLogger();
   protected final Minecraft minecraft;
   protected final Connection connection;
   protected final ServerData serverData;
   protected String serverBrand;
   protected final WorldSessionTelemetryManager telemetryManager;
   protected final Screen postDisconnectScreen;
   protected boolean isTransferring;
   private final List<DeferredPacket> deferredPackets = new ArrayList<>();
   protected final Map<Identifier, byte[]> serverCookies;
   protected Map<String, String> customReportDetails;
   private ServerLinks serverLinks;
   protected final Map<UUID, PlayerInfo> seenPlayers;
   protected boolean seenInsecureChatWarning;

   protected ClientCommonPacketListenerImpl(Minecraft var1, Connection var2, CommonListenerCookie var3) {
      this.minecraft = var1;
      this.connection = var2;
      this.serverData = var3.serverData();
      this.serverBrand = var3.serverBrand();
      this.telemetryManager = var3.telemetryManager();
      this.postDisconnectScreen = var3.postDisconnectScreen();
      this.serverCookies = var3.serverCookies();
      this.customReportDetails = var3.customReportDetails();
      this.serverLinks = var3.serverLinks();
      this.seenPlayers = new HashMap<>(var3.seenPlayers());
      this.seenInsecureChatWarning = var3.seenInsecureChatWarning();
   }

   public Connection getConnection() {
      return this.connection;
   }

   public void send(Packet<?> var1) {
      this.connection.send(var1);
   }

   public void handler$zkm000$fabric_networking_api_v1$onCustomPayload/* $VF was: handler$zkm000$fabric-networking-api-v1$onCustomPayload */(
      ClientboundCustomPayloadPacket var1, CallbackInfo var2
   ) {
      CustomPacketPayload var3 = var1.payload();

      try {
         boolean var4;
         if (this.getAddon() instanceof ClientPlayNetworkAddon var6) {
            var4 = var6.handle(var3);
         } else {
            if (!(this.getAddon() instanceof ClientConfigurationNetworkAddon var5)) {
               throw new IllegalStateException("Unknown network addon");
            }

            var4 = var5.handle(var3);
         }

         if (var4) {
            var2.cancel();
         }
      } catch (RunningOnDifferentThreadException var8) {
         this.minecraft.packetProcessor().scheduleIfPossible(this, var1);
         var2.cancel();
      }
   }

   public void fillListenerSpecificCrashDetails(CrashReport var1, CrashReportCategory var2) {
      var2.setDetail("Is Local", () -> String.valueOf(this.connection.isMemoryConnection()));
      var2.setDetail("Server type", () -> this.serverData != null ? this.serverData.type().toString() : "<none>");
      var2.setDetail("Server brand", () -> this.serverBrand);
      if (!this.customReportDetails.isEmpty()) {
         CrashReportCategory var3 = var1.addCategory("Custom Server Details");
         this.customReportDetails.forEach(var3::setDetail);
      }
   }

   public ServerLinks serverLinks() {
      return this.serverLinks;
   }

   public void showDialog(Holder<Dialog> var1, Screen var2) {
      this.showDialog(var1, this.createDialogAccess(), var2);
   }

   protected void showDialog(Holder<Dialog> var1, DialogConnectionAccess var2, Screen var3) {
      if (var3 instanceof WarningScreen var8) {
         Screen var10 = var8.returnScreen();
         Screen var11 = var10 instanceof DialogScreen var7 ? var7.previousScreen() : var10;
         DialogScreen var12 = DialogScreens.createFromData((Dialog)var1.value(), var11, var2);
         if (var12 != null) {
            var8.updateReturnScreen(var12);
         } else {
            LOGGER.warn("Failed to show dialog for data {}", var1);
         }
      } else {
         Screen var4;
         if (var3 instanceof DialogScreen var5) {
            var4 = var5.previousScreen();
         } else if (var3 instanceof WaitingForResponseScreen var6) {
            var4 = var6.previousScreen();
         } else {
            var4 = var3;
         }

         DialogScreen var9 = DialogScreens.createFromData((Dialog)var1.value(), var4, var2);
         if (var9 != null) {
            this.minecraft.gui.setScreen(var9);
         } else {
            LOGGER.warn("Failed to show dialog for data {}", var1);
         }
      }
   }

   public PacketContext getPacketContext() {
      return this.connection.getPacketContext();
   }

   public void handlePing(ClientboundPingPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.send(new ServerboundPongPacket(var1.getId()));
   }

   private void sendWhen(Packet<? extends ServerboundPacketListener> var1, BooleanSupplier var2, Duration var3) {
      if (var2.getAsBoolean()) {
         this.send(var1);
      } else {
         this.deferredPackets.add(new DeferredPacket(var1, var2, Util.getMillis() + var3.toMillis()));
      }
   }

   protected abstract DialogConnectionAccess createDialogAccess();

   protected void sendDeferredPackets() {
      Iterator var1 = this.deferredPackets.iterator();

      while (var1.hasNext()) {
         DeferredPacket var2 = (DeferredPacket)var1.next();
         if (var2.sendCondition().getAsBoolean()) {
            this.send(var2.packet);
            var1.remove();
         } else if (var2.expirationTime() <= Util.getMillis()) {
            var1.remove();
         }
      }
   }

   public void handleClearDialog(ClientboundClearDialogPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.clearDialog();
   }

   public void handleStoreCookie(ClientboundStoreCookiePacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.serverCookies.put(var1.key(), var1.payload());
   }

   public void handleResourcePackPop(ClientboundResourcePackPopPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      var1.id().ifPresentOrElse(var1x -> this.minecraft.getDownloadedPackSource().popPack(var1x), () -> this.minecraft.getDownloadedPackSource().popAll());
   }

   public void handleResourcePackPush(ClientboundResourcePackPushPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      UUID var2 = var1.id();
      URL var3 = parseResourcePackUrl(var1.url());
      if (var3 == null) {
         this.connection.send(new ServerboundResourcePackPacket(var2, Action.INVALID_URL));
      } else {
         String var4 = var1.hash();
         boolean var5 = var1.required();
         ServerPackStatus var6 = this.serverData != null ? this.serverData.getResourcePackStatus() : ServerPackStatus.PROMPT;
         if (var6 != ServerPackStatus.PROMPT && (!var5 || var6 != ServerPackStatus.DISABLED)) {
            this.minecraft.getDownloadedPackSource().pushPack(var2, var3, var4);
         } else {
            this.minecraft.gui.setScreen(this.addOrUpdatePackPrompt(var2, var3, var4, var5, (Component)var1.prompt().orElse(null)));
         }
      }
   }

   public void handleTransfer(ClientboundTransferPacket var1) {
      this.isTransferring = true;
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      if (this.serverData == null) {
         throw new IllegalStateException("Cannot transfer to server from singleplayer");
      }

      this.connection.disconnect(Component.translatable("disconnect.transfer"));
      this.connection.setReadOnly();
      this.connection.handleDisconnection();
      ServerAddress var2 = new ServerAddress(var1.host(), var1.port());
      ConnectScreen.startConnecting(
         Objects.requireNonNullElseGet(this.postDisconnectScreen, TitleScreen::new),
         this.minecraft,
         var2,
         this.serverData,
         false,
         new TransferState(this.serverCookies, this.seenPlayers, this.seenInsecureChatWarning)
      );
   }

   public void handleCustomReportDetails(ClientboundCustomReportDetailsPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.customReportDetails = var1.details();
   }

   private Optional<Path> storeDisconnectionReport(Packet var1, Throwable var2) {
      CrashReport var3 = CrashReport.forThrowable(var2, "Packet handling error");
      PacketUtils.fillCrashReport(var3, this, var1);
      Path var4 = this.minecraft.gameDirectory.toPath().resolve("debug");
      Path var5 = var4.resolve("disconnect-" + Util.getFilenameFormattedDateTime() + "-client.txt");
      Optional var6 = this.serverLinks.findKnownType(KnownLinkType.BUG_REPORT);
      List var7 = var6.<List>map(var0 -> List.of("Server bug reporting link: " + var0.link())).orElse(List.of());
      return var3.saveToFile(var5, ReportType.NETWORK_PROTOCOL_ERROR, var7) ? Optional.of(var5) : Optional.empty();
   }

   public void clearDialog() {
      if (this.minecraft.gui.screen() instanceof WarningScreen var1) {
         if (var1.returnScreen() instanceof DialogScreen var4) {
            var1.updateReturnScreen(var4.previousScreen());
         }
      } else if (this.minecraft.gui.screen() instanceof DialogScreen var2) {
         this.minecraft.gui.setScreen(var2.previousScreen());
      }
   }

   public void handleServerLinks(ClientboundServerLinksPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      List var2 = var1.links();
      Builder var3 = ImmutableList.builderWithExpectedSize(var2.size());

      for (UntrustedEntry var5 : var2) {
         try {
            URI var6 = Util.parseAndValidateUntrustedUri(var5.link());
            var3.add(new Entry(var5.type(), var6));
         } catch (Exception var7) {
            LOGGER.warn("Received invalid link for type {}:{}", new Object[]{var5.type(), var5.link(), var7});
         }
      }

      this.serverLinks = new ServerLinks(var3.build());
   }

   public void handleShowDialog(ClientboundShowDialogPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.showDialog(var1.dialog(), this.minecraft.gui.screen());
   }

   private static URL parseResourcePackUrl(String var0) {
      try {
         URL var1 = new URL(var0);
         String var2 = var1.getProtocol();
         return !"http".equals(var2) && !"https".equals(var2) ? null : var1;
      } catch (MalformedURLException var3) {
         return null;
      }
   }

   public void handleDisconnect(ClientboundDisconnectPacket var1) {
      this.connection.disconnect(var1.reason());
   }

   private static Component preparePackPrompt(Component var0, Component var1) {
      return var1 == null ? var0 : Component.translatable("multiplayer.texturePrompt.serverPrompt", new Object[]{var0, var1});
   }

   public void handleRequestCookie(ClientboundCookieRequestPacket var1) {
      PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
      this.connection.send(new ServerboundCookieResponsePacket(var1.key(), this.serverCookies.get(var1.key())));
   }

   private Screen addOrUpdatePackPrompt(UUID var1, URL var2, String var3, boolean var4, Component var5) {
      Screen var6 = this.minecraft.gui.screen();
      return var6 instanceof PackConfirmScreen var7
         ? var7.update(this.minecraft, var1, var2, var3, var4, var5)
         : new PackConfirmScreen(this, this.minecraft, var6, List.of(new PendingRequest(var1, var2, var3)), var4, var5);
   }

   protected Screen createDisconnectScreen(DisconnectionDetails var1) {
      Screen var2 = Objects.requireNonNullElseGet(
         this.postDisconnectScreen, () -> (Screen)(this.serverData != null ? new JoinMultiplayerScreen(new TitleScreen()) : new TitleScreen())
      );
      return this.serverData != null && this.serverData.isRealm()
         ? new DisconnectedScreen(var2, GENERIC_DISCONNECT_MESSAGE, var1, CommonComponents.GUI_BACK)
         : new DisconnectedScreen(var2, GENERIC_DISCONNECT_MESSAGE, var1);
   }

   protected abstract void handleCustomPayload(CustomPacketPayload var1);

   public void handleCustomPayload(ClientboundCustomPayloadPacket var1) {
      CallbackInfo var4 = new CallbackInfo("handleCustomPayload", true);
      this.handler$zkm000$fabric_networking_api_v1$onCustomPayload/* $VF was: handler$zkm000$fabric-networking-api-v1$onCustomPayload */(var1, var4);
      if (!var4.isCancelled()) {
         CustomPacketPayload var2 = var1.payload();
         if (!(var2 instanceof DiscardedPayload)) {
            PacketUtils.ensureRunningOnSameThread(var1, this, this.minecraft.packetProcessor());
            if (var2 instanceof BrandPayload var3) {
               this.serverBrand = var3.brand();
               this.telemetryManager.onServerBrandReceived(var3.brand());
            } else {
               this.handleCustomPayload(var2);
            }
         }
      }
   }

   public void onDisconnect(DisconnectionDetails var1) {
      this.telemetryManager.onDisconnect();
      this.minecraft.disconnect(this.createDisconnectScreen(var1), this.isTransferring);
      LOGGER.warn("Client disconnected with reason: {}", var1.reason().getString());
   }

   public boolean shouldHandleMessage(Packet<?> var1) {
      return super.shouldHandleMessage(var1)
         ? true
         : this.isTransferring && (var1 instanceof ClientboundStoreCookiePacket || var1 instanceof ClientboundTransferPacket);
   }

   public void handleKeepAlive(ClientboundKeepAlivePacket var1) {
      this.sendWhen(new ServerboundKeepAlivePacket(var1.getId()), () -> !RenderSystem.isFrozenAtPollEvents(), Duration.ofMinutes(1L));
   }

   public void onPacketError(Packet var1, Exception var2) {
      b var5 = new b(true);
      var1 = var1;
      var2 = var2;
      if (s7.t((PacketListener)this, var1)) {
         var5.c(true);
      }

      if (!var5.a()) {
         LOGGER.error("Failed to handle packet {}, disconnecting", var1, var2);
         Optional var3 = this.storeDisconnectionReport(var1, var2);
         Optional var4 = this.serverLinks.findKnownType(KnownLinkType.BUG_REPORT).map(Entry::link);
         this.connection.disconnect(new DisconnectionDetails(Component.translatable("disconnect.packetError"), var3, var4));
      }
   }

   public DisconnectionDetails createDisconnectionInfo(Component var1, Throwable var2) {
      Optional var3 = this.storeDisconnectionReport(null, var2);
      Optional var4 = this.serverLinks.findKnownType(KnownLinkType.BUG_REPORT).map(Entry::link);
      return new DisconnectionDetails(var1, var3, var4);
   }

   public String serverBrand() {
      return this.serverBrand;
   }
}
