/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/UL
 * Component      : NoticeStack
 * Widget id      : 1011
 * Display label  : Notifications
 * Enabled        : true
 * Superclass     : a/UI (HUD widget base)
 *
 * Notification stack.  Notices are produced by the client notification
 * manager ({@code sm.f}) and expire after a short lifetime; the stack renders
 * them top-down or bottom-up depending on the alignment option.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 */

package a;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;

public class NoticeStack
extends UI<dE> {

    /** "HH:mm:ss" timestamp format used by notice rows. */
    private static final DateTimeFormatter N = DateTimeFormatter.ofPattern("HH:mm:ss");

    /** Notice lifetime in milliseconds. */
    private static final long q = 1000L;

    /** "Position" option group. */
    private final bZ u;

    /** "Left" alignment. */
    private final ri Z;

    /** "Center" alignment. */
    private final ri Q;

    /** "Right" alignment. */
    private final ri G;

    /** "Alignment" option group. */
    private final bZ D;

    /** "Top" stacking. */
    private final ri k;

    /** "Bottom" stacking. */
    private final ri L;

    /** "Colored" toggle: use accent colours for the notice text. */
    private final AQ W;

    /** Live notice rows. */
    private final List<bY> r;

    /** Lifetime/refresh timer. */
    private final aZ w;

    /** Current animation/visibility state. */
    private sn c;

    public NoticeStack() {
        super(1011, De.f, "NoticeStack", dE::new);

        this.u = new bZ(this, "Position").u(1);
        this.Z = new ri(this.u, "Left");
        this.Q = new ri(this.u, "Center");
        this.G = new ri(this.u, "Right");

        this.D = new bZ(this, "Alignment").u(0);
        this.k = new ri(this.D, "Top");
        this.L = new ri(this.D, "Bottom");

        this.W = new AQ(this, "Colored").A(false);

        this.r = new ArrayList<bY>();
        this.w = aZ.I();
        this.c = sn.Z;
        this.N(true);
    }

    /** The stack keeps its model alive to allow the close animation. */
    @Override
    protected boolean A() {
        return true;
    }

    @Override
    protected void w(dE dE2, @Nullable z1 z12, boolean bl) {
        // Panel is rendered from the left unless "Right" or "Center" is set.
        float align = this.Z.P() ? 0.0f : (this.G.P() ? 1.0f : 0.5f);
        float order = this.G.P() ? 0.0f : 1.0f;
        dE2.c(align, order);

        boolean hidden = this.k.P();
        dE2.u.B(hidden);
        dE2.X.B(this.Z.P());
        dE2.K.B(this.G.P());

        this.r.clear();

        // Collect the notice manager's active notices.
        for (Im notice : sm.f) {
            notice.p();
            if (notice.w().C(notice.P())) {
                continue;
            }
            this.r.add(this.b(notice, notice.p(), notice.r(), notice.c(), notice.U()));
        }

        // Drop expired notices.
        sm.f.removeIf(notice -> O(notice));

        // Refresh the animation state and the timer.
        this.c = this.c.T();
        this.w.W();

        dE2.A.c(hidden ? this.r : this.r.reversed(), bY::w4);
        dE2.J(true);
    }

    /**
     * Builds one visual notice row.
     *
     * @param notice  source notice (may be {@code null} for synthetic rows)
     * @param title   headline text
     * @param body    body text
     * @param time    creation time
     * @param state   animation state the notice was created in
     */
    private bY b(@Nullable Im notice, N9 title, N9 body, LocalTime time, sn state) {
        pD colors = this.W.f() ? state.A() : _P.y().c();
        od palette = colors instanceof od ? (od)colors : od.T;

        return new bY(notice, title, body, time.format(N), state.y(), palette.k(0.8f));
    }

    /** Expiry predicate: removes notices whose lifetime has elapsed. */
    private static boolean O(Im notice) {
        if (!notice.z()) {
            return false;
        }
        notice.o();
        return true;
    }
}
