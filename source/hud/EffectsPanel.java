/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/Ue
 * Component      : TimerPanel
 * Widget id      : 1009
 * Display label  : Effects
 * Enabled        : true
 * Superclass     : a/UI (HUD widget base)
 *
 * Potion/effect timer panel.  Active effects come from the local player.  An
 * effect that is about to expire (or is already in its grace period) is shown
 * as an alert row instead of a countdown.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 *
 * Unrecovered: the alert threshold and the gradient colour tables for the
 * expiry chat message were decoded at runtime and are not recoverable
 * offline; they are represented by named constants/helper stubs below.
 */

package a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public class EffectsPanel
extends UI<c6> {

    /** Remaining ticks below which an effect is shown as an alert. */
    private static final int ALERT_TICKS = 200;

    /** Per-widget model refresh helper. */
    private final OD A;

    /** "Alert" toggle: announce expiring effects in chat. */
    private final AQ c;

    /** "Hide Original" toggle: hide the vanilla effect icons. */
    private final AQ j;

    /** Last rendered effect name per potion type. */
    private final Map<CN2, String> L;

    public EffectsPanel() {
        super(1009, De.w, "TimerPanel", (uj, n) -> new c6(uj, n, "Effects", "Status", true));

        this.A = new OD(this, true);
        this.c = new AQ(this, "Alert").A(false);
        this.j = new AQ(this, "Hide Original").A(true);
        this.L = new HashMap<CN2, String>();
    }

    /** The panel always renders (it draws its own empty state). */
    @Override
    protected boolean A() {
        return true;
    }

    @Override
    protected void c(c6 c62, @Nullable z1 z12, boolean bl) {
        this.A.Q(c62);

        if (z12 == null) {
            this.L.clear();
            c62.V(List.of(), bl);
            return;
        }

        List<FG> rows = new ArrayList<FG>();
        Map<CN2, String> current = new HashMap<CN2, String>();

        for (rE effect : z12.W()) {
            String name = ia.N().Y().P(effect.f()).U();
            if (name.isBlank()) {
                continue;   // unknown/disabled effect
            }

            // Potion amplifiers are rendered as a trailing " II", " III", ...
            String label = effect.G() > 0 ? name + " " + (effect.G() + 1) : name;

            boolean alert = effect.o() || effect.C() >= ALERT_TICKS;
            int seconds = alert ? 0 : (int)((float)effect.C() / aD.T());

            rows.add(FG.M(effect.f().O().toString(), label, seconds, alert));
            current.put(effect.f(), label);
        }

        // Announce effects that disappeared since the previous frame.
        if (this.c.f()) {
            for (Map.Entry<CN2, String> entry : this.L.entrySet()) {
                if (current.containsKey(entry.getKey())) {
                    continue;
                }
                if (ia.N().Y().w(entry.getKey()) == zt.g) {
                    continue;
                }
                announceExpiry(entry.getValue());
            }
        }

        this.L.clear();
        this.L.putAll(current);

        c62.V(rows, bl);
    }

    /**
     * Prints the "effect expired" chat line.
     *
     * <p>The original built a gradient-coloured string through {@code sm.J}
     * with two colour tables decoded at runtime.  Only the call shape is
     * documented here; the colours are not recoverable offline.</p>
     */
    private static void announceExpiry(String effectName) {
        // sm.J(<gradient prefix> + effectName + <gradient suffix>, <fallback>)
    }

    /**
     * Whether the widget should render: enabled, has a model, vanilla icons
     * are still shown, and the HUD is not in a screen that hides it.
     */
    public boolean a() {
        return this.p() && this.b() != null && this.j.f() && v();
    }
}
