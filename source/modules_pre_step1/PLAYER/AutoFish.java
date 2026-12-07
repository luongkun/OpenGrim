/*
 * Module: Auto Fish
 * ID: 66
 * Category: PLAYER
 * Description: Automatically fishes for the player
 *
 * Recovered from a.u8 in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Auto Fish
 *
 * <p>Automatically fishes for the player</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class AutoFish extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** boolean toggle (AQ). Original field {@code O}; default false. */
    private final AQ toggle1;

    /** boolean toggle (AQ). Original field {@code h}; default false. */
    private final AQ toggle2;

    /** numeric slider (bN: Double). Original field {@code M}; recovered: j(0.0), B(5000.0), N(50.0), F(750.0). */
    private final bN slider1;

    /** numeric slider (bN: Double). Original field {@code w}; recovered: j(0.0), B(3000.0), N(50.0), F(250.0). */
    private final bN slider2;

    /** numeric slider (bN: Double). Original field {@code j}; recovered: j(0.0), B(3000.0), N(50.0), F(250.0). */
    private final bN slider3;

    /** boolean toggle (AQ). Original field {@code A}; default false. */
    private final AQ toggle3;

    /** numeric slider (bN: Double). Original field {@code o}; recovered: j(0.0), B(10.0), N(0.1), F(5.0). */
    private final bN slider4;

    /** boolean toggle (AQ). Original field {@code k}; default true. */
    private final AQ toggle4;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code d}. */
    private final aZ timer1;

    /** Original field {@code L}. */
    private final aZ timer2;

    /** Original field {@code N}. */
    private final aZ timer3;

    /** Original field {@code E}. */
    private boolean state1;

    /** Original field {@code R}. */
    private boolean state2;

    /** Original field {@code p}. */
    private int state3;

    public AutoFish() {
        super(eu.B(66, false, zO.z));
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.toggle2 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.slider1 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(5000.0)
                .N(50.0)
                .F(750.0);
        this.slider2 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(3000.0)
                .N(50.0)
                .F(250.0);
        this.slider3 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(3000.0)
                .N(50.0)
                .F(250.0);
        this.toggle3 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.slider4 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(10.0)
                .N(0.1)
                .F(5.0);
        this.toggle4 = new AQ(this, null /* label: encrypted in native-core */)
                .A(true);
        this.timer1 = aZ.T(); // recovered aZ timer factory (T/I not distinguishable statically)
        this.timer2 = aZ.T(); // recovered aZ timer factory (T/I not distinguishable statically)
        this.timer3 = aZ.T(); // recovered aZ timer factory (T/I not distinguishable statically)

        // Conditional visibility/listener bindings recovered from the original constructor:
        //   this.slider1 listener bound to this.toggle2::f
        //   this.slider4 listener bound to this.toggle3::f
        //   this.toggle1 listener bound to this.toggle2::f
    }

    // native-core: 0x46ef40c96920
    public native void R();

    @EventHandler
    // native-core: 0x46ef40c99a10
    public native void y(YI event);

    @EventHandler
    // native-core: 0x46ef40cb28d0
    public native void B(Y5 event);

    @EventHandler
    // native-core: 0x46ef40ce5bb0
    public native void C(Yb event);
}
