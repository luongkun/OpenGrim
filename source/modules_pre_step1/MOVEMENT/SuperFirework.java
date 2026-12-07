/*
 * Module: Super Firework
 * ID: 113
 * Category: MOVEMENT
 * Description: Increases speed after using fireworks
 *
 * Recovered from a.uX in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Super Firework
 *
 * <p>Increases speed after using fireworks</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class SuperFirework extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** numeric slider (bN: Double). Original field {@code J}; recovered: j(0.01), B(3.0), N(1.5), F(1.5). */
    private final bN boostSlider;

    public SuperFirework() {
        super(eu.B(113, false, zO.P));
        this.boostSlider = new bN(this, null /* label: encrypted in native-core */)
                .j(0.01)
                .B(3.0)
                .N(1.5)
                .F(1.5);
    }

    // native-core: 0x46ef41af6160
    public native bN n();
}
