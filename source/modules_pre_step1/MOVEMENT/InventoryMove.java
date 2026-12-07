/*
 * Module: Inventory Move
 * ID: 47
 * Category: MOVEMENT
 * Description: Allows movement while screens are open
 *
 * Recovered from a.u0 in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Inventory Move
 *
 * <p>Allows movement while screens are open</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class InventoryMove extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** select setting (bZ: integer index). Original field {@code j}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code Z}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code S}. */
    private final ri option2;

    /** option of a bZ select setting (ri). Original field {@code v}. */
    private final ri option3;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code b}. */
    private nI state1;

    /** Original field {@code s}. */
    private boolean state2;

    public InventoryMove() {
        super(eu.B(47, false, zO.P));
        this.mode1 = new bZ(this, null /* label: encrypted in native-core */);
        this.option1 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option2 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option3 = new ri(this.mode1, null /* label: encrypted in native-core */);
    }

    // native-core: 0x46ef40a8a730
    public native void R();

    // native-core: 0x46ef40a8ac10
    public native void W();

    @EventHandler
    // native-core: 0x46ef40a8c2f0
    public native void y(Y5 event);

    // native-core: 0x46ef40aa4c50
    public native void Z(YV event);

    // native-core: 0x46ef40ab0490
    public native void Z(JO event);

    // native-core: 0x46ef40ab19d0
    public native void p(YW event);

    @EventHandler
    // native-core: 0x46ef40abe530
    public native void r(Yz event);

    // native-core: 0x46ef40ac9430
    private native void P(Object[] args);

    // native-core: 0x46ef40ad0ca0
    private native boolean k(Object[] args);

    // native-core: 0x46ef40adbce0
    private native boolean j(Object[] args);

    // native-core: 0x46ef40ae09c0
    private native void U(Object[] args);

    // native-core: 0x46ef40ae6fe0
    private native boolean k(long x, YW b);

    // native-core: 0x46ef40af02d0
    private native void q(Object[] args);

    // native-core: 0x46ef40af24d0
    private native ok Q(Object[] args);

    // native-core: 0x46ef40af62c0
    private static native boolean U(Object[] args);
}
