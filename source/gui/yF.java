/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/yF
 * Role           : Auto Market module screen
 * Confidence     : high
 *
 * Opened by the Auto Market module (a/ur, module id 26) through {@code yF::O}.
 * 1132x542 design surface; the a/PA body provides profiles/rules/import.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files).  resolver scaffolding has
 * been removed; names preserved.  Non-trivial bodies are native in the
 * original class (logic lives in native-core).
 */

package a;

import org.jspecify.annotations.Nullable;

public class yF
extends yN {

    /** Launcher/overlay title string. */
    public static String Z;

    /** Singleton holder. */
    private static o<yF> T;

    /** Auto-market content. */
    private final PA N;

    public yF(yg<PA> yg2) {
        super(yg2.EU(), yg2.sL(), yg2.v(), 1132.0f, 542.0f);

        this.N = (PA)yg2.ae();
        this.N.bindScreen(this);
    }

    /** Opens the screen. */
    public static native void O();

    /** Opens the screen for a specific profile/rule context. */
    public static native void O(@Nullable CF0 var0);

    /** Opens/refreshes the content. */
    public native void T();

    @Override
    public void k(_F _F2) {
        this.N.refresh();
        super.k(_F2);
    }

    @Override
    public void U() {
        super.U();
    }

    public native void Q();

    /** Creates the screen for the host/context. */
    public static native yF H(gF host, Fv context);

    private static native /* synthetic */ PA lambda$made$0(long var0, Pe var2);

    private static native /* synthetic */ yF lambda$static$0(long var0);
}
