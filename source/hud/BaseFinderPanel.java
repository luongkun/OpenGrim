/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/UK
 * Component      : BaseFinderPanel
 * Widget id      : 1019
 * Display label  : Base Finder
 * Enabled        : true
 * Superclass     : a/UI (HUD widget base)
 *
 * Base-finder list.  The panel shows the bases found by the base-finder
 * module, marks the nearest one and highlights bases that are in another
 * chunk.  Clicking a row creates a waypoint (or teleports, when a waypoint
 * already exists) to that base.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 */

package a;

import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;

public class BaseFinderPanel
extends UI<c_> {

    /** Row limit / page size used by the model. */
    private static final int w = 8;

    /** 100 ms refresh timer. */
    private final aZ t;

    /** Current rows. */
    private final List<M0> O;

    /** Last "animating" state, used by the model. */
    private boolean T;

    /** Global visibility flag exposed through {@link #f()}. */
    private static boolean v;

    /** Refresh interval in milliseconds. */
    private static final long i = 100L;

    public BaseFinderPanel() {
        super(1019, De.X, "BaseFinderPanel", (uj, n) -> new c_(uj, n, row -> G(row)));

        this.t = aZ.T();
        this.O = new ArrayList<M0>();
    }

    @Override
    protected void w(c_ c_2, @Nullable z1 z12, boolean bl) {
        if (!this.t.C(i)) {
            return;
        }
        this.t.W();

        U2 finder = _P.w().m(U2.class);

        if (z12 == null || !finder.L()) {
            c_2.C(List.of(), 0);
            c_2.f(false, bl);
            c_2.J();
            this.T = bl;
            return;
        }

        List<CFj> bases = finder.p();
        CFj nearest = finder.D();
        int dimension = _P.O().s();

        this.O.clear();

        for (CFj base : bases) {
            boolean isNearest = nearest != null && nearest.F() == base.F();
            boolean sameChunk = x(base.F(), _P.O().s()) == null;

            this.O.add(M0.g(base, z12.f(), z12.a(), isNearest, sameChunk));
        }

        c_2.C(this.O, bases.size());
        c_2.f(!this.O.isEmpty(), bl);
        c_2.J();

        this.T = bl;
    }

    /**
     * Row click handler: creates a waypoint at the base or teleports to it.
     */
    private static void G(M0 row) {
        wF waypoints = _P.O();
        Dp target = x(row.ot(), waypoints.s());

        if (target == null) {
            waypoints.K();
        } else {
            waypoints.p(target, t0.K().G());
        }

        announceWaypoint(target);
    }

    /**
     * Computes the waypoint position for a base chunk.
     *
     * <p>Chunk coordinates are expanded to block coordinates and offset by
     * 15 (the far corner of the chunk).  Returns {@code null} when the
     * position equals the player's current waypoint position.</p>
     */
    static @Nullable Dp x(long chunkSeed, Dp current) {
        Dp position = new Dp(
                (M.n(chunkSeed) << 4) + 15,
                (M.m(chunkSeed) << 4) + 15);

        return position.equals(current) ? null : position;
    }

    /**
     * Chat confirmation with the waypoint coordinates.
     *
     * <p>The original built a gradient-coloured message with the two decoded
     * coordinate values; only the shape is preserved here because the colour
     * tables are not recoverable offline.</p>
     */
    private static void announceWaypoint(@Nullable Dp position) {
        // sm.G(<gradient prefix>, <gradient body>)
    }

    public static void d(boolean bl) {
        v = bl;
    }

    public static boolean f() {
        return v;
    }

    public static boolean n() {
        return !f();
    }
}
