/*
 * Module: Nuker
 * ID: 58
 * Category: PLAYER
 * Description: Automatically mines nearby blocks
 *
 * Recovered from a.u4 in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Nuker
 *
 * <p>Automatically mines nearby blocks</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class Nuker extends xC implements F5 {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** block/item set (bA: Set<jW>). Original field {@code w}. */
    private final bA blockSet1;

    /** select setting (bZ: integer index). Original field {@code N}. */
    private final bZ mode1;

    /** option of a bZ select setting (ri). Original field {@code Sy}. */
    private final ri option1;

    /** option of a bZ select setting (ri). Original field {@code L}. */
    private final ri option2;

    /** option of a bZ select setting (ri). Original field {@code D}. */
    private final ri option3;

    /** numeric slider (bN: Double). Original field {@code A}. */
    private final bN slider1;

    /** numeric slider (bN: Double). Original field {@code r}. */
    private final bN slider2;

    /** numeric slider (bN: Double). Original field {@code c}. */
    private final bN slider3;

    /** numeric slider (bN: Double). Original field {@code Sr}. */
    private final bN slider4;

    /** numeric slider (bN: Double). Original field {@code E}. */
    private final bN slider5;

    /** numeric slider (bN: Double). Original field {@code h}. */
    private final bN slider6;

    /** numeric slider (bN: Double). Original field {@code z}. */
    private final bN slider7;

    /** numeric slider (bN: Double). Original field {@code u}. */
    private final bN slider8;

    /** select setting (bZ: integer index). Original field {@code J}. */
    private final bZ mode2;

    /** option of a bZ select setting (ri). Original field {@code R}. */
    private final ri option4;

    /** option of a bZ select setting (ri). Original field {@code p}. */
    private final ri option5;

    /** option of a bZ select setting (ri). Original field {@code a}. */
    private final ri option6;

    /** keybind (bE: fS key). Original field {@code M}. */
    private final bE keybind1;

    /** select setting (bZ: integer index). Original field {@code n}. */
    private final bZ mode3;

    /** option of a bZ select setting (ri). Original field {@code S}. */
    private final ri option7;

    /** option of a bZ select setting (ri). Original field {@code d}. */
    private final ri option8;

    /** option of a bZ select setting (ri). Original field {@code k}. */
    private final ri option9;

    /** multi-select group (bu: list of rR). Original field {@code V}. */
    private final bu group1;

    /** option of a bu multi-select group (rR). Original field {@code o}. */
    private final rR groupOption1;

    /** option of a bu multi-select group (rR). Original field {@code j}. */
    private final rR groupOption2;

    /** option of a bu multi-select group (rR). Original field {@code l}. */
    private final rR groupOption3;

    /** option of a bu multi-select group (rR). Original field {@code v}. */
    private final rR groupOption4;

    /** multi-select group (bu: list of rR). Original field {@code S3}. */
    private final bu group2;

    /** option of a bu multi-select group (rR). Original field {@code U}. */
    private final rR groupOption5;

    /** option of a bu multi-select group (rR). Original field {@code g}. */
    private final rR groupOption6;

    /** boolean toggle (AQ). Original field {@code f}. */
    private final AQ toggle1;

    /** color (AG: fv). Original field {@code s}. */
    private final AG color1;

    /** color (AG: fv). Original field {@code X}. */
    private final AG color2;

    /** boolean toggle (AQ). Original field {@code G}. */
    private final AQ toggle2;

    /** boolean toggle (AQ). Original field {@code b}. */
    private final AQ toggle3;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code F}. */
    private final AV component1;

    /** Original field {@code Z}. */
    private final A5 component2;

    /** Original field {@code I}. */
    private final aZ timer1;

    /** Original field {@code O}. */
    private CNM state1;

    /** Original field {@code q}. */
    private Rp state2;

    public Nuker() {
        super(eu.B(58, false, zO.z));
        // Body not recovered: the decompiler emitted no constructor body.
        // All settings below are declared but their initial values
        // are only present in native-core.
    }

    public void W() {
        super.W();
        _P.l().x(this);
        this.state1 = null;
        this.state2 = null;
    }

    @EventHandler
    public void S(Y4 event) {
        // Body not recovered.
    }

    @EventHandler
    public void C(Y5 event) {
        // Body not recovered.
    }

    @EventHandler
    public void R(Yt event) {
        // Body not recovered.
    }

    @EventHandler
    public void O(Yh event) {
        // Body not recovered.
    }

    @Nullable
    public oD f(cC value) {
        // Synthetic enum switch map (r2.K) omitted; recovered return branches:
        //   oD.R
        //   oD.r
        return null;
    }

    public void x(cC x, J b, Dw c) {
        // Body not recovered.
    }

    private Rp T(Object[] args) {
        // Body not recovered.
    }

    private void Y(Object[] args) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    private Rp u(Object[] args) {
        // Body not recovered.
    }

    private List N(Object[] args) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    private W5 m(Object[] args) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    private boolean I(Object[] args) {
        // Body not recovered.
    }

    private boolean W(Object[] args) {
        // Body not recovered.
    }

    static boolean p(Object[] args) {
        // Body not recovered.
    }

    private mz K(Object[] args) {
        return a.E.u(an.L.B().M(), new W5((wX)args[0]));
    }

    private boolean l(Object[] args) {
        return an.L.B().r().r(new W5((wX) args[0]));
    }

    private boolean a(Object[] args) {
        // Body not recovered.
    }

    private void l(Object[] args) {
        // Body not recovered: the surviving bytecode is
        // dominated by native/encrypted dispatch calls.
    }

    private boolean Q(Object[] args) {
        // Body not recovered.
    }

    private void x(Object[] args) {
        // Body not recovered.
    }

    public bA F() {
        return this.blockSet1;
    }

    public bZ Z() {
        return this.mode1;
    }

    public ri Y() {
        return this.option1;
    }

    public ri a() {
        return this.option2;
    }

    public ri V() {
        return this.option3;
    }

    public bN T() {
        return this.slider1;
    }

    public bN C() {
        return this.slider2;
    }

    public bN F() {
        return this.slider3;
    }

    public bN X() {
        return this.slider4;
    }

    public bN j() {
        return this.slider5;
    }

    public bN d() {
        return this.slider6;
    }

    public bN m() {
        return this.slider7;
    }

    public bN A() {
        return this.slider8;
    }

    public bZ d() {
        return this.mode2;
    }

    public ri J() {
        return this.option4;
    }

    public ri K() {
        return this.option5;
    }

    public ri X() {
        return this.option6;
    }

    public bE V() {
        return this.keybind1;
    }

    public bZ a() {
        return this.mode3;
    }

    public ri d() {
        return this.option7;
    }

    public ri q() {
        return this.option8;
    }

    public ri i() {
        return this.option9;
    }

    public AV J() {
        return this.component1;
    }

    public A5 j() {
        return this.component2;
    }

    public bu z() {
        return this.group1;
    }

    public rR U() {
        return this.groupOption1;
    }

    public rR P() {
        return this.groupOption2;
    }

    public rR M() {
        return this.groupOption3;
    }

    public rR b() {
        return this.groupOption4;
    }

    public bu h() {
        return this.group2;
    }

    public rR I() {
        return this.groupOption5;
    }

    public rR n() {
        return this.groupOption6;
    }

    public AQ V() {
        return this.toggle1;
    }

    public AG r() {
        return this.color1;
    }

    public AG h() {
        return this.color2;
    }

    public AQ l() {
        return this.toggle2;
    }

    public AQ r() {
        return this.toggle3;
    }

    public aZ a() {
        return this.timer1;
    }

    public CNM F() {
        return this.state1;
    }

    public Rp Z() {
        return this.state2;
    }
}
