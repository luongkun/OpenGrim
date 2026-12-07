/*
 * Module: No Jump Delay
 * ID: 49
 * Category: MOVEMENT
 * Description: Removes the delay between jumps
 *
 * Recovered from a.uP in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * No Jump Delay
 *
 * <p>Removes the delay between jumps</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class NoJumpDelay extends xC {

    public NoJumpDelay() {
        super(eu.B(49, false, zO.P));
    }

    @EventHandler
    // native-core: 0x46ef4145e4a0
    public native void n(Y5 event);
}
