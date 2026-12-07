/*
 * Module: Strafe
 * ID: 35
 * Category: MOVEMENT
 * Description: Improves player strafing movement
 *
 * Recovered from a.uq in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Strafe
 *
 * <p>Improves player strafing movement</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class Strafe extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** numeric slider (bN: Double). Original field {@code V}; recovered: j(0.05), B(2.0), N(0.25), F(0.25). */
    private final bN speedSlider;

    public Strafe() {
        super(eu.B(35, false, zO.P));
        this.speedSlider = new bN(this, null /* label: encrypted in native-core */)
                .j(0.05)
                .B(2.0)
                .N(0.25)
                .F(0.25);
    }

    @EventHandler
    // native-core: 0x46ef41470040
    public native void p(Y5 event);
}
