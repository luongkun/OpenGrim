/*
 * Module: Safe Walk
 * ID: 51
 * Category: MOVEMENT
 * Description: Prevents walking off block edges
 *
 * Recovered from a.u2 in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Safe Walk
 *
 * <p>Prevents walking off block edges</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class SafeWalk extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** boolean toggle (AQ). Original field {@code E}; default false. */
    private final AQ toggle1;

    public SafeWalk() {
        super(eu.B(51, false, zO.P));
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
    }

    @EventHandler
    // native-core: 0x46ef40b33830
    public native void t(Jd event);

    // native-core: 0x46ef40b38660
    public native AQ W();
}
