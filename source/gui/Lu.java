/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/Lu
 * Role           : icon widget (integer icon index)
 * Confidence     : medium-high
 */

package a;

public final class Lu
extends LF {

    /** Icon index. */
    private int s;

    Lu(yT scene, int icon) {
        super(scene);
        this.s = icon;
    }

    @Override
    public int w() {
        return this.s;
    }

    /** Sets the icon index and notifies the scene when it changed. */
    public void r(int n) {
        if (n == this.s) {
            return;
        }
        this.s = n;
        this.H.r(this);
    }
}
