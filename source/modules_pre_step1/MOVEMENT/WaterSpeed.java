/*
 * Module: Water Speed
 * ID: 134
 * Category: MOVEMENT
 * Description: Increases movement speed while swimming
 *
 * Recovered from a.uc in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Water Speed
 *
 * <p>Increases movement speed while swimming</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class WaterSpeed extends xC {

    public WaterSpeed() {
        super(eu.B(134, false, zO.P));
    }

    @EventHandler
    // native-core: 0x46ef40e76640
    public native void l(Y5 event);

    // native-core: 0x46ef40e86980
    private native void B(Object[] args);

    // native-core: 0x46ef40e9b0f0
    private native void P(Object[] args);
}
