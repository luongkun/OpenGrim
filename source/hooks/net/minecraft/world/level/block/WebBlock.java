/*
 * Grim Client 5.0 - Hook/Mixin source (recovered)
 *
 * Original class : net.minecraft.world.level.block.WebBlock
 * Original path  : recovery-bundle/hooks/net/minecraft/world/level/block/WebBlock.java
 * Kind           : Minecraft hook class
 * Hook surface   : 0 named handler(s), 1 Li bridge call(s), 1 callback object(s), 0 native method(s)
 *
 * Role:
 *   Patched Minecraft class. The Grim client calls into this class through static bridge calls and
 *   callback objects.
 *
 * Recovered from grim-client-5.0.jar with CFR 0.152. Decompiler banners,
 * inline compiler markers and any decoder/crypto static initializers were
 * removed. Member names, signatures and hook bodies are preserved.
 */

package net.minecraft.world.level.block;

import a.Li;
import b.b;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class WebBlock
extends Block {
    public static final MapCodec<WebBlock> CODEC = WebBlock.simpleCodec(WebBlock::new);

    public WebBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    public MapCodec<WebBlock> codec() {
        return CODEC;
    }

    @Override
    protected void entityInside(BlockState blockState, Level level, BlockPos blockPos, Entity entity, InsideBlockEffectApplier insideBlockEffectApplier, boolean bl) {
        LivingEntity livingEntity;
        b b2 = new b(true);
        if (Li.F(entity, blockPos)) {
            b2.c(true);
        }
        if (b2.a()) {
            return;
        }
        Vec3 vec3 = new Vec3(0.25, (double)0.05f, 0.25);
        if (entity instanceof LivingEntity && (livingEntity = (LivingEntity)entity).hasEffect((Holder<MobEffect>)MobEffects.WEAVING)) {
            vec3 = new Vec3(0.5, 0.25, 0.5);
        }
        entity.makeStuckInBlock(blockState, vec3);
    }
}
