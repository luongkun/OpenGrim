/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/UI
 * Role           : HUD widget base
 * Confidence     : high
 *
 * Base class of all 21 HUD widgets.  It owns the widget id, component type,
 * display name, enabled/visible flags, the layout rectangle cache, the size
 * setting (bN V) and the view-model factory (ym<P>).  Subclasses implement
 * {@link #g(Object, z1, boolean)} to fill their model each frame; the scene
 * drives {@link #t(Object[])} (create) and {@link #p(Object[])} (render) via
 * the low-level node tree.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver/obfuscation scaffolding has been removed; names preserved.
 */

package a;

import org.jspecify.annotations.Nullable;

public abstract class UI<P extends cm>
extends xr
implements Zt {

    /** Size setting (width/height/scale), shared with the HUD editor. */
    protected final bN V;

    /** Stable widget id (1001..1021 for the shipped widgets). */
    private final int U;

    /** Cached layout rectangle for the widget id. */
    private int @Nullable [] g;

    /** Component type (enum used for labels/defaults). */
    private final De o;

    /** Display name. */
    private final String K;

    /** View-model factory. */
    private final ym<P> x;

    /** Enabled flag (user toggle). */
    private boolean n;

    /** Enabled flag observed on the previous frame (drives exit animations). */
    private boolean l;

    /** Current view model. */
    private @Nullable P h;

    protected UI(int n, De de, String string, ym<P> ym2) {
        this.V = new bN(this, "Size")
                .N(1.0)
                .j(50.0)
                .B(200.0)
                .F(100.0)
                .P("%");

        this.U = n;
        this.o = de;
        this.K = string;
        this.x = ym2;
    }

    /** Widget id. */
    public int J() {
        return this.U;
    }

    /** Layout rectangle for this widget (cached). */
    public int[] I() {
        if (this.g == null) {
            this.g = mf.E(this.U);
        }
        return this.g;
    }

    /** Component type. */
    public De u() {
        return this.o;
    }

    /** Whether the widget is enabled. */
    public boolean p() {
        return this.n;
    }

    public void N(boolean bl) {
        this.n = bl;
    }

    /** Scale factor from the size setting. */
    public float z() {
        return this.V.O() / 100.0f;
    }

    /** Whether the HUD is currently in a state that allows widgets. */
    protected static boolean v() {
        return !ia.N().J().G();
    }

    /** Current model (may be null before the first frame). */
    protected final @Nullable P b() {
        return this.h;
    }

    /** Lifecycle hook, called when the widget is loaded. */
    public void X() {
    }

    /** Display name. */
    public String O() {
        return this.K;
    }

    /** Creates the view model through the registered factory. */
    public P c(Uj uj) {
        return (P)this.x.t(uj, this.U);
    }

    /** Called after the model has been created; subclasses may register nodes. */
    protected void J(oN oN2) {
    }

    /** Per-frame model update. */
    protected abstract void g(P var1, @Nullable z1 var2, boolean var3);

    /** Whether the widget should stay alive while disabled. */
    protected boolean A() {
        return false;
    }

    /** Scene create hook. */
    final void t(Object[] objectArray) {
        oN node = (oN)objectArray[0];
        P model = this.c(node.q().e().M());

        _P.U().t(node.q(), this.K, node.J(), model);
        this.h = model;

        this.J(node);
    }

    /** Scene render hook. */
    final void p(Object @Nullable [] objectArray) {
        P model = this.h;
        if (model == null) {
            return;
        }

        model.d(this.n, this.z());

        if (!this.n && !this.l && !this.A()) {
            return;
        }

        this.g(model, (z1)objectArray[0], (Boolean)objectArray[1]);
        this.l = this.n;
    }

    public static void q(String[] stringArray) {
        // kept for parity with the obfuscated class (static string table)
    }

    public static String[] a() {
        return null;
    }
}
