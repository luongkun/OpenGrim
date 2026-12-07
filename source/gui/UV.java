/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/UV
 * Role           : HUD info-pill base
 * Confidence     : high
 *
 * Base class of the four InfoPill widgets (a/UB, a/U4, a/UC, a/US).  It owns
 * the pill container (bu D), the row list (List<sc> G) and the row factory
 * {@link #r(N9, String)} / {@link #G(N9)}.  Subclasses only implement
 * {@link #T(z1)} to fill the rows from the current player/world state.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names preserved.
 */

package a;

import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;

public abstract class UV
extends UI<d0> {

    /** Pill container (rows + background). */
    protected final bu D;

    /** Rows rendered on the current frame. */
    private final List<sc> G;

    /** Row index counter used to assign stable row positions. */
    private int W;

    protected UV(int n2, De de, boolean bl) {
        super(n2, de, "", (uj, n) -> new d0(uj, n,
                bl ? "" : de.name().toLowerCase().replace('_', ' ')));

        this.D = new bu(this, "Pill").C(1).K(true);
        this.G = new ArrayList<sc>();
    }

    /** Creates a static (non-animated) row. */
    protected rm G(N9 n9) {
        return this.r(n9, "");
    }

    /** Creates a row with a label and an initial value. */
    protected rm r(N9 n9, String string) {
        return new rm(this.D, n9, string, this.W++);
    }

    /** Fills all rows from the current game state. */
    protected abstract void T(z1 var1);

    @Override
    protected void v(d0 d02, @Nullable z1 z12, boolean bl) {
        if (z12 != null) {
            this.T(z12);
        }

        this.G.clear();

        for (rR rR2 : this.D.s()) {
            if (!rR2.P() || !(rR2 instanceof rm)) {
                continue;
            }

            rm row = (rm)rR2;

            boolean visible = d02.F.H() || this.G.isEmpty();
            this.G.add(new sc(row.c(), row.s(), row.c(), visible));
        }

        d02.p.N(this.G, sc::db);
        d02.J(true);
    }

    public static void o(AY[] aYArray) {
        // static table used by the obfuscated class
    }

    public static AY[] k() {
        return null;
    }
}
