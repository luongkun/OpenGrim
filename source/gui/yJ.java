/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/yJ
 * Role           : ClientMenu main screen (ClickGUI target by function)
 * Confidence     : high
 *
 * yJ is the client's main menu.  The shipped recovery trace opens it with
 * {@code Class.forName("a.yJ").getMethod("Y").invoke(null)} and calls it
 * "ClientMenu"; no literal ClickGUI string exists in the jar, so the ClickGUI
 * label is functional.
 *
 * Layout: fixed 978x708 design surface, a/ru body (categories/modules) and an
 * a/IF title node.  The actual drawing/scroll behaviour lives in native code
 * (all non-trivial methods below are native in the original class).
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver/obfuscation/reflection scaffolding has been removed;
 * field and method names are preserved.
 */

package a;

import org.jspecify.annotations.Nullable;

public class yJ
extends yN {

    /** Optional external title string (used by the launcher/overlay). */
    public static String e;

    /** Singleton holder. */
    private static o<yJ> m;

    /** Default GUI scale for the menu. */
    private static float n = 40.0f;

    /** Category/module body. */
    private final ru L;

    /** Title node ("ClientMenu"). */
    private final IF U;

    /** Whether the menu is closing. */
    private boolean v;

    public yJ(yg<ru> yg2) {
        super(yg2.EU(), yg2.sL(), yg2.v(), 978.0f, 708.0f);

        this.L = (ru)yg2.ae();
        this.U = yg2.kP();

        // The body notifies the screen when a module requests a close.
        this.L.f(() -> this.M(40L));
    }

    /** Opens the ClientMenu; returns whether it is now open. */
    public static native boolean Y();

    /** Category/module body. */
    public native ru s();

    /** Open animation (delegates to the base). */
    public native void T();

    /** Close animation (delegates to the base). */
    public native void Q();

    @Override
    public void k(_F _F2) {
        this.L.P();
        super.k(_F2);
    }

    @Override
    public void U() {
        super.U();
    }

    /** Forwards a key event to the body. */
    public native boolean c(TT key);

    /** Starts the close animation after a delay (milliseconds). */
    private native void M(long delay);

    /** Factory used by {@link #o(gF, Fv)}. */
    private static native @Nullable Il u(Object[] args);

    /** Creates the singleton menu for the given host/context. */
    public static native yJ o(gF host, Fv context);

    private static native /* synthetic */ ru lambda$made$0(long delay, int width, Pe context);

    private static native /* synthetic */ void lambda$removed$0(long delay);

    private static native /* synthetic */ yJ lambda$static$0(long unused);
}
