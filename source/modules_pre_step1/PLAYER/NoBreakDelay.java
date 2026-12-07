/*
 * Module: No Break Delay
 * ID: 57
 * Category: PLAYER
 * Description: Removes the block breaking delay
 *
 * Recovered from a.un in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * No Break Delay
 *
 * <p>Removes the block breaking delay</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class NoBreakDelay extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** numeric slider (bN: Double). Original field {@code z}; recovered: j(0.0), B(10.0), N(1.0), F(0.0). */
    private final bN delaySlider;

    public NoBreakDelay() {
        super(eu.B(57, false, zO.z));
        this.delaySlider = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(10.0)
                .N(1.0)
                .F(0.0);
    }

    @EventHandler
    // native-core: 0x46ef413c35c0
    public native void o(Y5 event);
}
