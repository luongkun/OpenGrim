/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/LJ
 * Role           : text input field widget
 * Confidence     : high
 *
 * The float value is the caret position; the text itself comes from the
 * bound EQ source.
 */

package a;

public final class LJ
extends LN {

    /** Interactive text-field helper. */
    private final V5 l;

    /** Caret position (0..1). */
    private float a;

    LJ(yT scene, EQ text, HQ... children) {
        super(scene);
        this.l = new Ve(this, scene, this, children, text);
    }

    @Override
    public float j() {
        return this.a;
    }

    void m(Object[] objectArray) {
        this.l.g();
    }

    Vw Z() {
        return this.l;
    }
}
