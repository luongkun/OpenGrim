/*
 * Module: Speed
 * ID: 133
 * Category: MOVEMENT
 * Description: Increases the player's movement speed
 *
 * Recovered from a.uA in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Speed
 *
 * <p>Increases the player's movement speed</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class Speed extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** select setting (bZ: integer index). Original field {@code V}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code k}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code c}. */
    private final ri option2;

    /** option of a bZ select setting (ri). Original field {@code u}. */
    private final ri option3;

    /** boolean toggle (AQ). Original field {@code O}; default false. */
    private final AQ toggle1;

    /** select setting (bZ: integer index). Original field {@code S}. */
    private final bZ mode2;

    /** option of a bZ select setting (ri). Original field {@code v}. */
    private final ri option4;

    /** option of a bZ select setting (ri). Original field {@code o}. */
    private final ri option5;

    /** option of a bZ select setting (ri). Original field {@code A}. */
    private final ri option6;

    /** numeric slider (bN: Double). Original field {@code g}; recovered: j(0.05), B(2.0), N(0.05), F(0.3). */
    private final bN speedSlider;

    /** numeric slider (bN: Double). Original field {@code d}; recovered: j(0.05), B(3.0), N(0.5), F(1.1). */
    private final bN slider1;

    /** numeric slider (bN: Double). Original field {@code D}; recovered: j(0.05), B(3.0), N(0.5), F(1.1). */
    private final bN slider2;

    /** numeric slider (bN: Double). Original field {@code z}; recovered: j(0.05), B(3.0), N(0.5), F(1.1). */
    private final bN slider3;

    /** numeric slider (bN: Double). Original field {@code J}; recovered: j(0.01), B(0.1), N(0.01), F(0.06). */
    private final bN slider4;

    /** numeric slider (bN: Double). Original field {@code F}; recovered: j(0.0), B(2.0), N(0.1), F(1.0). */
    private final bN slider5;

    /** numeric slider (bN: Double). Original field {@code E}; recovered: j(0.0), B(10.0), N(1.0), F(5.0). */
    private final bN slider6;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code h}. */
    private float state1;

    public Speed() {
        super(eu.B(133, false, zO.P));
        this.mode1 = new bZ(this, null /* label: encrypted in native-core */);
        this.option1 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option2 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option3 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        this.mode2 = new bZ(this, null /* label: encrypted in native-core */).A(1);
        this.option4 = new ri(this.mode2, null /* label: encrypted in native-core */);
        this.option5 = new ri(this.mode2, null /* label: encrypted in native-core */);
        this.option6 = new ri(this.mode2, null /* label: encrypted in native-core */);
        this.speedSlider = new bN(this, null /* label: encrypted in native-core */)
                .j(0.05)
                .B(2.0)
                .N(0.05)
                .F(0.3);
        this.slider1 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.05)
                .B(3.0)
                .N(0.5)
                .F(1.1);
        this.slider2 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.05)
                .B(3.0)
                .N(0.5)
                .F(1.1);
        this.slider3 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.05)
                .B(3.0)
                .N(0.5)
                .F(1.1);
        this.slider4 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.01)
                .B(0.1)
                .N(0.01)
                .F(0.06);
        this.slider5 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(2.0)
                .N(0.1)
                .F(1.0);
        this.slider6 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(10.0)
                .N(1.0)
                .F(5.0);

        // Conditional visibility/listener bindings recovered from the original constructor:
        //   this.mode2 listener bound to this.toggle1::f
        //   this.slider1 shown when this.option1 is selected
        //   this.slider2 shown when this.option1 is selected
        //   this.slider3 shown when this.option1 is selected
        //   this.slider4 shown when this.option2 is selected
        //   this.slider5 shown when this.option2 is selected
        //   this.slider6 shown when this.option2 is selected
        //   this.speedSlider shown when this.option1 is selected
    }

    @EventHandler
    public void V(Y4 event) {
        // Body not recovered.
    }

    @EventHandler
    public void X(Y5 event) {
        // Body not recovered.
    }

    @EventHandler
    public void w(YV event) {
        // Body not recovered.
    }

    private void q(Object[] args) {
        // Body not recovered.
    }

    private void Q(Object[] args) {
        // Body not recovered.
    }

    private void F(Object[] args) {
        // Body not recovered.
    }
}
