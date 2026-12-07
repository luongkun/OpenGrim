/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/Um
 * Component      : TargetPill
 * Widget id      : 1018
 * Display label  : Locked Target
 * Enabled        : true
 * Superclass     : a/UI (HUD widget base)
 *
 * Small pill that mirrors the target currently locked by the combat module.
 * When the combat manager has no locked target and the widget is being
 * previewed, the local player is shown instead.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 */

package a;

import org.jspecify.annotations.Nullable;

public class LockedTargetPill
extends UI<dF> {

    public LockedTargetPill() {
        super(1018, De.S, "TargetPill", dF::new);
    }

    /**
     * Startup hook: warms the text/render helper with the widget's private
     * character table.
     *
     * <p>The original built a ~100-entry table from the encrypted string table
     * and passed it to {@code sm.e(...)}.  The table values are not
     * recoverable offline, so the call is documented but not reproduced.</p>
     */
    @Override
    public void X() {
        // sm.e(<private glyph table>) — table contents unrecovered.
    }

    @Override
    protected void q(dF dF2, @Nullable z1 z12, boolean bl) {
        hD combat = _P.w().m(hD.class);

        CEs target = combat.L() ? combat.z() : null;
        if (target == null && bl) {
            target = z12;
        }

        if (target == null) {
            dF2.J(false);
            return;
        }

        String name = target.K().u();

        // "Name" and "Display" rows.  The display row is filtered through the
        // privacy module when the target is the local player.
        dF2.V.M(name);
        dF2.z.M(target == z12 ? _P.w().m(xx.class).o(name) : name);

        dF2.J(true);
    }
}
