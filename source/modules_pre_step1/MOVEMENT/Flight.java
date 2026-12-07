/*
 * Module: Flight
 * ID: 44
 * Category: MOVEMENT
 * Description: Allows the player to fly
 *
 * Recovered from a.uE in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Flight
 *
 * <p>Allows the player to fly</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class Flight extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** boolean toggle (AQ). Original field {@code L}; default false. */
    private final AQ toggle1;

    /** select setting (bZ: integer index). Original field {@code U}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code Z}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code p}. */
    private final ri option2;

    /** option of a bZ select setting (ri). Original field {@code u}. */
    private final ri option3;

    /** boolean toggle (AQ). Original field {@code q}; default false. */
    private final AQ toggle2;

    /** numeric slider (bN: Double). Original field {@code V}; recovered: j(1.0), B(20.0), N(1.0), F(1.0). */
    private final bN slider1;

    /** numeric slider (bN: Double). Original field {@code a}; recovered: j(1.0), B(200.0), N(1.0), F(20.0). */
    private final bN slider2;

    /** numeric slider (bN: Double). Original field {@code l}; recovered: j(0.01), B(3.0), N(0.01), F(0.05). */
    private final bN slider3;

    /** select setting (bZ: integer index). Original field {@code b}. */
    private final bZ mode2;

    /** option of a bZ select setting (ri). Original field {@code D}. */
    private final ri option4;

    /** option of a bZ select setting (ri). Original field {@code j}. */
    private final ri option5;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code N}. */
    private boolean state1;

    /** Original field {@code O}. */
    private int state2;

    /** Original field {@code z}. */
    private int state3;

    /** Original field {@code S}. */
    private float state4;

    /** Original field {@code f}. */
    private double state5;

    public Flight() {
        super(eu.B(44, false, zO.P).A(false));
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.mode1 = new bZ(this, null /* label: encrypted in native-core */);
        this.option1 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option2 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option3 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.toggle2 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.slider1 = new bN(this, null /* label: encrypted in native-core */)
                .j(1.0)
                .B(20.0)
                .N(1.0)
                .F(1.0);
        this.slider2 = new bN(this, null /* label: encrypted in native-core */)
                .j(1.0)
                .B(200.0)
                .N(1.0)
                .F(20.0);
        this.slider3 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.01)
                .B(3.0)
                .N(0.01)
                .F(0.05);
        this.mode2 = new bZ(this, null /* label: encrypted in native-core */);
        this.option4 = new ri(this.mode2, null /* label: encrypted in native-core */);
        this.option5 = new ri(this.mode2, null /* label: encrypted in native-core */);

        // Conditional visibility/listener bindings recovered from the original constructor:
        //   this.mode1 listener bound to this.toggle1::f

        // Remaining initialisation used encrypted native callsites and is omitted:
        //   this.state5 (double)
    }

    // native-core: 0x46ef40f0dca0
    public native void R();

    // native-core: 0x46ef40f1d910
    public native void W();

    @EventHandler
    // native-core: 0x46ef40f1ddc0
    public native void j(Y5 event);

    @EventHandler
    // native-core: 0x46ef40f2b870
    public native void v(Yw event);

    // native-core: 0x46ef40f6cfa0
    private native void g(Object[] args);

    @EventHandler
    // native-core: 0x46ef40f76110
    public native void f(YW event);

    // native-core: 0x46ef40f90a20
    private native boolean p(Object[] args);

    // native-core: 0x46ef40f91640
    private native void C(Object[] args);

    // native-core: 0x46ef40f9e530
    private native void i(Object[] args);

    // native-core: 0x46ef40facbc0
    private native boolean e(Object[] args);

    // native-core: 0x46ef40fb0840
    public native float A();

    // native-core: 0x46ef40fb7b10
    public native AQ r();

    // native-core: 0x46ef40fb7c10
    public native bZ t();

    // native-core: 0x46ef40fb7d10
    public native ri o();

    // native-core: 0x46ef40fb7e10
    public native ri x();

    // native-core: 0x46ef40fb7f10
    public native ri X();

    // native-core: 0x46ef40fb8010
    public native AQ h();

    // native-core: 0x46ef40fb8110
    public native bN Q();

    // native-core: 0x46ef40fb8210
    public native bN I();

    // native-core: 0x46ef40fb8310
    public native bN W();

    // native-core: 0x46ef40fb8410
    public native bZ K();

    // native-core: 0x46ef40fb8510
    public native ri B();

    // native-core: 0x46ef40fb8610
    public native ri w();

    // native-core: 0x46ef40fb8710
    public native boolean X();

    // native-core: 0x46ef40fb8810
    public native int k();

    // native-core: 0x46ef40fb8910
    public native int i();

    // native-core: 0x46ef40fb8a10
    public native float Z();

    // native-core: 0x46ef40fb8b20
    public native double p();
}
