/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/Un
 * Component      : TimerPanel
 * Widget id      : 1014
 * Display label  : Cooldowns
 * Enabled        : true
 * Superclass     : a/UI (HUD widget base)
 *
 * Lists the potion effects currently active on the player together with their
 * remaining duration.  The list is rebuilt every frame from the effect
 * collection reported by the local player.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 */

package a;

import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;

public class CooldownsPanel
extends UI<c6> {

    /**
     * Per-widget update helper (refreshes the model's cached state once per
     * frame).  Shared by several timer-style widgets.
     */
    private final OD v;

    public CooldownsPanel() {
        super(1014, De.g, "TimerPanel", (uj, n) -> new c6(uj, n, "Cooldowns", "", false));

        this.v = new OD(this, true);
    }

    @Override
    protected void e(c6 c62, @Nullable z1 z12, boolean bl) {
        this.v.Q(c62);

        List<FG> entries = z12 == null
                ? List.of()
                : w(z12);

        c62.V(entries, bl);
    }

    /**
     * Builds one row per active, registered potion effect.
     *
     * <p>The effect name comes from {@code CFi.Y}; effects that are not
     * registered in the client's effect registry ({@code ia.N().J().N(...)})
     * are skipped.  The remaining time is {@code CFi.v(effect) / 20} seconds
     * (20 ticks per second, {@code aD.T()} is the tick rate).</p>
     */
    private static List<FG> w(z1 z12) {
        List<w5> active = z12.F().b();
        ArrayList<FG> rows = new ArrayList<FG>(active.size());

        for (w5 effect : active) {
            CNH potion = CNH.k(effect.jN());

            if (!ia.N().J().N(potion)) {
                continue;
            }

            String name = CFi.Y(potion);
            if (name.isBlank()) {
                continue;
            }

            int seconds = (int)(CFi.v(potion) / aD.T());
            rows.add(FG.S(effect.jN().toString(), name, seconds));
        }

        return rows;
    }
}
