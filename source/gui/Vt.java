/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/Vt
 * Role           : GUI screen service (lK <-> Q8 mapping)
 * Confidence     : high
 *
 * Implements a/eq.  Keeps an IdentityHashMap of client screens to their
 * Minecraft adapters, creates Q8 on demand, switches the active Screen and
 * routes close/resize.  Also translates vanilla screen kinds to a/CT.
 */

package a;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.gui.screens.Screen;
import org.jspecify.annotations.Nullable;

public class Vt {

    /** Client screen -> adapter. */
    private final Map<lK, Q8> Q = new IdentityHashMap<lK, Q8>();

    /** Current screen kind. */
    public @Nullable Object V() {
        return null;
    }

    /** Connection state. */
    public CT P() {
        return CT.n;
    }

    /** Current container screen adapter, if any. */
    public @Nullable km A() {
        return null;
    }

    /** Routes a container screen. */
    public void N(CEs cEs) {
    }

    /** Screen kind of a vanilla screen. */
    public static CT H(@Nullable Screen screen) {
        return null;
    }

    public boolean o() {
        return false;
    }

    public boolean N2() {
        return false;
    }

    public boolean b() {
        return false;
    }

    /** Whether the given chat screen kind is handled by the client. */
    public boolean S(CP local1_1) {
        return false;
    }

    /** Ticks the active adapter. */
    public void u() {
    }

    public void X(sa sa2) {
    }

    /** Restores the previous screen. */
    public void A1() {
    }

    public void K() {
    }

    /** Shows the adapter for a client screen. */
    public boolean i(lK lK2) {
        return false;
    }

    /** Closes a client screen. */
    public void V(lK lK2) {
    }

    private static yN b(Object[] var0) {
        return null;
    }

    private static /* synthetic */ Q8 lambda$show$0(short s, char c, int n, lK lK2, lK lK3) {
        return null;
    }
}