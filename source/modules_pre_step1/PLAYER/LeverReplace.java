/*
 * Module: Lever Replace
 * ID: 112
 * Category: PLAYER
 * Description: Automatically replaces levers and buttons
 *
 * Recovered from a.uz in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Lever Replace
 *
 * <p>Automatically replaces levers and buttons</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class LeverReplace extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** select setting (bZ: integer index). Original field {@code F}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code Z}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code L}. */
    private final ri option2;

    /** block/item set (bA: Set<jW>). Original field {@code b}. */
    private final bA blockSet1;

    /** select setting (bZ: integer index). Original field {@code z}. */
    private final bZ mode2;

    /** option of a bZ select setting (ri). Original field {@code U}. */
    private final ri option3;

    /** option of a bZ select setting (ri). Original field {@code u}. */
    private final ri option4;

    /** option of a bZ select setting (ri). Original field {@code j}. */
    private final ri option5;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code D}. */
    private int state1;

    public LeverReplace() {
        super(eu.B(112, false, zO.z));
        this.mode1 = new bZ(this, null /* label: encrypted in native-core */);
        this.option1 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option2 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.blockSet1 = new bA(this, null /* label: encrypted in native-core */);
        this.mode2 = new bZ(this, null /* label: encrypted in native-core */);
        this.option3 = new ri(this.mode2, null /* label: encrypted in native-core */);
        this.option4 = new ri(this.mode2, null /* label: encrypted in native-core */);
        this.option5 = new ri(this.mode2, null /* label: encrypted in native-core */);

        // Remaining initialisation used encrypted native callsites and is omitted:
        //   this.state1 (int)
    }

    // native-core: 0x46ef41b76c90
    public native void W();

    @EventHandler
    // native-core: 0x46ef41b77870
    public native void E(Yy event);

    @EventHandler
    // native-core: 0x46ef41bc5dd0
    public native void Z(Y5 event);

    // native-core: 0x46ef41bea0b0
    private native int d(Object[] args);
}
