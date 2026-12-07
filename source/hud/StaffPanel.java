/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/Ux
 * Component      : StaffPanel
 * Widget id      : 1015
 * Display label  : Staff List
 * Enabled        : true
 * Superclass     : a/UI (HUD widget base)
 *
 * Staff/player list.  The widget rescans the tab list at most once every
 * 300 ms, de-duplicates entries by name, sorts them and hands the result to
 * the panel model.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 */

package a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.jspecify.annotations.Nullable;

public class StaffPanel
extends UI<cf> {

    /** Sort order for staff rows (by display name). */
    private static final Comparator<jK> p = Comparator.comparing(jK::nS);

    /** Per-widget model refresh helper. */
    private final OD P;

    /** 300 ms rescan timer. */
    private final aZ s;

    /** Current staff rows. */
    private final List<jK> X;

    /** Names already seen in this scan (de-duplication). */
    private final Set<String> N;

    /** Rescan interval in milliseconds. */
    private static final long e = 300L;

    public StaffPanel() {
        super(1015, De.d, "StaffPanel", cf::new);

        this.P = new OD(this, true);
        this.s = aZ.T();
        this.X = new ArrayList<jK>();
        this.N = new HashSet<String>();
    }

    @Override
    protected void f(cf cf2, @Nullable z1 z12, boolean bl) {
        this.P.Q(cf2);

        if (this.s.C(e)) {
            List<jK> players = z12 == null
                    ? List.of()
                    : nD.O(z12);

            C(cf2, players);
            this.s.W();
        }

        cf2.f(!this.X.isEmpty(), bl);
    }

    /**
     * Rebuilds {@link #X} from {@code players}, ignoring duplicate names.
     *
     * <p>Names are collected in {@link #N}; only the first occurrence of a
     * name is kept.  The result is sorted with {@link #p} and written to the
     * model's name list.</p>
     */
    void C(cf cf2, List<jK> players) {
        this.X.clear();
        this.N.clear();

        for (jK player : players) {
            if (this.N.add(player.nS())) {
                this.X.add(player);
            }
        }

        this.X.sort(p);
        cf2.R.c(this.X, jK::nS);
    }
}
