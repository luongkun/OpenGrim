/*
 * Module: Spear Dash
 * ID: 149
 * Category: COMBAT
 * Description: Automatically dashes in the selected direction
 *
 * Recovered from grim-client-5.0.jar (class a.h6).
 * Recovered surface: 12 field(s), 24 method(s), 23 native.
 * Member dump: 18 field(s), 42 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class SpearDash extends xC {
    // ---- Settings ----
    private final bE activationKey; // Activation Key
    private final bZ dashDirection; // Dash Direction
    private final ri movement; // Movement
    private final ri direction; // Direction
    private final bN givenDirection; // Given Direction
    private final AQ checkCooldown; // Check Cooldown

    // ---- Runtime fields ----
    private R4 c;
    private AC A;
    private aZ E;
    private boolean S;
    private zD D;
    private double N;

    public SpearDash() {
        super(eu.B(149, false, zO.c));
        this.activationKey = new bE(this, "Activation Key");
        this.dashDirection = new bZ(this, "Dash Direction");
        this.movement = new ri(this, "Movement");
        this.direction = new ri(this, "Direction");
        this.givenDirection = new bN(this, "Given Direction");
        this.checkCooldown = new AQ(this, "Check Cooldown");
    }

    // native EA: 0x46ef39791ae0 (j2cc_a_h6_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef397916c0 (j2cc_a_h6_E_2)
    public native void E(Yr var1);

    @EventHandler
    // native EA: 0x46ef39791e60 (j2cc_a_h6_V_3)
    public native void V(Yh var1);

    @EventHandler
    // native EA: 0x46ef3979ff30 (j2cc_a_h6_s_4)
    public native void s(Y4 var1);

    @EventHandler
    // native EA: 0x46ef397a5f00 (j2cc_a_h6_r_5)
    public native void r(Y5 var1);

    // native EA: 0x46ef397c9410 (j2cc_a_h6_b_6)
    private native float b(Object[] var1);

    // native EA: 0x46ef397cc840 (j2cc_a_h6_N_7)
    private native boolean N(Object[] var1);

    // native EA: 0x46ef397d1410 (j2cc_a_h6_W_8)
    private native boolean W(Object[] var1);

    // native EA: 0x46ef397d5010 (j2cc_a_h6_M_9)
    private native void M(Object[] var1);

    // native EA: 0x46ef397d71b0 (j2cc_a_h6_Q_10)
    private native void Q(Object[] var1);

    // native EA: 0x46ef397d8030 (j2cc_a_h6_X_11)
    private native void X(Object[] var1);

    // native EA: 0x46ef397dad40 (j2cc_a_h6_t_12)
    private native void t(Object[] var1);

    // native EA: 0x46ef397dc760 (j2cc_a_h6_x_13)
    public native bE x();

    // native EA: 0x46ef397dc860 (j2cc_a_h6_K_14)
    public native bZ K();

    // native EA: 0x46ef397dc960 (j2cc_a_h6_V_15)
    public native ri V();

    // native EA: 0x46ef397dca60 (j2cc_a_h6_E_16)
    public native ri E();

    // native EA: 0x46ef397dcb60 (j2cc_a_h6_R_17)
    public native bN R();

    // native EA: 0x46ef397dcc60 (j2cc_a_h6_g_18)
    public native R4 g();

    // native EA: 0x46ef397dcd60 (j2cc_a_h6_o_19)
    public native AQ o();

    // native EA: 0x46ef397dce60 (j2cc_a_h6_C_20)
    public native AC C();

    // native EA: 0x46ef397dcf60 (j2cc_a_h6_F_21)
    public native aZ F();

    // native EA: 0x46ef397dd060 (j2cc_a_h6_J_22)
    public native boolean J();

    // native EA: 0x46ef397dd160 (j2cc_a_h6_K_23)
    public native zD K();

}
