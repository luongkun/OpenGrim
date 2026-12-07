/*
 * Module: Knockback Displacement
 * ID: 151
 * Category: COMBAT
 * Description: Pushes targets toward a custom direction
 *
 * Recovered from grim-client-5.0.jar (class a.hM).
 * Recovered surface: 22 field(s), 42 method(s), 41 native.
 * Member dump: 28 field(s), 62 method(s) (module_members.csv).
 */

package recovered.modules.combat;

public class KnockbackDisplacement extends xC {
    // ---- Settings ----
    private final bZ mode; // Mode
    private final ri rotation; // Rotation
    private final ri instant; // Instant
    private final bZ displace; // Displace
    private final ri always; // Always
    private final ri withKnockbackOnly; // With Knockback Only
    private final bZ knockbackDirection; // Knockback Direction
    private final ri dynamic; // Dynamic
    private final bE changeAngleKey; // Change Angle Key
    private final bN angleStep; // Angle Step
    private final ri direction; // Direction
    private final bN givenDirection; // Given Direction
    private final AQ hideRotation; // Hide Rotation

    // ---- Runtime fields ----
    private float E;
    private float V;
    private SI z;
    private int U;
    private boolean M;
    private boolean k;
    private double a;
    private boolean G;
    private nI O;

    public KnockbackDisplacement() {
        super(eu.B(151, false, zO.c));
        this.mode = new bZ(this, "Mode");
        this.rotation = new ri(this.mode, "Rotation");
        this.instant = new ri(this.mode, "Instant");
        this.displace = new bZ(this, "Displace");
        this.always = new ri(this.mode, "Always");
        this.withKnockbackOnly = new ri(this.mode, "With Knockback Only");
        this.knockbackDirection = new bZ(this, "Knockback Direction");
        this.dynamic = new ri(this.knockbackDirection, "Dynamic");
        this.changeAngleKey = new bE(this, "Change Angle Key");
        this.angleStep = new bN(this, "Angle Step"); // options: 1.0, 90.0, 1.0, 180.0
        this.direction = new ri(this.knockbackDirection, "Direction");
        this.givenDirection = new bN(this, "Given Direction"); // options: 1.0, 180.0, 180.0, 180.0
        this.hideRotation = new AQ(this, "Hide Rotation");
    }

    // native EA: 0x46ef3a5486a0 (j2cc_a_hM_W_1)
    public native void W();

    @EventHandler
    // native EA: 0x46ef3a5496e0 (j2cc_a_hM_O_2)
    public native void O(JL var1);

    @EventHandler
    // native EA: 0x46ef3a550830 (j2cc_a_hM_B_3)
    public native void B(Yr var1);

    @EventHandler
    // native EA: 0x46ef3a550e10 (j2cc_a_hM_G_4)
    public native void G(YF var1);

    @EventHandler
    // native EA: 0x46ef3a557320 (j2cc_a_hM_w_5)
    public native void w(Y4 var1);

    @EventHandler
    // native EA: 0x46ef3a561d80 (j2cc_a_hM_M_6)
    public native void M(Y5 var1);

    // native EA: 0x46ef3a5702d0 (j2cc_a_hM_X_7)
    public native void X(YW var1);

    @EventHandler
    // native EA: 0x46ef3a578ac0 (j2cc_a_hM_R_8)
    public native void R(Yh var1);

    // native EA: 0x46ef3a582d50 (j2cc_a_hM_J_9)
    private native float J(Object[] var1);

    // native EA: 0x46ef3a587ff0 (j2cc_a_hM_i_10)
    private native void i(Object[] var1);

    // native EA: 0x46ef3a58da20 (j2cc_a_hM_w_11)
    private native void w(Object[] var1);

    // native EA: 0x46ef3a5a1c00 (j2cc_a_hM_c_12)
    private native boolean c(Object[] var1);

    // native EA: 0x46ef3a5a3aa0 (j2cc_a_hM_t_13)
    private native boolean t(Object[] var1);

    // native EA: 0x46ef3a5bd8c0 (j2cc_a_hM_K_14)
    private native void K(Object[] var1);

    // native EA: 0x46ef3a5c4280 (j2cc_a_hM_O_15)
    private native void O(Object[] var1);

    // native EA: 0x46ef3a5c8010 (j2cc_a_hM_E_16)
    private native void E(Object[] var1);

    // native EA: 0x46ef3a5c8580 (j2cc_a_hM_s_17)
    private native void s(Object[] var1);

    // native EA: 0x46ef3a5d23b0 (j2cc_a_hM_u_18)
    private native void u(Object[] var1);

    // native EA: 0x46ef3a5d77a0 (j2cc_a_hM_V_19)
    private native void V(Object[] var1);

    // native EA: 0x46ef3a5d9a60 (j2cc_a_hM_T_20)
    public bZ T() {
    return this.mode;
    }

    // native EA: 0x46ef3a5d9b60 (j2cc_a_hM_i_21)
    public native ri i();

    // native EA: 0x46ef3a5d9c60 (j2cc_a_hM_m_22)
    public ri m() {
    return this.instant;
    }

    // native EA: 0x46ef3a5d9d60 (j2cc_a_hM_w_23)
    public native bZ w();

    // native EA: 0x46ef3a5d9e60 (j2cc_a_hM_J_24)
    public native ri J();

    // native EA: 0x46ef3a5d9f60 (j2cc_a_hM_O_25)
    public native ri O();

    // native EA: 0x46ef3a5da060 (j2cc_a_hM_z_26)
    public native bZ z();

    // native EA: 0x46ef3a5da160 (j2cc_a_hM_z_27)
    public native ri z();

    // native EA: 0x46ef3a5da260 (j2cc_a_hM_H_28)
    public bE H() {
    return this.changeAngleKey;
    }

    // native EA: 0x46ef3a5da360 (j2cc_a_hM_P_29)
    public native bN P();

    // native EA: 0x46ef3a5da460 (j2cc_a_hM_q_30)
    public ri q() {
    return this.direction;
    }

    // native EA: 0x46ef3a5da560 (j2cc_a_hM_V_31)
    public native bN V();

    // native EA: 0x46ef3a5da660 (j2cc_a_hM_c_32)
    public native AQ c();

    // native EA: 0x46ef3a5da760 (j2cc_a_hM_Z_33)
    public native float Z();

    // native EA: 0x46ef3a5da870 (j2cc_a_hM_o_34)
    public float o() {
    return this.V;
    }

    // native EA: 0x46ef3a5da980 (j2cc_a_hM_p_35)
    public SI p() {
    return this.z;
    }

    // native EA: 0x46ef3a5daa80 (j2cc_a_hM_I_36)
    public int I() {
    return this.U;
    }

    // native EA: 0x46ef3a5dab80 (j2cc_a_hM_M_37)
    public native boolean M();

    // native EA: 0x46ef3a5dac80 (j2cc_a_hM_f_38)
    public boolean f() {
    return (this.k != 0);
    }

    // native EA: 0x46ef3a5dad80 (j2cc_a_hM_Q_39)
    public double Q() {
    return this.a;
    }

    // native EA: 0x46ef3a5dae90 (j2cc_a_hM_Z_40)
    public native boolean Z();

    // native EA: 0x46ef3a5daf90 (j2cc_a_hM_P_41)
    public native nI P();

}
