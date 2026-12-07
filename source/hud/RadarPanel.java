/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/UT
 * Component      : RadarPanel
 * Widget id      : 1020
 * Display label  : Radar
 * Enabled        : true
 * Superclass     : a/UI (HUD widget base)
 *
 * Circular radar.  Three independent marker layers are drawn on top of each
 * other:
 *
 *   - base-finder hits      (toggle G, "Base Finder")
 *   - waypoints             (toggle i, "Waypoints", fed by _P.M())
 *   - nearby players        (toggle I, "Players", fed by the entity list)
 *
 * The marker cache (a/ze) is keyed by entity/waypoint id and reuses marker
 * instances between frames.  The radar only updates its content every 50 ms
 * unless the range/zoom animation is still running.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 *
 * Unrecovered: {@code B(...)} (base-finder marker layer) failed to decompile;
 * only its signature and call site survive.
 */

package a;

import java.util.List;
import org.jspecify.annotations.Nullable;

public class RadarPanel
extends UI<dN> {

    /** Number of marker layers handled by the renderer. */
    private static final int B = 3;

    /** "Range" slider (1..256 blocks, default 16, suffix " blocks"). */
    private final bN p;

    /** "Show" option group. */
    private final bu J;

    /** "Base Finder" layer toggle. */
    private final rR G;

    /** "Waypoints" layer toggle. */
    private final rR i;

    /** "Players" layer toggle. */
    private final rR I;

    /** 50 ms update gate. */
    private final aZ H;

    /** Marker cache (entity/waypoint id -> marker instance). */
    private final ze j;

    /** Zoom/range animation. */
    private final sb W;

    /** Update interval in milliseconds. */
    private static final long r = 50L;

    public RadarPanel() {
        super(1020, De.Na, "RadarPanel", dN::new);

        this.p = new bN(this, "Range").N(1.0).j(16.0).B(256.0).F(64.0).P(" blocks").P(() -> false);
        this.J = new bu(this, "Show");
        this.G = new rR(this.J, "Base Finder").O();
        this.i = new rR(this.J, "Waypoints").O();
        this.I = new rR(this.J, "Players").O();

        this.H = aZ.T();
        this.j = new ze();
        this.W = new sb();
    }

    @Override
    protected void e(dN dN2, @Nullable z1 z12, boolean bl) {
        CEs local = an.L.j();

        if (z12 == null || local == null) {
            dN2.J(false);
            this.j.d();
            dN2.l(List.of());
            return;
        }

        dN2.J(true);

        int range = dN2.x();
        if (range != 0) {
            this.p.F(sb.A(this.p.O(), range));
        }

        double zoom = this.W.s(this.p.O(), aZ.P());

        // Rotate the radar with the player's yaw (+180 so north is down).
        dN2.X.T(Z(z12.a()));

        // Throttle to 20 Hz; while the zoom animation runs the frame is
        // processed immediately.
        if (!this.H.r(r) && !this.W.l()) {
            return;
        }

        double scale = 74.0 / zoom;

        if (this.G.P()) {
            B(z12, scale);
        }
        if (this.i.P()) {
            z(z12, scale);
        }
        if (this.I.P()) {
            d(local, z12, scale);
        }

        dN2.l(this.j.r());
    }

    /** Normalises a yaw angle for the radar rotation. */
    static float Z(float yaw) {
        return wK.Y(yaw + 180.0f);
    }

    /**
     * Base-finder marker layer.
     *
     * <p>The original body failed to decompile; this layer still receives the
     * same inputs (player and world scale).</p>
     */
    private void B(z1 z12, double scale) {
        // Unrecovered body: the decompiler could not structure this method.
    }

    /**
     * Waypoint layer: one marker per waypoint in {@code _P.M().u()}.
     */
    private void z(z1 z12, double scale) {
        RD waypoints = _P.M();
        if (waypoints == null) {
            return;
        }

        for (E0 waypoint : waypoints.u()) {
            mz position = waypoint.O();
            if (position == null) {
                continue;
            }
            if (!waypoint.H()) {
                continue;
            }
            if (!waypoint.W()) {
                continue;
            }

            this.j.b(waypoint)
                    .C(2, "Waypoint", waypoint.J(),
                            position.l - z12.v(),
                            position.T - z12.I(),
                            scale);
        }
    }

    /**
     * Player layer: one marker per player entity in {@code entity.d()}.
     */
    private void d(CE2 world, z1 z12, double scale) {
        for (CEs player : world.d()) {
            int state = player.P() == z12.P() || _P.l().V(player) ? 1 : 0;

            im marker = this.j.w(player.P());
            marker.G(player.K().u());
            marker.C(state, "Player", player.H(),
                    player.v() - z12.v(),
                    player.I() - z12.I(),
                    scale);
        }
    }
}
