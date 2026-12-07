/*
 * Module: Auto Lever Replace
 * ID: 130
 * Category: PLAYER
 * Description: Automatically destroys nearby levers
 *
 * Recovered from a.ul in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

/**
 * Auto Lever Replace
 *
 * <p>Automatically destroys nearby levers</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class AutoLeverReplace extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** multi-select group (bu: list of rR). Original field {@code A}. */
    private final bu group1;

    /** option of a bu multi-select group (rR). Original field {@code Z}. */
    private final rR groupOption1;

    /** option of a bu multi-select group (rR). Original field {@code p}. */
    private final rR groupOption2;

    /** boolean toggle (AQ). Original field {@code c}; default true. */
    private final AQ toggle1;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code R}. */
    private Rp state1;

    /** Original field {@code v}. */
    private float state2;

    public AutoLeverReplace() {
        super(eu.B(130, false, zO.z));
        this.group1 = new bu(this, null /* label: encrypted in native-core */);
        this.groupOption1 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption2 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(true);
    }

    // native-core: 0x46ef4125c700
    public native void W();

    @EventHandler
    // native-core: 0x46ef4125d260
    public native void O(Y4 event);

    @EventHandler
    // native-core: 0x46ef412640b0
    public native void y(Y5 event);

    // native-core: 0x46ef412697c0
    private native void C(Object[] args);

    @EventHandler
    // native-core: 0x46ef4126c700
    public native void o(Yt event);

    // native-core: 0x46ef41273ab0
    private native void N(Object[] args);

    // native-core: 0x46ef412ac040
    private native void B(Object[] args);

    // native-core: 0x46ef412b0600
    private native void S(Object[] args);

    // native-core: 0x46ef412b1410
    public native bu N();

    // native-core: 0x46ef412b1510
    public native rR J();

    // native-core: 0x46ef412b1610
    public native rR g();

    // native-core: 0x46ef412b1710
    public native AQ p();

    // native-core: 0x46ef412b1810
    public native Rp d();

    // native-core: 0x46ef412b1910
    public native float S();
}
