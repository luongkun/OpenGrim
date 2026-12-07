/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/N3
 * Role           : HUD group/container node
 * Confidence     : medium-high
 *
 * Generic group bound to a model (gM) and a renderer (jR).  Owns the list of
 * l0 elements, the layout/animation state and the visibility flags used by
 * R5.  N3 is the unit stored in R5's group list.
 */

package a;

import java.util.List;
import org.jspecify.annotations.Nullable;

public class N3<M> {

    /** Bound model. */
    private gM U;

    /** Model descriptor. */
    private final PC<?> w;

    /** Renderer. */
    private final jR B;

    /** Element list (draw order). */
    private final jU<l0> Q;

    /** Elements. */
    private final List<l0> b;

    /** Layout state. */
    private long P;
    private boolean D;
    private boolean z;
    private long d;
    private boolean a;
    private boolean q;
    private boolean L;
    private int T;

    private N3(R5 r5, gM gM2, PC pC, long l, jR jR2) {
        this.U = gM2;
        this.w = pC;
        this.B = jR2;
        this.Q = new jU<l0>();
        this.b = new java.util.ArrayList<l0>();
    }

    /** Replaces the model. */
    public void w(gM model) {
        this.U = model;
    }

    /** Finds the element for a node. */
    public @Nullable Jl Z(OB oB) {
        return null;
    }

    /** Finds the model for a node. */
    public @Nullable M H(@Nullable OB oB) {
        return null;
    }

    /** Whether the group is visible. */
    public boolean f() {
        return this.z;
    }

    /** Group index. */
    public int U() {
        return this.T;
    }

    public boolean v() {
        return this.D;
    }

    public void b(boolean bl) {
        this.D = bl;
    }

    public int f2() {
        return this.T;
    }

    public void J(int n) {
        this.T = n;
    }

    /** X offset. */
    public float L() {
        return (float)this.d;
    }

    public void S(float local1_1) {
        this.d = (long)local1_1;
    }

    /** Y offset. */
    public float i() {
        return (float)this.P;
    }

    public void y(float local1_1) {
        this.P = (long)local1_1;
    }

    public boolean F() {
        return this.a;
    }

    public void U(boolean bl) {
        this.a = bl;
    }

    public boolean V() {
        return this.q;
    }

    public void s(boolean bl) {
        this.q = bl;
    }

    public void M(@Nullable I6 i6) {
    }

    public boolean o2() {
        return this.L;
    }

    public void j(boolean n) {
        this.L = n;
    }

    public void Z(long l) {
        this.d = l;
    }

    public M V(long local1_1, double local3_2, double local5_3, double local7_4) {
        return null;
    }

    /** Per-frame animation update. */
    public void o() {
    }

    /** Renders the group. */
    public void P() {
        for (l0 element : this.b) {
            element.i();
        }
    }

    private l0 L(Object[] objectArray) {
        return null;
    }

    private void l(Object[] objectArray) {
    }

    private void v(Object[] local1_1) {
    }

    private void o(Object[] objectArray) {
    }

    private jR e(Object[] objectArray) {
        return this.B;
    }
}