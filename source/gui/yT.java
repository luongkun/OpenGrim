/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/yT
 * Role           : GUI widget tree root / scene
 * Confidence     : high
 *
 * Owns the widget factory (Uj y()), the widget/floating-window lists and the
 * per-frame update.  Created on the render thread; Uj instances are bound to
 * it.
 */

package a;

import java.util.List;
import org.jspecify.annotations.Nullable;

public class yT {

    /** Scene state/registry. */
    private final rG N;

    /** Root factories. */
    private final List<Uj> u;

    /** Root widgets. */
    private final List<HQ> l;

    /** Input state. */
    private final iV S;

    /** Interactive helpers. */
    private final List<V5> z;

    /** Tooltip providers. */
    private final List<pF> b;

    /** Frame/revision counters. */
    private long t;
    private long O;
    private long w;

    /** Whether the scene is dirty. */
    private boolean Q;

    /** Hovered button. */
    private @Nullable VR M;

    /** Whether a modal is open. */
    private boolean y;

    public yT(Thread thread) {
        this.N = new rG();
        this.u = new java.util.ArrayList<Uj>();
        this.l = new java.util.ArrayList<HQ>();
        this.S = new iV();
        this.z = new java.util.ArrayList<V5>();
        this.b = new java.util.ArrayList<pF>();
    }

    /** Creates the root widget factory. */
    public Uj y() {
        Uj factory = new Uj(this, null);
        this.u.add(factory);
        return factory;
    }

    /** Per-frame update. */
    public void U() {
        ++this.w;
        for (Uj factory : this.u) {
            factory.y();
        }
    }

    /** Marks the scene dirty. */
    public void K() {
        this.Q = true;
    }

    /** Whether the scene needs a repaint. */
    public boolean d() {
        return this.Q;
    }

    /** Notifies the scene that a widget changed. */
    void r(HQ widget) {
        this.K();
    }

    /** Notifies the scene that a helper changed. */
    void s(Vw helper) {
        this.K();
    }

    public static void O(int[] nArray) {
        // static table hook
    }

    public static int[] z() {
        return null;
    }
}
