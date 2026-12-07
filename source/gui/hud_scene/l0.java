/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/l0
 * Role           : HUD element instance
 * Confidence     : medium-high
 *
 * One concrete HUD element inside an N3 group.  Extends lN (the low-level
 * layout element) and binds it to a model element, a renderer node (LH), the
 * group container (CFF) and the owning scene factory (Uj).
 *
 * Case-only neighbour: class a/L0 lives in gui/widgets/L0.java.  The two files
 * stay in separate directories because a case-insensitive filesystem cannot
 * hold L0.java and l0.java side by side.
 */

package a;

import java.util.Objects;

class l0
extends lN {

    /** Owning group. */
    private final N3<?> x;

    /** Element id. */
    private final long G;

    /** Layout binding. */
    private final WA W;

    /** Model element. */
    private final Object r;

    /** Render node. */
    private final I8 J;

    /** Position/animation state. */
    private long N;
    private double A;
    private double p;
    private double y;
    private boolean X;

    /** Renderer node. */
    private LH h;

    /** Widget factory of the element. */
    private Uj j;

    /** Element container. */
    private final CFF c;

    l0(R5 r5, N3 n3, long l, Uj uj, WA wA, WA wA2, long l2, Object object, I8 i8) {
        super(uj, wA2, null, n3.f2(), 1, null);
        this.X = true;
        this.c = new CFF();
        this.x = n3;
        this.G = l;
        this.W = wA;
        this.r = object;
        this.J = i8;
        this.j = uj;
    }

    /** Attaches the element to the scene. */
    void i(Object[] objectArray) {
        if (!this.x.f()) {
            this.W.a(0);
        }
        this.X = true;
    }

    /** Binds the model element and creates the renderer node. */
    void O(Object[] objectArray) {
        gM model = (gM)objectArray[1];

        this.h = new LH(this.W, model, 0, this.J, this.j, 0, this.W, this.c, this.r);
    }

    /** Detaches from the owning group. */
    void D(Object[] objectArray) {
        this.x.w(null);
    }
}
