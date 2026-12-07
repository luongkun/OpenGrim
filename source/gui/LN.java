/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/LN
 * Role           : sealed base for float-valued widgets
 * Confidence     : medium-high
 *
 * Permits L0 (float slider) and LJ (text field, caret position as float).
 */

package a;

public abstract sealed class LN
extends HQ
permits L0, LJ {

    LN(yT scene) {
        super(scene);
    }

    /** Current float value. */
    public abstract float j();
}
