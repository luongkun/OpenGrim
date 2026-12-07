/*
 * Module: Cart Assist
 * ID: 163
 * Category: COMBAT
 * Description: Automatically performs insta-cart attacks
 *
 * Recovered from grim-client-5.0.jar (class a.hy).
 * Recovered surface: 16 field(s), 29 method(s), 26 native.
 * Member dump: 22 field(s), 51 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class CartAssist extends xC {
    // ---- Settings ----
    private final bu action; // Action
    private final rR placeFall; // Place Fall
    private final rR placeDirect; // Place Direct
    private final rR placeRotate; // Place Rotate
    private final bZ returnTo; // Return To
    private final ri bow; // Bow
    private final ri slot; // Slot
    private final bN range; // Range

    // ---- Runtime fields ----
    private AV h;
    private ON z;
    private Qk g;
    private Sk l;
    private int I;
    private int O;
    private int S;
    private boolean b;

    public CartAssist() {
        super(eu.B(163, false, zO.c));
        this.action = new bu(this, "Action");
        this.placeFall = new rR(this, "Place Fall");
        this.placeDirect = new rR(this, "Place Direct");
        this.placeRotate = new rR(this, "Place Rotate");
        this.returnTo = new bZ(this, "Return To");
        this.bow = new ri(this, "Bow");
        this.slot = new ri(this, "Slot");
        this.range = new bN(this, "Range");
    }

    // native EA: 0x46ef3af69e80 (j2cc_a_hy_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3af6a570 (j2cc_a_hy_z_2)
    public native void z(Yr var1);

    @EventHandler
    // native EA: 0x46ef3af6aa30 (j2cc_a_hy_g_3)
    public native void g(Y4 var1);

    @EventHandler
    // native EA: 0x46ef3af7bfa0 (j2cc_a_hy_q_4)
    public native void q(Y5 var1);

    @EventHandler
    // native EA: 0x46ef3af72320 (j2cc_a_hy_R_5)
    public native void R(Y9 var1);

    // native EA: 0x46ef3af81e50 (j2cc_a_hy_X_6)
    private native void X(Object[] var1);

    // native EA: 0x46ef3af96dd0 (j2cc_a_hy_x_7)
    private native void x(Object[] var1);

    // native EA: 0x46ef3afa33e0 (j2cc_a_hy_d_8)
    private native void d(Object[] var1);

    // native EA: 0x46ef3afa5f70 (j2cc_a_hy_H_9)
    private native void H(Object[] var1);

    // native EA: 0x46ef3afac6c0 (j2cc_a_hy_K_10)
    private native void K(Object[] var1);

    // native EA: 0x46ef3afbcef0 (j2cc_a_hy_e_11)
    private native Qk e(Object[] var1);

    // native EA: 0x46ef3afd1350 (j2cc_a_hy_k_12)
    private native void k(Object[] var1);

    // native EA: 0x46ef3afd3d30 (j2cc_a_hy_E_13)
    private native boolean E(Object[] var1);

    // native EA: 0x46ef3afdaef0 (j2cc_a_hy_v_14)
    private native Sk v(Object[] var1);

    // native EA: 0x46ef3afe1850 (j2cc_a_hy_J_15)
    private native void J(Object[] var1);

    // native EA: 0x46ef3afe4f10 (j2cc_a_hy_a_16)
    private native boolean a(Object[] var1);

    // native EA: 0x46ef3afe88d0 (j2cc_a_hy_a_17)
    private native void a(Object[] var1);

    // native EA: 0x46ef3aff2150 (j2cc_a_hy_N_18)
    private native boolean N(Object[] var1);

    // native EA: 0x46ef3affbbe0 (j2cc_a_hy_A_19)
    private native M3 A(Object[] var1);

    // native EA: 0x46ef3affd510 (j2cc_a_hy_L_20)
    private native mz L(Object[] var1);

    // native EA: 0x46ef3b008240 (j2cc_a_hy_i_21)
    private native int i(Object[] var1);

    // native EA: 0x46ef3b011b20 (j2cc_a_hy_j_22)
    private native int j(Object[] var1);

    // native EA: 0x46ef3b01a1d0 (j2cc_a_hy_O_23)
    private native void O(Object[] var1);

    // native EA: 0x46ef3b01a6e0 (j2cc_a_hy_Q_24)
    private native boolean Q(Object[] var1);

    // native EA: 0x46ef3b029540 (j2cc_a_hy_r_25)
    private native void r(Object[] var1);

    // native EA: 0x46ef3b02a1a0 (j2cc_a_hy_g_26)
    private native void g(Object[] var1);

    public static void l(String var0) {
        n = var0;
    }

    public static String C() {
        return n;
    }

}
