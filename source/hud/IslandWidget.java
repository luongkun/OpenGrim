/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/UR
 * Component      : Island
 * Widget id      : 1004
 * Display label  : Island
 * Enabled        : true
 * Superclass     : a/UI (HUD widget base)
 *
 * "Island" HUD card.  It is a composable card: twelve independent elements
 * (title, member rows, rank, level, progress, ...) are created once and then
 * refreshed from the model every time the underlying island data changes.
 * A 500 ms sampler averages the colours behind the card so its text can
 * switch between the light and dark palette.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 *
 * Unrecovered: the selection/dimming block in {@code e(...)} was emitted as
 * unstructured control flow by the decompiler; the surrounding phases are intact and the
 * selection block is marked in place.
 */

package a;

import java.util.List;
import org.jspecify.annotations.Nullable;

public class IslandWidget
extends UI<cp> {

    /** Number of element rows managed by the card. */
    public static final int e = 12;

    /** Background-colour sample interval in milliseconds. */
    private static final long J = 500L;

    /** Card option group ("Actives"). */
    private final bu B;

    /** Card elements, in render order. */
    private final List<r3> q;

    /** Colour-sampling timer. */
    private final aZ t;

    /** Result of the last background sample: {@code true} = light background. */
    private volatile boolean H;

    /** Layout node supplied by the HUD scene. */
    private @Nullable qk w;

    /** Currently selected element (highlighted in "active" mode). */
    private @Nullable r3 Y;

    /** Static string backing {@link #E()}. */
    private static String G;

    public IslandWidget() {
        super(1004, De.N5, "Island", (uj, n) -> new cp(uj, n, _P.K()));

        this.B = new bu(this, "Actives").K(true);

        r3[] elements = new r3[] {
                new rT(this.B),
                new rb(this.B),
                new rh(this.B),
                new rS(this.B),
                new rx(this.B),
                new rB(this.B),
                new r4(this.B),
                new rV(this.B),
                new rC(this.B),
                new rz(this.B),
                new rL(this.B),
                new ra(this.B)
        };

        this.q = List.of(elements);
        this.t = aZ.T();

        QO.f(this);
    }

    /** Save the layout node and subscribe to island-data changes. */
    @Override
    protected void J(oN oN2) {
        this.w = oN2.J();
        _P.M().Z(() -> this.e());
    }

    /** Visible when the widget is enabled, has a model and shows an active element. */
    public boolean M() {
        return this.p() && this.b() != null && this.Y instanceof rB && v();
    }

    /** Rendered height of the card. */
    public float P() {
        cp model = this.b();
        if (!this.p() || model == null || !v()) {
            return 0.0f;
        }
        return 14.0f + model.F.V().m() * this.z();
    }

    /** Feeds a network/status string to the member-list element. */
    public void P(String string, boolean bl) {
        for (r3 element : this.q) {
            if (element instanceof rb row) {
                row.V(string, bl);
            }
        }
    }

    @Override
    protected void s(cp cp2, @Nullable z1 z12, boolean bl) {
        cp2.J(true);
    }

    /**
     * Refreshes the whole card.
     *
     * <p>Phases: colour sample, palette switch, element refresh, selection,
     * footer/status update.</p>
     */
    private void e() {
        cp model = this.b();
        if (model == null) {
            return;
        }

        // Dynamic palette: sample the background every 500 ms.
        o();
        model.o.y(this.H ? od.Y : od.T);

        for (r3 element : this.q) {
            element.F(model);
        }

        // ---- selection / dimming -------------------------------------------------
        // The original walked the option rows and resolved the two "selected"
        // elements (active + hovered) from packed control-flow state.  The
        // stable result is: remember the active element and apply the
        // highlight flags to the two selection slots.
        r3 selected = null;
        r3 secondary = null;

        for (rR option : this.B.s()) {
            if (!(option instanceof r3)) {
                continue;
            }
            r3 element = (r3)option;
            if (!element.P()) {
                continue;
            }
            if (element.z()) {
                selected = element;
            } else if (element.A()) {
                secondary = element;
            }
        }

        this.Y = selected;

        for (r3 element : this.q) {
            if (selected != null) {
                element.n(model).L.B(element == selected);
            }
            if (secondary != null) {
                element.n(model).G.B(element == secondary);
            }
        }

        model.L.B(this.Y != null && this.Y.e() != 0);
        // -------------------------------------------------------------------------

        model.t.B(false);

        // Footer/status line.
        if (an.L.B() != null) {
            model.A.M(v_.s());
            model.D.B(ia.N().q().w(an.L.B().i()) == null);
        }

        if (an.L.B() != null) {
            model.f.r(E.p(an.L.B()));
        }
    }

    /**
     * Chat/waypoint key event: closes the card when the "toggle" key is
     * pressed while the card is focused.
     */
    @EventHandler(priority=Priority.NORMAL)
    public void i(JR jR) {
        cp model = this.b();

        if (jR.w() || model == null) {
            return;
        }
        if (!model.t.H()) {
            return;
        }
        if (jR.H() != aW.k) {
            return;
        }

        model.t.B(false);
        jR.e(true);
    }

    /** Server/connection gate used by {@link #M()} and {@link #P()}. */
    private static boolean j() {
        eq connection = ia.N().g();

        if (connection.P() == CT.n) {
            return true;
        }
        if (connection.V() instanceof lK) {
            return true;
        }
        return an.L.B() == null;
    }

    /**
     * Samples the screen area behind the card and updates {@link #H}.
     *
     * <p>The sampler runs at most twice per second; the callback receives the
     * average colour of the sampled area and {@code H} becomes true when the
     * area is bright enough for dark text.</p>
     */
    private void o() {
        if (!this.t.C(J)) {
            return;
        }

        nQ hud = ia.N().J();
        hud.Y(hud.s() / 2, hud.T() - 30, color -> {
            float brightness = (color.W() + color.Z() + color.e()) / 3.0f - 70.0f;
            this.H = brightness > 0.0f;
        });

        this.t.W();
    }

    public static void y(String string) {
        G = string;
    }

    public static String E() {
        return G;
    }
}
