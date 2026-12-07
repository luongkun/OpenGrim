/*
 * Module: Anchor Macro
 * ID: 27
 * Category: COMBAT
 * Description: Automatically charges and explodes anchors
 *
 * Recovered from grim-client-5.0.jar (class a.hk).
 * Recovered surface: 36 field(s), 50 method(s), 49 native.
 * Member dump: 46 field(s), 74 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class AnchorMacro extends xC {
    // ---- Settings ----
    private final bZ mode; // Mode
    private final ri press; // Press
    private final ri hold; // Hold
    private final AQ chargeAnchors; // Charge Anchors
    private final bJ chargeDelay; // Charge Delay
    private final AQ detonateAnchor; // Detonate Anchor
    private final bJ detonateDelay; // Detonate Delay
    private final bJ anchorDelay; // Anchor Delay
    private final bN detonateItem; // Detonate Item
    private final bJ switchDelay; // Switch Delay
    private final bM onlyFor; // Only For
    private final AQ onHold; // On Hold
    private final bE holdKey; // Hold Key
    private final bA safeAnchorBlock; // Safe Anchor Block
    private final bZ when; // When
    private final ri beforeCharge; // Before Charge
    private final ri afterCharge; // After Charge
    private final AQ diagonal; // Diagonal
    private final bZ activation; // Activation
    private final ri always; // Always
    private final ri belowHealth; // Below Health
    private final bN health; // Health
    private final AQ rotateBack; // Rotate Back

    // ---- Runtime fields ----
    private Aw f;
    private AV M;
    private AU l;
    private ON a;
    private aZ c;
    private aZ F;
    private aZ v;
    private aZ V;
    private zD h;
    private long J;
    private long A;
    private wX L;
    private lz s;

    public AnchorMacro() {
        super(eu.B(27, false, zO.c));
        this.mode = new bZ(this, "Mode");
        this.press = new ri(this, "Press");
        this.hold = new ri(this, "Hold");
        this.chargeAnchors = new AQ(this, "Charge Anchors");
        this.chargeDelay = new bJ(this, "Charge Delay");
        this.detonateAnchor = new AQ(this, "Detonate Anchor");
        this.detonateDelay = new bJ(this, "Detonate Delay");
        this.anchorDelay = new bJ(this, "Anchor Delay");
        this.detonateItem = new bN(this, "Detonate Item");
        this.switchDelay = new bJ(this, "Switch Delay");
        this.onlyFor = new bM(this, "Only For");
        this.onHold = new AQ(this, "On Hold");
        this.holdKey = new bE(this, "Hold Key");
        this.safeAnchorBlock = new bA(this, "Safe Anchor Block");
        this.when = new bZ(this, "When");
        this.beforeCharge = new ri(this, "Before Charge");
        this.afterCharge = new ri(this, "After Charge");
        this.diagonal = new AQ(this, "Diagonal");
        this.activation = new bZ(this, "Activation");
        this.always = new ri(this, "Always");
        this.belowHealth = new ri(this, "Below Health");
        this.health = new bN(this, "Health");
        this.rotateBack = new AQ(this, "Rotate Back");
    }

    // native EA: 0x46ef3a20abf0 (j2cc_a_hk_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3a20be10 (j2cc_a_hk_w_2)
    public native void w(Y4 var1);

    @EventHandler
    // native EA: 0x46ef3a2160c0 (j2cc_a_hk_I_3)
    public native void I(Y5 var1);

    // native EA: 0x46ef3a2796e0 (j2cc_a_hk_E_4)
    private native void E(Object[] var1);

    // native EA: 0x46ef3a27cb00 (j2cc_a_hk_t_5)
    private native void t(Object[] var1);

    @EventHandler
    // native EA: 0x46ef3a27ee20 (j2cc_a_hk_L_6)
    public native void L(Yy var1);

    @EventHandler
    // native EA: 0x46ef3a287280 (j2cc_a_hk_t_7)
    public native void t(YM var1);

    // native EA: 0x46ef3a29dc20 (j2cc_a_hk_V_8)
    private native boolean V(Object[] var1);

    // native EA: 0x46ef3a2ad500 (j2cc_a_hk_K_9)
    private native boolean K(Object[] var1);

    // native EA: 0x46ef3a2b5190 (j2cc_a_hk_O_10)
    private native void O(Object[] var1);

    // native EA: 0x46ef3a2bf940 (j2cc_a_hk_G_11)
    private native lz G(Object[] var1);

    // native EA: 0x46ef3a2c9ba0 (j2cc_a_hk_O_12)
    private native M3 O(Object[] var1);

    // native EA: 0x46ef3a2d5fa0 (j2cc_a_hk_f_13)
    private native boolean f(Object[] var1);

    // native EA: 0x46ef3a2dd0a0 (j2cc_a_hk_W_14)
    public native bZ W();

    // native EA: 0x46ef3a2dd1a0 (j2cc_a_hk_T_15)
    public ri T() {
    return this.press;
    }

    // native EA: 0x46ef3a2dd2a0 (j2cc_a_hk_e_16)
    public native ri e();

    // native EA: 0x46ef3a2dd3a0 (j2cc_a_hk_a_17)
    public AQ a() {
    return this.chargeAnchors;
    }

    // native EA: 0x46ef3a2dd4a0 (j2cc_a_hk_s_18)
    public bJ s() {
    return this.chargeDelay;
    }

    // native EA: 0x46ef3a2dd5a0 (j2cc_a_hk_t_19)
    public native AQ t();

    // native EA: 0x46ef3a2dd6a0 (j2cc_a_hk_X_20)
    public bJ X() {
    return this.detonateDelay;
    }

    // native EA: 0x46ef3a2dd7a0 (j2cc_a_hk_e_21)
    public native bJ e();

    // native EA: 0x46ef3a2dd8a0 (j2cc_a_hk_H_22)
    public bN H() {
    return this.detonateItem;
    }

    // native EA: 0x46ef3a2dd9a0 (j2cc_a_hk_f_23)
    public native bJ f();

    // native EA: 0x46ef3a2ddaa0 (j2cc_a_hk_V_24)
    public native bM V();

    // native EA: 0x46ef3a2ddba0 (j2cc_a_hk_D_25)
    public Aw D() {
    return this.f;
    }

    // native EA: 0x46ef3a2ddca0 (j2cc_a_hk_L_26)
    public native AQ L();

    // native EA: 0x46ef3a2ddda0 (j2cc_a_hk_p_27)
    public bE p() {
    return this.holdKey;
    }

    // native EA: 0x46ef3a2ddea0 (j2cc_a_hk_O_28)
    public native bA O();

    // native EA: 0x46ef3a2ddfa0 (j2cc_a_hk_P_29)
    public native bZ P();

    // native EA: 0x46ef3a2de0a0 (j2cc_a_hk_E_30)
    public native ri E();

    // native EA: 0x46ef3a2de1a0 (j2cc_a_hk_I_31)
    public native ri I();

    // native EA: 0x46ef3a2de2a0 (j2cc_a_hk_B_32)
    public native AQ B();

    // native EA: 0x46ef3a2de3a0 (j2cc_a_hk_Z_33)
    public bZ Z() {
    return this.activation;
    }

    // native EA: 0x46ef3a2de4a0 (j2cc_a_hk_S_34)
    public ri S() {
    return this.always;
    }

    // native EA: 0x46ef3a2de5a0 (j2cc_a_hk_A_35)
    public native ri A();

    // native EA: 0x46ef3a2de6a0 (j2cc_a_hk_t_36)
    public native bN t();

    // native EA: 0x46ef3a2de7a0 (j2cc_a_hk_G_37)
    public native AQ G();

    // native EA: 0x46ef3a2de8a0 (j2cc_a_hk_n_38)
    public AV n() {
    return this.M;
    }

    // native EA: 0x46ef3a2de9a0 (j2cc_a_hk_A_39)
    public native AU A();

    // native EA: 0x46ef3a2deaa0 (j2cc_a_hk_E_40)
    public native ON E();

    // native EA: 0x46ef3a2deba0 (j2cc_a_hk_z_41)
    public aZ z() {
    return this.c;
    }

    // native EA: 0x46ef3a2deca0 (j2cc_a_hk_g_42)
    public aZ g() {
    return this.F;
    }

    // native EA: 0x46ef3a2deda0 (j2cc_a_hk_k_43)
    public aZ k() {
    return this.v;
    }

    // native EA: 0x46ef3a2deea0 (j2cc_a_hk_P_44)
    public native aZ P();

    // native EA: 0x46ef3a2defa0 (j2cc_a_hk_l_45)
    public zD l() {
    return this.h;
    }

    // native EA: 0x46ef3a2df0a0 (j2cc_a_hk_j_46)
    public long j() {
    return this.J;
    }

    // native EA: 0x46ef3a2df190 (j2cc_a_hk_u_47)
    public long u() {
    return this.A;
    }

    // native EA: 0x46ef3a2df290 (j2cc_a_hk_E_48)
    public native wX E();

    // native EA: 0x46ef3a2df390 (j2cc_a_hk_B_49)
    public native lz B();

}
