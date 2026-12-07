/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/LZ
 * Role           : sealed base for generic value widgets
 * Confidence     : medium-high
 *
 * Permits L2 (value button), Lt (supplier label) and Lv (dropdown).
 */

package a;

public abstract sealed class LZ<T>
extends HQ
permits L2, Lt, Lv {

    LZ(yT scene) {
        super(scene);
    }

    /** Current value. */
    public abstract T V();
}
