/*
 * Grim Client 5.0 - Hook/Mixin source (recovered)
 *
 * Original class : net.minecraft.world.item.context.UseOnContext
 * Original path  : recovery-bundle/hooks/net/minecraft/world/item/context/UseOnContext.java
 * Kind           : Minecraft hook class
 * Hook surface   : 0 named handler(s), 0 Li bridge call(s), 0 callback object(s), 0 native method(s)
 *
 * Role:
 *   Patched Minecraft class. No named handler methods remain in this copy; it is part of the hook
 *   bundle.
 *
 * Recovered from grim-client-5.0.jar with CFR 0.152. Decompiler banners,
 * inline compiler markers and any decoder/crypto static initializers were
 * removed. Member names, signatures and hook bodies are preserved.
 */

package net.minecraft.world.item.context;

import a.P2;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class UseOnContext {
    private final Player player;
    private final InteractionHand hand;
    private final BlockHitResult hitResult;
    private final Level level;
    private final ItemStack itemStack;

    public UseOnContext(Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        this(player.level(), player, interactionHand, player.getItemInHand(interactionHand), blockHitResult);
    }

    public UseOnContext(Level level, Player player, InteractionHand interactionHand, ItemStack itemStack, BlockHitResult blockHitResult) {
        this.player = player;
        this.hand = interactionHand;
        this.hitResult = blockHitResult;
        this.itemStack = itemStack;
        this.level = level;
    }

    public boolean isInside() {
        return this.hitResult.isInside();
    }

    public Player getPlayer() {
        return this.player;
    }

    public Level getLevel() {
        return this.level;
    }

    public float getRotation() {
        float f;
        if (this.player == null) {
            f = 0.0f;
        } else {
            Player player = this.player;
            f = P2.Z((Entity)((Object)player));
        }
        return f;
    }

    public BlockPos getClickedPos() {
        return this.hitResult.getBlockPos();
    }

    public ItemStack getItemInHand() {
        return this.itemStack;
    }

    public boolean isSecondaryUseActive() {
        return this.player != null && this.player.isSecondaryUseActive();
    }

    public Vec3 getClickLocation() {
        return this.hitResult.getLocation();
    }

    public InteractionHand getHand() {
        return this.hand;
    }

    public Direction getHorizontalDirection() {
        return this.player == null ? Direction.NORTH : this.player.getDirection();
    }

    public Direction getClickedFace() {
        return this.hitResult.getDirection();
    }

    public final BlockHitResult getHitResult() {
        return this.hitResult;
    }
}
