/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/UC
 * Component      : InfoPill
 * Widget id      : 1003
 * Display label  : Coordinates
 * Enabled        : true
 * Superclass     : a/UV (info-pill base)
 *
 * Shows the local player's block coordinates and the cardinal direction he is
 * facing.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 */

package a;

public class CoordinatesInfoPill
extends UV {

    /** "XYZ" row. */
    private final rm Q;

    /** "Facing" row. */
    private final rm p;

    public CoordinatesInfoPill() {
        super(1003, De.O, false);

        this.Q = this.r("XYZ", "XYZ");
        this.p = this.r("Facing", "Facing");
    }

    @Override
    protected void T(z1 z12) {
        this.Q.W(Math.round(z12.v()) + " " + Math.round(z12.a()) + " " + Math.round(z12.I()));
        this.p.W(E.n(z12.a()));
    }
}
