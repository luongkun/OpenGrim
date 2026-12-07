/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/LF
 * Role           : sealed base for integer-valued widgets
 * Confidence     : medium-high
 *
 * Permits LP (integer slider) and Lu (icon index).
 */

package a;

public abstract sealed class LF
extends HQ
permits LP, Lu {

    LF(yT scene) {
        super(scene);
    }

    /** Current integer value. */
    public abstract int w();
}
