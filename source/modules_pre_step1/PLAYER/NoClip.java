/*
 * Module: No Clip
 * ID: 55
 * Category: PLAYER
 * Description: Allows targeting through selected entities and blocks
 *
 * Recovered from a.uL in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * No Clip
 *
 * <p>Allows targeting through selected entities and blocks</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class NoClip extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** block/item set (bA: Set<jW>). Original field {@code d}. */
    private final bA blockSet1;

    /** select setting (bZ: integer index). Original field {@code N}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code X}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code j}. */
    private final ri option2;

    /** multi-select group (bu: list of rR). Original field {@code D}. */
    private final bu group1;

    /** option of a bu multi-select group (rR). Original field {@code a}. */
    private final rR groupOption1;

    /** option of a bu multi-select group (rR). Original field {@code L}. */
    private final rR groupOption2;

    /** block/item set (bA: Set<jW>). Original field {@code J}. */
    private final bA blockSet2;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code G}. */
    private final AI component1;

    /** Original field {@code z}. */
    private final AI component2;

    public NoClip() {
        super(eu.B(55, false, zO.z));
        this.blockSet1 = new bA(this, null /* label: encrypted in native-core */);
        this.component1 = new AI(this, null /* label: encrypted in native-core */);
        this.mode1 = new bZ(this, null /* label: encrypted in native-core */);
        this.option1 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option2 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.group1 = new bu(this, null /* label: encrypted in native-core */);
        this.groupOption1 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption2 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.blockSet2 = new bA(this, null /* label: encrypted in native-core */);
        this.component2 = new AI(this, null /* label: encrypted in native-core */);

        // Conditional visibility/listener bindings recovered from the original constructor:
        //   this.blockSet2 shown when this.option2 is selected
    }

    @EventHandler
    public void X(J6 event) {
        // Body not recovered.
    }

    @EventHandler
    public void w(Jf event) {
        // Body not recovered.
    }

    // native-core: 0x46ef412ce290
    private native boolean B(Object[] args);
}
