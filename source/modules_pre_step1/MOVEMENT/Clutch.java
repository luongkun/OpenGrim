/*
 * Module: Clutch
 * ID: 169
 * Category: MOVEMENT
 * Description: Automatically places blocks while falling to prevent a fall
 *
 * Recovered from a.hG in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

import java.util.List;

/**
 * Clutch
 *
 * <p>Automatically places blocks while falling to prevent a fall</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class Clutch extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** numeric slider (bN: Double). Original field {@code l}; recovered: F(5.0), j(2.0), B(10.0), N(0.1). */
    private final bN slider1;

    /** range slider (bJ: min/max pair). Original field {@code g}. */
    private final bJ range1;

    /** numeric slider (bN: Double). Original field {@code M}; recovered: F(8.0), j(4.0), B(20.0), N(0.1). */
    private final bN slider2;

    /** boolean toggle (AQ). Original field {@code X}. */
    private final AQ toggle1;

    /** boolean toggle (AQ). Original field {@code r}. */
    private final AQ toggle2;

    /** multi-select group (bu: list of rR). Original field {@code N}. */
    private final bu group1;

    /** option of a bu multi-select group (rR). Original field {@code Z}. */
    private final rR groupOption1;

    /** option of a bu multi-select group (rR). Original field {@code q}. */
    private final rR groupOption2;

    /** option of a bu multi-select group (rR). Original field {@code p}. */
    private final rR groupOption3;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code R}. */
    private final AV component1;

    /** Original field {@code s}. */
    private final A4 component2;

    /** Original field {@code j}. */
    private final Lc state1;

    /** Original field {@code z}. */
    private final Sz state2;

    /** Original field {@code G}. */
    private Ff state3;

    /** Original field {@code u}. */
    private TU state4;

    /** Original field {@code S}. */
    private na state5;

    /** Original field {@code I}. */
    private Float state6;

    /** Original field {@code a}. */
    private int state7;

    /** Original field {@code D}. */
    private int state8;

    /** Static module state (original field {@code n}). */
    static int attempts;

    /** Static module state (original field {@code E}). */
    static int failures;

    /** Static module state (original field {@code b}). */
    static List<wX> positions;

    public Clutch() {
        super(eu.B(169, false, zO.P).A(false));
        this.component1 = new AV(this);
        this.component2 = new A4(this);
        this.slider1 = new bN(this, null /* label: encrypted in native-core */)
                .F(5.0)
                .j(2.0)
                .B(10.0)
                .N(0.1);
        this.range1 = new bJ(this, null /* label: encrypted in native-core */)
                .h(20.0, 20.0)
                .E(1.0)
                .S(20.0)
                .O(1.0);
        this.slider2 = new bN(this, null /* label: encrypted in native-core */)
                .F(8.0)
                .j(4.0)
                .B(20.0)
                .N(0.1);
        this.toggle1 = new AQ(this, null /* label: encrypted in native-core */);
        this.toggle2 = new AQ(this, null /* label: encrypted in native-core */);
        this.group1 = new bu(this, null /* label: encrypted in native-core */);
        this.groupOption1 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption2 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.groupOption3 = new rR(this.group1, null /* label: encrypted in native-core */);
        this.state1 = new Lc();
        this.state2 = new Sz(this, HK.G, this.range1.L(0), this.range1.L(1), false);

        // Remaining initialisation used encrypted native callsites and is omitted:
        //   this.state7 (int)
        //   this.state8 (int)
    }

    public void R() {
        try {
            if (an.L.B() != null) {
                this.state4 = TU.L(an.L.B().a() - 180.0F, 90.0F);
            }
        } catch (Pl error) {
            throw a(error);
        }
        this.state3 = null;
        super.R();
    }

    public void W() {
        super.W();
        this.state2.close();
        this.w(new Object[0]);
        this.component2.r();
    }

    @EventHandler
    public void b(Yo event) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    @EventHandler
    public void N(Ji event) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    @EventHandler(priority = Priority.LOW)
    public void m(YV event) {
        // Body not recovered.
    }

    @EventHandler
    public void i(Y4 event) {
        // Body not recovered.
    }

    @EventHandler
    public void p(Y5 event) {
        // Body not recovered.
    }

    private boolean N(Object[] args) {
        // Body not recovered.
    }

    private mz F(Object[] args) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    private boolean S(Object[] args) {
        // Body not recovered.
    }

    private mz H(Object[] args) {
        // Body not recovered.
    }

    private boolean q(long x, Pg b) {
        // Body not recovered.
    }

    static float z(Object[] args) {
        // Body not recovered.
    }

    private void C(Object[] args) {
        this.state3 = null;
    }

    private void w(Object[] args) {
        this.C(new Object[0]);
        this.state1.y();
        this.state4 = null;
        this.state5 = null;
        this.state6 = null;
        this.state7 = attempts + 1;
        this.state8 = failures + 1;
    }
}
