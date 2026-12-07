/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/gF
 * Role           : GUI host / render context manager
 * Confidence     : high
 *
 * Owns the renderer (Tz p), text backend (TO Z), input service (E6 f), the
 * active draw context (U_ j), window (cg a) and pointer state (Po q).  Screens
 * register frame listeners (NS) and per-frame runnables here; the host calls
 * {@link #T()} once per frame.
 */

package a;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

public class gF {

    /** Renderer backend. */
    private final Tz p;

    /** Text backend. */
    private final TO Z;

    /** Input backend. */
    private final E6 f;

    /** Current draw context. */
    private @Nullable U_ j;

    /** Current window. */
    private @Nullable cg a;

    /** Pointer snapshot. */
    private @Nullable Po q;

    /** Per-frame runnables. */
    private final List<Runnable> J = new ArrayList<Runnable>();

    /** Registered frame listeners. */
    private final List<NS> x = new ArrayList<NS>();

    public gF(Tz tz, TO tO, E6 e6) {
        this.p = Objects.requireNonNull(tz);
        this.Z = Objects.requireNonNull(tO);
        this.f = Objects.requireNonNull(e6);
    }

    public gF(tl tl2, TO tO, E6 e6) {
        this(new Tz(tl2), tO, e6);
    }

    /** Advances the host clock and runs the frame callbacks. */
    public void L(long l) {
        this.T();
    }

    /** Registers a frame listener. */
    public void S(NS nS) {
        this.x.add(nS);
    }

    /** Removes a frame listener. */
    public void f(BV bV) {
        this.x.removeIf(listener -> listener.k() == bV);
    }

    /** Registered listeners. */
    public List<NS> U() {
        return this.x;
    }

    /** Schedules a runnable for the next frame. */
    public void Z(Runnable runnable) {
        this.J.add(runnable);
    }

    /** Enables/disables the host. */
    public void k(boolean bl) {
        for (Runnable runnable : this.J) {
            runnable.run();
        }
        this.J.clear();
    }

    /** Current renderer. */
    public A1 K() {
        return this.p.k();
    }

    /** Current draw context. */
    public cg S() {
        return (cg)this.a;
    }

    /** Pointer snapshot. */
    public Po a() {
        return this.q;
    }

    /** Per-frame tick. */
    public void T() {
        for (NS listener : this.x) {
            listener.T();
        }
    }

    /** Input/render host. */
    public U_ h() {
        return this.j;
    }

    private static /* synthetic */ boolean lambda$unhosted$0(int n, BV bV, byte by, int n2, NS nS) {
        return false;
    }

    public static void w(String[] stringArray) {
        // static table hook
    }

    public static String[] M() {
        return null;
    }
}
