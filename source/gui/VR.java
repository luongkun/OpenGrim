/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/VR
 * Role           : button widget
 * Confidence     : high
 */

package a;

public class VR
extends Vw {

    /** Widget factory that created this button. */
    private final Uj B;

    /** Click action. */
    private final Runnable O;

    /** Style id. */
    private final long r;

    VR(yT scene, Uj factory, Runnable action, HQ[] children, long style) {
        super(scene, children);
        this.B = factory;
        this.O = action;
        this.r = style;
    }

    /** Clicks the button. */
    public void k() {
        if (!this.t()) {
            return;
        }
        this.O.run();
        this.B.a(this);
    }

    /** Whether the button is enabled/hovered. */
    public boolean t() {
        return true;
    }

    long o(Object[] objectArray) {
        return this.r;
    }

    /** Hover/geometry update. */
    void I(Object[] local1_1) {
        // Unrecovered: updates the hover/press animation timestamps.
    }
}