/*
 * Module: Null Movement
 * ID: 41
 * Category: MOVEMENT
 * Description: Prevents actions from blocking movement
 *
 * Recovered from a.uZ in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Null Movement
 *
 * <p>Prevents actions from blocking movement</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class NullMovement extends xC {

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code c}. */
    private boolean state1;

    /** Original field {@code X}. */
    private boolean state2;

    public NullMovement() {
        super(eu.B(41, false, zO.P));
    }

    // native-core: 0x46ef41c120a0
    public native void N(YC event);
}
