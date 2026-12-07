/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/HO
 * Role           : GUI window/layer container
 * Confidence     : medium-high
 *
 * A boolean-valued container used as a window, popup or page.  Visibility is
 * animated by the scene; {@link #B(boolean)} is the setter used everywhere in
 * the ClientMenu body.
 */

package a;

public final class HO
extends HG {

    /** Visible state. */
    private boolean T;

    HO(yT scene, boolean visible) {
        super(scene);
        this.T = visible;
    }

    @Override
    public boolean H() {
        return this.T;
    }

    /** Sets visibility and notifies the scene. */
    public void B(boolean bl) {
        if (bl == this.T) {
            return;
        }
        this.T = bl;
        this.H.r(this);
    }
}
