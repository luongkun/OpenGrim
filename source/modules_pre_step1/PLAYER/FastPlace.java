/*
 * Module: Fast Place
 * ID: 62
 * Category: PLAYER
 * Description: Removes the right-click placement delay
 *
 * Recovered from a.ue in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Fast Place
 *
 * <p>Removes the right-click placement delay</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class FastPlace extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** boolean toggle (AQ). Original field {@code G}; default true. */
    private final AQ toggle1;

    /** boolean toggle (AQ). Original field {@code U}; default false. */
    private final AQ toggle2;

    /** boolean toggle (AQ). Original field {@code k}; default false. */
    private final AQ toggle3;

    /** block/item set (bA: Set<jW>). Original field {@code g}. */
    private final bA blockSet1;

    /** range slider (bJ: min/max pair). Original field {@code u}. */
    private final bJ range1;

    /** boolean toggle (AQ). Original field {@code w}; default false. */
    private final AQ toggle4;

    /** boolean toggle (AQ). Original field {@code d}; default false. */
    private final AQ toggle5;

    /** key set (b0: Set<Integer>). Original field {@code q}. */
    private final b0 keySet1;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code v}. */
    private boolean state1;

    public FastPlace() {
        super(eu.B(62, false, zO.z));
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(true);
        this.toggle2 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.toggle3 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.blockSet1 = new bA(this, null /* label: encrypted in native-core */);
        // Recovered setter arguments: 1.0, 0.0, 4.0, 0.0, 0.0
        this.range1 = new bJ(this, null /* label: encrypted in native-core */);
        this.toggle4 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.toggle5 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.keySet1 = new b0(this, null /* label: encrypted in native-core */);

        // Conditional visibility/listener bindings recovered from the original constructor:
        //   this.blockSet1 listener bound to this.toggle3::f
        //   this.keySet1 listener bound to this.toggle5::f
    }

    // native-core: 0x46ef40ecfb60
    public native void W();

    @EventHandler
    // native-core: 0x46ef40ed0740
    public native void i(Yy event);

    @EventHandler
    // native-core: 0x46ef40ed11c0
    public native void B(Y8 event);

    // native-core: 0x46ef40ed4f40
    private native boolean a(Object[] args);

    @EventHandler
    // native-core: 0x46ef40ee9ff0
    public native void u(Y5 event);
}
