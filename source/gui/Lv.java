/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/Lv
 * Role           : dropdown widget
 * Confidence     : high
 *
 * A value widget whose visible control is a button (VR l).  Selecting an
 * option updates the button label and fires the widget scene refresh.
 */

package a;

import java.util.Objects;

public final class Lv<T>
extends LZ<T> {

    /** Trigger button. */
    private final VR l;

    /** Current value. */
    private T Y;

    Lv(yT scene, VR trigger, T value) {
        super(scene);
        this.l = trigger;
        this.Y = Objects.requireNonNull(value);
    }

    @Override
    public T V() {
        return this.Y;
    }

    /** Selects a new value and refreshes the trigger. */
    public void L(T t) {
        Objects.requireNonNull(t);

        this.H.s(this.l);
        this.Y = t;
        this.H.r(this);
    }

    /** Refreshes the option list/trigger state. */
    void t(Object[] objectArray) {
        this.l.k();
    }
}
