/*
 * Module: Slot Lock
 * ID: 64
 * Category: PLAYER
 * Description: Prevents dropping items from selected slots
 *
 * Recovered from a.uB in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Slot Lock
 *
 * <p>Prevents dropping items from selected slots</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class SlotLock extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** key set (b0: Set<Integer>). Original field {@code s}. */
    private final b0 keySet;

    public SlotLock() {
        super(eu.B(64, false, zO.z));
        this.keySet = new b0(this, null /* label: encrypted in native-core */);
    }

    @EventHandler
    // native-core: 0x46ef40e4d600
    public native void C(Yb event);

    @EventHandler
    // native-core: 0x46ef40e528e0
    public native void f(Ym event);

    // native-core: 0x46ef40e5e3d0
    public native boolean E(int value);
}
