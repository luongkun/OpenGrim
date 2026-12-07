/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/J0
 * Role           : screen render task
 * Confidence     : high
 *
 * Small Runnable that captures the active Q8 adapter and its draw arguments
 * and replays them on the render thread.  a/LiGui schedules one per frame.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.
 */

package a;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;

record J0(Q8 UF, GuiGraphicsExtractor aH, int oj, int of, DeltaTracker jQ)
implements Runnable {

    @Override
    public void run() {
        this.UF.extractRenderState(this.aH, this.oj, this.of,
                this.jQ.getGameTimeDeltaPartialTick(true));
    }
}
