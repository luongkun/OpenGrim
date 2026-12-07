/*
 * Module: Fake Player
 * ID: 72
 * Category: PLAYER
 * Description: Spawns a simulated player entity
 *
 * Recovered from a.u5 in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Fake Player
 *
 * <p>Spawns a simulated player entity</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class FakePlayer extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** text field (bF: String). Original field {@code z}. */
    private final bF text1;

    /** boolean toggle (AQ). Original field {@code J}; default false. */
    private final AQ toggle1;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code E}. */
    private as state1;

    /** Original field {@code g}. */
    private M3 state2;

    /** Original field {@code M}. */
    private Pg state3;

    public FakePlayer() {
        super(eu.B(72, false, zO.z).A(false));
        this.text1 = new bF(this, null /* label: encrypted in native-core */);
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);

        // Remaining initialisation used encrypted native callsites and is omitted:
        //   this.state1 (as)
        //   this.state2 (M3)
        //   this.state3 (Pg)
    }

    // native-core: 0x46ef40b7fb70
    public native void R();

    // native-core: 0x46ef40b82440
    public native void z();

    // native-core: 0x46ef40ba3bc0
    public native void H();

    // native-core: 0x46ef40ba3e80
    public native boolean b();

    // native-core: 0x46ef40ba40b0
    public native CEs e();

    // native-core: 0x46ef40ba4150
    public native as u();

    // native-core: 0x46ef40ba4250
    public native M3 c();

    // native-core: 0x46ef40ba4350
    public native void P(String event);

    // native-core: 0x46ef40ba4d50
    public native boolean S(String a, Pg b);

    // native-core: 0x46ef40bcd9b0
    public native void r(as x, M3 b);

    @EventHandler
    // native-core: 0x46ef40bd53c0
    public native void P(Y5 event);

    @EventHandler
    // native-core: 0x46ef40c03940
    public native void t(JL event);

    // native-core: 0x46ef40c1aa70
    public native void W();

    // native-core: 0x46ef40c1b890
    private native boolean E(Object[] args);

    // native-core: 0x46ef40c29090
    private native Integer z(Object[] args);

    // native-core: 0x46ef40c2b230
    private native boolean P(Object[] args);

    // native-core: 0x46ef40c316d0
    private native void w(Object[] args);

    // native-core: 0x46ef40c3cff0
    private native void J(Object[] args);

    // native-core: 0x46ef40c4a070
    private native void h(Object[] args);
}
