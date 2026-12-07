/*
 * Module: No Swing
 * ID: 77
 * Category: PLAYER
 * Description: Disables the player's swing animation
 *
 * Recovered from a.uC in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * No Swing
 *
 * <p>Disables the player's swing animation</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class NoSwing extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** boolean toggle (AQ). Original field {@code O}; default true. */
    private final AQ toggle1;

    /** boolean toggle (AQ). Original field {@code A}; default false. */
    private final AQ toggle2;

    public NoSwing() {
        super(eu.B(77, false, zO.z));
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(true);
        this.toggle2 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
    }

    // native-core: 0x46ef40ebc2d0
    public native AQ Q();

    // native-core: 0x46ef40ebc3d0
    public native AQ Z();
}
