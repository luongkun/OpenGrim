/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/L0
 * Role           : float slider widget
 * Confidence     : high
 *
 * Uppercase L0 is the float slider (subclass of LN).  It lives in
 * gui/widgets/ because Windows cannot hold L0.java and l0.java (the HUD
 * element) at the same path.
 */

package a;

public final class L0
extends LN {

    /** Current value. */
    private float A;

    L0(yT scene, float value) {
        super(scene);
        this.A = value;
    }

    @Override
    public float j() {
        return this.A;
    }

    /** Sets the value and notifies the scene when it changed. */
    public void T(float f) {
        if (f == this.A) {
            return;
        }

        this.A = f;
        this.H.r(this);
    }
}
