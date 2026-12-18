package a;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public record dD(PoseStack YF, SubmitNodeCollector QW, int fk, AvatarRenderState eP, AbstractClientPlayer wO, PlayerModel Iw, float jO) {
}
