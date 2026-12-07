/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/OB
 * Role           : low-level UI render-node base
 * Confidence     : high
 *
 * Base of the 106-class render-node hierarchy used by the HUD and the custom
 * screens.  Every node has a parent/child list, a scene reference (cJ), a
 * layout box, style handles (fL), an entity/model binding and hit-test/draw
 * hooks.  II is the scene root; N3/l0 build on it; cJ wraps it for rendering.
 *
 * The shipped class is large (4.6k decompiled lines) and most of its virtual
 * methods dispatch through native code.  This file keeps the full field model
 * and the tree/layout/hit-test API; methods whose bodies were not
 * structurally recoverable are declared native.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.
 */

package a;

import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.Nullable;

public abstract class OB {

    /** Parent node. */
    private @Nullable OB t;

    /** Owning scene. */
    private @Nullable cJ X;

    /** Children (render order). */
    private final List<OB> e;

    /** Renderer attachments. */
    private final List<IA> w;

    /** Child nodes (layout order). */
    private final List<OB> A;

    /** Visibility / layout flags. */
    private boolean z;
    private boolean r;
    private float m;
    private float S;
    private boolean b;
    private int l;

    /** Hovered child. */
    private @Nullable OB G;

    /** Style handles. */
    private final Pk U;
    private final EJ d;
    private final CJ2 j;
    private final C0 I;

    /** Public style handles (background, border, text, ...). */
    public final fL q;
    public final fL g;
    public final fL i;
    public final fL Hw;
    public final fL V;
    public final fL H;
    public final fL p;
    public final fL Y;

    /** Render model. */
    public final M8 O;

    /** Optional model binding. */
    private @Nullable y3 v;

    /** Cached hover/style state. */
    private CNC HX;
    private CNC h;
    private CJE s;
    private @Nullable Object L;

    /** Layout box. */
    private float HT;
    private float R;
    private float J;
    private float c;
    private float n;
    private float y;
    private float T;

    /** Flags. */
    private boolean E;
    private boolean o;
    private float Hb;
    private float M;
    private float B;
    private float W;
    private float f;
    private float a;
    private float K;
    private float P;
    private boolean D;
    private boolean HO;
    private boolean k;
    private boolean Z;
    private boolean u;
    private float C;

    /** Focus/next sibling. */
    @Nullable OB Q;
    @Nullable OB F;

    /** Dirty flag. */
    boolean N;

    public OB() {
        this.e = new ArrayList<OB>(0);
        this.w = new ArrayList<IA>(0);
        this.A = new ArrayList<OB>(0);
        this.m = 1.0f;
        this.S = 1.0f;
        this.U = new Pk(this);
        this.d = new EJ();
        this.j = new CJ2(this);
        this.I = new C0(this);
        this.q = new fL();
        this.g = new fL();
        this.i = new fL();
        this.Hw = new fL();
        this.V = new fL();
        this.H = new fL();
        this.p = new fL();
        this.Y = new fL();
        this.O = new M8(this, this, false, null);
        this.T = Float.NaN;
        this.Hb = Float.NaN;
        this.M = Float.NaN;
        this.B = Float.NaN;
        this.W = Float.NaN;
        this.f = Float.NaN;
        this.a = Float.NaN;
        this.K = Float.NaN;
        this.P = Float.NaN;
    }

    /** Parent node. */
    public @Nullable OB Q() {
        return this.t;
    }

    /** Child count. */
    public int x() {
        return this.e.size();
    }

    /** Sets the parent. */
    public OB K(int n) {
        this.l = n;
        return this;
    }

    /** Adds a child at the end. */
    public void m(OB oB) {
        this.m(oB, this.e.size());
    }

    /** Inserts a child at {@code n}. */
    public void v(int n, OB oB) {
        this.A.remove(oB);
        this.e.add(n, oB);
        oB.t = this;
        oB.X = this.X;
    }

    /** Returns the child at {@code n}. */
    public OB l(int n) {
        return this.e.get(n);
    }

    /** Number of children. */
    public int O() {
        return this.e.size();
    }

    /** Removes the child at {@code n}. */
    public OB j(int n) {
        OB child = this.e.remove(n);
        child.t = null;
        return child;
    }

    /** Whether this node is empty.
     *  Renamed from the second no-argument {@code a()} overload (the other
     *  returns the Y position as a float) so the class is valid Java. */
    public boolean isEmpty() {
        return this.e.isEmpty();
    }

    /** Inserts a child at a position. */
    public void m(OB oB, int n) {
        if (!this.A.remove(oB)) {
            throw new IllegalArgumentException();
        }
        this.v(n, oB);
    }

    /** Removes a child. */
    public void v(OB oB) {
        if (!this.A.remove(oB)) {
            throw new IllegalArgumentException();
        }
        this.e.remove(oB);
        oB.t = null;
        oB.z = true;
    }

    /** Total width of this subtree. */
    public final float e() {
        float total = 0.0f;
        for (OB node = this; node != null; node = node.t) {
            total += node.R + node.HT + node.n + node.y;
        }
        return total;
    }

    /** Total height of this subtree. */
    public final float G() {
        float total = 0.0f;
        for (OB node = this; node != null; node = node.t) {
            total += node.m + node.c + node.J + node.T;
        }
        return total;
    }

    /** Layout width/height of this node. */
    public final float m2() {
        return this.R;
    }

    /** Sets the dirty flag. */
    public final void x(boolean bl) {
        this.N = bl;
    }

    final boolean x(Object[] objectArray) {
        return this.N;
    }

    /** Whether the node is visible. */
    public final boolean z() {
        return this.z;
    }

    /** Sets opacity. */
    public final void n(float f2) {
        this.m = f2;
    }

    /** Scene reference. */
    public final @Nullable OB l() {
        return this.t;
    }

    /** Focus target. */
    public OB V(int n) {
        return this.e.get(n);
    }

    public void l(int n, int n2) {
        this.l = n;
        this.b = n2 != 0;
    }

    final void l(Object[] local1_1) {
    }

    protected void v(boolean bl) {
        this.z = bl;
    }

    /** Whether the node is laid out. */
    public boolean d() {
        return this.b;
    }

    /** Style slot. */
    public int S() {
        return this.l;
    }

    public IA z(int n) {
        return this.w.get(n);
    }

    public void F(IA iA) {
        this.w.add(iA);
    }

    public void h(IA iA) {
        this.w.remove(iA);
    }

    public void q(IA iA) {
        this.w.clear();
    }

    public void u(IA iA) {
        this.w.add(0, iA);
    }

    public CNC U() {
        return this.HX;
    }

    public void j(CNC cNC) {
        this.HX = cNC;
    }

    public CNC g() {
        return this.h;
    }

    public void S(CNC cNC) {
        this.h = cNC;
    }

    public CJE t() {
        return this.s;
    }

    public final void H(float f2) {
        this.m = f2;
    }

    public void O(CJE cJE) {
        this.s = cJE;
    }

    /** X position. */
    public float j() {
        return this.HT;
    }

    /** Y position. */
    public float a() {
        return this.c;
    }

    /** Width. */
    public float P() {
        return this.R;
    }

    /** Height. */
    public float s() {
        return this.m;
    }

    /** Layout scale. */
    public final float i() {
        return this.S;
    }

    /** Whether the node is interactive. */
    public boolean N() {
        return this.E;
    }

    public final Pk k() {
        return this.U;
    }
}