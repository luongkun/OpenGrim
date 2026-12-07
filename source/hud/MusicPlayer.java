/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/Ub
 * Component      : MusicPlayer
 * Widget id      : 1010
 * Display label  : Music
 * Enabled        : true
 * Superclass     : a/UI (HUD widget base)
 *
 * Compact "now playing" card.  It exposes a colour-source selector
 * (Synced / Static) and mirrors the state of the client music player
 * ({@code _P.K()}) into the visual model.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 */

package a;

import org.jspecify.annotations.Nullable;

public class MusicPlayer
extends UI<cO> {

    /** "Bars Color Mode" option group. */
    private final bZ O;

    /** "Synced" mode row. */
    private final ri c;

    /** "Static" mode row (selected by default). */
    private final ri R;

    public MusicPlayer() {
        super(1010, De.NK, "MusicPlayer", (uj, n) -> new cO(uj, n, _P.K()));

        this.O = new bZ(this, "Bars Color Mode");
        this.c = new ri(this.O, "Synced");
        this.R = new ri(this.O, "Static").a();
    }

    @Override
    protected void O(cO cO2, @Nullable z1 z12, boolean bl) {
        Kb kb = cO2.V.V();

        // Mode rows.
        cO2.a.B(this.c.P());
        cO2.c.B(kb.B() != null);

        // Track metadata.
        cO2.W.B(kb.h());
        cO2.X.r(kb.C());

        // The card stays visible while music is playing or while the HUD is
        // still animating out (bl is the "was visible last frame" flag).
        cO2.J(kb.c() || bl);
    }
}
