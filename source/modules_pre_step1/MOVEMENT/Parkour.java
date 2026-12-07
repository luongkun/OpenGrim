/*
 * Module: Parkour
 * ID: 52
 * Category: MOVEMENT
 * Description: Automatically jumps at block edges
 *
 * Recovered from a.ut in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Parkour
 *
 * <p>Automatically jumps at block edges</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class Parkour extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** boolean toggle (AQ). Original field {@code I}; default false. */
    private final AQ toggle1;

    /** range slider (bJ: min/max pair). Original field {@code O}. */
    private final bJ range1;

    public Parkour() {
        super(eu.B(52, false, zO.P));
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        // Recovered setter arguments: 0.001, 0.001, 0.1, 0.001, 0.001
        this.range1 = new bJ(this, null /* label: encrypted in native-core */);
    }

    @EventHandler
    // native-core: 0x46ef418fbbb0
    public native void Y(YC event);

    // native-core: 0x46ef418fd470
    private native boolean V(Object[] args);
}
