/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/R5
 * Role           : HUD scene/layout manager
 * Confidence     : high
 *
 * Holds the list of HUD groups (N3<?> V) and renders every element (l0) they
 * contain.  Created by CuN.o() with the draw context, registry and scene root.
 */

package a;

import java.util.List;

public class R5 {

    /** HUD registry. */
    private final CE4 v;

    /** Scene root. */
    private final II h;

    /** Widget factory. */
    private final Uj F;

    /** Element container. */
    private final CFF j;

    /** Layout scale/index. */
    private int r;

    /** HUD groups. */
    private final List<N3<?>> V;

    /** Per-group offsets. */
    private final double[] z;

    /** Whether the scene is laid out. */
    private boolean o;

    private R5(Pe pe, long l, CE4 cE4, II iI) {
        this.v = cE4;
        this.h = iI;
        this.F = pe.e();
        this.j = new CFF();
        this.V = new java.util.ArrayList<N3<?>>();
        this.z = new double[4];
    }

    /** Factory used by CuN. */
    public static R5 L(Pe pe, CE4 cE4, II iI) {
        return new R5(pe, 0L, cE4, iI);
    }

    /** Creates a HUD group bound to a model class. */
    public <M> N3<M> K(gM model, Class<M> type, jR renderer) {
        N3<M> group = new N3<M>(this, model, null, 0L, renderer);
        this.V.add(group);
        return group;
    }

    /** Renders all groups. */
    public void M(sl sl2, double d, double d2, double d3) {
        for (N3<?> group : this.V) {
            group.P();
        }
    }

    /** Advances layout animations. */
    public void K(float f) {
        for (N3<?> group : this.V) {
            group.o();
        }
    }

    /** Tick. */
    public void a() {
    }

    /** Layout pass. */
    public void s() {
        this.o = true;
    }

    /** Whether the scene is laid out. */
    public boolean L() {
        return this.o;
    }

    /** Number of HUD groups. */
    public int q() {
        return this.V.size();
    }

    private void L(Object[] objectArray) {
    }

    private void o(Object[] local1_1) {
    }

    public static void l(String[] stringArray) {
    }

    public static String[] J() {
        return null;
    }
}