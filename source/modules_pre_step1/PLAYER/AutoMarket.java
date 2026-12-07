/*
 * Module: Auto Market
 * ID: 26
 * Category: PLAYER
 * Description: Automatically buys and sells market items
 *
 * Recovered from a.ur in grim-client-5.0.jar.
 * Native method addresses are the exact JNINativeMethod function pointers
 * recovered from native-core.dll (image base 0x46EF35AF0000).
 */

package recovered.modules.player;

import java.util.List;

/**
 * Auto Market
 *
 * <p>Automatically buys and sells market items</p>
 *
 * <p>Setting labels are stored in the encrypted native string table and are not
 * reproduced here. Every setting object and its type survive. Recovered
 * numeric bounds/defaults are listed per field; values that only exist in the
 * encrypted native table are noted rather than guessed. Names below are
 * structural and map 1:1 to the original fields listed in each comment.</p>
 */
public class AutoMarket extends xC implements Nx {

    /* ------------------------------------------------------------------
     * Settings
     * ------------------------------------------------------------------ */

    /** keybind (bE: fS key). Original field {@code k}. */
    private final bE keybind1;

    /** keybind (bE: fS key). Original field {@code R}. */
    private final bE keybind2;

    /** text input (Aj). Original field {@code L}. */
    private final Aj text1;

    /* ------------------------------------------------------------------
     * Recovered state
     * ------------------------------------------------------------------ */

    /** Original field {@code X}. */
    private final En state1;

    /** Original field {@code F}. */
    private final KK state2;

    /** Original field {@code w}. */
    private final Ch state3;

    /** Original field {@code p}. */
    private final ey state4;

    /** Original field {@code z}. */
    private final zs state5;

    /** Original field {@code j}. */
    private final zi state6;

    /** Original field {@code a}. */
    private final zm state7;

    /** Original field {@code f}. */
    private final zf state8;

    /** Original field {@code h}. */
    private final z6 state9;

    /** Original field {@code s}. */
    private final List<zB> state10;

    /** Original field {@code G}. */
    private final aZ timer1;

    /** Original field {@code r}. */
    private p state11;

    /** Original field {@code M}. */
    private boolean state12;

    public AutoMarket() {
        super(eu.B(26, false, zO.z));
        this.keybind1 = new bE(this, null /* label: encrypted in native-core */);
        this.keybind2 = new bE(this, null /* label: encrypted in native-core */);
        this.text1 = new Aj(this, null /* label: encrypted in native-core */);
        this.state1 = new En();
        this.state2 = new KK();
        this.state3 = new Ch();
        this.state4 = new ey();
        this.state5 = new zs();
        this.state6 = new zi();
        this.state7 = new zm();
        this.state8 = new zf();
        this.state9 = new z6();
        this.state10 = List.of(this.state8, this.state6, this.state7, this.state9, this.state5);
        this.timer1 = aZ.T(); // recovered aZ timer factory (T/I not distinguishable statically)
    }

    // native-core: 0x46ef414c6790
    public native void R();

    @EventHandler
    // native-core: 0x46ef414c75c0
    public native void U(Y5 event);

    @EventHandler
    // native-core: 0x46ef414cb5b0
    public native void u(Ym event);

    @EventHandler
    // native-core: 0x46ef414d0e50
    public native void o(Yl event);

    @EventHandler
    // native-core: 0x46ef414d17a0
    public native void H(Yr event);

    @EventHandler
    // native-core: 0x46ef414d43c0
    public native void n(Yh event);

    @EventHandler
    // native-core: 0x46ef415c91b0
    public native void w(Yo event);

    @EventHandler
    // native-core: 0x46ef415cb650
    public native void L(Yc event);

    // native-core: 0x46ef415cdaf0
    private native void J(Object[] args);

    // native-core: 0x46ef416bf910
    public native void Q();

    // native-core: 0x46ef416c36a0
    public native void x(String event);

    // native-core: 0x46ef4170f210
    public native void N(DE event);

    // native-core: 0x46ef41715c20
    public native void g(DE event);

    // native-core: 0x46ef41716710
    public native long J();

    // native-core: 0x46ef417194b0
    private native void q(Object[] args);

    // native-core: 0x46ef4171a680
    private native Tc z(Object[] args);

    // native-core: 0x46ef4171abf0
    private native void X(Object[] args);

    // native-core: 0x46ef4171c630
    private native void w(Object[] args);

    // native-core: 0x46ef4171e110
    private native void j(Object[] args);

    // native-core: 0x46ef4171fbd0
    private native void G(Object[] args);

    // native-core: 0x46ef417216a0
    private native DE Y(Object[] args);

    // native-core: 0x46ef41722c00
    private native boolean d(Object[] args);

    // native-core: 0x46ef4178a340
    public native bE E();

    // native-core: 0x46ef4178a440
    public native bE K();

    // native-core: 0x46ef4178a540
    public native Aj B();

    // native-core: 0x46ef4178a640
    public native En Z();

    // native-core: 0x46ef4178a740
    public native KK H();

    // native-core: 0x46ef4178a840
    public native Ch q();

    // native-core: 0x46ef4178a940
    public native ey U();

    // native-core: 0x46ef4178aa40
    public native zs T();

    // native-core: 0x46ef4178ab40
    public native zi d();

    // native-core: 0x46ef4178ac40
    public native zm B();

    // native-core: 0x46ef4178ad40
    public native zf j();

    // native-core: 0x46ef4178ae40
    public native z6 J();

    // native-core: 0x46ef4178af40
    public native List<zB> d();

    // native-core: 0x46ef4178b040
    public native aZ t();

    // native-core: 0x46ef4178b140
    public native p E();

    // native-core: 0x46ef4178b240
    public native boolean I();
}
