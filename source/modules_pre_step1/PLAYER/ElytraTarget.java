/*
 * Module: Elytra Target
 * ID: 59
 * Category: PLAYER
 * Description: Automatically uses fireworks toward targets
 *
 * Recovered from a.uw in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Elytra Target
 *
 * <p>Automatically uses fireworks toward targets</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class ElytraTarget extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** numeric slider (bN: Double). Original field {@code J}; recovered: j(0.0), B(100.0), N(1.0), F(10.0). */
    private final bN slider1;

    /** select setting (bZ: integer index). Original field {@code N}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code p}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code Z}. */
    private final ri option2;

    /** option of a bZ select setting (ri). Original field {@code I}. */
    private final ri option3;

    /** numeric slider (bN: Double). Original field {@code S}; recovered: j(0.0), B(60.0), N(1.0), F(2.0). */
    private final bN slider2;

    /** keybind (bE: fS key). Original field {@code G}. */
    private final bE keybind1;

    /** boolean toggle (AQ). Original field {@code h}; default false. */
    private final AQ toggle1;

    /** boolean toggle (AQ). Original field {@code l}; default false. */
    private final AQ toggle2;

    /** numeric slider (bN: Double). Original field {@code a}; recovered: j(0.0), B(5.0), N(0.01), F(3.0). */
    private final bN slider3;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code q}. */
    private final aZ timer1;

    /** Original field {@code r}. */
    private boolean state1;

    public ElytraTarget() {
        super(eu.B(59, false, zO.z));
        this.slider1 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(100.0)
                .N(1.0)
                .F(10.0);
        this.mode1 = new bZ(this, null /* label: encrypted in native-core */);
        this.option1 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option2 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option3 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.slider2 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(60.0)
                .N(1.0)
                .F(2.0);
        this.keybind1 = new bE(this, null /* label: encrypted in native-core */);
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.toggle2 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.slider3 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(5.0)
                .N(0.01)
                .F(3.0);
        this.timer1 = aZ.T(); // recovered aZ timer factory (T/I not distinguishable statically)

        // Conditional visibility/listener bindings recovered from the original constructor:
        //   this.keybind1 shown when this.option2 is selected
        //   this.slider2 shown when this.option3 is selected
    }

    // native-core: 0x46ef419a55d0
    public native void W();

    @EventHandler
    // native-core: 0x46ef419a61b0
    public native void j(Y5 event);

    @EventHandler
    // native-core: 0x46ef419bb090
    public native void b(Yh event);

    // native-core: 0x46ef419c2d50
    public native boolean A(zr value);

    // native-core: 0x46ef419cabf0
    public native bN t();

    // native-core: 0x46ef419cacf0
    public native bZ U();

    // native-core: 0x46ef419cadf0
    public native ri X();

    // native-core: 0x46ef419caef0
    public native ri M();

    // native-core: 0x46ef419caff0
    public native ri b();

    // native-core: 0x46ef419cb0f0
    public native bN Z();

    // native-core: 0x46ef419cb1f0
    public native bE w();

    // native-core: 0x46ef419cb2f0
    public native AQ F();

    // native-core: 0x46ef419cb3f0
    public native AQ E();

    // native-core: 0x46ef419cb4f0
    public native bN B();

    // native-core: 0x46ef419cb5f0
    public native aZ S();

    // native-core: 0x46ef419cb6f0
    public native boolean V();
}
