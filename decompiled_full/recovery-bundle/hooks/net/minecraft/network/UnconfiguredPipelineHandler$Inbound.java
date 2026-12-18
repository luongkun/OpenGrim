package net.minecraft.network;

import a._P;
import a.xB;
import b.b;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.DecoderException;
import io.netty.util.ReferenceCountUtil;
import net.minecraft.network.UnconfiguredPipelineHandler.InboundConfigurationTask;
import net.minecraft.network.protocol.Packet;

public class UnconfiguredPipelineHandler$Inbound extends ChannelDuplexHandler {
   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      if (var2 instanceof InboundConfigurationTask var4) {
         try {
            var4.run(var1);
         } finally {
            ReferenceCountUtil.release(var2);
         }

         var3.setSuccess();
      } else {
         var1.write(var2, var3);
      }
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) {
      b var3 = new b(true);
      var1 = var1;
      var2 = var2;
      if (_P.e(xB.class) && (var2 instanceof ByteBuf || var2 instanceof Packet)) {
         ReferenceCountUtil.release(var2);
         var3.c(true);
      }

      if (!var3.a()) {
         if (!(var2 instanceof ByteBuf) && !(var2 instanceof Packet)) {
            var1.fireChannelRead(var2);
         } else {
            ReferenceCountUtil.release(var2);
            throw new DecoderException("Pipeline has no inbound protocol configured, can't process packet " + var2);
         }
      }
   }
}
