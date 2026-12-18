package net.minecraft.network;

import a.s7;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperationRuntime;
import com.mojang.logging.LogUtils;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.io.IOException;
import java.util.List;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.fabricmc.fabric.impl.networking.context.PacketContextImpl;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketType;
import net.minecraft.util.profiling.jfr.JvmProfiler;
import org.slf4j.Logger;

public class PacketDecoder<T extends PacketListener> extends ByteToMessageDecoder implements ProtocolSwapHandler, ,  {
   private static final Logger LOGGER = LogUtils.getLogger();
   private final ProtocolInfo<T> protocolInfo;
   private PacketContext packetContext;

   public PacketDecoder(ProtocolInfo<T> var1) {
      this.protocolInfo = var1;
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      this.wrapMethod$zkc000$fabric_networking_api_v1$wrapWithContext/* $VF was: wrapMethod$zkc000$fabric-networking-api-v1$wrapWithContext */(
         var1, var2, var3, var1x -> {
            WrapOperationRuntime.checkArgumentCount(var1x, 3, "[io.netty.channel.ChannelHandlerContext, io.netty.buffer.ByteBuf, java.util.List]");
            this.decode$mixinextras$wrapped$7((ChannelHandlerContext)var1x[0], (ByteBuf)var1x[1], (List)var1x[2]);
            return (Void)null;
         }
      );
   }

   private void decode$mixinextras$wrapped$7(ChannelHandlerContext var1, ByteBuf var2, List var3) {
      int var4 = var2.readableBytes();

      Packet var5;
      try {
         StreamCodec var10000 = this.protocolInfo.codec();
         Object var9 = null;
         ByteBuf var8 = var2;
         StreamCodec var7 = var10000;
         ByteBuf var10 = var8;

         try {
            Object[] var12 = new Object[]{var7, var8};
            Object var11 = ((StreamCodec)var12[0]).decode(var12[1]);
            s7.L(this.protocolInfo, var10);
            var15 = var11;
         } catch (RuntimeException var13) {
            throw s7.L(this.protocolInfo, var10, var13);
         }

         var5 = (Packet)var15;
      } catch (Exception var14) {
         if (var14 instanceof SkipPacketException) {
            var2.skipBytes(var2.readableBytes());
         }

         throw var14;
      }

      PacketType var6 = var5.type();
      JvmProfiler.INSTANCE.onPacketReceived(this.protocolInfo.id(), var6, var1.channel().remoteAddress(), var4);
      if (var2.readableBytes() > 0) {
         throw new IOException(
            "Packet "
               + this.protocolInfo.id().id()
               + "/"
               + var6
               + " ("
               + var5.getClass().getSimpleName()
               + ") was larger than I expected, found "
               + var2.readableBytes()
               + " bytes extra whilst reading packet "
               + var6
         );
      }

      var3.add(var5);
      if (LOGGER.isDebugEnabled()) {
         LOGGER.debug(
            Connection.PACKET_RECEIVED_MARKER, " IN: [{}:{}] {} -> {} bytes", new Object[]{this.protocolInfo.id().id(), var6, var5.getClass().getName(), var4}
         );
      }

      ProtocolSwapHandler.handleInboundTerminalPacket(var1, var5);
   }

   public void fabric_setPacketContext(PacketContext var1) {
      this.packetContext = var1;
   }

   private void wrapMethod$zkc000$fabric_networking_api_v1$wrapWithContext/* $VF was: wrapMethod$zkc000$fabric-networking-api-v1$wrapWithContext */(
      ChannelHandlerContext var1, ByteBuf var2, List var3, Operation var4
   ) {
      ScopedValue.where(PacketContextImpl.VALUE, this.packetContext).run(() -> var4.call(new Object[]{var1, var2, var3}));
   }

   public void fabric_decode(ChannelHandlerContext var1, ByteBuf var2, List var3) {
      this.decode(var1, var2, var3);
   }
}
