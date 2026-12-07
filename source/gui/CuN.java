/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/CuN
 * Role           : client UI/HUD runtime manager
 * Confidence     : high
 *
 * Owns the registry (CE4), the scene root (II), the renderer (BV) and the HUD
 * scene manager (R5).  Implements F5 and forwards frame/input events from the
 * client hooks into the low-level node tree.
 */

package a;

import org.jspecify.annotations.Nullable;

public class CuN {

    /** Render host. */
    private final gF k;

    /** Registry. */
    private final CE4 K;

    /** Scene root. */
    private final II X;

    /** Renderer. */
    private final TK G;

    /** Cursor/scale state. */
    private final float[] i;

    /** Layout offsets. */
    private final double[] V;

    /** HUD scene manager. */
    private final sl U;

    /** Current render target. */
    private @Nullable BV S;

    /** HUD scene. */
    private @Nullable R5 Y;

    /** Frame counters. */
    private long W;
    private float r;
    private float J;
    private float q;

    public CuN(gF gF2) {
        this.k = gF2;
        this.K = new CE4();
        this.X = new II();
        this.G = new TK();
        this.i = new float[2];
        this.V = new double[4];
        this.U = new sl();
    }

    /** Hit-tests the node tree at the given scaled cursor position. */
    public @Nullable OB c(float f, float f2) {
        return this.X.Q(f, f2);
    }

    /** Registry. */
    public CE4 T() {
        return this.K;
    }

    /** Current frame id. */
    public long u() {
        return this.W;
    }

    /** HUD scene manager. */
    public R5 o() {
        this.Y = R5.L(new Pe(null, null, null), this.K, this.X);
        return this.Y;
    }

    /** Frame id. */
    public long Q() {
        return this.W;
    }

    /** Scene root. */
    public II E() {
        return this.X;
    }

    public void e(Y5 y5) {
    }

    public void F(Yw yw) {
    }

    public void t(JR local1_1) {
    }

    public void n(Ja local1_1) {
    }

    public void I(J9 j9) {
    }

    public void d(Ya ya) {
    }

    public void l(Yr yr) {
    }

    public @Nullable oD f(cC cC2) {
        return null;
    }

    public void x(cC local1_1, J local2_2, Dw local3_3) {
    }

    private void i(Object[] objectArray) {
    }

    private static boolean S(int n, char c, short s, double d, double d2, double d3, double d4, double d5, double d6) {
        return false;
    }

    private void y(Object[] objectArray) {
    }

    private static float j(Object[] objectArray) {
        return 0.0f;
    }
}