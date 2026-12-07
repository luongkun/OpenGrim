/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/Lt
 * Role           : supplier-driven label/value widget
 * Confidence     : medium-high
 */

package a;

import java.util.function.Supplier;

public final class Lt<T>
extends LZ<T> {

    /** Interactive helper. */
    private final V5 p;

    /** Last value reported by the supplier. */
    private T f;

    Lt(yT scene, Supplier<T> supplier, HQ... children) {
        super(scene);
        this.p = new VK(this, scene, this, children, supplier);
    }

    @Override
    public T V() {
        return this.f;
    }

    void m(Object[] objectArray) {
        this.p.g();
    }

    Vw X() {
        return this.p;
    }
}
