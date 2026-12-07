/*
 * Module: High Jump
 * ID: 167
 * Category: MOVEMENT
 * Description: Allows the player to jump higher
 *
 * Recovered from a.uN in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * High Jump
 *
 * <p>Allows the player to jump higher</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class HighJump extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** select setting (bZ: integer index). Original field {@code j}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code O}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code n}. */
    private final ri option2;

    /** numeric slider (bN: Double). Original field {@code v}; recovered: j(0.01), B(3.0), N(1.0), F(1.6). */
    private final bN heightSlider;

    /** numeric slider (bN: Double). Original field {@code q}; recovered: j(0.01), B(3.0), N(0.1), F(1.0). */
    private final bN boostSlider;

    public HighJump() {
        super(eu.B(167, false, zO.P).A(false));
        this.mode1 = new bZ(this, null /* label: encrypted in native-core */);
        this.option1 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option2 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.heightSlider = new bN(this, null /* label: encrypted in native-core */)
                .j(0.01)
                .B(3.0)
                .N(1.0)
                .F(1.6);
        this.boostSlider = new bN(this, null /* label: encrypted in native-core */)
                .j(0.01)
                .B(3.0)
                .N(0.1)
                .F(1.0);
    }

    @EventHandler
    // native-core: 0x46ef413e2630
    public native void E(JS event);

    @EventHandler
    // native-core: 0x46ef413ead60
    public native void t(Y5 event);

    // native-core: 0x46ef41400ca0
    private native boolean f(Object[] args);
}
