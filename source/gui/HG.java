/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/HG
 * Role           : sealed base for boolean-valued widgets
 * Confidence     : medium-high
 *
 * Permits HO (window/container, also boolean-visible) and LE (checkbox).
 */

package a;

public abstract sealed class HG
extends HQ
permits HO, LE {

    HG(yT scene) {
        super(scene);
    }

    /** Current boolean value (visibility for HO, checked state for LE). */
    public abstract boolean H();
}
