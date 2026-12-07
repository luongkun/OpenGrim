/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/LE
 * Role           : toggle/checkbox widget
 * Confidence     : high
 *
 * Boolean-bound widget: the visible state is read from the supplied
 * BooleanSupplier and the click handling lives in the interactive helper
 * (Vn).
 */

package a;

import java.util.function.BooleanSupplier;

public final class LE
extends HG {

    /** Interactive helper (click/hover/flash). */
    private final V5 r;

    /** Cached checked state. */
    private boolean Y;

    LE(yT scene, BooleanSupplier value, HQ... children) {
        super(scene);
        this.r = new Vn(this, scene, this, children, value);
    }

    @Override
    public boolean H() {
        return this.Y;
    }

    /** Refreshes the cached state from the supplier. */
    void m(Object[] objectArray) {
        this.r.g();
    }

    /** The interactive helper backing this widget. */
    Vw r() {
        return this.r;
    }
}
