/*
 * Module: Sprint
 * ID: 34
 * Category: MOVEMENT
 * Description: Automatically keeps the player sprinting
 *
 * Recovered from a.uD in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

/**
 * Sprint
 *
 * <p>Automatically keeps the player sprinting</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class Sprint extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** multi-select group (bu: list of rR). Original field {@code E}. */
    private final bu group1;

    /** option of a bu multi-select group (rR). Original field {@code c}. */
    private final rR groupOption1;

    /** option of a bu multi-select group (rR). Original field {@code n}. */
    private final rR groupOption2;

    /** option of a bu multi-select group (rR). Original field {@code w}. */
    private final rR groupOption3;

    /** multi-select group (bu: list of rR). Original field {@code Z}. */
    private final bu group2;

    /** option of a bu multi-select group (rR). Original field {@code b}. */
    private final rR groupOption4;

    /** option of a bu multi-select group (rR). Original field {@code d}. */
    private final rR groupOption5;

    /** boolean toggle (AQ). Original field {@code r}; default false. */
    private final AQ toggle1;

    /** range slider (bJ: min/max pair). Original field {@code j}. */
    private final bJ range1;

    /** range slider (bJ: min/max pair). Original field {@code F}. */
    private final bJ range2;

    /** range slider (bJ: min/max pair). Original field {@code J}. */
    private final bJ range3;

    /** numeric slider (bN: Double). Original field {@code U}; recovered: j(0.0), B(100.0), N(1.0), F(100.0). */
    private final bN slider1;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code R}. */
    private boolean state1;

    /** Static module array (original field {@code O}); accessor {@link #M()}. */
    private static int[] sharedArray;

    public Sprint() {
        super(eu.B(34, false, zO.P));
        this.group1 = new bu(this, null /* label: encrypted in native-core */);
        this.groupOption1 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption2 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption3 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.group2 = new bu(this, null /* label: encrypted in native-core */);
        this.groupOption4 = new rR(this.group2, null /* label: encrypted in native-core */);
        this.groupOption5 = new rR(this.group2, null /* label: encrypted in native-core */);
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */)
                .A(false);
        // Recovered setter arguments: 1.0, 0.0, 100.0, 100.0, 100.0
        this.range1 = new bJ(this, null /* label: encrypted in native-core */);
        // Recovered setter arguments: 1.0, 0.0, 100.0, 100.0, 100.0
        this.range2 = new bJ(this, null /* label: encrypted in native-core */);
        // Recovered setter arguments: 1.0, 1.0, 10.0, 1.0, 10.0
        this.range3 = new bJ(this, null /* label: encrypted in native-core */);
        this.slider1 = new bN(this, null /* label: encrypted in native-core */)
                .j(0.0)
                .B(100.0)
                .N(1.0)
                .F(100.0);

        // Conditional visibility/listener bindings recovered from the original constructor:
        //   this.range1 listener bound to this.toggle1::f
        //   this.range2 listener bound to this.toggle1::f
        //   this.range3 listener bound to this.toggle1::f
        //   this.slider1 listener bound to this.toggle1::f
    }

    @EventHandler
    public void h(Yw event) {
        // Body not recovered.
    }

    @EventHandler
    public void Q(Js event) {
        // Body not recovered.
    }

    @EventHandler(priority = Priority.HIGH)
    public void F(YC event) {
        // Body not recovered.
    }

    public void W() {
        // Body not recovered.
    }

    public boolean e() {
        // Body not recovered.
    }

    public boolean m() {
        // Body not recovered.
    }

    public boolean p() {
        // Body not recovered.
    }

    private boolean E(Object[] args) {
        // Body not recovered.
    }

    private boolean R(Object[] args) {
        // Body not recovered.
    }

    private boolean Y(Object[] args) {
        // Body not recovered.
    }

    private double z(Object[] args) {
        // Body not recovered.
    }

    public static int[] M() {
        return sharedArray;
    }
}
