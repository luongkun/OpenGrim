/*
 * Module: No Miss Delay
 * ID: 69
 * Category: PLAYER
 * Description: Removes the delay after missed attacks
 *
 * Recovered from a.uT in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * No Miss Delay
 *
 * <p>Removes the delay after missed attacks</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class NoMissDelay extends xC {

    public NoMissDelay() {
        super(eu.B(69, false, zO.z));
    }

    @EventHandler
    // native-core: 0x46ef419282b0
    public native void o(Y5 event);
}
