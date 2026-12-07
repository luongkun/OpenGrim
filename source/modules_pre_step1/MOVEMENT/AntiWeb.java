/*
 * Module: Anti Web
 * ID: 42
 * Category: MOVEMENT
 * Description: Allows faster movement through webs
 *
 * Recovered from a.hp in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Anti Web
 *
 * <p>Allows faster movement through webs</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class AntiWeb extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** select setting (bZ: integer index). Original field {@code F}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code M}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code s}. */
    private final ri option2;

    /** option of a bZ select setting (ri). Original field {@code I}. */
    private final ri option3;

    /** numeric slider (bN: Double). Original field {@code w}; recovered: j(0.01), B(2.0), N(0.1), F(0.64). */
    private final bN speedSlider;

    /** numeric slider (bN: Double). Original field {@code r}; recovered: j(0.01), B(2.0), N(0.1), F(0.64). */
    private final bN rangeSlider;

    public AntiWeb() {
        super(eu.B(42, false, zO.P));
        this.mode1 = new bZ(this, null /* label: encrypted in native-core */);
        this.option1 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option2 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option3 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.speedSlider = new bN(this, null /* label: encrypted in native-core */)
                .j(0.01)
                .B(2.0)
                .N(0.1)
                .F(0.64);
        this.rangeSlider = new bN(this, null /* label: encrypted in native-core */)
                .j(0.01)
                .B(2.0)
                .N(0.1)
                .F(0.64);
    }

    @EventHandler
    // native-core: 0x46ef3a6fff20
    public native void t(Y5 event);

    @EventHandler
    public void S(Yq event) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    // native-core: 0x46ef3a71edb0
    public native bZ O();

    // native-core: 0x46ef3a71eeb0
    public native ri f();

    // native-core: 0x46ef3a71efb0
    public native ri Z();

    // native-core: 0x46ef3a71f0b0
    public native ri A();

    // native-core: 0x46ef3a71f1b0
    public native bN e();

    // native-core: 0x46ef3a71f2b0
    public native bN p();
}
