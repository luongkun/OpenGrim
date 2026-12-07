/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/LA
 * Role           : text label widget
 * Confidence     : high
 *
 * Case-only neighbour: class a/La lives in hooks/a/La.java.  The two classes
 * stay in separate directories (gui/ and hooks/a/) because a case-insensitive
 * filesystem cannot hold LA.java and La.java side by side.
 *
 * Holds a mutable CharSequence and a measured glyph-width array used for
 * wrapping/ellipsis.  the decompiler could not structure {@code M(CharSequence)} (text
 * setter) and {@code m(Object[])} (measurement); both are documented in place.
 */

package a;

import java.util.Arrays;

public final class LA
extends HQ {

    /** Visible text. */
    private final CharSequence f;

    /** Glyph widths of the current text (one entry per character). */
    private int[] J;

    /** Measured width in pixels. */
    private int o;

    LA(yT scene, CharSequence text, int maxWidth) {
        super(scene);
        this.f = text;
        this.J = new int[text.length()];
        this.o = 0;
        this.M(text);
    }

    /** Current text. */
    public CharSequence F() {
        return this.f;
    }

    /** Measured width. */
    public int Z() {
        return this.o;
    }

    /** Number of measured characters. */
    public int L() {
        return this.J.length;
    }

    /**
     * Replaces the text and re-measures it.
     *
     * <p>The decompiler failed to structure the original body; the observable effect is
     * that {@code f} is replaced through the mutable CP5 view and the glyph
     * array is resized/re-measured.</p>
     */
    public void M(CharSequence text) {
        // Unrecovered: re-measure glyphs into J and update o.
    }

    /**
     * Ensures the glyph array can hold {@code n} characters, then re-measures.
     */
    public void W(int n) {
        if (n > this.J.length) {
            this.s(n);
        }
    }

    private void s(Object[] objectArray) {
        int newLength = (Integer)objectArray[0];
        int[] resized = Arrays.copyOf(this.J, Math.max(newLength, 0));
        Arrays.fill(this.J, 0);
        this.J = resized;
    }

    /** Measurement helper (the decompiler could not decompile). */
    private boolean m(Object[] local1_1) {
        return false;
    }
}