/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/HQ
 * Role           : base GUI layout widget
 * Confidence     : high
 *
 * Root of the 15-class widget hierarchy.  Stores the owning scene (yT H), a
 * revision counter, a dirty flag and the child list.  Concrete widgets are
 * sealed subclasses (HO, LA, LM, L2, Lv, LE, LP, LJ, L0, Lt, Lu, ...).
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names preserved.
 */

package a;

import java.util.ArrayList;
import java.util.List;

public abstract sealed class HQ
permits HG, LF, LN, LZ, LA, LM {

    /** Owning widget scene. */
    final yT H;

    /** Revision counter, bumped on every layout change. */
    long F;

    /** Dirty flag. */
    boolean I;

    /** Child widgets. */
    private final List<Vw> E = new ArrayList<Vw>(0);

    HQ(yT scene) {
        this.H = scene;
    }

    /** Current revision. */
    public long L() {
        return this.F;
    }

    /** Marks the widget dirty and bumps the revision. */
    void B() {
        if (!this.I) {
            this.I = true;
        }
        this.H.r(this);
    }

    /** Geometry hook (no-op in the base). */
    void m() {
    }

    /** Called when the widget is attached: bump revision and notify the scene. */
    void C() {
        ++this.F;
        this.H.r(this);
    }

    /** Called when the widget is detached (no-op in the base). */
    void I() {
    }

    void t(Vw child) {
        this.E.add(child);
    }

    void b(Vw child) {
        this.E.remove(child);
    }

    /** Bounds check used by sliders/lists. */
    static int I(int value, int max) {
        if (value < 0 || value >= max) {
            throw new IllegalArgumentException("index out of range: " + value);
        }
        return value;
    }

    int t() {
        return this.E.size();
    }

    /** Forwards a layout invalidation to every child. */
    void r(long revision) {
        for (int i = 0; i < this.E.size(); ++i) {
            this.E.get(i).a(revision);
        }
    }
}
