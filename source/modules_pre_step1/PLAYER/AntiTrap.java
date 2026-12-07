/*
 * Module: Anti Trap
 * ID: 61
 * Category: PLAYER
 * Description: Hides rendering of selected entities
 *
 * Recovered from a.u1 in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Anti Trap
 *
 * <p>Hides rendering of selected entities</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class AntiTrap extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** multi-select group (bu: list of rR). Original field {@code U}. */
    private final bu group1;

    /** option of a bu multi-select group (rR). Original field {@code u}. */
    private final rR groupOption1;

    /** option of a bu multi-select group (rR). Original field {@code c}. */
    private final rR groupOption2;

    /** option of a bu multi-select group (rR). Original field {@code n}. */
    private final rR groupOption3;

    /** option of a bu multi-select group (rR). Original field {@code z}. */
    private final rR groupOption4;

    /** option of a bu multi-select group (rR). Original field {@code D}. */
    private final rR groupOption5;

    /** option of a bu multi-select group (rR). Original field {@code a}. */
    private final rR groupOption6;

    /** option of a bu multi-select group (rR). Original field {@code l}. */
    private final rR groupOption7;

    /** option of a bu multi-select group (rR). Original field {@code L}. */
    private final rR groupOption8;

    /** option of a bu multi-select group (rR). Original field {@code w}. */
    private final rR groupOption9;

    public AntiTrap() {
        super(eu.B(61, false, zO.z));
        this.group1 = new bu(this, null /* label: encrypted in native-core */);
        this.groupOption1 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption2 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption3 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption4 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption5 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption6 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption7 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption8 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption9 = new rR(this.group1, null /* label: encrypted in native-core */);
    }

    // native-core: 0x46ef40b17b50
    public native void R();

    // native-core: 0x46ef40b185a0
    public native void W();

    @EventHandler
    public void u(JG event) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    @EventHandler
    public void z(Yx event) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    @EventHandler
    public void e(JQ event) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    @EventHandler
    public void J(J_ event) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    @EventHandler
    public void H(J6 event) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    private boolean C(Object[] args) {
        // Body not recovered.
    }

    private boolean N(Object[] args) {
        // Body not recovered.
    }

    public boolean o(i9 value) {
        // Body not recovered.
    }
}
