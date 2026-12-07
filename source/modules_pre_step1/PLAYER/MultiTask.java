/*
 * Module: Multi Task
 * ID: 65
 * Category: PLAYER
 * Description: Allows using multiple items simultaneously
 *
 * Recovered from a.ub in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Multi Task
 *
 * <p>Allows using multiple items simultaneously</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class MultiTask extends xC {

    public MultiTask() {
        super(eu.B(65, false, zO.z));
    }

    @EventHandler
    // native-core: 0x46ef40e26670
    public native void U(Y5 event);
}
