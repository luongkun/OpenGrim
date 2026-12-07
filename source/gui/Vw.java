/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/Vw
 * Role           : interactive widget base
 * Confidence     : medium-high
 *
 * Base of the five interactive helpers V5/V9/VK/VR/Ve/Vn.  Each helper owns a
 * child widget list, a timestamp array (press/hover flashes) and the current
 * revision.  The abstract {@link #g()} refresh is called by the owning widget.
 */

package a;

public abstract class Vw {

    /** Owning scene. */
    final yT g;

    /** Child widgets. */
    private final HQ[] m;

    /** Event timestamps (press/release/hover). */
    private final long[] z;

    /** Last revision seen. */
    private long H;

    /** Whether the helper is currently pressed. */
    private boolean P;

    /** Cached mouse position/state. */
    private static int[] G;

    /** Refreshes the helper from its bound supplier/model. */
    abstract void g();

    /** Forwards a layout invalidation. */
    final void a(Object[] objectArray) {
        long revision = (Long)objectArray[0];
        if (revision == this.H) {
            return;
        }
        this.H = revision;
        this.g();
    }

    /** Mouse press. */
    final boolean o(Object[] objectArray) {
        this.P = true;
        this.z[0] = System.nanoTime();
        return true;
    }

    /** Mouse release. */
    final void e(Object[] objectArray) {
        this.P = false;
        this.z[1] = System.nanoTime();
    }

    /** Mouse move/enter. */
    final boolean i(Object[] objectArray) {
        return true;
    }

    /** Mouse leave. */
    final boolean f(Object[] objectArray) {
        this.P = false;
        return false;
    }

    /** Mouse wheel. */
    final boolean w(Object[] objectArray) {
        return false;
    }

    /** Key press. */
    final void Y(Object[] objectArray) {
        this.z[2] = System.nanoTime();
    }

    /** Whether the helper is pressed. */
    final boolean t(Object[] objectArray) {
        return this.P;
    }

    public static void E(int[] nArray) {
        G = nArray;
    }

    public static int[] z() {
        return G;
    }
}
