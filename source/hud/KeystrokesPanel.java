/*
 * Grim Client 5.0 — HUD widget (recovered source)
 *
 * Original class : a/Uh
 * Component      : KeystrokesPanel
 * Widget id      : 1021
 * Display label  : Keystrokes
 * Enabled        : true
 * Superclass     : a/UI (HUD widget base)
 *
 * WASD / mouse keystroke display.  Each key is shown together with a short
 * "pressed" flash; the flash timestamps for attack and use are captured from
 * the key event and decayed by {@link tx}.
 *
 * Recovered from grim-client-5.0.jar (the shipped class files) and rewritten for
 * readability.  resolver scaffolding has been removed; names and behaviour are
 * preserved.
 */

package a;

import org.jspecify.annotations.Nullable;

public class KeystrokesPanel
extends UI<cG> {

    /** Flash timestamp for the attack key. */
    private final tx E;

    /** Flash timestamp for the use key. */
    private final tx u;

    /** Static array used by the key-label renderer (kept for parity). */
    private static AY[] d;

    public KeystrokesPanel() {
        super(1021, De.H, "KeystrokesPanel", cG::new);

        this.E = new tx();
        this.u = new tx();

        QO.f(this);   // register for key events
    }

    /**
     * Key event hook: records the time of the configured attack/use keys.
     */
    @EventHandler
    public void U(YL yL) {
        if (yL.s() != LD.z) {
            return;
        }
        if (yL.n() == null || ia.N().g().P() != CT.W) {
            return;
        }

        int key = yL.n().w();

        if (key == ei.v(CP.ATTACK).S()) {
            this.E.a(aZ.P());
            return;
        }

        if (key == ei.v(CP.USE).S()) {
            this.u.a(aZ.P());
        }
    }

    @Override
    protected void v(cG cG2, @Nullable z1 z12, boolean bl) {
        if (z12 == null) {
            cG2.J(false);
            this.E.A();
            this.u.A();
            return;
        }

        cG2.J(true);

        // Key labels (the label text is refreshed from the current bind).
        cG2.C.M(ei.v(CP.FORWARD).Y());
        cG2.y.M(ei.v(CP.LEFT).Y());
        cG2.m.M(ei.v(CP.BACK).Y());
        cG2.q.M(ei.v(CP.RIGHT).Y());

        // Pressed state.
        cG2.N.B(ei.C(CP.FORWARD));
        cG2.b.B(ei.C(CP.LEFT));
        cG2.G.B(ei.C(CP.BACK));
        cG2.v.B(ei.C(CP.RIGHT));
        cG2.D.B(ei.C(CP.ATTACK));
        cG2.E.B(ei.C(CP.USE));
        cG2.X.B(ei.C(CP.JUMP));

        // Attack/use flashes.
        long now = aZ.P();
        cG2.z.r(this.E.r(now));
        cG2.U.r(this.u.r(now));
    }

    public static void B(AY[] aYArray) {
        d = aYArray;
    }

    public static AY[] l() {
        return d;
    }
}
