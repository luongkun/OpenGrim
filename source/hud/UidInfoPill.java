/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/UB
 * Component      : InfoPill
 * Widget id      : 1001
 * Display label  : (none — first info pill)
 * Enabled        : true
 * Superclass     : a/UV (info-pill base)
 *
 * The first (unlabelled) info pill.  It renders the client name and the
 * player's UID, plus a player name row that can optionally be replaced by the
 * name supplied by the "Protect Name" / a.xx privacy module.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 */

package a;

public class UidInfoPill
extends UV {

    /** Fixed height of the pill (20 px), also used by the layout hook. */
    private static final float w = 20.0f;

    /** "Protect Name" toggle: use the privacy module's name instead of the real one. */
    private final AQ B;

    /** "Client Name" row. */
    private final rm E;

    /** "UID" row. */
    private final rm s;

    /** "Player" row. */
    private final rm N;

    public UidInfoPill() {
        super(1001, De.Nn, true);

        this.B = new AQ(this, "Protect Name").A(true);

        this.E = this.G("Client Name");
        this.s = this.r("UID", "UID");
        this.N = this.G("Player");

        this.N(true);              // the first pill is enabled by default
        this.s.u();                // UID row has no visible label prefix
        this.E.O("Grim Client");
        this.s.W(String.valueOf(Bm.C().mW()));
    }

    /** Request a 20x20 layout slot for the pill. */
    @Override
    protected void J(oN oN2) {
        oN2.J().Z(this.J(), 20.0f, 20.0f);
    }

    @Override
    protected void T(z1 z12) {
        xx xx2 = _P.w().m(xx.class);

        String name;
        if (this.B.f() && xx2.L() && xx2.Q().f() != null) {
            name = xx2.Q().f();
        } else {
            name = z12.K().u();
        }

        this.N.W(name);
    }
}
