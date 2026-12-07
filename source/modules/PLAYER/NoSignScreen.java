/*
 * Module: No Sign Screen
 * ID: 138
 * Category: PLAYER
 * Description: Prevents the sign editing screen opening
 *
 * Recovered from a.uV in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * No Sign Screen
 *
 * <p>Prevents the sign editing screen opening</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class NoSignScreen extends xC {

    public NoSignScreen() {
        super(eu.B(138, false, zO.z));
    }

    @EventHandler
    // native-core: 0x46ef419933d0
    public native void F(YY event);
}
