/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/yM
 * Role           : Swing Animations module screen
 * Confidence     : high
 *
 * Opened by the Swing Animations module (a/UP, module id 94) through
 * {@code yM::N}.  1184x516 design surface; the a/C0a body holds the animation
 * settings and import/confirm actions.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files).  resolver scaffolding has
 * been removed; names preserved.  The original {@code k(_F)} advances the
 * animation preview every N frames.
 */

package a;

public class yM
extends yN {

    /** Launcher/overlay title string. */
    public static String I;

    /** Singleton holder. */
    private static o<yM> y;

    /** Swing animation content. */
    private final C0a M;

    public yM(yg<C0a> yg2) {
        super(yg2.EU(), yg2.sL(), yg2.v(), 1184.0f, 516.0f);

        this.M = (C0a)yg2.ae();
        this.M.bindScreen(this);
    }

    /** Opens the screen. */
    public static native void N();

    @Override
    public void k(_F _F2) {
        this.M.refresh();
        super.k(_F2);

        // Advance the preview once every <ticks-per-frame> frames.
        long frame = this.M.frame();
        int period = Math.max(1, Math.round(this.M.period()));
        if (frame % period == 0L) {
            this.M.tick();
        }
    }

    @Override
    public void U() {
        super.U();
    }

    public native void Q();

    /** Creates the screen for the host/context. */
    public static native yM f(gF host, Fv context);

    private static native /* synthetic */ C0a lambda$made$0(long var0, Pe var2);

    private static native /* synthetic */ yM lambda$static$0(int var0, int var1, short var2);
}
