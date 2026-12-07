/*
 * Module: Chest Stealer
 * ID: 68
 * Category: PLAYER
 * Description: Automatically takes loot from containers
 *
 * Recovered from a.uW in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

import java.util.List;

/**
 * Chest Stealer
 *
 * <p>Automatically takes loot from containers</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class ChestStealer extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** boolean toggle (AQ). Original field {@code V}. */
    private final AQ toggle1;

    /** select setting (bZ: integer index). Original field {@code J}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code r}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code X}. */
    private final ri option2;

    /** select setting (bZ: integer index). Original field {@code z}. */
    private final bZ mode2;

    /** option of a bZ select setting (ri). Original field {@code R}. */
    private final ri option3;

    /** option of a bZ select setting (ri). Original field {@code M}. */
    private final ri option4;

    /** range slider (bJ: min/max pair). Original field {@code S}. */
    private final bJ range1;

    /** boolean toggle (AQ). Original field {@code A}. */
    private final AQ toggle2;

    /** numeric slider (bN: Double). Original field {@code F}. */
    private final bN slider1;

    /** select setting (bZ: integer index). Original field {@code w}. */
    private final bZ mode3;

    /** option of a bZ select setting (ri). Original field {@code Z}. */
    private final ri option5;

    /** option of a bZ select setting (ri). Original field {@code v}. */
    private final ri option6;

    /** option of a bZ select setting (ri). Original field {@code q}. */
    private final ri option7;

    /** text field (bF: String). Original field {@code D}. */
    private final bF text1;

    /** boolean toggle (AQ). Original field {@code kp}. */
    private final AQ toggle3;

    /** numeric slider (bN: Double). Original field {@code f}. */
    private final bN slider2;

    /** multi-select group (bu: list of rR). Original field {@code u}. */
    private final bu group1;

    /** option of a bu multi-select group (rR). Original field {@code b}. */
    private final rR groupOption1;

    /** option of a bu multi-select group (rR). Original field {@code kP}. */
    private final rR groupOption2;

    /** select setting (bZ: integer index). Original field {@code U}. */
    private final bZ mode4;

    /** option of a bZ select setting (ri). Original field {@code p}. */
    private final ri option8;

    /** option of a bZ select setting (ri). Original field {@code kY}. */
    private final ri option9;

    /** block/item set (bA: Set<jW>). Original field {@code k}. */
    private final bA blockSet1;

    /** range slider (bJ: min/max pair). Original field {@code N}. */
    private final bJ range2;

    /** range slider (bJ: min/max pair). Original field {@code d}. */
    private final bJ range3;

    /** boolean toggle (AQ). Original field {@code s}. */
    private final AQ toggle4;

    /** range slider (bJ: min/max pair). Original field {@code o}. */
    private final bJ range4;

    /** select setting (bZ: integer index). Original field {@code G}. */
    private final bZ mode5;

    /** option of a bZ select setting (ri). Original field {@code h}. */
    private final ri option10;

    /** option of a bZ select setting (ri). Original field {@code I}. */
    private final ri option11;

    /** option of a bZ select setting (ri). Original field {@code a}. */
    private final ri option12;

    /** option of a bZ select setting (ri). Original field {@code kF}. */
    private final ri option13;

    /** select setting (bZ: integer index). Original field {@code E}. */
    private final bZ mode6;

    /** option of a bZ select setting (ri). Original field {@code n}. */
    private final ri option14;

    /** option of a bZ select setting (ri). Original field {@code g}. */
    private final ri option15;

    /** block/item set (bA: Set<jW>). Original field {@code c}. */
    private final bA blockSet2;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code O}. */
    private final AI component1;

    /** Original field {@code L}. */
    private final aZ timer1;

    /** Original field {@code k2}. */
    private km state1;

    /** Original field {@code l}. */
    private boolean state2;

    /** Original field {@code k1}. */
    private boolean state3;

    /** Original field {@code j}. */
    private boolean state4;

    public ChestStealer() {
        super(eu.B(68, false, zO.z));
        // Body not recovered: the decompiler emitted no constructor body.
        // All settings below are declared but their initial values
        // are only present in native-core.
    }

    @EventHandler
    // native-core: 0x46ef419eaa00
    public native void B(Y5 event);

    // native-core: 0x46ef41a01a10
    public native void W();

    // native-core: 0x46ef41a01da0
    private native boolean t(Object[] args);

    // native-core: 0x46ef41a0bd30
    private native void S(Object[] args);

    // native-core: 0x46ef41a0f440
    private native List z(Object[] args);

    // native-core: 0x46ef41a126f0
    private native boolean G(Object[] args);

    // native-core: 0x46ef41a1d110
    private native boolean n(Object[] args);

    // native-core: 0x46ef41a22230
    private native boolean e(Object[] args);

    // native-core: 0x46ef41a26920
    private native CuF g(Object[] args);

    // native-core: 0x46ef41a2a060
    private native boolean v(Object[] args);

    // native-core: 0x46ef41a2daa0
    private native boolean J(Object[] args);

    // native-core: 0x46ef41a314e0
    private native int F(Object[] args);

    // native-core: 0x46ef41a35400
    private native boolean O(Object[] args);

    // native-core: 0x46ef41a3e0c0
    private native CuF P(Object[] args);

    // native-core: 0x46ef41a45970
    private native CuF U(Object[] args);

    // native-core: 0x46ef41a4c030
    private native CuF u(Object[] args);

    // native-core: 0x46ef41a4eda0
    private native void N(Object[] args);

    // native-core: 0x46ef41a59250
    private native void Z(Object[] args);
}
