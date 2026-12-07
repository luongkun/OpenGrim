/*
 * Module: Auto Exp
 * ID: 25
 * Category: PLAYER
 * Description: Throws experience bottles faster
 *
 * Recovered from a.uy in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Auto Exp
 *
 * <p>Throws experience bottles faster</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class AutoExp extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** range slider (bJ: min/max pair). Original field {@code k}. */
    private final bJ delayRange;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code O}. */
    private final aZ throwTimer;

    public AutoExp() {
        super(eu.B(25, false, zO.z));
        // Recovered setter arguments: 1.0, 0.0, 10.0, 0.0, 0.0
        this.delayRange = new bJ(this, null /* label: encrypted in native-core */);
        this.throwTimer = aZ.T(); // recovered aZ timer factory (T/I not distinguishable statically)
    }

    @EventHandler
    // native-core: 0x46ef41b0a0c0
    public native void H(Y5 event);
}
