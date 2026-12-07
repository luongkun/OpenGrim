/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/U4
 * Component      : InfoPill
 * Widget id      : 1002
 * Display label  : Player
 * Enabled        : true
 * Superclass     : a/UV (info-pill base)
 *
 * Two-row information pill showing the local player's frames-per-second and
 * blocks-per-second.  Both numbers are smoothed through a a/ZE animation
 * before they are written to the pill rows.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability: encrypted string tables, call-site tables, opaque
 * predicate branches and exception trampolines are gone.  Field names, method
 * names and surviving behaviour are preserved.
 */

package a;

public class PlayerInfoPill
extends UV {

    /** FPS row ("FPS" label, value overwritten every frame). */
    private final rm s;

    /** BPS row ("BPS" label, value overwritten every frame). */
    private final rm q;

    /** Animation source shared by both rows. */
    private final ZE d;

    /** Animated FPS value fed by {@code an.L.R()}. */
    private final Le v;

    /** Animated BPS value fed by {@code yt.R()}. */
    private final Le b;

    public PlayerInfoPill() {
        // InfoPill component, disabled by default (the player enables it in the HUD menu).
        super(1002, De.NM, false);

        this.s = this.r("FPS", "FPS");
        this.q = this.r("BPS", "BPS");
        this.d = new ZE();
        this.v = this.d.X(0.0f);
        this.b = this.d.X(0.0f);
    }

    /**
     * Per-frame model update.
     *
     * <p>{@code an.L.R()} is the client's current FPS counter and
     * {@code yt.R()} the current blocks-per-second counter.  Both are pushed
     * through the shared animation ({@code O} is the animation step defined by
     * the UV base) so the displayed numbers do not jitter.</p>
     */
    @Override
    protected void T(z1 z12) {
        this.v.s(an.L.R(), O);
        this.b.s(yt.R(), O);

        this.s.W(String.valueOf((int)this.v.D()));
        this.q.W(v_.c(this.b.D()));
    }
}
