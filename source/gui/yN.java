/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/yN
 * Role           : internal client screen base (lifecycle, input, render root)
 * Confidence     : high (superclass of yJ, yF, yM, yP, y0, yu; Q8 delegates to it)
 *
 * yN is the client-side replacement for Minecraft's Screen.  It owns
 *
 *   - the render root (BV R) and its scene graph (cJ),
 *   - the layout rectangle (eX B) used by the widget tree,
 *   - the HUD host (nQ E) and screen-level animation (ZE o / vb C),
 *   - the optional window (HO d) and modal (O x) layers,
 *   - the open/close state machine (int g; >= 0 means closing).
 *
 * Q8 adapts the vanilla Screen callbacks onto this class; subclasses only
 * build their content and override the handful of hooks they need.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver/obfuscation/reflection scaffolding has been removed; field
 * and method names are preserved.
 */

package a;

import org.jspecify.annotations.Nullable;

public class yN
implements lK {

    /** Default layout scale. */
    public static final float O = 40.0f;

    /** Screen animation curve (built in the stripped static initializer). */
    private static final vQ q = null;

    /** Host/render context. */
    private final gF V;

    /** Render root of this screen. */
    private final BV R;

    /** Layout/animation state. */
    private final ZZ D;

    /** HUD host. */
    private final nQ E;

    /** Scene container. */
    private final vG i;

    /** Layout rectangle. */
    private final eX B;

    /** Draw context captured at construction (may be null). */
    private final @Nullable Pe s;

    /** Current draw context. */
    private @Nullable Pe G;

    /** Window layer created by {@link #K(HO, O)}. */
    private @Nullable HO d;

    /** Modal/overlay layer created by {@link #K(HO, O)}. */
    private @Nullable O x;

    /** Close delay counter; negative means "not closing". */
    private int g;

    /** Screen open/close animation source. */
    private final ZE o;

    /** Animated open factor. */
    private final vb C;

    /** Render-pass name used by the host. */
    private static final String c = "gui";

    public yN(gF gF2, cJ cJ2, float f, float f2) {
        this(gF2, null, cJ2, f, f2);
    }

    public yN(gF gF2, @Nullable Pe pe, cJ cJ2, float f, float f2) {
        this.D = new ZZ();
        this.E = ia.N().J();
        this.i = new vG(this.E);
        this.g = -1;
        this.o = new ZE();
        this.C = new vb(this.o.s(0.0f));

        this.V = gF2;
        this.s = pe;

        this.R = pe == null ? new BV(gF2.a()) : new BV(gF2.a(), pe);
        this.R.o(Q.R, cJ2);
        this.R.B().L(new R());

        this.B = new eX(f, f2);
    }

    public ZZ A() {
        return this.D;
    }

    /** Attaches the optional window and modal layers. */
    public yN K(HO hO, O o) {
        this.d = hO;
        this.x = o;
        return this;
    }

    /** Whether the screen is in its closing animation. */
    public boolean t() {
        return this.g >= 0;
    }

    /** Starts the open animation. */
    public void T() {
        this.C.p(this.a());
        this.g = -1;
        if (this.d != null) {
            this.d.B(true);
        }
    }

    /** Closes the screen through the screen service. */
    public void P1() {
        _P.N().h();
        this.A1();
    }

    /** Starts the close animation (or closes immediately when no window exists). */
    public void A1() {
        if (this.d != null) {
            this.I(new Object[0]);
        }
        if (this.g < 0) {
            this.g = 40;
            if (this.d != null) {
                this.d.B(false);
            }
        }
    }

    public BV K() {
        return this.R;
    }

    /** Called from Q8.init(). */
    public void R() {
        if (this.s == null && this.G == null) {
            this.G = this.V.h().e(ka.k);
        }
        if (this.s == null && this.G != null && this.G.r()) {
            this.R.Y(this.G);
        }

        this.i.s(true);
        this.V.S(new NS(c, this.R, this::L));
    }

    /** Called from Q8.removed(). */
    public void Q() {
        long now = System.nanoTime();

        this.g = -1;

        if (this.d != null) {
            this.d.B(false);
        }

        this.i.s(false);
        this.R.B().T(null, now);
        this.R.B().f(now);

        if (this.G != null) {
            this.G.G();
        }

        this.V.f(this.R);
    }

    /** Main render entry, called from Q8.extractRenderState(). */
    public void k(_F _F2) {
        this.D.h(this.E.z(), this.E.o(), this.E.s(), this.E.T(), this.L());
        this.R.J(this.D.U(), this.D.Q());
        this.i.b(this.R, this.D);
        this.V.S().T(_F2, this.R, this.q());

        if (this.g >= 0) {
            ++this.g;

            if (this.x != null && !this.x.L()) {
                this.g = 40;
                this.I(new Object[0]);
            }
        }
    }

    /** Key press. */
    public boolean c(TT tT) {
        fS key = tT.oc();

        if (this.t()) {
            return true;
        }
        if (key == fS.NONE || key.i()) {
            return false;
        }
        return this.R.B().Z(key, tT.Po(), false, System.nanoTime());
    }

    /** Key release. */
    public boolean m(TT tT) {
        fS key = tT.oc();

        if (key == fS.NONE || key.i()) {
            return false;
        }
        if (this.t()) {
            return true;
        }
        return this.R.B().f(key, tT.Po(), System.nanoTime());
    }

    /** Mouse press. */
    public boolean v(QM qM) {
        fS button = T(qM);

        if (this.t()) {
            return true;
        }
        if (!button.i()) {
            return false;
        }
        return this.R.B().P(button, (float)qM.ET(), (float)qM.EF(), System.nanoTime());
    }

    /** Mouse release. */
    public boolean A(QM qM) {
        fS button = T(qM);

        if (!button.i()) {
            return false;
        }
        if (this.t()) {
            return true;
        }
        return this.R.B().F(button, (float)qM.ET(), (float)qM.EF(), System.nanoTime());
    }

    /** Mouse move. */
    public boolean X(QM qM) {
        return this.R.B().a((float)qM.ET(), (float)qM.EF(), System.nanoTime());
    }

    /** Mouse wheel. */
    public boolean J(QM qM) {
        if (this.t()) {
            return true;
        }
        return this.R.B().I(0.0f, (float)(-qM.Es()) * O,
                (float)qM.ET(), (float)qM.EF(), System.nanoTime());
    }

    /** Character typed. */
    public boolean o(int n) {
        if (!Character.isValidCodePoint(n)) {
            return false;
        }
        if (this.t()) {
            return true;
        }
        return this.R.B().w(n, System.nanoTime());
    }

    /** IME pre-edit update. */
    public boolean G(@Nullable Wj wj) {
        if (this.t()) {
            return true;
        }
        return this.R.B().T(wj, System.nanoTime());
    }

    /** Whether something is hovered/focused in the scene. */
    public boolean F() {
        CJ2 node = this.R.m().g();

        return node != null
                && node == node.Q().a()
                && node.Q() instanceof I_;
    }

    /** Resolves the mouse button carried by a QM event. */
    private static fS T(Object[] objectArray) {
        return T((QM)objectArray[1]);
    }

    private static fS T(QM qM) {
        aW button = qM.dU();
        return button == null ? fS.NONE : fS.O(button.w());
    }

    protected eX r() {
        return this.B;
    }

    /** Subclass hook, called after init. */
    public void U() {
    }

    /** Subclass hook, unused by the base. */
    public boolean Q(QM qM) {
        return false;
    }

    /**
     * Animated GUI scale: the screen's layout rectangle fitted to the current
     * window, clamped to a minimum of 0.25 and blended through the open/close
     * animation.
     */
    public double L() {
        double base = this.C.D(this.a(), (t)q);

        eX rect = this.r();
        if (rect == null || rect.R <= 0.0f || rect.b <= 0.0f) {
            return base;
        }

        nW window = G6.L();
        double fit = Math.min(window.sY() / rect.R, window.s8() / rect.b);

        if (!Double.isFinite(fit)) {
            return base;
        }
        return wK.o(fit, 0.25, base);
    }

    protected LB q() {
        return LB.g;
    }

    public C0B y() {
        return G6.f(this.L());
    }

    public nW P() {
        return G6.z(this.E.s(), this.E.T(), this.L());
    }

    /** Height of the GUI layout in pixels. */
    protected int E() {
        MO renderer = _P.L();
        return renderer == null ? 70 : renderer.J();
    }

    /**
     * Refreshes the cached state of every bound key (called once when the
     * screen opens).
     */
    protected void m() {
        if (this.F()) {
            for (fS key : yt.j) {
                ia.N().z().l(key, Wh.U(ia.N().z().s(key)));
            }
        }
    }

    private float a(Object[] objectArray) {
        return (float)this.E() / 100.0f;
    }

    /** Closes this screen via the screen service. */
    private void I(Object[] objectArray) {
        ia.N().g().V(this);
    }
}
