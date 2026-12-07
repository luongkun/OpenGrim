/*
 * Module: No Fall
 * ID: 36
 * Category: MOVEMENT
 * Description: Attempts to prevent incoming fall damage
 *
 * Recovered from a.uF in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * No Fall
 *
 * <p>Attempts to prevent incoming fall damage</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class NoFall extends xC {

    public NoFall() {
        super(eu.B(36, false, zO.P));
    }

    @EventHandler
    // native-core: 0x46ef40fd8540
    public native void B(YW event);
}
