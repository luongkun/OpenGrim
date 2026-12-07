/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/o
 * Role           : screen open/close holder
 * Confidence     : high
 *
 * Owns a lazily created client screen (Supplier<yN>) and remembers the current
 * instance.  yJ exposes its singleton through a static o<yJ>.  The static
 * boolean is the global "a client screen is open" flag used by the HUD.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names are preserved.
 */

package a;

import java.util.function.Supplier;
import org.jspecify.annotations.Nullable;

public class o<T extends yN> {

    /** Factory for the held screen. */
    private final Supplier<T> k;

    /** Cached screen instance. */
    private @Nullable T V;

    /** Global "client screen open" flag. */
    private static boolean q;

    public o(Supplier<T> supplier) {
        this.k = supplier;
    }

    /** Returns the screen, creating it on first use. */
    public T V() {
        if (this.V == null) {
            this.V = this.k.get();
        }
        return this.V;
    }

    /** Returns the screen only when it is the active screen. */
    public @Nullable T E() {
        T screen = this.V();
        return ia.N().g().i(screen) ? screen : null;
    }

    /** Opens the screen. */
    public void B() {
        this.V().P();
    }

    public static void O(boolean bl) {
        q = bl;
    }

    public static boolean N() {
        return q;
    }

    public static boolean w() {
        return !q;
    }
}
