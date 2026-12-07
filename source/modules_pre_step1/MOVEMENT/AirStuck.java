/*
 * Module: Air Stuck
 * ID: 43
 * Category: MOVEMENT
 * Description: Freezes the player's current movement
 *
 * Recovered from a.hj in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Air Stuck
 *
 * <p>Freezes the player's current movement</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class AirStuck extends xC {

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code U}. */
    private final aZ timer1;

    public AirStuck() {
        super(eu.B(43, false, zO.P).A(false));
        this.timer1 = aZ.T(); // recovered aZ timer factory (T/I not distinguishable statically)
    }

    @EventHandler
    // native-core: 0x46ef3a1535e0
    public native void j(Yr event);

    @EventHandler
    // native-core: 0x46ef3a1536c0
    public native void c(JV event);

    @EventHandler
    // native-core: 0x46ef3a155c40
    public native void b(YE event);
}
