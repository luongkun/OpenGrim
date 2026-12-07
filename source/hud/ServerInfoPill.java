/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/US
 * Component      : InfoPill
 * Widget id      : 1007
 * Display label  : Server
 * Enabled        : true
 * Superclass     : a/UV (info-pill base)
 *
 * Server information pill: the address of the server the client is currently
 * connected to and the server's estimated ticks-per-second.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 */

package a;

public class ServerInfoPill
extends UV {

    /** Address row; its text is supplied by {@code Qo.O()} (current server address). */
    private final rm Q;

    /** TPS row. */
    private final rm w;

    public ServerInfoPill() {
        super(1007, De.C, false);

        this.Q = this.G("Address");
        this.w = this.r("TPS", "TPS");
    }

    @Override
    protected void T(z1 z12) {
        this.Q.W(Qo.O());
        this.w.W(v_.c(_P.W().Z()));
    }
}
