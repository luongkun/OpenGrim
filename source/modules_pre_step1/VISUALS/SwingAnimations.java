/*
 * Grim Client 5.0 - recovered module source
 *
 * Module: Swing Animations (id 94)
 * Category: VISUALS
 * Original class: a.UP
 * Description: Changes the appearance of swing animations
 *
 * Recovered surface: 1 field(s), 6 method(s).
 * Native core: 0 native declaration(s); no native methods.
 * Unrecovered bodies: 4.
 * Setting labels (and some string constants) came from the client's
 * encrypted constant pool; tables that could not be decrypted offline are
 * marked "encrypted option labels".
 */

package recovered.modules.visuals;

public class SwingAnimations extends xC {
    private final Aj E;

    public SwingAnimations() {
        // Module descriptor and settings.
        super(eu.B("Swing Animations", false, zO.Z).Y(true));

        // Runtime state and callbacks.
        this.E = new Aj(this, N9.N(/* encrypted option labels */)).g(yM::N);
    }

    @EventHandler
    public void W(YE param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    @EventHandler
    public void u(Yp param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    public boolean C(Pg param1) {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    public boolean O() {
        // Body not recovered from the recovered class file.
        throw new UnsupportedOperationException("not recovered");
    }

    public Aj t() {
        return this.E;
    }

}
