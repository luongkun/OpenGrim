/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/LP
 * Role           : integer slider widget
 * Confidence     : high
 */

package a;

import java.util.function.IntSupplier;

public final class LP
extends LF {

    /** Interactive slider helper. */
    private final V5 a;

    /** Cached value. */
    private int k;

    LP(yT scene, IntSupplier value, HQ... children) {
        super(scene);
        this.a = new V9(this, scene, this, children, value);
    }

    @Override
    public int w() {
        return this.k;
    }

    void m(Object[] objectArray) {
        this.a.g();
    }

    Vw N() {
        return this.a;
    }
}
