/*
 * Module: No Push
 * ID: 37
 * Category: MOVEMENT
 * Description: Prevents entities from pushing you
 *
 * Recovered from a.uu in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * No Push
 *
 * <p>Prevents entities from pushing you</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class NoPush extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** multi-select group (bu: list of rR). Original field {@code O}. */
    private final bu group1;

    /** option of a bu multi-select group (rR). Original field {@code G}. */
    private final rR groupOption1;

    /** option of a bu multi-select group (rR). Original field {@code M}. */
    private final rR groupOption2;

    /** numeric slider (bN: Double). Original field {@code U}; recovered: j(0.0), B(100.0), N(1.0), F(100.0). */
    private final bN slider1;

    public NoPush() {
        super(eu.B(37, false, zO.P));
        this.group1 = new bu(this, null /* label: encrypted in native-core */);
        this.groupOption1 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption2 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.slider1 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(100.0)
                .N(1.0)
                .F(100.0);
    }

    @EventHandler
    // native-core: 0x46ef41939110
    public native void O(Jp event);

    @EventHandler
    // native-core: 0x46ef4193d870
    public native void L(J7 event);

    // native-core: 0x46ef41941de0
    private native void H(Object[] args);
}
