/*
 * Module: Item Frame Blocker
 * ID: 70
 * Category: PLAYER
 * Description: Prevents placing items into item frames
 *
 * Recovered from a.ua in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Item Frame Blocker
 *
 * <p>Prevents placing items into item frames</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class ItemFrameBlocker extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** select setting (bZ: integer index). Original field {@code j}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code G}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code n}. */
    private final ri option2;

    /** option of a bZ select setting (ri). Original field {@code h}. */
    private final ri option3;

    /** key set (b0: Set<Integer>). Original field {@code c}. */
    private final b0 keySet1;

    public ItemFrameBlocker() {
        super(eu.B(70, false, zO.z));
        this.mode1 = new bZ(this, null /* label: encrypted in native-core */);
        this.option1 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option2 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option3 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.keySet1 = new b0(this, null /* label: encrypted in native-core */);
    }

    @EventHandler
    // native-core: 0x46ef40e026a0
    public native void E(Yy event);
}
