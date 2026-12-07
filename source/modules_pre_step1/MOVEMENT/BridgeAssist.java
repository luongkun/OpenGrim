/*
 * Module: Bridge Assist
 * ID: 50
 * Category: MOVEMENT
 * Description: Automatically sneaks near block edges
 *
 * Recovered from a.hQ in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Bridge Assist
 *
 * <p>Automatically sneaks near block edges</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class BridgeAssist extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** range slider (bJ: min/max pair). Original field {@code c}. */
    private final bJ range1;

    /** range slider (bJ: min/max pair). Original field {@code o}. */
    private final bJ range2;

    /** boolean toggle (AQ). Original field {@code a}. */
    private final AQ toggle1;

    /** boolean toggle (AQ). Original field {@code k}. */
    private final AQ toggle2;

    /** multi-select group (bu: list of rR). Original field {@code h}. */
    private final bu group1;

    /** option of a bu multi-select group (rR). Original field {@code p}. */
    private final rR groupOption1;

    /** option of a bu multi-select group (rR). Original field {@code d}. */
    private final rR groupOption2;

    /** option of a bu multi-select group (rR). Original field {@code N}. */
    private final rR groupOption3;

    /** option of a bu multi-select group (rR). Original field {@code S}. */
    private final rR groupOption4;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code n}. */
    private final A4 component1;

    /** Original field {@code E}. */
    private final aZ timer1;

    /** Original field {@code j}. */
    private boolean state1;

    /** Original field {@code X}. */
    private boolean state2;

    public BridgeAssist() {
        super(eu.B(50, false, zO.P));
        // Recovered setter arguments: 0.2, 0.2, 0.0, 0.3, 0.01
        this.range1 = new bJ(this, null /* label: encrypted in native-core */);
        // Recovered setter arguments: 50.0, 50.0, 0.0, 250.0, 5.0
        this.range2 = new bJ(this, null /* label: encrypted in native-core */);
        this.component1 = new A4(this);
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */);
        this.toggle2 = new AQ(this, null /* label: encrypted in native-core */);
        this.group1 = new bu(this, null /* label: encrypted in native-core */);
        this.groupOption1 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption2 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption3 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption4 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.timer1 = aZ.T(); // recovered aZ timer factory (T/I not distinguishable statically)
    }

    // native-core: 0x46ef3a7f0610
    public native void W();

    @EventHandler
    // native-core: 0x46ef3a7f0af0
    public native void r(Y5 event);

    @EventHandler
    // native-core: 0x46ef3a7f3ec0
    public native void k(YZ event);

    @EventHandler
    // native-core: 0x46ef3a7f8da0
    public native void t(YM event);

    // native-core: 0x46ef3a7ff6a0
    public native void Z(YW event);

    // native-core: 0x46ef3a803bc0
    public native void O(YV event);

    // native-core: 0x46ef3a80a0b0
    private native boolean K(Object[] args);

    // native-core: 0x46ef3a812030
    private native boolean S(Object[] args);

    // native-core: 0x46ef3a821c80
    private native boolean H(Object[] args);

    // native-core: 0x46ef3a83fb60
    private native double u(Object[] args);

    // native-core: 0x46ef3a842190
    private native boolean l(Object[] args);

    // native-core: 0x46ef3a8471a0
    private native void M(Object[] args);
}
