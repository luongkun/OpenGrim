/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/L2
 * Role           : generic value button / cycle widget
 * Confidence     : high
 */

package a;

import java.util.Objects;

public final class L2<T>
extends LZ<T> {

    /** Current value. */
    private T d;

    L2(yT scene, T value) {
        super(scene);
        this.d = value;
    }

    @Override
    public T V() {
        return this.d;
    }

    /** Sets the value and notifies the scene when it changed. */
    public void y(T t) {
        if (Objects.equals(t, this.d)) {
            return;
        }
        this.d = t;
        this.H.r(this);
    }
}
