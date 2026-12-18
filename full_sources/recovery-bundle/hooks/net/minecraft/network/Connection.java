package net.minecraft.network;

import a.Di;
import a.ER;
import a.FI;
import a.Q0;
import a.V3;
import a.YW;
import a.Yo;
import a._P;
import a.dY;
import a.jE;
import a.s7;
import a.wJ;
import b.b;
import com.google.common.collect.Queues;
import com.mojang.logging.LogUtils;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandler;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.local.LocalChannel;
import io.netty.channel.local.LocalServerChannel;
import io.netty.handler.flow.FlowControlHandler;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.TimeoutException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.ClosedChannelException;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionException;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.fabricmc.fabric.impl.networking.PacketCallbackListener;
import net.fabricmc.fabric.impl.networking.PacketListenerExtensions;
import net.fabricmc.fabric.impl.networking.PayloadTypeRegistryImpl;
import net.fabricmc.fabric.impl.networking.VanillaPacketTypes;
import net.fabricmc.fabric.impl.networking.context.PacketContextImpl;
import net.fabricmc.fabric.impl.networking.context.PacketContextSetter;
import net.fabricmc.fabric.impl.networking.splitter.FabricPacketMerger;
import net.fabricmc.fabric.impl.networking.splitter.FabricPacketSplitter;
import net.minecraft.SharedConstants;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.Connection.1;
import net.minecraft.network.Connection.2;
import net.minecraft.network.Connection.3;
import net.minecraft.network.UnconfiguredPipelineHandler.InboundConfigurationTask;
import net.minecraft.network.UnconfiguredPipelineHandler.Outbound;
import net.minecraft.network.UnconfiguredPipelineHandler.OutboundConfigurationTask;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.protocol.BundlerInfo;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.handshake.ClientIntent;
import net.minecraft.network.protocol.handshake.ClientIntentionPacket;
import net.minecraft.network.protocol.handshake.HandshakeProtocols;
import net.minecraft.network.protocol.handshake.ServerHandshakePacketListener;
import net.minecraft.network.protocol.login.ClientLoginPacketListener;
import net.minecraft.network.protocol.login.ClientboundLoginDisconnectPacket;
import net.minecraft.network.protocol.login.LoginProtocols;
import net.minecraft.network.protocol.status.ClientStatusPacketListener;
import net.minecraft.network.protocol.status.StatusProtocols;
import net.minecraft.server.RunningOnDifferentThreadException;
import net.minecraft.server.network.EventLoopGroupHolder;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.util.debugchart.LocalSampleLogger;
import org.slf4j.Logger;
import org.slf4j.Marker;
import org.slf4j.MarkerFactory;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class Connection extends SimpleChannelInboundHandler<Packet<?>> implements , ,  {
   private static final float AVERAGE_PACKETS_SMOOTHING = 0.75F;
   private static final Logger LOGGER = LogUtils.getLogger();
   public static final Marker ROOT_MARKER = MarkerFactory.getMarker("NETWORK");
   public static final Marker PACKET_MARKER = (Marker)Util.make(MarkerFactory.getMarker("NETWORK_PACKETS"), var0 -> var0.add(ROOT_MARKER));
   public static final Marker PACKET_RECEIVED_MARKER = (Marker)Util.make(MarkerFactory.getMarker("PACKET_RECEIVED"), var0 -> var0.add(PACKET_MARKER));
   public static final Marker PACKET_SENT_MARKER = (Marker)Util.make(MarkerFactory.getMarker("PACKET_SENT"), var0 -> var0.add(PACKET_MARKER));
   private static final ProtocolInfo<ServerHandshakePacketListener> INITIAL_PROTOCOL = HandshakeProtocols.SERVERBOUND;
   private final PacketFlow receiving;
   private volatile boolean sendLoginDisconnect;
   private final Queue<Consumer<Connection>> pendingActions;
   public Channel channel;
   private SocketAddress address;
   private volatile PacketListener disconnectListener;
   private volatile PacketListener packetListener;
   private DisconnectionDetails disconnectionDetails;
   private boolean disconnectionHandled;
   private int receivedPackets;
   private int sentPackets;
   private float averageReceivedPackets;
   private float averageSentPackets;
   private int tickCount;
   private boolean handlingFault;
   private volatile DisconnectionDetails delayedDisconnect;
   private BandwidthDebugMonitor bandwidthDebugMonitor;
   private UUID intendedProfileId;
   private Map playChannels;
   private final PacketContextImpl packetContext = new PacketContextImpl(this);
   private Set syncedRecipeSerializers = Set.of();

   public Connection(PacketFlow var1) {
      this.sendLoginDisconnect = true;
      this.pendingActions = Queues.newConcurrentLinkedQueue();
      this.receiving = var1;
      this.handler$zjn000$fabric_networking_api_v1$initAddedFields/* $VF was: handler$zjn000$fabric-networking-api-v1$initAddedFields */(var1, null);
   }

   private void flush() {
      if (this.channel.eventLoop().inEventLoop()) {
         this.channel.flush();
      } else {
         this.channel.eventLoop().execute(() -> this.channel.flush());
      }
   }

   public void setReadOnly() {
      if (this.channel != null) {
         this.channel.config().setAutoRead(false);
      }
   }

   public static ChannelFuture connect(InetSocketAddress var0, EventLoopGroupHolder var1, Connection var2) {
      return ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group(var1.eventLoopGroup())).handler(new 1(var2))).channel(var1.channelCls()))
         .connect(var0.getAddress(), var0.getPort());
   }

   public boolean isConnected() {
      return this.channel != null && this.channel.isOpen();
   }

   public SocketAddress getRemoteAddress() {
      return this.address;
   }

   public void tick() {
      this.flushQueue();
      if (this.packetListener instanceof TickablePacketListener var1) {
         var1.tick();
      }

      if (!this.isConnected() && !this.disconnectionHandled) {
         this.handleDisconnection();
      }

      if (this.channel != null) {
         this.channel.flush();
      }

      if (this.tickCount++ % 20 == 0) {
         this.tickSecond();
      }

      if (this.bandwidthDebugMonitor != null) {
         this.bandwidthDebugMonitor.tick();
      }
   }

   public void send(Packet<?> var1, ChannelFutureListener var2) {
      this.send(var1, var2, true);
   }

   public void send(Packet<?> var1) {
      b var2 = new b(true);
      var1 = var1;
      dY var3 = FI.b(var1);
      ClientPacketListener var4 = V3.p.getConnection();
      YW var5 = new YW(var3, var4 != null && var4.getConnection() == this);
      var5.R();
      ER var6 = _P.n();
      if (!var5.w() && var6 != null) {
         var6.V(var3);
      }

      Q0 var7 = _P.D();
      if (!var5.w() && var7 != null) {
         var7.m(var3);
      }

      jE var8 = _P.P();
      if (!var5.w() && var8 != null) {
         var8.W(var3);
      }

      wJ var9 = _P.u();
      if (!var5.w() && var9 != null) {
         var9.E(var3);
      }

      if (var5.w()) {
         var2.c(true);
      }

      if (!var2.a()) {
         this.send(var1, null);
      }
   }

   public void send(Packet<?> var1, ChannelFutureListener var2, boolean var3) {
      if (this.isConnected()) {
         this.flushQueue();
         this.sendPacket(var1, var2, var3);
      } else {
         this.pendingActions.add(var3x -> var3x.sendPacket(var1, var2, var3));
      }
   }

   private void handler$zjn000$fabric_networking_api_v1$unwatchAddon/* $VF was: handler$zjn000$fabric-networking-api-v1$unwatchAddon */(
      ProtocolInfo var1, PacketListener var2, CallbackInfo var3
   ) {
      if (this.packetListener instanceof PacketListenerExtensions var4) {
         var4.getAddon().endSession();
      }
   }

   private void handler$zjn000$fabric_networking_api_v1$disconnectAddon/* $VF was: handler$zjn000$fabric-networking-api-v1$disconnectAddon */(
      ChannelHandlerContext var1, CallbackInfo var2
   ) {
      if (this.packetListener instanceof PacketListenerExtensions var3) {
         var3.getAddon().handleDisconnect();
      }
   }

   private void handler$zjn000$fabric_networking_api_v1$disconnectAddon/* $VF was: handler$zjn000$fabric-networking-api-v1$disconnectAddon */(CallbackInfo var1) {
      if (this.packetListener instanceof PacketListenerExtensions var2) {
         var2.getAddon().handleDisconnect();
      }
   }

   private void handler$zjn000$fabric_networking_api_v1$checkPacket/* $VF was: handler$zjn000$fabric-networking-api-v1$checkPacket */(
      Packet var1, ChannelFutureListener var2, boolean var3, CallbackInfo var4
   ) {
      if (this.packetListener instanceof PacketCallbackListener) {
         ((PacketCallbackListener)this.packetListener).sent(var1);
      }
   }

   private void handler$zjn000$fabric_networking_api_v1$initAddedFields/* $VF was: handler$zjn000$fabric-networking-api-v1$initAddedFields */(
      PacketFlow var1, CallbackInfo var2
   ) {
      this.playChannels = new ConcurrentHashMap();
   }

   public void setListenerForServerboundHandshake(PacketListener var1) {
      if (this.packetListener != null) {
         throw new IllegalStateException("Listener already set");
      }

      if (this.receiving == PacketFlow.SERVERBOUND && var1.flow() == PacketFlow.SERVERBOUND && var1.protocol() == INITIAL_PROTOCOL.id()) {
         this.packetListener = var1;
      } else {
         throw new IllegalStateException("Invalid initial listener");
      }
   }

   public void initiateServerboundStatusConnection(String var1, int var2, ClientStatusPacketListener var3) {
      this.initiateServerboundConnection(var1, var2, StatusProtocols.SERVERBOUND, StatusProtocols.CLIENTBOUND, var3, ClientIntent.STATUS);
   }

   private <S extends ServerboundPacketListener, C extends ClientboundPacketListener> void initiateServerboundConnection(
      String var1, int var2, ProtocolInfo<S> var3, ProtocolInfo<C> var4, C var5, ClientIntent var6
   ) {
      if (var3.id() != var4.id()) {
         throw new IllegalStateException("Mismatched initial protocols");
      }

      this.disconnectListener = var5;
      this.runOnceConnected(var7 -> {
         this.setupInboundProtocol(var4, var5);
         var7.sendPacket(new ClientIntentionPacket(SharedConstants.getCurrentVersion().protocolVersion(), var1, var2, var6), null, true);
         this.setupOutboundProtocol(var3);
      });
   }

   private static void syncAfterConfigurationChange(ChannelFuture var0) {
      try {
         var0.syncUninterruptibly();
      } catch (Exception var2) {
         if (var2 instanceof ClosedChannelException) {
            LOGGER.info("Connection closed during protocol change");
         } else {
            throw var2;
         }
      }
   }

   public Set fabric_getSyncedRecipeSerializers() {
      return this.syncedRecipeSerializers;
   }

   public Collection fabric_getPendingChannelsNames(ConnectionProtocol var1) {
      return this.playChannels.computeIfAbsent(var1, var0 -> Collections.newSetFromMap(new ConcurrentHashMap()));
   }

   public void fabric_setSyncedRecipeSerializers(Set var1) {
      this.syncedRecipeSerializers = var1;
   }

   public void disconnect(Component var1) {
      this.disconnect(new DisconnectionDetails(var1));
   }

   public void disconnect(DisconnectionDetails var1) {
      if (this.channel == null) {
         this.delayedDisconnect = var1;
      }

      if (this.isConnected()) {
         this.channel.close().awaitUninterruptibly();
         this.disconnectionDetails = var1;
      }
   }

   private void sendPacket(Packet<?> var1, ChannelFutureListener var2, boolean var3) {
      this.handler$zjn000$fabric_networking_api_v1$checkPacket/* $VF was: handler$zjn000$fabric-networking-api-v1$checkPacket */(var1, var2, var3, null);
      this.sentPackets++;
      if (this.channel.eventLoop().inEventLoop()) {
         this.doSendPacket(var1, var2, var3);
      } else {
         this.channel.eventLoop().execute(() -> this.doSendPacket(var1, var2, var3));
      }
   }

   public static Connection connectToLocalServer(SocketAddress var0) {
      Connection var1 = new Connection(PacketFlow.CLIENTBOUND);
      ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group(EventLoopGroupHolder.local().eventLoopGroup())).handler(new 3(var1)))
            .channel(EventLoopGroupHolder.local().channelCls()))
         .connect(var0)
         .syncUninterruptibly();
      return var1;
   }

   public <S extends ServerboundPacketListener, C extends ClientboundPacketListener> void initiateServerboundPlayConnection(
      String var1, int var2, ProtocolInfo<S> var3, ProtocolInfo<C> var4, C var5, boolean var6
   ) {
      this.initiateServerboundConnection(var1, var2, var3, var4, var5, var6 ? ClientIntent.TRANSFER : ClientIntent.LOGIN);
   }

   public void initiateServerboundPlayConnection(String var1, int var2, ClientLoginPacketListener var3) {
      this.initiateServerboundConnection(var1, var2, LoginProtocols.SERVERBOUND, LoginProtocols.CLIENTBOUND, var3, ClientIntent.LOGIN);
   }

   public PacketContext getPacketContext() {
      return this.packetContext;
   }

   public PacketFlow getSending() {
      return this.receiving.getOpposite();
   }

   protected void tickSecond() {
      this.averageSentPackets = Mth.lerp(0.75F, this.sentPackets, this.averageSentPackets);
      this.averageReceivedPackets = Mth.lerp(0.75F, this.receivedPackets, this.averageReceivedPackets);
      this.sentPackets = 0;
      this.receivedPackets = 0;
   }

   private void flushQueue() {
      if (this.channel != null && this.channel.isOpen()) {
         synchronized (this.pendingActions) {
            Consumer var2;
            while ((var2 = this.pendingActions.poll()) != null) {
               var2.accept(this);
            }
         }
      }
   }

   public void setupOutboundProtocol(ProtocolInfo<?> var1) {
      if (var1.flow() != this.getSending()) {
         throw new IllegalStateException("Invalid outbound protocol: " + var1.id());
      }

      OutboundConfigurationTask var2 = UnconfiguredPipelineHandler.setupOutboundProtocol(var1);
      BundlerInfo var3 = var1.bundlerInfo();
      if (var3 != null) {
         PacketBundleUnpacker var4 = new PacketBundleUnpacker(var3);
         var2 = var2.andThen(var1x -> var1x.pipeline().addAfter("encoder", "unbundler", var4));
      }

      boolean var6 = var1.id() == ConnectionProtocol.LOGIN;
      Channel var10000 = this.channel;
      OutboundConfigurationTask var5 = var2.andThen(var2x -> this.sendLoginDisconnect = var6);
      syncAfterConfigurationChange(
         var10000.writeAndFlush(
            this.modify$zjn000$fabric_networking_api_v1$injectFabricPacketSlitterHandlerOutbound/* $VF was: modify$zjn000$fabric-networking-api-v1$injectFabricPacketSlitterHandlerOutbound */(
               var5, var1
            )
         )
      );
   }

   public void flushChannel() {
      if (this.isConnected()) {
         this.flush();
      } else {
         this.pendingActions.add(Connection::flush);
      }
   }

   public void handleDisconnection() {
      if (this.channel != null && !this.channel.isOpen()) {
         if (this.disconnectionHandled) {
            LOGGER.warn("handleDisconnection() called twice");
         } else {
            this.disconnectionHandled = true;
            PacketListener var1 = this.getPacketListener();
            PacketListener var2 = var1 != null ? var1 : this.disconnectListener;
            if (var2 != null) {
               DisconnectionDetails var3 = Objects.requireNonNullElseGet(
                  this.getDisconnectionDetails(), () -> new DisconnectionDetails(Component.translatable("multiplayer.disconnect.generic"))
               );
               this.handler$zjn000$fabric_networking_api_v1$disconnectAddon/* $VF was: handler$zjn000$fabric-networking-api-v1$disconnectAddon */(null);
               var2.onDisconnect(var3);
            }
         }
      }
   }

   public <T extends PacketListener> void setupInboundProtocol(ProtocolInfo<T> var1, T var2) {
      this.validateListener(var1, var2);
      if (var1.flow() != this.getReceiving()) {
         throw new IllegalStateException("Invalid inbound protocol: " + var1.id());
      }

      this.packetListener = var2;
      this.disconnectListener = null;
      InboundConfigurationTask var3 = UnconfiguredPipelineHandler.setupInboundProtocol(var1);
      BundlerInfo var4 = var1.bundlerInfo();
      if (var4 != null) {
         PacketBundlePacker var5 = new PacketBundlePacker(var4);
         var3 = var3.andThen(var1x -> var1x.pipeline().addAfter("decoder", "bundler", var5));
      }

      InboundConfigurationTask var6 = var3;
      syncAfterConfigurationChange(
         this.channel
            .writeAndFlush(
               this.modify$zjn000$fabric_networking_api_v1$injectFabricPacketSlitterHandlerInbound/* $VF was: modify$zjn000$fabric-networking-api-v1$injectFabricPacketSlitterHandlerInbound */(
                  var6, var1
               )
            )
      );
   }

   public boolean isMemoryConnection() {
      return this.channel instanceof LocalChannel || this.channel instanceof LocalServerChannel;
   }

   private Object modify$zjn000$fabric_networking_api_v1$injectFabricPacketSlitterHandlerOutbound/* $VF was: modify$zjn000$fabric-networking-api-v1$injectFabricPacketSlitterHandlerOutbound */(
      Object var1, ProtocolInfo var2
   ) {
      var1 = var1.andThen(var1x -> {
         if (var1x.pipeline().get("encoder") instanceof PacketContextSetter var2x) {
            var2x.fabric_setPacketContext(this.packetContext);
         }
      });
      PayloadTypeRegistryImpl var3 = PayloadTypeRegistryImpl.get(var2);
      return var3 == null ? var1 : var1.andThen(var1x -> {
         FabricPacketSplitter var2x = new FabricPacketSplitter((PacketEncoder)var1x.pipeline().get(PacketEncoder.class), var3);
         var1x.pipeline().addAfter("encoder", "fabric:splitter", var2x);
      });
   }

   private Object modify$zjn000$fabric_networking_api_v1$injectFabricPacketSlitterHandlerInbound/* $VF was: modify$zjn000$fabric-networking-api-v1$injectFabricPacketSlitterHandlerInbound */(
      Object var1, ProtocolInfo var2
   ) {
      var1 = var1.andThen(var1x -> {
         if (var1x.pipeline().get("decoder") instanceof PacketContextSetter var2x) {
            var2x.fabric_setPacketContext(this.packetContext);
         }
      });
      PayloadTypeRegistryImpl var3 = PayloadTypeRegistryImpl.get(var2);
      return var3 == null ? var1 : var1.andThen(var2x -> {
         FabricPacketMerger var3x = new FabricPacketMerger((PacketDecoder)var2x.pipeline().get(PacketDecoder.class), var3, VanillaPacketTypes.get(var2));
         var2x.pipeline().addAfter("decoder", "fabric:merger", var3x);
      });
   }

   public void setEncryptionKey(Cipher var1, Cipher var2) {
      this.channel.pipeline().addBefore("splitter", "decrypt", new CipherDecoder(var1));
      this.channel.pipeline().addBefore("prepender", "encrypt", new CipherEncoder(var2));
   }

   public static Connection connectToServer(InetSocketAddress var0, EventLoopGroupHolder var1, LocalSampleLogger var2) {
      Connection var3 = new Connection(PacketFlow.CLIENTBOUND);
      if (var2 != null) {
         var3.setBandwidthLogger(var2);
      }

      ChannelFuture var4 = connect(var0, var1, var3);
      var4.syncUninterruptibly();
      return var3;
   }

   private static String inboundHandlerName(boolean var0) {
      return var0 ? "decoder" : "inbound_config";
   }

   public void configurePacketHandler(ChannelPipeline var1) {
      var1.addLast("hackfix", new 2(this)).addLast("packet_handler", this);
   }

   public static void configureSerialization(ChannelPipeline var0, PacketFlow var1, boolean var2, BandwidthDebugMonitor var3) {
      PacketFlow var4 = var1.getOpposite();
      boolean var5 = var1 == PacketFlow.SERVERBOUND;
      boolean var6 = var4 == PacketFlow.SERVERBOUND;
      var0.addLast("splitter", createFrameDecoder(var3, var2))
         .addLast(new ChannelHandler[]{new FlowControlHandler()})
         .addLast(inboundHandlerName(var5), (ChannelHandler)(var5 ? new PacketDecoder(INITIAL_PROTOCOL) : new UnconfiguredPipelineHandler$Inbound()))
         .addLast("prepender", createFrameEncoder(var2))
         .addLast(outboundHandlerName(var6), (ChannelHandler)(var6 ? new PacketEncoder(INITIAL_PROTOCOL) : new Outbound()));
   }

   public void setBandwidthLogger(LocalSampleLogger var1) {
      this.bandwidthDebugMonitor = new BandwidthDebugMonitor(var1);
   }

   private static <T extends PacketListener> void genericsFtw(Packet<T> var0, PacketListener var1) {
      b var2 = new b(true);
      var0 = var0;
      var1 = var1;
      Di var3 = FI.z(var0, var1);
      Yo var4 = new Yo(var3);
      var4.R();
      ER var5 = _P.n();
      if (var5 != null) {
         var5.b(var3);
      }

      Q0 var6 = _P.D();
      if (var6 != null) {
         var6.o(var3);
      }

      jE var7 = _P.P();
      if (var7 != null) {
         var7.u(var3);
      }

      if (var4.w()) {
         var2.c(true);
      }

      if (!var2.a()) {
         var0.handle(var1);
      }
   }

   public void runOnceConnected(Consumer<Connection> var1) {
      if (this.isConnected()) {
         this.flushQueue();
         var1.accept(this);
      } else {
         this.pendingActions.add(var1);
      }
   }

   private static ChannelInboundHandler createFrameDecoder(BandwidthDebugMonitor var0, boolean var1) {
      if (!var1) {
         return new Varint21FrameDecoder(var0);
      } else {
         return (ChannelInboundHandler)(var0 != null ? new MonitoredLocalFrameDecoder(var0) : new LocalFrameDecoder());
      }
   }

   private static ChannelOutboundHandler createFrameEncoder(boolean var0) {
      return (ChannelOutboundHandler)(var0 ? new LocalFrameEncoder() : new Varint21LengthFieldPrepender());
   }

   public static void configureInMemoryPipeline(ChannelPipeline var0, PacketFlow var1) {
      configureSerialization(var0, var1, true, null);
   }

   public static Connection fromChannel(Channel var0, PacketFlow var1, LocalSampleLogger var2) {
      Connection var3 = new Connection(var1);
      if (var2 != null) {
         var3.setBandwidthLogger(var2);
      }

      ChannelPipeline var4 = var0.pipeline().addLast("timeout", new ReadTimeoutHandler(30));
      configureSerialization(var4, var1, false, var3.bandwidthDebugMonitor);
      var3.configurePacketHandler(var4);
      EventLoopGroupHolder.local().eventLoopGroup().register(var0).syncUninterruptibly();
      return var3;
   }

   public boolean isConnecting() {
      return this.channel == null;
   }

   public PacketListener getPacketListener() {
      return this.packetListener;
   }

   public DisconnectionDetails getDisconnectionDetails() {
      return this.disconnectionDetails;
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      b var8 = new b(true);
      var1 = var1;
      var2 = var2;
      PacketListener var9 = this.getPacketListener();
      if (s7.E(var9, var2)) {
         var8.c(true);
      }

      if (!var8.a()) {
         if (var2 instanceof SkipPacketException) {
            LOGGER.debug("Skipping packet due to errors", var2.getCause());
         } else {
            boolean var3 = !this.handlingFault;
            this.handlingFault = true;
            if (this.channel.isOpen()) {
               if (var2 instanceof TimeoutException) {
                  LOGGER.debug("Timeout", var2);
                  this.disconnect(Component.translatable("disconnect.timeout"));
               } else {
                  MutableComponent var4 = Component.translatable("disconnect.genericReason", new Object[]{"Internal Exception: " + var2});
                  PacketListener var6 = this.packetListener;
                  DisconnectionDetails var5;
                  if (var6 != null) {
                     var5 = var6.createDisconnectionInfo(var4, var2);
                  } else {
                     var5 = new DisconnectionDetails(var4);
                  }

                  if (var3) {
                     LOGGER.debug("Failed to sent packet", var2);
                     if (this.getSending() == PacketFlow.CLIENTBOUND) {
                        Object var7 = this.sendLoginDisconnect ? new ClientboundLoginDisconnectPacket(var4) : new ClientboundDisconnectPacket(var4);
                        this.send((Packet<?>)var7, PacketSendListener.thenRun(() -> this.disconnect(var5)));
                     } else {
                        this.disconnect(var5);
                     }

                     this.setReadOnly();
                  } else {
                     LOGGER.debug("Double fault", var2);
                     this.disconnect(var5);
                  }
               }
            }
         }
      }
   }

   private void validateListener(ProtocolInfo<?> var1, PacketListener var2) {
      this.handler$zjn000$fabric_networking_api_v1$unwatchAddon/* $VF was: handler$zjn000$fabric-networking-api-v1$unwatchAddon */(var1, var2, null);
      Objects.requireNonNull(var2, "packetListener");
      PacketFlow var3 = var2.flow();
      if (var3 != this.receiving) {
         throw new IllegalStateException("Trying to set listener for wrong side: connection is " + this.receiving + ", but listener is " + var3);
      }

      ConnectionProtocol var4 = var2.protocol();
      if (var1.id() != var4) {
         throw new IllegalStateException("Listener protocol (" + var4 + ") does not match requested one " + var1);
      }
   }

   private void doSendPacket(Packet<?> var1, ChannelFutureListener var2, boolean var3) {
      if (var2 != null) {
         ChannelFuture var4 = var3 ? this.channel.writeAndFlush(var1) : this.channel.write(var1);
         var4.addListener(var2);
      } else if (var3) {
         this.channel.writeAndFlush(var1, this.channel.voidPromise());
      } else {
         this.channel.write(var1, this.channel.voidPromise());
      }
   }

   private static String outboundHandlerName(boolean var0) {
      return var0 ? "encoder" : "outbound_config";
   }

   public void channelInactive(ChannelHandlerContext var1) {
      this.handler$zjn000$fabric_networking_api_v1$disconnectAddon/* $VF was: handler$zjn000$fabric-networking-api-v1$disconnectAddon */(var1, null);
      this.disconnect(Component.translatable("disconnect.endOfStream"));
   }

   public float getAverageReceivedPackets() {
      return this.averageReceivedPackets;
   }

   public PacketFlow getReceiving() {
      return this.receiving;
   }

   public String getLoggableAddress(boolean var1) {
      if (this.address == null) {
         return "local";
      } else {
         return var1 ? this.address.toString() : "IP hidden";
      }
   }

   protected void channelRead0(ChannelHandlerContext var1, Packet<?> var2) {
      if (this.channel.isOpen()) {
         PacketListener var3 = this.packetListener;
         if (var3 == null) {
            throw new IllegalStateException("Received a packet before the packet listener was initialized");
         }

         if (var3.shouldHandleMessage(var2)) {
            try {
               Object var7 = null;
               PacketListener var6 = var3;
               Packet var5 = var2;

               try {
                  Object[] var9 = new Object[]{var5, var6};
                  genericsFtw((Packet)var9[0], (PacketListener)var9[1]);
                  Object var10000 = null;
               } catch (ClassCastException var10) {
                  if (!s7.t(var6, var5)) {
                     throw var10;
                  }
               }
            } catch (RunningOnDifferentThreadException var11) {
            } catch (RejectedExecutionException var12) {
               this.disconnect(Component.translatable("multiplayer.disconnect.server_shutdown"));
            } catch (ClassCastException var13) {
               LOGGER.error("Received {} that couldn't be processed", var2.getClass(), var13);
               this.disconnect(Component.translatable("multiplayer.disconnect.invalid_packet"));
            }

            this.receivedPackets++;
         }
      }
   }

   public void channelActive(ChannelHandlerContext var1) throws Exception {
      super.channelActive(var1);
      this.channel = var1.channel();
      this.address = this.channel.remoteAddress();
      if (this.delayedDisconnect != null) {
         this.disconnect(this.delayedDisconnect);
      }
   }

   public UUID getIntendedProfileId() {
      return this.intendedProfileId;
   }

   public void setIntendedProfileId(UUID var1) {
      this.intendedProfileId = var1;
   }

   public float getAverageSentPackets() {
      return this.averageSentPackets;
   }

   public void setupCompression(int var1, boolean var2) {
      if (var1 >= 0) {
         if (this.channel.pipeline().get("decompress") instanceof CompressionDecoder var3) {
            var3.setThreshold(var1, var2);
         } else {
            this.channel.pipeline().addAfter("splitter", "decompress", new CompressionDecoder(var1, var2));
         }

         if (this.channel.pipeline().get("compress") instanceof CompressionEncoder var5) {
            var5.setThreshold(var1);
         } else {
            this.channel.pipeline().addAfter("prepender", "compress", new CompressionEncoder(var1));
         }
      } else {
         if (this.channel.pipeline().get("decompress") instanceof CompressionDecoder) {
            this.channel.pipeline().remove("decompress");
         }

         if (this.channel.pipeline().get("compress") instanceof CompressionEncoder) {
            this.channel.pipeline().remove("compress");
         }
      }
   }
}
