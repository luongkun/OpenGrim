/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/II
 * Role           : UI scene root node / render-node container
 * Confidence     : high
 *
 * Extends OB and is the root of the low-level UI node tree used by HUD and
 * screens.  CuN creates one II and wraps it in cJ for the render pass.
 */

package a;

import org.jspecify.annotations.Nullable;

public class II
extends OB {

    /** Maximum node count. */
    public static final int Cc = 4096;

    /** Layout scale. */
    public static final float CP = 0.3f;

    /** Scene state. */
    private final Et CM;
    private final CFA C3;
    private KM CR;
    private long Cz;
    private boolean CU;
    private long Cr;
    private long[] CH;

    public II() {
        this.CM = new Et();
        this.C3 = new CFA();
        this.CR = new KM();
        this.Cr = 0L;
        this.CH = new long[16];
    }

    /** Layout engine. */
    public KM z() {
        return this.CR;
    }

    public void w(KM kM) {
        this.CR = kM;
    }

    /** Whether the tree is dirty. */
    public boolean B() {
        return this.CU;
    }

    public void G(boolean bl) {
        if (bl != this.CU) {
            this.CU = bl;
            this.l(this);
        }
    }

    /** Sets the scene revision. */
    public void a(long l) {
        if (l < 0L) {
            throw new IllegalArgumentException("revision < 0");
        }
        this.Cr = l;
    }

    /** Inserts a node at the given index. */
    public void E(OB oB, int n) {
        this.m(oB, n);
    }

    /** Moves a node. */
    public void a(OB oB, float f) {
        this.n(oB, f);
    }

    public void D(OB oB, float f) {
        this.n(oB, f);
    }

    /** Sets visibility. */
    public void T(OB oB, boolean bl) {
        oB.v(bl);
    }

    public void k(OB oB, boolean bl) {
        oB.x(bl);
    }

    /** Layout pass. */
    public void Y() {
        this.I(0.0f, 0.0f, this.e(), this.G());
    }

    /** Adds a node. */
    public void L(OB oB, double d, double d2, double d3) {
        this.m(oB, (int)d);
    }

    public void N(OB oB, double d, double d2, double d3) {
        this.v(oB);
    }

    public void X(OB oB, boolean bl) {
        oB.v(bl);
    }

    public void f(TK tK) {
    }

    /** Hit test against the node tree. */
    public @Nullable OB Q(float x, float y) {
        return this.v(x, y) ? this : null;
    }

    /** Layout/draw traversal. */
    protected void I(float x, float y, float width, float height) {
        this.Y();
    }

    private void G(Object[] local1_1) {
    }

    private boolean v(Object[] objectArray) {
        return false;
    }

    private static void q(Object[] var0) {
    }

    private static void n(Object[] var0) {
    }

    private static long t(Object[] objectArray) {
        return 0L;
    }

    private static boolean i(Object[] objectArray) {
        return false;
    }

    /** Layout-node variant of {@code q(Object[])}; renamed to keep the two
     *  {@code q(Object[])} declarations from colliding. */
    private ln qLayout(Object[] local1_1) {
        return null;
    }

    private @Nullable ln Q(Object[] objectArray) {
        return null;
    }
}