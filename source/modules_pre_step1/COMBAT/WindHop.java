/*
 * Module: Wind Hop
 * ID: 119
 * Category: COMBAT
 * Description: Throws a wind charge beneath the player
 *
 * Recovered from grim-client-5.0.jar (class a.hC).
 * Recovered surface: 11 field(s), 14 method(s), 13 native.
 * Member dump: 14 field(s), 31 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class WindHop extends xC {
    // ---- Settings ----
    private final AQ autoJump; // Auto Jump
    private final AQ autoAim; // Auto Aim
    private final bE activationKey; // Activation Key

    // ---- Runtime fields ----
    private AC I;
    private AV R;
    private aZ p;
    private boolean z;
    private int s;
    private boolean F;
    private zD J;
    private xF D;

    public WindHop() {
        super(eu.B(119, false, zO.c));
        this.autoJump = new AQ(this, "Auto Jump");
        this.autoAim = new AQ(this, "Auto Aim");
        this.activationKey = new bE(this, "Activation Key");
        this.I = new AC(this, false, true);
        this.R = new AV(this);
    }

    // native EA: 0x46ef39c35e30 (j2cc_a_hC_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef39c36430 (j2cc_a_hC_Y_2)
    public native void Y(Yh var1);

    @EventHandler
    // native EA: 0x46ef39c44ea0 (j2cc_a_hC_G_3)
    public native void G(Y4 var1);

    @EventHandler
    // native EA: 0x46ef39c4cdb0 (j2cc_a_hC_H_4)
    public native void H(YV var1);

    @EventHandler
    // native EA: 0x46ef39c6fb50 (j2cc_a_hC_a_5)
    public native void a(Yr var1);

    @EventHandler
    // native EA: 0x46ef39c6ff30 (j2cc_a_hC_e_6)
    public native void e(Ya var1);

    // native EA: 0x46ef39c70310 (j2cc_a_hC_B_7)
    private native boolean B(Object[] var1);

    // native EA: 0x46ef39c75210 (j2cc_a_hC_a_8)
    private native int a(Object[] var1);

    // native EA: 0x46ef39c78800 (j2cc_a_hC_l_9)
    private static native TU l(Object[] var0);

    // native EA: 0x46ef39c79da0 (j2cc_a_hC_U_10)
    private native boolean U(Object[] var1);

    // native EA: 0x46ef39c7e570 (j2cc_a_hC_y_11)
    private native boolean y(Object[] var1);

    // native EA: 0x46ef39c856d0 (j2cc_a_hC_L_12)
    private native void L(Object[] var1);

    // native EA: 0x46ef39c88010 (j2cc_a_hC_a_13)
    private native void a(Object[] var1);

}
