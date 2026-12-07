/*
 * Grim Client 5.0 - Hook/Mixin source (recovered)
 *
 * Original class : net.minecraft.client.player.ClientInput
 * Original path  : recovery-bundle/hooks/net/minecraft/client/player/ClientInput.java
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

package net.minecraft.client.player;

import a.BJ;
import a.JO;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;

public class ClientInput {
    public Input keyPresses = Input.EMPTY;
    public Vec2 moveVector = Vec2.ZERO;

    public void tick() {
    }

    public void makeJump() {
        this.keyPresses = new Input(this.keyPresses.forward(), this.keyPresses.backward(), this.keyPresses.left(), this.keyPresses.right(), true, this.keyPresses.shift(), this.keyPresses.sprint());
    }

    public boolean hasForwardImpulse() {
        boolean bl = this.moveVector.y > 1.0E-5f;
        JO jO = new JO(BJ.r, false);
        jO.R();
        return jO.O() ? Math.abs(this.moveVector.x) > 1.0E-5f || Math.abs(this.moveVector.y) > 1.0E-5f : bl;
    }

    public Vec2 getMoveVector() {
        return this.moveVector;
    }
}
