/*
 * Module: Bow Boost
 * ID: 46
 * Category: MOVEMENT
 * Description: Automatically performs a bow boost
 *
 * Recovered from a.hd in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Bow Boost
 *
 * <p>Automatically performs a bow boost</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class BowBoost extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** numeric slider (bN: Double). Original field {@code G}; recovered: j(0.0), B(90.0), N(1.0), F(75.0). */
    private final bN powerSlider;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code k}. */
    private final AV component1;

    /** Original field {@code n}. */
    private boolean state1;

    /** Original field {@code v}. */
    private boolean state2;

    public BowBoost() {
        super(eu.B(46, false, zO.P));
        this.component1 = new AV(this);
        this.powerSlider = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(90.0)
                .N(1.0)
                .F(75.0);
    }

    // native-core: 0x46ef39cad8d0
    public native void R();

    // native-core: 0x46ef39cb4c70
    public native void W();

    // native-core: 0x46ef39cb6a30
    public native void L(YV event);

    @EventHandler
    // native-core: 0x46ef39cbad10
    public native void b(Y4 event);

    @EventHandler
    // native-core: 0x46ef39cc0270
    public native void U(Y5 event);

    @EventHandler
    // native-core: 0x46ef39cd4bc0
    public native void y(Yr event);

    @EventHandler
    // native-core: 0x46ef39cd4ca0
    public native void E(Yo event);

    // native-core: 0x46ef39cdde00
    static native boolean j(Object[] args);

    // native-core: 0x46ef39cdebc0
    private native M3 y(Object[] args);

    // native-core: 0x46ef39ced5e0
    private native void I(Object[] args);
}
