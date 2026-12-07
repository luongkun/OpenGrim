/*
 * Grim Client 5.0 — recovered GUI source
 *
 * Original class : a/UU
 * Role           : HUD panel base
 * Confidence     : high
 *
 * Adds two shared options to {@link UI}: a background toggle and a border
 * toggle (the two a/AQ checkboxes stored in {@code k} and {@code E}).  The
 * layout/animation helper {@link #u()} eases the panel's open factor in and
 * out; {@link #q()} reports the border state.
 *
 * Direct subclasses: HotbarPanel (a/Uw) and SidebarPanel (a/U5).
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names preserved.
 */

package a;

public abstract class UU<P extends cm>
extends UI<P> {

    /** Background toggle. */
    private final AQ k;

    /** Border toggle. */
    private final AQ E;

    protected UU(int n, De de, String string, ym<P> ym2) {
        super(n, de, string, ym2);

        this.k = new AQ(this, "Background").A(true);
        this.E = new AQ(this, "Border").A(true);
    }

    /**
     * Eases the panel height between 0 and 50 (the model's open factor).
     * Runs once per frame before the model is updated.
     */
    public final void tick() {
        if (!this.k.f()) {
            return;
        }

        double target = this.b() == null ? 0.0 : 50.0 * this.b().m();
        if (this.b() != null && this.b().m() != target) {
            this.b().d(target);
        }
    }

    /** Whether the border option is enabled. */
    protected final boolean q() {
        return this.E.f();
    }

    /** Native class-init hook of the original class (no Java body). */
    protected final native boolean O();

    private native /* synthetic */ Boolean lambda$new$0(long var1, short var3);
}
