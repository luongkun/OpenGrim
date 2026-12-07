/*
 * Module: Ghost Hand
 * ID: 75
 * Category: PLAYER
 * Description: Allows opening containers through walls
 *
 * Recovered from a.uR in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

import java.util.Set;

/**
 * Ghost Hand
 *
 * <p>Allows opening containers through walls</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class GhostHand extends xC {

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code M}. */
    private final Set<wX> state1;

    public GhostHand() {
        super(eu.B(75, false, zO.z));

        // Remaining initialisation used encrypted native callsites and is omitted:
        //   this.state1 (Set<wX>)
    }

    @EventHandler
    // native-core: 0x46ef417ae580
    public native void L(Y5 event);
}
