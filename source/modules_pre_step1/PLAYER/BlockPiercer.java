/*
 * Module: Block Piercer
 * ID: 143
 * Category: PLAYER
 * Description: Allows placing blocks through entity hitboxes
 *
 * Recovered from a.uk in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Block Piercer
 *
 * <p>Allows placing blocks through entity hitboxes</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class BlockPiercer extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** target set (bv: Set<Xp>). Original field {@code J}. */
    private final bv targetSet1;

    /** block/item set (bA: Set<jW>). Original field {@code h}. */
    private final bA blockSet1;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code z}. */
    private la state1;

    public BlockPiercer() {
        super(eu.B(143, false, zO.z));
        this.targetSet1 = new bv(this, null /* label: encrypted in native-core */);
        this.blockSet1 = new bA(this, null /* label: encrypted in native-core */);
    }

    // native-core: 0x46ef41221e70
    public native void W();

    @EventHandler
    // native-core: 0x46ef41222350
    public native void q(Yy event);

    @EventHandler
    // native-core: 0x46ef41235350
    public native void W(Y1 event);

    // native-core: 0x46ef41237cd0
    private native void c(Object[] args);

    // native-core: 0x46ef4123b010
    private native M3 D(Object[] args);
}
