/*
 * Module: Mouse Tweaks
 * ID: 157
 * Category: PLAYER
 * Description: Improves mouse-based inventory management
 *
 * Recovered from a.uh in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

import java.util.List;

/**
 * Mouse Tweaks
 *
 * <p>Improves mouse-based inventory management</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class MouseTweaks extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** boolean toggle (AQ). Original field {@code b}; default true. */
    private final AQ toggle1;

    /** boolean toggle (AQ). Original field {@code J}; default true. */
    private final AQ toggle2;

    /** boolean toggle (AQ). Original field {@code u}; default true. */
    private final AQ toggle3;

    /** boolean toggle (AQ). Original field {@code o}; default true. */
    private final AQ toggle4;

    /** select setting (bZ: integer index). Original field {@code c}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code A}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code f}. */
    private final ri option2;

    /** select setting (bZ: integer index). Original field {@code I}. */
    private final bZ mode2;

    /** option of a bZ select setting (ri). Original field {@code N}. */
    private final ri option3;

    /** option of a bZ select setting (ri). Original field {@code O}. */
    private final ri option4;

    /** option of a bZ select setting (ri). Original field {@code r}. */
    private final ri option5;

    /** option of a bZ select setting (ri). Original field {@code l}. */
    private final ri option6;

    /** select setting (bZ: integer index). Original field {@code G}. */
    private final bZ mode3;

    /** option of a bZ select setting (ri). Original field {@code h}. */
    private final ri option7;

    /** option of a bZ select setting (ri). Original field {@code U}. */
    private final ri option8;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code q}. */
    private km state1;

    /** Original field {@code j}. */
    private CuF state2;

    /** Original field {@code a}. */
    private double state3;

    /** Original field {@code d}. */
    private boolean state4;

    /** Original field {@code V}. */
    private boolean state5;

    /** Original field {@code z}. */
    private boolean state6;

    public MouseTweaks() {
        super(eu.B(157, false, zO.z));
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(true);
        this.toggle2 = new AQ(this, null /* label: encrypted in native-core */)
                .A(true);
        this.toggle3 = new AQ(this, null /* label: encrypted in native-core */)
                .A(true);
        this.toggle4 = new AQ(this, null /* label: encrypted in native-core */)
                .A(true);
        this.mode1 = new bZ(this, null /* label: encrypted in native-core */);
        this.option1 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.option2 = new ri(this.mode1, null /* label: encrypted in native-core */);
        this.mode2 = new bZ(this, null /* label: encrypted in native-core */);
        this.option3 = new ri(this.mode2, null /* label: encrypted in native-core */);
        this.option4 = new ri(this.mode2, null /* label: encrypted in native-core */);
        this.option5 = new ri(this.mode2, null /* label: encrypted in native-core */);
        this.option6 = new ri(this.mode2, null /* label: encrypted in native-core */);
        this.mode3 = new bZ(this, null /* label: encrypted in native-core */);
        this.option7 = new ri(this.mode3, null /* label: encrypted in native-core */);
        this.option8 = new ri(this.mode3, null /* label: encrypted in native-core */);
    }

    // native-core: 0x46ef41077110
    public native void W();

    // native-core: 0x46ef410775f0
    public native void D(km x, double y, double z, int w);

    // native-core: 0x46ef41085ee0
    public native void l(km x, double y, double z, int w);

    // native-core: 0x46ef4108fae0
    public native void I(km x, double y, double z, int w);

    // native-core: 0x46ef410a3b50
    public native boolean p(km x, double y, double z, double w);

    // native-core: 0x46ef410c0980
    private native void M(Object[] args);

    // native-core: 0x46ef410d3b50
    private native void r(Object[] args);

    // native-core: 0x46ef410ee3b0
    private native void P(Object[] args);

    // native-core: 0x46ef4110eb40
    private native void O(Object[] args);

    // native-core: 0x46ef41138fe0
    private native void c(Object[] args);

    // native-core: 0x46ef41144c50
    private native boolean Y(Object[] args);

    // native-core: 0x46ef411490e0
    private native boolean O(Object[] args);

    // native-core: 0x46ef4114e890
    private native void o(Object[] args);

    // native-core: 0x46ef4114f990
    private native void z(Object[] args);

    // native-core: 0x46ef41151c30
    private native CuF d(Object[] args);

    // native-core: 0x46ef41152ae0
    private native void e(Object[] args);

    // native-core: 0x46ef411565a0
    private native void U(Object[] args);

    // native-core: 0x46ef4115d170
    private native boolean L(Object[] args);

    // native-core: 0x46ef4115eea0
    private native boolean k(Object[] args);

    // native-core: 0x46ef411651f0
    private native boolean i(Object[] args);

    // native-core: 0x46ef4116c970
    private native CuF J(Object[] args);

    // native-core: 0x46ef41177970
    private native List G(Object[] args);

    // native-core: 0x46ef4118f630
    private native boolean c(Object[] args);

    // native-core: 0x46ef41195580
    private native double X(Object[] args);

    // native-core: 0x46ef41196d80
    private native boolean t(Object[] args);

    // native-core: 0x46ef4119ab50
    private native boolean b(Object[] args);
}
