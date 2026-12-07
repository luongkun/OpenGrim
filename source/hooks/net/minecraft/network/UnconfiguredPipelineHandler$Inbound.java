/*
 * Grim Client 5.0 - Hook/Mixin source (recovered)
 *
 * Original class : net.minecraft.network.UnconfiguredPipelineHandler$Inbound
 * Original path  : recovery-bundle/hooks/net/minecraft/network/UnconfiguredPipelineHandler$Inbound.java
 * Kind           : Minecraft hook class
 * Hook surface   : 0 named handler(s), 0 Li bridge call(s), 1 callback object(s), 0 native method(s)
 *
 * Role:
 *   Patched Minecraft class. The Grim client calls into this class through static bridge calls and
 *   callback objects.
 *
 * Recovered from grim-client-5.0.jar with CFR 0.152. Decompiler banners,
 * inline compiler markers and any decoder/crypto static initializers were
 * removed. Member names, signatures and hook bodies are preserved.
 */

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
import net.minecraft.network.protocol.Packet;

public class UnconfiguredPipelineHandler$Inbound
extends ChannelDuplexHandler {
    public void write(ChannelHandlerContext channelHandlerContext, Object object, ChannelPromise channelPromise) throws Exception {
        if (object instanceof UnconfiguredPipelineHandler$InboundConfigurationTask) {
            UnconfiguredPipelineHandler$InboundConfigurationTask inboundConfigurationTask = (UnconfiguredPipelineHandler$InboundConfigurationTask)object;
            try {
                inboundConfigurationTask.run(channelHandlerContext);
            }
            finally {
                ReferenceCountUtil.release((Object)object);
            }
            channelPromise.setSuccess();
        } else {
            channelHandlerContext.write(object, channelPromise);
        }
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object object) {
        b b2 = new b(true);
        if (_P.e(xB.class) && (object instanceof ByteBuf || object instanceof Packet)) {
            ReferenceCountUtil.release((Object)object);
            b2.c(true);
        }
        if (b2.a()) {
            return;
        }
        if (object instanceof ByteBuf || object instanceof Packet) {
            ReferenceCountUtil.release((Object)object);
            throw new DecoderException("Pipeline has no inbound protocol configured, can't process packet " + String.valueOf(object));
        }
        channelHandlerContext.fireChannelRead(object);
    }
}
