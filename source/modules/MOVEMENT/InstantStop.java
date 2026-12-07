/*
 * Module: Instant Stop
 * ID: 182
 * Category: MOVEMENT
 * Description: Brakes for one tick when forward movement is released
 *
 * Recovered from a.uJ in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Instant Stop
 *
 * <p>Brakes for one tick when forward movement is released</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class InstantStop extends xC {

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code G}. */
    private final rJ state1;

    public InstantStop() {
        super(eu.B(182, false, zO.P));
        this.state1 = new rJ();
    }

    // native-core: 0x46ef411f7540
    public native void t(YV event);

    // native-core: 0x46ef4120bd30
    public native void F(YN event);

    @EventHandler
    // native-core: 0x46ef4120c110
    public native void q(Y5 event);

    @EventHandler
    // native-core: 0x46ef412107c0
    public native void C(Ya event);

    @EventHandler
    // native-core: 0x46ef41210b40
    public native void p(Yr event);

    // native-core: 0x46ef41210ec0
    public native void W();
}
