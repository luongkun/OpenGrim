/*
 * Module: Click Actions
 * ID: 60
 * Category: PLAYER
 * Description: Allows to create own actions
 *
 * Recovered from a.uY in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Click Actions
 *
 * <p>Allows to create own actions</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class ClickActions extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** action list (bq). Original field {@code a}. */
    private final bq component1;

    /** text input (Aj). Original field {@code Z}. */
    private final Aj text1;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code G}. */
    private final aJ state1;

    public ClickActions() {
        super(eu.B(60, false, zO.z));
        this.component1 = new bq(this, null /* label: encrypted in native-core */);
        this.text1 = new Aj(this, null /* label: encrypted in native-core */);
        this.state1 = new aJ((xC)this);
    }

    // native-core: 0x46ef41b2eda0
    public native void W();

    @EventHandler
    // native-core: 0x46ef41b2eff0
    public native void n(Yh event);
}
