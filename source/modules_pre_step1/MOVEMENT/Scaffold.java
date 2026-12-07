/*
 * Module: Scaffold
 * ID: 38
 * Category: MOVEMENT
 * Description: Automatically places blocks while bridging
 *
 * Recovered from a.uv in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.movement;

import java.util.List;

/**
 * Scaffold
 *
 * <p>Automatically places blocks while bridging</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class Scaffold extends xC {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** range slider (bJ: min/max pair). Original field {@code xh}. */
    private final bJ range1;

    /** numeric slider (bN: Double). Original field {@code xV}. */
    private final bN slider1;

    /** numeric slider (bN: Double). Original field {@code x1}. */
    private final bN slider2;

    /** numeric slider (bN: Double). Original field {@code x8}. */
    private final bN slider3;

    /** numeric slider (bN: Double). Original field {@code z}. */
    private final bN slider4;

    /** numeric slider (bN: Double). Original field {@code xB}. */
    private final bN slider5;

    /** select setting (bZ: integer index). Original field {@code xT}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code xX}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code x2}. */
    private final ri option2;

    /** option of a bZ select setting (ri). Original field {@code NQ}. */
    private final ri option3;

    /** select setting (bZ: integer index). Original field {@code U}. */
    private final bZ mode2;

    /** option of a bZ select setting (ri). Original field {@code xC}. */
    private final ri option4;

    /** option of a bZ select setting (ri). Original field {@code xf}. */
    private final ri option5;

    /** option of a bZ select setting (ri). Original field {@code R}. */
    private final ri option6;

    /** option of a bZ select setting (ri). Original field {@code xj}. */
    private final ri option7;

    /** select setting (bZ: integer index). Original field {@code xR}. */
    private final bZ mode3;

    /** option of a bZ select setting (ri). Original field {@code J}. */
    private final ri option8;

    /** option of a bZ select setting (ri). Original field {@code N}. */
    private final ri option9;

    /** option of a bZ select setting (ri). Original field {@code xp}. */
    private final ri option10;

    /** option of a bZ select setting (ri). Original field {@code xQ}. */
    private final ri option11;

    /** range slider (bJ: min/max pair). Original field {@code p}. */
    private final bJ range2;

    /** select setting (bZ: integer index). Original field {@code xn}. */
    private final bZ mode4;

    /** option of a bZ select setting (ri). Original field {@code xc}. */
    private final ri option12;

    /** option of a bZ select setting (ri). Original field {@code b}. */
    private final ri option13;

    /** option of a bZ select setting (ri). Original field {@code xq}. */
    private final ri option14;

    /** option of a bZ select setting (ri). Original field {@code S}. */
    private final ri option15;

    /** option of a bZ select setting (ri). Original field {@code xe}. */
    private final ri option16;

    /** option of a bZ select setting (ri). Original field {@code L}. */
    private final ri option17;

    /** option of a bZ select setting (ri). Original field {@code xG}. */
    private final ri option18;

    /** boolean toggle (AQ). Original field {@code xY}. */
    private final AQ toggle1;

    /** boolean toggle (AQ). Original field {@code xZ}. */
    private final AQ toggle2;

    /** select setting (bZ: integer index). Original field {@code j}. */
    private final bZ mode5;

    /** option of a bZ select setting (ri). Original field {@code xo}. */
    private final ri option19;

    /** option of a bZ select setting (ri). Original field {@code x7}. */
    private final ri option20;

    /** option of a bZ select setting (ri). Original field {@code xA}. */
    private final ri option21;

    /** option of a bZ select setting (ri). Original field {@code xw}. */
    private final ri option22;

    /** option of a bZ select setting (ri). Original field {@code g}. */
    private final ri option23;

    /** option of a bZ select setting (ri). Original field {@code s}. */
    private final ri option24;

    /** option of a bZ select setting (ri). Original field {@code F}. */
    private final ri option25;

    /** option of a bZ select setting (ri). Original field {@code c}. */
    private final ri option26;

    /** boolean toggle (AQ). Original field {@code xK}. */
    private final AQ toggle3;

    /** range slider (bJ: min/max pair). Original field {@code w}. */
    private final bJ range3;

    /** range slider (bJ: min/max pair). Original field {@code xr}. */
    private final bJ range4;

    /** boolean toggle (AQ). Original field {@code h}. */
    private final AQ toggle4;

    /** select setting (bZ: integer index). Original field {@code xg}. */
    private final bZ mode6;

    /** option of a bZ select setting (ri). Original field {@code xH}. */
    private final ri option27;

    /** option of a bZ select setting (ri). Original field {@code D}. */
    private final ri option28;

    /** numeric slider (bN: Double). Original field {@code xE}. */
    private final bN slider6;

    /** range slider (bJ: min/max pair). Original field {@code n}. */
    private final bJ range5;

    /** boolean toggle (AQ). Original field {@code xF}. */
    private final AQ toggle5;

    /** boolean toggle (AQ). Original field {@code xm}. */
    private final AQ toggle6;

    /** numeric slider (bN: Double). Original field {@code xd}. */
    private final bN slider7;

    /** multi-select group (bu: list of rR). Original field {@code u}. */
    private final bu group1;

    /** option of a bu multi-select group (rR). Original field {@code xI}. */
    private final rR groupOption1;

    /** option of a bu multi-select group (rR). Original field {@code Nu}. */
    private final rR groupOption2;

    /** option of a bu multi-select group (rR). Original field {@code xi}. */
    private final rR groupOption3;

    /** option of a bu multi-select group (rR). Original field {@code E}. */
    private final rR groupOption4;

    /** numeric slider (bN: Double). Original field {@code d}. */
    private final bN slider8;

    /** range slider (bJ: min/max pair). Original field {@code l}. */
    private final bJ range6;

    /** select setting (bZ: integer index). Original field {@code X}. */
    private final bZ mode7;

    /** option of a bZ select setting (ri). Original field {@code xu}. */
    private final ri option29;

    /** option of a bZ select setting (ri). Original field {@code xL}. */
    private final ri option30;

    /** option of a bZ select setting (ri). Original field {@code x0}. */
    private final ri option31;

    /** option of a bZ select setting (ri). Original field {@code xP}. */
    private final ri option32;

    /** option of a bZ select setting (ri). Original field {@code xN}. */
    private final ri option33;

    /** select setting (bZ: integer index). Original field {@code xs}. */
    private final bZ mode8;

    /** option of a bZ select setting (ri). Original field {@code xb}. */
    private final ri option34;

    /** option of a bZ select setting (ri). Original field {@code xt}. */
    private final ri option35;

    /** option of a bZ select setting (ri). Original field {@code xz}. */
    private final ri option36;

    /** option of a bZ select setting (ri). Original field {@code M}. */
    private final ri option37;

    /** option of a bZ select setting (ri). Original field {@code Z}. */
    private final ri option38;

    /** numeric slider (bN: Double). Original field {@code I}. */
    private final bN slider9;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code q}. */
    private final A4 component1;

    /** Original field {@code xy}. */
    private final AU component2;

    /** Original field {@code xS}. */
    private final AV component3;

    /** Original field {@code xD}. */
    private final AU component4;

    /** Original field {@code G}. */
    private final AU component5;

    /** Original field {@code x3}. */
    private final AU component6;

    /** Original field {@code f}. */
    private final AU component7;

    /** Original field {@code xJ}. */
    private final AU component8;

    /** Original field {@code x6}. */
    private final aU state1;

    /** Original field {@code xv}. */
    private final Lc state2;

    /** Original field {@code xk}. */
    private final cz state3;

    /** Original field {@code a}. */
    private final zQ state4;

    /** Original field {@code xa}. */
    private final X state5;

    /** Original field {@code x4}. */
    private Ff state6;

    /** Original field {@code xW}. */
    private na state7;

    /** Original field {@code xM}. */
    private tS state8;

    /** Original field {@code x9}. */
    private int state9;

    /** Original field {@code A}. */
    private int state10;

    /** Original field {@code x5}. */
    private int state11;

    /** Original field {@code o}. */
    private int state12;

    /** Original field {@code k}. */
    private int state13;

    /** Original field {@code xl}. */
    private int state14;

    /** Original field {@code x_}. */
    private int state15;

    /** Original field {@code r}. */
    private double state16;

    /** Original field {@code xO}. */
    private boolean state17;

    /** Original field {@code v}. */
    private boolean state18;

    /** Original field {@code V}. */
    private z1 state19;

    /** Static module state (original field {@code O}). */
    static List<wX> nearbyBlocks;

    /** Static module state (original field {@code xx}). */
    static List<wX> candidateBlocks;

    /** Static module state (original field {@code xU}). */
    static List<wX> placedBlocks;

    public Scaffold() {
        super(eu.B(38, false, zO.P));
        // Body not recovered: the decompiler emitted no constructor body.
        // All settings below are declared but their initial values
        // are only present in native-core.
    }

    public void R() {
        // Body not recovered.
    }

    public void W() {
        _P.l().x(this);
        this.state4.close();
        this.N(new Object[]{/* encrypted key */});
        this.state19 = null;
        super.W();
    }

    @EventHandler
    public void o(YV event) {
        // Body not recovered.
    }

    @EventHandler(priority = Priority.LOW)
    public void k(YV event) {
        // Body not recovered.
    }

    @EventHandler(priority = Priority.LOWEST)
    public void i(YV event) {
        // Body not recovered.
    }

    @EventHandler
    public void n(YC event) {
        // Body not recovered.
    }

    @EventHandler
    public void g(JO event) {
        // Body not recovered.
    }

    @EventHandler
    public void o(Y4 event) {
        // Body not recovered.
    }

    @EventHandler(priority = Priority.CRITICAL)
    public void L(Y5 event) {
        this.state18 = /* native boolean token 23642 */ false;
    }

    @EventHandler
    public void j(Y5 event) {
        // Body not recovered.
    }

    @EventHandler
    public void z(J4 event) {
        // Body not recovered.
    }

    @EventHandler
    public void f(Yr event) {
        this.N(new Object[]{/* encrypted key */});
        this.state19 = null;
    }

    @EventHandler
    public void s(Ya event) {
        this.N(new Object[]{/* encrypted key */});
        this.state19 = null;
    }

    private Ff d(Object[] args) {
        // Body not recovered.
    }

    private wX T(Object[] args) {
        // Body not recovered.
    }

    private TU U(Object[] args) {
        // Body not recovered.
    }

    private lz Q(Object[] args) {
        // Body not recovered.
    }

    private lz P(Object[] args) {
        double rotation = Math.max(an.L.B().O(), an.L.B().k());
        return F2.o(an.L.B()).F((TU) args[0]).n(rotation).X();
    }

    private boolean M(Object[] args) {
        // Body not recovered.
    }

    private boolean r(Object[] args) {
        // Body not recovered.
    }

    private void u(Object[] args) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    private boolean h(Object[] args) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    private boolean y(Object[] args) {
        // Body not recovered.
    }

    private CNb d(Object[] args) {
        // Body not recovered.
    }

    private void l(Object[] args) {
        // Body not recovered.
    }

    private boolean C(Object[] args) {
        // Body not recovered.
    }

    private void v(Object[] args) {
        // Body not recovered.
    }

    private void Z(Object[] args) {
        // Body not recovered.
    }

    private boolean K(Object[] args) {
        // Body not recovered.
    }

    private void z(Object[] args) {
        // Body not recovered.
    }

    private HM Z(Object[] args) {
        // Body not recovered.
    }

    private void H(Object[] args) {
        // Body not recovered.
    }

    private boolean I(Object[] args) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    private boolean Z(Object[] args) {
        // Body not recovered.
    }

    private boolean v(Object[] args) {
        // Body not recovered.
    }

    private boolean a(Object[] args) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    private boolean W(Object[] args) {
        return this.option1.P();
    }

    private boolean o(Object[] args) {
        return this.option2.P();
    }

    private boolean E(Object[] args) {
        return this.option3.P();
    }

    private void N(Object[] args) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    private void e(Object[] args) {
        // Body not recovered.
    }

    private static tS I(Object[] args) {
        // Body not recovered.
    }

    private static boolean t(Object[] args) {
        // Body not recovered.
    }

    private static tS t(Object[] args) {
        return new tS(false, false, false, false);
    }

    private static List t(Object[] args) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }
}
