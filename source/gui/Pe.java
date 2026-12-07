/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/Pe
 * Role           : GUI draw/render event context
 * Confidence     : medium-high
 *
 * Passed into Uj/R5/UV constructors.  Bundles the render host (U_), the widget
 * factory (Uj) and the draw stack (vZ); {@link #v()} / {@link #G()} begin and
 * end the draw pass.
 */

package a;

import org.jspecify.annotations.Nullable;

public class Pe {

    /** Render host. */
    private final U_ i;

    /** Widget factory for the current pass. */
    private final Uj P;

    /** Draw stack. */
    private final vZ w;

    /** Whether a draw pass is active. */
    private boolean Q;

    Pe(U_ u_, Uj uj, vZ vZ2) {
        this.i = u_;
        this.P = uj;
        this.w = vZ2;
    }

    /** Widget factory. */
    public Uj e() {
        return this.P;
    }

    /** Draw stack. */
    public vZ E() {
        return this.w;
    }

    /** Begins the draw pass. */
    public void v() {
        if (!this.Q) {
            this.Q = true;
            this.w.k();
        }
    }

    /** Current render target. */
    public A1 e2() {
        return this.i.k();
    }

    /** Ends the draw pass. */
    public void G() {
        if (this.Q) {
            this.Q = false;
            this.w.r();
        }
    }

    /** Whether the pass is active. */
    public boolean r() {
        return this.Q;
    }

    public static void f(AY[] aYArray) {
        // static table hook of the obfuscated class
    }

    public static AY[] d() {
        return null;
    }
}
